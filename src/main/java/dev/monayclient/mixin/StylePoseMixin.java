package dev.monayclient.mixin;

import dev.monayclient.modules.ModelPresetGroup;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntityModel.class)
abstract class StylePoseMixin {
   @Inject(method = "setAngles(Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;)V", at = @At("TAIL"), require = 1)
   private void monay$pose(PlayerEntityRenderState var1, CallbackInfo var2) {
      ClientPlayerEntity var3 = ModelPresetGroup.fn_2(var1);
      if (var3 != null) {
         ModelPresetGroup.fn_6((PlayerEntityModel)(Object)this, var3, var1.limbSwingAnimationProgress, var1.limbSwingAmplitude, var1.age);
      }
   }
}
