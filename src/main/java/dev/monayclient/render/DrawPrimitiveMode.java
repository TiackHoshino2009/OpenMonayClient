package dev.monayclient.render;

public enum DrawPrimitiveMode {
   TRIANGLES(4),
   DEBUG_LINES(1);

   public final int glMode;

   DrawPrimitiveMode(int var3) {
      this.glMode = var3;
   }
}
