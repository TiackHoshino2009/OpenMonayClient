package dev.monayclient.modules;

import dev.monayclient.MonayClient;
import dev.monayclient.event.HudRenderEvent;
import dev.monayclient.event.LifecycleHooks;
import dev.monayclient.event.Render2DEvent;
import dev.monayclient.event.Render3DEvent;
import dev.monayclient.format.TextFormatUtil;
import dev.monayclient.gui.GuiCanvas;
import dev.monayclient.gui.GuiManager;
import dev.monayclient.module.ModuleManager;
import dev.monayclient.render.OutlinePostRenderer;
import dev.monayclient.render.RenderPassExecutor;
import dev.monayclient.render.Renderer3D;
import dev.monayclient.render.ShapeRenderer;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.joml.Matrix4f;

public final class ImpactColorGroup {
   static ImpactColorGroup field_1;
   final Setting<Integer> impactColor = Settings.color("ImpactColor", -33576);
   final Setting<Integer> tileColor = Settings.color("TileColor", -8217857);
   final Setting<Integer> wingColor = Settings.color("WingColor", -12958);
   final Setting<Integer> meterColor = Settings.color("MeterColor", -10885681);
   final Setting<Integer> starColor = Settings.color("StarColor", -17597);
   final Setting<Double> effectTicks = Settings.number("EffectTicks", 6.0, 36.0, 16.0, 1.0);
   final Setting<Double> trailTicks = Settings.number("TrailTicks", 5.0, 60.0, 24.0, 1.0);
   final Setting<Double> orbitSpeed = Settings.number("OrbitSpeed", 0.25, 3.0, 1.0, 0.25);
   final Setting<Double> comboWindow = Settings.number("ComboWindow", 10.0, 80.0, 35.0, 1.0);
   final Setting<Double> armorPercent = Settings.number("ArmorPercent", 5.0, 75.0, 20.0, 5.0);
   final Setting<Double> liftTicks = Settings.number("LiftTicks", 14.0, 60.0, 32.0, 1.0);
   final Setting<Boolean> shockwave = Settings.bool("Shockwave", true);
   final Setting<Boolean> trailSides = Settings.bool("TrailSides", true);
   final Setting<Boolean> showOnAim = Settings.bool("ShowOnAim", true);
   final Setting<Boolean> halo = Settings.bool("Halo", true);
   final Setting<Boolean> shieldCooldown = Settings.bool("ShieldCooldown", true);
   final Setting<Boolean> showAllGear = Settings.bool("ShowAllGear", false);
   final ModulesHelper_17 field_2 = new ModulesHelper_17("DragonImpact", this.impactColor, this.effectTicks, this.shockwave);
   final ModulesHelper_17 field_3 = new ModulesHelper_17("PrismTrail", this.tileColor, this.trailTicks, this.trailSides);
   final ModulesHelper_17 field_4 = new ModulesHelper_17("StarOrbit", this.starColor, this.orbitSpeed, this.showOnAim);
   final ModulesHelper_17 field_5 = new ModulesHelper_17("VictoryWings", this.wingColor, this.liftTicks, this.halo);
   final ModulesHelper_17 field_6 = new ModulesHelper_17("DuelMeter", this.meterColor, this.comboWindow, this.shieldCooldown);
   final ModulesHelper_17 field_7 = new ModulesHelper_17("ArmorAlert", this.armorPercent, this.showAllGear);
   final Renderer3D field_8 = new Renderer3D(OutlinePostRenderer.field_7, OutlinePostRenderer.field_6);
   final Deque<PosTickHeightRecord> field_9 = new ArrayDeque<>();
   final Map<BlockPos, Integer> field_10 = new LinkedHashMap<>();
   TargetTickHurtRecord field_11;
   PosTickHeightRecord field_12;
   World field_13;
   LivingEntity field_14;
   int field_15 = -100;
   int field_16;
   int field_17;
   BlockPos field_18;
   static final double field_19 = Math.PI * 2;

