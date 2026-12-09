package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_10017;
import net.minecraft.class_11256;
import net.minecraft.class_8030;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.rusherhack.local.LocalAccess;

public record C_C80A42() implements class_11256 {
   private final Quaternionf ҟ;
   private final class_8030 º;
   private final int Ơ;
   private final Vector3f ρ;
   private final int Ӌ;
   private final class_10017 Ų;
   private final int Ƅ;
   private final float ɍ;
   private final Quaternionf γ;
   private final class_8030 Ʒ;
   private final int ʜ;
   private static final long a = C_D10D50.a(3703300564569059705L, 4808670802218499225L, MethodHandles.lookup().lookupClass()).a(195798775033571L);
   private static final Object[] b = new Object[19];
   private static final String[] c = new String[19];

   public Quaternionf ҍ() {
      long var1 = a ^ 71542734278482L;
      long var10001 = 4954073391714738995L;
      return this.ҟ;
   }

   public Vector3f ă() {
      long var1 = a ^ 80361975497281L;
      long var10001 = -3903938911297423275L;
      return this.ρ;
   }

   public class_8030 comp_4274() {
      long var1 = a ^ 63928301319138L;
      long var10001 = -544488146624820038L;
      return this.º;
   }

   public int comp_4125() {
      long var1 = a ^ 17760493528260L;
      long var10001 = 8022790473077222792L;
      return this.Ӌ;
   }

   public C_C80A42(class_10017 var1, Vector3f var2, Quaternionf var3, Quaternionf var4, int var5, int var6, int var7, int var8, float var9, class_8030 var10) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, class_11256.method_71535(var5, var6, var7, var8, var10));
   }

   public Quaternionf Ӊ() {
      long var1 = a ^ 17817549609430L;
      long var10001 = 1315657720244504891L;
      return this.γ;
   }

   public int comp_4123() {
      long var1 = a ^ 80707390533618L;
      long var10001 = -1990526486236638184L;
      return this.ʜ;
   }

   public C_C80A42(
      class_10017 var1,
      Vector3f var2,
      Quaternionf var3,
      Quaternionf var4,
      int var5,
      int var6,
      int var7,
      int var8,
      float var9,
      class_8030 var10,
      class_8030 var11
   ) {
      this.Ų = var1;
      this.ρ = var2;
      this.γ = var3;
      this.ҟ = var4;
      this.Ƅ = var5;
      this.ʜ = var6;
      this.Ơ = var7;
      this.Ӌ = var8;
      this.ɍ = var9;
      this.Ʒ = var10;
      this.º = var11;
   }

   public int comp_4124() {
      long var1 = a ^ 33365697478133L;
      long var10001 = -5303480032338161933L;
      return this.Ơ;
   }

   public int comp_4122() {
      long var1 = a ^ 66901163154922L;
      long var10001 = -7603783255133878506L;
      return this.Ƅ;
   }

   public class_10017 ǜ() {
      long var1 = a ^ 19442410933049L;
      long var10001 = 4660032765488864797L;
      return this.Ų;
   }

   public float comp_4133() {
      long var1 = a ^ 13280728112290L;
      long var10001 = -2939068632190666371L;
      return this.ɍ;
   }

   public class_8030 comp_4128() {
      long var1 = a ^ 3357320859002L;
      long var10001 = -4112157845807071969L;
      return this.Ʒ;
   }

   static {
      a();
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      } else {
         Object var5 = b[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 24;
               case 1 -> 48;
               case 2 -> 23;
               case 3 -> 26;
               case 4 -> 6;
               case 5 -> 33;
               case 6 -> 19;
               case 7 -> 61;
               case 8 -> 2;
               case 9 -> 4;
               case 10 -> 41;
               case 11 -> 8;
               case 12 -> 1;
               case 13 -> 60;
               case 14 -> 59;
               case 15 -> 14;
               case 16 -> 5;
               case 17 -> 53;
               case 18 -> 62;
               case 19 -> 12;
               case 20 -> 46;
               case 21 -> 36;
               case 22 -> 45;
               case 23 -> 10;
               case 24 -> 21;
               case 25 -> 25;
               case 26 -> 15;
               case 27 -> 7;
               case 28 -> 63;
               case 29 -> 3;
               case 30 -> 38;
               case 31 -> 51;
               case 32 -> 43;
               case 33 -> 49;
               case 34 -> 34;
               case 35 -> 17;
               case 36 -> 37;
               case 37 -> 58;
               case 38 -> 50;
               case 39 -> 44;
               case 40 -> 55;
               case 41 -> 11;
               case 42 -> 57;
               case 43 -> 27;
               case 44 -> 40;
               case 45 -> 56;
               case 46 -> 42;
               case 47 -> 16;
               case 48 -> 31;
               case 49 -> 20;
               case 50 -> 29;
               case 51 -> 22;
               case 52 -> 18;
               case 53 -> 54;
               case 54 -> 35;
               case 55 -> 13;
               case 56 -> 39;
               case 57 -> 47;
               case 58 -> 32;
               case 59 -> 28;
               case 60 -> 52;
               case 61 -> 30;
               case 62 -> 9;
               default -> 0;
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

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      b[0] = "T$'v=\u0004H>%*'\u0010X=n;#\u0018^84v&\u001cK:n/";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = "b@y!\u0000\u0004`^0Y\u000f\by]l<\f";
      b[3] = "{Dcsd\\{Dt/hSa\u000ft1hFf~&m9\u0004\"";
      b[4] = "\u0001\u0002U\\\u0003]\u0003\u001c\u001c#\u001cS\u001a\u0015@\u001c\u0000]\u0000\u0016";
      b[5] = "l\u000eda\u0001Sl\u000es=\r\\vEs#\rIq4(\u007f_\n";
      b[6] = float.class;
      c[6] = "java/lang/Float";
      b[7] = "JT9&U[A[(i4UJP,3";
      b[8] = "Jv('$\u0015\u0011<#\u001fӒg\u0011ku}u\bLcrd";
      b[9] = "aQoe4\r:\u001bd]ˁ\u007f8\u001c%:6\u0002h]'6";
      b[10] = "]jJ\u001c2H\u0006 A$Ґ:\u0004'\u0000C0GTf\u0002O";
      b[11] = "\u0002|j{n\u0004Y6aCŵvXlj'qI\u00016!/";
      b[12] = "9g6\u000f\bxb-=7Π\n`n3LVs($oR";
      b[13] = "\u0018u\tN-\u0013C?\u0002vǤaA8C\u0011/\u001c\u0011yA\u001d";
      b[14] = "^Br1Yu\u0005\by\t\u008a\u0007\u0005L'yS>YJw{";
      b[15] = "\"\u0001yj\u0005LyKrRǨ>{L35\u0007C+\r19";
      b[16] = "n2u5\\\u00065x~\rΆt5/(o\r\u001bh'/v";
      b[17] = ">T:!;?e\u001e1\u0019ȟMbBm'&vo\u0019=|";
      b[18] = "\u007fgrmWF$-yUƉ4$i'%]\rxow'";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4]);
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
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
               var12 = b(548272179435499L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = c[var4];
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
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(548272179435499L, 0L);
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
               var23 = b(548272179435499L, 0L);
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
         if (var8 != 'V' && var8 != 'o' && var8 != 'f' && var8 != 231) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 211) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 192) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'V') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'o') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'f') {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_C80A42" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
