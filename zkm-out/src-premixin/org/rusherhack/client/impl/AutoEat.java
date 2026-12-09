package org.rusherhack.client.impl;

import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiFunction;
import java.util.function.Predicate;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.item.consume_effects.ConsumeEffect;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.food.FoodData;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.client.KeyMapping;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.core.Holder;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionResult.class_9860;
import net.minecraft.world.InteractionResult.class_9861;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.entity.IMixinLocalPlayer;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.internal.EventBaritoneControl;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.api.system.IFieldRegistry$Accessor;
import org.rusherhack.client.api.utils.ContainerUtils;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.impl.events.game.EventImpl12;
import org.rusherhack.client.impl.events.game.C_0550;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;

public final class AutoEat extends ToggleableModule {
   private final NumberSetting<Integer> member_0532;
   private final NumberSetting<Integer> C_03B6;
   private final BooleanSetting member_0211;
   private final BooleanSetting member_01B7;
   private final BooleanSetting Rusherhack$138;
   private final BooleanSetting member_054C;
   public static AutoEat member_010D;
   private int ListItemContent$4;
   private final BooleanSetting member_04FE;
   private InteractionHand member_012B;
   private final BooleanSetting Rusherhack$153;
   public boolean member_0546;
   private final BooleanSetting member_0580;
   private final BooleanSetting member_039C;
   private final BooleanSetting field_0566;
   private final BooleanSetting Rusherhack$14;
   private final EnumSetting<C_0258> member_04B2;
   private int shutdownCommand;
   private static int Q;
   private static final Map e = new HashMap(13);

