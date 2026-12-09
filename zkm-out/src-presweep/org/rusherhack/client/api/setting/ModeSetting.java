package org.rusherhack.client.api.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.impl.render.RenderImpl4;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.setting.OptionSetting;
import org.rusherhack.core.setting.Setting;

public final class ModeSetting<T extends INamed> extends OptionSetting<T> {
   private static final Map i = new HashMap(13);

   @Override
   public boolean deserializeValue(JsonElement var1) {
      String var4 = ColorSetting.CommandImpl5();
      JsonElement var10 = var1;
      boolean var10001 = JsonElement.isJsonPrimitive();
      if (var4 != null) {
         if (var10001) {
            JsonElement.getAsJsonPrimitive();
            boolean var10003 = JsonPrimitive.isString();
            if (var4 == null) {
               return (boolean)var10;
            }

            if (var10003) {
               String var10005 = JsonElement.getAsString();
               int var9 = 3 >> 1;
               if (parseValue(var10005, (var9 != 0)) != null) {
                  int var12 = 4 ^ 5;
                  return true ^ true;
               }

               boolean var10007 = true;
               return false;
            }
         }

         var10001 = false;
         boolean var11 = true;
      }

      return var10001;
   }

   @Override
   public String getDisplayValue() {
      String var3 = ColorSetting.CommandImpl5();
      INamed var5;
      return (var5 = (INamed)Setting.getValue()) == null ? RenderImpl4.Module_1A2A56("\u001bm\u0019t") : INamed.getDisplayName();
   }

   public ModeSetting<T> setVisibility(BooleanSupplier var1) {
      BooleanSupplier var2 = var1;
      ModeSetting var3 = this;
      return (ModeSetting<T>)var3.setVisibility(var2);
   }

   public ModeSetting<T> setHidden(boolean var1) {
      boolean var2 = var1;
      ModeSetting var3 = this;
      return (ModeSetting<T>)var3.setHidden(var2);
   }

   public ModeSetting(String var1, T var2, T... var3) {
      INamed[] var4 = var3;
      ModeSetting var5 = this;
      this(var1, (T)var2, (T[])var4);
   }

   public T parseValue(String var1, boolean var2) {
      INamed var7 = this;
      ColorSetting.CommandImpl5();
      ArrayList var10001 = ((OptionSetting)var7).options;
      Iterator var6 = ArrayList.iterator();
      ArrayList var5 = var10001;

      label59:
      while (true) {
         Iterator var10002 = Iterator.hasNext();

         while (var10002 != false) {
            var10002 = var6;
            if (var5 != null && (this = (INamed)Iterator.next()) == null) {
               continue label59;
            }

            String[] var8;
            int var9 = (var8 = INamed.getAliases()).length;
            String var10004 = 2 & 5;
            boolean var10006 = true;
            String var10 = var10004;

            while (true) {
               if (!(var10004 < var9)) {
                  continue label59;
               }

               String var11 = var8[var10];
               var10004 = var1;
               boolean var10005 = String.equalsIgnoreCase(var11);
               if (var5 == null || var5 == null) {
                  break;
               }

               if (var5 != null) {
                  if (var10005) {
                     if (var2) {
                        Setting.setValue(this);
                     }

                     return (T)this;
                  }

                  var10++;
               }
            }
         }

         return null;
      }
   }

   public ModeSetting<T> setDescription(String var1) {
      String var2 = var1;
      ModeSetting var3 = this;
      return (ModeSetting<T>)var3.setDescription(var2);
   }

   public ModeSetting(String var1, String var2, T var3, T... var4) {
      INamed[] var5 = var4;
      ModeSetting var6 = this;
      this(var1, var2, (T)var3, (T[])var5);
   }

   @Override
   public JsonElement serializeValue() {
      INamed var4 = (INamed)Setting.getValue();
      JsonPrimitive var10001 = new JsonPrimitive();
      Object var10003;
      if (var4 == null) {
         var10003 = RenderContext.$("+\u007f)f");
      } else {
         var10003 = var4;
         INamed.getName();
      }

      this((String)var10003);
      return var10001;
   }

   public ModeSetting<T> setShouldSerialize(boolean var1) {
      boolean var2 = var1;
      ModeSetting var3 = this;
      return (ModeSetting<T>)var3.setShouldSerialize(var2);
   }

   public ModeSetting<T> onChange(Runnable var1) {
      Runnable var2 = var1;
      ModeSetting var3 = this;
      return (ModeSetting<T>)var3.onChange(var2);
   }

   public ModeSetting<T> onChange(Consumer<T> var1) {
      Consumer var2 = var1;
      ModeSetting var3 = this;
      return (ModeSetting<T>)var3.onChange(var2);
   }

   private static class_151 c(class_151 var0) {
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
