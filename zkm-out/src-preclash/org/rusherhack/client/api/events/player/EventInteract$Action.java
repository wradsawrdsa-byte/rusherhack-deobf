package org.rusherhack.client.api.events.player;

import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.impl.render.RenderImpl7;

public enum EventInteract$Action {
   INTERACT,
   ATTACK,
   INTERACT_AT;

   private static EventInteract$Action[] TextHudElementImpl9() {
      int var10002 = 1;
      EventInteract$Action[] var10000 = new EventInteract$Action[3];
      var10002 = true;
      var10002 = 5 >> 3;
      int var10004 = 1;
      var10000[var10002] = INTERACT;
      var10004 = 3 >> 1;
      var10000[3 >> 1] = ATTACK;
      boolean var3 = true;
      var10000[2] = INTERACT_AT;
      return var10000;
   }

   EventInteract$Action() {
      int var3 = var2;
      EventInteract$Action var4 = this;
      this(var1, var3);
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = RenderImpl7.C_022D("YQDZB^SK");
      int var10003 = 5 >> 3;
      int var10005 = 1;
      INTERACT = new EventInteract$Action();
      var10002 = ElementBase.$("\u0004@\u0011U\u0006_");
      var10005 = 4 ^ 5;
      ATTACK = new EventInteract$Action();
      var10002 = RenderImpl7.C_022D("V^KUMQ\\D@QK");
      boolean var3 = true;
      INTERACT_AT = new EventInteract$Action();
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
