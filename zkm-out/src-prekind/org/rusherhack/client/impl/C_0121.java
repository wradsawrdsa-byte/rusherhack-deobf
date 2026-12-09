package org.rusherhack.client.impl;

import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.notification.type.Notification;

public enum C_0121 {
   GRIM,
   LEGIT,
   ANTI,
   TP,
   PACKET,
   NEW_GRIM;

   private static final long a = 90512973244264L;
   private static final long b;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var14 = a ^ 124843066038981L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 2073303342643465672L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var16 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      b = var16;
      String var17 = Notification.$("\bb\u001bh\u001dw");
      int var23 = 3 ^ 3;
      int var10005 = 1;
      PACKET = new C_0121();
      String var18 = Animation.$("%O+P");
      var10005 = 3 & 5;
      GRIM = new C_0121();
      String var19 = Notification.$("\u0016f\u000f|\u001fq\u0011n");
      boolean var25 = true;
      NEW_GRIM = new C_0121();
      String var20 = Animation.$("#S6T");
      var25 = true;
      ANTI = new C_0121();
      String var21 = Notification.$("\fs");
      var25 = true;
      TP = new C_0121();
      String var22 = Animation.$("Q'Z+I");
      var25 = true;
      LEGIT = new C_0121();
   }

   private static C_0121[] Module_DC0F83() {
      int var10000 = (int)b;
      int var10002 = 1;
      C_0121[] var0 = new C_0121[var10000];
      var10002 = true;
      var10002 = 2 & 5;
      int var10004 = 1;
      var0[var10002] = PACKET;
      var10004 = 5 >> 2;
      var0[5 >> 2] = GRIM;
      boolean var4 = true;
      var0[2] = NEW_GRIM;
      var4 = true;
      var0[3] = ANTI;
      var4 = true;
      var0[4] = TP;
      var4 = true;
      var0[5] = LEGIT;
      return var0;
   }

   C_0121() {
      int var3 = var2;
      C_0121 var4 = this;
      this(var1, var3);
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
