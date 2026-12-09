package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.class_1268;
import net.minecraft.class_151;
import net.minecraft.class_1657;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_3965;
import net.minecraft.class_239.class_240;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.IRotationManager;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput;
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

public final class ɑ extends ToggleableModule {
   private final BooleanSetting ȫ;
   private final EnumSetting<ʘ> Ð = new EnumSetting<>(org.rusherhack.client.τ.ˤ("xrQx"), ʘ.ACTIVE);
   private class_3965 ք;
   private final BooleanSetting M;
   private final BooleanSetting ɬ;
   private final NumberSetting<Integer> ў;
   private final BooleanSetting Ҫ;
   private final ColorSetting ϧ;
   private final NumberSetting<Float> Ԡ;
   private final BooleanSetting ǹ;
   private final NumberSetting<Float> ԧ;
   private final NumberSetting<Float> ʅ;
   private final BooleanSetting ѝ;
   private final Timer Ǳ;
   private List<class_2338> ϊ;
   private final BooleanSetting Ȧ;
   private class_2338 ѓ;
   private final NumberSetting<Float> т;
   private final BooleanSetting X;
   private final BooleanSetting Ȭ;
   private final EnumSetting<ε> g;
   private int ӌ;
   private final NumberSetting<Float> þ;
   private static final Map e = new HashMap(13);

