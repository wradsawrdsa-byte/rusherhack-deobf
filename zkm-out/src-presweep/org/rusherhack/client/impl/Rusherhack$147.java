package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.class_10799;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_2248;
import net.minecraft.class_2480;
import net.minecraft.class_2960;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_465;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.Globals;
import org.rusherhack.core.setting.Setting;

public abstract class Rusherhack$147 extends RusherhackImpl33 {
   private static final Map f = new HashMap(13);

   public abstract List<class_1799> ի();

   @Override
   public void Rusherhack$103(class_332 var1, Matrix3x2fStack var2, double var3, double var5, double var7, double var9) {
      Rusherhack$147 var20 = this;
      int var10000 = RusherhackImpl33.Ӆ();
      var7 -= var3;
      int var13 = var10000;
      var9 -= var5;
      Matrix3x2fStack.pushMatrix();
      Matrix3x2fStack.translate((float)var3, (float)var5);
      RusherhackImpl33.RusherhackImpl14();
      Matrix3x2fStack.scale((float)var20, RusherhackImpl33.RusherhackImpl14());
      if (ResizeableHudElementImpl2.Rusherhack$132 != null) {
         int var14 = C_00AA();
         int var10009 = 3 & 4;
         boolean var10011 = true;
         int var10010 = 2 & 5;
         boolean var10012 = true;
         boolean var10014 = true;
         boolean var10015 = true;
         boolean var10017 = true;
         boolean var10018 = true;
         int var25 = var14;
         int var26 = 66;
         int var27 = 176;
         int var28 = 66;
         int var29 = 176;
         float var30 = 0.0F;
         float var31 = 0.0F;
         int var32 = var10010;
         int var33 = var10009;
         class_2960 var34 = ResizeableHudElementImpl2.Rusherhack$132;
         class_332.method_25291(class_10799.field_56883, var34, var33, var32, var31, var30, var29, var28, var27, var26, var25);
      }

      class_1799 var63 = null;
      List var15 = ի();
      int var10006 = 2 & 5;
      int var10008 = 1;
      int var16 = var10006;

      Module_1A2A56 var68;
      label205: {
         while (true) {
            Matrix3x2fStack var67;
            if (var15 < List.size()) {
               boolean var81 = true;
               int var17 = var16 / 9;
               var81 = true;
               int var10007 = var16 % 9;
               var81 = true;
               int var65 = var10007 * 18;
               var81 = true;
               int var18 = var65 + 8;
               var81 = true;
               int var66 = var17 * 18;
               var81 = true;
               var17 = var66 + 7;
               var67 = (int)var7;
               if (var13 != 0) {
                  int var89 = 4 ^ 5;
                  var10008 = var18 - (4 ^ 5);
                  label186:
                  if (var13 != 0) {
                     if (var67 >= var10008) {
                        var67 = (int)var7;
                        int var90 = 1;
                        var10008 = var18 + 16;
                        if (var13 == 0) {
                           break label186;
                        }

                        if (var67 <= var10008) {
                           var67 = (int)var9;
                           var90 = 4 ^ 5;
                           var10008 = var17 - (4 ^ 5);
                           if (var13 == 0) {
                              break label186;
                           }

                           if (var67 >= var10008) {
                              var67 = (int)var9;
                              boolean var92 = true;
                              var10008 = var17 + 16;
                              if (var13 == 0) {
                                 break label186;
                              }

                              if (var67 <= var10008) {
                                 var67 = 2 ^ 3;
                                 int var75 = 2 ^ 3;
                                 break label186;
                              }
                           }
                        }
                     }

                     var67 = false;
                     boolean var73 = true;
                  }

                  Matrix3x2fStack var19 = var67;
                  class_1799 var60 = (class_1799)List.get(var16);
                  var10008 = (int)var19;
                  if (var13 != 0) {
                     if (var19 != false) {
                        var63 = var60;
                        boolean var99 = true;
                        var89 = var18 - 4;
                        boolean var100 = true;
                        int var97 = var17 - 4;
                        var100 = true;
                        boolean var10016 = true;
                        int var35 = 24;
                        int var36 = 24;
                        int var37 = var97;
                        int var38 = var89;
                        class_2960 var39 = class_465.field_54268;
                        class_332.method_52706(class_10799.field_56883, var39, var38, var37, var36, var35);
                     }

                     var10008 = (int)var20.C_04C4.ˢ;
                     Boolean var76 = (Boolean)Setting.getValue();
                     Boolean.booleanValue();
                  }

                  label170:
                  if (var13 != 0) {
                     if (var10008 != 0) {
                        var10008 = (int)var60;
                        int var77 = class_1799.method_7947();
                        if (var13 == 0) {
                           break label170;
                        }

                        if (var77 == 0) {
                           boolean var98 = true;
                           class_1799.method_7939(69);
                        }
                     }

                     var10008 = (int)var60;
                     class_1799.method_7960();
                  }

                  label212: {
                     if (var13 != 0) {
                        if (var10008 != 0 && var13 != 0) {
                           break label212;
                        }

                        var10008 = (int)var20.C_04C4.Ǵ;
                        Boolean var78 = (Boolean)Setting.getValue();
                        Boolean.booleanValue();
                     }

                     label156:
                     if (var13 != 0) {
                        if (var10008 != 0) {
                           var10008 = (int)var20.C_04C4.č;
                           Boolean var79 = (Boolean)Setting.getValue();
                           var81 = Boolean.booleanValue();
                           if (var13 == 0) {
                              break label156;
                           }

                           if (var81) {
                              double var10013 = var18;
                              double var40 = var17;
                              double var42 = var10013;
                              class_1799 var43 = var60;
                              boolean var94 = Module_1A2A56.Rusherhack$115(var1, var43, var42, var40);
                              if (var13 == 0) {
                                 break label156;
                              }

                              if (var94 && var13 != 0) {
                                 break label212;
                              }
                           }
                        }

                        var10008 = (int)var1;
                        int var44 = var17;
                        int var45 = var18;
                        class_332.method_51427(var60, var45, var44);
                        Object var46 = null;
                        int var47 = var17;
                        int var48 = var18;
                        class_1799 var49 = var60;
                        class_332.method_51432(Globals.mc.field_1772, var49, var48, var47, (String)var46);
                        Boolean var95 = (Boolean)Setting.getValue();
                        Boolean.booleanValue();
                     }

                     if (var13 == 0) {
                        continue;
                     }

                     if (var10008 != 0) {
                        Boolean var80 = (Boolean)Setting.getValue();
                        var81 = Boolean.booleanValue();
                        if (var13 == 0) {
                           continue;
                        }

                        if (var81) {
                           boolean var96 = class_2248.method_9503(class_1799.method_7909()) instanceof class_2480;
                           if (var13 == 0) {
                              continue;
                           }

                           if (var96) {
                              int var50 = var17;
                              int var51 = var18;
                              class_332 var52 = var1;
                              Module_1A2A56.ɖ(var60, var52, var51, var50);
                           }
                        }
                     }
                  }

                  var16++;
                  continue;
               }
            } else {
               var67 = var2;
               Matrix3x2fStack.popMatrix();
               if (var13 == 0) {
                  return;
               }

               if (var63 == null) {
                  break;
               }

               class_1799.method_7960();
            }

            if (var13 != 0) {
               if (var67 != false) {
                  break;
               }

               var68 = var20.C_04C4;
               if (var13 == 0) {
                  break label205;
               }

               var67 = var20.C_04C4.Ū;
            }

            if (var67 == false) {
               int var53 = 3 >> 1;
               var20.C_04C4.Ū = (var53 != 0);
               class_1799 var54 = var63;
               var20.C_04C4.Ӈ = var54;
               Matrix3x2fStack.pushMatrix();
               Matrix3x2fStack.translate(0.0F, 0.0F);
               int var102 = (int)(var3 + var7);
               int var55 = (int)(var5 + var9);
               int var56 = var102;
               class_1799 var57 = var63;
               Module_1A2A56.RusherhackImpl55(var1, var57, var56, var55);
               Matrix3x2fStack.popMatrix();
               var102 = 3 ^ 3;
               boolean var104 = true;
               int var58 = var102;
               var20.C_04C4.Ū = (var58 != 0);
            }
            break;
         }

         var68 = var20.C_04C4;
      }

      Object var59 = null;
      var68.Ӈ = (class_1799)var59;
   }

   @Override
   public int method_32661(class_327 var1) {
      Rusherhack$147 var2 = this;
      float var10000 = 66.0F;
      int var10001 = (int)(var2 * RusherhackImpl33.RusherhackImpl14());
      int var10004 = 4 ^ 5;
      return var10001 + (4 ^ 5);
   }

   @Override
   public int method_32664(class_327 var1) {
      Rusherhack$147 var2 = this;
      float var10000 = 176.0F;
      return (int)(var2 * RusherhackImpl33.RusherhackImpl14());
   }

   public int C_00AA() {
      return Color.getRGB();
   }

   public Rusherhack$147(Module_1A2A56 var1, Predicate var2) {
      Predicate var3 = var2;
      Rusherhack$147 var4 = this;
      var4.C_04C4 = var1;
      this(var3);
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }
}
