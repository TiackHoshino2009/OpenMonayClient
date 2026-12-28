package dev.monayclient.modules;

import dev.monayclient.MonayClient;
import dev.monayclient.event.CancellableEvent;
import dev.monayclient.event.EventHandler;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;

public final class FreecamModule extends Module {
   public final Setting<Double> speed = Settings.number("Speed", 1.0, 10.0, 1.0, 0.1);
   public final Setting<Boolean> continueWalking = Settings.bool("ContinueWalking", false);
   private Vec3d field_1 = Vec3d.ZERO;
   private Vec3d field_2 = Vec3d.ZERO;
   private float field_3;
   private float field_4;
   private ClientWorld field_5;
   private Perspective field_6;
   private boolean[] field_7;

   public FreecamModule() {
      super("Freecam", ModuleCategory.MISC);
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(this.speed, this.continueWalking);
   }

   private KeyBinding[] fn_1(MinecraftClient var1) {
      return new KeyBinding[]{
         var1.options.forwardKey, var1.options.backKey, var1.options.leftKey, var1.options.rightKey, var1.options.jumpKey, var1.options.sneakKey
      };
   }

   public boolean active() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      return this.enabled() && this.field_5 != null && var1.world == this.field_5 && var1.player != null;
   }

   @Override
   protected void onEnable() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.player != null && var1.world != null) {
         for (Module var3 : MonayClient.MODULES.all()) {
            if (var3 instanceof FreeLookModule && var3.enabled()) {
               var3.setEnabled(false);
            }
         }

         this.field_5 = var1.world;
         this.field_6 = var1.options.getPerspective();
         this.field_3 = var1.player.getYaw();
         this.field_4 = MathHelper.clamp(var1.player.getPitch(), -30.0F, 35.0F);
         this.field_1 = this.field_2 = var1.player.getEyePos().subtract(Vec3d.fromPolar(this.field_4, this.field_3).multiply(3.8)).add(0.0, 0.28, 0.0);
         this.field_7 = new boolean[6];
         KeyBinding[] var4 = this.fn_1(var1);

         for (int var5 = 0; var5 < 6; var5++) {
            this.field_7[var5] = var4[var5].isPressed();
         }

         var1.options.setPerspective(Perspective.THIRD_PERSON_BACK);
      } else {
         this.setEnabled(false);
      }
   }

   @Override
   protected void onDisable() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (this.field_5 != null) {
         for (KeyBinding var5 : this.fn_1(var1)) {
            var5.setPressed(false);
         }

         if (this.field_6 != null) {
            var1.options.setPerspective(this.field_6);
         }
      }

      this.field_5 = null;
      this.field_6 = null;
   }

   @EventHandler
   public void mouse(CancellableEvent var1) {
      if (this.active() && MinecraftClient.getInstance().currentScreen == null) {
         this.field_3 = MathHelper.wrapDegrees(this.field_3 + (float)var1.field_1 * 0.15F);
         this.field_4 = MathHelper.clamp(this.field_4 + (float)var1.field_2 * 0.15F, -90.0F, 90.0F);
         var1.cancel();
      }
   }

   private int fn_2(long var1, int var3) {
      return GLFW.glfwGetKey(var1, var3) == 1 ? 1 : 0;
   }

   @Override
   public void tick(MinecraftClient var1) {
      if (!this.active()) {
         this.setEnabled(false);
      } else {
         if (var1.options.getPerspective() != Perspective.THIRD_PERSON_BACK) {
            var1.options.setPerspective(Perspective.THIRD_PERSON_BACK);
         }

         this.field_2 = this.field_1;
         if (var1.currentScreen == null) {
            long var2 = var1.getWindow().getHandle();
            double var4 = this.fn_2(var2, 87) - this.fn_2(var2, 83);
            double var6 = this.fn_2(var2, 68) - this.fn_2(var2, 65);
            double var8 = this.fn_2(var2, 32) - this.fn_2(var2, 340);
            Vec3d var10 = Vec3d.fromPolar(0.0F, this.field_3)
               .multiply(var4)
               .add(Vec3d.fromPolar(0.0F, this.field_3 + 90.0F).multiply(var6))
               .add(0.0, var8, 0.0);
            if (var10.lengthSquared() > 1.0) {
               var10 = var10.normalize();
            }

            this.field_1 = this.field_1.add(var10.multiply(this.speed.get() * (this.fn_2(var2, 341) == 1 ? 1.0 : 0.5)));
         }
      }
   }

   public void suppressInput(MinecraftClient var1) {
      if (this.active()) {
         KeyBinding[] var2 = this.fn_1(var1);

         for (int var3 = 0; var3 < 6; var3++) {
            var2[var3].setPressed(var1.currentScreen == null && this.continueWalking.get() && this.field_7[var3]);
         }
      }
   }

   public Vec3d position(float var1) {
      return this.field_2.lerp(this.field_1, MathHelper.clamp(var1, 0.0F, 1.0F));
   }

   public float yaw() {
      return this.field_3;
   }

   public float pitch() {
      return this.field_4;
   }

   public static FreecamModule fn_3() {
      for (Module var1 : MonayClient.MODULES.all()) {
         if (var1 instanceof FreecamModule var2 && var2.active()) {
            return var2;
         }
      }

      return null;
   }
}
