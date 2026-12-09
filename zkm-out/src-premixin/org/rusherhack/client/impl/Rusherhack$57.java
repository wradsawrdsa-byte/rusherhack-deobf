package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.IdentifierException;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.NonNullList;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.resources.Identifier;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.item.BundleItem;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.world.item.component.BundleContents;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.game.ServerboundSelectBundleItemPacket;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.core.setting.Setting;

public final class Rusherhack$57 extends Rusherhack$147 {
   private static final long keyCodec = 109509252428595L;
   private static final Map i = new HashMap(13);

   public Rusherhack$57(Module_1A2A56 var1) {
      Module_1A2A56 var3 = var1;
      Rusherhack$57 var4 = this;
      var4.Rusherhack$92 = var3;
      Module_1A2A56 var2 = var3;
      this(var3, var1x -> lambda$new$0(var2, (ItemStack)var1x));
   }

   @Override
   public int getHeight(Font var1) {
      long var2 = keyCodec ^ 101939140371675L;
      Rusherhack$57 var7 = this;
      RusherhackImpl33.member_04C5();
      NonNullList var5 = member_0222();
      int var10003 = 1;
      Rusherhack$57 var4 = var7;
      int var10002 = NonNullList.size();
      int var10005 = 5 >> 2;
      var10003 = var10002 / 9;
      var10005 = NonNullList.size();
      boolean var10008 = true;
      var10005 %= 9;
      if (var4 != false) {
         if (var10005 == 0) {
            var10005 = 3 ^ 3;
            boolean var10007 = true;
         } else {
            var10005 = 1;
         }
      }

      int var6 = Math.max(var10003, var5 + var10005);
      var10003 = 31418;
      long var10004 = 7648982724665692096L ^ var2;
      boolean var12 = true;
      boolean var10006 = true;
      return 13 + 18 * var6;
   }

   public NonNullList<ItemStack> member_0222() {
      RusherhackImpl33.method_03A5();
      BundleContents var11 = BundleContents.EMPTY;
      BundleContents var10003 = ItemStack.getOrDefault(DataComponents.BUNDLE_CONTENTS, var11);
      NonNullList var3 = NonNullList.withSize(BundleContents.size(), ItemStack.EMPTY);
      int var10004 = 3 ^ 3;
      boolean var10006 = true;
      int var4 = var10004;
      BundleContents.items();
      Iterator var12 = Iterable.iterator();

      while (Iterator.hasNext()) {
         ItemStack var6 = (ItemStack)Iterator.next();
         NonNullList.set(var4, var6);
         var4++;
      }

      return var3;
   }

   @Override
   public List method_056B() {
      return member_0222();
   }

   @Override
   public int C_00AA() {
      return ColorSetting.getValueRGB();
   }

