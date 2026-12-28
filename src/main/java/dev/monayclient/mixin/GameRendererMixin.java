package dev.monayclient.mixin;

import dev.monayclient.render.BackdropBlurRenderer;
import dev.monayclient.render.MeshUniformBuffer;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {
   @Inject(method = "render(Lnet/minecraft/client/render/RenderTickCounter;Z)V", at = @At("HEAD"), require = 0)
   private void monay$beginFrame(RenderTickCounter var1, boolean var2, CallbackInfo var3) {
      BackdropBlurRenderer.fn_1();
      MeshUniformBuffer.fn_1();
   }
}
