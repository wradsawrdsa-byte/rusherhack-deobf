package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1268;
import net.minecraft.class_151;
import net.minecraft.class_1536;
import net.minecraft.class_1723;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1893;
import net.minecraft.class_636;
import net.minecraft.class_746;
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
   private final Timer Ž;
   private final BooleanSetting Я;
   private final EnumSetting<y> Ђ;
   private final BooleanSetting Đ;
   private final NumberSetting<Integer> ˢ;
   private static final Map e = new HashMap(13);

   @Subscribe
   private void ModuleCommand$6(EventPacket$Receive var1) {
      int var4 = AutoEat.Ō();
      EventPacket$Receive var7 = var1;
      Module_10B7E8 var8 = this;
      if (Globals.mc.field_1724.field_7513 != null) {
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
   private void ѹ(EventUpdate var1) {
      int var4 = AutoEat.Ō();
      Module_10B7E8 var5 = this;
      Object var13;
      BooleanSetting var10001 = (BooleanSetting)(var13 = JsonConfigurationImpl());
      if (var4 == 0) {
         boolean var10004 = true;
         if (!(var10001 >= 36)) {
            return;
         }

         var10001 = var5.Я;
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
         var12 = var10001 < var15 ? class_1268.field_5808 : class_1268.field_5810;
         if (var4 != 0 || Globals.mc.field_1724.field_7513 != null) {
            var15 = class_1536.method_31481();
            if (var4 != 0) {
               break label150;
            }

            if (var15 == 0) {
               Object var10003 = class_1536.method_26957();
               if (var4 == 0) {
                  if (var10003 != null) {
                     class_1268 var10 = var12;
                     class_636.method_2919(Globals.mc.field_1724, var10);
                     class_746.method_6104(var12);
                     return;
                  }

                  var10003 = var5.Ђ;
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

                        var20 = var5.Ž;
                        boolean var10007 = true;
                        Timer.ticksPassed(5);
                     }

                     if (var20 != false) {
                        break label148;
                     }
                  }

                  return;
               }

               Ձ(var12);
               return;
            }
         }

         var15 = (int)var5.Ž;
         Integer var19 = (Integer)Setting.getValue();
         Timer.ticksPassed(Integer.intValue());
      }

      if (var4 == 0) {
         if (var15 == 0) {
            return;
         }

         var15 = (int)Globals.mc.field_1724;
         class_746.method_6115();
      }

      if (var15 == 0) {
         if (var12 == class_1268.field_5808) {
            boolean var21 = true;
            InventoryUtils.setHotbarSlot(var13 - 36);
         }

         class_1268 var11 = var12;
         class_636.method_2919(Globals.mc.field_1724, var11);
         class_746.method_6104(var12);
         Timer.reset();
      }
   }

   private int JsonConfigurationImpl() {
      I var10000 = AutoEat.Ō();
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

         var10000 = Globals.mc.field_1724.field_7498;
         class_1723.method_7611((int)var6);
         class_1799 var14 = class_1735.method_7677();
         var10003 = class_1799.method_31574(class_1802.field_8378);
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

               class_1799 var12 = var14;
               var10003 = org.rusherhack.client.GlobalsImpl14.Đ(class_1893.field_9114, var12);
               class_1799 var13 = var14;
               var10003 += org.rusherhack.client.GlobalsImpl14.Đ(class_1893.field_9100, var13);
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
      super(Á.Ӿ("\u0006\"38\u0001>4?"), CommandException.$("{gN}WsN{YsV~C2Hw_~I2C}O`\u001atSaR{Tu\u001a`Uv"), ModuleCategory.PLAYER);
      String var10009 = Á.Ӿ("\u00162#(\u0013.$&5+2");
      int var10010 = 3 & 4;
      boolean var10012 = true;
      this.Đ = new BooleanSetting(var10009, Boolean.valueOf((var10010 != 0)));
      String var10008 = CommandException.$("{gN}ieSfYz");
      int var10011 = 4 ^ 5;
      this.Я = new BooleanSetting(var10008, true ^ true);
      String var10007 = Á.Ӿ("\u0014&$3\u0013\";&.");
      boolean var9 = true;
      Integer var6 = 20;
      int var7 = 3 & 4;
      boolean var10 = true;
      Integer var8 = var7;
      var10012 = true;
      this.ˢ = new NumberSetting<>(var10007, var6, var8, 30);
      this.Ђ = new EnumSetting<>(CommandException.$("w}^w"), y.NORMAL);
      this.Ž = new Timer();
      int var10003 = 1;
      Setting[] var10001 = new Setting[4];
      var10003 = true;
      var10003 = 3 & 4;
      int var10005 = 1;
      var10001[var10003] = this.Đ;
      var10005 = 2 ^ 3;
      var10001[2 ^ 3] = this.Я;
      boolean var4 = true;
      var10001[2] = this.ˢ;
      var4 = true;
      var10001[3] = this.Ђ;
      Module.registerSettings(var10001);
   }

   private void Ձ(class_1268 var1) {
      class_1268 var10 = var1;
      AutoEat.Rusherhack$107();
      class_1268 var9 = var10;
      class_636.method_2919(Globals.mc.field_1724, var9);
      class_746 var10003 = Globals.mc.field_1724;
      class_746.method_6104(var10);
      Timer.reset();
      class_746 var4 = var10003;
      if (var4 != false) {
         Boolean var10004 = (Boolean)Setting.getValue();
         if (!Boolean.booleanValue()) {
            return;
         }
      }

      ToggleableModule.toggle();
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
