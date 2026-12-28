package dev.monayclient.modules;

import dev.monayclient.event.EventHandler;
import dev.monayclient.mixin.MinecraftClientAccessor;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;

public final class FastXPModule extends Module {
   private final Setting<Double> xPInterval = Settings.number("XPInterval", 1.0, 4.0, 2.0, 1.0);
   private final Setting<Boolean> aimDown = Settings.bool("Aim down", false);
   private static FastXPModule field_1;

   public FastXPModule() {
      super("FastXP", ModuleCategory.COMBAT);
      field_1 = this;
   }

   static boolean fn_1() {
      return field_1 != null && field_1.enabled();
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(this.xPInterval, this.aimDown);
   }

   @EventHandler
   public void afterUse(Boolean var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (fn_1()
         && ActivateKeyGroup.fn_18(var2)
         && var2.options.useKey.isPressed()
         && !var2.player.isUsingItem()
         && var2.player.getMainHandStack().isOf(Items.EXPERIENCE_BOTTLE)
         && (!this.aimDown.get() || !(var2.player.getPitch() < 55.0F))) {
         MinecraftClientAccessor var3 = (MinecraftClientAccessor)var2;
         if (var3.getItemUseCooldown() > this.xPInterval.get()) {
            var3.setItemUseCooldown(this.xPInterval.get().intValue());
         }
      }
   }
}
