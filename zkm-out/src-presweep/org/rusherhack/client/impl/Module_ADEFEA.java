package org.rusherhack.client.impl;

import net.minecraft.class_151;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventTimerSpeed;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.system.IFieldRegistry$Accessor;
import org.rusherhack.client.api.system.IServerState;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Version;

public final class Module_ADEFEA extends ToggleableModule {
   private final BooleanSetting Ҳ;
   public static float C_0478 = 1.0F;
   private final NumberSetting<Float> Ǳ = NumberSetting.incremental(0.10000000149011612);

   @Override
   public String getMetadata() {
      return String.valueOf(C_0478);
   }

   @Override
   public boolean isListening() {
      int var10002 = 2 ^ 3;
      return true ^ true;
   }

   public Module_ADEFEA() {
      super(Version.$("9\u0011\u0000\u001d\u001f"), ContextAction.$("z\u0001L\u0014M\u0002\t\u0004YQ]\u0019LQN\u0010D\u0014"), ModuleCategory.WORLD);
      String var10004 = ContextAction.$("}!zQz\bG\u0012");
      int var10005 = 3 & 4;
      boolean var10007 = true;
      this.Ҳ = new BooleanSetting(var10004, Boolean.valueOf((var10005 != 0)));
      org.rusherhack.client.RusherhackImpl49.Ɣ();
      var10004 = Version.$("\u001e\b\b\u001d\t");
      IFieldRegistry$Accessor var7 = () -> C_0478;
      FieldRegistryImpl.registerField(this, var10004, var7);
      int var10006 = 1;
      Setting[] var9 = new Setting[2];
      var10006 = true;
      var10006 = 3 & 4;
      int var10008 = 1;
      var9[var10006] = this.Ǳ;
      var10008 = 2 ^ 3;
      var9[2 ^ 3] = this.Ҳ;
      Module.registerSettings(var9);
   }

   @Subscribe(stage = Stage.PRE)
   private void ĥ(EventRender2D var1) {
      String[] var4 = Ɛ.C_02B0();
      Module_ADEFEA var6 = this;
      if (var4 != null) {
         if (Globals.mc.field_1724 != null && Globals.mc.field_1687 != null) {
            EventTimerSpeed var5 = new EventTimerSpeed(1.0F);
            EventBus.post(var5);
            if (var4 != null) {
               C_0478 = EventTimerSpeed.getSpeed();
               label42:
               if (!EventTimerSpeed.shouldOverrideTimer()) {
                  BooleanSetting var10004 = ToggleableModule.isToggled();
                  if (var4 != null) {
                     if (var10004 == false) {
                        break label42;
                     }

                     var10004 = var6.Ҳ;
                     Boolean var10005 = (Boolean)Setting.getValue();
                     Boolean.booleanValue();
                  }

                  if (var10004 != false) {
                     C_0478 = IServerState.getTPS() / 20.0F;
                     if (var4 != null) {
                        break label42;
                     }
                  }

                  C_0478 = (Float)Setting.getValue() * Float.floatValue();
               }

               C_0478 = Math.max(C_0478, 0.01F);
            }

            return;
         }

         C_0478 = 1.0F;
      }
   }

   @Override
   public void onDisable() {
      C_0478 = 1.0F;
   }

   private static class_151 a(class_151 var0) {
      return var0;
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
