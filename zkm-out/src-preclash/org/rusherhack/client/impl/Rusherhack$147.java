package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.IdentifierException;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.resources.Identifier;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.Globals;
import org.rusherhack.core.setting.Setting;

public abstract class Rusherhack$147 extends RusherhackImpl33 {
   private static final Map f = new HashMap(13);

   public abstract List<ItemStack> method_056B();

   @Override
   public void Rusherhack$103(GuiGraphics var1, Matrix3x2fStack var2, double var3, double var5, double var7, double var9) {
      Rusherhack$147 var20 = this;
      int var10000 = RusherhackImpl33.member_04C5();
      var7 -= var3;
      int var13 = var10000;
      var9 -= var5;
      Matrix3x2fStack.pushMatrix();
      Matrix3x2fStack.translate((float)var3, (float)var5);
      RusherhackImpl33.RusherhackImpl14();
      Matrix3x2fStack.scale((float)var20, RusherhackImpl33.RusherhackImpl14());
      if (ResizeableHudElementImpl2.Rusherhack$132 != null) {
         int var14 = C_00AA();
         int var10009 = 3 & 4;
         boolean var10011 = true;
         int var10010 = 2 & 5;
         boolean var10012 = true;
         boolean var10014 = true;
         boolean var10015 = true;
         boolean var10017 = true;
         boolean var10018 = true;
         int var25 = var14;
         int var26 = 66;
         int var27 = 176;
         int var28 = 66;
         int var29 = 176;
         float var30 = 0.0F;
         float var31 = 0.0F;
         int var32 = var10010;
         int var33 = var10009;
         Identifier var34 = ResizeableHudElementImpl2.Rusherhack$132;
         GuiGraphics.a(RenderPipelines.GUI_TEXTURED, var34, var33, var32, var31, var30, var29, var28, var27, var26, var25);
      }

      ItemStack var63 = null;
      List var15 = method_056B();
      int var10006 = 2 & 5;
      int var10008 = 1;
      int var16 = var10006;

      Module_1A2A56 var68;
      label205: {
         while (true) {
            Matrix3x2fStack var67;
            if (var15 < List.size()) {
               boolean var81 = true;
               int var17 = var16 / 9;
               var81 = true;
               int var10007 = var16 % 9;
               var81 = true;
               int var65 = var10007 * 18;
               var81 = true;
               int var18 = var65 + 8;
               var81 = true;
               int var66 = var17 * 18;
               var81 = true;
               var17 = var66 + 7;
               var67 = (int)var7;
               if (var13 != 0) {
                  int var89 = 4 ^ 5;
                  var10008 = var18 - (4 ^ 5);
                  label186:
                  if (var13 != 0) {
                     if (var67 >= var10008) {
                        var67 = (int)var7;
                        int var90 = 1;
                        var10008 = var18 + 16;
                        if (var13 == 0) {
                           break label186;
                        }

                        if (var67 <= var10008) {
                           var67 = (int)var9;
                           var90 = 4 ^ 5;
                           var10008 = var17 - (4 ^ 5);
                           if (var13 == 0) {
                              break label186;
                           }

                           if (var67 >= var10008) {
                              var67 = (int)var9;
                              boolean var92 = true;
                              var10008 = var17 + 16;
                              if (var13 == 0) {
                                 break label186;
                              }

                              if (var67 <= var10008) {
                                 var67 = 2 ^ 3;
                                 int var75 = 2 ^ 3;
                                 break label186;
                              }
                           }
                        }
                     }

                     var67 = false;
                     boolean var73 = true;
                  }

                  Matrix3x2fStack var19 = var67;
                  ItemStack var60 = (ItemStack)List.get(var16);
                  var10008 = (int)var19;
                  if (var13 != 0) {
                     if (var19 != false) {
                        var63 = var60;
                        boolean var99 = true;
                        var89 = var18 - 4;
                        boolean var100 = true;
                        int var97 = var17 - 4;
                        var100 = true;
                        boolean var10016 = true;
                        int var35 = 24;
                        int var36 = 24;
                        int var37 = var97;
                        int var38 = var89;
                        Identifier var39 = AbstractContainerScreen.SLOT_HIGHLIGHT_BACK_SPRITE;
                        GuiGraphics.a(RenderPipelines.GUI_TEXTURED, var39, var38, var37, var36, var35);
                     }

                     var10008 = (int)var20.C_04C4.member_02E2;
                     Boolean var76 = (Boolean)Setting.getValue();
                     Boolean.booleanValue();
                  }

                  label170:
                  if (var13 != 0) {
                     if (var10008 != 0) {
                        var10008 = (int)var60;
                        int var77 = ItemStack.getCount();
                        if (var13 == 0) {
                           break label170;
                        }

                        if (var77 == 0) {
                           boolean var98 = true;
                           ItemStack.setCount(69);
                        }
                     }

                     var10008 = (int)var60;
                     ItemStack.isEmpty();
                  }

                  label212: {
                     if (var13 != 0) {
                        if (var10008 != 0 && var13 != 0) {
                           break label212;
                        }

                        var10008 = (int)var20.C_04C4.member_01F4;
                        Boolean var78 = (Boolean)Setting.getValue();
                        Boolean.booleanValue();
                     }

                     label156:
                     if (var13 != 0) {
                        if (var10008 != 0) {
                           var10008 = (int)var20.C_04C4.member_010D;
                           Boolean var79 = (Boolean)Setting.getValue();
                           var81 = Boolean.booleanValue();
                           if (var13 == 0) {
                              break label156;
                           }

                           if (var81) {
                              double var10013 = var18;
                              double var40 = var17;
                              double var42 = var10013;
                              ItemStack var43 = var60;
                              boolean var94 = Module_1A2A56.Rusherhack$115(var1, var43, var42, var40);
                              if (var13 == 0) {
                                 break label156;
                              }

                              if (var94 && var13 != 0) {
                                 break label212;
                              }
                           }
                        }

                        var10008 = (int)var1;
                        int var44 = var17;
                        int var45 = var18;
                        GuiGraphics.a(var60, var45, var44);
                        Object var46 = null;
                        int var47 = var17;
                        int var48 = var18;
                        ItemStack var49 = var60;
                        GuiGraphics.renderItemDecorations(Globals.mc.font, var49, var48, var47, (String)var46);
                        Boolean var95 = (Boolean)Setting.getValue();
                        Boolean.booleanValue();
                     }

                     if (var13 == 0) {
                        continue;
                     }

                     if (var10008 != 0) {
                        Boolean var80 = (Boolean)Setting.getValue();
                        var81 = Boolean.booleanValue();
                        if (var13 == 0) {
                           continue;
                        }

                        if (var81) {
                           boolean var96 = Block.byItem(ItemStack.getItem()) instanceof ShulkerBoxBlock;
                           if (var13 == 0) {
                              continue;
                           }

                           if (var96) {
                              int var50 = var17;
                              int var51 = var18;
                              GuiGraphics var52 = var1;
                              Module_1A2A56.member_0256(var60, var52, var51, var50);
                           }
                        }
                     }
                  }

                  var16++;
                  continue;
               }
            } else {
               var67 = var2;
               Matrix3x2fStack.popMatrix();
               if (var13 == 0) {
                  return;
               }

               if (var63 == null) {
                  break;
               }

               ItemStack.isEmpty();
            }

            if (var13 != 0) {
               if (var67 != false) {
                  break;
               }

               var68 = var20.C_04C4;
               if (var13 == 0) {
                  break label205;
               }

               var67 = var20.C_04C4.member_016A;
            }

            if (var67 == false) {
               int var53 = 3 >> 1;
               var20.C_04C4.member_016A = (var53 != 0);
               ItemStack var54 = var63;
               var20.C_04C4.member_04C7 = var54;
               Matrix3x2fStack.pushMatrix();
               Matrix3x2fStack.translate(0.0F, 0.0F);
               int var102 = (int)(var3 + var7);
               int var55 = (int)(var5 + var9);
               int var56 = var102;
               ItemStack var57 = var63;
               Module_1A2A56.RusherhackImpl55(var1, var57, var56, var55);
               Matrix3x2fStack.popMatrix();
               var102 = 3 ^ 3;
               boolean var104 = true;
               int var58 = var102;
               var20.C_04C4.member_016A = (var58 != 0);
            }
            break;
         }

         var68 = var20.C_04C4;
      }

      Object var59 = null;
      var68.member_04C7 = (ItemStack)var59;
   }

   @Override
   public int getHeight(Font var1) {
      Rusherhack$147 var2 = this;
      float var10000 = 66.0F;
      int var10001 = (int)(var2 * RusherhackImpl33.RusherhackImpl14());
      int var10004 = 4 ^ 5;
      return var10001 + (4 ^ 5);
   }

   @Override
   public int getWidth(Font var1) {
      Rusherhack$147 var2 = this;
      float var10000 = 176.0F;
      return (int)(var2 * RusherhackImpl33.RusherhackImpl14());
   }

   public int C_00AA() {
      return Color.getRGB();
   }

   public Rusherhack$147(Module_1A2A56 var1, Predicate var2) {
      Predicate var3 = var2;
      Rusherhack$147 var4 = this;
      var4.C_04C4 = var1;
      this(var3);
   }

   private static IdentifierException elementCodec(IdentifierException var0) {
      return var0;
   }
}
