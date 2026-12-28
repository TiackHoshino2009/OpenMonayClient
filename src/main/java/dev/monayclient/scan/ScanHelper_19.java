package dev.monayclient.scan;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.random.RandomSplitter;
import net.minecraft.util.math.random.Xoroshiro128PlusPlusRandom;

final class ScanHelper_19 {
   static RandomSplitter field_1;
   static RandomSplitter field_2;
   static String field_3 = "";
   static boolean field_4;
   static String field_5 = "";
   static final Map<ChunkPos, LinkedHashMap<BlockPos, Long>> field_6 = new LinkedHashMap<>();
   static final Map<ChunkPos, LinkedHashMap<BlockPos, Long>> field_7 = new LinkedHashMap<>();
   static long field_8;
   static long field_9;
   static ChunkPos field_10;
   static ChunkPos field_11;
   static boolean field_12;
   static final SURFACELINKARTIFICIALEnum[] field_13 = new SURFACELINKARTIFICIALEnum[]{
      SURFACELINKARTIFICIALEnum.TRADER,
      SURFACELINKARTIFICIALEnum.VILLAGER,
      SURFACELINKARTIFICIALEnum.ZOMBIE_VILLAGER,
      SURFACELINKARTIFICIALEnum.LLAMA,
      SURFACELINKARTIFICIALEnum.PILLAGER,
      SURFACELINKARTIFICIALEnum.ROTATED,
      SURFACELINKARTIFICIALEnum.ESP_SLATE,
      SURFACELINKARTIFICIALEnum.VINE,
      SURFACELINKARTIFICIALEnum.KELP,
      SURFACELINKARTIFICIALEnum.CLUSTER
   };

   static int fn_1(SusChunkFinderModule var0) {
      return 16 | (var0.excludeShafts.get() ? 2048 : 0) | switch (var0.field_2) {
         case SusLight -> 66080;
         case SusDeep, BaseHunter, SusPaths -> 65568;
         case PlayerActivityV4, SusRooms, SusSurface, MediaBaseFinder -> 67584;
         case SmartTunnelGuide, CaveAnalyzer -> 65568;
         case SusV2 -> 32768 | (var0.checkSoil.get() ? 4096 : 0) | (var0.checkClimate.get() ? 8192 : 0);
         case SusBloom -> 32768;
         case SusV3, SusEcho -> 16384;
         case TunnelBaseFinder, HoleTunnelESP, ChunkFinderBetter -> 32;
         case BedrockVoidESP -> 64;
         case ClusterESP, DeepScan -> 128;
         case SeedChunkFinder -> 256;
         case LightFinder -> 512;
         case NetheriteFinder -> 1024;
         default -> 0;
      };
   }

   static boolean fn_2(MinecraftClient var0) {
      String var1 = "";

      for (SusChunkFinderModule var3 : SusHudOverlay.field_1) {
         if (var3.field_2 == SusDeepSusLightEnum.SeedChunkFinder) {
            var1 = var3.serverSeed.get().strip();
         }
      }

      String var10 = var0.getNetworkHandler() == null ? null : var0.getNetworkHandler().getBrand();
      boolean var11 = var10 != null && var10.contains("DonutFolia");
      boolean var4 = var11 != field_4;
      field_4 = var11;
      String var5 = "";

      for (SusChunkFinderModule var7 : SusHudOverlay.field_1) {
         if (var7.field_2 == SusDeepSusLightEnum.CaveAnalyzer) {
            var5 = var7.serverSeed.get().strip();
         }
      }

      if (!var5.equals(field_3)) {
         field_3 = var5;
         field_2 = null;
         var4 = true;
         if (!var5.isEmpty() && var0.getServer() == null) {
            try {
               field_2 = new Xoroshiro128PlusPlusRandom(Long.parseLong(var5)).nextSplitter().split("minecraft:deepslate").nextSplitter();
            } catch (NumberFormatException var9) {
            }
         }
      }

      if (!var1.equals(field_5)) {
         field_5 = var1;
         field_1 = null;
         var4 = true;
         if (!var1.isEmpty()) {
            try {
               field_1 = new Xoroshiro128PlusPlusRandom(Long.parseLong(var1)).nextSplitter().split("minecraft:deepslate").nextSplitter();
            } catch (NumberFormatException var8) {
            }
         }
      }

      return var4;
   }

   static void fn_3(SusDeepSusLightEnum var0) {
      if (var0 == SusDeepSusLightEnum.PrimeChunkFinder) {
         field_6.clear();
      }

      if (var0 == SusDeepSusLightEnum.MediaBaseFinder) {
         field_7.clear();
      }

      if (var0 == SusDeepSusLightEnum.LuckyFinder) {
         field_10 = null;
      }

      if (var0 == SusDeepSusLightEnum.RtpBaseFinder) {
         field_11 = null;
         field_12 = false;
      }
   }

