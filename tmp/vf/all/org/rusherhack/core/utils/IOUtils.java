package org.rusherhack.core.utils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.client.impl.render.C_B3684F;
import org.rusherhack.local.LocalAccess;

public final class IOUtils {
   public static final SimpleDateFormat LOG_DATE_FORMAT;
   private static final long a = C_D10D50.a(-8590785060790853601L, -6698943567511532L, MethodHandles.lookup().lookupClass()).a(254314617107673L);
   private static final Object[] b = new Object[43];
   private static final String[] c = new String[43];

   public static void writeToFile(File var0, InputStream var1) {
      long var2 = a ^ 22105574760307L;
      FileOutputStream var7 = new FileOutputStream(var0);

      try {
         long var10002 = -4981643349761517256L;
         a<"ð">(var7, var1.readAllBytes(), -4981588034534273527L, var2);
      } catch (Throwable var6) {
         try {
            long var10001 = -4982000264204621079L;
            var7.close();
         } catch (Throwable var5) {
            long var10003 = -4982042713915085225L;
            var6.addSuppressed(var5);
            throw var6;
         }

         throw var6;
      }

      long var8 = -4982000264204621079L;
      var7.close();
   }

   public static void writeStringToFile(File var0, String var1, boolean var2, boolean var3) {
      long var4 = a ^ 67771893201479L;
      long var10000 = 6910425940083168177L;
      int var6 = Timer.ƫ();
      File var13 = var0;
      if (var2) {
         long var10001 = 6910948354541385253L;
         var1 = var1 + System.lineSeparator();
      }

      FileWriter var18;
      File var10002;
      int var10003;
      label39: {
         try {
            var15 = new FileWriter;
            var18 = var15;
            var10002 = var13;
            if (!var3) {
               var10003 = 3 >> 1;
               int var24 = 3 >> 1;
               break label39;
            }
         } catch (Throwable var9) {
            long var17 = 6910284959182202803L;
            throw a(var9);
         }

         var10003 = 0;
         boolean var10005 = true;
      }

      var18./* $VF: Unable to resugar constructor */<init>(var10002, (boolean)var10003);
      FileWriter var11 = var15;

      try {
         long var23 = 6909870331756043271L;
         var11.write(var1);
         long var20 = 6910385611588469532L;
         var11.flush();
      } catch (Throwable var8) {
         label27: {
            try {
               long var19 = 6910649450771192900L;
               var11.close();
            } catch (Throwable var7) {
               var16 = var7;
               break label27;
            }

            var16 = var8;
            if (var6 == 0) {
               throw var8;
            }
         }

         Throwable var12 = var16;
         long var22 = 6910794749510437731L;
         var8.addSuppressed(var12);
         throw var8;
      }

      long var21 = 6910649450771192900L;
      var11.close();
   }

   public static String toString(InputStream var0, boolean var1) {
      long var2 = a ^ 107031595291637L;
      StringBuilder var5 = new StringBuilder();
      long var10000 = 8526615078573996547L;
      int var13 = Timer.ƫ();
      BufferedReader var7 = new BufferedReader(new InputStreamReader(var0));
      int var4 = var13;

      try {
         while (true) {
            long var16 = 8527891994058960065L;
            String var11;
            String var15 = var11 = var7.readLine();

            try {
               if (var15 == null) {
                  break;
               }

               long var22 = 8528458368745923159L;
               var5.append(var11);
               if (!var1) {
                  continue;
               }
            } catch (Throwable var9) {
               var16 = 8526474584095886849L;
               throw a(var9);
            }

            long var10002 = 8527238055358556261L;
            String var18 = C_B3684F.ȭ("\u0015");
            var10002 = 8528458368745923159L;
            var5.append(var18);
         }
      } catch (Throwable var10) {
         label26: {
            try {
               long var10001 = 8527921823510391146L;
               var7.close();
            } catch (Throwable var8) {
               var14 = var8;
               break label26;
            }

            var14 = var10;
            if (var4 == 0) {
               throw var10;
            }
         }

         Throwable var12 = var14;
         long var10003 = 8528216594111619793L;
         var10.addSuppressed(var12);
         throw var10;
      }

      long var19 = 8527921823510391146L;
      var7.close();
      var19 = 8526890801658573879L;
      return var5.toString();
   }

   public static boolean createFile(File var0) {
      long var1 = a ^ 80466023275721L;
      File var3 = var0;

      try {
         long var7 = 4136185120918765305L;
         File var10001 = var3.getParentFile();
         var7 = 4136931226347402462L;
         var10001.mkdirs();
         long var5 = 4136410774116266647L;
         return var3.createNewFile();
      } catch (IOException var4) {
         int var10000 = 5 >> 3;
         long var10002 = 4136907013959187471L;
         var4.printStackTrace();
         boolean var6 = true;
         return (boolean)var10000;
      }
   }

