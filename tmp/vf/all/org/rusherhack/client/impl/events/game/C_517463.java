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
import net.minecraft.class_640;
import net.minecraft.class_742;
import net.minecraft.class_8685;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.local.LocalAccess;

public final class C_517463 extends Event {
   private final class_640 ʌ;
   private class_8685 ҵ;
   private final class_742 ģ;
   private boolean Ժ;
   private static final long a = C_D10D50.a(3622290807819986106L, -4563712099642988072L, MethodHandles.lookup().lookupClass()).a(216450835021222L);
   private static final Object[] b = new Object[19];
   private static final String[] d = new String[19];

   public C_517463(class_8685 param1, class_742 param2, class_640 param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/events/game/C_517463.a J
      // 03: ldc2_w 45063479888914
      // 06: lxor
      // 07: lstore 4
      // 09: aload 0
      // 0a: aload 3
      // 0b: astore 0
      // 0c: astore 3
      // 0d: ldc2_w 449860306779309313
      // 10: lload 4
      // 12: pop2
      // 13: pop2
      // 14: invokestatic org/rusherhack/client/impl/events/game/C_EA0288.ɝ ()[I
      // 17: aload 0
      // 18: aload 3
      // 19: dup_x1
      // 1a: aload 2
      // 1b: aload 1
      // 1c: aload 3
      // 1d: dup_x1
      // 1e: bipush 3
      // 1f: bipush 4
      // 20: iand
      // 21: aload 3
      // 22: invokespecial org/rusherhack/core/event/type/Event.<init> ()V
      // 25: bipush 1
      // 26: dup
      // 27: pop2
      // 28: ldc2_w 448405429796393783
      // 2b: lload 4
      // 2d: pop2
      // 2e: pop2
      // 2f: putfield org/rusherhack/client/impl/events/game/C_517463.Ժ Z
      // 32: ldc2_w 448514206071086407
      // 35: lload 4
      // 37: pop2
      // 38: pop2
      // 39: putfield org/rusherhack/client/impl/events/game/C_517463.ҵ Lnet/minecraft/class_8685;
      // 3c: putfield org/rusherhack/client/impl/events/game/C_517463.ģ Lnet/minecraft/class_742;
      // 3f: putfield org/rusherhack/client/impl/events/game/C_517463.ʌ Lnet/minecraft/class_640;
      // 42: astore 6
      // 44: aload 6
      // 46: ifnull 84
      // 49: ldc2_w 450313905763855212
      // 4c: lload 4
      // 4e: pop2
      // 4f: pop2
      // 50: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 53: ifeq 79
      // 56: goto 67
      // 59: ldc2_w 450033192011188362
      // 5c: lload 4
      // 5e: pop2
      // 5f: pop2
      // 60: checkcast net/minecraft/class_151
      // 63: invokestatic org/rusherhack/client/impl/events/game/C_517463.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 66: athrow
      // 67: bipush 0
      // 68: goto 7a
      // 6b: ldc2_w 450033192011188362
      // 6e: lload 4
      // 70: pop2
      // 71: pop2
      // 72: checkcast net/minecraft/class_151
      // 75: invokestatic org/rusherhack/client/impl/events/game/C_517463.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 78: athrow
      // 79: bipush 1
      // 7a: ldc2_w 449996760589831288
      // 7d: lload 4
      // 7f: pop2
      // 80: pop2
      // 81: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 84: return
   }

   public void Ǌ(class_8685 var1) {
      long var2 = a ^ 128862205153414L;
      int var10001 = 3 & 5;
      long var10004 = -7301130473557343789L;
      this.ҵ = var1;
      boolean var10003 = true;
      long var10002 = -7301087526060666973L;
      this.Ժ = (boolean)var10001;
   }

   public boolean խ() {
      long var1 = a ^ 139378852257409L;
      long var10001 = 6100785828862263716L;
      return this.Ժ;
   }

   public class_640 ʬ() {
      long var1 = a ^ 22855628641524L;
      long var10001 = 6834322342534112555L;
      return this.ʌ;
   }

   public class_8685 Ѹ() {
      long var1 = a ^ 136979301920237L;
      long var10001 = -1745666970696368968L;
      return this.ҵ;
   }

   public class_742 բ() {
      long var1 = a ^ 32418777558906L;
      long var10001 = 7300757457118342138L;
      return this.ģ;
   }

