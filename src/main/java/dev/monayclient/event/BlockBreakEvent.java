package dev.monayclient.event;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public record BlockBreakEvent(BlockPos pos, Direction direction) {
}
