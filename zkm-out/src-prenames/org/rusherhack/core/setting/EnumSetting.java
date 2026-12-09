package org.rusherhack.core.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.class_151;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.utils.StringUtils;

public class EnumSetting<T extends Enum<?>> extends Setting<T> {
   @Override
   public String getDisplayValue() {
      Enum var10001 = (Enum)Setting.getValue();
      return StringUtils.toTitleCase(Enum.name());
   }

   public EnumSetting<T> onChange(Consumer<T> var1) {
      Consumer var2 = var1;
      EnumSetting var3 = this;
      return (EnumSetting<T>)var3.onChange(var2);
   }

   public EnumSetting<T> setDescription(String var1) {
      String var2 = var1;
      EnumSetting var3 = this;
      return (EnumSetting<T>)var3.setDescription(var2);
   }

   public EnumSetting<T> setHidden(boolean var1) {
      boolean var2 = var1;
      EnumSetting var3 = this;
      return (EnumSetting<T>)var3.setHidden(var2);
   }

   public void decrement() {
      ((Enum)Setting.getValue()).getClass();
      Enum[] var5 = (Enum[])Class.getEnumConstants();
      Enum var10003 = (Enum)Setting.getValue();
      int var10004 = Enum.ordinal();
      int var10005 = 3 >> 1;
      int var10007 = 3 >> 1;
      int var4;
      if ((var4 = var10004 - var10005) < 0) {
         int var10006 = var5.length;
         int var10009 = 2 ^ 3;
         Setting.setValue(var5[var10006 - (2 ^ 3)]);
      } else {
         Setting.setValue(var5[var4]);
      }
   }

   public EnumSetting<T> onChange(Runnable var1) {
      Runnable var2 = var1;
      EnumSetting var3 = this;
      return (EnumSetting<T>)var3.onChange(var2);
   }

   public EnumSetting(String var1, T var2) {
      Enum var3 = var2;
      EnumSetting var4 = this;
      this(var1, (T)var3);
   }

   @Override
   public JsonElement serializeValue() {
      new JsonPrimitive();
      // [decompilation] dropped constructor call: (Enum)Setting.getValue().this(Enum.name());
      return this;
   }

   public EnumSetting<T> setShouldSerialize(boolean var1) {
      boolean var2 = var1;
      EnumSetting var3 = this;
      return (EnumSetting<T>)var3.setShouldSerialize(var2);
   }

   public String[] getOptions(boolean var1) {
      BooleanSetting.i();
      Class var10002 = ((Enum)Setting.getValue()).getClass();
      Enum[] var7;
      String[] var10003 = new String[(var7 = (Enum[])Class.getEnumConstants()).length];
      boolean var10005 = true;
      String[] var6 = var10003;
      Class var4 = var10002;
      String[] var9 = 3 >> 2;
      boolean var10004 = true;
      String[] var8 = var9;

      while (true) {
         if (!(var9 < var7.length)) {
            var9 = var6;
            break;
         }

         var9 = var6;
         if (var4 == false) {
            break;
         }

         Enum var10;
         String var11;
         if (var1) {
            var10 = var7[var8];
            var11 = StringUtils.toTitleCase(Enum.name());
         } else {
            var10 = var7[var8];
            var11 = Enum.name();
         }

         var8[var10] = var11;
         var8++;
      }

      return var9;
   }

   public EnumSetting(String var1, String var2, T var3) {
      Enum var4 = var3;
      EnumSetting var5 = this;
      this(var1, var2, (T)var4);
   }

   public EnumSetting<T> setVisibility(BooleanSupplier var1) {
      BooleanSupplier var2 = var1;
      EnumSetting var3 = this;
      return (EnumSetting<T>)var3.setVisibility(var2);
   }

   @Override
   public AbstractCommand createCommand(AbstractCommand var1) {
      AbstractCommand var2 = var1;
      EnumSetting var3 = this;
      return new EnumSetting$1(var3, var2, var3);
   }

   public void increment() {
      ((Enum)Setting.getValue()).getClass();
      Enum[] var5 = (Enum[])Class.getEnumConstants();
      Enum var10003 = (Enum)Setting.getValue();
      int var10004 = Enum.ordinal();
      int var10007 = 3 & 5;
      int var4;
      var10004 = var4 = var10004 + (3 & 5);
      int var10005 = var5.length;
      int var10006 = 5 >> 2;
      int var10008 = 5 >> 2;
      if (var10004 > var10005 - var10006) {
         var10006 = 3 >> 2;
         boolean var8 = true;
         Setting.setValue(var5[var10006]);
      } else {
         Setting.setValue(var5[var4]);
      }
   }

   public T parseValue(String var1, boolean var2) {
      BooleanSetting.i();
      Class var10002 = ((Enum)Setting.getValue()).getClass();
      Enum[] var9;
      int var7 = (var9 = (Enum[])Class.getEnumConstants()).length;
      Class var5 = var10002;
      Enum var12 = 2 & 5;
      boolean var10004 = true;
      Enum var8 = var12;

      while (true) {
         if (!(var12 < var7)) {
            return null;
         }

         Enum var11;
         var12 = var11 = var9[var8];
         String var10 = Enum.name();
         var10004 = String.equalsIgnoreCase(var1);
         if (var5 != false) {
            if (!var10004) {
               StringUtils.toTitleCase(var10);
               boolean var10005 = String.equalsIgnoreCase(var1);
               if (var5 == false) {
                  continue;
               }

               if (!var10005) {
                  var8++;
                  continue;
               }
            }

            var14 = var11;
            if (var5 == false) {
               break;
            }

            var11 = var11;
            var10004 = var2;
         }

         if (var10004) {
            Setting.setValue(var11);
         }

         var14 = var11;
         break;
      }

      return (T)var14;
   }

   @Override
   public boolean deserializeValue(JsonElement var1) {
      boolean var4 = BooleanSetting.ʴ();
      JsonElement var10 = var1;
      boolean var10001 = JsonElement.isJsonPrimitive();
      if (!var4) {
         if (var10001) {
            JsonElement.getAsJsonPrimitive();
            boolean var10003 = JsonPrimitive.isString();
            if (var4) {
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

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
