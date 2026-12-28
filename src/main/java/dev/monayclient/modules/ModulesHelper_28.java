package dev.monayclient.modules;

import dev.monayclient.gui.GuiManager;
import dev.monayclient.setting.Settings;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

final class ModulesHelper_28 {
   final WatermarkGroup field_1;
   ClientPlayerEntity field_2;
   Screen field_3;
   int field_4;
   int field_5;
   int field_6;
   int field_7;
   int field_8;
   boolean field_9;
   String field_10;
   Item field_11;
   ItemStack field_12;
   int field_13 = -1;
   long field_14;

   ModulesHelper_28(WatermarkGroup var1) {
      this.field_1 = var1;
      if (this.field_1.field_1 != DqrHUDNoBounceEnum.LootYeeter) {
         this.field_1.add(Settings.string("MarketServer", ""));
      }

      switch (this.field_1.field_1) {
         case LootYeeter:
            this.field_1.add(WatermarkGroup.fn_3("KeepTotems", 0, 36, 5), WatermarkGroup.fn_3("KeepPearls", 0, 256, 16), Settings.bool("TotemFirst", true));
            break;
         case SilentHomeSetter:
            this.field_1.add(Settings.string("HomeSlot", "base"));
            break;
         case AutoBoneOrder:
            this.field_1.add(Settings.string("OrderName", "bones"), Settings.bool("DepositBones", false));
            break;
         case AutoShulker:
            this.field_1
               .add(
                  Settings.enumValue("ShulkerMode", BuyBoxBuyShellEnum.BuyBox), Settings.string("Seller", ""), WatermarkGroup.fn_3("AskPrice", 0, 10000000, 0)
               );
            break;
         case SpawnerDropper:
            this.field_1.add(Settings.string("TradeItem", "bone"), Settings.bool("BoneOnly", true));
            break;
         case CrateBuyer:
            this.field_1.add(Settings.string("TradeItem", "diamond"));
            break;
         case AuctionSniper:
            this.field_1.add(Settings.string("TradeItem", "totem_of_undying"), Settings.string("Seller", ""));
            break;
         case ShopBuyer:
            this.field_1.add(Settings.string("TradeItem", "obsidian"));
            break;
         case AutoSell:
         case AhSell:
            this.field_1.add(Settings.string("TradeItem", "bone"));
      }

      switch (this.field_1.field_1) {
         case AutoShulker:
         case CrateBuyer:
         case AuctionSniper:
         case ShopBuyer:
            this.field_1.add(WatermarkGroup.fn_3("ListingLimit", 0, 10000000, 0), Settings.bool("BuyOne", false));
         case SpawnerDropper:
         case AutoSell:
         default:
            break;
         case AhSell:
            this.field_1.add(WatermarkGroup.fn_3("AskPrice", 0, 10000000, 0));
      }

      if (this.field_1.field_1 == DqrHUDNoBounceEnum.AutoSell
         || this.field_1.field_1 == DqrHUDNoBounceEnum.SpawnerDropper
         || this.field_1.field_1 == DqrHUDNoBounceEnum.AutoBoneOrder
         || this.field_1.field_1 == DqrHUDNoBounceEnum.LootYeeter) {
         this.field_1.add(WatermarkGroup.fn_3("StackLimit", 1, 36, 1));
      }

      this.field_1.add(WatermarkGroup.fn_3("ActionDelay", 3, 40, 6));
   }

   void reset() {
      this.field_2 = null;
      this.field_3 = null;
      this.field_6 = this.field_7 = this.field_4 = this.field_5 = 0;
      this.field_10 = null;
      this.field_11 = null;
      this.field_9 = false;
      this.field_12 = null;
      this.field_13 = -1;
      this.field_14 = 0L;
      this.field_8 = -1;
   }

   void fn_1(MinecraftClient var1, String var2) {
      this.field_1.note(var1, var2);
      this.field_1.setEnabled(false);
   }

   void fn_2(MinecraftClient var1) {
      this.fn_1(var1, GuiManager.fn_3("Check the open screen manually", "Kiểm tra cửa sổ đang mở"));
   }

