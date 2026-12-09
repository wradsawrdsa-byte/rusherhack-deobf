package org.rusherhack.client.impl;

import java.awt.Color;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.minecraft.IdentifierException;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.AnvilScreen;
import net.minecraft.client.gui.screens.inventory.CraftingScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.HorseInventoryScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeUpdateListener;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.client.gui.components.Button.class_4241;
import net.minecraft.client.gui.components.Button.class_7840;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.gui.IMixinAbstractContainerScreen;
import org.rusherhack.client.api.accessors.gui.IMixinScreen;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.events.client.screen.EventScreen;
import org.rusherhack.client.api.events.client.screen.EventScreen$BuildButtons;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.setting.ItemListSetting;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.events.game.EventCancellableImpl20;
import org.rusherhack.client.impl.events.game.render.EventCancellableImpl2;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;

public final class Module_8EDE0D extends ToggleableModule {
   private final BooleanSetting member_0102;
   public final ListSetting<Item> field_020C;
   private final BooleanSetting member_0548;
   public final EnumSetting<member_00D0> RusherhackImpl21;
   public final NumberSetting<Integer> Rusherhack$153;
   public final EnumSetting<member_00D0> Render$4;
   public EventCancellableImpl10 CommandImpl14;
   public final ListSetting<Item> Module_812EEF;
   public final ListSetting<Item> member_0208;
   public final BooleanSetting C_038E;
   public final EnumSetting<EventCancellableImpl10> Module_150758;
   private final Rusherhack$144 ColorSetting$7;
   public final NumberSetting<Integer> C_03B6;
   public final EnumSetting<member_00D0> Rusherhack$12;
   private Button ResizeableWindowImpl6;
   private final Rusherhack$141 Rusherhack$53;
   public final BooleanSetting EventImpl3;
   private final Rusherhack$114 Module_8C7096;
   public final ListSetting<Item> Rusherhack$67;
   private final BooleanSetting field_0418;
   private Button member_056F;
   public final NumberSetting<Integer> member_04F8;
   public final ListSetting<Item> L;
   public EditBox Rusherhack$160;
   public final ListSetting<Item> Module_C30314;
   private final ColorSetting C_0122;
   private final ColorSetting ResizeableHudElementImpl;
   public final BooleanSetting field_0460;
   private static final long keyCodec = 30486232021665L;
   private static final Map e = new HashMap(13);

   public boolean member_04B2(ItemStack var1) {
      ItemStack var13 = var1;
      boolean var5 = Block.byItem(ItemStack.getItem()) instanceof ShulkerBoxBlock;
      EditBox.getValue();
      String.toLowerCase();
      String[] var12 = String.split(org.rusherhack.client.impl.render.RenderImpl3.member_01E4("\u000e"));
      ItemStack.getDisplayName();
      Component.getString();
      String var7 = String.toLowerCase();
      int var10007 = RusherhackImpl33.RusherhackImpl10();
      Object var10008 = 2 & 5;
      boolean var10010 = true;
      Object var8 = var10008;
      int var4 = var10007;
      String[] var9 = var12;
      int var10 = var12.length;
      String var21 = 2 & 5;
      boolean var10009 = true;
      String var11 = var21;

      while (true) {
         if (var21 < var10) {
            String var6 = var9[var11];
            var21 = var7;
            String.toLowerCase();
            var10009 = String.contains(var6);
            if (var4 != 0 || var4 != 0) {
               break;
            }

            if (!var10009) {
               ItemStack.getItem();
               Item.getDescriptionId();
               String.toLowerCase();
               boolean var10013 = String.contains(var6);
               if (var4 != 0) {
                  continue;
               }

               if (!var10013) {
                  var11++;
                  continue;
               }
            }

            var8 = true;
            break;
         }

         var21 = (String)var8;
         break;
      }

      if (var21 == false) {
         if (var4 != 0) {
            return var5;
         }

         if (var5) {
            List var22 = ItemUtils.getContainerItemsFromStack(var13);
            Iterator var18 = List.iterator();

            label83:
            while (true) {
               Iterator var24 = Iterator.hasNext();

               while (var24 != false) {
                  var24 = var18;
                  ItemStack var19 = (ItemStack)Iterator.next();
                  ItemStack.getDisplayName();
                  Component.getString();
                  var11 = String.toLowerCase();
                  String[] var16 = var12;
                  int var14 = var12.length;
                  String var25 = 5 >> 3;
                  boolean var10015 = true;
                  if (var4 != 0) {
                     return (boolean)var22;
                  }

                  String var15 = var25;

                  while (true) {
                     if (!(var25 < var14)) {
                        continue label83;
                     }

                     var7 = var16[var15];
                     var25 = var11;
                     String.toLowerCase();
                     var10015 = String.contains(var7);
                     if (var4 != 0) {
                        break;
                     }

                     label76: {
                        if (var4 == 0) {
                           if (var10015 == false) {
                              ItemStack.getItem();
                              Item.getDescriptionId();
                              String.toLowerCase();
                              boolean var10019 = String.contains(var7);
                              if (var4 != 0) {
                                 continue;
                              }

                              if (!var10019) {
                                 break label76;
                              }
                           }

                           var10015 = true;
                           boolean var10017 = true;
                        }

                        var8 = var10015;
                        if (var4 == 0) {
                           continue label83;
                        }
                     }

                     var15++;
                  }
               }

               return (boolean)var8;
            }
         }
      }

      return (boolean)var8;
   }

