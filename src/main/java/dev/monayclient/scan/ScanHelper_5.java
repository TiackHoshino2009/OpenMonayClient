package dev.monayclient.scan;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import net.minecraft.block.AbstractFurnaceBlock;
import net.minecraft.block.AmethystClusterBlock;
import net.minecraft.block.AttachedStemBlock;
import net.minecraft.block.BedBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.CropBlock;
import net.minecraft.block.IceBlock;
import net.minecraft.block.LeavesBlock;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.StemBlock;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.util.math.random.RandomSplitter;
import net.minecraft.world.LightType;
import net.minecraft.world.World;
import net.minecraft.world.Heightmap.Type;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;

final class ScanHelper_5 {
   static final SURFACELINKARTIFICIALEnum[] field_1 = SURFACELINKARTIFICIALEnum.values();
   static final Direction[] field_2 = Direction.values();
   static final Direction[] field_3 = new Direction[]{Direction.NORTH, Direction.SOUTH, Direction.EAST, Direction.WEST};
   static final int field_4 = 24;
   final ChunkPos field_5;
   final Map<BlockPos, Integer> field_6 = new HashMap<>();
   final int[] field_7 = new int[field_1.length];
   final EnumMap<SURFACELINKARTIFICIALEnum, ArrayList<BlockPos>> field_8 = new EnumMap<>(SURFACELINKARTIFICIALEnum.class);
   int field_9;
   final ScanHelper_13 field_10 = new ScanHelper_13();
   int field_11;
   int field_12;
   int field_13;
   int field_14;
   int field_15;
   final EnumMap<SURFACELINKARTIFICIALEnum, List<AtValueExtraRecord>> field_16 = new EnumMap<>(SURFACELINKARTIFICIALEnum.class);
   boolean field_17;
   final ScanHelper_10 field_18 = new ScanHelper_10();
   static final int field_19 = 2048;
   static final int field_20 = 4096;
   static final int field_21 = 8192;
   static final int field_22 = 16384;
   static final int field_23 = 32768;
   static final int field_24 = 32;
   static final int field_25 = 64;
   static final int field_26 = 128;
   static final int field_27 = 256;
   static final int field_28 = 512;
   static final int field_29 = 1024;
   final Mutable field_30 = new Mutable();
   final Mutable field_31 = new Mutable();
   final EnumMap<SURFACELINKARTIFICIALEnum, Map<Integer, FirstCountRecord>> field_32 = new EnumMap<>(SURFACELINKARTIFICIALEnum.class);

   List<AtValueExtraRecord> details(SURFACELINKARTIFICIALEnum var1) {
      return this.field_16.getOrDefault(var1, List.of());
   }

   static boolean fn_1(BlockState var0) {
      return var0 != null && var0.isOpaque();
   }

   static boolean fn_2(BlockState var0) {
      return var0 != null && var0.isAir();
   }

   boolean fn_3(ClientWorld var1, WorldChunk var2, Direction var3) {
      Direction var4 = var3.rotateYClockwise();

      for (int var5 = 0; var5 < 5; var5++) {
         Mutable var6 = this.field_30.set(this.field_31).move(var3, var5);
         if (!fn_2(fn_17(var1, var2, var6)) || !fn_1(fn_17(var1, var2, var6.move(Direction.DOWN)))) {
            return false;
         }

         var6.move(Direction.UP);

         for (int var7 = 0; var7 <= 1; var7++) {
            if (!fn_2(fn_17(var1, var2, var6)) || !fn_1(fn_17(var1, var2, var6.move(var4))) || !fn_1(fn_17(var1, var2, var6.move(var4.getOpposite(), 2)))) {
               return false;
            }

            var6.move(var4).move(Direction.UP);
         }

         if (!fn_1(fn_17(var1, var2, var6))) {
            return false;
         }
      }

      return true;
   }

   void fn_4(ClientWorld var1, WorldChunk var2, int var3, boolean var4, boolean var5) {
      if (var4 && (var3 == var2.getBottomY() || var1.getRegistryKey() == World.NETHER && var3 == 127)) {
         int var6 = 0;

         for (Direction var10 : field_3) {
            BlockState var11 = fn_17(var1, var2, this.field_30.set(this.field_31, var10));
            if (var11 != null && var11.isOf(Blocks.BEDROCK)) {
               var6++;
            }
         }

         if (var6 >= 2) {
            this.add(SURFACELINKARTIFICIALEnum.ROCK_GAP, this.field_31);
         }
      }

      if (var5
         && var3 < 64
         && this.n(SURFACELINKARTIFICIALEnum.TUNNEL) < 64
         && fn_1(fn_17(var1, var2, this.field_30.set(this.field_31, Direction.DOWN)))
         && fn_2(fn_17(var1, var2, this.field_30.set(this.field_31, Direction.UP)))
         && fn_1(fn_17(var1, var2, this.field_30.set(this.field_31).move(Direction.UP, 2)))
         && (this.fn_3(var1, var2, Direction.SOUTH) || this.fn_3(var1, var2, Direction.EAST))) {
         this.add(SURFACELINKARTIFICIALEnum.TUNNEL, this.field_31);
      }
   }

