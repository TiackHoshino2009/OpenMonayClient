package dev.monayclient.modules;

import dev.monayclient.event.EventHandler;
import dev.monayclient.event.SwingDurationEvent;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.List;
import net.minecraft.client.MinecraftClient;

public final class SwingSpeedModule extends Module {
   public final Setting<Double> speed = Settings.number("Speed", 1.0, 20.0, 15.0, 1.0);

   public SwingSpeedModule() {
      super("SwingSpeed", ModuleCategory.RENDER);
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(this.speed);
   }

   @Override
   protected void onEnable() {
   }

   @Override
   protected void onDisable() {
   }

   public int getSwingDuration() {
      return 21 - this.speed.get().intValue();
   }

   @EventHandler
   public void swing(SwingDurationEvent var1) {
      if (this.enabled() && var1.field_1 == MinecraftClient.getInstance().player) {
         var1.setDuration(this.getSwingDuration());
      }
   }
}
