package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.IdentifierException;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.ChestType;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Camera;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.RenderBuffers;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.OutlineBufferSource;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.core.utils.ColorUtils;

public class Rusherhack$44 {
   private static FeatureRenderDispatcher C_01D4;
   private static final org.rusherhack.client.impl.render.RenderImpl6 member_0536;
   private List<ItemStack> member_0464;
   private static final SubmitNodeStorage member_04C5;
   public final BlockPos BooleanSetting$8;
   private static boolean member_019F;
   private static final long keyCodec = 69384491443630L;
   private static final long f;

   public void member_041C(PoseStack var1) {
      Rusherhack$44 var12 = this;
      GameRenderer.getMainCamera();
      Vec3 var5 = Camera.position();
      double var6 = 0.0;
      double var8 = 0.0;
      String var10002 = member_0400.field_01D1();
      double var10 = 0.5;
      String var4 = var10002;
      Iterator var33 = List.iterator();

      while (Iterator.hasNext()) {
         ItemStack var13 = (ItemStack)Iterator.next();
         if (!ItemStack.isEmpty()) {
            double var34;
            double var10011;
            label44: {
               double var14 = BlockPos.getX() + var6;
               double var16 = BlockPos.getY() + 0.8 - var8;
               double var18 = BlockPos.getZ() + var10;
               Object var10012 = var14 - var5.x;
               double var10013 = var16 - var5.y;
               double var10014 = var18 - var5.z;
               BlockPos var10016 = var12.BooleanSetting$8;
               int var24 = BlockPos.hashCode();
               BlockPos var25 = var10016;
               double var26 = (double)0.25F;
               double var28 = var10014;
               double var30 = var10013;
               Object var32 = var10012;
               C_0183((PoseStack)var13, (ItemStack)var32, var30, var28, var26, (float)var25, var24);
               double var35;
               int var10010 = (var35 = (var6 = var1 + 0.15) - 1.0) == 0.0 ? 0 : (var35 < 0.0 ? -1 : 1);
               if (var4 == null) {
                  if (var10010 < 0) {
                     continue;
                  }

                  var6 = 0.0;
                  var34 = var8 += 0.15;
                  var10011 = 1.0;
                  if (var4 != null) {
                     break label44;
                  }

                  double var36;
                  var10010 = (var36 = var34 - 1.0) == 0.0 ? 0 : (var36 < 0.0 ? -1 : 1);
               }

               if (var10010 < 0) {
                  continue;
               }

               var8 = 0.0;
               var34 = var10;
               var10011 = 0.15;
            }

            var10 = var34 + var10011;
            if (var4 != null) {
               break;
            }
         }
      }
   }

   public List<ItemStack> member_03AA() {
      Rusherhack$44 var5 = this;
      ArrayList var4 = new ArrayList();
      member_0400.field_01D1();
      List var10001 = var5.member_0464;
      Iterator var7 = List.iterator();
      List var3 = var10001;

      while (Iterator.hasNext()) {
         ItemStack var6 = (ItemStack)Iterator.next();
         boolean var10004 = ItemStack.isEmpty();
         if (var3 == null) {
            if (var10004) {
               continue;
            }

            List.add(var6);
         }

         if (var3 != null) {
            break;
         }
      }

      return var4;
   }

   public boolean member_0548(Predicate<ItemStack> var1) {
      member_0400.field_01D1();
      List var10002 = member_03AA();
      Iterator var7 = List.iterator();
      List var4 = var10002;

      while (Iterator.hasNext()) {
         ItemStack var6 = (ItemStack)Iterator.next();
         int var10005 = Predicate.test(var6);

         while (var10005 != 0) {
            var10005 = 2 ^ 3;
            int var10007 = 2 ^ 3;
            if (var4 == null) {
               return (var10005 != 0);
            }
         }
      }

      boolean var8 = true;
      return false;
   }

   public int Module_B25C0B() {
      Rusherhack$44 var5 = this;
      int var10000 = 5 >> 3;
      boolean var10002 = true;
      int var4 = var10000;
      member_0400.field_01D1();
      List var10001 = var5.member_0464;
      Iterator var6 = List.iterator();
      List var3 = var10001;

      while (true) {
         Iterator var7 = Iterator.hasNext();

         List var10004;
         do {
            if (var7 == false) {
               return (int)var10004;
            }

            var7 = var6;
            ItemStack var10003 = (ItemStack)Iterator.next();
            var10004 = ItemStack.isEmpty();
            if (var3 != null) {
               return (int)var10004;
            }
         } while (var3 != null);

         if (var10004 != 0) {
            var4++;
            var10004 = var3;
            if (var3 != null) {
               return (int)var3;
            }
         }
      }
   }

