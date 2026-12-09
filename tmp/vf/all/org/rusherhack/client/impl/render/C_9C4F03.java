package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.shaders.ShaderType;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import net.minecraft.class_2960;
import net.minecraft.class_3298;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.local.LocalAccess;

public record C_9C4F03() implements IFeature {
   private final class_3298 Y;
   private final class_2960 Ӆ;
   private final ShaderType ӄ;
   private final String ȱ;
   private static String[] ӥ;
   private static final long a = C_D10D50.a(8117431070379777000L, -367405742433015110L, MethodHandles.lookup().lookupClass()).a(182435456277873L);
   private static final Object[] b = new Object[22];
   private static final String[] c = new String[22];

   @Override
   public String getDescription() {
      return "";
   }

   public String ˁ() {
      long var1 = a ^ 32179138239710L;
      long var10001 = 3962600545929761745L;
      return this.ȱ;
   }

   public class_3298 Ѹ() {
      long var1 = a ^ 56307035281911L;
      long var10001 = -5488973283976171594L;
      return this.Y;
   }

   public ShaderType Ǵ() {
      long var1 = a ^ 127693008036431L;
      long var10001 = -4004863430795783429L;
      return this.ӄ;
   }

   public class_2960 ͻ() {
      long var1 = a ^ 28673257956563L;
      long var10001 = 5690130653355847758L;
      return this.Ӆ;
   }

   @Override
   public String getName() {
      long var1 = a ^ 38457186268942L;
      long var10001 = -7120820421450123263L;
      return this.ȱ;
   }

   public C_9C4F03(String var1, class_2960 var2, class_3298 var3, ShaderType var4) {
      this.ȱ = var1;
      this.Ӆ = var2;
      this.Y = var3;
      this.ӄ = var4;
   }

   @Override
   public String getDisplayName() {
      long var1 = a ^ 103852694524238L;
      C_9C4F03 var3 = this;
      long var10001 = -329397173927780799L;
      long var10002 = -329822626637476502L;
      var10002 = -329577967188223388L;
      int var5;
      int var10000 = var5 = this.ȱ.indexOf("/");

      try {
         boolean var10003 = true;
         if (var10000 != -1) {
            var10001 = -329397173927780799L;
            int var10004 = 3 & 5;
            int var8 = var5 + (3 & 5);
            var10002 = -329756999999230521L;
            return var3.ȱ.substring(var8);
         }
      } catch (class_151 var4) {
         var10001 = -329531587431251164L;
         throw a(var4);
      }

      return IFeature.super.getDisplayName();
   }

   public static void Ǭ(String[] var0) {
      ӥ = var0;
   }

   public static String[] Ȝ() {
      return ӥ;
   }

