package dev.monayclient.render;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.monayclient.render.gl.GlSampler;
import dev.monayclient.render.gl.GlTexture;
import dev.monayclient.render.gl.TextureRecord;
import java.nio.ByteBuffer;
import java.util.Objects;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;

public final class UploadedTexture implements AutoCloseable {
   private final int field_1;
   private final int field_2;
   private final TexturePixelFormat field_3;
   private final NativeImageBackedTexture field_4;
   private final GlTexture field_5;
   private final TextureRecord field_6;
   private final GlSampler field_7;
   private boolean field_8;

   public UploadedTexture(int var1, int var2, TexturePixelFormat var3, boolean var4) {
      RenderSystem.assertOnRenderThread();
      if (var1 > 0 && var2 > 0) {
         this.field_1 = var1;
         this.field_2 = var2;
         this.field_3 = Objects.requireNonNull(var3);
         this.field_4 = new NativeImageBackedTexture(() -> "Monay", new NativeImage(var1, var2, true));
         this.field_5 = new GlTexture(this.field_4);
         this.field_6 = new TextureRecord(this.field_5);
         int var5 = var4 ? 9729 : 9728;

         try {
            this.field_7 = new GlSampler(var5, var5, 33071, 33071);
         } catch (RuntimeException | Error var7) {
            this.field_5.close();
            throw var7;
         }
      } else {
         throw new IllegalArgumentException("Invalid dimensions");
      }
   }

   public int getWidth() {
      return this.field_1;
   }

   public int getHeight() {
      return this.field_2;
   }

   public TextureRecord getGlTextureView() {
      return this.field_6;
   }

   public GlSampler getSampler() {
      return this.field_7;
   }

   public void upload(byte[] var1) {
      this.upload(ByteBuffer.wrap(var1));
   }

   public void upload(ByteBuffer var1) {
      RenderSystem.assertOnRenderThread();
      if (this.field_8) {
         throw new IllegalStateException("Closed texture");
      }

      ByteBuffer var2 = var1.duplicate();
      int var3 = Math.multiplyExact(Math.multiplyExact(this.field_1, this.field_2), this.field_3 == TexturePixelFormat.RED8 ? 1 : 4);
      if (var2.remaining() != var3) {
         throw new IllegalArgumentException("Texture upload byte count mismatch");
      }

      NativeImage var4 = Objects.requireNonNull(this.field_4.getImage());

      for (int var5 = 0; var5 < this.field_2; var5++) {
         for (int var6 = 0; var6 < this.field_1; var6++) {
            int var7 = var2.get() & 255;
            int var8 = 0;
            int var9 = 0;
            int var10 = 255;
            if (this.field_3 == TexturePixelFormat.RGBA8) {
               var8 = var2.get() & 255;
               var9 = var2.get() & 255;
               var10 = var2.get() & 255;
            }

            var4.setColorArgb(var6, var5, var10 << 24 | var7 << 16 | var8 << 8 | var9);
         }
      }

      this.field_5.upload();
   }

   @Override
   public void close() {
      RenderSystem.assertOnRenderThread();
      if (!this.field_8) {
         this.field_8 = true;

         try {
            this.field_7.close();
         } finally {
            this.field_5.close();
         }
      }
   }
}
