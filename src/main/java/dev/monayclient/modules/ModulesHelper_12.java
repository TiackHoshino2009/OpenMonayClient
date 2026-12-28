package dev.monayclient.modules;

import dev.monayclient.gui.GuiManager;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.block.BarrelBlock;
import net.minecraft.block.Block;
import net.minecraft.block.ChestBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

final class ModulesHelper_12 {
   static WeakReference<ClientWorld> field_1 = new WeakReference<>(null);
   static BlockPos field_2;
   static boolean field_3;
   AIMOPENEnum field_4;
   Item field_5;
   int field_6;
   int field_7;
   int field_8;
   boolean field_9;
   Screen field_10;
   static int field_11;
   int field_12;
   final Set<Item> field_13 = new HashSet<>();
   String field_14;
   static final Pattern field_15 = Pattern.compile("(?iu)^(?:total price|price|tổng giá|giá)\\s*[:=]\\s*\\$?([0-9]{1,9})(?:\\.00)?\\s*\\$?$");

   static void fn_1(MinecraftClient var0) {
      if (!var0.options.useKey.isPressed() || var0.world != field_1.get() && field_2 != null) {
         field_3 = false;
      }
   }

   static void fn_2() {
      field_2 = null;
      field_1.clear();
      field_3 = false;
   }

   static boolean fn_3(MinecraftClient var0) {
      if (WorkRadiusGroup.field_4.enabled() && var0.player.isSneaking() && var0.player.getMainHandStack().isOf(Items.STICK) && !AutoBuildModule.fn_4()) {
         BlockHitResult var1 = ModulesHelper_32.fn_7(var0);
         if (var1 == null || !fn_4(var0.world, var1.getBlockPos())) {
            return false;
         }

         if (field_3) {
            return true;
         }

         BlockPos var2 = var1.getBlockPos();
         if (var0.world == field_1.get() && var2.equals(field_2)) {
            fn_2();
         } else {
            field_1 = new WeakReference<>(var0.world);
            field_2 = var2.toImmutable();
         }

         field_3 = true;
         var0.player
            .sendMessage(
               Text.literal(
                  field_2 == null ? GuiManager.fn_3("Unlinked chest", "Đã bỏ kho") : GuiManager.fn_3("Chest · ", "Kho rương · ") + field_2.toShortString()
               ),
               true
            );
         return true;
      } else {
         return false;
      }
   }

   static boolean fn_4(ClientWorld var0, BlockPos var1) {
      Block var2 = var0.getBlockState(var1).getBlock();
      return var2 instanceof ChestBlock || var2 instanceof BarrelBlock;
   }

   public static void fn_5() {
      field_11++;
   }

   void reset() {
      this.field_4 = null;
      this.field_5 = null;
      this.field_10 = null;
      this.field_9 = false;
      this.field_13.clear();
      this.field_14 = null;
   }

   boolean active() {
      return this.field_4 != null;
   }

   boolean fn_6(MinecraftClient var1) {
      ServerInfo var2 = var1.getCurrentServerEntry();
      return !this.field_9
         && WorkRadiusGroup.field_5.enabled()
         && var2 != null
         && !WorkRadiusGroup.marketServer.get().isBlank()
         && var2.address.equalsIgnoreCase(WorkRadiusGroup.marketServer.get().strip());
   }

   void fn_7(MinecraftClient var1, AIMOPENEnum var2) {
      this.field_4 = var2;
      this.field_10 = null;
      int var3 = var1.player.age;
      this.field_6 = var3 + 2;
      this.field_7 = var3 + 60;
   }

   boolean fn_8(MinecraftClient var1) {
      if (this.fn_6(var1) && var1.currentScreen == null && var1.getNetworkHandler() != null) {
         this.field_9 = true;
         String var2 = Registries.ITEM.getId(this.field_5).getPath();
         var1.getNetworkHandler().sendChatCommand("ah " + var2);
         this.fn_7(var1, AIMOPENEnum.MARKET);
         return true;
      } else {
         return false;
      }
   }

