package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.client.api.utils.RotationUtils;
import org.rusherhack.client.impl.events.game.EventCancellableImpl18;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;

public final class Module_B25C0B extends ToggleableModule {
   private final BooleanSetting Ų;
   private final NumberSetting<Float> Renderer3DImpl;
   private final BooleanSetting ӝ;
   private final BooleanSetting Ξ;
   private final NumberSetting<Float> Ƀ;
   private final BooleanSetting URLClassLoaderImpl;
   private final BooleanSetting Module_B25C0B;
   private final NumberSetting<Integer> Ȍ;
   private final BooleanSetting Rusherhack$150;
   private final NumberSetting<Integer> А;
   private final StringSetting ColorSetting$7;
   private static final Map e = new HashMap(13);

   public Module_B25C0B() {
      super(
         WindowContentHandlerBase.$("\u0017\u00151\u001b1\u0013*\u0014\t\u0015&\u0011"),
         PlayerReference.$("*\u0005\u0005\u0001F\u0013\t\u001f\u0014J\u001f\u000b\u0011J\u0007\u0004\u0002J\u0016\u0003\u0012\t\u000e"),
         ModuleCategory.PLAYER
      );
      String var10006 = WindowContentHandlerBase.$("#$\r");
      int var10009 = 2 ^ 3;
      this.URLClassLoaderImpl = new BooleanSetting(var10006, true ^ true);
      String var10005 = PlayerReference.$(")\u0013\u0019\u0012\u0005\u000b");
      int var2 = 3 & 4;
      int var10008 = 1;
      this.Module_B25C0B = new BooleanSetting(var10005, Boolean.valueOf((var2 != 0)));
      (new NumberSetting<Float>(WindowContentHandlerBase.$("#$\r"), 0.0F, -180.0F, 180.0F)).Renderer3DImpl = NumberSetting.incremental(45.0);
      String var10004 = PlayerReference.$("+\b\r\n\u000f\u0015");
      boolean var10007 = true;
      Integer var1 = 8;
      var10008 = true;
      Integer var3 = 4;
      int var15 = 1;
      (new NumberSetting<Integer>(var10004, var1, var3, 24)).Ȍ = NumberSetting.setVisibility(() -> {
         int var3x = AutoEat.Ō();
         Boolean var10001 = (Boolean)Setting.getValue();
         if (!Boolean.booleanValue()) {
            int var4x = 3 >> 1;
            return (3 >> 1 != 0);
         } else {
            boolean var10004x = true;
            return false;
         }
      });
      String var5 = WindowContentHandlerBase.$("*,\u000e&\u0012");
      var10008 = 2 & 5;
      int var10010 = 1;
      this.Ξ = new BooleanSetting(var5, Boolean.valueOf((var10008 != 0)));
      String var6 = PlayerReference.$(")\u0013\u0019\u0012\u0005\u000b");
      var10008 = 3 ^ 3;
      var10010 = true;
      this.Ų = new BooleanSetting(var6, Boolean.valueOf((var10008 != 0)));
      (new NumberSetting<Float>(WindowContentHandlerBase.$("*,\u000e&\u0012"), 0.0F, -90.0F, 90.0F)).Ƀ = NumberSetting.incremental(1.0);
      var10006 = PlayerReference.$("+\b\r\n\u000f\u0015");
      var15 = true;
      Integer var7 = 8;
      var10010 = true;
      Integer var12 = 4;
      int var10011 = 1;
      (new NumberSetting<Integer>(var10006, var7, var12, 24)).А = NumberSetting.setVisibility(() -> {
         int var3x = AutoEat.Rusherhack$107();
         Boolean var10001 = (Boolean)Setting.getValue();
         if (!Boolean.booleanValue()) {
            int var4x = 2 ^ 3;
            return true ^ true;
         } else {
            boolean var10004x = true;
            return false;
         }
      });
      AutoEat.Rusherhack$107();
      String var25 = WindowContentHandlerBase.$("\u0012\u001b<\n*\u0013+\u000e\t\u0015&\u0011");
      var10011 = 3 ^ 3;
      int var10013 = 1;
      this.Rusherhack$150 = new BooleanSetting(var25, Boolean.valueOf((var10011 != 0)));
      StringSetting var13 = new StringSetting(
         PlayerReference.$("$\u0007\u0007\u0003"), WindowContentHandlerBase.$("2\u001b<\n*\u0013+\u000ee\u0014$\u0017 Z-\u001f7\u001f")
      );
      var15 = 3 ^ 3;
      int var32 = 1;
      var13.ColorSetting$7 = StringSetting.setNameVisible((var15 != 0));
      String var26 = PlayerReference.$("\"\u0007\u0018\u0002");
      var32 = 3 >> 2;
      var10013 = true;
      this.ӝ = new BooleanSetting(var26, Boolean.valueOf((var32 != 0)));
      int var18 = 1;
      Setting[] var8 = new Setting[2];
      var18 = true;
      var18 = 3 ^ 3;
      int var34 = 1;
      var8[var18] = this.Ȍ;
      var34 = 3 >> 1;
      var8[3 >> 1] = this.Module_B25C0B;
      Setting.addSubSettings(var8);
      var10010 = 4 ^ 5;
      Setting[] var14 = new Setting[4 ^ 5];
      int var28 = 1;
      var28 = 3 ^ 3;
      int var10012 = 1;
      var14[var28] = this.Renderer3DImpl;
      Setting.addSubSettings(var14);
      int var36 = 1;
      Setting[] var21 = new Setting[2];
      var36 = true;
      var36 = 3 >> 2;
      var10013 = true;
      var21[var36] = this.А;
      var10013 = 3 & 5;
      var21[3 & 5] = this.Ų;
      Setting.addSubSettings(var21);
      var36 = 5 >> 2;
      Setting[] var22 = new Setting[5 >> 2];
      int var40 = 1;
      var40 = 3 & 4;
      int var49 = 1;
      var22[var40] = this.Ƀ;
      Setting.addSubSettings(var22);
      var10012 = 4 ^ 5;
      Setting[] var30 = new Setting[4 ^ 5];
      int var44 = 1;
      var44 = 3 & 4;
      boolean var10014 = true;
      var30[var44] = this.ColorSetting$7;
      Setting.addSubSettings(var30);
      var49 = true;
      Setting[] var42 = new Setting[4];
      var49 = true;
      var49 = 5 >> 3;
      int var10015 = 1;
      var42[var49] = this.URLClassLoaderImpl;
      var10015 = 2 ^ 3;
      var42[2 ^ 3] = this.Ξ;
      boolean var54 = true;
      var42[2] = this.Rusherhack$150;
      var54 = true;
      var42[3] = this.ӝ;
      Module.registerSettings(var42);
   }

