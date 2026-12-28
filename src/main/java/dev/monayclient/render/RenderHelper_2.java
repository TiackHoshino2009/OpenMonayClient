package dev.monayclient.render;

import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;

public final class RenderHelper_2 {
   static final Identifier field_1 = Identifier.of("monayclient", "textures/gui/monay.png");
   static final int field_2 = -16052176;
   static final int field_3 = -3378;
   static final double[][] field_4 = new double[][]{
      {2.28, -0.17, 0.1}, {2.01, 0.6, 0.06}, {1.59, 1.01, 0.04}, {1.03, 1.24, 0.05}, {0.49, 1.2, 0.04}, {0.13, 0.82, 0.0}, {0.0, 0.0, 0.0}
   };
   final Entry field_5;
   final VertexConsumer field_6;
   final int field_7;
   final int field_8;
   final int field_9;
   final int field_10;

   RenderHelper_2(MatrixStack var1, VertexConsumerProvider var2, int var3, int var4, int var5, boolean var6) {
      this.field_5 = var1.peek();
      this.field_6 = var2.getBuffer(RenderLayers.entityTranslucent(field_1));
      this.field_7 = var3;
      this.field_8 = var6 ? 15728880 : var3;
      this.field_9 = var4;
      this.field_10 = var5;
   }

   public static void fn_1(
      MatrixStack var0, VertexConsumerProvider var1, int var2, double var3, double var5, double var7, double var9, int var11, int var12, boolean var13
   ) {
      RenderHelper_2 var14 = new RenderHelper_2(var0, var1, var2, var11, var12, var13);
      OpenTimeSizeRecord var15 = new OpenTimeSizeRecord(var3, var5, var7, var9);
      var14.fn_6(-1, var15);
      var14.fn_6(1, var15);
   }

   static int fn_2(int var0, int var1, double var2) {
      double var4 = Math.clamp(var2, 0.0, 1.0);
      int var6 = 0;

      for (int var7 = 0; var7 <= 24; var7 += 8) {
         var6 |= (int)Math.round((var0 >>> var7 & 0xFF) * (1.0 - var4) + (var1 >>> var7 & 0xFF) * var4) << var7;
      }

      return var6;
   }

   void fn_3(Vec3d var1, int var2, int var3, Vec3d var4) {
      this.field_6
         .vertex(this.field_5, (float)var1.x, (float)var1.y, (float)var1.z)
         .color(var2)
         .texture(0.84472656F, 0.0087890625F)
         .overlay(OverlayTexture.DEFAULT_UV)
         .light(var3)
         .normal(this.field_5, (float)var4.x, (float)var4.y, (float)var4.z);
   }

   void fn_4(Vec3d var1, Vec3d var2, Vec3d var3, Vec3d var4, int var5, int var6, int var7, int var8, int var9) {
      Vec3d var10 = var2.subtract(var1).crossProduct(var3.subtract(var1)).normalize();
      if (var10.z < 0.0) {
         var10 = var10.negate();
      }

      if (var10.lengthSquared() < 0.1) {
         var10 = new Vec3d(0.0, 0.0, 1.0);
      }

      this.fn_3(var1, var5, var9, var10);
      this.fn_3(var2, var6, var9, var10);
      this.fn_3(var3, var7, var9, var10);
      this.fn_3(var4, var8, var9, var10);
   }

   void fn_5(Vec3d var1, Vec3d var2, double var3, double var5, int var7, int var8) {
      Vec3d var9 = var2.subtract(var1).normalize();
      Vec3d var10 = new Vec3d(-var9.y, var9.x, 0.0).normalize();
      Vec3d var11 = var9.crossProduct(var10);
      Vec3d var12 = var1.add(var10.multiply(var3));
      Vec3d var13 = var2.add(var10.multiply(var5));
      int var14 = fn_2(var7, -16052176, 0.55);

      for (int var15 = 1; var15 <= 5; var15++) {
         Vec3d var16 = var10.multiply(Math.cos(var15 * 2 * Math.PI / 5.0)).add(var11.multiply(Math.sin(var15 * 2 * Math.PI / 5.0)));
         Vec3d var17 = var1.add(var16.multiply(var3));
         Vec3d var18 = var2.add(var16.multiply(var5));
         int var19 = var15 == 2 ? fn_2(var7, -3378, 0.4) : (var15 >= 4 ? var14 : var7);
         this.fn_4(var12, var13, var18, var17, var19, var19, var19, var19, var8);
         var12 = var17;
         var13 = var18;
      }
   }

