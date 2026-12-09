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
import net.minecraft.class_10124;
import net.minecraft.class_10132;
import net.minecraft.class_10134;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_1702;
import net.minecraft.class_1723;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1934;
import net.minecraft.class_304;
import net.minecraft.class_4174;
import net.minecraft.class_636;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_759;
import net.minecraft.class_9334;
import net.minecraft.class_1269.class_9860;
import net.minecraft.class_1269.class_9861;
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
   private final NumberSetting<Integer> Բ;
   private final NumberSetting<Integer> C_03B6;
   private final BooleanSetting ȑ;
   private final BooleanSetting Ʒ;
   private final BooleanSetting Rusherhack$138;
   private final BooleanSetting Ռ;
   public static AutoEat č;
   private int ListItemContent$4;
   private final BooleanSetting Ӿ;
   private class_1268 ī;
   private final BooleanSetting Rusherhack$153;
   public boolean Ն;
   private final BooleanSetting ր;
   private final BooleanSetting Μ;
   private final BooleanSetting զ;
   private final BooleanSetting Rusherhack$14;
   private final EnumSetting<C_0258> Ҳ;
   private int shutdownCommand;
   private static int Q;
   private static final Map e = new HashMap(13);

   private boolean Ϻ(class_1799 var1) {
      class_1799 var4;
      AutoEat var5;
      class_1799 var10003;
      var5 = this;
      Rusherhack$107();
      var8 = class_1799.method_7909();
      var4 = var1;
      Boolean var10002 = (Boolean)Setting.getValue();
      var10003 = Boolean.booleanValue();
      label335:
      if (var4 != false) {
         if (var10003 != false) {
            var10003 = var8.equals(class_1802.field_8103);
            if (var4 == false) {
               break label335;
            }

            if (var10003 != false) {
               class_746.method_6026();
               Iterator var6 = Collection.iterator();

               while (Iterator.hasNext()) {
                  class_1293 var7 = (class_1293)Iterator.next();
                  class_1293.method_5579();
                  class_1291 var10009 = (class_1291)class_6880.comp_349();
                  int var10010 = class_1291.method_5573();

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
         class_1799.method_57826(class_9334.field_53964);
      }

      if (var4 != false) {
         if (var10003 != false) {
            boolean var10004 = class_1799.method_57826(class_9334.field_50075);
            if (var4 == false) {
               return (boolean)var1;
            }

            label296:
            if (var10004) {
               NumberSetting var14;
               label313: {
                  label341: {
                     class_4174 var10006 = class_1799.method_58694(class_9334.field_50075);
                     boolean var10007 = class_746.method_7332(class_4174.comp_2493());
                     if (var4 != false) {
                        if (!var10007) {
                           break label296;
                        }

                        if (var4 == false) {
                           break label341;
                        }

                        var10007 = var5.Ն;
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
                  var15 = var5.Ն;
                  label286:
                  if (var4 != false) {
                     if (var5.Ն) {
                        var15 = var5.ր;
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

                     var15 = var5.Բ;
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
                     class_1792 var16 = var8;
                     var23 = class_1802.field_8463;
                     if (var4 != false) {
                        if (var8 != class_1802.field_8463) {
                           var14 = var8;
                           if (var4 == false) {
                              break label359;
                           }

                           if (var8 != class_1802.field_8367) {
                              var14 = var5.Ҳ;
                              Setting.getValue();
                              break label359;
                           }
                        }

                        var16 = var8;
                        var23 = var4;
                        if (var4 == false) {
                           break label344;
                        }

                        var23 = class_1802.field_8367;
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

                              if (class_746.method_5809()) {
                                 if (var4 == false) {
                                    break label344;
                                 }

                                 if (!class_746.method_6059(class_1294.field_5918)) {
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
                        var23 = var5.ȑ;
                        var27 = (Boolean)Setting.getValue();
                        if (var4 == false) {
                           break label249;
                        }

                        if (Boolean.booleanValue()) {
                           class_746.method_7344();
                           if (var4 == false) {
                              break label249;
                           }

                           if (class_1702.method_7586() <= var13) {
                              int var10016 = 3 >> 1;
                              return (3 >> 1 != 0);
                           }
                        }
                     }

                     var23 = var5.Ҳ;
                     var27 = Setting.getValue();
                  }

                  if (var23 != var27) {
                     var23 = Globals.mc.field_1724;
                     class_746.method_6032();
                     float var45;
                     int var33 = (var45 = Globals.mc.field_1724 + class_746.method_6067() - (float)var12) == 0.0F ? 0 : (var45 < 0.0F ? -1 : 1);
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

               class_746.method_7344();
               BooleanSetting var28 = class_1702.method_7586();
               if (var4 != false) {
                  if (var28 > var13) {
                     int var29 = 2 & 5;
                     boolean var40 = true;
                     return (var29 != 0);
                  }

                  var28 = var8.equals(class_1802.field_8233);
               }

               label346: {
                  label228:
                  if (var4 != false) {
                     if (var28 != 0) {
                        var28 = var5.Ʒ;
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

                     var28 = var5.զ;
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

                  class_1799.method_58694(class_9334.field_53964);
               }

               class_10124.comp_3089();
               Iterator var11 = List.iterator();

               label218:
               while (true) {
                  Iterator var42 = Iterator.hasNext();

                  while (var42 != false) {
                     var42 = var11;
                     class_10134 var9;
                     if (var4 != false && !((var9 = (class_10134)Iterator.next()) instanceof class_10132)) {
                        continue label218;
                     }

                     class_10132.comp_3094();
                     Iterator var10 = List.iterator();

                     while (true) {
                        if (!Iterator.hasNext()) {
                           continue label218;
                        }

                        class_1293 var10020 = (class_1293)Iterator.next();
                        class_1293.method_5579();
                        class_1291 var10022 = (class_1291)class_6880.comp_349();
                        int var10023 = class_1291.method_5573();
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

   private boolean testCommand(class_1799 var1) {
      int var4 = Rusherhack$107();
      class_1799 var5 = var1;
      AutoEat var6 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      boolean var10002 = Boolean.booleanValue();
      if (var4 != 0) {
         if (var10002 && var6.ī != null) {
            boolean var10003 = class_1799.method_7960();
            if (var4 == 0) {
               return (boolean)var5;
            }

            if (!var10003) {
               boolean var10004 = class_746.method_6115();
               if (var4 == 0) {
                  return (boolean)var5;
               }

               if (var10004 && IMixinLocalPlayer.getUsingItemHand() == var6.ī) {
                  class_1799.method_7909();
                  if (class_746.method_5998(var6.ī) == class_1799.method_7909()) {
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
   private void կ(C_0550 var1) {
      int var4 = Rusherhack$107();
      AutoEat var5 = this;
      if (var5.Ն) {
         label51: {
            label48: {
               class_1799 var6 = class_746.method_6030();
               AutoEat var10002 = class_1799.method_7960();
               if (var4 != 0) {
                  if (var10002 != false) {
                     break label48;
                  }

                  var10002 = var5;
                  Ϻ(var6);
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
      int var4 = Ō();
      AutoEat var5 = this;
      IFeature var10000 = org.rusherhack.client.RusherhackImpl49.Ƴ;
      if (var4 == 0) {
         if (!org.rusherhack.client.RusherhackImpl49.Ƴ) {
            return;
         }

         var10000 = var5.Μ;
         Boolean var10001 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var4 == 0) {
         if (var10000 == false) {
            return;
         }

         var10000 = var5;
         Փ();
      }

      if (var10000 != false) {
         int var10003 = 2 ^ 3;
         EventCancellable.setCancelled(true ^ true);
      }
   }

   private boolean ResizeableWindowImpl7(class_1799 var1) {
      return class_1799.method_57826(class_9334.field_53964);
   }

   private int Rusherhack$119() {
      AutoEat var4 = this;
      int var10000 = Ō();
      Predicate var20 = var4::Ϻ;
      int var3 = var10000;
      Comparator var7 = (var1, var2) -> {
         class_1799 var3x = var2;
         AutoEat var4x = this;
         Ñ(var1);
         return Float.compare((float)var4x, Ñ(var3x));
      };
      Predicate var10002 = Predicate.test(class_746.method_6079());
      if (var3 == 0) {
         if (var10002 != false) {
            boolean var22 = true;
            return 45;
         }

         var10002 = var20;
         Predicate.test(class_746.method_6047());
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
            Object _unused = (var4x, var5x) -> lambda$findFoodSlot$6(var16, var17, var18, var19, (Integer)var4x, (class_1799)var5x);
            Boolean var10004 = (Boolean)Setting.getValue();
            boolean var23 = Boolean.booleanValue();
            var10006 = 3 >> 2;
            boolean var10008 = true;
            var10008 = true;
            int var12;
            int var13 = var12 = 3 >> 1;
            int var14 = var10006;
            boolean var15 = var23;
            InventoryUtils.loopInventory((BiFunction<Integer, class_1799, Boolean>)var10004, var15, (var14 != 0), (var13 != 0), (var12 != 0));
            return AtomicInteger.get();
         }

         int var21 = InventoryUtils.getSelectedHotbarSlot();
         boolean var10005 = true;
         var10002 = var21 + 36;
      }

      return (int)var10002;
   }

   private void ʯ(int var1, class_1268 var2) {
      int var5 = Rusherhack$107();
      class_1268 var19 = var2;
      AutoEat var20 = this;
      if (var5 != 0) {
         label125:
         if (var19 == class_1268.field_5808) {
            int var24 = var20.shutdownCommand;
            if (var5 != 0) {
               boolean var10003 = true;
               if (var20.shutdownCommand == -1) {
                  int var12 = InventoryUtils.getSelectedHotbarSlot();
                  var20.shutdownCommand = var12;
               }

               var24 = class_1723.method_36211(var1);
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
            int var25 = class_746.method_45015();
            if (var5 != 0) {
               if (var25 != 0) {
                  var6 -= 9;
                  var6 += ContainerUtils.getMenuSize(Globals.mc.field_1724.field_7512);
               }

               var25 = InventoryUtils.findItemHotbar(class_1802.field_8162);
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
         class_304 var26 = Ϻ(class_746.method_5998(var19));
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

            var26 = Globals.mc.field_1690.field_1904;
            int var28 = 3 & 4;
            boolean var10005 = true;
            class_304.method_23481((var28 != 0));
            int var16 = 5 >> 2;
            var20.Ն = (var16 != 0);
            class_1268 var17 = var19;
            var20.ī = var17;
            if (var5 == 0) {
               break label133;
            }

            class_746.method_6030();
            class_1799.method_7960();
         }

         if (var26 == false && var5 != 0 && IMixinLocalPlayer.getUsingItemHand() == var19) {
            return;
         }
      }

      label135: {
         class_1268 var18 = var19;
         class_1269 var22;
         class_1269 var29 = var22 = class_636.method_2919(Globals.mc.field_1724, var18);
         if (var5 != 0) {
            if (!(var29 instanceof class_9860)) {
               break label135;
            }

            var29 = var22;
         }

         class_9860 var23 = (class_9860)var29;
         if (class_9860.comp_2909() == class_9861.field_52427) {
            class_746.method_6104(var19);
         }

         class_759.method_3215(var19);
      }

      class_746.method_6019(var19);
   }

   @Subscribe(priority = -50)
   private void Module_9F780A(EventUpdate var1) {
      int var4 = Ō();
      AutoEat var13 = this;
      if (var4 == 0) {
         if (!org.rusherhack.client.impl.Module_9862F5.RusherhackImpl55() && !Ȳ.Rusherhack$86() && Module_03EAC8.ResizeableWindowImpl3() == null) {
            if (class_636.method_2920() != class_1934.field_9215) {
               return;
            }

            label116: {
               AutoEat var10004 = var13.Ն;
               if (var4 == 0) {
                  if (var13.Ն) {
                     if (var4 != 0) {
                        break label116;
                     }

                     if (var13.ī == null) {
                        break label116;
                     }

                     class_1799 var11 = class_746.method_5998(var13.ī);
                     if (var4 == 0 && !Ϻ(var11)) {
                        if (var4 == 0 && testCommand(var11)) {
                           return;
                        }

                        RotationManagerImpl();
                        return;
                     }

                     ʯ(InventoryUtils.hotbarToInvSlot(InventoryUtils.getSelectedHotbarSlot()), var13.ī);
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
                        ʯ((int)this, this < 45 ? class_1268.field_5808 : class_1268.field_5810);
                        return;
                     }

                     if (var4 != 0) {
                        break label112;
                     }

                     var10004 = var13.Ն;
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
   private void Ȗ(EventImpl12 var1) {
      int var4 = Rusherhack$107();
      AutoEat var10 = this;
      EventImpl12.ϩ();
      boolean var10002 = class_1309.equals(Globals.mc.field_1724);
      if (var4 != 0) {
         if (!var10002) {
            return;
         }

         var10002 = var10.Ն;
      }

      if (var10002) {
         label139: {
            class_1799 var8 = EventImpl12.L();
            EventImpl12.L();
            class_1792 var5 = class_1799.method_7909();
            BooleanSetting var10006 = ResizeableWindowImpl7(var8);
            if (var4 != 0) {
               if (var10006 == false) {
                  return;
               }

               if (var4 == 0) {
                  break label139;
               }

               var10006 = var10.ր;
               Boolean var10007 = (Boolean)Setting.getValue();
               Boolean.booleanValue();
            }

            if (var10006 != false) {
               int var13;
               label119: {
                  label118: {
                     if (Setting.getValue() != C_0258.HUNGER) {
                        class_1792 var12 = var5;
                        class_1792 var10008 = class_1802.field_8463;
                        if (var4 != 0) {
                           if (var5 == class_1802.field_8463) {
                              break label118;
                           }

                           var12 = var5;
                           var10008 = class_1802.field_8367;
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
                  var16 = (var22 = class_746.method_6032() - 20.0F) == 0.0F ? 0 : (var22 < 0.0F ? -1 : 1);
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
               class_746.method_7344();
               int var19 = class_1702.method_7586();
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

   private float Ñ(class_1799 var1) {
      int var4 = Rusherhack$107();
      class_4174 var5;
      if ((var5 = class_1799.method_58694(class_9334.field_50075)) == null) {
         return -1.0F;
      }

      float var10002 = class_4174.comp_2491();
      return var5 * class_4174.comp_2492();
   }

   public boolean Փ() {
      int var10001 = 5 >> 3;
      boolean var10003 = true;
      return ȫ((var10001 != 0));
   }

   private void RotationManagerImpl() {
      int var3 = Ō();
      AutoEat var4 = this;
      if (var3 == 0) {
         Object var10000;
         label89: {
            if (Globals.mc.field_1724 != null) {
               class_746 var10002;
               label86: {
                  var10000 = Globals.mc.field_1724;
                  class_1799 var14 = class_746.method_6030();
                  var10002 = class_1799.method_7960();
                  label85:
                  if (var3 == 0) {
                     if (var10002 == false) {
                        var10002 = Globals.mc.field_1724;
                        boolean var10004 = class_746.method_24518(class_1799.method_7909());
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

               class_746 var5 = var10002;
               var10002 = var5;
               if (var3 == 0) {
                  if (var5 != false) {
                     class_746.method_6075();
                  }

                  if (var3 != 0) {
                     break label89;
                  }

                  var10002 = var4.Ӿ;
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
                              var18 = Globals.mc.field_1724;
                              int var19 = class_746.method_45015();
                              if (var3 == 0) {
                                 if (var19 != 0) {
                                    int var16 = var15 - 9;
                                    var15 = var16 + ContainerUtils.getMenuSize(Globals.mc.field_1724.field_7512);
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
         var4.Ն = (var12 != 0);
         Object var13 = null;
         ((AutoEat)var10000).ī = (class_1268)var13;
      }
   }

   public boolean ȫ(boolean var1) {
      boolean var10004;
      label69: {
         int var4 = Ō();
         boolean var5 = var1;
         AutoEat var6 = this;
         boolean var10001 = ToggleableModule.isToggled();
         if (var4 == 0) {
            if (var10001) {
               if (var4 != 0) {
                  return var10004;
               }

               if (var6.Ն) {
                  break label69;
               }
            }

            var10001 = var5;
         }

         if (var4 != 0) {
            return var10001;
         }

         if (!var10001) {
            class_746 var7 = Globals.mc.field_1724;
            boolean var10002 = class_746.method_6115();
            if (var4 != 0) {
               return (boolean)var7;
            }

            if (var10002) {
               var10004 = ResizeableWindowImpl7(class_746.method_6030());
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
      this.Ն = (var7 != 0);
      Object var8 = null;
      this.ī = (class_1268)var8;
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
         this.Ҳ = new EnumSetting<>(RusherhackImpl31.p("\u0007-.'"), C_0258.HUNGER);
         String var10004 = DrawMode.$("Lrj`au");
         int var10007 = 1;
         Integer var10005 = 14;
         int var10006 = 3 ^ 3;
         boolean var10008 = true;
         Integer var13 = var10006;
         int var10009 = 1;
         NumberSetting var10002 = new NumberSetting<>(var10004, var10005, var13, 19);
         NumberSetting.clampMax().Բ = NumberSetting.setVisibility(() -> {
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
         this.ր = new BooleanSetting(var10012, var10013, Boolean.valueOf((var10014 != 0)));
         var10012 = DrawMode.$("Vbprvi");
         var10013 = RusherhackImpl31.p("\u0018'>78,j6%b&#96j*/..b#6//");
         var10016 = 4 ^ 5;
         this.Ӿ = new BooleanSetting(var10012, var10013, true ^ true);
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
         this.Ռ = new BooleanSetting(var28, Boolean.valueOf((var35 != 0)));
         String var23 = DrawMode.$("ChhcaiEwtkat");
         String var29 = RusherhackImpl31.p("\u001f1/b--&&/,j#:2&'9b>-j0/$#.&b\"7$%/0");
         int var36 = 3 >> 2;
         boolean var51 = true;
         this.ȑ = new BooleanSetting(var23, var29, Boolean.valueOf((var36 != 0)));
         String var19 = DrawMode.$("Equjnj`");
         String var24 = RusherhackImpl31.p("\u00179'j'$!\"#$6/&j%%..'$b+2:./1j$%0j$#0/b8'9+96+,)'");
         var10009 = 2 & 5;
         boolean var42 = true;
         this.Rusherhack$153 = new BooleanSetting(var19, var24, Boolean.valueOf((var10009 != 0)));
         String var16 = DrawMode.$("Gokuqt");
         var10007 = 3 >> 2;
         boolean var31 = true;
         (new BooleanSetting(var16, Boolean.valueOf((var10007 != 0)))).Ʒ = BooleanSetting.setVisibility(() -> {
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
         (new BooleanSetting(var17, Boolean.valueOf((var10007 != 0)))).զ = BooleanSetting.setVisibility(() -> {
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
         this.Μ = new BooleanSetting(var10013, true & true);
         boolean var43 = true;
         int var8 = -1;
         this.shutdownCommand = var8;
         var31 = true;
         int var9 = -1;
         this.ListItemContent$4 = var9;
         č = this;
         org.rusherhack.client.RusherhackImpl49.Ɣ();
         String var25 = RusherhackImpl31.p("#1\u000b!>+<'");
         IFieldRegistry$Accessor var10 = () -> {
            int var10003 = 5 >> 2;
            return ȫ((5 >> 2 != 0));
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
         ((Object[])var34)[var46] = this.Ҳ;
         int var59 = 3 >> 1;
         ((Object[])var34)[3 >> 1] = this.Բ;
         boolean var60 = true;
         ((Object[])var34)[2] = this.C_03B6;
         boolean var61 = true;
         ((Object[])var34)[3] = this.ր;
         boolean var62 = true;
         ((Object[])var34)[4] = this.Ӿ;
         boolean var63 = true;
         ((Object[])var34)[5] = this.Rusherhack$14;
         boolean var64 = true;
         ((Object[])var34)[6] = this.Rusherhack$138;
         boolean var65 = true;
         ((Object[])var34)[7] = this.Ռ;
         boolean var66 = true;
         ((Object[])var34)[8] = this.ȑ;
         boolean var67 = true;
         ((Object[])var34)[9] = this.Ʒ;
         boolean var68 = true;
         ((Object[])var34)[10] = this.զ;
         if (var3 != false) {
            Module.registerSettings((Setting<?>[])var34);
            if (!org.rusherhack.client.RusherhackImpl49.Ƴ) {
               break label28;
            }

            var34 = this;
            int var53 = 4 ^ 5;
            Setting[] var40 = new Setting[4 ^ 5];
            boolean var54 = true;
            int var55 = 3 ^ 3;
            var69 = true;
            var40[var55] = this.Μ;
         }

         Module.registerSettings((Setting<?>[])var34);
      }

      if (var3 == false) {
         Setting.Ǭ(!Setting.ResizeableWindowImpl3());
      }
   }

   @Override
   public void onDisable() {
      RotationManagerImpl();
   }

   public static void namemcCommand(int var0) {
      Q = var0;
   }

   public static int Ō() {
      return Q;
   }

   public static int Rusherhack$107() {
      int var0 = Ō();
      return var0 == 0 ? 107 : 0;
   }

   static {
      namemcCommand(0);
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
