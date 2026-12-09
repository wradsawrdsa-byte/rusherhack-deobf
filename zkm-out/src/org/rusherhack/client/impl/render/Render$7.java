package org.rusherhack.client.impl.render;

import java.util.List;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.BlockStateModel;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeCollection;
import net.minecraft.client.renderer.block.MovingBlockRenderState;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.IdentifierException;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.client.model.Model;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.client.renderer.entity.state.EntityRenderState.LeashState;
import net.minecraft.client.renderer.entity.state.EntityRenderState.ShadowPiece;
import net.minecraft.client.renderer.item.ItemStackRenderState.FoilType;
import net.minecraft.client.renderer.SubmitNodeCollector.CustomGeometryRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector.ParticleGroupRenderer;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer.CrumblingOverlay;
import net.minecraft.client.gui.Font.DisplayMode;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionf;

public final class Render$7 extends SubmitNodeCollection {
   private final OrderedSubmitNodeCollector Rusherhack$80;
   private final OrderedSubmitNodeCollector Module_646CB5;

   @Override
   public void submitCustomGeometry(PoseStack var1, RenderType var2, class_11660 var3) {
      String var6 = Render$21.EventCancellableImpl2();
      class_11660 var15 = var3;
      Render$7 var16 = this;
      OrderedSubmitNodeCollector var10001 = var16.Rusherhack$80;
      class_11660 var11 = var15;
      RenderType var12 = var2;
      OrderedSubmitNodeCollector.submitCustomGeometry(var1, var12, var11);
      if (var6 == null || ((Render$7)var10001).Module_646CB5 != null) {
         class_11660 var13 = var15;
         RenderType var14 = var2;
         OrderedSubmitNodeCollector.submitCustomGeometry(var1, var14, var13);
      }
   }

   public Render$7(RenderImpl8 var1, OrderedSubmitNodeCollector var2, OrderedSubmitNodeCollector var3) {
      RenderImpl8 var4 = var1;
      Render$7 var5 = this;
      var5.member_01C4 = var4;
      this(var4);
      var5.Rusherhack$80 = var2;
      var5.Module_646CB5 = var3;
   }

   @Override
   public void submitText(PoseStack var1, float var2, float var3, FormattedCharSequence var4, boolean var5, class_6415 var6, int var7, int var8, int var9, int var10) {
      String var13 = Render$21.EventCancellableImpl2();
      int var27 = var10;
      Render$7 var28 = this;
      if (var13 == null || var28.Module_646CB5 != null) {
         int var18 = var27;
         int var19 = var9;
         int var20 = var8;
         int var21 = var7;
         class_6415 var22 = var6;
         boolean var23 = var5;
         FormattedCharSequence var24 = var4;
         float var25 = var3;
         float var26 = var2;
         OrderedSubmitNodeCollector.submitText(var1, var26, var25, var24, var23, var22, var21, var20, var19, var18);
      }
   }

   @Override
   public void submitNameTag(PoseStack var1, @Nullable Vec3 var2, int var3, Component var4, boolean var5, int var6, double var7, CameraRenderState var9) {
      String var12 = Render$21.EventCancellableImpl2();
      CameraRenderState var25 = var9;
      Render$7 var26 = this;
      if (var12 == null || var26.Module_646CB5 != null) {
         CameraRenderState var17 = var25;
         double var19 = var7;
         int var20 = var6;
         boolean var21 = var5;
         Component var22 = var4;
         int var23 = var3;
         Vec3 var24 = var2;
         OrderedSubmitNodeCollector.submitNameTag(var1, var24, var23, var22, var21, var20, var19, var17);
      }
   }

