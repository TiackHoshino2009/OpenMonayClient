package dev.monayclient.scan;

import dev.monayclient.event.LifecycleHooks;
import dev.monayclient.gui.GuiManager;
import dev.monayclient.render.WorldDrawSession;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

final class ScanHelper_20 {
   static final int field_1 = 65536;
   static final Map<UUID, Long> field_2 = new HashMap<>();
   static final Set<ChunkPos> field_3 = new LinkedHashSet<>();
   static SignalAtScoreRecord field_4;
   static SignalAtScoreRecord field_5;
   static boolean field_6;

   static void fn_1() {
      field_2.clear();
      field_3.clear();
      field_5 = null;
      field_4 = null;
      field_6 = false;
   }

   static void fn_2(MinecraftClient var0, long var1) {
      HashSet var3 = new HashSet();

      for (Entity var5 : SusHudOverlay.field_10.getEntities()) {
         if (var5 instanceof MobEntity var6 && var6.isAlive()) {
            BlockPos var7 = var6.getBlockPos();
            if (var6 instanceof VillagerEntity) {
               SusHudOverlay.field_3.computeIfAbsent(var6.getChunkPos(), ScanHelper_5::new).add(SURFACELINKARTIFICIALEnum.VILLAGER, var7);
            }

            if (var6 instanceof HostileEntity && !var6.hasCustomName()) {
               if (var6.squaredDistanceTo(var0.player) > 2304.0) {
                  var3.add(var6.getUuid());
                  if (var1 - field_2.computeIfAbsent(var6.getUuid(), var2 -> var1) > 600L) {
                     SusHudOverlay.field_3.computeIfAbsent(var6.getChunkPos(), ScanHelper_5::new).add(SURFACELINKARTIFICIALEnum.SHIELD, var7);
                  }
               }

               Vec3d var8 = var6.getRotationVec(1.0F);
               if (!(Math.abs(var8.y) > 0.64) && !(var8.dotProduct(var0.player.getEyePos().subtract(var6.getEyePos()).normalize()) > 0.94)) {
                  BlockPos var9 = BlockPos.ofFloored(var6.getEyePos().add(var8.multiply(7.0)));
                  SusHudOverlay.field_3.computeIfAbsent(new ChunkPos(var9), ScanHelper_5::new).add(SURFACELINKARTIFICIALEnum.GAZE, var9);
               }
            }
         }
      }

      field_2.keySet().retainAll(var3);
   }

   static boolean fn_3(ScanHelper_5 var0) {
      return var0.field_10.field_2 >= 6 || var0.n(SURFACELINKARTIFICIALEnum.TRIAL) > 0;
   }

   static int fn_4(ScanHelper_5 var0, SURFACELINKARTIFICIALEnum var1) {
      return var0 == null ? 0 : var0.n(var1);
   }

   static void fn_5(List<SignalAtCountRecord> var0, ScanHelper_5 var1, SURFACELINKARTIFICIALEnum var2, int var3) {
      if (fn_4(var1, var2) >= var3) {
         var0.add(new SignalAtCountRecord(var2, var1.first(var2), var1.n(var2)));
      }
   }

   static SignalAtScoreRecord fn_6(SusChunkFinderModule var0, ScanHelper_5 var1, ScanHelper_5 var2) {
      if (var0.structureFilter.get() && fn_3(var1)) {
         return null;
      }

      if (var0.field_2 != SusDeepSusLightEnum.CaveAnalyzer
         && var0.field_2 != SusDeepSusLightEnum.SmartTunnelGuide
         && var0.field_2 != SusDeepSusLightEnum.SusRooms
         && var0.field_2 != SusDeepSusLightEnum.SusSurface) {
         return fn_7(var1, var2, var0);
      }

      SURFACELINKARTIFICIALEnum var3 = switch (var0.field_2) {
         case SusSurface -> SURFACELINKARTIFICIALEnum.SURFACE_LINK;
         case SusRooms -> SURFACELINKARTIFICIALEnum.ROOM;
         default -> var1.n(SURFACELINKARTIFICIALEnum.ROOM) > 0 ? SURFACELINKARTIFICIALEnum.ROOM : SURFACELINKARTIFICIALEnum.TUNNEL;
      };
      int var4 = var1.n(var3);
      if (var4 < var0.sensitivity.get()) {
         return null;
      }

      if (var0.field_2 == SusDeepSusLightEnum.SusRooms && var1.field_10.field_8 < 5 && var1.n(SURFACELINKARTIFICIALEnum.UTILITY) == 0) {
         return null;
      }

      BlockPos var5 = var1.first(var3);
      return var5 != null && !(var5.getY() < var0.minY.get()) && !(var5.getY() > var0.maxY.get()) ? new SignalAtScoreRecord(var3, var5, var4, false) : null;
   }

