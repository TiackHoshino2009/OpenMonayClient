package dev.monayclient.modules;

import dev.monayclient.event.LifecycleHooks;
import dev.monayclient.gui.GuiManager;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.FallingBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.Input;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Items;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;

public final class AutoBuildModule extends Module {
   final Setting<Boolean> workZone = Settings.bool("WorkZone", true);
   private final ModulesHelper field_1 = new ModulesHelper(this);
   public final Setting<String> schematicFile = Settings.string("SchematicFile", "");
   final Setting<Boolean> fileOrigin = Settings.bool("FileOrigin", false);
   final Setting<Boolean> buildWalk = Settings.bool("BuildWalk", true);
   final Setting<Boolean> buildRefill = Settings.bool("BuildRefill", true);
   final Setting<Double> buildRotation = Settings.number("BuildRotation", 0.0, 270.0, 0.0, 90.0);
   final Setting<SchematicWallEnum> pattern = Settings.enumValue("Pattern", SchematicWallEnum.Schematic);
   private final Setting<Double> buildWidth = Settings.number("BuildWidth", 1.0, 32.0, 3.0, 1.0);
   private final Setting<Double> buildHeight = Settings.number("BuildHeight", 1.0, 16.0, 2.0, 1.0);
   final Setting<Double> delayTicks = Settings.number("Delay (ticks)", 1.0, 20.0, 3.0, 1.0);
   final Setting<Double> workTurn = Settings.number("WorkTurn", 5.0, 35.0, 17.0, 1.0);
   final Setting<Boolean> guidedBuild = Settings.bool("GuidedBuild", false);
   private static AutoBuildModule field_2;
   private boolean field_3;

   static boolean fn_1() {
      return field_2 != null && (field_2.enabled() || WorkRadiusGroup.field_2.enabled()) && field_2.workZone.get() && WorkRadiusGroup.field_3.enabled();
   }

   static void fn_2(MinecraftClient var0, ModulesHelper_7 var1) {
      if (fn_1()) {
         if (field_2.field_1.active()) {
            field_2.field_1.preview(var0, var1);
         } else if (!field_2.importing() && var0.player.getMainHandStack().getItem() instanceof BlockItem) {
            BlockHitResult var2 = ModulesHelper_32.fn_7(var0);
            if (var2 == null) {
               return;
            }

            Set<BlockPos> var3 = field_2.fn_6(var0, ModulesHelper_32.fn_8(var0, var2));
            Box var4 = null;

            for (BlockPos var6 : var3) {
               var4 = var4 == null ? new Box(var6) : var4.union(new Box(var6));
            }

            var1.draw(var4, null, var3, null);
         }
      }
   }

   public static void fn_3(MinecraftClient var0, Input var1) {
      if (field_2 != null && (field_2.enabled() || WorkRadiusGroup.field_2.enabled()) && field_2.field_1.active()) {
         field_2.field_1.steer(var0, var1);
      } else if (!fn_4()) {
         AutoBaseMineModule.fn_10(var0, var1);
         ModulesHelper_15.fn_11(var0, var1);
      }
   }

   public static boolean fn_4() {
      return field_2 != null && (field_2.enabled() || WorkRadiusGroup.field_2.enabled()) && field_2.field_1.active();
   }

   public AutoBuildModule() {
      super("AutoBuild", ModuleCategory.MISC);
      field_2 = this;
      LifecycleHooks.field_1.register(this.field_1::hud);
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(
         this.pattern,
         this.schematicFile,
         this.buildRotation,
         this.fileOrigin,
         this.buildWalk,
         this.workZone,
         this.buildRefill,
         this.buildWidth,
         this.buildHeight,
         this.guidedBuild,
         this.workTurn,
         this.delayTicks
      );
   }

   @Override
   protected void onEnable() {
      WorkRadiusGroup.field_2.setEnabled(false);
   }

   @Override
   protected void onDisable() {
      this.stop();
   }

   void stop() {
      this.field_1.cancel(MinecraftClient.getInstance(), null);
      this.field_3 = false;
   }

   boolean movable() {
      return this.buildWalk.get() && !WorkRadiusGroup.field_2.enabled();
   }

   boolean inRadius(MinecraftClient var1, BlockPos var2) {
      if (!WorkRadiusGroup.field_3.enabled()) {
         return true;
      }

      double var3 = WorkRadiusGroup.workRadius.get();
      return new Box(var2).squaredMagnitude(var1.player.getEyePos()) <= var3 * var3;
   }

   public boolean importing() {
      return WorkRadiusGroup.field_2.enabled() || this.pattern.get() == SchematicWallEnum.Schematic;
   }

