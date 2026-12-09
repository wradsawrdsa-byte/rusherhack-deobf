package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.class_1268;
import net.minecraft.class_151;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2404;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_4587;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.rusherhack.client.B;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.entity.IMixinEntity;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.system.IRotationManager;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.api.utils.objects.PlayerInput$Builder;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.StringUtils;
import org.rusherhack.core.utils.Timer;

public final class Module_5F6448 extends ToggleableModule {
   private final Timer ȫ;
   private class_2338 Rusherhack$41;
   private final NumberSetting<Integer> Å;
   private final NumberSetting<Integer> Rusherhack$54;
   private final BooleanSetting AbstractCommand$5;
   private final NumberSetting<Float> Η;
   private List<class_2338> ϑ;
   private final BooleanSetting Rusherhack$96;
   private final NumberSetting<Integer> C_04A8;
   private final BooleanSetting ӝ;
   private final NumberSetting<Integer> C_0234;
   private EnumSetting<C_00ED> c;
   private class_2338 Rusherhack$57;
   private final BooleanSetting À;
   private final Timer oeaCommand;
   private class_2338 Α;
   private static final Map f = new HashMap(13);

   private List<class_2338> Х() {
      Module_5F6448 var4 = this;
      ArrayList var12 = new ArrayList();
      int var10000 = 360;
      boolean var10002 = true;
      int var5 = (Integer)Setting.getValue() / Integer.intValue();
      float var18 = Math.round(class_746.method_36454() / var5) * var5;
      Ɛ.C_02B0();
      IMixinEntity.invokeCalculateViewVector(0.0F, var18);
      Float var10007 = (Float)Setting.getValue();
      class_243 var13 = class_243.method_1021(Float.floatValue());
      Integer var10009 = (Integer)Setting.getValue();
      int[] var7 = C_0217(Integer.intValue());
      Integer var3 = var10009;
      class_2338 var8 = class_746.method_24515();
      class_746.method_23318();
      double var28;
      int var10012 = (var28 = Math.abs(Globals.mc.field_1724 - Math.floor(class_746.method_23318())) - 0.2) == 0.0 ? 0 : (var28 < 0.0 ? -1 : 1);
      if (var3 != null) {
         if (var10012 > 0) {
            var8 = class_2338.method_10084();
         }

         int var10013 = 5 >> 3;
         boolean var10015 = true;
         var10012 = -var7[var10013];
      }

      int var9 = var10012;

      label110:
      while (true) {
         int var10016 = 3 & 5;
         NumberSetting var21 = var7[3 & 5];

         while (var10012 <= var21) {
            var10012 = 3 ^ 3;
            boolean var10014 = true;
            int var10 = var10012;

            while (true) {
               var21 = var4.C_0234;
               if ((Integer)Setting.getValue() >= Integer.intValue()) {
                  var9++;
                  continue label110;
               }

               int var23 = 5 >> 3;
               boolean var10017 = true;
               float var22 = (float)(-var7[var23]);
               var23 = -var7[var23];
               if (var3 == null) {
                  break;
               }

               int var11 = var23;

               while (true) {
                  var10016 = 5 >> 2;
                  int var10018 = 5 >> 2;
                  if (!(var22 <= var7[var10016])) {
                     var10++;
                     break;
                  }

                  if (var3 == null) {
                     break;
                  }

                  float var15;
                  var22 = var15 = 1.0F;

                  while (true) {
                     if (!((Float)Setting.getValue() <= Float.floatValue())) {
                        Integer var26 = (Integer)Setting.getValue();
                        var10018 = Integer.intValue();
                        break;
                     }

                     class_243 var6 = B.Ƀ(var18, var15);
                     class_2338 var14 = class_2338.method_10069((int)var6.field_1352 + var9, (int)var6.field_1351 + var10, (int)var6.field_1350 + var11);
                     var10018 = Module_0CA42A(var14);
                     if (var3 == null) {
                        break;
                     }

                     if (var3 != null && var10018 != 0) {
                        List.add(var14);
                     }

                     var15++;
                  }

                  if (var3 != null) {
                     boolean var10021 = true;
                     if (var10018 > 4) {
                        class_746.method_73189();
                        class_243 var16 = class_243.method_1031(var9, var10, var11);
                        class_243 var19 = class_243.method_1019(var13);
                        if (var3 == null) {
                           continue;
                        }

                        class_3965 var17 = org.rusherhack.client.GlobalsImpl11.C_03B6(
                           new class_3959(var16, var19, class_3960.field_17559, class_242.field_1348, Globals.mc.field_1724)
                        );
                        if (class_3965.method_17783() == class_240.field_1332) {
                           boolean var10024 = Module_0CA42A(class_3965.method_17777());
                           if (var3 == null) {
                              continue;
                           }

                           if (var10024) {
                              List.add(class_3965.method_17777());
                           }
                        }
                     }

                     var11++;
                  }
               }
            }
         }

         List.stream();
         Stream.distinct();
         return Stream.collect(Collectors.toList());
      }
   }

