package dev.monayclient.event;

public final class CancellableEvent {
   public final double field_1;
   public final double field_2;
   private boolean field_3;

   public CancellableEvent(double var1, double var3) {
      this.field_1 = var1;
      this.field_2 = var3;
   }

   public void cancel() {
      this.field_3 = true;
   }

   public boolean cancelled() {
      return this.field_3;
   }
}
