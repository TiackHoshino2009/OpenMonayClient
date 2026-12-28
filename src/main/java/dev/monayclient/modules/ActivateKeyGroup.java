package dev.monayclient.modules;

import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.module.ModuleManager;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.ShieldItem;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import org.lwjgl.glfw.GLFW;

public final class ActivateKeyGroup extends Module {
   private static final EnumMap<AntiActionHitSelectEnum, ActivateKeyGroup> field_1 = new EnumMap<>(AntiActionHitSelectEnum.class);
   private final LinkedHashMap<String, Setting<?>> field_2 = new LinkedHashMap<>();
   final AntiActionHitSelectEnum field_3;
   ClientPlayerEntity field_4;
   ClientWorld field_5;
   int field_6;
   int field_7;
   int field_8;
   int field_9;
   int field_10 = -1;
   int field_11 = -1;
   int field_12 = -99;
   int field_13 = -1;
   int field_14 = -1;
   boolean field_15;
   boolean field_16;
   boolean field_17;
   boolean field_18;
   boolean field_19;
   BlockHitResult field_20;
   int field_21;
   private static final AntiActionHitSelectEnum[] field_22 = new AntiActionHitSelectEnum[]{
      AntiActionHitSelectEnum.AnchorMacroV1,
      AntiActionHitSelectEnum.DoubleAnchor,
      AntiActionHitSelectEnum.AnchorExploder,
      AntiActionHitSelectEnum.AnchorPlacer,
      AntiActionHitSelectEnum.SafeAnchorV1,
      AntiActionHitSelectEnum.AnchorHitCrystal,
      AntiActionHitSelectEnum.AutoAnchor,
      AntiActionHitSelectEnum.AnchorPearlCatch
   };
   final ModulesHelper_38 field_23 = new ModulesHelper_38();
   BlockPos field_24;
   BlockPos field_25;
   boolean field_26;
   boolean field_27;
   final ModulesHelper_18 field_28 = new ModulesHelper_18();
   private int field_29 = -1;
   long field_30;
   CompletableFuture<Boolean> field_31;
   private boolean field_32;

   boolean isAnchor() {
      return switch (this.field_3) {
         case AnchorMacroV1, DoubleAnchor, AnchorPlacer, AnchorExploder, AnchorHitCrystal, AutoAnchor, AnchorPearlCatch, SafeAnchorV1 -> true;
         default -> false;
      };
   }

   static boolean fn_1() {
      for (AntiActionHitSelectEnum var3 : field_22) {
         if (fn_15(var3) && (fn_14(var3).field_7 != 0 || fn_14(var3).field_16)) {
            return true;
         }
      }

      return false;
   }

   boolean placement() {
      return switch (this.field_3) {
         case CobwebPlacer, HitWeb, AutoSafeCart, AnchorMacroV1, DoubleAnchor, AnchorPlacer, AnchorExploder, AnchorHitCrystal, AutoAnchor, AnchorPearlCatch, CartPearlCatch, AutoCart, AutoHitCrystal, AutoObbyCrystal, AutoCrystal, CrystalAura, SafeAnchorV1, AutoDTap, AutoCrystalV2, AutoHitCrystalV2, CrystalMacro -> true;
         default -> false;
      };
   }

   private void fn_2(Setting<?>... var1) {
      for (Setting var5 : var1) {
         if (this.field_2.putIfAbsent(var5.name(), var5) != null) {
            throw new IllegalArgumentException(var5.name());
         }
      }
   }

   private void fn_3() {
      this.fn_2(Settings.number("ActivateKey", -1.0, 348.0, -1.0, 1.0));
   }

   private void fn_4(int var1) {
      this.fn_2(Settings.number("Delay (ticks)", this.isAnchor() ? 0.0 : 1.0, 20.0, var1, 1.0));
   }

   private void fn_5(double var1, double var3, double var5) {
      this.fn_2(Settings.number("Range", var1, var3, var5, 0.25));
   }

