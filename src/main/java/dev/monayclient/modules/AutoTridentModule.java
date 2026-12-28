package dev.monayclient.modules;

import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

public final class AutoTridentModule extends Module {
   private final Setting<Double> chargeTicks = Settings.number("ChargeTicks", 10.0, 32.0, 12.0, 1.0);
   private final Setting<Double> riptideDelay = Settings.number("RiptideDelay", 1.0, 30.0, 2.0, 1.0);
   private int field_1;

   public AutoTridentModule() {
      super("AutoTrident", ModuleCategory.MISC);
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(this.chargeTicks, this.riptideDelay);
   }

   @Override
   protected void onDisable() {
      this.field_1 = 0;
   }

   @Override
   public void tick(MinecraftClient var1) {
      if (ActivateKeyGroup.fn_18(var1) && var1.options.useKey.isPressed()) {
         ClientPlayerEntity var2 = var1.player;
         ItemStack var3 = var2.getMainHandStack();
         if (var3.isOf(Items.TRIDENT)
            && var3.getDamage() < var3.getMaxDamage() - 1
            && var2.isTouchingWaterOrRain()
            && !(EnchantmentHelper.getTridentSpinAttackStrength(var3, var2) <= 0.0F)
            && !var2.getItemCooldownManager().isCoolingDown(Items.TRIDENT.getDefaultStack())) {
            if (this.field_1 > 0) {
               this.field_1--;
            } else {
               if (var2.isUsingItem()) {
                  if (var2.getActiveHand() == Hand.MAIN_HAND
                     && ItemStack.areItemsAndComponentsEqual(var2.getActiveItem(), var3)
                     && var2.getItemUseTime() >= this.chargeTicks.get()) {
                     var1.interactionManager.stopUsingItem(var2);
                     this.field_1 = this.riptideDelay.get().intValue();
                  }
               } else if (!var2.isUsingRiptide() && !var1.interactionManager.isBreakingBlock() && !RangeGroup.fn_17(var1)) {
                  var1.interactionManager.interactItem(var2, Hand.MAIN_HAND);
               }
            }
         }
      } else {
         this.field_1 = 0;
      }
   }
}
