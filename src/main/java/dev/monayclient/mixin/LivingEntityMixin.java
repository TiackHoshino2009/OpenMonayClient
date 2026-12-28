package dev.monayclient.mixin;

import dev.monayclient.event.Events;
import dev.monayclient.event.SwingDurationEvent;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
   @Inject(method = "getHandSwingDuration()I", at = @At("RETURN"), cancellable = true, require = 0)
   private void monay$getHandSwingDuration(CallbackInfoReturnable<Integer> var1) {
      LivingEntity var2 = (LivingEntity)(Object)this;
      Events.HAND_SWING_ENTITY.dispatch(var2);
      SwingDurationEvent var3 = new SwingDurationEvent(var2, (Integer)var1.getReturnValue());
      Events.HAND_SWING_DURATION.dispatch(var3);
      if (var3.duration() != (Integer)var1.getReturnValue()) {
         var1.setReturnValue(var3.duration());
      }
   }
}
