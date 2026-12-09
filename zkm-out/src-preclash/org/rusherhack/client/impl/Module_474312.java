package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.world.InteractionHand;
import net.minecraft.IdentifierException;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.multiplayer.prediction.BlockStatePredictionHandler;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.class_2847;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.client.IMixinMinecraft;
import org.rusherhack.client.api.accessors.client.IMixinMultiPlayerGameMode;
import org.rusherhack.client.api.accessors.world.IMixinClientLevel;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;
import org.rusherhack.core.utils.Timer;

public final class Module_474312 extends ToggleableModule {
   private final Timer member_01FE;
   private final NumberSetting<Integer> C_04A0;
   private final BooleanSetting member_0532;
   public static Module_474312 Module_A04050;
   public final BooleanSetting Module_6E2431;
   private final NumberSetting<Float> Rusherhack$163;
   private final BooleanSetting member_01BC;
   public final BooleanSetting RusherhackImpl9;
   private final BooleanSetting member_0266;
   private final BooleanSetting Module_C30314;
   private final BooleanSetting w;
   private final NumberSetting<Integer> field_0533;
   private final BooleanSetting member_01E8;
   private static final Map e = new HashMap(13);

   @Subscribe
   private void EventCancellableImpl5(EventUpdate var1) {
      Setting[] var4;
      Object var10002;
      var4 = method_0170.member_00C3();
      var7 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      var10002 = Boolean.booleanValue();
      label198:
      if (var4 != null) {
         if (var10002 == 0) {
            var10002 = Globals.mc.player;
            boolean var10003 = LocalPlayer.isInWaterOrRain();
            if (var4 == null) {
               break label198;
            }

            if (!var10003) {
               return;
            }
         }

         var10002 = var7.member_01E8;
         Boolean var8 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      label201: {
         if (var4 != null) {
            if (var10002 == 0) {
               break label201;
            }

            var10002 = Globals.mc.player;
            LocalPlayer.isUsingItem();
         }

         if (var4 != null) {
            if (var10002 == 0) {
               break label201;
            }

            var10002 = Globals.mc.player;
            ItemUtils.isTrident(LocalPlayer.getUseItem());
         }

         label202: {
            if (var4 != null) {
               if (var10002 == 0) {
                  break label201;
               }

               if (var4 == null) {
                  break label202;
               }

               var10002 = var7.member_01FE;
               Integer var10004 = (Integer)Setting.getValue();
               Timer.ticksPassed(Integer.intValue());
            }

            if (var10002 == 0) {
               break label201;
            }

            MultiPlayerGameMode.releaseUsingItem(Globals.mc.player);
            int var10 = 3 >> 2;
            boolean var10006 = true;
            IMixinMinecraft.setRightClickDelay(var10);
         }

         Timer.reset();
      }

      Object var9;
      var5 = PlayerUtils.getInput();
      var9 = LocalPlayer.isUsingItem();
      label168:
      if (var4 != null) {
         if (var9 != 0) {
            var9 = Globals.mc.player;
            boolean var11 = ItemUtils.isTrident(LocalPlayer.getUseItem());
            if (var4 == null) {
               break label168;
            }

            if (!var11) {
               return;
            }
         }

         var9 = Globals.mc.player;
         LocalPlayer.onGround();
      }

      label160:
      if (var4 != null) {
         if (var9 != 0) {
            var9 = var5;
            boolean var12 = PlayerInput.hasHorizontalInput();
            if (var4 == null) {
               break label160;
            }

            if (!var12) {
               double var20;
               int var10005 = (var20 = LocalPlayer.getDeltaMovement().y - 0.0) == 0.0 ? 0 : (var20 < 0.0 ? -1 : 1);
               if (var4 == null) {
                  break label160;
               }

               if (var10005 < 0) {
                  return;
               }
            }
         }

         var9 = RusherhackImpl44.C_02C1;
         IRusherhack2.ListHudElementImpl5();
      }

      if (var4 != null) {
         if (var9 != 0) {
            return;
         }

         var9 = var7.Module_C30314;
         Boolean var13 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      label206: {
         label143:
         if (var4 != null) {
            if (var9 != 0) {
               var9 = var5;
               boolean var14 = PlayerInput.forward();
               if (var4 == null) {
                  break label143;
               }

               if (var14) {
                  Integer var17 = (Integer)Setting.getValue();
                  boolean var10007 = Timer.ticksPassed(Integer.intValue());
                  if (var4 == null) {
                     break label143;
                  }

                  if (var10007) {
                     label208: {
                        float var6 = LocalPlayer.getXRot();
                        Boolean var10009 = (Boolean)Setting.getValue();
                        Module_474312 var10010 = Boolean.booleanValue();
                        if (var4 != null) {
                           if (var10010 != false) {
                              Float var10012 = (Float)Setting.getValue();
                              LocalPlayer.setXRot(Float.floatValue());
                           }

                           var10010 = var7;
                           int var10014 = 3 >> 1;
                           C_01EA((3 >> 1 != 0));
                           if (var4 == null) {
                              break label208;
                           }

                           Boolean var19 = (Boolean)Setting.getValue();
                           Boolean.booleanValue();
                        }

                        if (var10010 != false) {
                           LocalPlayer.setXRot(var6);
                        }
                     }

                     Timer.reset();
                     return;
                  }
               }
            }

            if (var4 == null) {
               break label206;
            }

            var9 = var7.w;
            Boolean var15 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var9 == 0) {
            return;
         }
      }

      int var16 = 5 >> 3;
      boolean var18 = true;
      C_01EA((var16 != 0));
   }

   public Module_474312() {
      super(Scrollbar.$("h<U*Y H\u001aK+]%O"), Pair.$("\u001c^-H#\t<A-\t?H1\t<A)]h}:@,L&];\t?F:B"), ModuleCategory.MOVEMENT);
      String var10016 = Scrollbar.$("\u000fR7K&Y<Y");
      String var10017 = Pair.$("h$E'^;\t1F=\t<Fh\\;Lh]:@,L&];\t'\\<\t'Oh^)]-[");
      int var10020 = 2 ^ 3;
      this.Module_6E2431 = new BooleanSetting(var10016, var10017, true ^ true);
      String var10015 = Scrollbar.$("u O:] H");
      var10016 = Pair.$("\tE$F?ZhP'\\h]'\t!G;])G<E1\t=Z-\t<[!M-G<Z");
      int var10019 = 4 ^ 5;
      this.RusherhackImpl9 = new BooleanSetting(var10015, var10016, true ^ true);
      String var10014 = Scrollbar.$("\u001dL/Q");
      var10015 = Pair.$("\t\\<F%H<@+H$E1\t=Z-\t)\t<[!M-G<\t?A!E-\t:@/A<\t+E!J#@&N");
      int var45 = 5 >> 3;
      boolean var10018 = true;
      this.member_01E8 = new BooleanSetting(var10014, var10015, Boolean.valueOf((var45 != 0)));
      String var10013 = Scrollbar.$("x+P/E");
      boolean var46 = true;
      Integer var38 = 3;
      int var49 = 3 >> 1;
      Integer var42 = 3 >> 1;
      var10018 = true;
      this.field_0533 = new NumberSetting<>(var10013, var38, var42, 20);
      String var10012 = Pair.$("h=]'k'F;]");
      var10013 = Scrollbar.$("\u000fI:S#]:U-]\"P7\u001c;O+\u001c:N'X+R:\u001c,S!O:\u001c9T'P+\u001c#S8U [");
      int var39 = 2 & 5;
      boolean var47 = true;
      this.Module_C30314 = new BooleanSetting(var10012, var10013, Boolean.valueOf((var39 != 0)));
      String var10011 = Pair.$("m-E)P");
      boolean var40 = true;
      Integer var33 = 3;
      int var43 = 2 ^ 3;
      Integer var36 = 2 ^ 3;
      boolean var48 = true;
      this.C_04A0 = new NumberSetting<>(var10011, var33, var36, 20);
      String var10010 = Scrollbar.$("\u001eU:_&o>S!Z");
      int var32 = 3 ^ 3;
      boolean var37 = true;
      this.member_0266 = new BooleanSetting(var10010, Boolean.valueOf((var32 != 0)));
      this.Rusherhack$163 = new NumberSetting<>(Pair.$("y!]+A"), 0.0F, -90.0F, 90.0F);
      String var10008 = Scrollbar.$("\tN'Q\nU=],P+N");
      String var10009 = Pair.$("k1Y)Z;\t/[!DhD'_-D-G<\t+A-J#Zh^ L&\t)\t<[!M-G<\t!Zh@&\t1F=[h@&_-G<F:P");
      int var34 = 4 ^ 5;
      this.w = new BooleanSetting(var10008, var10009, true ^ true);
      String var10007 = Scrollbar.$("u J+R:S<E");
      int var26 = 3 & 5;
      this.member_0532 = new BooleanSetting(var10007, true & true);
      String var10006 = Pair.$("\u001cL;]");
      int var23 = 5 >> 2;
      BooleanSetting var10004 = new BooleanSetting(var10006, Boolean.valueOf((5 >> 2 != 0)));
      int var13 = 3 & 5;
      var10004.member_01BC = BooleanSetting.setHidden(true & true);
      this.member_01FE = new Timer();
      Module_A04050 = this;
      int var1 = 2 ^ 3;
      Setting[] var10002 = new Setting[2 ^ 3];
      boolean var2 = true;
      int var3 = 5 >> 3;
      boolean var8 = true;
      var10002[var3] = this.field_0533;
      Setting.addSubSettings(var10002);
      int var10005 = 1;
      Setting[] var10003 = new Setting[2];
      var10005 = true;
      var10005 = 3 ^ 3;
      boolean var14 = true;
      var10003[var10005] = this.C_04A0;
      int var15 = 2 ^ 3;
      var10003[2 ^ 3] = this.member_0266;
      Setting.addSubSettings(var10003);
      int var9 = 5 >> 2;
      Setting[] var4 = new Setting[5 >> 2];
      boolean var10 = true;
      int var11 = 2 & 5;
      boolean var19 = true;
      var4[var11] = this.Rusherhack$163;
      Setting.addSubSettings(var4);
      boolean var16 = true;
      Setting[] var7 = new Setting[2];
      boolean var17 = true;
      int var18 = 3 >> 2;
      boolean var24 = true;
      var7[var18] = this.member_0532;
      int var25 = 4 ^ 5;
      var7[4 ^ 5] = this.member_01BC;
      Setting.addSubSettings(var7);
      boolean var20 = true;
      Setting[] var12 = new Setting[5];
      boolean var21 = true;
      int var22 = 3 >> 2;
      boolean var27 = true;
      var12[var22] = this.Module_6E2431;
      int var28 = 5 >> 2;
      var12[5 >> 2] = this.RusherhackImpl9;
      boolean var29 = true;
      var12[2] = this.member_01E8;
      boolean var30 = true;
      var12[3] = this.Module_C30314;
      boolean var31 = true;
      var12[4] = this.w;
      Module.registerSettings(var12);
   }

   public void C_01EA(boolean var1) {
      Setting[] var4;
      Module_474312 var5;
      Object var6;
      Object var7;
      BooleanSetting var20;
      label92: {
         var4 = method_0170.member_00C3();
         var5 = this;
         Predicate var10000 = var0 -> {
            Setting[] var3 = method_0170.member_00C3();
            boolean var10000x = ItemUtils.isTrident(var0);
            if (var3 != null) {
               if (var10000x) {
                  boolean var10001x = ItemStack.isEnchanted();
                  if (var3 == null) {
                     return (boolean)var0;
                  }

                  if (var10001x) {
                     var10001x = org.rusherhack.client.GlobalsImpl14.C_03B5(var0);
                     if (var3 == null) {
                        return (boolean)var0;
                     }

                     if (var10001x) {
                        int var10003x = 3 >> 1;
                        return (3 >> 1 != 0);
                     }
                  }
               }

               var10000x = false;
               boolean var10002x = true;
            }

            return var10000x;
         };
         boolean var10002 = true;
         int var13;
         int var14 = var13 = 4 ^ 5;
         var20 = (BooleanSetting)(var7 = InventoryUtils.findItem(var10000, (var14 != 0), (var13 != 0)));
         Object var10001 = 36;
         boolean var10003 = true;
         if (var4 != null) {
            if (var20 < 36) {
               var20 = var5.member_0532;
               var10001 = (Boolean)Setting.getValue();
               var10002 = Boolean.booleanValue();
               if (var4 != null) {
                  if (var10002 == false) {
                     return;
                  }

                  var10002 = (boolean)var7;
               }

               var10003 = true;
               boolean var10005 = true;
               if (var4 != null) {
                  if (var10002 == -1) {
                     return;
                  }

                  var10002 = (InventoryUtils.findItemHotbar(class_1802.AIR) != 0);
                  var10003 = var10002;
               }

               Object var17 = var10003;
               var10003 = true;
               var10005 = true;
               if (var4 != null) {
                  if (var10002 == -1) {
                     boolean var10004 = true;
                     var17 = 8;
                  }

                  InventoryUtils.swapSlots((int)var7, (int)var17);
                  var10005 = true;
                  var10003 = (var17 + 36 != 0);
               }

               var6 = var10003;
               break label92;
            }

            var20 = (BooleanSetting)var7;
            var10001 = var7;
         }

         var6 = (ServerboundUseItemPacket)var10001;
      }

      boolean var27 = true;
      InteractionHand var18 = var20 < 45 ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
      int var8 = InventoryUtils.getSelectedHotbarSlot();
      if (var4 != null) {
         if (var18 == InteractionHand.MAIN_HAND) {
            var27 = true;
            InventoryUtils.setHotbarSlot(var6 - 36);
            IMixinMultiPlayerGameMode.invokeEnsureHasSentCarriedItem();
         }

         IMixinClientLevel.invokeGetBlockStatePredictionHandler();
         BlockStatePredictionHandler.startPredicting();
         var6 = BlockStatePredictionHandler.currentSequence();
         BlockStatePredictionHandler.close();
         new ServerboundUseItemPacket();
         this(C_023F.field_0463, (int)C_023F.getPlayerYaw(), (float)C_023F.field_0463, C_023F.getPlayerPitch());
         ClientPacketListener.send((Packet<?>)var18);
         ClientPacketListener.send(new ServerboundPlayerActionPacket(class_2847.RELEASE_USE_ITEM, BlockPos.ZERO, Direction.DOWN));
      }

      var20 = (BooleanSetting)var1;
      if (var4 != null) {
         if (var1 != false) {
            LocalPlayer.getItemInHand(var18);
            int var30 = 3 >> 2;
            boolean var10006 = true;
            int var15 = var30;
            LocalPlayer var16 = Globals.mc.player;
            ItemStack.releaseUsing(Globals.mc.level, var16, var15);
         }

         var20 = (BooleanSetting)var7;
      }

      if (var4 != null) {
         var27 = true;
         if (var20 < 36) {
            InventoryUtils.swapSlots((int)var7, InventoryUtils.getSelectedHotbarSlot());
         }

         InventoryUtils.setHotbarSlot(var8);
         var20 = var5.member_01BC;
         Boolean var23 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var20 != false) {
         IMixinMultiPlayerGameMode.invokeEnsureHasSentCarriedItem();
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