   static SignalAtScoreRecord fn_7(ScanHelper_5 var0, ScanHelper_5 var1, SusChunkFinderModule var2) {
      if (var0 != null && (!fn_3(var0) || var2 != null && !var2.structureFilter.get())) {
         ArrayList<SignalAtCountRecord> var3 = new ArrayList<>();
         int var4 = var0.n(SURFACELINKARTIFICIALEnum.UTILITY);
         int var5 = var0.n(SURFACELINKARTIFICIALEnum.FARM);
         int var6 = fn_4(var1, SURFACELINKARTIFICIALEnum.VILLAGER);
         fn_5(var3, var0, SURFACELINKARTIFICIALEnum.UTILITY, 1);
         fn_5(var3, var0, SURFACELINKARTIFICIALEnum.FARM, 5);
         fn_5(var3, var1, SURFACELINKARTIFICIALEnum.VILLAGER, 3);
         fn_5(var3, var0, SURFACELINKARTIFICIALEnum.SPAWNER, 1);
         fn_5(var3, var0, SURFACELINKARTIFICIALEnum.ROOM, 1);
         fn_5(var3, var0, SURFACELINKARTIFICIALEnum.TORCH, 2);
         if (var2 == null || var2.on(SURFACELINKARTIFICIALEnum.ARTIFICIAL)) {
            fn_5(var3, var0, SURFACELINKARTIFICIALEnum.ARTIFICIAL, 3);
         }

         if (var2 == null || var2.on(SURFACELINKARTIFICIALEnum.SURFACE_LINK)) {
            fn_5(var3, var0, SURFACELINKARTIFICIALEnum.SURFACE_LINK, 2);
            if (var0.field_9 >= 12 && var0.n(SURFACELINKARTIFICIALEnum.SURFACE_LINK) == 0 && !var3.isEmpty()) {
               var3.add(new SignalAtCountRecord(SURFACELINKARTIFICIALEnum.SURFACE_LINK, ((SignalAtCountRecord)var3.getFirst()).at(), var0.field_9));
            }
         }

         if (var2 == null || var2.on(SURFACELINKARTIFICIALEnum.GAZE)) {
            fn_5(var3, var1, SURFACELINKARTIFICIALEnum.GAZE, 3);
         }

         if (var2 == null || var2.on(SURFACELINKARTIFICIALEnum.SHIELD)) {
            fn_5(var3, var1, SURFACELINKARTIFICIALEnum.SHIELD, 2);
         }

         if (var3.isEmpty()) {
            return null;
         }

         boolean var7 = var4 > 0 || var5 >= 5 || var6 >= 3 || var0.field_10.field_1 >= 6;
         if (var7 && (var0.field_10.field_3 <= 110 || var5 >= 5 || var6 >= 3)) {
            int var8 = 0;

            for (SignalAtCountRecord var10 : var3) {
               var8 += switch (var10.signal()) {
                  case UTILITY -> Math.min(30, 10 + var10.count() * 5);
                  case VILLAGER -> 24;
                  case FARM -> Math.min(32, var10.count() * 2);
                  case SPAWNER -> 20;
                  case ROOM -> var0.field_10.field_8 >= 6 ? 18 : 8;
                  case ARTIFICIAL, SURFACE_LINK -> 12;
                  case TORCH -> 6;
                  default -> 9;
               };
            }

            boolean var11 = var4 > 0 && var5 < 5 && var6 < 3 && var0.field_9 >= 12 && var0.n(SURFACELINKARTIFICIALEnum.ROOM) > 0 && var0.field_10.field_1 >= 3;
            if (!var11 || var2 != null && var2.showRaidedBases.get()) {
               if (!var11 && var8 < (var2 == null ? 28.0 : var2.sensitivity.get())) {
                  return null;
               }

               SignalAtCountRecord var12 = (SignalAtCountRecord)var3.getFirst();
               return new SignalAtScoreRecord(var12.signal(), var12.at(), Math.min(var8, 100), var11, List.copyOf(var3));
            } else {
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   static void fn_8(MinecraftClient var0) {
      field_5 = null;
      field_4 = null;
      field_6 = false;

      for (SusChunkFinderModule var2 : SusHudOverlay.field_1) {
         if (var2.field_2 == SusDeepSusLightEnum.CaveAnalyzer && !var2.serverSeed.get().isBlank()) {
            try {
               long var3 = Long.parseLong(var2.serverSeed.get().trim());
               IntegratedServer var5 = var0.getServer();
               if (var5 != null && var5.getOverworld() != null) {
                  field_6 = var5.getOverworld().getSeed() != var3;
               } else if (var0.world.getRegistryKey() == World.OVERWORLD) {
                  int var6 = 0;
                  int var7 = 0;

                  for (ScanHelper_5 var9 : SusHudOverlay.field_2.values()) {
                     var6 += var9.field_10.field_5;
                     var7 += var9.field_10.field_6;
                  }

                  field_6 = var6 >= 512 && var7 > var6 * 0.22;
               }
            } catch (NumberFormatException var12) {
               field_6 = true;
            }
         }

         if (var2.field_2 == SusDeepSusLightEnum.PlayerActivityV4 || var2.field_2 == SusDeepSusLightEnum.SmartTunnelGuide) {
            Vec3d var13 = var0.player.getEntityPos();
            SignalAtScoreRecord var4 = null;
            double var14 = Double.MAX_VALUE;

            for (Entry var16 : var2.field_3.entrySet()) {
               SignalAtScoreRecord var17 = (SignalAtScoreRecord)var16.getValue();
               double var10 = var17.at().getSquaredDistance(var13);
               if (var10 < 25.0) {
                  field_3.add((ChunkPos)var16.getKey());
               }

               if (!var17.weak() && (!var2.skipVisited.get() || !field_3.contains(var16.getKey())) && var10 < var14) {
                  var14 = var10;
                  var4 = var17;
               }
            }

            if (field_3.size() > 2048) {
               field_3.clear();
            }

            if (var2.field_2 == SusDeepSusLightEnum.SmartTunnelGuide) {
               field_5 = var4;
            } else if (var2.whyMarked.get()) {
               field_4 = var4;
            }
         }
      }
   }

   static String fn_9(Vec3d var0, BlockPos var1) {
      double var2 = var1.getX() + 0.5 - var0.x;
      double var4 = var1.getZ() + 0.5 - var0.z;
      String var6 = new String[]{"S", "SW", "W", "NW", "N", "NE", "E", "SE"}[Math.floorMod((int)Math.round(Math.atan2(-var2, var4) * 4.0 / Math.PI), 8)];
      return Math.round(Math.sqrt(var1.getSquaredDistance(var0))) + "m " + var6 + "  Y " + var1.getY();
   }

   static void fn_10() {
      LifecycleHooks.field_1
         .register(
            var0 -> {
               MinecraftClient var1 = MinecraftClient.getInstance();
               if (SusHudOverlay.field_10 == var1.world && var1.player != null && !SusHudOverlay.field_1.isEmpty()) {
                  DrawContext var2 = var0.context();
                  TextRenderer var3 = var1.textRenderer;
                  int var4 = 48;
                  if (field_6) {
                     var2.drawText(var3, GuiManager.fn_3("Check cave seed", "Seed hang không khớp"), 8, var4, -34203, true);
                     var4 += 14;
                  }

                  if (field_5 != null) {
                     var2.drawText(var3, "Tunnel  ·  " + fn_9(var1.player.getEntityPos(), field_5.at()), 8, var4, -9769473, true);
                     var4 += 14;
                  }

                  if (field_4 != null && !SusHudOverlay.field_1.stream().noneMatch(var0x -> var0x.field_2 == SusDeepSusLightEnum.PlayerActivityV4)) {
                     int var5 = Math.min(field_4.marks().size(), MinecraftClient.getInstance().isShiftPressed() ? 24 : 3);
                     var2.fill(5, var4, 185, var4 + 33 + var5 * 11, -821488352);
                     var2.fill(5, var4, 7, var4 + 33 + var5 * 11, -11076397);
                     var2.drawText(var3, GuiManager.fn_3("Why marked", "Lý do đánh dấu") + "  " + field_4.score() + "/100", 12, var4 + 5, -10632, true);
                     var2.drawText(
                        var3,
                        fn_9(var1.player.getEntityPos(), field_4.at()) + (var5 < field_4.marks().size() ? "   [Shift]" : ""),
                        12,
                        var4 + 17,
                        -1971470,
                        true
                     );

                     for (int var6 = 0; var6 < var5; var6++) {
                        SignalAtCountRecord var7 = field_4.marks().get(var6);
                        var2.drawText(var3, ScanHelper.fn_2(var7.signal()) + " × " + var7.count(), 12, var4 + 30 + 11 * var6, -7933986, true);
                     }
                  }
               }
            }
         );
      LifecycleHooks.field_2
         .register(
            var0 -> {
               MinecraftClient var1 = MinecraftClient.getInstance();
               if (SusHudOverlay.field_10 == var1.world
                  && var1.player != null
                  && !SusHudOverlay.field_1.isEmpty()
                  && var0.context().matrixStack() != null
                  && !var1.options.hudHidden) {
                  if (field_4 != null
                     || field_5 != null
                     || !SusHudOverlay.field_1
                        .stream()
                        .noneMatch(var0x -> var0x.field_2 == SusDeepSusLightEnum.NetheriteFinder || var0x.field_2 == SusDeepSusLightEnum.PlayerActivityV4)) {
                     try (WorldDrawSession var2 = new WorldDrawSession(var0)) {
                        int var3 = 48;

                        for (SusChunkFinderModule var5 : SusHudOverlay.field_1) {
                           if (var5.field_2 == SusDeepSusLightEnum.NetheriteFinder || var5.field_2 == SusDeepSusLightEnum.PlayerActivityV4) {
                              for (Entry var7 : var5.field_3.entrySet()) {
                                 if (var3 <= 0) {
                                    break;
                                 }

                                 SignalAtScoreRecord var8 = (SignalAtScoreRecord)var7.getValue();
                                 ScanHelper_5 var9 = SusHudOverlay.field_2.get(var7.getKey());
                                 if (var5.field_2 == SusDeepSusLightEnum.NetheriteFinder && var9 != null) {
                                    for (BlockPos var11 : var9.samples(SURFACELINKARTIFICIALEnum.DEBRIS)) {
                                       if (ScanHelper_19.fn_13(var5, var9, SURFACELINKARTIFICIALEnum.DEBRIS, var11)) {
                                          if (var3-- <= 0) {
                                             break;
                                          }

                                          var2.text(
                                             Vec3d.ofCenter(var11).add(0.0, 0.8, 0.0),
                                             "Ancient Debris · " + fn_9(var1.player.getEntityPos(), var11),
                                             -11658,
                                             0.023F,
                                             true,
                                             false,
                                             0.0F,
                                             0.0F
                                          );
                                       }
                                    }
                                 } else if (var8.weak()) {
                                    var2.text(Vec3d.ofCenter(var8.at()).add(0.0, 1.0, 0.0), "RAIDED", -5393736, 0.036F, true, false, 0.0F, 0.0F);
                                    var3--;
                                 }
                              }
                           }
                        }

                        for (SignalAtScoreRecord var18 : new SignalAtScoreRecord[]{field_5, field_4}) {
                           if (var18 != null) {
                              Vec3d var19 = Vec3d.ofCenter(var18.at());
                              Vec3d var20 = var1.player.getEntityPos().add(0.0, 0.22, 0.0);
                              Vec3d var21 = var19.subtract(var20);
                              int var22 = var18 == field_5 ? 6539775 : 16763988;

                              for (int var12 = 0; var12 < Math.min(72.0, var21.length()); var12++) {
                                 var2.line(var20.add(var21.normalize().multiply(var12)), var20.add(var21.normalize().multiply(var12 + 0.6)), var22, 185);
                              }
                           }
                        }
                     }
                  }
               }
            }
         );
   }
}
