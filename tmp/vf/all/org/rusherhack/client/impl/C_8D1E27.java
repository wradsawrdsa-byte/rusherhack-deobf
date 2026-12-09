package org.rusherhack.client.impl;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import net.minecraft.class_11280.class_11281;
import org.rusherhack.local.LocalAccess;

public record C_8D1E27() implements class_11281 {
   private final float Ć;
   private final float Ϫ;
   private final float ē;
   private final float Մ;
   private final float Ŕ;
   private static final long a = C_D10D50.a(-8788850993792886334L, -8091199372267239765L, MethodHandles.lookup().lookupClass()).a(252405102437873L);
   private static final Object[] b = new Object[13];
   private static final String[] c = new String[13];

   private C_8D1E27(float var1, float var2, float var3, float var4, float var5) {
      this.Ć = var1;
      this.ē = var2;
      this.Ϫ = var3;
      this.Մ = var4;
      this.Ŕ = var5;
   }

   public void method_71104(ByteBuffer var1) {
      long var2 = a ^ 65609177969459L;
      long var10001 = -8744232251566723203L;
      Std140Builder var6 = Std140Builder.intoBuffer(var1);
      long var10002 = -8743964088167101054L;
      var10002 = -8744059378131837230L;
      var6 = var6.putFloat(this.Ć);
      long var10003 = -8744157624743178049L;
      var10003 = -8744450349613901370L;
      var10003 = -8744333732679410685L;
      var6 = var6.putVec2(this.ē, this.Ϫ);
      var10003 = -8744378418020687972L;
      var10003 = -8744209106957893174L;
      var10003 = -8744333732679410685L;
      var6.putVec2(this.Մ, this.Ŕ);
   }

   public float ը() {
      long var1 = a ^ 70353310628782L;
      long var10001 = 1025561429530466338L;
      return this.ē;
   }

   public float d() {
      long var1 = a ^ 65571452516462L;
      long var10001 = -3604998785414704485L;
      return this.Ϫ;
   }

   public float П() {
      long var1 = a ^ 36191265517148L;
      long var10001 = -2609790092465778451L;
      return this.Ć;
   }

   public float ň() {
      long var1 = a ^ 20640869191992L;
      long var10001 = -6580160074195731049L;
      return this.Մ;
   }

   public float ƣ() {
      long var1 = a ^ 85007007763324L;
      long var10001 = -78493179255096955L;
      return this.Ŕ;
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
               case 0 -> 36;
               case 1 -> 9;
               case 2 -> 49;
               case 3 -> 57;
               case 4 -> 11;
               case 5 -> 31;
               case 6 -> 48;
               case 7 -> 5;
               case 8 -> 26;
               case 9 -> 6;
               case 10 -> 35;
               case 11 -> 25;
               case 12 -> 44;
               case 13 -> 7;
               case 14 -> 47;
               case 15 -> 18;
               case 16 -> 30;
               case 17 -> 51;
               case 18 -> 29;
               case 19 -> 34;
               case 20 -> 21;
               case 21 -> 39;
               case 22 -> 19;
               case 23 -> 62;
               case 24 -> 40;
               case 25 -> 22;
               case 26 -> 8;
               case 27 -> 56;
               case 28 -> 41;
               case 29 -> 10;
               case 30 -> 52;
               case 31 -> 0;
               case 32 -> 16;
               case 33 -> 60;
               case 34 -> 43;
               case 35 -> 13;
               case 36 -> 45;
               case 37 -> 27;
               case 38 -> 12;
               case 39 -> 33;
               case 40 -> 20;
               case 41 -> 14;
               case 42 -> 55;
               case 43 -> 42;
               case 44 -> 3;
               case 45 -> 54;
               case 46 -> 58;
               case 47 -> 37;
               case 48 -> 1;
               case 49 -> 23;
               case 50 -> 53;
               case 51 -> 17;
               case 52 -> 46;
               case 53 -> 4;
               case 54 -> 28;
               case 55 -> 2;
               case 56 -> 15;
               case 57 -> 38;
               case 58 -> 32;
               case 59 -> 50;
               case 60 -> 24;
               case 61 -> 59;
               case 62 -> 63;
               default -> 61;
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
      b[0] = "Dm8\u000e)2Xw:R3&HtqC7.Nq+\u000e2*[sqɈ";
      b[1] = float.class;
      c[1] = "java/lang/Float";
      b[2] = "?UHjpv6[K#3{0[_!.}rXP\"{|.I\u000b\u0017i}m\u000e\u0015\u0006hp0^@6";
      b[3] = "iB\u0000\u0006\u0000sjLX%Wifa\u0003\u0001Hxq";
      b[4] = "r\tS%\u000f=y\u0006Bjn3r\rF0";
      b[5] = " R\f\u001f\u0011'*NPxϊLz\u0015\u0013\n\u0013tzA\u0010\u001a";
      b[6] = "@\u0006EV\u0013KJ\u001a\u00191զ \u001aAZC\u0011\u0018\u001a\u0015YS";
      b[7] = ":R[2a<}T]*\u0011{~R:%z9\u0003\u0017]1c8;\u0017\t2s\u0003:\u0017\u001d:*;:C\u001e*\u0011:\u007f\u0011\u001e8.}y\u0017\u0006H";
      b[8] = "%\u0003\tv2gb\u0005\u000fnB9z\u0003QF?6r\u0012L\fxi{A\fk+#q\u001d65>gf\u000f\tr8a~\u007f";
      b[9] = ")Q?egU#Mc\u0002Ă>s\u0016 pe\u0006sB#`";
      b[10] = "\f9\u0018`C\u0002\u0006%D\u0007šiV~\u0007uAQV*\u0004e";
      b[11] = "\u007f\nH#rg8\fN;\u0002 ;\n9=e1:vN`{*}NN4x:FO\u000bfx(y\b\r``X";
      b[12] = "\u001bZf*T\u0016\u0011F:Mţ}A\u001dy?VEAIz/";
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
               var12 = b(327485771866740L, 0L);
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
               var23 = b(327485771866740L, 0L);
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
               var23 = b(327485771866740L, 0L);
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
         if (var8 != 226 && var8 != 'C' && var8 != '$' && var8 != 'X') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'e') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 235) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 226) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'C') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == '$') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_8D1E27" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