   static boolean fn_3(String var0) {
      return var0.matches("[A-Za-z0-9_]{1,16}");
   }

   static boolean fn_4(String var0, String var1) {
      return var0 != null && !var0.isBlank() && var0.strip().equalsIgnoreCase(var1);
   }

   static boolean fn_5(String var0) {
      return var0.matches("(minecraft:)?[a-z0-9_]{1,70}");
   }

   static Item fn_6(String var0) {
      if (!fn_5(var0)) {
         return null;
      } else {
         Identifier var1 = Identifier.tryParse(var0);
         if (var1 != null && Registries.ITEM.containsId(var1)) {
            Item var2 = (Item)Registries.ITEM.get(var1);
            return var2 == Items.AIR ? null : var2;
         } else {
            return null;
         }
      }
   }

   boolean fn_7() {
      return this.field_1.field_1 == DqrHUDNoBounceEnum.AutoShulker && this.field_1.str("ShulkerMode").startsWith("Sell");
   }

   void fn_8(MinecraftClient var1, String var2) {
      var1.getNetworkHandler().sendChatCommand(var2);
      this.field_9 = true;
      this.field_4 = this.field_2.age + this.field_1.i("ActionDelay");
   }

   boolean fn_9(MinecraftClient var1) {
      ServerInfo var2 = var1.getCurrentServerEntry();
      return var2 != null && fn_4(this.field_1.str("MarketServer"), var2.address) && var1.getNetworkHandler() != null;
   }

   void fn_10(MinecraftClient var1) {
      if (!this.fn_9(var1)) {
         this.fn_1(var1, GuiManager.fn_3("Set the exact server in settings", "Nhập đúng địa chỉ máy chủ trong cài đặt"));
      } else {
         this.field_10 = var1.getCurrentServerEntry().address;
         if (this.field_1.field_1 == DqrHUDNoBounceEnum.SilentHomeSetter) {
            String var5 = this.field_1.str("HomeSlot");
            if (fn_3(var5) && var1.currentScreen == null) {
               this.fn_8(var1, "sethome " + var5);
               this.fn_1(var1, "/sethome " + var5);
            } else {
               this.fn_2(var1);
            }
         } else {
            if (this.field_1.field_1 == DqrHUDNoBounceEnum.AutoShulker) {
               this.field_11 = this.field_1.str("ShulkerMode").endsWith("Shell") ? Items.SHULKER_SHELL : Items.SHULKER_BOX;
            } else if (this.field_1.field_1 != DqrHUDNoBounceEnum.AutoBoneOrder
               && (this.field_1.field_1 != DqrHUDNoBounceEnum.SpawnerDropper || !this.field_1.yes("BoneOnly"))) {
               this.field_11 = fn_6(this.field_1.str("TradeItem"));
            } else {
               this.field_11 = Items.BONE;
            }

            if (this.field_11 == null) {
               this.fn_1(var1, GuiManager.fn_3("Invalid item ID", "ID vật phẩm không hợp lệ"));
            } else if (this.field_1.field_1 == DqrHUDNoBounceEnum.AhSell || this.fn_7()) {
               int var4 = this.field_1.i("AskPrice");
               ItemStack var3 = this.field_2.getMainHandStack();
               if (var4 >= 1 && var3.isOf(this.field_11) && !var3.contains(DataComponentTypes.CUSTOM_NAME) && var1.currentScreen == null) {
                  if (var3.contains(DataComponentTypes.CONTAINER)
                     && ((ContainerComponent)var3.get(DataComponentTypes.CONTAINER)).stream().anyMatch(var0 -> !var0.isEmpty())) {
                     this.fn_1(var1, GuiManager.fn_3("Box is not empty", "Hộp còn đồ"));
                  } else {
                     this.fn_8(var1, "ah sell " + var4);
                     this.fn_1(var1, GuiManager.fn_3("Listing sent", "Đã gửi lệnh bán"));
                  }
               } else {
                  this.fn_1(var1, GuiManager.fn_3("Check item and asking price", "Kiểm tra món đang cầm và giá bán"));
               }
            } else if (var1.currentScreen != null) {
               this.field_9 = true;
            } else {
               switch (this.field_1.field_1) {
                  case AutoBoneOrder:
                     String var2 = this.field_1.str("OrderName");
                     if (!fn_3(var2)) {
                        this.fn_2(var1);
                        return;
                     }

                     this.fn_8(var1, "order " + var2);
                     break;
                  case AutoShulker:
                  case AuctionSniper:
                     this.fn_8(var1, "ah " + Registries.ITEM.getId(this.field_11).getPath());
                     break;
                  case SpawnerDropper:
                  case CrateBuyer:
                     this.field_9 = true;
                     break;
                  case ShopBuyer:
                     this.fn_8(var1, "shop");
                     break;
                  case AutoSell:
                     this.fn_8(var1, "sell");
                     break;
                  default:
                     this.fn_2(var1);
               }
            }
         }
      }
   }

