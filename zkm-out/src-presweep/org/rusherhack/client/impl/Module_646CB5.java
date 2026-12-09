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
import org.rusherhack.client.impl.events.game.EventImpl8;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public final class Module_646CB5 extends ToggleableModule {
   private final BooleanSetting ѹ;
   private final BooleanSetting ShortListHudElementImpl4;
   private final BooleanSetting ı;
   public static final List<class_304> Ȕ;
   private final BooleanSetting Rusherhack$15;
   private final BooleanSetting Module_D18B59;
   private final BooleanSetting ListHudElementImpl4;
   private final Timer ListHudElementImpl5;
   private final BooleanSetting BindManagerBaseImpl;
   private final BooleanSetting Ë;
   private final NumberSetting<Float> ArgImpl10;
   private final Timer Module_AEAE70;
   public static final Timer Rusherhack$103 = new Timer();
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
      ((Object[])var8)[this.ListHudElementImpl5] = (int)Timer.getTime();
      Object[] var7 = var10001;
      return String.format((String)var10001, var7);
   }

   @Subscribe
   private void Р(D var1) {
      int var4 = RusherhackImpl33.Ӆ();
      D var5 = var1;
      Boolean var10001 = (Boolean)Setting.getValue();
      Object var10002 = Boolean.booleanValue();
      if (var4 != 0) {
         if (var10002 == 0) {
            return;
         }

         var10002 = Module_E42AA4.հ;
         ToggleableModule.isToggled();
      }

      label95:
      if (var4 != 0) {
         if (var10002 != 0) {
            var10002 = Module_E42AA4.հ;
            boolean var10003 = Module_E42AA4.Module_704912();
            if (var4 == 0) {
               break label95;
            }

            if (!var10003) {
               return;
            }
         }

         var10002 = var5;
         EventImpl8.GlobalsImpl14().equals(Globals.mc.field_1690.field_1894);
      }

      label82:
      if (var4 != 0) {
         if (var10002 == 0) {
            var10002 = var5;
            boolean var6 = EventImpl8.GlobalsImpl14().equals(Globals.mc.field_1690.field_1881);
            if (var4 == 0) {
               break label82;
            }

            if (!var6) {
               boolean var10004 = EventImpl8.GlobalsImpl14().equals(Globals.mc.field_1690.field_1913);
               if (var4 == 0) {
                  break label82;
               }

               if (!var10004) {
                  boolean var10005 = EventImpl8.GlobalsImpl14().equals(Globals.mc.field_1690.field_1849);
                  if (var4 == 0) {
                     break label82;
                  }

                  if (!var10005) {
                     boolean var10006 = EventImpl8.GlobalsImpl14().equals(Globals.mc.field_1690.field_1903);
                     if (var4 == 0) {
                        break label82;
                     }

                     if (!var10006) {
                        boolean var10007 = EventImpl8.GlobalsImpl14().equals(Globals.mc.field_1690.field_1832);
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
         D.Module_BA5656();
      }

      if (var10002 != 0) {
         Timer.reset();
         Timer.reset();
      }
   }

   private List<C_02C1> Rusherhack$138() {
      Module_646CB5 var4 = this;
      int var10000 = RusherhackImpl33.RusherhackImpl10();
      ArrayList var5 = new ArrayList();
      int var3 = var10000;
      Boolean var10001 = (Boolean)Setting.getValue();
      BooleanSetting var10002 = Boolean.booleanValue();
      if (var3 == 0) {
         if (var10002 != false) {
            List.add(C_02C1.JUMP);
         }

         var10002 = var4.Μ;
         Boolean var10003 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var3 == 0) {
         if (var10002 != false) {
            List.add(C_02C1.SWING);
         }

         var10002 = var4.Rusherhack$15;
         Boolean var6 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var3 == 0) {
         if (var10002 != false) {
            List.add(C_02C1.ROTATE);
         }

         var10002 = var4.ShortListHudElementImpl4;
         Boolean var7 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var3 == 0) {
         if (var10002 != false) {
            List.add(C_02C1.SNEAK);
         }

         var10002 = var4.ѹ;
         Boolean var8 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var3 == 0) {
         if (var10002 != false) {
            List.add(C_02C1.MOVE);
         }

         var10002 = var4.ListHudElementImpl4;
         Boolean var9 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var3 == 0) {
         if (var10002 != false) {
            List.add(C_02C1.STATS);
         }

         var10002 = org.rusherhack.client.RusherhackImpl49.Ƴ;
      }

      if (var3 == 0) {
         if (var10002 == false) {
            return var5;
         }

         var10002 = var4.Module_D18B59;
         Boolean var10 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var3 == 0 && var10002 != false) {
         List.add(C_02C1.BARITONE);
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
      if (org.rusherhack.client.RusherhackImpl49.Ƴ && Globals.mc.field_1687 != null) {
         GlobalsImpl9.σ();
      }
   }

   @Override
   public void onEnable() {
      Timer.reset();
      Timer.reset();
      if (org.rusherhack.client.RusherhackImpl49.Ƴ && Globals.mc.field_1687 != null) {
         GlobalsImpl9.Ѐ();
      }
   }

   public Module_646CB5() {
      RusherhackImpl33.RusherhackImpl10();
      super(org.rusherhack.client.impl.RusherhackImpl38.U("gqRvgYm"), InputBuilder.$("m[\t@A]GSZ\u0014][\tD[Q_QG@\tUO_\t_@WB"), ModuleCategory.MISC);
      this.Ѡ = new NumberSetting<>(org.rusherhack.client.impl.RusherhackImpl38.U("bzJ~_"), 20.0F, 1.0F, 60.0F);
      String var10016 = InputBuilder.$("rFW\\GLPj\\LWB");
      int var10017 = 3 >> 2;
      boolean var10019 = true;
      this.Ë = new BooleanSetting(var10016, Boolean.valueOf((var10017 != 0)));
      String var10015 = org.rusherhack.client.impl.RusherhackImpl38.U("g|RvPvRfewC|M");
      int var33 = 3 & 4;
      boolean var10018 = true;
      this.BindManagerBaseImpl = new BooleanSetting(var10015, Boolean.valueOf((var33 != 0)));
      this.ArgImpl10 = new NumberSetting<>(InputBuilder.$("mQEUP"), 10.0F, 1.0F, 60.0F);
      String var10013 = org.rusherhack.client.impl.RusherhackImpl38.U("USrV");
      int var10014 = 3 & 4;
      boolean var34 = true;
      this.ı = new BooleanSetting(var10013, Boolean.valueOf((var10014 != 0)));
      String var10012 = InputBuilder.$("zC@ZN");
      int var32 = 5 >> 2;
      this.Μ = new BooleanSetting(var10012, Boolean.valueOf((5 >> 2 != 0)));
      String var10011 = org.rusherhack.client.impl.RusherhackImpl38.U("MIkGkC");
      int var28 = 5 >> 3;
      boolean var31 = true;
      this.Rusherhack$15 = new BooleanSetting(var10011, Boolean.valueOf((var28 != 0)));
      String var10010 = InputBuilder.$("zZLUB");
      int var26 = 5 >> 3;
      boolean var30 = true;
      this.ShortListHudElementImpl4 = new BooleanSetting(var10010, Boolean.valueOf((var26 != 0)));
      String var10009 = org.rusherhack.client.impl.RusherhackImpl38.U("RIiC");
      int var24 = 3 & 4;
      boolean var29 = true;
      this.ѹ = new BooleanSetting(var10009, Boolean.valueOf((var24 != 0)));
      String var10008 = InputBuilder.$("\u001bZ@H@Z");
      int var23 = 5 >> 3;
      boolean var27 = true;
      this.ListHudElementImpl4 = new BooleanSetting(var10008, Boolean.valueOf((var23 != 0)));
      String var10007 = org.rusherhack.client.impl.RusherhackImpl38.U("]GmOkIqC");
      int var22 = 3 >> 2;
      boolean var25 = true;
      this.Module_D18B59 = new BooleanSetting(var10007, Boolean.valueOf((var22 != 0)));
      this.ListHudElementImpl5 = new Timer();
      this.Module_AEAE70 = new Timer();
      BooleanSetting var10001 = this.BindManagerBaseImpl;
      int var10004 = 3 & 5;
      Setting[] var10002 = new Setting[3 & 5];
      int var5 = 1;
      var5 = 2 & 5;
      int var10006 = 1;
      var10002[var5] = this.ArgImpl10;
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
      ((Object[])var4)[2] = this.BindManagerBaseImpl;
      var14 = true;
      ((Object[])var4)[3] = this.ı;
      var14 = true;
      ((Object[])var4)[4] = this.Μ;
      var14 = true;
      ((Object[])var4)[5] = this.Rusherhack$15;
      var14 = true;
      ((Object[])var4)[6] = this.ShortListHudElementImpl4;
      var14 = true;
      ((Object[])var4)[7] = this.ѹ;
      var14 = true;
      ((Object[])var4)[8] = this.ListHudElementImpl4;
      if (var3 == false) {
         Module.registerSettings((Setting<?>[])var4);
         if (!org.rusherhack.client.RusherhackImpl49.Ƴ) {
            return;
         }

         var4 = this;
         int var10005 = 3 & 5;
         Setting[] var10003 = new Setting[3 & 5];
         int var10 = 1;
         var10 = 3 ^ 3;
         boolean var21 = true;
         var10003[var10] = this.Module_D18B59;
      }

      Module.registerSettings((Setting<?>[])var4);
   }

   @Subscribe
   private void Ĭ(EventUpdate var1) {
      int var4 = RusherhackImpl33.RusherhackImpl10();
      Module_646CB5 var8 = this;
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

         var10003 = var8.BindManagerBaseImpl;
         Boolean var11 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      label110: {
         label91:
         if (var4 == 0) {
            if (var10003 != 0) {
               var10003 = var8.Module_AEAE70;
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
      List var13 = var7 = Rusherhack$138();
      if (var4 == 0) {
         if (List.isEmpty()) {
            return;
         }

         new Random();
         List.get(Random.nextInt(List.size()));
      }

      C_02C1 var9 = (C_02C1)var13;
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
