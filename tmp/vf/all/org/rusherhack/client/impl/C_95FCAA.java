package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.function.Predicate;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_5632;
import net.minecraft.class_5684;
import org.joml.Matrix3x2fStack;
import org.rusherhack.local.LocalAccess;

public abstract class C_95FCAA implements class_5684, class_5632 {
   private class_1799 ѯ;
   private final Predicate<class_1799> Ө;
   private static int ǡ;
   private static final long c = C_D10D50.a(3027189845205372956L, 8039216003043897421L, MethodHandles.lookup().lookupClass()).a(69725368274209L);
   private static final Object[] j = new Object[24];
   private static final String[] k = new String[24];

   public abstract void դ(class_332 var1, Matrix3x2fStack var2, double var3, double var5, double var7, double var9);

   public C_95FCAA(Predicate<class_1799> var1) {
      long var2 = c ^ 18829882386997L;
      super();
      long var10003 = -7938611572733556923L;
      long var10004 = -7938211860825096843L;
      this.ѯ = class_1799.field_8037;
      this.Ө = var1;
   }

   public boolean Ϗ(class_1799 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_95FCAA.c J
      // 03: ldc2_w 32061857797595
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1280380527547825359
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w -1279617689266195050
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/impl/C_95FCAA.Ө Ljava/util/function/Predicate;
      // 21: aload 0
      // 22: ldc2_w -1280489703473469416
      // 25: lload 2
      // 26: pop2
      // 27: pop2
      // 28: invokeinterface java/util/function/Predicate.test (Ljava/lang/Object;)Z 2
      // 2d: iload 4
      // 2f: ifne 68
      // 32: ifeq 64
      // 35: goto 45
      // 38: ldc2_w -1280548610104217672
      // 3b: lload 2
      // 3c: pop2
      // 3d: pop2
      // 3e: checkcast net/minecraft/class_151
      // 41: invokestatic org/rusherhack/client/impl/C_95FCAA.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 44: athrow
      // 45: bipush 3
      // 46: bipush 5
      // 47: iand
      // 48: aload 1
      // 49: aload 0
      // 4a: ldc2_w -1280215993688505701
      // 4d: lload 2
      // 4e: pop2
      // 4f: pop2
      // 50: putfield org/rusherhack/client/impl/C_95FCAA.ѯ Lnet/minecraft/class_1799;
      // 53: bipush 1
      // 54: dup
      // 55: pop2
      // 56: ireturn
      // 57: ldc2_w -1280548610104217672
      // 5a: lload 2
      // 5b: pop2
      // 5c: pop2
      // 5d: checkcast net/minecraft/class_151
      // 60: invokestatic org/rusherhack/client/impl/C_95FCAA.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 63: athrow
      // 64: bipush 0
      // 65: bipush 1
      // 66: dup
      // 67: pop2
      // 68: ireturn
   }

   public class_1799 Υ() {
      long var1 = c ^ 115265980526669L;
      long var10001 = 841530653208717069L;
      return this.ѯ;
   }

   public void method_32666(class_327 var1, int var2, int var3, int var4, int var5, class_332 var6) {
      long var7 = c ^ 94184861889517L;
      Matrix3x2fStack var14 = c<"ú">(var6, -8643395960937234928L, var7);
      double var9 = c<"S">(-8642984434503117352L, var7);
      double var11 = c<"S">(-8643234879511539946L, var7);
      c<"ú">(this, var6, var14, (double)var2, (double)var3, var9, var11, -8643708004700185666L, var7);
   }

   public Predicate<class_1799> ĉ() {
      long var1 = c ^ 55841172974488L;
      long var10001 = -8034758612262253611L;
      return this.Ө;
   }

   public float ѯ() {
      return 1.0F;
   }

   public static void ϝ(int var0) {
      ǡ = var0;
   }

   public static int ǘ() {
      return ǡ;
   }

   public static int Ӆ() {
      int var0 = ǘ();

      try {
         return var0 == 0 ? 29 : 0;
      } catch (class_151 var1) {
         throw c(var1);
      }
   }

   static {
      long var0 = c ^ 11263651618034L;
      a();
      long var10000 = -1795646638537699534L;
      if (Ӆ() == 0) {
         long var10001 = -1795688876807226689L;
         ϝ(2);
      }
   }