   public boolean Module_2C3908(Screen var1) {
      int var4 = RusherhackImpl33.RusherhackImpl10();
      Screen var5 = var1;
      if (var5 == null || var5 instanceof RecipeUpdateListener || var5 instanceof CreativeModeInventoryScreen || var5 instanceof HorseInventoryScreen) {
         boolean var8 = true;
         return false;
      } else if (var5 instanceof CraftingScreen) {
         int var6 = 5 >> 3;
         boolean var7 = true;
         return (var6 != 0);
      } else if (var5 instanceof AnvilScreen) {
         int var10000 = 2 & 5;
         boolean var10002 = true;
         return (var10000 != 0);
      } else {
         return var5 instanceof AbstractContainerScreen;
      }
   }

   @Subscribe(stage = Stage.PRE)
   private void member_039D(EventCancellableImpl2 var1) {
      int var4 = RusherhackImpl33.member_04C5();
      Module_8EDE0D var5 = this;
      Slot var8 = EventCancellableImpl2.GlobalsImpl5();
      if (Slot.hasItem()) {
         Object var7;
         Object var10007;
         GuiGraphics var9 = EventCancellableImpl2.Module_B2AB97();
         ItemStack var6 = Slot.getItem();
         var7 = Block.byItem(ItemStack.getItem()) instanceof ShulkerBoxBlock;
         Boolean var10006 = (Boolean)Setting.getValue();
         var10007 = Boolean.booleanValue();
         label73:
         if (var4 != 0) {
            label71: {
               if (var10007 != 0) {
                  var10007 = var5.Rusherhack$160;
                  if (var4 == 0) {
                     break label71;
                  }

                  if (var5.Rusherhack$160 != null) {
                     var10007 = Globals.mc.screen instanceof AbstractContainerScreen;
                     if (var4 == 0) {
                        break label73;
                     }

                     if (var10007 != 0) {
                        var10007 = var5.Rusherhack$160;
                        EditBox.getValue();
                        boolean var10009 = String.isBlank();
                        if (var4 == 0) {
                           break label73;
                        }

                        if (!var10009) {
                           boolean var10010 = member_04B2(var6);
                           if (var4 == 0) {
                              break label73;
                           }

                           if (var10010) {
                              boolean var10016 = true;
                              int var10013 = var8.x + 16;
                              boolean var10017 = true;
                              GuiGraphics.a(var8.y, var10013, var8.y + 16, (int)var5.C_0122, ColorSetting.getValueRGB());
                              return;
                           }
                        }
                     }
                  }
               }

               var10007 = var5.member_0548;
               Setting.getValue();
            }

            Boolean.booleanValue();
         }

         if (var4 != 0) {
            if (var10007 == 0) {
               return;
            }

            var10007 = var7;
         }

         if (var10007 != 0) {
            boolean var11 = true;
            int var10 = var8.x + 16;
            boolean var10014 = true;
            GuiGraphics.a(var8.y, var10, var8.y + 16, (int)var5.ResizeableHudElementImpl, ColorSetting.getValueRGB());
         }
      }
   }

