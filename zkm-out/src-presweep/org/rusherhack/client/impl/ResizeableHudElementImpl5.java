package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.class_1041;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3486;
import net.minecraft.class_636;
import net.minecraft.class_746;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.ResizeableHudElement;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;

public final class ResizeableHudElementImpl5 extends ResizeableHudElement {
   private final BooleanSetting ю;
   private final EnumSetting<C_00E3> Ǹ;
   private final BooleanSetting C_03BB;
   private double ý;
   private final EnumSetting<Ȧ> Ӱ = new EnumSetting<>(MathUtils.$("XSnG~OpOh_"), Ȧ.OFF);
   private static final Map p = new HashMap(13);

   @Override
   public void renderContent(RenderContext var1, double var2, double var4) {
      C_00E3 var8;
      ResizeableHudElementImpl5 var13;
      double var10004;
      label163: {
         var13 = this;
         Х.Rusherhack$110();
         C_00E3 var10002 = (C_00E3)Setting.getValue();
         var2 = (double)C_00E3.equals(C_00E3.X);
         var8 = var10002;
         Ȧ var10003 = (Ȧ)Setting.getValue();
         var10004 = (double)Ȧ.equals(Ȧ.OFF);
         if (var8 == null) {
            if (var10004 == 0) {
               var10004 = (double)(2 ^ 3);
               int var39 = 2 ^ 3;
               break label163;
            }

            var10004 = (double)0;
         }

         boolean var10006 = true;
      }

      double var3;
      class_332 var5;
      double var10;
      label157: {
         var3 = var10004;
         IRenderable2D.getRenderer();
         var37 = HudElement.getFontRenderer();
         Matrix3x2fStack var35 = RenderContext.pose();
         var5 = RenderContext.graphics();
         double var22 = var10 = IFontRenderer.getFontHeight();
         ((ResizeableHudElementImpl5)var37).ý = var22;
         Boolean var10010 = (Boolean)Setting.getValue();
         double var10011 = (double)Boolean.booleanValue();
         if (var8 == null) {
            if (var10011 == 0) {
               break label157;
            }

            var10011 = var2;
         }

         if (var10011 != 0) {
            class_1041 var9 = class_310.method_22683();
            HudElement.setStartX(class_1041.method_4486() / 2.0 + 11.0);
            int var10016 = class_1041.method_4502();
            boolean var10019 = true;
            double var43 = var10016 - 55 - (var3 != 0 ? var10 + 1.0 : 0.0);
            HudElement.setStartY(var13 - ӎ());
         }
      }

      Matrix3x2fStack.pushMatrix();
      double var10013 = (double)(3 ^ 3);
      int var10015 = 1;
      double var38 = var10013;
      PlayerUtils.getArmorStacks();
      Iterator var12 = List.iterator();

      while (true) {
         while (Iterator.hasNext()) {
            class_1799 var34 = (class_1799)Iterator.next();
            if (var8 != null) {
               return;
            }

            label144: {
               var40 = var2;
               if (var8 == null) {
                  if (var2 != 0) {
                     var40 = var38;
                     break label144;
                  }

                  var40 = (double)0;
               }

               boolean var10017 = true;
            }

            double var14;
            label168: {
               var14 = var40;
               var41 = var2;
               if (var8 == null) {
                  if (var2 == 0) {
                     var41 = var38;
                     break label168;
                  }

                  var41 = var3;
               }

               if (var8 == null) {
                  if (var41 != 0) {
                     var10015 = (int)var10;
                     int var10018 = 2 ^ 3;
                     var41 = (double)(var10015 + (2 ^ 3));
                     break label168;
                  }

                  var41 = (double)0;
               }

               boolean var46 = true;
            }

            double var15 = var41;
            Object var44 = class_1799.method_7960();
            var38 += 19;
            if (var8 == null) {
               if (var44 != 0) {
                  continue;
               }

               var44 = var5;
               double var24 = var15;
               double var25 = var14;
               class_332.method_51427(var34, (int)var25, (int)var24);
               double var26 = var15;
               double var27 = var14;
               class_1799 var28 = var34;
               class_332.method_51431(Globals.mc.field_1772, var28, (int)var27, (int)var26);
            }

            if (var8 == null) {
               if (var44 == 0) {
                  continue;
               }

               var44 = (int)(ItemUtils.getDurability(var34) * 100.0F);
            }

            Object var16 = var44;
            if (var8 == null) {
               if (var44 < 0) {
                  continue;
               }

               var44 = var13.Ӱ;
               Ȧ var47 = (Ȧ)Setting.getValue();
               Ȧ.equals(Ȧ.PERCENTAGE);
            }

            label115: {
               if (var8 == null) {
                  if (var44 != 0) {
                     var45 = String.valueOf((int)var16);
                     break label115;
                  }

                  var44 = var34;
                  class_1799.method_7936();
                  int var48 = var34 - class_1799.method_7919();
               }

               var45 = String.valueOf((int)var44);
            }

            String var17;
            double var49;
            double var51;
            label109: {
               var17 = var45;
               var51 = var2;
               if (var8 == null) {
                  if (var2 != 0) {
                     boolean var53 = true;
                     var49 = (double)(var14 + 8);
                     var51 = var37 - IFontRenderer.getStringWidth(var17) / 2.0;
                     break label109;
                  }

                  var51 = (double)19;
                  boolean var10021 = true;
               }

               var49 = (double)(var14 + var51);
               var51 = var2;
            }

            class_1799 var10020;
            if (var51 != false) {
               var51 = (double)var15 - var10 - 1.0;
               var10020 = var34;
            } else {
               boolean var10022 = true;
               var51 = (double)(var15 + 3);
               var10020 = var34;
            }

            int var29 = Ԛ.Ť(var10020);
            double var31 = var51;
            double var33 = var49;
            IFontRenderer.drawString(var17, var33, var31, var29);
            if (var8 != null) {
               break;
            }
         }

         Matrix3x2fStack.popMatrix();
         return;
      }
   }

