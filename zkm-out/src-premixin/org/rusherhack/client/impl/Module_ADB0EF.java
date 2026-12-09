package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.cow.MushroomCow;
import net.minecraft.world.entity.animal.sheep.Sheep;
import net.minecraft.world.entity.animal.golem.SnowGolem;
import net.minecraft.IdentifierException;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.entity.Shearable;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.system.Colors$ColorMode;
import org.rusherhack.client.api.system.IRotationManager;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;

public final class Module_ADB0EF extends ToggleableModule {
   private final NullSetting Module_7B21D8;
   private final BooleanSetting member_04F8;
   private final NumberSetting<Double> RusherhackImpl32 = new NumberSetting<>(ItemUtils.$(" W\u001cQ\u0017"), 3.0, 0.0, 6.0);
   private final BooleanSetting C_0517;
   private List<Entity> C_00F5;
   private int Module_2B0DD0;
   private Entity member_04BB;
   private final BooleanSetting member_03C9;
   private final BooleanSetting member_01AB;
   private final BooleanSetting Render$17;
   private final BooleanSetting member_0164;
   private static final Map e = new HashMap(13);

   @Subscribe
   private void ArgImpl10(EventUpdate var1) {
      int var4 = RusherhackImpl33.member_04C5();
      Module_ADB0EF var5 = this;
      List var13;
      List var10001 = var13 = Rusherhack$65();
      var5.C_00F5 = var13;
      List var21 = var10001;
      if (!List.isEmpty()) {
         int var10004 = 3 & 4;
         int var10006 = 1;
         Entity var14;
         Entity var10003 = var14 = (Entity)List.get(var10004);
         ((Module_ADB0EF)var21).member_04BB = var14;
         Entity var20 = var10003;
         if (var10003 != null) {
            int var10005 = 1;
            int var15;
            int var16 = var15 = 5 >> 2;
            Object var6;
            var10003 = (Entity)(var6 = InventoryUtils.findItem(class_1802.SHEARS, (var16 != 0), (var15 != 0)));
            if (var4 != 0) {
               var10006 = true;
               if (var10003 == -1) {
                  return;
               }

               var10003 = var5.member_0164;
               Boolean var24 = (Boolean)Setting.getValue();
               Boolean.booleanValue();
            }

            label116:
            if (var4 != 0) {
               if (var10003 != 0) {
                  var10003 = RusherHackAPI.getRotationManager();
                  IRotationManager.updateRotation(var20);
                  RusherHackAPI.getRotationManager();
                  var10005 = IRotationManager.isLookingAt(var20);
                  if (var4 == 0) {
                     break label116;
                  }

                  if (!var10005) {
                     return;
                  }
               }

               var10003 = Globals.mc.player;
               LocalPlayer.getOffhandItem();
               ItemStack.a(class_1802.SHEARS);
            }

            Object var7;
            label109: {
               var7 = var10003;
               label108:
               if (var4 != 0) {
                  if (var10003 == 0) {
                     var10003 = Globals.mc.player;
                     LocalPlayer.getMainHandItem();
                     var10005 = ItemStack.a(class_1802.SHEARS);
                     if (var4 == 0) {
                        break label108;
                     }

                     if (!var10005) {
                        int var10007 = 3 >> 1;
                        break label109;
                     }
                  }

                  var10003 = false;
               }

               var10005 = true;
            }

            label123: {
               Object var8 = var10003;
               Object var23 = var8;
               if (var4 != 0) {
                  if (var8 == 0) {
                     break label123;
                  }

                  var23 = var5.member_04F8;
                  Boolean var25 = (Boolean)Setting.getValue();
                  Boolean.booleanValue();
               }

               if (var4 != 0) {
                  if (var23 == 0) {
                     return;
                  }

                  Object var17 = var6;
                  var5.Module_2B0DD0 = (int)var17;
                  var23 = var6;
               }

               InventoryUtils.swapSlots((int)var23, InventoryUtils.getSelectedHotbarSlot());
            }

            InteractionHand var18 = var7 != 0 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
            org.rusherhack.client.GlobalsImpl7.Rusherhack$12(var20, var18);
            List.remove(var20);
            Object var19 = null;
            var5.member_04BB = (Entity)var19;
            var10005 = List.isEmpty();
            if (var4 != 0) {
               if (var10005 == 0) {
                  return;
               }

               var10005 = var5.Module_2B0DD0;
            }

            var10006 = -1;
            boolean var10008 = true;
            if (var4 != 0) {
               if (var10005 == -1) {
                  return;
               }

               var10005 = var5.Module_2B0DD0;
               var10006 = InventoryUtils.getSelectedHotbarSlot();
            }

            InventoryUtils.swapSlots(var10005, var10006);
         }
      }
   }

   @Override
   public void onEnable() {
      boolean var10003 = true;
      int var7 = -1;
      this.Module_2B0DD0 = var7;
   }

   private List<Entity> Rusherhack$65() {
      LocalPlayer var10000 = Globals.mc.player;
      Predicate var7 = var1 -> {
         int var4 = RusherhackImpl33.member_04C5();
         Entity var6 = var1;
         double var10000x = org.rusherhack.client.GlobalsImpl11.member_01A6(var6);
         if ((Double)Setting.getValue() > Double.doubleValue()) {
            int var10002 = 5 >> 3;
            boolean var10 = true;
            return (var10002 != 0);
         }

         if (var6 instanceof Shearable var5) {
            if (!Shearable.readyForShearing()) {
               int var10003 = 3 >> 2;
               boolean var11 = true;
               return (var10003 != 0);
            } else if (var6 instanceof Sheep) {
               Boolean var9 = (Boolean)Setting.getValue();
               return Boolean.booleanValue();
            } else if (var6 instanceof SnowGolem) {
               Boolean var8 = (Boolean)Setting.getValue();
               return Boolean.booleanValue();
            } else if (var6 instanceof MushroomCow) {
               Boolean var7x = (Boolean)Setting.getValue();
               return Boolean.booleanValue();
            } else {
               boolean var10005 = true;
               return false;
            }
         } else {
            boolean var10004 = true;
            return false;
         }
      };
      return WorldUtils.getEntitiesSorted(var10000, var7);
   }

