package org.rusherhack.client.api.feature.window;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.RusherhackImpl15;
import org.rusherhack.client.impl.Á;
import org.rusherhack.core.setting.Setting;

public abstract class ResizeableWindow extends PinnableWindow {
   public double maxHeight;
   public double maxWidth;
   private double Ȇ;
   public double minHeight;
   public double minWidth;
   public boolean resizing;
   private double Module_812EEF;
   private static String C_00F5;
   private static final Map o = new HashMap(13);

   public void setMaxHeight(double var1) {
      double var9 = var1;
      this.maxHeight = var9;
   }

   @Override
   public boolean deserialize(JsonElement var1) {
      Setting[] var4 = Window.ʧ();
      JsonElement var13 = var1;
      ResizeableWindow var15 = this;
      if (var15.deserialize(var13)) {
         JsonObject var14 = JsonElement.getAsJsonObject();
         int var10001 = 5 >> 2;
         String var10004 = "]x\\z]i";
         JsonElement var10007 = JsonObject.get(Á.Ӿ(" .33?"));
         double var9 = JsonElement.getAsDouble();
         ((Window)var10007).width = var9;
         JsonElement var10006 = JsonObject.get(RusherhackImpl15.ˤ((String)var14));
         double var11 = JsonElement.getAsDouble();
         ((Window)var10006).height = var11;
         boolean var16 = true;
         return (boolean)var15;
      } else {
         boolean var10002 = true;
         return false;
      }
   }

   public boolean isResizing() {
      return this.resizing;
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
      int var13 = var5;
      ResizeableWindow var14 = this;
      int var10003 = 3 >> 2;
      boolean var10005 = true;
      int var12 = var10003;
      var14.resizing = (var12 != 0);
      var14.mouseReleased(var1, var3, var13);
   }

   public void setResizing(boolean var1, double var2, double var4) {
      boolean var17 = var1;
      ResizeableWindow var18 = this;
      boolean var12 = var17;
      var18.resizing = var12;
      double var13 = var2;
      var18.Module_812EEF = var13;
      double var15 = var4;
      var18.Ȇ = var15;
   }

   public void setMaxWidth(double var1) {
      double var9 = var1;
      this.maxWidth = var9;
   }

   public void setMinHeight(double var1) {
      double var9 = var1;
      this.minHeight = var9;
   }

   public void setMinWidth(double var1) {
      double var9 = var1;
      this.minWidth = var9;
   }

   public ResizeableWindow(String var1, double var2, double var4) {
      String var21 = var1;
      ResizeableWindow var22 = this;
      int var10001 = 2 & 5;
      this(var21, var2, var4);
      double var12 = 100.0;
      var22.minWidth = var12;
      double var14 = 50.0;
      var22.minHeight = var14;
      double var16 = -1.0;
      var22.maxWidth = var16;
      double var18 = -1.0;
      var22.maxHeight = var18;
      boolean var10003 = true;
      int var20 = var10001;
      var22.resizing = (var20 != 0);
   }

   @Override
   public void mouseMoved(double var1, double var3) {
      Setting[] var7 = Window.ʧ();
      if (this.resizing) {
         double var12 = var1 - this.Module_812EEF;
         this.width = var12;
         double var14 = var3 - this.Ȇ;
         this.height = var14;
         if (this.minWidth > 0.0 && this.width < this.minWidth) {
            double var16 = this.minWidth;
            this.width = var16;
         }

         if (this.minHeight > 0.0 && this.height < this.minHeight) {
            double var18 = this.minHeight;
            this.height = var18;
         }

         if (this.maxWidth > 0.0 && this.width > this.maxWidth) {
            double var20 = this.maxWidth;
            this.width = var20;
         }

         if (this.maxHeight > 0.0 && this.height > this.maxHeight) {
            double var22 = this.maxHeight;
            this.height = var22;
         }
      }

      super.mouseMoved(var1, var3);
   }

   @Override
   public JsonElement serialize() {
      ResizeableWindow var3 = this;
      var3.serialize();
      JsonObject var10 = JsonElement.getAsJsonObject();
      String var10005 = Á.Ӿ(" .33?");
      Double var8 = var3.width;
      JsonObject.addProperty(var10005, var8);
      String var10004 = RusherhackImpl15.ˤ((String)var10);
      Double var9 = var3.height;
      JsonObject.addProperty(var10004, var9);
      return "]x\\z]i";
   }

   public ResizeableWindow(String var1, double var2, double var4, double var6, double var8) {
      String var25 = var1;
      ResizeableWindow var26 = this;
      int var10001 = 2 & 5;
      this(var25, var2, var4, var6, var8);
      double var16 = 100.0;
      var26.minWidth = var16;
      double var18 = 50.0;
      var26.minHeight = var18;
      double var20 = -1.0;
      var26.maxWidth = var20;
      double var22 = -1.0;
      var26.maxHeight = var22;
      boolean var10003 = true;
      int var24 = var10001;
      var26.resizing = (var24 != 0);
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      int var6 = var5;
      ResizeableWindow var7 = this;
      return var7.mouseClicked(var1, var3, var6);
   }

   public static void Rusherhack$109(String var0) {
      C_00F5 = var0;
   }

   public static String ǩ() {
      return C_00F5;
   }

   static {
      Rusherhack$109((String)null);
   }

   private static String e(byte[] var0) {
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
