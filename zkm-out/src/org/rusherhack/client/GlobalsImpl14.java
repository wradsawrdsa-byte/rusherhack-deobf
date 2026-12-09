package org.rusherhack.client;

import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.util.context.ContextKey;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.core.Registry;
import net.minecraft.world.phys.Vec3;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.RegistryAccess;
import net.minecraft.util.RandomSource;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.Holder;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.data.registries.VanillaRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSources;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.enchantment.ConditionalEffect;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;
import net.minecraft.world.item.enchantment.effects.EnchantmentValueEffect;
import net.minecraft.core.Holder.class_6883;
import net.minecraft.core.HolderLookup.class_7226;
import net.minecraft.core.HolderLookup.class_7874;
import net.minecraft.world.level.storage.loot.LootParams.class_8568;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.utils.PlayerUtils;

public final class GlobalsImpl14 implements Globals {
   private static class_7226<Enchantment> TextHudElementImpl17;

   public static LootContext c(int var0, Entity var1, DamageSource var2) {
      Entity var15 = var1;
      int var17 = var0;
      new class_8568(null);
      Entity var9 = var15;
      class_8568.withParameter(LootContextParams.THIS_ENTITY, var9);
      ContextKey var10002 = LootContextParams.ENCHANTMENT_LEVEL;
      Integer var10 = var17;
      class_8568.withParameter(var10002, var10);
      Vec3 var11 = Entity.position();
      class_8568.withParameter((ContextKey<Vec3>)var15, var11);
      DamageSource var12 = var2;
      class_8568.withParameter(LootContextParams.DAMAGE_SOURCE, var12);
      Entity var13 = DamageSource.getEntity();
      class_8568.withOptionalParameter((ContextKey<Entity>)var2, var13);
      Entity var14 = DamageSource.getDirectEntity();
      class_8568.withOptionalParameter((ContextKey<Entity>)var2, var14);
      LootParams var16 = class_8568.create(LootContextParamSets.ENCHANTED_DAMAGE);
      LootContext var10011 = new LootContext();
      this(Globals.mc.level.random, Globals.mc.level, ClientLevel.registryAccess());
      return var10011;
   }

   public static int EventImpl11(Holder<Enchantment> var0, ItemStack var1) {
      ItemStack var9 = var1;
      Holder var10 = var0;
      ItemStack var8 = var9;
      return EnchantmentHelper.getItemEnchantmentLevel(var10, var8);
   }

