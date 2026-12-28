package dev.monayclient.scan;

import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.modules.ModulesHelper_15;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;

public final class SusChunkFinderModule extends Module {
   final Setting<Boolean> showRaidedBases = Settings.bool("ShowRaidedBases", false);
   final Setting<Boolean> whyMarked = Settings.bool("WhyMarked", true);
   final Setting<Boolean> skipVisited = Settings.bool("SkipVisited", true);
   final Setting<ClassicExtendedEnum> detectionProfile = Settings.enumValue("DetectionProfile", ClassicExtendedEnum.Extended);
   final Setting<PlayersChangesEnum> trackSources = Settings.enumValue("TrackSources", PlayersChangesEnum.Players);
   private final Setting<Boolean> findClusters = Settings.bool("FindClusters", true);
   private final Setting<Boolean> findHoney = Settings.bool("FindHoney", true);
   private final Setting<Boolean> findSurfaceKelp = Settings.bool("FindSurfaceKelp", true);
   private final Setting<Double> fullHiveCount = Settings.number("FullHiveCount", 1.0, 50.0, 1.0, 1.0);
   private final Setting<Double> surfaceTipCount = Settings.number("SurfaceTipCount", 10.0, 50.0, 10.0, 1.0);
   private final Setting<Double> surfaceGap = Settings.number("SurfaceGap", 0.0, 2.0, 2.0, 1.0);
   private final Setting<Integer> honeyColor = Settings.color("HoneyColor", -17090);
   private final Setting<Integer> surfaceColor = Settings.color("SurfaceColor", -13110606);
   final Setting<Double> clusterThreshold = Settings.number("ClusterThreshold", 5.0, 30.0, 10.0, 1.0);
   final Setting<Double> activitySeconds = Settings.number("ActivitySeconds", 2.0, 30.0, 6.0, 1.0);
   final Setting<Double> distinctChanges = Settings.number("DistinctChanges", 2.0, 40.0, 6.0, 1.0);
   final Setting<Double> minSignals = Settings.number("MinSignals", 1.0, 8.0, 2.0, 1.0);
   final Setting<Double> vineMinLength = Settings.number("VineMinLength", 2.0, 64.0, 23.0, 1.0);
   final Setting<Double> caveVinesMinAge = Settings.number("CaveVinesMinAge", 0.0, 25.0, 25.0, 1.0);
   final Setting<Double> bambooMinHeight = Settings.number("BambooMinHeight", 2.0, 24.0, 12.0, 1.0);
   final Setting<Double> dripstoneMinLength = Settings.number("DripstoneMinLength", 2.0, 64.0, 16.0, 1.0);
   final Setting<Double> minY = Settings.number("MinY", -64.0, 319.0, -64.0, 1.0);
   final Setting<Double> maxY;
   final Setting<Double> kelpMinCount = Settings.number("KelpMinCount", 1.0, 64.0, 22.0, 1.0);
   final Setting<Double> amethystThreshold = Settings.number("AmethystThreshold", 1.0, 32.0, 9.0, 1.0);
   final Setting<Boolean> caveVinesYoungCancel = Settings.bool("CaveVinesYoungCancel", true);
   final Setting<Boolean> vineRequireGround = Settings.bool("VineRequireGround", false);
   public final WaypointHudOverlay field_1 = new WaypointHudOverlay();
   final Setting<Boolean> groupBases = Settings.bool("GroupBases", true);
   final Setting<Double> ignoreLocalRadius = Settings.number("IgnoreLocalRadius", 8.0, 128.0, 32.0, 4.0);
   final SusDeepSusLightEnum field_2;
   final Map<ChunkPos, SignalAtScoreRecord> field_3 = new LinkedHashMap<>();
   long field_4 = -100L;
   private final List<Setting<?>> field_5 = new ArrayList<>();
   private final EnumMap<SURFACELINKARTIFICIALEnum, Setting<Boolean>> field_6 = new EnumMap<>(SURFACELINKARTIFICIALEnum.class);
   final Setting<Double> scanRadius;
   final Setting<Double> sensitivity;
   final Setting<Double> alpha;
   final Setting<Boolean> worldDragon = Settings.bool("WorldDragon", true);
   final Setting<Double> dragonSize = Settings.number("DragonSize", 0.5, 2.5, 1.0, 0.1);
   final Setting<Double> dragonSpeed = Settings.number("DragonSpeed", 0.25, 2.0, 1.0, 0.05);
   final Setting<Boolean> dragonSparks = Settings.bool("DragonSparks", true);
   final Setting<Double> zoneRadius;
   final Setting<Boolean> scorePanel = Settings.bool("ScorePanel", true);
   final Setting<Boolean> aimScore = Settings.bool("AimScore", true);
   final Setting<Boolean> zonePlayers = Settings.bool("ZonePlayers", false);
   final Setting<Boolean> zoneSpawners = Settings.bool("ZoneSpawners", true);
   final Setting<String> serverSeed = Settings.string("ServerSeed", "");
   final Setting<Boolean> smartAdjustment;
   final Setting<Boolean> enclosure;
   final Setting<Double> lightFloor = Settings.number("LightFloor", 1.0, 15.0, 8.0, 1.0);
   final Setting<Boolean> separateDetections;
   final Setting<Boolean> excludeShafts = Settings.bool("ExcludeShafts", false);
   final Setting<Boolean> showWeak = Settings.bool("ShowWeak", true);
   final Setting<Boolean> checkSoil = Settings.bool("CheckSoil", true);
   final Setting<Boolean> checkClimate = Settings.bool("CheckClimate", true);
   final Setting<Double> simulationRadius = Settings.number("SimulationRadius", 2.0, 16.0, 4.0, 1.0);
   final Setting<Double> shaftDistance;
   final Setting<Double> scannedNeighbors = Settings.number("ScannedNeighbors", 0.0, 8.0, 3.0, 1.0);
   final Setting<Double> unknownAlpha = Settings.number("UnknownAlpha", 0.0, 255.0, 40.0, 1.0);
   final Setting<Double> deepslateMinY = Settings.number("DeepslateMinY", -64.0, 319.0, 16.0, 1.0);
   final Setting<Double> deepslateMaxY = Settings.number("DeepslateMaxY", -64.0, 319.0, 128.0, 1.0);
   final Map<SURFACELINKARTIFICIALEnum, Setting<Integer>> field_7 = new EnumMap<>(SURFACELINKARTIFICIALEnum.class);
   final Setting<Double> verticalGap = Settings.number("VerticalGap", 0.0, 16.0, 3.0, 1.0);
   final Setting<Double> gardenTypes = Settings.number("GardenTypes", 1.0, 4.0, 2.0, 1.0);
   final Setting<Boolean> requireBudding = Settings.bool("RequireBudding", false);
   final Setting<Boolean> requireGrown = Settings.bool("RequireGrown", false);
   final Map<ChunkPos, Integer> field_8 = new HashMap<>();
   final Map<ChunkPos, Integer> field_9 = new HashMap<>();
   final Setting<Boolean> highlightBlocks;
   final Setting<Integer> chunkColor;
   final Setting<SignalFixedEnum> heightMode;
   final Setting<Double> renderY;
   final Setting<Double> outlineAlpha;
   final Setting<Double> maxMarkers = Settings.number("MaxMarkers", 1.0, 256.0, 64.0, 1.0);
   final Setting<Double> minAirDepth;
   final Setting<Boolean> tracers;
   final Setting<Boolean> chatAlerts = Settings.bool("ChatAlerts", false);
   final Setting<Boolean> soundAlert = Settings.bool("SoundAlert", false);
   final Setting<Boolean> structureFilter = Settings.bool("StructureFilter", true);
   final Setting<Boolean> showOnRegionMap = Settings.bool("ShowOnRegionMap", true);