   static void fn_4() {
      field_6.clear();
      field_7.clear();
      field_11 = null;
      field_10 = null;
      field_12 = false;
      field_2 = null;
      field_1 = null;
      field_5 = "";
      field_3 = "";
   }

   static void fn_5(ChunkPos var0) {
      field_6.remove(var0);
      field_7.remove(var0);
   }

   static void fn_6(Map<ChunkPos, LinkedHashMap<BlockPos, Long>> var0, ChunkPos var1, BlockPos var2, long var3) {
      LinkedHashMap var5 = var0.computeIfAbsent(var1, var0x -> new LinkedHashMap());
      var5.remove(var2);
      var5.put(var2.toImmutable(), var3);
      if (var5.size() > 64) {
         var5.pollFirstEntry();
      }
   }

   static void fn_7(ChunkPos var0, BlockPos var1, long var2, BlockState var4, BlockState var5) {
      for (SusChunkFinderModule var7 : SusHudOverlay.field_1) {
         if (var7.field_2 == SusDeepSusLightEnum.PrimeChunkFinder && var1.getY() < 0 && var4 != var5 && var4.getLuminance() != var5.getLuminance()) {
            fn_6(field_6, var0, var1, var2);
         }

         if (var7.field_2 == SusDeepSusLightEnum.SusV2
            && field_4
            && var5.isOf(Blocks.KELP)
            && (Integer)var5.get(Properties.AGE_25) > 0
            && (Integer)var5.get(Properties.AGE_25) < 25
            && SusHudOverlay.field_10.getBlockState(var1.up()).isOf(Blocks.WATER)) {
            var7.field_9.merge(var0, 1, Math::max);
         }
      }
   }

   static void fn_8(Map<ChunkPos, LinkedHashMap<BlockPos, Long>> var0, long var1, SURFACELINKARTIFICIALEnum var3) {
      var0.entrySet().removeIf(var3x -> {
         LinkedHashMap<BlockPos, Long> var4 = var3x.getValue();
         var4.values().removeIf(var2x -> var2x < var1);
         if (!var4.isEmpty() && SusHudOverlay.field_2.containsKey(var3x.getKey())) {
            ScanHelper_5 var5 = SusHudOverlay.field_3.computeIfAbsent(var3x.getKey(), ScanHelper_5::new);
            var4.keySet().forEach(var2x -> var5.add(var3, var2x));
            return false;
         } else {
            return true;
         }
      });
   }

   static void fn_9(MinecraftClient var0, long var1) {
      for (SusChunkFinderModule var4 : SusHudOverlay.field_1) {
         switch (var4.field_2) {
            case MediaBaseFinder:
               AntiVanishModule.fn_8(var2 -> fn_6(field_7, new ChunkPos(var2), var2, var1));
               fn_8(field_7, var1 - 20L * var4.activitySeconds.get().intValue(), SURFACELINKARTIFICIALEnum.SIGHTING);
               break;
            case PrimeChunkFinder:
               fn_8(field_6, var1 - 20L * var4.activitySeconds.get().intValue(), SURFACELINKARTIFICIALEnum.DEEP_CHANGE);
               break;
            case RtpBaseFinder:
               ChunkPos var7 = var0.player.getChunkPos();
               if (field_11 == null || var7.getChebyshevDistance(field_11) >= 8) {
                  field_9 = var1 + 20L * var4.activitySeconds.get().intValue();
               }

               field_11 = var7;
               field_12 = var1 <= field_9;
               break;
            case LuckyFinder:
               ChunkPos var5 = var0.player.getChunkPos();
               if (field_10 == null || !SusHudOverlay.field_2.containsKey(field_10) || var5.getChebyshevDistance(field_10) > var4.range() || var1 >= field_8) {
                  List var6 = SusHudOverlay.field_2.keySet().stream().filter(var2 -> var5.getChebyshevDistance(var2) <= var4.range()).toList();
                  if (!var6.isEmpty()) {
                     field_10 = (ChunkPos)var6.get(ThreadLocalRandom.current().nextInt(var6.size()));
                     field_8 = var1 + 400L;
                  }
               }
         }
      }
   }

