package dev.monayclient.modules;

import dev.monayclient.event.LifecycleHooks;
import dev.monayclient.module.ModuleManager;
import net.minecraft.client.MinecraftClient;

public final class ModulesHelper_5 {
   public static void registerModules(ModuleManager var0) {
      ItemESPModule var1 = new ItemESPModule();
      var0.register(var1);
      LifecycleHooks.field_2.register(var1x -> var1.draw(MinecraftClient.getInstance(), var1x.context()));
   }
}
