package org.rusherhack.client;

import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import net.minecraft.class_10192;
import net.minecraft.class_1282;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_169;
import net.minecraft.class_173;
import net.minecraft.class_1799;
import net.minecraft.class_181;
import net.minecraft.class_1887;
import net.minecraft.class_1890;
import net.minecraft.class_1893;
import net.minecraft.class_2378;
import net.minecraft.class_243;
import net.minecraft.class_3489;
import net.minecraft.class_47;
import net.minecraft.class_5321;
import net.minecraft.class_5455;
import net.minecraft.class_5819;
import net.minecraft.class_638;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_7887;
import net.minecraft.class_7924;
import net.minecraft.class_8103;
import net.minecraft.class_8109;
import net.minecraft.class_8567;
import net.minecraft.class_9304;
import net.minecraft.class_9331;
import net.minecraft.class_9334;
import net.minecraft.class_9698;
import net.minecraft.class_9701;
import net.minecraft.class_9723;
import net.minecraft.class_6880.class_6883;
import net.minecraft.class_7225.class_7226;
import net.minecraft.class_7225.class_7874;
import net.minecraft.class_8567.class_8568;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.utils.PlayerUtils;

public final class GlobalsImpl14 implements Globals {
   private static class_7226<class_1887> TextHudElementImpl17;

   public static class_47 c(int var0, class_1297 var1, class_1282 var2) {
      class_1297 var15 = var1;
      int var17 = var0;
      new class_8568(null);
      class_1297 var9 = var15;
      class_8568.method_51874(class_181.field_1226, var9);
      class_169 var10002 = class_181.field_51805;
      Integer var10 = var17;
      class_8568.method_51874(var10002, var10);
      class_243 var11 = class_1297.method_73189();
      class_8568.method_51874((class_169<class_243>)var15, var11);
      class_1282 var12 = var2;
      class_8568.method_51874(class_181.field_1231, var12);
      class_1297 var13 = class_1282.method_5529();
      class_8568.method_51877((class_169<class_1297>)var2, var13);
      class_1297 var14 = class_1282.method_5526();
      class_8568.method_51877((class_169<class_1297>)var2, var14);
      class_8567 var16 = class_8568.method_51875(class_173.field_51801);
      class_47 var10011 = new class_47();
      this(Globals.mc.field_1687.field_9229, Globals.mc.field_1687, class_638.method_30349());
      return var10011;
   }

   public static int EventImpl11(class_6880<class_1887> var0, class_1799 var1) {
      class_1799 var9 = var1;
      class_6880 var10 = var0;
      class_1799 var8 = var9;
      return class_1890.method_8225(var10, var8);
   }

   public static int C_0401(class_5321<class_1887> var0, class_1309 var1) {
      int var4 = GlobalsImpl11.Ĳ();
      class_1309 var5 = var1;
      class_5321 var6 = var0;
      if (var4 != 0) {
         if (Globals.mc.field_1687 == null) {
            int var7 = 3 & 4;
            boolean var8 = true;
            return var7;
         }

         ColorSetting$9(var6);
         Optional.map(var1x -> lambda$getEnchantLevel$1(var5, (class_6883)var1x));
         int var10002 = 2 & 5;
         boolean var10004 = true;
         Optional.orElse(var10002);
      }

      return Integer.intValue();
   }

