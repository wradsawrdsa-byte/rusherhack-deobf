package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_1667;
import net.minecraft.class_1676;
import net.minecraft.class_1684;
import net.minecraft.class_2338;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_3855;
import net.minecraft.class_3965;
import net.minecraft.class_746;
import org.rusherhack.client.api.accessors.entity.IMixinAbstractArrow;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;

public final class Module_EA4702 extends ToggleableModule {
   private final BooleanSetting ResizeableHudElementImpl5;
   private final BooleanSetting Ѩ;
   private final BooleanSetting Module_8131F5;
   private final BooleanSetting Module_C8F3C2;
   private final BooleanSetting C_0299;
   private final BooleanSetting RusherhackImpl41;
   private final BooleanSetting ArgImpl13;
   private final BooleanSetting Ӓ;
   private final NumberSetting<Integer> ņ;
   private final ColorSetting Ն;
   private final C_0207 Rusherhack$155;
   private final BooleanSetting TextHudElementImpl13;
   private final BooleanSetting C_00DC;
   private static final Map e = new HashMap(13);

   public Module_EA4702() {
      super(
         Scrollbar.$("\u001aN/V+_:S<U+O"),
         BlockReference.$("\u0013\u001c6\u0019$N6N;\u00079\u000bw\u001a8N \u00062\u001c2N'\u001c8\u00042\r#\u0007;\u000b$N \u0007;\u0002w\u00026\u00003@"),
         ModuleCategory.RENDER
      );
      String var10016 = Scrollbar.$("\u001eN+X'_:U!R");
      int var10019 = 2 ^ 3;
      this.ResizeableHudElementImpl5 = new BooleanSetting(var10016, true ^ true);
      String var10015 = BlockReference.$("\u0018\u001a?\u000b%\u001d");
      int var10018 = 2 ^ 3;
      this.ArgImpl13 = new BooleanSetting(var10015, true ^ true);
      C_0207 var10012 = new C_0207();
      int var10014 = 1;
      int var10013 = 5 >> 3;
      boolean var53 = true;
      var10014 = 3 >> 2;
      int var57 = 5 >> 2;
      int var58 = 5 >> 3;
      int var62 = 1;
      int var10017 = 3 ^ 3;
      boolean var64 = true;
      C_0207 var45 = C_0207.ό((var57 != 0), (var10013 != 0), (var10014 != 0), (var58 != 0), (var10017 != 0));
      var10014 = 3 ^ 3;
      boolean var59 = true;
      var45.Rusherhack$155 = C_0207.Ѷ((var10014 != 0));
      var10015 = Scrollbar.$("\u000fU<~!N Y");
      var62 = 4 ^ 5;
      var10012.Module_C8F3C2 = new BooleanSetting(var10015, true ^ true);
      String var51 = BlockReference.$("\u0016\u001c%\u0001 \u001d");
      var10017 = 2 ^ 3;
      this.Module_8131F5 = new BooleanSetting(var51, true ^ true);
      String var46 = Scrollbar.$("z'N+^/P\"O");
      int var60 = 3 >> 1;
      this.C_0299 = new BooleanSetting(var46, Boolean.valueOf((3 >> 1 != 0)));
      String var40 = BlockReference.$("\u0007\u000b6\u001c;\u001d");
      int var56 = 3 & 5;
      this.Ӓ = new BooleanSetting(var40, true & true);
      String var10011 = Scrollbar.$("~!K\nN/K");
      int var41 = 2 & 5;
      boolean var52 = true;
      this.Ѩ = new BooleanSetting(var10011, Boolean.valueOf((var41 != 0)));
      String var10010 = BlockReference.$("\u0003\u000f%\t2\u001a");
      var10013 = 5 >> 2;
      this.TextHudElementImpl13 = new BooleanSetting(var10010, Boolean.valueOf((5 >> 2 != 0)));
      String var10009 = Scrollbar.$("\bU\"P");
      int var42 = 4 ^ 5;
      this.RusherhackImpl41 = new BooleanSetting(var10009, true ^ true);
      String var10008 = BlockReference.$("!\"\u001a;\u00079\u000b");
      int var38 = 3 >> 1;
      this.C_00DC = new BooleanSetting(var10008, Boolean.valueOf((3 >> 1 != 0)));
      String var10007 = Scrollbar.$("k'X:T");
      boolean var29 = true;
      Integer var21 = 2;
      int var39 = 2 ^ 3;
      Integer var27 = 2 ^ 3;
      boolean var43 = true;
      this.ņ = new NumberSetting<>(var10007, var21, var27, 5);
      String var10006 = BlockReference.$("-8\u00028\u001c");
      boolean var30 = true;
      int var7 = 64;
      this.Ն = new ColorSetting(var10006, ColorUtils.transparency(Color.CYAN, var7));
      int var10005 = 1;
      Setting[] var10003 = new Setting[3];
      var10005 = true;
      var10005 = 3 >> 2;
      boolean var15 = true;
      var10003[var10005] = this.Module_8131F5;
      int var16 = 4 ^ 5;
      var10003[4 ^ 5] = this.C_0299;
      boolean var17 = true;
      var10003[2] = this.Ӓ;
      Setting.addSubSettings(var10003);
      boolean var11 = true;
      Setting[] var10004 = new Setting[2];
      boolean var12 = true;
      int var13 = 3 ^ 3;
      boolean var22 = true;
      var10004[var13] = this.RusherhackImpl41;
      int var23 = 4 ^ 5;
      var10004[4 ^ 5] = this.C_00DC;
      Setting.addSubSettings(var10004);
      int var18 = 5 >> 2;
      Setting[] var10 = new Setting[5 >> 2];
      boolean var19 = true;
      int var20 = 5 >> 3;
      boolean var28 = true;
      var10[var20] = this.Rusherhack$155;
      Setting.addSubSettings(var10);
      boolean var24 = true;
      Setting[] var14 = new Setting[7];
      boolean var25 = true;
      int var26 = 2 & 5;
      boolean var31 = true;
      var14[var26] = this.ResizeableHudElementImpl5;
      int var32 = 4 ^ 5;
      var14[4 ^ 5] = this.ArgImpl13;
      boolean var33 = true;
      var14[2] = this.Module_C8F3C2;
      boolean var34 = true;
      var14[3] = this.Ѩ;
      boolean var35 = true;
      var14[4] = this.TextHudElementImpl13;
      boolean var36 = true;
      var14[5] = this.ņ;
      boolean var37 = true;
      var14[6] = this.Ն;
      Module.registerSettings(var14);
   }

