package org.rusherhack.client.impl;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DataResult.Success;
import java.awt.Color;
import java.io.File;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.WeakHashMap;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.world.item.component.Bees;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.util.Util;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EnderChestBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.core.Registry;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.network.protocol.Packet;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.world.level.block.BeehiveBlock;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.core.RegistryAccess;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientBundleTooltip;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.resources.RegistryOps;
import net.minecraft.network.chat.ComponentContents;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipPositioner;
import net.minecraft.client.gui.screens.inventory.tooltip.DefaultTooltipPositioner;
import net.minecraft.world.item.component.BlockItemStateProperties;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.component.TypedDataComponent;
import net.minecraft.world.phys.HitResult.class_240;
import org.joml.Matrix3x2fStack;
import org.joml.Vector2ic;
import org.rusherhack.client.DataOutputImpl;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.gui.IMixinAbstractContainerScreen;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.events.client.input.EventMouse$Move;
import org.rusherhack.client.api.events.client.screen.EventScreen$Change;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.render.EventRenderScreen;
import org.rusherhack.client.api.events.world.EventEntity;
import org.rusherhack.client.api.events.world.EventEntity$Add;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.InputUtils;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.events.game.EventImpl6;
import org.rusherhack.client.impl.events.game.render.EventCancellableImpl2;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;

public final class Module_1A2A56 extends ToggleableModule {
   public ItemStack Module_77BB41;
   private final BooleanSetting member_049B;
   public Slot C_0439;
   private final BooleanSetting member_01E9;
   public final NumberSetting<Float> member_0166;
   public final BooleanSetting Render$4;
   private final EnumSetting<C_00CC> member_01B5;
   public final BooleanSetting member_03E6;
   private final WeakHashMap<ItemStack, Pair<ItemStack, Boolean>> member_0476;
   private double member_040C;
   private boolean field_039B;
   public ItemStack member_04C7;
   public final ColorSetting member_054A;
   public final BooleanSetting member_01F4;
   private final BooleanSetting Rusherhack$65;
   public static final Identifier Render$18 = Identifier.withDefaultNamespace(
      ItemUtils.$(
         "B\u0017N\u0006C\u0000S\u0001\u0019\u001fW\u0002\u0019\u001fW\u0002i\u0010W\u0011]\u0015D\u001dC\u001cR-U\u001aS\u0011]\u0017D\u0010Y\u0013D\u0016\u0018\u0002X\u0015"
      )
   );
   private final BooleanSetting member_0228;
   public boolean member_016A;
   private final HashSet<RusherhackImpl33> C_0478;
   private double member_03EE;
   private final BooleanSetting Rusherhack$9;
   public final BooleanSetting member_02E2;
   public final ColorSetting member_0554;
   public final BooleanSetting C_00E5;
   public final BooleanSetting field_056A;
   public final Rusherhack$54 Render$24;
   public final NumberSetting<Float> ElementBaseImpl;
   public final ColorSetting member_0192;
   public final BooleanSetting ResizeableWindowImpl;
   public static final File C_038C = Path.toFile();
   public static final File field_0232 = Path.toFile();
   private boolean field_03A7;
   public final NumberSetting<Float> member_042F;
   private boolean member_0508;
   public final BooleanSetting field_0463;
   private final BindSetting member_0158;
   public final BooleanSetting member_010D;
   public final HashMap<String, RenderImpl6> CommandImpl8;
   public static Module_1A2A56 Rusherhack$84;
   public final BooleanSetting C_00F0;
   private boolean Rusherhack$132;
   private static final Map e = new HashMap(13);

   @Subscribe(stage = Stage.PRE)
   private void RusherhackImpl56(EventMouse$Key var1) {
      int var4;
      Module_1A2A56 var17;
      label73: {
         var4 = RusherhackImpl33.RusherhackImpl10();
         Module_1A2A56 var15 = this;
         BooleanSetting var10000 = var15.member_0508;
         if (var4 == 0) {
            if (var15.member_0508) {
               if (var4 != 0 || EventMouse$Key.getAction() == 0) {
                  int var10003 = 5 >> 2;
                  EventCancellable.setCancelled((5 >> 2 != 0));
               }

               int var20 = 3 & 4;
               boolean var23 = true;
               int var11 = var20;
               var15.member_0508 = (var11 != 0);
               return;
            }

            var17 = var15;
            if (var4 != 0) {
               break label73;
            }

            var10000 = var15.field_0463;
            Boolean var10001 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var10000 == false) {
            return;
         }

         var17 = var15;
      }

      if (var17.Module_77BB41 != null) {
         Screen var6;
         Screen var18 = var6 = Globals.mc.screen;
         if (var4 == 0) {
            if (!(Globals.mc.screen instanceof AbstractContainerScreen)) {
               return;
            }

            var18 = var6;
         }

         var6 = (AbstractContainerScreen & IMixinAbstractContainerScreen)var18;
         AbstractContainerScreen var19 = EventMouse$Key.getAction();
         if (var4 == 0) {
            int var10002 = 3 >> 1;
            int var10004 = 3 >> 1;
            if (var19 != var10002) {
               return;
            }

            var19 = var6;
            IMixinAbstractContainerScreen.getHoveredSlot();
            Slot.getItem();
            ItemStack.a(class_1802.BUNDLE);
         }

         if (var19 != 0) {
            int var21 = 3 >> 1;
            EventCancellable.setCancelled((3 >> 1 != 0));
            int var14 = IMixinAbstractContainerScreen.getHoveredSlot().index;
            MultiPlayerGameMode var22 = Globals.mc.gameMode;
            int var10007 = 5 >> 2;
            int var10009 = 5 >> 2;
            LocalPlayer var12 = Globals.mc.player;
            MultiPlayerGameMode.handleInventoryMouseClick(Globals.mc.player.containerMenu.containerId, var14, var10007, ClickType.PICKUP, var12);
            int var13 = 5 >> 2;
            ((Module_1A2A56)var22).member_0508 = (var13 != 0);
         }
      }
   }

   @Subscribe(stage = Stage.POST)
   private void member_04C3(org.rusherhack.client.impl.events.game.render.Event$2 var1) {
      Module_1A2A56 var6 = this;
      RusherhackImpl33.RusherhackImpl10();
      GuiGraphics var5 = org.rusherhack.client.impl.events.game.render.Event$2.Rusherhack$146();
      ItemStack var14 = org.rusherhack.client.impl.events.game.render.Event$2.Module_E42AA4();
      org.rusherhack.client.impl.events.game.render.Event$2 var4 = var1;
      Boolean var10003 = (Boolean)Setting.getValue();
      Object var10004 = Boolean.booleanValue();
      if (var4 == false) {
         if (var10004 == 0) {
            return;
         }

         var10004 = var6.field_056A;
         Boolean var10005 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var4 == false) {
         if (var10004 == 0) {
            return;
         }

         var10004 = var14;
         boolean var15 = Block.byItem(ItemStack.getItem()) instanceof ShulkerBoxBlock;
      }

      if (var10004 != 0) {
         Object var10008 = org.rusherhack.client.impl.events.game.render.Event$2.RusherhackImpl54();
         int var11 = org.rusherhack.client.impl.events.game.render.Event$2.C_0454();
         org.rusherhack.client.impl.events.game.render.Event$2 var12 = var1;
         Object var13 = var10008;
         member_0256((ItemStack)var1, (GuiGraphics)var13, (int)var12, var11);
      }
   }

