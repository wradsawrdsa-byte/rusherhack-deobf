package org.rusherhack.client.api.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.system.Colors;
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;

public class ColorSetting extends Setting<Color> {
   private ColorSetting$RainbowMode C_0207;
   private boolean RusherhackImpl13;
   private int Module_8EDE0D;
   private boolean C_0401;
   private boolean Ά;
   private boolean Ȩ;
   private boolean ColorSetting$8;
   private static String Game$7;
   private static final long b = 28789896876565L;
   private static final Map i = new HashMap(13);
   private static final long j;

   public float getSaturation() {
      getRed();
      float[] var10003 = Color.RGBtoHSB(getGreen(), (int)this, getBlue(), (float[])null);
      int var10006 = 4 ^ 5;
      return var10003[4 ^ 5];
   }

   public float getBrightness() {
      getRed();
      float[] var10003 = Color.RGBtoHSB(getGreen(), (int)this, getBlue(), (float[])null);
      boolean var10006 = true;
      return var10003[2];
   }

   public int getValueRGB() {
      getValue();
      return Color.getRGB();
   }

   public void setRainbowOffset(int var1) {
      int var9 = var1;
      ColorSetting var10 = this;
      int var8 = var9;
      var10.Module_8EDE0D = var8;
   }

   public float getHue() {
      getRed();
      float[] var10003 = Color.RGBtoHSB(getGreen(), (int)this, getBlue(), (float[])null);
      int var10004 = 5 >> 3;
      boolean var10006 = true;
      return var10003[var10004];
   }

   public ColorSetting setRainbowAllowed(boolean var1) {
      boolean var9 = var1;
      ColorSetting var10 = this;
      boolean var8 = var9;
      var10.C_0401 = var8;
      return var10;
   }

   public int getAlpha() {
      String var3 = CommandImpl5();
      if (isAlphaAllowed()) {
         Color var4 = (Color)super.getValue();
         return Color.getAlpha();
      } else {
         int var10001 = (int)j;
         boolean var10003 = true;
         return var10001;
      }
   }

   public void setRed(int var1) {
      ColorSetting var2 = this;
      new Color();
      Color var10004 = (Color)var2.getValue();
      this((int)((Color)var2.getValue()), Color.getBlue(), (int)var2, getAlpha());
      Setting.setValue(var10004);
   }

   public int getRed() {
      getValue();
      return Color.getRed();
   }

   public boolean isThemeSyncAllowed() {
      return this.RusherhackImpl13;
   }

   public boolean isAlphaAllowed() {
      return this.ColorSetting$8;
   }

   public ColorSetting setThemeSyncAllowed(boolean var1) {
      boolean var9 = var1;
      ColorSetting var10 = this;
      boolean var8 = var9;
      var10.RusherhackImpl13 = var8;
      return var10;
   }

   public int getRainbowWithOffset(int var1) {
      String var4 = CommandImpl5();
      int var10 = var1;
      ColorSetting var11 = this;
      boolean var10001 = isThemeSync();
      if (var4 != null) {
         if (var10001) {
            RusherHackAPI.colors();
            Colors.primaryColor();
            getRainbowWithOffset(var10);
         } else {
            RusherHackAPI.colors();
            int var9 = var10;
            Colors.getRainbowColor(var11, var9);
         }
      }

      return ColorUtils.transparency((int)var11, getAlpha());
   }

   public void setRainbowMode(ColorSetting$RainbowMode var1) {
      ColorSetting$RainbowMode var9 = var1;
      ColorSetting var10 = this;
      ColorSetting$RainbowMode var8 = var9;
      var10.C_0207 = var8;
   }

   public boolean isRainbow() {
      String var3 = CommandImpl5();
      if (isThemeSync()) {
         RusherHackAPI.colors();
         Colors.primaryColor();
         return isRainbow();
      } else if (this.C_0401 && this.Ȩ) {
         int var4 = 4 ^ 5;
         return true ^ true;
      } else {
         boolean var10003 = true;
         return false;
      }
   }

