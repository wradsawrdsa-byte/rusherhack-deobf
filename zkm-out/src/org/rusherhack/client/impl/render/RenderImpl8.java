package org.rusherhack.client.impl.render;

import java.util.List;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.BlockStateModel;
import net.minecraft.client.renderer.SubmitNodeStorage;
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

public final class RenderImpl8 extends SubmitNodeStorage {
   public int ScaledElementBaseImpl;
   private final SubmitNodeStorage member_021E;

   @Override
   public void submitCustomGeometry(PoseStack var1, RenderType var2, class_11660 var3) {
      String var6 = Render$21.EventCancellableImpl2();
      class_11660 var15 = var3;
      RenderImpl8 var16 = this;
      int var10002 = 5 >> 3;
      boolean var10004 = true;
      SubmitNodeCollection var10001 = var16.b(var10002);
      class_11660 var11 = var15;
      RenderType var12 = var2;
      SubmitNodeCollection.submitCustomGeometry(var1, var12, var11);
      if (var6 == null || ((RenderImpl8)var10001).member_021E != null) {
         class_11660 var13 = var15;
         RenderType var14 = var2;
         SubmitNodeStorage.submitCustomGeometry(var1, var14, var13);
      }
   }

   @Override
   public void submitBlock(PoseStack var1, BlockState var2, int var3, int var4, int var5) {
      String var8 = Render$21.EventCancellableImpl2();
      int var21 = var4;
      RenderImpl8 var22 = this;
      int var10002 = 2 & 5;
      boolean var10004 = true;
      SubmitNodeCollection var10001 = var22.b(var10002);
      int var13 = var22.ScaledElementBaseImpl;
      int var14 = var21;
      int var15 = var3;
      BlockState var16 = var2;
      SubmitNodeCollection.submitBlock(var1, var16, var15, var14, var13);
      if (var8 == null || ((RenderImpl8)var10001).member_021E != null) {
         int var17 = var5;
         int var18 = var21;
         int var19 = var3;
         BlockState var20 = var2;
         SubmitNodeStorage.submitBlock(var1, var20, var19, var18, var17);
      }
   }

   @Override
   public void submitItem(PoseStack var1, ItemDisplayContext var2, int var3, int var4, int var5, int[] var6, List<BakedQuad> var7, RenderType var8, class_10445 var9) {
      String var12 = Render$21.EventCancellableImpl2();
      class_10445 var33 = var9;
      RenderImpl8 var34 = this;
      int var10002 = 3 >> 2;
      boolean var10004 = true;
      SubmitNodeCollection var10001 = var34.b(var10002);
      class_10445 var17 = var33;
      RenderType var18 = var8;
      List var19 = var7;
      int[] var20 = var6;
      int var21 = var34.ScaledElementBaseImpl;
      int var22 = var4;
      int var23 = var3;
      ItemDisplayContext var24 = var2;
      SubmitNodeCollection.submitItem(var1, var24, var23, var22, var21, var20, var19, var18, var17);
      if (var12 == null || ((RenderImpl8)var10001).member_021E != null) {
         class_10445 var25 = var33;
         RenderType var26 = var8;
         List var27 = var7;
         int[] var28 = var6;
         int var29 = var5;
         int var30 = var4;
         int var31 = var3;
         ItemDisplayContext var32 = var2;
         SubmitNodeStorage.submitItem(var1, var32, var31, var30, var29, var28, var27, var26, var25);
      }
   }

