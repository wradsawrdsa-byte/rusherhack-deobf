package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1657;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_247;
import net.minecraft.class_2561;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2886;
import net.minecraft.class_3965;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_239.class_240;
import net.minecraft.class_2828.class_2831;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.client.IMixinMultiPlayerGameMode;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.IRelationManager;
import org.rusherhack.client.api.system.IRotationManager;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.RotationUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.Timer;

public final class Module_82CD12 extends ToggleableModule {
   private class_3965 Module_AEAE70;
   private final NumberSetting<Float> ƚ;
   private final BooleanSetting C_0293;
   private final Timer Ԕ;
   private final Timer C_0578;
   private final NumberSetting<Integer> C_0290;
   private final NumberSetting<Float> Rusherhack$80;
   private final NumberSetting<Integer> BooleanSetting$4;
   private final BooleanSetting Ԁ;
   private final BooleanSetting Rusherhack$12;
   private final BooleanSetting Rusherhack$44;
   private final BooleanSetting Module_7C0FA7;
   private final BooleanSetting i;
   private final BooleanSetting C_01DF;
   private final EnumSetting<C_0433> Զ;
   private int ListHudElement$ListItem$3;
   private class_1657 C_0298;
   private final EnumSetting<C_02B3> Module_ADB0EF = new EnumSetting<>(BindManagerBase.$("\u000f\u0014&\u001e"), C_02B3.ACTIVE);
   private final BooleanSetting Ć;
   private final NumberSetting<Float> Ϊ;
   private final BooleanSetting Χ;
   private final EnumSetting<C_04E7> Ū;
   private final NumberSetting<Float> Ҭ;
   private class_2338 Θ;
   private final ColorSetting ArgImpl9;
   private SortedSet<class_2338> Ց;
   private final BooleanSetting p;
   private final BooleanSetting C_0466;
   private static final Map e = new HashMap(13);

   private boolean Rusherhack$123(class_2338 var1) {
      class_2338 var14 = var1;
      Module_82CD12 var16 = this;
      org.rusherhack.client.impl.Module_9862F5.ƒ();
      class_259.method_1077();
      double var10003 = class_2338.method_10263();
      class_265 var15 = class_265.method_1096(class_2338.method_10264(), (double)var14, class_2338.method_10260());
      Object var10006 = null;
      class_238 var11 = class_265.method_1107();
      List var10007 = class_638.method_8335((class_1297)var15, var11);
      Iterator var5 = List.iterator();
      List var4 = var10007;

      label62:
      while (true) {
         Iterator var10008 = Iterator.hasNext();

         while (var10008 != false) {
            var10008 = var5;
            class_1297 var6 = (class_1297)Iterator.next();
            Z var10010 = class_1297.equals(var16.C_0298);
            if (var4 != null) {
               return (boolean)var10010;
            }

            if (var4 == null) {
               if (var10010 == 0) {
                  continue label62;
               }

               var10010 = var6;
               class_1297.method_31481();
            }

            if (var4 == null) {
               if (var10010 != 0) {
                  continue label62;
               }

               var10010 = var6.field_23807;
            }

            if (var4 == null) {
               if (var10010 == 0) {
                  continue label62;
               }

               var10010 = var15;
               class_265 var10012 = class_259.method_1078(class_1297.method_5829());
               class_247 var12 = class_247.field_16896;
               class_265 var13 = var10012;
               class_259.method_1074((class_265)var6, var13, var12);
            }

            if (var10010 == 0) {
               continue label62;
            }

            var10010 = 5 >> 3;
            boolean var18 = true;
            if (var4 == null) {
               return (var17 != 0);
            }
         }

         return true;
      }
   }

   private boolean Module_1AAE58(class_1297 var1) {
      int[] var4 = org.rusherhack.client.impl.Module_9862F5.ƒ();
      class_1297 var5 = var1;
      if (var5 == null) {
         int var10000 = 3 & 4;
         boolean var10002 = true;
         return (var10000 != 0);
      } else {
         class_243 var6;
         if ((var6 = class_1297.method_18798()).field_1352 == 0.0 && !(var6.field_1351 > 0.0) && var6.field_1350 == 0.0) {
            boolean var7 = true;
            return false;
         } else {
            boolean var10003 = true;
            return true;
         }
      }
   }

