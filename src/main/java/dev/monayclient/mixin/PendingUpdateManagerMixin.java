package dev.monayclient.mixin;

import dev.monayclient.modules.ModulesHelper_16;
import net.minecraft.client.network.PendingUpdateManager;
import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PendingUpdateManager.class)
public abstract class PendingUpdateManagerMixin {
   @Inject(method = "incrementSequence()Lnet/minecraft/client/network/PendingUpdateManager;", at = @At("RETURN"), require = 1)
   private void monay$sequence(CallbackInfoReturnable<PendingUpdateManager> var1) {
      ModulesHelper_16.fn_5(((PendingUpdateManager)var1.getReturnValue()).getSequence());
   }

   @Inject(method = "processPendingUpdates(ILnet/minecraft/client/world/ClientWorld;)V", at = @At("RETURN"), require = 1)
   private void monay$confirmed(int var1, ClientWorld var2, CallbackInfo var3) {
      ModulesHelper_16.fn_8(var2, var1);
   }
}