   private boolean member_03FA(ItemStack var1) {
      ItemStack var4;
      AutoEat var5;
      ItemStack var10003;
      var5 = this;
      Rusherhack$107();
      var8 = ItemStack.getItem();
      var4 = var1;
      Boolean var10002 = (Boolean)Setting.getValue();
      var10003 = Boolean.booleanValue();
      label335:
      if (var4 != false) {
         if (var10003 != false) {
            var10003 = var8.equals(class_1802.MILK_BUCKET);
            if (var4 == false) {
               break label335;
            }

            if (var10003 != false) {
               LocalPlayer.getActiveEffects();
               Iterator var6 = Collection.iterator();

               while (Iterator.hasNext()) {
                  MobEffectInstance var7 = (MobEffectInstance)Iterator.next();
                  MobEffectInstance.getEffect();
                  MobEffect var10009 = (MobEffect)Holder.value();
                  int var10010 = MobEffect.isBeneficial();

                  while (var10010 == 0) {
                     var10010 = 3 & 5;
                     int var10012 = 3 & 5;
                     if (var4 != false) {
                        return (var10010 != 0);
                     }
                  }
               }
            }
         }

         var10003 = var1;
         ItemStack.has(DataComponents.CONSUMABLE);
      }

      if (var4 != false) {
         if (var10003 != false) {
            boolean var10004 = ItemStack.has(DataComponents.FOOD);
            if (var4 == false) {
               return (boolean)var1;
            }

            label296:
            if (var10004) {
               NumberSetting var14;
               label313: {
                  label341: {
                     FoodProperties var10006 = ItemStack.get(DataComponents.FOOD);
                     boolean var10007 = LocalPlayer.canEat(FoodProperties.canAlwaysEat());
                     if (var4 != false) {
                        if (!var10007) {
                           break label296;
                        }

                        if (var4 == false) {
                           break label341;
                        }

                        var10007 = var5.member_0546;
                     }

                     if (var10007) {
                        Boolean var10008 = (Boolean)Setting.getValue();
                        if (var4 == false) {
                           break label341;
                        }

                        if (Boolean.booleanValue()) {
                           var14 = var5.C_03B6;
                           Integer var19 = (Integer)Setting.getValue();
                           int var10011 = Integer.intValue();
                           boolean var10014 = true;
                           Math.max(var10011, 19);
                           break label313;
                        }
                     }

                     Setting.getValue();
                  }

                  var14 = Integer.intValue();
               }

               NumberSetting var12;
               label287: {
                  var12 = var14;
                  var15 = var5.member_0546;
                  label286:
                  if (var4 != false) {
                     if (var5.member_0546) {
                        var15 = var5.member_0580;
                        Boolean var20 = (Boolean)Setting.getValue();
                        int var25 = Boolean.booleanValue();
                        if (var4 == false) {
                           break label286;
                        }

                        if (var25) {
                           var25 = 19;
                           boolean var10013 = true;
                           break label287;
                        }
                     }

                     var15 = var5.member_0532;
                     Integer var21 = (Integer)Setting.getValue();
                     Integer.intValue();
                  }

                  boolean var31 = true;
                  var15 = Math.min((int)var15, 19);
               }

               Setting var13;
               label359: {
                  Object var23;
                  label344: {
                     var13 = var15;
                     Item var16 = var8;
                     var23 = class_1802.GOLDEN_APPLE;
                     if (var4 != false) {
                        if (var8 != class_1802.GOLDEN_APPLE) {
                           var14 = var8;
                           if (var4 == false) {
                              break label359;
                           }

                           if (var8 != class_1802.ENCHANTED_GOLDEN_APPLE) {
                              var14 = var5.member_04B2;
                              Setting.getValue();
                              break label359;
                           }
                        }

                        var16 = var8;
                        var23 = var4;
                        if (var4 == false) {
                           break label344;
                        }

                        var23 = class_1802.ENCHANTED_GOLDEN_APPLE;
                     }

                     if (var16 == var23) {
                        var23 = (Boolean)Setting.getValue();
                        if (var4 == false) {
                           break label344;
                        }

                        if (Boolean.booleanValue()) {
                           Boolean var32 = (Boolean)Setting.getValue();
                           if (var4 == false) {
                              break label344;
                           }

                           if (Boolean.booleanValue()) {
                              if (var4 == false) {
                                 break label344;
                              }

                              if (LocalPlayer.isOnFire()) {
                                 if (var4 == false) {
                                    break label344;
                                 }

                                 if (!LocalPlayer.hasEffect(MobEffects.FIRE_RESISTANCE)) {
                                    int var10017 = 3 & 5;
                                    return true & true;
                                 }
                              }
                           }
                        }
                     }

                     var23 = (Z)Setting.getValue();
                  }

                  Object var27;
                  var27 = C_0258.HEALTH;
                  label249:
                  if (var4 != false) {
                     if (var23 != C_0258.HEALTH) {
                        var23 = var5.member_0211;
                        var27 = (Boolean)Setting.getValue();
                        if (var4 == false) {
                           break label249;
                        }

                        if (Boolean.booleanValue()) {
                           LocalPlayer.getFoodData();
                           if (var4 == false) {
                              break label249;
                           }

                           if (FoodData.getFoodLevel() <= var13) {
                              int var10016 = 3 >> 1;
                              return (3 >> 1 != 0);
                           }
                        }
                     }

                     var23 = var5.member_04B2;
                     var27 = Setting.getValue();
                  }

                  if (var23 != var27) {
                     var23 = Globals.mc.player;
                     LocalPlayer.getHealth();
                     float var45;
                     int var33 = (var45 = Globals.mc.player + LocalPlayer.getAbsorptionAmount() - (float)var12) == 0.0F ? 0 : (var45 < 0.0F ? -1 : 1);
                     if (var4 == false) {
                        return (boolean)var23;
                     }

                     if (var33 <= 0) {
                        int var41 = 3 >> 1;
                        return (3 >> 1 != 0);
                     }
                  }

                  boolean var34 = true;
                  return false;
               }

               if (var14 == C_0258.HEALTH) {
                  int var18 = 3 >> 2;
                  boolean var30 = true;
                  return (var18 != 0);
               }

               LocalPlayer.getFoodData();
               BooleanSetting var28 = FoodData.getFoodLevel();
               if (var4 != false) {
                  if (var28 > var13) {
                     int var29 = 2 & 5;
                     boolean var40 = true;
                     return (var29 != 0);
                  }

                  var28 = var8.equals(class_1802.CHORUS_FRUIT);
               }

               label346: {
                  label228:
                  if (var4 != false) {
                     if (var28 != 0) {
                        var28 = var5.member_01B7;
                        Boolean var35 = (Boolean)Setting.getValue();
                        int var37 = Boolean.booleanValue();
                        if (var4 == false) {
                           break label228;
                        }

                        if (!var37) {
                           var37 = 3 ^ 3;
                           boolean var10015 = true;
                           return (var37 != 0);
                        }
                     }

                     var28 = var5.field_0566;
                     Boolean var36 = (Boolean)Setting.getValue();
                     if (var4 == false) {
                        break label346;
                     }

                     Boolean.booleanValue();
                  }

                  if (var28 != 0) {
                     int var39 = 5 >> 2;
                     return (5 >> 2 != 0);
                  }

                  ItemStack.get(DataComponents.CONSUMABLE);
               }

               Consumable.onConsumeEffects();
               Iterator var11 = List.iterator();

               label218:
               while (true) {
                  Iterator var42 = Iterator.hasNext();

                  while (var42 != false) {
                     var42 = var11;
                     ConsumeEffect var9;
                     if (var4 != false && !((var9 = (ConsumeEffect)Iterator.next()) instanceof ApplyStatusEffectsConsumeEffect)) {
                        continue label218;
                     }

                     ApplyStatusEffectsConsumeEffect.effects();
                     Iterator var10 = List.iterator();

                     while (true) {
                        if (!Iterator.hasNext()) {
                           continue label218;
                        }

                        MobEffectInstance var10020 = (MobEffectInstance)Iterator.next();
                        MobEffectInstance.getEffect();
                        MobEffect var10022 = (MobEffect)Holder.value();
                        int var10023 = MobEffect.isBeneficial();
                        if (var4 == false) {
                           break;
                        }

                        while (var10023 == 0) {
                           var10023 = 3 >> 2;
                           boolean var10025 = true;
                           if (var4 != false) {
                              return (var10023 != 0);
                           }
                        }
                     }
                  }

                  boolean var44 = true;
                  return true;
               }
            }
         }

         var10003 = false;
         boolean var10005 = true;
      }

      return (boolean)var10003;
   }

