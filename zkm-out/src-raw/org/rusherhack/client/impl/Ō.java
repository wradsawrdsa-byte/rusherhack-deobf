package org.rusherhack.client.impl;

import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.events.render.EventRenderEntity$ItemFrameParts$Part;
import org.rusherhack.client.impl.events.game.render.Ճ;

// $VF: synthetic class
public final class ō {
   static {
      long var7 = 13642152376981L ^ 79518186098310L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var7 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var7 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 3756526755427143748L;
      int var6 = (int)var2.doFinal(new byte[]{(byte)(var4 >>> 56), (byte)(var4 >>> 48), (byte)(var4 >>> 40), (byte)(var4 >>> 32), (byte)(var4 >>> 24), (byte)(var4 >>> 16), (byte)(var4 >>> 8), (byte)var4});
      long var26 = (((Object[])var6)[0] & 255L) << 56 | (((Object[])var6)[1] & 255L) << 48 | (((Object[])var6)[2] & 255L) << 40 | (((Object[])var6)[3] & 255L) << 32 | (((Object[])var6)[4] & 255L) << 24 | (((Object[])var6)[5] & 255L) << 16 | (((Object[])var6)[6] & 255L) << 8 | ((Object[])var6)[7] & 255L;
      int var10001 = -1;
      long var0 = var26;
      int[] var18 = new int[EventRenderEntity$ItemFrameParts$Part.values().length];
      boolean var27 = true;
      i = var18;

      try {
         ((Object[])EventRenderEntity$ItemFrameParts$Part.ENTITY)[EventRenderEntity$ItemFrameParts$Part.ordinal()] = 3 >> 1;
      } catch (NoSuchFieldError var17) {
      }

      try {
         EventRenderEntity$ItemFrameParts$Part var20 = EventRenderEntity$ItemFrameParts$Part.ITEM;
         int var28 = EventRenderEntity$ItemFrameParts$Part.ordinal();
         boolean var10005 = true;
         ((Object[])var20)[var28] = 2;
      } catch (NoSuchFieldError var16) {
      }

      int[] var19 = new int[Ճ.values().length];
      boolean var29 = true;
      Ù = var19;

      try {
         ((Object[])Ճ.CROSSHAIR)[Ճ.ordinal()] = 2 ^ 3;
      } catch (NoSuchFieldError var15) {
      }

      try {
         Ճ var21 = Ճ.BOSS_HEALTH;
         int var30 = Ճ.ordinal();
         boolean var36 = true;
         ((Object[])var21)[var30] = 2;
      } catch (NoSuchFieldError var14) {
      }

      try {
         Ճ var22 = Ճ.POTION_EFFECTS;
         int var31 = Ճ.ordinal();
         boolean var37 = true;
         ((Object[])var22)[var31] = 3;
      } catch (NoSuchFieldError var13) {
      }

      try {
         Ճ var23 = Ճ.POTION_EFFECTS_INVENTORY;
         int var32 = Ճ.ordinal();
         boolean var38 = true;
         ((Object[])var23)[var32] = 4;
      } catch (NoSuchFieldError var12) {
      }

      try {
         Ճ var24 = Ճ.SCOREBOARD;
         int var33 = Ճ.ordinal();
         boolean var39 = true;
         ((Object[])var24)[var33] = 5;
      } catch (NoSuchFieldError var11) {
      }

      try {
         Ճ var25 = Ճ.TOAST_NOTIFICATION;
         int var34 = Ճ.ordinal();
         Object var35 = (int)var0;
         boolean var40 = true;
         ((Object[])var25)[var34] = (Ճ)var35;
      } catch (NoSuchFieldError var10) {
      }
   }
}