   public static void registerModules(ModuleManager var0) {
      field_1 = new ImpactColorGroup();
      ImpactColorGroup var1 = field_1;

      for (ModulesHelper_17 var3 : List.of(var1.field_2, var1.field_3, var1.field_4, var1.field_5, var1.field_6, var1.field_7)) {
         var0.register(var3);
      }

      var0.register(new MaceSwapModule());
      var0.register(new QuickShieldModule());
      MonayClient.TICKS.register(var1::fn_9);
      LifecycleHooks.field_1.register(var1::fn_17);
      LifecycleHooks.field_2.register(var1::fn_12);
   }

   boolean fn_1() {
      return HitToneGroup.fn_1()
         || KnifeModule.fn_2()
         || WingsGroup.fn_3()
         || this.field_2.enabled()
         || this.field_4.enabled()
         || this.field_5.enabled()
         || this.field_6.enabled();
   }

   void fn_2() {
      this.field_10.clear();
      this.field_9.clear();
      this.field_18 = null;
      this.field_11 = null;
      this.field_14 = null;
      this.field_12 = null;
      this.field_16 = 0;
      this.field_15 = -100;
      this.field_17 = 0;
      this.field_13 = null;
   }

   void fn_3(ModulesHelper_17 var1) {
      if (var1 == this.field_2) {
         this.field_9.clear();
      }

      if (var1 == this.field_3) {
         this.field_10.clear();
         this.field_18 = null;
      }

      if (var1 == this.field_5) {
         this.field_12 = null;
      }

      if (var1 == this.field_6) {
         this.field_16 = 0;
      }

      if (!this.fn_1()) {
         this.field_14 = null;
         this.field_11 = null;
         this.field_16 = 0;
      }

      if (!this.fn_1() && !this.field_3.enabled() && !this.field_7.enabled()) {
         this.fn_2();
      }
   }

   public static void fn_4(MinecraftClient var0, Entity var1) {
      if (field_1 != null && field_1.fn_1() && var1 instanceof LivingEntity var2 && var1 != var0.player && var2.isAlive() && !var2.isSpectator()) {
         if (field_1.field_13 != var0.world) {
            field_1.fn_2();
            field_1.field_13 = var0.world;
         }

         field_1.field_11 = new TargetTickHurtRecord(
            var2,
            var0.player.age,
            var2.hurtTime,
            var2.getHealth() + var2.getAbsorptionAmount(),
            var0.player.fallDistance > 0.0
               && !var0.player.isOnGround()
               && !var0.player.isSprinting()
               && !var0.player.isTouchingWater()
               && !var0.player.isClimbing()
         );
      }
   }

   static boolean fn_5() {
      return field_1 != null && field_1.field_5.enabled();
   }

   static void fn_6(LivingEntity var0) {
      if (fn_5()) {
         MinecraftClient var1 = MinecraftClient.getInstance();
         if (var1.player != null && var1.world == var0.getEntityWorld()) {
            if (field_1.field_13 != var1.world) {
               field_1.fn_2();
               field_1.field_13 = var1.world;
            }

            field_1.field_12 = new PosTickHeightRecord(var0.getEntityPos(), var1.player.age, var0.getHeight());
         }
      }
   }

   public static int fn_7() {
      return field_1 == null ? 0 : field_1.field_16;
   }

   public static boolean fn_8() {
      return field_1 != null && field_1.field_12 != null;
   }

