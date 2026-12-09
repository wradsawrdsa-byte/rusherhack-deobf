package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.runtime.ObjectMethods;
import net.minecraft.world.item.Item;
import net.minecraft.resources.Identifier;
import net.minecraft.core.DefaultedRegistry;
import net.minecraft.core.registries.BuiltInRegistries;
import org.rusherhack.core.serialize.JsonSerializable;

public final class Rusherhack$160 implements JsonSerializable {
   public final Item C_0578;

   public JsonElement NamedImpl2() {
      new JsonObject();
      org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("\u001cl\u0010u");
      DefaultedRegistry var10003 = BuiltInRegistries.ITEM;
      Identifier var10004 = DefaultedRegistry.getKey(this.C_0578);
      String var7 = Identifier.toString();
      JsonObject.addProperty((String)var10004, var7);
      return var10003;
   }

   public boolean member_0451(JsonElement var1) {
      int var10000 = 5 >> 3;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   public Item C_0257() {
      return this.C_0578;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Rusherhack$160 && java.util.Objects.equals(this.C_0578, ((Rusherhack$160)var2).C_0578));
   }

   public Rusherhack$160(Item var1) {
      Item var2 = var1;
      Rusherhack$160 var3 = this;
      super();
      var3.C_0578 = var2;
   }

   @Override
   public Object serialize() {
      return NamedImpl2();
   }

   @Override
   public boolean deserialize(Object var1) {
      Object var2 = var1;
      return member_0451((JsonElement & JsonElement)var2);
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
