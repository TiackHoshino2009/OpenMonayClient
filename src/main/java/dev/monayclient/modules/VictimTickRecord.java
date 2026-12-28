package dev.monayclient.modules;

import net.minecraft.entity.player.PlayerEntity;

record VictimTickRecord(PlayerEntity victim, int tick) {
}
