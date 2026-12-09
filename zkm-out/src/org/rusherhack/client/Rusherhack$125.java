package org.rusherhack.client;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.IdentifierException;
import net.minecraft.SharedConstants;
import net.minecraft.WorldVersion;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.impl.render.RenderImpl4;
import org.rusherhack.core.serialize.JsonSerializable;

public final class Rusherhack$125 implements JsonSerializable {
   private boolean member_03EE;
   private String member_00E7;
   private String member_04D8;
   public String JsonSerializableImpl;
   private static final Map d = new HashMap(13);

   public JsonElement Render$8() {
      Rusherhack$125 var3 = this;
      JsonObject var11 = new JsonObject();
      String var10002 = "u\u001a|\u0000t\u0010H\u0007w\u0013q\u0019}";
      String var10006 = RenderImpl4.Module_1A2A56("t\u0014k\u0001N\u0010j\u0006q\u001av");
      String var8 = Rusherhack$74.member_00FE;
      JsonObject.addProperty(var10006, var8);
      String var10005 = DrawMode.$((String)var11);
      WorldVersion var13 = SharedConstants.getCurrentVersion();
      String var9 = WorldVersion.name();
      JsonObject.addProperty((String)var13, var9);
      var10005 = RenderImpl4.Module_1A2A56(var10005);
      String var10 = var3.JsonSerializableImpl;
      JsonObject.addProperty(var10005, var10);
      return "ketpJgQauwnki";
   }

   public boolean BooleanSetting$8(JsonElement var1) {
      int[] var4 = RusherhackImpl15.AutoEat();
      boolean var10001 = JsonElement.isJsonObject();
      if (var4 == null) {
         if (var10001) {
            JsonObject var13 = JsonElement.getAsJsonObject();
            JsonObject var14 = JsonObject.has(DrawMode.$("ketpQauwnki"));
            if (var4 == null) {
               if (var14 != false) {
                  int var17;
                  String var10006;
                  label55: {
                     JsonElement var10007 = JsonObject.get(RenderImpl4.Module_1A2A56("t\u0014k\u0001N\u0010j\u0006q\u001av"));
                     String var9 = JsonElement.getAsString();
                     ((Rusherhack$125)var10007).member_04D8 = var9;
                     var10006 = ((Rusherhack$125)var13).member_04D8;
                     var17 = String.equals(Rusherhack$74.member_00FE);
                     if (var4 == null) {
                        if (var17 == 0) {
                           var17 = 3 & 5;
                           int var18 = 3 & 5;
                           break label55;
                        }

                        var17 = 0;
                     }

                     boolean var10009 = true;
                  }

                  int var10 = var17;
                  ((Rusherhack$125)var10006).member_03EE = (var10 != 0);
               }

               var14 = var13;
               JsonObject.has(DrawMode.$("ketpJgQauwnki"));
            }

            if (var4 == null) {
               if (var14 != false) {
                  JsonElement var10005 = JsonObject.get(RenderImpl4.Module_1A2A56("t\u0014k\u0001U\u0016N\u0010j\u0006q\u001av"));
                  String var11 = JsonElement.getAsString();
                  ((Rusherhack$125)var10005).member_00E7 = var11;
               }

               var14 = var13;
               JsonObject.has(DrawMode.$("jkcqkaWvhbnhb"));
            }

            if (var4 == null) {
               if (var14 != false) {
                  JsonElement var15 = JsonObject.get(RenderImpl4.Module_1A2A56("u\u001a|\u0000t\u0010H\u0007w\u0013q\u0019}"));
                  String var12 = JsonElement.getAsString();
                  ((Rusherhack$125)var15).JsonSerializableImpl = var12;
               }

               var14 = true;
               boolean var16 = true;
            }

            return (boolean)var14;
         }

         var10001 = false;
         boolean var10003 = true;
      }

      return var10001;
   }

   public Rusherhack$125() {
      Object var10001 = 2 & 5;
      super();
      String var7 = Rusherhack$74.member_00FE;
      this.member_04D8 = var7;
      WorldVersion var10005 = SharedConstants.getCurrentVersion();
      String var8 = WorldVersion.name();
      ((Rusherhack$125)var10005).member_00E7 = var8;
      Rusherhack$125 var9 = this;
      ((Rusherhack$125)"construct").JsonSerializableImpl = var9;
      boolean var10004 = true;
      Rusherhack$125 var10 = this;
      ((Rusherhack$125)var10001).member_03EE = (boolean)var10;
   }

   @Override
   public Object serialize() {
      return Render$8();
   }

   @Override
   public boolean deserialize(Object var1) {
      Object var2 = var1;
      return BooleanSetting$8((JsonElement & JsonElement)var2);
   }

   public void member_013F(String var1) {
      String var9 = var1;
      Rusherhack$125 var10 = this;
      String var8 = var9;
      var10.JsonSerializableImpl = var8;
   }

   public String BlockListSetting$4() {
      return this.JsonSerializableImpl;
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
