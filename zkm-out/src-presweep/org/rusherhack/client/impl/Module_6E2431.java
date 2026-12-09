package org.rusherhack.client.impl;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import net.minecraft.class_10366;
import net.minecraft.class_11286;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1511;
import net.minecraft.class_1542;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import net.minecraft.class_757;
import org.joml.Matrix4f;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.render.IMixinGameRenderer;
import org.rusherhack.client.api.events.render.EventRender;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.system.Colors;
import org.rusherhack.client.api.system.Colors$ColorMode;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.subscribe.SubscriberBase;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;

public final class Module_6E2431 extends ToggleableModule {
   private final BooleanSetting R;
   private final EnumSetting<C_0271> և = new EnumSetting<>(CommandException.$("w}^w"), C_0271.THREE_DIMENSIONAL);
   private final EnumSetting<C_0455> Ť;
   private final NullSetting PopupWindow$2;
   private final EnumSetting<Colors$ColorMode> C_00AA = new EnumSetting<>(SubscriberBase.$("\u0004'+'5\u0005(,\""), Colors$ColorMode.DISTANCE);
   private final BooleanSetting C_03CE;
   private final BooleanSetting C_03B0;
   public final NumberSetting<Float> Җ;
   private final BooleanSetting ArgImpl13;
   public static Module_6E2431 C_0290;
   public final NumberSetting<Integer> GlobalsImpl;
   private final BooleanSetting ɋ;
   private final BooleanSetting C_04CC;
   private final BooleanSetting Á;
   private final BooleanSetting reloadCommand;
   private final BooleanSetting Module_2F0796;
   private final BooleanSetting namemcCommand;
   private final BooleanSetting Ԗ;
   private final BooleanSetting C_0466;
   private static class_11286 RusherhackImpl31 = null;
   private static final Map e = new HashMap(13);

   private boolean Ȩ(class_1297 var1) {
      String var4 = Ͱ.Շ();
      class_1297 var5 = var1;
      Module_6E2431 var6 = this;
      Z var10002 = class_1297.equals(class_310.method_1560());
      if (var4 != null) {
         if (var10002 != false) {
            int var8 = 3 ^ 3;
            boolean var18 = true;
            return (var8 != 0);
         }

         var10002 = var5 instanceof class_1657;
      }

      if (var4 != null) {
         if (var10002 != false) {
            var10002 = var5 instanceof class_746;
            if (var4 != null) {
               if (var10002 != 0) {
                  Boolean var17 = (Boolean)Setting.getValue();
                  return Boolean.booleanValue();
               }

               var10002 = org.rusherhack.client.RusherhackImpl49.EventCancellable$4;
               org.rusherhack.client.RusherhackImpl49.Ӗ();
               class_1297.method_5477();
               Ƽ.isFriend(class_2561.getString());
            }

            if (var4 != null) {
               if (var10002 != 0) {
                  Boolean var16 = (Boolean)Setting.getValue();
                  return Boolean.booleanValue();
               }

               var10002 = org.rusherhack.client.RusherhackImpl49.EventCancellable$4;
               org.rusherhack.client.RusherhackImpl49.Ӗ();
               class_1297.method_5477();
               Ƽ.isEnemy(class_2561.getString());
            }

            if (var4 != null) {
               if (var10002 != 0) {
                  Boolean var15 = (Boolean)Setting.getValue();
                  return Boolean.booleanValue();
               }

               var10002 = var6.C_04CC;
               Boolean var14 = (Boolean)Setting.getValue();
               Boolean.booleanValue();
            }

            return (boolean)var10002;
         }

         var10002 = Module_78B2C1.Rusherhack$46;
         Module_78B2C1.isHostileMob(var5);
      }

      if (var4 != null) {
         if (var10002 != false) {
            Boolean var13 = (Boolean)Setting.getValue();
            return Boolean.booleanValue();
         }

         var10002 = Module_78B2C1.Rusherhack$46;
         Module_78B2C1.isNeutralMob(var5);
      }

      if (var4 != null) {
         if (var10002 != false) {
            Boolean var12 = (Boolean)Setting.getValue();
            return Boolean.booleanValue();
         }

         var10002 = Module_78B2C1.Rusherhack$46;
         Module_78B2C1.isPassiveMob(var5);
      }

      if (var4 != null) {
         if (var10002 != false) {
            Boolean var11 = (Boolean)Setting.getValue();
            return Boolean.booleanValue();
         }

         var10002 = Module_78B2C1.Rusherhack$46;
         Module_78B2C1.isVehicleEntity(var5);
      }

      if (var4 != null) {
         if (var10002 != false) {
            Boolean var10 = (Boolean)Setting.getValue();
            return Boolean.booleanValue();
         }

         var10002 = var5 instanceof class_1511;
      }

      if (var4 != null) {
         if (var10002 != false) {
            Boolean var9 = (Boolean)Setting.getValue();
            return Boolean.booleanValue();
         }

         var10002 = var5 instanceof class_1542;
      }

      if (var4 != null) {
         if (var10002 != false) {
            Boolean var10003 = (Boolean)Setting.getValue();
            return Boolean.booleanValue();
         }

         var10002 = false;
         boolean var10004 = true;
      }

      return (boolean)var10002;
   }

