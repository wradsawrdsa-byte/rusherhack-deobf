package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.bind.key.GLFWConstants;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.setting.Setting;

public final class Rusherhack$43 extends member_018F {
   private static final String member_03F4;
   private static final Map h = new HashMap(13);

   @Override
   public boolean C_01D6(String var1) {
      String.toLowerCase();
      return String.startsWith("macro_");
   }

   public Rusherhack$43(BindManagerBaseImpl var1) {
      BindManagerBaseImpl var2 = var1;
      Rusherhack$43 var3 = this;
      var3.member_012D = var2;
      this(var2);
   }

   @Override
   public boolean member_0568(JsonElement var1) {
      Setting[] var4 = BindManagerBaseImpl.member_0456();
      JsonElement.getAsJsonArray();
      Iterator var16 = JsonArray.iterator();

      Iterator var10003;
      while (true) {
         if (!Iterator.hasNext()) {
            var10003 = true;
            boolean var10005 = true;
            break;
         }

         var10003 = var16;
         JsonElement var10004 = (JsonElement)Iterator.next();
         JsonObject var8 = JsonElement.getAsJsonObject();
         JsonObject.get(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("\u0017q\u001b|\u0014z\u0019}"));
         String var14 = JsonElement.getAsString();
         JsonObject.get(org.rusherhack.client.impl.render.RenderImpl3.member_01E4("^=L"));
         IKey var7 = GLFWConstants.fromLabel(JsonElement.getAsString());
         if (var4 != null) {
            boolean var10010 = String.startsWith("macro_");
            if (var4 == null) {
               break;
            }

            if (!var10010) {
               continue;
            }

            String var10011 = "macro_";
         }

         String var15 = String.substring(String.length());
         JsonSerializableImpl2 var5 = new JsonSerializableImpl2();
         String var10014 = "u\u0014{\u0007w";
         JsonSerializableImpl2.member_0431(var15);
         BindManagerBaseImpl var10016 = ((Rusherhack$43)var5).member_012D;
         IKey var13 = var7;
         BindManagerBase.register(var5, var13);
         JsonSerializableImpl2.Rusherhack$24(JsonObject.get(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56((String)var10016)));
      }

      return (boolean)var10003;
   }

   @Override
   public void RusherhackImpl33(IBindable var1, JsonObject var2) {
      Setting[] var5 = BindManagerBaseImpl.member_0456();
      if (var1 instanceof JsonSerializableImpl2 var12) {
         org.rusherhack.client.impl.render.RenderImpl3.member_01E4("X9V*Z");
         JsonElement var11 = JsonSerializableImpl2.method_014C();
         JsonObject.add((String)var12, var11);
      }
   }

   @Override
   public boolean deserialize(Object var1) {
      Object var2 = var1;
      return member_0568((JsonElement & JsonElement)var2);
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }

   private static String elementCodec(byte[] var0) {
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
