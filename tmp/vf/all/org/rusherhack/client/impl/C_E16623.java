package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.local.LocalAccess;

public final class C_E16623 extends C_0737C0 {
   private static final long a = C_D10D50.a(-7271291237476321667L, -7979917723459273561L, MethodHandles.lookup().lookupClass()).a(15974880163366L);
   private static final String c;
   private static final Object[] d = new Object[19];
   private static final String[] e = new String[19];

   public C_E16623(Module_17DEAA var1, String var2) {
      super(var2);
   }

   @Override
   public String ə() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_E16623.a J
      // 03: ldc2_w 108344521744033
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 3740207627763434816
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_0737C0.ʋ ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 3
      // 12: ldc2_w 3740068297458515325
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1b: ldc2_w 3738208768241893629
      // 1e: lload 1
      // 1f: pop2
      // 20: pop2
      // 21: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 24: aload 3
      // 25: ifnull 6a
      // 28: ifnonnull 58
      // 2b: goto 3b
      // 2e: ldc2_w 3738153490659821223
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast net/minecraft/class_151
      // 37: invokestatic org/rusherhack/client/impl/C_E16623.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3a: athrow
      // 3b: getstatic org/rusherhack/client/impl/C_E16623.c Ljava/lang/String;
      // 3e: ldc2_w 3739977649918100340
      // 41: lload 1
      // 42: pop2
      // 43: pop2
      // 44: checkcast java/lang/String
      // 47: invokestatic org/rusherhack/client/api/feature/command/arg/BlockReference.$ (Ljava/lang/String;)Ljava/lang/String;
      // 4a: areturn
      // 4b: ldc2_w 3738153490659821223
      // 4e: lload 1
      // 4f: pop2
      // 50: pop2
      // 51: checkcast net/minecraft/class_151
      // 54: invokestatic org/rusherhack/client/impl/C_E16623.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 57: athrow
      // 58: ldc2_w 3740068297458515325
      // 5b: lload 1
      // 5c: pop2
      // 5d: pop2
      // 5e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 61: ldc2_w 3738208768241893629
      // 64: lload 1
      // 65: pop2
      // 66: pop2
      // 67: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 6a: ldc2_w 3738033543198361662
      // 6d: lload 1
      // 6e: pop2
      // 6f: pop2
      // 70: invokevirtual net/minecraft/class_1309.method_6032 ()F
      // 73: f2i
      // 74: ldc2_w 3738060580721280061
      // 77: lload 1
      // 78: pop2
      // 79: pop2
      // 7a: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 7d: areturn
   }

   static {
      b();
      long var0 = a ^ 38019003960542L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("v¬<ÖËT`å\u0098¡ÝÛ\u0097*\u008f\u0017".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      c = var5;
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

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      } else {
         Object var5 = d[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 41;
               case 1 -> 43;
               case 2 -> 10;
               case 3 -> 28;
               case 4 -> 47;
               case 5 -> 60;
               case 6 -> 52;
               case 7 -> 6;
               case 8 -> 40;
               case 9 -> 14;
               case 10 -> 27;
               case 11 -> 50;
               case 12 -> 19;
               case 13 -> 62;
               case 14 -> 34;
               case 15 -> 57;
               case 16 -> 44;
               case 17 -> 21;
               case 18 -> 51;
               case 19 -> 22;
               case 20 -> 31;
               case 21 -> 53;
               case 22 -> 11;
               case 23 -> 2;
               case 24 -> 30;
               case 25 -> 42;
               case 26 -> 16;
               case 27 -> 4;
               case 28 -> 9;
               case 29 -> 37;
               case 30 -> 25;
               case 31 -> 61;
               case 32 -> 49;
               case 33 -> 24;
               case 34 -> 56;
               case 35 -> 29;
               case 36 -> 3;
               case 37 -> 18;
               case 38 -> 55;
               case 39 -> 1;
               case 40 -> 36;
               case 41 -> 63;
               case 42 -> 46;
               case 43 -> 13;
               case 44 -> 12;
               case 45 -> 7;
               case 46 -> 5;
               case 47 -> 54;
               case 48 -> 17;
               case 49 -> 35;
               case 50 -> 20;
               case 51 -> 15;
               case 52 -> 45;
               case 53 -> 48;
               case 54 -> 58;
               case 55 -> 59;
               case 56 -> 0;
               case 57 -> 8;
               case 58 -> 38;
               case 59 -> 23;
               case 60 -> 26;
               case 61 -> 32;
               case 62 -> 33;
               default -> 39;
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

            e[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      d[0] = "-p2N#\\&\u007f#\u0001^D5x*H";
      d[1] = int.class;
      e[1] = "java/lang/Integer";
      d[2] = "^)\u0016Pg'^)\u0001\fk(Db\u0001\u0012k=C\u0013UJ<";
      d[3] = float.class;
      e[3] = "java/lang/Float";
      d[4] = "\u0005\u000b\u0003 \u001aa\u0005\u000b\u0014|\u0016n\u001f@\u0014b\u0016{\u00181D?G";
      d[5] = "\r4\u0019-km\u0011.\u001bqqy\u0001-P`uq\u0007(\n-pu\u0012*Pմ";
      d[6] = "\u0001o\bB.\b\u0001o\u001f\u001e\"\u0007\u001b$\u001f\u0000\"\u0012\u001cUMYr";
      d[7] = "uW.e:$iM,9 0yNg($8\u007fK=e)!s\u000b/.)%oW,e+>wH(%,\u007f{W.e\n=uF\"\u0019-7\u007fW,%+4";
      d[8] = "\u001a8M\t:y\u0006\"OU m\u0016!\u0004D$e\u0010$^\t!a\u0005&\u0004ɾ";
      d[9] = "S\u0012\u00059%zz+\u0019#'&`?\t l7g,\u000fe11|*\u0003%%z[;\u001e?+:oe";
      d[10] = "\u001d(Q\u0011pR\u00012SMjF\u00111\u0018\\nN\u00174B\u0011cW\u001btqSmE\u00136E";
      d[11] = "\u0004\u001aE*:k\u000f\u0015Te[e\u0004\u001eP?";
      d[12] = "y\u000e0Y$3#\b(%%#!H b5J=D1\u001b?{}E4%gq8I2\\=w 5";
      d[13] = "]@nu=RXI6$E^\t^o|)lZ\u001a4!E\u0001\u0005Kdc=^ZSs\u001b";
      d[14] = "Yot[7q\u001c*$\u000eF`\u0003=yX\u00117]j!4\u007fl\u0003>e]ze[o";
      d[15] = "\fN\u00123C9QH\u001c}8k7\u0017Q>UnEL\u0011qD\u0002\u000b\u001aQbTpPZ\u001es8";
      d[16] = "9'Mz1n?+\u000fw\nnm\u0016\f/cdwiIj31";
      d[17] = ",?h\f:~j;y\nW1\u0011h8\f+bh2>\u0014W!*)\u007f\u000e.{,1\u0003";
      d[18] = "\u0006XFLPwAKRMhʝ;\u0019UJ\u0018{PXR@\f\u001e";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4]);
            d[var4] = var5;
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = e[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               d[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     d[var4] = var13;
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
               var12 = f(831719250516519L, 0L);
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = e[var4];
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
               d[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(831719250516519L, 0L);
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
                     d[var4] = var19;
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
               var23 = f(831719250516519L, 0L);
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
         if (var8 != 'k' && var8 != 'B' && var8 != '$' && var8 != 'J') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'y') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'C') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'k') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'B') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == '$') {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_E16623" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
