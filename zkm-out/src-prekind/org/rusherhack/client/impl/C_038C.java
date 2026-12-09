package org.rusherhack.client.impl;

import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.event.subscribe.SubscriberBase;

public enum C_038C {
   JUMP,
   NEW_GRIM,
   VANILLA,
   GRIM;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = CommandException.$("D{\\s^vS");
      int var10003 = 2 & 5;
      int var10005 = 1;
      VANILLA = new C_038C();
      var10002 = SubscriberBase.$("\u000f\u0015\u0001\n");
      var10005 = 3 & 5;
      GRIM = new C_038C();
      var10002 = CommandException.$("tWmM}@s_");
      boolean var4 = true;
      NEW_GRIM = new C_038C();
      var10002 = SubscriberBase.$("\u0002\u0012\u0005\u0017");
      var4 = true;
      JUMP = new C_038C();
   }

   C_038C() {
      int var3 = var2;
      C_038C var4 = this;
      this(var1, var3);
   }

   private static C_038C[] Rusherhack$2() {
      int var10002 = 1;
      C_038C[] var10000 = new C_038C[4];
      var10002 = true;
      var10002 = 3 >> 2;
      int var10004 = 1;
      var10000[var10002] = VANILLA;
      var10004 = 5 >> 2;
      var10000[5 >> 2] = GRIM;
      boolean var3 = true;
      var10000[2] = NEW_GRIM;
      var3 = true;
      var10000[3] = JUMP;
      return var10000;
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
