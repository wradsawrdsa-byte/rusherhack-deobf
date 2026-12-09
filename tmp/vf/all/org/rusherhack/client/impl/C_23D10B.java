package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.local.LocalAccess;

public final class C_23D10B extends ԁ<BooleanSetting> {
   private static final long j = C_D10D50.a(1733462361919140421L, 2570892909932255982L, MethodHandles.lookup().lookupClass()).a(23438547074688L);
   private static final Object[] l = new Object[19];
   private static final String[] m = new String[19];

   @Override
   public boolean ф() {
      long var1 = j ^ 44538829445869L;
      long var10001 = -795426622043664590L;
      BooleanSetting var10000 = (BooleanSetting)super.ƀ;
      var10001 = -795170292019804257L;
      Boolean var3 = (Boolean)var10000.getValue();
      var10001 = -795346558398582832L;
      return var3;
   }

   @Override
   public boolean mouseClicked(double param1, double param3, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_23D10B.j J
      // 003: ldc2_w 122886797113209
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w -2782197516419160200
      // 00c: lload 6
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/C_1842E9.Д ()Z
      // 013: istore 8
      // 015: aload 0
      // 016: iload 5
      // 018: istore 0
      // 019: astore 5
      // 01b: aload 5
      // 01d: dload 1
      // 01e: dload 3
      // 01f: ldc2_w -2781712956214845322
      // 022: lload 6
      // 024: pop2
      // 025: pop2
      // 026: invokevirtual org/rusherhack/client/impl/C_007646.ͷ (DD)Z
      // 029: iload 8
      // 02b: ifeq 10a
      // 02e: ifeq 102
      // 031: goto 042
      // 034: ldc2_w -2781594917885370731
      // 037: lload 6
      // 039: pop2
      // 03a: pop2
      // 03b: checkcast net/minecraft/class_151
      // 03e: invokestatic org/rusherhack/client/impl/C_23D10B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 041: athrow
      // 042: iload 0
      // 043: iload 8
      // 045: ifeq 10a
      // 048: goto 059
      // 04b: ldc2_w -2781594917885370731
      // 04e: lload 6
      // 050: pop2
      // 051: pop2
      // 052: checkcast net/minecraft/class_151
      // 055: invokestatic org/rusherhack/client/impl/C_23D10B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 058: athrow
      // 059: ifne 102
      // 05c: goto 06d
      // 05f: ldc2_w -2781594917885370731
      // 062: lload 6
      // 064: pop2
      // 065: pop2
      // 066: checkcast net/minecraft/class_151
      // 069: invokestatic org/rusherhack/client/impl/C_23D10B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06c: athrow
      // 06d: aload 5
      // 06f: ldc2_w -2782568220013698394
      // 072: lload 6
      // 074: pop2
      // 075: pop2
      // 076: getfield org/rusherhack/client/impl/C_A80DA6.ƀ Lorg/rusherhack/core/setting/Setting;
      // 079: checkcast org/rusherhack/core/setting/BooleanSetting
      // 07c: aload 5
      // 07e: ldc2_w -2782568220013698394
      // 081: lload 6
      // 083: pop2
      // 084: pop2
      // 085: getfield org/rusherhack/client/impl/C_A80DA6.ƀ Lorg/rusherhack/core/setting/Setting;
      // 088: checkcast org/rusherhack/core/setting/BooleanSetting
      // 08b: ldc2_w -2782455371828073973
      // 08e: lload 6
      // 090: pop2
      // 091: pop2
      // 092: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 095: checkcast java/lang/Boolean
      // 098: ldc2_w -2782631086039334332
      // 09b: lload 6
      // 09d: pop2
      // 09e: pop2
      // 09f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0a2: iload 8
      // 0a4: ifeq 0e4
      // 0a7: goto 0b8
      // 0aa: ldc2_w -2781594917885370731
      // 0ad: lload 6
      // 0af: pop2
      // 0b0: pop2
      // 0b1: checkcast net/minecraft/class_151
      // 0b4: invokestatic org/rusherhack/client/impl/C_23D10B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b7: athrow
      // 0b8: ifne 0e3
      // 0bb: goto 0cc
      // 0be: ldc2_w -2781594917885370731
      // 0c1: lload 6
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: checkcast net/minecraft/class_151
      // 0c8: invokestatic org/rusherhack/client/impl/C_23D10B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0cb: athrow
      // 0cc: bipush 4
      // 0cd: bipush 5
      // 0ce: ixor
      // 0cf: dup
      // 0d0: dup
      // 0d1: pop2
      // 0d2: goto 0e7
      // 0d5: ldc2_w -2781594917885370731
      // 0d8: lload 6
      // 0da: pop2
      // 0db: pop2
      // 0dc: checkcast net/minecraft/class_151
      // 0df: invokestatic org/rusherhack/client/impl/C_23D10B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e2: athrow
      // 0e3: bipush 0
      // 0e4: bipush 1
      // 0e5: dup
      // 0e6: pop2
      // 0e7: ldc2_w -2781791040029500269
      // 0ea: lload 6
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0f1: ldc2_w -2782445232511061681
      // 0f4: lload 6
      // 0f6: pop2
      // 0f7: pop2
      // 0f8: invokevirtual org/rusherhack/core/setting/Setting.setValue (Ljava/lang/Object;)V
      // 0fb: bipush 2
      // 0fc: bipush 3
      // 0fd: ixor
      // 0fe: dup
      // 0ff: dup
      // 100: pop2
      // 101: ireturn
      // 102: aload 5
      // 104: dload 1
      // 105: dload 3
      // 106: iload 0
      // 107: invokespecial org/rusherhack/client/impl/C_A80DA6.mouseClicked (DDI)Z
      // 10a: ireturn
   }

