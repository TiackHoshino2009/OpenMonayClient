package dev.monayclient.gui;

import dev.monayclient.MonayClient;
import dev.monayclient.config.ConfigManager;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.modules.ESPRangeGroup;
import dev.monayclient.modules.MapPixelsGroup;
import dev.monayclient.modules.ModulesHelper_23;
import dev.monayclient.modules.WatermarkGroup;
import dev.monayclient.scan.SusChunkFinderModule;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import org.slf4j.LoggerFactory;

public final class GuiManager {
   static final String field_1 = FabricLoader.getInstance()
      .getModContainer("monayclient")
      .map(var0 -> var0.getMetadata().getVersion().getFriendlyString())
      .orElse("dev");
   public static final String[] field_2 = new String[]{
      "Combat", "Movement", "DonutSMP", "Visuals", "Misc", "All", "Bots", "Settings", "Configs", "Theme", "Socials"
   };
   public static final String[] field_3 = new String[]{
      "combat", "movement", "donutsmp", "visual", "misc", "network", "bots", "settings", "configs", "theme", "socials"
   };
   public static final int[] field_4 = new int[]{-12723, -21721, -4990, -27592, -11738909, -4346369};
   public static final String[] field_5 = new String[]{"Monay Gold", "Amber", "Lemon", "Sunset", "Jade", "Lilac"};
   public static final int[] field_6 = new int[]{85, 100, 110, 125, 138};
   public static final List<List<Module>> field_7 = new ArrayList<>();
   public static final Set<String> field_8 = new LinkedHashSet<>();
   public static KeyBinding field_9;
   public static KeyBinding field_10;
   public static KeyBinding field_11;
   public static boolean field_12 = false;
   public static boolean field_13 = true;
   public static boolean field_14 = true;
   public static boolean field_15 = true;
   public static boolean field_16 = true;
   public static boolean field_17 = true;
   public static boolean field_18 = false;
   public static boolean field_19 = true;
   public static boolean field_20 = true;
   public static boolean field_21 = true;
   public static int field_22 = 4;
   public static int field_23 = 1;

   private GuiManager() {
   }

   public static Screen fn_1(Screen var0) {
      return (Screen)(field_12 ? new DropScreen(var0) : new SusEspScreen(var0));
   }

   public static int fn_2() {
      return WatermarkGroup.fn_6(field_4[field_22]);
   }

   public static String fn_3(String var0, String var1) {
      return field_16 ? var1 : var0;
   }

   public static String fn_4(Module var0) {
      if (var0 instanceof WatermarkGroup) {
         return ModulesHelper_23.fn_4(var0.name());
      }

      return switch (var0.name()) {
         case "BuildRange" -> fn_3("Scan range", "Phạm vi quét");
         case "BuildStorage" -> fn_3("Chest supply", "Kho rương");
         case "BuildMarket" -> fn_3("Auto buy /ah", "Tự mua /ah");
         case "BuildMaterials" -> fn_3("Materials", "Vật liệu");
         case "AutoTotem" -> "Auto Totem (Arrow)";
         case "AutoDhand" -> "Auto DHand";
         case "AutoShieldDisabler" -> "Auto Shield Breaker";
         case "AutoDTap" -> "Auto D-Tap";
         case "Skin3D" -> "Skin 3D";
         case "MZSusChunkFinder" -> "MZSusChunkFinder";
         case "AutoWTap" -> "Auto W-Tap";
         case "PvPOverlay" -> "PvP Overlay";
         case "AutoCart" -> "Auto Cart";
         case "AutoTrap" -> "Auto Trap";
         case "TriggerBot" -> "Triggerbot";
         default -> fn_5(var0.name());
      };
   }

   public static String fn_5(String var0) {
      return var0.replaceAll("(?<=[a-z0-9])(?=[A-Z])|(?<=[A-Z])(?=[A-Z][a-z])", " ")
         .replace('_', ' ')
         .replace("Auto Clicker", "AutoClicker")
         .replace("Auto Cart", "AutoCart")
         .replace("Auto Trap", "AutoTrap")
         .replace("Donut SMP", "DonutSMP");
   }

   public static <T> T fn_6(Class<T> var0) {
      for (Module var2 : MonayClient.MODULES.all()) {
         if (var0.isInstance(var2)) {
            return (T)var0.cast(var2);
         }
      }

      return null;
   }

   public static void fn_7() {
      field_7.clear();

      for (int var0 = 0; var0 < 7; var0++) {
         field_7.add(new ArrayList<>());
      }

      for (Module var1 : MonayClient.MODULES.all()) {
         field_7.get(fn_8(var1)).add(var1);
      }

      for (int var3 = 0; var3 < 7; var3++) {
         field_7.get(var3).sort(Comparator.comparing(var0x -> var0x.name().equals("SusChunkFinder") ? "" : var0x.name(), String.CASE_INSENSITIVE_ORDER));
      }

      fn_13();
      field_8.retainAll(MonayClient.MODULES.all().stream().map(Module::name).toList());
   }

