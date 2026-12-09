package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_2596;
import net.minecraft.class_2833;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_746;
import net.minecraft.class_2828.class_2829;
import net.minecraft.class_2828.class_5911;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.command.exceptions.ValidationException;
import org.rusherhack.core.setting.Setting;

public final class CommandImpl4 extends Command {
   private static final Map g = new HashMap(13);

   public CommandImpl4() {
      super(RusherhackImpl25.C_0121("q6k<w"), PlayerMessage.$("\u0015\r-\r1\u00073\u001ca\u001e$\u001a5\u0001\"\t-\u00048"));
      int var10003 = 1;
      String[] var10001 = new String[3];
      var10003 = true;
      var10003 = 5 >> 3;
      int var10005 = 1;
      var10001[var10003] = RusherhackImpl25.C_0121("#b's<d4k!w");
      var10005 = 5 >> 2;
      var10001[5 >> 2] = PlayerMessage.$("\u001e$\u001a5\u0001\"\t-\u000b-\u00011");
      boolean var4 = true;
      var10001[2] = RusherhackImpl25.C_0121("#b's<d4k");
      AbstractCommand.addAliases(var10001);
   }

   @CommandExecutor
   @CommandExecutor$Argument("distance")
   public String Ǆ(double var1) {
      String var5 = oeaCommand.ʇ();
      class_310 var10000 = Globals.mc;
      if (var5 != null) {
         if (Globals.mc.field_1687 == null) {
            throw new ValidationException(PlayerMessage.$("1.\u001da\u00054\u001b5H#\ra\u0001/E&\t,\ra\u001c.H4\u001b$H5\u0000(\u001ba\u000b.\u0005,\t/\fo"));
         }

         var10000 = Globals.mc;
      }

      class_746 var17 = var10000.field_1724;
      if (var5 != null) {
         if (var10000.field_1724 == null) {
            throw new ValidationException(PlayerMessage.$("1.\u001da\u00054\u001b5H#\ra\u0001/E&\t,\ra\u001c.H4\u001b$H5\u0000(\u001ba\u000b.\u0005,\t/\fo"));
         }

         var17 = Globals.mc.field_1724;
         class_746.method_5854();
      }

      Object var18;
      class_1297 var10001;
      if (var17 != null) {
         var18 = 3 & 5;
         var10001 = 3 & 5;
         int var10002 = 3 & 5;
      } else {
         var18 = 0;
         var10001 = 1;
         boolean var22 = true;
      }

      Object var7 = var18;
      if (var7 != 0) {
         var10001 = class_746.method_5854();
      }

      label90: {
         var15 = var10001;
         var10001 = (class_1297)var7;
         if (var5 != null) {
            if (var7 != 0) {
               var10001 = 20;
               boolean var23 = true;
               break label90;
            }

            var10001 = 10;
         }

         boolean var10003 = true;
      }

      int var8 = (int)var10001;
      var8 = (int)Math.ceil(Math.abs(var1 / (double)var8));
      class_634 var20 = 3 ^ 3;
      int var24 = 1;
      class_634 var9 = var20;

      label83: {
         label82: {
            while (true) {
               var24 = 5 >> 2;
               int var10005 = 5 >> 2;
               if (var20 < var8 - var24) {
                  var10001 = (class_1297)var7;
                  if (var5 != null) {
                     label70: {
                        if (var7 != false) {
                           var20 = Globals.mc.field_1724.field_3944;
                           new class_2833();
                           class_1297.method_73189();
                           this(var15, class_1297.method_36455(), (float)var15, class_1297.method_24828());
                           class_634.method_52787((class_2596<?>)var15);
                           if (var5 != null) {
                              break label70;
                           }
                        }

                        var20 = Globals.mc.field_1724.field_3944;
                        int var10006 = 4 ^ 5;
                        class_634.method_52787(new class_5911(true ^ true, Globals.mc.field_1724.field_5976));
                     }

                     var9++;
                     continue;
                  }
               } else {
                  var10001 = var15;
                  class_1297.method_23317();
                  class_1297.method_5814(class_1297.method_23318() + var1, (double)var15, class_1297.method_23321());
                  if (var5 == null) {
                     break;
                  }
               }

               if (var10001 == false) {
                  break label82;
               }

               new class_2833();
               class_1297.method_73189();
               this(var15, class_1297.method_36455(), (float)var15, class_1297.method_24828());
               class_634.method_52787((class_2596<?>)var15);
               break;
            }

            if (var5 != null) {
               break label83;
            }
         }

         new class_2829();
         Object var26 = class_1297.method_23317();
         double var10007 = class_1297.method_23318();
         double var10009 = class_1297.method_23321();
         int var10012 = 2 ^ 3;
         this(var10007, (double)var15, var10009, true ^ true, Globals.mc.field_1724.field_5976);
         class_634.method_52787((class_2596<?>)var26);
      }

      String var27 = RusherhackImpl25.C_0121("\u0001b9b%h's0cu~:ru\"&'7k:d>t");
      int var30 = 4 ^ 5;
      Object[] var29 = new Object[4 ^ 5];
      int var31 = 1;
      var31 = 3 & 4;
      boolean var10011 = true;
      var29[var31] = var1;
      Object[] var14 = var29;
      var27 = String.format(var27, var14);
      if (Setting.ԉ()) {
         oeaCommand.Ǉ("nvRnBc");
      }

      return var27;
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
