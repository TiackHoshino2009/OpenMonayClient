package dev.monayclient.modules;

import dev.monayclient.gui.GuiManager;
import dev.monayclient.setting.Settings;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

final class ModulesHelper_3 {
   final WatermarkGroup field_1;
   ClientPlayerEntity field_2;
   final ModulesHelper_38 field_3 = new ModulesHelper_38();
   int field_4;
   BlockPos field_5;
   BlockPos field_6;
   boolean field_7;
   boolean field_8;

   ModulesHelper_3(WatermarkGroup var1) {
      this.field_1 = var1;
      switch (this.field_1.field_1) {
         case AntiAFK:
            this.field_1.add(WatermarkGroup.fn_3("IdleSeconds", 5, 180, 35));
            break;
         case LegitTridentFly:
            this.field_1
               .add(
                  WatermarkGroup.fn_3("ChargeTicks", 10, 32, 12),
                  WatermarkGroup.fn_3("DurabilityCutoff", 2, 120, 12),
                  WatermarkGroup.fn_3("RiptideDelay", 1, 60, 8)
               );
            break;
         case AutoTreeFarmer:
            this.field_1
               .add(
                  Settings.bool("BoneMeal", true),
                  Settings.bool("Harvest", true),
                  Settings.bool("HotbarRefill", true),
                  WatermarkGroup.fn_3("ActionDelay", 2, 40, 5)
               );
      }
   }

   static BlockPos fn_1(BlockPos var0, int var1) {
      return var0.add(var1 & 1, 0, var1 >> 1);
   }

   boolean choose(MinecraftClient var1, BlockHitResult var2) {
      if (var2.getSide() == Direction.UP && var1.player.getMainHandStack().isOf(Items.SPRUCE_SAPLING)) {
         BlockPos var3 = var2.getBlockPos();

         for (int var4 = 0; var4 < 4; var4++) {
            BlockPos var5 = fn_1(var3, var4);
            if (!var1.world.getBlockState(var5).isIn(BlockTags.DIRT)) {
               return false;
            }

            BlockState var6 = var1.world.getBlockState(var5.up());
            if (!var6.isAir() && !var6.isOf(Blocks.SPRUCE_SAPLING)) {
               return false;
            }
         }

         this.stop();
         this.field_2 = var1.player;
         this.field_5 = var3.toImmutable();
         this.field_1.note(var1, GuiManager.fn_3("Spruce patch", "Ô vân sam") + "  " + this.field_5.toShortString());
         return true;
      } else {
         return false;
      }
   }

   void cancelDig(MinecraftClient var1) {
      if (this.field_6 != null && var1.player == this.field_2 && var1.interactionManager != null) {
         var1.interactionManager.cancelBlockBreaking();
      }

      this.field_6 = null;
   }

   void stop() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (this.field_8
         && this.field_2 != null
         && this.field_2 == var1.player
         && this.field_2.isUsingItem()
         && this.field_2.getActiveItem().isOf(Items.TRIDENT)
         && var1.interactionManager != null) {
         var1.interactionManager.stopUsingItem(this.field_2);
      }

