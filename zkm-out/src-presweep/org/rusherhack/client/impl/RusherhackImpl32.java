package org.rusherhack.client.impl;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.class_1041;
import net.minecraft.class_151;
import net.minecraft.class_310;
import net.minecraft.class_332;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.IScissorable;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.system.IRusherHackRegistry;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.ElementHandlerBase;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public final class RusherhackImpl32 extends Ҋ {
   public final HashMap<ModuleCategory, C_00F0> ơ;
   private ScaledElementBaseImpl C_0109;
   private C_00F0 e;
   private static final Map l = new HashMap(13);

   public void Module_BFD738(C_00F0 var1, RenderContext var2, double var3, double var5) {
      RenderContext var7 = var2;
      RusherhackImpl32 var8 = this;
      var8.renderElement(var1, var7, var3, var5);
   }

   public boolean Rusherhack$115(C_00F0 var1, double var2, double var4) {
      C_00F0 var6 = var1;
      RusherhackImpl32 var7 = this;
      if (var6 == var7.Ȃ) {
         int var8 = 4 ^ 5;
         return true ^ true;
      } else {
         boolean var10002 = true;
         return false;
      }
   }

   @Override
   public boolean keyTyped(int var1, int var2, int var3) {
      int var6 = Ҋ.Rusherhack$13();
      RusherhackImpl32 var7 = this;
      boolean var8;
      boolean var10000 = var8 = var7.keyTyped(var1, var2, var3);
      if (var6 != 0) {
         if (!var10000) {
            var8 = ScaledElementBaseImpl.keyTyped(var1, var2, var3);
         }

         var10000 = var8;
      }

      return var10000;
   }

   @Override
   public boolean isElementHovered(ElementBase var1, double var2, double var4) {
      ElementBase var15 = var1;
      C_00F0 var10001 = (C_00F0)var15;
      double var12 = var4;
      double var14 = var2;
      return Rusherhack$115(var10001, var14, var12);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public void initialize() {
      RusherhackImpl32 var5 = this;
      Ҋ.Rusherhack$13();
      HashMap var10002 = var5.ơ;
      HashMap.clear();
      RusherhackImpl13();
      HashMap var3 = var10002;
      org.rusherhack.client.RusherhackImpl49.Ū();
      FeatureManagerImpl.ListItemContent$3();
      Object var4 = List.iterator();

      while (true) {
         Object var10009;
         label78: {
            label94: {
               while (true) {
                  C_00F0 var10014;
                  if (Iterator.hasNext()) {
                     var11 = (IModule)Iterator.next();
                     Boolean var10008 = (Boolean)Setting.getValue();
                     if (var3 == false) {
                        break label78;
                     }

                     var10009 = Boolean.booleanValue();
                     if (var3 == false) {
                        break;
                     }

                     if (var10009 != 0) {
                        HashMap.get(IModule.getCategory());
                        break label78;
                     }

                     var10009 = org.rusherhack.client.RusherhackImpl49.EventCancellable$4;
                     org.rusherhack.client.RusherhackImpl49.Ū();
                     if (var3 == false) {
                        break label78;
                     }

                     if (!FeatureManagerImpl.О(var11)) {
                        break label94;
                     }

                     IModule.getCategory();
                     if (var3 == false) {
                        break label78;
                     }

                     if (!ModuleCategory.isDefaultCategory()) {
                        break label94;
                     }

                     if (var5.e == null) {
                        continue;
                     }

                     var10014 = var5.e;
                     PanelBase.addItem(var11);
                     if (var3 != false) {
                        continue;
                     }
                  } else {
                     HashMap.values();
                     Collection.iterator();
                  }

                  var4 = var10014;
                  Iterator.hasNext();
                  break;
               }

               while (var10009 != 0) {
                  var10009 = var4;
                  C_00F0 var12 = (C_00F0)Iterator.next();
                  if (var3 == false) {
                     return;
                  }

                  C_00F0.sort();
                  Iterator.hasNext();
               }

               boolean var13 = true;
               RusherhackImpl55 var10 = new RusherhackImpl55(2);
               var5.C_0109 = var10;
               return;
            }

            HashMap.get(IModule.getCategory());
         }

         PanelBase.addItem(var11);
         var10009 = var4;
      }
   }

   public RusherhackImpl32(Մ var1) {
      Մ var10 = var1;
      RusherhackImpl32 var11 = this;
      this(var10);
      var11.ơ = new HashMap<>();
      Object var8 = null;
      var11.e = (C_00F0)var8;
      Object var9 = null;
      var11.C_0109 = (ScaledElementBaseImpl)var9;
   }

   @Override
   public void renderElement(ElementBase var1, RenderContext var2, double var3, double var5) {
      RenderContext var17 = var2;
      C_00F0 var10001 = (C_00F0)var1;
      double var13 = var5;
      double var15 = var3;
      RenderContext var16 = var17;
      Module_BFD738(var10001, var16, var15, var13);
   }

   @Override
   public void tick() {
      super.tick();
      ScaledElementBaseImpl.tick();
   }

   @Override
   public void renderElements(RenderContext var1, double var2, double var4) {
      int var8;
      RusherhackImpl32 var14;
      label82: {
         var8 = Ҋ.Rusherhack$13();
         var14 = this;
         Boolean var10001 = (Boolean)Setting.getValue();
         BooleanSetting var10002 = Boolean.booleanValue();
         if (var8 != 0) {
            if (var10002 == false) {
               break label82;
            }

            var10002 = Մ.ModuleCommand$2;
            Boolean var10003 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         label77:
         if (var10002 == false) {
            float var9 = Ҋ.getScale();
            org.rusherhack.client.impl.render.RenderImpl7.C_04D1();
            Iterator var10 = List.iterator();

            while (Iterator.hasNext()) {
               C_00F0 var11 = (C_00F0)Iterator.next();
               if (var8 == 0) {
                  break label77;
               }

               if (ElementHandlerBase.isEnabled(var11)) {
                  float var12 = (float)ElementBase.getX() * var9;
                  float var13 = (float)ElementBase.getY() * var9;
                  float var26 = (float)C_00F0.getWidth() * var9;
                  float var15 = (float)C_00F0.getHeight() * var9;
                  org.rusherhack.client.impl.render.RenderImpl7.Rusherhack$57(var12, var13, var12 + var26, var13 + var15);
               }
            }

            org.rusherhack.client.impl.render.RenderImpl7.Ż();
            Integer var10009 = (Integer)Setting.getValue();
            org.rusherhack.client.impl.render.RenderImpl7.Դ(Integer.intValue());
         }
      }

      IRenderer2D var28 = IRenderable2D.getRenderer();
      IFontRenderer var29 = PanelHandlerBase.getFontRenderer();
      class_332 var31 = RenderContext.graphics();
      Matrix3x2fStack var32 = RenderContext.pose();
      C_00F0 var20 = Ҋ.GlobalsImpl(var2, var4);
      ((Ҋ)var1).Ȃ = var20;
      IFontRenderer var21 = var29;
      IRenderer2D.begin(var31, var21);
      Boolean var10010 = (Boolean)Setting.getValue();
      IFontRenderer.setDefaultShadowState(Boolean.booleanValue());
      PanelHandlerBase.getElements();
      Iterator var33 = List.iterator();

      while (true) {
         while (Iterator.hasNext()) {
            C_00F0 var27 = (C_00F0)Iterator.next();
            if (var8 == 0) {
               return;
            }

            IRenderable2D var10016 = ElementHandlerBase.isEnabled(var27);
            if (var8 != 0) {
               if (var10016 == false) {
                  continue;
               }

               var10016 = var14;
               double var22 = var4;
               double var24 = var2;
               RenderContext var25 = var1;
               Module_BFD738(var27, var25, var24, var22);
               Boolean var10018 = (Boolean)Setting.getValue();
               Boolean.booleanValue();
            }

            if (var8 != 0) {
               if (var10016 == false) {
                  continue;
               }

               var10016 = var27;
               C_00F0.Ӄ();
            }

            if (var10016 != false) {
               Matrix3x2fStack.pushMatrix();
               float var10020 = (float)ElementBase.getX();
               Matrix3x2fStack.translate((float)var27, (float)ElementBase.getY());
               double var10028 = 0.0;
               double var10029 = 13.0;
               IScissorable.scissorBox((double)var27, C_00F0.getWidth(), (double)var27, C_00F0.getHeight() - 12.0 - 1.0);
               int var34 = C_00F0.ResizeableWindowImpl();
               PanelItemBaseImpl var30 = C_00F0.ƿ();
               double var10031 = 0.0;
               IRenderer2D.drawRectangle(C_00F0.getWidth(), (double)var30, PanelItemBaseImpl.ü(), var27 - ElementBase.getY(), var34);
               double var10033 = 0.0;
               PanelItemBaseImpl.ü();
               int var10039 = 2 ^ 3;
               double var10036 = var30 + PanelItemBaseImpl.getHeight(true ^ true);
               double var10037 = var27 - ElementBase.getY();
               IRenderer2D.drawRectangle((double)var27, C_00F0.getWidth(), (double)var27, C_00F0.getHeight(), var34);
               IScissorable.popScissorBox();
               Matrix3x2fStack.popMatrix();
               if (var8 != 0) {
                  continue;
               }
               break;
            }
         }

         IRenderer2D.end();
         return;
      }
   }

   @Override
   public void render(RenderContext var1, double var2, double var4) {
      RusherhackImpl32 var11 = this;
      var11.render(var1, var2, var4);
      IRenderer2D var9 = IRenderable2D.getRenderer();
      IFontRenderer var10 = PanelHandlerBase.getFontRenderer();
      Ҋ.Rusherhack$13();
      Matrix3x2fStack var20 = RenderContext.pose();
      Matrix3x2fStack.pushMatrix();
      Matrix3x2fStack.translate(0.0F, 0.0F);
      class_332 var10011 = RenderContext.graphics();
      IFontRenderer var16 = var10;
      IRenderer2D.begin(var10011, var16);
      Boolean var10010 = (Boolean)Setting.getValue();
      IFontRenderer.setDefaultShadowState(Boolean.booleanValue());
      Boolean var8 = var10010;
      if (var8 != false) {
         double var17 = var4;
         double var19 = var2;
         ScaledElementBaseImpl.render(var1, var19, var17);
         if (!ScaledElementBaseImpl.TextHudElementImpl13()) {
            int var10015 = 5 >> 2;
            ScaledElementBaseImpl.ListView$3((5 >> 2 != 0));
         }

         IRenderer2D.end();
         Matrix3x2fStack.popMatrix();
      }
   }

   private void RusherhackImpl13() {
      int var3 = Ҋ.ж();
      RusherhackImpl32 var6 = this;
      ModuleCategory.getCategories();
      Iterator var4 = List.iterator();

      while (Iterator.hasNext()) {
         ModuleCategory var5;
         C_00F0 var12;
         if ((var5 = (ModuleCategory)Iterator.next()).equals(ModuleCategory.EXTERNAL)) {
            C_00F0 var11 = var12 = new C_0254(var6, var6);
            var6.e = var11;
         } else {
            var12 = Ҋ.RusherhackImpl10(ModuleCategory.getName());
         }

         label36: {
            boolean var10004 = ModuleCategory.isDefaultCategory();
            if (var3 == 0) {
               if (var10004) {
                  break label36;
               }

               if (var3 != 0) {
                  continue;
               }

               var10004 = var5.equals(ModuleCategory.EXTERNAL);
            }

            if (!var10004) {
               int var10005 = 5 >> 3;
               boolean var10007 = true;
               PanelBase.setVisible((var10005 != 0));
            }
         }

         HashMap.put(var5, var12);
         PanelHandlerBase.addPanel(var12);
         RusherHackAPI.getRegistry();
         IRusherHackRegistry.register(var12);
      }
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      int var8 = Ҋ.Rusherhack$13();
      int var9 = var5;
      RusherhackImpl32 var10 = this;
      if (ScaledElementBaseImpl.mouseClicked(var1, var3, var9)) {
         int var10001 = 2 ^ 3;
         var10.mouseClicked(-1.0, -1.0, var9);
         boolean var10003 = true;
         return (var10001 != 0);
      } else {
         return var10.mouseClicked(var1, var3, var9);
      }
   }

   public void У(ScaledElementBaseImpl var1) {
      ScaledElementBaseImpl var9 = var1;
      RusherhackImpl32 var10 = this;
      ScaledElementBaseImpl var8 = var9;
      var10.C_0109 = var8;
   }

   @Override
   public boolean charTyped(char var1) {
      int var4 = Ҋ.Rusherhack$13();
      RusherhackImpl32 var5 = this;
      boolean var6;
      boolean var10000 = var6 = var5.charTyped(var1);
      if (var4 != 0) {
         if (!var10000) {
            var6 = ScaledElementBaseImpl.charTyped(var1);
         }

         var10000 = var6;
      }

      return var10000;
   }

   @Override
   public void setDefaultPositions() {
      RusherhackImpl32 var4 = this;
      Ҋ.ж();
      class_1041 var10002 = class_310.method_22683();
      float var18 = class_1041.method_4506() / 1080.0F;
      class_1041 var3 = var10002;
      class_310.method_22683();
      int var19 = (int)(class_1041.method_4489() / (2.0F * var18));
      int var10006 = 1;
      ModuleCategory[] var10004 = new ModuleCategory[8];
      var10006 = true;
      var10006 = 5 >> 3;
      int var10008 = 1;
      var10004[var10006] = ModuleCategory.CHAT;
      var10008 = 5 >> 2;
      var10004[5 >> 2] = ModuleCategory.COMBAT;
      int var37 = 1;
      var10004[2] = ModuleCategory.MISC;
      var37 = true;
      var10004[3] = ModuleCategory.MOVEMENT;
      var37 = true;
      var10004[4] = ModuleCategory.PLAYER;
      var37 = true;
      var10004[5] = ModuleCategory.RENDER;
      var37 = true;
      var10004[6] = ModuleCategory.WORLD;
      var37 = true;
      var10004[7] = ModuleCategory.CLIENT;
      ModuleCategory[] var5 = var10004;
      int var30 = var10004.length;
      boolean var10007 = true;
      float var31 = var30 * 95;
      double var6 = (Float)Setting.getValue() * Float.floatValue();
      var6 = Math.max(0.0, (var19 - var6) / 2.0);
      double var8 = 50.0;
      ModuleCategory[] var20 = var5;
      int var10 = var5.length;
      HashMap var34 = 2 & 5;
      var37 = true;
      HashMap var11 = var34;

      while (true) {
         if (!(var34 < var10)) {
            var35 = (C_00F0)HashMap.get(ModuleCategory.CLIENT);
            break;
         }

         ModuleCategory var23 = var20[var11];
         var34 = var4.ơ;
         var35 = (C_00F0)HashMap.get(var23);
         if (var3 != false) {
            break;
         }

         C_00F0 var12 = var35;
         var37 = 5 >> 2;
         int var10011 = 2 ^ 3;
         ElementBase.setX(var6);
         ElementBase.setY((double)var12);
         boolean var10015 = true;
         C_00F0.Module_C30314((boolean)var8);
         boolean var10014 = true;
         PanelBase.setVisible((boolean)var12);
         var11++;
         var6 = var10011 + 95.0;
      }

      C_00F0 var21 = var35;
      double var28 = var6;
      ElementBase.getY();
      var8 = var21 + C_00F0.getHeight() + 3.0;
      HashMap.entrySet();
      Iterator var24 = Set.iterator();

      while (Iterator.hasNext()) {
         Entry var29 = (Entry)Iterator.next();
         ModuleCategory var45 = (ModuleCategory)Entry.getKey();
         Entry var46 = ModuleCategory.isDefaultCategory();
         if (var3 == false) {
            if (var46 != false) {
               continue;
            }

            var46 = var29;
            var21 = (C_00F0)Entry.getValue();
            if (var3 != false) {
               continue;
            }

            ((ModuleCategory)Entry.getKey()).equals(ModuleCategory.EXTERNAL);
         }

         if (var46 != false) {
            int var10018 = 3 >> 1;
            C_00F0.Module_C30314((3 >> 1 != 0));
         }

         ElementBase.setX(var28);
         ElementBase.setY((double)var21);
         var8 = var21 + (C_00F0.getHeight() + 3.0);
      }

      int var17 = 2 ^ 3;
      var4.positionsInitialized = (var17 != 0);
      if (!Setting.ResizeableWindowImpl3()) {
         Ҋ.Ū(++var3);
      }
   }

   @Override
   public boolean consumeMouseClick(double var1, double var3, int var5) {
      int var6 = var5;
      RusherhackImpl32 var7 = this;
      return var7.consumeMouseClick(var1, var3, var6);
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
