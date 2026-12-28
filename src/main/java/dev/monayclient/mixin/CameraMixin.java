package dev.monayclient.mixin;

import dev.monayclient.MonayClient;
import dev.monayclient.event.Events;
import dev.monayclient.event.RotationOverrideEvent;
import dev.monayclient.module.Module;
import dev.monayclient.modules.AutoBaseMineModule;
import dev.monayclient.modules.FreeLookModule;
import dev.monayclient.modules.FreecamModule;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(Camera.class)
public abstract class CameraMixin {
   @Shadow
   protected abstract void setPos(double var1, double var3, double var5);

   @Shadow
   protected abstract void setRotation(float var1, float var2);

   @Inject(method = "update(Lnet/minecraft/world/World;Lnet/minecraft/entity/Entity;ZZF)V", at = @At("TAIL"), require = 0)
   private void monay$freecam(World var1, Entity var2, boolean var3, boolean var4, float var5, CallbackInfo var6) {
      FreecamModule var7 = FreecamModule.fn_3();
      if (var7 != null) {
         Vec3d var8 = var7.position(var5);
         this.setPos(var8.x, var8.y, var8.z);
         this.setRotation(var7.yaw(), var7.pitch());
      }
   }

   @ModifyArgs(
      method = "update(Lnet/minecraft/world/World;Lnet/minecraft/entity/Entity;ZZF)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/Camera;setRotation(FF)V"),
      require = 0
   )
   private void monay$rotation(Args var1, World var2, Entity var3, boolean var4, boolean var5, float var6) {
      RotationOverrideEvent var7 = new RotationOverrideEvent((Float)var1.get(0), (Float)var1.get(1), var6, var4, var5);
      AutoBaseMineModule.fn_2(var3, var7);
      Events.CAMERA_ROTATION.dispatch(var7);
      if (var7.overridden()) {
         var1.set(0, var7.yaw());
         var1.set(1, var7.pitch());
      }
   }

   @Inject(method = "update(Lnet/minecraft/world/World;Lnet/minecraft/entity/Entity;ZZF)V", at = @At("TAIL"), require = 0)
   private void monay$update(World var1, Entity var2, boolean var3, boolean var4, float var5, CallbackInfo var6) {
      Events.CAMERA_UPDATE.dispatch(var5);
   }

   @Inject(method = "clipToSpace(F)F", at = @At("HEAD"), cancellable = true, require = 0)
   private void monay$freeLookClip(float var1, CallbackInfoReturnable<Float> var2) {
      for (Module var4 : MonayClient.MODULES.all()) {
         if (var4 instanceof FreeLookModule var5 && var5.enabled() && var5.lookThroughWalls.get()) {
            var2.setReturnValue(var1);
            return;
         }
      }
   }
}
