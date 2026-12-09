package org.rusherhack.mixin.util;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_1044;
import net.minecraft.class_1047;
import net.minecraft.class_1060;
import net.minecraft.class_10799;
import net.minecraft.class_12249;
import net.minecraft.class_1921;
import net.minecraft.class_2583;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4588;
import net.minecraft.class_11767.class_12238;
import net.minecraft.class_327.class_6415;
import org.joml.Matrix4f;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class Mixin_FD8F4E implements class_12238 {
   private final float ĸ;
   private final class_2583 α;
   private static final class_1921 ц = class_12249.method_76028(Mixin_FD8F4E.Ε);
   private static final class_1921 ɍ = class_12249.method_76022(Mixin_FD8F4E.Ε);
   private final float Ж;
   private static final class_2960 Ε = class_1047.method_4539();
   private final float Ɋ;
   private static final class_1921 ʨ = class_12249.method_76026(Ε);
   private static int Ŧ;
   private static final long a = C_D10D50.a(-1368222593209438414L, -508501946974209511L, MethodHandles.lookup().lookupClass()).a(74107704097358L);
   private static final Object[] b = new Object[46];
   private static final String[] c = new String[46];

   public RenderPipeline method_73400() {
      long var1 = a ^ 6768024076209L;
      long var10000 = -2393551668383581661L;
      return class_10799.field_61741;
   }

   public Mixin_FD8F4E(float param1, float param2, float param3, class_2583 param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/mixin/util/Mixin_FD8F4E.a J
      // 03: ldc2_w 124159596506064
      // 06: lxor
      // 07: lstore 5
      // 09: aload 0
      // 0a: aload 4
      // 0c: astore 0
      // 0d: astore 4
      // 0f: ldc2_w 5380457493254421432
      // 12: lload 5
      // 14: pop2
      // 15: pop2
      // 16: invokestatic org/rusherhack/mixin/util/Mixin_FD8F4E.Մ ()I
      // 19: aload 0
      // 1a: aload 4
      // 1c: dup_x1
      // 1d: fload 3
      // 1e: fload 2
      // 1f: aload 4
      // 21: dup_x1
      // 22: fload 1
      // 23: aload 4
      // 25: invokespecial java/lang/Object.<init> ()V
      // 28: putfield org/rusherhack/mixin/util/Mixin_FD8F4E.Ж F
      // 2b: putfield org/rusherhack/mixin/util/Mixin_FD8F4E.ĸ F
      // 2e: putfield org/rusherhack/mixin/util/Mixin_FD8F4E.Ɋ F
      // 31: putfield org/rusherhack/mixin/util/Mixin_FD8F4E.α Lnet/minecraft/class_2583;
      // 34: istore 7
      // 36: iload 7
      // 38: ifeq 76
      // 3b: ldc2_w 5378778089130703488
      // 3e: lload 5
      // 40: pop2
      // 41: pop2
      // 42: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 45: ifeq 6b
      // 48: goto 59
      // 4b: ldc2_w 5380250108210951513
      // 4e: lload 5
      // 50: pop2
      // 51: pop2
      // 52: checkcast java/lang/MatchException
      // 55: invokestatic org/rusherhack/mixin/util/Mixin_FD8F4E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 58: athrow
      // 59: bipush 0
      // 5a: goto 6c
      // 5d: ldc2_w 5380250108210951513
      // 60: lload 5
      // 62: pop2
      // 63: pop2
      // 64: checkcast java/lang/MatchException
      // 67: invokestatic org/rusherhack/mixin/util/Mixin_FD8F4E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 6a: athrow
      // 6b: bipush 1
      // 6c: ldc2_w 5379970439352245358
      // 6f: lload 5
      // 71: pop2
      // 72: pop2
      // 73: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 76: return
   }

   public class_2583 comp_3317() {
      long var1 = a ^ 51478667130478L;
      long var10001 = -7559059132564841317L;
      return this.α;
   }

   static {
      long var0 = a ^ 14657392924048L;
      a();
      long var10001 = -5410576134662445181L;
      var10001 = -5410183285654463745L;
      long var10002 = -5412113256130638199L;
      var10001 = -5411067201888155113L;
      ȷ(89);
      long var10000 = -5410183285654463745L;
      var10001 = -5410053122275519161L;
      var10000 = -5410183285654463745L;
      var10001 = -5412002742442882851L;
   }

   public float method_71831() {
      long var1 = a ^ 86447254295398L;
      long var10002 = 3608389581296002633L;
      var10002 = 3608094365368108912L;
      return this.Ж + this.Ɋ;
   }

   public float method_71832() {
      long var1 = a ^ 25790959015579L;
      long var10001 = 4030019715717088964L;
      return this.ĸ + 9.0F;
   }

   public float method_71830() {
      long var1 = a ^ 20328952651128L;
      long var10001 = 4327542103972269351L;
      return this.ĸ;
   }

   public void method_73403(Matrix4f var1, class_4588 var2, int var3, boolean var4) {
   }

   public GpuTextureView comp_4629() {
      long var1 = a ^ 115678300788046L;
      long var10000 = -5461546417899069694L;
      class_310 var3 = class_310.method_1551();
      long var10001 = -5461701014624118725L;
      class_1060 var4 = var3.method_1531();
      var10001 = -5461372564473685471L;
      long var10002 = -5459488701634289978L;
      class_1044 var5 = var4.method_4619(Ε);
      var10001 = -5461480043022662182L;
      return var5.method_71659();
   }

   public float method_71829() {
      long var1 = a ^ 107316507690326L;
      long var10001 = -6619240105310818183L;
      return this.Ж;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public class_1921 method_73401(class_6415 var1) {
      long var2 = a ^ 99955557451730L;
      class_6415 var6 = var1;

      label33: {
         label37: {
            try {
               long var10000 = -6438125306057762117L;
               long var10002 = -6437274982328960647L;
               switch (Mixin_CE70F8.X[var6.ordinal()]) {
                  case 1:
                     break;
                  case 2:
                     break label33;
                  case 3:
                     break label37;
                  default:
                     throw new MatchException(null, null);
               }
            } catch (MatchException var5) {
               long var10001 = -6437800064953853605L;
               throw a(var5);
            }

            long var9 = -6438357666194655217L;
            class_1921 var10 = ɍ;

            try {
               while (false) {
               }

               return var10;
            } catch (MatchException var4) {
               long var11 = -6437800064953853605L;
               throw a(var4);
            }
         }

         long var7 = -6437460080595849562L;
         return ʨ;
      }

      long var8 = -6436820230987600013L;
      return ц;
   }

   public static void ȷ(int var0) {
      Ŧ = var0;
   }

   public static int Ԅ() {
      return Ŧ;
   }

   public static int Մ() {
      int var0 = Ԅ();

      try {
         return var0 == 0 ? 35 : 0;
      } catch (MatchException var1) {
         throw a(var1);
      }
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      } else {
         Object var5 = b[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 61;
               case 1 -> 59;
               case 2 -> 23;
               case 3 -> 7;
               case 4 -> 50;
               case 5 -> 22;
               case 6 -> 56;
               case 7 -> 47;
               case 8 -> 58;
               case 9 -> 44;
               case 10 -> 32;
               case 11 -> 8;
               case 12 -> 20;
               case 13 -> 53;
               case 14 -> 15;
               case 15 -> 28;
               case 16 -> 10;
               case 17 -> 19;
               case 18 -> 24;
               case 19 -> 39;
               case 20 -> 42;
               case 21 -> 30;
               case 22 -> 57;
               case 23 -> 36;
               case 24 -> 49;
               case 25 -> 11;
               case 26 -> 26;
               case 27 -> 55;
               case 28 -> 29;
               case 29 -> 27;
               case 30 -> 51;
               case 31 -> 62;
               case 32 -> 54;
               case 33 -> 14;
               case 34 -> 4;
               case 35 -> 31;
               case 36 -> 63;
               case 37 -> 43;
               case 38 -> 9;
               case 39 -> 48;
               case 40 -> 3;
               case 41 -> 40;
               case 42 -> 52;
               case 43 -> 21;
               case 44 -> 60;
               case 45 -> 16;
               case 46 -> 12;
               case 47 -> 13;
               case 48 -> 5;
               case 49 -> 46;
               case 50 -> 35;
               case 51 -> 17;
               case 52 -> 2;
               case 53 -> 38;
               case 54 -> 33;
               case 55 -> 37;
               case 56 -> 18;
               case 57 -> 6;
               case 58 -> 34;
               case 59 -> 41;
               case 60 -> 45;
               case 61 -> 0;
               case 62 -> 1;
               default -> 25;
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

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      b[0] = "B6|b:WB6k>6XX}k 6M_\f9|`\u0007\u0015";
      b[1] = "Dl-\u0007\u000b8Mb.NH5Kb:LU3\ts)Y\u0003;Nm%\u000742Ig%[6>Wf,@\b2";
      b[2] = "7o\u0000kK\"7o\u00177G--$\u0017)G8*UEu\u0010{";
      b[3] = "8sg( m8spt,b\"8pj,w%I!?{4";
      b[4] = "q3=\u0010\u0011\u001dq3*L\u001d\u0012kx*R\u001d\u0007l\tx\u000eH@";
      b[5] = "g=K wP{'I|mDk$\u0002cl]a!\u0002{qLdaȳ";
      b[6] = ":\u0002 \u000fQ6:\u00027S]9 I7M],'8g\u0010\f";
      b[7] = "u3Efk\u0014|=F/(\u0019z=R-5\u001f8(M0r\u000ed9[fA\u000bc\bM0r\u000ed9~!c\f";
      b[8] = float.class;
      c[8] = "java/lang/Float";
      b[9] = "_KTExe_KC\u0019tjE\u0000C\u0007t\u007fBq\u0012^-?";
      b[10] = "\u0012[1\u0017.b\u000eA3K4v\u001eBxZ3e\u0018\u0007%\\(c\u0014G1\u0017\u000fr\t]?W;";
      b[11] = boolean.class;
      c[11] = "java/lang/Boolean";
      b[12] = int.class;
      c[12] = "java/lang/Integer";
      b[13] = "fu\\x\r5mzM7n8xwB\\[:id^pL7";
      b[14] = void.class;
      c[14] = "java/lang/Void";
      b[15] = "~N-*\u0002|~N:v\u000esd\u0005:h\u000efcth6]!)";
      b[16] = "\u0019\u0019v\u0001\u0018s\u0019\u0019a]\u0014|\u0003RaC\u0014i\u0004#3\u0016G+";
      b[17] = "N\u0014\u0016`U\u001aN\u0014\u0001<Y\u0015T_\u0001\"Y\u0000S.S~\fD";
      b[18] = "iD9\u000e^Lu^;RDXe]pMEAoXpUXPj\u0018Ϣ";
      b[19] = "j\u000e";
      b[20] = "8d]C\u001aT8dJ\u001f\u0016[\"/J\u0001\u0016N%^\u001a_@\u00195mH\u001e\u0004b`5\u0018X";
      b[21] = "g8E4O8l7T{.6g<P!";
      b[22] = "8\u0014i{%gzK>\u007fEį\u0004\u0012%/$ou\u0010:d}";
      b[23] = "\u0005\u0001'\\\u0001(G^pXaϩ9\u0004s\rY*R\u0003*\u000eP";
      b[24] = "8\\GS(f?M\u0010\u0003Aԅ\u0006\u0012\u001aT8y}\u0017\u001cR3\u0004";
      b[25] = "~0<z\"\u0014%r$,Y+\u0015\"%pc\u0018y/>$d";
      b[26] = "!3\u0015P!S$1\r@H\u000bu0\bI$9$rQ\u001fHT#<\u0017K\"\u0001tu\f.sU}=\u0013V\"\u0004!\"h";
      b[27] = "vOY\u001cJ&4\u0010\u000e\u0018*рJI\u0015HK.;K\n\u0003\u0012";
      b[28] = "\u007f\u0016TIFo=I\u0003M&ɒCG\u0004WW*&]\u001a\u001dK";
      b[29] = "\u000ei\f\u00159E\u0001v\u0019_IZ\nm\u0014\u0002%hX/L_s?]*\u0004\u001a,U\b}M\u0001IU\u0006`\u0005X,O\u0018*\u0019e";
      b[30] = "}\u0016^z:zr\tK0Jey\u0012Fm&W+P\u001e0t\u0000.UVu/j{\u0002\u001fnJju\u001fW7/pkUK\n";
      b[31] = "\u007f_\u0014\u0001UH=\u0000C\u00055ɲCYXUT@2[G\u001e\r";
      b[32] = "ni ?E\u001d,6w;%ϸRh* Z\u00008=}iA";
      b[33] = "\u00017d=-\u000eCh39MԺ=<,.5\u001cGi30/v";
      b[34] = "0N=\u0000`\u000b?Q(J\u0010\u00144J%\u0017|&f\b}J qc\r5\u000fu\u001b6Z|\u0014\u0010\u001b8G4Mu\u0001&\r(p";
      b[35] = "HIp|\u000f.\n\u0016'xo˶t\u0018 b\u001ek\u0011\u0002>(\u0002";
      b[36] = "}j?q\"5?5huB$A`4!\"t/aw|=Mpk1~{#q(laB";
      b[37] = "7m\u007fbI\bn,\u007fm3\u0004fl/a_62-t?3Xtm1o\u000e]vu!\u0006";
      b[38] = "\u0007D$q%*V\u0015xn^7Q\u0003!g2\u0005\u0003F\u007f=oR\u0000\u000e/`f<ED;q^";
      b[39] = "v%Cv6L/dCyL@'$\u0013u rseN+L\u00197h\u0017h%@vh\u0018\u0012";
      b[40] = "Hx,\u000e\u0019rOi{^pǴv6q\t\tm\r3w\u000f\u0002\u0010Grw\u0007\u0013p\fud_p";
      b[41] = "4|kbf\u0019,fq_vA;xx\b&\u0019i -_b\u001f2{dngJ+";
      b[42] = "\u0013kB\u001f?fQ4\u0015\u001b_ѐ/:\u0012\u0001.#J \fK2";
      b[43] = "W|!B\u001eYS\u007f,Iq^P{\"N\u001dl\u0001:y\u0018q\u0001\u0006w=L\u001bTQ>&)";
      b[44] = "\u0016\u0013f\u0003\u0001\u0010TL1\u0007aɗ*\u0018.\u0010\u0019\u0002PM1\u000e\u0003h\u001bS6\b\u0002\bPT%Pa";
      b[45] = "v\u000bK\u0006PC\"\u0004\r\u0006)U`\u0019\u0011\u0011@V\u001aE\t\u000bQX`\u0010\u0016\u0015K2";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4]);
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     b[var4] = var13;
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
               var12 = b(1497226601809406L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = c[var4];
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
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(1497226601809406L, 0L);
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
                     b[var4] = var19;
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
               var23 = b(1497226601809406L, 0L);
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
         if (var8 != 231 && var8 != 'g' && var8 != 226 && var8 != 'U') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'a') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'W') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 231) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'g') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 226) {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/mixin/util/Mixin_FD8F4E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
