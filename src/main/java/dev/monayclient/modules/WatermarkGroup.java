package dev.monayclient.modules;

import dev.monayclient.MonayClient;
import dev.monayclient.event.Events;
import dev.monayclient.event.LifecycleHooks;
import dev.monayclient.event.Render2DEvent;
import dev.monayclient.event.ServerConnectEvent;
import dev.monayclient.gui.GuiCanvas;
import dev.monayclient.gui.GuiManager;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.module.ModuleManager;
import dev.monayclient.render.WorldDrawSession;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.Arrays;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.DisconnectedScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;

public final class WatermarkGroup extends Module {
   final DqrHUDNoBounceEnum field_1;
   private final Map<String, Setting<?>> field_2 = new LinkedHashMap<>();
   private static final EnumMap<DqrHUDNoBounceEnum, WatermarkGroup> field_3 = new EnumMap<>(DqrHUDNoBounceEnum.class);
   private final ModulesHelper_24 field_4;
   private final ModulesHelper_3 field_5;
   private final ModulesHelper_28 field_6;
   private static ServerConnectEvent field_7;
   private static Screen field_8;
   private static int field_9;
   private static long field_10;
   private static final EnumSet<DqrHUDNoBounceEnum> field_11 = EnumSet.of(
      DqrHUDNoBounceEnum.CrateBuyer,
      DqrHUDNoBounceEnum.SilentHomeSetter,
      DqrHUDNoBounceEnum.AhSell,
      DqrHUDNoBounceEnum.SpawnerDropper,
      DqrHUDNoBounceEnum.AutoBoneOrder,
      DqrHUDNoBounceEnum.ShopBuyer,
      DqrHUDNoBounceEnum.AutoSell,
      DqrHUDNoBounceEnum.AuctionSniper,
      DqrHUDNoBounceEnum.AutoShulker,
      DqrHUDNoBounceEnum.LootYeeter
   );
   private static final EnumSet<DqrHUDNoBounceEnum> field_12 = EnumSet.of(
      DqrHUDNoBounceEnum.Macro198,
      DqrHUDNoBounceEnum.AnchorMacroV2,
      DqrHUDNoBounceEnum.CartTrap,
      DqrHUDNoBounceEnum.SafeCart,
      DqrHUDNoBounceEnum.AutoLava,
      DqrHUDNoBounceEnum.WalksyOptimizer
   );

   public int group() {
      return switch (this.category()) {
         case RENDER, HUD -> 3;
         case COMBAT -> 0;
         case MOVEMENT -> 1;
         default -> this.field_1 == DqrHUDNoBounceEnum.AutoReconnect ? 4 : 6;
      };
   }

   public boolean oneShot() {
      return field_11.contains(this.field_1);
   }

   private static ModuleCategory fn_1(DqrHUDNoBounceEnum var0) {
      return switch (var0) {
         case DqrHUD, NoBounce, DqrESP, Glow, Radium, FakeScoreboard, HideScoreboard -> ModuleCategory.RENDER;
         case Prevent, AutoTotemHit, Macro198, QuickStrike, WalksyOptimizer, AnchorMacroV2, AutoNethPot, StunSlam, SafeCart, CartTrap, AutoLava -> ModuleCategory.COMBAT;
         default -> ModuleCategory.MISC;
         case AntiAFK, LegitTridentFly -> ModuleCategory.MOVEMENT;
      };
   }

   static boolean fn_2(DqrHUDNoBounceEnum var0) {
      WatermarkGroup var1 = field_3.get(var0);
      return var1 != null && var1.enabled();
   }

   void add(Setting<?>... var1) {
      for (Setting var5 : var1) {
         if (this.field_2.putIfAbsent(var5.name(), var5) != null) {
            throw new IllegalStateException(var5.name());
         }
      }
   }

   int i(String var1) {
      return ((Number)this.field_2.get(var1).get()).intValue();
   }

   boolean yes(String var1) {
      return (Boolean)this.field_2.get(var1).get();
   }

   String str(String var1) {
      return this.field_2.get(var1).get().toString().strip();
   }

   double val(String var1) {
      return ((Number)this.field_2.get(var1).get()).doubleValue();
   }

   @Override
   public List<Setting<?>> settings() {
      return List.copyOf(this.field_2.values());
   }

   static Setting<Double> fn_3(String var0, int var1, int var2, int var3) {
      return Settings.number(var0, var1, var2, var3, 1.0);
   }

