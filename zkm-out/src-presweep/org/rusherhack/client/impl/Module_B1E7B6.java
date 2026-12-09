package org.rusherhack.client.impl;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;
import net.minecraft.class_1268;
import net.minecraft.class_1306;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import net.minecraft.class_7833;
import org.joml.Quaternionfc;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.events.game.render.EventCancellableImpl;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;

public final class Module_B1E7B6 extends ToggleableModule {
   private final BooleanSetting PopupWindow$3;
   private final BooleanSetting TextHudElementImpl14;
   private final NumberSetting<Integer> Š;
   public final NumberSetting<Float> Υ;
   private final NumberSetting<Float> Ř;
   private final NumberSetting<Float> ListHudElementImpl4;
   private final NumberSetting<Float> Module_7BB173;
   private final NumberSetting<Float> Ƌ;
   private final BooleanSetting EventCancellableImpl19;
   private final EnumSetting<C_0401> ɪ;
   private final BooleanSetting ș;
   private final BooleanSetting ŕ;
   private final NumberSetting<Integer> C_028F;
   private final BooleanSetting Ļ;
   private final NumberSetting<Float> Rusherhack$107;
   private final NumberSetting<Integer> C_04D1;
   private final NumberSetting<Integer> Module_D75BB4;
   private final BooleanSetting TextComponent$2;
   private final NumberSetting<Float> Rusherhack$152;
   private final BooleanSetting ShortListHudElementImpl2;
   private GpuBufferSlice Х;
   private final NumberSetting<Integer> Ƃ;
   private final NumberSetting<Float> C_0207;
   public static Module_B1E7B6 Ŗ;
   private final BooleanSetting RusherhackImpl10;
   private final NumberSetting<Float> C_0584;
   private final org.rusherhack.client.impl.render.GlobalsImpl13 C_04CC;
   private final NumberSetting<Float> AbstractCommand$4;
   private final GpuBuffer G;
   private final NumberSetting<Float> Module_271E7A;
   private final BooleanSetting ListItemContent$4;
   private final NumberSetting<Float> Ċ;
   private final NumberSetting<Integer> Rusherhack$134;
   private final BooleanSetting RusherhackImpl35;
   private final BooleanSetting ɖ;
   private final NumberSetting<Float> Қ;
   private final BooleanSetting ç;
   private final BooleanSetting Rusherhack$80;
   private final NumberSetting<Integer> Ђ;
   private final BooleanSetting Ȍ;
   private final NumberSetting<Integer> ϩ;
   private final BooleanSetting TextHudElementImpl17;
   private final BooleanSetting Δ;
   private final BooleanSetting PopupWindow$5;
   private final ColorSetting Ǎ;
   private static final Map e = new HashMap(13);