   static {
      long var0 = a ^ 105911283643832L;
      a();
      long var10000 = -2333799831583276128L;
      if (Ȝ() != null) {
         a<"Ó">(new String[2], -2334036623899831440L, var0);
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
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
               case 1 -> 50;
               case 2 -> 48;
               case 3 -> 31;
               case 4 -> 19;
               case 5 -> 4;
               case 6 -> 60;
               case 7 -> 8;
               case 8 -> 11;
               case 9 -> 34;
               case 10 -> 6;
               case 11 -> 33;
               case 12 -> 49;
               case 13 -> 28;
               case 14 -> 51;
               case 15 -> 20;
               case 16 -> 43;
               case 17 -> 10;
               case 18 -> 13;
               case 19 -> 36;
               case 20 -> 55;
               case 21 -> 45;
               case 22 -> 44;
               case 23 -> 25;
               case 24 -> 14;
               case 25 -> 40;
               case 26 -> 38;
               case 27 -> 61;
               case 28 -> 30;
               case 29 -> 27;
               case 30 -> 12;
               case 31 -> 47;
               case 32 -> 17;
               case 33 -> 32;
               case 34 -> 41;
               case 35 -> 3;
               case 36 -> 59;
               case 37 -> 54;
               case 38 -> 57;
               case 39 -> 9;
               case 40 -> 35;
               case 41 -> 2;
               case 42 -> 58;
               case 43 -> 23;
               case 44 -> 26;
               case 45 -> 21;
               case 46 -> 1;
               case 47 -> 56;
               case 48 -> 53;
               case 49 -> 15;
               case 50 -> 37;
               case 51 -> 0;
               case 52 -> 46;
               case 53 -> 52;
               case 54 -> 5;
               case 55 -> 29;
               case 56 -> 42;
               case 57 -> 39;
               case 58 -> 62;
               case 59 -> 7;
               case 60 -> 63;
               case 61 -> 16;
               case 62 -> 18;
               default -> 22;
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
      b[0] = "f\nu\u007fU\u001cz\u0010w#O\bj\u0013<2K\u0000l\u0016f\u007fN\u0004y\u0014<#B\u0007m\u001d`\u007fθ";
      b[1] = "+UF(\b=+UQt\u000421\u001eQj\u0004'6o\u00033T";
      b[2] = "B\u0010bD Y^\n`\u0018:MN\t+\t=^HLp\u001e;@^LS\u000f _D\rk";
      b[3] = "\u00190=2A\u001f\u0012?,}<\u0007\u00018%4";
      b[4] = int.class;
      c[4] = "java/lang/Integer";
      b[5] = "G\u0005;bq\fG\u0005,>}\u0003]N, }\u0016Z?|~%]";
      b[6] = "_9=]t=*\u00196RerW\u0001%Ul;?";
      b[7] = void.class;
      c[7] = "java/lang/Void";
      b[8] = "H<B4KL=\u001cI;Z\u0003@\u0004Z<SJ(";
      b[9] = "]M&\u001aja]M1FfnG\u00061Xf{@w`\r18";
      b[10] = "\u0015N?+D\u007f\u001c@<b\u0007r\u001a@(`\u001atXR:dMu\u0004R|VAq\u0012D QP`\u0013";
      b[11] = "U]?\u0012\u001c9^R.]}7UY*\u0007";
      b[12] = ")W\n4gA1J\u001eJ_<rVK+i]#]H%";
      b[13] = "+s\u00048\u0003j3n\u0010Fҧ\u0017unG4Qk7)@|";
      b[14] = "E+0\u001as\u0005]6$dӖx\u001a$r\u001b'AA3r[";
      b[15] = "WdU/HEOyAQȵ8\t;B#L\u0000\nh\u00124!";
      b[16] = "Dk(\u0003<O\\v<}<2\u001d0(\u0010$\f\u001c1,\u001cU\u000b\u0019p8\fk\n\u0018t4}";
      b[17] = "c/G\u0014&\u0019+7U\u0017\u0016\u0000?:A^Q\u000fYlUE,Q!$MW/abnIQ/\u001a&(@E\u0016";
      b[18] = "\u0002g\u0013n\u0000B\u001az\u0007\u0010ƍ?\\8\u0004b\u0004\u0007_kTui\u0003\u0013~\u001ch\u0005\u0004\u001a9\t\u0010";
      b[19] = "aM<.m\u001fyP(PȽb;R*j4\u001asJ8i";
      b[20] = "fO%k\u001aS.W7h*P!\\5-PJ:YNj\u0012N#\u000f5.TG76t(A\u0011lN<0S\u0012\\";
      b[21] = "M\u0012gP>'\u000e\u0012m\u000eNyw\u0012\u007f\u0006te\u000fZg\u0014wUMQmW~-\u0005I\u007fTN";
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
               var12 = b(802798541085658L, 0L);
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
               var23 = b(802798541085658L, 0L);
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
               var23 = b(802798541085658L, 0L);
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
         if (var8 != 'm' && var8 != '$' && var8 != 'r' && var8 != 241) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'f') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 211) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'm') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == '$') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'r') {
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
         throw new RuntimeException("org/rusherhack/client/impl/render/C_9C4F03" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
