package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Predicate;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.equine.AbstractHorse;
import net.minecraft.IdentifierException;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.system.Colors$ColorMode;
import org.rusherhack.client.api.system.IRotationManager;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.command.exceptions.ValidationException;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.listener.EventListener;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.Version;

public final class CommandImpl16 extends Command implements EventListener {
   private int member_0414;
   private double TextHudElementImpl7;
   private Animal Rusherhack$41;
   private final List<Entity> Module_78B2C1 = new CopyOnWriteArrayList<>();
   private static final Map g = new HashMap(13);

   @Override
   public boolean isListening() {
      String var3 = oeaCommand.method_0287();
      if (!List.isEmpty()) {
         int var4 = 5 >> 2;
         return (5 >> 2 != 0);
      } else {
         boolean var10003 = true;
         return false;
      }
   }

   private Animal member_01D7() {
      CommandImpl16 var6 = this;
      String var10000 = oeaCommand.method_0287();
      double var4 = 20.0;
      Animal var8 = null;
      String var3 = var10000;
      Iterator var7 = List.iterator();

      while (Iterator.hasNext()) {
         Entity var10;
         boolean var10003 = (var10 = (Entity)Iterator.next()) instanceof Animal;
         if (var3 != null) {
            if (var10003) {
               Animal var9 = (Animal)var10;
               boolean var10004 = method_00E4(var9);
               if (var3 != null) {
                  label46:
                  if (var10004) {
                     double var10006;
                     label72: {
                        double var12;
                        LocalPlayer var10005 = (var12 = LocalPlayer.distanceTo(var10) - var6.TextHudElementImpl7) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
                        if (var3 != null) {
                           if (var10005 > 0) {
                              break label46;
                           }

                           var10005 = Globals.mc.player;
                           var10006 = LocalPlayer.distanceTo(var10);
                           if (var3 == null) {
                              break label72;
                           }

                           double var13;
                           int var11 = (var13 = var10006 - var4) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1);
                        }

                        if (!(var10005 < 0)) {
                           continue;
                        }

                        var10006 = LocalPlayer.distanceTo(var10);
                     }

                     var4 = var10006;
                     var8 = var9;
                     if (var3 == null) {
                        break;
                     }
                     continue;
                  }

                  List.remove(var10);
               }
            } else {
               List.remove(var10);
            }
         }
      }

