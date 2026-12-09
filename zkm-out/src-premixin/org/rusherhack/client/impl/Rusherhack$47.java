package org.rusherhack.client.impl;

import net.minecraft.world.InteractionHand;
import net.minecraft.IdentifierException;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.class_2847;
import org.rusherhack.client.api.accessors.packet.IMixinServerboundUseItemOnPacket;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.core.event.listener.EventListener;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;

public final class Rusherhack$47 implements EventListener {
   @Override
   public boolean isListening() {
      return this.Module_1091C1.Rusherhack$46;
   }

   @Subscribe(stage = Stage.POST, priority = 9999, ignoreCancelled = true)
   private void FeatureManagerImpl(EventPacket$Send var1) {
      String[] var4 = member_0190.C_02B0();
      Rusherhack$47 var10 = this;
      if (var4 != null) {
         if (!(EventPacket.getPacket() instanceof ServerboundUseItemOnPacket)) {
            return;
         }

         Module_425F2B.ScaledElementBaseImpl(new ServerboundPlayerActionPacket(class_2847.SWAP_ITEM_WITH_OFFHAND, BlockPos.ZERO, Direction.DOWN));
         int var10002 = 5 >> 3;
         boolean var10004 = true;
         int var9 = var10002;
         var10.Module_1091C1.Rusherhack$46 = (var9 != 0);
      }
   }

   public Rusherhack$47(field_0248 var1) {
      field_0248 var2 = var1;
      Rusherhack$47 var3 = this;
      var3.Module_1091C1 = var2;
      super();
   }

   @Subscribe(stage = Stage.PRE, priority = -9999, ignoreCancelled = true)
   private void Rusherhack$61(EventPacket$Send var1) {
      String[] var4 = member_0190.C_02B0();
      Packet var6;
      Packet var10001 = var6 = EventPacket.getPacket();
      if (var4 != null) {
         if (!(var10001 instanceof ServerboundUseItemOnPacket)) {
            return;
         }

         var10001 = var6;
      }

      ServerboundUseItemOnPacket var8 = (ServerboundUseItemOnPacket)var10001;
      Module_425F2B.ScaledElementBaseImpl(new ServerboundPlayerActionPacket(class_2847.SWAP_ITEM_WITH_OFFHAND, BlockPos.ZERO, Direction.DOWN));
      InteractionHand var10002 = ServerboundUseItemOnPacket.getHand();
      if (var4 != null && !InteractionHand.equals(InteractionHand.MAIN_HAND)) {
         ;
      }

      InteractionHand var7 = var10002;
      IMixinServerboundUseItemOnPacket.setHand(var7);
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
