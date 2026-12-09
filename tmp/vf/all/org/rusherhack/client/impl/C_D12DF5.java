package org.rusherhack.client.impl;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1713;
import net.minecraft.class_1714;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_2371;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_3545;
import net.minecraft.class_465;
import org.rusherhack.local.LocalAccess;

public final class C_D12DF5 extends class_465<class_1714> {
   private static final class_2960 Ŏ;
   private static final long a = C_D10D50.a(598134274628434315L, -8748175177969597239L, MethodHandles.lookup().lookupClass()).a(250625018569473L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final Object[] h = new Object[44];
   private static final String[] i = new String[44];

   public C_D12DF5(class_3545<class_2371<class_1799>, class_1799> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_D12DF5.a J
      // 003: ldc2_w 64383134792362
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -7290751050385396742
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: astore 5
      // 016: bipush 3
      // 017: bipush 3
      // 018: ixor
      // 019: new net/minecraft/class_1714
      // 01c: aload 5
      // 01e: dup_x1
      // 01f: dup
      // 020: pop2
      // 021: dup
      // 022: sipush 21651
      // 025: ldc2_w 3928235071553732429
      // 028: lload 2
      // 029: lxor
      // 02a: invokedynamic g (IJ)I bsm=org/rusherhack/client/impl/C_D12DF5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: bipush 1
      // 030: dup
      // 031: pop2
      // 032: ldc2_w -7291232822370513171
      // 035: lload 2
      // 036: pop2
      // 037: pop2
      // 038: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 03b: ldc2_w -7287652406071439428
      // 03e: lload 2
      // 03f: pop2
      // 040: pop2
      // 041: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 044: invokevirtual net/minecraft/class_746.method_31548 ()Lnet/minecraft/class_1661;
      // 047: ldc2_w -7286877950499702562
      // 04a: lload 2
      // 04b: pop2
      // 04c: pop2
      // 04d: getstatic net/minecraft/class_3914.field_17304 Lnet/minecraft/class_3914;
      // 050: invokespecial net/minecraft/class_1714.<init> (ILnet/minecraft/class_1661;Lnet/minecraft/class_3914;)V
      // 053: ldc2_w -7291232822370513171
      // 056: lload 2
      // 057: pop2
      // 058: pop2
      // 059: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 05c: ldc2_w -7287652406071439428
      // 05f: lload 2
      // 060: pop2
      // 061: pop2
      // 062: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 065: invokevirtual net/minecraft/class_746.method_31548 ()Lnet/minecraft/class_1661;
      // 068: sipush 29586
      // 06b: ldc2_w 4079375525428112615
      // 06e: lload 2
      // 06f: lxor
      // 070: pop2
      // 071: pop
      // 072: ldc "Recipe"
      // 074: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 077: invokespecial net/minecraft/class_465.<init> (Lnet/minecraft/class_1703;Lnet/minecraft/class_1661;Lnet/minecraft/class_2561;)V
      // 07a: bipush 1
      // 07b: dup
      // 07c: pop2
      // 07d: dup
      // 07e: istore 0
      // 07f: aload 1
      // 080: ldc2_w -7287713118105793979
      // 083: lload 2
      // 084: pop2
      // 085: pop2
      // 086: invokevirtual net/minecraft/class_3545.method_15442 ()Ljava/lang/Object;
      // 089: checkcast net/minecraft/class_2371
      // 08c: ldc2_w -7290592233355698641
      // 08f: lload 2
      // 090: pop2
      // 091: pop2
      // 092: invokevirtual net/minecraft/class_2371.size ()I
      // 095: if_icmpge 106
      // 098: aload 5
      // 09a: ldc2_w -7287760436623208617
      // 09d: lload 2
      // 09e: pop2
      // 09f: pop2
      // 0a0: getfield net/minecraft/class_465.field_2797 Lnet/minecraft/class_1703;
      // 0a3: checkcast net/minecraft/class_1714
      // 0a6: iload 0
      // 0a7: bipush 3
      // 0a8: bipush 5
      // 0a9: iand
      // 0aa: dup
      // 0ab: dup
      // 0ac: pop2
      // 0ad: iadd
      // 0ae: ldc2_w -7290506104432912338
      // 0b1: lload 2
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: invokevirtual net/minecraft/class_1703.method_7611 (I)Lnet/minecraft/class_1735;
      // 0b7: aload 1
      // 0b8: ldc2_w -7287713118105793979
      // 0bb: lload 2
      // 0bc: pop2
      // 0bd: pop2
      // 0be: invokevirtual net/minecraft/class_3545.method_15442 ()Ljava/lang/Object;
      // 0c1: checkcast net/minecraft/class_2371
      // 0c4: iload 0
      // 0c5: iinc 0 1
      // 0c8: ldc2_w -7287521787120331782
      // 0cb: lload 2
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: invokevirtual net/minecraft/class_2371.get (I)Ljava/lang/Object;
      // 0d1: checkcast net/minecraft/class_1799
      // 0d4: ldc2_w -7290684136431005419
      // 0d7: lload 2
      // 0d8: pop2
      // 0d9: pop2
      // 0da: checkcast net/minecraft/class_1799
      // 0dd: invokevirtual net/minecraft/class_1735.method_7673 (Lnet/minecraft/class_1799;)V
      // 0e0: iload 4
      // 0e2: ifne 13c
      // 0e5: goto 0f5
      // 0e8: ldc2_w -7290258443017508921
      // 0eb: lload 2
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: checkcast net/minecraft/class_151
      // 0f1: invokestatic org/rusherhack/client/impl/C_D12DF5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f4: athrow
      // 0f5: iload 0
      // 0f6: goto 07f
      // 0f9: ldc2_w -7290258443017508921
      // 0fc: lload 2
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: checkcast net/minecraft/class_151
      // 102: invokestatic org/rusherhack/client/impl/C_D12DF5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 105: athrow
      // 106: aload 5
      // 108: ldc2_w -7287760436623208617
      // 10b: lload 2
      // 10c: pop2
      // 10d: pop2
      // 10e: getfield net/minecraft/class_465.field_2797 Lnet/minecraft/class_1703;
      // 111: checkcast net/minecraft/class_1714
      // 114: bipush 3
      // 115: bipush 4
      // 116: iand
      // 117: bipush 1
      // 118: dup
      // 119: pop2
      // 11a: ldc2_w -7290506104432912338
      // 11d: lload 2
      // 11e: pop2
      // 11f: pop2
      // 120: invokevirtual net/minecraft/class_1703.method_7611 (I)Lnet/minecraft/class_1735;
      // 123: aload 1
      // 124: ldc2_w -7287537322278767478
      // 127: lload 2
      // 128: pop2
      // 129: pop2
      // 12a: invokevirtual net/minecraft/class_3545.method_15441 ()Ljava/lang/Object;
      // 12d: checkcast net/minecraft/class_1799
      // 130: ldc2_w -7290684136431005419
      // 133: lload 2
      // 134: pop2
      // 135: pop2
      // 136: checkcast net/minecraft/class_1799
      // 139: invokevirtual net/minecraft/class_1735.method_7673 (Lnet/minecraft/class_1799;)V
      // 13c: return
   }

   public void method_2389(class_332 var1, float var2, int var3, int var4) {
      long var5 = a ^ 65034879886697L;
      int var8 = c<"r">(this, -8854266787617494242L, var5);
      int var10001 = c<"r">(this, -8857557399252001060L, var5) - c<"r">(this, -8858436140832326533L, var5);
      boolean var10004 = true;
      int var10 = var10001 / 2;
      RenderPipeline var12 = c<"j">(-8854404637963417994L, var5);
      class_2960 var10002 = c<"j">(-8854311825999161724L, var5);
      int var10007 = c<"r">(this, -8857706503196437744L, var5);
      int var10008 = c<"r">(this, -8858436140832326533L, var5);
      int var10009 = b<"g">(20078, 4526575371143903857L ^ var5);
      boolean var10011 = true;
      int var10010 = b<"g">(20524, 6357602821206991920L ^ var5);
      boolean var10012 = true;
      c<"å">(var1, var12, var10002, var8, var10, 0.0F, 0.0F, var10007, var10008, var10009, var10010, -8858476820023141949L, var5);
   }

   static {
      long var20 = a ^ 15117296176766L;
      a();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var20 << var12 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[2];
      int var16 = 0;
      String var15 = "~6õ\u0014\u0081Ê['\u0081»ís\u0083ju2Pê\u0085H0§\u00ad².5uºZÖvb\u0017ä\u001f¼å\u0092\u0001Lx\u0080Üx»89ØÕ¦\u009d¤_´H£\u0019¼!\t=væ³¿ní´\u009cÝ\u0087ª\u0093]í\rï\u0090«d¡h\u0003«^\u008d\u0084Û\u0017ÙÌ&èþ©¸\b";
      int var17 = "~6õ\u0014\u0081Ê['\u0081»ís\u0083ju2Pê\u0085H0§\u00ad².5uºZÖvb\u0017ä\u001f¼å\u0092\u0001Lx\u0080Üx»89ØÕ¦\u009d¤_´H£\u0019¼!\t=væ³¿ní´\u009cÝ\u0087ª\u0093]í\rï\u0090«d¡h\u0003«^\u008d\u0084Û\u0017ÙÌ&èþ©¸\b"
         .length();
      char var14 = 16;
      int var13 = -1;

      while (true) {
         byte[] var19 = var11.doFinal(var15.substring(++var13, var13 + var14).getBytes("ISO-8859-1"));
         String var32 = a(var19).intern();
         int var10001 = -1;
         var18[var16++] = var32;
         if ((var13 += var14) >= var17) {
            b = var18;
            c = new String[2];
            g = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[3];
            int var3 = 0;
            String var4 = "Û¢A&Õ¶\u0019ô¦\u001eºOEüvaV{¹OÔ\u0017O\u0092";
            int var5 = "Û¢A&Õ¶\u0019ô¦\u001eºOEüvaV{¹OÔ\u0017O\u0092".length();
            byte var2 = 0;

            do {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               var10001 = var3++;
               long var8 = ((long)var7[0] & 255L) << 56
                  | ((long)var7[1] & 255L) << 48
                  | ((long)var7[2] & 255L) << 40
                  | ((long)var7[3] & 255L) << 32
                  | ((long)var7[4] & 255L) << 24
                  | ((long)var7[5] & 255L) << 16
                  | ((long)var7[6] & 255L) << 8
                  | (long)var7[7] & 255L;
               byte[] var10 = var0.doFinal(
                  new byte[]{
                     (byte)((int)(var8 >>> 56)),
                     (byte)((int)(var8 >>> 48)),
                     (byte)((int)(var8 >>> 40)),
                     (byte)((int)(var8 >>> 32)),
                     (byte)((int)(var8 >>> 24)),
                     (byte)((int)(var8 >>> 16)),
                     (byte)((int)(var8 >>> 8)),
                     (byte)((int)var8)
                  }
               );
               long var10004 = ((long)var10[0] & 255L) << 56
                  | ((long)var10[1] & 255L) << 48
                  | ((long)var10[2] & 255L) << 40
                  | ((long)var10[3] & 255L) << 32
                  | ((long)var10[4] & 255L) << 24
                  | ((long)var10[5] & 255L) << 16
                  | ((long)var10[6] & 255L) << 8
                  | (long)var10[7] & 255L;
               byte var36 = -1;
               var6[var10001] = var10004;
            } while (var2 < var5);

            e = var6;
            f = new Integer[3];
            short var24 = 16839;
            long var29 = 65357826881710695L ^ var20;
            long var30 = -1295694290942294768L;
            String var25 = "textures/gui/container/crafting_table.png";
            long var31 = -1295028192558893081L;
            Ŏ = class_2960.method_60656(var25);
            return;
         }

         var14 = var15.charAt(var13);
      }
   }

   public void method_2383(class_1735 var1, int var2, int var3, class_1713 var4) {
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17839;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_D12DF5", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_D12DF5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12548;
      if (f[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)((int)(var1 >>> 56)),
            (byte)((int)(var1 >>> 48)),
            (byte)((int)(var1 >>> 40)),
            (byte)((int)(var1 >>> 32)),
            (byte)((int)(var1 >>> 24)),
            (byte)((int)(var1 >>> 16)),
            (byte)((int)(var1 >>> 8)),
            (byte)((int)var1)
         };
         long var5 = e[var3];
         byte[] var7 = new byte[]{
            (byte)((int)(var5 >>> 56)),
            (byte)((int)(var5 >>> 48)),
            (byte)((int)(var5 >>> 40)),
            (byte)((int)(var5 >>> 32)),
            (byte)((int)(var5 >>> 24)),
            (byte)((int)(var5 >>> 16)),
            (byte)((int)(var5 >>> 8)),
            (byte)((int)var5)
         };
         Long var8 = Thread.currentThread().threadId();
         Object[] var9 = (Object[])g.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_D12DF5", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         f[var3] = var15;
      }

      return f[var3];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_D12DF5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = h[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 4;
               case 1 -> 20;
               case 2 -> 63;
               case 3 -> 16;
               case 4 -> 42;
               case 5 -> 33;
               case 6 -> 17;
               case 7 -> 18;
               case 8 -> 0;
               case 9 -> 45;
               case 10 -> 59;
               case 11 -> 11;
               case 12 -> 61;
               case 13 -> 24;
               case 14 -> 25;
               case 15 -> 46;
               case 16 -> 58;
               case 17 -> 22;
               case 18 -> 37;
               case 19 -> 8;
               case 20 -> 29;
               case 21 -> 62;
               case 22 -> 31;
               case 23 -> 51;
               case 24 -> 27;
               case 25 -> 10;
               case 26 -> 14;
               case 27 -> 36;
               case 28 -> 49;
               case 29 -> 47;
               case 30 -> 39;
               case 31 -> 38;
               case 32 -> 1;
               case 33 -> 54;
               case 34 -> 34;
               case 35 -> 32;
               case 36 -> 13;
               case 37 -> 5;
               case 38 -> 56;
               case 39 -> 9;
               case 40 -> 52;
               case 41 -> 3;
               case 42 -> 21;
               case 43 -> 53;
               case 44 -> 23;
               case 45 -> 26;
               case 46 -> 50;
               case 47 -> 30;
               case 48 -> 41;
               case 49 -> 44;
               case 50 -> 43;
               case 51 -> 35;
               case 52 -> 40;
               case 53 -> 12;
               case 54 -> 28;
               case 55 -> 48;
               case 56 -> 55;
               case 57 -> 6;
               case 58 -> 7;
               case 59 -> 19;
               case 60 -> 57;
               case 61 -> 15;
               case 62 -> 60;
               default -> 2;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      h[0] = "\u001a\u0005U\u001b\u0015\u001c\u0006\u001fWG\u000f\b\u0016\u001c\u001cV\u000b\u0000\u0010\u0019F\u001b\u000e\u0004\u0005\u001b\u001cΔ";
      h[1] = "w<!UA|w<6\tMsmw6\u0017Mfj\u0006gB\u001a%";
      h[2] = int.class;
      i[2] = "java/lang/Integer";
      h[3] = "\f!1O\u0015a\f!&\u0013\u0019n\u0016j&\r\u0019{\u0011\u001btQO1[";
      h[4] = "\u0017|/B\"\u0019\u001er,\u000ba\u0014\u0018r8\t|\u0012Zc+\u001c*\u001a\u001d}'B\u001d\u0013\u001aw'\u001e\u001f\u001f\u0004v.\u0005!\u0013";
      h[5] = "\u0001?\u0001pN\f\u0001?\u0016,B\u0003\u001bt\u00162B\u0016\u001c\u0005Fm\u0011";
      h[6] = float.class;
      i[6] = "java/lang/Float";
      h[7] = void.class;
      i[7] = "java/lang/Void";
      h[8] = "\u0004\u0016nML4\u0004\u0016y\u0011@;\u001e]y\u000f@.\u0019,)Z\u0010i";
      h[9] = "\u00115M] ]\u00115Z\u0001,R\u000b~Z\u001f,G\f\u000f\bD}\u0007";
      h[10] = "-uE\u001f\bG-uRC\u0004H7>R]\u0004]0O\u0002\u0004Q\u001b";
      h[11] = "&\u0007:l\"B-\b+#CL&\u0003/y";
      h[12] = "\u007fP(?\u001fR\u007fP?c\u0013]e\u001b?}\u0013Hbjo B";
      h[13] = "S7\bS\n\u000bS7\u001f\u000f\u0006\u0004I|\u001f\u0011\u0006\u0011N\rKIQ";
      h[14] = "\u000eR=\u0018KI\u000eR*DGF\u0014\u0019*ZGS\u0013h{\u0005\u0011\u0011";
      h[15] = "`JwgD$|Pu;^0lS>*Z8jVdg_<\u007fT>̵";
      h[16] = "A]|Ns\u001cA]k\u0012\u007f\u0013[\u0016k\f\u007f\u0006\\g9W-@";
      h[17] = "{qZ\u001et_{qMBxPa:M\\xEfK\u001f\u0007 \u000f";
      h[18] = "\u000b9\\;aq\u000b9Kgm~\u0011rKymk\u0016\u0003\u0019\"=,";
      h[19] = "*:6/sk*:!s\u007fd0q!m\u007fq7\u0000s4/";
      h[20] = "%\u0019[hY?9\u0003Y4C+)\u0000\u0012%G#/\u0005HhJ:#E{*D(+\u0007O";
      h[21] = "p6iF\tA{9x\ttYh>q@";
      h[22] = "#]L)\u0014G?GNu\u000eS/D\u0005d\t@)\u0001Nq\u0003\\8\u0001Xr\u0004A/]Be\u0003\u001c\u001fZIt\u0005@%MNu$S?J";
      h[23] = "^\u001f\t)O\u0001\u001cE\u001b1 \u000e\u0001H\u0014$wY_\u001eHt ^Z\\\u0011'A\u001c\u0000N\t";
      h[24] = "\u0007VUw\u000f\t\u001b\u0007_\u0006ķg\u001f\u0007\r<M\u001a\b^H";
      h[25] = "NQ;Y0\u0017R\u00001( \u0018A_4\u007ftF\u0013\u0005X\u00111IJYh\u00197\u0017@";
      h[26] = "\\Z\b\u0007\u000f=@\u000b\u0002v\u001f2ST\u0007!Kl\u000f\u000fkH\u0016cLK\u0017\u0014\u000bbS";
      h[27] = "Ye/\u0003\u0016\u0018\u000707\u0007p\u001b\u000b!/X\u001c)_`s\u0003J~Vg=X\u0010\u0000\u0019#$[p";
      h[28] = "'\r,\"ubl^:)\u00113v\u00021.Fd(UiB >}\u0004>:v'iP";
      h[29] = "X=p//[\u0006hh+IX\nypt%j^8,/p=W?bt)C\u0018{{wI";
      h[30] = "(\u0018'`\u007fqx\u001e,=\rt,Z\u00175r+'D'=tu-&'6\u007f|!Xhrf\u007fA";
      h[31] = "wEt\u0017d71Pk\u0017U ,DiK\u0002ss\u0019=\u001cUut\u0017}Y>-'Ow";
      h[32] = "\u0004T930=\r]-fYǗm\u0000;l?e]\b=25\u0007";
      h[33] = "z-&HPrqpvMlq}=vK\u0000C/\u007f)\u0017l~a>-F\u0003-p%x,Q+(1hG\u0011pw3\u0016";
      h[34] = "7\u000e|6\u001d1g\bwko ?B!ZV$nV.j^\"0\\L";
      h[35] = "h@O~0\u0005d\u0001\rv\u000b\u001fnEW!g-<\u0007\u000e\u007f\u000bC|\tQ$;KzW[Fa\u00163]\u000b jKcX7";
      h[36] = " )\u0011Q\u001b\u00107pTkB\u0000&rM\u0007pSb,\u0017U'\u0000$u\u0013\u0017A\u001c;pIk]Va(\u0016\u0016J\u000f$\u0012";
      h[37] = "FX\u007fK$M\u0013E \u0004\u001cX\u0010U$^pjG\u0014~\b$=F\u0010zIbV\u001eC\"C\u001cGF\u0012~\u0005aP\u001fWD\u0000c\r\u001bKt\beS\u0011)}F,[\u001f\u0019u@rQ}\u0015t\u0006 @\u0007Q\"V'=A\u0019{\u0005aG\u0005O+\u0002\u001c\u0004\u0002\u0019\"[,\f\u0004G(9%BMO&\t-D\u0013ED\u0000c\r\u001bKt\beS\u0011)}F,[\u001f\u0019u@rQ}\u0014{\u0001lC\u0016T ^n=";
      h[38] = "_U\r\u0015\u001b;C\u0004\u0007d\u000b4P[\u00023_j\u0002\u000en]\u001ae[]^U\u001c;Q";
      h[39] = "3k\u0014{(g/:\u001e\n?\t=h\u001ag91;p\r3Ve8l\u001aenc {N\n";
      h[40] = "\u0013.3wj\u001f\u000f\u007f9\u0006z\u0010\u001c <Q.N@~P?kA\u0017&`7m\u001f\u001d";
      h[41] = "\u0014=\u0014\u0014\b\f\u001ce\b\u0015f\u0010\u0012][\u0015\u001f\u0015\u001db\u0010F\t\u001e";
      h[42] = "iaP+kMu0ZZ{Bfo_\r/\u00194:\u000bZ,\\;mQj$Zeg";
      h[43] = "peC-<q\u007f\"_5X<\u001esZ*alxoE/;\u0010s`Ct$vo\u007fF.X";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     h[var4] = var13;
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
               var12 = b(820917943208373L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(820917943208373L, 0L);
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
                     h[var4] = var19;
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
               var23 = b(820917943208373L, 0L);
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
         if (var8 != 'r' && var8 != 'X' && var8 != 'j' && var8 != 243) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 229) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 226) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'r') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'X') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'j') {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_D12DF5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
