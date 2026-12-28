package dev.monayclient.modules;

import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.item.ItemStack;

public final class AutoEatModule extends Module {
   private final Setting<Double> healthThreshold = Settings.number("HealthThreshold", 0.0, 19.0, 17.0, 1.0);
   private final Setting<Double> hungerThreshold = Settings.number("HungerThreshold", 0.0, 19.0, 19.0, 1.0);
   public boolean field_1;
   private int field_2;
   private int field_3;
   private int field_4;
   private int field_5;
   private ClientPlayerEntity field_6;

   public AutoEatModule() {
      super("AutoEat", ModuleCategory.MISC);
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(this.healthThreshold, this.hungerThreshold);
   }

   @Override
   public void tick(MinecraftClient var1) {
      if (var1.player == null || var1.world == null || var1.currentScreen != null || !var1.player.isAlive()) {
         this.fn_2(var1);
         this.field_5 = 0;
      } else if (this.field_1 && this.field_6 != var1.player) {
         this.fn_2(var1);
      } else if (this.field_5 > 0) {
         this.field_5--;
      } else {
         boolean var2 = var1.player.getHealth() <= this.healthThreshold.get() || var1.player.getHungerManager().getFoodLevel() <= this.hungerThreshold.get();
         if (!var2) {
            this.fn_2(var1);
         } else if (this.field_1 && ++this.field_4 >= 60) {
            this.fn_2(var1);
            this.field_5 = 10;
         } else if (this.field_1 && var1.player.getInventory().getSelectedSlot() != this.field_3) {
            this.fn_2(var1);
            this.field_5 = 10;
         } else if (this.field_1 && var1.player.isUsingItem()) {
            var1.options.useKey.setPressed(true);
         } else {
            int var3 = this.fn_1(var1);
            if (var3 < 0) {
               this.fn_2(var1);
            } else {
               if (!this.field_1) {
                  if (var1.player.isUsingItem() || var1.options.useKey.isPressed()) {
                     return;
                  }

                  this.field_6 = var1.player;
                  this.field_2 = var1.player.getInventory().getSelectedSlot();
                  this.field_4 = 0;
                  this.field_1 = true;
               }

               this.field_3 = var3;
               var1.player.getInventory().setSelectedSlot(var3);
               var1.options.useKey.setPressed(true);
            }
         }
      }
   }

   private int fn_1(MinecraftClient var1) {
      int var2 = -1;
      int var3 = -1;
      float var4 = -1.0F;

      for (int var5 = 0; var5 < 9; var5++) {
         ItemStack var6 = var1.player.getInventory().getStack(var5);
         if (!var6.isEmpty() && var6.contains(DataComponentTypes.FOOD)) {
            FoodComponent var7 = (FoodComponent)var6.get(DataComponentTypes.FOOD);
            if (var7 != null && var1.player.canConsume(var7.canAlwaysEat()) && (var7.nutrition() > var3 || var7.nutrition() == var3 && var7.saturation() > var4)) {
               var2 = var5;
               var3 = var7.nutrition();
               var4 = var7.saturation();
            }
         }
      }

      return var2;
   }

   private void fn_2(MinecraftClient var1) {
      if (this.field_1) {
         var1.options.useKey.setPressed(false);
         if (var1.player != null && var1.player == this.field_6 && var1.player.getInventory().getSelectedSlot() == this.field_3) {
            var1.player.getInventory().setSelectedSlot(this.field_2);
         }
      }

      this.field_1 = false;
      this.field_6 = null;
      this.field_4 = 0;
   }

   @Override
   protected void onDisable() {
      this.fn_2(MinecraftClient.getInstance());
      this.field_5 = 0;
   }
}
