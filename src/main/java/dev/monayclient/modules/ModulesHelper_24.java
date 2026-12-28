package dev.monayclient.modules;

import dev.monayclient.setting.Settings;
import java.util.List;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.entity.vehicle.TntMinecartEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

final class ModulesHelper_24 {
   final WatermarkGroup field_1;
   final ModulesHelper_38 field_2 = new ModulesHelper_38();
   ClientPlayerEntity field_3;
   int field_4;
   int field_5;
   int field_6;
   int field_7;
   int field_8;
   float field_9;
   BlockPos field_10;
   LivingEntity field_11;
   boolean field_12;
   float field_13;

   ModulesHelper_24(WatermarkGroup var1) {
      this.field_1 = var1;
      this.field_1.add(WatermarkGroup.fn_3("ActionDelay", 1, 18, this.field_1.field_1 == DqrHUDNoBounceEnum.StunSlam ? 1 : 2), Settings.bool("SwapBack", true));
      switch (this.field_1.field_1) {
         case AutoTotemHit:
            this.field_1.add(Settings.bool("RequireSword", true), WatermarkGroup.fn_3("PopWindow", 2, 18, 7));
            break;
         case StunSlam:
         case QuickStrike:
            this.field_1.add(Settings.number("MinFall", 0.5, 12.0, 1.5, 0.25), Settings.bool("PlayersOnly", true));
            break;
         case AutoNethPot:
            this.field_1
               .add(
                  WatermarkGroup.fn_3("Health", 2, 20, 10),
                  WatermarkGroup.fn_3("PotCount", 1, 3, 2),
                  Settings.bool("Refill", true),
                  WatermarkGroup.fn_3("RefillSlot", 1, 9, 8),
                  Settings.bool("AimDown", true)
               );
            break;
         case AnchorMacroV2:
            this.field_1.add(Settings.bool("Detonate", false), WatermarkGroup.fn_3("ExplodeSlot", 1, 9, 6));
            break;
         case CartTrap:
         case SafeCart:
            this.field_1.add(Settings.bool("AddCover", true));
            break;
         case Macro198:
            this.field_1.add(Settings.bool("BreakCrystal", true));
            break;
         case AutoLava:
            this.field_1.add(WatermarkGroup.fn_3("RecoverTicks", 0, 24, 5));
      }
   }

   void fn_1() {
      if (this.field_8 != 0 && this.field_3 == MinecraftClient.getInstance().player && this.field_3 != null && Math.abs(this.field_3.getPitch() - 89.0F) < 1.0F
         )
       {
         this.field_3.setPitch(this.field_9);
      }

      this.field_8 = 0;
   }

   void stop() {
      if (this.field_1.field_1 == DqrHUDNoBounceEnum.AutoLava && this.field_6 == 1 && this.field_3 == MinecraftClient.getInstance().player) {
         this.fn_16();
      }

      this.fn_1();
      this.field_2.finish(MinecraftClient.getInstance(), true);
      this.field_3 = null;
      this.fn_2();
      this.field_4 = 0;
      this.field_7 = 0;
      this.field_12 = false;
   }

   void fn_2() {
      this.field_11 = null;
      this.field_10 = null;
      this.field_6 = 0;
      this.field_5 = 0;
   }

   void fn_3(MinecraftClient var1) {
      if (this.field_3 != var1.player) {
         this.stop();
         this.field_3 = var1.player;
      }
   }

   void pop(PlayerEntity var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (ActivateKeyGroup.fn_18(var2) && ModulesHelper_32.fn_4(var2, var1, true) && ModulesHelper_32.fn_3(var2, var1, 3.0)) {
         this.fn_3(var2);
         this.field_11 = var1;
         this.field_5 = this.field_3.age + this.field_1.i("PopWindow");
         this.field_4 = this.field_3.age + this.field_1.i("ActionDelay");
      }
   }

