package org.rusherhack.client.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_1922;
import net.minecraft.class_1923;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_638;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.system.IChunkProcessor$Processee;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;

public final class Rusherhack$70 implements IChunkProcessor$Processee {
   private static final Map d = new HashMap(13);

   private Pair<class_2338, class_2338> C_0239(class_2338 var1) {
      String var4 = Ͱ.Շ();
      if (var4 != null) {
         var1 = var1;
         class_638.method_8320(var1);
         class_2338 var15 = var1;
         class_2680.method_26220(Globals.mc.field_1687, var15);
         if (!class_265.method_1110()) {
            return null;
         }
      }

      class_2338 var7;
      int var8;
      class_2338 var9;
      int var22;
      int var10008;
      var9 = class_2338.method_10084();
      var7 = class_2338.method_10074();
      class_2680 var6 = class_638.method_8320(var9);
      class_638.method_8320(var7);
      class_2338 var16 = var9;
      class_2680.method_26220(Globals.mc.field_1687, var16);
      var22 = class_265.method_1110();
      class_2338 var17 = var7;
      class_2680.method_26220(Globals.mc.field_1687, var17);
      var8 = class_265.method_1110();
      var10008 = var22;
      label97:
      if (var4 != null) {
         if (var22 == 0) {
            var10008 = var8;
            if (var4 == null) {
               break label97;
            }

            if (var8 == 0) {
               return null;
            }
         }

         var10008 = var8;
      }

      label90: {
         label89:
         if (var4 != null) {
            if (var10008 != 0) {
               var10008 = var22;
               if (var4 == null) {
                  break label89;
               }

               if (var22 != 0) {
                  var10008 = 4 ^ 5;
                  int var10010 = 4 ^ 5;
                  break label90;
               }
            }

            var10008 = 0;
         }

         boolean var24 = true;
      }

      class_2338 var10;
      label101: {
         int var20 = var10008;
         var10008 = var20;
         if (var4 != null) {
            if (var20 != 0) {
               var21 = var9;
               var10 = var7;
               break label101;
            }

            var10008 = var22;
         }

         var21 = var10008 != 0 ? var9 : var1;
         var10 = var8 != 0 ? var7 : var1;
      }

      class_638.method_8320(class_2338.method_10084());
      class_2338 var18 = class_2338.method_10084();
      class_2680.method_26220((class_1922)var21, var18);
      class_638 var10013 = class_265.method_1110();
      if (var4 != null) {
         if (var10013 != false) {
            return null;
         }

         var10013 = Globals.mc.field_1687;
         class_638.method_8320(class_2338.method_10074());
         class_2338 var19 = class_2338.method_10074();
         class_2680.method_26220((class_1922)var10, var19);
         class_265.method_1110();
      }

      return var10013 == false ? new Pair<>(var21, var10) : null;
   }

   private int C_03F3(class_2338 var1, class_2338 var2) {
      String var5;
      Object var6;
      Object var10005;
      var19 = var2;
      String var10000 = Ͱ.Շ();
      Object var10001 = 3 & 4;
      boolean var10003 = true;
      var6 = var10001;
      var5 = var10000;
      class_638.method_8320(class_2338.method_10095());
      class_2338 var11 = class_2338.method_10095();
      class_2680.method_26220((class_1922)var1, var11);
      var10005 = class_265.method_1110();
      label83:
      if (var5 != null) {
         if (var10005 == 0) {
            var10005 = Globals.mc.field_1687;
            class_638.method_8320(class_2338.method_10095());
            class_2338 var12 = class_2338.method_10095();
            class_2680.method_26220((class_1922)var19, var12);
            boolean var10010 = class_265.method_1110();
            if (var5 == null) {
               break label83;
            }

            if (!var10010) {
               var6++;
            }
         }

         var10005 = Globals.mc.field_1687;
         class_638.method_8320(class_2338.method_10078());
         class_2338 var13 = class_2338.method_10078();
         class_2680.method_26220((class_1922)var1, var13);
         class_265.method_1110();
      }

      label76:
      if (var5 != null) {
         if (var10005 == 0) {
            var10005 = Globals.mc.field_1687;
            class_638.method_8320(class_2338.method_10078());
            class_2338 var14 = class_2338.method_10078();
            class_2680.method_26220((class_1922)var19, var14);
            boolean var20 = class_265.method_1110();
            if (var5 == null) {
               break label76;
            }

            if (!var20) {
               var6++;
            }
         }

         var10005 = Globals.mc.field_1687;
         class_638.method_8320(class_2338.method_10072());
         class_2338 var15 = class_2338.method_10072();
         class_2680.method_26220((class_1922)var1, var15);
         class_265.method_1110();
      }

      label69:
      if (var5 != null) {
         if (var10005 == 0) {
            var10005 = Globals.mc.field_1687;
            class_638.method_8320(class_2338.method_10072());
            class_2338 var16 = class_2338.method_10072();
            class_2680.method_26220((class_1922)var19, var16);
            boolean var21 = class_265.method_1110();
            if (var5 == null) {
               break label69;
            }

            if (!var21) {
               var6++;
            }
         }

         var10005 = Globals.mc.field_1687;
         class_638.method_8320(class_2338.method_10067());
         class_2338 var17 = class_2338.method_10067();
         class_2680.method_26220((class_1922)var1, var17);
         class_265.method_1110();
      }

      if (var5 != null) {
         if (var10005 == 0) {
            var10005 = Globals.mc.field_1687;
            class_638.method_8320(class_2338.method_10067());
            class_2338 var18 = class_2338.method_10067();
            class_2680.method_26220((class_1922)var19, var18);
            boolean var22 = class_265.method_1110();
            if (var5 == null) {
               return (int)var10005;
            }

            if (!var22) {
               var6++;
            }
         }

         var10005 = (I)var6;
      }

      return (int)var10005;
   }