   boolean contains(BlockPos var1) {
      SignalAtScoreRecord var2 = this.field_3.get(new ChunkPos(var1));
      return var2 != null && var2.at().equals(var1);
   }

   void coloured(SURFACELINKARTIFICIALEnum var1, String var2, int var3) {
      this.fn_1(var1, var2);
      Setting var4 = Settings.color(var2 + "Color", var3);
      this.field_7.put(var1, var4);
      this.fn_3(var4);
   }

   public boolean v3() {
      return this.field_2 == SusDeepSusLightEnum.SusV3;
   }

   boolean advanced() {
      return switch (this.field_2) {
         case SusGrowth, SusGeode, SusLayers, SusScore, SusZone -> true;
         default -> false;
      };
   }

   public boolean dragonVisible() {
      return !this.pointOnly() && this.worldDragon.get();
   }

   public boolean chunkTool() {
      return !this.pointOnly();
   }

   SusChunkFinderModule(SusDeepSusLightEnum var1) {
      super(var1.name(), ModuleCategory.RENDER);
      this.field_2 = var1;

      this.maxY = Settings.number("MaxY", -64.0, 319.0, switch (var1) {
         case SusDeep -> 16.0;
         case SusLight -> 0.0;
         case BaseHunter -> 32.0;
         case BaseFinder -> 2.0;
         default -> 319.0;
      }, 1.0);
      this.zoneRadius = Settings.number("ZoneRadius", 1.0, 4.0, var1 == SusDeepSusLightEnum.BaseFinder ? 2.0 : 1.0, 1.0);
      this.minAirDepth = Settings.number("MinAirDepth", 2.0, 48.0, var1 != SusDeepSusLightEnum.SusBloom && var1 != SusDeepSusLightEnum.SusV2 ? 4.0 : 2.0, 1.0);
      this.separateDetections = Settings.bool("SeparateDetections", var1 == SusDeepSusLightEnum.SuspiciousESP);
      this.smartAdjustment = Settings.bool("SmartAdjustment", var1 != SusDeepSusLightEnum.SusBloom);
      this.enclosure = Settings.bool("Enclosure", var1 == SusDeepSusLightEnum.SusV2);
      this.shaftDistance = Settings.number("ShaftDistance", 0.0, 8.0, var1 == SusDeepSusLightEnum.SusV2 ? 2.0 : 1.0, 1.0);
      this.tracers = Settings.bool("Tracers", var1 == SusDeepSusLightEnum.SusV3);
      this.heightMode = Settings.enumValue("HeightMode", SignalFixedEnum.Signal);
      this.renderY = Settings.number("RenderY", -64.0, 319.0, 63.0, 1.0);
      this.outlineAlpha = Settings.number("OutlineAlpha", 0.0, 255.0, 210.0, 1.0);
      this.highlightBlocks = Settings.bool("HighlightBlocks", var1 != SusDeepSusLightEnum.PlayersChunkFinder);

      int var2 = switch (var1) {
         case SusDeep -> -27186;
         case SusLight -> -13489;
         case BaseHunter -> -30381;
         case BaseFinder -> -12976185;
         case SusChunkFinder -> -12706;
         case ChunkFinder -> -4809985;
         case PlayersChunkFinder -> -12131894;
         case MZSusChunkFinder -> -1071873;
         case SusPaths -> -8858625;
         case SusFarm -> -7934555;
         case SusGarden -> -5901188;
         case CrystalFinder -> -3763201;
         case SusGrowth -> -11998525;
         case SusGeode -> -31789;
         case SusLayers -> -9254401;
         case SusScore -> -12469;
         case SusZone -> -26527;
         case SusBloom -> -367695;
         case SusV2 -> -9379329;
         case SusV3 -> -12718;
         case SusEcho -> -4877313;
         default -> -147879;
      };
      this.scanRadius = Settings.number(
         "ScanRadius",
         1.0,
         var1 == SusDeepSusLightEnum.SusV3 ? 24.0 : (var1 == SusDeepSusLightEnum.SusEcho ? 20.0 : (var1 == SusDeepSusLightEnum.SuspiciousESP ? 32.0 : 16.0)),
         var1 == SusDeepSusLightEnum.SusV3 ? 12.0 : (var1 == SusDeepSusLightEnum.SusEcho ? 10.0 : (var1 == SusDeepSusLightEnum.SuspiciousESP ? 8.0 : 6.0)),
         1.0
      );

      int var3 = switch (var1) {
         case SusDeep -> 4;
         case SusLight -> 2;
         case BaseHunter -> 45;
         case BaseFinder -> 4;
         case SusChunkFinder -> 5;
         default -> 1;
         case SusPaths -> 2;
         case SusFarm -> 12;
         case SusGarden -> 8;
         case CrystalFinder -> 3;
         case SusGrowth -> 5;
         case SusGeode -> 4;
         case SusLayers -> 2;
         case SusScore -> 50;
         case SusZone -> 4;
         case SusBloom -> 3;
         case SusV2 -> 40;
         case SusV3 -> 25;
         case SusEcho -> 4;
         case DeepScan -> 12;
         case PrimeChunkFinder -> 2;
         case StashFinder -> 5;
         case LightFinder -> 2;
         case PlayerActivityV4 -> 28;
         case RtpBaseFinder -> 4;
         case GeodeESP -> 3;
         case ClusterESP -> 3;
      };
      this.sensitivity = Settings.number(
         "Sensitivity",
         1.0,
         var1 == SusDeepSusLightEnum.PlayersChunkFinder
            ? 24.0
            : (
               var1 != SusDeepSusLightEnum.PlayerActivityV4
                     && var1 != SusDeepSusLightEnum.BaseHunter
                     && var1 != SusDeepSusLightEnum.SusScore
                     && var1 != SusDeepSusLightEnum.SusV3
                  ? (var1 == SusDeepSusLightEnum.SusV2 ? 500.0 : (var1 == SusDeepSusLightEnum.SusLayers ? 8.0 : 64.0))
                  : 100.0
            ),
         var3,
         1.0
      );
      this.alpha = Settings.number("Alpha", 0.0, 255.0, this.pointOnly() && this.extended() ? 220.0 : 48.0, 1.0);
      this.chunkColor = Settings.color("ChunkColor", var2);
      this.fn_3(this.scanRadius);
      if (this.field_2 != SusDeepSusLightEnum.MZSusChunkFinder
         && this.field_2 != SusDeepSusLightEnum.LuckyFinder
         && this.field_2 != SusDeepSusLightEnum.CoveredHoleESP
         && this.field_2 != SusDeepSusLightEnum.OneByOneHoles) {
         this.fn_3(this.sensitivity);
      }

      switch (var1) {
         case SusDeep:
            this.fn_3(this.minY, this.maxY, this.structureFilter, this.minSignals);
            this.fn_1(SURFACELINKARTIFICIALEnum.ROTATED, "RotatedDeepslate");
            this.fn_1(SURFACELINKARTIFICIALEnum.HONEY, "BeeHoney");
            this.fn_1(SURFACELINKARTIFICIALEnum.DRIPSTONE, "Dripstone");
            this.fn_1(SURFACELINKARTIFICIALEnum.CLUSTER, "Amethyst");
            this.fn_1(SURFACELINKARTIFICIALEnum.UTILITY, "Workstations");
            break;
         case SusLight:
            this.fn_3(this.minY, this.maxY, this.structureFilter, this.lightFloor, this.verticalGap);
            break;
         case BaseHunter:
            this.fn_3(
               this.minY, this.maxY, this.structureFilter, this.activitySeconds, this.distinctChanges, this.ignoreLocalRadius, this.groupBases, this.zoneRadius
            );
            this.fn_1(SURFACELINKARTIFICIALEnum.ACTIVITY, "BaseChanges");
            this.fn_1(SURFACELINKARTIFICIALEnum.ROOM, "FindRooms");
            this.fn_1(SURFACELINKARTIFICIALEnum.VILLAGER, "FindVillagers");
            break;
         case BaseFinder:
            this.fn_3(this.minY, this.maxY, this.groupBases, this.zoneRadius);
            this.fn_1(SURFACELINKARTIFICIALEnum.STORAGE, "BaseContainers");
            this.fn_1(SURFACELINKARTIFICIALEnum.SPAWNER, "ZoneSpawners");
            this.fn_1(SURFACELINKARTIFICIALEnum.PLAYER, "ZonePlayers");
            break;
         case SusChunkFinder:
            this.fn_3(this.detectionProfile, this.minSignals, this.structureFilter, this.minY, this.maxY);
            this.fn_1(SURFACELINKARTIFICIALEnum.KELP, "GrownKelp");
            this.fn_3(this.kelpMinCount);
            this.fn_1(SURFACELINKARTIFICIALEnum.CAVE_HEAD, "CaveVines");
            this.fn_3(this.caveVinesMinAge, this.caveVinesYoungCancel);
            this.fn_1(SURFACELINKARTIFICIALEnum.VINE_CHAIN, "GrownVines");
            this.fn_3(this.vineMinLength, this.vineRequireGround);
            this.fn_1(SURFACELINKARTIFICIALEnum.BAMBOO, "Bamboo");
            this.fn_3(this.bambooMinHeight);
            this.fn_1(SURFACELINKARTIFICIALEnum.HIVE, "BeeHoney");
            this.fn_1(SURFACELINKARTIFICIALEnum.COCOA, "CocoaPods");
            this.fn_1(SURFACELINKARTIFICIALEnum.CLUSTER, "Amethyst");
            this.fn_3(this.amethystThreshold);
            this.fn_1(SURFACELINKARTIFICIALEnum.ROTATED, "RotatedDeepslate");
            this.fn_1(SURFACELINKARTIFICIALEnum.DRIPSTONE, "Dripstone");
            this.fn_3(this.dripstoneMinLength);
            this.fn_1(SURFACELINKARTIFICIALEnum.MATURE, "MatureCrops");
            this.fn_1(SURFACELINKARTIFICIALEnum.UTILITY, "Workstations");
            this.fn_1(SURFACELINKARTIFICIALEnum.PILLAGER, "Pillagers");
            this.fn_1(SURFACELINKARTIFICIALEnum.LLAMA, "Llamas");
            break;
         case ChunkFinder:
            this.fn_3(this.minY, this.maxY, this.structureFilter);
            this.fn_1(SURFACELINKARTIFICIALEnum.ROTATED, "RotatedDeepslate");
            this.fn_1(SURFACELINKARTIFICIALEnum.COBBLED, "CobbledDeepslate");
            this.fn_1(SURFACELINKARTIFICIALEnum.COLUMN, "BuiltColumn");
            this.fn_1(SURFACELINKARTIFICIALEnum.SAND, "SuspiciousSand");
            this.fn_1(SURFACELINKARTIFICIALEnum.GRAVEL, "SuspiciousGravel");
            this.fn_1(SURFACELINKARTIFICIALEnum.CAVITY, "HiddenCavity");
            this.fn_1(SURFACELINKARTIFICIALEnum.CANE, "SugarCane");
            this.fn_1(SURFACELINKARTIFICIALEnum.CACTUS, "Cactus");
            this.fn_1(SURFACELINKARTIFICIALEnum.LIT_GEODE, "LitGeode");
            this.fn_2(SURFACELINKARTIFICIALEnum.FISH, "Fish", false);
            this.fn_2(SURFACELINKARTIFICIALEnum.HOSTILE, "HostileMobs", false);
            break;
         case PlayersChunkFinder:
            this.fn_3(this.trackSources, this.activitySeconds, this.distinctChanges);
            break;
         case MZSusChunkFinder:
            this.fn_3(
               this.findClusters,
               this.clusterThreshold,
               this.findHoney,
               this.fullHiveCount,
               this.honeyColor,
               this.findSurfaceKelp,
               this.surfaceTipCount,
               this.surfaceGap,
               this.surfaceColor
            );
            break;
         case SusPaths:
            this.fn_3(this.minY, this.maxY, this.structureFilter, this.verticalGap);
            break;
         case SusFarm:
            this.fn_3(this.minY, this.maxY, this.structureFilter);
            break;
         case SusGarden:
            this.fn_3(this.minY, this.maxY, this.structureFilter, this.gardenTypes);
            break;
         case CrystalFinder:
            this.fn_3(this.minY, this.maxY, this.requireBudding);
            break;
         case SusGrowth:
            this.fn_3(this.minY, this.maxY, this.minSignals);
            this.fn_1(SURFACELINKARTIFICIALEnum.KELP, "GrownKelp");
            this.fn_3(this.kelpMinCount);
            this.fn_1(SURFACELINKARTIFICIALEnum.TALL_KELP, "TallKelp");
            this.fn_1(SURFACELINKARTIFICIALEnum.BAMBOO, "Bamboo");
            this.fn_3(this.bambooMinHeight);
            this.fn_1(SURFACELINKARTIFICIALEnum.RIPE_BERRY, "RipeBerries");
            this.fn_1(SURFACELINKARTIFICIALEnum.COCOA, "CocoaPods");
            this.fn_1(SURFACELINKARTIFICIALEnum.HONEY, "BeeHoney");
            this.fn_1(SURFACELINKARTIFICIALEnum.MATURE, "MatureCrops");
            this.fn_1(SURFACELINKARTIFICIALEnum.VINE_CHAIN, "GrownVines");
            this.fn_3(this.vineMinLength, this.vineRequireGround);
            this.fn_1(SURFACELINKARTIFICIALEnum.DRIPSTONE, "Dripstone");
            this.fn_3(this.dripstoneMinLength);
            this.fn_1(SURFACELINKARTIFICIALEnum.CLUSTER, "Amethyst");
            this.fn_3(this.amethystThreshold);
            break;
         case SusGeode:
            this.fn_3(this.minY, this.maxY, this.requireGrown);
            this.fn_1(SURFACELINKARTIFICIALEnum.CLUSTER, "Amethyst");
            this.fn_1(SURFACELINKARTIFICIALEnum.BUD, "CrystalBuds");
            this.fn_1(SURFACELINKARTIFICIALEnum.LIT_GEODE, "LitGeode");
            break;
         case SusLayers:
            this.fn_3(this.minY, this.maxY);
            this.fn_1(SURFACELINKARTIFICIALEnum.CLUSTER, "Amethyst");
            this.fn_1(SURFACELINKARTIFICIALEnum.KELP, "GrownKelp");
            this.fn_3(this.kelpMinCount);
            this.fn_1(SURFACELINKARTIFICIALEnum.CAVE_HEAD, "CaveVines");
            this.fn_3(this.caveVinesMinAge, this.caveVinesYoungCancel);
            this.fn_1(SURFACELINKARTIFICIALEnum.BAMBOO, "Bamboo");
            this.fn_3(this.bambooMinHeight);
            this.fn_1(SURFACELINKARTIFICIALEnum.HONEY, "BeeHoney");
            this.fn_1(SURFACELINKARTIFICIALEnum.LIGHT, "DeepLight");
            this.fn_1(SURFACELINKARTIFICIALEnum.ROTATED, "RotatedDeepslate");
            this.fn_1(SURFACELINKARTIFICIALEnum.SPAWNER, "Spawners");
            break;
         case SusScore:
            this.fn_3(this.minY, this.maxY, this.scorePanel, this.aimScore);
            this.fn_1(SURFACELINKARTIFICIALEnum.SPAWNER, "Spawners");
            this.fn_1(SURFACELINKARTIFICIALEnum.ROTATED, "RotatedDeepslate");
            this.fn_1(SURFACELINKARTIFICIALEnum.HONEY, "BeeHoney");
            this.fn_1(SURFACELINKARTIFICIALEnum.CLUSTER, "Amethyst");
            this.fn_1(SURFACELINKARTIFICIALEnum.KELP, "GrownKelp");
            this.fn_3(this.kelpMinCount);
            this.fn_1(SURFACELINKARTIFICIALEnum.CAVE_HEAD, "CaveVines");
            this.fn_3(this.caveVinesMinAge, this.caveVinesYoungCancel);
            this.fn_1(SURFACELINKARTIFICIALEnum.UTILITY, "Workstations");
            break;
         case SusZone:
            this.fn_3(this.minY, this.maxY, this.zoneRadius, this.zonePlayers, this.zoneSpawners);
            break;
         case SusBloom:
            this.fn_3(
               this.simulationRadius,
               this.scannedNeighbors,
               this.smartAdjustment,
               this.separateDetections,
               this.excludeShafts,
               this.shaftDistance,
               this.minAirDepth
            );
            this.coloured(SURFACELINKARTIFICIALEnum.KELP, "GrownKelp", -13515777);
            this.coloured(SURFACELINKARTIFICIALEnum.CAVE_HEAD, "CaveVines", -21959);
            this.coloured(SURFACELINKARTIFICIALEnum.VINE, "GrownVines", -12132729);
            this.coloured(SURFACELINKARTIFICIALEnum.CLUSTER, "Amethyst", -4812546);
            this.coloured(SURFACELINKARTIFICIALEnum.BAMBOO, "Bamboo", -3805354);
            this.coloured(SURFACELINKARTIFICIALEnum.COCOA, "CocoaPods", -2193563);
            this.coloured(SURFACELINKARTIFICIALEnum.HONEY, "BeeHoney", -10151);
            break;
         case SusV2:
            this.fn_3(
               this.simulationRadius,
               this.smartAdjustment,
               this.enclosure,
               this.showWeak,
               this.unknownAlpha,
               this.excludeShafts,
               this.shaftDistance,
               this.minAirDepth,
               this.checkSoil,
               this.checkClimate
            );
            break;
         case SusV3:
         case SusEcho:
            if (var1 == SusDeepSusLightEnum.SusV3) {
               this.fn_3(this.scorePanel, this.aimScore);
            } else {
               this.fn_3(this.showWeak, this.unknownAlpha);
               this.fn_1(SURFACELINKARTIFICIALEnum.BAMBOO, "Bamboo");
               this.fn_1(SURFACELINKARTIFICIALEnum.LIGHT, "DeepLight");
            }

            this.fn_1(SURFACELINKARTIFICIALEnum.SPAWNER, "Spawners");
            this.fn_1(SURFACELINKARTIFICIALEnum.CLUSTER, "Amethyst");
            this.fn_1(SURFACELINKARTIFICIALEnum.KELP, "GrownKelp");
            this.fn_1(SURFACELINKARTIFICIALEnum.CAVE_HEAD, "CaveVines");
            this.fn_1(SURFACELINKARTIFICIALEnum.HIVE, "BeeHoney");
            this.fn_1(SURFACELINKARTIFICIALEnum.ROTATED, "RotatedDeepslate");
            break;
         case DeepScan:
         case StashFinder:
            this.fn_3(this.minY, this.maxY, this.zoneRadius);
            break;
         case PrimeChunkFinder:
            this.fn_3(this.activitySeconds);
            break;
         case ChunkFinderBetter:
         case HoleTunnelESP:
            this.fn_3(this.minAirDepth, this.minY, this.maxY);
            break;
         case TunnelBaseFinder:
            ModulesHelper_15.fn_1(this);
            this.fn_3(
               ModulesHelper_15.digTunnel,
               ModulesHelper_15.tunnelLength,
               ModulesHelper_15.detourWidth,
               ModulesHelper_15.tunnelPin,
               this.minAirDepth,
               this.minY,
               this.maxY
            );
            break;
         case SeedChunkFinder:
            this.fn_3(this.serverSeed);
            break;
         case LightFinder:
            this.fn_3(this.lightFloor, this.minY, this.maxY);
         case LuckyFinder:
         case OneByOneHoles:
         default:
            break;
         case PlayerActivityV4:
            this.fn_3(this.showRaidedBases, this.whyMarked, this.skipVisited, this.structureFilter);
            this.fn_1(SURFACELINKARTIFICIALEnum.SURFACE_LINK, "SurfaceLink");
            this.fn_1(SURFACELINKARTIFICIALEnum.ARTIFICIAL, "ArtificialBlocks");
            this.fn_1(SURFACELINKARTIFICIALEnum.GAZE, "MobGaze");
            this.fn_1(SURFACELINKARTIFICIALEnum.SHIELD, "DespawnShield");
            break;
         case SusSurface:
         case SusRooms:
            this.fn_3(this.structureFilter);
            break;
         case CaveAnalyzer:
            this.fn_3(this.serverSeed, this.structureFilter, this.minY, this.maxY);
            break;
         case SmartTunnelGuide:
            this.fn_3(this.skipVisited, this.structureFilter, this.minY, this.maxY);
            break;
         case RtpBaseFinder:
            this.fn_3(this.minY, this.maxY, this.activitySeconds);
            break;
         case MediaBaseFinder:
            AntiVanishModule.field_2 = this;
            this.fn_3(
               AntiVanishModule.mediaNames,
               AntiVanishModule.staffNames,
               AntiVanishModule.includeStaff,
               AntiVanishModule.goliath,
               AntiVanishModule.showHistory,
               AntiVanishModule.joinLeave,
               AntiVanishModule.saveLastSeen,
               AntiVanishModule.locationBeams,
               AntiVanishModule.alertRadius,
               this.activitySeconds
            );
            break;
         case NetheriteFinder:
         case GeodeESP:
         case ClusterESP:
         case BedrockVoidESP:
         case BeehiveESP:
         case KelpESP:
            this.fn_3(this.minY, this.maxY);
            break;
         case SuspiciousESP:
            this.fn_3(this.separateDetections, this.renderY);
            this.fn_1(SURFACELINKARTIFICIALEnum.TRADER, "WanderingTraders");
            this.fn_1(SURFACELINKARTIFICIALEnum.VILLAGER, "Villagers");
            this.fn_1(SURFACELINKARTIFICIALEnum.ZOMBIE_VILLAGER, "ZombieVillagers");
            this.fn_1(SURFACELINKARTIFICIALEnum.LLAMA, "Llamas");
            this.fn_1(SURFACELINKARTIFICIALEnum.PILLAGER, "Pillagers");
            this.fn_2(SURFACELINKARTIFICIALEnum.ESP_SLATE, "Deepslate", false);
            this.fn_3(this.deepslateMinY, this.deepslateMaxY);
            this.fn_1(SURFACELINKARTIFICIALEnum.ROTATED, "RotatedDeepslate");
            this.fn_1(SURFACELINKARTIFICIALEnum.VINE, "GrownVines");
            this.fn_1(SURFACELINKARTIFICIALEnum.KELP, "GrownKelp");
            this.fn_3(this.kelpMinCount);
            this.fn_1(SURFACELINKARTIFICIALEnum.CLUSTER, "Amethyst");
            break;
         case CoveredHoleESP:
            this.fn_3(this.minAirDepth);
      }

      if (!this.pointOnly()) {
         this.fn_3(this.worldDragon, this.dragonSize, this.dragonSpeed, this.dragonSparks, this.field_1.cornerAlert, this.field_1.dragonFlight);
      }

      if (!this.pointOnly()) {
         this.fn_3(this.heightMode, this.renderY, this.highlightBlocks, this.outlineAlpha);
      }

      this.fn_3(this.tracers, this.chunkColor, this.alpha, this.maxMarkers, this.chatAlerts, this.soundAlert, this.showOnRegionMap);
   }

