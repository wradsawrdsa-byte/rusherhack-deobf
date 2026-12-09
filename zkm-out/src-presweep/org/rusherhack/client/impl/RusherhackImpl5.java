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

public final class RusherhackImpl5 extends JsonConfigurationImpl {
   public boolean ą(class_1792 var1) {
      RusherhackImpl5 var5 = this;
      Rusherhack$131.Ղ();
      List var10002 = JsonConfigurationImpl.ɖ();
      Iterator var7 = List.iterator();
      List var4 = var10002;

      while (Iterator.hasNext()) {
         Object var10004 = Iterator.next();

         Rusherhack$160 var6;
         while ((var6 = (Rusherhack$160)var10004).C_0578 == var1) {
            var10004 = var5;
            JsonConfigurationImpl.ɖ();
            if (var4 != null) {
               return List.remove(var6);
            }
         }
      }

      boolean var10005 = true;
      return false;
   }

   public boolean Ք(class_1792 var1) {
      JsonConfigurationImpl.ɖ();
      Iterator var5 = List.iterator();

      while (Iterator.hasNext()) {
         if (((Rusherhack$160)Iterator.next()).C_0578 == var1) {
            int var10006 = 3 >> 1;
            return (3 >> 1 != 0);
         }
      }

      boolean var10005 = true;
      return false;
   }

   public void ArgImpl12(class_1792 var1) {
      class_1792 var2 = var1;
      ą(var2);
      JsonConfigurationImpl.ɖ();
      List.add(new Rusherhack$160(var2));
   }

   public Rusherhack$160 C_0543(JsonElement var1) {
      Rusherhack$131.Ղ();
      JsonElement.getAsJsonObject();
      JsonElement var10003 = JsonObject.get(BlockReference.$(">\u001a2\u0003"));
      String var5 = JsonElement.getAsString();
      JsonElement var4 = var10003;
      Optional var6 = class_7922.method_10223(class_2960.method_12829(var5));
      new Rusherhack$160();
      // [decompilation] dropped constructor call: (class_6883)Optional.get().this((class_1792)class_6883.comp_349());
      if (var4 == null) {
         Setting.Ǭ(true);
      }

      return var6;
   }

   public RusherhackImpl5(String var1, File var2) {
      File var3 = var2;
      RusherhackImpl5 var4 = this;
      this(var1, var3);
   }

   @Override
   public JsonSerializable Module_653C6C(JsonElement var1) {
      JsonElement var2 = var1;
      return C_0543(var2);
   }

   public RusherhackImpl5(String var1, String var2) {
      String var3 = var2;
      RusherhackImpl5 var4 = this;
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
