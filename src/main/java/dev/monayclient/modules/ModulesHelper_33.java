package dev.monayclient.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

final class ModulesHelper_33 {
   static boolean fn_1(ItemStack var0) {
      if (!var0.isOf(Items.SPLASH_POTION)) {
         return false;
      }

      PotionContentsComponent var1 = (PotionContentsComponent)var0.get(DataComponentTypes.POTION_CONTENTS);
      if (var1 == null) {
         return false;
      }

      boolean var2 = false;

      for (StatusEffectInstance var4 : var1.getEffects()) {
         if (var4.getEffectType().equals(StatusEffects.INSTANT_HEALTH)) {
            var2 = true;
         } else if (!((StatusEffect)var4.getEffectType().value()).isBeneficial()) {
            return false;
         }
      }

      return var2;
   }

   static void fn_2(ActivateKeyGroup var0, MinecraftClient var1) {
      ClientPlayerEntity var2 = var1.player;
      if (!(var2.getHealth() + var2.getAbsorptionAmount() > var0.val("Health"))
         && !(var2.getHealth() >= var2.getMaxHealth())
         && (!var0.flag("GroundOnly") || var2.isOnGround())
         && !var2.getItemCooldownManager().isCoolingDown(Items.SPLASH_POTION.getDefaultStack())
         && !ActivateKeyGroup.fn_1()
         && !ModulesHelper_18.fn_2()
         && !var1.interactionManager.isBreakingBlock()) {
         int var3 = ModulesHelper_32.fn_15(var1, ModulesHelper_33::fn_1);
         if (var3 < 0) {
            var0.stop();
         } else if (!(var2.getPitch() < 70.0F)) {
            ModulesHelper_32.fn_18(var1, var0, var3, null);
            var0.stop();
         }
      } else {
         var0.stop();
      }
   }
}
