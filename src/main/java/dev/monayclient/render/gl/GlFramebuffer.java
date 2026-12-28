package dev.monayclient.render.gl;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gl.Framebuffer;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

public final class GlFramebuffer implements AutoCloseable {
   private final int field_1;
   private final int field_2;
   private final int[] field_3 = new int[4];
   private int field_4;
   private boolean field_5;

   public GlFramebuffer() {
      RenderSystem.assertOnRenderThread();
      this.field_1 = GL11.glGetInteger(36006);
      this.field_2 = GL11.glGetInteger(36010);
      GL11.glGetIntegerv(2978, this.field_3);
   }

   private void fn_1() {
      RenderSystem.assertOnRenderThread();
      if (this.field_5) {
         throw new IllegalStateException("Closed framebuffer scope");
      }
   }

   public GlFramebuffer bind(Framebuffer var1, boolean var2) {
      this.fn_1();
      return this.attach(
         ((net.minecraft.client.texture.GlTexture)var1.getColorAttachment()).getGlId(),
         var1.getDepthAttachment() == null ? 0 : ((net.minecraft.client.texture.GlTexture)var1.getDepthAttachment()).getGlId(),
         var1.textureWidth,
         var1.textureHeight
      );
   }

   public static GlTexture fn_2(Framebuffer var0) {
      RenderSystem.assertOnRenderThread();
      return new GlTexture(((net.minecraft.client.texture.GlTexture)var0.getColorAttachment()).getGlId());
   }

   public static GlTexture fn_3(Framebuffer var0) {
      RenderSystem.assertOnRenderThread();
      return new GlTexture(((net.minecraft.client.texture.GlTexture)var0.getDepthAttachment()).getGlId());
   }

   public GlFramebuffer attach(int var1, int var2, int var3, int var4) {
      this.fn_1();
      if (var1 > 0 && var2 >= 0 && var3 > 0 && var4 > 0) {
         if (this.field_4 == 0) {
            this.field_4 = GL30.glGenFramebuffers();
         }

         GL30.glBindFramebuffer(36160, this.field_4);
         GL30.glFramebufferTexture2D(36160, 36064, 3553, var1, 0);
         GL30.glFramebufferTexture2D(36160, 36096, 3553, var2, 0);
         GL11.glDrawBuffer(36064);
         GL11.glReadBuffer(36064);
         int var5 = GL30.glCheckFramebufferStatus(36160);
         if (var5 != 36053) {
            throw new IllegalStateException("Incomplete framebuffer: " + Integer.toHexString(var5));
         }

         GL11.glViewport(0, 0, var3, var4);
         return this;
      } else {
         throw new IllegalArgumentException("Invalid attachments");
      }
   }

   @Override
   public void close() {
      if (!this.field_5) {
         this.fn_1();
         GL30.glBindFramebuffer(36009, this.field_1);
         GL30.glBindFramebuffer(36008, this.field_2);
         GL11.glViewport(this.field_3[0], this.field_3[1], this.field_3[2], this.field_3[3]);
         if (this.field_4 != 0) {
            GL30.glDeleteFramebuffers(this.field_4);
         }

         this.field_5 = true;
      }
   }
}
