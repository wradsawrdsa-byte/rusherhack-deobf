package org.rusherhack.client.impl;

import baritone.api.BaritoneAPI;
import baritone.api.IBaritone;
import baritone.api.IBaritoneProvider;
import baritone.api.Settings.Setting;
import baritone.api.behavior.IPathingBehavior;
import baritone.api.command.manager.ICommandManager;
import baritone.api.pathing.calc.IPath;
import baritone.api.pathing.calc.IPathingControlManager;
import baritone.api.pathing.goals.Goal;
import baritone.api.pathing.goals.GoalBlock;
import baritone.api.process.IBaritoneProcess;
import baritone.api.process.ICustomGoalProcess;
import baritone.api.utils.BetterBlockPos;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.internal.EventBaritoneControl;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.utils.Timer;

public final class RusherhackImpl13 implements IRusherhack2 {
   private static final Map d = new HashMap(13);

   @Override
   public void reloadCommand(boolean var1) {
      boolean var9 = var1;
      Setting var10000 = BaritoneAPI.getSettings().assumeStep;
      Boolean var8 = var9;
      var10000.value = var8;
   }

   @Override
   public void Ѱ(boolean var1) {
      boolean var9 = var1;
      Setting var10000 = BaritoneAPI.getSettings().assumeExternalAutoTool;
      Boolean var8 = var9;
      var10000.value = var8;
   }

   @Override
   public void Ƙ(boolean var1) {
      boolean var10 = var1;
      Setting var10000 = BaritoneAPI.getSettings().assumeWalkOnWater;
      Boolean var8 = var10;
      var10000.value = var8;
      var10000 = BaritoneAPI.getSettings().assumeWalkOnLava;
      Boolean var9 = var10;
      var10000.value = var9;
   }

   @Override
   public void Module_ADEFEA(double var1, double var3, double var5) {
      RusherhackImpl44.ȯ();
      GoalBlock var10 = new GoalBlock((int)var1, (int)var3, (int)var5);
      BaritoneAPI.getProvider();
      IBaritoneProvider.getPrimaryBaritone();
      IBaritone.getCustomGoalProcess();
      ICustomGoalProcess.setGoalAndPath((Goal)var10);
   }

   public static String C_04A8() {
      IPathingBehavior var2;
      IBaritoneProvider var10006;
      label55: {
         StringBuilder var3 = new StringBuilder();
         RusherhackImpl44.ȯ();
         BaritoneAPI.getProvider();
         IBaritoneProvider.getPrimaryBaritone();
         IPathingBehavior var10003 = IBaritone.getPathingBehavior();
         Optional var4 = IPathingBehavior.getPath();
         var2 = var10003;
         StringBuilder.append(Timer.$("h+L\"Q$_p\u0018"));
         var10006 = Optional.isPresent();
         label54:
         if (var2 != null) {
            if (var10006 != false) {
               var10006 = BaritoneAPI.getProvider();
               IBaritoneProvider.getPrimaryBaritone();
               IBaritone.getPathingBehavior();
               boolean var10009 = IPathingBehavior.isPathing();
               if (var2 == null) {
                  break label54;
               }

               if (var10009) {
                  int var10011 = 4 ^ 5;
                  break label55;
               }
            }

            var10006 = false;
         }

         boolean var10008 = true;
      }

      StringBuilder.append((boolean)var10006);
      IBaritoneProvider var10007 = Optional.isPresent();
      if (var2 != null) {
         if (var10007 != false) {
            StringBuilder.append(PlayerInput.$("Um'x&x;iO\u001d"));
            IPath var10010 = (IPath)Optional.get();
            IPath.getDest();
            StringBuilder.append(BetterBlockPos.toString());
         }

         var10007 = BaritoneAPI.getProvider();
         IBaritoneProvider.getPrimaryBaritone();
         IBaritone.getPathingControlManager();
         Optional var5 = IPathingControlManager.mostRecentInControl();
         Optional.isPresent();
      }

      if (var10007 != false) {
         StringBuilder.append(Timer.$("@h\u0018w\t}\u0019kp\u0018"));
         IBaritoneProcess var7 = (IBaritoneProcess)Optional.get();
         StringBuilder.append(IBaritoneProcess.displayName());
      }

      String var6 = StringBuilder.toString();
      if (var2 == null) {
         org.rusherhack.core.setting.Setting.Ǭ(!org.rusherhack.core.setting.Setting.ԉ());
      }

      return var6;
   }

   @Override
   public void χ(class_2338 var1) {
      class_2338 var2 = var1;
      GoalBlock var3 = new GoalBlock(var2);
      BaritoneAPI.getProvider();
      IBaritoneProvider.getPrimaryBaritone();
      IBaritone.getCustomGoalProcess();
      ICustomGoalProcess.setGoalAndPath((Goal)var3);
   }

   public RusherhackImpl13() {
      BaritoneAPI.getProvider();
      IBaritoneProvider.getPrimaryBaritone();
      IBaritone.getPathingControlManager();
      IPathingControlManager.registerProcess(new Rusherhack$154());
   }

   @Subscribe
   private void Ѝ(EventUpdate var1) {
      RusherhackImpl44.ȯ();
      EventBaritoneControl var5 = new EventBaritoneControl();
      EventBus.post(var5);
      Rusherhack$154.CommandImpl14 = EventCancellable.isCancelled();
      if (EventCancellable.isCancelled()) {
         Rusherhack$154.CommandImpl14 = (3 >> 1 != 0);
      }
   }

   @Override
   public void Module_2F0796(String var1) {
      String var2 = var1;
      BaritoneAPI.getProvider();
      IBaritoneProvider.getPrimaryBaritone();
      IBaritone.getCommandManager();
      ICommandManager.execute(var2);
   }

   @Override
   public boolean ListHudElementImpl5() {
      org.rusherhack.core.setting.Setting[] var3 = RusherhackImpl44.ȯ();
      BaritoneAPI.getProvider();
      IBaritoneProvider.getPrimaryBaritone();
      if (var3 != null) {
         IBaritone.getPathingBehavior();
         if (IPathingBehavior.isPathing()) {
            int var10 = 2 ^ 3;
            return true ^ true;
         }

         BaritoneAPI.getProvider();
         IBaritoneProvider.getPrimaryBaritone();
      }

      IBaritone.getPathingControlManager();
      Optional var5;
      Optional var10003 = var5 = IPathingControlManager.mostRecentInControl();
      if (var3 != null) {
         if (Optional.isEmpty()) {
            int var9 = 3 & 4;
            boolean var11 = true;
            return (var9 != 0);
         }

         Optional.get();
      }

      IBaritoneProcess var6;
      Z var7 = (var6 = (IBaritoneProcess)var10003) instanceof ICustomGoalProcess;
      if (var3 != null) {
         label54: {
            if (var7 != 0) {
               var7 = (ICustomGoalProcess)var6;
               if (var3 == null) {
                  break label54;
               }

               if (ICustomGoalProcess.getGoal() != null) {
                  int var10004 = 3 >> 2;
                  boolean var10006 = true;
                  return (var10004 != 0);
               }
            }

            var7 = var6;
         }

         IBaritoneProcess.displayName();
         String.toLowerCase();
         String.contains(PlayerInput.$("M\u0014H\u0006X"));
      }

      if (var3 != null) {
         if (var7 != 0) {
            var7 = 3 & 4;
            boolean var10005 = true;
            return (var8 != 0);
         }

         var7 = var6;
         IBaritoneProcess.isActive();
      }

      return (boolean)var7;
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