   private void fn_6() {
      this.fn_2(Settings.bool("Players only", true));
   }

   private void fn_7() {
      this.fn_2(Settings.bool("Require mouse down", true));
   }

   private void fn_8() {
      this.fn_2(Settings.bool("Swap back", true));
   }

   private void fn_9() {
      this.fn_2(Settings.enumValue("CoverBlock", this.isAnchor() ? GlowstoneObsidianEnum.Glowstone : GlowstoneObsidianEnum.Obsidian));
   }

   private void fn_10() {
      this.fn_2(Settings.number("MinCoverDistance", 1.25, 4.5, 2.0, 0.25), Settings.bool("RequireCover", false));
   }

   private void fn_11() {
      this.fn_2(
         Settings.bool(
            "Activate charged anchor",
            this.field_3 == AntiActionHitSelectEnum.SafeAnchorV1
               || this.field_3 == AntiActionHitSelectEnum.AnchorMacroV1
               || this.field_3 == AntiActionHitSelectEnum.DoubleAnchor
               || this.field_3 == AntiActionHitSelectEnum.AnchorHitCrystal
         ),
         Settings.number("ExplodeSlot", 0.0, 9.0, 0.0, 1.0),
         Settings.bool("RequireTotem", true)
      );
   }

   private void fn_12() {
      this.fn_5(1.0, 6.0, 4.5);
      this.fn_4(2);
      this.fn_7();
      this.fn_8();
      this.fn_2(
         Settings.bool("RequireTarget", true),
         Settings.bool("DamageCheck", true),
         Settings.number("MinDamage", 0.0, 40.0, 4.0, 0.5),
         Settings.number("MaxSelfDamage", 0.0, 60.0, 12.0, 0.5)
      );
   }