   public static String readStringFromFile(File var0, boolean var1) {
      long var2 = a ^ 257275964292L;
      int var10000 = a<"Ø">(5631186593944715890L, var2);
      FileInputStream var8 = new FileInputStream(var0);
      int var4 = var10000;

      try {
         var10 = a<"Ø">(var8, var1, 5630926966927591693L, var2);
      } catch (Throwable var7) {
         label19: {
            try {
               a<"ð">(var8, 5632014471050611632L, var2);
            } catch (Throwable var6) {
               var11 = var6;
               break label19;
            }

            var11 = var7;
            if (var4 == 0) {
               throw var7;
            }
         }

         Throwable var9 = var11;
         a<"ð">(var7, var9, 5632647079680367264L, var2);
         throw var7;
      }

      a<"ð">(var8, 5632014471050611632L, var2);
      return var10;
   }

   static {
      long var4 = a ^ 36128233493695L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var4 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)((int)(var4 << var2 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var3 = var1.doFinal("b\u0005U$AüáÌëÉ>\u0095¹¸\u0091\u0085\u008e$~\u0082qÞã\u009b".getBytes("ISO-8859-1"));
      String var6 = a(var3).intern();
      byte var10001 = -1;
      String var0 = var6;
      long var7 = -1072952569935644783L;
      LOG_DATE_FORMAT = new SimpleDateFormat(Pair.$(var0));
   }

   private static Throwable a(Throwable var0) {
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
               case 0 -> 35;
               case 1 -> 47;
               case 2 -> 8;
               case 3 -> 56;
               case 4 -> 13;
               case 5 -> 30;
               case 6 -> 7;
               case 7 -> 57;
               case 8 -> 2;
               case 9 -> 12;
               case 10 -> 0;
               case 11 -> 39;
               case 12 -> 41;
               case 13 -> 9;
               case 14 -> 45;
               case 15 -> 20;
               case 16 -> 32;
               case 17 -> 54;
               case 18 -> 15;
               case 19 -> 61;
               case 20 -> 36;
               case 21 -> 58;
               case 22 -> 17;
               case 23 -> 23;
               case 24 -> 62;
               case 25 -> 43;
               case 26 -> 31;
               case 27 -> 44;
               case 28 -> 5;
               case 29 -> 38;
               case 30 -> 53;
               case 31 -> 11;
               case 32 -> 4;
               case 33 -> 26;
               case 34 -> 21;
               case 35 -> 63;
               case 36 -> 6;
               case 37 -> 40;
               case 38 -> 60;
               case 39 -> 1;
               case 40 -> 16;
               case 41 -> 27;
               case 42 -> 19;
               case 43 -> 14;
               case 44 -> 49;
               case 45 -> 10;
               case 46 -> 33;
               case 47 -> 28;
               case 48 -> 34;
               case 49 -> 37;
               case 50 -> 42;
               case 51 -> 22;
               case 52 -> 46;
               case 53 -> 55;
               case 54 -> 3;
               case 55 -> 24;
               case 56 -> 50;
               case 57 -> 51;
               case 58 -> 25;
               case 59 -> 52;
               case 60 -> 18;
               case 61 -> 48;
               case 62 -> 29;
               default -> 59;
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
      b[0] = "98cM\"w%\"a\u00118c5!*\u0000?p3dq\u00179n%dM,\u0005v?&w";
      b[1] = "\u0016)xV\u001ez\u0013fGY@f\b\u001bzEUr\u0011";
      b[2] = boolean.class;
      c[2] = "java/lang/Boolean";
      b[3] = "Z\u001a\u0005U@\u000fQ\u0015\u0014\u001a=\u0017B\u0012\u001dS";
      b[4] = "W\u000eZ\u0010,CK\u0014XL6W[\u0017\u0013]1D]RHJ7ZKRiW3SJ";
      b[5] = int.class;
      c[5] = "java/lang/Integer";
      b[6] = "p3\\`*s{<M/Pwh=]`fs\u007f";
      b[7] = void.class;
      c[7] = "java/lang/Void";
      b[8] = "7\u00026D\b\u000e2M\u0006LJ\u0002\u0014\r0PR4)\u0011%DK";
      b[9] = "RFQ)OmW\tn\u0007$|[BW<\bkV";
      b[10] = "3py{^M6?Is\u001cA";
      b[11] = "r~\u001b{y=w1+s;1Om\u0004n2&";
      b[12] = "\u0003>\u000b._I\b1\u001aa\"\\\u001a+\u0018\"";
      b[13] = "~\u001dH$>\u000bb\u0007Jx$\u001fr\u0004\u0001i#\ftAZ~%\u0012bA\u007fk%\f";
      b[14] = "6X\"\u0004Lx3\u0017\u0012\f\u000et\u0013L \u0015\u0017e\u000fM&\u0000\u0003|";
      b[15] = "\u0014g";
      b[16] = "0\u0003";
      b[17] = "S\u0000n`j+O\u001al<p?_\u0019'-t7Y\u001c}`q3L\u001e'<}0X\u0017{`ɵ";
      b[18] = "\u0012/G\bQS\u0019 VG,K\n'_\u000e=J\u0011\"U\f\r";
      b[19] = "zx7\u0005=^\u007f7\u0003\u0011uQuk$\u0000ARq}$\u0016";
      b[20] = "^_\u0005e>CUP\u0014*_M^[\u0010p";
      b[21] = "0RJb.8>]Td_v\u0001\r_`n+9]\u0004a1Z;S\u0004n.bk\b\u00051_";
      b[22] = "'=\u0018b\u001ea~4\u0006\u007fz&ml\u0019rzcs2TnB3(3\u000b\u001fG8ep\u001fe\u001f4(de";
      b[23] = "V?3.~;A1 0\u001aȡ=:=o+u\u0005jfnt\u0004\u0007dfak<W?g>\u001a";
      b[24] = "5sN\u0010d.;bE\u000f\n(qsQ\u000bQ,byT+p9`\u007f7Jk\"vhM\u0012gob\u0012";
      b[25] = ";'Y\u007fe\u0017d\u007f\u0018=U\u001eg*Gy.{= I?k\u0004j-Z<U";
      b[26] = "h.6\u001c\u0012$:=6[b>d\f8_\u0003$lW~A]sro.\u001a\\,\u0003";
      b[27] = "=!X~\u001d?d(Fcyliv^ny:lcXy\u0003b`.L\u0003";
      b[28] = "YzR\"9Y\fz\u001aH,'\\~M+,Y\u0011.\u0014:E\u001b\u0001yH!;VQ YH";
      b[29] = "S\u007f\u0018K\u0016u\u0006\u007fP!\u0016l1f\u001b@\fdja^JUmU+\u0007Dj2\fu]\u001f\u0015e\u0001f^!PoU+\u0010\u0019\u00004Tta";
      b[30] = "MMSuvu\u001bZ\u0012>\u001cǧv\u001c\u0015|'4\u0007]_ `D";
      b[31] = "9\t\u0010nMU`\u0000\u000es)\u0003mD\u0016s)PhK\u0010iS\bd\u0006\u0004\u0013";
      b[32] = "i?Xhg\u0015;,X/\u0017\u001az>G7{s8\"\u0015`fKhy\u0014?\u0017\u0018{4\u0013!qJh4TQ";
      b[33] = "VM\thb_\t\u0015H*RX\u0013A\u001fh?u\u0004S8u6^i\u0015\u0010{n\r\u0016B\u001dhm3";
      b[34] = "\u007ftW`\u000e\u001do7@80\\l*Mj0ImrZuP[ruT\u0007\rBd6K}UN)\"1";
      b[35] = ",C|;_`f\u001ar\u0004C2>\u0010^`]\u0015&\u0000z\u007f95,E|vY'3Br\u0004";
      b[36] = "\u0000\u001f\u0014\u0010.\u0002\u0010\\\u0003H\u0010W\rG\t\u001a\u0010\u0001\bR\u000f\rjY\u0004\u001f\u001bw";
      b[37] = "L\u0002scd(\u0001R*r\r?\u001c\u000fN}u.\n\u000en{`:p_tfn?\u000e\u0012$?\u007fVM\u0002g}w,\u0015\u000e*i\r";
      b[38] = "^\u001cn!k>\u0001D/c[=\f\u0001I4!?\u0007\u0001_<??aBp\"'b\r\u001d(ceR";
      b[39] = "7N2nY^>[>j3@fX1\u000f^\\nD5(T^\u0007\u00048k\u0002U?Tcj]$";
      b[40] = "\nZE\u0006Zq\r\u0006Q\u0002${\u000bUV<Eg\u000b<\u0000\u001c\u001b0\u0017\u0004PG\u001aof";
      b[41] = "\u0018\u0014FKQZ\u001fHRO/A\u0010\u0015BX/\u0017\u0015\u0000DOUO\u0019MP5";
      b[42] = "+A\u000e|kh.\u0012\u0002c\roq\u001b\u0015a\r9t\u000e\u0013vwaxC\u0007\f";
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
               var12 = b(1441938457715944L, 0L);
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
               var23 = b(1441938457715944L, 0L);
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
               var23 = b(1441938457715944L, 0L);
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
         if (var8 != 213 && var8 != 218 && var8 != 221 && var8 != 'T') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 240) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 216) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 213) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 218) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 221) {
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
         throw new RuntimeException("org/rusherhack/core/utils/IOUtils" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