   public static float F(class_1309 var0, class_1282 var1) {
      class_1309 var5 = var0;
      int var10000 = GlobalsImpl11.Վ();
      float var7 = 0.0F;
      int var4 = var10000;
      PlayerUtils.getArmorStacks(var5);
      Iterator var9 = List.iterator();

      label129:
      while (true) {
         Iterator var10002 = Iterator.hasNext();

         while (var10002 != false) {
            var10002 = var9;
            class_1799 var19 = (class_1799)Iterator.next();
            if (var4 == 0 && !class_1799.method_57826(class_9334.field_54196)) {
               continue label129;
            }

            class_1799.method_58657();
            class_9304.method_57539();
            Iterator var8 = Set.iterator();

            while (true) {
               if (!Iterator.hasNext()) {
                  continue label129;
               }

               Entry var6 = (Entry)Iterator.next();
               class_6880 var10 = (class_6880)Entry.getKey();
               Optional var20 = Entry.getIntValue();
               Object var10011 = class_1799.method_31573(class_3489.field_48297);
               if (var4 != 0 || var4 != 0) {
                  break;
               }

               label119:
               if (var4 == 0) {
                  if (var10011 == 0) {
                     var10011 = var19;
                     boolean var10012 = class_1799.method_31573(class_3489.field_48296);
                     if (var4 != 0) {
                        break label119;
                     }

                     if (!var10012) {
                        boolean var10013 = class_1799.method_31573(class_3489.field_48295);
                        if (var4 != 0) {
                           break label119;
                        }

                        if (!var10013) {
                           boolean var10014 = class_1799.method_31573(class_3489.field_48294);
                           if (var4 != 0) {
                              break label119;
                           }

                           if (!var10014) {
                              continue;
                           }
                        }
                     }
                  }

                  class_9331 var16 = class_9701.field_51659;
                  var10011 = class_1890.method_60142(var19, var16);
               }

               if (var4 == 0) {
                  if (var10011 == 0) {
                     continue;
                  }

                  var10011 = var10;
                  class_6880.method_40225(class_1893.field_9111);
               }

               label105: {
                  if (var4 == 0) {
                     if (var10011 == 0) {
                        break label105;
                     }

                     var10011 = var20;
                  }

                  if (var10011 == 0) {
                     Optional var22;
                     Optional var11 = ColorSetting$9(class_1893.field_9107);
                     class_10192 var21 = class_1799.method_58694(class_9334.field_54196);
                     class_10192.comp_3174();
                     var22 = class_1304.equals(class_1304.field_6172);
                     label97:
                     if (var4 == 0) {
                        if (var22 != false) {
                           var22 = var11;
                           boolean var10015 = Optional.isPresent();
                           if (var4 != 0) {
                              break label97;
                           }

                           if (var10015) {
                              var10 = (class_6880)Optional.get();
                           }
                        }

                        var22 = 4;
                        boolean var10016 = true;
                     }

                     var20 = var22;
                  }
               }

               class_1282 var17 = var1;
               Optional var18 = var20;
               var7 += Ӹ(var10, (int)var18, var17);
            }
         }

         return var7;
      }
   }

   public static float PopupWindow$5(class_1309 var0) {
      class_1309 var7 = var0;
      return C_0401(class_1893.field_38223, var7) * 0.15F;
   }

   private static int Ӹ(class_6880<class_1887> var0, int var1, class_1282 var2) {
      int var5 = GlobalsImpl11.Վ();
      class_1282 var6 = var2;
      class_6880 var7 = var0;
      I var10001 = class_1282.method_48789(class_8103.field_42242);
      if (var5 == 0) {
         if (var10001 != 0) {
            var10001 = 5 >> 3;
            boolean var12 = true;
            return var8;
         }

         var10001 = var7;
         class_6880.method_40225(class_1893.field_9111);
      }

      if (var5 == 0) {
         if (var10001 != 0) {
            return var1;
         }

         var10001 = var7;
         class_6880.method_40225(class_1893.field_9095);
      }

      label106:
      if (var5 == 0) {
         if (var10001 != 0) {
            var10001 = var6;
            boolean var10002 = class_1282.method_48789(class_8103.field_42246);
            if (var5 != 0) {
               break label106;
            }

            if (var10002) {
               boolean var10005 = true;
               return var1 * 2;
            }
         }

         var10001 = var7;
         class_6880.method_40225(class_1893.field_9129);
      }

      label99:
      if (var5 == 0) {
         if (var10001 != 0) {
            var10001 = var6;
            boolean var9 = class_1282.method_48789(class_8103.field_42250);
            if (var5 != 0) {
               break label99;
            }

            if (var9) {
               boolean var13 = true;
               return var1 * 3;
            }
         }

         var10001 = var7;
         class_6880.method_40225(class_1893.field_9107);
      }

      label92:
      if (var5 == 0) {
         if (var10001 != 0) {
            var10001 = var6;
            boolean var10 = class_1282.method_48789(class_8103.field_42249);
            if (var5 != 0) {
               break label92;
            }

            if (var10) {
               boolean var14 = true;
               return var1 * 2;
            }
         }

         var10001 = var7;
         class_6880.method_40225(class_1893.field_9096);
      }

      if (var5 == 0) {
         if (var10001 != 0) {
            boolean var11 = class_1282.method_48789(class_8103.field_42247);
            if (var5 != 0) {
               return (int)var6;
            }

            if (var11) {
               boolean var15 = true;
               return var1 * 2;
            }
         }

         var10001 = false;
         boolean var10003 = true;
      }

      return (int)var10001;
   }

   public static boolean Լ(class_1309 var0) {
      int var3 = GlobalsImpl11.Ĳ();
      class_1309 var8 = var0;
      if (C_0401(class_1893.field_9128, var8) > 0) {
         int var9 = 3 & 5;
         return true & true;
      } else {
         boolean var10002 = true;
         return false;
      }
   }

