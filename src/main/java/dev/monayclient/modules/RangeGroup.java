package dev.monayclient.modules;

import dev.monayclient.gui.GuiManager;
import dev.monayclient.input.AimController;
import dev.monayclient.mixin.InputAccessor;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.module.ModuleManager;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.function.Predicate;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.StartMain;
import net.minecraft.block.AbstractFireBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public final class RangeGroup extends Module {
   private final AimAssistAutoAggroPearlEnum field_1;
   private final ArrayList<Setting<?>> field_2 = new ArrayList<>();
   private final Setting<Double> range = Settings.number("Range", 1.0, 8.0, 4.5, 0.1);
   private final Setting<Double> delayTicks = Settings.number("Delay (ticks)", 0.0, 40.0, 3.0, 1.0);
   private final Setting<Double> turnSpeed = Settings.number("Turn speed", 0.5, 20.0, 7.0, 0.5);
   private final Setting<Double> fOV = Settings.number("FOV", 5.0, 180.0, 65.0, 1.0);
   private final Setting<Double> cPS = Settings.number("CPS", 1.0, 20.0, 10.0, 1.0);
   private final Setting<Double> chance = Settings.number("Chance (%)", 0.0, 100.0, 40.0, 1.0);
   private final Setting<Double> health = Settings.number("Health", 1.0, 36.0, 14.0, 1.0);
   private final Setting<Double> range_2 = Settings.number("Range", 1.0, 16.0, 8.0, 1.0);
   private final Setting<Double> smoothness = Settings.number("Smoothness", 1.0, 100.0, 54.0, 1.0);
   private final Setting<Double> randomness = Settings.number("Randomness", 0.0, 20.0, 0.0, 1.0);
   private final Setting<Double> minCooldown = Settings.number("MinCooldown", 0.0, 100.0, 99.0, 1.0);
   private final Setting<Boolean> tPSSync = Settings.bool("TPSSync", true);
   private final Setting<Boolean> requireMouseDown = Settings.bool("Require mouse down", true);
   private final Setting<Boolean> aimVertically = Settings.bool("Aim vertically", true);
   private final Setting<Boolean> weaponsOnly = Settings.bool("Weapons only", false);
   private final Setting<Boolean> playersOnly = Settings.bool("Players only", false);
   private final Setting<Boolean> swapBack = Settings.bool("Swap back", true);
   private final Setting<Boolean> lowHealthOnly = Settings.bool("Low health only", false);
   private final Setting<Boolean> aboveHead = Settings.bool("Above head", true);
   private final Setting<Boolean> rotate = Settings.bool("Rotate", false);
   private final Setting<Boolean> onlyWhenTargeting = Settings.bool("Only when targeting", false);
   private final Setting<Boolean> visibleCheck = Settings.bool("Visible check", true);
   private final List<Setting<SwordAxeEnum>> field_3 = new ArrayList<>();
   private ClientPlayerEntity field_4;
   private int field_5 = -1;
   private int field_6;
   private int field_7;
   private int field_8 = -1;
   private int field_9 = -1;
   private int field_10;
   private int field_11;
   private boolean field_12;
   private final ModulesHelper_38 field_13 = new ModulesHelper_38();
   private double field_14;
   private static long field_15 = -1L;
   private static WeakReference<Object> field_16 = new WeakReference<>(null);
   private static RangeGroup field_17;
   private static RangeGroup field_18;
   private static RangeGroup field_19;
   private static RangeGroup field_20;
   private final Setting<Boolean> tapInAir = Settings.bool("TapInAir", false);
   private final Setting<Boolean> aimDownXp = Settings.bool("AimDownXp", true);
   private final Setting<Boolean> requireTotem = Settings.bool("RequireTotem", true);
   private final Setting<Double> tapRelease = Settings.number("TapRelease", 1.0, 10.0, 2.0, 1.0);
   private final Setting<Double> throwChance = Settings.number("ThrowChance", 0.0, 100.0, 100.0, 1.0);
   private int field_21;
   private boolean field_22;
   private long field_23;
   private static final Map<EndCrystalEntity, Boolean> field_24 = new WeakHashMap<>();

   private RangeGroup(AimAssistAutoAggroPearlEnum var1) {
      super(var1.name(), ModuleCategory.COMBAT);
      this.field_1 = var1;
      switch (var1) {
         case AimAssist:
            field_18 = this;
            this.fn_1(
               this.aimVertically,
               this.range,
               this.fOV,
               this.turnSpeed,
               this.smoothness,
               this.randomness,
               this.weaponsOnly,
               this.playersOnly,
               this.visibleCheck
            );
            break;
         case AutoAggroPearl:
            this.delayTicks.set(10.0);
            this.fn_1(this.delayTicks, this.range_2, this.visibleCheck, this.swapBack);
            break;
         case AutoClicker:
            this.fn_1(this.cPS, this.requireMouseDown, this.weaponsOnly);
            break;
         case AutoHotbar:
            this.fn_1(this.delayTicks);

            for (SwordAxeEnum var5 : SwordAxeEnum.values()) {
               Setting var6 = Settings.enumValue("Slot " + (this.field_3.size() + 1), var5);
               this.field_3.add(var6);
               this.fn_1(var6);
            }
            break;
         case AutoJumpReset:
            this.fn_1(this.chance, this.onlyWhenTargeting);
            break;
         case AutoShieldDisabler:
            this.weaponsOnly.set(true);
            this.fn_1(this.weaponsOnly, this.swapBack, this.delayTicks);
            break;
         case AutoTrap:
            this.fn_1(this.range, this.delayTicks, this.aboveHead, this.swapBack, this.playersOnly);
            break;
         case AutoXP:
            this.fn_1(this.delayTicks, this.throwChance, this.aimDownXp, this.swapBack);
            break;
         case AutoWTap:
            field_19 = this;
            this.fn_1(this.tapRelease, this.tapInAir, this.playersOnly);
            break;
         case AirplaceOptimizer:
            field_20 = this;
            this.fn_1(this.requireTotem);
            break;
         case Criticals:
            this.fn_1(this.weaponsOnly, this.playersOnly, this.delayTicks);
            break;
         case CrystalOptimizer:
            field_17 = this;
            this.fn_1(this.delayTicks);
            break;
         case TriggerBot:
            this.requireMouseDown.set(false);
            this.fn_1(this.requireMouseDown, this.weaponsOnly, this.playersOnly, this.delayTicks, this.minCooldown, this.tPSSync);
            break;
         case AutoShield:
            this.fn_1(this.health, this.lowHealthOnly, this.range);
            break;
         case AutoSword:
            this.fn_1(this.requireMouseDown);
      }
   }

   private void fn_1(Setting<?>... var1) {
      Collections.addAll(this.field_2, var1);
   }

   public static void registerModules(ModuleManager var0) {
      WorldRenderEvents.START_MAIN.register((StartMain)var0x -> {
         if (field_18 != null && field_18.enabled()) {
            field_18.fn_12(MinecraftClient.getInstance());
         }
      });

      for (InventoryTotemV1TotemGuardEnum var4 : InventoryTotemV1TotemGuardEnum.values()) {
         var0.register(new ModulesHelper_34(var4));
      }

      for (AimAssistAutoAggroPearlEnum var8 : AimAssistAutoAggroPearlEnum.values()) {
         var0.register(new RangeGroup(var8));
      }

      ActivateKeyGroup.registerModules(var0);
      var0.register(new PvPOverlayModule());
   }

   @Override
   public List<Setting<?>> settings() {
      return this.field_2;
   }

   @Override
   protected void onDisable() {
      this.field_22 = false;
      this.field_21 = 0;
      this.field_13.finish(MinecraftClient.getInstance(), true);
      this.fn_2();
      this.field_4 = null;
      this.field_5 = -1;
      this.field_6 = this.field_7 = this.field_11 = 0;
      this.field_8 = -1;
      this.field_9 = -1;
   }

   private void fn_2() {
      if (this.field_12) {
         MinecraftClient var1 = MinecraftClient.getInstance();
         if (this.field_4 != null && var1.player == this.field_4 && var1.interactionManager != null && this.field_4.isBlocking()) {
            var1.interactionManager.stopUsingItem(this.field_4);
         }

         this.field_12 = false;
      }
   }

   public static boolean fn_3(Entity var0) {
      if (!(var0 instanceof PlayerEntity var1)) {
         return false;
      } else {
         FriendsModule var2 = GuiManager.fn_6(FriendsModule.class);
         return var2 != null && var2.enabled() && var2.isFriend(var1);
      }
   }

   public static void fn_4(MinecraftClient var0, Input var1) {
      RangeGroup var2 = field_19;
      if (var2 != null && var2.enabled() && var2.field_21 > 0) {
         if (var2.field_4 == var0.player && ActivateKeyGroup.fn_18(var0) && var1.playerInput.forward() && (var2.tapInAir.get() || var0.player.isOnGround())) {
            var2.field_21--;
            PlayerInput var3 = var1.playerInput;
            var1.playerInput = new PlayerInput(
               false, var3.backward(), var3.left(), var3.right(), var3.jump(), var3.sneak(), var3.sprint()
            );
            ((InputAccessor)var1).monay$setMovement(new Vec2f(var1.getMovementInput().x, 0.0F));
         } else {
            var2.field_21 = 0;
         }
      }
   }

   static boolean fn_5(MinecraftClient var0, BlockHitResult var1, boolean var2) {
      RangeGroup var3 = field_20;
      if (var3 == null || !var3.enabled()) {
         return false;
      }

      if (var2 && !CheckTabGroup.fn_10(var0, false)) {
         return true;
      }

      if (var3.field_22 && var0.options.useKey.isPressed()) {
         return true;
      }

      if (!var2 || var1 == null || !var0.player.getMainHandStack().isOf(Items.RESPAWN_ANCHOR) || var0.world.getRegistryKey() == World.NETHER) {
         return false;
      }

      if (fn_17(var0) || ModulesHelper_16.fn_9(var0) || ActivateKeyGroup.fn_1() || ModulesHelper_18.fn_2()) {
         return true;
      }

      if (!ModulesHelper_32.fn_13(var0, var1, var1.getBlockPos()) || var0.player.getOffHandStack().isOf(Items.GLOWSTONE)) {
         return true;
      }

      if (var3.requireTotem.get() && !var0.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
         var0.player.sendMessage(Text.literal(GuiManager.fn_3("Offhand totem required", "Cần vật tổ tay phụ")), true);
         return true;
      }

      var3.field_22 = var0.options.useKey.isPressed();
      if (ModulesHelper_16.fn_1(var0, Hand.MAIN_HAND, var1).isAccepted()) {
         var0.player.swingHand(Hand.MAIN_HAND);
      }

      fn_18(var0);
      return true;
   }

   public static void fn_6(MinecraftClient var0, Entity var1) {
      if (field_19 != null
         && field_19.enabled()
         && var1 instanceof LivingEntity var2
         && ModulesHelper_32.fn_4(var0, var2, field_19.playersOnly.get())
         && var0.player.isSprinting()
         && var0.options.forwardKey.isPressed()
         && (field_19.tapInAir.get() || var0.player.isOnGround())) {
         field_19.field_4 = var0.player;
         field_19.field_21 = field_19.tapRelease.get().intValue();
      }

      CheckTabGroup.fn_15(var1);
      if (field_17 != null && var1 instanceof EndCrystalEntity var3) {
         field_24.put(var3, true);
         field_17.field_9 = var1.getId();
         field_17.field_10 = var0.player.age;
      }
   }

   private static boolean fn_7(ItemStack var0) {
      return var0.isIn(ItemTags.SWORDS) || var0.isIn(ItemTags.AXES) || var0.isOf(Items.MACE) || var0.isOf(Items.TRIDENT);
   }

   private boolean fn_8(LivingEntity var1) {
      return var1 != this.field_4
         && !CheckTabGroup.fn_9(var1)
         && var1.isAlive()
         && var1.isAttackable()
         && !var1.isSpectator()
         && !var1.isInvulnerable()
         && (!fn_3(var1) || !GuiManager.fn_6(FriendsModule.class).antiTriggerBot.get())
         && !(var1 instanceof PlayerEntity var2 && var2.isCreative())
         && (!this.playersOnly.get() || var1 instanceof PlayerEntity)
         && !(var1 instanceof ArmorStandEntity);
   }

   private boolean fn_9(Entity var1, double var2) {
      Vec3d var4 = this.field_4.getEyePos();
      Box var5 = var1.getBoundingBox();
      double var6 = Math.clamp(var4.x, var5.minX, var5.maxX);
      double var8 = Math.clamp(var4.y, var5.minY, var5.maxY);
      double var10 = Math.clamp(var4.z, var5.minZ, var5.maxZ);
      return var4.squaredDistanceTo(var6, var8, var10) <= var2 * var2;
   }

   private float fn_10(Vec3d var1) {
      return (float)Math.toDegrees(Math.atan2(var1.z - this.field_4.getZ(), var1.x - this.field_4.getX())) - 90.0F;
   }

   private float fn_11(Vec3d var1) {
      return (float)(-Math.toDegrees(Math.atan2(var1.y - this.field_4.getEyeY(), Math.hypot(var1.x - this.field_4.getX(), var1.z - this.field_4.getZ()))));
   }

   private void fn_12(MinecraftClient var1) {
      long var2 = System.nanoTime();
      double var4 = this.field_23 == 0L ? 0.33 : Math.clamp((var2 - this.field_23) / 5.0E7, 0.001, 1.0);
      this.field_23 = var2;
      if (ActivateKeyGroup.fn_18(var1)
         && this.field_4 == var1.player
         && var1.options.attackKey.isPressed()
         && !this.field_4.isUsingItem()
         && !ActivateKeyGroup.fn_1()
         && !ModulesHelper_18.fn_2()
         && (!this.weaponsOnly.get() || fn_7(this.field_4.getMainHandStack()))) {
         Vec3d var6 = this.fn_13(var1);
         if (var6 != null) {
            float var7 = MathHelper.wrapDegrees(this.fn_10(var6) - this.field_4.getYaw());
            float var8 = this.aimVertically.get() ? this.fn_11(var6) - this.field_4.getPitch() : 0.0F;
            double var9 = Math.hypot(var7, var8);
            if (!(var9 < 0.08)) {
               double var11 = this.smoothness.get() * 0.01;
               if (this.randomness.get() > 0.0) {
                  var11 *= 1.0 + (this.field_4.getRandom().nextFloat() * 2.0F - 1.0F) * this.randomness.get() * 0.01;
               }

               float var13 = (float)Math.min(1.0 - Math.pow(1.0 - Math.clamp(var11, 0.01, 1.0), var4), this.turnSpeed.get() * var4 / var9);
               this.field_4.setYaw(this.field_4.getYaw() + var7 * var13);
               if (this.aimVertically.get()) {
                  this.field_4.setPitch(Math.clamp(this.field_4.getPitch() + var8 * var13, -90.0F, 90.0F));
               }
            }
         }
      } else {
         this.field_5 = -1;
      }
   }

   private Vec3d fn_13(MinecraftClient var1) {
      Vec3d var2 = this.field_4.getEyePos();
      Vec3d var3 = this.field_4.getRotationVec(1.0F);
      double var4 = Double.POSITIVE_INFINITY;
      Vec3d var6 = null;
      int var7 = -1;

      for (LivingEntity var9 : var1.world.getEntitiesByClass(LivingEntity.class, this.field_4.getBoundingBox().expand(this.range.get()), this::fn_8)) {
         if (this.fn_9(var9, this.range.get()) && !this.field_4.isTeammate(var9)) {
            Box var10 = var9.getBoundingBox();
            Vec3d var11 = var10.getCenter();
            double var12 = Math.max(0.0, var11.subtract(var2).dotProduct(var3));
            Vec3d var14 = var2.add(var3.multiply(var12));
            Vec3d var15 = ModulesHelper_32.fn_2(var10.contract(Math.min(0.08, Math.min(var10.getLengthX(), var10.getLengthY()) * 0.2)), var14);
            Vec3d var16 = var11.add(0.0, var10.getLengthY() * 0.15, 0.0);

            for (int var17 = 0; var17 < 5; var17++) {
               Vec3d var18 = switch (var17) {
                  case 0 -> var16;
                  case 1 -> var15.lerp(var16, 0.84);
                  case 2 -> var9.getEyePos();
                  case 3 -> var15;
                  default -> var11.add(0.0, -var10.getLengthY() * 0.32, 0.0);
               };
               double var19 = this.aimVertically.get()
                  ? ModulesHelper_32.fn_5(var1, var18)
                  : Math.abs(MathHelper.wrapDegrees(this.fn_10(var18) - this.field_4.getYaw()));
               if (!(var19 > this.fOV.get() * 0.5)) {
                  double var21 = var19 + var12 * 0.12 + var18.distanceTo(var16) * 12.0 - (this.field_5 == var9.getId() ? 1.4 : 0.0);
                  if (var1.crosshairTarget instanceof EntityHitResult var23 && var23.getEntity() == var9) {
                     var21 -= 5.0;
                  }

                  if (!this.visibleCheck.get() || ModulesHelper_32.fn_9(var1, var2, var18, false).getType() == Type.MISS) {
                     if (var21 < var4) {
                        var6 = var18;
                        var7 = var9.getId();
                        var4 = var21;
                     }
                     break;
                  }
               }
            }
         }
      }

      this.field_5 = var7;
      return var6;
   }

   private LivingEntity fn_14(MinecraftClient var1) {
      double var2 = Double.POSITIVE_INFINITY;
      LivingEntity var4 = null;

      for (LivingEntity var6 : var1.world.getEntitiesByClass(LivingEntity.class, this.field_4.getBoundingBox().expand(this.range.get()), this::fn_8)) {
         if (this.fn_9(var6, this.range.get()) && (!this.visibleCheck.get() || this.field_4.canSee(var6))) {
            double var7 = this.field_4.squaredDistanceTo(var6);
            if (var7 < var2) {
               var2 = var7;
               var4 = var6;
            }
         }
      }

      return var4;
   }

   private int fn_15(Predicate<ItemStack> var1) {
      PlayerInventory var2 = this.field_4.getInventory();

      for (int var3 = 0; var3 < 9; var3++) {
         if (var1.test(var2.getStack(var3))) {
            return var3;
         }
      }

      return -1;
   }

   private boolean fn_16(int var1) {
      if (var1 < 0) {
         return false;
      }

      if (this.field_4.getInventory().getSelectedSlot() != var1) {
         AimController.fn_1(var1);
      }

      return true;
   }

   static boolean fn_17(MinecraftClient var0) {
      return var0.player != null && field_15 == var0.player.age && field_16.get() == var0.world;
   }

   static void fn_18(MinecraftClient var0) {
      field_15 = var0.player.age;
      if (field_16.get() != var0.world) {
         field_16 = new WeakReference<>(var0.world);
      }
   }

   static boolean fn_19(EndCrystalEntity var0, int var1) {
      return var0.isAlive() && !var0.isRemoved() && !field_24.containsKey(var0);
   }

   private void fn_20(int var1) {
      this.field_6 = this.field_4.age + Math.max(1, var1);
      field_15 = this.field_4.age;
      if (field_16.get() != this.field_4.getEntityWorld()) {
         field_16 = new WeakReference<>(this.field_4.getEntityWorld());
      }
   }

   private void fn_21() {
      this.fn_20(this.delayTicks.get().intValue());
   }

   private boolean fn_22(MinecraftClient var1, Item var2, BlockHitResult var3) {
      if (var3 == null || !ModulesHelper_16.fn_9(var1) && ModulesHelper_32.fn_13(var1, var3, var3.getBlockPos())) {
         int var4 = this.fn_15(var1x -> var1x.isOf(var2));
         if (var4 < 0) {
            return false;
         }

         this.field_13.select(var1, var4, this.swapBack.get());
         ActionResult var5 = var3 == null
            ? var1.interactionManager.interactItem(this.field_4, Hand.MAIN_HAND)
            : ModulesHelper_16.fn_1(var1, Hand.MAIN_HAND, var3);
         if (var5.isAccepted()) {
            this.field_4.swingHand(Hand.MAIN_HAND);
         }

         this.fn_21();
         return var5.isAccepted();
      } else {
         return false;
      }
   }

   private void fn_23(MinecraftClient var1, Entity var2) {
      if (!(var2 instanceof LivingEntity var3 && ModulesHelper_8.fn_2(var1, var3))) {
         if (this.fn_9(var2, this.field_4.getEntityInteractionRange())
            && this.field_4.canSee(var2)
            && !var2.isRemoved()
            && (!fn_3(var2) || !GuiManager.fn_6(FriendsModule.class).antiTriggerBot.get())) {
            if (!(var2 instanceof EndCrystalEntity)
               || !field_17.enabled()
               || field_17.field_9 != var2.getId()
               || !(this.field_4.age - field_17.field_10 < field_17.delayTicks.get())) {
               var1.interactionManager.attackEntity(this.field_4, var2);
               this.field_4.swingHand(Hand.MAIN_HAND);
               this.fn_21();
            }
         }
      }
   }

   private boolean fn_24() {
      return this.field_4.currentScreenHandler == this.field_4.playerScreenHandler && this.field_4.currentScreenHandler.getCursorStack().isEmpty();
   }

   private void fn_25(MinecraftClient var1, int var2, int var3) {
      if (this.fn_24() && var2 >= 0 && var2 < 36 && var2 != var3) {
         var1.interactionManager.clickSlot(this.field_4.currentScreenHandler.syncId, var2 < 9 ? 36 + var2 : var2, var3, SlotActionType.SWAP, this.field_4);
         this.fn_21();
      }
   }

   private static boolean fn_26(SwordAxeEnum var0, ItemStack var1) {
      return switch (var0) {
         case Sword -> var1.isIn(ItemTags.SWORDS);
         case Axe -> var1.isIn(ItemTags.AXES);
         case Blocks -> var1.getItem() instanceof BlockItem;
         case GoldenApple -> var1.isOf(Items.GOLDEN_APPLE) || var1.isOf(Items.ENCHANTED_GOLDEN_APPLE);
         case EnderPearl -> var1.isOf(Items.ENDER_PEARL);
         case WaterBucket -> var1.isOf(Items.WATER_BUCKET);
         case Bow -> var1.isOf(Items.BOW) || var1.isOf(Items.CROSSBOW);
         case Food -> var1.contains(DataComponentTypes.FOOD) && !fn_26(SwordAxeEnum.GoldenApple, var1);
         default -> false;
      };
   }

   private void fn_27(MinecraftClient var1) {
      if (this.fn_24()) {
         PlayerInventory var2 = this.field_4.getInventory();

         for (int var3 = 0; var3 < 9; var3++) {
            if (!ModulesHelper_34.fn_3(var3)) {
               SwordAxeEnum var4 = this.field_3.get(var3).get();
               if (var4 != SwordAxeEnum.None && !fn_26(var4, var2.getStack(var3))) {
                  for (int var5 = 35; var5 >= 0; var5--) {
                     if ((var5 >= 9 || !ModulesHelper_34.fn_3(var5) && !fn_26(this.field_3.get(var5).get(), var2.getStack(var5)))
                        && fn_26(var4, var2.getStack(var5))) {
                        this.fn_25(var1, var5, var3);
                        return;
                     }
                  }
               }
            }
         }
      }
   }

   private void fn_28(MinecraftClient var1) {
      if (!ModulesHelper_16.fn_9(var1) && !ActivateKeyGroup.fn_1()) {
         LivingEntity var2 = this.fn_14(var1);
         if (var2 != null) {
            BlockPos var3 = var2.getBlockPos();

            for (BlockPos var5 : List.of(
               var3.north(),
               var3.south(),
               var3.west(),
               var3.east(),
               var3.north().up(),
               var3.south().up(),
               var3.east().up(),
               var3.west().up(),
               var3.north().up(2),
               var3.up(2)
            )) {
               if (this.aboveHead.get() || var5.getY() != var3.getY() + 2) {
                  BlockHitResult var6 = ModulesHelper_32.fn_14(var1, var5, false);
                  if (var6 != null && var5.equals(ModulesHelper_32.fn_8(var1, var6))) {
                     if (var1.world.getBlockState(var5).getBlock() instanceof AbstractFireBlock) {
                        if (ModulesHelper_16.fn_2(var1, var5, var6)) {
                           this.fn_21();
                        }

                        return;
                     }

                     this.fn_22(var1, Items.OBSIDIAN, var6);
                     return;
                  }
               }
            }
         }
      }
   }

   @Override
   public void tick(MinecraftClient var1) {
      if (this.field_1 == AimAssistAutoAggroPearlEnum.AirplaceOptimizer) {
         if (!var1.options.useKey.isPressed() || this.field_4 != var1.player || !ActivateKeyGroup.fn_18(var1)) {
            this.field_22 = false;
         }

         this.field_4 = var1.player;
      } else if (this.field_1 == AimAssistAutoAggroPearlEnum.AutoWTap) {
         if (!ActivateKeyGroup.fn_18(var1) || var1.player != this.field_4) {
            this.field_21 = 0;
         }
      } else {
         this.field_13.finish(var1, false);
         if (var1.player != null && var1.world != null && var1.interactionManager != null && var1.player.isAlive() && !var1.player.isSpectator()) {
            if (this.field_4 != var1.player) {
               this.field_4 = var1.player;
               this.field_5 = -1;
               this.field_6 = this.field_7 = this.field_11 = 0;
               this.field_8 = this.field_9 = -1;
               this.field_12 = false;
            }

            boolean var2 = var1.currentScreen instanceof InventoryScreen;
            if (!ModulesHelper_34.fn_5(var1.currentScreen) || this.field_1 != AimAssistAutoAggroPearlEnum.AutoHotbar) {
               if (var1.currentScreen == null || var2 && this.field_1 == AimAssistAutoAggroPearlEnum.AutoHotbar) {
                  if (this.field_1 != AimAssistAutoAggroPearlEnum.CrystalOptimizer && this.field_4.age >= this.field_6) {
                     boolean var3 = var1.options.attackKey.isPressed();
                     boolean var4 = var1.options.useKey.isPressed();
                     LivingEntity var10 = (var1.crosshairTarget instanceof EntityHitResult var6 ? var6.getEntity() : null) instanceof LivingEntity var11
                           && this.fn_8(var11)
                        ? var11
                        : null;
                     if (!(var1.crosshairTarget instanceof BlockHitResult var8 && var8.getType() == Type.BLOCK)) {
                        Object var19 = null;
                     }

                     if (this.field_1 == AimAssistAutoAggroPearlEnum.AutoShield) {
                        boolean var16 = !var4
                           && this.field_4.getOffHandStack().isOf(Items.SHIELD)
                           && (!this.lowHealthOnly.get() || this.field_4.getHealth() <= this.health.get())
                           && !var3
                           && this.fn_14(var1) != null;
                        if (!var16) {
                           this.fn_2();
                        } else if (!this.field_4.isUsingItem()) {
                           this.field_12 = var1.interactionManager.interactItem(this.field_4, Hand.OFF_HAND).isAccepted();
                        }
                     } else if (!this.field_4.isUsingItem() && (!this.weaponsOnly.get() || fn_7(this.field_4.getMainHandStack()))) {
                        if (this.field_1 == AimAssistAutoAggroPearlEnum.AimAssist
                           || this.field_1 == AimAssistAutoAggroPearlEnum.AutoJumpReset
                           || field_15 != this.field_4.age
                           || field_16.get() != var1.world) {
                           switch (this.field_1) {
                              case AimAssist:
                              case AutoWTap:
                              case AirplaceOptimizer:
                              case CrystalOptimizer:
                              case AutoShield:
                              default:
                                 break;
                              case AutoAggroPearl:
                                 if (!var4
                                    || this.fn_15(var0 -> var0.isOf(Items.ENDER_PEARL)) < 0
                                    || this.field_4.getItemCooldownManager().isCoolingDown(Items.ENDER_PEARL.getDefaultStack())) {
                                    return;
                                 }

                                 for (EnderPearlEntity var17 : var1.world
                                    .getEntitiesByClass(
                                       EnderPearlEntity.class,
                                       this.field_4.getBoundingBox().expand(this.range_2.get()),
                                       var1x -> var1x.getOwner() != this.field_4 && var1x.getId() != this.field_8
                                    )) {
                                    if (!fn_3(var17.getOwner())
                                       && (!this.visibleCheck.get() || this.field_4.canSee(var17))
                                       && !(ModulesHelper_32.fn_5(var1, var17.getEntityPos().add(var17.getVelocity().multiply(5.0))) > 8.0)) {
                                       this.field_8 = var17.getId();
                                       this.fn_22(var1, Items.ENDER_PEARL, null);
                                       return;
                                    }
                                 }
                                 break;
                              case AutoClicker:
                                 if (this.requireMouseDown.get() && !var3 || var10 == null) {
                                    return;
                                 }

                                 double var14 = 20.0 / this.cPS.get() + this.field_14;
                                 this.fn_23(var1, var10);
                                 this.fn_20((int)var14);
                                 this.field_14 = var14 - (int)var14;
                                 break;
                              case AutoHotbar:
                                 this.fn_27(var1);
                                 break;
                              case AutoJumpReset:
                                 if (this.field_4.hurtTime > this.field_7
                                    && this.field_4.isOnGround()
                                    && (!this.onlyWhenTargeting.get() || var10 != null)
                                    && this.field_4.getRandom().nextInt(100) < this.chance.get()) {
                                    this.field_4.jump();
                                 }

                                 this.field_7 = this.field_4.hurtTime;
                                 break;
                              case AutoShieldDisabler:
                                 if (!var3 || var10 == null || !var10.isBlocking()) {
                                    return;
                                 }

                                 int var13 = this.field_4.getInventory().getSelectedSlot();
                                 if (this.fn_16(this.fn_15(var0 -> var0.isIn(ItemTags.AXES)))) {
                                    this.fn_23(var1, var10);
                                    if (this.swapBack.get()) {
                                       this.fn_16(var13);
                                    }
                                 }
                                 break;
                              case AutoTrap:
                                 if (var4 && this.fn_15(var0 -> var0.isOf(Items.OBSIDIAN)) >= 0) {
                                    this.fn_28(var1);
                                 }
                                 break;
                              case AutoXP:
                                 if (!FastXPModule.fn_1()
                                    && var4
                                    && (!this.aimDownXp.get() || this.field_4.getPitch() > 55.0F)
                                    && this.field_4.getMainHandStack().isOf(Items.EXPERIENCE_BOTTLE)
                                    && this.field_4.getRandom().nextInt(100) < this.throwChance.get()) {
                                    this.fn_22(var1, Items.EXPERIENCE_BOTTLE, null);
                                 }
                                 break;
                              case Criticals:
                                 if (var10 == null || !var3 || this.field_4.isTouchingWater() || this.field_4.isClimbing() || this.field_4.hasVehicle()) {
                                    return;
                                 }

                                 if (this.field_4.isOnGround() && this.field_4.getAttackCooldownProgress(0.0F) >= 0.88F) {
                                    this.field_4.jump();
                                    this.field_11 = this.field_4.age + 14;
                                 } else if (this.field_11 > this.field_4.age
                                    && this.field_4.fallDistance > 0.0
                                    && this.field_4.getAttackCooldownProgress(0.0F) > 0.9F) {
                                    this.field_4.setSprinting(false);
                                    this.fn_23(var1, var10);
                                    this.field_11 = 0;
                                 }
                                 break;
                              case TriggerBot:
                                 if (var10 != null
                                    && (!this.requireMouseDown.get() || var3)
                                    && this.field_4.getAttackCooldownProgress(0.5F) + 1.0E-4 >= this.minCooldown.get() / 100.0) {
                                    this.fn_23(var1, var10);
                                    if (this.tPSSync.get()) {
                                       double var12 = Math.clamp(var1.world.getTickManager().getTickRate(), 1.0F, 20.0F);
                                       this.field_6 = Math.max(this.field_6, this.field_4.age + (int)Math.ceil(this.delayTicks.get() * 20.0 / var12));
                                    }
                                 }
                                 break;
                              case AutoSword:
                                 if (var10 != null && (!this.requireMouseDown.get() || var3)) {
                                    this.fn_16(this.fn_15(var0 -> var0.isIn(ItemTags.SWORDS)));
                                 }
                           }
                        }
                     }
                  }
               } else {
                  this.fn_2();
               }
            }
         } else {
            this.fn_2();
            this.field_4 = null;
         }
      }
   }
}