   private boolean testCommand(ItemStack var1) {
      int var4 = Rusherhack$107();
      ItemStack var5 = var1;
      AutoEat var6 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      boolean var10002 = Boolean.booleanValue();
      if (var4 != 0) {
         if (var10002 && var6.member_012B != null) {
            boolean var10003 = ItemStack.isEmpty();
            if (var4 == 0) {
               return (boolean)var5;
            }

            if (!var10003) {
               boolean var10004 = LocalPlayer.isUsingItem();
               if (var4 == 0) {
                  return (boolean)var5;
               }

               if (var10004 && IMixinLocalPlayer.getUsingItemHand() == var6.member_012B) {
                  ItemStack.getItem();
                  if (LocalPlayer.getItemInHand(var6.member_012B) == ItemStack.getItem()) {
                     return ResizeableWindowImpl7(var5);
                  }
               }
            }
         }

         var10002 = false;
         boolean var7 = true;
      }

      return var10002;
   }

   @Subscribe
   private void member_056F(C_0550 var1) {
      int var4 = Rusherhack$107();
      AutoEat var5 = this;
      if (var5.member_0546) {
         label51: {
            label48: {
               ItemStack var6 = LocalPlayer.getUseItem();
               AutoEat var10002 = ItemStack.isEmpty();
               if (var4 != 0) {
                  if (var10002 != false) {
                     break label48;
                  }

                  var10002 = var5;
                  member_03FA(var6);
               }

               if (var4 != 0) {
                  if (var10002 != false) {
                     break label51;
                  }

                  var10002 = var5;
                  if (var4 == 0) {
                     break label48;
                  }

                  testCommand(var6);
               }

               if (var10002 != false) {
                  break label51;
               }
            }

            RotationManagerImpl();
            return;
         }

         int var10005 = 4 ^ 5;
         EventCancellable.setCancelled(true ^ true);
      }
   }

   @Subscribe
   private void reloadCommand(EventBaritoneControl var1) {
      int var4 = method_014C();
      AutoEat var5 = this;
      IFeature var10000 = org.rusherhack.client.RusherhackImpl49.member_01B3;
      if (var4 == 0) {
         if (!org.rusherhack.client.RusherhackImpl49.member_01B3) {
            return;
         }

         var10000 = var5.member_039C;
         Boolean var10001 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var4 == 0) {
         if (var10000 == false) {
            return;
         }

         var10000 = var5;
         method_0553();
      }

      if (var10000 != false) {
         int var10003 = 2 ^ 3;
         EventCancellable.setCancelled(true ^ true);
      }
   }

   private boolean ResizeableWindowImpl7(ItemStack var1) {
      return ItemStack.has(DataComponents.CONSUMABLE);
   }

