package dev.monayclient.modules;

import dev.monayclient.gui.GuiManager;
import dev.monayclient.module.Module;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.List;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.FallingBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;

public final class ModulesHelper_15 {
   public static final Setting<Boolean> digTunnel = Settings.bool("DigTunnel", false);
   public static final Setting<Boolean> tunnelPin = Settings.bool("TunnelPin", true);
   public static final Setting<Double> tunnelLength = Settings.number("TunnelLength", 2.0, 64.0, 12.0, 1.0);
   public static final Setting<Double> detourWidth = Settings.number("DetourWidth", 1.0, 6.0, 3.0, 1.0);
   static final ModulesHelper_30 field_1 = new ModulesHelper_30();
   static Module field_2;
   static ClientWorld field_3;
   static BlockPos field_4;
   static BlockPos field_5;
   static BlockPos field_6;
   static BlockPos field_7;
   static Direction field_8;
   static int field_9;
   static int field_10;
   static int field_11;
   static int field_12;
   static boolean field_13;

   public static void fn_1(Module var0) {
      field_2 = var0;
   }

   public static boolean fn_2() {
      return field_3 != null;
   }

   static boolean fn_3() {
      return field_2 != null && field_2.enabled() && digTunnel.get();
   }

   static boolean fn_4() {
      return fn_2();
   }

   static void fn_5(MinecraftClient var0, String var1) {
      if (var0.player != null) {
         var0.player.sendMessage(Text.literal(var1), true);
      }
   }

   public static boolean fn_6(MinecraftClient var0) {
      if (!ActivateKeyGroup.fn_18(var0) || field_2 == null || !field_2.enabled() || !digTunnel.get() || !var0.player.getMainHandStack().isIn(ItemTags.PICKAXES)
         )
       {
         return false;
      } else if (field_13) {
         return true;
      } else {
         field_13 = var0.options.useKey.isPressed();
         if (fn_2()) {
            fn_7(var0, "Đã dừng đào hầm");
            return true;
         } else if (!AutoBaseMineModule.fn_4() && !AutoBuildModule.fn_4() && ModulesHelper_30.fn_1(var0, var0.player.getBlockPos()) && var0.player.isOnGround()
            )
          {
            field_3 = var0.world;
            field_4 = var0.player.getBlockPos().toImmutable();
            field_8 = var0.player.getHorizontalFacing();
            field_5 = field_4.offset(field_8, tunnelLength.get().intValue());
            field_9 = var0.player.getInventory().getSelectedSlot();
            field_12 = 0;
            field_7 = null;
            field_6 = null;
            field_10 = 0;
            fn_5(var0, GuiManager.fn_3("Tunnel started · Use to stop", "Đang đào hầm · Dùng lần nữa để dừng"));
            return true;
         } else {
            return false;
         }
      }
   }

   public static void fn_7(MinecraftClient var0, String var1) {
      if (fn_2() && field_3 == var0.world && field_7 != null && field_10 == 0 && var0.interactionManager != null && var0.player != null) {
         var0.interactionManager.cancelBlockBreaking();
      }

      field_1.stop();
      field_3 = null;
      field_6 = null;
      field_7 = null;
      field_10 = 0;
      if (var1 != null) {
         fn_5(var0, var1);
      }
   }

