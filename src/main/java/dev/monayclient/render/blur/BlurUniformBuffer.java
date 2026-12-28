package dev.monayclient.render.blur;

import dev.monayclient.render.gl.BufferOffsetLengthRecord;
import dev.monayclient.render.gl.GlUniformPool;
import dev.monayclient.render.gl.Std140ReaderWriter;

public class BlurUniformBuffer {
   public static final int field_1 = new Std140ReaderWriter().putVec2().putFloat().putVec2().putVec2().putVec2().get();
   private static final BlurUniformData field_2 = new BlurUniformData();
   private static final GlUniformPool<BlurUniformData> field_3 = new GlUniformPool<>("Monay - Blur UBO", field_1, 64);

   public static void fn_1() {
      field_3.clear();
   }

   public static BufferOffsetLengthRecord fn_2(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      field_2.field_1 = var0;
      field_2.field_2 = var1;
      field_2.field_3 = var2;
      field_2.field_4 = var3;
      field_2.field_5 = var4;
      field_2.field_6 = var5;
      field_2.field_7 = var6;
      field_2.field_8 = var7;
      field_2.field_9 = var8;
      return field_3.write(field_2);
   }
}
