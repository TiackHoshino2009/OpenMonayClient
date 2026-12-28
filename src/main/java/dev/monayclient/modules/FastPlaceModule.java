package dev.monayclient.modules;

import dev.monayclient.event.EventHandler;
import dev.monayclient.mixin.MinecraftClientAccessor;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.RangedWeaponItem;

public final class FastPlaceModule extends Module {
   private final Setting<Boolean> onlyXP = Settings.bool("OnlyXP", false);
   private final Setting<Boolean> blocks = Settings.bool("Blocks", true);
   private final Setting<Boolean> items = Settings.bool("Items", true);
   private final Setting<Double> delay = Settings.number("Delay", 0.0, 10.0, 0.0, 1.0);
   private static FastPlaceModule field_1;

   public FastPlaceModule() {
      super("FastPlace", ModuleCategory.MISC);
      field_1 = this;
   }

   static boolean fn_1() {
      return CheckTabGroup.fn_11() || field_1 != null && field_1.enabled() && field_1.blocks.get() && !field_1.onlyXP.get();
   }

   static boolean fn_2(MinecraftClient var0) {
      if (fn_1() && ModulesHelper_16.fn_9(var0)) {
         ItemStack var1 = var0.player.getMainHandStack();
         ItemStack var2 = var0.player.getOffHandStack();
         return var1.getItem() instanceof BlockItem || var1.isEmpty() && var2.getItem() instanceof BlockItem;
      } else {
         return false;
      }
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(this.onlyXP, this.blocks, this.items, this.delay);
   }

   private boolean fn_3(ItemStack var1) {
      return var1.get(DataComponentTypes.FOOD) != null
         || var1.isOf(Items.RESPAWN_ANCHOR)
         || var1.isOf(Items.GLOWSTONE)
         || var1.getItem() instanceof RangedWeaponItem;
   }

   @EventHandler
   public void afterUse(Boolean var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (this.enabled() && var2.player != null && var2.world != null && var2.currentScreen == null) {
         ItemStack var3 = var2.player.getMainHandStack();
         ItemStack var4 = var2.player.getOffHandStack();
         if ((!var3.isEmpty() || !var4.isEmpty()) && !var2.player.isUsingItem() && !ActivateKeyGroup.fn_17(var2)) {
            if (!FastXPModule.fn_1() || !var3.isOf(Items.EXPERIENCE_BOTTLE)) {
               if (this.onlyXP.get()) {
                  if (!var3.isOf(Items.EXPERIENCE_BOTTLE) && !var4.isOf(Items.EXPERIENCE_BOTTLE)) {
                     return;
                  }
               } else if (!(var3.getItem() instanceof BlockItem) && !(var4.getItem() instanceof BlockItem)) {
                  if (!this.items.get()) {
                     return;
                  }
               } else if (!this.blocks.get()) {
                  return;
               }

               if (!this.fn_3(var3) && !this.fn_3(var4)) {
                  ((MinecraftClientAccessor)var2)
                     .setItemUseCooldown(
                        !(var3.getItem() instanceof BlockItem) && !(var4.getItem() instanceof BlockItem)
                           ? this.delay.get().intValue()
                           : Math.max(1, this.delay.get().intValue())
                     );
               }
            }
         }
      }
   }
}
