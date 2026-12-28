package dev.monayclient.mixin;

import dev.monayclient.event.Events;
import net.minecraft.world.chunk.light.LightingProvider;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LightingProvider.class)
public abstract class LightingProviderMixin {
   @Inject(method = "<init>(Lnet/minecraft/world/chunk/ChunkProvider;ZZ)V", at = @At("RETURN"), require = 0)
   private void monay$init(CallbackInfo var1) {
      Events.LIGHTING_PROVIDER.dispatch(true);
   }
}
