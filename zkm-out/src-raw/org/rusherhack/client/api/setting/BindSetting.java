package org.rusherhack.client.api.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.bind.IBindManager;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.setting.Setting;

public class BindSetting extends Setting<IKey> {
   public BindSetting onChange(Consumer<IKey> var1) {
      Consumer var2 = var1;
      BindSetting var3 = this;
      return (BindSetting)var3.onChange(var2);
   }

   public BindSetting onChange(Runnable var1) {
      Runnable var2 = var1;
      BindSetting var3 = this;
      return (BindSetting)var3.onChange(var2);
   }

   public BindSetting setShouldSerialize(boolean var1) {
      boolean var2 = var1;
      BindSetting var3 = this;
      return (BindSetting)var3.setShouldSerialize(var2);
   }

   public BindSetting(String var1, String var2, IKey var3) {
      IKey var4 = var3;
      BindSetting var5 = this;
      var5./* $VF: Unable to resugar constructor */<init>(var1, var2, var4);
   }

   public BindSetting setHidden(boolean var1) {
      boolean var2 = var1;
      BindSetting var3 = this;
      return (BindSetting)var3.setHidden(var2);
   }

   public BindSetting setDescription(String var1) {
      String var2 = var1;
      BindSetting var3 = this;
      return (BindSetting)var3.setDescription(var2);
   }

   public BindSetting(String var1, IKey var2) {
      IKey var3 = var2;
      BindSetting var4 = this;
      var4./* $VF: Unable to resugar constructor */<init>(var1, var3);
   }

   @Override
   public JsonElement serializeValue() {
      new JsonPrimitive;
      IKey var10003 = (IKey)Setting.getValue();
      int var10006 = 3 & 5;
      var10003./* $VF: Unable to resugar constructor */<init>(IKey.getLabel(true & true));
      return this;
   }

   public BindSetting setVisibility(BooleanSupplier var1) {
      BooleanSupplier var2 = var1;
      BindSetting var3 = this;
      return (BindSetting)var3.setVisibility(var2);
   }

   @Override
   public boolean deserializeValue(JsonElement var1) {
      String var4 = ColorSetting.ʚ();
      BindSetting var5 = this;
      boolean var10001 = JsonElement.isJsonPrimitive();
      if (var4 != null) {
         label27:
         if (var10001) {
            JsonElement.getAsJsonPrimitive();
            BindSetting var10003 = JsonPrimitive.isString();
            if (var4 != null) {
               if (var10003 == false) {
                  break label27;
               }

               var10003 = var5;
               RusherHackAPI.getBindManager();
               JsonElement.getAsJsonPrimitive();
               Setting.setValue(IBindManager.parseKey(JsonPrimitive.getAsString()));
               int var10009 = 4 ^ 5;
            }

            return (boolean)var10003;
         }

         var10001 = false;
         boolean var6 = true;
      }

      return var10001;
   }

   public IKey parseValue(String var1, boolean var2) {
      String var3 = var1;
      RusherHackAPI.getBindManager();
      IKey var4 = IBindManager.parseKey(var3);
      if (var2) {
         Setting.setValue(var4);
      }

      return var4;
   }

   @Override
   public String getDisplayValue() {
      IKey var10001 = (IKey)Setting.getValue();
      return IKey.getDisplayLabel();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