   public ResizeableHudElementImpl5() {
      super(EnchantReference.$("\u0003C/^0"));
      this.Ǹ = new EnumSetting<>(EnchantReference.$("p:X1"), C_00E3.X);
      String var10003 = MathUtils.$("TIhD}TPI\u007fM");
      int var10006 = 2 ^ 3;
      (new BooleanSetting(var10003, true ^ true)).ю = BooleanSetting.setVisibility(() -> {
         C_00E3 var10001 = (C_00E3)Setting.getValue();
         return C_00E3.equals(C_00E3.X);
      });
      var10003 = EnchantReference.$("p7E-p&[7B6");
      var10006 = 4 ^ 5;
      (new BooleanSetting(var10003, true ^ true)).C_03BB = BooleanSetting.setVisibility(() -> {
         C_00E3 var10001 = (C_00E3)Setting.getValue();
         return C_00E3.equals(C_00E3.X);
      });
      double var7 = 9.0;
      this.ý = var7;
      HudElement.setDescription(MathUtils.$("HNy\u0006}TqIn\u0006hN}R<RtC<VpGeCn\u0006uU<EiTnCrRp_<QyGnOrA"));
      var10006 = 3 & 5;
      Setting[] var10004 = new Setting[3 & 5];
      int var12 = 1;
      var12 = 5 >> 3;
      boolean var10008 = true;
      var10004[var12] = this.C_03BB;
      Setting.addSubSettings(var10004);
      int var10007 = 1;
      Setting[] var10005 = new Setting[3];
      var10007 = true;
      var10007 = 2 & 5;
      int var10009 = 1;
      var10005[var10007] = this.Ӱ;
      var10009 = 5 >> 2;
      var10005[5 >> 2] = this.Ǹ;
      boolean var17 = true;
      var10005[2] = this.ю;
      IFeatureConfigurable.registerSettings(var10005);
   }

