package org.rusherhack.client.api.utils.objects;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.runtime.ObjectMethods;
import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.impl.RusherhackImpl38;
import org.rusherhack.core.serialize.JsonSerializable;

public final class PlayerRelation implements JsonSerializable {
   private final String Module_F870FC;
   private final PlayerRelation$State Render$20;
   private final String Ӈ;
   private static final Map d = new HashMap(13);

   public PlayerRelation$State state() {
      return this.Render$20;
   }

   public String alias() {
      return this.Ӈ;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof PlayerRelation && java.util.Objects.equals(this.Module_F870FC, ((PlayerRelation)var2).Module_F870FC) && java.util.Objects.equals(this.Ӈ, ((PlayerRelation)var2).Ӈ) && java.util.Objects.equals(this.Render$20, ((PlayerRelation)var2).Render$20));
   }

   public String username() {
      return this.Module_F870FC;
   }

   public PlayerRelation(String var1, String var2, PlayerRelation$State var3) {
      PlayerRelation$State var4 = var3;
      PlayerRelation var5 = this;
      super();
      var5.Module_F870FC = var1;
      var5.Ӈ = var2;
      var5.Render$20 = var4;
   }

   public JsonElement serialize() {
      PlayerRelation var3 = this;
      JsonObject var11 = new JsonObject();
      String var10002 = "1E#E'";
      String var10006 = EnchantReference.$("D1T0_#\\'");
      String var8 = var3.Module_F870FC;
      JsonObject.addProperty(var10006, var8);
      String var10005 = RusherhackImpl38.U((String)var11);
      String var9 = var3.Ӈ;
      JsonObject.addProperty(var10005, var9);
      String var10004 = EnchantReference.$("GsO~U");
      PlayerRelation$State var12 = var3.Render$20;
      String var10 = PlayerRelation$State.name();
      JsonObject.addProperty((String)var12, var10);
      return var10004;
   }

   public boolean deserialize(JsonElement var1) {
      int var10000 = 5 >> 3;
      boolean var10002 = true;
      return (var10000 != 0);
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
