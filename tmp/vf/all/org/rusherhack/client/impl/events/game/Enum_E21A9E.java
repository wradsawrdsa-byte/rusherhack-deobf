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
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.client.impl.render.C_B3684F;
import org.rusherhack.local.LocalAccess;

public enum Enum_E21A9E {
   RAINSNOW,
   THUNDER;

   // $VF: synthetic field
   private static final Enum_E21A9E[] Ȑ;
   private static final long a = C_D10D50.a(2640406268195936260L, 8648641298594593546L, MethodHandles.lookup().lookupClass()).a(62543237841471L);
   private static final Object[] b = new Object[16];
   private static final String[] c = new String[16];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 64153695332900L;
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
      String var5 = "\u00ad²Ò\u0013úê\u0004¸\u0010@©=\u001a¹\u0090\u0018\u00adª^æù\u0090º\u009aU";
      int var7 = "\u00ad²Ò\u0013úê\u0004¸\u0010@©=\u001a¹\u0090\u0018\u00adª^æù\u0090º\u009aU".length();
      char var4 = '\b';
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[1];
            long var20 = 5921282774462052653L;
            String var17 = BlockReference.$(var16);
            int var21 = 3 ^ 3;
            int var10005 = 1;
            RAINSNOW = new Enum_E21A9E();
            String var18 = var0[0];
            long var22 = 5921456045789995411L;
            String var19 = C_B3684F.ȭ(var18);
            var10005 = 3 >> 1;
            THUNDER = new Enum_E21A9E();
            long var12 = 5921605484099909164L;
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
               case 0 -> 13;
               case 1 -> 11;
               case 2 -> 26;
               case 3 -> 58;
               case 4 -> 28;
               case 5 -> 41;
               case 6 -> 55;
               case 7 -> 54;
               case 8 -> 25;
               case 9 -> 2;
               case 10 -> 36;
               case 11 -> 22;
               case 12 -> 52;
               case 13 -> 7;
               case 14 -> 1;
               case 15 -> 3;
               case 16 -> 30;
               case 17 -> 21;
               case 18 -> 8;
               case 19 -> 34;
               case 20 -> 23;
               case 21 -> 51;
               case 22 -> 15;
               case 23 -> 38;
               case 24 -> 33;
               case 25 -> 20;
               case 26 -> 27;
               case 27 -> 57;
               case 28 -> 0;
               case 29 -> 9;
               case 30 -> 39;
               case 31 -> 53;
               case 32 -> 18;
               case 33 -> 12;
               case 34 -> 47;
               case 35 -> 45;
               case 36 -> 49;
               case 37 -> 37;
               case 38 -> 14;
               case 39 -> 60;
               case 40 -> 24;
               case 41 -> 59;
               case 42 -> 43;
               case 43 -> 4;
               case 44 -> 5;
               case 45 -> 50;
               case 46 -> 6;
               case 47 -> 63;
               case 48 -> 16;
               case 49 -> 10;
               case 50 -> 35;
               case 51 -> 48;
               case 52 -> 29;
               case 53 -> 31;
               case 54 -> 40;
               case 55 -> 44;
               case 56 -> 62;
               case 57 -> 46;
               case 58 -> 32;
               case 59 -> 56;
               case 60 -> 61;
               case 61 -> 17;
               case 62 -> 19;
               default -> 42;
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
      b[0] = "FZz\nQJZ@xVK^JC3GOVLFi\nJRYD3AUZG\\n\nD^DM3ɣ";
      b[1] = "\u0001\u0017D21N(.X(3\u00122:H+x\u000362N.\"N36[,x\u0005,>E4%N=:F%xȧa";
      b[2] = "\f\u0007r\u0003Y;\u0007\bcL29\u0013\u000b";
      b[3] = "[L-\u001a\u000b\u001aPC<Uf\u001aP^(";
      b[4] = "$%t\u0014\u0003h/*e[~p<-l\u0012";
      b[5] = "}F\u001d9\u00101a\\\u001fe\n%q_Tt\u000e-wZ\u000e9\u000b)bXTe\u0007*vQ\b9ȏ";
      b[6] = "#olA!\u001e\nVp[#B\u0010B`XhS\u0014Jf]2\u001e\u0011Ns_hU\u000eFmG5\u001e\u001fBnVhɷC";
      b[7] = "D,J\u0000OMX6H\\UYH5\u0003MQQN0Y\u0000\\HBpKK\\L^,H\u0000^WF3L@Y\u0016J,J\u0000\u007fTD=F|X^N,H@^]";
      b[8] = "\u0002\\-_4p\tS<\u0010U~\u0002X8J";
      b[9] = "\u000fYQJ2BXOPIPȀ4\u001aJ\\j\u0015\u000f[KL %\u000e[N\u0019`\u001eOZ^SP";
      b[10] = "\u00005\u0019\u0012ZX\u0002!]/ɩc\u0001-OH]\r\u0002tY\u00178";
      b[11] = ".\u0017_\u001eT\f,\u0003\u001b#jwN./nl7.\u0017_\u001eT\f,\u0003\u001b";
      b[12] = "x\u0003U(]7z\u0017\u0011\u0015ȧ\fy\u001b\u0003rZbzB\u0015-";
      b[13] = "\b\u0012HD5gA\n\u001b\u0002EhX\t^\u0015\u0002x1WGI#w\u0000\t\u001eG4\u0016\u000b\u0016\\Bu-J\u0017L\bE/N\u0006\u001f\b4fVUYx";
      b[14] = "<\u0004\"\txg>\u0010f4@\u0015@=Er]\u0003\u0001Fa\b'>:DuL";
      b[15] = "\u001e*V\"p\u001c^wE3KK# F-qW\u0018aG=;g\u0019aBh{\\X`R\"K";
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
               var12 = b(580703720217400L, 0L);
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
               var23 = b(580703720217400L, 0L);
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
               var23 = b(580703720217400L, 0L);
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
         if (var8 != 'l' && var8 != 251 && var8 != 'C' && var8 != 241) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'U') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 245) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'l') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 251) {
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
         throw new RuntimeException("org/rusherhack/client/impl/events/game/Enum_E21A9E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