   static SignalAtScoreRecord fn_10(SusChunkFinderModule var0, ScanHelper_5 var1) {
      ScanHelper_10 var2 = var1.field_18;
      boolean var3 = var0.v3();
      int var4 = 0;
      int var5 = 0;
      int var6 = 0;
      SURFACELINKARTIFICIALEnum var7 = null;
      BlockPos var8 = null;

      for (int var9 = 0; var9 < var2.field_5.length; var9++) {
         SURFACELINKARTIFICIALEnum var10 = ScanHelper_10.field_2[var9];
         int var11 = var2.field_5[var9];
         if (var0.on(var10) && var11 != 0) {
            if (!var3 && var10 == SURFACELINKARTIFICIALEnum.CLUSTER) {
               var11 -= var2.field_11;
            }

            int var12 = var10 == SURFACELINKARTIFICIALEnum.SPAWNER ? var11 * (var3 ? 22 : 3) : var11;
            if (var3 && var10 != SURFACELINKARTIFICIALEnum.SPAWNER) {
               int var13 = Math.min(12 - var6, var11);
               var6 += var13;
               var12 = 4 * var13;
            }

            if (var12 > var5) {
               var7 = var10;
               var8 = var2.field_6[var9];
               var5 = var12;
            }

            var4 += var12;
         }
      }

      if (var7 == null) {
         return null;
      }

      if (var3) {
         var4 = Math.min(100, var4);
         var0.field_8.put(var1.field_5, var4);
      }

      boolean var14 = var4 < var0.sensitivity.get();
      return !var14 || !var3 && var0.showWeak.get() && var4 >= Math.max(1, var0.sensitivity.get().intValue() / 2)
         ? new SignalAtScoreRecord(var7, var8, var4, var14)
         : null;
   }

   static boolean fn_11(SURFACELINKARTIFICIALEnum var0) {
      return var0 == SURFACELINKARTIFICIALEnum.TRADER
         || var0 == SURFACELINKARTIFICIALEnum.VILLAGER
         || var0 == SURFACELINKARTIFICIALEnum.ZOMBIE_VILLAGER
         || var0 == SURFACELINKARTIFICIALEnum.LLAMA
         || var0 == SURFACELINKARTIFICIALEnum.PILLAGER;
   }

   static boolean fn_12(SusChunkFinderModule var0, ScanHelper_5 var1, SURFACELINKARTIFICIALEnum var2) {
      return var0.on(var2) && var1 != null && var1.n(var2) > 0 && (var2 != SURFACELINKARTIFICIALEnum.KELP || var1.n(var2) >= var0.kelpMinCount.get());
   }

   static boolean fn_13(SusChunkFinderModule var0, ScanHelper_5 var1, SURFACELINKARTIFICIALEnum var2, BlockPos var3) {
      if (!var0.within(var3)) {
         return false;
      } else if (var2 == SURFACELINKARTIFICIALEnum.ESP_SLATE || var0.field_2 == SusDeepSusLightEnum.SuspiciousESP && var2 == SURFACELINKARTIFICIALEnum.ROTATED) {
         return var3.getY() >= var0.deepslateMinY.get() && var3.getY() <= var0.deepslateMaxY.get();
      } else {
         return var2 == SURFACELINKARTIFICIALEnum.HOLE ? var1.field_6.getOrDefault(var3, 0).intValue() >= var0.minAirDepth.get() : true;
      }
   }

   static SignalAtScoreRecord fn_14(SusChunkFinderModule var0, ScanHelper_5 var1, ScanHelper_5 var2, SURFACELINKARTIFICIALEnum... var3) {
      SURFACELINKARTIFICIALEnum var4 = null;
      BlockPos var5 = null;
      int var6 = 0;

      for (SURFACELINKARTIFICIALEnum var10 : var3) {
         ScanHelper_5 var11 = !fn_11(var10) && var10 != SURFACELINKARTIFICIALEnum.DEEP_CHANGE && var10 != SURFACELINKARTIFICIALEnum.SIGHTING ? var1 : var2;
         if (var11 != null && var11.n(var10) != 0 && (var0.field_2 != SusDeepSusLightEnum.SuspiciousESP || fn_12(var0, var11, var10))) {
            Map<Integer, FirstCountRecord> var12 = var11.field_32.get(var10);
            if (var10 == SURFACELINKARTIFICIALEnum.LAMP) {
               for (AtValueExtraRecord var18 : var11.details(var10)) {
                  if (var0.within(var18.at()) && var18.value() >= var0.lightFloor.get()) {
                     if (var5 == null) {
                        var5 = var18.at();
                        var4 = var10;
                     }

                     var6++;
                  }
               }
            } else if (var12 != null) {
               for (FirstCountRecord var17 : var12.values()) {
                  if (var0.within(var17.first())) {
                     if (var5 == null) {
                        var5 = var17.first();
                        var4 = var10;
                     }

                     var6 += var17.count();
                  }
               }
            } else if (var0.minY.get() == -64.0
               && var0.maxY.get() == 319.0
               && var10 != SURFACELINKARTIFICIALEnum.HOLE
               && var10 != SURFACELINKARTIFICIALEnum.ESP_SLATE
               && var10 != SURFACELINKARTIFICIALEnum.ROTATED) {
               if (var5 == null) {
                  var5 = var11.first(var10);
                  var4 = var10;
               }

               var6 += var11.n(var10);
            } else {
               for (BlockPos var14 : var11.samples(var10)) {
                  if (fn_13(var0, var11, var10, var14)) {
                     if (var5 == null) {
                        var5 = var14;
                        var4 = var10;
                     }

                     var6++;
                  }
               }
            }
         }
      }

      return var5 != null && !(var6 < var0.sensitivity.get()) ? new SignalAtScoreRecord(var4, var5, var6, false) : null;
   }