   private void fn_1(SURFACELINKARTIFICIALEnum var1, String var2) {
      this.fn_2(var1, var2, true);
   }

   private void fn_2(SURFACELINKARTIFICIALEnum var1, String var2, boolean var3) {
      Setting var4 = Settings.bool(var2, var3);
      this.field_6.put(var1, var4);
      this.field_5.add(var4);
   }

   private void fn_3(Setting<?>... var1) {
      Collections.addAll(this.field_5, var1);
   }

   @Override
   public List<Setting<?>> settings() {
      return Collections.unmodifiableList(this.field_5);
   }

   @Override
   protected void onEnable() {
      SusHudOverlay.fn_6(this);
   }

   @Override
   protected void onDisable() {
      SusHudOverlay.fn_7(this);
      if (this.field_2 == SusDeepSusLightEnum.TunnelBaseFinder) {
         ModulesHelper_15.fn_7(MinecraftClient.getInstance(), null);
      }
   }

   void clear() {
      this.field_9.clear();
      this.field_8.clear();
      this.field_3.clear();
      this.field_1.clear();
      this.field_4 = -100L;
   }

   boolean pointOnly() {
      return switch (this.field_2) {
         case NetheriteFinder, GeodeESP, ClusterESP, BedrockVoidESP, HoleTunnelESP, BeehiveESP, KelpESP, SuspiciousESP, CoveredHoleESP, OneByOneHoles -> true;
         default -> false;
      };
   }

