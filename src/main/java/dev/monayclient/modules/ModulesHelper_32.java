package dev.monayclient.modules;

import dev.monayclient.input.AimController;
import java.util.Comparator;
import java.util.function.Predicate;
import net.minecraft.block.AbstractFireBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShapeContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.DamageUtil;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.item.BucketItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import net.minecraft.world.explosion.ExplosionImpl;

final class ModulesHelper_32 {
   ModulesHelper_32() {
   }

   static boolean fn_1(ItemStack var0) {
      return var0.isIn(ItemTags.SWORDS) || var0.isIn(ItemTags.AXES) || var0.isOf(Items.MACE) || var0.isOf(Items.TRIDENT);
   }

   static Vec3d fn_2(Box var0, Vec3d var1) {
      return new Vec3d(Math.clamp(var1.x, var0.minX, var0.maxX), Math.clamp(var1.y, var0.minY, var0.maxY), Math.clamp(var1.z, var0.minZ, var0.maxZ));
   }

   static boolean fn_3(MinecraftClient var0, Entity var1, double var2) {
      double var4 = Math.min(var2, var0.player.getEntityInteractionRange());
      return var0.player.getEyePos().squaredDistanceTo(fn_2(var1.getBoundingBox(), var0.player.getEyePos())) <= var4 * var4 && var0.player.canSee(var1);
   }

   static boolean fn_4(MinecraftClient var0, LivingEntity var1, boolean var2) {
      if (var1 != null
         && var1 != var0.player
         && !var1.isRemoved()
         && var1.isAlive()
         && var1.isAttackable()
         && !var1.isInvulnerable()
         && !var1.isSpectator()
         && !CheckTabGroup.fn_9(var1)
         && !(var1 instanceof ArmorStandEntity)
         && !RangeGroup.fn_3(var1)
         && !var0.player.isTeammate(var1)) {
         return var1 instanceof PlayerEntity var3 ? !var3.isCreative() : !var2;
      } else {
         return false;
      }
   }

   static double fn_5(MinecraftClient var0, Vec3d var1) {
      Vec3d var2 = var1.subtract(var0.player.getEyePos()).normalize();
      return Math.toDegrees(Math.acos(Math.clamp(var2.dotProduct(var0.player.getRotationVec(1.0F)), -1.0, 1.0)));
   }

   static LivingEntity fn_6(MinecraftClient var0, double var1, boolean var3, double var4, DistanceHealthEnum var6, boolean var7) {
      ClientPlayerEntity var8 = var0.player;
      double var9 = Double.POSITIVE_INFINITY;
      LivingEntity var11 = null;

      for (LivingEntity var13 : var0.world.getEntitiesByClass(LivingEntity.class, var8.getBoundingBox().expand(var1), var2 -> fn_4(var0, var2, var3))) {
         Vec3d var14 = var8.getEyePos();
         if (!(var14.squaredDistanceTo(fn_2(var13.getBoundingBox(), var14)) > var1 * var1) && var8.canSee(var13) && (!var7 || fn_3(var0, var13, var1))) {
            double var15 = fn_5(var0, var13.getBoundingBox().getCenter());
            if (!(var15 > var4 * 0.5)) {
               double var17 = switch (var6) {
                  case Health -> var13.getHealth() + var13.getAbsorptionAmount();
                  case Crosshair -> var15;
                  case Distance -> var8.squaredDistanceTo(var13);
               };
               if (var17 < var9) {
                  var9 = var17;
                  var11 = var13;
               }
            }
         }
      }

      return var11;
   }

   static BlockHitResult fn_7(MinecraftClient var0) {
      return var0.crosshairTarget instanceof BlockHitResult var1 && var1.getType() == Type.BLOCK ? var1 : null;
   }

   static BlockPos fn_8(MinecraftClient var0, BlockHitResult var1) {
      if (var1 == null) {
         return null;
      }

      BlockPos var2 = var1.getBlockPos();
      return var0.world.getBlockState(var2).isReplaceable() ? var2 : var2.offset(var1.getSide());
   }

   static BlockHitResult fn_9(MinecraftClient var0, Vec3d var1, Vec3d var2, boolean var3) {
      return var0.world.raycast(new RaycastContext(var1, var2, ShapeType.OUTLINE, var3 ? FluidHandling.SOURCE_ONLY : FluidHandling.NONE, var0.player));
   }

   static boolean fn_10(BlockState var0) {
      return var0.isAir() || var0.getBlock() instanceof AbstractFireBlock && var0.isReplaceable();
   }

