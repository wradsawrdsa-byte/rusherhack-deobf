package org.rusherhack.client.api.utils;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.function.Predicate;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_247;
import net.minecraft.class_2586;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2874;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_5577;
import net.minecraft.class_638;
import net.minecraft.class_2338.class_2339;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.world.IMixinClientChunkCache;
import org.rusherhack.client.api.accessors.world.IMixinLevel;

public final class WorldUtils implements Globals {
   public static List<class_1297> getEntities() {
      return getEntities((Predicate<class_1297>)null);
   }

   public static boolean isRaining() {
      String var2 = ItemUtils.ү();
      if (IMixinLevel.getRainLevel() > 0.2) {
         int var3 = 4 ^ 5;
         return true ^ true;
      } else {
         boolean var10003 = true;
         return false;
      }
   }

   public static List<class_1297> getEntitiesSorted() {
      return getEntitiesSorted(class_310.method_1560());
   }

   public static List<class_2338> getCircle(class_2382 var0, float var1) {
      float var12 = var1;
      class_2382 var14 = var0;
      ArrayList var9 = new ArrayList();
      String var15 = ItemUtils.ү();
      int var13 = class_3532.method_15386(var12);
      String var4 = var15;
      int var6 = class_2382.method_10263();
      int var7 = class_2382.method_10260();
      int var8;
      int var10002 = var8 = var6 - var13;

      label36:
      while (true) {
         int var10003 = var6 + var13;

         label33:
         while (var10002 <= var10003) {
            int var5;
            var10002 = var5 = var7 - var13;

            while (var10002 <= var7 + var13) {
               int var10 = class_3532.method_34954(var6 - var8);
               int var11 = class_3532.method_34954(var7 - var5);
               var10002 = var10 + var11;
               if (var4 == null) {
                  var10003 = class_3532.method_34954(var13);
                  if (var4 != null) {
                     continue label33;
                  }

                  if (var10002 <= var10003) {
                     class_2338 var16 = new class_2338();
                     this((int)var14, class_2382.method_10264(), var5);
                     List.add(var16);
                  }

                  var10002 = ++var5;
               }
            }

            var10002 = ++var8;
            continue label36;
         }

         return var9;
      }
   }

   public static List<class_1297> getEntitiesSorted(class_1297 var0, Predicate<class_1297> var1) {
      Predicate var3 = var1;
      class_1297 var5 = var0;
      List var4 = getEntities(var3);
      class_1297 var2 = var5;
      List.sort(Comparator.comparingDouble(var1x -> lambda$getEntitiesSorted$0(var2, (class_1297)var1x)));
      return var4;
   }

   public static boolean checkCollision(class_2338 var0) {
      class_265 var10001 = class_259.method_1077();
      Object var7 = null;
      class_265 var8 = var10001;
      return checkCollision(var0, var8, (Predicate<class_1297>)var7);
   }

   public static List<class_2818> getChunks() {
      String var10000 = ItemUtils.ү();
      ArrayList var3 = new ArrayList();
      String var2 = var10000;
      if (var2 != null || Globals.mc.field_1687 != null) {
         IMixinClientChunkCache var10001 = (IMixinClientChunkCache)class_638.method_2935();
         AtomicReferenceArray var4 = IMixinClientChunkCache.getStorage().field_16251;
         int var10002 = 3 ^ 3;
         boolean var10004 = true;

         for (int var5 = var10002; var4 < AtomicReferenceArray.length(); var5++) {
            class_2818 var6;
            if ((var6 = (class_2818)AtomicReferenceArray.get(var5)) != null) {
               List.add(var6);
            }
         }
      }

      return var3;
   }

   public static List<class_1297> getEntitiesSorted(class_1297 var0) {
      Object var7 = null;
      return getEntitiesSorted(var0, (Predicate<class_1297>)var7);
   }

   public static int getMaxY() {
      return class_638.method_31600();
   }

   public static boolean checkCollision(class_2338 var0, class_265 var1, Predicate<class_1297> var2) {
      String var5 = ItemUtils.ү();
      class_2338 var6 = var0;
      if (var5 == null) {
         if (class_265.method_1110()) {
            int var17 = 5 >> 2;
            return (5 >> 2 != 0);
         }

         double var10003 = class_2338.method_10263();
         class_265.method_1096(class_2338.method_10264(), (double)var6, class_2338.method_10260());
      }

      var1 = var1;
      Object var10001 = null;
      class_238 var12 = class_265.method_1107();
      class_638.method_8335((class_1297)var1, var12);
      Iterator var15 = List.iterator();

      label80:
      while (true) {
         Iterator var10004 = Iterator.hasNext();

         while (var10004 != false) {
            var10004 = var15;
            class_1297 var7 = (class_1297)Iterator.next();
            boolean var10006 = class_1297.method_31481();
            if (var5 != null) {
               return var10006;
            }

            if (var5 == null) {
               if (var10006) {
                  continue label80;
               }

               var10006 = var7.field_23807;
            }

            if (!var10006) {
               continue label80;
            }

            class_265 var10007;
            label87: {
               if (var5 != null || var2 != null) {
                  var10007 = Predicate.test(var7);
                  if (var5 != null) {
                     break label87;
                  }

                  if (var10007 == false) {
                     continue label80;
                  }
               }

               var10007 = var1;
               class_265 var10009 = class_259.method_1078(class_1297.method_5829());
               class_247 var13 = class_247.field_16896;
               class_265 var14 = var10009;
               class_259.method_1074((class_265)var7, var14, var13);
            }

            if (var10007 == false) {
               continue label80;
            }

            int var18 = 3 ^ 3;
            boolean var19 = true;
            if (var5 == null) {
               return (var18 != 0);
            }
         }

         return true;
      }
   }

