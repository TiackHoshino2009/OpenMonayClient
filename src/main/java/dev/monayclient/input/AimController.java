package dev.monayclient.input;

import dev.monayclient.mixin.ClientPlayerInteractionManagerAccessor;
import java.util.ArrayList;
import java.util.function.Predicate;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;

public class AimController {
   public static void fn_1(int var0) {
      if (MinecraftClient.getInstance().player != null && MinecraftClient.getInstance().interactionManager != null && var0 >= 0 && var0 <= 8) {
         MinecraftClient.getInstance().player.getInventory().setSelectedSlot(var0);
         ((ClientPlayerInteractionManagerAccessor)MinecraftClient.getInstance().interactionManager).syncSlot();
      }
   }

   public static boolean fn_2(Predicate<ItemStack> var0) {
      if (MinecraftClient.getInstance().player == null) {
         return false;
      }

      PlayerInventory var1 = MinecraftClient.getInstance().player.getInventory();

      for (int var2 = 0; var2 < 9; var2++) {
         ItemStack var3 = var1.getStack(var2);
         if (var0.test(var3)) {
            var1.setSelectedSlot(var2);
            return true;
         }
      }

      return false;
   }

   public static boolean fn_3(Predicate<Item> var0) {
      if (MinecraftClient.getInstance().player == null) {
         return false;
      }

      PlayerInventory var1 = MinecraftClient.getInstance().player.getInventory();

      for (int var2 = 0; var2 < 9; var2++) {
         ItemStack var3 = var1.getStack(var2);
         if (var0.test(var3.getItem())) {
            var1.setSelectedSlot(var2);
            return true;
         }
      }

      return false;
   }

   public static boolean fn_4(Item var0) {
      return fn_3(var1 -> fn_8(var0, var1));
   }

   public static int fn_5(Item var0) {
      if (MinecraftClient.getInstance().player == null) {
         return 0;
      }

      ScreenHandler var1 = MinecraftClient.getInstance().player.currentScreenHandler;
      if (var1 instanceof GenericContainerScreenHandler var2) {
         int var3 = 0;
         int var4 = var2.getRows() * 9;

         for (int var5 = 0; var5 < var4; var5++) {
            if (var1.getSlot(var5).getStack().getItem().equals(var0)) {
               var3++;
            }
         }

         return var3;
      } else {
         return 0;
      }
   }

   public static ArrayList<Integer> fn_6(Item var0, boolean var1) {
      ArrayList<Integer> var2 = new ArrayList<>();
      if (MinecraftClient.getInstance().player == null) {
         return var2;
      }

      for (int var3 = var1 ? 0 : 9; var3 < 36; var3++) {
         if (MinecraftClient.getInstance().player.getInventory().getStack(var3).getItem() == var0) {
            var2.add(var3);
         }
      }

      return var2;
   }

   public static void fn_7(Item var0, InventoryScreen var1, int var2) {
      if (MinecraftClient.getInstance().player != null
         && MinecraftClient.getInstance().interactionManager != null
         && var1 != null
         && MinecraftClient.getInstance().currentScreen == var1) {
         ArrayList<Integer> var3 = fn_6(var0, true);
         if (!var3.isEmpty() && var3.size() > var2) {
            ClientPlayerInteractionManager var4 = MinecraftClient.getInstance().interactionManager;
            int var5 = ((PlayerScreenHandler)var1.getScreenHandler()).syncId;
            int var6 = var3.get(0) < 9 ? (Integer)var3.get(0) + 36 : (Integer)var3.get(0);
            var4.clickSlot(var5, var6, 1, SlotActionType.THROW, MinecraftClient.getInstance().player);
         }
      }
   }

   private static boolean fn_8(Item var0, Item var1) {
      return var1 == var0;
   }
}
