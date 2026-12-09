package org.rusherhack.client.api.feature.window;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.impl.render.RenderImpl3;
import org.rusherhack.core.interfaces.IPinnable;
import org.rusherhack.core.setting.Setting;

public abstract class PinnableWindow extends Window implements IPinnable {
   private boolean member_048D;
   private static final Map l = new HashMap(13);

   public PinnableWindow(String var1, double var2, double var4) {
      String var13 = var1;
      PinnableWindow var14 = this;
      int var10001 = 3 ^ 3;
      this(var13, var2, var4);
      boolean var10003 = true;
      int var12 = var10001;
      var14.member_048D = (var12 != 0);
   }

   @Override
   public boolean deserialize(JsonElement var1) {
      Setting[] var4 = Window.member_02A7();
      JsonElement var10 = var1;
      PinnableWindow var12 = this;
      boolean var13 = var12.deserialize(var10);
      if (var4 == null) {
         if (var13) {
            JsonObject var11 = JsonElement.getAsJsonObject();
            boolean var14 = JsonObject.has(ElementBase.$("5}+z p"));
            if (var4 == null) {
               if (var14) {
                  JsonElement var10004 = JsonObject.get(RenderImpl3.member_01E4("(\\6[=Q"));
                  boolean var9 = JsonElement.getAsBoolean();
                  ((PinnableWindow)var10004).member_048D = var9;
               }

               var14 = true;
               boolean var15 = true;
            }

            return var14;
         }

         var13 = false;
         boolean var10002 = true;
      }

      return var13;
   }

   @Override
   public void setPinned(boolean var1) {
      boolean var9 = var1;
      PinnableWindow var10 = this;
      boolean var8 = var9;
      var10.member_048D = var8;
   }

   @Override
   public boolean isPinned() {
      return this.member_048D;
   }

   public PinnableWindow(String var1, double var2, double var4, double var6, double var8) {
      String var17 = var1;
      PinnableWindow var18 = this;
      int var10001 = 5 >> 3;
      this(var17, var2, var4, var6, var8);
      boolean var10003 = true;
      int var16 = var10001;
      var18.member_048D = (var16 != 0);
   }

   @Override
   public JsonElement serialize() {
      super.serialize();
      JsonObject var10002 = JsonElement.getAsJsonObject();
      String var10003 = RenderImpl3.member_01E4("(\\6[=Q");
      Boolean var7 = this.member_048D;
      JsonObject.addProperty(var10003, var7);
      return var10002;
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }

   private static String d(byte[] var0) {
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
