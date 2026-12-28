package dev.monayclient.scan;

import dev.monayclient.format.TextFormatUtil;
import dev.monayclient.gui.GuiManager;
import dev.monayclient.render.Renderer3D;
import dev.monayclient.render.ShapeRenderer;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.render.Camera;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

final class ScanHelper_17 {
   static final int field_1 = 8;
   static final double field_2 = Math.PI * 2;
   static final List<DetectorFootTintRecord> field_3 = new ArrayList<>(8);
   final ShapeRenderer field_4;
   final Vec3d field_5;
   final double field_6;
   final double field_7;
   final double field_8;
   final int field_9;
   final int field_10;
   final boolean field_11;
   final TextFormatUtil field_12;
   final TextFormatUtil field_13;
   final TextFormatUtil field_14;
   final TextFormatUtil field_15;
   final TextFormatUtil field_16;
   final TextFormatUtil field_17;

   static void fn_1(Camera var0) {
      field_3.clear();
      Vec3d var1 = var0.getCameraPos();
      Vec3d var2 = Vec3d.fromPolar(var0.getPitch(), var0.getYaw());

      for (SusChunkFinderModule var4 : SusHudOverlay.field_1) {
         if (var4.dragonVisible()) {
            int var5 = var4.maxMarkers.get().intValue();

            for (SignalAtScoreRecord var7 : var4.field_3.values()) {
               if (!var7.weak()) {
                  if (var5-- <= 0) {
                     break;
                  }

                  if (var7.marks().isEmpty()) {
                     fn_2(var4, var1, var2, var7.at(), var4.tint(var7.signal()));
                  } else {
                     for (SignalAtCountRecord var9 : var7.marks()) {
                        fn_2(var4, var1, var2, var9.at(), var4.tint(var9.signal()));
                     }
                  }
               }
            }
         }
      }
   }

   static void fn_2(SusChunkFinderModule var0, Vec3d var1, Vec3d var2, BlockPos var3, int var4) {
      if (var4 >>> 24 != 0) {
         Vec3d var5 = new Vec3d(var3.getX() + 0.5, var0.markerY(var3) + (var0.fixedHeight() ? 0.0 : 0.98), var3.getZ() + 0.5);
         double var6 = var5.squaredDistanceTo(var1);
         if (!(var6 < 2.1) && !(var5.subtract(var1).dotProduct(var2) < 0.25 * Math.sqrt(var6)) && (field_3.size() != 8 || !(field_3.getLast().distance() <= var6))
            )
          {
            Vec3d var8 = var5.subtract(var1).normalize();
            double var9 = Math.clamp(Math.sqrt(var6) * 0.061, 0.92, 3.45) * var0.dragonSize.get() / Math.sqrt(var6);
            int var11 = 0;

            for (DetectorFootTintRecord var13 : field_3) {
               if (var13.distance() <= var6
                  && (var13.foot().squaredDistanceTo(var5) < 4.0 || var13.direction().squaredDistanceTo(var8) < Math.pow((var9 + var13.width()) * 0.84, 2.0))) {
                  return;
               }

               if (var13.distance() < var6) {
                  var11++;
               }
            }

            for (int var14 = field_3.size() - 1; var14 >= var11; var14--) {
               DetectorFootTintRecord var15 = field_3.get(var14);
               if (var15.foot().squaredDistanceTo(var5) < 4.0 || var15.direction().squaredDistanceTo(var8) < Math.pow((var9 + var15.width()) * 0.84, 2.0)) {
                  field_3.remove(var14);
               }
            }

            if (field_3.size() >= 8) {
               field_3.removeLast();
            }

            field_3.add(var11, new DetectorFootTintRecord(var0, var5, var4, var6, var8, var9));
         }
      }
   }

