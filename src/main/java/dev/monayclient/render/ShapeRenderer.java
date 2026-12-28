package dev.monayclient.render;

import dev.monayclient.format.TextFormatUtil;
import net.minecraft.client.render.Camera;
import net.minecraft.util.math.Vec3d;

public final class ShapeRenderer {
   public final Renderer3D field_1;
   public final Vec3d field_2;
   public final Vec3d field_3;
   public final Vec3d field_4;
   private static final double field_5 = Math.PI * 2;

   public ShapeRenderer(Renderer3D var1, Camera var2) {
      this.field_1 = var1;
      this.field_2 = Vec3d.fromPolar(0.0F, var2.getYaw() + 90.0F);
      this.field_3 = Vec3d.fromPolar(var2.getPitch() - 90.0F, var2.getYaw());
      this.field_4 = Vec3d.fromPolar(var2.getPitch(), var2.getYaw());
   }

   public static TextFormatUtil fn_1(int var0, int var1) {
      return new TextFormatUtil(var0 >> 16 & 0xFF, var0 >> 8 & 0xFF, var0 & 0xFF, Math.clamp(var1, 0, 255));
   }

   public Vec3d plane(Vec3d var1, double var2, double var4) {
      return var1.add(this.field_2.x * var2 + this.field_3.x * var4, this.field_3.y * var4, this.field_2.z * var2 + this.field_3.z * var4);
   }

   public void face(Vec3d var1, Vec3d var2, Vec3d var3, Vec3d var4, TextFormatUtil var5, TextFormatUtil var6, TextFormatUtil var7, TextFormatUtil var8) {
      this.field_1.gradientQuad(var1.x, var1.y, var1.z, var2.x, var2.y, var2.z, var3.x, var3.y, var3.z, var4.x, var4.y, var4.z, var6, var7, var8, var5);
   }

   public void tri(Vec3d var1, Vec3d var2, Vec3d var3, TextFormatUtil var4, TextFormatUtil var5, TextFormatUtil var6) {
      this.face(var1, var2, var3, var3, var4, var5, var6, var6);
   }

   public void stroke(Vec3d var1, Vec3d var2, double var3, double var5, TextFormatUtil var7, TextFormatUtil var8) {
      Vec3d var9 = var2.subtract(var1).crossProduct(this.field_4).normalize();
      Vec3d var10 = var9.multiply(var3);
      Vec3d var11 = var9.multiply(var5);
      this.face(var1.add(var10), var1.subtract(var10), var2.subtract(var11), var2.add(var11), var7, var7, var8, var8);
   }

   public void haze(Vec3d var1, double var2, int var4, int var5) {
      TextFormatUtil var6 = fn_1(var4, var5);
      TextFormatUtil var7 = fn_1(var4, 0);
      Vec3d var8 = this.plane(var1, var2, 0.0);

      for (int var9 = 1; var9 <= 16; var9++) {
         double var10 = var9 * (Math.PI * 2) / 16.0;
         Vec3d var12 = this.plane(var1, Math.cos(var10) * var2, Math.sin(var10) * var2);
         this.tri(var1, var8, var12, var6, var7, var7);
         var8 = var12;
      }
   }

   public void glint(Vec3d var1, double var2, int var4, int var5) {
      TextFormatUtil var6 = fn_1(16777202, var5);
      TextFormatUtil var7 = fn_1(var4, 0);

      for (int var8 = 0; var8 < 4; var8++) {
         double var9 = var8 * Math.PI / 2.0;
         Vec3d var11 = this.plane(var1, var2 * Math.cos(var9), var2 * 1.22 * Math.sin(var9));
         this.face(
            this.plane(var1, -var2 * 0.16 * Math.sin(var9), var2 * 0.16 * Math.cos(var9)),
            var1,
            this.plane(var1, var2 * 0.16 * Math.sin(var9), -var2 * 0.16 * Math.cos(var9)),
            var11,
            var6,
            var6,
            var6,
            var7
         );
      }
   }

   public void ring(Vec3d var1, double var2, double var4, int var6, int var7, double var8) {
      int var10 = var2 > 1.0 ? 56 : 36;
      TextFormatUtil var11 = fn_1(var6, var7);
      TextFormatUtil var12 = fn_1(var6, 0);
      TextFormatUtil var13 = fn_1(16777195, (int)(var7 * 0.84));
      Vec3d var14 = var1.add(var2 - var4, 0.0, 0.0);
      Vec3d var15 = var1.add(var2, 0.0, 0.0);
      Vec3d var16 = var1.add(var2 + var4, 0.0, 0.0);

      for (int var17 = 1; var17 <= var10; var17++) {
         double var18 = (Math.PI * 2) * var17 / var10;
         double var20 = Math.cos(var18);
         double var22 = Math.sin(var18);
         Vec3d var24 = var1.add((var2 - var4) * var20, 0.0, (var2 - var4) * var22);
         Vec3d var25 = var1.add(var2 * var20, 0.0, var2 * var22);
         Vec3d var26 = var1.add((var2 + var4) * var20, 0.0, (var2 + var4) * var22);
         this.face(var14, var15, var25, var24, var12, var11, var11, var12);
         this.face(var15, var16, var26, var25, var11, var12, var12, var11);
         if (Math.cos(var18 * 3.0 - var8) > 0.08) {
            this.stroke(var15, var25, var4 * 0.092, var4 * 0.092, var13, var13);
         }

         var14 = var24;
         var15 = var25;
         var16 = var26;
      }
   }
}
