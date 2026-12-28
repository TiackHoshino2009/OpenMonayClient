package dev.monayclient.mixin;

import dev.monayclient.modules.ModelPresetGroup;
import dev.monayclient.render.RenderHelper_5;
import dev.monayclient.render.RenderHelper_8;
import net.minecraft.client.model.Model;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.command.ModelCommandRenderer.CrumblingOverlayCommand;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(LivingEntityRenderer.class)
abstract class StyleModelMixin {
   @Redirect(
      method = "render(Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/RenderLayer;IIILnet/minecraft/client/texture/Sprite;ILnet/minecraft/client/render/command/ModelCommandRenderer$CrumblingOverlayCommand;)V"
      ),
      require = 1
   )
   private void monay$avatar(
      OrderedRenderCommandQueue var1,
      Model var2,
      Object var3,
      MatrixStack var4,
      RenderLayer var5,
      int var6,
      int var7,
      int var8,
      Sprite var9,
      int var10,
      CrumblingOverlayCommand var11
   ) {
      if (var3 instanceof PlayerEntityRenderState var12 && var2 instanceof PlayerEntityModel var13 && ModelPresetGroup.fn_3(ModelPresetGroup.fn_2(var12))) {
         RenderHelper_8.fn_1(var1, var4, false, (var4x, var5x) -> {
            var13.setAngles(var12);
            RenderHelper_5.fn_9(var4x, var5x, var13, ModelPresetGroup.modelPreset.get(), var6, var7, var12.age);
         });
      } else {
         var1.submitModel(var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
      }
   }
}