   public Module_8EDE0D() {
      Module_8EDE0D var3;
      label171: {
         Module_8EDE0D var4;
         label172: {
            var4 = this;
            this(EnchantReference.$("t:E0P\u0001Y'B6"), org.rusherhack.client.impl.render.RenderImpl3.member_01E4("\u0019@,Z5T,\\;T4Y!\u0015+A=T4\u001a>\\4Yx\\,P5FxS*Z5\u0015;Z6A9\\6P*F"), ModuleCategory.MISC);
            String var10009 = EnchantReference.$("\u0000D6E-_1");
            String var10010 = org.rusherhack.client.impl.render.RenderImpl3.member_01E4("\u0019Q<\u0015\u000bA=T4\u001a\u001e\\4YxW-A,Z6FxA7\u0015;Z6A9\\6P*\u0015?@1F");
            int var10013 = 2 ^ 3;
            var4.member_0102 = new BooleanSetting(var10009, var10010, true ^ true);
            String var10008 = EnchantReference.$("d1T\u0001^,W+V1");
            var10009 = org.rusherhack.client.impl.render.RenderImpl3.member_01E4("`+PxA0Pxf,P9Yws1Y4\u0015;Z6S1RxA7\u0015<P,P*X1[=\u0015/]1V0\u00151A=X+\u0015,Zx@+P");
            int var51 = 5 >> 3;
            int var10012 = 1;
            var4.EventImpl3 = new BooleanSetting(var10008, var10009, Boolean.valueOf((var51 != 0)));
            var4.Module_150758 = new EnumSetting<>(EnchantReference.$("|-U'"), EventCancellableImpl10.OFF);
            var4.RusherhackImpl21 = new EnumSetting<>(org.rusherhack.client.impl.render.RenderImpl3.member_01E4("f,P9Y\u0015Z<P"), member_00D0.ALL);
            var4.Render$4 = new EnumSetting<>(EnchantReference.$("w+].|-U'"), member_00D0.WHITELIST);
            var4.Rusherhack$12 = new EnumSetting<>(org.rusherhack.client.impl.render.RenderImpl3.member_01E4("\u001cG7E\u0015Z<P"), member_00D0.ALL);
            String var10003 = EnchantReference.$("\u0011E'P.\u0011\u0015Y+E']+B6");
            int var10004 = 2 & 5;
            int var10006 = 1;
            Item[] var30 = new Item[var10004];
            var10006 = true;
            (new ItemListSetting(var10003, var30)).Module_C30314 = ListSetting.setVisibility(() -> {
               int var3x = RusherhackImpl33.member_04C5();
               EventCancellableImpl10 var10001 = (EventCancellableImpl10)Setting.getValue();
               boolean var10002 = EventCancellableImpl10.equals(EventCancellableImpl10.STEAL);
               if (var3x != 0) {
                  if (var10002) {
                     EnumSetting var5x = this.RusherhackImpl21;
                     member_00D0 var10003x = (member_00D0)Setting.getValue();
                     boolean var10004x = member_00D0.equals(member_00D0.WHITELIST);
                     if (var3x == 0) {
                        return (boolean)var5x;
                     }

                     if (var10004x) {
                        int var10006x = 4 ^ 5;
                        return true ^ true;
                     }
                  }

                  var10002 = false;
                  boolean var4x = true;
               }

               return var10002;
            });
            String var31 = org.rusherhack.client.impl.render.RenderImpl3.member_01E4("f,P9Yxw4T;^4\\+A");
            int var10005 = 2 & 5;
            boolean var10007 = true;
            Item[] var32 = new Item[var10005];
            var10007 = true;
            (new ItemListSetting(var31, var32)).member_0208 = ListSetting.setVisibility(() -> {
               int var3x = RusherhackImpl33.RusherhackImpl10();
               EventCancellableImpl10 var10001 = (EventCancellableImpl10)Setting.getValue();
               boolean var10002 = EventCancellableImpl10.equals(EventCancellableImpl10.STEAL);
               if (var3x == 0) {
                  if (var10002) {
                     EnumSetting var5x = this.RusherhackImpl21;
                     member_00D0 var10003x = (member_00D0)Setting.getValue();
                     boolean var10004x = member_00D0.equals(member_00D0.BLACKLIST);
                     if (var3x != 0) {
                        return (boolean)var5x;
                     }

                     if (var10004x) {
                        int var10006x = 3 >> 1;
                        return (3 >> 1 != 0);
                     }
                  }

                  var10002 = false;
                  boolean var4x = true;
               }

               return var10002;
            });
            String var33 = EnchantReference.$("w+].\u0011\u0015Y+E']+B6");
            var10006 = 5 >> 3;
            boolean var39 = true;
            Item[] var36 = new Item[var10006];
            boolean var40 = true;
            (new ItemListSetting(var33, var36)).L = ListSetting.setVisibility(() -> {
               int var3x = RusherhackImpl33.RusherhackImpl10();
               EventCancellableImpl10 var10001 = (EventCancellableImpl10)Setting.getValue();
               boolean var10002 = EventCancellableImpl10.equals(EventCancellableImpl10.FILL);
               if (var3x == 0) {
                  if (var10002) {
                     EnumSetting var5x = this.RusherhackImpl21;
                     member_00D0 var10003x = (member_00D0)Setting.getValue();
                     boolean var10004x = member_00D0.equals(member_00D0.WHITELIST);
                     if (var3x != 0) {
                        return (boolean)var5x;
                     }

                     if (var10004x) {
                        int var10006x = 4 ^ 5;
                        return true ^ true;
                     }
                  }

                  var10002 = false;
                  boolean var4x = true;
               }

               return var10002;
            });
            RusherhackImpl33.member_04C5();
            String var38 = org.rusherhack.client.impl.render.RenderImpl3.member_01E4("\u001e\\4Yxw4T;^4\\+A");
            int var41 = 3 & 4;
            boolean var52 = true;
            Item[] var42 = new Item[var41];
            boolean var53 = true;
            (new ItemListSetting(var38, var42)).field_020C = ListSetting.setVisibility(() -> {
               int var3x = RusherhackImpl33.RusherhackImpl10();
               EventCancellableImpl10 var10001 = (EventCancellableImpl10)Setting.getValue();
               boolean var10002 = EventCancellableImpl10.equals(EventCancellableImpl10.FILL);
               if (var3x == 0) {
                  if (var10002) {
                     EnumSetting var5x = this.RusherhackImpl21;
                     member_00D0 var10003x = (member_00D0)Setting.getValue();
                     boolean var10004x = member_00D0.equals(member_00D0.BLACKLIST);
                     if (var3x != 0) {
                        return (boolean)var5x;
                     }

                     if (var10004x) {
                        int var10006x = 3 & 5;
                        return true & true;
                     }
                  }

                  var10002 = false;
                  boolean var4x = true;
               }

               return var10002;
            });
            var10008 = EnchantReference.$("u0^2\u0011\u0015Y+E']+B6");
            int var46 = 3 >> 2;
            int var10011 = 1;
            Item[] var47 = new Item[var46];
            var10011 = true;
            (new ItemListSetting(var10008, var47)).Module_812EEF = ListSetting.setVisibility(() -> {
               int var3x = RusherhackImpl33.member_04C5();
               EventCancellableImpl10 var10001 = (EventCancellableImpl10)Setting.getValue();
               boolean var10002 = EventCancellableImpl10.equals(EventCancellableImpl10.DROP);
               if (var3x != 0) {
                  if (var10002) {
                     EnumSetting var5x = this.RusherhackImpl21;
                     member_00D0 var10003x = (member_00D0)Setting.getValue();
                     boolean var10004x = member_00D0.equals(member_00D0.WHITELIST);
                     if (var3x == 0) {
                        return (boolean)var5x;
                     }

                     if (var10004x) {
                        int var10006x = 2 ^ 3;
                        return true ^ true;
                     }
                  }

                  var10002 = false;
                  boolean var4x = true;
               }

               return var10002;
            });
            var10009 = org.rusherhack.client.impl.render.RenderImpl3.member_01E4("\u001cG7Exw4T;^4\\+A");
            int var54 = 3 ^ 3;
            var10012 = true;
            Item[] var55 = new Item[var54];
            var10012 = true;
            (new ItemListSetting(var10009, var55)).Rusherhack$67 = ListSetting.setVisibility(() -> {
               int var3x = RusherhackImpl33.member_04C5();
               EventCancellableImpl10 var10001 = (EventCancellableImpl10)Setting.getValue();
               boolean var10002 = EventCancellableImpl10.equals(EventCancellableImpl10.DROP);
               if (var3x != 0) {
                  if (var10002) {
                     EnumSetting var5x = this.RusherhackImpl21;
                     member_00D0 var10003x = (member_00D0)Setting.getValue();
                     boolean var10004x = member_00D0.equals(member_00D0.BLACKLIST);
                     if (var3x == 0) {
                        return (boolean)var5x;
                     }

                     if (var10004x) {
                        int var10006x = 3 & 5;
                        return true & true;
                     }
                  }

                  var10002 = false;
                  boolean var4x = true;
               }

               return var10002;
            });
            var3 = var4;
            var10008 = EnchantReference.$("b6T#]\u0006T.P;");
            var10011 = 4 ^ 5;
            Integer var49 = 4 ^ 5;
            int var56 = 2 & 5;
            var10012 = true;
            Integer var57 = var56;
            int var77 = 1;
            (new NumberSetting<Integer>(var10008, var49, var57, 20)).C_03B6 = NumberSetting.setVisibility(() -> {
               EventCancellableImpl10 var10001 = (EventCancellableImpl10)Setting.getValue();
               return EventCancellableImpl10.equals(EventCancellableImpl10.STEAL);
            });
            var10009 = org.rusherhack.client.impl.render.RenderImpl3.member_01E4("s1Y4q=Y9L");
            var10012 = 3 >> 1;
            Integer var58 = 3 >> 1;
            var10011 = 2 & 5;
            var77 = true;
            Integer var64 = var10011;
            int var10014 = 1;
            (new NumberSetting<Integer>(var10009, var58, var64, 20)).Rusherhack$153 = NumberSetting.setVisibility(() -> {
               EventCancellableImpl10 var10001 = (EventCancellableImpl10)Setting.getValue();
               return EventCancellableImpl10.equals(EventCancellableImpl10.FILL);
            });
            var10010 = EnchantReference.$("\u0006C-A\u0006T.P;");
            var77 = 3 >> 1;
            var64 = 3 >> 1;
            var10012 = 2 & 5;
            var10014 = true;
            Integer var72 = var10012;
            int var10015 = 1;
            (new NumberSetting<Integer>(var10010, var64, var72, 20)).member_04F8 = NumberSetting.setVisibility(() -> {
               EventCancellableImpl10 var10001 = (EventCancellableImpl10)Setting.getValue();
               return EventCancellableImpl10.equals(EventCancellableImpl10.DROP);
            });
            String var10027 = org.rusherhack.client.impl.render.RenderImpl3.member_01E4("\u000bP9G;]");
            String var10028 = EnchantReference.$("\u0003U&BbPbB'P0R*\u0011 P0\u00116^bY+V*]+V*EbB2T!X$X!\u0011+E'\\1");
            int var10031 = 3 & 5;
            var4.field_0460 = new BooleanSetting(var10027, var10028, true & true);
            var10027 = org.rusherhack.client.impl.render.RenderImpl3.member_01E4("\u000bT.P");
            var10028 = EnchantReference.$("\u0011P4T1\u00116Y'\u00116T:EbX,\u00116Y'\u00111T#C!YbA0^/A6");
            var10031 = 2 ^ 3;
            var4.field_0418 = new BooleanSetting(var10027, var10028, true ^ true);
            String var10026 = org.rusherhack.client.impl.render.RenderImpl3.member_01E4("\u001e\\4A=G");
            var10027 = EnchantReference.$("\u0004X.E'CbE*TbX6T/BbW-CbE*TbB6T#]bP,UbW+].\u0011 D6E-_1");
            int var114 = 2 & 5;
            boolean var10030 = true;
            var4.C_038E = new BooleanSetting(var10026, var10027, Boolean.valueOf((var114 != 0)));
            var4.C_0122 = new ColorSetting(org.rusherhack.client.impl.render.RenderImpl3.member_01E4("v7Y7G"), Color.CYAN);
            String var10024 = EnchantReference.$("b*D.Z'C\nX%Y.X%Y6");
            int var10025 = 3 ^ 3;
            boolean var112 = true;
            var4.member_0548 = new BooleanSetting(var10024, Boolean.valueOf((var10025 != 0)));
            var4.ResizeableHudElementImpl = new ColorSetting(org.rusherhack.client.impl.render.RenderImpl3.member_01E4("v7Y7G"), Color.RED);
            var4.ColorSetting$7 = new Rusherhack$144(var4);
            var4.Rusherhack$53 = new Rusherhack$141(var4);
            var4.Module_8C7096 = new Rusherhack$114(var4);
            Object var16 = null;
            var4.member_056F = (Button)var16;
            Object var17 = null;
            var4.ResizeableWindowImpl6 = (Button)var17;
            Object var18 = null;
            var4.Rusherhack$160 = (EditBox)var18;
            EventCancellableImpl10 var19 = EventCancellableImpl10.OFF;
            var4.CommandImpl14 = var19;
            int var73 = 4 ^ 5;
            Setting[] var60 = new Setting[4 ^ 5];
            int var74 = 1;
            var74 = 3 >> 2;
            var10014 = true;
            var60[var74] = var4.EventImpl3;
            Setting.addSubSettings(var60);
            int var80 = 1;
            Setting[] var66 = new Setting[3];
            var80 = true;
            var80 = 5 >> 3;
            var10015 = true;
            var66[var80] = var4.field_0418;
            var10015 = 5 >> 2;
            var66[5 >> 2] = var4.C_038E;
            int var91 = 1;
            var66[2] = var4.C_0122;
            Setting.addSubSettings(var66);
            var10014 = 3 & 5;
            Setting[] var76 = new Setting[3 & 5];
            int var87 = 1;
            var87 = 2 & 5;
            boolean var10016 = true;
            var76[var87] = var4.ResizeableHudElementImpl;
            Setting.addSubSettings(var76);
            var91 = true;
            Setting[] var83 = new Setting[16];
            var91 = true;
            var91 = 3 >> 2;
            int var10017 = 1;
            var83[var91] = var4.member_0102;
            var10017 = 5 >> 2;
            var83[5 >> 2] = var4.Module_150758;
            boolean var96 = true;
            var83[2] = var4.RusherhackImpl21;
            var96 = true;
            var83[3] = var4.Render$4;
            var96 = true;
            var83[4] = var4.Rusherhack$12;
            var96 = true;
            var83[5] = var4.Module_C30314;
            var96 = true;
            var83[6] = var4.member_0208;
            var96 = true;
            var83[7] = var4.L;
            var96 = true;
            var83[8] = var4.field_020C;
            var96 = true;
            var83[9] = var4.Module_812EEF;
            var96 = true;
            var83[10] = var4.Rusherhack$67;
            var96 = true;
            var83[11] = var4.C_03B6;
            var96 = true;
            var83[12] = var4.Rusherhack$153;
            var96 = true;
            var83[13] = var4.member_04F8;
            var96 = true;
            var83[14] = var4.field_0460;
            var96 = true;
            var83[15] = var4.member_0548;
            Module.registerSettings(var83);
            EventBus.subscribe(var4.ColorSetting$7);
            EventBus.subscribe(var4.Rusherhack$53);
            EventBus.subscribe(var4.Module_8C7096);
            RusherhackImpl5 var10 = new RusherhackImpl5(EnchantReference.$("T:E0P!Y'B6"), org.rusherhack.client.impl.render.RenderImpl3.member_01E4(">\\4Y\u0007B0\\,P4\\+A"));
            RusherhackImpl5 var11 = new RusherhackImpl5(EnchantReference.$("T:E0P!Y'B6"), org.rusherhack.client.impl.render.RenderImpl3.member_01E4(">\\4Y\u0007W4T;^4\\+A"));
            RusherhackImpl5 var6 = new RusherhackImpl5(EnchantReference.$("T:E0P!Y'B6"), org.rusherhack.client.impl.render.RenderImpl3.member_01E4("F,P9Y\u0007B0\\,P4\\+A"));
            RusherhackImpl5 var7 = new RusherhackImpl5(EnchantReference.$("T:E0P!Y'B6"), org.rusherhack.client.impl.render.RenderImpl3.member_01E4("F,P9Y\u0007W4T;^4\\+A"));
            RusherhackImpl5 var8 = new RusherhackImpl5(EnchantReference.$("T:E0P!Y'B6"), org.rusherhack.client.impl.render.RenderImpl3.member_01E4("<G7E\u0007B0\\,P4\\+A"));
            RusherhackImpl5 var9 = new RusherhackImpl5(EnchantReference.$("T:E0P!Y'B6"), org.rusherhack.client.impl.render.RenderImpl3.member_01E4("<G7E\u0007W4T;^4\\+A"));
            Configuration.getFile();
            RusherhackImpl5 var10018 = File.exists();
            if (var3 != false) {
               if (var10018 != false) {
                  JsonConfiguration.read(var10);
                  JsonConfigurationImpl.member_0256();
                  Iterator var20 = List.iterator();

                  while (Iterator.hasNext()) {
                     Rusherhack$160 var5 = (Rusherhack$160)Iterator.next();
                     ListSetting.add(org.rusherhack.client.impl.Rusherhack$160.C_0257());
                     if (var3 == false) {
                        break label172;
                     }
                  }

                  org.rusherhack.client.RusherhackImpl49.Module_1ECB3E();
                  ConfigManagerImpl.member_0228();
                  JsonConfigurationImpl2.C_0401(var4.L);
               }

               var10018 = var11;
               Configuration.getFile();
               File.exists();
            }

            if (var3 != false) {
               if (var10018 != false) {
                  JsonConfiguration.read(var11);
                  JsonConfigurationImpl.member_0256();
                  Iterator var21 = List.iterator();

                  while (Iterator.hasNext()) {
                     Rusherhack$160 var25 = (Rusherhack$160)Iterator.next();
                     ListSetting.add(org.rusherhack.client.impl.Rusherhack$160.C_0257());
                     if (var3 == false) {
                        break label172;
                     }
                  }

                  org.rusherhack.client.RusherhackImpl49.Module_1ECB3E();
                  ConfigManagerImpl.member_0228();
                  JsonConfigurationImpl2.C_0401(var4.field_020C);
               }

               var10018 = var6;
               Configuration.getFile();
               File.exists();
            }

            if (var3 != false) {
               if (var10018 != false) {
                  JsonConfiguration.read(var6);
                  JsonConfigurationImpl.member_0256();
                  Iterator var22 = List.iterator();

                  while (Iterator.hasNext()) {
                     Rusherhack$160 var26 = (Rusherhack$160)Iterator.next();
                     ListSetting.add(org.rusherhack.client.impl.Rusherhack$160.C_0257());
                     if (var3 == false) {
                        break label172;
                     }
                  }

                  org.rusherhack.client.RusherhackImpl49.Module_1ECB3E();
                  ConfigManagerImpl.member_0228();
                  JsonConfigurationImpl2.C_0401(var4.Module_C30314);
               }

               var10018 = var7;
               Configuration.getFile();
               File.exists();
            }

            if (var3 != false) {
               if (var10018 != false) {
                  JsonConfiguration.read(var7);
                  JsonConfigurationImpl.member_0256();
                  Iterator var23 = List.iterator();

                  while (Iterator.hasNext()) {
                     Rusherhack$160 var27 = (Rusherhack$160)Iterator.next();
                     ListSetting.add(org.rusherhack.client.impl.Rusherhack$160.C_0257());
                     if (var3 == false) {
                        break label172;
                     }
                  }

                  org.rusherhack.client.RusherhackImpl49.Module_1ECB3E();
                  ConfigManagerImpl.member_0228();
                  JsonConfigurationImpl2.C_0401(var4.member_0208);
               }

               var10018 = var8;
               Configuration.getFile();
               File.exists();
            }

            label177: {
               if (var3 != false) {
                  if (var10018 != false) {
                     JsonConfiguration.read(var8);
                     JsonConfigurationImpl.member_0256();
                     Iterator var24 = List.iterator();

                     while (Iterator.hasNext()) {
                        Rusherhack$160 var28 = (Rusherhack$160)Iterator.next();
                        ListSetting.add(org.rusherhack.client.impl.Rusherhack$160.C_0257());
                        if (var3 == false) {
                           break label172;
                        }
                     }

                     org.rusherhack.client.RusherhackImpl49.Module_1ECB3E();
                     ConfigManagerImpl.member_0228();
                     JsonConfigurationImpl2.C_0401(var4.Module_812EEF);
                  }

                  var10018 = var9;
                  if (var3 == false) {
                     break label177;
                  }

                  Configuration.getFile();
                  File.exists();
               }

               if (var10018 == false) {
                  break label171;
               }

               JsonConfiguration.read(var9);
            }

            JsonConfigurationImpl.member_0256();
            List.iterator();
         }

         while (true) {
            if (!Iterator.hasNext()) {
               org.rusherhack.client.RusherhackImpl49.Module_1ECB3E();
               ConfigManagerImpl.member_0228();
               JsonConfigurationImpl2.C_0401(var4.Rusherhack$67);
               break;
            }

            Rusherhack$160 var29 = (Rusherhack$160)Iterator.next();
            if (var3 == false) {
               break;
            }

            ListSetting.add(org.rusherhack.client.impl.Rusherhack$160.C_0257());
         }
      }

      if (var3 == false) {
         Setting.member_01EC(!Setting.ResizeableWindowImpl3());
      }
   }

