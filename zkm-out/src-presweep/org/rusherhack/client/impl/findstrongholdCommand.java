package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1672;
import net.minecraft.class_243;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.world.EventEntity;
import org.rusherhack.client.api.events.world.EventEntity$Add;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.exceptions.ValidationException;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.utils.MathUtils;

public final class findstrongholdCommand extends Command {
   private class_243 Қ;
   private class_243 BindManagerBaseImpl;
   private class_243 l;
   private class_243 Module_2DCCF9;
   private static final long b = 93761129721224L;
   private static final Map g = new HashMap(13);

   @Subscribe
   private void RusherhackImpl31(EventEntity$Remove var1) {
      String var4 = oeaCommand.ʇ();
      findstrongholdCommand var13 = this;
      class_1297 var5;
      class_1297 var10001 = var5 = EventEntity.getEntity();
      if (var4 != null) {
         if (!(var10001 instanceof class_1672)) {
            return;
         }

         var10001 = var5;
      }

      class_1672 var12 = (class_1672)var10001;
      class_243 var14 = var13.l;
      if (var4 != null) {
         if (var13.l == null) {
            String var15 = "7@\u0003Z\u0005\t\u0014P\u0014\t\u001eOQL\u001fM\u0014[QZ\u0014]]\t\u0001E\u0014H\u0002LQN\u001e\t\u0017\\\u0003]\u0019L\u0003\t\u0010^\u0010PQH\u001fMQ]\u0019[\u001e^QH\u001fF\u0005A\u0014[QF\u001fL_";
            class_243 var10003 = new class_243();
            Object var10006 = class_1672.method_23317();
            this(class_1672.method_23318(), (double)var12, class_1672.method_23321());
            Object var10 = var10006;
            ((findstrongholdCommand)var12).l = (class_243)var10;
            ChatUtils.print(ContextAction.$((String)var10003));
            return;
         }

         var14 = var13.Module_2DCCF9;
      }

      if (var14 == null) {
         new class_243();
         Object var10005 = class_1672.method_23317();
         this(class_1672.method_23318(), (double)var12, class_1672.method_23321());
         Object var11 = var10005;
         ((findstrongholdCommand)var12).Module_2DCCF9 = (class_243)var11;
      }
   }

   @Subscribe
   private void Render$19(EventUpdate var1) {
      long var2 = b ^ 75897705364284L;
      String var4 = oeaCommand.ʇ();
      findstrongholdCommand var18 = this;
      class_243 var10000 = var18.Қ;
      if (var4 != null) {
         if (var18.Қ == null) {
            return;
         }

         var10000 = var18.l;
      }

      if (var4 != null) {
         if (var10000 == null) {
            return;
         }

         var10000 = var18.BindManagerBaseImpl;
      }

      if (var4 != null) {
         if (var10000 == null) {
            return;
         }

         var10000 = var18.Module_2DCCF9;
      }

      if (var10000 != null) {
         int var10002 = 1;
         double[] var19 = new double[4];
         var10002 = true;
         var10002 = 3 ^ 3;
         int var10004 = 1;
         var19[var10002] = var18.BindManagerBaseImpl.field_1352;
         var10004 = 2 ^ 3;
         var19[2 ^ 3] = var18.BindManagerBaseImpl.field_1350;
         int var39 = 1;
         var19[2] = var18.Module_2DCCF9.field_1352;
         var39 = true;
         var19[3] = var18.Module_2DCCF9.field_1350;
         double[] var16 = var19;
         int var29 = 1;
         double[] var20 = new double[4];
         var29 = true;
         var29 = 3 ^ 3;
         var39 = true;
         var20[var29] = var18.Қ.field_1352;
         var39 = 3 & 5;
         var20[3 & 5] = var18.Қ.field_1350;
         boolean var43 = true;
         var20[2] = var18.l.field_1352;
         var43 = true;
         var20[3] = var18.l.field_1350;
         double[] var5 = var20;
         if (var4 != null) {
            double[] var10 = var5;
            double[] var17;
            double[] var21 = var17 = MathUtils.calculateIntersection(var16, var10);
            int var10001 = 3 & 4;
            int var10003 = 1;
            label59:
            if (!Double.isNaN(var21[var10001])) {
               var10003 = 3 & 5;
               boolean var22 = Double.isNaN(var17[3 & 5]);
               if (var4 != null) {
                  if (var22) {
                     break label59;
                  }

                  var10001 = 5 >> 3;
                  boolean var36 = true;
                  var22 = Double.isInfinite(var17[var10001]);
               }

               if (var4 != null) {
                  if (var22) {
                     break label59;
                  }

                  var10003 = 5 >> 2;
                  var22 = Double.isInfinite(var17[5 >> 2]);
               }

               if (!var22) {
                  Object var11;
                  Object var10005 = var11 = null;
                  var18.Қ = (class_243)var11;
                  Object var12 = var10005;
                  var18.l = (class_243)var12;
                  Object var13 = null;
                  var18.BindManagerBaseImpl = (class_243)var13;
                  Object var14 = null;
                  var18.Module_2DCCF9 = (class_243)var14;
                  int var23 = 7438;
                  EventBus.unsubscribe(var18);
                  long var32 = 1552598340183432616L ^ var2;
                  String var25 = ContextAction.$(")\u0013Q\f\u0002\t+\u0013Q\f\u0002");
                  var43 = true;
                  Object[] var33 = new Object[2];
                  var43 = true;
                  var10005 = true;
                  int var10006 = 3 & 4;
                  boolean var10008 = true;
                  var33[var10006] = (int)var17[var10006];
                  var10005 = true;
                  var33[5 >> 2] = (int)var17[5 >> 2];
                  Object[] var15 = var33;
                  ChatUtils.print("Stronghold located at " + String.format(var25, var15));
                  return;
               }
            }

            EventBus.unsubscribe(var18);
            var10001 = 23785;
            long var34 = 7456333213637205059L ^ var2;
            ChatUtils.print(PlayerMessage.$("\u0011\u0004$\t2\ra\u001c3\u0011a\t&\t(\u0006o"));
         }
      }
   }