   @Subscribe
   public void Ȣ(EventUpdate var1) {
      int[] var4 = org.rusherhack.client.impl.ƭ.ƒ();
      ɑ var29 = this;
      boolean var10002 = true;
      int var11;
      int var12 = var11 = 2 ^ 3;
      Object var28;
      IFeature var10000 = (IFeature)(var28 = InventoryUtils.findItem(class_1802.field_8281, (var12 != 0), (var11 != 0)));
      if (var4 == null) {
         boolean var10003 = true;
         if (var10000 < 36) {
            if (var4 == null) {
               if (Setting.getValue() != ʘ.MACRO) {
                  return;
               }

               NotificationType var38 = NotificationType.ERROR;
               String var13 = org.rusherhack.client.τ.ˤ("lr@=]|Cx\u0015sZ=Z\u007fFtQtTs\u0015t[=Lr@o\u0015uZiW|G<");
               Module.sendNotification(var38, var13);
            }

            ToggleableModule.toggle();
            return;
         }

         var10000 = var29.M;
         Boolean var10001 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      label208:
      if (var4 == null) {
         if (var10000 == false) {
            var10000 = (IFeature)var28;
            if (var4 != null) {
               break label208;
            }

            int var30 = InventoryUtils.getSelectedHotbarSlot();
            boolean var10004 = true;
            if (var28 != var30 + 36) {
               var10000 = (IFeature)var28;
               if (var4 != null) {
                  break label208;
               }

               boolean var35 = true;
               if (var28 != 45) {
                  if (var4 == null) {
                     if (Setting.getValue() != ʘ.MACRO) {
                        return;
                     }

                     NotificationType var36 = NotificationType.ERROR;
                     String var14 = org.rusherhack.client.τ.ˤ("DZh\u0015|Gx\u0015sZi\u0015uZqQt[z\u0015rWn\\y\\|[<");
                     Module.sendNotification(var36, var14);
                  }

                  ToggleableModule.toggle();
                  return;
               }
            }
         }

         var10000 = var29;
         List var15 = Ԝ();
         var29.ϊ = var15;
         ɑ var16 = var29;
         ((ɑ)null).ք = var16;
         org.rusherhack.client.impl.ƭ.ʎ();
      }

      if (var4 == null) {
         if (var10000 != false) {
            return;
         }

         var10000 = Ȳ.ȭ;
         Ȳ.Ͽ();
      }

      if (var4 == null) {
         if (var10000 != false) {
            return;
         }

         var10000 = Ș.č;
         Ș.Փ();
      }

      label213: {
         if (var4 == null) {
            if (var10000 != false) {
               return;
            }

            if (var4 != null) {
               break label213;
            }

            var10000 = var29.ɬ;
            Boolean var31 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var10000 != false) {
            PlayerUtils.getInput();
            if (PlayerInput.hasHorizontalInput()) {
               return;
            }
         }
      }

      Iterator var5 = List.iterator();

      label178:
      while (true) {
         if (Iterator.hasNext()) {
            var32 = var5;
            class_2338 var6 = (class_2338)Iterator.next();
            Boolean var10006 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
            Float var10009 = (Float)Setting.getValue();
            Object var10010 = Float.floatValue();
            NumberSetting var10011 = var29.ԧ;
            Float var10012 = (Float)Setting.getValue();
            double var17 = Float.floatValue();
            Float var19 = var10012;
            NumberSetting var21 = var10011;
            class_3965 var22 = org.rusherhack.client.Ê.τ((class_2338)var10010, (boolean)var21, (double)var19, var17);
            ((ɑ)var10009).ք = var22;
            ɑ var41 = var29;

            while (true) {
               if (var41.ք == null) {
                  continue label178;
               }

               var41 = var29;
               class_2338 var23 = var6;
               var29.ѓ = var23;
               if (var4 == null) {
                  break label178;
               }
            }
         }

         var32 = var29;
         break;
      }

      Object var33 = ((ɑ)var32).ք;
      if (var4 == null) {
         if (((ɑ)var32).ք == null) {
            Object var37;
            label215: {
               var37 = (Boolean)Setting.getValue();
               label152:
               if (var4 == null) {
                  if (Boolean.booleanValue()) {
                     if (var4 != null) {
                        break label152;
                     }

                     boolean var10007 = true;
                     if (var29.ӌ != -1) {
                        InventoryUtils.setHotbarSlot(var29.ӌ);
                        var10007 = true;
                        int var24 = -1;
                        var29.ӌ = var24;
                     }
                  }

                  if (var4 != null) {
                     break label215;
                  }

                  Setting.getValue();
               }

               if (var37 == ʘ.MACRO) {
                  ToggleableModule.toggle();
               }

               var37 = var29;
            }

            Object var25 = null;
            ((ɑ)var37).ѓ = (class_2338)var25;
            return;
         }

         var33 = var29.ѝ;
         Setting.getValue();
      }

      label217: {
         var33 = (Boolean)var33;
         if (var4 == null) {
            if (Boolean.booleanValue()) {
               RusherHackAPI.getRotationManager();
               Float var39 = (Float)Setting.getValue();
               float var26 = Float.floatValue();
               IRotationManager.updateRotation((class_3965)var39, var26);
            }

            if (var4 != null) {
               break label217;
            }

            Setting.getValue();
         }

         if (var33 != ε.VANILLA) {
            return;
         }

         var33 = var29;
      }

      Object var27 = var28;
      ź(((ɑ)var33).ք, (int)var27);
   }

   @Subscribe
   private void ζ(EventRender3D var1) {
      int[] var4 = org.rusherhack.client.impl.ƭ.ƒ();
      ɑ var15 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         IRenderer3D var5 = EventRender3D.getRenderer();
         IRenderer3D.begin(EventRender3D.getMatrixStack());
         Iterator var14 = List.iterator();

         while (true) {
            if (!Iterator.hasNext()) {
               IRenderer3D.end();
               break;
            }

            class_2338 var6 = (class_2338)Iterator.next();
            if (var4 != null) {
               break;
            }

            Object var10012 = class_2338.equals(var15.ѓ);
            int var10013 = 3 >> 1;
            int var10015 = 3 >> 1;
            ColorSetting var10014 = var15.ϧ;
            int var11 = ColorSetting.getValueRGB();
            ColorSetting var12 = var10014;
            int var13 = var10013;
            IRenderer3D.drawBox((class_2338)var10012, (var13 != 0), (boolean)var12, var11);
         }
      }
   }