   @Override
   public void process(class_1923 var1, boolean var2) {
      String var5 = Ͱ.Շ();
      Rusherhack$70 var6 = this;
      class_2818 var40 = class_638.method_8497(var1.field_9181, var1.field_9180);
      if (!class_2818.method_12223()) {
         ArrayList var16 = new ArrayList();
         ArrayList var7 = new ArrayList();
         int var8 = class_2818.method_31607();
         int var10003 = 5 >> 3;
         boolean var10005 = true;
         int var9 = var10003;

         int var10013;
         label350:
         while (true) {
            class_2818 var10004 = var40;
            class_2826 var53 = class_2818.method_12006().length;

            label348:
            while (var10004 < var53) {
               var10004 = var40;
               class_2826 var10;
               var53 = var10 = class_2818.method_12006()[var9];
               if (var5 == null) {
                  break label350;
               }

               label355: {
                  if (var5 != null) {
                     if (var53 == null) {
                        break label355;
                     }

                     var53 = var10;
                  }

                  int var10006 = class_2826.method_38292();
                  if (var5 != null) {
                     if (var10006 != 0 && var5 != null) {
                        break label355;
                     }

                     boolean var10010 = true;
                     var10006 = var8 + var9 * 16;
                  }

                  int var11 = var10006;
                  var10006 = 3 & 4;
                  int var10008 = 1;
                  Object var12 = var10006;

                  label333:
                  while (true) {
                     Object var10007 = 16;
                     int var10009 = 1;

                     while (true) {
                        if (var10006 >= var10007) {
                           break label333;
                        }

                        var10006 = 5 >> 3;
                        var10008 = true;
                        if (var5 == null) {
                           continue label348;
                        }

                        Object var13 = var10006;

                        while (true) {
                           var10009 = true;
                           if (var10006 >= 16) {
                              var10006 = (int)(++var12);
                              continue label333;
                           }

                           ArrayList var14 = new ArrayList();
                           var10006 = 2 & 5;
                           var10008 = true;
                           var10007 = var10006;
                           if (var5 == null) {
                              break;
                           }

                           Object var15 = var10006;

                           label325:
                           while (true) {
                              while (true) {
                                 var10009 = true;
                                 if (var10006 >= 16) {
                                    var10006 = (int)var14;
                                    ArrayList.size();
                                    break label325;
                                 }

                                 boolean var10011 = true;
                                 var10008 = var1.field_9181 * 16 + var12;
                                 var10009 = var11 + var15;
                                 var10013 = 1;
                                 class_2338 var38 = new class_2338(var10008, var10009, var1.field_9180 * 16 + var13);
                                 var10006 = (int)Ǒ.Ǌ.Render$23;
                                 var10007 = (Boolean)Setting.getValue();
                                 var10008 = Boolean.booleanValue();
                                 if (var5 == null) {
                                    break label325;
                                 }

                                 label285: {
                                    label360: {
                                       if (var5 != null) {
                                          if (var10008 == 0) {
                                             break label360;
                                          }

                                          var10008 = (int)Globals.mc.field_1687;
                                          class_638.method_8320(var38);
                                          class_2338 var30 = var38;
                                          class_2680.method_26220(Globals.mc.field_1687, var30);
                                          class_265.method_1110();
                                       }

                                       if (var5 != null) {
                                          if (var10008 == 0) {
                                             break label360;
                                          }

                                          var10008 = (int)Globals.mc.field_1687;
                                          class_638.method_8320(class_2338.method_10084());
                                          class_2338 var31 = class_2338.method_10084();
                                          class_2680.method_26220((class_1922)var38, var31);
                                          class_265.method_1110();
                                       }

                                       if (var5 != null) {
                                          if (var10008 == 0) {
                                             break label360;
                                          }

                                          var10008 = (int)var6;
                                          var64 = var38;
                                          class_2338 var68 = class_2338.method_10084();
                                          if (var5 == null) {
                                             break label285;
                                          }

                                          class_2338 var32 = var38;
                                          C_03F3(var68, var32);
                                       }

                                       var10011 = true;
                                       if (var10008 == 4) {
                                          ArrayList.add(var38);
                                       }
                                    }

                                    var64 = var38;
                                 }

                                 Pair var17;
                                 Pair var65 = var17 = C_04A7(var64);
                                 if (var5 != null) {
                                    if (var65 == null && var5 != null) {
                                       break;
                                    }

                                    var65 = var17;
                                    Pair.getA();
                                 }

                                 class_2338 var18 = (class_2338)var65;
                                 class_2338 var19 = (class_2338)Pair.getB();
                                 class_2338.method_10264();
                                 int var10012 = Math.abs(var19 - class_2338.method_10264());
                                 var10013 = 5 >> 2;
                                 int var10015 = 5 >> 2;
                                 if (var5 != null) {
                                    if (var10012 > var10013) {
                                       int var10014 = 2 ^ 3;
                                    } else {
                                       boolean var74 = false;
                                       boolean var76 = true;
                                    }
                                 }

                                 class_2338 var33 = var19;
                                 Object var77 = C_03F3(var18, var33);
                                 int var79 = 2;
                                 int var10016 = 1;
                                 if (var5 != null) {
                                    if (var77 != 2 && var5 != null) {
                                       break;
                                    }

                                    var77 = false;
                                    boolean var84 = true;
                                    var77 = 2 & 5;
                                    boolean var80 = true;
                                 }

                                 Object var20 = var77;
                                 var79 = 3 >> 2;
                                 var10016 = true;
                                 int var34 = var79;
                                 class_2338[] var21;
                                 int var22 = (var21 = org.rusherhack.client.GlobalsImpl3.ȱ(var19, (var34 != 0))).length;
                                 var10013 = 3 & 4;
                                 boolean var85 = true;
                                 Object var23 = var10013;

                                 while (var10013 < var22) {
                                    class_2338 var24 = var21[var23];
                                    var10013 = (int)var6;
                                    Pair var51;
                                    Pair var82 = var51 = C_04A7(var24);
                                    if (var5 == null) {
                                       break label350;
                                    }

                                    label363: {
                                       if (var5 != null) {
                                          if (var82 == null && var5 != null) {
                                             break label363;
                                          }

                                          var82 = var51;
                                          Pair.getA();
                                       }

                                       class_2338 var25 = (class_2338)var82;
                                       var24 = (class_2338)Pair.getB();
                                       class_2338 var35 = var24;
                                       var10016 = C_03F3(var25, var35);
                                       if (var5 == null) {
                                          continue;
                                       }

                                       boolean var10019 = true;
                                       if (var10016 == 2) {
                                          var20++;
                                       }
                                    }

                                    var23++;
                                 }

                                 var10013 = (int)var20;
                                 if (var5 != null) {
                                    boolean var88 = true;
                                    if (var20 >= 2) {
                                       ArrayList.add(var19);
                                    }
                                    break;
                                 }
                              }

                              var15 += 2;
                              var10013 = (int)var15;
                           }

                           if (var5 != null) {
                              Integer var69 = (Integer)Setting.getValue();
                              int var72 = Integer.intValue();
                              var10013 = 1;
                              boolean var83 = true;
                              if (var69 >= var72 / 2) {
                                 ArrayList.addAll(var14);
                              }

                              var13++;
                           }
                        }
                     }
                  }
               }

               var9++;
               continue label350;
            }

            Setting.getValue();
            break;
         }

         int var55 = var9 = Integer.intValue();
         int var66 = 1;
         int var42 = var55 / 2;
         ArrayList var43 = new ArrayList();
         Iterator var44 = ArrayList.iterator();

         while (true) {
            if (Iterator.hasNext()) {
               class_2338 var46 = (class_2338)Iterator.next();
               var66 = 3 ^ 3;
               boolean var73 = true;
               int var48 = var66;
               Iterator var70 = ArrayList.iterator();
               if (var5 == null) {
                  break;
               }

               Iterator var50 = var70;

               label237:
               while (true) {
                  while (true) {
                     while (true) {
                        while (true) {
                           if (!Iterator.hasNext()) {
                              break label237;
                           }

                           var39 = (class_2338)Iterator.next();
                           var10013 = class_2338.equals(var39);
                           if (var5 == null) {
                              break label237;
                           }

                           if (var5 == null) {
                              break;
                           }

                           if (var10013 == 0) {
                              var10013 = (int)var43;
                              List.contains(var39);
                              break;
                           }

                           var10013 = (int)var50;
                        }

                        if (var5 == null) {
                           break;
                        }

                        if (var10013 == 0) {
                           var10013 = (int)var39;
                           class_2338.method_10264();
                           Math.abs(var46 - class_2338.method_10264());
                           break;
                        }

                        var10013 = (int)var50;
                     }

                     if (var5 == null) {
                        break;
                     }

                     if (var10013 <= var9) {
                        var10013 = (int)(new class_2338());
                        class_2338.method_10263();
                        this(class_2338.method_10264(), (int)var39, class_2338.method_10260());
                        class_2338.method_19455(var46);
                        break;
                     }

                     var10013 = (int)var50;
                  }

                  double var90;
                  var10013 = (var90 = (double)var10013 - var9) == 0.0 ? 0 : (var90 < 0.0 ? -1 : 1);
                  if (var10013 <= 0) {
                     var48++;
                     var10013 = (int)var5;
                     if (var5 == null) {
                        break;
                     }
                  }
               }

               if (var5 != null) {
                  if (var10013 >= var9) {
                     continue;
                  }

                  List.add(var46);
               }

               var10013 = (int)var5;
               if (var5 != null) {
                  continue;
               }
            }

            ArrayList.removeAll(var43);
            ArrayList.addAll(var7);
            int var36 = 5 >> 2;
            Ǒ.Ǌ.Module_BFD738 = (var36 != 0);
            class_1923 var37 = var1;
            List.removeIf(var1x -> lambda$process$0(var37, (class_2338)var1x));
            List.addAll(var16);
            Setting.getValue();
            break;
         }

         if (C_045C.equals(C_045C.QUADS)) {
            org.rusherhack.client.impl.render.RenderImpl3 var45 = new org.rusherhack.client.impl.render.RenderImpl3();
            Iterator var47 = ArrayList.iterator();

            do {
               if (!Iterator.hasNext()) {
                  org.rusherhack.client.impl.render.RenderImpl3.Ҭ();
                  HashMap.put(var1, var45);
                  break;
               }

               class_2338 var49 = (class_2338)Iterator.next();
               double var89 = 0.0;
               class_259.method_1081(0.0, 0.0, 0.0, 1.0, 1.0, 1.0);
               class_238 var10022 = class_265.method_1107();
               org.rusherhack.client.impl.render.RenderImpl3.ȯ(class_238.method_996(var49));
               class_259.method_1081((double)var10022, 0.0, 0.0, 1.0, 1.0, 1.0);
               class_265.method_1107();
               org.rusherhack.client.impl.render.RenderImpl3.ȯ(class_238.method_996(class_2338.method_10084()));
            } while (var5 != null);
         }
      }
   }

