package dev.monayclient.mixin;

import dev.monayclient.event.EntityMoveEvent;
import dev.monayclient.event.Events;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class EntityMixin {
   @Inject(method = "changeLookDirection(DD)V", at = @At("HEAD"), require = 0)
   private void monay$observe(double var1, double var3, CallbackInfo var5) {
      Events.ENTITY_CHANGE_LOOK.dispatch(new EntityMoveEvent((Entity)(Object)this, var1, var3));
   }
}