   void fn_6(int var1, OpenTimeSizeRecord var2) {
      Vec3d var3 = var2.point(var1, 0.0, 0.0, 0.0);
      Vec3d var4 = var2.point(var1, 0.54, -0.07, 0.23);
      Vec3d var5 = var2.point(var1, 1.12, -0.47, 0.16);
      Vec3d var6 = var2.point(var1, 1.28, -0.81, 0.18);
      int var7 = fn_2(this.field_9, -16052176, 0.75);
      int var8 = fn_2(this.field_10, -3378, 0.52);
      Vec3d var9 = null;

      for (int var10 = 0; var10 < field_4.length; var10++) {
         double[] var11 = field_4[var10];
         Vec3d var12 = var2.point(var1, var11[0], var11[1], var11[2]);
         if (var9 != null) {
            Vec3d var13 = var9;

            for (int var14 = 1; var14 <= 6; var14++) {
               double var15 = var14 / 6.0;
               double var17 = Math.sin(Math.PI * var15);
               Vec3d var19 = var9.lerp(var12, var15).lerp(var5, var17 * (var10 == 6 ? 0.07 : 0.19)).add(0.0, 0.0, 0.055 * var17 * var2.size());
               Vec3d var20 = var5.lerp(var13, 0.57).add(0.0, 0.0, 0.046 * var2.size());
               Vec3d var21 = var5.lerp(var19, 0.57).add(0.0, 0.0, 0.046 * var2.size());
               Vec3d var22 = var5.lerp(var13, 0.951);
               Vec3d var23 = var5.lerp(var19, 0.951);
               int var24 = fn_2(var7, this.field_9, 0.53 + 0.28 * var17);
               int var25 = fn_2(this.field_9, -16052176, 0.38);
               int var26 = fn_2(this.field_9, this.field_10, 0.52 + 0.42 * Math.cos(var2.time() * 0.21 - var10 * 0.9 - var15));
               this.fn_4(var5, var20, var21, var5, var7, var24, var24, var7, this.field_7);
               this.fn_4(var20, var22, var23, var21, var24, var25, var25, var24, this.field_7);
               this.fn_4(var22, var13, var19, var23, var25, var26, var26, var25, this.field_8);
               if ((var14 == 2 || var14 == 5) && var10 < 6) {
                  Vec3d var27 = var20.lerp(var21, 0.5);
                  Vec3d var28 = var27.lerp(var5, 0.38);
                  this.fn_4(var28, var20.lerp(var27, 0.5), var27.lerp(var13, 0.19), var21.lerp(var27, 0.5), var24, var26, var8, var26, this.field_8);
               }

               var13 = var19;
            }
         }

         if (var10 < 6) {
            Vec3d var29 = var5.lerp(var12, 0.48).add(0.0, 0.0, 0.046 * var2.size());
            this.fn_5(var5, var29, var10 == 0 ? 0.044 : 0.021, 0.018, var7, this.field_7);
            this.fn_5(var29, var12, 0.018, 0.006, this.field_10, this.field_8);
            this.fn_5(var12, var12.add(var12.subtract(var29).normalize().multiply(0.12 * var2.size())), 0.022, 0.001, var8, this.field_8);
         }

         var9 = var12;
      }

      this.fn_5(var3, var4, 0.069, 0.056, var7, this.field_7);
      this.fn_5(var4, var5, 0.056, 0.044, this.field_10, this.field_8);
      this.fn_5(var5, var6, 0.056, 0.002, var8, this.field_8);
      this.fn_5(var5, var2.point(var1, 1.49, -0.65, 0.11), 0.036, 0.001, this.field_10, this.field_8);
      this.fn_5(var3, var5, 0.027, 0.015, this.field_10, this.field_8);
   }
}
