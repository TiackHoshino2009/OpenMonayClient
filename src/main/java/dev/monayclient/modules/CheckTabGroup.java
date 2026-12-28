package dev.monayclient.modules;

import dev.monayclient.event.Events;
import dev.monayclient.mixin.MinecraftClientAccessor;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.module.ModuleManager;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.lang.ref.WeakReference;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.block.AbstractPressurePlateBlock;
import net.minecraft.block.AbstractRailBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ButtonBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.entity.vehicle.AbstractMinecartEntity;
import net.minecraft.entity.vehicle.TntMinecartEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;

public final class CheckTabGroup extends Module {
   private static final EnumMap<AntiBotPreCheckEnum, CheckTabGroup> field_1 = new EnumMap<>(AntiBotPreCheckEnum.class);
   private final AntiBotPreCheckEnum field_2;
   private final Map<String, Setting<?>> field_3 = new LinkedHashMap<>();
   private final ModulesHelper_38 field_4 = new ModulesHelper_38();
   private ClientPlayerEntity field_5;
   private ClientWorld field_6;
   private int field_7;
   private int field_8;
   private int field_9;
   private int field_10;
   private int field_11;
   private int field_12 = -1;
   private boolean field_13;
   private BlockPos field_14;
   private float field_15;
   private float field_16;
   private double field_17 = 1.0;
   private static final Map<TntMinecartEntity, Boolean> field_18 = new WeakHashMap<>();
   private static BlockPos field_19;
   private static int field_20;
   private static WeakReference<ClientWorld> field_21 = new WeakReference<>(null);
   private static ItemHitDestRecord field_22;

   private CheckTabGroup(AntiBotPreCheckEnum var1) {
      super(var1.name(), ModuleCategory.COMBAT);
      this.field_2 = var1;
      field_1.put(var1, this);
      switch (var1) {
         case AntiBot:
            this.fn_1(Settings.bool("CheckTab", true), Settings.bool("CheckUUID", true), Settings.number("SpawnGrace", 0.0, 120.0, 30.0, 1.0));
            break;
         case PreCheck:
            this.fn_1(
               Settings.bool("RequireTotem", true),
               Settings.bool("MinHealthCheck", true),
               Settings.number("Health", 1.0, 20.0, 12.0, 1.0),
               Settings.bool("CheckCrystal", true)
            );
            break;
         case FakeJitter:
            this.fn_1(
               Settings.number("JitterStrength", 0.1, 5.0, 1.3, 0.1),
               Settings.number("Decay", 0.1, 0.95, 0.62, 0.05),
               Settings.bool("OnCrystal", true),
               Settings.bool("OnAnchor", true),
               Settings.bool("OnAny", false)
            );
            break;
         case AimOptimizer:
            this.fn_3(5.0, 20.0);
            this.fn_1(Settings.number("TrackingSpeed", 10.0, 100.0, 55.0, 5.0), Settings.bool("OnlyMoving", false), Settings.bool("Weapons only", true));
            break;
         case BreachSwap:
            this.fn_1(Settings.bool("ArmorOnly", true), Settings.number("SwitchDelay", 1.0, 10.0, 2.0, 1.0));
            break;
         case AutoMace:
            this.fn_3(3.0, 60.0);
            this.fn_1(Settings.number("MinFall", 1.5, 10.0, 1.5, 0.25), Settings.bool("Require mouse down", true), Settings.bool("Swap back", true));
            break;
         case FastCart:
            this.fn_4(2);
            this.fn_1(Settings.bool("UseTNTCart", false));
            break;
         case PlateWeb:
            this.fn_4(2);
            this.fn_1(Settings.bool("AlsoButtons", false));
            break;
         case AutoWeb:
            this.fn_2();
            this.fn_3(4.0, 80.0);
            this.fn_4(5);
            this.fn_1(Settings.number("Prediction", 0.0, 4.0, 1.0, 1.0), Settings.bool("FallingOnly", false));
            break;
         case CartProtection:
            this.fn_4(3);
            this.fn_1(Settings.number("Range", 2.0, 6.0, 4.0, 0.25), Settings.number("CoverSlot", 0.0, 9.0, 0.0, 1.0), Settings.bool("PrimedOnly", true));
            break;
         case KeyGrapple:
            this.fn_2();
            this.fn_3(24.0, 90.0);
            this.fn_4(2);
            this.fn_1(Settings.number("Prediction", 0.0, 16.0, 5.0, 1.0));
            break;
         case KeyWindcharge:
            this.fn_2();
            this.fn_4(2);
            this.fn_1(Settings.bool("AimDown", true), Settings.bool("AutoJump", true), Settings.bool("GroundOnly", true));
            break;
         case PearlCatch:
            this.fn_2();
            this.fn_4(3);
            this.fn_1(Settings.bool("AutoAim", true));
            break;
         case PotAssist:
            this.fn_2();
            this.fn_4(5);
            this.fn_1(Settings.bool("GroundOnly", true), Settings.bool("SkipActive", true), Settings.bool("AimDown", true));
            break;
         case XbowCart:
            this.fn_2();
            this.fn_4(2);
            this.fn_1(Settings.bool("RequireTotem", true), Settings.bool("BuildRail", true));
            break;
         case ClickCrystal:
            this.fn_1(Settings.number("Delay (ticks)", 1.0, 4.0, 1.0, 1.0), Settings.bool("ObsidianOnly", true), Settings.bool("ToCrystal", true));
            break;
         case KnockbackDisplacement:
            this.fn_2();
            this.fn_3(3.0, 45.0);
            this.fn_1(Settings.number("FlickDegrees", -75.0, 75.0, 30.0, 5.0), Settings.bool("GroundOnly", true), Settings.bool("KnockbackOnly", false));
      }
   }

