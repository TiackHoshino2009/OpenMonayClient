package dev.monayclient.mixin;

import dev.monayclient.modules.AutoBuildModule;
import dev.monayclient.modules.FreecamModule;
import dev.monayclient.modules.RangeGroup;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.Input;
import net.minecraft.client.input.KeyboardInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardInput.class)
public abstract class FreecamInputMixin {
   @Inject(method = "tick()V", at = @At("TAIL"))
   private void monay$movement(CallbackInfo var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      Input var3 = (Input)(Object)this;
      if (var2.player != null && var2.player.input == var3) {
         RangeGroup.fn_4(var2, var3);
         AutoBuildModule.fn_3(var2, var3);
      }
   }

   @Inject(method = "tick()V", at = @At("HEAD"), require = 0)
   private void monay$freecamInput(CallbackInfo var1) {
      FreecamModule var2 = FreecamModule.fn_3();
      if (var2 != null) {
         var2.suppressInput(MinecraftClient.getInstance());
      }
   }
}
