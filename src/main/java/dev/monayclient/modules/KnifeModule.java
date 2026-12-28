package dev.monayclient.modules;

import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.math.RotationAxis;
import org.lwjgl.glfw.GLFW;

public final class KnifeModule extends Module {
   public static final Setting<NgocLongVanKiem26Enum> skin = Settings.enumValue("Skin", NgocLongVanKiem26Enum.NgocLong);
   private static final Setting<Double> activateKey = Settings.number("ActivateKey", -1.0, 348.0, 73.0, 1.0);
   private static final Setting<Double> bladeScale = Settings.number("BladeScale", 0.65, 1.25, 0.95, 0.05);
   private static final Setting<Boolean> bladeSounds = Settings.bool("BladeSounds", true);
   private static final Setting<Boolean> gloves = Settings.bool("Gloves", true);
   public static final KnifeModule field_1 = new KnifeModule();
   private static int field_2 = -100;
   private static int field_3 = -100;
   private static int field_4;
   private static int field_5 = -100;
   private static boolean field_6;
   private static Object field_7;
   private static NgocLongVanKiem26Enum field_8;

   private KnifeModule() {
      super("Knife", ModuleCategory.RENDER);
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(skin, activateKey, bladeScale, bladeSounds, gloves);
   }

   private static boolean fn_1(ItemStack var0) {
      return var0.isIn(ItemTags.SWORDS) || var0.isIn(ItemTags.AXES);
   }

   @Override
   protected void onDisable() {
      field_7 = null;
      field_6 = false;
      field_4 = 0;
      field_5 = -100;
      field_3 = -100;
      field_2 = -100;
   }

   static boolean fn_2() {
      return field_1.enabled() && bladeSounds.get();
   }

   private static void fn_3(SoundEvent var0, SoundEvent var1, float var2) {
      ClientPlayerEntity var3 = MinecraftClient.getInstance().player;
      if (bladeSounds.get() && var3 != null) {
         var3.playSound(skin.get() == NgocLongVanKiem26Enum.NgocLong ? var0 : var1, 0.45F, var2);
      }
   }

   static void fn_4() {
      ClientPlayerEntity var0 = MinecraftClient.getInstance().player;
      if (fn_2() && var0 != null && fn_1(var0.getMainHandStack())) {
         fn_3(SoundEvents.BLOCK_ANVIL_LAND, SoundEvents.BLOCK_AMETHYST_BLOCK_BREAK, 1.26F + 0.08F * field_4);
      }
   }

   @Override
   public void tick(MinecraftClient var1) {
      ClientPlayerEntity var2 = var1.player;
      if (var2 != null && fn_1(var2.getMainHandStack())) {
         if (field_8 != skin.get() || field_7 != var2.getMainHandStack().getItem() || field_2 > var2.age) {
            field_7 = var2.getMainHandStack().getItem();
            field_8 = skin.get();
            field_2 = var2.age;
            field_4 = 0;
            field_3 = -100;
            fn_3(SoundEvents.ITEM_AXE_SCRAPE, SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME, 1.12F);
         }

         int var3 = activateKey.get().intValue();
         boolean var4 = var3 >= 32 && var1.currentScreen == null && GLFW.glfwGetKey(var1.getWindow().getHandle(), var3) == 1;
         if (var4 && !field_6 && var2.age - field_3 > 19) {
            field_3 = var2.age;
            fn_3(SoundEvents.BLOCK_CHAIN_PLACE, SoundEvents.BLOCK_AMETHYST_BLOCK_HIT, 1.55F);
         }

         field_6 = var4;
         if (var2.handSwinging && var2.handSwingTicks <= 1 && var2.age - field_5 > 2) {
            field_4 = var2.age - field_5 > 19 ? 0 : (field_4 + 1) % (field_8 == NgocLongVanKiem26Enum.NgocLong ? 2 : 3);
            field_5 = var2.age;
            field_3 = -100;
         }
      } else {
         this.onDisable();
      }
   }

   public static boolean fn_5(
      AbstractClientPlayerEntity var0, Hand var1, ItemStack var2, float var3, float var4, float var5, MatrixStack var6, VertexConsumerProvider var7, int var8
   ) {
      if (field_1.enabled() && ModelPresetGroup.fn_1(var0) && fn_1(var2) && (!var0.isUsingItem() || var0.getActiveHand() != var1)) {
         int var9 = var1 == Hand.MAIN_HAND == (var0.getMainArm() == Arm.RIGHT) ? 1 : -1;
         float var10 = var0.age + var3;
         float var11 = Math.min(1.0F, Math.max(0.0F, (var10 - field_2) / 8.0F));
         float var12 = Math.min(1.0F, Math.max(0.0F, (var10 - field_3) / 26.0F));
         float var13 = (float)Math.sin(var4 * Math.PI);
         float var14 = (float)Math.sin(var12 * Math.PI);
         float var15 = 1.0F - var11;
         boolean var16 = skin.get() == NgocLongVanKiem26Enum.NgocLong;
         var6.translate(
            var9 * (0.438 - 0.16 * var14 - 0.27 * var13),
            -0.33 - 0.22 * var5 + 0.22 * var14 - 0.28 * var15 + 0.045 * Math.sin(var13 * 3.0F) + 0.009 * Math.sin(var10 * 0.13),
            -0.7 - 0.15 * var13
         );
         var6.multiply(
            RotationAxis.POSITIVE_Z
               .rotationDegrees(var9 * ((var16 ? 11 : 18) + var13 * (field_4 == 0 ? 44 : (field_4 == 1 ? -63 : 94)) + var15 * 68.0F - 24.0F * var14))
         );
         var6.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-19.0F - (var16 ? 35 : 24) * var13 + 14.0F * var14));
         var6.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(var9 * (-18.0F + var12 * 360.0F + 22.0F * var13)));
         float var17 = bladeScale.get().floatValue();
         var6.scale(var9 * var17, var17, var17);
         fn_6(var6, var7, skin.get(), gloves.get(), var8);
         return true;
      } else {
         return false;
      }
   }

   public static void fn_6(MatrixStack var0, VertexConsumerProvider var1, NgocLongVanKiem26Enum var2, boolean var3, int var4) {
      new ModulesHelper_25(var0, var1, 15728880).fn_5(var2 == NgocLongVanKiem26Enum.NgocLong, var3);
   }
}