   private void RusherhackImpl5(GuiGraphics var1, ItemStack var2, double var3, double var5, double var7, double var9) {
      RusherhackImpl33.RusherhackImpl10();
      Matrix3x2fStack var14 = GuiGraphics.pose();
      GuiGraphics var13 = var1;
      Iterator var15 = HashSet.iterator();

      label19:
      while (Iterator.hasNext()) {
         Object var10004 = Iterator.next();

         do {
            var10004 = var29 = (RusherhackImpl33)var10004;
            if (!RusherhackImpl33.Module_C74C76(var2)) {
               continue label19;
            }

            Matrix3x2fStack.pushMatrix();
         } while (var13 != false);

         double var10013 = var29 - RusherhackImpl33.getHeight(Globals.mc.font);
         double var21 = var9;
         double var23 = var7;
         double var25 = var10013;
         double var27 = var5;
         Object var28 = var3;
         RusherhackImpl33.Rusherhack$103((GuiGraphics)var14, (Matrix3x2fStack)var28, var27, var25, var23, var21);
         Matrix3x2fStack.popMatrix();
         return;
      }
   }

   @Subscribe(stage = Stage.PRE)
   private void C_00E5(EventUpdate var1) {
      int var4 = RusherhackImpl33.member_04C5();
      Module_1A2A56 var19 = this;
      if (Globals.mc.screen == null) {
         int var10001 = 2 & 5;
         Object var9 = null;
         var19.C_0439 = (Slot)var9;
         double var10 = 0.0;
         var19.member_03EE = var10;
         double var12 = 0.0;
         var19.member_040C = var12;
         boolean var10003 = true;
         int var14 = var10001;
         var19.field_03A7 = (var14 != 0);
      }

      if (var19.Rusherhack$132) {
         if (var4 != 0) {
            if (Globals.mc.player == null) {
               return;
            }

            int var20 = 3 >> 2;
            boolean var22 = true;
            int var15 = var20;
            var19.Rusherhack$132 = (var15 != 0);
         }

         ServerData var21 = Minecraft.getCurrentServer();
         if (var4 != 0) {
            if (var21 == null) {
               Pair.$(";@&N$L8E)P-[");
            } else {
               Minecraft.getCurrentServer();
            }
         }

         String var10002 = ItemUtils.$("H");
         String var16 = Pair.$("v");
         String var18 = String.replace(var10002, var16);
         if (var4 != 0) {
            int var23 = 3 ^ 3;
            boolean var10005 = true;
            int var17 = var23;
            var19.field_039B = (var17 != 0);
            new File();
            this((File)var18, Globals.mc.player + "__" + LocalPlayer.getUUID() + ".json");
            if (!File.exists()) {
               return;
            }
         }

         Rusherhack$54.C_043F();
      }
   }

   @Subscribe
   private void member_024E(EventMouse$Move var1) {
      Module_1A2A56 var9 = this;
      if (Globals.mc.screen != null) {
         int var8 = 3 & 5;
         var9.field_03A7 = (var8 != 0);
      }
   }

   public void member_0256(ItemStack var1, GuiGraphics var2, int var3, int var4) {
      int var7 = RusherhackImpl33.RusherhackImpl10();
      Module_1A2A56 var10 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      BooleanSetting var10002 = Boolean.booleanValue();
      if (var7 == 0) {
         if (var10002 == false) {
            return;
         }

         var10002 = var10.field_056A;
         Boolean var10003 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var10002 != false) {
         List var8 = ItemUtils.getContainerItemsFromStack(var1);
         Pair var9;
         Pair var28 = var9 = (Pair)WeakHashMap.get(var1);
         if (var7 == 0) {
            if (var28 == null) {
               ItemStack var24 = null;
               HashMap var11 = new HashMap();
               Iterator var26 = List.iterator();

               ItemStack var10006;
               while (Iterator.hasNext()) {
                  ItemStack var12;
                  var10006 = var12 = (ItemStack)Iterator.next();
                  if (var7 != 0) {
                     break;
                  }

                  if (var7 != 0 || !ItemStack.isEmpty()) {
                     Item var13 = ItemStack.getItem();
                     int var10011 = 2 & 5;
                     boolean var10013 = true;
                     Integer var10010 = HashMap.getOrDefault(var13, var10011);
                     var10011 = Integer.intValue();
                     int var10014 = 3 >> 1;
                     HashMap.put(var10010, var10011 + (3 >> 1));
                     ItemStack var29 = var24;
                     if (var7 == 0) {
                        if (var24 != null) {
                           Integer var32 = (Integer)HashMap.get(var13);
                           Integer.intValue();
                           if ((Integer)HashMap.get(ItemStack.getItem()) <= Integer.intValue()) {
                              continue;
                           }
                        }

                        var29 = var12;
                     }

                     var24 = var29;
                     if (var7 != 0) {
                        break;
                     }
                  }
               }

               if (var10006 != null) {
                  Pair var10008 = new Pair();
                  int var10012 = HashMap.size();
                  int var35 = 5 >> 2;
                  int var10015 = 5 >> 2;
                  if (var10012 > var35) {
                     var10012 = 2 ^ 3;
                     int var37 = 2 ^ 3;
                  } else {
                     var10012 = 0;
                     boolean var38 = true;
                  }

                  this(var11, Boolean.valueOf((var10012 != 0)));
                  var9 = WeakHashMap.put(var10008, var10008);
               }
            }

            var28 = var9;
         }

         if (var28 != null) {
            Matrix3x2fStack var25 = GuiGraphics.pose();
            float var27 = 0.7F;
            Matrix3x2fStack.pushMatrix();
            Matrix3x2fStack.translate(var3, var4);
            Matrix3x2fStack.pushMatrix();
            Matrix3x2fStack.scale(0.7F, 0.7F);
            ItemStack var30 = (ItemStack)Pair.getA();
            boolean var36 = true;
            boolean var39 = true;
            int var18 = 4;
            int var19 = 4;
            GuiGraphics.a(var30, var19, var18);
            Matrix3x2fStack.popMatrix();
            Boolean var34 = (Boolean)Pair.getB();
            if (Boolean.booleanValue()) {
               Matrix3x2fStack.translate(0.0F, 0.0F);
               String var10017 = Pair.$("\u0002");
               boolean var10020 = true;
               int var10019 = 3 >> 2;
               boolean var10021 = true;
               Color var40 = Color.WHITE;
               int var20 = Color.getRGB();
               Color var21 = var40;
               int var22 = var10019;
               Object var23 = 12;
               GuiGraphics.b((Font)var10017, (String)var23, var22, (int)var21, var20);
            }

            Matrix3x2fStack.popMatrix();
         }
      }
   }

   @Subscribe(stage = Stage.ALL)
   private void member_0143(EventCancellableImpl2 var1) {
      int var4;
      Module_1A2A56 var5;
      Slot var6;
      GuiGraphics var7;
      Object var10005;
      var4 = RusherhackImpl33.RusherhackImpl10();
      var5 = this;
      var7 = EventCancellableImpl2.Module_B2AB97();
      var6 = EventCancellableImpl2.GlobalsImpl5();
      var19 = Slot.getItem();
      Event.getStage();
      var10005 = Stage.equals(Stage.PRE);
      label86:
      if (var4 == 0) {
         if (var10005 != 0) {
            var10005 = var5.member_01F4;
            Boolean var10006 = (Boolean)Setting.getValue();
            boolean var10007 = Boolean.booleanValue();
            if (var4 != 0) {
               break label86;
            }

            if (var10007) {
               Boolean var10008 = (Boolean)Setting.getValue();
               boolean var10009 = Boolean.booleanValue();
               if (var4 != 0) {
                  break label86;
               }

               if (var10009) {
                  boolean var10010 = ItemStack.a(class_1802.FILLED_MAP);
                  if (var4 != 0) {
                     break label86;
                  }

                  if (var10010) {
                     double var10013 = var6.x;
                     double var12 = var6.y;
                     double var14 = var10013;
                     ItemStack var15 = var19;
                     if (Rusherhack$115(var7, var15, var14, var12)) {
                        int var10014 = 3 >> 1;
                        EventCancellable.setCancelled((3 >> 1 != 0));
                     }

                     return;
                  }
               }
            }
         }

         var10005 = var1;
         Event.getStage();
         Stage.equals(Stage.POST);
      }

      if (var4 == 0) {
         if (var10005 == 0) {
            return;
         }

         var10005 = var5.C_00F0;
         Boolean var20 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var4 == 0) {
         if (var10005 == 0) {
            return;
         }

         var10005 = var5.field_056A;
         Boolean var21 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var4 == 0) {
         if (var10005 == 0) {
            return;
         }

         var10005 = var19;
         boolean var22 = Block.byItem(ItemStack.getItem()) instanceof ShulkerBoxBlock;
      }

      if (var10005 != 0) {
         int var16 = var6.y;
         int var17 = var6.x;
         GuiGraphics var18 = var7;
         member_0256(var19, var18, var17, var16);
      }
   }

