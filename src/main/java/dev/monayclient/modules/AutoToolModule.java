package dev.monayclient.modules;

import dev.monayclient.mixin.ClientPlayerInteractionManagerAccessor;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.List;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.math.BlockPos;

public final class AutoToolModule extends Module {
   private final Setting<SpeedFortuneEnum> preference = Settings.enumValue("Preference", SpeedFortuneEnum.Speed);
   private final Setting<Boolean> switchBack = Settings.bool("SwitchBack", true);
   private final Setting<Boolean> antiBreak = Settings.bool("AntiBreak", true);
   private final Setting<Double> antiBreakPercentage = Settings.number("AntiBreakPercentage", 1.0, 100.0, 5.0, 1.0);
   private final Setting<Double> returnDelay = Settings.number("ReturnDelay", 0.0, 20.0, 2.0, 1.0);
   private final List<Setting<?>> field_1 = List.of(this.preference, this.switchBack, this.returnDelay, this.antiBreak, this.antiBreakPercentage);
   private ClientPlayerEntity field_2;
   private ClientWorld field_3;
   private int field_4 = -1;
   private int field_5 = -1;
   private int field_6;
   private boolean field_7;
   private static AutoToolModule field_8;

   public AutoToolModule() {
      super("AutoTool", ModuleCategory.MISC);
      field_8 = this;
   }

   @Override
   public List<Setting<?>> settings() {
      return this.field_1;
   }

   private boolean fn_1(ItemStack var1) {
      return this.antiBreak.get()
         && var1.isDamageable()
         && (var1.getMaxDamage() - var1.getDamage()) * 100.0 <= var1.getMaxDamage() * this.antiBreakPercentage.get();
   }

   private double fn_2(MinecraftClient var1, ItemStack var2, BlockState var3) {
      if (!var2.isEmpty() && !this.fn_1(var2)) {
         double var4 = var2.getMiningSpeedMultiplier(var3);
         boolean var6 = var2.isIn(ItemTags.SWORDS) && (var3.isOf(Blocks.BAMBOO) || var3.isOf(Blocks.BAMBOO_SAPLING));
         if (var3.isToolRequired() && !var2.isSuitableFor(var3)) {
            return -1.0;
         }

         if (var4 <= 1.0 && !var6 && !var2.isSuitableFor(var3)) {
            return -1.0;
         }

         if (var6) {
            var4 = Math.max(1000.0, var4);
         }

         Registry<net.minecraft.enchantment.Enchantment> var7 = var1.world.getRegistryManager().getOrThrow(RegistryKeys.ENCHANTMENT);
         if (var4 > 1.0) {
            int var8 = var7.getOptional(Enchantments.EFFICIENCY).map(var1x -> EnchantmentHelper.getLevel(var1x, var2)).orElse(0);
            if (var8 > 0) {
               var4 += var8 * var8 + 1;
            }
         }

         if (this.preference.get() != SpeedFortuneEnum.Speed) {
            RegistryKey<net.minecraft.enchantment.Enchantment> var9 = this.preference.get() == SpeedFortuneEnum.Fortune ? Enchantments.FORTUNE : Enchantments.SILK_TOUCH;
            var4 += var7.getOptional(var9).map(var1x -> EnchantmentHelper.getLevel(var1x, var2)).orElse(0) * 2048;
         }

         return var4;
      } else {
         return -1.0;
      }
   }

   private static boolean fn_3(MinecraftClient var0) {
      return var0.world != null
         && var0.player != null
         && var0.interactionManager != null
         && var0.currentScreen == null
         && var0.player.isAlive()
         && !var0.player.isSpectator()
         && !var0.interactionManager.getCurrentGameMode().isCreative()
         && !var0.player.isUsingItem();
   }

   private static void fn_4(MinecraftClient var0, int var1) {
      var0.player.getInventory().setSelectedSlot(var1);
      if (var0.interactionManager instanceof ClientPlayerInteractionManagerAccessor var2) {
         var2.syncSlot();
      }
   }

