package dev.monayclient.scan;

import net.minecraft.util.math.Vec3d;

record DetectorFootTintRecord(SusChunkFinderModule detector, Vec3d foot, int tint, double distance, Vec3d direction, double width) {
}
