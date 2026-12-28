package dev.monayclient.modules;

import dev.monayclient.MonayClient;
import dev.monayclient.event.HudRenderEvent;
import dev.monayclient.event.LifecycleHooks;
import dev.monayclient.event.RotationOverrideEvent;
import dev.monayclient.gui.GuiCanvas;
import dev.monayclient.gui.GuiManager;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Locale;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.input.Input;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil.Type;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Direction.Axis;

public final class AutoBaseMineModule extends Module {
   private final Setting<SingleThreeByThreeEnum> pickArea = Settings.enumValue("PickArea", SingleThreeByThreeEnum.Single);
   private final Setting<Double> stopDurability = Settings.number("StopDurability", 1.0, 100.0, 10.0, 1.0);
   private final Setting<Double> mineDepth = Settings.number("MineDepth", 1.0, 64.0, 1.0, 1.0);
   private final Setting<Double> laneWidth = Settings.number("LaneWidth", 1.0, 3.0, 3.0, 1.0);
   private final Setting<Double> workTurn = Settings.number("WorkTurn", 5.0, 35.0, 10.0, 1.0);
   private final Setting<Double> breakInterval = Settings.number("BreakInterval", 1.0, 15.0, 2.0, 1.0);
   private final Setting<Boolean> mineWalk = Settings.bool("MineWalk", true);
   private final Setting<Boolean> workZone = Settings.bool("WorkZone", true);
   private final Setting<Boolean> avoidLiquids = Settings.bool("AvoidLiquids", true);
   private final ModulesHelper_30 field_1 = new ModulesHelper_30();
   private final ModulesHelper_20 field_2 = new ModulesHelper_20();
   private static AutoBaseMineModule field_3;
   private static KeyBinding field_4;
   private ClientWorld field_5;
   private ClientPlayerEntity field_6;
   private BlockPos field_7;
   private BlockPos field_8;
   private BlockPos field_9;
   private BlockPos field_10;
   private BlockPos field_11;
   private BlockPos field_12;
   private BlockPos field_13;
   private Direction field_14;
   private boolean field_15;
   private boolean field_16;
   private boolean field_17;
   private boolean field_18;
   private int field_19;
   private int field_20;
   private int field_21;
   private int field_22;
   private int field_23;
   private int field_24;
   private int field_25;
   private int field_26;
   private SingleThreeByThreeEnum field_27;
   private Item field_28;
   private ModulesHelper_22 field_29;
   private int field_30;
   private int field_31;
   private int field_32;
   private int field_33;
   private int field_34;
   private int field_35;
   private final ArrayDeque<BlockLayerLaneRecord> field_36 = new ArrayDeque<>();
   private BlockLayerLaneRecord field_37;
   private String field_38 = "";
   private double field_39;

   public static boolean fn_1() {
      return fn_4() && field_3.mineWalk.get();
   }

   public static void fn_2(Entity var0, RotationOverrideEvent var1) {
      if (fn_4() && var0 == field_3.field_6 && field_3.field_6 != null && field_3.field_5 == MinecraftClient.getInstance().world) {
         if (var1.yaw() == field_3.field_6.getYaw() && var1.pitch() == field_3.field_6.getPitch()) {
            field_3.field_2.render(field_3.field_6.age, var1);
         }
      }
   }

   public AutoBaseMineModule() {
      super("AutoBaseMine", ModuleCategory.MISC);
      field_3 = this;
   }

   public static void fn_3() {
      field_4 = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.monayclient.region", Type.KEYSYM, 66, MonayClient.KEYS));
      ClientTickEvents.END_CLIENT_TICK
         .register(
            (EndTick)var0 -> {
               while (field_4.wasPressed()) {
                  if (field_3 != null
                     && field_3.enabled()
                     && ActivateKeyGroup.fn_18(var0)
                     && !MinecraftClient.getInstance().isCtrlPressed()
                     && (field_3.keybind() < 0 || !field_4.matchesKey(new KeyInput(field_3.keybind(), 0, 0)))) {
                     field_3.fn_19(var0);
                  }
               }
            }
         );
      LifecycleHooks.field_1.register(AutoBaseMineModule::fn_9);
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(
         this.pickArea, this.mineWalk, this.mineDepth, this.laneWidth, this.workTurn, this.breakInterval, this.workZone, this.stopDurability, this.avoidLiquids
      );
   }

