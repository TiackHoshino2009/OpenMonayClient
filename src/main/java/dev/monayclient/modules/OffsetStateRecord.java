package dev.monayclient.modules;

import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;

public record OffsetStateRecord(BlockPos offset, BlockState state) {
}
