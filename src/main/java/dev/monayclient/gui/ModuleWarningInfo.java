package dev.monayclient.gui;

import dev.monayclient.module.Module;
import dev.monayclient.modules.ESPRangeGroup;
import dev.monayclient.modules.WatermarkGroup;
import dev.monayclient.scan.SusChunkFinderModule;
import java.util.Set;

final class ModuleWarningInfo {
   private static final Set<String> field_1 = Set.of(
      "Printer",
      "BuildRange",
      "BuildStorage",
      "BuildMarket",
      "BuildMaterials",
      "AutoTotem",
      "AutoDhand",
      "AntiBot",
      "PreCheck",
      "DoubleAnchor",
      "CrystalAura",
      "ClickCrystal",
      "FakeJitter",
      "AimOptimizer",
      "BreachSwap",
      "AutoMace",
      "SilentAura",
      "KnockbackDisplacement",
      "AutoWeb",
      "PlateWeb",
      "FastCart",
      "CartProtection",
      "XbowCart",
      "KeyGrapple",
      "KeyWindcharge",
      "PearlCatch",
      "PotAssist",
      "InventoryTotemV1",
      "AutoBuild",
      "AutoBaseMine",
      "DragonElytra",
      "CometTrail",
      "LandingNova",
      "HitMarker",
      "HitSound",
      "KillSound",
      "KillStreak",
      "RangeFinder",
      "ShieldWatch",
      "SusPaths",
      "SusGarden",
      "CrystalFinder",
      "ItemFinder",
      "StreamerMode",
      "StatsHider",
      "FakeStats",
      "CinematicGrading",
      "InstantShield",
      "InstantCrossbow",
      "AntiTrap",
      "WeaponGuard",
      "PearlWarning",
      "PlayerActivityV4",
      "SusRooms",
      "SusSurface",
      "CaveAnalyzer",
      "SmartTunnelGuide",
      "AntiVanish",
      "Knife",
      "SpotifyLyrics",
      "Aurora",
      "FrostSpread",
      "DamageNumbers",
      "KillEffect",
      "TotemGhost",
      "PearlTrail",
      "CritWave",
      "JumpCircles",
      "CustomAccessories",
      "Skin3D",
      "Sky",
      "JumpAnimation",
      "RunAnimation",
      "WeaponPose",
      "SusGrowth",
      "SusGeode",
      "SusScore",
      "SusLayers",
      "SusZone",
      "MaceSwap",
      "QuickShield",
      "DragonImpact",
      "PrismTrail",
      "StarOrbit",
      "VictoryWings",
      "DuelMeter",
      "ArmorAlert"
   );
   private static final Set<String> field_2 = Set.of(
      "FakeJitter",
      "DragonElytra",
      "CometTrail",
      "LandingNova",
      "HitMarker",
      "HitSound",
      "KillSound",
      "KillStreak",
      "RangeFinder",
      "ShieldWatch",
      "StreamerMode",
      "StatsHider",
      "FakeStats",
      "CinematicGrading",
      "Knife",
      "SpotifyLyrics",
      "Aurora",
      "FrostSpread",
      "DamageNumbers",
      "KillEffect",
      "TotemGhost",
      "PearlTrail",
      "CritWave",
      "JumpCircles",
      "CustomAccessories",
      "Skin3D",
      "Sky",
      "JumpAnimation",
      "RunAnimation",
      "WeaponPose",
      "DragonImpact",
      "PrismTrail",
      "StarOrbit",
      "VictoryWings",
      "DuelMeter",
      "ArmorAlert",
      "BlockOutline",
      "SwingSpeed",
      "LowHealthAlert",
      "PvPOverlay",
      "TargetHUD",
      "Friends",
      "MiddleClickFriend",
      "NameProtect",
      "SkinProtect",
      "ChunkBorders",
      "Waypoint"
   );

   static boolean fn_1(Module var0) {
      return var0 instanceof WatermarkGroup var1 ? var1.group() != 3 : !field_2.contains(var0.name());
   }

   static boolean fn_2(Module var0) {
      return var0 instanceof WatermarkGroup
         || field_1.contains(var0.name())
         || var0 instanceof ESPRangeGroup
         || var0 instanceof SusChunkFinderModule var1 && var1.extended();
   }

   static boolean fn_3(Module var0, int var1) {
      return switch (var1) {
         case 1 -> fn_2(var0);
         case 2 -> fn_1(var0);
         case 3 -> !fn_1(var0);
         case 4 -> var0.enabled();
         default -> true;
      };
   }

   static String fn_4(Module var0) {
      if (!fn_1(var0)) {
         return GuiManager.fn_3("Local display or utility. Check server rules.", "Tiện ích cục bộ. Hãy xem quy định máy chủ.");
      } else {
         return !var0.name().equals("ItemFinder") && !(var0 instanceof SusChunkFinderModule) && !var0.name().endsWith("ESP")
            ? GuiManager.fn_3("May automate actions or change gameplay.", "Có thể tự thao tác hoặc thay đổi cách chơi.")
            : GuiManager.fn_3("Highlights world data. Check server rules.", "Đánh dấu dữ liệu thế giới. Hãy xem quy định máy chủ.");
      }
   }

   private static String fn_5(Module var0) {
      return fn_1(var0) ? GuiManager.fn_3("WARN", "CẢNH BÁO") : GuiManager.fn_3("SAFE", "AN TOÀN");
   }

   static float fn_6(Module var0) {
      return (fn_2(var0) ? 39 : 0) + (GuiManager.field_21 ? GuiCanvas.fn_7(fn_5(var0), 11.0F) + 16.0F : 0.0F);
   }

   static void fn_7(GuiCanvas var0, Module var1, float var2, float var3) {
      if (fn_2(var1)) {
         var0.round(var2, var3 - 9.0F, 35.0F, 18.0F, 5.0F, -15451576);
         var0.center("NEW", var2 + 17.5F, var3, 11.0F, -10294017);
         var2 += 39.0F;
      }

      if (GuiManager.field_21) {
         boolean var4 = fn_1(var1);
         String var5 = fn_5(var1);
         float var6 = GuiCanvas.fn_7(var5, 11.0F) + 12.0F;
         var0.round(var2, var3 - 9.0F, var6, 18.0F, 5.0F, var4 ? -12574935 : -15583441);
         var0.center(var5, var2 + var6 / 2.0F, var3, 11.0F, var4 ? -30062 : -9576525);
      }
   }
}
