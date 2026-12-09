package org.rusherhack.mixin.mixins.common.network;

import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ServerGamePacketListener;
import net.minecraft.network.protocol.game.GamePacketTypes;
import net.minecraft.network.protocol.PacketType;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GamePacketTypes.class)
public class MixinGamePacketTypes {
   @Inject(method = "createClientbound", getMainArm = @At("RETURN"))
   private static <T extends Packet<ClientGamePacketListener>> void createClientbound(String var0, CallbackInfoReturnable<PacketType<T>> var1) {
      PacketType var2 = (PacketType)var1.getReturnValue();
      MixinHelper.onRegisterPacket(PacketFlow.CLIENTBOUND, var2);
   }

   @Inject(method = "createServerbound", getMainArm = @At("RETURN"))
   private static <T extends Packet<ServerGamePacketListener>> void createServerbound(String var0, CallbackInfoReturnable<PacketType<T>> var1) {
      PacketType var2 = (PacketType)var1.getReturnValue();
      MixinHelper.onRegisterPacket(PacketFlow.SERVERBOUND, var2);
   }
}
