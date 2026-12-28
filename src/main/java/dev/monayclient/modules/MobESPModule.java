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
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.Angerable;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

public final class MobESPModule extends Module {
   public final Setting<Double> alpha = Settings.number("Alpha", 1.0, 255.0, 125.0, 1.0);
   public final Setting<Boolean> tracers = Settings.bool("Tracers", false);
   public final Setting<Integer> hostile = Settings.color("Hostile");
   public final Setting<Integer> friendly = Settings.color("Friendly");
   public final Setting<Integer> neutral = Settings.color("Neutral");
   private final Renderer3D field_1 = new Renderer3D(OutlinePostRenderer.field_5, OutlinePostRenderer.field_4);

   public MobESPModule() {
      super("MobESP", ModuleCategory.RENDER);
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(this.alpha, this.tracers, this.hostile, this.friendly, this.neutral);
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
         Vec3d var4 = var3.camera().getCameraPos();
         Matrix4f var5 = new Matrix4f(RenderPassExecutor.field_2);
         boolean var6 = RenderPassExecutor.field_1;
         RenderPassExecutor.field_2.set(var3.projectionMatrix());
         RenderPassExecutor.field_1 = true;

         try {
            this.field_1.begin();

            for (Entity var8 : var2.world.getEntities()) {
               if (var8 instanceof LivingEntity var9 && !(var8 instanceof PlayerEntity) && var8 != var2.player && var9.isAlive()) {
                  int var10 = (var9 instanceof Angerable ? this.neutral : (var9 instanceof HostileEntity ? this.hostile : this.friendly)).get();
                  TextFormatUtil var11 = new TextFormatUtil(
                     var10 >> 16 & 0xFF, var10 >> 8 & 0xFF, var10 & 0xFF, ((var10 >>> 24) * this.alpha.get().intValue() + 127) / 255
                  );
                  Box var12 = var9.getBoundingBox();
                  this.field_1.boxOutline(var12.minX, var12.minY, var12.minZ, var12.maxX, var12.maxY, var12.maxZ, var11, 0);
                  if (this.tracers.get()) {
                     this.field_1.line(var12.getCenter().x, var12.getCenter().y, var12.getCenter().z, var4.x, var4.y, var4.z, var11);
                  }
               }
            }

            this.field_1.render(var3.matrixStack());
         } finally {
            RenderPassExecutor.field_2.set(var5);
            RenderPassExecutor.field_1 = var6;
         }
      }
   }
}
