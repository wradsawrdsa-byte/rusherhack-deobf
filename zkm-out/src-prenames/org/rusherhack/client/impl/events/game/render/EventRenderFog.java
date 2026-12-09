package org.rusherhack.client.impl.events.game.render;

import net.minecraft.class_758.class_4596;
import org.rusherhack.core.event.type.Event;

public final class EventRenderFog extends Event {
   private float ɟ;
   private float ý;
   private float ϩ;
   private float Я;
   private float ѥ;
   private float щ;
   private float Ǌ;
   private float ʒ;
   private float ŧ;
   private float ʞ;
   private final class_4596 ϓ;

   public float getSkyEnd() {
      return this.ŧ;
   }

   public float getEnvironmentalStart() {
      return this.щ;
   }

   public float getRed() {
      return this.Я;
   }

   public float getRenderDistanceStart() {
      return this.ʞ;
   }

   public float ԝ() {
      return this.щ;
   }

   public void ɧ(float var1) {
      float var9 = var1;
      EventRenderFog var10 = this;
      float var8 = var9;
      var10.ŧ = var8;
   }

   public float getGreen() {
      return this.ϩ;
   }

   public float getAlpha() {
      return this.ý;
   }

   public void Ѝ(float var1) {
      float var9 = var1;
      EventRenderFog var10 = this;
      float var8 = var9;
      var10.ý = var8;
   }

   public void Ǐ(float var1) {
      float var9 = var1;
      EventRenderFog var10 = this;
      float var8 = var9;
      var10.Я = var8;
   }

   public class_4596 u() {
      return this.ϓ;
   }

   public void Ĕ(float var1) {
      float var9 = var1;
      EventRenderFog var10 = this;
      float var8 = var9;
      var10.ϩ = var8;
   }

   public void Ӎ(float var1) {
      float var12 = var1;
      EventRenderFog var13 = this;
      float var8 = var12;
      var13.Ǌ = var8;
      float var9 = var12;
      var13.ѥ = var9;
      float var10 = var12;
      var13.ŧ = var10;
      float var11 = var12;
      var13.ɟ = var11;
   }

   public void Ķ(float var1) {
      float var9 = var1;
      EventRenderFog var10 = this;
      float var8 = var9;
      var10.Ǌ = var8;
   }

   public float getRenderDistanceEnd() {
      return this.ѥ;
   }

   public void Ł(float var1) {
      float var9 = var1;
      EventRenderFog var10 = this;
      float var8 = var9;
      var10.ѥ = var8;
   }

   public float getBlue() {
      return this.ʒ;
   }

   public float ή() {
      return this.Ǌ;
   }

   public void ś(float var1) {
      float var9 = var1;
      EventRenderFog var10 = this;
      float var8 = var9;
      var10.ʒ = var8;
   }

   public float getEnvironmentalEnd() {
      return this.Ǌ;
   }

   public float getCloudEnd() {
      return this.ɟ;
   }

   public EventRenderFog(
      class_4596 var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11
   ) {
      float var29 = var11;
      EventRenderFog var30 = this;
      ɶ.Ü();
      super();
      var30.ϓ = var1;
      float var19 = var2;
      var30.щ = var19;
      float var20 = var3;
      var30.Ǌ = var20;
      float var21 = var4;
      var30.ʞ = var21;
      float var22 = var5;
      var30.ѥ = var22;
      float var23 = var6;
      var30.ŧ = var23;
      float var24 = var7;
      var30.ɟ = var24;
      float var25 = var8;
      var30.Я = var25;
      float var26 = var9;
      var30.ϩ = var26;
      float var27 = var10;
      var30.ʒ = var27;
      float var28 = var29;
      var30.ý = var28;
   }

   public void ǡ(float var1) {
      float var9 = var1;
      EventRenderFog var10 = this;
      float var8 = var9;
      var10.ʞ = var8;
   }

   public void ϒ(float var1) {
      float var9 = var1;
      EventRenderFog var10 = this;
      float var8 = var9;
      var10.ɟ = var8;
   }

   public void ԓ(float var1) {
      float var9 = var1;
      EventRenderFog var10 = this;
      float var8 = var9;
      var10.щ = var8;
   }

   public void ѭ(float var1) {
      float var10 = var1;
      EventRenderFog var11 = this;
      float var8 = var10;
      var11.щ = var8;
      float var9 = var10;
      var11.ʞ = var9;
   }
}
