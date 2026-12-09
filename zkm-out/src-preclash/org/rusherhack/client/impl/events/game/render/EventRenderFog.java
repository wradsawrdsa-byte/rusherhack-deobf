package org.rusherhack.client.impl.events.game.render;

import net.minecraft.client.renderer.fog.FogRenderer.class_4596;
import org.rusherhack.core.event.type.Event;

public final class EventRenderFog extends Event {
   private float C_025F;
   private float member_00FD;
   private float member_03E9;
   private float member_042F;
   private float ArgImpl11;
   private float C_0449;
   private float member_01CA;
   private float C_0292;
   private float C_0167;
   private float PopupWindow$3;
   private final class_4596 ResizeableWindowImpl3;

   public float getSkyEnd() {
      return this.C_0167;
   }

   public float getEnvironmentalStart() {
      return this.C_0449;
   }

   public float getRed() {
      return this.member_042F;
   }

   public float getRenderDistanceStart() {
      return this.PopupWindow$3;
   }

   public float Rusherhack$116() {
      return this.C_0449;
   }

   public void member_0267(float var1) {
      float var9 = var1;
      EventRenderFog var10 = this;
      float var8 = var9;
      var10.C_0167 = var8;
   }

   public float getGreen() {
      return this.member_03E9;
   }

   public float getAlpha() {
      return this.member_00FD;
   }

   public void member_040D(float var1) {
      float var9 = var1;
      EventRenderFog var10 = this;
      float var8 = var9;
      var10.member_00FD = var8;
   }

   public void member_01CF(float var1) {
      float var9 = var1;
      EventRenderFog var10 = this;
      float var8 = var9;
      var10.member_042F = var8;
   }

   public class_4596 u() {
      return this.ResizeableWindowImpl3;
   }

   public void TextHudElementImpl6(float var1) {
      float var9 = var1;
      EventRenderFog var10 = this;
      float var8 = var9;
      var10.member_03E9 = var8;
   }

   public void Rusherhack$152(float var1) {
      float var12 = var1;
      EventRenderFog var13 = this;
      float var8 = var12;
      var13.member_01CA = var8;
      float var9 = var12;
      var13.ArgImpl11 = var9;
      float var10 = var12;
      var13.C_0167 = var10;
      float var11 = var12;
      var13.C_025F = var11;
   }

   public void member_0136(float var1) {
      float var9 = var1;
      EventRenderFog var10 = this;
      float var8 = var9;
      var10.member_01CA = var8;
   }

   public float getRenderDistanceEnd() {
      return this.ArgImpl11;
   }

   public void member_0141(float var1) {
      float var9 = var1;
      EventRenderFog var10 = this;
      float var8 = var9;
      var10.ArgImpl11 = var8;
   }

   public float getBlue() {
      return this.C_0292;
   }

   public float member_03AE() {
      return this.member_01CA;
   }

   public void member_015B(float var1) {
      float var9 = var1;
      EventRenderFog var10 = this;
      float var8 = var9;
      var10.C_0292 = var8;
   }

   public float getEnvironmentalEnd() {
      return this.member_01CA;
   }

   public float getCloudEnd() {
      return this.C_025F;
   }

   public EventRenderFog(
      class_4596 var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11
   ) {
      float var29 = var11;
      EventRenderFog var30 = this;
      EventCancellableImpl11.C_00DC();
      super();
      var30.ResizeableWindowImpl3 = var1;
      float var19 = var2;
      var30.C_0449 = var19;
      float var20 = var3;
      var30.member_01CA = var20;
      float var21 = var4;
      var30.PopupWindow$3 = var21;
      float var22 = var5;
      var30.ArgImpl11 = var22;
      float var23 = var6;
      var30.C_0167 = var23;
      float var24 = var7;
      var30.C_025F = var24;
      float var25 = var8;
      var30.member_042F = var25;
      float var26 = var9;
      var30.member_03E9 = var26;
      float var27 = var10;
      var30.C_0292 = var27;
      float var28 = var29;
      var30.member_00FD = var28;
   }

   public void member_01E1(float var1) {
      float var9 = var1;
      EventRenderFog var10 = this;
      float var8 = var9;
      var10.PopupWindow$3 = var8;
   }

   public void ShortListHudElementImpl7(float var1) {
      float var9 = var1;
      EventRenderFog var10 = this;
      float var8 = var9;
      var10.C_025F = var8;
   }

   public void ResizeableWindowImpl2(float var1) {
      float var9 = var1;
      EventRenderFog var10 = this;
      float var8 = var9;
      var10.C_0449 = var8;
   }

   public void Module_5F6448(float var1) {
      float var10 = var1;
      EventRenderFog var11 = this;
      float var8 = var10;
      var11.C_0449 = var8;
      float var9 = var10;
      var11.PopupWindow$3 = var9;
   }
}
