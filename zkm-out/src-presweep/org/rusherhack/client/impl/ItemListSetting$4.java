package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_1792;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.setting.ItemListSetting;
import org.rusherhack.client.api.utils.registry.ItemRegistry;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.utils.MathUtils;

public final class ItemListSetting$4 extends ItemListSetting {
   private final HashMap<class_1792, Integer> Ł;
   private static final Map q = new HashMap(13);

   @Override
   public JsonElement serializeElement(class_1792 var1) {
      ItemListSetting$4 var5 = this;
      JsonElement var4 = var5.serializeElement(var1);
      JsonObject var12 = new JsonObject();
      String var10002 = ", # =";
      String var10004 = MathUtils.$("uRyK");
      JsonElement var10 = var4;
      JsonObject.add(var10004, var10);
      String var10003 = StringCapture.$((String)var12);
      Integer var11 = Rusherhack$98(var1);
      JsonObject.addProperty((String)var5, var11);
      return var10003;
   }

   @Override
   public class_1792 deserializeElement(JsonElement var1) {
      String var4 = Ͱ.Շ();
      JsonElement var6 = var1;
      JsonElement var10000 = var6;
      if (var4 != null) {
         if (!(var6 instanceof JsonObject)) {
            return null;
         }

         var10000 = var6;
      }

      JsonObject var5 = (JsonObject)var10000;
      if (!JsonObject.has(MathUtils.$("uRyK"))) {
         return null;
      }

      class_1792 var7;
      if ((var7 = var5.deserializeElement(JsonObject.get(StringCapture.$("&;*\"")))) == null) {
         return null;
      }

      if (var4 != null && JsonObject.has(MathUtils.$("EsJsT"))) {
         HashMap.put(JsonObject.get(StringCapture.$(", # =")), JsonElement.getAsInt());
      }

      return var7;
   }

   public boolean AutoEat(class_1792 var1) {
      class_1792 var2 = var1;
      ItemListSetting$4 var3 = this;
      return var3.add(var2);
   }

   @Override
   public AbstractCommand createAddCommand(AbstractCommand var1) {
      AbstractCommand var2 = var1;
      ItemListSetting$4 var3 = this;
      return new AbstractCommand$4(var3, var2, MathUtils.$("GxB"), StringCapture.$("\u000e++<o.!o&;*\"o; o;'*o#&<;"));
   }

   @Override
   public String[] getElementAttributes(class_1792 var1) {
      class_1792 var5 = var1;
      ItemListSetting$4 var6 = this;
      if (var5 == null) {
         int var10002 = 1;
         String[] var7 = new String[2];
         var10002 = true;
         var10002 = 3 ^ 3;
         int var10004 = 1;
         var7[var10002] = MathUtils.$("URyK");
         var10004 = 2 ^ 3;
         var7[2 ^ 3] = StringCapture.$("\f # =");
         return var7;
      } else {
         int var4 = Rusherhack$98(var5);
         int var10003 = 1;
         String[] var10001 = new String[2];
         var10003 = true;
         var10003 = 3 >> 2;
         boolean var10005 = true;
         ((Object[])var10003)[var6] = (int)ItemListSetting.getElementDisplayName(var5);
         int var10006 = 3 >> 1;
         var10001[3 >> 1] = Integer.toHexString(var4);
         return var10001;
      }
   }

   @Override
   public boolean add(Object var1) {
      Object var2 = var1;
      return AutoEat((class_1792)var2);
   }

   public ItemListSetting$4(Ͱ var1, String var2, String var3) {
      String var4 = var3;
      ItemListSetting$4 var5 = this;
      var5.k = var1;
      int var10005 = 3 & 5;
      this(var2, var4, true & true, ItemRegistry.getItems(StringCapture.$("<':#$*=<")));
      var5.Ł = new HashMap<>();
   }

   @Override
   public void reset(boolean var1) {
      boolean var2 = var1;
      ItemListSetting$4 var3 = this;
      var3.reset(var2);
      HashMap.clear();
   }

   public int Rusherhack$98(class_1792 var1) {
      ItemListSetting$4 var2 = this;
      Integer var10002 = HashMap.getOrDefault(var2.k.Ӻ, ColorSetting.getValueRGB());
      return Integer.intValue();
   }

   @Override
   public void clear() {
      HashMap var10001 = this.Ł;
      HashMap.clear();
      var10001.clear();
   }

   public void ArgImpl3(class_1792 var1, int var2) {
      String var5 = Ͱ.Շ();
      class_1792 var6 = var1;
      if (var5 != null && AutoEat(var6)) {
         HashMap.put(var6, var2);
      }
   }

   private static class_151 d(class_151 var0) {
      return var0;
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
