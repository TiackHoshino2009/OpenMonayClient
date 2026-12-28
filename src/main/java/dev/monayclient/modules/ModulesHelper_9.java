package dev.monayclient.modules;

import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

final class ModulesHelper_9 {
   static void fn_1(ActivateKeyGroup var0, MinecraftClient var1) {
      if (var0.field_4 != null
         && var1.player == var0.field_4
         && var1.interactionManager != null
         && var0.field_13 >= 0
         && var1.player.getInventory().getSelectedSlot() == var0.field_14
         && (var0.flag("RestoreHand") || var0.flag("Swap back"))) {
         ModulesHelper_32.fn_17(var1, var0.field_13);
      }

      var0.field_13 = var0.field_14 = -1;
   }

   static void fn_2(ActivateKeyGroup var0, MinecraftClient var1) {
      ClientPlayerEntity var2 = var1.player;
      PlayerInventory var3 = var2.getInventory();
      double var4 = var2.getHealth() + var2.getAbsorptionAmount();
      boolean var6 = var4 <= var0.val("Health");
      if (!var6 && var0.flag("CheckCrystal") && var2.age % 3 == 0) {
         for (EndCrystalEntity var8 : var1.world.getEntitiesByClass(EndCrystalEntity.class, var2.getBoundingBox().expand(6.0), var0x -> !var0x.isRemoved())) {
            if (ModulesHelper_32.fn_21(var8.getEntityPos(), var2) >= var4) {
               var6 = true;
               break;
            }
         }
      }

      if (var6) {
         var0.field_12 = var2.age;
      }

      if (var0.field_13 >= 0 && var3.getSelectedSlot() != var0.field_14) {
         var0.field_13 = var0.field_14 = -1;
         var0.field_6 = var2.age + 12;
      } else if (!var6 && var2.age - var0.field_12 > 5) {
         fn_1(var0, var1);
      } else if (var6 && !var2.isUsingItem() && !var1.interactionManager.isBreakingBlock() && var2.age >= var0.field_6) {
         int var9 = ModulesHelper_32.fn_16(var1, Items.TOTEM_OF_UNDYING);
         if (var9 >= 0 && var9 != var3.getSelectedSlot()) {
            if (var0.field_13 < 0) {
               var0.field_13 = var3.getSelectedSlot();
            }

            var0.field_14 = var9;
            ModulesHelper_32.fn_17(var1, var9);
         }
      }
   }

   static void fn_3(MinecraftClient var0, int var1, int var2) {
      var0.interactionManager.clickSlot(var0.player.playerScreenHandler.syncId, var1, var2, SlotActionType.SWAP, var0.player);
   }

   static boolean fn_4(ItemStack var0) {
      return var0.isOf(Items.ELYTRA) && var0.getDamage() < var0.getMaxDamage() - 1;
   }

   static void fn_5(MinecraftClient var0, int var1) {
      int var2 = var1 < 9 ? var1 : (var0.player.getInventory().getSelectedSlot() + 1) % 9;
      if (var1 >= 9) {
         fn_3(var0, var1, var2);
      }

      fn_3(var0, 6, var2);
      if (var1 >= 9) {
         fn_3(var0, var1, var2);
      }

      RangeGroup.fn_18(var0);
   }

   static void fn_6(ActivateKeyGroup var0, MinecraftClient var1) {
      if (var0.field_18) {
         var1.options.jumpKey.setPressed(false);
         var0.field_18 = false;
      }
   }

