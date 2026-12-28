package dev.monayclient.mixin;

import dev.monayclient.event.Events;
import dev.monayclient.modules.AutoBaseMineModule;
import dev.monayclient.modules.ModulesHelper_15;
import dev.monayclient.modules.ModulesHelper_8;
import dev.monayclient.modules.StreamerModeGroup;
import dev.monayclient.modules.WatermarkGroup;
import java.util.Optional;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MinecraftClient.class)
public abstract class MinecraftClientMixin {
   @Inject(method = "hasOutline(Lnet/minecraft/entity/Entity;)Z", at = @At("RETURN"), cancellable = true)
   private void monay$glow(Entity var1, CallbackInfoReturnable<Boolean> var2) {
      if (!(Boolean)var2.getReturnValue() && WatermarkGroup.fn_9(var1)) {
         var2.setReturnValue(true);
      }
   }

   @Inject(method = "getWindowTitle()Ljava/lang/String;", at = @At("HEAD"), cancellable = true, require = 1)
   private void monay$blank(CallbackInfoReturnable<String> var1) {
      if (StreamerModeGroup.fn_1()) {
         var1.setReturnValue("");
      }
   }

   @Inject(method = "doAttack()Z", at = @At("HEAD"), cancellable = true)
   private void monay$aim(CallbackInfoReturnable<Boolean> var1) {
      if (AutoBaseMineModule.fn_20((MinecraftClient)(Object)this, false)) {
         var1.setReturnValue(false);
      } else {
         if (ModulesHelper_8.fn_5((MinecraftClient)(Object)this)) {
            var1.setReturnValue(true);
         }
      }
   }

   @Inject(method = "doItemUse()V", at = @At("HEAD"), cancellable = true)
   private void monay$use(CallbackInfo var1) {
      if (WatermarkGroup.fn_11((MinecraftClient)(Object)this)) {
         var1.cancel();
      } else if (!AutoBaseMineModule.fn_20((MinecraftClient)(Object)this, true) && !ModulesHelper_15.fn_6((MinecraftClient)(Object)this)) {
         if (ModulesHelper_8.fn_6((MinecraftClient)(Object)this)) {
            var1.cancel();
         }
      } else {
         var1.cancel();
      }
   }

   @Inject(method = "tick()V", at = @At("HEAD"), require = 0)
   private void monay$tick(CallbackInfo var1) {
      Events.CLIENT_TICK.dispatch(true);
   }

   @Inject(method = "handleBlockBreaking(Z)V", at = @At("HEAD"), cancellable = true)
   private void monay$holdTunnel(boolean var1, CallbackInfo var2) {
      if (AutoBaseMineModule.fn_6((MinecraftClient)(Object)this)
         || !var1 && (WatermarkGroup.fn_4() || ModulesHelper_15.fn_2() || AutoBaseMineModule.fn_4() || ModulesHelper_8.fn_1())) {
         var2.cancel();
      }
   }

   @Inject(method = "doItemUse()V", at = @At("RETURN"), require = 0)
   private void monay$doItemUse(CallbackInfo var1) {
      Events.AFTER_ITEM_USE.dispatch(true);
   }

   @Inject(method = "setScreen(Lnet/minecraft/client/gui/screen/Screen;)V", at = @At("HEAD"), cancellable = true, require = 1)
   private void monay$setScreen(Screen var1, CallbackInfo var2) {
      if (StreamerModeGroup.fn_4(var1)) {
         var2.cancel();
      } else {
         Events.SET_SCREEN.dispatch(Optional.ofNullable(var1));
      }
   }

   @Inject(method = "stop()V", at = @At("HEAD"), require = 0)
   private void monay$stop(CallbackInfo var1) {
      Events.CLIENT_STOP.dispatch(true);
   }
}
