package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import net.minecraft.class_1299;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.core.serialize.JsonSerializable;

public final class RusherhackImpl42 extends JsonConfigurationImpl {
   public RusherhackImpl42(String var1, String var2) {
      String var3 = var2;
      RusherhackImpl42 var4 = this;
      this(var1, var3);
   }

   public void Ԉ(class_1299<?> var1) {
      class_1299 var2 = var1;
      Ҭ(var2);
      JsonConfigurationImpl.ɖ();
      List.add(new Rusherhack$115(var2));
   }

   public RusherhackImpl42(String var1, File var2) {
      File var3 = var2;
      RusherhackImpl42 var4 = this;
      this(var1, var3);
   }

   public Rusherhack$115 CommandImpl14(JsonElement var1) {
      JsonElement.getAsJsonObject();
      JsonObject.get(PlayerMessage.$("\r/\u001c(\u001c8<8\u0018$"));
      class_1299.method_5898(JsonElement.getAsString());
      class_1299 var2 = (class_1299)Optional.get();
      return new Rusherhack$115(var2);
   }

   public boolean ƿ(class_1299<?> var1) {
      Rusherhack$131.Ղ();
      List var10002 = JsonConfigurationImpl.ɖ();
      Iterator var6 = List.iterator();
      List var4 = var10002;

      while (Iterator.hasNext()) {
         int var10004 = ((Rusherhack$115)Iterator.next()).ӎ.equals(var1);

         while (var10004 != 0) {
            var10004 = 2 ^ 3;
            int var10006 = 2 ^ 3;
            if (var4 != null) {
               return (var10004 != 0);
            }
         }
      }

      boolean var10005 = true;
      return false;
   }

   public boolean Ҭ(class_1299<?> var1) {
      class_1299 var2 = var1;
      JsonConfigurationImpl.ɖ();
      return List.removeIf(var1x -> lambda$removeEntity$0(var2, (Rusherhack$115)var1x));
   }

   @Override
   public JsonSerializable Module_653C6C(JsonElement var1) {
      JsonElement var2 = var1;
      return CommandImpl14(var2);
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
