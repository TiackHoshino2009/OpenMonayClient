package dev.monayclient.render.gl;

import java.util.Objects;
import net.minecraft.client.texture.NativeImageBackedTexture;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;

public final class GlTexture implements AutoCloseable {
   private final int field_1;
   private final NativeImageBackedTexture field_2;
   private boolean field_3;

   public GlTexture(int var1) {
      if (var1 <= 0) {
         throw new IllegalArgumentException("Texture ID");
      }

      this.field_1 = var1;
      this.field_2 = null;
   }

   public GlTexture(NativeImageBackedTexture var1) {
      this.field_2 = Objects.requireNonNull(var1);
      this.field_1 = ((net.minecraft.client.texture.GlTexture)var1.getGlTexture()).getGlId();
   }

   public int id() {
      if (this.field_3) {
         throw new IllegalStateException("Closed texture");
      } else {
         return this.field_1;
      }
   }

   public void bind(int var1) {
      GL13.glActiveTexture(33984 + var1);
      GL11.glBindTexture(3553, this.id());
   }

   public void upload() {
      this.id();
      if (this.field_2 == null) {
         throw new IllegalStateException("Borrowed texture");
      }

      this.field_2.upload();
   }

   @Override
   public void close() {
      if (!this.field_3) {
         this.field_3 = true;
         if (this.field_2 != null) {
            this.field_2.close();
         }
      }
   }
}
