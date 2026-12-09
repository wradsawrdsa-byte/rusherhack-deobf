package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_638;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.client.api.utils.objects.PlayerInput$Builder;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public final class ħ extends ToggleableModule {
   private final BooleanSetting ԛ;
   private final BooleanSetting ř;
   private boolean Ӄ;
   private static final Map e = new HashMap(13);

   public ħ() {
      super(
         WindowContentHandlerBase.$("*$\b.\u00150\b"),
         org.rusherhack.client.impl.render.ԡ.Ǥ("\u0012@5E+\u0015/]=[xZ6\u0015,]=\u0015=Q?PxZ>\u0015:Y7V3F"),
         ModuleCategory.MOVEMENT
      );
      String var10006 = WindowContentHandlerBase.$("5+\u0016<)5\b,\u00141\u0013+\u001d");
      String var10007 = org.rusherhack.client.impl.render.ԡ.Ǥ("\u0017[4Lx_-X(\u0015/]=[xF(G1[,\\6R");
      int var10010 = 2 ^ 3;
      this.ԛ = new BooleanSetting(var10006, var10007, true ^ true);
      String var10005 = WindowContentHandlerBase.$("))\u001b'\t");
      var10006 = org.rusherhack.client.impl.render.ԡ.Ǥ("\u007f-X(\u0015>G7XxF4T:F");
      int var10009 = 5 >> 2;
      this.ř = new BooleanSetting(var10005, var10006, Boolean.valueOf((5 >> 2 != 0)));
      int var10003 = 1;
      Setting[] var10001 = new Setting[2];
      var10003 = true;
      var10003 = 3 ^ 3;
      boolean var3 = true;
      var10001[var10003] = this.ԛ;
      int var4 = 3 & 5;
      var10001[3 & 5] = this.ř;
      Module.registerSettings(var10001);
   }

   @Subscribe
   private void ʤ(EventInputTick var1) {
      Setting[] var4 = Ű.Ã();
      ħ var5 = this;
      Object var10000 = var5.Ӄ;
      if (var4 != null) {
         if (!var5.Ӄ) {
            return;
         }

         var10000 = var5.ԛ;
         Boolean var10001 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      label26: {
         if (var4 != null) {
            if (var10000 == 0) {
               break label26;
            }

            var10000 = Globals.mc.field_1724;
            class_746.method_5624();
         }

         if (var10000 == 0) {
            return;
         }
      }

      EventInputTick.getInput();
      int var10004 = 2 ^ 3;
      PlayerInput$Builder.jump(true ^ true);
   }

   @Subscribe(priority = -50)
   public void Ѱ(EventMove var1) {
      ħ var11 = this;
      Setting[] var10000 = Ű.Ã();
      int var10002 = 3 & 4;
      boolean var10004 = true;
      int var16 = var10002;
      var11.Ӄ = (var16 != 0);
      Setting[] var4 = var10000;
      Object var10001 = class_746.method_24828();
      if (var4 != null) {
         if (var10001 == 0) {
            return;
         }

         var10001 = var1;
         double var36;
         var10002 = (var36 = EventMove.getY() - 0.0) == 0.0 ? 0 : (var36 < 0.0 ? -1 : 1);
      }

      if (var4 != null) {
         if (var10001 > 0) {
            return;
         }

         var10001 = var11.ř;
         Boolean var32 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      double var5 = var10001 != 0 ? -0.5 : -1.0;
      double var7 = EventMove.getX();
      double var9 = EventMove.getZ();
      È var10005 = È.Ř;
      double var17 = var9;
      double var19 = var5;
      double var21 = var7;
      boolean var22 = È.ɶ(Globals.mc.field_1724, var21, var19, var17);
      ((ħ)var10005).Ӄ = var22;
      if (!var11.Ӄ) {
         class_243 var33 = class_746.method_73189();
         class_243 var10006 = new class_243(var7, 0.0, var9);
         int var23 = 3 >> 1;
         class_746 var24 = Globals.mc.field_1724;
         class_243 var25 = var10006;
         class_243 var30 = org.rusherhack.client.Ж.Ʊ(var33, var25, var24, var23);
         float var28 = class_746.method_17681();
         if (var4 != null) {
            if (var7 > 0.0) {
               double var10007 = var28;
            } else {
               double var34 = -var28;
            }
         }

         class_746 var10008 = Globals.mc.field_1724;
         double var10009 = class_746.method_17682();
         double var10010 = var9;
         if (var4 != null) {
            var10010 = var9 > 0.0 ? var28 : -var28;
         }

         class_243 var29 = class_243.method_1031((double)var10008, var10009, var10010);
         class_746 var35 = Globals.mc.field_1724;
         class_238 var10011 = new class_238(var30, var29);
         class_238 var26 = class_238.method_989(0.0, var5, 0.0);
         boolean var27 = class_638.method_8587((class_1297)var10011, var26);
         ((ħ)var35).Ӄ = var27;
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
