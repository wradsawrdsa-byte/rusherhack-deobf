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
import net.minecraft.class_151;
import net.minecraft.class_1703;
import net.minecraft.class_1723;
import net.minecraft.class_1735;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2371;
import net.minecraft.class_437;
import net.minecraft.class_465;
import net.minecraft.class_746;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.Globals;

public final class ContainerUtils implements Globals {
   private static final long a = 53526079055688L;
   private static final long b;

   public static int getMenuSize(class_1703 var0) {
      String var3 = ItemUtils.member_04AF();
      class_1703 var10000 = var0;
      if (var3 == null) {
         if (var0 == null) {
            int var5 = 3 >> 2;
            boolean var7 = true;
            return var5;
         }

         var10000 = var0;
      }

      class_2371 var4 = var10000 instanceof class_1723;
      if (var3 == null) {
         if (var4 != 0) {
            return class_2371.size();
         }

         var4 = var0.field_7761;
         int var10001 = class_2371.size();
         int var10002 = (int)b;
         boolean var10004 = true;
         var10001 -= var10002;
      }

      return (int)var4;
   }

   public static void loopContainer(class_1703 var0, BiFunction<Integer, class_1799, Boolean> var1) {
      String var4 = ItemUtils.member_04AF();
      class_1703 var5 = var0;
      class_1703 var10000 = 2 & 5;
      boolean var10002 = true;
      var0 = var10000;

      while (var10000 < getMenuSize(var5)) {
         var10000 = var5;
         class_1703.method_7611((int)var0);
         class_1799 var6 = class_1735.method_7677();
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
   public static class_1703 getContainerMenu() {
      return getContainerMenuFromScreen(Globals.mc.field_1755);
   }

   public static int findItem(class_1703 var0, Predicate<class_1799> var1, Comparator<class_1799> var2) {
      class_1703 var5 = var0;
      AtomicReference var6 = new AtomicReference();
      boolean var10004 = true;
      AtomicInteger var16 = new AtomicInteger(-1);
      AtomicReference var15 = var6;
      AtomicInteger var14 = var16;
      Comparator var13 = var2;
      Predicate var12 = var1;
      BiFunction var11 = (var4, var5x) -> lambda$findItem$1(var12, var13, var14, var15, (Integer)var4, (class_1799)var5x);
      loopContainer(var5, var11);
      return AtomicInteger.get();
   }

   public static boolean isContainerEmpty(class_1703 var0) {
      class_1703 var3 = var0;
      int var10004 = 3 & 5;
      AtomicBoolean var9 = new AtomicBoolean(true & true);
      BiFunction var8 = (var1, var2) -> lambda$isContainerEmpty$2(var9, (Integer)var1, (class_1799)var2);
      loopContainer(var3, var8);
      return AtomicBoolean.get();
   }

   public static int findItem(class_1703 var0, Predicate<class_1799> var1) {
      Predicate var10 = var1;
      class_1703 var11 = var0;
      Object var8 = null;
      Predicate var9 = var10;
      return findItem(var11, var9, (Comparator<class_1799>)var8);
   }

   @Nullable
   public static class_1703 getContainerMenuFromScreen(class_437 var0) {
      String var3 = ItemUtils.member_04AF();
      class_437 var4 = var0;
      if (Globals.mc.field_1724 == null || var4 == null) {
         return null;
      } else if (var4 instanceof class_465 var5) {
         return !class_746.method_45015() ? null : class_465.method_17577();
      } else {
         return null;
      }
   }

   public static boolean isContainerFull(class_1703 var0) {
      String var3 = ItemUtils.member_04AF();
      Predicate var8 = class_1799::method_7960;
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

   public static int findItem(class_1703 var0, class_1792 var1) {
      class_1792 var10 = var1;
      class_1703 var11 = var0;
      Predicate var10001 = var1x -> lambda$findItem$0(var10, (class_1799)var1x);
      Object var8 = null;
      Predicate var9 = var10001;
      return findItem(var11, var9, (Comparator<class_1799>)var8);
   }

   static {
      long var0 = a ^ 15522965563586L;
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
      b = var7;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
