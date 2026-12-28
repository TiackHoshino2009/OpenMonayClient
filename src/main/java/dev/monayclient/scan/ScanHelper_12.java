package dev.monayclient.scan;

import dev.monayclient.event.HudRenderEvent;
import dev.monayclient.gui.GuiCanvas;
import dev.monayclient.gui.GuiManager;
import java.util.ArrayDeque;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;

final class ScanHelper_12 {
   static final SURFACELINKARTIFICIALEnum[] field_1 = new SURFACELINKARTIFICIALEnum[]{
      SURFACELINKARTIFICIALEnum.KELP,
      SURFACELINKARTIFICIALEnum.TALL_KELP,
      SURFACELINKARTIFICIALEnum.BAMBOO,
      SURFACELINKARTIFICIALEnum.RIPE_BERRY,
      SURFACELINKARTIFICIALEnum.COCOA,
      SURFACELINKARTIFICIALEnum.HONEY,
      SURFACELINKARTIFICIALEnum.MATURE,
      SURFACELINKARTIFICIALEnum.VINE_CHAIN,
      SURFACELINKARTIFICIALEnum.DRIPSTONE,
      SURFACELINKARTIFICIALEnum.CLUSTER
   };
   static final SURFACELINKARTIFICIALEnum[] field_2 = new SURFACELINKARTIFICIALEnum[]{
      SURFACELINKARTIFICIALEnum.CLUSTER, SURFACELINKARTIFICIALEnum.BUD, SURFACELINKARTIFICIALEnum.LIT_GEODE
   };
   static final SURFACELINKARTIFICIALEnum[] field_3 = new SURFACELINKARTIFICIALEnum[]{
      SURFACELINKARTIFICIALEnum.CLUSTER,
      SURFACELINKARTIFICIALEnum.KELP,
      SURFACELINKARTIFICIALEnum.CAVE_HEAD,
      SURFACELINKARTIFICIALEnum.BAMBOO,
      SURFACELINKARTIFICIALEnum.HONEY,
      SURFACELINKARTIFICIALEnum.LIGHT,
      SURFACELINKARTIFICIALEnum.ROTATED,
      SURFACELINKARTIFICIALEnum.SPAWNER
   };
   static final SURFACELINKARTIFICIALEnum[] field_4 = new SURFACELINKARTIFICIALEnum[]{
      SURFACELINKARTIFICIALEnum.SPAWNER,
      SURFACELINKARTIFICIALEnum.ROTATED,
      SURFACELINKARTIFICIALEnum.HONEY,
      SURFACELINKARTIFICIALEnum.CLUSTER,
      SURFACELINKARTIFICIALEnum.KELP,
      SURFACELINKARTIFICIALEnum.CAVE_HEAD,
      SURFACELINKARTIFICIALEnum.UTILITY
   };
   static final SURFACELINKARTIFICIALEnum[] field_5 = new SURFACELINKARTIFICIALEnum[]{
      SURFACELINKARTIFICIALEnum.MATURE, SURFACELINKARTIFICIALEnum.SPAWNER, SURFACELINKARTIFICIALEnum.PLAYER_OBJECT
   };

   ScanHelper_12() {
   }

   static int fn_1(SusChunkFinderModule var0, SURFACELINKARTIFICIALEnum var1, int var2) {
      if (var2 > 0 && (var1 != SURFACELINKARTIFICIALEnum.KELP || !(var2 < var0.kelpMinCount.get()))) {
         return switch (var0.field_2) {
            case SusGrowth -> {
               switch (var1) {
                  case CLUSTER:
                     yield var2 >= var0.amethystThreshold.get() ? 3 : 0;
                  case MATURE:
                     yield Math.min(4, var2 / 4);
                  case TALL_KELP:
                     yield Math.min(3, var2 / 8);
                  default:
                     yield Math.min(4, 2 + var2 / 3);
               }
            }
            case SusGeode -> var1 == SURFACELINKARTIFICIALEnum.CLUSTER
               ? var2 * 3
               : (var1 == SURFACELINKARTIFICIALEnum.BUD ? Math.min(3, var2) : Math.min(12, var2));
            case SusLayers -> 1;
            case SusScore -> {
               switch (var1) {
                  case CLUSTER:
                     yield Math.min(20, var2 * 2);
                  case MATURE:
                  case TALL_KELP:
                  default:
                     yield Math.min(16, var2 * 2);
                  case SPAWNER:
                     yield Math.min(30, 20 * var2);
                  case ROTATED:
                     yield Math.min(30, var2 * 5);
                  case UTILITY:
                     yield Math.min(30, var2 * 10);
                  case HONEY:
                     yield Math.min(20, var2 * 8);
               }
            }
            case SusZone -> {
               switch (var1) {
                  case MATURE:
                     yield var2 >= var0.sensitivity.get() ? var2 : 0;
                  case SPAWNER:
                     yield var0.zoneSpawners.get() ? var2 * 5 : 0;
                  default:
                     yield var0.zonePlayers.get() ? var2 * 5 : 0;
               }
            }
            default -> 0;
         };
      } else {
         return 0;
      }
   }

