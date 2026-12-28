package dev.monayclient.modules;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

final class ModulesHelper_22 {
   static final int field_1 = 32768;
   final List<BlockLayerLaneRecord> field_2;
   final int field_3;
   final int field_4;

   static long fn_1(BlockPos var0, BlockPos var1) {
      return (1L + var1.getX() - var0.getX()) * (1L + var1.getY() - var0.getY()) * (1L + var1.getZ() - var0.getZ());
   }

   ModulesHelper_22(BlockPos var1, BlockPos var2, Vec3d var3, int var4) {
      long var5 = fn_1(var1, var2);
      if (var4 >= 1 && var4 <= 3 && var5 >= 1L && var5 <= 32768L && var1.getX() <= var2.getX() && var1.getZ() <= var2.getZ() && var1.getY() <= var2.getY()) {
         int var7 = var2.getX() - var1.getX() + 1;
         int var8 = var2.getZ() - var1.getZ() + 1;
         boolean var9 = var7 > var8;
         int var10 = Math.max(var7, var8);
         int var11 = Math.min(var7, var8);
         boolean var12 = var3.x < (var1.getX() + var2.getX() + 1) * 0.5;
         boolean var13 = var3.z < (var1.getZ() + var2.getZ() + 1) * 0.5;
         Direction var14 = var9 ? (var12 ? Direction.EAST : Direction.WEST) : (var13 ? Direction.SOUTH : Direction.NORTH);
         Direction var15 = var9 ? (var13 ? Direction.SOUTH : Direction.NORTH) : (var12 ? Direction.EAST : Direction.WEST);
         BlockPos var16 = new BlockPos(var12 ? var1.getX() : var2.getX(), var2.getY(), var13 ? var1.getZ() : var2.getZ());
         this.field_3 = (var11 + var4 - 1) / var4;
         this.field_4 = var2.getY() - var1.getY() + 1;
         this.field_2 = new ArrayList<>((int)var5);
         boolean var17 = true;

         for (int var18 = 0; var18 < this.field_4; var18++) {
            for (int var19 = 0; var19 < this.field_3; var19++) {
               int var20 = var18 % 2 == 0 ? var19 : this.field_3 - 1 - var19;
               int var21 = var20 * var4;
               int var22 = Math.min(var4, var11 - var21);

               for (int var23 = 0; var23 < var10; var23++) {
                  int var24 = var17 ? var23 : var10 - 1 - var23;
                  BlockPos var25 = var16.down(var18).offset(var14, var24).offset(var15, var21);
                  BlockPos var26 = var25.offset(var15, (var22 - 1) / 2).offset(var17 ? var14.getOpposite() : var14);

                  for (int var27 = 0; var27 < var22; var27++) {
                     int var28 = (var23 + var18 & 1) == 0 ? var27 : var22 - 1 - var27;
                     this.field_2.add(new BlockLayerLaneRecord(var25.offset(var15, var28), var18 + 1, var19 + 1, var26));
                  }
               }

               var17 = !var17;
            }
         }
      } else {
         throw new IllegalArgumentException("bad excavation bounds");
      }
   }
}
