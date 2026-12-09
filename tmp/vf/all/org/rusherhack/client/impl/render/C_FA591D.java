package org.rusherhack.client.impl.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public record C_FA591D() {
   private final int Ҍ;
   private final int ɩ;
   private final double Č;
   private final int ǽ;
   private final double Ȫ;
   private final int Ӯ;
   private final double Р;
   private final double Ɇ;
   private static final C_FA591D Ӭ;
   private final double ϖ;
   private static final long a = C_D10D50.a(-3054515608066610899L, -8185344744819723859L, MethodHandles.lookup().lookupClass()).a(60403702391272L);
   private static final Object[] b = new Object[18];
   private static final String[] c = new String[18];

   private boolean ͼ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_FA591D.a J
      // 03: ldc2_w 26906522502301
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 6360473767692444728
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/render/C_416E32.ѭ ()[Ljava/lang/String;
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w 6360334193452547702
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/impl/render/C_FA591D.Ҍ I
      // 1c: aload 3
      // 1d: ifnull 7c
      // 20: ifle 78
      // 23: goto 33
      // 26: ldc2_w 6359697193129994953
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/impl/render/C_FA591D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: ldc2_w 6360375050585325902
      // 37: lload 1
      // 38: pop2
      // 39: pop2
      // 3a: getfield org/rusherhack/client/impl/render/C_FA591D.ǽ I
      // 3d: aload 3
      // 3e: ifnull 7c
      // 41: goto 51
      // 44: ldc2_w 6359697193129994953
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: checkcast net/minecraft/class_151
      // 4d: invokestatic org/rusherhack/client/impl/render/C_FA591D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 50: athrow
      // 51: ifle 78
      // 54: goto 64
      // 57: ldc2_w 6359697193129994953
      // 5a: lload 1
      // 5b: pop2
      // 5c: pop2
      // 5d: checkcast net/minecraft/class_151
      // 60: invokestatic org/rusherhack/client/impl/render/C_FA591D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 63: athrow
      // 64: bipush 2
      // 65: bipush 3
      // 66: ixor
      // 67: dup
      // 68: dup
      // 69: pop2
      // 6a: ireturn
      // 6b: ldc2_w 6359697193129994953
      // 6e: lload 1
      // 6f: pop2
      // 70: pop2
      // 71: checkcast net/minecraft/class_151
      // 74: invokestatic org/rusherhack/client/impl/render/C_FA591D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 77: athrow
      // 78: bipush 0
      // 79: bipush 1
      // 7a: dup
      // 7b: pop2
      // 7c: ireturn
   }

   public int û() {
      long var1 = a ^ 136880101948223L;
      long var10001 = 7486939082711924460L;
      return this.ǽ;
   }

   public double ϛ() {
      long var1 = a ^ 106753712078860L;
      long var10001 = 6688744903958007706L;
      return this.Ȫ;
   }

   public double Å() {
      long var1 = a ^ 71018589260235L;
      long var10001 = 1518823495050605957L;
      return this.Ɇ;
   }

   private C_FA591D(int var1, int var2, int var3, int var4, double var5, double var7, double var9, double var11, double var13) {
      this.Ӯ = var1;
      this.ɩ = var2;
      this.Ҍ = var3;
      this.ǽ = var4;
      this.Č = var5;
      this.Ȫ = var7;
      this.ϖ = var9;
      this.Ɇ = var11;
      this.Р = var13;
   }

   static {
      a();
      boolean var10003 = true;
      var10003 = true;
      int var10002 = 3 ^ 3;
      int var10004 = 1;
      var10004 = 3 >> 2;
      boolean var10007 = true;
      Ӭ = new C_FA591D(var10004, var10004, var10002, var10004, 0.0, 0.0, 0.0, 0.0, 0.0);
   }

   public double Đ() {
      long var1 = a ^ 38284193631407L;
      long var10001 = 1186691327298448777L;
      return this.Č;
   }

   public int ԥ() {
      long var1 = a ^ 97540621904611L;
      long var10001 = -5315637220016628354L;
      return this.Ӯ;
   }

   public int Ӵ() {
      long var1 = a ^ 87232813476360L;
      long var10001 = 3949759622538798789L;
      return this.ɩ;
   }

   public double д() {
      long var1 = a ^ 21794673307826L;
      long var10001 = -6023370786843213382L;
      return this.Р;
   }

   public double Ǚ() {
      long var1 = a ^ 63869935292469L;
      long var10001 = 931166129704279377L;
      return this.ϖ;
   }

   public int ѥ() {
      long var1 = a ^ 109324743916462L;
      long var10001 = -6379620079713943227L;
      return this.Ҍ;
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
               case 0 -> 62;
               case 1 -> 15;
               case 2 -> 38;
               case 3 -> 0;
               case 4 -> 56;
               case 5 -> 24;
               case 6 -> 25;
               case 7 -> 54;
               case 8 -> 28;
               case 9 -> 49;
               case 10 -> 21;
               case 11 -> 37;
               case 12 -> 48;
               case 13 -> 53;
               case 14 -> 5;
               case 15 -> 19;
               case 16 -> 27;
               case 17 -> 14;
               case 18 -> 40;
               case 19 -> 31;
               case 20 -> 3;
               case 21 -> 63;
               case 22 -> 51;
               case 23 -> 50;
               case 24 -> 55;
               case 25 -> 36;
               case 26 -> 58;
               case 27 -> 34;
               case 28 -> 39;
               case 29 -> 32;
               case 30 -> 59;
               case 31 -> 45;
               case 32 -> 4;
               case 33 -> 29;
               case 34 -> 12;
               case 35 -> 57;
               case 36 -> 60;
               case 37 -> 46;
               case 38 -> 9;
               case 39 -> 61;
               case 40 -> 22;
               case 41 -> 18;
               case 42 -> 8;
               case 43 -> 43;
               case 44 -> 20;
               case 45 -> 47;
               case 46 -> 33;
               case 47 -> 35;
               case 48 -> 13;
               case 49 -> 30;
               case 50 -> 17;
               case 51 -> 52;
               case 52 -> 2;
               case 53 -> 44;
               case 54 -> 10;
               case 55 -> 7;
               case 56 -> 11;
               case 57 -> 26;
               case 58 -> 1;
               case 59 -> 6;
               case 60 -> 42;
               case 61 -> 16;
               case 62 -> 41;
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

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      b[0] = "?7=_LB#-?\u0003VV3.t\u0012R^5+._WZ )t\u0003[Y4 (_ȁ";
      b[1] = double.class;
      c[1] = "java/lang/Double";
      b[2] = "=G2@h7!]0\u001cr#1^{\rv+7[!@s/\"Y{\u001c\u007f,6P'@Ȁ";
      b[3] = "x\u0005Q\u0019^\u0010\r%Z\u0016O_p=I\u0011F\u0016\u0018";
      b[4] = int.class;
      c[4] = "java/lang/Integer";
      b[5] = "\u0007\u000e*qsX\u0007\u000e=-\u007fW\u001dE=3\u007fB\u001a4oj/";
      b[6] = "K\u0000/sb\u001f@\u000f><\u0003\u0011K\u0004:f";
      b[7] = "{i4\u0016BSh~;sБ!!31\u0013\u0000G(\u007fp\u001f";
      b[8] = "\u0016\r]\u00164Q\u0005\u001aRsӋ#N]\r\u0014rS\n\u0006\f\u0018";
      b[9] = "\\\u000b\u000b4{^O\u001c\u0004QϞ,\u0006Q\u000e19J\u000f\u001dO=";
      b[10] = "z2d0;'\u007fsx2_аCw9:n-,,w`&U";
      b[11] = "K\u0016\u000exX{X\u0001\u0001\u001dǖ\t\u0013F^z\u001eyW\u001d_v";
      b[12] = "\\_\u0002;NWOH\r^ӓ%\u0004\u000fR9\bU@TS5";
      b[13] = "\rr^@v\u0001\u001eeQ%ɬsU\"\u000eB0\u0003\u0011y\u000fN";
      b[14] = "O\fF\u001d\u001c\u000b\\\u001bIxţy\u0015VC\u0018^\u001f\u001c\u001a\u0002\u0014";
      b[15] = "4K\u001a\u0000Ep'\\\u0015eɰ\u0002n\u0011\u001f\u0005\u0007dg]^\t";
      b[16] = "\u0003v;^\u001bu\u0010a4;ɂ\u0007Y,>[YaP`\u007fW";
      b[17] = "\u0019\u001b\f\u007f2\u0011\n\f\u0003\u001a cA\u000fJywX\u0018\u0014\txIX\u0005\tP$r\u0001\u001eJQ\u001a";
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
               var12 = b(490520959612822L, 0L);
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
               var23 = b(490520959612822L, 0L);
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
               var23 = b(490520959612822L, 0L);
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
         if (var8 != 254 && var8 != 225 && var8 != 'r' && var8 != 193) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'v') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'P') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 254) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 225) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'r') {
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
         throw new RuntimeException("org/rusherhack/client/impl/render/C_FA591D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