   public boolean extended() {
      return switch (this.field_2) {
         case SusDeep, SusLight, BaseHunter, BaseFinder, SusPaths, SusGarden, CrystalFinder, SusBloom, SusV2, SusV3, SusEcho, DeepScan, PrimeChunkFinder, ChunkFinderBetter, TunnelBaseFinder, StashFinder, SeedChunkFinder, LightFinder, LuckyFinder, PlayerActivityV4, SusSurface, SusRooms, CaveAnalyzer, SmartTunnelGuide, RtpBaseFinder, MediaBaseFinder, NetheriteFinder, GeodeESP, ClusterESP, BedrockVoidESP, HoleTunnelESP, BeehiveESP, KelpESP, SuspiciousESP -> true;
         default -> false;
      };
   }

   boolean needHoles() {
      return switch (this.field_2) {
         case SusBloom, SusV2 -> false;
         case ChunkFinderBetter, TunnelBaseFinder, HoleTunnelESP, CoveredHoleESP, OneByOneHoles -> true;
         default -> this.on(SURFACELINKARTIFICIALEnum.CAVITY);
      };
   }

   boolean on(SURFACELINKARTIFICIALEnum var1) {
      Setting var2 = this.field_6.get(var1);
      return var2 != null && (Boolean)var2.get();
   }

