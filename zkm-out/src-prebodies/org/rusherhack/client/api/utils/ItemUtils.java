package org.rusherhack.client.api.utils;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_10192;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1320;
import net.minecraft.class_1322;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2371;
import net.minecraft.class_2680;
import net.minecraft.class_3489;
import net.minecraft.class_6880;
import net.minecraft.class_9274;
import net.minecraft.class_9285;
import net.minecraft.class_9288;
import net.minecraft.class_9334;
import net.minecraft.class_9424;
import net.minecraft.class_9285.class_9287;

public final class ItemUtils {
   private static String member_00FD;

   public static Collection<class_1322> getAttributeModifiers(class_1799 var0, class_6880<class_1320> var1, class_1304 var2) {
      String var10000 = member_04AF();
      ArrayList var7 = new ArrayList();
      String var5 = var10000;
      class_9285 var13 = class_9285.field_49326;
      class_9285 var10001 = class_1799.method_58695(class_9334.field_49636, var13);
      class_9285.comp_2393();
      Iterator var14 = List.iterator();

      while (Iterator.hasNext()) {
         class_9287 var8 = (class_9287)Iterator.next();
         class_9287.comp_2397();
         class_9287 var10007 = class_9274.method_57286(var2);
         if (var5 == null) {
            if (var10007 == false) {
               continue;
            }

            var10007 = var8;
            class_9287.comp_2395().equals(var1);
         }

         if (var5 == null && var10007 != false) {
            List.add(class_9287.comp_2396());
         }
      }

      return var7;
   }

   public static List<class_1799> getContainerItemsFromStack(class_1799 var0) {
      String var3 = member_04AF();
      if (var3 == null && !class_1799.method_57826(class_9334.field_49622)) {
         return Collections.emptyList();
      }

      class_2371 var5;
      class_9288.method_57492(var5 = class_2371.method_10213(class_2371.size(), class_1799.field_8037));
      return var5;
   }

   public static boolean isArmor(class_1799 var0) {
      String var3 = member_04AF();
      boolean var10001 = class_1799.method_31573(class_3489.field_48297);
      if (var3 == null) {
         if (!var10001) {
            boolean var10002 = class_1799.method_31573(class_3489.field_48296);
            if (var3 != null) {
               return (boolean)var0;
            }

            if (!var10002) {
               boolean var10003 = class_1799.method_31573(class_3489.field_48295);
               if (var3 != null) {
                  return (boolean)var0;
               }

               label41:
               if (!var10003) {
                  boolean var10004 = class_1799.method_31573(class_3489.field_48294);
                  if (var3 == null) {
                     if (var10004) {
                        break label41;
                     }

                     var10004 = false;
                     boolean var10006 = true;
                  }

                  return var10004;
               }
            }
         }

         var10001 = true;
         boolean var4 = true;
      }

      return var10001;
   }

   public static String $(String var0) {
      String var5 = var0;
      int var10000 = (2 ^ 5) << 4 ^ (2 ^ 3) << (2 ^ 3);
      int var10001 = (3 ^ 5) << 4;
      int var10002 = (3 ^ 5) << 3 ^ 3 ^ 5;
      String var9;
      String var10003 = var9 = var5;
      int var10004 = String.length();
      int var10005 = (int)(new char[var10004]);
      boolean var10007 = true;
      Object var7;
      Object var13 = var7 = var10004 - (5 >> 2);
      char[] var3 = (char[])var10005;
      String var6 = var10003;
      Object var10 = var13;
      int var4 = var10001;

      while (var10 >= 0) {
         var10 = var3;
         var10002 = (int)var7;
         var10004 = String.charAt((int)var7);
         var7--;
         ((Object[])var10002)[var9] = (char)(var10004 ^ var4);
         if (var7 < 0) {
            break;
         }

         var10004 = (int)(var7--);
         ((Object[])var10004)[var9] = (char)(String.charAt(var10004) ^ var6);
      }

      return new String(var3);
   }

   public static boolean isSword(class_1799 var0) {
      return class_1799.method_31573(class_3489.field_42611);
   }

   public static boolean isRangedWeapon(class_1799 var0, boolean var1, boolean var2, boolean var3) {
      label78: {
         String var6 = member_04AF();
         boolean var7 = var3;
         class_1799 var8 = var0;
         boolean var9 = var1;
         if (var6 == null) {
            if (var1) {
               boolean var10001 = class_1799.method_31574(class_1802.field_8102);
               if (var6 != null) {
                  return (boolean)var8;
               }

               if (var10001) {
                  break label78;
               }
            }

            var9 = var2;
         }

         if (var6 == null) {
            if (var9) {
               boolean var11 = class_1799.method_31574(class_1802.field_8399);
               if (var6 != null) {
                  return (boolean)var8;
               }

               if (var11) {
                  break label78;
               }
            }

            var9 = var7;
         }

         if (var6 != null) {
            return var9;
         }

         if (var9) {
            var9 = isTrident(var8);
            if (var6 != null) {
               return var9;
            }

            if (var9) {
               break label78;
            }
         }

         boolean var10002 = true;
         return false;
      }

      boolean var12 = true;
      return true;
   }

