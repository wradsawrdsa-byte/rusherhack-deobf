package org.rusherhack.client.impl;

import java.io.IOException;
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
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.local.LocalAccess;

public final class C_554476 extends C_8509E6 {
   private final IGraphic ц;
   private static final long a = C_D10D50.a(-5512389546473095722L, 6397367188421739655L, MethodHandles.lookup().lookupClass()).a(177584014726949L);
   private static final String c;
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final Object[] k = new Object[25];
   private static final String[] l = new String[25];

   public C_554476(C_F69EEA var1, C_F69EEA var2) {
      long var3 = a ^ 71171000285334L;
      this.Ζ = var1;
      super(var2);

      C_554476 var9;
      label13: {
         try {
            long var10003 = -4970140520008176787L;
            String var10002 = BlockReference.$(c);
            int var10 = a<"q">(4007, 7307272198087659849L ^ var3);
            boolean var10005 = true;
            int var10004 = a<"q">(3866, 8824680505675174389L ^ var3);
            boolean var10006 = true;
            var7 = new VectorGraphic(var10002, var10, var10004);
         } catch (IOException var5) {
            var7 = null;
            var9 = this;
            break label13;
         }

         var9 = this;
      }

      var9.ц = var7;
   }

   @Override
   public void render(RenderContext param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_554476.a J
      // 03: ldc2_w 83683409767110
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w -6244744058090681731
      // 0c: lload 6
      // 0e: invokedynamic I (JJ)[I bsm=org/rusherhack/client/impl/C_554476.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 8
      // 15: aload 0
      // 16: aload 1
      // 17: astore 0
      // 18: astore 1
      // 19: aload 1
      // 1a: aload 8
      // 1c: ifnull 49
      // 1f: ldc2_w -6244423356305524197
      // 22: lload 6
      // 24: invokedynamic Ä (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/graphic/IGraphic; bsm=org/rusherhack/client/impl/C_554476.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: ifnull 80
      // 2c: goto 3a
      // 2f: ldc2_w -6244285109205008449
      // 32: lload 6
      // 34: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_554476.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 1
      // 3b: goto 49
      // 3e: ldc2_w -6244285109205008449
      // 41: lload 6
      // 43: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_554476.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: athrow
      // 49: dup
      // 4a: ldc2_w -6246241378702371874
      // 4d: lload 6
      // 4f: invokedynamic Ø (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_554476.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: ldc2_w 3.0
      // 57: dsub
      // 58: dstore 9
      // 5a: ldc2_w -6244504688718397945
      // 5d: lload 6
      // 5f: invokedynamic Ø (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer2D; bsm=org/rusherhack/client/impl/C_554476.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: aload 1
      // 65: ldc2_w -6244423356305524197
      // 68: lload 6
      // 6a: invokedynamic Ä (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/graphic/IGraphic; bsm=org/rusherhack/client/impl/C_554476.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: ldc2_w 1.5
      // 72: dup2
      // 73: dload 9
      // 75: dup2
      // 76: ldc2_w -6244527320715473732
      // 79: lload 6
      // 7b: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;DDDDJJ)V bsm=org/rusherhack/client/impl/C_554476.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: return
   }

   @Override
   public void ц() {
      long var1 = a ^ 48771692901146L;
      long var10001 = 3497360274308542051L;
      var10001 = 3498156332422145383L;
      this.Ζ.ΰ();
   }

   @Override
   public double getWidth() {
      long var1 = a ^ 125590646781738L;
      long var10001 = 8411838628624567858L;
      return this.getHeight();
   }

   @Override
   public double getHeight() {
      long var1 = a ^ 119258990232256L;
      long var10001 = -4515266543384393930L;
      IFontRenderer var10000 = this.getFontRenderer();
      var10001 = -4517014524369610680L;
      return var10000.getFontHeight() + 2.0;
   }

   static {
      b();
      long var11 = a ^ 60827992655240L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var15 = var13.doFinal("ýI\b±!Èö\u0081÷=ÝåÖS\u008a\u001fýc7°ÿ\u007f?õÕõb\u0092c.à\u0092".getBytes("ISO-8859-1"));
      String var19 = a(var15).intern();
      int var10001 = -1;
      c = var19;
      g = new HashMap(13);
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "\u00021I02^Q\u0083.\u009aÖB¯ÁÈ´";
      int var5 = "\u00021I02^Q\u0083.\u009aÖB¯ÁÈ´".length();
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
         byte var22 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      e = var6;
      f = new Integer[2];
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 26093;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_554476", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         f[var3] = var15;
      }