   static void fn_3(Renderer3D var0, Camera var1, double var2) {
      fn_1(var1);
      if (!field_3.isEmpty()) {
         ShapeRenderer var4 = new ShapeRenderer(var0, var1);

         for (int var5 = field_3.size() - 1; var5 >= 0; var5--) {
            DetectorFootTintRecord var6 = field_3.get(var5);
            SusChunkFinderModule var7 = var6.detector();
            double var8 = GuiManager.field_13 && var7.field_1.dragonFlight.get() ? var2 * var7.dragonSpeed.get() : 0.0;
            double var10 = Math.clamp(Math.sqrt(var6.distance()) * 0.061, 0.92, 3.45) * var7.dragonSize.get();
            new ScanHelper_17(var4, var6, var10, var8).fn_7();
         }
      }
   }

   ScanHelper_17(ShapeRenderer var1, DetectorFootTintRecord var2, double var3, double var5) {
      this.field_4 = var1;
      this.field_5 = var2.foot();
      this.field_6 = var3;
      this.field_7 = var5;
      this.field_8 = Math.sin(this.field_5.x * 0.31 + this.field_5.z * 0.63) * Math.PI;
      this.field_9 = var2.tint();
      this.field_10 = this.field_9 >>> 24;
      this.field_11 = var2.detector().dragonSparks.get();
      this.field_12 = ShapeRenderer.fn_1(16777192, this.field_10);
      this.field_15 = ShapeRenderer.fn_1(16777115, this.field_10);
      this.field_16 = ShapeRenderer.fn_1(16758581, this.field_10);
      this.field_13 = ShapeRenderer.fn_1(533560, this.field_10);
      this.field_17 = ShapeRenderer.fn_1(30073, this.field_10);
      this.field_14 = ShapeRenderer.fn_1(2352324, this.field_10);
   }

   Vec3d fn_4(Vec3d var1, double var2, double var4) {
      return this.field_4.plane(var1, var2 * this.field_6, var4 * this.field_6);
   }

   void fn_5(Vec3d var1, double var2, double var4, double var6, double var8, double var10, double var12, TextFormatUtil var14, TextFormatUtil var15) {
      this.field_4.stroke(this.fn_4(var1, var2, var4), this.fn_4(var1, var6, var8), var10 * this.field_6, var12 * this.field_6, var14, var15);
   }

   void fn_6(Vec3d var1, double var2, double var4, double var6, double var8, double var10, double var12, TextFormatUtil var14, TextFormatUtil var15) {
      this.field_4.tri(this.fn_4(var1, var2, var4), this.fn_4(var1, var6, var8), this.fn_4(var1, var10, var12), var14, var14, var15);
   }

