package dev.monayclient.mixin;

import dev.monayclient.event.BlockBreakEvent;
import dev.monayclient.event.Events;
import dev.monayclient.modules.AutoToolModule;
import dev.monayclient.modules.ModulesHelper_16;
import dev.monayclient.modules.ModulesHelper_8;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerInteractionManager.class)
public abstract class ClientPlayerInteractionManagerMixin {
   @Inject(
      method = "interactBlock(Lnet/minecraft/client/network/ClientPlayerEntity;Lnet/minecraft/util/Hand;Lnet/minecraft/util/hit/BlockHitResult;)Lnet/minecraft/util/ActionResult;",
      at = @At("HEAD"),
      require = 1
   )
   private void monay$beforeBlock(ClientPlayerEntity var1, Hand var2, BlockHitResult var3, CallbackInfoReturnable<ActionResult> var4) {
      ModulesHelper_16.fn_6(var1, var2, var3);
   }

   @Inject(
      method = "interactBlock(Lnet/minecraft/client/network/ClientPlayerEntity;Lnet/minecraft/util/Hand;Lnet/minecraft/util/hit/BlockHitResult;)Lnet/minecraft/util/ActionResult;",
      at = @At("RETURN"),
      require = 1
   )
   private void monay$afterBlock(ClientPlayerEntity var1, Hand var2, BlockHitResult var3, CallbackInfoReturnable<ActionResult> var4) {
      ModulesHelper_16.fn_7(((ActionResult)var4.getReturnValue()).isAccepted());
   }

   @Inject(method = "attackEntity(Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/entity/Entity;)V", at = @At("RETURN"))
   private void monay$afterHit(PlayerEntity var1, Entity var2, CallbackInfo var3) {
      MinecraftClient var4 = MinecraftClient.getInstance();
      if (var4.player == var1) {
         ModulesHelper_8.fn_4(var4, var2);
      }
   }

   @Inject(method = "attackBlock(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/Direction;)Z", at = @At("HEAD"), cancellable = true)
   private void monay$observe(BlockPos var1, Direction var2, CallbackInfoReturnable<Boolean> var3) {
      if (!AutoToolModule.fn_8(var1)) {
         var3.setReturnValue(false);
      } else {
         Events.BLOCK_INTERACT.dispatch(new BlockBreakEvent(var1, var2));
      }
   }

   @Inject(
      method = "updateBlockBreakingProgress(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/Direction;)Z",
      at = @At("HEAD"),
      cancellable = true
   )
   private void monay$progress(BlockPos var1, Direction var2, CallbackInfoReturnable<Boolean> var3) {
      if (!AutoToolModule.fn_8(var1)) {
         var3.setReturnValue(false);
      }
   }
}
