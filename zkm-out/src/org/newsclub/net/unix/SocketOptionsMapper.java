package org.newsclub.net.unix;

import java.net.SocketOption;
import java.net.StandardSocketOptions;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public final class SocketOptionsMapper {
   private static final Map<SocketOption<?>, SocketOptionsMapper.SocketOptionRef> SOCKET_OPTIONS = new HashMap<>();
   public static final Set<SocketOption<?>> SUPPORTED_SOCKET_OPTIONS;

   private static <T> void registerSocketOption(SocketOption<T> option, int socketOptionsId, boolean supported) {
      SOCKET_OPTIONS.put(option, new SocketOptionsMapper.SocketOptionRef(socketOptionsId, supported));
   }

   public static Integer resolve(SocketOption<?> option) {
      SocketOptionsMapper.SocketOptionRef ref = SOCKET_OPTIONS.get(option);
      return ref == null ? null : SocketOptionsMapper.SocketOptionRef.access$100(ref);
   }

   static {
      registerSocketOption(StandardSocketOptions.SO_KEEPALIVE, 8, false);
      registerSocketOption(StandardSocketOptions.SO_SNDBUF, 4097, true);
      registerSocketOption(StandardSocketOptions.SO_RCVBUF, 4098, true);
      registerSocketOption(StandardSocketOptions.SO_REUSEADDR, 4, true);
      registerSocketOption(StandardSocketOptions.SO_LINGER, 128, true);
      registerSocketOption(StandardSocketOptions.IP_TOS, 3, false);
      registerSocketOption(StandardSocketOptions.TCP_NODELAY, 1, false);
      Set<SocketOption<?>> supportedOptions = new HashSet<>();

      for (Entry<SocketOption<?>, SocketOptionsMapper.SocketOptionRef> en : SOCKET_OPTIONS.entrySet()) {
         if (SocketOptionsMapper.SocketOptionRef.access$000(en.getValue())) {
            supportedOptions.add(en.getKey());
         }
      }

      SUPPORTED_SOCKET_OPTIONS = Collections.unmodifiableSet(supportedOptions);
   }

   private static final class SocketOptionRef {
      private final int optionId;
      private final boolean supported;

      public SocketOptionRef(int optionId, boolean supported) {
         this.optionId = optionId;
         this.supported = supported;
      }

      public static boolean access$000(SocketOptionsMapper.SocketOptionRef var0) {
         return var0.supported;
      }

      public static int access$100(SocketOptionsMapper.SocketOptionRef var0) {
         return var0.optionId;
      }
   }
}