   static boolean fn_11(int var0, int var1, int var2) {
      return var1 > 0 && var0 >= var1 && var2 >= 0 && var0 - var1 >= var2;
   }

   void fn_12(MinecraftClient var1) {
      if (var1.currentScreen instanceof InventoryScreen var2
         && WatermarkGroup.fn_12(var1)
         && !ModulesHelper_34.fn_5(var2)
         && this.field_2.currentScreenHandler == this.field_2.playerScreenHandler
         && this.field_2.playerScreenHandler.getCursorStack().isEmpty()) {
         PlayerInventory var11 = this.field_2.getInventory();

         for (int var4 = 0; var4 < 2; var4++) {
            boolean var5 = var4 == 0 == this.field_1.yes("TotemFirst");
            Item var6 = var5 ? Items.TOTEM_OF_UNDYING : Items.ENDER_PEARL;
            int var7 = this.field_1.i(var5 ? "KeepTotems" : "KeepPearls");
            int var8 = var11.count(var6);

            for (int var9 = 9; var9 < 36; var9++) {
               ItemStack var10 = var11.getStack(var9);
               if (var10.isOf(var6) && !var10.contains(DataComponentTypes.CUSTOM_NAME) && fn_11(var8, var10.getCount(), var7)) {
                  var1.interactionManager.clickSlot(this.field_2.playerScreenHandler.syncId, var9, 1, SlotActionType.THROW, this.field_2);
                  this.fn_13(var1);
                  return;
               }
            }
         }

         this.fn_1(var1, GuiManager.fn_3("Minimum retained", "Đã giữ đủ số lượng"));
      }
   }

   void fn_13(MinecraftClient var1) {
      RangeGroup.fn_18(var1);
      this.field_4 = this.field_2.age + this.field_1.i("ActionDelay");
      if (++this.field_6 >= this.field_1.i("StackLimit")) {
         this.fn_1(var1, GuiManager.fn_3("Limit reached", "Đã đủ số chồng"));
      }
   }

   static boolean fn_14(DqrHUDNoBounceEnum var0, String var1) {
      String var2 = var1.toLowerCase(Locale.ROOT).strip();

      return switch (var0) {
         case AutoBoneOrder -> var2.matches("(orders?|đơn hàng|bone orders|deliver items|giao hàng|order delivery)( [0-9/() ]+)?");
         case AutoShulker, AuctionSniper -> var2.matches("(auction house|auctions|chợ|chợ đấu giá|ah)( [0-9/() ]+)?");
         case SpawnerDropper -> var2.matches("(spawner storage|spawner inventory|kho lồng quái|kho spawner)( [0-9/() ]+)?");
         case CrateBuyer -> var2.matches("(common crate|crate|rương thường|hòm thường)( [0-9/() ]+)?");
         case ShopBuyer -> var2.matches("(shop|pvp|pvp shop|shop - pvp|cửa hàng|cửa hàng pvp)( [0-9/() ]+)?");
         case AutoSell -> var2.matches("(sell|bán|sell items|bán đồ|sell inventory)");
         default -> false;
      };
   }

