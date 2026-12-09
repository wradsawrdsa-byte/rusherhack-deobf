package org.rusherhack.client.api.feature.hud;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

// $VF: synthetic class
public final class ListHudElement$2 {
   private static final Object[] a = new Object[14];
   private static final String[] b = new String[14];

   static {
      long var0 = C_D10D50.a(8936186739093804607L, 7740627395774095101L, MethodHandles.lookup().lookupClass()).a(65970477249998L) ^ 74354172827235L;
      a();
      int[] var10000 = new int[a<"ø">(-902753347338241637L, var0).length];
      boolean var10002 = true;
      $SwitchMap$org$rusherhack$client$api$feature$hud$HudElement$Alignment = var10000;

      try {
         a<"C">(-902847309312292437L, var0)[a<"M">(a<"C">(-902591644994275168L, var0), -902650909684418480L, var0)] = 5 >> 2;
      } catch (NoSuchFieldError var7) {
      }

      try {
         var10000 = a<"C">(-902847309312292437L, var0);
         int var10001 = a<"M">(a<"C">(-901902848095995301L, var0), -902650909684418480L, var0);
         boolean var10004 = true;
         var10000[var10001] = 2;
      } catch (NoSuchFieldError var6) {
      }

      try {
         var10000 = a<"C">(-902847309312292437L, var0);
         int var12 = a<"M">(a<"C">(-902817537944386188L, var0), -902650909684418480L, var0);
         boolean var15 = true;
         var10000[var12] = 3;
      } catch (NoSuchFieldError var5) {
      }

      try {
         var10000 = a<"C">(-902847309312292437L, var0);
         int var13 = a<"M">(a<"C">(-902934523695940525L, var0), -902650909684418480L, var0);
         boolean var16 = true;
         var10000[var13] = 4;
      } catch (NoSuchFieldError var4) {
      }

      try {
         var10000 = a<"C">(-902847309312292437L, var0);
         int var14 = a<"M">(a<"C">(-901976825584777447L, var0), -902650909684418480L, var0);
         boolean var17 = true;
         var10000[var14] = 5;
      } catch (NoSuchFieldError var3) {
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (b[var4] != null) {
         return var4;
      } else {
         Object var5 = a[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 22;
               case 1 -> 44;
               case 2 -> 57;
               case 3 -> 14;
               case 4 -> 29;
               case 5 -> 1;
               case 6 -> 50;
               case 7 -> 16;
               case 8 -> 2;
               case 9 -> 12;
               case 10 -> 51;
               case 11 -> 3;
               case 12 -> 33;
               case 13 -> 55;
               case 14 -> 28;
               case 15 -> 32;
               case 16 -> 9;
               case 17 -> 13;
               case 18 -> 30;
               case 19 -> 37;
               case 20 -> 59;
               case 21 -> 53;
               case 22 -> 36;
               case 23 -> 48;
               case 24 -> 62;
               case 25 -> 25;
               case 26 -> 52;
               case 27 -> 17;
               case 28 -> 49;
               case 29 -> 21;
               case 30 -> 8;
               case 31 -> 19;
               case 32 -> 23;
               case 33 -> 43;
               case 34 -> 15;
               case 35 -> 18;
               case 36 -> 40;
               case 37 -> 4;
               case 38 -> 42;
               case 39 -> 20;
               case 40 -> 27;
               case 41 -> 56;
               case 42 -> 60;
               case 43 -> 34;
               case 44 -> 63;
               case 45 -> 26;
               case 46 -> 58;
               case 47 -> 47;
               case 48 -> 39;
               case 49 -> 38;
               case 50 -> 46;
               case 51 -> 6;
               case 52 -> 31;
               case 53 -> 7;
               case 54 -> 61;
               case 55 -> 41;
               case 56 -> 0;
               case 57 -> 45;
               case 58 -> 24;
               case 59 -> 11;
               case 60 -> 54;
               case 61 -> 5;
               case 62 -> 35;
               default -> 10;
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

            b[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      a[0] = "~\f?zW\u0005b\u0016=&M\u0011r\u0015v7I\u0019t\u0010,zD\u0000xP>1D\u0004d\f=zM\u0005uP\u0010!A5}\u001b51K\u00045?4=B\u001e|\u001b6 ";
      a[1] = "PY)Nf\u0003LC+\u0012|\u0017\\@`\u0003x\u001fZE:Nu\u0006V\u0005(\u0005u\u0002JY+N|\u0003[\u0005\u0002\tg\u0002w^*%x\u0013RN \u00140D";
      a[2] = "7X";
      a[3] = "?i:5\"Y\u0016P&/ \u0005\fD6,k\u0014\bL0)1Y\u0005U<i#\u0012\u0005Q 5 Y\fP1i\r\u0002\u0000`9\"(\u0012\nQq\u0006)\u001e\u0003K8\"+\u0003_";
      a[4] = int.class;
      b[4] = "java/lang/Integer";
      a[5] = "\u0015+I):9\u001e$Xf[7\u0015/\\<";
      a[6] = "Lx3aNUGx#Zm{}\u0011\u0011\u0017w`h\u001cZ3\u000fU\u001e938\u000fE";
      a[7] = "Aa,\u0017\u0018\u001fJa<,-1t\u0003\u0002i02e\u0011\u0019,\u000eHAd:E\u0005HQ";
      a[8] = "\u001d\"'\u0013jI\u0016\"7(_g(@\tmBz5S\u000et\u0015IJuuW|BJe";
      a[9] = "gD\u0005k\u0001q&J^t``\u0005RTr\u000b,\u001bDM\"\u000761\u0001Os\u001b,3WUg\u000b/rFQo\r*\"\u0001\\v\u0001`0@\\r\u001d63\u0001Us\f`\u001ePYC\u0004!;@SrL\u0005:LZh\u0005!8Q57\u001b e\u0013\u000br[w!";
      a[10] = "g\u000b{\u0016E5l\u000bk-f\u001bVbHlu\u001cR5{\u0013Sgq\\p\u0013C";
      a[11] = "?^e\u001d(J4^u&)J2\u001da]W\u00196Zv\u0016>L<\u0007o&";
      a[12] = "_\u0005XwbHT\u0005HLz[ZZW%y!\fD\\vg_\u000f\u0006Q)\u001d";
      a[13] = "\u0000/}Nq(\u000b/muR\u00061FP8@\u001dix*\u001c5>\u0000s*\f";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = a[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(b[var4]);
            a[var4] = var5;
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
      Object var5 = a[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = b[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               a[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     a[var4] = var13;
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
               var12 = b(356677598925026L, 0L);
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
      Object var5 = a[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = b[var4];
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
               a[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(356677598925026L, 0L);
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
                     a[var4] = var19;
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
               var23 = b(356677598925026L, 0L);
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
         if (var8 != 242 && var8 != 'H' && var8 != 'C' && var8 != 170) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'M') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 248) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 242) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'H') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'C') {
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
         throw new RuntimeException("org/rusherhack/client/api/feature/hud/ListHudElement$2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
