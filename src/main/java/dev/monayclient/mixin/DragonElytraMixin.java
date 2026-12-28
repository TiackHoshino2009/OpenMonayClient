package dev.monayclient.mixin;

import dev.monayclient.modules.DragonElytraModule;
import dev.monayclient.modules.ModelPresetGroup;
import dev.monayclient.render.RenderHelper_8;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.feature.ElytraFeatureRenderer;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ElytraFeatureRenderer.class)
abstract class DragonElytraMixin {
   @Inject(
      method = "render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;ILnet/minecraft/client/render/entity/state/BipedEntityRenderState;FF)V",
      at = @At("HEAD"),
      cancellable = true,
      require = 1
   )
   private void monay$wings(MatrixStack var1, OrderedRenderCommandQueue var2, int var3, BipedEntityRenderState var4, float var5, float var6, CallbackInfo var7) {
      ClientPlayerEntity var8 = ModelPresetGroup.fn_2(var4);
      if (var8 != null && DragonElytraModule.field_1.applies(var8)) {
         RenderHelper_8.fn_1(var2, var1, true, (var3x, var4x) -> DragonElytraModule.field_1.draw(var3x, var4x, var3, var8, var4.age - var8.age));
         var7.cancel();
      }
   }
}