   public NonNullList<ItemStack> member_011A() {
      int var3 = RusherhackImpl33.member_04C5();
      return Globals.mc.player != null && Globals.mc.level != null ? Rusherhack$54.C_043F() : null;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Subscribe(stage = Stage.PRE)
   private void BooleanSetting$7(org.rusherhack.client.impl.events.game.render.EventCancellableImpl12 var1) {
      int var4 = RusherhackImpl33.member_04C5();
      Module_1A2A56 var11 = this;
      Screen var6;
      Screen var10000 = var6 = Globals.mc.screen;
      if (var4 != 0) {
         if (!(Globals.mc.screen instanceof AbstractContainerScreen)) {
            return;
         }

         var10000 = var6;
      }

      AbstractContainerScreen var5 = (AbstractContainerScreen)var10000;
      if (!var11.field_03A7) {
         int var18 = 4 ^ 5;
         EventCancellable.setCancelled(true ^ true);
      } else {
         label153: {
            List var13 = org.rusherhack.client.impl.events.game.render.EventCancellableImpl12.RusherhackImpl23();
            Boolean var10002 = (Boolean)Setting.getValue();
            boolean var10003 = Boolean.booleanValue();
            if (var4 != 0) {
               if (!var10003) {
                  break label153;
               }

               try {
                  List.removeIf(var0 -> var0 instanceof ClientBundleTooltip);
               } catch (Exception var9) {
                  break label153;
               }
            }

            try {
               ;
            } catch (Exception var8) {
            }
         }

         C_00CC var10001 = (C_00CC)Setting.getValue();
         if (!C_00CC.equals(C_00CC.ABOVE)) {
            ItemStack var7;
            ItemStack var16;
            label134: {
               label133: {
                  label132: {
                     IMixinAbstractContainerScreen var10 = (IMixinAbstractContainerScreen)var5;
                     var7 = null;
                     AbstractContainerScreen var15 = var11.member_016A;
                     if (var4 != 0) {
                        if (var11.member_016A) {
                           var16 = var11.member_04C7;
                           if (var4 == 0) {
                              break label133;
                           }

                           if (var11.member_04C7 != null) {
                              var16 = var11.member_04C7;
                              break label133;
                           }
                           break label132;
                        }

                        var15 = var5;
                        AbstractContainerScreen.getMenu();
                        AbstractContainerMenu.getCarried();
                        ItemStack.isEmpty();
                     }

                     label123:
                     if (var15 != false) {
                        Slot var17 = IMixinAbstractContainerScreen.getHoveredSlot();
                        if (var4 != 0) {
                           if (var17 == null) {
                              break label123;
                           }

                           IMixinAbstractContainerScreen.getHoveredSlot();
                        }

                        if (var4 != 0) {
                           if (!Slot.hasItem()) {
                              break label123;
                           }

                           IMixinAbstractContainerScreen.getHoveredSlot();
                        }

                        var7 = Slot.getItem();
                     }
                  }

                  var16 = var7;
                  break label134;
               }

               var7 = var16;
            }

            if (var16 != null) {
               Iterator var12 = HashSet.iterator();

               while (Iterator.hasNext()) {
                  RusherhackImpl33 var14 = (RusherhackImpl33)Iterator.next();
                  EnumSetting var10006 = RusherhackImpl33.Module_C74C76(var7);

                  while (var10006 != false) {
                     var10006 = var11.member_01B5;
                     C_00CC var10007 = (C_00CC)Setting.getValue();
                     boolean var10008 = C_00CC.equals(C_00CC.TOP);
                     if (var4 != 0) {
                        if (var4 != 0) {
                           if (var10008) {
                              int var10010;
                              RusherhackImpl33 var10011;
                              label98: {
                                 var10010 = List.isEmpty();
                                 if (var4 != 0) {
                                    if (var10010 != 0) {
                                       var10010 = 5 >> 3;
                                       boolean var19 = true;
                                       var10011 = var14;
                                       break label98;
                                    }

                                    var10010 = 1;
                                    boolean var10012 = true;
                                 }

                                 var10011 = var14;
                              }

                              List.add(var10010, var10011);
                              return;
                           }

                           List.add(var14);
                        }

                        return;
                     }
                  }
               }
            }
         }
      }
   }

   @Subscribe(stage = Stage.POST)
   private void member_0549(org.rusherhack.client.impl.events.game.render.EventCancellableImpl12 var1) {
      int var4 = RusherhackImpl33.member_04C5();
      Module_1A2A56 var6 = this;
      Screen var22;
      Screen var10000 = var22 = Globals.mc.screen;
      if (var4 != 0) {
         if (!(Globals.mc.screen instanceof AbstractContainerScreen)) {
            return;
         }

         var10000 = var22;
      }

      AbstractContainerScreen var9 = (AbstractContainerScreen)var10000;
      C_00CC var10001 = (C_00CC)Setting.getValue();
      if (C_00CC.equals(C_00CC.ABOVE)) {
         ItemStack var5;
         int var24;
         int var25;
         ItemStack var29;
         label76: {
            label75: {
               label74: {
                  IMixinAbstractContainerScreen var23 = (IMixinAbstractContainerScreen)var9;
                  float var7 = org.rusherhack.client.impl.events.game.render.EventCancellableImpl12.member_04CF();
                  float var8 = org.rusherhack.client.impl.events.game.render.EventCancellableImpl12.member_0206();
                  org.rusherhack.client.impl.events.game.render.EventCancellableImpl12.member_053A();
                  org.rusherhack.client.impl.events.game.render.EventCancellableImpl12.BooleanSetting$4();
                  GuiGraphics.guiWidth();
                  GuiGraphics var10010 = org.rusherhack.client.impl.events.game.render.EventCancellableImpl12.BooleanSetting$4();
                  int var10011 = GuiGraphics.guiHeight();
                  int var10012 = (int)var7;
                  int var10013 = (int)var8;
                  int var10014 = 5 >> 3;
                  boolean var10016 = true;
                  int var10015 = 5 >> 3;
                  boolean var10017 = true;
                  ClientTooltipPositioner.positionTooltip((int)var10010, var10011, var10012, var10013, var10014, var10015);
                  int var26 = Vector2ic.x();
                  boolean var32 = true;
                  var24 = var26 - 4;
                  int var27 = Vector2ic.y();
                  var32 = true;
                  var25 = var27 - 4;
                  var5 = null;
                  AbstractContainerScreen var28 = var6.member_016A;
                  if (var4 != 0) {
                     if (var6.member_016A) {
                        var29 = var6.member_04C7;
                        if (var4 == 0) {
                           break label75;
                        }

                        if (var6.member_04C7 != null) {
                           var29 = var6.member_04C7;
                           break label75;
                        }
                        break label74;
                     }

                     var28 = var9;
                     AbstractContainerScreen.getMenu();
                     AbstractContainerMenu.getCarried();
                     ItemStack.isEmpty();
                  }

                  label65:
                  if (var28 != false) {
                     Slot var30 = IMixinAbstractContainerScreen.getHoveredSlot();
                     if (var4 != 0) {
                        if (var30 == null) {
                           break label65;
                        }

                        IMixinAbstractContainerScreen.getHoveredSlot();
                     }

                     if (var4 != 0) {
                        if (!Slot.hasItem()) {
                           break label65;
                        }

                        IMixinAbstractContainerScreen.getHoveredSlot();
                     }

                     var5 = Slot.getItem();
                  }
               }

               var29 = var5;
               break label76;
            }

            var5 = var29;
         }

         if (var29 != null) {
            GuiGraphics var31 = org.rusherhack.client.impl.events.game.render.EventCancellableImpl12.BooleanSetting$4();
            double var34 = var24;
            double var35 = var25;
            double var10018 = InputUtils.getMouseX();
            double var14 = InputUtils.getMouseY();
            double var16 = var10018;
            double var18 = var35;
            double var20 = var34;
            ItemStack var21 = var5;
            RusherhackImpl5(var31, var21, var20, var18, var16, var14);
         }
      }
   }

   @Subscribe
   private void member_012B(EventImpl6 var1) {
      EventImpl6 var17 = var1;
      Module_1A2A56 var19 = this;
      RusherhackImpl33.member_04C5();
      List var18 = EventImpl6.Rusherhack$134();
      ItemStack var7 = EventImpl6.member_0123();
      EventImpl6 var4 = var17;
      Boolean var10003 = (Boolean)Setting.getValue();
      Object var10004 = Boolean.booleanValue();
      if (var4 != false) {
         label120: {
            if (var10004 != 0) {
               var10004 = var7;
               ItemStack.getComponents();
               Iterator var6 = DataComponentMap.iterator();

               while (Iterator.hasNext()) {
                  TypedDataComponent var5 = (TypedDataComponent)Iterator.next();
                  DataComponentType var14 = TypedDataComponent.type();
                  MutableComponent var8 = Component.literal(Util.getRegisteredName((Registry<DataComponentType>)var5, var14));
                  String var9 = TypedDataComponent.value().toString();
                  MutableComponent.f(": " + var9);
                  List.add(var8);
                  if (var4 == false) {
                     break label120;
                  }
               }
            }

            var10004 = var19.Rusherhack$65;
            Setting.getValue();
         }

         Boolean.booleanValue();
      }

      label110:
      if (var4 != false) {
         label108: {
            if (var10004 != 0) {
               var10004 = var7;
               ItemStack var10005 = ItemStack.has(DataComponents.BEES);
               if (var4 != false) {
                  if (var10005 != false) {
                     Bees var10007 = ItemStack.get(DataComponents.BEES);
                     Bees.bees();
                     List.add(Component.literal("Bees: " + List.size()));
                  }

                  var10005 = var7;
                  ItemStack.has(DataComponents.BLOCK_STATE);
               }

               if (var4 == false) {
                  break label110;
               }

               if (var10005 != false) {
                  BlockItemStateProperties var23 = ItemStack.get(DataComponents.BLOCK_STATE);
                  Comparable var27 = BlockItemStateProperties.get(BeehiveBlock.HONEY_LEVEL);
                  if (var4 == false) {
                     break label108;
                  }

                  if (var27 != null) {
                     Integer var10008 = BlockItemStateProperties.get(BeehiveBlock.HONEY_LEVEL);
                     int var20 = Integer.intValue();
                     List.add(Component.literal("Bees: " + var20));
                  }
               }
            }

            var10004 = var19.member_01E9;
            Setting.getValue();
         }

         Boolean.booleanValue();
      }

      if (var4 != false) {
         if (var10004 != 0) {
            try {
               LocalPlayer.registryAccess();
               RegistryOps var28 = RegistryAccess.createSerializationContext(NbtOps.INSTANCE);
               ItemStack var15 = var7;
               DataResult var21;
               boolean var29 = (var21 = Codec.encodeStart(var28, var15)) instanceof Success;
               if (var4 != false) {
                  if (var29) {
                     Success var24 = (Success)var21;
                     Tag var30 = (Tag)Success.value();
                     Tag.write(DataOutputImpl.Rusherhack$119);
                     int var22 = DataOutputImpl.method_0496();
                     List.add(Component.literal("Size: " + var22 + " bytes"));
                  } else {
                     List.add(Component.literal(ItemUtils.$("!_\bSH\u00167D\u0000Y\u0000")));
                  }
               }
            } catch (Exception var16) {
               List.add(Component.literal(Pair.$("z!S-\u0013hl:['[")));
            }

            DataOutputImpl.Module_9F780A();
         }

         var10004 = var19.C_00F0;
         Boolean var25 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var4 != false) {
         if (var10004 == 0) {
            return;
         }

         var10004 = var7;
         boolean var26 = Block.byItem(ItemStack.getItem()) instanceof ShulkerBoxBlock;
      }

      if (var4 != false && var10004 != 0) {
         List.removeIf(
            var0 -> {
               label41: {
                  int var3 = RusherhackImpl33.member_04C5();
                  Component var4x = var0;
                  class_7417 var5x;
                  Component var10001 = (var5x = Component.getContents()) instanceof TranslatableContents;
                  if (var3 != 0) {
                     if (var10001 != false) {
                        TranslatableContents var6x = (TranslatableContents)var5x;
                        TranslatableContents.getKey();
                        boolean var10003x = String.equalsIgnoreCase(
                           ItemUtils.$("\u001bB\u0017[\\U\u001dX\u0006W\u001bX\u0017D\\_\u0006S\u001fi\u0011Y\u0007X\u0006")
                        );
                        if (var3 == 0) {
                           return (boolean)var6x;
                        }

                        if (var10003x) {
                           break label41;
                        }
                     }

                     var10001 = var4x;
                     Component.getString();
                     String.matches(Pair.$("\u0016\u0007bu;Q\u0014Mc\r"));
                  }

                  if (var3 == 0) {
                     return (boolean)var10001;
                  }

                  if (var10001 == false) {
                     boolean var7x = true;
                     return false;
                  }
               }

               boolean var8x = true;
               return true;
            }
         );
         List.removeIf(
            var0 -> {
               int var3 = RusherhackImpl33.member_04C5();
               class_7417 var6x;
               boolean var10001 = (var6x = Component.getContents()) instanceof TranslatableContents;
               if (var3 != 0) {
                  label53: {
                     if (var10001) {
                        TranslatableContents var4x;
                        TranslatableContents var9x = var4x = (TranslatableContents)var6x;
                        TranslatableContents.getKey();
                        boolean var10003x = String.equalsIgnoreCase(
                           ItemUtils.$("\u0011Y\u001cB\u0013_\u001cS\u0000\u0018\u0001^\u0007Z\u0019S\u0000t\u001dN\\[\u001dD\u0017")
                        );
                        if (var3 == 0) {
                           return var10003x;
                        }

                        if (var10003x) {
                           break label53;
                        }

                        TranslatableContents.getKey();
                        boolean var10005x = String.equalsIgnoreCase(Pair.$("@<L%\u0007+F&])@&L:\u0007%F:L\u0017@<L%Z"));
                        if (var3 == 0) {
                           return (boolean)var9x;
                        }

                        if (var10005x) {
                           break label53;
                        }
                     }

                     boolean var7x = true;
                     return false;
                  }

                  boolean var8x = true;
                  return true;
               } else {
                  return var10001;
               }
            }
         );
      }
   }

   public boolean Rusherhack$115(GuiGraphics var1, ItemStack var2, double var3, double var5) {
      int var9 = RusherhackImpl33.RusherhackImpl10();
      Module_1A2A56 var10 = this;
      if (var9 == 0 && !ItemStack.a(class_1802.FILLED_MAP)) {
         int var10001 = 3 & 4;
         boolean var10003 = true;
         return (var10001 != 0);
      }

      Component var10002 = ItemStack.getHoverName();
      String var34 = Component.getString();
      if (var9 == 0) {
         if (ItemStack.has(DataComponents.CUSTOM_NAME)) {
            HashMap.putIfAbsent(var34, new RenderImpl6(var10, var2));
         }

         HashMap.getOrDefault(var34, new RenderImpl6(var10, var2));
      }

      RenderImpl6 var11 = (RenderImpl6)var10002;
      int var10004 = RenderImpl6.field_039B(HashMap.containsKey(var34));
      if (var9 == 0) {
         if (var10004 != 0) {
            Matrix3x2fStack var35 = GuiGraphics.pose();
            Matrix3x2fStack.pushMatrix();
            Matrix3x2fStack.translate((float)(var3 - 1.0), (float)(var5 - 1.0));
            float var10011 = 0.0F;
            int var10015 = 5 >> 3;
            int var10017 = 1;
            int var10016 = 3 >> 2;
            boolean var10018 = true;
            int var10020 = 1;
            var10020 = true;
            boolean var10021 = true;
            boolean var10024 = true;
            boolean var10025 = true;
            boolean var10026 = true;
            int var16 = 128;
            int var17 = 128;
            int var18 = 18;
            int var19 = 18;
            int var20 = 18;
            int var21 = 18;
            float var22 = 10.0F;
            float var23 = 10.0F;
            int var24 = var10016;
            int var25 = var10015;
            Identifier var26 = Render$18;
            GuiGraphics.a(RenderPipelines.GUI_TEXTURED, var26, var25, var24, var23, var22, var21, var20, var19, var18, var17, var16);
            Matrix3x2fStack.translate((float)var1, 0.0F);
            Matrix3x2fStack.pushMatrix();
            Matrix3x2fStack.scale(0.14F, 0.14F);
            double var27 = 0.0;
            double var29 = 0.0;
            RenderImpl6.Rusherhack$97(var1, var29, var27);
            Matrix3x2fStack.popMatrix();
            Matrix3x2fStack var10014 = ItemStack.getCount();
            var10015 = 4 ^ 5;
            var10017 = 4 ^ 5;
            if (var9 == 0) {
               if (var10014 > var10015) {
                  String var36 = String.valueOf(ItemStack.getCount());
                  boolean var10019 = true;
                  var10019 = (Globals.mc.font - Font.b(var36) != 0);
                  int var10022 = 5 >> 2;
                  Objects.requireNonNull(Globals.mc.font);
                  boolean var10023 = true;
                  var10020 = 19 - 9;
                  Color var44 = Color.WHITE;
                  int var30 = Color.getRGB();
                  Color var31 = var44;
                  int var32 = var10020;
                  Object var33 = var10019;
                  GuiGraphics.b((Font)18, (String)var33, var32, (int)var31, var30);
               }

               var10014 = var35;
               Matrix3x2fStack.popMatrix();
               var10015 = 2 ^ 3;
               var10016 = 2 ^ 3;
            }

            return (boolean)var10014;
         }

         var10004 = 2 & 5;
         boolean var10006 = true;
      }

      return (var10004 != 0);
   }

   static {
      RusherHackAPI.getPath();
      Path.resolve(Pair.$("J)J L"));
      Path.resolve(ItemUtils.$("\u0017N\u0006D\u0013B\u001dY\u001eB\u001bF\u0001"));
      Path.resolve(Pair.$("L&M-[+A-Z<Z"));
      RusherHackAPI.getPath();
      Path.resolve(ItemUtils.$("\u0011W\u0011^\u0017"));
      Path.resolve(Pair.$("L0]:H<F'E<@8Z"));
      Path.resolve(ItemUtils.$("[\u0013F\u0001"));
   }

   @Subscribe
   private void PopupWindowImpl(EventLoadWorld var1) {
      Module_1A2A56 var9 = this;
      int var8 = 3 & 5;
      var9.Rusherhack$132 = (var8 != 0);
   }

   @Subscribe
   private void member_021E(EventQuit var1) {
      int var4 = RusherhackImpl33.RusherhackImpl10();
      if (var4 == 0) {
         if (Globals.mc.level == null) {
            return;
         }

         WeakHashMap.clear();
         HashMap.values();
         Collection.removeIf(var0 -> {
            int var10000 = 5 >> 2;
            boolean var10002 = RenderImpl6.C_045C();
            org.rusherhack.client.AutoCloseableImpl.close();
            boolean var10004 = true;
            return var10002;
         });
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Subscribe
   private void member_0219(EventScreen$Change var1) {
      int var4 = RusherhackImpl33.member_04C5();
      Module_1A2A56 var17 = this;
      Screen var5;
      Screen var10001 = var5 = EventScreen$Change.getFrom();
      if (var4 != 0) {
         if (!(var10001 instanceof ContainerScreen)) {
            return;
         }

         var10001 = var5;
      }

      ContainerScreen var15 = (ContainerScreen)var10001;
      ChestMenu var18 = ContainerScreen.getMenu();
      int var10003 = ChestMenu.getType().equals(MenuType.GENERIC_9x3);
      if (var4 != 0) {
         if (var10003 == 0) {
            return;
         }

         var10003 = var17.field_039B;
      }

      label54:
      if (var4 == 0) {
         try {
            int var16 = var10003;

            do {
               if (!(ChestMenu.getContainer() < Container.getContainerSize())) {
                  Rusherhack$54.C_01A0();
                  break;
               }

               ChestMenu.getContainer();
               ItemStack var6 = Container.getItem(var16);
               NonNullList.set(var16++, var6);
            } while (var4 != 0);
         } catch (Throwable var14) {
            Module.getLogger();
            String var20 = ItemUtils.$("4W\u001bZ\u0017RRB\u001d\u0016\u0001W\u0004SRS\u001cR\u0017D\u0011^\u0017E\u0006\u0016\u0011W\u0011^\u0017");
            int var26 = 3 >> 1;
            Object[] var22 = new Object[3 >> 1];
            int var27 = 1;
            var27 = 3 ^ 3;
            boolean var29 = true;
            var22[var27] = var14;
            Object[] var19 = var22;
            ILog.warn(var20, var19);
         }
      } else if (var10003 != 0) {
         int var10004 = 2 & 5;
         boolean var10006 = true;
         int var11 = var10004;
         var17.field_039B = (var11 != 0);

         try {
            var10003 = 0;
            boolean var25 = true;
            break label54;
         } catch (Throwable var13) {
            Module.getLogger();
            String var10002 = ItemUtils.$("4W\u001bZ\u0017RRB\u001d\u0016\u0001W\u0004SRS\u001cR\u0017D\u0011^\u0017E\u0006\u0016\u0011W\u0011^\u0017");
            int var10005 = 3 >> 1;
            Object[] var21 = new Object[3 >> 1];
            int var23 = 1;
            var23 = 3 ^ 3;
            boolean var10007 = true;
            var21[var23] = var13;
            Object[] var12 = var21;
            ILog.warn(var10002, var12);
         }
      }
   }

   @Subscribe
   private void member_016A(EventEntity$Add var1) {
      int var4 = RusherhackImpl33.RusherhackImpl10();
      Module_1A2A56 var16 = this;
      Entity var5;
      Entity var10001 = var5 = EventEntity.getEntity();
      if (var4 == 0) {
         if (!(var10001 instanceof ItemFrame)) {
            return;
         }

         var10001 = var5;
      }

      ItemFrame var15 = (ItemFrame)var10001;
      if (var4 == 0) {
         Boolean var10002 = (Boolean)Setting.getValue();
         if (!Boolean.booleanValue()) {
            return;
         }

         ItemFrame var14 = var15;
         Module_1A2A56 var13 = var16;
         Runnable var10004 = () -> var13.lambda$onEntityAdd$6(var14);
         TimeUnit var10 = TimeUnit.SECONDS;
         long var12 = 3L;
         ScheduledThreadPoolExecutor.schedule(var10004, var12, var10);
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public Module_1A2A56() {
      BooleanSetting var3;
      Module_1A2A56 var5;
      label63: {
         var5 = this;
         RusherhackImpl33.member_04C5();
         int var10003 = 3 & 4;
         double var10014 = (double)(5 >> 3);
         int var10020 = 3 >> 2;
         Object var10022 = 2 & 5;
         Path var10024 = 2 & 5;
         this(Pair.$("l0]:H\u001cF'E<@8Z"), ItemUtils.$("3R\u0016ERT\u0017B\u0006S\u0000\u0016\u001bB\u0017[RB\u001dY\u001eB\u001bF\u0001\u0016\u0006YRB\u001aSRQ\u0013[\u0017"), ModuleCategory.MISC);
         var5.member_01B5 = new EnumSetting<>(
            Pair.$("y'Z!]!F&@&N"),
            ItemUtils.$("a\u001aS\u0000SRB\u001aSRB\u001dY\u001eB\u001bFRE\u001aY\u0007Z\u0016\u0016\u0010SRD\u0017X\u0016S\u0000S\u0016"),
            C_00CC.ABOVE
         );
         String var10050 = Pair.$("e'J#@&N");
         String var10051 = ItemUtils.$(
            ">Y\u0011]RB\u001aSRB\u001dY\u001eB\u001bFR_\u001c\u0016\u0002Z\u0013U\u0017\u0016\u0005^\u001bZ\u0017\u0016\u001aY\u001eR\u001bX\u0015\u0016\u0013\u0016\u0019S\u000b\u0016\u0001YRB\u001aW\u0006\u0016\u000bY\u0007\u0016\u0011W\u001c\u0016\u001aY\u0004S\u0000\u0016\u001d@\u0017DR_\u0006"
         );
         int var10054 = 2 ^ 3;
         var5.member_0228 = new BooleanSetting(var10050, var10051, true ^ true);
         String var10049 = Pair.$("h$E");
         var10050 = ItemUtils.$(
            "z\u001dU\u0019\u0016\u0013Z\u001e\u0016\u0006Y\u001dZ\u0006_\u0002E^\u0016\u0017@\u0017XRB\u001aY\u0001SRA\u001bB\u001aY\u0007BRS\nB\u0000WRU\u001d[\u0002Y\u001cS\u001cB\u0001"
         );
         int var143 = 5 >> 3;
         boolean var10053 = true;
         var5.Rusherhack$9 = new BooleanSetting(var10049, var10050, Boolean.valueOf((var143 != 0)));
         String var10048 = Pair.$("\n@&M");
         var10053 = true;
         var5.member_0158 = new BindSetting(var10048, new KeyboardKey(340));
         String var10047 = ItemUtils.$("{\u0013F\u0001");
         int var141 = 3 >> 1;
         var5.member_01F4 = new BooleanSetting(var10047, Boolean.valueOf((3 >> 1 != 0)));
         String var10046 = Pair.$("\u001bE']");
         var10047 = ItemUtils.$(
            "d\u0017X\u0016S\u0000\u0016\u001fW\u0002\u0016\u0002D\u0017@\u001bS\u0005\u0016\u001bXRB\u001aSRE\u001eY\u0006\u0016\u001dPRB\u001aSR_\u0006S\u001f"
         );
         int var142 = 5 >> 2;
         var5.member_010D = new BooleanSetting(var10046, var10047, Boolean.valueOf((5 >> 2 != 0)));
         String var10045 = Pair.$("j)J L");
         var10046 = ItemUtils.$("!W\u0004SR[\u0013FR_\u001fW\u0015S\u0001\u0016\u0006YRWRP\u001bZ\u0017");
         int var137 = 2 & 5;
         boolean var139 = true;
         var5.C_00E5 = new BooleanSetting(var10045, var10046, Boolean.valueOf((var137 != 0)));
         (new NumberSetting<Float>(Pair.$("z+H$L"), 1.0F, 0.0F, 2.0F)).member_0166 = NumberSetting.incremental(0.1);
         String var10044 = ItemUtils.$("e\u001aC\u001e]\u0017D\u0001");
         int var138 = 3 & 5;
         var5.C_00F0 = new BooleanSetting(var10044, true & true);
         String var10043 = Pair.$("z=D%H:P");
         int var131 = 3 ^ 3;
         boolean var135 = true;
         var5.field_056A = new BooleanSetting(var10043, Boolean.valueOf((var131 != 0)));
         (new NumberSetting<Float>(ItemUtils.$("!U\u0013Z\u0017"), 1.0F, 0.0F, 2.0F)).ElementBaseImpl = NumberSetting.incremental(0.1);
         String var10042 = Pair.$("\fP&H%@+j'E'[");
         int var129 = 3 ^ 3;
         boolean var133 = true;
         var5.ResizeableWindowImpl = new BooleanSetting(var10042, Boolean.valueOf((var129 != 0)));
         ColorSetting var10039 = new ColorSetting(ItemUtils.$("1Y\u001eY\u0000"), Color.WHITE);
         int var10040 = 3 ^ 3;
         boolean var126 = true;
         var10039.member_054A = ColorSetting.setAlphaAllowed((var10040 != 0));
         String var10041 = Pair.$("\u001bA'^\u001aL>L:]-M\u0001E$L/H$Z");
         int var127 = 2 & 5;
         boolean var132 = true;
         var5.member_02E2 = new BooleanSetting(var10041, Boolean.valueOf((var127 != 0)));
         String var122 = ItemUtils.$("7X\u0016S\u0000u\u001aS\u0001B\u0001");
         int var130 = 2 ^ 3;
         var5.Render$4 = new BooleanSetting(var122, true ^ true);
         ColorSetting var10037 = new ColorSetting(Pair.$("j'E'["), Color.WHITE);
         int var10038 = 5 >> 3;
         boolean var123 = true;
         var10037.member_0554 = ColorSetting.setAlphaAllowed((var10038 != 0));
         String var118 = ItemUtils.$("0C\u001cR\u001eS\u0001");
         int var128 = 3 & 5;
         var5.field_0463 = new BooleanSetting(var118, true & true);
         ColorSetting var10036 = new ColorSetting(Pair.$("j'E'["), Color.WHITE);
         int var112 = 3 ^ 3;
         boolean var119 = true;
         var10036.member_0192 = ColorSetting.setAlphaAllowed((var112 != 0));
         String var115 = ItemUtils.$("0Y\u001d]\u0001");
         int var120 = 2 & 5;
         boolean var125 = true;
         var5.member_03E6 = new BooleanSetting(var115, Boolean.valueOf((var120 != 0)));
         (new NumberSetting<Float>(Pair.$("z+H$L"), 1.0F, 0.1F, 2.0F)).member_042F = NumberSetting.incremental(0.1);
         String var113 = ItemUtils.$("t\u0017S\u0001");
         var10038 = 5 >> 3;
         var123 = true;
         var5.Rusherhack$65 = new BooleanSetting(var113, Boolean.valueOf((var10038 != 0)));
         String var110 = Pair.$("j'D8F&L&]\fH<H");
         int var114 = 5 >> 3;
         boolean var121 = true;
         var5.member_049B = new BooleanSetting(var110, Boolean.valueOf((var114 != 0)));
         String var10035 = ItemUtils.$("e\u001bL\u0017");
         int var111 = 3 >> 2;
         boolean var117 = true;
         var5.member_01E9 = new BooleanSetting(var10035, Boolean.valueOf((var111 != 0)));
         var5.C_0478 = new HashSet<>();
         boolean var10032 = true;
         Module_1A2A56 var11 = var5;
         var5.Rusherhack$132 = (boolean)var11;
         boolean var10030 = true;
         Module_1A2A56 var12 = var5;
         var5.field_03A7 = (boolean)var12;
         int var10028 = 1;
         Module_1A2A56 var13 = var5;
         var5.member_016A = (boolean)var13;
         Object var14 = var10024;
         var5.member_04C7 = (ItemStack)var14;
         Object var15 = var10022;
         var5.Module_77BB41 = (ItemStack)var15;
         var10022 = true;
         int var16 = var10020;
         var5.member_0508 = (var16 != 0);
         Object var17 = null;
         var5.C_0439 = (Slot)var17;
         Object var18 = null;
         var5.member_03EE = (double)var18;
         double var20 = var10014;
         var5.member_040C = var20;
         ((Module_1A2A56)null).member_0476 = new WeakHashMap<>();
         var5.Render$24 = new Rusherhack$54(var5);
         int var10012 = 1;
         double var22 = 0.0;
         var5.field_039B = (boolean)var22;
         0.0.CommandImpl8 = new HashMap<>();
         Rusherhack$84 = var5;
         int var10010 = 1;
         Setting[] var10008 = new Setting[3];
         var10010 = true;
         var10010 = 3 >> 2;
         var10012 = true;
         var10008[var10010] = var5.member_010D;
         var10012 = 3 & 5;
         var10008[3 & 5] = var5.C_00E5;
         int var64 = 1;
         var10008[2] = var5.member_0166;
         Setting.addSubSettings(var10008);
         int var10011 = 3 & 5;
         Setting[] var10009 = new Setting[3 & 5];
         int var59 = 1;
         var59 = 5 >> 3;
         int var10013 = 1;
         var10009[var59] = var5.member_0554;
         Setting.addSubSettings(var10009);
         BooleanSetting var54 = var5.member_0228;
         var64 = true;
         Setting[] var57 = new Setting[2];
         var64 = true;
         var64 = 5 >> 3;
         boolean var76 = true;
         var57[var64] = var5.Rusherhack$9;
         int var77 = 4 ^ 5;
         var57[4 ^ 5] = var5.member_0158;
         Setting.addSubSettings(var57);
         var3 = var54;
         int var68 = 1;
         Setting[] var58 = new Setting[5];
         var68 = true;
         var68 = 5 >> 3;
         boolean var78 = true;
         var58[var68] = var5.field_056A;
         int var79 = 2 ^ 3;
         var58[2 ^ 3] = var5.ElementBaseImpl;
         boolean var80 = true;
         var58[2] = var5.ResizeableWindowImpl;
         boolean var81 = true;
         var58[3] = var5.member_054A;
         boolean var82 = true;
         var58[4] = var5.member_02E2;
         Setting.addSubSettings(var58);
         var10013 = 2 ^ 3;
         Setting[] var61 = new Setting[2 ^ 3];
         int var73 = 1;
         var73 = 3 >> 2;
         int var10015 = 1;
         var61[var73] = var5.member_042F;
         Setting.addSubSettings(var61);
         int var83 = 3 & 5;
         Setting[] var71 = new Setting[3 & 5];
         boolean var84 = true;
         int var85 = 3 ^ 3;
         boolean var10016 = true;
         var71[var85] = var5.member_0192;
         Setting.addSubSettings(var71);
         var10015 = true;
         Setting[] var75 = new Setting[10];
         var10015 = true;
         var10015 = 3 & 4;
         int var10017 = 1;
         var75[var10015] = var5.member_01B5;
         var10017 = 3 & 5;
         var75[3 & 5] = var5.member_0228;
         boolean var90 = true;
         var75[2] = var5.member_01F4;
         var90 = true;
         var75[3] = var5.C_00F0;
         var90 = true;
         var75[4] = var5.Render$4;
         var90 = true;
         var75[5] = var5.field_0463;
         var90 = true;
         var75[6] = var5.member_03E6;
         var90 = true;
         var75[7] = var5.Rusherhack$65;
         var90 = true;
         var75[8] = var5.member_049B;
         var90 = true;
         var75[9] = var5.member_01E9;
         Module.registerSettings(var75);
         File.mkdirs();
         File.mkdirs();
         Path.resolve(Pair.$("L0]:H<F'E<@8Z"));
         Path.resolve(ItemUtils.$("\u0017X\u0016S\u0000U\u001aS\u0001B\u0001"));
         File var4 = Path.toFile();
         Path.resolve(Pair.$("L0]:H<F'E<@8Z"));
         Path.resolve(ItemUtils.$("[\u0013F\u0001"));
         var37 = Path.toFile();
         var10022 = File.exists();
         if (var3 != false) {
            if (var10022 == false) {
               break label63;
            }

            var10022 = var4;
            if (var3 == false) {
               break label63;
            }

            File.isDirectory();
         }

         if (var10022 != false) {
            try {
               File.toPath();
               var10024 = field_0232;
               Path var10025 = File.toPath();
               var10028 = 3 & 5;
               CopyOption[] var10026 = new CopyOption[3 & 5];
               int var105 = 1;
               var105 = 3 & 4;
               var10030 = true;
               var10026[var105] = StandardCopyOption.REPLACE_EXISTING;
               CopyOption[] var23 = var10026;
               Path var24 = var10025;
               Files.move(var10024, var24, var23);
            } catch (Throwable var36) {
               Module.getLogger();
               String var10002 = Pair.$("o)@$L,\t<FhD'_-\t'E,\t-G,L:J L;]hJ)J LhM![-J<F:P");
               int var10005 = 2 ^ 3;
               Object[] var41 = new Object[2 ^ 3];
               int var44 = 1;
               var44 = 3 >> 2;
               boolean var10007 = true;
               var41[var44] = var36;
               Object[] var25 = var41;
               ILog.warn(var10002, var25);
            }
         }
      }

      label50: {
         label68: {
            File var10023 = File.exists();
            if (var3 != false) {
               if (var10023 == false) {
                  break label50;
               }

               var10023 = var37;
               if (var3 == false) {
                  break label68;
               }

               File.isDirectory();
            }

            if (var10023 == false) {
               break label50;
            }

            try {
               ;
            } catch (Throwable var35) {
               Module.getLogger();
               String var39 = ItemUtils.$(
                  "p\u0013_\u001eS\u0016\u0016\u0006YR[\u001d@\u0017\u0016\u001dZ\u0016\u0016\u001fW\u0002\u0016\u0011W\u0011^\u0017\u0016\u0016_\u0000S\u0011B\u001dD\u000b"
               );
               int var46 = 2 ^ 3;
               Object[] var42 = new Object[2 ^ 3];
               int var47 = 1;
               var47 = 3 ^ 3;
               boolean var52 = true;
               var42[var47] = var35;
               Object[] var28 = var42;
               ILog.warn(var39, var28);
               break label50;
            }
         }

         try {
            File.toPath();
            File var102 = C_038C;
            Path var103 = File.toPath();
            int var10029 = 4 ^ 5;
            CopyOption[] var10027 = new CopyOption[4 ^ 5];
            int var107 = 1;
            var107 = 3 ^ 3;
            boolean var10031 = true;
            var10027[var107] = StandardCopyOption.REPLACE_EXISTING;
            CopyOption[] var26 = var10027;
            Path var27 = var103;
            Files.move((Path)var102, var27, var26);
         } catch (Throwable var34) {
            Module.getLogger();
            String var40 = ItemUtils.$(
               "p\u0013_\u001eS\u0016\u0016\u0006YR[\u001d@\u0017\u0016\u001dZ\u0016\u0016\u001fW\u0002\u0016\u0011W\u0011^\u0017\u0016\u0016_\u0000S\u0011B\u001dD\u000b"
            );
            int var49 = 2 ^ 3;
            Object[] var43 = new Object[2 ^ 3];
            int var50 = 1;
            var50 = 3 ^ 3;
            boolean var53 = true;
            var43[var50] = var34;
            Object[] var38 = var43;
            ILog.warn(var40, var38);
         }
      }

      Runnable var101 = () -> {
         int var3x = RusherhackImpl33.RusherhackImpl10();
         if (var3x == 0) {
            if (Globals.mc.level == null) {
               return;
            }

            HashMap.values();
            Collection.removeIf(var0 -> {
               int var3xx = RusherhackImpl33.member_04C5();
               long var10000 = System.currentTimeMillis() - var0.member_014B;
               if (TimeUnit.MINUTES > TimeUnit.toMillis(3L)) {
                  int var10001 = 5 >> 2;
                  boolean var4x = RenderImpl6.C_045C();
                  org.rusherhack.client.AutoCloseableImpl.close();
                  boolean var10005x = true;
                  return var4x;
               } else {
                  boolean var10003x = true;
                  return false;
               }
            });
         }
      };
      TimeUnit var29 = TimeUnit.MINUTES;
      long var31 = 1L;
      long var33 = 1L;
      ScheduledThreadPoolExecutor.scheduleAtFixedRate(var101, var33, var31, var29);
      HashSet.add(new Rusherhack$119(var5));
      HashSet.add(new member_0405(var5));
      HashSet.add(new member_00D4(var5));
      HashSet.add(new Rusherhack$94(var5));
      HashSet.add(new Rusherhack$57(var5));
   }

   @Subscribe(stage = Stage.PRE)
   private void member_038F(EventRenderScreen var1) {
      int var4 = RusherhackImpl33.RusherhackImpl10();
      Module_1A2A56 var6 = this;
      Object var12 = null;
      var6.Module_77BB41 = (ItemStack)var12;
      Screen var28;
      Screen var10001 = var28 = EventRenderScreen.getScreen();
      if (var4 == 0) {
         if (!(var10001 instanceof AbstractContainerScreen)) {
            Object var13 = null;
            var6.C_0439 = (Slot)var13;
            double var14 = 0.0;
            var6.member_03EE = var14;
            double var16 = 0.0;
            var6.member_040C = var16;
            return;
         }

         var10001 = var28;
      }

      AbstractContainerScreen var5;
      IMixinAbstractContainerScreen var29 = (IMixinAbstractContainerScreen)(var5 = (AbstractContainerScreen)var10001);
      IFeature var31 = var6;
      if (var4 == 0) {
         var31 = var6.member_0228;
         Boolean var10002 = (Boolean)Setting.getValue();
         if (Boolean.booleanValue() && var4 == 0) {
            IKey var10004 = (IKey)Setting.getValue();
            if (IKey.isKeyDown()) {
               AbstractContainerScreen.getMenu();
               AbstractContainerMenu.getCarried();
               label126:
               if (ItemStack.isEmpty()) {
                  Object var10008;
                  var10008 = var6.C_0439;
                  label137:
                  if (var4 == 0) {
                     if (var6.C_0439 != null) {
                        var10008 = var6.C_0439;
                        if (var4 != 0) {
                           break label137;
                        }

                        if (!Slot.hasItem()) {
                           break label126;
                        }
                     }

                     var10008 = var6.C_0439;
                  }

                  if (var4 == 0) {
                     if (var10008 != null) {
                        EventRenderScreen.setMouseX((int)var6.member_03EE);
                        EventRenderScreen.setMouseY((int)((Module_1A2A56)var1).member_040C);
                        return;
                     }

                     var10008 = var29;
                     IMixinAbstractContainerScreen.getHoveredSlot();
                  }

                  if (var4 == 0) {
                     if (var10008 == null) {
                        return;
                     }

                     IMixinAbstractContainerScreen.getHoveredSlot();
                  }

                  label163: {
                     BooleanSetting var10009 = Slot.hasItem();
                     if (var4 == 0) {
                        if (var10009 == false) {
                           return;
                        }

                        if (var4 != 0) {
                           break label163;
                        }

                        var10009 = var6.Rusherhack$9;
                        Boolean var10010 = (Boolean)Setting.getValue();
                        Boolean.booleanValue();
                     }

                     if (var10009 == false) {
                        var10009 = 3 >> 2;
                        boolean var10011 = true;
                        var5 = var10009;
                        Iterator var7 = HashSet.iterator();

                        while (true) {
                           if (Iterator.hasNext()) {
                              var33 = var7;
                              RusherhackImpl33 var10012 = (RusherhackImpl33)Iterator.next();
                              RusherhackImpl33.C_0109();
                              IMixinAbstractContainerScreen.getHoveredSlot();
                              Object var10016 = Predicate.test(Slot.getItem());
                              if (var4 != 0) {
                                 break;
                              }

                              if (var4 == 0) {
                                 if (var10016 == false) {
                                    continue;
                                 }

                                 var10016 = 3 & 5;
                                 int var10018 = 3 & 5;
                              }

                              var5 = (AbstractContainerScreen)var10016;
                              if (var4 == 0) {
                                 continue;
                              }
                           }

                           var33 = var5;
                           break;
                        }

                        if (var33 == false) {
                           return;
                        }
                     }
                  }

                  Slot var23 = IMixinAbstractContainerScreen.getHoveredSlot();
                  ((Module_1A2A56)var29).C_0439 = var23;
                  double var24 = EventRenderScreen.getMouseX();
                  var6.member_03EE = var24;
                  double var26 = EventRenderScreen.getMouseY();
                  ((Module_1A2A56)var1).member_040C = var26;
                  return;
               }
            }
         }
      }

      Object var18 = null;
      var6.C_0439 = (Slot)var18;
      double var19 = 0.0;
      var6.member_03EE = var19;
      double var21 = 0.0;
      ((Module_1A2A56)var31).member_040C = var21;
   }

   @Subscribe
   private void member_0409(EventPacket$Send var1) {
      int var4 = RusherhackImpl33.member_04C5();
      Module_1A2A56 var13 = this;
      Packet var5;
      Packet var10001 = var5 = EventPacket.getPacket();
      if (var4 != 0) {
         if (!(var10001 instanceof ServerboundUseItemOnPacket)) {
            return;
         }

         var10001 = var5;
      }

      ServerboundUseItemOnPacket var11 = (ServerboundUseItemOnPacket)var10001;
      if (ServerboundUseItemOnPacket.getHand() == InteractionHand.MAIN_HAND) {
         BlockHitResult var14 = ServerboundUseItemOnPacket.getHitResult();
         if (var4 == 0 || BlockHitResult.getType() == class_240.BLOCK) {
            BlockPos var12 = BlockHitResult.getBlockPos();
            if (var4 != 0) {
               ClientLevel.getBlockState(var12);
               if (!(BlockState.getBlock() instanceof EnderChestBlock)) {
                  return;
               }

               int var10 = 3 & 5;
               var13.field_039B = (var10 != 0);
            }
         }
      }
   }

   public void RusherhackImpl55(GuiGraphics var1, ItemStack var2, int var3, int var4) {
      ItemStack var12 = var2;
      Screen.getTooltipFromItem(Globals.mc, var12);
      List.stream();
      Stream.map(Component::getVisualOrderText);
      Stream.map(ClientTooltipComponent::a);
      List var18 = Stream.collect(Util.toMutableList());
      ItemStack.getTooltipImage();
      Optional.ifPresent(var1x -> lambda$renderItemTooltip$8(var18, (TooltipComponent)var1x));
      ClientTooltipPositioner var10011 = DefaultTooltipPositioner.INSTANCE;
      Identifier var13 = ItemStack.get(DataComponents.TOOLTIP_STYLE);
      ItemStack var14 = var2;
      ClientTooltipPositioner var15 = var10011;
      int var16 = var4;
      Object var17 = var3;
      GuiGraphics.renderTooltip((Font)var18, (List<ClientTooltipComponent>)var17, var16, (int)var15, (ClientTooltipPositioner)var14, var13);
   }

   private static Throwable keyCodec(Throwable var0) {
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
