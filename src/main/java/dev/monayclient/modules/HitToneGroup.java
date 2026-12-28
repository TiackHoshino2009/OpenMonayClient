package dev.monayclient.modules;

import dev.monayclient.MonayClient;
import dev.monayclient.event.HudRenderEvent;
import dev.monayclient.event.LifecycleHooks;
import dev.monayclient.gui.GuiCanvas;
import dev.monayclient.gui.GuiManager;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.module.ModuleManager;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.EntityDamageS2CPacket;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public final class HitToneGroup extends Module {
   private final List<Setting<?>> field_1;
   private static final Setting<CrystalMetalEnum> hitTone = Settings.enumValue("HitTone", CrystalMetalEnum.Crystal);
   private static final Setting<CrystalMetalEnum> killTone = Settings.enumValue("KillTone", CrystalMetalEnum.Bell);
   private static final Setting<Double> hitVolume = Settings.number("HitVolume", 0.0, 1.0, 0.38, 0.02);
   private static final Setting<Double> killVolume = Settings.number("KillVolume", 0.0, 1.0, 0.6, 0.05);
   private static final Setting<Double> markerTicks = Settings.number("MarkerTicks", 3.0, 20.0, 8.0, 1.0);
   private static final Setting<Double> rangeMemory = Settings.number("RangeMemory", 0.0, 50.0, 18.0, 1.0);
   private static final Setting<Double> chainSeconds = Settings.number("ChainSeconds", 2.0, 60.0, 12.0, 1.0);
   private static final Setting<Boolean> critPitch = Settings.bool("CritPitch", true);
   private static final Setting<Boolean> boxDistance = Settings.bool("BoxDistance", true);
   private static final Setting<Boolean> playerTargets = Settings.bool("PlayerTargets", true);
   private static final Setting<Integer> markerColor = Settings.color("MarkerColor", -9624);
   private static final Setting<Integer> rangeColor = Settings.color("RangeColor", -8454175);
   private static final Setting<Integer> streakColor = Settings.color("StreakColor", -18333);
   private static final Setting<Integer> shieldColor = Settings.color("ShieldColor", -6698497);
   private static final HitToneGroup field_2 = new HitToneGroup("HitSound", hitTone, hitVolume, critPitch);
   private static final HitToneGroup field_3 = new HitToneGroup("KillSound", killTone, killVolume);
   private static final HitToneGroup field_4 = new HitToneGroup("HitMarker", markerColor, markerTicks);
   private static final HitToneGroup field_5 = new HitToneGroup("RangeFinder", boxDistance, playerTargets, rangeMemory, rangeColor);
   private static final HitToneGroup field_6 = new HitToneGroup("ShieldWatch", shieldColor);
   private static final HitToneGroup field_7 = new HitToneGroup("KillStreak", streakColor, chainSeconds);
   private static final Map<UUID, VictimTickRecord> field_8 = new LinkedHashMap<>();
   private static Object field_9;
   private static Object field_10;
   private static LivingEntity field_11;
   private static int field_12 = -100;
   private static int field_13;
   private static int field_14 = -2000;
   private static int field_15;
   private static boolean field_16;

   private HitToneGroup(String var1, Setting<?>... var2) {
      super(var1, ModuleCategory.COMBAT);
      this.field_1 = List.of(var2);
   }

   @Override
   public List<Setting<?>> settings() {
      return this.field_1;
   }

   public static void registerModules(ModuleManager var0) {
      for (HitToneGroup var2 : List.of(field_2, field_3, field_4, field_5, field_6, field_7)) {
         var0.register(var2);
      }

      MonayClient.TICKS.register(HitToneGroup::fn_11);
      LifecycleHooks.field_1.register(HitToneGroup::fn_13);
   }

   @Override
   protected void onDisable() {
      if (this == field_7) {
         field_15 = 0;
         field_14 = -2000;
      }

      if (!fn_2()) {
         field_8.clear();
      }

      if (!fn_1()) {
         field_11 = null;
         field_12 = -100;
      }
   }

   static boolean fn_1() {
      return field_4.enabled() || field_5.enabled() || field_2.enabled();
   }

   private static boolean fn_2() {
      return field_3.enabled() || field_7.enabled() || WingsGroup.field_4.enabled() || ImpactColorGroup.fn_5();
   }

   private static void fn_3(MinecraftClient var0) {
      if (var0.world != field_9 || var0.player != field_10 || var0.player == null || field_13 > var0.player.age || !var0.player.isAlive()) {
         field_9 = var0.world;
         field_10 = var0.player;
         field_8.clear();
         field_11 = null;
         field_15 = 0;
         field_14 = -2000;
         field_12 = -100;
      }

      field_13 = var0.player == null ? 0 : var0.player.age;
   }

   private static void fn_4(CrystalMetalEnum var0, float var1, float var2) {
      ClientPlayerEntity var3 = MinecraftClient.getInstance().player;
      if (var3 != null && !(var1 <= 0.0F)) {
         var3.playSound(switch (var0) {
            case Crystal -> SoundEvents.BLOCK_AMETHYST_BLOCK_HIT;
            case Metal -> (SoundEvent)SoundEvents.ITEM_ARMOR_EQUIP_IRON.value();
            case Pearl -> SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP;
            case Bell -> SoundEvents.BLOCK_BELL_USE;
         }, var1, var2);
      }
   }

   static void fn_5(LivingEntity var0, boolean var1) {
      if (fn_1()) {
         fn_3(MinecraftClient.getInstance());
         if (field_12 != field_13 || field_11 != var0) {
            field_12 = field_13;
            field_11 = var0;
            field_16 = var1;
            if (field_2.enabled()) {
               fn_4(hitTone.get(), hitVolume.get().floatValue(), critPitch.get() && var1 ? 1.65F : 1.1F);
            }
         }
      }
   }

   public static void fn_6(EntityDamageS2CPacket var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.player != null && var1.world != null && fn_2()) {
         fn_3(var1);
         if (var1.world.getEntityById(var0.entityId()) instanceof PlayerEntity var3 && var3 != var1.player) {
            fn_7(var3, var0.sourceCauseId() == var1.player.getId() || var0.sourceCauseId() < 0 && var0.sourceDirectId() == var1.player.getId());
         }
      }
   }

   static void fn_7(PlayerEntity var0, boolean var1) {
      field_8.remove(var0.getUuid());
      if (var1) {
         if (field_8.size() >= 32) {
            field_8.remove(field_8.keySet().iterator().next());
         }

         field_8.put(var0.getUuid(), new VictimTickRecord(var0, field_13));
      }
   }

   public static void fn_8(Entity var0, byte var1) {
      if (var0 instanceof PlayerEntity var2 && (var1 == 3 || var1 == 35)) {
         fn_3(MinecraftClient.getInstance());
         VictimTickRecord var3 = field_8.remove(var2.getUuid());
         if (var1 == 3 && var3 != null && var3.victim() == var2 && field_13 - var3.tick() <= 20) {
            fn_10(var2);
         }
      }
   }

   static void fn_9(PlayerEntity var0, boolean var1) {
      fn_3(MinecraftClient.getInstance());
      if (var1) {
         field_8.remove(var0.getUuid());
         fn_10(var0);
      } else {
         fn_5(var0, false);
      }
   }

   private static void fn_10(PlayerEntity var0) {
      if (fn_2()) {
         WingsGroup.fn_6(var0);
         ImpactColorGroup.fn_6(var0);
         if (field_3.enabled()) {
            fn_4(killTone.get(), killVolume.get().floatValue(), 1.3F);
         }

         if (field_7.enabled()) {
            field_15 = field_13 - field_14 <= 20.0 * chainSeconds.get() ? field_15 + 1 : 1;
            field_14 = field_13;
         }
      }
   }

   private static void fn_11(MinecraftClient var0) {
      fn_3(var0);
      if (var0.player != null && field_9 != null && var0.player.isAlive()) {
         if (!fn_2()) {
            field_8.clear();
         }

         if (!field_8.isEmpty()) {
            Iterator var1 = field_8.values().iterator();

            while (var1.hasNext()) {
               VictimTickRecord var2 = (VictimTickRecord)var1.next();
               PlayerEntity var3 = var2.victim();
               if (field_13 - var2.tick() > 20 || var3.getEntityWorld() != field_9) {
                  var1.remove();
               } else if (var3.isDead() || var3.getHealth() <= 0.0F) {
                  var1.remove();
                  fn_10(var3);
               } else if (var3.isRemoved()) {
                  var1.remove();
               }
            }
         }

         if (field_11 != null && (field_11.isRemoved() || field_13 - field_12 > Math.max(markerTicks.get(), rangeMemory.get()))) {
            field_11 = null;
         }
      }
   }

   static double fn_12(Vec3d var0, Box var1, boolean var2) {
      return !var2
         ? var0.distanceTo(var1.getCenter())
         : var0.distanceTo(
            new Vec3d(Math.clamp(var0.x, var1.minX, var1.maxX), Math.clamp(var0.y, var1.minY, var1.maxY), Math.clamp(var0.z, var1.minZ, var1.maxZ))
         );
   }

   private static void fn_13(HudRenderEvent var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.player != null && field_9 == var1.world && var1.player.isAlive()) {
         boolean var2 = field_4.enabled() && field_13 - field_12 < markerTicks.get();
         boolean var3 = field_7.enabled() && field_15 > 0 && field_13 - field_14 < Math.min(66.0, 20.0 * chainSeconds.get());
         if (var2 || var3 || field_5.enabled() || field_6.enabled()) {
            DrawContext var4 = var0.context();
            float var5 = var4.getScaledWindowWidth() * 0.5F;
            float var6 = var4.getScaledWindowHeight() * 0.5F;
            LivingEntity var7 = var1.crosshairTarget instanceof EntityHitResult var9 && var9.getEntity() instanceof LivingEntity var8 ? var8 : null;
            LivingEntity var21 = var7 != null ? var7 : (field_13 - field_12 < rangeMemory.get() ? field_11 : null);
            boolean var22 = var21 != null && var21 != var1.player && var21.isAlive() && !var21.isSpectator() && var1.player.canSee(var21);
            boolean var24 = field_5.enabled() && var22 && (!playerTargets.get() || var21 instanceof PlayerEntity);
            boolean var11 = field_6.enabled() && var22 && var21 == var7 && var21.isBlocking() && var21.getActiveItem().isOf(Items.SHIELD);
            if (var2 || var3 || var24 || var11) {
               try (GuiCanvas var12 = new GuiCanvas(var4)) {
                  if (var2) {
                     float var13 = (float)Math.clamp((field_13 - field_12 + var0.tickDelta()) / markerTicks.get(), 0.0, 1.0);
                     float var14 = 4.0F + var13 * 4.0F;
                     float var15 = var14 + 4.0F + (field_16 ? 2 : 0);
                     int var16 = (field_16 ? 16740756 : markerColor.get() & 16777215) | (int)((markerColor.get() >>> 24) * (1.0F - var13 * var13)) << 24;

                     for (int var17 = -1; var17 <= 1; var17 += 2) {
                        for (int var18 = -1; var18 <= 1; var18 += 2) {
                           var12.stroke(var5 + var17 * var14, var6 + var18 * var14, var5 + var17 * var15, var6 + var18 * var15, 1.45F, var16);
                        }
                     }
                  }

                  if (var24 || var11) {
                     String var25 = var24
                        ? String.format(Locale.ROOT, "%.2f m", fn_12(var1.player.getEyePos(), var21.getBoundingBox(), boxDistance.get()))
                        : "";
                     if (var11) {
                        var25 = var25 + (var24 ? "  ·  " : "") + GuiManager.fn_3("Shield up", "Đang đỡ");
                     }

                     float var27 = GuiCanvas.fn_7(var25, 9.0F) + 14.0F;
                     var12.round(var5 - var27 / 2.0F, var6 - 34.0F, var27, 15.0F, 6.0F, -771157469);
                     var12.center(var25, var5, var6 - 26.5F, 9.0F, var11 ? shieldColor.get() : rangeColor.get());
                  }

                  if (var3) {
                     String var26 = GuiManager.fn_3("Knockouts", "Hạ gục") + "  ×" + field_15;
                     float var28 = GuiCanvas.fn_7(var26, 11.0F) + 24.0F;
                     var12.panel(var5 - var28 / 2.0F, 30.0F, var28, 20.0F, 8.0F, streakColor.get(), -451800028);
                     var12.center(var26, var5, 40.0F, 11.0F, streakColor.get());
                  }
               }
            }
         }
      }
   }
}
