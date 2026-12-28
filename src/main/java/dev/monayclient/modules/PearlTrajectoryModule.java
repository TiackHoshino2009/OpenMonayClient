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
import dev.monayclient.render.ShapeMode;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.List;
import java.util.Optional;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import org.joml.Matrix4f;

public final class PearlTrajectoryModule extends Module {
   public final Setting<Integer> lineColor = Settings.color("Line Color");
   public final Setting<Integer> fillColor = Settings.color("Fill Color");
   public final Setting<Boolean> accentColor = Settings.bool("AccentColor", false);
   public final Setting<Boolean> landingBox = Settings.bool("LandingBox", true);
   public final Setting<Boolean> crosshair = Settings.bool("Crosshair", true);
   public final Setting<Boolean> beam = Settings.bool("Beam", true);
   public final Setting<Boolean> gradient = Settings.bool("Gradient", true);
   public final Setting<Boolean> entityDetection = Settings.bool("EntityDetection", true);
   public final Setting<Boolean> otherPlayers = Settings.bool("OtherPlayers", false);
   public final Setting<Double> beamHeight = Settings.number("BeamHeight", 1.0, 20.0, 6.0, 1.0);
   private final Renderer3D field_1 = new Renderer3D(OutlinePostRenderer.field_5, OutlinePostRenderer.field_4);

   public PearlTrajectoryModule() {
      super("PearlTrajectory", ModuleCategory.RENDER);
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(
         this.lineColor,
         this.fillColor,
         this.accentColor,
         this.landingBox,
         this.crosshair,
         this.beam,
         this.beamHeight,
         this.gradient,
         this.entityDetection,
         this.otherPlayers
      );
   }

   @Override
   protected void onEnable() {
   }

   @Override
   protected void onDisable() {
   }

   private static boolean fn_1(ItemStack var0) {
      return var0.isOf(Items.ENDER_PEARL) || var0.isOf(Items.SNOWBALL) || var0.isOf(Items.EGG);
   }

   private TextFormatUtil fn_2(int var1, int var2) {
      return new TextFormatUtil(var1 >> 16 & 0xFF, var1 >> 8 & 0xFF, var1 & 0xFF, var2);
   }

   private void fn_3(Vec3d var1, Vec3d var2, TextFormatUtil var3) {
      this.field_1.line(var1.x, var1.y, var1.z, var2.x, var2.y, var2.z, var3);
   }

   @EventHandler
   public void render(Render2DEvent var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      Render3DEvent var3 = var1.context();
      if (this.enabled() && var2.player != null && var2.world != null && var3.matrixStack() != null) {
         Matrix4f var4 = new Matrix4f(RenderPassExecutor.field_2);
         boolean var5 = RenderPassExecutor.field_1;
         RenderPassExecutor.field_2.set(var3.projectionMatrix());
         RenderPassExecutor.field_1 = true;

         try {
            this.field_1.begin();
            this.fn_4(var2, var2.player);
            if (this.otherPlayers.get()) {
               for (AbstractClientPlayerEntity var7 : var2.world.getPlayers()) {
                  if (var7 != var2.player) {
                     this.fn_4(var2, var7);
                  }
               }
            }

            for (Entity var12 : var2.world.getEntities()) {
               if (var12 instanceof EnderPearlEntity) {
                  this.fn_5(var2, var12, var12.getEntityPos(), var12.getVelocity());
               }
            }

            this.field_1.render(var3.matrixStack());
         } finally {
            RenderPassExecutor.field_2.set(var4);
            RenderPassExecutor.field_1 = var5;
         }
      }
   }

   private void fn_4(MinecraftClient var1, PlayerEntity var2) {
      if (fn_1(var2.getMainHandStack()) || fn_1(var2.getOffHandStack())) {
         Vec3d var3 = var2.getRotationVec(1.0F).multiply(1.5).add(var2.getVelocity().x, var2.isOnGround() ? 0.0 : var2.getVelocity().y, var2.getVelocity().z);
         this.fn_5(var1, var2, var2.getEyePos().add(0.0, -0.1, 0.0), var3);
      }
   }

   private void fn_5(MinecraftClient var1, Entity var2, Vec3d var3, Vec3d var4) {
      int var5 = this.accentColor.get() ? -10496 : this.lineColor.get();
      int var6 = this.accentColor.get() ? -10496 : this.fillColor.get();

      for (int var7 = 0; var7 < 300; var7++) {
         Vec3d var8 = var3.add(var4);
         if (var8.y < var1.world.getBottomY() - 64) {
            break;
         }

         BlockHitResult var9 = var1.world.raycast(new RaycastContext(var3, var8, ShapeType.COLLIDER, FluidHandling.NONE, var2));
         boolean var10 = var9.getType() == Type.BLOCK;
         Vec3d var11 = var10 ? var9.getPos() : var8;
         boolean var12 = false;
         if (this.entityDetection.get()) {
            Box var13 = new Box(var3, var8).expand(1.0);

            for (Entity var15 : var1.world
               .getOtherEntities(
                  var2, var13, var1x -> var1x.isAlive() && var1x.canHit() && !(var2 instanceof EnderPearlEntity var2x && var1x == var2x.getOwner())
               )) {
               Optional var16 = var15.getBoundingBox().expand(0.3).raycast(var3, var11);
               if (var16.isPresent()) {
                  var11 = (Vec3d)var16.get();
                  var10 = true;
                  var12 = true;
               }
            }
         }

         int var21 = this.gradient.get() ? Math.max(40, 220 - var7) : 220;
         if (this.gradient.get()) {
            this.field_1.gradientLine(var3.x, var3.y, var3.z, var11.x, var11.y, var11.z, this.fn_2(var5, var21), this.fn_2(var5, Math.max(40, var21 - 1)));
         } else {
            this.fn_3(var3, var11, this.fn_2(var5, var21));
         }

         if (var10) {
            TextFormatUtil var23 = this.fn_2(var12 ? 16729670 : var5, 255);
            double var24 = var11.x;
            double var17 = var11.y;
            double var19 = var11.z;
            if (this.landingBox.get()) {
               this.field_1
                  .box(
                     new Box(var24 - 0.25, var17 - 0.04, var19 - 0.25, var24 + 0.25, var17 + 0.04, var19 + 0.25), this.fn_2(var6, 60), var23, ShapeMode.Both, 0
                  );
            }

            if (this.crosshair.get()) {
               this.fn_3(var11.add(-0.35, 0.05, 0.0), var11.add(0.35, 0.05, 0.0), var23);
               this.fn_3(var11.add(0.0, 0.05, -0.35), var11.add(0.0, 0.05, 0.35), var23);
            }

            if (this.beam.get()) {
               this.field_1.gradientLine(var24, var17, var19, var24, var17 + this.beamHeight.get(), var19, this.fn_2(var5, 120), this.fn_2(var5, 0));
            }
            break;
         }

         var3 = var8;
         double var22 = var1.world.getFluidState(BlockPos.ofFloored(var3)).isIn(FluidTags.WATER) ? 0.8 : 0.99;
         var4 = var4.multiply(var22).add(0.0, -0.03, 0.0);
      }
   }
}
