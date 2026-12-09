package org.rusherhack.client.api.system;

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
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.local.LocalAccess;

public enum Colors$ColorMode {
   STATIC,
   DISTANCE;

   private static boolean Զ;
   private static final long a = C_D10D50.a(-2156740623744114148L, -6011846057393106098L, MethodHandles.lookup().lookupClass()).a(214834793770899L);
   private static final Object[] b = new Object[20];
   private static final String[] c = new String[20];

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 68001100209840L;
      a();
      long var10000 = -612995183721583367L;
      if (S()) {
         long var10001 = -612950874124818813L;
         В(true);
      }

      Cipher var1;
      Cipher var12 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)((int)(var9 << var2 * 8 >>> 56));
      }

      var12.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[2];
      int var6 = 0;
      String var5 = "þë\u008aË?\u0007Çx\u0010®eÒ±Ã=âÞ\u0092é©ß[\u0086ÎT";
      int var7 = "þë\u008aË?\u0007Çx\u0010®eÒ±Ã=âÞ\u0092é©ß[\u0086ÎT".length();
      char var4 = '\b';
      int var3 = -1;

      while (true) {
         byte[] var8 = var1.doFinal(var5.substring(++var3, var3 + var4).getBytes("ISO-8859-1"));
         String var16 = a(var8).intern();
         byte var14 = -1;
         var0[var6++] = var16;
         if ((var3 += var4) >= var7) {
            String var18 = var0[0];
            long var22 = -612772554709758016L;
            String var19 = CommandProcessingSink.$(var18);
            int var23 = 5 >> 3;
            int var10005 = 1;
            STATIC = new Colors$ColorMode();
            String var20 = var0[1];
            long var24 = -614185018065594039L;
            String var21 = Notification.$(var20);
            var10005 = 5 >> 2;
            DISTANCE = new Colors$ColorMode();
            var10000 = -614555985942970147L;
            return;
         }

         var4 = var5.charAt(var3);
      }
   }

   public static void В(boolean var0) {
      Զ = var0;
   }

   public static boolean S() {
      return Զ;
   }

   public static boolean ɻ() {
      boolean var0 = S();

      try {
         return !var0;
      } catch (class_151 var1) {
         throw a(var1);
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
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
               case 0 -> 46;
               case 1 -> 8;
               case 2 -> 29;
               case 3 -> 57;
               case 4 -> 31;
               case 5 -> 26;
               case 6 -> 51;
               case 7 -> 43;
               case 8 -> 6;
               case 9 -> 22;
               case 10 -> 32;
               case 11 -> 13;
               case 12 -> 9;
               case 13 -> 24;
               case 14 -> 50;
               case 15 -> 30;
               case 16 -> 1;
               case 17 -> 18;
               case 18 -> 34;
               case 19 -> 7;
               case 20 -> 17;
               case 21 -> 5;
               case 22 -> 12;
               case 23 -> 16;
               case 24 -> 52;
               case 25 -> 58;
               case 26 -> 59;
               case 27 -> 56;
               case 28 -> 23;
               case 29 -> 61;
               case 30 -> 0;
               case 31 -> 55;
               case 32 -> 36;
               case 33 -> 38;
               case 34 -> 4;
               case 35 -> 39;
               case 36 -> 20;
               case 37 -> 48;
               case 38 -> 40;
               case 39 -> 3;
               case 40 -> 47;
               case 41 -> 49;
               case 42 -> 41;
               case 43 -> 35;
               case 44 -> 60;
               case 45 -> 21;
               case 46 -> 62;
               case 47 -> 37;
               case 48 -> 28;
               case 49 -> 44;
               case 50 -> 10;
               case 51 -> 25;
               case 52 -> 42;
               case 53 -> 2;
               case 54 -> 27;
               case 55 -> 14;
               case 56 -> 15;
               case 57 -> 63;
               case 58 -> 33;
               case 59 -> 19;
               case 60 -> 45;
               case 61 -> 54;
               case 62 -> 53;
               default -> 11;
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
      b[0] = "\u001d\u0004.\u000fOk\u0001\u001e,SU\u007f\u0011\u001dgBQw\u0017\u0018=\u000f\\n\u001bX:XNj\u0017\u001bgbRr\u001d\u0004:\u0005~q\u001e\u0019;lRz\u0017";
      b[1] = "QS$T7Dxj8N5\u0018b~(M~\tfv.H$Dko\"\b#\u0013yk.K~)es$T#NIp'I\"'e{.\u001d";
      b[2] = "-\u001d\u000e<{\r&\u0012\u001fs\u0010\u000f2\u0011";
      b[3] = " \u0011\u0012- B+\u001e\u0003bMB+\u0003\u0017";
      b[4] = "EcU}eeNlD2\u0018}]kM{";
      b[5] = boolean.class;
      c[5] = "java/lang/Boolean";
      b[6] = void.class;
      c[6] = "java/lang/Void";
      b[7] = "J'J\\d,c\u001eVFfpy\nFE-a}\u0002@@w,p\u001bL\u0000p{b\u001f@C-A~\u0007J\\p&R\u0004IAqO~\u000f@\u0015";
      b[8] = "\u000byF\n0\u0003\u0017cDV*\u0017\u0007`\u000fG-\u0004\u0001%OK6\u001f\u0002bBE6\u001f\u000be\u000fP;\u0006\u0001%oK6\u001f\u0002bBE6\u001f\u000be";
      b[9] = ":W}mp1&M\u007f1j%6N4 m60\u000by,o)4K~mr6:F\u007f0q-;B4\u0000m)8Dt'R6:F\u007f0q-;BI*l/";
      b[10] = "&y| \u001cG-vmo}I&}i5";
      b[11] = ":W\u000b|UP&\u0001]\u0006ã`jZ\b:^^:T\u0010~8";
      b[12] = "\\bq1j*@4'KÞ\u001a\forwa$\\aj3";
      b[13] = "3\rH\u0007F%t\u0004\u0003E?$c\tEPx4\nW\bEF`w\u0012ASUZ1\u0006GEQ+hP@Q?cj\u001d\u0002D@$cV@=";
      b[14] = "+.=\u0005wos\";\u0001O:\u0016ih\u00067xg0>\u0001#\u0016-9|\u0001!gto{\u0015O";
      b[15] = "t`/{ysh6y\u0001O\u001fP\u0000\bJ\u0014.%:3l$2sl";
      b[16] = "\u0007C)Yab\u001b\u0015\u007f#ЖRQ\u0002/Ir>\u0016\u001auI\fn\u0006\u0010~J`0\u000b\u001eu#";
      b[17] = "mx\u0019^R;q.O$d\u000b;9\u001fNAg|!EN?";
      b[18] = "\u0015P\u0000_P\u0007O\t\u000fG=Z+\f\u0002JE\u0018ZUTMQv\u0010\\\u0016MS\u0007I\n\u0011Y=";
      b[19] = "} P8\u001d`av\u0006B<\u0011K@\u007f\u0004;\u001d\u0010q\n$\n= m\\r";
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
               var12 = b(734078736952659L, 0L);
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
               var23 = b(734078736952659L, 0L);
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
               var23 = b(734078736952659L, 0L);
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
         if (var8 != 'm' && var8 != 250 && var8 != 'v' && var8 != 241) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 249) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 227) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'm') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 250) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'v') {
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
         throw new RuntimeException("org/rusherhack/client/api/system/Colors$ColorMode" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
