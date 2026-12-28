package dev.monayclient.mixin;

import dev.monayclient.input.KeyPressTracker;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.client.util.InputUtil.Type;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(KeyBinding.class)
public abstract class KeyBindingMixin implements KeyPressTracker {
   @Shadow
   private Key boundKey;

   @Shadow
   public abstract void setPressed(boolean var1);

   @Override
   public boolean isPhysicallyPressed() {
      long var1 = MinecraftClient.getInstance().getWindow().getHandle();
      int var3 = this.boundKey.getCode();
      if (var3 < 0) {
         return false;
      } else {
         return this.boundKey.getCategory() == Type.MOUSE
            ? GLFW.glfwGetMouseButton(var1, var3) == 1
            : this.boundKey.getCategory() == Type.KEYSYM && InputUtil.isKeyPressed(MinecraftClient.getInstance().getWindow(), var3);
      }
   }

   @Override
   public void syncPressedState() {
      this.setPressed(this.isPhysicallyPressed());
   }
}
