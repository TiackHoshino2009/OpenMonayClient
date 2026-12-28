package dev.monayclient.modules;

import net.minecraft.util.math.BlockPos;

record BlockLayerLaneRecord(BlockPos block, int layer, int lane, BlockPos behind) {
}
