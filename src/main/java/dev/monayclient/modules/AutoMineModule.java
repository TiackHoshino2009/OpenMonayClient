package dev.monayclient.modules;

import dev.monayclient.MonayClient;
import dev.monayclient.input.RotationController;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;

public final class AutoMineModule extends Module {
   private ClientWorld field_1;

   public AutoMineModule() {
      super("AutoMine", ModuleCategory.MISC);
   }

   @Override
   public void tick(MinecraftClient var1) {
      if (!AutoBuildModule.fn_4() && !AutoBaseMineModule.fn_4() && !AutoBaseMineModule.fn_6(var1)) {
         if (var1.world != null
            && var1.player != null
            && var1.interactionManager != null
            && var1.currentScreen == null
            && var1.player.isAlive()
            && !var1.player.isSpectator()) {
            if (this.field_1 != null && this.field_1 != var1.world) {
               this.fn_1(var1);
            }

            for (Module var3 : MonayClient.MODULES.all()) {
               if (var3 instanceof AutoEatModule var4 && var4.enabled() && var4.field_1) {
                  this.fn_1(var1);
                  return;
               }
            }

            if (!var1.player.isUsingItem() && !var1.options.attackKey.isPressed()) {
               this.field_1 = var1.world;
               RotationController.fn_7(true, false);
            } else {
               this.fn_1(var1);
            }
         } else {
            this.fn_1(var1);
         }
      } else {
         if (this.field_1 != null) {
            this.fn_1(var1);
         }
      }
   }

   private void fn_1(MinecraftClient var1) {
      if (this.field_1 != null && this.field_1 == var1.world && var1.interactionManager != null) {
         var1.interactionManager.cancelBlockBreaking();
      }

      this.field_1 = null;
   }

   @Override
   protected void onDisable() {
      this.fn_1(MinecraftClient.getInstance());
   }
}
