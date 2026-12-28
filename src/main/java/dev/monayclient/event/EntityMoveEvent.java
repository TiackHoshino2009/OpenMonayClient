package dev.monayclient.event;

import net.minecraft.entity.Entity;

public record EntityMoveEvent(Entity entity, double x, double y) {
}