   static void fn_7(ActivateKeyGroup var0, MinecraftClient var1) {
      if (var0.field_13 >= 0) {
         ItemStack var2 = var1.player.getInventory().getStack(var0.field_13);
         if (var0.flag("RestoreChest")
            && var1.player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA)
            && (
               var2.isEmpty()
                  || var2.contains(DataComponentTypes.EQUIPPABLE)
                     && ((EquippableComponent)var2.get(DataComponentTypes.EQUIPPABLE)).slot() == EquipmentSlot.CHEST
            )) {
            fn_5(var1, var0.field_13);
         }

         var0.field_13 = -1;
      }
   }

   static void fn_8(ActivateKeyGroup var0, MinecraftClient var1) {
      ClientPlayerEntity var2 = var1.player;
      fn_6(var0, var1);
      if (!var2.isUsingItem() && !RangeGroup.fn_17(var1) && !var2.getAbilities().flying) {
         if (var2.isOnGround() || var2.isTouchingWater()) {
            fn_7(var0, var1);
            var0.stop();
         } else if (!var2.isGliding() && !var2.hasVehicle() && !var2.isInLava() && !var2.isClimbing() && !(var2.getVelocity().y > -0.08)) {
            if (var0.field_7 != 0 || !(var2.fallDistance < var0.val("MinFall"))) {
               if (!fn_4(var2.getEquippedStack(EquipmentSlot.CHEST))) {
                  if (var0.field_13 >= 0) {
                     return;
                  }

                  for (int var3 = 0; var3 < 36; var3++) {
                     if (fn_4(var2.getInventory().getStack(var3))) {
                        fn_5(var1, var3);
                        if (fn_4(var2.getEquippedStack(EquipmentSlot.CHEST))) {
                           var0.field_13 = var3;
                           var0.field_7 = 1;
                        }

                        return;
                     }
                  }
               } else if (var0.flag("StartFlight") && var2.age >= var0.field_6 && !var1.options.jumpKey.isPressed()) {
                  var1.options.jumpKey.setPressed(true);
                  var0.field_18 = true;
                  var0.field_6 = var2.age + 5;
               }
            }
         }
      }
   }

   static void fn_9(ActivateKeyGroup var0, MinecraftClient var1) {
      ClientPlayerEntity var2 = var1.player;
      if (var1.options.useKey.isPressed() && var2.getMainHandStack().isOf(Items.BOW)) {
         if (var2.isUsingItem() && var2.getActiveItem().isOf(Items.BOW) && var2.getItemUseTime() >= var0.num("DrawTicks")) {
            var1.interactionManager.stopUsingItem(var2);
            var0.field_18 = var0.flag("Redraw");
            var0.field_6 = var2.age + 1;
            RangeGroup.fn_18(var1);
         } else if (var0.field_18 && !var2.isUsingItem() && var2.age >= var0.field_6 && !RangeGroup.fn_17(var1)) {
            var1.interactionManager.interactItem(var2, Hand.MAIN_HAND);
            var0.field_18 = false;
            RangeGroup.fn_18(var1);
         }
      } else {
         var0.field_18 = false;
      }
   }

   static void fn_10(ActivateKeyGroup var0, MinecraftClient var1) {
      ClientPlayerEntity var2 = var1.player;
      BlockPos var3 = BlockPos.stream(var2.getBoundingBox().contract(0.002))
         .filter(var1x -> var1.world.getBlockState(var1x).isOf(Blocks.COBWEB))
         .<BlockPos>map(BlockPos::toImmutable)
         .findFirst()
         .orElse(null);
      if (var3 != null && !var2.isUsingItem() && !var1.options.attackKey.isPressed()) {
         if (var2.age >= var0.field_6 && !RangeGroup.fn_17(var1)) {
            BlockHitResult var4 = ModulesHelper_32.fn_12(var1, var3);
            if (var4 != null) {
               if (var0.field_18
                  || !var0.flag("UseWater")
                  || var1.world.getRegistryKey() == World.NETHER
                  || ModulesHelper_32.fn_16(var1, Items.WATER_BUCKET) < 0
                  || !ModulesHelper_32.fn_18(var1, var0, ModulesHelper_32.fn_16(var1, Items.WATER_BUCKET), var4)) {
                  if (var0.flag("UseSword")) {
                     int var5 = ModulesHelper_32.fn_15(var1, var0x -> var0x.isIn(ItemTags.SWORDS));
                     if (var5 >= 0) {
                        if (!var0.field_18) {
                           var0.field_13 = var2.getInventory().getSelectedSlot();
                           var0.field_14 = var5;
                           ModulesHelper_32.fn_17(var1, var5);
                           var0.field_18 = true;
                        }

                        if (var1.interactionManager.isBreakingBlock()) {
                           var1.interactionManager.updateBlockBreakingProgress(var3, var4.getSide());
                        } else {
                           var1.interactionManager.attackBlock(var3, var4.getSide());
                        }

                        var2.swingHand(Hand.MAIN_HAND);
                        RangeGroup.fn_18(var1);
                     }
                  }
               }
            }
         }
      } else {
         if (var0.field_18) {
            var1.interactionManager.cancelBlockBreaking();
            var0.field_18 = false;
            fn_1(var0, var1);
         }
      }
   }

   static boolean fn_11(MinecraftClient var0, BlockPos var1, boolean var2, boolean var3) {
      FluidState var4 = var0.world.getFluidState(var1);
      return var4.isStill() && (var2 && var4.isIn(FluidTags.WATER) || var3 && var4.isIn(FluidTags.LAVA));
   }

   static void fn_12(ActivateKeyGroup var0, MinecraftClient var1, boolean var2) {
      ClientPlayerEntity var3 = var1.player;
      if (var0.field_3 != AntiActionHitSelectEnum.KeyLava || var0.field_7 != 0) {
         int var15 = ModulesHelper_32.fn_16(var1, Items.BUCKET);
         if (var0.field_3 == AntiActionHitSelectEnum.KeyLava && var0.field_15) {
            var0.stop();
         } else if (var15 >= 0) {
            Vec3d var16 = var3.getEyePos();
            BlockPos var6 = var0.field_24;
            if (var0.field_3 == AntiActionHitSelectEnum.AutoDrain) {
               if (var3.age % 3 != 0) {
                  return;
               }

               int var7 = (int)Math.ceil(var0.val("Range"));
               double var8 = Math.min(var0.val("Range"), var3.getBlockInteractionRange());

               for (BlockPos var11 : BlockPos.iterateOutwards(var3.getBlockPos(), var7, var7, var7)) {
                  if (fn_11(var1, var11, var0.flag("Water"), var0.flag("Lava"))) {
                     Vec3d var12 = Vec3d.ofCenter(var11);
                     double var13 = var16.distanceTo(var12);
                     if (!(var13 >= var8) && ModulesHelper_32.fn_13(var1, ModulesHelper_32.fn_9(var1, var16, var12, true), var11)) {
                        var8 = var13;
                        var6 = var11.toImmutable();
                     }
                  }
               }
            }

            if (var6 != null
               && ModulesHelper_32.fn_11(var1, var6)
               && fn_11(var1, var6, var0.flag("Water"), var0.field_3 == AntiActionHitSelectEnum.KeyLava || var0.flag("Lava"))) {
               if (ModulesHelper_32.fn_13(var1, ModulesHelper_32.fn_9(var1, var16, Vec3d.ofCenter(var6), true), var6)) {
                  BlockHitResult var17 = ModulesHelper_32.fn_9(
                     var1, var16, var16.add(var3.getRotationVec(1.0F).multiply(var3.getBlockInteractionRange())), true
                  );
                  if (ModulesHelper_32.fn_13(var1, var17, var6) && ModulesHelper_32.fn_18(var1, var0, var15, null)) {
                     var0.stop();
                  }
               }
            }
         }
      } else if (var2) {
         BlockHitResult var4 = ModulesHelper_32.fn_7(var1);
         if (var4 != null) {
            BlockPos var5 = ModulesHelper_32.fn_8(var1, var4);
            if (ModulesHelper_32.fn_11(var1, var5) && var1.world.getBlockState(var5).isReplaceable() && !new Box(var5).intersects(var3.getBoundingBox())) {
               if (ModulesHelper_32.fn_18(var1, var0, ModulesHelper_32.fn_16(var1, Items.LAVA_BUCKET), var4) && var0.flag("PickupOnTap")) {
                  var0.field_24 = var5;
                  var0.field_7 = 1;
                  var0.field_8 = var3.age + 24;
               }
            }
         }
      }
   }
}
