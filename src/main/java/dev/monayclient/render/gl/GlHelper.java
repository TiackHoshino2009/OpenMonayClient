package dev.monayclient.render.gl;

import dev.monayclient.format.TextFormatUtil;

public final class GlHelper {
   public static final int field_1 = -10496;

   GlHelper() {
   }

   public static TextFormatUtil fn_1() {
      return new TextFormatUtil(-10496);
   }

   public static TextFormatUtil fn_2(int var0) {
      return new TextFormatUtil(var0);
   }

   public static TextFormatUtil fn_3(int var0) {
      return new TextFormatUtil(0xFF000000 | var0 & 16777215);
   }

   public static int fn_4(TextFormatUtil var0) {
      return var0.pack();
   }

   public static float[] fn_5(TextFormatUtil var0) {
      return new float[]{var0.field_15 / 255.0F, var0.field_16 / 255.0F, var0.field_17 / 255.0F, var0.field_18 / 255.0F};
   }
}
