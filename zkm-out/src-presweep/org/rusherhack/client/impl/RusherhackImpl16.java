package org.rusherhack.client.impl;

import java.awt.Color;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelItemBase;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.MathUtils;

public final class RusherhackImpl16 extends RusherhackImpl41<NumberSetting<?>> {
   private boolean U;
   private double ModuleCommand$4;
   private boolean Rusherhack$53;
   private final Animation И;
   private String ӷ;
   private static final long j = 82905056712687L;
   private static final long z;

   @Override
   public String Қ() {
      boolean var3 = ResizeableWindow$2.Д();
      return this.Rusherhack$53 ? this.ӷ + "_" : Setting.getDisplayName();
   }

   @Override
   public boolean charTyped(char var1) {
      boolean var4 = ResizeableWindow$2.İ();
      char var10 = var1;
      RusherhackImpl16 var11 = this;
      if (!var11.Rusherhack$53) {
         return var11.charTyped(var10);
      }

      label22: {
         if (!Character.isDigit(var10)) {
            boolean var10003 = true;
            if (var10 != '.') {
               var10003 = true;
               if (var10 != '-') {
                  break label22;
               }
            }
         }

         String var9 = var11.ӷ + var10;
         var11.ӷ = var9;
      }

      boolean var10002 = true;
      return true;
   }

   @Override
   public boolean keyTyped(int var1, int var2, int var3) {
      boolean var6 = ResizeableWindow$2.İ();
      int var14 = var1;
      RusherhackImpl16 var15 = this;
      int var16 = var15.Rusherhack$53;
      if (!var6) {
         if (var15.Rusherhack$53) {
            var16 = var14;
            if (!var6) {
               switch (var14) {
                  case 256:
                  case 257:
                     while (false) {
                     }

                     int var18 = 2 & 5;
                     boolean var20 = true;
                     int var11 = var18;
                     var15.Rusherhack$53 = (var11 != 0);

                     try {
                        TextHudElementImpl6();
                     } catch (NumberFormatException var13) {
                        Animation.restart();
                        Animation.play();
                     }

                     boolean var22 = true;
                     return true;
                  case 258:
                  default:
                     var16 = 1;
                     boolean var19 = true;
                     break;
                  case 259:
                     int var10001 = String.length();
                     if (!var6) {
                        if (var10001 > 0) {
                           Object var10002 = 3 >> 2;
                           boolean var10004 = true;
                           String var21 = var15.ӷ;
                           int var10005 = String.length();
                           int var10008 = 2 ^ 3;
                           String var12 = String.substring((int)var21, var10005 - (2 ^ 3));
                           ((RusherhackImpl16)var10002).ӷ = var12;
                        }

                        var10001 = 1;
                        boolean var10003 = true;
                     }

                     return (var10001 != 0);
               }
            }

            return (var16 != 0);
         }

         var16 = var15.keyTyped(var14, var2, var3);
      }

      return (var16 != 0);
   }

   public RusherhackImpl16(PanelBase<?> var1, PanelItemBaseImpl var2, NumberSetting<?> var3) {
      NumberSetting var15 = var3;
      RusherhackImpl16 var16 = this;
      int var10004 = 3 & 4;
      int var10008 = 2 & 5;
      this(var1, var2, var15);
      boolean var10010 = true;
      int var10 = var10008;
      var16.U = (var10 != 0);
      double var11 = 0.0;
      var16.ModuleCommand$4 = var11;
      boolean var10006 = true;
      int var13 = var10004;
      var16.Rusherhack$53 = (var13 != 0);
      var16.И = new Animation(Easing.SINE_PULSE, z);
      String var14 = "";
      var16.ӷ = var14;
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      boolean var8 = ResizeableWindow$2.İ();
      int var18 = var5;
      RusherhackImpl16 var19 = this;
      int var10001 = PanelItemBaseImpl.CommandImpl14(var1, var3);
      if (!var8) {
         if (var10001) {
            var10001 = var18;
            if (!var8) {
               switch (var18) {
                  case 0:
                     while (true) {
                        int var21 = 0;

                        while (var21 == 0) {
                           var21 = 3 >> 1;
                           int var25 = 3 >> 1;
                           if (!var8) {
                              int var13 = var21;
                              var19.U = (var13 != 0);
                              int var24 = 3 & 5;
                              return true & true;
                           }
                        }
                     }
                  case 2:
                     int var14 = 5 >> 2;
                     var19.Rusherhack$53 = (var14 != 0);
                     NumberSetting var10002 = (NumberSetting)var19.Module_653C6C;
                     String var15 = ((Number)Setting.getValue()).toString();
                     ((RusherhackImpl16)var10002).ӷ = var15;
                     int var10004 = 3 >> 1;
                     return (3 >> 1 != 0);
                  default:
                     var10001 = var19.Rusherhack$53;
               }
            }

            if (!var8) {
               if (var10001 != 0) {
                  int var22 = 3 ^ 3;
                  boolean var26 = true;
                  int var16 = var22;
                  var19.Rusherhack$53 = (var16 != 0);
                  TextHudElementImpl6();
               }

               var10001 = 1;
               boolean var23 = true;
            }

            return (var10001 != 0);
         }

         var10001 = var19.Rusherhack$53;
      }

      if (!var8) {
         if (var10001) {
            int var10003 = 2 & 5;
            boolean var10005 = true;
            int var17 = var10003;
            var19.Rusherhack$53 = (var17 != 0);
            TextHudElementImpl6();
         }

         var10001 = var19.mouseClicked(var1, var3, var18);
      }

      return (var10001 != 0);
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
      boolean var8 = ResizeableWindow$2.Д();
      int var14 = var5;
      RusherhackImpl16 var15 = this;
      if (var14 == 0 && var15.U) {
         int var10001 = 2 & 5;
         boolean var10003 = true;
         int var13 = var10001;
         var15.U = (var13 != 0);
      }

      var15.mouseReleased(var1, var3, var14);
   }