   public static int Đ(class_5321<class_1887> var0, class_1799 var1) {
      class_1799 var2 = var1;
      class_5321 var3 = var0;
      ColorSetting$9(var3);
      Optional.map(var1x -> lambda$getEnchantLevel$0(var2, (class_6883)var1x));
      int var10002 = 2 & 5;
      boolean var10004 = true;
      Integer var4 = Optional.orElse(var10002);
      return Integer.intValue();
   }

   public static float Ő(class_1799 var0, class_1309 var1, float var2) {
      int var5 = GlobalsImpl11.Վ();
      if (var5 == 0 && !class_1799.method_57826(class_9334.field_49633)) {
         return var2;
      }

      class_1799.method_58657();
      class_9304.method_57539();
      Iterator var8 = Set.iterator();

      label53:
      while (true) {
         Iterator var10004 = Iterator.hasNext();

         label51:
         while (var10004 != false) {
            var10004 = var8;
            Entry var7 = (Entry)Iterator.next();
            class_6880 var10006 = (class_6880)Entry.getKey();
            class_1887 var17 = (class_1887)class_6880.comp_349();
            int var19 = Entry.getIntValue();
            class_638 var10010 = Globals.mc.field_1687;
            class_8109 var10011 = class_638.method_48963();
            class_1282 var15 = class_8109.method_48802(Globals.mc.field_1724);
            class_47 var9 = c((int)var10010, (class_1297)var10011, var15);
            class_1887.method_60034(class_9701.field_51661);
            Iterator var18 = List.iterator();

            label49:
            while (true) {
               Iterator var10013 = Iterator.hasNext();

               while (true) {
                  if (var10013 == false) {
                     continue label53;
                  }

                  var10013 = var18;
                  class_9698 var10 = (class_9698)Iterator.next();
                  if (var5 != 0) {
                     break;
                  }

                  boolean var10015 = class_9698.method_60006(var9);
                  if (var5 == 0) {
                     if (var5 != 0) {
                        continue label51;
                     }

                     if (!var10015) {
                        continue label49;
                     }

                     class_9698.comp_2680();
                     break;
                  }
               }

               class_746 var10016 = Globals.mc.field_1724;
               class_5819 var10017 = class_746.method_59922();
               float var16 = var2;
               var2 = class_9723.method_60213((int)var10016, var10017, var16);
               if (var5 != 0) {
                  return var2;
               }
            }
         }

         return var2;
      }
   }

   public static Optional<class_6883<class_1887>> ColorSetting$9(class_5321<class_1887> var0) {
      int var3 = GlobalsImpl11.Վ();
      class_5321 var4 = var0;
      if (var3 != 0 || Globals.mc.field_1687 != null) {
         class_638.method_30349();
         Optional var5;
         Optional var10002 = var5 = class_5455.method_46759(class_7924.field_41265);
         if (var3 != 0) {
            return var10002;
         }

         if (Optional.isPresent()) {
            class_2378 var10004 = (class_2378)Optional.get();
            class_2378.method_46746(var4);
            return var10002;
         }
      }

      class_7226 var10003 = Module_DC0F83();
      if (var3 == 0) {
         if (var10003 == null) {
            return Optional.empty();
         }

         Module_DC0F83();
      }

      return class_7226.method_46746(var4);
   }

   public static boolean C_03B5(class_1799 var0) {
      int var3 = GlobalsImpl11.Ĳ();
      class_1799 var8 = var0;
      if (Đ(class_1893.field_9104, var8) > 0) {
         int var9 = 4 ^ 5;
         return true ^ true;
      } else {
         boolean var10002 = true;
         return false;
      }
   }

   public static boolean Ȩ(class_1309 var0) {
      int var3 = GlobalsImpl11.Վ();
      class_1309 var8 = var0;
      if (C_0401(class_1893.field_9105, var8) > 0) {
         int var9 = 3 >> 1;
         return (3 >> 1 != 0);
      } else {
         boolean var10002 = true;
         return false;
      }
   }

   public static class_7226<class_1887> Module_DC0F83() {
      int var2 = GlobalsImpl11.Վ();
      class_7226 var10000 = TextHudElementImpl17;
      if (var2 == 0) {
         if (TextHudElementImpl17 == null) {
            class_7887.method_46817();
            TextHudElementImpl17 = class_7874.method_46762(class_7924.field_41265);
         }

         var10000 = TextHudElementImpl17;
      }

      return var10000;
   }

   public static boolean Rusherhack$15(class_1799 var0) {
      int var3 = GlobalsImpl11.Վ();
      class_1799 var8 = var0;
      if (Đ(class_1893.field_9113, var8) > 0) {
         int var9 = 4 ^ 5;
         return true ^ true;
      } else {
         boolean var10002 = true;
         return false;
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
