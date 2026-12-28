package dev.monayclient.hud;

import net.minecraft.item.ItemStack;

record HudModuleRow(String id, String title, boolean on, boolean flag, ItemStack icon, long start) {
}