   public boolean visible(Setting<?> var1) {
      if (var1 != this.pattern
         && var1 != this.delayTicks
         && var1 != this.workZone
         && var1 != this.buildWalk
         && var1 != this.buildRefill
         && var1 != this.workTurn) {
         return this.importing()
            ? var1 != this.buildWidth && var1 != this.buildHeight && var1 != this.guidedBuild
            : var1 == this.buildWidth || var1 == this.buildHeight || var1 == this.guidedBuild;
      } else {
         return true;
      }
   }

   public String choose(int var1) {
      List var2 = ModulesHelper_35.fn_3();
      if (var2.isEmpty()) {
         return GuiManager.fn_3("No files in schematics/", "Chưa có tệp trong schematics/");
      }

      int var3 = var2.indexOf(this.schematicFile.get());
      this.schematicFile.set((String)var2.get(var3 < 0 ? (var1 > 0 ? 0 : var2.size() - 1) : Math.floorMod(var3 + var1, var2.size())));
      return this.schematicFile.get();
   }

   static boolean fn_5(MinecraftClient var0, BlockHitResult var1) {
      if (field_2 != null && (field_2.enabled() || WorkRadiusGroup.field_2.enabled())) {
         if (field_2.field_3) {
            return true;
         }

         if (field_2.field_1.active()) {
            field_2.field_1.cancel(var0, GuiManager.fn_3("Build stopped", "Đã dừng xây"));
            field_2.field_3 = true;
            return true;
         }

         if (AutoBaseMineModule.fn_4() || ModulesHelper_15.fn_2() || FreecamModule.fn_3() != null || !ActivateKeyGroup.fn_18(var0)) {
            return false;
         }

         if (field_2.importing()) {
            if (!var0.player.getMainHandStack().isOf(Items.STICK)) {
               return false;
            } else if (var1 != null && ModulesHelper_32.fn_13(var0, var1, var1.getBlockPos())) {
               field_2.field_3 = true;
               field_2.field_1.start(var0, ModulesHelper_32.fn_8(var0, var1));
               return true;
            } else {
               return false;
            }
         } else if (var1 != null
            && ModulesHelper_32.fn_13(var0, var1, var1.getBlockPos())
            && var0.player.getMainHandStack().getItem() instanceof BlockItem var2) {
            BlockPos var5 = ModulesHelper_32.fn_8(var0, var1);
            Block var4 = var2.getBlock();
            if (!(var4 instanceof FallingBlock)
               && var4 != Blocks.TNT
               && var4 != Blocks.RESPAWN_ANCHOR
               && !var4.getDefaultState().hasBlockEntity()
               && var4.getDefaultState().isFullCube(var0.world, var5)) {
               field_2.field_3 = true;
               field_2.field_1.pattern(var0, var5, var4, field_2.fn_6(var0, var5));
               return true;
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private Set<BlockPos> fn_6(MinecraftClient var1, BlockPos var2) {
      LinkedHashSet var3 = new LinkedHashSet();
      Direction var4 = var1.player.getHorizontalFacing();
      Direction var5 = var4.rotateYClockwise();
      int var6 = this.buildWidth.get().intValue();
      int var7 = this.buildHeight.get().intValue();

      for (int var8 = 0; var8 < var7; var8++) {
         for (int var9 = 0; var9 < var6; var9++) {
            int var10 = (
                  var8 % 2 == 1 && this.pattern.get() != SchematicWallEnum.Stairs && this.pattern.get() != SchematicWallEnum.Bridge ? var6 - 1 - var9 : var9
               )
               - var6 / 2;

            BlockPos var11 = switch ((SchematicWallEnum)this.pattern.get()) {
               case Schematic -> throw new IllegalStateException();
               case Wall, Frame -> var2.offset(var5, var10).up(var8);
               case Bridge -> var2.offset(var4, var9);
               case Floor -> var2.offset(var5, var10).offset(var4, var8);
               case Stairs -> var2.offset(var4, var9).up(var8);
            };
            if ((this.pattern.get() != SchematicWallEnum.Frame || var8 == 0 || var8 == var7 - 1 || var9 == 0 || var9 == var6 - 1)
               && (this.pattern.get() != SchematicWallEnum.Stairs || var8 <= var9)) {
               var3.add(var11);
            }
         }
      }

      return var3;
   }

   @Override
   public void tick(MinecraftClient var1) {
      if (!var1.options.useKey.isPressed()) {
         this.field_3 = false;
      }

      if (this.field_1.active()) {
         this.field_1.tick(var1);
      }
   }
}
