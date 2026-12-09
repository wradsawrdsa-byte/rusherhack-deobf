package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameType;
import net.minecraft.world.phys.HitResult;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.HitResult.class_240;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.core.utils.Timer;

public final class Module_53B461 extends ToggleableModule {
   private final Timer Rusherhack$116;
   private final BooleanSetting BlockListSetting$4;
   private final C_0207 member_013D;
   private final NumberSetting<Float> field_020C;
   private static final Map e = new HashMap(13);

   public Module_53B461() {
      int var10001 = 3;
      super(MathUtils.$("HTuA{CndsR"), DrawMode.$("Erphifpngfhk}'espfgl$bjsmsmbw'poes$fvb$hj'}hqu$dvhwtlfmu"), ModuleCategory.COMBAT);
      String var10008 = MathUtils.$("qyGlIretC\u007fM");
      int var10009 = 2 & 5;
      boolean var10011 = true;
      this.BlockListSetting$4 = new BooleanSetting(var10008, Boolean.valueOf((var10009 != 0)));
      this.field_020C = new NumberSetting<>(DrawMode.$("FpsedoTtbac"), 5.0F, 1.0F, 20.0F);
      C_0207 var10004 = new C_0207();
      int var10006 = 1;
      var10004.member_013D = C_0207.member_0404(true ^ true, true & true);
      this.Rusherhack$116 = new Timer();
      boolean var1 = true;
      Setting[] var10002 = new Setting[this];
      boolean var2 = true;
      int var3 = 3 & 4;
      var10006 = true;
      var10002[var3] = this.BlockListSetting$4;
      var10006 = 3 & 5;
      var10002[3 & 5] = this.field_020C;
      boolean var6 = true;
      var10002[2] = this.member_013D;
      Module.registerSettings(var10002);
   }

   @Subscribe
   public void method_056B(EventUpdate var1) {
      int[] var4 = org.rusherhack.client.impl.Module_9862F5.member_0192();
      Module_53B461 var12 = this;
      Object var10000 = Globals.mc;
      if (var4 == null) {
         var10000 = Globals.mc.player;
         if (LocalPlayer.isSpectator()) {
            return;
         }
      }

      if (var4 == null) {
         var10000 = ((Minecraft)var10000).gameMode;
         if (MultiPlayerGameMode.getPlayerMode() == GameType.SPECTATOR) {
            return;
         }
      }

      if (((Minecraft)var10000).screen == null && Module_A8CD24(LocalPlayer.getMainHandItem())) {
         HitResult var5;
         HitResult var10002 = var5 = Globals.mc.hitResult;
         if (var4 == null) {
            if (!(Globals.mc.hitResult instanceof EntityHitResult)) {
               return;
            }

            var10002 = var5;
         }

         EntityHitResult var11 = (EntityHitResult)var10002;
         if (EntityHitResult.getType() == class_240.ENTITY) {
            label78: {
               Timer var10005 = C_0207.f(EntityHitResult.getEntity());
               if (var4 == null) {
                  if (var10005 == false) {
                     return;
                  }

                  var10005 = var12.Rusherhack$116;
                  if (var4 != null) {
                     break label78;
                  }

                  float var10006 = 1000.0F;
                  Timer.passed((Float)Setting.getValue() / Float.floatValue());
               }

               if (var10005 == false) {
                  return;
               }

               Entity var10 = EntityHitResult.getEntity();
               MultiPlayerGameMode.attack((Player)var11, var10);
               LocalPlayer.a(InteractionHand.MAIN_HAND);
            }

            Timer.reset();
         }
      }
   }

   private boolean Module_A8CD24(ItemStack var1) {
      int[] var4 = org.rusherhack.client.impl.Module_9862F5.member_0192();
      ItemStack var5 = var1;
      Boolean var10001 = (Boolean)Setting.getValue();
      if (!Boolean.booleanValue()) {
         int var10004 = 4 ^ 5;
         return true ^ true;
      } else {
         return ItemUtils.isMeleeWeapon(var5);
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