   public ɑ() {
      super(org.rusherhack.client.τ.ˤ("}rYxstYqPo"), org.rusherhack.client.τ.ˤ("thArX|AtV|YqL=EqT~Pn\u0015\u007fYrVvF=\\s\u0015uZqPn"), ModuleCategory.COMBAT);
      String var10017 = org.rusherhack.client.τ.ˤ("NX|Gi");
      String var10018 = org.rusherhack.client.τ.ˤ("zsYd\u0015{\\qY=]rYxF=[xTo\u0015mY|LxGn");
      int var10019 = 2 & 5;
      boolean var10021 = true;
      this.X = new BooleanSetting(var10017, var10018, Boolean.valueOf((var10019 != 0)));
      this.т = new NumberSetting<>(org.rusherhack.client.τ.ˤ("qtFiTsVx"), 5.0F, 1.0F, 6.0F);
      String var10015 = org.rusherhack.client.τ.ˤ("J]tYx|yYx");
      String var10016 = org.rusherhack.client.τ.ˤ("R[qL=StYq\u0015uZqPn\u0015j]tYx\u0015dZh\u0015|Gx[:A=XrCt[z");
      var10019 = 3 & 5;
      this.ɬ = new BooleanSetting(var10015, var10016, true & true);
      String var10014 = org.rusherhack.client.τ.ˤ("YZhWqPn");
      var10015 = org.rusherhack.client.τ.ˤ("[\\qY=Qr@\u007fYx\u0015uZqPn");
      int var67 = 3 & 4;
      boolean var68 = true;
      this.ǹ = new BooleanSetting(var10014, var10015, Boolean.valueOf((var67 != 0)));
      this.ʅ = new NumberSetting<>(
         org.rusherhack.client.τ.ˤ("NT{POTsRx"), org.rusherhack.client.τ.ˤ("xt[tXhX=QtFiTsVx\u0015iZ=A|GzPi\u0015uZqPn"), 1.0F, 0.0F, 3.0F
      );
      this.Ԡ = new NumberSetting<>(org.rusherhack.client.τ.ˤ("OTsRx"), 4.5F, 1.0F, 6.0F);
      this.ԧ = new NumberSetting<>(org.rusherhack.client.τ.ˤ("JTqYOTsRx"), 3.0F, 1.0F, 6.0F);
      String var10010 = org.rusherhack.client.τ.ˤ("YPqTd");
      int var10011 = 5 >> 3;
      int var10013 = 1;
      Integer var44 = var10011;
      int var10012 = 5 >> 3;
      boolean var63 = true;
      Integer var48 = var10012;
      boolean var66 = true;
      this.ў = new NumberSetting<>(var10010, var44, var48, 20);
      String var10009 = org.rusherhack.client.τ.ˤ("NAo\\~AY\\o");
      int var49 = 2 ^ 3;
      this.ȫ = new BooleanSetting(var10009, true ^ true);
      String var10008 = org.rusherhack.client.τ.ˤ("grA|Ax");
      int var45 = 2 ^ 3;
      this.ѝ = new BooleanSetting(var10008, true ^ true);
      (new NumberSetting<Float>(org.rusherhack.client.τ.ˤ("NExPy"), 180.0F, 20.0F, 180.0F)).þ = NumberSetting.incremental(1.0);
      this.g = new EnumSetting<>(
         org.rusherhack.client.τ.ˤ("atXt[z"), org.rusherhack.client.τ.ˤ("grA|AtZs\u0015i\\p\\sR=XxAuZy\u0015hFxQ=SrG=EqT~PpPsAn"), ε.VANILLA
      );
      String var10006 = org.rusherhack.client.τ.ˤ("fjTm");
      String var10007 = org.rusherhack.client.τ.ˤ("\\@iZpTi\\~TqYd\u0015nB|En\u0015iZ=Z\u007fFtQtTs");
      int var36 = 5 >> 2;
      this.M = new BooleanSetting(var10006, var10007, Boolean.valueOf((5 >> 2 != 0)));
      String var10005 = org.rusherhack.client.τ.ˤ("ftYx[i");
      var10006 = org.rusherhack.client.τ.ˤ("NB|E=FxGkPo\u0015n\\yP=ZsYd");
      int var30 = 5 >> 2;
      this.Ȧ = new BooleanSetting(var10005, var10006, Boolean.valueOf((5 >> 2 != 0)));
      String var10004 = org.rusherhack.client.τ.ˤ("gxAhGs");
      var10005 = org.rusherhack.client.τ.ˤ("OPi@o[n\u0015iZ=AuP=EoPk\\r@n\u0015tAxX=Lr@=BxGx\u0015uZqQt[z");
      int var23 = 3 >> 1;
      (new BooleanSetting(var10004, var10005, Boolean.valueOf((3 >> 1 != 0)))).Ҫ = BooleanSetting.setVisibility(() -> {
         int[] var3 = org.rusherhack.client.impl.ƭ.ƒ();
         Boolean var10001 = (Boolean)Setting.getValue();
         if (!Boolean.booleanValue()) {
            int var4 = 3 >> 1;
            return (3 >> 1 != 0);
         } else {
            boolean var10004x = true;
            return false;
         }
      });
      var10010 = org.rusherhack.client.τ.ˤ("gx[yPo");
      var10013 = 3 & 5;
      this.Ȭ = new BooleanSetting(var10010, true & true);
      var10010 = org.rusherhack.client.τ.ˤ("^ZqZo");
      boolean var64 = true;
      int var7 = 50;
      ColorSetting var24 = new ColorSetting(var10010, ColorUtils.transparency(Color.CYAN, var7));
      var45 = 2 ^ 3;
      var24.ϧ = ColorSetting.setThemeSync(true ^ true);
      this.Ǳ = new Timer();
      ArrayList var8 = new ArrayList();
      this.ϊ = var8;
      boolean var18 = true;
      ɑ var9 = this;
      ((ɑ)-1).ӌ = (int)var9;
      int var14 = 3 >> 1;
      Setting[] var10 = new Setting[3 >> 1];
      boolean var15 = true;
      int var16 = 3 ^ 3;
      boolean var25 = true;
      var10[var16] = this.т;
      Setting.addSubSettings(var10);
      boolean var19 = true;
      Setting[] var12 = new Setting[2];
      boolean var20 = true;
      int var21 = 3 & 4;
      boolean var31 = true;
      var12[var21] = this.þ;
      int var32 = 4 ^ 5;
      var12[4 ^ 5] = this.g;
      Setting.addSubSettings(var12);
      boolean var26 = true;
      Setting[] var17 = new Setting[2];
      boolean var27 = true;
      int var28 = 3 ^ 3;
      boolean var39 = true;
      var17[var28] = this.Ȧ;
      int var40 = 3 & 5;
      var17[3 & 5] = this.Ҫ;
      Setting.addSubSettings(var17);
      int var33 = 4 ^ 5;
      Setting[] var22 = new Setting[4 ^ 5];
      boolean var34 = true;
      int var35 = 3 >> 2;
      boolean var47 = true;
      var22[var35] = this.ϧ;
      Setting.addSubSettings(var22);
      boolean var41 = true;
      Setting[] var29 = new Setting[12];
      boolean var42 = true;
      int var43 = 3 ^ 3;
      int var50 = 1;
      var29[var43] = this.Ð;
      var50 = 2 ^ 3;
      var29[2 ^ 3] = this.X;
      boolean var52 = true;
      var29[2] = this.ɬ;
      var52 = true;
      var29[3] = this.ǹ;
      var52 = true;
      var29[4] = this.ʅ;
      var52 = true;
      var29[5] = this.Ԡ;
      var52 = true;
      var29[6] = this.ў;
      var52 = true;
      var29[7] = this.ԧ;
      var52 = true;
      var29[8] = this.ȫ;
      var52 = true;
      var29[9] = this.ѝ;
      var52 = true;
      var29[10] = this.M;
      var52 = true;
      var29[11] = this.Ȭ;
      Module.registerSettings(var29);
   }

