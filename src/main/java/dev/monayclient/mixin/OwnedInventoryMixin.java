package dev.monayclient.mixin;

import dev.monayclient.modules.ModulesHelper_34;
import dev.monayclient.modules.WorkRadiusGroup;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(HandledScreen.class)
public abstract class OwnedInventoryMixin {
   @Inject(method = "mouseClicked(Lnet/minecraft/client/gui/Click;Z)Z", at = @At("HEAD"))
   private void monay$takeOverClick(Click var1, boolean var2, CallbackInfoReturnable<Boolean> var3) {
      this.monay$takeOver();
   }

   @Inject(method = "keyPressed(Lnet/minecraft/client/input/KeyInput;)Z", at = @At("HEAD"))
   private void monay$takeOverKey(KeyInput var1, CallbackInfoReturnable<Boolean> var2) {
      GameOptions var3 = MinecraftClient.getInstance().options;
      if (var3.dropKey.matchesKey(var1) || var3.swapHandsKey.matchesKey(var1)) {
         this.monay$takeOver();
      }

      for (KeyBinding var7 : var3.hotbarKeys) {
         if (var7.matchesKey(var1)) {
            this.monay$takeOver();
            break;
         }
      }
   }

   @Inject(method = "drawSlot(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/screen/slot/Slot;II)V", at = @At("TAIL"))
   private void monay$mark(DrawContext var1, Slot var2, int var3, int var4, CallbackInfo var5) {
      if (ModulesHelper_34.fn_7(var2.id)) {
         int var6 = var2.x;
         int var7 = var2.y;
         var1.fill(var6 - 1, var7 - 1, var6 + 17, var7 + 17, 1431306186);
         var1.fill(var6, var7 + 15, var6 + 16, var7 + 16, -13235);
      }
   }

   @Unique
   private void monay$takeOver() {
      Screen var1 = MinecraftClient.getInstance().currentScreen;
      if ((Object)this == var1) {
         ModulesHelper_34.fn_8();
         if (var1 instanceof GenericContainerScreen) {
            WorkRadiusGroup.fn_2();
         }
      }
   }
}
