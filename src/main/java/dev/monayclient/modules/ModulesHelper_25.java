package dev.monayclient.modules;

import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;

final class ModulesHelper_25 {
   final VertexConsumer field_1;
   final Entry field_2;
   final int field_3;

   ModulesHelper_25(MatrixStack var1, VertexConsumerProvider var2, int var3) {
      this.field_2 = var1.peek();
      this.field_1 = var2.getBuffer(RenderLayers.entityCutoutNoCull(Identifier.of("monayclient", "textures/gui/monay.png")));
      this.field_3 = var3;
   }

   void fn_1(Vec3d var1, int var2, Vec3d var3) {
      this.field_1
         .vertex(this.field_2, (float)var1.x, (float)var1.y, (float)var1.z)
         .color(0xFF000000 | var2)
         .texture(0.84472656F, 0.0087890625F)
         .overlay(OverlayTexture.DEFAULT_UV)
         .light(this.field_3)
         .normal(this.field_2, (float)var3.x, (float)var3.y, (float)var3.z);
   }

   void fn_2(Vec3d var1, Vec3d var2, Vec3d var3, Vec3d var4, int var5) {
      Vec3d var6 = var2.subtract(var1).crossProduct(var3.subtract(var1)).normalize();
      this.fn_1(var1, var5, var6);
      this.fn_1(var2, var5, var6);
      this.fn_1(var3, var5, var6);
      this.fn_1(var4, var5, var6);
   }

   void fn_3(double var1, int var3, int var4, double... var5) {
      int var6 = var5.length / 2;
      Vec3d[] var7 = new Vec3d[var6];
      Vec3d[] var8 = new Vec3d[var6];

      for (int var9 = 0; var9 < var6; var9++) {
         var7[var9] = new Vec3d(var5[2 * var9], var5[2 * var9 + 1], var1);
         var8[var9] = var7[var9].add(0.0, 0.0, -2.0 * var1);
      }

      for (int var11 = 1; var11 < var6 - 1; var11++) {
         this.fn_2(var7[0], var7[var11], var7[var11 + 1], var7[var11 + 1], var3);
         this.fn_2(var8[0], var8[var11 + 1], var8[var11], var8[var11], var3);
      }

      for (int var12 = 0; var12 < var6; var12++) {
         int var10 = (var12 + 1) % var6;
         this.fn_2(var7[var12], var8[var12], var8[var10], var7[var10], var4);
      }
   }

   void fn_4(double var1, double var3, double var5, double var7, double var9, int var11, int var12) {
      this.fn_3(var9, var11, var12, var1 - var5, var3 - var7, var1 + var5, var3 - var7, var1 + var5, var3 + var7, var1 - var5, var3 + var7);
   }

