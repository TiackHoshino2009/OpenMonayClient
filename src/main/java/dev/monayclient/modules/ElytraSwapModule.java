package dev.monayclient.modules;

import dev.monayclient.input.AimController;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import org.lwjgl.glfw.GLFW;

public final class ElytraSwapModule extends Module {
   private final Setting<Double> activateKey = Settings.number("ActivateKey", -1.0, 348.0, 71.0, 1.0);
   private final Setting<Double> delay = Settings.number("Delay", 0.0, 20.0, 0.0, 1.0);
   private final Setting<Boolean> switchBack = Settings.bool("SwitchBack", true);
   private final Setting<Double> switchDelay = Settings.number("SwitchDelay", 0.0, 20.0, 0.0, 1.0);
   private final Setting<Boolean> moveToSlot = Settings.bool("MoveToSlot", true);
   private final Setting<Double> elytraSlot = Settings.number("ElytraSlot", 1.0, 9.0, 9.0, 1.0);
   private boolean field_1;
   private boolean field_2;
   private int field_3;
   private int field_4;
   private int field_5;
   private int field_6 = -1;
   private int field_7 = -1;
   private ClientPlayerEntity field_8;

   public ElytraSwapModule() {
      super("ElytraSwap", ModuleCategory.MISC);
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(this.activateKey, this.delay, this.switchBack, this.switchDelay, this.moveToSlot, this.elytraSlot);
   }

   private int fn_1(ItemStack var1, boolean var2) {
      if (var2) {
         if (var1.isOf(Items.NETHERITE_CHESTPLATE)) {
            return 6;
         } else if (var1.isOf(Items.DIAMOND_CHESTPLATE)) {
            return 5;
         } else if (var1.isOf(Items.IRON_CHESTPLATE)) {
            return 4;
         } else if (var1.isOf(Items.CHAINMAIL_CHESTPLATE)) {
            return 3;
         } else if (var1.isOf(Items.GOLDEN_CHESTPLATE)) {
            return 2;
         } else {
            return var1.isOf(Items.LEATHER_CHESTPLATE) ? 1 : -1;
         }
      } else {
         return var1.isOf(Items.ELYTRA) && var1.getDamage() < var1.getMaxDamage() - 1 ? 1 : -1;
      }
   }

   @Override
   public void tick(MinecraftClient var1) {
      if (var1.player == null
         || var1.world == null
         || var1.interactionManager == null
         || var1.currentScreen != null
         || !var1.player.isAlive()
         || var1.player.currentScreenHandler != var1.player.playerScreenHandler) {
         this.fn_2(var1, true);
         this.field_1 = false;
      } else if (this.field_8 != null && this.field_8 != var1.player) {
         this.fn_2(var1, false);
      } else {
         int var2 = this.activateKey.get().intValue();
         boolean var3 = var2 >= 32 && var2 <= 348 && GLFW.glfwGetKey(var1.getWindow().getHandle(), var2) == 1;
         boolean var4 = var3 && !this.field_1;
         this.field_1 = var3;
         if (this.field_5 > 0) {
            this.field_5--;
         } else {
            PlayerInventory var5 = var1.player.getInventory();
            PlayerScreenHandler var6 = var1.player.playerScreenHandler;
            if (this.field_8 == null) {
               if (!var4 || !var6.getCursorStack().isEmpty()) {
                  return;
               }

               this.field_8 = var1.player;
               this.field_6 = var5.getSelectedSlot();
            }

            if (!this.field_2) {
               if (this.field_3++ < this.delay.get()) {
                  return;
               }

               if (!var6.getCursorStack().isEmpty()) {
                  this.fn_2(var1, false);
                  return;
               }

               boolean var7 = var1.player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA);
               int var8 = -1;
               int var9 = -1;

               for (int var10 = 0; var10 < (this.moveToSlot.get() ? 36 : 9); var10++) {
                  int var11 = this.fn_1(var5.getStack(var10), var7);
                  if (var11 > var9) {
                     var8 = var10;
                     var9 = var11;
                  }
               }

               if (var8 < 0) {
                  this.fn_2(var1, false);
                  return;
               }

               if (var8 >= 9) {
                  int var12 = this.elytraSlot.get().intValue() - 1;
                  var1.interactionManager.clickSlot(var6.syncId, var8, var12, SlotActionType.SWAP, var1.player);
                  var8 = var12;
               }

               if (this.fn_1(var5.getStack(var8), var7) < 0) {
                  this.fn_2(var1, false);
                  return;
               }

               this.field_7 = var8;
               AimController.fn_1(var8);
               var1.interactionManager.clickSlot(var6.syncId, 6, var8, SlotActionType.SWAP, var1.player);
               this.field_2 = true;
            }

            if (!this.switchBack.get()) {
               this.fn_2(var1, false);
            } else {
               if (this.field_4++ >= this.switchDelay.get()) {
                  this.fn_2(var1, true);
               }
            }
         }
      }
   }

   private void fn_2(MinecraftClient var1, boolean var2) {
      if (this.field_8 != null) {
         if (var2
            && this.field_8 == var1.player
            && var1.interactionManager != null
            && this.field_7 >= 0
            && this.field_6 >= 0
            && this.field_8.getInventory().getSelectedSlot() == this.field_7) {
            AimController.fn_1(this.field_6);
         }

         this.field_5 = 4;
      }

      this.field_8 = null;
      this.field_6 = -1;
      this.field_7 = -1;
      this.field_3 = 0;
      this.field_4 = 0;
      this.field_2 = false;
   }

   @Override
   protected void onDisable() {
      this.fn_2(MinecraftClient.getInstance(), true);
      this.field_1 = false;
   }
}
