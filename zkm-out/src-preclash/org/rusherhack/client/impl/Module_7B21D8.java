package org.rusherhack.client.impl;

import java.io.File;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.IdentifierException;
import net.minecraft.client.gui.GuiGraphics;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.player.EventInteract;
import org.rusherhack.client.api.events.player.EventInteract$Action;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.graphic.TextureGraphic;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;

public final class Module_7B21D8 extends ToggleableModule {
   private final NumberSetting<Float> Module_646CB5;
   private final NumberSetting<Float> C_0450;
   private final NumberSetting<Integer> ListItemContent$4;
   private int field_0539;
   private final C_0207 field_01D3;
   private final BooleanSetting member_054A;
   private static final File member_0526;
   private TextureGraphic member_00EE;
   private static final Map e = new HashMap(13);

   public Module_7B21D8() {
      super(
         ItemReference.$("`\u001f\\\u001bI\u0004C\u0013Z\u0005"),
         PlayerMessage.$(" (\u001c,\t3\u0003$\u001a2H'\u001a.\u0005a+ \u0004-H.\u000ea,4\u001c8"),
         ModuleCategory.RENDER
      );
      String var10010 = ItemReference.$("|\u001fE\u0013");
      boolean var10013 = true;
      Integer var10011 = 15;
      int var10014 = 3 >> 1;
      Integer var10012 = 3 >> 1;
      boolean var10015 = true;
      this.ListItemContent$4 = new NumberSetting<>(var10010, var10011, var10012, 20);
      this.C_0450 = new NumberSetting<>(PlayerMessage.$("\u0012\u000b \u0004$"), 1.0F, 0.5F, 5.0F);
      String var10008 = ItemReference.$("%G\u0003F\u0012");
      int var22 = 4 ^ 5;
      this.member_054A = new BooleanSetting(var10008, true ^ true);
      this.Module_646CB5 = new NumberSetting<>(PlayerMessage.$(">.\u00044\u0005$"), 1.0F, 0.0F, 1.0F);
      C_0207 var10004 = new C_0207();
      int var10005 = 3 >> 2;
      int var10007 = 1;
      int var20 = 3 & 5;
      var10004.field_01D3 = C_0207.member_0404((var10005 != 0), true & true);
      Module_7B21D8 var7 = this;
      ((Module_7B21D8)null).member_00EE = var7;
      int var10 = 4 ^ 5;
      Setting[] var10002 = new Setting[4 ^ 5];
      boolean var11 = true;
      int var12 = 3 >> 2;
      boolean var10006 = true;
      var10002[var12] = this.Module_646CB5;
      Setting.addSubSettings(var10002);
      int var13 = 1;
      Setting[] var10003 = new Setting[3];
      var13 = true;
      var13 = 3 ^ 3;
      var10007 = true;
      var10003[var13] = this.ListItemContent$4;
      var10007 = 2 ^ 3;
      var10003[2 ^ 3] = this.C_0450;
      boolean var19 = true;
      var10003[2] = this.field_01D3;
      Module.registerSettings(var10003);

      try {
         String var16 = ItemReference.$(
            "Z\u0003[\u001eM\u0004@\u0017K\u001d\u0007\u0011Z\u0017X\u001eA\u0015[YE\u001f[\u0015\u0007\u001eA\u0002E\u0017Z\u001dM\u0004\u0006\u0006F\u0011"
         );
         boolean var10009 = true;
         boolean var21 = true;
         TextureGraphic var8 = new TextureGraphic(var16, 32, 32);
         this.member_00EE = var8;
      } catch (Throwable var9) {
         Module.getLogger();
         ILog.error(PlayerMessage.$(". \u0001-\r%H5\u0007a\u0004.\t%H)\u00015\u0005 \u001a*\r3H&\u001a \u0018)\u0001\""));
      }
   }

   @Override
   public void onEnable() {
      int var10001 = 5 >> 3;
      boolean var10003 = true;
      int var7 = var10001;
      this.field_0539 = var7;
   }

   @Subscribe(priority = -420)
   private void ResizeableWindowImpl8(EventRender2D var1) {
      String var4 = field_0370.member_0547();
      EventRender2D var21 = var1;
      Module_7B21D8 var22 = this;
      Module_7B21D8 var23 = var22;
      if (var4 != null) {
         if (var22.member_00EE == null) {
            return;
         }

         var23 = var22;
      }

      EventRender2D var24 = var23.field_0539;
      if (var4 != null) {
         if (var23.field_0539 <= 0) {
            return;
         }

         int var10004 = 4 ^ 5;
         int var13 = var22.field_0539 - (4 ^ 5);
         var22.field_0539 = var13;
         var24 = var21;
         EventRender2D.getMatrixStack();
         Matrix3x2fStack.pushMatrix();
         RusherHackAPI.getRenderer2D();
         IRenderer2D.begin(EventRender2D.getGraphics());
         EventRender2D.getMatrixStack();
         Float var10007 = (Float)Setting.getValue();
         Float.floatValue();
         Matrix3x2fStack.scale((Float)Setting.getValue(), Float.floatValue());
         EventRender2D.getGraphics();
         GuiGraphics.guiWidth();
      }

      float var25 = (float)var24 / 2.0F;
      float var10001 = 8.0F;
      float var10002 = var22.C_0450 - (Float)Setting.getValue() * Float.floatValue();
      float var10003 = 1.0F;
      double var5 = var22.C_0450 * ((Float)Setting.getValue() / Float.floatValue()) - 0.5;
      EventRender2D.getGraphics();
      float var10006 = GuiGraphics.guiHeight() / 2.0F;
      float var26 = 8.0F;
      float var10008 = var22.C_0450 - (Float)Setting.getValue() * Float.floatValue();
      float var10009 = 1.0F;
      double var7 = var22.C_0450 * ((Float)Setting.getValue() / Float.floatValue()) - 0.5;
      RusherHackAPI.getRenderer2D();
      double var14 = 16.0;
      double var16 = 16.0;
      double var18 = var7;
      double var20 = var5;
      IRenderer2D.drawGraphicRectangle(var22.member_00EE, var20, var18, var16, var14);
      RusherHackAPI.getRenderer2D();
      IRenderer2D.end();
      EventRender2D.getMatrixStack();
      Matrix3x2fStack.popMatrix();
   }

   static {
      File var10001 = new File();
      this(Path.toFile(), ItemReference.$("`\u001f\\\u001bI\u0004C\u0013Z\u0005"));
      member_0526 = var10001;
   }

   @Subscribe
   public void Rusherhack$157(EventInteract var1) {
      String var4 = field_0370.member_0547();
      Module_7B21D8 var10 = this;
      if (EventInteract.getAction() == EventInteract$Action.ATTACK) {
         BooleanSetting var10003 = C_0207.f(EventInteract.getTargetEntity());
         if (var4 != null) {
            if (var10003 == false) {
               return;
            }

            var10003 = var10.member_054A;
            Boolean var10004 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var10003 != false) {
         }

         Integer var10005 = (Integer)Setting.getValue();
         int var9 = Integer.intValue();
         ((Module_7B21D8)var10005).field_0539 = var9;
      }
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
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