   public boolean isThemeSync() {
      String var3 = CommandImpl5();
      if (this.RusherhackImpl13 && this.Ά) {
         int var4 = 2 ^ 3;
         return true ^ true;
      } else {
         boolean var10002 = true;
         return false;
      }
   }

   public ColorSetting setDescription(String var1) {
      String var2 = var1;
      ColorSetting var3 = this;
      return (ColorSetting)var3.setDescription(var2);
   }

   @Override
   public boolean deserializeValue(JsonElement var1) {
      String var4 = CommandImpl5();
      if (var4 != null && !JsonElement.isJsonObject()) {
         int var10001 = 5 >> 3;
         boolean var10003 = true;
         return (var10001 != 0);
      }

      JsonObject var14 = JsonElement.getAsJsonObject();
      if (var4 != null && !JsonObject.has(WindowContentHandlerBase.$("7\u001d'\u001b"))) {
         int var10002 = 3 ^ 3;
         boolean var10004 = true;
         return (var10002 != 0);
      }

      JsonObject.get(StringCapture.$("=(-."));
      int var5 = JsonElement.getAsInt();
      int var10010 = 2 ^ 3;
      Setting.setValue(new Color(var5, true ^ true));
      JsonObject var10005 = JsonObject.has(WindowContentHandlerBase.$("\u000e-\u001f(\u001f\u0016\u0003+\u0019"));
      if (var4 != null) {
         if (var10005 != false) {
            JsonElement var10007 = JsonObject.get(StringCapture.$(";'*\"*\u001c6!,"));
            boolean var10 = JsonElement.getAsBoolean();
            ((ColorSetting)var10007).Ά = var10;
         }

         var10005 = var14;
         JsonObject.has(WindowContentHandlerBase.$("\b$\u0013+\u0018*\r"));
      }

      if (var4 != null) {
         if (var10005 != false) {
            JsonElement var15 = JsonObject.get(StringCapture.$("=.&!- 8"));
            boolean var11 = JsonElement.getAsBoolean();
            ((ColorSetting)var15).Ȩ = var11;
         }

         var10005 = var14;
         JsonObject.has(WindowContentHandlerBase.$("\b$\u0013+\u0018*\r\b\u0015!\u001f"));
      }

      if (var4 != null) {
         if (var10005 != false) {
            JsonElement var16 = JsonObject.get(StringCapture.$("=.&!- 8\u0002 +*"));
            ColorSetting$RainbowMode var12 = ColorSetting$RainbowMode.valueOf(JsonElement.getAsString());
            ((ColorSetting)var16).C_0207 = var12;
         }

         var10005 = var14;
         JsonObject.has(WindowContentHandlerBase.$("\b$\u0013+\u0018*\r\n\u001c#\t \u000e"));
      }

      if (var4 != null) {
         if (var10005 != false) {
            JsonElement var17 = JsonObject.get(StringCapture.$("=.&!- 8\u0000))<*;"));
            int var13 = JsonElement.getAsInt();
            ((ColorSetting)var17).Module_8EDE0D = var13;
         }

         var10005 = true;
         boolean var18 = true;
      }

      return (boolean)var10005;
   }

   public ColorSetting setHidden(boolean var1) {
      boolean var2 = var1;
      ColorSetting var3 = this;
      return (ColorSetting)var3.setHidden(var2);
   }

   public ColorSetting setShouldSerialize(boolean var1) {
      boolean var2 = var1;
      ColorSetting var3 = this;
      return (ColorSetting)var3.setShouldSerialize(var2);
   }

