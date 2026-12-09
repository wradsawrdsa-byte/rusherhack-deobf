package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.runtime.ObjectMethods;
import net.minecraft.world.level.block.Block;
import net.minecraft.resources.Identifier;
import net.minecraft.core.DefaultedRegistry;
import net.minecraft.core.registries.BuiltInRegistries;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.serialize.JsonSerializable;

public final class Rusherhack$131 implements JsonSerializable {
   public final Block EnumSetting$2;
   private static String[] Rusherhack$137;

   public Rusherhack$131(Block var1) {
      Block var2 = var1;
      Rusherhack$131 var3 = this;
      super();
      var3.EnumSetting$2 = var2;
   }

   public JsonElement member_00D6() {
      new JsonObject();
      Animation.$("\u007f\u000er\u0001v");
      DefaultedRegistry var10003 = BuiltInRegistries.BLOCK;
      Identifier var10004 = DefaultedRegistry.getKey(this.EnumSetting$2);
      String var7 = Identifier.toString();
      JsonObject.addProperty((String)var10004, var7);
      return var10003;
   }

   public boolean ResizeableWindowImpl6(JsonElement var1) {
      int var10000 = 5 >> 3;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   public Block member_049E() {
      return this.EnumSetting$2;
   }

   @Override
   public boolean deserialize(Object var1) {
      Object var2 = var1;
      return ResizeableWindowImpl6((JsonElement & JsonElement)var2);
   }

   @Override
   public Object serialize() {
      return member_00D6();
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Rusherhack$131 && java.util.Objects.equals(this.EnumSetting$2, ((Rusherhack$131)var2).EnumSetting$2));
   }

   public static void Module_AEAE70(String[] var0) {
      Rusherhack$137 = var0;
   }

   public static String[] member_0542() {
      return Rusherhack$137;
   }

   static {
      if (member_0542() == null) {
         Module_AEAE70(new String[2]);
      }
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