   private void fn_1(Setting<?>... var1) {
      for (Setting var5 : var1) {
         if (this.field_3.put(var5.name(), var5) != null) {
            throw new IllegalArgumentException(var5.name());
         }
      }
   }

   private void fn_2() {
      this.fn_1(Settings.number("ActivateKey", -1.0, 348.0, -1.0, 1.0));
   }

   private void fn_3(double var1, double var3) {
      this.fn_1(
         Settings.bool("Players only", true),
         Settings.number("Range", 1.0, this.field_2 == AntiBotPreCheckEnum.KeyGrapple ? 48.0 : 6.0, var1, 0.25),
         Settings.number("FOV", 2.0, 180.0, var3, 1.0)
      );
   }

   private void fn_4(int var1) {
      this.fn_1(Settings.number("Delay (ticks)", 1.0, 16.0, var1, 1.0), Settings.bool("Swap back", true));
   }

   private double fn_5(String var1) {
      return ((Number)this.field_3.get(var1).get()).doubleValue();
   }

   private int fn_6(String var1) {
      return (int)this.fn_5(var1);
   }

   private boolean fn_7(String var1) {
      return this.field_3.containsKey(var1) && Boolean.TRUE.equals(this.field_3.get(var1).get());
   }

   @Override
   public List<Setting<?>> settings() {
      return List.copyOf(this.field_3.values());
   }

   public static void registerModules(ModuleManager var0) {
      for (AntiBotPreCheckEnum var4 : AntiBotPreCheckEnum.values()) {
         var0.register(new CheckTabGroup(var4));
      }

      Events.CAMERA_ROTATION
         .register(
            var0x -> {
               CheckTabGroup var1 = field_1.get(AntiBotPreCheckEnum.FakeJitter);
               if (var1.enabled()
                  && var1.field_5 != null
                  && var1.field_5 == MinecraftClient.getInstance().player
                  && (var1.field_15 != 0.0F || var1.field_16 != 0.0F)) {
                  var0x.setRotation(var0x.yaw() + var1.field_15, var0x.pitch() + var1.field_16);
               }
            }
         );
   }

   private static boolean fn_8(AntiBotPreCheckEnum var0) {
      return field_1.containsKey(var0) && field_1.get(var0).enabled();
   }