   private ActivateKeyGroup(AntiActionHitSelectEnum var1) {
      super(var1.name(), ModuleCategory.COMBAT);
      this.field_3 = var1;
      field_1.put(var1, this);
      switch (var1) {
         case AntiAction:
            this.fn_2(Settings.bool("ProtectAnchors", true), Settings.bool("ProtectBeds", true), Settings.bool("ProtectFood", true));
            break;
         case HitSelect:
            this.fn_2(Settings.number("HurtWindow", 0.0, 10.0, 3.0, 1.0));
            break;
         case HitFix:
            this.fn_2(Settings.number("MinCooldown", 0.0, 100.0, 85.0, 1.0), Settings.bool("PreventDouble", true));
            break;
         case NoMissDelay:
            this.fn_2(Settings.number("MissTicks", 0.0, 10.0, 0.0, 1.0));
            break;
         case KeepSprint:
            this.fn_2(Settings.bool("ForwardOnly", true));
            break;
         case SwapHit:
            this.fn_2(Settings.bool("WaitForCharge", true), Settings.bool("SkipAxes", true), Settings.bool("KeepTotem", true));
            this.fn_8();
            break;
         case TotemHit:
            this.fn_2(Settings.bool("RequireTotemTarget", true), Settings.bool("SprintHit", true));
            break;
         case HitFlick:
            this.fn_2(Settings.number("FlickAngle", 1.0, 35.0, 10.0, 1.0));
            break;
         case Hitboxes:
            this.fn_5(1.0, 6.0, 3.0);
            this.fn_6();
            this.fn_2(Settings.number("HitMargin", 0.0, 0.65, 0.15, 0.01), Settings.bool("ShowBounds", true), Settings.color("BoxColor", -1127437313));
            break;
         case SilentAim:
            this.fn_5(1.0, 6.0, 3.0);
            this.fn_6();
            this.fn_2(Settings.number("FOV", 1.0, 36.0, 8.0, 1.0), Settings.bool("Weapons only", true));
            break;
         case Piercing:
            this.fn_5(1.0, 6.0, 3.0);
            this.fn_6();
            this.fn_2(Settings.bool("PlantsOnly", true));
            break;
         case Backtrack:
            this.fn_5(2.0, 48.0, 16.0);
            this.fn_6();
            this.fn_2(Settings.number("HistoryTicks", 2.0, 30.0, 9.0, 1.0), Settings.color("TrailColor", -1148591105));
            break;
         case PredictDoubleHand:
            this.fn_2(Settings.number("Health", 1.0, 36.0, 10.0, 1.0), Settings.bool("CheckCrystal", true), Settings.bool("RestoreHand", true));
            break;
         case AutoElytra:
            this.fn_2(Settings.number("MinFall", 0.5, 20.0, 2.0, 0.5), Settings.bool("RestoreChest", true), Settings.bool("StartFlight", true));
            break;
         case AntiWeb:
            this.fn_2(Settings.bool("UseWater", true), Settings.bool("UseSword", true));
            this.fn_4(4);
            this.fn_8();
            break;
         case BowSpam:
            this.fn_2(Settings.number("DrawTicks", 3.0, 20.0, 12.0, 1.0), Settings.bool("Redraw", true));
            break;
         case BlockHelper:
            this.fn_2(Settings.number("EdgeTolerance", 0.05, 0.9, 0.28, 0.01), Settings.bool("SneakOnly", false));
            break;
         case GhostPlace:
            this.fn_2(Settings.bool("Players only", true), Settings.bool("SneakOnly", false));
            break;
         case KeyLava:
            this.fn_3();
            this.fn_4(4);
            this.fn_2(Settings.bool("PickupOnTap", true));
            this.fn_8();
            break;
         case AutoDrain:
            this.fn_5(1.0, 5.0, 3.0);
            this.fn_4(5);
            this.fn_2(Settings.bool("Water", true), Settings.bool("Lava", true));
            this.fn_8();
            break;
         case CobwebPlacer:
            this.fn_3();
            this.fn_4(3);
            this.fn_8();
            break;
         case HitWeb:
            this.fn_4(2);
            this.fn_2(Settings.number("LeadTicks", 0.0, 6.0, 2.0, 1.0));
            this.fn_8();
            break;
         case AutoSafeCart:
            this.fn_5(1.0, 6.0, 4.0);
            this.fn_4(2);
            this.fn_9();
            this.fn_2(Settings.bool("PrimedOnly", true));
            this.fn_8();
            break;
         case AnchorMacroV1:
            this.fn_3();
            this.fn_2(Settings.enumValue("AnchorMode", SingleSafeEnum.Single));
            this.fn_9();
            this.fn_4(0);
            this.fn_10();
            this.fn_2(
               Settings.bool("OnlyOwn", false),
               Settings.bool("OnlyCharge", false),
               Settings.number("GlowstoneDelay", 0.0, 20.0, 0.0, 1.0),
               Settings.number("SwitchDelay", 0.0, 20.0, 0.0, 1.0),
               Settings.number("ExplodeDelay", 0.0, 20.0, 0.0, 1.0)
            );
            this.fn_2(Settings.bool("OnlyExisting", false), Settings.number("DoubleKey", -1.0, 348.0, -1.0, 1.0));
            this.fn_11();
            this.fn_8();
            break;
         case DoubleAnchor:
            this.fn_3();
            this.fn_9();
            this.fn_4(1);
            this.fn_10();
            this.fn_11();
            this.fn_8();
            this.fn_2(
               Settings.bool("PlaceCover", true),
               Settings.bool("OnlyExisting", false),
               Settings.number("GlowstoneDelay", 0.0, 20.0, 1.0, 1.0),
               Settings.number("SwitchDelay", 0.0, 20.0, 1.0, 1.0),
               Settings.number("ExplodeDelay", 0.0, 20.0, 1.0, 1.0)
            );
            break;
         case AnchorPlacer:
            this.fn_3();
            this.fn_4(0);
            this.fn_8();
            break;
         case AnchorExploder:
            this.fn_3();
            this.fn_4(0);
            this.fn_2(Settings.number("ExplodeSlot", 0.0, 9.0, 0.0, 1.0), Settings.bool("RequireTotem", true));
            this.fn_8();
            break;
         case AnchorHitCrystal:
            this.fn_3();
            this.fn_4(0);
            this.fn_5(1.0, 5.0, 4.5);
            this.fn_11();
            this.fn_8();
            this.fn_2(
               Settings.bool("OnlyExisting", false),
               Settings.bool("PlaceCover", false),
               Settings.bool("DamageCheck", true),
               Settings.number("MaxSelfDamage", 0.0, 60.0, 12.0, 0.5),
               Settings.number("PlaceDelay", 0.0, 15.0, 0.0, 1.0),
               Settings.number("BreakDelay", 0.0, 15.0, 0.0, 1.0),
               Settings.number("ComboTimeout", 8.0, 80.0, 35.0, 1.0)
            );
            this.fn_9();
            break;
         case AutoAnchor:
         case AnchorPearlCatch:
            if (var1 == AntiActionHitSelectEnum.AutoAnchor) {
               this.fn_7();
               this.fn_6();
               this.fn_5(1.0, 6.0, 4.5);
            } else {
               this.fn_5(4.0, 48.0, 22.0);
            }

            this.fn_2(Settings.bool("OnlyExisting", false), Settings.bool("PlaceCover", true));
            this.fn_4(0);
            this.fn_11();
            this.fn_9();
            this.fn_8();
            break;
         case CartPearlCatch:
            this.fn_5(4.0, 48.0, 22.0);
            this.fn_4(2);
            this.fn_8();
            break;
         case AutoCart:
            this.fn_3();
            this.fn_4(2);
            this.fn_8();
            break;
         case CartAura:
            this.fn_5(1.0, 6.0, 3.0);
            this.fn_4(4);
            this.fn_2(Settings.bool("TNTOnly", true), Settings.bool("SkipOccupied", true));
            break;
         case PearlFollow:
            this.fn_5(4.0, 64.0, 32.0);
            this.fn_2(Settings.bool("Require mouse down", true));
            this.fn_4(15);
            this.fn_8();
            break;
         case AutoHitCrystal:
            this.fn_5(1.0, 6.0, 4.5);
            this.fn_4(2);
            this.fn_7();
            this.fn_2(
               Settings.bool("PerfectTiming", true),
               Settings.number("HurtWindow", 0.0, 10.0, 4.0, 1.0),
               Settings.bool("DamageCheck", true),
               Settings.number("MinDamage", 0.0, 40.0, 2.0, 0.5),
               Settings.number("MaxSelfDamage", 0.0, 60.0, 12.0, 0.5)
            );
            break;
         case AutoObbyCrystal:
         case AutoCrystal:
            this.fn_12();
            if (var1 == AntiActionHitSelectEnum.AutoObbyCrystal) {
               this.fn_6();
               this.fn_2(Settings.enumValue("BreakMode", ManualAttackEnum.Attack));
            }
            break;
         case CrystalAura:
            this.fn_5(1.0, 6.0, 4.5);
            this.fn_6();
            this.fn_7();
            this.fn_8();
            this.fn_4(3);
            this.fn_2(
               Settings.enumValue("Priority", DistanceHealthEnum.Distance),
               Settings.number("FOV", 15.0, 360.0, 110.0, 5.0),
               Settings.bool("BuildBase", true),
               Settings.enumValue("BreakMode", ManualAttackEnum.Attack),
               Settings.bool("DamageCheck", true),
               Settings.number("MinDamage", 0.0, 40.0, 4.0, 0.5),
               Settings.number("MaxSelfDamage", 0.0, 60.0, 9.0, 0.5)
            );
            break;
         case SilentAura:
            this.fn_5(1.0, 6.0, 3.0);
            this.fn_6();
            this.fn_4(2);
            this.fn_2(
               Settings.enumValue("Priority", DistanceHealthEnum.Crosshair),
               Settings.number("FOV", 5.0, 180.0, 40.0, 5.0),
               Settings.bool("Weapons only", true),
               Settings.bool("Require mouse down", true),
               Settings.number("SwordCooldown", 5.0, 100.0, 96.0, 1.0),
               Settings.number("AxeCooldown", 5.0, 100.0, 98.0, 1.0),
               Settings.bool("SkipShield", true)
            );
            break;
         case KillAura:
            this.fn_5(1.0, 6.0, 3.0);
            this.fn_6();
            this.fn_2(
               Settings.enumValue("Priority", DistanceHealthEnum.Distance),
               Settings.number("FOV", 10.0, 360.0, 160.0, 5.0),
               Settings.number("MinCooldown", 0.0, 100.0, 97.0, 1.0),
               Settings.bool("Weapons only", true),
               Settings.bool("Require mouse down", false)
            );
            this.fn_4(2);
            break;
         case SafeAnchorV1:
            this.fn_3();
            this.fn_9();
            this.fn_10();
            this.fn_2(Settings.bool("QuickAnchor", true));
            this.fn_5(1.0, 5.0, 4.5);
            this.fn_2(Settings.bool("CheckLoot", false), Settings.bool("OnlyExisting", false));
            this.fn_4(0);
            this.fn_11();
            this.fn_8();
            break;
         case AutoDTap:
         case AutoCrystalV2:
         case AutoHitCrystalV2:
         case CrystalMacro:
            this.fn_5(1.0, 6.0, 4.5);
            if (var1 != AntiActionHitSelectEnum.AutoCrystalV2 && var1 != AntiActionHitSelectEnum.CrystalMacro) {
               this.fn_2(Settings.bool("ComboOnHit", false));
               this.fn_6();
               this.fn_2(
                  Settings.bool("Weapons only", true),
                  Settings.bool("PerfectTiming", true),
                  Settings.number("HurtWindow", 0.0, 10.0, 4.0, 1.0),
                  Settings.number("HitTimeout", 6.0, 40.0, 18.0, 1.0)
               );
            }

            if (var1 == AntiActionHitSelectEnum.AutoDTap) {
               this.fn_2(
                  Settings.bool("BuildBase", true), Settings.number("CrystalCount", 1.0, 2.0, 1.0, 1.0), Settings.number("RepeatDamage", 0.0, 40.0, 8.0, 0.5)
               );
            }

            if (var1 == AntiActionHitSelectEnum.CrystalMacro) {
               this.fn_2(Settings.bool("BuildBase", true), Settings.bool("HoldToRepeat", false), Settings.number("PlaceDelay", 0.0, 15.0, 1.0, 1.0));
               this.fn_8();
            }

            if (var1 == AntiActionHitSelectEnum.AutoCrystalV2) {
               this.fn_2(Settings.bool("HoldToRepeat", true), Settings.number("PlaceDelay", 0.0, 15.0, 0.0, 1.0));
            }

            this.fn_2(
               Settings.number("BreakDelay", 0.0, 10.0, 0.0, 1.0),
               Settings.bool("DamageCheck", true),
               Settings.number("MinDamage", 0.0, 40.0, 2.0, 0.5),
               Settings.number("MaxSelfDamage", 0.0, 60.0, 14.0, 0.5)
            );
            break;
         case AutoPot:
            this.fn_2(Settings.number("Health", 1.0, 20.0, 10.0, 1.0), Settings.bool("GroundOnly", true));
            this.fn_4(12);
            this.fn_8();
      }
   }