   static SignalAtScoreRecord fn_2(SusChunkFinderModule var0, ScanHelper_5 var1, ScanHelper_5 var2) {
      if (var1 == null) {
         return null;
      }

      SURFACELINKARTIFICIALEnum[] var3 = switch (var0.field_2) {
         case SusGrowth -> field_1;
         case SusGeode -> field_2;
         case SusLayers -> field_3;
         case SusScore -> field_4;
         default -> field_5;
      };
      SURFACELINKARTIFICIALEnum var4 = null;
      BlockPos var5 = null;
      boolean var6 = false;
      boolean var7 = false;
      int var8 = 0;
      int var9 = 0;
      int var10 = 0;

      for (SURFACELINKARTIFICIALEnum var14 : var3) {
         if (var0.field_2 == SusDeepSusLightEnum.SusZone || var0.on(var14)) {
            ScanHelper_5 var15 = var14 == SURFACELINKARTIFICIALEnum.PLAYER_OBJECT ? var2 : var1;
            if (var15 != null && var15.n(var14) != 0) {
               int var16 = 0;
               BlockPos var17 = null;
               Map<Integer, FirstCountRecord> var18 = var15.field_32.get(var14);
               if (var18 != null) {
                  for (FirstCountRecord var20 : var18.values()) {
                     if (var0.within(var20.first())) {
                        if (var17 == null) {
                           var17 = var20.first();
                        }

                        var16 += var20.count();
                     }
                  }
               } else if (!var15.details(var14).isEmpty()) {
                  for (AtValueExtraRecord var26 : var15.details(var14)) {
                     if (var0.matches(var14, var26)) {
                        if (var17 == null) {
                           var17 = var26.at();
                        }

                        var16++;
                     } else if (var14 == SURFACELINKARTIFICIALEnum.CAVE_HEAD && var0.caveVinesYoungCancel.get() && var0.within(var26.at())) {
                        var16 = 0;
                        break;
                     }
                  }
               } else {
                  for (BlockPos var27 : var15.samples(var14)) {
                     if (var0.within(var27)) {
                        if (var17 == null) {
                           var17 = var27;
                        }

                        var16++;
                     }
                  }
               }

               if (var14 == SURFACELINKARTIFICIALEnum.MATURE) {
                  Map<Integer, FirstCountRecord> var24 = var15.field_32.get(SURFACELINKARTIFICIALEnum.RIPE_BERRY);
                  if (var24 != null) {
                     for (FirstCountRecord var21 : var24.values()) {
                        if (var0.within(var21.first())) {
                           var16 -= var21.count();
                        }
                     }
                  }
               }

               if (var14 != SURFACELINKARTIFICIALEnum.TALL_KELP || !var7) {
                  int var25 = fn_1(var0, var14, var16);
                  if (var25 > 0 && var17 != null) {
                     if (var14 == SURFACELINKARTIFICIALEnum.CLUSTER) {
                        var6 = true;
                     }

                     if (var14 == SURFACELINKARTIFICIALEnum.KELP) {
                        var7 = true;
                     }

                     var9++;
                     var8 += var25;
                     if (var25 > var10) {
                        var4 = var14;
                        var5 = var17;
                        var10 = var25;
                     }
                  }
               }
            }
         }
      }

      if (var0.field_2 == SusDeepSusLightEnum.SusScore) {
         var8 = Math.min(100, var8);
         if (var8 > 0) {
            var0.field_8.put(var1.field_5, var8);
         }
      }

      if (var4 == null || var0.field_2 != SusDeepSusLightEnum.SusZone && var8 < var0.sensitivity.get()) {
         return null;
      } else if (var0.field_2 == SusDeepSusLightEnum.SusGrowth && var9 < var0.minSignals.get()) {
         return null;
      } else {
         return var0.field_2 == SusDeepSusLightEnum.SusGeode && var0.requireGrown.get() && !var6 ? null : new SignalAtScoreRecord(var4, var5, var8, false);
      }
   }

