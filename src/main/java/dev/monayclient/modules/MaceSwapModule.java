package dev.monayclient.modules;

import dev.monayclient.input.AimController;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Items;
import net.minecraft.util.hit.EntityHitResult;

public final class MaceSwapModule extends Module {
   private final Setting<Double> fallThreshold = Settings.number("FallThreshold", 1.5, 10.0, 1.5, 0.25);
   private final Setting<Boolean> playersOnly = Settings.bool("Players only", true);
   private final Setting<Boolean> switchBack = Settings.bool("SwitchBack", true);
   private final Setting<Boolean> weaponStart = Settings.bool("WeaponStart", true);
   private int field_1 = -1;
   private int field_2 = -1;
   private boolean field_3;
   private ClientPlayerEntity field_4;

   public MaceSwapModule() {
      super("MaceSwap", ModuleCategory.COMBAT);
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(this.fallThreshold, this.playersOnly, this.weaponStart, this.switchBack);
   }

   private void fn_1(MinecraftClient var1, boolean var2) {
      if (var2
         && this.switchBack.get()
         && this.field_4 != null
         && var1.player == this.field_4
         && this.field_4.isAlive()
         && this.field_4.getInventory().getSelectedSlot() == this.field_2
         && this.field_4.getMainHandStack().isOf(Items.MACE)) {
         AimController.fn_1(this.field_1);
      }

      this.field_2 = this.field_1 = -1;
      this.field_4 = null;
   }

   @Override
   protected void onDisable() {
      this.fn_1(MinecraftClient.getInstance(), true);
      this.field_3 = false;
   }

   @Override
   public void tick(MinecraftClient var1) {
      ClientPlayerEntity var2 = var1.player;
      if (this.field_4 != null && this.field_4 != var2) {
         this.fn_1(var1, false);
         this.field_3 = false;
      }

      if (var2 != null
         && !var2.isOnGround()
         && !var2.isTouchingWater()
         && !var2.isGliding()
         && !var2.getAbilities().flying
         && !var2.isClimbing()
         && !var2.hasVehicle()) {
         if (this.field_2 >= 0 && (var2.getInventory().getSelectedSlot() != this.field_2 || !var2.getMainHandStack().isOf(Items.MACE))) {
            this.fn_1(var1, false);
            this.field_3 = true;
         }

         if (ActivateKeyGroup.fn_18(var1)
            && !var2.isUsingItem()
            && !ModulesHelper_18.fn_2()
            && !ActivateKeyGroup.fn_1()
            && !RangeGroup.fn_17(var1)
            && !ActivateKeyGroup.fn_15(AntiActionHitSelectEnum.SwapHit)
            && !ModulesHelper_16.fn_9(var1)) {
            if (this.field_2 < 0
               && !this.field_3
               && !(var2.fallDistance < this.fallThreshold.get())
               && !(var2.getVelocity().y >= 0.0)
               && !var2.getMainHandStack().isOf(Items.MACE)
               && (!this.weaponStart.get() || ModulesHelper_32.fn_1(var2.getMainHandStack()))
               && !var2.getMainHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
               if (var1.crosshairTarget instanceof EntityHitResult var3
                  && var3.getEntity() instanceof LivingEntity var4
                  && ModulesHelper_32.fn_4(var1, var4, this.playersOnly.get())
                  && ModulesHelper_32.fn_3(var1, var4, var2.getEntityInteractionRange())) {
                  for (int var7 = 0; var7 < 9; var7++) {
                     if (var2.getInventory().getStack(var7).isOf(Items.MACE)) {
                        this.field_4 = var2;
                        this.field_1 = var2.getInventory().getSelectedSlot();
                        this.field_2 = var7;
                        AimController.fn_1(var7);
                        RangeGroup.fn_18(var1);
                        return;
                     }
                  }
               }
            }
         } else {
            if (this.field_2 >= 0) {
               this.fn_1(var1, !var2.isUsingItem());
               this.field_3 = true;
            }
         }
      } else {
         this.fn_1(var1, true);
         this.field_3 = false;
      }
   }
}
