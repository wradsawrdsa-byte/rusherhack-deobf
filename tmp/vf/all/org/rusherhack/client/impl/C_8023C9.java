package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import org.rusherhack.local.LocalAccess;

public final class C_8023C9 extends Setting_68FECE {
   private static final long a = C_D10D50.a(7460067561265253766L, 3337069013739279898L, MethodHandles.lookup().lookupClass()).a(215056493034251L);
   private static final Object[] p = new Object[19];
   private static final String[] q = new String[19];

   @Override
   public boolean f(class_1297 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_8023C9.a J
      // 03: ldc2_w 17339883076154
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -3908223257773476923
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: ldc2_w -3907789755276990302
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 21: ldc2_w -3907743595158366084
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: invokevirtual net/minecraft/class_310.method_1560 ()Lnet/minecraft/class_1297;
      // 2a: ldc2_w -3908171781968924060
      // 2d: lload 2
      // 2e: pop2
      // 2f: pop2
      // 30: invokevirtual net/minecraft/class_1297.equals (Ljava/lang/Object;)Z
      // 33: aload 4
      // 35: ifnull b0
      // 38: ifeq ab
      // 3b: goto 4b
      // 3e: ldc2_w -3907907342127993006
      // 41: lload 2
      // 42: pop2
      // 43: pop2
      // 44: checkcast net/minecraft/class_151
      // 47: invokestatic org/rusherhack/client/impl/C_8023C9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4a: athrow
      // 4b: ldc2_w -3907789755276990302
      // 4e: lload 2
      // 4f: pop2
      // 50: pop2
      // 51: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 54: ldc2_w -3907562754016827471
      // 57: lload 2
      // 58: pop2
      // 59: pop2
      // 5a: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 5d: ldc2_w -3908059596803327682
      // 60: lload 2
      // 61: pop2
      // 62: pop2
      // 63: invokevirtual net/minecraft/class_315.method_31044 ()Lnet/minecraft/class_5498;
      // 66: ldc2_w -3907942811546427409
      // 69: lload 2
      // 6a: pop2
      // 6b: pop2
      // 6c: invokevirtual net/minecraft/class_5498.method_31034 ()Z
      // 6f: aload 4
      // 71: ifnull b0
      // 74: goto 84
      // 77: ldc2_w -3907907342127993006
      // 7a: lload 2
      // 7b: pop2
      // 7c: pop2
      // 7d: checkcast net/minecraft/class_151
      // 80: invokestatic org/rusherhack/client/impl/C_8023C9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 83: athrow
      // 84: ifeq ab
      // 87: goto 97
      // 8a: ldc2_w -3907907342127993006
      // 8d: lload 2
      // 8e: pop2
      // 8f: pop2
      // 90: checkcast net/minecraft/class_151
      // 93: invokestatic org/rusherhack/client/impl/C_8023C9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 96: athrow
      // 97: bipush 3
      // 98: bipush 2
      // 99: ishr
      // 9a: bipush 1
      // 9b: dup
      // 9c: pop2
      // 9d: ireturn
      // 9e: ldc2_w -3907907342127993006
      // a1: lload 2
      // a2: pop2
      // a3: pop2
      // a4: checkcast net/minecraft/class_151
      // a7: invokestatic org/rusherhack/client/impl/C_8023C9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // aa: athrow
      // ab: aload 1
      // ac: aload 0
      // ad: invokespecial org/rusherhack/client/impl/Setting_68FECE.f (Lnet/minecraft/class_1297;)Z
      // b0: ireturn
   }

   public C_8023C9(Module_45F40C var1, String var2, String var3) {
      super(var2, var3);
   }