   private static class_11286 EventImpl3() {
      String var2 = Ͱ.Շ();
      if (RusherhackImpl31 == null) {
         RusherhackImpl31 = new class_11286(CommandException.$("`OaRwHz[qQMN`[q_`IMO|X}Xp_v"));
      }

      return RusherhackImpl31;
   }

   public Module_6E2431() {
      super(CommandException.$("FHsYwHa"), SubscriberBase.$("\u0003:&?4h+!)-4h3'g-)<.<.-4"), ModuleCategory.RENDER);
      String var10016 = CommandException.$("n`[|Ib[`_|Yk");
      boolean var10019 = true;
      Integer var10017 = 255;
      int var10018 = 3 ^ 3;
      boolean var10020 = true;
      Integer var45 = var10018;
      boolean var10021 = true;
      this.GlobalsImpl = new NumberSetting<>(var10016, var10017, var45, 255);
      String var10015 = SubscriberBase.$("\u0000.,\"\u000ev");
      int var46 = 5 >> 2;
      this.C_03CE = new BooleanSetting(var10015, Boolean.valueOf((5 >> 2 != 0)));
      this.PopupWindow$2 = new NullSetting(CommandException.$("F[`]wNa"));
      String var10013 = SubscriberBase.$("\u0017$&1\":4");
      int var44 = 2 ^ 3;
      this.C_04CC = new BooleanSetting(var10013, true ^ true);
      String var10012 = CommandException.$("iwVt");
      int var41 = 5 >> 3;
      boolean var43 = true;
      this.Module_2F0796 = new BooleanSetting(var10012, Boolean.valueOf((var41 != 0)));
      String var10011 = SubscriberBase.$("\u0001:.-),4");
      int var10014 = 5 >> 2;
      this.Á = new BooleanSetting(var10011, Boolean.valueOf((5 >> 2 != 0)));
      String var10010 = CommandException.$("WTwW{_a");
      int var42 = 2 ^ 3;
      this.ɋ = new BooleanSetting(var10010, true ^ true);
      String var10009 = SubscriberBase.$("\u0000(;3!+-4");
      int var40 = 4 ^ 5;
      this.namemcCommand = new BooleanSetting(var10009, true ^ true);
      String var10008 = CommandException.$("jsIaSd_a");
      int var32 = 4 ^ 5;
      this.reloadCommand = new BooleanSetting(var10008, true ^ true);
      String var10007 = SubscriberBase.$("\u0006\"=3:&$4");
      int var22 = 3 >> 1;
      this.Ԗ = new BooleanSetting(var10007, Boolean.valueOf((3 >> 1 != 0)));
      String var10006 = CommandException.$("lwR{Y~_a");
      int var7 = 5 >> 3;
      boolean var17 = true;
      this.C_03B0 = new BooleanSetting(var10006, Boolean.valueOf((var7 != 0)));
      String var10005 = SubscriberBase.$("\u000b514<&$4");
      int var4 = 3 >> 2;
      boolean var13 = true;
      this.C_0466 = new BooleanSetting(var10005, Boolean.valueOf((var4 != 0)));
      String var10004 = CommandException.$("[NwWa");
      int var2 = 3 ^ 3;
      boolean var8 = true;
      this.ArgImpl13 = new BooleanSetting(var10004, Boolean.valueOf((var2 != 0)));
      String var10003 = SubscriberBase.$("\u00148.&\"");
      int var1 = 3 ^ 3;
      boolean var5 = true;
      (new BooleanSetting(var10003, Boolean.valueOf((var1 != 0)))).R = BooleanSetting.setVisibility(() -> {
         C_0271 var10001 = (C_0271)Setting.getValue();
         return C_0271.equals(C_0271.THREE_DIMENSIONAL);
      });
      new NumberSetting<>(CommandException.$("FR{YyTwIa"), 1.0F, 0.1F, 5.0F);
      NumberSetting.incremental(0.10000000149011612).Җ = NumberSetting.setVisibility(() -> {
         C_0271 var10001 = (C_0271)Setting.getValue();
         return C_0271.equals(C_0271.THREE_DIMENSIONAL);
      });
      (new EnumSetting<C_0455>(SubscriberBase.$("\u001c&: -3"), C_0455.FEET)).Ť = EnumSetting.setVisibility(() -> {
         C_0271 var10001 = (C_0271)Setting.getValue();
         return C_0271.equals(C_0271.THREE_DIMENSIONAL);
      });
      C_0290 = this;
      int var9 = 3 & 5;
      Setting[] var3 = new Setting[3 & 5];
      boolean var10 = true;
      int var11 = 3 & 4;
      boolean var18 = true;
      var3[var11] = this.Module_2F0796;
      Setting.addSubSettings(var3);
      boolean var14 = true;
      Setting[] var6 = new Setting[9];
      boolean var15 = true;
      int var16 = 5 >> 3;
      boolean var23 = true;
      var6[var16] = this.C_04CC;
      int var24 = 3 & 5;
      var6[3 & 5] = this.Á;
      boolean var25 = true;
      var6[2] = this.ɋ;
      boolean var26 = true;
      var6[3] = this.namemcCommand;
      boolean var27 = true;
      var6[4] = this.reloadCommand;
      boolean var28 = true;
      var6[5] = this.Ԗ;
      boolean var29 = true;
      var6[6] = this.C_03B0;
      boolean var30 = true;
      var6[7] = this.C_0466;
      boolean var31 = true;
      var6[8] = this.ArgImpl13;
      Setting.addSubSettings(var6);
      boolean var19 = true;
      Setting[] var12 = new Setting[7];
      boolean var20 = true;
      int var21 = 2 & 5;
      boolean var33 = true;
      var12[var21] = this.C_00AA;
      int var34 = 4 ^ 5;
      var12[4 ^ 5] = this.GlobalsImpl;
      boolean var35 = true;
      var12[2] = this.C_03CE;
      boolean var36 = true;
      var12[3] = this.PopupWindow$2;
      boolean var37 = true;
      var12[4] = this.R;
      boolean var38 = true;
      var12[5] = this.Җ;
      boolean var39 = true;
      var12[6] = this.Ť;
      Module.registerSettings(var12);
   }