   static void registerModules(ModuleManager var0) {
      for (AntiActionHitSelectEnum var4 : AntiActionHitSelectEnum.values()) {
         var0.register(new ActivateKeyGroup(var4));
      }
   }

   public static boolean fn_13(String var0) {
      return field_1.values().stream().anyMatch(var1 -> var1.enabled() && var1.name().equals(var0));
   }

   static ActivateKeyGroup fn_14(AntiActionHitSelectEnum var0) {
      return field_1.get(var0);
   }

   static boolean fn_15(AntiActionHitSelectEnum var0) {
      ActivateKeyGroup var1 = fn_14(var0);
      return var1 != null && var1.enabled();
   }

   boolean flag(String var1) {
      return this.field_2.get(var1) != null && Boolean.TRUE.equals(this.field_2.get(var1).get());
   }

   double val(String var1) {
      return this.field_2.containsKey(var1) ? ((Number)this.field_2.get(var1).get()).doubleValue() : 0.0;
   }

   int num(String var1) {
      return (int)this.val(var1);
   }

   Object choice(String var1) {
      return this.field_2.get(var1).get();
   }

   @Override
   public List<Setting<?>> settings() {
      return List.copyOf(this.field_2.values());
   }

   void pause() {
      this.field_6 = this.field_4.age + Math.max(this.isAnchor() ? 0 : 1, this.num("Delay (ticks)"));
   }

