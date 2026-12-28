package dev.monayclient.render.blur;

import dev.monayclient.render.gl.Std140Writer;
import dev.monayclient.render.gl.UniformSerializer;
import java.nio.ByteBuffer;

public class BlurUniformData implements UniformSerializer {
   public float field_1;
   public float field_2;
   public float field_3;
   public float field_4;
   public float field_5;
   public float field_6;
   public float field_7;
   public float field_8;
   public float field_9;

   @Override
   public void write(ByteBuffer var1) {
      Std140Writer.fn_1(var1)
         .putVec2(this.field_1, this.field_2)
         .putFloat(this.field_3)
         .putVec2(this.field_4, this.field_5)
         .putVec2(this.field_6, this.field_7)
         .putVec2(this.field_8, this.field_9);
   }

   @Override
   public boolean equals(Object var1) {
      return false;
   }
}
