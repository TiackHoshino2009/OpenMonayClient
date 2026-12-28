package dev.monayclient.event;

import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix4f;

public record Render3DEvent(WorldRenderContext context) {   public static final Matrix4f field_2 = new Matrix4f();
   public static final Matrix4f field_3 = new Matrix4f();
   public VertexConsumerProvider consumers() {
      return this.context.consumers();
   }

   public Camera camera() {
      return this.context.gameRenderer().getCamera();
   }

   public Matrix4f positionMatrix() {
      return field_2;
   }

   public Matrix4f projectionMatrix() {
      return field_3;
   }

   public MatrixStack matrixStack() {
      return this.context.matrices();
   }

   public RenderTickCounter tickCounter() {
      return MinecraftClient.getInstance().getRenderTickCounter();
   }
}
