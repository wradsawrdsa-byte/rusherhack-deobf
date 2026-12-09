package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.rusherhack.local.LocalAccess;

public enum Enum_913DA8 {
   X,
   Y;

   // $VF: synthetic field
   private static final Enum_913DA8[] ό = ӂ();
   private static final long a = C_D10D50.a(-1125312781164389453L, -286459559796010887L, MethodHandles.lookup().lookupClass()).a(257124840808225L);
   private static final Object[] b = new Object[16];
   private static final String[] c = new String[16];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var0 = a ^ 54916386052069L;
      a();
      long var10003 = 7060412174834442259L;
      String var10002 = ")";
      int var3 = 5 >> 3;
      int var10005 = 1;
      X = new Enum_913DA8();
      var10003 = 7060461393847556761L;
      var10002 = "a";
      var10005 = 5 >> 2;
      Y = new Enum_913DA8();
      long var10000 = 7060260214129064996L;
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
               case 1 -> 14;
               case 2 -> 44;
               case 3 -> 63;
               case 4 -> 38;
               case 5 -> 15;
               case 6 -> 25;
               case 7 -> 24;
               case 8 -> 58;
               case 9 -> 12;
               case 10 -> 55;
               case 11 -> 2;
               case 12 -> 30;
               case 13 -> 57;
               case 14 -> 56;
               case 15 -> 18;
               case 16 -> 59;
               case 17 -> 46;
               case 18 -> 34;
               case 19 -> 32;
               case 20 -> 41;
               case 21 -> 29;
               case 22 -> 1;
               case 23 -> 21;
               case 24 -> 19;
               case 25 -> 26;
               case 26 -> 4;
               case 27 -> 5;
               case 28 -> 8;
               case 29 -> 61;
               case 30 -> 35;
               case 31 -> 39;
               case 32 -> 0;
               case 33 -> 42;
               case 34 -> 13;
               case 35 -> 47;
               case 36 -> 11;
               case 37 -> 50;
               case 38 -> 52;
               case 39 -> 6;
               case 40 -> 10;
               case 41 -> 23;
               case 42 -> 3;
               case 43 -> 37;
               case 44 -> 40;
               case 45 -> 51;
               case 46 -> 62;
               case 47 -> 49;
               case 48 -> 43;
               case 49 -> 16;
               case 50 -> 60;
               case 51 -> 28;
               case 52 -> 27;
               case 53 -> 31;
               case 54 -> 9;
               case 55 -> 45;
               case 56 -> 17;
               case 57 -> 53;
               case 58 -> 54;
               case 59 -> 33;
               case 60 -> 36;
               case 61 -> 7;
               case 62 -> 22;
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
      b[0] = "3\bV4\u0014~/\u0012Th\u000ej?\u0011\u001fy\nb9\u0014E4\u000ff,\u0016\u001fù";
      b[1] = "\u0014H.Ink=q2Sl7'e\"P'&#m$U}k&i1W'¦t";
      b[2] = ".`G\u0016\u0019\u0016%oVYr\u00141l";
      b[3] = "+&`S\u000fT )q\u001cbT 4e";
      b[4] = "\u001d\fx'\u007fN\u0016\u0003ih\u0002V\u0005\u0004`!";
      b[5] = "/\u0004^n)b3\u001e\\23v#\u001d\u0017#7~%\u0018Mn:g)XL)u`)\u0018]/,9#\u0019W4>o4Xz/5c%\u000eM\u00018c)\u0019W";
      b[6] = "Uq2j~#|H.p|\u007ff\\>s7nbT8vm#gP-t7î5";
      b[7] = "e*PY(\u001by0R\u00052\u000fi3\u0019\u00145\u001covB\u00033\u0002yvc\u001e7\u000bx";
      b[8] = "\u0000C5\u001b\u0007:\u000bL$Tf4\u0000G \u000e";
      b[9] = "\u0010q~/p$[\"b_\u038bX\u0017!|83<S$a%";
      b[10] = "_Z$&K\u0005\u0002K( *\u0017\u000fC2!m\u0007f\u001d\u007f*G\u0004\fJprAi]\u0018?!P\r\nE#(*P\u001bL%-F\r\n@#L";
      b[11] = "\u0019\u001f?B\u001bERL#2t9\u0019\u001f?B\u001bERL#";
      b[12] = "@\u000b\u0017\u0011Ki\u000bX\u000baҾ\u0015G[\u0015\u0006\bq\u0003^\b\u001bt";
      b[13] = "\u001cH>E(\rW\u001b\"5Fq\u001cH>E(\rW\u001b\"";
      b[14] = "y\u000e!|mts\u00126rQeBL`m<3&\u001b=q5IyH/p+-.\u00153yQ";
      b[15] = "KcD\u001bos\u0016`\u001dN_fvdDT20\u00123\u0019H;JM`\u000bI%.\u001a=\u0017@_";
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
               var12 = b(606599334959842L, 0L);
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
               var23 = b(606599334959842L, 0L);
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
               var23 = b(606599334959842L, 0L);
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
         if (var8 != 233 && var8 != 'v' && var8 != 213 && var8 != 'C') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'T') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'E') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 233) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'v') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 213) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_913DA8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