   public boolean Module_77BB41() {
      member_03AA();
      return List.isEmpty();
   }

   public int EventImpl6() {
      return ColorUtils.transparency(Color.getRGB(), 0.25F);
   }

   public static void travelCommand() {
      String var2 = member_0400.field_01D1();
      FeatureRenderDispatcher var10000 = member_019F;
      if (var2 == null) {
         if (!member_019F) {
            return;
         }

         var10000 = member_0508();
         FeatureRenderDispatcher.renderAllFeatures();
         SubmitNodeStorage.endFrame();
         Minecraft.renderBuffers();
         RenderBuffers.bufferSource();
         class_4598.b();
         Minecraft.renderBuffers();
         RenderBuffers.crumblingBufferSource();
         class_4598.b();
         Minecraft.renderBuffers();
         RenderBuffers.outlineBufferSource();
         OutlineBufferSource.endOutlineBatch();
         int var10011 = 3 >> 2;
         boolean var10013 = true;
      }

      member_019F = (boolean)var10000;
   }

   private static FeatureRenderDispatcher member_0508() {
      String var2 = member_0400.field_01D1();
      FeatureRenderDispatcher var10000 = C_01D4;
      if (var2 == null) {
         if (C_01D4 == null) {
            new FeatureRenderDispatcher();
            Minecraft.getBlockRenderer();
            Minecraft.renderBuffers();
            RenderBuffers.bufferSource();
            Minecraft var10008 = Globals.mc;
            this(Globals.mc, Minecraft.renderBuffers(), RenderBuffers.outlineBufferSource(), Globals.mc, Minecraft.renderBuffers(), RenderBuffers.crumblingBufferSource(), Globals.mc.font);
            C_01D4 = var10008;
         }

         var10000 = C_01D4;
      }

      return var10000;
   }

   public void member_0132(IRenderer3D var1) {
      Rusherhack$44 var4 = this;
      BlockPos[] var7;
      int var6 = (var7 = member_04FE()).length;
      ClientLevel var10001 = 5 >> 3;
      boolean var10003 = true;
      ClientLevel var5 = var10001;

      while (var10001 < var6) {
         BlockPos var23 = var7[var5];
         var10001 = Globals.mc.level;
         ClientLevel.getBlockState(var23);
         BlockPos var13 = var23;
         VoxelShape var8 = BlockState.f(Globals.mc.level, var13);
         double var10006 = BlockPos.getX();
         Object var10008 = BlockPos.getY();
         double var10010 = BlockPos.getZ();
         double var10011 = (double)(3 & 4);
         boolean var10013 = true;
         int var10012 = 5 >> 2;
         int var10014 = 5 >> 2;
         var5++;
         int var14 = EventImpl6();
         Rusherhack$44 var15 = var4;
         int var16 = var10012;
         double var18 = var10011;
         double var20 = var10010;
         BlockPos var22 = var23;
         IRenderer3D.drawShape((VoxelShape)var10008, (double)var22, var20, var18, (var16 != 0), (boolean)var15, var14);
      }
   }

   public Rusherhack$44(BlockPos var1, List<ItemStack> var2) {
      List var10 = var2;
      Rusherhack$44 var11 = this;
      super();
      var11.BooleanSetting$8 = var1;
      List var9 = var10;
      var11.member_0464 = var9;
   }

   public void method_03C3(List<ItemStack> var1) {
      List var9 = var1;
      Rusherhack$44 var10 = this;
      List var8 = var9;
      var10.member_0464 = var8;
   }

   public List<ItemStack> C_022E() {
      return this.member_0464;
   }

   static {
      long var5 = keyCodec ^ 101109719926264L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 8137406489528564468L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var8 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      f = var8;
      member_04C5 = new SubmitNodeStorage();
      boolean var10004 = true;
      int var10005 = 1;
      var10005 = 3 >> 2;
      boolean var10007 = true;
      member_0536 = new org.rusherhack.client.impl.render.RenderImpl6(member_04C5, (var10005 != 0), -1, (var10005 != 0));
      C_01D4 = null;
      int var7 = 3 & 4;
      boolean var9 = true;
      member_019F = (var7 != 0);
   }

