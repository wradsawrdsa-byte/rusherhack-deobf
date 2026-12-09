package org.rusherhack.core.event.stage;

import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.impl.render.RenderImpl3;
import org.rusherhack.core.notification.type.Notification;

public enum Stage {
   ON,
   POST,
   ALL,
   PRE,
   DEFAULT;

   private final int Game$6;
   private static final long a = 33960401919064L;

   public int getId() {
      return this.Game$6;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var20 = a ^ 110600795381030L;
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var20 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[2];
      int var4 = 0;
      String var5 = "8ðZ}Ô²Bô\u0092\u001c\u0017ÈQ\u0093Í\b";
      int var6 = "8ðZ}Ô²Bô\u0092\u001c\u0017ÈQ\u0093Í\b".length();
      int var3 = 0;

      do {
         int var10001 = var3;
         var3 += 8;
         int var7 = (int)var5.substring(var10001, var3).getBytes("ISO-8859-1");
         var10001 = var4++;
         long var8 = (((Object[])var7)[0] & 255L) << 56 | (((Object[])var7)[1] & 255L) << 48 | (((Object[])var7)[2] & 255L) << 40 | (((Object[])var7)[3] & 255L) << 32 | (((Object[])var7)[4] & 255L) << 24 | (((Object[])var7)[5] & 255L) << 16 | (((Object[])var7)[6] & 255L) << 8 | ((Object[])var7)[7] & 255L;
         int var10 = (int)var1.doFinal(new byte[]{(byte)(var8 >>> 56), (byte)(var8 >>> 48), (byte)(var8 >>> 40), (byte)(var8 >>> 32), (byte)(var8 >>> 24), (byte)(var8 >>> 16), (byte)(var8 >>> 8), (byte)var8});
         long var10004 = (((Object[])var10)[0] & 255L) << 56 | (((Object[])var10)[1] & 255L) << 48 | (((Object[])var10)[2] & 255L) << 40 | (((Object[])var10)[3] & 255L) << 32 | (((Object[])var10)[4] & 255L) << 24 | (((Object[])var10)[5] & 255L) << 16 | (((Object[])var10)[6] & 255L) << 8 | ((Object[])var10)[7] & 255L;
         int var28 = -1;
         var0[var10001] = var10004;
      } while (var3 < var6);

      String var23 = Notification.$("s\nf");
      int var29 = 3 & 4;
      boolean var10005 = true;
      int var10006 = 1;
      PRE = new Stage(-1);
      String var24 = RenderImpl3.Ǥ("\u0017{");
      int var30 = 1;
      ON = new Stage(3 ^ 3);
      String var25 = Notification.$("\bl\u000bw");
      var10005 = true;
      var10006 = 4 ^ 5;
      POST = new Stage(4 ^ 5);
      String var26 = RenderImpl3.Ǥ("t\u0014y");
      var10005 = true;
      var30 = (int)var0[1];
      boolean var37 = true;
      ALL = new Stage(var30);
      String var27 = Notification.$("g\u001de\u0019v\u0014w");
      var10005 = true;
      var30 = (int)var0[0];
      var37 = true;
      DEFAULT = new Stage(var30);
   }

   private static Stage[] Module_AF9E7C() {
      int var10002 = 1;
      Stage[] var10000 = new Stage[5];
      var10002 = true;
      var10002 = 3 >> 2;
      int var10004 = 1;
      var10000[var10002] = PRE;
      var10004 = 5 >> 2;
      var10000[5 >> 2] = ON;
      boolean var3 = true;
      var10000[2] = POST;
      var3 = true;
      var10000[3] = ALL;
      var3 = true;
      var10000[4] = DEFAULT;
      return var10000;
   }

   Stage(int var3) {
      int var4 = var3;
      Stage var5 = this;
      this(var1, var2);
      var5.Game$6 = var4;
   }

   public static Stage getStage(int var0) {
      switch (var0) {
         case -1:
            return PRE;
         case 0:
            return ON;
         case 1:
            return POST;
         default:
            return null;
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
