package org.rusherhack.client.api.feature.hud;

// $VF: synthetic class
public final class ShortListHudElement$2 {
   static {
      int[] var10000 = new int[HudElement$Alignment.values().length];
      int var10002 = 1;
      $SwitchMap$org$rusherhack$client$api$feature$hud$HudElement$Alignment = var10000;

      try {
         ((Object[])HudElement$Alignment.TOP_LEFT)[HudElement$Alignment.ordinal()] = 2 ^ 3;
      } catch (NoSuchFieldError var7) {
      }

      try {
         HudElement$Alignment var10001 = HudElement$Alignment.BOTTOM_LEFT;
         var10002 = HudElement$Alignment.ordinal();
         boolean var10005 = true;
         ((Object[])var10001)[var10002] = 2;
      } catch (NoSuchFieldError var6) {
      }

      try {
         HudElement$Alignment var8 = HudElement$Alignment.TOP_RIGHT;
         var10002 = HudElement$Alignment.ordinal();
         boolean var15 = true;
         ((Object[])var8)[var10002] = 3;
      } catch (NoSuchFieldError var5) {
      }

      try {
         HudElement$Alignment var9 = HudElement$Alignment.BOTTOM_RIGHT;
         var10002 = HudElement$Alignment.ordinal();
         boolean var16 = true;
         ((Object[])var9)[var10002] = 4;
      } catch (NoSuchFieldError var4) {
      }

      try {
         HudElement$Alignment var10 = HudElement$Alignment.TOP_CENTER;
         var10002 = HudElement$Alignment.ordinal();
         boolean var17 = true;
         ((Object[])var10)[var10002] = 5;
      } catch (NoSuchFieldError var3) {
      }
   }
}
