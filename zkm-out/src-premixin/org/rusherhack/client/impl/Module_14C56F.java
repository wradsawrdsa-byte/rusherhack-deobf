package org.rusherhack.client.impl;

import java.awt.Color;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.BlockListSetting;
import org.rusherhack.client.impl.events.game.EventCancellableImpl19;
import org.rusherhack.client.impl.events.game.Game$7;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;

public final class Module_14C56F extends ToggleableModule {
   public static BlockPos C_04D7;
   public static Vec3 Module_CC334E = null;
   private final BlockListSetting Rusherhack$6;

   public Module_14C56F() {
      super(method_00C1.member_04FE("\u0013\"520"), ModuleCategory.CLIENT);
      String var10003 = CommandProcessingSink.$("3%\u001e*\u001a:@");
      String var10004 = method_00C1.member_04FE("$8)1.02%\"w%;(4,$");
      int var10005 = 3 >> 2;
      boolean var10007 = true;
      Block[] var4 = new Block[var10005];
      var10007 = true;
      this.Rusherhack$6 = new BlockListSetting(var10003, var10004, var4);
      int var1 = 4 ^ 5;
      Setting[] var10001 = new Setting[4 ^ 5];
      boolean var2 = true;
      int var3 = 3 ^ 3;
      boolean var5 = true;
      var10001[var3] = this.Rusherhack$6;
      Module.registerSettings(var10001);
   }

   @Subscribe
   private void member_042D(Game$7 var1) {
      C_04D7 = EventCancellableImpl19.member_0373();
   }

   @Subscribe
   private void C_00E3(EventRender3D var1) {
      Setting[] var4 = org.rusherhack.client.impl.Rusherhack$6.member_028B();
      if (Globals.mc.hitResult != null) {
         HitResult var17 = Globals.mc.hitResult;
         if (Globals.mc.hitResult instanceof BlockHitResult) {
            BlockHitResult var5 = (BlockHitResult)var17;
         }

         IRenderer3D var21 = EventRender3D.getRenderer();
         Vec3 var18 = HitResult.getLocation();
         IRenderer3D.begin(EventRender3D.getMatrixStack());
         float var12 = 0.3F;
         ColorUtils.transparency(Color.RED, var12);
         int var20 = Color.getRGB();
         Vec3 var10008 = LocalPlayer.position();
         Vec3 var22 = Vec3.add(1.0, 0.0, 0.0);
         Vec3 var19 = Vec3.add(1.0, 0.0, 1.0);
         Vec3 var7 = Vec3.add(0.0, 0.0, 1.0);
         int var13 = var20;
         Vec3 var14 = var7;
         Vec3 var15 = var19;
         Vec3 var16 = var22;
         IRenderer3D.drawQuad(var10008, var16, var15, var14, var13);
         IRenderer3D.end();
      }
   }

   @Subscribe
   private void Module_7B21D8(EventUpdate var1) {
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
