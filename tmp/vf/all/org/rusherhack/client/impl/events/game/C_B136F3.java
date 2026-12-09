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
import org.rusherhack.core.event.type.Event;
import org.rusherhack.local.LocalAccess;

public abstract class C_B136F3 extends Event {
   private final class_304 ր;
   private static boolean Ŏ;
   private static final long a = C_D10D50.a(-7268824428510182887L, 6588487125378396579L, MethodHandles.lookup().lookupClass()).a(25210043405842L);
   private static final Object[] d = new Object[12];
   private static final String[] e = new String[12];

   public class_304 Ŷ() {
      long var1 = a ^ 83277882950470L;
      long var10001 = -2842439441582717797L;
      return this.ր;
   }

   public C_B136F3(class_304 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/events/game/C_B136F3.a J
      // 03: ldc2_w 42663110862804
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: aload 1
      // 0a: astore 0
      // 0b: astore 1
      // 0c: ldc2_w 4332208366008016148
      // 0f: lload 2
      // 10: pop2
      // 11: pop2
      // 12: invokestatic org/rusherhack/client/impl/events/game/C_B136F3.ʤ ()Z
      // 15: aload 0
      // 16: aload 1
      // 17: dup_x1
      // 18: invokespecial org/rusherhack/core/event/type/Event.<init> ()V
      // 1b: putfield org/rusherhack/client/impl/events/game/C_B136F3.ր Lnet/minecraft/class_304;
      // 1e: istore 4
      // 20: ldc2_w 4332290494172972018
      // 23: lload 2
      // 24: pop2
      // 25: pop2
      // 26: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 29: ifne 5c
      // 2c: iload 4
      // 2e: ifeq 52
      // 31: goto 41
      // 34: ldc2_w 4331612805122644353
      // 37: lload 2
      // 38: pop2
      // 39: pop2
      // 3a: checkcast net/minecraft/class_151
      // 3d: invokestatic org/rusherhack/client/impl/events/game/C_B136F3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 40: athrow
      // 41: bipush 0
      // 42: goto 53
      // 45: ldc2_w 4331612805122644353
      // 48: lload 2
      // 49: pop2
      // 4a: pop2
      // 4b: checkcast net/minecraft/class_151
      // 4e: invokestatic org/rusherhack/client/impl/events/game/C_B136F3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 51: athrow
      // 52: bipush 1
      // 53: ldc2_w 4332373185077303984
      // 56: lload 2
      // 57: pop2
      // 58: pop2
      // 59: invokestatic org/rusherhack/client/impl/events/game/C_B136F3.ľ (Z)V
      // 5c: return
   }

   public static void ľ(boolean var0) {
      Ŏ = var0;
   }

   public static boolean д() {
      return Ŏ;
   }

   public static boolean ʤ() {
      boolean var0 = д();

      try {
         return !var0;
      } catch (class_151 var1) {
         throw a(var1);
      }
   }

   static {
      long var0 = a ^ 23374502391518L;
      b();
      long var10000 = 3825010743017346078L;
      if (!ʤ()) {
         long var10001 = 3825137156419867578L;
         ľ(true);
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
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
               case 0 -> 50;
               case 1 -> 53;
               case 2 -> 5;
               case 3 -> 48;
               case 4 -> 32;
               case 5 -> 23;
               case 6 -> 62;
               case 7 -> 27;
               case 8 -> 35;
               case 9 -> 39;
               case 10 -> 52;
               case 11 -> 13;
               case 12 -> 25;
               case 13 -> 3;
               case 14 -> 26;
               case 15 -> 63;
               case 16 -> 16;
               case 17 -> 43;
               case 18 -> 38;
               case 19 -> 20;
               case 20 -> 60;
               case 21 -> 37;
               case 22 -> 46;
               case 23 -> 1;
               case 24 -> 10;
               case 25 -> 19;
               case 26 -> 58;
               case 27 -> 12;
               case 28 -> 55;
               case 29 -> 15;
               case 30 -> 9;
               case 31 -> 17;
               case 32 -> 24;
               case 33 -> 56;
               case 34 -> 59;
               case 35 -> 34;
               case 36 -> 4;
               case 37 -> 6;
               case 38 -> 28;
               case 39 -> 33;
               case 40 -> 57;
               case 41 -> 18;
               case 42 -> 41;
               case 43 -> 7;
               case 44 -> 47;
               case 45 -> 51;
               case 46 -> 45;
               case 47 -> 2;
               case 48 -> 61;
               case 49 -> 44;
               case 50 -> 8;
               case 51 -> 54;
               case 52 -> 29;
               case 53 -> 22;
               case 54 -> 42;
               case 55 -> 0;
               case 56 -> 49;
               case 57 -> 31;
               case 58 -> 21;
               case 59 -> 36;
               case 60 -> 11;
               case 61 -> 30;
               case 62 -> 14;
               default -> 40;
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
      d[0] = "^fy$~>B|{xd*R\u007f0i`\"Tzj$e&Ax0oz._`m$k*\\q0\u058c";
      d[1] = boolean.class;
      e[1] = "java/lang/Boolean";
      d[2] = void.class;
      e[2] = "java/lang/Void";
      d[3] = "\u001aKG|&R\u001aKP *]\u0000\u0000P>*H\u0007q\u0000b\u007f";
      d[4] = "3\\\u0012}>!3\\\u0005!2.)\u0017\u0005?2;.fWfb";
      d[5] = "YO\u0019iB%EU\u001b5X1UVP$_\"S\u0013\r\"D$_S\u0019ic5BI\u0017)W";
      d[6] = "$j3:\u0001F/e\"u`H$n&/";
      d[7] = "\u0000Hu#.g\u0000\u0015pY\"\u001c\u0004\u0011t(*xD\u0007$=K'VG:8/g@\u0017/Y";
      d[8] = "\t/\u0018\u0006c&\tr\u001d|ʪ]\u000f'EFkfR FA\u0006";
      d[9] = "|\u001c$ 2\\|\u0004seKϠG^vzqV|\u0003qyv;";
      d[10] = ";c\u0007$A\u007f;>\u0002^Ē\u0004=kZdI?`lYc$={!Hf[?g2\u0007^";
      d[11] = ".U%%}\u001f.\b _\u0590d+Y`3|\u0007(T#9";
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
               var12 = f(479438324347229L, 0L);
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
               var23 = f(479438324347229L, 0L);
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
               var23 = f(479438324347229L, 0L);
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
         if (var8 != 238 && var8 != 't' && var8 != 199 && var8 != 226) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 239) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'x') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 238) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 't') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 199) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/events/game/C_B136F3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
