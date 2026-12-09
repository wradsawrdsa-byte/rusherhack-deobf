package org.rusherhack.client.impl;

import java.util.List;
import net.minecraft.IdentifierException;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;

public final class Rusherhack$119 extends Rusherhack$147 {
   public Rusherhack$119(Module_1A2A56 var1) {
      Module_1A2A56 var3 = var1;
      Rusherhack$119 var4 = this;
      var4.Rusherhack$131 = var3;
      Module_1A2A56 var2 = var3;
      this(var3, var1x -> lambda$new$0(var2, (ItemStack)var1x));
   }

   @Override
   public int C_00AA() {
      int var3 = RusherhackImpl33.member_04C5();
      Rusherhack$119 var4 = this;
      RusherhackImpl33.method_03A5();
      Block var6 = Block.byItem(ItemStack.getItem());
      Boolean var10003 = (Boolean)Setting.getValue();
      ColorSetting var10004 = Boolean.booleanValue();
      if (var3 != 0) {
         if (var10004 != 0) {
            int var8 = var6 instanceof ShulkerBoxBlock;
            if (var3 == 0) {
               return var8;
            }

            if (var8 != 0) {
               int var5 = ShulkerBoxBlock.defaultMapColor().col;
               boolean var10005 = var6.equals(class_2246.SHULKER_BOX);
               if (var3 != 0) {
                  if (var10005) {
                     var5 = Block.defaultMapColor().col;
                     return ColorUtils.transparency((int)var4.Rusherhack$131.member_054A, ColorSetting.getAlpha());
                  }

                  var10005 = var6.equals(class_2246.PURPLE_SHULKER_BOX);
               }

               if (var3 != 0 && var10005) {
                  ;
               }

               return ColorUtils.transparency((int)var4.Rusherhack$131.member_054A, ColorSetting.getAlpha());
            }
         }

         var10004 = var4.Rusherhack$131.member_054A;
         ColorSetting.getValueRGB();
      }

      return (int)var10004;
   }

   @Override
   public List<ItemStack> method_056B() {
      return ItemUtils.getContainerItemsFromStack(RusherhackImpl33.method_03A5());
   }

   @Override
   public float RusherhackImpl14() {
      Float var10001 = (Float)Setting.getValue();
      return Float.floatValue();
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
