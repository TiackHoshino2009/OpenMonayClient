package dev.monayclient.render;

import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public final class RenderHelper_8 {
   static final Identifier field_1 = Identifier.of("monayclient", "textures/gui/monay.png");

   RenderHelper_8() {
   }

   public static void fn_1(OrderedRenderCommandQueue var0, MatrixStack var1, boolean var2, RenderHelper_4 var3) {
      RenderLayer var4 = var2 ? RenderLayers.entityTranslucent(field_1) : RenderLayers.entityCutoutNoCull(field_1);
      var0.submitCustom(var1, var4, (var1x, var2x) -> {
         MatrixStack var3x = new MatrixStack();
         var3x.peek().copy(var1x);
         var3.render(var3x, var1xx -> var2x);
      });
   }
}
