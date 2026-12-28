package dev.monayclient.render.gl;

import com.mojang.blaze3d.systems.RenderSystem;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL14;

public final class GlRenderState implements AutoCloseable {
   private final boolean field_1;
   private final boolean field_2;
   private final boolean field_3;
   private final int field_4;
   private final int field_5;
   private final int field_6;
   private final int field_7;
   private final int field_8;
   private boolean field_9;

   public GlRenderState() {
      RenderSystem.assertOnRenderThread();
      this.field_1 = GL11.glIsEnabled(3042);
      this.field_2 = GL11.glIsEnabled(2929);
      this.field_3 = GL11.glGetBoolean(2930);
      this.field_4 = GL11.glGetInteger(32969);
      this.field_5 = GL11.glGetInteger(32968);
      this.field_6 = GL11.glGetInteger(32971);
      this.field_7 = GL11.glGetInteger(32970);
      this.field_8 = GL11.glGetInteger(2932);
   }

   private void fn_1() {
      RenderSystem.assertOnRenderThread();
      if (this.field_9) {
         throw new IllegalStateException("Closed state");
      }
   }

   public GlRenderState blend(boolean var1) {
      this.fn_1();
      if (var1) {
         GL11.glEnable(3042);
      } else {
         GL11.glDisable(3042);
      }

      return this;
   }

   public GlRenderState blendFuncSeparate(int var1, int var2, int var3, int var4) {
      this.fn_1();
      GL14.glBlendFuncSeparate(var1, var2, var3, var4);
      return this;
   }

   public GlRenderState translucent() {
      return this.blend(true).blendFuncSeparate(770, 771, 1, 771);
   }

   public GlRenderState depth(boolean var1, boolean var2, int var3) {
      this.fn_1();
      if (var1) {
         GL11.glEnable(2929);
      } else {
         GL11.glDisable(2929);
      }

      GL11.glDepthMask(var2);
      GL11.glDepthFunc(var3);
      return this;
   }

   @Override
   public void close() {
      if (!this.field_9) {
         this.blendFuncSeparate(this.field_4, this.field_5, this.field_6, this.field_7);
         this.blend(this.field_1);
         this.depth(this.field_2, this.field_3, this.field_8);
         this.field_9 = true;
      }
   }
}
