package dev.monayclient.modules;

import net.minecraft.item.Item;
import net.minecraft.util.math.BlockPos;

record ItemHitDestRecord(Item item, BlockPos hit, BlockPos dest, boolean auto, boolean anchor) {
}
