package org.newsclub.net.unix;

import java.io.FileDescriptor;
import java.io.IOException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedSelectorException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.spi.AbstractSelectableChannel;
import java.nio.channels.spi.AbstractSelector;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public final class AFSelector extends AbstractSelector {
   private final AFPipe selectorPipe;
   private final AFSelector.PollFd selectorPipePollFd;
   private final ByteBuffer pipeMsgWakeUp = ByteBuffer.allocate(1);
   private final ByteBuffer pipeMsgReceiveBuffer = ByteBuffer.allocateDirect(256);
   private final Set<AFSelectionKey> keysRegistered = new HashSet<>();
   private AFSelector.PollFd pollFd = null;
   private final Set<SelectionKey> keysSelected = new HashSet<>();

   public AFSelector(AFSelectorProvider<?> provider) throws IOException {
      super(provider);
      this.selectorPipe = AFUNIXSelectorProvider.getInstance().openSelectablePipe();
      this.selectorPipePollFd = new AFSelector.PollFd(this.selectorPipe.sourceFD());
   }

   @Override
   public SelectionKey register(AbstractSelectableChannel ch, int ops, Object att) {
      AFSelectionKey key = new AFSelectionKey(this, ch, ops, att);
      synchronized (this) {
         this.pollFd = null;
         this.keysRegistered.add(key);
         return key;
      }
   }

   @Override
   public Set<SelectionKey> keys() {
      synchronized (this) {
         return Collections.unmodifiableSet(new HashSet<>(this.keysRegistered));
      }
   }

   @Override
   public Set<SelectionKey> selectedKeys() {
      synchronized (this.keysSelected) {
         return new AFSelector.SelectionKeySet(this.keysSelected);
      }
   }

   @Override
   public int selectNow() throws IOException {
      return this.select0(0);
   }

   @Override
   public int select(long timeout) throws IOException {
      if (timeout > 2147483647L) {
         timeout = 2147483647L;
      } else if (timeout < 0L) {
         throw new IllegalArgumentException("Timeout must not be negative");
      }

      return this.select0((int)timeout);
   }

   @Override
   public int select() throws IOException {
      try {
         return this.select0(-1);
      } catch (SocketTimeoutException e) {
         return 0;
      }
   }

   private int select0(int timeout) throws IOException {
      AFSelector.PollFd pfd;
      synchronized (this) {
         if (!this.isOpen()) {
            throw new ClosedSelectorException();
         }

         pfd = this.pollFd = this.initPollFd(this.pollFd);
         synchronized (this.keysSelected) {
            this.keysSelected.clear();
         }
      }

      int num;
      try {
         this.begin();
         num = NativeUnixSocket.poll(pfd, timeout);
      } finally {
         this.end();
      }

      synchronized (this) {
         pfd = this.pollFd;
         if (pfd != null) {
            AFSelectionKey[] keys = pfd.keys;
            if (keys != null) {
               for (AFSelectionKey key : keys) {
                  if (key != null && key.hasOpInvalid()) {
                     SelectableChannel ch = key.channel();
                     if (ch != null && ch.isOpen()) {
                        ch.close();
                     }
                  }
               }
            }
         }

         if (num > 0) {
            this.consumeAllBytesAfterPoll();
            this.setOpsReady();
         }

         int var10000;
         synchronized (this.keysSelected) {
            var10000 = this.keysSelected.size();
         }

         return var10000;
      }
   }

   private synchronized void consumeAllBytesAfterPoll() throws IOException {
      if (this.pollFd != null) {
         if ((this.pollFd.rops[0] & 1) != 0) {
            int options = this.selectorPipe.getOptions();
            int maxReceive;
            int bytesReceived;
            synchronized (this.pipeMsgReceiveBuffer) {
               ((Buffer)this.pipeMsgReceiveBuffer).clear();
               maxReceive = this.pipeMsgReceiveBuffer.remaining();
               bytesReceived = NativeUnixSocket.receive(this.pollFd.fds[0], this.pipeMsgReceiveBuffer, 0, maxReceive, null, options, null, 1);
            }

            int read;
            if (bytesReceived == maxReceive && maxReceive > 0) {
               do {
                  if ((read = NativeUnixSocket.poll(this.selectorPipePollFd, 0)) > 0) {
                     synchronized (this.pipeMsgReceiveBuffer) {
                        ((Buffer)this.pipeMsgReceiveBuffer).clear();
                        read = NativeUnixSocket.receive(this.selectorPipePollFd.fds[0], this.pipeMsgReceiveBuffer, 0, maxReceive, null, options, null, 1);
                     }
                  }
               } while (read == maxReceive && read > 0);
            }
         }
      }
   }

   private synchronized void setOpsReady() {
      if (this.pollFd != null) {
         for (int i = 1; i < this.pollFd.rops.length; i++) {
            int rops = this.pollFd.rops[i];
            if (rops != 0) {
               AFSelectionKey key = this.pollFd.keys[i];
               key.setOpsReady(rops);
               synchronized (this.keysSelected) {
                  this.keysSelected.add(key);
               }
            }
         }
      }
   }

   private AFSelector.PollFd initPollFd(AFSelector.PollFd existingPollFd) throws IOException {
      synchronized (this) {
         Iterator<AFSelectionKey> it = this.keysRegistered.iterator();

         while (it.hasNext()) {
            AFSelectionKey key = it.next();
            if (!key.getAFCore().fd.valid()) {
               key.cancelNoRemove();
               it.remove();
               existingPollFd = null;
            }
         }

         if (existingPollFd != null && existingPollFd.keys != null && existingPollFd.keys.length - 1 == this.keysRegistered.size()) {
            boolean needsUpdate = false;
            int i = 1;

            for (AFSelectionKey key : this.keysRegistered) {
               if (existingPollFd.keys[i] != key || !key.isValid()) {
                  needsUpdate = true;
                  break;
               }

               existingPollFd.ops[i] = key.interestOps();
               i++;
            }

            if (!needsUpdate) {
               return existingPollFd;
            }
         }

         int size = this.keysRegistered.size() + 1;
         FileDescriptor[] fds = new FileDescriptor[size];
         int[] ops = new int[size];
         AFSelectionKey[] keys = new AFSelectionKey[size];
         fds[0] = this.selectorPipe.sourceFD();
         ops[0] = 1;
         int i = 1;

         for (AFSelectionKey key : this.keysRegistered) {
            keys[i] = key;
            fds[i] = key.getAFCore().fd;
            ops[i] = key.interestOps();
            i++;
         }

         return new AFSelector.PollFd(keys, fds, ops);
      }
   }

   @Override
   public void implCloseSelector() throws IOException {
      this.wakeup();
      Set<SelectionKey> keys;
      synchronized (this) {
         keys = this.keys();
         this.keysRegistered.clear();
      }

      for (SelectionKey key : keys) {
         ((AFSelectionKey)key).cancelNoRemove();
      }

      this.selectorPipe.close();
   }

   @Override
   public Selector wakeup() {
      if (this.isOpen()) {
         try {
            synchronized (this.pipeMsgWakeUp) {
               ((Buffer)this.pipeMsgWakeUp).clear();

               try {
                  this.selectorPipe.sink().write(this.pipeMsgWakeUp);
               } catch (SocketException e) {
                  if (this.selectorPipe.sinkFD().valid()) {
                     throw e;
                  }
               }
            }
         } catch (IOException e) {
            StackTraceUtil.printStackTrace(e);
         }
      }

      return this;
   }

   public synchronized void remove(AFSelectionKey key) {
      this.deregister(key);
      this.keysRegistered.remove(key);
      synchronized (this.keysSelected) {
         this.keysSelected.remove(key);
      }

      this.pollFd = null;
   }

   private void deregister(AFSelectionKey key) {
      try {
         NativeUnixSocket.deregisterSelectionKey((AbstractSelectableChannel)key.channel(), key);
      } catch (ClassCastException var3) {
      }
   }

   public static final class PollFd {
      public final FileDescriptor[] fds;
      public final int[] ops;
      public final int[] rops;
      public final AFSelectionKey[] keys;

      public PollFd(FileDescriptor pipeSourceFd) {
         this(pipeSourceFd, 1);
      }

      public PollFd(FileDescriptor pipeSourceFd, int op) {
         this.fds = new FileDescriptor[]{pipeSourceFd};
         this.ops = new int[]{op};
         this.rops = new int[1];
         this.keys = null;
      }

      public PollFd(AFSelectionKey[] keys, FileDescriptor[] fds, int[] ops) {
         this.keys = keys;
         if (fds.length != ops.length) {
            throw new IllegalStateException();
         }

         this.fds = fds;
         this.ops = ops;
         this.rops = new int[ops.length];
      }
   }

   private static final class SelectionKeySet extends AbstractSet<SelectionKey> {
      private final Set<SelectionKey> keys;

      public SelectionKeySet(Set<SelectionKey> keys) {
         this.keys = keys;
      }

      public boolean add(SelectionKey e) {
         throw new UnsupportedOperationException();
      }

      @Override
      public boolean addAll(Collection<? extends SelectionKey> c) {
         throw new UnsupportedOperationException();
      }

      @Override
      public boolean remove(Object o) {
         synchronized (this.keys) {
            return this.keys.remove(o);
         }
      }

      @Override
      public Iterator<SelectionKey> iterator() {
         Set<SelectionKey> copy;
         synchronized (this.keys) {
            copy = new HashSet<>(this.keys);
         }

         final Iterator<SelectionKey> it = copy.iterator();
         return new Iterator<SelectionKey>() {
            public SelectionKey current = null;

            @Override
            public boolean hasNext() {
               return it.hasNext();
            }

            public SelectionKey next() {
               this.current = it.next();
               return this.current;
            }

            @Override
            public void remove() {
               if (this.current != null) {
                  SelectionKeySet.this.remove(this.current);
               }
            }
         };
      }

      @Override
      public int size() {
         synchronized (this.keys) {
            return this.keys.size();
         }
      }

      @Override
      public boolean isEmpty() {
         synchronized (this.keys) {
            return this.keys.isEmpty();
         }
      }

      @Override
      public boolean contains(Object o) {
         synchronized (this.keys) {
            return this.keys.contains(o);
         }
      }

      @Override
      public boolean containsAll(Collection<?> c) {
         synchronized (this.keys) {
            return super.containsAll(c);
         }
      }

      @Override
      public void clear() {
         synchronized (this.keys) {
            this.keys.clear();
         }
      }
   }
}
