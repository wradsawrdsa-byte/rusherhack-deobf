package org.rusherhack.client;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.spec.KeySpec;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESedeKeySpec;
import org.apache.commons.codec.binary.Base64;
import org.rusherhack.client.impl.RusherhackImpl25;

public final class RusherhackImpl45 {
   private static Cipher Ӟ;
   private static KeySpec C_04B3;
   public static final String C_04A7;
   private static final String ď;
   private static final String À;
   private static byte[] CommandImpl9;
   private static final String C_03B8;
   private static SecretKey Rusherhack$284;
   private static SecretKeyFactory RusherhackImpl35;
   private static final Map d = new HashMap(13);

   public static String Ӌ(String var0) {
      MessageDigest.getInstance(RusherhackImpl25.C_0121("T\u001dFx6"));
      String.getBytes(StandardCharsets.ISO_8859_1);
      Object var10004 = 3 ^ 3;
      boolean var10006 = true;
      int var7 = String.length();
      String var8 = var0;
      MessageDigest.update((byte[])var10004, (int)var8, var7);
      return Module_D18B59(MessageDigest.digest());
   }

   static {
      try {
         String var10000 = "ThisIstesttaThisIstestta";
         CommandImpl9 = String.getBytes("UTF8");
         C_04B3 = new DESedeKeySpec(CommandImpl9);
         RusherhackImpl35 = SecretKeyFactory.getInstance("DESede");
         Ӟ = Cipher.getInstance("DESede");
         Rusherhack$284 = SecretKeyFactory.generateSecret(C_04B3);
      } catch (Throwable var23) {
      }
   }

   public static String Module_D18B59(byte[] var0) {
      int var4 = (int)var0;
      int var10000 = GlobalsImpl11.Վ();
      StringBuilder var9 = new StringBuilder();
      int var3 = var10000;
      int var8 = var4;
      int var7 = ((Object[])var4).length;
      StringBuilder var12 = 2 & 5;
      int var10002 = 1;
      StringBuilder var6 = var12;

      label26:
      while (var12 < var7) {
         Object var5;
         var10000 = (int)(var5 = ((Object[])var8)[var6]);
         boolean var10003 = true;
         var10000 >>>= 2;
         var10003 = true;
         int var11 = var10000 & 15;
         var10000 = 3 >> 2;
         var10002 = true;
         int var10 = var10000;

         while (true) {
            var10003 = true;
            StringBuilder var10001;
            if (var11 <= 9) {
               var12 = (StringBuilder)var5;
               var10001 = var9;
               boolean var10004 = true;
               StringBuilder.append((char)(48 + var11));
            } else {
               var12 = var9;
               var10003 = true;
               boolean var10005 = true;
               StringBuilder.append((char)(97 + (var11 - 10)));
               var10001 = (StringBuilder)var5;
            }

            while (true) {
               int var22 = 1;
               var11 = var10001 & 15;
               int var16 = var10;
               var10002 = 5 >> 2;
               var22 = 5 >> 2;
               var10++;
               if (var16 < var10002) {
                  break;
               }

               var10001 = ++var6;
               if (var3 == 0) {
                  continue label26;
               }
            }
         }
      }

      return StringBuilder.toString();
   }

   public static String Y(String var0) {
      String var3 = var0;
      var0 = null;

      try {
         boolean var10003 = true;
         Cipher.init(2, Rusherhack$284);
         byte[] var4 = Base64.decodeBase64(var3);
         byte[] var5 = Cipher.doFinal(var4);
         return new String(var5);
      } catch (Exception var6) {
         return var0;
      }
   }

   public static String CommandImpl8(String var0) {
      var0 = null;

      try {
         int var10003 = 3 >> 1;
         Cipher.init(3 >> 1, Rusherhack$284);
         byte[] var4 = String.getBytes("UTF8");
         byte[] var5 = Cipher.doFinal(var4);
         return new String(Base64.encodeBase64(var5));
      } catch (Exception var6) {
         return var0;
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
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