   WatermarkGroup(DqrHUDNoBounceEnum var1) {
      super(var1.name(), fn_1(var1));
      this.field_1 = var1;
      this.field_6 = this.oneShot() ? new ModulesHelper_28(this) : null;
      this.field_4 = this.category() == ModuleCategory.COMBAT && var1 != DqrHUDNoBounceEnum.Prevent ? new ModulesHelper_24(this) : null;
      this.field_5 = var1 != DqrHUDNoBounceEnum.AutoTreeFarmer && this.category() != ModuleCategory.MOVEMENT ? null : new ModulesHelper_3(this);
      switch (var1) {
         case DqrHUD:
            this.add(
               Settings.bool("Watermark", true),
               Settings.bool("Coordinates", true),
               Settings.bool("Latency", true),
               Settings.bool("ArmorStrip", true),
               Settings.bool("ModuleList", true),
               fn_3("ListLimit", 1, 20, 6),
               Settings.color("HudColor", -9507882)
            );
            break;
         case NoBounce:
            this.add(Settings.bool("CrystalsOnly", false));
            break;
         case DqrESP:
         case Glow:
            this.add(
               fn_3("Range", 4, 128, 48),
               Settings.bool("Players", true),
               Settings.bool("Items", var1 == DqrHUDNoBounceEnum.DqrESP),
               Settings.bool("Mobs", var1 == DqrHUDNoBounceEnum.Glow)
            );
            if (var1 == DqrHUDNoBounceEnum.DqrESP) {
               this.add(
                  Settings.bool("Tracers", true),
                  Settings.bool("HealthBar", true),
                  Settings.bool("Distance", true),
                  Settings.color("BoxColor", -10618667),
                  Settings.color("ItemColor", -12703)
               );
            }
            break;
         case Radium:
            this.add(
               Settings.color("FirstColor", -10684964),
               Settings.color("SecondColor", -27708),
               fn_3("CycleSeconds", 1, 20, 5),
               Settings.bool("Notifier", true),
               fn_3("GuiOpacity", 25, 100, 85)
            );
            break;
         case FakeScoreboard:
            this.add(
               Settings.string("BoardTitle", "MONAY"),
               Settings.string("BoardLines", "Money  14,320 | Shards  2.3K | Kills  503 | Region  Spawn"),
               Settings.color("TitleColor", -11666)
            );
            break;
         case AutoReconnect:
            this.add(fn_3("RetrySeconds", 3, 120, 10), fn_3("RetryLimit", 1, 5, 2));
      }
   }

   public static void registerModules(ModuleManager var0) {
      for (DqrHUDNoBounceEnum var4 : DqrHUDNoBounceEnum.values()) {
         WatermarkGroup var5 = new WatermarkGroup(var4);
         field_3.put(var4, var5);
         var0.register(var5);
      }

      if (ModulesHelper_23.fn_2().size() != 67) {
         throw new IllegalStateException("DQRKIS catalog mismatch");
      }

      LifecycleHooks.field_1.register(var0x -> fn_15(var0x.context()));
      LifecycleHooks.field_2.register(WatermarkGroup::fn_14);
      Events.SERVER_CONNECT.register(var0x -> {
         if (field_7 == null || !field_7.info().address.equalsIgnoreCase(var0x.info().address)) {
            field_9 = 0;
         }

         field_7 = var0x;
      });
      Events.GAME_JOIN.register(var0x -> {
         field_8 = null;
         field_10 = 0L;
      });
   }

   @Override
   protected void onEnable() {
      if (this.oneShot()) {
         for (DqrHUDNoBounceEnum var2 : field_11) {
            if (var2 != this.field_1) {
               field_3.get(var2).setEnabled(false);
            }
         }
      }

      if (field_12.contains(this.field_1)) {
         for (DqrHUDNoBounceEnum var4 : field_12) {
            if (var4 != this.field_1) {
               field_3.get(var4).setEnabled(false);
            }
         }
      }

      if (this.field_1 == DqrHUDNoBounceEnum.FakeScoreboard) {
         field_3.get(DqrHUDNoBounceEnum.HideScoreboard).setEnabled(false);
      }

      if (this.field_1 == DqrHUDNoBounceEnum.HideScoreboard) {
         field_3.get(DqrHUDNoBounceEnum.FakeScoreboard).setEnabled(false);
      }

      if (this.field_1 == DqrHUDNoBounceEnum.QuickStrike || this.field_1 == DqrHUDNoBounceEnum.StunSlam) {
         field_3.get(this.field_1 == DqrHUDNoBounceEnum.QuickStrike ? DqrHUDNoBounceEnum.StunSlam : DqrHUDNoBounceEnum.QuickStrike).setEnabled(false);
      }

      if (this.field_1 == DqrHUDNoBounceEnum.AutoReconnect) {
         field_9 = 0;
         field_8 = null;
      }

      if (this.field_6 != null) {
         this.field_6.reset();
      }
   }