   @Subscribe
   private void Module_C74C76(EventMouse$Key var1) {
      int var4 = RusherhackImpl33.member_04C5();
      Module_8EDE0D var5 = this;
      Screen var6 = Globals.mc.screen;
      EventMouse$Key var10000 = Globals.mc.screen instanceof AbstractContainerScreen;
      if (var4 != 0) {
         if (var10000 == 0) {
            return;
         }

         var10000 = var1;
         EventMouse$Key.getAction();
      }

      int var10001 = 2 ^ 3;
      int var10003 = 2 ^ 3;
      if (var10000 == var10001) {
         var7 = var5;
         label78:
         if (var4 != 0) {
            if (var5.Rusherhack$160 != null) {
               var7 = var5;
               if (var4 == 0) {
                  break label78;
               }

               if (!EditBox.isHovered()) {
                  int var10002 = 5 >> 3;
                  boolean var10004 = true;
                  EditBox.method_25365((var10002 != 0));
               }
            }

            var7 = var5;
         }

         var8 = var7.ResizeableWindowImpl6;
         label71:
         if (var4 != 0) {
            if (var7.ResizeableWindowImpl6 != null) {
               var8 = var5.ResizeableWindowImpl6;
               if (var4 == 0) {
                  break label71;
               }

               if (!Button.isHovered()) {
                  int var10 = 2 & 5;
                  boolean var12 = true;
                  Button.method_25365((var10 != 0));
               }
            }

            var8 = var5.member_056F;
         }

         if ((var4 == 0 || var8 != null) && (var4 == 0 || !Button.isHovered())) {
            var10001 = 3 & 4;
            boolean var11 = true;
            Button.method_25365((var10001 != 0));
         }
      }
   }

