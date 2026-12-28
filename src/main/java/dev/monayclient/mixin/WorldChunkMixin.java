package dev.monayclient.mixin;

import dev.monayclient.event.Events;
import dev.monayclient.modules.MapPixelsGroup;
import dev.monayclient.modules.PvPOverlayModule;
import dev.monayclient.scan.SusHudOverlay;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.WorldChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(WorldChunk.class)
public abstract class WorldChunkMixin {
   @Inject(
      method = "setBlockState(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/BlockState;I)Lnet/minecraft/block/BlockState;",
      at = @At("RETURN"),
      require = 0
   )
   private void monay$observe(BlockPos var1, BlockState var2, int var3, CallbackInfoReturnable<BlockState> var4) {
      WorldChunk var5 = (WorldChunk)(Object)this;
      if (var5.getWorld().isClient() && var4.getReturnValue() != null) {
         Events.WORLD_CHUNK.dispatch(true);
         SusHudOverlay.fn_14(var5, var1, (BlockState)var4.getReturnValue(), var2);
         MapPixelsGroup.fn_2(var5, (BlockState)var4.getReturnValue(), var2);
         PvPOverlayModule.fn_3(var5.getWorld(), var1, (BlockState)var4.getReturnValue(), var2);
      }
   }
}