   void fn_15(MinecraftClient var1, GenericContainerScreenHandler var2) {
      boolean var3 = this.field_1.field_1 == DqrHUDNoBounceEnum.SpawnerDropper;
      if (!var3 || WatermarkGroup.fn_12(var1)) {
         if (var3 || this.field_2.getInventory().count(this.field_11) != this.field_8) {
            for (Slot var5 : var2.slots) {
               if (var3 != (var5.inventory == this.field_2.getInventory())) {
                  ItemStack var6 = var5.getStack();
                  if (var6.isOf(this.field_11)
                     && !var6.contains(DataComponentTypes.CUSTOM_NAME)
                     && !var6.contains(DataComponentTypes.CONTAINER)
                     && var5.canTakeItems(this.field_2)
                     && (!var3 || var5.id < (var2.getRows() - 1) * 9)) {
                     this.field_8 = this.field_2.getInventory().count(this.field_11);
                     var1.interactionManager
                        .clickSlot(var2.syncId, var5.id, var3 ? 1 : 0, var3 ? SlotActionType.THROW : SlotActionType.QUICK_MOVE, this.field_2);
                     this.fn_13(var1);
                     return;
                  }
               }
            }

            this.fn_1(var1, GuiManager.fn_3("No more matching stacks", "Đã hết chồng phù hợp"));
         }
      }
   }

   static boolean fn_16(List<String> var0, String var1) {
      if (var1.isBlank()) {
         return true;
      }

      if (!fn_3(var1)) {
         return false;
      }

      int var2 = 0;

      for (String var4 : var0) {
         String var5 = var4.strip().toLowerCase(Locale.ROOT);
         if (var5.matches("(seller|người bán)\\s*[:=].*")) {
            if (!var5.replaceFirst("^(seller|người bán)\\s*[:=]\\s*", "").equalsIgnoreCase(var1)) {
               return false;
            }

            var2++;
         }
      }

      return var2 == 1;
   }

   void fn_17(MinecraftClient var1, GenericContainerScreenHandler var2) {
      int var3 = -1;
      long var4 = Long.MAX_VALUE;
      String var6 = this.field_1.field_1 != DqrHUDNoBounceEnum.AuctionSniper && this.field_1.field_1 != DqrHUDNoBounceEnum.AutoShulker
         ? ""
         : this.field_1.str("Seller");

      for (int var7 = 0; var7 < Math.max(1, var2.getRows() - 1) * 9; var7++) {
         ItemStack var8 = var2.getSlot(var7).getStack();
         if (var8.isOf(this.field_11) && !var8.contains(DataComponentTypes.CUSTOM_NAME)) {
            LoreComponent var9 = (LoreComponent)var8.get(DataComponentTypes.LORE);
            if (var9 != null) {
               List var10 = var9.lines().stream().map(Text::getString).toList();
               long var11 = ModulesHelper_12.fn_10(var10);
               if (var11 > 0L && var11 < var4 && fn_16(var10, var6)) {
                  var3 = var7;
                  var4 = var11;
               }
            }
         }
      }

      if (var3 < 0) {
         this.field_12 = null;
      } else {
         ItemStack var13 = var2.getSlot(var3).getStack();
         if (this.field_13 != var3 || var4 != this.field_14 || this.field_12 == null || !ItemStack.areEqual(this.field_12, var13)) {
            this.field_13 = var3;
            this.field_14 = var4;
            this.field_12 = var13.copy();
            this.field_4 = this.field_2.age + this.field_1.i("ActionDelay");
            this.field_1.note(var1, GuiManager.fn_3("Slot ", "Ô ") + (var3 + 1) + "  ·  $" + var4);
         } else if (!this.field_1.yes("BuyOne") || this.field_1.i("ListingLimit") < var4) {
            this.fn_1(var1, GuiManager.fn_3("View only · slot ", "Chỉ xem · ô ") + (var3 + 1) + "  ·  $" + var4);
         } else if (this.field_2.getInventory().getEmptySlot() < 0) {
            this.fn_2(var1);
         } else {
            var1.interactionManager.clickSlot(var2.syncId, var3, 0, SlotActionType.PICKUP, this.field_2);
            this.fn_1(var1, GuiManager.fn_3("One listing clicked · check confirmation", "Đã bấm một lô · kiểm tra xác nhận"));
         }
      }
   }

