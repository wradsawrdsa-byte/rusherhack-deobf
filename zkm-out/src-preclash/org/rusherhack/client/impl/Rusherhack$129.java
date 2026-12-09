package org.rusherhack.client.impl;

import java.awt.Color;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.MutableComponent;
import org.rusherhack.client.api.system.Colors$ColorMode;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;

public final class Rusherhack$129 implements INamed$2 {
   private final BlockEntity C_057B;

   @Override
   public int member_0568() {
      EnumSetting var10002 = this.member_0404.Module_7C0FA7;
      Colors$ColorMode var7 = (Colors$ColorMode)Setting.getValue();
      member_0166.getBlockEntityColor((BlockEntity)var10002, var7);
      return Color.getRGB();
   }

   public BlockEntity member_041F() {
      return this.C_057B;
   }

   @Override
   public AABB elementCodec() {
      String var3 = field_0370.member_0547();
      Rusherhack$129 var4 = this;
      BlockEntity.getBlockState();
      BlockEntity var10003 = var4.C_057B;
      BlockPos var9 = BlockEntity.getBlockPos();
      VoxelShape var10 = BlockState.f((BlockGetter)var10003, var9);
      if (var3 != null && VoxelShape.isEmpty()) {
         Shapes.block();
         VoxelShape.bounds();
         return AABB.a(BlockEntity.getBlockPos());
      } else {
         VoxelShape.bounds();
         return AABB.a(BlockEntity.getBlockPos());
      }
   }

   @Override
   public String getName() {
      Registry.getKey(BlockEntity.getType());
      Component.c(Identifier.d());
      return MutableComponent.getString();
   }

   @Override
   public Vec3 member_00C8() {
      BlockEntity.getBlockPos();
      return BlockPos.getCenter();
   }

   public Rusherhack$129(field_01D1 var1, BlockEntity var2) {
      BlockEntity var3 = var2;
      Rusherhack$129 var4 = this;
      var4.member_0404 = var1;
      super();
      var4.C_057B = var3;
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