   boolean start(MinecraftClient var1, BlockHitResult var2) {
      this.fn_3(var1);
      if (this.field_10 != null || this.field_12) {
         return true;
      }

      if (!this.field_3.isUsingItem() && !var1.interactionManager.isBreakingBlock()) {
         BlockPos var3 = ModulesHelper_32.fn_8(var1, var2);
         switch (this.field_1.field_1) {
            case AnchorMacroV2:
               if (var2 == null || ModulesHelper_32.fn_16(var1, Items.GLOWSTONE) < 0) {
                  return false;
               }

               boolean var9 = var1.world.getBlockState(var2.getBlockPos()).isOf(Blocks.RESPAWN_ANCHOR);
               if (!var9 && ModulesHelper_32.fn_16(var1, Items.RESPAWN_ANCHOR) < 0) {
                  return false;
               }

               this.field_10 = var9 ? var2.getBlockPos() : var3;
               break;
            case CartTrap:
            case SafeCart:
               if (var2 == null || var2.getSide() != Direction.UP || ModulesHelper_32.fn_16(var1, Items.TNT_MINECART) < 0) {
                  return false;
               }

               boolean var8 = var1.world.getBlockState(var2.getBlockPos()).isOf(Blocks.RAIL);
               if (!var8 && ModulesHelper_32.fn_16(var1, Items.RAIL) < 0) {
                  return false;
               }

               this.field_10 = var8 ? var2.getBlockPos() : var3;
               break;
            case Macro198:
            case WalksyOptimizer:
               if (var2 == null || ModulesHelper_32.fn_16(var1, Items.END_CRYSTAL) < 0) {
                  return false;
               }

               BlockPos var7 = var2.getBlockPos();
               boolean var10 = this.fn_4(var1, var7);
               if (this.field_1.field_1 == DqrHUDNoBounceEnum.WalksyOptimizer && (!this.field_3.getMainHandStack().isOf(Items.END_CRYSTAL) || !var10)) {
                  return false;
               }

               if (!var10 && (var2.getSide() != Direction.UP || ModulesHelper_32.fn_16(var1, Items.OBSIDIAN) < 0)) {
                  return false;
               }

               this.field_10 = var10 ? var7 : var3;
               break;
            case AutoLava:
               if (!(var1.crosshairTarget instanceof EntityHitResult var4)
                  || !(var4.getEntity() instanceof PlayerEntity var5)
                  || !ModulesHelper_32.fn_4(var1, var5, true)
                  || !ModulesHelper_32.fn_3(var1, var5, 3.0)
                  || ModulesHelper_32.fn_16(var1, Items.LAVA_BUCKET) < 0) {
                  return false;
               }

               this.field_10 = var5.getBlockPos();
               this.field_11 = var5;
               break;
            default:
               return false;
         }

         if (this.field_10 != null && ModulesHelper_32.fn_11(var1, this.field_10)) {
            this.field_6 = 0;
            this.field_5 = this.field_3.age + 90;
            this.field_4 = this.field_3.age;
            this.field_12 = true;
            return true;
         } else {
            this.fn_2();
            return false;
         }
      } else {
         return false;
      }
   }

   boolean fn_4(MinecraftClient var1, BlockPos var2) {
      BlockState var3 = var1.world.getBlockState(var2);
      return var3.isOf(Blocks.OBSIDIAN) || var3.isOf(Blocks.BEDROCK);
   }

   void fn_5(MinecraftClient var1) {
      RangeGroup.fn_18(var1);
      this.field_4 = this.field_3.age + this.field_1.i("ActionDelay");
   }

   boolean fn_6(MinecraftClient var1, int var2, BlockHitResult var3) {
      if (var2 >= 0 && var2 <= 8 && (var3 == null || ModulesHelper_32.fn_13(var1, var3, var3.getBlockPos()))) {
         this.field_2.select(var1, var2, this.field_1.yes("SwapBack"));
         ActionResult var4 = var3 == null
            ? var1.interactionManager.interactItem(this.field_3, Hand.MAIN_HAND)
            : ModulesHelper_16.fn_1(var1, Hand.MAIN_HAND, var3);
         this.fn_5(var1);
         if (var4.isAccepted()) {
            this.field_3.swingHand(Hand.MAIN_HAND);
         }

         return var4.isAccepted();
      } else {
         return false;
      }
   }

   boolean fn_7(MinecraftClient var1, Item var2, BlockHitResult var3) {
      return var3 != null && this.fn_6(var1, ModulesHelper_32.fn_16(var1, var2), var3);
   }

   boolean fn_8(MinecraftClient var1, Item var2, BlockPos var3) {
      return this.fn_7(var1, var2, ModulesHelper_32.fn_14(var1, var3, var2 == Items.COBWEB));
   }

