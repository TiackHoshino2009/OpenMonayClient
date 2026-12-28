package dev.monayclient.modules;

import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.setting.Setting;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.DeathScreen;

public final class AutoRespawnModule extends Module {
   public final Setting<Integer> delayTicks = new Setting<>("Delay ticks", 20, var0 -> Math.max(0, Math.min(100, var0))).range(0.0, 100.0);
   private int field_1;

   public AutoRespawnModule() {
      super("AutoRespawn", ModuleCategory.MISC);
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(this.delayTicks);
   }

   @Override
   protected void onDisable() {
      this.field_1 = 0;
   }

   @Override
   public void tick(MinecraftClient var1) {
      if (var1.player != null && var1.currentScreen instanceof DeathScreen) {
         if (this.field_1++ >= this.delayTicks.get()) {
            this.field_1 = 0;
            var1.player.requestRespawn();
            var1.setScreen(null);
         }
      } else {
         this.field_1 = 0;
      }
   }
}
