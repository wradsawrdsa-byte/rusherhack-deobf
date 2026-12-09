package org.rusherhack.client.impl;

import java.awt.Color;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_3965;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.BlockListSetting;
import org.rusherhack.client.impl.events.game.ì;
import org.rusherhack.client.impl.events.game.Ŭ;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;

public final class ɐ extends ToggleableModule {
   public static class_2338 ӗ;
   public static class_243 ц = null;
   private final BlockListSetting ə;

   public ɐ() {
      super(Á.Ӿ("\u0013\"520"), ModuleCategory.CLIENT);
      String var10003 = CommandProcessingSink.$("3%\u001e*\u001a:@");
      String var10004 = Á.Ӿ("$8)1.02%\"w%;(4,$");
      int var10005 = 3 >> 2;
      boolean var10007 = true;
      class_2248[] var4 = new class_2248[var10005];
      var10007 = true;
      this.ə = new BlockListSetting(var10003, var10004, var4);
      int var1 = 4 ^ 5;
      Setting[] var10001 = new Setting[4 ^ 5];
      boolean var2 = true;
      int var3 = 3 ^ 3;
      boolean var5 = true;
      var10001[var3] = this.ə;
      Module.registerSettings(var10001);
   }

   @Subscribe
   private void Э(Ŭ var1) {
      ӗ = ì.ͳ();
   }

   @Subscribe
   private void ã(EventRender3D var1) {
      Setting[] var4 = org.rusherhack.client.impl.ə.ʋ();
      if (Globals.mc.field_1765 != null) {
         class_239 var17 = Globals.mc.field_1765;
         if (Globals.mc.field_1765 instanceof class_3965) {
            class_3965 var5 = (class_3965)var17;
         }

         IRenderer3D var21 = EventRender3D.getRenderer();
         class_243 var18 = class_239.method_17784();
         IRenderer3D.begin(EventRender3D.getMatrixStack());
         float var12 = 0.3F;
         ColorUtils.transparency(Color.RED, var12);
         int var20 = Color.getRGB();
         class_243 var10008 = class_746.method_73189();
         class_243 var22 = class_243.method_1031(1.0, 0.0, 0.0);
         class_243 var19 = class_243.method_1031(1.0, 0.0, 1.0);
         class_243 var7 = class_243.method_1031(0.0, 0.0, 1.0);
         int var13 = var20;
         class_243 var14 = var7;
         class_243 var15 = var19;
         class_243 var16 = var22;
         IRenderer3D.drawQuad(var10008, var16, var15, var14, var13);
         IRenderer3D.end();
      }
   }

   @Subscribe
   private void Ӂ(EventUpdate var1) {
   }

   private static String a(byte[] var0) {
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