   static {
      f();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int u(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (q[var4] != null) {
         return var4;
      } else {
         Object var5 = p[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 6;
               case 1 -> 17;
               case 2 -> 31;
               case 3 -> 20;
               case 4 -> 42;
               case 5 -> 36;
               case 6 -> 32;
               case 7 -> 55;
               case 8 -> 26;
               case 9 -> 54;
               case 10 -> 56;
               case 11 -> 5;
               case 12 -> 28;
               case 13 -> 50;
               case 14 -> 52;
               case 15 -> 11;
               case 16 -> 14;
               case 17 -> 43;
               case 18 -> 25;
               case 19 -> 22;
               case 20 -> 35;
               case 21 -> 49;
               case 22 -> 3;
               case 23 -> 4;
               case 24 -> 38;
               case 25 -> 0;
               case 26 -> 23;
               case 27 -> 48;
               case 28 -> 45;
               case 29 -> 8;
               case 30 -> 29;
               case 31 -> 33;
               case 32 -> 7;
               case 33 -> 37;
               case 34 -> 40;
               case 35 -> 30;
               case 36 -> 1;
               case 37 -> 57;
               case 38 -> 47;
               case 39 -> 63;
               case 40 -> 19;
               case 41 -> 60;
               case 42 -> 16;
               case 43 -> 39;
               case 44 -> 21;
               case 45 -> 34;
               case 46 -> 44;
               case 47 -> 2;
               case 48 -> 24;
               case 49 -> 62;
               case 50 -> 61;
               case 51 -> 9;
               case 52 -> 18;
               case 53 -> 59;
               case 54 -> 12;
               case 55 -> 51;
               case 56 -> 27;
               case 57 -> 46;
               case 58 -> 41;
               case 59 -> 53;
               case 60 -> 15;
               case 61 -> 10;
               case 62 -> 58;
               default -> 13;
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

            q[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void f() {
      p[0] = "ak`\nH\bakwVD\u0007{ wHD\u0012|Q%\u0016\u001cV";
      p[1] = "JyQG[SAv@\b:]J}DR";
      p[2] = boolean.class;
      q[2] = "java/lang/Boolean";
      p[3] = "\u0004f6\f\u001a\u0006\u0018|4P\u0000\u0012\b\u007f\u007fA\u0004\u001a\u000ez%\f\u0001\u001e\u001bx\u007f͒";
      p[4] = "\u0016wz\u0002b\u0001\u001dxkM\u001f\u0019\u000e\u007fb\u0004";
      p[5] = "\u0019}\fs\u001e\r\u0019}\u001b/\u0012\u0002\u00036\u001b1\u0012\u0017\u0004GKlC";
      p[6] = "/cIv\n\"/c^*\u0006-5(^4\u000682Y\u000eiR";
      p[7] = "Pi'q\u007f\u0018Ls%-e\f\\pn<a\u0004Zu4qd\u0000Ownː";
      p[8] = "\u001fWu=-H\u001fWba!G\u0005\u001cb\u007f!R\u0002m0&q";
      p[9] = "@<=?4\u0001@<*c8\u000eZw*}8\u001b]\u0006|%`P";
      p[10] = "\u0007:y\u0001F5\u001b {]\\!\u000b#0LX)\r&j\u0001U0\u0001fYC[\"\t$m";
      p[11] = "$xs*6\u001b#%jmG\u000f~qt|\u0010X!-(\u0010{\u0003\"e!b-\u0019{e";
      p[12] = "hE\u001e\u0017I\n5G\u001c\u0013;\u001aU@GR\u0007\u0003d\u0013S[Ysh\u0019\u001bVKB;\r\u0012\b;";
      p[13] = "F,0*d}\u00135? \u0016w\u00157 )zECrxu*\u0012A4?6phA{$0\u0016";
      p[14] = "(wg\\\u0013p/*~\u001bbo~od\u0001\u000e]*.:^be|w~\t\u0003x-s\u0004";
      p[15] = ";\u000b=1\u000f;9\u0004%b11ok{oRnu\u0011|2K)";
      p[16] = "Zf}\u0006*\u0010G7y|(\bH`}\u0007EH\u0004q&\u000e(A\u000bws||\u000eJq\u007f\u0006|AQw\u0019";
      p[17] = "|y\u0000Z\u0017\u0001!,\u001aPnԳFy\u0004M\u0013\u000163ER\u0000|";
      p[18] = "8\u0010\u001dZ\f7n\nDZ= i\u000e@DQ\u0012?K\u0018\u001f\u0001E:\u0015PGO*o\f_M=";
   }

   private static Class v(long var0, long var2) {
      Class var5 = null;
      int var4 = u(var0, var2);
      Object var6 = p[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(q[var4]);
            p[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field k(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field l(Class var0, String var1, Class var2) {
      Field var3 = k(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = l(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field w(long var0, long var2) {
      int var4 = u(var0, var2);
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = q[var4];
         int var7 = var6.indexOf(8);
         Class var8 = v(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = v(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = k(var12, var10, var11);
            if (var13 != null) {
               p[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = l(var14[var15], var10, var11);
                  if (var13 != null) {
                     p[var4] = var13;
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
               var12 = v(128926427627207L, 0L);
            }
         }
      }
   }

   private static Method k(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method l(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = k(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = l(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method x(long var0, long var2) {
      int var4 = u(var0, var2);
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = q[var4];
         int var7 = var6.indexOf(8);
         Class var8 = v(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = v(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = k(var23, var10, var15, var13, var14);
            if (var26 != null) {
               p[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = v(128926427627207L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = l(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     p[var4] = var19;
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
               var23 = v(128926427627207L, 0L);
            }
         }
      }
   }

   private static MethodHandle f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'A' && var8 != 'H' && var8 != 192 && var8 != 'O') {
            var11 = x(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'd') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 238) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = w(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'A') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'H') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 192) {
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

   private static Object f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = f(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite g(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("f".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_8023C9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
