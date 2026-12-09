package org.rusherhack.client.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.class_151;
import net.minecraft.class_304;
import net.minecraft.class_310;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.client.impl.events.game.D;
import org.rusherhack.client.impl.events.game.ֆ;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public final class ƌ extends ToggleableModule {
   private final BooleanSetting ѹ;
   private final BooleanSetting š;
   private final BooleanSetting ı;
   public static final List<class_304> Ȕ;
   private final BooleanSetting ο;
   private final BooleanSetting ј;
   private final BooleanSetting Ď;
   private final Timer ʦ;
   private final BooleanSetting Ā;
   private final BooleanSetting Ë;
   private final NumberSetting<Float> ђ;
   private final Timer Ϋ;
   public static final Timer դ = new Timer();
   private final NumberSetting<Float> Ѡ;
   private final BooleanSetting Μ;
   private static final Map e = new HashMap(13);

   @Override
   public String getMetadata() {
      InputBuilder.$("\u0011Z\u0014zqj");
      int var10003 = 3 & 5;
      Object[] var10001 = new Object[3 & 5];
      int var8 = 1;
      var8 = 3 ^ 3;
      boolean var10005 = true;
      ((Object[])var8)[this.ʦ] = (int)Timer.getTime();
      Object[] var7 = var10001;
      return String.format((String)var10001, var7);
   }

   @Subscribe
   private void Р(D var1) {
      int var4 = ͼ.Ӆ();
      D var5 = var1;
      Boolean var10001 = (Boolean)Setting.getValue();
      Object var10002 = Boolean.booleanValue();
      if (var4 != 0) {
         if (var10002 == 0) {
            return;
         }

         var10002 = ʜ.հ;
         ToggleableModule.isToggled();
      }

      label95:
      if (var4 != 0) {
         if (var10002 != 0) {
            var10002 = ʜ.հ;
            boolean var10003 = ʜ.ú();
            if (var4 == 0) {
               break label95;
            }

            if (!var10003) {
               return;
            }
         }

         var10002 = var5;
         ֆ.Ŷ().equals(Globals.mc.field_1690.field_1894);
      }

      label82:
      if (var4 != 0) {
         if (var10002 == 0) {
            var10002 = var5;
            boolean var6 = ֆ.Ŷ().equals(Globals.mc.field_1690.field_1881);
            if (var4 == 0) {
               break label82;
            }

            if (!var6) {
               boolean var10004 = ֆ.Ŷ().equals(Globals.mc.field_1690.field_1913);
               if (var4 == 0) {
                  break label82;
               }

               if (!var10004) {
                  boolean var10005 = ֆ.Ŷ().equals(Globals.mc.field_1690.field_1849);
                  if (var4 == 0) {
                     break label82;
                  }

                  if (!var10005) {
                     boolean var10006 = ֆ.Ŷ().equals(Globals.mc.field_1690.field_1903);
                     if (var4 == 0) {
                        break label82;
                     }

                     if (!var10006) {
                        boolean var10007 = ֆ.Ŷ().equals(Globals.mc.field_1690.field_1832);
                        if (var4 == 0) {
                           break label82;
                        }

                        if (!var10007) {
                           return;
                        }
                     }
                  }
               }
            }
         }

         var10002 = var5;
         D.ѓ();
      }

      if (var10002 != 0) {
         Timer.reset();
         Timer.reset();
      }
   }

   private List<ˁ> Ֆ() {
      ƌ var4 = this;
      int var10000 = ͼ.ǘ();
      ArrayList var5 = new ArrayList();
      int var3 = var10000;
      Boolean var10001 = (Boolean)Setting.getValue();
      BooleanSetting var10002 = Boolean.booleanValue();
      if (var3 == 0) {
         if (var10002 != false) {
            List.add(ˁ.JUMP);
         }

         var10002 = var4.Μ;
         Boolean var10003 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var3 == 0) {
         if (var10002 != false) {
            List.add(ˁ.SWING);
         }

         var10002 = var4.ο;
         Boolean var6 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var3 == 0) {
         if (var10002 != false) {
            List.add(ˁ.ROTATE);
         }

         var10002 = var4.š;
         Boolean var7 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var3 == 0) {
         if (var10002 != false) {
            List.add(ˁ.SNEAK);
         }

         var10002 = var4.ѹ;
         Boolean var8 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var3 == 0) {
         if (var10002 != false) {
            List.add(ˁ.MOVE);
         }

         var10002 = var4.Ď;
         Boolean var9 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var3 == 0) {
         if (var10002 != false) {
            List.add(ˁ.STATS);
         }

         var10002 = org.rusherhack.client.џ.Ƴ;
      }

      if (var3 == 0) {
         if (var10002 == false) {
            return var5;
         }

         var10002 = var4.ј;
         Boolean var10 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var3 == 0 && var10002 != false) {
         List.add(ˁ.BARITONE);
      }

      return var5;
   }

   static {
      int var10002 = 1;
      class_304[] var10000 = new class_304[4];
      var10002 = true;
      var10002 = 2 & 5;
      int var10004 = 1;
      var10000[var10002] = Globals.mc.field_1690.field_1894;
      var10004 = 2 ^ 3;
      var10000[2 ^ 3] = Globals.mc.field_1690.field_1881;
      boolean var3 = true;
      var10000[2] = Globals.mc.field_1690.field_1913;
      var3 = true;
      var10000[3] = Globals.mc.field_1690.field_1849;
      Ȕ = Arrays.asList(var10000);
   }

   @Override
   public void onDisable() {
      if (org.rusherhack.client.џ.Ƴ && Globals.mc.field_1687 != null) {
         Ţ.σ();
      }
   }

   @Override
   public void onEnable() {
      Timer.reset();
      Timer.reset();
      if (org.rusherhack.client.џ.Ƴ && Globals.mc.field_1687 != null) {
         Ţ.Ѐ();
      }
   }

   public ƌ() {
      ͼ.ǘ();
      super(org.rusherhack.client.impl.Ω.U("gqRvgYm"), InputBuilder.$("m[\t@A]GSZ\u0014][\tD[Q_QG@\tUO_\t_@WB"), ModuleCategory.MISC);
      this.Ѡ = new NumberSetting<>(org.rusherhack.client.impl.Ω.U("bzJ~_"), 20.0F, 1.0F, 60.0F);
      String var10016 = InputBuilder.$("rFW\\GLPj\\LWB");
      int var10017 = 3 >> 2;
      boolean var10019 = true;
      this.Ë = new BooleanSetting(var10016, Boolean.valueOf((var10017 != 0)));
      String var10015 = org.rusherhack.client.impl.Ω.U("g|RvPvRfewC|M");
      int var33 = 3 & 4;
      boolean var10018 = true;
      this.Ā = new BooleanSetting(var10015, Boolean.valueOf((var33 != 0)));
      this.ђ = new NumberSetting<>(InputBuilder.$("mQEUP"), 10.0F, 1.0F, 60.0F);
      String var10013 = org.rusherhack.client.impl.Ω.U("USrV");
      int var10014 = 3 & 4;
      boolean var34 = true;
      this.ı = new BooleanSetting(var10013, Boolean.valueOf((var10014 != 0)));
      String var10012 = InputBuilder.$("zC@ZN");
      int var32 = 5 >> 2;
      this.Μ = new BooleanSetting(var10012, Boolean.valueOf((5 >> 2 != 0)));
      String var10011 = org.rusherhack.client.impl.Ω.U("MIkGkC");
      int var28 = 5 >> 3;
      boolean var31 = true;
      this.ο = new BooleanSetting(var10011, Boolean.valueOf((var28 != 0)));
      String var10010 = InputBuilder.$("zZLUB");
      int var26 = 5 >> 3;
      boolean var30 = true;
      this.š = new BooleanSetting(var10010, Boolean.valueOf((var26 != 0)));
      String var10009 = org.rusherhack.client.impl.Ω.U("RIiC");
      int var24 = 3 & 4;
      boolean var29 = true;
      this.ѹ = new BooleanSetting(var10009, Boolean.valueOf((var24 != 0)));
      String var10008 = InputBuilder.$("\u001bZ@H@Z");
      int var23 = 5 >> 3;
      boolean var27 = true;
      this.Ď = new BooleanSetting(var10008, Boolean.valueOf((var23 != 0)));
      String var10007 = org.rusherhack.client.impl.Ω.U("]GmOkIqC");
      int var22 = 3 >> 2;
      boolean var25 = true;
      this.ј = new BooleanSetting(var10007, Boolean.valueOf((var22 != 0)));
      this.ʦ = new Timer();
      this.Ϋ = new Timer();
      BooleanSetting var10001 = this.Ā;
      int var10004 = 3 & 5;
      Setting[] var10002 = new Setting[3 & 5];
      int var5 = 1;
      var5 = 2 & 5;
      int var10006 = 1;
      var10002[var5] = this.ђ;
      Setting.addSubSettings(var10002);
      BooleanSetting var3 = var10001;
      int var7 = 1;
      IFeature var4 = new Setting[9];
      var7 = true;
      var7 = 3 ^ 3;
      var10006 = true;
      ((Object[])var4)[var7] = this.Ѡ;
      var10006 = 2 ^ 3;
      ((Object[])var4)[2 ^ 3] = this.Ë;
      boolean var14 = true;
      ((Object[])var4)[2] = this.Ā;
      var14 = true;
      ((Object[])var4)[3] = this.ı;
      var14 = true;
      ((Object[])var4)[4] = this.Μ;
      var14 = true;
      ((Object[])var4)[5] = this.ο;
      var14 = true;
      ((Object[])var4)[6] = this.š;
      var14 = true;
      ((Object[])var4)[7] = this.ѹ;
      var14 = true;
      ((Object[])var4)[8] = this.Ď;
      if (var3 == false) {
         Module.registerSettings((Setting<?>[])var4);
         if (!org.rusherhack.client.џ.Ƴ) {
            return;
         }

         var4 = this;
         int var10005 = 3 & 5;
         Setting[] var10003 = new Setting[3 & 5];
         int var10 = 1;
         var10 = 3 ^ 3;
         boolean var21 = true;
         var10003[var10] = this.ј;
      }

      Module.registerSettings((Setting<?>[])var4);
   }

   @Subscribe
   private void Ĭ(EventUpdate var1) {
      int var4 = ͼ.ǘ();
      ƌ var8 = this;
      Float var10002 = (Float)Setting.getValue();
      Object var10003 = Timer.passed(Float.floatValue() * 1000.0F);
      if (var4 == 0) {
         if (var10003 == 0) {
            return;
         }

         var10003 = var8.Ë;
         Boolean var10004 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      label99:
      if (var4 == 0) {
         if (var10003 != 0) {
            var10003 = Globals.mc;
            boolean var10 = class_310.method_1569();
            if (var4 != 0) {
               break label99;
            }

            if (var10) {
               return;
            }
         }

         var10003 = var8.Ā;
         Boolean var11 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      label110: {
         label91:
         if (var4 == 0) {
            if (var10003 != 0) {
               var10003 = var8.Ϋ;
               Float var10005 = (Float)Setting.getValue();
               boolean var10006 = Timer.passed(Float.floatValue() * 1000.0F);
               if (var4 != 0) {
                  break label91;
               }

               if (!var10006) {
                  return;
               }
            }

            if (var4 != 0) {
               break label110;
            }

            var10003 = var8.ѹ;
            Boolean var12 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var10003 != 0 && Timer.passed(5000.0)) {
            Iterator var6 = List.iterator();

            while (Iterator.hasNext()) {
               class_304 var5 = (class_304)Iterator.next();
               if (var4 != 0 || class_304.method_1434()) {
                  int var10008 = 3 ^ 3;
                  boolean var10010 = true;
                  class_304.method_23481((var10008 != 0));
                  if (var4 != 0) {
                     break;
                  }
               }
            }
         }
      }

      List var7;
      List var13 = var7 = Ֆ();
      if (var4 == 0) {
         if (List.isEmpty()) {
            return;
         }

         new Random();
         List.get(Random.nextInt(List.size()));
      }

      ˁ var9 = (ˁ)var13;
      Runnable.run();
      Timer.reset();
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