   private int Rusherhack$119() {
      AutoEat var4 = this;
      int var10000 = method_014C();
      Predicate var20 = var4::member_03FA;
      int var3 = var10000;
      Comparator var7 = (var1, var2) -> {
         ItemStack var3x = var2;
         AutoEat var4x = this;
         member_00D1(var1);
         return Float.compare((float)var4x, member_00D1(var3x));
      };
      Predicate var10002 = Predicate.test(LocalPlayer.getOffhandItem());
      if (var3 == 0) {
         if (var10002 != false) {
            boolean var22 = true;
            return 45;
         }

         var10002 = var20;
         Predicate.test(LocalPlayer.getMainHandItem());
      }

      if (var3 == 0) {
         if (var10002 == false) {
            AtomicReference var6 = new AtomicReference();
            int var10006 = 1;
            AtomicInteger var5 = new AtomicInteger(-1);
            AtomicReference var19 = var6;
            Comparator var18 = var7;
            AtomicInteger var17 = var5;
            Predicate var16 = var20;
            Object _unused = (var4x, var5x) -> lambda$findFoodSlot$6(var16, var17, var18, var19, (Integer)var4x, (ItemStack)var5x);
            Boolean var10004 = (Boolean)Setting.getValue();
            boolean var23 = Boolean.booleanValue();
            var10006 = 3 >> 2;
            boolean var10008 = true;
            var10008 = true;
            int var12;
            int var13 = var12 = 3 >> 1;
            int var14 = var10006;
            boolean var15 = var23;
            InventoryUtils.loopInventory((BiFunction<Integer, ItemStack, Boolean>)var10004, var15, (var14 != 0), (var13 != 0), (var12 != 0));
            return AtomicInteger.get();
         }

         int var21 = InventoryUtils.getSelectedHotbarSlot();
         boolean var10005 = true;
         var10002 = var21 + 36;
      }

      return (int)var10002;
   }

   private void member_02AF(int var1, InteractionHand var2) {
      int var5 = Rusherhack$107();
      InteractionHand var19 = var2;
      AutoEat var20 = this;
      if (var5 != 0) {
         label125:
         if (var19 == InteractionHand.MAIN_HAND) {
            int var24 = var20.shutdownCommand;
            if (var5 != 0) {
               boolean var10003 = true;
               if (var20.shutdownCommand == -1) {
                  int var12 = InventoryUtils.getSelectedHotbarSlot();
                  var20.shutdownCommand = var12;
               }

               var24 = InventoryMenu.isHotbarSlot(var1);
            }

            if (var5 != 0) {
               if (var24 != 0) {
                  boolean var27 = true;
                  InventoryUtils.setHotbarSlot(var1 % 9);
                  break label125;
               }

               var24 = var1;
            }

            int var6 = var24;
            int var25 = LocalPlayer.gN();
            if (var5 != 0) {
               if (var25 != 0) {
                  var6 -= 9;
                  var6 += ContainerUtils.getMenuSize(Globals.mc.player.containerMenu);
               }

               var25 = InventoryUtils.findItemHotbar(class_1802.AIR);
            }

            int var7 = var25;
            int var10002 = -1;
            boolean var31 = true;
            if (var5 != 0) {
               if (var25 == -1) {
                  var7 = InventoryUtils.getSelectedHotbarSlot();
                  int var13 = var1;
                  var20.ListItemContent$4 = var13;
               }

               var25 = var6;
               var10002 = var7;
            }

            InventoryUtils.swapSlots(var25, var10002);
            InventoryUtils.setHotbarSlot(var7);
         } else {
            boolean var10004 = true;
            int var14;
            int var10001 = var14 = -1;
            var20.ListItemContent$4 = var14;
            int var15 = var10001;
            var20.shutdownCommand = var15;
         }
      }

      label133: {
         KeyMapping var26 = member_03FA(LocalPlayer.getItemInHand(var19));
         if (var5 != 0) {
            if (var26 == false) {
               if (var5 != 0) {
                  Boolean var30 = (Boolean)Setting.getValue();
                  if (Boolean.booleanValue()) {
                     return;
                  }
               }

               RotationManagerImpl();
               return;
            }

            var26 = Globals.mc.options.keyUse;
            int var28 = 3 & 4;
            boolean var10005 = true;
            KeyMapping.setDown((var28 != 0));
            int var16 = 5 >> 2;
            var20.member_0546 = (var16 != 0);
            InteractionHand var17 = var19;
            var20.member_012B = var17;
            if (var5 == 0) {
               break label133;
            }

            LocalPlayer.getUseItem();
            ItemStack.isEmpty();
         }

         if (var26 == false && var5 != 0 && IMixinLocalPlayer.getUsingItemHand() == var19) {
            return;
         }
      }

      label135: {
         InteractionHand var18 = var19;
         InteractionResult var22;
         InteractionResult var29 = var22 = MultiPlayerGameMode.useItem(Globals.mc.player, var18);
         if (var5 != 0) {
            if (!(var29 instanceof class_9860)) {
               break label135;
            }

            var29 = var22;
         }

         class_9860 var23 = (class_9860)var29;
         if (class_9860.swingSource() == class_9861.CLIENT) {
            LocalPlayer.a(var19);
         }

         ItemInHandRenderer.itemUsed(var19);
      }

      LocalPlayer.startUsingItem(var19);
   }

