package dev.monayclient.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;

final class ModulesHelper_38 {
   ClientPlayerEntity field_1;
   ClientWorld field_2;
   int field_3 = -1;
   int field_4 = -1;
   int field_5;
   boolean field_6;

   void select(MinecraftClient var1, int var2, boolean var3) {
      if (this.field_1 != var1.player || this.field_2 != var1.world || this.changed(var1)) {
         this.field_1 = var1.player;
         this.field_2 = var1.world;
         this.field_3 = this.field_1.getInventory().getSelectedSlot();
      }

      this.field_6 = var3;
      this.field_4 = var2;
      this.field_5 = this.field_1.age;
      ModulesHelper_32.fn_17(var1, var2);
   }

   boolean changed(MinecraftClient var1) {
      return this.field_1 != null
         && (this.field_1 != var1.player || this.field_2 != var1.world || this.field_1.getInventory().getSelectedSlot() != this.field_4);
   }

   boolean controls(int var1) {
      return this.field_1 != null && this.field_3 == var1 && this.field_1.getInventory().getSelectedSlot() == this.field_4;
   }

   void discard() {
      this.field_1 = null;
      this.field_2 = null;
      this.field_4 = this.field_3 = -1;
      this.field_6 = false;
   }

   void finish(MinecraftClient var1, boolean var2) {
      if (this.field_1 != null) {
         if (!this.changed(var1) && this.field_6 && this.field_1.isAlive() && var1.interactionManager != null) {
            if (!var2 && (this.field_1.age == this.field_5 || ModulesHelper_16.fn_9(var1))) {
               return;
            }

            ModulesHelper_32.fn_17(var1, this.field_3);
         }

         this.field_1 = null;
         this.field_2 = null;
         this.field_4 = this.field_3 = -1;
      }
   }
}
