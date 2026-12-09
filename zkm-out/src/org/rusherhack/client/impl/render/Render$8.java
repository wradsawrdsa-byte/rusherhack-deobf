package org.rusherhack.client.impl.render;

import java.util.List;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.BlockStateModel;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;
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

public final class Render$8 implements OrderedSubmitNodeCollector {
   private final OrderedSubmitNodeCollector ModuleCommand$6;

   @Override
   public void submitBlockModel(PoseStack var1, RenderType var2, BlockStateModel var3, float var4, float var5, float var6, int var7, int var8, int var9) {
      int var24 = var9;
      int var16 = var24;
      int var17 = var8;
      int var18 = var7;
      float var19 = var6;
      float var20 = var5;
      float var21 = var4;
      BlockStateModel var22 = var3;
      RenderType var23 = var2;
      OrderedSubmitNodeCollector.submitBlockModel(var1, var23, var22, var21, var20, var19, var18, var17, var16);
   }

   @Override
   public void submitLeash(PoseStack var1, class_10018 var2) {
      class_10018 var10 = var2;
      class_10018 var9 = var10;
      OrderedSubmitNodeCollector.submitLeash(var1, var9);
   }

   @Override
   public void submitBlock(PoseStack var1, BlockState var2, int var3, int var4, int var5) {
      int var16 = var5;
      int var12 = var16;
      int var13 = var4;
      int var14 = var3;
      BlockState var15 = var2;
      OrderedSubmitNodeCollector.submitBlock(var1, var15, var14, var13, var12);
   }

   @Override
   public void submitFlame(PoseStack var1, EntityRenderState var2, Quaternionf var3) {
      Quaternionf var12 = var3;
      Quaternionf var10 = var12;
      EntityRenderState var11 = var2;
      OrderedSubmitNodeCollector.submitFlame(var1, var11, var10);
   }

   @Override
   public void submitParticleGroup(class_11947 var1) {
      class_11947 var2 = var1;
      OrderedSubmitNodeCollector.submitParticleGroup(var2);
   }

   @Override
   public void submitCustomGeometry(PoseStack var1, RenderType var2, class_11660 var3) {
      Object var10002;
      Object var10003;
      class_11660 var10004;
      label17: {
         String var6 = Render$21.EventCancellableImpl2();
         class_11660 var13 = var3;
         Render$8 var14 = this;
         var10002 = var14.DataOutputImpl;
         if (var6 != null) {
            if (!var14.DataOutputImpl.member_0409) {
               var10002 = var2;
               var10003 = var13;
               break label17;
            }

            var10002 = var14.DataOutputImpl;
         }

         var10003 = RenderImpl6.member_01B8(var2);
         var10004 = var13;
      }

      class_11660 var11 = var10004;
      Object var12 = var10003;
      OrderedSubmitNodeCollector.submitCustomGeometry((PoseStack)var10002, (RenderType)var12, var11);
   }

   @Override
   public void submitNameTag(PoseStack var1, @Nullable Vec3 var2, int var3, Component var4, boolean var5, int var6, double var7, CameraRenderState var9) {
      CameraRenderState var24 = var9;
      CameraRenderState var16 = var24;
      double var18 = var7;
      int var19 = var6;
      boolean var20 = var5;
      Component var21 = var4;
      int var22 = var3;
      Vec3 var23 = var2;
      OrderedSubmitNodeCollector.submitNameTag(var1, var23, var22, var21, var20, var19, var18, var16);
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
      class_11792 var27 = var10;
      Render$8 var28 = this;
      class_11792 var17 = var27;
      int var18 = var9;
      TextureAtlasSprite var19 = var8;
      int var20 = var7;
      int var21 = var6;
      int var22 = var5;
      RenderType var23 = var4;
      PoseStack var24 = var3;
      Object var25 = var2;
      Model var26 = var1;
      RenderImpl6.Module_228DA0(var28.ModuleCommand$6, var26, var25, var24, var23, var22, var21, var20, var19, var18, var17);
   }

   @Override
   public void submitText(PoseStack var1, float var2, float var3, FormattedCharSequence var4, boolean var5, class_6415 var6, int var7, int var8, int var9, int var10) {
      int var26 = var10;
      int var17 = var26;
      int var18 = var9;
      int var19 = var8;
      int var20 = var7;
      class_6415 var21 = var6;
      boolean var22 = var5;
      FormattedCharSequence var23 = var4;
      float var24 = var3;
      float var25 = var2;
      OrderedSubmitNodeCollector.submitText(var1, var25, var24, var23, var22, var21, var20, var19, var18, var17);
   }

   @Override
   public void submitShadow(PoseStack var1, float var2, List<class_11680> var3) {
      List var12 = var3;
      List var10 = var12;
      float var11 = var2;
      OrderedSubmitNodeCollector.submitShadow(var1, var11, var10);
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
      int var29 = var11;
      Render$8 var30 = this;
      int var18 = var29;
      class_11792 var19 = var10;
      int var20 = var9;
      boolean var21 = var8;
      boolean var22 = var7;
      TextureAtlasSprite var23 = var6;
      int var24 = var5;
      int var25 = var4;
      RenderType var26 = var3;
      PoseStack var27 = var2;
      ModelPart var28 = var1;
      RenderImpl6.C_01F9(var30.ModuleCommand$6, var28, var27, var26, var25, var24, var23, var22, var21, var20, var19, var18);
   }

   @Override
   public void submitItem(PoseStack var1, ItemDisplayContext var2, int var3, int var4, int var5, int[] var6, List<BakedQuad> var7, RenderType var8, class_10445 var9) {
      class_10445 var25 = var9;
      Render$8 var26 = this;
      class_10445 var16 = var25;
      RenderType var17 = var8;
      List var18 = var7;
      int[] var19 = var6;
      int var20 = var5;
      int var21 = var4;
      int var22 = var3;
      ItemDisplayContext var23 = var2;
      PoseStack var24 = var1;
      RenderImpl6.member_04B4(var26.ModuleCommand$6, var24, var23, var22, var21, var20, var19, var18, var17, var16);
   }

   public Render$8(RenderImpl6 var1, OrderedSubmitNodeCollector var2) {
      OrderedSubmitNodeCollector var3 = var2;
      var2 = this;
      var2.DataOutputImpl = var1;
      super();
      var2.ModuleCommand$6 = var3;
   }

   @Override
   public void submitMovingBlock(PoseStack var1, MovingBlockRenderState var2) {
      MovingBlockRenderState var10 = var2;
      MovingBlockRenderState var9 = var10;
      OrderedSubmitNodeCollector.submitMovingBlock(var1, var9);
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
