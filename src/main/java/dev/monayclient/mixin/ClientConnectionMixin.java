package dev.monayclient.mixin;

import dev.monayclient.event.Events;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.listener.PacketListener;
import net.minecraft.network.packet.Packet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientConnection.class)
public abstract class ClientConnectionMixin {
   @Inject(method = "handlePacket(Lnet/minecraft/network/packet/Packet;Lnet/minecraft/network/listener/PacketListener;)V", at = @At("HEAD"), require = 0)
   private static void monay$receive(Packet<?> var0, PacketListener var1, CallbackInfo var2) {
      Events.PACKET_RECEIVE.dispatch(var0);
   }

   @Inject(method = "send(Lnet/minecraft/network/packet/Packet;)V", at = @At("HEAD"), require = 0)
   private void monay$send(Packet<?> var1, CallbackInfo var2) {
      Events.PACKET_SEND.dispatch(var1);
   }
}
