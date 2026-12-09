package org.rusherhack.client.impl.events.game;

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
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.local.LocalAccess;

public enum Enum_8A3BC9 {
   WATER,
   ENTITY,
   BLOCK;

   // $VF: synthetic field
   private static final Enum_8A3BC9[] Ӧ;
   private static final long a = C_D10D50.a(-3320945547045363231L, -8879405772510783861L, MethodHandles.lookup().lookupClass()).a(156676533788273L);
   private static final Object[] b = new Object[17];
   private static final String[] c = new String[17];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 133407215423571L;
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
      String var5 = "éÊÒG9y¢Þ\b\u0099ítÅô<0o\bcj¿|ao«\u009f";
      int var7 = "éÊÒG9y¢Þ\b\u0099ítÅô<0o\bcj¿|ao«\u009f".length();
      char var4 = '\b';
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[2];
            long var22 = -3392667904786483992L;
            String var17 = BindManagerBase.$(var16);
            int var23 = 2 & 5;
            int var10005 = 1;
            ENTITY = new Enum_8A3BC9();
            String var18 = var0[1];
            long var24 = -3392530697894048296L;
            String var19 = ItemReference.$(var18);
            var10005 = 2 ^ 3;
            BLOCK = new Enum_8A3BC9();
            String var20 = var0[0];
            long var25 = -3392667904786483992L;
            String var21 = BindManagerBase.$(var20);
            boolean var27 = true;
            WATER = new Enum_8A3BC9();
            long var12 = -3392716573683478780L;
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
               case 0 -> 26;
               case 1 -> 21;
               case 2 -> 55;
               case 3 -> 54;
               case 4 -> 28;
               case 5 -> 2;
               case 6 -> 45;
               case 7 -> 43;
               case 8 -> 63;
               case 9 -> 35;
               case 10 -> 32;
               case 11 -> 44;
               case 12 -> 62;
               case 13 -> 48;
               case 14 -> 51;
               case 15 -> 40;
               case 16 -> 25;
               case 17 -> 27;
               case 18 -> 42;
               case 19 -> 17;
               case 20 -> 36;
               case 21 -> 18;
               case 22 -> 39;
               case 23 -> 11;
               case 24 -> 58;
               case 25 -> 53;
               case 26 -> 37;
               case 27 -> 31;
               case 28 -> 57;
               case 29 -> 38;
               case 30 -> 46;
               case 31 -> 60;
               case 32 -> 14;
               case 33 -> 16;
               case 34 -> 56;
               case 35 -> 59;
               case 36 -> 50;
               case 37 -> 0;
               case 38 -> 10;
               case 39 -> 22;
               case 40 -> 20;
               case 41 -> 49;
               case 42 -> 29;
               case 43 -> 33;
               case 44 -> 1;
               case 45 -> 24;
               case 46 -> 61;
               case 47 -> 7;
               case 48 -> 13;
               case 49 -> 8;
               case 50 -> 23;
               case 51 -> 6;
               case 52 -> 4;
               case 53 -> 19;
               case 54 -> 9;
               case 55 -> 30;
               case 56 -> 52;
               case 57 -> 15;
               case 58 -> 3;
               case 59 -> 34;
               case 60 -> 5;
               case 61 -> 41;
               case 62 -> 12;
               default -> 47;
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
      b[0] = ":\b\fnK51\u0007\u001d! 7%\u0004";
      b[1] = "6\u0005\u00055+'=\n\u0014zF'=\u0017\u0000";
      b[2] = "l\u000f$w1kg\u000058Lst\u0007<q";
      b[3] = "\u007f\u001c%>?|c\u0006'b%hs\u0005ls!`u\u00006>$d`\u0002lu;l~\u001a1>*h}\u000blʣ";
      b[4] = "s5P0|MZ\fL*~\u0011@\u0018\\)5\u0000D\u0010Z,oMA\u0014O.5\u0006^\u001cQ6hMO\u0018R'5ː\u0013";
      b[5] = "_\u0019;~(9C\u00039\"2-S\u0000r35>UE>94(\u001e)5>>\u0001Q\u0005=7?>r\n/5";
      b[6] = "64[\u0002DE*.Y^^Q:-\u0012OZY<(H\u0002W@0hZIWD,4Y\u0002U_4+]BR\u001e84[\u0002\u007fD<+nIPU+#ROS";
      b[7] = "\u00021%#A\u001e+\b99CB1\u001c):\bS5\u0014/?R\u001e0\u0010:=\bU/\u0018$%U\u001e>\u001c'4\bʃb";
      b[8] = "\u001eU?Ms=\u0015Z.\u0002\u00123\u001eQ*X";
      b[9] = "H\u001fp\u0010*eI\u001avP\u0012\u001167\u0007.\u0012a\u001dL1U,`\u0018Jq";
      b[10] = "B$\u001dP\u0019`C!\u001b\u0010!աxwS\u0016\u001e,\u0003r\u0010I\u001a^";
      b[11] = "//5\n5\u0017j)8\tMY\u0013-+\u0013&Ihx6\u0019/u*m5\u001fq\u000e\u007fp?\u0016M";
      b[12] = "\u0003\u000bIl\u0016:\u0002\u000eO,.Ӫ9X\u0007*\u0011vB]Du\u0015";
      b[13] = "50\u0002+-d2;\u0019\"\u001c.\tk\u00075w>r>\u001a?~\u00020+\u00199 ye6\u00130\u001c";
      b[14] = "`5v+68wle\u001b'!o.c\\7H28kt015.>$Yqr4e'\"$o>l\u001b2.scak%w`S";
      b[15] = "wdy!I\u000bva\u007faqj\u0004W\b\u0006q\u000f\"78dO\u000e'1x";
      b[16] = "4Mpp2c5Hv0\n\u0010H~\rQ[]4Mpp2c5Hv0";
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
               var12 = b(563452136504299L, 0L);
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
               var23 = b(563452136504299L, 0L);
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
               var23 = b(563452136504299L, 0L);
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
         if (var8 != 235 && var8 != 'a' && var8 != 'l' && var8 != 'V') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 248) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 222) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 235) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'a') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'l') {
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
         throw new RuntimeException("org/rusherhack/client/impl/events/game/Enum_8A3BC9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
