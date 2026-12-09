package org.rusherhack.client.impl;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.BiFunction;
import java.util.stream.Stream;
import net.minecraft.class_10295;
import net.minecraft.class_10297;
import net.minecraft.class_10298;
import net.minecraft.class_10300;
import net.minecraft.class_10301;
import net.minecraft.class_10302;
import net.minecraft.class_151;
import net.minecraft.class_1703;
import net.minecraft.class_1713;
import net.minecraft.class_1723;
import net.minecraft.class_1735;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1856;
import net.minecraft.class_1860;
import net.minecraft.class_1867;
import net.minecraft.class_1869;
import net.minecraft.class_2371;
import net.minecraft.class_2596;
import net.minecraft.class_2653;
import net.minecraft.class_2840;
import net.minecraft.class_2960;
import net.minecraft.class_299;
import net.minecraft.class_3545;
import net.minecraft.class_3955;
import net.minecraft.class_479;
import net.minecraft.class_490;
import net.minecraft.class_516;
import net.minecraft.class_518;
import net.minecraft.class_5321;
import net.minecraft.class_634;
import net.minecraft.class_636;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_7710;
import net.minecraft.class_7803;
import net.minecraft.class_7887;
import net.minecraft.class_7922;
import net.minecraft.class_7924;
import net.minecraft.class_8566;
import net.minecraft.class_8786;
import net.minecraft.class_9884;
import net.minecraft.class_10302.class_10304;
import net.minecraft.class_10302.class_10305;
import net.minecraft.class_10302.class_10306;
import net.minecraft.class_10302.class_10307;
import net.minecraft.class_10302.class_10311;
import net.minecraft.class_6885.class_6888;
import net.minecraft.class_8957.class_8958;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.gui.IMixinAbstractCraftingMenu;
import org.rusherhack.client.api.accessors.world.item.crafting.IMixinShapedRecipe;
import org.rusherhack.client.api.accessors.world.item.crafting.IMixinShapedRecipePattern;
import org.rusherhack.client.api.accessors.world.item.crafting.IMixinShapelessRecipe;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.api.utils.ContainerUtils;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.core.utils.Timer;

public final class Module_1091C1 extends ToggleableModule {
   private final NumberSetting<Integer> Ǚ;
   public static Module_1091C1 K;
   private final BooleanSetting RusherhackImpl39;
   private final BooleanSetting Ƃ;
   public final HashMap<String, class_8786<?>> ƈ;
   private final Queue<Runnable> ω;
   private final StringSetting RusherhackImpl5;
   private final BooleanSetting Module_B1E7B6;
   private final Timer Module_1091C1;
   private static final Map e = new HashMap(13);

   public static class_2371<Optional<class_1856>> C_0104(class_1860<?> var0, int var1, int var2) {
      int var5;
      label58: {
         class_1860 var6 = var0;
         int var10000 = RusherhackImpl33.Ӆ();
         var14 = class_2371.method_10213(var1 * var2, Optional.empty());
         var5 = var10000;
         int var18 = var6 instanceof class_1867;
         if (var5 != 0) {
            if (var18) {
               class_1867 var16 = (class_1867)var6;
               var18 = 3 ^ 3;
               boolean var10002 = true;
               int var15 = var18;
               IMixinShapelessRecipe.getIngredients();
               Iterator var13 = List.iterator();

               while (Iterator.hasNext()) {
                  class_1856 var17 = (class_1856)Iterator.next();
                  class_2371.set(var15, Optional.of(var17));
                  var15++;
               }

               return var14;
            }

            if (var5 == 0) {
               break label58;
            }

            var18 = var6 instanceof class_1869;
         }

         if (!var18) {
            return var14;
         }
      }

      IMixinShapedRecipe.getPattern();
      IMixinShapedRecipePattern.getData();
      class_8958 var10003 = (class_8958)Optional.get();
      Map var9 = class_8958.comp_2085();
      int var10005 = 3 >> 2;
      boolean var10007 = true;
      int var8 = var10005;
      class_8958.comp_2086();
      Iterator var7 = List.iterator();

      label38:
      while (true) {
         Iterator var20 = Iterator.hasNext();

         label35:
         while (var20 != false) {
            var20 = var7;
            String var10008 = (String)Iterator.next();
            int var12 = (int)String.toCharArray();
            class_2371 var10009 = 3 ^ 3;
            boolean var10011 = true;
            class_2371 var10 = var10009;

            while (var10009 < ((Object[])var12).length) {
               var10009 = var14;
               char var11 = (char)((Object[])var12)[var10];
               int var10010 = var8 * var1 + var10;
               Object var10012 = Map.get(var11);
               var10++;
               class_2371.set((int)var9, Optional.ofNullable((class_1856)var10012));
               if (var5 == 0) {
                  continue label35;
               }
            }

            var8++;
            continue label38;
         }

         return var14;
      }
   }

