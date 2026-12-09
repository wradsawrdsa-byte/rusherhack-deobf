package org.rusherhack.client.impl;

import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.IdentifierException;
import net.minecraft.network.chat.Component;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public abstract class GlobalsImpl8 extends Screen implements Globals, INamed, IReferenceable {
   private Screen member_0210;
   private IGraphic ShortListHudElementImpl3;
   private final String GlobalsImpl8;
   private String Module_83DB6A;
   private static int Rusherhack$91;

   public void Rusherhack$42() {
      int var3 = RusherhackImpl42();
      Boolean var10001 = (Boolean)Setting.getValue();
      BooleanSetting var10002 = Boolean.booleanValue();
      if (var3 != 0) {
         if (var10002 == false) {
            return;
         }

         var10002 = member_0544.ModuleCommand$2;
         Boolean var10003 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var10002 != false) {
         org.rusherhack.client.impl.render.RenderImpl7.C_04D1();
         float var10005 = 0.0F;
         Minecraft.getWindow();
         org.rusherhack.client.impl.render.RenderImpl7.Rusherhack$57(Window.getGuiScaledWidth(), (float)Globals.mc, (float)Minecraft.getWindow(), Window.getGuiScaledHeight());
         org.rusherhack.client.impl.render.RenderImpl7.member_017B();
         Integer var10011 = (Integer)Setting.getValue();
         org.rusherhack.client.impl.render.RenderImpl7.method_0534(Integer.intValue());
      }
   }

   @Override
   public void init() {
      org.rusherhack.client.RusherhackImpl49.method_0537();
      C_04A0.elementCodec();
      int var10005 = 3 >> 1;
      ScaledElementBaseImpl.ListView$3((3 >> 1 != 0));
      super.init();
   }

   @Override
   public String getName() {
      return this.GlobalsImpl8;
   }

   public void member_0213(GuiGraphics var1, int var2, int var3, float var4) {
      float var14 = var4;
      org.rusherhack.client.RusherhackImpl49.method_0537();
      C_04A0.elementCodec();
      RenderContext var10003 = new RenderContext(var1, var14);
      double var10004 = var2;
      double var11 = var3;
      double var13 = var10004;
      ScaledElementBaseImpl.render(var10003, var13, var11);
   }

   public void member_015C(String var1) {
      String var9 = var1;
      GlobalsImpl8 var10 = this;
      String var8 = var9;
      var10.Module_83DB6A = var8;
   }

   public void R(IGraphic var1) {
      IGraphic var9 = var1;
      GlobalsImpl8 var10 = this;
      IGraphic var8 = var9;
      var10.ShortListHudElementImpl3 = var8;
   }

   public GlobalsImpl8(String var1, IGraphic var2) {
      String var13 = var1;
      GlobalsImpl8 var14 = this;
      Object var10001 = null;
      this(Component.literal(var13));
      String var10008 = Scrollbar.$("\u001c");
      String var9 = PlayerInput.$("b");
      String.replace(var10008, var9).GlobalsImpl8 = String.toLowerCase();
      String var10 = var13;
      var14.Module_83DB6A = var10;
      String var11 = var13;
      var14.ShortListHudElementImpl3 = var11;
      IGraphic var12 = var2;
      var14.member_0210 = var12;
   }

   @Override
   public String getDisplayName() {
      return this.Module_83DB6A;
   }

   @Override
   public String getReferenceKey() {
      Scrollbar.$(";U`O-N+Y \u0012kO");
      int var10003 = 5 >> 2;
      Object[] var10001 = new Object[5 >> 2];
      int var8 = 1;
      var8 = 5 >> 3;
      boolean var10005 = true;
      ((Object[])var8)[this] = (int)getName();
      Object[] var7 = var10001;
      return String.format((String)var10001, var7);
   }

   public float member_01E8() {
      return 1.0F;
   }

   @Override
   public void onClose() {
      org.rusherhack.client.RusherhackImpl49.method_0537();
      C_04A0.elementCodec();
      int var10003 = 3 >> 2;
      boolean var10005 = true;
      ScaledElementBaseImpl.ListView$3((var10003 != 0));
      Minecraft.setScreen(this.member_0210);
      Object var7 = null;
      this.member_0210 = (Screen)var7;
   }

   @Override
   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      GlobalsImpl8 var11 = this;
      C_0492();
      double var6 = MouseButtonEvent.x();
      double var8 = MouseButtonEvent.y();
      int var10 = MouseButtonEvent.button();
      MouseButtonEvent var5 = var1;
      org.rusherhack.client.RusherhackImpl49.method_0537();
      member_0468 var12 = C_04A0.elementCodec();
      boolean var10006 = ScaledElementBaseImpl.isHovered(var6, var8);
      if (var5 == false) {
         if (var10006) {
            boolean var10007 = RusherhackImpl11.mouseClicked(var6, var8, var10);
            if (var5 != false) {
               return (boolean)var12;
            }

            if (var10007) {
               int var10009 = 4 ^ 5;
               return true ^ true;
            }
         }

         var10006 = var11.mouseClicked(var1, var2);
      }

      return var10006;
   }

   @Override
   public boolean isPauseScreen() {
      int var3 = C_0492();
      if (this.member_0210 != null) {
         return Screen.isPauseScreen();
      }

      boolean var10002 = true;
      return false;
   }

   @Override
   public void resize(int var1, int var2) {
      int var5 = C_0492();
      int var6 = var2;
      GlobalsImpl8 var7 = this;
      GlobalsImpl8 var8 = var7;
      if (var5 == 0) {
         if (var7.member_0210 != null) {
            Screen.resize(var1, var6);
         }

         var8 = var7;
      }

      var8.resize(var1, var6);
   }

   @Override
   public void render(GuiGraphics var1, int var2, int var3, float var4) {
      int var7 = RusherhackImpl42();
      float var21 = var4;
      GlobalsImpl8 var22 = this;
      if (var7 != 0 && var22.member_0210 != null) {
         float var12 = var21;
         int var13 = var3;
         Object var14 = var2;
         Screen.renderBackground(var1, (int)var14, var13, var12);
         boolean var10005 = true;
         boolean var10006 = true;
         float var15 = var21;
         int var16 = -1;
         int var17 = -1;
         Screen.render(var1, var17, var16, var15);
      }

      Rusherhack$42();
      var1.render((GuiGraphics)var2, (int)var22, var3, var21);
      float var18 = var21;
      int var19 = var3;
      GlobalsImpl8 var20 = var22;
      member_0213((GuiGraphics)var2, (int)var20, var19, var18);
   }

   public void C_02B0(Screen var1) {
      int var4 = C_0492();
      Screen var10 = var1;
      var1 = this;
      if (var10 instanceof GlobalsImpl8) {
         var10 = ((GlobalsImpl8)var10).member_0210;
      }

      Screen var9 = var10;
      var1.member_0210 = var9;
   }

   public GlobalsImpl8(String var1) {
      String var2 = var1;
      GlobalsImpl8 var3 = this;
      this(var2, null);
   }

   @Override
   public void tick() {
      int var3 = RusherhackImpl42();
      GlobalsImpl8 var10000 = this;
      if (var3 != 0) {
         if (this.member_0210 != null) {
            Screen.tick();
         }

         var10000 = this;
      }

      var10000.tick();
   }

   @Override
   public boolean mouseDragged(MouseButtonEvent var1, double var2, double var4) {
      MouseButtonEvent var6 = var1;
      GlobalsImpl8 var7 = this;
      return var7.mouseDragged(var6, var2, var4);
   }

   public IGraphic reloadCommand() {
      return this.ShortListHudElementImpl3;
   }

   @Override
   public void renderBackground(GuiGraphics var1, int var2, int var3, float var4) {
   }

   @Override
   public boolean mouseReleased(MouseButtonEvent var1) {
      MouseButtonEvent var2 = var1;
      GlobalsImpl8 var3 = this;
      return var3.mouseReleased(var2);
   }

   public static void member_03A8(int var0) {
      Rusherhack$91 = var0;
   }

   public static int C_0492() {
      return Rusherhack$91;
   }

   public static int RusherhackImpl42() {
      int var0 = C_0492();
      return var0 == 0 ? 66 : 0;
   }

   static {
      if (RusherhackImpl42() == 0) {
         member_03A8(59);
      }
   }

   private static IdentifierException elementCodec(IdentifierException var0) {
      return var0;
   }

   private static String keyCodec(byte[] var0) {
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
