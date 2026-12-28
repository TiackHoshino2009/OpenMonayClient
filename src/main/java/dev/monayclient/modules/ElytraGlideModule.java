package dev.monayclient.modules;

import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

public final class ElytraGlideModule extends Module {
   private boolean field_1;
   private boolean field_2;
   private boolean field_3;
   private int field_4;

   public ElytraGlideModule() {
      super("ElytraGlide", ModuleCategory.MISC);
   }

   @Override
   public void tick(MinecraftClient var1) {
      if (var1.player != null && var1.world != null && var1.interactionManager != null && var1.currentScreen == null && var1.player.isAlive()) {
         boolean var2 = var1.options.useKey.isPressed();
         if (this.field_3) {
            var1.options.jumpKey.setPressed(false);
            this.field_3 = false;
         }

         if (var2
            && !this.field_1
            && var1.player.getMainHandStack().isOf(Items.FIREWORK_ROCKET)
            && var1.player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA)
            && !var1.player.isGliding()) {
            this.field_2 = true;
            this.field_4 = 0;
         }

         this.field_1 = var2;
         if (this.field_2) {
            if (++this.field_4 > 40
               || !var1.player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA)
               || !var1.player.getMainHandStack().isOf(Items.FIREWORK_ROCKET)) {
               this.field_2 = false;
            } else if (var1.player.isGliding()) {
               this.field_2 = false;
               var1.interactionManager.interactItem(var1.player, Hand.MAIN_HAND);
            } else {
               if (this.field_4 % 3 == 1 && !var1.options.jumpKey.isPressed()) {
                  var1.options.jumpKey.setPressed(true);
                  this.field_3 = true;
               }
            }
         }
      } else {
         this.fn_1(var1);
      }
   }

   private void fn_1(MinecraftClient var1) {
      if (this.field_3) {
         var1.options.jumpKey.setPressed(false);
      }

      this.field_3 = false;
      this.field_2 = false;
      this.field_1 = false;
      this.field_4 = 0;
   }

   @Override
   protected void onDisable() {
      this.fn_1(MinecraftClient.getInstance());
   }
}
