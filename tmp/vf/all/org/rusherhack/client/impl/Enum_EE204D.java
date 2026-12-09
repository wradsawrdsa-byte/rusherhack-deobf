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
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public enum Enum_EE204D {
   WHITELIST,
   ALL,
   BLACKLIST;

   // $VF: synthetic field
   private static final Enum_EE204D[] Հ;
   private static final long a = C_D10D50.a(8260051108861361286L, 7223242174291754893L, MethodHandles.lookup().lookupClass()).a(235513662988758L);
   private static final Object[] b = new Object[17];
   private static final String[] c = new String[17];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 94488159929889L;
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
      String var5 = "\u0093/¨Ä\u0099K\r\u0086W\u0087ªúo$dî\b-yO}KeT\u0019\u0010#ÇriR¥çÅð@\u001dè\u008aéã\n";
      int var7 = "\u0093/¨Ä\u0099K\r\u0086W\u0087ªúo$dî\b-yO}KeT\u0019\u0010#ÇriR¥çÅð@\u001dè\u008aéã\n".length();
      char var4 = 16;
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var10001 = -1;
         var0[var6++] = var14;
         if ((var3 += var4) >= var7) {
            String var16 = var0[0];
            long var22 = -6433442195976393173L;
            String var17 = CommandProcessingSink.$(var16);
            int var23 = 3 >> 2;
            int var10005 = 1;
            BLACKLIST = new Enum_EE204D();
            String var18 = var0[2];
            long var24 = -6435633754147144460L;
            String var19 = Timer.$(var18);
            var10005 = 2 ^ 3;
            WHITELIST = new Enum_EE204D();
            String var20 = var0[1];
            long var25 = -6433442195976393173L;
            String var21 = CommandProcessingSink.$(var20);
            boolean var27 = true;
            ALL = new Enum_EE204D();
            long var12 = -6433830004712507000L;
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
               case 0 -> 39;
               case 1 -> 22;
               case 2 -> 59;
               case 3 -> 17;
               case 4 -> 14;
               case 5 -> 42;
               case 6 -> 52;
               case 7 -> 4;
               case 8 -> 58;
               case 9 -> 27;
               case 10 -> 6;
               case 11 -> 12;
               case 12 -> 62;
               case 13 -> 30;
               case 14 -> 53;
               case 15 -> 31;
               case 16 -> 20;
               case 17 -> 33;
               case 18 -> 19;
               case 19 -> 55;
               case 20 -> 21;
               case 21 -> 40;
               case 22 -> 45;
               case 23 -> 15;
               case 24 -> 49;
               case 25 -> 8;
               case 26 -> 2;
               case 27 -> 63;
               case 28 -> 7;
               case 29 -> 25;
               case 30 -> 60;
               case 31 -> 57;
               case 32 -> 10;
               case 33 -> 23;
               case 34 -> 48;
               case 35 -> 35;
               case 36 -> 43;
               case 37 -> 5;
               case 38 -> 16;
               case 39 -> 18;
               case 40 -> 51;
               case 41 -> 61;
               case 42 -> 9;
               case 43 -> 28;
               case 44 -> 38;
               case 45 -> 36;
               case 46 -> 41;
               case 47 -> 3;
               case 48 -> 13;
               case 49 -> 54;
               case 50 -> 11;
               case 51 -> 26;
               case 52 -> 56;
               case 53 -> 34;
               case 54 -> 44;
               case 55 -> 0;
               case 56 -> 50;
               case 57 -> 1;
               case 58 -> 32;
               case 59 -> 29;
               case 60 -> 46;
               case 61 -> 37;
               case 62 -> 24;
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
      b[0] = "\u007f@&v\u0000PcZ$*\u001aDsYo;\u001eLu\\5v\u001bH`^oǁ";
      b[1] = ":tZ|\u0013k\u0013MFf\u00117\tYVeZ&\rQP`\u0000k\bUEbZǜZ";
      b[2] = "H\u0016WZ7TT\fU\u0006-@D\u000f\u001e\u0017*SBJS\u001b(LF\nTZ5SH\u0007U\u00076HI\u0003\u001e7*LJ\u0005^\u0010\u0015SH\u0007U\u00076HI\u0003c\u001d+J";
      b[3] = "R*x d{Y%io\u0019cJ\"`&";
      b[4] = "\b-$3c\u0011\u00147&oy\u0005\u00044m~~\u0016\u0002q6ix\b\u0014q\u0017t|\u0001\u0015";
      b[5] = "\u001cllE5%5Up_7y/A`\\|h+IfY&%.Ms[|ƒ|";
      b[6] = "):\u001e\u0002W'\"5\u000fM<%66";
      b[7] = "Y\u001cw)H\\R\u0013ff%\\R\u000er";
      b[8] = "\u0000/tV\u0018|\u000b e\u0019yr\u0000+aC";
      b[9] = "?\u000f9_\u0013\u001ee\u0006\tĉwN=\u0011sMG\u001b1\u001f74";
      b[10] = "\u0014Iu\n\bQN@E>,{/j\u0001 7fs@+Q\u0007^\u0018\u001a\"";
      b[11] = "?~5\u0003ypg 7\b\u0000dj|:^Gt\u0003%*Sqqsw(M:\u001a9q)Rp$`r&U\u0000&ejwJj~;h|3";
      b[12] = "\\D=\u0010C`\u0006M\r2cO;McKLoP\u0017j";
      b[13] = "Gelb\u0000n\u001dl\\Ձd>E{&pTkIub";
      b[14] = "!zj=d\u0019{sZ\u001cD;\rW\u001e\u0017[.Fs4fk\u0016-)=";
      b[15] = "k\u0017~F\r=)\u0016}W\u007f!R@wS\u001e}l\u0019t\\\u0019\rh\u0013p\\\u000f31\u0010\u007f[\u007f";
      b[16] = "GvAKdwBvZ\u001c\u00022}6Y\u001ccnCoZ\u0013d\u001eGe^\u0013r \u001efQ\u0014\u0002";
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
               var12 = b(585659686875194L, 0L);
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
               var23 = b(585659686875194L, 0L);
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
               var23 = b(585659686875194L, 0L);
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
         if (var8 != 250 && var8 != 207 && var8 != 'c' && var8 != 'i') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'l') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'A') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 250) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 207) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'c') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Enum_EE204D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
