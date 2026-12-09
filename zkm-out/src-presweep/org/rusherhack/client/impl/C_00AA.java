package org.rusherhack.client.impl;

import org.rusherhack.core.command.exceptions.DispatchException;

public enum C_00AA {
   VANILLA,
   PEARL,
   DOOR,
   SAND;

   private static C_00AA[] қ() {
      int var10002 = 1;
      C_00AA[] var10000 = new C_00AA[4];
      var10002 = true;
      var10002 = 5 >> 3;
      int var10004 = 1;
      var10000[var10002] = SAND;
      var10004 = 5 >> 2;
      var10000[5 >> 2] = DOOR;
      boolean var3 = true;
      var10000[2] = VANILLA;
      var3 = true;
      var10000[3] = PEARL;
      return var10000;
   }

   C_00AA() {
      int var3 = var2;
      C_00AA var4 = this;
      this(var1, var3);
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = DispatchException.$("\u0015+\b.");
      int var10003 = 3 & 4;
      int var10005 = 1;
      SAND = new C_00AA();
      var10002 = org.rusherhack.client.RusherhackImpl15.CommandImpl4("qRzO");
      var10005 = 4 ^ 5;
      DOOR = new C_00AA();
      var10002 = DispatchException.$("<\u0007$\u000f&\n+");
      boolean var4 = true;
      VANILLA = new C_00AA();
      var10002 = org.rusherhack.client.RusherhackImpl15.CommandImpl4("Mp\\gQ");
      var4 = true;
      PEARL = new C_00AA();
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
