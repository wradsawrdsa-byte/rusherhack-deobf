package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.runtime.ObjectMethods;
import net.minecraft.world.entity.EntityType;
import net.minecraft.resources.Identifier;
import net.minecraft.core.DefaultedRegistry;
import net.minecraft.core.registries.BuiltInRegistries;
import org.rusherhack.core.serialize.JsonSerializable;

public final class Rusherhack$115 implements JsonSerializable {
   public final EntityType<?> member_04CE;

   @Override
   public boolean deserialize(Object var1) {
      Object var2 = var1;
      return member_0572((JsonElement & JsonElement)var2);
   }

   public Rusherhack$115(EntityType<?> var1) {
      EntityType var2 = var1;
      Rusherhack$115 var3 = this;
      super();
      var3.member_04CE = var2;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Rusherhack$115 && java.util.Objects.equals(this.member_04CE, ((Rusherhack$115)var2).member_04CE));
   }

   public boolean member_0572(JsonElement var1) {
      int var10000 = 3 ^ 3;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   public JsonElement member_042A() {
      new JsonObject();
      org.rusherhack.client.RusherhackImpl15.CommandImpl4("PsAtAdadEx");
      DefaultedRegistry var10003 = BuiltInRegistries.ENTITY_TYPE;
      Identifier var10004 = DefaultedRegistry.getKey(this.member_04CE);
      String var7 = Identifier.toString();
      JsonObject.addProperty((String)var10004, var7);
      return var10003;
   }

   @Override
   public Object serialize() {
      return member_042A();
   }

   public EntityType<?> member_04A6() {
      return this.member_04CE;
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
