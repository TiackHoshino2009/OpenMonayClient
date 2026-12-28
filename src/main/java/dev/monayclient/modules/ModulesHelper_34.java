package dev.monayclient.modules;

import dev.monayclient.event.Events;
import dev.monayclient.gui.GuiManager;
import dev.monayclient.mixin.HandledScreenMixin;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.EnumMap;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;

public final class ModulesHelper_34 extends Module {
   static final EnumMap<InventoryTotemV1TotemGuardEnum, ModulesHelper_34> field_1 = new EnumMap<>(InventoryTotemV1TotemGuardEnum.class);
   static InventoryScreen field_2;
   static InventoryScreen field_3;
   static ModulesHelper_34 field_4;
   final InventoryTotemV1TotemGuardEnum field_5;
   final Setting<Double> delayTicks;
   final Setting<Double> hotbarSlot;
   final Setting<Double> stayOpen;
   final Setting<Double> health = Settings.number("Health", 1.0, 40.0, 12.0, 1.0);
   final Setting<Boolean> autoOpen = Settings.bool("AutoOpen", true);
   final Setting<Boolean> selectAfterRefill = Settings.bool("SelectAfterRefill", true);
   final Setting<Boolean> emptyOffhandOnly = Settings.bool("EmptyOffhandOnly", false);
   final Setting<Boolean> lowHealthOnly = Settings.bool("Low health only", false);
   final Setting<Boolean> holdShift = Settings.bool("HoldShift", false);
   final Setting<Boolean> useHotbarSource = Settings.bool("UseHotbarSource", true);
   final Setting<Boolean> refillHotbar = Settings.bool("RefillHotbar", true);
   final Setting<Boolean> refillOnPop = Settings.bool("RefillOnPop", true);
   final Setting<Boolean> protectRefill = Settings.bool("ProtectRefill", true);
   final Setting<Boolean> waitForShield = Settings.bool("WaitForShield", true);
   final Setting<Boolean> swapOccupiedSlot;
   final Setting<Boolean> arrowTap = Settings.bool("ArrowTap", true);
   final Setting<Boolean> arrowKeepTwo = Settings.bool("ArrowKeepTwo", false);
   final Setting<Boolean> refillHighlight = Settings.bool("RefillHighlight", true);
   ClientPlayerEntity field_6;
   ClientWorld field_7;
   int field_8 = -1;
   int field_9 = -100;
   int field_10 = -1;
   long field_11;
   int field_12;
   int field_13;
   int field_14;
   int field_15;
   int field_16;
   int field_17;
   int field_18 = -100;
   int field_19 = -1;
   int field_20;
   int field_21;
   int field_22 = -100;
   boolean field_23;
   boolean field_24;
   boolean field_25;
   MoveSelectedScreenRecord field_26;

   boolean fn_1() {
      return this.field_5 == InventoryTotemV1TotemGuardEnum.AutoTotem || this.field_5 == InventoryTotemV1TotemGuardEnum.InventoryTotemV1;
   }

   boolean fn_2() {
      return this.fn_1() || this.field_5 == InventoryTotemV1TotemGuardEnum.TotemGuard;
   }