   void fn_9(MinecraftClient var1) {
      if (this.field_13 != var1.world || var1.player == null || var1.player.age < this.field_17) {
         if (this.field_13 != null) {
            this.fn_2();
         }

         if (var1.player == null || var1.world == null) {
            return;
         }
      }

      if (this.fn_1() || this.field_3.enabled() || this.field_7.enabled()) {
         this.field_13 = var1.world;
         this.field_17 = var1.player.age;
         if (!var1.player.isAlive()) {
            this.fn_2();
         } else {
            if (this.field_11 != null) {
               LivingEntity var2 = this.field_11.target();
               if (this.field_17 - this.field_11.tick() > 9 || var2.getEntityWorld() != this.field_13) {
                  this.field_11 = null;
               } else if (var2.hurtTime > this.field_11.hurt() || var2.getHealth() + var2.getAbsorptionAmount() < this.field_11.hp()) {
                  KnifeModule.fn_4();
                  HitToneGroup.fn_5(var2, this.field_11.critical());
                  WingsGroup.fn_4(var2, this.field_11.hp() - var2.getHealth() - var2.getAbsorptionAmount(), this.field_11.critical());
                  this.field_16 = this.field_14 == var2 && this.field_17 - this.field_15 <= this.comboWindow.get() ? this.field_16 + 1 : 1;
                  this.field_14 = var2;
                  this.field_15 = this.field_17;
                  this.field_11 = null;
                  if (this.field_2.enabled()) {
                     while (this.field_9.size() >= 6) {
                        this.field_9.removeFirst();
                     }

                     this.field_9.addLast(new PosTickHeightRecord(this.field_14.getEntityPos(), this.field_17, this.field_14.getHeight()));
                  }
               }
            }

            if (this.field_14 != null) {
               if (this.field_17 - this.field_15 > this.comboWindow.get()) {
                  this.field_16 = 0;
               }

               if (!this.field_14.isDead() && !(this.field_14.getHealth() <= 0.0F)) {
                  if (this.field_14.isRemoved() || this.field_17 - this.field_15 > Math.max(40.0, this.comboWindow.get())) {
                     this.field_14 = null;
                  }
               } else {
                  if (!(this.field_14 instanceof PlayerEntity) && this.field_17 - this.field_15 <= 20) {
                     WingsGroup.fn_6(this.field_14);
                  }

                  this.field_14 = null;
               }
            }

            if (this.field_17 - this.field_15 > this.comboWindow.get()) {
               this.field_16 = 0;
            }

            if (this.field_12 != null && this.field_17 - this.field_12.tick() >= this.liftTicks.get()) {
               this.field_12 = null;
            }

            while (!this.field_9.isEmpty() && this.field_17 - this.field_9.getFirst().tick() >= this.effectTicks.get()) {
               this.field_9.removeFirst();
            }

            this.field_10.values().removeIf(var1x -> this.field_17 - var1x >= this.trailTicks.get());
            if (this.field_3.enabled() && var1.player.isOnGround() && GuiManager.field_13) {
               BlockPos var4 = var1.player.getBlockPos();
               if (!var4.equals(this.field_18)) {
                  if (this.field_18 != null && this.field_18.getSquaredDistance(var4) <= 16.0) {
                     Direction var3 = var1.player.getHorizontalFacing().rotateYClockwise();
                     this.fn_10(this.field_18);
                     if (this.trailSides.get()) {
                        this.fn_10(this.field_18.offset(var3));
                        this.fn_10(this.field_18.offset(var3.getOpposite()));
                     }
                  }

                  this.field_18 = var4;
               }
            } else {
               this.field_18 = null;
            }
         }
      }
   }

   void fn_10(BlockPos var1) {
      if (this.field_13.isChunkLoaded(var1) && this.field_13.isAir(var1) && this.field_13.getBlockState(var1.down()).isSolidBlock(this.field_13, var1.down())) {
         if (this.field_10.size() > 120) {
            this.field_10.remove(this.field_10.keySet().iterator().next());
         }

         this.field_10.put(var1, this.field_17);
      }
   }

   LivingEntity fn_11(MinecraftClient var1) {
      if (!this.field_4.enabled()) {
         return null;
      } else if (this.field_14 != null && this.field_17 - this.field_15 < 30 && this.field_14.isAlive() && var1.player.canSee(this.field_14)) {
         return this.field_14;
      } else {
         return this.showOnAim.get()
               && var1.crosshairTarget instanceof EntityHitResult var3
               && var3.getEntity() instanceof LivingEntity var2
               && var2.isAlive()
               && !var2.isSpectator()
               && var2 != var1.player
               && var1.player.canSee(var2)
            ? var2
            : null;
      }
   }