   @Subscribe
   private void Module_BFD738(EventUpdate var1) {
      int var4 = RusherhackImpl33.Ӆ();
      Module_1091C1 var5 = this;
      if (var4 != 0) {
         Boolean var10001 = (Boolean)Setting.getValue();
         label558:
         if (Boolean.booleanValue()) {
            Queue var10003 = class_746.method_68878();
            if (var4 != 0) {
               if (var10003 != false) {
                  break label558;
               }

               var10003 = Globals.mc.field_1755 instanceof class_518;
            }

            if (var4 != 0) {
               if (var10003 == false) {
                  break label558;
               }

               var10003 = var5.ω;
               Queue.isEmpty();
            }

            label544: {
               if (var4 != 0) {
                  if (var10003 == false) {
                     var10003 = 2 ^ 3;
                     int var68 = 2 ^ 3;
                     break label544;
                  }

                  var10003 = false;
               }

               boolean var10005 = true;
            }

            Object var40 = var10003;
            var10003 = (Queue)var40;

            while (true) {
               if (var10003 != 0) {
                  var10003 = var5.Module_1091C1;
                  Integer var69 = (Integer)Setting.getValue();
                  boolean var10006 = Timer.ticksPassed(Integer.intValue());
                  if (var4 == 0 || var4 == 0) {
                     break;
                  }

                  Runnable var14;
                  if (var10006 && (var14 = (Runnable)Queue.poll()) != null) {
                     Runnable.run();
                     Timer.reset();
                     continue;
                  }
               }

               var10003 = (Queue)var40;
               break;
            }

            Object var70;
            label566: {
               if (var4 != 0) {
                  if (var10003 != 0) {
                     return;
                  }

                  var10003 = var5.ƈ;
                  var70 = (class_9884)Setting.getValue();
                  if (var4 == 0) {
                     break label566;
                  }

                  HashMap.containsKey(var70);
               }

               if (var10003 == 0) {
                  return;
               }

               var70 = (class_9884)Setting.getValue();
            }

            class_8786 var60 = (class_8786)HashMap.get(var70);
            class_1703 var15;
            var70 = var15 = Globals.mc.field_1724.field_7512;
            if (var4 != 0) {
               if (!(Globals.mc.field_1724.field_7512 instanceof class_9884)) {
                  return;
               }

               var70 = var15;
            }

            if (var4 != 0 && (var40 = var70).equals(Globals.mc.field_1724.field_7498)) {
               Boolean var72 = (Boolean)Setting.getValue();
               if (!Boolean.booleanValue()) {
                  return;
               }
            }

            class_9884.method_7611(class_9884.method_61627().field_7874);
            class_1799 var62 = class_1735.method_7677();
            if (var4 != 0 && var60 == null) {
               return;
            }

            class_1860 var7;
            class_1860 var10009 = var7 = class_8786.comp_1933();
            if (var4 != 0) {
               if (!(var10009 instanceof class_3955)) {
                  return;
               }

               var10009 = var7;
            }

            class_3955 var61 = (class_3955)var10009;
            boolean var10011 = true;
            boolean var44 = false;
            class_3955.method_64664();
            Iterator var8 = List.iterator();

            label507:
            while (true) {
               Object var10014;
               if (Iterator.hasNext()) {
                  class_10295 var9 = (class_10295)Iterator.next();
                  class_10302 var10;
                  var10014 = (var10 = class_10295.comp_3258()) instanceof class_10306;
                  if (var4 != 0) {
                     label502: {
                        label501:
                        if (var4 != 0) {
                           if (var10014 != 0) {
                              class_10306 var12 = (class_10306)var10;
                              var10014 = var62;
                              boolean var10016 = class_1799.method_41406(class_10306.comp_3273());
                              if (var4 == 0) {
                                 break label501;
                              }

                              if (var10016) {
                                 int var10018 = 3 >> 1;
                                 break label502;
                              }
                           }

                           var10014 = false;
                        }

                        boolean var76 = true;
                     }

                     Object var11;
                     label492: {
                        var11 = var10014;
                        var10014 = var10 instanceof class_10307;
                        label491:
                        if (var4 != 0) {
                           if (var10014 != false) {
                              class_10307 var13 = (class_10307)var10;
                              var10014 = var62;
                              class_10307.comp_3274();
                              boolean var10017 = class_1799.method_31574(class_1799.method_7909());
                              if (var4 == 0) {
                                 break label491;
                              }

                              if (var10017) {
                                 int var10019 = 3 >> 1;
                                 break label492;
                              }
                           }

                           var10014 = false;
                        }

                        boolean var77 = true;
                     }

                     class_1799 var54 = (class_1799)var10014;
                     if (var4 != 0) {
                        if (var11 == 0) {
                           if (var4 == 0) {
                              return;
                           }

                           if (var54 == false) {
                              class_10295 var36 = var9;
                              var10014 = 5 >> 3;
                              boolean var78 = true;
                              switch (var36) {
                                 case class_10300 var107:
                                    while (false) {
                                    }

                                    label467: {
                                       label466: {
                                          class_10300 var16;
                                          var10014 = var16 = (class_10300)var36;
                                          class_10300.comp_3269();
                                          var78 = (boolean)var40;
                                          int var82 = class_9884.method_61630();
                                          if (var4 != 0) {
                                             if (var40 > var82) {
                                                break label466;
                                             }

                                             var78 = (boolean)var16;
                                             if (var4 == 0) {
                                                break label467;
                                             }

                                             var82 = class_10300.comp_3268();
                                             class_9884.method_61629();
                                          }

                                          if (var78 <= var82) {
                                             break label467;
                                          }
                                       }

                                       var78 = null;
                                       break;
                                    }

                                    class_10300.comp_3270();
                                    break;
                                 case class_10301 var108:
                                    class_10301 var17;
                                    var10014 = var17 = (class_10301)var36;
                                    class_10301.comp_3271();
                                    if (var4 != 0) {
                                       List.size();
                                       if (class_9884.method_61630() <= var40 * class_9884.method_61629()) {
                                          class_10301.comp_3271();
                                       } else {
                                          Object var85 = null;
                                       }
                                    }
                                    break;
                                 default:
                                    var10014 = null;
                              }

                              Record var57 = (Record)var10014;
                              if (var57 == null) {
                                 var10014 = var8;
                                 continue;
                              }

                              HashMap var37 = new HashMap();
                              var10014 = var57;
                              Iterator var41 = List.iterator();

                              while (true) {
                                 if (!Iterator.hasNext()) {
                                    var78 = true;
                                    boolean var86 = true;
                                    break;
                                 }

                                 var78 = (boolean)var41;
                                 class_10302 var63;
                                 class_10302 var83 = var63 = (class_10302)Iterator.next();
                                 if (var4 != 0) {
                                    boolean var84 = var83 instanceof class_10305;
                                    if (var4 == 0) {
                                       break;
                                    }

                                    if (!var84) {
                                       HashMap.compute(var63, (var0, var1x) -> {
                                          int var4x = RusherhackImpl33.Ӆ();
                                          Integer var5x = var1x;
                                          int var6;
                                          if (var4x != 0 && var5x == null) {
                                             var6 = 5 >> 2;
                                             int var10002 = 5 >> 2;
                                          } else {
                                             var6 = Integer.intValue();
                                             int var10004 = 2 ^ 3;
                                             var6 += 2 ^ 3;
                                          }

                                          return var6;
                                       });
                                    }
                                 }
                              }

                              Object var42 = var78;

                              Object var10024;
                              while (true) {
                                 if (var78 >= ContainerUtils.getMenuSize((class_1703)var40)) {
                                    break;
                                 }

                                 var78 = (boolean)var40;
                                 class_9884.method_7611((int)var42);
                                 class_1799 var64 = class_1735.method_7677();
                                 HashMap.keySet();
                                 Set.iterator();
                                 if (var4 == 0) {
                                    continue label507;
                                 }

                                 label439:
                                 while (Iterator.hasNext()) {
                                    Object var10022 = Iterator.next();

                                    while (true) {
                                       class_10302 var18 = (class_10302)var10022;
                                       class_10302 var23 = var18;
                                       if (!RusherhackImpl38(var64, var23)) {
                                          break;
                                       }

                                       var10022 = var37;
                                       HashMap.compute(var18, (var0, var1x) -> {
                                          int var10001x = Integer.intValue();
                                          int var10004 = 3 >> 1;
                                          var10001x -= 3 >> 1;
                                          int var10002 = 3 & 4;
                                          boolean var3 = true;
                                          return Math.max(var10001x, var10002);
                                       });
                                       if (var4 != 0) {
                                          break label439;
                                       }
                                    }
                                 }

                                 HashMap.values();
                                 Collection.removeIf(var0 -> {
                                    int var3 = RusherhackImpl33.Ӆ();
                                    if (Integer.intValue() <= 0) {
                                       int var4x = 4 ^ 5;
                                       return true ^ true;
                                    } else {
                                       boolean var10003x = true;
                                       return false;
                                    }
                                 });
                                 var10024 = HashMap.isEmpty();
                                 if (var4 != 0) {
                                    if (var10024 != 0) {
                                       var10024 = var37;
                                       break;
                                    }

                                    var10024 = (BiFunction)(++var42);
                                 }
                              }

                              Object var32 = var10024;
                              var10024 = (var1x, var2) -> lambda$onUpdate$6(var32, (Integer)var1x, (class_1799)var2);
                              boolean var10026 = true;
                              int var10025 = 3 & 4;
                              int var10027 = 1;
                              int var10028 = 2 ^ 3;
                              var10027 = 2 ^ 3;
                              int var99 = 3 & 4;
                              boolean var10030 = true;
                              int var24 = var99;
                              int var25 = var10027;
                              int var26 = var10025;
                              int var27 = var10028;
                              InventoryUtils.loopInventory(var10024, (var27 != 0), (var26 != 0), (var25 != 0), (var24 != 0));
                              var10024 = var37;
                              if (var4 != 0 && HashMap.isEmpty()) {
                                 boolean var92 = true;
                                 boolean var96 = true;
                              }
                              continue;
                           }
                        }

                        Queue.offer(() -> {
                           int var10000 = 5 >> 3;
                           boolean var10002 = true;
                           int var10003x = 4 ^ 5;
                           InventoryUtils.clickSlot(var10000, true ^ true);
                        });
                     }

                     return;
                  }
               }

               if (var10014 == 0) {
                  return;
               }

               class_746.method_3130();
               class_299.method_1396(class_3955.method_64668());
               var8 = List.iterator();

               label413:
               while (Iterator.hasNext()) {
                  class_516 var47 = (class_516)Iterator.next();
                  class_516.method_2650();
                  Iterator var49 = List.iterator();

                  label411:
                  while (true) {
                     Iterator var10023 = Iterator.hasNext();

                     label409:
                     while (true) {
                        if (var10023 == false) {
                           continue label413;
                        }

                        var10023 = var49;
                        class_10297 var52 = (class_10297)Iterator.next();

                        do {
                           class_3955.method_64664();
                           boolean var97 = List.contains(class_10297.comp_3263());
                           if (var4 == 0) {
                              continue label409;
                           }

                           if (!var97) {
                              continue label411;
                           }

                           class_10297 var33 = var52;
                           Queue.offer(() -> {
                              class_2840 var10002 = new class_2840();
                              int var10003x = Globals.mc.field_1724.field_7512.field_7763;
                              class_10298 var10005x = class_10297.comp_3262();
                              int var10008 = 5 >> 2;
                              this((int)var33, var10005x, (5 >> 2 != 0));
                              class_634.method_52787(var10002);
                           });
                        } while (var4 == 0);

                        return;
                     }
                  }
               }

               if (!Queue.isEmpty()) {
                  return;
               }

               Object var87 = class_9884.method_61629();
               int var28 = class_9884.method_61630();
               Object var29 = var40;
               class_3545 var46 = reloadCommand((class_1860<?>)var87, (int)var29, var28);
               class_2371 var48 = (class_2371)class_3545.method_15442();
               Object var50 = null;
               if (var4 == 0 || var40 instanceof class_9884) {
                  var50 = IMixinAbstractCraftingMenu.getCraftSlots();
               }

               HashSet var53 = new HashSet();
               int var89 = 5 >> 3;
               boolean var94 = true;
               int var55 = var89;

               class_1723 var98;
               label386:
               while (true) {
                  if (!(var48 < class_2371.size())) {
                     class_2371.stream();
                     var98 = Stream.allMatch(class_1799::method_7960);
                     break;
                  }

                  class_1799 var58 = (class_1799)class_2371.get(var55);
                  var98 = class_1799.method_7960();
                  if (var4 == 0) {
                     break;
                  }

                  label579: {
                     if (var4 != 0) {
                        if (var98 != 0 && var4 != 0) {
                           break label579;
                        }

                        var98 = false;
                        boolean var10029 = true;
                     }

                     class_1723 var38 = var98;

                     while (class_8566.method_51305() < List.size()) {
                        boolean var102 = HashSet.contains(Integer.valueOf((int)var38));
                        if (var4 == 0) {
                           continue label386;
                        }

                        if (!var102 || var4 == 0) {
                           class_1799 var10031 = class_8566.method_5438((int)var38);
                           class_1799 var30 = var58;
                           boolean var104 = class_1799.method_7984(var10031, var30);
                           if (var4 == 0) {
                              continue;
                           }

                           if (var104) {
                              class_2371.set((int)var38, class_1799.field_8037);
                              HashSet.add(Integer.valueOf((int)var38));
                              if (var4 != 0) {
                                 break;
                              }
                           }
                        }

                        var38++;
                     }
                  }

                  var55++;
               }

               if (var4 != 0) {
                  if (var98 != 0) {
                     return;
                  }

                  var98 = 9;
                  boolean var100 = true;
               }

               class_1723 var56 = var98;

               label355:
               while (true) {
                  boolean var103 = true;
                  if (!(var98 < 45)) {
                     return;
                  }

                  var98 = Globals.mc.field_1724.field_7498;
                  class_1723.method_7611((int)var56);
                  class_1799 var59 = class_1735.method_7677();
                  int var101 = 5 >> 3;
                  boolean var105 = true;
                  int var39 = var101;

                  while (var48 < class_2371.size()) {
                     class_1799 var43 = (class_1799)class_2371.get(var39);
                     boolean var10032 = class_1799.method_7960();
                     if (var4 == 0) {
                        continue label355;
                     }

                     label584: {
                        if (var4 != 0) {
                           if (var10032 && var4 != 0) {
                              break label584;
                           }

                           class_1799 var31 = var43;
                           var10032 = class_1799.method_7984(var59, var31);
                        }

                        if (var4 == 0) {
                           continue;
                        }

                        if (var10032) {
                           int var10034;
                           label339: {
                              class_2371.set(var39, class_1799.field_8037);
                              var10034 = Globals.mc.field_1755 instanceof class_479;
                              if (var4 != 0) {
                                 if (var10034 != 0) {
                                    var10034 = 2 ^ 3;
                                    int var106 = 2 ^ 3;
                                    break label339;
                                 }

                                 var10034 = 0;
                              }

                              boolean var10036 = true;
                           }

                           int var65 = var48 + var10034;
                           int var66 = var39;
                           int var34 = var65;
                           Queue.offer(() -> {
                              int var10001x = 5 >> 3;
                              boolean var10003x = true;
                              InventoryUtils.clickSlot(var34, (var10001x != 0));
                           });
                           int var35 = var66;
                           Queue.offer(() -> {
                              int var10003x = 4 ^ 5;
                              int var10000 = var35 + (4 ^ 5);
                              int var10001x = 3 ^ 3;
                              boolean var1x = true;
                              InventoryUtils.clickSlot(var10000, (var10001x != 0));
                           });
                           if (var4 != 0) {
                              break;
                           }
                        }
                     }

                     var39++;
                  }

                  var56++;
               }
            }
         }
      }

      Queue.clear();
   }

