package org.rusherhack.core.logging;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.logging.output.FileOutput;
import org.rusherhack.local.LocalAccess;

public abstract class Logger implements ILogger {
   public final List<ILog> outputs;
   private final String ț;
   private final ILogger Ͽ;
   private static String[] Ν;
   private static final long b = C_D10D50.a(-6913037795143308658L, -4065924418853103899L, MethodHandles.lookup().lookupClass()).a(246080940299872L);
   private static final String[] d;
   private static final String[] h;
   private static final Map i = new HashMap(13);
   private static final Object[] m = new Object[35];
   private static final String[] n = new String[35];

   @Override
   public ILogger getParent() {
      long var1 = b ^ 133277492408526L;
      long var10001 = 5729054618868311955L;
      return this.Ͽ;
   }

   @Override
   public void info(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/logging/Logger.b J
      // 03: ldc2_w 6474515672492
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -3251575472609198215
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/core/logging/Logger.Б ()[Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: aload 4
      // 1a: ifnull a3
      // 1d: ldc2_w -3250530179573384463
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: getfield org/rusherhack/core/logging/Logger.Ͽ Lorg/rusherhack/core/logging/ILogger;
      // 26: ifnull a2
      // 29: goto 39
      // 2c: ldc2_w -3247516947259668433
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: checkcast net/minecraft/class_151
      // 35: invokestatic org/rusherhack/core/logging/Logger.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38: athrow
      // 39: aload 1
      // 3a: ldc2_w -3250530179573384463
      // 3d: lload 2
      // 3e: pop2
      // 3f: pop2
      // 40: getfield org/rusherhack/core/logging/Logger.Ͽ Lorg/rusherhack/core/logging/ILogger;
      // 43: sipush 26180
      // 46: ldc2_w 6757815888930185380
      // 49: lload 2
      // 4a: lxor
      // 4b: pop2
      // 4c: pop
      // 4d: ldc "[%s] %s"
      // 4f: ldc2_w -3250694653606821811
      // 52: lload 2
      // 53: pop2
      // 54: pop2
      // 55: checkcast java/lang/String
      // 58: bipush 2
      // 59: bipush 1
      // 5a: dup
      // 5b: pop2
      // 5c: anewarray 4
      // 5f: bipush 1
      // 60: dup
      // 61: pop2
      // 62: dup
      // 63: bipush 3
      // 64: bipush 3
      // 65: ixor
      // 66: bipush 1
      // 67: dup
      // 68: pop2
      // 69: aload 1
      // 6a: ldc2_w -3251235724186088144
      // 6d: lload 2
      // 6e: pop2
      // 6f: pop2
      // 70: invokevirtual org/rusherhack/core/logging/Logger.getName ()Ljava/lang/String;
      // 73: aastore
      // 74: dup
      // 75: bipush 5
      // 76: bipush 2
      // 77: ishr
      // 78: dup
      // 79: dup
      // 7a: pop2
      // 7b: aload 0
      // 7c: aastore
      // 7d: ldc2_w -3251279588854597169
      // 80: lload 2
      // 81: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/logging/Logger.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: ldc2_w -3250909947112773571
      // 89: lload 2
      // 8a: pop2
      // 8b: pop2
      // 8c: checkcast java/lang/String
      // 8f: invokeinterface org/rusherhack/core/logging/ILog.info (Ljava/lang/String;)V 2
      // 94: return
      // 95: ldc2_w -3247516947259668433
      // 98: lload 2
      // 99: pop2
      // 9a: pop2
      // 9b: checkcast net/minecraft/class_151
      // 9e: invokestatic org/rusherhack/core/logging/Logger.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a1: athrow
      // a2: aload 1
      // a3: ldc2_w -3251409052245135294
      // a6: lload 2
      // a7: pop2
      // a8: pop2
      // a9: getfield org/rusherhack/core/logging/Logger.outputs Ljava/util/List;
      // ac: aload 0
      // ad: invokedynamic accept (Ljava/lang/String;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, org/rusherhack/core/logging/Logger.lambda$info$0 (Ljava/lang/String;Lorg/rusherhack/core/logging/ILog;)V, (Lorg/rusherhack/core/logging/ILog;)V ]
      // b2: ldc2_w -3247607331314858512
      // b5: lload 2
      // b6: pop2
      // b7: pop2
      // b8: checkcast java/util/function/Consumer
      // bb: invokeinterface java/lang/Iterable.forEach (Ljava/util/function/Consumer;)V 2
      // c0: return
   }

   public Logger(String var1, ILogger var2, Path var3) {
      long var4 = b ^ 107232288630619L;
      super();
      this.outputs = new ArrayList<>();
      this.ț = var1;
      this.Ͽ = var2;
      if (var3 != null) {
         long var10001 = -2875609023854642507L;
         List var8 = this.outputs;
         FileOutput var9 = new FileOutput(var3);
         long var10002 = -2876210219223966287L;
         var8.add(var9);
      }
   }

   @Deprecated
   public void log(String var1) {
   }

   @Override
   public void debug(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/logging/Logger.b J
      // 03: ldc2_w 74175069688590
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 3189203572904133083
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/core/logging/Logger.Б ()[Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: aload 4
      // 1a: ifnull a3
      // 1d: ldc2_w 3188982376718763091
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: getfield org/rusherhack/core/logging/Logger.Ͽ Lorg/rusherhack/core/logging/ILogger;
      // 26: ifnull a2
      // 29: goto 39
      // 2c: ldc2_w 3192144075182323341
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: checkcast net/minecraft/class_151
      // 35: invokestatic org/rusherhack/core/logging/Logger.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38: athrow
      // 39: aload 1
      // 3a: ldc2_w 3188982376718763091
      // 3d: lload 2
      // 3e: pop2
      // 3f: pop2
      // 40: getfield org/rusherhack/core/logging/Logger.Ͽ Lorg/rusherhack/core/logging/ILogger;
      // 43: sipush 28642
      // 46: ldc2_w 8976480079035848611
      // 49: lload 2
      // 4a: lxor
      // 4b: pop2
      // 4c: pop
      // 4d: ldc "[%s] %s"
      // 4f: ldc2_w 3189596969645721252
      // 52: lload 2
      // 53: pop2
      // 54: pop2
      // 55: checkcast java/lang/String
      // 58: bipush 2
      // 59: bipush 1
      // 5a: dup
      // 5b: pop2
      // 5c: anewarray 4
      // 5f: bipush 1
      // 60: dup
      // 61: pop2
      // 62: dup
      // 63: bipush 3
      // 64: bipush 4
      // 65: iand
      // 66: bipush 1
      // 67: dup
      // 68: pop2
      // 69: aload 1
      // 6a: ldc2_w 3189406983762408338
      // 6d: lload 2
      // 6e: pop2
      // 6f: pop2
      // 70: invokevirtual org/rusherhack/core/logging/Logger.getName ()Ljava/lang/String;
      // 73: aastore
      // 74: dup
      // 75: bipush 2
      // 76: bipush 3
      // 77: ixor
      // 78: dup
      // 79: dup
      // 7a: pop2
      // 7b: aload 0
      // 7c: aastore
      // 7d: ldc2_w 3189503899799979885
      // 80: lload 2
      // 81: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/logging/Logger.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: ldc2_w 3189072252255645235
      // 89: lload 2
      // 8a: pop2
      // 8b: pop2
      // 8c: checkcast java/lang/String
      // 8f: invokeinterface org/rusherhack/core/logging/ILog.debug (Ljava/lang/String;)V 2
      // 94: return
      // 95: ldc2_w 3192144075182323341
      // 98: lload 2
      // 99: pop2
      // 9a: pop2
      // 9b: checkcast net/minecraft/class_151
      // 9e: invokestatic org/rusherhack/core/logging/Logger.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a1: athrow
      // a2: aload 1
      // a3: ldc2_w 3189368930110705376
      // a6: lload 2
      // a7: pop2
      // a8: pop2
      // a9: getfield org/rusherhack/core/logging/Logger.outputs Ljava/util/List;
      // ac: aload 0
      // ad: invokedynamic accept (Ljava/lang/String;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, org/rusherhack/core/logging/Logger.lambda$debug$3 (Ljava/lang/String;Lorg/rusherhack/core/logging/ILog;)V, (Lorg/rusherhack/core/logging/ILog;)V ]
      // b2: ldc2_w 3192041426831342418
      // b5: lload 2
      // b6: pop2
      // b7: pop2
      // b8: checkcast java/util/function/Consumer
      // bb: invokeinterface java/lang/Iterable.forEach (Ljava/util/function/Consumer;)V 2
      // c0: ldc2_w 3188675431327826481
      // c3: lload 2
      // c4: pop2
      // c5: pop2
      // c6: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // c9: ifeq e9
      // cc: bipush 5
      // cd: anewarray 43
      // d0: ldc2_w 3189146258587201035
      // d3: lload 2
      // d4: invokedynamic Þ (Ljava/lang/Object;JJ)V bsm=org/rusherhack/core/logging/Logger.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d9: goto e9
      // dc: ldc2_w 3192144075182323341
      // df: lload 2
      // e0: pop2
      // e1: pop2
      // e2: checkcast net/minecraft/class_151
      // e5: invokestatic org/rusherhack/core/logging/Logger.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // e8: athrow
      // e9: return
   }

   @Override
   public void warn(String var1) {
      long var2 = b ^ 90422232059299L;
      String var5 = var1;
      Logger var6 = this;

      try {
         long var9 = -5553892886478185730L;
         if (var6.Ͽ != null) {
            var9 = -5553892886478185730L;
            ILogger var8 = var6.Ͽ;
            short var13 = 19047;
            long var16 = 8451971111292103818L ^ var2;
            var16 = -5553315746373773303L;
            String var14 = "[%s] %s";
            int var10004 = 1;
            Object[] var18 = new Object[2];
            var10004 = (boolean)1;
            var10004 = 5 >> 3;
            int var10006 = 1;
            long var22 = -5553468804225995457L;
            var18[var10004] = var6.getName();
            var10006 = 5 >> 2;
            var18[5 >> 2] = var5;
            String var15 = d<"Þ">(var14, var18, -5553371896979482176L, var2);
            var16 = -5553246858251515454L;
            var8.warn(var15);
            return;
         }
      } catch (class_151 var4) {
         long var10001 = -5556923707228182496L;
         throw b(var4);
      }

      long var10 = -5552943357283463091L;
      List var7 = this.outputs;
      Consumer var11 = var1x -> {
         long var2x = b ^ 80605440773496L;
         long var10002x = 3618075046619302169L;
         var1x.warn(var1);
      };
      long var10002 = -5557026836665899521L;
      var7.forEach(var11);
   }

   public Logger(String var1) {
      this(var1, (Path)null);
   }

   @Override
   public String getName() {
      long var1 = b ^ 87407397734109L;
      long var10001 = -5071327821782277312L;
      return this.ț;
   }

   @Override
   public void error(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/logging/Logger.b J
      // 03: ldc2_w 105682112007468
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -981660849002553351
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/core/logging/Logger.Б ()[Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: aload 4
      // 1a: ifnull a3
      // 1d: ldc2_w -980753396499916175
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: getfield org/rusherhack/core/logging/Logger.Ͽ Lorg/rusherhack/core/logging/ILogger;
      // 26: ifnull a2
      // 29: goto 39
      // 2c: ldc2_w -977591767227635537
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: checkcast net/minecraft/class_151
      // 35: invokestatic org/rusherhack/core/logging/Logger.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38: athrow
      // 39: aload 1
      // 3a: ldc2_w -980753396499916175
      // 3d: lload 2
      // 3e: pop2
      // 3f: pop2
      // 40: getfield org/rusherhack/core/logging/Logger.Ͽ Lorg/rusherhack/core/logging/ILogger;
      // 43: sipush 20148
      // 46: ldc2_w 4399085685626710229
      // 49: lload 2
      // 4a: lxor
      // 4b: pop2
      // 4c: pop
      // 4d: ldc "[%s] %s"
      // 4f: ldc2_w -980848407221690163
      // 52: lload 2
      // 53: pop2
      // 54: pop2
      // 55: checkcast java/lang/String
      // 58: bipush 2
      // 59: bipush 1
      // 5a: dup
      // 5b: pop2
      // 5c: anewarray 4
      // 5f: bipush 1
      // 60: dup
      // 61: pop2
      // 62: dup
      // 63: bipush 3
      // 64: bipush 3
      // 65: ixor
      // 66: bipush 1
      // 67: dup
      // 68: pop2
      // 69: aload 1
      // 6a: ldc2_w -981450841609327184
      // 6d: lload 2
      // 6e: pop2
      // 6f: pop2
      // 70: invokevirtual org/rusherhack/core/logging/Logger.getName ()Ljava/lang/String;
      // 73: aastore
      // 74: dup
      // 75: bipush 3
      // 76: bipush 1
      // 77: ishr
      // 78: dup
      // 79: dup
      // 7a: pop2
      // 7b: aload 0
      // 7c: aastore
      // 7d: ldc2_w -981424569126626993
      // 80: lload 2
      // 81: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/logging/Logger.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: ldc2_w -980981815494697081
      // 89: lload 2
      // 8a: pop2
      // 8b: pop2
      // 8c: checkcast java/lang/String
      // 8f: invokeinterface org/rusherhack/core/logging/ILog.error (Ljava/lang/String;)V 2
      // 94: return
      // 95: ldc2_w -977591767227635537
      // 98: lload 2
      // 99: pop2
      // 9a: pop2
      // 9b: checkcast net/minecraft/class_151
      // 9e: invokestatic org/rusherhack/core/logging/Logger.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a1: athrow
      // a2: aload 1
      // a3: ldc2_w -981563386569797438
      // a6: lload 2
      // a7: pop2
      // a8: pop2
      // a9: getfield org/rusherhack/core/logging/Logger.outputs Ljava/util/List;
      // ac: aload 0
      // ad: invokedynamic accept (Ljava/lang/String;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, org/rusherhack/core/logging/Logger.lambda$error$2 (Ljava/lang/String;Lorg/rusherhack/core/logging/ILog;)V, (Lorg/rusherhack/core/logging/ILog;)V ]
      // b2: ldc2_w -977760867916700304
      // b5: lload 2
      // b6: pop2
      // b7: pop2
      // b8: checkcast java/util/function/Consumer
      // bb: invokeinterface java/lang/Iterable.forEach (Ljava/util/function/Consumer;)V 2
      // c0: aload 4
      // c2: ifnonnull fc
      // c5: ldc2_w -980897928055950986
      // c8: lload 2
      // c9: pop2
      // ca: pop2
      // cb: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // ce: ifeq f2
      // d1: goto e1
      // d4: ldc2_w -977591767227635537
      // d7: lload 2
      // d8: pop2
      // d9: pop2
      // da: checkcast net/minecraft/class_151
      // dd: invokestatic org/rusherhack/core/logging/Logger.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // e0: athrow
      // e1: bipush 0
      // e2: goto f3
      // e5: ldc2_w -977591767227635537
      // e8: lload 2
      // e9: pop2
      // ea: pop2
      // eb: checkcast net/minecraft/class_151
      // ee: invokestatic org/rusherhack/core/logging/Logger.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // f1: athrow
      // f2: bipush 1
      // f3: ldc2_w -981602420797472763
      // f6: lload 2
      // f7: pop2
      // f8: pop2
      // f9: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // fc: return
   }

   public Logger(String var1, ILogger var2) {
      this(var1, var2, null);
   }

   public Logger(String var1, Path var2) {
      this(var1, null, var2);
   }

   public static void յ(String[] var0) {
      Ν = var0;
   }

   public static String[] Б() {
      return Ν;
   }

   static {
      long var9 = b ^ 15715386500594L;
      a();
      String[] var10000 = new String[4];
      d<"Þ">(var10000, -7296303511301351177L, var9);
      Cipher var0;
      Cipher var13 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var13.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[4];
      int var5 = 0;
      String var4 = "\u0099ùÇ\u0003|×\u0018¥ÙýæùÊ½\u009f£\u0010ú¹`\u0016Í\u0092p/\u001d\u009d\u0093M³&\u0003Ö";
      int var6 = "\u0099ùÇ\u0003|×\u0018¥ÙýæùÊ½\u009f£\u0010ú¹`\u0016Í\u0092p/\u001d\u009d\u0093M³&\u0003Ö".length();
      char var3 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var14 = var4.substring(++var12, var12 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var14.getBytes("ISO-8859-1"));
            String var20 = b(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var20;
                  if ((var12 += var3) >= var6) {
                     d = var7;
                     h = new String[4];
                     return;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var20;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = "ñ¿\u0019Ø¦Î¯A\r\u001f\u0015\u00021\u0099\u0019\u008c\u0010Þäë\u000f#¨b\fàÝöÇ]þ\u001a¾";
                  var6 = "ñ¿\u0019Ø¦Î¯A\r\u001f\u0015\u00021\u0099\u0019\u008c\u0010Þäë\u000f#¨b\fàÝöÇ]þ\u001a¾".length();
                  var3 = 16;
                  var12 = -1;
            }

            var14 = var4.substring(++var12, var12 + var3);
            var10001 = 0;
         }
      }
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 5126;
      if (h[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])i.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/core/logging/Logger", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = d[var5].getBytes("ISO-8859-1");
         h[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return h[var5];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/core/logging/Logger" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (n[var4] != null) {
         return var4;
      } else {
         Object var5 = m[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 62;
               case 1 -> 38;
               case 2 -> 59;
               case 3 -> 47;
               case 4 -> 56;
               case 5 -> 17;
               case 6 -> 23;
               case 7 -> 27;
               case 8 -> 29;
               case 9 -> 45;
               case 10 -> 12;
               case 11 -> 1;
               case 12 -> 35;
               case 13 -> 6;
               case 14 -> 42;
               case 15 -> 57;
               case 16 -> 9;
               case 17 -> 33;
               case 18 -> 50;
               case 19 -> 49;
               case 20 -> 18;
               case 21 -> 26;
               case 22 -> 22;
               case 23 -> 16;
               case 24 -> 58;
               case 25 -> 0;
               case 26 -> 41;
               case 27 -> 11;
               case 28 -> 46;
               case 29 -> 4;
               case 30 -> 51;
               case 31 -> 31;
               case 32 -> 24;
               case 33 -> 14;
               case 34 -> 15;
               case 35 -> 28;
               case 36 -> 39;
               case 37 -> 3;
               case 38 -> 54;
               case 39 -> 40;
               case 40 -> 63;
               case 41 -> 7;
               case 42 -> 2;
               case 43 -> 21;
               case 44 -> 10;
               case 45 -> 8;
               case 46 -> 53;
               case 47 -> 20;
               case 48 -> 25;
               case 49 -> 30;
               case 50 -> 37;
               case 51 -> 48;
               case 52 -> 43;
               case 53 -> 19;
               case 54 -> 55;
               case 55 -> 36;
               case 56 -> 5;
               case 57 -> 34;
               case 58 -> 61;
               case 59 -> 44;
               case 60 -> 13;
               case 61 -> 60;
               case 62 -> 32;
               default -> 52;
            };
            int[] var7 = new int[6];

            for (int var8 = 0; var8 < 6; var8++) {
               int var9 = 7 * (5 - var8);
               int var10 = (int)(var0 >>> var9 & 127L);
               var10 -= var6;
               if (var10 < 0) {
                  var10 += 128;
               }

               var7[var8] = var10;
            }

            char[] var13 = ((String)var5).toCharArray();

            for (int var14 = 0; var14 < var13.length; var14++) {
               int var16 = var7[var14 % var7.length];
               if (var16 == 0) {
                  break;
               }

               var13[var14] = (char)(var13[var14] ^ var16);
            }

            n[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      m[0] = "\u0017WS[U3\u000bMQ\u0007O'\u001bN\u001a\u0016H4\u001d\u000bX\u001a@!\u0011KS[k)\u001fBQ\u0007";
      m[1] = "*\u001dob/Y_=dm>\u0016\"%wj7_J";
      m[2] = void.class;
      n[2] = "java/lang/Void";
      m[3] = "wdz\u007fj~k~x#pj{}32wy}8q>\u007flqxz\u007fQGwq";
      m[4] = "\u0001\u0016@\u0012;:\n\u0019Q]F\"\u0019\u001eX\u0014";
      m[5] = "Ss\u000f\r\fXOi\rQ\u0016L_jF@\u0011_Y/\u001bF\nYUo\u000f\r-HHu\u0001M\u0019";
      m[6] = boolean.class;
      n[6] = "java/lang/Boolean";
      m[7] = "=$TXq?!>V\u0004k+1=\u001d\u0015l87x_\u0019d-;8TXJ\u0006=1T\u0013q";
      m[8] = "XS\u0010\u0005Tq-s\u001b\nE>Pk\b\rLw8";
      m[9] = "\\.<\u000b\u0004|B&&Df`E;";
      m[10] = "\"Zdf\u000b[Wzoi\u001a\u00146tdb\u001eNB";
      m[11] = "X|1HMwDf3\u0014WcTex\u0005SkR`\"H^r^ #\u000f\u0011u^`2\tH,`g8\u0002Puta8\u0012ZlCF7\b[nR|\u0014\u0007Lg";
      m[12] = "v\u007f$_vWhw>\u0010>Wr}&W7L2]=P+Wq{ ";
      m[13] = "S\u0007Uve6S\u0007B*i9ILB4i,N=\u0010m9";
      m[14] = "?\u0015\\=O}#\u000f^aUi3\f\u0015pQa5\tO=\\x9INgTd#ITqWm3\u0013H=md1\u001e^atf \u0012O";
      m[15] = "\u0005\u00140. r\u000e\u001b!aA|\u0005\u0010%;";
      m[16] = "gS8>Q-c\u00102a7Ց\\\u00146}Rh-\u0012\"9IP";
      m[17] = "(C4(@(~\u0001#0}2t\u0016=KG-y\t!pF(m\u0018Zr\u0004+u\u0015#qFcix";
      m[18] = "\u0006Uxvl,P\u0017onQ:F\u0014qoQmB\u0005gnjlG\u0011v\u0015h.D\t{lkl\f\u0015\u0016";
      m[19] = "Fi\u000e\u000f\u001c>\u001d7Y\u0006pl\u0014f?\u0003\u0001tFp\u000eW\bdB\n\u0003\u0007\b`@{\u0005\u0013L{x";
      m[20] = "_\u000b}'{~\u0012K8m\u0000*n@;=q}UA>)`\u0006T\u0004.'{=U\u0001:6\u0000";
      m[21] = "5fea\u0002\u00031%o>dΥ\u000e!k\"\u0001F\u007f'\u007ff\u001a~";
      m[22] = "H\u0011.\u0011](\u001eS9\t`?\u001f@=\u001d`i\fA1\t[h\tU rY*\nM-\u000bZhBQ@";
      m[23] = "!\u0016\u0004\u0011*T \u0015\u0014cϦh\"VC\u0001+T~QH\u000f";
      m[24] = "\u0010\u0013\u001fF.U\u0011\u0010\u000f4Ќi\u0010U\u001b\bhW\u0016PRF\u0015";
      m[25] = "\u0001\bN=`*\u0000\u000b^OԦ\u0016\u0001NJs&(\u0007K\u0003=[/F\fT\"\",\u0004DHO";
      m[26] = "\u0015X\u0015s#[\u0014[\u0005\u0001\u007f\u001aW\\\u0015}cg\u0015GYdt\\N\u0019\u000em";
      m[27] = "\u0006'wG?%\u0002d}\u0018YƼ=`y\u0004<`Lfm@'X\u0004%l\u001b4!\u0007g$\u0007Y";
      m[28] = "H\u001aQc#\u0010I\u001fErXE\u0015\u001e_{$+H\u001aQc#\u0010I\u001fErX\u0014\u001dZ_)eB\u001b\u000e]\u0012bU\u0019\u0015A)cP\r\u0004:";
      m[29] = "Bf-e\u001crCe=\u0017H#\u0000\\9rJNFd;f\\uGa/w'";
      m[30] = "`S\f#ZW6\u0011\u001b;gS3\u0012\u0004@]R1\u0019\u0019{\\W%\bby\u001eT=\u0005\u001bz\\\u001c!h";
      m[31] = "Hklvq\u0013\u0003lnw\u0010\u0007xlb'aPCmg3p+B(w=k\u0010C-c,\u0010";
      m[32] = "l\u0002eP`_7\\2Y\f\n5\u001b\u0019\\g\u0004RQ1Jp\u001f=\u0004l\ftdk\u0018,Ra\u001dhZdN\f";
      m[33] = "sM'L,urN7>ȄIwO1OlrvJ%^";
      m[34] = "j'b\u001b\u0001rk$riPNe5&\u0015S</&\u007f\u0013:\u007f:bc\u0000H5);ei";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = m[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(n[var4]);
            m[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = b(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = n[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               m[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     m[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals("java.lang.Object")) {
               StringBuffer var19 = new StringBuffer();
               var19.append("NoSuchFieldException in ").append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b(1114196393780570L, 0L);
            }
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = b(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = n[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         int var11 = -1;
         int var12 = var9;

         do {
            var11++;
            var12++;
         } while ((var12 = var6.indexOf(8, var12)) > -1);

         int var13;
         Class[] var14 = new Class[var13 = var11 - 1];
         Class var15 = null;
         var12 = var9 + 1;

         for (int var16 = 0; var16 < var11; var16++) {
            int var17 = var6.indexOf(8, var12);
            var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = a(var23, var10, var15, var13, var14);
            if (var26 != null) {
               m[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(1114196393780570L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = b(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     m[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals("java.lang.Object")) {
               StringBuffer var28 = new StringBuffer();
               var28.append("NoSuchMethodException in ").append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append(", ");
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(1114196393780570L, 0L);
            }
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'P' && var8 != 197 && var8 != 238 && var8 != 'u') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 165) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 222) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'P') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 197) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 238) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append(" : ")
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : " null "))
            .append(" : ")
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/core/logging/Logger" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