   @Override
   public void submitModelPart(
      ModelPart var1,
      PoseStack var2,
      RenderType var3,
      int var4,
      int var5,
      @Nullable TextureAtlasSprite var6,
      boolean var7,
      boolean var8,
      int var9,
      @Nullable class_11792 var10,
      int var11
   ) {
      String var14 = Render$21.EventCancellableImpl2();
      int var39 = var9;
      Render$7 var40 = this;
      OrderedSubmitNodeCollector var10001 = var40.Rusherhack$80;
      int var19 = var40.member_01C4.ScaledElementBaseImpl;
      Object var20 = null;
      int var21 = var39;
      boolean var22 = var8;
      boolean var23 = var7;
      TextureAtlasSprite var24 = var6;
      int var25 = var5;
      int var26 = var4;
      RenderType var27 = var3;
      PoseStack var28 = var2;
      OrderedSubmitNodeCollector.submitModelPart(var1, var28, var27, var26, var25, var24, var23, var22, var21, (class_11792)var20, var19);
      if (var14 == null || ((Render$7)var10001).Module_646CB5 != null) {
         int var29 = var11;
         class_11792 var30 = var10;
         int var31 = var39;
         boolean var32 = var8;
         boolean var33 = var7;
         TextureAtlasSprite var34 = var6;
         int var35 = var5;
         int var36 = var4;
         RenderType var37 = var3;
         PoseStack var38 = var2;
         OrderedSubmitNodeCollector.submitModelPart(var1, var38, var37, var36, var35, var34, var33, var32, var31, var30, var29);
      }
   }

   @Override
   public void submitFlame(PoseStack var1, EntityRenderState var2, Quaternionf var3) {
      String var6 = Render$21.EventCancellableImpl2();
      Quaternionf var13 = var3;
      Render$7 var14 = this;
      if (var6 == null || var14.Module_646CB5 != null) {
         Quaternionf var11 = var13;
         EntityRenderState var12 = var2;
         OrderedSubmitNodeCollector.submitFlame(var1, var12, var11);
      }
   }

   @Override
   public void submitBlock(PoseStack var1, BlockState var2, int var3, int var4, int var5) {
      String var8 = Render$21.EventCancellableImpl2();
      int var21 = var4;
      Render$7 var22 = this;
      OrderedSubmitNodeCollector var10001 = var22.Rusherhack$80;
      int var13 = var22.member_01C4.ScaledElementBaseImpl;
      int var14 = var21;
      int var15 = var3;
      BlockState var16 = var2;
      OrderedSubmitNodeCollector.submitBlock(var1, var16, var15, var14, var13);
      if (var8 == null || ((Render$7)var10001).Module_646CB5 != null) {
         int var17 = var5;
         int var18 = var21;
         int var19 = var3;
         BlockState var20 = var2;
         OrderedSubmitNodeCollector.submitBlock(var1, var20, var19, var18, var17);
      }
   }

   @Override
   public void submitItem(PoseStack var1, ItemDisplayContext var2, int var3, int var4, int var5, int[] var6, List<BakedQuad> var7, RenderType var8, class_10445 var9) {
      String var12 = Render$21.EventCancellableImpl2();
      class_10445 var33 = var9;
      Render$7 var34 = this;
      OrderedSubmitNodeCollector var10001 = var34.Rusherhack$80;
      class_10445 var17 = var33;
      RenderType var18 = var8;
      List var19 = var7;
      int[] var20 = var6;
      int var21 = var34.member_01C4.ScaledElementBaseImpl;
      int var22 = var4;
      int var23 = var3;
      ItemDisplayContext var24 = var2;
      OrderedSubmitNodeCollector.submitItem(var1, var24, var23, var22, var21, var20, var19, var18, var17);
      if (var12 == null || ((Render$7)var10001).Module_646CB5 != null) {
         class_10445 var25 = var33;
         RenderType var26 = var8;
         List var27 = var7;
         int[] var28 = var6;
         int var29 = var5;
         int var30 = var4;
         int var31 = var3;
         ItemDisplayContext var32 = var2;
         OrderedSubmitNodeCollector.submitItem(var1, var32, var31, var30, var29, var28, var27, var26, var25);
      }
   }

   @Override
   public void submitShadow(PoseStack var1, float var2, List<class_11680> var3) {
      String var6 = Render$21.EventCancellableImpl2();
      List var13 = var3;
      Render$7 var14 = this;
      if (var6 == null || var14.Module_646CB5 != null) {
         List var11 = var13;
         float var12 = var2;
         OrderedSubmitNodeCollector.submitShadow(var1, var12, var11);
      }
   }

