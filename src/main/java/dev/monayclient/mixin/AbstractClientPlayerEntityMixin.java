package dev.monayclient.mixin;

import dev.monayclient.event.Events;
import dev.monayclient.event.PlayerSkinEvent;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.player.SkinTextures;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractClientPlayerEntity.class)
public abstract class AbstractClientPlayerEntityMixin {
   @Inject(method = "getSkin()Lnet/minecraft/entity/player/SkinTextures;", at = @At("RETURN"), cancellable = true, require = 0)
   private void monay$skin(CallbackInfoReturnable<SkinTextures> var1) {
      PlayerSkinEvent var2 = new PlayerSkinEvent(((AbstractClientPlayerEntity)(Object)this).getGameProfile(), (SkinTextures)var1.getReturnValue());
      Events.PLAYER_SKIN.dispatch(var2);
      var1.setReturnValue(var2.textures());
   }
}
