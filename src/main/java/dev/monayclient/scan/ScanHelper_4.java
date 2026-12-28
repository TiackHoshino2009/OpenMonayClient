package dev.monayclient.scan;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import net.minecraft.util.math.BlockPos;

final class ScanHelper_4 {
   static final SURFACELINKARTIFICIALEnum[] field_1 = new SURFACELINKARTIFICIALEnum[]{
      SURFACELINKARTIFICIALEnum.MATURE, SURFACELINKARTIFICIALEnum.RIPE_BERRY, SURFACELINKARTIFICIALEnum.HONEY, SURFACELINKARTIFICIALEnum.COCOA
   };

   ScanHelper_4() {
   }

   static SignalAtCountRecord fn_1(SusChunkFinderModule var0, ScanHelper_5 var1, SURFACELINKARTIFICIALEnum var2) {
      Map<Integer, FirstCountRecord> var3 = var1.field_32.get(var2);
      if (var3 == null) {
         return null;
      }

      BlockPos var4 = null;
      int var5 = 0;
      int var6 = 0;

      for (FirstCountRecord var8 : var3.values()) {
         if (var0.within(var8.first())) {
            int var9 = var8.count();
            if (var2 == SURFACELINKARTIFICIALEnum.MATURE && var1.field_32.containsKey(SURFACELINKARTIFICIALEnum.RIPE_BERRY)) {
               FirstCountRecord var10 = var1.field_32.get(SURFACELINKARTIFICIALEnum.RIPE_BERRY).get(var8.first().getY());
               if (var10 != null) {
                  var9 -= var10.count();
               }
            }

            var5 += Math.max(0, var9);
            if (var9 > var6) {
               var6 = var9;
               var4 = var8.first();
            }
         }
      }

      return var4 == null ? null : new SignalAtCountRecord(var2, var4, var5);
   }

   static SignalAtScoreRecord fn_2(SusChunkFinderModule var0, ScanHelper_5 var1) {
      if (var0.field_2 == SusDeepSusLightEnum.CrystalFinder) {
         SignalAtCountRecord var11 = fn_1(var0, var1, SURFACELINKARTIFICIALEnum.CLUSTER);
         return var11 != null
               && !(var11.count() < var0.sensitivity.get())
               && (!var0.requireBudding.get() || fn_1(var0, var1, SURFACELINKARTIFICIALEnum.BUDDING) != null)
            ? new SignalAtScoreRecord(SURFACELINKARTIFICIALEnum.CLUSTER, var11.at(), var11.count(), false)
            : null;
      }

      if (!var0.structureFilter.get() || !var1.structure() && var1.field_10.field_2 < 6) {
         if (var0.field_2 == SusDeepSusLightEnum.SusGarden) {
            ArrayList var10 = new ArrayList(4);
            int var12 = 0;

            for (SURFACELINKARTIFICIALEnum var16 : field_1) {
               SignalAtCountRecord var17 = fn_1(var0, var1, var16);
               if (var17 != null) {
                  var12 += var17.count();
                  var10.add(var17);
               }
            }

            if (!(var10.size() < var0.gardenTypes.get()) && !(var12 < var0.sensitivity.get())) {
               var10.sort(Comparator.comparingInt(SignalAtCountRecord::count).reversed());
               return new SignalAtScoreRecord(
                  ((SignalAtCountRecord)var10.getFirst()).signal(), ((SignalAtCountRecord)var10.getFirst()).at(), var12, false, List.copyOf(var10)
               );
            } else {
               return null;
            }
         } else {
            Map<Integer, FirstCountRecord> var2 = var1.field_32.get(SURFACELINKARTIFICIALEnum.TUNNEL);
            Map<Integer, FirstCountRecord> var3 = var1.field_32.get(SURFACELINKARTIFICIALEnum.ROOM);
            if (var2 != null && var3 != null) {
               SignalAtScoreRecord var4 = null;

               for (FirstCountRecord var6 : var2.values()) {
                  if (var0.within(var6.first()) && !(var6.count() < var0.sensitivity.get())) {
                     for (FirstCountRecord var8 : var3.values()) {
                        if (var0.within(var8.first()) && !(Math.abs(var6.first().getY() - var8.first().getY()) > var0.verticalGap.get())) {
                           int var9 = var6.count() + var8.count();
                           if (var4 == null || var9 > var4.score()) {
                              var4 = new SignalAtScoreRecord(
                                 SURFACELINKARTIFICIALEnum.TUNNEL,
                                 var6.first(),
                                 var9,
                                 false,
                                 List.of(
                                    new SignalAtCountRecord(SURFACELINKARTIFICIALEnum.TUNNEL, var6.first(), var6.count()),
                                    new SignalAtCountRecord(SURFACELINKARTIFICIALEnum.ROOM, var8.first(), var8.count())
                                 )
                              );
                           }
                        }
                     }
                  }
               }

               return var4;
            } else {
               return null;
            }
         }
      } else {
         return null;
      }
   }
}
