package org.rusherhack.client.api.utils;

import java.util.Comparator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiFunction;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.NonNullList;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.player.LocalPlayer;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.Globals;

public final class ContainerUtils implements Globals {
   private static final long keyCodec = 53526079055688L;
   private static final long elementCodec;

   public static int getMenuSize(AbstractContainerMenu var0) {
      String var3 = ItemUtils.member_04AF();
      AbstractContainerMenu var10000 = var0;
      if (var3 == null) {
         if (var0 == null) {
            int var5 = 3 >> 2;
            boolean var7 = true;
            return var5;
         }

         var10000 = var0;
      }

      NonNullList var4 = var10000 instanceof InventoryMenu;
      if (var3 == null) {
         if (var4 != 0) {
            return NonNullList.size();
         }

         var4 = var0.slots;
         int var10001 = NonNullList.size();
         int var10002 = (int)elementCodec;
         boolean var10004 = true;
         var10001 -= var10002;
      }

      return (int)var4;
   }

   public static void loopContainer(AbstractContainerMenu var0, BiFunction<Integer, ItemStack, Boolean> var1) {
      String var4 = ItemUtils.member_04AF();
      AbstractContainerMenu var5 = var0;
      AbstractContainerMenu var10000 = 2 & 5;
      boolean var10002 = true;
      var0 = var10000;

      while (var10000 < getMenuSize(var5)) {
         var10000 = var5;
         AbstractContainerMenu.getSlot((int)var0);
         ItemStack var6 = Slot.getItem();
         Boolean var10003 = (Boolean)BiFunction.apply(Integer.valueOf((int)var0), var6);
         boolean var10004 = Boolean.booleanValue();
         if (var4 == null) {
            if (var10004) {
               return;
            }

            var0++;
         }
      }
   }

   @Nullable
   public static AbstractContainerMenu getContainerMenu() {
      return getContainerMenuFromScreen(Globals.mc.screen);
   }

   public static int findItem(AbstractContainerMenu var0, Predicate<ItemStack> var1, Comparator<ItemStack> var2) {
      AbstractContainerMenu var5 = var0;
      AtomicReference var6 = new AtomicReference();
      boolean var10004 = true;
      AtomicInteger var16 = new AtomicInteger(-1);
      AtomicReference var15 = var6;
      AtomicInteger var14 = var16;
      Comparator var13 = var2;
      Predicate var12 = var1;
      BiFunction var11 = (var4, var5x) -> lambda$findItem$1(var12, var13, var14, var15, (Integer)var4, (ItemStack)var5x);
      loopContainer(var5, var11);
      return AtomicInteger.get();
   }

   public static boolean isContainerEmpty(AbstractContainerMenu var0) {
      AbstractContainerMenu var3 = var0;
      int var10004 = 3 & 5;
      AtomicBoolean var9 = new AtomicBoolean(true & true);
      BiFunction var8 = (var1, var2) -> lambda$isContainerEmpty$2(var9, (Integer)var1, (ItemStack)var2);
      loopContainer(var3, var8);
      return AtomicBoolean.get();
   }

   public static int findItem(AbstractContainerMenu var0, Predicate<ItemStack> var1) {
      Predicate var10 = var1;
      AbstractContainerMenu var11 = var0;
      Object var8 = null;
      Predicate var9 = var10;
      return findItem(var11, var9, (Comparator<ItemStack>)var8);
   }

   @Nullable
   public static AbstractContainerMenu getContainerMenuFromScreen(Screen var0) {
      String var3 = ItemUtils.member_04AF();
      Screen var4 = var0;
      if (Globals.mc.player == null || var4 == null) {
         return null;
      } else if (var4 instanceof AbstractContainerScreen var5) {
         return !LocalPlayer.gN() ? null : AbstractContainerScreen.getMenu();
      } else {
         return null;
      }
   }

   public static boolean isContainerFull(AbstractContainerMenu var0) {
      String var3 = ItemUtils.member_04AF();
      Predicate var8 = ItemStack::isEmpty;
      int var10000 = findItem(var0, var8);
      boolean var10003 = true;
      if (var10000 == -1) {
         int var9 = 4 ^ 5;
         return true ^ true;
      } else {
         boolean var10002 = true;
         return false;
      }
   }

   public static int findItem(AbstractContainerMenu var0, Item var1) {
      Item var10 = var1;
      AbstractContainerMenu var11 = var0;
      Predicate var10001 = var1x -> lambda$findItem$0(var10, (ItemStack)var1x);
      Object var8 = null;
      Predicate var9 = var10001;
      return findItem(var11, var9, (Comparator<ItemStack>)var8);
   }

   static {
      long var0 = keyCodec ^ 15522965563586L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -435535020091957359L;
      int var6 = (int)var2.doFinal(new byte[]{(byte)(var4 >>> 56), (byte)(var4 >>> 48), (byte)(var4 >>> 40), (byte)(var4 >>> 32), (byte)(var4 >>> 24), (byte)(var4 >>> 16), (byte)(var4 >>> 8), (byte)var4});
      long var7 = (((Object[])var6)[0] & 255L) << 56 | (((Object[])var6)[1] & 255L) << 48 | (((Object[])var6)[2] & 255L) << 40 | (((Object[])var6)[3] & 255L) << 32 | (((Object[])var6)[4] & 255L) << 24 | (((Object[])var6)[5] & 255L) << 16 | (((Object[])var6)[6] & 255L) << 8 | ((Object[])var6)[7] & 255L;
      int var10001 = -1;
      elementCodec = var7;
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
