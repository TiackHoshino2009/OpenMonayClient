package dev.monayclient.modules;

import dev.monayclient.MonayClient;
import dev.monayclient.event.LifecycleHooks;
import dev.monayclient.event.Render2DEvent;
import dev.monayclient.format.TextFormatUtil;
import dev.monayclient.gui.GuiManager;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.module.ModuleManager;
import dev.monayclient.render.ShapeRenderer;
import dev.monayclient.render.WorldDrawSession;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;

public final class WingsGroup extends Module {
   private static final Setting<NonePhoenixEnum> wings = Settings.enumValue("Wings", NonePhoenixEnum.Phoenix);
   private static final Setting<NoneSunEnum> haloStyle = Settings.enumValue("HaloStyle", NoneSunEnum.Sun);
   private static final Setting<Boolean> goldCrown = Settings.bool("GoldCrown", true);
   private static final Setting<Boolean> lightRibbon = Settings.bool("LightRibbon", true);
   private static final Setting<Boolean> sparkles = Settings.bool("Sparkles", true);
   private static final Setting<Double> iceRadius = Settings.number("IceRadius", 1.0, 6.0, 3.0, 1.0);
   private static final Setting<ThunderHelixEnum> killStyle = Settings.enumValue("KillStyle", ThunderHelixEnum.Eclipse);
   private static final Setting<Double> killTicks = Settings.number("KillTicks", 14.0, 64.0, 36.0, 1.0);
   private static final Setting<Double> killScale = Settings.number("KillScale", 0.5, 1.8, 1.0, 0.1);
   private static final Setting<Boolean> playerKillsOnly = Settings.bool("PlayerKillsOnly", true);
   private static final Setting<Boolean> killSparks = Settings.bool("KillSparks", true);
   private static final Setting<Integer> killAccentColor = Settings.color("KillAccentColor", -10097153);
   public static final WingsGroup field_1 = new WingsGroup("Aurora", 0);
   public static final WingsGroup field_2 = new WingsGroup("FrostSpread", -9641985, iceRadius);
   public static final WingsGroup field_3 = new WingsGroup("DamageNumbers", -29840);
   public static final WingsGroup field_4 = new WingsGroup("KillEffect", -18376, killStyle, killAccentColor, killTicks, killScale, playerKillsOnly, killSparks);
   public static final WingsGroup field_5 = new WingsGroup("TotemGhost", -9699396);
   public static final WingsGroup field_6 = new WingsGroup("PearlTrail", -6452993);
   public static final WingsGroup field_7 = new WingsGroup("CritWave", -21936);
   public static final WingsGroup field_8 = new WingsGroup("JumpCircles", -10223651);
   public static final WingsGroup field_9 = new WingsGroup("CustomAccessories", 0, wings, haloStyle, goldCrown, lightRibbon, sparkles);
   static final List<WingsGroup> field_10 = List.of(field_1, field_2, field_3, field_4, field_5, field_6, field_7, field_8, field_9);
   private final Setting<Integer> effectColor;
   private final List<Setting<?>> field_11 = new ArrayList<>();
   private static final Deque<IdPosStartRecord> field_12 = new ArrayDeque<>();
   private static final Map<Integer, Deque<PosTimeRecord>> field_13 = new HashMap<>();
   private static final Map<BlockPos, Integer> field_14 = new LinkedHashMap<>();
   private static Object field_15;
   private static Vec3d field_16;
   private static boolean field_17;
   private static int field_18;
   private static BlockPos field_19;
   private static int field_20;

   private WingsGroup(String var1, int var2, Setting<?>... var3) {
      super(var1, ModuleCategory.RENDER);
      this.effectColor = Settings.color("EffectColor", var2);
      if (var2 != 0) {
         this.field_11.add(this.effectColor);
      }

      Collections.addAll(this.field_11, var3);
   }

   @Override
   public List<Setting<?>> settings() {
      return this.field_11;
   }