   public Module_ADB0EF() {
      super(
         ItemUtils.$("3C\u0006Y!^\u0017W\u0000"),
         ItemReference.$("7]\u0002G\u001bI\u0002A\u0015I\u001aD\u000f\b\u0005@\u0013I\u0004[VE\u0019J\u0005"),
         ModuleCategory.MISC
      );
      String var10014 = ItemReference.$("i\u0003\\\u0019{\u0001I\u0006");
      String var10015 = ItemUtils.$(
         "3C\u0006Y\u001fW\u0006_\u0011W\u001eZ\u000b\u0016\u0001A\u001bB\u0011^RB\u001aSRE\u0017Z\u0017U\u0006S\u0016\u0016\u001aY\u0006T\u0013DR_\u0006S\u001f\u0016\u0006YRE\u001aS\u0013D\u0001"
      );
      int var10018 = 5 >> 2;
      this.member_04F8 = new BooleanSetting(var10014, var10015, Boolean.valueOf((5 >> 2 != 0)));
      String var10013 = ItemReference.$("z\u0019\\\u0017\\\u0013");
      int var10016 = 2 ^ 3;
      this.member_0164 = new BooleanSetting(var10013, true ^ true);
      String var10012 = ItemUtils.$("d\u0017X\u0016S\u0000");
      var10013 = ItemReference.$("`\u001fO\u001eD\u001fO\u001e\\V[\u001eM\u0017Z\u0017J\u001aMVM\u0018\\\u001f\\\u001fM\u0005");
      var10016 = 3 >> 1;
      this.member_01AB = new BooleanSetting(var10012, var10013, Boolean.valueOf((3 >> 1 != 0)));
      this.Module_7B21D8 = new NullSetting(ItemUtils.$("&W\u0000Q\u0017B\u0001"));
      String var10010 = ItemReference.$("%@\u0013M\u0006");
      int var24 = 4 ^ 5;
      this.C_0517 = new BooleanSetting(var10010, true ^ true);
      String var10009 = ItemUtils.$("{\u0007E\u001aD\u001dY\u001fu\u001dA\u0001");
      int var21 = 5 >> 3;
      boolean var22 = true;
      this.member_03C9 = new BooleanSetting(var10009, Boolean.valueOf((var21 != 0)));
      String var10008 = ItemReference.$("{\u0018G\u0001o\u0019D\u0013E\u0005");
      int var20 = 2 & 5;
      boolean var10011 = true;
      this.Render$17 = new BooleanSetting(var10008, Boolean.valueOf((var20 != 0)));
      int var10006 = 1;
      int var7 = -1;
      this.Module_2B0DD0 = var7;
      Object var8 = null;
      this.member_04BB = (Entity)var8;
      int var10003 = 1;
      Setting[] var10001 = new Setting[3];
      var10003 = true;
      var10003 = 3 >> 2;
      int var10005 = 1;
      var10001[var10003] = this.C_0517;
      var10005 = 5 >> 2;
      var10001[5 >> 2] = this.member_03C9;
      boolean var14 = true;
      var10001[2] = this.Render$17;
      Setting.addSubSettings(var10001);
      int var10004 = 1;
      Setting[] var10002 = new Setting[5];
      var10004 = true;
      var10004 = 2 & 5;
      var10006 = true;
      var10002[var10004] = this.RusherhackImpl32;
      var10006 = 3 >> 1;
      var10002[3 >> 1] = this.member_04F8;
      boolean var17 = true;
      var10002[2] = this.member_0164;
      var17 = true;
      var10002[3] = this.member_01AB;
      var17 = true;
      var10002[4] = this.Module_7B21D8;
      Module.registerSettings(var10002);
   }

   @Subscribe
   private void member_0274(EventRender3D var1) {
      int var4 = RusherhackImpl33.member_04C5();
      Module_ADB0EF var5 = this;
      IFeature var10000 = var5;
      if (var4 != 0) {
         var10000 = var5.member_01AB;
         Boolean var10001 = (Boolean)Setting.getValue();
         if (!Boolean.booleanValue()) {
            return;
         }
      }

      if ((var4 == 0 || ((Module_ADB0EF)var10000).C_00F5 != null) && !List.isEmpty()) {
         IRenderer3D var18 = EventRender3D.getRenderer();
         IRenderer3D.begin(EventRender3D.getMatrixStack());
         Iterator var6 = List.iterator();

         while (true) {
            if (!Iterator.hasNext()) {
               break;
            }

            Entity var7 = (Entity)Iterator.next();
            if (var4 == 0) {
               break;
            }

            EventRender.getPartialTicks();
            Object var10011;
            if (var5.member_04BB == var7) {
               var10011 = 2 ^ 3;
               int var10013 = 2 ^ 3;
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
   private void member_01D7(EventQuit var1) {
      Module_ADB0EF var10 = this;
      boolean var10005 = true;
      int var8 = -1;
      var10.Module_2B0DD0 = var8;
      Object var9 = null;
      var10.C_00F5 = (List<Entity>)var9;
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