   public static class_243 Module_ADEFEA() {
      class_4184 var2 = class_757.method_19418();
      new class_243(0.0, 0.0, 1.0);
      class_243.method_1037(-((float)Math.toRadians(class_4184.method_19329())));
      class_243.method_1024(-((float)Math.toRadians(class_4184.method_19330())));
      return class_243.method_1019(class_4184.method_71156());
   }

   private float Rusherhack$163(class_1297 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: aload 1
      // 02: astore 0
      // 03: astore 1
      // 04: aload 1
      // 05: checkcast org/rusherhack/client/impl/Module_6E2431
      // 08: getfield org/rusherhack/client/impl/Module_6E2431.Ť Lorg/rusherhack/core/setting/EnumSetting;
      // 0b: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0e: checkcast org/rusherhack/client/impl/C_0455
      // 11: invokestatic org/rusherhack/client/impl/C_0455.ordinal ()I
      // 14: lookupswitch 47 2 1 28 2 42
      // 30: aload 0
      // 31: goto 34
      // 34: bipush 0
      // 35: ifne 34
      // 38: invokestatic net/minecraft/class_1297.method_5751 ()F
      // 3b: fconst_2
      // 3c: fdiv
      // 3d: freturn
      // 3e: aload 0
      // 3f: invokestatic net/minecraft/class_1297.method_5751 ()F
      // 42: freturn
      // 43: fconst_0
      // 44: freturn
   }

