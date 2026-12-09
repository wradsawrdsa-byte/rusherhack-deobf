package org.rusherhack.client.api.system.waypoint;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_243;
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.client.impl.render.RenderImpl3;
import org.rusherhack.core.event.subscribe.SubscriberBase;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;

public final class Waypoint implements INamed, JsonSerializable {
   private class_243 member_0255;
   private String field_0179;
   private boolean R;
   private String CommandImpl16;
   private Dimension member_011A;
   private static Setting[] member_0536;
   private static final Map d = new HashMap(13);

   public Waypoint(String var1, String var2, class_243 var3, Dimension var4) {
      Dimension var17 = var4;
      Waypoint var18 = this;
      member_024C();
      int var10010 = 5 >> 2;
      super();
      boolean var10012 = true;
      int var12 = var10010;
      var18.R = (var12 != 0);
      String var13 = var1;
      var18.field_0179 = var13;
      String var14 = var2;
      var18.CommandImpl16 = var14;
      class_243 var15 = var3;
      var18.member_0255 = var15;
      Dimension var16 = var17;
      var18.member_011A = var16;
   }

   public void setEnabled(boolean var1) {
      boolean var9 = var1;
      Waypoint var10 = this;
      boolean var8 = var9;
      var10.R = var8;
   }

   public class_243 getPos() {
      return this.member_0255;
   }

   @Override
   public String getName() {
      return this.field_0179;
   }

   public String getServer() {
      return this.CommandImpl16;
   }

   public void setName(String var1) {
      String var9 = var1;
      Waypoint var10 = this;
      String var8 = var9;
      var10.field_0179 = var8;
   }

   public JsonElement serialize() {
      Waypoint var4 = this;
      member_024C();
      JsonObject var16 = new JsonObject();
      String var10002 = "\"&&*+-#";
      String var10004 = "Q1X=[+\\7[";
      String var10006 = "=";
      String var10014 = SubscriberBase.$("&&%\"");
      String var9 = var4.field_0179;
      JsonObject.addProperty(var10014, var9);
      String var10013 = RenderImpl3.member_01E4((String)var16);
      String var10 = var4.CommandImpl16;
      JsonObject.addProperty(var10013, var10);
      String var10012 = SubscriberBase.$("+P*C=G");
      Double var11 = var4.member_0255.field_1352;
      JsonObject.addProperty(var10012, var11);
      String var10011 = RenderImpl3.member_01E4((String)var16);
      Double var12 = var4.member_0255.field_1351;
      JsonObject.addProperty(var10011, var12);
      String var10010 = SubscriberBase.$("?");
      Double var13 = var4.member_0255.field_1350;
      JsonObject.addProperty(var10010, var13);
      String var10009 = RenderImpl3.member_01E4((String)var16);
      Dimension var18 = var4.member_011A;
      String var14 = Dimension.name();
      JsonObject.addProperty((String)var18, var14);
      var10009 = SubscriberBase.$(var10009);
      Boolean var15 = var4.R;
      JsonObject.addProperty(var10009, var15);
      return "L";
   }

   public boolean isEnabled() {
      return this.R;
   }

   public void setServer(String var1) {
      String var9 = var1;
      Waypoint var10 = this;
      String var8 = var9;
      var10.CommandImpl16 = var8;
   }

   public boolean deserialize(JsonElement var1) {
      int var10000 = 3 ^ 3;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   public void setPos(class_243 var1) {
      class_243 var9 = var1;
      Waypoint var10 = this;
      class_243 var8 = var9;
      var10.member_0255 = var8;
   }

   public Dimension getDimension() {
      return this.member_011A;
   }

   public void setDimension(Dimension var1) {
      Dimension var9 = var1;
      Waypoint var10 = this;
      Dimension var8 = var9;
      var10.member_011A = var8;
   }

   public static void member_049C(Setting[] var0) {
      member_0536 = var0;
   }

   public static Setting[] member_024C() {
      return member_0536;
   }

   static {
      Setting[] var10000 = new Setting[2];
      member_049C(var10000);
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
