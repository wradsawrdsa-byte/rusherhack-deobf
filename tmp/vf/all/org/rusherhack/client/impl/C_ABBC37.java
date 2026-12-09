package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.core.serialize.TextSerializable;
import org.rusherhack.local.LocalAccess;

public final class C_ABBC37 implements TextSerializable {
   public List<String> î;
   private static final long a = C_D10D50.a(6149468069552302458L, -8805703506305398459L, MethodHandles.lookup().lookupClass()).a(57886948553370L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[37];
   private static final String[] f = new String[37];

   public boolean բ(String var1) {
      long var2 = a ^ 5442842210921L;
      long var10005 = -8974194214699126772L;
      var10005 = -8972726830057911904L;
      this.î.clear();
      long var10004 = -8972331942687721828L;
      String var10003 = C_78E698.ġ("\n");
      var10005 = -8974295213826024504L;
      String var10002 = var1.replace(var10003, "");
      var10004 = -8974027228013278930L;
      var10003 = "g";
      var10004 = -8973435367654890543L;
      String[] var5 = var10002.split(var10003);
      long var10 = -8974194214699126772L;
      List var10001 = this.î;
      List var11 = b<"e">(var5, -8974073040803509977L, var2);
      long var15 = -8972513725775988797L;
      var10001.addAll(var11);
      long var8 = -8974194214699126772L;
      List var7 = this.î;
      Predicate var9 = String::isBlank;
      long var12 = -8973849207938433304L;
      var7.removeIf(var9);
      int var13 = 3 >> 1;
      return (boolean)(3 >> 1);
   }

   public C_ABBC37() {
      long var1 = a ^ 26898906298383L;
      super();
      ArrayList var10002 = new ArrayList();
      long var10003 = -8569402942852810134L;
      this.î = var10002;
      long var10001 = -8569402942852810134L;
      List var10000 = this.î;
      short var3 = 21154;
      long var5 = 4882019601666357763L ^ var1;
      long var6 = -8566476343576281862L;
      String var4 = C_78E698.ġ("<enc:785cc8f2>");
      long var7 = -8570078950122945691L;
      var10000.add(var4);
      long var8 = -8569402942852810134L;
      short var9 = 16066;
      var10003 = 7698972992603149921L ^ var1;
      var10003 = -8569288727342759096L;
      String var10 = "I am using rusherhack!";
      var10003 = -8570078950122945691L;
      this.î.add(var10);
      var10003 = -8569402942852810134L;
      List var11 = this.î;
      short var16 = 12851;
      long var10004 = 4594352519984405139L ^ var1;
      var10004 = -8566476343576281862L;
      String var17 = C_78E698.ġ("o!s%to(zu t=b'o4d>):u2(");
      var10004 = -8570078950122945691L;
      var11.add(var17);
   }

   public String ɍ() {
      long var1 = a ^ 123748237191703L;
      long var10000 = -7275319793178573477L;
      String var9 = Module_A8CD24.i();
      StringBuilder var4 = new StringBuilder();
      String var3 = var9;
      long var10001 = -7274661847940519822L;
      var10001 = -7276389056557174998L;
      Iterator var8;
      Iterator var10 = var8 = this.î.iterator();

      while (true) {
         label21: {
            try {
               var10001 = -7276185465733461290L;
               if (var10.hasNext()) {
                  var10001 = -7274615128040993745L;
                  var11 = (String)var8.next();
                  if (var3 != null) {
                     break;
                  }
                  break label21;
               }
            } catch (class_151 var7) {
               var10001 = -7274873522925785118L;
               throw a(var7);
            }

            var10001 = -7275460443893256408L;
            var11 = var4.toString();
            break;
         }

         String var6 = var11;
         var10 = var8;
         long var10003 = -7274935054798407492L;
         StringBuilder var17 = var4.append(var6);
         var10003 = -7274529769608130224L;
         String var10002 = "g";
         var10003 = -7274935054798407492L;
         var17.append(var10002);
      }

      return var11;
   }

   @Override
   public boolean shouldSerialize(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_ABBC37.a J
      // 03: ldc2_w 58436974166453
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1104900779621781767
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: iload 1
      // 15: istore 0
      // 16: astore 1
      // 17: iload 0
      // 18: aload 4
      // 1a: ifnonnull 48
      // 1d: ifne 44
      // 20: goto 30
      // 23: ldc2_w -1105580130367749056
      // 26: lload 2
      // 27: pop2
      // 28: pop2
      // 29: checkcast net/minecraft/class_151
      // 2c: invokestatic org/rusherhack/client/impl/C_ABBC37.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2f: athrow
      // 30: bipush 2
      // 31: bipush 3
      // 32: ixor
      // 33: dup
      // 34: dup
      // 35: pop2
      // 36: ireturn
      // 37: ldc2_w -1105580130367749056
      // 3a: lload 2
      // 3b: pop2
      // 3c: pop2
      // 3d: checkcast net/minecraft/class_151
      // 40: invokestatic org/rusherhack/client/impl/C_ABBC37.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 43: athrow
      // 44: bipush 0
      // 45: bipush 1
      // 46: dup
      // 47: pop2
      // 48: ireturn
   }

   public List<String> Ʉ() {
      long var1 = a ^ 28407217105057L;
      long var10001 = 1854740660973120196L;
      return this.î;
   }

   static {
      a();
      long var0 = a ^ 12242439817096L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[3];
      int var7 = 0;
      String var6 = "\u0006U`\u009f\u0090²h^\u0010r\u009eNÝOÉ\u0084\u000f\u008fã\u007fMc\u0004¹#\u0085\u0019ÒD<Úó(ßÛ\u001c\u009cú\u001cÍÈ\u008a\u009bk|¶[QHü\u0000YñGìÏM\u0095\u009aõ³çç!Tfn\u001b6\u0011º\u001ea(#6c\u0098[\u009fãÓº4×ù\u007fÙ\u001dÀ\n±LÂQc\u0096\u008f¥D\u0006F\u009cÜ\u0017¡l¯\u0098\u0019ÿsfm";
      int var8 = "\u0006U`\u009f\u0090²h^\u0010r\u009eNÝOÉ\u0084\u000f\u008fã\u007fMc\u0004¹#\u0085\u0019ÒD<Úó(ßÛ\u001c\u009cú\u001cÍÈ\u008a\u009bk|¶[QHü\u0000YñGìÏM\u0095\u009aõ³çç!Tfn\u001b6\u0011º\u001ea(#6c\u0098[\u009fãÓº4×ù\u007fÙ\u001dÀ\n±LÂQc\u0096\u008f¥D\u0006F\u009cÜ\u0017¡l¯\u0098\u0019ÿsfm"
         .length();
      char var5 = ' ';
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new String[3];
            return;
         }

         var5 = var6.charAt(var4);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 25012;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_ABBC37", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_ABBC37" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 47;
               case 1 -> 24;
               case 2 -> 3;
               case 3 -> 17;
               case 4 -> 20;
               case 5 -> 42;
               case 6 -> 37;
               case 7 -> 62;
               case 8 -> 49;
               case 9 -> 28;
               case 10 -> 16;
               case 11 -> 5;
               case 12 -> 57;
               case 13 -> 23;
               case 14 -> 7;
               case 15 -> 38;
               case 16 -> 55;
               case 17 -> 15;
               case 18 -> 2;
               case 19 -> 4;
               case 20 -> 39;
               case 21 -> 51;
               case 22 -> 32;
               case 23 -> 50;
               case 24 -> 14;
               case 25 -> 1;
               case 26 -> 21;
               case 27 -> 44;
               case 28 -> 25;
               case 29 -> 35;
               case 30 -> 26;
               case 31 -> 13;
               case 32 -> 60;
               case 33 -> 54;
               case 34 -> 27;
               case 35 -> 12;
               case 36 -> 33;
               case 37 -> 22;
               case 38 -> 31;
               case 39 -> 34;
               case 40 -> 8;
               case 41 -> 30;
               case 42 -> 11;
               case 43 -> 46;
               case 44 -> 36;
               case 45 -> 61;
               case 46 -> 52;
               case 47 -> 9;
               case 48 -> 45;
               case 49 -> 10;
               case 50 -> 58;
               case 51 -> 40;
               case 52 -> 18;
               case 53 -> 29;
               case 54 -> 43;
               case 55 -> 6;
               case 56 -> 56;
               case 57 -> 48;
               case 58 -> 59;
               case 59 -> 53;
               case 60 -> 41;
               case 61 -> 0;
               case 62 -> 63;
               default -> 19;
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
      e[0] = "q\u001a]m{mz\u0015L\"\u0006ui\u0012Ek";
      e[1] = "mKR;>8\u0018kY4/wesJ3&>\r";
      e[2] = "5l;\\!d+d!\u0013Cx,y";
      e[3] = "\u0005cPdz`\u001bkJ+2`\u0001aRl;{ART`0|\fcR`";
      e[4] = boolean.class;
      f[4] = "java/lang/Boolean";
      e[5] = "}]K]wGaGI\u0001mSqD\u0002\u0010i[wAX]l_bC\u0002Ե";
      e[6] = "^,u6\u001c\"B6wj\u00066R5<{\u0001%Tpgl\u0007;BpD}\u001c$X1|";
      e[7] = "%Z]\u000b<\\;RGDS[=ZR\u0019";
      e[8] = " Q_z8}UqTu)24\u007f_~-h@";
      e[9] = "\f*\u001ct\u0004@\u0007%\r;iD\u000799p[Y\u0003%\tp";
      e[10] = "G\u0000P\u0011\u0010\u0006Y\bJ^}\u001cA\rC\u0013J\u001aB\u000f";
      e[11] = "/\u0006\u000bMf/3\u001c\t\u0011|;#\u001fB\u0000x3%\u001a\u0018M}70\u0018Bğ";
      e[12] = void.class;
      f[12] = "java/lang/Void";
      e[13] = "GVi\u0003}bLYxL\u001clGR|\u0016";
      e[14] = "P@\u0019\u0019\\&[O\bV!>HH\u0001\u001f0?SM\u000b\u001d\u0000";
      e[15] = "\u001bpkKPk\u0007ji\u0017J\u007f\u0017i\"\u0006Nw\u0011lxKKs\u0004n\"Ɍ";
      e[16] = "q\u0015DRjXo\u001d^\u001d\rY~\u0006SG+_";
      e[17] = "\u001c\u0016\u001e\u007f\u001c\u0013\u001c\u0016\t#\u0010\u001c\u0006]\t=\u0010\t\u0001,[d@";
      e[18] = "<\u0005Btt\u000b\"\u0001W\u0004w\u00158\u0006R\u0004l\u000f0\u0017Vbr\u000b%g\\on\u001d%\u0015\u0013d1m";
      e[19] = "\u007fCoN\u001a\t?\u0000kJuȦC\u00186\u001e\u0005\u001b%\u00062\u000bu";
      e[20] = "ogJV\u0015vfi\u0017R|f;|\u0012\u0017\u0011]8\u0019O\b\ff-'J\nAgV\"I\u0017\u000ec/r\u0011YD\u001c";
      e[21] = "fRJ_4b4O\\X[d0pPC:~8+L[7h/MR_\"\u0018";
      e[22] = "t0TBh\u0007}>\tF\u0001\u0004!\"kLf\u0001q0\u0000\u001ch\u001f#NPA\u007f\u001f27\u0000\u00191UM";
      e[23] = "^2)\u000ekr]2{V\tr7(u[ykQ6qN\t";
      e[24] = "K\\\u001a7P2\u000b\u001f\u001e3?¾w^_4\u00001\u001dWQi\u0004";
      e[25] = "\t\u0016~\u001b\u001eZ\u0001\u0011a\u0003s\u0001\u000e\u0006ygB\u0000\u000fJ{\f\u0012\u000e\u0011\u0018\u0005";
      e[26] = "?\u0014R\u0007\f[f\u001bZ\u0016}\u001a\u0003\u0019Z\u001a\rNe\u0007^\u000f}Va\u0015H\u000e\u001bHe\u00008";
      e[27] = "RO\u0011x\u0018\u001b\u0012QQicJ\u0014iN}\u001f#Q\u0011\u0016h\u001cH\u001eA\u0015|c\u001a\u0011\u0012\u0010o\t\u0013\u001fO\u0014\u0006";
      e[28] = "\u0005[%%#\\WF3\"LOLZ.% &T@/34@JD:C}_RD,9/BDCC";
      e[29] = "3-7\u0007UZsn3\u0003:Y\u000f}5^\u0005ZbvnG_0d/i\u0004P]otp^:";
      e[30] = "\\MV)csBICYaxDKS2v\u0015\u0002W^ivhYM\u00029\u001b+DK\n4fp^\u0017ZY{wP_B?esE/";
      e[31] = "kcWc\u00022+ SgmԲW8\u000e3\u001d 1&\n&mck&\u001e \u001433hT_";
      e[32] = "\u001frJ\u007f-i\u0016|\u0017{DbZa\u000f)8d\\\f\u001f ?\u007fK1\u0017' g&";
      e[33] = "q-<o.tx#akGw$?J4#\u001ewk<:##4ih(G%t-q/>u,c;P";
      e[34] = "rhEI.}ry\u001d\u0013AŬMtB\u00181=+jF\rA%/xP\f';+m ";
      e[35] = "6\u0012c\u001eu}>\u0015|\u0006\u0018 5\t^\u000fh<\\I$\u001cj?%\u0019|R @";
      e[36] = "$'ATo.-)\u001cP\u0006/y4\u0017\u0011\u0006tv0C\ti'v7\u0015k";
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
               var12 = b(982775584518171L, 0L);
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
               var23 = b(982775584518171L, 0L);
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
               var23 = b(982775584518171L, 0L);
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
         if (var8 != 207 && var8 != 't' && var8 != 248 && var8 != 'R') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 214) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'e') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 207) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 't') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 248) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_ABBC37" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