   @Subscribe
   private void C_02C1(EventRender3D var1) {
      int[] var4 = org.rusherhack.client.impl.Module_9862F5.ƒ();
      Module_82CD12 var15 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         IRenderer3D var5 = EventRender3D.getRenderer();
         IRenderer3D.begin(EventRender3D.getMatrixStack());
         Iterator var14 = SortedSet.iterator();

         while (true) {
            if (!Iterator.hasNext()) {
               IRenderer3D.end();
               break;
            }

            class_2338 var6 = (class_2338)Iterator.next();
            if (var4 != null) {
               break;
            }

            Object var10012 = class_2338.equals(var15.Θ);
            int var10013 = 5 >> 2;
            int var10015 = 5 >> 2;
            ColorSetting var10014 = var15.ArgImpl9;
            int var11 = ColorSetting.getValueRGB();
            ColorSetting var12 = var10014;
            int var13 = var10013;
            IRenderer3D.drawBox((class_2338)var10012, (var13 != 0), (boolean)var12, var11);
         }
      }
   }

   private SortedSet<class_2338> Ӡ(class_1657 var1) {
      int[] var4 = org.rusherhack.client.impl.Module_9862F5.ƒ();
      class_2338 var16 = class_1657.method_24515();
      class_1657.method_23318();
      if (Math.abs(var1 - Math.floor(class_1657.method_23318())) > 0.2) {
         var16 = class_2338.method_10084();
      }

      TreeSet var18 = new TreeSet<>(Comparator.comparingDouble(org.rusherhack.client.GlobalsImpl11::Μ));
      TreeSet var9 = new TreeSet<>(Comparator.comparingDouble(org.rusherhack.client.GlobalsImpl11::Μ));
      HashSet var7 = new HashSet();
      Set.add(var16);
      HashSet var14 = var7;
      TreeSet var15 = var9;
      BooleanSetting$6(var16, var15, var14);
      class_2338 var17 = (class_2338)SortedSet.first();
      Iterator var8 = SortedSet.iterator();

      label95:
      while (Iterator.hasNext()) {
         Object var10009 = Iterator.next();

         while (true) {
            class_2338 var6;
            var10009 = var6 = (class_2338)var10009;
            boolean var10012 = true;
            if (WorldUtils.isReplaceble(class_2338.method_10086(2))) {
               break;
            }

            var17 = var6;
            if (var4 == null) {
               break label95;
            }
         }
      }

      var8 = SortedSet.iterator();

      while (true) {
         if (Iterator.hasNext()) {
            class_2338 var19 = (class_2338)Iterator.next();
            boolean var23 = class_2338.equals(var17);
            if (var4 != null) {
               break;
            }

            if (var4 == null && (var23 || Setting.getValue() != C_04E7.EXPOSED)) {
               SortedSet.add(var19);
            }

            boolean var10013 = class_2338.equals(var17);
            if (var4 == null) {
               if (!var10013 && Setting.getValue() == C_04E7.MINIMAL) {
                  continue;
               }

               int var10017 = 5 >> 2;
               SortedSet.add(class_2338.method_10086(5 >> 2));
            }

            if (var4 == null) {
               continue;
            }
         }

         boolean var10014 = true;
         SortedSet.add(class_2338.method_10086(2));
         var8 = Set.iterator();
         break;
      }

      while (true) {
         if (Iterator.hasNext()) {
            class_2338 var20 = (class_2338)Iterator.next();
            boolean var10020 = true;
            SortedSet.add(class_2338.method_10086(2));
            Boolean var10018 = (Boolean)Setting.getValue();
            boolean var10019 = Boolean.booleanValue();
            if (var4 != null) {
               break;
            }

            if (var4 == null) {
               if (!var10019) {
                  continue;
               }

               boolean var10023 = true;
               SortedSet.add(class_2338.method_10086(3));
            }

            if (var4 == null) {
               continue;
            }
         }

         SortedSet.removeIf(var0 -> {
            int[] var3 = org.rusherhack.client.impl.Module_9862F5.ƒ();
            if (!WorldUtils.isReplaceble(var0)) {
               int var4x = 2 ^ 3;
               return true ^ true;
            } else {
               boolean var10002 = true;
               return false;
            }
         });
         break;
      }

      return var18;
   }

   @Override
   public void onDisable() {
      int[] var3 = org.rusherhack.client.impl.Module_9862F5.ƒ();
      if (var3 == null) {
         if (Globals.mc.field_1724 == null) {
            return;
         }

         Setting.getValue();
      }

      int var10001 = Boolean.booleanValue();
      if (var3 == null) {
         if (var10001 == 0) {
            return;
         }

         var10001 = this.ListHudElement$ListItem$3;
      }

      if (var3 == null) {
         boolean var10004 = true;
         if (var10001 == -1) {
            return;
         }

         var10001 = this.ListHudElement$ListItem$3;
      }

      InventoryUtils.setHotbarSlot(var10001);
   }

   @Override
   public void onEnable() {
      SortedSet var10006 = this.Ց;
      SortedSet.clear();
      SortedSet var7 = var10006;
      ((Module_82CD12)null).C_0298 = var7;
      Module_82CD12 var8 = this;
      ((Module_82CD12)null).Θ = var8;
      boolean var10004 = true;
      Module_82CD12 var9 = this;
      ((Module_82CD12)-1).ListHudElement$ListItem$3 = (int)var9;
   }

   public Module_82CD12() {
      super(BindManagerBase.$("\u0003\u000e6\u0014\u0016\t#\u000b"), ElementBase.$("U0`*y$`,w$x)me`7u5geq+q(} gec,`-4*v6}!}$z"), ModuleCategory.COMBAT);
      String var10003 = ElementBase.$("Y*b P x$m");
      boolean var10006 = true;
      Integer var10004 = 10;
      int var10005 = 3 ^ 3;
      int var10007 = 1;
      Integer var10 = var10005;
      int var10008 = 1;
      (new NumberSetting<Integer>(var10003, var10004, var10, 20)).C_0290 = NumberSetting.setVisibility(() -> {
         if (Setting.getValue() == C_02B3.ACTIVE) {
            int var1 = 4 ^ 5;
            return true ^ true;
         } else {
            boolean var10003x = true;
            return false;
         }
      });
      this.Ū = new EnumSetting<>(BindManagerBase.$("\u0016\t#\u000b\u0016\u00022\u001e"), C_04E7.NORMAL);
      String var10019 = ElementBase.$("R7} z!D7{1q&`");
      int var10022 = 5 >> 2;
      this.i = new BooleanSetting(var10019, Boolean.valueOf((5 >> 2 != 0)));
      String var10018 = BindManagerBase.$("\u000b\u001c,\u00140\u001e\u0011\u001e.\u001d");
      int var10021 = 4 ^ 5;
      this.Ć = new BooleanSetting(var10018, true ^ true);
      String var10017 = ElementBase.$("X*s*a1G5{1g");
      int var72 = 3 & 4;
      boolean var10020 = true;
      this.Rusherhack$44 = new BooleanSetting(var10017, Boolean.valueOf((var72 != 0)));
      String var10016 = BindManagerBase.$("?;\u0015#\u0016+\u0018");
      int var71 = 3 & 4;
      boolean var74 = true;
      this.Χ = new BooleanSetting(var10016, Boolean.valueOf((var71 != 0)));
      String var10015 = ElementBase.$("\u0004z1}\u0016` d");
      int var68 = 5 >> 3;
      boolean var73 = true;
      this.Module_7C0FA7 = new BooleanSetting(var10015, Boolean.valueOf((var68 != 0)));
      this.Ϊ = new NumberSetting<>(BindManagerBase.$("\u0007\u0015'\u0016;)#\u0015%\u001e"), 5.0F, 0.0F, 6.0F);
      this.ƚ = new NumberSetting<>(ElementBase.$("\u0015x$w F$z\"q"), 4.5F, 1.0F, 6.0F);
      this.Ҭ = new NumberSetting<>(BindManagerBase.$(",#\u0017.)#\u0015%\u001e"), 3.0F, 1.0F, 6.0F);
      String var10011 = ElementBase.$("\u0015x$w P x$m");
      int var10012 = 3 >> 2;
      boolean var10014 = true;
      Integer var43 = var10012;
      int var10013 = 2 & 5;
      boolean var66 = true;
      Integer var63 = var10013;
      boolean var69 = true;
      this.BooleanSetting$4 = new NumberSetting<>(var10011, var43, var63, 20);
      String var10010 = BindManagerBase.$("(6\t+\u00186?+\t");
      int var64 = 2 ^ 3;
      this.C_01DF = new BooleanSetting(var10010, true ^ true);
      String var10009 = ElementBase.$("\u0017{1u1q");
      int var44 = 3 & 5;
      this.Ԁ = new BooleanSetting(var10009, true & true);
      (new NumberSetting<Float>(BindManagerBase.$("(2\u001e'\u001f"), 180.0F, 20.0F, 180.0F)).Rusherhack$80 = NumberSetting.incremental(1.0);
      this.Զ = new EnumSetting<>(
         ElementBase.$("\u0011}(}+s"),
         BindManagerBase.$(
            "\u0010\u00146\u001a6\u0012-\u0015b\u000f+\u0016+\u0015%[/\u001e6\u0013-\u001fb\u000e1\u001e&[$\u00140[2\u0017#\u0018'\u0016'\u00156\b"
         ),
         C_0433.VANILLA
      );
      String var16 = ElementBase.$("\u0016c$d");
      String var22 = BindManagerBase.$(":7\u000f-\u0016#\u000f+\u0018#\u0017.\u0002b\b5\u001a2\bb\u000f-[-\u00191\u0012&\u0012#\u0015");
      int var41 = 4 ^ 5;
      this.Rusherhack$12 = new BooleanSetting(var16, var22, true ^ true);
      String var13 = ElementBase.$("\u0016})q+`");
      String var17 = BindManagerBase.$("(5\u001a2[1\u001e0\r'\tb\b+\u001f'[-\u0015.\u0002");
      int var34 = 5 >> 2;
      this.C_0293 = new BooleanSetting(var13, var17, Boolean.valueOf((5 >> 2 != 0)));
      String var11 = ElementBase.$("\u0017q1a7z");
      String var14 = BindManagerBase.$(")'\u000f7\t,\bb\u000f-[6\u0013'[2\t'\r+\u00147\bb\u00126\u001e/[;\u00147[5\u001e0\u001eb\u0013-\u0017&\u0012,\u001c");
      int var28 = 3 >> 1;
      (new BooleanSetting(var11, var14, Boolean.valueOf((3 >> 1 != 0)))).C_0466 = BooleanSetting.setVisibility(() -> {
         int[] var3 = org.rusherhack.client.impl.Module_9862F5.ƒ();
         Boolean var10001 = (Boolean)Setting.getValue();
         if (!Boolean.booleanValue()) {
            int var4 = 3 >> 1;
            return (3 >> 1 != 0);
         } else {
            boolean var10004x = true;
            return false;
         }
      });
      String var45 = ElementBase.$("\u0017q+p f");
      int var67 = 4 ^ 5;
      this.p = new BooleanSetting(var45, true ^ true);
      String var46 = BindManagerBase.$("8-\u0017-\t");
      boolean var70 = true;
      int var7 = 50;
      ColorSetting var35 = new ColorSetting(var46, ColorUtils.transparency(Color.CYAN, var7));
      var64 = 3 >> 1;
      var35.ArgImpl9 = ColorSetting.setThemeSync((3 >> 1 != 0));
      this.C_0578 = new Timer();
      this.Ԕ = new Timer();
      TreeSet var8 = new TreeSet();
      this.Ց = var8;
      var10008 = true;
      Module_82CD12 var9 = this;
      ((Module_82CD12)-1).ListHudElement$ListItem$3 = (int)var9;
      var10007 = true;
      Setting[] var12 = new Setting[2];
      var10007 = true;
      var10007 = 2 & 5;
      boolean var29 = true;
      var12[var10007] = this.Rusherhack$80;
      int var30 = 3 >> 1;
      var12[3 >> 1] = this.Զ;
      Setting.addSubSettings(var12);
      var10008 = true;
      Setting[] var15 = new Setting[2];
      var10008 = true;
      var10008 = 3 >> 2;
      boolean var36 = true;
      var15[var10008] = this.C_0293;
      int var37 = 3 & 5;
      var15[3 & 5] = this.C_0466;
      Setting.addSubSettings(var15);
      int var31 = 5 >> 2;
      Setting[] var21 = new Setting[5 >> 2];
      boolean var32 = true;
      int var33 = 3 & 4;
      boolean var42 = true;
      var21[var33] = this.ArgImpl9;
      Setting.addSubSettings(var21);
      boolean var38 = true;
      Setting[] var27 = new Setting[16];
      boolean var39 = true;
      int var40 = 5 >> 3;
      int var47 = 1;
      var27[var40] = this.Module_ADB0EF;
      var47 = 5 >> 2;
      var27[5 >> 2] = this.C_0290;
      boolean var49 = true;
      var27[2] = this.Ū;
      var49 = true;
      var27[3] = this.i;
      var49 = true;
      var27[4] = this.Ć;
      var49 = true;
      var27[5] = this.Rusherhack$44;
      var49 = true;
      var27[6] = this.Χ;
      var49 = true;
      var27[7] = this.Module_7C0FA7;
      var49 = true;
      var27[8] = this.Ϊ;
      var49 = true;
      var27[9] = this.ƚ;
      var49 = true;
      var27[10] = this.Ҭ;
      var49 = true;
      var27[11] = this.BooleanSetting$4;
      var49 = true;
      var27[12] = this.C_01DF;
      var49 = true;
      var27[13] = this.Ԁ;
      var49 = true;
      var27[14] = this.Rusherhack$12;
      var49 = true;
      var27[15] = this.p;
      Module.registerSettings(var27);
   }

   private void ԙ(class_3965 var1, int var2) {
      int[] var5 = org.rusherhack.client.impl.Module_9862F5.ƒ();
      Object var16 = var2;
      Module_82CD12 var18 = this;
      Integer var10002 = (Integer)Setting.getValue();
      int var10003 = Timer.ticksPassed(Integer.intValue());
      if (var5 == null) {
         if (var10003 == 0) {
            return;
         }

         var10003 = 0;
         boolean var10005 = true;
      }

      int var7;
      Object var20;
      label111: {
         label117: {
            var7 = var10003;
            RusherHackAPI.getRotationManager();
            class_3965 var6 = IRotationManager.getLookRaycast(class_3965.method_17777());
            var20 = class_3965.method_17783();
            if (var5 == null) {
               if (var20 != class_240.field_1333) {
                  var20 = var1;
                  if (var5 != null) {
                     break label117;
                  }

                  class_3965.method_17780();
                  if (var6 == class_3965.method_17780()) {
                     break label117;
                  }
                  break label111;
               }

               var20 = var18.Ԁ;
               Setting.getValue();
            }

            var20 = (Boolean)var20;
            if (var5 == null) {
               if (!Boolean.booleanValue()) {
                  break label111;
               }

               Setting.getValue();
            }

            if (var20 != C_0433.INSTANT) {
               return;
            }

            var7 = 5 >> 2;
            var20 = (Module_82CD12)var16;
            break label111;
         }

         var1 = var1;
         var20 = (Module_82CD12)var16;
      }

      class_1268 var19;
      label93: {
         boolean var10009 = true;
         var19 = var20 < 45 ? class_1268.field_5808 : class_1268.field_5810;
         var20 = var18;
         label92:
         if (var5 == null) {
            var10009 = true;
            if (var18.ListHudElement$ListItem$3 != -1) {
               var20 = var18;
               if (var5 != null) {
                  break label92;
               }

               Boolean var10007 = (Boolean)Setting.getValue();
               if (!Boolean.booleanValue()) {
                  break label93;
               }
            }

            var20 = var18;
         }

         int var12 = InventoryUtils.getSelectedHotbarSlot();
         var20.ListHudElement$ListItem$3 = var12;
      }

      if (var19 == class_1268.field_5808) {
         boolean var24 = true;
         InventoryUtils.setHotbarSlot(var16 - 36);
      }

      int var22 = var7;
      if (var5 == null) {
         if (var7 != 0) {
            float[] var17 = RotationUtils.getRotations(class_3965.method_17784());
            class_2831 var25 = new class_2831();
            int var10011 = 5 >> 3;
            boolean var10013 = true;
            float var10010 = var17[var10011];
            int var10014 = 3 >> 1;
            this(var17[3 >> 1], (float)Globals.mc.field_1724, class_746.method_24828(), Globals.mc.field_1724.field_5976);
            class_634.method_52787(var25);
            IMixinMultiPlayerGameMode.invokeEnsureHasSentCarriedItem();
            boolean var10015 = true;
            int var10016 = 2 & 5;
            var10014 = 2 & 5;
            boolean var10018 = true;
            float var28 = var17[var10016];
            int var10019 = 3 >> 1;
            class_634.method_52787(new class_2886(var19, var10014, var28, var17[3 >> 1]));
         }

         int var13 = 3 & 5;
         class_1268 var14 = var19;
         var22 = org.rusherhack.client.GlobalsImpl7.Rusherhack$53(var1, var14, (var13 != 0));
         Timer.reset();
         Boolean var10008 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var5 == null) {
         if (var22 == 0) {
            return;
         }

         var22 = -1;
      }

      InventoryUtils.setHotbarSlot(var18.ListHudElement$ListItem$3);
      boolean var26 = true;
      int var15 = var22;
      var18.ListHudElement$ListItem$3 = var15;
   }

   private void BooleanSetting$6(class_2338 var1, Set<class_2338> var2, Set<class_2338> var3) {
      Module_82CD12 var10 = this;
      int[] var10000 = org.rusherhack.client.impl.Module_9862F5.ƒ();
      class_2350[] var7;
      int var8 = (var7 = class_2350.values()).length;
      int[] var6 = var10000;
      class_2350 var19 = 5 >> 3;
      boolean var10002 = true;
      class_2350 var9 = var19;

      while (var19 < var8) {
         class_2350 var17;
         var19 = var17 = var7[var9];
         label51:
         if (class_2350.method_10166() != class_2351.field_11052 || var6 != null) {
            class_2338 var18 = class_2338.method_10081(class_2350.method_62675());
            BooleanSetting var10004 = Rusherhack$123(var18);
            if (var6 == null) {
               if (var10004 != false) {
                  Set.add(var18);
                  if (var6 == null) {
                     break label51;
                  }
               }

               var10004 = var10.Χ;
               Boolean var10005 = (Boolean)Setting.getValue();
               Boolean.booleanValue();
            }

            if (var6 != null) {
               continue;
            }

            if (var10004 != false && (Set.add(var18) || var6 != null)) {
               Set var15 = var3;
               Set var16 = var2;
               BooleanSetting$6(var18, var16, var15);
            }
         }

         var9++;
      }
   }

   @Override
   public String getMetadata() {
      int[] var3 = org.rusherhack.client.impl.Module_9862F5.ƒ();
      if (this.C_0298 != null) {
         class_1657.method_5477();
         return class_2561.getString();
      } else {
         return "";
      }
   }

   @Subscribe(priority = -3)
   public void Ť(EventUpdate var1) {
      int[] var4;
      Object var10001;
      label281: {
         var4 = org.rusherhack.client.impl.Module_9862F5.ƒ();
         var33 = this;
         boolean var10002 = true;
         int var11;
         int var12 = var11 = 4 ^ 5;
         BooleanSetting var10000 = var32 = InventoryUtils.findItem(class_1802.field_8281, (var12 != 0), (var11 != 0));
         if (var4 == null) {
            boolean var10003 = true;
            if (var10000 < 36) {
               IFeature var36 = var33;
               if (var4 == null) {
                  var36 = var33.Module_ADB0EF;
                  if (Setting.getValue() == C_02B3.MACRO) {
                     NotificationType var42 = NotificationType.ERROR;
                     String var13 = ElementBase.$("\u001c{04-u3qez*4*v6}!}$ze}+4<{0fe|*`'u75");
                     Module.sendNotification(var42, var13);
                     ToggleableModule.toggle();
                  }
               }

               Object var14 = null;
               ((Module_82CD12)var36).C_0298 = (class_1657)var14;
               return;
            }

            var10001 = var4;
            if (var4 != null) {
               break label281;
            }

            var10000 = var33.Rusherhack$12;
            Boolean var37 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         label252:
         if (var10000 == 0) {
            int var34 = var32;
            int var38 = InventoryUtils.getSelectedHotbarSlot();
            boolean var10004 = true;
            var38 += 36;
            if (var4 == null) {
               if (var32 == var38) {
                  break label252;
               }

               var34 = var32;
               var38 = 45;
               boolean var40 = true;
            }

            if (var34 != var38) {
               IFeature var35 = var33;
               if (var4 == null) {
                  var35 = var33.Module_ADB0EF;
                  if (Setting.getValue() == C_02B3.MACRO) {
                     NotificationType var41 = NotificationType.ERROR;
                     String var15 = BindManagerBase.$("\"-\u000eb\u001a0\u001eb\u0015-\u000fb\u0013-\u0017&\u0012,\u001cb\u0014 \b+\u001f+\u001a,Z");
                     Module.sendNotification(var41, var15);
                     ToggleableModule.toggle();
                  }
               }

               Object var16 = null;
               ((Module_82CD12)var35).C_0298 = (class_1657)var16;
               return;
            }
         }

         var10001 = var33;
         class_1657 var17 = C_0503();
         var33.C_0298 = var17;
      }

      if (var4 != null || ((Module_82CD12)var10001).C_0298 != null) {
         SortedSet var18 = Ӡ(var33.C_0298);
         var33.Ց = var18;
         Module_82CD12 var19 = var33;
         ((Module_82CD12)null).Module_AEAE70 = var19;
         if (var4 == null) {
            label234:
            if (!org.rusherhack.client.impl.Module_9862F5.RusherhackImpl55()) {
               Object var10005;
               label268: {
                  AutoEat var43 = Ȳ.Rusherhack$86();
                  if (var4 == null) {
                     if (var43 != false) {
                        break label234;
                     }

                     var43 = AutoEat.č;
                     var10005 = var4;
                     if (var4 != null) {
                        break label268;
                     }

                     AutoEat.Փ();
                  }

                  if (var43 != false) {
                     break label234;
                  }

                  var10005 = Setting.getValue();
               }

               label270: {
                  Object var10006;
                  var10006 = C_02B3.ACTIVE;
                  label223:
                  if (var4 == null) {
                     if (var10005 == C_02B3.ACTIVE) {
                        var10005 = var33;
                        var10006 = Module_1AAE58(var33.C_0298);
                        if (var4 == null) {
                           if (var10006 != false) {
                              Timer.reset();
                           }

                           var10006 = var33;
                           if (var4 != null) {
                              break label223;
                           }

                           var10006 = var33.Ԕ;
                           Integer var10008 = (Integer)Setting.getValue();
                           Timer.ticksPassed(Integer.intValue());
                        }

                        if (var10006 == false) {
                           SortedSet.clear();
                           return;
                        }
                     }

                     if (var4 != null) {
                        break label270;
                     }

                     var10005 = var33.Module_ADB0EF;
                     var10006 = Setting.getValue();
                  }

                  if (var10005 == var10006 && var4 == null && Module_1AAE58(var33.C_0298)) {
                     ToggleableModule.toggle();
                     return;
                  }
               }

               Iterator var5 = SortedSet.iterator();

               Object var10007;
               label203:
               while (true) {
                  if (Iterator.hasNext()) {
                     var10007 = var5;
                     class_2338 var6 = (class_2338)Iterator.next();
                     Boolean var10011 = (Boolean)Setting.getValue();
                     Boolean.booleanValue();
                     Float var10014 = (Float)Setting.getValue();
                     Object var10015 = Float.floatValue();
                     NumberSetting var10016 = var33.Ҭ;
                     Float var10017 = (Float)Setting.getValue();
                     double var21 = Float.floatValue();
                     Float var23 = var10017;
                     NumberSetting var25 = var10016;
                     class_3965 var26 = org.rusherhack.client.GlobalsImpl7.drawnCommand((class_2338)var10015, (boolean)var25, (double)var23, var21);
                     ((Module_82CD12)var10014).Module_AEAE70 = var26;
                     Module_82CD12 var50 = var33;

                     while (true) {
                        if (var50.Module_AEAE70 == null) {
                           continue label203;
                        }

                        var50 = var33;
                        class_2338 var27 = var6;
                        var33.Θ = var27;
                        if (var4 == null) {
                           break label203;
                        }
                     }
                  }

                  var10007 = var33;
                  break;
               }

               var10007 = ((Module_82CD12)var10007).Module_AEAE70;
               if (var4 == null) {
                  if (((Module_82CD12)var10007).Module_AEAE70 == null) {
                     Object var47;
                     label273: {
                        var47 = (Boolean)Setting.getValue();
                        label177:
                        if (var4 == null) {
                           if (Boolean.booleanValue()) {
                              if (var4 != null) {
                                 break label177;
                              }

                              boolean var10012 = true;
                              if (var33.ListHudElement$ListItem$3 != -1) {
                                 InventoryUtils.setHotbarSlot(var33.ListHudElement$ListItem$3);
                                 var10012 = true;
                                 int var28 = -1;
                                 var33.ListHudElement$ListItem$3 = var28;
                              }
                           }

                           if (var4 != null) {
                              break label273;
                           }

                           Setting.getValue();
                        }

                        if (var47 == C_02B3.MACRO) {
                           ToggleableModule.toggle();
                        }

                        var47 = var33;
                     }

                     Object var29 = null;
                     ((Module_82CD12)var47).Θ = (class_2338)var29;
                     return;
                  }

                  var10007 = var33.Ԁ;
                  Setting.getValue();
               }

               label275: {
                  var10007 = (Boolean)var10007;
                  if (var4 == null) {
                     if (Boolean.booleanValue()) {
                        RusherHackAPI.getRotationManager();
                        Float var48 = (Float)Setting.getValue();
                        float var30 = Float.floatValue();
                        IRotationManager.updateRotation((class_3965)var48, var30);
                     }

                     if (var4 != null) {
                        break label275;
                     }

                     Setting.getValue();
                  }

                  if (var10007 == C_0433.SEQUENTIAL) {
                     return;
                  }

                  var10007 = var33;
               }

               int var31 = var32;
               ԙ(((Module_82CD12)var10007).Module_AEAE70, var31);
               return;
            }

            Object var20 = null;
            var33.Θ = (class_2338)var20;
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private class_1657 C_0503() {
      int[] var3;
      Module_82CD12 var4;
      double var5;
      Iterator var10009;
      Object var10010;
      label140: {
         var3 = org.rusherhack.client.impl.Module_9862F5.ƒ();
         var4 = this;
         Boolean var10001 = (Boolean)Setting.getValue();
         class_746 var7 = Boolean.booleanValue() ? null : Globals.mc.field_1724;
         Float var10003 = (Float)Setting.getValue();
         var5 = Float.floatValue();
         Boolean var10005 = (Boolean)Setting.getValue();
         if (var3 == null) {
            if (Boolean.booleanValue()) {
               Ҙ.Ԏ();
               Map.values();
               var10 = Collection.iterator();
               var10009 = var10;

               while (true) {
                  var10010 = Iterator.hasNext();
                  if (var10010 == 0) {
                     break;
                  }

                  var10010 = var10;
                  Rusherhack$14 var8 = (Rusherhack$14)Iterator.next();
                  RusherHackAPI.getRelationManager();
                  Rusherhack$14.Y();
                  class_1657.method_5477();
                  BooleanSetting var10015 = IRelationManager.isFriend(class_2561.getString());
                  if (var3 != null) {
                     break label140;
                  }

                  label126: {
                     if (var3 == null) {
                        if (var10015 == false) {
                           break label126;
                        }

                        var10015 = var4.i;
                        Boolean var10016 = (Boolean)Setting.getValue();
                        Boolean.booleanValue();
                     }

                     if (var10015 != false) {
                        continue;
                     }
                  }

                  float var9;
                  double var16 = var9 = org.rusherhack.client.GlobalsImpl11.Ʀ(Rusherhack$14.Y());
                  if (var3 == null) {
                     if (!(var16 <= var5)) {
                        continue;
                     }

                     var16 = var9;
                  }

                  var5 = var16;
                  var7 = Rusherhack$14.Y();
                  if (var3 != null) {
                     break;
                  }
               }
            }

            Setting.getValue();
         }

         var5 = Float.floatValue();
         class_638.method_18456();
         var10 = List.iterator();
         var10009 = Iterator.hasNext();
      }

      while (var10009 != false) {
         var10009 = var10;
         class_1657 var12;
         var10010 = var12 = (class_1657)Iterator.next();
         if (var3 != null) {
            break;
         }

         var10010 = var10010 instanceof class_746;
         if (var3 == null) {
            if (var10010 != 0) {
               var10010 = var10;
               Iterator.hasNext();
               continue;
            }

            var10010 = RusherHackAPI.getRelationManager();
            class_1657.method_5477();
            IRelationManager.isFriend(class_2561.getString());
         }

         label101: {
            if (var3 == null) {
               if (var10010 == 0) {
                  break label101;
               }

               var10010 = var4.i;
               Boolean var10011 = (Boolean)Setting.getValue();
               Boolean.booleanValue();
            }

            if (var10010 != 0) {
               var10010 = var10;
               Iterator.hasNext();
               continue;
            }
         }

         label145: {
            float var13;
            double var15 = var13 = org.rusherhack.client.GlobalsImpl11.Ʀ(var12);
            if (var3 == null) {
               if (!(var15 <= var5)) {
                  var10010 = var10;
                  break label145;
               }

               var15 = var13;
            }

            var5 = var15;
            var10010 = var3;
            if (var3 != null) {
               break;
            }

            var10010 = var10;
         }

         Iterator.hasNext();
      }

      return (class_1657)var10010;
   }

   @Subscribe(stage = Stage.POST)
   private void Ԡ(EventPlayerUpdate var1) {
      int[] var4 = org.rusherhack.client.impl.Module_9862F5.ƒ();
      Module_82CD12 var13 = this;
      Module_82CD12 var10000 = var13;
      if (var4 == null) {
         var10000 = var13.Զ;
         if (Setting.getValue() != C_0433.SEQUENTIAL) {
            return;
         }
      }

      if (var10000.Module_AEAE70 != null) {
         label68: {
            boolean var10002 = true;
            int var9;
            int var10 = var9 = 3 >> 1;
            BooleanSetting var14 = var12 = InventoryUtils.findItem(class_1802.field_8281, (var10 != 0), (var9 != 0));
            if (var4 == null) {
               boolean var10003 = true;
               if (!(var14 >= 36)) {
                  return;
               }

               var10000 = var13;
               if (var4 != null) {
                  break label68;
               }

               var14 = var13.Rusherhack$12;
               Boolean var10001 = (Boolean)Setting.getValue();
               Boolean.booleanValue();
            }

            label47:
            if (var14 == 0) {
               int var16 = var12;
               int var17 = InventoryUtils.getSelectedHotbarSlot();
               boolean var10004 = true;
               var17 += 36;
               if (var4 == null) {
                  if (var12 == var17) {
                     break label47;
                  }

                  var16 = var12;
                  var17 = 45;
                  boolean var19 = true;
               }

               if (var16 != var17) {
                  return;
               }
            }

            var10000 = var13;
         }

         int var11 = var12;
         ԙ(var10000.Module_AEAE70, var11);
      }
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
