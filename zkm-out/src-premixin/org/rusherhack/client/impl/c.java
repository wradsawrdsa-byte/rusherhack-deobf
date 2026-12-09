package org.rusherhack.client.impl;

import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.class_2847;
import org.rusherhack.core.event.stage.Stage;

// $VF: synthetic class
public final class c {
   static {
      int[] var10000 = new int[class_2847.values().length];
      int var10002 = 1;
      member_0166 = var10000;

      try {
         ((Object[])class_2847.START_DESTROY_BLOCK)[class_2847.ordinal()] = 4 ^ 5;
      } catch (NoSuchFieldError var8) {
      }

      try {
         class_2847 var10001 = class_2847.STOP_DESTROY_BLOCK;
         var10002 = class_2847.ordinal();
         boolean var10005 = true;
         ((Object[])var10001)[var10002] = 2;
      } catch (NoSuchFieldError var7) {
      }

      try {
         class_2847 var10 = class_2847.ABORT_DESTROY_BLOCK;
         var10002 = class_2847.ordinal();
         boolean var18 = true;
         ((Object[])var10)[var10002] = 3;
      } catch (NoSuchFieldError var6) {
      }

      var10000 = new int[Stage.values().length];
      int var15 = 1;
      member_03D9 = var10000;

      try {
         ((Object[])Stage.PRE)[Stage.ordinal()] = 2 ^ 3;
      } catch (NoSuchFieldError var5) {
      }

      try {
         Stage var11 = Stage.ON;
         var15 = Stage.ordinal();
         boolean var19 = true;
         ((Object[])var11)[var15] = 2;
      } catch (NoSuchFieldError var4) {
      }

      try {
         Stage var12 = Stage.POST;
         var15 = Stage.ordinal();
         boolean var20 = true;
         ((Object[])var12)[var15] = 3;
      } catch (NoSuchFieldError var3) {
      }
   }
}