   static boolean fn_9(LivingEntity var0) {
      if (fn_8(AntiBotPreCheckEnum.AntiBot) && var0 instanceof PlayerEntity var1) {
         CheckTabGroup var2 = field_1.get(AntiBotPreCheckEnum.AntiBot);
         ClientPlayNetworkHandler var3 = MinecraftClient.getInstance().getNetworkHandler();
         if (var2.fn_7("CheckUUID") && var1.getUuid().equals(new UUID(0L, 0L))) {
            return true;
         } else if (var2.fn_7("CheckTab") && var3 != null && var1.age >= var2.fn_6("SpawnGrace")) {
            PlayerListEntry var4 = var3.getPlayerListEntry(var1.getUuid());
            return var4 == null || !var3.getListedPlayerListEntries().contains(var4);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   static boolean fn_10(MinecraftClient var0, boolean var1) {
      if (!fn_8(AntiBotPreCheckEnum.PreCheck)) {
         return true;
      }

      CheckTabGroup var2 = field_1.get(AntiBotPreCheckEnum.PreCheck);
      ClientPlayerEntity var3 = var0.player;
      return var3 != null
         && (!var2.fn_7("RequireTotem") || var3.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING))
         && (!var2.fn_7("MinHealthCheck") || var3.getHealth() >= var2.fn_5("Health"))
         && (!var1 || !var2.fn_7("CheckCrystal") || var3.getInventory().count(Items.END_CRYSTAL) > 0);
   }

   static boolean fn_11() {
      return fn_8(AntiBotPreCheckEnum.ClickCrystal);
   }

   public static double fn_12() {
      CheckTabGroup var0 = field_1.get(AntiBotPreCheckEnum.AimOptimizer);
      MinecraftClient var1 = MinecraftClient.getInstance();
      return var0 != null && var0.enabled() && var0.field_5 == var1.player && var0.field_6 == var1.world && var1.currentScreen == null ? var0.field_17 : 1.0;
   }

   private LivingEntity fn_13(MinecraftClient var1) {
      return ModulesHelper_32.fn_6(var1, this.fn_5("Range"), this.fn_7("Players only"), this.fn_5("FOV"), DistanceHealthEnum.Crosshair, false);
   }

   private void fn_14(MinecraftClient var1) {
      double var2 = 1.0;
      if ((!this.fn_7("Weapons only") || ModulesHelper_32.fn_1(this.field_5.getMainHandStack()))
         && (!this.fn_7("OnlyMoving") || this.field_5.getVelocity().horizontalLengthSquared() > 0.001)
         && !(var1.crosshairTarget instanceof EntityHitResult)) {
         LivingEntity var4 = this.fn_13(var1);
         if (var4 != null) {
            Vec3d var5 = this.field_5.getRotationVec(1.0F).multiply(this.fn_5("Range"));
            if (var4.getBoundingBox().raycast(this.field_5.getEyePos(), this.field_5.getEyePos().add(var5)).isEmpty()) {
               double var6 = Math.min(1.0, ModulesHelper_32.fn_5(var1, var4.getBoundingBox().getCenter()) * 2.0 / this.fn_5("FOV"));
               var2 = this.fn_5("TrackingSpeed") * 0.01 + (1.0 - this.fn_5("TrackingSpeed") * 0.01) * var6 * var6;
            }
         }
      }

      this.field_17 = var2 == 1.0 ? 1.0 : this.field_17 + 0.45 * (var2 - this.field_17);
   }

   static void fn_15(Entity var0) {
      fn_16(var0 instanceof EndCrystalEntity, false);
   }

   private static void fn_16(boolean var0, boolean var1) {
      if (fn_8(AntiBotPreCheckEnum.FakeJitter)) {
         CheckTabGroup var2 = field_1.get(AntiBotPreCheckEnum.FakeJitter);
         if (var2.fn_7("OnAny") || var1 && var2.fn_7("OnAnchor") || var0 && var2.fn_7("OnCrystal")) {
            ThreadLocalRandom var3 = ThreadLocalRandom.current();
            double var4 = var2.fn_5("JitterStrength");
            var2.field_15 = (float)var3.nextDouble(-var4, var4);
            var2.field_16 = (float)var3.nextDouble(-var4, var4);
         }
      }
   }

   static void fn_17(MinecraftClient var0, LivingEntity var1) {
      ClientPlayerEntity var2 = var0.player;
      if (fn_8(AntiBotPreCheckEnum.BreachSwap) && var2.getMainHandStack().isIn(ItemTags.SWORDS) && fn_20(var0) && !RangeGroup.fn_17(var0)) {
         CheckTabGroup var3 = field_1.get(AntiBotPreCheckEnum.BreachSwap);
         if (!var3.fn_7("ArmorOnly") || var1.getArmor() != 0) {
            int var4 = ModulesHelper_32.fn_15(
               var0,
               var0x -> var0x.isOf(Items.MACE) && var0x.getEnchantments().getEnchantments().stream().anyMatch(var0xx -> var0xx.matchesKey(Enchantments.BREACH))
            );
            if (var4 >= 0) {
               var3.fn_22(var0);
               var3.field_4.select(var0, var4, true);
               var3.field_11 = var2.age + var3.fn_6("SwitchDelay");
               RangeGroup.fn_18(var0);
            }
         }
      }
   }

   static void fn_18(ClientPlayerEntity var0, Hand var1, BlockHitResult var2, boolean var3) {
      field_22 = null;
      MinecraftClient var4 = MinecraftClient.getInstance();
      if (var4.player == var0
         && var4.world != null
         && var2 != null
         && (
            fn_8(AntiBotPreCheckEnum.FakeJitter)
               || fn_8(AntiBotPreCheckEnum.CartProtection)
               || fn_8(AntiBotPreCheckEnum.PlateWeb)
               || fn_8(AntiBotPreCheckEnum.FastCart)
               || fn_8(AntiBotPreCheckEnum.ClickCrystal)
         )) {
         field_22 = new ItemHitDestRecord(
            var0.getStackInHand(var1).getItem(),
            var2.getBlockPos().toImmutable(),
            ModulesHelper_32.fn_8(var4, var2).toImmutable(),
            var3,
            var4.world.getBlockState(var2.getBlockPos()).isOf(Blocks.RESPAWN_ANCHOR)
         );
      }
   }

   static void fn_19(MinecraftClient var0, boolean var1) {
      ItemHitDestRecord var2 = field_22;
      field_22 = null;
      if (var1 && var2 != null && var0.player != null && var0.world != null) {
         fn_16(var2.item() == Items.END_CRYSTAL, var2.anchor() || var2.item() == Items.RESPAWN_ANCHOR);
         if (var2.item() == Items.TNT_MINECART && fn_8(AntiBotPreCheckEnum.CartProtection)) {
            field_19 = var2.hit();
            field_20 = var0.player.age;
            field_21 = new WeakReference<>(var0.world);
         }

         if (!var2.auto() && var2.item() instanceof BlockItem var3 && var0.world.getBlockState(var2.dest()).isOf(var3.getBlock())) {
            Block var6 = var3.getBlock();
            if (var6 instanceof AbstractRailBlock && fn_8(AntiBotPreCheckEnum.FastCart)) {
               field_1.get(AntiBotPreCheckEnum.FastCart).fn_23(var0, var2.dest());
            } else if (fn_8(AntiBotPreCheckEnum.PlateWeb)
               && (
                  var6 instanceof AbstractPressurePlateBlock
                     || field_1.get(AntiBotPreCheckEnum.PlateWeb).fn_7("AlsoButtons") && (var6 instanceof ButtonBlock || var6 == Blocks.LEVER)
               )) {
               field_1.get(AntiBotPreCheckEnum.PlateWeb).fn_23(var0, var2.dest());
            }

            if (fn_8(AntiBotPreCheckEnum.ClickCrystal) && var6 != Blocks.RESPAWN_ANCHOR && var6 != Blocks.GLOWSTONE) {
               CheckTabGroup var5 = field_1.get(AntiBotPreCheckEnum.ClickCrystal);
               if (var5.fn_7("ObsidianOnly") && var6 != Blocks.OBSIDIAN) {
                  return;
               }

               var5.fn_22(var0);
               var5.field_10 = var0.player.getInventory().getSelectedSlot();
               var5.field_14 = var2.dest();
               var5.field_7 = var0.player.age + 1;
               var5.field_9 = var0.player.age + 10;
               var5.field_8 = 1;
            }
         }
      }
   }

   private static boolean fn_20(MinecraftClient var0) {
      return ActivateKeyGroup.fn_18(var0)
         && !var0.player.isUsingItem()
         && !var0.interactionManager.isBreakingBlock()
         && !var0.player.isSpectator()
         && !ActivateKeyGroup.fn_1()
         && !ModulesHelper_18.fn_2()
         && !ModulesHelper_34.fn_6()
         && !AutoBuildModule.fn_4()
         && !AutoBaseMineModule.fn_4()
         && !ModulesHelper_15.fn_2();
   }

   private void fn_21() {
      this.field_8 = this.field_7 = this.field_9 = this.field_11 = 0;
      this.field_12 = -1;
      this.field_14 = null;
      this.field_17 = 1.0;
      this.field_15 = this.field_16 = 0.0F;
      this.field_13 = false;
   }

   private void fn_22(MinecraftClient var1) {
      if (var1.player != this.field_5 || var1.world != this.field_6) {
         this.fn_21();
         this.field_4.discard();
         this.field_5 = var1.player;
         this.field_6 = var1.world;
      }
   }

   @Override
   protected void onDisable() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.currentScreen == null) {
         this.field_4.finish(var1, true);
      } else {
         this.field_4.discard();
      }

      this.fn_21();
      this.field_5 = null;
      this.field_6 = null;
   }

