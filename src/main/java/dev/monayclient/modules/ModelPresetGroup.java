package dev.monayclient.modules;

import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.module.ModuleManager;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

public final class ModelPresetGroup extends Module {
   public static final Setting<JadeDragonPeachCatEnum> modelPreset = Settings.enumValue("ModelPreset", JadeDragonPeachCatEnum.JadeDragon);
   public static final Setting<Boolean> modelExtras = Settings.bool("ModelExtras", true);
   public static final Setting<Boolean> showVanillaArmor = Settings.bool("ShowVanillaArmor", false);
   public static final Setting<Double> tailSwing = Settings.number("TailSwing", 0.0, 2.0, 1.0, 0.1);
   public static final Setting<AuroraLotusEnum> skyMode = Settings.enumValue("SkyMode", AuroraLotusEnum.Aurora);
   public static final Setting<Double> skyOpacity = Settings.number("SkyOpacity", 0.0, 100.0, 75.0, 5.0);
   public static final Setting<Double> starCount = Settings.number("StarCount", 0.0, 360.0, 165.0, 5.0);
   public static final Setting<Boolean> shootingStars = Settings.bool("ShootingStars", true);
   private static final Setting<SamuraiReverseEnum> grip = Settings.enumValue("Grip", SamuraiReverseEnum.Samurai);
   private static final Setting<Double> swingAngle = Settings.number("SwingAngle", 0.0, 80.0, 33.0, 1.0);
   private static final Setting<Double> jumpStrength = Settings.number("JumpStrength", 0.1, 2.0, 1.0, 0.1);
   private static final Setting<Double> runStrength = Settings.number("RunStrength", 0.1, 2.0, 1.0, 0.1);
   private static final Setting<Boolean> firstPerson = Settings.bool("FirstPerson", true);
   private static final Setting<Boolean> sprintOnly = Settings.bool("SprintOnly", false);
   public static final ModelPresetGroup field_1 = new ModelPresetGroup("Skin3D", modelPreset, modelExtras, tailSwing, showVanillaArmor);
   public static final ModelPresetGroup field_2 = new ModelPresetGroup("Sky", skyMode, skyOpacity, starCount, shootingStars);
   public static final ModelPresetGroup field_3 = new ModelPresetGroup("JumpAnimation", jumpStrength);
   public static final ModelPresetGroup field_4 = new ModelPresetGroup("RunAnimation", runStrength, sprintOnly);
   public static final ModelPresetGroup field_5 = new ModelPresetGroup("WeaponPose", grip, swingAngle, firstPerson);
   private final List<Setting<?>> field_6;

   private ModelPresetGroup(String var1, Setting<?>... var2) {
      super(var1, ModuleCategory.RENDER);
      this.field_6 = List.of(var2);
   }

   @Override
   public List<Setting<?>> settings() {
      return this.field_6;
   }

   public static void registerModules(ModuleManager var0) {
      for (ModelPresetGroup var2 : List.of(field_1, field_2, field_3, field_4, field_5)) {
         var0.register(var2);
      }
   }

   public static boolean fn_1(LivingEntity var0) {
      return var0 == MinecraftClient.getInstance().player && var0 != null && !var0.isSpectator();
   }

   public static ClientPlayerEntity fn_2(EntityRenderState var0) {
      ClientPlayerEntity var1 = MinecraftClient.getInstance().player;
      return var1 != null && var0 instanceof PlayerEntityRenderState var2 && var2.id == var1.getId() ? var1 : null;
   }

   public static boolean fn_3(LivingEntity var0) {
      return field_1.enabled() && fn_1(var0) && !var0.isInvisible();
   }

   private static boolean fn_4(LivingEntity var0) {
      return !var0.isOnGround()
         && !var0.hasVehicle()
         && !var0.isTouchingWater()
         && !var0.isClimbing()
         && !var0.isGliding()
         && !MinecraftClient.getInstance().player.getAbilities().flying;
   }

   private static boolean fn_5(LivingEntity var0) {
      return field_4.enabled() && var0.isOnGround() && (!sprintOnly.get() || var0.isSprinting()) && !var0.isSneaking();
   }