   @Override
   public JsonElement serializeValue() {
      ColorSetting var3 = this;
      JsonObject var13 = new JsonObject();
      WindowContentHandlerBase.$("7\u001d'\u001b");
      Color var10002 = (Color)var3.getValue();
      Integer var8 = Color.getRGB();
      JsonObject.addProperty((String)var10002, var8);
      String var10004 = "\b$\u0013+\u0018*\r\n\u001c#\t \u000e";
      String var10006 = "=.&!- 8\u0002 +*";
      String var10010 = StringCapture.$(";'*\"*\u001c6!,");
      Boolean var9 = var3.Ά;
      JsonObject.addProperty(var10010, var9);
      String var10009 = WindowContentHandlerBase.$((String)var13);
      Boolean var10 = var3.Ȩ;
      JsonObject.addProperty(var10009, var10);
      String var10008 = StringCapture.$("\b$\u0013+\u0018*\r");
      ColorSetting$RainbowMode var15 = var3.C_0207;
      String var11 = ColorSetting$RainbowMode.name();
      JsonObject.addProperty((String)var15, var11);
      var10008 = WindowContentHandlerBase.$(var10008);
      Integer var12 = var3.Module_8EDE0D;
      JsonObject.addProperty(var10008, var12);
      return var13;
   }

   public ColorSetting onChange(Runnable var1) {
      Runnable var2 = var1;
      ColorSetting var3 = this;
      return (ColorSetting)var3.onChange(var2);
   }

   public void setHue(float var1) {
      ColorSetting var4 = this;
      Color var10000 = (Color)var4.getValue();
      Color.getRed();
      Color var10002 = (Color)var4.getValue();
      float[] var10 = Color.RGBtoHSB(Color.getGreen(), (int)((Color)var4.getValue()), Color.getBlue(), (float[])null);
      int var10007 = 4 ^ 5;
      float var10004 = var10[4 ^ 5];
      boolean var10008 = true;
      Color.getHSBColor(var1, var10004, var10[2]);
      int var9 = getAlpha();
      Setting.setValue(ColorUtils.transparency((Color)var4, var9));
   }

   public int getGreen() {
      getValue();
      return Color.getGreen();
   }

   public ColorSetting setThemeSync(boolean var1) {
      boolean var9 = var1;
      ColorSetting var10 = this;
      boolean var8 = var9;
      var10.Ά = var8;
      return var10;
   }

   public boolean isRainbowAllowed() {
      return this.C_0401;
   }

   public ColorSetting$RainbowMode getRainbowMode() {
      return this.C_0207;
   }

   public void setBlue(int var1) {
      int var2 = var1;
      ColorSetting var3 = this;
      new Color();
      Color var10003 = (Color)var3.getValue();
      Object var10004 = Color.getRed();
      // [decompilation] dropped constructor call: (Color)var3.getValue().this(Color.getGreen(), var2, (int)var3, getAlpha());
      Setting.setValue(var10004);
   }

   @Override
   public String getDisplayValue() {
      String var3 = CommandImpl5();
      ColorSetting var10001 = isRainbow();
      if (var3 != null) {
         if (var10001 != 0) {
            return StringCapture.$("\u001d.&!- 8");
         }

         var10001 = this;
         getValue();
         Color.getRGB();
      }

      return Integer.toHexString((int)var10001);
   }

   @Deprecated
   public void setAlphaAllowed(int var1) {
      int var2 = var1;
      setAlpha(var2);
   }

   public ColorSetting onChange(Consumer<Color> var1) {
      Consumer var2 = var1;
      ColorSetting var3 = this;
      return (ColorSetting)var3.onChange(var2);
   }

   public ColorSetting(String var1, String var2, int var3) {
      int var4 = var3;
      ColorSetting var5 = this;
      this(var1, var2, new Color(var4));
   }

   public Color getValue() {
      String var3 = CommandImpl5();
      ColorSetting var10001 = isThemeSync();
      if (var3 != null) {
         if (var10001 != false) {
            RusherHackAPI.colors();
            Colors.primaryColor();
            getValue();
            int var8 = getAlpha();
            return ColorUtils.transparency((Color)this, var8);
         }

         var10001 = this;
         if (var3 == null) {
            return (Color)this;
         }

         isRainbow();
      }

      if (var10001 != false) {
         Color var10002 = new Color();
         int var10004 = getRainbowWithOffset(this.Module_8EDE0D);
         int var10007 = 4 ^ 5;
         super(var10004, true ^ true);
         return var10002;
      } else {
         return (Color)super.getValue();
      }
   }