   public static boolean fn_4() {
      return field_3 != null && field_3.enabled() && field_3.field_15;
   }

   private static boolean fn_5(MinecraftClient var0) {
      return var0.player != null && var0.player.getMainHandStack().isIn(ItemTags.PICKAXES);
   }

   public static boolean fn_6(MinecraftClient var0) {
      return field_3 != null
         && field_3.enabled()
         && var0.player != null
         && (var0.player.getMainHandStack().isOf(Items.WOODEN_HOE) || field_3.field_17 && fn_5(var0));
   }

   static boolean fn_7() {
      return field_3 != null && field_3.enabled() && field_3.workZone.get() && (field_3.field_7 != null || field_3.field_8 != null);
   }

   static void fn_8(MinecraftClient var0, ModulesHelper_7 var1) {
      AutoBaseMineModule var2 = field_3;
      if (fn_7() && var2.field_5 == var0.world) {
         BlockPos var3 = var2.field_17 ? var2.field_12 : null;
         Box var4 = var2.field_9 != null ? new Box(var2.field_9).union(new Box(var2.field_10)) : new Box(var2.field_7 != null ? var2.field_7 : var2.field_8);
         if (var2.field_17 && var3 != null) {
            var4 = var4.union(new Box(var3.down(var2.field_24 - 1)));
         }

         var1.mine(
            var4, var2.field_17 ? var3 : (var2.field_11 == null ? var2.field_13 : var2.field_11), var2.field_1, var2.field_15, var2.field_17, var2.field_7
         );
      }
   }

