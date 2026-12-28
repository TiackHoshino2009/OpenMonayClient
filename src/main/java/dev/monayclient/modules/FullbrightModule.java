package dev.monayclient.modules;

import dev.monayclient.MonayClient;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;

public final class FullbrightModule extends Module {
   public FullbrightModule() {
      super("Fullbright", ModuleCategory.RENDER);
   }

   public static boolean fn_1() {
      return MonayClient.MODULES.all().stream().anyMatch(var0 -> var0 instanceof FullbrightModule && var0.enabled());
   }
}