   public static int getMinY() {
      return class_638.method_31607();
   }

   public static boolean isThundering() {
      String var2 = ItemUtils.ү();
      class_638.method_8597();
      boolean var10002 = class_2874.comp_642();
      if (var2 == null) {
         label38:
         if (var10002) {
            class_638.method_8597();
            IMixinLevel var10004 = class_2874.comp_643();
            if (var2 == null) {
               if (var10004 != false) {
                  break label38;
               }

               var10004 = (IMixinLevel)Globals.mc.field_1687;
               IMixinLevel.getThunderLevel();
               double var6;
               int var10006 = (var6 = (IMixinLevel)Globals.mc.field_1687 * IMixinLevel.getRainLevel() - 0.9) == 0.0 ? 0 : (var6 < 0.0 ? -1 : 1);
            }

            if (var2 == null) {
               if (var10004 > 0) {
                  int var5 = 4 ^ 5;
                  return true ^ true;
               }

               var10004 = false;
               boolean var4 = true;
            }

            return (boolean)var10004;
         }

         var10002 = false;
         boolean var3 = true;
      }

      return var10002;
   }

   public static List<class_1297> getEntities(Predicate<class_1297> var0) {
      String var3 = ItemUtils.ү();
      Predicate var5 = var0;
      if (Globals.mc.field_1687 == null) {
         return new ArrayList<>();
      }

      ArrayList var4 = new ArrayList();
      IMixinLevel.getEntities();
      class_5577.method_31803();
      Iterator var7 = Iterable.iterator();

      while (Iterator.hasNext()) {
         class_1297 var6;
         if ((var6 = (class_1297)Iterator.next()) != null) {
            label54: {
               if (var3 != null || var5 != null) {
                  boolean var10006 = Predicate.test(var6);
                  if (var3 != null) {
                     break label54;
                  }

                  if (!var10006) {
                     continue;
                  }
               }

               List.add(var6);
            }

            if (var3 != null) {
               break;
            }
         }
      }

      return var4;
   }

   public static List<class_2586> getBlockEntities(boolean var0) {
      boolean var4 = var0;
      ArrayList var8 = new ArrayList();
      ItemUtils.ү();
      List var10001 = getChunks();
      Iterator var5 = List.iterator();
      List var3 = var10001;

      while (Iterator.hasNext()) {
         class_2818 var10003 = (class_2818)Iterator.next();
         class_2818.method_12214();
         Map.entrySet();
         Set.iterator();

         while (Iterator.hasNext()) {
            Entry var7 = (Entry)Iterator.next();
            List.add((class_2586)Entry.getValue());
            if (var3 == null && var3 != null) {
               break;
            }
         }
      }

      if (var4) {
         List.sort(Comparator.comparingDouble(var0x -> {
            class_2586.method_11016();
            class_2338.method_46558();
            class_310.method_1560();
            return class_243.method_1022(class_1297.method_73189());
         }));
      }

      return var8;
   }

   public static List<class_2338> getSphere(class_2382 var0, float var1) {
      float var10 = var1;
      class_2382 var11 = var0;
      Object var8 = null;
      float var9 = var10;
      return getSphere(var11, var9, (Predicate<class_2338>)var8);
   }

   public static class_2338 getBlockPos(class_243 var0) {
      return new class_2338(class_3532.method_15357(var0.field_1352), class_3532.method_15357(var0.field_1351), class_3532.method_15357(var0.field_1350));
   }

   public static boolean isReplaceble(class_2338 var0) {
      class_638.method_8320(var0);
      return class_2680.method_45474();
   }

   public static List<class_2338> getSphere(class_2382 var0, float var1, Predicate<class_2338> var2) {
      float var19 = var1;
      String var10000 = ItemUtils.ү();
      ArrayList var15 = new ArrayList();
      String var5 = var10000;
      int var20 = class_3532.method_15386(var19);
      int var7 = class_2382.method_10263();
      int var8 = class_2382.method_10264();
      int var9 = class_2382.method_10260();
      Object var10 = Math.max(var8 - var20, getMinY());
      int var11 = Math.min(var8 + var20, getMaxY());
      class_2339 var12 = new class_2339();
      Object var13;
      Object var10003 = var13 = var7 - var20;

      label74:
      while (true) {
         Object var10004 = var7 + var20;

         label71:
         while (var10003 <= var10004) {
            Object var14;
            var10003 = var14 = var9 - var20;

            label69:
            while (true) {
               var10004 = var9 + var20;

               label66:
               while (var10003 <= var10004) {
                  var10003 = var10;
                  var10004 = var10;
                  if (var5 != null) {
                     continue label71;
                  }

                  Object var6 = var10;

                  while (var10003 <= var11) {
                     int var16 = class_3532.method_34954(var7 - var13);
                     int var17 = class_3532.method_34954(var8 - var6);
                     int var18 = class_3532.method_34954(var9 - var14);
                     var10003 = var16 + var17 + var18;
                     if (var5 == null) {
                        var10004 = class_3532.method_34954(var20);
                        if (var5 != null) {
                           continue label66;
                        }

                        label59:
                        if (var10003 <= var10004) {
                           var10003 = var2;
                           class_2339.method_10103((int)var13, (int)var6, (int)var14);
                           if (var5 != null || var12 != null) {
                              boolean var10005 = Predicate.test(var12);
                              if (var5 != null) {
                                 continue;
                              }

                              if (!var10005) {
                                 break label59;
                              }
                           }

                           List.add(class_2339.method_10062());
                        }

                        var10003 = ++var6;
                     }
                  }

                  var10003 = ++var14;
                  continue label69;
               }

               var10003 = ++var13;
               continue label74;
            }
         }

         return var15;
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
