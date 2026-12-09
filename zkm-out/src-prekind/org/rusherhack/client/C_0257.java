package org.rusherhack.client;

import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.core.utils.Timer;

public enum C_0257 {
   THROWN_ITEM,
   OTHER,
   FISHING_HOOK;

   private static C_0257[] EventCancellableImpl10() {
      int var10002 = 1;
      C_0257[] var10000 = new C_0257[3];
      var10002 = true;
      var10002 = 3 ^ 3;
      int var10004 = 1;
      var10000[var10002] = THROWN_ITEM;
      var10004 = 3 >> 1;
      var10000[3 >> 1] = FISHING_HOOK;
      boolean var3 = true;
      var10000[2] = OTHER;
      return var10000;
   }

   C_0257() {
      int var3 = var2;
      C_0257 var4 = this;
      this(var1, var3);
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = Timer.$("l\u0002j\u0005o\u0004g\u0003l\u000fu");
      int var10003 = 3 >> 2;
      int var10005 = 1;
      THROWN_ITEM = new C_0257();
      var10002 = WindowContentHandlerBase.$("\u00033\u00162\f4\u0002%\r5\n1");
      var10005 = 2 ^ 3;
      FISHING_HOOK = new C_0257();
      var10002 = Timer.$("w\u001ep\u000fj");
      boolean var3 = true;
      OTHER = new C_0257();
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
