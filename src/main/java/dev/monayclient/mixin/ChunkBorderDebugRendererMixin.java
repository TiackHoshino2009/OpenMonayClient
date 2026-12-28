package dev.monayclient.mixin;

import dev.monayclient.event.Events;
import net.minecraft.client.render.debug.ChunkBorderDebugRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChunkBorderDebugRenderer.class)
public abstract class ChunkBorderDebugRendererMixin {
   @Inject(method = "render(DDDLnet/minecraft/world/debug/DebugDataStore;Lnet/minecraft/client/render/Frustum;F)V", at = @At("HEAD"), require = 0)
   private void monay$render(CallbackInfo var1) {
      Events.CHUNK_BORDER_RENDER.dispatch(true);
   }
}
