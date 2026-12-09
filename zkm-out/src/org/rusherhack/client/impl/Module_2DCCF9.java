package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.IdentifierException;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.HitResult;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.HitResult.class_240;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.class_2849;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public final class Module_2DCCF9 extends ToggleableModule {
   private boolean member_03AA;
   private final BooleanSetting member_01A5;
   private final BooleanSetting Rusherhack$54;
   private final BooleanSetting member_0152;
   private static final Map e = new HashMap(13);

   @Subscribe
   private void B(EventPacket$Send var1) {
      int var4 = RusherhackImpl33.RusherhackImpl10();
      Packet var6;
      Packet var10001 = var6 = EventPacket.getPacket();
      if (var4 == 0) {
         if (!(var10001 instanceof ServerboundPlayerCommandPacket)) {
            return;
         }

         var10001 = var6;
      }

      ServerboundPlayerCommandPacket var7 = (ServerboundPlayerCommandPacket)var10001;
      Boolean var10002 = (Boolean)Setting.getValue();
      LocalPlayer var10003 = Boolean.booleanValue();
      if (var4 == 0) {
         if (var10003 == false) {
            return;
         }

         var10003 = Globals.mc.player;
         LocalPlayer.isInWater();
      }

      if (var10003 == false) {
         label35: {
            Object var10004 = ServerboundPlayerCommandPacket.getAction();
            class_2849 var10005 = class_2849.START_SPRINTING;
            if (var4 == 0) {
               if (var10004 == class_2849.START_SPRINTING) {
                  break label35;
               }

               var10004 = var7;
               var10005 = ServerboundPlayerCommandPacket.getAction();
            }

            if (var10004 != var10005) {
               return;
            }
         }

         int var10007 = 3 & 5;
         EventCancellable.setCancelled(true & true);
      }
   }

   @Subscribe
   private void RusherhackImpl9(EventPlayerUpdate var1) {
      int var4 = RusherhackImpl33.member_04C5();
      Module_2DCCF9 var5 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      Module_2DCCF9 var10002 = Boolean.booleanValue();
      if (var4 != 0) {
         if (var10002 == 0) {
            return;
         }

         var10002 = var5.member_0152;
         Boolean var10003 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      label90:
      if (var4 != 0) {
         if (var10002 != 0) {
            var10002 = Globals.mc.player;
            LocalPlayer.getItemBySlot(EquipmentSlot.CHEST);
            boolean var10004 = ItemStack.a(class_1802.ELYTRA);
            if (var4 == 0) {
               break label90;
            }

            if (var10004) {
               return;
            }
         }

         var10002 = Globals.mc.options.keyAttack;
         KeyMapping.isDown();
      }

      label83:
      if (var4 != 0) {
         label81:
         if (var10002 != 0) {
            var10002 = Globals.mc.hitResult;
            if (var4 != 0) {
               if (Globals.mc.hitResult == null) {
                  break label81;
               }

               var10002 = Globals.mc.hitResult;
            }

            HitResult.getType();
            boolean var15 = class_240.equals(class_240.BLOCK);
            if (var4 == 0) {
               break label83;
            }

            if (var15) {
               return;
            }
         }

         var10002 = var1;
         EventPlayerUpdate.isOnGround();
      }

      Object var11 = var10002;
      var10002 = var5;
      if (var4 != 0) {
         label68:
         if (var5.member_03AA) {
            var10002 = (Module_2DCCF9)var11;
            if (var4 != 0) {
               if (var11 == 0) {
                  break label68;
               }

               float var16;
               var10002 = (var16 = PlayerUtils.getFallDistance() - 3.0F) == 0.0F ? 0 : (var16 < 0.0F ? -1 : 1);
            }

            if (var10002 < 0) {
               int var14 = 3 ^ 3;
               boolean var10005 = true;
               EventPlayerUpdate.setOnGround((var14 != 0));
            }
         }

         var10002 = var5;
      }

      Object var10 = var11;
      var10002.member_03AA = (boolean)var10;
   }

   public Module_2DCCF9() {
      int var10003 = 5 >> 3;
      super(
         CommandProcessingSink.$("\b\u001f=\u0018\u0001\u0004'\u0016,\u0003"),
         org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("J\u0010|\u0000{\u0010kUp\u0000v\u0012}\u00078\u0019w\u0006k"),
         ModuleCategory.MISC
      );
      String var10009 = CommandProcessingSink.$("4%\b=\u0003(2!\u0014*\u001a");
      int var10010 = 3 >> 2;
      boolean var10012 = true;
      this.member_0152 = new BooleanSetting(var10009, Boolean.valueOf((var10010 != 0)));
      String var10008 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("2j\u001am\u001b|");
      int var10011 = 4 ^ 5;
      this.member_01A5 = new BooleanSetting(var10008, true ^ true);
      String var10007 = CommandProcessingSink.$("\u001a\u0001;\u0018'\u0005");
      var10010 = 5 >> 2;
      this.Rusherhack$54 = new BooleanSetting(var10007, Boolean.valueOf((5 >> 2 != 0)));
      int var10005 = 1;
      int var7 = var10003;
      this.member_03AA = (var7 != 0);
      int var8 = 1;
      Setting[] var10001 = new Setting[3];
      var8 = true;
      var8 = 5 >> 3;
      var10005 = true;
      var10001[var8] = this.member_0152;
      var10005 = 3 & 5;
      var10001[3 & 5] = this.member_01A5;
      boolean var13 = true;
      var10001[2] = this.Rusherhack$54;
      Module.registerSettings(var10001);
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
