package org.rusherhack.client.api.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_1792;
import net.minecraft.class_2561;
import net.minecraft.class_5250;
import org.rusherhack.client.api.utils.registry.ItemRegistry;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.StringUtils;
import org.rusherhack.core.utils.Timer;

public class ItemListSetting extends ListSetting<class_1792> {
   private static final Map n = new HashMap(13);

   public String[] getElementAttributes(class_1792 var1) {
      class_1792 var2 = var1;
      ItemListSetting var3 = this;
      if (var2 == null) {
         int var8 = 5 >> 2;
         String[] var5 = new String[5 >> 2];
         int var9 = 1;
         var9 = 2 & 5;
         boolean var11 = true;
         var5[var9] = StringUtils.$("-%\u0001<");
         return var5;
      } else {
         int var10002 = 1;
         String[] var4 = new String[1];
         var10002 = true;
         var10002 = 3 ^ 3;
         boolean var10004 = true;
         ((Object[])var10002)[var3] = (int)getElementDisplayName(var2);
         return var4;
      }
   }

   @Override
   public AbstractCommand createAddCommand(AbstractCommand var1) {
      AbstractCommand var2 = var1;
      ItemListSetting var3 = this;
      return new ItemListSetting$1(var3, var2, Timer.$("Y.\\"), StringUtils.$("%5\u0000\"D0\nq\r%\u0001<D%\u000bq\u00109\u0001q\b8\u0017%"));
   }

   public class_1792 parseElement(String var1) {
      String var4 = ColorSetting.CommandImpl5();
      String var5 = var1;
      class_1792[] var6;
      if ((var6 = ItemRegistry.getItems(var5)).length == 0) {
         return null;
      }

      int var10001 = 2 & 5;
      boolean var10003 = true;
      return var6[var10001];
   }

   public JsonElement serializeElement(class_1792 var1) {
      class_1792 var2 = var1;
      return new JsonPrimitive(ItemRegistry.getID(var2));
   }

   @Override
   public AbstractCommand createCommand(AbstractCommand var1) {
      AbstractCommand var2 = var1;
      ItemListSetting var3 = this;
      return var3.createCommand(var2);
   }

   public String getElementDisplayName(class_1792 var1) {
      class_2561.method_43471(class_1792.method_7876());
      return class_5250.getString();
   }

   @Override
   public AbstractCommand createRemoveCommand(AbstractCommand var1) {
      AbstractCommand var5 = var1;
      ItemListSetting var7 = this;
      ColorSetting.CommandImpl5();
      ItemListSetting$2 var6;
      ItemListSetting$2 var10001 = var6 = new ItemListSetting$2(
         var7, var5, Timer.$("8]'W<]"), StringUtils.$("\u0003\u0001<\u000b'\u0001\"D0\nq\r%\u0001<D7\u0016>\tq\u00109\u0001q\b8\u0017%")
      );
      int var10004 = 1;
      String[] var10002 = new String[3];
      var10004 = true;
      var10004 = 3 >> 2;
      int var10006 = 1;
      var10002[var10004] = Timer.$("8U");
      var10006 = 5 >> 2;
      var10002[5 >> 2] = StringUtils.$("\u00004\b4\u00104");
      boolean var11 = true;
      var10002[2] = Timer.$("\\/T");
      AbstractCommand.addAliases(var10002);
      ItemListSetting$2 var4 = var10001;
      if (var4 == null) {
         Setting.Ǭ(false);
      }

      return var6;
   }

   public class_1792 deserializeElement(JsonElement var1) {
      String var4 = ColorSetting.CommandImpl5();
      JsonElement var10000 = var1;
      if (var4 != null) {
         if (!(var1 instanceof JsonPrimitive)) {
            return null;
         }

         var10000 = var1;
      }

      JsonPrimitive var6 = (JsonPrimitive)var10000;
      return JsonPrimitive.isString() ? parseElement(JsonPrimitive.getAsString()) : null;
   }

   @Override
   public Collection<class_1792> getPossibleElements() {
      return Map.values();
   }

   public ItemListSetting(String var1, String var2, class_1792... var3) {
      class_1792[] var4 = var3;
      ItemListSetting var5 = this;
      this(var1, var2, new HashSet<>(List.of(var4)));
   }

   public ItemListSetting(String var1, class_1792... var2) {
      class_1792[] var3 = var2;
      ItemListSetting var4 = this;
      this(var1, "", new HashSet<>(List.of(var3)));
   }

   @Override
   public AbstractCommand createListCommand(AbstractCommand var1) {
      AbstractCommand var2 = var1;
      ItemListSetting var3 = this;
      return new ItemListSetting$3(var3, var2, StringUtils.$("\b8\u0017%"), Timer.$("\u0006Q9LjL\"]jQ>]'KjQ$\u0018>P/\u0018&Q9L"));
   }

   public ItemListSetting(String var1, String var2, boolean var3, class_1792... var4) {
      class_1792[] var5 = var4;
      ItemListSetting var6 = this;
      this(var1, var2, var3, new HashSet<>(List.of(var5)));
   }

   private static class_151 c(class_151 var0) {
      return var0;
   }

   private static String c(byte[] var0) {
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
