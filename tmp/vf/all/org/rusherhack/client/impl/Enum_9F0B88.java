package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.render.C_1F2043;
import org.rusherhack.local.LocalAccess;

public enum Enum_9F0B88 {
   OFF,
   HORIZONTAL,
   DOWN;

   // $VF: synthetic field
   private static final Enum_9F0B88[] թ;
   private static final long a = C_D10D50.a(5692462733996088122L, 7495913875210404377L, MethodHandles.lookup().lookupClass()).a(157374750371312L);
   private static final Object[] b = new Object[17];
   private static final String[] c = new String[17];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 139729343526314L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)((int)(var9 << var2 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[3];
      int var6 = 0;
      String var5 = "ó\u0004\u008c\"\u0080\reê\b\u001b\u0011\u009c«\u009c\u009eÛ\u001a\u0010\u00035<¥\u000e6\u0004õ7÷?\u0007E\u001d9ñ";
      int var7 = "ó\u0004\u008c\"\u0080\reê\b\u001b\u0011\u009c«\u009c\u009eÛ\u001a\u0010\u00035<¥\u000e6\u0004õ7÷?\u0007E\u001d9ñ".length();
      char var4 = '\b';
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[1];
            long var22 = 3912521905480367160L;
            String var17 = C_1F2043.ӭ(var16);
            int var23 = 3 ^ 3;
            int var10005 = 1;
            OFF = new Enum_9F0B88();
            String var18 = var0[0];
            long var24 = 3912649914804857222L;
            String var19 = ItemUtils.$(var18);
            var10005 = 2 ^ 3;
            DOWN = new Enum_9F0B88();
            String var20 = var0[2];
            long var25 = 3912521905480367160L;
            String var21 = C_1F2043.ӭ(var20);
            boolean var27 = true;
            HORIZONTAL = new Enum_9F0B88();
            long var12 = 3912862278407286443L;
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
               case 1 -> 10;
               case 2 -> 21;
               case 3 -> 42;
               case 4 -> 37;
               case 5 -> 39;
               case 6 -> 5;
               case 7 -> 58;
               case 8 -> 49;
               case 9 -> 55;
               case 10 -> 40;
               case 11 -> 15;
               case 12 -> 23;
               case 13 -> 25;
               case 14 -> 26;
               case 15 -> 12;
               case 16 -> 45;
               case 17 -> 36;
               case 18 -> 54;
               case 19 -> 43;
               case 20 -> 24;
               case 21 -> 29;
               case 22 -> 16;
               case 23 -> 63;
               case 24 -> 8;
               case 25 -> 31;
               case 26 -> 9;
               case 27 -> 35;
               case 28 -> 28;
               case 29 -> 57;
               case 30 -> 41;
               case 31 -> 14;
               case 32 -> 61;
               case 33 -> 46;
               case 34 -> 62;
               case 35 -> 47;
               case 36 -> 3;
               case 37 -> 34;
               case 38 -> 4;
               case 39 -> 48;
               case 40 -> 7;
               case 41 -> 44;
               case 42 -> 1;
               case 43 -> 2;
               case 44 -> 19;
               case 45 -> 6;
               case 46 -> 50;
               case 47 -> 33;
               case 48 -> 27;
               case 49 -> 56;
               case 50 -> 60;
               case 51 -> 11;
               case 52 -> 13;
               case 53 -> 17;
               case 54 -> 51;
               case 55 -> 38;
               case 56 -> 59;
               case 57 -> 18;
               case 58 -> 0;
               case 59 -> 52;
               case 60 -> 22;
               case 61 -> 20;
               case 62 -> 30;
               default -> 53;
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
      b[0] = "uco_\u0014#iym\u0003\u000e7yz&\u0012\n?\u007f\u007f|_\u000f;j}&Ϩ";
      b[1] = "\u001ffl;i&6_p!kz,K`\" k(Cf'z&-Gs% Α\u007f";
      b[2] = ">\u001e\u0019.9>5\u0011\baR<!\u0012";
      b[3] = "\tH}vLX\u0002Gl9!X\u0002Zx";
      b[4] = "~w\rE}Dux\u001c\n\u0000\\f\u007f\u0015C";
      b[5] = "\u0012?;\u007ft>;\u0006'evb!\u00127f=s%\u001a1cg> \u001e$a=Ήr";
      b[6] = "n\u0010'AZ\u0016r\n%\u001d@\u0002b\tn\fD\nd\f4AA\u000eq\u000en\u001dM\re\u00072Aı";
      b[7] = "n\u0016n]-Kr\fl\u00017_b\u000f'\u00103Wd\n}]>NhJ|\u00076RrJ@\u0007:ST\u0010`\u001f,";
      b[8] = "H+,\t=\bC$=F\\\u0006H/9\u001c";
      b[9] = "\u00199i}mZ\t7$Lǩ1H9r#sZ\u0019 z \u000e";
      b[10] = "nu\u0002\u0014#z~{O%\u0000V^D!b\u0006MMAsO0`5f\u0018_>-";
      b[11] = "7]{m\u0017('S6\\3\r\u0013-`,\u0005r>Fp\"H";
      b[12] = "W=\u0003/fCZ%W-\u0007ҟkg\u000eskJ\u000b=\b\"{zPa\b$7\u001a\ngY4\u0007";
      b[13] = "hqlyC7a~?w9 8s-y~0Q-1}X -p hH^j*kx\t>0,:h9g7+=nPn8x3\u0014";
      b[14] = "[D~+|n\u0004\u0003l?\u0018>fB1kt\"\u0006\u00187:d\u0012]D7<(r\u0007Bf,\u0018";
      b[15] = "Ft\u0018gH1VzUVg\u001dsBi<[+\u001dg\u0002,Uf";
      b[16] = "\u001a\u0006o\u0000^\u0017\n\b\"1՜|K\u0006t^@\u0017\u001a\u001f|]";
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
               var12 = b(630524500316144L, 0L);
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
               var23 = b(630524500316144L, 0L);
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
               var23 = b(630524500316144L, 0L);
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
         if (var8 != 'r' && var8 != 220 && var8 != 'm' && var8 != 162) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'V') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 219) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'r') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 220) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'm') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_9F0B88" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
