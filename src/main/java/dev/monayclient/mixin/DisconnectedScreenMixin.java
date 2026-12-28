package dev.monayclient.mixin;

import dev.monayclient.event.Events;
import net.minecraft.client.gui.screen.DisconnectedScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DisconnectedScreen.class)
public abstract class DisconnectedScreenMixin {
   @Inject(method = "init()V", at = @At("TAIL"), require = 0)
   private void monay$observe(CallbackInfo var1) {
      Events.DISCONNECTED_SCREEN.dispatch(true);
   }
}
