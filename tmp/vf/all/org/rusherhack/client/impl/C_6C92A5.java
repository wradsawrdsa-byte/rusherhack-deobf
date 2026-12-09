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
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.local.LocalAccess;

public final class C_6C92A5 extends C_C07718 {
   private static final long b = C_D10D50.a(6156709820300157342L, 4131227819743632144L, MethodHandles.lookup().lookupClass()).a(50763876955804L);
   private static final Object[] m = new Object[13];
   private static final String[] u = new String[13];

   public C_6C92A5(C_CFB5BB var1, PanelHandlerBase var2, String var3) {
      super(var2, var3);
      this.ʛ = var1;
   }

   @Override
   public boolean isHovered(double param1, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_6C92A5.b J
      // 03: ldc2_w 32124260623870
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w 6892406549747724934
      // 0c: lload 5
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/impl/C_964CFF.Ǧ ()I
      // 13: istore 7
      // 15: aload 0
      // 16: iload 7
      // 18: ifeq 60
      // 1b: ldc2_w 6892327259466925587
      // 1e: lload 5
      // 20: pop2
      // 21: pop2
      // 22: getfield org/rusherhack/client/impl/C_6C92A5.ʛ Lorg/rusherhack/client/impl/C_CFB5BB;
      // 25: ldc2_w 6892558370961257729
      // 28: lload 5
      // 2a: pop2
      // 2b: pop2
      // 2c: getfield org/rusherhack/client/impl/C_CFB5BB.Ҁ Lorg/rusherhack/client/impl/C_801BC5;
      // 2f: ldc2_w 6892442528999144820
      // 32: lload 5
      // 34: pop2
      // 35: pop2
      // 36: getfield org/rusherhack/client/impl/C_801BC5.ʳ Lorg/rusherhack/client/api/ui/ElementBase;
      // 39: aload 0
      // 3a: if_acmpne 93
      // 3d: goto 4e
      // 40: ldc2_w 6892215441311753798
      // 43: lload 5
      // 45: pop2
      // 46: pop2
      // 47: checkcast net/minecraft/class_151
      // 4a: invokestatic org/rusherhack/client/impl/C_6C92A5.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4d: athrow
      // 4e: aload 0
      // 4f: goto 60
      // 52: ldc2_w 6892215441311753798
      // 55: lload 5
      // 57: pop2
      // 58: pop2
      // 59: checkcast net/minecraft/class_151
      // 5c: invokestatic org/rusherhack/client/impl/C_6C92A5.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5f: athrow
      // 60: dload 1
      // 61: dload 3
      // 62: invokespecial org/rusherhack/client/impl/C_C07718.isHovered (DD)Z
      // 65: iload 7
      // 67: ifeq 97
      // 6a: ifeq 93
      // 6d: goto 7e
      // 70: ldc2_w 6892215441311753798
      // 73: lload 5
      // 75: pop2
      // 76: pop2
      // 77: checkcast net/minecraft/class_151
      // 7a: invokestatic org/rusherhack/client/impl/C_6C92A5.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7d: athrow
      // 7e: bipush 3
      // 7f: bipush 1
      // 80: ishr
      // 81: dup
      // 82: dup
      // 83: pop2
      // 84: ireturn
      // 85: ldc2_w 6892215441311753798
      // 88: lload 5
      // 8a: pop2
      // 8b: pop2
      // 8c: checkcast net/minecraft/class_151
      // 8f: invokestatic org/rusherhack/client/impl/C_6C92A5.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 92: athrow
      // 93: bipush 0
      // 94: bipush 1
      // 95: dup
      // 96: pop2
      // 97: ireturn
   }

   static {
      c();
   }