   static boolean fn_11(MinecraftClient var0, BlockPos var1) {
      double var2 = var0.player.getBlockInteractionRange();
      return var1 != null
         && var0.world.isInBuildLimit(var1)
         && var0.world.isChunkLoaded(var1)
         && var0.world.getWorldBorder().contains(var1)
         && var0.player.getEyePos().squaredDistanceTo(fn_2(new Box(var1), var0.player.getEyePos())) <= var2 * var2;
   }

   static BlockHitResult fn_12(MinecraftClient var0, BlockPos var1) {
      if (!fn_11(var0, var1)) {
         return null;
      }

      Vec3d var2 = var0.player.getEyePos();
      BlockHitResult var3 = fn_9(var0, var2, Vec3d.ofCenter(var1), false);
      if (fn_13(var0, var3, var1)) {
         return var3;
      }

      for (Direction var7 : Direction.values()) {
         var3 = fn_9(var0, var2, Vec3d.ofCenter(var1).add(Vec3d.of(var7.getVector()).multiply(0.48)), false);
         if (fn_13(var0, var3, var1)) {
            return var3;
         }
      }

      for (double var24 : new double[]{0.95, 0.5, 0.05}) {
         for (double var12 : new double[]{0.1, 0.9}) {
            for (double var17 : new double[]{0.1, 0.9}) {
               var3 = fn_9(var0, var2, Vec3d.of(var1).add(var12, var24, var17), false);
               if (fn_13(var0, var3, var1)) {
                  return var3;
               }
            }
         }
      }

      return null;
   }

   static boolean fn_13(MinecraftClient var0, BlockHitResult var1, BlockPos var2) {
      return var1 != null
         && var1.getType() == Type.BLOCK
         && var1.getBlockPos().equals(var2)
         && var1.getPos().distanceTo(var0.player.getEyePos()) <= var0.player.getBlockInteractionRange();
   }

