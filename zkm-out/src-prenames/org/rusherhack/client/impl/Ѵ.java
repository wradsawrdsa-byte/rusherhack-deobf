package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import net.minecraft.class_1792;
import net.minecraft.class_2960;
import net.minecraft.class_7922;
import net.minecraft.class_6880.class_6883;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;

public final class Ѵ extends ʀ {
   public boolean ą(class_1792 var1) {
      Ѵ var5 = this;
      ϊ.Ղ();
      List var10002 = ʀ.ɖ();
      Iterator var7 = List.iterator();
      List var4 = var10002;

      while (Iterator.hasNext()) {
         Object var10004 = Iterator.next();

         ƞ var6;
         while ((var6 = (ƞ)var10004).ո == var1) {
            var10004 = var5;
            ʀ.ɖ();
            if (var4 != null) {
               return List.remove(var6);
            }
         }
      }

      boolean var10005 = true;
      return false;
   }

   public boolean Ք(class_1792 var1) {
      ʀ.ɖ();
      Iterator var5 = List.iterator();

      while (Iterator.hasNext()) {
         if (((ƞ)Iterator.next()).ո == var1) {
            int var10006 = 3 >> 1;
            return (3 >> 1 != 0);
         }
      }

      boolean var10005 = true;
      return false;
   }

   public void ԅ(class_1792 var1) {
      class_1792 var2 = var1;
      ą(var2);
      ʀ.ɖ();
      List.add(new ƞ(var2));
   }

   public ƞ Ճ(JsonElement var1) {
      ϊ.Ղ();
      JsonElement.getAsJsonObject();
      JsonElement var10003 = JsonObject.get(BlockReference.$(">\u001a2\u0003"));
      String var5 = JsonElement.getAsString();
      JsonElement var4 = var10003;
      Optional var6 = class_7922.method_10223(class_2960.method_12829(var5));
      new ƞ();
      // [decompilation] dropped constructor call: (class_6883)Optional.get().this((class_1792)class_6883.comp_349());
      if (var4 == null) {
         Setting.Ǭ(true);
      }

      return var6;
   }

   public Ѵ(String var1, File var2) {
      File var3 = var2;
      Ѵ var4 = this;
      this(var1, var3);
   }

   @Override
   public JsonSerializable ƀ(JsonElement var1) {
      JsonElement var2 = var1;
      return Ճ(var2);
   }

   public Ѵ(String var1, String var2) {
      String var3 = var2;
      Ѵ var4 = this;
      this(var1, var3);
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
