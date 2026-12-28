package dev.monayclient.modules;

import dev.monayclient.event.CancellableEvent;
import dev.monayclient.event.EventHandler;
import dev.monayclient.event.RotationOverrideEvent;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.glfw.GLFW;

public final class FreeLookModule extends Module {
   public final Setting<CameraPlayerEnum> mode = Settings.enumValue("Mode", CameraPlayerEnum.Camera);
   public final Setting<Boolean> holdMode = Settings.bool("HoldMode", true);
   public final Setting<Boolean> lookThroughWalls = Settings.bool("LookThroughWalls", false);
   public final Setting<Boolean> arrowKeys = Settings.bool("ArrowKeys", false);
   public final Setting<Boolean> invertKeyLogic = Settings.bool("InvertKeyLogic", false);
   public final Setting<Double> sensitivity = Settings.number("Sensitivity", 1.0, 10.0, 3.0, 1.0);
   public final Setting<Double> arrowSpeed = Settings.number("ArrowSpeed", 1.0, 10.0, 1.0, 1.0);
   public final Setting<NormalSmoothstepEnum> arrowLerp = Settings.enumValue("ArrowLerp", NormalSmoothstepEnum.Normal);
   private float field_1;
   private float field_2;
   private float field_3;
   private float field_4;
   private float field_5;
   private float field_6;
   private Perspective field_7;
   private ClientWorld field_8;

   public FreeLookModule() {
      super("FreeLook", ModuleCategory.RENDER);
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(this.mode, this.holdMode, this.sensitivity, this.lookThroughWalls, this.arrowKeys, this.arrowSpeed, this.arrowLerp, this.invertKeyLogic);
   }

   @Override
   protected void onEnable() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.player != null && var1.world != null) {
         this.field_8 = var1.world;
         this.field_7 = var1.options.getPerspective();
         this.field_1 = this.field_3 = this.field_5 = var1.player.getYaw();
         this.field_2 = this.field_4 = this.field_6 = var1.player.getPitch();
         var1.options.setPerspective(Perspective.THIRD_PERSON_BACK);
      } else {
         this.setEnabled(false);
      }
   }

   @Override
   protected void onDisable() {
      if (this.field_7 != null) {
         MinecraftClient.getInstance().options.setPerspective(this.field_7);
      }

      this.field_7 = null;
      this.field_8 = null;
   }

   @EventHandler
   public void mouse(CancellableEvent var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (this.enabled() && var2.player != null && var2.currentScreen == null && this.mode.get() == CameraPlayerEnum.Camera) {
         float var3 = this.sensitivity.get().floatValue() / 10.0F;
         this.field_1 = this.field_3 = MathHelper.wrapDegrees(this.field_1 + (float)var1.field_1 * var3);
         this.field_2 = this.field_4 = MathHelper.clamp(this.field_2 + (float)var1.field_2 * var3, -90.0F, 90.0F);
         var1.cancel();
      }
   }

   @EventHandler
   public void camera(RotationOverrideEvent var1) {
      if (this.enabled() && this.field_8 == MinecraftClient.getInstance().world) {
         var1.setRotation(this.field_1, this.field_2);
      }
   }

   private boolean fn_1(long var1, int var3) {
      return GLFW.glfwGetKey(var1, var3) == 1;
   }

   private float fn_2(float var1, float var2) {
      float var3 = 0.15F;
      switch ((NormalSmoothstepEnum)this.arrowLerp.get()) {
         case Smoothstep:
            var3 = var3 * var3 * (3.0F - 2.0F * var3);
            break;
         case EaseOut:
            var3 = 1.0F + (float)(2.70158 * Math.pow(var3 - 1.0F, 3.0) + 1.70158 * Math.pow(var3 - 1.0F, 2.0));
      }

      return var1 + MathHelper.wrapDegrees(var2 - var1) * var3;
   }

   @Override
   public void tick(MinecraftClient var1) {
      if (var1.player != null && var1.world == this.field_8) {
         if (this.holdMode.get() && this.keybind() >= 0 && !this.fn_1(var1.getWindow().getHandle(), this.keybind())) {
            this.setEnabled(false);
         } else if (this.arrowKeys.get() && var1.currentScreen == null) {
            long var2 = var1.getWindow().getHandle();
            float var4 = this.arrowSpeed.get().floatValue() * 0.5F * (this.invertKeyLogic.get() ? 1 : -1);
            float var5 = var4 * ((this.fn_1(var2, 262) ? 1 : 0) - (this.fn_1(var2, 263) ? 1 : 0));
            float var6 = var4 * ((this.fn_1(var2, 264) ? 1 : 0) - (this.fn_1(var2, 265) ? 1 : 0));
            if (this.mode.get() == CameraPlayerEnum.Player) {
               this.field_3 += var5;
               this.field_4 = MathHelper.clamp(this.field_4 + var6, -90.0F, 90.0F);
               this.field_1 = this.fn_2(this.field_1, this.field_3);
               this.field_2 = MathHelper.clamp(this.fn_2(this.field_2, this.field_4), -90.0F, 90.0F);
            } else {
               this.field_5 += var5;
               this.field_6 = MathHelper.clamp(this.field_6 + var6, -90.0F, 90.0F);
               var1.player.setYaw(this.fn_2(var1.player.getYaw(), this.field_5));
               var1.player.setPitch(MathHelper.clamp(this.fn_2(var1.player.getPitch(), this.field_6), -90.0F, 90.0F));
            }
         }
      } else {
         this.setEnabled(false);
      }
   }
}
