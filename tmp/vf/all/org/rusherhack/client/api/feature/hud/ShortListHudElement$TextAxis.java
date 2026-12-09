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

public enum ShortListHudElement$TextAxis {
   X,
   Y;

   private static final long a = C_D10D50.a(2446943715377152652L, 5633048423837023479L, MethodHandles.lookup().lookupClass()).a(219773638980231L);
   private static final Object[] b = new Object[16];
   private static final String[] c = new String[16];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var0 = a ^ 63769123834114L;
      a();
      long var10003 = 2127608572275543359L;
      String var10002 = "R";
      int var2 = 3 >> 2;
      int var10005 = 1;
      X = new ShortListHudElement$TextAxis();
      var10003 = 2127760336001434061L;
      var10005 = 3 >> 1;
      long var10000 = 2127455960024915483L;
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
               case 0 -> 30;
               case 1 -> 20;
               case 2 -> 7;
               case 3 -> 22;
               case 4 -> 9;
               case 5 -> 41;
               case 6 -> 28;
               case 7 -> 36;
               case 8 -> 3;
               case 9 -> 57;
               case 10 -> 17;
               case 11 -> 31;
               case 12 -> 59;
               case 13 -> 44;
               case 14 -> 60;
               case 15 -> 33;
               case 16 -> 62;
               case 17 -> 42;
               case 18 -> 16;
               case 19 -> 49;
               case 20 -> 1;
               case 21 -> 50;
               case 22 -> 47;
               case 23 -> 6;
               case 24 -> 26;
               case 25 -> 24;
               case 26 -> 5;
               case 27 -> 55;
               case 28 -> 2;
               case 29 -> 18;
               case 30 -> 29;
               case 31 -> 54;
               case 32 -> 21;
               case 33 -> 10;
               case 34 -> 37;
               case 35 -> 12;
               case 36 -> 43;
               case 37 -> 51;
               case 38 -> 34;
               case 39 -> 63;
               case 40 -> 4;
               case 41 -> 15;
               case 42 -> 8;
               case 43 -> 46;
               case 44 -> 35;
               case 45 -> 48;
               case 46 -> 27;
               case 47 -> 25;
               case 48 -> 56;
               case 49 -> 45;
               case 50 -> 32;
               case 51 -> 40;
               case 52 -> 38;
               case 53 -> 39;
               case 54 -> 11;
               case 55 -> 0;
               case 56 -> 13;
               case 57 -> 19;
               case 58 -> 58;
               case 59 -> 23;
               case 60 -> 61;
               case 61 -> 53;
               case 62 -> 14;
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

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      b[0] = "9jJP\u0015\t%pH\f\u000f\u001d5s\u0003\u001d\u000b\u00153vYP\u0006\f?6K\u001b\u0006\b#jHP\u000f\t26~\u0016\b\u000e\"TD\r\u00134#|h\u0012\u0002\u00113vYZ3\u0019.ll\u0006\u000e\u000f";
      b[1] = "~z>0\u0016[WC\"*\u0014\u0007MW2)_\u0016I_4,\u0005[DF8l\u0017\u0010DB$0\u0014[MC5l\"\u001dJD%\u000e\u0018\u0006Q~$&4\u0019@[4,\u0005QqS)60\rLEj";
      b[2] = "\u001ea@vu\u0016\u0002{B*o\u0002\u0012x\t;k\n\u0014}Svf\u0013\u0018=U=i\u0007\u0014a\t\nb\r\u0015vU\u001bh\r\u0005v_,";
      b[3] = ".29,nN%=(c\u0013V6:!*";
      b[4] = "Xz@mb;D`B1x/Tc\t |'RfSmq>^&R7y\"D&n-`;CJR*|*Rz";
      b[5] = "y\u001c\u0003\u001f9uP%\u001f\u0005;)J1\u000f\u0006p8N9\t\u0003*uC \u0005C8>C$\u0019\u001f;uJ%\bC\r3M\"\u0018!7(V\u0018\u0019\t\u001b7G=\t\u0003*\u007fv5\u0014\u0019\u001f#K#W";
      b[6] = "&'\u0016]wi-(\u0007\u0012\u001ck9+";
      b[7] = "\u001fi\u001d0Jr\u0014f\f\u007f'r\u0014{\u0018";
      b[8] = "Q;\u0014&\u0001PZ4\u0005i`^Q?\u00013";
      b[9] = "aOdN]ue\u001e04ȅ\rd\u00188P\u000bhh\u0019#Te";
      b[10] = "<\u0012OV\u001d{a^H\bf,\u0005YN\u0017\bg~^\u0014\b^\u0000?\u0001]\b\u0001{8[B^f";
      b[11] = ".F~\u0011A\u0006`\u0003vK9\u001f{YyE~\u000f\u0012\u0000:XK\u0004x[zHPa(_uF^\u001a/\u0005j\u00109]iG=P^\u0013,Og(";
      b[12] = "K\u0015:NZ\u0001\u0018\u0002;T*\u0017q^#_D\\\nYy@\u0012;K\u00060@M@L\\/\u0016*";
      b[13] = "Y\u0000>.\u00160]QjT~HY\u0000>.\u00160]Qj";
      b[14] = "(\u001b\t__`,J]%ō\u0018-LUA\t}!MNE";
      b[15] = "Z\u0014<\u000ehf^Eht\u0001\u001eZ\u0014<\u000ehf^Eh";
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
               var12 = b(600289806817599L, 0L);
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
               var23 = b(600289806817599L, 0L);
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
               var23 = b(600289806817599L, 0L);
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
         if (var8 != 208 && var8 != 186 && var8 != 'V' && var8 != 170) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'M') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'w') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 208) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 186) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'V') {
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
         throw new RuntimeException("org/rusherhack/client/api/feature/hud/ShortListHudElement$TextAxis" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
