package org.rusherhack.core.notification.type;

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
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.local.LocalAccess;

public abstract class Notification {
   private final String Ҝ;
   private final NotificationType ȶ;
   private final int Р;
   private static String Ѯ;
   private static final long e = C_D10D50.a(-1088560316757099509L, 2370984944420186399L, MethodHandles.lookup().lookupClass()).a(237245986701068L);
   private static final Object[] l = new Object[16];
   private static final String[] m = new String[16];

   public NotificationType getType() {
      long var1 = e ^ 87160077885422L;
      long var10001 = 4790665504240520570L;
      return this.ȶ;
   }

   public Notification(String var1, NotificationType var2, int var3) {
      this.Ҝ = var1;
      this.ȶ = var2;
      this.Р = var3;
   }

   public Notification(String var1, NotificationType var2) {
      this(var1, var2, var2.getTypeID());
   }

   public int getID() {
      long var1 = e ^ 85424085608733L;
      long var10001 = 8397160006031553799L;
      return this.Р;
   }

   public String getText() {
      long var1 = e ^ 453336468028L;
      long var10001 = -2906668132273812139L;
      return this.Ҝ;
   }

   public static String $(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/notification/type/Notification.e J
      // 03: ldc2_w 63623866558551
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: bipush 2
      // 0c: bipush 3
      // 0d: ishl
      // 0e: bipush 4
      // 0f: ixor
      // 10: bipush 4
      // 11: bipush 3
      // 12: ishl
      // 13: bipush 3
      // 14: ixor
      // 15: bipush 5
      // 16: bipush 4
      // 17: ishl
      // 18: bipush 4
      // 19: bipush 2
      // 1a: bipush 3
      // 1b: ixor
      // 1c: ishl
      // 1d: ixor
      // 1e: aload 5
      // 20: checkcast java/lang/String
      // 23: dup
      // 24: astore 5
      // 26: ldc2_w 8485796160729641477
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: invokevirtual java/lang/String.length ()I
      // 2f: dup
      // 30: newarray 5
      // 32: bipush 1
      // 33: dup
      // 34: pop2
      // 35: swap
      // 36: bipush 5
      // 37: bipush 2
      // 38: ishr
      // 39: isub
      // 3a: dup_x2
      // 3b: istore 0
      // 3c: astore 3
      // 3d: istore 6
      // 3f: dup_x2
      // 40: pop
      // 41: istore 4
      // 43: pop
      // 44: iflt 98
      // 47: aload 3
      // 48: aload 5
      // 4a: iload 0
      // 4b: dup_x1
      // 4c: ldc2_w 8485700481899778485
      // 4f: lload 1
      // 50: pop2
      // 51: pop2
      // 52: invokevirtual java/lang/String.charAt (I)C
      // 55: iinc 0 -1
      // 58: iload 4
      // 5a: ixor
      // 5b: i2c
      // 5c: castore
      // 5d: iload 0
      // 5e: iflt 98
      // 61: goto 71
      // 64: ldc2_w 8485655729919675710
      // 67: lload 1
      // 68: pop2
      // 69: pop2
      // 6a: checkcast net/minecraft/class_151
      // 6d: invokestatic org/rusherhack/core/notification/type/Notification.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 70: athrow
      // 71: aload 3
      // 72: aload 5
      // 74: iload 0
      // 75: iinc 0 -1
      // 78: dup_x1
      // 79: ldc2_w 8485700481899778485
      // 7c: lload 1
      // 7d: pop2
      // 7e: pop2
      // 7f: invokevirtual java/lang/String.charAt (I)C
      // 82: iload 6
      // 84: ixor
      // 85: i2c
      // 86: castore
      // 87: iload 0
      // 88: goto 44
      // 8b: ldc2_w 8485655729919675710
      // 8e: lload 1
      // 8f: pop2
      // 90: pop2
      // 91: checkcast net/minecraft/class_151
      // 94: invokestatic org/rusherhack/core/notification/type/Notification.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 97: athrow
      // 98: new java/lang/String
      // 9b: dup
      // 9c: aload 3
      // 9d: invokespecial java/lang/String.<init> ([C)V
      // a0: areturn
   }

   public static void Ŏ(String var0) {
      Ѯ = var0;
   }

   public static String Ի() {
      return Ѯ;
   }

   static {
      long var0 = e ^ 96859659951483L;
      a();
      long var10000 = -9155902241714294951L;
      if (Ի() == null) {
         long var10001 = -9156290180575022408L;
         Ŏ("gz0IO");
      }
   }

