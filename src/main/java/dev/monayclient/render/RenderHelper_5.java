package dev.monayclient.render;

import dev.monayclient.modules.JadeDragonPeachCatEnum;
import dev.monayclient.modules.ModelPresetGroup;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;

public final class RenderHelper_5 {
   static final Identifier field_1 = Identifier.of("monayclient", "textures/gui/monay.png");
   static final int field_2 = 1515575;
   static final int field_3 = 16774631;
   static final int field_4 = 16761411;
   static final int field_5 = 14693701;
   static final float[] field_6 = fn_1(22, 14);
   static final float[] field_7 = fn_1(12, 8);
   static final float[] field_8 = fn_1(8, 6);
   final MatrixStack field_9;
   final VertexConsumer field_10;
   final int field_11;
   final int field_12;
   final JadeDragonPeachCatEnum field_13;
   final int field_14;
   final int field_15;
   final int field_16;
   final float field_17;
   final boolean field_18;
   final boolean field_19;
   final boolean field_20;
   final boolean field_21;

   RenderHelper_5(MatrixStack var1, VertexConsumerProvider var2, JadeDragonPeachCatEnum var3, int var4, int var5, float var6) {
      this.field_9 = var1;
      this.field_13 = var3;
      this.field_11 = var4;
      this.field_12 = var5;
      this.field_17 = var6;
      this.field_10 = var2.getBuffer(RenderLayers.entityCutoutNoCull(field_1));
      this.field_18 = var3 == JadeDragonPeachCatEnum.Panda;
      this.field_19 = var3 == JadeDragonPeachCatEnum.FireFox;
      this.field_20 = var3 == JadeDragonPeachCatEnum.PeachCat;
      this.field_21 = var3 == JadeDragonPeachCatEnum.JadeDragon;

      this.field_14 = switch (this.field_13) {
         case PeachCat -> 16749485;
         case Panda -> 15857407;
         case FireFox -> 15890226;
         case JadeDragon -> 1292180;
      };
      this.field_15 = this.field_21 ? 16694598 : (this.field_18 ? 1515575 : (this.field_19 ? 6369836 : 11946621));
      this.field_16 = this.field_21 ? 480610 : (this.field_20 ? 9785992 : (this.field_18 ? 1022100 : 11809318));
   }

   static float[] fn_1(int var0, int var1) {
      float[] var2 = new float[var0 * var1 * 12];
      int var3 = 0;
      int[] var4 = new int[]{0, 0, 1, 1};
      int[] var5 = new int[]{0, 1, 1, 0};

      for (int var6 = 0; var6 < var1; var6++) {
         for (int var7 = 0; var7 < var0; var7++) {
            for (int var8 = 0; var8 < 4; var8++) {
               double var9 = (Math.PI * 2) * (var7 + var4[var8]) / var0;
               double var11 = Math.PI * ((double)(var6 + var5[var8]) / var1 - 0.5);
               var2[var3++] = (float)(Math.cos(var11) * Math.cos(var9));
               var2[var3++] = (float)Math.sin(var11);
               var2[var3++] = (float)(Math.cos(var11) * Math.sin(var9));
            }
         }
      }

      return var2;
   }

   void fn_2(double var1, double var3, double var5, double var7, double var9, double var11, int var13) {
      float[] var14 = !(var7 >= 3.3) && !(var9 >= 4.0) ? (!(var7 >= 1.0) && !(var9 >= 1.4) ? field_8 : field_7) : field_6;
      Entry var15 = this.field_9.peek();
      float var16 = (float)(1.0 / var7);
      float var17 = (float)(1.0 / var9);
      float var18 = (float)(1.0 / var11);

      for (int var19 = 0; var19 < var14.length; var19 += 3) {
         float var20 = var14[var19];
         float var21 = var14[var19 + 1];
         float var22 = var14[var19 + 2];
         float var23 = var20 * var16;
         float var24 = var21 * var17;
         float var25 = var22 * var18;
         float var26 = (float)(1.0 / Math.sqrt(var23 * var23 + var24 * var24 + var25 * var25));
         this.field_10
            .vertex(var15, (float)((var1 + var20 * var7) / 16.0), (float)((var3 + var21 * var9) / 16.0), (float)((var5 + var22 * var11) / 16.0))
            .color(var13 | 0xFF000000)
            .texture(0.84472656F, 0.0087890625F)
            .overlay(this.field_12)
            .light(this.field_11)
            .normal(var15, var23 * var26, var24 * var26, var25 * var26);
      }
   }

   void fn_3(double var1, double var3, double var5, double var7) {
      this.field_9.push();
      this.field_9.translate(var1 / 16.0, var3 / 16.0, var5 / 16.0);
      this.field_9.multiply(RotationAxis.POSITIVE_Z.rotation((float)var7));
   }

