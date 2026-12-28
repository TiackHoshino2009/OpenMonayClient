package dev.monayclient.modules;

import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.HashSet;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.registry.Registries;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Identifier;

public final class ItemDropperModule extends Module {
   private final Setting<SpawnerOrderEnum> from = Settings.enumValue("From", SpawnerOrderEnum.Spawner);
   private final Setting<SimplePagedEnum> dropMode = Settings.enumValue("DropMode", SimplePagedEnum.Simple);
   private final Setting<String> item = Settings.string("Item", "minecraft:bone");
   private final Setting<Double> batchDelay = Settings.number("BatchDelay", 0.0, 120.0, 30.0, 1.0);
   private final Setting<Double> pageAmount = Settings.number("PageAmount", 1.0, 10.0, 2.0, 1.0);
   private final Setting<Double> pageSwitchDelay = Settings.number("PageSwitchDelay", 5.0, 120.0, 40.0, 1.0);
   private int field_1;
   private int field_2;

   public ItemDropperModule() {
      super("ItemDropper", ModuleCategory.MISC);
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(this.from, this.dropMode, this.item, this.batchDelay, this.pageAmount, this.pageSwitchDelay);
   }

   @Override
   protected void onEnable() {
      this.field_1 = 20;
      this.field_2 = 0;
   }

   @Override
   protected void onDisable() {
      this.field_1 = 0;
      this.field_2 = 0;
   }

   @Override
   public void tick(MinecraftClient var1) {
      if (var1.player != null && var1.world != null && var1.interactionManager != null && var1.isInSingleplayer() && var1.player.isAlive()) {
         if (this.field_1 > 0) {
            this.field_1--;
         } else if (this.from.get() != SpawnerOrderEnum.Spawner || var1.currentScreen instanceof GenericContainerScreen) {
            if (this.from.get() != SpawnerOrderEnum.Order || var1.currentScreen instanceof InventoryScreen) {
               ScreenHandler var2 = var1.player.currentScreenHandler;
               if (var2.getCursorStack().isEmpty()) {
                  HashSet var3 = new HashSet();

                  for (String var7 : this.item.get().split("[,;\\s]+")) {
                     Identifier var8 = Identifier.tryParse(var7.trim());
                     if (var8 != null && Registries.ITEM.containsId(var8)) {
                        var3.add(var8);
                     }
                  }

                  if (!var3.isEmpty()) {
                     for (Slot var10 : var2.slots) {
                        if (var10.inventory == var1.player.getInventory()
                           && var10.getIndex() >= 0
                           && var10.getIndex() < 36
                           && var10.hasStack()
                           && var10.canTakeItems(var1.player)
                           && var3.contains(Registries.ITEM.getId(var10.getStack().getItem()))) {
                           var1.interactionManager.clickSlot(var2.syncId, var10.id, 1, SlotActionType.THROW, var1.player);
                           this.field_1 = this.pageSwitchDelay.get().intValue();
                           if (this.dropMode.get() == SimplePagedEnum.Paged && ++this.field_2 >= this.pageAmount.get().intValue()) {
                              this.field_2 = 0;
                              this.field_1 = Math.max(this.field_1, 1200 * this.batchDelay.get().intValue());
                           }

                           return;
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