   public findstrongholdCommand() {
      super(
         ContextAction.$("O\u0018G\u0015Z\u0005[\u001eG\u0016A\u001eE\u0015"),
         PlayerMessage.$(
            "\u0015\u001a(\t/\u000f4\u0004 \u001c$H6\u0000$\u001a$H5\u0000$H\"\u0007.\u001a%\u001ba\u001c.H H2\u001c3\u0007/\u000f)\u0007-\fa\u000b \u0006a\n$"
         )
      );
      int var10003 = 1;
      String[] var10001 = new String[3];
      var10003 = true;
      var10003 = 5 >> 3;
      int var10005 = 1;
      var10001[var10003] = ContextAction.$("\u0005[\u0018H\u001fN\u0004E\u0010]\u0014");
      var10005 = 3 >> 1;
      var10001[3 >> 1] = PlayerMessage.$("\u001b5\u001a.\u0006&\u0000.\u0004%");
      boolean var4 = true;
      var10001[2] = ContextAction.$("\u0014G\u0015Y\u001e[\u0005H\u001d");
      AbstractCommand.addAliases(var10001);
   }

   @CommandExecutor
   private String Rusherhack$65() {
      long var1 = b ^ 35231147322790L;
      String var3 = oeaCommand.ʇ();
      if (Globals.mc.field_1687 != null && Globals.mc.field_1724 != null) {
         Object var8;
         Object var10005 = var8 = null;
         this.Қ = (class_243)var8;
         Object var9 = var10005;
         this.l = (class_243)var9;
         Object var10 = null;
         this.BindManagerBaseImpl = (class_243)var10;
         Object var11 = null;
         this.Module_2DCCF9 = (class_243)var11;
         int var10000 = 2942;
         EventBus.subscribe(this);
         long var10002 = 3092824312536210767L ^ var1;
         return ContextAction.$(
            "%A\u0003F\u0006\t\u0010GQl\bLQF\u0017\t4G\u0015L\u0003\t\u0005FQZ\u0005H\u0003]QZ\u0014H\u0003J\u0019@\u001fNQO\u001e[QHQZ\u0005[\u001eG\u0016A\u001eE\u0015"
         );
      } else {
         throw new ValidationException(PlayerMessage.$("1.\u001da\u00054\u001b5H#\ra\u0001/E&\t,\ra\u001c.H4\u001b$H5\u0000(\u001ba\u000b.\u0005,\t/\fo"));
      }
   }

   @Subscribe
   private void GlobalsImpl(EventEntity$Add var1) {
      String var4 = oeaCommand.ʇ();
      findstrongholdCommand var13 = this;
      class_1297 var5;
      class_1297 var10001 = var5 = EventEntity.getEntity();
      if (var4 != null) {
         if (!(var10001 instanceof class_1672)) {
            return;
         }

         var10001 = var5;
      }

      class_1672 var12 = (class_1672)var10001;
      class_243 var14 = var13.Қ;
      if (var4 != null) {
         if (var13.Қ == null) {
            new class_243();
            Object var10005 = class_1672.method_23317();
            this(class_1672.method_23318(), (double)var12, class_1672.method_23321());
            Object var10 = var10005;
            ((findstrongholdCommand)var12).Қ = (class_243)var10;
            return;
         }

         var14 = var13.BindManagerBaseImpl;
      }

      if (var14 == null) {
         String var15 = "8-\r \u001b$H6\t(\u001coFo";
         class_243 var10003 = new class_243();
         Object var10006 = class_1672.method_23317();
         this(class_1672.method_23318(), (double)var12, class_1672.method_23321());
         Object var11 = var10006;
         ((findstrongholdCommand)var12).BindManagerBaseImpl = (class_243)var11;
         ChatUtils.print(PlayerMessage.$((String)var10003));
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
