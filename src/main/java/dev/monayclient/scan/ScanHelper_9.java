package dev.monayclient.scan;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;

final class ScanHelper_9 {
   static final Map<ChunkPos, LinkedHashMap<BlockPos, Long>> field_1 = new HashMap<>();
   static final SURFACELINKARTIFICIALEnum[] field_2 = new SURFACELINKARTIFICIALEnum[]{
      SURFACELINKARTIFICIALEnum.ROTATED,
      SURFACELINKARTIFICIALEnum.HONEY,
      SURFACELINKARTIFICIALEnum.CLUSTER,
      SURFACELINKARTIFICIALEnum.DRIPSTONE,
      SURFACELINKARTIFICIALEnum.UTILITY
   };

   static void fn_1(ChunkPos var0, BlockPos var1, long var2) {
      LinkedHashMap var4 = field_1.computeIfAbsent(var0, var0x -> new LinkedHashMap<>());
      var4.remove(var1);
      var4.put(var1.toImmutable(), var2);
      if (var4.size() > 64) {
         var4.pollFirstEntry();
      }
   }

   static void fn_2(long var0, int var2) {
      field_1.values().removeIf(var3 -> {
         var3.values().removeIf(var3x -> var3x < var0 - 20L * var2);
         return var3.isEmpty();
      });
   }

   static SignalAtCountRecord fn_3(SusChunkFinderModule var0, ScanHelper_5 var1, SURFACELINKARTIFICIALEnum var2, int var3) {
      if (var1 == null) {
         return null;
      }

      int var4 = 0;
      BlockPos var5 = null;
      Map<Integer, FirstCountRecord> var6 = var1.field_32.get(var2);
      if (var6 != null) {
         for (FirstCountRecord var8 : var6.values()) {
            if (var0.within(var8.first())) {
               if (var5 == null) {
                  var5 = var8.first();
               }

               var4 += var8.count();
            }
         }
      } else {
         for (BlockPos var10 : var1.samples(var2)) {
            if (var0.within(var10)) {
               if (var5 == null) {
                  var5 = var10;
               }

               var4++;
            }
         }
      }

      return var5 != null && var4 >= var3 ? new SignalAtCountRecord(var2, var5, var4) : null;
   }

   static void fn_4(List<SignalAtCountRecord> var0, SignalAtCountRecord var1) {
      if (var1 != null) {
         var0.add(var1);
      }
   }

   static SignalAtScoreRecord fn_5(List<SignalAtCountRecord> var0, int var1) {
      if (var0.isEmpty()) {
         return null;
      }

      var0.sort(Comparator.comparingInt(SignalAtCountRecord::count).reversed());
      return new SignalAtScoreRecord(
         ((SignalAtCountRecord)var0.getFirst()).signal(), ((SignalAtCountRecord)var0.getFirst()).at(), var1, false, List.copyOf(var0)
      );
   }

   static int fn_6(List<SignalAtCountRecord> var0) {
      return var0.stream().mapToInt(SignalAtCountRecord::count).sum();
   }