   @Subscribe(priority = -50)
   private void Module_9F780A(EventUpdate var1) {
      int var4 = method_014C();
      AutoEat var13 = this;
      if (var4 == 0) {
         if (!org.rusherhack.client.impl.Module_9862F5.RusherhackImpl55() && !field_0232.Rusherhack$86() && Module_03EAC8.ResizeableWindowImpl3() == null) {
            if (MultiPlayerGameMode.getPlayerMode() != GameType.SURVIVAL) {
               return;
            }

            label116: {
               AutoEat var10004 = var13.member_0546;
               if (var4 == 0) {
                  if (var13.member_0546) {
                     if (var4 != 0) {
                        break label116;
                     }

                     if (var13.member_012B == null) {
                        break label116;
                     }

                     ItemStack var11 = LocalPlayer.getItemInHand(var13.member_012B);
                     if (var4 == 0 && !member_03FA(var11)) {
                        if (var4 == 0 && testCommand(var11)) {
                           return;
                        }

                        RotationManagerImpl();
                        return;
                     }

                     member_02AF(InventoryUtils.hotbarToInvSlot(InventoryUtils.getSelectedHotbarSlot()), var13.member_012B);
                  }

                  var10004 = var13;
                  Rusherhack$119();
               }

               label112: {
                  this = var10004;
                  if (var4 == 0) {
                     boolean var10007 = true;
                     if (var10004 != -1) {
                        boolean var10009 = true;
                        member_02AF((int)this, this < 45 ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND);
                        return;
                     }

                     if (var4 != 0) {
                        break label112;
                     }

                     var10004 = var13.member_0546;
                  }

                  if (var10004 == false) {
                     return;
                  }
               }

               RotationManagerImpl();
               return;
            }

            RotationManagerImpl();
            return;
         }

         boolean var10005 = true;
         int var9;
         int var10002 = var9 = -1;
         var13.ListItemContent$4 = var9;
         int var10 = var10002;
         var13.shutdownCommand = var10;
         RotationManagerImpl();
      }
   }

   @Override
   public String getMetadata() {
      return EnumSetting.getDisplayValue();
   }

   @Subscribe(stage = Stage.POST)
   private void member_0216(EventImpl12 var1) {
      int var4 = Rusherhack$107();
      AutoEat var10 = this;
      EventImpl12.member_03E9();
      boolean var10002 = LivingEntity.equals(Globals.mc.player);
      if (var4 != 0) {
         if (!var10002) {
            return;
         }

         var10002 = var10.member_0546;
      }

      if (var10002) {
         label139: {
            ItemStack var8 = EventImpl12.L();
            EventImpl12.L();
            Item var5 = ItemStack.getItem();
            BooleanSetting var10006 = ResizeableWindowImpl7(var8);
            if (var4 != 0) {
               if (var10006 == false) {
                  return;
               }

               if (var4 == 0) {
                  break label139;
               }

               var10006 = var10.member_0580;
               Boolean var10007 = (Boolean)Setting.getValue();
               Boolean.booleanValue();
            }

            if (var10006 != false) {
               int var13;
               label119: {
                  label118: {
                     if (Setting.getValue() != C_0258.HUNGER) {
                        Item var12 = var5;
                        Item var10008 = class_1802.GOLDEN_APPLE;
                        if (var4 != 0) {
                           if (var5 == class_1802.GOLDEN_APPLE) {
                              break label118;
                           }

                           var12 = var5;
                           var10008 = class_1802.ENCHANTED_GOLDEN_APPLE;
                        }

                        if (var12 == var10008) {
                           break label118;
                        }
                     }

                     var13 = 0;
                     boolean var10009 = true;
                     break label119;
                  }

                  var13 = 1;
                  boolean var15 = true;
               }

               int var9 = var13;
               int var14;
               if (Setting.getValue() != C_0258.HEALTH) {
                  var14 = 3 & 5;
                  int var10010 = 3 & 5;
               } else {
                  var14 = 0;
                  boolean var17 = true;
               }

               int var16;
               label107: {
                  var11 = var14;
                  float var22;
                  var16 = (var22 = LocalPlayer.getHealth() - 20.0F) == 0.0F ? 0 : (var22 < 0.0F ? -1 : 1);
                  if (var4 != 0) {
                     if (var16 >= 0) {
                        var16 = 5 >> 2;
                        int var18 = 5 >> 2;
                        break label107;
                     }

                     var16 = 0;
                  }

                  boolean var10011 = true;
               }

               int var6 = var16;
               LocalPlayer.getFoodData();
               int var19 = FoodData.getFoodLevel();
               int var10012 = 20;
               boolean var10014 = true;
               if (var4 != 0) {
                  if (var19 >= 20) {
                     var19 = 4 ^ 5;
                     int var10013 = 4 ^ 5;
                  } else {
                     var19 = 0;
                     boolean var21 = true;
                  }
               }

               int var7;
               var7 = var19;
               var19 = var9;
               label95:
               if (var4 != 0) {
                  if (var9 != 0) {
                     var19 = var6;
                     if (var4 == 0) {
                        break label95;
                     }

                     if (var6 == 0) {
                        return;
                     }
                  }

                  var19 = var11;
               }

               if (var4 != 0) {
                  if (var19 == 0) {
                     RotationManagerImpl();
                     return;
                  }

                  var19 = var7;
               }

               if (var19 != 0) {
                  return;
               }

               return;
            }
         }

         RotationManagerImpl();
      }
   }

