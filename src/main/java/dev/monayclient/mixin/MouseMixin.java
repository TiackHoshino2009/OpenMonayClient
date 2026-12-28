package dev.monayclient.mixin;

import dev.monayclient.event.CancellableEvent;
import dev.monayclient.event.Events;
import dev.monayclient.event.MouseButtonEvent;
import dev.monayclient.modules.AutoBaseMineModule;
import dev.monayclient.modules.CheckTabGroup;
import dev.monayclient.modules.ModulesHelper_34;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import net.minecraft.client.input.MouseInput;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
public abstract class MouseMixin {
   @Inject(method = "onMouseScroll(JDD)V", at = @At("HEAD"), cancellable = true)
   private void monay$depth(long var1, double var3, double var5, CallbackInfo var7) {
      if (var5 != 0.0 && var1 == MinecraftClient.getInstance().getWindow().getHandle() && AutoBaseMineModule.fn_18(var5)) {
         var7.cancel();
      }
   }

   @Inject(method = "onMouseButton(JLnet/minecraft/client/input/MouseInput;I)V", at = @At("HEAD"))
   private void monay$observe(long var1, MouseInput var3, int var4, CallbackInfo var5) {
      int var6 = var3.button();
      int var7 = var3.modifiers();
      if (var4 == 1) {
         ModulesHelper_34.fn_8();
      }

      Events.MOUSE_BUTTON.dispatch(new MouseButtonEvent(var1, var6, var4, var7));
   }

   @Redirect(
      method = "updateMouse(D)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;changeLookDirection(DD)V"),
      require = 0
   )
   private void monay$look(ClientPlayerEntity var1, double var2, double var4) {
      CancellableEvent var6 = new CancellableEvent(var2, var4);
      Events.MOUSE_LOOK.dispatch(var6);
      if (!var6.cancelled()) {
         double var7 = CheckTabGroup.fn_12();
         var1.changeLookDirection(var2 * var7, var4 * var7);
      }
   }
}
