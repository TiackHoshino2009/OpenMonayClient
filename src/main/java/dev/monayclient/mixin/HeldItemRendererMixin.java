package dev.monayclient.mixin;

import dev.monayclient.event.Events;
import dev.monayclient.modules.KnifeModule;
import dev.monayclient.modules.ModelPresetGroup;
import dev.monayclient.render.RenderHelper_8;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public abstract class HeldItemRendererMixin {
   @Inject(
      method = "renderFirstPersonItem(Lnet/minecraft/client/network/AbstractClientPlayerEntity;FFLnet/minecraft/util/Hand;FLnet/minecraft/item/ItemStack;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V",
      at = @At("HEAD"),
      cancellable = true,
      require = 1
   )
   private void monay$observe(
      AbstractClientPlayerEntity var1,
      float var2,
      float var3,
      Hand var4,
      float var5,
      ItemStack var6,
      float var7,
      MatrixStack var8,
      OrderedRenderCommandQueue var9,
      int var10,
      CallbackInfo var11
   ) {
      var8.push();
      ModelPresetGroup.fn_7(var1, var2, var4, var5, var6, var8);
      Events.HELD_ITEM_RENDER.dispatch(true);
      if (KnifeModule.field_1.enabled()
         && ModelPresetGroup.fn_1(var1)
         && (var6.isIn(ItemTags.SWORDS) || var6.isIn(ItemTags.AXES))
         && (!var1.isUsingItem() || var1.getActiveHand() != var4)) {
         RenderHelper_8.fn_1(var9, var8, false, (var7x, var8x) -> KnifeModule.fn_5(var1, var4, var6, var2, var5, var7, var7x, var8x, var10));
         var8.pop();
         var11.cancel();
      }
   }

   @Inject(
      method = "renderFirstPersonItem(Lnet/minecraft/client/network/AbstractClientPlayerEntity;FFLnet/minecraft/util/Hand;FLnet/minecraft/item/ItemStack;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V",
      at = @At("RETURN"),
      require = 1
   )
   private void monay$finish(
      AbstractClientPlayerEntity var1,
      float var2,
      float var3,
      Hand var4,
      float var5,
      ItemStack var6,
      float var7,
      MatrixStack var8,
      OrderedRenderCommandQueue var9,
      int var10,
      CallbackInfo var11
   ) {
      var8.pop();
   }
}
