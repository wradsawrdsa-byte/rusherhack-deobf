package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.bind.IBindManager;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.local.LocalAccess;

public final class C_254901 extends BindSetting {
   private static int Ĝ;
   private static final long b = C_D10D50.a(-1201975659069632913L, -3759445979555634901L, MethodHandles.lookup().lookupClass()).a(273677590868865L);
   private static final Object[] i = new Object[19];
   private static final String[] j = new String[19];

   public IKey Ͽ() {
      long var1 = b ^ 71969835257676L;
      long var10000 = 3050433022701739394L;
      IBindManager var3 = RusherHackAPI.getBindManager();
      long var10001 = 3049523569310270190L;
      Object2ObjectMap var4 = var3.getBindRegistry();
      long var10002 = 3050353309895027058L;
      var10002 = 3050607907994462059L;
      return (IKey)var4.get(this.ń);
   }

   public C_254901(C_70BF95 var1, String var2, String var3, IKey var4, ToggleableModule var5) {
      super(var2, var3, var4);
      this.ń = var5;
   }

   public void տ(IKey var1) {
      long var2 = b ^ 49962107915170L;
      long var6 = -1244334178099209876L;
      IBindManager var7 = RusherHackAPI.getBindManager();
      long var10002 = -1244290744806789732L;
      long var10003 = -1244474504038151814L;
      var7.setBind(this.ń, (IBindable)var1);
      super.setValue(var1);
   }

   public static void Ɍ(int var0) {
      Ĝ = var0;
   }

   public static int Ȁ() {
      return Ĝ;
   }

   public static int ʲ() {
      int var0 = Ȁ();

      try {
         return var0 == 0 ? 109 : 0;
      } catch (class_151 var1) {
         throw c(var1);
      }
   }

   static {
      long var0 = b ^ 102094519840905L;
      c();
      long var10000 = -7669463555862653742L;
      if (ʲ() != 0) {
         long var10001 = -7667530530651113876L;
         Ɍ(126);
      }
   }

   private static class_151 c(class_151 var0) {
      return var0;
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      } else {
         Object var5 = i[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 10;
               case 1 -> 21;
               case 2 -> 14;
               case 3 -> 52;
               case 4 -> 46;
               case 5 -> 51;
               case 6 -> 43;
               case 7 -> 12;
               case 8 -> 20;
               case 9 -> 48;
               case 10 -> 53;
               case 11 -> 25;
               case 12 -> 32;
               case 13 -> 31;
               case 14 -> 39;
               case 15 -> 3;
               case 16 -> 57;
               case 17 -> 59;
               case 18 -> 58;
               case 19 -> 44;
               case 20 -> 55;
               case 21 -> 19;
               case 22 -> 7;
               case 23 -> 63;
               case 24 -> 40;
               case 25 -> 37;
               case 26 -> 16;
               case 27 -> 5;
               case 28 -> 27;
               case 29 -> 23;
               case 30 -> 9;
               case 31 -> 61;
               case 32 -> 45;
               case 33 -> 41;
               case 34 -> 11;
               case 35 -> 28;
               case 36 -> 17;
               case 37 -> 60;
               case 38 -> 62;
               case 39 -> 8;
               case 40 -> 33;
               case 41 -> 26;
               case 42 -> 15;
               case 43 -> 2;
               case 44 -> 36;
               case 45 -> 13;
               case 46 -> 38;
               case 47 -> 22;
               case 48 -> 56;
               case 49 -> 35;
               case 50 -> 50;
               case 51 -> 34;
               case 52 -> 18;
               case 53 -> 54;
               case 54 -> 29;
               case 55 -> 47;
               case 56 -> 42;
               case 57 -> 0;
               case 58 -> 1;
               case 59 -> 4;
               case 60 -> 6;
               case 61 -> 24;
               case 62 -> 30;
               default -> 49;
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

            j[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      i[0] = "e\u0010q\u0003M\u0016y\ns_W\u0002i\t8NS\no\fb\u0003V\u000ez\u000e8м";
      i[1] = "(B^h]L4X\\4GX$[\u0017%@K\"\u001e[/A]i[\\?\u0001p\fU@";
      i[2] = void.class;
      j[2] = "java/lang/Void";
      i[3] = int.class;
      j[3] = "java/lang/Integer";
      i[4] = "Jf\r)\"(V|\u000fu8<F\u007fDd<4@z\u001e)1-L:8r#5@f\"f36dD#";
      i[5] = "\u0007ki\u0016\u0014B\u001bqkJ\u000eV\u000br [\n^\rwz\u0016\u0007G\u00017lQ\bSFPLQ\bS%x`Y\u0001R\u001a";
      i[6] = "TL V-{HV\"\n7oXUi\u001b0|^\u0010%\u00111j\u0015w\u0005\u00111jZ\\+\u001d";
      i[7] = "&damH{:~c1Ro*}( Vg,xrm[~ 8`&[z<dcmWa-cj&\u0014Z&qa/_o+zc\u000eUj<zc";
      i[8] = "j\u0000\u0011VHkn\u001d\u0011GUk-\u0012^PRww\u001dS\rI`i\u0011\\WU,L\u0016UFEv1;]ICaw9^S";
      i[9] = "\u001d}3En^\u0016r\"\n\u000fP\u001dy&P";
      i[10] = "kd.+]y-&*w#m=d\tpEzP$,p\u001au(i(nH\u0016ir:`\\rli-/#/+zs)\u001cd7e2\u0011";
      i[11] = "9RuH$U#D6'Գ;`\\0V;_eG'\u0019D\u0002\"Ty\u001f{I>K8'";
      i[12] = "\u001bw3w!N]\"lwGSMe\u001f}!Pep3u(QZ\u0019n`*\u0006^v(\".Z ";
      i[13] = " D. \u001er:RmOĲ\u001c}\u0010r!\u0015%8\u001f{0";
      i[14] = ";/TzK\u0015:/I~vFk4+)\rY`,U/\u001bEbH\u0015l\u0006Ob6\u0013z\u001aM\u0006";
      i[15] = "\u007f\u0006{Pi&e\u00108?ʳH%\u001b<^3.u\u0013;[\t";
      i[16] = "%x.\u0000Q\u0017?nmoɵy\u007fei\u000e\u000b\u001f/mn\u000b1@>~\"W\u000e\u000b\"aco";
      i[17] = "e\u0004,ILF#F(\u00152F3\u0004\u000b\u0012TE\u0004\u0015.\u0012IU$\tANUV3E}OUK7x";
      i[18] = "\u0001Rboc\u0013\u001bD!\u0000ϴ}X\\'q|\u0019]G0>\u0003";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4]);
            i[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = f(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = j[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               i[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     i[var4] = var13;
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
               var12 = j(690988222704585L, 0L);
            }
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = f(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = j[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = e(var23, var10, var15, var13, var14);
            if (var26 != null) {
               i[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(690988222704585L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = f(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     i[var4] = var19;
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
               var23 = j(690988222704585L, 0L);
            }
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 197 && var8 != 230 && var8 != 'P' && var8 != 201) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 193) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 218) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 197) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 230) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'P') {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_254901" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