   boolean fn_9(MinecraftClient var1, int var2, Entity var3) {
      if (var2 >= 0 && var3.isAlive() && ModulesHelper_32.fn_3(var1, var3, 3.0) && var1.world.getEntityById(var3.getId()) == var3) {
         this.field_2.select(var1, var2, this.field_1.yes("SwapBack"));
         var1.interactionManager.attackEntity(this.field_3, var3);
         this.field_3.swingHand(Hand.MAIN_HAND);
         this.fn_5(var1);
         return true;
      } else {
         return false;
      }
   }

   void fn_10(MinecraftClient var1) {
      if (!this.field_3.isOnGround() && !(this.field_3.getVelocity().y >= 0.0) && !(this.field_3.fallDistance < this.field_1.val("MinFall"))) {
         if (var1.crosshairTarget instanceof EntityHitResult var2
            && var2.getEntity() instanceof LivingEntity var3
            && ModulesHelper_32.fn_4(var1, var3, this.field_1.yes("PlayersOnly"))
            && ModulesHelper_32.fn_3(var1, var3, 3.0)) {
            int var6 = ModulesHelper_32.fn_16(var1, Items.MACE);
            if (var6 >= 0 && this.field_6 != 2) {
               if (this.field_1.field_1 == DqrHUDNoBounceEnum.StunSlam) {
                  if (this.field_6 == 0) {
                     if (var3.isBlocking() && this.fn_9(var1, ModulesHelper_32.fn_15(var1, var0 -> var0.isIn(ItemTags.AXES)), var3)) {
                        this.field_6 = 1;
                        this.field_11 = var3;
                     }

                     return;
                  }

                  if (var3 != this.field_11) {
                     return;
                  }
               }

               if (this.fn_9(var1, var6, var3)) {
                  this.field_6 = 2;
               }
            }
         }
      } else {
         this.field_11 = null;
         this.field_6 = 0;
      }
   }

   void fn_11(MinecraftClient var1) {
      if (!(this.field_3.getHealth() + this.field_3.getAbsorptionAmount() > this.field_1.i("Health"))
         && !(this.field_3.getHealth() >= this.field_3.getMaxHealth())
         && this.field_3.isOnGround()) {
         int var2 = ModulesHelper_32.fn_15(var1, ModulesHelper_33::fn_1);
         if (var2 < 0) {
            int var3 = this.field_1.i("RefillSlot") - 1;
            PlayerInventory var4 = this.field_3.getInventory();
            if (this.field_1.yes("Refill") && !ModulesHelper_34.fn_3(var3) && var4.getStack(var3).isEmpty()) {
               for (int var5 = 9; var5 < 36; var5++) {
                  if (ModulesHelper_33.fn_1(var4.getStack(var5))) {
                     var1.interactionManager.clickSlot(this.field_3.playerScreenHandler.syncId, var5, var3, SlotActionType.SWAP, this.field_3);
                     this.fn_5(var1);
                     return;
                  }
               }
            }
         } else if (this.field_3.getPitch() < 75.0F) {
            if (this.field_1.yes("AimDown")) {
               this.field_9 = this.field_3.getPitch();
               this.field_3.setPitch(89.0F);
               this.field_8 = this.field_3.age + 3;
               this.field_4 = this.field_3.age + 1;
            }
         } else {
            if (this.fn_6(var1, var2, null) && ++this.field_7 >= this.field_1.i("PotCount")) {
               this.field_4 = this.field_3.age + 15;
               this.field_7 = 0;
            }
         }
      } else {
         this.field_7 = 0;
      }
   }

   void fn_12(MinecraftClient var1) {
      boolean var2 = this.field_1.field_1 == DqrHUDNoBounceEnum.WalksyOptimizer;
      if (!this.fn_4(var1, this.field_10)) {
         if (!var2 && this.field_6 == 0 && this.fn_8(var1, Items.OBSIDIAN, this.field_10)) {
            this.field_6 = 1;
         }
      } else {
         List var3 = var1.world.getEntitiesByClass(EndCrystalEntity.class, new Box(this.field_10.up()), var0 -> var0.isAlive());
         if (!var3.isEmpty()) {
            if (!var2
               && this.field_1.yes("BreakCrystal")
               && this.field_6 == 2
               && this.fn_9(var1, this.field_3.getInventory().getSelectedSlot(), (Entity)var3.getFirst())) {
               this.fn_2();
            }
         } else if ((this.field_6 < 2 || var2)
            && var1.world.isAir(this.field_10.up())
            && var1.world.isAir(this.field_10.up(2))
            && var1.world.getOtherEntities(null, new Box(this.field_10.up()).stretch(0.0, 1.0, 0.0)).isEmpty()) {
            if (this.fn_7(var1, Items.END_CRYSTAL, ModulesHelper_32.fn_12(var1, this.field_10))) {
               if (var2) {
                  this.field_5 = this.field_3.age + 90;
                  return;
               }

               if (!this.field_1.yes("BreakCrystal")) {
                  this.fn_2();
               } else {
                  this.field_6 = 2;
               }
            }
         }
      }
   }

