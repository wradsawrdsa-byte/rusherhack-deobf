package org.rusherhack.client;

import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_3610;
import net.minecraft.class_638;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.entity.IMixinEntity;

public final class GlobalsImpl2 implements Globals {
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static class_243 Ʊ(class_243 var0, class_243 var1, class_1309 var2, int var3) {
      int var6 = B.Ũ();
      class_243 var10000 = var0;
      var0 = var1;
      if (var6 != 0) {
         var1 = var0;
         int var10001 = 5 >> 2;
         int var10003 = 5 >> 2;
         label236:
         if (var3 >= var10001) {
            double var46 = class_243.method_1027();
            double var10002 = 1.0E-5;
            if (var6 != 0) {
               if (var46 < 1.0E-5) {
                  break label236;
               }

               var46 = var0.field_1352 * var0.field_1352 + var0.field_1350 * var0.field_1350;
               var10002 = var0.field_1352 * var0.field_1352 + var0.field_1350 * var0.field_1350;
            }

            double var7;
            label226: {
               var7 = var10002;
               double var55;
               var10001 = (var55 = var46 - 0.001) == 0.0 ? 0 : (var55 < 0.0 ? -1 : 1);
               if (var6 != 0) {
                  if (var10001 > 0) {
                     var10001 = 2 ^ 3;
                     var10003 = 2 ^ 3;
                     break label226;
                  }

                  var10001 = 0;
               }

               boolean var48 = true;
            }

            int var9 = var10001;
            double var10 = 0.0;
            double var12 = 0.0;
            if (var9 != 0) {
               double var14 = Math.sqrt(var7);
               var10 = var0.field_1352 / var14;
               var12 = var0.field_1350 / var14;
            }

            class_238 var40 = class_1309.method_5829();
            class_238 var15 = class_238.method_997(class_243.method_1020(class_1309.method_73189()));
            var0 = var0;

            Object var10005;
            label216: {
               try {
                  int var10007 = 1;
                  int var17 = 0;

                  while (var17 < var3) {
                     var10005 = var0;
                     if (var6 == 0) {
                        return var0;
                     }

                     if (var6 != 0) {
                        if (class_243.method_1027() < 1.0E-5) {
                           break label216;
                        }

                        class_1309.method_5857(var15);
                        IMixinEntity.callCollide(var0);
                     }

                     class_243 var16;
                     class_243 var18;
                     label192: {
                        var18 = var0;
                        var16 = class_243.method_1019(var18);
                        var15 = class_238.method_997(var18);
                        double var56;
                        var10007 = (var56 = var18.field_1351 - var0.field_1351) == 0.0 ? 0 : (var56 < 0.0 ? -1 : 1);
                        label191:
                        if (var6 != 0) {
                           if (var10007 != 0) {
                              double var57;
                              var10007 = (var57 = var0.field_1351 - 0.0) == 0.0 ? 0 : (var57 < 0.0 ? -1 : 1);
                              if (var6 == 0) {
                                 break label191;
                              }

                              if (var10007 < 0) {
                                 var10007 = 5 >> 2;
                                 int var10009 = 5 >> 2;
                                 break label192;
                              }
                           }

                           var10007 = 0;
                        }

                        boolean var54 = true;
                     }

                     int var19;
                     double var23;
                     double var25;
                     double var27;
                     double var29;
                     class_2680 var52;
                     label210: {
                        var19 = var10007;
                        class_2338 var20;
                        class_2338 var51 = var20 = class_2338.method_49637(var16.field_1352, var15.field_1322, var16.field_1350);
                        var7 = var18.field_1352;
                        Object var21 = var18.field_1351;
                        var23 = var18.field_1350;
                        GlobalsImpl3.Ɛ(var51);
                        class_638 var10008 = class_2680.method_27852(class_2246.field_10343);
                        if (var6 != 0) {
                           if (var10008 != false) {
                              var7 *= 0.25;
                              var21 *= 0.05;
                              var23 *= 0.25;
                              var27 = 1.0;
                              var29 = 0.0;
                              var25 = 1.0;
                              var52 = (class_2680)var21;
                              break label210;
                           }

                           var10008 = Globals.mc.field_1687;
                           class_638.method_8316(var20);
                           class_3610.method_15769();
                        }

                        if (var10008 == false) {
                           var25 = 0.8;
                           var27 = 0.8;
                           var29 = 0.02;
                           var52 = (class_2680)var21;
                        } else {
                           var27 = 0.98;
                           var29 = 0.08;
                           if (var19 != 0) {
                              var52 = GlobalsImpl3.Ɛ(class_2338.method_49637(var16.field_1352, var15.field_1322 - 0.1, var16.field_1350));
                              class_2680.method_26204();
                              var25 = class_2248.method_9499() * 0.91;
                           } else {
                              var25 = 0.91;
                              var52 = (class_2680)var21;
                           }
                        }
                     }

                     double var42 = (var52 - var29) * var27;
                     var7 *= var25;
                     var23 *= var25;
                     label204:
                     if (var6 != 0) {
                        if (var9 != 0) {
                           double var31 = var19 != 0 ? 0.1 : 0.02;
                           var7 += var10 * var31;
                           double var53 = var23 + var12 * var31;
                           if (var6 != 0) {
                              var23 = var53;
                              var53 = var19 != 0 ? 0.28 : 0.25;
                           }

                           var25 = var53;
                           if (var6 == 0) {
                              break label204;
                           }

                           if ((var27 = Math.sqrt(var7 * var7 + var23 * var23)) > var25) {
                              var7 = var7 / var27 * var25;
                              var23 = var23 / var27 * var25;
                           }
                        }

                        var17++;
                        var0 = new class_243(var7, var42, var23);
                     }

                     if (var6 == 0) {
                        break;
                     }
                  }
               } catch (Throwable var34) {
                  class_1309.method_5857(var40);
                  throw var2;
               }

               var10005 = var2;
            }

            class_1309.method_5857(var40);
            return (class_243)var10005;
         }

         var10000 = var1;
      }

      return var10000;
   }

   public static class_243 ύ(class_243 var0, class_1309 var1, int var2) {
      class_1309 var12 = var1;
      class_243 var10002 = class_1309.method_18798();
      int var9 = var2;
      class_1309 var10 = var12;
      class_243 var11 = var10002;
      return Ʊ((class_243)var12, var11, var10, var9);
   }

   public static class_243 Rusherhack$99(class_1309 var0, int var1) {
      int var10 = var1;
      class_1309 var11 = var0;
      class_243 var10001 = class_1309.method_73189();
      int var8 = var10;
      class_1309 var9 = var11;
      return ύ(var10001, var9, var8);
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
