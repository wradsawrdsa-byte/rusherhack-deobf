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
import org.rusherhack.core.utils.Pair;
import org.rusherhack.core.utils.Version;
import org.rusherhack.local.LocalAccess;

public enum Enum_894B1C {
   OFF,
   BACKGROUND,
   TEXT;

   // $VF: synthetic field
   private static final Enum_894B1C[] ñ;
   private static final long a = C_D10D50.a(7809420014610601048L, -6576330121709429527L, MethodHandles.lookup().lookupClass()).a(189160352437211L);
   private static final Object[] b = new Object[17];
   private static final String[] c = new String[17];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 25616233663049L;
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
      String var5 = "\u000b\u0097\u000ewX|\u0088Ó\b\u009e»ã\u0092H\u0089Ov\u0010¯â\u0098\u008f\u001bPÒÄ\u0001\u008a5\u0016då²°";
      int var7 = "\u000b\u0097\u000ewX|\u0088Ó\b\u009e»ã\u0092H\u0089Ov\u0010¯â\u0098\u008f\u001bPÒÄ\u0001\u008a5\u0016då²°".length();
      char var4 = '\b';
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[1];
            long var22 = 8490715639635962036L;
            String var17 = Pair.$(var16);
            int var23 = 5 >> 3;
            int var10005 = 1;
            OFF = new Enum_894B1C();
            String var18 = var0[0];
            long var24 = 8490232742683355968L;
            String var19 = Version.$(var18);
            var10005 = 5 >> 2;
            TEXT = new Enum_894B1C();
            String var20 = var0[2];
            long var25 = 8490715639635962036L;
            String var21 = Pair.$(var20);
            boolean var27 = true;
            BACKGROUND = new Enum_894B1C();
            long var12 = 8490612763572717107L;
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
               case 0 -> 42;
               case 1 -> 28;
               case 2 -> 41;
               case 3 -> 20;
               case 4 -> 53;
               case 5 -> 8;
               case 6 -> 26;
               case 7 -> 51;
               case 8 -> 24;
               case 9 -> 63;
               case 10 -> 27;
               case 11 -> 11;
               case 12 -> 14;
               case 13 -> 34;
               case 14 -> 16;
               case 15 -> 43;
               case 16 -> 0;
               case 17 -> 2;
               case 18 -> 33;
               case 19 -> 17;
               case 20 -> 46;
               case 21 -> 31;
               case 22 -> 21;
               case 23 -> 3;
               case 24 -> 5;
               case 25 -> 39;
               case 26 -> 38;
               case 27 -> 60;
               case 28 -> 23;
               case 29 -> 61;
               case 30 -> 35;
               case 31 -> 40;
               case 32 -> 56;
               case 33 -> 9;
               case 34 -> 37;
               case 35 -> 15;
               case 36 -> 25;
               case 37 -> 32;
               case 38 -> 7;
               case 39 -> 36;
               case 40 -> 19;
               case 41 -> 48;
               case 42 -> 10;
               case 43 -> 22;
               case 44 -> 54;
               case 45 -> 44;
               case 46 -> 30;
               case 47 -> 12;
               case 48 -> 52;
               case 49 -> 29;
               case 50 -> 59;
               case 51 -> 55;
               case 52 -> 49;
               case 53 -> 13;
               case 54 -> 47;
               case 55 -> 57;
               case 56 -> 6;
               case 57 -> 4;
               case 58 -> 45;
               case 59 -> 62;
               case 60 -> 58;
               case 61 -> 18;
               case 62 -> 50;
               default -> 1;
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
      b[0] = "\u0010I oKA\fS\"3QU\u001cPi\"U]\u001aU3oPY\u000fWi¤";
      b[1] = "f7(b$xO\u000e4x&$U\u001a${m5Q\u0012\"~7xT\u00167|m³\u0006";
      b[2] = "\u0015\nXu]h\u001e\u0005I:6j\n\u0006";
      b[3] = "u==6#J~2,yNJ~/8";
      b[4] = "(\u0013HB\u001f\u0019#\u001cY\rb\u00010\u001bPD";
      b[5] = "#\u001cE]\u0006\u0002?\u0006G\u0001\u001c\u0016/\u0005\f\u0010\u001b\u0005)@W\u0007\u001d\u001b?@r\u0012\u001d\u0005";
      b[6] = "\u00125KxL*\u000e/I$V>\u001e,\u00025Q-\u0018iY\"W3\u000eiz3L,\u0014(B";
      b[7] = "\u0007~zUr1.GfOpm4SvL;|0[pIa15_eK;úg";
      b[8] = "\u0012\u0010\u000bxZ/\u0019\u001f\u001a7;!\u0012\u0014\u001em";
      b[9] = "g=\u00067-\\85Wm\u001c\u0019\\d\u000e4p\u000bf\"V=!5ggV8\"\u000f!?_i\u001c";
      b[10] = "EmG\u000f\u001f E)N67\u00022Qzl:\u0016?^5\n\u00029@p^\nF0";
      b[11] = "!\u007f=]\u0006Z!;4d#\u007fS\u0000s\u001b\u0016\b\u007fks_\u001f";
      b[12] = "{\u0019\u001et2\\{]\u0017M\fz\u0017:lq/E~\u0004\u0007qkL";
      b[13] = "EIB\u0005?A\u0015\u0002\u0000\u0002AZ\u0015]\u000f\u0012\u0006J|\u0003\u0012\u00169\u0019\u001f\u0000\u0018\u001d,$G\u0001\u0012\u0013\u007f\u001e\u0001Y\u001bBA\u001d\f\t\b\u0001$MGK\u000f\u007f";
      b[14] = "Y\u001f-^tbY[$gï\tX\\d\u0000g9^\u0005f\u000e";
      b[15] = "e\\^\u0004FJe\u0018W=ƙ!d\u001f\u0017ZU\u0011bF\u0015T$";
      b[16] = "\faWDV\u001bO S\u0001-[0e\u0006YAI\n#^P\u0010w\u000bf^U\u0013MM>W\u0004-";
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
               var12 = b(576557788382295L, 0L);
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
               var23 = b(576557788382295L, 0L);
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
               var23 = b(576557788382295L, 0L);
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
         if (var8 != 'F' && var8 != 229 && var8 != 'f' && var8 != 236) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'O') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 203) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'F') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 229) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'f') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_894B1C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
