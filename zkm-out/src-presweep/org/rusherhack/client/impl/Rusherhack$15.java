package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.api.utils.objects.PlayerRelation;
import org.rusherhack.client.api.utils.objects.PlayerRelation$State;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;

public final class Rusherhack$15 extends JsonConfigurationImpl {
   private static final Map p = new HashMap(13);

   @Override
   public JsonSerializable Module_653C6C(JsonElement var1) {
      JsonElement var2 = var1;
      return FileOutput$2(var2);
   }

   public Rusherhack$15() {
      super(PlayerInput.$("O\u0010Q\u0014I\u001cR\u001bN"));
   }

   public PlayerRelation FileOutput$2(JsonElement var1) {
      Ƽ.Β();
      JsonElement.getAsJsonObject();
      JsonObject.get(EnchantReference.$("D1T0_#\\'"));
      String var7 = JsonElement.getAsString();
      JsonObject.get(PlayerInput.$("\\\u0019T\u0014N"));
      String var5 = JsonElement.getAsString();
      JsonElement var10007 = JsonObject.get(EnchantReference.$("1E#E'"));
      PlayerRelation$State var6 = PlayerRelation$State.valueOf(JsonElement.getAsString());
      JsonElement var4 = var10007;
      PlayerRelation var8 = new PlayerRelation(var7, var5, var6);
      if (var4 != null) {
         Setting.Ǭ(false);
      }

      return var8;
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
