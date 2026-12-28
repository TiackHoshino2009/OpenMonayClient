package dev.monayclient.modules;

import dev.monayclient.MonayClient;
import dev.monayclient.event.LifecycleHooks;
import dev.monayclient.event.Render2DEvent;
import dev.monayclient.gui.GuiManager;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.module.ModuleManager;
import dev.monayclient.render.ShapeRenderer;
import dev.monayclient.render.WorldDrawSession;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.ArrayDeque;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.Vec3d;

public final class CometColorGroup extends Module {
   private static final Setting<Integer> cometColor = Settings.color("CometColor", -11141147);
   private static final Setting<Integer> cometTailColor = Settings.color("CometTailColor", -696833);
   private static final Setting<Integer> novaColor = Settings.color("NovaColor", -17328);
   private static final Setting<Double> cometTicks = Settings.number("CometTicks", 6.0, 42.0, 19.0, 1.0);
   private static final Setting<Double> cometWidth = Settings.number("CometWidth", 0.4, 2.0, 1.0, 0.1);
   private static final Setting<Double> novaSize = Settings.number("NovaSize", 0.5, 2.0, 1.0, 0.1);
   private static final Setting<Boolean> cometSparks = Settings.bool("CometSparks", true);
   private static final Setting<Boolean> duringFlight = Settings.bool("DuringFlight", true);
   private static final CometColorGroup field_1 = new CometColorGroup(
      "CometTrail", cometColor, cometTailColor, cometTicks, cometWidth, cometSparks, duringFlight
   );
   private static final CometColorGroup field_2 = new CometColorGroup("LandingNova", novaColor, novaSize);
   private final List<Setting<?>> field_3;
   private static final ArrayDeque<PosSideAgeRecord> field_4 = new ArrayDeque<>();
   private static final ArrayDeque<PosAgePowerRecord> field_5 = new ArrayDeque<>();
   private static Object field_6;
   private static Object field_7;
   private static int field_8;
   private static int field_9;
   private static Vec3d field_10;
   private static double field_11;

   private CometColorGroup(String var1, Setting<?>... var2) {
      super(var1, ModuleCategory.RENDER);
      this.field_3 = List.of(var2);
   }

   @Override
   public List<Setting<?>> settings() {
      return this.field_3;
   }

   public static void registerModules(ModuleManager var0) {
      var0.register(field_1);
      var0.register(field_2);
      MonayClient.TICKS.register(CometColorGroup::fn_2);
      LifecycleHooks.field_2.register(CometColorGroup::fn_4);
   }

   @Override
   protected void onDisable() {
      if (this == field_1) {
         field_4.clear();
      } else {
         field_5.clear();
      }

      if (!field_1.enabled() && !field_2.enabled()) {
         fn_1();
      }
   }

   private static void fn_1() {
      field_4.clear();
      field_5.clear();
      field_10 = null;
      field_9 = 0;
      field_8 = 0;
      field_7 = null;
      field_6 = null;
      field_11 = 0.0;
   }

   private static void fn_2(MinecraftClient var0) {
      if (field_1.enabled() || field_2.enabled()) {
         ClientPlayerEntity var1 = var0.player;
         if (var1 != null && var0.world != null && var1.isAlive() && GuiManager.field_13 && !var1.isInvisible() && !var1.isSpectator()) {
            Vec3d var2 = var1.getEntityPos();
            if (field_6 != var0.world || field_7 != var1 || field_8 > var1.age || field_10 != null && var2.squaredDistanceTo(field_10) > 64.0) {
               fn_1();
            }

            field_6 = var0.world;
            field_7 = var1;
            field_8 = var1.age;

            while (!field_4.isEmpty() && field_8 - field_4.getFirst().age() > cometTicks.get()) {
               field_4.removeFirst();
            }

            while (!field_5.isEmpty() && field_8 - field_5.getFirst().age() >= 18) {
               field_5.removeFirst();
            }

            if (field_10 == null) {
               field_10 = var2;
            } else {
               Vec3d var3 = var2.subtract(field_10);
               field_10 = var2;
               if (var1.isOnGround()) {
                  if (field_2.enabled() && field_9 >= 4 && field_11 > 0.12) {
                     if (field_5.size() >= 3) {
                        field_5.removeFirst();
                     }

                     field_5.add(new PosAgePowerRecord(var2.add(0.0, 0.045, 0.0), field_8, Math.clamp(0.67 + field_11 * 0.75, 0.7, 1.65)));
                  }

                  field_9 = 0;
                  field_11 = 0.0;
               } else if (!var1.isTouchingWater() && !var1.hasVehicle()) {
                  field_9++;
                  field_11 = Math.max(field_11, -var3.y);
               } else {
                  field_9 = 0;
                  field_11 = 0.0;
               }

               if (field_1.enabled() && (!var1.isGliding() || duringFlight.get()) && !(var3.lengthSquared() < 0.0025)) {
                  Vec3d var4 = Vec3d.fromPolar(0.0F, var1.bodyYaw + 90.0F);
                  double var5 = field_8 * 0.36;
                  Vec3d var7 = var2.add(0.0, var1.isGliding() ? 0.28 : 0.21 + 0.07 * Math.sin(var5), 0.0);
                  Vec3d var8 = var4.multiply((var1.isGliding() ? 0.84 : 0.32) + 0.09 * Math.cos(var5)).add(0.0, 0.13 * Math.sin(var5), 0.0);
                  field_4.add(new PosSideAgeRecord(var7, var8, field_8));
               }
            }
         } else {
            fn_1();
         }
      }
   }

