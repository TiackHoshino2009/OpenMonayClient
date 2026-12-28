package dev.monayclient.render;

import dev.monayclient.format.TextFormatUtil;
import net.minecraft.client.MinecraftClient;

public class RenderHelper_7 {
   static MeshBuilder field_1;
   static int field_2;
   static double field_3;
   static double field_4;
   static double field_5;
   static double field_6;
   static final double[] field_7 = new double[256];

   RenderHelper_7() {
   }

   public static boolean fn_1(double var0, double var2, double var4, double var6) {
      if (field_2 == 0) {
         return false;
      }

      if (var4 < var0) {
         double var8 = var0;
         var0 = var4;
         var4 = var8;
      }

      if (var6 < var2) {
         double var10 = var2;
         var2 = var6;
         var6 = var10;
      }

      if (!(var4 < field_3) && !(var0 > field_5) && !(var6 < field_4) && !(var2 > field_6)) {
         if (field_2 > 64) {
            return true;
         }

         for (int var11 = 0; var11 < field_2 * 4; var11 += 4) {
            if (!(var4 < field_7[var11]) && !(var0 > field_7[var11 + 2]) && !(var6 < field_7[var11 + 1]) && !(var2 > field_7[var11 + 3])) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static void fn_2(
      double var0,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      TextFormatUtil var18,
      float var19
   ) {
      fn_4(var0, var2, var4, var6, var8, var10, var12, var14, var16, var18, var18, var19);
   }

   public static void fn_3(
      double var0,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      TextFormatUtil var18,
      float var19,
      double var20
   ) {
      int var22 = (int)Math.max(1L, Math.min(4096L, Math.round(var20 * 64.0)));
      fn_4(var0, var2, var4, var6, var8, var10, var12, var14, var16, var18, var18, Math.min(1.0F, var19) + 10.0F * var22);
   }

   public static void fn_4(
      double var0,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      double var16,
      TextFormatUtil var18,
      TextFormatUtil var19,
      float var20
   ) {
      if (field_1 == null) {
         field_1 = new MeshBuilder(VertexFormatType.ROUNDED_RECT, DrawPrimitiveMode.TRIANGLES, 256, 384);
      }

      if (!field_1.isBuilding()) {
         field_1.begin();
      }

      field_1.reserveQuad();
      float var21 = (float)var0;
      float var22 = (float)var2;
      float var23 = (float)var4;
      float var24 = (float)var6;
      float var25 = (float)var8;
      float var26 = (float)var10;
      float var27 = (float)var12;
      float var28 = (float)var14;
      float var29 = var18.field_15 / 255.0F;
      float var30 = var18.field_16 / 255.0F;
      float var31 = var18.field_17 / 255.0F;
      float var32 = var18.field_18 / 255.0F;
      float var33 = var19.field_15 / 255.0F;
      float var34 = var19.field_16 / 255.0F;
      float var35 = var19.field_17 / 255.0F;
      float var36 = var19.field_18 / 255.0F;
      double var37 = var0 - var16;
      double var39 = var2 - var16;
      double var41 = var4 + var16;
      double var43 = var6 + var16;
      int var45 = fn_5(var37, var39, var21, var22, var23, var24, var25, var26, var27, var28, var29, var30, var31, var32, var20);
      int var46 = fn_5(var37, var43, var21, var22, var23, var24, var25, var26, var27, var28, var29, var30, var31, var32, var20);
      int var47 = fn_5(var41, var43, var21, var22, var23, var24, var25, var26, var27, var28, var33, var34, var35, var36, var20);
      int var48 = fn_5(var41, var39, var21, var22, var23, var24, var25, var26, var27, var28, var33, var34, var35, var36, var20);
      field_1.quad(var45, var46, var47, var48);
      if (field_2 < 64) {
         int var49 = field_2 * 4;
         field_7[var49] = var37;
         field_7[var49 + 1] = var39;
         field_7[var49 + 2] = var41;
         field_7[var49 + 3] = var43;
      }

      if (field_2++ == 0) {
         field_3 = var37;
         field_4 = var39;
         field_5 = var41;
         field_6 = var43;
      } else {
         if (var37 < field_3) {
            field_3 = var37;
         }

         if (var39 < field_4) {
            field_4 = var39;
         }

         if (var41 > field_5) {
            field_5 = var41;
         }

         if (var43 > field_6) {
            field_6 = var43;
         }
      }
   }

   static int fn_5(
      double var0,
      double var2,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15,
      float var16
   ) {
      return field_1.vec2(var0, var2).float4(var4, var5, var6, var7).float4(var8, var9, var10, var11).float4(var12, var13, var14, var15).float1(var16).next();
   }

   public static void fn_6() {
      if (field_2 != 0) {
         field_2 = 0;
         RenderPassExecutor.fn_1().attachments(MinecraftClient.getInstance().getFramebuffer()).pipeline(OutlinePostRenderer.field_21).mesh(field_1).end();
      }
   }
}
