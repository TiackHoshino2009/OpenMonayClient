package dev.monayclient.modules;

import java.util.function.Predicate;
import net.minecraft.block.BedBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ButtonBlock;
import net.minecraft.block.DoorBlock;
import net.minecraft.block.FenceGateBlock;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Axis;

final class ModulesHelper_13 {
   static final double[][] field_1 = new double[][]{
      {0.0, 0.0}, {0.0, 0.31}, {0.0, -0.31}, {0.31, 0.0}, {-0.31, 0.0}, {0.3, 0.3}, {-0.3, 0.3}, {0.3, -0.3}, {-0.3, -0.3}
   };

   ModulesHelper_13() {
   }

   static float fn_1(float var0, float var1, float var2) {
      float var3 = MathHelper.wrapDegrees(var1 - var0);
      float var4 = Math.min(var2, Math.max(2.4F, Math.abs(var3) * 0.58F));
      return var0 + Math.clamp(var3, -var4, var4);
   }

   static boolean fn_2(MinecraftClient var0, Vec3d var1, float var2) {
      ClientPlayerEntity var3 = var0.player;
      Vec3d var4 = var1.subtract(var3.getEyePos());
      float var5 = var4.horizontalLengthSquared() < 1.0E-6 ? var3.getYaw() : (float)Math.toDegrees(Math.atan2(-var4.x, var4.z));
      float var6 = (float)(-Math.toDegrees(Math.atan2(var4.y, var4.horizontalLength())));
      boolean var7 = Math.abs(MathHelper.wrapDegrees(var5 - var3.getYaw())) < 0.22F && Math.abs(var6 - var3.getPitch()) < 0.22F;
      var3.setYaw(fn_1(var3.getYaw(), var5, var2));
      var3.setPitch(Math.clamp(fn_1(var3.getPitch(), var6, var2), -90.0F, 90.0F));
      return var7;
   }

   static BlockHitResult fn_3(MinecraftClient var0, BlockHitResult var1) {
      ClientPlayerEntity var2 = var0.player;
      Vec3d var3 = var2.getEyePos();
      double var4 = var2.getBlockInteractionRange();
      Vec3d var6 = var2.getRotationVec(1.0F);
      Vec3d var7 = var3.add(var6.multiply(var4));
      BlockHitResult var8 = ModulesHelper_32.fn_9(var0, var3, var7, false);
      if (ModulesHelper_32.fn_13(var0, var8, var1.getBlockPos()) && var8.getSide() == var1.getSide()) {
         EntityHitResult var9 = ProjectileUtil.raycast(
            var2,
            var3,
            var8.getPos(),
            var2.getBoundingBox().stretch(var6.multiply(var4)).expand(1.0),
            var0x -> !var0x.isSpectator() && var0x.canHit(),
            var3.squaredDistanceTo(var8.getPos())
         );
         return var9 == null ? var8 : null;
      } else {
         return null;
      }
   }

   static boolean fn_4(BlockState var0) {
      Block var1 = var0.getBlock();
      return !var0.isReplaceable()
         && !var0.isAir()
         && !var0.hasBlockEntity()
         && var0.getFluidState().isEmpty()
         && var1 != Blocks.RESPAWN_ANCHOR
         && var1 != Blocks.CRAFTING_TABLE
         && var1 != Blocks.TNT
         && var1 != Blocks.NOTE_BLOCK
         && !(var1 instanceof BedBlock)
         && !(var1 instanceof DoorBlock)
         && !(var1 instanceof TrapdoorBlock)
         && !(var1 instanceof FenceGateBlock)
         && !(var1 instanceof ButtonBlock)
         && var1 != Blocks.LEVER;
   }

   static BlockHitResult fn_5(MinecraftClient var0, Vec3d var1, BlockPos var2, Predicate<BlockHitResult> var3) {
      double var4 = var0.player.getBlockInteractionRange();

      for (Direction var9 : Direction.values()) {
         BlockPos var10 = var2.offset(var9);
         if (var0.world.isInBuildLimit(var10) && var0.world.isChunkLoaded(var10) && var0.world.getWorldBorder().contains(var10)) {
            BlockState var11 = var0.world.getBlockState(var10);
            if (fn_4(var11)) {
               Vec3d var12 = Vec3d.of(var9.getVector());
               Vec3d var13 = Vec3d.ofCenter(var2).add(var12.multiply(0.5));
               if (!(var1.subtract(var13).dotProduct(var12) > 0.001) || !var11.isFullCube(var0.world, var10)) {
                  Direction var14 = var9.getAxis() == Axis.X ? Direction.SOUTH : Direction.EAST;
                  Direction var15 = var9.getAxis() == Axis.Y ? Direction.SOUTH : Direction.UP;

                  for (double[] var19 : field_1) {
                     Vec3d var20 = var13.add(Vec3d.of(var14.getVector()).multiply(var19[0])).add(Vec3d.of(var15.getVector()).multiply(var19[1]));
                     if (!(var20.squaredDistanceTo(var1) > (var4 + 0.03) * (var4 + 0.03))) {
                        BlockHitResult var21 = ModulesHelper_32.fn_9(var0, var1, var20.add(var12.multiply(0.015)), false);
                        if (var21.getType() == Type.BLOCK
                           && var21.getBlockPos().equals(var10)
                           && var21.getSide() == var9.getOpposite()
                           && !(var21.getPos().squaredDistanceTo(var1) > var4 * var4)
                           && (var3 == null || var3.test(var21))) {
                           return var21;
                        }
                     }
                  }
               }
            }
         }
      }

      return null;
   }
}