   private boolean Module_0CA42A(class_2338 var1) {
      String[] var4 = Ɛ.C_02B0();
      class_2680 var13 = class_638.method_8320(var1);
      class_2248 var6 = class_2680.method_26204();
      boolean var10003 = class_2680.method_26215();
      if (var4 != null) {
         if (!var10003) {
            var10003 = var6 instanceof class_2404;
            if (var4 == null) {
               return var10003;
            }

            label45:
            if (!var10003) {
               class_2338 var11 = var1;
               class_2680.method_26218(Globals.mc.field_1687, var11);
               class_2680 var10005 = class_265.method_1110();
               if (var4 != null) {
                  if (var10005 != false) {
                     break label45;
                  }

                  var10005 = var13;
                  class_2338 var12 = var1;
                  float var16;
                  int var10006 = (var16 = class_2680.method_26214(Globals.mc.field_1687, var12) - -1.0F) == 0.0F ? 0 : (var16 < 0.0F ? -1 : 1);
               }

               if (var4 != null) {
                  if (var10005 > 0) {
                     int var15 = 5 >> 2;
                     return (5 >> 2 != 0);
                  }

                  var10005 = false;
                  boolean var10007 = true;
               }

               return (boolean)var10005;
            }
         }

         var10003 = false;
         boolean var14 = true;
      }

      return var10003;
   }

   public static int[] C_0217(int var0) {
      int var4 = var0;
      Ɛ.C_02B0();
      int var10004 = 1;
      var0 = var4 / 2;
      boolean var10003 = true;
      int var10000;
      if (var4 % 2 == 0) {
         var10000 = 3 & 5;
         int var10002 = 3 & 5;
      } else {
         var10000 = 0;
         boolean var8 = true;
      }

      int var5 = var10000;
      int var9 = 1;
      int[] var7 = new int[2];
      var9 = true;
      var9 = 3 >> 2;
      var10004 = true;
      if (var5 != 0) {
         var10004 = 4 ^ 5;
         int var10006 = 4 ^ 5;
      } else {
         var10004 = 0;
         boolean var15 = true;
      }

      var7[var9] = var0 - var10004;
      var10004 = 3 & 5;
      var7[3 & 5] = var0;
      return var7;
   }