   private static class_151 c(class_151 var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      } else {
         Object var5 = j[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 9;
               case 1 -> 55;
               case 2 -> 40;
               case 3 -> 56;
               case 4 -> 34;
               case 5 -> 37;
               case 6 -> 1;
               case 7 -> 29;
               case 8 -> 4;
               case 9 -> 12;
               case 10 -> 54;
               case 11 -> 42;
               case 12 -> 53;
               case 13 -> 59;
               case 14 -> 52;
               case 15 -> 27;
               case 16 -> 7;
               case 17 -> 58;
               case 18 -> 41;
               case 19 -> 51;
               case 20 -> 61;
               case 21 -> 18;
               case 22 -> 19;
               case 23 -> 25;
               case 24 -> 43;
               case 25 -> 44;
               case 26 -> 16;
               case 27 -> 32;
               case 28 -> 45;
               case 29 -> 3;
               case 30 -> 35;
               case 31 -> 30;
               case 32 -> 10;
               case 33 -> 48;
               case 34 -> 17;
               case 35 -> 57;
               case 36 -> 31;
               case 37 -> 63;
               case 38 -> 38;
               case 39 -> 8;
               case 40 -> 13;
               case 41 -> 20;
               case 42 -> 2;
               case 43 -> 46;
               case 44 -> 60;
               case 45 -> 21;
               case 46 -> 26;
               case 47 -> 36;
               case 48 -> 15;
               case 49 -> 11;
               case 50 -> 33;
               case 51 -> 39;
               case 52 -> 49;
               case 53 -> 50;
               case 54 -> 28;
               case 55 -> 22;
               case 56 -> 47;
               case 57 -> 14;
               case 58 -> 0;
               case 59 -> 6;
               case 60 -> 62;
               case 61 -> 5;
               case 62 -> 24;
               default -> 23;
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

            k[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      j[0] = "\u001a}\f)ua\u0006g\u000euou\u0016dEdk}\u0010a\u001f)ny\u0005cEͻ";
      j[1] = int.class;
      k[1] = "java/lang/Integer";
      j[2] = void.class;
      k[2] = "java/lang/Void";
      j[3] = "n'\u001d552p/\u0007z}2j%\u001f=t)*\u0016\u00191\u007f.g'\u001f1";
      j[4] = "\u0003\\+\u0012\u001b\u0019\u0003\\<N\u0017\u0016\u0019\u0017<P\u0017\u0003\u001efn\u000bOI";
      j[5] = "H\u0001]LU?H\u0001J\u0010Y0RJJ\u000eY%U;\u001aQ\n";
      j[6] = "jMPI\u0016{hS\u0019*\u001d`wVOT\u0004&clC\u0006\u001f\u007f";
      j[7] = double.class;
      k[7] = "java/lang/Double";
      j[8] = "5\u00111v$0)\u000b3*>$9\bx;:,?\r\"v753M#,?))M\u001f6&0.6\"1:6";
      j[9] = "F~eO\u001c_F~r\u0013\u0010P\\5r\r\u0010E[D T@";
      j[10] = "FAkD\u000eHMNz\u000boFFE~Q";
      j[11] = boolean.class;
      k[11] = "java/lang/Boolean";
      j[12] = "X\u0003\u001eC#\u000bX\n\u0007~όvI@\u0004\u0013sM\fJ\u0017~ \u0012OV\u001eGe\u001dI\u0003x";
      j[13] = "6\u00017-;m6\b.\u0010խ\u0010g\u00011kj !\\3l\u0001,j\u0001#kgu\"X!\u0010=akA)(:{4\u0003Q,p \"@i+j\u007f`8ma1i#\u0000j{n+[\u0004  xhc\u0003:\u007f:\u0010b\\+|g)'S-)\u0001";
      j[14] = "\u0015sZ \u0010f\u0015zC\u001dӊ\u001bB)\u0007bX!H/U ";
      j[15] = "g6.\u001c,\u0006g?7!ӛ{vu4L|@3\u007f'!";
      j[16] = "n\u0014\u001f6\u0003\u0004)@Bcq\u00074C\u001bc&Ym\u0015@\u000fJS5\u0017\rb\r\u0007hB";
      j[17] = "`K\u001d,\"U&\u0016\u001f+I\u00001\u000e\u001d0%2aKAkye`CD%2\u00039\u000b\u001d'I";
      j[18] = "l\nz\u0014~,f\f(V\fj;\u0012=k3.j\u0006z\u001a|k*\u0016A[5tg\u000e\"\u000e||5i";
      j[19] = "@+\u0005\u0001J\u000e@\"\u001c<\u001bs\u0013u\u0019[O\t\u0011c\u0013\u0006pMJh\u0004\u0003\nO\\bY<";
      j[20] = "8t@t\u0007\u001aylA\"d\u001bhsz(\u0019\u000fh^?s\u0015D|w\u0007t\u000f\u001b>\u000f";
      j[21] = "\\_Bb\u0005\u0019\\V[_ǯdM\u001cX2U_\b\u0016K_";
      j[22] = "$\u001b0\u0002(\u0013$\u0012)?ѵnr\u00186\u0006`\u00035LkS";
      j[23] = "\u001bl\u0012G^,Zt\u0013\u0011=-Kk(\u001b@9KGm@Lr_oUGV-\u001d\u0017";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4]);
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     j[var4] = var13;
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
               var12 = b(711268221937748L, 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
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
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(711268221937748L, 0L);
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
                     j[var4] = var19;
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
               var23 = b(711268221937748L, 0L);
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
         if (var8 != 202 && var8 != 'A' && var8 != 'B' && var8 != 'X') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 250) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'S') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 202) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'A') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'B') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_95FCAA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
