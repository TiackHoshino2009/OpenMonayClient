package dev.monayclient.mixin;

import dev.monayclient.event.Events;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerEntity.class)
public abstract class ClientPlayerEntityMixin {
   @Inject(method = "tick()V", at = @At("HEAD"), require = 0)
   private void monay$tick(CallbackInfo var1) {
      Events.PLAYER_TICK.dispatch(true);
   }

   @Inject(method = "sendMovementPackets()V", at = @At("HEAD"), require = 0)
   private void monay$movement(CallbackInfo var1) {
      Events.SEND_MOVEMENT_PACKETS.dispatch(true);
   }
}
