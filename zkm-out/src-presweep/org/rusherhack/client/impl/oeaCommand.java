package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.api.utils.RotationUtils;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.command.CommandUtils;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.command.exceptions.ValidationException;

public final class oeaCommand extends Command {
   private static String Ӵ;
   private static final long b = 17230665847954L;
   private static final Map g = new HashMap(13);

   @CommandExecutor
   @CommandExecutor$Argument("value")
   public String C_050D(double var1) {
      long var3 = b ^ 68761250075894L;
      String var5 = ʇ();
      if (Globals.mc.field_1687 != null && Globals.mc.field_1724 != null) {
         class_746.method_36456((float)var1);
         int var10001 = 10024;
         long var10002 = 7433369810698724750L ^ var3;
         String var11 = CommandUtils.$("\u001eD9\u00014N8SmX,VmU\"\u0001hR");
         int var10004 = 2 ^ 3;
         Object[] var12 = new Object[2 ^ 3];
         int var13 = 1;
         var13 = 3 >> 2;
         boolean var10006 = true;
         var12[var13] = var1;
         Object[] var10 = var12;
         return String.format(var11, var10);
      } else {
         throw new ValidationException(
            BindManagerBase.$("\u001b\u00147[/\u000e1\u000fb\u0019'[+\u0015o\u001c#\u0016'[6\u0014b\u000e1\u001eb\u000f*\u00121[!\u0014/\u0016#\u0015&U")
         );
      }
   }

   @CommandExecutor
   @CommandExecutor$Argument("waypoint")
   public String ƛ(Waypoint var1) {
      float[] var10002 = RotationUtils.getRotations(Waypoint.getPos());
      int var10003 = 3 >> 2;
      boolean var10005 = true;
      return C_050D(var10002[var10003]);
   }

   public oeaCommand() {
      super(BindManagerBase.$("\u0002#\f"), CommandUtils.$("b%@#F(\u00014N8SmX,V"));
   }

   public static void Ǉ(String var0) {
      Ӵ = var0;
   }

   public static String ʇ() {
      return Ӵ;
   }

   static {
      Ǉ("x0phEc");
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
