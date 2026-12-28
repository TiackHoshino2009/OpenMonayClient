package dev.monayclient.modules;

import dev.monayclient.gui.CategoryScreen;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.module.ModuleManager;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.BlockRotation;

public final class WorkRadiusGroup extends Module {
   public final PrinterBuildRangeEnum field_1;
   static final WorkRadiusGroup field_2 = new WorkRadiusGroup(PrinterBuildRangeEnum.Printer);
   static final WorkRadiusGroup field_3 = new WorkRadiusGroup(PrinterBuildRangeEnum.BuildRange);
   static final WorkRadiusGroup field_4 = new WorkRadiusGroup(PrinterBuildRangeEnum.BuildStorage);
   static final WorkRadiusGroup field_5 = new WorkRadiusGroup(PrinterBuildRangeEnum.BuildMarket);
   static final WorkRadiusGroup field_6 = new WorkRadiusGroup(PrinterBuildRangeEnum.BuildMaterials);
   static final Setting<Double> workRadius = Settings.number("WorkRadius", 1.0, 8.0, 4.5, 0.25);
   static final Setting<Double> chestDelay = Settings.number("ChestDelay", 2.0, 20.0, 4.0, 1.0);
   static final Setting<Double> listingLimit = Settings.number("ListingLimit", 0.0, 1000000.0, 0.0, 1.0);
   static final Setting<Boolean> missingOnly = Settings.bool("MissingOnly", false);
   static final Setting<String> marketServer = Settings.string("MarketServer", "");
   private static AutoBuildModule field_7;

   private WorkRadiusGroup(PrinterBuildRangeEnum var1) {
      super(var1.name(), ModuleCategory.MISC);
      this.field_1 = var1;
   }

   public static void fn_1(ModuleManager var0, AutoBuildModule var1) {
      field_7 = var1;

      for (WorkRadiusGroup var3 : List.of(field_2, field_3, field_4, field_5, field_6)) {
         var0.register(var3);
      }

      field_3.setEnabled(true);
   }

   @Override
   public List<Setting<?>> settings() {
      return switch (this.field_1) {
         case Printer -> List.of(field_7.schematicFile, field_7.buildRotation, field_7.fileOrigin, field_7.buildRefill, field_7.workTurn, field_7.delayTicks);
         case BuildRange -> List.of(workRadius);
         case BuildStorage -> List.of(chestDelay);
         case BuildMarket -> List.of(marketServer, listingLimit);
         case BuildMaterials -> List.of(missingOnly);
      };
   }

   @Override
   protected void onEnable() {
      if (this.field_1 == PrinterBuildRangeEnum.Printer) {
         field_7.setEnabled(false);
      }
   }

   @Override
   protected void onDisable() {
      if (this.field_1 == PrinterBuildRangeEnum.Printer) {
         field_7.stop();
      }

      if (this.field_1 == PrinterBuildRangeEnum.BuildStorage) {
         ModulesHelper_12.fn_2();
      }
   }

   @Override
   public void tick(MinecraftClient var1) {
      if (this.field_1 == PrinterBuildRangeEnum.BuildStorage) {
         ModulesHelper_12.fn_1(var1);
      }

      if (this.field_1 == PrinterBuildRangeEnum.Printer) {
         field_7.tick(var1);
      }

      if (this.field_1 == PrinterBuildRangeEnum.BuildMaterials) {
         this.setEnabled(false);
         if (var1.currentScreen == null && var1.player != null) {
            var1.setScreen(new CategoryScreen(null, true));
         }
      }
   }

   public static void fn_2() {
      ModulesHelper_12.fn_5();
   }

   public static boolean fn_3() {
      return missingOnly.get();
   }

   public static void fn_4() {
      missingOnly.set(!missingOnly.get());
   }

   public static String fn_5(int var0) {
      field_7.pattern.set(SchematicWallEnum.Schematic);
      return field_7.choose(var0);
   }

   public static String fn_6() {
      return field_7.schematicFile.get();
   }

   public static boolean fn_7(Module var0, Setting<?> var1) {
      return (var0 == field_7 || var0 == field_2) && var1 == field_7.schematicFile;
   }

   public static CompletableFuture<Map<Item, Integer>> fn_8() {
      String var0 = field_7.schematicFile.get().strip();
      boolean var1 = field_7.fileOrigin.get();
      BlockRotation var2 = BlockRotation.values()[Math.floorMod(field_7.buildRotation.get().intValue() / 90, 4)];
      return CompletableFuture.supplyAsync(() -> {
         try {
            LinkedHashMap<Item, Integer> var3 = new LinkedHashMap<>();

            for (OffsetStateRecord var5 : ModulesHelper_35.fn_5(var0, var2, var1)) {
               Item var6 = var5.state().getBlock().asItem();
               if (var6 != Items.AIR) {
                  var3.merge(var6, 1, Integer::sum);
               }
            }

            return Map.copyOf(var3);
         } catch (Exception var7) {
            throw new CompletionException(var7);
         }
      });
   }
}
