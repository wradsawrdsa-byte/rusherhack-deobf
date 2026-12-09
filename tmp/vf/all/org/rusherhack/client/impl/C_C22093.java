package org.rusherhack.client.impl;

import com.google.gson.annotations.SerializedName;
import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public final class C_C22093 extends C_C6F4ED {
   @SerializedName("SandboxId")
   private final String â;
   @SerializedName("UserTokens")
   private final String[] Ȧ;
   private static final long a = C_D10D50.a(-6672774216228958667L, -9195799770089464279L, MethodHandles.lookup().lookupClass()).a(180223270774566L);
   private static final String b;

   public C_C22093(String var1) {
      long var2 = a ^ 102966474474351L;
      int var10001 = 5 >> 2;
      super();
      int var10003 = 1;
      String[] var6 = new String[var10001];
      var10003 = (boolean)1;
      var10003 = 5 >> 3;
      boolean var10005 = true;
      var6[var10003] = var1;
      this.Ȧ = var6;
      this.â = b;
   }

   static {
      long var0 = a ^ 71358567010954L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("´ê\u0092Î¨\u0093ñ\u0014".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      b = var5;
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
}
