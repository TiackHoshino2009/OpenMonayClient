package dev.monayclient.render;

import dev.monayclient.render.gl.Std140Writer;
import dev.monayclient.render.gl.UniformSerializer;
import java.nio.ByteBuffer;
import org.joml.Matrix4f;

public class RenderHelper_3 implements UniformSerializer {
   public Matrix4f field_1;
   public Matrix4f field_2;

   @Override
   public void write(ByteBuffer var1) {
      Std140Writer.fn_1(var1).putMat4f(this.field_1).putMat4f(this.field_2);
   }

   @Override
   public boolean equals(Object var1) {
      return false;
   }
}
