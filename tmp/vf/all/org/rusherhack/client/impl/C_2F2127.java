package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_1011;
import net.minecraft.class_151;
import org.rusherhack.client.C_A49CA6;
import org.rusherhack.local.LocalAccess;

public final class C_2F2127 extends C_A49CA6 {
   private boolean Ǘ;
   private long ч;
   private static final long a = C_D10D50.a(-9090309725205405367L, 552712737027497539L, MethodHandles.lookup().lookupClass()).a(26922963813475L);
   private static final Object[] f = new Object[13];
   private static final String[] g = new String[13];

   public C_2F2127() {
      long var1 = a ^ 121536157588424L;
      int var10001 = 3 ^ 3;
      super();
      long var10003 = 867926715305544740L;
      var10003 = System.currentTimeMillis();
      long var10004 = 867586194764459746L;
      this.ч = var10003;
      boolean var4 = true;
      long var10002 = 867790156812196365L;
      this.Ǘ = (boolean)var10001;
   }

   @Override
   public void ƪ(class_1011 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_2F2127.a J
      // 03: ldc2_w 129269015302799
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -4229745999860446234
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 4
      // 19: ifnonnull 66
      // 1c: aload 0
      // 1d: ifnonnull 4e
      // 20: goto 30
      // 23: ldc2_w -4229807743145406885
      // 26: lload 2
      // 27: pop2
      // 28: pop2
      // 29: checkcast net/minecraft/class_151
      // 2c: invokestatic org/rusherhack/client/impl/C_2F2127.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2f: athrow
      // 30: aload 1
      // 31: bipush 3
      // 32: bipush 5
      // 33: iand
      // 34: dup
      // 35: dup
      // 36: pop2
      // 37: ldc2_w -4229977825045392566
      // 3a: lload 2
      // 3b: pop2
      // 3c: pop2
      // 3d: putfield org/rusherhack/client/impl/C_2F2127.Ǘ Z
      // 40: return
      // 41: ldc2_w -4229807743145406885
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: checkcast net/minecraft/class_151
      // 4a: invokestatic org/rusherhack/client/impl/C_2F2127.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4d: athrow
      // 4e: aload 1
      // 4f: dup
      // 50: aload 0
      // 51: invokespecial org/rusherhack/client/C_A49CA6.ƪ (Lnet/minecraft/class_1011;)V
      // 54: ldc2_w -4229894180548704925
      // 57: lload 2
      // 58: pop2
      // 59: pop2
      // 5a: invokestatic java/lang/System.currentTimeMillis ()J
      // 5d: ldc2_w -4229634226077882459
      // 60: lload 2
      // 61: pop2
      // 62: pop2
      // 63: putfield org/rusherhack/client/impl/C_2F2127.ч J
      // 66: return
   }

   static {
      b();
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      } else {
         Object var5 = f[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 25;
               case 1 -> 48;
               case 2 -> 56;
               case 3 -> 23;
               case 4 -> 42;
               case 5 -> 9;
               case 6 -> 31;
               case 7 -> 46;
               case 8 -> 52;
               case 9 -> 40;
               case 10 -> 0;
               case 11 -> 3;
               case 12 -> 63;
               case 13 -> 33;
               case 14 -> 30;
               case 15 -> 58;
               case 16 -> 61;
               case 17 -> 39;
               case 18 -> 29;
               case 19 -> 14;
               case 20 -> 50;
               case 21 -> 17;
               case 22 -> 57;
               case 23 -> 60;
               case 24 -> 18;
               case 25 -> 47;
               case 26 -> 59;
               case 27 -> 62;
               case 28 -> 21;
               case 29 -> 19;
               case 30 -> 20;
               case 31 -> 8;
               case 32 -> 35;
               case 33 -> 27;
               case 34 -> 55;
               case 35 -> 26;
               case 36 -> 38;
               case 37 -> 51;
               case 38 -> 6;
               case 39 -> 4;
               case 40 -> 45;
               case 41 -> 16;
               case 42 -> 36;
               case 43 -> 22;
               case 44 -> 44;
               case 45 -> 49;
               case 46 -> 11;
               case 47 -> 53;
               case 48 -> 12;
               case 49 -> 7;
               case 50 -> 24;
               case 51 -> 43;
               case 52 -> 10;
               case 53 -> 34;
               case 54 -> 32;
               case 55 -> 2;
               case 56 -> 1;
               case 57 -> 28;
               case 58 -> 13;
               case 59 -> 5;
               case 60 -> 37;
               case 61 -> 15;
               case 62 -> 54;
               default -> 41;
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

            g[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      f[0] = "5G|d\u0005p>Hm+xe,Roh";
      f[1] = long.class;
      g[1] = "java/lang/Long";
      f[2] = "WYd8_vKCfdEb[@-uAj]Ew8DnHG-ɜ";
      f[3] = boolean.class;
      g[3] = "java/lang/Boolean";
      f[4] = "P\u0015\u0010\u0017cgL\u000f\u0012Kys\\\fYZ}{Z\t\u0003\u0017x\u007fO\u000bYȐ";
      f[5] = "\u001b{7f\u001fA\u0010t&)bY\u0003s/`";
      f[6] = "\u0001n|V\fB\u0001nk\n\u0000M\u001b%k\u0014\u0000X\u001cT9MP";
      f[7] = "m\u0016\u001apM\u0007f\u0019\u000b?,\tm\u0012\u000fe";
      f[8] = "{P\f\u001b?\u001f\u007fX\u0011c/\f?A\u0019\u00058-$^\u0019&%\u0015!Z\u000fc:\u0000\u007fZ\u0014\b}L(;";
      f[9] = "zn\u0014#Hz\u007fw\u0016\"xƟC)K<\n0,a@6@";
      f[10] = "'PRo\u00175$\u000b\t/qm\u001c\u0000\u0018wMofBV\u007f\b\f";
      f[11] = ")F*)IB,_((y\u0012\u0010\u000778\u001f\b`[so\u001ex,B$4\t\bp\u0006s5y";
      f[12] = "_%tU\u0004PZ<vT4Хf&a\u0014U\n\ra-C";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4]);
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     f[var4] = var13;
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
               var12 = f(493235101726711L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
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
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(493235101726711L, 0L);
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
                     f[var4] = var19;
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
               var23 = f(493235101726711L, 0L);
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
         if (var8 != 217 && var8 != 'i' && var8 != 'z' && var8 != 234) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 205) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'D') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 217) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'i') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'z') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_2F2127" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