      this.field_8 = false;
      this.cancelDig(var1);
      this.field_3.finish(var1, true);
      this.field_5 = null;
      this.field_2 = null;
      this.field_7 = false;
      this.field_4 = 0;
   }

   boolean active() {
      return this.field_6 != null && this.field_2 == MinecraftClient.getInstance().player;
   }

   int fn_2(MinecraftClient var1, Item var2) {
      int var3 = ModulesHelper_32.fn_16(var1, var2);
      if (var3 == -1 && this.field_1.yes("HotbarRefill")) {
         PlayerInventory var4 = this.field_2.getInventory();

         for (int var5 = 9; var5 < 36; var5++) {
            if (var4.getStack(var5).isOf(var2)) {
               for (int var6 = 0; var6 < 9; var6++) {
                  if (var4.getStack(var6).isEmpty() && !ModulesHelper_34.fn_3(var6)) {
                     var1.interactionManager.clickSlot(this.field_2.playerScreenHandler.syncId, var5, var6, SlotActionType.SWAP, this.field_2);
                     RangeGroup.fn_18(var1);
                     this.field_4 = this.field_2.age + 4;
                     return -1;
                  }
               }
               break;
            }
         }

         return -1;
      } else {
         return var3;
      }
   }

   void fn_3(MinecraftClient var1, Item var2, BlockHitResult var3) {
      if (var3 != null) {
         int var4 = this.fn_2(var1, var2);
         if (var4 >= 0) {
            this.field_3.select(var1, var4, true);
            if (ModulesHelper_16.fn_1(var1, Hand.MAIN_HAND, var3).isAccepted()) {
               this.field_2.swingHand(Hand.MAIN_HAND);
            }

            this.field_4 = this.field_2.age + this.field_1.i("ActionDelay");
            RangeGroup.fn_18(var1);
         }
      }
   }

   void fn_4(MinecraftClient var1) {
      if (this.field_5 != null) {
         if (ModulesHelper_32.fn_11(var1, this.field_5) && !var1.options.attackKey.isPressed()) {
            int var2 = 0;
            int var3 = 0;
            BlockPos var4 = null;

            for (int var5 = 0; var5 < 4; var5++) {
               BlockPos var6 = fn_1(this.field_5, var5).up();
               BlockState var7 = var1.world.getBlockState(var6);
               if (var7.isOf(Blocks.SPRUCE_LOG)) {
                  this.field_7 = true;
               }

               if (var7.isOf(Blocks.SPRUCE_SAPLING)) {
                  var3++;
               }

               if (var7.isAir()) {
                  var2++;
                  if (var4 == null) {
                     var4 = var6;
                  }
               }
            }

            if (!this.field_7) {
               if (var3 + var2 == 4) {
                  if (var4 != null) {
                     BlockHitResult var11 = ModulesHelper_32.fn_14(var1, var4, false);
                     if (var11 != null) {
                        this.fn_3(var1, Items.SPRUCE_SAPLING, var11);
                     }
                  } else if (this.field_1.yes("BoneMeal")) {
                     for (int var12 = 0; var12 < 4; var12++) {
                        BlockHitResult var15 = ModulesHelper_32.fn_12(var1, fn_1(this.field_5, var12).up());
                        if (var15 != null) {
                           this.fn_3(var1, Items.BONE_MEAL, var15);
                           return;
                        }
                     }
                  }
               }
            } else if (!this.field_1.yes("Harvest")) {
               this.stop();
            } else {
               if (this.field_6 != null && !var1.world.getBlockState(this.field_6).isOf(Blocks.SPRUCE_LOG)) {
                  this.field_6 = null;
               }

               if (this.field_6 == null) {
                  boolean var9 = false;

                  for (int var13 = 8; var13 >= 1 && this.field_6 == null; var13--) {
                     for (int var16 = 0; var16 < 4; var16++) {
                        BlockPos var8 = fn_1(this.field_5, var16).up(var13);
                        if (var1.world.getBlockState(var8).isOf(Blocks.SPRUCE_LOG)) {
                           var9 = true;
                           if (ModulesHelper_32.fn_12(var1, var8) != null) {
                              this.field_6 = var8;
                              break;
                           }
                        }
                     }
                  }

                  if (this.field_6 == null) {
                     if (var9) {
                        this.field_1.note(var1, GuiManager.fn_3("Move closer or clear high logs", "Đến gần hoặc chặt phần thân cao"));
                        this.stop();
                     } else {
                        this.field_7 = false;
                     }

                     return;
                  }
               }

               int var10 = ModulesHelper_32.fn_15(var1, var0 -> var0.isIn(ItemTags.AXES) && var0.getMaxDamage() - var0.getDamage() > 5);
               BlockHitResult var14 = ModulesHelper_32.fn_12(var1, this.field_6);
               if (var10 >= 0 && var14 != null) {
                  this.field_3.select(var1, var10, true);
                  if (var1.interactionManager.updateBlockBreakingProgress(this.field_6, var14.getSide())) {
                     this.field_2.swingHand(Hand.MAIN_HAND);
                  }

                  RangeGroup.fn_18(var1);
               } else {
                  this.cancelDig(var1);
               }
            }
         } else {
            this.stop();
            this.field_1.note(var1, GuiManager.fn_3("Patch released", "Đã bỏ vùng trồng"));
         }
      }
   }

   void fn_5(MinecraftClient var1) {
      if (this.field_8) {
         if (!this.field_2.isUsingItem() || !this.field_2.getActiveItem().isOf(Items.TRIDENT)) {
            this.field_8 = false;
            this.field_3.finish(var1, true);
            return;
         }

         if (this.field_2.getItemUseTime() >= this.field_1.i("ChargeTicks")) {
            var1.interactionManager.stopUsingItem(this.field_2);
            this.field_8 = false;
            this.field_4 = this.field_2.age + this.field_1.i("RiptideDelay");
            RangeGroup.fn_18(var1);
         }
      } else if (!this.field_2.isUsingItem()
         && !this.field_2.isUsingRiptide()
         && this.field_2.isTouchingWaterOrRain()
         && !var1.interactionManager.isBreakingBlock()) {
         int var2 = ModulesHelper_32.fn_15(
            var1,
            var1x -> var1x.isOf(Items.TRIDENT)
               && var1x.getMaxDamage() - var1x.getDamage() > this.field_1.i("DurabilityCutoff")
               && EnchantmentHelper.getTridentSpinAttackStrength(var1x, this.field_2) > 0.0F
         );
         if (var2 < 0 || this.field_2.getItemCooldownManager().isCoolingDown(Items.TRIDENT.getDefaultStack())) {
            return;
         }

         this.field_3.select(var1, var2, true);
         this.field_8 = var1.interactionManager.interactItem(this.field_2, Hand.MAIN_HAND).isAccepted();
         RangeGroup.fn_18(var1);
      }
   }

   void tick(MinecraftClient var1) {
      if (this.field_2 != var1.player) {
         this.stop();
         this.field_2 = var1.player;
         if (this.field_2 != null && this.field_1.field_1 == DqrHUDNoBounceEnum.AntiAFK) {
            this.field_4 = this.field_2.age + this.field_1.i("IdleSeconds") * 20;
         }
      }

      if (!ActivateKeyGroup.fn_18(var1) || AutoBuildModule.fn_4() || AutoBaseMineModule.fn_4() || ModulesHelper_15.fn_2()) {
         this.cancelDig(var1);
         if (!this.field_8) {
            this.field_3.finish(var1, true);
         }
      } else if (this.field_1.field_1 != DqrHUDNoBounceEnum.AntiAFK) {
         if (!this.field_8 && this.field_6 == null) {
            this.field_3.finish(var1, false);
         }

         if (this.field_2.age >= this.field_4 && !RangeGroup.fn_17(var1) && !ModulesHelper_16.fn_9(var1) && !ModulesHelper_34.fn_6()) {
            if (this.field_1.field_1 == DqrHUDNoBounceEnum.LegitTridentFly) {
               this.fn_5(var1);
            } else if (!this.field_2.isUsingItem()) {
               this.fn_4(var1);
            }
         }
      } else {
         if (this.field_2.age >= this.field_4 || this.field_2.getVelocity().horizontalLengthSquared() > 1.0E-4) {
            this.field_4 = this.field_2.age + this.field_1.i("IdleSeconds") * 20;
            if (this.field_2.isOnGround()
               && this.field_2.getVelocity().horizontalLengthSquared() <= 1.0E-4
               && !this.field_2.hasVehicle()
               && !this.field_2.isSneaking()
               && !this.field_2.isUsingItem()
               && !var1.interactionManager.isBreakingBlock()
               && var1.world.isSpaceEmpty(this.field_2, this.field_2.getBoundingBox().offset(0.0, 0.4, 0.0))) {
               this.field_2.jump();
            }
         }
      }
   }
}