   void fn_13(MinecraftClient var1) {
      BlockState var2 = var1.world.getBlockState(this.field_10);
      if (!var2.isOf(Blocks.RESPAWN_ANCHOR)) {
         if (this.field_6 == 0 && this.fn_8(var1, Items.RESPAWN_ANCHOR, this.field_10)) {
            this.field_6 = 1;
         }
      } else {
         BlockHitResult var3 = ModulesHelper_32.fn_12(var1, this.field_10);
         if (var3 != null) {
            if ((Integer)var2.get(RespawnAnchorBlock.CHARGES) == 0) {
               if (this.field_6 < 2 && this.fn_7(var1, Items.GLOWSTONE, var3)) {
                  this.field_6 = 2;
               }
            } else {
               int var4 = this.field_1.i("ExplodeSlot") - 1;
               if (this.field_1.yes("Detonate")
                  && var1.world.getRegistryKey() != World.NETHER
                  && !this.field_3.getInventory().getStack(var4).isOf(Items.GLOWSTONE)
                  && !this.field_3.getOffHandStack().isOf(Items.GLOWSTONE)) {
                  this.fn_6(var1, var4, var3);
               }

               this.fn_2();
            }
         }
      }
   }

   void fn_14(MinecraftClient var1) {
      if (!var1.world.getBlockState(this.field_10).isOf(Blocks.RAIL)) {
         if (this.field_6 == 0 && this.fn_8(var1, Items.RAIL, this.field_10)) {
            this.field_6 = 1;
         }
      } else if (this.field_6 < 2) {
         if (this.fn_7(var1, Items.TNT_MINECART, ModulesHelper_32.fn_12(var1, this.field_10))) {
            this.field_6 = 2;
         }
      } else if (!this.field_1.yes("AddCover")) {
         this.fn_2();
      } else if (!var1.world.getEntitiesByClass(TntMinecartEntity.class, new Box(this.field_10).expand(0.5), var0 -> true).isEmpty()) {
         Direction var2 = this.field_3.getHorizontalFacing().getOpposite();

         for (Direction var6 : new Direction[]{var2, var2.rotateYClockwise(), var2.rotateYCounterclockwise(), var2.getOpposite()}) {
            BlockPos var7 = this.field_10.offset(var6);
            if (!this.field_3.getBoundingBox().intersects(new Box(var7))
               && this.fn_8(var1, this.field_1.field_1 == DqrHUDNoBounceEnum.SafeCart ? Items.OAK_LOG : Items.COBWEB, var7)) {
               this.fn_2();
               return;
            }
         }
      }
   }