   int tint(SURFACELINKARTIFICIALEnum var1) {
      if (this.field_2 == SusDeepSusLightEnum.SuspiciousESP && this.separateDetections.get()) {
         return switch (var1) {
            case TRADER, VILLAGER -> -11868528;
            case LLAMA -> -21687;
            case PILLAGER, ZOMBIE_VILLAGER -> -40592;
            case ESP_SLATE -> -12205825;
            case ROTATED -> -36136;
            case VINE -> -8850858;
            case KELP -> -12520474;
            case CLUSTER -> -4487425;
            default -> this.chunkColor.get();
         };
      } else {
         if (this.field_2 == SusDeepSusLightEnum.SusBloom && this.separateDetections.get() && this.field_7.containsKey(var1)) {
            return this.field_7.get(var1).get();
         }

         if (this.field_2 == SusDeepSusLightEnum.MZSusChunkFinder) {
            if (var1 == SURFACELINKARTIFICIALEnum.HONEY) {
               return this.honeyColor.get();
            }

            if (var1 == SURFACELINKARTIFICIALEnum.SURFACE_KELP) {
               return this.surfaceColor.get();
            }
         }

         return this.chunkColor.get();
      }
   }

   private SignalAtScoreRecord fn_4(ScanHelper_5 var1) {
      if (var1 == null) {
         return null;
      }

      ArrayList var2 = new ArrayList(3);
      if (this.findClusters.get() && var1.n(SURFACELINKARTIFICIALEnum.CLUSTER) > this.clusterThreshold.get()) {
         var2.add(
            new SignalAtCountRecord(SURFACELINKARTIFICIALEnum.CLUSTER, var1.first(SURFACELINKARTIFICIALEnum.CLUSTER), var1.n(SURFACELINKARTIFICIALEnum.CLUSTER))
         );
      }

      if (this.findHoney.get() && var1.n(SURFACELINKARTIFICIALEnum.HONEY) >= this.fullHiveCount.get()) {
         var2.add(
            new SignalAtCountRecord(SURFACELINKARTIFICIALEnum.HONEY, var1.first(SURFACELINKARTIFICIALEnum.HONEY), var1.n(SURFACELINKARTIFICIALEnum.HONEY))
         );
      }

      if (this.findSurfaceKelp.get() && var1.n(SURFACELINKARTIFICIALEnum.SURFACE_KELP) >= this.surfaceTipCount.get()) {
         int var3 = 0;
         BlockPos var4 = null;

         for (AtValueExtraRecord var6 : var1.details(SURFACELINKARTIFICIALEnum.SURFACE_KELP)) {
            if (var6.value() <= this.surfaceGap.get()) {
               if (var4 == null) {
                  var4 = var6.at();
               }

               var3++;
            }
         }

         if (var3 >= this.surfaceTipCount.get()) {
            var2.add(new SignalAtCountRecord(SURFACELINKARTIFICIALEnum.SURFACE_KELP, var4, var3));
         }
      }

      if (var2.isEmpty()) {
         return null;
      }

      SignalAtCountRecord var7 = (SignalAtCountRecord)var2.getFirst();
      return new SignalAtScoreRecord(var7.signal(), var7.at(), var7.count(), false, List.copyOf(var2));
   }

