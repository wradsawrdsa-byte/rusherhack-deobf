package org.rusherhack.client.impl;

import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.core.notification.type.Notification;

public enum ώ {
   HORIZONTAL,
   VERTICAL;

   private static String[] Д;

   ώ() {
      int var3 = var2;
      ώ var4 = this;
      this(var1, var3);
   }

   private static ώ[] ǽ() {
      int var10002 = 1;
      ώ[] var10000 = new ώ[2];
      var10002 = true;
      var10002 = 3 & 4;
      int var10004 = 1;
      var10000[var10002] = HORIZONTAL;
      var10004 = 3 & 5;
      var10000[3 & 5] = VERTICAL;
      return var10000;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      if (ĥ() != null) {
         Ϗ(new String[3]);
      }

      String var10002 = PlayerMessage.$(" \u000e:\b2\u000e&\u0015)\r");
      int var10003 = 2 & 5;
      int var10005 = 1;
      HORIZONTAL = new ώ();
      var10002 = Notification.$("\u000ef\nw\u0011`\u0019o");
      var10005 = 5 >> 2;
      VERTICAL = new ώ();
   }

   public static void Ϗ(String[] var0) {
      Д = var0;
   }

   public static String[] ĥ() {
      return Д;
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
