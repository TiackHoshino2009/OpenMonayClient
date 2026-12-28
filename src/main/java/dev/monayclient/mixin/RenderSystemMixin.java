package dev.monayclient.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.monayclient.event.Events;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = RenderSystem.class, remap = false)
public abstract class RenderSystemMixin {
   @Inject(method = "flipFrame(J)V", at = @At("RETURN"), require = 0, remap = false)
   private static void monay$observe(CallbackInfo var0) {
      Events.RENDER_SYSTEM.dispatch(true);
   }
}
