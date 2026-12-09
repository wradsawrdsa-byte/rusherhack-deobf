package org.rusherhack.client.api.system;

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
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_3965;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public interface IRotationManager {
   long a = C_D10D50.a(-7269224321120843144L, 2194924500308606571L, MethodHandles.lookup().lookupClass()).a(52372109740565L);
   Object[] c = new Object[19];
   String[] d = new String[19];

   default void updateRotation(class_2338 var1, float var2) {
      long var3 = a ^ 75643612734690L;
      a<"Ø">(this, var1, null, var2, 2255402562134847224L, var3);
   }

   boolean isLookingAt(class_1297 var1);

   void updateRotation(float var1, float var2, float var3);

   void updateRotation(class_2338 var1, class_2350 var2, float var3);

   void updateRotation(class_1297 var1, float var2);

   class_3965 getLookRaycast(class_2338 var1);

   boolean isLookingAt(class_2338 var1, class_2350 var2);

   default void updateRotation(class_2338 var1) {
      long var2 = a ^ 42346009137216L;
      a<"Ø">(this, var1, 180.0F, -6057886450947984389L, var2);
   }

   default void updateRotation(class_1297 var1) {
      long var2 = a ^ 134937449712434L;
      a<"Ø">(this, var1, 180.0F, 8114192396979190805L, var2);
   }

   default void updateRotation(float var1, float var2) {
      long var3 = a ^ 66463085983085L;
      long var10004 = -3547888739485286483L;
      this.updateRotation(var1, var2, 180.0F);
   }

   default boolean isLookingAt(class_3965 var1, boolean var2) {
      long var3 = a ^ 106010809786581L;
      class_3965 var6 = var1;
      IRotationManager var7 = this;

      IRotationManager var8;
      class_2338 var10001;
      try {
         var8 = var7;
         var10001 = a<"Ø">(var6, 6592019844440062080L, var3);
         if (var2) {
            return a<"Ø">(var7, var10001, a<"Ø">(var6, 6592192656883507648L, var3), 6592423897113718358L, var3);
         }
      } catch (class_151 var5) {
         throw a<"C">(var5, 6591771652361530425L, var3);
      }

      return a<"Ø">(var8, var10001, null, 6592423897113718358L, var3);
   }

   default boolean isLookingAt(class_2338 var1) {
      long var2 = a ^ 40400085954738L;
      return a<"Ø">(this, var1, null, 800438210545008177L, var2);
   }

   default boolean isLookingAt(class_3965 var1) {
      long var2 = a ^ 27406910984399L;
      int var10004 = 2 ^ 3;
      return a<"Ø">(this, var1, (boolean)(2 ^ 3), 3125677164343919288L, var2);
   }

   void updateRotation(class_3965 var1, float var2);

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
         Object var5 = c[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 7;
               case 1 -> 51;
               case 2 -> 46;
               case 3 -> 54;
               case 4 -> 31;
               case 5 -> 25;
               case 6 -> 61;
               case 7 -> 8;
               case 8 -> 17;
               case 9 -> 45;
               case 10 -> 43;
               case 11 -> 57;
               case 12 -> 38;
               case 13 -> 23;
               case 14 -> 41;
               case 15 -> 35;
               case 16 -> 60;
               case 17 -> 12;
               case 18 -> 24;
               case 19 -> 32;
               case 20 -> 21;
               case 21 -> 59;
               case 22 -> 33;
               case 23 -> 28;
               case 24 -> 29;
               case 25 -> 36;
               case 26 -> 13;
               case 27 -> 37;
               case 28 -> 14;
               case 29 -> 58;
               case 30 -> 56;
               case 31 -> 9;
               case 32 -> 42;
               case 33 -> 39;
               case 34 -> 26;
               case 35 -> 4;
               case 36 -> 49;
               case 37 -> 22;
               case 38 -> 0;
               case 39 -> 30;
               case 40 -> 40;
               case 41 -> 20;
               case 42 -> 16;
               case 43 -> 27;
               case 44 -> 53;
               case 45 -> 2;
               case 46 -> 6;
               case 47 -> 11;
               case 48 -> 44;
               case 49 -> 1;
               case 50 -> 50;
               case 51 -> 48;
               case 52 -> 52;
               case 53 -> 34;
               case 54 -> 10;
               case 55 -> 18;
               case 56 -> 19;
               case 57 -> 15;
               case 58 -> 5;
               case 59 -> 63;
               case 60 -> 62;
               case 61 -> 55;
               case 62 -> 3;
               default -> 47;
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
      c[0] = "c\u000b/JK%\u007f\u0011-\u0016Q1o\u0012f\u0007U9i\u0017<JX eW;\u001dJ$i\u0014f-k?x\u0018<\rV>A\u0018&\u0005^5~";
      c[1] = "3KLTiK3K[\beD)\u0000[\u0016eQ.q\u000bC2\u0017";
      c[2] = boolean.class;
      d[2] = "java/lang/Boolean";
      c[3] = "e\u0019j\u0019=Me\u0019}E1B\u007fR}[1Wx#,\u0004c\u001c";
      c[4] = float.class;
      d[4] = "java/lang/Float";
      c[5] = void.class;
      d[5] = "java/lang/Void";
      c[6] = "!\u007f\b$;\f!\u007f\u001fx7\u0003;4\u001ff7\u0016<EN9cU";
      c[7] = "!\u001b+!y\u0003!\u001b<}u\f;P<cu\u0019<!n=-]";
      c[8] = "oLq\"\u0011\u001boLf~\u001d\u0014u\u0007f`\u001d\u0001rv49M";
      c[9] = "TG\u001b\"|5_H\nm\u001d;TC\u000e7";
      c[10] = ",9~\u0019OrrnyxV5Xnf\u001bV(s@}xO\u007fus?FT6e\t8\bT*qvj\u001e\t#\u001c0q\u001bS#cbgFZN";
      c[11] = "\"h[>J9|?\\_[\u0005,b]:\u0002`}8\u001b42;(!AoWjrgO_";
      c[12] = "14N[u_ocI:p\u001bmmMWW\u0004}mM[j\u0005\u0001>RD}Yx5@Swc:9\rJc_>e\t\\\r_9cVW1\u0002hvX:";
      c[13] = "m.Gv)P3y@\u0017,\u00141wDz\u000b\u000b!wDv6\n]%\u0005+!\u0002a!Y/7lf#\u0004g?Pb\u007f\u0000qQW`\"HymS<&^\u0017mT:yU+0\u0005/w8";
      c[14] = "u\bf]=\u0015+_a<8Q)QeQ\u001fN9Qe]\"OE\u0002zB5\u0013<\thU?)y_\"AuNtR%\u0004E\u0012x\u0004iRy\u0016$\u0000\u007f<y\u0011\"_t\u0000$@7Q\u0019";
      c[15] = "3D=z?\f(\r-\u0000d_7\u00153lV\u000btJk?\u0001\b(\u000b$:x\u0003:\u001c.\u0000";
      c[16] = "X7NMb7\u0006`I,gs\u0004nMA@l\u0014nMM}mh:[\u0013df\u000ef\fPp\u000bS:\r\\t7Wf\tJ\u001a7P`VA&j\u0001uX,";
      c[17] = "&Z\"{V\u0015=\u00132\u0001\rF\"\u000b,m?\u0012aT{9h\u00179P61\u000f\u001a4Ws\u0001";
      c[18] = "?kX;00a<_Z)wK<@9)j`\u0012[Zroq+\u001d#y}f!'f/7rk@k\"07[\u001e*+hb$L<va\u000f";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4]);
            c[var4] = var5;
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
      Object var5 = c[var4];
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
               c[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     c[var4] = var13;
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
               var12 = f(653778585269230L, 0L);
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
      Object var5 = c[var4];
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
               c[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(653778585269230L, 0L);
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
                     c[var4] = var19;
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
               var23 = f(653778585269230L, 0L);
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
         if (var8 != 'r' && var8 != 'W' && var8 != 209 && var8 != 203) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 216) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'C') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'r') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'W') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 209) {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/system/IRotationManager" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
