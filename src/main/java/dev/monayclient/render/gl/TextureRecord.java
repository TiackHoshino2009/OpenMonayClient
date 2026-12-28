package dev.monayclient.render.gl;

import java.util.Objects;

public record TextureRecord(GlTexture texture) {
   public TextureRecord(GlTexture texture) {
      Objects.requireNonNull(texture);
      this.texture = texture;
   }

   public int id() {
      return this.texture.id();
   }

   public void bind(int var1) {
      this.texture.bind(var1);
   }
}
