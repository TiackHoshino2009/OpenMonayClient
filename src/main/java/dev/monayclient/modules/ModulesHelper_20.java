package dev.monayclient.modules;

import dev.monayclient.event.RotationOverrideEvent;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

final class ModulesHelper_20 {
   double field_1;
   double field_2;
   float field_3;
   float field_4;
   int field_5 = -1;
   static final double field_6 = 1.45;

   void release() {
      this.field_1 = this.field_2 = 0.0;
   }

   void reset() {
      this.release();
      this.field_3 = this.field_4 = 0.0F;
      this.field_5 = -1;
   }

   double x() {
      return this.field_1;
   }

   double z() {
      return this.field_2;
   }

   void advance(double var1, double var3, double var5, double var7, boolean var9, boolean var10, boolean var11, boolean var12) {
      double var13 = Math.hypot(var1, var3);
      if (var13 < 0.008) {
         this.release();
      } else {
         double var15 = var1 / var13;
         double var17 = var3 / var13;
         double var19 = Math.max(0.0, var5 * var15 + var7 * var17);
         double var21 = Math.max(0.0, var13 - var19 * (var9 ? 1.45 : 3.6));
         double var23 = var10 ? 0.7 : Math.min(0.7, var21 * (var12 ? 0.96 : 1.33));
         if (!var9 && var13 < 0.24) {
            this.release();
         } else {
            if (var11 && var9) {
               var23 = Math.min(0.6, Math.max(var23, 0.48));
            }

            double var25 = var23 * var15 - this.field_1;
            double var27 = var23 * var17 - this.field_2;
            double var29 = Math.min(1.0, 0.165 / Math.max(1.0E-7, Math.hypot(var25, var27)));
            this.field_1 += var29 * var25;
            this.field_2 += var29 * var27;
         }
      }
   }

   float yawRate() {
      return this.field_3;
   }

   float pitchRate() {
      return this.field_4;
   }

   void turnStep(float var1, float var2, float var3) {
      double var4 = Math.hypot(var1, var2);
      if (var4 < 0.002) {
         this.field_3 = this.field_4 = 0.0F;
      } else {
         double var6 = Math.hypot(this.field_3, this.field_4);
         double var8 = Math.sqrt(2.9 * var4 + 0.525625) - 0.725;
         double var10 = Math.min(Math.min(var3, var8), var6 + 1.45);
         if (var4 <= 1.45 && var6 <= 2.9) {
            var10 = Math.min(var3, var4);
         }

         if (this.field_3 * var1 + this.field_4 * var2 < 0.0F) {
            var10 = Math.min(var10, 1.45);
         }

         this.field_3 = (float)(var1 * var10 / var4);
         this.field_4 = (float)(var2 * var10 / var4);
      }
   }

   boolean turn(ClientPlayerEntity var1, Vec3d var2, float var3) {
      if (var1.age == this.field_5) {
         return false;
      }

      float var4 = var1.getYaw();
      float var5 = var1.getPitch();
      float var6 = var2.horizontalLengthSquared() < 1.0E-6 ? var4 : (float)Math.toDegrees(Math.atan2(-var2.x, var2.z));
      float var7 = (float)(-Math.toDegrees(Math.atan2(var2.y, var2.horizontalLength())));
      float var8 = MathHelper.wrapDegrees(var6 - var4);
      float var9 = var7 - var5;
      if (this.field_5 != var1.age - 1) {
         this.field_3 = this.field_4 = 0.0F;
      }

      this.turnStep(var8, var9, var3);
      this.field_5 = var1.age;
      var1.setYaw(var4 + this.field_3);
      var1.setPitch(Math.clamp(var5 + this.field_4, -90.0F, 90.0F));
      return Math.abs(var8) < 0.22F && Math.abs(var9) < 0.22F;
   }

   void render(int var1, RotationOverrideEvent var2) {
      if (var1 == this.field_5 && (this.field_3 != 0.0F || this.field_4 != 0.0F)) {
         float var3 = 1.0F - Math.clamp(var2.field_1, 0.0F, 1.0F);
         var2.setRotation(var2.yaw() - var3 * this.field_3, var2.pitch() - var3 * this.field_4);
      }
   }
}