   public static Multimap<class_6880<class_1320>, class_1322> getAttributeModifiers(class_1799 var0, class_1304 var1) {
      String var10000 = member_04AF();
      HashMultimap var5 = HashMultimap.create();
      String var4 = var10000;
      class_9285 var12 = class_9285.field_49326;
      class_9285 var10001 = class_1799.method_58695(class_9334.field_49636, var12);
      class_9285.comp_2393();
      Iterator var13 = List.iterator();

      while (Iterator.hasNext()) {
         class_9287 var7 = (class_9287)Iterator.next();
         class_9287.comp_2397();
         if (var4 == null && class_9274.method_57286(var1)) {
            class_9287.comp_2395();
            HashMultimap.put(var7, class_9287.comp_2396());
         }
      }

      return var5;
   }

   public static boolean isAxe(class_1799 var0) {
      return class_1799.method_31573(class_3489.field_42612);
   }

   public static boolean isPickaxe(class_1799 var0) {
      return class_1799.method_31573(class_3489.field_42614);
   }

   public static boolean isGlideable(class_1799 var0) {
      String var3 = member_04AF();
      if (isElytra(var0)) {
         class_1304 var8 = class_1304.field_6174;
         if (class_1309.method_63624(var0, var8)) {
            int var9 = 4 ^ 5;
            return true ^ true;
         }
      }

      boolean var10002 = true;
      return false;
   }

   public static boolean isTool(class_1799 var0) {
      return class_1799.method_57826(class_9334.field_50077);
   }

   public static boolean isItemEquipableInSlot(class_1799 var0, class_1304 var1) {
      String var4 = member_04AF();
      class_1304 var5 = var1;
      class_1799 var6 = var0;
      boolean var10001 = class_1799.method_57826(class_9334.field_54196);
      if (var4 == null) {
         if (var10001) {
            class_10192 var10002 = class_1799.method_58694(class_9334.field_54196);
            class_10192.comp_3174();
            boolean var10004 = class_1304.equals(var5);
            if (var4 != null) {
               return (boolean)var6;
            }

            if (var10004) {
               int var10006 = 3 >> 1;
               return (3 >> 1 != 0);
            }
         }

         var10001 = false;
         boolean var10003 = true;
      }

      return var10001;
   }

   public static boolean isMace(class_1799 var0) {
      return class_1799.method_31574(class_1802.field_49814);
   }

   public static boolean isCorrectToolForDrops(class_1799 var0, class_2680 var1) {
      String var4 = member_04AF();
      class_9424 var6;
      if (var4 != null || (var6 = class_1799.method_58694(class_9334.field_50077)) != null) {
         boolean var10002 = class_9424.method_58426(var1);
         if (var4 != null) {
            return var10002;
         }

         if (var10002) {
            int var7 = 2 ^ 3;
            return true ^ true;
         }
      }

      boolean var10004 = true;
      return false;
   }

   public static boolean isMeleeWeapon(class_1799 var0, boolean var1, boolean var2, boolean var3, boolean var4) {
      String var7 = member_04AF();
      boolean var8 = var4;
      class_1799 var9 = var0;
      if ((!var1 || !isSword(var9)) && (!var2 || !isAxe(var9)) && (!var3 || !isTrident(var9)) && (!var8 || !isMace(var9))) {
         boolean var10 = true;
         return false;
      } else {
         boolean var10002 = true;
         return true;
      }
   }

   public static boolean isRangedWeapon(class_1799 var0) {
      boolean var10002 = true;
      var10002 = true;
      int var7;
      int var8;
      int var9 = var8 = var7 = 3 >> 1;
      return isRangedWeapon(var0, (var9 != 0), (var8 != 0), (var7 != 0));
   }

   public static float getDurability(class_1799 var0) {
      class_1799.method_7936();
      float var10002 = var0 - class_1799.method_7919();
      return var0 / class_1799.method_7936();
   }

   public static boolean isMeleeWeapon(class_1799 var0) {
      int var10002 = 1;
      var10002 = true;
      int var10003 = 4 ^ 5;
      var10002 = 4 ^ 5;
      int var10001 = 4 ^ 5;
      int var7 = 3 >> 1;
      int var8 = var10002;
      int var9 = var10001;
      int var10 = var10003;
      return isMeleeWeapon(var0, (var10 != 0), (var9 != 0), (var8 != 0), (var7 != 0));
   }

   public static boolean isTrident(class_1799 var0) {
      return class_1799.method_31574(class_1802.field_8547);
   }

   public static boolean isElytra(class_1799 var0) {
      String var3 = member_04AF();
      boolean var10001 = class_1799.method_57826(class_9334.field_54196);
      if (var3 == null) {
         if (var10001) {
            boolean var10002 = class_1799.method_57826(class_9334.field_54197);
            if (var3 != null) {
               return (boolean)var0;
            }

            if (var10002) {
               int var10004 = 3 >> 1;
               return (3 >> 1 != 0);
            }
         }

         var10001 = false;
         boolean var10003 = true;
      }

      return var10001;
   }

   public static void member_0415(String var0) {
      member_00FD = var0;
   }

   public static String member_04AF() {
      return member_00FD;
   }

   static {
      if (member_04AF() != null) {
         member_0415("LZKMdb");
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
