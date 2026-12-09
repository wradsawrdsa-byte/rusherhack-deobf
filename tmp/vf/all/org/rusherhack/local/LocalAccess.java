package org.rusherhack.local;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.Proxy;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.net.http.HttpClient;
import java.util.ArrayList;
import java.util.Collections;
import javax.imageio.ImageIO;

public final class LocalAccess {
   private LocalAccess() {
   }

   public static void requireLocal(URL var0) throws IOException {
      String var1 = var0.getProtocol();
      if (!var1.equals("file") || var0.getHost() != null && !var0.getHost().isEmpty()) {
         if (var1.equals("jar")) {
            String var5 = var0.getFile();
            int var3 = var5.indexOf("!/");
            if (var3 > 0) {
               requireLocal(new URL(var5.substring(0, var3)));
               return;
            }
         }

         throw new IOException("Remote resources are disabled");
      } else {
         try {
            String var2 = var0.toURI().getPath().replace('\\', '/');
            if (var2.startsWith("//") || var2.startsWith("/UNC/")) {
               throw new IOException("Network file paths are disabled");
            }
         } catch (URISyntaxException var4) {
            throw new IOException("Invalid resource", var4);
         }
      }
   }

   public static InputStream openStream(URL var0) throws IOException {
      requireLocal(var0);
      return var0.openStream();
   }

   public static URLConnection openConnection(URL var0) throws IOException {
      requireLocal(var0);
      return var0.openConnection();
   }

   public static URLConnection openConnection(URL var0, Proxy var1) throws IOException {
      return openConnection(var0);
   }

   public static BufferedImage readImage(URL var0) throws IOException {
      BufferedImage var2;
      try (InputStream var1 = openStream(var0)) {
         var2 = ImageIO.read(var1);
      }

      return var2;
   }

   public static Process start(ProcessBuilder var0) throws IOException {
      throw new IOException("External process launch is disabled");
   }

   private static boolean denied(Class<?> var0, String var1) {
      String var2 = var0.getName();
      if (!var2.startsWith("java.net.http.") || !var1.startsWith("send") && !var1.contains("WebSocket")) {
         if (var2.startsWith("java.net.") || var2.startsWith("javax.net.") || var2.startsWith("sun.net.")) {
            return var1.equals("connect")
               || var1.equals("bind")
               || var1.equals("accept")
               || var1.equals("send")
               || var1.equals("receive")
               || var1.equals("getByName")
               || var1.equals("getAllByName")
               || var1.equals("getLocalHost")
               || var1.equals("isReachable")
               || var1.equals("getInputStream")
               || var1.equals("getOutputStream")
               || var1.equals("getContent")
               || var1.equals("getResponseCode");
         } else if (!var2.startsWith("java.nio.channels.") || !var2.contains("Socket") && !var2.contains("Datagram")) {
            if (var2.startsWith("io.netty.bootstrap.")) {
               return true;
            } else if (var2.startsWith("com.mojang.authlib.yggdrasil.") || var2.startsWith("com.mojang.authlib.minecraft.client.")) {
               return true;
            } else if (!var2.startsWith("java.awt.Desktop") || !var1.equals("browse") && !var1.equals("mail")) {
               return var2.equals("java.lang.Runtime") && var1.startsWith("exec")
                  ? true
                  : var2.equals("java.lang.ProcessBuilder") && (var1.equals("start") || var1.equals("startPipeline"));
            } else {
               return true;
            }
         } else {
            return true;
         }
      } else {
         return true;
      }
   }

   private static MethodHandle replacement(Class<?> var0, String var1, MethodType var2, boolean var3) throws ReflectiveOperationException {
      Lookup var4 = MethodHandles.lookup();
      if (HttpClient.class.isAssignableFrom(var0)) {
         if (var3 && var1.equals("newHttpClient")) {
            return var4.findStatic(LocalHttp.class, "client", var2);
         }

         if (var3 && var1.equals("newBuilder")) {
            return var4.findStatic(LocalHttp.class, "builder", var2);
         }

         if (!var3 && var1.equals("send") && var2.parameterCount() == 2) {
            MethodHandle var7 = var4.findStatic(LocalHttp.class, "read", var2);
            return MethodHandles.dropArguments(var7, 0, var0);
         }
      }

      if (var0 != URL.class || !var1.equals("openStream") && !var1.equals("openConnection")) {
         if (var0 == ImageIO.class && var1.equals("read") && var2.parameterCount() == 1 && var2.parameterType(0) == URL.class) {
            return var4.findStatic(LocalAccess.class, "readImage", var2);
         } else if (var0 == Method.class && var1.equals("invoke")) {
            return var4.findStatic(LocalAccess.class, "invoke", var2.insertParameterTypes(0, Method.class));
         } else if (denied(var0, var1)) {
            MethodType var5 = var3 ? var2 : var2.insertParameterTypes(0, var0);
            MethodHandle var6 = MethodHandles.throwException(var5.returnType(), IOException.class).bindTo(new IOException("Remote service is disabled"));
            return MethodHandles.dropArguments(var6, 0, var5.parameterList());
         } else {
            return null;
         }
      } else {
         return var4.findStatic(LocalAccess.class, var1, var2.insertParameterTypes(0, URL.class));
      }
   }

   public static MethodHandle findVirtual(Lookup var0, Class<?> var1, String var2, MethodType var3) throws ReflectiveOperationException {
      MethodHandle var4 = replacement(var1, var2, var3, false);
      return var4 != null ? var4 : var0.findVirtual(var1, var2, var3);
   }

   public static MethodHandle findStatic(Lookup var0, Class<?> var1, String var2, MethodType var3) throws ReflectiveOperationException {
      MethodHandle var4 = replacement(var1, var2, var3, true);
      return var4 != null ? var4 : var0.findStatic(var1, var2, var3);
   }

   public static MethodHandle findSpecial(Lookup var0, Class<?> var1, String var2, MethodType var3, Class<?> var4) throws ReflectiveOperationException {
      MethodHandle var5 = replacement(var1, var2, var3, false);
      return var5 != null ? var5 : var0.findSpecial(var1, var2, var3, var4);
   }

   public static Object invoke(Method var0, Object var1, Object[] var2) throws ReflectiveOperationException {
      MethodType var3 = MethodType.methodType(var0.getReturnType(), var0.getParameterTypes());
      MethodHandle var4 = replacement(var0.getDeclaringClass(), var0.getName(), var3, Modifier.isStatic(var0.getModifiers()));
      if (var4 == null) {
         return var0.invoke(var1, var2);
      } else {
         ArrayList var5 = new ArrayList();
         if (!Modifier.isStatic(var0.getModifiers())) {
            var5.add(var1);
         }

         if (var2 != null) {
            Collections.addAll(var5, var2);
         }

         try {
            return var4.invokeWithArguments(var5);
         } catch (Throwable var7) {
            throw new InvocationTargetException(var7);
         }
      }
   }
}