   @Override
   public SubmitNodeCollection b(int var1) {
      int var2 = var1;
      RenderImpl8 var3 = this;
      Render$7 var10001 = new Render$7();
      SubmitNodeCollection var10003 = var3.b(var2);
      SubmitNodeStorage var10004;
      SubmitNodeCollection var10005;
      if (var3.member_021E != null) {
         var10004 = var3.member_021E;
         var10005 = SubmitNodeStorage.b(var2);
      } else {
         var10004 = null;
      }

      this(var10003, var10004, var10005);
      return var10001;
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
      RenderImpl8 var40 = this;
      int var10002 = 2 & 5;
      boolean var10004 = true;
      SubmitNodeCollection var10001 = var40.b(var10002);
      int var19 = var40.ScaledElementBaseImpl;
      Object var20 = null;
      int var21 = var39;
      boolean var22 = var8;
      boolean var23 = var7;
      TextureAtlasSprite var24 = var6;
      int var25 = var5;
      int var26 = var4;
      RenderType var27 = var3;
      PoseStack var28 = var2;
      SubmitNodeCollection.submitModelPart(var1, var28, var27, var26, var25, var24, var23, var22, var21, (class_11792)var20, var19);
      if (var14 == null || ((RenderImpl8)var10001).member_021E != null) {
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
         SubmitNodeStorage.submitModelPart(var1, var38, var37, var36, var35, var34, var33, var32, var31, var30, var29);
      }
   }

   public void member_04D4(int var1) {
      int var9 = var1;
      RenderImpl8 var10 = this;
      int var8 = var9;
      var10.ScaledElementBaseImpl = var8;
   }

   @Override
   public OrderedSubmitNodeCollector order(int var1) {
      int var2 = var1;
      return b(var2);
   }

   @Override
   public void submitFlame(PoseStack var1, EntityRenderState var2, Quaternionf var3) {
      String var6 = Render$21.EventCancellableImpl2();
      Quaternionf var13 = var3;
      RenderImpl8 var14 = this;
      if (var6 == null || var14.member_021E != null) {
         Quaternionf var11 = var13;
         EntityRenderState var12 = var2;
         SubmitNodeStorage.submitFlame(var1, var12, var11);
      }
   }

   @Override
   public void submitParticleGroup(class_11947 var1) {
      String var4 = Render$21.EventCancellableImpl2();
      class_11947 var5 = var1;
      RenderImpl8 var6 = this;
      if (var4 == null || var6.member_021E != null) {
         SubmitNodeStorage.submitParticleGroup(var5);
      }
   }

   @Override
   public void submitText(PoseStack var1, float var2, float var3, FormattedCharSequence var4, boolean var5, class_6415 var6, int var7, int var8, int var9, int var10) {
      String var13 = Render$21.EventCancellableImpl2();
      int var27 = var10;
      RenderImpl8 var28 = this;
      if (var13 == null || var28.member_021E != null) {
         int var18 = var27;
         int var19 = var9;
         int var20 = var8;
         int var21 = var7;
         class_6415 var22 = var6;
         boolean var23 = var5;
         FormattedCharSequence var24 = var4;
         float var25 = var3;
         float var26 = var2;
         SubmitNodeStorage.submitText(var1, var26, var25, var24, var23, var22, var21, var20, var19, var18);
      }
   }

   @Override
   public void submitNameTag(PoseStack var1, @Nullable Vec3 var2, int var3, Component var4, boolean var5, int var6, double var7, CameraRenderState var9) {
      String var12 = Render$21.EventCancellableImpl2();
      CameraRenderState var25 = var9;
      RenderImpl8 var26 = this;
      if (var12 == null || var26.member_021E != null) {
         CameraRenderState var17 = var25;
         double var19 = var7;
         int var20 = var6;
         boolean var21 = var5;
         Component var22 = var4;
         int var23 = var3;
         Vec3 var24 = var2;
         SubmitNodeStorage.submitNameTag(var1, var24, var23, var22, var21, var20, var19, var17);
      }
   }

