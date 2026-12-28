package dev.monayclient.mixin;

import dev.monayclient.event.Events;
import dev.monayclient.gui.DropScreen;
import dev.monayclient.gui.SusEspScreen;
import dev.monayclient.modules.StreamerModeGroup;
import dev.monayclient.modules.WatermarkGroup;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.item.ItemStack;
import net.minecraft.scoreboard.ScoreboardObjective;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public abstract class InGameHudMixin {
   @Inject(
      method = "render(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V",
      at = @At("HEAD"),
      cancellable = true,
      require = 0
   )
   private void monay$hideInMenu(DrawContext var1, RenderTickCounter var2, CallbackInfo var3) {
      Screen var4 = MinecraftClient.getInstance().currentScreen;
      if (!(var4 instanceof SusEspScreen) && !(var4 instanceof DropScreen)) {
         StreamerModeGroup.fn_9(var1);
      } else {
         var3.cancel();
      }
   }

   @Inject(
      method = "renderScoreboardSidebar(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/scoreboard/ScoreboardObjective;)V",
      at = @At("HEAD"),
      cancellable = true,
      require = 1
   )
   private void monay$sidebar(DrawContext var1, ScoreboardObjective var2, CallbackInfo var3) {
      if (WatermarkGroup.fn_5() || StreamerModeGroup.fn_8(var1, var2)) {
         var3.cancel();
      }
   }

   @Redirect(
      method = "renderHotbarItem(Lnet/minecraft/client/gui/DrawContext;IILnet/minecraft/client/render/RenderTickCounter;Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/item/ItemStack;I)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/item/ItemStack;getBobbingAnimationTime()I")
   )
   private int monay$steady(ItemStack var1) {
      return WatermarkGroup.fn_7(var1) ? 0 : var1.getBobbingAnimationTime();
   }

   @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V", at = @At("TAIL"), require = 0)
   private void monay$render(CallbackInfo var1) {
      Events.IN_GAME_HUD.dispatch(true);
   }
}