   public C_23D10B(PanelBase<?> var1, C_007646 var2, BooleanSetting var3) {
      super(var1, var2, var3);
   }

   static {
      j();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int G(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (m[var4] != null) {
         return var4;
      } else {
         Object var5 = l[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 52;
               case 1 -> 46;
               case 2 -> 36;
               case 3 -> 4;
               case 4 -> 11;
               case 5 -> 17;
               case 6 -> 45;
               case 7 -> 30;
               case 8 -> 39;
               case 9 -> 62;
               case 10 -> 10;
               case 11 -> 41;
               case 12 -> 40;
               case 13 -> 20;
               case 14 -> 44;
               case 15 -> 12;
               case 16 -> 9;
               case 17 -> 25;
               case 18 -> 21;
               case 19 -> 34;
               case 20 -> 50;
               case 21 -> 32;
               case 22 -> 60;
               case 23 -> 22;
               case 24 -> 16;
               case 25 -> 63;
               case 26 -> 28;
               case 27 -> 53;
               case 28 -> 51;
               case 29 -> 13;
               case 30 -> 61;
               case 31 -> 26;
               case 32 -> 48;
               case 33 -> 23;
               case 34 -> 19;
               case 35 -> 57;
               case 36 -> 8;
               case 37 -> 42;
               case 38 -> 15;
               case 39 -> 54;
               case 40 -> 3;
               case 41 -> 18;
               case 42 -> 59;
               case 43 -> 6;
               case 44 -> 56;
               case 45 -> 49;
               case 46 -> 29;
               case 47 -> 27;
               case 48 -> 31;
               case 49 -> 2;
               case 50 -> 38;
               case 51 -> 58;
               case 52 -> 33;
               case 53 -> 7;
               case 54 -> 24;
               case 55 -> 47;
               case 56 -> 55;
               case 57 -> 0;
               case 58 -> 1;
               case 59 -> 5;
               case 60 -> 43;
               case 61 -> 14;
               case 62 -> 37;
               default -> 35;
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

            m[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void j() {
      l[0] = "\u0001Nz\u0000-~\u001dTx\\7j\rW3M3b\u000bRi\u00006f\u001eP3ȍ";
      l[1] = boolean.class;
      m[1] = "java/lang/Boolean";
      l[2] = "\u00035o\u007f\u0005N\u001f/m#\u001fZ\u000f,&2\u001bR\t)|\u007f\u001eV\u001c+&Ր";
      l[3] = "X^G[.fDDE\u00074rTG\u000e\u00163aR\u0002S\u0010(g^BG[\u000fvCXI\u001b;";
      l[4] = ",:Pw\fD'5A8mJ,>Eb";
      l[5] = void.class;
      m[5] = "java/lang/Void";
      l[6] = "<CL\u0007{~ YN[aj0Z\u0005Jeb6__\u0007`f#]\u0005Ŵ";
      l[7] = double.class;
      m[7] = "java/lang/Double";
      l[8] = "]Pk|q\u0016V_z3\u001d\u0015X]x|1";
      l[9] = "K*\"\u000e\u0010wW0 R\ncG3kC\u000ekA61\u000e\u000boT4kΦ";
      l[10] = "b\u0002\u0000{5lb\u0002\u0017'9cxI\u001799v\u007f8E`i";
      l[11] = "n@g\rH+/@mmѨ\u0011hQbQ\u0004m*\u0000u\u001dt";
      l[12] = "B\u001d:G\u0004C\u001fFrCnƶ{Cp]\u0010X\u0019C.@T";
      l[13] = "\u0010\buh\r\u001cC_i6r\u000bIVod\u001b\u0007pXot\u001fa\u0017Xu5\u0002\u001dU\tbyr";
      l[14] = "^T\"3W}^\n?w1d\t\u0013\u0002$Ub\tog!\fu\u0018\u001e-5_pdT$?\u0001z\u0006\u0006$!M\u001f";
      l[15] = "qv9s//q($7I\"&1\u0019d-0&M|at'7<6u'\"K";
      l[16] = "\u0011>\u0001U-LU#\\B\\̎-o\u0006C2JCoXI2q\u0010mBVg\u001f\u00103HV\\HD,\u0005H \n\u0015;I8";
      l[17] = "u,Ik\u001c'&{U5c$\"qJg$4K,^t_*7n\u000fc\u0013Zu,Ik\u001c'&{U5c";
      l[18] = "ze\u0007E\u0016\u000f9o\u000eLt\u0000D!YZO\u001b+oF\u0014\bi{qD\u0013\u0006\u00065n\nTt";
   }

   private static Class H(long var0, long var2) {
      Class var5 = null;
      int var4 = G(var0, var2);
      Object var6 = l[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(m[var4]);
            l[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field q(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field r(Class var0, String var1, Class var2) {
      Field var3 = q(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = r(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field I(long var0, long var2) {
      int var4 = G(var0, var2);
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = m[var4];
         int var7 = var6.indexOf(8);
         Class var8 = H(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = H(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = q(var12, var10, var11);
            if (var13 != null) {
               l[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = r(var14[var15], var10, var11);
                  if (var13 != null) {
                     l[var4] = var13;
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
               var12 = H(341771876473660L, 0L);
            }
         }
      }
   }

   private static Method q(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method r(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = q(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = r(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method J(long var0, long var2) {
      int var4 = G(var0, var2);
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = m[var4];
         int var7 = var6.indexOf(8);
         Class var8 = H(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = H(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = q(var23, var10, var15, var13, var14);
            if (var26 != null) {
               l[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = H(341771876473660L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = r(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     l[var4] = var19;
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
               var23 = H(341771876473660L, 0L);
            }
         }
      }
   }

   private static MethodHandle i(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'k' && var8 != 'B' && var8 != 'J' && var8 != 193) {
            var11 = J(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 227) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 202) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = I(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'k') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'B') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'J') {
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

   private static Object i(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = i(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("i".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_23D10B" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
