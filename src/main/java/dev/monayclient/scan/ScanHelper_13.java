package dev.monayclient.scan;

import java.util.Arrays;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ConcretePowderBlock;
import net.minecraft.block.StainedGlassBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.Heightmap.Type;
import net.minecraft.world.chunk.WorldChunk;

final class ScanHelper_13 {
   int field_1;
   int field_2;
   int field_3;
   int field_4;
   int field_5;
   int field_6;
   int field_7 = Integer.MIN_VALUE;
   int field_8;
   Mutable field_9;
   int[] field_10;

   void cell(ScanHelper_5 var1, WorldChunk var2, BlockState var3, int var4, int var5, int var6) {
      if (!var3.isAir()) {
         Block var14 = var3.getBlock();
         if (var5 >= 1 && var5 <= 7 && ScanHelper_19.field_2 != null && (var14 == Blocks.STONE || var14 == Blocks.DEEPSLATE) && (var4 + var6 & 3) == 0) {
            boolean var15 = ScanHelper_19.field_2.split(var4, var5, var6).nextFloat() < 1.0F - var5 / 8.0F;
            this.field_5++;
            if (var15 != (var14 == Blocks.DEEPSLATE)) {
               this.field_6++;
            }
         }

         if (var14 == Blocks.REINFORCED_DEEPSLATE || var14 == Blocks.END_PORTAL_FRAME || var14 == Blocks.VAULT || var14 == Blocks.TRIAL_SPAWNER) {
            this.field_2 += 8;
         }

         if (var14 == Blocks.SCULK_SENSOR
            || var14 == Blocks.SCULK_SHRIEKER
            || var14 == Blocks.TUFF_BRICKS
            || var14 == Blocks.CRACKED_STONE_BRICKS
            || var14 == Blocks.MOSSY_STONE_BRICKS) {
            this.field_2++;
         }

         if ((
               var14 instanceof StainedGlassBlock
                  || var14 instanceof ConcretePowderBlock
                  || var14 == Blocks.SMOOTH_STONE
                  || var14 == Blocks.GLASS
                  || var14 == Blocks.SCAFFOLDING
                  || var14 == Blocks.LADDER
                  || var14 == Blocks.POLISHED_DEEPSLATE
                  || var14 == Blocks.SMOOTH_QUARTZ
            )
            && this.field_1++ < 128) {
            var1.add(SURFACELINKARTIFICIALEnum.ARTIFICIAL, new BlockPos(var4, var5, var6));
         }

         if ((var14 == Blocks.DEEPSLATE || var14 == Blocks.COBBLED_DEEPSLATE)
            && var5 >= 50
            && this.field_4 < 32
            && var5 + 3 >= var2.sampleHeightmap(Type.WORLD_SURFACE, var4 & 15, var6 & 15)) {
            var1.add(SURFACELINKARTIFICIALEnum.SURFACE_LINK, new BlockPos(var4, var5, var6));
            this.field_4++;
         }
      } else if (var5 <= 90 && var5 > var2.getBottomY()) {
         if (this.field_9 == null) {
            this.field_9 = new Mutable();
            this.field_10 = new int[16];
         }

         if (var2.getBlockState(this.field_9.set(var4, var5 - 1, var6)).isOpaque() && var2.getBlockState(this.field_9.set(var4, var5 + 1, var6)).isAir()) {
            int var7 = var2.sampleHeightmap(Type.WORLD_SURFACE, var4 & 15, var6 & 15);
            if (var7 < var5 + 2) {
               if (var5 < 32 && var7 > 0) {
                  this.field_3++;
               }
            } else {
               int var8 = 2;

               while (var8 <= 8 && var2.getBlockState(this.field_9.set(var4, var5 + var8, var6)).isAir()) {
                  var8++;
               }

               if (var8 <= 8 && var2.getBlockState(this.field_9.set(var4, var5 + var8, var6)).isOpaque()) {
                  int var9 = var4 & 15;
                  int var10 = var6 & 15;
                  if (this.field_7 != var5) {
                     Arrays.fill(this.field_10, 0);
                     this.field_7 = var5;
                  }

                  this.field_10[var10] = this.field_10[var10] | 1 << var9;
                  if (var10 >= 2 && var9 >= 2) {
                     int var11 = this.field_10[var10] & this.field_10[var10 - 1] & this.field_10[var10 - 2];
                     int var12 = 0;

                     for (int var13 = var9; var13 >= 0 && (var11 & 1 << var13) != 0; var13--) {
                        var12++;
                     }

                     if (var12 >= 3) {
                        if (var12 > this.field_8) {
                           this.field_8 = var12;
                        }

                        if (var12 == 3 && var1.n(SURFACELINKARTIFICIALEnum.ROOM) < 48) {
                           var1.add(SURFACELINKARTIFICIALEnum.ROOM, new BlockPos(var4 - 1, var5, var6 - 1));
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
