package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.class_2829;
import org.rusherhack.client.B;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.packet.IMixinServerboundInteractPacket;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public final class Module_76467B extends ToggleableModule {
   public final EnumSetting<C_0183> field_0232 = new EnumSetting<>(Timer.$("\u0007W.]"), C_0183.NORMAL);
   public final NumberSetting<Float> member_049E;
   public static Module_76467B member_0172;
   public final NumberSetting<Float> Module_D75BB4 = NumberSetting.setVisibility(() -> {
      if (Setting.getValue() == C_0183.NORMAL) {
         int var1x = 5 >> 2;
         return (5 >> 2 != 0);
      } else {
         boolean var10003x = true;
         return false;
      }
   });
   private static final Map e = new HashMap(13);

   public Module_76467B() {
      super(
         Timer.$("j/Y)P"),
         CommandProcessingSink.$("41\u0005,\u001f-\u0002i\b&\u0004;Q \u001f=\u0014;\u0010*\u0005 \u001e'Q-\u0018:\u0005(\u001f*\u0014"),
         ModuleCategory.PLAYER
      );
      (new NumberSetting<Float>(Timer.$("\bT%[!j/Y)P"), 6.0F, 0.1F, 6.0F)).member_049E = NumberSetting.setVisibility(() -> {
         if (Setting.getValue() == C_0183.NORMAL) {
            int var1x = 5 >> 2;
            return (5 >> 2 != 0);
         } else {
            boolean var10003x = true;
            return false;
         }
      });
      member_0172 = this;
      int var10005 = 1;
      Setting[] var10003 = new Setting[3];
      var10005 = true;
      var10005 = 5 >> 3;
      int var10007 = 1;
      var10003[var10005] = this.field_0232;
      var10007 = 5 >> 2;
      var10003[5 >> 2] = this.Module_D75BB4;
      boolean var4 = true;
      var10003[2] = this.member_049E;
      Module.registerSettings(var10003);
   }

   @Subscribe(stage = Stage.ALL)
   private void method_04B8(EventPacket$Send var1) {
      int var4 = AutoEat.Rusherhack$107();
      if (Setting.getValue() == C_0183.INFINITE) {
         double var6;
         Object var19;
         label83: {
            var16 = Vec3.ZERO;
            var6 = 69420.0;
            Packet var9;
            var19 = (var9 = EventPacket.getPacket()) instanceof ServerboundPlayerActionPacket;
            if (var4 != 0) {
               if (var19 != 0) {
                  ServerboundPlayerActionPacket var17;
                  var19 = var17 = (ServerboundPlayerActionPacket)var9;
                  BlockPos var22 = ServerboundPlayerActionPacket.getPos();
                  if (var4 != 0) {
                     if (var22 == BlockPos.ZERO) {
                        return;
                     }

                     ServerboundPlayerActionPacket.getPos();
                  }

                  Direction var14 = ServerboundPlayerActionPacket.getDirection();
                  var16 = org.rusherhack.client.GlobalsImpl11.RusherhackImpl11((BlockPos)var17, var14);
                  var6 = PlayerUtils.getBlockReach();
                  break label83;
               }

               var19 = var1;
               boolean var10003 = (var9 = EventPacket.getPacket()) instanceof ServerboundUseItemOnPacket;
            }

            label84: {
               label85: {
                  if (var4 != 0) {
                     if (var19 != 0) {
                        var19 = (ServerboundUseItemOnPacket)var9;
                        ServerboundUseItemOnPacket.getHitResult();
                        var16 = BlockHitResult.getLocation();
                        var6 = PlayerUtils.getBlockReach();
                        break label83;
                     }

                     var19 = var1;
                     Packet var20 = var9 = EventPacket.getPacket();
                     if (var4 == 0) {
                        break label85;
                     }

                     boolean var21 = var20 instanceof ServerboundInteractPacket;
                  }

                  if (var19 == 0) {
                     break label84;
                  }

                  var19 = var9;
               }

               ServerboundInteractPacket var8 = (ServerboundInteractPacket)var19;
               Entity var18;
               Entity var10004 = var18 = ClientLevel.a(IMixinServerboundInteractPacket.getEntityId());
               if (var4 != 0) {
                  if (var10004 == null) {
                     return;
                  }

                  var10004 = var18;
               }

               int var10005 = 3 ^ 3;
               boolean var10007 = true;
               int var15 = var10005;
               var16 = org.rusherhack.client.GlobalsImpl11.Module_0FEF57(var10004, (var15 != 0));
               var6 = PlayerUtils.getEntityReach();
            }

            var19 = var16;
         }

         if (var19 != Vec3.ZERO && B.member_0502(var16) > var6) {
            if (Event.getStage() == Stage.POST) {
               var16 = LocalPlayer.position();
            }

            class_2829 var23 = new class_2829();
            this(var16.y, var16.z, (double)Globals.mc.player, LocalPlayer.onGround(), Globals.mc.player.horizontalCollision);
            ClientPacketListener.send(var23);
         }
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
