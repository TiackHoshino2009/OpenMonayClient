package dev.monayclient.mixin;

import dev.monayclient.modules.StreamerModeGroup;
import net.minecraft.client.gui.hud.DebugHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(DebugHud.class)
public abstract class PrivacyDebugMixin {
   @Inject(method = "shouldShowDebugHud()Z", at = @At("HEAD"), cancellable = true, require = 1)
   private void monay$debug(CallbackInfoReturnable<Boolean> var1) {
      if (StreamerModeGroup.fn_1()) {
         var1.setReturnValue(false);
      }
   }
}