      return f[var3];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_554476" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      } else {
         Object var5 = k[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 52;
               case 1 -> 30;
               case 2 -> 63;
               case 3 -> 5;
               case 4 -> 9;
               case 5 -> 22;
               case 6 -> 45;
               case 7 -> 3;
               case 8 -> 35;
               case 9 -> 8;
               case 10 -> 34;
               case 11 -> 26;
               case 12 -> 41;
               case 13 -> 55;
               case 14 -> 57;
               case 15 -> 54;
               case 16 -> 7;
               case 17 -> 60;
               case 18 -> 36;
               case 19 -> 18;
               case 20 -> 20;
               case 21 -> 62;
               case 22 -> 4;
               case 23 -> 39;
               case 24 -> 53;
               case 25 -> 21;
               case 26 -> 38;
               case 27 -> 33;
               case 28 -> 58;
               case 29 -> 11;
               case 30 -> 44;
               case 31 -> 15;
               case 32 -> 48;
               case 33 -> 16;
               case 34 -> 25;
               case 35 -> 43;
               case 36 -> 17;
               case 37 -> 1;
               case 38 -> 13;
               case 39 -> 61;
               case 40 -> 46;
               case 41 -> 59;
               case 42 -> 56;
               case 43 -> 37;
               case 44 -> 40;
               case 45 -> 23;
               case 46 -> 2;
               case 47 -> 47;
               case 48 -> 42;
               case 49 -> 24;
               case 50 -> 32;
               case 51 -> 27;
               case 52 -> 0;
               case 53 -> 10;
               case 54 -> 29;
               case 55 -> 14;
               case 56 -> 6;
               case 57 -> 19;
               case 58 -> 12;
               case 59 -> 50;
               case 60 -> 28;
               case 61 -> 31;
               case 62 -> 51;
               default -> 49;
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

            l[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      k[0] = "\nYo\u0019VX\u0016CmELL\u0006@&THD\u0000E|\u0019M@\u0015G&Ա";
      k[1] = double.class;
      l[1] = "java/lang/Double";
      k[2] = "`CB`}p|Y@<gdlZ\u000b-clj_Q`fh\u007f]\u000bˀ";
      k[3] = void.class;
      l[3] = "java/lang/Void";
      k[4] = "\\\u001b!\t;]@\u0001#U!IP\u0002hD%AV\u00072\t EC\u0005hÔ";
      k[5] = "YB^n\u001d6EX\\2\u0007\"U[\u0017#\u0003*S^Mn\u000e3_\u001eK%\u0001'SB\u0017&\u0000-B\u001ep\u0006\u0000-Bb\\.\u000b&DUK";
      k[6] = "\u0012`V3cV\u000ezToyB\u001ey\u001f~}J\u0018|E3pS\u0014<Cx\u007fG\u0018`\u001fzcB\rzX~?j:`PmyJ\u001e";
      k[7] = "\u001c+\u0004q\u0005=\u00001\u0006-\u001f)\u00102M<\u001b!\u00167\u0017q\u00168\u001aw\u0011:\u0019,\u0016+M\u0016%-\u001d=\u0006-\u0012:A\u001d";
      k[8] = "\fR\u0010<G>\fR\u0007`K1\u0016\u0019\u0007~K$\u0011hU'\u001b";
      k[9] = "Kw~\u001c\u0011JWm|@\u000b^Gn7Q\u000fVAkm\u001c\nRTi7њ";
      k[10] = "n0";
      k[11] = ".%/6nA2?-jtU\"<f{p]$9<6}D(y.}}@4%-6\u007f[,:)vx\u001a %/6^X.4#JyR$%-v\u007fQ";
      k[12] = "\nqxB'h\u0001~i\rZp\u0012y`D";
      k[13] = "``3\f*6ko\"CK8`d&\u0019";
      k[14] = "S69\u0013N9\u0010lwv_5\u001e\u0015$\u0017_8\u001eUpFMd\u000f*\"\u001b^9b";
      k[15] = "\"+,G{7\"-?\u001d\n>t:\u0012\u001al-C+:\u0011g+t<\\Fl/ \u007f6\u0006x0gF";
      k[16] = "mOIXuL.\u0015\u0007=х-`\u0012\u0006F:Wd\u0012^_";
      k[17] = "=Cepq@=Ev*\u0000IkRO'fJkTx0\u0000\u001bg@z2j\\6S,J";
      k[18] = "\u00107\r\u001d~.SmCxiO\u001c0AFcuH(ME\u0000rEhC\u001b:&]d@x";
      k[19] = "o\u0002\u0016\u001b{$9\f\u0019\b\u0017ϬVU@\u0005g7&^\u0002\u001c}T";
      k[20] = "d%r\u0014\u001cz$1mS%\u007f2?BJCl\u001f.mBEl_z<P\u0019} (aCD\u0010";
      k[21] = "]V\u0001\u0004\u0000l^T\u0007M<pc\u0014\u001b[\u0000dXHQCW\u0014";
      k[22] = "\u001c\u001c\u0014(k][M\u0007~\u0013[[\u0014\u0005\bi^Y\u001d\u001b,IZJ\u0001\u0013!|SL}Fy,L\u0010\u0007BytU!DJ:/Z^\u0016\u0017)r7\u0018M\u0007{~HJ\u0010\u0014&\u0013\u000e\u0011\u0000F*l\\L\u0013\u001bG*\u0007\\A\u00178xZO\u001cz}#VQ\u001e\nvaOK}";
      k[23] = "\u000b9'}j>B>b&\tk;cfnoy^6#mxG\u000b/ky7\"^jhn\t";
      k[24] = "ua9ki'6;w\u000eΉF}o/q{6+a b";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4]);
            k[var4] = var5;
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               k[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     k[var4] = var13;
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
               var12 = f(981627838597609L, 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = l[var4];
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
               k[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(981627838597609L, 0L);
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
                     k[var4] = var19;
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
               var23 = f(981627838597609L, 0L);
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
         if (var8 != 196 && var8 != 'z' && var8 != 'k' && var8 != 'J') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 216) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'I') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 196) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'z') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'k') {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_554476" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
