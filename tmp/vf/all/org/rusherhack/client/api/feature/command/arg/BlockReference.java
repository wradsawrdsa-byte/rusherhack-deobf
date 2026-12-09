package org.rusherhack.client.api.feature.command.arg;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import net.minecraft.class_2248;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public record BlockReference() {
   private final class_2248[] ɺ;
   private final String ӷ;
   private static int Ã;
   private static final long a = C_D10D50.a(-2044298713706738523L, 3258979653770864054L, MethodHandles.lookup().lookupClass()).a(210204078747336L);
   private static final Object[] b = new Object[18];
   private static final String[] c = new String[18];

   public String description() {
      long var1 = a ^ 99170208844234L;
      long var10001 = 2719982681714475509L;
      return this.ӷ;
   }

   public static String $(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/command/arg/BlockReference.a J
      // 03: ldc2_w 24081372965694
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: bipush 2
      // 0c: bipush 5
      // 0d: ixor
      // 0e: bipush 4
      // 0f: ishl
      // 10: bipush 2
      // 11: bipush 5
      // 12: ixor
      // 13: ixor
      // 14: bipush 3
      // 15: bipush 5
      // 16: ixor
      // 17: bipush 4
      // 18: ishl
      // 19: bipush 2
      // 1a: bipush 5
      // 1b: ixor
      // 1c: bipush 3
      // 1d: bipush 1
      // 1e: ishr
      // 1f: ishl
      // 20: ixor
      // 21: bipush 5
      // 22: bipush 4
      // 23: ishl
      // 24: bipush 2
      // 25: bipush 5
      // 26: ixor
      // 27: ixor
      // 28: aload 5
      // 2a: checkcast java/lang/String
      // 2d: dup
      // 2e: astore 5
      // 30: ldc2_w 5137528849334561772
      // 33: lload 1
      // 34: pop2
      // 35: pop2
      // 36: invokevirtual java/lang/String.length ()I
      // 39: dup
      // 3a: newarray 5
      // 3c: bipush 1
      // 3d: dup
      // 3e: pop2
      // 3f: swap
      // 40: bipush 3
      // 41: bipush 5
      // 42: iand
      // 43: isub
      // 44: dup_x2
      // 45: istore 0
      // 46: astore 3
      // 47: istore 6
      // 49: dup_x2
      // 4a: pop
      // 4b: istore 4
      // 4d: pop
      // 4e: iflt a2
      // 51: aload 3
      // 52: aload 5
      // 54: iload 0
      // 55: dup_x1
      // 56: ldc2_w 5137973435854949560
      // 59: lload 1
      // 5a: pop2
      // 5b: pop2
      // 5c: invokevirtual java/lang/String.charAt (I)C
      // 5f: iinc 0 -1
      // 62: iload 4
      // 64: ixor
      // 65: i2c
      // 66: castore
      // 67: iload 0
      // 68: iflt a2
      // 6b: goto 7b
      // 6e: ldc2_w 5137594775594852528
      // 71: lload 1
      // 72: pop2
      // 73: pop2
      // 74: checkcast net/minecraft/class_151
      // 77: invokestatic org/rusherhack/client/api/feature/command/arg/BlockReference.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7a: athrow
      // 7b: aload 3
      // 7c: aload 5
      // 7e: iload 0
      // 7f: iinc 0 -1
      // 82: dup_x1
      // 83: ldc2_w 5137973435854949560
      // 86: lload 1
      // 87: pop2
      // 88: pop2
      // 89: invokevirtual java/lang/String.charAt (I)C
      // 8c: iload 6
      // 8e: ixor
      // 8f: i2c
      // 90: castore
      // 91: iload 0
      // 92: goto 4e
      // 95: ldc2_w 5137594775594852528
      // 98: lload 1
      // 99: pop2
      // 9a: pop2
      // 9b: checkcast net/minecraft/class_151
      // 9e: invokestatic org/rusherhack/client/api/feature/command/arg/BlockReference.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a1: athrow
      // a2: new java/lang/String
      // a5: dup
      // a6: aload 3
      // a7: invokespecial java/lang/String.<init> ([C)V
      // aa: areturn
   }

   public BlockReference(class_2248 var1) {
      long var2 = a ^ 64727098536494L;
      long var9 = 2188134267945668174L;
      int var10 = Ě();
      int var10004 = 4 ^ 5;
      class_2248[] var10002 = new class_2248[4 ^ 5];
      int var13 = 1;
      var13 = 2 & 5;
      boolean var10006 = true;
      var10002[var13] = var1;
      this(var10002, var1.method_9518().getString());
      int var4 = var10;

      try {
         var9 = 2187442359097778382L;
         if (!Setting.ϓ()) {
            var4++;
            long var12 = 2187874809438810258L;
            Ƌ(var4);
         }
      } catch (class_151 var5) {
         long var10001 = 2187702696669264288L;
         throw a(var5);
      }
   }

   public class_2248[] blocks() {
      long var1 = a ^ 35261334723416L;
      long var10001 = -5248197477597110611L;
      return this.ɺ;
   }

   public BlockReference(class_2248[] var1, String var2) {
      this.ɺ = var1;
      this.ӷ = var2;
   }

   public static void Ƌ(int var0) {
      Ã = var0;
   }

   public static int ɽ() {
      return Ã;
   }

   public static int Ě() {
      int var0 = ɽ();

      try {
         return var0 == 0 ? 78 : 0;
      } catch (class_151 var1) {
         throw a(var1);
      }
   }

   static {
      long var0 = a ^ 15440789270730L;
      a();
      long var10000 = 6681622569004010666L;
      if (Ě() == 0) {
         long var10001 = 6681319129902051958L;
         Ƌ(101);
      }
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
               case 0 -> 53;
               case 1 -> 25;
               case 2 -> 50;
               case 3 -> 10;
               case 4 -> 15;
               case 5 -> 9;
               case 6 -> 37;
               case 7 -> 13;
               case 8 -> 60;
               case 9 -> 42;
               case 10 -> 8;
               case 11 -> 30;
               case 12 -> 24;
               case 13 -> 35;
               case 14 -> 4;
               case 15 -> 26;
               case 16 -> 56;
               case 17 -> 1;
               case 18 -> 54;
               case 19 -> 57;
               case 20 -> 18;
               case 21 -> 58;
               case 22 -> 40;
               case 23 -> 29;
               case 24 -> 11;
               case 25 -> 2;
               case 26 -> 33;
               case 27 -> 63;
               case 28 -> 12;
               case 29 -> 34;
               case 30 -> 7;
               case 31 -> 5;
               case 32 -> 17;
               case 33 -> 20;
               case 34 -> 52;
               case 35 -> 0;
               case 36 -> 19;
               case 37 -> 61;
               case 38 -> 48;
               case 39 -> 36;
               case 40 -> 49;
               case 41 -> 21;
               case 42 -> 59;
               case 43 -> 28;
               case 44 -> 14;
               case 45 -> 27;
               case 46 -> 62;
               case 47 -> 16;
               case 48 -> 51;
               case 49 -> 38;
               case 50 -> 43;
               case 51 -> 3;
               case 52 -> 23;
               case 53 -> 31;
               case 54 -> 41;
               case 55 -> 6;
               case 56 -> 39;
               case 57 -> 45;
               case 58 -> 44;
               case 59 -> 32;
               case 60 -> 22;
               case 61 -> 46;
               case 62 -> 55;
               default -> 47;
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
      b[0] = "w\nx\u0006Cfk\u0010zZYr{\u00131K]z}\u0016k\u0006PcqVyMPgm\nz\u0006R|u\u0015~FU=y\nx\u0006s\u007fw\u001btzTu}\nzFRv";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = void.class;
      c[2] = "java/lang/Void";
      b[3] = "2`(\u0011cV\u0004E(\u0011t\n\bJ2Zt\u0014\b_5+%J]\u0014}";
      b[4] = "\u0003X(3C8\bW9|> \u001bP05";
      b[5] = char.class;
      c[5] = "java/lang/Character";
      b[6] = "25+O#T25<\u0013/[(~<\r/N/\u000fnT\u007f";
      b[7] = "'htS-\u0010;rv\u000f7\u0004+q=\u001e0\u0017-4`\u0018+\u0011!ttS\f\u0000<nz\u00138";
      b[8] = boolean.class;
      c[8] = "java/lang/Boolean";
      b[9] = "8K\u0010'\u007f03D\u0001h\u001e>8O\u00052";
      b[10] = " `6l\f)!#']Ÿ[ga';Z<y#2]";
      b[11] = "\u0012\u0015HISqD\u0013\u001aKh#H\u0002\u0002k\u0014HRQ\u0000DX/L\u0013\u0015\"TpY\u0017BO\u00023UPx";
      b[12] = "2\u0011Wo}93RF^rK3WR5k2>P\u0004:\u001bwrFU.bzu\u0010Z^";
      b[13] = "?\u0003M~)Ui\u0005\u001f|\u0012\bh\u001b\u0012irl\u007fG\u0005s\"\u000ba\u0005\u0010\u0015";
      b[14] = "g\u0003\u0017!37f@\u0006\u0010ǖE \u0002\u0006ve\">@\u0013\u0010l(e\\\u0010z>+cE~";
      b[15] = "F 1pD!Gc AɐSA}c(S3\u0007'#<";
      b[16] = "8g\u000f}\u0001\u0012ne\u0011kmΪ\u0004)Qt\u000b\u0000b'\u0016h\rq";
      b[17] = "\t\b14N\\\bK \u0005ӗ.\u000eMhn\u0013\u0017XK:l";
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
               var12 = b(697962748669027L, 0L);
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
               var23 = b(697962748669027L, 0L);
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
               var23 = b(697962748669027L, 0L);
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
         if (var8 != 164 && var8 != 'p' && var8 != 206 && var8 != 162) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'C') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 186) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 164) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'p') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 206) {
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
         throw new RuntimeException("org/rusherhack/client/api/feature/command/arg/BlockReference" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
