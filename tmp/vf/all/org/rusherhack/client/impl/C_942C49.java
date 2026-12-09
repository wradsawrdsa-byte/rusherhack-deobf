package org.rusherhack.client.impl;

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
import net.minecraft.class_241;
import org.rusherhack.local.LocalAccess;

public final class C_942C49 {
   public double ɶ;
   public double Ҟ;
   private static final long a = C_D10D50.a(-8623195977027374203L, 2273793168362943557L, MethodHandles.lookup().lookupClass()).a(235116051047451L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;
   private static final long[] f;
   private static final Long[] g;
   private static final Map h;
   private static final Object[] i = new Object[25];
   private static final String[] j = new String[25];

   public void Ŀ(C_942C49 var1) {
      long var2 = a ^ 18936289536505L;
      long var10004 = -8780100026118078420L;
      var10004 = -8780100026118078420L;
      this.Ҟ = var1.Ҟ;
      long var10002 = -8780236593876691766L;
      var10002 = -8780236593876691766L;
      this.ɶ = var1.ɶ;
   }

   @Override
   public String toString() {
      long var1 = a ^ 19177736281051L;
      long var10001 = -5475020614576983538L;
      long var10002 = -5475157652340267288L;
      double var3 = this.ɶ;
      double var5 = this.Ҟ;
      short var10000 = 4591;
      var10001 = 2963070154939554844L ^ var1;
      short var8 = 30667;
      long var10003 = 7378967583400311353L ^ var1;
      return "Vec2d[" + var5 + ", " + var3 + "]";
   }

   public C_942C49(C_942C49 var1) {
      long var2 = a ^ 116951984226974L;
      super();
      long var10002 = -1350533527507318324L;
      this.Ŀ(var1);
   }

   public C_942C49() {
   }

   public C_942C49 բ(C_942C49 var1) {
      long var2 = a ^ 93276872743661L;
      long var10003 = -5390082634598075592L;
      long var10004 = -5390082634598075592L;
      double var10002 = this.Ҟ * var1.Ҟ;
      var10004 = -5390227407891716130L;
      long var10005 = -5390227407891716130L;
      return new C_942C49(var10002, this.ɶ * var1.ɶ);
   }

   public void ʆ(class_241 var1) {
      long var2 = a ^ 17631328308290L;
      long var10004 = -6657611654839730452L;
      double var10003 = (double)var1.field_1343;
      var10004 = -6656935174802659945L;
      this.Ҟ = var10003;
      long var10002 = -6658439151936639131L;
      double var10001 = (double)var1.field_1342;
      var10002 = -6657071870579822223L;
      this.ɶ = var10001;
   }

   public C_942C49 N(C_942C49 var1) {
      long var2 = a ^ 75797839585658L;
      long var10003 = -8167976924000843601L;
      long var10004 = -8167976924000843601L;
      double var10002 = this.Ҟ + var1.Ҟ;
      var10004 = -8168121668018234295L;
      long var10005 = -8168121668018234295L;
      return new C_942C49(var10002, this.ɶ + var1.ɶ);
   }

   public double Ո(C_942C49 var1) {
      long var2 = a ^ 84835312309853L;
      long var10002 = -5079341732278190200L;
      long var10003 = -5079341732278190200L;
      double var4 = var1.Ҟ - this.Ҟ;
      long var10001 = -5079487229803353234L;
      var10002 = -5079487229803353234L;
      double var6 = var1.ɶ - this.ɶ;
      double var10 = var4 * var4 + var6 * var6;
      var10001 = -5078440697511696855L;
      return Math.sqrt(var10);
   }

   @Override
   public boolean equals(Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_942C49.a J
      // 03: ldc2_w 81992198788593
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 4191005462307065894
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_0737C0.ʋ ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: aload 4
      // 1a: ifnull 46
      // 1d: aload 1
      // 1e: if_acmpne 45
      // 21: goto 31
      // 24: ldc2_w 4190927641154740680
      // 27: lload 2
      // 28: pop2
      // 29: pop2
      // 2a: checkcast net/minecraft/class_151
      // 2d: invokestatic org/rusherhack/client/impl/C_942C49.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 30: athrow
      // 31: bipush 3
      // 32: bipush 5
      // 33: iand
      // 34: dup
      // 35: dup
      // 36: pop2
      // 37: ireturn
      // 38: ldc2_w 4190927641154740680
      // 3b: lload 2
      // 3c: pop2
      // 3d: pop2
      // 3e: checkcast net/minecraft/class_151
      // 41: invokestatic org/rusherhack/client/impl/C_942C49.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 44: athrow
      // 45: aload 0
      // 46: instanceof org/rusherhack/client/impl/C_942C49
      // 49: aload 4
      // 4b: ifnull ed
      // 4e: ifeq e9
      // 51: goto 61
      // 54: ldc2_w 4190927641154740680
      // 57: lload 2
      // 58: pop2
      // 59: pop2
      // 5a: checkcast net/minecraft/class_151
      // 5d: invokestatic org/rusherhack/client/impl/C_942C49.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 60: athrow
      // 61: aload 0
      // 62: checkcast org/rusherhack/client/impl/C_942C49
      // 65: astore 0
      // 66: aload 1
      // 67: ldc2_w 4192440178204752932
      // 6a: lload 2
      // 6b: pop2
      // 6c: pop2
      // 6d: getfield org/rusherhack/client/impl/C_942C49.Ҟ D
      // 70: aload 0
      // 71: ldc2_w 4192440178204752932
      // 74: lload 2
      // 75: pop2
      // 76: pop2
      // 77: getfield org/rusherhack/client/impl/C_942C49.Ҟ D
      // 7a: dcmpl
      // 7b: aload 4
      // 7d: ifnull e8
      // 80: ifne e4
      // 83: goto 93
      // 86: ldc2_w 4190927641154740680
      // 89: lload 2
      // 8a: pop2
      // 8b: pop2
      // 8c: checkcast net/minecraft/class_151
      // 8f: invokestatic org/rusherhack/client/impl/C_942C49.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 92: athrow
      // 93: aload 1
      // 94: ldc2_w 4192304782166567106
      // 97: lload 2
      // 98: pop2
      // 99: pop2
      // 9a: getfield org/rusherhack/client/impl/C_942C49.ɶ D
      // 9d: aload 0
      // 9e: ldc2_w 4192304782166567106
      // a1: lload 2
      // a2: pop2
      // a3: pop2
      // a4: getfield org/rusherhack/client/impl/C_942C49.ɶ D
      // a7: dcmpl
      // a8: aload 4
      // aa: ifnull e8
      // ad: goto bd
      // b0: ldc2_w 4190927641154740680
      // b3: lload 2
      // b4: pop2
      // b5: pop2
      // b6: checkcast net/minecraft/class_151
      // b9: invokestatic org/rusherhack/client/impl/C_942C49.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // bc: athrow
      // bd: ifne e4
      // c0: goto d0
      // c3: ldc2_w 4190927641154740680
      // c6: lload 2
      // c7: pop2
      // c8: pop2
      // c9: checkcast net/minecraft/class_151
      // cc: invokestatic org/rusherhack/client/impl/C_942C49.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // cf: athrow
      // d0: bipush 3
      // d1: bipush 1
      // d2: ishr
      // d3: dup
      // d4: dup
      // d5: pop2
      // d6: ireturn
      // d7: ldc2_w 4190927641154740680
      // da: lload 2
      // db: pop2
      // dc: pop2
      // dd: checkcast net/minecraft/class_151
      // e0: invokestatic org/rusherhack/client/impl/C_942C49.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // e3: athrow
      // e4: bipush 0
      // e5: bipush 1
      // e6: dup
      // e7: pop2
      // e8: ireturn
      // e9: bipush 0
      // ea: bipush 1
      // eb: dup
      // ec: pop2
      // ed: ireturn
   }

   public C_942C49 ʕ(double var1) {
      long var3 = a ^ 4019623406986L;
      C_942C49 var10001 = new C_942C49(var1, var1);
      long var10002 = -9055844989207648895L;
      return this.П(var10001);
   }

   public double Ē(C_942C49 var1) {
      long var2 = a ^ 100004794031762L;
      long var10002 = 8164351330536879943L;
      long var10003 = 8164351330536879943L;
      double var4 = var1.Ҟ - this.Ҟ;
      long var10001 = 8164215349335483297L;
      var10002 = 8164215349335483297L;
      double var6 = var1.ɶ - this.ɶ;
      return var4 * var4 + var6 * var6;
   }

   public double ё(double var1, double var3) {
      long var5 = a ^ 19148496972866L;
      long var10002 = 260595084389909911L;
      var1 -= this.Ҟ;
      var10002 = 260457832406290801L;
      var3 -= this.ɶ;
      double var10000 = var1 * var1 + var3 * var3;
      long var10001 = 259692920047017014L;
      return Math.sqrt(var10000);
   }

   public static double ӆ(double var0, double var2, double var4, double var6) {
      var0 -= var4;
      var2 -= var6;
      return var0 * var0 + var2 * var2;
   }

   @Override
   public int hashCode() {
      long var1 = a ^ 110446440754130L;
      long var3 = b<"e">(14676, 2439060384403224742L ^ var1);
      long var10000 = b<"e">(2323, 2698610473667676386L ^ var1) * var3;
      long var10002 = 292070696207778311L;
      var10002 = 291596926813330515L;
      var3 = var10000 + Double.doubleToLongBits(this.Ҟ);
      var10000 = b<"e">(8690, 1053546436467712002L ^ var1) * var3;
      var10002 = 291924863131162337L;
      var10002 = 291596926813330515L;
      var10000 += Double.doubleToLongBits(this.ɶ);
      int var11 = (int)e;
      boolean var10004 = true;
      return (int)(var10000 ^ var10000 >> var11);
   }

   public C_942C49 ʛ(double var1, double var3) {
      long var5 = a ^ 46560849582848L;
      C_942C49 var10001 = new C_942C49(var1, var3);
      long var10002 = 8420022789937752561L;
      return this.N(var10001);
   }

   public static double Ŀ(double var0, double var2, double var4, double var6) {
      long var8 = a ^ 135436401058575L;
      var0 -= var4;
      var2 -= var6;
      double var10000 = var0 * var0 + var2 * var2;
      long var10001 = 925479906737460091L;
      return Math.sqrt(var10000);
   }

   public C_942C49(double var1, double var3) {
      long var5 = a ^ 73213055061726L;
      super();
      long var10004 = -2233360843192801525L;
      this.Ҟ = var1;
      long var10002 = -2233496275176360979L;
      this.ɶ = var3;
   }

   public C_942C49 П(C_942C49 var1) {
      long var2 = a ^ 83424154293682L;
      long var10003 = 4210174526175001703L;
      long var10004 = 4210174526175001703L;
      double var10002 = this.Ҟ / var1.Ҟ;
      var10004 = 4210038480279087233L;
      long var10005 = 4210038480279087233L;
      return new C_942C49(var10002, this.ɶ / var1.ɶ);
   }

   public C_942C49 ʋ(double var1) {
      long var3 = a ^ 18885912250682L;
      C_942C49 var10001 = new C_942C49(var1, var1);
      long var10002 = 7414399350524977918L;
      return this.բ(var10001);
   }

   public double ȫ(double var1, double var3) {
      long var5 = a ^ 97670479745966L;
      long var10002 = 4355429886255053435L;
      var1 -= this.Ҟ;
      var10002 = 4355293900749385373L;
      var3 -= this.ɶ;
      return var1 * var1 + var3 * var3;
   }

   public void ϓ(double var1, double var3) {
      long var5 = a ^ 15235354716350L;
      long var10004 = -4079753940290387605L;
      this.Ҟ = var1;
      long var10002 = -4079898742039226995L;
      this.ɶ = var3;
   }

   public C_942C49(class_241 var1) {
      long var2 = a ^ 16499766206390L;
      super();
      long var10002 = 3489988979889528701L;
      this.ʆ(var1);
   }

   static {
      a();
      long var16 = a ^ 131386196259758L;
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var16 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)((int)(var16 << var19 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var25 = new String[2];
      int var23 = 0;
      String var22 = "·\u0097òYû¯0ÁO\u008fDï\u0019¾F\u00ad\u0010í\u0014 \u0086Qõqv\u008cs\u0019?Ì \u0093`";
      int var24 = "·\u0097òYû¯0ÁO\u008fDï\u0019¾F\u00ad\u0010í\u0014 \u0086Qõqv\u008cs\u0019?Ì \u0093`".length();
      char var21 = 16;
      int var20 = -1;

      while (true) {
         byte[] var26 = var18.doFinal(var22.substring(++var20, var20 + var21).getBytes("ISO-8859-1"));
         String var34 = a(var26).intern();
         int var10001 = -1;
         var25[var23++] = var34;
         if ((var20 += var21) >= var24) {
            b = var25;
            c = new String[2];
            Cipher var11;
            var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)((int)(var16 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

            for (int var12 = 1; var12 < 8; var12++) {
               var10003[var12] = (byte)((int)(var16 << var12 * 8 >>> 56));
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long var13 = -2270136219334017889L;
            byte[] var15 = var11.doFinal(
               new byte[]{
                  (byte)((int)(var13 >>> 56)),
                  (byte)((int)(var13 >>> 48)),
                  (byte)((int)(var13 >>> 40)),
                  (byte)((int)(var13 >>> 32)),
                  (byte)((int)(var13 >>> 24)),
                  (byte)((int)(var13 >>> 16)),
                  (byte)((int)(var13 >>> 8)),
                  (byte)((int)var13)
               }
            );
            long var37 = ((long)var15[0] & 255L) << 56
               | ((long)var15[1] & 255L) << 48
               | ((long)var15[2] & 255L) << 40
               | ((long)var15[3] & 255L) << 32
               | ((long)var15[4] & 255L) << 24
               | ((long)var15[5] & 255L) << 16
               | ((long)var15[6] & 255L) << 8
               | (long)var15[7] & 255L;
            var10001 = (byte)-1;
            e = var37;
            h = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)((int)(var16 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)((int)(var16 << var1 * 8 >>> 56));
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[3];
            int var3 = 0;
            String var4 = "\u009b³\u009b\u0001®\u0083Ê¡\u009dèQ}\u0093\u0092®åÑèh\u001e\u009cbï\u009f";
            int var5 = "\u009b³\u009b\u0001®\u0083Ê¡\u009dèQ}\u0093\u0092®åÑèh\u001e\u009cbï\u009f".length();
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
               byte var41 = -1;
               var6[var10001] = var10004;
            } while (var2 < var5);

            f = var6;
            g = new Long[3];
            return;
         }

         var21 = var22.charAt(var20);
      }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 31221;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_942C49", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_942C49" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 17918;
      if (g[var3] == null) {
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
         long var5 = f[var3];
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
         Object[] var9 = (Object[])h.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_942C49", var14);
         }

         long var15 = ((long)var10[0] & 255L) << 56
            | ((long)var10[1] & 255L) << 48
            | ((long)var10[2] & 255L) << 40
            | ((long)var10[3] & 255L) << 32
            | ((long)var10[4] & 255L) << 24
            | ((long)var10[5] & 255L) << 16
            | ((long)var10[6] & 255L) << 8
            | (long)var10[7] & 255L;
         g[var3] = var15;
      }

      return g[var3];
   }

   private static long b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = b(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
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
         throw new RuntimeException("org/rusherhack/client/impl/C_942C49" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      } else {
         Object var5 = i[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 14;
               case 1 -> 31;
               case 2 -> 58;
               case 3 -> 57;
               case 4 -> 48;
               case 5 -> 55;
               case 6 -> 63;
               case 7 -> 12;
               case 8 -> 44;
               case 9 -> 53;
               case 10 -> 38;
               case 11 -> 35;
               case 12 -> 19;
               case 13 -> 43;
               case 14 -> 39;
               case 15 -> 25;
               case 16 -> 50;
               case 17 -> 34;
               case 18 -> 7;
               case 19 -> 11;
               case 20 -> 3;
               case 21 -> 40;
               case 22 -> 28;
               case 23 -> 45;
               case 24 -> 32;
               case 25 -> 20;
               case 26 -> 2;
               case 27 -> 61;
               case 28 -> 1;
               case 29 -> 42;
               case 30 -> 54;
               case 31 -> 26;
               case 32 -> 5;
               case 33 -> 51;
               case 34 -> 60;
               case 35 -> 4;
               case 36 -> 56;
               case 37 -> 62;
               case 38 -> 37;
               case 39 -> 59;
               case 40 -> 33;
               case 41 -> 29;
               case 42 -> 10;
               case 43 -> 46;
               case 44 -> 47;
               case 45 -> 17;
               case 46 -> 6;
               case 47 -> 16;
               case 48 -> 22;
               case 49 -> 9;
               case 50 -> 15;
               case 51 -> 36;
               case 52 -> 8;
               case 53 -> 52;
               case 54 -> 21;
               case 55 -> 23;
               case 56 -> 27;
               case 57 -> 0;
               case 58 -> 30;
               case 59 -> 41;
               case 60 -> 18;
               case 61 -> 49;
               case 62 -> 13;
               default -> 24;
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

            j[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      i[0] = "\u00128IDm}\u000e\"K\u0018wi\u001e!\u0000\tsa\u0018$ZDve\r&\u0000Ԏ";
      i[1] = void.class;
      j[1] = "java/lang/Void";
      i[2] = double.class;
      j[2] = "java/lang/Double";
      i[3] = ",\u0005/^i\u0011'\n>\u0011\u0003\u00123\u00065Z";
      i[4] = long.class;
      j[4] = "java/lang/Long";
      i[5] = "'lU/v\f'lBsz\u0003='Bmz\u0016:V\u00104*";
      i[6] = "\r\u001em\"\u0016\u0005\u0011\u0004o~\f\u0011\u0001\u0007$o\b\u0019\u0007\u0002~\"\r\u001d\u0012\u0000$ɕ";
      i[7] = "?#=FNO\u0016\u001a!\\L\u0013\f\u000e1_\u0007\u0002\u000b\u001d7\u001aZ\u0004\u0010\u001b;ZNO7\n&@@\u000f\u0003T";
      i[8] = ".7\u001b\u0007*|.7\f[&s4|\fE&f3\r]\u001dv";
      i[9] = float.class;
      j[9] = "java/lang/Float";
      i[10] = "=0=%K\u001a6?,j(\u0017#9";
      i[11] = " @\u000bZ[q+O\u001a\u0015:\u007f D\u001eO";
      i[12] = "\u001d\b\u0002\r\r|\u0019\u0015\u0002`ȉAD\u0018\n]\u0018*\u001c\nB\u0005";
      i[13] = "\u0014[\u0007l$S\u0010F\u0007\u0001Դn\u0014[\u0007l$S\u0010F\u0007\u0001>\f\u000eT\u0007<:\u0011\u000e9";
      i[14] = ":CPo,n>^P\u0002ӀScSX?98;A\u0010g";
      i[15] = "g\u0002g\u0002jhc\u001fgoħUg\u0002g\u0002jhc\u001fgoa0a\u000er\u000fb(<`";
      i[16] = ":'\u0011w\f\u0019>:\u0011\u001a\u001f$a&\u0017*\u0018O(.\u0007}v\u001f99[t\u001dV1)\f\u001a";
      i[17] = "p!\u0015e\u001b\u0007+?Af$˨L|T`NW(!V:Jk";
      i[18] = "]EQ>(&YXQS˜\u001b\u0003\u0019Mi2{TX@8RjXAE<2i@\u001c+";
      i[19] = "AgHo\u0011:\u0019i\u000b',~\u0007vKU\u0015w\f1X>MeDi7l^wCc\\4L?\u001b\f";
      i[20] = "7\u001a\t\fkS`[\u0004]\u000b]hI\u000bZ\\\n2\u0018T65R4H^\fq^wJ";
      i[21] = "\"\"[\u001eo\u0010&?[sЂ-\"\"[\u001eo\u0010&?[suO8-[NqR8@";
      i[22] = "|Mt\rB\u0016xPt`~+|Mt\rB\u0016xPt`XIfBt]\\Tf/";
      i[23] = "9M\u0005h/&`FKi\u0010!d\u000b\u001ek}\u0011d2\u0013i\u007f\u0007b\n\u000f\u000f)?qK\u001bdq-9\u0013t4{29\u0018E0v4;v";
      i[24] = "[O\u0005v\u00124\f\u000e\b'r:\u0004\u001c\u0007 %m^MYLL5X\u001dRv\b9\u001b\u001f";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4]);
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = j[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               i[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     i[var4] = var13;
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
               var12 = b(821627033373115L, 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = j[var4];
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
               i[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(821627033373115L, 0L);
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
                     i[var4] = var19;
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
               var23 = b(821627033373115L, 0L);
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
         if (var8 != 164 && var8 != '$' && var8 != 203 && var8 != 'i') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 250) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 255) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 164) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == '$') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 203) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_942C49" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
