package dev.monayclient.modules;

import dev.monayclient.gui.GuiManager;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.render.RenderHelper_2;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Items;

public final class DragonElytraModule extends Module {
   public static final DragonElytraModule field_1 = new DragonElytraModule();
   private final Setting<Integer> membraneColor = Settings.color("MembraneColor", -16721476);
   private final Setting<Integer> wingEdgeColor = Settings.color("WingEdgeColor", -16308);
   private final Setting<Double> wingSize = Settings.number("WingSize", 0.6, 1.55, 1.0, 0.05);
   private final Setting<Double> flapSpeed = Settings.number("FlapSpeed", 0.3, 2.4, 1.0, 0.05);
   private final Setting<Double> flapStrength = Settings.number("FlapStrength", 0.0, 1.5, 1.0, 0.05);
   private final Setting<Boolean> wingGlow = Settings.bool("WingGlow", true);
   private final Setting<Boolean> flightOnly = Settings.bool("FlightOnly", false);

   private DragonElytraModule() {
      super("DragonElytra", ModuleCategory.RENDER);
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(this.wingSize, this.flapSpeed, this.flapStrength, this.membraneColor, this.wingEdgeColor, this.wingGlow, this.flightOnly);
   }

   public boolean applies(LivingEntity var1) {
      return this.enabled()
         && var1 != null
         && var1 == MinecraftClient.getInstance().player
         && !var1.isInvisible()
         && var1.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA)
         && (!this.flightOnly.get() || var1.isGliding());
   }

   public boolean draw(MatrixStack var1, VertexConsumerProvider var2, int var3, LivingEntity var4, float var5) {
      if (!this.applies(var4)) {
         return false;
      }

      boolean var6 = var4.isGliding();
      double var7 = GuiManager.field_13 ? var4.age + var5 : 0.0;
      double var9 = var6 ? (GuiManager.field_13 ? Math.clamp((var4.getGlidingTicks() + var5) / 5.0, 0.0, 1.0) : 1.0) : 0.0;
      var1.push();

      try {
         if (var4.isInSneakingPose() && !var6) {
            var1.translate(0.0, 0.19, 0.07);
         }

         RenderHelper_2.fn_1(
            var1,
            var2,
            var3,
            var9,
            var7 * this.flapSpeed.get(),
            this.wingSize.get(),
            GuiManager.field_13 ? this.flapStrength.get() : 0.0,
            this.membraneColor.get(),
            this.wingEdgeColor.get(),
            this.wingGlow.get()
         );
      } finally {
         var1.pop();
      }

      return true;
   }
}
