package dev.monayclient.render.gl;

import com.mojang.blaze3d.systems.RenderSystem;
import java.nio.ByteBuffer;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;

public final class GlBuffer implements AutoCloseable {
   private int field_1;
   private final int field_2;
   private final long field_3;
   private boolean field_4;
   private boolean field_5;

   public GlBuffer() {
      this.field_2 = 34962;
      this.field_3 = 0L;
   }

   public GlBuffer(int var1, long var2) {
      RenderSystem.assertOnRenderThread();
      if (var2 > 0L && (var1 == 34962 || var1 == 35345 || var1 == 34963)) {
         this.field_2 = var1;
         this.field_3 = var2;
         this.field_1 = GL15.glGenBuffers();
         int var4 = this.fn_1();
         int var5 = this.fn_2();

         try {
            GL15.glBindBuffer(var4, this.field_1);
            GL15.glBufferData(var4, var2, 35048);
         } finally {
            GL15.glBindBuffer(var4, var5);
         }
      } else {
         throw new IllegalArgumentException();
      }
   }

   private int fn_1() {
      return this.field_2 == 34963 ? 36663 : this.field_2;
   }

   private int fn_2() {
      return this.field_2 == 34963 ? GL11.glGetInteger(36663) : GL11.glGetInteger(this.field_2 == 35345 ? 35368 : (this.field_2 == 34963 ? 34965 : 34964));
   }

   private void fn_3() {
      RenderSystem.assertOnRenderThread();
      if (this.field_4) {
         throw new IllegalStateException("Closed buffer");
      }
   }

   public int id() {
      this.fn_3();
      if (this.field_1 == 0) {
         throw new IllegalStateException("Not a byte buffer");
      } else {
         return this.field_1;
      }
   }

   public long size() {
      return this.field_3;
   }

   public int target() {
      return this.field_2;
   }

   public BufferOffsetLengthRecord slice(long var1, long var3) {
      return new BufferOffsetLengthRecord(this, var1, var3);
   }

   public void write(long var1, ByteBuffer var3) {
      this.fn_3();
      if (var1 < 0L || var1 > this.field_3 || var3.remaining() > this.field_3 - var1) {
         throw new IndexOutOfBoundsException();
      }

      if (!var3.isDirect()) {
         throw new IllegalArgumentException("Direct buffer required");
      }

      int var4 = this.fn_1();
      int var5 = this.fn_2();

      try {
         GL15.glBindBuffer(var4, this.id());
         GL15.glBufferSubData(var4, var1, var3);
      } finally {
         GL15.glBindBuffer(var4, var5);
      }
   }

   @Override
   public void close() {
      if (!this.field_4) {
         this.fn_3();
         if (this.field_1 != 0) {
            GL15.glDeleteBuffers(this.field_1);
         }

         this.field_4 = true;
      }
   }
}
