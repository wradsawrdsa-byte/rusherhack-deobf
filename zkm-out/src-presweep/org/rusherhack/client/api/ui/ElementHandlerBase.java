package org.rusherhack.client.api.ui;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import net.minecraft.class_1041;
import net.minecraft.class_151;
import net.minecraft.class_310;
import net.minecraft.class_332;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.interfaces.IDraggable;
import org.rusherhack.core.interfaces.IHideable;
import org.rusherhack.core.interfaces.IHoverable;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.interfaces.ITickable;
import org.rusherhack.core.interfaces.IToggleable;
import org.rusherhack.core.interfaces.ITypeable;
import org.rusherhack.core.serialize.ISerializable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;

public abstract class ElementHandlerBase<T extends ElementBase>
   implements Globals,
   IRenderable2D,
   IDraggable,
   IScrollable,
   ITypeable,
   ITickable,
   JsonSerializable {
   private final boolean ListView$3;
   public boolean positionsInitialized;
   private static String[] RichTextView$2;
   private static final Map i = new HashMap(13);

   public boolean consumeMouseScroll(double var1, double var3, double var5) {
      ElementHandlerBase var11 = this;
      ElementBase.τ();
      List var10003 = getElements();
      ListIterator var10 = List.listIterator(List.size());
      List var9 = var10003;

      label50:
      while (true) {
         ListIterator var10004 = ListIterator.hasPrevious();

         while (var10004 != false) {
            var10004 = var10;
            ElementBase var21 = (ElementBase)ListIterator.previous();
            ElementHandlerBase var10006 = isEnabled(var21);
            if (var9 == null) {
               return (boolean)var10006;
            }

            if (var9 != null) {
               if (var10006 == false) {
                  continue label50;
               }

               var10006 = var21 instanceof IScrollable;
            }

            if (var9 != null) {
               if (var10006 == false) {
                  continue label50;
               }

               var10006 = var11;
               double var16 = var5;
               double var18 = var3;
               double var20 = var1;
               consumeElementMouseScroll(var21, var20, var18, var16);
            }

            if (var10006 == false) {
               continue label50;
            }

            int var23 = 3 & 5;
            int var10008 = 3 & 5;
            if (var9 != null) {
               return (var23 != 0);
            }
         }

         boolean var22 = false;
         return true;
      }
   }

   @Override
   public void render(RenderContext var1, double var2, double var4) {
      ElementBase.τ();
      Matrix3x2fStack var9 = RenderContext.pose();
      float var18 = getScale();
      var2 /= var18;
      var4 /= var18;
      Matrix3x2fStack.pushMatrix();
      Matrix3x2fStack.translate(0.0F, 0.0F);
      Matrix3x2fStack.scale(var18, var18);
      double var15 = var4;
      double var17 = var2;
      renderElements(var1, var17, var15);
      Matrix3x2fStack.popMatrix();
      Matrix3x2fStack var8 = var9;
      if (var8 == null) {
         Setting.Ǭ(false);
      }
   }

   public float getScale() {
      if (this.ListView$3) {
         return 1.0F;
      }

      float var10000 = 2.0F;
      return class_310.method_22683() / class_1041.method_4495();
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      float var9 = getScale();
      var1 /= var9;
      var3 /= var9;
      return consumeMouseClick(var1, var3, var5);
   }

   public boolean consumeElementMouseScroll(T var1, double var2, double var4, double var6) {
      String var10 = ElementBase.τ();
      ElementBase var11 = var1;
      if (var11 instanceof IScrollable) {
         return IScrollable.mouseScrolled(var2, var4, var6);
      }

      boolean var10002 = true;
      return false;
   }

   public boolean deserialize(JsonElement var1) {
      String var4 = ElementBase.τ();
      ElementHandlerBase var16 = this;
      JsonElement.getAsJsonArray();
      Iterator var15 = JsonArray.iterator();

      Iterator var10003;
      while (true) {
         if (!Iterator.hasNext()) {
            int var12 = 2 ^ 3;
            var16.positionsInitialized = (var12 != 0);
            var10003 = 3 >> 1;
            int var18 = 3 >> 1;
            break;
         }

         var10003 = var15;
         JsonElement var5 = (JsonElement)Iterator.next();
         if (var4 != null) {
            boolean var10005 = JsonElement.isJsonObject();
            if (var4 == null) {
               break;
            }

            if (!var10005) {
               continue;
            }
         }

         JsonObject var17 = JsonElement.getAsJsonObject();
         Object var10006 = DrawMode.$("jfib");
         if (var4 != null) {
            if (!JsonObject.has((String)var10006)) {
               continue;
            }

            var10006 = var17;
            Animation.$("\f|\u000fx");
         }

         JsonObject.get((String)var10006);
         String var6 = JsonElement.getAsString();
         getElement(var6);
         JsonObject var14 = var17;
         ElementHandlerBase var13 = var16;
         Consumer var10009 = var2 -> var13.lambda$deserialize$0(var14, (ElementBase)var2);
         Runnable var11 = () -> {};
         Optional.ifPresentOrElse(var10009, var11);
      }

      return (boolean)var10003;
   }

   public boolean isElementHovered(T var1, double var2, double var4) {
      String var8 = ElementBase.τ();
      ElementBase var17 = var1;
      double var9 = ElementBase.getX();
      double var11 = ElementBase.getY();
      double var13 = var17 instanceof ScaledElementBase var15 ? ScaledElementBase.getScaledWidth() : ElementBase.getWidth();
      double var18 = var17 instanceof ScaledElementBase ? ScaledElementBase.getScaledHeight() : ElementBase.getHeight();
      if (var2 >= var9 && var2 <= var9 + var13 && var4 >= var11 && var4 <= var11 + var18) {
         int var19 = 4 ^ 5;
         return true ^ true;
      } else {
         boolean var10006 = true;
         return false;
      }
   }

   public abstract void moveElementToTop(T var1);

   public void renderElement(T var1, RenderContext var2, double var3, double var5) {
      String var9 = ElementBase.τ();
      ElementBase var19 = var1;
      if (var19 instanceof IRenderable2D var10) {
         Matrix3x2fStack var11 = RenderContext.pose();
         Matrix3x2fStack.pushMatrix();
         float var10005 = (float)ElementBase.getX();
         Matrix3x2fStack.translate((float)var19, (float)ElementBase.getY());
         double var16 = var5;
         double var18 = var3;
         IRenderable2D.render(var2, var18, var16);
         Matrix3x2fStack.popMatrix();
      }
   }

   public boolean consumeElementCharTyped(T var1, char var2) {
      String var5 = ElementBase.τ();
      ElementBase var6 = var1;
      if (var6 instanceof ITypeable) {
         return ITypeable.charTyped(var2);
      }

      boolean var10002 = true;
      return false;
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5) {
      float var10 = getScale();
      var1 /= var10;
      var3 /= var10;
      return consumeMouseScroll(var1, var3, var5);
   }

   public boolean isEnabled(T var1) {
      String var4;
      IToggleable var10000;
      var4 = ElementBase.τ();
      var5 = var1;
      var10000 = var5 instanceof IToggleable;
      label45:
      if (var4 != null) {
         if (var10000 != false) {
            var10000 = (IToggleable)var5;
            int var10001 = IToggleable.isToggled();
            if (var4 == null) {
               break label45;
            }

            if (!var10001) {
               var10001 = 3 & 4;
               boolean var10003 = true;
               return (var10001 != 0);
            }
         }

         var10000 = var5 instanceof IHideable;
      }

      if (var4 != null) {
         if (var10000 != false) {
            IHideable var10 = (IHideable)var5;
            int var7 = IHideable.isHidden();
            if (var4 == null) {
               return (boolean)var10;
            }

            if (var7) {
               var7 = 5 >> 3;
               boolean var9 = true;
               return (var7 != 0);
            }
         }

         var10000 = true;
         boolean var10002 = true;
      }

      return (boolean)var10000;
   }

   @Override
   public void mouseMoved(double var1, double var3) {
      float var8 = getScale();
      var1 /= var8;
      var3 /= var8;
      consumeMouseMove(var1, var3);
   }

   @Override
   public boolean keyTyped(int var1, int var2, int var3) {
      ElementHandlerBase var9 = this;
      ElementBase.τ();
      List var10003 = getElements();
      ListIterator var7 = List.listIterator(List.size());
      int var10004 = 2 & 5;
      Object var10006 = true;
      List var6 = var10003;

      label50:
      while (true) {
         ListIterator var18 = ListIterator.hasPrevious();

         while (var18 != false) {
            var18 = var7;
            ElementBase var17 = (ElementBase)ListIterator.previous();
            var10006 = isEnabled(var17);
            if (var6 == null) {
               return (boolean)var10006;
            }

            if (var6 != null) {
               if (var10006 == 0) {
                  var10006 = var7;
                  continue label50;
               }

               var10006 = var17 instanceof ITypeable;
            }

            if (var6 != null) {
               if (var10006 == 0) {
                  continue label50;
               }

               var10006 = var9;
               int var14 = var3;
               int var15 = var2;
               int var16 = var1;
               consumeElementKeyTyped(var17, var16, var15, var14);
            }

            if (var10006 == 0) {
               continue label50;
            }

            var10006 = 2 ^ 3;
            int var10008 = 2 ^ 3;
            if (var6 != null) {
               return (boolean)var10006;
            }
         }

         return (boolean)var10006;
      }
   }

   public JsonElement serialize() {
      ElementBase.τ();
      JsonArray var4 = new JsonArray();
      List var10002 = getElements();
      Iterator var5 = List.iterator();
      List var3 = var10002;

      label29:
      while (true) {
         Iterator var10003 = Iterator.hasNext();

         int var10005;
         do {
            if (var10003 == false) {
               return var4;
            }

            var10003 = var5;
            ElementBase var7;
            ElementBase var10004 = var7 = (ElementBase)Iterator.next();
            if (var3 != null) {
               if (!(var10004 instanceof JsonSerializable)) {
                  continue label29;
               }

               var10004 = var7;
            }

            JsonSerializable var8 = (JsonSerializable)var10004;
            var10005 = 5 >> 3;
            boolean var10007 = true;
         } while (var3 == null);

         if (ISerializable.shouldSerialize((var10005 != 0))) {
            JsonArray.add((JsonElement & JsonElement)ISerializable.serialize());
            if (var3 == null) {
               return var4;
            }
         }
      }
   }

   public boolean consumeElementMouseRelease(T var1, double var2, double var4, int var6) {
      String var9 = ElementBase.τ();
      ElementBase var10 = var1;
      boolean var10000 = var10 instanceof IClickable;
      if (var9 != null) {
         if (var10000) {
            IClickable.mouseReleased(var2, var4, var6);
         }

         var10000 = false;
         boolean var10002 = true;
      }

      return var10000;
   }

   public boolean consumeElementMouseMove(T var1, double var2, double var4) {
      String var8 = ElementBase.τ();
      ElementBase var9 = var1;
      boolean var10000 = var9 instanceof IDraggable;
      if (var8 != null) {
         if (var10000) {
            IDraggable.mouseMoved(var2, var4);
         }

         var10000 = false;
         boolean var10002 = true;
      }

      return var10000;
   }

   public boolean consumeMouseClick(double var1, double var3, int var5) {
      ElementHandlerBase var10 = this;
      ElementBase.τ();
      List var10003 = getElements();
      ListIterator var9 = List.listIterator(List.size());
      List var8 = var10003;

      label50:
      while (true) {
         ListIterator var10004 = ListIterator.hasPrevious();

         while (var10004 != false) {
            var10004 = var9;
            ElementBase var20 = (ElementBase)ListIterator.previous();
            ElementHandlerBase var10006 = isEnabled(var20);
            if (var8 == null) {
               return (boolean)var10006;
            }

            if (var8 != null) {
               if (var10006 == false) {
                  continue label50;
               }

               var10006 = var20 instanceof IClickable;
            }

            if (var8 != null) {
               if (var10006 == false) {
                  continue label50;
               }

               var10006 = var10;
               int var15 = var5;
               double var17 = var3;
               double var19 = var1;
               consumeElementMouseClick(var20, var19, var17, var15);
            }

            if (var10006 == false) {
               continue label50;
            }

            int var22 = 2 ^ 3;
            moveElementToTop(var20);
            boolean var10009 = true;
            if (var8 != null) {
               return (boolean)var10;
            }
         }

         boolean var21 = false;
         return true;
      }
   }

   public void consumeMouseMove(double var1, double var3) {
      ElementHandlerBase var9 = this;
      ElementBase.τ();
      List var10002 = getElements();
      Iterator var8 = List.iterator();
      List var7 = var10002;

      while (true) {
         ElementHandlerBase var10005;
         while (true) {
            if (!Iterator.hasNext()) {
               return;
            }

            var17 = (ElementBase)Iterator.next();
            var10005 = isEnabled(var17);
            if (var7 == null) {
               break;
            }

            if (var10005 != false) {
               var10005 = var17 instanceof IDraggable;
               break;
            }
         }

         if (var7 != null) {
            if (var10005 == false) {
               continue;
            }

            var10005 = var9;
            double var14 = var3;
            double var16 = var1;
            consumeElementMouseMove(var17, var16, var14);
         }

         if (var10005 != false) {
            if (var7 != null) {
               return;
            }

            return;
         }
      }
   }

   public void consumeMouseRelease(double var1, double var3, int var5) {
      ElementHandlerBase var10 = this;
      ElementBase.τ();
      List var10002 = getElements();
      Iterator var9 = List.iterator();
      List var8 = var10002;

      while (Iterator.hasNext()) {
         ElementBase var20;
         ElementHandlerBase var10004 = (var20 = (ElementBase)Iterator.next()) instanceof IClickable;
         if (var8 != null) {
            if (var10004 == false) {
               continue;
            }

            var10004 = var10;
            int var15 = var5;
            double var17 = var3;
            double var19 = var1;
            consumeElementMouseRelease(var20, var19, var17, var15);
         }

         if (var10004 != false && var8 != null) {
            return;
         }
      }
   }

   @Override
   public boolean isHovered(double var1, double var3) {
      ElementBase.τ();
      List var10002 = getElements();
      Iterator var8 = List.iterator();
      List var7 = var10002;

      label50:
      while (true) {
         Iterator var10003 = Iterator.hasNext();

         while (var10003 != false) {
            var10003 = var8;
            ElementBase var10 = (ElementBase)Iterator.next();
            IClickable var10005 = isEnabled(var10);
            if (var7 == null) {
               return (boolean)var10005;
            }

            if (var7 != null) {
               if (var10005 == false) {
                  continue label50;
               }

               var10005 = var10 instanceof IClickable;
            }

            if (var7 != null) {
               if (var10005 == false) {
                  continue label50;
               }

               var10005 = (IClickable)var10;
               IHoverable.isHovered(var1, var3);
            }

            if (var10005 == false) {
               continue label50;
            }

            int var12 = 3 >> 1;
            int var10007 = 3 >> 1;
            if (var7 != null) {
               return (var12 != 0);
            }
         }

         boolean var11 = false;
         return true;
      }
   }

   public Optional<T> getElement(String var1) {
      ElementBase.τ();
      List var10002 = getElements();
      Iterator var5 = List.iterator();
      List var4 = var10002;

      label26:
      while (Iterator.hasNext()) {
         Object var10004 = Iterator.next();

         do {
            ElementBase var7;
            INamed var8 = (var7 = (ElementBase)var10004) instanceof INamed;
            if (var4 != null) {
               if (var8 == false) {
                  continue label26;
               }

               var8 = (INamed)var7;
               INamed.getName();
               String.equalsIgnoreCase(var1);
            }

            if (var8 == false) {
               continue label26;
            }

            var10004 = Optional.of(var7);
         } while (var4 == null);

         return (Optional<T>)var10004;
      }

      return Optional.empty();
   }

   @Override
   public boolean charTyped(char var1) {
      ElementHandlerBase var5 = this;
      ElementBase.τ();
      List var10003 = getElements();
      ListIterator var7 = List.listIterator(List.size());
      List var4 = var10003;
      int var14 = 3 >> 2;
      boolean var10005 = true;

      label50:
      while (true) {
         ListIterator var10004 = ListIterator.hasPrevious();

         Object var16;
         while (var10004 != false) {
            var10004 = var7;
            ElementBase var13 = (ElementBase)ListIterator.previous();
            var16 = isEnabled(var13);
            if (var4 == null) {
               return (boolean)var16;
            }

            if (var4 != null) {
               if (var16 == 0) {
                  var16 = var7;
                  continue label50;
               }

               var16 = var13 instanceof ITypeable;
            }

            if (var4 != null) {
               if (var16 == 0) {
                  continue label50;
               }

               var16 = var5;
               char var12 = var1;
               consumeElementCharTyped(var13, var12);
            }

            if (var16 == 0) {
               continue label50;
            }

            var16 = 5 >> 2;
            int var10008 = 5 >> 2;
            if (var4 != null) {
               return (boolean)var16;
            }
         }

         return (boolean)var16;
      }
   }

   public boolean consumeElementMouseClick(T var1, double var2, double var4, int var6) {
      String var9 = ElementBase.τ();
      ElementBase var10 = var1;
      if (var10 instanceof IClickable) {
         return IClickable.mouseClicked(var2, var4, var6);
      }

      boolean var10002 = true;
      return false;
   }

   public boolean consumeElementKeyTyped(T var1, int var2, int var3, int var4) {
      String var7 = ElementBase.τ();
      ElementBase var8 = var1;
      if (var8 instanceof ITypeable) {
         return ITypeable.keyTyped(var2, var3, var4);
      }

      boolean var10002 = true;
      return false;
   }

   public abstract void initialize();

   public void renderElements(RenderContext var1, double var2, double var4) {
      String var8 = ElementBase.τ();
      ElementHandlerBase var11 = this;
      IRenderer2D var9 = IRenderable2D.getRenderer();
      Object var10;
      if ((var10 = IRenderer2D.isBuilding()) == false) {
         RenderContext.graphics();
         IFontRenderer var17 = IRenderable2D.getFontRenderer();
         IRenderer2D.begin((class_332)var11, var17);
      }

      getElements();
      Iterator var22 = List.iterator();

      Iterator var10005;
      while (true) {
         if (!Iterator.hasNext()) {
            var10005 = (Iterator)var10;
            break;
         }

         var10005 = var22;
         ElementBase var12 = (ElementBase)Iterator.next();
         Object var10007 = var12;
         if (var8 != null) {
            boolean var23 = isEnabled(var12);
            if (var8 == null) {
               break;
            }

            if (!var23) {
               continue;
            }

            var10007 = var11;
         }

         double var18 = var4;
         double var20 = var2;
         RenderContext var21 = var1;
         renderElement((T)var10007, var21, var20, var18);
      }

      if (var10005 == false) {
         IRenderer2D.end();
      }
   }

   @Override
   public void tick() {
      ElementBase.τ();
      List var10002 = getElements();
      Iterator var4 = List.iterator();
      List var3 = var10002;

      while (Iterator.hasNext()) {
         label42: {
            ElementBase var6 = (ElementBase)Iterator.next();
            boolean var10005 = isEnabled(var6);
            if (var3 != null) {
               if (!var10005) {
                  continue;
               }

               if (var3 == null) {
                  break label42;
               }

               var10005 = var6 instanceof ITickable;
            }

            if (!var10005) {
               continue;
            }
         }

         ITickable.tick();
         if (var3 == null) {
            break;
         }
      }
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
      float var9 = getScale();
      var1 /= var9;
      var3 /= var9;
      consumeMouseRelease(var1, var3, var5);
   }

   @Override
   public boolean shouldSerialize(boolean var1) {
      ElementHandlerBase var2 = this;
      return var2.positionsInitialized;
   }

   public abstract void setDefaultPositions();

   public ElementHandlerBase(boolean var1) {
      boolean var9 = var1;
      ElementHandlerBase var10 = this;
      int var10003 = 3 >> 2;
      super();
      boolean var10005 = true;
      int var8 = var10003;
      var10.positionsInitialized = (var8 != 0);
      var10.ListView$3 = var9;
   }

   public abstract List<T> getElements();

   public static void Rusherhack$137(String[] var0) {
      RichTextView$2 = var0;
   }

   public static String[] È() {
      return RichTextView$2;
   }

   static {
      Rusherhack$137((String[])null);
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
