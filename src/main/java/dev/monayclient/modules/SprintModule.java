package dev.monayclient.modules;

import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import net.minecraft.client.MinecraftClient;

public final class SprintModule extends Module {
   public SprintModule() {
      super("Sprint", ModuleCategory.MOVEMENT);
   }

   @Override
   public void tick(MinecraftClient var1) {
      if (!AutoBaseMineModule.fn_1() && var1.player != null && var1.currentScreen == null && var1.player.forwardSpeed > 0.0F) {
         var1.player.setSprinting(true);
      }
   }
}