   public static void registerModules(ModuleManager var0) {
      field_10.forEach(var0::register);
      MonayClient.TICKS.register(WingsGroup::fn_7);
      LifecycleHooks.field_2.register(WingsGroup::fn_8);
   }

   @Override
   protected void onDisable() {
      field_12.removeIf(var1 -> var1.id() == this);
      if (this == field_6) {
         field_13.clear();
      }

      if (this == field_2) {
         field_14.clear();
         field_19 = null;
      }
   }

   public static boolean fn_1(MinecraftClient var0) {
      if (var0.world != null && field_1.enabled()) {
         long var1 = Math.floorMod(var0.world.getTimeOfDay(), 24000L);
         return var1 > 12500L && var1 < 23500L;
      } else {
         return false;
      }
   }

   private static void fn_2(WingsGroup var0, Vec3d var1, int var2, String var3) {
      if (var0.enabled()) {
         if (field_12.size() >= 48) {
            field_12.removeFirst();
         }

         field_12.addLast(new IdPosStartRecord(var0, var1, field_18, var2, var3));
      }
   }

   static boolean fn_3() {
      return field_3.enabled() || field_4.enabled() || field_7.enabled();
   }

   static void fn_4(Entity var0, float var1, boolean var2) {
      if (var1 > 0.01) {
         fn_2(field_3, var0.getEntityPos().add(0.0, var0.getHeight() + 0.22, 0.0), 26, String.format(Locale.ROOT, "-%.1f", var1));
      }

      if (var2) {
         fn_2(field_7, var0.getEntityPos().add(0.0, 0.2, 0.0), 14, "");
      }
   }

   public static void fn_5(Entity var0) {
      if (var0 != null) {
         fn_2(field_5, var0.getEntityPos(), 38, "");
      }
   }

   static void fn_6(Entity var0) {
      if (field_4.enabled() && (!playerKillsOnly.get() || var0 instanceof PlayerEntity)) {
         while (field_12.stream().filter(var0x -> var0x.id() == field_4).count() >= 4L) {
            Iterator<IdPosStartRecord> var1 = field_12.iterator();

            while (var1.hasNext()) {
               if (var1.next().id() == field_4) {
                  var1.remove();
                  break;
               }
            }
         }

         fn_2(field_4, var0.getEntityPos(), killTicks.get().intValue(), "");
      }
   }

   private static void fn_7(MinecraftClient var0) {
      ClientPlayerEntity var1 = var0.player;
      if (var0.world != field_15 || var1 == null || field_18 > var1.age) {
         field_15 = var0.world;
         field_17 = false;
         field_12.clear();
         field_13.clear();
         field_14.clear();
         field_16 = null;
         field_19 = null;
         field_18 = 0;
      }

      if (var1 != null && var0.world != null) {
         field_18 = var1.age;
         if (field_17 && !var1.isOnGround() && field_16 != null && var1.getVelocity().y > 0.0 && var1.getEntityPos().squaredDistanceTo(field_16) < 2.0) {
            fn_2(field_8, field_16.add(0.0, 0.045, 0.0), 32, "");
         }

         field_17 = var1.isOnGround();
         field_16 = var1.getEntityPos();
         field_12.removeIf(var0x -> field_18 - var0x.start() >= var0x.time());
         if (field_2.enabled()) {
            if (field_19 == null || !field_19.equals(var1.getBlockPos())) {
               field_19 = var1.getBlockPos();
               field_20 = field_18;
            }

            if (field_17 && field_18 % 3 == 0) {
               int var2 = (int)Math.min(iceRadius.get(), (field_18 - field_20) * 0.14 + 1.0);

               for (int var3 = -var2; var3 <= var2; var3++) {
                  for (int var4 = -var2; var4 <= var2; var4++) {
                     if (var3 * var3 + var4 * var4 <= var2 * var2) {
                        BlockPos var5 = field_19.add(var3, 0, var4);
                        if (var0.world.isAir(var5) && var0.world.getBlockState(var5.down()).isSideSolidFullSquare(var0.world, var5.down(), Direction.UP)) {
                           field_14.put(var5, field_18);
                        }
                     }
                  }
               }
            }

            field_14.values().removeIf(var0x -> field_18 - var0x > 40);
         }

         if (field_6.enabled()) {
            int var6 = 0;

            for (Entity var8 : var0.world.getEntities()) {
               if (var8 instanceof EnderPearlEntity && var6++ < 24) {
                  Deque<PosTimeRecord> var9 = field_13.computeIfAbsent(var8.getId(), var0x -> new ArrayDeque<>());
                  var9.add(new PosTimeRecord(var8.getEntityPos(), field_18));
               }
            }

            field_13.values().removeIf(var0x -> {
               while (!var0x.isEmpty() && field_18 - var0x.peek().time() > 24) {
                  var0x.remove();
               }

               return var0x.isEmpty();
            });
         }
      }
   }

