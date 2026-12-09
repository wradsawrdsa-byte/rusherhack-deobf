package org.newsclub.net.unix;

import java.io.FileDescriptor;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicLong;
import org.rusherhack.local.LocalAccess;

public class AFSocketCore extends AFCore {
   private static final int SHUT_RD_WR = 2;
   public final AtomicLong inode = new AtomicLong(-1L);
   public AFSocketAddress socketAddress;
   private final AFAddressFamily<?> af;

   public AFSocketCore(Object observed, FileDescriptor fd, AncillaryDataSupport ancillaryDataSupport, AFAddressFamily<?> af, boolean datagramMode) {
      super(observed, fd, ancillaryDataSupport, datagramMode);
      this.af = af;
   }

   public AFAddressFamily<?> addressFamily() {
      return this.af;
   }

   @Override
   public void doClose() throws IOException {
      NativeUnixSocket.shutdown(this.fd, 2);
      this.unblockAccepts();
      super.doClose();
   }

   public void unblockAccepts() {
   }

   public AFSocketAddress receive(ByteBuffer dst) throws IOException {
      ByteBuffer socketAddressBuffer = AFSocketAddress.SOCKETADDRESS_BUFFER_TL.get();
      int read = this.read(dst, socketAddressBuffer, 0);
      return read > 0 ? AFSocketAddress.ofInternal(socketAddressBuffer, (AFAddressFamily<AFSocketAddress>)this.af) : null;
   }

   public boolean isConnected(boolean boundOk) {
      try {
         if (this.fd.valid()) {
            switch (NativeUnixSocket.socketStatus(this.fd)) {
               case 1:
                  if (boundOk) {
                     return true;
                  }
                  break;
               case 2:
                  return true;
            }
         }

         return false;
      } catch (IOException e) {
         throw new IllegalStateException(e);
      }
   }

   public <T> T getOption(AFSocketOption<T> name) throws IOException {
      Class<T> type = name.type();
      if (Boolean.class.isAssignableFrom(type)) {
         return (T)NativeUnixSocket.getSocketOption(this.fd, name.level(), name.optionName(), Integer.class) != 0;
      }

      if (NamedInteger.HasOfValue.class.isAssignableFrom(type)) {
         int v = NativeUnixSocket.getSocketOption(this.fd, name.level(), name.optionName(), Integer.class);

         try {
            return (T)LocalAccess.invoke(type.getMethod("ofValue", int.class), null, new Object[]{v});
         } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException e) {
            throw new IOException("Value casting problem", e);
         }
      } else {
         return NativeUnixSocket.getSocketOption(this.fd, name.level(), name.optionName(), type);
      }
   }

   public <T> void setOption(AFSocketOption<T> name, T value) throws IOException {
      Object val;
      if (value instanceof Boolean) {
         val = (Boolean)value ? 1 : 0;
      } else if (value instanceof NamedInteger) {
         val = ((NamedInteger)value).value();
      } else {
         val = value;
      }

      int level = name.level();
      int optionName = name.optionName();
      NativeUnixSocket.setSocketOption(this.fd, level, optionName, val);
      if (level == 271 && optionName == 135) {
         try {
            Thread.sleep(1L);
         } catch (InterruptedException var7) {
         }
      }
   }
}