   public Module_5F6448() {
      String[] var10000 = Ɛ.C_02B0();
      super(StringUtils.$("%$\u0010>0$\n?\u0001="), org.rusherhack.client.impl.RusherhackImpl38.U("^SkIrGkO|GsJf\u0006kSqHzJl\u0006kNmIjAw\u0006}JpEtU"), ModuleCategory.WORLD);
      EnumSetting var8 = new EnumSetting<>(StringUtils.$(")>\u00004"), C_00ED.NORMAL);
      this.c = var8;
      String var10014 = org.rusherhack.client.impl.RusherhackImpl38.U("WCvAwR");
      int var10017 = 1;
      Integer var10015 = 2;
      int var10018 = 2 ^ 3;
      Integer var10016 = 2 ^ 3;
      boolean var10019 = true;
      this.C_0234 = new NumberSetting<>(var10014, var10015, var10016, 5);
      String var10013 = StringUtils.$("\u0006\r5\u00109");
      int var38 = 3 >> 1;
      Integer var32 = 3 >> 1;
      var10017 = 4 ^ 5;
      var10015 = 4 ^ 5;
      boolean var42 = true;
      this.C_04A8 = new NumberSetting<>(var10013, var32, var10015, 5);
      String var10012 = org.rusherhack.client.impl.RusherhackImpl38.U("^HxJzU");
      boolean var36 = true;
      Integer var30 = 4;
      boolean var39 = true;
      Integer var33 = 4;
      boolean var41 = true;
      this.Å = new NumberSetting<>(var10012, var30, var33, 24);
      this.Η = new NumberSetting<>(StringUtils.$("\u0003\u0005?\u00034"), 4.5F, 1.0F, 4.5F);
      String var10010 = org.rusherhack.client.impl.RusherhackImpl38.U("bzJ~_");
      int var31 = 3 >> 1;
      Integer var10011 = 3 >> 1;
      int var27 = 2 & 5;
      boolean var34 = true;
      Integer var28 = var27;
      boolean var37 = true;
      this.Rusherhack$54 = new NumberSetting<>(var10010, var10011, var28, 20);
      String var10009 = StringUtils.$("\u0006\f8\b4)>\u00128\n6");
      int var29 = 2 ^ 3;
      this.Rusherhack$96 = new BooleanSetting(var10009, true ^ true);
      String var10008 = org.rusherhack.client.impl.RusherhackImpl38.U("MIkGkC");
      int var26 = 3 & 5;
      this.AbstractCommand$5 = new BooleanSetting(var10008, true & true);
      String var10007 = StringUtils.$("64\n5\u0001#");
      int var25 = 5 >> 2;
      this.ӝ = new BooleanSetting(var10007, Boolean.valueOf((5 >> 2 != 0)));
      String var10006 = org.rusherhack.client.impl.RusherhackImpl38.U("^SkIHGsM");
      int var23 = 3 >> 2;
      boolean var24 = true;
      this.À = new BooleanSetting(var10006, Boolean.valueOf((var23 != 0)));
      this.ȫ = new Timer();
      this.oeaCommand = new Timer();
      String[] var3 = var10000;
      if (var3 != null) {
         if (org.rusherhack.client.RusherhackImpl49.Ƴ) {
            int var10003 = 5 >> 2;
            Setting[] var10001 = new Setting[5 >> 2];
            int var10 = 1;
            var10 = 3 & 4;
            boolean var10005 = true;
            var10001[var10] = this.c;
            Module.registerSettings(var10001);
         }

         int var12 = 1;
         Setting[] var9 = new Setting[8];
         var12 = true;
         var12 = 3 & 4;
         int var15 = 1;
         var9[var12] = this.C_0234;
         var15 = 5 >> 2;
         var9[5 >> 2] = this.C_04A8;
         boolean var17 = true;
         var9[2] = this.Η;
         var17 = true;
         var9[3] = this.Rusherhack$54;
         var17 = true;
         var9[4] = this.Rusherhack$96;
         var17 = true;
         var9[5] = this.AbstractCommand$5;
         var17 = true;
         var9[6] = this.ӝ;
         var17 = true;
         var9[7] = this.À;
         Module.registerSettings(var9);
      }
   }

   @Override
   public void onDisable() {
      C_00ED var10001 = (C_00ED)Setting.getValue();
      if (C_00ED.equals(C_00ED.BARITONE)) {
         RusherhackImpl9.Rusherhack();
      }
   }

