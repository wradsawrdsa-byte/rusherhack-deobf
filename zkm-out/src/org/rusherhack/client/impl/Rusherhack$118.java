package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.ui.theme.ThemeBase;

public final class Rusherhack$118 extends ClickableImpl {
   private final IGraphic member_01B8;
   private final Rusherhack$13 RusherhackImpl4;
   private final double Rusherhack$35;
   private final String member_0106;
   private final Function<Rusherhack$13, Boolean> Module_EE8105;
   private long PopupWindow$5;
   private static final Map f = new HashMap(13);

   @Override
   public void render(RenderContext var1, double var2, double var4) {
      Rusherhack$118 var33 = this;
      ClickableImpl.member_0417();
      IRenderer2D var32 = ClickableImpl.getRenderer();
      RichTextView$2();
      IRenderer2D.drawRectangle(method_01A3(), (double)2.0F, (double)Color.BLACK, (double)Color.getRGB(), (float)member_0544.field_0552, (int)ThemeBase.getPrimaryColor(), Color.getRGB());
      double var10010 = var33.Rusherhack$35;
      Object var10011 = var33.member_0194;
      double var10013 = RichTextView$2();
      double var15 = method_01A3();
      Rusherhack$118 var17 = var33;
      double var19 = var10013;
      Rusherhack$118 var21 = var33;
      IRenderer2D.drawGraphicRectangle((IGraphic)var10011, (double)var21, var19, (double)var17, var15);
      double var8 = var10010;
      long var9;
      long var37;
      Rusherhack$118 var35 = (var37 = (var9 = System.currentTimeMillis() - var33.PopupWindow$5) - 2000L) == 0L ? 0 : (var37 < 0L ? -1 : 1);
      if (var8 != false) {
         if (var35 <= 0) {
            float var34 = 1.0F - (float)(var9 - 1000L) / 1000.0F;
            Object var36 = var33.member_0194;
            double var10015 = RichTextView$2();
            double var10017 = method_01A3();
            double var22 = 0.0;
            float var23 = var34;
            double var25 = var10017;
            Rusherhack$118 var27 = var33;
            double var29 = var10015;
            Rusherhack$118 var31 = var33;
            IRenderer2D.drawGraphicRectangle((IGraphic)var36, (double)var31, var29, (double)var27, var25, var23, var22);
         }

         var35 = var33;
         isHovered(var2, var4);
      }

      if (var35 != 0) {
         member_0544.Rusherhack$78(var33.member_0106);
      }
   }

   @Override
   public boolean isHovered(double param1, double param3) {
         member_0544.Rusherhack$78(var33.LogImpl);
      }

   @Override
   public double method_01A3() {
      return 12.0;
   }

   @Override
   public double RichTextView$2() {
      return 12.0;
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      boolean var8 = ClickableImpl.member_0417();
      Rusherhack$118 var15 = this;
      Boolean var10001 = (Boolean)Function.apply(var15.RusherhackImpl4);
      if (Boolean.booleanValue()) {
         long var13 = System.currentTimeMillis();
         var15.PopupWindow$5 = var13;
      }

      boolean var10004 = true;
      return true;
   }

   public Rusherhack$118(member_0549 var1, String var2, double var3, double var5, member_0549 var7, Rusherhack$13 var8, Function var9, IGraphic var10) {
      IGraphic var19 = var10;
      Rusherhack$118 var20 = this;
      this(var1, var5, var7);
      long var17 = 0L;
      var20.PopupWindow$5 = var17;
      var20.member_0106 = var2;
      var20.Rusherhack$35 = var3;
      var20.RusherhackImpl4 = var8;
      var20.Module_EE8105 = var9;
      var20.member_01B8 = var19;
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
