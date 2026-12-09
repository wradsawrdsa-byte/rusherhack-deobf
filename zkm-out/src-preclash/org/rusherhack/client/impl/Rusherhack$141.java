package org.rusherhack.client.impl;

import java.util.function.BiFunction;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import org.rusherhack.client.api.utils.ContainerUtils;
import org.rusherhack.client.api.utils.InventoryUtils;

public final class Rusherhack$141 extends member_00D1 {
   private static final long keyCodec = 52749622172867L;
   private static final long c;

   @Override
   public void member_04CA(AbstractContainerMenu var1) {
      int var4 = RusherhackImpl33.member_04C5();
      AbstractContainerMenu var16 = var1;
      Rusherhack$141 var17 = this;
      if (!ContainerUtils.isContainerFull(var16) && !InventoryUtils.isInventoryEmpty()) {
         AbstractContainerMenu var15 = var16;
         Rusherhack$141 var14 = var17;
         BiFunction var18 = (var2, var3) -> var14.lambda$tick$0(var15, (Integer)var2, (ItemStack)var3);
         boolean var10002 = true;
         int var10001 = 2 & 5;
         int var10003 = 1;
         int var10004 = 4 ^ 5;
         var10003 = 4 ^ 5;
         int var22 = 3 ^ 3;
         boolean var10006 = true;
         int var10 = var22;
         int var11 = var10003;
         int var12 = var10001;
         int var13 = var10004;
         InventoryUtils.loopInventory(var18, (var13 != 0), (var12 != 0), (var11 != 0), (var10 != 0));
      } else {
         EventCancellableImpl10 var9 = EventCancellableImpl10.OFF;
         var17.Module_3A39C1.CommandImpl14 = var9;
      }
   }

   public Rusherhack$141(Module_8EDE0D var1) {
      Module_8EDE0D var2 = var1;
      Rusherhack$141 var3 = this;
      var3.Module_3A39C1 = var2;
      this(var2, EventCancellableImpl10.FILL, var2.Render$4, var2.field_020C, var2.L, var2.Rusherhack$153);
   }

   static {
      long var0 = keyCodec ^ 2566224299295L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -2036050474686872998L;
      int var6 = (int)var2.doFinal(new byte[]{(byte)(var4 >>> 56), (byte)(var4 >>> 48), (byte)(var4 >>> 40), (byte)(var4 >>> 32), (byte)(var4 >>> 24), (byte)(var4 >>> 16), (byte)(var4 >>> 8), (byte)var4});
      long var7 = (((Object[])var6)[0] & 255L) << 56 | (((Object[])var6)[1] & 255L) << 48 | (((Object[])var6)[2] & 255L) << 40 | (((Object[])var6)[3] & 255L) << 32 | (((Object[])var6)[4] & 255L) << 24 | (((Object[])var6)[5] & 255L) << 16 | (((Object[])var6)[6] & 255L) << 8 | ((Object[])var6)[7] & 255L;
      int var10001 = -1;
      c = var7;
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
