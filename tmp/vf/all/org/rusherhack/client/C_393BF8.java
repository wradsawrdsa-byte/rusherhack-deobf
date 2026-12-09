package org.rusherhack.client;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_2338;
import net.minecraft.class_3965;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.system.IInteractions;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class C_393BF8 implements IInteractions {
   public static final C_393BF8 Ѓ = new C_393BF8();
   private static final long a = C_D10D50.a(3338087513149718179L, 4061866874608398398L, MethodHandles.lookup().lookupClass()).a(195404198654271L);
   private static final Object[] b = new Object[14];
   private static final String[] c = new String[14];

   static {
      a();
   }

   @Nullable
   @Override
   public class_3965 getBlockHitResult(class_2338 var1, boolean var2, boolean var3, double var4) {
      long var6 = a ^ 75741443483000L;
      return a<"Ò">(var1, var2, var3, var4, 7546581273780886284L, var6);
   }

   @Override
   public boolean useBlock(class_2338 var1, class_1268 var2, boolean var3, boolean var4) {
      long var5 = a ^ 6719457974188L;
      return a<"Ò">(var1, var2, var3, var4, -2706901500331721239L, var5);
   }

   @Nullable
   @Override
   public class_3965 getBlockPlaceHitResult(class_2338 var1, boolean var2, boolean var3, double var4) {
      long var6 = a ^ 132942775580038L;
      return a<"Ò">(var1, var2, var3, var4, -557190375716088781L, var6);
   }

   private C_393BF8() {
   }

   @Override
   public boolean placeBlock(class_2338 var1, class_1268 var2, boolean var3) {
      long var4 = a ^ 126498088674776L;
      int var10004 = 3 & 5;
      return a<"Ò">(var1, var2, (boolean)(3 & 5), var3, -1721886811522395422L, var4);
   }

   @Override
   public boolean useEntity(class_1297 var1, class_1268 var2) {
      long var3 = a ^ 97013221528772L;
      return a<"Ò">(var1, var2, -7420197084953300286L, var3);
   }

   @Override
   public boolean useBlock(class_3965 var1, class_1268 var2, boolean var3) {
      long var4 = a ^ 121771007429842L;
      return a<"Ò">(var1, var2, var3, 4688530795114227195L, var4);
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
               case 0 -> 48;
               case 1 -> 54;
               case 2 -> 43;
               case 3 -> 2;
               case 4 -> 59;
               case 5 -> 63;
               case 6 -> 46;
               case 7 -> 56;
               case 8 -> 45;
               case 9 -> 11;
               case 10 -> 38;
               case 11 -> 30;
               case 12 -> 29;
               case 13 -> 14;
               case 14 -> 26;
               case 15 -> 52;
               case 16 -> 35;
               case 17 -> 17;
               case 18 -> 24;
               case 19 -> 58;
               case 20 -> 57;
               case 21 -> 37;
               case 22 -> 51;
               case 23 -> 4;
               case 24 -> 23;
               case 25 -> 7;
               case 26 -> 8;
               case 27 -> 31;
               case 28 -> 32;
               case 29 -> 3;
               case 30 -> 60;
               case 31 -> 12;
               case 32 -> 44;
               case 33 -> 34;
               case 34 -> 6;
               case 35 -> 21;
               case 36 -> 40;
               case 37 -> 53;
               case 38 -> 25;
               case 39 -> 55;
               case 40 -> 42;
               case 41 -> 15;
               case 42 -> 16;
               case 43 -> 22;
               case 44 -> 41;
               case 45 -> 62;
               case 46 -> 27;
               case 47 -> 9;
               case 48 -> 61;
               case 49 -> 39;
               case 50 -> 18;
               case 51 -> 47;
               case 52 -> 1;
               case 53 -> 19;
               case 54 -> 33;
               case 55 -> 10;
               case 56 -> 50;
               case 57 -> 5;
               case 58 -> 36;
               case 59 -> 0;
               case 60 -> 28;
               case 61 -> 49;
               case 62 -> 13;
               default -> 20;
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
      b[0] = "\u001c\u000e\rO!a\u0000\u0014\u000f\u0013;u\u0010\u0017D\u0002?}\u0016\u0012\u001eO\u0099";
      b[1] = "\u0014~K#1{\u0014~\\\u007f=t\u000e5\\a=a\tD\r>o*";
      b[2] = "c:\\\u0005d}c:KYhryqKGhg~\u0000\u0019\u0019?,";
      b[3] = boolean.class;
      c[3] = "java/lang/Boolean";
      b[4] = "\u0010Y^ALf\u0010YI\u001d@i\n\u0012I\u0003@|\rc\u001b]\u00188";
      b[5] = double.class;
      c[5] = "java/lang/Double";
      b[6] = "e~\u000fRi\u001fe~\u0018\u000ee\u0010\u007f5\u0018\u0010e\u0005xDHE2C";
      b[7] = "r%D\u007f4ty*U0Uzr!Qj";
      b[8] = "\u0006\tS=[SM\u000bHEɣ7\u000f]O!\u0012N\u000b\u001cFx*\r\bUX$L\rD]VE\u0010\t\u0007\u0016K#\u0010E\u000f\u0018*y\u0016U\\^IyCG\td\u0016,SZ\f\u001dV:LY6";
      b[9] = "\u0011C0\u0012bfZA+jр\u0002\u001a\u001fx\u0016jfLI#\u001a\u0013;]Sx\u0010/~L\u0015.j)<\u0010\\(\f)p\u0018RI";
      b[10] = "\b\u0015p\u00007wC\u0017kxЫ\u0013\u0001Al\u001c~j\u0005\u0000eEF)\u0006I{\u0019 )JAux|-\t\nh\u001e|a\u0001\u0004\tDzqRBjD/c\u0007x5\u0011?~\u0002\u0001u\u0007 }8";
      b[11] = "z\t5\u0012-51\u000b.jĴQs])\u000ed(w\u001c W\\h6\u0019}\u0010`-'_+jfo{\u0016-\ff#s\u0018LPb`8\u0005*P.h6dvTm#+\u0002v\u0018e-J";
      b[12] = "P\u007f\u0000\u0014P3\u001b}\u001blɄWY+\u001c\b\u0019.]j\u0015Q!n\u001coH\u0016\u001d+\r)\u001el\u001biQ`\u0018\n\u001b%YnyV\u001ff\u0012s\u001fVSn\u001c\u0012CR\u0010%\u0001tC\u001e\u0018+`";
      b[13] = "\u0006\u001d[u;\u000eM\u001f@\rČj\n\u0019[`p\u0013J\u000fDcJSJ\r\u0013wv\u0016[KE\rpT\u0007\u0002Ckp\u0018\u000f\f\"7t[D\u0011D78SJp";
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
               var12 = b(495502289726421L, 0L);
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
               var23 = b(495502289726421L, 0L);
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
               var23 = b(495502289726421L, 0L);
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
         if (var8 != 163 && var8 != 'C' && var8 != 221 && var8 != 'B') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 233) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 210) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 163) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'C') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 221) {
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
         throw new RuntimeException("org/rusherhack/client/C_393BF8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
