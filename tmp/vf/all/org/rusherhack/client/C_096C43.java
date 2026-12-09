package org.rusherhack.client;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.local.LocalAccess;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class C_096C43 implements ILog {
   private Logger ђ;
   private final org.rusherhack.core.logging.Logger ї;
   private static final long a = C_D10D50.a(743748535710361472L, -5726496978083653751L, MethodHandles.lookup().lookupClass()).a(258818907563817L);
   private static final Object[] b = new Object[20];
   private static final String[] d = new String[20];

   @Override
   public void error(String var1) {
      long var2 = a ^ 29481139612361L;
      long var10001 = -980129173702867840L;
      long var10002 = -981093497034463636L;
      this.ђ.error(var1);
   }

   public C_096C43(org.rusherhack.core.logging.Logger var1) {
      long var2 = a ^ 29432993526109L;
      super();
      this.ї = var1;
      Runnable var6 = () -> {
         long var2x = a ^ 111187813046881L;
         long var10002 = -4410551338836227459L;
         String var10001x = var1.getName();
         var10002 = -4409920561779335237L;
         Logger var6x = LoggerFactory.getLogger(var10001x);
         var10002 = -4409694211462220760L;
         this.ђ = var6x;
      };
      long var10001 = -1589369329321909087L;
      C_A0C98F.ʅ(var6);
   }

   @Override
   public void debug(String var1) {
      long var2 = a ^ 63463221785835L;
      long var10001 = 3190733118367685282L;
      long var10002 = 3188714708626035517L;
      this.ђ.debug(var1);
   }

   @Override
   public void info(String var1) {
      long var2 = a ^ 139832916478537L;
      long var10001 = -3250046107530845184L;
      long var10002 = -3250282038939727808L;
      this.ђ.info(var1);
   }

   public ILogger à() {
      long var1 = a ^ 69971440633822L;
      long var10001 = 6877568837113179255L;
      var10001 = 6878457893416573196L;
      return this.ї.getParent();
   }

   @Override
   public void warn(String var1) {
      long var2 = a ^ 45024232467014L;
      long var10001 = -5554394546948094961L;
      long var10002 = -5554421101018448379L;
      this.ђ.warn(var1);
   }

   static {
      a();
   }

   private static int a(long var0, long var2) {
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
               case 0 -> 46;
               case 1 -> 61;
               case 2 -> 52;
               case 3 -> 21;
               case 4 -> 19;
               case 5 -> 18;
               case 6 -> 20;
               case 7 -> 22;
               case 8 -> 4;
               case 9 -> 60;
               case 10 -> 17;
               case 11 -> 43;
               case 12 -> 58;
               case 13 -> 24;
               case 14 -> 41;
               case 15 -> 14;
               case 16 -> 34;
               case 17 -> 44;
               case 18 -> 1;
               case 19 -> 12;
               case 20 -> 37;
               case 21 -> 7;
               case 22 -> 16;
               case 23 -> 10;
               case 24 -> 35;
               case 25 -> 38;
               case 26 -> 62;
               case 27 -> 48;
               case 28 -> 5;
               case 29 -> 30;
               case 30 -> 2;
               case 31 -> 23;
               case 32 -> 63;
               case 33 -> 26;
               case 34 -> 6;
               case 35 -> 59;
               case 36 -> 13;
               case 37 -> 9;
               case 38 -> 49;
               case 39 -> 0;
               case 40 -> 8;
               case 41 -> 42;
               case 42 -> 56;
               case 43 -> 31;
               case 44 -> 40;
               case 45 -> 53;
               case 46 -> 29;
               case 47 -> 57;
               case 48 -> 39;
               case 49 -> 32;
               case 50 -> 50;
               case 51 -> 15;
               case 52 -> 28;
               case 53 -> 55;
               case 54 -> 45;
               case 55 -> 51;
               case 56 -> 54;
               case 57 -> 33;
               case 58 -> 47;
               case 59 -> 3;
               case 60 -> 25;
               case 61 -> 27;
               case 62 -> 36;
               default -> 11;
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

   private static void a() {
      b[0] = "\u007fG\u001f\u0005%Rc]\u001dY?Fs^VH;Nu[\f\u0005ј";
      b[1] = "dG\u00018\u0016#m\u0001\f8) lR\u0003d";
      b[2] = "H<&WqCC37\u0018\f[P4>Q";
      b[3] = void.class;
      d[3] = "java/lang/Void";
      b[4] = "\u0010\u007f|\u0011\n\u000b\fe~M\u0010\u001f\u001cf5\\\u0014\u0017\u001aco\u0011?";
      b[5] = "S\u0019#L\r\u001dX\u00162\u0003q\u0004W\u00164OO\u0014";
      b[6] = "<*`GR6 0b\u001bH\"03)\nO16vk\u0006G$:6`Gl,4?b\u001b";
      b[7] = "A\u00058}/T]\u001f:!5@M\u001cq02SKY3<:FG\u00198}\u0014mA\u001086/";
      b[8] = "8\u0003LOX]1EAOg^0\u0016N\u0013mP4\u0005D\u0013R";
      b[9] = "_!hzf\u0012T.y5\u0007\u001c_%}o";
      b[10] = "j-|Uky7s*]\u0010`5~u1)z.}|I|;-l\u0012\u000b a+nb_);/\u0010";
      b[11] = "^\u007fy\u000ept[$-\u0017\u000f%\r;P\r`%\r=\u0014St7\r)l\u000654\u001cG-Wa.\u001b?p\t7&`";
      b[12] = "\u000f|\rnwL_rVo\fʸ59\u000ew`JY;\u001esh5\u000f2\fnrE[;Vj\f";
      b[13] = ":w`D>\u0019pr\u001fХTH.,t\u001cl\u0013<jp";
      b[14] = "H\u0000[2\u0002<\u0002\u0005$іhh\u000f\u000f@w\u00105QYH";
      b[15] = "\u0005\t#K\u00068XWuC}?UN+/D;AY#W\u0011zBHM\u0015M DJ=ADz@4";
      b[16] = "\u0016L)4\u0018=K\u0012\u007f<c(U\u000b *c|T\f*>\u001b)\u0015\u000f;PYuO\t9 \r|\u0015\rG";
      b[17] = "mkZ\u0002\bg6y\u001c\u0006n0<y8\u0000\u001427y`TW&*t]W\u00145h\u0005";
      b[18] = "ax.\u0014\u007f\u0003:jh\u0010\u0019T0jR\u0016|V]/o\u0002tU%z.\u0001e;";
      b[19] = "iY\u0019G-)4\u0007OOV==\u000e\nLVh+\u0019\u001aM.=j\u001a\u000b#la0\u001c\tS8hj\u0018w";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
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
         String var6 = d[var4];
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
               var12 = b(696798918698240L, 0L);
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
         String var6 = d[var4];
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
               var23 = b(696798918698240L, 0L);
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
               var23 = b(696798918698240L, 0L);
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
         if (var8 != 'X' && var8 != 's' && var8 != 'U' && var8 != 237) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'w') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 217) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'X') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 's') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'U') {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/C_096C43" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
