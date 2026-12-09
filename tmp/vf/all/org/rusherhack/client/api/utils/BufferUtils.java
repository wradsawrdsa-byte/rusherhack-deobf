package org.rusherhack.client.api.utils;

import java.io.File;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.system.MemoryUtil.MemoryAllocator;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class BufferUtils {
   public static final MemoryAllocator ALLOCATOR;
   private static final long a = C_D10D50.a(-4380045534569640234L, 524045515100601709L, MethodHandles.lookup().lookupClass()).a(66218645337926L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;
   private static final Object[] f = new Object[43];
   private static final String[] g = new String[43];

   public static ByteBuffer resize(ByteBuffer param0, int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/utils/BufferUtils.a J
      // 03: ldc2_w 49233407948404
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -8589004556493597366
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/utils/ItemUtils.ү ()Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: iload 1
      // 15: istore 0
      // 16: astore 1
      // 17: ldc2_w -8589069110618891208
      // 1a: lload 2
      // 1b: pop2
      // 1c: pop2
      // 1d: getstatic org/rusherhack/client/api/utils/BufferUtils.ALLOCATOR Lorg/lwjgl/system/MemoryUtil$MemoryAllocator;
      // 20: aload 1
      // 21: ldc2_w -8592536876606436982
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: checkcast java/nio/Buffer
      // 2a: invokestatic org/lwjgl/system/MemoryUtil.memAddress0 (Ljava/nio/Buffer;)J
      // 2d: iload 0
      // 2e: i2l
      // 2f: ldc2_w -8589299900985535675
      // 32: lload 2
      // 33: pop2
      // 34: pop2
      // 35: invokeinterface org/lwjgl/system/MemoryUtil$MemoryAllocator.realloc (JJ)J 5
      // 3a: dup2
      // 3b: lstore 5
      // 3d: aload 4
      // 3f: ifnonnull a5
      // 42: lconst_0
      // 43: lcmp
      // 44: ifne a3
      // 47: goto 57
      // 4a: ldc2_w -8591907965813216613
      // 4d: lload 2
      // 4e: pop2
      // 4f: pop2
      // 50: checkcast java/lang/Throwable
      // 53: invokestatic org/rusherhack/client/api/utils/BufferUtils.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 56: athrow
      // 57: new java/lang/OutOfMemoryError
      // 5a: dup
      // 5b: aload 1
      // 5c: ldc2_w -8589433818227833904
      // 5f: lload 2
      // 60: pop2
      // 61: pop2
      // 62: invokevirtual java/nio/Buffer.capacity ()I
      // 65: iload 0
      // 66: sipush 11130
      // 69: ldc2_w 5658241408370777028
      // 6c: lload 2
      // 6d: lxor
      // 6e: pop2
      // 6f: pop
      // 70: ldc "Failed to resize buffer from "
      // 72: dup_x2
      // 73: pop
      // 74: sipush 10154
      // 77: ldc2_w 3500662631563728663
      // 7a: lload 2
      // 7b: lxor
      // 7c: pop2
      // 7d: pop
      // 7e: ldc " bytes to "
      // 80: swap
      // 81: sipush 25816
      // 84: ldc2_w 5406545011534419044
      // 87: lload 2
      // 88: lxor
      // 89: pop2
      // 8a: pop
      // 8b: ldc " bytes"
      // 8d: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001\u0001" ]
      // 92: invokespecial java/lang/OutOfMemoryError.<init> (Ljava/lang/String;)V
      // 95: athrow
      // 96: ldc2_w -8591907965813216613
      // 99: lload 2
      // 9a: pop2
      // 9b: pop2
      // 9c: checkcast java/lang/Throwable
      // 9f: invokestatic org/rusherhack/client/api/utils/BufferUtils.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // a2: athrow
      // a3: lload 5
      // a5: iload 0
      // a6: ldc2_w -8592286815081503557
      // a9: lload 2
      // aa: pop2
      // ab: pop2
      // ac: invokestatic org/lwjgl/system/MemoryUtil.memByteBuffer (JI)Ljava/nio/ByteBuffer;
      // af: areturn
   }

   public static ByteBuffer resourceToByteBuffer(ClassLoader var0, String var1) {
      long var2 = a ^ 82671546099347L;
      long var10002 = 6351401826666407579L;
      InputStream var6 = var0.getResourceAsStream(var1);
      long var10001 = 6353045260293437891L;
      return inputStreamToByteBuffer(var6);
   }

   public static ByteBuffer fileToByteBuffer(File var0) {
      long var1 = a ^ 132539096025586L;
      long var10001 = -627657573752523121L;
      Path var10000 = var0.toPath();
      int var4 = 5 >> 3;
      boolean var10003 = true;
      OpenOption[] var5 = new OpenOption[var4];
      var10003 = true;
      InputStream var3 = b<"ë">(var10000, var5, -627515015477024472L, var1);
      var10001 = -627198015733803358L;
      return inputStreamToByteBuffer(var3);
   }

   public static ByteBuffer inputStreamToByteBuffer(InputStream var0) {
      long var1 = a ^ 11354238731411L;
      int var10000 = (int)e;
      boolean var10002 = true;
      ByteBuffer var3 = b<"ë">(var10000, -422198482717676446L, var1);
      ReadableByteChannel var10 = b<"ë">(var0, -422015185936185648L, var1);

      try {
         while (true) {
            int var5;
            var10000 = var5 = b<"M">(var10, var3, -420561458819363299L, var1);

            try {
               boolean var10003 = true;
               if (var10000 == -1) {
                  break;
               }

               if (var5 != 0) {
                  continue;
               }
            } catch (Throwable var8) {
               throw b<"ë">(var8, -422124853969168260L, var1);
            }

            int var10001 = b<"M">(var3, -420218054381997769L, var1);
            int var10004 = 1;
            var10001 *= 3;
            var10004 = 2 ^ 3;
            var3 = b<"ë">(var3, var10001 >> (2 ^ 3), -421739295337933502L, var1);
         }
      } catch (Throwable var9) {
         if (var10 != null) {
            try {
               b<"M">(var10, -421402546062133873L, var1);
            } catch (Throwable var6) {
               b<"M">(var9, var6, -421678830530223222L, var1);
               throw var9;
            }

            throw var9;
         }

         throw var9;
      }

      label39: {
         try {
            if (var10 != null) {
               var13 = var3;
               b<"M">(var10, -421402546062133873L, var1);
               break label39;
            }
         } catch (Throwable var7) {
            throw b<"ë">(var7, -422124853969168260L, var1);
         }

         var13 = var3;
      }

      boolean var15 = true;
      b<"M">(var13, (byte)0, -420485277311195261L, var1);
      b<"M">(var3, -421842640663865624L, var1);
      return var3;
   }

   public static ByteBuffer create(int param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/utils/BufferUtils.a J
      // 03: ldc2_w 5696568383074
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 7555791359800063324
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/utils/ItemUtils.ү ()Ljava/lang/String;
      // 11: astore 3
      // 12: ldc2_w 7555728250264239150
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/api/utils/BufferUtils.ALLOCATOR Lorg/lwjgl/system/MemoryUtil$MemoryAllocator;
      // 1b: iload 0
      // 1c: i2l
      // 1d: ldc2_w 7554984574944298618
      // 20: lload 1
      // 21: pop2
      // 22: pop2
      // 23: invokeinterface org/lwjgl/system/MemoryUtil$MemoryAllocator.malloc (J)J 3
      // 28: dup2
      // 29: lstore 4
      // 2b: aload 3
      // 2c: ifnonnull 7a
      // 2f: lconst_0
      // 30: lcmp
      // 31: ifne 78
      // 34: goto 44
      // 37: ldc2_w 7554015226123733645
      // 3a: lload 1
      // 3b: pop2
      // 3c: pop2
      // 3d: checkcast java/lang/Throwable
      // 40: invokestatic org/rusherhack/client/api/utils/BufferUtils.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 43: athrow
      // 44: new java/lang/OutOfMemoryError
      // 47: dup
      // 48: iload 0
      // 49: sipush 29531
      // 4c: ldc2_w 3445448517969617906
      // 4f: lload 1
      // 50: lxor
      // 51: pop2
      // 52: pop
      // 53: ldc "Failed to allocate "
      // 55: swap
      // 56: sipush 26428
      // 59: ldc2_w 1308550516774844305
      // 5c: lload 1
      // 5d: lxor
      // 5e: pop2
      // 5f: pop
      // 60: ldc " bytes"
      // 62: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 67: invokespecial java/lang/OutOfMemoryError.<init> (Ljava/lang/String;)V
      // 6a: athrow
      // 6b: ldc2_w 7554015226123733645
      // 6e: lload 1
      // 6f: pop2
      // 70: pop2
      // 71: checkcast java/lang/Throwable
      // 74: invokestatic org/rusherhack/client/api/utils/BufferUtils.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 77: athrow
      // 78: lload 4
      // 7a: iload 0
      // 7b: ldc2_w 7553725435955020973
      // 7e: lload 1
      // 7f: pop2
      // 80: pop2
      // 81: invokestatic org/lwjgl/system/MemoryUtil.memByteBuffer (JI)Ljava/nio/ByteBuffer;
      // 84: areturn
   }

   static {
      long var14 = a ^ 98436259039038L;
      a();
      Cipher var5;
      Cipher var10000 = var5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var14 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)((int)(var14 << var6 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var12 = new String[5];
      int var10 = 0;
      String var9 = "c¬V\u0012\u0089g\u0088Y\u0097ÇÅ&oãÊÌ\u0081Ãê\u009cx7ÍÍ4h-\u009dÄ>M²\u008fà½DO\u0094Â°8\u007f0JÁKG\u0088¥]QKñW\u0095\u0095WÛ\u000f\u008b\u0007¨¯É}\f\\3rÃ)òÏ\u0010ðÌóôzMÆ\u0007õÁ\u009d^ëóN®\u009d´e0õÂs\u0018|j\u001a¡}\u0098ë!n\u000eäµL\u008a8\u0089\u009f¸\u0099\u0003ø\u0013]\u0082";
      int var11 = "c¬V\u0012\u0089g\u0088Y\u0097ÇÅ&oãÊÌ\u0081Ãê\u009cx7ÍÍ4h-\u009dÄ>M²\u008fà½DO\u0094Â°8\u007f0JÁKG\u0088¥]QKñW\u0095\u0095WÛ\u000f\u008b\u0007¨¯É}\f\\3rÃ)òÏ\u0010ðÌóôzMÆ\u0007õÁ\u009d^ëóN®\u009d´e0õÂs\u0018|j\u001a¡}\u0098ë!n\u000eäµL\u008a8\u0089\u009f¸\u0099\u0003ø\u0013]\u0082"
         .length();
      char var8 = '(';
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var9.substring(++var17, var17 + var8);
         byte var10001 = -1;

         while (true) {
            byte[] var13 = var5.doFinal(var18.getBytes("ISO-8859-1"));
            String var28 = a(var13).intern();
            switch (var10001) {
               case 0:
                  var12[var10++] = var28;
                  if ((var17 += var8) >= var11) {
                     b = var12;
                     c = new String[5];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var14 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var14 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -6862442268621467003L;
                     byte[] var4 = var0.doFinal(
                        new byte[]{
                           (byte)((int)(var2 >>> 56)),
                           (byte)((int)(var2 >>> 48)),
                           (byte)((int)(var2 >>> 40)),
                           (byte)((int)(var2 >>> 32)),
                           (byte)((int)(var2 >>> 24)),
                           (byte)((int)(var2 >>> 16)),
                           (byte)((int)(var2 >>> 8)),
                           (byte)((int)var2)
                        }
                     );
                     long var32 = ((long)var4[0] & 255L) << 56
                        | ((long)var4[1] & 255L) << 48
                        | ((long)var4[2] & 255L) << 40
                        | ((long)var4[3] & 255L) << 32
                        | ((long)var4[4] & 255L) << 24
                        | ((long)var4[5] & 255L) << 16
                        | ((long)var4[6] & 255L) << 8
                        | (long)var4[7] & 255L;
                     var10001 = -1;
                     e = var32;
                     int var21 = 5 >> 3;
                     boolean var33 = true;
                     long var26 = -465238475542029769L;
                     ALLOCATOR = MemoryUtil.getAllocator((boolean)var21);
                     return;
                  }

                  var8 = var9.charAt(var17);
                  break;
               default:
                  var12[var10++] = var28;
                  if ((var17 += var8) < var11) {
                     var8 = var9.charAt(var17);
                     continue label37;
                  }

                  var9 = "þ\u0014\u0012dk\u008c²\\A\u007fR2\u0090ª\u0087F\u0010Ãy\u0083s¯\u008d¿QÊüM9Ð¸zs";
                  var11 = "þ\u0014\u0012dk\u008c²\\A\u007fR2\u0090ª\u0087F\u0010Ãy\u0083s¯\u008d¿QÊüM9Ð¸zs".length();
                  var8 = 16;
                  var17 = -1;
            }

            var18 = var9.substring(++var17, var17 + var8);
            var10001 = 0;
         }
      }
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14452;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/api/utils/BufferUtils", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes("ISO-8859-1");
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/utils/BufferUtils" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      } else {
         Object var5 = f[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 24;
               case 1 -> 53;
               case 2 -> 57;
               case 3 -> 58;
               case 4 -> 48;
               case 5 -> 0;
               case 6 -> 28;
               case 7 -> 34;
               case 8 -> 52;
               case 9 -> 43;
               case 10 -> 27;
               case 11 -> 56;
               case 12 -> 55;
               case 13 -> 21;
               case 14 -> 23;
               case 15 -> 30;
               case 16 -> 12;
               case 17 -> 49;
               case 18 -> 45;
               case 19 -> 33;
               case 20 -> 39;
               case 21 -> 22;
               case 22 -> 19;
               case 23 -> 18;
               case 24 -> 42;
               case 25 -> 37;
               case 26 -> 4;
               case 27 -> 5;
               case 28 -> 50;
               case 29 -> 13;
               case 30 -> 51;
               case 31 -> 59;
               case 32 -> 63;
               case 33 -> 7;
               case 34 -> 9;
               case 35 -> 6;
               case 36 -> 14;
               case 37 -> 61;
               case 38 -> 2;
               case 39 -> 60;
               case 40 -> 35;
               case 41 -> 10;
               case 42 -> 15;
               case 43 -> 36;
               case 44 -> 17;
               case 45 -> 26;
               case 46 -> 40;
               case 47 -> 11;
               case 48 -> 20;
               case 49 -> 46;
               case 50 -> 29;
               case 51 -> 8;
               case 52 -> 1;
               case 53 -> 25;
               case 54 -> 3;
               case 55 -> 38;
               case 56 -> 54;
               case 57 -> 47;
               case 58 -> 16;
               case 59 -> 32;
               case 60 -> 44;
               case 61 -> 31;
               case 62 -> 41;
               default -> 62;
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

            g[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      f[0] = "s`c%oAvuh%pOofaf-{y\u007fkyzch{h";
      f[1] = boolean.class;
      g[1] = "java/lang/Boolean";
      f[2] = "\nhYFTz\u000f}RFKt\u0016n[\u0005\u0016@\u0000wQ\u001aAX\u0011sRLuh\buL\u0011ya\tu]\tLb\u0017";
      f[3] = "I4y\u000fN-U.{ST9E-0BP1C(j\u000f](OhkUU4Uh\\TZ>C4KUU4U";
      f[4] = "@c\fE\u000e=E,3JP!^Q\u000eVE5G";
      f[5] = "'\u0005c6\u001f\u001e$\u000b;\u0015H\u0004(&`1W\u0015?";
      f[6] = "TG2\u001dGL_H#R*L_U70\u0006AZC6";
      f[7] = "\u0006z\u001dX\u0002\n\ru\f\u0017\u007f\u0012\u001er\u0005^";
      f[8] = "w\b_D>\u0013k\u0012]\u0018$\u0007{\u0011\u0016\t \u000f}\u0014LD-\u0016qTM\u001e%\nkTq\u001e)\u000bM\u000eQ\u0006?";
      f[9] = int.class;
      g[9] = "java/lang/Integer";
      f[10] = long.class;
      g[10] = "java/lang/Long";
      f[11] = ")\u0013\u000bY*7\"\u001c\u001a\u0016P31\u001d\nYf7&";
      f[12] = "\"*\u0016.\u0002s!$N\rY{..\u0012";
      f[13] = "S\u0014t\u0011Z?P\u001a,\u0013\u001c0W\u001bg\u001c\u0007\u007fk\u0010c\u0014\u00153U\u0010@\t\u00004z\u001dc\u001e\u001a4U";
      f[14] = byte.class;
      g[14] = "java/lang/Byte";
      f[15] = "\t\u001c\u000eIW+\n\u0012VK\u0011$\r\u0013\u001dD\nk \u0015\u0019F\u0017 \u000f\u000e";
      f[16] = void.class;
      g[16] = "java/lang/Void";
      f[17] = "Q'yJ;cThIByo";
      f[18] = "\u0006A5\f\u00014\u0005Om\u000bF6\t\u000e\u0013\f[2";
      f[19] = "Ex\u001c?N9FvD8\t;J7,7\f2\\";
      f[20] = "-7O>]UX\u0015L0\u0005R\u001f\u0017@qdD\u0013\u0015j/_]\u0019\u0015\u001e";
      f[21] = "\u001f~ZO\tL\u0014qK\u0000hB\u001fzOZ";
      f[22] = "H7\u0016\u001f.{\u00004\u0016WH{\u00147\u0018gt9\u000be\u001aY#}\u0012/tY3<\u0002'\u0014X+e\u0019^";
      f[23] = "6\f\\$*L1\u0005\u001a'RIf\u001a@.9,0@\u0014',WaN\u001bqR\u00131NJ7)B?A\u001cI";
      f[24] = "M\u0010)xs4H\u00042~\u0003\u001439\t\\J\u00010'N.q%\u001a\u0005.)xc\u0019";
      f[25] = "\u000b//KlH\\k6\u0001\u0002\u000eJk]A~G[.\"Lo\u0014O\u0017aHpMY)6\fi\u00077";
      f[26] = "*hw`L\u0001/|lf<\tv}msg\u0014jhyj`\u000fZtlbv\u0015~k}u<S :\u007fp]\u0014ouz\u000f\u0000Pb>~1W\u0014{t\u0010";
      f[27] = ",\u007fNJc)unVI\u001aӷ\u00118\u0012\u001e$1.xLMdP";
      f[28] = "M#\u0016Lx\u007fFhU\u0002B}@\u0000\u0000@\"\u0001Ke\u0015Z-aC\"R\rB";
      f[29] = "Q+4Q\u0002_\u0006o-\u001bl\n\u0004k/\u0001\r\u001d\u001c\u0013x\u0011Q\u001a\u0014sy\t\b\u0001m";
      f[30] = "P\u0019aWY:N\u0010\u007f\t;2Q\b_\u000eC)@,b\u0012V=YwrUG2S\u0017z\u0012\u0000e<\u001a\u007f\t\u0007;S\f}T\u0001T\u0007G!\u0007D5@\bn\u0002;";
      f[31] = "\u000f\u0018%1g\u0006\b\u0011c2\u001f\u001c[\u000398x\r6Uclq\u0018M\u0004mc'f\tTm2a\u001dXZbd\u001fY\bZ3\"d\b\u0006Ue\\";
      f[32] = "q%\nJQTt1\u0011L!TKw\u0012A@R2u\u0007F\\=t7\tDNDv\"\u000eX!";
      f[33] = "T yhF)Xs5VE/T\u0006-2G)1q2k[;Qp*2@B\rw;mN|Z3\"' ";
      f[34] = "t\u000b\t>\u0005S-U\r5gN%\u0019()\u001cF5\u001f\u0019).Z\u0013\u0019\b)\u000eDHXHzY@w\u0018\u0016)\u0019!sUM+\u0018@4\u001a\u0002.g";
      f[35] = "L\u0016}/\t\nK\u0019~bh\rH\u0017\u000b~\u0001\rC\u0005$\u001eS[\u001a\u0007?\u007f\u0014\u0014U\u0002@/\u0001\t]\u000e:g\u0002\t\u0015h";
      f[36] = "?OWA\"\u0019h\u000bN\u000bLIg\u0016]zp\u001fqLKD'[h\u0006%";
      f[37] = "(R!^_*$\u0001m`\\,(w`\u001cT\u000b0S\u007f\rCAr\u0003!\u000eG:#\r.X9\u007f6\u0000j\u0019Y~.Yq`\u0005y?\u0006\u007f^R=&L\u0011";
      f[38] = "ub\n\u0013\u0013\u0016ww\r\u000f|\u0006&q5\u000f\u0004\u00170p\u0015\t\u0011\u0003J\"\u0011\u0016\u001d\u00003 \u0004\u0011\u0001o e\u0010IG_ua\n\u0002|";
      f[39] = ".\u007f)\u0010/2\",e.,4.JtG-=,{\u0019\u0012q+p~'E52:\u0010'Ut\"2p&M-9K,!\\r7u{eE8Y";
      f[40] = "NvY\tyeB%\u00157pcWP\rSxeBe\u000eM\u001f|P!\fI&oP)i\u000emvFa\t\td0E\u0019";
      f[41] = "4PX&\u0013_8\u0003\u0014\u0018\u0010Y4v\u0004t\u000fY*DP\u0018EM+[V \u001cK7Th'K\u0004?A\u0013vE\u000bi?";
      f[42] = "\b\u0004%\u0013vn@\u0007%[\u0010\u007f]\n<\u0006\u0010~A\u0013|P +E\t7k";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4]);
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     f[var4] = var13;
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
               var12 = b(1534998883523117L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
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
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(1534998883523117L, 0L);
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
                     f[var4] = var19;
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
               var23 = b(1534998883523117L, 0L);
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
         if (var8 != 'K' && var8 != 'D' && var8 != 'd' && var8 != 228) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'M') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 235) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'K') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'D') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'd') {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/utils/BufferUtils" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
