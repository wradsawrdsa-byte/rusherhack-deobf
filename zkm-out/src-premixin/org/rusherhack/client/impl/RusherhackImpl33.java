package org.rusherhack.client.impl;

import java.util.function.Predicate;
import net.minecraft.world.item.ItemStack;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.utils.InputUtils;

public abstract class RusherhackImpl33 implements ClientTooltipComponent, TooltipComponent {
   private ItemStack RusherhackImpl14;
   private final Predicate<ItemStack> RichTextView$2;
   private static int member_01E1;

   public abstract void Rusherhack$103(GuiGraphics var1, Matrix3x2fStack var2, double var3, double var5, double var7, double var9);

   public RusherhackImpl33(Predicate<ItemStack> var1) {
      Predicate var9 = var1;
      RusherhackImpl33 var10 = this;
      super();
      ItemStack var8 = ItemStack.EMPTY;
      var10.RusherhackImpl14 = var8;
      var10.RichTextView$2 = var9;
   }

   public boolean Module_C74C76(ItemStack var1) {
      int var4 = RusherhackImpl10();
      ItemStack var10 = var1;
      RusherhackImpl33 var11 = this;
      if (Predicate.test(var10)) {
         int var10001 = 3 & 5;
         ItemStack var9 = var10;
         var11.RusherhackImpl14 = var9;
         boolean var12 = true;
         return (var10001 != 0);
      } else {
         boolean var10003 = true;
         return false;
      }
   }

   public ItemStack method_03A5() {
      return this.RusherhackImpl14;
   }

   @Override
   public void renderImage(Font var1, int var2, int var3, int var4, int var5, GuiGraphics var6) {
      GuiGraphics var25 = var6;
      Matrix3x2fStack var26 = GuiGraphics.pose();
      double var9 = InputUtils.getMouseX();
      double var11 = InputUtils.getMouseY();
      double var10004 = var2;
      double var10005 = var3;
      double var17 = var11;
      double var19 = var9;
      double var21 = var10005;
      double var23 = var10004;
      Matrix3x2fStack var24 = var26;
      Rusherhack$103(var25, var24, var23, var21, var19, var17);
   }

   public Predicate<ItemStack> C_0109() {
      return this.RichTextView$2;
   }

   public float RusherhackImpl14() {
      return 1.0F;
   }

   public static void ArgImpl5(int var0) {
      member_01E1 = var0;
   }

   public static int RusherhackImpl10() {
      return member_01E1;
   }

   public static int member_04C5() {
      int var0 = RusherhackImpl10();
      return var0 == 0 ? 29 : 0;
   }

   static {
      if (member_04C5() == 0) {
         ArgImpl5(2);
      }
   }
}
