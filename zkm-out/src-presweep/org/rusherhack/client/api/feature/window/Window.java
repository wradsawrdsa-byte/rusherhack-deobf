package org.rusherhack.client.api.feature.window;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.bind.IBindManager;
import org.rusherhack.client.api.feature.command.ToggleableFeatureCommand;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.system.IWindowManager;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.ElementHandlerBase;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.interfaces.IDraggable;
import org.rusherhack.core.interfaces.IHideable;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.interfaces.ITickable;
import org.rusherhack.core.interfaces.ITypeable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;

public abstract class Window
   extends ElementBase
   implements IFeatureConfigurable,
   Globals,
   IDraggable,
   IScrollable,
   ITypeable,
   ITickable,
   IHideable,
   IBindable,
   JsonSerializable {
   private final double Ͱ;
   private final double BooleanSetting$6;
   private double Ɠ;
   private final String Ȕ;
   private final double Є;
   private boolean shutdownCommand;
   @Nullable
   private IGraphic Ʊ;
   private final double ArgImpl3;
   private boolean BooleanSetting$2;
   private String ц;
   private final List<Setting<?>> Ы;
   private String Module_1091C1;
   public double width;
   private boolean Ւ;
   private double Rusherhack$145;
   public double height;
   private static Setting[] Module_C74C76;
   private static final Map i = new HashMap(13);

   private double Rusherhack$73(double var1) {
      Setting[] var5 = ʧ();
      RusherHackAPI.getWindowManager();
      IWindowManager.getWindowHandler();
      float var7;
      return (var7 = ElementHandlerBase.getScale()) <= 0.0F ? var1 : (float)Math.round(var1 * var7) / var7;
   }

   public Window(String var1, double var2, double var4) {
      String var6 = var1;
      Window var7 = this;
      this(var6, 100.0, 100.0, var2, var4);
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
      int var6 = var5;
      getRootView();
      WindowView.mouseReleased(var1, var3, var6);
   }

   public void setDescription(String var1) {
      String var9 = var1;
      Window var10 = this;
      String var8 = var9;
      var10.Module_1091C1 = var8;
   }

   @Override
   public boolean isHovered(double var1, double var3) {
      RusherHackAPI.getWindowManager();
      IWindowManager.getWindowHandler();
      double var11 = var3;
      double var13 = var1;
      return WindowHandlerBase.isElementHovered(this, var13, var11);
   }

   public IRenderer2D getRenderer() {
      RusherHackAPI.getWindowManager();
      return IWindowManager.getRenderer();
   }

   @Override
   public boolean reset() {
      int var10000 = 2 ^ 3;
      int var10010 = 3 >> 2;
      boolean var10012 = true;
      setHidden((var10010 != 0));
      ElementBase.setX(this.Ͱ);
      ElementBase.setY(this.Є);
      double var7 = this.BooleanSetting$6;
      this.width = var7;
      double var9 = this.ArgImpl3;
      this.height = var9;
      boolean var10005 = true;
      return (boolean)this;
   }

   public void setDisplayName(String var1) {
      String var9 = var1;
      Window var10 = this;
      String var8 = var9;
      var10.ц = var8;
   }

   public boolean deserialize(JsonElement var1) {
      Setting[] var4 = ʧ();
      Window var9 = this;
      boolean var10001 = JsonElement.isJsonObject();
      if (var4 == null) {
         if (var10001) {
            JsonObject var7 = JsonElement.getAsJsonObject();
            Object var13 = JsonObject.has(PlayerMessage.$("9"));
            if (var4 == null) {
               if (var13 != 0) {
                  JsonObject.get(Animation.$("e"));
                  ElementBase.setX(JsonElement.getAsDouble());
               }

               var13 = var7;
               JsonObject.has(PlayerMessage.$("8"));
            }

            if (var4 == null) {
               if (var13 != 0) {
                  JsonObject.get(Animation.$("d"));
                  ElementBase.setY(JsonElement.getAsDouble());
               }

               var13 = var7;
               JsonObject.has(PlayerMessage.$("\u0000(\f%\r/"));
            }

            if (var4 == null) {
               if (var13 != 0) {
                  JsonObject.get(Animation.$("\nt\u0006y\u0007s"));
                  setHidden(JsonElement.getAsBoolean());
               }

               var13 = var7;
               JsonObject.has(PlayerMessage.$("'\u0007\"\u001d2\r%"));
            }

            label107:
            if (var4 == null) {
               if (var13 != 0) {
                  var13 = var9;
                  JsonObject.get(Animation.$("{\r~\u0017n\u0007y"));
                  boolean var5;
                  setFocused(var5 = JsonElement.getAsBoolean());
                  if (var4 != null) {
                     break label107;
                  }

                  if (var5) {
                     RusherHackAPI.getWindowManager();
                     IWindowManager.moveToTop(var9);
                  }
               }

               var13 = var7;
               JsonObject.has(PlayerMessage.$("\u001b$\u001c5\u0001/\u000f2"));
            }

            if (var4 == null) {
               if (var13 != 0) {
                  JsonObject.get(Animation.$("\u0011x\u0016i\u000bs\u0005n"));
                  JsonArray var10 = JsonElement.getAsJsonArray();
                  Iterator var8 = JsonArray.iterator();

                  label96:
                  while (true) {
                     while (true) {
                        if (!Iterator.hasNext()) {
                           break label96;
                        }

                        var11 = (JsonElement)Iterator.next();
                        if (var4 != null) {
                           break;
                        }

                        boolean var10009 = JsonElement.isJsonObject();
                        if (var4 != null) {
                           return (boolean)var7;
                        }

                        if (var10009) {
                           JsonElement.getAsJsonObject();
                           JsonObject.get(PlayerMessage.$("\u0006 \u0005$"));
                           break;
                        }
                     }

                     String var6 = JsonElement.getAsString();
                     Setting var12;
                     if (var4 != null || (var12 = IFeatureConfigurable.getSetting(var6)) != null) {
                        Setting.deserialize(var11);
                        if (var4 != null) {
                           break;
                        }
                     }
                  }
               }

               var13 = true;
               boolean var10005 = true;
            }

            return (boolean)var13;
         }

         var10001 = false;
         boolean var10003 = true;
      }

      return var10001;
   }

   public IFontRenderer getFontRenderer() {
      RusherHackAPI.getWindowManager();
      return IWindowManager.getFontRenderer();
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      Setting[] var8 = ʧ();
      int var9 = var5;
      getRootView();
      if (WindowView.mouseClicked(var1, var3, var9)) {
         int var10 = 3 & 5;
         return true & true;
      } else {
         boolean var10004 = true;
         return false;
      }
   }

   public boolean isFocused() {
      return this.shutdownCommand;
   }

   @Override
   public void onKeybindEvent() {
      int var10002 = 3 ^ 3;
      boolean var10004 = true;
      setHidden((var10002 != 0));
      RusherHackAPI.schedule(() -> {
         RusherHackAPI.getWindowManager();
         IWindowManager.moveToTop(this);
      });
   }

   @Override
   public boolean charTyped(char var1) {
      char var2 = var1;
      getRootView();
      return WindowView.charTyped(var2);
   }

   @Override
   public String getBindReference() {
      Animation.$("{\u0007|\u0016h\u0010x=j\u000bs\u0006r\u0015BGn");
      int var10003 = 2 ^ 3;
      Object[] var10001 = new Object[2 ^ 3];
      boolean var9 = true;
      Object var10 = 3 ^ 3;
      boolean var10005 = true;
      String var11 = getName();
      String var10006 = String.toLowerCase();
      String var10007 = PlayerMessage.$("a");
      String var7 = Animation.$("B");
      ((Object[])var11)[var10006] = String.replace(var10007, var7);
      Window var8 = this;
      return String.format((String)var10, (Object[])var8);
   }

   public void onClose() {
      int var10003 = 4 ^ 5;
      setHidden(true ^ true);
   }

   public void setFocused(boolean var1) {
      Setting[] var4 = ʧ();
      boolean var10 = var1;
      Window var11 = this;
      if (var4 == null) {
         boolean var9;
         boolean var12 = var9 = var10;
         var11.shutdownCommand = var9;
         if (var12) {
            return;
         }
      }

      getRootView();
      WindowView.unfocus();
   }

   public abstract WindowView getRootView();

   @Override
   public void mouseMoved(double var1, double var3) {
      if (isDragging()) {
         ElementBase.setX(Rusherhack$73(var1 - this.Rusherhack$145));
         ElementBase.setY(Rusherhack$73(this - this.Ɠ));
      }
   }

   @Override
   public String getReferenceKey() {
      return "feature.window." + IFeatureConfigurable.super.getReferenceKey();
   }

   @Override
   public List<Setting<?>> getSettings() {
      return this.Ы;
   }

   public Window(String var1, double var2, double var4, double var6, double var8) {
      String var27 = var1;
      Window var28 = this;
      ʧ();
      int var10024 = 3 ^ 3;
      int var10026 = 3 ^ 3;
      super();
      Object var17 = null;
      var28.Ʊ = (IGraphic)var17;
      var28.Ы = new ArrayList<>();
      boolean var10028 = true;
      int var18 = var10026;
      var28.BooleanSetting$2 = (var18 != 0);
      boolean var30 = true;
      int var19 = var10024;
      var28.Ւ = (var19 != 0);
      String var10023 = String.toLowerCase();
      String var29 = Animation.$("=");
      String var20 = PlayerMessage.$("\u001e");
      var10023.Ȕ = String.replace(var29, var20);
      String var21 = var27;
      var28.ц = var21;
      String var22 = var27;
      var28.Module_1091C1 = var22;
      String var23 = "";
      var28.width = (double)var23;
      double var25 = var6;
      var28.height = var25;
      ElementBase.setX(var8);
      ElementBase.setY((double)var28);
      var28.Ͱ = var2;
      var28.Є = var4;
      var28.BooleanSetting$6 = var2;
      var28.ArgImpl3 = var4;
      double var12 = var6;
      RusherHackAPI.getBindManager();
      IBindManager.register(var28);
      if (var12 != null) {
         Setting.Ǭ(true);
      }
   }

   public JsonElement serialize() {
      Window var4 = this;
      Setting[] var10000 = ʧ();
      JsonObject var18 = new JsonObject();
      Setting[] var3 = var10000;
      String var10001 = "8";
      String var10003 = "e";
      String var10005 = "'\u0007\"\u001d2\r%";
      String var10007 = "\nt\u0006y\u0007s";
      String var10009 = PlayerMessage.$("\u0006 \u0005$");
      String var12 = getName();
      JsonObject.addProperty((String)var4, var12);
      var10009 = Animation.$(var10009);
      Boolean var13 = isHidden();
      JsonObject.addProperty((String)var4, var13);
      var10009 = PlayerMessage.$(var10009);
      Boolean var14 = isFocused();
      JsonObject.addProperty((String)var4, var14);
      var10009 = Animation.$(var10009);
      Double var15 = ElementBase.getX();
      JsonObject.addProperty((String)var4, var15);
      PlayerMessage.$(var10009);
      Double var16 = ElementBase.getY();
      JsonObject.addProperty((String)var4, var16);
      if (!List.isEmpty()) {
         JsonArray var5 = new JsonArray();
         Iterator var6 = List.iterator();

         label23:
         while (true) {
            Iterator var10013 = Iterator.hasNext();

            int var10015;
            do {
               if (var10013 == false) {
                  break label23;
               }

               var10013 = var6;
               Setting var7 = (Setting)Iterator.next();
               var10015 = 3 >> 2;
               boolean var10017 = true;
            } while (var3 != null);

            if (Setting.shouldSerialize((var10015 != 0))) {
               JsonArray.add(Setting.serialize());
               if (var3 != null) {
                  break;
               }
            }
         }

         String var10014 = Animation.$("\u0011x\u0016i\u000bs\u0005n");
         JsonArray var17 = var5;
         JsonObject.add(var10014, (JsonElement)var17);
      }

      return var18;
   }

   public AbstractCommand createCommand() {
      return new ToggleableFeatureCommand(this);
   }

   @Override
   public boolean keyTyped(int var1, int var2, int var3) {
      int var4 = var3;
      getRootView();
      return WindowView.keyTyped(var1, var2, var4);
   }

   @Override
   public String getDescription() {
      return this.Module_1091C1;
   }

   @Override
   public double getHeight() {
      return this.height;
   }

   @Nullable
   public IGraphic getIcon() {
      return this.Ʊ;
   }

   @Override
   public double getWidth() {
      return this.width;
   }

   public void setIcon(IGraphic var1) {
      IGraphic var9 = var1;
      Window var10 = this;
      IGraphic var8 = var9;
      var10.Ʊ = var8;
   }

   @Override
   public String getName() {
      return this.Ȕ;
   }

   @Override
   public boolean isDragging() {
      return this.Ւ;
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5) {
      int var10000 = 3 >> 2;
      WindowView var10002 = getRootView();
      WindowView.mouseScrolled(var1, var3, var5);
      boolean var10004 = true;
      return (boolean)var10002;
   }

   public void setHidden(boolean var1) {
      boolean var9 = var1;
      Window var10 = this;
      boolean var8 = var9;
      var10.BooleanSetting$2 = var8;
   }

   @Override
   public void tick() {
      getRootView();
      WindowView.tick();
   }

   @Override
   public boolean isHidden() {
      return this.BooleanSetting$2;
   }

   public boolean renderIcon(double var1, double var3, double var5, double var7) {
      if (this.Ʊ != null) {
         int var10000 = 4 ^ 5;
         IRenderer2D var22 = getRenderer();
         double var15 = var7;
         double var17 = var5;
         double var19 = var3;
         double var21 = var1;
         IRenderer2D.drawGraphicRectangle(this.Ʊ, var21, var19, var17, var15);
         boolean var10004 = true;
         return (boolean)var22;
      } else {
         boolean var10002 = true;
         return false;
      }
   }

   @Override
   public String getDisplayName() {
      return this.ц;
   }

   public void setDragging(boolean var1, double var2, double var4) {
      boolean var17 = var1;
      Window var18 = this;
      boolean var12 = var17;
      var18.Ւ = var12;
      double var13 = var2;
      var18.Rusherhack$145 = var13;
      double var15 = var4;
      var18.Ɠ = var15;
   }

   public static void Ǎ(Setting[] var0) {
      Module_C74C76 = var0;
   }

   public static Setting[] ʧ() {
      return Module_C74C76;
   }

   static {
      Ǎ((Setting[])null);
   }

   private static class_151 c(class_151 var0) {
      return var0;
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
