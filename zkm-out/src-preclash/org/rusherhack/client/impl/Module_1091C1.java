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
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.item.crafting.display.RecipeDisplayEntry;
import net.minecraft.world.item.crafting.display.RecipeDisplayId;
import net.minecraft.world.item.crafting.display.ShapedCraftingRecipeDisplay;
import net.minecraft.world.item.crafting.display.ShapelessCraftingRecipeDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import net.minecraft.IdentifierException;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.ShapelessRecipe;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.core.NonNullList;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket;
import net.minecraft.network.protocol.game.ServerboundPlaceRecipePacket;
import net.minecraft.resources.Identifier;
import net.minecraft.client.ClientRecipeBook;
import net.minecraft.util.Tuple;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.client.gui.screens.inventory.CraftingScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeCollection;
import net.minecraft.client.gui.screens.recipebook.RecipeUpdateListener;
import net.minecraft.resources.ResourceKey;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.core.Holder;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.data.recipes.packs.VanillaRecipeProvider;
import net.minecraft.data.registries.VanillaRegistries;
import net.minecraft.core.DefaultedRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.inventory.AbstractCraftingMenu;
import net.minecraft.world.item.crafting.display.SlotDisplay.class_10304;
import net.minecraft.world.item.crafting.display.SlotDisplay.class_10305;
import net.minecraft.world.item.crafting.display.SlotDisplay.class_10306;
import net.minecraft.world.item.crafting.display.SlotDisplay.class_10307;
import net.minecraft.world.item.crafting.display.SlotDisplay.class_10311;
import net.minecraft.core.HolderSet.class_6888;
import net.minecraft.world.item.crafting.ShapedRecipePattern.class_8958;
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
   private final NumberSetting<Integer> member_01D9;
   public static Module_1091C1 K;
   private final BooleanSetting RusherhackImpl39;
   private final BooleanSetting field_0182;
   public final HashMap<String, RecipeHolder<?>> member_0188;
   private final Queue<Runnable> member_03C9;
   private final StringSetting RusherhackImpl5;
   private final BooleanSetting Module_B1E7B6;
   private final Timer Module_1091C1;
   private static final Map e = new HashMap(13);

   public static NonNullList<Optional<Ingredient>> C_0104(Recipe<?> var0, int var1, int var2) {
      int var5;
      label58: {
         Recipe var6 = var0;
         int var10000 = RusherhackImpl33.member_04C5();
         var14 = NonNullList.withSize(var1 * var2, Optional.empty());
         var5 = var10000;
         int var18 = var6 instanceof ShapelessRecipe;
         if (var5 != 0) {
            if (var18) {
               ShapelessRecipe var16 = (ShapelessRecipe)var6;
               var18 = 3 ^ 3;
               boolean var10002 = true;
               int var15 = var18;
               IMixinShapelessRecipe.getIngredients();
               Iterator var13 = List.iterator();

               while (Iterator.hasNext()) {
                  Ingredient var17 = (Ingredient)Iterator.next();
                  NonNullList.set(var15, Optional.of(var17));
                  var15++;
               }

               return var14;
            }

            if (var5 == 0) {
               break label58;
            }

            var18 = var6 instanceof ShapedRecipe;
         }

         if (!var18) {
            return var14;
         }
      }

      IMixinShapedRecipe.getPattern();
      IMixinShapedRecipePattern.getData();
      class_8958 var10003 = (class_8958)Optional.get();
      Map var9 = class_8958.key();
      int var10005 = 3 >> 2;
      boolean var10007 = true;
      int var8 = var10005;
      class_8958.pattern();
      Iterator var7 = List.iterator();

      label38:
      while (true) {
         Iterator var20 = Iterator.hasNext();

         label35:
         while (var20 != false) {
            var20 = var7;
            String var10008 = (String)Iterator.next();
            int var12 = (int)String.toCharArray();
            NonNullList var10009 = 3 ^ 3;
            boolean var10011 = true;
            NonNullList var10 = var10009;

            while (var10009 < ((Object[])var12).length) {
               var10009 = var14;
               char var11 = (char)((Object[])var12)[var10];
               int var10010 = var8 * var1 + var10;
               Object var10012 = Map.get(var11);
               var10++;
               NonNullList.set((int)var9, Optional.ofNullable((Ingredient)var10012));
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
      int var4 = RusherhackImpl33.member_04C5();
      Module_1091C1 var5 = this;
      if (var4 != 0) {
         Boolean var10001 = (Boolean)Setting.getValue();
         label558:
         if (Boolean.booleanValue()) {
            Queue var10003 = LocalPlayer.isCreative();
            if (var4 != 0) {
               if (var10003 != false) {
                  break label558;
               }

               var10003 = Globals.mc.screen instanceof RecipeUpdateListener;
            }

            if (var4 != 0) {
               if (var10003 == false) {
                  break label558;
               }

               var10003 = var5.member_03C9;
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

                  var10003 = var5.member_0188;
                  var70 = (AbstractCraftingMenu)Setting.getValue();
                  if (var4 == 0) {
                     break label566;
                  }

                  HashMap.containsKey(var70);
               }

               if (var10003 == 0) {
                  return;
               }

               var70 = (AbstractCraftingMenu)Setting.getValue();
            }

            RecipeHolder var60 = (RecipeHolder)HashMap.get(var70);
            AbstractContainerMenu var15;
            var70 = var15 = Globals.mc.player.containerMenu;
            if (var4 != 0) {
               if (!(Globals.mc.player.containerMenu instanceof AbstractCraftingMenu)) {
                  return;
               }

               var70 = var15;
            }

            if (var4 != 0 && (var40 = var70).equals(Globals.mc.player.inventoryMenu)) {
               Boolean var72 = (Boolean)Setting.getValue();
               if (!Boolean.booleanValue()) {
                  return;
               }
            }

            AbstractCraftingMenu.getSlot(AbstractCraftingMenu.getResultSlot().index);
            ItemStack var62 = Slot.getItem();
            if (var4 != 0 && var60 == null) {
               return;
            }

            Recipe var7;
            Recipe var10009 = var7 = RecipeHolder.value();
            if (var4 != 0) {
               if (!(var10009 instanceof CraftingRecipe)) {
                  return;
               }

               var10009 = var7;
            }

            CraftingRecipe var61 = (CraftingRecipe)var10009;
            boolean var10011 = true;
            boolean var44 = false;
            CraftingRecipe.display();
            Iterator var8 = List.iterator();

            label507:
            while (true) {
               Object var10014;
               if (Iterator.hasNext()) {
                  RecipeDisplay var9 = (RecipeDisplay)Iterator.next();
                  SlotDisplay var10;
                  var10014 = (var10 = RecipeDisplay.result()) instanceof class_10306;
                  if (var4 != 0) {
                     label502: {
                        label501:
                        if (var4 != 0) {
                           if (var10014 != 0) {
                              class_10306 var12 = (class_10306)var10;
                              var10014 = var62;
                              boolean var10016 = ItemStack.a(class_10306.item());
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
                              class_10307.stack();
                              boolean var10017 = ItemStack.a(ItemStack.getItem());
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

                     ItemStack var54 = (ItemStack)var10014;
                     if (var4 != 0) {
                        if (var11 == 0) {
                           if (var4 == 0) {
                              return;
                           }

                           if (var54 == false) {
                              RecipeDisplay var36 = var9;
                              var10014 = 5 >> 3;
                              boolean var78 = true;
                              switch (var36) {
                                 case ShapedCraftingRecipeDisplay var107:
                                    while (false) {
                                    }

                                    label467: {
                                       label466: {
                                          ShapedCraftingRecipeDisplay var16;
                                          var10014 = var16 = (ShapedCraftingRecipeDisplay)var36;
                                          ShapedCraftingRecipeDisplay.height();
                                          var78 = (boolean)var40;
                                          int var82 = AbstractCraftingMenu.getGridHeight();
                                          if (var4 != 0) {
                                             if (var40 > var82) {
                                                break label466;
                                             }

                                             var78 = (boolean)var16;
                                             if (var4 == 0) {
                                                break label467;
                                             }

                                             var82 = ShapedCraftingRecipeDisplay.width();
                                             AbstractCraftingMenu.getGridWidth();
                                          }

                                          if (var78 <= var82) {
                                             break label467;
                                          }
                                       }

                                       var78 = null;
                                       break;
                                    }

                                    ShapedCraftingRecipeDisplay.ingredients();
                                    break;
                                 case ShapelessCraftingRecipeDisplay var108:
                                    ShapelessCraftingRecipeDisplay var17;
                                    var10014 = var17 = (ShapelessCraftingRecipeDisplay)var36;
                                    ShapelessCraftingRecipeDisplay.ingredients();
                                    if (var4 != 0) {
                                       List.size();
                                       if (AbstractCraftingMenu.getGridHeight() <= var40 * AbstractCraftingMenu.getGridWidth()) {
                                          ShapelessCraftingRecipeDisplay.ingredients();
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
                                 SlotDisplay var63;
                                 SlotDisplay var83 = var63 = (SlotDisplay)Iterator.next();
                                 if (var4 != 0) {
                                    boolean var84 = var83 instanceof class_10305;
                                    if (var4 == 0) {
                                       break;
                                    }

                                    if (!var84) {
                                       HashMap.compute(var63, (var0, var1x) -> {
                                          int var4x = RusherhackImpl33.member_04C5();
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
                                 if (var78 >= ContainerUtils.getMenuSize((AbstractContainerMenu)var40)) {
                                    break;
                                 }

                                 var78 = (boolean)var40;
                                 AbstractCraftingMenu.getSlot((int)var42);
                                 ItemStack var64 = Slot.getItem();
                                 HashMap.keySet();
                                 Set.iterator();
                                 if (var4 == 0) {
                                    continue label507;
                                 }

                                 label439:
                                 while (Iterator.hasNext()) {
                                    Object var10022 = Iterator.next();

                                    while (true) {
                                       SlotDisplay var18 = (SlotDisplay)var10022;
                                       SlotDisplay var23 = var18;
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
                                    int var3 = RusherhackImpl33.member_04C5();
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
                              var10024 = (var1x, var2) -> lambda$onUpdate$6(var32, (Integer)var1x, (ItemStack)var2);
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

               LocalPlayer.getRecipeBook();
               ClientRecipeBook.getCollection(CraftingRecipe.recipeBookCategory());
               var8 = List.iterator();

               label413:
               while (Iterator.hasNext()) {
                  RecipeCollection var47 = (RecipeCollection)Iterator.next();
                  RecipeCollection.getRecipes();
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
                        RecipeDisplayEntry var52 = (RecipeDisplayEntry)Iterator.next();

                        do {
                           CraftingRecipe.display();
                           boolean var97 = List.contains(RecipeDisplayEntry.display());
                           if (var4 == 0) {
                              continue label409;
                           }

                           if (!var97) {
                              continue label411;
                           }

                           RecipeDisplayEntry var33 = var52;
                           Queue.offer(() -> {
                              ServerboundPlaceRecipePacket var10002 = new ServerboundPlaceRecipePacket();
                              int var10003x = Globals.mc.player.containerMenu.containerId;
                              RecipeDisplayId var10005x = RecipeDisplayEntry.id();
                              int var10008 = 5 >> 2;
                              this((int)var33, var10005x, (5 >> 2 != 0));
                              ClientPacketListener.send(var10002);
                           });
                        } while (var4 == 0);

                        return;
                     }
                  }
               }

               if (!Queue.isEmpty()) {
                  return;
               }

               Object var87 = AbstractCraftingMenu.getGridWidth();
               int var28 = AbstractCraftingMenu.getGridHeight();
               Object var29 = var40;
               Tuple var46 = reloadCommand((Recipe<?>)var87, (int)var29, var28);
               NonNullList var48 = (NonNullList)Tuple.getA();
               Object var50 = null;
               if (var4 == 0 || var40 instanceof AbstractCraftingMenu) {
                  var50 = IMixinAbstractCraftingMenu.getCraftSlots();
               }

               HashSet var53 = new HashSet();
               int var89 = 5 >> 3;
               boolean var94 = true;
               int var55 = var89;

               InventoryMenu var98;
               label386:
               while (true) {
                  if (!(var48 < NonNullList.size())) {
                     NonNullList.stream();
                     var98 = Stream.allMatch(ItemStack::isEmpty);
                     break;
                  }

                  ItemStack var58 = (ItemStack)NonNullList.get(var55);
                  var98 = ItemStack.isEmpty();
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

                     InventoryMenu var38 = var98;

                     while (CraftingContainer.getItems() < List.size()) {
                        boolean var102 = HashSet.contains(Integer.valueOf((int)var38));
                        if (var4 == 0) {
                           continue label386;
                        }

                        if (!var102 || var4 == 0) {
                           ItemStack var10031 = CraftingContainer.getItem((int)var38);
                           ItemStack var30 = var58;
                           boolean var104 = ItemStack.isSameItem(var10031, var30);
                           if (var4 == 0) {
                              continue;
                           }

                           if (var104) {
                              NonNullList.set((int)var38, ItemStack.EMPTY);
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

               InventoryMenu var56 = var98;

               label355:
               while (true) {
                  boolean var103 = true;
                  if (!(var98 < 45)) {
                     return;
                  }

                  var98 = Globals.mc.player.inventoryMenu;
                  InventoryMenu.getSlot((int)var56);
                  ItemStack var59 = Slot.getItem();
                  int var101 = 5 >> 3;
                  boolean var105 = true;
                  int var39 = var101;

                  while (var48 < NonNullList.size()) {
                     ItemStack var43 = (ItemStack)NonNullList.get(var39);
                     boolean var10032 = ItemStack.isEmpty();
                     if (var4 == 0) {
                        continue label355;
                     }

                     label584: {
                        if (var4 != 0) {
                           if (var10032 && var4 != 0) {
                              break label584;
                           }

                           ItemStack var31 = var43;
                           var10032 = ItemStack.isSameItem(var59, var31);
                        }

                        if (var4 == 0) {
                           continue;
                        }

                        if (var10032) {
                           int var10034;
                           label339: {
                              NonNullList.set(var39, ItemStack.EMPTY);
                              var10034 = Globals.mc.screen instanceof CraftingScreen;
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

   private static ItemStack member_0572(SlotDisplay var0) {
      int var3 = RusherhackImpl33.member_04C5();
      SlotDisplay var5 = var0;
      boolean var10000 = var5 instanceof class_10306;
      if (var3 != 0) {
         if (var10000) {
            class_10306.item();
            Item var10002 = (Item)Holder.value();
            return Item.getDefaultInstance();
         }

         var10000 = var5 instanceof class_10307;
      }

      if (var3 != 0) {
         if (var10000) {
            return class_10307.stack();
         }

         var10000 = var5 instanceof class_10311;
      }

      label68: {
         if (var3 != 0) {
            if (var10000) {
               class_10311 var8 = (class_10311)var5;
               Optional var7 = DefaultedRegistry.get(class_10311.tag());
               class_6888 var10003 = (class_6888)Optional.get();
               class_6888.stream();
               Stream.findFirst();
               Holder var10006 = (Holder)Optional.get();
               Item var10007 = (Item)Holder.value();
               return Item.getDefaultInstance();
            }

            if (var3 == 0) {
               break label68;
            }

            var10000 = var5 instanceof class_10304;
         }

         if (!var10000) {
            return ItemStack.EMPTY;
         }
      }

      class_10304.contents();
      Iterator var6 = List.iterator();

      while (Iterator.hasNext()) {
         ItemStack var4 = member_0572((SlotDisplay & SlotDisplay)Iterator.next());

         while (!ItemStack.isEmpty()) {
            if (var3 != 0) {
               return var4;
            }
         }
      }

      return ItemStack.EMPTY;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Subscribe
   private void C_04E7(EventPacket$Receive var1) {
      int var4 = RusherhackImpl33.member_04C5();
      Module_1091C1 var5 = this;
      Packet var15;
      Packet var10001 = var15 = EventPacket.getPacket();
      if (var4 != 0) {
         if (!(var10001 instanceof ClientboundContainerSetSlotPacket)) {
            return;
         }

         var10001 = var15;
      }

      ClientboundContainerSetSlotPacket var18 = (ClientboundContainerSetSlotPacket)var10001;
      Boolean var10002 = (Boolean)Setting.getValue();
      Object var10003 = Boolean.booleanValue();
      if (var4 != 0) {
         if (var10003 == 0) {
            return;
         }

         var10003 = var5.member_03C9;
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
            var10003 = var5.member_0188;
            RecipeHolder var16 = (RecipeHolder)HashMap.get(Setting.getValue());
            AbstractContainerMenu var6 = Globals.mc.player.containerMenu;
            boolean var22 = Globals.mc.player.containerMenu instanceof AbstractCraftingMenu;
            if (var4 == 0) {
               break label188;
            }

            if (var22) {
               AbstractCraftingMenu var7 = (AbstractCraftingMenu)var6;
               if (var4 == 0 || var16 != null) {
                  RecipeHolder.value();
                  Recipe.display();
                  Iterator var19 = List.iterator();

                  while (Iterator.hasNext()) {
                     RecipeDisplay var10010 = (RecipeDisplay)Iterator.next();
                     SlotDisplay var17;
                     boolean var10011 = (var17 = RecipeDisplay.result()) instanceof class_10306;
                     AbstractCraftingMenu var10015;
                     if (var4 != 0) {
                        if (var10011) {
                           class_10306 var9 = (class_10306)var17;
                           AbstractCraftingMenu.getResultSlot();
                           Slot.getItem();
                           var10015 = ItemStack.a(class_10306.item());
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
                        AbstractCraftingMenu var8 = var10015;
                        var10015 = var17 instanceof class_10307;
                        AbstractCraftingMenu var10020;
                        if (var4 != 0) {
                           if (var10015 != false) {
                              var17 = (class_10307)var17;
                              var10015 = var7;
                              AbstractCraftingMenu.getResultSlot();
                              Slot.getItem();
                              class_10307.stack();
                              var10020 = ItemStack.a(ItemStack.getItem());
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

                        AbstractCraftingMenu var20 = var10020;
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

         var10003 = Globals.mc.screen instanceof InventoryScreen;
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

               var10003 = Globals.mc.screen instanceof CraftingScreen;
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

                  ClientboundContainerSetSlotPacket.getSlot();
               }

               if (var10003 != 0) {
                  return;
               }
            }

            ClientboundContainerSetSlotPacket.getItem();
            if (ItemStack.getItem() == class_1802.AIR) {
               return;
            }
         }

         int var10007 = 3 & 4;
         boolean var10009 = true;
         int var10008 = 5 >> 3;
         boolean var23 = true;
         LocalPlayer var14 = Globals.mc.player;
         MultiPlayerGameMode.handleInventoryMouseClick(Globals.mc.player.containerMenu.containerId, var10007, var10008, ClickType.QUICK_MOVE, var14);
      }

      Timer.reset();
   }

   public static Tuple<NonNullList<ItemStack>, ItemStack> reloadCommand(Recipe<?> var0, int var1, int var2) {
      int var14 = var1;
      Recipe var18 = var0;
      NonNullList var6 = NonNullList.withSize(var14 * var2, ItemStack.EMPTY);
      Object var20 = RusherhackImpl33.member_04C5();
      int var10001 = 3 ^ 3;
      boolean var10003 = true;
      int var7 = var10001;
      Object var5 = var20;
      int var12 = var2;
      int var13 = var14;
      C_0104(var18, var13, var12);
      Iterator var15 = NonNullList.iterator();

      Object var10004;
      while (true) {
         if (!Iterator.hasNext()) {
            Recipe.display();
            var10004 = List.getFirst();
            break;
         }

         Optional var19 = (Optional)Iterator.next();
         var10004 = var5;
         if (var5 == false) {
            break;
         }

         if (var5 != false && Optional.isPresent()) {
            NonNullList.set((int)((Ingredient)Optional.get()), member_0572(Ingredient.display()));
         }

         var7++;
      }

      RecipeDisplay var16 = (RecipeDisplay)var10004;
      ItemStack var17 = member_0572(RecipeDisplay.result());
      return new Tuple<>(var6, var17);
   }

   public ModuleCommand member_01F1() {
      return new member_0156(this, this);
   }

   private static boolean RusherhackImpl38(ItemStack var0, SlotDisplay var1) {
      SlotDisplay var13 = var1;
      ItemStack var15 = var0;
      int var19 = RusherhackImpl33.member_04C5();
      int var10001 = 3 ^ 3;
      boolean var10003 = true;
      int var5 = var10001;
      int var4 = var19;
      var19 = var13 instanceof class_10306;
      if (var4 != 0) {
         if (var19 != 0) {
            class_10306 var18 = (class_10306)var13;
            return ItemStack.a(class_10306.item());
         }

         var19 = var13 instanceof class_10307;
      }

      if (var4 != 0) {
         if (var19 != 0) {
            class_10307 var17 = (class_10307)var13;
            ItemStack var11 = class_10307.stack();
            return ItemStack.matches((ItemStack)var17, var11);
         }

         var19 = var13 instanceof class_10311;
      }

      if (var4 != 0) {
         if (var19 != 0) {
            class_10311 var16 = (class_10311)var13;
            return ItemStack.a(class_10311.tag());
         }

         var19 = var13 instanceof class_10304;
      }

      if (var4 != 0) {
         if (var19 != 0) {
            class_10304.contents();
            Iterator var14 = List.iterator();

            while (Iterator.hasNext()) {
               SlotDisplay var6 = (SlotDisplay)Iterator.next();
               SlotDisplay var12 = var6;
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
      return member_01F1();
   }

   public Module_1091C1() {
      Module_1091C1 var4 = this;
      RusherhackImpl33.member_04C5();
      this(WindowViewHandlerBase.$("\\\u0011m\u001bx*k\b\u007f\u001d"), PlayerInput.$("p\u001aY\u001c[\u001c^\u0014I\u001cR\u001bNUI\u001a\u001d\u0016O\u0014[\u0001T\u001bZ"), ModuleCategory.MISC);
      String var10013 = WindowViewHandlerBase.$("(l\u001dv*k\b\u007f\u001d");
      int var10014 = 5 >> 3;
      boolean var10016 = true;
      var4.RusherhackImpl39 = new BooleanSetting(var10013, Boolean.valueOf((var10014 != 0)));
      var4.RusherhackImpl5 = new member_010A(var4, PlayerInput.$("'X\u0016T\u0005X"), WindowViewHandlerBase.$("\u0004p\u0007|\nk\b\u007f\u001d#\u0004x\u0019"));
      String var10011 = PlayerInput.$("{\u0014N\u0001~\u0007\\\u0013I");
      var10014 = 3 & 5;
      var4.field_0182 = new BooleanSetting(var10011, true & true);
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
      var4.member_01D9 = new NumberSetting<>(var10009, var22, var26, 20);
      var4.Module_1091C1 = new Timer();
      var4.member_03C9 = new ConcurrentLinkedQueue<>();
      var4.member_0188 = new HashMap<>();
      K = var4;
      String var10002 = WindowViewHandlerBase.$("\u007f\r*\u000fp\u001b|\u001ev\u001br\u001a");
      ResourceKey var10005 = Registries.RECIPE;
      String var10 = PlayerInput.$("\u0013YF[\u001cO\u0010J\u001aO\u001eN");
      Identifier var11 = Identifier.fromNamespaceAndPath("rusherhack", var10);
      HashMap.put(
         var10002,
         new RecipeHolder<>(
            ResourceKey.a(var10005, var11),
            new ShapelessRecipe(
               WindowViewHandlerBase.$("\u007f\r*\u000fp\u001b|\u001ev\u001br\u001a"),
               CraftingBookCategory.MISC,
               new ItemStack(class_1802.FIREWORK_ROCKET),
               List.of(
                  Ingredient.a(class_1802.PAPER),
                  Ingredient.a(class_1802.GUNPOWDER),
                  Ingredient.a(class_1802.GUNPOWDER),
                  Ingredient.a(class_1802.GUNPOWDER)
               )
            )
         )
      );
      new VanillaRecipeProvider(VanillaRegistries.createLookup(), new method_01DE(var4));
      VanillaRecipeProvider.buildRecipes();
      HashMap var10004 = var4.member_0188;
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
            var13[2 ^ 3] = var4.field_0182;
            boolean var30 = true;
            var13[2] = var4.Module_B1E7B6;
            boolean var31 = true;
            var13[3] = var4.member_01D9;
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