   @Override
   public void onEnable() {
      List var10004 = this.ϊ;
      List.clear();
      List var7 = var10004;
      ((ɑ)null).ѓ = var7;
      boolean var9 = true;
      ɑ var8 = this;
      ((ɑ)-1).ӌ = (int)var8;
   }

   private void ź(class_3965 var1, int var2) {
      int[] var5 = org.rusherhack.client.impl.ƭ.ƒ();
      ɑ var6 = this;
      Integer var10002 = (Integer)Setting.getValue();
      if (Timer.ticksPassed(Integer.intValue())) {
         class_3965 var10005;
         label103: {
            RusherHackAPI.getRotationManager();
            class_3965 var15;
            var10005 = var15 = IRotationManager.getLookRaycast(class_3965.method_17777());
            if (var5 == null && class_3965.method_17783() == class_240.field_1333) {
               Boolean var10007 = (Boolean)Setting.getValue();
               boolean var10008 = Boolean.booleanValue();
               if (var5 != null) {
                  break label103;
               }

               if (var10008) {
                  return;
               }
            } else {
               label102: {
                  if (var5 == null) {
                     class_3965.method_17780();
                     if (var15 != class_3965.method_17780()) {
                        break label102;
                     }
                  }

                  var1 = var10005;
               }
            }

            var10005 = (class_3965)var2;
         }

         label79: {
            boolean var19 = true;
            var16 = var10005 < 45 ? class_1268.field_5808 : class_1268.field_5810;
            var17 = var6;
            label78:
            if (var5 == null) {
               var19 = true;
               if (var6.ӌ != -1) {
                  var17 = var6;
                  if (var5 != null) {
                     break label78;
                  }

                  Boolean var10006 = (Boolean)Setting.getValue();
                  if (!Boolean.booleanValue()) {
                     break label79;
                  }
               }

               var17 = var6;
            }

            int var11 = InventoryUtils.getSelectedHotbarSlot();
            var17.ӌ = var11;
         }

         if (var5 == null) {
            if (var16 == class_1268.field_5808) {
               boolean var21 = true;
               InventoryUtils.setHotbarSlot(var2 - 36);
            }

            int var12 = 2 ^ 3;
            class_1268 var13 = var16;
            org.rusherhack.client.Ê.Ŏ(var1, var13, (var12 != 0));
            Timer.reset();
            Setting.getValue();
         }

         int var18 = Boolean.booleanValue();
         if (var5 == null) {
            if (var18 == 0) {
               return;
            }

            var18 = -1;
         }

         InventoryUtils.setHotbarSlot(var6.ӌ);
         boolean var10009 = true;
         int var14 = var18;
         var6.ӌ = var14;
      }
   }

