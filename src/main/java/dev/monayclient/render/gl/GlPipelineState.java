package dev.monayclient.render.gl;

import com.mojang.blaze3d.systems.RenderSystem;
import java.io.IOException;
import java.util.Map;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;

public record GlPipelineState(boolean textured, boolean blend, boolean depthTest, boolean depthWrite, boolean cull) {


   public GlShaderProgram loadCustom(String var1, String var2, Map<Integer, String> var3) throws IOException {
      return new GlShaderProgram(var1, var2, var3);
   }

   public GlShaderProgram loadOriginal(String var1, String var2, Map<Integer, String> var3) throws IOException {
      return GlShaderProgram.fn_2(var1, var2, var3);
   }

   public void drawCustom(GlShaderProgram var1, Runnable var2, Runnable var3) {
      RenderSystem.assertOnRenderThread();
      int var4 = GL11.glGetInteger(35725);
      boolean var5 = GL11.glIsEnabled(3042);
      boolean var6 = GL11.glIsEnabled(2929);
      boolean var7 = GL11.glIsEnabled(2884);
      boolean var8 = GL11.glGetBoolean(2930);

      try (GlRenderState var9 = new GlRenderState()) {
         if (this.blend) {
            var9.translucent();
         } else {
            var9.blend(false);
         }

         var9.depth(this.depthTest, this.depthWrite, 515);
         if (this.cull) {
            GL11.glEnable(2884);
         } else {
            GL11.glDisable(2884);
         }

         GL11.glDepthMask(this.depthWrite);
         GL20.glUseProgram(var1.id());
         var2.run();
         var3.run();
      } finally {
         GL20.glUseProgram(var4);
         if (var5) {
            GL11.glEnable(3042);
         } else {
            GL11.glDisable(3042);
         }

         if (var6) {
            GL11.glEnable(2929);
         } else {
            GL11.glDisable(2929);
         }

         if (var7) {
            GL11.glEnable(2884);
         } else {
            GL11.glDisable(2884);
         }

         GL11.glDepthMask(var8);
      }
   }
}
