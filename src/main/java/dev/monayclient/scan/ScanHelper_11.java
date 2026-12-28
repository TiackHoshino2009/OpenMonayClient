package dev.monayclient.scan;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.Heightmap.Type;
import net.minecraft.world.chunk.WorldChunk;

final class ScanHelper_11 {
   final int field_1;
   final int field_2;
   final int field_3;
   final SusChunkFinderModule field_4;
   final int field_5;
   final List<ScanHelper_5> field_6;
   final int[] field_7;

   int fn_1(ChunkPos var1) {
      return (var1.z - this.field_2) * this.field_3 + var1.x - this.field_1;
   }

   ScanHelper_11(SusChunkFinderModule var1, ChunkPos var2, int var3) {
      this.field_4 = var1;
      this.field_5 = var1.simulationRadius.get().intValue();
      this.field_1 = var2.x - var3;
      this.field_2 = var2.z - var3;
      this.field_3 = var3 * 2 + 1;
      this.field_6 = SusHudOverlay.field_2
         .values()
         .stream()
         .filter(var2x -> Math.abs(var2x.field_5.x - var2.x) <= var3 && Math.abs(var2x.field_5.z - var2.z) <= var3)
         .toList();
      this.field_7 = new int[this.field_3 * this.field_3];
      if (var1.excludeShafts.get()) {
         ScanHelper_14 var4 = new ScanHelper_14(this, var1x -> var1x.field_9 >= var1.minAirDepth.get() ? 1 : 0);

         for (ScanHelper_5 var6 : this.field_6) {
            this.field_7[this.fn_1(var6.field_5)] = var4.box(var6.field_5, var1.shaftDistance.get().intValue());
         }
      }

      if (var1.field_2 == SusDeepSusLightEnum.SusV2) {
         this.fn_4();
      } else {
         this.fn_6();
      }
   }

   static BlockPos fn_2(ChunkPos var0) {
      WorldChunk var1 = SusHudOverlay.field_10.getChunkManager().getWorldChunk(var0.x, var0.z, false);
      int var2 = var1 == null ? 63 : var1.sampleHeightmap(Type.WORLD_SURFACE, 8, 8) + 1;
      return new BlockPos(var0.getCenterX(), var2, var0.getCenterZ());
   }

   boolean fn_3(ScanHelper_14 var1, ChunkPos var2, int var3) {
      int var4 = var3 + this.field_5;
      int var5 = 0;
      if (var1.box(var2, 1 - this.field_5, -var4, var4, var4) > 0) {
         var5++;
      }

      if (var1.box(var2, -var4, -var4, this.field_5 - 1, var4) > 0) {
         var5++;
      }

      if (var1.box(var2, -var4, 1 - this.field_5, var4, var4) > 0) {
         var5++;
      }

      if (var1.box(var2, -var4, -var4, var4, this.field_5 - 1) > 0) {
         var5++;
      }

      return var5 >= 3;
   }

   void fn_4() {
      for (ScanHelper_5 var2 : this.field_6) {
         ScanHelper_10 var3 = var2.field_18;
         int var4 = var3.field_8 + (this.field_4.checkSoil.get() ? var3.field_9 : 0) + (this.field_4.checkClimate.get() ? var3.field_10 : 0);
         this.field_4.field_9.merge(var2.field_5, var4, Math::max);
      }

      ScanHelper_14 var8 = new ScanHelper_14(this, var1 -> this.field_4.field_9.getOrDefault(var1.field_5, 0));
      int var9 = this.field_5 * 2 + 2;

      for (ScanHelper_5 var11 : this.field_6) {
         ChunkPos var5 = var11.field_5;
         if (var8.box(var5, this.field_5) <= 0 && this.field_7[this.fn_1(var5)] <= 0) {
            int var6 = var8.box(var5, var9);
            boolean var7 = this.field_4.smartAdjustment.get()
               && (var6 < this.field_4.sensitivity.get() || this.field_4.enclosure.get() && !this.fn_3(var8, var5, var9));
            if (!var7 || this.field_4.showWeak.get()) {
               this.field_4.field_3.put(var5, new SignalAtScoreRecord(SURFACELINKARTIFICIALEnum.STILL, fn_2(var5), var6, var7));
            }
         }
      }
   }

