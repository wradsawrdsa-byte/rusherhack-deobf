package org.rusherhack.core.notification;

import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.core.setting.Setting;

public enum NotificationType {
   WARNING,
   DEBUG,
   INFO,
   HINT,
   ERROR;

   private final int Œ;
   private final long Ǿ;
   private static String[] Ǳ;
   private static final long a = 119730130963583L;

   public long getLifeSpan() {
      return this.Ǿ;
   }

   private static NotificationType[] ListItemContent$8() {
      int var10002 = 1;
      NotificationType[] var10000 = new NotificationType[5];
      var10002 = true;
      var10002 = 3 ^ 3;
      int var10004 = 1;
      var10000[var10002] = INFO;
      var10004 = 3 & 5;
      var10000[3 & 5] = WARNING;
      boolean var3 = true;
      var10000[2] = ERROR;
      var3 = true;
      var10000[3] = HINT;
      var3 = true;
      var10000[4] = DEBUG;
      return var10000;
   }

   NotificationType(int var3, long var4) {
      int var6 = var3;
      NotificationType var7 = this;
      this(var1, var2);
      var7.Œ = var6;
      var7.Ǿ = var4;
   }

   public static NotificationType fromTypeID(int var0) {
      int var6 = var0;
      String[] var10000 = Ɓ();
      NotificationType[] var4;
      int var5 = (var4 = values()).length;
      String[] var3 = var10000;
      NotificationType var9 = 3 & 4;
      boolean var10002 = true;
      NotificationType var8 = var9;

      while (var9 < var5) {
         NotificationType var7;
         var9 = var7 = var4[var8];
         int var10001 = getTypeID();
         if (var3 != null) {
            if (var10001 == var6) {
               return var7;
            }

            var8++;
         }
      }

      if (var3 == null) {
         Setting.Ǭ(!Setting.ResizeableWindowImpl3());
      }

      return null;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      _clinit_done: {
      long var27 = a ^ 137743946473540L;
      if (Ɓ() == null) {
         Լ(new String[5]);
      }

      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var27 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var27 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var15 = 5206615329504714869L;
      int var17 = (int)var13.doFinal(new byte[]{(byte)(var15 >>> 56), (byte)(var15 >>> 48), (byte)(var15 >>> 40), (byte)(var15 >>> 32), (byte)(var15 >>> 24), (byte)(var15 >>> 16), (byte)(var15 >>> 8), (byte)var15});
      long var35 = (((Object[])var17)[0] & 255L) << 56 | (((Object[])var17)[1] & 255L) << 48 | (((Object[])var17)[2] & 255L) << 40 | (((Object[])var17)[3] & 255L) << 32 | (((Object[])var17)[4] & 255L) << 24 | (((Object[])var17)[5] & 255L) << 16 | (((Object[])var17)[6] & 255L) << 8 | ((Object[])var17)[7] & 255L;
      int var10001 = -1;
      long var11 = var35;
      Cipher var1;
      var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var27 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)(var27 << var2 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var0 = new long[4];
      int var4 = 0;
      String var5 = "y*}Rusherhack$68\u007f>,Ùy*}Rusherhack$68\u007f>,Rusherhack$68";
      int var6 = "y*}Rusherhack$68\u007f>,Ùy*}Rusherhack$68\u007f>,Rusherhack$68".length();
      int var3 = 0;

      label34:
      while (true) {
         var10001 = var3;
         var3 += 8;
         int var7 = (int)var5.substring(var10001, var3).getBytes("ISO-8859-1");
         long[] var31 = var0;
         var10001 = var4++;
         long var37 = (((Object[])var7)[0] & 255L) << 56 | (((Object[])var7)[1] & 255L) << 48 | (((Object[])var7)[2] & 255L) << 40 | (((Object[])var7)[3] & 255L) << 32 | (((Object[])var7)[4] & 255L) << 24 | (((Object[])var7)[5] & 255L) << 16 | (((Object[])var7)[6] & 255L) << 8 | ((Object[])var7)[7] & 255L;
         int var45 = -1;

         while (true) {
            long var8 = var37;
            int var10 = (int)var1.doFinal(new byte[]{(byte)(var8 >>> 56), (byte)(var8 >>> 48), (byte)(var8 >>> 40), (byte)(var8 >>> 32), (byte)(var8 >>> 24), (byte)(var8 >>> 16), (byte)(var8 >>> 8), (byte)var8});
            long var48 = (((Object[])var10)[0] & 255L) << 56 | (((Object[])var10)[1] & 255L) << 48 | (((Object[])var10)[2] & 255L) << 40 | (((Object[])var10)[3] & 255L) << 32 | (((Object[])var10)[4] & 255L) << 24 | (((Object[])var10)[5] & 255L) << 16 | (((Object[])var10)[6] & 255L) << 8 | ((Object[])var10)[7] & 255L;
            switch (var45) {
               case 0:
                  var31[var10001] = var48;
                  if (var3 >= var6) {
                     String var39 = ItemUtils.$("\u007f<p=");
                     int var47 = 3 & 4;
                     boolean var10005 = true;
                     int var10006 = 4 ^ 5;
                     INFO = new NotificationType(4 ^ 5, var0[0]);
                     String var40 = PlayerInput.$("j4o;t;z");
                     boolean var49 = true;
                     WARNING = new NotificationType(2, var0[2]);
                     String var41 = ItemUtils.$("7d y ");
                     var10005 = true;
                     boolean var54 = true;
                     ERROR = new NotificationType(3, var0[3]);
                     String var42 = PlayerInput.$("=t;i");
                     var10005 = true;
                     var54 = true;
                     HINT = new NotificationType(4, var0[1]);
                     String var43 = ItemUtils.$("6s0c5");
                     var10005 = true;
                     int var50 = (int)var11;
                     var54 = true;
                     DEBUG = new NotificationType(var50, var0[1]);
                     break _clinit_done;
                  }
                  break;
               default:
                  var31[var10001] = var48;
                  if (var3 < var6) {
                     continue label34;
                  }

                  var5 = "Û¢\u0089\u000b\u000b5n\u001d\u0010ÉÚ»L³\u009b3";
                  var6 = "Û¢\u0089\u000b\u000b5n\u001d\u0010ÉÚ»L³\u009b3".length();
                  var3 = 0;
            }

            var10001 = var3;
            var3 += 8;
            var7 = (int)var5.substring(var10001, var3).getBytes("ISO-8859-1");
            var31 = var0;
            var10001 = var4++;
            var37 = (((Object[])var7)[0] & 255L) << 56 | (((Object[])var7)[1] & 255L) << 48 | (((Object[])var7)[2] & 255L) << 40 | (((Object[])var7)[3] & 255L) << 32 | (((Object[])var7)[4] & 255L) << 24 | (((Object[])var7)[5] & 255L) << 16 | (((Object[])var7)[6] & 255L) << 8 | ((Object[])var7)[7] & 255L;
            var45 = 0;
         }
      }
      }
   }

   public int getTypeID() {
      return this.Œ;
   }

   public static void Լ(String[] var0) {
      Ǳ = var0;
   }

   public static String[] Ɓ() {
      return Ǳ;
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