   public boolean method_01E2(BlockPos var1) {
      Rusherhack$44 var5 = this;
      member_0400.field_01D1();
      BlockPos[] var7;
      int var6 = (var7 = member_04FE()).length;
      Rusherhack$44 var4 = var5;
      BlockPos var10001 = 5 >> 3;
      boolean var10003 = true;
      BlockPos var8 = var10001;

      while (true) {
         if (!(var10001 < var6)) {
            var10001 = 0;
            var10003 = true;
            break;
         }

         var10001 = var7[var8];
         boolean var10002 = BlockPos.equals(var1);
         if (var4 != null) {
            break;
         }

         if (var4 == null) {
            if (var10002) {
               int var10004 = 4 ^ 5;
               return true ^ true;
            }

            var8++;
         }
      }

      return (boolean)var10001;
   }

   public BlockPos[] member_04FE() {
      Rusherhack$44 var4 = this;
      member_0400.field_01D1();
      ClientLevel var10001 = Globals.mc.level;
      BlockEntity var6 = ClientLevel.c_(var4.BooleanSetting$8);
      ClientLevel var3 = var10001;
      label52:
      if (var4.BooleanSetting$8 != null) {
         BlockEntity var9 = var6;
         if (var3 == null) {
            if (var6 == null) {
               break label52;
            }

            var9 = var6;
         }

         var10001 = var9 instanceof ChestBlockEntity;
         label45:
         if (var3 == null) {
            if (var10001 != 0) {
               label41: {
                  var10001 = Globals.mc.level;
                  var7 = ClientLevel.getBlockState(var4.BooleanSetting$8);
                  Object var10003 = ChestBlock.TYPE;
                  if (var3 == null) {
                     if (!BlockState.hasProperty(ChestBlock.TYPE)) {
                        break label41;
                     }

                     var10003 = var7;
                  }

                  ChestType var13 = BlockState.getValue((Property<ChestType>)var10003);
               }

               boolean var10004 = ChestType.equals(ChestType.SINGLE);
               if (var3 != null) {
                  break label45;
               }

               if (!var10004) {
                  Direction var8 = ChestBlock.getConnectedDirection(var7);
                  int var10006 = 1;
                  BlockPos[] var19 = new BlockPos[2];
                  var10006 = true;
                  var10006 = 5 >> 3;
                  int var10008 = 1;
                  var19[var10006] = var4.BooleanSetting$8;
                  var10008 = 4 ^ 5;
                  ((Object[])(4 ^ 5))[var4.BooleanSetting$8] = (int)BlockPos.a(var8);
                  return var19;
               }
            }

            var10001 = true;
            boolean var14 = true;
         }

         BlockPos[] var11 = new BlockPos[var10001];
         int var15 = 1;
         var15 = 3 & 4;
         boolean var10005 = true;
         var11[var15] = var4.BooleanSetting$8;
         return var11;
      }

      boolean var17 = true;
      BlockPos[] var12 = new BlockPos[0];
      var17 = true;
      return var12;
   }

   public static void C_0183(PoseStack var0, ItemStack var1, double var2, double var4, double var6, float var8, int var9) {
      String var12 = member_0400.field_01D1();
      PoseStack var13 = var0;
      if (Globals.mc.level != null && !ItemStack.isEmpty()) {
         ItemStackRenderState var27 = new ItemStackRenderState();
         Minecraft.getItemModelResolver();
         int var18 = var9;
         Object var19 = null;
         ClientLevel var20 = Globals.mc.level;
         ItemDisplayContext var21 = ItemDisplayContext.GROUND;
         ItemStack var22 = var1;
         ItemModelResolver.updateForTopItem(var27, var22, var21, var20, (ItemOwner)var19, var18);
         PoseStack var10004 = ItemStackRenderState.isEmpty();
         if (var12 == null) {
            if (var10004 != false) {
               return;
            }

            var10004 = var13;
            PoseStack.pushPose();
            PoseStack.a((double)var13, var4, var6);
            PoseStack.scale((float)var2, var8, var8);
            int var10011 = (int)f;
            int var10013 = 3 ^ 3;
            boolean var10015 = true;
            int var23 = var10013;
            int var24 = OverlayTexture.NO_OVERLAY;
            int var25 = var10011;
            org.rusherhack.client.impl.render.RenderImpl6 var26 = member_0536;
            ItemStackRenderState.submit(var13, var26, var25, var24, var23);
            PoseStack.popPose();
            var10011 = 2 ^ 3;
         }

         member_019F = (boolean)var10004;
      }
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