   static BlockHitResult fn_14(MinecraftClient var0, BlockPos var1, boolean var2) {
      if (fn_11(var0, var1) && var0.world.getBlockState(var1).isReplaceable()) {
         if (var2 || var0.world.isSpaceEmpty(new Box(var1)) && var0.world.canPlace(Blocks.STONE.getDefaultState(), var1, ShapeContext.of(var0.player))) {
            if (var0.world.getBlockState(var1).getBlock() instanceof AbstractFireBlock) {
               BlockHitResult var3 = fn_12(var0, var1);
               if (var3 != null) {
                  return var3;
               }
            }

            for (Direction var6 : Direction.values()) {
               BlockPos var7 = var1.offset(var6);
               BlockState var8 = var0.world.getBlockState(var7);
               if (var8.isSolidBlock(var0.world, var7) && !var8.isOf(Blocks.RESPAWN_ANCHOR) && !var8.hasBlockEntity()) {
                  Vec3d var9 = Vec3d.ofCenter(var1).add(Vec3d.of(var6.getVector()).multiply(0.503));
                  BlockHitResult var10 = fn_9(var0, var0.player.getEyePos(), var9, false);
                  if (fn_13(var0, var10, var7) && var10.getSide() == var6.getOpposite()) {
                     return var10;
                  }

                  Direction var11 = var6.getAxis() == Axis.X ? Direction.UP : Direction.EAST;
                  Direction var12 = var6.getAxis() == Axis.Z ? Direction.UP : Direction.SOUTH;

                  for (double var16 : new double[]{-0.34, 0.0, 0.34}) {
                     for (double var21 : new double[]{-0.34, 0.0, 0.34}) {
                        if (var16 != 0.0 || var21 != 0.0) {
                           Vec3d var23 = var9.add(Vec3d.of(var11.getVector()).multiply(var16)).add(Vec3d.of(var12.getVector()).multiply(var21));
                           var10 = fn_9(var0, var0.player.getEyePos(), var23, false);
                           if (fn_13(var0, var10, var7) && var10.getSide() == var6.getOpposite()) {
                              return var10;
                           }
                        }
                     }
                  }
               }
            }

            return null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   static int fn_15(MinecraftClient var0, Predicate<ItemStack> var1) {
      PlayerInventory var2 = var0.player.getInventory();
      if (var1.test(var2.getSelectedStack())) {
         return var2.getSelectedSlot();
      }

      for (int var3 = 0; var3 < 9; var3++) {
         if (var1.test(var2.getStack(var3))) {
            return var3;
         }
      }

      return -1;
   }

   static int fn_16(MinecraftClient var0, Item var1) {
      return fn_15(var0, var1x -> var1x.isOf(var1));
   }

   static void fn_17(MinecraftClient var0, int var1) {
      if (var1 >= 0 && var1 <= 8 && var1 != var0.player.getInventory().getSelectedSlot()) {
         AimController.fn_1(var1);
      }
   }

   static boolean fn_18(MinecraftClient var0, ActivateKeyGroup var1, int var2, BlockHitResult var3) {
      if (var2 >= 0
         && var2 <= 8
         && (var3 == null || !ModulesHelper_16.fn_9(var0))
         && !RangeGroup.fn_17(var0)
         && (var3 == null || fn_13(var0, var3, var3.getBlockPos()))) {
         boolean var4 = var1.flag("Swap back") || var1.field_3 == AntiActionHitSelectEnum.AutoDTap || var1.field_3 == AntiActionHitSelectEnum.AutoCrystalV2;
         var1.field_23.select(var0, var2, var4);
         ActionResult var5 = var3 != null && !(var0.player.getMainHandStack().getItem() instanceof BucketItem)
            ? ModulesHelper_16.fn_1(var0, Hand.MAIN_HAND, var3)
            : var0.interactionManager.interactItem(var0.player, Hand.MAIN_HAND);
         if (var5.isAccepted()) {
            var0.player.swingHand(Hand.MAIN_HAND);
         }

         RangeGroup.fn_18(var0);
         var1.pause();
         return var5.isAccepted();
      } else {
         return false;
      }
   }

   static boolean fn_19(MinecraftClient var0, ActivateKeyGroup var1, BlockPos var2, Item var3) {
      int var4 = fn_16(var0, var3);
      if (var4 < 0) {
         return false;
      }

      BlockHitResult var5 = fn_14(var0, var2, var3 == Items.COBWEB);
      return var5 != null && fn_18(var0, var1, var4, var5);
   }

   static boolean fn_20(MinecraftClient var0, ActivateKeyGroup var1, Entity var2) {
      if (var2 != null
         && !var2.isRemoved()
         && var2.isAlive()
         && !RangeGroup.fn_17(var0)
         && fn_3(var0, var2, var1.val("Range"))
         && !(var2 instanceof LivingEntity var3 && (!fn_4(var0, var3, var1.flag("Players only")) || ModulesHelper_8.fn_2(var0, var3)))) {
         var0.interactionManager.attackEntity(var0.player, var2);
         var0.player.swingHand(Hand.MAIN_HAND);
         RangeGroup.fn_18(var0);
         var1.pause();
         return true;
      } else {
         return false;
      }
   }

   static double fn_21(Vec3d var0, LivingEntity var1) {
      double var2 = 1.0 - var1.getEntityPos().distanceTo(var0) / 12.0;
      if (var2 <= 0.0) {
         return 0.0;
      }

      var2 *= ExplosionImpl.calculateReceivedDamage(var0, var1);
      float var4 = (float)Math.floor((var2 * var2 + var2) * 42.0 + 1.0);
      float var5 = (float)var1.getAttributeValue(EntityAttributes.ARMOR_TOUGHNESS);
      return DamageUtil.getDamageLeft(var1, var4, var1.getDamageSources().explosion(null, null), var1.getArmor(), var5);
   }

   static EnderPearlEntity fn_22(MinecraftClient var0, ActivateKeyGroup var1) {
      return var0.world
         .getEntitiesByClass(
            EnderPearlEntity.class,
            var0.player.getBoundingBox().expand(var1.val("Range")),
            var2 -> var2.getId() != var1.field_10
               && var2.getOwner() != null
               && var2.getOwner() != var0.player
               && !RangeGroup.fn_3(var2.getOwner())
               && !var0.player.isTeammate(var2.getOwner())
               && var0.player.canSee(var2)
         )
         .stream()
         .min(Comparator.comparingDouble(var0.player::squaredDistanceTo))
         .orElse(null);
   }

   static BlockPos fn_23(MinecraftClient var0, EnderPearlEntity var1) {
      Vec3d var2 = var1.getEntityPos();
      Vec3d var3 = var1.getVelocity();

      for (int var4 = 0; var4 < 70; var4++) {
         Vec3d var5 = var2.add(var3);
         if (!var0.world.isChunkLoaded(BlockPos.ofFloored(var5))) {
            return null;
         }

         BlockHitResult var6 = fn_9(var0, var2, var5, false);
         if (var6.getType() == Type.BLOCK) {
            return var6.getBlockPos().offset(var6.getSide());
         }

         var2 = var5;
         var3 = var3.multiply(var0.world.getFluidState(BlockPos.ofFloored(var2)).isEmpty() ? 0.99 : 0.8).add(0.0, -0.03, 0.0);
      }

      return null;
   }
}
