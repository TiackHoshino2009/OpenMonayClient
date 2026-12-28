package dev.monayclient.scan;

import net.minecraft.block.AmethystClusterBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CropBlock;
import net.minecraft.block.LeavesBlock;
import net.minecraft.block.StemBlock;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.world.LightType;
import net.minecraft.world.Heightmap.Type;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.WorldChunk;

final class ScanHelper_10 {
   static final SURFACELINKARTIFICIALEnum[] field_1 = new SURFACELINKARTIFICIALEnum[]{
      SURFACELINKARTIFICIALEnum.KELP,
      SURFACELINKARTIFICIALEnum.CAVE_HEAD,
      SURFACELINKARTIFICIALEnum.VINE,
      SURFACELINKARTIFICIALEnum.CLUSTER,
      SURFACELINKARTIFICIALEnum.BAMBOO,
      SURFACELINKARTIFICIALEnum.COCOA,
      SURFACELINKARTIFICIALEnum.HONEY
   };
   static final SURFACELINKARTIFICIALEnum[] field_2 = new SURFACELINKARTIFICIALEnum[]{
      SURFACELINKARTIFICIALEnum.SPAWNER,
      SURFACELINKARTIFICIALEnum.ROTATED,
      SURFACELINKARTIFICIALEnum.KELP,
      SURFACELINKARTIFICIALEnum.CAVE_HEAD,
      SURFACELINKARTIFICIALEnum.HIVE,
      SURFACELINKARTIFICIALEnum.CLUSTER,
      SURFACELINKARTIFICIALEnum.BAMBOO,
      SURFACELINKARTIFICIALEnum.LIGHT
   };
   final int[] field_3 = new int[7];
   final int[] field_4 = new int[7];
   final int[] field_5 = new int[field_2.length];
   final BlockPos[] field_6 = new BlockPos[field_2.length];
   final Mutable field_7 = new Mutable();
   int field_8;
   int field_9;
   int field_10;
   int field_11;
   static final Direction[] field_12 = Direction.values();

   void fn_1(int var1, int var2, BlockPos var3) {
      if (this.field_5[var1] == 0) {
         this.field_6[var1] = var3.toImmutable();
      }

      this.field_5[var1] = this.field_5[var1] + var2;
   }

   void sample(BlockState var1, BlockPos var2) {
      Block var3 = var1.getBlock();
      if (var3 == Blocks.SPAWNER) {
         this.fn_1(0, 1, var2);
      }

      if (((var2.getX() | var2.getZ() | var2.getY()) & 1) == 0) {
         if (var3 == Blocks.DEEPSLATE && var1.get(Properties.AXIS) != Axis.Y) {
            this.fn_1(1, 1, var2);
         } else if (var3 == Blocks.KELP) {
            this.fn_1(2, 1, var2);
         } else if (var3 == Blocks.CAVE_VINES || var3 == Blocks.CAVE_VINES_PLANT) {
            this.fn_1(3, 1, var2);
         } else if (var3 == Blocks.BEE_NEST) {
            this.fn_1(4, 1, var2);
         } else if (var3 == Blocks.AMETHYST_CLUSTER || var3 == Blocks.LARGE_AMETHYST_BUD) {
            this.fn_1(5, 1, var2);
         } else if (var3 == Blocks.MEDIUM_AMETHYST_BUD) {
            this.fn_1(5, 1, var2);
            this.field_11++;
         } else if (var3 == Blocks.BAMBOO) {
            this.fn_1(6, 1, var2);
         }
      }
   }

   static boolean fn_2(Block var0) {
      return var0 == Blocks.GRASS_BLOCK || var0 == Blocks.MYCELIUM || var0 == Blocks.DIRT;
   }

   static boolean fn_3(BlockState var0) {
      return var0 == null || var0.isOpaque() || var0.getFluidState().getLevel() == 8;
   }

