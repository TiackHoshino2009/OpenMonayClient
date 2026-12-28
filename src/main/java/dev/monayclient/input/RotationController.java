package dev.monayclient.input;

import dev.monayclient.MonayClient;
import dev.monayclient.mixin.MinecraftClientAccessor;
import dev.monayclient.module.Module;
import dev.monayclient.modules.FriendsModule;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.WorldChunk;

public class RotationController {
   public static List<WorldChunk> fn_1() {
      if (MinecraftClient.getInstance().world != null && MinecraftClient.getInstance().player != null) {
         int var0 = Math.max(2, MinecraftClient.getInstance().options.getClampedViewDistance()) + 3;
         int var1 = 2 * var0 + 1;
         ArrayList var2 = new ArrayList(var1 * var1);
         ChunkPos var3 = MinecraftClient.getInstance().player.getChunkPos();
         int var4 = var3.x;
         int var5 = var3.z;
         int var6 = var4 - var0;
         int var7 = var4 + var0;
         int var8 = var5 - var0;
         int var9 = var5 + var0;

         for (int var10 = var6; var10 <= var7; var10++) {
            for (int var11 = var8; var11 <= var9; var11++) {
               if (MinecraftClient.getInstance().world.isChunkLoaded(var10, var11)) {
                  WorldChunk var12 = MinecraftClient.getInstance().world.getChunk(var10, var11);
                  if (var12 != null) {
                     var2.add(var12);
                  }
               }
            }
         }

         return var2;
      } else {
         return List.of();
      }
   }

