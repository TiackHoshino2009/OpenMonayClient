package dev.monayclient.render.gl;

import com.mojang.blaze3d.systems.RenderSystem;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Objects;
import org.lwjgl.opengl.GL11;

public final class GlUniformPool<T extends UniformSerializer> implements AutoCloseable {
   private final String field_1;
   private final int field_2;
   private final int field_3;
   private final ByteBuffer field_4;
   private final ArrayList<GlBuffer> field_5 = new ArrayList<>();
   private int field_6;
   private int field_7;
   private int field_8;
   private boolean field_9;

   public GlUniformPool(String var1, int var2, int var3) {
      this.field_1 = Objects.requireNonNull(var1);
      if (var2 > 0 && var3 > 0 && var2 % 16 == 0) {
         this.field_2 = var2;
         this.field_3 = var3;
         this.field_4 = ByteBuffer.allocateDirect(var2).order(ByteOrder.nativeOrder());
      } else {
         throw new IllegalArgumentException("Invalid uniform size/capacity");
      }
   }

   private void fn_1() {
      RenderSystem.assertOnRenderThread();
      if (this.field_9) {
         throw new IllegalStateException(this.field_1 + " closed");
      }
   }

   public BufferOffsetLengthRecord write(T var1) {
      this.fn_1();
      Objects.requireNonNull(var1);
      if (this.field_6 == 0) {
         if (this.field_2 > GL11.glGetInteger(35376)) {
            throw new IllegalArgumentException(this.field_1 + " exceeds uniform block limit");
         }

         this.field_6 = Std140ReaderWriter.fn_1(this.field_2, GL11.glGetInteger(35380));
      }

      this.field_4.clear();

      for (int var2 = 0; var2 < this.field_2; var2++) {
         this.field_4.put(var2, (byte)0);
      }

      var1.write(this.field_4);
      this.field_4.clear();
      if (this.field_7 == this.field_5.size()) {
         this.field_5.add(new GlBuffer(35345, Math.multiplyExact((long)this.field_6, this.field_3)));
      }

      GlBuffer var6 = this.field_5.get(this.field_7);
      long var3 = (long)this.field_8 * this.field_6;
      var6.write(var3, this.field_4);
      BufferOffsetLengthRecord var5 = var6.slice(var3, this.field_2);
      if (++this.field_8 == this.field_3) {
         this.field_8 = 0;
         this.field_7++;
      }

      return var5;
   }

   public void clear() {
      this.fn_1();
      this.field_7 = 0;
      this.field_8 = 0;
   }

   @Override
   public void close() {
      if (!this.field_9) {
         this.fn_1();

         for (GlBuffer var2 : this.field_5) {
            var2.close();
         }

         this.field_5.clear();
         this.field_9 = true;
      }
   }
}