   private static void fn_9(HudRenderEvent var0) {
      AutoBaseMineModule var1 = field_3;
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (fn_7() && var1.field_5 == var2.world && !AutoBuildModule.fn_4() && var1.field_7 != null && (fn_5(var2) || var1.field_15)) {
         String var3 = field_4.getBoundKeyLocalizedText().getString().toUpperCase(Locale.ROOT);
         int var4 = var1.field_15 ? -10814764 : -7351553;
         String var5;
         String var6;
         if (var1.field_15) {
            var5 = GuiManager.fn_3("Auto Base Mine  ·  Lane ", "Auto Base Mine  ·  Dải ")
               + var1.field_32
               + "/"
               + var1.field_29.field_3
               + GuiManager.fn_3("  ·  Layer ", "  ·  Tầng ")
               + var1.field_31
               + "/"
               + var1.field_29.field_4;
            var6 = var1.field_38 + "   " + var1.field_33 + "/" + var1.field_29.field_2.size() + GuiManager.fn_3("   ·   Use to pause", "   ·   Dùng để dừng");
         } else {
            if (!var1.field_17 && var1.field_9 == null) {
               return;
            }

            BlockPos var7 = var1.field_17 ? var1.field_12 : var1.field_8;
            if (var7 == null) {
               var7 = var1.field_7;
            }

            int var8 = var1.field_17 ? var1.field_24 : var1.field_10.getY() - var1.field_9.getY() + 1;
            int var9 = Math.abs(var1.field_7.getX() - var7.getX()) + 1;
            int var10 = Math.abs(var1.field_7.getZ() - var7.getZ()) + 1;
            var5 = var9
               + " × "
               + var10
               + GuiManager.fn_3("   ·   Depth ", "   ·   Sâu ")
               + var8
               + "   ·   "
               + (long)var9 * var10 * var8
               + GuiManager.fn_3(" cells", " ô");
            if ((long)var9 * var10 * var8 > 32768L || var1.field_7.getY() - var8 + 1 < var2.world.getBottomY() && var1.field_17) {
               var4 = -29580;
            }

            var6 = var1.field_17
               ? GuiManager.fn_3("Scroll depth  ·  ", "Lăn chỉnh sâu  ·  ")
                  + var3
                  + GuiManager.fn_3(" confirm  ·  Shift + ", " chốt  ·  Shift + ")
                  + var3
                  + GuiManager.fn_3(" cancel", " hủy")
               : var3 + GuiManager.fn_3(" / Use to start  ·  Shift + ", " / Dùng để đào  ·  Shift + ") + var3 + GuiManager.fn_3(" reset", " chọn lại");
         }

         DrawContext var16 = var0.context();
         float var17 = var16.getScaledWindowWidth() * 0.5F;
         float var18 = Math.min(1.0F, (2.0F * var17 - 12.0F) / (Math.max(GuiCanvas.fn_7(var5, 11.0F), GuiCanvas.fn_7(var6, 9.0F)) + 24.0F));
         float var19 = (Math.max(GuiCanvas.fn_7(var5, 11.0F), GuiCanvas.fn_7(var6, 9.0F)) + 24.0F) * var18;

         try (GuiCanvas var11 = new GuiCanvas(var16)) {
            var11.panel(var17 - var19 / 2.0F, 12.0F, var19, 39.0F * var18, 7.0F, var4, -553052636);
            var11.center(var5, var17, 12.0F + 12.0F * var18, 11.0F * var18, var4);
            var11.center(var6, var17, 12.0F + 25.0F * var18, 9.0F * var18, -1772804);
            if (var1.field_15) {
               var11.round(var17 - var19 / 2.0F + 9.0F, 12.0F + 33.0F * var18, var19 - 18.0F, 2.0F, 1.0F, -14136233);
               float var12 = (var19 - 18.0F) * var1.field_33 / var1.field_29.field_2.size();
               if (var12 > 1.0F) {
                  var11.round(var17 - var19 / 2.0F + 9.0F, 12.0F + 33.0F * var18, var12, 2.0F, 1.0F, var4);
               }
            }
         }
      }
   }

   static void fn_10(MinecraftClient var0, Input var1) {
      if (fn_4()
         && field_3.mineWalk.get()
         && !ModulesHelper_7.fn_2(var0)
         && field_3.field_5 == var0.world
         && field_3.field_6 == var0.player
         && FreecamModule.fn_3() == null
         && var0.player.getInventory().getSelectedSlot() == field_3.field_19) {
         field_3.field_1.steer(var0, var1, field_3.field_2);
      }
   }

   private void fn_11(MinecraftClient var1, String var2) {
      if (var1.player != null) {
         var1.player.sendMessage(Text.literal(var2), true);
      }
   }

   private void fn_12(MinecraftClient var1) {
      if (this.field_18 && this.field_5 == var1.world && this.field_6 == var1.player && var1.interactionManager != null && this.field_22 == 0) {
         var1.interactionManager.cancelBlockBreaking();
      }

      this.field_11 = this.field_13 = null;
      this.field_22 = 0;
      this.field_18 = false;
      this.field_25 = this.field_26 = 0;
   }

   private void fn_13(MinecraftClient var1, String var2) {
      this.fn_12(var1);
      this.field_1.stop();
      this.field_2.reset();
      this.field_15 = false;
      this.field_29 = null;
      this.field_37 = null;
      this.field_36.clear();
      this.field_6 = null;
      if (var2 != null) {
         this.fn_11(var1, var2);
      }
   }

   private void fn_14(MinecraftClient var1) {
      this.fn_13(var1, null);
      this.field_7 = this.field_8 = this.field_9 = this.field_10 = this.field_12 = null;
      this.field_17 = false;
      this.field_39 = 0.0;
   }

   @Override
   protected void onDisable() {
      this.fn_14(MinecraftClient.getInstance());
      this.field_5 = null;
      this.field_16 = false;
   }