   void fn_15(MinecraftClient var1) {
      if (this.field_6 == 0) {
         if (this.field_11 != null
            && this.field_11.isAlive()
            && this.field_11.getBlockPos().equals(this.field_10)
            && ModulesHelper_32.fn_3(var1, this.field_11, 3.0)
            && var1.world.getBlockState(this.field_10).isReplaceable()) {
            BlockHitResult var7 = ModulesHelper_32.fn_14(var1, this.field_10, true);
            if (var7 != null) {
               Vec3d var9 = var7.getPos().subtract(this.field_3.getEyePos());
               float var4 = this.field_3.getYaw();
               float var5 = this.field_3.getPitch();
               this.field_3.setYaw((float)Math.toDegrees(Math.atan2(-var9.x, var9.z)));
               this.field_3.setPitch((float)(-Math.toDegrees(Math.atan2(var9.y, var9.horizontalLength()))));
               this.field_6 = 1;
               this.field_9 = var5;
               this.field_13 = var4;
               this.field_4 = this.field_3.age + 1;
            }
         } else {
            this.fn_2();
         }
      } else if (this.field_6 != 1) {
         if (this.field_3.raycast(this.field_3.getBlockInteractionRange(), 1.0F, true) instanceof BlockHitResult var8
            && this.field_10.equals(var8.getBlockPos())
            && var1.world.getBlockState(this.field_10).isOf(Blocks.LAVA)) {
            this.fn_6(var1, ModulesHelper_32.fn_16(var1, Items.BUCKET), null);
         }

         this.fn_2();
      } else {
         if (this.field_3.raycast(this.field_3.getBlockInteractionRange(), 1.0F, false) instanceof BlockHitResult var3
            && var3.getType() == Type.BLOCK
            && this.field_10.equals(ModulesHelper_32.fn_8(var1, var3))
            && this.fn_6(var1, ModulesHelper_32.fn_16(var1, Items.LAVA_BUCKET), null)) {
            this.field_6 = 2;
            this.field_4 = this.field_3.age + this.field_1.i("RecoverTicks");
            if (this.field_1.i("RecoverTicks") == 0) {
               this.fn_2();
            }
         } else {
            this.fn_2();
         }

         this.fn_16();
      }
   }

   void fn_16() {
      if (this.field_3 != null) {
         this.field_3.setPitch(this.field_9);
         this.field_3.setYaw(this.field_13);
      }
   }

   void tick(MinecraftClient var1) {
      this.fn_3(var1);
      if (this.field_8 != 0 && this.field_3 != null && this.field_3.age >= this.field_8) {
         this.fn_1();
      }

      if (this.field_2.changed(var1)) {
         if (this.field_1.field_1 == DqrHUDNoBounceEnum.AutoLava && this.field_6 == 1) {
            this.fn_16();
         }

         this.field_2.discard();
         this.fn_2();
      }

      this.field_2.finish(var1, false);
      if (ActivateKeyGroup.fn_18(var1) && !AutoBaseMineModule.fn_4() && !AutoBuildModule.fn_4() && !ModulesHelper_15.fn_2()) {
         if (!var1.options.useKey.isPressed()) {
            this.field_12 = false;
            if (this.field_10 != null && (this.field_1.field_1 != DqrHUDNoBounceEnum.AutoLava || this.field_6 < 1)) {
               this.fn_2();
            }
         }

         if (this.field_5 > 0 && this.field_3.age > this.field_5) {
            if (this.field_1.field_1 == DqrHUDNoBounceEnum.AutoLava && this.field_6 == 1) {
               this.fn_16();
            }

            this.fn_2();
         }

         if (this.field_3.age >= this.field_4
            && !this.field_3.isUsingItem()
            && !var1.interactionManager.isBreakingBlock()
            && !RangeGroup.fn_17(var1)
            && !ModulesHelper_16.fn_9(var1)
            && !ModulesHelper_34.fn_6()) {
            switch (this.field_1.field_1) {
               case AutoTotemHit:
                  if (this.field_11 != null && ModulesHelper_32.fn_4(var1, this.field_11, true)) {
                     int var2 = this.field_1.yes("RequireSword")
                        ? ModulesHelper_32.fn_15(var1, var0 -> var0.isIn(ItemTags.SWORDS))
                        : this.field_3.getInventory().getSelectedSlot();
                     if (this.fn_9(var1, var2, this.field_11)) {
                        this.fn_2();
                     }
                  }
                  break;
               case StunSlam:
               case QuickStrike:
                  this.fn_10(var1);
                  break;
               case AutoNethPot:
                  this.fn_11(var1);
                  break;
               default:
                  if (this.field_10 == null || !ModulesHelper_32.fn_11(var1, this.field_10)) {
                     return;
                  }

                  switch (this.field_1.field_1) {
                     case AnchorMacroV2:
                        this.fn_13(var1);
                        break;
                     case CartTrap:
                     case SafeCart:
                        this.fn_14(var1);
                        break;
                     case Macro198:
                     case WalksyOptimizer:
                        this.fn_12(var1);
                        break;
                     case AutoLava:
                        this.fn_15(var1);
                  }
            }
         }
      } else {
         if (this.field_1.field_1 == DqrHUDNoBounceEnum.AutoLava && this.field_6 == 1) {
            this.fn_16();
         }

         this.fn_2();
         this.field_12 = false;
      }
   }
}
