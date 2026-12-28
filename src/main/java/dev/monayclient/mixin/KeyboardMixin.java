package dev.monayclient.mixin;

import dev.monayclient.event.Events;
import dev.monayclient.event.KeyEvent;
import net.minecraft.client.Keyboard;
import net.minecraft.client.input.KeyInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Keyboard.class)
public abstract class KeyboardMixin {
   @Inject(method = "onKey(JILnet/minecraft/client/input/KeyInput;)V", at = @At("HEAD"), require = 0)
   private void monay$onKey(long var1, int var3, KeyInput var4, CallbackInfo var5) {
      int var6 = var4.key();
      int var7 = var4.scancode();
      int var8 = var4.modifiers();
      if (var6 >= 0) {
         Events.KEY_INPUT.dispatch(new KeyEvent(var1, var6, var7, var3, var8));
      }
   }
}
