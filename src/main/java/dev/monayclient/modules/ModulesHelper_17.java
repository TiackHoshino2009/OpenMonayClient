package dev.monayclient.modules;

import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.setting.Setting;
import java.util.List;

final class ModulesHelper_17 extends Module {
   final List<Setting<?>> field_1;

   ModulesHelper_17(String var1, Setting<?>... var2) {
      super(var1, ModuleCategory.COMBAT);
      this.field_1 = List.of(var2);
   }

   @Override
   public List<Setting<?>> settings() {
      return this.field_1;
   }

   @Override
   protected void onDisable() {
      if (ImpactColorGroup.field_1 != null) {
         ImpactColorGroup.field_1.fn_3(this);
      }
   }
}
