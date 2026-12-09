package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;

public final class JsonSerializableImpl2 implements JsonSerializable, IBindable, INamed {
   private final List<String> BindManagerBaseImpl;
   private String member_028D;
   private static final Map d = new HashMap(13);

   public JsonSerializableImpl2() {
      String var7 = "unnamed";
      this.member_028D = var7;
      this.BindManagerBaseImpl = new ArrayList<>();
   }

   @Override
   public boolean deserialize(Object var1) {
      Object var2 = var1;
      return Rusherhack$24((JsonElement & JsonElement)var2);
   }

   @Override
   public String getBindReference() {
      return "macro_" + this.member_028D;
   }

   public boolean Rusherhack$24(JsonElement var1) {
      Setting[] var4 = RusherhackImpl38.Rusherhack$43();
      JsonSerializableImpl2 var11 = this;
      if (var4 != null && !JsonElement.isJsonObject()) {
         int var10001 = 5 >> 3;
         boolean var10003 = true;
         return (var10001 != 0);
      }

      JsonObject var10 = JsonElement.getAsJsonObject();
      JsonSerializableImpl2 var10002 = JsonObject.has(org.rusherhack.client.impl.render.RenderImpl3.member_01E4("6T5P"));
      if (var4 != null) {
         if (var10002 == false) {
            int var12 = 3 ^ 3;
            boolean var14 = true;
            return (var12 != 0);
         }

         var10002 = var11;
         JsonElement var10004 = JsonObject.get(ItemUtils.$("X\u0013[\u0017"));
         String var9 = JsonElement.getAsString();
         ((JsonSerializableImpl2)var10004).member_028D = var9;
         JsonObject.has(org.rusherhack.client.impl.render.RenderImpl3.member_01E4(";Z5X9[<F"));
      }

      if (var4 != null) {
         if (var10002 != false) {
            JsonObject.get(ItemUtils.$("U\u001d[\u001fW\u001cR\u0001"));
            JsonElement.getAsJsonArray();
            JsonArray.forEach(var1x -> List.add(JsonElement.getAsString()));
         }

         var10002 = true;
         boolean var13 = true;
      }

      return (boolean)var10002;
   }

   public List<String> RusherhackImpl11() {
      return this.BindManagerBaseImpl;
   }

   @Override
   public int hashCode() {
      return String.hashCode();
   }

   @Override
   public Object serialize() {
      return method_014C();
   }

   @Override
   public String getName() {
      return this.member_028D;
   }

   @Override
   public boolean equals(Object var1) {
      Setting[] var4 = RusherhackImpl38.Rusherhack$43();
      Object var5 = var1;
      var1 = this;
      if (var5 instanceof JsonSerializableImpl2) {
         return String.equals(var1.member_028D);
      }

      boolean var10002 = true;
      return false;
   }

   public JsonElement method_014C() {
      JsonSerializableImpl2 var5 = this;
      JsonObject var4 = new JsonObject();
      String var10001 = org.rusherhack.client.impl.render.RenderImpl3.member_01E4("6T5P");
      String var10 = var5.member_028D;
      JsonObject.addProperty(var10001, var10);
      RusherhackImpl38.Rusherhack$43();
      JsonArray var12 = new JsonArray();
      List var10002 = var5.BindManagerBaseImpl;
      List.forEach(var12::add);
      List var3 = var10002;
      String var10004 = ItemUtils.$("U\u001d[\u001fW\u001cR\u0001");
      JsonArray var11 = var12;
      JsonObject.add(var10004, (JsonElement)var11);
      if (var3 == null) {
         Setting.member_01EC(true);
      }

      return var4;
   }

   @Override
   public void onKeybindEvent() {
      JsonSerializableImpl2 var3 = this;

      try {
         Iterator var12 = List.iterator();

         while (Iterator.hasNext()) {
            String var4 = (String)Iterator.next();
            org.rusherhack.client.RusherhackImpl49.member_00FC();
            Boolean var10007 = (Boolean)Setting.getValue();
            boolean var9 = Boolean.booleanValue();
            member_04F8.Rusherhack$3((String)var10007, var9);
         }
      } catch (Exception var11) {
         String var10001 = org.rusherhack.client.impl.render.RenderImpl3.member_01E4("\u001dG*Z*\u0015/]1Y+AxP P;@,\\6RxX9V*ZxNhH");
         int var10004 = 1;
         Object[] var10002 = new Object[2];
         var10004 = true;
         var10004 = 2 & 5;
         int var10006 = 1;
         var10002[var10004] = var3.member_028D;
         var10006 = 5 >> 2;
         var10002[5 >> 2] = var11;
         Object[] var10 = var10002;
         ILog.error(var10001, var10);
      }
   }

   public void member_0431(String var1) {
      String var9 = var1;
      JsonSerializableImpl2 var10 = this;
      String var8 = var9;
      var10.member_028D = var8;
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }

   private static String keyCodec(byte[] var0) {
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
