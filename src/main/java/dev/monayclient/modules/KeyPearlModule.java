package dev.monayclient.modules;

import dev.monayclient.input.AimController;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Items;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import org.lwjgl.glfw.GLFW;

public final class KeyPearlModule extends Module {
   private final Setting<Double> activateKey = Settings.number("ActivateKey", -1.0, 348.0, -1.0, 1.0);
   private final Setting<Double> useDelay = Settings.number("UseDelay", 0.0, 20.0, 0.0, 1.0);
   private final Setting<Double> pearlReturnSlot = Settings.number("PearlReturnSlot", 0.0, 9.0, 0.0, 1.0);
   private final Setting<Boolean> switchBack = Settings.bool("SwitchBack", true);
   private final Setting<Double> switchDelay = Settings.number("SwitchDelay", 0.0, 20.0, 0.0, 1.0);
   private final Setting<Boolean> silentSwitch = Settings.bool("SilentSwitch", false);
   private ClientPlayerEntity field_1;
   private int field_2 = -1;
   private int field_3 = -1;
   private int field_4;
   private int field_5;
   private int field_6;
   private boolean field_7;
   private boolean field_8;

   public KeyPearlModule() {
      super("KeyPearl", ModuleCategory.MISC);
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(this.activateKey, this.useDelay, this.switchBack, this.pearlReturnSlot, this.switchDelay, this.silentSwitch);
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
                     || var1.player.getItemCooldownManager().isCoolingDown(Items.ENDER_PEARL.getDefaultStack())
                     || ActivateKeyGroup.fn_1()
                     || ModulesHelper_18.fn_2()
                     || RangeGroup.fn_17(var1)) {
                     return;
                  }

                  int var6 = AimController.fn_6(Items.ENDER_PEARL, true).stream().filter(var0 -> var0 < 9).findFirst().orElse(-1);
                  if (var6 < 0) {
                     return;
                  }

                  this.field_1 = var1.player;
                  this.field_2 = var5.getSelectedSlot();
                  this.field_3 = var6;
                  AimController.fn_1(var6);
               }

               if (!this.field_7) {
                  if (!var5.getStack(this.field_3).isOf(Items.ENDER_PEARL)) {
                     this.fn_1(var1, true);
                     return;
                  }

                  if (this.field_4++ < this.useDelay.get()) {
                     return;
                  }

                  ActionResult var7 = var1.interactionManager.interactItem(var1.player, Hand.MAIN_HAND);
                  if (var7.isAccepted() && !this.silentSwitch.get()) {
                     var1.player.swingHand(Hand.MAIN_HAND);
                  }

                  this.field_7 = true;
               }

               if (!this.switchBack.get()) {
                  this.fn_1(var1, false);
               } else {
                  if (this.field_5++ >= this.switchDelay.get()) {
                     if (this.pearlReturnSlot.get() > 0.0) {
                        this.field_2 = this.pearlReturnSlot.get().intValue() - 1;
                     }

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

         this.field_6 = 0;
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
