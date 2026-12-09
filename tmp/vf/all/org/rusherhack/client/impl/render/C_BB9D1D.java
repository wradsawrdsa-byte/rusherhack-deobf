package org.rusherhack.client.impl.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.function.BiFunction;
import net.minecraft.class_151;
import net.minecraft.class_1921;
import net.minecraft.class_2960;
import net.minecraft.class_4588;
import net.minecraft.class_4618;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class C_BB9D1D extends class_4618 {
   private final HashMap<class_1921, class_1921> Ņ = new HashMap<>();
   private final BiFunction<class_2960, Boolean, class_1921> ƪ;
   private static final long a = C_D10D50.a(-6070674003805648777L, 3631882766201725573L, MethodHandles.lookup().lookupClass()).a(199333762514535L);
   private static final Object[] b = new Object[51];
   private static final String[] c = new String[51];

   public C_BB9D1D() {
      long var1 = a ^ 9673462822600L;
      long var10001 = -5170810529169654534L;
      this(C_C0A43F.ɑ);
   }

   private class_1921 Ҁ(class_1921 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/render/C_BB9D1D.a J
      // 003: ldc2_w 136803832970833
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 3505645907986177064
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/render/C_A57604.Ԑ ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w 3504146091402341730
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/render/C_BB9D1D.Ņ Ljava/util/HashMap;
      // 021: aload 0
      // 022: ldc2_w 3505936738452163725
      // 025: lload 2
      // 026: pop2
      // 027: pop2
      // 028: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 02b: checkcast net/minecraft/class_1921
      // 02e: dup
      // 02f: astore 5
      // 031: aload 4
      // 033: ifnull 05a
      // 036: ifnull 059
      // 039: goto 049
      // 03c: ldc2_w 3505319591513349631
      // 03f: lload 2
      // 040: pop2
      // 041: pop2
      // 042: checkcast net/minecraft/class_151
      // 045: invokestatic org/rusherhack/client/impl/render/C_BB9D1D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 048: athrow
      // 049: aload 5
      // 04b: areturn
      // 04c: ldc2_w 3505319591513349631
      // 04f: lload 2
      // 050: pop2
      // 051: pop2
      // 052: checkcast net/minecraft/class_151
      // 055: invokestatic org/rusherhack/client/impl/render/C_BB9D1D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 058: athrow
      // 059: aload 0
      // 05a: aload 4
      // 05c: ifnull 0a0
      // 05f: ldc2_w 3505904074345861262
      // 062: lload 2
      // 063: pop2
      // 064: pop2
      // 065: invokevirtual net/minecraft/class_1921.method_24295 ()Z
      // 068: ifeq 08c
      // 06b: goto 07b
      // 06e: ldc2_w 3505319591513349631
      // 071: lload 2
      // 072: pop2
      // 073: pop2
      // 074: checkcast net/minecraft/class_151
      // 077: invokestatic org/rusherhack/client/impl/render/C_BB9D1D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07a: athrow
      // 07b: aload 0
      // 07c: goto 0a3
      // 07f: ldc2_w 3505319591513349631
      // 082: lload 2
      // 083: pop2
      // 084: pop2
      // 085: checkcast net/minecraft/class_151
      // 088: invokestatic org/rusherhack/client/impl/render/C_BB9D1D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08b: athrow
      // 08c: aload 0
      // 08d: ldc2_w 3505352119947353286
      // 090: lload 2
      // 091: pop2
      // 092: pop2
      // 093: invokevirtual net/minecraft/class_1921.method_23289 ()Ljava/util/Optional;
      // 096: aload 0
      // 097: ldc2_w 3507089686484964827
      // 09a: lload 2
      // 09b: pop2
      // 09c: pop2
      // 09d: invokevirtual java/util/Optional.orElse (Ljava/lang/Object;)Ljava/lang/Object;
      // 0a0: checkcast net/minecraft/class_1921
      // 0a3: astore 6
      // 0a5: aload 6
      // 0a7: checkcast org/rusherhack/client/api/accessors/render/IMixinRenderType
      // 0aa: ldc2_w 3504152742992243246
      // 0ad: lload 2
      // 0ae: pop2
      // 0af: pop2
      // 0b0: invokeinterface org/rusherhack/client/api/accessors/render/IMixinRenderType.getRenderSetup ()Lnet/minecraft/class_12247; 1
      // 0b5: ldc2_w 3504968363150694818
      // 0b8: lload 2
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: getfield net/minecraft/class_12247.field_63987 Ljava/util/Map;
      // 0be: ldc2_w 3505073335089697142
      // 0c1: lload 2
      // 0c2: pop2
      // 0c3: pop2
      // 0c4: invokeinterface java/util/Map.values ()Ljava/util/Collection; 1
      // 0c9: ldc2_w 3505271829091386339
      // 0cc: lload 2
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: invokeinterface java/util/Collection.stream ()Ljava/util/stream/Stream; 1
      // 0d4: ldc2_w 3506990195340443118
      // 0d7: lload 2
      // 0d8: pop2
      // 0d9: pop2
      // 0da: invokeinterface java/util/stream/Stream.findFirst ()Ljava/util/Optional; 1
      // 0df: aload 1
      // 0e0: aload 6
      // 0e2: invokedynamic apply (Lorg/rusherhack/client/impl/render/C_BB9D1D;Lnet/minecraft/class_1921;)Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, org/rusherhack/client/impl/render/C_BB9D1D.lambda$getOutlineRenderType$0 (Lnet/minecraft/class_1921;Lnet/minecraft/class_12247$class_12338;)Lnet/minecraft/class_1921;, (Lnet/minecraft/class_12247$class_12338;)Lnet/minecraft/class_1921; ]
      // 0e7: ldc2_w 3505702670412198412
      // 0ea: lload 2
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: checkcast java/util/function/Function
      // 0f0: invokevirtual java/util/Optional.map (Ljava/util/function/Function;)Ljava/util/Optional;
      // 0f3: dup
      // 0f4: astore 6
      // 0f6: aload 4
      // 0f8: ifnull 132
      // 0fb: ldc2_w 3506653815494421808
      // 0fe: lload 2
      // 0ff: pop2
      // 100: pop2
      // 101: invokevirtual java/util/Optional.isPresent ()Z
      // 104: ifeq 150
      // 107: goto 117
      // 10a: ldc2_w 3505319591513349631
      // 10d: lload 2
      // 10e: pop2
      // 10f: pop2
      // 110: checkcast net/minecraft/class_151
      // 113: invokestatic org/rusherhack/client/impl/render/C_BB9D1D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 116: athrow
      // 117: aload 6
      // 119: ldc2_w 3506803824106018929
      // 11c: lload 2
      // 11d: pop2
      // 11e: pop2
      // 11f: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 122: goto 132
      // 125: ldc2_w 3505319591513349631
      // 128: lload 2
      // 129: pop2
      // 12a: pop2
      // 12b: checkcast net/minecraft/class_151
      // 12e: invokestatic org/rusherhack/client/impl/render/C_BB9D1D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 131: athrow
      // 132: checkcast net/minecraft/class_1921
      // 135: astore 5
      // 137: aload 1
      // 138: ldc2_w 3504146091402341730
      // 13b: lload 2
      // 13c: pop2
      // 13d: pop2
      // 13e: getfield org/rusherhack/client/impl/render/C_BB9D1D.Ņ Ljava/util/HashMap;
      // 141: aload 0
      // 142: aload 5
      // 144: dup_x2
      // 145: ldc2_w 3504315589121059704
      // 148: lload 2
      // 149: pop2
      // 14a: pop2
      // 14b: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 14e: pop
      // 14f: areturn
      // 150: aconst_null
      // 151: areturn
   }

   public class_4588 method_73477(class_1921 var1) {
      long var2 = a ^ 74089489489635L;
      long var10000 = -3452939921843766118L;
      String var4 = C_A57604.Ԑ();
      class_1921 var5 = var1;
      C_BB9D1D var9 = this;
      if (var4 != null) {
         long var10002 = -3451450780146883609L;
         if ((var5 = this.Ҁ(var1)) == null) {
            long var12 = -3452021158233152778L;
            return new C_A57604(null, super.field_61740);
         }

         var9 = this;
      }

      long var10001 = -3452477939293989502L;
      long var11 = -3451893324549936865L;
      class_4588 var6 = var9.field_21059.method_73477(var5);
      long var10004 = -3452021158233152778L;
      return new C_A57604(var6, super.field_61740);
   }

   public C_BB9D1D(BiFunction<class_2960, Boolean, class_1921> var1) {
      this.ƪ = var1;
   }

   static {
      a();
   }

   private static class_151 a(class_151 var0) {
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
               case 0 -> 22;
               case 1 -> 13;
               case 2 -> 3;
               case 3 -> 57;
               case 4 -> 26;
               case 5 -> 18;
               case 6 -> 23;
               case 7 -> 43;
               case 8 -> 60;
               case 9 -> 6;
               case 10 -> 39;
               case 11 -> 25;
               case 12 -> 51;
               case 13 -> 50;
               case 14 -> 34;
               case 15 -> 62;
               case 16 -> 7;
               case 17 -> 20;
               case 18 -> 31;
               case 19 -> 46;
               case 20 -> 56;
               case 21 -> 0;
               case 22 -> 59;
               case 23 -> 32;
               case 24 -> 30;
               case 25 -> 12;
               case 26 -> 58;
               case 27 -> 2;
               case 28 -> 48;
               case 29 -> 5;
               case 30 -> 38;
               case 31 -> 11;
               case 32 -> 33;
               case 33 -> 14;
               case 34 -> 41;
               case 35 -> 36;
               case 36 -> 53;
               case 37 -> 8;
               case 38 -> 42;
               case 39 -> 9;
               case 40 -> 28;
               case 41 -> 1;
               case 42 -> 52;
               case 43 -> 35;
               case 44 -> 19;
               case 45 -> 37;
               case 46 -> 44;
               case 47 -> 61;
               case 48 -> 27;
               case 49 -> 29;
               case 50 -> 63;
               case 51 -> 24;
               case 52 -> 16;
               case 53 -> 55;
               case 54 -> 17;
               case 55 -> 40;
               case 56 -> 10;
               case 57 -> 54;
               case 58 -> 21;
               case 59 -> 47;
               case 60 -> 49;
               case 61 -> 45;
               case 62 -> 4;
               default -> 15;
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
      b[0] = "!J\u0004N[\\=P\u0006\u0012AH-SM\u0003E@+V\u0017N@D>TM\u0012LG*]\u0011Nӹ";
      b[1] = "\u0014_8(){\u0014_/t%t\u000e\u0014/j%a\te}?v#";
      b[2] = "\n?:W!=\n?-\u000b-2\u0010t-\u0015-'\u0017\u0005zLuc@9\"\u0018?';n{@t";
      b[3] = "d<7wH~d< +Dq~w 5Ddy\u0006wl\u001d/";
      b[4] = "\u0007\tc\u0015\n5\u001b\u0013aI\u0010!\u000b\u0010*X\u0014)\r\u0015p\u0015\u0011-\u0018\u0017*I\u001d.\f\u001ev\u0015ő";
      b[5] = "fo5oU,m`$ (4~g-i";
      b[6] = int.class;
      c[6] = "java/lang/Integer";
      b[7] = "\u0003\u0010\u0006;3*\n\u001e\u0005rp'\f\u001e\u0011pm!N\u000f\u0002e;)\t\u0011\u000e;\f \u000e\u001b\u000eg\u000e,\u0010\u001a\u0007|0 ";
      b[8] = boolean.class;
      c[8] = "java/lang/Boolean";
      b[9] = ">c=\u000b\u0004_ k'DL_:a?\u0003EDz@\",_D7v\"\u0005D";
      b[10] = "Kp\u0015}pm@\u007f\u00042\u0011cKt\u0000h";
      b[11] = "\u001dz\n>61\u0016u\u001bqZ2\u0018w\u0019>v";
      b[12] = ":v'\nbk:v0Vnd =0Hnq'Lb\u0016=6c70Hnq'Lb\u0016<1l";
      b[13] = ">7x\f\"u>7oP.z$|oN.o#\r>\u001by,";
      b[14] = "V-1L,\u007fJ73\u00106kZ4x\u00012c\\1\"L7gI3x\u0010;d]:$LŰ";
      b[15] = "\u0006\u0012T/gA\u0006\u0012CskN\u001cYCmk[\u001b(\u001138\u001c_";
      b[16] = "e\u0002`T\rm{\nz\u001bny\u007f";
      b[17] = "K5\u0003 !EU=\u0019o|DS1\u0014,!cU&\u0010 b";
      b[18] = "\u0004\u000b-R1L\u001a\u00037\u001dPI\u001a\u00034]~U";
      b[19] = "/u\"2%\u00141}8}H\u000e)x10\u007f\b*z";
      b[20] = "\u0016'_Q;o\b/E\u001e]{\u000f.dQe";
      b[21] = "\u001da2\u000f\u0012\u007f\u001da%S\u001ep\u0007*%M\u001ee\u0000[w\u0014N";
      b[22] = "\u0004(YX<p\u001a C\u0017tp\u0000*[P}k@\u000fZWqq\u0007&A";
      b[23] = "*y6UPZ6c4\tJN&`\u007f\u0018NF e%UC_,%0\u0018AJ6x>\tQ\u00017n?\u001fG]kB\u001c\u0012ZF+Y4\u0015FJ7_(\u000bG";
      b[24] = "fm:w{\u0015bkb-\u000bJl17\\j^v+[yzOfnfyqT=W";
      b[25] = "3>\u001b6ivc;\u001d)\u0007 u?\u0018;\u0007v=9F7{6m|\u0011J8ys}\u00016x)6*|u777:\u00005gr`G";
      b[26] = "\u001d*9OW!\u001fln,ҾGJ(:NR!L-j\u00126~K.fHPxN~:,";
      b[27] = "*n-4qY*e6oH\u0003;R\"$%d~/8e5\u0018>\u007f}2H[qa|\"4\u001b!$+_";
      b[28] = "l%(\u0007oY%9:\u0017S\u00048?%\u001d?6jxyElal{{\u00187\u0007j~+DS[>\"8\u0006l\f8(\"z";
      b[29] = "?\u000499\b.?\u000f\"b1r/-(?J~2\tRl\u0001}>\u00155+\f.%u";
      b[30] = "\f\u001cuHR0\n\u0019%\u001463XX+MZ\u0001\n\u001fq\u0016\rV\b\u001c2WD9\u000eC.\u00176";
      b[31] = "~*U}*\u0013~!N&\u0013Ax'>)#P/&Bis\u0015x[";
      b[32] = "\u000eaT+ZE\f'\u0003HR#\r)\u0004x]R]&R-;N\u00126Y.J\u001e\u001d`\fH";
      b[33] = "\u0010Y%S\u0005*\u0018\u0003 \u0017i:\u0000\u001csB\fA\u0017\\\u007fN\u0019p\u0013Z'\u0014i";
      b[34] = "\b))K>5\no~(12\u000bwx\u007fajY/,(cl\u0001ol\u0014`n\u001f\u007f";
      b[35] = "pL\u0014!,=vID}H>$\bJ$$\fsO\u0010sy[\"\u0005A(qf\"\u000eZsH";
      b[36] = "\u000e\u0013\u001awly\fUM\u0014c~\rMKC7&X\u0014\u0016\u00144y\rT\u001b,}e\u001fD";
      b[37] = "_;>wo8\t,=k\u00103W1(wGc\rm|$\u00107\u0006:/\u007fkbI`u";
      b[38] = "M(\u001f\u0002\u001f\u0018\u001b%\u0018Mnɺ${_T\u0012M\u001b+ZR\r";
      b[39] = "+\u0004Fjho~K\u001c0\fj(P]dw\u0014-\u000b\u001bq`\u007f%Q\u001e5\f";
      b[40] = "VPU/b\u001fPU\u0005s\u0006\u001c\u0002\u0014\u000b*j.UTQ|;yQX\u0005'f\u001e\u0016UV<\u0006";
      b[41] = "GPG\u0001\bZA\u000f[AzT\u0001#C\u0018\u001e5DXP\u0016\u001aR\u0003U\u0003\rz";
      b[42] = "|\u0011m2S\u000es\u0012rv)\u001d%Ma$n\rL\u0017,'C\u0003+P!tXc|\u0011m2S\u000es\u0012rv)";
      b[43] = "*\u0006\u000fq\u0016~$]T`oh*B0!_y}CLa\u000f<*>\u000f.\u0011=:BO~TjG";
      b[44] = "+\u000fgNk_\"\u0013fSVI|\u000b`{k\u0018!^\u0018\u001d2A`\u000f$F;Bgn";
      b[45] = "\u0015\u0012cx\"=\u0017T4\u001bǡ[EQ9g-d\u0015T?x";
      b[46] = ";G\u0015aPH;L\u000e:i\u00109N~dY\u00049F\u0017`\u0000\b=6\u0015{\u0002\u001ei\u000b\u0015p\u0019EP";
      b[47] = "g<K\bJ[11S_6պ]{D\rHY2\u007fEU[b";
      b[48] = "\u0018fe3N8\u001f| -t-\u001bkA=\u0012.\u001bm@=\b?\u000e\u0017r7\u0006.\tr$ \u00052v";
      b[49] = "\u0016\u0018X\f_$\u0014^\u000foųB\u0015\u001aZ\u0000G;\u001bA\u0001\u0011";
      b[50] = "mY\u0018c|Zc\u0002Cr\u0005[}\u001d'35]:\u001c[se\u0018ma\u0018<{\u0019}\u001dXl>N\u0000^\u0017r?^|\u001eG7h#";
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
               var12 = b(735924082799498L, 0L);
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
               var23 = b(735924082799498L, 0L);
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
               var23 = b(735924082799498L, 0L);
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
         if (var8 != 219 && var8 != 's' && var8 != 223 && var8 != 218) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 245) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'Z') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 219) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 's') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 223) {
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
         throw new RuntimeException("org/rusherhack/client/impl/render/C_BB9D1D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
