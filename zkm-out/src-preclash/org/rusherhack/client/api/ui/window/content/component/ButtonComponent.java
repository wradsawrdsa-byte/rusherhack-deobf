package org.rusherhack.client.api.ui.window.content.component;

import java.util.function.Predicate;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.core.interfaces.INamed;

public final class ButtonComponent extends WindowContent implements INamed {
   private boolean C_0175;
   private double GlobalsImpl15;
   private Runnable field_02B6;
   private Predicate<ButtonComponent> C_04C4;
   private double field_03DC;
   private String member_01A7;

   @Override
   public double getHeight() {
      int[] var3 = TextComponent.member_00E6();
      ButtonComponent var10000 = this.GlobalsImpl15;
      IFontRenderer var10001 = 0.0;
      if (var3 == null) {
         if (this.GlobalsImpl15 > 0.0) {
            return this.GlobalsImpl15;
         }

         var10000 = this;
         var10001 = WindowContent.getFontRenderer();
         IFontRenderer.getFontHeight();
         double var10003 = 3.0;
      }

      return (double)(var10000 + var10001);
   }

   public void onClick() {
      int[] var3 = TextComponent.member_00E6();
      if ((var3 != null || this.field_02B6 != null) && (var3 != null || Predicate.test(this))) {
         Runnable.run();
      }
   }

   public void setHeight(double var1) {
      double var9 = var1;
      this.GlobalsImpl15 = var9;
   }

   @Override
   public void renderContent(double var1, double var3, WindowView var5) {
   }

   @Override
   public boolean keyTyped(int var1, int var2, int var3) {
      int var10000 = 2 & 5;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   public ButtonComponent(Window var1, String var2, Runnable var3) {
      Runnable var4 = var3;
      ButtonComponent var5 = this;
      this(var1, var2, -1.0, -1.0, var4);
   }

   public void setPressed(boolean var1) {
      boolean var9 = var1;
      ButtonComponent var10 = this;
      boolean var8 = var9;
      var10.C_0175 = var8;
   }

   public boolean isEnabled() {
      return Predicate.test(this);
   }

   @Override
   public String getName() {
      return this.member_01A7;
   }

   public void setPredicate(Predicate<ButtonComponent> var1) {
      int[] var4 = TextComponent.member_00E6();
      Predicate var10 = var1;
      ButtonComponent var11 = this;
      Predicate var9 = var10 == null ? var0 -> {
         int var10002 = 3 & 5;
         return true & true;
      } : var10;
      var11.C_04C4 = var9;
   }

   public void setWidth(double var1) {
      double var9 = var1;
      this.field_03DC = var9;
   }

   public boolean isPressed() {
      return this.C_0175;
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5) {
      int var10000 = 5 >> 3;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
      int var13 = var5;
      ButtonComponent var14 = this;
      int var10001 = 3 ^ 3;
      var14.mouseReleased(var1, var3, var13);
      boolean var10003 = true;
      int var12 = var10001;
      var14.C_0175 = (var12 != 0);
   }

   public ButtonComponent(Window var1, String var2, double var3, double var5, Runnable var7) {
      Runnable var22 = var7;
      ButtonComponent var23 = this;
      this(var1);
      Predicate var14 = var0 -> {
         int var10002 = 3 >> 1;
         return (3 >> 1 != 0);
      };
      var23.C_04C4 = var14;
      int var10009 = 3 & 4;
      boolean var10011 = true;
      int var15 = var10009;
      var23.C_0175 = (var15 != 0);
      String var16 = var2;
      var23.member_01A7 = var16;
      double var17 = var3;
      var23.field_03DC = var17;
      double var19 = var5;
      var23.GlobalsImpl15 = var19;
      Runnable var21 = var22;
      var23.field_02B6 = var21;
   }

   public void setLabel(String var1) {
      String var9 = var1;
      ButtonComponent var10 = this;
      String var8 = var9;
      var10.member_01A7 = var8;
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      int[] var8 = TextComponent.member_00E6();
      int var14 = var5;
      ButtonComponent var15 = this;
      boolean var10001 = WindowContent.isHovered(var1, var3);
      if (var8 == null) {
         if (var10001) {
            if (var8 != null) {
               return (var14 != 0);
            }

            if (var14 == 0) {
               Predicate var17 = var15.C_04C4;
               boolean var10002 = Predicate.test(var15);
               if (var8 != null) {
                  return (boolean)var17;
               }

               if (var10002) {
                  int var10005 = 5 >> 2;
                  boolean var10007 = true;
                  int var13 = var10005;
                  var15.C_0175 = (var13 != 0);
                  onClick();
                  boolean var16 = true;
                  return (boolean)var15;
               }
            }
         }

         var10001 = false;
         boolean var10003 = true;
      }

      return var10001;
   }

   public void setAction(Runnable var1) {
      Runnable var9 = var1;
      ButtonComponent var10 = this;
      Runnable var8 = var9;
      var10.field_02B6 = var8;
   }

   @Override
   public double getWidth() {
      int[] var3 = TextComponent.member_00E6();
      ButtonComponent var10000 = this.field_03DC;
      IFontRenderer var10001 = 0.0;
      if (var3 == null) {
         if (this.field_03DC > 0.0) {
            return this.field_03DC;
         }

         var10000 = this;
         var10001 = WindowContent.getFontRenderer();
         IFontRenderer.getStringWidth(this.member_01A7);
         double var10003 = 4.0;
      }

      return (double)(var10000 + var10001);
   }

   @Override
   public boolean charTyped(char var1) {
      int var10000 = 5 >> 3;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
