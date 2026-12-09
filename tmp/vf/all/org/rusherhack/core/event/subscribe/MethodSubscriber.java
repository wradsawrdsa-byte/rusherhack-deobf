package org.rusherhack.core.event.subscribe;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.local.LocalAccess;

public final class MethodSubscriber extends SubscriberBase {
   private static MethodSubscriber$LookupHandler н;
   private final Consumer<Object> Օ;
   private static final long a = C_D10D50.a(8929372788005788183L, -5646904010926901999L, MethodHandles.lookup().lookupClass()).a(197920317956260L);
   private static final String c;
   private static final Object[] f = new Object[44];
   private static final String[] g = new String[44];

   @Override
   public void invoke(Event var1) {
      long var2 = a ^ 61008995876990L;
      long var10001 = 1688774302437943150L;
      long var10002 = 1685450400370229463L;
      this.Օ.accept(var1);
   }

   static {
      long var3 = a ^ 80780419061616L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var3 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var3 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var2 = var0.doFinal("õ\u0007.¬\u0012ÈÀÂ".getBytes("ISO-8859-1"));
      String var10 = a(var2).intern();
      byte var10001 = -1;
      c = var10;

      try {
         MethodSubscriber$ModernLookupHandler var7 = new MethodSubscriber$ModernLookupHandler();
         long var9 = -4580632579379698468L;
         н = var7;
      } catch (Exception var5) {
         MethodSubscriber$LegacyLookupHandler var6 = new MethodSubscriber$LegacyLookupHandler();
         long var8 = -4580632579379698468L;
         н = var6;
      }
   }

