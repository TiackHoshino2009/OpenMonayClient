package dev.monayclient.mixin;

import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(MinecraftClient.class)
public interface MinecraftClientAccessor {
   @Accessor("itemUseCooldown")
   void setItemUseCooldown(int var1);

   @Accessor("itemUseCooldown")
   int getItemUseCooldown();

   @Invoker("doItemUse")
   void invokeDoItemUse();

   @Accessor("attackCooldown")
   int getAttackCooldown();

   @Accessor("attackCooldown")
   void setAttackCooldown(int var1);
}