   static void fn_3(SusChunkFinderModule var0) {
      if (var0.field_3.size() >= 2) {
         LinkedHashMap var1 = new LinkedHashMap<>(var0.field_3);
         var0.field_3.clear();
         ArrayDeque var2 = new ArrayDeque();
         int var3 = var0.zoneRadius.get().intValue();

         while (!var1.isEmpty()) {
            Entry var4 = var1.pollFirstEntry();
            ChunkPos var5 = (ChunkPos)var4.getKey();
            SignalAtScoreRecord var6 = (SignalAtScoreRecord)var4.getValue();
            var2.add(var5);

            while (!var2.isEmpty()) {
               ChunkPos var7 = (ChunkPos)var2.removeFirst();

               for (int var8 = -var3; var8 <= var3; var8++) {
                  for (int var9 = -var3; var9 <= var3; var9++) {
                     if (var8 != 0 || var9 != 0) {
                        ChunkPos var10 = new ChunkPos(var7.x + var8, var7.z + var9);
                        SignalAtScoreRecord var11 = (SignalAtScoreRecord)var1.remove(var10);
                        if (var11 != null) {
                           var2.add(var10);
                           if (var11.score() > var6.score()) {
                              var5 = var10;
                              var6 = var11;
                           }
                        }
                     }
                  }
               }
            }

            var0.field_3.put(var5, var6);
         }
      }
   }

   static String fn_4(SusChunkFinderModule var0, SignalAtScoreRecord var1) {
      String var2 = var1.signal() == SURFACELINKARTIFICIALEnum.PLAYER_OBJECT ? GuiManager.fn_3("Player", "Người chơi") : ScanHelper.fn_2(var1.signal());

      return switch (var0.field_2) {
         case SusGrowth, SusGeode, SusZone -> var2 + " · " + var1.score() + GuiManager.fn_3(" pts", " điểm");
         case SusLayers -> var2 + " · " + var1.score() + GuiManager.fn_3(" types", " loại");
         case SusScore, SusV3 -> var2 + " · " + var1.score() + "/100";
         default -> var2 + " × " + var1.score();
      };
   }

   static void fn_5(HudRenderEvent var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.world != null && var1.world == SusHudOverlay.field_10 && var1.player != null) {
         int var2 = 0;
         int var3 = 0;

         for (SusChunkFinderModule var5 : SusHudOverlay.field_1) {
            if (var5.field_2 == SusDeepSusLightEnum.SusScore || var5.v3()) {
               DrawContext var6 = var0.context();
               List<Entry<ChunkPos, SignalAtScoreRecord>> var7 = var5.scorePanel.get()
                  ? var5.field_3
                     .entrySet()
                     .stream()
                     .sorted((var0x, var1x) -> Integer.compare(var1x.getValue().score(), var0x.getValue().score()))
                     .limit(3L)
                     .toList()
                  : List.of();
               Integer var8 = null;
               if (var5.aimScore.get() && var1.crosshairTarget instanceof BlockHitResult var9 && var9.getType() == Type.BLOCK) {
                  var8 = var5.field_8.get(new ChunkPos(var9.getBlockPos()));
               }

               if (var8 != null || !var7.isEmpty()) {
                  try (GuiCanvas var16 = new GuiCanvas(var6)) {
                     if (var8 != null) {
                        float var17 = var6.getScaledWindowWidth() / 2.0F;
                        float var11 = var6.getScaledWindowHeight() / 2.0F + 22.0F + var3;
                        var3 += 17;
                        var16.round(var17 - 37.0F, var11 - 7.0F, 74.0F, 15.0F, 6.0F, -636940776);
                        var16.center((var5.v3() ? "V3  " : "Sus  ") + var8 + "/100", var17, var11, 9.0F, var5.chunkColor.get());
                     }

                     if (!var7.isEmpty()) {
                        float var18 = 8 + var2;
                        var2 += 24 + var7.size() * 15;
                        var16.panel(7.0F, var18, 132.0F, 20 + var7.size() * 15, 6.0F, -11779275, -368242403);
                        var16.text(
                           var5.v3() ? "Sus V3  /  Top" : GuiManager.fn_3("Sus  /  Top chunks", "Sus  /  Điểm cao"), 14.0F, var18 + 10.0F, 10.0F, -10895
                        );

                        for (Entry<ChunkPos, SignalAtScoreRecord> var12 : var7) {
                           var18 += 15.0F;
                           SignalAtScoreRecord var13 = var12.getValue();
                           var16.text(var13.score() + "/100", 14.0F, var18 + 10.0F, 9.0F, var5.chunkColor.get());
                           var16.right(GuiCanvas.fn_8(var13.at().getX() + "  ·  " + var13.at().getZ(), 9.0F, 80.0F), 132.0F, var18 + 10.0F, 9.0F, -1774862);
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