   @Subscribe
   private void Υ(EventRender3D var1) {
      label41: {
         String var4 = Ͱ.Շ();
         var16 = this;
         BooleanSetting var10000 = Globals.mc.field_1690.field_1842;
         if (var4 != null) {
            if (!Globals.mc.field_1690.field_1842) {
               break label41;
            }

            var10000 = var16.C_03CE;
            Boolean var10001 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var10000 != false) {
            return;
         }
      }

      IRenderer3D var15 = EventRender3D.getRenderer();
      class_4587 var5 = EventRender3D.getMatrixStack();
      float var6 = EventRender.getPartialTicks();
      class_243 var7 = Module_ADEFEA();
      RenderSystem.backupProjectionMatrix();
      C_0543();

      try {
         IRenderer3D.begin(var5);
         class_243 var12 = var7;
         IRenderer3D var11 = var15;
         float var10 = var6;
         Module_6E2431 var9 = var16;
         ծ((var4x, var5x) -> var9.lambda$onRender3D$3(var10, var11, var12, var4x, var5x));
         IRenderer3D.end();
      } finally {
         RenderSystem.restoreProjectionMatrix();
      }
   }

   public static void C_0543() {
      class_4184 var2 = class_757.method_19418();
      float var3 = class_4184.method_55437();
      int var8 = 3 & 5;
      float var9 = var3;
      var3 = IMixinGameRenderer.invokeGetFov(var2, var9, (var8 != 0));
      Matrix4f var12 = class_757.method_22973(var3);
      EventImpl3();
      GpuBufferSlice var10005 = class_11286.method_71123(var12);
      class_10366 var10 = class_10366.field_54953;
      RenderSystem.setProjectionMatrix(var10005, var10);
   }

   private void ծ(BiConsumer<class_1297, Integer> var1) {
      String var4 = Ͱ.Շ();
      Module_6E2431 var6 = this;
      WorldUtils.getEntities();
      Iterator var5 = List.iterator();

      while (Iterator.hasNext()) {
         class_1297 var13 = (class_1297)Iterator.next();
         Colors var10004 = Ȩ(var13);
         if (var4 != null) {
            if (var10004 == 0) {
               continue;
            }

            var10004 = RusherHackAPI.colors();
            EnumSetting var10006 = var6.C_00AA;
            Colors$ColorMode var12 = (Colors$ColorMode)Setting.getValue();
            Colors.getEntityColor((class_1297)var10006, var12);
            Color.getRGB();
            ColorUtils.transparency((Integer)Setting.getValue(), Integer.intValue());
         }

         Colors var7 = var10004;
         BiConsumer.accept(var13, Integer.valueOf((int)var7));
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