   private void fn_23(MinecraftClient var1, BlockPos var2) {
      this.fn_22(var1);
      this.field_14 = var2;
      this.field_10 = this.field_5.getInventory().getSelectedSlot();
      this.field_8 = 1;
      this.field_9 = this.field_5.age + this.fn_6("Delay (ticks)") + 16;
      this.field_7 = this.field_5.age + this.fn_6("Delay (ticks)");
   }

   private boolean fn_24(MinecraftClient var1, int var2, BlockHitResult var3) {
      if (var2 >= 0 && !RangeGroup.fn_17(var1) && !ModulesHelper_16.fn_9(var1) && (var3 == null || ModulesHelper_32.fn_13(var1, var3, var3.getBlockPos()))) {
         ItemStack var4 = this.field_5.getInventory().getStack(var2);
         if (!var4.isEmpty() && !this.field_5.getItemCooldownManager().isCoolingDown(var4)) {
            this.field_4.select(var1, var2, this.fn_7("Swap back"));
            ActionResult var5 = var3 == null
               ? var1.interactionManager.interactItem(this.field_5, Hand.MAIN_HAND)
               : ModulesHelper_16.fn_1(var1, Hand.MAIN_HAND, var3);
            RangeGroup.fn_18(var1);
            if (var5.isAccepted()) {
               this.field_5.swingHand(Hand.MAIN_HAND);
            }

            this.field_7 = this.field_5.age + this.fn_6("Delay (ticks)");
            this.field_11 = this.field_5.age + 1;
            return var5.isAccepted();
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private void fn_25() {
      this.field_8 = 0;
      this.field_12 = -1;
      this.field_14 = null;
      this.field_9 = 0;
   }

   private void fn_26(MinecraftClient var1) {
      Block var2 = this.field_6.getBlockState(this.field_14).getBlock();
      if (this.field_2 == AntiBotPreCheckEnum.ClickCrystal) {
         if (var2 != Blocks.AIR) {
            MinecraftClientAccessor var3 = (MinecraftClientAccessor)var1;
            if (var3.getItemUseCooldown() > this.fn_6("Delay (ticks)")) {
               var3.setItemUseCooldown(this.fn_6("Delay (ticks)"));
            }

            if (var2 == Blocks.OBSIDIAN
               && this.fn_7("ToCrystal")
               && this.field_5.getMainHandStack().isOf(Items.OBSIDIAN)
               && ModulesHelper_27.fn_2(var1, this.field_14)
               && fn_10(var1, true)) {
               int var4 = ModulesHelper_32.fn_16(var1, Items.END_CRYSTAL);
               if (var4 >= 0) {
                  ModulesHelper_32.fn_17(var1, var4);
                  RangeGroup.fn_18(var1);
               }
            }
         }
      } else if (this.field_2 == AntiBotPreCheckEnum.FastCart) {
         if (var2 instanceof AbstractRailBlock && this.field_6.getEntitiesByClass(AbstractMinecartEntity.class, new Box(this.field_14), var0 -> true).isEmpty()
            )
          {
            BlockHitResult var5 = ModulesHelper_32.fn_12(var1, this.field_14);
            if (var5 != null) {
               this.fn_24(var1, ModulesHelper_32.fn_16(var1, this.fn_7("UseTNTCart") ? Items.TNT_MINECART : Items.MINECART), var5);
            }
         }
      } else if (var2 instanceof AbstractPressurePlateBlock || this.fn_7("AlsoButtons") && (var2 instanceof ButtonBlock || var2 == Blocks.LEVER)) {
         BlockHitResult var6 = ModulesHelper_32.fn_12(var1, this.field_14);
         if (var6 != null && var6.getSide() == Direction.UP && var2 instanceof AbstractPressurePlateBlock && this.field_6.isAir(this.field_14.up())) {
            this.fn_24(var1, ModulesHelper_32.fn_16(var1, Items.COBWEB), var6);
         } else {
            var6 = ModulesHelper_32.fn_14(var1, this.field_14.up(), true);
            if (var6 != null) {
               this.fn_24(var1, ModulesHelper_32.fn_16(var1, Items.COBWEB), var6);
            }
         }
      }

      this.fn_25();
   }

   private void fn_27(MinecraftClient var1) {
      LivingEntity var2 = this.fn_13(var1);
      if (var2 != null && (!this.fn_7("FallingOnly") || !var2.isOnGround() && !(var2.getVelocity().y >= 0.0))) {
         int var3 = ModulesHelper_32.fn_16(var1, Items.COBWEB);
         if (var3 >= 0) {
            Vec3d var4 = var2.getEntityPos().add(var2.getVelocity().multiply(this.fn_5("Prediction")));

            for (BlockPos var6 : List.of(BlockPos.ofFloored(var4), var2.getBlockPos())) {
               if (this.field_6.isAir(var6)
                  && !this.field_5.getBoundingBox().intersects(new Box(var6))
                  && this.field_6
                     .getEntitiesByClass(
                        PlayerEntity.class, new Box(var6), var2x -> var2x != var2 && (RangeGroup.fn_3(var2x) || this.field_5.isTeammate(var2x))
                     )
                     .isEmpty()) {
                  BlockHitResult var7 = ModulesHelper_32.fn_14(var1, var6, true);
                  if (var7 != null) {
                     this.fn_24(var1, var3, var7);
                     return;
                  }
               }
            }
         }
      }
   }

   private void fn_28(MinecraftClient var1) {
      List<TntMinecartEntity> var2 = this.field_6
         .getEntitiesByClass(
            TntMinecartEntity.class, this.field_5.getBoundingBox().expand(this.fn_5("Range")), var1x -> var1x.isAlive() && this.field_5.canSee(var1x)
         );
      if (!var2.isEmpty()) {
         var2.sort(Comparator.comparingDouble(this.field_5::squaredDistanceTo));

         for (TntMinecartEntity var4 : var2) {
            if (field_21.get() == this.field_6
               && field_19 != null
               && this.field_5.age - field_20 <= 12
               && this.field_5.age >= field_20
               && var4.squaredDistanceTo(Vec3d.ofCenter(field_19)) < 1.3) {
               field_18.put(var4, true);
               field_19 = null;
            }

            if (!field_18.containsKey(var4) && (!this.fn_7("PrimedOnly") || var4.isPrimed()) && !(var4.distanceTo(this.field_5) > this.fn_5("Range"))) {
               int var5 = this.fn_6("CoverSlot") - 1;
               if (var5 < 0) {
                  var5 = ModulesHelper_32.fn_16(var1, Items.OBSIDIAN);
               }

               if (var5 >= 0 && this.field_5.getInventory().getStack(var5).getItem() instanceof BlockItem var6) {
                  BlockState var14 = var6.getBlock().getDefaultState();
                  if (var14.isFullCube(this.field_6, this.field_5.getBlockPos()) && ModulesHelper_13.fn_4(var14)) {
                     Vec3d var8 = var4.getEntityPos().subtract(this.field_5.getEntityPos()).normalize();
                     Vec3d var9 = this.field_5.getEntityPos().add(0.0, 0.7, 0.0);

                     for (double var10 = 0.65; var10 < this.field_5.distanceTo(var4) - 0.3; var10 += 0.35) {
                        BlockPos var12 = BlockPos.ofFloored(var9.add(var8.multiply(var10)));
                        if (this.field_6.isAir(var12) && !var12.equals(var4.getBlockPos())) {
                           BlockHitResult var13 = ModulesHelper_32.fn_14(var1, var12, false);
                           if (var13 != null) {
                              this.fn_24(var1, var5, var13);
                              return;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void fn_29(MinecraftClient var1) {
      if (!(this.field_5.fallDistance <= this.fn_5("MinFall"))
         && !this.field_5.isOnGround()
         && !this.field_5.isGliding()
         && !(this.field_5.getVelocity().y >= 0.0)
         && (!this.fn_7("Require mouse down") || var1.options.attackKey.isPressed())
         && !ActivateKeyGroup.fn_15(AntiActionHitSelectEnum.SwapHit)) {
         LivingEntity var2 = this.fn_13(var1);
         int var3 = ModulesHelper_32.fn_16(var1, Items.MACE);
         if (var3 >= 0 && var2 != null && ModulesHelper_32.fn_3(var1, var2, this.fn_5("Range")) && !ModulesHelper_8.fn_2(var1, var2)) {
            Vec3d var4 = var2.getBoundingBox().getCenter();
            ModulesHelper_13.fn_2(var1, var4, 18.0F);
            if (var1.crosshairTarget instanceof EntityHitResult var5 && var5.getEntity() == var2) {
               if (var3 != this.field_5.getInventory().getSelectedSlot()) {
                  this.field_4.select(var1, var3, this.fn_7("Swap back"));
                  this.field_11 = this.field_5.age + 5;
                  RangeGroup.fn_18(var1);
               } else if (!(this.field_5.getAttackCooldownProgress(0.5F) < 0.9F) || !(this.field_5.fallDistance < 2.5)) {
                  var1.interactionManager.attackEntity(this.field_5, var2);
                  this.field_5.swingHand(Hand.MAIN_HAND);
                  RangeGroup.fn_18(var1);
                  this.field_7 = this.field_5.age + 10;
                  this.field_11 = this.field_5.age + 1;
               }
            }
         }
      }
   }

   private boolean fn_30(ItemStack var1) {
      if (!var1.isOf(Items.SPLASH_POTION)) {
         return false;
      }

      PotionContentsComponent var2 = (PotionContentsComponent)var1.get(DataComponentTypes.POTION_CONTENTS);
      if (var2 == null) {
         return false;
      }

      boolean var3 = false;

      for (StatusEffectInstance var5 : var2.getEffects()) {
         if (!((StatusEffect)var5.getEffectType().value()).isBeneficial() || ((StatusEffect)var5.getEffectType().value()).isInstant()) {
            return false;
         }

         StatusEffectInstance var6 = this.field_5.getStatusEffect(var5.getEffectType());
         if (!this.fn_7("SkipActive") || var6 == null || var6.getDuration() < 80 || var6.getAmplifier() < var5.getAmplifier()) {
            var3 = true;
         }
      }

      return var3;
   }

   private static boolean fn_31(ItemStack var0) {
      return var0.isOf(Items.CROSSBOW) && CrossbowItem.isCharged(var0);
   }

   private void fn_32(MinecraftClient var1) {
      int var2 = ModulesHelper_32.fn_15(var1, CheckTabGroup::fn_31);
      if (var2 < 0 || this.fn_7("RequireTotem") && !this.field_5.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING) || !fn_10(var1, false)) {
         this.fn_25();
      } else if (this.field_8 == 1) {
         BlockHitResult var5 = ModulesHelper_32.fn_7(var1);
         if (var5 != null && ModulesHelper_32.fn_16(var1, Items.TNT_MINECART) >= 0) {
            this.field_14 = var5.getBlockPos();
            if (!(this.field_6.getBlockState(this.field_14).getBlock() instanceof AbstractRailBlock)) {
               this.field_14 = ModulesHelper_32.fn_8(var1, var5);
               if (!this.fn_7("BuildRail")
                  || !this.field_6.isAir(this.field_14)
                  || var5.getSide() != Direction.UP
                  || !this.fn_24(var1, ModulesHelper_32.fn_16(var1, Items.RAIL), var5)) {
                  this.fn_25();
                  return;
               }
            }

            this.field_8 = 2;
         } else {
            this.fn_25();
         }
      } else if (ModulesHelper_32.fn_11(var1, this.field_14) && this.field_6.getBlockState(this.field_14).getBlock() instanceof AbstractRailBlock) {
         List var3 = this.field_6.getEntitiesByClass(TntMinecartEntity.class, new Box(this.field_14).expand(0.15), Entity::isAlive);
         if (this.field_8 == 2) {
            BlockHitResult var6 = ModulesHelper_32.fn_12(var1, this.field_14);
            if (var6 != null && var3.isEmpty() && this.fn_24(var1, ModulesHelper_32.fn_16(var1, Items.TNT_MINECART), var6)) {
               this.field_8 = 3;
            } else {
               this.fn_25();
            }
         } else if (var3.size() == 1 && this.field_5.canSee((Entity)var3.getFirst())) {
            Vec3d var4 = ((TntMinecartEntity)var3.getFirst()).getBoundingBox().getCenter();
            if (ModulesHelper_13.fn_2(var1, var4, 22.0F)) {
               this.fn_24(var1, var2, null);
               this.fn_25();
            }
         }
      } else {
         this.fn_25();
      }
   }

   private void fn_33(MinecraftClient var1) {
      LivingEntity var2 = this.field_8 == 1 ? this.fn_13(var1) : (this.field_6.getEntityById(this.field_12) instanceof LivingEntity var3 ? var3 : null);
      ItemStack var5 = this.field_5.getMainHandStack();
      if (var2 != null
         && ModulesHelper_32.fn_1(var5)
         && ModulesHelper_32.fn_4(var1, var2, this.fn_7("Players only"))
         && ModulesHelper_32.fn_3(var1, var2, this.fn_5("Range"))
         && (!this.fn_7("GroundOnly") || this.field_5.isOnGround())
         && (!this.fn_7("KnockbackOnly") || !var5.getEnchantments().getEnchantments().stream().noneMatch(var0 -> var0.matchesKey(Enchantments.KNOCKBACK)))) {
         if (this.field_8 == 1) {
            Vec3d var6 = var2.getBoundingBox().getCenter().subtract(this.field_5.getEyePos());
            this.field_12 = var2.getId();
            this.field_15 = (float)(Math.toDegrees(Math.atan2(-var6.x, var6.z)) + this.fn_5("FlickDegrees"));
            this.field_8 = 2;
         }

         if (Math.abs(MathHelper.wrapDegrees(this.field_15 - this.field_5.getYaw())) > 0.4) {
            this.field_5.setYaw(ModulesHelper_13.fn_1(this.field_5.getYaw(), this.field_15, 17.0F));
         } else if (!(this.field_5.getAttackCooldownProgress(0.5F) < 0.95) && !ModulesHelper_8.fn_2(var1, var2)) {
            var1.interactionManager.attackEntity(this.field_5, var2);
            this.field_5.swingHand(Hand.MAIN_HAND);
            RangeGroup.fn_18(var1);
            this.fn_25();
         }
      } else {
         this.fn_25();
      }
   }

   private void fn_34(MinecraftClient var1) {
      if (this.field_2 == AntiBotPreCheckEnum.KnockbackDisplacement) {
         this.fn_33(var1);
      } else if (this.field_2 == AntiBotPreCheckEnum.XbowCart) {
         this.fn_32(var1);
      } else {
         if (this.field_2 == AntiBotPreCheckEnum.KeyGrapple) {
            LivingEntity var2 = this.field_8 == 1 ? this.fn_13(var1) : (this.field_6.getEntityById(this.field_12) instanceof LivingEntity var3 ? var3 : null);
            int var9 = ModulesHelper_32.fn_16(var1, Items.ENDER_PEARL);
            if (var2 == null
               || var9 < 0
               || !ModulesHelper_32.fn_4(var1, var2, this.fn_7("Players only"))
               || !this.field_5.canSee(var2)
               || this.field_5.distanceTo(var2) > this.fn_5("Range")) {
               this.fn_25();
               return;
            }

            this.field_12 = var2.getId();
            this.field_8 = 2;
            Vec3d var11 = var2.getEntityPos().add(var2.getVelocity().multiply(Math.min(this.field_5.distanceTo(var2) / 1.5, this.fn_5("Prediction"))));
            double var5 = this.field_5.getEyePos().distanceTo(var11);
            if (!ModulesHelper_13.fn_2(var1, var11.add(0.0, 0.0069 * var5 * var5, 0.0), 13.0F)) {
               return;
            }

            this.fn_24(var1, var9, null);
         } else if (this.field_2 == AntiBotPreCheckEnum.PearlCatch) {
            if (this.field_8 == 1) {
               if (ModulesHelper_32.fn_16(var1, Items.WIND_CHARGE) >= 0 && this.fn_24(var1, ModulesHelper_32.fn_16(var1, Items.ENDER_PEARL), null)) {
                  this.field_8 = 2;
                  return;
               }
            } else {
               List<EnderPearlEntity> var7 = this.field_6
                  .getEntitiesByClass(
                     EnderPearlEntity.class,
                     this.field_5.getBoundingBox().expand(35.0),
                     var1x -> var1x.getOwner() == this.field_5 && var1x.age <= 24 && this.field_5.canSee(var1x)
                  );
               EnderPearlEntity var10 = var7.stream().min(Comparator.comparingInt(var0 -> var0.age)).orElse(null);
               if (var10 == null) {
                  return;
               }

               if (this.fn_7("AutoAim") && !ModulesHelper_13.fn_2(var1, var10.getEntityPos().add(var10.getVelocity().multiply(2.0)), 18.0F)) {
                  return;
               }

               this.fn_24(var1, ModulesHelper_32.fn_16(var1, Items.WIND_CHARGE), null);
            }
         } else {
            if (this.fn_7("GroundOnly") && !this.field_5.isOnGround()) {
               this.fn_25();
               return;
            }

            int var8 = this.field_2 == AntiBotPreCheckEnum.PotAssist
               ? ModulesHelper_32.fn_15(var1, this::fn_30)
               : ModulesHelper_32.fn_16(var1, Items.WIND_CHARGE);
            if (var8 < 0) {
               this.fn_25();
               return;
            }

            if (this.fn_7("AimDown") && !ModulesHelper_13.fn_2(var1, this.field_5.getEntityPos().add(0.0, -0.2, 0.0), 22.0F)) {
               return;
            }

            if (this.fn_24(var1, var8, null) && this.fn_7("AutoJump") && this.field_5.isOnGround()) {
               this.field_5.jump();
            }
         }

         this.fn_25();
      }
   }

   @Override
   public void tick(MinecraftClient var1) {
      this.fn_22(var1);
      if (this.field_5 != null && this.field_6 != null) {
         if (this.field_2 == AntiBotPreCheckEnum.FakeJitter) {
            float var5 = (float)this.fn_5("Decay");
            this.field_15 *= var5;
            this.field_16 *= var5;
            if (Math.abs(this.field_15) < 0.01) {
               this.field_15 = 0.0F;
            }

            if (Math.abs(this.field_16) < 0.01) {
               this.field_16 = 0.0F;
            }
         } else if (this.field_2 != AntiBotPreCheckEnum.AntiBot && this.field_2 != AntiBotPreCheckEnum.PreCheck) {
            if (fn_20(var1) && !this.field_4.changed(var1)) {
               if (this.field_2 == AntiBotPreCheckEnum.AimOptimizer) {
                  this.fn_14(var1);
               } else {
                  if (this.field_8 == 0 && this.field_5.age >= this.field_11) {
                     this.field_4.finish(var1, false);
                  }

                  if (this.field_2 != AntiBotPreCheckEnum.BreachSwap) {
                     boolean var2 = false;
                     boolean var3 = false;
                     if (this.field_3.containsKey("ActivateKey")) {
                        int var4 = this.fn_6("ActivateKey");
                        var2 = var4 >= 32 && var4 <= 348 && GLFW.glfwGetKey(var1.getWindow().getHandle(), var4) == 1;
                        var3 = var2 && !this.field_13;
                        this.field_13 = var2;
                     }

                     if (this.field_8 == 0
                        || this.field_5.age <= this.field_9
                           && (this.field_4.controls(this.field_10) || this.field_5.getInventory().getSelectedSlot() == this.field_10)) {
                        if (this.field_5.age >= this.field_7 && !ModulesHelper_16.fn_9(var1) && !RangeGroup.fn_17(var1)) {
                           switch (this.field_2) {
                              case AutoMace:
                                 this.fn_29(var1);
                                 break;
                              case FastCart:
                              case PlateWeb:
                              case ClickCrystal:
                                 if (this.field_8 != 0) {
                                    this.fn_26(var1);
                                 }
                                 break;
                              case AutoWeb:
                                 if (var2
                                    || this.fn_6("ActivateKey") < 32 && var1.options.useKey.isPressed() && this.field_5.getMainHandStack().isOf(Items.COBWEB)) {
                                    this.fn_27(var1);
                                 }
                                 break;
                              case CartProtection:
                                 this.fn_28(var1);
                                 break;
                              case KeyGrapple:
                              case KeyWindcharge:
                              case PearlCatch:
                              case PotAssist:
                              case XbowCart:
                              case KnockbackDisplacement:
                                 if (this.field_8 == 0) {
                                    if (!var3) {
                                       return;
                                    }

                                    this.field_8 = 1;
                                    this.field_10 = this.field_5.getInventory().getSelectedSlot();
                                    this.field_9 = this.field_5.age + 42 + this.fn_6("Delay (ticks)") * 2;
                                 }

                                 if ((this.field_2 == AntiBotPreCheckEnum.XbowCart || this.field_2 == AntiBotPreCheckEnum.KnockbackDisplacement) && !var2) {
                                    this.fn_25();
                                    return;
                                 }

                                 this.fn_34(var1);
                           }
                        }
                     } else {
                        this.fn_25();
                     }
                  }
               }
            } else {
               if (var1.currentScreen == null && this.field_5.isAlive() && !this.field_5.isUsingItem()) {
                  this.field_4.finish(var1, true);
               } else {
                  this.field_4.discard();
               }

               this.fn_25();
               this.field_17 = 1.0;
            }
         }
      }
   }
}
