package dev.monayclient.modules;

import net.minecraft.entity.LivingEntity;

record TargetTickHurtRecord(LivingEntity target, int tick, int hurt, float hp, boolean critical) {
}