   @Subscribe
   private void Rusherhack$25(EventUpdate var1) {
      I();
   }

   private void I() {
      NumberSetting var3;
      Module_B25C0B var4;
      int var5;
      NumberSetting var11;
      label91: {
         var4 = this;
         int var10000 = 360;
         boolean var10002 = true;
         int var7 = (Integer)Setting.getValue() / Integer.intValue();
         AutoEat.Rusherhack$107();
         int var10003 = 360;
         boolean var10005 = true;
         NumberSetting var10004 = var4.А;
         var5 = (Integer)Setting.getValue() / Integer.intValue();
         var3 = var10004;
         Boolean var10 = (Boolean)Setting.getValue();
         class_746 var10006 = Boolean.booleanValue();
         if (var3 != false) {
            if (var10006 != 0) {
               var11 = var4.Renderer3DImpl;
               Float var12 = (Float)Setting.getValue();
               Float.floatValue();
               break label91;
            }

            var10006 = Globals.mc.field_1724;
            int var10007 = Math.round(class_746.method_36454() / var7) * var7;
         }

         var11 = (float)var10006;
      }

      NumberSetting var6;
      NumberSetting var14;
      label85: {
         var6 = var11;
         Boolean var13 = (Boolean)Setting.getValue();
         class_746 var10008 = Boolean.booleanValue();
         if (var3 != false) {
            if (var10008 != 0) {
               var14 = var4.Ƀ;
               Float var15 = (Float)Setting.getValue();
               Float.floatValue();
               break label85;
            }

            var10008 = Globals.mc.field_1724;
            int var10009 = Math.round(class_746.method_36455() / var5) * var5;
         }

         var14 = (float)var10008;
      }

      NumberSetting var8 = var14;
      Boolean var16 = (Boolean)Setting.getValue();
      Object var10010 = Boolean.booleanValue();
      if (var3 != false) {
         label77: {
            if (var10010 != 0) {
               var10010 = org.rusherhack.client.RusherhackImpl49.EventCancellable$4;
               org.rusherhack.client.RusherhackImpl49.Ǿ();
               Waypoint var9;
               Waypoint var10013 = var9 = Է.getWaypointForCurrentServer((String)Setting.getValue());
               if (var3 == false) {
                  break label77;
               }

               if (var10013 != null) {
                  float[] var10014 = RotationUtils.getRotations(Waypoint.getPos());
                  int var10016 = 3 & 4;
                  boolean var10018 = true;
                  var6 = var10014[var10016];
                  int var10017 = 5 >> 2;
                  var8 = var10014[5 >> 2];
               }
            }

            var10010 = var4.URLClassLoaderImpl;
            Setting.getValue();
         }

         Boolean.booleanValue();
      }

      if (var3 != false) {
         label69: {
            if (var10010 != 0) {
               var10010 = Globals.mc.field_1724;
               class_746.method_36456((float)var6);
               class_1297 var10012 = class_746.method_49694();
               if (var3 == false) {
                  break label69;
               }

               if (var10012 != null) {
                  class_746.method_49694();
                  class_1297.method_36456((float)var6);
               }
            }

            var10010 = var4.Ξ;
            Setting.getValue();
         }

         Boolean.booleanValue();
      }

      if (var10010 != 0) {
         class_746.method_36457((float)var8);
         class_1297 var17 = class_746.method_49694();
         if (var3 != false) {
            if (var17 == null) {
               return;
            }

            class_746.method_49694();
         }

         class_1297.method_36457((float)var8);
      }
   }

