package org.rusherhack.client.impl;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import it.unimi.dsi.fastutil.objects.ObjectIntPair;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.class_1259;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_327;
import net.minecraft.class_329;
import net.minecraft.class_332;
import net.minecraft.class_337;
import net.minecraft.class_345;
import net.minecraft.class_3532;
import net.minecraft.class_5250;
import net.minecraft.class_1259.class_1260;
import net.minecraft.class_1259.class_1261;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.gui.IMixinBossHealthOverlay;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.events.game.render.C_0543;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;

public final class Module_C8F3C2 extends ToggleableModule {
   private final EnumSetting<C_0289> Rusherhack$106;
   private static final long a = 31138213152283L;
   private static final Map e = new HashMap(13);

   @Override
   public String getMetadata() {
      return EnumSetting.getDisplayValue();
   }

   private void б(class_332 var1, int var2, int var3, class_1259 var4, int var5, class_2960[] var6, class_2960[] var7) {
      class_1259 var32 = var4;
      class_1260 var10005 = ((Object[])class_1259.method_5420())[class_1260.ordinal()];
      int var10008 = 1;
      int var10009 = 1;
      var10008 = 3 >> 2;
      boolean var10010 = true;
      var10009 = 3 & 4;
      int var10011 = 1;
      boolean var10015 = true;
      int var14 = 5;
      int var15 = var5;
      int var16 = var3;
      int var17 = var2;
      int var18 = var10009;
      int var19 = var10008;
      int var20 = 5;
      int var21 = 182;
      class_1260 var22 = var10005;
      class_332.method_70846((RenderPipeline)var32, (class_2960)var22, var21, var20, var19, var18, var17, var16, var15, var14);
      if (class_1259.method_5415() != class_1261.field_5795) {
         class_1261 var34 = class_1259.method_5415();
         var10009 = class_1261.ordinal();
         int var10012 = 3 & 5;
         class_1261 var35 = ((Object[])var34)[var10009 - (3 & 5)];
         var10011 = true;
         int var40 = 1;
         var10011 = 3 & 4;
         boolean var10013 = true;
         var40 = 3 >> 2;
         boolean var10014 = true;
         boolean var10018 = true;
         int var23 = 5;
         int var24 = var5;
         int var25 = var3;
         int var26 = var2;
         int var27 = var40;
         int var28 = var10011;
         int var29 = 5;
         int var30 = 182;
         class_1261 var31 = var35;
         class_332.method_70846((RenderPipeline)var32, (class_2960)var31, var30, var29, var28, var27, var26, var25, var24, var23);
      }
   }

   @Subscribe
   private void Ə(org.rusherhack.client.impl.events.game.render.EventCancellableImpl14 var1) {
      String var4 = Ͱ.Շ();
      if (var4 != null) {
         org.rusherhack.client.impl.events.game.render.EventCancellableImpl14.Ӏ();
         if (!C_0543.equals(C_0543.BOSS_HEALTH)) {
            return;
         }
      }

      int var10003 = 3 & 5;
      EventCancellable.setCancelled(true & true);
   }

   private void C_04A7(class_332 var1, int var2, int var3, class_1259 var4) {
      class_1259 var24 = var4;
      boolean var10008 = true;
      class_2960[] var12 = class_337.field_45346;
      class_2960[] var13 = class_337.field_45344;
      int var14 = 182;
      class_1259 var15 = var24;
      int var16 = var3;
      int var17 = var2;
      б(var1, var17, var16, var15, var14, var13, var12);
      float var10002 = class_1259.method_5412();
      int var10003 = 3 & 4;
      boolean var10005 = true;
      boolean var10006 = true;
      int var7;
      if ((var7 = class_3532.method_53063(var10002, var10003, 182)) > 0) {
         class_2960[] var18 = class_337.field_45347;
         class_2960[] var19 = class_337.field_45345;
         int var20 = var7;
         class_1259 var21 = var24;
         int var22 = var3;
         int var23 = var2;
         б(var1, var23, var22, var21, var20, var19, var18);
      }
   }

