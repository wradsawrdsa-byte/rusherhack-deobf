package org.rusherhack.client.api.events.network;

import org.rusherhack.client.impl.RusherhackImpl31;
import org.rusherhack.core.utils.StringUtils;

public enum EventPlayerConnection$Action {
   JOIN,
   LEAVE;

   private static EventPlayerConnection$Action[] Render$18() {
      int var10002 = 1;
      EventPlayerConnection$Action[] var10000 = new EventPlayerConnection$Action[2];
      var10002 = true;
      var10002 = 5 >> 3;
      int var10004 = 1;
      var10000[var10002] = JOIN;
      var10004 = 3 & 5;
      var10000[3 & 5] = LEAVE;
      return var10000;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = RusherhackImpl31.p("\u0000\r\u0003\f");
      int var10003 = 3 ^ 3;
      int var10005 = 1;
      JOIN = new EventPlayerConnection$Action();
      var10002 = StringUtils.$("\u001d!\u00102\u0014");
      var10005 = 2 ^ 3;
      LEAVE = new EventPlayerConnection$Action();
   }

   EventPlayerConnection$Action() {
      int var3 = var2;
      EventPlayerConnection$Action var4 = this;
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
