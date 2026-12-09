package org.rusherhack.client.impl;

import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1747;
import net.minecraft.class_1779;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1937;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_239;
import net.minecraft.class_2680;
import net.minecraft.class_304;
import net.minecraft.class_3965;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_7922;
import net.minecraft.class_239.class_240;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.client.IMixinMinecraft;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.api.setting.ItemListSetting;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.StringUtils;
import org.rusherhack.core.utils.Timer;

public final class Module_150758 extends ToggleableModule {
   private final Timer Ż;
   private final BooleanSetting C_0299;
   private final NumberSetting<Integer> r;
   private final BooleanSetting C_023F;
   public static final HashSet<class_2248> Module_D75BB4 = new HashSet<>();
   private final ItemListSetting Module_B25C0B;
   private boolean Rusherhack$284;
   private final BindSetting Rusherhack$65;
   private final BooleanSetting Rusherhack$47;
   private int RusherhackImpl31;
   private static final Map e = new HashMap(13);

   @Override
   public String getMetadata() {
      int var3 = AutoEat.Rusherhack$107();
      IFeature var10000 = this;
      if (var3 != 0) {
         var10000 = this.C_023F;
         Boolean var10001 = (Boolean)Setting.getValue();
         if (Boolean.booleanValue()) {
            boolean var10004 = true;
            int var10003 = 3 ^ 3;
            int var10005 = 3 >> 1;
            int var8 = var10003;
            int var9 = var10005;
            return String.valueOf(InventoryUtils.getItemCount(class_1802.field_8287, (var9 != 0), (var8 != 0)));
         }
      }

      return var10000.getMetadata();
   }

   @Subscribe
   private void Đ(EventUpdate var1) {
      int var4 = AutoEat.Ō();
      if (Globals.mc.field_1724 != null) {
         label36: {
            boolean var10001 = ӛ();
            if (var4 == 0) {
               if (!var10001) {
                  return;
               }

               if (var4 != 0) {
                  break label36;
               }

               IMixinMinecraft.getRightClickDelay();
            }

            if ((Integer)Setting.getValue() <= Integer.intValue()) {
               return;
            }
         }

         Integer var10005 = (Integer)Setting.getValue();
         IMixinMinecraft.setRightClickDelay(Integer.intValue());
      }
   }

   private boolean ӛ() {
      int var3;
      label96: {
         var3 = AutoEat.Rusherhack$107();
         class_239 var10000 = Globals.mc.field_1765;
         if (var3 != 0) {
            if (Globals.mc.field_1765 == null) {
               break label96;
            }

            var10000 = Globals.mc.field_1765;
         }

         if (var3 == 0 || class_239.method_17783() == class_240.field_1332) {
            class_3965 var7 = (class_3965)var10000;
            class_638.method_8320(class_3965.method_17777());
            int var10004 = HashSet.contains(class_2680.method_26204());
            if (var3 == 0) {
               return (var10004 != 0);
            }

            if (var10004) {
               var10004 = 3 >> 2;
               boolean var10006 = true;
               return (var10004 != 0);
            }
         }
      }

      class_1268[] var10;
      int var5 = (var10 = class_1268.values()).length;
      class_746 var11 = 5 >> 3;
      boolean var12 = true;
      class_746 var6 = var11;

      while (true) {
         if (!(var11 < var5)) {
            var11 = 0;
            var12 = true;
            break;
         }

         class_1268 var8 = var10[var6];
         var11 = Globals.mc.field_1724;
         class_746.method_5998(var8);
         class_1792 var9 = class_1799.method_7909();
         Boolean var10007 = (Boolean)Setting.getValue();
         boolean var10008 = Boolean.booleanValue();
         if (var3 == 0) {
            break;
         }

         label72:
         if (var3 != 0) {
            if (var10008) {
               var10008 = var9 instanceof class_1779;
               if (var3 == 0) {
                  break label72;
               }

               if (var10008) {
                  int var10010 = 4 ^ 5;
                  return true ^ true;
               }
            }

            var10008 = var9 instanceof class_1747;
         }

         if (var3 != 0) {
            if (!var10008) {
               boolean var10009 = ListSetting.contains(var9);
               if (var3 == 0) {
                  continue;
               }

               if (var10009) {
                  int var10011 = 2 ^ 3;
                  return true ^ true;
               }
            }

            var6++;
         }
      }

      return (boolean)var11;
   }