   @Subscribe
   private void C_04EF(EventRender3D var1) {
      String[] var4 = Ɛ.C_02B0();
      Module_5F6448 var6 = this;
      IFeature var10000 = var6;
      if (var4 != null) {
         var10000 = var6.ӝ;
         Boolean var10001 = (Boolean)Setting.getValue();
         if (!Boolean.booleanValue()) {
            return;
         }
      }

      if (var4 == null || ((Module_5F6448)var10000).ϑ != null) {
         label82: {
            EnumSetting var17 = List.isEmpty();
            if (var4 != null) {
               if (var17 != false) {
                  return;
               }

               if (var4 == null) {
                  break label82;
               }

               var17 = var6.c;
               C_00ED var10002 = (C_00ED)Setting.getValue();
               C_00ED.equals(C_00ED.BARITONE);
            }

            if (var17 != false) {
               return;
            }

            EventRender3D.getMatrixStack();
            class_4587.method_22903();
            EventRender3D.getRenderer();
            IRenderer3D.begin(EventRender3D.getMatrixStack());
            EventRender3D.getRenderer();
            IRenderer3D.setLineWidth(2.0F);
         }

         Iterator var5 = List.iterator();

         while (true) {
            if (!Iterator.hasNext()) {
               EventRender3D.getRenderer();
               IRenderer3D.end();
               EventRender3D.getMatrixStack();
               class_4587.method_22909();
               break;
            }

            class_2338 var16 = (class_2338)Iterator.next();
            if (var4 == null) {
               break;
            }

            class_2338 var10012 = class_638.method_22347(var16);
            if (var4 != null) {
               if (var10012 != false) {
                  continue;
               }

               var10012 = var16;
               class_2338.equals(var6.Α);
            }

            Color var18 = var10012 != false ? Color.RED : Color.CYAN;
            boolean var10015 = true;
            int var12 = 50;
            ColorUtils.transparency(var18, var12);
            int var7 = Color.getRGB();
            EventRender3D.getRenderer();
            boolean var10018 = true;
            int var10017 = 3 >> 1;
            int var10019 = 3 >> 1;
            int var13 = var7;
            int var14 = var10017;
            int var15 = var10019;
            IRenderer3D.drawBox(var16, (var15 != 0), (var14 != 0), var13);
         }
      }
   }

   @Subscribe
   private void u(EventInputTick var1) {
      String[] var4 = Ɛ.C_02B0();
      Module_5F6448 var5 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      EnumSetting var10002 = Boolean.booleanValue();
      if (var4 != null) {
         if (var10002 == false) {
            return;
         }

         var10002 = var5.c;
         C_00ED var10003 = (C_00ED)Setting.getValue();
         C_00ED.equals(C_00ED.BARITONE);
      }

      if (var10002 == false) {
         EventInputTick.getInput();
         int var10006 = 2 ^ 3;
         PlayerInput$Builder.forward(true ^ true);
      }
   }

   @Override
   public void onEnable() {
      C_00ED var10001 = (C_00ED)Setting.getValue();
      if (C_00ED.equals(C_00ED.BARITONE)) {
         RusherhackImpl9.C_0247();
      }
   }