   static int fn_3(int var0, int var1, double var2) {
      var2 = Math.clamp(var2, 0.0, 1.0);
      int var4 = 0;

      for (int var5 = 0; var5 <= 24; var5 += 8) {
         var4 |= (int)Math.round((var0 >>> var5 & 0xFF) * (1.0 - var2) + (var1 >>> var5 & 0xFF) * var2) << var5;
      }

      return var4;
   }

   private static void fn_4(Render2DEvent var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.player != null
         && var1.world == field_6
         && GuiManager.field_13
         && !var1.options.hudHidden
         && var0.context().matrixStack() != null
         && (!field_4.isEmpty() || !field_5.isEmpty())) {
         try (WorldDrawSession var2 = new WorldDrawSession(var0, true)) {
            double var3 = field_8 + var2.field_8;
            ShapeRenderer var5 = var2.field_6;

            for (PosAgePowerRecord var7 : field_5) {
               double var8 = Math.clamp((var3 - var7.age()) / 18.0, 0.0, 1.0);
               double var10 = (1.0 - Math.pow(1.0 - var8, 3.0)) * novaSize.get() * var7.power();
               int var12 = (int)((novaColor.get() >>> 24) * (1.0 - var8 * var8));
               var5.ring(var7.pos(), 0.15 + 1.44 * var10, 0.068, novaColor.get(), var12, var8 * 7.0);
               var5.ring(var7.pos(), 0.11 + 1.18 * var10, 0.031, -6554369, var12, -var8 * 9.0);

               for (int var13 = 0; var13 < 16; var13++) {
                  double var14 = var13 * Math.PI / 8.0;
                  double var16 = var10 * (1.14 + 0.24 * (var13 % 2));
                  double var18 = Math.sin(var8 * Math.PI) * (0.18 + 0.15 * (var13 % 3));
                  Vec3d var20 = var7.pos().add(var16 * Math.cos(var14), var18, var16 * Math.sin(var14));
                  var5.stroke(
                     var20,
                     var20.add(-0.13 * Math.cos(var14), -0.14, -0.13 * Math.sin(var14)),
                     0.021,
                     0.0,
                     ShapeRenderer.fn_1(16777197, var12),
                     ShapeRenderer.fn_1(novaColor.get(), 0)
                  );
                  var5.glint(var20, 0.073, novaColor.get(), var12);
               }
            }

            if (field_4.size() < 2) {
               return;
            }

            boolean var26 = var1.options.getPerspective().isFirstPerson() && var1.getCameraEntity() == var1.player;

            for (int var27 = -1; var27 <= 1; var27 += 2) {
               Vec3d var28 = null;
               double var9 = 0.0;
               int var11 = 0;
               int var29 = -10;

               for (PosSideAgeRecord var31 : field_4) {
                  double var15 = Math.clamp((var3 - var31.age()) / cometTicks.get(), 0.0, 1.0);
                  double var17 = 1.0 - var15;
                  Vec3d var19 = var31.pos().add(var31.side().multiply(var27)).add(0.0, var15 * 0.33, 0.0);
                  if (var31.age() == field_8) {
                     var19 = var19.add(var1.player.getLerpedPos(var2.field_8).subtract(var1.player.getEntityPos()));
                  }

                  if (var26 && var19.squaredDistanceTo(var2.field_9) < 1.45) {
                     var28 = null;
                  } else {
                     int var32 = fn_3(cometColor.get(), cometTailColor.get(), var27 == 1 ? var15 : 1.0 - var15);
                     int var21 = (int)((var32 >>> 24) * var17);
                     if (var28 != null && var31.age() - var29 <= 3) {
                        double var22 = cometWidth.get() * 0.056;
                        var5.stroke(
                           var28,
                           var19,
                           var22 * var9 * 2.4,
                           var22 * var17 * 2.4,
                           ShapeRenderer.fn_1(var11, (int)(var9 * 48.0)),
                           ShapeRenderer.fn_1(var32, var21 / 5)
                        );
                        var5.stroke(
                           var28, var19, var22 * var9, var22 * var17, ShapeRenderer.fn_1(var11, (int)((var11 >>> 24) * var9)), ShapeRenderer.fn_1(var32, var21)
                        );
                        var5.stroke(
                           var28,
                           var19,
                           var22 * var9 * 0.18,
                           var22 * var17 * 0.18,
                           ShapeRenderer.fn_1(16777215, (int)(var9 * 195.0)),
                           ShapeRenderer.fn_1(16777215, var21)
                        );
                     }

                     if (cometSparks.get() && var31.age() % 3 == 0) {
                        Vec3d var33 = var19.add(0.12 * Math.sin(var31.age()), 0.45 * var15, 0.11 * Math.cos(var31.age()));
                        var5.glint(var33, 0.115 * var17, var32, var21);
                        var5.haze(var33, 0.14 * var17, var32, var21 / 3);
                     }

                     var28 = var19;
                     var11 = var32;
                     var9 = var17;
                     var29 = var31.age();
                  }
               }
            }
         }
      }
   }
}
