package org.rusherhack.client.api.utils;

import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.EquipmentSlot;

// $VF: synthetic class
public final class InventoryUtils$1 {
   static {
      long var7 = 106159436463705L ^ 100740629134573L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var7 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var7 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 2953121703416672794L;
      int var6 = (int)var2.doFinal(new byte[]{(byte)(var4 >>> 56), (byte)(var4 >>> 48), (byte)(var4 >>> 40), (byte)(var4 >>> 32), (byte)(var4 >>> 24), (byte)(var4 >>> 16), (byte)(var4 >>> 8), (byte)var4});
      long var22 = (((Object[])var6)[0] & 255L) << 56 | (((Object[])var6)[1] & 255L) << 48 | (((Object[])var6)[2] & 255L) << 40 | (((Object[])var6)[3] & 255L) << 32 | (((Object[])var6)[4] & 255L) << 24 | (((Object[])var6)[5] & 255L) << 16 | (((Object[])var6)[6] & 255L) << 8 | ((Object[])var6)[7] & 255L;
      int var10001 = -1;
      long var0 = var22;
      int[] var16 = new int[EquipmentSlot.values().length];
      boolean var23 = true;
      $SwitchMap$net$minecraft$world$entity$EquipmentSlot = var16;

      try {
         ((Object[])EquipmentSlot.MAINHAND)[EquipmentSlot.ordinal()] = 5 >> 2;
      } catch (NoSuchFieldError var15) {
      }

      try {
         EquipmentSlot var17 = EquipmentSlot.OFFHAND;
         int var24 = EquipmentSlot.ordinal();
         boolean var10005 = true;
         ((Object[])var17)[var24] = 2;
      } catch (NoSuchFieldError var14) {
      }

      try {
         EquipmentSlot var18 = EquipmentSlot.HEAD;
         int var25 = EquipmentSlot.ordinal();
         boolean var30 = true;
         ((Object[])var18)[var25] = 3;
      } catch (NoSuchFieldError var13) {
      }

      try {
         EquipmentSlot var19 = EquipmentSlot.CHEST;
         int var26 = EquipmentSlot.ordinal();
         boolean var31 = true;
         ((Object[])var19)[var26] = 4;
      } catch (NoSuchFieldError var12) {
      }

      try {
         EquipmentSlot var20 = EquipmentSlot.LEGS;
         int var27 = EquipmentSlot.ordinal();
         boolean var32 = true;
         ((Object[])var20)[var27] = 5;
      } catch (NoSuchFieldError var11) {
      }

      try {
         EquipmentSlot var21 = EquipmentSlot.FEET;
         int var28 = EquipmentSlot.ordinal();
         Object var29 = (int)var0;
         boolean var33 = true;
         ((Object[])var21)[var28] = (EquipmentSlot)var29;
      } catch (NoSuchFieldError var10) {
      }
   }
}
