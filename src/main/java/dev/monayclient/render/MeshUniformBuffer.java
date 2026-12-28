package dev.monayclient.render;

import dev.monayclient.render.gl.BufferOffsetLengthRecord;
import dev.monayclient.render.gl.GlUniformPool;
import dev.monayclient.render.gl.Std140ReaderWriter;
import org.joml.Matrix4f;

public class MeshUniformBuffer {
   public static final int field_1 = new Std140ReaderWriter().putMat4f().putMat4f().get();
   private static final RenderHelper_3 field_2 = new RenderHelper_3();
   private static final GlUniformPool<RenderHelper_3> field_3 = new GlUniformPool<>("Monay - Mesh UBO", field_1, 512);

   public static void fn_1() {
      field_3.clear();
   }

   public static BufferOffsetLengthRecord fn_2(Matrix4f var0, Matrix4f var1) {
      field_2.field_1 = var0;
      field_2.field_2 = var1;
      return field_3.write(field_2);
   }
}