   void fn_12(Render2DEvent var1) {
      Render3DEvent var2 = var1.context();
      MinecraftClient var3 = MinecraftClient.getInstance();
      if (var3.player != null
         && var3.world != null
         && this.field_13 == var3.world
         && var2.matrixStack() != null
         && !var3.options.hudHidden
         && GuiManager.field_13) {
         LivingEntity var4 = this.fn_11(var3);
         if (var4 != null || !this.field_9.isEmpty() || this.field_12 != null || !this.field_10.isEmpty()) {
            Matrix4f var5 = new Matrix4f(RenderPassExecutor.field_2);
            boolean var6 = RenderPassExecutor.field_1;
            RenderPassExecutor.field_2.set(var2.projectionMatrix());
            RenderPassExecutor.field_1 = true;

            try {
               this.field_8.begin();
               ShapeRenderer var7 = new ShapeRenderer(this.field_8, var2.camera());
               float var8 = var2.tickCounter().getTickProgress(false);
               double var9 = this.field_17 + var8;
               this.field_10.forEach((var4x, var5x) -> this.fn_13(var7, var4x, Math.clamp((var9 - var5x.intValue()) / this.trailTicks.get(), 0.0, 1.0)));

               for (PosTickHeightRecord var12 : this.field_9) {
                  this.fn_14(var7, var12, Math.clamp((var9 - var12.tick()) / this.effectTicks.get(), 0.0, 1.0));
               }

               if (var4 != null) {
                  this.fn_15(var7, var4.getLerpedPos(var8).add(0.0, var4.getHeight() * 0.5, 0.0), var9 * 0.105 * this.orbitSpeed.get());
               }

               if (this.field_12 != null) {
                  this.fn_16(var7, this.field_12, Math.clamp((var9 - this.field_12.tick()) / this.liftTicks.get(), 0.0, 1.0));
               }

               this.field_8.render(var2.matrixStack(), 1.2F);
            } finally {
               RenderPassExecutor.field_2.set(var5);
               RenderPassExecutor.field_1 = var6;
            }
         }
      }
   }

   void fn_13(ShapeRenderer var1, BlockPos var2, double var3) {
      double var5 = var2.getX();
      double var7 = var2.getY() + 0.022;
      double var9 = var2.getZ();
      double var11 = 0.018 + var3 * var3 * 0.21;
      int var13 = (int)((this.tileColor.get() >>> 24) * (1.0 - var3));

      int var14 = switch (Math.floorMod(var2.getX() + var2.getZ(), 3)) {
         case 1 -> this.impactColor.get();
         case 2 -> -9771537;
         default -> this.tileColor.get();
      };
      this.field_8.horizontalQuad(var5 + var11, var7, var9 + var11, var5 + 1.0 - var11, var9 + 1.0 - var11, ShapeRenderer.fn_1(var14, var13 / 2));
      Vec3d var15 = new Vec3d(var5 + var11, var7, var9 + var11);
      Vec3d var16 = new Vec3d(var5 + var11, var7, var9 + 1.0 - var11);
      Vec3d var17 = new Vec3d(var5 + 1.0 - var11, var7, var9 + 1.0 - var11);
      Vec3d var18 = new Vec3d(var5 + 1.0 - var11, var7, var9 + var11);
      TextFormatUtil var19 = ShapeRenderer.fn_1(16774655, var13);
      var1.stroke(var15, var16, 0.017, 0.017, var19, var19);
      var1.stroke(var16, var17, 0.017, 0.017, var19, var19);
      var1.stroke(var17, var18, 0.017, 0.017, var19, var19);
      var1.stroke(var18, var15, 0.017, 0.017, var19, var19);
      if (var13 > 0) {
         var1.glint(var16.add(0.0, 0.36 * var3, 0.0), 0.12, var14, var13);
      }
   }

