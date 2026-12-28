package dev.monayclient.modules;

import dev.monayclient.mixin.InputAccessor;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.minecraft.block.AbstractFireBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;

final class ModulesHelper_30 {
   final Deque<BlockPos> field_1 = new ArrayDeque<>();
   int field_2;
   int field_3;
   boolean field_4;
   Vec3d field_5;
   Vec3d field_6;

   void stop() {
      this.field_1.clear();
      this.field_3 = 0;
      this.field_6 = null;
      this.field_4 = false;
      this.field_5 = null;
   }

   Iterable<BlockPos> steps() {
      return this.field_1;
   }

   boolean walking() {
      return !this.field_1.isEmpty();
   }

   static boolean fn_1(MinecraftClient var0, BlockPos var1) {
      if (var0.world.isChunkLoaded(var1) && var0.world.getWorldBorder().contains(var1) && var0.world.isInBuildLimit(var1.up())) {
         BlockState var2 = var0.world.getBlockState(var1.down());
         if (var2.isSideSolidFullSquare(var0.world, var1.down(), Direction.UP)
            && !var2.isOf(Blocks.MAGMA_BLOCK)
            && !var2.isOf(Blocks.CAMPFIRE)
            && !var2.isOf(Blocks.SOUL_CAMPFIRE)
            && !var2.isOf(Blocks.CACTUS)
            && !var2.isOf(Blocks.POWDER_SNOW)
            && var2.getFluidState().isEmpty()) {
            for (BlockPos var4 : List.of(var1, var1.up())) {
               BlockState var5 = var0.world.getBlockState(var4);
               if (!var5.getCollisionShape(var0.world, var4).isEmpty()
                  || !var5.getFluidState().isEmpty()
                  || var5.isOf(Blocks.POWDER_SNOW)
                  || var5.isOf(Blocks.COBWEB)
                  || var5.isOf(Blocks.SWEET_BERRY_BUSH)
                  || var5.isOf(Blocks.FIRE)
                  || var5.isOf(Blocks.SOUL_FIRE)
                  || var5.isOf(Blocks.NETHER_PORTAL)
                  || var5.isOf(Blocks.END_PORTAL)) {
                  return false;
               }
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   static double fn_2(BlockPos var0, BlockPos var1) {
      return Vec3d.ofBottomCenter(var0).add(0.0, 1.6, 0.0).distanceTo(Vec3d.ofCenter(var1));
   }

   boolean plan(MinecraftClient var1, BlockPos var2) {
      return this.plan(var1, var2, false);
   }

   void step(MinecraftClient var1, BlockPos var2) {
      this.stop();
      this.field_1.add(var2);
      this.field_2 = var1.player.age;
   }

   boolean plan(MinecraftClient var1, BlockPos var2, boolean var3) {
      this.stop();
      BlockPos var4 = var1.player.getBlockPos();
      if (!fn_1(var1, var4)) {
         return false;
      }

      HashMap var5 = new HashMap();
      ArrayDeque var6 = new ArrayDeque();
      var5.put(var4, var4);
      var6.add(var4);
      BlockPos var7 = null;
      double var8 = Double.MAX_VALUE;
      double var10 = Math.min(3.7, var1.player.getBlockInteractionRange() - 0.35);

      while (!var6.isEmpty() && var5.size() < 768) {
         BlockPos var12 = (BlockPos)var6.removeFirst();
         double var13 = fn_2(var12, var2);
         if (!var12.equals(var4) && !var12.equals(var2) && !var12.up().equals(var2)) {
            if (var13 <= var10) {
               BlockHitResult var15 = ModulesHelper_32.fn_9(var1, Vec3d.ofBottomCenter(var12).add(0.0, 1.62, 0.0), Vec3d.ofCenter(var2), false);
               if (var3 ? var15.getType() == Type.BLOCK && var15.getBlockPos().equals(var2) : var15.getType() == Type.MISS) {
                  var7 = var12;
                  break;
               }
            }

            if (var13 < var8 && var13 < fn_2(var4, var2) - 0.4 && var13 > var10) {
               var8 = var13;
               var7 = var12;
            }
         }

         for (Direction var16 : net.minecraft.util.math.Direction.Type.HORIZONTAL) {
            BlockPos var17 = var12.offset(var16);
            if (var1.world.isChunkLoaded(var17)) {
               if (!fn_1(var1, var17)) {
                  if (var1.world.isAir(var12.up(2)) && fn_1(var1, var17.up())) {
                     var17 = var17.up();
                  } else {
                     if (!var1.world.isAir(var17.up()) || !fn_1(var1, var17.down())) {
                        continue;
                     }

                     var17 = var17.down();
                  }
               }

               if (!var5.containsKey(var17)) {
                  var5.put(var17, var12);
                  var6.addLast(var17);
               }
            }
         }
      }

      if (var7 == null) {
         return false;
      }

      while (!var7.equals(var4)) {
         this.field_1.addFirst(var7);
         var7 = (BlockPos)var5.get(var7);
      }

      this.field_2 = var1.player.age;
      return true;
   }

   static boolean fn_3(MinecraftClient var0, BlockPos var1) {
      BlockState var2 = var0.world.getBlockState(var1);
      return var2.getCollisionShape(var0.world, var1).isEmpty()
         && var2.getFluidState().isEmpty()
         && !var2.isOf(Blocks.FIRE)
         && !var2.isOf(Blocks.SOUL_FIRE)
         && !var2.isOf(Blocks.POWDER_SNOW)
         && !var2.isOf(Blocks.COBWEB)
         && !var2.isOf(Blocks.CACTUS)
         && !var2.isOf(Blocks.SWEET_BERRY_BUSH);
   }

   static BlockPos fn_4(MinecraftClient var0, BlockPos var1, Direction var2) {
      BlockPos var3 = var1.offset(var2);
      if (!var0.world.isChunkLoaded(var3)) {
         return null;
      } else if (fn_1(var0, var3)) {
         return var3;
      } else if (fn_3(var0, var1.up(2)) && fn_1(var0, var3.up())) {
         return var3.up();
      } else {
         return fn_3(var0, var3.up()) && fn_1(var0, var3.down()) ? var3.down() : null;
      }
   }

   boolean work(MinecraftClient var1, BlockPos var2, BlockPos var3, boolean var4) {
      return this.work(var1, var2, var3, var4, Set.of());
   }

   boolean work(MinecraftClient var1, BlockPos var2, BlockPos var3, boolean var4, Set<BlockPos> var5) {
      this.stop();
      BlockPos var6 = var1.player.getBlockPos();
      if (fn_1(var1, var6) && var1.player.isOnGround()) {
         HashMap var7 = new HashMap();
         ArrayDeque var8 = new ArrayDeque();
         var8.add(var6);
         var7.put(var6, var6);
         HashMap var9 = new HashMap();
         var9.put(var6, 0);
         BlockPos var10 = null;
         BlockPos var11 = null;
         double var12 = Double.MAX_VALUE;
         double var14 = fn_2(var6, var2) - 0.6;
         double var16 = var1.player.getBlockInteractionRange();
         int var18 = Integer.MAX_VALUE;

         while (!var8.isEmpty() && var7.size() < 1024) {
            BlockPos var19 = (BlockPos)var8.removeFirst();
            int var20 = (Integer)var9.get(var19);
            if (var20 > var18) {
               break;
            }

            double var21 = fn_2(var19, var2);
            if (var20 > 0 && !var5.contains(var19) && !var19.equals(var2) && !var19.up().equals(var2) && !var19.down().equals(var2)) {
               if (var21 < var14 && var21 > var16) {
                  var11 = var19;
                  var14 = var21;
               }

               if (var21 <= var16 + 0.65) {
                  Vec3d var23 = Vec3d.ofBottomCenter(var19).add(0.0, var1.player.getStandingEyeHeight(), 0.0);
                  boolean var24;
                  if (!var4 && !(var1.world.getBlockState(var2).getBlock() instanceof AbstractFireBlock)) {
                     var24 = ModulesHelper_13.fn_5(var1, var23, var2, null) != null;
                  } else {
                     BlockHitResult var25 = ModulesHelper_32.fn_9(var1, var23, Vec3d.ofCenter(var2), false);
                     var24 = var25.getType() == Type.BLOCK
                        && var25.getBlockPos().equals(var2)
                        && var25.getPos().squaredDistanceTo(var23) < (var16 - 0.12) * (var16 - 0.12);
                  }

                  if (var24) {
                     double var29 = (var4 && var19.getY() > var6.getY() ? 3 : 0)
                        + var20 * 0.8
                        + Math.abs(var21 - 2.2) * 1.35
                        + Math.abs(var19.getY() - var6.getY()) * 0.4;
                     if (var3 != null) {
                        var29 += Math.min(8.0, Math.sqrt(var3.getSquaredDistance(var19))) * 1.1;
                     }

                     if (var29 < var12) {
                        var12 = var29;
                        var10 = var19;
                        var18 = Math.min(var18, var20 + 3);
                     }
                  }
               }
            }

            if (var20 < var18) {
               for (Direction var28 : net.minecraft.util.math.Direction.Type.HORIZONTAL) {
                  BlockPos var30 = fn_4(var1, var19, var28);
                  if (var30 != null && !var7.containsKey(var30) && (!var30.equals(var2) || !var4)) {
                     var7.put(var30, var19);
                     var9.put(var30, var20 + 1);
                     var8.addLast(var30);
                  }
               }
            }
         }

         if (var10 == null) {
            var10 = var11;
         }

         if (var10 == null) {
            return false;
         }

         while (!var10.equals(var6)) {
            this.field_1.addFirst(var10);
            var10 = (BlockPos)var7.get(var10);
         }

         this.field_2 = var1.player.age;
         this.field_4 = true;
         this.field_5 = Vec3d.ofCenter(var2);
         return true;
      } else {
         return false;
      }
   }

   boolean tick(MinecraftClient var1) {
      return this.tick(var1, 14.0F);
   }

   boolean tick(MinecraftClient var1, float var2) {
      return this.tick(var1, var2, null);
   }

   boolean tick(MinecraftClient var1, float var2, ModulesHelper_20 var3) {
      if (!this.walking()) {
         return true;
      }

      Vec3d var4 = var1.player.getEntityPos();
      if (this.field_6 != null && var4.squaredDistanceTo(this.field_6) < 2.5E-4) {
         this.field_3++;
      } else {
         this.field_3 = 0;
      }

      this.field_6 = var4;
      if (var1.player.age - this.field_2 <= 240 && this.field_3 <= 18) {
         BlockPos var5 = this.field_1.getFirst();
         if (fn_1(var1, var5) && !(Math.abs(var4.y - var5.getY()) > 1.6) && !(var4.squaredDistanceTo(Vec3d.ofBottomCenter(var5)) > 5.0)) {
            if (this.field_4 && var3 != null) {
               Vec3d var8 = Vec3d.ofBottomCenter((Vec3i)this.field_1.getLast()).add(0.0, var1.player.getStandingEyeHeight(), 0.0);
               var3.turn(var1.player, this.field_5.subtract(var8), var2);
            } else if (this.field_4) {
               Vec3d var6 = Vec3d.ofBottomCenter(var5).subtract(var4);
               Vec3d var7 = this.field_1.size() <= 2 ? this.field_5 : var1.player.getEyePos().add(var6.x * 3.0, -0.5, var6.z * 3.0);
               if (var7.subtract(var1.player.getEyePos()).horizontalLength() > 0.15) {
                  ModulesHelper_13.fn_2(var1, var7, Math.min(14.0F, var2));
               }
            }

            double var9 = Math.hypot(var5.getX() + 0.5 - var4.x, var5.getZ() + 0.5 - var4.z);
            if (Math.abs(var4.y - var5.getY()) < 0.17
               && var9 < (this.field_4 && this.field_1.size() == 1 ? 0.175 : 0.28)
               && (!this.field_4 || var1.player.isOnGround())) {
               this.field_1.removeFirst();
               this.field_2 = var1.player.age;
               this.field_3 = 0;
               if (!this.walking()) {
                  this.stop();
               }
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   void steer(MinecraftClient var1, Input var2) {
      this.steer(var1, var2, null);
   }

   void steer(MinecraftClient var1, Input var2, ModulesHelper_20 var3) {
      if (this.walking()
         && ActivateKeyGroup.fn_18(var1)
         && !var2.playerInput.forward()
         && !var2.playerInput.backward()
         && !var2.playerInput.left()
         && !var2.playerInput.right()
         && !var2.playerInput.sneak()
         && !var2.playerInput.jump()) {
         BlockPos var4 = this.field_1.getFirst();
         ClientPlayerEntity var5 = var1.player;
         if (fn_1(var1, var4) && !var5.isTouchingWater() && !var5.isInLava() && !var5.isGliding() && !var5.hasVehicle()) {
            double var6 = var4.getX() + 0.5 - var5.getX();
            double var8 = var4.getZ() + 0.5 - var5.getZ();
            double var10 = Math.toRadians(var5.getYaw());
            double var12 = Math.min(0.86 / Math.max(0.01, Math.hypot(var6, var8)), this.field_4 && this.field_1.size() == 1 ? 1.65 : 2.25);
            if (this.field_4) {
               if (var1.options.attackKey.isPressed() || ModulesHelper_7.fn_2(var1)) {
                  return;
               }

               if (var5.isOnGround() && var4.getY() > var5.getY() + 0.6 && Math.hypot(var6, var8) > 0.65) {
                  var12 *= 0.8;
               }
            }

            if (var3 != null) {
               boolean var14 = false;
               if (this.field_1.size() > 1) {
                  Iterator var15 = this.field_1.iterator();
                  var15.next();
                  BlockPos var16 = (BlockPos)var15.next();
                  int var17 = var16.getX() - var4.getX();
                  int var18 = var16.getZ() - var4.getZ();
                  var14 = var4.getY() == var16.getY()
                     && var4.getY() == var5.getBlockY()
                     && var6 * var17 + var8 * var18 > 0.0
                     && Math.abs(var6 * var18 - var8 * var17) < 0.14;
               }

               Vec3d var20 = var5.getVelocity();
               var3.advance(var6, var8, var20.x, var20.z, var5.isOnGround(), var14, var4.getY() - var5.getY() > 0.6, this.field_1.size() == 1);
               var6 = var3.x();
               var8 = var3.z();
               var12 = 1.0;
            }

            float var19 = (float)((var8 * Math.cos(var10) - var6 * Math.sin(var10)) * var12);
            float var21 = (float)((var6 * Math.cos(var10) + var8 * Math.sin(var10)) * var12);
            ((InputAccessor)var2).monay$setMovement(new Vec2f(var21, var19));
            if (var5.isOnGround() && var4.getY() - var5.getY() > 0.6) {
               var2.jump();
            }
         }
      }
   }
}
