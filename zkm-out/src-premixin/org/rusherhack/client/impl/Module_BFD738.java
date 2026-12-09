package org.rusherhack.client.impl;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.GameType;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.class_2705;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.class_5893;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.entity.IMixinAbstractClientPlayer;
import org.rusherhack.client.api.accessors.entity.IMixinPlayerInfo;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;

public final class Module_BFD738 extends ToggleableModule {
   private GameType A;
   private final EnumSetting<C_0290> member_03AE;
   private static final Map e = new HashMap(13);

   private void C_0104(GameType var1) {
      RusherhackImpl33.RusherhackImpl10();
      MultiPlayerGameMode var10001 = Globals.mc.gameMode;
      MultiPlayerGameMode.setLocalMode(var1);
      MultiPlayerGameMode var4 = var10001;
      class_640 var6;
      if (var4 != false || (var6 = IMixinAbstractClientPlayer.invokeGetPlayerInfo()) != null) {
         IMixinPlayerInfo.invokeSetGameMode(var1);
      }
   }

   @Override
   public String getMetadata() {
      return EnumSetting.getDisplayValue();
   }

   @Subscribe
   private void member_0243(EventUpdate var1) {
      C_0104(((C_0290)Setting.getValue()).gameType);
   }

   @Override
   public void onEnable() {
      int var3 = RusherhackImpl33.RusherhackImpl10();
      if (var3 == 0) {
         if (Globals.mc.level != null) {
            MultiPlayerGameMode var10001 = Globals.mc.gameMode;
            GameType var8 = MultiPlayerGameMode.getPlayerMode();
            ((Module_BFD738)var10001).A = var8;
            return;
         }

         ToggleableModule.toggle();
      }
   }

   public Module_BFD738() {
      int var10000 = 2 ^ 3;
      int var10003 = 2 & 5;
      super(
         Notification.$("\u001fB5F5L<F"),
         WindowViewHandlerBase.$("Z\u0001x\u0007~\f9\u0010v\u001ckI~\bt\ft\u0006}\f9\nu\u0000|\u0007mDj\u0000}\f"),
         ModuleCategory.MISC
      );
      this.member_03AE = new EnumSetting<>(Notification.$("\u001fB5F5L<F"), C_0290.CREATIVE);
      GameType var7 = GameType.SURVIVAL;
      this.A = var7;
      boolean var10005 = true;
      Module.setDrawn((var10003 != 0));
      int var10004 = 1;
      Setting[] var10002 = new Setting[this];
      var10004 = true;
      var10004 = 3 ^ 3;
      boolean var10006 = true;
      var10002[var10004] = this.member_03AE;
      Module.registerSettings(var10002);
   }

   @Subscribe
   private void member_01F4(EventPacket$Receive var1) {
      int var4 = RusherhackImpl33.RusherhackImpl10();
      Module_BFD738 var5 = this;
      Packet var13;
      Packet var10001 = var13 = EventPacket.getPacket();
      if (var4 == 0) {
         if (!(var10001 instanceof ClientboundPlayerInfoUpdatePacket)) {
            return;
         }

         var10001 = var13;
      }

      ClientboundPlayerInfoUpdatePacket var15 = (ClientboundPlayerInfoUpdatePacket)var10001;
      ClientboundPlayerInfoUpdatePacket.entries();
      Iterator var14 = List.iterator();

      label40:
      while (Iterator.hasNext()) {
         Object var10005 = Iterator.next();

         label38:
         while (true) {
            class_2705 var7 = (class_2705)var10005;
            var10005 = var15;
            ClientboundPlayerInfoUpdatePacket.actions();
            Iterator var6 = EnumSet.iterator();

            label36:
            while (true) {
               if (!Iterator.hasNext()) {
                  continue label40;
               }

               class_5893 var10009 = (class_5893)Iterator.next();

               do {
                  var10009 = var10009;
                  if (var4 != 0) {
                     continue label38;
                  }

                  if (var10009 != class_5893.UPDATE_GAME_MODE) {
                     continue label36;
                  }

                  var10009 = var5;
               } while (var4 != 0);

               GameType var12 = class_2705.gameMode();
               ((Module_BFD738)var7).A = var12;
               return;
            }
         }
      }
   }

   @Override
   public void onDisable() {
      if (Globals.mc.level != null) {
         C_0104(this.A);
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
