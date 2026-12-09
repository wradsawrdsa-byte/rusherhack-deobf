package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.serialize.JsonSerializable;

public final class JsonSerializableImpl implements JsonSerializable {
   public Date member_049A;
   public String C_0455;
   public static final SimpleDateFormat field_042B = new SimpleDateFormat(BlockReference.$("#\u001aA3\nx\u0017.\u0017.N\u001f&m\u0003:T$\u001d"));
   public String member_01C7;
   public boolean member_0136;
   public String member_041F;

   @Override
   public boolean deserialize(Object var1) {
      Object var2 = var1;
      return member_0568((JsonElement & JsonElement)var2);
   }

   public JsonSerializableImpl(String var1, String var2) {
      String var14 = var2;
      JsonSerializableImpl var15 = this;
      int var10004 = 2 & 5;
      super();
      boolean var10006 = true;
      int var9 = var10004;
      var15.member_0136 = (var9 != 0);
      String var10;
      String var10001 = var10 = var1;
      var15.member_01C7 = var10;
      String var11 = var10001;
      var15.member_041F = var11;
      String var12 = var14;
      var15.C_0455 = var12;
      Date var13 = new Date();
      var15.member_049A = var13;
   }

   public JsonSerializableImpl(JsonObject var1) {
      JsonObject var9 = var1;
      JsonSerializableImpl var10 = this;
      int var10003 = 3 ^ 3;
      super();
      boolean var10005 = true;
      int var8 = var10003;
      var10.member_0136 = (var8 != 0);
      member_0568((JsonElement)var9);
   }

   public boolean member_0568(JsonElement var1) {
      boolean var4 = k.Module_ADEFEA();
      JsonSerializableImpl var17 = this;
      boolean var10001 = JsonElement.isJsonObject();
      if (!var4) {
         if (var10001) {
            JsonObject var16 = JsonElement.getAsJsonObject();
            String var10004 = "1\u000f!\u0001%\u0007#\u000b";
            String var10007 = "?.<<8 =+";
            JsonElement var10013 = JsonObject.get(StringCapture.$(".#&.<"));
            String var9 = JsonElement.getAsString();
            ((JsonSerializableImpl)var10013).member_041F = var9;
            JsonElement var10012 = JsonObject.get(BlockReference.$((String)var16));
            String var10 = JsonElement.getAsString();
            ((JsonSerializableImpl)var10012).member_01C7 = var10;
            JsonElement var10011 = JsonObject.get(StringCapture.$((String)var17));
            String var11 = org.rusherhack.client.RusherhackImpl45.sunProtectionSlot(JsonElement.getAsString());
            ((JsonSerializableImpl)var10011).C_0455 = var11;
            JsonElement var10010 = JsonObject.get(BlockReference.$("\"\u001d2\u001c9\u000f:\u000b"));
            boolean var12 = JsonElement.getAsBoolean();
            ((JsonSerializableImpl)var10010).member_0136 = var12;

            try {
               var10013 = JsonObject.get(StringCapture.$("#.<;b:<*+"));
               Date var13 = SimpleDateFormat.parse(JsonElement.getAsString());
               ((JsonSerializableImpl)var10013).member_049A = var13;
            } catch (Exception var15) {
               Date var14 = new Date();
               var17.member_049A = var14;
            }

            boolean var10002 = true;
            return true;
         }

         var10001 = false;
         boolean var10003 = true;
      }

      return var10001;
   }

   public boolean C_0230() {
      return String.startsWith(BlockReference.$("%\u000b1\u001c2\u001d?1#\u0001<\u000b9T"));
   }

   public JsonSerializableImpl(String var1, String var2, String var3, Date var4) {
      Date var16 = var4;
      JsonSerializableImpl var17 = this;
      int var10009 = 3 & 4;
      super();
      boolean var10011 = true;
      int var11 = var10009;
      var17.member_0136 = (var11 != 0);
      String var12 = var3;
      var17.member_041F = var12;
      String var13 = var1;
      var17.member_01C7 = var13;
      String var14 = var2;
      var17.C_0455 = var14;
      Date var15 = var16;
      var17.member_049A = var15;
   }

   public JsonElement member_054F() {
      JsonSerializableImpl var4 = this;
      k.member_0400();
      JsonObject var14 = new JsonObject();
      String var10002 = "\u00026\u001d#C\"\u001d2\n";
      String var10004 = ").9 =&;*";
      String var10010 = BlockReference.$("\u000f;\u00076\u001d");
      String var9 = var4.member_041F;
      JsonObject.addProperty(var10010, var9);
      String var10009 = StringCapture.$((String)var14);
      String var10 = var4.member_01C7;
      JsonObject.addProperty(var10009, var10);
      String var10008 = BlockReference.$(":<*=!.\"*");
      String var11 = org.rusherhack.client.RusherhackImpl45.CommandImpl8(var4.C_0455);
      JsonObject.addProperty(var10008, var11);
      String var10007 = StringCapture.$((String)var14);
      Boolean var12 = var4.member_0136;
      JsonObject.addProperty(var10007, var12);
      String var10006 = BlockReference.$("'\u000f$\u001d \u0001%\n");
      SimpleDateFormat var15 = field_042B;
      String var13 = SimpleDateFormat.format(var4.member_049A);
      JsonObject.addProperty((String)var15, var13);
      return var10006;
   }

   @Override
   public Object serialize() {
      return member_054F();
   }

   public String w() {
      StringCapture.$("=*)=*<'\u0010; $*!u");
      return String.substring(String.length());
   }

   private static Exception keyCodec(Exception var0) {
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
