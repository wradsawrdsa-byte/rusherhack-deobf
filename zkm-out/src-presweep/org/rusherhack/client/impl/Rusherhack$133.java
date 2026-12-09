package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_243;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public final class Rusherhack$133 extends JsonConfigurationImpl {
   private static final Map p = new HashMap(13);

   public Waypoint Ͻ(JsonElement var1) {
      JsonElement var4;
      double var6;
      double var8;
      double var10;
      boolean var13;
      String var14;
      label45: {
         Է.EventImpl6();
         JsonElement.getAsJsonObject();
         JsonObject.get(Timer.$("$Y']"));
         var17 = JsonElement.getAsString();
         JsonObject.get(WindowViewHandlerBase.$("j\fk\u001f|\u001b"));
         var14 = JsonElement.getAsString();
         JsonObject.get(Timer.$("@"));
         var6 = JsonElement.getAsDouble();
         JsonObject.get(WindowViewHandlerBase.$("\u0010"));
         var8 = JsonElement.getAsDouble();
         JsonObject.get(Timer.$("B"));
         var10 = JsonElement.getAsDouble();
         JsonObject.get(WindowViewHandlerBase.$("\rp\u0004|\u0007j\u0000v\u0007"));
         JsonElement.getAsString();
         String var12 = String.toLowerCase();
         JsonElement var10016 = JsonObject.get(Timer.$("]$Y(T/\\"));
         var13 = JsonElement.getAsBoolean();
         Object var15 = null;
         var4 = var10016;
         String var10017 = String.contains(WindowViewHandlerBase.$("\u0006o\fk\u001ev\u001bu\r"));
         if (var4 == null) {
            if (var10017 != false) {
               var16 = Dimension.OVERWORLD;
               break label45;
            }

            var10017 = var12;
            String.contains(Timer.$("$]>P/J"));
         }

         if (var4 == null) {
            if (var10017 != false) {
               var16 = Dimension.NETHER;
               break label45;
            }

            var10017 = var12;
            String.contains(WindowViewHandlerBase.$("\fw\r"));
         }

         if (var10017 != false) {
            var16 = Dimension.END;
         } else {
            var16 = Dimension.OVERWORLD;
         }
      }

      Waypoint var18 = new Waypoint(var17, var14, new class_243(var6, var8, var10), var16);
      Waypoint.setEnabled(var13);
      if (var4 != null) {
         Setting.Ǭ(!Setting.ResizeableWindowImpl3());
      }

      return var18;
   }

   public void CommandImpl14(Waypoint var1) {
      Waypoint var2 = var1;
      Rusherhack$133 var3 = this;
      var3.ý(var2);
      org.rusherhack.client.RusherhackImpl49.Module_1ECB3E();
      ConfigManagerImpl.saveConfig(var3);
   }

   @Override
   public void ý(JsonSerializable var1) {
      JsonSerializable var2 = var1;
      CommandImpl14((Waypoint)var2);
   }

   @Override
   public JsonSerializable Module_653C6C(JsonElement var1) {
      JsonElement var2 = var1;
      return Ͻ(var2);
   }

   public Rusherhack$133() {
      super(WindowViewHandlerBase.$("\u001ex\u0010i\u0006p\u0007m\u001a"));
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String d(byte[] var0) {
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
