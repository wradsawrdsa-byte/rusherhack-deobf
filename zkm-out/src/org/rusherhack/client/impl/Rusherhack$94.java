package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.IdentifierException;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.BookViewScreen;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.client.gui.screens.inventory.BookViewScreen.class_3931;
import org.joml.Matrix3x2fStack;
import org.rusherhack.core.setting.Setting;

public final class Rusherhack$94 extends RusherhackImpl33 {
   private static final Map e = new HashMap(13);

   @Override
   public float RusherhackImpl14() {
      Float var10001 = (Float)Setting.getValue();
      return Float.floatValue();
   }

   @Override
   public int getWidth(Font var1) {
      Rusherhack$94 var2 = this;
      float var10000 = 145.0F;
      return (int)(var2 * RusherhackImpl14());
   }

   @Override
   public void Rusherhack$103(GuiGraphics var1, Matrix3x2fStack var2, double var3, double var5, double var7, double var9) {
      class_3931 var32 = class_3931.fromItem(RusherhackImpl33.method_03A5());
      float var8 = RusherhackImpl14();
      int var10002 = 180;
      boolean var10004 = true;
      var10002 = 145;
      var10004 = true;
      Matrix3x2fStack.pushMatrix();
      Matrix3x2fStack.translate((float)var3, (float)var5);
      Matrix3x2fStack.scale(var8, var8);
      float var10009 = 16.0F;
      int var10013 = 2 & 5;
      int var10015 = 1;
      int var10014 = 3 >> 2;
      boolean var10016 = true;
      boolean var10019 = true;
      int var10020 = 1;
      boolean var10021 = true;
      boolean var10022 = true;
      int var17 = 256;
      int var18 = 256;
      int var19 = 180;
      int var20 = 145;
      float var21 = 1.0F;
      float var22 = 20.0F;
      int var23 = var10014;
      int var24 = var10013;
      Identifier var25 = BookViewScreen.BOOK_LOCATION;
      GuiGraphics.a(RenderPipelines.GUI_TEXTURED, var25, var24, var23, var22, var21, var20, var19, var18, var17);
      Matrix3x2fStack.translate((float)var1, 14.0F);
      var10015 = 3 & 4;
      boolean var10017 = true;
      Component var36 = class_3931.getPage(var10015);
      var10017 = true;
      var10017 = true;
      int var10018 = 1;
      Color var39 = Color.BLACK;
      var10018 = Color.getRGB();
      var10020 = 3 ^ 3;
      boolean var10023 = true;
      int var26 = var10020;
      int var27 = var10018;
      Color var28 = var39;
      int var29 = var10020;
      int var30 = var10020;
      Object var31 = 113;
      GuiGraphics.drawWordWrap((Font)var36, (FormattedText)var31, var30, var29, (int)var28, var27, (var26 != 0));
      Matrix3x2fStack.popMatrix();
   }

   @Override
   public int getHeight(Font var1) {
      Rusherhack$94 var2 = this;
      float var10000 = 180.0F;
      int var10001 = (int)(var2 * RusherhackImpl14());
      int var10004 = 4 ^ 5;
      return var10001 + (4 ^ 5);
   }

   public Rusherhack$94(Module_1A2A56 var1) {
      Module_1A2A56 var3 = var1;
      Rusherhack$94 var4 = this;
      var4.RusherhackImpl11 = var3;
      Module_1A2A56 var2 = var3;
      this(var1x -> lambda$new$0(var2, var1x));
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
