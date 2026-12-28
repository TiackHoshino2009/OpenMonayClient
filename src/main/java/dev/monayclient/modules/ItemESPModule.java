package dev.monayclient.modules;

import dev.monayclient.event.Render3DEvent;
import dev.monayclient.format.TextFormatUtil;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.render.OutlinePostRenderer;
import dev.monayclient.render.RenderPassExecutor;
import dev.monayclient.render.Renderer3D;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

final class ItemESPModule extends Module {
   private final Setting<Double> renderDistance = Settings.number("RenderDistance", 4.0, 192.0, 64.0, 4.0);
   private final Setting<Double> minStack = Settings.number("MinStack", 1.0, 64.0, 1.0, 1.0);
   private final Setting<Double> maxMarkers = Settings.number("MaxMarkers", 1.0, 256.0, 64.0, 1.0);
   private final Setting<Boolean> tracers = Settings.bool("Tracers", false);
   private final Setting<Integer> color = Settings.color("Color", -8066626);
   private final Renderer3D field_1 = new Renderer3D(OutlinePostRenderer.field_5, OutlinePostRenderer.field_4);

   ItemESPModule() {
      super("ItemESP", ModuleCategory.RENDER);
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(this.renderDistance, this.minStack, this.maxMarkers, this.tracers, this.color);
   }

   void draw(MinecraftClient var1, Render3DEvent var2) {
      if (this.enabled() && var1.player != null && var1.world != null && !var1.options.hudHidden && var2.matrixStack() != null) {
         int var3 = this.maxMarkers.get().intValue();
         int var4 = this.color.get();
         float var5 = var2.tickCounter().getTickProgress(false);
         TextFormatUtil var6 = new TextFormatUtil(var4 >> 16 & 0xFF, var4 >> 8 & 0xFF, var4 & 0xFF, var4 >>> 24);
         Camera var7 = var2.camera();
         Vec3d var8 = var7.getCameraPos().add(Vec3d.fromPolar(var7.getPitch(), var7.getYaw()).multiply(0.13));
         Matrix4f var9 = new Matrix4f(RenderPassExecutor.field_2);
         boolean var10 = RenderPassExecutor.field_1;
         RenderPassExecutor.field_2.set(var2.projectionMatrix());
         RenderPassExecutor.field_1 = true;

         try {
            this.field_1.begin();

            for (Entity var12 : var1.world.getEntities()) {
               if (var12 instanceof ItemEntity var13
                  && !var13.isRemoved()
                  && !(var13.getStack().getCount() < this.minStack.get())
                  && !(var13.squaredDistanceTo(var1.player) > this.renderDistance.get() * this.renderDistance.get())) {
                  Box var14 = var13.getBoundingBox()
                     .offset(var13.getLerpedPos(var5).subtract(var13.getEntityPos()))
                     .expand(0.09, 0.1, 0.09)
                     .offset(0.0, 0.09, 0.0);
                  this.field_1.boxOutline(var14.minX, var14.minY, var14.minZ, var14.maxX, var14.maxY, var14.maxZ, var6, 0);
                  if (this.tracers.get()) {
                     Vec3d var15 = var14.getCenter();
                     this.field_1.line(var8.x, var8.y, var8.z, var15.x, var15.y, var15.z, var6);
                  }

                  if (--var3 <= 0) {
                     break;
                  }
               }
            }

            this.field_1.render(var2.matrixStack(), 1.5F);
         } finally {
            RenderPassExecutor.field_2.set(var9);
            RenderPassExecutor.field_1 = var10;
         }
      }
   }
}