   ModulesHelper_34(InventoryTotemV1TotemGuardEnum var1) {
      super(var1.name(), ModuleCategory.COMBAT);
      this.field_5 = var1;
      this.hotbarSlot = Settings.number("HotbarSlot", 1.0, 9.0, var1 == InventoryTotemV1TotemGuardEnum.AutoTotem ? 1.0 : 6.0, 1.0);
      this.delayTicks = Settings.number(
         "Delay (ticks)",
         var1 == InventoryTotemV1TotemGuardEnum.InventoryTotemV1 ? 0.0 : 1.0,
         40.0,
         var1 == InventoryTotemV1TotemGuardEnum.InventoryTotemV1 ? 0.0 : 1.0,
         1.0
      );
      this.stayOpen = Settings.number("StayOpen", 0.0, 12.0, var1 == InventoryTotemV1TotemGuardEnum.InventoryTotemV1 ? 1.0 : 2.0, 1.0);
      this.swapOccupiedSlot = Settings.bool("SwapOccupiedSlot", var1 == InventoryTotemV1TotemGuardEnum.AutoTotem);
      field_1.put(var1, this);
      if (this.fn_1() || this.field_5 == InventoryTotemV1TotemGuardEnum.AutoDhand) {
         Events.ENTITY_STATUS
            .register(
               var1x -> {
                  MinecraftClient var2 = MinecraftClient.getInstance();
                  if (var1x
                     && this.enabled()
                     && this.field_6 != null
                     && this.field_6 == var2.player
                     && this.field_7 == var2.world
                     && (this.field_25 || this.field_6.age - this.field_9 <= 3 || this.field_5 == InventoryTotemV1TotemGuardEnum.AutoTotem)) {
                     this.field_22 = this.field_6.age;
                     this.field_19 = -1;
                     this.field_17 = 0;
                     this.field_26 = null;
                     if (this.field_5 == InventoryTotemV1TotemGuardEnum.AutoDhand) {
                        this.field_15 = this.field_6.getInventory().getSelectedSlot();
                     } else if (this.field_5 == InventoryTotemV1TotemGuardEnum.AutoTotem) {
                        this.field_12 = this.field_6.age + 1;
                     }
                  }
               }
            );
      }
   }

   @Override
   public List<Setting<?>> settings() {
      return switch (this.field_5) {
         case InventoryTotemV1 -> List.of(
            this.hotbarSlot,
            this.autoOpen,
            this.refillOnPop,
            this.protectRefill,
            this.delayTicks,
            this.stayOpen,
            this.selectAfterRefill,
            this.swapOccupiedSlot,
            this.emptyOffhandOnly,
            this.waitForShield,
            this.lowHealthOnly,
            this.health
         );
         case TotemGuard -> List.of(this.emptyOffhandOnly, this.useHotbarSource, this.delayTicks, this.lowHealthOnly, this.health);
         case HoverTotem -> List.of(this.holdShift, this.emptyOffhandOnly, this.delayTicks);
         case AutoTotem -> List.of(
            this.hotbarSlot,
            this.arrowTap,
            this.autoOpen,
            this.refillHotbar,
            this.swapOccupiedSlot,
            this.selectAfterRefill,
            this.arrowKeepTwo,
            this.useHotbarSource,
            this.emptyOffhandOnly,
            this.delayTicks,
            this.stayOpen,
            this.refillHighlight,
            this.lowHealthOnly,
            this.health
         );
         case AutoDhand -> List.of(this.delayTicks, this.swapOccupiedSlot);
      };
   }

   public boolean visible(Setting<?> var1) {
      if (var1 == this.health) {
         return this.lowHealthOnly.get();
      } else if (this.field_5 == InventoryTotemV1TotemGuardEnum.InventoryTotemV1) {
         return var1 != this.stayOpen && var1 != this.selectAfterRefill || this.autoOpen.get();
      } else if (var1 == this.stayOpen || var1 == this.refillHighlight) {
         return this.autoOpen.get();
      } else {
         return var1 != this.swapOccupiedSlot && var1 != this.selectAfterRefill && var1 != this.refillOnPop ? true : !this.fn_1() || this.refillHotbar.get();
      }
   }

   @Override
   protected void onEnable() {
      if (this.fn_2()) {
         if (field_4 != null && field_4 != this && field_4.enabled()) {
            field_4.setEnabled(false);
         }

         field_4 = this;
      }

      this.field_6 = null;
   }

   @Override
   protected void onDisable() {
      if (field_4 == this) {
         this.fn_12(MinecraftClient.getInstance(), false);
         field_3 = null;
         field_4 = null;
      }

      this.field_6 = null;
      this.field_7 = null;
      this.field_26 = null;
      this.field_19 = -1;
      this.field_22 = -100;
   }