   public static int C_0401(ResourceKey<Enchantment> var0, LivingEntity var1) {
      int var4 = GlobalsImpl11.member_0132();
      LivingEntity var5 = var1;
      ResourceKey var6 = var0;
      if (var4 != 0) {
         if (Globals.mc.level == null) {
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

   public static float F(LivingEntity var0, DamageSource var1) {
      LivingEntity var5 = var0;
      int var10000 = GlobalsImpl11.field_054E();
      float var7 = 0.0F;
      int var4 = var10000;
      PlayerUtils.getArmorStacks(var5);
      Iterator var9 = List.iterator();

      label129:
      while (true) {
         Iterator var10002 = Iterator.hasNext();

         while (var10002 != false) {
            var10002 = var9;
            ItemStack var19 = (ItemStack)Iterator.next();
            if (var4 == 0 && !ItemStack.has(DataComponents.EQUIPPABLE)) {
               continue label129;
            }

            ItemStack.getEnchantments();
            ItemEnchantments.entrySet();
            Iterator var8 = Set.iterator();

            while (true) {
               if (!Iterator.hasNext()) {
                  continue label129;
               }

               Entry var6 = (Entry)Iterator.next();
               Holder var10 = (Holder)Entry.getKey();
               Optional var20 = Entry.getIntValue();
               Object var10011 = ItemStack.a(ItemTags.HEAD_ARMOR);
               if (var4 != 0 || var4 != 0) {
                  break;
               }

               label119:
               if (var4 == 0) {
                  if (var10011 == 0) {
                     var10011 = var19;
                     boolean var10012 = ItemStack.a(ItemTags.CHEST_ARMOR);
                     if (var4 != 0) {
                        break label119;
                     }

                     if (!var10012) {
                        boolean var10013 = ItemStack.a(ItemTags.LEG_ARMOR);
                        if (var4 != 0) {
                           break label119;
                        }

                        if (!var10013) {
                           boolean var10014 = ItemStack.a(ItemTags.FOOT_ARMOR);
                           if (var4 != 0) {
                              break label119;
                           }

                           if (!var10014) {
                              continue;
                           }
                        }
                     }
                  }

                  DataComponentType var16 = EnchantmentEffectComponents.DAMAGE_PROTECTION;
                  var10011 = EnchantmentHelper.has(var19, var16);
               }

               if (var4 == 0) {
                  if (var10011 == 0) {
                     continue;
                  }

                  var10011 = var10;
                  Holder.a(Enchantments.PROTECTION);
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
                     Optional var11 = ColorSetting$9(Enchantments.BLAST_PROTECTION);
                     Equippable var21 = ItemStack.get(DataComponents.EQUIPPABLE);
                     Equippable.slot();
                     var22 = EquipmentSlot.equals(EquipmentSlot.LEGS);
                     label97:
                     if (var4 == 0) {
                        if (var22 != false) {
                           var22 = var11;
                           boolean var10015 = Optional.isPresent();
                           if (var4 != 0) {
                              break label97;
                           }

                           if (var10015) {
                              var10 = (Holder)Optional.get();
                           }
                        }

                        var22 = 4;
                        boolean var10016 = true;
                     }

                     var20 = var22;
                  }
               }

               DamageSource var17 = var1;
               Optional var18 = var20;
               var7 += member_04F8(var10, (int)var18, var17);
            }
         }

         return var7;
      }
   }

   public static float PopupWindow$5(LivingEntity var0) {
      LivingEntity var7 = var0;
      return C_0401(Enchantments.SWIFT_SNEAK, var7) * 0.15F;
   }

   private static int member_04F8(Holder<Enchantment> var0, int var1, DamageSource var2) {
      int var5 = GlobalsImpl11.field_054E();
      DamageSource var6 = var2;
      Holder var7 = var0;
      I var10001 = DamageSource.a(DamageTypeTags.BYPASSES_INVULNERABILITY);
      if (var5 == 0) {
         if (var10001 != 0) {
            var10001 = 5 >> 3;
            boolean var12 = true;
            return var8;
         }

         var10001 = var7;
         Holder.a(Enchantments.PROTECTION);
      }

      if (var5 == 0) {
         if (var10001 != 0) {
            return var1;
         }

         var10001 = var7;
         Holder.a(Enchantments.FIRE_PROTECTION);
      }

      label106:
      if (var5 == 0) {
         if (var10001 != 0) {
            var10001 = var6;
            boolean var10002 = DamageSource.a(DamageTypeTags.IS_FIRE);
            if (var5 != 0) {
               break label106;
            }

            if (var10002) {
               boolean var10005 = true;
               return var1 * 2;
            }
         }

         var10001 = var7;
         Holder.a(Enchantments.FEATHER_FALLING);
      }

      label99:
      if (var5 == 0) {
         if (var10001 != 0) {
            var10001 = var6;
            boolean var9 = DamageSource.a(DamageTypeTags.IS_FALL);
            if (var5 != 0) {
               break label99;
            }

            if (var9) {
               boolean var13 = true;
               return var1 * 3;
            }
         }

         var10001 = var7;
         Holder.a(Enchantments.BLAST_PROTECTION);
      }

      label92:
      if (var5 == 0) {
         if (var10001 != 0) {
            var10001 = var6;
            boolean var10 = DamageSource.a(DamageTypeTags.IS_EXPLOSION);
            if (var5 != 0) {
               break label92;
            }

            if (var10) {
               boolean var14 = true;
               return var1 * 2;
            }
         }

         var10001 = var7;
         Holder.a(Enchantments.PROJECTILE_PROTECTION);
      }

      if (var5 == 0) {
         if (var10001 != 0) {
            boolean var11 = DamageSource.a(DamageTypeTags.IS_PROJECTILE);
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

   public static boolean member_053C(LivingEntity var0) {
      int var3 = GlobalsImpl11.member_0132();
      LivingEntity var8 = var0;
      if (C_0401(Enchantments.DEPTH_STRIDER, var8) > 0) {
         int var9 = 3 & 5;
         return true & true;
      } else {
         boolean var10002 = true;
         return false;
      }
   }

   public static int member_0110(ResourceKey<Enchantment> var0, ItemStack var1) {
      ItemStack var2 = var1;
      ResourceKey var3 = var0;
      ColorSetting$9(var3);
      Optional.map(var1x -> lambda$getEnchantLevel$0(var2, (class_6883)var1x));
      int var10002 = 2 & 5;
      boolean var10004 = true;
      Integer var4 = Optional.orElse(var10002);
      return Integer.intValue();
   }

   public static float member_0150(ItemStack var0, LivingEntity var1, float var2) {
      int var5 = GlobalsImpl11.field_054E();
      if (var5 == 0 && !ItemStack.has(DataComponents.ENCHANTMENTS)) {
         return var2;
      }

      ItemStack.getEnchantments();
      ItemEnchantments.entrySet();
      Iterator var8 = Set.iterator();

      label53:
      while (true) {
         Iterator var10004 = Iterator.hasNext();

         label51:
         while (var10004 != false) {
            var10004 = var8;
            Entry var7 = (Entry)Iterator.next();
            Holder var10006 = (Holder)Entry.getKey();
            Enchantment var17 = (Enchantment)Holder.value();
            int var19 = Entry.getIntValue();
            ClientLevel var10010 = Globals.mc.level;
            DamageSources var10011 = ClientLevel.damageSources();
            DamageSource var15 = DamageSources.playerAttack(Globals.mc.player);
            LootContext var9 = c((int)var10010, (Entity)var10011, var15);
            Enchantment.getEffects(EnchantmentEffectComponents.DAMAGE);
            Iterator var18 = List.iterator();

            label49:
            while (true) {
               Iterator var10013 = Iterator.hasNext();

               while (true) {
                  if (var10013 == false) {
                     continue label53;
                  }

                  var10013 = var18;
                  ConditionalEffect var10 = (ConditionalEffect)Iterator.next();
                  if (var5 != 0) {
                     break;
                  }

                  boolean var10015 = ConditionalEffect.matches(var9);
                  if (var5 == 0) {
                     if (var5 != 0) {
                        continue label51;
                     }

                     if (!var10015) {
                        continue label49;
                     }

                     ConditionalEffect.effect();
                     break;
                  }
               }

               LocalPlayer var10016 = Globals.mc.player;
               RandomSource var10017 = LocalPlayer.getRandom();
               float var16 = var2;
               var2 = EnchantmentValueEffect.process((int)var10016, var10017, var16);
               if (var5 != 0) {
                  return var2;
               }
            }
         }

         return var2;
      }
   }

   public static Optional<class_6883<Enchantment>> ColorSetting$9(ResourceKey<Enchantment> var0) {
      int var3 = GlobalsImpl11.field_054E();
      ResourceKey var4 = var0;
      if (var3 != 0 || Globals.mc.level != null) {
         ClientLevel.registryAccess();
         Optional var5;
         Optional var10002 = var5 = RegistryAccess.lookup(Registries.ENCHANTMENT);
         if (var3 != 0) {
            return var10002;
         }

         if (Optional.isPresent()) {
            Registry var10004 = (Registry)Optional.get();
            Registry.a(var4);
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

      return class_7226.a(var4);
   }

   public static boolean C_03B5(ItemStack var0) {
      int var3 = GlobalsImpl11.member_0132();
      ItemStack var8 = var0;
      if (member_0110(Enchantments.RIPTIDE, var8) > 0) {
         int var9 = 4 ^ 5;
         return true ^ true;
      } else {
         boolean var10002 = true;
         return false;
      }
   }

   public static boolean member_0228(LivingEntity var0) {
      int var3 = GlobalsImpl11.field_054E();
      LivingEntity var8 = var0;
      if (C_0401(Enchantments.AQUA_AFFINITY, var8) > 0) {
         int var9 = 3 >> 1;
         return (3 >> 1 != 0);
      } else {
         boolean var10002 = true;
         return false;
      }
   }

   public static class_7226<Enchantment> Module_DC0F83() {
      int var2 = GlobalsImpl11.field_054E();
      class_7226 var10000 = TextHudElementImpl17;
      if (var2 == 0) {
         if (TextHudElementImpl17 == null) {
            VanillaRegistries.createLookup();
            TextHudElementImpl17 = class_7874.e(Registries.ENCHANTMENT);
         }

         var10000 = TextHudElementImpl17;
      }

      return var10000;
   }

   public static boolean Rusherhack$15(ItemStack var0) {
      int var3 = GlobalsImpl11.field_054E();
      ItemStack var8 = var0;
      if (member_0110(Enchantments.BINDING_CURSE, var8) > 0) {
         int var9 = 4 ^ 5;
         return true ^ true;
      } else {
         boolean var10002 = true;
         return false;
      }
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
