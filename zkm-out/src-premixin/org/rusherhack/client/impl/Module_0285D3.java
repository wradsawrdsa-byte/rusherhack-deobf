package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.InteractionHand;
import net.minecraft.IdentifierException;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.class_2847;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;

public final class Module_0285D3 extends ToggleableModule {
   private final BooleanSetting Module_ADB0EF;
   private boolean shutdownCommand;
   private final BooleanSetting member_03A1;
   public final NumberSetting<Float> member_01F4 = NumberSetting.incremental(0.10000000149011612);
   public static Module_0285D3 C_03DA;
   private final BooleanSetting member_03D9;
   private final BooleanSetting member_0468;
   private static final Map e = new HashMap(13);

   public Module_0285D3() {
      super(org.rusherhack.client.impl.render.RenderImpl3.member_01E4("f/\\6R"), StringCapture.$("\u0002 +&)6o<8&!(&!("), ModuleCategory.PLAYER);
      String var10009 = StringCapture.$("\u0001 \u001c8&!(");
      int var10012 = 5 >> 2;
      this.member_0468 = new BooleanSetting(var10009, Boolean.valueOf((5 >> 2 != 0)));
      String var10008 = org.rusherhack.client.impl.render.RenderImpl3.member_01E4("\u001bY1P6A\u000b\\<P");
      int var12 = 2 & 5;
      boolean var10011 = true;
      this.member_03A1 = new BooleanSetting(var10008, Boolean.valueOf((var12 != 0)));
      String var10007 = StringCapture.$("\u001c;=&,;");
      int var11 = 3 ^ 3;
      boolean var10010 = true;
      this.member_03D9 = new BooleanSetting(var10007, Boolean.valueOf((var11 != 0)));
      String var10006 = org.rusherhack.client.impl.render.RenderImpl3.member_01E4("z>S0T6Q");
      int var7 = 3 >> 2;
      boolean var13 = true;
      this.Module_ADB0EF = new BooleanSetting(var10006, Boolean.valueOf((var7 != 0)));
      C_03DA = this;
      int var10004 = 1;
      Setting[] var10002 = new Setting[2];
      var10004 = true;
      var10004 = 3 >> 2;
      boolean var5 = true;
      var10002[var10004] = this.member_03A1;
      int var6 = 2 ^ 3;
      var10002[2 ^ 3] = this.member_03D9;
      Setting.addSubSettings(var10002);
      int var10005 = 1;
      Setting[] var10003 = new Setting[3];
      var10005 = true;
      var10005 = 3 ^ 3;
      boolean var8 = true;
      var10003[var10005] = this.member_01F4;
      int var9 = 3 >> 1;
      var10003[3 >> 1] = this.member_0468;
      boolean var10 = true;
      var10003[2] = this.Module_ADB0EF;
      Module.registerSettings(var10003);
   }

   @Subscribe
   private void member_03AD(EventUpdate var1) {
      int var4 = AutoEat.Rusherhack$107();
      Module_0285D3 var12 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      BooleanSetting var10002 = Boolean.booleanValue();
      if (var4 != 0) {
         if (var10002 != false) {
            int var10003 = 3 >> 2;
            boolean var10005 = true;
            int var9 = var10003;
            Globals.mc.player.swingTime = var9;
            var10003 = 3 ^ 3;
            var10005 = true;
            int var10 = var10003;
            Globals.mc.player.swinging = (var10 != 0);
         }

         var10002 = var12.Module_ADB0EF;
         Boolean var14 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var10002 != false) {
         InteractionHand var11 = InteractionHand.OFF_HAND;
         Globals.mc.player.swingingArm = var11;
      }
   }

   @Subscribe
   private void CommandDispatcherImpl(EventPacket$Send var1) {
      Object var4 = AutoEat.method_014C();
      EventPacket$Send var13 = var1;
      Module_0285D3 var14 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      BooleanSetting var10002 = Boolean.booleanValue();
      if (var4 == 0) {
         if (var10002 != false) {
            return;
         }

         var10002 = var14.member_0468;
         Boolean var10003 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var10002 != false) {
         label109: {
            Packet var5;
            Object var15 = (var5 = EventPacket.getPacket()) instanceof ServerboundPlayerActionPacket;
            if (var4 == 0) {
               Packet var10004;
               label92: {
                  if (var15 != 0) {
                     var15 = (ServerboundPlayerActionPacket)var5;
                     var10004 = (Packet)var4;
                     if (var4 != false) {
                        break label92;
                     }

                     if (ServerboundPlayerActionPacket.getAction() == class_2847.STOP_DESTROY_BLOCK) {
                        int var10 = 5 >> 2;
                        var14.shutdownCommand = (var10 != 0);
                        break label109;
                     }
                  }

                  var15 = var13;
                  var10004 = EventPacket.getPacket();
               }

               boolean var16 = var10004 instanceof ServerboundUseItemOnPacket;
            }

            label83: {
               if (var4 == 0) {
                  if (var15 != 0) {
                     break label83;
                  }

                  var15 = var13;
                  boolean var17 = EventPacket.getPacket() instanceof ServerboundInteractPacket;
               }

               if (var15 == 0) {
                  break label109;
               }
            }

            int var11 = 5 >> 2;
            var14.shutdownCommand = (var11 != 0);
         }

         label113: {
            BooleanSetting var18 = EventPacket.getPacket() instanceof ServerboundSwingPacket;
            if (var4 == false) {
               if (var18 == false) {
                  return;
               }

               var18 = var14.shutdownCommand;
            }

            label107: {
               if (var4 == false) {
                  if (var18 == false) {
                     break label113;
                  }

                  var19 = var14;
                  if (var4 != false) {
                     break label107;
                  }

                  var18 = var14.member_03D9;
                  Boolean var10005 = (Boolean)Setting.getValue();
                  Boolean.booleanValue();
               }

               if (var18 == false) {
                  break label113;
               }

               var19 = var14;
            }

            int var20 = 2 & 5;
            boolean var10007 = true;
            int var12 = var20;
            var19.shutdownCommand = (var12 != 0);
            return;
         }

         int var21 = 3 >> 1;
         EventCancellable.setCancelled((3 >> 1 != 0));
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