   @Override
   public void clear() {
      String var3 = Render$21.EventCancellableImpl2();
      RenderImpl8 var10000 = this;
      if (var3 != null) {
         if (this.member_021E != null) {
            SubmitNodeStorage.clear();
         }

         var10000 = this;
      }

      var10000.clear();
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
      RenderImpl8 var37 = this;
      int var10002 = 5 >> 3;
      boolean var10004 = true;
      SubmitNodeCollection var10001 = var37.b(var10002);
      Object var18 = null;
      int var19 = var37.ScaledElementBaseImpl;
      TextureAtlasSprite var20 = var36;
      int var21 = var7;
      int var22 = var6;
      int var23 = var5;
      RenderType var24 = var4;
      PoseStack var25 = var3;
      Object var26 = var2;
      SubmitNodeCollection.a(var1, var26, var25, var24, var23, var22, var21, var20, var19, (class_11792)var18);
      if (var13 == null || ((RenderImpl8)var10001).member_021E != null) {
         class_11792 var27 = var10;
         int var28 = var9;
         TextureAtlasSprite var29 = var36;
         int var30 = var7;
         int var31 = var6;
         int var32 = var5;
         RenderType var33 = var4;
         PoseStack var34 = var3;
         Object var35 = var2;
         SubmitNodeStorage.a(var1, var35, var34, var33, var32, var31, var30, var29, var28, var27);
      }
   }

   @Override
   public void submitMovingBlock(PoseStack var1, MovingBlockRenderState var2) {
      String var5 = Render$21.EventCancellableImpl2();
      MovingBlockRenderState var12 = var2;
      RenderImpl8 var13 = this;
      int var10002 = 3 & 4;
      boolean var10004 = true;
      SubmitNodeCollection var10001 = var13.b(var10002);
      MovingBlockRenderState var10 = var12;
      SubmitNodeCollection.submitMovingBlock(var1, var10);
      if (var5 == null || ((RenderImpl8)var10001).member_021E != null) {
         MovingBlockRenderState var11 = var12;
         SubmitNodeStorage.submitMovingBlock(var1, var11);
      }
   }

   @Override
   public void submitLeash(PoseStack var1, class_10018 var2) {
      String var5 = Render$21.EventCancellableImpl2();
      class_10018 var11 = var2;
      RenderImpl8 var12 = this;
      if (var5 == null || var12.member_021E != null) {
         class_10018 var10 = var11;
         SubmitNodeStorage.submitLeash(var1, var10);
      }
   }

   @Override
   public void submitShadow(PoseStack var1, float var2, List<class_11680> var3) {
      String var6 = Render$21.EventCancellableImpl2();
      List var13 = var3;
      RenderImpl8 var14 = this;
      if (var6 == null || var14.member_021E != null) {
         List var11 = var13;
         float var12 = var2;
         SubmitNodeStorage.submitShadow(var1, var12, var11);
      }
   }

   @Override
   public void submitBlockModel(PoseStack var1, RenderType var2, BlockStateModel var3, float var4, float var5, float var6, int var7, int var8, int var9) {
      String var12 = Render$21.EventCancellableImpl2();
      int var33 = var8;
      RenderImpl8 var34 = this;
      int var10002 = 3 ^ 3;
      boolean var10004 = true;
      SubmitNodeCollection var10001 = var34.b(var10002);
      int var17 = var34.ScaledElementBaseImpl;
      int var18 = var33;
      int var19 = var7;
      float var20 = var6;
      float var21 = var5;
      float var22 = var4;
      BlockStateModel var23 = var3;
      RenderType var24 = var2;
      SubmitNodeCollection.submitBlockModel(var1, var24, var23, var22, var21, var20, var19, var18, var17);
      if (var12 == null || ((RenderImpl8)var10001).member_021E != null) {
         int var25 = var9;
         int var26 = var33;
         int var27 = var7;
         float var28 = var6;
         float var29 = var5;
         float var30 = var4;
         BlockStateModel var31 = var3;
         RenderType var32 = var2;
         SubmitNodeStorage.submitBlockModel(var1, var32, var31, var30, var29, var28, var27, var26, var25);
      }
   }

   public RenderImpl8(SubmitNodeStorage var1) {
      SubmitNodeStorage var9 = var1;
      var1 = this;
      int var10003 = 3 & 4;
      super();
      boolean var10005 = true;
      int var8 = var10003;
      var1.ScaledElementBaseImpl = var8;
      var1.member_021E = var9;
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
