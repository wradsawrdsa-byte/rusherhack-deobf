package org.rusherhack.client.api.feature.hud;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.client.impl.render.C_B3684F;
import org.rusherhack.core.utils.Version;
import org.rusherhack.local.LocalAccess;

public enum ListHudElement$SortingMode {
   ALPHABETICAL,
   LEXICOGRAPHICAL;

   public final Comparator<ListHudElement$ListItem> comparator;
   private static final long a = C_D10D50.a(-8866600207592903174L, 8559552830106018626L, MethodHandles.lookup().lookupClass()).a(274060007621706L);
   private static final Object[] b = new Object[24];
   private static final String[] c = new String[24];

   private ListHudElement$SortingMode(Comparator<ListHudElement$ListItem> var3) {
      this.comparator = var3;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 64808426513559L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)((int)(var9 << var2 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[2];
      int var6 = 0;
      String var5 = "\u0094÷\n«\u0013\u0087-\u009aÑô{2?\u0085\u0093\u000f\u0010´<Õ-$\u0081CuæþÝÖÎVhj";
      int var7 = "\u0094÷\n«\u0013\u0087-\u009aÑô{2?\u0085\u0093\u000f\u0010´<Õ-$\u0081CuæþÝÖÎVhj".length();
      char var4 = 16;
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[1];
            long var20 = 7793733123391914222L;
            String var17 = Version.$(var16);
            int var21 = 3 ^ 3;
            int var10005 = 1;
            ToDoubleFunction var10004 = var0x -> {
               long var1x = a ^ 24648125949316L;
               long var10001x = 7870924947283070864L;
               return -var0x.getWidth();
            };
            long var25 = 7793840667416773191L;
            LEXICOGRAPHICAL = new ListHudElement$SortingMode(Comparator.comparingDouble(var10004));
            String var18 = var0[0];
            long var22 = 7795342357135794019L;
            String var19 = C_B3684F.ȭ(var18);
            int var23 = 2 ^ 3;
            var10005 = 2 ^ 3;
            Function var24 = ListHudElement$ListItem::toString;
            long var27 = 7794006814603011094L;
            ALPHABETICAL = new ListHudElement$SortingMode(Comparator.comparing(var24));
            long var12 = 7793585960346565662L;
            return;
         }

         var4 = var5.charAt(var3);
      }
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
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
               case 0 -> 32;
               case 1 -> 17;
               case 2 -> 29;
               case 3 -> 20;
               case 4 -> 43;
               case 5 -> 63;
               case 6 -> 11;
               case 7 -> 59;
               case 8 -> 52;
               case 9 -> 38;
               case 10 -> 6;
               case 11 -> 34;
               case 12 -> 37;
               case 13 -> 2;
               case 14 -> 21;
               case 15 -> 0;
               case 16 -> 46;
               case 17 -> 44;
               case 18 -> 61;
               case 19 -> 60;
               case 20 -> 12;
               case 21 -> 26;
               case 22 -> 24;
               case 23 -> 30;
               case 24 -> 56;
               case 25 -> 58;
               case 26 -> 22;
               case 27 -> 1;
               case 28 -> 28;
               case 29 -> 57;
               case 30 -> 16;
               case 31 -> 23;
               case 32 -> 35;
               case 33 -> 49;
               case 34 -> 19;
               case 35 -> 53;
               case 36 -> 13;
               case 37 -> 41;
               case 38 -> 5;
               case 39 -> 10;
               case 40 -> 3;
               case 41 -> 31;
               case 42 -> 40;
               case 43 -> 33;
               case 44 -> 9;
               case 45 -> 42;
               case 46 -> 15;
               case 47 -> 54;
               case 48 -> 27;
               case 49 -> 4;
               case 50 -> 50;
               case 51 -> 36;
               case 52 -> 62;
               case 53 -> 18;
               case 54 -> 47;
               case 55 -> 51;
               case 56 -> 45;
               case 57 -> 48;
               case 58 -> 14;
               case 59 -> 25;
               case 60 -> 7;
               case 61 -> 55;
               case 62 -> 39;
               default -> 8;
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
      b[0] = "niF[i\rrsD\u0007s\u0019bp\u000f\u0016w\u0011duU[z\bh5G\u0010z\ftiD[s\re5m\u001ch\fInE0w\u001dl~O\u0001?4hhU<o\u001dl";
      b[1] = double.class;
      c[1] = "java/lang/Double";
      b[2] = "\u001fv}\u001a\"\u0003\u0003l\u007fF8\u0017\u0013o4W<\u001f\u0015jn\u001a1\u0006\u0019*|Q1\u0002\u0005v\u007f\u001a8\u0003\u0014*V]#\u00028q~q<\u0013\u001dat@t%\u001fvn]>\u0011=k~Q";
      b[3] = "\u0005D&1iD,}:+k\u00186i*( \t2a,-zD?x mh\u000f?|<1kD6}-mB\u0003-|\u00016j/2m$&`\u001ez[&1z\u00030o\u0004,j\u000fe";
      b[4] = "N>|(N4E1mg%6Q2";
      b[5] = "}}G\u0007G6vrVH*6voB";
      b[6] = "K%+76\u000f@*:xK\u0017S-31";
      b[7] = "\u001dXnhIe\u0001Bl4Sq\u0011A'%Wy\u0017D}hR}\u0002F'4^~\u0016O{hɖ";
      b[8] = "\u0016nd\f\u001a[\bf~CwA\u0011\u007fs\u001fUZ\u0013}";
      b[9] = "\u0019\u001d~IP>\u0007\u0015d\u0006\u0018>\u001d\u001f|A\u0011%](gl\u0011>\u0011\u0010mn\u000b%\u0010\baG\u0010";
      b[10] = "@udo2%iLxu0ysXhv{hwPns!%zIb33nzM~o0%sLo3\u0019bhMCh1Nw\\fx;\u007f?jdo!bu^Fr1n ";
      b[11] = "]b\rDb+Ax\u000f\u0018x?Q{D\t\u007f,W>\u001f\u001ey2A><\u000fb-[\u007f\u0004";
      b[12] = "\u0012\rTI\u0018U\f\u0005N\u0006PU\u0016\u000fVAYNV*WFUT\u0011\u0003L";
      b[13] = "\u0001>O+|t\n1^d\u001dz\u0001:Z>";
      b[14] = "@+_\u001a\u0005~\u001e(\u0017\u0012kɦ}xH\u0000\u000brE9G\u001d\u0004CA*F\u0000Z{\u0000%[\u000fk";
      b[15] = "|xQWSs=7\u0011[5W\u0001^!`\u007fS\u0019G*`q\u001e|xQWSs=7\u0011[";
      b[16] = "Hx^\bA8OnHP&(\u001b`Q\u0000a8r8\u0017UZ'MoEW\u001cVNjL\r\u0017n\u000feQ\u0002&l\u000evI\nHk\u0018`\u0011m";
      b[17] = "OfX\u0018\u0015\u0000\u000eu\u001fY+R\u0015q\u001d\u0000QX\u0014{)\u000eVS\u0016yeWBW\u0016\u007f_\u000bQB\u0014\u0014X\u001b\u0016HL-\u0019\bQ\tr";
      b[18] = "\u000fm0E:\u0016N\"pI\\?{CAp\u001b4lZX{\u001d0\u007fW\u0000\u0002\"KHumCm\u000bD";
      b[19] = "\u001c\u001c\u000fDU?]\u000fH\u0005kmF\u000bJ\\\u0011gG\u00012\u0005\u0016j^\n^WR8]n\u000fGVw\u001fWNT\u00116!";
      b[20] = "D*b\u0002'\u0015Bt\u007f~$IR\u0013l\u00127D.ug\u0010z\u001d\u001f)k\u001b($";
      b[21] = "A7UOlp\u0000x\u0015C\nӽxv\u000e\u000fhcA,\u0007Vs\u001d";
      b[22] = "\u007fo\r\u0001\u0013[> M\ruҎF.VA\u0017H\u007ft_\u0018\f";
      b[23] = "~\u001fd>\u0018p2[5>\"0N\u001b2<B-vZ=!M\u001crI<<\u0013$3F!3\"";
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
               var12 = b(967843948115764L, 0L);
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
               var23 = b(967843948115764L, 0L);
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
               var23 = b(967843948115764L, 0L);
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
         if (var8 != 'V' && var8 != 241 && var8 != 226 && var8 != 'b') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 220) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'W') {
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
            } else if (var8 == 241) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 226) {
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
         throw new RuntimeException("org/rusherhack/client/api/feature/hud/ListHudElement$SortingMode" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
