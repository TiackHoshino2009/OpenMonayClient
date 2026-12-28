package dev.monayclient.modules;

import dev.monayclient.render.ShapeRenderer;
import net.minecraft.util.math.Vec3d;

final class ModulesHelper_37 {
   ModulesHelper_37() {
   }

   static void fn_1(ShapeRenderer var0, Vec3d var1, ThunderHelixEnum var2, double var3, double var5, int var7, int var8, boolean var9) {
      int var10 = (int)((var7 >>> 24) * Math.min(1.0, (1.0 - var3) * 2.6));
      Vec3d var11 = var1.add(0.0, 0.04, 0.0);
      double var12 = (0.12 + 1.8 * (1.0 - Math.pow(1.0 - var3, 3.0))) * var5;
      var0.ring(var11, var12, 0.1 * var5, var7, var10, var3 * 9.0);
      var0.ring(var11, 0.74 * var12, 0.036 * var5, var8, var10, -8.0 * var3);
      if (var2 != ThunderHelixEnum.Helix && var3 < 0.39) {
         int var14 = (int)(var10 * (1.0 - var3 / 0.39));

         for (int var15 = -1; var15 <= 1; var15++) {
            Vec3d var16 = var11;

            for (int var17 = 1; var17 <= 15; var17++) {
               double var18 = var17 / 15.0;
               double var20 = Math.sin(var17 * 27.37 + var15 * 4.41 + Math.floor(var3 * 13.0));
               Vec3d var22 = var11.add(var5 * (var15 * var18 * 0.98 + var20 * 0.25), var18 * 5.2 * var5, var5 * 0.22 * Math.cos(var17 * 12.2 + var15));
               double var23 = (var15 == 0 ? 0.042 : 0.016) * var5;
               var0.stroke(var16, var22, var23 * 4.0, var23 * 4.0, ShapeRenderer.fn_1(var8, var14 / 6), ShapeRenderer.fn_1(var7, var14 / 5));
               var0.stroke(var16, var22, var23, var23 * 0.67, ShapeRenderer.fn_1(16777213, var14), ShapeRenderer.fn_1(15989759, var14));
               var16 = var22;
            }
         }
      }

      double var30 = 3.3 * var3 * var5;
      if (var2 != ThunderHelixEnum.Thunder) {
         for (int var31 = -1; var31 <= 1; var31 += 2) {
            Vec3d var33 = null;

            for (int var35 = 0; var35 <= 36; var35++) {
               double var19 = var35 / 36.0;
               double var21 = (Math.PI * 2) * (var19 * 1.32 + var3 * 1.2) + var31 * Math.PI * 0.5;
               double var39 = var5 * (0.32 + 0.47 * Math.sin(Math.PI * var19)) * (1.0 - 0.54 * var3);
               Vec3d var25 = var11.add(var39 * Math.cos(var21), var30 + var19 * 2.12 * var5, var39 * Math.sin(var21));
               int var26 = CometColorGroup.fn_3(var7, var8, var19);
               int var27 = (int)(var10 * Math.sin(var19 * Math.PI));
               if (var33 != null) {
                  double var28 = var5 * (0.004 + 0.036 * Math.sin(var19 * Math.PI));
                  var0.stroke(var33, var25, var28 * 3.0, var28 * 3.0, ShapeRenderer.fn_1(var26, var27 / 5), ShapeRenderer.fn_1(var26, var27 / 5));
                  var0.stroke(var33, var25, var28, var28, ShapeRenderer.fn_1(var26, var27), ShapeRenderer.fn_1(16777199, var27));
               }

               if (var35 % 6 == 0) {
                  var0.glint(var25, 0.17 * var5, var26, var27);
               }

               var33 = var25;
            }
         }
      }

      Vec3d var32 = var11.add(0.0, (0.76 + 2.12 * var3) * var5, 0.0);
      var0.haze(var32, 0.83 * (1.0 - var3) * var5, var8, var10 / 2);
      var0.glint(var32, 0.6 * (1.0 - var3) * var5, var7, var10);
      if (var9) {
         for (int var34 = 0; var34 < 28; var34++) {
            double var36 = var34 * 2.399963 + 0.35 * var3;
            double var37 = (0.35 + var34 % 5 * 0.17) * var12;
            double var38 = Math.sin(Math.PI * var3) * (0.6 + var34 % 6 * 0.4) * var5;
            Vec3d var24 = var11.add(var37 * Math.cos(var36), var38, var37 * Math.sin(var36));
            int var40 = var34 % 2 == 0 ? var7 : var8;
            var0.stroke(
               var24,
               var24.add(-0.19 * Math.cos(var36), -0.31 * (1.0 - 2.0 * var3), -0.19 * Math.sin(var36)),
               0.035 * var5,
               0.002,
               ShapeRenderer.fn_1(var40, var10),
               ShapeRenderer.fn_1(var40, 0)
            );
            var0.glint(var24, 0.13 * var5, var40, var10);
         }
      }
   }
}