   void fn_7() {
      double var1 = this.field_7 * 2.35 + this.field_8;
      Vec3d var3 = this.field_5.add(0.0, 0.07 * this.field_6, 0.0);
      this.field_4.ring(var3, 1.38 * this.field_6, 0.17 * this.field_6, this.field_9, this.field_10, var1);
      this.field_4.ring(var3, 0.67 * this.field_6, 0.06 * this.field_6, this.field_9, this.field_10 * 3 / 4, -var1 * 1.3);
      double var4 = (this.field_7 * 0.51 + this.field_8 / (Math.PI * 2) + 1.0) % 1.0;
      this.field_4.ring(var3, (0.33 + 1.72 * var4) * this.field_6, 0.105 * this.field_6, this.field_9, (int)(this.field_10 * (1.0 - var4)), var1);
      Vec3d var6 = var3.add(0.0, 0.13 * this.field_6, 0.0);
      this.field_4.haze(var6, 0.6 * this.field_6, this.field_9, this.field_10 * 2 / 3);
      this.field_4.glint(var6, 0.46 * this.field_6, this.field_9, this.field_10);
      Vec3d var7 = this.field_4.plane(var6, 0.0, this.field_6 * 3.98);
      this.field_4
         .stroke(
            var6, var7, 0.22 * this.field_6, 0.008 * this.field_6, ShapeRenderer.fn_1(this.field_9, this.field_10 / 3), ShapeRenderer.fn_1(this.field_9, 0)
         );
      this.field_4.stroke(var6, var7, 0.017 * this.field_6, 0.004 * this.field_6, this.field_12, ShapeRenderer.fn_1(this.field_9, 0));
      Vec3d var8 = var6;
      double var9 = 0.008;

      for (int var11 = 1; var11 <= 40; var11++) {
         double var12 = var11 / 40.0;
         double var14 = var12 * 3.91 * Math.PI + 0.68 * Math.sin(var1 - 3.0 * var12);
         double var16 = (0.32 + 0.31 * var12) * Math.min(1.0, var12 * 9.0);
         double var18 = var12 * (2.63 + 0.12 * Math.sin(var1)) + 0.047 * Math.sin(2.0 * var14) * var12;
         Vec3d var20 = this.fn_4(var6, Math.sin(var14) * var16, var18).add(this.field_4.field_4.multiply(Math.cos(var14) * var16 * this.field_6 * 0.72));
         double var21 = 0.016 + 0.142 * Math.pow(var12, 0.7);
         Vec3d var23 = var20.subtract(var8).crossProduct(this.field_4.field_4).normalize();
         Vec3d var24 = var8.add(var23.multiply(var9 * this.field_6));
         Vec3d var25 = var20.add(var23.multiply(var21 * this.field_6));
         this.field_4
            .stroke(
               var8,
               var20,
               var9 * this.field_6 * 2.9,
               var21 * this.field_6 * 2.9,
               ShapeRenderer.fn_1(this.field_9, this.field_10 / 12),
               ShapeRenderer.fn_1(this.field_9, this.field_10 / 12)
            );
         this.field_4.stroke(var8, var20, var9 * this.field_6 * 1.24, var21 * this.field_6 * 1.24, this.field_13, this.field_13);
         this.field_4.stroke(var8, var20, var9 * this.field_6, var21 * this.field_6, var11 % 3 == 0 ? this.field_15 : this.field_14, this.field_14);
         this.field_4.stroke(var24, var25, 0.023 * this.field_6, 0.024 * this.field_6, this.field_16, this.field_15);
         Vec3d var26 = var20.subtract(var23.multiply(var21 * this.field_6));
         this.field_4
            .stroke(var8.subtract(var23.multiply(var9 * this.field_6)), var26, 0.023 * this.field_6, 0.024 * this.field_6, this.field_17, this.field_13);
         if ((var11 & 1) == 1) {
            Vec3d var27 = var26.subtract(var23.multiply((0.06 + var12 * 0.1) * this.field_6)).add(this.field_4.field_3.multiply(-0.08 * this.field_6));
            this.field_4.tri(var8, var26, var27, this.field_16, this.field_15, this.field_12);
         }

         var8 = var20;
         var9 = var21;
      }

      this.fn_8(var8, var1);
      if (this.field_11) {
         for (int var28 = 0; var28 < 17; var28++) {
            double var29 = (this.field_7 * 0.36 + var28 * 0.618 + 1.0 + this.field_8 / (Math.PI * 2)) % 1.0;
            double var30 = var29 * 5.0 + var28 * 1.32 + this.field_8;
            double var31 = 1.05 - 0.27 * var29;
            Vec3d var32 = this.fn_4(var6, var31 * Math.cos(var30), 3.6 * var29).add(this.field_4.field_4.multiply(var31 * Math.sin(var30) * this.field_6));
            this.field_4
               .glint(var32, (0.052 + 0.095 * Math.abs(Math.cos(var30 * 2.0))) * this.field_6, this.field_9, (int)(this.field_10 * Math.sin(var29 * Math.PI)));
         }
      }
   }

