package dev.monayclient.modules;

import java.lang.ref.WeakReference;
import net.minecraft.block.AbstractFireBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;

public final class ModulesHelper_16 {
   static WeakReference<ClientWorld> field_1 = new WeakReference<>(null);
   static int field_2;
   static int field_3;
   static int field_4;
   static int field_5;
   static long field_6;
   static boolean field_7;
   static SlotLiveOriginalRecord field_8;
   static SlotLiveOriginalRecord field_9;

   ModulesHelper_16() {
   }

   static ActionResult fn_1(MinecraftClient var0, Hand var1, BlockHitResult var2) {
      if (fn_9(var0)) {
         return ActionResult.FAIL;
      }

      field_7 = true;

      try {
         return var0.interactionManager.interactBlock(var0.player, var1, var2);
      } finally {
         field_7 = false;
      }
   }

   static boolean fn_2(MinecraftClient var0, BlockPos var1, BlockHitResult var2) {
      if (!fn_9(var0)
         && !RangeGroup.fn_17(var0)
         && !var0.interactionManager.isBreakingBlock()
         && ModulesHelper_32.fn_11(var0, var1)
         && ModulesHelper_32.fn_13(var0, var2, var1)
         && var0.world.getBlockState(var1).getBlock() instanceof AbstractFireBlock) {
         int var3 = field_2;
         if (var0.interactionManager.attackBlock(var1, var2.getSide()) && var3 != field_2) {
            var0.player.swingHand(Hand.MAIN_HAND);
            RangeGroup.fn_18(var0);
            fn_3(var0);
            field_9 = null;
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   static void fn_3(MinecraftClient var0) {
      field_1 = new WeakReference<>(var0.world);
      field_4 = field_2;
      field_5 = var0.player.age;
      field_6 = System.nanoTime();
   }

   static int fn_4() {
      return field_2;
   }

   public static void fn_5(int var0) {
      field_2 = var0;
   }

   public static void fn_6(ClientPlayerEntity var0, Hand var1, BlockHitResult var2) {
      field_3 = field_2;
      field_8 = null;
      CheckTabGroup.fn_18(var0, var1, var2, field_7);
      MinecraftClient var3 = MinecraftClient.getInstance();
      if (var3.world != null && var3.player == var0 && !var0.isCreative() && (field_7 || FastPlaceModule.fn_1())) {
         ItemStack var4 = var0.getStackInHand(var1);
         if (var4.getItem() instanceof BlockItem && !var4.isEmpty()) {
            BlockState var5 = var3.world.getBlockState(var2.getBlockPos());
            boolean var6 = var5.isOf(Blocks.RESPAWN_ANCHOR) && var4.isOf(Items.GLOWSTONE);
            BlockPos var7 = var6 ? var2.getBlockPos() : ModulesHelper_32.fn_8(var3, var2);
            if (var7 != null && (var6 || var3.world.getBlockState(var7).isReplaceable())) {
               field_8 = new SlotLiveOriginalRecord(
                  var1 == Hand.MAIN_HAND ? var0.getInventory().getSelectedSlot() : 40,
                  var4,
                  var4.copy(),
                  var7.toImmutable(),
                  var6 ? (Integer)var5.get(RespawnAnchorBlock.CHARGES) : -1
               );
            }
         }
      }
   }

   public static void fn_7(boolean var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      SlotLiveOriginalRecord var2 = field_8;
      field_8 = null;
      CheckTabGroup.fn_19(var1, var0);
      if (var0 && var1.world != null && var1.player != null && field_2 != field_3 && !fn_9(var1)) {
         fn_3(var1);
         field_9 = var2 != null && var2.untouched(var1.player) && var2.predicted(var1.world) ? var2 : null;
      }
   }

   public static void fn_8(ClientWorld var0, int var1) {
      AutoBaseMineModule.fn_29(var0, var1);
      ModulesHelper_15.fn_13(var0, var1);
      if (field_1.get() == var0 && field_4 != 0 && var1 - field_4 >= 0) {
         field_4 = 0;
         SlotLiveOriginalRecord var2 = field_9;
         field_9 = null;
         if (var2 != null && System.nanoTime() - field_6 < 3000000000L) {
            MinecraftClient var3 = MinecraftClient.getInstance();
            ClientPlayerEntity var4 = var3.player;
            if (var3.world == var0 && var4 != null && var4.isAlive() && !var4.isCreative() && var4.age >= field_5 && var2.untouched(var4)) {
               if (var0.getChunkManager().getWorldChunk(var2.target().getX() >> 4, var2.target().getZ() >> 4, false) != null) {
                  if (!var2.predicted(var0)) {
                     var2.live().setCount(var2.original().getCount());
                     var4.getInventory().markDirty();
                  }
               }
            }
         }
      }
   }

   public static boolean fn_9(MinecraftClient var0) {
      if (var0.world == null || var0.player == null || field_1.get() != var0.world) {
         return false;
      } else {
         return var0.player.age == field_5 ? true : field_4 != 0 && System.nanoTime() - field_6 < 3000000000L;
      }
   }

   static boolean fn_10(MinecraftClient var0) {
      return field_4 != 0 && field_1.get() == var0.world && !fn_9(var0);
   }
}