   @Override
   protected void onDisable() {
      if (this.field_4 != null) {
         this.field_4.stop();
      }

      if (this.field_5 != null) {
         this.field_5.stop();
      }

      if (this.field_6 != null) {
         this.field_6.reset();
      }

      if (this.field_1 == DqrHUDNoBounceEnum.AutoReconnect) {
         field_8 = null;
         field_10 = 0L;
      }
   }

   public static boolean fn_4() {
      return fn_2(DqrHUDNoBounceEnum.AutoTreeFarmer) && field_3.get(DqrHUDNoBounceEnum.AutoTreeFarmer).field_5.active();
   }

   public static boolean fn_5() {
      return fn_2(DqrHUDNoBounceEnum.HideScoreboard) || fn_2(DqrHUDNoBounceEnum.FakeScoreboard);
   }

   public static int fn_6(int var0) {
      if (!fn_2(DqrHUDNoBounceEnum.Radium)) {
         return var0;
      }

      WatermarkGroup var1 = field_3.get(DqrHUDNoBounceEnum.Radium);
      float var2 = GuiManager.field_13 ? (float)(0.5 - 0.5 * Math.cos(System.nanoTime() * 6.283185307E-9 / var1.i("CycleSeconds"))) : 0.0F;
      return GuiCanvas.fn_6(var1.i("FirstColor"), var1.i("SecondColor"), var2);
   }

   public static boolean fn_7(ItemStack var0) {
      return fn_2(DqrHUDNoBounceEnum.NoBounce) && (!field_3.get(DqrHUDNoBounceEnum.NoBounce).yes("CrystalsOnly") || var0.isOf(Items.END_CRYSTAL));
   }

   private boolean fn_8(MinecraftClient var1, Entity var2) {
      if (var2 != null
         && var1.player != null
         && var1.world != null
         && var2 != var1.player
         && !var2.isRemoved()
         && var2.isAlive()
         && !var2.isSpectator()
         && !(var1.player.squaredDistanceTo(var2) > this.val("Range") * this.val("Range"))) {
         return var2 instanceof PlayerEntity
            ? this.yes("Players")
            : (var2 instanceof ItemEntity ? this.yes("Items") : var2 instanceof MobEntity && this.yes("Mobs"));
      } else {
         return false;
      }
   }

   public static boolean fn_9(Entity var0) {
      return fn_2(DqrHUDNoBounceEnum.Glow) && !StreamerModeGroup.fn_1() && field_3.get(DqrHUDNoBounceEnum.Glow).fn_8(MinecraftClient.getInstance(), var0);
   }

   public static void fn_10(Entity var0) {
      if (fn_2(DqrHUDNoBounceEnum.AutoTotemHit) && var0 instanceof PlayerEntity var1 && var1 != MinecraftClient.getInstance().player) {
         field_3.get(DqrHUDNoBounceEnum.AutoTotemHit).field_4.pop(var1);
      }
   }

