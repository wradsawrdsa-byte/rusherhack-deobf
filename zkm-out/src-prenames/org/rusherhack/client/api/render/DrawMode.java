package org.rusherhack.client.api.render;

import java.lang.runtime.ObjectMethods;
import net.minecraft.class_151;
import org.rusherhack.core.utils.ColorUtils;

public final class DrawMode {
   private final int ʞ;
   private final float A;
   private final int ŉ;
   private final boolean ŗ;
   private final boolean ɚ;

   public DrawMode withFill(int var1) {
      int var2 = var1;
      DrawMode var3 = this;
      int var10004 = 3 >> 1;
      return new DrawMode((3 >> 1 != 0), var2, var3.ŗ, var3.A, var3.ŉ);
   }

   public static DrawMode outline(int var0) {
      float var10000 = var0;
      int var10003 = 5 >> 2;
      return outline(var10000, 5 >> 2);
   }

   public DrawMode withOutline(float var1, int var2) {
      int var3 = var2;
      DrawMode var4 = this;
      int var10006 = 5 >> 2;
      return new DrawMode(var4.ɚ, var4.ʞ, (5 >> 2 != 0), var1, var3);
   }

   public DrawMode(boolean var1, int var2, boolean var3, float var4, int var5) {
      int var6 = var5;
      DrawMode var7 = this;
      super();
      var7.ɚ = var1;
      var7.ʞ = var2;
      var7.ŗ = var3;
      var7.A = var4;
      var7.ŉ = var6;
   }

   public DrawMode withOutline(int var1) {
      int var2 = var1;
      return withOutline(1.0F, var2);
   }

   public boolean outline() {
      return this.ŗ;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof DrawMode && java.util.Objects.equals(this.ɚ, ((DrawMode)var2).ɚ) && java.util.Objects.equals(this.ʞ, ((DrawMode)var2).ʞ) && java.util.Objects.equals(this.ŗ, ((DrawMode)var2).ŗ) && java.util.Objects.equals(this.A, ((DrawMode)var2).A) && java.util.Objects.equals(this.ŉ, ((DrawMode)var2).ŉ));
   }

   public int fillColor() {
      return this.ʞ;
   }

   public static String $(String var0) {
      String var5 = var0;
      int var10000 = 2 ^ 5;
      int var10001 = (2 ^ 5) << 4 ^ (2 ^ 3) << (2 ^ 3);
      String var9;
      String var10003 = var9 = var5;
      int var10004 = String.length();
      int var10005 = (int)(new char[var10004]);
      boolean var10007 = true;
      Object var7;
      Object var12 = var7 = var10004 - (4 ^ 5);
      char[] var3 = (char[])var10005;
      String var6 = var10003;
      int var13 = 4;
      Object var10 = var12;
      int var4 = var10001;

      while (var10 >= 0) {
         var10 = var3;
         Object var11 = var7;
         var10004 = String.charAt((int)var7);
         var7--;
         ((Object[])var11)[var9] = (char)(var10004 ^ var4);
         if (var7 < 0) {
            break;
         }

         var10004 = (int)(var7--);
         ((Object[])var10004)[var9] = (char)(String.charAt(var10004) ^ var6);
      }

      return new String(var3);
   }

   public boolean fill() {
      return this.ɚ;
   }

   public static DrawMode outline(float var0, int var1) {
      String var4 = RenderContext.Д();
      int var5 = var1;
      float var6 = var0;
      int var10002 = 3 & 4;
      boolean var10004 = true;
      int var10003 = 5 >> 3;
      boolean var10005 = true;
      int var10006 = 3 >> 1;
      return new DrawMode((var10002 != 0), var10003, (3 >> 1 != 0), var6, var5);
   }

   public int outlineColor() {
      return this.ŉ;
   }

   public float outlineWidth() {
      return this.A;
   }

   public static DrawMode fill(int var0) {
      String var3 = RenderContext.Д();
      int var10003 = 1;
      var10003 = 3 >> 2;
      int var10005 = 3 & 5;
      int var10006 = 5 >> 3;
      boolean var10008 = true;
      return new DrawMode((var10005 != 0), var0, (var10003 != 0), 0.0F, var10006);
   }

   public static DrawMode fillAndOutline(int var0, float var1) {
      float var2 = var1;
      int var3 = var0;
      boolean var10003 = true;
      return new DrawMode(true ^ true, var3, true ^ true, var2, ColorUtils.transparency(var3, 1.0F));
   }

   public static DrawMode fillAndOutline(int var0, float var1, int var2) {
      int var3 = var2;
      var2 = var0;
      boolean var10003 = true;
      return new DrawMode(true ^ true, var2, true ^ true, var1, var3);
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