   static SignalAtScoreRecord fn_15(SusChunkFinderModule var0, ScanHelper_5 var1, ScanHelper_5 var2) {
      if (var1 == null) {
         return null;
      }

      return switch (var0.field_2) {
         case SusLight, SusDeep, BaseHunter, BaseFinder -> ScanHelper_9.fn_7(var0, var1, var2);
         case SusPaths, SusGarden, CrystalFinder -> ScanHelper_4.fn_2(var0, var1);
         case PlayerActivityV4, SusRooms, SusSurface, SmartTunnelGuide, CaveAnalyzer -> ScanHelper_20.fn_6(var0, var1, var2);
         case MediaBaseFinder -> fn_14(var0, var1, var2, SURFACELINKARTIFICIALEnum.SIGHTING);
         default -> null;
         case SusV3, SusEcho -> fn_10(var0, var1);
         case TunnelBaseFinder, HoleTunnelESP -> fn_14(var0, var1, var2, SURFACELINKARTIFICIALEnum.TUNNEL, SURFACELINKARTIFICIALEnum.HOLE);
         case ChunkFinderBetter -> fn_14(
            var0,
            var1,
            var2,
            SURFACELINKARTIFICIALEnum.HOLE,
            SURFACELINKARTIFICIALEnum.CAVITY,
            SURFACELINKARTIFICIALEnum.COLUMN,
            SURFACELINKARTIFICIALEnum.TUNNEL,
            SURFACELINKARTIFICIALEnum.ROTATED
         );
         case BedrockVoidESP -> fn_14(var0, var1, var2, SURFACELINKARTIFICIALEnum.ROCK_GAP);
         case ClusterESP -> fn_14(var0, var1, var2, SURFACELINKARTIFICIALEnum.OPEN_BUD);
         case DeepScan -> fn_14(var0, var1, var2, SURFACELINKARTIFICIALEnum.GROWTH_POINTS);
         case SeedChunkFinder -> field_1 == null ? null : fn_14(var0, var1, var2, SURFACELINKARTIFICIALEnum.SEED_SHIFT);
         case LightFinder -> fn_14(var0, var1, var2, SURFACELINKARTIFICIALEnum.LAMP);
         case NetheriteFinder -> fn_14(var0, var1, var2, SURFACELINKARTIFICIALEnum.DEBRIS);
         case PrimeChunkFinder -> fn_14(var0, var1, var2, SURFACELINKARTIFICIALEnum.DEEP_CHANGE);
         case RtpBaseFinder -> field_12 ? fn_14(var0, var1, var2, SURFACELINKARTIFICIALEnum.SPAWNER, SURFACELINKARTIFICIALEnum.UTILITY) : null;
         case LuckyFinder -> var1.field_5.equals(field_10)
            ? new SignalAtScoreRecord(SURFACELINKARTIFICIALEnum.LUCK, ScanHelper_11.fn_2(var1.field_5), 1, false)
            : null;
         case StashFinder -> fn_14(var0, var1, var2, SURFACELINKARTIFICIALEnum.STORAGE);
         case GeodeESP -> fn_14(var0, var1, var2, SURFACELINKARTIFICIALEnum.BUDDING, SURFACELINKARTIFICIALEnum.CLUSTER, SURFACELINKARTIFICIALEnum.BUD);
         case BeehiveESP -> fn_14(var0, var1, var2, SURFACELINKARTIFICIALEnum.HONEY);
         case KelpESP -> fn_14(var0, var1, var2, SURFACELINKARTIFICIALEnum.SURFACE_KELP, SURFACELINKARTIFICIALEnum.TALL_KELP, SURFACELINKARTIFICIALEnum.KELP);
         case SuspiciousESP -> fn_14(var0, var1, var2, field_13);
      };
   }
}