   @Subscribe
   private void RusherhackImpl41(EventScreen$BuildButtons var1) {
      long var2 = keyCodec ^ 57281143851256L;
      Object var4 = RusherhackImpl33.RusherhackImpl10();
      Module_8EDE0D var19 = this;
      Screen var5;
      Screen var10001 = var5 = EventScreen.getScreen();
      if (var4 == 0) {
         if (!(var10001 instanceof AbstractContainerScreen)) {
            return;
         }

         var10001 = var5;
      }

      AbstractContainerScreen var18;
      if (!((var18 = (AbstractContainerScreen)var10001) instanceof CreativeModeInventoryScreen)) {
         IMixinAbstractContainerScreen var20 = (IMixinAbstractContainerScreen)var18;
         Boolean var10002 = (Boolean)Setting.getValue();
         IFeature var10003 = Boolean.booleanValue();
         if (var4 == 0) {
            if (var10003 != false) {
               String var10004 = (String)var4;
               if (var4 == 0 && var19.Rusherhack$160 == null) {
                  String var21 = "";
               } else {
                  var10004 = EditBox.getValue();
               }

               label64: {
                  String var7 = var10004;
                  int var6 = IMixinAbstractContainerScreen.getImageWidth();
                  int var10005 = 3 >> 2;
                  boolean var10007 = true;
                  int var8 = var10005;
                  EditBox var24 = new EditBox();
                  Font var10009 = Globals.mc.font;
                  int var10013 = 1;
                  int var10010 = var18.width / 2;
                  boolean var10014 = true;
                  Object var36 = var10010 - var6 / 2;
                  var10014 = true;
                  int var10011 = var18.height / 2;
                  var10013 = IMixinAbstractContainerScreen.getImageHeight();
                  boolean var10016 = true;
                  int var10012 = var20 - var10013 / 2;
                  boolean var10015 = true;
                  var10012 = var10012 - 14 + var8;
                  var10016 = true;
                  this((Font)var36, var10011, var10012, var6, 12, Component.literal(EnchantReference.$("b'P0R*")));
                  EditBox var13 = var24;
                  ((Module_8EDE0D)var24).Rusherhack$160 = var13;
                  if (var4 == false) {
                     Boolean var25 = (Boolean)Setting.getValue();
                     if (!Boolean.booleanValue()) {
                        break label64;
                     }
                  }

                  EditBox.setValue(var7);
               }

               IMixinScreen.invokeAddRenderableWidget(var19.Rusherhack$160);
            }

            var10003 = var19.member_0102;
            Boolean var22 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var4 == 0) {
            if (var10003 == false) {
               return;
            }

            var10003 = var19;
            Module_2C3908(var18);
         }

         if (var10003 != false) {
            MutableComponent var23 = Component.literal(org.rusherhack.client.impl.render.RenderImpl3.member_01E4("f,P9Y"));
            class_4241 var14 = var1x -> {
               Module_8EDE0D var9 = this;
               EventCancellableImpl10 var8x = EventCancellableImpl10.STEAL;
               var9.CommandImpl14 = var8x;
            };
            Button.builder(var23, var14);
            int var26 = 2 ^ 3;
            Objects.requireNonNull(Globals.mc.font);
            int var10008 = 1;
            boolean var32 = true;
            class_7840.size(35, 9 + 6);
            var32 = true;
            int var10006 = var18.width / 2;
            var10008 = IMixinAbstractContainerScreen.getImageWidth();
            int var38 = 1;
            var26 = var20 + var10008 / 2;
            var38 = true;
            var10008 = var18.height / 2;
            int var37 = IMixinAbstractContainerScreen.getImageHeight();
            int var45 = 1;
            class_7840 var30 = class_7840.pos(var10008, var20 - var37 / 2);
            Button var15 = class_7840.build();
            ((Module_8EDE0D)var30).member_056F = var15;
            var10008 = 30897;
            long var34 = 3421093576176072898L ^ var2;
            MutableComponent var35 = Component.literal(EnchantReference.$("w+]."));
            class_4241 var16 = var1x -> {
               Module_8EDE0D var9 = this;
               EventCancellableImpl10 var8x = EventCancellableImpl10.FILL;
               var9.CommandImpl14 = var8x;
            };
            Button.builder(var35, var16);
            int var42 = 3 & 5;
            Objects.requireNonNull(Globals.mc.font);
            var45 = true;
            int var51 = 1;
            class_7840.size(35, 9 + 6);
            var51 = true;
            var38 = var18.width / 2;
            var45 = IMixinAbstractContainerScreen.getImageWidth();
            boolean var57 = true;
            var42 = var20 + var45 / 2;
            var57 = true;
            var45 = var18.height / 2;
            int var55 = IMixinAbstractContainerScreen.getImageHeight();
            boolean var10018 = true;
            var51 = var20 - var55 / 2;
            boolean var10017 = true;
            var51 += 9;
            var10017 = true;
            class_7840 var49 = class_7840.pos(var45, var51 + 7);
            Button var17 = class_7840.build();
            ((Module_8EDE0D)var49).ResizeableWindowImpl6 = var17;
            IMixinScreen.invokeAddRenderableWidget(var19.member_056F);
            IMixinScreen.invokeAddRenderableWidget(var19.ResizeableWindowImpl6);
         }
      }
   }

   @Subscribe
   private void member_0105(EventCancellableImpl20 var1) {
      int var4;
      Module_8EDE0D var7;
      label46: {
         var4 = RusherhackImpl33.member_04C5();
         Module_8EDE0D var5 = this;
         Screen var6 = Globals.mc.screen;
         BooleanSetting var10000 = Globals.mc.screen instanceof AbstractContainerScreen;
         if (var4 != 0) {
            if (var10000 == false) {
               return;
            }

            var7 = var5;
            if (var4 == 0) {
               break label46;
            }

            var10000 = var5.field_0460;
            Boolean var10001 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var10000 == false) {
            return;
         }

         var7 = var5;
      }

      if ((var4 == 0 || var7.Rusherhack$160 != null) && EditBox.method_25370()) {
         int var10004 = 3 & 5;
         EventCancellable.setCancelled(true & true);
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