   void fn_8(Vec3d var1, double var2) {
      double var4 = Math.sin(var2) * 0.06;
      this.field_4.haze(this.fn_4(var1, 0.28, 0.2), 0.93 * this.field_6, this.field_9, this.field_10 * 2 / 5);

      for (int var6 = 1; var6 >= 0; var6--) {
         double var7 = var6 * 0.23;
         double var9 = var6 * 0.075;
         this.fn_5(var1, var7, 0.17, var7 - 0.39, 0.4 + var9, 0.067, 0.047, this.field_16, this.field_15);
         this.fn_5(var1, var7 - 0.39, 0.4 + var9, var7 - 0.64, 0.69 + var9, 0.05, 0.003, this.field_15, this.field_12);
         this.fn_5(var1, var7 - 0.38, 0.405 + var9, var7 - 0.72, 0.46 + var9, 0.044, 0.001, this.field_16, this.field_12);
         this.fn_5(var1, var7 - 0.18, 0.28 + var9 * 0.5, var7 - 0.29, 0.61 + var9, 0.04, 0.002, this.field_16, this.field_15);
      }

      for (int var13 = 0; var13 < 6; var13++) {
         double var15 = 0.36 - var13 * 0.113;
         double var18 = -0.4 - 0.25 * Math.sin(var13 * 0.51);
         this.fn_6(var1, 0.13, var15, -0.03, var15 - 0.2, var18, var15 - 0.1 + var4 + var13 * 0.012, this.field_13, this.field_17);
         this.fn_6(
            var1, 0.06, var15, -0.04, var15 - 0.11, var18, var15 - 0.1 + var4 + var13 * 0.012, var13 % 2 == 0 ? this.field_14 : this.field_15, this.field_12
         );
      }

      this.fn_5(var1, -0.035, 0.07, 0.3, 0.15, 0.212, 0.197, this.field_13, this.field_13);
      this.fn_5(var1, -0.042, 0.1, 0.27, 0.16, 0.164, 0.144, this.field_17, this.field_14);
      this.fn_5(var1, 0.18, 0.0, 0.51, -0.07, 0.124, 0.068, this.field_13, this.field_13);
      this.fn_5(var1, 0.17, -0.055, 0.51, -0.105, 0.052, 0.029, this.field_16, this.field_12);
      this.fn_5(var1, 0.25, 0.084, 0.58, 0.122, 0.09, 0.086, this.field_14, this.field_17);
      this.fn_5(var1, 0.3, 0.06, 0.65, 0.076, 0.046, 0.031, this.field_16, this.field_15);
      this.fn_5(var1, 0.5, 0.151, 0.6, 0.18, 0.052, 0.061, this.field_14, this.field_15);
      this.fn_6(var1, 0.48, 0.037, 0.56, 0.037, 0.5, -0.089, this.field_12, this.field_12);
      this.fn_6(var1, 0.3, 0.039, 0.35, 0.039, 0.34, -0.016, this.field_15, this.field_12);
      this.fn_6(var1, 0.05, 0.267, 0.33, 0.205, 0.27, 0.102, this.field_13, this.field_13);
      this.fn_6(var1, 0.12, 0.227, 0.29, 0.195, 0.255, 0.145, this.field_12, this.field_15);
      this.fn_5(var1, -0.15, 0.37, 0.3, 0.231, 0.012, 0.04, this.field_12, this.field_16);
      this.fn_5(var1, 0.29, 0.228, 0.412, 0.33, 0.04, 0.002, this.field_16, this.field_12);
      this.fn_6(var1, 0.02, -0.06, 0.24, -0.095, 0.1 + var4, -0.48, this.field_14, this.field_17);
      this.fn_6(var1, 0.11, -0.065, 0.24, -0.09, 0.29 + var4, -0.38, this.field_15, this.field_16);
      Vec3d var14 = this.fn_4(var1, 0.54, 0.14);

      for (int var16 = 1; var16 <= 16; var16++) {
         double var8 = var16 / 16.0;
         double var10 = var8 * 4.8;
         Vec3d var12 = this.fn_4(var1, 0.54 + 0.31 * Math.sin(var10) + var8 * 0.09, 0.13 + 0.22 * (Math.cos(var10) - 1.0) + var4 * var8);
         this.field_4.stroke(var14, var12, 0.015 * this.field_6 * (1.0 - var8 + 0.1), 0.013 * this.field_6 * (1.0 - var8 + 0.1), this.field_15, this.field_12);
         var14 = var12;
      }

      Vec3d var17 = this.fn_4(var1, 0.7, -0.16 + var4);
      this.field_4.haze(var17, this.field_6 * 0.19, this.field_9, this.field_10);
      this.field_4.haze(var17, this.field_6 * 0.087, 16777179, this.field_10);
      this.field_4.glint(var17, this.field_6 * 0.16, this.field_9, this.field_10);
   }
}
