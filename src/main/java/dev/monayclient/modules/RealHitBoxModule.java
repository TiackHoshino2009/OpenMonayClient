package dev.monayclient.modules;

import dev.monayclient.event.EventHandler;
import dev.monayclient.event.Render2DEvent;
import dev.monayclient.event.Render3DEvent;
import dev.monayclient.format.TextFormatUtil;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.render.OutlinePostRenderer;
import dev.monayclient.render.RenderPassExecutor;
import dev.monayclient.render.Renderer3D;
import dev.monayclient.render.gl.GlHelper;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Box;
import org.joml.Matrix4f;

public final class RealHitBoxModule extends Module {
   private final Renderer3D field_1 = new Renderer3D(OutlinePostRenderer.field_5, OutlinePostRenderer.field_4);
   private final Setting<Integer> outlineColor = Settings.color("OutlineColor");

   @Override
   public List<Setting<?>> settings() {
      return List.of(this.outlineColor);
   }

   public RealHitBoxModule() {
      super("RealHitBox", ModuleCategory.RENDER);
   }

   @Override
   protected void onEnable() {
   }

   @Override
   protected void onDisable() {
   }

   @EventHandler
   public void render(Render2DEvent var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      Render3DEvent var3 = var1.context();
      if (this.enabled() && var2.world != null && var2.player != null && var3.matrixStack() != null) {
         Matrix4f var4 = new Matrix4f(RenderPassExecutor.field_2);
         boolean var5 = RenderPassExecutor.field_1;
         RenderPassExecutor.field_2.set(var3.projectionMatrix());
         RenderPassExecutor.field_1 = true;

         try {
            this.field_1.begin();
            TextFormatUtil var6 = GlHelper.fn_2(this.outlineColor.get());

            for (Entity var8 : var2.world.getEntities()) {
               if (var8 != var2.player && !var8.isRemoved() && var8.isAlive() && !(var8.squaredDistanceTo(var2.player) > 4096.0)) {
                  Box var9 = var8.getBoundingBox();
                  this.field_1.boxOutline(var9.minX, var9.minY, var9.minZ, var9.maxX, var9.maxY, var9.maxZ, var6, 0);
               }
            }

            this.field_1.render(var3.matrixStack());
         } finally {
            RenderPassExecutor.field_2.set(var4);
            RenderPassExecutor.field_1 = var5;
         }
      }
   }
}