   void fn_4(ModelPart var1, double var2, double var4, double var6, double var8) {
      this.field_9.push();
      if (var1 != null) {
         var1.applyTransform(this.field_9);
      } else {
         this.field_9.translate(var2 / 16.0, var4 / 16.0, var6 / 16.0);
         this.field_9.multiply(RotationAxis.POSITIVE_X.rotation((float)var8));
      }
   }

   void fn_5() {
      this.fn_2(0.0, -4.0, 0.0, 5.05, 4.55, 4.66, this.field_14);
      this.fn_2(0.0, -2.83, -2.45, 4.52, 3.05, 2.49, this.field_21 ? 10223585 : 16774631);

      for (int var4 : new int[]{-1, 1}) {
         if (this.field_18) {
            this.fn_2(var4 * 3.79, -7.19, 0.2, 1.78, 1.92, 1.24, 1515575);
            this.fn_2(var4 * 3.87, -7.27, -0.53, 1.1, 1.22, 0.55, 3949152);
            this.fn_3(var4 * 2.03, -4.21, -4.04, var4 * 0.43);
            this.fn_2(0.0, 0.0, 0.0, 1.32, 1.65, 0.73, 1515575);
            this.field_9.pop();
         } else if (!this.field_21) {
            this.fn_3(var4 * 3.27, -7.25, -0.36, var4 * 0.39);
            this.fn_2(0.0, 0.0, 0.0, 1.56, 2.47, 1.17, this.field_14);
            this.fn_2(0.0, -1.26, 0.0, 1.05, 1.88, 0.84, this.field_19 ? 1515575 : this.field_14);
            this.fn_2(0.0, -0.51, -0.79, 0.94, 1.73, 0.46, this.field_19 ? 16763544 : 16764106);
            this.field_9.pop();
         } else {
            this.fn_3(var4 * 3.27, -8.07, 0.56, var4 * 0.48);
            this.fn_2(0.0, 0.0, 0.0, 0.85, 2.39, 0.86, 16761411);
            this.fn_2(-var4 * 0.68, -0.18, 0.0, 0.82, 0.48, 0.51, 16761411);
            this.fn_2(-var4 * 1.13, -0.77, 0.0, 0.39, 0.94, 0.41, 16770954);
            this.field_9.pop();
            this.fn_3(var4 * 4.71, -4.71, 0.83, var4 * 1.04);
            this.fn_2(0.0, 0.0, 0.0, 1.05, 1.93, 0.83, this.field_16);
            this.field_9.pop();

            for (int var5 = 0; var5 < 3; var5++) {
               this.fn_2(var4 * (4.44 - var5 * 0.18), -3.08 + var5 * 0.93, 0.02, 0.84, 0.75, 0.78, 16761411);
            }

            this.fn_3(var4 * 1.98, -5.84, -4.02, var4 * -0.33);
            this.fn_2(0.0, 0.0, 0.0, 1.23, 0.38, 0.37, 16761411);
            this.field_9.pop();
         }

         this.fn_2(var4 * 1.92, -4.24, -4.37, 0.74, 1.03, 0.6, 1515575);
         this.fn_2(var4 * 1.95, -4.07, -4.84, 0.41, 0.62, 0.17, this.field_21 ? 555128 : 5321543);
         this.fn_2(var4 * 1.82, -4.56, -4.94, 0.22, 0.25, 0.12, 16777215);
         this.fn_2(var4 * 2.84, -2.6, -4.37, 0.79, 0.39, 0.25, 16746899);
         this.fn_2(var4 * 0.45, -2.04, -4.94, 0.63, 0.51, 0.22, 1515575);
         this.fn_2(var4 * 0.45, -2.18, -4.98, 0.68, 0.47, 0.24, this.field_21 ? 10223585 : 16774631);
         if (this.field_20 || this.field_21) {
            for (int var8 = 0; var8 < 2; var8++) {
               this.fn_3(var4 * 4.28, -2.43 + var8 * 0.59, -3.17, var4 * (var8 == 0 ? -0.09 : 0.21));
               this.fn_2(0.0, 0.0, 0.0, 1.37, 0.089, 0.12, this.field_21 ? 16761411 : this.field_15);
               this.field_9.pop();
            }
         }
      }

      this.fn_2(0.0, -2.75, -5.02, 0.48, 0.34, 0.28, this.field_20 ? this.field_15 : 1515575);
      if (this.field_21) {
         for (int var6 = 0; var6 < 4; var6++) {
            this.fn_2(0.0, -8.52 + var6 * 0.32, -1.58 + var6 * 1.22, 0.75, 1.21, 0.74, this.field_16);
         }

         this.fn_2(0.0, -6.65, -3.77, 0.6, 0.96, 0.47, 16761411);
      }

      if (this.field_20) {
         this.fn_2(2.41, -7.38, -3.02, 0.76, 0.68, 0.52, 16761411);

         for (int var7 = 0; var7 < 5; var7++) {
            this.fn_2(2.41 + Math.cos(var7 * 1.257) * 0.94, -7.38 + Math.sin(var7 * 1.257) * 0.94, -2.81, 0.62, 0.68, 0.55, 16772076);
         }
      }
   }

