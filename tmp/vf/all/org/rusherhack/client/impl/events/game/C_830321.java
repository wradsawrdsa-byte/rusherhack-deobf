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
import net.minecraft.class_639;
import net.minecraft.class_642;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.local.LocalAccess;

public final class C_830321 extends Event {
   private final class_639 Š;
   private final class_642 ԏ;
   private static boolean ԋ;
   private static final long a = C_D10D50.a(5070865201523864786L, 234774408726905813L, MethodHandles.lookup().lookupClass()).a(83155234988451L);
   private static final Object[] b = new Object[16];
   private static final String[] d = new String[16];

   public class_642 Ɏ() {
      long var1 = a ^ 103555058292278L;
      long var10001 = -8296586391015134549L;
      return this.ԏ;
   }

   public C_830321(class_639 param1, class_642 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/events/game/C_830321.a J
      // 03: ldc2_w 22235757570735
      // 06: lxor
      // 07: lstore 3
      // 08: aload 0
      // 09: aload 2
      // 0a: astore 0
      // 0b: astore 2
      // 0c: ldc2_w 3478151808526901789
      // 0f: lload 3
      // 10: pop2
      // 11: pop2
      // 12: invokestatic org/rusherhack/client/impl/events/game/C_830321.ș ()Z
      // 15: aload 0
      // 16: aload 2
      // 17: dup_x1
      // 18: aload 1
      // 19: aload 2
      // 1a: invokespecial org/rusherhack/core/event/type/Event.<init> ()V
      // 1d: putfield org/rusherhack/client/impl/events/game/C_830321.Š Lnet/minecraft/class_639;
      // 20: putfield org/rusherhack/client/impl/events/game/C_830321.ԏ Lnet/minecraft/class_642;
      // 23: istore 5
      // 25: iload 5
      // 27: ifne 61
      // 2a: ldc2_w 3478377767392424243
      // 2d: lload 3
      // 2e: pop2
      // 2f: pop2
      // 30: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 33: ifeq 57
      // 36: goto 46
      // 39: ldc2_w 3478040785283928916
      // 3c: lload 3
      // 3d: pop2
      // 3e: pop2
      // 3f: checkcast net/minecraft/class_151
      // 42: invokestatic org/rusherhack/client/impl/events/game/C_830321.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 45: athrow
      // 46: bipush 0
      // 47: goto 58
      // 4a: ldc2_w 3478040785283928916
      // 4d: lload 3
      // 4e: pop2
      // 4f: pop2
      // 50: checkcast net/minecraft/class_151
      // 53: invokestatic org/rusherhack/client/impl/events/game/C_830321.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 56: athrow
      // 57: bipush 1
      // 58: ldc2_w 3478280801888250078
      // 5b: lload 3
      // 5c: pop2
      // 5d: pop2
      // 5e: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 61: return
   }

   public class_639 ȥ() {
      long var1 = a ^ 33336336868191L;
      long var10001 = 4158107680453028112L;
      return this.Š;
   }

   public static void ǹ(boolean var0) {
      ԋ = var0;
   }

   public static boolean ș() {
      return ԋ;
   }

   public static boolean Ԑ() {
      boolean var0 = ș();

      try {
         return !var0;
      } catch (class_151 var1) {
         throw a(var1);
      }
   }