   @Subscribe
   private void Module_43DA93(EventRender2D var1) {
      long var2 = a ^ 133259541873971L;
      String var4 = Ͱ.Շ();
      if (Setting.getValue() != C_0289.HIDE) {
         HashMap var26 = new HashMap();
         IMixinBossHealthOverlay var10002 = (IMixinBossHealthOverlay)class_329.method_1740();
         IMixinBossHealthOverlay.getEvents();
         Map.entrySet();
         Iterator var6 = Set.iterator();

         while (true) {
            if (Iterator.hasNext()) {
               Entry var7 = (Entry)Iterator.next();
               class_345 var10008 = (class_345)Entry.getValue();
               class_345.method_5414();
               String var8 = class_2561.getString();
               Entry var25 = var7;
               Map.compute(var8, (var1x, var2x) -> lambda$onRender2D$0(var25, var1x, (ObjectIntPair)var2x));
               if (var4 != null) {
                  continue;
               }
            } else {
               boolean var10007 = Map.isEmpty();
               if (var4 == null) {
                  break;
               }

               if (var10007) {
                  return;
               }
            }

            EventRender2D.getGraphics();
            break;
         }

         int var10013;
         int var29 = var10013;
         var10013 = 6823;
         long var10014 = 2583104697104310285L ^ var2;
         boolean var10015 = true;
         int var30 = 12;
         Map.entrySet();
         Iterator var31 = Set.iterator();

         while (Iterator.hasNext()) {
            Entry var27 = (Entry)Iterator.next();
            boolean var10020 = true;
            int var10017 = var29 / 2;
            var10020 = true;
            int var9 = var10017 - 91;
            int var10 = var30;
            ObjectIntPair var10018 = (ObjectIntPair)Entry.getValue();
            class_345 var11 = (class_345)ObjectIntPair.first();
            ObjectIntPair var37 = (ObjectIntPair)Entry.getValue();
            int var12 = ObjectIntPair.secondInt();
            class_332 var10024 = EventRender2D.getGraphics();
            class_345 var17 = var11;
            int var18 = var10;
            int var19 = var9;
            C_04A7(var10024, var19, var18, var17);
            String var38 = (String)Entry.getKey();
            int var10026 = 3 & 5;
            int var10028 = 3 & 5;
            String var39;
            if (var12 != var10026) {
               var39 = EnchantReference.$("\u0011jIgUk");
               var10028 = 2 ^ 3;
               Object[] var41 = new Object[2 ^ 3];
               int var43 = 1;
               var43 = 3 >> 2;
               boolean var10030 = true;
               var41[var43] = var12;
               Object[] var20 = var41;
               var39 = String.format(var39, var20);
            } else {
               var39 = "";
            }

            class_5250 var28 = class_2561.method_43470(var38 + var39);
            var9 = class_327.method_27525(var28);
            boolean var45 = true;
            int var40 = var29 / 2;
            boolean var10029 = true;
            var9 = var40 - var9 / 2;
            var45 = true;
            var10 -= 9;
            class_332 var10027 = EventRender2D.getGraphics();
            int var21 = 16777215;
            int var22 = var10;
            int var23 = var9;
            class_5250 var24 = var28;
            class_332.method_27535(Globals.mc.field_1772, var24, var23, var22, var21);
            int var48 = 3 & 5;
            Objects.requireNonNull(Globals.mc.field_1772);
            boolean var10031 = true;
            var30 = var10027 + 10 + 9;
            class_332 var47 = EventRender2D.getGraphics();
            var48 = class_332.method_51443();
            boolean var10033 = true;
            if (!(var47 < var48 / 3)) {
               break;
            }
         }
      }
   }

   public Module_C8F3C2() {
      int var10001 = 3 & 5;
      super(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("Z\u001ak\u0006K\u0001y\u0016s"), EnchantReference.$("|-U+W;\u00116Y'\u0011 ^1BbS#C1"), ModuleCategory.RENDER);
      this.Rusherhack$106 = new EnumSetting<>(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("8w\u0011}"), C_0289.STACK);
      int var10003 = 1;
      Setting[] var1 = new Setting[var10001];
      var10003 = true;
      var10003 = 3 & 4;
      boolean var10005 = true;
      var1[var10003] = this.Rusherhack$106;
      Module.registerSettings(var1);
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
