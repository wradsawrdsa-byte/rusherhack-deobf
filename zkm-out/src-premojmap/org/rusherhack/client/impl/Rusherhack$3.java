package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import net.minecraft.class_1792;
import net.minecraft.class_2960;
import net.minecraft.class_7922;
import net.minecraft.class_6880.class_6883;
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.serialize.JsonSerializable;

@Deprecated
public final class Rusherhack$3 extends JsonConfigurationImpl {
   private static final Map p = new HashMap(13);

   @Override
   public JsonSerializable Module_653C6C(JsonElement var1) {
      JsonElement var2 = var1;
      return C_043A(var2);
   }

   public l C_043A(JsonElement var1) {
      JsonObject var5 = JsonElement.getAsJsonObject();
      JsonObject.get(StringCapture.$("&;*\""));
      class_7922.method_10223(class_2960.method_12829(JsonElement.getAsString()));
      class_6883 var10005 = (class_6883)Optional.get();
      class_1792 var4 = (class_1792)class_6883.comp_349();
      JsonObject.get(WindowContentHandlerBase.$("\u0019*\u0016*\b"));
      int var6 = JsonElement.getAsInt();
      return new l(var4, var6);
   }

   public Rusherhack$3() {
      super(StringCapture.$("<*.=,'"), WindowContentHandlerBase.$("\u00131\u001f(\t"));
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