   @Subscribe
   private void GlobalsImpl14(EventUpdate var1) {
      String[] var4 = Ɛ.C_02B0();
      Module_5F6448 var25 = this;
      C_00ED var10001 = (C_00ED)Setting.getValue();
      Object var10002 = C_00ED.equals(C_00ED.BARITONE);
      if (var4 != null) {
         if (var10002 != 0) {
            Integer var33 = (Integer)Setting.getValue();
            Integer.intValue();
            RusherhackImpl9.C_0207((Integer)Setting.getValue(), Integer.intValue());
            return;
         }

         var10002 = AutoEat.č;
         AutoEat.Փ();
      }

      label190: {
         if (var4 != null) {
            if (var10002 != 0) {
               break label190;
            }

            var10002 = org.rusherhack.client.impl.Module_9862F5.ʠ;
            org.rusherhack.client.impl.Module_9862F5.RusherhackImpl55();
         }

         if (var4 != null) {
            if (var10002 != 0) {
               break label190;
            }

            var10002 = var25.Rusherhack$96;
            Boolean var10003 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         label179: {
            label180: {
               label161:
               if (var4 != null) {
                  if (var10002 != 0) {
                     var10002 = PlayerUtils.getInput();
                     boolean var29 = PlayerInput.hasHorizontalInput();
                     if (var4 == null) {
                        break label161;
                     }

                     if (!var29) {
                        return;
                     }
                  }

                  var10002 = var25;
                  List var13 = Х();
                  var25.ϑ = var13;
                  if (var4 == null) {
                     break label180;
                  }

                  Integer var10005 = (Integer)Setting.getValue();
                  Timer.ticksPassed(Integer.intValue());
               }

               if (var10002 != 0) {
                  Object var14 = null;
                  var25.Rusherhack$41 = (class_2338)var14;
                  var10002 = var25.ϑ;
                  List.sort(Comparator.comparing(org.rusherhack.client.GlobalsImpl11::Μ));
                  Iterator var23 = List.iterator();

                  label147:
                  while (true) {
                     if (!Iterator.hasNext()) {
                        break;
                     }

                     Object var10006 = Iterator.next();

                     class_2338 var5;
                     while (!org.rusherhack.client.GlobalsImpl11.Ǩ(var5 = (class_2338)var10006)) {
                        var10006 = var25;
                        class_2338 var15 = var5;
                        var25.Rusherhack$41 = var15;
                        if (var4 != null) {
                           break label147;
                        }
                     }
                  }

                  Timer.reset();
                  break label179;
               }

               var10002 = var25;
            }

            label184: {
               if (var4 != null) {
                  if (((Module_5F6448)var10002).Rusherhack$57 == null) {
                     break label184;
                  }

                  var10002 = var25;
               }

               Object var30 = var10002;
               if (var4 != null) {
                  var30 = var10002;
                  var10002 = ((Module_5F6448)var10002).ϑ;
                  if (!List.contains(((Module_5F6448)var30).Rusherhack$57)) {
                     break label184;
                  }

                  var30 = var25;
               }

               class_2338 var16 = ((Module_5F6448)var30).Rusherhack$57;
               ((Module_5F6448)var10002).Rusherhack$41 = var16;
            }

            var10002 = var25;
         }

         class_2338 var17 = var25.Rusherhack$41;
         ((Module_5F6448)var10002).Α = var17;
         var10002 = var25;
         if (var4 != null) {
            label123:
            if (var25.Rusherhack$41 != null) {
               IFeature var32 = class_638.method_22347(var25.Rusherhack$41);
               if (var4 != null) {
                  if (var32 != false) {
                     break label123;
                  }

                  var32 = Ɛ.ResizeableHudElementImpl4;
                  Ɛ.RichTextView$2(var25.Rusherhack$41);
               }

               if (var4 != null) {
                  if (var32 != false) {
                     return;
                  }

                  var32 = var25.AbstractCommand$5;
                  Boolean var10004 = (Boolean)Setting.getValue();
                  Boolean.booleanValue();
               }

               if (var32 != false) {
                  RusherHackAPI.getRotationManager();
                  IRotationManager.updateRotation(var25.Rusherhack$41);
               }

               label187: {
                  RusherHackAPI.getRotationManager();
                  var24 = IRotationManager.getLookRaycast(var25.Rusherhack$41);
                  class_240 var35 = class_3965.method_17783();
                  if (var4 != null) {
                     if (var35 != class_240.field_1333) {
                        break label187;
                     }

                     Setting.getValue();
                  }

                  if (Boolean.booleanValue()) {
                     return;
                  }

                  class_746.method_5735();
                  class_2350 var26 = class_2350.method_10153();
                  class_2350 var19 = var26;
                  class_243 var10010 = org.rusherhack.client.GlobalsImpl11.RusherhackImpl11(var25.Rusherhack$41, var19);
                  int var10013 = 3 & 4;
                  boolean var10015 = true;
                  var24 = new class_3965(var10010, var26, var25.Rusherhack$41, (var10013 != 0));
               }

               class_2350 var20 = class_3965.method_17780();
               class_636.method_2902((class_2338)var24, var20);
               class_746.method_6104(class_1268.field_5808);
               class_2338 var21 = var25.Rusherhack$41;
               var25.Rusherhack$57 = var21;
               Object var22 = null;
               var25.Rusherhack$41 = (class_2338)var22;
               return;
            }

            var10002 = Globals.mc.field_1761;
            class_636.method_2925();
         }

         Object var18 = null;
         ((Module_5F6448)var10002).Rusherhack$41 = (class_2338)var18;
         return;
      }

      class_636.method_2925();
      Object var10;
      Object var36 = var10 = null;
      var25.Α = (class_2338)var10;
      Object var11;
      Object var34 = var11 = var36;
      var25.Rusherhack$57 = (class_2338)var11;
      Object var12 = var34;
      var25.Rusherhack$41 = (class_2338)var12;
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
