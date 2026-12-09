package org.rusherhack.client.api.ui.panel;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.ScaledElementBase;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.interfaces.IHideable;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.interfaces.ITickable;
import org.rusherhack.core.interfaces.ITypeable;
import org.rusherhack.core.serialize.JsonSerializable;

public abstract class PanelBase<T extends IPanelItem>
   extends ScaledElementBase
   implements IRenderable2D,
   ITickable,
   IClickable,
   IScrollable,
   ITypeable,
   IHideable,
   JsonSerializable,
   INamed,
   IReferenceable {
   private final String ɋ;
   private boolean ȸ;
   public final PanelHandlerBase handler;
   public final List<T> items;
   private String Ɏ;
   private static final Map g = new HashMap(13);

   public void setVisible(boolean var1) {
      boolean var9 = var1;
      PanelBase var10 = this;
      boolean var8 = var9;
      var10.ȸ = var8;
   }

   public T addItem(T var1) {
      IPanelItem var2 = var1;
      PanelBase var3 = this;
      List var10001 = var3.items;
      List.add(var2);
      return (T)var10001;
   }

   public List<T> getItemList() {
      return this.items;
   }

   public boolean deserialize(JsonElement var1) {
      int var4 = PanelItemBase.C_0298();
      JsonElement var7 = var1;
      PanelBase var9 = this;
      boolean var10 = var7 instanceof JsonObject;
      if (var4 != 0) {
         if (var10) {
            JsonObject var8;
            JsonObject var11 = var8 = (JsonObject)var7;
            boolean var10001 = JsonObject.has(ItemReference.$("F\u0017E\u0013"));
            if (var4 == 0) {
               return (boolean)var11;
            }

            if (var10001) {
               JsonObject.get(EnchantReference.$("_#\\'"));
               JsonElement.getAsString();
               boolean var10005 = String.equalsIgnoreCase(getName());
               if (var4 == 0) {
                  return (boolean)var11;
               }

               if (var10005) {
                  JsonObject var10006;
                  var10006 = JsonObject.has(ItemReference.$("\u000e"));
                  label52:
                  if (var4 != 0) {
                     if (var10006 != false) {
                        var10006 = var8;
                        boolean var10007 = JsonObject.has(EnchantReference.$(";"));
                        if (var4 == 0) {
                           break label52;
                        }

                        if (var10007) {
                           JsonObject.get(ItemReference.$("\u000e"));
                           double var5 = JsonElement.getAsDouble();
                           JsonObject.get(EnchantReference.$(";"));
                           JsonElement.getAsDouble();
                           ElementBase.setX(var5);
                           ElementBase.setY((double)var9);
                        }
                     }

                     var10006 = var8;
                     JsonObject.has(ItemReference.$("\u0000A\u0005A\u0014D\u0013"));
                  }

                  if (var4 != 0) {
                     if (var10006 != false) {
                        JsonObject.get(EnchantReference.$("4X1X ]'"));
                        setVisible(JsonElement.getAsBoolean());
                     }

                     var10006 = true;
                     boolean var10008 = true;
                  }

                  return (boolean)var10006;
               }
            }
         }

         var10 = false;
         boolean var10002 = true;
      }

      return var10;
   }

   @Override
   public IFontRenderer getFontRenderer() {
      return PanelHandlerBase.getFontRenderer();
   }

   @Override
   public String getReferenceKey() {
      ItemReference.$("\u0003AXX\u0017F\u0013DX\r\u0005");
      int var10003 = 2 ^ 3;
      Object[] var10001 = new Object[2 ^ 3];
      boolean var9 = true;
      Object var10 = 2 & 5;
      boolean var10005 = true;
      String var11 = getName();
      String var10006 = EnchantReference.$("b");
      String var7 = ItemReference.$(")");
      ((Object[])var11)[String.replace(var10006, var7)] = String.toLowerCase();
      PanelBase var8 = this;
      return String.format((String)var10, (Object[])var8);
   }

   public void setDisplayName(String var1) {
      String var9 = var1;
      PanelBase var10 = this;
      String var8 = var9;
      var10.Ɏ = var8;
   }

   @Override
   public String getDisplayName() {
      return this.Ɏ;
   }

   public T addItem(IFeature var1) {
      IFeature var2 = var1;
      return (T)addItem(createFeatureItem(var2));
   }

   public abstract T createFeatureItem(IFeature var1);

   public void sort() {
   }

   public PanelHandlerBase getPanelHandler() {
      return this.handler;
   }

   public PanelBase(PanelHandlerBase<? extends PanelBase<T>> var1, String var2) {
      String var12 = var2;
      PanelBase var13 = this;
      PanelItemBase.Rusherhack$150();
      int var10006 = 3 & 5;
      super();
      boolean var10008 = true;
      int var10 = var10006;
      var13.ȸ = (var10 != 0);
      var13.items = new ArrayList<>();
      String var11;
      String var10002 = var11 = var12;
      var13.Ɏ = var11;
      var13.ɋ = var10002;
      var13.handler = var1;
   }

   @Override
   public IRenderer2D getRenderer() {
      return IRenderable2D.getRenderer();
   }

   public JsonElement serialize() {
      PanelBase var4 = this;
      PanelItemBase.C_0298();
      JsonObject var13 = new JsonObject();
      String var10001 = "4X1X ]'";
      String var10003 = "\u000f";
      String var10005 = ":";
      String var10007 = ItemReference.$("F\u0017E\u0013");
      String var9 = getName();
      JsonObject.addProperty((String)var4, var9);
      var10007 = EnchantReference.$(var10007);
      Double var10 = ElementBase.getX();
      JsonObject.addProperty((String)var4, var10);
      var10007 = ItemReference.$(var10007);
      Double var11 = ElementBase.getY();
      JsonObject.addProperty((String)var4, var11);
      EnchantReference.$(var10007);
      int var10009;
      if (!isHidden()) {
         var10009 = 4 ^ 5;
         int var10011 = 4 ^ 5;
      } else {
         var10009 = 0;
         boolean var16 = true;
      }

      Boolean var12 = Boolean.valueOf((var10009 != 0));
      JsonObject.addProperty((String)var4, var12);
      return var13;
   }

   @Override
   public String getName() {
      return this.ɋ;
   }

   @Override
   public boolean isHidden() {
      int var3 = PanelItemBase.Rusherhack$150();
      if (!this.ȸ) {
         int var4 = 3 & 5;
         return true & true;
      } else {
         boolean var10002 = true;
         return false;
      }
   }

   private static class_151 b(class_151 var0) {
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
