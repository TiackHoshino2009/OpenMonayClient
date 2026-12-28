package dev.monayclient.hud;

import dev.monayclient.gui.GuiCanvas;
import java.util.Arrays;
import java.util.Locale;

public final class BitmapPixelFont {
   private static final HudColumns[] field_1 = new HudColumns[128];

   private BitmapPixelFont() {
   }

   private static void fn_1(char var0, int var1, String var2) {
      int[] var3 = new int[42];
      int var4 = 0;

      for (int var5 = 0; var5 < 7; var5++) {
         int var6 = Integer.parseInt(var2.substring(var5 * 2, var5 * 2 + 2), 16);
         int var7 = 0;

         while (var7 < var1) {
            if ((var6 & 1 << var1 - 1 - var7) == 0) {
               var7++;
            } else {
               int var8 = var7++;

               while (var7 < var1 && (var6 & 1 << var1 - 1 - var7) != 0) {
                  var7++;
               }

               var3[var4++] = var8 << 8 | var5 << 4 | var7 - var8;
            }
         }
      }

      field_1[var0] = new HudColumns(var1, Arrays.copyOf(var3, var4));
   }

   private static HudColumns fn_2(char var0) {
      return var0 < 128 ? field_1[var0] : null;
   }

   private static float fn_3(String var0) {
      float var1 = 0.0F;

      for (int var2 = 0; var2 < var0.length(); var2++) {
         HudColumns var3 = fn_2(var0.charAt(var2));
         if (var3 == null) {
            return -1.0F;
         }

         var1 += var3.cols() + 1.75F;
      }

      return Math.max(0.0F, var1 - 1.0F);
   }

   public static float fn_4(String var0, float var1) {
      float var2 = fn_3(var0);
      return var2 < 0.0F ? GuiCanvas.fn_7(var0, var1 * 1.3F) : var2 * var1 * 0.112F;
   }

   public static void fn_5(GuiCanvas var0, String var1, float var2, float var3, float var4, float var5, int var6) {
      if (!(var5 <= 1.0F) && !var1.isEmpty()) {
         float var7 = fn_3(var1);
         if (var7 < 0.0F) {
            var0.text(GuiCanvas.fn_8(var1, var4 * 1.28F, var5), var2, var3, var4 * 1.28F, var6);
         } else {
            float var8 = Math.min(var4 * 0.112F, var5 / Math.max(1.0F, var7));
            float var9 = var4 / 7.0F;
            if (var8 < var4 * 0.075F) {
               String var10 = var1;

               while (var10.length() > 1 && fn_3(var10 + "..") * var4 * 0.09F > var5) {
                  var10 = var10.substring(0, var10.length() - 1);
               }

               if (var10.length() <= 1) {
                  return;
               }

               var1 = var10 + "..";
               var8 = Math.min(var4 * 0.112F, var5 / fn_3(var1));
            }

            float var17 = var3 - var4 * 0.5F;

            for (int var11 = 0; var11 < var1.length(); var11++) {
               HudColumns var12 = fn_2(var1.charAt(var11));

               for (int var16 : var12.runs()) {
                  var0.fill(var2 + (var16 >> 8) * var8, var17 + (var16 >> 4 & 15) * var9, ((var16 & 15) + 0.62F) * var8, var9 * 1.13F, var6);
               }

               var2 += var8 * (var12.cols() + 1.75F);
            }
         }
      }
   }

   public static String fn_6(String var0) {
      return var0.toUpperCase(Locale.ROOT);
   }

   public static void fn_7(GuiCanvas var0, float var1, float var2, float var3, int var4) {
      if (!(var3 <= 0.0F)) {
         if (var3 < 8.0F) {
            var0.round(var1 - var3, var2 - var3, 2.0F * var3, 2.0F * var3, var3, var4);
         } else {
            int var5 = var3 > 36.0F ? 96 : 64;
            float var6 = var1 + var3;
            float var7 = var2;

            for (int var8 = 1; var8 <= var5; var8++) {
               double var9 = (Math.PI * 2) * var8 / var5;
               float var11 = var1 + var3 * (float)Math.cos(var9);
               float var12 = var2 + var3 * (float)Math.sin(var9);
               var0.triangle(var1, var2, var6, var7, var11, var12, var4);
               var6 = var11;
               var7 = var12;
            }
         }
      }
   }

   public static void fn_8(GuiCanvas var0, float var1, float var2, float var3, float var4, int var5) {
      float var6 = var1 + var3;
      float var7 = var2;

      for (int var8 = 1; var8 <= 96; var8++) {
         double var9 = Math.PI * var8 / 48.0;
         float var11 = var1 + var3 * (float)Math.cos(var9);
         float var12 = var2 + var3 * (float)Math.sin(var9);
         var0.stroke(var6, var7, var11, var12, var4, var5);
         var6 = var11;
         var7 = var12;
      }
   }

   static {
      fn_1('A', 5, "0e11111f111111");
      fn_1('B', 5, "1e11111e11111e");
      fn_1('C', 5, "0f10101010100f");
      fn_1('D', 5, "1e11111111111e");
      fn_1('E', 4, "0f08080e08080f");
      fn_1('F', 4, "0f08080e080808");
      fn_1('G', 5, "0f10101711110f");
      fn_1('H', 5, "1111111f111111");
      fn_1('I', 2, "03030303030303");
      fn_1('J', 4, "07010101010906");
      fn_1('K', 5, "11121418141211");
      fn_1('L', 4, "0808080808080f");
      fn_1('M', 6, "21332d2d212121");
      fn_1('N', 5, "11191915131311");
      fn_1('O', 5, "0e11111111110e");
      fn_1('P', 5, "1e11111e101010");
      fn_1('Q', 5, "0e11111115120d");
      fn_1('R', 5, "1e11111e141211");
      fn_1('S', 5, "0f10100e01011e");
      fn_1('T', 5, "1f040404040404");
      fn_1('U', 5, "1111111111110e");
      fn_1('V', 5, "111111110a0a04");
      fn_1('W', 6, "2121212d2d3321");
      fn_1('X', 5, "11110a040a1111");
      fn_1('Y', 5, "11110a04040404");
      fn_1('Z', 5, "1f01020408101f");
      fn_1(' ', 2, "00000000000000");
      fn_1('0', 5, "0e11111111110e");
      fn_1('1', 3, "02060202020207");
      fn_1('2', 5, "1e01010e10101f");
      fn_1('3', 5, "1e01010e01011e");
      fn_1('4', 5, "02060a121f0202");
      fn_1('5', 5, "1f10101e01011e");
      fn_1('6', 5, "0f10101e11110e");
      fn_1('7', 5, "1f010204080808");
      fn_1('8', 5, "0e11110e11110e");
      fn_1('9', 5, "0e11110f01011e");
      fn_1('-', 4, "0000000f000000");
      fn_1('+', 5, "0004041f040400");
      fn_1('.', 2, "00000000000303");
      fn_1('?', 5, "0e110102040004");
      fn_1('/', 5, "01010204081010");
      fn_1(':', 2, "00030300030300");
      fn_1('[', 3, "07040404040407");
      fn_1(']', 3, "07010101010107");
   }
}