   private void fn_15(MinecraftClient var1) {
      if (this.field_5 != var1.world) {
         this.fn_14(var1);
         this.field_5 = var1.world;
         this.field_16 = false;
      }
   }

   private BlockPos fn_16(MinecraftClient var1) {
      ClientPlayerEntity var2 = var1.player;
      BlockHitResult var3 = ModulesHelper_32.fn_9(var1, var2.getEyePos(), var2.getEyePos().add(var2.getRotationVec(1.0F).multiply(96.0)), false);
      if (var3.getType() == net.minecraft.util.hit.HitResult.Type.BLOCK && this.field_5.isChunkLoaded(var3.getBlockPos())) {
         BlockPos var4 = var3.getBlockPos();
         return this.field_17 ? new BlockPos(var4.getX(), this.field_7.getY(), var4.getZ()) : var4.toImmutable();
      } else {
         return null;
      }
   }

   private boolean fn_17(MinecraftClient var1, BlockPos var2, BlockPos var3) {
      BlockPos var4 = new BlockPos(Math.min(var2.getX(), var3.getX()), Math.min(var2.getY(), var3.getY()), Math.min(var2.getZ(), var3.getZ()));
      BlockPos var5 = new BlockPos(Math.max(var2.getX(), var3.getX()), Math.max(var2.getY(), var3.getY()), Math.max(var2.getZ(), var3.getZ()));
      if (ModulesHelper_22.fn_1(var4, var5) <= 32768L
         && this.field_5.isInBuildLimit(var4)
         && this.field_5.isInBuildLimit(var5)
         && this.field_5.getWorldBorder().contains(var4)
         && this.field_5.getWorldBorder().contains(var5)) {
         this.field_9 = var4;
         this.field_10 = var5;
         return true;
      } else {
         this.fn_11(var1, GuiManager.fn_3("Outside world or above 32,768 cells", "Ngoài thế giới hoặc vượt 32.768 ô"));
         return false;
      }
   }