   void stop() {
      this.field_31 = null;
      this.field_26 = this.field_27 = false;
      this.field_28.clear();
      this.field_23.finish(MinecraftClient.getInstance(), false);
      this.field_20 = null;
      this.field_24 = null;
      this.field_25 = null;
      this.field_7 = this.field_9 = 0;
      this.field_17 = false;
      this.field_8 = 0;
      this.field_16 = false;
   }

   private void fn_16() {
      this.stop();
      this.field_23.finish(MinecraftClient.getInstance(), true);
      this.field_6 = 0;
      this.field_11 = this.field_10 = this.field_13 = this.field_14 = this.field_29 = -1;
      this.field_12 = -99;
      this.field_18 = this.field_15 = this.field_19 = false;
      this.field_4 = null;
      this.field_5 = null;
      this.field_32 = false;
   }

   @Override
   protected void onDisable() {
      ModulesHelper_8.fn_12(this, MinecraftClient.getInstance());
      this.fn_16();
   }

   boolean explosive() {
      if (!this.isAnchor()) {
         switch (this.field_3) {
            case AutoHitCrystal:
            case AutoObbyCrystal:
            case AutoCrystal:
            case CrystalAura:
            case AutoDTap:
            case AutoCrystalV2:
            case AutoHitCrystalV2:
            case CrystalMacro:
               break;
            case SilentAura:
            case KillAura:
            case SafeAnchorV1:
            default:
               return false;
         }
      }

      return true;
   }

