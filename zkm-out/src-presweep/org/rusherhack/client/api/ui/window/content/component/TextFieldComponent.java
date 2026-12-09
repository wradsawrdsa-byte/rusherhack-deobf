package org.rusherhack.client.api.ui.window.content.component;

import java.awt.Color;
import java.util.function.Consumer;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.IScissorable;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.api.utils.objects.TextField;
import org.rusherhack.client.impl.render.RenderImpl7;
import org.rusherhack.core.interfaces.ITypeable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public class TextFieldComponent extends WindowContent {
   private Consumer<String> ɳ;
   private final Timer ƙ;
   public final TextField textField;
   public boolean focused;
   private boolean ɧ;
   private final boolean ȿ;
   private final double ɕ;
   private final Timer Õ;
   private String C_022D;
   private double Ņ;
   private static final long a = 70195524075020L;
   private static final long d;

   public TextField getTextField() {
      return this.textField;
   }

   @Override
   public double getHeight() {
      WindowContent.getFontRenderer();
      return IFontRenderer.getFontHeight() * this.ɕ;
   }

   public void setWidth(double var1) {
      double var9 = var1;
      this.Ņ = var9;
   }

   public String getLabel() {
      return this.C_022D;
   }

   @Override
   public boolean keyTyped(int var1, int var2, int var3) {
      int[] var6 = TextComponent.æ();
      Object var7 = var1;
      TextFieldComponent var8 = this;
      boolean var10001 = isFocused();
      if (var6 == null) {
         if (var10001) {
            Timer var13 = var8.Õ;
            int var10002 = Timer.passed(200.0);
            if (var6 != null) {
               return (boolean)var13;
            }

            if (var10002) {
               TextField var9 = (TextField)var7;
               if (var6 == null) {
                  label38: {
                     int var12 = (int)d;
                     boolean var10005 = true;
                     if (var7 == var12) {
                        var10 = var8;
                        if (var6 != null) {
                           break label38;
                        }

                        if (var8.ɳ != null) {
                           var10002 = 2 ^ 3;
                           Consumer.accept(getValue());
                           boolean var10006 = true;
                           return (boolean)var8;
                        }
                     }

                     var10 = var8;
                  }

                  var9 = var10.textField;
                  TextField.keyTyped((int)var7, var2, var3);
               }

               return (boolean)var9;
            }
         }

         var10001 = false;
         boolean var10003 = true;
      }

      return var10001;
   }

   @Override
   public double getWidth() {
      return this.Ņ;
   }

   @Override
   public void renderContent(double var1, double var3, WindowView var5) {
      double var8;
      double var11;
      double var13;
      label101: {
         var58 = this;
         TextComponent.æ();
         IRenderer2D var56 = WindowContent.getRenderer();
         IFontRenderer var2 = WindowContent.getFontRenderer();
         Object var9 = var58.x + 2.0;
         double var10004 = var58.y + 0.5;
         var11 = var2 + IFontRenderer.getFontHeight() * (var58.ɕ - 1.0) / 2.0;
         String var57 = getDisplayValue();
         var8 = var10004;
         var13 = var9 - 1.0;
         IScissorable.scissorBox((double)var58, getWidth(), (double)var58, getHeight());
         ITypeable var10008 = String.isEmpty();
         if (var8 == null) {
            if (var10008 != false) {
               Color var61 = Color.GRAY;
               int var30 = Color.getRGB();
               Color var32 = var61;
               double var34 = var11;
               IFontRenderer.drawString((String)var9, var34, (double)var32, var30);
               break label101;
            }

            var10008 = var58;
            isFocused();
         }

         label92: {
            label91: {
               label90: {
                  if (var8 == null) {
                     if (var10008 == false) {
                        break label90;
                     }

                     if (var8 != null) {
                        break label91;
                     }

                     var10008 = var58.textField;
                     TextField.getHighlighted();
                     String.isEmpty();
                  }

                  if (var10008 == false) {
                     break label91;
                  }
               }

               boolean var10014 = true;
               int var50 = -1;
               double var52 = var11;
               Object var54 = var9;
               IFontRenderer.drawString(var57, (double)var54, var52, var50);
               break label92;
            }

            getDisplayValue();
            int var10011 = 3 >> 2;
            boolean var10013 = true;
            String var15 = String.substring((int)var58.textField, TextField.getHighlightStartPos());
            getDisplayValue();
            TextField.getHighlightStartPos();
            String var16 = String.substring((int)var58.textField, TextField.getHighlightEndPos());
            getDisplayValue();
            String var17 = String.substring(TextField.getHighlightEndPos());
            double var18 = var2 + IFontRenderer.getStringWidth(var15);
            double var20 = var11;
            double var22 = IFontRenderer.getStringWidth(var16);
            double var24 = IFontRenderer.getFontHeight();
            boolean var10034 = true;
            IRenderer2D.drawRectangle(var18, var20, var22, var24, -1);
            boolean var10032 = true;
            int var35 = -1;
            double var37 = var11;
            Object var39 = var9;
            double var10027 = IFontRenderer.drawString((String)var2, (double)var39, var37, var35);
            int var10029 = 2 & 5;
            boolean var10031 = true;
            int var40 = var10029;
            double var42 = var11;
            double var44 = var10027;
            double var10026 = IFontRenderer.drawString((String)var2, var44, var42, var40);
            boolean var10030 = true;
            int var45 = -1;
            double var47 = var11;
            double var49 = var10026;
            IFontRenderer.drawString((String)var56, var49, var47, var45);
         }

         int var10012 = 5 >> 3;
         boolean var63 = true;
         var13 = var10012 + IFontRenderer.getStringWidth(String.substring((int)var58.textField, TextField.getCursorPosition()));
      }

      boolean var62 = Timer.passed(500.0);
      if (var8 == null) {
         if (var62) {
            int var64;
            label75: {
               var64 = var58.ɧ;
               if (var8 == null) {
                  if (!var58.ɧ) {
                     var64 = 3 >> 1;
                     int var65 = 3 >> 1;
                     break label75;
                  }

                  var64 = 0;
               }

               boolean var10016 = true;
            }

            int var55 = var64;
            var58.ɧ = (var55 != 0);
            Timer.reset();
         }

         var62 = var58.focused;
      }

      label67: {
         if (var8 == null) {
            if (!var62) {
               break label67;
            }

            var62 = var58.ɧ;
         }

         if (var62) {
            double var59 = 1.0;
            double var60 = IFontRenderer.getFontHeight();
            boolean var10021 = true;
            IRenderer2D.drawRectangle(var13, var11, 1.0, var60, -1);
         }
      }

      IScissorable.popScissorBox();
      if (var8 != null) {
         Setting.Ǭ(!Setting.ResizeableWindowImpl3());
      }
   }

   public void setFocused(boolean var1) {
      int[] var4 = TextComponent.æ();
      boolean var10 = var1;
      TextFieldComponent var11 = this;
      if (var4 == null) {
         boolean var9;
         boolean var12 = var9 = var10;
         var11.focused = var9;
         if (!var12) {
            return;
         }
      }

      Timer.reset();
   }

   public void setValue(String var1) {
      String var2 = var1;
      TextField.reset();
      TextField.insertText(var2);
   }

   public TextFieldComponent(Window var1, String var2, double var3) {
      String var5 = var2;
      TextFieldComponent var6 = this;
      int var10004 = 3 >> 2;
      boolean var10006 = true;
      this(var1, var5, var3, (var10004 != 0));
   }

   public TextFieldComponent(Window var1, String var2, double var3, boolean var5) {
      boolean var19 = var5;
      TextFieldComponent var20 = this;
      TextComponent.æ();
      int var10004 = 3 >> 2;
      int var10008 = 3 >> 2;
      this(var1);
      var20.textField = new TextField();
      boolean var10010 = true;
      int var13 = var10008;
      var20.focused = (var13 != 0);
      var20.Õ = new Timer();
      var20.ƙ = new Timer();
      boolean var10006 = true;
      int var14 = var10004;
      var20.ɧ = (var14 != 0);
      Consumer var15 = var1x -> {
         TextFieldComponent var9 = this;
         int var10001 = 3 ^ 3;
         boolean var10003 = true;
         int var8 = var10001;
         var9.focused = (var8 != 0);
      };
      var20.ɳ = var15;
      String var16 = var2;
      var20.C_022D = var16;
      double var17 = var3;
      var20.Ņ = var17;
      var20.ɕ = 1.25;
      var20.ȿ = var19;
   }

   public String getValue() {
      return TextField.getDisplayText();
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      int[] var8 = TextComponent.æ();
      TextFieldComponent var9 = this;
      TextFieldComponent var10001 = WindowContent.isHovered(var1, var3);
      if (var8 == null) {
         if (var10001 != false) {
            int var12 = 3 & 5;
            setFocused(true & true);
            boolean var13 = true;
            return (boolean)var9;
         }

         var10001 = var9;
         int var10002 = 2 & 5;
         boolean var10004 = true;
         setFocused((var10002 != 0));
         var10002 = 5 >> 3;
         var10004 = true;
      }

      return (boolean)var10001;
   }

   public void setCharacterFilter(Predicate<Character> var1) {
      Predicate var2 = var1;
      TextField.setCharacterFilter(var2);
   }

   @Override
   public void unfocus() {
      int var10001 = 5 >> 3;
      boolean var10003 = true;
      int var7 = var10001;
      this.focused = (var7 != 0);
   }

   public void setLabel(String var1) {
      String var9 = var1;
      TextFieldComponent var10 = this;
      String var8 = var9;
      var10.C_022D = var8;
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5) {
      int var10000 = 2 & 5;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   @Override
   public boolean charTyped(char var1) {
      int[] var4 = TextComponent.æ();
      char var10 = var1;
      TextFieldComponent var12 = this;
      boolean var10001 = isFocused();
      if (var4 == null) {
         if (var10001) {
            Timer var14 = var12.Õ;
            boolean var10002 = Timer.passed(200.0);
            if (var4 != null) {
               return (boolean)var14;
            }

            if (var10002) {
               boolean var11;
               boolean var13 = var11 = TextField.charTyped(var10);
               if (var4 == null) {
                  if (var13) {
                     Object var10004 = 5 >> 3;
                     Timer var10005 = var12.ƙ;
                     Timer.reset();
                     boolean var10007 = true;
                     Timer var9 = var10005;
                     ((TextFieldComponent)var10004).ɧ = (boolean)var9;
                  }

                  var13 = var11;
               }

               return var13;
            }
         }

         var10001 = false;
         boolean var10003 = true;
      }

      return var10001;
   }

   public boolean isFocused() {
      return this.focused;
   }

   public void setReturnCallback(Consumer<String> var1) {
      Consumer var9 = var1;
      TextFieldComponent var10 = this;
      Consumer var8 = var9;
      var10.ɳ = var8;
   }

   public String getDisplayValue() {
      int[] var3 = TextComponent.æ();
      if (this.ȿ) {
         TextField.getDisplayText();
         String var10002 = RenderImpl7.C_022D("1");
         String var8 = "*";
         return String.replaceAll(var10002, var8);
      } else {
         return TextField.getDisplayText();
      }
   }

   public TextFieldComponent(Window var1, double var2) {
      Window var4 = var1;
      TextFieldComponent var5 = this;
      this(var4, "", var2);
   }

   static {
      long var0 = a ^ 45395350092380L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 2518272946341153315L;
      int var6 = (int)var2.doFinal(new byte[]{(byte)(var4 >>> 56), (byte)(var4 >>> 48), (byte)(var4 >>> 40), (byte)(var4 >>> 32), (byte)(var4 >>> 24), (byte)(var4 >>> 16), (byte)(var4 >>> 8), (byte)var4});
      long var7 = (((Object[])var6)[0] & 255L) << 56 | (((Object[])var6)[1] & 255L) << 48 | (((Object[])var6)[2] & 255L) << 40 | (((Object[])var6)[3] & 255L) << 32 | (((Object[])var6)[4] & 255L) << 24 | (((Object[])var6)[5] & 255L) << 16 | (((Object[])var6)[6] & 255L) << 8 | ((Object[])var6)[7] & 255L;
      int var10001 = -1;
      d = var7;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
