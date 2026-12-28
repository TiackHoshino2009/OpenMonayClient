package dev.monayclient.render.glass;

import dev.monayclient.format.TextFormatUtil;
import dev.monayclient.gui.GuiHelper_6;
import dev.monayclient.render.BackdropBlurRenderer;
import dev.monayclient.render.DrawPrimitiveMode;
import dev.monayclient.render.MeshBuilder;
import dev.monayclient.render.OutlinePostRenderer;
import dev.monayclient.render.RenderPassExecutor;
import dev.monayclient.render.VertexFormatType;
import dev.monayclient.render.gl.BufferOffsetLengthRecord;
import dev.monayclient.render.gl.GlUniformPool;
import dev.monayclient.render.gl.Std140ReaderWriter;
import dev.monayclient.render.gl.TextureRecord;
import net.minecraft.client.MinecraftClient;

public class GlassBatchRenderer {
   private static final int field_1 = new Std140ReaderWriter().putVec4().putVec4().get();
   private static final GlassBatchUniform field_2 = new GlassBatchUniform();
   private static final GlUniformPool<GlassBatchUniform> field_3 = new GlUniformPool<>("Monay - Glass batch UBO", field_1, 64);
   private static MeshBuilder field_4;
   private static int field_5;
   private static double field_6;
   private static double field_7;
   private static double field_8;
   private static double field_9;
   private static final double[] field_10 = new double[256];

   private GlassBatchRenderer() {
   }

   public static void fn_1() {
      field_3.clear();
   }

   public static boolean fn_2(double var0, double var2, double var4, double var6) {
      if (field_5 == 0) {
         return false;
      }

      if (!(var4 < field_6) && !(var0 > field_8) && !(var6 < field_7) && !(var2 > field_9)) {
         if (field_5 > 64) {
            return true;
         }

         for (int var8 = 0; var8 < field_5 * 4; var8 += 4) {
            if (!(var4 < field_10[var8]) && !(var0 > field_10[var8 + 2]) && !(var6 < field_10[var8 + 1]) && !(var2 > field_10[var8 + 3])) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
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
      boolean var19,
      double var20,
      float var22
   ) {
      if (var19 && BackdropBlurRenderer.fn_4() == null) {
         var19 = false;
      }

      if (field_4 == null) {
         field_4 = new MeshBuilder(VertexFormatType.ROUNDED_RECT, DrawPrimitiveMode.TRIANGLES, 64, 96);
      }

      if (!field_4.isBuilding()) {
         field_4.begin();
      }

      field_4.reserveQuad();
      int var23 = (int)Math.max(0L, Math.min(255L, Math.round(var20 * 64.0))) + (var19 ? 256 : 0);
      float var24 = Math.max(0.0F, Math.min(1.0F, var22)) + 10.0F * var23;
      float var25 = (float)var0;
      float var26 = (float)var2;
      float var27 = (float)var4;
      float var28 = (float)var6;
      float var29 = (float)var8;
      float var30 = (float)var10;
      float var31 = (float)var12;
      float var32 = (float)var14;
      float var33 = var18.field_15 / 255.0F;
      float var34 = var18.field_16 / 255.0F;
      float var35 = var18.field_17 / 255.0F;
      float var36 = var18.field_18 / 255.0F;
      double var37 = var0 - var16;
      double var39 = var2 - var16;
      double var41 = var4 + var16;
      double var43 = var6 + var16;
      int var45 = fn_4(var37, var39, var25, var26, var27, var28, var29, var30, var31, var32, var33, var34, var35, var36, var24);
      int var46 = fn_4(var37, var43, var25, var26, var27, var28, var29, var30, var31, var32, var33, var34, var35, var36, var24);
      int var47 = fn_4(var41, var43, var25, var26, var27, var28, var29, var30, var31, var32, var33, var34, var35, var36, var24);
      int var48 = fn_4(var41, var39, var25, var26, var27, var28, var29, var30, var31, var32, var33, var34, var35, var36, var24);
      field_4.quad(var45, var46, var47, var48);
      if (field_5 < 64) {
         int var49 = field_5 * 4;
         field_10[var49] = var37;
         field_10[var49 + 1] = var39;
         field_10[var49 + 2] = var41;
         field_10[var49 + 3] = var43;
      }

      if (field_5++ == 0) {
         field_6 = var37;
         field_7 = var39;
         field_8 = var41;
         field_9 = var43;
      } else {
         if (var37 < field_6) {
            field_6 = var37;
         }

         if (var39 < field_7) {
            field_7 = var39;
         }

         if (var41 > field_8) {
            field_8 = var41;
         }

         if (var43 > field_9) {
            field_9 = var43;
         }
      }
   }

   private static int fn_4(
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
      return field_4.vec2(var0, var2).float4(var4, var5, var6, var7).float4(var8, var9, var10, var11).float4(var12, var13, var14, var15).float1(var16).next();
   }

   public static void fn_5() {
      if (field_5 != 0) {
         field_5 = 0;
         TextureRecord var0 = BackdropBlurRenderer.fn_7();
         if (var0 == null) {
            var0 = BackdropBlurRenderer.fn_9();
         }

         double var1 = GuiHelper_6.fn_8();
         field_2.field_1 = (float)(MinecraftClient.getInstance().getFramebuffer().textureWidth / var1);
         field_2.field_2 = (float)(MinecraftClient.getInstance().getFramebuffer().textureHeight / var1);
         field_2.field_3 = BackdropBlurRenderer.fn_16();
         field_2.field_4 = BackdropBlurRenderer.fn_17();
         field_2.field_5 = BackdropBlurRenderer.fn_18();
         field_2.field_6 = BackdropBlurRenderer.fn_19();
         BufferOffsetLengthRecord var3 = field_3.write(field_2);
         RenderPassExecutor.fn_1()
            .attachments(MinecraftClient.getInstance().getFramebuffer())
            .pipeline(OutlinePostRenderer.field_22)
            .mesh(field_4)
            .uniform("GlassBatchData", var3)
            .sampler("u_BlurTex", var0, BackdropBlurRenderer.fn_6())
            .end();
      }
   }
}