   static boolean fn_3(int var0) {
      return field_4 != null && field_4.fn_1() && field_4.refillHotbar.get() && field_4.hotbarSlot.get().intValue() == var0 + 1;
   }

   static boolean fn_4(Screen var0) {
      return field_2 != null && var0 == field_2;
   }

   static boolean fn_5(Screen var0) {
      return fn_4(var0) || field_3 != null && field_3 == var0 && field_4 != null;
   }

   static boolean fn_6() {
      return field_2 != null || field_4 != null && (field_4.field_19 >= 0 || field_4.field_26 != null);
   }

   public static boolean fn_7(int var0) {
      ModulesHelper_34 var1 = field_4;
      return var1 != null
         && var1.field_5 == InventoryTotemV1TotemGuardEnum.AutoTotem
         && field_2 != null
         && var1.refillHighlight.get()
         && var1.field_26 != null
         && var1.field_26.screen() == field_2
         && var0 == ModulesHelper_29.fn_3(var1.field_26.move().from());
   }

   public static void fn_8() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      if (var0.currentScreen instanceof InventoryScreen var1 && var0.player != null) {
         if (field_4 != null) {
            field_3 = var1;
            field_2 = null;
            field_4.field_26 = null;
            field_4.field_19 = -1;
            field_4.field_22 = -100;
            field_4.field_8 = -1;
            if (field_4.field_5 == InventoryTotemV1TotemGuardEnum.InventoryTotemV1 && !field_4.protectRefill.get()) {
               field_3 = null;
            }

            field_4.field_12 = var0.player.age + 5;
            field_4.field_23 = field_4.field_24 = false;
         }

         ModulesHelper_34 var3 = field_1.get(InventoryTotemV1TotemGuardEnum.HoverTotem);
         if (var3 != null) {
            var3.field_26 = null;
            var3.field_12 = var0.player.age + 5;
         }
      }
   }

   boolean fn_9(int var1) {
      return this.field_6.getInventory().getStack(var1).isOf(Items.TOTEM_OF_UNDYING);
   }

   boolean fn_10() {
      return this.field_6.currentScreenHandler == this.field_6.playerScreenHandler && this.field_6.playerScreenHandler.getCursorStack().isEmpty();
   }

   long fn_11() {
      long var1 = this.fn_9(40) ? 1099511627776L : 0L;

      for (int var3 = 0; var3 < 36; var3++) {
         if (this.fn_9(var3)) {
            var1 |= 1L << var3;
         }
      }

      return var1;
   }

   void fn_12(MinecraftClient var1, boolean var2) {
      this.field_26 = null;
      if (field_4 == this && field_2 != null) {
         boolean var3 = fn_4(var1.currentScreen);
         field_2 = null;
         if (var3 && this.field_6 != null && this.field_6 == var1.player && this.field_7 == var1.world && var1.interactionManager != null && this.fn_10()) {
            this.field_6.closeHandledScreen();
            if (var2
               && this.selectAfterRefill.get()
               && this.refillHotbar.get()
               && (this.field_23 || this.field_5 == InventoryTotemV1TotemGuardEnum.AutoTotem && this.field_24)
               && this.fn_9(40)
               && this.fn_9(this.field_16)
               && this.field_6.getInventory().getSelectedSlot() == this.field_15) {
               ModulesHelper_32.fn_17(var1, this.field_16);
            }
         }

         this.field_23 = this.field_24 = false;
      }
   }

   void fn_13(MinecraftClient var1) {
      this.field_19 = -1;
      this.fn_12(var1, false);
      this.field_26 = null;
      this.field_17++;
      this.field_12 = this.field_6.age + (this.field_17 < 3 ? 8 * this.field_17 : 80);
      if (this.field_17 >= 3) {
         this.field_6.sendMessage(Text.literal(GuiManager.fn_3("Totem · slots not synced, paused", "Vật tổ · ô chưa đồng bộ, tạm dừng")), true);
         this.field_17 = 0;
      }
   }

   int fn_14(MinecraftClient var1) {
      if (var1.currentScreen instanceof InventoryScreen var2 && !fn_4(var2) && (!this.holdShift.get() || MinecraftClient.getInstance().isShiftPressed())) {
         Slot var4 = ((HandledScreenMixin)var2).getFocusedSlot();
         return var4 != null
               && var4.inventory == this.field_6.getInventory()
               && var4.getIndex() >= 0
               && var4.getIndex() < 36
               && var4.canTakeItems(this.field_6)
               && var4.getStack().isOf(Items.TOTEM_OF_UNDYING)
            ? var4.getIndex()
            : -1;
      } else {
         return -1;
      }
   }

   void fn_15(MinecraftClient var1, FromToRecord var2) {
      PlayerInventory var3 = this.field_6.getInventory();
      int var4 = this.field_6.age;
      ItemStack var5 = var3.getStack(var2.from());
      ItemStack var6 = var3.getStack(var2.to());
      if (this.field_26 == null
         || !this.field_26.move().equals(var2)
         || this.field_26.screen() != var1.currentScreen
         || this.field_26.selected() != var3.getSelectedSlot()
         || !ItemStack.areEqual(var5, this.field_26.source())
         || !ItemStack.areEqual(var6, this.field_26.target())) {
         this.field_26 = new MoveSelectedScreenRecord(var2, var3.getSelectedSlot(), var1.currentScreen, var5.copy(), var6.copy());
         this.field_21 = var4 + this.delayTicks.get().intValue();
         this.field_11 = System.nanoTime();
      }

      if (var4 >= this.field_21
         && var4 != this.field_18
         && !RangeGroup.fn_17(var1)
         && (
            this.field_5 != InventoryTotemV1TotemGuardEnum.InventoryTotemV1
               || System.nanoTime() - this.field_11 >= this.delayTicks.get().intValue() * 50000000L
         )) {
         PlayerScreenHandler var7 = this.field_6.playerScreenHandler;
         Slot var8 = var7.getSlot(ModulesHelper_29.fn_3(var2.from()));
         Slot var9 = var7.getSlot(ModulesHelper_29.fn_3(var2.to()));
         if (this.fn_10()
            && this.fn_9(var2.from())
            && !this.fn_9(var2.to())
            && var8.inventory == var3
            && var9.inventory == var3
            && var8.canTakeItems(this.field_6)
            && var9.canTakeItems(this.field_6)
            && var9.canInsert(var5)
            && (var6.isEmpty() || var8.canInsert(var6))
            && ItemStack.areEqual(var8.getStack(), var5)
            && ItemStack.areEqual(var9.getStack(), var6)) {
            this.field_20 = var7.getRevision();
            this.field_18 = var4;
            this.field_19 = var2.to();
            this.field_26 = null;
            var1.interactionManager.clickSlot(var7.syncId, var8.id, var2.to(), SlotActionType.SWAP, this.field_6);
            RangeGroup.fn_18(var1);
            if (!this.fn_9(this.field_19)) {
               this.fn_13(var1);
            } else {
               if (this.field_19 == 40) {
                  this.field_25 = true;
                  this.field_24 = true;
                  this.field_9 = var4;
               } else {
                  this.field_23 = true;
               }

               if (this.field_5 == InventoryTotemV1TotemGuardEnum.InventoryTotemV1) {
                  this.field_19 = -1;
               }

               this.field_13 = var4 + Math.max(this.field_5 == InventoryTotemV1TotemGuardEnum.InventoryTotemV1 ? 0 : 1, this.stayOpen.get().intValue());
            }
         } else {
            this.fn_13(var1);
         }
      }
   }

   @Override
   public void tick(MinecraftClient var1) {
      if (this.field_6 != var1.player || this.field_7 != var1.world) {
         this.fn_12(var1, false);
         this.field_6 = var1.player;
         this.field_7 = var1.world;
         this.field_18 = this.field_22 = this.field_9 = -100;
         this.field_8 = this.field_10 = -1;
         this.field_13 = 0;
         this.field_23 = this.field_24 = false;
         this.field_26 = null;
         this.field_17 = this.field_12 = 0;
         this.field_19 = -1;
         if (field_4 == this) {
            field_3 = null;
         }

         this.field_25 = this.field_6 != null && this.fn_9(40);
      }

      if (this.field_6 != null
         && this.field_7 != null
         && var1.interactionManager != null
         && !this.field_6.isSpectator()
         && !this.field_6.isCreative()
         && this.field_6.isAlive()) {
         int var2 = this.field_6.age;
         PlayerInventory var3 = this.field_6.getInventory();
         boolean var4 = this.fn_9(40);
         if (this.field_5 == InventoryTotemV1TotemGuardEnum.AutoDhand && var2 - this.field_22 > 16) {
            this.field_26 = null;
         }

         this.field_25 = var4;
         if (var4) {
            this.field_9 = var2;
         }

         if (field_4 == this) {
            if (field_3 != null && field_3 != var1.currentScreen) {
               field_3 = null;
               this.field_12 = Math.max(this.field_12, var2 + 3);
            }

            if (field_2 != null
               && (
                  !fn_4(var1.currentScreen)
                     || !this.fn_10()
                     || var3.getSelectedSlot() != this.field_15
                     || !this.autoOpen.get()
                     || this.field_16 != this.hotbarSlot.get().intValue() - 1
               )) {
               field_2 = null;
               this.field_26 = null;
               this.field_19 = -1;
               this.field_12 = var2 + 5;
               if (var1.currentScreen instanceof InventoryScreen var14) {
                  field_3 = var14;
               }

               return;
            }
         }

         if (this.field_5 == InventoryTotemV1TotemGuardEnum.InventoryTotemV1) {
            this.fn_16(var1, var2, var4);
         } else if (!this.fn_10()
            || var1.isPaused()
            || var1.getOverlay() != null
            || this.field_6.isUsingItem()
            || var1.interactionManager.isBreakingBlock()
            || AutoBuildModule.fn_4()
            || AutoBaseMineModule.fn_4()
            || ModulesHelper_15.fn_2()
            || ActivateKeyGroup.fn_1()
            || ModulesHelper_18.fn_2()) {
            this.fn_12(var1, false);
         } else if (var2 >= this.field_12) {
            if (this.field_5 == InventoryTotemV1TotemGuardEnum.AutoDhand) {
               if (field_4 == null || !field_4.fn_1()) {
                  if (var2 - this.field_22 <= 16
                     && !(var2 - this.field_22 < this.delayTicks.get())
                     && var1.currentScreen == null
                     && !RangeGroup.fn_17(var1)
                     && var3.getSelectedSlot() == this.field_15) {
                     int var13 = ModulesHelper_29.fn_1(this.fn_11(), 0, 9);
                     if (var13 >= 0) {
                        this.field_22 = -100;
                        if (!this.fn_9(var3.getSelectedSlot())) {
                           ModulesHelper_32.fn_17(var1, var13);
                           RangeGroup.fn_18(var1);
                        }
                     } else if (field_4 == null && (var3.getStack(this.field_15).isEmpty() || this.swapOccupiedSlot.get())) {
                        int var16 = ModulesHelper_29.fn_1(this.fn_11(), 9, 36);
                        if (var16 >= 0) {
                           this.fn_15(var1, new FromToRecord(var16, this.field_15));
                           if (this.fn_9(this.field_15)) {
                              this.field_22 = -100;
                              this.field_19 = -1;
                           }
                        }
                     }
                  }
               }
            } else {
               if (this.field_19 >= 0) {
                  if (!this.fn_9(this.field_19)) {
                     if (var2 - this.field_22 >= 9) {
                        this.fn_13(var1);
                        return;
                     }

                     this.field_19 = -1;
                     this.field_26 = null;
                  } else {
                     if (var2 == this.field_18 || var2 - this.field_18 < 2 && this.field_20 == this.field_6.playerScreenHandler.getRevision()) {
                        return;
                     }

                     this.field_19 = -1;
                     this.field_17 = 0;
                  }
               }

               boolean var5 = !var4 && (!this.emptyOffhandOnly.get() || var3.getStack(40).isEmpty());
               if (this.field_5 == InventoryTotemV1TotemGuardEnum.HoverTotem) {
                  int var15 = this.fn_14(var1);
                  if (var15 >= 0 && var5 && !fn_6() && field_3 != var1.currentScreen) {
                     this.fn_15(var1, new FromToRecord(var15, 40));
                  } else {
                     this.field_26 = null;
                  }
               } else if (field_4 == this) {
                  if (var1.currentScreen != null
                     && !fn_4(var1.currentScreen)
                     && (!(var1.currentScreen instanceof InventoryScreen) || field_3 == var1.currentScreen || !this.fn_1() || this.autoOpen.get())) {
                     this.field_26 = null;
                  } else if (this.lowHealthOnly.get() && this.field_6.getHealth() + this.field_6.getAbsorptionAmount() > this.health.get()) {
                     this.fn_12(var1, false);
                  } else if (field_2 != null && var2 - this.field_14 > 3 * this.delayTicks.get().intValue() + this.stayOpen.get().intValue() + 44) {
                     this.fn_13(var1);
                  } else {
                     int var6 = this.fn_1() ? this.hotbarSlot.get().intValue() - 1 : -1;
                     boolean var7 = this.field_5 == InventoryTotemV1TotemGuardEnum.AutoTotem;
                     boolean var8 = var7 && this.refillHotbar.get() && (this.swapOccupiedSlot.get() || var3.getStack(var6).isEmpty());
                     long var9 = this.fn_11();
                     FromToRecord var11 = ModulesHelper_29.fn_2(var9, var5, var6, var8, this.useHotbarSource.get(), var7, var7 && this.arrowKeepTwo.get());
                     if (var11 == null) {
                        this.field_26 = null;
                        if (var2 >= this.field_13) {
                           this.fn_12(var1, true);
                        }
                     } else {
                        if (this.fn_1() && field_2 == null && var1.currentScreen == null && this.autoOpen.get()) {
                           if (RangeGroup.fn_17(var1)) {
                              return;
                           }

                           if (var2 >= this.field_10 && this.arrowTap.get() && var5 && this.useHotbarSource.get() && !this.fn_9(var3.getSelectedSlot())) {
                              int var12 = ModulesHelper_29.fn_1(var9, 0, 9);
                              if (var12 >= 0) {
                                 ModulesHelper_32.fn_17(var1, var12);
                                 RangeGroup.fn_18(var1);
                                 this.field_12 = var2 + 1;
                                 this.field_10 = var2 + 12;
                                 return;
                              }
                           }

                           this.field_15 = var3.getSelectedSlot();
                           this.field_16 = var6;
                           this.field_23 = this.field_24 = false;
                           this.field_14 = var2;
                           this.field_13 = var2 + 1;
                           field_2 = new InventoryScreen(this.field_6);
                           var1.setScreen(field_2);
                           this.field_26 = null;
                           if (!fn_4(var1.currentScreen) || !this.fn_10()) {
                              field_2 = null;
                              this.field_12 = var2 + 8;
                              return;
                           }
                        }

                        this.fn_15(var1, var11);
                        if (var7
                           && !this.autoOpen.get()
                           && var1.currentScreen == null
                           && this.field_19 == var6
                           && this.selectAfterRefill.get()
                           && this.fn_9(40)
                           && this.fn_9(var6)) {
                           ModulesHelper_32.fn_17(var1, var6);
                        }
                     }
                  }
               }
            }
         }
      } else {
         this.fn_12(var1, false);
         this.field_19 = -1;
      }
   }

   void fn_16(MinecraftClient var1, int var2, boolean var3) {
      if (field_4 == this) {
         PlayerInventory var4 = this.field_6.getInventory();
         boolean var5 = fn_4(var1.currentScreen);
         if (var2 - this.field_22 <= 8 && !var3 && this.refillOnPop.get() && this.autoOpen.get()) {
            this.field_8 = var2 + Math.max(20, this.delayTicks.get().intValue() + 8);
            this.field_22 = -100;
         }

         if (!this.refillOnPop.get() || !this.autoOpen.get() || !var5 && var1.currentScreen != null || this.field_6.isUsingItem()) {
            this.field_8 = -1;
         }

         if (this.fn_10()
            && !var1.isPaused()
            && var1.getOverlay() == null
            && var2 >= this.field_12
            && (var1.currentScreen == null || var1.currentScreen instanceof InventoryScreen && field_3 != var1.currentScreen)
            && (!this.lowHealthOnly.get() || !(this.field_6.getHealth() + this.field_6.getAbsorptionAmount() > this.health.get()))
            && (!this.field_6.isUsingItem() || !this.waitForShield.get() && this.field_6.isBlocking())
            && !ActivateKeyGroup.fn_1()
            && !ModulesHelper_18.fn_2()
            && !AutoBuildModule.fn_4()
            && !AutoBaseMineModule.fn_4()
            && !ModulesHelper_15.fn_2()) {
            int var6 = this.hotbarSlot.get().intValue() - 1;
            boolean var7 = !var3 && (!this.emptyOffhandOnly.get() || var4.getStack(40).isEmpty());
            int var8 = ModulesHelper_29.fn_1(this.fn_11(), 9, 36);
            if (var7 && this.fn_9(var6)) {
               this.fn_15(var1, new FromToRecord(var6, 40));
               if (var2 <= this.field_8 && this.fn_9(40) && this.selectAfterRefill.get() && var8 >= 0 && !var5) {
                  ModulesHelper_32.fn_17(var1, var6);
               }
            } else {
               boolean var9 = var3 && !this.fn_9(var6) && (this.swapOccupiedSlot.get() || var4.getStack(var6).isEmpty());
               if (var1.currentScreen == null) {
                  if (!this.autoOpen.get()
                     || !var7 && (!var9 || var2 > this.field_8)
                     || this.fn_9(var6)
                     || var8 < 0
                     || var1.interactionManager.isBreakingBlock()
                     || RangeGroup.fn_17(var1)) {
                     if (var8 < 0 || this.fn_9(var6)) {
                        this.field_8 = -1;
                     }

                     this.field_26 = null;
                     return;
                  }

                  this.field_8 = -1;
                  this.field_16 = var6;
                  this.field_15 = var4.getSelectedSlot();
                  this.field_23 = this.field_24 = false;
                  this.field_13 = var2 + 1;
                  field_2 = new InventoryScreen(this.field_6);
                  var1.setScreen(field_2);
                  if (!fn_4(var1.currentScreen) || !this.fn_10()) {
                     field_2 = null;
                     this.field_12 = var2 + 12;
                     return;
                  }
               }

               if (var8 >= 0 && (var7 || var9)) {
                  this.fn_15(var1, new FromToRecord(var8, var7 ? 40 : var6));
                  if (var7 && this.fn_9(40) && !this.fn_9(var6) && (this.swapOccupiedSlot.get() || var4.getStack(var6).isEmpty())) {
                     int var10 = ModulesHelper_29.fn_1(this.fn_11(), 9, 36);
                     if (var10 >= 0) {
                        this.fn_15(var1, new FromToRecord(var10, var6));
                     }
                  }
               } else {
                  this.field_26 = null;
               }

               if (field_2 != null && this.field_26 == null && var2 >= this.field_13) {
                  this.fn_12(var1, true);
               }
            }
         } else {
            this.fn_12(var1, false);
         }
      }
   }
}