   void fn_5(ClientWorld var1, WorldChunk var2) {
      for (Direction var6 : field_2) {
         Mutable var7 = this.field_30.set(this.field_31, var6);
         BlockState var8 = fn_17(var1, var2, var7);
         if (var8 != null
            && (var8.isAir() || var8.isOf(Blocks.WATER))
            && var1.getLightLevel(LightType.BLOCK, var7) == 0
            && new ChunkPos(var7).equals(this.field_5)) {
            this.add(SURFACELINKARTIFICIALEnum.OPEN_BUD, var7);
         }
      }
   }

   void fn_6(WorldChunk var1, SURFACELINKARTIFICIALEnum var2, int var3, boolean var4) {
      if (this.field_17) {
         List var5 = this.field_16.computeIfAbsent(var2, var0 -> new ArrayList<>());
         if (var5.size() < 256) {
            int var6 = var1.sampleHeightmap(Type.WORLD_SURFACE, this.field_31.getX() & 15, this.field_31.getZ() & 15) - this.field_31.getY();
            var5.add(new AtValueExtraRecord(this.field_31.toImmutable(), var3, var4, var6));
         }
      }
   }

   boolean fn_7(ClientWorld var1, WorldChunk var2) {
      for (Direction var6 : field_2) {
         BlockState var7 = fn_17(var1, var2, this.field_30.set(this.field_31, var6));
         if (var7 != null && var1.getLightLevel(LightType.BLOCK, this.field_30) == 5) {
            return true;
         }
      }

      return false;
   }

   ScanHelper_5(ChunkPos var1) {
      this.field_5 = var1;
   }

   int n(SURFACELINKARTIFICIALEnum var1) {
      return this.field_7[var1.ordinal()];
   }

   int sum(SURFACELINKARTIFICIALEnum... var1) {
      int var2 = 0;

      for (SURFACELINKARTIFICIALEnum var6 : var1) {
         var2 += this.n(var6);
      }

      return var2;
   }

   List<BlockPos> samples(SURFACELINKARTIFICIALEnum var1) {
      ArrayList var2 = this.field_8.get(var1);
      return var2 == null ? List.of() : var2;
   }

   BlockPos first(SURFACELINKARTIFICIALEnum var1) {
      ArrayList var2 = this.field_8.get(var1);
      return var2 == null ? null : (BlockPos)var2.getFirst();
   }

   void add(SURFACELINKARTIFICIALEnum var1, BlockPos var2) {
      if (var1 == SURFACELINKARTIFICIALEnum.MATURE
         || var1 == SURFACELINKARTIFICIALEnum.STORAGE
         || var1 == SURFACELINKARTIFICIALEnum.CLUSTER
         || var1 == SURFACELINKARTIFICIALEnum.TUNNEL
         || var1 == SURFACELINKARTIFICIALEnum.ROOM
         || var1 == SURFACELINKARTIFICIALEnum.LAMP
         || var1 == SURFACELINKARTIFICIALEnum.GROWTH_POINTS
         || var1 == SURFACELINKARTIFICIALEnum.SPAWNER
         || var1 == SURFACELINKARTIFICIALEnum.RIPE_BERRY
         || var1 == SURFACELINKARTIFICIALEnum.LIT_GEODE
         || var1 == SURFACELINKARTIFICIALEnum.BUD
         || var1 == SURFACELINKARTIFICIALEnum.HONEY
         || var1 == SURFACELINKARTIFICIALEnum.BUDDING
         || var1 == SURFACELINKARTIFICIALEnum.LIGHT
         || var1 == SURFACELINKARTIFICIALEnum.TALL_KELP
         || var1 == SURFACELINKARTIFICIALEnum.COCOA) {
         Map var3 = this.field_32.computeIfAbsent(var1, var0 -> new TreeMap<>());
         FirstCountRecord var4 = (FirstCountRecord)var3.get(var2.getY());
         var3.put(var2.getY(), var4 == null ? new FirstCountRecord(var2.toImmutable(), 1) : new FirstCountRecord(var4.first(), var4.count() + 1));
      }

      if (++this.field_7[var1.ordinal()] <= 24) {
         this.field_8.computeIfAbsent(var1, var0 -> new ArrayList<>()).add(var2.toImmutable());
      }
   }

   void fn_8(SURFACELINKARTIFICIALEnum var1, BlockPos var2, int var3) {
      for (int var4 = 0; var4 < var3; var4++) {
         this.add(var1, var2);
      }
   }

   void fn_9(SURFACELINKARTIFICIALEnum var1, int var2, int var3) {
      this.add(var1, this.field_31);
      if (var2 > var3) {
         this.field_8.get(var1).set(0, this.field_31.toImmutable());
      }
   }

   boolean structure() {
      return this.n(SURFACELINKARTIFICIALEnum.TRIAL) > 0 || this.n(SURFACELINKARTIFICIALEnum.STRUCTURE) >= 2;
   }