   static {
      long var0 = a ^ 78841571942656L;
      b();
      long var10000 = -294058017896048198L;
      if (Ԑ()) {
         long var10001 = -294307462007880454L;
         ǹ(true);
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      } else {
         Object var5 = b[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 3;
               case 1 -> 4;
               case 2 -> 8;
               case 3 -> 9;
               case 4 -> 7;
               case 5 -> 51;
               case 6 -> 45;
               case 7 -> 46;
               case 8 -> 21;
               case 9 -> 14;
               case 10 -> 33;
               case 11 -> 20;
               case 12 -> 56;
               case 13 -> 36;
               case 14 -> 5;
               case 15 -> 19;
               case 16 -> 27;
               case 17 -> 11;
               case 18 -> 10;
               case 19 -> 6;
               case 20 -> 61;
               case 21 -> 60;
               case 22 -> 48;
               case 23 -> 29;
               case 24 -> 42;
               case 25 -> 28;
               case 26 -> 23;
               case 27 -> 39;
               case 28 -> 43;
               case 29 -> 24;
               case 30 -> 32;
               case 31 -> 62;
               case 32 -> 34;
               case 33 -> 0;
               case 34 -> 1;
               case 35 -> 30;
               case 36 -> 18;
               case 37 -> 26;
               case 38 -> 22;
               case 39 -> 37;
               case 40 -> 54;
               case 41 -> 52;
               case 42 -> 58;
               case 43 -> 47;
               case 44 -> 25;
               case 45 -> 2;
               case 46 -> 63;
               case 47 -> 40;
               case 48 -> 16;
               case 49 -> 49;
               case 50 -> 17;
               case 51 -> 12;
               case 52 -> 44;
               case 53 -> 59;
               case 54 -> 53;
               case 55 -> 41;
               case 56 -> 31;
               case 57 -> 35;
               case 58 -> 38;
               case 59 -> 50;
               case 60 -> 13;
               case 61 -> 55;
               case 62 -> 15;
               default -> 57;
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

            d[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      b[0] = "X\u0012#\u0012q\u007fD\b!NkkT\u000bj_ocR\u000e0\u0012jgG\fjYuoY\u00147\u0012dkZ\u0005jϞ";
      b[1] = "\u0006Gnq%g\u0006Gy-)h\u001c\fy3)}\u001b},lq";
      b[2] = "M4\u001fKUgQ.\u001d\u0017OsA-V\u0006H`Gh\u000b\u0000SfK(\u001fKtwV2\u0011\u000b@";
      b[3] = boolean.class;
      d[3] = "java/lang/Boolean";
      b[4] = void.class;
      d[4] = "java/lang/Void";
      b[5] = "R~a>7^R~vb;QH5v|;DOD$%k";
      b[6] = "!\u0001\u000e&\u001a\u007f!\u0001\u0019z\u0016p;J\u0019d\u0016e<;L<E";
      b[7] = "\u0018\u007f1c0h\u0013p ,Qf\u0018{$v";
      b[8] = "]\"\u0018K<\u000e\u001e|\u001d)ƩlZ#\u0019E:T\u0012q\u0013KXW^'\u001b\u0011h\u0002\u0004r\u0006)";
      b[9] = "(fS\u0015uYc?S\u0002\u000eƂ\u0011>V\u0017b\u0004)v\u0004\u001dlf*:R\u00156V\u007f`\u0007\b\u000e";
      b[10] = "\fgU9rDG>U.\tΠ5?P;e\u0019\rw\u00021k{";
      b[11] = "\u0000\u001e$|yTC@!\u001eԚ6\u0001\b/wxJP\n0y";
      b[12] = "jdBm]U):G\u000fԡ7meCc[\u000f%7Im9";
      b[13] = "GBrZE\u001c\u0004\u001cw8H~F\u00171WFG\u0018_3^!B@\u0015f_\u0018\u001c\b\u0017o8";
      b[14] = "6\u0016\"m\u0015\u0015uH'\u000fęwu\u001fan\u000f\t;\u0010+";
      b[15] = "\b\u001bFX\u001fCKEC:ɪ!\u000f\u001aGV\u0019\u0019GHMX{";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4]);
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = d[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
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
               var12 = f(554200480372371L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = d[var4];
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
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(554200480372371L, 0L);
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
               var23 = f(554200480372371L, 0L);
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
         if (var8 != 243 && var8 != 'f' && var8 != 252 && var8 != 'I') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 162) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 201) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 243) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'f') {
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
         throw new RuntimeException("org/rusherhack/client/impl/events/game/C_830321" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
