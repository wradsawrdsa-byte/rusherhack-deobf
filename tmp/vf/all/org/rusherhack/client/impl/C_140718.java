package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.local.LocalAccess;

public final class C_140718 extends ListView<C_E592AA> {
   private static final long c = C_D10D50.a(5383942477429536591L, 4677471793135461600L, MethodHandles.lookup().lookupClass()).a(11545524453628L);
   private static final Object[] d = new Object[16];
   private static final String[] f = new String[16];

   public C_140718(String var1, Window var2, List<C_E592AA> var3, List var4) {
      long var5 = c ^ 1997173081791L;
      super(var2, var3, var4);
      long var10002 = 3051632862928182947L;
      var10002 = 3051345844804362826L;
      ListSetting var10001 = (ListSetting)var1.ǩ.Ց();
      long var10003 = 3051525853512183085L;
      String[] var10 = var10001.getElementAttributes(null);
      int var13 = 3 & 4;
      boolean var10004 = true;
      String var11 = var10[var13];
      var10002 = 3051602281876261293L;
      ListView$Column var8 = this.addColumn(var11);
      var10002 = 3051686800650578057L;
      this.sortByColumn(var8);
   }

   static {
      d();
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      } else {
         Object var5 = d[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 55;
               case 1 -> 32;
               case 2 -> 41;
               case 3 -> 51;
               case 4 -> 31;
               case 5 -> 9;
               case 6 -> 42;
               case 7 -> 1;
               case 8 -> 40;
               case 9 -> 5;
               case 10 -> 12;
               case 11 -> 60;
               case 12 -> 58;
               case 13 -> 21;
               case 14 -> 63;
               case 15 -> 10;
               case 16 -> 34;
               case 17 -> 62;
               case 18 -> 38;
               case 19 -> 26;
               case 20 -> 43;
               case 21 -> 46;
               case 22 -> 16;
               case 23 -> 0;
               case 24 -> 37;
               case 25 -> 15;
               case 26 -> 8;
               case 27 -> 11;
               case 28 -> 18;
               case 29 -> 23;
               case 30 -> 50;
               case 31 -> 2;
               case 32 -> 52;
               case 33 -> 54;
               case 34 -> 27;
               case 35 -> 56;
               case 36 -> 47;
               case 37 -> 49;
               case 38 -> 30;
               case 39 -> 59;
               case 40 -> 61;
               case 41 -> 33;
               case 42 -> 39;
               case 43 -> 25;
               case 44 -> 14;
               case 45 -> 20;
               case 46 -> 29;
               case 47 -> 19;
               case 48 -> 35;
               case 49 -> 28;
               case 50 -> 7;
               case 51 -> 45;
               case 52 -> 36;
               case 53 -> 22;
               case 54 -> 53;
               case 55 -> 17;
               case 56 -> 4;
               case 57 -> 57;
               case 58 -> 24;
               case 59 -> 44;
               case 60 -> 6;
               case 61 -> 13;
               case 62 -> 3;
               default -> 48;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void d() {
      d[0] = "-*l]\rA10n\u0001\u0017U!3%\u0010\u0013]'6\u007f]\u001eD+v~\u001aQC+6o\u001c\b\u001a41n\u0004Qx++\u007f%\u0016Q5";
      d[1] = "flg1SXmcv~.@~d\u007f7";
      d[2] = "!?8X[G=%:\u0004AS-&q\u0015E[+#+XHB'c*\u001f\u0007E'#;\u0019^\u001c8$:\u0001\u0007~'>+ @W9i\u001c\u0019EG##";
      d[3] = "L\u0004ieUXP\u001ek9OL@\u001d (H_FX}.SYJ\u0018iekDP\u0002].SYJ\u0018i";
      d[4] = ".*\u000eC\u001cq%%\u001f\f}\u007f..\u001bV";
      d[5] = "\u0017:\u0001\u0001j\"b\u001a\n\u000e{m\u001f\u0002\u0019\tr$w";
      d[6] = void.class;
      f[6] = "java/lang/Void";
      d[7] = ")/q\u001aF\u001455sF\\\u0000%68WX\b#3b\u001a]\f618Ե";
      d[8] = "-_dI>-1Ef\u0015$9!F-\u0004#*'\u0003p\u00028,+CdI\u001f=6Yj\t+";
      d[9] = "\u0016`\u0015rJC\nz\u0017.PW\u001ay\\?T_\u001c|\u0006rQ[\t~\\ɿ";
      d[10] = "\u000bZc]x\u000b\u0017@a\u0001b\u001f\u0007C*\u0010f\u0017\u0001Fp]c\u0013\u0014D*М";
      d[11] = "&\u0011zc\u000b\u0004q\u0014e7hԱ\u001bA83\u0001\u0017!No&\u001ah";
      d[12] = "\u001f4yig{\u00026|\u0005\u007f*\u0017\u0014\"ak#\u001d_|5.>\u00181&byx{e|=g{F!%elF";
      d[13] = "\u0018*\b,X=\u0012v\u0013wd2Oh%p\t8Or\u0014]\u0018!Xu\u0002i\u00180Y\u0014S$\u0014lCu\u001a*\u0019d\"/\t.Zg\u0018(\t%]]";
      d[14] = "\u0000`Rr\b\n\u001dbW\u001e\u0002P\u001ew$o2P\u0000v\u000bxy\r]3\u001f#DI\u0004k\u0014\u001eE^\u001duWu\u0002YYvn";
      d[15] = "hdb#\u0010\u0004=mu}mƜV>g.\u0006\u0002of{\"\u0012";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4]);
            d[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = h(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               d[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     d[var4] = var13;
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
               var12 = n(329855477987161L, 0L);
            }
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = h(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = g(var23, var10, var15, var13, var14);
            if (var26 != null) {
               d[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(329855477987161L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = h(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     d[var4] = var19;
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
               var23 = n(329855477987161L, 0L);
            }
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'K' && var8 != 'y' && var8 != 194 && var8 != 163) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'g') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 217) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'K') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'y') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 194) {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_140718" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
