package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.lang.runtime.ObjectMethods;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import net.minecraft.IdentifierException;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;

public final class Render$9 implements GuiElementRenderState {
   private final ScreenRectangle Module_03EAC8;
   private final TextureSetup member_03C9;
   private final float ColorSetting$7;
   private final float RenderImpl7;
   private final ScreenRectangle member_018B;
   private final int member_024B;
   private final RenderPipeline member_0198;
   private final float member_010D;
   private final Render$4 field_0370;
   private final float NumberSetting$2;
   private final boolean field_0269;
   private final int FeatureManagerImpl;
   private final int member_013F;
   private final Matrix3x2f member_03F7;
   private final int member_054F;

   public Render$4 member_013D() {
      return this.field_0370;
   }

   @Override
   public ScreenRectangle scissorArea() {
      return this.Module_03EAC8;
   }

   public Render$9(
      RenderPipeline var1,
      TextureSetup var2,
      ScreenRectangle var3,
      ScreenRectangle var4,
      Matrix3x2f var5,
      Render$4 var6,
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
      Render$9 var17 = this;
      super();
      var17.member_0198 = var1;
      var17.member_03C9 = var2;
      var17.Module_03EAC8 = var3;
      var17.member_018B = var4;
      var17.member_03F7 = var5;
      var17.field_0370 = var6;
      var17.NumberSetting$2 = var7;
      var17.RenderImpl7 = var8;
      var17.member_054F = var9;
      var17.field_0269 = var10;
      var17.ColorSetting$7 = var11;
      var17.member_010D = var12;
      var17.member_013F = var13;
      var17.member_024B = var14;
      var17.FeatureManagerImpl = var16;
   }

   public Matrix3x2f Render$5() {
      return this.member_03F7;
   }

   public int Rusherhack$119() {
      return this.member_024B;
   }

   public float ModuleCommand$6() {
      return this.RenderImpl7;
   }

   public float ResizeableWindowImpl3() {
      return this.ColorSetting$7;
   }

   public boolean Module_F4BD25() {
      return this.field_0269;
   }

   @Override
   public ScreenRectangle bounds() {
      return this.member_018B;
   }

   public float member_04EC() {
      return this.NumberSetting$2;
   }

   @Override
   public void buildVertices(VertexConsumer var1) {
      String[] var4 = C_021A.Module_5F6448();
      VertexConsumer var15 = var1;
      Render$9 var16 = this;
      if (var4 != null && var16.field_0269) {
         float var10002 = var16.NumberSetting$2 + var16.ColorSetting$7;
         float var10003 = var16.RenderImpl7 + var16.member_010D;
         int var9 = var16.member_013F;
         float var10 = var10003;
         float var11 = var10002;
         member_0202(var15, var11, var10, var9);
      }

      int var12 = var16.member_054F;
      float var13 = var16.RenderImpl7;
      float var14 = var16.NumberSetting$2;
      member_0202(var15, var14, var13, var12);
   }

   public int method_0197() {
      return this.FeatureManagerImpl;
   }

   public int member_03A4() {
      return this.member_013F;
   }

   public float Module_A8B988() {
      return this.member_010D;
   }

   public int Module_228DA0() {
      return this.member_054F;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Render$9 && java.util.Objects.equals(this.member_0198, ((Render$9)var2).member_0198) && java.util.Objects.equals(this.member_03C9, ((Render$9)var2).member_03C9) && java.util.Objects.equals(this.Module_03EAC8, ((Render$9)var2).Module_03EAC8) && java.util.Objects.equals(this.member_018B, ((Render$9)var2).member_018B) && java.util.Objects.equals(this.member_03F7, ((Render$9)var2).member_03F7) && java.util.Objects.equals(this.field_0370, ((Render$9)var2).field_0370) && java.util.Objects.equals(this.NumberSetting$2, ((Render$9)var2).NumberSetting$2) && java.util.Objects.equals(this.RenderImpl7, ((Render$9)var2).RenderImpl7) && java.util.Objects.equals(this.member_054F, ((Render$9)var2).member_054F) && java.util.Objects.equals(this.field_0269, ((Render$9)var2).field_0269) && java.util.Objects.equals(this.ColorSetting$7, ((Render$9)var2).ColorSetting$7) && java.util.Objects.equals(this.member_010D, ((Render$9)var2).member_010D) && java.util.Objects.equals(this.member_013F, ((Render$9)var2).member_013F) && java.util.Objects.equals(this.member_024B, ((Render$9)var2).member_024B) && java.util.Objects.equals(this.FeatureManagerImpl, ((Render$9)var2).FeatureManagerImpl));
   }

   @Override
   public TextureSetup textureSetup() {
      return this.member_03C9;
   }

   @Override
   public RenderPipeline pipeline() {
      return this.member_0198;
   }

   private void member_0202(VertexConsumer var1, float var2, float var3, int var4) {
      Render$9 var9 = this;
      Render$4.Rusherhack$129();
      Iterator var7 = List.iterator();

      while (Iterator.hasNext()) {
         Render$18 var8 = (Render$18)Iterator.next();
         Render$29 var28 = Render$18.member_0423();
         double var10005 = var2;
         double var10006 = var8 + Render$18.member_0284();
         float var30 = (float)(var28 + Render$29.member_0110());
         double var10007 = var3;
         float var10 = (float)(var28 + Render$29.member_03DB());
         double var10008 = var30;
         float var11 = (float)(var28 + Render$29.member_01D9());
         double var10009 = var10;
         float var12 = (float)(var28 + Render$29.member_00C5());
         float var13 = (Render$29.Module_7BB173() + 0.5F) / var9.member_024B;
         float var14 = (Render$29.member_04F4() + 0.5F) / var9.FeatureManagerImpl;
         Render$29.Module_7BB173();
         float var15 = (var28 + Render$29.ArgImpl11() - 0.5F) / var9.member_024B;
         Render$29.member_04F4();
         float var29 = (var28 + Render$29.ConfigManagerImpl() - 0.5F) / var9.FeatureManagerImpl;
         float var20 = var10;
         float var21 = var30;
         VertexConsumer.addVertexWith2DPose((Matrix3x2fc)var9.member_03F7, var21, var20);
         VertexConsumer.setUv(var13, var14);
         VertexConsumer.a(var4);
         float var22 = var12;
         float var23 = var30;
         VertexConsumer.addVertexWith2DPose((Matrix3x2fc)var9.member_03F7, var23, var22);
         VertexConsumer.setUv(var13, var29);
         VertexConsumer.a(var4);
         float var24 = var12;
         float var25 = var11;
         VertexConsumer.addVertexWith2DPose((Matrix3x2fc)var9.member_03F7, var25, var24);
         VertexConsumer.setUv(var15, var29);
         VertexConsumer.a(var4);
         float var26 = var10;
         float var27 = var11;
         VertexConsumer.addVertexWith2DPose((Matrix3x2fc)var9.member_03F7, var27, var26);
         VertexConsumer.setUv(var15, var14);
         VertexConsumer.a(var4);
      }
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