   public static boolean fn_2() {
      if (MinecraftClient.getInstance().world != null && MinecraftClient.getInstance().player != null) {
         for (PlayerEntity var1 : MinecraftClient.getInstance().world.getPlayers()) {
            if (var1 != MinecraftClient.getInstance().player
               && !fn_12(var1)
               && var1.squaredDistanceTo(MinecraftClient.getInstance().player) <= 36.0
               && !var1.isDead()) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static boolean fn_3(BlockPos var0, Block var1) {
      return MinecraftClient.getInstance().world != null && MinecraftClient.getInstance().player != null
         ? MinecraftClient.getInstance().world.getBlockState(var0).getBlock() == var1
         : false;
   }

   public static boolean fn_4(BlockPos var0) {
      return !fn_3(var0, Blocks.RESPAWN_ANCHOR) ? false : (Integer)MinecraftClient.getInstance().world.getBlockState(var0).get(RespawnAnchorBlock.CHARGES) != 0;
   }

   public static boolean fn_5(BlockPos var0) {
      return !fn_3(var0, Blocks.RESPAWN_ANCHOR) ? false : (Integer)MinecraftClient.getInstance().world.getBlockState(var0).get(RespawnAnchorBlock.CHARGES) == 0;
   }

   public static void fn_6(BlockHitResult var0, boolean var1) {
      if (MinecraftClient.getInstance().world != null
         && MinecraftClient.getInstance().player != null
         && MinecraftClient.getInstance().interactionManager != null) {
         ActionResult var2 = MinecraftClient.getInstance().interactionManager.interactBlock(MinecraftClient.getInstance().player, Hand.MAIN_HAND, var0);
         if (var2.isAccepted()) {
            if (var2.isAccepted() && var1) {
               MinecraftClient.getInstance().player.swingHand(Hand.MAIN_HAND);
            }
         }
      }
   }

   public static void fn_7(boolean var0, boolean var1) {
      if (MinecraftClient.getInstance().world != null
         && MinecraftClient.getInstance().player != null
         && MinecraftClient.getInstance().interactionManager != null) {
         if (!var0) {
            ((MinecraftClientAccessor)MinecraftClient.getInstance()).setAttackCooldown(0);
         }

         if (var1 || ((MinecraftClientAccessor)MinecraftClient.getInstance()).getAttackCooldown() <= 0) {
            if (!MinecraftClient.getInstance().player.isUsingItem()) {
               if (var0 && MinecraftClient.getInstance().crosshairTarget != null && MinecraftClient.getInstance().crosshairTarget.getType() == Type.BLOCK) {
                  BlockHitResult var2 = (BlockHitResult)MinecraftClient.getInstance().crosshairTarget;
                  BlockPos var3 = var2.getBlockPos();
                  if (!MinecraftClient.getInstance().world.getBlockState(var3).isAir()) {
                     Direction var4 = var2.getSide();
                     if (MinecraftClient.getInstance().interactionManager.updateBlockBreakingProgress(var3, var4)) {
                        MinecraftClient.getInstance().world.spawnBlockBreakingParticle(var3, var4);
                        MinecraftClient.getInstance().player.swingHand(Hand.MAIN_HAND);
                     }
                  }
               } else {
                  MinecraftClient.getInstance().interactionManager.cancelBlockBreaking();
               }
            }
         }
      }
   }

   public static boolean fn_8(PlayerEntity var0) {
      if (MinecraftClient.getInstance().player != null && var0 != null) {
         Vec3d var1 = MinecraftClient.getInstance().player.getEntityPos();
         Vec3d var2 = var0.getEntityPos();
         Vec3d var3 = var1.subtract(var2).normalize();
         float var4 = var0.getYaw();
         float var5 = var0.getPitch();
         double var6 = new Vec3d(
               -Math.sin(Math.toRadians(var4)) * Math.cos(Math.toRadians(var5)),
               -Math.sin(Math.toRadians(var5)),
               Math.cos(Math.toRadians(var4)) * Math.cos(Math.toRadians(var5))
            )
            .normalize()
            .dotProduct(var3);
         return var6 < 0.0;
      } else {
         return false;
      }
   }

   public static boolean fn_9(BlockPos var0) {
      if (MinecraftClient.getInstance().world != null && MinecraftClient.getInstance().player != null) {
         BlockPos var1 = var0.up();
         if (!MinecraftClient.getInstance().world.isAir(var1)) {
            return false;
         }

         double var2 = var1.getX();
         double var4 = var1.getY();
         double var6 = var1.getZ();
         List<Entity> var8 = MinecraftClient.getInstance().world.getOtherEntities(null, new Box(var2, var4, var6, var2 + 1.0, var4 + 1.0, var6 + 1.0));
         var8.removeIf(RotationController::fn_13);
         return var8.isEmpty();
      } else {
         return false;
      }
   }

   public static void fn_10(Entity var0, boolean var1) {
      if (MinecraftClient.getInstance().world != null
         && MinecraftClient.getInstance().player != null
         && MinecraftClient.getInstance().interactionManager != null) {
         MinecraftClient.getInstance().interactionManager.attackEntity(MinecraftClient.getInstance().player, var0);
         if (var1) {
            MinecraftClient.getInstance().player.swingHand(Hand.MAIN_HAND);
         }
      }
   }

   public static YawPitch fn_11(Entity var0, Vec3d var1) {
      double var2 = var1.x - var0.getX();
      double var4 = var1.y - var0.getEyeY();
      double var6 = var1.z - var0.getZ();
      double var8 = MathHelper.sqrt((float)(var2 * var2 + var6 * var6));
      return new YawPitch(
         MathHelper.wrapDegrees(Math.toDegrees(Math.atan2(var6, var2)) - 90.0), -MathHelper.wrapDegrees(Math.toDegrees(Math.atan2(var4, var8)))
      );
   }

   public static boolean fn_12(PlayerEntity var0) {
      for (Module var2 : MonayClient.MODULES.all()) {
         if (var2 instanceof FriendsModule var3) {
            return var3.isFriend(var0);
         }
      }

      return false;
   }

   private static boolean fn_13(Entity var0) {
      return var0 instanceof ItemEntity;
   }
}