   public static boolean fn_11(MinecraftClient var0) {
      if (ActivateKeyGroup.fn_18(var0) && !var0.player.isSneaking() && !AutoBuildModule.fn_4() && !AutoBaseMineModule.fn_4()) {
         BlockHitResult var1 = ModulesHelper_32.fn_7(var0);
         if (fn_2(DqrHUDNoBounceEnum.Prevent) && var1 != null) {
            BlockState var2 = var0.world.getBlockState(var1.getBlockPos());
            if (var2.isOf(Blocks.RESPAWN_ANCHOR)
               && (Integer)var2.get(RespawnAnchorBlock.CHARGES) > 0
               && (var0.player.getMainHandStack().isOf(Items.GLOWSTONE) || var0.player.getOffHandStack().isOf(Items.GLOWSTONE))) {
               return true;
            }
         }

         if (fn_2(DqrHUDNoBounceEnum.AutoTreeFarmer) && var1 != null && field_3.get(DqrHUDNoBounceEnum.AutoTreeFarmer).field_5.choose(var0, var1)) {
            return true;
         }

         for (DqrHUDNoBounceEnum var3 : field_12) {
            if (fn_2(var3) && field_3.get(var3).field_4.start(var0, var1)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   void note(MinecraftClient var1, String var2) {
      if (var1.player != null) {
         var1.player.sendMessage(Text.literal(GuiManager.fn_4(this) + " · " + var2), true);
      }
   }

   static boolean fn_12(MinecraftClient var0) {
      return var0.isWindowFocused() && GLFW.glfwGetKey(var0.getWindow().getHandle(), 342) == 1;
   }

   @Override
   public void tick(MinecraftClient var1) {
      if (this.field_1 == DqrHUDNoBounceEnum.AutoReconnect) {
         this.fn_13(var1);
      } else {
         if (this.field_6 != null) {
            this.field_6.tick(var1);
         }

         if (this.field_4 != null) {
            this.field_4.tick(var1);
         }

         if (this.field_5 != null) {
            this.field_5.tick(var1);
         }
      }
   }

   private void fn_13(MinecraftClient var1) {
      if (var1.player != null && var1.player.age > 1200) {
         field_9 = 0;
      }

      if (!(var1.currentScreen instanceof DisconnectedScreen var2 && field_7 != null && var1.world == null && field_9 < this.i("RetryLimit"))) {
         field_8 = null;
      } else if (var2 != field_8) {
         field_8 = var2;
         field_10 = System.nanoTime() + this.i("RetrySeconds") * 1000000000L;
      } else if (System.nanoTime() >= field_10) {
         field_9++;
         field_8 = null;
         ConnectScreen.connect(new TitleScreen(), var1, field_7.address(), field_7.info(), false, null);
      }
   }

   private static void fn_14(Render2DEvent var0) {
      if (fn_2(DqrHUDNoBounceEnum.DqrESP) && !StreamerModeGroup.fn_1()) {
         MinecraftClient var1 = MinecraftClient.getInstance();
         if (var1.player != null && var1.world != null && !var1.options.hudHidden && var0.context().matrixStack() != null) {
            WatermarkGroup var2 = field_3.get(DqrHUDNoBounceEnum.DqrESP);

            try (WorldDrawSession var3 = new WorldDrawSession(var0)) {
               int var4 = 96;
               Vec3d var5 = var3.field_9.add(Vec3d.fromPolar(var0.context().camera().getPitch(), var0.context().camera().getYaw()).multiply(0.13));

               for (Entity var7 : var1.world.getEntities()) {
                  if (var2.fn_8(var1, var7)) {
                     int var8 = RangeGroup.fn_3(var7) ? -8344577 : var2.i(var7 instanceof ItemEntity ? "ItemColor" : "BoxColor");
                     Box var9 = var7.getBoundingBox().offset(var7.getLerpedPos(var3.field_8).subtract(var7.getEntityPos()));
                     var3.box(var9, var8, 26);
                     if (var2.yes("Tracers")) {
                        var3.line(var5, var9.getCenter(), var8, 164);
                     }

                     if (var7 instanceof LivingEntity var10 && var2.yes("HealthBar")) {
                        Vec3d var11 = new Vec3d(var9.maxX + 0.06, var9.minY, var9.minZ);
                        double var12 = var9.getLengthY();
                        var3.line(var11, var11.add(0.0, var12, 0.0), -15528670, 230);
                        var3.line(
                           var11, var11.add(0.0, var12 * Math.clamp(var10.getHealth() / Math.max(1.0F, var10.getMaxHealth()), 0.0F, 1.0F), 0.0), -8848740, 255
                        );
                     }

                     if (var2.yes("Distance")) {
                        var3.text(
                           var9.getCenter().add(0.0, var9.getLengthY() * 0.5 + 0.22, 0.0),
                           Math.round(var1.player.distanceTo(var7)) + " m",
                           var8,
                           0.024F,
                           true,
                           false,
                           0.0F,
                           0.0F
                        );
                     }

                     if (--var4 == 0) {
                        break;
                     }
                  }
               }
            }
         }
      }
   }

   private static void fn_15(DrawContext var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.player != null && var1.world != null && !var1.options.hudHidden && !StreamerModeGroup.fn_1()) {
         ClientPlayerEntity var2 = var1.player;
         TextRenderer var3 = var1.textRenderer;
         int var4 = var0.getScaledWindowWidth();
         int var5 = var0.getScaledWindowHeight();
         int var6 = 6;
         if (fn_2(DqrHUDNoBounceEnum.DqrHUD)) {
            WatermarkGroup var7 = field_3.get(DqrHUDNoBounceEnum.DqrHUD);
            int var8 = var7.i("HudColor");
            String var9 = var7.yes("Watermark") ? "MONAY  •  " + var1.getCurrentFps() + " FPS" : "";
            PlayerListEntry var10 = var1.getNetworkHandler() == null ? null : var1.getNetworkHandler().getPlayerListEntry(var2.getUuid());
            if (var7.yes("Latency") && var10 != null) {
               var9 = var9 + "  " + var10.getLatency() + " ms";
            }

            if (!var9.isBlank()) {
               var0.fill(5, var6, 16 + var3.getWidth(var9), var6 + 16, -821619679);
               var0.fill(5, var6, 7, var6 + 16, var8);
               var0.drawText(var3, var9, 11, var6 + 4, var8, true);
               var6 += 19;
            }

            if (var7.yes("Coordinates")) {
               var0.drawText(var3, var2.getBlockPos().toShortString(), 7, var6, -1181953, true);
               var6 += 12;
            }

            if (var7.yes("ArmorStrip")) {
               int var11 = 6;

               for (EquipmentSlot var13 : List.of(EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET)) {
                  ItemStack var14 = var2.getEquippedStack(var13);
                  if (!var14.isEmpty()) {
                     var0.drawItem(var14, var11, var6);
                     var0.drawStackOverlay(var3, var14, var11, var6);
                  }

                  var11 += 18;
               }

               var6 += 20;
            }

            if (var7.yes("ModuleList")) {
               int var21 = 6;

               for (String var25 : MonayClient.MODULES
                  .all()
                  .stream()
                  .filter(Module::enabled)
                  .filter(var1x -> var1x != var7)
                  .map(GuiManager::fn_4)
                  .sorted(Comparator.<String>comparingInt(var1x -> var3.getWidth(var1x)).reversed())
                  .limit(var7.i("ListLimit"))
                  .toList()) {
                  int var27 = var4 - 9 - var3.getWidth(var25);
                  var0.fill(var27 - 5, var21, var4 - 3, var21 + 12, -1257827295);
                  var0.fill(var4 - 5, var21, var4 - 3, var21 + 12, var8);
                  var0.drawText(var3, var25, var27, var21 + 2, var8, true);
                  var21 += 13;
               }
            }
         }

         if (fn_2(DqrHUDNoBounceEnum.Radium) && field_3.get(DqrHUDNoBounceEnum.Radium).yes("Notifier")) {
            int var15 = field_3.get(DqrHUDNoBounceEnum.Radium).i("GuiOpacity") * 255 / 100;
            String var17 = "RADIUM  ·  " + MonayClient.MODULES.all().stream().filter(Module::enabled).count();
            var0.fill(5, var6, 16 + var3.getWidth(var17), var6 + 14, var15 << 24 | 660769);
            var0.drawText(var3, var17, 10, var6 + 3, fn_6(-1), true);
         }

         if (fn_2(DqrHUDNoBounceEnum.FakeScoreboard)) {
            WatermarkGroup var16 = field_3.get(DqrHUDNoBounceEnum.FakeScoreboard);
            String[] var18 = var16.str("BoardLines").split("\\|", 13);
            int var19 = Math.min(12, var18.length);
            int var20 = Math.min(
               var4 / 2,
               Math.max(92, Math.max(var3.getWidth(var16.str("BoardTitle")), Arrays.stream(var18).mapToInt(var1x -> var3.getWidth(var1x)).max().orElse(0)) + 14)
            );
            int var22 = var4 - var20 - 4;
            int var24 = (var5 - var19 * 12) / 2 - 9;
            var0.fill(var22, var24, var4 - 4, var24 + var19 * 12 + 18, -1240920037);
            var0.fill(var22, var24, var4 - 4, var24 + 15, -569041102);
            var0.drawText(var3, var3.trimToWidth(var16.str("BoardTitle"), var20 - 10), var22 + 5, var24 + 4, var16.i("TitleColor"), true);

            for (int var26 = 0; var26 < var19; var26++) {
               var0.drawText(var3, var3.trimToWidth(var18[var26].strip(), var20 - 10), var22 + 5, var24 + 18 + 12 * var26, -1641734, true);
            }
         }
      }
   }
}
