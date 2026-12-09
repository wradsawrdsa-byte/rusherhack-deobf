package org.rusherhack.client.impl;

import org.rusherhack.core.utils.Timer;

public enum ʓ {
   PAYLOAD,
   ELYTRA,
   TEST,
   HAND,
   BREAK,
   USE,
   SWITCH,
   SWAP,
   BOAT,
   ARMOR,
   SPRINT,
   SIGN;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = Timer.$("\u0019o\u000bh");
      int var10003 = 3 >> 2;
      int var10005 = 1;
      SWAP = new ʓ();
      var10002 = org.rusherhack.client.impl.render.ę.ӭ("!]&L");
      var10005 = 3 & 5;
      TEST = new ʓ();
      var10002 = Timer.$("\u0002y\u0004|");
      boolean var12 = true;
      HAND = new ʓ();
      var10002 = org.rusherhack.client.impl.render.ę.ӭ("Y'U:J");
      var12 = true;
      ARMOR = new ʓ();
      var10002 = Timer.$("\u0019q\rv");
      var12 = true;
      SIGN = new ʓ();
      var10002 = org.rusherhack.client.impl.render.ę.ӭ("&O<L6P");
      var12 = true;
      SWITCH = new ʓ();
      var10002 = Timer.$("h\u000ba\u0006w\u000b|");
      var12 = true;
      PAYLOAD = new ʓ();
      var10002 = org.rusherhack.client.impl.render.ę.ӭ("M&]");
      var12 = true;
      USE = new ʓ();
      var10002 = Timer.$("\u0019h\u0018q\u0004l");
      var12 = true;
      SPRINT = new ʓ();
      var10002 = org.rusherhack.client.impl.render.ę.ӭ("Z']4S");
      var12 = true;
      BREAK = new ʓ();
      var10002 = Timer.$("\u000ft\u0013l\u0018y");
      var12 = true;
      ELYTRA = new ʓ();
      var10002 = org.rusherhack.client.impl.render.ę.ӭ("7W4L");
      var12 = true;
      BOAT = new ʓ();
   }

   private static ʓ[] Ӗ() {
      int var10002 = 1;
      ʓ[] var10000 = new ʓ[12];
      var10002 = true;
      var10002 = 2 & 5;
      int var10004 = 1;
      var10000[var10002] = SWAP;
      var10004 = 3 >> 1;
      var10000[3 >> 1] = TEST;
      boolean var3 = true;
      var10000[2] = HAND;
      var3 = true;
      var10000[3] = ARMOR;
      var3 = true;
      var10000[4] = SIGN;
      var3 = true;
      var10000[5] = SWITCH;
      var3 = true;
      var10000[6] = PAYLOAD;
      var3 = true;
      var10000[7] = USE;
      var3 = true;
      var10000[8] = SPRINT;
      var3 = true;
      var10000[9] = BREAK;
      var3 = true;
      var10000[10] = ELYTRA;
      var3 = true;
      var10000[11] = BOAT;
      return var10000;
   }

   ʓ() {
      int var3 = var2;
      ʓ var4 = this;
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
