package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.InteractionHand;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.entity.IMixinFishingHook;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public final class Module_10B7E8 extends ToggleableModule {
   private final Timer member_017D;
   private final BooleanSetting member_042F;
   private final EnumSetting<y> member_0402;
   private final BooleanSetting member_0110;
   private final NumberSetting<Integer> member_02E2;
   private static final Map e = new HashMap(13);

   @Subscribe
   private void ModuleCommand$6(EventPacket$Receive var1) {
      int var4 = AutoEat.method_014C();
      EventPacket$Receive var7 = var1;
      Module_10B7E8 var8 = this;
      if (Globals.mc.player.fishing != null) {
         EventPacket$Receive var6 = var7;
         Module_10B7E8 var5 = var8;
         RusherHackAPI.schedule(() -> var5.lambda$onPacketReceive$0(var6));
      }
   }

   @Override
   public String getMetadata() {
      return String.valueOf(Setting.getValue());
   }

   @Subscribe
   private void member_0479(EventUpdate var1) {
      int var4 = AutoEat.method_014C();
      Module_10B7E8 var5 = this;
      Object var13;
      BooleanSetting var10001 = (BooleanSetting)(var13 = JsonConfigurationImpl());
      if (var4 == 0) {
         boolean var10004 = true;
         if (!(var10001 >= 36)) {
            return;
         }

         var10001 = var5.member_042F;
         Boolean var10002 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      int var15;
      label137: {
         if (var4 == 0) {
            if (var10001 == false) {
               var10001 = (BooleanSetting)var13;
               var15 = InventoryUtils.getSelectedHotbarSlot();
               boolean var10005 = true;
               var15 += 36;
               if (var4 != 0) {
                  break label137;
               }

               if (var13 != var15) {
                  var10001 = (BooleanSetting)var13;
                  var15 = 45;
                  boolean var17 = true;
                  if (var4 != 0) {
                     break label137;
                  }

                  if (var13 != 45) {
                     return;
                  }
               }
            }

            var10001 = (BooleanSetting)var13;
         }

         var15 = 45;
         boolean var18 = true;
      }

      label150: {
         var12 = var10001 < var15 ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
         if (var4 != 0 || Globals.mc.player.fishing != null) {
            var15 = FishingHook.isRemoved();
            if (var4 != 0) {
               break label150;
            }

            if (var15 == 0) {
               Object var10003 = FishingHook.getHookedIn();
               if (var4 == 0) {
                  if (var10003 != null) {
                     InteractionHand var10 = var12;
                     MultiPlayerGameMode.useItem(Globals.mc.player, var10);
                     LocalPlayer.a(var12);
                     return;
                  }

                  var10003 = var5.member_0402;
                  Setting.getValue();
               }

               label148: {
                  if (var10003 == y.NORMAL) {
                     Timer var20 = IMixinFishingHook.isBiting();
                     if (var4 == 0) {
                        if (var20 == false) {
                           return;
                        }

                        if (var4 != 0) {
                           break label148;
                        }

                        var20 = var5.member_017D;
                        boolean var10007 = true;
                        Timer.ticksPassed(5);
                     }

                     if (var20 != false) {
                        break label148;
                     }
                  }

                  return;
               }

               member_0541(var12);
               return;
            }
         }

         var15 = (int)var5.member_017D;
         Integer var19 = (Integer)Setting.getValue();
         Timer.ticksPassed(Integer.intValue());
      }

      if (var4 == 0) {
         if (var15 == 0) {
            return;
         }

         var15 = (int)Globals.mc.player;
         LocalPlayer.isUsingItem();
      }

      if (var15 == 0) {
         if (var12 == InteractionHand.MAIN_HAND) {
            boolean var21 = true;
            InventoryUtils.setHotbarSlot(var13 - 36);
         }

         InteractionHand var11 = var12;
         MultiPlayerGameMode.useItem(Globals.mc.player, var11);
         LocalPlayer.a(var12);
         Timer.reset();
      }
   }

   private int JsonConfigurationImpl() {
      I var10000 = AutoEat.method_014C();
      float var7 = -1.0F;
      int var3 = (int)var10000;
      boolean var10002 = true;
      Object var5 = -1;
      var10000 = 45;
      var10002 = true;
      Object var6 = 45;

      while (true) {
         int var10003 = 1;
         if (var10000 < 36) {
            var10000 = (I)var5;
            break;
         }

         var10000 = Globals.mc.player.inventoryMenu;
         InventoryMenu.getSlot((int)var6);
         ItemStack var14 = Slot.getItem();
         var10003 = ItemStack.a(class_1802.FISHING_ROD);
         if (var3 != 0) {
            break;
         }

         label62: {
            if (var3 == 0) {
               if (var10003 == 0 && var3 == 0) {
                  break label62;
               }

               float var21;
               var10003 = (var21 = ItemUtils.getDurability(var14) * 100.0F - 1.0F) == 0.0F ? 0 : (var21 < 0.0F ? -1 : 1);
            }

            if (var3 == 0) {
               if (var10003 < 0 && var3 == 0) {
                  break label62;
               }

               ItemStack var12 = var14;
               var10003 = org.rusherhack.client.GlobalsImpl14.member_0110(Enchantments.LUCK_OF_THE_SEA, var12);
               ItemStack var13 = var14;
               var10003 += org.rusherhack.client.GlobalsImpl14.member_0110(Enchantments.LURE, var13);
            }

            float var15;
            float var22;
            var10003 = (var22 = (var15 = var10003) - var7) == 0.0F ? 0 : (var22 < 0.0F ? -1 : 1);
            if (var3 != 0) {
               continue;
            }

            if (var10003 > 0) {
               var7 = var15;
               var5 = var6;
            }
         }

         var6--;
      }

      return (int)var10000;
   }

   public Module_10B7E8() {
      super(method_00C1.member_04FE("\u0006\"38\u0001>4?"), CommandException.$("{gN}WsN{YsV~C2Hw_~I2C}O`\u001atSaR{Tu\u001a`Uv"), ModuleCategory.PLAYER);
      String var10009 = method_00C1.member_04FE("\u00162#(\u0013.$&5+2");
      int var10010 = 3 & 4;
      boolean var10012 = true;
      this.member_0110 = new BooleanSetting(var10009, Boolean.valueOf((var10010 != 0)));
      String var10008 = CommandException.$("{gN}ieSfYz");
      int var10011 = 4 ^ 5;
      this.member_042F = new BooleanSetting(var10008, true ^ true);
      String var10007 = method_00C1.member_04FE("\u0014&$3\u0013\";&.");
      boolean var9 = true;
      Integer var6 = 20;
      int var7 = 3 & 4;
      boolean var10 = true;
      Integer var8 = var7;
      var10012 = true;
      this.member_02E2 = new NumberSetting<>(var10007, var6, var8, 30);
      this.member_0402 = new EnumSetting<>(CommandException.$("w}^w"), y.NORMAL);
      this.member_017D = new Timer();
      int var10003 = 1;
      Setting[] var10001 = new Setting[4];
      var10003 = true;
      var10003 = 3 & 4;
      int var10005 = 1;
      var10001[var10003] = this.member_0110;
      var10005 = 2 ^ 3;
      var10001[2 ^ 3] = this.member_042F;
      boolean var4 = true;
      var10001[2] = this.member_02E2;
      var4 = true;
      var10001[3] = this.member_0402;
      Module.registerSettings(var10001);
   }

   private void member_0541(InteractionHand var1) {
      InteractionHand var10 = var1;
      AutoEat.Rusherhack$107();
      InteractionHand var9 = var10;
      MultiPlayerGameMode.useItem(Globals.mc.player, var9);
      LocalPlayer var10003 = Globals.mc.player;
      LocalPlayer.a(var10);
      Timer.reset();
      LocalPlayer var4 = var10003;
      if (var4 != false) {
         Boolean var10004 = (Boolean)Setting.getValue();
         if (!Boolean.booleanValue()) {
            return;
         }
      }

      ToggleableModule.toggle();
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
