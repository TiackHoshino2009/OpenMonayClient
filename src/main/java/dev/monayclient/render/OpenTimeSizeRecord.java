package dev.monayclient.render;

import net.minecraft.util.math.Vec3d;

record OpenTimeSizeRecord(double open, double time, double size, double beat) {


   Vec3d point(int var1, double var2, double var4, double var6) {
      double var8 = this.time * 0.38;
      double var10 = 0.58 * var2 + 0.42 * Math.max(0.0, var4);
      double var12 = 0.09 + this.open * this.beat * (0.48 * Math.sin(var8 - var10) + 0.085 * Math.sin(2.0 * var8 - var10 - 0.35));
      double var14 = var2 * (0.32 + 0.68 * this.open);
      double var16 = var4 * (0.64 + 0.36 * this.open) + (1.0 - this.open) * (0.21 * var2 + 0.18 * Math.abs(var4));
      double var18 = var6
         - 0.48 * var4 * this.open
         + 0.17 * var2 * (1.0 - this.open)
         + 0.032 * Math.sin(this.time * 0.12 - var4) * var2 * (1.0 - this.open) * this.beat;
      double var20 = var14 * Math.cos(var12) - var18 * Math.sin(var12);
      double var22 = var14 * Math.sin(var12) + var18 * Math.cos(var12);
      return new Vec3d(var1 * (0.115 + var20 * this.size), 0.21 + var16 * this.size, 0.188 + var22 * this.size);
   }
}