   boolean request(MinecraftClient var1, Item var2) {
      this.field_12 = field_11;
      this.field_5 = var2;
      if (WorkRadiusGroup.field_4.enabled() && field_1.get() == var1.world && field_2 != null && !this.field_13.contains(var2)) {
         this.field_13.add(var2);
         this.fn_7(var1, AIMOPENEnum.AIM);
         return true;
      } else {
         return this.fn_8(var1);
      }
   }

   String fn_9(String var1) {
      this.field_4 = null;
      this.field_10 = null;
      return var1;
   }

   static long fn_10(List<String> var0) {
      long var1 = -1L;

      for (String var4 : var0) {
         String var5 = var4.strip();
         Matcher var6 = field_15.matcher(var5);
         if (var6.matches()) {
            if (var1 != -1L) {
               return -1L;
            }

            var1 = Long.parseLong(var6.group(1));
         } else if (var5.toLowerCase(Locale.ROOT).matches(".*(price|giá|bid|đấu giá|\\$).*")) {
            return -1L;
         }
      }

      return var1 > 0L ? var1 : -1L;
   }

   String fn_11(MinecraftClient var1, GenericContainerScreenHandler var2) {
      String var3 = GuiManager.fn_3("Check auction manually", "Kiểm tra chợ bằng tay");
      String var4 = this.field_10.getTitle().getString().strip().toLowerCase(Locale.ROOT);
      if (var4.matches("^(auction house|chợ đấu giá|chợ)( [0-9/() ]+)?$") && !(WorkRadiusGroup.listingLimit.get() < 1.0)) {
         ServerInfo var5 = var1.getCurrentServerEntry();
         if (var5 != null && var5.address.equalsIgnoreCase(WorkRadiusGroup.marketServer.get().strip())) {
            int var6 = -1;
            long var7 = Long.MAX_VALUE;

            for (int var9 = 0; var9 < (var2.getRows() - 1) * 9; var9++) {
               ItemStack var10 = var2.getSlot(var9).getStack();
               if (var10.isOf(this.field_5) && !var10.contains(DataComponentTypes.CUSTOM_NAME)) {
                  LoreComponent var11 = (LoreComponent)var10.get(DataComponentTypes.LORE);
                  if (var11 != null) {
                     long var12 = fn_10(var11.lines().stream().<String>map(Text::getString).toList());
                     if (var12 > 0L && var12 <= WorkRadiusGroup.listingLimit.get() && var12 < var7) {
                        var6 = var9;
                        var7 = var12;
                     }
                  }
               }
            }

            if (var6 < 0) {
               return this.fn_9(var3);
            }

            var1.interactionManager.clickSlot(var2.syncId, var6, 0, SlotActionType.PICKUP, var1.player);
            return this.fn_9(GuiManager.fn_3("Check purchase and restart", "Kiểm tra giao dịch rồi bấm Dùng để xây lại"));
         } else {
            return this.fn_9(var3);
         }
      } else {
         return this.fn_9(var3);
      }
   }

