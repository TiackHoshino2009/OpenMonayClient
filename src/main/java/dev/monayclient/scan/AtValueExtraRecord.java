package dev.monayclient.scan;

import net.minecraft.util.math.BlockPos;

record AtValueExtraRecord(BlockPos at, int value, boolean extra, int depth) {
}