   void tick(MinecraftClient var1) {
      if (var1.player != null
         && var1.world != null
         && var1.player.isAlive()
         && !var1.player.isSpectator()
         && var1.interactionManager != null
         && (this.field_2 == null || this.field_2 == var1.player)) {
         if (var1.getOverlay() == null
            && !var1.isPaused()
            && (var1.currentScreen == null || !var1.currentScreen.getClass().getPackageName().equals(GuiManager.class.getPackageName()))) {
            if (this.field_2 == null) {
               this.field_2 = var1.player;
               this.field_4 = this.field_2.age + this.field_1.i("ActionDelay");
               this.field_5 = this.field_2.age + 400;
            }

            if (this.field_2.age > this.field_5) {
               this.fn_1(var1, GuiManager.fn_3("Timed out", "Đã hết thời gian"));
            } else if (this.field_2.age >= this.field_4
               && !RangeGroup.fn_17(var1)
               && !ModulesHelper_34.fn_6()
               && !AutoBuildModule.fn_4()
               && !AutoBaseMineModule.fn_4()
               && this.field_2.currentScreenHandler.getCursorStack().isEmpty()) {
               if (this.field_1.field_1 == DqrHUDNoBounceEnum.LootYeeter) {
                  this.fn_12(var1);
               } else if (!this.field_9) {
                  this.fn_10(var1);
               } else if (!this.fn_9(var1) || !this.field_10.equalsIgnoreCase(var1.getCurrentServerEntry().address)) {
                  this.fn_2(var1);
               } else if (var1.currentScreen == null) {
                  if (this.field_3 != null) {
                     this.fn_2(var1);
                  }
               } else if (var1.currentScreen instanceof GenericContainerScreen var2 && var2.getScreenHandler() == this.field_2.currentScreenHandler) {
                  GenericContainerScreenHandler var7 = (GenericContainerScreenHandler)var2.getScreenHandler();
                  String var4 = var2.getTitle().getString();
                  if (!fn_14(this.field_1.field_1, var4)) {
                     this.fn_2(var1);
                  } else if (this.field_3 != var2) {
                     if (this.field_3 != null && this.field_7 == 0) {
                        this.fn_2(var1);
                     } else {
                        this.field_12 = null;
                        this.field_3 = var2;
                        this.field_4 = this.field_2.age + this.field_1.i("ActionDelay");
                     }
                  } else if (this.field_1.field_1 == DqrHUDNoBounceEnum.AutoBoneOrder) {
                     boolean var5 = var4.toLowerCase(Locale.ROOT).matches("(deliver items|giao hàng|order delivery).*");
                     if (var5) {
                        if (!this.field_1.yes("DepositBones")) {
                           this.fn_2(var1);
                        } else {
                           this.fn_15(var1, var7);
                        }
                     } else if (this.field_7 == 0) {
                        for (int var6 = 0; var6 < (var7.getRows() - 1) * 9; var6++) {
                           if (var7.getSlot(var6).getStack().isOf(Items.BONE)) {
                              if (!this.field_1.yes("DepositBones")) {
                                 this.fn_1(var1, GuiManager.fn_3("Bone order · slot ", "Đơn xương · ô ") + (var6 + 1));
                                 return;
                              }

                              this.field_7 = 1;
                              var1.interactionManager.clickSlot(var7.syncId, var6, 0, SlotActionType.PICKUP, this.field_2);
                              this.field_4 = this.field_2.age + 8;
                              return;
                           }
                        }
                     }
                  } else if (this.field_1.field_1 != DqrHUDNoBounceEnum.AutoSell && this.field_1.field_1 != DqrHUDNoBounceEnum.SpawnerDropper) {
                     this.fn_17(var1, var7);
                  } else {
                     this.fn_15(var1, var7);
                  }
               } else {
                  this.fn_2(var1);
               }
            }
         }
      } else {
         this.field_1.setEnabled(false);
      }
   }
}
