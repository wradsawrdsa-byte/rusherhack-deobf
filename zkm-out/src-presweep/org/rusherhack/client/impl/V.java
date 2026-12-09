package org.rusherhack.client.impl;

import java.awt.Color;
import java.io.File;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2828;
import net.minecraft.class_2833;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public final class v extends ToggleableModule {
   private final BooleanSetting Å;
   public static final File Rusherhack$6 = Path.toFile();
   private final ColorSetting Rusherhack$109;
   private final NumberSetting<Integer> GoalBlock;
   private final NumberSetting<Float> Ϟ;
   public final List<Rusherhack$84> C_038C;
   private static final Map e = new HashMap(13);

   @Subscribe
   private void Ψ(EventUpdate var1) {
      String var4 = Ͱ.Շ();
      Integer var10001 = (Integer)Setting.getValue();
      int var10002 = Integer.intValue();
      if (var4 != null) {
         if (var10002 == 0) {
            return;
         }

         if (var4 == null) {
            return;
         }

         List.size();
      }

      if ((Integer)Setting.getValue() > Integer.intValue()) {
         int var10005 = 3 >> 2;
         boolean var10007 = true;
         List.remove(var10005);
      }
   }

   @Subscribe
   private void Դ(EventRender3D var1) {
      v var15 = this;
      IRenderer3D var5 = EventRender3D.getRenderer();
      Ͱ.Շ();
      IRenderer3D.begin(EventRender3D.getMatrixStack());
      Float var10006 = (Float)Setting.getValue();
      IRenderer3D.setLineWidth(Float.floatValue());
      Float var4 = var10006;
      int var16 = 2 & 5;
      int var10008 = 1;
      int var14 = var16;

      while (true) {
         List var10007 = var15.C_038C;
         var10008 = List.size();
         int var10009 = 3 & 5;
         int var10011 = 3 & 5;
         if (!(var10007 < var10008 - var10009)) {
            IRenderer3D.end();
            break;
         }

         if (var4 == null) {
            break;
         }

         label52:
         if ((Integer)Setting.getValue() < Integer.intValue() || var4 == null) {
            Object var10013;
            label64: {
               Object var10012 = class_746.method_73183();
               var10013 = class_1937.method_27983();
               if (var4 != null) {
                  if (var10012 != var10013) {
                     break label52;
                  }

                  var10012 = var15.C_038C;
                  int var10016 = 5 >> 2;
                  var10013 = ((Rusherhack$84)List.get(var14 + (5 >> 2))).B;
                  if (var4 == null) {
                     break label64;
                  }

                  class_746.method_73183();
                  class_1937.method_27983();
               }

               if (var10012 != var10013 && var4 != null) {
                  break label52;
               }

               var10013 = List.get(var14);
            }

            class_243 var6 = ((Rusherhack$84)var10013).Rusherhack$113;
            int var10017 = 2 ^ 3;
            class_243 var7 = ((Rusherhack$84)List.get(var14 + (2 ^ 3))).Rusherhack$113;
            ColorSetting var18 = var15.Rusherhack$109;
            int var12 = ColorSetting.getValueRGB();
            ColorSetting var13 = var18;
            IRenderer3D.drawLine(var7, (class_243)var13, var12);
         }

         var14++;
      }
   }

   @Subscribe
   private void Module_83DB6A(EventPacket$Send var1) {
      String var4 = Ͱ.Շ();
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         double var5;
         double var7;
         double var9;
         label57: {
            label63: {
               Object var10003;
               class_2596 var12;
               var10003 = (var12 = EventPacket.getPacket()) instanceof class_2828;
               label55:
               if (var4 != null) {
                  if (var10003 != 0) {
                     class_2828 var13;
                     var10003 = var13 = (class_2828)var12;
                     boolean var10004 = class_2828.method_36171();
                     if (var4 == null) {
                        break label55;
                     }

                     if (var10004) {
                        var5 = class_2828.method_12269(class_746.method_23317());
                        var7 = class_2828.method_12268(class_746.method_23318());
                        var9 = class_2828.method_12274(class_746.method_23321());
                        if (var4 != null) {
                           break label57;
                        }
                     }
                  }

                  var10003 = var1;
                  class_2596 var16 = var12 = EventPacket.getPacket();
                  if (var4 == null) {
                     break label63;
                  }

                  boolean var17 = var16 instanceof class_2833;
               }

               if (var10003 == 0) {
                  return;
               }
            }

            var5 = class_2833.comp_3350().field_1352;
            var7 = class_2833.comp_3350().field_1351;
            var9 = class_2833.comp_3350().field_1350;
            if (var4 == null) {
               return;
            }
         }

         new Rusherhack$84();
         class_746 var10008 = Globals.mc.field_1724;
         this(class_1937.method_27983(), new class_243(var5, var7, var9));
         class_746 var14 = var10008;
         if (var4 != null && !List.contains(var14)) {
            List.add(var14);
         }
      }
   }

   public ModuleCommand Ƽ() {
      return new Y(this, this);
   }

   static {
      Path.resolve(org.rusherhack.client.RusherhackImpl15.CommandImpl4("\u007fGxTyVo@pWn"));
   }

   @Override
   public void onDisable() {
      List.clear();
   }

   @Subscribe
   private void О(EventQuit var1) {
      List.clear();
   }

   public v() {
      super(org.rusherhack.client.RusherhackImpl15.CommandImpl4("_GxTyvo@pWn"), Timer.$("|8Y=KjYjT#V/\u0018(]\"Q$\\jA%M"), ModuleCategory.RENDER);
      String var10009 = org.rusherhack.client.RusherhackImpl15.CommandImpl4("t~AtCx");
      int var10012 = 3 & 5;
      this.Å = new BooleanSetting(var10009, true & true);
      this.Ϟ = new NumberSetting<>(Timer.$("o#\\>P"), 1.0F, 0.1F, 5.0F);
      String var10007 = org.rusherhack.client.RusherhackImpl15.CommandImpl4("Q\\p\\i");
      boolean var10010 = true;
      Integer var10008 = 500;
      int var6 = 3 >> 2;
      boolean var10011 = true;
      Integer var7 = var6;
      boolean var8 = true;
      this.GoalBlock = new NumberSetting<>(var10007, var10008, var7, 5000);
      this.Rusherhack$109 = new ColorSetting(Timer.$("{%T%J"), Color.CYAN);
      this.C_038C = new ArrayList<>();
      int var10003 = 1;
      Setting[] var10001 = new Setting[4];
      var10003 = true;
      var10003 = 5 >> 3;
      int var10005 = 1;
      var10001[var10003] = this.Å;
      var10005 = 3 & 5;
      var10001[3 & 5] = this.Ϟ;
      boolean var4 = true;
      var10001[2] = this.GoalBlock;
      var4 = true;
      var10001[3] = this.Rusherhack$109;
      Module.registerSettings(var10001);
   }

   @Override
   public AbstractCommand createCommand() {
      return Ƽ();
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