   void soil(ClientWorld var1, WorldChunk var2, BlockState var3, BlockPos var4) {
      if (this.field_9 < 64) {
         BlockState var5 = ScanHelper_5.fn_17(var1, var2, this.field_7.set(var4, Direction.UP));
         if (!var3.isOf(Blocks.DIRT)) {
            if (fn_3(var5)) {
               this.field_9++;
            }
         } else if (!fn_3(var5) && var5.getFluidState().isEmpty()) {
            for (int var6 = -1; var6 <= 3; var6++) {
               for (int var7 = -1; var7 <= 1; var7++) {
                  for (int var8 = -1; var8 <= 1; var8++) {
                     BlockState var9 = ScanHelper_5.fn_17(var1, var2, this.field_7.set(var4, var7, var6, var8));
                     if (var9 != null
                        && (var9.isOf(Blocks.GRASS_BLOCK) || var9.isOf(Blocks.MYCELIUM))
                        && !fn_3(ScanHelper_5.fn_17(var1, var2, this.field_7.move(Direction.UP)))
                        && var1.getLightLevel(this.field_7) >= 9) {
                        this.field_9++;
                        return;
                     }
                  }
               }
            }
         }
      }
   }

   void fn_4(int var1, boolean var2, boolean var3) {
      if (var2) {
         this.field_4[var1]++;
         if (var3) {
            this.field_8++;
         }
      } else {
         this.field_3[var1]++;
      }
   }

   int fn_5(WorldChunk var1, BlockPos var2, Block var3, int var4) {
      int var5 = 1;

      while (var5 < var4 && var1.getBlockState(this.field_7.set(var2).move(Direction.DOWN, var5)).isOf(var3)) {
         var5++;
      }

      return var5;
   }

   void plant(ClientWorld var1, WorldChunk var2, BlockState var3, BlockPos var4) {
      Block var5 = var3.getBlock();
      boolean var6 = ScanHelper_19.field_4;
      if (var5 == Blocks.KELP) {
         boolean var8 = var2.getBlockState(this.field_7.set(var4, Direction.UP)).isOf(Blocks.WATER);
         this.fn_4(0, (Integer)var3.get(Properties.AGE_25) < 25 && var8, !var6);
         if (var6 && var8 && this.fn_5(var2, var4, Blocks.KELP_PLANT, 4) <= 3) {
            this.field_8++;
         }
      } else if (var5 == Blocks.CAVE_VINES || var5 == Blocks.WEEPING_VINES) {
         boolean var17 = (Integer)var3.get(Properties.AGE_25) < 25 && var2.getBlockState(this.field_7.set(var4, Direction.DOWN)).isAir();
         if (var5 == Blocks.CAVE_VINES) {
            this.fn_4(1, var17, !var6);
         } else if (var17) {
            this.field_8++;
         }
      } else if (var5 == Blocks.VINE) {
         BlockState var13 = var2.getBlockState(this.field_7.set(var4, Direction.DOWN));
         if (!var13.isOf(var5)) {
            this.fn_4(
               2,
               var13.isAir()
                  && (
                     (Boolean)var3.get(Properties.NORTH)
                        || (Boolean)var3.get(Properties.SOUTH)
                        || (Boolean)var3.get(Properties.EAST)
                        || (Boolean)var3.get(Properties.WEST)
                  ),
               true
            );
         }
      } else if (var5 instanceof AmethystClusterBlock) {
         if (var5 == Blocks.AMETHYST_CLUSTER) {
            this.field_3[3]++;
            return;
         }

         BlockState var14 = ScanHelper_5.fn_17(var1, var2, this.field_7.set(var4, ((Direction)var3.get(Properties.FACING)).getOpposite()));
         if (var14 == null && !var6) {
            return;
         }

         boolean var9 = var14 != null && var14.isOf(Blocks.BUDDING_AMETHYST);
         this.fn_4(3, var6 || var9, true);
      } else if (var5 == Blocks.BUDDING_AMETHYST && !var6) {
         for (Direction var11 : field_12) {
            BlockState var12 = ScanHelper_5.fn_17(var1, var2, this.field_7.set(var4, var11));
            if (var12 != null && (var12.isAir() || var12.isOf(Blocks.WATER) && var12.getFluidState().getLevel() == 8)) {
               this.field_8++;
               break;
            }
         }
      } else if (var5 == Blocks.BAMBOO) {
         BlockState var15 = var2.getBlockState(this.field_7.set(var4, Direction.UP));
         if (!var15.isOf(var5)) {
            if ((Integer)var3.get(Properties.STAGE) == 1) {
               this.field_3[4]++;
            } else if (var15.isAir()) {
               this.field_4[4]++;
               if (var1.getLightLevel(this.field_7) >= 9 && this.fn_5(var2, var4, var5, 16) < 15) {
                  this.field_8++;
               }
            }
         }
      } else if (var5 == Blocks.COCOA) {
         this.fn_4(5, (Integer)var3.get(Properties.AGE_2) < 2, true);
      } else if (var5 == Blocks.BEE_NEST) {
         this.fn_4(6, (Integer)var3.get(Properties.HONEY_LEVEL) < 5, false);
      } else if (var5 != Blocks.SUGAR_CANE && var5 != Blocks.CACTUS) {
         if (var5 == Blocks.NETHER_WART && (Integer)var3.get(Properties.AGE_3) < 3
            || var5 == Blocks.SWEET_BERRY_BUSH && (Integer)var3.get(Properties.AGE_3) < 3 && var1.getLightLevel(var4) >= 9
            || var5 instanceof StemBlock && (Integer)var3.get(Properties.AGE_7) < 7 && var1.getLightLevel(var4) >= 9
            || var5 instanceof CropBlock var7 && !var7.isMature(var3) && var1.getLightLevel(var4) >= 9
            || var5 instanceof LeavesBlock && (Integer)var3.get(Properties.DISTANCE_1_7) == 7 && !(Boolean)var3.get(Properties.PERSISTENT)) {
            this.field_8++;
         }
      } else if (var2.getBlockState(this.field_7.set(var4, Direction.UP)).isAir()
         && (var5 == Blocks.CACTUS && (Integer)var3.get(Properties.AGE_15) < 15 || this.fn_5(var2, var4, var5, 3) < 3)) {
         this.field_8++;
      }
   }