   public int results() {
      return this.field_3.size();
   }

   public boolean fixedHeight() {
      return this.field_2 == SusDeepSusLightEnum.SuspiciousESP || this.heightMode.get() == SignalFixedEnum.Fixed;
   }

   public double markerY(BlockPos var1) {
      return (this.fixedHeight() ? this.renderY.get() : var1.getY()) + 0.04;
   }

   public int range() {
      return this.scanRadius.get().intValue();
   }

   boolean within(BlockPos var1) {
      return var1.getY() >= this.minY.get() && var1.getY() <= this.maxY.get();
   }

   boolean matches(SURFACELINKARTIFICIALEnum var1, AtValueExtraRecord var2) {
      if (!this.within(var2.at())) {
         return false;
      }

      return switch (var1) {
         case VINE_CHAIN -> var2.value() >= this.vineMinLength.get() && (!this.vineRequireGround.get() || var2.extra());
         case CAVE_HEAD -> var2.value() >= this.caveVinesMinAge.get();
         case BAMBOO -> var2.value() >= this.bambooMinHeight.get() && var2.extra();
         case DRIPSTONE -> var2.value() >= this.dripstoneMinLength.get();
         case HIVE -> var2.value() == 5;
         default -> true;
      };
   }

   private int fn_5(SURFACELINKARTIFICIALEnum var1, int var2) {
      if (this.field_2 == SusDeepSusLightEnum.ChunkFinder) {
         return var2;
      }

      return switch (var1) {
         case LLAMA, PILLAGER -> var2 >= 3 ? 2 : 0;
         default -> Math.min(5, var2 + 1);
         case ROTATED -> Math.min(8, var2 * 3);
         case KELP -> var2 >= this.kelpMinCount.get() ? 3 : 0;
         case CLUSTER -> var2 >= this.amethystThreshold.get() ? 3 : 0;
         case MATURE -> var2 >= 4 ? 3 : 0;
         case UTILITY -> Math.min(6, var2 * 2);
      };
   }

