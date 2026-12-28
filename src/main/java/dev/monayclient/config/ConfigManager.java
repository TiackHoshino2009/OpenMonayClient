package dev.monayclient.config;

import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleManager;
import dev.monayclient.modules.WatermarkGroup;
import dev.monayclient.setting.Setting;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.stream.Stream;
import org.slf4j.LoggerFactory;

public final class ConfigManager {
   private final Path field_1;

   public ConfigManager(Path var1) {
      this.field_1 = var1.toAbsolutePath();
   }

   public void load(ModuleManager var1) throws IOException {
      if (Files.exists(this.field_1)) {
         Properties var2 = new Properties();

         try (InputStream var3 = Files.newInputStream(this.field_1)) {
            var2.load(var3);
         }

         fn_1(var2);

         for (Module var4 : var1.all()) {
            for (Setting var6 : var4.settings()) {
               String var7 = var4.name().equals("Printer") ? null : var2.getProperty(var4.name() + ".setting." + var6.name());
               if (var7 != null) {
                  try {
                     var6.decode(var7);
                  } catch (IllegalArgumentException var10) {
                     LoggerFactory.getLogger("MonayClient").warn("Invalid setting {}.{}", var4.name(), var6.name());
                  }
               }
            }

            try {
               var4.setKeybind(Integer.parseInt(var2.getProperty(var4.name() + ".keybind", "-1")));
            } catch (NumberFormatException var11) {
            }

            var4.setToggleOnRelease(Boolean.parseBoolean(var2.getProperty(var4.name() + ".bindRelease", "false")));
            var4.setChatFeedback(Boolean.parseBoolean(var2.getProperty(var4.name() + ".chatFeedback", "true")));
            boolean var14 = Boolean.parseBoolean(var2.getProperty(var4.name(), "false"));
            if (var4 instanceof WatermarkGroup var15 && var15.oneShot()) {
               var14 = false;
            }

            var4.setEnabled(var14);
         }
      }
   }

   private static void fn_1(Properties var0) {
      String var1 = "InventoryTotemV1.setting.";
      if (var0.containsKey(var1 + "RefillHighlight") && !var0.containsKey(var1 + "WaitForShield")) {
         for (String var3 : List.of("Delay (ticks)", "StayOpen")) {
            String var4 = var0.getProperty(var1 + var3, "");
            if (var4.equals("2") || var4.equals("2.0")) {
               var0.remove(var1 + var3);
            }
         }
      }

      var0.putIfAbsent("BuildRange", var0.getProperty("AutoBuild.setting.WorkZone", "true"));
      var0.remove("BuildMaterials");
      String var6 = "MZSusChunkFinder";
      if (!var0.containsKey(var6) && var0.containsKey("ClusterFinder")) {
         for (String var12 : new ArrayList<>(var0.stringPropertyNames())) {
            if (var12.startsWith("ClusterFinder.")) {
               var0.putIfAbsent(var6 + var12.substring("ClusterFinder".length()), var0.getProperty(var12));
            }
         }

         var0.setProperty(
            var6, Boolean.toString(Stream.of("ClusterFinder", "KelpESP", "BeehiveESP").anyMatch(var1x -> Boolean.parseBoolean(var0.getProperty(var1x))))
         );
      }

      if (!"1".equals(var0.getProperty("monay.layout29"))) {
         for (String var13 : List.of("AutoAnchor", "AnchorMacro", "SafeAnchorV2", "AnchorPearlCatch")) {
            var0.setProperty(var13 + ".setting.Activate charged anchor", "false");
         }

         var0.setProperty("AutoAnchor.setting.Require mouse down", "true");
         var0.setProperty("AnchorExploder", "false");
      }

      for (String var14 : var0.stringPropertyNames()) {
         if (var14.endsWith(".setting.HeightMode") && "Player".equalsIgnoreCase(var0.getProperty(var14).trim())) {
            var0.setProperty(var14, "Signal");
         }
      }

      if (!"1".equals(var0.getProperty("monay.handRules"))) {
         for (String var15 : List.of("AnchorMacro", "AutoAnchor", "SafeAnchor", "AnchorPearlCatch", "AnchorExploder", "AnchorPlacer")) {
            String var5 = var15 + ".setting.";
            var0.putIfAbsent(var5 + "Delay (ticks)", "0");
            var0.setProperty(var5 + "CoverBlock", "Glowstone");
         }

         String var11 = "AnchorMacro.setting.AnchorMode";
         var0.setProperty(var11, var0.getProperty(var11, "Single").startsWith("Double") ? "DoubleSafe" : "Safe");
      }
   }

   public void save(ModuleManager var1) throws IOException {
      Files.createDirectories(this.field_1.getParent());
      Properties var2 = new Properties();
      var2.setProperty("monay.layout29", "1");
      var2.setProperty("monay.handRules", "1");
      var2.setProperty("monay.refill32", "1");

      for (Module var4 : var1.all()) {
         var2.setProperty(var4.name(), Boolean.toString(var4.enabled()));
         var2.setProperty(var4.name() + ".keybind", Integer.toString(var4.keybind()));
         var2.setProperty(var4.name() + ".bindRelease", Boolean.toString(var4.toggleOnRelease()));
         var2.setProperty(var4.name() + ".chatFeedback", Boolean.toString(var4.chatFeedback()));
         if (!var4.name().equals("Printer")) {
            for (Setting var6 : var4.settings()) {
               var2.setProperty(var4.name() + ".setting." + var6.name(), var6.encode());
            }
         }
      }

      Path var16 = Files.createTempFile(this.field_1.getParent(), "monay", ".tmp");

      try {
         try (OutputStream var17 = Files.newOutputStream(var16)) {
            var2.store(var17, "MonayClient");
         }

         try {
            Files.move(var16, this.field_1, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
         } catch (AtomicMoveNotSupportedException var13) {
            Files.move(var16, this.field_1, StandardCopyOption.REPLACE_EXISTING);
         }
      } finally {
         Files.deleteIfExists(var16);
      }
   }
}
