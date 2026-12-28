package dev.monayclient.modules;

import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.setting.Setting;
import java.util.List;
import net.minecraft.client.MinecraftClient;

public final class NameProtectModule extends Module {
   private static NameProtectModule field_1;
   public final Setting<String> fakeName = new Setting<>("FakeName", "Player", var0 -> var0.isBlank() ? "Player" : var0.trim());
   public final Setting<Boolean> hideOthersNames = new Setting<>("HideOthersNames", false, var0 -> var0);

   public NameProtectModule() {
      super("NameProtect", ModuleCategory.MISC);
      field_1 = this;
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(this.fakeName, this.hideOthersNames);
   }

   public String getFakeName() {
      return this.fakeName.get();
   }

   public boolean hideOthers() {
      return this.hideOthersNames.get();
   }

   public static boolean fn_1() {
      return field_1 != null && field_1.enabled() && field_1.hideOthers();
   }

   public static String fn_2(String var0) {
      if (var0 != null && field_1 != null && field_1.enabled()) {
         String var1 = MinecraftClient.getInstance().getSession().getUsername();
         return var1 != null && !var1.isEmpty() ? var0.replace(var1, field_1.getFakeName()) : var0;
      } else {
         return var0;
      }
   }
}