   @Override
   public void Rusherhack$103(GuiGraphics var1, Matrix3x2fStack var2, double var3, double var5, double var7, double var9) {
      long var11 = keyCodec ^ 50175785252772L;
      Rusherhack$57 var17 = this;
      var7 -= var3;
      int var10000 = RusherhackImpl33.member_04C5();
      var9 -= var5;
      int var13 = var10000;
      Matrix3x2fStack.pushMatrix();
      Matrix3x2fStack.translate((float)var3, (float)var5);
      RusherhackImpl33.RusherhackImpl14();
      Matrix3x2fStack.scale((float)var17, RusherhackImpl33.RusherhackImpl14());
      NonNullList var14 = member_0222();
      int var10007 = 1;
      var10007 = NonNullList.size();
      int var10010 = 3 & 5;
      int var10008 = var10007 / 9;
      var10010 = NonNullList.size();
      int var10013 = 1;
      var10010 %= 9;
      if (var13 != 0) {
         if (var10010 == 0) {
            var10010 = 5 >> 3;
            boolean var10012 = true;
         } else {
            var10010 = 1;
         }
      }

      int var15 = Math.max(var10008, var14 + var10010);
      if (ResizeableHudElementImpl2.Rusherhack$132 != null) {
         int var16 = C_00AA();
         int var113 = 3 >> 2;
         int var10014 = 1;
         var10013 = 3 & 4;
         boolean var10015 = true;
         boolean var10017 = true;
         boolean var10018 = true;
         boolean var10020 = true;
         boolean var10021 = true;
         int var26 = var16;
         int var27 = 66;
         int var28 = 176;
         int var29 = 6;
         int var30 = 176;
         float var31 = 0.0F;
         float var32 = 0.0F;
         int var33 = var10013;
         int var34 = var113;
         Identifier var35 = ResizeableHudElementImpl2.Rusherhack$132;
         GuiGraphics.a(RenderPipelines.GUI_TEXTURED, var35, var34, var33, var32, var31, var30, var29, var28, var27, var26);
         var10010 = 14599;
         long var10011 = 5535115570200485645L ^ var11;
         boolean var114 = true;
         int var83 = 6;
         GuiGraphics var98 = 5 >> 3;
         var114 = true;
         GuiGraphics var18 = var98;

         do {
            if (!(var98 < var15)) {
               var10013 = 2 & 5;
               var10015 = true;
               var10018 = true;
               boolean var149 = true;
               var10021 = true;
               boolean var154 = true;
               int var46 = var16;
               int var47 = 66;
               int var48 = 176;
               int var49 = 6;
               int var50 = 176;
               float var51 = 60.0F;
               float var52 = 0.0F;
               int var53 = var83;
               int var54 = var10013;
               Identifier var55 = ResizeableHudElementImpl2.Rusherhack$132;
               GuiGraphics.a(RenderPipelines.GUI_TEXTURED, var55, var54, var53, var52, var51, var50, var49, var48, var47, var46);
               break;
            }

            var98 = var1;
            var10013 = 3 ^ 3;
            var10015 = true;
            var10014 = var83;
            var10018 = true;
            boolean var10019 = true;
            var10021 = true;
            int var10022 = 2 ^ 3;
            var83 += 18;
            int var36 = var16;
            int var37 = 66;
            int var38 = 176;
            int var39 = 18;
            int var40 = 176;
            float var41 = 6.0F;
            float var42 = 0.0F;
            int var43 = var10014;
            int var44 = var10013;
            Identifier var45 = ResizeableHudElementImpl2.Rusherhack$132;
            GuiGraphics.a(RenderPipelines.GUI_TEXTURED, var45, var44, var43, var42, var41, var40, var39, var38, var37, var36);
            var18++;
         } while (var13 != 0);
      }

      ItemStack var88 = null;
      var10008 = 3 ^ 3;
      int var99 = 1;
      int var84 = var10008;

      while (true) {
         Matrix3x2fStack var94;
         if (var14 < NonNullList.size()) {
            boolean var116 = true;
            int var89 = var84 / 9;
            var116 = true;
            int var10009 = var84 % 9;
            var116 = true;
            int var92 = var10009 * 18;
            var116 = true;
            var15 = var92 + 8;
            var116 = true;
            int var93 = var89 * 18;
            var116 = true;
            int var19 = var93 + 7;
            var94 = (int)var7;
            if (var13 != 0) {
               var10013 = 3 >> 1;
               var99 = var15 - (3 >> 1);
               label215:
               if (var13 != 0) {
                  if (var94 >= var99) {
                     var94 = (int)var7;
                     int var129 = 1;
                     var99 = var15 + 16;
                     if (var13 == 0) {
                        break label215;
                     }

                     if (var94 <= var99) {
                        var94 = (int)var9;
                        var129 = 2 ^ 3;
                        var99 = var19 - (2 ^ 3);
                        if (var13 == 0) {
                           break label215;
                        }

                        if (var94 >= var99) {
                           var94 = (int)var9;
                           boolean var131 = true;
                           var99 = var19 + 16;
                           if (var13 == 0) {
                              break label215;
                           }

                           if (var94 <= var99) {
                              var94 = 3 >> 1;
                              int var106 = 3 >> 1;
                              break label215;
                           }
                        }
                     }
                  }

                  var94 = false;
                  boolean var104 = true;
               }

               Matrix3x2fStack var20 = var94;
               ItemStack var21 = (ItemStack)NonNullList.get(var84);
               var99 = (int)var20;
               if (var13 != 0) {
                  if (var20 != false) {
                     ItemStack var107 = RusherhackImpl33.method_03A5();
                     if (var13 != 0) {
                        if (BundleItem.getSelectedItem(var107) != var84) {
                           ItemStack var122 = RusherhackImpl33.method_03A5();
                           int var56 = var84;
                           BundleItem.toggleSelectedItem(var122, var56);
                           ClientPacketListener.send(new ServerboundSelectBundleItemPacket(var17.Rusherhack$92.C_0439.index, var84));
                        }

                        var107 = var21;
                     }

                     var88 = var107;
                     boolean var142 = true;
                     int var136 = var15 - 4;
                     boolean var147 = true;
                     int var140 = var19 - 4;
                     var147 = true;
                     boolean var150 = true;
                     int var57 = 24;
                     int var58 = 24;
                     int var59 = var140;
                     int var60 = var136;
                     Identifier var61 = AbstractContainerScreen.SLOT_HIGHLIGHT_BACK_SPRITE;
                     GuiGraphics.a(RenderPipelines.GUI_TEXTURED, var61, var60, var59, var58, var57);
                  }

                  var99 = (int)var17.Rusherhack$92.member_02E2;
                  Boolean var108 = (Boolean)Setting.getValue();
                  Boolean.booleanValue();
               }

               label199:
               if (var13 != 0) {
                  if (var99 != 0) {
                     var99 = (int)var21;
                     int var109 = ItemStack.getCount();
                     if (var13 == 0) {
                        break label199;
                     }

                     if (var109 == 0) {
                        boolean var137 = true;
                        ItemStack.setCount(69);
                     }
                  }

                  var99 = (int)var21;
                  ItemStack.isEmpty();
               }

               label243: {
                  if (var13 != 0) {
                     if (var99 != 0 && var13 != 0) {
                        break label243;
                     }

                     var99 = (int)var17.Rusherhack$92.member_01F4;
                     Boolean var110 = (Boolean)Setting.getValue();
                     Boolean.booleanValue();
                  }

                  label185:
                  if (var13 != 0) {
                     if (var99 != 0) {
                        var99 = (int)var17.Rusherhack$92.member_010D;
                        Boolean var111 = (Boolean)Setting.getValue();
                        var116 = Boolean.booleanValue();
                        if (var13 == 0) {
                           break label185;
                        }

                        if (var116) {
                           double var141 = var15;
                           double var62 = var19;
                           double var64 = var141;
                           ItemStack var65 = var21;
                           boolean var132 = Module_1A2A56.Rusherhack$115(var1, var65, var64, var62);
                           if (var13 == 0) {
                              break label185;
                           }

                           if (var132 && var13 != 0) {
                              break label243;
                           }
                        }
                     }

                     var99 = (int)var1;
                     int var66 = var19;
                     int var67 = var15;
                     GuiGraphics.a(var21, var67, var66);
                     Object var68 = null;
                     int var69 = var19;
                     int var70 = var15;
                     ItemStack var71 = var21;
                     GuiGraphics.renderItemDecorations(Globals.mc.font, var71, var70, var69, (String)var68);
                     Boolean var133 = (Boolean)Setting.getValue();
                     Boolean.booleanValue();
                  }

                  if (var13 == 0) {
                     continue;
                  }

                  if (var99 != 0) {
                     Boolean var112 = (Boolean)Setting.getValue();
                     var116 = Boolean.booleanValue();
                     if (var13 == 0) {
                        continue;
                     }

                     if (var116) {
                        boolean var134 = Block.byItem(ItemStack.getItem()) instanceof ShulkerBoxBlock;
                        if (var13 == 0) {
                           continue;
                        }

                        if (var134) {
                           int var72 = var19;
                           int var73 = var15;
                           GuiGraphics var74 = var1;
                           Module_1A2A56.member_0256(var21, var74, var73, var72);
                        }
                     }
                  }
               }

               var84++;
               continue;
            }
         } else {
            var94 = var2;
            Matrix3x2fStack.popMatrix();
            if (var13 != 0 && var88 == null) {
               break;
            }

            ItemStack.isEmpty();
         }

         if (var13 != 0) {
            if (var94 != false) {
               break;
            }

            var94 = var17.Rusherhack$92.member_016A;
         }

         if (var94 == false) {
            int var75 = 3 & 5;
            var17.Rusherhack$92.member_016A = (var75 != 0);
            ItemStack var76 = var88;
            var17.Rusherhack$92.member_04C7 = var76;
            ItemStack var77 = var88;
            var17.Rusherhack$92.Module_77BB41 = var77;
            Matrix3x2fStack.pushMatrix();
            Matrix3x2fStack.translate(0.0F, 0.0F);
            int var143 = (int)(var3 + var7);
            int var78 = (int)(var5 + var9);
            int var79 = var143;
            ItemStack var80 = var88;
            Module_1A2A56.RusherhackImpl55(var1, var80, var79, var78);
            Matrix3x2fStack.popMatrix();
            Object var81 = null;
            var17.Rusherhack$92.member_04C7 = (ItemStack)var81;
            var143 = 3 >> 2;
            boolean var151 = true;
            int var82 = var143;
            var17.Rusherhack$92.member_016A = (var82 != 0);
         }
         break;
      }
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