   @Subscribe
   private void Rusherhack$147(EventPlayerUpdate var1) {
      int var4 = AutoEat.Rusherhack$107();
      Module_150758 var6 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      BindSetting var10002 = Boolean.booleanValue();
      if (var4 != 0) {
         if (var10002 == 0) {
            return;
         }

         var10002 = InventoryUtils.findItemHotbar(class_1802.field_8287);
      }

      BindSetting var7 = var10002;
      if (var4 != 0) {
         boolean var10005 = true;
         if (var10002 == -1) {
            BooleanSetting var21;
            IKey var19 = (IKey)Setting.getValue();
            var21 = IKey.isKeyDown();
            label175:
            if (var4 != 0) {
               if (var21 != false) {
                  var21 = var6.Rusherhack$47;
                  Boolean var25 = (Boolean)Setting.getValue();
                  boolean var29 = Boolean.booleanValue();
                  if (var4 == 0) {
                     break label175;
                  }

                  if (!var29) {
                     return;
                  }
               }

               var21 = var6.Rusherhack$284;
            }

            if (var4 != 0) {
               if (var21 == false) {
                  return;
               }

               var21 = 5 >> 3;
            }

            InventoryUtils.setHotbarSlot(var6.RusherhackImpl31);
            boolean var35 = true;
            BooleanSetting var13 = var21;
            var6.Rusherhack$284 = (boolean)var13;
            return;
         }

         var10002 = var6.Rusherhack$65;
         IKey var10003 = (IKey)Setting.getValue();
         IKey.isKeyDown();
      }

      label250: {
         if (var4 != 0) {
            if (var10002 != false && Globals.mc.field_1755 == null) {
               var10002 = 3 & 5;
               int var20 = 3 & 5;
               break label250;
            }

            var10002 = false;
         }

         boolean var10004 = true;
      }

      Object var5;
      BindSetting var22;
      var18 = var10002;
      class_746.method_6047();
      var5 = class_1799.method_7909() instanceof class_1779;
      var22 = class_304.method_1434();
      label243:
      if (var4 != 0) {
         label240:
         if (var22 == false) {
            var22 = var18;
            if (var4 != 0) {
               if (var18 != false) {
                  break label240;
               }

               var22 = false;
            }

            boolean var10007 = true;
            break label243;
         }

         var22 = true;
         boolean var30 = true;
      }

      BindSetting var8;
      var8 = var22;
      var22 = var18;
      label232:
      if (var4 != 0) {
         if (var18 != false) {
            var22 = (BindSetting)var5;
            if (var4 == 0) {
               break label232;
            }

            if (var5 == false) {
               var22 = var6.Rusherhack$284;
               if (var4 != 0) {
                  if (!var6.Rusherhack$284) {
                     int var14 = InventoryUtils.getSelectedHotbarSlot();
                     var6.RusherhackImpl31 = var14;
                  }

                  var22 = var7;
               }

               InventoryUtils.setHotbarSlot((int)var22);
               int var15 = 4 ^ 5;
               var6.Rusherhack$284 = (var15 != 0);
            }
         }

         var22 = var6.C_0299;
         Boolean var10006 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      label225:
      if (var4 != 0) {
         label223:
         if (var22 != 0) {
            var22 = (BindSetting)var5;
            if (var4 != 0) {
               if (var5 == false) {
                  var22 = var6.Rusherhack$47;
                  Boolean var26 = (Boolean)Setting.getValue();
                  boolean var31 = Boolean.booleanValue();
                  if (var4 == 0) {
                     break label225;
                  }

                  if (!var31) {
                     break label223;
                  }
               }

               var22 = var8;
            }

            if (var4 == 0) {
               break label225;
            }

            if (var22 != 0) {
               EventPlayerUpdate.setPitch(90.0F);
            }
         }

         var22 = var18;
      }

      label210:
      if (var4 != 0) {
         label208:
         if (var22 != 0) {
            var22 = (BindSetting)var5;
            if (var4 != 0) {
               if (var5 == false) {
                  var22 = var6.Rusherhack$47;
                  Boolean var27 = (Boolean)Setting.getValue();
                  boolean var32 = Boolean.booleanValue();
                  if (var4 == 0) {
                     break label210;
                  }

                  if (!var32) {
                     break label208;
                  }
               }

               var22 = var6.Ż;
               Integer var33 = (Integer)Setting.getValue();
               Timer.ticksPassed(Integer.intValue());
            }

            if (var4 == 0) {
               break label210;
            }

            if (var22 != 0) {
               class_1268 var16 = class_1268.field_5808;
               class_636.method_2919(Globals.mc.field_1724, var16);
               Timer.reset();
            }
         }

         var22 = var18;
      }

      label194:
      if (var4 != 0) {
         if (var22 != 0) {
            var22 = var6.Rusherhack$47;
            Boolean var28 = (Boolean)Setting.getValue();
            boolean var34 = Boolean.booleanValue();
            if (var4 == 0) {
               break label194;
            }

            if (!var34) {
               return;
            }
         }

         var22 = var6.Rusherhack$284;
      }

      if (var4 != 0) {
         if (var22 == 0) {
            return;
         }

         var22 = 3 & 4;
      }

      InventoryUtils.setHotbarSlot(var6.RusherhackImpl31);
      boolean var10008 = true;
      Object var17 = var22;
      var6.Rusherhack$284 = (boolean)var17;
   }

   public Module_150758() {
      Module_150758 var4 = this;
      this(StringUtils.$("\u0017\u0005\"\u0010\u0004\u00174"), org.rusherhack.client.impl.render.RenderImpl3.Ǥ("\rF=\u00151A=X+\u0015>T+A=G"), ModuleCategory.PLAYER);
      String var10004 = StringUtils.$("\u0015\u0001=\u0005(");
      int var10005 = 3 ^ 3;
      int var10007 = 1;
      Integer var12 = var10005;
      int var10006 = 3 & 4;
      int var10008 = 1;
      Integer var15 = var10006;
      int var10009 = 1;
      var4.r = new NumberSetting<>(var10004, var12, var15, 3);
      String var10003 = org.rusherhack.client.impl.render.RenderImpl3.Ǥ("b0\\,P4\\+A");
      int var8 = 5 >> 3;
      boolean var16 = true;
      class_1792[] var9 = new class_1792[var8];
      boolean var17 = true;
      var4.Module_B25C0B = new ItemListSetting(var10003, var9);
      AutoEat.Ō();
      String var18 = StringUtils.$("\u0014<\u0001");
      var10009 = 4 ^ 5;
      var4.C_023F = new BooleanSetting(var18, true ^ true);
      String var19 = org.rusherhack.client.impl.render.RenderImpl3.Ǥ("e1A;]");
      var10007 = 2 & 5;
      int var32 = 1;
      var4.C_0299 = new BooleanSetting(var19, Boolean.valueOf((var10007 != 0)));
      var4.Rusherhack$65 = new BindSetting(StringUtils.$("\u0005\f#\u000b&"), NullKey.INSTANCE);
      var10004 = org.rusherhack.client.impl.render.RenderImpl3.Ǥ("f1Y=[,a0G7B");
      int var13 = 2 & 5;
      int var24 = 1;
      (new BooleanSetting(var10004, Boolean.valueOf((var13 != 0)))).Rusherhack$47 = BooleanSetting.setVisibility(() -> {
         if (Setting.getValue() != NullKey.INSTANCE) {
            int var1 = 4 ^ 5;
            return true ^ true;
         } else {
            boolean var10003x = true;
            return false;
         }
      });
      Module_150758 var3 = var4;
      var4.Ż = new Timer();
      HashSet.clear();
      class_7922.forEach(
         var0 -> {
            class_2248 var4x = var0;
            int var10000 = AutoEat.Rusherhack$107();
            Object var14x = 5 >> 2;
            int var3x = var10000;

            label34: {
               try {
                  var15x = var4x;
                  Object var9x = null;
                  Object var10x = null;
                  Object var11x = null;
                  Object var12x = null;
                  boolean var10001 = class_2248.method_55766((class_2680)null, (class_1937)var12x, (class_2338)var11x, (class_1657)var10x, (class_3965)var9x)
                     .equals(class_1269.field_5811);
                  if (var3x == 0) {
                     break label34;
                  }

                  if (var10001) {
                     var10001 = ((3 ^ 3) != 0);
                     boolean var10003x = true;
                     var14x = var10001;
                  }
               } catch (Throwable var13x) {
               }

               var15x = (class_2248)var14x;
            }

            if (var3x != 0 && var15x != false) {
               HashSet.add(var4x);
            }
         }
      );
      boolean var20 = true;
      Setting[] var11 = new Setting[3];
      boolean var21 = true;
      int var22 = 5 >> 3;
      var10008 = true;
      var11[var22] = var4.C_0299;
      var10008 = 3 >> 1;
      var11[3 >> 1] = var4.Rusherhack$65;
      boolean var30 = true;
      var11[2] = var4.Rusherhack$47;
      Setting.addSubSettings(var11);
      var24 = true;
      Setting[] var14 = new Setting[3];
      var24 = true;
      var24 = 3 ^ 3;
      var32 = true;
      var14[var24] = var4.r;
      var32 = 4 ^ 5;
      var14[4 ^ 5] = var4.Module_B25C0B;
      boolean var35 = true;
      var14[2] = var4.C_023F;
      Module.registerSettings(var14);
      RusherhackImpl5 var6 = new RusherhackImpl5(StringUtils.$("7\u0005\"\u0010$\u00174"), org.rusherhack.client.impl.render.RenderImpl3.Ǥ("\\,P5F"));
      if (var3 == false) {
         Configuration.getFile();
         if (!File.exists()) {
            return;
         }

         JsonConfiguration.read(var6);
      }

      JsonConfigurationImpl.ɖ();
      Iterator var7 = List.iterator();

      while (Iterator.hasNext()) {
         Rusherhack$160 var5 = (Rusherhack$160)Iterator.next();
         ListSetting.add(Rusherhack$160.ɗ());
      }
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