   void fn_5(boolean var1, boolean var2) {
      int var3 = var1 ? 16764505 : 16770996;
      int var4 = var1 ? 9131291 : 9782386;
      int var5 = var1 ? 885883 : 7880426;
      int var6 = var1 ? 4653006 : 16743132;
      int var7 = var1 ? 1129797 : 3154276;
      this.fn_4(0.0, 0.07, 0.024, 0.282, 0.021, var7, 463650);

      for (int var8 = 0; var8 < 10; var8++) {
         this.fn_4(0.0, -0.155 + 0.031 * var8, 0.027, 0.008, 0.024, var8 % 3 == 0 ? var3 : var5, var7);
      }

      this.fn_3(0.031, var3, var4, -0.054, -0.181, 0.0, -0.253, 0.054, -0.181, 0.0, -0.153);
      this.fn_3(0.034, var6, var5, -0.023, -0.188, 0.0, -0.224, 0.023, -0.188, 0.0, -0.171);
      if (var2) {
         this.fn_4(0.007, -0.026, 0.062, 0.084, 0.056, 1581113, 3160920);
         this.fn_4(0.014, -0.134, 0.079, 0.038, 0.072, var7, var5);
         this.fn_4(0.012, -0.119, 0.08, 0.008, 0.074, var3, var4);

         for (int var10 = 0; var10 < 4; var10++) {
            this.fn_4(-0.02, 0.024 - 0.034 * var10, 0.053 - var10 * 0.002, 0.015, 0.065, 4347251, 1713462);
         }

         this.fn_3(0.079, 2503505, 1054516, -0.013, 0.014, 0.024, -0.026, 0.078, 0.02, 0.056, 0.062);
         this.fn_4(0.056, 0.01, 0.008, 0.026, 0.081, var3, var4);
         this.fn_3(0.063, 1055787, var7, -0.055, -0.165, 0.185, -0.49, 0.37, -0.48, 0.08, -0.165);
      }

      if (var1) {
         this.fn_4(0.0, 0.302, 0.038, 0.169, 0.034, var5, var7);
         this.fn_3(0.031, var3, var4, -0.088, 0.237, -0.24, 0.265, -0.31, 0.478, -0.063, 0.417, 0.019, 0.348);
         this.fn_3(0.035, var7, var4, -0.107, 0.265, -0.218, 0.287, -0.278, 0.455, -0.062, 0.393, 0.019, 0.349);
         this.fn_3(0.037, var5, var7, -0.139, 0.275, -0.22, 0.29, -0.255, 0.422, -0.135, 0.377, -0.068, 0.33);
         this.fn_3(0.039, var6, var5, -0.167, 0.317, -0.248, 0.406, -0.168, 0.37, -0.122, 0.336);
         this.fn_3(0.022, 15663096, var6, -0.233, 0.243, -0.304, 0.316, -0.337, 0.452, -0.307, 0.49, -0.255, 0.345);
         this.fn_3(0.025, var3, var4, 0.005, 0.296, 0.135, 0.314, 0.231, 0.441, 0.043, 0.386);
         this.fn_3(0.028, var7, var5, 0.057, 0.333, 0.136, 0.341, 0.206, 0.423, 0.097, 0.38);
         this.fn_3(0.038, var3, var4, -0.058, 0.386, 0.018, 0.548, 0.069, 0.386, 0.004, 0.278);
      } else {
         this.fn_3(0.022, var7, var5, -0.12, 0.285, -0.03, 0.138, 0.084, 0.217, 0.043, 0.371, -0.072, 0.622);
         this.fn_3(0.024, var5, var7, -0.118, 0.29, -0.044, 0.188, -0.003, 0.278, -0.072, 0.612);
         this.fn_3(0.026, var6, var5, -0.072, 0.622, -0.002, 0.277, 0.048, 0.365);
         this.fn_3(0.026, 16250111, var6, -0.141, 0.265, -0.11, 0.37, -0.072, 0.622, -0.078, 0.328, -0.053, 0.24);
         this.fn_3(0.028, var3, var4, -0.169, 0.237, -0.01, 0.139, 0.137, 0.145, 0.045, 0.217);
         this.fn_3(0.032, var7, var5, -0.115, 0.224, 0.0, 0.142, 0.144, 0.17, 0.042, 0.209);
         this.fn_3(0.034, var6, var5, -0.09, 0.217, -0.01, 0.173, 0.05, 0.19);
      }

      double var11 = var1 ? 0.34 : 0.2;
      this.fn_3(0.048, var3, var4, -0.082, var11, 0.0, var11 - 0.093, 0.081, var11, 0.0, var11 + 0.094);
      this.fn_3(0.051, var5, var7, -0.058, var11, 0.0, var11 - 0.072, 0.058, var11, 0.0, var11 + 0.072);
      this.fn_3(0.054, var6, var7, -0.038, var11, 0.0, var11 - 0.052, 0.038, var11, 0.0, var11 + 0.052);
      this.fn_3(0.055, 16777215, var6, -0.019, var11, 0.0, var11 - 0.025, 0.016, var11, 0.0, var11 + 0.046);
   }
}