      return var8;
   }

   private boolean URLConnection(Entity var1) {
      String var4 = oeaCommand.method_0287();
      boolean var10000 = var1 instanceof Animal;
      if (var4 != null) {
         if (var10000) {
            Animal var6 = (Animal)var1;
            boolean var10001 = Animal.canFallInLove();
            if (var4 != null) {
               if (var10001) {
                  boolean var7 = Animal.isBaby();
                  if (var4 == null) {
                     return (boolean)var6;
                  }

                  if (!var7) {
                     int var10004 = 2 ^ 3;
                     return true ^ true;
                  }
               }

               var10001 = false;
               boolean var10003 = true;
            }

            return var10001;
         }

         var10000 = false;
         boolean var10002 = true;
      }

      return var10000;
   }

   private boolean Module_B1E7B6(Animal var1, ItemStack var2) {
      String var5 = oeaCommand.method_0287();
      ItemStack var6 = var2;
      Animal var10000 = var1 instanceof AbstractHorse;
      if (var5 != null) {
         if (var10000 != false) {
            boolean var10001 = AbstractHorse.isTamed();
            if (var5 != null) {
               label68: {
                  if (var10001) {
                     boolean var10002 = ItemStack.a(class_1802.GOLDEN_APPLE);
                     if (var5 == null) {
                        return var10002;
                     }

                     if (var10002) {
                        break label68;
                     }

                     boolean var10003 = ItemStack.a(class_1802.GOLDEN_CARROT);
                     if (var5 == null) {
                        return (boolean)var6;
                     }

                     if (var10003) {
                        break label68;
                     }
                  }

                  boolean var7 = true;
                  return false;
               }

               boolean var10004 = true;
               return true;
            }

            return var10001;
         }

         var10000 = var1;
         Animal.isFood(var6);
      }

      return (boolean)var10000;
   }

   @CommandExecutor
   @CommandExecutor$Argument("range")
   private String member_02A8(Optional<Double> var1) {
      String var4 = oeaCommand.method_0287();
      CommandImpl16 var17 = this;
      Minecraft var10000 = Globals.mc;
      if (var4 != null) {
         if (Globals.mc.level == null) {
            throw new ValidationException(
               Version.$(
                  "!\u0002\rM\u0015\u0018\u000b\u0019X\u000f\u001dM\u0011\u0003U\n\u0019\u0000\u001dM\f\u0002X\u0018\u000b\bX\u0019\u0010\u0004\u000bM\u001b\u0002\u0015\u0000\u0019\u0003\u001cC"
               )
            );
         }

         var10000 = Globals.mc;
      }

      if (var4 == null || var10000.player != null) {
         if (var4 != null) {
            if (LocalPlayer.isCreative()) {
               throw new ValidationException(RenderContext.$("\u0006k+d*~eh7o nec+*&x k1c3o"));
            }

            Optional.orElse(3.0);
         }

         double var5;
         double var10002 = var5 = Double.doubleValue();
         double var11 = var5;
         var17.TextHudElementImpl7 = var11;
         double var14 = var10002;
         CommandImpl16 var13 = var17;
         List var16 = WorldUtils.getEntities(var3 -> var13.lambda$execute$0(var14, var3));
         List.addAll(var16);
         return "Breeding " + List.size() + " animals";
      } else {
         throw new ValidationException(
            Version.$(
               "!\u0002\rM\u0015\u0018\u000b\u0019X\u000f\u001dM\u0011\u0003U\n\u0019\u0000\u001dM\f\u0002X\u0018\u000b\bX\u0019\u0010\u0004\u000bM\u001b\u0002\u0015\u0000\u0019\u0003\u001cC"
            )
         );
      }
   }

   public CommandImpl16() {
      super(Version.$("\u000f\n\b\u001d\t"), RenderContext.$("H7o n6*$d,g$f6*$x*\u007f+nes*\u007f"));
      boolean var10007 = true;
      int var7 = -1;
      this.member_0414 = var7;
      Object var8 = null;
      this.Rusherhack$41 = (Animal)var8;
      double var9 = 3.0;
      this.TextHudElementImpl7 = var9;
      EventBus.subscribe(this);
   }

   private boolean method_00E4(Animal var1) {
      String var4 = oeaCommand.method_0287();
      Animal var13 = var1;
      CommandImpl16 var14 = this;
      if (!URLConnection(var13)) {
         int var16 = 3 & 4;
         boolean var19 = true;
         return (var16 != 0);
      } else {
         Animal var12 = var13;
         CommandImpl16 var11 = var14;
         Predicate var10001 = var2 -> var11.lambda$canBreedAnimal$2(var12, (ItemStack)var2);
         int var10003 = 1;
         int var9;
         int var10 = var9 = 3 >> 1;
         int var15 = InventoryUtils.findItem(var10001, (var10 != 0), (var9 != 0));
         boolean var10004 = true;
         if (var15 != -1) {
            var10003 = 4 ^ 5;
            return true ^ true;
         } else {
            boolean var17 = true;
            return false;
         }
      }
   }

   @Subscribe
   private void RusherhackImpl16(EventRender3D var1) {
      String var4 = oeaCommand.method_0287();
      CommandImpl16 var5 = this;
      if (!List.isEmpty()) {
         IRenderer3D var18 = EventRender3D.getRenderer();
         IRenderer3D.begin(EventRender3D.getMatrixStack());
         Iterator var6 = List.iterator();

         while (true) {
            if (!Iterator.hasNext()) {
               break;
            }

            Entity var7 = (Entity)Iterator.next();
            if (var4 == null) {
               break;
            }

            EventRender.getPartialTicks();
            Object var10011;
            if (var5.Rusherhack$41 == var7) {
               var10011 = 3 >> 1;
               int var10013 = 3 >> 1;
            } else {
               var10011 = 0;
               boolean var19 = true;
            }

            boolean var10014 = true;
            member_0166 var20 = member_0166.member_00FC;
            Colors$ColorMode var12 = Colors$ColorMode.STATIC;
            Color var21 = member_0166.getEntityColor(var7, var12);
            float var13 = 0.2F;
            Color var22 = ColorUtils.transparency(var21, var13);
            int var14 = Color.getRGB();
            Color var15 = var22;
            member_0166 var16 = var20;
            float var17 = (float)true;
            IRenderer3D.drawBox((Entity)var10011, var17, (boolean)var16, (boolean)var15, var14);
         }

         IRenderer3D.end();
      }
   }

   @Subscribe
   private void EventCancellableImpl(EventUpdate var1) {
      String var4 = oeaCommand.method_0287();
      CommandImpl16 var23 = this;
      Animal var12;
      Animal var10001 = var12 = member_01D7();
      var23.Rusherhack$41 = var12;
      Animal var22 = var10001;
      if (var10001 != null) {
         Animal var21 = var22;
         CommandImpl16 var20 = var23;
         Predicate var24 = var2 -> var20.lambda$onUpdate$1(var21, (ItemStack)var2);
         boolean var10003 = true;
         int var13;
         int var14 = var13 = 4 ^ 5;
         Object var5;
         var10001 = (Animal)(var5 = InventoryUtils.findItem(var24, (var14 != 0), (var13 != 0)));
         CommandImpl16 var10002 = -1;
         int var10004 = 1;
         if (var4 != null) {
            if (var10001 == -1) {
               List.remove(var22);
               return;
            }

            var10001 = RusherHackAPI.getRotationManager();
            IRotationManager.updateRotation(var22);
            var10002 = var23;
            LocalPlayer var30 = Globals.mc.player;
            ItemStack var15 = LocalPlayer.getOffhandItem();
            Module_B1E7B6((Animal)var30, var15);
         }

         CommandImpl16 var6;
         label92: {
            var6 = var10002;
            label91:
            if (var4 != null) {
               if (var10001 == 0) {
                  var10001 = var23;
                  LocalPlayer var27 = Globals.mc.player;
                  ItemStack var16 = LocalPlayer.getMainHandItem();
                  var10003 = Module_B1E7B6((Animal)var27, var16);
                  if (var4 == null) {
                     break label91;
                  }

                  if (!var10003) {
                     int var10005 = 4 ^ 5;
                     break label92;
                  }
               }

               var10001 = false;
            }

            var10003 = true;
         }

         Object var7 = var10001;
         RusherHackAPI.getRotationManager();
         Object var26 = IRotationManager.isLookingAt(var22);
         if (var4 != null) {
            if (var26 == 0) {
               return;
            }

            var26 = var7;
         }

         label81: {
            if (var4 != null) {
               if (var26 == 0) {
                  break label81;
               }

               Object var17;
               var26 = var17 = var5;
               var23.member_0414 = (int)var17;
            }

            InventoryUtils.swapSlots((int)var26, InventoryUtils.getSelectedHotbarSlot());
         }

         InteractionHand var18 = var6 != false ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
         org.rusherhack.client.GlobalsImpl7.Rusherhack$12(var22, var18);
         List.remove(var22);
         Object var19 = null;
         var23.Rusherhack$41 = (Animal)var19;
         var10004 = List.isEmpty();
         if (var4 != null) {
            if (var10004 == 0) {
               return;
            }

            var10004 = var23.member_0414;
         }

         int var32 = -1;
         boolean var10007 = true;
         if (var4 != null) {
            if (var10004 == -1) {
               return;
            }

            var10004 = var23.member_0414;
            var32 = InventoryUtils.getSelectedHotbarSlot();
         }

         InventoryUtils.swapSlots(var10004, var32);
      }
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }

   private static String elementCodec(byte[] var0) {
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
