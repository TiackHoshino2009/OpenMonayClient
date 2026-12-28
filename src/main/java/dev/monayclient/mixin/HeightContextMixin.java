package dev.monayclient.mixin;

import dev.monayclient.event.Events;
import net.minecraft.world.gen.HeightContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeightContext.class)
public abstract class HeightContextMixin {
   @Inject(method = "<init>(Lnet/minecraft/world/gen/chunk/ChunkGenerator;Lnet/minecraft/world/HeightLimitView;)V", at = @At("RETURN"), require = 0)
   private void monay$observe(CallbackInfo var1) {
      Events.HEIGHT_CONTEXT.dispatch(true);
   }
}
