package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_310;
import net.minecraft.class_418;
import net.minecraft.class_437;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.core.utils.Version;

public final class Module_812704 extends ToggleableModule {
   private final Timer Ϊ;
   private final NumberSetting<Float> C_03CE;
   private final BooleanSetting C_0171;
   private static final Map e = new HashMap(13);

   public Module_812704() {
      super(Version.$(",\r\u0019\u0017?\u001d\u001e\b\f\u000f\u0003"), Timer.$("\u000bM>W'Y>Q)Y&T3\u00188]9H+O$\u0018=P/VjA%Mj\\#]"), ModuleCategory.MISC);
      String var10007 = Version.$(")\u001d\f\f\u0005;\u0002\u0017\u001f\u001c\u001e");
      int var10008 = 2 & 5;
      boolean var10010 = true;
      this.C_0171 = new BooleanSetting(var10007, Boolean.valueOf((var10008 != 0)));
      this.C_03CE = new NumberSetting<>(Timer.$("|/T+A"), 0.0F, 0.0F, 10.0F);
      this.Ϊ = new Timer();
      int var10003 = 1;
      Setting[] var10001 = new Setting[2];
      var10003 = true;
      var10003 = 2 & 5;
      int var10005 = 1;
      var10001[var10003] = this.C_0171;
      var10005 = 3 & 5;
      var10001[3 & 5] = this.C_03CE;
      Module.registerSettings(var10001);
   }

   @Subscribe(stage = Stage.PRE)
   private void Rusherhack$41(EventUpdate var1) {
      label33: {
         int var4 = RusherhackImpl33.Ӆ();
         Module_812704 var5 = this;
         Timer var10000 = Globals.mc.field_1755 instanceof class_418;
         if (var4 != 0) {
            if (var10000 == false) {
               Timer.reset();
               return;
            }

            if (var4 == 0) {
               break label33;
            }

            var10000 = var5.Ϊ;
            Float var10002 = (Float)Setting.getValue();
            Timer.passed(Float.floatValue() * 1000.0F);
         }

         if (var10000 == false) {
            return;
         }

         class_746.method_7331();
         class_310.method_1507((class_437)null);
      }

      Timer.reset();
   }

   @Subscribe
   private void ShortListHudElementImpl4(org.rusherhack.client.impl.events.game.C_0448 var1) {
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         Version.$("!\u0002\rM\u001c\u0004\u001d\tX\f\fM W]\tTM!W]\tTM\"W]\t");
         int var10005 = 1;
         Object[] var10003 = new Object[3];
         var10005 = true;
         var10005 = 3 >> 2;
         boolean var10007 = true;
         ((Object[])var10005)[Globals.mc.field_1724] = (int)class_746.method_23317();
         int var10008 = 2 ^ 3;
         ((Object[])(2 ^ 3))[Globals.mc.field_1724] = (int)class_746.method_23318();
         boolean var10009 = true;
         ((Object[])2)[Globals.mc.field_1724] = (Object)(int)class_746.method_23321();
         Object[] var8 = var10003;
         ChatUtils.print(String.format((String)var10003, var8));
      }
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