   void fn_14(ShapeRenderer var1, PosTickHeightRecord var2, double var3) {
      int var5 = this.impactColor.get();
      int var6 = (int)((var5 >>> 24) * (1.0 - var3));
      if (this.shockwave.get()) {
         var1.ring(var2.pos().add(0.0, 0.06, 0.0), 0.3 + 1.8 * (1.0 - Math.pow(1.0 - var3, 3.0)), 0.12, var5, var6, var3 * 7.0);
      }

      Vec3d var7 = null;

      for (int var8 = 0; var8 <= 52; var8++) {
         double var9 = var8 / 52.0;
         double var11 = var3 * 8.0 + var9 * (Math.PI * 2) * 1.45;
         double var13 = 0.54 + 0.48 * var3;
         Vec3d var15 = var2.pos().add(var13 * Math.cos(var11), var2.height() * (0.08 + 0.93 * var9) + var3 * 0.28, var13 * Math.sin(var11));
         if (var7 != null) {
            double var16 = 0.044 * (0.08 + Math.sin(var9 * Math.PI));
            TextFormatUtil var18 = ShapeRenderer.fn_1(var5, var6 / 5);

            for (int var19 = 3; var19 > 0; var19--) {
               var1.stroke(var7, var15, var16 * var19, var16 * var19, var18, var18);
            }

            TextFormatUtil var22 = ShapeRenderer.fn_1(16774655, var6);
            var1.stroke(var7, var15, var16 * 0.55, var16 * 0.55, var22, var22);
         }

         if (var8 % 5 == 0) {
            var1.glint(var15, 0.13, var5, var6);
         }

         var7 = var15;
      }

      for (int var20 = 0; var20 < 14; var20++) {
         Vec3d var21 = new Vec3d(Math.cos(var20 * 2.4), Math.sin(var20 * 7.2) * 0.99 + 0.31, Math.sin(var20 * 2.4));
         Vec3d var10 = var2.pos().add(0.0, var2.height() * 0.55, 0.0).add(var21.multiply(0.3 + var3 * 1.35)).add(0.0, -var3 * var3 * 0.75, 0.0);
         var1.stroke(var10, var10.subtract(var21.multiply(0.28)), 0.021, 0.0, ShapeRenderer.fn_1(16775932, var6), ShapeRenderer.fn_1(var5, 0));
         var1.glint(var10, 0.12, var5, var6);
      }
   }

   void fn_15(ShapeRenderer var1, Vec3d var2, double var3) {
      for (int var5 = 0; var5 < 4; var5++) {
         double var6 = var3 + var5 * Math.PI / 2.0;
         Vec3d var8 = var2.add(0.91 * Math.cos(var6), 0.28 * Math.sin(var6 * 2.0 + var3), 0.91 * Math.sin(var6));
         double var9 = 0.167 * Math.cos(var6 * 2.37);
         int var11 = var5 % 2 == 1 ? -15618402 : this.starColor.get();
         int var12 = this.starColor.get() >>> 24;
         var1.haze(var8, 0.32, var11, var12 / 2);
         TextFormatUtil var13 = ShapeRenderer.fn_1(16774318, var12);
         TextFormatUtil var14 = ShapeRenderer.fn_1(var11, var12);
         TextFormatUtil var15 = ShapeRenderer.fn_1(16776940, var12);

         for (int var16 = 0; var16 < 20; var16++) {
            double var17 = var16 * (Math.PI * 2) / 20.0;
            double var19 = (var16 + 1) * (Math.PI * 2) / 20.0;
            Vec3d var21 = var1.plane(var8, var9 * Math.cos(var17), 0.17 * Math.sin(var17));
            Vec3d var22 = var1.plane(var8, var9 * Math.cos(var19), 0.17 * Math.sin(var19));
            var1.tri(var8, var21, var22, var14, var14, var14);
            var1.stroke(var21, var22, 0.009, 0.009, var13, var13);
         }

         for (int var25 = 0; var25 < 10; var25++) {
            double var26 = var25 * Math.PI / 5.0 + (Math.PI / 2);
            double var27 = var26 + (Math.PI / 5);
            double var28 = var25 % 2 == 0 ? 0.7 : 0.29;
            double var23 = 0.99 - var28;
            var1.tri(
               var8,
               var1.plane(var8, var28 * var9 * Math.cos(var26), var28 * 0.17 * Math.sin(var26)),
               var1.plane(var8, var23 * var9 * Math.cos(var27), var23 * 0.17 * Math.sin(var27)),
               var15,
               var15,
               var15
            );
         }
      }
   }