   static boolean fn_17(MinecraftClient var0) {
      ClientPlayerEntity var1 = var0.player;
      return var1 != null && (var1.isBlocking() || var1.isUsingItem() && var1.getActiveItem().getItem() instanceof ShieldItem);
   }

   void interrupt(MinecraftClient var1) {
      this.field_23.discard();
      this.stop();
      this.field_15 = false;
      this.field_19 = false;
      this.field_11 = -1;
      this.field_12 = -99;
      this.field_32 = true;
   }

   boolean blocked(MinecraftClient var1) {
      if (!this.field_32) {
         return false;
      } else if (!var1.options.useKey.isPressed()
         && (!this.field_2.containsKey("ActivateKey") || !this.fn_19(var1, this.num("ActivateKey")) && !this.fn_19(var1, this.num("DoubleKey")))) {
         this.field_32 = false;
         this.field_29 = -1;
         return false;
      } else {
         return true;
      }
   }

   static boolean fn_18(MinecraftClient var0) {
      return var0 != null
         && var0.player != null
         && var0.world != null
         && var0.interactionManager != null
         && var0.player.isAlive()
         && !var0.player.isSpectator()
         && var0.currentScreen == null
         && var0.getOverlay() == null
         && !var0.isPaused()
         && var0.player.currentScreenHandler == var0.player.playerScreenHandler
         && var0.player.currentScreenHandler.getCursorStack().isEmpty();
   }

   private boolean fn_19(MinecraftClient var1, int var2) {
      return var2 >= 32 && var2 <= 348 && GLFW.glfwGetKey(var1.getWindow().getHandle(), var2) == 1;
   }

