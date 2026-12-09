package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.lang.runtime.ObjectMethods;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_11231;
import net.minecraft.class_11244;
import net.minecraft.class_151;
import net.minecraft.class_4588;
import net.minecraft.class_8030;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;

public final class Γ implements class_11244 {
   private final class_8030 ǰ;
   private final class_11231 ω;
   private final float ê;
   private final float ɭ;
   private final class_8030 Ƌ;
   private final int ɋ;
   private final RenderPipeline Ƙ;
   private final float č;
   private final ǿ Ͱ;
   private final float ȵ;
   private final boolean ɩ;
   private final int ʁ;
   private final int Ŀ;
   private final Matrix3x2f Ϸ;
   private final int Տ;

   public ǿ Ľ() {
      return this.Ͱ;
   }

   @Override
   public class_8030 comp_4069() {
      return this.ǰ;
   }

   public Γ(
      RenderPipeline var1,
      class_11231 var2,
      class_8030 var3,
      class_8030 var4,
      Matrix3x2f var5,
      ǿ var6,
      float var7,
      float var8,
      int var9,
      boolean var10,
      float var11,
      float var12,
      int var13,
      int var14,
      int var15
   ) {
      int var16 = var15;
      Γ var17 = this;
      super();
      var17.Ƙ = var1;
      var17.ω = var2;
      var17.ǰ = var3;
      var17.Ƌ = var4;
      var17.Ϸ = var5;
      var17.Ͱ = var6;
      var17.ȵ = var7;
      var17.ɭ = var8;
      var17.Տ = var9;
      var17.ɩ = var10;
      var17.ê = var11;
      var17.č = var12;
      var17.Ŀ = var13;
      var17.ɋ = var14;
      var17.ʁ = var16;
   }

   public Matrix3x2f ƙ() {
      return this.Ϸ;
   }

   public int ԛ() {
      return this.ɋ;
   }

   public float ʩ() {
      return this.ɭ;
   }

   public float ϓ() {
      return this.ê;
   }

   public boolean փ() {
      return this.ɩ;
   }

   @Override
   public class_8030 comp_4274() {
      return this.Ƌ;
   }

   public float Ӭ() {
      return this.ȵ;
   }

   @Override
   public void method_70917(class_4588 var1) {
      String[] var4 = Ț.ѭ();
      class_4588 var15 = var1;
      Γ var16 = this;
      if (var4 != null && var16.ɩ) {
         float var10002 = var16.ȵ + var16.ê;
         float var10003 = var16.ɭ + var16.č;
         int var9 = var16.Ŀ;
         float var10 = var10003;
         float var11 = var10002;
         Ȃ(var15, var11, var10, var9);
      }

      int var12 = var16.Տ;
      float var13 = var16.ɭ;
      float var14 = var16.ȵ;
      Ȃ(var15, var14, var13, var12);
   }

   public int Ɨ() {
      return this.ʁ;
   }

   public int Τ() {
      return this.Ŀ;
   }

   public float ӡ() {
      return this.č;
   }

   public int œ() {
      return this.Տ;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Γ && java.util.Objects.equals(this.Ƙ, ((Γ)var2).Ƙ) && java.util.Objects.equals(this.ω, ((Γ)var2).ω) && java.util.Objects.equals(this.ǰ, ((Γ)var2).ǰ) && java.util.Objects.equals(this.Ƌ, ((Γ)var2).Ƌ) && java.util.Objects.equals(this.Ϸ, ((Γ)var2).Ϸ) && java.util.Objects.equals(this.Ͱ, ((Γ)var2).Ͱ) && java.util.Objects.equals(this.ȵ, ((Γ)var2).ȵ) && java.util.Objects.equals(this.ɭ, ((Γ)var2).ɭ) && java.util.Objects.equals(this.Տ, ((Γ)var2).Տ) && java.util.Objects.equals(this.ɩ, ((Γ)var2).ɩ) && java.util.Objects.equals(this.ê, ((Γ)var2).ê) && java.util.Objects.equals(this.č, ((Γ)var2).č) && java.util.Objects.equals(this.Ŀ, ((Γ)var2).Ŀ) && java.util.Objects.equals(this.ɋ, ((Γ)var2).ɋ) && java.util.Objects.equals(this.ʁ, ((Γ)var2).ʁ));
   }

   @Override
   public class_11231 comp_4056() {
      return this.ω;
   }

   @Override
   public RenderPipeline comp_4055() {
      return this.Ƙ;
   }

   private void Ȃ(class_4588 var1, float var2, float var3, int var4) {
      Γ var9 = this;
      ǿ.é();
      Iterator var7 = List.iterator();

      while (Iterator.hasNext()) {
         Ҁ var8 = (Ҁ)Iterator.next();
         ȿ var28 = Ҁ.У();
         double var10005 = var2;
         double var10006 = var8 + Ҁ.ʄ();
         float var30 = (float)(var28 + ȿ.Đ());
         double var10007 = var3;
         float var10 = (float)(var28 + ȿ.ϛ());
         double var10008 = var30;
         float var11 = (float)(var28 + ȿ.Ǚ());
         double var10009 = var10;
         float var12 = (float)(var28 + ȿ.Å());
         float var13 = (ȿ.ԥ() + 0.5F) / var9.ɋ;
         float var14 = (ȿ.Ӵ() + 0.5F) / var9.ʁ;
         ȿ.ԥ();
         float var15 = (var28 + ȿ.ѥ() - 0.5F) / var9.ɋ;
         ȿ.Ӵ();
         float var29 = (var28 + ȿ.û() - 0.5F) / var9.ʁ;
         float var20 = var10;
         float var21 = var30;
         class_4588.method_70815((Matrix3x2fc)var9.Ϸ, var21, var20);
         class_4588.method_22913(var13, var14);
         class_4588.method_39415(var4);
         float var22 = var12;
         float var23 = var30;
         class_4588.method_70815((Matrix3x2fc)var9.Ϸ, var23, var22);
         class_4588.method_22913(var13, var29);
         class_4588.method_39415(var4);
         float var24 = var12;
         float var25 = var11;
         class_4588.method_70815((Matrix3x2fc)var9.Ϸ, var25, var24);
         class_4588.method_22913(var15, var29);
         class_4588.method_39415(var4);
         float var26 = var10;
         float var27 = var11;
         class_4588.method_70815((Matrix3x2fc)var9.Ϸ, var27, var26);
         class_4588.method_22913(var15, var14);
         class_4588.method_39415(var4);
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