   private float member_00D1(ItemStack var1) {
      int var4 = Rusherhack$107();
      FoodProperties var5;
      if ((var5 = ItemStack.get(DataComponents.FOOD)) == null) {
         return -1.0F;
      }

      float var10002 = FoodProperties.nutrition();
      return var5 * FoodProperties.saturation();
   }

   public boolean method_0553() {
      int var10001 = 5 >> 3;
      boolean var10003 = true;
      return member_022B((var10001 != 0));
   }

   private void RotationManagerImpl() {
      int var3 = method_014C();
      AutoEat var4 = this;
      if (var3 == 0) {
         Object var10000;
         label89: {
            if (Globals.mc.player != null) {
               LocalPlayer var10002;
               label86: {
                  var10000 = Globals.mc.player;
                  ItemStack var14 = LocalPlayer.getUseItem();
                  var10002 = ItemStack.isEmpty();
                  label85:
                  if (var3 == 0) {
                     if (var10002 == false) {
                        var10002 = Globals.mc.player;
                        boolean var10004 = LocalPlayer.b(ItemStack.getItem());
                        if (var3 != 0) {
                           break label85;
                        }

                        if (var10004) {
                           int var10006 = 3 & 5;
                           break label86;
                        }
                     }

                     var10002 = false;
                  }

                  boolean var22 = true;
               }

               LocalPlayer var5 = var10002;
               var10002 = var5;
               if (var3 == 0) {
                  if (var5 != false) {
                     LocalPlayer.releaseUsingItem();
                  }

                  if (var3 != 0) {
                     break label89;
                  }

                  var10002 = var4.member_04FE;
                  Boolean var10003 = (Boolean)Setting.getValue();
                  Boolean.booleanValue();
               }

               if (var10002 != 0) {
                  if (var3 != 0) {
                     break label89;
                  }

                  boolean var10005 = true;
                  if (var4.shutdownCommand != -1) {
                     label72: {
                        var18 = var4;
                        if (var3 == 0) {
                           var10005 = true;
                           if (var4.ListItemContent$4 != -1) {
                              int var15 = var4.ListItemContent$4;
                              var18 = Globals.mc.player;
                              int var19 = LocalPlayer.gN();
                              if (var3 == 0) {
                                 if (var19 != 0) {
                                    int var16 = var15 - 9;
                                    var15 = var16 + ContainerUtils.getMenuSize(Globals.mc.player.containerMenu);
                                 }

                                 var19 = var15;
                              }

                              InventoryUtils.swapSlots(var19, var4.shutdownCommand);
                              break label72;
                           }

                           var18 = var4;
                        }

                        InventoryUtils.setHotbarSlot(((AutoEat)var18).shutdownCommand);
                     }

                     boolean var25 = true;
                     int var10;
                     int var20 = var10 = -1;
                     var4.ListItemContent$4 = var10;
                     int var11 = var20;
                     ((AutoEat)var18).shutdownCommand = var11;
                  }
               }
            }

            var10000 = var4;
         }

         int var21 = 5 >> 3;
         boolean var24 = true;
         int var12 = var21;
         var4.member_0546 = (var12 != 0);
         Object var13 = null;
         ((AutoEat)var10000).member_012B = (InteractionHand)var13;
      }
   }

