package dev.monayclient.event;

import net.minecraft.entity.LivingEntity;

public final class SwingDurationEvent {
   public final LivingEntity field_1;
   private int field_2;

   public SwingDurationEvent(LivingEntity var1, int var2) {
      this.field_1 = var1;
      this.field_2 = var2;
   }

   public int duration() {
      return this.field_2;
   }

   public void setDuration(int var1) {
      this.field_2 = Math.max(1, var1);
   }
}
