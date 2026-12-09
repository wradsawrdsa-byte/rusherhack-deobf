package org.rusherhack.core.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.class_151;

public class StringSetting extends Setting<String> {
   private final LinkedHashSet<String> ȓ;
   private boolean C_00AA;

   public LinkedHashSet<String> getOptions() {
      return this.ȓ;
   }

   @Override
   public JsonElement serializeValue() {
      JsonPrimitive var10001 = new JsonPrimitive();
      super((String)Setting.getValue());
      return var10001;
   }

   public StringSetting onChange(Runnable var1) {
      Runnable var2 = var1;
      StringSetting var3 = this;
      return (StringSetting)var3.onChange(var2);
   }

   public void setValue(String var1) {
      boolean var4;
      StringSetting var5;
      int var10001;
      label43: {
         var4 = BooleanSetting.i();
         var5 = this;
         var10001 = LinkedHashSet.isEmpty();
         if (var4) {
            if (var10001 == 0) {
               var10001 = 4 ^ 5;
               int var9 = 4 ^ 5;
               break label43;
            }

            var10001 = 0;
         }

         boolean var10003 = true;
      }

      int var7 = var10001;
      if (var4) {
         if (var7 != 0) {
            Iterator var8 = LinkedHashSet.iterator();

            label33:
            while (Iterator.hasNext()) {
               Object var10004 = Iterator.next();

               String var6;
               do {
                  var10004 = var6 = (String)var10004;
                  if (!String.equalsIgnoreCase(var1)) {
                     continue label33;
                  }
               } while (!var4);

               var5.setValue(var6);
               return;
            }

            return;
         }

         var5.setValue(var1);
      }
   }

   public StringSetting setDescription(String var1) {
      String var2 = var1;
      StringSetting var3 = this;
      return (StringSetting)var3.setDescription(var2);
   }

   public StringSetting(String var1, String var2) {
      String var3 = var2;
      StringSetting var4 = this;
      this(var1, "", var3);
   }

   public StringSetting setNameVisible(boolean var1) {
      boolean var9 = var1;
      StringSetting var10 = this;
      boolean var8 = var9;
      var10.C_00AA = var8;
      return var10;
   }

   public boolean isNameVisible() {
      return this.C_00AA;
   }

   public StringSetting onChange(Consumer<String> var1) {
      Consumer var2 = var1;
      StringSetting var3 = this;
      return (StringSetting)var3.onChange(var2);
   }

   @Override
   public boolean deserializeValue(JsonElement var1) {
      label34: {
         boolean var4 = BooleanSetting.ʴ();
         JsonElement var5 = var1;
         JsonElement var10001 = JsonElement.isJsonPrimitive();
         if (!var4) {
            if (var10001 == false) {
               int var8 = 3 & 4;
               boolean var9 = true;
               return (var8 != 0);
            }

            var10001 = var5;
            JsonElement.getAsJsonPrimitive();
            if (var4) {
               break label34;
            }

            JsonPrimitive.isString();
         }

         if (var10001 == false) {
            int var7 = 3 ^ 3;
            boolean var10003 = true;
            return (var7 != 0);
         }
      }

      String var6;
      if ((var6 = JsonElement.getAsString()) == null) {
         int var10002 = 5 >> 3;
         boolean var10004 = true;
         return (var10002 != 0);
      } else {
         setValue(var6);
         int var10005 = 3 & 5;
         return true & true;
      }
   }

   public String parseValue(String var1, boolean var2) {
      boolean var5;
      StringSetting var6;
      int var10001;
      label53: {
         var5 = BooleanSetting.i();
         var6 = this;
         var10001 = LinkedHashSet.isEmpty();
         if (var5) {
            if (var10001 == 0) {
               var10001 = 5 >> 2;
               int var11 = 5 >> 2;
               break label53;
            }

            var10001 = 0;
         }

         boolean var10003 = true;
      }

      int var8 = var10001;
      var10001 = var8;
      if (var5) {
         if (var8 != 0) {
            Iterator var9 = LinkedHashSet.iterator();

            while (Iterator.hasNext()) {
               String var7 = (String)Iterator.next();
               int var10005 = String.equalsIgnoreCase(var1);

               while (var10005 != 0) {
                  var10005 = var2;
                  if (var5) {
                     if (var2 != 0) {
                        var6.setValue(var7);
                     }

                     return var7;
                  }
               }
            }

            return null;
         }

         var10001 = var2;
      }

      if (var10001 != 0) {
         var6.setValue(var1);
      }

      return var1;
   }

   public void addOptions(String... var1) {
      String[] var2 = var1;
      LinkedHashSet.addAll(List.of(var2));
   }

   public StringSetting setHidden(boolean var1) {
      boolean var2 = var1;
      StringSetting var3 = this;
      return (StringSetting)var3.setHidden(var2);
   }

   public StringSetting setShouldSerialize(boolean var1) {
      boolean var2 = var1;
      StringSetting var3 = this;
      return (StringSetting)var3.setShouldSerialize(var2);
   }

   public StringSetting(String var1, String var2, String var3) {
      String var4 = var3;
      StringSetting var5 = this;
      int var10004 = 3 >> 2;
      boolean var10006 = true;
      String[] var6 = new String[var10004];
      var10006 = true;
      this(var1, var2, var4, var6);
   }

   @Override
   public String getDisplayValue() {
      return (String)Setting.getValue();
   }

   public StringSetting(String var1, String var2, String var3, String... var4) {
      String[] var12 = var4;
      StringSetting var13 = this;
      int var10002 = 3 >> 1;
      this(var1, var2, var3);
      var13.ȓ = new LinkedHashSet<>();
      boolean var10004 = true;
      int var11 = var10002;
      var13.C_00AA = (var11 != 0);
      LinkedHashSet.addAll(List.of(var12));
   }

   public StringSetting setVisibility(BooleanSupplier var1) {
      BooleanSupplier var2 = var1;
      StringSetting var3 = this;
      return (StringSetting)var3.setVisibility(var2);
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