   @Override
   public boolean BooleanSetting$7() {
      int var10000 = 3 ^ 3;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   @Override
   public String Ъ() {
      boolean var3 = ResizeableWindow$2.İ();
      return this.Rusherhack$53 ? "" : NumberSetting.getDisplayValue();
   }

   @Override
   public void render(RenderContext var1, double var2, double var4) {
      RusherhackImpl16 var11 = this;
      ResizeableWindow$2.Д();
      PanelItemBase.getPanel();
      IRenderer2D var9 = PanelBase.getRenderer();
      PanelBase var10006 = PanelItemBase.getPanel();
      PanelBase.getFontRenderer();
      int var21;
      int var30 = var21 = Z.CommandImpl(var2, var4);
      ((Ȣ)var10006).Rusherhack$146 = var21;
      int var10 = var30;
      NumberSetting var31 = (NumberSetting)var11.Module_653C6C;
      Number var25 = NumberSetting.getMinimum();
      NumberSetting var8 = var31;
      Number var12 = NumberSetting.getMaximum();
      if (var8 != false) {
         if (var11.U) {
            double var32 = var11 - PanelItemBaseImpl.EventImpl11();
            double var13 = var11 / PanelItemBaseImpl.getWidth();
            Number.doubleValue();
            double var10013 = Number.doubleValue() + (var25 - Number.doubleValue()) * var13;
            boolean var10016 = true;
            double var15 = MathUtils.round(var10013, 2);
            var15 = MathUtils.clamp(Number.doubleValue(), (double)var12, Number.doubleValue());
            boolean var10017 = true;
            NumberSetting.setValue(var15, true ^ true, true ^ true);
         }

         double var10009 = 0.0;
         double var10011 = PanelItemBaseImpl.getWidth();
         int var34 = 3 & 4;
         boolean var10015 = true;
         IRenderer2D.drawRectangle(var10011, (double)var11, PanelItemBaseImpl.getHeight((var34 != 0)), (double)PanelItemBaseImpl.C_0104, Color.getRGB());
         Setting.getValue();
      }

      Number.doubleValue();
      double var33 = var25 - Number.doubleValue();
      double var26 = Number.doubleValue() / (var25 - Number.doubleValue());
      double var22 = (float)MathUtils.interpolate(var26, var11.ModuleCommand$4, 0.2);
      var11.ModuleCommand$4 = var22;
      double var10014 = PanelItemBaseImpl.getWidth() * var11.ModuleCommand$4;
      double var29 = MathUtils.clamp(0.0, (double)var11, PanelItemBaseImpl.getWidth());
      Animation var35 = 0.0;
      double var36 = MathUtils.round(var29, 0.1);
      int var10019 = 3 & 4;
      boolean var10021 = true;
      IRenderer2D.drawRectangle(0.0, var36, (double)var11, PanelItemBaseImpl.getHeight((var10019 != 0)), var10);
      if (var8 != false) {
         var35 = ((RusherhackImpl16)0.0).И;
         if (Animation.isPlaying()) {
            var26 = Animation.get();
            double var37 = 0.0;
            double var38 = PanelItemBaseImpl.getWidth();
            int var10023 = 3 ^ 3;
            boolean var10025 = true;
            double var39 = PanelItemBaseImpl.getHeight((var10023 != 0));
            Color var10024 = Color.RED;
            int var24 = (int)Math.max(255.0 * var26, 100.0);
            IRenderer2D.drawRectangle(var38, (double)var11, var39, (double)ColorUtils.transparency(var10024, var24), Color.getRGB());
         }
      }

      var35.render(var1, var2, var4);
      if (!Setting.ResizeableWindowImpl3()) {
         ResizeableWindow$2.TextHudElementImpl9(var8 == false);
      }
   }

   private void TextHudElementImpl6() {
      RusherhackImpl16 var3 = this;

      try {
         NumberSetting.setValue(Double.parseDouble(var3.ӷ));
      } catch (NumberFormatException var9) {
         String var10001 = InputBuilder.$("oU@XLP\t@F\u0014YU[GL\u0014M[\\VEQ\u0013\u0014R\u0004T");
         int var10004 = 1;
         Object[] var10002 = new Object[2];
         var10004 = true;
         var10004 = 5 >> 3;
         int var10006 = 1;
         var10002[var10004] = var3.ӷ;
         var10006 = 3 >> 1;
         var10002[3 >> 1] = var9;
         Object[] var8 = var10002;
         ILog.error(var10001, var8);
      }
   }

   static {
      long var16 = j ^ 27687112169704L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -694578503408961195L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var18 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      z = var18;
   }

   private static RuntimeException a(RuntimeException var0) {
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
