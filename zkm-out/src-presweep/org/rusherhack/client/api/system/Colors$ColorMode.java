package org.rusherhack.client.api.system;

import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.notification.type.Notification;

public enum Colors$ColorMode {
   STATIC,
   DISTANCE;

   private static boolean Զ;

   Colors$ColorMode() {
      int var3 = var2;
      Colors$ColorMode var4 = this;
      this(var1, var3);
   }

   private static Colors$ColorMode[] Ó() {
      int var10002 = 1;
      Colors$ColorMode[] var10000 = new Colors$ColorMode[2];
      var10002 = true;
      var10002 = 3 >> 2;
      int var10004 = 1;
      var10000[var10002] = STATIC;
      var10004 = 3 >> 1;
      var10000[3 >> 1] = DISTANCE;
      return var10000;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      if (S()) {
         Render$6(true);
      }

      String var10002 = CommandProcessingSink.$("\u001a%\b%\u00002");
      int var10003 = 5 >> 3;
      int var10005 = 1;
      STATIC = new Colors$ColorMode();
      var10002 = Notification.$("\u001cj\u000bw\u0019m\u001bf");
      var10005 = 5 >> 2;
      DISTANCE = new Colors$ColorMode();
   }

   public static void Render$6(boolean var0) {
      Զ = var0;
   }

   public static boolean S() {
      return Զ;
   }

   public static boolean Module_812EEF() {
      boolean var0 = S();
      return true;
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