   static boolean fn_10(Block var0) {
      return var0 == Blocks.VINE
         || var0 == Blocks.TWISTING_VINES
         || var0 == Blocks.TWISTING_VINES_PLANT
         || var0 == Blocks.WEEPING_VINES
         || var0 == Blocks.WEEPING_VINES_PLANT;
   }

   static boolean fn_11(Block var0) {
      return var0 instanceof ChestBlock || var0 instanceof ShulkerBoxBlock || var0 == Blocks.ENDER_CHEST || var0 == Blocks.BARREL || var0 == Blocks.HOPPER;
   }

   static boolean fn_12(Block var0) {
      return var0 instanceof AbstractFurnaceBlock
         || var0 == Blocks.CRAFTING_TABLE
         || var0 == Blocks.ENCHANTING_TABLE
         || var0 == Blocks.BREWING_STAND
         || var0 == Blocks.ANVIL
         || var0 == Blocks.BEACON
         || var0 instanceof BedBlock;
   }

   static boolean fn_13(Block var0) {
      return var0 == Blocks.TRIAL_SPAWNER || var0 == Blocks.VAULT;
   }

   static boolean fn_14(Block var0) {
      return var0 == Blocks.SPAWNER
         || var0 == Blocks.RAIL
         || var0 == Blocks.MOSSY_COBBLESTONE
         || var0 == Blocks.SCULK_SHRIEKER
         || var0 == Blocks.REINFORCED_DEEPSLATE
         || var0 == Blocks.END_PORTAL_FRAME
         || var0 == Blocks.COBWEB
         || var0 == Blocks.BELL
         || var0 == Blocks.TUFF_BRICKS
         || var0 == Blocks.HAY_BLOCK;
   }

   static boolean fn_15(Block var0) {
      return var0 == Blocks.TORCH
         || var0 == Blocks.WALL_TORCH
         || var0 == Blocks.LANTERN
         || var0 == Blocks.SOUL_LANTERN
         || var0 == Blocks.SOUL_TORCH
         || var0 == Blocks.SOUL_WALL_TORCH;
   }

   static boolean fn_16(BlockState var0, int var1, boolean var2, boolean var3) {
      Block var4 = var0.getBlock();
      if (var4 == Blocks.DEEPSLATE) {
         return var1 >= 16 || var3 || var0.get(Properties.AXIS) != Axis.Y;
      } else {
         return var4 == Blocks.END_STONE
            ? !var2
            : var4 == Blocks.KELP
               || var4 == Blocks.CAVE_VINES
               || var4 == Blocks.CAVE_VINES_PLANT
               || fn_10(var4)
               || var4 == Blocks.BAMBOO
               || var4 == Blocks.CACTUS
               || var4 == Blocks.NETHER_WART
               || var4 == Blocks.SWEET_BERRY_BUSH
               || var4 instanceof AttachedStemBlock
               || var4 == Blocks.COCOA
               || var4 == Blocks.SUGAR_CANE
               || var4 == Blocks.BEE_NEST
               || var4 == Blocks.BEEHIVE
               || var4 == Blocks.AMETHYST_CLUSTER
               || var4 == Blocks.BUDDING_AMETHYST
               || var4 == Blocks.AMETHYST_BLOCK
               || var4 instanceof AmethystClusterBlock
               || var4 == Blocks.POINTED_DRIPSTONE
               || var4 == Blocks.FARMLAND
               || var4 instanceof CropBlock
               || var4 == Blocks.COBBLED_DEEPSLATE
               || var4 == Blocks.SUSPICIOUS_SAND
               || var4 == Blocks.SUSPICIOUS_GRAVEL
               || fn_15(var4)
               || fn_11(var4)
               || fn_12(var4)
               || fn_14(var4)
               || fn_13(var4);
      }
   }

   static BlockState fn_17(ClientWorld var0, WorldChunk var1, BlockPos var2) {
      if (var0.isOutOfHeightLimit(var2)) {
         return null;
      }

      int var3 = var2.getX() >> 4;
      int var4 = var2.getZ() >> 4;
      if (var3 == var1.getPos().x && var4 == var1.getPos().z) {
         return var1.getBlockState(var2);
      }

      WorldChunk var5 = var0.getChunkManager().getWorldChunk(var3, var4, false);
      return var5 == null ? null : var5.getBlockState(var2);
   }

   boolean fn_18(ClientWorld var1, WorldChunk var2) {
      for (Direction var6 : field_2) {
         BlockState var7 = fn_17(var1, var2, this.field_30.set(this.field_31, var6));
         if (var7 == null || var7.isAir() || !var7.getFluidState().isEmpty()) {
            return false;
         }
      }

      return true;
   }

   boolean fn_19(ClientWorld var1, WorldChunk var2) {
      for (int var3 = 1; var3 <= 6; var3++) {
         BlockState var4 = fn_17(var1, var2, this.field_30.set(this.field_31).move(Direction.UP, var3));
         if (var4 == null) {
            return false;
         }

         if (var4.isOpaque()) {
            return true;
         }
      }

      return false;
   }

