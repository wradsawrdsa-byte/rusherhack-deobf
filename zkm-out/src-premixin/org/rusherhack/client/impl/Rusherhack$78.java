package org.rusherhack.client.impl;

import org.rusherhack.client.api.feature.hud.HudElement$Alignment;
import org.rusherhack.client.api.feature.hud.HudElement$SnapPoint;

// $VF: synthetic class
public final class Rusherhack$78 {
   static {
      int[] var10000 = new int[HudElement$SnapPoint.values().length];
      int var10002 = 1;
      EventCancellableImpl4 = var10000;

      try {
         ((Object[])HudElement$SnapPoint.TOP_CENTER)[HudElement$SnapPoint.ordinal()] = 2 ^ 3;
      } catch (NoSuchFieldError var11) {
      }

      try {
         HudElement$SnapPoint var10001 = HudElement$SnapPoint.TOP_RIGHT;
         var10002 = HudElement$SnapPoint.ordinal();
         boolean var10005 = true;
         ((Object[])var10001)[var10002] = 2;
      } catch (NoSuchFieldError var10) {
      }

      try {
         HudElement$SnapPoint var13 = HudElement$SnapPoint.BOTTOM_LEFT;
         var10002 = HudElement$SnapPoint.ordinal();
         boolean var27 = true;
         ((Object[])var13)[var10002] = 3;
      } catch (NoSuchFieldError var9) {
      }

      try {
         HudElement$SnapPoint var14 = HudElement$SnapPoint.BOTTOM_RIGHT;
         var10002 = HudElement$SnapPoint.ordinal();
         boolean var28 = true;
         ((Object[])var14)[var10002] = 4;
      } catch (NoSuchFieldError var8) {
      }

      var10000 = new int[HudElement$Alignment.values().length];
      int var22 = 1;
      Rusherhack$90 = var10000;

      try {
         ((Object[])HudElement$Alignment.TOP_LEFT)[HudElement$Alignment.ordinal()] = 3 & 5;
      } catch (NoSuchFieldError var7) {
      }

      try {
         HudElement$Alignment var15 = HudElement$Alignment.BOTTOM_LEFT;
         var22 = HudElement$Alignment.ordinal();
         boolean var29 = true;
         ((Object[])var15)[var22] = 2;
      } catch (NoSuchFieldError var6) {
      }

      try {
         HudElement$Alignment var16 = HudElement$Alignment.TOP_RIGHT;
         var22 = HudElement$Alignment.ordinal();
         boolean var30 = true;
         ((Object[])var16)[var22] = 3;
      } catch (NoSuchFieldError var5) {
      }

      try {
         HudElement$Alignment var17 = HudElement$Alignment.BOTTOM_RIGHT;
         var22 = HudElement$Alignment.ordinal();
         boolean var31 = true;
         ((Object[])var17)[var22] = 4;
      } catch (NoSuchFieldError var4) {
      }

      try {
         HudElement$Alignment var18 = HudElement$Alignment.TOP_CENTER;
         var22 = HudElement$Alignment.ordinal();
         boolean var32 = true;
         ((Object[])var18)[var22] = 5;
      } catch (NoSuchFieldError var3) {
      }
   }
}