   @Override
   public void submitLeash(PoseStack var1, class_10018 var2) {
      String var5 = Render$21.EventCancellableImpl2();
      class_10018 var11 = var2;
      Render$7 var12 = this;
      if (var5 == null || var12.Module_646CB5 != null) {
         class_10018 var10 = var11;
         OrderedSubmitNodeCollector.submitLeash(var1, var10);
      }
   }

   @Override
   public void submitParticleGroup(class_11947 var1) {
      String var4 = Render$21.EventCancellableImpl2();
      class_11947 var5 = var1;
      Render$7 var6 = this;
      if (var4 == null || var6.Module_646CB5 != null) {
         OrderedSubmitNodeCollector.submitParticleGroup(var5);
      }
   }

   @Override
   public void submitBlockModel(PoseStack var1, RenderType var2, BlockStateModel var3, float var4, float var5, float var6, int var7, int var8, int var9) {
      String var12 = Render$21.EventCancellableImpl2();
      int var33 = var8;
      Render$7 var34 = this;
      OrderedSubmitNodeCollector var10001 = var34.Rusherhack$80;
      int var17 = var34.member_01C4.ScaledElementBaseImpl;
      int var18 = var33;
      int var19 = var7;
      float var20 = var6;
      float var21 = var5;
      float var22 = var4;
      BlockStateModel var23 = var3;
      RenderType var24 = var2;
      OrderedSubmitNodeCollector.submitBlockModel(var1, var24, var23, var22, var21, var20, var19, var18, var17);
      if (var12 == null || ((Render$7)var10001).Module_646CB5 != null) {
         int var25 = var9;
         int var26 = var33;
         int var27 = var7;
         float var28 = var6;
         float var29 = var5;
         float var30 = var4;
         BlockStateModel var31 = var3;
         RenderType var32 = var2;
         OrderedSubmitNodeCollector.submitBlockModel(var1, var32, var31, var30, var29, var28, var27, var26, var25);
      }
   }

   @Override
   public void submitMovingBlock(PoseStack var1, MovingBlockRenderState var2) {
      String var5 = Render$21.EventCancellableImpl2();
      MovingBlockRenderState var12 = var2;
      Render$7 var13 = this;
      OrderedSubmitNodeCollector var10001 = var13.Rusherhack$80;
      MovingBlockRenderState var10 = var12;
      OrderedSubmitNodeCollector.submitMovingBlock(var1, var10);
      if (var5 == null || ((Render$7)var10001).Module_646CB5 != null) {
         MovingBlockRenderState var11 = var12;
         OrderedSubmitNodeCollector.submitMovingBlock(var1, var11);
      }
   }

   @Override
   public <S> void a(
      Model<? super S> var1,
      S var2,
      PoseStack var3,
      RenderType var4,
      int var5,
      int var6,
      int var7,
      @Nullable TextureAtlasSprite var8,
      int var9,
      @Nullable class_11792 var10
   ) {
      String var13 = Render$21.EventCancellableImpl2();
      TextureAtlasSprite var36 = var8;
      Render$7 var37 = this;
      OrderedSubmitNodeCollector var10001 = var37.Rusherhack$80;
      Object var18 = null;
      int var19 = var37.member_01C4.ScaledElementBaseImpl;
      TextureAtlasSprite var20 = var36;
      int var21 = var7;
      int var22 = var6;
      int var23 = var5;
      RenderType var24 = var4;
      PoseStack var25 = var3;
      Object var26 = var2;
      OrderedSubmitNodeCollector.a(var1, var26, var25, var24, var23, var22, var21, var20, var19, (class_11792)var18);
      if (var13 == null || ((Render$7)var10001).Module_646CB5 != null) {
         class_11792 var27 = var10;
         int var28 = var9;
         TextureAtlasSprite var29 = var36;
         int var30 = var7;
         int var31 = var6;
         int var32 = var5;
         RenderType var33 = var4;
         PoseStack var34 = var3;
         Object var35 = var2;
         OrderedSubmitNodeCollector.a(var1, var35, var34, var33, var32, var31, var30, var29, var28, var27);
      }
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
