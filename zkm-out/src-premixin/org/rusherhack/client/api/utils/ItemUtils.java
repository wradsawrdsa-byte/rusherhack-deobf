package org.rusherhack.client.api.utils;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.getHeadRotSpeed.attributes.Attribute;
import net.minecraft.world.entity.getHeadRotSpeed.attributes.AttributeModifier;
import net.minecraft.IdentifierException;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.core.NonNullList;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.tags.ItemTags;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.item.component.ItemAttributeModifiers.class_9287;

public final class ItemUtils {
   private static String member_00FD;

   public static Collection<class_1322> getAttributeModifiers(ItemStack var0, Holder<Attribute> var1, EquipmentSlot var2) {
      String var10000 = member_04AF();
      ArrayList var7 = new ArrayList();
      String var5 = var10000;
      ItemAttributeModifiers var13 = ItemAttributeModifiers.EMPTY;
      ItemAttributeModifiers var10001 = ItemStack.getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, var13);
      ItemAttributeModifiers.modifiers();
      Iterator var14 = List.iterator();

      while (Iterator.hasNext()) {
         class_9287 var8 = (class_9287)Iterator.next();
         class_9287.slot();
         class_9287 var10007 = EquipmentSlotGroup.test(var2);
         if (var5 == null) {
            if (var10007 == false) {
               continue;
            }

            var10007 = var8;
            class_9287.attribute().equals(var1);
         }

         if (var5 == null && var10007 != false) {
            List.add(class_9287.modifier());
         }
      }

      return var7;
   }

   public static List<ItemStack> getContainerItemsFromStack(ItemStack var0) {
      String var3 = member_04AF();
      if (var3 == null && !ItemStack.has(DataComponents.CONTAINER)) {
         return Collections.emptyList();
      }

      NonNullList var5;
      ItemContainerContents.copyInto(var5 = NonNullList.withSize(NonNullList.size(), ItemStack.EMPTY));
      return var5;
   }

   public static boolean isArmor(ItemStack var0) {
      String var3 = member_04AF();
      boolean var10001 = ItemStack.a(ItemTags.HEAD_ARMOR);
      if (var3 == null) {
         if (!var10001) {
            boolean var10002 = ItemStack.a(ItemTags.CHEST_ARMOR);
            if (var3 != null) {
               return (boolean)var0;
            }

            if (!var10002) {
               boolean var10003 = ItemStack.a(ItemTags.LEG_ARMOR);
               if (var3 != null) {
                  return (boolean)var0;
               }

               label41:
               if (!var10003) {
                  boolean var10004 = ItemStack.a(ItemTags.FOOT_ARMOR);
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

   public static boolean isSword(ItemStack var0) {
      return ItemStack.a(ItemTags.SWORDS);
   }

   public static boolean isRangedWeapon(ItemStack var0, boolean var1, boolean var2, boolean var3) {
      label78: {
         String var6 = member_04AF();
         boolean var7 = var3;
         ItemStack var8 = var0;
         boolean var9 = var1;
         if (var6 == null) {
            if (var1) {
               boolean var10001 = ItemStack.a(class_1802.BOW);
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
               boolean var11 = ItemStack.a(class_1802.CROSSBOW);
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

   public static Multimap<Holder<Attribute>, class_1322> getAttributeModifiers(ItemStack var0, EquipmentSlot var1) {
      String var10000 = member_04AF();
      HashMultimap var5 = HashMultimap.create();
      String var4 = var10000;
      ItemAttributeModifiers var12 = ItemAttributeModifiers.EMPTY;
      ItemAttributeModifiers var10001 = ItemStack.getOrDefault(DataComponents.ATTRIBUTE_MODIFIERS, var12);
      ItemAttributeModifiers.modifiers();
      Iterator var13 = List.iterator();

      while (Iterator.hasNext()) {
         class_9287 var7 = (class_9287)Iterator.next();
         class_9287.slot();
         if (var4 == null && EquipmentSlotGroup.test(var1)) {
            class_9287.attribute();
            HashMultimap.put(var7, class_9287.modifier());
         }
      }

      return var5;
   }

   public static boolean isAxe(ItemStack var0) {
      return ItemStack.a(ItemTags.AXES);
   }

   public static boolean isPickaxe(ItemStack var0) {
      return ItemStack.a(ItemTags.PICKAXES);
   }

   public static boolean isGlideable(ItemStack var0) {
      String var3 = member_04AF();
      if (isElytra(var0)) {
         EquipmentSlot var8 = EquipmentSlot.CHEST;
         if (LivingEntity.canGlideUsing(var0, var8)) {
            int var9 = 4 ^ 5;
            return true ^ true;
         }
      }

      boolean var10002 = true;
      return false;
   }

   public static boolean isTool(ItemStack var0) {
      return ItemStack.has(DataComponents.TOOL);
   }

   public static boolean isItemEquipableInSlot(ItemStack var0, EquipmentSlot var1) {
      String var4 = member_04AF();
      EquipmentSlot var5 = var1;
      ItemStack var6 = var0;
      boolean var10001 = ItemStack.has(DataComponents.EQUIPPABLE);
      if (var4 == null) {
         if (var10001) {
            Equippable var10002 = ItemStack.get(DataComponents.EQUIPPABLE);
            Equippable.slot();
            boolean var10004 = EquipmentSlot.equals(var5);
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

   public static boolean isMace(ItemStack var0) {
      return ItemStack.a(class_1802.MACE);
   }

   public static boolean isCorrectToolForDrops(ItemStack var0, BlockState var1) {
      String var4 = member_04AF();
      Tool var6;
      if (var4 != null || (var6 = ItemStack.get(DataComponents.TOOL)) != null) {
         boolean var10002 = Tool.isCorrectForDrops(var1);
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

   public static boolean isMeleeWeapon(ItemStack var0, boolean var1, boolean var2, boolean var3, boolean var4) {
      String var7 = member_04AF();
      boolean var8 = var4;
      ItemStack var9 = var0;
      if ((!var1 || !isSword(var9)) && (!var2 || !isAxe(var9)) && (!var3 || !isTrident(var9)) && (!var8 || !isMace(var9))) {
         boolean var10 = true;
         return false;
      } else {
         boolean var10002 = true;
         return true;
      }
   }

   public static boolean isRangedWeapon(ItemStack var0) {
      boolean var10002 = true;
      var10002 = true;
      int var7;
      int var8;
      int var9 = var8 = var7 = 3 >> 1;
      return isRangedWeapon(var0, (var9 != 0), (var8 != 0), (var7 != 0));
   }

   public static float getDurability(ItemStack var0) {
      ItemStack.getMaxDamage();
      float var10002 = var0 - ItemStack.getDamageValue();
      return var0 / ItemStack.getMaxDamage();
   }

   public static boolean isMeleeWeapon(ItemStack var0) {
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

   public static boolean isTrident(ItemStack var0) {
      return ItemStack.a(class_1802.TRIDENT);
   }

   public static boolean isElytra(ItemStack var0) {
      String var3 = member_04AF();
      boolean var10001 = ItemStack.has(DataComponents.EQUIPPABLE);
      if (var3 == null) {
         if (var10001) {
            boolean var10002 = ItemStack.has(DataComponents.GLIDER);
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

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
