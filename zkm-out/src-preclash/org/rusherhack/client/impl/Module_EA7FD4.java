package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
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

public final class Module_EA7FD4 extends ToggleableModule {
   private final BooleanSetting Rusherhack$119;
   private final BooleanSetting Rusherhack$132;
   private boolean member_04C3;
   private static final Map e = new HashMap(13);

   public Module_EA7FD4() {
      super(
         WindowContentHandlerBase.$("*$\b.\u00150\b"),
         org.rusherhack.client.impl.render.RenderImpl3.member_01E4("\u0012@5E+\u0015/]=[xZ6\u0015,]=\u0015=Q?PxZ>\u0015:Y7V3F"),
         ModuleCategory.MOVEMENT
      );
      String var10006 = WindowContentHandlerBase.$("5+\u0016<)5\b,\u00141\u0013+\u001d");
      String var10007 = org.rusherhack.client.impl.render.RenderImpl3.member_01E4("\u0017[4Lx_-X(\u0015/]=[xF(G1[,\\6R");
      int var10010 = 2 ^ 3;
      this.Rusherhack$119 = new BooleanSetting(var10006, var10007, true ^ true);
      String var10005 = WindowContentHandlerBase.$("))\u001b'\t");
      var10006 = org.rusherhack.client.impl.render.RenderImpl3.member_01E4("\u007f-X(\u0015>G7XxF4T:F");
      int var10009 = 5 >> 2;
      this.Rusherhack$132 = new BooleanSetting(var10005, var10006, Boolean.valueOf((5 >> 2 != 0)));
      int var10003 = 1;
      Setting[] var10001 = new Setting[2];
      var10003 = true;
      var10003 = 3 ^ 3;
      boolean var3 = true;
      var10001[var10003] = this.Rusherhack$119;
      int var4 = 3 & 5;
      var10001[3 & 5] = this.Rusherhack$132;
      Module.registerSettings(var10001);
   }

   @Subscribe
   private void Module_76467B(EventInputTick var1) {
      Setting[] var4 = method_0170.member_00C3();
      Module_EA7FD4 var5 = this;
      Object var10000 = var5.member_04C3;
      if (var4 != null) {
         if (!var5.member_04C3) {
            return;
         }

         var10000 = var5.Rusherhack$119;
         Boolean var10001 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      label26: {
         if (var4 != null) {
            if (var10000 == 0) {
               break label26;
            }

            var10000 = Globals.mc.player;
            LocalPlayer.isSprinting();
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
   public void member_0470(EventMove var1) {
      Module_EA7FD4 var11 = this;
      Setting[] var10000 = method_0170.member_00C3();
      int var10002 = 3 & 4;
      boolean var10004 = true;
      int var16 = var10002;
      var11.member_04C3 = (var16 != 0);
      Setting[] var4 = var10000;
      Object var10001 = LocalPlayer.onGround();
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

         var10001 = var11.Rusherhack$132;
         Boolean var32 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      double var5 = var10001 != 0 ? -0.5 : -1.0;
      double var7 = EventMove.getX();
      double var9 = EventMove.getZ();
      member_00C8 var10005 = member_00C8.member_0158;
      double var17 = var9;
      double var19 = var5;
      double var21 = var7;
      boolean var22 = member_00C8.Module_8A8ADC(Globals.mc.player, var21, var19, var17);
      ((Module_EA7FD4)var10005).member_04C3 = var22;
      if (!var11.member_04C3) {
         Vec3 var33 = LocalPlayer.position();
         Vec3 var10006 = new Vec3(var7, 0.0, var9);
         int var23 = 3 >> 1;
         LocalPlayer var24 = Globals.mc.player;
         Vec3 var25 = var10006;
         Vec3 var30 = org.rusherhack.client.GlobalsImpl2.member_01B1(var33, var25, var24, var23);
         float var28 = LocalPlayer.getBbWidth();
         if (var4 != null) {
            if (var7 > 0.0) {
               double var10007 = var28;
            } else {
               double var34 = -var28;
            }
         }

         LocalPlayer var10008 = Globals.mc.player;
         double var10009 = LocalPlayer.getBbHeight();
         double var10010 = var9;
         if (var4 != null) {
            var10010 = var9 > 0.0 ? var28 : -var28;
         }

         Vec3 var29 = Vec3.add((double)var10008, var10009, var10010);
         LocalPlayer var35 = Globals.mc.player;
         AABB var10011 = new AABB(var30, var29);
         AABB var26 = AABB.d(0.0, var5, 0.0);
         boolean var27 = ClientLevel.a((Entity)var10011, var26);
         ((Module_EA7FD4)var35).member_04C3 = var27;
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