   void finish(ClientWorld var1, WorldChunk var2, int var3) {
      ChunkPos var4 = var2.getPos();
      if (ScanHelper_19.field_4) {
         this.field_3[3] = this.field_4[3] > 0 ? 0 : Math.min(1, this.field_3[3]);
      }

      if ((var3 & 16384) != 0 && !var1.isOutOfHeightLimit(20)) {
         for (int var5 = 2; var5 < 16; var5 += 4) {
            for (int var6 = 2; var6 < 16; var6 += 4) {
               this.field_7.set(var4.getStartX() + var5, 20, var4.getStartZ() + var6);
               if (var1.getLightLevel(LightType.BLOCK, this.field_7) > 5) {
                  this.fn_1(7, 2, this.field_7);
               }
            }
         }
      }

      if ((var3 & 8192) != 0 && var1.getDimension().hasSkyLight()) {
         for (int var10 = 0; var10 < 16 && this.field_10 < 64; var10++) {
            for (int var11 = 0; var11 < 16; var11++) {
               int var7 = var2.sampleHeightmap(Type.MOTION_BLOCKING, var10, var11) + 1;
               if (var7 > var1.getBottomY() && !var1.isOutOfHeightLimit(var7)) {
                  this.field_7.set(var4.getStartX() + var10, var7, var4.getStartZ() + var11);
                  Biome var8 = (Biome)var1.getBiome(this.field_7).value();
                  if (var8.isCold(this.field_7, var1.getSeaLevel())) {
                     BlockState var9 = var2.getBlockState(this.field_7.move(Direction.DOWN));
                     if (var9.isOf(Blocks.WATER)) {
                        if (var8.canSetIce(var1, this.field_7, false)) {
                           this.field_10++;
                        }
                     } else if (!var9.isOf(Blocks.SNOW)
                        && (!ScanHelper_19.field_4 || !var9.isOf(Blocks.DEEPSLATE))
                        && var8.canSetSnow(var1, this.field_7.move(Direction.UP))) {
                        this.field_10++;
                     }
                  }
               }
            }
         }
      }
   }
}