   void fn_16(ShapeRenderer var1, PosTickHeightRecord var2, double var3) {
      int var5 = this.wingColor.get();
      int var6 = (int)((var5 >>> 24) * Math.min(1.0, 3.2 * (1.0 - var3)));
      Vec3d var7 = var2.pos().add(0.0, var2.height() * 0.67 + 1.55 * var3, 0.0);
      if (this.halo.get()) {
         var1.ring(var7.add(0.0, 0.9, 0.0), 0.48, 0.064, var5, var6, 6.0 * var3);
      }

      var1.ring(var2.pos().add(0.0, 0.04, 0.0), 0.35 + var3 * 1.63, 0.13, var5, var6, 6.0 * var3);
      TextFormatUtil var8 = ShapeRenderer.fn_1(16777197, var6);
      TextFormatUtil var9 = ShapeRenderer.fn_1(var5, var6);

      for (int var10 = -1; var10 <= 1; var10 += 2) {
         double var11 = 0.2 * Math.cos(var3 * (Math.PI * 2) * 1.55);

         for (int var13 = 11; var13 >= 0; var13--) {
            double var14 = var13 / 11.0;
            Vec3d var16 = var1.plane(var7, var10 * (0.09 + 0.95 * var14), var14 * 0.57 + var11 * var14);
            Vec3d var17 = var1.plane(var7, var10 * (0.3 + var14 * 1.58), -1.0 + 0.98 * var14 + 0.51 * var14 * var14 + var11 * 2.0);
            var1.stroke(var16, var17, 0.123, 0.015, var9, var8);
            var1.stroke(var16.lerp(var17, 0.27), var17, 0.083, 0.01, var8, var8);
            if (var13 % 3 == 0) {
               var1.glint(var17, 0.14, var5, var6);
            }
         }
      }
   }

   void fn_17(HudRenderEvent var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.player != null && var2.world == this.field_13 && (this.field_6.enabled() || this.field_7.enabled())) {
         DrawContext var3 = var1.context();
         float var4 = var3.getScaledWindowWidth() * 0.5F;

         try (GuiCanvas var5 = new GuiCanvas(var3)) {
            if (this.field_6.enabled()) {
               float var6 = var2.player.getAttackCooldownProgress(var1.tickDelta());
               String var7 = GuiManager.fn_3("Combo ", "Chuỗi ") + this.field_16 + "   ·   " + Math.round(var6 * 100.0F) + "%";
               if (this.shieldCooldown.get() && var2.player.getItemCooldownManager().isCoolingDown(Items.SHIELD.getDefaultStack())) {
                  var7 = var7 + GuiManager.fn_3("   Shield locked", "   Khiên đang hồi");
               }

               float var8 = GuiCanvas.fn_7(var7, 9.0F) + 22.0F;
               var5.round(var4 - var8 / 2.0F, 6.0F, var8, 19.0F, 7.0F, -519171038);
               var5.center(var7, var4, 14.5F, 9.0F, -722945);
               var5.round(var4 - var8 / 2.0F + 7.0F, 21.0F, (var8 - 14.0F) * var6, 1.7F, 0.85F, this.meterColor.get());
            }

            if (this.field_7.enabled()) {
               List<EquipmentSlot> var20 = List.of(EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET);
               int var21 = 0;
               int var22 = 0;

               for (EquipmentSlot var10 : var20) {
                  ItemStack var11 = var2.player.getEquippedStack(var10);
                  int var12 = var21++;
                  if (var11.isDamageable()) {
                     int var13 = (int)Math.ceil(100.0 * (var11.getMaxDamage() - var11.getDamage()) / var11.getMaxDamage());
                     boolean var14 = var13 <= this.armorPercent.get();
                     if (this.showAllGear.get() || var14) {
                        float var15 = var3.getScaledWindowWidth() - 83;
                        float var16 = var3.getScaledWindowHeight() - 52 - var22++ * 17;
                        var5.panel(var15, var16, 77.0F, 16.0F, 5.0F, var14 ? -6734766 : -13417644, -418310880);

                        String var17 = switch (var12) {
                           case 0 -> GuiManager.fn_3("Helm", "Mũ");
                           case 1 -> GuiManager.fn_3("Chest", "Áo");
                           case 2 -> GuiManager.fn_3("Legs", "Quần");
                           default -> GuiManager.fn_3("Boots", "Giày");
                        };
                        var5.text(var17, var15 + 6.0F, var16 + 8.0F, 9.0F, -656641);
                        var5.right(var13 + "%", var15 + 70.0F, var16 + 8.0F, 9.0F, var14 ? -32878 : -9048886);
                     }
                  }
               }
            }
         }
      }
   }
}
