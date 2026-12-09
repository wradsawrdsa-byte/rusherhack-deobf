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
import net.minecraft.class_2338;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3726;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public final class C_8ADD44 extends EventCancellable {
   private final class_2338 ʦ;
   private final class_2680 ʡ;
   private class_265 Ņ;
   private final class_3726 ϖ;
   private static final long a = C_D10D50.a(-4979883641970671265L, 8946490288940758005L, MethodHandles.lookup().lookupClass()).a(140055191718085L);
   private static final Object[] b = new Object[20];
   private static final String[] e = new String[20];

   public class_2338 Р() {
      long var1 = a ^ 31254725513857L;
      long var10001 = 2708864545241806864L;
      return this.ʦ;
   }

   public class_3726 Ļ() {
      long var1 = a ^ 29659233314222L;
      long var10001 = 1351039280448222792L;
      return this.ϖ;
   }

   public C_8ADD44(class_2338 param1, class_2680 param2, class_3726 param3, class_265 param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/events/game/C_8ADD44.a J
      // 03: ldc2_w 66811575710354
      // 06: lxor
      // 07: lstore 5
      // 09: aload 0
      // 0a: aload 4
      // 0c: astore 0
      // 0d: astore 4
      // 0f: ldc2_w 5008885917781758697
      // 12: lload 5
      // 14: pop2
      // 15: pop2
      // 16: invokestatic org/rusherhack/client/impl/events/game/C_ED5F54.j ()[Lorg/rusherhack/core/setting/Setting;
      // 19: aload 0
      // 1a: aload 4
      // 1c: dup_x1
      // 1d: aload 3
      // 1e: aload 2
      // 1f: aload 4
      // 21: dup_x1
      // 22: aload 1
      // 23: aload 4
      // 25: invokespecial org/rusherhack/core/event/type/EventCancellable.<init> ()V
      // 28: putfield org/rusherhack/client/impl/events/game/C_8ADD44.ʦ Lnet/minecraft/class_2338;
      // 2b: putfield org/rusherhack/client/impl/events/game/C_8ADD44.ʡ Lnet/minecraft/class_2680;
      // 2e: putfield org/rusherhack/client/impl/events/game/C_8ADD44.ϖ Lnet/minecraft/class_3726;
      // 31: ldc2_w 5008971444809676109
      // 34: lload 5
      // 36: pop2
      // 37: pop2
      // 38: putfield org/rusherhack/client/impl/events/game/C_8ADD44.Ņ Lnet/minecraft/class_265;
      // 3b: astore 7
      // 3d: aload 7
      // 3f: ifnull 7d
      // 42: ldc2_w 5009249899097843869
      // 45: lload 5
      // 47: pop2
      // 48: pop2
      // 49: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 4c: ifeq 72
      // 4f: goto 60
      // 52: ldc2_w 5009014651928094881
      // 55: lload 5
      // 57: pop2
      // 58: pop2
      // 59: checkcast net/minecraft/class_151
      // 5c: invokestatic org/rusherhack/client/impl/events/game/C_8ADD44.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5f: athrow
      // 60: bipush 0
      // 61: goto 73
      // 64: ldc2_w 5009014651928094881
      // 67: lload 5
      // 69: pop2
      // 6a: pop2
      // 6b: checkcast net/minecraft/class_151
      // 6e: invokestatic org/rusherhack/client/impl/events/game/C_8ADD44.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 71: athrow
      // 72: bipush 1
      // 73: ldc2_w 5009152884900161406
      // 76: lload 5
      // 78: pop2
      // 79: pop2
      // 7a: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 7d: return
   }

   public class_2680 ϗ() {
      long var1 = a ^ 90846785148667L;
      long var10001 = 7056520340038348519L;
      return this.ʡ;
   }

   public void à(class_265 var1) {
      long var2 = a ^ 105638356954130L;
      long var10002 = 6558134056741350349L;
      this.Ņ = var1;
   }

   public class_265 ы() {
      long var1 = a ^ 6010236477317L;
      long var10001 = 7535728654912493658L;
      return this.Ņ;
   }

   static {
      c();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      } else {
         Object var5 = b[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 47;
               case 1 -> 62;
               case 2 -> 29;
               case 3 -> 12;
               case 4 -> 9;
               case 5 -> 15;
               case 6 -> 1;
               case 7 -> 3;
               case 8 -> 36;
               case 9 -> 57;
               case 10 -> 58;
               case 11 -> 45;
               case 12 -> 14;
               case 13 -> 4;
               case 14 -> 22;
               case 15 -> 8;
               case 16 -> 43;
               case 17 -> 50;
               case 18 -> 48;
               case 19 -> 35;
               case 20 -> 61;
               case 21 -> 28;
               case 22 -> 20;
               case 23 -> 2;
               case 24 -> 63;
               case 25 -> 56;
               case 26 -> 24;
               case 27 -> 49;
               case 28 -> 37;
               case 29 -> 6;
               case 30 -> 46;
               case 31 -> 18;
               case 32 -> 11;
               case 33 -> 39;
               case 34 -> 33;
               case 35 -> 13;
               case 36 -> 42;
               case 37 -> 59;
               case 38 -> 41;
               case 39 -> 44;
               case 40 -> 51;
               case 41 -> 25;
               case 42 -> 52;
               case 43 -> 30;
               case 44 -> 17;
               case 45 -> 23;
               case 46 -> 31;
               case 47 -> 10;
               case 48 -> 21;
               case 49 -> 0;
               case 50 -> 16;
               case 51 -> 7;
               case 52 -> 60;
               case 53 -> 55;
               case 54 -> 19;
               case 55 -> 32;
               case 56 -> 27;
               case 57 -> 26;
               case 58 -> 54;
               case 59 -> 40;
               case 60 -> 38;
               case 61 -> 5;
               case 62 -> 34;
               default -> 53;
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

   private static void c() {
      b[0] = "?j=\u0000DU#p?\\^A3stMZI5v.\u0000_M ttK@E>l)\u0000QA=}tΒ";
      b[1] = "BcvV0IBca\n<FX(a\u0014<S_Y0Ne\u0010";
      b[2] = ">Kc\u0005\u0014I>KtY\u0018F$\u0000tG\u0018S#q%\u0018J\u0018";
      b[3] = "?\\0g\u00050?\\';\t?%\u0017'%\t*\"fw~Zo";
      b[4] = "\u007f\u0018\u0013Ln\u0018\u007f\u0018\u0004\u0010b\u0017eS\u0004\u000eb\u0002b\"UT6";
      b[5] = "\fnb\u00168C\fnuJ4L\u0016%uT4Y\u0011T'\rd";
      b[6] = "\u0014YJC5\u0013\bCH\u001f/\u0007\u0018@\u0003\u000e(\u0014\u001e\u0005^\b3\u0012\u0012EJC\u0014\u0003\u000f_D\u0003 ";
      b[7] = boolean.class;
      e[7] = "java/lang/Boolean";
      b[8] = "<\u0010\u0000?v8 \n\u0002cl,0\tIrh$6\f\u0013?m #\u000eItr(=\u0016\u0014?c,>\u0007Iý";
      b[9] = "t}\t\u0012j+]D\u0015\bhwGP\u0005\u000b#f@C\u0003N~`[E\u000f\u000ej+|T\u0012\u0014dkH\n";
      b[10] = void.class;
      e[10] = "java/lang/Void";
      b[11] = "7\u0007O!+y<\b^nJw7\u0003Z4";
      b[12] = "X\u0017l\u000eG\u0011X\tc\u0011-\neKtFF\u0003_\u000fk\n\u0013h";
      b[13] = "\n@\n\u0013SW\u001dFPlų*V\u0001\rW^DUD\u0007\u000b";
      b[14] = "\u000b,9dC\u0018\u001c*c\u001bGeVgfb^\u0007\u0017j`}.^\u001c-$kL\u001f\u0011+;\u001b";
      b[15] = "@_\u007f^'\u0018WY%!Δe\u001c\u0004zE+\tFTuS";
      b[16] = "#Sa4~#tSer\u0004Ʃ\u001f\u0012fa9r%Q;r;M!^'18wq\u0016a4\u0004";
      b[17] = "aP3\u007f*}6P79Pψ]\u00114*m,gRi9o\u0013";
      b[18] = "\u000b#\bL\u0006&\u001c%R3˂[\u0011'\u0015K\u0014a\r \u0017";
      b[19] = "HL\u000eVC\u001b_JT)ʀf\u0017\t\u0006R@\fS\u0015\u0011D";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4]);
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = e[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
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
               var12 = j(786629320247973L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = e[var4];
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
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(786629320247973L, 0L);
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
               var23 = j(786629320247973L, 0L);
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
         if (var8 != 228 && var8 != 207 && var8 != 238 && var8 != 214) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'K') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 232) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 228) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 207) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 238) {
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
         throw new RuntimeException("org/rusherhack/client/impl/events/game/C_8ADD44" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
