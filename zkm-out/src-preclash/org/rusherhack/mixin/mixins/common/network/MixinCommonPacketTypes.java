package org.rusherhack.mixin.mixins.common.network;

import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.common.ClientCommonPacketListener;
import net.minecraft.network.protocol.common.ServerCommonPacketListener;
import net.minecraft.network.protocol.PacketType;
import net.minecraft.network.protocol.common.CommonPacketTypes;
import org.rusherhack.mixin.MixinHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(CommonPacketTypes.class)
public class MixinCommonPacketTypes {
   @Inject(method = "createClientbound", getMainArm = @At("RETURN"))
   private static <T extends Packet<ClientCommonPacketListener>> void createClientbound(String var0, CallbackInfoReturnable<PacketType<T>> var1) {
      PacketType var2 = (PacketType)var1.getReturnValue();
      MixinHelper.onRegisterPacket(PacketFlow.CLIENTBOUND, var2);
   }

   @Inject(method = "createServerbound", getMainArm = @At("RETURN"))
   private static <T extends Packet<ServerCommonPacketListener>> void createServerbound(String var0, CallbackInfoReturnable<PacketType<T>> var1) {
      PacketType var2 = (PacketType)var1.getReturnValue();
      MixinHelper.onRegisterPacket(PacketFlow.SERVERBOUND, var2);
   }
}
