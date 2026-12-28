package dev.monayclient.mixin;

import dev.monayclient.event.Events;
import net.minecraft.client.render.chunk.ChunkOcclusionDataBuilder;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChunkOcclusionDataBuilder.class)
public abstract class ChunkOcclusionDataBuilderMixin {
   @Inject(method = "markClosed(Lnet/minecraft/util/math/BlockPos;)V", at = @At("HEAD"), require = 0)
   private void monay$closed(BlockPos var1, CallbackInfo var2) {
      Events.CHUNK_OCCLUSION.dispatch(var1.toImmutable());
   }
}
