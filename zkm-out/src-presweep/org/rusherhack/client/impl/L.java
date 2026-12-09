package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.runtime.ObjectMethods;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1792;
import net.minecraft.class_2960;
import net.minecraft.class_7922;
import net.minecraft.class_7923;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.core.serialize.JsonSerializable;

@Deprecated
public final class l implements JsonSerializable {
   public final int Rusherhack$13;
   public final class_1792 Ҝ;
   private static final Map d = new HashMap(13);

   public l(class_1792 var1, int var2) {
      int var3 = var2;
      l var4 = this;
      super();
      var4.Ҝ = var1;
      var4.Rusherhack$13 = var3;
   }

   public class_1792 C_0567() {
      return this.Ҝ;
   }

   @Override
   public Object serialize() {
      return Module_8A8ADC();
   }

   public JsonElement Module_8A8ADC() {
      l var3 = this;
      JsonObject var10 = new JsonObject();
      String var10002 = "\u0012F\u001dF\u0003";
      String var10004 = ItemUtils.$("_\u0006S\u001f");
      class_7922 var10005 = class_7923.field_41178;
      class_2960 var10006 = class_7922.method_10221(var3.Ҝ);
      String var8 = class_2960.toString();
      JsonObject.addProperty((String)var10006, var8);
      String var11 = ContextAction.$((String)var10005);
      Integer var9 = var3.Rusherhack$13;
      JsonObject.addProperty(var11, var9);
      return var10004;
   }

   public boolean RusherhackImpl3(JsonElement var1) {
      int var10000 = 3 & 4;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   public int Module_03F45A() {
      return this.Rusherhack$13;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof l && java.util.Objects.equals(this.Ҝ, ((l)var2).Ҝ) && java.util.Objects.equals(this.Rusherhack$13, ((l)var2).Rusherhack$13));
   }

   @Override
   public boolean deserialize(Object var1) {
      Object var2 = var1;
      return RusherhackImpl3((JsonElement & JsonElement)var2);
   }

   private static String a(byte[] var0) {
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