   @Subscribe
   private void Module_7C0FA7(EventCancellableImpl18 var1) {
      int var4 = AutoEat.Rusherhack$107();
      EventCancellableImpl18 var5 = var1;
      Module_B25C0B var6 = this;
      EventCancellableImpl18.ҭ();
      Object var10002 = class_1297.equals(Globals.mc.field_1724);
      if (var4 != 0) {
         if (var10002 == 0) {
            return;
         }

         var10002 = var6.ӝ;
         Boolean var10003 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var4 != 0) {
         if (var10002 == 0) {
            return;
         }

         var10002 = var6;
         I();
         Boolean var10004 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      label72: {
         if (var4 != 0) {
            if (var10002 != 0 && (var4 == 0 || Math.abs(EventCancellableImpl18.EventCancellableImpl10()) > 0.0)) {
               break label72;
            }

            var10002 = var6.Ξ;
            Boolean var7 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var4 != 0) {
            if (var10002 == 0) {
               return;
            }

            var10002 = var5;
            if (var4 == 0) {
               break label72;
            }

            double var9;
            int var8 = (var9 = Math.abs(EventCancellableImpl18.Ԡ()) - 0.0) == 0.0 ? 0 : (var9 < 0.0 ? -1 : 1);
         }

         if (var10002 <= 0) {
            return;
         }
      }

      int var10005 = 5 >> 2;
      EventCancellable.setCancelled((5 >> 2 != 0));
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
