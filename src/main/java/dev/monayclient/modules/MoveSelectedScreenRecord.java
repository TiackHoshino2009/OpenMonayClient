package dev.monayclient.modules;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.item.ItemStack;

record MoveSelectedScreenRecord(FromToRecord move, int selected, Screen screen, ItemStack source, ItemStack target) {
}