   private void fn_5() {
      this.field_2 = null;
      this.field_3 = null;
      this.field_5 = this.field_4 = -1;
      this.field_6 = 0;
      this.field_7 = false;
   }

   private void fn_6(MinecraftClient var1) {
      if (this.switchBack.get()
         && this.field_2 != null
         && this.field_2 == var1.player
         && this.field_3 == var1.world
         && this.field_4 >= 0
         && this.field_2.getInventory().getSelectedSlot() == this.field_5
         && var1.interactionManager != null) {
         fn_4(var1, this.field_4);
      }

      this.fn_5();
   }

   private void fn_7(MinecraftClient var1) {
      if (this.field_2 != var1.player || this.field_3 != var1.world) {
         this.fn_5();
         this.field_2 = var1.player;
         this.field_3 = var1.world;
      }

      if (this.field_5 >= 0 && this.field_2.getInventory().getSelectedSlot() != this.field_5) {
         this.field_5 = this.field_4 = -1;
         this.field_7 = true;
      }
   }

   public static boolean fn_8(BlockPos var0) {
      AutoToolModule var1 = field_8;
      if (AutoBaseMineModule.fn_4()) {
         return true;
      } else if (var1 != null && var1.enabled()) {
         MinecraftClient var2 = MinecraftClient.getInstance();
         return !fn_3(var2) ? true : var1.fn_9(var2, var0);
      } else {
         return true;
      }
   }

   private boolean fn_9(MinecraftClient var1, BlockPos var2) {
      this.fn_7(var1);
      this.field_6 = 0;
      BlockState var3 = var1.world.getBlockState(var2);
      if (!var3.isAir() && !(var3.getHardness(var1.world, var2) < 0.0F)) {
         PlayerInventory var4 = this.field_2.getInventory();
         if (!this.field_7) {
            int var5 = var4.getSelectedSlot();
            double var6 = this.fn_2(var1, var4.getStack(var5), var3);

            for (int var8 = 0; var8 < 9; var8++) {
               if (var8 != var4.getSelectedSlot()) {
                  double var9 = this.fn_2(var1, var4.getStack(var8), var3);
                  if (var9 > var6) {
                     var6 = var9;
                     var5 = var8;
                  }
               }
            }

            if (var6 < 0.0 && this.field_4 >= 0 && this.switchBack.get() && !this.fn_1(var4.getStack(this.field_4))) {
               var5 = this.field_4;
            }

            if (var5 != var4.getSelectedSlot()) {
               if (this.field_4 < 0) {
                  this.field_4 = var4.getSelectedSlot();
               }

               fn_4(var1, var5);
               this.field_5 = var5;
            }
         }

         ItemStack var11 = this.field_2.getMainHandStack();
         if (this.fn_1(var11) && (var11.getMiningSpeedMultiplier(var3) > 1.0F || var11.isIn(ItemTags.SWORDS) || var11.isIn(ItemTags.MINING_ENCHANTABLE))) {
            if (var1.interactionManager.isBreakingBlock()) {
               var1.interactionManager.cancelBlockBreaking();
            }

            return false;
         } else {
            return true;
         }
      } else {
         return true;
      }
   }

   @Override
   public void tick(MinecraftClient var1) {
      if (this.field_2 != null) {
         if (fn_3(var1) && var1.player == this.field_2 && this.field_3 == var1.world) {
            this.fn_7(var1);
            if (!var1.options.attackKey.isPressed() && !var1.interactionManager.isBreakingBlock()) {
               if (++this.field_6 > this.returnDelay.get().intValue()) {
                  this.fn_6(var1);
               }
            } else {
               this.field_6 = 0;
            }
         } else {
            this.fn_6(var1);
         }
      }
   }

   @Override
   protected void onDisable() {
      this.fn_6(MinecraftClient.getInstance());
   }
}
