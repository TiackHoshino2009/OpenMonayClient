package dev.monayclient.modules;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;

record SlotLiveOriginalRecord(int slot, ItemStack live, ItemStack original, BlockPos target, int oldCharge) {


   boolean predicted(ClientWorld var1) {
      BlockState var2 = var1.getBlockState(this.target);
      return this.oldCharge < 0
         ? var2.isOf(((BlockItem)this.original.getItem()).getBlock())
         : var2.isOf(Blocks.RESPAWN_ANCHOR) && (Integer)var2.get(RespawnAnchorBlock.CHARGES) > this.oldCharge;
   }

   boolean untouched(ClientPlayerEntity var1) {
      ItemStack var2 = var1.getInventory().getStack(this.slot);
      return var2 == this.live
         && var2 != ItemStack.EMPTY
         && var2.getCount() == this.original.getCount() - 1
         && (var2.isEmpty() || ItemStack.areItemsAndComponentsEqual(var2, this.original));
   }
}
