package dev.monayclient.mixin;

import com.mojang.authlib.GameProfile;
import dev.monayclient.event.Events;
import dev.monayclient.event.PlayerSkinEvent;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.player.SkinTextures;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerListEntry.class)
public abstract class PlayerListEntryMixin {
   @Inject(method = "getSkinTextures()Lnet/minecraft/entity/player/SkinTextures;", at = @At("RETURN"), cancellable = true, require = 0)
   private void monay$skin(CallbackInfoReturnable<SkinTextures> var1) {
      GameProfile var2 = ((PlayerListEntry)(Object)this).getProfile();
      PlayerSkinEvent var3 = new PlayerSkinEvent(var2, (SkinTextures)var1.getReturnValue());
      Events.PLAYER_SKIN.dispatch(var3);
      var1.setReturnValue(var3.textures());
   }
}