   public boolean member_022B(boolean var1) {
      boolean var10004;
      label69: {
         int var4 = method_014C();
         boolean var5 = var1;
         AutoEat var6 = this;
         boolean var10001 = ToggleableModule.isToggled();
         if (var4 == 0) {
            if (var10001) {
               if (var4 != 0) {
                  return var10004;
               }

               if (var6.member_0546) {
                  break label69;
               }
            }

            var10001 = var5;
         }

         if (var4 != 0) {
            return var10001;
         }

         if (!var10001) {
            LocalPlayer var7 = Globals.mc.player;
            boolean var10002 = LocalPlayer.isUsingItem();
            if (var4 != 0) {
               return (boolean)var7;
            }

            if (var10002) {
               var10004 = ResizeableWindowImpl7(LocalPlayer.getUseItem());
               if (var4 != 0) {
                  return (boolean)var7;
               }

               if (var10004) {
                  break label69;
               }
            }
         }

         boolean var10003 = true;
         return false;
      }

      boolean var10006 = true;
      return var10004;
   }

   @Override
   public void onEnable() {
      int var10006 = 3 ^ 3;
      boolean var10008 = true;
      int var7 = var10006;
      this.member_0546 = (var7 != 0);
      Object var8 = null;
      this.member_012B = (InteractionHand)var8;
      boolean var10004 = true;
      int var9;
      int var10001 = var9 = -1;
      this.ListItemContent$4 = var9;
      int var10 = var10001;
      this.shutdownCommand = var10;
   }

