package org.rusherhack.client.impl.events.game;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import net.minecraft.class_304;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class C_3EE415 extends C_B136F3 {
   private boolean պ;
   private static final long b = C_D10D50.a(7135779255996848525L, -3785194754352112643L, MethodHandles.lookup().lookupClass()).a(151685152584553L);
   private static final Object[] g = new Object[12];
   private static final String[] i = new String[12];

   public C_3EE415(class_304 param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/events/game/C_3EE415.b J
      // 03: ldc2_w 135657141876766
      // 06: lxor
      // 07: lstore 3
      // 08: aload 0
      // 09: iload 2
      // 0a: istore 0
      // 0b: astore 2
      // 0c: ldc2_w 414555854937431298
      // 0f: lload 3
      // 10: pop2
      // 11: pop2
      // 12: invokestatic org/rusherhack/client/impl/events/game/C_B136F3.ʤ ()Z
      // 15: iload 0
      // 16: aload 2
      // 17: dup_x1
      // 18: aload 1
      // 19: invokespecial org/rusherhack/client/impl/events/game/C_B136F3.<init> (Lnet/minecraft/class_304;)V
      // 1c: ldc2_w 415200292703953557
      // 1f: lload 3
      // 20: pop2
      // 21: pop2
      // 22: putfield org/rusherhack/client/impl/events/game/C_3EE415.պ Z
      // 25: istore 5
      // 27: iload 5
      // 29: ifne 63
      // 2c: ldc2_w 415343572645038719
      // 2f: lload 3
      // 30: pop2
      // 31: pop2
      // 32: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 35: ifeq 59
      // 38: goto 48
      // 3b: ldc2_w 415456706251567080
      // 3e: lload 3
      // 3f: pop2
      // 40: pop2
      // 41: checkcast net/minecraft/class_151
      // 44: invokestatic org/rusherhack/client/impl/events/game/C_3EE415.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 47: athrow
      // 48: bipush 0
      // 49: goto 5a
      // 4c: ldc2_w 415456706251567080
      // 4f: lload 3
      // 50: pop2
      // 51: pop2
      // 52: checkcast net/minecraft/class_151
      // 55: invokestatic org/rusherhack/client/impl/events/game/C_3EE415.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 58: athrow
      // 59: bipush 1
      // 5a: ldc2_w 415268418714384110
      // 5d: lload 3
      // 5e: pop2
      // 5f: pop2
      // 60: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 63: return
   }

   public boolean ѓ() {
      long var1 = b ^ 41500614540694L;
      long var10001 = -9202181523520723171L;
      return this.պ;
   }

   public void Ļ(boolean var1) {
      long var2 = b ^ 130439987480115L;
      long var10002 = -293266465092592456L;
      this.պ = var1;
   }

   static {
      c();
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = g[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 26;
               case 1 -> 6;
               case 2 -> 60;
               case 3 -> 44;
               case 4 -> 34;
               case 5 -> 57;
               case 6 -> 3;
               case 7 -> 33;
               case 8 -> 56;
               case 9 -> 46;
               case 10 -> 37;
               case 11 -> 29;
               case 12 -> 12;
               case 13 -> 19;
               case 14 -> 28;
               case 15 -> 40;
               case 16 -> 61;
               case 17 -> 15;
               case 18 -> 53;
               case 19 -> 45;
               case 20 -> 38;
               case 21 -> 35;
               case 22 -> 25;
               case 23 -> 5;
               case 24 -> 54;
               case 25 -> 16;
               case 26 -> 27;
               case 27 -> 10;
               case 28 -> 2;
               case 29 -> 31;
               case 30 -> 22;
               case 31 -> 42;
               case 32 -> 39;
               case 33 -> 18;
               case 34 -> 51;
               case 35 -> 63;
               case 36 -> 8;
               case 37 -> 52;
               case 38 -> 1;
               case 39 -> 47;
               case 40 -> 13;
               case 41 -> 41;
               case 42 -> 55;
               case 43 -> 58;
               case 44 -> 43;
               case 45 -> 11;
               case 46 -> 9;
               case 47 -> 30;
               case 48 -> 0;
               case 49 -> 7;
               case 50 -> 20;
               case 51 -> 32;
               case 52 -> 49;
               case 53 -> 23;
               case 54 -> 48;
               case 55 -> 62;
               case 56 -> 36;
               case 57 -> 21;
               case 58 -> 59;
               case 59 -> 17;
               case 60 -> 24;
               case 61 -> 14;
               case 62 -> 50;
               default -> 4;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      g[0] = "I\u001dT\u001alIU\u0007VFv]E\u0004\u001dWrUC\u0001G\u001awQV\u0003\u001dQhYH\u001b@\u001ay]K\n\u001dֲ";
      g[1] = boolean.class;
      i[1] = "java/lang/Boolean";
      g[2] = "y\u0005YU\u0007pe\u001f[\t\u001ddu\u001c\u0010\u0018\u0019ls\u0019JU\u001chf\u001b\u0010\u001e\u0003`x\u0003MU\u0012d{\u0012\u0010?";
      g[3] = "t\u00172I\u0013bh\r0\u0015\tvx\u000e{\u0004\u000ee~K&\u0002\u0015cr\u000b2I2ro\u0011<\t\u0006";
      g[4] = void.class;
      i[4] = "java/lang/Void";
      g[5] = "wYXI\u000f\u0014wYO\u0015\u0003\u001bm\u0012O\u000b\u0003\u000ejc\u001dRS";
      g[6] = "_1D+$\u0014T>UdE\u001a_5Q>";
      g[7] = "\r N \u001fEAk_Zʉ7M4\u001a>\u001fJ\u0000;YZ";
      g[8] = "\u007f3g`X\u0016\"'ow(՜F-r<L\u0014;`}\u007f";
      g[9] = "\u001d}!w\"uY&zy^ǳ'n%?:-Z#*|^,\u001cp|e`,M#\u007f\u0006";
      g[10] = "A\"nu\u001cm\u0005y5{`ϔ{1j=\u00045\u0006|e~`";
      g[11] = "\u0016v\"\u0007L9Kb*\u0010<k/#,S\u0003hDv\"[D\u0001\u0014fc]UjAhk\u001a<";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            g[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = f(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               g[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     g[var4] = var13;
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
               var12 = j(469905881194671L, 0L);
            }
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = f(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = e(var23, var10, var15, var13, var14);
            if (var26 != null) {
               g[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(469905881194671L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = f(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     g[var4] = var19;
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
               var23 = j(469905881194671L, 0L);
            }
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 251 && var8 != 194 && var8 != 252 && var8 != 'P') {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 253) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'D') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 251) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 194) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 252) {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/events/game/C_3EE415" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