   @Override
   public void tick(MinecraftClient var1) {
      if (!fn_18(var1)) {
         if (this.field_4 != null) {
            ModulesHelper_8.fn_11(this, var1);
            this.field_23.finish(var1, true);
         }

         if (var1.player != this.field_4 || var1.world != this.field_5 || var1.player == null || !var1.player.isAlive()) {
            this.fn_16();
         }
      } else {
         if (this.field_4 != var1.player || this.field_5 != var1.world) {
            this.fn_16();
            this.field_4 = var1.player;
            this.field_5 = var1.world;
         }

         if (this.explosive()) {
            if (fn_17(var1) || !CheckTabGroup.fn_10(var1, !this.isAnchor())) {
               this.interrupt(var1);
               return;
            }

            if (this.blocked(var1)) {
               return;
            }
         }

         if (this.field_23.changed(var1)) {
            this.stop();
         } else {
            if (this.field_7 == 0) {
               this.field_23.finish(var1, false);
            }

            if (!var1.options.useKey.isPressed()) {
               this.field_19 = false;
            } else if (this.isAnchor() && this.field_7 != 0) {
               this.field_19 = true;
            }

            if (ModulesHelper_18.fn_3(this)) {
               if (this.field_7 != 0 || this.field_16) {
                  this.stop();
               }
            } else if (this.field_7 != 0 && !this.field_28.untouched(this)) {
               this.stop();
            } else {
               if (this.field_20 != null && this.field_7 == 0 && this.field_4.age - this.field_21 > Math.max(12, this.num("Delay (ticks)") + 6)) {
                  this.stop();
               }

               boolean var2 = this.field_16;
               if (this.field_2.containsKey("ActivateKey")) {
                  int var3 = this.num("ActivateKey");
                  int var4 = this.num("DoubleKey");
                  int var5 = this.fn_19(var1, var4) ? var4 : (this.fn_19(var1, var3) ? var3 : -1);
                  if (var5 >= 32 && var5 != this.field_29) {
                     var2 = true;
                     if (this.field_7 == 0) {
                        this.field_17 = var5 == var4;
                     }
                  }

                  this.field_29 = var5;
                  this.field_15 = var5 >= 32 || var3 < 32 && var1.options.useKey.isPressed();
               }

               this.field_16 = false;
               if (this.field_7 != 0 && this.field_8 != 0 && this.field_4.age > this.field_8) {
                  this.stop();
               }

               if (var2 && this.field_7 == 0) {
                  this.field_16 = true;
                  if (this.field_20 == null) {
                     this.field_20 = ModulesHelper_32.fn_7(var1);
                     this.field_21 = this.field_4.age;
                  }
               }

               if (!ModulesHelper_8.fn_10(this, var1)) {
                  if (this.placement()) {
                     if (ModulesHelper_16.fn_9(var1)) {
                        return;
                     }

                     if (this.field_7 != 0 && ModulesHelper_16.fn_10(var1)) {
                        this.stop();
                        return;
                     }

                     if (!this.isAnchor() && fn_1()) {
                        if (this.field_7 != 0 || this.field_16) {
                           this.stop();
                        }

                        return;
                     }

                     if (this.isAnchor() && this.field_7 == 0) {
                        for (AntiActionHitSelectEnum var6 : field_22) {
                           if (var6 != this.field_3 && fn_15(var6) && fn_14(var6).field_7 != 0) {
                              this.stop();
                              return;
                           }
                        }
                     }
                  }

                  if (this.field_4.age >= this.field_6 && !this.field_4.isUsingItem() && !RangeGroup.fn_17(var1)) {
                     if (this.field_16) {
                        var2 = true;
                        this.field_16 = false;
                     }

                     ModulesHelper_8.fn_13(this, var1, var2);
                     this.field_20 = null;
                  }
               }
            }
         }
      }
   }
}
