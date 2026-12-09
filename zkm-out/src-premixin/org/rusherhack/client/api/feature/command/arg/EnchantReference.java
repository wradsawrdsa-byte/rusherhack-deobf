package org.rusherhack.client.api.feature.command.arg;

import java.lang.runtime.ObjectMethods;
import net.minecraft.IdentifierException;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.resources.ResourceKey;

public final class EnchantReference {
   private final ResourceKey<Enchantment>[] member_0262;
   private final int[] Module_03EAC8;

   public ResourceKey<Enchantment>[] enchantments() {
      return this.member_0262;
   }

   public EnchantReference(ResourceKey<Enchantment>[] var1, int[] var2) {
      int[] var3 = var2;
      EnchantReference var4 = this;
      super();
      var4.member_0262 = var1;
      var4.Module_03EAC8 = var3;
   }

   public int[] levels() {
      return this.Module_03EAC8;
   }

   public static String $(String var0) {
      String var5 = var0;
      int var10000 = (2 ^ 3) << 3 ^ 3 & 5;
      int var10001 = 4 << 4 ^ 3 >> 1 << (3 >> 1);
      int var10002 = (3 ^ 5) << 3 ^ 3 >> 1;
      String var9;
      String var10003 = var9 = var5;
      int var10004 = String.length();
      int var10005 = (int)(new char[var10004]);
      boolean var10007 = true;
      Object var7;
      Object var12 = var7 = var10004 - (2 ^ 3);
      char[] var3 = (char[])var10005;
      String var6 = var10003;
      var10001 = (int)var12;
      int var4 = var10002;

      while (var10001 >= 0) {
         var10001 = (int)var3;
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

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof EnchantReference && java.util.Objects.equals(this.member_0262, ((EnchantReference)var2).member_0262) && java.util.Objects.equals(this.Module_03EAC8, ((EnchantReference)var2).Module_03EAC8));
   }

   public EnchantReference(ResourceKey<Enchantment> var1, int var2) {
      int var6 = var2;
      EnchantReference var7 = this;
      BlockReference.Rusherhack$155();
      int var10004 = 2 ^ 3;
      ResourceKey[] var10002 = new ResourceKey[2 ^ 3];
      int var8 = 1;
      var8 = 3 & 4;
      boolean var10006 = true;
      var10002[var8] = var1;
      int var10005 = 3 & 5;
      int[] var10003 = new int[3 & 5];
      int var10 = 1;
      var10 = 3 ^ 3;
      boolean var10007 = true;
      var10003[var10] = var6;
      this(var10002, var10003);
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