   public static boolean fn_18(double var0) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      AutoBaseMineModule var3 = field_3;
      if (var3 != null && var3.enabled() && var3.field_17 && var2.world == var3.field_5 && ActivateKeyGroup.fn_18(var2) && fn_5(var2) && var0 != 0.0) {
         var3.field_39 += var0;
         int var4 = (int)var3.field_39;
         var3.field_39 -= var4;
         var3.field_24 = Math.clamp(var3.field_24 + var4, 1, 64);
         return true;
      } else {
         return false;
      }
   }

   private void fn_19(MinecraftClient var1) {
      this.fn_15(var1);
      if (var1.options.sneakKey.isPressed() || var1.player.isSneaking()) {
         this.fn_14(var1);
         this.fn_11(var1, GuiManager.fn_3("Selection cleared", "Đã xóa vùng đào"));
      } else if (this.field_15) {
         this.fn_13(var1, GuiManager.fn_3("Excavation paused", "Đã dừng đào"));
      } else if (!fn_5(var1)) {
         this.fn_11(var1, GuiManager.fn_3("Hold a pickaxe", "Hãy cầm cúp"));
      } else if (!AutoBuildModule.fn_4() && !ModulesHelper_15.fn_2() && FreecamModule.fn_3() == null) {
         if (this.field_9 != null) {
            this.fn_22(var1);
         } else {
            BlockPos var2 = this.fn_16(var1);
            if (var2 == null) {
               this.fn_11(var1, GuiManager.fn_3("Look at a floor block", "Hãy ngắm khối sàn"));
            } else if (!this.field_17) {
               this.fn_14(var1);
               this.field_7 = this.field_12 = var2;
               this.field_17 = true;
               this.field_24 = this.mineDepth.get().intValue();
               this.fn_11(var1, GuiManager.fn_3("Aim at the far corner", "Ngắm góc đối diện để chốt vùng"));
            } else {
               BlockPos var3 = var2.down(this.field_24 - 1);
               if (this.fn_17(var1, this.field_7, var3)) {
                  this.field_17 = false;
                  this.field_8 = var3;
                  this.field_12 = null;
                  this.fn_11(var1, GuiManager.fn_3("Area ready · use pick to start", "Đã chốt vùng · dùng cúp để bắt đầu"));
               }
            }
         }
      }
   }

   public static boolean fn_20(MinecraftClient var0, boolean var1) {
      return field_3 != null && field_3.enabled() && ActivateKeyGroup.fn_18(var0) ? field_3.fn_21(var0, var1) : false;
   }

   private boolean fn_21(MinecraftClient var1, boolean var2) {
      this.fn_15(var1);
      if (var2 && this.field_16) {
         return true;
      }

      if (var1.player.getMainHandStack().isOf(Items.WOODEN_HOE)) {
         if (AutoBuildModule.fn_4()) {
            return false;
         }

         if (this.field_17) {
            this.fn_14(var1);
         }

         this.fn_13(var1, null);
         BlockHitResult var3 = ModulesHelper_32.fn_7(var1);
         if (var3 != null && ModulesHelper_32.fn_13(var1, var3, var3.getBlockPos())) {
            if (var2) {
               this.field_8 = var3.getBlockPos().toImmutable();
               this.field_16 = var1.options.useKey.isPressed();
            } else {
               this.field_7 = var3.getBlockPos().toImmutable();
            }

            this.field_9 = this.field_10 = null;
            String var4 = (var2 ? "B  " : "A  ") + (var2 ? this.field_8 : this.field_7).toShortString();
            if (this.field_7 != null && this.field_8 != null) {
               if (!this.fn_17(var1, this.field_7, this.field_8)) {
                  return true;
               }

               var4 = var4 + "  ·  " + ModulesHelper_22.fn_1(this.field_9, this.field_10) + GuiManager.fn_3(" cells", " ô");
            }

            this.fn_11(var1, var4);
            var1.player.swingHand(Hand.MAIN_HAND);
            return true;
         } else {
            return true;
         }
      } else {
         if (!fn_5(var1) || AutoBuildModule.fn_4() || ModulesHelper_15.fn_2()) {
            return false;
         }

         if (!var2) {
            if (this.field_15) {
               this.fn_13(var1, GuiManager.fn_3("Excavation paused", "Đã dừng đào"));
               return true;
            } else {
               return this.field_17;
            }
         } else {
            if (this.field_9 == null && !this.field_17 && ModulesHelper_15.fn_3()) {
               return false;
            }

            this.field_16 = var1.options.useKey.isPressed();
            this.fn_19(var1);
            return true;
         }
      }
   }

   private void fn_22(MinecraftClient var1) {
      ClientPlayerEntity var2 = var1.player;
      if (var2.isOnGround() && !var2.hasVehicle() && !var2.isUsingItem() && !var2.isTouchingWater() && !var2.isInLava() && !var2.getAbilities().flying) {
         this.field_27 = this.pickArea.get();
         this.field_19 = var2.getInventory().getSelectedSlot();
         this.field_6 = var2;
         this.field_28 = var2.getMainHandStack().getItem();
         this.field_29 = new ModulesHelper_22(this.field_9, this.field_10, var2.getEntityPos(), this.laneWidth.get().intValue());
         this.field_2.reset();
         this.field_15 = true;
         this.field_30 = this.field_33 = this.field_34 = 0;
         this.field_35 = -1;
         this.field_31 = this.field_32 = 1;
         this.field_20 = var2.age + 1;
         this.field_38 = GuiManager.fn_3("Starting", "Bắt đầu");
         this.field_36.clear();
         this.field_37 = null;
         this.fn_11(var1, GuiManager.fn_3("Excavating · use again to pause", "Đang đào · bấm Dùng để dừng"));
      } else {
         this.fn_11(var1, GuiManager.fn_3("Stand on solid ground", "Hãy đứng trên nền chắc"));
      }
   }

   private boolean fn_23(BlockPos var1) {
      return var1.getX() >= this.field_9.getX()
         && var1.getY() >= this.field_9.getY()
         && var1.getZ() >= this.field_9.getZ()
         && var1.getX() <= this.field_10.getX()
         && var1.getY() <= this.field_10.getY()
         && var1.getZ() <= this.field_10.getZ();
   }

   private boolean fn_24(BlockPos var1) {
      return new Box(var1).intersects(this.field_6.getBoundingBox().offset(0.0, -0.15, 0.0)) && var1.getY() < this.field_6.getY();
   }

   private boolean fn_25(BlockPos var1) {
      if (this.fn_23(var1) && this.field_5.isChunkLoaded(var1) && this.field_5.getWorldBorder().contains(var1)) {
         BlockState var2 = this.field_5.getBlockState(var1);
         if (var2.isAir()) {
            return true;
         }

         if (!var2.hasBlockEntity()
            && var2.getFluidState().isEmpty()
            && !(var2.getHardness(this.field_5, var1) < 0.0F)
            && (!var2.isToolRequired() || this.field_6.getMainHandStack().isSuitableFor(var2))) {
            if (this.avoidLiquids.get()) {
               for (Direction var6 : Direction.values()) {
                  BlockPos var7 = var1.offset(var6);
                  if (!this.field_5.isChunkLoaded(var7) || !this.field_5.getFluidState(var7).isEmpty()) {
                     return false;
                  }
               }
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean fn_26(BlockPos var1, Direction var2) {
      if (this.field_27 == SingleThreeByThreeEnum.Single) {
         return !this.fn_24(var1) && this.fn_25(var1);
      }

      Direction var3 = var2.getAxis() == Axis.X ? Direction.SOUTH : Direction.EAST;
      Direction var4 = var2.getAxis() == Axis.Y ? Direction.SOUTH : Direction.UP;

      for (int var5 = -1; var5 <= 1; var5++) {
         for (int var6 = -1; var6 <= 1; var6++) {
            BlockPos var7 = var1.offset(var3, var5).offset(var4, var6);
            if (this.fn_24(var7) || !this.fn_25(var7)) {
               return false;
            }
         }
      }

      return true;
   }

   private void fn_27(MinecraftClient var1, boolean var2) {
      if (var2) {
         this.field_33++;
      } else {
         this.field_36.addLast(this.field_37);
      }

      this.field_37 = null;
      this.fn_12(var1);
   }

   private boolean fn_28(MinecraftClient var1) {
      for (int var2 = 0; var2 < 128; var2++) {
         if (this.field_37 != null) {
            return true;
         }

         boolean var3 = this.field_30 == this.field_29.field_2.size() || this.field_29.field_2.get(this.field_30).layer() != this.field_31;
         if (var3 && !this.field_36.isEmpty()) {
            if (this.field_34 == 0) {
               if (this.field_35 == this.field_33) {
                  BlockPos var6 = this.field_36.getFirst().block();
                  this.fn_13(var1, GuiManager.fn_3("Check route, support or pick size · ", "Kiểm tra lối đi, nền hoặc cỡ cúp · ") + var6.toShortString());
                  return false;
               }

               this.field_35 = this.field_33;
               this.field_34 = this.field_36.size();
            }

            this.field_37 = this.field_36.removeFirst();
            this.field_34--;
         } else {
            if (this.field_30 == this.field_29.field_2.size()) {
               for (BlockLayerLaneRecord var5 : this.field_29.field_2) {
                  if (!this.field_5.isChunkLoaded(var5.block()) || !this.field_5.isAir(var5.block())) {
                     this.fn_13(var1, GuiManager.fn_3("Recheck · ", "Cần kiểm tra lại · ") + var5.block().toShortString());
                     return false;
                  }
               }

               this.fn_14(var1);
               this.fn_11(var1, GuiManager.fn_3("Region cleared", "Đã đào xong vùng"));
               return false;
            }

            if (var3) {
               this.field_35 = -1;
               this.field_34 = 0;
            }

            this.field_37 = this.field_29.field_2.get(this.field_30++);
         }

         this.field_13 = this.field_37.block();
         this.field_32 = this.field_37.lane();
         this.field_31 = this.field_37.layer();
         if (!this.field_5.isChunkLoaded(this.field_13)) {
            this.fn_13(var1, GuiManager.fn_3("Unloaded · ", "Chunk chưa tải · ") + this.field_13.toShortString());
            return false;
         }

         if (!this.field_5.isAir(this.field_13)) {
            if (!this.fn_25(this.field_13)) {
               this.fn_13(
                  var1, GuiManager.fn_3("Protected block, fluid or wrong tool · ", "Khối cần giữ, chất lỏng hoặc sai cúp · ") + this.field_13.toShortString()
               );
               return false;
            }

            return true;
         }

         this.fn_27(var1, true);
      }

      return false;
   }

   static void fn_29(ClientWorld var0, int var1) {
      AutoBaseMineModule var2 = field_3;
      if (var2 != null && var2.field_15 && var2.field_5 == var0 && var2.field_22 != 0 && var1 - var2.field_22 >= 0) {
         MinecraftClient var3 = MinecraftClient.getInstance();
         if (var0 == var3.world && var3.player == var2.field_6 && var0.isChunkLoaded(var2.field_11) && var0.isAir(var2.field_11)) {
            var2.field_22 = 0;
            var2.field_18 = false;
            var2.fn_27(var3, true);
            var2.field_20 = var3.player.age + var2.breakInterval.get().intValue();
         } else {
            var2.fn_13(var3, GuiManager.fn_3("Break not confirmed · paused", "Khối chưa vỡ · đã dừng đào"));
         }
      }
   }

   @Override
   public void tick(MinecraftClient var1) {
      this.fn_15(var1);
      if (!var1.options.useKey.isPressed()) {
         this.field_16 = false;
      }

      if (!this.field_15) {
         if (this.field_17 && ActivateKeyGroup.fn_18(var1) && fn_5(var1)) {
            this.field_12 = this.fn_16(var1);
         }
      } else {
         ClientPlayerEntity var2 = var1.player;
         if (ActivateKeyGroup.fn_18(var1)
            && this.field_6 == var2
            && !var2.isUsingItem()
            && !var2.isSneaking()
            && var2.getInventory().getSelectedSlot() == this.field_19
            && var2.getMainHandStack().isOf(this.field_28)
            && this.field_27 == this.pickArea.get()
            && !var1.options.attackKey.isPressed()
            && !var2.hasVehicle()
            && !var2.isTouchingWater()
            && !var2.isInLava()
            && !var2.isGliding()
            && !var2.getAbilities().flying
            && FreecamModule.fn_3() == null
            && !AutoBuildModule.fn_4()
            && (!this.mineWalk.get() || !ModulesHelper_7.fn_2(var1))
            && !ActivateKeyGroup.fn_1()
            && !ModulesHelper_18.fn_2()) {
            int var3 = var2.age;
            if (this.field_22 != 0) {
               this.field_38 = GuiManager.fn_3("Confirming", "Chờ xác nhận");
               if (var3 - this.field_23 > 60) {
                  this.fn_13(var1, GuiManager.fn_3("No confirmation · paused", "Chưa nhận xác nhận · đã dừng"));
               }
            } else {
               ItemStack var4 = var2.getMainHandStack();
               if (var4.isDamageable() && var4.getMaxDamage() - var4.getDamage() <= this.stopDurability.get()) {
                  this.fn_13(var1, GuiManager.fn_3("Low durability", "Cúp sắp hỏng"));
               } else {
                  if (this.field_1.walking()) {
                     this.field_38 = GuiManager.fn_3("Walking", "Đang đi");
                     if (!this.mineWalk.get() || !this.field_1.tick(var1, this.workTurn.get().floatValue(), this.field_2)) {
                        this.field_2.release();
                        this.field_1.stop();
                        this.field_20 = var3 + 3;
                        return;
                     }

                     if (this.field_1.walking()) {
                        return;
                     }

                     this.field_2.release();
                     this.field_20 = var3 + 2;
                  }

                  if (var3 >= this.field_20 && !RangeGroup.fn_17(var1) && !ModulesHelper_16.fn_9(var1) && var2.isOnGround()) {
                     if (this.fn_28(var1)) {
                        if (this.field_5.isAir(this.field_13)) {
                           this.fn_27(var1, true);
                        } else if (!this.fn_25(this.field_13)) {
                           this.fn_13(var1, GuiManager.fn_3("Unsafe block · stopped", "Khối không an toàn · đã dừng"));
                        } else {
                           BlockHitResult var5 = ModulesHelper_32.fn_12(var1, this.field_13);
                           boolean var6 = var5 != null && this.fn_26(this.field_13, var5.getSide());
                           if (!this.field_18
                              && this.mineWalk.get()
                              && !var6
                              && this.field_25++ < 4
                              && this.field_1.work(var1, this.field_13, this.field_37.behind(), true)) {
                              this.field_38 = GuiManager.fn_3("Walking", "Đang đi");
                           } else if (var6) {
                              this.field_11 = this.field_13;
                              if (!this.field_18) {
                                 this.field_14 = var5.getSide();
                              }

                              if (this.field_18 && this.field_14 != var5.getSide()) {
                                 this.fn_12(var1);
                                 this.field_13 = this.field_37.block();
                                 this.field_20 = var3 + 1;
                              } else {
                                 this.field_38 = GuiManager.fn_3("Aiming", "Đang ngắm");
                                 if (++this.field_26 > 100) {
                                    this.fn_13(var1, GuiManager.fn_3("View obstructed", "Tầm nhìn bị chắn"));
                                 } else if (this.field_2.turn(var2, var5.getPos().subtract(var2.getEyePos()), this.workTurn.get().floatValue())) {
                                    BlockHitResult var7 = ModulesHelper_13.fn_3(var1, var5);
                                    if (var7 != null) {
                                       this.field_26 = 0;
                                       if (!this.field_18) {
                                          this.field_21 = var3;
                                       }

                                       if (var3 - this.field_21 > 600) {
                                          this.fn_13(var1, GuiManager.fn_3("Breaking timed out", "Đào quá lâu · đã dừng"));
                                       } else {
                                          int var8 = ModulesHelper_16.fn_4();
                                          boolean var9 = !this.field_18
                                             ? var1.interactionManager.attackBlock(this.field_11, this.field_14)
                                             : var1.interactionManager.updateBlockBreakingProgress(this.field_11, this.field_14);
                                          if (!var9) {
                                             this.fn_13(var1, GuiManager.fn_3("Cannot mine this block", "Không thể đào khối này"));
                                          } else {
                                             this.field_38 = GuiManager.fn_3("Mining", "Đang đào");
                                             this.field_18 = true;
                                             var2.swingHand(Hand.MAIN_HAND);
                                             RangeGroup.fn_18(var1);
                                             if (this.field_5.isAir(this.field_11)) {
                                                int var10 = ModulesHelper_16.fn_4();
                                                if (var8 == var10) {
                                                   this.fn_13(var1, GuiManager.fn_3("Waiting for block data", "Cần kiểm tra lại khối"));
                                                   return;
                                                }

                                                this.field_22 = var10;
                                                this.field_23 = var3;
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           } else if (!this.mineWalk.get()) {
                              this.field_38 = GuiManager.fn_3("Move closer", "Di chuyển lại gần");
                           } else {
                              this.fn_27(var1, false);
                              this.field_20 = var3 + 1;
                           }
                        }
                     }
                  }
               }
            }
         } else {
            this.fn_13(var1, GuiManager.fn_3("Excavation paused", "Đã dừng đào"));
         }
      }
   }
}
