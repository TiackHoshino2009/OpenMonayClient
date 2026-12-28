package dev.monayclient.mixin;

import dev.monayclient.modules.FullbrightModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.client.render.LightmapTextureManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(LightmapTextureManager.class)
public abstract class LightmapTextureManagerMixin {
   @Redirect(method = "update(F)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/option/SimpleOption;getValue()Ljava/lang/Object;"))
   private Object monay$gamma(SimpleOption<?> var1) {
      return var1 == MinecraftClient.getInstance().options.getGamma() && FullbrightModule.fn_1() ? 12.0 : var1.getValue();
   }
}