   public ColorSetting(String var1, String var2, Color var3) {
      Color var17 = var3;
      ColorSetting var18 = this;
      int var10001 = 2 ^ 3;
      int var10003 = 5 >> 3;
      int var10005 = 3 & 5;
      int var10007 = 2 & 5;
      int var10010 = 3 >> 1;
      int var10012 = 3 >> 2;
      this(var1, var2, var17);
      boolean var10014 = true;
      int var10 = var10012;
      var18.Ȩ = (var10 != 0);
      boolean var22 = true;
      int var11 = var10010;
      var18.C_0401 = (var11 != 0);
      ColorSetting$RainbowMode var12 = ColorSetting$RainbowMode.DEFAULT;
      var18.C_0207 = var12;
      boolean var10009 = true;
      int var13 = var10007;
      var18.Module_8EDE0D = var13;
      boolean var21 = true;
      int var14 = var10005;
      var18.ColorSetting$8 = (var14 != 0);
      boolean var20 = true;
      int var15 = var10003;
      var18.Ά = (var15 != 0);
      boolean var19 = true;
      int var16 = var10001;
      var18.RusherhackImpl13 = (var16 != 0);
   }

   public Color parseValue(String var1, boolean var2) {
      String var5 = CommandImpl5();
      String var6 = var1;
      Color var7;
      Color var10000 = var7 = ColorUtils.parseColor(var6);
      if (var5 != null) {
         if (var10000 != null && var2) {
            Setting.setValue(var7);
         }

         var10000 = var7;
      }

      return var10000;
   }

   public ColorSetting setAlphaAllowed(boolean var1) {
      boolean var9 = var1;
      ColorSetting var10 = this;
      boolean var8 = var9;
      var10.ColorSetting$8 = var8;
      return var10;
   }

   public int getRainbowOffset() {
      return this.Module_8EDE0D;
   }

   public int getBlue() {
      getValue();
      return Color.getBlue();
   }

   public void setAlpha(int var1) {
      String var4 = CommandImpl5();
      int var10 = var1;
      ColorSetting var11 = this;
      if (var4 == null || isAlphaAllowed()) {
         Color var10001 = (Color)var11.getValue();
         int var9 = var10;
         Setting.setValue(ColorUtils.transparency(var10001, var9));
      }
   }

   public ColorSetting(String var1, Color var2) {
      Color var3 = var2;
      ColorSetting var4 = this;
      this(var1, "", var3);
   }

   public void setGreen(int var1) {
      int var2 = var1;
      ColorSetting var3 = this;
      new Color();
      Color var10003 = (Color)var3.getValue();
      Object var10004 = Color.getRed();
      this((int)((Color)var3.getValue()), Color.getBlue(), (int)var3, getAlpha());
      Setting.setValue(var10004);
   }

   public ColorSetting setVisibility(BooleanSupplier var1) {
      BooleanSupplier var2 = var1;
      ColorSetting var3 = this;
      return (ColorSetting)var3.setVisibility(var2);
   }

   public Color getRealValue() {
      return (Color)super.getValue();
   }

   public ColorSetting setRainbow(boolean var1) {
      boolean var9 = var1;
      ColorSetting var10 = this;
      boolean var8 = var9;
      var10.Ȩ = var8;
      return var10;
   }

   public static void ԡ(String var0) {
      Game$7 = var0;
   }

   public static String CommandImpl5() {
      return Game$7;
   }

   static {
      long var14 = b ^ 2035313877851L;
      ԡ("aBAnV");
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var14 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var14 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 7288801834763621594L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var16 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      j = var16;
   }

   private static class_151 c(class_151 var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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