   private static class_151 e(class_151 var0) {
      return var0;
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (u[var4] != null) {
         return var4;
      } else {
         Object var5 = m[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 17;
               case 1 -> 46;
               case 2 -> 0;
               case 3 -> 9;
               case 4 -> 5;
               case 5 -> 32;
               case 6 -> 24;
               case 7 -> 37;
               case 8 -> 31;
               case 9 -> 27;
               case 10 -> 39;
               case 11 -> 8;
               case 12 -> 11;
               case 13 -> 57;
               case 14 -> 6;
               case 15 -> 19;
               case 16 -> 23;
               case 17 -> 1;
               case 18 -> 4;
               case 19 -> 33;
               case 20 -> 50;
               case 21 -> 13;
               case 22 -> 61;
               case 23 -> 18;
               case 24 -> 36;
               case 25 -> 45;
               case 26 -> 40;
               case 27 -> 59;
               case 28 -> 16;
               case 29 -> 55;
               case 30 -> 25;
               case 31 -> 29;
               case 32 -> 35;
               case 33 -> 30;
               case 34 -> 49;
               case 35 -> 62;
               case 36 -> 14;
               case 37 -> 20;
               case 38 -> 38;
               case 39 -> 12;
               case 40 -> 48;
               case 41 -> 21;
               case 42 -> 43;
               case 43 -> 56;
               case 44 -> 53;
               case 45 -> 52;
               case 46 -> 26;
               case 47 -> 41;
               case 48 -> 47;
               case 49 -> 10;
               case 50 -> 15;
               case 51 -> 44;
               case 52 -> 58;
               case 53 -> 22;
               case 54 -> 34;
               case 55 -> 42;
               case 56 -> 28;
               case 57 -> 60;
               case 58 -> 7;
               case 59 -> 3;
               case 60 -> 51;
               case 61 -> 63;
               case 62 -> 54;
               default -> 2;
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

            u[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      m[0] = "\f\u0005\"\u0000\rw\u0010\u001f \\\u0017c\u0000\u001ckM\u0013k\u0006\u00191\u0000\u0016o\u0013\u001bkш";
      m[1] = "`w\u0011\u001bJ\u000b|m\u0013GP\u001flnXVT\u0017jk\u0002\u001bQ\u0013\u007fiXу";
      m[2] = "\u00143yKN3\b){\u0017T'\u0018*0\u0006P/\u001e/jKU+\u000b-0ӯ";
      m[3] = int.class;
      u[3] = "java/lang/Integer";
      m[4] = "hyAw\b\u0007hyV+\u0004\br2V5\u0004\u001duC\u0004lT";
      m[5] = "[,ei%\tG6g5?\u001dW5,$;\u0015Q0vi>\u0011D2,ѡ";
      m[6] = "}%=U98a??\t#,q<t\u0018'$w9.U*={y/\u0012e\b~27\u001e%9P6)\u001e";
      m[7] = "||\u000f<\u001e^ws\u001es\u007fP|x\u001a)";
      m[8] = "8\u000e{$y|*\t{Vʕ\u001ao\u001f99t <\u001fl2";
      m[9] = "W+[!-'E,[S?A\u0002o[:59\u0005bC+Rz\u0005+J4*}\b3[S";
      m[10] = "V`0qzrPeas\u0019ʯm';ca(\u0014v7f&";
      m[11] = "[\u0005;F1hXY4\u0011LǪbR6J7a\u0019\u0019:E(\u0004";
      m[12] = "\u001f|W~L4L|\u0002u>҆&.\u0016qEm@(\u0013 G";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = m[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(u[var4]);
            m[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = h(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = u[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               m[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     m[var4] = var13;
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
               var12 = n(525585690520924L, 0L);
            }
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = h(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = u[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = g(var23, var10, var15, var13, var14);
            if (var26 != null) {
               m[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(525585690520924L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = h(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     m[var4] = var19;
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
               var23 = n(525585690520924L, 0L);
            }
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 201 && var8 != 222 && var8 != 'H' && var8 != 243) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'B') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 211) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 201) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 222) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'H') {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite f(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_6C92A5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