   String tick(MinecraftClient var1) {
      ClientPlayerEntity var2 = var1.player;
      int var3 = var2.age;
      String var4 = GuiManager.fn_3("Supply interrupted", "Đã dừng lấy vật liệu");
      if (field_11 != this.field_12 || var3 > this.field_7 || var2.isDead() || !var2.currentScreenHandler.getCursorStack().isEmpty()) {
         return this.fn_9(var4);
      }

      if (this.field_4 == AIMOPENEnum.MARKET && !WorkRadiusGroup.field_5.enabled()) {
         return this.fn_9(var4);
      }

      if (this.field_4 == AIMOPENEnum.MARKET || WorkRadiusGroup.field_4.enabled() && field_1.get() == var1.world && field_2 != null) {
         if (var3 < this.field_6) {
            return null;
         }

         if (this.field_4 == AIMOPENEnum.AIM) {
            if (var1.currentScreen == null && fn_4(var1.world, field_2) && ModulesHelper_32.fn_11(var1, field_2)) {
               Vec3d var10 = Vec3d.ofCenter(field_2);
               BlockHitResult var11 = var1.world.raycast(new RaycastContext(var2.getEyePos(), var10, ShapeType.OUTLINE, FluidHandling.NONE, var2));
               if (var11.getType() != Type.BLOCK || !var11.getBlockPos().equals(field_2)) {
                  return this.fn_9(GuiManager.fn_3("Chest obstructed", "Không nhìn thấy rương"));
               }

               if (!ModulesHelper_13.fn_2(var1, var10, 10.0F)) {
                  return null;
               }

               BlockHitResult var14 = ModulesHelper_32.fn_7(var1);
               if (var14 == null || !var14.getBlockPos().equals(field_2) || !ModulesHelper_32.fn_13(var1, var14, field_2)) {
                  return null;
               }

               if (!var1.interactionManager.interactBlock(var2, Hand.MAIN_HAND, var14).isAccepted()) {
                  return this.fn_9(var4);
               }

               this.fn_7(var1, AIMOPENEnum.OPEN);
               return null;
            } else {
               return this.fn_9(GuiManager.fn_3("Move closer to your marked chest", "Đến gần rương đã chọn"));
            }
         } else if (this.field_4 == AIMOPENEnum.SYNC) {
            if (var1.currentScreen != null) {
               return this.fn_9(var4);
            } else if (var2.getInventory().count(this.field_5) > this.field_8) {
               this.field_4 = null;
               this.field_13.remove(this.field_5);
               return null;
            } else if (this.field_14 != null) {
               boolean var9 = this.fn_8(var1);
               return var9 ? null : this.fn_9(this.field_14);
            } else {
               return null;
            }
         } else if (var1.currentScreen == null) {
            return this.field_10 == null ? null : this.fn_9(var4);
         } else if (!(
            var1.currentScreen instanceof GenericContainerScreen var5
               && var2.currentScreenHandler instanceof GenericContainerScreenHandler var6
               && var5.getScreenHandler() == var6
               && (this.field_10 == null || this.field_10 == var5)
         )) {
            return this.fn_9(var4);
         } else {
            if (this.field_10 == null) {
               this.field_10 = var5;
               this.field_6 = var3 + (this.field_4 == AIMOPENEnum.MARKET ? 9 : WorkRadiusGroup.chestDelay.get().intValue());
               return null;
            }

            if (this.field_4 == AIMOPENEnum.MARKET) {
               return this.fn_11(var1, var6);
            }

            if (fn_4(var1.world, field_2) && ModulesHelper_32.fn_11(var1, field_2)) {
               if (this.field_4 == AIMOPENEnum.OPEN) {
                  this.field_8 = var2.getInventory().count(this.field_5);
                  this.field_14 = null;

                  for (int var13 = 0; var13 < var6.getRows() * 9; var13++) {
                     Slot var8 = var6.getSlot(var13);
                     if (var8.getStack().isOf(this.field_5) && var8.canTakeItems(var2)) {
                        var1.interactionManager.clickSlot(var6.syncId, var13, 0, SlotActionType.QUICK_MOVE, var2);
                        this.field_4 = AIMOPENEnum.TAKE;
                        this.field_6 = var3 + WorkRadiusGroup.chestDelay.get().intValue();
                        return null;
                     }
                  }

                  this.field_14 = GuiManager.fn_3("Missing in selected chest", "Rương đã chọn thiếu vật liệu");
               }

               var2.closeHandledScreen();
               this.fn_7(var1, AIMOPENEnum.SYNC);
               return null;
            } else {
               return this.fn_9(var4);
            }
         }
      } else {
         return this.fn_9(var4);
      }
   }
}