   private static void fn_8(Render2DEvent var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.player != null
         && field_15 == var1.world
         && var0.context().matrixStack() != null
         && !var1.options.hudHidden
         && (!field_12.isEmpty() || !field_14.isEmpty() || !field_13.isEmpty() || field_9.enabled())) {
         try (WorldDrawSession var2 = new WorldDrawSession(var0, true)) {
            double var3 = field_18 + var2.field_8;
            ShapeRenderer var5 = var2.field_6;

            for (IdPosStartRecord var7 : field_12) {
               fn_9(var2, var7, (var3 - var7.start()) / var7.time());
            }

            if (field_9.enabled() && (!var1.options.getPerspective().isFirstPerson() || var1.getCameraEntity() != var1.player) && !var1.player.isInvisible()) {
               fn_10(var5, var1, var3, var2.field_8);
            }

            for (Deque<PosTimeRecord> var21 : field_13.values()) {
               PosTimeRecord var8 = null;

               for (PosTimeRecord var10 : var21) {
                  if (var8 != null) {
                     double var11 = Math.max(0.0, 1.0 - (var3 - var10.time()) / 25.0);
                     int var13 = field_6.effectColor.get();
                     var5.stroke(
                        var8.pos(),
                        var10.pos(),
                        0.033 * var11,
                        0.046 * var11,
                        ShapeRenderer.fn_1(var13, (int)(125.0 * var11)),
                        ShapeRenderer.fn_1(var13, (int)(240.0 * var11))
                     );
                     if (var10.time() % 4 == 0) {
                        var5.glint(var10.pos(), 0.11 * var11, var13, 200);
                     }
                  }

                  var8 = var10;
               }
            }

            for (Entry var22 : field_14.entrySet()) {
               Vec3d var23 = Vec3d.ofBottomCenter((Vec3i)var22.getKey()).add(0.0, 0.014, 0.0);
               int var24 = field_2.effectColor.get();
               int var25 = (int)Math.max(0.0, 1.0 * (41.0 - (var3 - ((Integer)var22.getValue()).intValue())) * 3.0);
               TextFormatUtil var26 = ShapeRenderer.fn_1(var24, var25);
               TextFormatUtil var12 = ShapeRenderer.fn_1(16777215, var25 / 2);
               var5.face(
                  var23.add(-0.493, 0.0, -0.493),
                  var23.add(0.493, 0.0, -0.493),
                  var23.add(0.493, 0.0, 0.493),
                  var23.add(-0.493, 0.0, 0.493),
                  var26,
                  var12,
                  var26,
                  var12
               );

               for (int var27 = 0; var27 < 6; var27++) {
                  double var14 = Math.PI * var27 / 3.0 + (((BlockPos)var22.getKey()).getX() & 3) * 0.2;
                  Vec3d var16 = var23.add(0.38 * Math.cos(var14), 0.006, 0.38 * Math.sin(var14));
                  var5.stroke(var23, var16, 0.018, 0.006, ShapeRenderer.fn_1(16777215, var25 * 2), var26);
               }
            }
         }
      }
   }

   private static void fn_9(WorldDrawSession var0, IdPosStartRecord var1, double var2) {
      if (!(var2 < 0.0) && !(var2 >= 1.0)) {
         Vec3d var4 = var1.pos();
         ShapeRenderer var5 = var0.field_6;
         int var6 = var1.id().effectColor.get();
         int var7 = (int)(255.0 * (1.0 - var2 * var2));
         if (var1.id() == field_4) {
            if (GuiManager.field_13) {
               ModulesHelper_37.fn_1(var5, var4, killStyle.get(), var2, killScale.get(), var6, killAccentColor.get(), killSparks.get());
            }
         } else if (var1.id() == field_3) {
            var0.text(var4.add(0.15 * var2, var2, 0.0), var1.label(), var7 << 24 | var6 & 16777215, 0.034F, true, false, 0.0F, 0.0F);
         } else {
            if (var1.id() == field_5) {
               var4 = var4.add(0.0, var2 * 1.65, 0.0);
               TextFormatUtil var8 = ShapeRenderer.fn_1(var6, var7 / 2);
               double[][] var9 = new double[][]{
                  {0.0, 1.57, 0.48, 0.48},
                  {0.0, 0.97, 0.5, 0.72},
                  {-0.4, 1.0, 0.26, 0.68},
                  {0.4, 1.0, 0.26, 0.68},
                  {-0.14, 0.32, 0.24, 0.65},
                  {0.14, 0.32, 0.24, 0.65}
               };

               for (double[] var13 : var9) {
                  Vec3d var14 = var5.plane(var4, var13[0], var13[1]);
                  double var15 = var13[2] / 2.0;
                  double var17 = var13[3] / 2.0;
                  var5.face(
                     var5.plane(var14, -var15, -var17),
                     var5.plane(var14, var15, -var17),
                     var5.plane(var14, var15, var17),
                     var5.plane(var14, -var15, var17),
                     var8,
                     var8,
                     var8,
                     var8
                  );
               }

               for (int var28 : new int[]{-1, 1}) {
                  var5.glint(var5.plane(var4, var28 * 0.105, 1.59), 0.11, 16777157, var7);
               }
            }

            double var20 = 0.48 + Math.sqrt(var2) * (var1.id() == field_8 ? 0.98 : 1.85);
            var5.ring(var4, var20, 0.045, var6, var7, var2 * 6.28);
            if (var1.id() == field_8) {
               var5.ring(var4, var20 * 0.85, 0.012, 16774861, var7, -5.0 * var2);
               double var22 = var2 * 5.0;
               double var27 = var20 * 0.56;
               Vec3d var30 = new Vec3d(Math.cos(var22), 0.0, Math.sin(var22)).multiply(var27);
               Vec3d var31 = new Vec3d(-Math.sin(var22), 0.0, Math.cos(var22)).multiply(var27);
               double[][] var16 = new double[][]{
                  {-1.0, 0.7},
                  {-1.0, -0.7},
                  {-0.5, 0.0},
                  {0.0, -0.7},
                  {0.0, 0.7},
                  {0.0, 0.7},
                  {0.98, -0.7},
                  {0.18, -0.7},
                  {0.98, -0.7},
                  {0.18, 0.7},
                  {0.98, 0.7}
               };

               for (int var32 = 1; var32 < var16.length; var32++) {
                  if (var32 != 5 && var32 != 6) {
                     Vec3d var18 = var4.add(var30.multiply(var16[var32 - 1][0])).add(var31.multiply(var16[var32 - 1][1]));
                     Vec3d var19 = var4.add(var30.multiply(var16[var32][0])).add(var31.multiply(var16[var32][1]));
                     var5.stroke(var18, var19, 0.05, 0.05, ShapeRenderer.fn_1(var6, var7), ShapeRenderer.fn_1(16777215, var7));
                  }
               }
            } else if (var1.id() == field_7) {
               for (int var23 = 0; var23 < 18; var23++) {
                  double var25 = var23 * 2 * Math.PI / 18.0 + var2 * 0.6;
                  Vec3d var29 = var4.add(Math.cos(var25) * var20, 0.55 * Math.sin(Math.PI * var2) * (var23 % 3 + 1) * 0.4, Math.sin(var25) * var20);
                  var5.glint(var29, 0.17, var6, var7);
                  var5.stroke(var29, var29.add(0.0, -0.55 * var2, 0.0), 0.032, 0.002, ShapeRenderer.fn_1(var6, var7), ShapeRenderer.fn_1(var6, 0));
               }
            }
         }
      }
   }

   private static void fn_10(ShapeRenderer var0, MinecraftClient var1, double var2, float var4) {
      ClientPlayerEntity var5 = var1.player;
      Vec3d var6 = var5.getLerpedPos(var4);
      Vec3d var7 = Vec3d.fromPolar(0.0F, MathHelper.lerpAngleDegrees(var4, var5.lastBodyYaw, var5.bodyYaw) + 180.0F);
      Vec3d var8 = new Vec3d(-var7.z, 0.0, var7.x);
      Vec3d var9 = var6.add(0.0, var5.getHeight() * 0.64, 0.0).add(var7.multiply(0.21));
      int var10 = wings.get().ordinal();
      int var11 = new int[]{16764524, 16740920, 3272636, 16156637, 7964621, 16735863, 10679551, 16766812, 11634431, 16736391}[var10];
      TextFormatUtil var12 = ShapeRenderer.fn_1(16772520, 246);
      if (var10 > 0 && !DragonElytraModule.field_1.applies(var5)) {
         for (int var16 : new int[]{-1, 1}) {
            double var17 = 0.42 + 0.28 * Math.sin(0.17 * var2);
            Vec3d var19 = var8.multiply(var16 * Math.cos(var17)).add(var7.multiply(Math.sin(var17)));
            Vec3d var20 = var9.add(var8.multiply(var16 * 0.1));
            int var21 = new int[]{0, 12, 8, 16, 11, 7, 9, 13, 6, 10}[var10];
            Vec3d var22 = null;

            for (int var23 = 0; var23 <= var21; var23++) {
               double var24 = (double)var23 / var21;
               double var26 = 1.2 - var24 * 2.06;

               double var28 = switch (var10) {
                  case 1 -> 1.58 - 0.7 * var24;
                  case 2 -> 1.0 + 0.21 * Math.sin(Math.PI * var24 * 3.0);
                  case 3 -> 0.92 + 0.38 * Math.abs(Math.cos(Math.PI * var24 * 2.0));
                  case 4 -> 1.26 - 0.3 * var24;
                  case 5 -> 0.83 + 0.6 * var24;
                  case 6 -> 1.17 + 0.25 * (var23 % 2);
                  case 7 -> 1.28 - 0.42 * Math.abs(2.0 * var24 - 1.0);
                  case 8 -> 1.66 - 0.84 * var24;
                  default -> 1.04 + 0.21 * Math.cos(5.0 * var24 * Math.PI);
               };
               Vec3d var30 = var20.add(var19.multiply(Math.cos(var26) * var28))
                  .add(0.0, Math.sin(var26) * var28 * 0.82 + Math.sin(var2 * 0.1 + var24 * 3.0) * 0.07, 0.0);
               if (var22 != null) {
                  Vec3d var31 = var30.lerp(var22, 0.52).lerp(var20, var10 == 8 ? 0.32 : 0.18);
                  var0.tri(var20, var22, var31, ShapeRenderer.fn_1(var11, 45), ShapeRenderer.fn_1(var11, 214), ShapeRenderer.fn_1(var11, 125));
                  var0.tri(var20, var31, var30, ShapeRenderer.fn_1(var11, 45), ShapeRenderer.fn_1(var11, 125), ShapeRenderer.fn_1(var11, 208));
                  var0.stroke(var22, var31, 0.016, 0.004, var12, ShapeRenderer.fn_1(var11, 124));
               }

               var0.stroke(var20, var30, 0.023, 0.006, ShapeRenderer.fn_1(16773843, 205), ShapeRenderer.fn_1(var11, 235));
               if (var23 % 3 == 0) {
                  var0.glint(var30, 0.085, var11, 179);
               }

               var22 = var30;
            }
         }
      }

      Vec3d var32 = var6.add(0.0, var5.getHeight() + 0.24, 0.0);
      int var33 = haloStyle.get().ordinal();
      if (var33 > 0) {
         Vec3d var34 = var32.add(0.0, 0.21 + 0.04 * Math.sin(0.13 * var2), 0.0);
         var0.ring(var34, 0.32 + 0.022 * var33, 0.019, var11, 235, var2 * 0.03);
         if (var33 == 6 || var33 == 2) {
            var0.ring(var34.add(var33 == 2 ? 0.07 : 0.0, 0.04, 0.0), 0.29, 0.013, 16774862, 210, -0.08 * var2);
         }

         int var37 = var33 == 1 ? 12 : (var33 == 2 ? 1 : (var33 == 3 ? 3 : (var33 == 4 ? 8 : (var33 == 5 ? 5 : 16))));

         for (int var40 = 0; var40 < var37; var40++) {
            double var18 = var2 * 0.043 + var40 * Math.PI * 2.0 / var37;
            Vec3d var45 = var34.add(0.45 * Math.cos(var18), var33 == 3 ? 0.17 * Math.sin(var18) : 0.0, 0.45 * Math.sin(var18));
            if (var33 == 4 || var33 == 1) {
               var0.tri(var34, var45, var45.add(0.0, 0.14, 0.0), ShapeRenderer.fn_1(var11, 0), var12, ShapeRenderer.fn_1(var11, 65));
            }

            var0.glint(var45, var33 == 5 ? 0.14 : 0.064, 16768114, 229);
         }
      }

      if (goldCrown.get()) {
         var0.ring(var32, 0.29, 0.04, 16761660, 255, 0.0);

         for (int var35 = 0; var35 < 8; var35++) {
            double var38 = (Math.PI * 2) * var35 / 8.0;
            Vec3d var42 = var32.add(0.29 * Math.cos(var38 - 0.38), 0.0, 0.29 * Math.sin(var38 - 0.38));
            Vec3d var43 = var32.add(0.29 * Math.cos(var38 + 0.38), 0.0, 0.29 * Math.sin(var38 + 0.38));
            Vec3d var46 = var32.add(0.32 * Math.cos(var38), 0.12 + 0.055 * (var35 % 2), 0.32 * Math.sin(var38));
            var0.tri(var42, var43, var46, ShapeRenderer.fn_1(15899432, 255), var12, var12);
            var0.glint(var46, 0.043, 16775130, 185);
         }
      }

      if (lightRibbon.get() || sparkles.get()) {
         Vec3d var36 = null;

         for (int var39 = 0; var39 < 44; var39++) {
            double var41 = var2 * 0.097 + var39 * 0.21;
            Vec3d var44 = var6.add(0.64 * Math.cos(var41), 0.09 + var39 * 0.041, 0.64 * Math.sin(var41));
            if (lightRibbon.get() && var36 != null) {
               var0.stroke(var36, var44, 0.027, 0.026, ShapeRenderer.fn_1(var11, 4 * var39), var12);
            }

            if (sparkles.get() && var39 % 5 == 0) {
               var0.glint(var44, 0.09, 16775896, 195);
            }

            var36 = var44;
         }
      }
   }
}