   @Subscribe
   private void ShortListHudElementImpl4(org.rusherhack.client.impl.events.game.render.Event$3 var1) {
      String var4;
      class_1268 var5;
      Module_B1E7B6 var6;
      Object var10007;
      var4 = Ͱ.Շ();
      var6 = this;
      org.rusherhack.client.impl.events.game.render.Event$3.ī();
      var5 = class_1306.equals(class_746.method_6068()) ? class_1268.field_5808 : class_1268.field_5810;
      class_746.method_5998(var5);
      class_4587 var7 = org.rusherhack.client.impl.events.game.render.Event$3.Module_F4C8D7();
      Boolean var10006 = (Boolean)Setting.getValue();
      var10007 = Boolean.booleanValue();
      label216:
      if (var4 != null) {
         if (var10007 == 0) {
            var10007 = var1;
            boolean var10008 = org.rusherhack.client.impl.events.game.render.Event$3.C_016B();
            if (var4 == null) {
               break label216;
            }

            if (var10008) {
               return;
            }
         }

         var10007 = var1;
         org.rusherhack.client.impl.events.game.render.Event$3.ī();
         class_1306.equals(class_1306.field_6182);
      }

      if (var4 != null) {
         if (var10007 != 0) {
            Boolean var13 = (Boolean)Setting.getValue();
            BooleanSetting var15 = Boolean.booleanValue();
            if (var4 != null) {
               if (var15 == false) {
                  return;
               }

               var15 = var6.RusherhackImpl35;
               Boolean var16 = (Boolean)Setting.getValue();
               Boolean.booleanValue();
            }

            label148:
            if (var4 != null) {
               label168:
               if (var15 != false) {
                  label223: {
                     var15 = var6.ŕ;
                     Boolean var17 = (Boolean)Setting.getValue();
                     class_746 var20 = Boolean.booleanValue();
                     if (var4 != null) {
                        if (var20 != false) {
                           break label223;
                        }

                        var20 = Globals.mc.field_1724;
                        class_746.method_6115();
                     }

                     if (var4 != null) {
                        if (var20 == false) {
                           break label223;
                        }

                        var20 = Globals.mc.field_1724;
                        class_746.method_6048();
                     }

                     if (var4 != null) {
                        if (!(var20 > 0)) {
                           break label223;
                        }

                        var20 = Globals.mc.field_1724;
                        class_746.method_6058();
                        class_1268.equals(var5);
                     }

                     if (var4 == null) {
                        break label148;
                     }

                     if (var20 != false) {
                        break label168;
                     }
                  }

                  Float var10013 = (Float)Setting.getValue();
                  Float.floatValue();
                  Float var10016 = (Float)Setting.getValue();
                  Float.floatValue();
                  class_4587.method_46416((float)var6.Қ, (Float)Setting.getValue(), Float.floatValue());
               }

               var15 = var6.ș;
               Boolean var18 = (Boolean)Setting.getValue();
               Boolean.booleanValue();
            }

            if (var4 != null) {
               if (var15 != false) {
                  Float var21 = (Float)Setting.getValue();
                  Float.floatValue();
                  Float var24 = (Float)Setting.getValue();
                  Float.floatValue();
                  class_4587.method_22905((float)var6.Ƌ, (Float)Setting.getValue(), Float.floatValue());
               }

               var15 = var6.Ȍ;
               Boolean var19 = (Boolean)Setting.getValue();
               Boolean.booleanValue();
            }

            if (var15 != false) {
               Integer var22 = (Integer)Setting.getValue();
               class_4587.method_22907((Quaternionfc)class_7833.rotationDegrees(Integer.intValue()));
               Integer var25 = (Integer)Setting.getValue();
               class_4587.method_22907((Quaternionfc)class_7833.rotationDegrees(Integer.intValue()));
               Integer var10020 = (Integer)Setting.getValue();
               class_4587.method_22907((Quaternionfc)class_7833.rotationDegrees(Integer.intValue()));
               return;
            }

            return;
         }

         var10007 = var1;
         org.rusherhack.client.impl.events.game.render.Event$3.ī();
         class_1306.equals(class_1306.field_6183);
      }

      if (var4 != null) {
         if (var10007 == 0) {
            return;
         }

         var10007 = var6.Δ;
         Boolean var8 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var4 != null) {
         if (var10007 == 0) {
            return;
         }

         var10007 = var6.ShortListHudElementImpl2;
         Boolean var9 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      label175:
      if (var4 != null) {
         label195:
         if (var10007 != 0) {
            label225: {
               var10007 = var6.Rusherhack$80;
               Boolean var10 = (Boolean)Setting.getValue();
               class_746 var10009 = Boolean.booleanValue();
               if (var4 != null) {
                  if (var10009 != false) {
                     break label225;
                  }

                  var10009 = Globals.mc.field_1724;
                  class_746.method_6115();
               }

               if (var4 != null) {
                  if (var10009 == false) {
                     break label225;
                  }

                  var10009 = Globals.mc.field_1724;
                  class_746.method_6048();
               }

               if (var4 != null) {
                  if (!(var10009 > 0)) {
                     break label225;
                  }

                  var10009 = Globals.mc.field_1724;
                  class_746.method_6058();
                  class_1268.equals(var5);
               }

               if (var4 == null) {
                  break label175;
               }

               if (var10009 != false) {
                  break label195;
               }
            }

            Float var10011 = (Float)Setting.getValue();
            Float.floatValue();
            Float var10014 = (Float)Setting.getValue();
            Float.floatValue();
            class_4587.method_46416((float)var6.Ř, (Float)Setting.getValue(), Float.floatValue());
         }

         var10007 = var6.TextHudElementImpl17;
         Boolean var11 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var4 != null) {
         if (var10007 != 0) {
            Float var14 = (Float)Setting.getValue();
            Float.floatValue();
            Float var10012 = (Float)Setting.getValue();
            Float.floatValue();
            class_4587.method_22905((float)var6.C_0207, (Float)Setting.getValue(), Float.floatValue());
         }

         var10007 = var6.ɖ;
         Boolean var12 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var10007 != 0) {
         Integer var10010 = (Integer)Setting.getValue();
         class_4587.method_22907((Quaternionfc)class_7833.rotationDegrees(Integer.intValue()));
         Integer var23 = (Integer)Setting.getValue();
         class_4587.method_22907((Quaternionfc)class_7833.rotationDegrees(Integer.intValue()));
         Integer var10018 = (Integer)Setting.getValue();
         class_4587.method_22907((Quaternionfc)class_7833.rotationDegrees(Integer.intValue()));
      }
   }

   public Module_B1E7B6() {
      Module_B1E7B6 var4 = this;
      this(BlockReference.$("8>\u000b #8\n2\u0002"), Notification.$("n7G1E!\u0003!L-QxU1F/N7G=O"), ModuleCategory.RENDER);
      String var10005 = BlockReference.$("\u0004\u00066\n2\u001c");
      String var10006 = Notification.$("\rP=\u00037V,O1M=\u0003+K9G=QxE*L5\u0003\u001dp\b\u00035L<V4F");
      int var10007 = 2 & 5;
      int var10009 = 1;
      var4.PopupWindow$3 = new BooleanSetting(var10005, var10006, Boolean.valueOf((var10007 != 0)));
      new ColorSetting(BlockReference.$("-8\u00028\u001c"), Notification.$("`7O7QxL>\u0003,K=\u0003+K9G=Q"), Color.RED);
      int var10003 = 3 ^ 3;
      boolean var13 = true;
      ColorSetting.setAlphaAllowed((var10003 != 0));
      int var10004 = 3 & 4;
      boolean var14 = true;
      ColorSetting var12 = ColorSetting.setThemeSync((var10004 != 0));
      var10007 = 4 ^ 5;
      var12.Ǎ = ColorSetting.setRainbow(true ^ true);
      var10006 = BlockReference.$("<6\u00079\f8\u0019\u0010\u001c6\n>\u000b9\u001a");
      var10009 = 3 >> 1;
      (new BooleanSetting(var10006, Boolean.valueOf((3 >> 1 != 0)))).PopupWindow$5 = BooleanSetting.setVisibility(var4.Ǎ::isRainbow);
      Ͱ.Շ();
      String var10047 = Notification.$("\u001eJ4O");
      String var10048 = BlockReference.$("(>\u0002;N#\u00062N>\u0000$\u00073\u000bw\u00011N#\u00062N8\f=\u000b4\u001a");
      int var10051 = 4 ^ 5;
      var4.RusherhackImpl10 = new BooleanSetting(var10047, var10048, true ^ true);
      var4.ɪ = new EnumSetting<>(
         Notification.$("e1O4J6D"),
         BlockReference.$("&8\u0019w\u001a?\u000bw\u00079\u001d>\n2N8\bw\u001a?\u000bw\u00015\u00042\r#N$\u00068\u001b;\nw\f2N1\u0007;\u00022\n"),
         C_0401.FLAT
      );
      String var10046 = Notification.$("l(B;J,Z");
      int var10049 = 1;
      Integer var170 = 80;
      int var173 = 3 ^ 3;
      boolean var10050 = true;
      Integer var174 = var173;
      boolean var178 = true;
      var4.C_028F = new NumberSetting<>(var10046, var170, var174, 255);
      String var10045 = BlockReference.$("!\"\u001a;\u00079\u000b");
      var10046 = Notification.$("\u0017V,O1M=\u0003,K=\u00037A2F;W");
      var10049 = 2 ^ 3;
      var4.EventCancellableImpl19 = new BooleanSetting(var10045, var10046, true ^ true);
      String var10044 = BlockReference.$("9>\n#\u0006");
      boolean var171 = true;
      Integer var165 = 3;
      int var175 = 3 & 5;
      Integer var169 = 3 & 5;
      boolean var177 = true;
      var4.C_04D1 = new NumberSetting<>(var10044, var165, var169, 50);
      String var10043 = Notification.$("\u001eB<F");
      var10044 = BlockReference.$("\u0011\u000f3\u000bw\u001a?\u000bw\u0001\"\u001a;\u00079\u000b");
      int var172 = 4 ^ 5;
      var4.Ļ = new BooleanSetting(var10043, var10044, true ^ true);
      (new NumberSetting<Float>(Notification.$("e\u0017u"), 75.0F, 10.0F, 150.0F)).Υ = NumberSetting.incremental(1.0);
      String var10042 = BlockReference.$("&6\u00003\u001d");
      int var162 = 5 >> 3;
      boolean var166 = true;
      var4.ç = new BooleanSetting(var10042, Boolean.valueOf((var162 != 0)));
      String var10041 = Notification.$("\u000bT9Z");
      var10042 = BlockReference.$("\u0003\u00010\t;\u000bw\u00186\u0000>\u0002;\u000fw\u00038\u001a>\u00019N$\u00196\u0017");
      int var167 = 2 ^ 3;
      var4.TextHudElementImpl14 = new BooleanSetting(var10041, var10042, true ^ true);
      String var10040 = Notification.$("\u000bK9G7T");
      var10041 = BlockReference.$(":8\t0\u00022N!\u000f9\u0007;\u00026N$\u00066\n8\u0019");
      int var164 = 5 >> 2;
      var4.TextComponent$2 = new BooleanSetting(var10040, var10041, Boolean.valueOf((5 >> 2 != 0)));
      String var10039 = Notification.$("\u0014F>W");
      int var161 = 2 ^ 3;
      var4.ListItemContent$4 = new BooleanSetting(var10039, true ^ true);
      String var10038 = BlockReference.$("=4\u000f;\u000b");
      int var158 = 4 ^ 5;
      var4.ș = new BooleanSetting(var10038, true ^ true);
      (new NumberSetting<Float>(Notification.$("{"), 1.0F, 0.0F, 2.0F)).Ċ = NumberSetting.incremental(0.1);
      (new NumberSetting<Float>(BlockReference.$("7"), 1.0F, 0.0F, 2.0F)).Module_271E7A = NumberSetting.incremental(0.1);
      (new NumberSetting<Float>(Notification.$("y"), 1.0F, 0.0F, 2.0F)).Ƌ = NumberSetting.incremental(0.1);
      String var10037 = BlockReference.$("\u0005\u0001#\u000f#\u000b");
      int var154 = 3 & 5;
      var4.Ȍ = new BooleanSetting(var10037, true & true);
      String var10036 = Notification.$("{");
      int var142 = 5 >> 3;
      boolean var151 = true;
      Integer var143 = var142;
      int var147 = 3 ^ 3;
      boolean var155 = true;
      Integer var148 = var147;
      boolean var159 = true;
      var4.ϩ = new NumberSetting<>(var10036, var143, var148, 360);
      String var10035 = BlockReference.$("7");
      int var137 = 3 & 4;
      boolean var149 = true;
      Integer var138 = var137;
      int var144 = 2 & 5;
      boolean var152 = true;
      Integer var145 = var144;
      boolean var156 = true;
      var4.Ƃ = new NumberSetting<>(var10035, var138, var145, 360);
      String var10034 = Notification.$("y");
      int var133 = 2 & 5;
      boolean var146 = true;
      Integer var134 = var133;
      int var139 = 3 >> 2;
      boolean var150 = true;
      Integer var140 = var139;
      boolean var153 = true;
      var4.Rusherhack$134 = new NumberSetting<>(var10034, var134, var140, 360);
      String var10033 = BlockReference.$("\u0018\b1\u001d2\u001a");
      int var141 = 3 & 5;
      var4.RusherhackImpl35 = new BooleanSetting(var10033, true & true);
      String var10032 = Notification.$("t0J4F\u001dB,J6D");
      int var118 = 3 >> 2;
      boolean var135 = true;
      var4.ŕ = new BooleanSetting(var10032, Boolean.valueOf((var118 != 0)));
      (new NumberSetting<Float>(BlockReference.$("6"), 0.0F, -3.0F, 3.0F)).ListHudElementImpl4 = NumberSetting.incremental(0.1);
      (new NumberSetting<Float>(Notification.$("z"), 0.0F, -3.0F, 3.0F)).C_0584 = NumberSetting.incremental(0.1);
      (new NumberSetting<Float>(BlockReference.$("4"), 0.0F, -3.0F, 3.0F)).Қ = NumberSetting.incremental(0.1);
      String var10031 = Notification.$("q1D0W");
      int var125 = 2 ^ 3;
      var4.Δ = new BooleanSetting(var10031, true ^ true);
      String var10030 = BlockReference.$("=4\u000f;\u000b");
      int var119 = 3 >> 1;
      var4.TextHudElementImpl17 = new BooleanSetting(var10030, Boolean.valueOf((3 >> 1 != 0)));
      (new NumberSetting<Float>(Notification.$("{"), 1.0F, 0.0F, 2.0F)).Rusherhack$152 = NumberSetting.incremental(0.1);
      (new NumberSetting<Float>(BlockReference.$("7"), 1.0F, 0.0F, 2.0F)).Module_7BB173 = NumberSetting.incremental(0.1);
      (new NumberSetting<Float>(Notification.$("y"), 1.0F, 0.0F, 2.0F)).C_0207 = NumberSetting.incremental(0.1);
      String var10029 = BlockReference.$("\u0005\u0001#\u000f#\u000b");
      int var108 = 2 ^ 3;
      var4.ɖ = new BooleanSetting(var10029, true ^ true);
      String var10028 = Notification.$("{");
      int var74 = 3 ^ 3;
      boolean var98 = true;
      Integer var75 = var74;
      int var87 = 3 & 4;
      boolean var109 = true;
      Integer var88 = var87;
      boolean var120 = true;
      var4.Module_D75BB4 = new NumberSetting<>(var10028, var75, var88, 360);
      String var10027 = BlockReference.$("7");
      int var62 = 2 & 5;
      boolean var89 = true;
      Integer var63 = var62;
      int var76 = 2 & 5;
      boolean var99 = true;
      Integer var77 = var76;
      boolean var110 = true;
      var4.Š = new NumberSetting<>(var10027, var63, var77, 360);
      String var10026 = Notification.$("y");
      int var52 = 3 >> 2;
      boolean var78 = true;
      Integer var53 = var52;
      int var64 = 5 >> 3;
      boolean var90 = true;
      Integer var65 = var64;
      boolean var100 = true;
      var4.Ђ = new NumberSetting<>(var10026, var53, var65, 360);
      String var10025 = BlockReference.$("\u0018\b1\u001d2\u001a");
      int var66 = 4 ^ 5;
      var4.ShortListHudElementImpl2 = new BooleanSetting(var10025, true ^ true);
      String var10024 = Notification.$("t0J4F\u001dB,J6D");
      int var35 = 2 & 5;
      boolean var54 = true;
      var4.Rusherhack$80 = new BooleanSetting(var10024, Boolean.valueOf((var35 != 0)));
      (new NumberSetting<Float>(BlockReference.$("6"), 0.0F, -3.0F, 3.0F)).Rusherhack$107 = NumberSetting.incremental(0.1);
      (new NumberSetting<Float>(Notification.$("z"), 0.0F, -3.0F, 3.0F)).AbstractCommand$4 = NumberSetting.incremental(0.1);
      (new NumberSetting<Float>(BlockReference.$("4"), 0.0F, -3.0F, 3.0F)).Ř = NumberSetting.incremental(0.1);
      int var36 = 3 >> 1;
      var4.C_04CC = new org.rusherhack.client.impl.render.GlobalsImpl13((3 >> 1 != 0));
      Ŗ = var4;
      int var10021 = 1;
      Setting[] var10019 = new Setting[2];
      var10021 = true;
      var10021 = 2 & 5;
      int var10023 = 1;
      var10019[var10021] = var4.ɪ;
      var10023 = 3 >> 1;
      var10019[3 >> 1] = var4.C_028F;
      Setting.addSubSettings(var10019);
      int var10022 = 1;
      Setting[] var10020 = new Setting[2];
      var10022 = true;
      var10022 = 3 >> 2;
      boolean var29 = true;
      var10020[var10022] = var4.C_04D1;
      int var30 = 4 ^ 5;
      var10020[4 ^ 5] = var4.Ļ;
      Setting.addSubSettings(var10020);
      int var25 = 1;
      Setting[] var20 = new Setting[4];
      var25 = true;
      var25 = 3 >> 2;
      boolean var37 = true;
      var20[var25] = var4.Ǎ;
      int var38 = 3 & 5;
      var20[3 & 5] = var4.PopupWindow$5;
      boolean var39 = true;
      var20[2] = var4.RusherhackImpl10;
      boolean var40 = true;
      var20[3] = var4.EventCancellableImpl19;
      Setting.addSubSettings(var20);
      boolean var31 = true;
      Setting[] var23 = new Setting[3];
      boolean var32 = true;
      int var33 = 5 >> 3;
      boolean var45 = true;
      var23[var33] = var4.ș;
      int var46 = 3 >> 1;
      var23[3 >> 1] = var4.Ȍ;
      boolean var47 = true;
      var23[2] = var4.RusherhackImpl35;
      Setting.addSubSettings(var23);
      boolean var41 = true;
      Setting[] var28 = new Setting[3];
      boolean var42 = true;
      int var43 = 3 ^ 3;
      boolean var55 = true;
      var28[var43] = var4.Ċ;
      int var56 = 4 ^ 5;
      var28[4 ^ 5] = var4.Module_271E7A;
      boolean var57 = true;
      var28[2] = var4.Ƌ;
      Setting.addSubSettings(var28);
      boolean var48 = true;
      Setting[] var34 = new Setting[3];
      boolean var49 = true;
      int var50 = 2 & 5;
      boolean var67 = true;
      var34[var50] = var4.ϩ;
      int var68 = 2 ^ 3;
      var34[2 ^ 3] = var4.Ƃ;
      boolean var69 = true;
      var34[2] = var4.Rusherhack$134;
      Setting.addSubSettings(var34);
      boolean var58 = true;
      Setting[] var44 = new Setting[4];
      boolean var59 = true;
      int var60 = 5 >> 3;
      boolean var79 = true;
      var44[var60] = var4.ŕ;
      int var80 = 3 >> 1;
      var44[3 >> 1] = var4.ListHudElementImpl4;
      boolean var81 = true;
      var44[2] = var4.C_0584;
      boolean var82 = true;
      var44[3] = var4.Қ;
      Setting.addSubSettings(var44);
      boolean var70 = true;
      Setting[] var51 = new Setting[3];
      boolean var71 = true;
      int var72 = 3 >> 2;
      boolean var91 = true;
      var51[var72] = var4.TextHudElementImpl17;
      int var92 = 2 ^ 3;
      var51[2 ^ 3] = var4.ɖ;
      boolean var93 = true;
      var51[2] = var4.ShortListHudElementImpl2;
      Setting.addSubSettings(var51);
      boolean var83 = true;
      Setting[] var61 = new Setting[3];
      boolean var84 = true;
      int var85 = 5 >> 3;
      boolean var101 = true;
      var61[var85] = var4.Rusherhack$152;
      int var102 = 3 >> 1;
      var61[3 >> 1] = var4.Module_7BB173;
      boolean var103 = true;
      var61[2] = var4.C_0207;
      Setting.addSubSettings(var61);
      boolean var94 = true;
      Setting[] var73 = new Setting[3];
      boolean var95 = true;
      int var96 = 3 ^ 3;
      boolean var111 = true;
      var73[var96] = var4.Module_D75BB4;
      int var112 = 2 ^ 3;
      var73[2 ^ 3] = var4.Š;
      boolean var113 = true;
      var73[2] = var4.Ђ;
      Setting.addSubSettings(var73);
      boolean var104 = true;
      Setting[] var86 = new Setting[4];
      boolean var105 = true;
      int var106 = 3 >> 2;
      boolean var121 = true;
      var86[var106] = var4.Rusherhack$80;
      int var122 = 3 & 5;
      var86[3 & 5] = var4.Rusherhack$107;
      boolean var123 = true;
      var86[2] = var4.AbstractCommand$4;
      boolean var124 = true;
      var86[3] = var4.Ř;
      Setting.addSubSettings(var86);
      boolean var114 = true;
      Setting[] var97 = new Setting[7];
      boolean var115 = true;
      int var116 = 3 >> 2;
      boolean var126 = true;
      var97[var116] = var4.PopupWindow$3;
      int var127 = 4 ^ 5;
      var97[4 ^ 5] = var4.Υ;
      boolean var128 = true;
      var97[2] = var4.ç;
      boolean var129 = true;
      var97[3] = var4.TextHudElementImpl14;
      boolean var130 = true;
      var97[4] = var4.TextComponent$2;
      boolean var131 = true;
      var97[5] = var4.ListItemContent$4;
      boolean var132 = true;
      var97[6] = var4.Δ;
      Module.registerSettings(var97);
      int var11 = class_3532.method_28139((int)RenderSystem.getDevice(), GpuDevice.getUniformOffsetAlignment());
      GpuDevice var107 = RenderSystem.getDevice();
      Supplier var117 = () -> BlockReference.$("<\u001fN\u0001\u00072\u0019\u001a\u00013\u000b;N\u001b\u00070\u0006#\u00079\tw;\u0015!");
      boolean var136 = true;
      long var9 = var11;
      int var10 = 136;
      var107.G = GpuDevice.createBuffer(var117, var10, var9);
      if (Setting.ԉ()) {
         Ͱ.RusherhackImpl42("kDaj1b");
      }
   }

   @Subscribe(stage = Stage.ALL)
   private void Rusherhack$118(EventCancellableImpl param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/Ͱ.Շ ()Ljava/lang/String;
      // 003: astore 4
      // 005: aload 0
      // 006: aload 1
      // 007: astore 0
      // 008: astore 1
      // 009: getstatic org/rusherhack/client/impl/Rusherhack$113.Ъ [I
      // 00c: aload 0
      // 00d: invokestatic org/rusherhack/client/impl/events/game/render/EventCancellableImpl.getStage ()Lorg/rusherhack/core/event/stage/Stage;
      // 010: invokestatic org/rusherhack/core/event/stage/Stage.ordinal ()I
      // 013: iaload
      // 014: lookupswitch 989 2 1 28 2 888
      // 030: aload 1
      // 031: goto 03b
      // 034: checkcast java/lang/Throwable
      // 037: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 03a: athrow
      // 03b: bipush 0
      // 03c: ifne 389
      // 03f: checkcast org/rusherhack/client/impl/Module_B1E7B6
      // 042: getfield org/rusherhack/client/impl/Module_B1E7B6.PopupWindow$3 Lorg/rusherhack/core/setting/BooleanSetting;
      // 045: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 048: checkcast java/lang/Boolean
      // 04b: invokestatic java/lang/Boolean.booleanValue ()Z
      // 04e: aload 4
      // 050: ifnull 19c
      // 053: goto 05d
      // 056: checkcast java/lang/Throwable
      // 059: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 05c: athrow
      // 05d: ifeq 18c
      // 060: goto 06a
      // 063: checkcast java/lang/Throwable
      // 066: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 069: athrow
      // 06a: aload 1
      // 06b: dup
      // 06c: checkcast org/rusherhack/client/impl/Module_B1E7B6
      // 06f: getfield org/rusherhack/client/impl/Module_B1E7B6.C_04CC Lorg/rusherhack/client/impl/render/Rusherhack$41;
      // 072: swap
      // 073: checkcast org/rusherhack/client/impl/Module_B1E7B6
      // 076: getfield org/rusherhack/client/impl/Module_B1E7B6.RusherhackImpl10 Lorg/rusherhack/core/setting/BooleanSetting;
      // 079: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 07c: checkcast java/lang/Boolean
      // 07f: invokestatic java/lang/Boolean.booleanValue ()Z
      // 082: aload 1
      // 083: checkcast org/rusherhack/client/impl/Module_B1E7B6
      // 086: getfield org/rusherhack/client/impl/Module_B1E7B6.C_028F Lorg/rusherhack/core/setting/NumberSetting;
      // 089: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 08c: checkcast java/lang/Integer
      // 08f: invokestatic java/lang/Integer.intValue ()I
      // 092: i2f
      // 093: ldc_w 255.0
      // 096: fdiv
      // 097: aload 1
      // 098: checkcast org/rusherhack/client/impl/Module_B1E7B6
      // 09b: getfield org/rusherhack/client/impl/Module_B1E7B6.ɪ Lorg/rusherhack/core/setting/EnumSetting;
      // 09e: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0a1: checkcast org/rusherhack/client/impl/C_0401
      // 0a4: invokestatic org/rusherhack/client/impl/C_0401.ordinal ()I
      // 0a7: aload 1
      // 0a8: checkcast org/rusherhack/client/impl/Module_B1E7B6
      // 0ab: getfield org/rusherhack/client/impl/Module_B1E7B6.EventCancellableImpl19 Lorg/rusherhack/core/setting/BooleanSetting;
      // 0ae: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0b1: checkcast java/lang/Boolean
      // 0b4: invokestatic java/lang/Boolean.booleanValue ()Z
      // 0b7: aload 1
      // 0b8: checkcast org/rusherhack/client/impl/Module_B1E7B6
      // 0bb: getfield org/rusherhack/client/impl/Module_B1E7B6.C_04D1 Lorg/rusherhack/core/setting/NumberSetting;
      // 0be: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0c1: checkcast java/lang/Integer
      // 0c4: invokestatic java/lang/Integer.intValue ()I
      // 0c7: aload 1
      // 0c8: checkcast org/rusherhack/client/impl/Module_B1E7B6
      // 0cb: getfield org/rusherhack/client/impl/Module_B1E7B6.Ļ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0ce: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0d1: checkcast java/lang/Boolean
      // 0d4: invokestatic java/lang/Boolean.booleanValue ()Z
      // 0d7: aload 1
      // 0d8: checkcast org/rusherhack/client/impl/Module_B1E7B6
      // 0db: getfield org/rusherhack/client/impl/Module_B1E7B6.Ǎ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 0de: invokestatic org/rusherhack/client/api/setting/ColorSetting.isRainbow ()Z
      // 0e1: aload 4
      // 0e3: ifnull 13a
      // 0e6: goto 0f0
      // 0e9: checkcast java/lang/Throwable
      // 0ec: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ef: athrow
      // 0f0: ifeq 139
      // 0f3: goto 0fd
      // 0f6: checkcast java/lang/Throwable
      // 0f9: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0fc: athrow
      // 0fd: aload 1
      // 0fe: checkcast org/rusherhack/client/impl/Module_B1E7B6
      // 101: getfield org/rusherhack/client/impl/Module_B1E7B6.PopupWindow$5 Lorg/rusherhack/core/setting/BooleanSetting;
      // 104: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 107: checkcast java/lang/Boolean
      // 10a: invokestatic java/lang/Boolean.booleanValue ()Z
      // 10d: aload 4
      // 10f: ifnull 13a
      // 112: goto 11c
      // 115: checkcast java/lang/Throwable
      // 118: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 11b: athrow
      // 11c: ifeq 139
      // 11f: goto 129
      // 122: checkcast java/lang/Throwable
      // 125: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 128: athrow
      // 129: bipush 5
      // 12a: bipush 2
      // 12b: ishr
      // 12c: dup
      // 12d: dup
      // 12e: pop2
      // 12f: goto 13d
      // 132: checkcast java/lang/Throwable
      // 135: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 138: athrow
      // 139: bipush 0
      // 13a: bipush 1
      // 13b: dup
      // 13c: pop2
      // 13d: getstatic org/rusherhack/client/impl/Ŧ.ü Lorg/rusherhack/client/impl/Ŧ;
      // 140: checkcast org/rusherhack/client/impl/Ŧ
      // 143: getfield org/rusherhack/client/impl/Ŧ.C_0584 Lorg/rusherhack/core/setting/NumberSetting;
      // 146: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 149: checkcast java/lang/Integer
      // 14c: invokestatic java/lang/Integer.intValue ()I
      // 14f: i2f
      // 150: ldc_w 100.0
      // 153: fdiv
      // 154: invokestatic java/lang/System.currentTimeMillis ()J
      // 157: getstatic org/rusherhack/client/C_045F.ListView$3 J
      // 15a: lsub
      // 15b: l2f
      // 15c: ldc_w 1000.0
      // 15f: fdiv
      // 160: invokestatic org/rusherhack/client/impl/render/Rusherhack$41.Rusherhack$43 (ZFIZIZZFF)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 163: aload 0
      // 164: aload 1
      // 165: checkcast org/rusherhack/client/impl/Module_B1E7B6
      // 168: getfield org/rusherhack/client/impl/Module_B1E7B6.C_04CC Lorg/rusherhack/client/impl/render/Rusherhack$41;
      // 16b: aload 1
      // 16c: dup_x1
      // 16d: checkcast org/rusherhack/client/impl/Module_B1E7B6
      // 170: getfield org/rusherhack/client/impl/Module_B1E7B6.Ǎ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 173: invokestatic org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 176: invokestatic java/awt/Color.getRGB ()I
      // 179: invokestatic org/rusherhack/client/impl/render/Rusherhack$41.Rusherhack$103 (I)V
      // 17c: checkcast org/rusherhack/client/impl/Module_B1E7B6
      // 17f: getfield org/rusherhack/client/impl/Module_B1E7B6.C_04CC Lorg/rusherhack/client/impl/render/Rusherhack$41;
      // 182: invokestatic org/rusherhack/client/impl/render/Rusherhack$41.Ķ ()Lorg/rusherhack/client/impl/render/RenderImpl8;
      // 185: checkcast net/minecraft/class_11659
      // 188: invokestatic org/rusherhack/client/impl/events/game/render/EventCancellableImpl.Rusherhack$37 (Lnet/minecraft/class_11659;)V
      // 18b: pop
      // 18c: aload 1
      // 18d: checkcast org/rusherhack/client/impl/Module_B1E7B6
      // 190: getfield org/rusherhack/client/impl/Module_B1E7B6.TextComponent$2 Lorg/rusherhack/core/setting/BooleanSetting;
      // 193: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 196: checkcast java/lang/Boolean
      // 199: invokestatic java/lang/Boolean.booleanValue ()Z
      // 19c: aload 4
      // 19e: ifnull 318
      // 1a1: ifne 308
      // 1a4: goto 1ae
      // 1a7: checkcast java/lang/Throwable
      // 1aa: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1ad: athrow
      // 1ae: aload 1
      // 1af: getstatic com/mojang/blaze3d/systems/RenderSystem.shaderLightDirections Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 1b2: astore 12
      // 1b4: checkcast org/rusherhack/client/impl/Module_B1E7B6
      // 1b7: aload 12
      // 1b9: putfield org/rusherhack/client/impl/Module_B1E7B6.Х Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 1bc: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1bf: checkcast net/minecraft/class_310
      // 1c2: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1c5: invokestatic net/minecraft/class_746.method_36455 ()F
      // 1c8: f2d
      // 1c9: invokestatic java/lang/Math.toRadians (D)D
      // 1cc: d2f
      // 1cd: fstore 0
      // 1ce: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1d1: checkcast net/minecraft/class_310
      // 1d4: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1d7: invokestatic net/minecraft/class_746.method_36454 ()F
      // 1da: f2d
      // 1db: invokestatic java/lang/Math.toRadians (D)D
      // 1de: d2f
      // 1df: fstore 5
      // 1e1: new org/joml/Vector3f
      // 1e4: dup
      // 1e5: fload 5
      // 1e7: f2d
      // 1e8: invokestatic net/minecraft/class_3532.method_15374 (D)F
      // 1eb: fneg
      // 1ec: fload 0
      // 1ed: f2d
      // 1ee: invokestatic net/minecraft/class_3532.method_15362 (D)F
      // 1f1: fmul
      // 1f2: fload 0
      // 1f3: f2d
      // 1f4: invokestatic net/minecraft/class_3532.method_15374 (D)F
      // 1f7: fneg
      // 1f8: fload 5
      // 1fa: f2d
      // 1fb: invokestatic net/minecraft/class_3532.method_15362 (D)F
      // 1fe: fload 0
      // 1ff: f2d
      // 200: invokestatic net/minecraft/class_3532.method_15362 (D)F
      // 203: fmul
      // 204: invokespecial org/joml/Vector3f.<init> (FFF)V
      // 207: invokestatic org/joml/Vector3f.normalize ()Lorg/joml/Vector3f;
      // 20a: astore 0
      // 20b: new org/joml/Vector3f
      // 20e: dup
      // 20f: aload 0
      // 210: invokespecial org/joml/Vector3f.<init> (Lorg/joml/Vector3fc;)V
      // 213: fconst_1
      // 214: fconst_0
      // 215: dup_x1
      // 216: invokestatic org/joml/Vector3f.cross (FFF)Lorg/joml/Vector3f;
      // 219: invokestatic org/joml/Vector3f.normalize ()Lorg/joml/Vector3f;
      // 21c: ldc_w 10000.0
      // 21f: invokestatic org/joml/Vector3f.mul (F)Lorg/joml/Vector3f;
      // 222: astore 5
      // 224: new org/joml/Vector3f
      // 227: dup
      // 228: aload 5
      // 22a: invokespecial org/joml/Vector3f.<init> (Lorg/joml/Vector3fc;)V
      // 22d: aload 0
      // 22e: checkcast org/joml/Vector3fc
      // 231: invokestatic org/joml/Vector3f.cross (Lorg/joml/Vector3fc;)Lorg/joml/Vector3f;
      // 234: invokestatic org/joml/Vector3f.normalize ()Lorg/joml/Vector3f;
      // 237: ldc_w 10000.0
      // 23a: invokestatic org/joml/Vector3f.mul (F)Lorg/joml/Vector3f;
      // 23d: astore 0
      // 23e: invokestatic org/lwjgl/system/MemoryStack.stackPush ()Lorg/lwjgl/system/MemoryStack;
      // 241: astore 6
      // 243: aload 6
      // 245: getstatic net/minecraft/class_308.field_60022 I
      // 248: istore 13
      // 24a: checkcast org/lwjgl/system/MemoryStack
      // 24d: iload 13
      // 24f: invokestatic com/mojang/blaze3d/buffers/Std140Builder.onStack (Lorg/lwjgl/system/MemoryStack;I)Lcom/mojang/blaze3d/buffers/Std140Builder;
      // 252: aload 5
      // 254: checkcast org/joml/Vector3fc
      // 257: invokestatic com/mojang/blaze3d/buffers/Std140Builder.putVec3 (Lorg/joml/Vector3fc;)Lcom/mojang/blaze3d/buffers/Std140Builder;
      // 25a: aload 0
      // 25b: checkcast org/joml/Vector3fc
      // 25e: invokestatic com/mojang/blaze3d/buffers/Std140Builder.putVec3 (Lorg/joml/Vector3fc;)Lcom/mojang/blaze3d/buffers/Std140Builder;
      // 261: invokestatic com/mojang/blaze3d/buffers/Std140Builder.get ()Ljava/nio/ByteBuffer;
      // 264: astore 7
      // 266: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 269: invokestatic com/mojang/blaze3d/systems/GpuDevice.createCommandEncoder ()Lcom/mojang/blaze3d/systems/CommandEncoder;
      // 26c: aload 1
      // 26d: checkcast org/rusherhack/client/impl/Module_B1E7B6
      // 270: getfield org/rusherhack/client/impl/Module_B1E7B6.G Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 273: invokestatic com/mojang/blaze3d/buffers/GpuBuffer.slice ()Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 276: aload 7
      // 278: astore 14
      // 27a: checkcast com/mojang/blaze3d/buffers/GpuBufferSlice
      // 27d: aload 14
      // 27f: checkcast java/nio/ByteBuffer
      // 282: invokestatic com/mojang/blaze3d/systems/CommandEncoder.writeToBuffer (Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Ljava/nio/ByteBuffer;)V
      // 285: aload 6
      // 287: aload 4
      // 289: ifnull 291
      // 28c: ifnull 2f8
      // 28f: aload 6
      // 291: invokestatic org/lwjgl/system/MemoryStack.close ()V
      // 294: goto 2f8
      // 297: astore 7
      // 299: aload 6
      // 29b: aload 4
      // 29d: ifnull 2af
      // 2a0: ifnull 2c3
      // 2a3: goto 2ad
      // 2a6: checkcast java/lang/Throwable
      // 2a9: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2ac: athrow
      // 2ad: aload 6
      // 2af: invokestatic org/lwjgl/system/MemoryStack.close ()V
      // 2b2: aload 7
      // 2b4: aload 4
      // 2b6: ifnonnull 2c5
      // 2b9: astore 0
      // 2ba: aload 7
      // 2bc: aload 0
      // 2bd: checkcast java/lang/Throwable
      // 2c0: invokestatic java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 2c3: aload 7
      // 2c5: athrow
      // 2c6: astore 6
      // 2c8: aload 1
      // 2c9: invokestatic org/rusherhack/client/api/feature/module/Module.getLogger ()Lorg/rusherhack/core/logging/ILogger;
      // 2cc: ldc_w "\u001eB1O=GxW7\u0003-S<B,FxO1D0W1M?\u0003:V>E=Q"
      // 2cf: checkcast java/lang/String
      // 2d2: invokestatic org/rusherhack/core/notification/type/Notification.$ (Ljava/lang/String;)Ljava/lang/String;
      // 2d5: bipush 3
      // 2d6: bipush 5
      // 2d7: iand
      // 2d8: dup
      // 2d9: dup
      // 2da: pop2
      // 2db: anewarray 712
      // 2de: bipush 1
      // 2df: dup
      // 2e0: pop2
      // 2e1: dup
      // 2e2: bipush 3
      // 2e3: bipush 2
      // 2e4: ishr
      // 2e5: bipush 1
      // 2e6: dup
      // 2e7: pop2
      // 2e8: aload 6
      // 2ea: aastore
      // 2eb: astore 15
      // 2ed: checkcast java/lang/String
      // 2f0: aload 15
      // 2f2: checkcast [Ljava/lang/Object;
      // 2f5: invokestatic org/rusherhack/core/logging/ILog.error (Ljava/lang/String;[Ljava/lang/Object;)V
      // 2f8: aload 1
      // 2f9: checkcast org/rusherhack/client/impl/Module_B1E7B6
      // 2fc: getfield org/rusherhack/client/impl/Module_B1E7B6.G Lcom/mojang/blaze3d/buffers/GpuBuffer;
      // 2ff: invokestatic com/mojang/blaze3d/buffers/GpuBuffer.slice ()Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 302: checkcast com/mojang/blaze3d/buffers/GpuBufferSlice
      // 305: invokestatic com/mojang/blaze3d/systems/RenderSystem.setShaderLights (Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V
      // 308: aload 1
      // 309: checkcast org/rusherhack/client/impl/Module_B1E7B6
      // 30c: getfield org/rusherhack/client/impl/Module_B1E7B6.TextHudElementImpl14 Lorg/rusherhack/core/setting/BooleanSetting;
      // 30f: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 312: checkcast java/lang/Boolean
      // 315: invokestatic java/lang/Boolean.booleanValue ()Z
      // 318: ifne 3f1
      // 31b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 31e: checkcast net/minecraft/class_310
      // 321: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 324: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 327: checkcast net/minecraft/class_310
      // 32a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 32d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 330: checkcast net/minecraft/class_310
      // 333: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 336: invokestatic net/minecraft/class_746.method_36455 ()F
      // 339: dup_x1
      // 33a: fstore 16
      // 33c: checkcast net/minecraft/class_746
      // 33f: fload 16
      // 341: putfield net/minecraft/class_746.field_3916 F
      // 344: fstore 17
      // 346: checkcast net/minecraft/class_746
      // 349: fload 17
      // 34b: putfield net/minecraft/class_746.field_3914 F
      // 34e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 351: checkcast net/minecraft/class_310
      // 354: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 357: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 35a: checkcast net/minecraft/class_310
      // 35d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 360: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 363: checkcast net/minecraft/class_310
      // 366: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 369: invokestatic net/minecraft/class_746.method_36454 ()F
      // 36c: dup_x1
      // 36d: fstore 18
      // 36f: checkcast net/minecraft/class_746
      // 372: fload 18
      // 374: putfield net/minecraft/class_746.field_3932 F
      // 377: fstore 19
      // 379: checkcast net/minecraft/class_746
      // 37c: fload 19
      // 37e: putfield net/minecraft/class_746.field_3931 F
      // 381: return
      // 382: checkcast java/lang/Throwable
      // 385: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 388: athrow
      // 389: goto 03b
      // 38c: aload 1
      // 38d: checkcast org/rusherhack/client/impl/Module_B1E7B6
      // 390: getfield org/rusherhack/client/impl/Module_B1E7B6.TextComponent$2 Lorg/rusherhack/core/setting/BooleanSetting;
      // 393: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 396: checkcast java/lang/Boolean
      // 399: invokestatic java/lang/Boolean.booleanValue ()Z
      // 39c: aload 4
      // 39e: ifnull 3e4
      // 3a1: ifne 3c5
      // 3a4: goto 3ae
      // 3a7: checkcast java/lang/Throwable
      // 3aa: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3ad: athrow
      // 3ae: aload 1
      // 3af: checkcast org/rusherhack/client/impl/Module_B1E7B6
      // 3b2: getfield org/rusherhack/client/impl/Module_B1E7B6.Х Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 3b5: checkcast com/mojang/blaze3d/buffers/GpuBufferSlice
      // 3b8: invokestatic com/mojang/blaze3d/systems/RenderSystem.setShaderLights (Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V
      // 3bb: goto 3c5
      // 3be: checkcast java/lang/Throwable
      // 3c1: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3c4: athrow
      // 3c5: aload 1
      // 3c6: aload 4
      // 3c8: ifnull 3e8
      // 3cb: checkcast org/rusherhack/client/impl/Module_B1E7B6
      // 3ce: getfield org/rusherhack/client/impl/Module_B1E7B6.PopupWindow$3 Lorg/rusherhack/core/setting/BooleanSetting;
      // 3d1: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3d4: checkcast java/lang/Boolean
      // 3d7: invokestatic java/lang/Boolean.booleanValue ()Z
      // 3da: goto 3e4
      // 3dd: checkcast java/lang/Throwable
      // 3e0: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3e3: athrow
      // 3e4: ifeq 3f1
      // 3e7: aload 1
      // 3e8: checkcast org/rusherhack/client/impl/Module_B1E7B6
      // 3eb: getfield org/rusherhack/client/impl/Module_B1E7B6.C_04CC Lorg/rusherhack/client/impl/render/Rusherhack$41;
      // 3ee: invokestatic org/rusherhack/client/impl/render/Rusherhack$41.Ѳ ()V
      // 3f1: return
      // try (241 -> 267): 274 java/lang/Throwable
      // try (283 -> 285): 288 java/lang/Throwable
      // try (239 -> 274): 295 java/lang/Throwable
      // try (274 -> 295): 295 java/lang/Throwable
   }

   private static Throwable a(Throwable var0) {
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
