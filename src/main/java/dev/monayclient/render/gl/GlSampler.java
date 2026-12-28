package dev.monayclient.render.gl;

import com.mojang.blaze3d.systems.RenderSystem;
import org.lwjgl.opengl.GL33;

public final class GlSampler implements AutoCloseable {
   private int field_1;

   public GlSampler(int var1, int var2, int var3, int var4) {
      RenderSystem.assertOnRenderThread();
      this.field_1 = GL33.glGenSamplers();
      GL33.glSamplerParameteri(this.field_1, 10241, var1);
      GL33.glSamplerParameteri(this.field_1, 10240, var2);
      GL33.glSamplerParameteri(this.field_1, 10242, var3);
      GL33.glSamplerParameteri(this.field_1, 10243, var4);
   }

   public void bind(int var1) {
      RenderSystem.assertOnRenderThread();
      if (this.field_1 == 0) {
         throw new IllegalStateException("Closed sampler");
      }

      GL33.glBindSampler(var1, this.field_1);
   }

   @Override
   public void close() {
      RenderSystem.assertOnRenderThread();
      if (this.field_1 != 0) {
         GL33.glDeleteSamplers(this.field_1);
         this.field_1 = 0;
      }
   }
}
