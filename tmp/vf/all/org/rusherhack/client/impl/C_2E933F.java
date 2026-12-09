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

public final class C_2E933F extends C_0737C0 {
   private static final long a = C_D10D50.a(9011657913115130276L, -6194115011571012028L, MethodHandles.lookup().lookupClass()).a(159155322649217L);
   private static final String c;
   private static final Object[] d = new Object[20];
   private static final String[] e = new String[20];

   @Override
   public String ə() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_2E933F.a J
      // 03: ldc2_w 12483091249534
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 3740200263899459321
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_0737C0.ʋ ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 3
      // 12: ldc2_w 3739990145610821004
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1b: ldc2_w 3738197138014762214
      // 1e: lload 1
      // 1f: pop2
      // 20: pop2
      // 21: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 24: aload 3
      // 25: ifnull 6a
      // 28: ifnonnull 58
      // 2b: goto 3b
      // 2e: ldc2_w 3740073915025505520
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast net/minecraft/class_151
      // 37: invokestatic org/rusherhack/client/impl/C_2E933F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3a: athrow
      // 3b: getstatic org/rusherhack/client/impl/C_2E933F.c Ljava/lang/String;
      // 3e: ldc2_w 3740164690480574064
      // 41: lload 1
      // 42: pop2
      // 43: pop2
      // 44: checkcast java/lang/String
      // 47: invokestatic org/rusherhack/core/command/CommandUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 4a: areturn
      // 4b: ldc2_w 3740073915025505520
      // 4e: lload 1
      // 4f: pop2
      // 50: pop2
      // 51: checkcast net/minecraft/class_151
      // 54: invokestatic org/rusherhack/client/impl/C_2E933F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 57: athrow
      // 58: ldc2_w 3739990145610821004
      // 5b: lload 1
      // 5c: pop2
      // 5d: pop2
      // 5e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 61: ldc2_w 3738197138014762214
      // 64: lload 1
      // 65: pop2
      // 66: pop2
      // 67: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 6a: ldc2_w 3738009589838607705
      // 6d: lload 1
      // 6e: pop2
      // 6f: pop2
      // 70: invokevirtual net/minecraft/class_1657.method_7344 ()Lnet/minecraft/class_1702;
      // 73: ldc2_w 3738091526413457084
      // 76: lload 1
      // 77: pop2
      // 78: pop2
      // 79: invokevirtual net/minecraft/class_1702.method_7586 ()I
      // 7c: ldc2_w 3738205345090198269
      // 7f: lload 1
      // 80: pop2
      // 81: pop2
      // 82: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 85: areturn
   }

   public C_2E933F(Module_17DEAA var1, String var2) {
      super(var2);
   }

   static {
      b();
      long var0 = a ^ 35763047180545L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("Ì\u0005'R\u0084#ax".getBytes("ISO-8859-1"));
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
               case 0 -> 28;
               case 1 -> 45;
               case 2 -> 56;
               case 3 -> 54;
               case 4 -> 37;
               case 5 -> 5;
               case 6 -> 1;
               case 7 -> 22;
               case 8 -> 61;
               case 9 -> 44;
               case 10 -> 8;
               case 11 -> 16;
               case 12 -> 20;
               case 13 -> 43;
               case 14 -> 49;
               case 15 -> 10;
               case 16 -> 60;
               case 17 -> 48;
               case 18 -> 7;
               case 19 -> 24;
               case 20 -> 26;
               case 21 -> 59;
               case 22 -> 27;
               case 23 -> 46;
               case 24 -> 0;
               case 25 -> 13;
               case 26 -> 39;
               case 27 -> 30;
               case 28 -> 17;
               case 29 -> 25;
               case 30 -> 32;
               case 31 -> 29;
               case 32 -> 15;
               case 33 -> 19;
               case 34 -> 2;
               case 35 -> 41;
               case 36 -> 4;
               case 37 -> 21;
               case 38 -> 38;
               case 39 -> 35;
               case 40 -> 31;
               case 41 -> 34;
               case 42 -> 50;
               case 43 -> 62;
               case 44 -> 53;
               case 45 -> 14;
               case 46 -> 55;
               case 47 -> 63;
               case 48 -> 40;
               case 49 -> 47;
               case 50 -> 42;
               case 51 -> 23;
               case 52 -> 58;
               case 53 -> 6;
               case 54 -> 18;
               case 55 -> 57;
               case 56 -> 11;
               case 57 -> 36;
               case 58 -> 3;
               case 59 -> 12;
               case 60 -> 52;
               case 61 -> 51;
               case 62 -> 33;
               default -> 9;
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
      d[0] = "\rD>8\u0010k\rD)d\u001cd\u0017\u000f)z\u001cq\u0010~{!M0";
      d[1] = int.class;
      e[1] = "java/lang/Integer";
      d[2] = "J-eiQrA\"t&,jR%}o";
      d[3] = "Q\u001c099+Q\u001c'e5$KW'{51L&w&d";
      d[4] = "\u00185SCz\"\u00185D\u001fv-\u0002~D\u0001v8\u0005\u000f\u0010Y!";
      d[5] = "L\u0017\r{?MP\r\u000f'%Y@\u000eD6!QF\u000b\u001e{$US\tDȌ";
      d[6] = "uJ\"g|\u0017\\s>}~KFg.~5ZAt(;h\\Zr${|\u0017}c9arWI=";
      d[7] = "\u0013h|P4\u0014\u000fr~\f.\u0000\u001fq5\u001d)\u0013\u00194x\u0011+\f\u001dt\u007fP\u0005\u000e\u0011wz\u0010\"4\bsw\r";
      d[8] = "\u0018Ya$%_\u0004Ccx?K\u0014@(i;C\u0012Er$>G\u0007G(İ";
      d[9] = "\u0003J8q\u0016b\u0003J/-\u001am\u0019\u0001/3\u001ax\u001ep}jJ";
      d[10] = "$2b\u0007\ry8(`[\u0017m(++J\u0013e..q\u0007\u001e|\"nBE\u0010n*,v";
      d[11] = "w\u0011}_\u0015/|\u001el\u0010t!w\u0015hJ";
      d[12] = "x,C`W\u0003>(MQH_=.[=z\r|~\u0002Q\u0014\u0003}u\f!\\\t+0<";
      d[13] = "\u001dc\u001d|hb\u001b\u007f]xWaJc\u0007`;S\u0018$[;W=E`V}f{Ang";
      d[14] = "-y;Yd.sd9\u001aXj}r|N\u001fz\u0014/0\u001fc$dg:I&\u0014-y;Yd.sd9\u001aX";
      d[15] = "\t\u000e\u0001A1'\\\u0010\u001a_R7R\u001b\u0019Q\u0005`\fLA=h%I\rB[n9\t\t";
      d[16] = "W\nz[\n\u0015\f\u000bs\u0018z\u0006i\fr]K_\u0003Y{\u001b\u000boW]f\u0017J\u0005\u0002T Wz";
      d[17] = "Zys\u000fTf\u00178z\u0002*8\u000eB+\u001eV!\u0006<~\u0000M?";
      d[18] = "\u00151+%\u0007wD-98>ʝ.ti3X/W7<?\u0006\u001e";
      d[19] = "\u0019\u0003\u0019\u001em\u0013@L\u001dS\u0000D$\u000bO\u0019zT\u001eUR\u001b9h\u001d]\u001aY<RC@\u0018\u001a\u0000";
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
               var12 = f(807808599456380L, 0L);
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
               var23 = f(807808599456380L, 0L);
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
               var23 = f(807808599456380L, 0L);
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
         if (var8 != 204 && var8 != 'j' && var8 != 'S' && var8 != 214) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'O') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'U') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 204) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'j') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'S') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_2E933F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
