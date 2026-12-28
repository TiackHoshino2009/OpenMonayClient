package dev.monayclient.modules;

import dev.monayclient.mixin.HandledScreenMixin;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;

public final class PotionRefillModule extends Module {
   private final Setting<Boolean> healthPotOnly = Settings.bool("HealthPotOnly", true);
   private final Setting<Double> delayMinMs = Settings.number("Delay Min (ms)", 0.0, 500.0, 45.0, 1.0);
   private final Setting<Double> delayMaxMs = Settings.number("Delay Max (ms)", 0.0, 500.0, 50.0, 1.0);
   private final Setting<Boolean> hoverOnly = Settings.bool("HoverOnly", false);
   private final Setting<Double> potionSlot = Settings.number("PotionSlot", 0.0, 9.0, 0.0, 1.0);
   private long field_1;

   public PotionRefillModule() {
      super("PotionRefill", ModuleCategory.MISC);
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(this.healthPotOnly, this.hoverOnly, this.potionSlot, this.delayMinMs, this.delayMaxMs);
   }

   @Override
   protected void onEnable() {
      this.field_1 = 0L;
   }

   @Override
   protected void onDisable() {
      this.field_1 = 0L;
   }

   @Override
   public void tick(MinecraftClient var1) {
      if (!ModulesHelper_34.fn_5(var1.currentScreen)
         && !RangeGroup.fn_17(var1)
         && var1.player != null
         && var1.world != null
         && var1.interactionManager != null
         && var1.player.isAlive()
         && var1.currentScreen instanceof InventoryScreen var2
         && var1.player.currentScreenHandler == var2.getScreenHandler()) {
         PlayerScreenHandler var14 = (PlayerScreenHandler)var2.getScreenHandler();
         if (var14.getCursorStack().isEmpty()) {
            long var4 = System.nanoTime();
            if (this.field_1 == 0L || var4 - this.field_1 >= 0L) {
               PlayerInventory var6 = var1.player.getInventory();
               int var7 = -1;
               int var8 = this.potionSlot.get().intValue() - 1;

               for (int var9 = 0; var9 < 9; var9++) {
                  if ((var8 < 0 || var8 == var9) && !ModulesHelper_34.fn_3(var9) && var6.getStack(var9).isEmpty()) {
                     var7 = var9;
                     break;
                  }
               }

               if (var7 >= 0) {
                  int var15 = 9;
                  int var10 = 36;
                  if (this.hoverOnly.get()) {
                     Slot var11 = ((HandledScreenMixin)var2).getFocusedSlot();
                     if (var11 == null || var11.id < 9 || var11.id >= 36 || var11.inventory != var6 || !var11.canTakeItems(var1.player)) {
                        return;
                     }

                     var15 = var11.id;
                     var10 = var15 + 1;
                  }

                  for (int var16 = var15; var16 < var10; var16++) {
                     if (this.fn_1(var6.getStack(var16))) {
                        var1.interactionManager.clickSlot(var14.syncId, var16, var7, SlotActionType.SWAP, var1.player);
                        RangeGroup.fn_18(var1);
                        int var12 = Math.min(this.delayMinMs.get().intValue(), this.delayMaxMs.get().intValue());
                        int var13 = Math.max(this.delayMinMs.get().intValue(), this.delayMaxMs.get().intValue());
                        this.field_1 = var4 + ThreadLocalRandom.current().nextInt(var12, var13 + 1) * 1000000L;
                        return;
                     }
                  }
               }
            }
         }
      } else {
         this.field_1 = 0L;
      }
   }

   private boolean fn_1(ItemStack var1) {
      if (!var1.isOf(Items.POTION) && !var1.isOf(Items.SPLASH_POTION) && !var1.isOf(Items.LINGERING_POTION)) {
         return false;
      }

      if (!this.healthPotOnly.get()) {
         return true;
      }

      PotionContentsComponent var2 = (PotionContentsComponent)var1.getOrDefault(DataComponentTypes.POTION_CONTENTS, PotionContentsComponent.DEFAULT);

      for (StatusEffectInstance var4 : var2.getEffects()) {
         if (var4.getEffectType().equals(StatusEffects.INSTANT_HEALTH)) {
            return true;
         }
      }

      return false;
   }
}
