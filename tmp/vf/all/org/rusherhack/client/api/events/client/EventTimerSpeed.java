package org.rusherhack.client.api.events.client;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.local.LocalAccess;

public final class EventTimerSpeed extends Event {
   private boolean ї;
   private float ÿ;
   private static final long a = C_D10D50.a(-717344554837248633L, -2560377390708934645L, MethodHandles.lookup().lookupClass()).a(202206318540549L);
   private static final Object[] b = new Object[15];
   private static final String[] d = new String[15];

   public float getSpeed() {
      long var1 = a ^ 97877146048659L;
      long var10001 = 4158458558772855523L;
      return this.ÿ;
   }

   public boolean shouldOverrideTimer() {
      long var1 = a ^ 24142130835473L;
      long var10001 = 5851980130669903397L;
      return this.ї;
   }

   public void setOverrideTimer(boolean var1) {
      long var2 = a ^ 43144779301673L;
      long var10002 = 2453997957950098717L;
      this.ї = var1;
   }

   public void setSpeed(float var1) {
      long var2 = a ^ 94734858806339L;
      long var10002 = -4222723698843959757L;
      this.ÿ = var1;
   }

   public EventTimerSpeed(float param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/events/client/EventTimerSpeed.a J
      // 03: ldc2_w 102665965992700
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: fload 1
      // 0a: fstore 0
      // 0b: astore 1
      // 0c: ldc2_w 6619142433477838164
      // 0f: lload 2
      // 10: pop2
      // 11: pop2
      // 12: invokestatic org/rusherhack/client/api/events/client/EventUpdate.ɝ ()[I
      // 15: fload 0
      // 16: aload 1
      // 17: dup_x1
      // 18: bipush 3
      // 19: bipush 3
      // 1a: ixor
      // 1b: aload 1
      // 1c: invokespecial org/rusherhack/core/event/type/Event.<init> ()V
      // 1f: bipush 1
      // 20: dup
      // 21: pop2
      // 22: ldc2_w 6618919565432075464
      // 25: lload 2
      // 26: pop2
      // 27: pop2
      // 28: putfield org/rusherhack/client/api/events/client/EventTimerSpeed.ї Z
      // 2b: ldc2_w 6618836101966438540
      // 2e: lload 2
      // 2f: pop2
      // 30: pop2
      // 31: putfield org/rusherhack/client/api/events/client/EventTimerSpeed.ÿ F
      // 34: astore 4
      // 36: aload 4
      // 38: ifnull 72
      // 3b: ldc2_w 6618672086056380937
      // 3e: lload 2
      // 3f: pop2
      // 40: pop2
      // 41: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 44: ifeq 68
      // 47: goto 57
      // 4a: ldc2_w 6619085832327434600
      // 4d: lload 2
      // 4e: pop2
      // 4f: pop2
      // 50: checkcast net/minecraft/class_151
      // 53: invokestatic org/rusherhack/client/api/events/client/EventTimerSpeed.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 56: athrow
      // 57: bipush 0
      // 58: goto 69
      // 5b: ldc2_w 6619085832327434600
      // 5e: lload 2
      // 5f: pop2
      // 60: pop2
      // 61: checkcast net/minecraft/class_151
      // 64: invokestatic org/rusherhack/client/api/events/client/EventTimerSpeed.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 67: athrow
      // 68: bipush 1
      // 69: ldc2_w 6618742217983201678
      // 6c: lload 2
      // 6d: pop2
      // 6e: pop2
      // 6f: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 72: return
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
               case 0 -> 41;
               case 1 -> 0;
               case 2 -> 58;
               case 3 -> 45;
               case 4 -> 59;
               case 5 -> 33;
               case 6 -> 20;
               case 7 -> 2;
               case 8 -> 51;
               case 9 -> 12;
               case 10 -> 6;
               case 11 -> 44;
               case 12 -> 27;
               case 13 -> 36;
               case 14 -> 40;
               case 15 -> 42;
               case 16 -> 1;
               case 17 -> 48;
               case 18 -> 26;
               case 19 -> 38;
               case 20 -> 47;
               case 21 -> 32;
               case 22 -> 57;
               case 23 -> 35;
               case 24 -> 15;
               case 25 -> 54;
               case 26 -> 17;
               case 27 -> 25;
               case 28 -> 63;
               case 29 -> 53;
               case 30 -> 16;
               case 31 -> 39;
               case 32 -> 29;
               case 33 -> 50;
               case 34 -> 7;
               case 35 -> 21;
               case 36 -> 28;
               case 37 -> 11;
               case 38 -> 24;
               case 39 -> 55;
               case 40 -> 5;
               case 41 -> 19;
               case 42 -> 34;
               case 43 -> 10;
               case 44 -> 3;
               case 45 -> 62;
               case 46 -> 43;
               case 47 -> 13;
               case 48 -> 52;
               case 49 -> 9;
               case 50 -> 46;
               case 51 -> 49;
               case 52 -> 37;
               case 53 -> 22;
               case 54 -> 23;
               case 55 -> 30;
               case 56 -> 56;
               case 57 -> 61;
               case 58 -> 31;
               case 59 -> 14;
               case 60 -> 18;
               case 61 -> 60;
               case 62 -> 4;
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
      b[0] = "\b0f]\u001c/\u0014*d\u0001\u0006;\u0004)/\u0010\u00023\u0002,u]\u000f*\u000eld\u0005\u000b4\u00131/\u0010\u00023\u0002,u]+,\u0002,u'\u00077\u00020R\u0003\u000b?\u0003";
      b[1] = float.class;
      d[1] = "java/lang/Float";
      b[2] = boolean.class;
      d[2] = "java/lang/Boolean";
      b[3] = "\u0019\u00109[ 1\u0019\u0010.\u0007,>\u0003[.\u0019,+\u0004*|@|";
      b[4] = "+j\u007f?\rW7p}c\u0017C's6r\u0010P!6kt\u000bV-v\u007f?,G0lq\u007f\u0018";
      b[5] = "VX}\u0012c\u0001JB\u007fNy\u0015ZA4_}\u001d\\Dn\u0012p\u0004P\u0004\u007fJt\u001aMY4_}\u001d\\Dn\u0012T\u0002\\Dnia\u0010X^\u007f";
      b[6] = "\"8";
      b[7] = void.class;
      d[7] = "java/lang/Void";
      b[8] = "{\u0010\u0012y~3p\u001f\u00036\u001f={\u0014\u0007l";
      b[9] = "P])\u001c?i^A~uЙ\t\tLj\u001a>6YSwM";
      b[10] = "/X|\u0001Ni~\u001fv^2ɗ\u0014\u0019{\u0015S{tX8\u0005L\u0002";
      b[11] = "I_UpvKGC\u0002\u0019f+\u0013T\u0016 k\u0013I\r\fz\u000f\u0011OKV}7K\u0016Q\f\u0019";
      b[12] = " 1uVq{pm%\u0003\u0000Ƨ\u001b26Do;$b)Y8C&1uBp8 6%G\u0000";
      b[13] = "C5\u0004PT*\u0013iT\u0005%ωx6GBJjGfX_\u001d\u0012";
      b[14] = "^\fVo\u0010(P\u0010\u0001\u0006\u009eH\u0007ZRc\u0014sQ\u0010\u0016i";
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
               var12 = f(594420198451553L, 0L);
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
               var23 = f(594420198451553L, 0L);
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
               var23 = f(594420198451553L, 0L);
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
         if (var8 != 'W' && var8 != 'p' && var8 != 241 && var8 != 204) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'R') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'E') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'W') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'p') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 241) {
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
         throw new RuntimeException("org/rusherhack/client/api/events/client/EventTimerSpeed" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