   int fn_5(ScanHelper_5 var1, int var2, boolean var3) {
      int[] var4 = var3 ? var1.field_18.field_4 : var1.field_18.field_3;
      if (var2 >= 0) {
         return var4[var2];
      }

      int var5 = 0;

      for (int var6 = 0; var6 < var4.length; var6++) {
         if (this.field_4.on(ScanHelper_10.field_1[var6])) {
            var5 += var4[var6];
         }
      }

      return var5;
   }

   void fn_6() {
      ScanHelper_14 var1 = new ScanHelper_14(this, var0 -> 1);
      HashMap<ChunkPos, List<SignalAtCountRecord>> var2 = new HashMap<>();

      for (int var3 = this.field_4.separateDetections.get() ? 0 : -1; var3 < (this.field_4.separateDetections.get() ? 7 : 0); var3++) {
         int var4 = var3;
         SURFACELINKARTIFICIALEnum var5 = var4 < 0 ? SURFACELINKARTIFICIALEnum.BLOOM : ScanHelper_10.field_1[var4];
         if (var4 < 0 || this.field_4.on(var5)) {
            ScanHelper_14 var6 = new ScanHelper_14(this, var2x -> this.fn_5(var2x, var4, false));
            ScanHelper_14 var7 = new ScanHelper_14(this, var2x -> this.fn_5(var2x, var4, true));
            LinkedHashMap<ChunkPos, Integer> var8 = new LinkedHashMap<>();

            for (ScanHelper_5 var10 : this.field_6) {
               ChunkPos var11 = var10.field_5;
               int var12 = var6.box(var11, this.field_5);
               if (!(var12 < this.field_4.sensitivity.get())
                  && var7.box(var11, this.field_5) <= 0
                  && !(var1.box(var11, 1) - 1 < this.field_4.scannedNeighbors.get())
                  && (!this.field_4.smartAdjustment.get() || !this.fn_7(var6, var11, var12))) {
                  var8.put(var11, var12);
               }
            }

            if (this.field_4.excludeShafts.get()) {
               this.fn_8(var8);
            }

            var8.forEach((var2x, var3x) -> var2.computeIfAbsent(var2x, var0x -> new ArrayList<>()).add(new SignalAtCountRecord(var5, fn_2(var2x), var3x)));
         }
      }

      for (ScanHelper_5 var14 : this.field_6) {
         List var15 = (List)var2.get(var14.field_5);
         if (var15 != null) {
            SignalAtCountRecord var16 = (SignalAtCountRecord)var15.getFirst();
            this.field_4
               .field_3
               .put(
                  var14.field_5,
                  new SignalAtScoreRecord(
                     var16.signal(), var16.at(), var16.count(), false, this.field_4.separateDetections.get() ? List.copyOf(var15) : List.of()
                  )
               );
         }
      }
   }

   boolean fn_7(ScanHelper_14 var1, ChunkPos var2, int var3) {
      for (int var4 = -this.field_5; var4 <= this.field_5; var4++) {
         for (int var5 = -this.field_5; var5 <= this.field_5; var5++) {
            if (var1.box(var2, var4 - this.field_5, var5 - this.field_5, var4 + this.field_5, var5 + this.field_5) > var3) {
               return true;
            }
         }
      }

      return false;
   }

   void fn_8(Map<ChunkPos, Integer> var1) {
      HashSet var2 = new HashSet(var1.keySet());
      ArrayDeque var3 = new ArrayDeque();
      ArrayList<ChunkPos> var4 = new ArrayList<>();

      for (ChunkPos var6 : List.copyOf(var1.keySet())) {
         if (var2.remove(var6)) {
            var4.clear();
            var3.add(var6);
            boolean var7 = false;

            while (!var3.isEmpty()) {
               ChunkPos var8 = (ChunkPos)var3.removeFirst();
               var4.add(var8);
               var7 |= this.field_7[this.fn_1(var8)] > 0;

               for (int var9 = -1; var9 <= 1; var9++) {
                  for (int var10 = -1; var10 <= 1; var10++) {
                     ChunkPos var11 = new ChunkPos(var8.x + var9, var8.z + var10);
                     if (var2.remove(var11)) {
                        var3.add(var11);
                     }
                  }
               }
            }

            if (var7) {
               for (ChunkPos var13 : var4) {
                  var1.remove(var13);
               }
            }
         }
      }
   }
}
