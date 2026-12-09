package org.rusherhack.client.impl;

import baritone.api.BaritoneAPI;
import baritone.api.IBaritone;
import baritone.api.IBaritoneProvider;
import baritone.api.behavior.IPathingBehavior;
import baritone.api.pathing.goals.Goal;
import baritone.api.pathing.goals.GoalXZ;
import baritone.api.process.ICustomGoalProcess;
import java.util.Optional;
import net.minecraft.class_151;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;

public final class GlobalsImpl9 implements Globals {
   private static int Ǚ = -1;
   private static boolean F;

   public static void σ() {
      boolean var10002 = true;
      Ǚ = -1;
   }

   static {
      boolean var10002 = true;
      int var10000 = 5 >> 3;
      var10002 = true;
      F = (var10000 != 0);
   }

   public static void Ȧ() {
      String var2;
      label86: {
         var2 = Ѐ.Ǒ();
         BaritoneAPI.getProvider();
         IBaritone var3 = IBaritoneProvider.getPrimaryBaritone();
         IBaritone.getPathingBehavior();
         Optional var4 = IPathingBehavior.ticksRemainingInSegment();
         IBaritone.getCustomGoalProcess();
         boolean var10005 = ICustomGoalProcess.isActive();
         if (var2 == null) {
            if (var10005) {
               Optional var10006 = Optional.isEmpty();
               if (var2 == null) {
                  if (var10006 != false) {
                     return;
                  }

                  var10006 = var4;
                  Double var10007 = (Double)Optional.get();
                  double var52;
                  int var10008 = (var52 = Double.doubleValue() - 100.0) == 0.0 ? 0 : (var52 < 0.0 ? -1 : 1);
               }

               if (var2 == null) {
                  if (!(var10006 >= 0)) {
                     return;
                  }

                  var10006 = F;
               }

               if (var2 == null) {
                  if (var10006 != false) {
                     return;
                  }

                  int var10009 = 4 ^ 5;
                  var10006 = Ǚ + (4 ^ 5);
               }

               Ǚ = (int)var10006;
               if (var2 == null) {
                  break label86;
               }
            }

            var10005 = false;
            boolean var18 = true;
         }

         F = var10005;
      }

      int var5;
      class_746 var6;
      label65: {
         class_746 var8 = Ǚ;
         if (var2 == null) {
            switch (Ǚ) {
               case 0:
                  while (false) {
                  }

                  boolean var38 = true;
                  int var17 = class_746.method_31476().field_9181 * 16;
                  var38 = true;
                  var6 = var17 + 8;
                  int var48 = 3 & 5;
                  int var23 = class_746.method_31476().field_9180 - (3 & 5);
                  boolean var49 = true;
                  var23 *= 16;
                  var49 = true;
                  var5 = var23 + 8;
                  break label65;
               case 1:
                  int var35 = 5 >> 2;
                  int var15 = class_746.method_31476().field_9181 + (5 >> 2);
                  boolean var36 = true;
                  var15 *= 16;
                  var36 = true;
                  var6 = var15 + 8;
                  boolean var46 = true;
                  int var22 = class_746.method_31476().field_9180 * 16;
                  var46 = true;
                  var5 = var22 + 8;
                  break label65;
               case 2:
                  boolean var33 = true;
                  int var14 = class_746.method_31476().field_9181 * 16;
                  var33 = true;
                  var6 = var14 + 8;
                  int var43 = 3 >> 1;
                  int var20 = class_746.method_31476().field_9180 + (3 >> 1);
                  boolean var44 = true;
                  var20 *= 16;
                  var44 = true;
                  var5 = var20 + 8;
                  break label65;
               case 3:
                  int var30 = 5 >> 2;
                  int var12 = class_746.method_31476().field_9181 - (5 >> 2);
                  boolean var31 = true;
                  var12 *= 16;
                  var31 = true;
                  var6 = var12 + 8;
                  boolean var10010 = true;
                  int var19 = class_746.method_31476().field_9180 * 16;
                  var10010 = true;
                  var5 = var19 + 8;
                  break label65;
               default:
                  var8 = Globals.mc.field_1724;
                  boolean var26 = true;
                  int var9 = class_746.method_31476().field_9181 * 16;
                  var26 = true;
                  var9 += 8;
            }
         }

         var6 = var8;
         boolean var28 = true;
         int var11 = class_746.method_31476().field_9180 * 16;
         var28 = true;
         var5 = var11 + 8;
      }

      GoalXZ var7 = new GoalXZ((int)var6, var5);
      IBaritone.getCustomGoalProcess();
      ICustomGoalProcess.setGoalAndPath((Goal)var7);
      Ǚ += 3 >> 1;
      int var25 = Ǚ;
      int var40 = 3;
      boolean var51 = true;
      if (var2 == null) {
         if (Ǚ <= 3) {
            return;
         }

         var25 = 3 & 4;
         boolean var41 = true;
      }

      Ǚ = var25;
   }

   public static void Ѐ() {
      boolean var10002 = true;
      Ǚ = -1;
      BaritoneAPI.getProvider();
      IBaritoneProvider.getPrimaryBaritone();
      IBaritone.getCustomGoalProcess();
      F = ICustomGoalProcess.isActive();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