   public static void fn_6(PlayerEntityModel var0, LivingEntity var1, float var2, float var3, float var4) {
      if (fn_1(var1) && !var1.isSleeping() && !var1.hasVehicle() && !var1.isGliding() && !var1.isSwimming()) {
         boolean var5 = field_3.enabled() && fn_4(var1);
         boolean var6 = fn_5(var1) && var3 > 0.02;
         boolean var7 = field_5.enabled() && ModulesHelper_32.fn_1(var1.getMainHandStack()) && !var1.isUsingItem();
         if (var5 || var6 || var7) {
            if (var5) {
               float var8 = jumpStrength.get().floatValue();
               float var9 = MathHelper.clamp((float)var1.getVelocity().y * 2.0F, -1.0F, 1.0F);
               var0.leftLeg.pitch = -0.49F * var8;
               var0.rightLeg.pitch = 0.38F * var8;
               var0.leftLeg.roll = -0.1F * var8;
               var0.rightLeg.roll = 0.1F * var8;
               if (!var1.isUsingItem() && var1.getHandSwingProgress(1.0F) <= 0.0F) {
                  var0.rightArm.roll = (0.5F - var9 * 0.21F) * var8;
                  var0.leftArm.roll = -var0.rightArm.roll;
                  var0.rightArm.pitch = (-0.66F - 0.48F * var9) * var8;
                  var0.leftArm.pitch = (0.49F - 0.28F * var9) * var8;
               }
            } else if (var6) {
               float var11 = runStrength.get().floatValue() * var3;
               float var13 = MathHelper.sin(var2 * 0.6662F);
               var0.body.pitch = 0.24F * var11;
               var0.body.roll = 0.069F * var11 * var13;
               var0.rightLeg.pitch *= 1.0F + 0.24F * var11;
               var0.leftLeg.pitch *= 1.0F + 0.24F * var11;
               if (!var1.isUsingItem() && var1.getHandSwingProgress(1.0F) <= 0.0F) {
                  var0.leftArm.pitch -= 0.22F * var11;
                  var0.rightArm.pitch -= 0.22F * var11;
                  var0.rightArm.roll += 0.18F * var11;
                  var0.leftArm.roll -= 0.18F * var11;
               }
            }

            if (var7) {
               boolean var12 = var1.getMainArm() == Arm.LEFT;
               ModelPart var14 = var12 ? var0.leftArm : var0.rightArm;
               float var10 = 1.0F - MathHelper.sin((float)Math.sqrt(var1.getHandSwingProgress(1.0F)) * (float) Math.PI);

               var14.pitch = var14.pitch + var10 * switch ((SamuraiReverseEnum)grip.get()) {
                  case Samurai -> -0.55F;
                  case Reverse -> 0.59F;
                  case Guard -> -1.07F;
               };
               var14.roll = var14.roll + var10 * (var12 ? -1 : 1) * (grip.get() == SamuraiReverseEnum.Guard ? -0.24F : 0.27F);
            }

            var0.leftSleeve.setTransform(var0.leftArm.getTransform());
            var0.rightSleeve.setTransform(var0.rightArm.getTransform());
            var0.leftPants.setTransform(var0.leftLeg.getTransform());
            var0.rightPants.setTransform(var0.rightLeg.getTransform());
            var0.jacket.setTransform(var0.body.getTransform());
         }
      }
   }

   public static void fn_7(LivingEntity var0, float var1, Hand var2, float var3, ItemStack var4, MatrixStack var5) {
      if (fn_1(var0) && !var0.isUsingItem()) {
         int var6 = var2 == Hand.MAIN_HAND == (var0.getMainArm() == Arm.RIGHT) ? 1 : -1;
         float var7 = var0.age + var1;
         if (field_3.enabled() && fn_4(var0)) {
            float var8 = MathHelper.clamp((float)var0.getVelocity().y, -0.65F, 0.5F) * jumpStrength.get().floatValue();
            var5.translate(0.0F, -0.065F * var8, 0.025F * var8);
            var5.multiply(RotationAxis.POSITIVE_X.rotationDegrees(10.0F * var8));
         }

         if (fn_5(var0)) {
            float var10 = (float)Math.min(1.0, var0.getVelocity().horizontalLength() * 4.0) * runStrength.get().floatValue();
            var5.translate(var6 * 0.031F * var10 * MathHelper.cos(var7 * 0.66F), 0.025F * var10 * MathHelper.sin(var7 * 1.32F), 0.0F);
         }

         if (field_5.enabled() && firstPerson.get() && ModulesHelper_32.fn_1(var4)) {
            float var11 = MathHelper.sin(MathHelper.sqrt(var3) * (float) Math.PI);

            float var9 = switch ((SamuraiReverseEnum)grip.get()) {
               case Samurai -> 12.0F;
               case Reverse -> -32.0F;
               case Guard -> -17.0F;
            };
            var5.translate(var6 * (grip.get() == SamuraiReverseEnum.Guard ? -0.075 : 0.02), -0.015, -0.015);
            var5.translate(var6 * 0.48, -0.38, -0.68);
            var5.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var6 * (var9 - swingAngle.get().floatValue() * var11)));
            var5.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var6 * (grip.get() == SamuraiReverseEnum.Reverse ? 48 : 14) * var11));
            var5.translate(-var6 * 0.48, 0.38, 0.68);
         }
      }
   }
}
