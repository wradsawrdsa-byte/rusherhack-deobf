package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_10799;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_3872;
import net.minecraft.class_5348;
import net.minecraft.class_3872.class_3931;
import org.joml.Matrix3x2fStack;
import org.rusherhack.core.setting.Setting;

public final class Ӷ extends ͼ {
   private static final Map e = new HashMap(13);

   @Override
   public float ѯ() {
      Float var10001 = (Float)Setting.getValue();
      return Float.floatValue();
   }

   @Override
   public int method_32664(class_327 var1) {
      Ӷ var2 = this;
      float var10000 = 145.0F;
      return (int)(var2 * ѯ());
   }

   @Override
   public void դ(class_332 var1, Matrix3x2fStack var2, double var3, double var5, double var7, double var9) {
      class_3931 var32 = class_3931.method_17562(ͼ.Υ());
      float var8 = ѯ();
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
      class_2960 var25 = class_3872.field_17117;
      class_332.method_25290(class_10799.field_56883, var25, var24, var23, var22, var21, var20, var19, var18, var17);
      Matrix3x2fStack.translate((float)var1, 14.0F);
      var10015 = 3 & 4;
      boolean var10017 = true;
      class_2561 var36 = class_3931.method_17563(var10015);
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
      class_332.method_51440((class_327)var36, (class_5348)var31, var30, var29, (int)var28, var27, (var26 != 0));
      Matrix3x2fStack.popMatrix();
   }

   @Override
   public int method_32661(class_327 var1) {
      Ӷ var2 = this;
      float var10000 = 180.0F;
      int var10001 = (int)(var2 * ѯ());
      int var10004 = 4 ^ 5;
      return var10001 + (4 ^ 5);
   }

   public Ӷ(ӭ var1) {
      ӭ var3 = var1;
      Ӷ var4 = this;
      var4.ҿ = var3;
      ӭ var2 = var3;
      this(var1x -> lambda$new$0(var2, var1x));
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
