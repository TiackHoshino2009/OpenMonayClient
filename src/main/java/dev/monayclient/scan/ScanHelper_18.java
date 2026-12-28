package dev.monayclient.scan;

import dev.monayclient.gui.GuiCanvas;

public final class ScanHelper_18 {
   static final int field_1 = -12982060;
   static final int field_2 = -13726;
   static final int field_3 = -16152449;

   ScanHelper_18() {
   }

   public static void fn_1(GuiCanvas var0, float var1, float var2, float var3, boolean var4) {
      double var5 = var4 ? System.nanoTime() / 1.87E8 : 1.0;
      var2 += var3 * (float)Math.sin(var5 * 0.6) * 1.2F;
      float var7 = (float)Math.sin(var5) * 7.0F * var3;
      var0.triangle(var1, var2, var1 - 4.0F * var3, var2 - 8.0F * var3 - var7, var1 + 4.0F * var3, var2 - 3.0F * var3, -16152449);
      float var8 = var1 - 16.0F * var3;
      float var9 = var2 - 2.0F * var3;

      for (int var10 = 0; var10 <= 15; var10++) {
         float var11 = var1 + (-15.0F + var10 * 1.45F) * var3;
         float var12 = var2 + (1.5F - var10 * 0.09F + (float)Math.sin(var5 * 0.8 - var10 * 0.43) * (4.9F - var10 * 0.2F)) * var3;
         var0.stroke(var8, var9, var11, var12, var3 * (0.8F + var10 * 0.3F), var10 % 3 == 0 ? -6162727 : -12982060);
         if (var10 % 3 == 1) {
            var0.triangle(var8, var9 - 1.0F * var3, var11, var12 - var3, var11 - 2.0F * var3, var12 - 4.0F * var3, -13726);
         }

         var8 = var11;
         var9 = var12;
      }

      var0.triangle(var1 + 4.0F * var3, var2, var1 - 12.0F * var3, var2 - 7.0F * var3 - var7, var1 - 6.0F * var3, var2 + 2.0F * var3, -16152449);
      var0.triangle(var1 + 4.0F * var3, var2, var1 - 12.0F * var3, var2 - 7.0F * var3 - var7, var1 - 4.0F * var3, var2 - 3.0F * var3 - var7 * 0.5F, -12982060);
      var0.stroke(var1 + 3.0F * var3, var2, var1 - 12.0F * var3, var2 - 7.0F * var3 - var7, var3, -4784145);
      var0.triangle(var1 + 6.0F * var3, var2 - 2.0F * var3, var1 + 4.0F * var3, var2 - 9.0F * var3, var1 + 9.0F * var3, var2 - 4.0F * var3, -13726);
      var0.triangle(var1 + 8.0F * var3, var2 - 2.0F * var3, var1 + 10.0F * var3, var2 - 8.0F * var3, var1 + 12.0F * var3, var2 - 2.0F * var3, -13726);
      var0.round(var1 + 4.0F * var3, var2 - 5.0F * var3, 9.0F * var3, 8.0F * var3, 3.0F * var3, -12982060);
      var0.round(var1 + 9.0F * var3, var2 - 2.0F * var3, 7.0F * var3, 4.0F * var3, var3, -12982060);
      var0.fill(var1 + 9.0F * var3, var2 - 4.0F * var3, 3.0F * var3, 2.0F * var3, -15978440);
      var0.fill(var1 + 10.0F * var3, var2 - 4.0F * var3, 2.0F * var3, var3, -13726);
      var0.stroke(var1 + 14.0F * var3, var2 + 2.0F * var3, var1 + 10.0F * var3, var2 + 6.0F * var3, var3, -6619156);
      var0.stroke(var1 + 8.0F * var3, var2 + 4.0F * var3, var1 + 13.0F * var3, var2 + 4.0F * var3, var3, -13726);

      for (int var14 = 0; var14 < 3; var14++) {
         float var15 = (float)((var5 * 0.18 + var14 * 0.34) % 1.0);
         var0.fill(var1 + (-13.0F + var15 * 22.0F) * var3, var2 + (8 + var14) * var3, var3, var3, var14 == 1 ? -12982060 : -13726);
      }
   }
}
