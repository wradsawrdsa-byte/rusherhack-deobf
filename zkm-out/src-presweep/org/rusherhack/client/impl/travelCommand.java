package org.rusherhack.client.impl;

import baritone.api.BaritoneAPI;
import baritone.api.IBaritone;
import baritone.api.IBaritoneProvider;
import baritone.api.pathing.goals.Goal;
import baritone.api.pathing.goals.GoalBlock;
import baritone.api.process.ICustomGoalProcess;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_243;
import net.minecraft.class_310;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.command.exceptions.ValidationException;

public final class travelCommand extends Command {
   private static final Map g = new HashMap(13);

   public travelCommand() {
      super(RenderContext.$("1x$| f"), Scrollbar.$("h+P\"On^/N'H!R+\u001c:Sn[!\u001c:SnS YnS(\u001c7S;NnK/E>S'R:O"));
   }

   @CommandExecutor
   @CommandExecutor$Argument("waypoint")
   public String Module_C1821F(Waypoint var1) {
      String var4 = oeaCommand.ʇ();
      class_310 var10000 = Globals.mc;
      if (var4 != null) {
         if (Globals.mc.field_1687 == null) {
            throw new ValidationException(RenderContext.$("\u001ce0*(\u007f6~eh *,dhm$g *1ee\u007f6oe~-c6*&e(g$d!$"));
         }

         var10000 = Globals.mc;
      }

      if (var10000.field_1724 != null) {
         label59: {
            Dimension var5;
            Object var10004;
            BaritoneAPI.getProvider();
            IBaritone var7 = IBaritoneProvider.getPrimaryBaritone();
            var13 = Waypoint.getPos();
            var5 = Dimension.getLoaded();
            Waypoint.getDimension();
            var10004 = Dimension.equals(Dimension.OVERWORLD);
            label49:
            if (var4 != null) {
               if (var10004 != 0) {
                  var10004 = var5;
                  boolean var10005 = Dimension.equals(Dimension.NETHER);
                  if (var4 == null) {
                     break label49;
                  }

                  if (var10005) {
                     var13 = class_243.method_18805(0.125, 0.125, 0.125);
                     if (var4 != null) {
                        break label59;
                     }
                  }
               }

               var10004 = var1;
               Waypoint.getDimension();
               Dimension.equals(Dimension.NETHER);
            }

            if (var4 != null) {
               if (var10004 == 0) {
                  break label59;
               }

               var10004 = var5;
               Dimension.equals(Dimension.OVERWORLD);
            }

            if (var10004 != 0) {
               var13 = class_243.method_18805(8.0, 8.0, 8.0);
            }
         }

         GoalBlock var14 = new GoalBlock((int)var13.field_1352, (int)var13.field_1351, (int)var13.field_1350);
         String var15 = "\rS#Q/R*U [n^/N'H!R+\u001c:SnH<]8Y\"\u001c:Sn\u001ekOl\u0012";
         ICustomGoalProcess var10006 = IBaritone.getCustomGoalProcess();
         ICustomGoalProcess.setGoalAndPath((Goal)var14);
         Scrollbar.$((String)var10006);
         int var10009 = 2 ^ 3;
         Object[] var10007 = new Object[2 ^ 3];
         int var16 = 1;
         var16 = 3 ^ 3;
         boolean var10011 = true;
         ((Object[])var16)[var1] = (int)Waypoint.getName();
         Object[] var12 = var10007;
         return String.format((String)var10007, var12);
      } else {
         throw new ValidationException(RenderContext.$("\u001ce0*(\u007f6~eh *,dhm$g *1ee\u007f6oe~-c6*&e(g$d!$"));
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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
