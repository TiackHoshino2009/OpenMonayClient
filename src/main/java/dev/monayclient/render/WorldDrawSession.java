package dev.monayclient.render;

import dev.monayclient.event.Render2DEvent;
import dev.monayclient.event.Render3DEvent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer.TextLayerType;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

public final class WorldDrawSession implements AutoCloseable {
   private final Renderer3D field_1;
   private static final Renderer3D field_2 = new Renderer3D(OutlinePostRenderer.field_7, OutlinePostRenderer.field_6);
   private static final Renderer3D field_3 = new Renderer3D(OutlinePostRenderer.field_5, OutlinePostRenderer.field_4);
   private final Matrix4f field_4 = new Matrix4f(RenderPassExecutor.field_2);
   private final boolean field_5 = RenderPassExecutor.field_1;
   public final ShapeRenderer field_6;
   public final Render2DEvent field_7;
   public final float field_8;
   public final Vec3d field_9;

   public WorldDrawSession(Render2DEvent var1) {
      this(var1, false);
   }

   public WorldDrawSession(Render2DEvent var1, boolean var2) {
      this.field_1 = var2 ? field_2 : field_3;
      this.field_7 = var1;
      Render3DEvent var3 = var1.context();
      RenderPassExecutor.field_2.set(var3.projectionMatrix());
      RenderPassExecutor.field_1 = true;
      this.field_8 = var3.tickCounter().getTickProgress(false);
      this.field_9 = var3.camera().getCameraPos();
      this.field_1.begin();
      this.field_6 = new ShapeRenderer(this.field_1, var3.camera());
   }

   public void box(Box var1, int var2, int var3) {
      this.field_1.box(var1, ShapeRenderer.fn_1(var2, var3), ShapeRenderer.fn_1(var2, 205), ShapeMode.Both, 0);
   }

   public void line(Vec3d var1, Vec3d var2, int var3, int var4) {
      this.field_1.line(var1.x, var1.y, var1.z, var2.x, var2.y, var2.z, ShapeRenderer.fn_1(var3, var4));
   }

   public void text(Vec3d var1, String var2, int var3, float var4, boolean var5, boolean var6, float var7, float var8) {
      MinecraftClient var9 = MinecraftClient.getInstance();
      Render3DEvent var10 = this.field_7.context();
      MatrixStack var11 = var10.matrixStack();
      if (var10.consumers() != null && !var2.isBlank() && !(var1.squaredDistanceTo(this.field_9) > 65536.0)) {
         Vec3d var12 = var1.subtract(this.field_9);
         var11.push();

         try {
            var11.translate(var12.x, var12.y, var12.z);
            if (var5 && !var6) {
               var11.multiply(var10.camera().getRotation());
            } else {
               var11.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180.0F - (var5 ? var10.camera().getYaw() : var8)));
               if (var6) {
                  var11.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-90.0F));
               }
            }

            var11.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var7));
            var11.scale(var4, -var4, var4);
            var9.textRenderer
               .draw(
                  var2,
                  -var9.textRenderer.getWidth(var2) / 2.0F,
                  -4.0F,
                  var3,
                  true,
                  var11.peek().getPositionMatrix(),
                  var10.consumers(),
                  TextLayerType.NORMAL,
                  0,
                  15728880
               );
         } finally {
            var11.pop();
         }
      }
   }

   @Override
   public void close() {
      try {
         this.field_1.render(this.field_7.context().matrixStack(), 1.6F);
      } finally {
         RenderPassExecutor.field_2.set(this.field_4);
         RenderPassExecutor.field_1 = this.field_5;
      }
   }
}
