package org.rusherhack.client;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_1536;
import net.minecraft.class_1542;
import net.minecraft.class_1667;
import net.minecraft.class_1675;
import net.minecraft.class_1676;
import net.minecraft.class_1682;
import net.minecraft.class_1753;
import net.minecraft.class_1764;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3486;
import net.minecraft.class_3532;
import net.minecraft.class_3610;
import net.minecraft.class_3959;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_9278;
import net.minecraft.class_9334;
import net.minecraft.class_9473;
import net.minecraft.class_9779;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.entity.IMixinThrowableProjectile;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.a;
import org.rusherhack.core.setting.Setting;

public final class GlobalsImpl10 implements Globals {
   private static final Map d = new HashMap(13);

   public static Rusherhack$48 ҝ(class_1309 var0, int var1) {
      float var22 = class_3532.method_15362(-class_1309.method_36454() * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var6 = class_3532.method_15374(-class_1309.method_36454() * (float) (Math.PI / 180.0) - (float) Math.PI);
      float var7 = -class_3532.method_15362(-class_1309.method_36455() * (float) (Math.PI / 180.0));
      float var8 = class_3532.method_15374(-class_1309.method_36455() * (float) (Math.PI / 180.0));
      class_310.method_61966();
      int var10009 = 3 & 5;
      class_1309.method_5836(class_9779.method_60637(true & true));
      class_243 var9 = class_243.method_1023(var6 * 0.3, 0.0, var22 * 0.3);
      class_243 var23 = new class_243(-var6, class_3532.method_15363(-(var8 / var7), -5.0F, 5.0F), -var22);
      GlobalsImpl11.Ĳ();
      class_243 var24 = class_243.method_1021(var23 / class_243.method_1033() + 0.5);
      double var4 = 0.6;
      ArrayList var26 = new ArrayList();
      List.add(class_243.method_1019(class_243.method_18805(0.25, 0.25, 0.25)));
      class_239 var27 = null;
      class_1536 var28 = new class_1536(class_1299.field_6103, Globals.mc.field_1687);
      Object var10014 = 3 & 4;
      boolean var10016 = true;
      Object var10 = var10014;
      Rusherhack$48 var10013 = (Rusherhack$48)var10;

      while (var10013 < var1) {
         class_2338 var11 = WorldUtils.getBlockPos(var9);
         var10013 = Globals.mc.field_1687;
         class_3610 var12 = class_638.method_8316(var11);
         float var13 = 0.0F;
         int var10015 = class_3610.method_15767(class_3486.field_15517);
         if (var4 != false) {
            if (var10015 != 0) {
               class_2338 var20 = var11;
               var13 = class_3610.method_15763(Globals.mc.field_1687, var20);
            }

            float var32;
            var10015 = (var32 = var13 - 0.0F) == 0.0F ? 0 : (var32 < 0.0F ? -1 : 1);
         }

         if (var10015 > 0) {
            double var14;
            label59: {
               double var30 = var9.field_1351 + var24.field_1351;
               double var31 = Math.abs(var14 = var11 - class_2338.method_10264() - var13);
               double var10017 = 0.01;
               if (var4 != false) {
                  if (!(var31 < 0.01)) {
                     break label59;
                  }

                  var31 = var14;
                  var10017 = Math.signum(var14) * 0.1;
               }

               var14 = var31 + var10017;
            }

            var24 = new class_243(var24.field_1352 * 0.9, var24.field_1351 - var14 * 0.5 * 0.2, var24.field_1350 * 0.9);
         }

         class_1536.method_33574(var9);
         class_1536.method_18799((class_243)var28);
         Predicate var21 = var0x -> {
            int var3 = GlobalsImpl11.Ĳ();
            boolean var10001 = class_1297.method_49108();
            if (var3 != 0) {
               label30:
               if (!var10001) {
                  boolean var10002 = class_1297.method_5805();
                  if (var3 != 0) {
                     if (var10002) {
                        var10002 = var0x instanceof class_1542;
                        if (var3 == 0) {
                           return var10002;
                        }

                        if (var10002) {
                           break label30;
                        }
                     }

                     var10002 = false;
                     boolean var10004 = true;
                  }

                  return var10002;
               }

               var10001 = true;
               boolean var10003 = true;
            }

            return var10001;
         };
         var27 = class_1675.method_49997((class_1297)var24, var21);
         if (class_239.method_17783() != class_240.field_1333) {
            List.add(class_239.method_17784());
            return new Rusherhack$48(var26, var27);
         }

         var9 = class_243.method_1019(var24);
         boolean var10020 = class_3610.method_15767(class_3486.field_15517);
         if (var4 != false) {
            if (!var10020) {
               class_243 var25 = class_243.method_1031(0.0, -0.03, 0.0);
            }

            var24 = class_243.method_1021(0.92);
            var10++;
            List.add(var9);
         }
      }

      var10013 = new Rusherhack$48(var26, var27);
      if (var4 == false) {
         Setting.Ǭ(!Setting.ResizeableWindowImpl3());
      }

      return var10013;
   }

   public static Rusherhack$48 з(class_1676 var0, int var1) {
      double var5;
      C_0257 var7;
      label22: {
         class_1676 var8 = var0;
         int var10000 = GlobalsImpl11.Ĳ();
         var5 = 0.0;
         var7 = C_0257.OTHER;
         int var4 = var10000;
         boolean var21 = var8 instanceof class_1682;
         if (var4 != 0) {
            if (var21) {
               var0 = (class_1682)var8;
               var5 = IMixinThrowableProjectile.invokeGetGravity();
               var7 = C_0257.THROWN_ITEM;
               break label22;
            }

            var21 = var8 instanceof class_1667;
         }

         if (var21) {
            var5 = 0.05;
         }
      }

      class_243 var20 = class_1676.method_73189();
      class_243 var9 = class_1676.method_18798();
      C_0257 var14 = var7;
      double var15 = var5;
      int var17 = var1;
      class_243 var18 = var9;
      return ç(var20, var18, var17, var15, var14);
   }

   public static Rusherhack$48 C_045C(class_1309 var0, boolean var1, int var2) {
      int var5 = GlobalsImpl11.Վ();
      class_1309 var12 = var0;
      boolean var25 = var1;
      Rusherhack$27 var33;
      Rusherhack$27 var10000 = var33 = ƚ(var12, var25);
      if (var5 == 0) {
         if (var10000 == null) {
            return null;
         }

         var10000 = var33;
      }

      if (var10000.Module_B2AB97 == C_0257.FISHING_HOOK) {
         int var26 = var2;
         return ҝ(var12, var26);
      }

      double var7;
      double var9;
      float var11;
      float var13;
      label42: {
         label41: {
            class_310.method_61966();
            int var10004 = 3 >> 1;
            float var6 = class_9779.method_60637((3 >> 1 != 0));
            class_243 var34 = class_1309.method_5836(var6);
            var7 = var33.ӎ;
            var9 = var33.ҍ;
            var11 = var33.Ǆ;
            if (var5 == 0 && var12 instanceof class_746) {
               if (var5 != 0) {
                  break label41;
               }

               if (a.RusherhackImpl10()) {
                  break label41;
               }
            }

            var32 = class_1309.method_36454();
            var13 = class_1309.method_36455();
            break label42;
         }

         float[] var37 = a.Ώ();
         int var10006 = 3 ^ 3;
         boolean var10008 = true;
         var32 = var37[var10006];
         int var10007 = 4 ^ 5;
         var13 = var37[4 ^ 5];
      }

      class_243 var14 = new class_243(
         Math.cos(var32 / 180.0F * (float) Math.PI) * 0.20000000298023224, 0.1, Math.sin(var32 / 180.0F * (float) Math.PI) * 0.20000000298023224
      );
      class_243 var35 = class_243.method_1020(var14);
      double var15 = -Math.sin(var32 * (Math.PI / 180.0)) * Math.cos(var13 * (Math.PI / 180.0));
      double var17 = -Math.sin((var13 + var11) * (float) (Math.PI / 180.0));
      double var19 = Math.cos(var32 * (Math.PI / 180.0)) * Math.cos(var13 * (Math.PI / 180.0));
      new class_243(var15, var17, var19);
      class_243.method_1029();
      class_243 var36 = class_243.method_1021(var9);
      C_0257 var27 = var33.Module_B2AB97;
      double var28 = var7;
      int var30 = var2;
      class_243 var31 = var36;
      return ç(var35, var31, var30, var28, var27);
   }

   private static Rusherhack$27 ƚ(class_1309 var0, boolean var1) {
      class_1309 var14 = var0;
      Object var10000 = GlobalsImpl11.Վ();
      float var9 = 0.0F;
      Object var4 = var10000;
      class_1268[] var11;
      int var12 = (var11 = class_1268.values()).length;
      var10000 = 3 ^ 3;
      boolean var10002 = true;
      class_1309 var13 = (class_1309)var10000;

      double var5;
      double var7;
      C_0257 var10;
      while (true) {
         if (!(var10000 < var12)) {
            return null;
         }

         label293: {
            class_9473 var10001;
            label284: {
               class_1268 var21 = var11[var13];
               var10000 = var14;
               if (var4 == 0 && class_1309.equals(Globals.mc.field_1724) && var21 == class_1268.field_5810) {
                  var10001 = Globals.mc.field_1724;
                  class_1799 var24 = class_746.method_6047();
                  if (var4 != 0) {
                     break label284;
                  }

                  class_239 var20 = Globals.mc.field_1765;
                  if (GlobalsImpl7.EventImpl8(var24, var20) && var4 == 0) {
                     break label293;
                  }
               }

               var10001 = class_1309.method_5998(var21);
            }

            class_9473 var22 = var10001;
            class_9473 var25 = class_1799.method_31574(class_1802.field_8102);
            class_9278 var15;
            if (var4 == 0) {
               if (var25 != false) {
                  label268: {
                     var15 = 1.0F;
                     Object var10003 = class_1309.method_6115();
                     if (var4 == 0) {
                        if (var10003 != 0) {
                           var15 = class_1753.method_7722(class_1309.method_6048());
                           if (var4 == 0) {
                              break label268;
                           }
                        }

                        var10003 = var1;
                     }

                     if (var10003 != 0 && var4 == 0) {
                        break label293;
                     }
                  }

                  var5 = 0.05;
                  var7 = (double)var15 * 3.0;
                  var10 = C_0257.OTHER;
                  if (var4 == 0) {
                     break;
                  }
               }

               var25 = var22;
               class_1799.method_31574(class_1802.field_8399);
            }

            if (var4 == 0) {
               if (var25 != false) {
                  Object var28;
                  label252: {
                     label251: {
                        var10002 = (boolean)var1;
                        if (var4 == 0) {
                           if (var1 == 0) {
                              break label251;
                           }

                           var28 = var4;
                           if (var4 != false) {
                              break label252;
                           }

                           var10002 = class_1764.method_7781((class_1799)var22);
                        }

                        if (var10002 == 0 && var4 == 0) {
                           break label293;
                        }
                     }

                     var28 = class_1799.method_58694(class_9334.field_49649);
                  }

                  var5 = (var4 != false || (var15 = (class_9278)var28) != null) && class_9278.method_57438(class_1802.field_8639) ? 0.0 : 0.05;
                  var7 = (var4 != false || var15 != null) && class_9278.method_57438(class_1802.field_8639) ? 1.600000023841858 : 3.1500000953674316;
                  var10 = C_0257.OTHER;
                  if (var4 == false) {
                     break;
                  }
               }

               var25 = var22;
               class_1799.method_31574(class_1802.field_8547);
            }

            label219:
            if (var4 == 0) {
               if (var25 != false) {
                  var25 = GlobalsImpl14.C_03B5((class_1799)var22);
                  if (var4 != 0) {
                     break label219;
                  }

                  if (var25 == false) {
                     label213: {
                        class_1309 var27 = (class_1309)var1;
                        if (var4 == false) {
                           if (var1 == 0) {
                              break label213;
                           }

                           var27 = var14;
                           class_1309.method_6048();
                        }

                        boolean var10005 = true;
                        if (var27 < 10 && var4 == false) {
                           break label293;
                        }
                     }

                     var5 = 0.05;
                     var7 = 2.5;
                     var10 = C_0257.OTHER;
                     if (var4 == false) {
                        break;
                     }
                  }
               }

               var25 = var22;
               class_1799.method_31574(class_1802.field_8287);
            }

            if (var4 == 0) {
               if (var25 != false) {
                  var5 = 0.07;
                  var7 = 0.7;
                  var9 = -20.0F;
                  var10 = C_0257.THROWN_ITEM;
                  if (var4 == false) {
                     break;
                  }
               }

               var25 = var22;
               class_1799.method_31574(class_1802.field_8436);
            }

            label201: {
               label200: {
                  label297: {
                     if (var4 == 0) {
                        if (var25 != false) {
                           break label297;
                        }

                        var25 = var22;
                        class_1799.method_31574(class_1802.field_8150);
                     }

                     if (var4 != false) {
                        break label201;
                     }

                     if (var25 == false) {
                        break label200;
                     }
                  }

                  var5 = 0.05;
                  var7 = 0.5;
                  var9 = -20.0F;
                  var10 = C_0257.THROWN_ITEM;
                  if (var4 == false) {
                     break;
                  }
               }

               var25 = var22;
               class_1799.method_31574(class_1802.field_8543);
            }

            label188: {
               label187: {
                  label298: {
                     if (var4 == false) {
                        if (var25 != false) {
                           break label298;
                        }

                        var25 = var22;
                        class_1799.method_31574(class_1802.field_8803);
                     }

                     if (var4 == false) {
                        if (var25 != false) {
                           break label298;
                        }

                        var25 = var22;
                        class_1799.method_31574(class_1802.field_8634);
                     }

                     if (var4 != false) {
                        break label188;
                     }

                     if (var25 == false) {
                        break label187;
                     }
                  }

                  var5 = 0.03;
                  var7 = 1.5;
                  var10 = C_0257.THROWN_ITEM;
                  if (var4 == false) {
                     break;
                  }
               }

               var25 = var22;
               class_1799.method_31574(class_1802.field_8378);
            }

            if (var4 != false) {
               continue;
            }

            if (var25 != false) {
               var5 = 0.03;
               var7 = 0.3;
               var10 = C_0257.FISHING_HOOK;
               break;
            }
         }

         var13++;
      }

      return new Rusherhack$27(var5, var7, var9, var10);
   }

   private static Rusherhack$48 ç(class_243 var0, class_243 var1, int var2, double var3, C_0257 var5) {
      class_243 var24 = var1;
      var1 = var0;
      GlobalsImpl11.Վ();
      ArrayList var9 = new ArrayList();
      List.add(class_243.method_1019(class_243.method_18805(0.25, 0.25, 0.25)));
      class_239 var10 = null;
      class_243 var8 = var24;
      double var30;
      class_746 var10003 = (var30 = var3 - 0.0) == 0.0 ? 0 : (var30 < 0.0 ? -1 : 1);
      if (var8 == false) {
         if (var10003 == 0) {
            boolean var10006 = true;
            var2 /= 10;
         }

         var10003 = 0;
         boolean var10005 = true;
      }

      class_746 var11 = var10003;

      while (var10003 < var2) {
         class_746 var12 = Globals.mc.field_1724;
         var10003 = Globals.mc.field_1724;
         class_746.method_5829();
         class_238.method_18804(var24);
         class_238 var13 = class_238.method_1009(1.0, 1.0, 1.0);
         class_243 var10009 = class_243.method_1019(var24);
         Predicate var10011 = var0x -> {
            int var3x = GlobalsImpl11.Ĳ();
            if (!class_1297.method_7325()) {
               int var4 = 4 ^ 5;
               return true ^ true;
            } else {
               boolean var10003x = true;
               return false;
            }
         };
         double var18 = 1000.0;
         Predicate var20 = var10011;
         class_238 var21 = var13;
         class_243 var22 = var10009;
         class_243 var23 = var1;
         if (var8 == false && (var10 = class_1675.method_18075((class_1297)var1, var23, var22, var21, var20, var18)) == null) {
            class_3959 var29 = new class_3959();
            this(var1, class_243.method_1019(var24), class_3960.field_17558, class_242.field_1348, Globals.mc.field_1724);
            var10 = class_638.method_17742(var29);
         }

         if (class_239.method_17783() != class_240.field_1333) {
            List.add(class_239.method_17784());
            return new Rusherhack$48(var9, var10);
         }

         var1 = class_243.method_1019(var24);
         if (var8 == false) {
            if (var5 == C_0257.THROWN_ITEM) {
               class_2338 var27 = WorldUtils.getBlockPos(var1);
               class_638.method_8316(var27);
               boolean var28 = class_3610.method_15767(class_3486.field_15517);
               var0 = class_243.method_1021(var28 ? 0.8 : 0.99);
            }

            var24 = class_243.method_1031(0.0, -var3, 0.0);
            var11++;
            List.add(var1);
         }
      }

      return new Rusherhack$48(var9, var10);
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
