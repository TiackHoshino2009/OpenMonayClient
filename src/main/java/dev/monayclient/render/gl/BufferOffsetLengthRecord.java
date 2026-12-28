package dev.monayclient.render.gl;

import java.nio.ByteBuffer;
import java.util.Objects;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

public record BufferOffsetLengthRecord(GlBuffer buffer, long offset, long length) {
   public BufferOffsetLengthRecord(GlBuffer buffer, long offset, long length) {
      Objects.requireNonNull(buffer);
      if (offset >= 0L && length > 0L && offset <= buffer.size() && length <= buffer.size() - offset) {
         this.buffer = buffer;
         this.offset = offset;
         this.length = length;
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public void write(ByteBuffer var1) {
      if (var1.remaining() > this.length) {
         throw new IndexOutOfBoundsException();
      }

      this.buffer.write(this.offset, var1);
   }

   public void bindUniform(int var1) {
      if (this.buffer.target() != 35345) {
         throw new IllegalStateException("Not uniform buffer");
      }

      if (this.offset % GL11.glGetInteger(35380) != 0L) {
         throw new IllegalArgumentException("Unaligned offset");
      }

      GL30.glBindBufferRange(35345, var1, this.buffer.id(), this.offset, this.length);
   }
}