   static boolean fn_8(MinecraftClient var0, BlockPos var1) {
      if (field_3.isChunkLoaded(var1) && field_3.getWorldBorder().contains(var1) && field_3.isInBuildLimit(var1)) {
         BlockState var2 = field_3.getBlockState(var1);
         if (var2.isAir()) {
            return true;
         }

         if (!var2.hasBlockEntity()
            && !(var2.getHardness(field_3, var1) < 0.0F)
            && !(var2.getBlock() instanceof FallingBlock)
            && var2.isOpaque()
            && var2.getFluidState().isEmpty()
            && (!var2.isToolRequired() || var0.player.getMainHandStack().isSuitableFor(var2))) {
            for (Direction var6 : Direction.values()) {
               BlockPos var7 = var1.offset(var6);
               if (!field_3.isChunkLoaded(var7) || !field_3.getFluidState(var7).isEmpty()) {
                  return false;
               }
            }

            return !(field_3.getBlockState(var1.up()).getBlock() instanceof FallingBlock);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   static boolean fn_9(MinecraftClient var0, BlockPos var1) {
      if (field_3.isChunkLoaded(var1) && field_3.getWorldBorder().contains(var1)) {
         BlockState var2 = field_3.getBlockState(var1.down());
         return var2.isSideSolidFullSquare(field_3, var1.down(), Direction.UP)
            && var2.getFluidState().isEmpty()
            && !var2.isOf(Blocks.MAGMA_BLOCK)
            && !var2.isOf(Blocks.CAMPFIRE)
            && !var2.isOf(Blocks.SOUL_CAMPFIRE)
            && fn_8(var0, var1)
            && fn_8(var0, var1.up());
      } else {
         return false;
      }
   }

   static BlockPos fn_10(MinecraftClient var0, BlockPos var1) {
      int var2 = field_4.getManhattanDistance(field_5);
      int var3 = detourWidth.get().intValue();
      Direction var4 = field_8.rotateYClockwise();
      ArrayDeque var5 = new ArrayDeque();
      HashMap var6 = new HashMap();
      var6.put(var1, var1);
      var5.add(var1);

      while (!var5.isEmpty() && var6.size() < 1024) {
         BlockPos var7 = (BlockPos)var5.removeFirst();
         if (var7.equals(field_5)) {
            while (!((BlockPos)var6.get(var7)).equals(var1)) {
               var7 = (BlockPos)var6.get(var7);
            }

            return var7;
         }

         for (Direction var9 : List.of(field_8, var4, var4.getOpposite(), field_8.getOpposite())) {
            BlockPos var10 = var7.offset(var9);
            BlockPos var11 = var10.subtract(field_4);
            int var12 = var11.getX() * field_8.getOffsetX() + var11.getZ() * field_8.getOffsetZ();
            int var13 = var11.getX() * var4.getOffsetX() + var11.getZ() * var4.getOffsetZ();
            if (!var6.containsKey(var10) && var12 >= 0 && var12 <= var2 && Math.abs(var13) <= var3 && fn_9(var0, var10)) {
               var6.put(var10, var7);
               var5.addLast(var10);
            }
         }
      }

      return null;
   }

   static void fn_11(MinecraftClient var0, Input var1) {
      if (field_3 == var0.world && fn_2() && field_2.enabled() && !ModulesHelper_7.fn_2(var0) && FreecamModule.fn_3() == null) {
         field_1.steer(var0, var1);
      }
   }

   static void fn_12(MinecraftClient var0, ModulesHelper_7 var1) {
      if (field_3 == var0.world && fn_2()) {
         Direction var2 = field_8.rotateYClockwise();
         int var3 = detourWidth.get().intValue();
         Box var4 = new Box(field_4.offset(var2, -var3)).union(new Box(field_5.up().offset(var2, var3)));
         var1.draw(var4, field_7 == null ? field_6 : field_7, List.of(field_5), field_1);
      }
   }

   static void fn_13(ClientWorld var0, int var1) {
      if (var0 == field_3 && field_10 != 0 && var1 >= field_10) {
         if (!var0.isAir(field_7)) {
            fn_7(MinecraftClient.getInstance(), "Khối bị từ chối · dừng đào");
         } else {
            field_10 = 0;
            field_7 = null;
         }
      }
   }

   public static void fn_14(MinecraftClient var0) {
      if (!var0.options.useKey.isPressed()) {
         field_13 = false;
      }

      if (fn_2()) {
         ClientPlayerEntity var1 = var0.player;
         if (digTunnel.get()
            && field_2.enabled()
            && field_3 == var0.world
            && ActivateKeyGroup.fn_18(var0)
            && !ModulesHelper_7.fn_2(var0)
            && var1.getInventory().getSelectedSlot() == field_9
            && !var0.options.attackKey.isPressed()
            && !AutoBuildModule.fn_4()
            && !AutoBaseMineModule.fn_4()
            && FreecamModule.fn_3() == null
            && !var1.isInLava()
            && !var1.isTouchingWater()
            && var1.getBlockY() == field_4.getY()
            && !var1.getAbilities().flying
            && !var1.isUsingItem()) {
            ItemStack var2 = var1.getMainHandStack();
            if (!var2.isIn(ItemTags.PICKAXES) || var2.getMaxDamage() - var2.getDamage() <= 10) {
               fn_7(var0, "Kiểm tra cúp");
            } else if (field_10 != 0) {
               if (var1.age > field_11) {
                  fn_7(var0, "Chưa xác nhận khối");
               }
            } else if (field_1.walking()) {
               if (!field_1.tick(var0)) {
                  fn_7(var0, "Đường hầm bị chặn");
               }

               if (!field_1.walking()) {
                  field_6 = null;
               }
            } else if (var1.getBlockPos().equals(field_5)) {
               if (tunnelPin.get()) {
                  HealthGroup.fn_8(field_5);
               }

               fn_7(var0, "Đã tới " + field_5.toShortString());
            } else if (!RangeGroup.fn_17(var0) && !ModulesHelper_16.fn_9(var0) && var1.isOnGround()) {
               if (field_6 != null || ++field_12 <= 150 && (field_6 = fn_10(var0, var1.getBlockPos())) != null) {
                  if (!fn_9(var0, field_6)) {
                     fn_7(var0, "Phía trước có nguy hiểm");
                  } else if (field_3.isAir(field_6) && field_3.isAir(field_6.up())) {
                     field_1.step(var0, field_6);
                  } else {
                     boolean var3 = field_7 == null;
                     if (var3) {
                        field_7 = field_3.isAir(field_6.up()) ? field_6 : field_6.up();
                        field_11 = var1.age + 400;
                     }

                     BlockHitResult var4 = ModulesHelper_32.fn_12(var0, field_7);
                     if (var4 != null && var1.age <= field_11) {
                        ModulesHelper_7.fn_3(var0, var4.getPos());
                        int var5 = ModulesHelper_16.fn_4();
                        boolean var6 = var3
                           ? var0.interactionManager.attackBlock(field_7, var4.getSide())
                           : var0.interactionManager.updateBlockBreakingProgress(field_7, var4.getSide());
                        if (!var6) {
                           fn_7(var0, "Đã dừng đào");
                        } else {
                           var1.swingHand(Hand.MAIN_HAND);
                           RangeGroup.fn_18(var0);
                           if (field_3.isAir(field_7)) {
                              if (var5 == ModulesHelper_16.fn_4()) {
                                 fn_7(var0, "Không có xác nhận");
                                 return;
                              }

                              field_10 = ModulesHelper_16.fn_4();
                              field_11 = var1.age + 60;
                           }
                        }
                     } else {
                        fn_7(var0, "Không chạm được khối");
                     }
                  }
               } else {
                  fn_7(var0, "Không có đường hầm an toàn hoặc chưa tải đủ chunk");
               }
            }
         } else {
            fn_7(var0, null);
         }
      }
   }
}
