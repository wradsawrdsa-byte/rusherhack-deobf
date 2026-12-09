package org.rusherhack.client.impl;

import baritone.api.BaritoneAPI;
import baritone.api.IBaritone;
import baritone.api.IBaritoneProvider;
import baritone.api.command.manager.ICommandManager;
import baritone.api.pathing.goals.Goal;
import baritone.api.pathing.goals.GoalStrictDirection;
import baritone.api.process.IBuilderProcess;
import baritone.api.process.ICustomGoalProcess;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.core.setting.Setting;

public final class RusherhackImpl9 {
   private static int Ŝ;
   private static int Rusherhack$41;
   private static String[] ListHudElementImpl4;
   private static final Map d = new HashMap(13);

   public static void C_0247() {
      ƥ();
      int var10001 = 3 >> 2;
      boolean var10003 = true;
      Ŝ = var10001;
      int var10000 = 5 >> 3;
      boolean var10002 = true;
      Rusherhack$41 = var10000;
   }

   static {
      T((String[])null);
      int var10000 = 3 ^ 3;
      boolean var10002 = true;
      Ŝ = var10000;
      var10000 = 2 & 5;
      var10002 = true;
      Rusherhack$41 = var10000;
   }

   public static void Rusherhack() {
      BaritoneAPI.getProvider();
      IBaritoneProvider.getPrimaryBaritone();
      IBaritone.getCustomGoalProcess();
      ICustomGoalProcess.setGoal((Goal)null);
   }

   public static void C_0207(int var0, int var1) {
      String[] var4;
      Object var9;
      label99: {
         var4 = ƥ();
         Object var5 = var1;
         var1 = var0;
         var9 = var1;
         if (var4 == null) {
            int var10003 = 1;
            if (var1 == 2) {
               var9 = var5;
               if (var4 != null) {
                  break label99;
               }

               int var10001 = 3 >> 1;
               var10003 = 3 >> 1;
               if (var5 == var10001) {
                  var9 = RusherhackImpl44.C_02C1;
                  IRusherhack2.ListHudElementImpl5();
                  break label99;
               }
            }

            var9 = BaritoneAPI.getProvider();
            IBaritoneProvider.getPrimaryBaritone();
            IBaritone.getBuilderProcess();
            IBuilderProcess.isActive();
         }

         if (var4 == null) {
            Object var10004;
            label85: {
               if (var9 != 0) {
                  if (var4 != null) {
                     break label85;
                  }

                  if (var5 == Rusherhack$41) {
                     if (var4 != null) {
                        break label85;
                     }

                     if (var1 == Ŝ) {
                        return;
                     }
                  }
               }

               BaritoneAPI.getProvider();
               IBaritoneProvider.getPrimaryBaritone();
               IBaritone.getCommandManager();
               ICommandManager.execute("tunnel " + var1 + " " + var5 + " 100");
               Ŝ = (int)var1;
               var10004 = var5;
            }

            Rusherhack$41 = (int)var10004;
         }

         return;
      }

      label76: {
         label100: {
            if (var4 == null) {
               if (var9 == 0) {
                  break label100;
               }

               var9 = Rusherhack$41;
            }

            int var10 = 3 >> 1;
            int var12 = 3 >> 1;
            if (var4 == null) {
               if (var9 != var10) {
                  break label100;
               }

               var9 = Ŝ;
               var10 = 2;
               boolean var13 = true;
            }

            if (var9 == var10) {
               break label76;
            }
         }

         new GoalStrictDirection();
         class_746 var10002 = Globals.mc.field_1724;
         this(Globals.mc.field_1724, class_746.method_5735());
         class_746 var6 = var10002;
         BaritoneAPI.getProvider();
         IBaritoneProvider.getPrimaryBaritone();
         IBaritone.getCustomGoalProcess();
         ICustomGoalProcess.setGoalAndPath((Goal)var6);
         boolean var10007 = true;
         Ŝ = 2;
         Rusherhack$41 = 3 & 5;
      }

      if (var4 != null) {
         Setting.Ǭ(!Setting.ԉ());
      }
   }

   public static void T(String[] var0) {
      ListHudElementImpl4 = var0;
   }

   public static String[] ƥ() {
      return ListHudElementImpl4;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
