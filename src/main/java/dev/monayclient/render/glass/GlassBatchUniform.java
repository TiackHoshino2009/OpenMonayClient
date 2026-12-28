package dev.monayclient.render.glass;

import dev.monayclient.render.gl.Std140Writer;
import dev.monayclient.render.gl.UniformSerializer;
import java.nio.ByteBuffer;

public class GlassBatchUniform implements UniformSerializer {
   public float field_1;
   public float field_2;
   public float field_3;
   public float field_4;
   public float field_5;
   public float field_6;

   @Override
   public void write(ByteBuffer var1) {
      Std140Writer.fn_1(var1).putVec4(this.field_1, this.field_2, 0.0F, 0.0F).putVec4(this.field_3, this.field_4, this.field_5, this.field_6);
   }

   @Override
   public boolean equals(Object var1) {
      return false;
   }
}
