package org.rusherhack.client.impl.events.game.render;

import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.core.command.exceptions.CommandException;

public enum C_0543 {
   BOSS_HEALTH,
   PORTAL,
   POTION_EFFECTS_INVENTORY,
   SCREEN_EFFECT,
   TEXTURE,
   CROSSHAIR,
   SCOREBOARD,
   TOAST_NOTIFICATION,
   POTION_EFFECTS;

   private final int ȅ;

   public static C_0543 ύ(int var0) {
      int var6 = var0;
      EventCancellableImpl11.C_00DC();
      C_0543[] var4;
      int var5 = (var4 = values()).length;
      int var10000 = 3 >> 2;
      boolean var10002 = true;

      for (int var8 = var10000; var10000 < var5; var10000 = ++var8) {
         C_0543 var7;
         if ((var7 = var4[var8]).ȅ == var6) {
            return var7;
         }
      }

      return null;
   }

   C_0543(int var3) {
      int var4 = var3;
      C_0543 var5 = this;
      this(var1, var2);
      var5.ȅ = var4;
   }

   private static C_0543[] Module_E42AA4() {
      int var10002 = 1;
      C_0543[] var10000 = new C_0543[9];
      var10002 = true;
      var10002 = 3 ^ 3;
      int var10004 = 1;
      var10000[var10002] = TEXTURE;
      var10004 = 3 >> 1;
      var10000[3 >> 1] = PORTAL;
      boolean var3 = true;
      var10000[2] = SCREEN_EFFECT;
      var3 = true;
      var10000[3] = POTION_EFFECTS;
      var3 = true;
      var10000[4] = SCOREBOARD;
      var3 = true;
      var10000[5] = CROSSHAIR;
      var3 = true;
      var10000[6] = BOSS_HEALTH;
      var3 = true;
      var10000[7] = TOAST_NOTIFICATION;
      var3 = true;
      var10000[8] = POTION_EFFECTS_INVENTORY;
      return var10000;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = CommandException.$("F\u007fJnGhW");
      int var10003 = 5 >> 3;
      boolean var10005 = true;
      int var10004 = 3 & 4;
      boolean var10006 = true;
      TEXTURE = new C_0543(var10004);
      var10002 = ItemReference.$("x9z\"i:");
      boolean var8 = true;
      PORTAL = new C_0543(2 ^ 3);
      var10002 = CommandException.$("Ay@\u007fWtM\u007fT|WyF");
      var10005 = true;
      var10006 = true;
      SCREEN_EFFECT = new C_0543(2);
      var10002 = ItemReference.$("x9|?g8w3n0m5|%");
      var10005 = true;
      var10006 = true;
      POTION_EFFECTS = new C_0543(3);
      var10002 = CommandException.$("iQu@\u007fPuShV");
      var10005 = true;
      var10006 = true;
      SCOREBOARD = new C_0543(4);
      var10002 = ItemReference.$("5z9{%`7a$");
      var10005 = true;
      var10006 = true;
      CROSSHAIR = new C_0543(5);
      var10002 = CommandException.$("PuAiMrW{^nZ");
      var10005 = true;
      var10006 = true;
      BOSS_HEALTH = new C_0543(6);
      var10002 = ItemReference.$("|9i%|)f9|?n?k7|?g8");
      var10005 = true;
      var10006 = true;
      TOAST_NOTIFICATION = new C_0543(7);
      var10002 = CommandException.$("j]n[u\\eW|T\u007fQnAe[tD\u007f\\n]hK");
      var10005 = true;
      var10006 = true;
      POTION_EFFECTS_INVENTORY = new C_0543(8);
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