   @Override
   public double getWidth() {
      Setting[] var3 = Х.Rusherhack$110();
      C_00E3 var10001 = (C_00E3)Setting.getValue();
      if (C_00E3.equals(C_00E3.X)) {
         return 76.0;
      }

      IFeature var10003 = this;
      if (var3 == null) {
         var10003 = this.Ӱ;
         Ȧ var10004 = (Ȧ)Setting.getValue();
         if (Ȧ.equals(Ȧ.OFF)) {
            double var10005 = 0.0;
            return 19.0 + var10003;
         }
      }

      return 19.0 + ((ResizeableHudElementImpl5)var10003).ý;
   }

   @Override
   public double getHeight() {
      Setting[] var3 = Х.Rusherhack$110();
      C_00E3 var10001 = (C_00E3)Setting.getValue();
      if (C_00E3.equals(C_00E3.Y)) {
         return 76.0;
      }

      IFeature var10003 = this;
      if (var3 == null) {
         var10003 = this.Ӱ;
         Ȧ var10004 = (Ȧ)Setting.getValue();
         if (Ȧ.equals(Ȧ.OFF)) {
            double var10005 = 0.0;
            return 19.0 + var10003;
         }
      }

      return 19.0 + ((ResizeableHudElementImpl5)var10003).ý;
   }

   @Override
   public boolean shouldUpdateAlignment() {
      int var10000 = 3 ^ 3;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   private int ӎ() {
      Setting[] var3 = Х.Rusherhack$110();
      Boolean var10001 = (Boolean)Setting.getValue();
      I var10002 = Boolean.booleanValue();
      if (var3 == null) {
         if (var10002 == 0) {
            var10002 = 3 >> 2;
            boolean var20 = true;
            return var11;
         }

         var10002 = 0;
         boolean var10004 = true;
      }

      Object var4;
      var4 = var10002;
      label111:
      if (var3 == null) {
         label109:
         if (!class_746.method_68878()) {
            Object var15 = class_746.method_5777(class_3486.field_15517);
            if (var3 == null) {
               if (var15 == 0) {
                  if (var3 != null) {
                     break label111;
                  }

                  class_746.method_5669();
                  Math.min((int)Globals.mc.field_1724, class_746.method_5748());
                  if (!(Globals.mc.field_1724 < class_746.method_5748())) {
                     break label109;
                  }
               }

               var15 = 10;
               boolean var10006 = true;
            }

            var4 = var15;
         }

         class_746.method_5854();
      }

      class_746 var7 = Globals.mc.field_1724;
      class_746 var10 = Globals.mc.field_1724 instanceof class_1309;
      if (var3 == null) {
         if (var10 != false) {
            class_1309 var10003;
            label94: {
               class_1309 var5 = var7;
               var10003 = class_1309.method_5709();
               if (var3 == null) {
                  if (var10003 != false) {
                     var10003 = var5;
                     int var17 = (int)(class_1309.method_6063() + 0.5F);
                     boolean var10007 = true;
                     var17 /= 2;
                     break label94;
                  }

                  var10003 = false;
               }

               boolean var10005 = true;
            }

            class_1309 var8 = var10003;
            var10003 = var8;
            if (var3 == null) {
               boolean var22 = true;
               if (var8 > 30) {
                  boolean var21 = true;
                  var8 = 30;
               }

               var10003 = (int)Math.ceil((double)var8 / 10.0);
            }

            class_1309 var9 = var10003;
            var10003 = var8;
            if (var3 == null) {
               if (var8 == false) {
                  class_636 var25 = Globals.mc.field_1761;
                  boolean var19 = class_636.method_2908();
                  if (var3 != null) {
                     return (int)var25;
                  }

                  if (var19) {
                     var9 = 3 >> 1;
                  }
               }

               boolean var23 = true;
               int var14 = var4 + 10 * var9;
               var23 = true;
               var10003 = var14 - 10;
            }

            return (int)var10003;
         }

         var10 = Globals.mc.field_1724;
         class_746.method_68878();
      }

      if (var3 == null) {
         if (var10 != false) {
            boolean var16 = true;
            return -16;
         }

         var10 = (class_746)var4;
      }

      return (int)var10;
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static String e(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
