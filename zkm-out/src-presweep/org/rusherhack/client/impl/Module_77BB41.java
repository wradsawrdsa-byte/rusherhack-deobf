package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import net.minecraft.class_151;
import org.rusherhack.client.api.events.client.chat.EventChatMessage;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.core.utils.Pair;

public final class Module_77BB41 extends ToggleableModule {
   private final StringSetting ArgImpl3;
   private final BooleanSetting R;
   private final BooleanSetting Rusherhack$25;
   private final BooleanSetting U;
   private final BooleanSetting RusherhackImpl35;
   private final BooleanSetting Ǖ;
   private final BooleanSetting Rusherhack$99;
   private final StringSetting C_027A;
   private final String C_00AA;
   private static final Map e = new HashMap(13);

   public Module_77BB41() {
      super(Pair.$("\u000bA)]\tY8L&M"), CommandException.$("SOfU\u007f[fSq[~Vk\u001as^vI2NwBf\u001afU2C}O`\u001aqRsN2WwIa[u_a"), ModuleCategory.CHAT);
      String var10010 = Pair.$("\u000b\\;]'D");
      String var10011 = CommandException.$("WTsX~_2Nz_2[pS~SfC2N}\u001agIw\u001aqOaN}W2NwBf");
      int var10012 = 3 & 4;
      boolean var10014 = true;
      this.Ǖ = new BooleanSetting(var10010, var10011, Boolean.valueOf((var10012 != 0)));
      this.C_027A = new StringSetting(Pair.$("\u001cL0]"), "rusherhack");
      String var10008 = CommandException.$("hsTvU\u007f");
      String var10009 = Pair.$("h8Y-G,\t)\t:H&M'DhG=D*L:\t)]h] LhL&MhF.\t1F=[hD-Z;H/L");
      int var24 = 3 & 4;
      boolean var26 = true;
      this.Rusherhack$99 = new BooleanSetting(var10008, var10009, Boolean.valueOf((var24 != 0)));
      String var10007 = CommandException.$("j`_tSj");
      int var15 = 5 >> 3;
      boolean var25 = true;
      this.Rusherhack$25 = new BooleanSetting(var10007, Boolean.valueOf((var15 != 0)));
      String var10006 = Pair.$("\u001b\\.O!Q");
      int var23 = 4 ^ 5;
      this.RusherhackImpl35 = new BooleanSetting(var10006, true ^ true);
      String var10005 = CommandException.$("P_fMw_|");
      int var8 = 3 ^ 3;
      boolean var16 = true;
      this.R = new BooleanSetting(var10005, Boolean.valueOf((var8 != 0)));
      String var10004 = Pair.$("z-Y)[)]'[");
      int var13 = 3 & 5;
      this.U = new BooleanSetting(var10004, true & true);
      (new StringSetting(CommandException.$("iwJsHsN}H2NwBf"), Pair.$("U"))).ArgImpl3 = StringSetting.setVisibility(this.U::getValue);
      this.C_00AA = "ʳᵘˢʰᵉʳʰᵃᶜᵏ";
      int var1 = 3 >> 1;
      Setting[] var10002 = new Setting[3 >> 1];
      boolean var2 = true;
      int var3 = 2 & 5;
      boolean var9 = true;
      var10002[var3] = this.C_027A;
      Setting.addSubSettings(var10002);
      int var5 = 5 >> 2;
      Setting[] var10003 = new Setting[5 >> 2];
      boolean var6 = true;
      int var7 = 5 >> 3;
      boolean var14 = true;
      var10003[var7] = this.ArgImpl3;
      Setting.addSubSettings(var10003);
      boolean var10 = true;
      Setting[] var4 = new Setting[6];
      boolean var11 = true;
      int var12 = 3 >> 2;
      boolean var17 = true;
      var4[var12] = this.Ǖ;
      int var18 = 3 >> 1;
      var4[3 >> 1] = this.Rusherhack$99;
      boolean var19 = true;
      var4[2] = this.Rusherhack$25;
      boolean var20 = true;
      var4[3] = this.RusherhackImpl35;
      boolean var21 = true;
      var4[4] = this.R;
      boolean var22 = true;
      var4[5] = this.U;
      Module.registerSettings(var4);
   }

   private String C_0236() {
      String var3;
      label31: {
         var3 = Module_A8CD24.i();
         Boolean var10001 = (Boolean)Setting.getValue();
         if (var3 == null) {
            if (Boolean.booleanValue()) {
               String var10003 = (String)Setting.getValue();
               break label31;
            }

            Objects.requireNonNull(this);
         }

         String var4 = "ʳᵘˢʰᵉʳʰᵃᶜᵏ";
      }

      Boolean var5 = (Boolean)Setting.getValue();
      Random var10004 = Boolean.booleanValue();
      if (var3 == null) {
         if (var10004 == 0) {
            return var5 + "";
         }

         var10004 = new Random();
         boolean var10007 = true;
         Random.nextInt(10000);
      }

      return var5 + " " + var10004;
   }

   @Subscribe
   private void C_0104(EventChatMessage var1) {
      String var4 = Module_A8CD24.i();
      Module_77BB41 var5 = this;
      String var10001 = EventChatMessage.getMessage();
      if (var4 == null) {
         if (String.startsWith(CommandException.$("1"))) {
            return;
         }

         EventChatMessage.getMessage();
      }

      String var10003;
      label51: {
         var12 = var10001;
         Boolean var10002 = (Boolean)Setting.getValue();
         if (var4 == null) {
            if (!Boolean.booleanValue()) {
               var10003 = Pair.$("\t");
               break label51;
            }

            Setting.getValue();
         }

         var10003 = " " + String.trim() + " ";
      }

      Object var6 = var10003;
      Boolean var10004 = (Boolean)Setting.getValue();
      BooleanSetting var10005 = Boolean.booleanValue();
      if (var4 == null) {
         if (var10005 != false) {
            CommandException.$("2");
            String var11 = var6 + C_0236() + var6;
            var12 = String.replace((CharSequence)var5, var11);
         }

         var10005 = var5.Rusherhack$25;
         Boolean var10006 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var4 == null) {
         if (var10005 != false) {
            var12 = C_0236() + var6 + var12;
         }

         var10005 = var5.RusherhackImpl35;
         Boolean var13 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var10005 != false) {
         var12 = var6 + var5 + C_0236();
      }

      EventChatMessage.setMessage(var12);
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