   public AutoEat() {
      NumberSetting var3;
      label28: {
         Rusherhack$107();
         super(RusherhackImpl31.p("\u0003?6%\u0007+6"), DrawMode.$("Fqskjesmdekh~$bes$plbj'}hq'eua'lrj`v~"), ModuleCategory.PLAYER);
         this.member_04B2 = new EnumSetting<>(RusherhackImpl31.p("\u0007-.'"), C_0258.HUNGER);
         String var10004 = DrawMode.$("Lrj`au");
         int var10007 = 1;
         Integer var10005 = 14;
         int var10006 = 3 ^ 3;
         boolean var10008 = true;
         Integer var13 = var10006;
         int var10009 = 1;
         NumberSetting var10002 = new NumberSetting<>(var10004, var10005, var13, 19);
         NumberSetting.clampMax().member_0532 = NumberSetting.setVisibility(() -> {
            if (Setting.getValue() != C_0258.HEALTH) {
               int var1 = 5 >> 2;
               return (5 >> 2 != 0);
            } else {
               boolean var10003 = true;
               return false;
            }
         });
         var3 = var10002;
         var10004 = RusherhackImpl31.p("\u0002'+.>*");
         var10007 = true;
         var10005 = 14;
         int var14 = 3 & 4;
         var10008 = true;
         Integer var15 = var14;
         var10009 = true;
         (new NumberSetting<Integer>(var10004, var10005, var15, 36)).C_03B6 = NumberSetting.setVisibility(() -> {
            if (Setting.getValue() != C_0258.HUNGER) {
               int var1 = 2 ^ 3;
               return true ^ true;
            } else {
               boolean var10003 = true;
               return false;
            }
         });
         String var10012 = DrawMode.$("RjsmkBrhk");
         String var10013 = RusherhackImpl31.p("\t/':b/#>+$%j7$6#.j*/#&6\"b%0j*?,-'8b#1j!%/:./6/.3b,+&./&");
         int var10014 = 3 >> 2;
         int var10016 = 1;
         this.member_0580 = new BooleanSetting(var10012, var10013, Boolean.valueOf((var10014 != 0)));
         var10012 = DrawMode.$("Vbprvi");
         var10013 = RusherhackImpl31.p("\u0018'>78,j6%b&#96j*/..b#6//");
         var10016 = 4 ^ 5;
         this.member_04FE = new BooleanSetting(var10012, var10013, true ^ true);
         String var10011 = DrawMode.$("Njqaiphv~");
         int var48 = 5 >> 3;
         boolean var69 = true;
         this.Rusherhack$14 = new BooleanSetting(var10011, Boolean.valueOf((var48 != 0)));
         String var10010 = RusherhackImpl31.p("\f+$+9*");
         var10011 = DrawMode.$("Plbj'ghjtqjmic'bhkc('eksf}t$amimtl'afpnj`$brbj'ma$~kr$ik'hhj`au$iab`'ph");
         int var49 = 3 & 4;
         var69 = true;
         this.Rusherhack$138 = new BooleanSetting(var10010, var10011, Boolean.valueOf((var49 != 0)));
         String var28 = RusherhackImpl31.p("\u0007+&)");
         int var35 = 3 >> 2;
         boolean var50 = true;
         this.member_054C = new BooleanSetting(var28, Boolean.valueOf((var35 != 0)));
         String var23 = DrawMode.$("ChhcaiEwtkat");
         String var29 = RusherhackImpl31.p("\u001f1/b--&&/,j#:2&'9b>-j0/$#.&b\"7$%/0");
         int var36 = 3 >> 2;
         boolean var51 = true;
         this.member_0211 = new BooleanSetting(var23, var29, Boolean.valueOf((var36 != 0)));
         String var19 = DrawMode.$("Equjnj`");
         String var24 = RusherhackImpl31.p("\u00179'j'$!\"#$6/&j%%..'$b+2:./1j$%0j$#0/b8'9+96+,)'");
         var10009 = 2 & 5;
         boolean var42 = true;
         this.Rusherhack$153 = new BooleanSetting(var19, var24, Boolean.valueOf((var10009 != 0)));
         String var16 = DrawMode.$("Gokuqt");
         var10007 = 3 >> 2;
         boolean var31 = true;
         (new BooleanSetting(var16, Boolean.valueOf((var10007 != 0)))).member_01B7 = BooleanSetting.setVisibility(() -> {
            if (Setting.getValue() != C_0258.HEALTH) {
               int var1 = 4 ^ 5;
               return true ^ true;
            } else {
               boolean var10003 = true;
               return false;
            }
         });
         String var17 = RusherhackImpl31.p("\u0012%+9-$-?1");
         var10007 = 3 & 4;
         var31 = true;
         (new BooleanSetting(var17, Boolean.valueOf((var10007 != 0)))).field_0566 = BooleanSetting.setVisibility(() -> {
            if (Setting.getValue() != C_0258.HEALTH) {
               int var1 = 2 ^ 3;
               return true ^ true;
            } else {
               boolean var10003 = true;
               return false;
            }
         });
         var10013 = DrawMode.$("WerwbFfvnphjb");
         var10016 = 3 & 5;
         this.member_039C = new BooleanSetting(var10013, true & true);
         boolean var43 = true;
         int var8 = -1;
         this.shutdownCommand = var8;
         var31 = true;
         int var9 = -1;
         this.ListItemContent$4 = var9;
         member_010D = this;
         org.rusherhack.client.RusherhackImpl49.member_0194();
         String var25 = RusherhackImpl31.p("#1\u000b!>+<'");
         IFieldRegistry$Accessor var10 = () -> {
            int var10003 = 5 >> 2;
            return member_022B((5 >> 2 != 0));
         };
         FieldRegistryImpl.registerField(this, var25, var10);
         int var37 = 4 ^ 5;
         Setting[] var26 = new Setting[4 ^ 5];
         boolean var38 = true;
         int var39 = 3 & 4;
         boolean var52 = true;
         var26[var39] = this.Rusherhack$153;
         Setting.addSubSettings(var26);
         boolean var44 = true;
         IFeature var34 = new Setting[11];
         boolean var45 = true;
         int var46 = 3 & 4;
         boolean var58 = true;
         ((Object[])var34)[var46] = this.member_04B2;
         int var59 = 3 >> 1;
         ((Object[])var34)[3 >> 1] = this.member_0532;
         boolean var60 = true;
         ((Object[])var34)[2] = this.C_03B6;
         boolean var61 = true;
         ((Object[])var34)[3] = this.member_0580;
         boolean var62 = true;
         ((Object[])var34)[4] = this.member_04FE;
         boolean var63 = true;
         ((Object[])var34)[5] = this.Rusherhack$14;
         boolean var64 = true;
         ((Object[])var34)[6] = this.Rusherhack$138;
         boolean var65 = true;
         ((Object[])var34)[7] = this.member_054C;
         boolean var66 = true;
         ((Object[])var34)[8] = this.member_0211;
         boolean var67 = true;
         ((Object[])var34)[9] = this.member_01B7;
         boolean var68 = true;
         ((Object[])var34)[10] = this.field_0566;
         if (var3 != false) {
            Module.registerSettings((Setting<?>[])var34);
            if (!org.rusherhack.client.RusherhackImpl49.member_01B3) {
               break label28;
            }

            var34 = this;
            int var53 = 4 ^ 5;
            Setting[] var40 = new Setting[4 ^ 5];
            boolean var54 = true;
            int var55 = 3 ^ 3;
            var69 = true;
            var40[var55] = this.member_039C;
         }

         Module.registerSettings((Setting<?>[])var34);
      }

      if (var3 == false) {
         Setting.member_01EC(!Setting.ResizeableWindowImpl3());
      }
   }

   @Override
   public void onDisable() {
      RotationManagerImpl();
   }

   public static void namemcCommand(int var0) {
      Q = var0;
   }

   public static int method_014C() {
      return Q;
   }

   public static int Rusherhack$107() {
      int var0 = method_014C();
      return var0 == 0 ? 107 : 0;
   }

   static {
      namemcCommand(0);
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