   private static class_151 d(class_151 var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (m[var4] != null) {
         return var4;
      } else {
         Object var5 = l[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 59;
               case 1 -> 36;
               case 2 -> 49;
               case 3 -> 7;
               case 4 -> 55;
               case 5 -> 61;
               case 6 -> 14;
               case 7 -> 24;
               case 8 -> 63;
               case 9 -> 48;
               case 10 -> 4;
               case 11 -> 26;
               case 12 -> 3;
               case 13 -> 1;
               case 14 -> 53;
               case 15 -> 54;
               case 16 -> 5;
               case 17 -> 28;
               case 18 -> 23;
               case 19 -> 31;
               case 20 -> 34;
               case 21 -> 21;
               case 22 -> 58;
               case 23 -> 8;
               case 24 -> 16;
               case 25 -> 50;
               case 26 -> 35;
               case 27 -> 25;
               case 28 -> 40;
               case 29 -> 42;
               case 30 -> 13;
               case 31 -> 62;
               case 32 -> 60;
               case 33 -> 30;
               case 34 -> 12;
               case 35 -> 10;
               case 36 -> 33;
               case 37 -> 22;
               case 38 -> 47;
               case 39 -> 6;
               case 40 -> 15;
               case 41 -> 56;
               case 42 -> 29;
               case 43 -> 51;
               case 44 -> 17;
               case 45 -> 39;
               case 46 -> 57;
               case 47 -> 37;
               case 48 -> 32;
               case 49 -> 19;
               case 50 -> 11;
               case 51 -> 43;
               case 52 -> 9;
               case 53 -> 38;
               case 54 -> 20;
               case 55 -> 45;
               case 56 -> 46;
               case 57 -> 18;
               case 58 -> 44;
               case 59 -> 27;
               case 60 -> 0;
               case 61 -> 41;
               case 62 -> 2;
               default -> 52;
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

            m[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      l[0] = "@vk<G\u0016\\li`]\u0002Lo\"qZ\u0011J*b}A\nImosA\n@j\"fL\u0013J*B}A\nImosA\n@j";
      l[1] = int.class;
      m[1] = "java/lang/Integer";
      l[2] = "[]Hm;>[]_171A\u0016_/7$Fg\rvg";
      l[3] = "PqD?{=[~Up\u0006%Hy\\9";
      l[4] = char.class;
      m[4] = "java/lang/Character";
      l[5] = void.class;
      m[5] = "java/lang/Void";
      l[6] = "\u007f0U\r9Gc*WQ#Ss)\u001c@$@ul\\L?[v+QB?[\u007f,\u001cm$Fy$[@*Fy-\\w2Bu";
      l[7] = "B)awYNI&p88@B-tb";
      l[8] = "H\u0011c5v}LI9Y$F\u001eLmd5>Y\u0013{!H\u007fEE;$08\u001aS~Y";
      l[9] = "\u0015\u0003>\rV$\u0013\u001ay\u0001.1O\u000e|#RZ\u0016X|\u0001\u0010bA\t6Q.`_\u0003=\u0007Lf_\u000bcj";
      l[10] = "o9^=sNi \u00191\u000bT8;\t&k0lb\u001c15\b;3Va\u000b";
      l[11] = ".L24\t'*\u0014hXԄ\u001c{\u0017o?Ob}\u000e(37";
      l[12] = "p,]I\u0013%tt\u0007%ū\u001e%w\u0000BU`#nGN-%}x\\J\u0015'q#W%";
      l[13] = "\u0005tB1Mv\u0001,\u0018]ӧMP/\u001f:\u000b3V6X6";
      l[14] = "^\"\u0016\u0017SzZzL{ɓA\ra\u000bJ\b-\n%OD";
      l[15] = "\u007fd[VL0{<\u0001:њ\u000b)dDQL3~5\u000e\u0001";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = l[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(m[var4]);
            l[var4] = var5;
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = m[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               l[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     l[var4] = var13;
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
               var12 = b(539479172485582L, 0L);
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = m[var4];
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
               l[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(539479172485582L, 0L);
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
                     l[var4] = var19;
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
               var23 = b(539479172485582L, 0L);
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
         if (var8 != 229 && var8 != 'J' && var8 != 253 && var8 != 203) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'm') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'f') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 229) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'J') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 253) {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/core/notification/type/Notification" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