   private static class_1799 ղ(class_10302 var0) {
      int var3 = RusherhackImpl33.Ӆ();
      class_10302 var5 = var0;
      boolean var10000 = var5 instanceof class_10306;
      if (var3 != 0) {
         if (var10000) {
            class_10306.comp_3273();
            class_1792 var10002 = (class_1792)class_6880.comp_349();
            return class_1792.method_7854();
         }

         var10000 = var5 instanceof class_10307;
      }

      if (var3 != 0) {
         if (var10000) {
            return class_10307.comp_3274();
         }

         var10000 = var5 instanceof class_10311;
      }

      label68: {
         if (var3 != 0) {
            if (var10000) {
               class_10311 var8 = (class_10311)var5;
               Optional var7 = class_7922.method_46733(class_10311.comp_3275());
               class_6888 var10003 = (class_6888)Optional.get();
               class_6888.method_40239();
               Stream.findFirst();
               class_6880 var10006 = (class_6880)Optional.get();
               class_1792 var10007 = (class_1792)class_6880.comp_349();
               return class_1792.method_7854();
            }

            if (var3 == 0) {
               break label68;
            }

            var10000 = var5 instanceof class_10304;
         }

         if (!var10000) {
            return class_1799.field_8037;
         }
      }

      class_10304.comp_3272();
      Iterator var6 = List.iterator();

      while (Iterator.hasNext()) {
         class_1799 var4 = ղ((class_10302 & class_10302)Iterator.next());

         while (!class_1799.method_7960()) {
            if (var3 != 0) {
               return var4;
            }
         }
      }

      return class_1799.field_8037;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Subscribe
   private void C_04E7(EventPacket$Receive var1) {
      int var4 = RusherhackImpl33.Ӆ();
      Module_1091C1 var5 = this;
      class_2596 var15;
      class_2596 var10001 = var15 = EventPacket.getPacket();
      if (var4 != 0) {
         if (!(var10001 instanceof class_2653)) {
            return;
         }

         var10001 = var15;
      }

      class_2653 var18 = (class_2653)var10001;
      Boolean var10002 = (Boolean)Setting.getValue();
      Object var10003 = Boolean.booleanValue();
      if (var4 != 0) {
         if (var10003 == 0) {
            return;
         }

         var10003 = var5.ω;
         Queue.isEmpty();
      }

      if (var4 != 0) {
         if (var10003 == 0) {
            return;
         }

         var10003 = var5.Module_1091C1;
         Integer var10005 = (Integer)Setting.getValue();
         Timer.ticksPassed(Integer.intValue());
      }

      if (var4 != 0) {
         if (var10003 == 0) {
            return;
         }

         var10003 = var5.RusherhackImpl39;
         Boolean var10004 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      label188:
      if (var4 != 0) {
         if (var10003 != 0) {
            var10003 = var5.ƈ;
            class_8786 var16 = (class_8786)HashMap.get(Setting.getValue());
            class_1703 var6 = Globals.mc.field_1724.field_7512;
            boolean var22 = Globals.mc.field_1724.field_7512 instanceof class_9884;
            if (var4 == 0) {
               break label188;
            }

            if (var22) {
               class_9884 var7 = (class_9884)var6;
               if (var4 == 0 || var16 != null) {
                  class_8786.comp_1933();
                  class_1860.method_64664();
                  Iterator var19 = List.iterator();

                  while (Iterator.hasNext()) {
                     class_10295 var10010 = (class_10295)Iterator.next();
                     class_10302 var17;
                     boolean var10011 = (var17 = class_10295.comp_3258()) instanceof class_10306;
                     class_9884 var10015;
                     if (var4 != 0) {
                        if (var10011) {
                           class_10306 var9 = (class_10306)var17;
                           class_9884.method_61627();
                           class_1735.method_7677();
                           var10015 = class_1799.method_41406(class_10306.comp_3273());
                           if (var4 != 0) {
                              if (var10015 != false) {
                                 var10015 = 2 ^ 3;
                                 int var10017 = 2 ^ 3;
                              } else {
                                 var10015 = false;
                                 boolean var26 = true;
                              }
                           } else {
                              boolean var27 = true;
                           }
                        } else {
                           var10011 = false;
                           boolean var10013 = true;
                        }
                     } else {
                        boolean var25 = true;
                     }

                     while (true) {
                        class_9884 var8 = var10015;
                        var10015 = var17 instanceof class_10307;
                        class_9884 var10020;
                        if (var4 != 0) {
                           if (var10015 != false) {
                              var17 = (class_10307)var17;
                              var10015 = var7;
                              class_9884.method_61627();
                              class_1735.method_7677();
                              class_10307.comp_3274();
                              var10020 = class_1799.method_31574(class_1799.method_7909());
                              if (var4 != 0) {
                                 if (var10020 != false) {
                                    var10020 = 4 ^ 5;
                                    int var10022 = 4 ^ 5;
                                 } else {
                                    var10020 = false;
                                    boolean var30 = true;
                                 }
                              } else {
                                 boolean var31 = true;
                              }
                           } else {
                              var10015 = false;
                              boolean var28 = true;
                           }
                        } else {
                           boolean var29 = true;
                        }

                        class_9884 var20 = var10020;
                        var10020 = var8;
                        if (var4 != 0) {
                           if (var8 == false) {
                              var10020 = var20;
                              if (var20 == false) {
                                 break;
                              }
                           }
                        } else if (var8 == false) {
                           break;
                        }

                        if (var4 != 0) {
                           return;
                        }

                        var10020 = false;
                        boolean var32 = true;
                     }
                  }
               }
            }
         }

         var10003 = Globals.mc.field_1755 instanceof class_490;
      }

      label134: {
         label208: {
            if (var4 != 0) {
               if (var10003 != 0) {
                  if (var4 == 0) {
                     break label134;
                  }

                  Boolean var21 = (Boolean)Setting.getValue();
                  if (Boolean.booleanValue()) {
                     break label208;
                  }
               }

               var10003 = Globals.mc.field_1755 instanceof class_479;
            }

            label209: {
               if (var4 != 0) {
                  if (var10003 == 0) {
                     return;
                  }

                  var10003 = var18;
                  if (var4 == 0) {
                     break label209;
                  }

                  class_2653.method_11450();
               }

               if (var10003 != 0) {
                  return;
               }
            }

            class_2653.method_11449();
            if (class_1799.method_7909() == class_1802.field_8162) {
               return;
            }
         }

         int var10007 = 3 & 4;
         boolean var10009 = true;
         int var10008 = 5 >> 3;
         boolean var23 = true;
         class_746 var14 = Globals.mc.field_1724;
         class_636.method_2906(Globals.mc.field_1724.field_7512.field_7763, var10007, var10008, class_1713.field_7794, var14);
      }

      Timer.reset();
   }

   public static class_3545<class_2371<class_1799>, class_1799> reloadCommand(class_1860<?> var0, int var1, int var2) {
      int var14 = var1;
      class_1860 var18 = var0;
      class_2371 var6 = class_2371.method_10213(var14 * var2, class_1799.field_8037);
      Object var20 = RusherhackImpl33.Ӆ();
      int var10001 = 3 ^ 3;
      boolean var10003 = true;
      int var7 = var10001;
      Object var5 = var20;
      int var12 = var2;
      int var13 = var14;
      C_0104(var18, var13, var12);
      Iterator var15 = class_2371.iterator();

      Object var10004;
      while (true) {
         if (!Iterator.hasNext()) {
            class_1860.method_64664();
            var10004 = List.getFirst();
            break;
         }

         Optional var19 = (Optional)Iterator.next();
         var10004 = var5;
         if (var5 == false) {
            break;
         }

         if (var5 != false && Optional.isPresent()) {
            class_2371.set((int)((class_1856)Optional.get()), ղ(class_1856.method_64673()));
         }

         var7++;
      }

      class_10295 var16 = (class_10295)var10004;
      class_1799 var17 = ղ(class_10295.comp_3258());
      return new class_3545<>(var6, var17);
   }

   public ModuleCommand Ǳ() {
      return new Ŗ(this, this);
   }

   private static boolean RusherhackImpl38(class_1799 var0, class_10302 var1) {
      class_10302 var13 = var1;
      class_1799 var15 = var0;
      int var19 = RusherhackImpl33.Ӆ();
      int var10001 = 3 ^ 3;
      boolean var10003 = true;
      int var5 = var10001;
      int var4 = var19;
      var19 = var13 instanceof class_10306;
      if (var4 != 0) {
         if (var19 != 0) {
            class_10306 var18 = (class_10306)var13;
            return class_1799.method_41406(class_10306.comp_3273());
         }

         var19 = var13 instanceof class_10307;
      }

      if (var4 != 0) {
         if (var19 != 0) {
            class_10307 var17 = (class_10307)var13;
            class_1799 var11 = class_10307.comp_3274();
            return class_1799.method_7973((class_1799)var17, var11);
         }

         var19 = var13 instanceof class_10311;
      }

      if (var4 != 0) {
         if (var19 != 0) {
            class_10311 var16 = (class_10311)var13;
            return class_1799.method_31573(class_10311.comp_3275());
         }

         var19 = var13 instanceof class_10304;
      }

      if (var4 != 0) {
         if (var19 != 0) {
            class_10304.comp_3272();
            Iterator var14 = List.iterator();

            while (Iterator.hasNext()) {
               class_10302 var6 = (class_10302)Iterator.next();
               class_10302 var12 = var6;
               int var10004 = RusherhackImpl38(var15, var12);

               while (var10004 != 0) {
                  var10004 = 4 ^ 5;
                  int var10006 = 4 ^ 5;
                  if (var4 != 0) {
                     return (var10004 != 0);
                  }
               }
            }
         }

         var19 = var5;
      }

      return (var19 != 0);
   }

   @Override
   public AbstractCommand createCommand() {
      return Ǳ();
   }

   public Module_1091C1() {
      Module_1091C1 var4 = this;
      RusherhackImpl33.Ӆ();
      this(WindowViewHandlerBase.$("\\\u0011m\u001bx*k\b\u007f\u001d"), PlayerInput.$("p\u001aY\u001c[\u001c^\u0014I\u001cR\u001bNUI\u001a\u001d\u0016O\u0014[\u0001T\u001bZ"), ModuleCategory.MISC);
      String var10013 = WindowViewHandlerBase.$("(l\u001dv*k\b\u007f\u001d");
      int var10014 = 5 >> 3;
      boolean var10016 = true;
      var4.RusherhackImpl39 = new BooleanSetting(var10013, Boolean.valueOf((var10014 != 0)));
      var4.RusherhackImpl5 = new Ċ(var4, PlayerInput.$("'X\u0016T\u0005X"), WindowViewHandlerBase.$("\u0004p\u0007|\nk\b\u007f\u001d#\u0004x\u0019"));
      String var10011 = PlayerInput.$("{\u0014N\u0001~\u0007\\\u0013I");
      var10014 = 3 & 5;
      var4.Ƃ = new BooleanSetting(var10011, true & true);
      String var10010 = WindowViewHandlerBase.$(" w\u001f|\u0007m\u0006k\u0010");
      int var24 = 3 >> 2;
      boolean var32 = true;
      var4.Module_B1E7B6 = new BooleanSetting(var10010, Boolean.valueOf((var24 != 0)));
      String var10009 = PlayerInput.$("y\u0010Q\u0014D");
      boolean var10012 = true;
      Integer var22 = 5;
      int var25 = 3 >> 2;
      boolean var33 = true;
      Integer var26 = var25;
      boolean var35 = true;
      var4.Ǚ = new NumberSetting<>(var10009, var22, var26, 20);
      var4.Module_1091C1 = new Timer();
      var4.ω = new ConcurrentLinkedQueue<>();
      var4.ƈ = new HashMap<>();
      K = var4;
      String var10002 = WindowViewHandlerBase.$("\u007f\r*\u000fp\u001b|\u001ev\u001br\u001a");
      class_5321 var10005 = class_7924.field_52178;
      String var10 = PlayerInput.$("\u0013YF[\u001cO\u0010J\u001aO\u001eN");
      class_2960 var11 = class_2960.method_60655("rusherhack", var10);
      HashMap.put(
         var10002,
         new class_8786<>(
            class_5321.method_29179(var10005, var11),
            new class_1867(
               WindowViewHandlerBase.$("\u007f\r*\u000fp\u001b|\u001ev\u001br\u001a"),
               class_7710.field_40251,
               new class_1799(class_1802.field_8639),
               List.of(
                  class_1856.method_8101(class_1802.field_8407),
                  class_1856.method_8101(class_1802.field_8054),
                  class_1856.method_8101(class_1802.field_8054),
                  class_1856.method_8101(class_1802.field_8054)
               )
            )
         )
      );
      new class_7803(class_7887.method_46817(), new Ǟ(var4));
      class_7803.method_10419();
      HashMap var10004 = var4.ƈ;
      HashMap.keySet();
      Iterator var12 = Set.iterator();
      HashMap var3 = var10004;

      do {
         if (!Iterator.hasNext()) {
            int var10008 = 4 ^ 5;
            Setting[] var10006 = new Setting[4 ^ 5];
            int var14 = 1;
            var14 = 3 >> 2;
            boolean var23 = true;
            var10006[var14] = var4.RusherhackImpl5;
            Setting.addSubSettings(var10006);
            boolean var19 = true;
            Setting[] var13 = new Setting[4];
            boolean var20 = true;
            int var21 = 2 & 5;
            boolean var28 = true;
            var13[var21] = var4.RusherhackImpl39;
            int var29 = 2 ^ 3;
            var13[2 ^ 3] = var4.Ƃ;
            boolean var30 = true;
            var13[2] = var4.Module_B1E7B6;
            boolean var31 = true;
            var13[3] = var4.Ǚ;
            Module.registerSettings(var13);
            break;
         }

         String var5 = (String)Iterator.next();
         int var16 = 3 & 5;
         String[] var10007 = new String[3 & 5];
         boolean var17 = true;
         int var18 = 5 >> 3;
         boolean var27 = true;
         var10007[var18] = var5;
         StringSetting.addOptions(var10007);
      } while (var3 != false);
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
