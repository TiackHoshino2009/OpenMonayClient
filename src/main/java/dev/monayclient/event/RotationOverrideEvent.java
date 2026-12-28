package dev.monayclient.event;

public final class RotationOverrideEvent {
   public final float field_1;
   public final boolean field_2;
   public final boolean field_3;
   private float field_4;
   private float field_5;
   private boolean field_6;

   public RotationOverrideEvent(float var1, float var2, float var3, boolean var4, boolean var5) {
      this.field_4 = var1;
      this.field_5 = var2;
      this.field_1 = var3;
      this.field_2 = var4;
      this.field_3 = var5;
   }

   public void setRotation(float var1, float var2) {
      if (Float.isFinite(var1) && Float.isFinite(var2)) {
         this.field_4 = var1;
         this.field_5 = Math.max(-90.0F, Math.min(90.0F, var2));
         this.field_6 = true;
      }
   }

   public float yaw() {
      return this.field_4;
   }

   public float pitch() {
      return this.field_5;
   }

   public boolean overridden() {
      return this.field_6;
   }
}