   static boolean fn_20(Block var0, SURFACELINKARTIFICIALEnum var1) {
      return switch (var1) {
         case TALL_KELP -> var0 == Blocks.KELP || var0 == Blocks.KELP_PLANT;
         case VINE_CHAIN -> fn_10(var0);
         case BAMBOO -> var0 == Blocks.BAMBOO;
         case DRIPSTONE -> var0 == Blocks.POINTED_DRIPSTONE;
         default -> false;
      };
   }

   int fn_21(WorldChunk var1, SURFACELINKARTIFICIALEnum var2) {
      if (fn_20(var1.getBlockState(this.field_30.set(this.field_31).move(Direction.UP)).getBlock(), var2)) {
         return 0;
      }

      int var3 = 1;

      while (var3 < 96 && fn_20(var1.getBlockState(this.field_30.set(this.field_31).move(Direction.DOWN, var3)).getBlock(), var2)) {
         var3++;
      }

      return var3;
   }

   boolean fn_22(ClientWorld var1, WorldChunk var2, BlockPos var3) {
      BlockState var4 = fn_17(var1, var2, var3);
      return var4 != null && (var4.isAir() || var4.getCollisionShape(var1, var3).isEmpty());
   }

   boolean fn_23(ClientWorld var1, WorldChunk var2, BlockPos var3) {
      BlockState var4 = fn_17(var1, var2, var3);
      return var4 != null && !var4.isAir() && !var4.getCollisionShape(var1, var3).isEmpty();
   }

