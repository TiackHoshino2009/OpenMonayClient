package dev.monayclient.modules;

import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;
import org.lwjgl.glfw.GLFW;

public final class QuickShieldModule extends Module {
   private final Setting<Double> activateKey = Settings.number("ActivateKey", -1.0, 348.0, -1.0, 1.0);
   private final Setting<Boolean> protectTotem = Settings.bool("ProtectTotem", true);
   private int field_1 = -1;
   private int field_2;
   private ItemStack field_3 = ItemStack.EMPTY;
   private ClientPlayerEntity field_4;
   private boolean field_5;

   public QuickShieldModule() {
      super("QuickShield", ModuleCategory.COMBAT);
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(this.activateKey, this.protectTotem);
   }

   @Override
   protected void onDisable() {
      this.field_5 = false;
      this.field_4 = null;
      this.field_1 = -1;
      this.field_2 = 0;
      this.field_3 = ItemStack.EMPTY;
   }

   @Override
   public void tick(MinecraftClient var1) {
      if (var1.player != this.field_4) {
         this.onDisable();
         this.field_4 = var1.player;
      }

      int var2 = this.activateKey.get().intValue();
      boolean var3 = var2 >= 32 && var2 <= 348 && GLFW.glfwGetKey(var1.getWindow().getHandle(), var2) == 1;
      boolean var4 = var3 && !this.field_5;
      this.field_5 = var3;
      if (var4) {
         this.swap(var1);
      }
   }

   public boolean swap(MinecraftClient var1) {
      if (this.enabled()
         && ActivateKeyGroup.fn_18(var1)
         && !var1.player.isUsingItem()
         && !RangeGroup.fn_17(var1)
         && !ModulesHelper_16.fn_9(var1)
         && !ActivateKeyGroup.fn_1()
         && !ModulesHelper_18.fn_2()) {
         ClientPlayerEntity var2 = var1.player;
         if (this.field_4 != var2) {
            this.onDisable();
            this.field_4 = var2;
         }

         if (var2.age < this.field_2) {
            return false;
         }

         PlayerInventory var3 = var2.getInventory();
         ItemStack var4 = var2.getOffHandStack();
         boolean var5 = var4.isOf(Items.SHIELD);
         if (var5) {
            if (this.field_1 < 0 || !ItemStack.areEqual(this.field_3, var3.getStack(this.field_1))) {
               return false;
            }
         } else {
            if (this.protectTotem.get() && var4.isOf(Items.TOTEM_OF_UNDYING)) {
               return false;
            }

            this.field_1 = -1;

            for (int var6 = 0; var6 < 9; var6++) {
               if (var3.getStack(var6).isOf(Items.SHIELD)) {
                  this.field_1 = var6;
                  break;
               }
            }

            if (this.field_1 < 0) {
               return false;
            }

            this.field_3 = var4.copy();
         }

         var1.interactionManager.clickSlot(var2.playerScreenHandler.syncId, 45, this.field_1, SlotActionType.SWAP, var2);
         if (var5) {
            this.field_1 = -1;
            this.field_3 = ItemStack.EMPTY;
         }

         this.field_2 = var2.age + 4;
         RangeGroup.fn_18(var1);
         return true;
      } else {
         return false;
      }
   }
}
