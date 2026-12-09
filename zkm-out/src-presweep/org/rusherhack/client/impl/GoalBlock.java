package org.rusherhack.client.impl;

import baritone.api.BaritoneAPI;
import baritone.api.IBaritone;
import baritone.api.IBaritoneProvider;
import baritone.api.pathing.goals.GoalBlock;
import baritone.api.utils.IPlayerContext;
import baritone.api.utils.RotationUtils;
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2338;

public final class GoalBlock extends GoalBlock {
   private final IPlayerContext Ɠ;
   private static final long a = 9062426324329L;
   private static final long b;

   public double heuristic(int var1, int var2, int var3) {
      int var4 = var3;
      GoalBlock var5 = this;
      int var10001 = (int)b;
      boolean var10003 = true;
      return var5.y * var10001 + var5.heuristic(var1, var2, var4);
   }

   public boolean isInGoal(int var1, int var2, int var3) {
      int var13 = var2;
      GoalBlock var16 = this;
      Ѐ.Ǒ();
      class_2338 var7 = getGoalPos();
      GoalBlock var6 = var16;
      BaritoneAPI.getProvider();
      IBaritoneProvider.getPrimaryBaritone();
      IPlayerContext var10003 = IBaritone.getPlayerContext();
      class_2338 var12 = var7;
      RotationUtils.reachable(var10003, var12);
      int var10004 = Optional.isPresent();
      if (var6 == null) {
         if (var10004 != 0) {
            int var20 = 3 >> 1;
            return (3 >> 1 != 0);
         }

         var1 -= var16.x;
         var13 -= var16.y;
         var3 -= var16.z;
         var1 = Math.abs(var1) + Math.abs(var3);
         var10004 = var13;
      }

      if (var6 == null) {
         if (var10004 < 0) {
            int var10007 = 2 ^ 3;
            var10004 = var13 + (2 ^ 3);
         } else {
            var10004 = var13;
         }
      }

      int var14 = Math.abs(var10004);
      var10004 = var1;
      int var10005 = 3 >> 1;
      int var21 = 3 >> 1;
      if (var6 == null) {
         if (var1 <= var10005) {
            boolean var22 = true;
            if (var14 <= 3) {
               int var10006 = 4 ^ 5;
               return true ^ true;
            }
         }

         var10004 = 0;
         boolean var19 = true;
      }

      return (var10004 != 0);
   }

   public GoalBlock(class_2338 var1, IPlayerContext var2) {
      IPlayerContext var3 = var2;
      GoalBlock var4 = this;
      this(var1);
      var4.Ɠ = var3;
   }

   static {
      long var0 = a ^ 74031016001739L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 5227971322797068072L;
      int var6 = (int)var2.doFinal(new byte[]{(byte)(var4 >>> 56), (byte)(var4 >>> 48), (byte)(var4 >>> 40), (byte)(var4 >>> 32), (byte)(var4 >>> 24), (byte)(var4 >>> 16), (byte)(var4 >>> 8), (byte)var4});
      long var7 = (((Object[])var6)[0] & 255L) << 56 | (((Object[])var6)[1] & 255L) << 48 | (((Object[])var6)[2] & 255L) << 40 | (((Object[])var6)[3] & 255L) << 32 | (((Object[])var6)[4] & 255L) << 24 | (((Object[])var6)[5] & 255L) << 16 | (((Object[])var6)[6] & 255L) << 8 | ((Object[])var6)[7] & 255L;
      int var10001 = -1;
      b = var7;
   }
}