   boolean fn_24(ClientWorld var1, WorldChunk var2, BlockPos var3, Direction var4, int var5) {
      Direction var6 = var4.rotateYClockwise();
      if (this.fn_23(var1, var2, this.field_30.set(var3).move(var4, -1)) && this.fn_23(var1, var2, this.field_30.set(var3).move(var4, var5))) {
         for (int var7 = 0; var7 < var5; var7++) {
            if (!this.fn_22(var1, var2, this.field_30.set(var3).move(var4, var7))) {
               return false;
            }

            if (!this.fn_23(var1, var2, this.field_30.set(var3).move(var4, var7).move(var6))) {
               return false;
            }

            if (!this.fn_23(var1, var2, this.field_30.set(var3).move(var4, var7).move(var6, -1))) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   void fn_25(ClientWorld var1, WorldChunk var2, Direction var3, int var4) {
      if (this.fn_24(var1, var2, this.field_31, var3, var4)) {
         Mutable var5 = this.field_31.mutableCopy();
         int var6 = 1;

         while (var6 < 384 && this.fn_24(var1, var2, var5.move(Direction.UP), var3, var4)) {
            var6++;
         }

         if (var6 >= 2 && this.fn_22(var1, var2, var5)) {
            this.field_9 = Math.max(this.field_9, var6);
         }
      }
   }

   void fn_26(ClientWorld var1, WorldChunk var2) {
      int var3 = 0;

      for (int var4 = 1; var4 <= 49; var4++) {
         BlockState var5 = fn_17(var1, var2, this.field_30.set(this.field_31).move(Direction.DOWN, var4));
         if (var5 == null) {
            return;
         }

         if (!var5.isAir()) {
            if (!var5.isOpaque()) {
               return;
            }

            if (var3 == 1) {
               this.add(SURFACELINKARTIFICIALEnum.CELL, this.field_31.down());
               if (this.field_31.getY() >= 19 && this.field_31.getY() <= 51) {
                  BlockPos var13 = this.field_31.down();
                  boolean var14 = false;

                  for (Direction var11 : field_2) {
                     BlockState var12 = fn_17(var1, var2, var13.offset(var11));
                     if (var12 == null || var12.getBlock() instanceof IceBlock || var12.isOf(Blocks.PACKED_ICE) || var12.isOf(Blocks.BLUE_ICE)) {
                        var14 = true;
                        break;
                     }
                  }

                  if (!var14) {
                     this.add(SURFACELINKARTIFICIALEnum.CAVITY, var13);
                  }
               }
            }

            if (var3 >= 2) {
               if (this.n(SURFACELINKARTIFICIALEnum.HOLE) < 24 || var3 > this.field_15) {
                  this.field_6.put(this.field_31.toImmutable(), var3);
               }

               this.fn_9(SURFACELINKARTIFICIALEnum.HOLE, var3, this.field_15);
               this.field_15 = Math.max(this.field_15, var3);
            }

            return;
         }

         for (Direction var9 : field_3) {
            BlockState var10 = fn_17(var1, var2, this.field_30.set(this.field_31, var9).move(Direction.DOWN, var4));
            if (var10 == null || !var10.isOpaque()) {
               return;
            }
         }

         var3++;
      }
   }

   void section(
      ClientWorld var1,
      WorldChunk var2,
      int var3,
      boolean var4,
      int var5,
      int var6,
      boolean var7,
      boolean var8,
      boolean var9,
      boolean var10,
      int var11,
      RandomSplitter var12
   ) {
      this.field_17 = var10;
      ChunkSection var13 = var2.getSectionArray()[var3];
      if (var13 != null && !var13.isEmpty()) {
         int var14 = var2.getBottomY() + var3 * 16;
         boolean var15 = var1.getRegistryKey() == World.END;
         boolean var16 = !var7 && var14 <= var6 && var14 + 15 >= var5;
         boolean var17 = var4 && var14 <= 64;
         boolean var18 = (var11 & 2048) != 0;
         boolean var19 = (var11 & 32) != 0 && var14 < 64;
         boolean var20 = (var11 & 64) != 0 && (var14 == var2.getBottomY() || var1.getRegistryKey() == World.NETHER && var14 == 112);
         boolean var21 = var12 != null && var14 == 0 && var1.getRegistryKey() == World.OVERWORLD;
         boolean var22 = (var11 & 512) != 0;
         boolean var23 = (var11 & 128) != 0;
         boolean var24 = (var11 & 32768) != 0;
         boolean var25 = (var11 & 4096) != 0;
         boolean var26 = (var11 & 16384) != 0;
         if ((var11 & 65536) != 0
            || var18
            || var17
            || var19
            || var20
            || var21
            || var13.hasAny(
               var7x -> fn_16(var7x, var14, var15, var16)
                  || var24 && (var7x.getBlock() instanceof LeavesBlock || var7x.getBlock() instanceof StemBlock)
                  || var25 && ScanHelper_10.fn_2(var7x.getBlock())
                  || var22 && var7x.getLuminance() > 0
                  || (var11 & 1024) != 0 && var7x.isOf(Blocks.ANCIENT_DEBRIS)
            )) {
            int var27 = this.field_5.getStartX();
            int var28 = this.field_5.getStartZ();

            for (int var29 = 0; var29 < 4096; var29++) {
               int var30 = var29 & 15;
               int var31 = var29 >> 4 & 15;
               int var32 = var29 >> 8;
               BlockState var33 = var13.getBlockState(var30, var32, var31);
               int var34 = var14 + var32;
               if ((var11 & 65536) != 0) {
                  this.field_10.cell(this, var2, var33, var30 + var27, var34, var31 + var28);
               }

               if (var33.isAir()) {
                  if (var18 && this.field_9 < 48 && (var32 == 0 || var13.getBlockState(var30, var32 - 1, var31).isOpaque())) {
                     this.field_31.set(var30 + var27, var34, var31 + var28);
                     if (fn_1(fn_17(var1, var2, this.field_30.set(this.field_31, Direction.DOWN)))) {
                        this.fn_25(var1, var2, Direction.EAST, 1);
                        this.fn_25(var1, var2, Direction.EAST, 3);
                        this.fn_25(var1, var2, Direction.SOUTH, 3);
                     }
                  }

                  if (var20 || var19 && var32 > 0 && var13.getBlockState(var30, var32 - 1, var31).isOpaque() || var19 && var32 == 0) {
                     this.field_31.set(var30 + var27, var34, var31 + var28);
                     this.fn_4(var1, var2, var34, var20, var19);
                  }
               } else {
                  Block var35 = var33.getBlock();
                  if (var17 && var34 <= 64 && var33.isOpaque() && (var32 == 0 || var13.getBlockState(var30, var32 - 1, var31).isAir())) {
                     this.field_31.set(var30 + var27, var34, var31 + var28);
                     this.fn_26(var1, var2);
                  }

                  if (var25 && ScanHelper_10.fn_2(var35)) {
                     this.field_18.soil(var1, var2, var33, this.field_31.set(var30 + var27, var34, var31 + var28));
                  }

                  if (var35 != Blocks.STONE && var35 != Blocks.DIRT && var35 != Blocks.BEDROCK && var35 != Blocks.WATER && var35 != Blocks.NETHERRACK) {
                     this.field_31.set(var30 + var27, var34, var31 + var28);
                     if (var26) {
                        this.field_18.sample(var33, this.field_31);
                     }

                     if (var24) {
                        this.field_18.plant(var1, var2, var33, this.field_31);
                     }

                     if (var35 == Blocks.SPAWNER) {
                        this.add(SURFACELINKARTIFICIALEnum.SPAWNER, this.field_31);
                     }

                     if (var35 == Blocks.SWEET_BERRY_BUSH && (Integer)var33.get(Properties.AGE_3) == 3) {
                        this.add(SURFACELINKARTIFICIALEnum.RIPE_BERRY, this.field_31);
                     }

                     if (var35 == Blocks.ANCIENT_DEBRIS) {
                        this.add(SURFACELINKARTIFICIALEnum.DEBRIS, this.field_31);
                     }

                     if (var22
                        && var33.getLuminance() > 0
                        && var35 != Blocks.LAVA
                        && var35 != Blocks.FIRE
                        && var35 != Blocks.MAGMA_BLOCK
                        && var35 != Blocks.GLOW_LICHEN
                        && var35 != Blocks.SOUL_FIRE) {
                        this.add(SURFACELINKARTIFICIALEnum.LAMP, this.field_31);
                        this.fn_6(
                           var2,
                           SURFACELINKARTIFICIALEnum.LAMP,
                           var33.getLuminance(),
                           var35 == Blocks.TORCH
                              || var35 == Blocks.WALL_TORCH
                              || var35 == Blocks.LANTERN
                              || var35 == Blocks.SOUL_LANTERN
                              || var35 == Blocks.SOUL_TORCH
                              || var35 == Blocks.SOUL_WALL_TORCH
                              || var35 == Blocks.SEA_LANTERN
                              || var35 == Blocks.END_ROD
                        );
                     }

                     if (var35 == Blocks.DEEPSLATE) {
                        if (var21
                           && var34 >= 1
                           && var34 < 8
                           && var12.split(this.field_31.getX(), var34, this.field_31.getZ()).nextFloat() >= 1.0F - var34 / 8.0F) {
                           this.add(SURFACELINKARTIFICIALEnum.SEED_SHIFT, this.field_31);
                        }

                        if (var33.get(Properties.AXIS) != Axis.Y) {
                           this.add(SURFACELINKARTIFICIALEnum.ROTATED, this.field_31);
                           this.fn_6(var2, SURFACELINKARTIFICIALEnum.ROTATED, 1, false);
                           if (var34 >= var5 && var34 <= var6) {
                              this.add(SURFACELINKARTIFICIALEnum.ESP_ROTATED, this.field_31);
                           }

                           if (var9 && this.n(SURFACELINKARTIFICIALEnum.BURIED_ROTATED) < 128 && this.fn_18(var1, var2)) {
                              this.add(SURFACELINKARTIFICIALEnum.BURIED_ROTATED, this.field_31);
                           }
                        } else {
                           if (var16 && var34 >= var5 && var34 <= var6) {
                              this.add(SURFACELINKARTIFICIALEnum.ESP_SLATE, this.field_31);
                           }

                           if (var34 >= 16) {
                              this.add(SURFACELINKARTIFICIALEnum.SLATE, this.field_31);
                              if (var9 && this.n(SURFACELINKARTIFICIALEnum.BURIED_SLATE) < 128 && this.fn_18(var1, var2)) {
                                 this.add(SURFACELINKARTIFICIALEnum.BURIED_SLATE, this.field_31);
                              }
                           }
                        }
                     } else if (var35 == Blocks.COBBLED_DEEPSLATE || var35 == Blocks.END_STONE && !var15) {
                        SURFACELINKARTIFICIALEnum var50 = var35 == Blocks.END_STONE ? SURFACELINKARTIFICIALEnum.END_STONE : SURFACELINKARTIFICIALEnum.COBBLED;
                        this.add(var50, this.field_31);
                        this.fn_6(var2, var50, 1, false);
                        if (var2.getBlockState(this.field_31.down()).isOf(var35)
                           && var2.getBlockState(this.field_31.down(2)).isOf(var35)
                           && !var2.getBlockState(this.field_31.up()).isOf(var35)) {
                           int var52 = 0;

                           for (Direction var41 : field_3) {
                              BlockState var42 = fn_17(var1, var2, this.field_31.offset(var41));
                              if (var42 != null && var42.isAir()) {
                                 var52++;
                              }
                           }

                           if (var52 >= 3) {
                              this.add(SURFACELINKARTIFICIALEnum.COLUMN, this.field_31);
                           }
                        }

                        SURFACELINKARTIFICIALEnum var53 = var35 == Blocks.END_STONE
                           ? SURFACELINKARTIFICIALEnum.BURIED_END
                           : SURFACELINKARTIFICIALEnum.BURIED_COBBLED;
                        if (var9 && this.n(var53) < 128 && this.fn_18(var1, var2)) {
                           this.add(var53, this.field_31);
                        }
                     } else if (var35 == Blocks.KELP) {
                        if ((Integer)var33.get(Properties.AGE_25) == 25) {
                           this.add(SURFACELINKARTIFICIALEnum.KELP, this.field_31);
                           this.fn_6(var2, SURFACELINKARTIFICIALEnum.KELP, 1, false);
                           if (var34 == 50) {
                              this.add(SURFACELINKARTIFICIALEnum.KELP_50, this.field_31);
                           }

                           if (var34 == 62) {
                              this.add(SURFACELINKARTIFICIALEnum.KELP_62, this.field_31);
                           }
                        }

                        int var49 = this.fn_21(var2, SURFACELINKARTIFICIALEnum.TALL_KELP);
                        if (var49 >= 12) {
                           this.add(SURFACELINKARTIFICIALEnum.TALL_KELP, this.field_31);
                        }

                        if (var49 > 5) {
                           for (int var51 = 0; var51 <= 2; var51++) {
                              BlockState var54 = fn_17(var1, var2, this.field_30.set(this.field_31).move(Direction.UP, var51 + 1));
                              if (var54 == null) {
                                 break;
                              }

                              if (var54.isAir() || var54.isOf(Blocks.LILY_PAD)) {
                                 this.add(SURFACELINKARTIFICIALEnum.SURFACE_KELP, this.field_31);
                                 this.fn_6(var2, SURFACELINKARTIFICIALEnum.SURFACE_KELP, var51, false);
                                 break;
                              }

                              if (!var54.isOf(Blocks.WATER) && !var54.isOf(Blocks.BUBBLE_COLUMN)) {
                                 break;
                              }
                           }
                        }
                     } else if (var35 != Blocks.CAVE_VINES && var35 != Blocks.CAVE_VINES_PLANT) {
                        if (fn_10(var35)) {
                           this.add(SURFACELINKARTIFICIALEnum.VINE, this.field_31);
                           int var48 = this.fn_21(var2, SURFACELINKARTIFICIALEnum.VINE_CHAIN);
                           if (var48 >= 2) {
                              this.fn_6(
                                 var2,
                                 SURFACELINKARTIFICIALEnum.VINE_CHAIN,
                                 var48,
                                 var2.getBlockState(this.field_30.set(this.field_31).move(Direction.DOWN, var48)).isOpaque()
                              );
                              this.fn_9(SURFACELINKARTIFICIALEnum.VINE_CHAIN, var48, this.field_11);
                              this.field_11 = Math.max(var48, this.field_11);
                              if (var2.getBlockState(this.field_30.set(this.field_31).move(Direction.DOWN, var48)).isOpaque()) {
                                 this.fn_9(SURFACELINKARTIFICIALEnum.GROUND_VINE, var48, this.field_12);
                                 this.field_12 = Math.max(var48, this.field_12);
                              }
                           }
                        } else if (var35 == Blocks.BAMBOO) {
                           int var47 = this.fn_21(var2, SURFACELINKARTIFICIALEnum.BAMBOO);
                           if (var47 > 0) {
                              this.fn_6(var2, SURFACELINKARTIFICIALEnum.BAMBOO, var47, (Integer)var33.get(Properties.STAGE) == 1);
                           }

                           if (var47 > 0 && (Integer)var33.get(Properties.STAGE) == 1) {
                              this.fn_9(SURFACELINKARTIFICIALEnum.BAMBOO, var47, this.field_13);
                              this.field_13 = Math.max(var47, this.field_13);
                           }
                        } else if (var35 == Blocks.COCOA && (Integer)var33.get(Properties.AGE_2) == 2) {
                           this.add(SURFACELINKARTIFICIALEnum.COCOA, this.field_31);
                        } else if (var35 != Blocks.SUGAR_CANE && var35 != Blocks.CACTUS) {
                           if ((var35 != Blocks.NETHER_WART || (Integer)var33.get(Properties.AGE_3) != 3)
                              && (var35 != Blocks.SWEET_BERRY_BUSH || (Integer)var33.get(Properties.AGE_3) != 3)
                              && !(var35 instanceof AttachedStemBlock)) {
                              if (var35 == Blocks.BEEHIVE || var35 == Blocks.BEE_NEST) {
                                 int var46 = (Integer)var33.get(Properties.HONEY_LEVEL);
                                 if (var46 == 5) {
                                    this.add(SURFACELINKARTIFICIALEnum.HONEY, this.field_31);
                                 }

                                 this.add(SURFACELINKARTIFICIALEnum.HIVE, this.field_31);
                                 this.fn_6(var2, SURFACELINKARTIFICIALEnum.HIVE, var46, var35 == Blocks.BEEHIVE);
                              } else if (var35 == Blocks.AMETHYST_CLUSTER) {
                                 this.add(SURFACELINKARTIFICIALEnum.CLUSTER, this.field_31);
                                 this.fn_6(var2, SURFACELINKARTIFICIALEnum.CLUSTER, 1, false);
                                 if (var23) {
                                    this.fn_8(SURFACELINKARTIFICIALEnum.GROWTH_POINTS, this.field_31, 4);
                                 }
                              } else if (var35 instanceof AmethystClusterBlock) {
                                 this.add(SURFACELINKARTIFICIALEnum.BUD, this.field_31);
                                 if (var23) {
                                    this.fn_8(
                                       SURFACELINKARTIFICIALEnum.GROWTH_POINTS,
                                       this.field_31,
                                       var35 == Blocks.LARGE_AMETHYST_BUD ? 3 : (var35 == Blocks.MEDIUM_AMETHYST_BUD ? 2 : 1)
                                    );
                                 }
                              } else if (var35 == Blocks.BUDDING_AMETHYST) {
                                 this.add(SURFACELINKARTIFICIALEnum.BUDDING, this.field_31);
                                 if (var23) {
                                    this.fn_5(var1, var2);
                                 }
                              } else if (var35 == Blocks.AMETHYST_BLOCK) {
                                 this.add(SURFACELINKARTIFICIALEnum.AMETHYST, this.field_31);
                                 if (this.field_17 && var34 <= 50 && this.fn_7(var1, var2)) {
                                    this.add(SURFACELINKARTIFICIALEnum.LIT_GEODE, this.field_31);
                                 }

                                 if (var34 <= 5) {
                                    this.add(SURFACELINKARTIFICIALEnum.DEEP, this.field_31);
                                 }

                                 if (var34 <= 50 && this.n(SURFACELINKARTIFICIALEnum.DARK) < 128 && var1.getLightLevel(LightType.BLOCK, this.field_31) == 0) {
                                    this.add(SURFACELINKARTIFICIALEnum.DARK, this.field_31);
                                 }
                              } else if (var35 == Blocks.POINTED_DRIPSTONE) {
                                 Direction var45 = (Direction)var33.get(Properties.VERTICAL_DIRECTION);
                                 int var37 = 0;
                                 BlockState var38 = var2.getBlockState(this.field_30.set(this.field_31).move(Direction.UP));
                                 if (!var38.isOf(var35) || var38.get(Properties.VERTICAL_DIRECTION) != var45) {
                                    for (var37 = 1; var37 < 96; var37++) {
                                       BlockState var39 = var2.getBlockState(this.field_30.set(this.field_31).move(Direction.DOWN, var37));
                                       if (!var39.isOf(var35) || var39.get(Properties.VERTICAL_DIRECTION) != var45) {
                                          break;
                                       }
                                    }

                                    this.fn_6(var2, SURFACELINKARTIFICIALEnum.DRIPSTONE, var37, var45 == Direction.DOWN);
                                 }

                                 if (var37 > 0) {
                                    this.fn_9(SURFACELINKARTIFICIALEnum.DRIPSTONE, var37, this.field_14);
                                    this.field_14 = Math.max(var37, this.field_14);
                                 }
                              } else if (var35 == Blocks.SUSPICIOUS_SAND) {
                                 this.add(SURFACELINKARTIFICIALEnum.SAND, this.field_31);
                              } else if (var35 == Blocks.SUSPICIOUS_GRAVEL) {
                                 this.add(SURFACELINKARTIFICIALEnum.GRAVEL, this.field_31);
                              } else if (var35 == Blocks.FARMLAND || var35 instanceof CropBlock) {
                                 this.add(SURFACELINKARTIFICIALEnum.FARM, this.field_31);
                                 this.fn_6(var2, SURFACELINKARTIFICIALEnum.FARM, 1, false);
                                 if (var35 instanceof CropBlock var44 && var44.isMature(var33)) {
                                    this.add(SURFACELINKARTIFICIALEnum.MATURE, this.field_31);
                                 }
                              } else if (fn_13(var35)) {
                                 this.add(SURFACELINKARTIFICIALEnum.TRIAL, this.field_31);
                              } else if (fn_14(var35)) {
                                 this.add(SURFACELINKARTIFICIALEnum.STRUCTURE, this.field_31);
                              } else {
                                 SURFACELINKARTIFICIALEnum var43 = fn_11(var35)
                                    ? SURFACELINKARTIFICIALEnum.STORAGE
                                    : (fn_12(var35) ? SURFACELINKARTIFICIALEnum.UTILITY : (fn_15(var35) ? SURFACELINKARTIFICIALEnum.TORCH : null));
                                 if (var43 != null) {
                                    this.add(var43, this.field_31);
                                    this.fn_6(var2, var43, 1, var33.hasBlockEntity());
                                    if (var34 < 32 && var43 != SURFACELINKARTIFICIALEnum.STORAGE) {
                                       this.add(SURFACELINKARTIFICIALEnum.BASE, this.field_31);
                                       if (var9 && this.n(SURFACELINKARTIFICIALEnum.BURIED_BASE) < 128 && this.fn_18(var1, var2)) {
                                          this.add(SURFACELINKARTIFICIALEnum.BURIED_BASE, this.field_31);
                                       }

                                       if (this.n(SURFACELINKARTIFICIALEnum.ENCLOSED) < 64 && this.fn_19(var1, var2)) {
                                          this.add(SURFACELINKARTIFICIALEnum.ENCLOSED, this.field_31);
                                       }

                                       if (var8 && var33.getLuminance() > 0 && var1.getLightLevel(LightType.BLOCK, this.field_31) > 0) {
                                          this.add(SURFACELINKARTIFICIALEnum.LIGHT, this.field_31);
                                       }
                                    }
                                 }
                              }
                           } else {
                              this.add(SURFACELINKARTIFICIALEnum.MATURE, this.field_31);
                           }
                        } else if (!var2.getBlockState(this.field_31.up()).isOf(var35)
                           && var2.getBlockState(this.field_31.down()).isOf(var35)
                           && var2.getBlockState(this.field_31.down(2)).isOf(var35)) {
                           this.add(var35 == Blocks.CACTUS ? SURFACELINKARTIFICIALEnum.CACTUS : SURFACELINKARTIFICIALEnum.CANE, this.field_31);
                        }
                     } else {
                        if (var35 == Blocks.CAVE_VINES) {
                           int var36 = (Integer)var33.get(Properties.AGE_25);
                           this.add(var36 == 25 ? SURFACELINKARTIFICIALEnum.CAVE_VINE : SURFACELINKARTIFICIALEnum.YOUNG, this.field_31);
                           this.add(SURFACELINKARTIFICIALEnum.CAVE_HEAD, this.field_31);
                           this.fn_6(var2, SURFACELINKARTIFICIALEnum.CAVE_HEAD, var36, false);
                        }

                        if ((Boolean)var33.get(Properties.BERRIES)) {
                           this.add(SURFACELINKARTIFICIALEnum.BERRIES, this.field_31);
                        }

                        this.add(SURFACELINKARTIFICIALEnum.VINE, this.field_31);
                     }
                  }
               }
            }
         }
      }
   }
}