   SURFACELINKARTIFICIALEnum individual() {
      return switch (this.field_2) {
         case SusFarm -> SURFACELINKARTIFICIALEnum.MATURE;
         default -> null;
      };
   }

   SignalAtScoreRecord evaluate(ScanHelper_5 var1, ScanHelper_5 var2) {
      if (this.extended()) {
         return ScanHelper_19.fn_15(this, var1, var2);
      }

      if (this.advanced()) {
         return ScanHelper_12.fn_2(this, var1, var2);
      }

      if (this.field_2 == SusDeepSusLightEnum.MZSusChunkFinder) {
         return this.fn_4(var1);
      }

      if (this.pointOnly()) {
         SURFACELINKARTIFICIALEnum var17 = this.field_2 == SusDeepSusLightEnum.CoveredHoleESP ? SURFACELINKARTIFICIALEnum.HOLE : SURFACELINKARTIFICIALEnum.CELL;
         return var1.first(var17) != null && (var17 != SURFACELINKARTIFICIALEnum.HOLE || !(var1.field_15 < this.minAirDepth.get()))
            ? new SignalAtScoreRecord(var17, var1.first(var17), var1.n(var17), false)
            : null;
      }

      if (this.field_2 == SusDeepSusLightEnum.PlayersChunkFinder) {
         if (var2 == null) {
            return null;
         } else if (this.trackSources.get() != PlayersChangesEnum.Changes && var2.n(SURFACELINKARTIFICIALEnum.PLAYER) >= this.sensitivity.get()) {
            return new SignalAtScoreRecord(
               SURFACELINKARTIFICIALEnum.PLAYER, var2.first(SURFACELINKARTIFICIALEnum.PLAYER), var2.n(SURFACELINKARTIFICIALEnum.PLAYER), false
            );
         } else {
            return this.trackSources.get() != PlayersChangesEnum.Players && var2.n(SURFACELINKARTIFICIALEnum.ACTIVITY) >= this.distinctChanges.get()
               ? new SignalAtScoreRecord(
                  SURFACELINKARTIFICIALEnum.ACTIVITY, var2.first(SURFACELINKARTIFICIALEnum.ACTIVITY), var2.n(SURFACELINKARTIFICIALEnum.ACTIVITY), true
               )
               : null;
         }
      } else if (var1 != null && (!this.structureFilter.get() || !var1.structure())) {
         SURFACELINKARTIFICIALEnum var3 = this.individual();
         if (var3 != null) {
            Map<Integer, FirstCountRecord> var18 = var1.field_32.get(var3);
            if (var18 == null) {
               return null;
            }

            int var19 = 0;
            int var20 = 0;
            BlockPos var21 = null;

            for (FirstCountRecord var23 : var18.values()) {
               if (this.within(var23.first())) {
                  var19 += var23.count();
                  if (var23.count() > var20) {
                     var21 = var23.first();
                     var20 = var23.count();
                  }
               }
            }

            return var21 != null && var19 >= this.sensitivity.get()
               ? new SignalAtScoreRecord(var3, var21, var19, false, List.of(new SignalAtCountRecord(var3, var21, var19)))
               : null;
         } else {
            int var4 = 0;
            int var5 = 0;
            int var6 = 0;
            SURFACELINKARTIFICIALEnum var7 = null;
            BlockPos var8 = null;
            Iterator var9 = this.field_6.entrySet().iterator();

            while (true) {
               SURFACELINKARTIFICIALEnum var11;
               label171:
               while (true) {
                  if (!var9.hasNext()) {
                     if (var8 != null
                        && !(var4 < this.sensitivity.get())
                        && (this.field_2 != SusDeepSusLightEnum.SusChunkFinder || !(var5 < this.minSignals.get()))) {
                        return new SignalAtScoreRecord(var7, var8, var4, false);
                     }

                     return null;
                  }

                  Entry var10 = (Entry)var9.next();
                  if ((Boolean)((Setting)var10.getValue()).get()) {
                     var11 = (SURFACELINKARTIFICIALEnum)var10.getKey();
                     if (this.field_2 != SusDeepSusLightEnum.SusChunkFinder || this.detectionProfile.get() != ClassicExtendedEnum.Classic) {
                        break;
                     }

                     switch (var11) {
                        case LLAMA:
                        case PILLAGER:
                        case DRIPSTONE:
                        case MATURE:
                        case UTILITY:
                           break;
                        case ZOMBIE_VILLAGER:
                        case ESP_SLATE:
                        case ROTATED:
                        case VINE:
                        case KELP:
                        case CLUSTER:
                        case VINE_CHAIN:
                        case CAVE_HEAD:
                        case BAMBOO:
                        case HIVE:
                        default:
                           break label171;
                     }
                  }
               }
               ScanHelper_5 var12 = switch (var11) {
                  case LLAMA, PILLAGER, HOSTILE, FISH -> var2;
                  default -> var1;
               };
               if (var12 != null && var12.n(var11) != 0) {
                  int var13 = 0;
                  BlockPos var14 = null;
                  if (!var12.details(var11).isEmpty()) {
                     for (AtValueExtraRecord var26 : var12.details(var11)) {
                        if (this.matches(var11, var26)) {
                           if (var14 == null) {
                              var14 = var26.at();
                           }

                           var13++;
                        } else if (var11 == SURFACELINKARTIFICIALEnum.CAVE_HEAD && this.caveVinesYoungCancel.get() && this.within(var26.at())) {
                           var13 = 0;
                           break;
                        }
                     }
                  } else {
                     for (BlockPos var16 : var12.samples(var11)) {
                        if (this.within(var16)) {
                           if (var14 == null) {
                              var14 = var16;
                           }

                           var13++;
                        }
                     }

                     if (this.minY.get() <= -64.0 && this.maxY.get() >= 319.0) {
                        var13 = var12.n(var11);
                     }
                  }

                  if (var13 != 0) {
                     int var25 = this.fn_5(var11, var13);
                     if (var25 != 0) {
                        if (var25 > var6) {
                           var6 = var25;
                           var7 = var11;
                           var8 = var14;
                        }

                        var5++;
                        var4 += var25;
                     }
                  }
               }
            }
         }
      } else {
         return null;
      }
   }
}