   static SignalAtScoreRecord fn_7(SusChunkFinderModule var0, ScanHelper_5 var1, ScanHelper_5 var2) {
      if (var1 == null) {
         return null;
      }

      ArrayList var3 = new ArrayList();
      int var4 = var0.sensitivity.get().intValue();
      if (var0.field_2 == SusDeepSusLightEnum.BaseFinder) {
         if (var0.on(SURFACELINKARTIFICIALEnum.STORAGE)) {
            fn_4(var3, fn_3(var0, var1, SURFACELINKARTIFICIALEnum.STORAGE, var4));
         }

         if (var0.on(SURFACELINKARTIFICIALEnum.SPAWNER)) {
            fn_4(var3, fn_3(var0, var1, SURFACELINKARTIFICIALEnum.SPAWNER, 1));
         }

         if (var0.on(SURFACELINKARTIFICIALEnum.PLAYER)) {
            fn_4(var3, fn_3(var0, var2, SURFACELINKARTIFICIALEnum.PLAYER, 1));
         }

         return fn_5(var3, fn_6(var3));
      } else if (!var0.structureFilter.get() || !var1.structure() && var1.field_10.field_2 < 6) {
         if (var0.field_2 == SusDeepSusLightEnum.SusDeep) {
            for (SURFACELINKARTIFICIALEnum var32 : field_2) {
               if (var0.on(var32)) {
                  fn_4(var3, fn_3(var0, var1, var32, 1));
               }
            }

            int var22 = fn_6(var3);
            return var3.size() >= var0.minSignals.get() && var22 >= var4 ? fn_5(var3, var22) : null;
         } else if (var0.field_2 == SusDeepSusLightEnum.SusLight) {
            List<AtValueExtraRecord> var20 = var1.details(SURFACELINKARTIFICIALEnum.LAMP);
            if (var20.size() < var4) {
               return null;
            }

            int var25 = 0;
            BlockPos var29 = null;
            BlockPos var31 = null;
            SURFACELINKARTIFICIALEnum var9 = null;

            for (SURFACELINKARTIFICIALEnum var13 : new SURFACELINKARTIFICIALEnum[]{SURFACELINKARTIFICIALEnum.TUNNEL, SURFACELINKARTIFICIALEnum.ROOM}) {
               for (BlockPos var15 : var1.samples(var13)) {
                  if (var0.within(var15)) {
                     int var16 = 0;
                     BlockPos var17 = null;

                     for (AtValueExtraRecord var19 : var20) {
                        if (var19.extra()
                           && var19.value() >= var0.lightFloor.get()
                           && var0.within(var19.at())
                           && Math.abs(var15.getY() - var19.at().getY()) <= var0.verticalGap.get()
                           && var15.getSquaredDistance(var19.at()) <= 64.0) {
                           if (var17 == null) {
                              var17 = var19.at();
                           }

                           var16++;
                        }
                     }

                     if (var16 > var25) {
                        var25 = var16;
                        var31 = var15;
                        var9 = var13;
                        var29 = var17;
                     }
                  }
               }
            }

            return var25 < var4
               ? null
               : new SignalAtScoreRecord(
                  SURFACELINKARTIFICIALEnum.LAMP,
                  var29,
                  var25,
                  false,
                  List.of(new SignalAtCountRecord(SURFACELINKARTIFICIALEnum.LAMP, var29, var25), new SignalAtCountRecord(var9, var31, 1))
               );
         } else {
            if (var0.field_2 != SusDeepSusLightEnum.BaseHunter) {
               return null;
            }

            int var5 = 0;
            if (var0.on(SURFACELINKARTIFICIALEnum.ACTIVITY) && field_1.containsKey(var1.field_5)) {
               List var6 = field_1.get(var1.field_5).keySet().stream().filter(var0::within).toList();
               if (var6.size() >= var0.distinctChanges.get()) {
                  var3.add(new SignalAtCountRecord(SURFACELINKARTIFICIALEnum.ACTIVITY, (BlockPos)var6.getFirst(), var6.size()));
                  var5 += 32;
               }
            }

            if (var0.on(SURFACELINKARTIFICIALEnum.ROOM)) {
               SignalAtCountRecord var23 = fn_3(var0, var1, SURFACELINKARTIFICIALEnum.ROOM, 1);
               if (var23 != null) {
                  var3.add(var23);
                  var5 += 15;
               }

               SignalAtCountRecord var7 = fn_3(var0, var1, SURFACELINKARTIFICIALEnum.ARTIFICIAL, 3);
               if (var7 != null) {
                  var3.add(var7);
                  var5 += 20;
               }

               SignalAtCountRecord var8 = fn_3(var0, var1, SURFACELINKARTIFICIALEnum.UTILITY, 1);
               if (var8 != null) {
                  var3.add(var8);
                  var5 += 20;
               }
            }

            SignalAtCountRecord var24 = fn_3(var0, var1, SURFACELINKARTIFICIALEnum.TUNNEL, 2);
            if (var24 != null) {
               var3.add(var24);
               var5 += 15;
            }

            if (var0.on(SURFACELINKARTIFICIALEnum.VILLAGER)) {
               SignalAtCountRecord var27 = fn_3(var0, var2, SURFACELINKARTIFICIALEnum.VILLAGER, 2);
               if (var27 != null) {
                  var3.add(var27);
                  var5 += 25;
               }
            }

            SignalAtCountRecord var28 = fn_3(var0, var2, SURFACELINKARTIFICIALEnum.SHIELD, 1);
            if (var28 != null) {
               var3.add(var28);
               var5 += 18;
            }

            return var3.size() >= 2 && var5 >= var4 ? fn_5(var3, Math.min(100, var5)) : null;
         }
      } else {
         return null;
      }
   }
}