   @Subscribe(stage = Stage.POST)
   private void ҙ(EventPlayerUpdate var1) {
      int[] var4 = org.rusherhack.client.impl.ƭ.ƒ();
      ɑ var13 = this;
      ɑ var10000 = var13;
      if (var4 == null) {
         var10000 = var13.g;
         if (Setting.getValue() != ε.SEQUENTIAL) {
            return;
         }
      }

      if (var10000.ք != null) {
         label68: {
            boolean var10002 = true;
            int var9;
            int var10 = var9 = 4 ^ 5;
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

               var14 = var13.M;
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
         ź(var10000.ք, var11);
      }
   }

   private List<class_2338> Ԝ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: Invalid argument: OBJECT
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.getZeroConstant(ConstExprent.java:614)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:391)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:256)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:147)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:327)
      //
      // Bytecode:
      // 000: aload 0
      // 001: astore 6
      // 003: invokestatic org/rusherhack/client/impl/ƭ.ƒ ()[I
      // 006: new java/util/ArrayList
      // 009: dup
      // 00a: invokespecial java/util/ArrayList.<init> ()V
      // 00d: astore 4
      // 00f: astore 3
      // 010: aload 6
      // 012: aload 3
      // 013: ifnonnull 0f8
      // 016: checkcast org/rusherhack/client/impl/ɑ
      // 019: getfield org/rusherhack/client/impl/ɑ.X Lorg/rusherhack/core/setting/BooleanSetting;
      // 01c: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 01f: checkcast java/lang/Boolean
      // 022: invokestatic java/lang/Boolean.booleanValue ()Z
      // 025: ifeq 0f6
      // 028: goto 032
      // 02b: checkcast net/minecraft/class_151
      // 02e: invokestatic org/rusherhack/client/impl/ɑ.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 031: athrow
      // 032: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 035: checkcast net/minecraft/class_310
      // 038: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 03b: checkcast net/minecraft/class_1297
      // 03e: invokestatic org/rusherhack/client/api/utils/WorldUtils.getEntitiesSorted (Lnet/minecraft/class_1297;)Ljava/util/List;
      // 041: invokestatic java/util/List.iterator ()Ljava/util/Iterator;
      // 044: astore 5
      // 046: aload 5
      // 048: invokestatic java/util/Iterator.hasNext ()Z
      // 04b: ifeq 110
      // 04e: aload 5
      // 050: invokestatic java/util/Iterator.next ()Ljava/lang/Object;
      // 053: checkcast net/minecraft/class_1297
      // 056: dup
      // 057: astore 0
      // 058: aload 3
      // 059: ifnonnull 06d
      // 05c: instanceof net/minecraft/class_1657
      // 05f: ifeq 046
      // 062: goto 06c
      // 065: checkcast net/minecraft/class_151
      // 068: invokestatic org/rusherhack/client/impl/ɑ.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06b: athrow
      // 06c: aload 0
      // 06d: checkcast net/minecraft/class_1657
      // 070: dup
      // 071: astore 0
      // 072: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 075: checkcast net/minecraft/class_310
      // 078: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 07b: invokestatic net/minecraft/class_1657.equals (Ljava/lang/Object;)Z
      // 07e: aload 3
      // 07f: ifnonnull 09f
      // 082: ifne 046
      // 085: goto 08f
      // 088: checkcast net/minecraft/class_151
      // 08b: invokestatic org/rusherhack/client/impl/ɑ.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08e: athrow
      // 08f: invokestatic org/rusherhack/client/api/RusherHackAPI.getRelationManager ()Lorg/rusherhack/client/api/system/IRelationManager;
      // 092: aload 0
      // 093: invokestatic net/minecraft/class_1657.method_5477 ()Lnet/minecraft/class_2561;
      // 096: invokestatic net/minecraft/class_2561.getString ()Ljava/lang/String;
      // 099: checkcast java/lang/String
      // 09c: invokestatic org/rusherhack/client/api/system/IRelationManager.isFriend (Ljava/lang/String;)Z
      // 09f: aload 3
      // 0a0: ifnonnull 0de
      // 0a3: ifeq 0bc
      // 0a6: goto 0b0
      // 0a9: checkcast net/minecraft/class_151
      // 0ac: invokestatic org/rusherhack/client/impl/ɑ.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0af: athrow
      // 0b0: aload 5
      // 0b2: goto 048
      // 0b5: checkcast net/minecraft/class_151
      // 0b8: invokestatic org/rusherhack/client/impl/ɑ.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0bb: athrow
      // 0bc: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0bf: checkcast net/minecraft/class_310
      // 0c2: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0c5: aload 0
      // 0c6: checkcast net/minecraft/class_1297
      // 0c9: invokestatic net/minecraft/class_746.method_5739 (Lnet/minecraft/class_1297;)F
      // 0cc: aload 6
      // 0ce: checkcast org/rusherhack/client/impl/ɑ
      // 0d1: getfield org/rusherhack/client/impl/ɑ.т Lorg/rusherhack/core/setting/NumberSetting;
      // 0d4: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0d7: checkcast java/lang/Float
      // 0da: invokestatic java/lang/Float.floatValue ()F
      // 0dd: fcmpg
      // 0de: ifge 046
      // 0e1: aload 6
      // 0e3: aload 0
      // 0e4: aload 4
      // 0e6: astore 11
      // 0e8: checkcast net/minecraft/class_1657
      // 0eb: aload 11
      // 0ed: checkcast java/util/List
      // 0f0: invokestatic org/rusherhack/client/impl/ɑ.Ѷ (Lnet/minecraft/class_1657;Ljava/util/List;)V
      // 0f3: goto 046
      // 0f6: aload 6
      // 0f8: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0fb: checkcast net/minecraft/class_310
      // 0fe: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 101: aload 4
      // 103: astore 12
      // 105: checkcast net/minecraft/class_1657
      // 108: aload 12
      // 10a: checkcast java/util/List
      // 10d: invokestatic org/rusherhack/client/impl/ɑ.Ѷ (Lnet/minecraft/class_1657;Ljava/util/List;)V
      // 110: aload 4
      // 112: areturn
   }

   @Override
   public void onDisable() {
      int[] var3 = org.rusherhack.client.impl.ƭ.ƒ();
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

         var10001 = this.ӌ;
      }

      if (var3 == null) {
         boolean var10004 = true;
         if (var10001 == -1) {
            return;
         }

         var10001 = this.ӌ;
      }

      InventoryUtils.setHotbarSlot(var10001);
   }

   public void Ѷ(class_1657 param1, List<class_2338> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: Invalid argument: OBJECT
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.getZeroConstant(ConstExprent.java:614)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:391)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:256)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:147)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:327)
      //
      // Bytecode:
      // 000: aload 0
      // 001: aload 1
      // 002: astore 0
      // 003: astore 1
      // 004: invokestatic org/rusherhack/client/impl/ƭ.ƒ ()[I
      // 007: aload 0
      // 008: invokestatic net/minecraft/class_1657.method_24515 ()Lnet/minecraft/class_2338;
      // 00b: aload 1
      // 00c: checkcast org/rusherhack/client/impl/ɑ
      // 00f: getfield org/rusherhack/client/impl/ɑ.Ԡ Lorg/rusherhack/core/setting/NumberSetting;
      // 012: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 015: checkcast java/lang/Float
      // 018: invokestatic java/lang/Float.floatValue ()F
      // 01b: fstore 11
      // 01d: checkcast net/minecraft/class_2382
      // 020: fload 11
      // 022: invokestatic org/rusherhack/client/api/utils/WorldUtils.getSphere (Lnet/minecraft/class_2382;F)Ljava/util/List;
      // 025: invokestatic java/util/List.iterator ()Ljava/util/Iterator;
      // 028: astore 0
      // 029: astore 5
      // 02b: aload 0
      // 02c: invokestatic java/util/Iterator.hasNext ()Z
      // 02f: ifeq 101
      // 032: aload 0
      // 033: invokestatic java/util/Iterator.next ()Ljava/lang/Object;
      // 036: checkcast net/minecraft/class_2338
      // 039: dup
      // 03a: astore 6
      // 03c: checkcast net/minecraft/class_2338
      // 03f: invokestatic org/rusherhack/client/γ.Ғ (Lnet/minecraft/class_2338;)Z
      // 042: aload 5
      // 044: ifnonnull 078
      // 047: ifne 05f
      // 04a: goto 054
      // 04d: checkcast net/minecraft/class_151
      // 050: invokestatic org/rusherhack/client/impl/ɑ.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 053: athrow
      // 054: aload 0
      // 055: goto 02c
      // 058: checkcast net/minecraft/class_151
      // 05b: invokestatic org/rusherhack/client/impl/ɑ.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05e: athrow
      // 05f: aload 6
      // 061: checkcast net/minecraft/class_2382
      // 064: invokestatic org/rusherhack/client/B.T (Lnet/minecraft/class_2382;)F
      // 067: aload 1
      // 068: checkcast org/rusherhack/client/impl/ɑ
      // 06b: getfield org/rusherhack/client/impl/ɑ.ʅ Lorg/rusherhack/core/setting/NumberSetting;
      // 06e: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 071: checkcast java/lang/Float
      // 074: invokestatic java/lang/Float.floatValue ()F
      // 077: fcmpg
      // 078: aload 5
      // 07a: ifnonnull 09d
      // 07d: ifge 095
      // 080: goto 08a
      // 083: checkcast net/minecraft/class_151
      // 086: invokestatic org/rusherhack/client/impl/ɑ.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 089: athrow
      // 08a: aload 0
      // 08b: goto 02c
      // 08e: checkcast net/minecraft/class_151
      // 091: invokestatic org/rusherhack/client/impl/ɑ.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 094: athrow
      // 095: aload 6
      // 097: checkcast net/minecraft/class_2338
      // 09a: invokestatic org/rusherhack/client/impl/A.ŋ (Lnet/minecraft/class_2338;)Z
      // 09d: aload 5
      // 09f: ifnonnull 0fb
      // 0a2: ifne 0f5
      // 0a5: goto 0af
      // 0a8: checkcast net/minecraft/class_151
      // 0ab: invokestatic org/rusherhack/client/impl/ɑ.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ae: athrow
      // 0af: aload 1
      // 0b0: checkcast org/rusherhack/client/impl/ɑ
      // 0b3: getfield org/rusherhack/client/impl/ɑ.ǹ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0b6: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0b9: checkcast java/lang/Boolean
      // 0bc: invokestatic java/lang/Boolean.booleanValue ()Z
      // 0bf: aload 5
      // 0c1: ifnonnull 0e3
      // 0c4: goto 0ce
      // 0c7: checkcast net/minecraft/class_151
      // 0ca: invokestatic org/rusherhack/client/impl/ɑ.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0cd: athrow
      // 0ce: ifeq 02b
      // 0d1: goto 0db
      // 0d4: checkcast net/minecraft/class_151
      // 0d7: invokestatic org/rusherhack/client/impl/ɑ.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0da: athrow
      // 0db: aload 6
      // 0dd: checkcast net/minecraft/class_2338
      // 0e0: invokestatic org/rusherhack/client/impl/A.ӑ (Lnet/minecraft/class_2338;)Z
      // 0e3: aload 5
      // 0e5: ifnonnull 0fb
      // 0e8: ifeq 02b
      // 0eb: goto 0f5
      // 0ee: checkcast net/minecraft/class_151
      // 0f1: invokestatic org/rusherhack/client/impl/ɑ.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f4: athrow
      // 0f5: aload 2
      // 0f6: aload 6
      // 0f8: invokestatic java/util/List.add (Ljava/lang/Object;)Z
      // 0fb: pop
      // 0fc: aload 5
      // 0fe: ifnull 02b
      // 101: return
   }

   @Override
   public String getMetadata() {
      return EnumSetting.getDisplayValue();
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