   private Pair<class_2338, class_2338> C_04A7(class_2338 var1) {
      String var4 = Ͱ.Շ();
      Rusherhack$70 var5 = this;
      Pair var6;
      Object var10001 = var6 = C_0239(var1);
      if (var4 != null) {
         if (var10001 != null) {
            return var6;
         }

         var10001 = var5;
         var6 = C_0239(class_2338.method_10084());
      }

      if (var4 != null) {
         if (var10001 != null) {
            return var6;
         }

         var10001 = var5;
         var6 = C_0239(class_2338.method_10074());
      }

      if (var4 != null) {
         if (var10001 != null) {
            return var6;
         }

         var10001 = var5;
         boolean var10005 = true;
         var6 = C_0239(class_2338.method_10086(2));
      }

      if (var4 != null) {
         if (var10001 != null) {
            return var6;
         }

         var10001 = var5;
         boolean var7 = true;
         C_0239(class_2338.method_10087(2));
      }

      return (Pair<class_2338, class_2338>)var10001;
   }

   @Override
   public boolean isActive() {
      String var3 = Ͱ.Շ();
      if (var3 == null || Ǒ.Ǌ != null) {
         boolean var10001 = ToggleableModule.isToggled();
         if (var3 == null) {
            return var10001;
         }

         if (var10001) {
            BooleanSetting var5 = Ǒ.Ǌ.C_022A;
            Boolean var10002 = (Boolean)Setting.getValue();
            boolean var10003 = Boolean.booleanValue();
            if (var3 == null) {
               return (boolean)var5;
            }

            if (var10003) {
               int var10005 = 5 >> 2;
               return (5 >> 2 != 0);
            }
         }
      }

      boolean var4 = true;
      return false;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
