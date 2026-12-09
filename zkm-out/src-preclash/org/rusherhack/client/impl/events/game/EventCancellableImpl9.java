package org.rusherhack.client.impl.events.game;

import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventCancellableImpl9 extends EventCancellable {
   private final BlockPos member_02A6;
   private final BlockState C_02A1;
   private VoxelShape member_0145;
   private final CollisionContext member_03D6;

   public BlockPos member_0420() {
      return this.member_02A6;
   }

   public CollisionContext member_013B() {
      return this.member_03D6;
   }

   public EventCancellableImpl9(BlockPos var1, BlockState var2, CollisionContext var3, VoxelShape var4) {
      VoxelShape var13 = var4;
      EventCancellableImpl9 var14 = this;
      EventCancellableImpl19.j();
      super();
      var14.member_02A6 = var1;
      var14.C_02A1 = var2;
      var14.member_03D6 = var3;
      VoxelShape var12 = var13;
      var14.member_0145 = var12;
   }

   public BlockState EventCancellableImpl18() {
      return this.C_02A1;
   }

   public void member_00E0(VoxelShape var1) {
      VoxelShape var9 = var1;
      EventCancellableImpl9 var10 = this;
      VoxelShape var8 = var9;
      var10.member_0145 = var8;
   }

   public VoxelShape C_044B() {
      return this.member_0145;
   }
}
