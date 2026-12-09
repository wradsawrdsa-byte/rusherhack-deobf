package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_2248;
import net.minecraft.class_2960;
import net.minecraft.class_7922;
import net.minecraft.class_7923;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.serialize.JsonSerializable;

public final class ϊ implements JsonSerializable {
   public final class_2248 ɚ;
   private static String[] Յ;

   public ϊ(class_2248 var1) {
      class_2248 var2 = var1;
      ϊ var3 = this;
      super();
      var3.ɚ = var2;
   }

   public JsonElement Ö() {
      new JsonObject();
      Animation.$("\u007f\u000er\u0001v");
      class_7922 var10003 = class_7923.field_41175;
      class_2960 var10004 = class_7922.method_10221(this.ɚ);
      String var7 = class_2960.toString();
      JsonObject.addProperty((String)var10004, var7);
      return var10003;
   }

   public boolean х(JsonElement var1) {
      int var10000 = 5 >> 3;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   public class_2248 Ҟ() {
      return this.ɚ;
   }

   @Override
   public boolean deserialize(Object var1) {
      Object var2 = var1;
      return х((JsonElement & JsonElement)var2);
   }

   @Override
   public Object serialize() {
      return Ö();
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof ϊ && java.util.Objects.equals(this.ɚ, ((ϊ)var2).ɚ));
   }

   public static void Ϋ(String[] var0) {
      Յ = var0;
   }

   public static String[] Ղ() {
      return Յ;
   }

   static {
      if (Ղ() == null) {
         Ϋ(new String[2]);
      }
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
