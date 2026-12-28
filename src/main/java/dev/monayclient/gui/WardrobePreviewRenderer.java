package dev.monayclient.gui;

import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2fStack;

final class WardrobePreviewRenderer {
   private static final Identifier field_1 = Identifier.of("monayclient", "textures/gui/song_nui.png");
   private static final int field_2 = -11156;
   private static final float field_3 = (float) Math.PI;

   private WardrobePreviewRenderer() {
   }

   static void fn_1(DrawContext var0, int var1, int var2, boolean var3) {
      int var4 = Math.max(var1, Math.min((int)(var2 * 1672.0F / 941.0F), (int)(var1 * 1.045F)));
      int var5 = Math.max(var2, Math.min((int)(var1 * 941.0F / 1672.0F), (int)(var2 * 1.105F)));
      var0.drawTexture(RenderPipelines.GUI_TEXTURED, field_1, (var1 - var4) / 2, (var2 - var5) / 2, 0.0F, 0.0F, var4, var5, 1672, 941, 1672, 941);
      if (var3 && GuiManager.field_13) {
         double var6 = System.nanoTime() * 1.0E-9;
         Matrix3x2fStack var8 = var0.getMatrices();
         var8.pushMatrix();
         var8.scale(var1 / 1672.0F, var2 / 941.0F);

         try (GuiCanvas var9 = new GuiCanvas(var0)) {
            for (int var10 = 0; var10 < 92; var10++) {
               double var11 = (var10 * 0.61803398875 + var6 * (0.035 + var10 % 13 * 0.0025)) % 1.0;
               int var13 = (int)(238.0 * Math.sin(var11 * Math.PI));
               float var14 = var10 * 733 % 1672 + (float)(24.0 * Math.sin(6.0 * var11 + var10 * 2) + 45.0 * var11 * var11);
               float var15 = 959.0F - (float)(var11 * 956.0);
               if (!(var14 > 555.0F) || !(var14 < 1117.0F) || !(var15 > 110.0F) || !(var15 < 850.0F)) {
                  float var16 = var10 % 8 == 0 ? 3.1F : 1.2F + var10 % 3 * 0.37F;
                  var9.image("aura", var14 - var16 * 7.0F, var15 - var16 * 7.0F, 14.0F * var16, 14.0F * var16, GuiCanvas.fn_5(-12198172, var13 / 2));
                  var9.diamond(var14, var15, var16 * 0.68F, var16 * 1.32F, GuiCanvas.fn_5(-9084, var13));
                  if (var10 % 8 == 0) {
                     fn_2(var9, var14, var15, var16 * 2.0F, var13);
                  }
               }
            }

            for (int var24 = 0; var24 < 30; var24++) {
               float var25 = 1084 + var24 * 41 % 456;
               float var12 = 757 + var24 * 29 % 100;
               float var26 = (float)Math.pow(0.5 + 0.5 * Math.sin(var6 * 1.8 + var25 * 2.3), 3.0);
               var9.diamond(var25, var12, 3.0F + 13.0F * var26, 1.1F, GuiCanvas.fn_5(-8845, (int)(var26 * 163.0F)));
            }
         } finally {
            var8.popMatrix();
         }
      }
   }

   static void fn_2(GuiCanvas var0, float var1, float var2, float var3, int var4) {
      var0.diamond(var1, var2, var3, 1.1F, GuiCanvas.fn_5(-7023, var4));
      var0.diamond(var1, var2, 1.3F, var3 * 1.3F, GuiCanvas.fn_5(-1060, var4));
   }

   static void fn_3(GuiCanvas var0, float var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      int var8 = Math.max(12, (int)(Math.abs(var5 - var4) * var3 / 4.0F));
      float var9 = var1 + (float)Math.cos(var4) * var3;
      float var10 = var2 + (float)Math.sin(var4) * var3;

      for (int var11 = 1; var11 <= var8; var11++) {
         float var12 = var4 + (var5 - var4) * var11 / var8;
         float var13 = var1 + (float)Math.cos(var12) * var3;
         float var14 = var2 + (float)Math.sin(var12) * var3;
         var0.stroke(var9, var10, var13, var14, var6, var7);
         var9 = var13;
         var10 = var14;
      }
   }

