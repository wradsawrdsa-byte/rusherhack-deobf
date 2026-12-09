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
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_5321;
import org.rusherhack.core.serialize.TextSerializable;
import org.rusherhack.local.LocalAccess;

public record C_799EE1() implements TextSerializable {
   private final class_243 ѷ;
   private final class_5321<class_1937> B;
   private static final long a = C_D10D50.a(2298719129302175253L, -7677844279922240636L, MethodHandles.lookup().lookupClass()).a(262877299691955L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[30];
   private static final String[] f = new String[30];

   private C_799EE1(class_5321<class_1937> var1, class_243 var2) {
      this.B = var1;
      this.ѷ = var2;
   }

   public class_5321<class_1937> İ() {
      long var1 = a ^ 42010813772753L;
      long var10001 = -3609695054779202529L;
      return this.B;
   }

   public String ԡ() {
      long var1 = a ^ 82985529202388L;
      long var10000 = 2945982278432090936L;
      String var3 = Module_1796C2.Շ();
      C_799EE1 var4 = this;

      label27: {
         label26: {
            label25: {
               try {
                  long var13 = 2946097657908175130L;
                  var13 = 2946001693412404996L;
                  var7 = var4.B.equals(class_1937.field_25181);
                  if (var3 == null) {
                     break label25;
                  }

                  if (var7) {
                     break label26;
                  }
               } catch (class_151 var5) {
                  long var10001 = 2945490819671992255L;
                  throw a(var5);
               }

               long var15 = 2946097657908175130L;
               var15 = 2945662294772246115L;
               var7 = this.B.equals(class_1937.field_25180);
            }

            if (var7) {
               short var9 = 18004;
               long var19 = 7547238386908726009L ^ var1;
               var19 = 2946325238625408427L;
               var6 = "nether";
            } else {
               short var10 = 21388;
               long var21 = 7404871719053432608L ^ var1;
               var21 = 2946745184435655141L;
               var6 = C_86EDD6.p("-<'85%0&&");
            }
            break label27;
         }

         short var8 = 18816;
         long var17 = 3391019132166868270L ^ var1;
         var17 = 2946745184435655141L;
         var6 = C_86EDD6.p("'$&");
      }

      short var11 = 14943;
      long var23 = 6412955550315183856L ^ var1;
      var23 = 2946325238625408427L;
      String var12 = "%s:%s:%s:%s";
      int var10003 = 1;
      Object[] var25 = new Object[4];
      var10003 = (boolean)1;
      var10003 = 3 & 4;
      int var10005 = 1;
      var25[var10003] = var6;
      var10003 = 3 & 5;
      var10005 = 3 & 5;
      long var32 = 2945710220920224577L;
      long var33 = 2946398312041521756L;
      double var10004 = this.ѷ.method_10216();
      long var34 = 2946647342956767752L;
      var25[var10003] = var10004;
      boolean var35 = true;
      long var36 = 2945710220920224577L;
      long var37 = 2945368375526478545L;
      var10004 = this.ѷ.method_10214();
      long var38 = 2946647342956767752L;
      var25[2] = var10004;
      var35 = true;
      long var40 = 2945710220920224577L;
      long var41 = 2946440025994042415L;
      var10004 = this.ѷ.method_10215();
      long var42 = 2946647342956767752L;
      var25[3] = var10004;
      return b<"T">(var12, var25, 2945798103297549063L, var1);
   }

   public boolean ö(String var1) {
      int var10000 = 2 & 5;
      boolean var10002 = true;
      return (boolean)var10000;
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
      // 00: getstatic org/rusherhack/client/impl/C_799EE1.a J
      // 03: ldc2_w 19892816396333
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 4475278579436256705
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: aload 4
      // 1a: ifnull 46
      // 1d: aload 0
      // 1e: if_acmpne 45
      // 21: goto 31
      // 24: ldc2_w 4474648546972610886
      // 27: lload 2
      // 28: pop2
      // 29: pop2
      // 2a: checkcast net/minecraft/class_151
      // 2d: invokestatic org/rusherhack/client/impl/C_799EE1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 30: athrow
      // 31: bipush 3
      // 32: bipush 5
      // 33: iand
      // 34: dup
      // 35: dup
      // 36: pop2
      // 37: ireturn
      // 38: ldc2_w 4474648546972610886
      // 3b: lload 2
      // 3c: pop2
      // 3d: pop2
      // 3e: checkcast net/minecraft/class_151
      // 41: invokestatic org/rusherhack/client/impl/C_799EE1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 44: athrow
      // 45: aload 0
      // 46: instanceof org/rusherhack/client/impl/C_799EE1
      // 49: aload 4
      // 4b: ifnull f7
      // 4e: ifeq f3
      // 51: goto 61
      // 54: ldc2_w 4474648546972610886
      // 57: lload 2
      // 58: pop2
      // 59: pop2
      // 5a: checkcast net/minecraft/class_151
      // 5d: invokestatic org/rusherhack/client/impl/C_799EE1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 60: athrow
      // 61: aload 0
      // 62: checkcast org/rusherhack/client/impl/C_799EE1
      // 65: dup
      // 66: astore 0
      // 67: ldc2_w 4475449225488250851
      // 6a: lload 2
      // 6b: pop2
      // 6c: pop2
      // 6d: getfield org/rusherhack/client/impl/C_799EE1.B Lnet/minecraft/class_5321;
      // 70: aload 1
      // 71: ldc2_w 4475449225488250851
      // 74: lload 2
      // 75: pop2
      // 76: pop2
      // 77: getfield org/rusherhack/client/impl/C_799EE1.B Lnet/minecraft/class_5321;
      // 7a: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 7d: aload 4
      // 7f: ifnull f2
      // 82: ifeq ee
      // 85: goto 95
      // 88: ldc2_w 4474648546972610886
      // 8b: lload 2
      // 8c: pop2
      // 8d: pop2
      // 8e: checkcast net/minecraft/class_151
      // 91: invokestatic org/rusherhack/client/impl/C_799EE1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 94: athrow
      // 95: aload 0
      // 96: ldc2_w 4474355611589668280
      // 99: lload 2
      // 9a: pop2
      // 9b: pop2
      // 9c: getfield org/rusherhack/client/impl/C_799EE1.ѷ Lnet/minecraft/class_243;
      // 9f: aload 1
      // a0: ldc2_w 4474355611589668280
      // a3: lload 2
      // a4: pop2
      // a5: pop2
      // a6: getfield org/rusherhack/client/impl/C_799EE1.ѷ Lnet/minecraft/class_243;
      // a9: ldc2_w 4475026008971097461
      // ac: lload 2
      // ad: pop2
      // ae: pop2
      // af: invokevirtual net/minecraft/class_243.equals (Ljava/lang/Object;)Z
      // b2: aload 4
      // b4: ifnull f2
      // b7: goto c7
      // ba: ldc2_w 4474648546972610886
      // bd: lload 2
      // be: pop2
      // bf: pop2
      // c0: checkcast net/minecraft/class_151
      // c3: invokestatic org/rusherhack/client/impl/C_799EE1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c6: athrow
      // c7: ifeq ee
      // ca: goto da
      // cd: ldc2_w 4474648546972610886
      // d0: lload 2
      // d1: pop2
      // d2: pop2
      // d3: checkcast net/minecraft/class_151
      // d6: invokestatic org/rusherhack/client/impl/C_799EE1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // d9: athrow
      // da: bipush 2
      // db: bipush 3
      // dc: ixor
      // dd: dup
      // de: dup
      // df: pop2
      // e0: ireturn
      // e1: ldc2_w 4474648546972610886
      // e4: lload 2
      // e5: pop2
      // e6: pop2
      // e7: checkcast net/minecraft/class_151
      // ea: invokestatic org/rusherhack/client/impl/C_799EE1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ed: athrow
      // ee: bipush 0
      // ef: bipush 1
      // f0: dup
      // f1: pop2
      // f2: ireturn
      // f3: bipush 0
      // f4: bipush 1
      // f5: dup
      // f6: pop2
      // f7: ireturn
   }

   public class_243 ҫ() {
      long var1 = a ^ 24602010338820L;
      long var10001 = 4049051415627492241L;
      return this.ѷ;
   }

   static {
      a();
      long var0 = a ^ 74166354697446L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[4];
      int var7 = 0;
      String var6 = "\u0081ãö#\u0085ôh\u008e\u0080\u0082\u000fµ§\u0005ÔQß@\u0005ûM\u0091?ú÷#¤\u008cvBæ\u0016\u0010\u0091Köô£Ç\u0098ÿäfa|½\u001e®É";
      int var8 = "\u0081ãö#\u0085ôh\u008e\u0080\u0082\u000fµ§\u0005ÔQß@\u0005ûM\u0091?ú÷#¤\u008cvBæ\u0016\u0010\u0091Köô£Ç\u0098ÿäfa|½\u001e®É".length();
      char var5 = ' ';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     b = var9;
                     c = new String[4];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "\u0093¸w&½\u0091º#A×Z}Y\u0019Dí ²ËÝ\u0081f65\u0084-\u008dØà2\u009fO\u0080O\u0089ò¬Hluc\u0081\u0091ó\u0082ñn\u008eø";
                  var8 = "\u0093¸w&½\u0091º#A×Z}Y\u0019Dí ²ËÝ\u0081f65\u0084-\u008dØà2\u009fO\u0080O\u0089ò¬Hluc\u0081\u0091ó\u0082ñn\u008eø".length();
                  var5 = 16;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 27720;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_799EE1", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_799EE1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      } else {
         Object var5 = e[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 19;
               case 1 -> 41;
               case 2 -> 17;
               case 3 -> 14;
               case 4 -> 20;
               case 5 -> 21;
               case 6 -> 29;
               case 7 -> 12;
               case 8 -> 55;
               case 9 -> 13;
               case 10 -> 54;
               case 11 -> 28;
               case 12 -> 36;
               case 13 -> 44;
               case 14 -> 15;
               case 15 -> 62;
               case 16 -> 43;
               case 17 -> 45;
               case 18 -> 49;
               case 19 -> 22;
               case 20 -> 18;
               case 21 -> 25;
               case 22 -> 34;
               case 23 -> 2;
               case 24 -> 23;
               case 25 -> 40;
               case 26 -> 1;
               case 27 -> 10;
               case 28 -> 3;
               case 29 -> 52;
               case 30 -> 11;
               case 31 -> 50;
               case 32 -> 57;
               case 33 -> 58;
               case 34 -> 0;
               case 35 -> 63;
               case 36 -> 53;
               case 37 -> 32;
               case 38 -> 39;
               case 39 -> 48;
               case 40 -> 35;
               case 41 -> 38;
               case 42 -> 4;
               case 43 -> 24;
               case 44 -> 26;
               case 45 -> 47;
               case 46 -> 27;
               case 47 -> 33;
               case 48 -> 42;
               case 49 -> 31;
               case 50 -> 60;
               case 51 -> 37;
               case 52 -> 16;
               case 53 -> 61;
               case 54 -> 9;
               case 55 -> 5;
               case 56 -> 46;
               case 57 -> 59;
               case 58 -> 7;
               case 59 -> 56;
               case 60 -> 51;
               case 61 -> 8;
               case 62 -> 6;
               default -> 30;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      e[0] = "\u001c\u001ewvXB\u0000\u0004u*BV\u0010\u0007>;F^\u0016\u0002dvCZ\u0003\u0000>ך";
      e[1] = ">FaW'Z>Fv\u000b+U$\rv\u0015+@#| Jx\u0002";
      e[2] = "O\u001eB@^\"D\u0011S\u000f4!P\u001dXD";
      e[3] = double.class;
      f[3] = "java/lang/Double";
      e[4] = "%f~D\u0010\u00189||\u0018\n\f)\u007f7\t\u000e\u0004/zmD\u000b\u0000:x7Ϣ";
      e[5] = "\\7T_iFW8E\u0010\u0014^D?LY";
      e[6] = "**&\u0002'\u000e60$^=\u001a&3oO9\u0012 65\u00024\u000b,v4X<\u00176v.N?\u001e&,2\u0002\u0005\u0017$!$^\u001c\u00155-5";
      e[7] = "Yar\u00195\u0019YaeE9\u0016C*e[9\u0003D[4\u0003k";
      e[8] = "g^S`@\f{DQ<Z\u0018kG\u001a-^\u0010mB@`[\u0014x@\u001a̾";
      e[9] = "\u0002}~}g1\u0002}i!k>\u00186i?k+\u001fG;j9o";
      e[10] = "\u001f\u001c'J\u001c3j<,E\r|\u000b2'N\t&\u007f";
      e[11] = "<&5\u0015\u0011l<&\"I\u001dc&m\"W\u001dv!\u001cp\u000eM";
      e[12] = "v \u0012\u001cE`}/\u0003S$nv$\u0007\t";
      e[13] = boolean.class;
      f[13] = "java/lang/Boolean";
      e[14] = "\rDk~6D\b\u0004d%NF]Pz/\tV4\u000ej\u007fvZ\u0005Uh p8\rDk~6D\b\u0004d%N";
      e[15] = "\u0012\u000f\u0010[GvBAJ\\?7(KP\u0006_(H\u001f\u0018\u0004YO\u0013\bH\u0006X/G@J\u0000?";
      e[16] = "\f=\u0014d\u001b/Or\u000e>z\"I>\u0006`\u0001O\u0000$\u0013j\u00041\n~T;z~\u000ex\u0006~\u0000wB)\u0013\u0004";
      e[17] = "Ef\u0004P=\u0011\u00049E\u001aZ\u0000y<D\b:K\u0019h\f\n<,B\u007f\\\b=L\u00167^\u000eZ";
      e[18] = "\u001cNb7\u001bp_\u0001xmzuMLy0\u0016G\u0019\b#nD\u0010\u001a]$o\u0018!A_{iz";
      e[19] = "\\D*G-K\u001f\u000b0\u001dLN\rF1@ |Y\u0002k\u001eq+ZWl\u001f.\u001a\u0001U3\u0019L";
      e[20] = "N@ \u001b\tvC\u0002\"\\cԄs\u0002d\u0001\u0003,\u0013V,\u0003\u0005K";
      e[21] = "v_T\u0012\t;*J\u0014\u0012e')LJ\u00042su\u0018\u001eQeprFD\u0007\\**@O";
      e[22] = "47\u001aP\t\u001a/7M\";knkLH\u001eR43JC";
      e[23] = "`@\u007fD\u0012S{@(6\u0094\"8^.V\rBl\u0016,Pj\u0013=\u001d'L\u0010\u001aqL26";
      e[24] = "_iU\tk\f\u0003|\u0015\t\u0007\u0010\u0000zK\u001fPD\\.\u001fK\u0007G[pE\u001c>\u001d\u0003vN";
      e[25] = "\u0007I=\u0000~t\u001cIjrѹ\u0005XQw\u0012ge\u001b\u001emH";
      e[26] = "~A\u001aY2N*\t\u0018_U@\"C\u001fP).~A\u001aY2N*\t\u0018_U\u0011\u007f\u0004\u0015\u0003:\u0011}\u0004\u00069nV%Y\u001dY:\u001e'_z";
      e[27] = "Y&\f{\u0007\rB&[\tՖ|\u00018]i\u0018\u001cUp_o\u007f";
      e[28] = "q_]j>q2\u0010G0_t ]Fm3Ft\u0019\u001c3c\u0011wL\u001b2= ,ND4_";
      e[29] = "\u001ewq=m.\u0005w&O|_M,}5\u007fg\u0007s\"4\u0015o@,:%-%\u001fs;O";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4]);
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               e[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     e[var4] = var13;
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
               var12 = b(882493430239555L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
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
               e[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(882493430239555L, 0L);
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
                     e[var4] = var19;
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
               var23 = b(882493430239555L, 0L);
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
         if (var8 != 216 && var8 != 'z' && var8 != 228 && var8 != 205) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 241) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'T') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 216) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'z') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 228) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_799EE1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
