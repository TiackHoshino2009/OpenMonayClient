package dev.monayclient.modules;

import net.minecraft.util.math.BlockPos;

record PosTrialSmpRecord(BlockPos pos, boolean trial, boolean smp, String mob, double dist) {
}
