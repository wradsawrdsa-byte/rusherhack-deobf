package org.rusherhack.client.impl.render;

import java.io.PrintStream;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Stream;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.BlockStateModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;
import net.minecraft.client.renderer.block.MovingBlockRenderState;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.TextureTransform;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.resources.Identifier;
import net.minecraft.client.model.Model;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState.LeashState;
import net.minecraft.client.renderer.entity.state.EntityRenderState.ShadowPiece;
import net.minecraft.client.renderer.item.ItemStackRenderState.FoilType;
import net.minecraft.client.renderer.SubmitNodeCollector.CustomGeometryRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector.ParticleGroupRenderer;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer.CrumblingOverlay;
import net.minecraft.client.renderer.rendertype.RenderSetup.RenderSetupBuilder;
import net.minecraft.client.renderer.rendertype.RenderSetup.TextureBinding;
import net.minecraft.client.gui.Font.DisplayMode;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionf;
import org.rusherhack.client.api.accessors.render.IMixinRenderType;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public final class RenderImpl6 implements SubmitNodeCollector {
   private final boolean TextHudElementImpl6;
   private static final RenderType z;
   private final int Module_CC6D98;
   private final Map<RenderType, RenderType> member_024E;
   public final boolean member_0409;
   private final SubmitNodeCollector EventImpl10;

   static {
      ItemUtils.$("\u0000C\u0001^\u0017D\u001aW\u0011]-U\u001aW\u001fE-S\u001cB\u001bB\u000bi\u0015Z\u001bX\u0006");
      RenderSetup.builder(PipelineManager.ColorSetting$7);
      String var10002 = DispatchException.$("\u0015\u000b+\u001a*\u000f4Z");
      Identifier var15 = ItemRenderer.ENCHANTED_GLINT_ITEM;
      class_12248.a(var10002, var15);
      class_12248 var10003 = class_12248.setTextureTransform(TextureTransform.ENTITY_GLINT_TEXTURING);
      RenderSetup var16 = class_12248.createRenderSetup();
      z = RenderType.create((String)var10003, var16);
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
      int var30 = var11;
      RenderImpl6 var31 = this;
      RenderImpl6 var32 = var31;
      if (var14 != null) {
         if (var31.EventImpl10 == null) {
            return;
         }

         var32 = var31;
      }

      int var19 = var30;
      class_11792 var20 = var10;
      int var21 = var9;
      boolean var22 = var8;
      boolean var23 = var7;
      TextureAtlasSprite var24 = var6;
      int var25 = var5;
      int var26 = var4;
      RenderType var27 = var3;
      PoseStack var28 = var2;
      ModelPart var29 = var1;
      C_01F9(var32.EventImpl10, var29, var28, var27, var26, var25, var24, var23, var22, var21, var20, var19);
   }

   @Override
   public void submitBlock(PoseStack var1, BlockState var2, int var3, int var4, int var5) {
      String var8 = Render$21.EventCancellableImpl2();
      int var17 = var5;
      RenderImpl6 var18 = this;
      if (var8 == null || var18.EventImpl10 != null) {
         int var13 = var17;
         int var14 = var4;
         int var15 = var3;
         BlockState var16 = var2;
         SubmitNodeCollector.submitBlock(var1, var16, var15, var14, var13);
      }
   }

   public <S> void Module_228DA0(
      OrderedSubmitNodeCollector var1,
      Model<? super S> var2,
      S var3,
      PoseStack var4,
      RenderType var5,
      int var6,
      int var7,
      int var8,
      @Nullable TextureAtlasSprite var9,
      int var10,
      @Nullable class_11792 var11
   ) {
      String var14 = Render$21.EventCancellableImpl2();
      int var46 = var7;
      RenderImpl6 var47 = this;
      OrderedSubmitNodeCollector var48 = var47.member_0409;
      if (var14 != null) {
         if (var47.member_0409) {
            RenderType var49 = member_01B8(var5);
            int var52 = 5 >> 3;
            boolean var10012 = true;
            Object var19 = null;
            int var20 = var52;
            TextureAtlasSprite var21 = var9;
            int var22 = var47.Module_CC6D98;
            int var23 = var46;
            int var24 = var6;
            RenderType var25 = var49;
            RenderImpl6 var26 = var47;
            PoseStack var27 = var4;
            OrderedSubmitNodeCollector.a(
               (Model<? super PoseStack>)var3, var27, (PoseStack)var26, var25, var24, var23, var22, var21, var20, (class_11792)var19
            );
            return;
         }

         var48 = var1;
         RenderType var10005 = member_0110(var5);
         class_11792 var28 = var11;
         int var29 = var10;
         TextureAtlasSprite var30 = var9;
         int var31 = var8;
         int var32 = var46;
         int var33 = var6;
         RenderType var34 = var10005;
         RenderImpl6 var35 = var47;
         PoseStack var36 = var4;
         OrderedSubmitNodeCollector.a((Model<? super PoseStack>)var3, var36, (PoseStack)var35, var34, var33, var32, var31, var30, var29, var28);
      }

      label41: {
         if (var14 != null) {
            if (var48 == false) {
               return;
            }

            var48 = var47;
            if (var14 == null) {
               break label41;
            }

            RusherhackImpl56(var5);
         }

         if (var48 != false) {
            return;
         }
      }

      boolean var10009 = true;
      int var10008 = 5 >> 3;
      boolean var10010 = true;
      Object var37;
      Object var50 = var37 = null;
      int var38 = var10008;
      Object var39 = var50;
      int var40 = -1;
      int var41 = var46;
      int var42 = var6;
      RenderType var43 = z;
      PoseStack var44 = var4;
      Object var45 = var3;
      OrderedSubmitNodeCollector.a(var2, var45, var44, var43, var42, var41, var40, (TextureAtlasSprite)var39, var38, (class_11792)var37);
   }

   @Override
   public void submitBlockModel(PoseStack var1, RenderType var2, BlockStateModel var3, float var4, float var5, float var6, int var7, int var8, int var9) {
      String var12 = Render$21.EventCancellableImpl2();
      int var25 = var9;
      RenderImpl6 var26 = this;
      if (var12 == null || var26.EventImpl10 != null) {
         int var17 = var25;
         int var18 = var8;
         int var19 = var7;
         float var20 = var6;
         float var21 = var5;
         float var22 = var4;
         BlockStateModel var23 = var3;
         RenderType var24 = var2;
         SubmitNodeCollector.submitBlockModel(var1, var24, var23, var22, var21, var20, var19, var18, var17);
      }
   }

   @Override
   public void submitMovingBlock(PoseStack var1, MovingBlockRenderState var2) {
      String var5 = Render$21.EventCancellableImpl2();
      MovingBlockRenderState var11 = var2;
      RenderImpl6 var12 = this;
      if (var5 == null || var12.EventImpl10 != null) {
         MovingBlockRenderState var10 = var11;
         SubmitNodeCollector.submitMovingBlock(var1, var10);
      }
   }

   @Override
   public void submitParticleGroup(class_11947 var1) {
      String var4 = Render$21.EventCancellableImpl2();
      class_11947 var5 = var1;
      RenderImpl6 var6 = this;
      if (var4 == null || var6.EventImpl10 != null) {
         SubmitNodeCollector.submitParticleGroup(var5);
      }
   }

   @Override
   public OrderedSubmitNodeCollector order(int var1) {
      int var2 = var1;
      RenderImpl6 var3 = this;
      Render$8 var10001 = new Render$8();
      this(var3.EventImpl10, SubmitNodeCollector.order(var2));
      return var10001;
   }

   @Override
   public void submitFlame(PoseStack var1, EntityRenderState var2, Quaternionf var3) {
      String var6 = Render$21.EventCancellableImpl2();
      Quaternionf var13 = var3;
      RenderImpl6 var14 = this;
      if (var6 == null || var14.EventImpl10 != null) {
         Quaternionf var11 = var13;
         EntityRenderState var12 = var2;
         SubmitNodeCollector.submitFlame(var1, var12, var11);
      }
   }

   @Override
   public void submitCustomGeometry(PoseStack var1, RenderType var2, class_11660 var3) {
      String var6 = Render$21.EventCancellableImpl2();
      class_11660 var13 = var3;
      RenderImpl6 var14 = this;
      if (var6 == null || var14.EventImpl10 != null) {
         Object var10002;
         Object var10003;
         class_11660 var10004;
         label24: {
            var10002 = var14;
            if (var6 != null) {
               if (!var14.member_0409) {
                  var10002 = var2;
                  var10003 = var13;
                  break label24;
               }

               var10002 = var14;
            }

            var10003 = member_01B8(var2);
            var10004 = var13;
         }

         class_11660 var11 = var10004;
         Object var12 = var10003;
         SubmitNodeCollector.submitCustomGeometry((PoseStack)var10002, (RenderType)var12, var11);
      }
   }

   public void member_04B4(
      OrderedSubmitNodeCollector var1, PoseStack var2, ItemDisplayContext var3, int var4, int var5, int var6, int[] var7, List<BakedQuad> var8, RenderType var9, class_10445 var10
   ) {
      String var13 = Render$21.EventCancellableImpl2();
      RenderType var42 = var9;
      RenderImpl6 var43 = this;
      if (var13 != null && var43.member_0409) {
         int var10005 = 2 & 5;
         boolean var44 = true;
         int[] var45 = Z(var7);
         RenderType var10010 = member_01B8(var42);
         class_10445 var18 = class_10445.NONE;
         RenderType var19 = var10010;
         RenderImpl6 var20 = var43;
         List var21 = var8;
         int[] var22 = var45;
         RenderImpl6 var23 = var43;
         int var24 = var10005;
         Object var25 = var5;
         OrderedSubmitNodeCollector.submitItem((PoseStack)var4, (ItemDisplayContext)var25, var24, (int)var23, (int)var22, (int[])var21, (List<BakedQuad>)var20, var19, var18);
      } else {
         label47: {
            String var10003;
            label48: {
               RenderType var10009 = member_0110(var42);
               class_10445 var26 = class_10445.NONE;
               RenderType var27 = var10009;
               RenderImpl6 var28 = var43;
               List var29 = var8;
               int[] var30 = var7;
               int var31 = var6;
               Object var32 = var5;
               Object var33 = var4;
               OrderedSubmitNodeCollector.submitItem((PoseStack)var3, (ItemDisplayContext)var33, (int)var32, var31, (int)var30, (int[])var29, (List<BakedQuad>)var28, var27, var26);
               if (var10 == class_10445.NONE) {
                  var10003 = var13;
                  if (var13 == null) {
                     break label48;
                  }

                  if (!var43.TextHudElementImpl6) {
                     return;
                  }
               }

               if (var13 == null) {
                  break label47;
               }

               var10003 = RusherhackImpl56(var42);
            }

            if (var10003 != false) {
               return;
            }
         }

         int var10007 = 3 & 4;
         boolean var46 = true;
         class_10445 var34 = class_10445.NONE;
         RenderType var35 = z;
         List var36 = var8;
         int[] var37 = var7;
         int var38 = var10007;
         Object var39 = var5;
         Object var40 = var4;
         ItemDisplayContext var41 = var3;
         OrderedSubmitNodeCollector.submitItem(var2, var41, (int)var40, (int)var39, var38, var37, var36, var35, var34);
      }
   }

   private int[] Z(int[] var1) {
      int[] var6 = var1;
      RenderImpl6 var8 = this;
      Render$21.EventCancellableImpl2();
      int[] var7 = (int[])var6.clone();
      int var9 = 3 ^ 3;
      boolean var10002 = true;

      for (int var5 = var9; var9 < var7.length; var9 = var5) {
         var7[var5++] = var8.Module_CC6D98;
      }

      return var7;
   }

   @Override
   public void submitNameTag(PoseStack var1, @Nullable Vec3 var2, int var3, Component var4, boolean var5, int var6, double var7, CameraRenderState var9) {
      String var12 = Render$21.EventCancellableImpl2();
      RenderImpl6 var13 = this;
      if (var13.EventImpl10 != null) {
         int var10005 = 5 >> 2;
         CallbackInfo var38 = new CallbackInfo("", (5 >> 2 != 0));
         Entity var10000 = MixinHelper.getCurrentRenderEntity();
         boolean var10008 = true;
         int var18 = -1;
         CallbackInfo var19 = var38;
         int var20 = var6;
         SubmitNodeCollector var21 = var13.EventImpl10;
         PoseStack var22 = var1;
         Component var23 = var4;
         var4 = MixinHelper.onRenderEntityNametag(var10000, var23, var22, var21, var20, var19, var18);
         if (var12 != null) {
            if (CallbackInfo.isCancelled()) {
               return;
            }

            CameraRenderState var24 = var9;
            double var26 = var7;
            int var27 = var6;
            boolean var28 = var5;
            Component var29 = var4;
            int var30 = var3;
            Vec3 var31 = var2;
            SubmitNodeCollector.submitNameTag(var1, var31, var30, var29, var28, var27, var26, var24);
         }

         var10000 = MixinHelper.getCurrentRenderEntity();
         int var32 = 5 >> 2;
         CallbackInfo var33 = var38;
         int var34 = var6;
         SubmitNodeCollector var35 = var13.EventImpl10;
         PoseStack var36 = var1;
         Component var37 = var4;
         MixinHelper.onRenderEntityNametag(var10000, var37, var36, var35, var34, var33, var32);
      }
   }

   public RenderType member_01B8(RenderType var1) {
      RenderType var2 = var1;
      return member_0110(var2);
   }

   private boolean RusherhackImpl56(RenderType var1) {
      RenderType.toString();
      String.toLowerCase(Locale.ROOT);
      return String.contains(DispatchException.$("\r*\u0003(\u001e"));
   }

   public void C_01F9(
      OrderedSubmitNodeCollector var1,
      ModelPart var2,
      PoseStack var3,
      RenderType var4,
      int var5,
      int var6,
      @Nullable TextureAtlasSprite var7,
      boolean var8,
      boolean var9,
      int var10,
      @Nullable class_11792 var11,
      int var12
   ) {
      String var15 = Render$21.EventCancellableImpl2();
      boolean var50 = var8;
      RenderImpl6 var51 = this;
      OrderedSubmitNodeCollector var52 = var51.member_0409;
      if (var15 != null) {
         if (var51.member_0409) {
            RenderType var53 = member_01B8(var4);
            boolean var10010 = true;
            int var10012 = 3 & 4;
            boolean var10014 = true;
            int var20 = var10012;
            Object var21 = null;
            int var22 = var51.Module_CC6D98;
            int var23 = var10012;
            boolean var24 = var50;
            TextureAtlasSprite var25 = var7;
            int var26 = var6;
            int var27 = var5;
            RenderType var28 = var53;
            RenderImpl6 var29 = var51;
            OrderedSubmitNodeCollector.submitModelPart((ModelPart)var3, (PoseStack)var29, var28, var27, var26, var25, var24, (var23 != 0), var22, (class_11792)var21, var20);
            return;
         }

         var52 = var1;
         RenderType var10004 = member_0110(var4);
         int var10009 = 3 & 4;
         boolean var10011 = true;
         int var30 = var12;
         class_11792 var31 = var11;
         int var32 = var10;
         int var33 = var10009;
         boolean var34 = var50;
         TextureAtlasSprite var35 = var7;
         int var36 = var6;
         int var37 = var5;
         RenderType var38 = var10004;
         RenderImpl6 var39 = var51;
         OrderedSubmitNodeCollector.submitModelPart((ModelPart)var3, (PoseStack)var39, var38, var37, var36, var35, var34, (var33 != 0), var32, var31, var30);
      }

      label51: {
         label45:
         if (var15 != null) {
            if (var52 == false) {
               var52 = var51.TextHudElementImpl6;
               if (var15 == null) {
                  break label45;
               }

               if (!var51.TextHudElementImpl6) {
                  return;
               }
            }

            var52 = var51;
            if (var15 == null) {
               break label51;
            }

            RusherhackImpl56(var4);
         }

         if (var52 != false) {
            return;
         }
      }

      boolean var10008 = true;
      boolean var54 = true;
      int var55 = 5 >> 3;
      boolean var10013 = true;
      int var40 = var55;
      Object var41 = null;
      int var42 = -1;
      int var43 = var55;
      boolean var44 = var50;
      Object var45 = null;
      int var46 = var6;
      int var47 = var5;
      RenderType var48 = z;
      PoseStack var49 = var3;
      OrderedSubmitNodeCollector.submitModelPart(var2, var49, var48, var47, var46, (TextureAtlasSprite)var45, var44, (var43 != 0), var42, (class_11792)var41, var40);
   }

   public RenderImpl6(SubmitNodeCollector var1, boolean var2, int var3, boolean var4) {
      boolean var5 = var4;
      RenderImpl6 var6 = this;
      super();
      var6.member_024E = new HashMap<>();
      var6.EventImpl10 = var1;
      var6.member_0409 = var2;
      var6.Module_CC6D98 = var3;
      var6.TextHudElementImpl6 = var5;
   }

   @Override
   public void submitShadow(PoseStack var1, float var2, List<class_11680> var3) {
      String var6 = Render$21.EventCancellableImpl2();
      List var13 = var3;
      RenderImpl6 var14 = this;
      if (var6 == null || var14.EventImpl10 != null) {
         List var11 = var13;
         float var12 = var2;
         SubmitNodeCollector.submitShadow(var1, var12, var11);
      }
   }

   private RenderType member_0110(RenderType var1) {
      RenderType var5 = var1;
      RenderSetup var4 = IMixinRenderType.getRenderSetup();
      PrintStream.println("Original RenderType: " + var5);
      PrintStream.println("Textures: " + var4.textures);
      return Map.computeIfAbsent(var5, var0 -> {
         Map.values();
         Collection.stream();
         Stream.findFirst();
         Optional.map(class_12338::location);
         Optional.map(var0x -> {
            ItemUtils.$("D\u0007E\u001aS\u0000^\u0013U\u0019i\u0011^\u0013[\u0001i\u0017X\u0006_\u0006O-P\u001bZ\u001e");
            RenderSetup.builder(PipelineManager.TextHudElementImpl7);
            String var10002 = DispatchException.$("\u0015\u000b+\u001a*\u000f4Z");
            Identifier var7 = var0x;
            class_12248.a(var10002, var7);
            class_12248.useLightmap();
            class_12248.useOverlay();
            class_12248 var10005 = class_12248.sortOnUpload();
            RenderSetup var8 = class_12248.createRenderSetup();
            return RenderType.create((String)var10005, var8);
         });
         return (RenderType)Optional.orElse(var0);
      });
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
      class_11792 var28 = var10;
      RenderImpl6 var29 = this;
      RenderImpl6 var30 = var29;
      if (var13 != null) {
         if (var29.EventImpl10 == null) {
            return;
         }

         var30 = var29;
      }

      class_11792 var18 = var28;
      int var19 = var9;
      TextureAtlasSprite var20 = var8;
      int var21 = var7;
      int var22 = var6;
      int var23 = var5;
      RenderType var24 = var4;
      PoseStack var25 = var3;
      Object var26 = var2;
      Model var27 = var1;
      Module_228DA0(var30.EventImpl10, var27, var26, var25, var24, var23, var22, var21, var20, var19, var18);
   }

   @Override
   public void submitLeash(PoseStack var1, class_10018 var2) {
      String var5 = Render$21.EventCancellableImpl2();
      class_10018 var11 = var2;
      RenderImpl6 var12 = this;
      if (var5 == null || var12.EventImpl10 != null) {
         class_10018 var10 = var11;
         SubmitNodeCollector.submitLeash(var1, var10);
      }
   }

   @Override
   public void submitText(PoseStack var1, float var2, float var3, FormattedCharSequence var4, boolean var5, class_6415 var6, int var7, int var8, int var9, int var10) {
      String var13 = Render$21.EventCancellableImpl2();
      int var27 = var10;
      RenderImpl6 var28 = this;
      if (var13 == null || var28.EventImpl10 != null) {
         int var18 = var27;
         int var19 = var9;
         int var20 = var8;
         int var21 = var7;
         class_6415 var22 = var6;
         boolean var23 = var5;
         FormattedCharSequence var24 = var4;
         float var25 = var3;
         float var26 = var2;
         SubmitNodeCollector.submitText(var1, var26, var25, var24, var23, var22, var21, var20, var19, var18);
      }
   }

   @Override
   public void submitItem(PoseStack var1, ItemDisplayContext var2, int var3, int var4, int var5, int[] var6, List<BakedQuad> var7, RenderType var8, class_10445 var9) {
      String var12 = Render$21.EventCancellableImpl2();
      class_10445 var26 = var9;
      RenderImpl6 var27 = this;
      RenderImpl6 var28 = var27;
      if (var12 != null) {
         if (var27.EventImpl10 == null) {
            return;
         }

         var28 = var27;
      }

      class_10445 var17 = var26;
      RenderType var18 = var8;
      List var19 = var7;
      int[] var20 = var6;
      int var21 = var5;
      int var22 = var4;
      int var23 = var3;
      ItemDisplayContext var24 = var2;
      PoseStack var25 = var1;
      member_04B4(var28.EventImpl10, var25, var24, var23, var22, var21, var20, var19, var18, var17);
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }

   private static String keyCodec(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
