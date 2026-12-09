package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.lang.runtime.ObjectMethods;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;

public final class Render$24 implements GuiElementRenderState {
   private final ScreenRectangle field_01A1;
   private final RenderPipeline EventCancellableImpl14;
   private final ScreenRectangle Module_53B461;
   private final TextureSetup member_0266;
   private final int RusherhackImpl53;
   private final List<Render$3> member_0392;
   private final Matrix3x2f member_01CF;
   private final int TextHudElementImpl13;

   public int member_022B() {
      return this.TextHudElementImpl13;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Render$24 && java.util.Objects.equals(this.EventCancellableImpl14, ((Render$24)var2).EventCancellableImpl14) && java.util.Objects.equals(this.member_0266, ((Render$24)var2).member_0266) && java.util.Objects.equals(this.field_01A1, ((Render$24)var2).field_01A1) && java.util.Objects.equals(this.Module_53B461, ((Render$24)var2).Module_53B461) && java.util.Objects.equals(this.member_01CF, ((Render$24)var2).member_01CF) && java.util.Objects.equals(this.TextHudElementImpl13, ((Render$24)var2).TextHudElementImpl13) && java.util.Objects.equals(this.RusherhackImpl53, ((Render$24)var2).RusherhackImpl53) && java.util.Objects.equals(this.member_0392, ((Render$24)var2).member_0392));
   }

   @Override
   public ScreenRectangle bounds() {
      return this.Module_53B461;
   }

   @Override
   public ScreenRectangle scissorArea() {
      return this.field_01A1;
   }

   public Render$24(RenderPipeline var1, TextureSetup var2, ScreenRectangle var3, ScreenRectangle var4, Matrix3x2f var5, int var6, int var7, List<Render$3> var8) {
      List var9 = var8;
      Render$24 var10 = this;
      super();
      var10.EventCancellableImpl14 = var1;
      var10.member_0266 = var2;
      var10.field_01A1 = var3;
      var10.Module_53B461 = var4;
      var10.member_01CF = var5;
      var10.TextHudElementImpl13 = var6;
      var10.RusherhackImpl53 = var7;
      var10.member_0392 = var9;
   }

   @Override
   public void buildVertices(VertexConsumer var1) {
      Render$24 var4 = this;
      Iterator var6 = List.iterator();

      while (Iterator.hasNext()) {
         Render$3 var5 = (Render$3)Iterator.next();
         Render$29 var26 = Render$3.PopupWindow$5();
         Render$3.member_03E0();
         float var7 = (float)(var26 + Render$29.member_0110());
         Render$3.member_0206();
         float var8 = (float)(var26 + Render$29.member_03DB());
         double var10008 = var7;
         float var9 = (float)(var26 + Render$29.member_01D9());
         double var10009 = var8;
         float var10 = (float)(var26 + Render$29.member_00C5());
         float var11 = (Render$29.Module_7BB173() + 0.5F) / var4.TextHudElementImpl13;
         float var12 = (Render$29.member_04F4() + 0.5F) / var4.RusherhackImpl53;
         Render$29.Module_7BB173();
         float var13 = (var26 + Render$29.ArgImpl11() - 0.5F) / var4.TextHudElementImpl13;
         Render$29.member_04F4();
         float var27 = (var26 + Render$29.ConfigManagerImpl() - 0.5F) / var4.RusherhackImpl53;
         float var18 = var8;
         float var19 = var7;
         VertexConsumer.addVertexWith2DPose((Matrix3x2fc)var4.member_01CF, var19, var18);
         VertexConsumer.setUv(var11, var12);
         VertexConsumer.a(Render$3.EventCancellableImpl16());
         float var20 = var10;
         float var21 = var7;
         VertexConsumer.addVertexWith2DPose((Matrix3x2fc)var4.member_01CF, var21, var20);
         VertexConsumer.setUv(var11, var27);
         VertexConsumer.a(Render$3.EventCancellableImpl16());
         float var22 = var10;
         float var23 = var9;
         VertexConsumer.addVertexWith2DPose((Matrix3x2fc)var4.member_01CF, var23, var22);
         VertexConsumer.setUv(var13, var27);
         VertexConsumer.a(Render$3.EventCancellableImpl16());
         float var24 = var8;
         float var25 = var9;
         VertexConsumer.addVertexWith2DPose((Matrix3x2fc)var4.member_01CF, var25, var24);
         VertexConsumer.setUv(var13, var12);
         VertexConsumer.a(Render$3.EventCancellableImpl16());
      }
   }

   public Matrix3x2f Rusherhack$70() {
      return this.member_01CF;
   }

   public int method_0291() {
      return this.RusherhackImpl53;
   }

   @Override
   public RenderPipeline pipeline() {
      return this.EventCancellableImpl14;
   }

   @Override
   public TextureSetup textureSetup() {
      return this.member_0266;
   }

   public List<Render$3> RenderImpl2() {
      return this.member_0392;
   }
}