   static {
      b();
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
               case 0 -> 49;
               case 1 -> 21;
               case 2 -> 47;
               case 3 -> 62;
               case 4 -> 3;
               case 5 -> 55;
               case 6 -> 26;
               case 7 -> 59;
               case 8 -> 1;
               case 9 -> 4;
               case 10 -> 11;
               case 11 -> 9;
               case 12 -> 58;
               case 13 -> 63;
               case 14 -> 33;
               case 15 -> 43;
               case 16 -> 28;
               case 17 -> 10;
               case 18 -> 37;
               case 19 -> 16;
               case 20 -> 54;
               case 21 -> 23;
               case 22 -> 34;
               case 23 -> 56;
               case 24 -> 32;
               case 25 -> 46;
               case 26 -> 6;
               case 27 -> 40;
               case 28 -> 30;
               case 29 -> 45;
               case 30 -> 39;
               case 31 -> 41;
               case 32 -> 17;
               case 33 -> 31;
               case 34 -> 42;
               case 35 -> 14;
               case 36 -> 48;
               case 37 -> 61;
               case 38 -> 5;
               case 39 -> 7;
               case 40 -> 60;
               case 41 -> 22;
               case 42 -> 57;
               case 43 -> 35;
               case 44 -> 0;
               case 45 -> 29;
               case 46 -> 38;
               case 47 -> 50;
               case 48 -> 20;
               case 49 -> 25;
               case 50 -> 18;
               case 51 -> 44;
               case 52 -> 15;
               case 53 -> 53;
               case 54 -> 52;
               case 55 -> 19;
               case 56 -> 51;
               case 57 -> 24;
               case 58 -> 27;
               case 59 -> 13;
               case 60 -> 2;
               case 61 -> 36;
               case 62 -> 12;
               default -> 8;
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
      b[0] = "Rot\u001e^GNuvBDS^v=S@[Xsg\u001eE_Mq=UZWSi`\u001eKSPx=ʺ";
      b[1] = ",,C{~r,,T'r}6gT9rh1\u0016\u0001a#";
      b[2] = "}\u00013HsJ}\u0001$\u0014\u007fEgJ$\n\u007fP`;pR,";
      b[3] = "\u0019:Ok\u0016y\u0005 M7\fm\u0015#\u0006&\u000b~\u0013f[ \u0010x\u001f&Ok7i\u0002<A+\u0003";
      b[4] = boolean.class;
      d[4] = "java/lang/Boolean";
      b[5] = "7N?\u0010\tn+T=L\u0013z;Wv]\u0017r=R,\u0010\u0012v(Pv[\r~6H+\u0010\u001cz5Yvϩ";
      b[6] = "9/";
      b[7] = void.class;
      d[7] = "java/lang/Void";
      b[8] = "?;\u001e\u0010b&?;\tLn)%p\tRn<\"\u0001[\u000b>";
      b[9] = "8T\u00143e'8T\u0003oi(\"\u001f\u0003qi=%nX+0{";
      b[10] = ".yJG)O%v[\bHA.}_R";
      b[11] = "\u0012Lu`\u0013*GI8z/ԗ(M?`FgQ\ncaR\u0016";
      b[12] = "WOy\b>\u0007\u0016\u000fg\u0014@ȣl\u0003b\u0014-\u0010\u0007A:\u0000qv";
      b[13] = "\u0003\u000b\n\u0000D\u000f\u0015XWx˽b\u0013^RH\u0006\u0007\r\u0015R";
      b[14] = "&\fJ\u00187\u0000s\t\u0007\u0002\u000bǘ\u001c\r\u0000\u0018bMeJ\\\u0019v<!TW@3\u0002y\u0006[\r\u000b";
      b[15] = "w\u0014Z:_aaG\u0007B\u000b\f#\u0007\u00040]wr\u0007\u001a?b1c\u001e\u0012}\u0019`c\u0000\u001dB";
      b[16] = "[u/N<\fM&r6Գa\t p_p\u0018N|qK";
      b[17] = "N%\u0004\u0017\u0019\u0015XvYoҙx\u00190[\u0004C\u0007U{\u0007_";
      b[18] = "w5s69{af.Nį\u0016'4sv=s%7p#";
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
               var12 = f(716281037985997L, 0L);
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
               var23 = f(716281037985997L, 0L);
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
               var23 = f(716281037985997L, 0L);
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
         if (var8 != 'y' && var8 != 239 && var8 != 226 && var8 != 201) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 194) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'K') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'y') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 239) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 226) {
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
         throw new RuntimeException("org/rusherhack/client/impl/events/game/C_517463" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