   void fn_6() {
      this.fn_2(0.0, 6.05, 0.0, 4.41, 6.38, 3.01, this.field_16);
      this.fn_2(0.0, 7.29, -1.69, 3.57, 4.73, 1.77, this.field_14);
      this.fn_2(0.0, 1.33, -0.17, 4.78, 1.54, 3.52, 14693701);
      this.fn_2(0.0, 2.25, -2.33, 1.6, 1.28, 1.22, 16407109);
      this.fn_2(0.0, 5.47, -3.32, 1.58, 1.67, 0.3, 14693701);

      for (int var1 = 0; var1 < 5; var1++) {
         this.fn_3(0.0, 5.47, -3.61, var1 * 2 * Math.PI / 5.0);
         this.fn_2(0.0, -0.58, 0.0, 0.33, 0.73, 0.12, 16777066);
         this.field_9.pop();
      }

      this.fn_2(0.0, 10.38, 0.04, 4.01, 0.76, 2.96, 1515575);
      this.fn_2(0.0, 10.34, -2.86, 0.92, 0.78, 0.34, 16761411);
      if (ModelPresetGroup.modelExtras.get()) {
         if (this.field_18) {
            this.fn_2(0.0, 10.3, 3.22, 1.3, 1.33, 1.36, 1515575);
         } else {
            double var8 = Math.sin(this.field_17 * 0.14) * ModelPresetGroup.tailSwing.get();

            for (int var3 = 0; var3 < 12; var3++) {
               double var4 = var3 / 11.0;
               double var6 = this.field_19 ? 1.27 + Math.sin(Math.PI * var4) * 1.14 : (this.field_21 ? 1.44 - var4 : 0.95);
               this.fn_2(
                  var8 * var4 * 3.2,
                  10.51 - var4 * var4 * 6.42,
                  2.24 + 4.64 * Math.sin(var4 * 1.51),
                  var6,
                  var6,
                  var6,
                  var4 > 0.79 ? (this.field_21 ? 16761411 : 16774631) : this.field_14
               );
            }
         }
      }
   }

   void fn_7(int var1) {
      int var2 = this.field_18 ? 1515575 : this.field_16;
      this.fn_2(var1 * 0.94, 3.63, 0.0, 1.99, 5.36, 1.99, var2);
      this.fn_2(var1 * 0.94, 6.71, 0.0, 2.06, 0.87, 2.04, this.field_15);
      this.fn_2(var1 * 0.94, 8.66, -0.12, 1.96, 2.04, 1.91, this.field_18 ? 1515575 : this.field_14);
      this.fn_2(var1 * 0.94, 8.42, -1.47, 1.09, 1.16, 0.59, this.field_18 ? 16755886 : 16774631);
   }

   void fn_8(int var1) {
      this.fn_2(0.0, 4.58, 0.0, 1.99, 5.87, 2.04, this.field_18 ? 1515575 : this.field_16);
      this.fn_2(0.0, 9.61, -0.34, 2.16, 2.23, 2.66, this.field_14);
      this.fn_2(0.0, 10.06, -1.75, 1.92, 1.39, 1.62, this.field_18 ? 1515575 : 16774631);
      this.fn_2(0.0, 11.3, -0.51, 2.12, 0.75, 2.62, this.field_15);
   }

   public static void fn_9(MatrixStack var0, VertexConsumerProvider var1, PlayerEntityModel var2, JadeDragonPeachCatEnum var3, int var4, int var5, float var6) {
      RenderHelper_5 var7 = new RenderHelper_5(var0, var1, var3, var4, var5, var6);
      var7.fn_4(var2 == null ? null : var2.body, 0.0, 0.0, 0.0, 0.0);
      var7.fn_6();
      var0.pop();

      for (int var11 : new int[]{-1, 1}) {
         var7.fn_4(var2 == null ? null : (var11 == -1 ? var2.rightArm : var2.leftArm), var11 * 5, 2.0, 0.0, var11 * 0.15 * Math.sin(var6 * 0.12));
         var7.fn_7(var11);
         var0.pop();
         var7.fn_4(var2 == null ? null : (var11 == -1 ? var2.rightLeg : var2.leftLeg), var11 * 1.9, 12.0, 0.0, -var11 * 0.14 * Math.sin(var6 * 0.12));
         var7.fn_8(var11);
         var0.pop();
      }

      var7.fn_4(var2 == null ? null : var2.head, 0.0, 0.0, 0.0, 0.0);
      var7.fn_5();
      var0.pop();
   }
}
