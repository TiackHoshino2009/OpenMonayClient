package dev.monayclient.modules;

import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import net.minecraft.client.MinecraftClient;

public final class AutoWalkModule extends Module {
   private boolean field_1;

   public AutoWalkModule() {
      super("AutoWalk", ModuleCategory.MOVEMENT);
   }

   @Override
   public void tick(MinecraftClient var1) {
      if (var1.player != null && var1.currentScreen == null && !AutoBaseMineModule.fn_4() && !AutoBaseMineModule.fn_6(var1) && !AutoBuildModule.fn_4()) {
         if (!var1.options.forwardKey.isPressed()) {
            var1.options.forwardKey.setPressed(true);
            this.field_1 = true;
         }
      } else {
         this.fn_1(var1);
      }
   }

   private void fn_1(MinecraftClient var1) {
      if (this.field_1) {
         var1.options.forwardKey.setPressed(false);
         this.field_1 = false;
      }
   }

   @Override
   protected void onDisable() {
      this.fn_1(MinecraftClient.getInstance());
   }
}
