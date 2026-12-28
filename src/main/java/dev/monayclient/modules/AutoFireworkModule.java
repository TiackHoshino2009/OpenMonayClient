package dev.monayclient.modules;

import dev.monayclient.input.AimController;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import org.lwjgl.glfw.GLFW;

public final class AutoFireworkModule extends Module {
   private final Setting<Double> activateKey = Settings.number("ActivateKey", -1.0, 348.0, -1.0, 1.0);
   private final Setting<Double> delay = Settings.number("Delay", 0.0, 20.0, 0.0, 1.0);
   private final Setting<Boolean> switchBack = Settings.bool("SwitchBack", true);
   private final Setting<Double> switchDelay = Settings.number("SwitchDelay", 0.0, 20.0, 0.0, 1.0);
   private ClientPlayerEntity field_1;
   private int field_2 = -1;
   private int field_3 = -1;
   private int field_4;
   private int field_5;
   private int field_6;
   private boolean field_7;
   private boolean field_8;

   public AutoFireworkModule() {
      super("AutoFirework", ModuleCategory.MISC);
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(this.activateKey, this.delay, this.switchBack, this.switchDelay);
   }

   @Override
   public void tick(MinecraftClient var1) {
      if (var1.player == null || var1.world == null || var1.interactionManager == null || var1.currentScreen != null || !var1.player.isAlive()) {
         this.fn_1(var1, true);
         this.field_8 = false;
      } else if (this.field_1 != null && this.field_1 != var1.player) {
         this.fn_1(var1, false);
      } else {
         int var2 = this.activateKey.get().intValue();
         boolean var3 = var2 >= 32 && var2 <= 348 && GLFW.glfwGetKey(var1.getWindow().getHandle(), var2) == 1;
         boolean var4 = var3 && !this.field_8;
         this.field_8 = var3;
         if (this.field_6 > 0) {
            this.field_6--;
         } else {
            PlayerInventory var5 = var1.player.getInventory();
            if (this.field_1 != null && var5.getSelectedSlot() != this.field_3) {
               this.fn_1(var1, false);
            } else {
               if (this.field_1 == null) {
                  if (!var4
                     || !var1.player.isGliding()
                     || !var1.player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA)
                     || var1.player.getMainHandStack().isOf(Items.FIREWORK_ROCKET)
                     || var1.player.getMainHandStack().contains(DataComponentTypes.FOOD)) {
                     return;
                  }

                  int var6 = -1;

                  for (int var7 = 0; var7 < 9; var7++) {
                     if (var5.getStack(var7).isOf(Items.FIREWORK_ROCKET)) {
                        var6 = var7;
                        break;
                     }
                  }

                  if (var6 < 0) {
                     return;
                  }

                  this.field_1 = var1.player;
                  this.field_2 = var5.getSelectedSlot();
                  this.field_3 = var6;
                  AimController.fn_1(var6);
               }

               if (!this.field_7) {
                  if (!var1.player.isGliding() || !var5.getStack(this.field_3).isOf(Items.FIREWORK_ROCKET)) {
                     this.fn_1(var1, true);
                     return;
                  }

                  if (this.field_4++ < this.delay.get()) {
                     return;
                  }

                  var1.interactionManager.interactItem(var1.player, Hand.MAIN_HAND);
                  this.field_7 = true;
               }

               if (!this.switchBack.get()) {
                  this.fn_1(var1, false);
               } else {
                  if (this.field_5++ >= this.switchDelay.get()) {
                     this.fn_1(var1, true);
                  }
               }
            }
         }
      }
   }

   private void fn_1(MinecraftClient var1, boolean var2) {
      if (this.field_1 != null) {
         if (var2
            && this.field_1 == var1.player
            && var1.interactionManager != null
            && this.field_2 >= 0
            && this.field_1.getInventory().getSelectedSlot() == this.field_3) {
            AimController.fn_1(this.field_2);
         }

         this.field_6 = 4;
      }

      this.field_1 = null;
      this.field_2 = -1;
      this.field_3 = -1;
      this.field_4 = 0;
      this.field_5 = 0;
      this.field_7 = false;
   }

   @Override
   protected void onDisable() {
      this.fn_1(MinecraftClient.getInstance(), true);
      this.field_8 = false;
   }
}