   @Subscribe
   private void j(EventRender3D var1) {
      Module_EA4702 var5 = this;
      Ͱ.Շ();
      IRenderer3D var12 = EventRender3D.getRenderer();
      EventRender3D var4 = var1;
      ColorSetting.getValue();
      int var13 = Color.getRGB();
      ColorSetting.getValue();
      int var7 = ColorUtils.transparency(Color.getRGB(), 1.0F);
      IRenderer3D.begin(EventRender3D.getMatrixStack());
      Integer var10009 = (Integer)Setting.getValue();
      IRenderer3D.setLineWidth(Integer.intValue());
      WorldUtils.getEntities();
      Iterator var35 = List.iterator();

      label221:
      while (Iterator.hasNext()) {
         class_1297 var42;
         label226: {
            class_1297 var8;
            boolean var10013 = (var8 = (class_1297)Iterator.next()) instanceof class_1676;
            if (var4 != null) {
               if (var10013) {
                  class_1676 var9 = (class_1676)var8;
                  Boolean var43 = (Boolean)Setting.getValue();
                  Module_EA4702 var44 = Boolean.booleanValue();
                  if (var4 != null) {
                     if (var44 == false) {
                        continue;
                     }

                     var44 = var5;
                     a(var9);
                  }

                  if (var44 == false) {
                     continue;
                  }

                  boolean var49 = true;
                  int var18 = 100;
                  org.rusherhack.client.Rusherhack$48 var40;
                  if (var4 != null && (var40 = org.rusherhack.client.GlobalsImpl10.з(var9, var18)) == null) {
                     continue;
                  }

                  List var41 = org.rusherhack.client.Rusherhack$48.Rusherhack$43();
                  Object var46 = 3 ^ 3;
                  var49 = true;
                  List var47 = (List)var46;

                  while (true) {
                     List var34 = var47;

                     while (true) {
                        if (!(var41 < List.size())) {
                           continue label221;
                        }

                        label142: {
                           label141: {
                              var47 = var41;
                              class_243 var38 = (class_243)List.get((int)var34);
                              if (var4 != null) {
                                 int var52 = List.size();
                                 int var58 = 3 >> 1;
                                 var52 -= 3 >> 1;
                                 if (var4 == null || var4 == null) {
                                    break;
                                 }

                                 if (var41 != var52) {
                                    break label141;
                                 }

                                 class_243 var57 = class_243.method_1031(0.0, 0.1, 0.0);
                                 int var19 = var7;
                                 class_243 var20 = var57;
                                 IRenderer3D.drawLine(var38, var20, var19);
                              }

                              if (var4 != null) {
                                 break label142;
                              }
                           }

                           int var59 = 4 ^ 5;
                           class_243 var55 = (class_243)List.get(var34 + (4 ^ 5));
                           int var21 = var7;
                           class_243 var22 = var55;
                           IRenderer3D.drawLine((class_243)var41, var22, var21);
                        }

                        var34++;
                     }
                  }
               }

               var42 = var8;
               if (var4 == null) {
                  break label226;
               }

               var10013 = var8 instanceof class_1309;
            }

            if (!var10013) {
               continue;
            }

            var42 = var8;
         }

         class_1309 var39 = (class_1309)var42;
         Boolean var10014 = (Boolean)Setting.getValue();
         Setting var10015 = Boolean.booleanValue();
         if (var4 != null) {
            if (var10015 == false) {
               continue;
            }

            var10015 = var5.ArgImpl13;
            Boolean var10016 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         label208:
         if (var4 != null) {
            if (var10015 == false) {
               var10015 = var39 instanceof class_746;
               if (var4 == null) {
                  break label208;
               }

               if (var10015 == false) {
                  continue;
               }
            }

            var10015 = var5.ArgImpl13;
            Boolean var45 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         label231: {
            if (var4 != null) {
               if (var10015 == false) {
                  break label231;
               }

               var10015 = var5.Rusherhack$155;
               C_0207.f(var39);
            }

            if (var4 != null) {
               if (var10015 != false || var4 == null) {
                  break label231;
               }

               var10015 = var39 instanceof class_746;
            }

            if (var10015 == false) {
               continue;
            }
         }

         Boolean var10017 = (Boolean)Setting.getValue();
         boolean var10018 = Boolean.booleanValue();
         boolean var10021 = true;
         int var23 = 150;
         boolean var24 = var10018;
         org.rusherhack.client.Rusherhack$48 var10;
         if (var4 == null || (var10 = org.rusherhack.client.GlobalsImpl10.C_045C((class_1309)var10017, var24, var23)) != null) {
            List var11 = org.rusherhack.client.Rusherhack$48.Rusherhack$43();
            var10018 = (3 >> 2 != 0);
            boolean var10020 = true;
            List var10019 = var10018;

            label165:
            while (true) {
               for (List var32 = var10019; var11 < List.size(); var32++) {
                  label159: {
                     var10019 = var11;
                     class_243 var6 = (class_243)List.get((int)var32);
                     if (var4 != null) {
                        int var10022 = List.size();
                        int var10025 = 4 ^ 5;
                        var10022 -= 4 ^ 5;
                        if (var4 == null) {
                           continue label165;
                        }

                        if (var11 != var10022) {
                           break label159;
                        }

                        class_243 var10024 = class_243.method_1031(0.0, 0.1, 0.0);
                        int var25 = var7;
                        class_243 var26 = var10024;
                        IRenderer3D.drawLine(var6, var26, var25);
                     }

                     if (var4 != null) {
                        continue;
                     }
                  }

                  int var10026 = 2 ^ 3;
                  class_243 var10023 = (class_243)List.get(var32 + (2 ^ 3));
                  int var27 = var7;
                  class_243 var28 = var10023;
                  IRenderer3D.drawLine((class_243)var11, var28, var27);
               }

               class_239 var36;
               class_239 var51 = var36 = org.rusherhack.client.Rusherhack$48.Module_1ECB3E();
               if (var4 != null) {
                  if (!(var51 instanceof class_3965)) {
                     break;
                  }

                  var51 = var36;
               }

               class_3965 var33 = (class_3965)var51;
               Boolean var54 = (Boolean)Setting.getValue();
               if (!Boolean.booleanValue()) {
                  break;
               }

               class_2338 var37 = class_3965.method_17777();
               Boolean var60 = (Boolean)Setting.getValue();
               Boolean.booleanValue();
               BooleanSetting var10028 = var5.C_00DC;
               Boolean var10029 = (Boolean)Setting.getValue();
               boolean var10030 = Boolean.booleanValue();
               int var29 = var13;
               boolean var30 = var10030;
               Boolean var31 = var10029;
               IRenderer3D.drawBox((class_2338)var10028, var31, var30, var29);
               if (var4 == null) {
                  break label221;
               }
               break;
            }
         }
      }

      IRenderer3D.end();
   }

   private boolean a(class_1676 var1) {
      String var4 = Ͱ.Շ();
      class_1676 var6 = var1;
      boolean var10000 = var6 instanceof class_1667;
      if (var4 != null) {
         if (var10000) {
            class_1667 var5 = (class_1667)var6;
            Boolean var8 = (Boolean)Setting.getValue();
            boolean var9 = Boolean.booleanValue();
            if (var4 != null) {
               if (var9) {
                  IMixinAbstractArrow var10 = (IMixinAbstractArrow)var5;
                  boolean var10003 = IMixinAbstractArrow.rh_invokeIsInGround();
                  if (var4 == null) {
                     return (boolean)var10;
                  }

                  if (!var10003) {
                     int var10005 = 3 & 5;
                     return true & true;
                  }
               }

               var9 = false;
               boolean var10004 = true;
            }

            return var9;
         }

         var10000 = var6 instanceof class_3855;
      }

      if (var4 != null) {
         if (var10000) {
            Boolean var7 = (Boolean)Setting.getValue();
            return Boolean.booleanValue();
         }

         var10000 = var6 instanceof class_1684;
      }

      if (var4 != null) {
         if (var10000) {
            Boolean var10001 = (Boolean)Setting.getValue();
            return Boolean.booleanValue();
         }

         var10000 = false;
         boolean var10002 = true;
      }

      return var10000;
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