   public MethodSubscriber(Object param1, Subscribe param2, Method param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/core/event/subscribe/MethodSubscriber.a J
      // 003: ldc2_w 34139845212090
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w -6871115681541607201
      // 00c: lload 4
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/core/event/subscribe/SubscriberBase.ҭ ()[Lorg/rusherhack/core/setting/Setting;
      // 013: astore 6
      // 015: aload 0
      // 016: aload 2
      // 017: astore 0
      // 018: astore 2
      // 019: aload 2
      // 01a: aload 1
      // 01b: dup_x1
      // 01c: aload 0
      // 01d: invokespecial org/rusherhack/core/event/subscribe/SubscriberBase.<init> (Ljava/lang/Object;Lorg/rusherhack/core/event/subscribe/Subscribe;)V
      // 020: dup
      // 021: astore 8
      // 023: aload 6
      // 025: ifnonnull 04b
      // 028: instanceof java/lang/Class
      // 02b: ifeq 04a
      // 02e: goto 03f
      // 031: ldc2_w -6871281503027428423
      // 034: lload 4
      // 036: pop2
      // 037: pop2
      // 038: checkcast net/minecraft/class_151
      // 03b: invokestatic org/rusherhack/core/event/subscribe/MethodSubscriber.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03e: athrow
      // 03f: aload 8
      // 041: checkcast java/lang/Class
      // 044: dup
      // 045: astore 7
      // 047: goto 04e
      // 04a: aload 1
      // 04b: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 04e: astore 0
      // 04f: aload 3
      // 050: ldc2_w -6870980087079369470
      // 053: lload 4
      // 055: pop2
      // 056: pop2
      // 057: invokevirtual java/lang/reflect/Method.getModifiers ()I
      // 05a: ldc2_w -6869378398632637159
      // 05d: lload 4
      // 05f: pop2
      // 060: pop2
      // 061: invokestatic java/lang/reflect/Modifier.isStatic (I)Z
      // 064: istore 7
      // 066: ldc2_w -6871362162887261162
      // 069: lload 4
      // 06b: pop2
      // 06c: pop2
      // 06d: getstatic org/rusherhack/core/event/subscribe/MethodSubscriber.н Lorg/rusherhack/core/event/subscribe/MethodSubscriber$LookupHandler;
      // 070: aload 0
      // 071: ldc2_w -6869566964874544287
      // 074: lload 4
      // 076: pop2
      // 077: pop2
      // 078: checkcast java/lang/Class
      // 07b: invokevirtual org/rusherhack/core/event/subscribe/MethodSubscriber$LookupHandler.lookup (Ljava/lang/Class;)Ljava/lang/invoke/MethodHandles$Lookup;
      // 07e: astore 8
      // 080: ldc2_w -6870429238428061512
      // 083: lload 4
      // 085: pop2
      // 086: pop2
      // 087: getstatic java/lang/Void.TYPE Ljava/lang/Class;
      // 08a: aload 3
      // 08b: ldc2_w -6869515265633746324
      // 08e: lload 4
      // 090: pop2
      // 091: pop2
      // 092: invokevirtual java/lang/reflect/Method.getParameterTypes ()[Ljava/lang/Class;
      // 095: bipush 3
      // 096: bipush 3
      // 097: ixor
      // 098: bipush 1
      // 099: dup
      // 09a: pop2
      // 09b: aaload
      // 09c: invokestatic org/rusherhack/core/event/subscribe/MethodSubscriber.a (Ljava/lang/Object;Ljava/lang/Object;)[Ljava/lang/Object;
      // 09f: ldc2_w -6870809164717677751
      // 0a2: lload 4
      // 0a4: invokestatic org/rusherhack/core/event/subscribe/MethodSubscriber.h (JJ)Ljava/lang/reflect/Method;
      // 0a7: swap
      // 0a8: aconst_null
      // 0a9: swap
      // 0aa: invokestatic org/rusherhack/local/LocalAccess.invoke (Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 0ad: checkcast java/lang/invoke/MethodType
      // 0b0: goto 0b7
      // 0b3: invokevirtual java/lang/reflect/InvocationTargetException.getTargetException ()Ljava/lang/Throwable;
      // 0b6: athrow
      // 0b7: astore 9
      // 0b9: iload 7
      // 0bb: ifeq 104
      // 0be: aload 8
      // 0c0: aload 0
      // 0c1: aload 3
      // 0c2: ldc2_w -6870504746045795036
      // 0c5: lload 4
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: invokevirtual java/lang/reflect/Method.getName ()Ljava/lang/String;
      // 0cc: aload 9
      // 0ce: swap
      // 0cf: dup_x2
      // 0d0: pop
      // 0d1: dup2_x1
      // 0d2: invokevirtual java/lang/invoke/MethodType.parameterArray ()[Ljava/lang/Class;
      // 0d5: invokestatic org/rusherhack/client/impl/C_82420B.b (Ljava/lang/String;Ljava/lang/Class;[Ljava/lang/Class;)Ljava/lang/String;
      // 0d8: swap
      // 0d9: invokestatic org/rusherhack/core/event/subscribe/MethodSubscriber.a (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)[Ljava/lang/Object;
      // 0dc: ldc2_w -6870360986922514153
      // 0df: lload 4
      // 0e1: invokestatic org/rusherhack/core/event/subscribe/MethodSubscriber.h (JJ)Ljava/lang/reflect/Method;
      // 0e4: dup_x2
      // 0e5: pop
      // 0e6: invokestatic org/rusherhack/local/LocalAccess.invoke (Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 0e9: checkcast java/lang/invoke/MethodHandle
      // 0ec: goto 0f3
      // 0ef: invokevirtual java/lang/reflect/InvocationTargetException.getTargetException ()Ljava/lang/Throwable;
      // 0f2: athrow
      // 0f3: goto 139
      // 0f6: ldc2_w -6871281503027428423
      // 0f9: lload 4
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: checkcast net/minecraft/class_151
      // 100: invokestatic org/rusherhack/core/event/subscribe/MethodSubscriber.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 103: athrow
      // 104: aload 8
      // 106: aload 0
      // 107: aload 3
      // 108: ldc2_w -6870504746045795036
      // 10b: lload 4
      // 10d: pop2
      // 10e: pop2
      // 10f: invokevirtual java/lang/reflect/Method.getName ()Ljava/lang/String;
      // 112: aload 9
      // 114: swap
      // 115: dup_x2
      // 116: pop
      // 117: dup2_x1
      // 118: invokevirtual java/lang/invoke/MethodType.parameterArray ()[Ljava/lang/Class;
      // 11b: invokestatic org/rusherhack/client/impl/C_82420B.b (Ljava/lang/String;Ljava/lang/Class;[Ljava/lang/Class;)Ljava/lang/String;
      // 11e: swap
      // 11f: invokestatic org/rusherhack/core/event/subscribe/MethodSubscriber.a (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)[Ljava/lang/Object;
      // 122: ldc2_w -6869651841705088972
      // 125: lload 4
      // 127: invokestatic org/rusherhack/core/event/subscribe/MethodSubscriber.h (JJ)Ljava/lang/reflect/Method;
      // 12a: dup_x2
      // 12b: pop
      // 12c: invokestatic org/rusherhack/local/LocalAccess.invoke (Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 12f: checkcast java/lang/invoke/MethodHandle
      // 132: goto 139
      // 135: invokevirtual java/lang/reflect/InvocationTargetException.getTargetException ()Ljava/lang/Throwable;
      // 138: athrow
      // 139: astore 10
      // 13b: iload 7
      // 13d: ldc java/util/function/Consumer
      // 13f: swap
      // 140: ifeq 16f
      // 143: invokestatic org/rusherhack/core/event/subscribe/MethodSubscriber.a (Ljava/lang/Object;)[Ljava/lang/Object;
      // 146: ldc2_w -6869460086421451433
      // 149: lload 4
      // 14b: invokestatic org/rusherhack/core/event/subscribe/MethodSubscriber.h (JJ)Ljava/lang/reflect/Method;
      // 14e: swap
      // 14f: aconst_null
      // 150: swap
      // 151: invokestatic org/rusherhack/local/LocalAccess.invoke (Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 154: checkcast java/lang/invoke/MethodType
      // 157: goto 15e
      // 15a: invokevirtual java/lang/reflect/InvocationTargetException.getTargetException ()Ljava/lang/Throwable;
      // 15d: athrow
      // 15e: goto 18b
      // 161: ldc2_w -6871281503027428423
      // 164: lload 4
      // 166: pop2
      // 167: pop2
      // 168: checkcast net/minecraft/class_151
      // 16b: invokestatic org/rusherhack/core/event/subscribe/MethodSubscriber.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16e: athrow
      // 16f: aload 0
      // 170: invokestatic org/rusherhack/core/event/subscribe/MethodSubscriber.a (Ljava/lang/Object;Ljava/lang/Object;)[Ljava/lang/Object;
      // 173: ldc2_w -6870809164717677751
      // 176: lload 4
      // 178: invokestatic org/rusherhack/core/event/subscribe/MethodSubscriber.h (JJ)Ljava/lang/reflect/Method;
      // 17b: swap
      // 17c: aconst_null
      // 17d: swap
      // 17e: invokestatic org/rusherhack/local/LocalAccess.invoke (Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 181: checkcast java/lang/invoke/MethodType
      // 184: goto 18b
      // 187: invokevirtual java/lang/reflect/InvocationTargetException.getTargetException ()Ljava/lang/Throwable;
      // 18a: athrow
      // 18b: astore 3
      // 18c: aload 8
      // 18e: getstatic org/rusherhack/core/event/subscribe/MethodSubscriber.c Ljava/lang/String;
      // 191: ldc2_w -6870943332807565068
      // 194: lload 4
      // 196: pop2
      // 197: pop2
      // 198: checkcast java/lang/String
      // 19b: invokestatic org/rusherhack/client/impl/C_78E698.ġ (Ljava/lang/String;)Ljava/lang/String;
      // 19e: aload 3
      // 19f: ldc2_w -6870429238428061512
      // 1a2: lload 4
      // 1a4: pop2
      // 1a5: pop2
      // 1a6: getstatic java/lang/Void.TYPE Ljava/lang/Class;
      // 1a9: ldc java/lang/Object
      // 1ab: invokestatic org/rusherhack/core/event/subscribe/MethodSubscriber.a (Ljava/lang/Object;Ljava/lang/Object;)[Ljava/lang/Object;
      // 1ae: ldc2_w -6870809164717677751
      // 1b1: lload 4
      // 1b3: invokestatic org/rusherhack/core/event/subscribe/MethodSubscriber.h (JJ)Ljava/lang/reflect/Method;
      // 1b6: swap
      // 1b7: aconst_null
      // 1b8: swap
      // 1b9: invokestatic org/rusherhack/local/LocalAccess.invoke (Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 1bc: goto 1c3
      // 1bf: invokevirtual java/lang/reflect/InvocationTargetException.getTargetException ()Ljava/lang/Throwable;
      // 1c2: athrow
      // 1c3: aload 10
      // 1c5: aload 9
      // 1c7: invokestatic org/rusherhack/core/event/subscribe/MethodSubscriber.a (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)[Ljava/lang/Object;
      // 1ca: ldc2_w -6869269555975282793
      // 1cd: lload 4
      // 1cf: invokestatic org/rusherhack/core/event/subscribe/MethodSubscriber.h (JJ)Ljava/lang/reflect/Method;
      // 1d2: swap
      // 1d3: aconst_null
      // 1d4: swap
      // 1d5: invokestatic org/rusherhack/local/LocalAccess.invoke (Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 1d8: goto 1df
      // 1db: invokevirtual java/lang/reflect/InvocationTargetException.getTargetException ()Ljava/lang/Throwable;
      // 1de: athrow
      // 1df: invokestatic org/rusherhack/core/event/subscribe/MethodSubscriber.c ()[Ljava/lang/Object;
      // 1e2: ldc2_w -6869121145518568975
      // 1e5: lload 4
      // 1e7: invokestatic org/rusherhack/core/event/subscribe/MethodSubscriber.h (JJ)Ljava/lang/reflect/Method;
      // 1ea: dup_x2
      // 1eb: pop
      // 1ec: invokestatic org/rusherhack/local/LocalAccess.invoke (Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 1ef: checkcast java/lang/invoke/MethodHandle
      // 1f2: goto 1f9
      // 1f5: invokevirtual java/lang/reflect/InvocationTargetException.getTargetException ()Ljava/lang/Throwable;
      // 1f8: athrow
      // 1f9: astore 0
      // 1fa: aload 2
      // 1fb: iload 7
      // 1fd: aload 0
      // 1fe: swap
      // 1ff: ifeq 216
      // 202: invokevirtual java/lang/invoke/MethodHandle.invokeExact ()Ljava/util/function/Consumer;
      // 205: goto 234
      // 208: ldc2_w -6871281503027428423
      // 20b: lload 4
      // 20d: pop2
      // 20e: pop2
      // 20f: checkcast net/minecraft/class_151
      // 212: invokestatic org/rusherhack/core/event/subscribe/MethodSubscriber.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 215: athrow
      // 216: aload 1
      // 217: invokestatic org/rusherhack/core/event/subscribe/MethodSubscriber.a (Ljava/lang/Object;)[Ljava/lang/Object;
      // 21a: ldc2_w -6871167528725367428
      // 21d: lload 4
      // 21f: invokestatic org/rusherhack/core/event/subscribe/MethodSubscriber.h (JJ)Ljava/lang/reflect/Method;
      // 222: dup_x2
      // 223: pop
      // 224: invokestatic org/rusherhack/local/LocalAccess.invoke (Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 227: checkcast java/lang/invoke/MethodHandle
      // 22a: goto 231
      // 22d: invokevirtual java/lang/reflect/InvocationTargetException.getTargetException ()Ljava/lang/Throwable;
      // 230: athrow
      // 231: invokevirtual java/lang/invoke/MethodHandle.invokeExact ()Ljava/util/function/Consumer;
      // 234: putfield org/rusherhack/core/event/subscribe/MethodSubscriber.Օ Ljava/util/function/Consumer;
      // 237: aload 6
      // 239: ifnull 277
      // 23c: ldc2_w -6870052449786968234
      // 23f: lload 4
      // 241: pop2
      // 242: pop2
      // 243: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 246: ifeq 26c
      // 249: goto 25a
      // 24c: ldc2_w -6871281503027428423
      // 24f: lload 4
      // 251: pop2
      // 252: pop2
      // 253: checkcast net/minecraft/class_151
      // 256: invokestatic org/rusherhack/core/event/subscribe/MethodSubscriber.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 259: athrow
      // 25a: bipush 0
      // 25b: goto 26d
      // 25e: ldc2_w -6871281503027428423
      // 261: lload 4
      // 263: pop2
      // 264: pop2
      // 265: checkcast net/minecraft/class_151
      // 268: invokestatic org/rusherhack/core/event/subscribe/MethodSubscriber.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 26b: athrow
      // 26c: bipush 1
      // 26d: ldc2_w -6871032838407139904
      // 270: lload 4
      // 272: pop2
      // 273: pop2
      // 274: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 277: return
   }

   private static class_151 a(class_151 var0) {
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

   private static int e(long var0, long var2) {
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
               case 0 -> 34;
               case 1 -> 38;
               case 2 -> 31;
               case 3 -> 7;
               case 4 -> 26;
               case 5 -> 25;
               case 6 -> 1;
               case 7 -> 52;
               case 8 -> 57;
               case 9 -> 3;
               case 10 -> 48;
               case 11 -> 24;
               case 12 -> 35;
               case 13 -> 17;
               case 14 -> 5;
               case 15 -> 51;
               case 16 -> 49;
               case 17 -> 53;
               case 18 -> 62;
               case 19 -> 29;
               case 20 -> 2;
               case 21 -> 18;
               case 22 -> 0;
               case 23 -> 42;
               case 24 -> 15;
               case 25 -> 32;
               case 26 -> 36;
               case 27 -> 19;
               case 28 -> 8;
               case 29 -> 39;
               case 30 -> 37;
               case 31 -> 16;
               case 32 -> 63;
               case 33 -> 60;
               case 34 -> 43;
               case 35 -> 20;
               case 36 -> 30;
               case 37 -> 46;
               case 38 -> 50;
               case 39 -> 21;
               case 40 -> 11;
               case 41 -> 40;
               case 42 -> 12;
               case 43 -> 47;
               case 44 -> 14;
               case 45 -> 54;
               case 46 -> 61;
               case 47 -> 4;
               case 48 -> 10;
               case 49 -> 6;
               case 50 -> 13;
               case 51 -> 33;
               case 52 -> 9;
               case 53 -> 41;
               case 54 -> 55;
               case 55 -> 23;
               case 56 -> 45;
               case 57 -> 56;
               case 58 -> 22;
               case 59 -> 44;
               case 60 -> 28;
               case 61 -> 58;
               case 62 -> 59;
               default -> 27;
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

   private static void b() {
      f[0] = "2|l-D\b.fnq^\u001c>e%`Y\u000f8 xfB\t4`l-e\u0018)zbmQ";
      f[1] = boolean.class;
      g[1] = "java/lang/Boolean";
      f[2] = "pD\u0013x|_{K\u00027;]lJ\u000e||\u007f{H\u0007}3~\u007fQ\u0004\u007f3PnJ\u0017`";
      f[3] = "\u001bl{\u0006\n)\u0010cjIM+\u0007bf\u0002\n\b\u0014ye\b@\r\u0010ci\u000bA6UAb\bO0\u0001";
      f[4] = "d X\u000fKLo/I@6T|(@\t";
      f[5] = "X\u0010%\u0006g^S\u001f4I \\D\u001e8\u0002g\u007fW\u0005;\b-fK\u00016";
      f[6] = ";\u001a`.c-0\u0015qa$/'\u0014}*c\f4\u000f~ )\t0\u0015r#(";
      f[7] = "\u0018mn#vh\u0013b\u007fl1j\u0004cs'vG\u0013`t\u00111p\u0017";
      f[8] = "&\u0007\u000bWN+-\b\u001a\u0018\u0012\"*\n\u0018U\u0014i\u0001\t\u0019_\u0006.)\u0014";
      f[9] = int.class;
      g[9] = "java/lang/Integer";
      f[10] = "d \u0007k?\u001dx:\u00057%\th9N&\"\u001an|\u00053(\u0006\u007f|\u00130/\u001bh \t'(FF7\u0014-\"\fX'\u00026.\u001ab0\u00057i$d=\u000b0= j<\u0004)(\u001a";
      f[11] = "?g\u007f\u0006l\u00044hnI\u0001\u00044uz";
      f[12] = "\u001d\tt)NQ\u0016\u0006ef\u0012X\u0011\u0004g+\u0014\u0013:\rv \u000fY";
      f[13] = "\n\u001b\u000bM\bD\u007f;\u0000B\u0019\u000b\u0012;\u0000_\r\u001e";
      f[14] = void.class;
      g[14] = "java/lang/Void";
      f[15] = "\rD?\u001fD\u001d\u0011^=C^\t\u0001]vRZ\u0001\u0007X,\u001f_\u0005\u0012Zvō";
      f[16] = "\u001atPi\u001bt\u0006nR5\u0001`\u0016m\u0019$\u0006s\u0010(R1\fo\u0001(D2\u000br\u0016t^%\f/8cC/\u0006e&sU4\ns\u001cdR5";
      f[17] = "\u0007W\f\u0004\u0012\u0014\u0007W\u001bX\u001e\u001b\u001d\u001c\u001bF\u001e\u000e\u001amI\u001fN";
      f[18] = "49=V\u0006x(#?\n\u001cl8 t\u001b\u001b\u007f>e?\u000e\u0011c/e)\r\u0016~893\u001a\u0011#\b>8\u000b\u0017\u007f2)?\n6l(.";
      f[19] = "\u000fZOk|\u0014&cSq~H<wCr5Y;dE7h_ bIw|\u0014\u0007sTmrT3-";
      f[20] = "yWVdzkrXG+\u001beySCq";
      f[21] = "\u001d\u00110Fxv\u0016\u001e!\t\u0000u\u001e\u0014";
      f[22] = "6uP$\u0000:(}JkH:2wR,A!rWI+]:1qT";
      f[23] = "kwM-\u0004Rwd\u0014\u001cԽh<4\u0015$@\u0015i3\u0016$<";
      f[24] = "\u0014\f_B\u001f[MQEOsZCHM\u0011\u001aTRS^\u000es\u0005GVVE\u0018\u0003I\u000e\u001a\u007fI@VLFC\u0003YIR$CH[UEM@C\u0000T4\u0018D\u0017D_]\u001bOLE.\b\u001b\u0013\u000e\u000f\u0012\b\u001b\u0000\u001f?\u0012\u000f@\u0004\u0002V\u0011\u0004\u001b\u0005s\u0002AFD\u0000\u0003\u000fWQ\u001b\u007f";
      f[25] = "!X\u000f\fO\u0016&\u0010NM.\u0016g{C\u001aR\u0016w \u0001\u001fUI!\u001cP\u0011MF\u001c\u0019\u0006\u0016\u0016\u000baL\u0001\u0015\u0016w";
      f[26] = "l_~vTUaIi)+J<LP\u007fQJ<L\f*\u0014I,\u00000*\u0014Z=0";
      f[27] = "PM\u0000\\?wY\u0013\u0015\\RՔ:\u001f\u001d]69G\u0000\u0016P\"";
      f[28] = "`C)1eB?H|p\u001cE9U!sd!aN8`b\u001f?\n%n\u001c\u001b7P04w\u001d9\b|\u000e";
      f[29] = "pDC\u0010F\u001fvJ\u001b\\|\u001a+KM<\u001d\u000e6PH\u0006|K6WO\u001cB\u0015rJAbF\u000b2UC^\f\u0012-K!^G\u00101\\H]LK0-\u001d]\u0010\tz\u0011\u001d]\u0003\u0018J";
      f[30] = "F?YoD=E4\u0002n51\u0017x]sY\b\u000b|P\u0014\n(\u0000jC*Tl\u001dd=(\u000e0\u0001uT+\u0005k\u0000\u0004";
      f[31] = "t_\n*YF(\u0010\ty3P)]*}IV!L\u000eyIc5Y\u001fo3\u000e\"C\u0013xOS:@\u0013\u0014";
      f[32] = "u[SwXo)\u0014P$2y(Yn.^w+DF3I\u0016{IPw\u000f**GHx2";
      f[33] = "Y\n\"h\n\u007fE\u0019{YǖE\u000eIzaN8[Nya2tI\u000ezi\b&I\u0019~Y";
      f[34] = "5|S|!T6w\b}PXd;W`<ax?Z\u0007oAs)I91\u0005n'78,Gg9\tfhZiG\u000b<4Fx.\b7oG\t";
      f[35] = "&\u0007L\r#Ar\r[\u001f_đO\\M\u0017'Zs\u0016T\b98u\u0019J\u0017=\u0004?\u0000U\t_";
      f[36] = "\u0003?\u00051 e\na\u00101MrihJ%'dQc\u001co&\u001b\u0002>\u0005=2#\thO<M";
      f[37] = ".y*|\"O''?|OЄD{)qpH'$\"$1";
      f[38] = "Yv|\"w\u0001Khh~\u001aӉ2gjs!\\]m{~xl";
      f[39] = "v\\\"xF\u0010v\\1ivF+\u0005\"Y\u0011,&\u0012*{\u000fJ3\u0000-`v\u0010u\u000f35J\u0010u\u001c\"\u0005";
      f[40] = "9\b\f\u001c\u0004J0\u0010^\u0012v'\u0005/-rI\u0007.\u0019\u001eL\u0017C3\u0017";
      f[41] = "'_[{T%{\u0010X(>3z]e,[1\u0017\u001b\\=F>+QE\"X\\";
      f[42] = "^Z\u001d`)UAQ\u0010t\u0019A[^\u0017|e(\\D\u001ez`NIV\u0019a\u0019\u0019NK\u001f4#KN\\\u001b\u0004";
      f[43] = "\u00041<n\u007fW\u0002?d\"ER_>2G9UB95\u001cz@D6 \"$\u0004Y8^&:DF:bl#[XXb'!GO1a,zF>dap8\f\u0002dac)<";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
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

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = d(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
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
               var12 = f(1417911913232806L, 0L);
            }
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = d(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = c(var23, var10, var15, var13, var14);
            if (var26 != null) {
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(1417911913232806L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = d(var27[var18], var10, var15, var13, var14);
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
               var23 = f(1417911913232806L, 0L);
            }
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'r' && var8 != 240 && var8 != 210 && var8 != 'T') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 253) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 162) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'r') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 240) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 210) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/core/event/subscribe/MethodSubscriber" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static Object[] c() {
      return new Object[0];
   }

   private static Object[] a(Object var0, Object var1, Object var2) {
      return new Object[]{var0, var1, var2};
   }

   private static Object[] a(Object var0, Object var1) {
      return new Object[]{var0, var1};
   }

   private static Object[] a(Object var0, Object var1, Object var2, Object var3, Object var4, Object var5) {
      return new Object[]{var0, var1, var2, var3, var4, var5};
   }

   private static Object[] a(Object var0) {
      return new Object[]{var0};
   }
}