   static void fn_4(GuiCanvas var0, float var1, float var2, float var3) {
      int var4 = 1708888361;
      int var5 = 1088791090;

      for (int var6 = 0; var6 < 3; var6++) {
         fn_3(var0, var1, var2, var6 == 0 ? 61.0F : (var6 == 1 ? 74.0F : 79.0F), 0.0F, (float) (Math.PI * 2), var6 == 2 ? 1.35F : 0.95F, var4);
      }

      for (int var11 = 0; var11 < 48; var11++) {
         float var7 = (float) (Math.PI * 2) * var11 / 48.0F + var3 * 0.037F;
         float var8 = var7 + 0.1308997F;
         float var9 = (float)Math.cos(var7);
         float var10 = (float)Math.sin(var7);
         var0.triangle(
            var1 + var9 * 72.0F,
            var2 + var10 * 72.0F,
            var1 + var9 * 64.0F,
            var2 + var10 * 64.0F,
            var1 + (float)Math.cos(var8 - 0.017) * 72.0F,
            var2 + (float)Math.sin(var8 - 0.017) * 72.0F,
            var11 % 2 == 0 ? var4 : var5
         );
         if (var11 % 3 == 0) {
            var0.triangle(
               var1 + var9 * 58.0F,
               var2 + var10 * 58.0F,
               var1 + var9 * 24.0F - var10 * 9.0F,
               var2 + var10 * 24.0F + var9 * 9.0F,
               var1 + var9 * 24.0F + var10 * 9.0F,
               var2 + var10 * 24.0F - var9 * 9.0F,
               var5
            );
         }
      }
   }

   static void fn_5(GuiCanvas var0, float var1, float var2, int var3, int var4) {
      int var5 = -2976451;
      float[] var6 = new float[]{0.0F, 39.0F, 0.0F, 14.0F, 14.0F, 14.0F, 14.0F, 0.0F, 39.0F, 0.0F};

      for (int var7 = 0; var7 < 8; var7 += 2) {
         var0.stroke(var1 + var3 * var6[var7], var2 + var4 * var6[var7 + 1], var1 + var3 * var6[var7 + 2], var2 + var4 * var6[var7 + 3], 1.5F, var5);
      }

      var0.diamond(var1 + var3 * 6, var2 + var4 * 6, 4.3F, 4.3F, -11156);
      var0.diamond(var1 + var3 * 22, var2 + var4 * 11, 4.3F, 1.7F, var5);
      var0.diamond(var1 + var3 * 11, var2 + var4 * 22, 1.7F, 4.3F, var5);
   }

   static void fn_6(GuiCanvas var0, float var1, float var2, float var3) {
      for (int var7 : new int[]{-1, 1}) {
         var0.diamond(var1 + var7 * (var3 * 0.5F + 6.0F), var2, var3 * 0.5F - 7.0F, 0.98F, -807889343);
         var0.diamond(var1 + var7 * 14, var2, 4.0F, 2.0F, -2251184);
      }

      var0.diamond(var1, var2, 6.0F, 5.0F, -207762);
   }

   static void fn_7(GuiCanvas var0, int var1, float var2, float var3, int var4) {
      if (var1 == 0) {
         var0.triangle(var2 - 6.0F, var3 - 10.0F, var2 - 6.0F, var3 + 10.0F, var2 + 10.0F, var3, var4);
      } else if (var1 == 1) {
         fn_3(var0, var2, var3, 10.9F, 0.0F, (float) (Math.PI * 2), 1.85F, var4);
         var0.stroke(var2 - 11.0F, var3, var2 + 11.0F, var3, 1.7F, var4);

         for (int var8 : new int[]{-1, 1}) {
            var0.stroke(var2, var3 - 11.0F, var2 + 5 * var8, var3 - 4.0F, 1.55F, var4);
            var0.stroke(var2 + 5 * var8, var3 - 4.0F, var2 + 5 * var8, var3 + 4.0F, 1.55F, var4);
            var0.stroke(var2 + 5 * var8, var3 + 4.0F, var2, var3 + 11.0F, 1.55F, var4);
         }
      } else if (var1 == 2) {
         for (int var9 = -1; var9 <= 1; var9++) {
            float var10 = var3 + 7 * var9;
            float var11 = var2 + (var9 == 0 ? 5 : -5);
            var0.stroke(var2 - 11.0F, var10, var2 + 11.0F, var10, 2.0F, var4);
            var0.round(var11 - 3.3F, var10 - 3.3F, 6.6F, 6.6F, 3.3F, var4);
         }
      } else if (var1 == 3) {
         var0.image("settings", var2 - 12.0F, var3 - 12.0F, 24.0F, 24.0F, var4);
      } else {
         fn_3(var0, var2, var3 + 1.0F, 9.5F, -1.0F, 4.141593F, 2.1F, var4);
         var0.stroke(var2, var3 - 11.0F, var2, var3, 2.4F, var4);
      }
   }
}
