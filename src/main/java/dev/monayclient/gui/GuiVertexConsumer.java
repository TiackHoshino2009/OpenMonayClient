package dev.monayclient.gui;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import dev.monayclient.mixin.CanvasAccessor;
import java.util.Arrays;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2f;

final class GuiVertexConsumer implements VertexConsumer, SimpleGuiElementRenderState, AutoCloseable {
   private final DrawContext field_1;
   private final Matrix3x2f field_2;
   private final TextureSetup field_3;
   private final boolean field_4;
   private float[] field_5 = new float[2048];
   private int field_6 = -6;
   private float field_7 = Float.POSITIVE_INFINITY;
   private float field_8 = this.field_7;
   private float field_9 = -this.field_7;
   private float field_10 = this.field_9;
   private ScreenRect field_11;
   private Integer[] field_12;

   GuiVertexConsumer(DrawContext var1, boolean var2) {
      this.field_1 = var1;
      this.field_4 = var2;
      this.field_2 = new Matrix3x2f(var1.getMatrices());
      AbstractTexture var3 = MinecraftClient.getInstance().getTextureManager().getTexture(Identifier.of("monayclient", "textures/gui/monay.png"));
      this.field_3 = TextureSetup.of(var3.getGlTextureView(), var3.getSampler());
   }

   public VertexConsumer vertex(float var1, float var2, float var3) {
      this.field_6 += 6;
      if (this.field_6 + 6 > this.field_5.length) {
         this.field_5 = Arrays.copyOf(this.field_5, this.field_5.length * 2);
      }

      this.field_5[this.field_6] = var1;
      this.field_5[this.field_6 + 1] = var2;
      this.field_5[this.field_6 + 2] = var3;
      float var4 = this.field_2.m00() * var1 + this.field_2.m10() * var2 + this.field_2.m20();
      float var5 = this.field_2.m01() * var1 + this.field_2.m11() * var2 + this.field_2.m21();
      this.field_7 = Math.min(this.field_7, var4);
      this.field_9 = Math.max(this.field_9, var4);
      this.field_8 = Math.min(this.field_8, var5);
      this.field_10 = Math.max(this.field_10, var5);
      return this;
   }

   public VertexConsumer texture(float var1, float var2) {
      this.field_5[this.field_6 + 3] = var1;
      this.field_5[this.field_6 + 4] = var2;
      return this;
   }

   public VertexConsumer color(int var1, int var2, int var3, int var4) {
      return this.color(var4 << 24 | var1 << 16 | var2 << 8 | var3);
   }

   public VertexConsumer color(int var1) {
      this.field_5[this.field_6 + 5] = Float.intBitsToFloat(var1);
      return this;
   }

   public VertexConsumer normal(float var1, float var2, float var3) {
      if (this.field_4) {
         int var4 = Float.floatToRawIntBits(this.field_5[this.field_6 + 5]);
         float var5 = Math.clamp(0.81F + 0.26F * var3 - 0.16F * var2 + 0.1F * var1, 0.54F, 1.0F);
         this.color((int)((var4 >> 16 & 0xFF) * var5), (int)((var4 >> 8 & 0xFF) * var5), (int)((var4 & 0xFF) * var5), 255);
      }

      return this;
   }

   public VertexConsumer overlay(int var1, int var2) {
      return this;
   }

   public VertexConsumer light(int var1, int var2) {
      return this;
   }

   public VertexConsumer lineWidth(float var1) {
      return this;
   }

   public TextureSetup textureSetup() {
      return this.field_3;
   }

   public RenderPipeline pipeline() {
      return RenderPipelines.GUI_TEXTURED;
   }

   public ScreenRect scissorArea() {
      return null;
   }

   public ScreenRect bounds() {
      return this.field_11;
   }

   private float fn_1(int var1) {
      return this.field_5[var1 + 2] + this.field_5[var1 + 8] + this.field_5[var1 + 14] + this.field_5[var1 + 20];
   }

   @Override
   public void close() {
      if (this.field_6 >= 0) {
         if (this.field_4) {
            this.field_12 = new Integer[(this.field_6 + 6) / 24];

            for (int var1 = 0; var1 < this.field_12.length; var1++) {
               this.field_12[var1] = 24 * var1;
            }

            Arrays.sort(this.field_12, (var1x, var2x) -> Float.compare(this.fn_1(var1x), this.fn_1(var2x)));
         }

         int var3 = (int)Math.floor(this.field_7);
         int var2 = (int)Math.floor(this.field_8);
         this.field_11 = new ScreenRect(var3, var2, Math.max(1, (int)Math.ceil(this.field_9) - var3), Math.max(1, (int)Math.ceil(this.field_10) - var2));
         ((CanvasAccessor)this.field_1).monay$state().addSimpleElement(this);
      }
   }

   public void setupVertices(VertexConsumer var1) {
      for (int var2 = 0; var2 + 18 <= this.field_6; var2 += 24) {
         int var3 = this.field_4 ? this.field_12[var2 / 24] : var2;

         for (int var4 = var3; var4 < var3 + 24; var4 += 6) {
            var1.vertex(this.field_2, this.field_5[var4], this.field_5[var4 + 1])
               .texture(this.field_5[var4 + 3], this.field_5[var4 + 4])
               .color(Float.floatToRawIntBits(this.field_5[var4 + 5]));
         }
      }
   }
}