   private static int fn_8(Module var0) {
      if (var0 instanceof WatermarkGroup var3) {
         return var3.group();
      } else if (!(var0 instanceof ESPRangeGroup) && !(var0 instanceof MapPixelsGroup) && !(var0 instanceof SusChunkFinderModule)) {
         return switch (var0.name()) {
            case "HitParticles" -> 3;
            case "MiddleClickFriend", "LowHealthAlert" -> 4;
            case "AutoWalk", "AutoTrident", "Sprint", "ElytraGlide", "ElytraSwap", "AutoFirework", "Freecam", "FreeLook", "KeyWindCharge", "SafeWalk", "AutoJump", "AutoSwim" -> 1;
            case "ItemFinder", "OreSim", "BlockNotifier", "SpawnerProtect", "SpawnerESP", "StorageESP", "HoleESP", "RegionMap", "ChunkBorders", "Waypoint" -> 2;
            case "Printer", "BuildRange", "BuildStorage", "BuildMarket", "BuildMaterials", "AutoBuild", "AutoBaseMine", "AutoMine", "AutoTool", "AutoEat", "AutoRespawn", "ItemDropper", "AutoFish", "AutoTorch", "AutoArmor", "AutoRefill" -> 6;
            case "PotionRefill", "KeyPearl", "RealHitBox", "TargetHUD", "PearlTrajectory" -> 0;
            default -> var0.category() == ModuleCategory.COMBAT
               ? 0
               : (var0.category() != ModuleCategory.RENDER && var0.category() != ModuleCategory.HUD ? 4 : 3);
         };
      } else {
         return 2;
      }
   }

   public static void fn_9() {
      if (field_14) {
         MinecraftClient.getInstance().getSoundManager().play(PositionedSoundInstance.ui((SoundEvent)SoundEvents.UI_BUTTON_CLICK.value(), 1.15F, 0.32F));
      }
   }

   public static Path fn_10() {
      return FabricLoader.getInstance().getConfigDir().resolve("monayclient");
   }

   public static ConfigManager main() {
      return new ConfigManager(fn_10().resolve("modules.properties"));
   }

   public static Path fn_11(int var0) {
      return fn_10().resolve("profiles/slot-" + var0 + ".properties");
   }

   private static int fn_12(Properties var0, String var1, int var2, int var3) {
      try {
         return Math.clamp(Integer.parseInt(var0.getProperty(var1)), 0, var2 - 1);
      } catch (Exception var5) {
         return var3;
      }
   }

   private static void fn_13() {
      Path var0 = fn_10().resolve("gold.properties");
      if (Files.isRegularFile(var0)) {
         try (InputStream var1 = Files.newInputStream(var0)) {
            Properties var2 = new Properties();
            var2.load(var1);
            field_22 = fn_12(var2, "palette", field_4.length, 0);
            field_23 = fn_12(var2, "scale", field_6.length, 1);
            field_15 = Boolean.parseBoolean(var2.getProperty("dim", "true"));
            field_12 = Boolean.parseBoolean(var2.getProperty("drop", "false"));
            field_17 = Boolean.parseBoolean(var2.getProperty("home", "true"));
            field_14 = Boolean.parseBoolean(var2.getProperty("sound", "true"));
            field_16 = Boolean.parseBoolean(var2.getProperty("vi", "true"));
            field_18 = Boolean.parseBoolean(var2.getProperty("compact", "false"));
            field_21 = Boolean.parseBoolean(var2.getProperty("badges", "true"));
            field_20 = Boolean.parseBoolean(var2.getProperty("notes", "true"));
            field_19 = Boolean.parseBoolean(var2.getProperty("toast", "true"));
            field_13 = Boolean.parseBoolean(var2.getProperty("motion", "true"));

            for (String var6 : var2.getProperty("stars", "").split(",")) {
               if (!var6.isBlank()) {
                  field_8.add(var6);
               }
            }
         } catch (Exception var9) {
            LoggerFactory.getLogger("MonayClient").warn("Loading menu preferences", var9);
         }
      }
   }

   public static boolean fn_14() {
      try {
         main().save(MonayClient.MODULES);
         Properties var0 = new Properties();
         var0.setProperty("palette", field_22 + "");
         var0.setProperty("scale", field_23 + "");
         var0.setProperty("vi", field_16 + "");
         var0.setProperty("motion", field_13 + "");
         var0.setProperty("sound", field_14 + "");
         var0.setProperty("dim", field_15 + "");
         var0.setProperty("badges", field_21 + "");
         var0.setProperty("notes", field_20 + "");
         var0.setProperty("toast", field_19 + "");
         var0.setProperty("drop", field_12 + "");
         var0.setProperty("home", field_17 + "");
         var0.setProperty("compact", field_18 + "");
         var0.setProperty("stars", String.join(",", field_8));
         Path var1 = fn_10().resolve("gold.properties.tmp");

         try (OutputStream var2 = Files.newOutputStream(var1)) {
            var0.store(var2, "Monay Client VN");
         }

         Files.move(var1, fn_10().resolve("gold.properties"), StandardCopyOption.REPLACE_EXISTING);
         return true;
      } catch (Exception var7) {
         LoggerFactory.getLogger("MonayClient").error("Saving preferences", var7);
         return false;
      }
   }
}
