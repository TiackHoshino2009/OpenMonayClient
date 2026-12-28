package dev.monayclient.modules;

import dev.monayclient.gui.GuiManager;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import net.minecraft.block.AbstractRailBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

final class ModulesHelper_19 {
   static final int field_1 = 7;
   static final int field_2 = 8;
   static final int field_3 = 9;
   static final int field_4 = 10;

   static boolean fn_1(MinecraftClient var0, BlockHitResult var1) {
      if (var0.player.getMainHandStack().getItem() instanceof BlockItem && var1 == null && !RangeGroup.fn_17(var0)) {
         ClientPlayerEntity var2 = var0.player;
         Vec3d var3 = var2.getEyePos();
         double var4 = var2.getBlockInteractionRange();
         if (var0.crosshairTarget instanceof EntityHitResult var22) {
            if (ActivateKeyGroup.fn_15(AntiActionHitSelectEnum.GhostPlace) && var22.getEntity() instanceof LivingEntity var24) {
               ActivateKeyGroup var25 = ActivateKeyGroup.fn_14(AntiActionHitSelectEnum.GhostPlace);
               if (ModulesHelper_32.fn_4(var0, var24, var25.flag("Players only")) && (!var25.flag("SneakOnly") || var2.isSneaking())) {
                  BlockHitResult var26 = ModulesHelper_32.fn_9(var0, var3, var3.add(var2.getRotationVec(1.0F).multiply(var4)), false);
                  if (var26.getType() == Type.BLOCK && !(var22.getPos().squaredDistanceTo(var3) > var26.getPos().squaredDistanceTo(var3))) {
                     var25.field_4 = var2;
                     var25.field_5 = var0.world;
                     return ModulesHelper_32.fn_18(var0, var25, var2.getInventory().getSelectedSlot(), var26);
                  } else {
                     return false;
                  }
               } else {
                  return false;
               }
            } else {
               return false;
            }
         } else {
            if (!ActivateKeyGroup.fn_15(AntiActionHitSelectEnum.BlockHelper)) {
               return false;
            }

            ActivateKeyGroup var6 = ActivateKeyGroup.fn_14(AntiActionHitSelectEnum.BlockHelper);
            if (var6.flag("SneakOnly") && !var2.isSneaking()) {
               return false;
            }

            double var23 = var6.val("EdgeTolerance");
            BlockHitResult var9 = null;
            HashSet var10 = new HashSet();
            Vec3d var11 = var2.getRotationVec(1.0F);

            for (double var12 = 0.5; var12 <= var4; var12 += 0.45) {
               Vec3d var14 = var3.add(var11.multiply(var12));

               for (BlockPos var16 : BlockPos.iterateOutwards(BlockPos.ofFloored(var14), 1, 1, 1)) {
                  if (var10.add(var16.toImmutable()) && var0.world.getBlockState(var16).isSolidBlock(var0.world, var16)) {
                     Vec3d var17 = Vec3d.ofCenter(var16);
                     Vec3d var18 = ModulesHelper_32.fn_2(new Box(var16), var3.add(var11.multiply(var17.subtract(var3).dotProduct(var11))));
                     BlockHitResult var19 = ModulesHelper_32.fn_9(var0, var3, var18.lerp(var17, 0.03), false);
                     if (ModulesHelper_32.fn_13(var0, var19, var16)) {
                        double var20 = var19.getPos().subtract(var3).crossProduct(var11).length();
                        if (var20 < var23 && var0.world.getBlockState(ModulesHelper_32.fn_8(var0, var19)).isReplaceable()) {
                           var23 = var20;
                           var9 = var19;
                        }
                     }
                  }
               }
            }

            if (var9 == null) {
               return false;
            }

            var6.field_4 = var2;
            var6.field_5 = var0.world;
            return ModulesHelper_32.fn_18(var0, var6, var2.getInventory().getSelectedSlot(), var9);
         }
      } else {
         return false;
      }
   }

   static int fn_2(ActivateKeyGroup var0, MinecraftClient var1, BlockPos var2) {
      return switch ((GlowstoneObsidianEnum)var0.choice("CoverBlock")) {
         case Glowstone -> ModulesHelper_32.fn_16(var1, Items.GLOWSTONE);
         case Obsidian -> ModulesHelper_32.fn_16(var1, Items.OBSIDIAN);
         case Stone -> ModulesHelper_32.fn_16(var1, Items.STONE);
         case AnySolid -> ModulesHelper_32.fn_15(
            var1,
            var2x -> var2x.getItem() instanceof BlockItem var3
               && var3.getBlock() != Blocks.RESPAWN_ANCHOR
               && var3.getBlock() != Blocks.TNT
               && !var3.getBlock().getDefaultState().hasBlockEntity()
               && var3.getBlock().getDefaultState().isSolidBlock(var1.world, var2)
         );
      };
   }

   static boolean fn_3(ActivateKeyGroup var0, MinecraftClient var1, BlockPos var2) {
      int var3 = fn_2(var0, var1, var2);
      ClientPlayerEntity var4 = var1.player;
      BlockPos var5 = var4.getBlockPos();
      Vec3d var6 = Vec3d.ofCenter(var2).subtract(var4.getEntityPos());

      for (double var10 : new double[]{0.75, 0.6, 0.5, 0.35}) {
         BlockPos var12 = BlockPos.ofFloored(var4.getEntityPos().add(var6.multiply(var10))).withY(var5.getY());
         if (!var12.equals(var2) && !new Box(var12).intersects(var4.getBoundingBox())) {
            if (fn_4(var1, var12)) {
               var0.field_25 = var12;
               return true;
            }

            BlockHitResult var13 = ModulesHelper_32.fn_14(var1, var12, false);
            if (var13 != null && var3 >= 0 && ModulesHelper_32.fn_18(var1, var0, var3, var13)) {
               var0.field_25 = var12;
               return true;
            }
         }
      }

      return false;
   }

   static boolean fn_4(MinecraftClient var0, BlockPos var1) {
      BlockState var2 = var0.world.getBlockState(var1);
      return !var2.isOf(Blocks.RESPAWN_ANCHOR) && !var2.isOf(Blocks.TNT) && var2.isFullCube(var0.world, var1);
   }

   static boolean fn_5(MinecraftClient var0, BlockPos var1, BlockPos var2) {
      if (var2 != null && fn_4(var0, var2)) {
         Vec3d var3 = var0.player.getEntityPos().add(0.0, 0.1, 0.0);
         return new Box(var2).raycast(var3, Vec3d.ofCenter(var1)).isPresent();
      } else {
         return false;
      }
   }

   static boolean fn_6(MinecraftClient var0, BlockPos var1) {
      return var1 != null && var0.world.getBlockState(var1).isOf(Blocks.RESPAWN_ANCHOR);
   }

   static BlockPos fn_7(MinecraftClient var0, BlockPos var1, boolean var2) {
      ArrayList<BlockPos> var3 = new ArrayList<>();

      for (BlockPos var5 : BlockPos.iterateOutwards(var1, 1, 1, 1)) {
         BlockPos var6 = var5.toImmutable();
         if (ModulesHelper_32.fn_11(var0, var6)
            && (fn_6(var0, var6) ? ModulesHelper_32.fn_12(var0, var6) != null : !var2 && ModulesHelper_32.fn_14(var0, var6, false) != null)) {
            var3.add(var6);
         }
      }

      var3.sort(
         Comparator.comparingDouble(
            var2x -> (fn_6(var0, var2x) ? 0 : 50) + var2x.getSquaredDistance(var1) * 4.0 + var2x.getSquaredDistance(var0.player.getEntityPos())
         )
      );
      return var3.isEmpty() ? null : (BlockPos)var3.getFirst();
   }

   static BlockPos fn_8(MinecraftClient var0, ActivateKeyGroup var1, boolean var2) {
      EnderPearlEntity var3 = ModulesHelper_32.fn_22(var0, var1);
      if (var3 == null) {
         return null;
      }

      BlockPos var4 = ModulesHelper_32.fn_23(var0, var3);
      if (var4 != null && ModulesHelper_32.fn_11(var0, var4)) {
         var4 = var2 ? var4 : fn_7(var0, var4, var1.flag("OnlyExisting"));
         if (var4 != null) {
            var1.field_10 = var3.getId();
         }

         return var4;
      } else {
         return null;
      }
   }

   static BlockPos fn_9(MinecraftClient var0, ActivateKeyGroup var1, boolean var2) {
      if (var1.field_3 == AntiActionHitSelectEnum.AnchorPearlCatch) {
         return fn_8(var0, var1, false);
      }

      if (var1.field_3 != AntiActionHitSelectEnum.AutoAnchor) {
         if (!var2) {
            return null;
         } else {
            BlockHitResult var8 = var1.field_20 != null ? var1.field_20 : ModulesHelper_32.fn_7(var0);
            if (var8 == null || !ModulesHelper_32.fn_13(var0, var8, var8.getBlockPos())) {
               return null;
            } else if (fn_6(var0, var8.getBlockPos())) {
               return var8.getBlockPos();
            } else {
               return !var1.flag("OnlyExisting") && var1.field_3 != AntiActionHitSelectEnum.AnchorExploder ? ModulesHelper_32.fn_8(var0, var8) : null;
            }
         }
      } else if (!var0.player.isSneaking() && (var2 || !var1.field_19 && !ActivateKeyGroup.fn_1())) {
         if (var2 || var0.options.useKey.isPressed() && var0.player.getMainHandStack().isOf(Items.RESPAWN_ANCHOR)) {
            if (var2 && var1.field_20 != null && ModulesHelper_32.fn_13(var0, var1.field_20, var1.field_20.getBlockPos())) {
               BlockPos var3 = var1.field_20.getBlockPos();
               if (fn_6(var0, var3)) {
                  return var3;
               }

               if (!var1.flag("OnlyExisting") && var0.player.getMainHandStack().isOf(Items.RESPAWN_ANCHOR)) {
                  return ModulesHelper_32.fn_8(var0, var1.field_20);
               }
            }

            LivingEntity var7 = var0.crosshairTarget instanceof EntityHitResult var5
                  && var5.getEntity() instanceof LivingEntity var4
                  && ModulesHelper_32.fn_4(var0, var4, var1.flag("Players only"))
                  && ModulesHelper_32.fn_3(var0, var4, var1.val("Range"))
               ? var4
               : null;
            if (var7 == null) {
               var1.field_10 = -1;
               return null;
            }

            if (!var2 && !var1.flag("Require mouse down") && var1.field_10 == var7.getId()) {
               return null;
            }

            BlockPos var9 = fn_7(var0, var7.getBlockPos(), var1.flag("OnlyExisting"));
            if (var9 != null) {
               var1.field_10 = var7.getId();
            }

            return var9;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   static boolean fn_10(MinecraftClient var0, ActivateKeyGroup var1, BlockPos var2) {
      double var3 = var1.field_3 == AntiActionHitSelectEnum.SafeAnchorV1 ? var1.val("MinCoverDistance") : 2.0;
      return Vec3d.ofCenter(var2).subtract(var0.player.getEntityPos()).horizontalLength() >= var3
         && (
            var1.field_3 != AntiActionHitSelectEnum.SafeAnchorV1
               || Vec3d.ofCenter(var2).subtract(var0.player.getEntityPos()).horizontalLength() <= var1.val("Range")
         );
   }

   static boolean fn_11(MinecraftClient var0, BlockPos var1, BlockPos var2) {
      return !var2.equals(var1) && !new Box(var2).intersects(var0.player.getBoundingBox())
         ? new Box(var2).contract(0.025).raycast(var0.player.getEntityPos().add(0.0, 0.1, 0.0), Vec3d.ofCenter(var1)).isPresent()
         : false;
   }

   static boolean fn_12(MinecraftClient var0, ActivateKeyGroup var1, BlockPos var2, boolean var3, boolean var4) {
      int var5 = var3 ? 1 : 0;
      if (var4) {
         int var6 = fn_2(var1, var0, var2);
         if (var6 < 0) {
            return false;
         }

         if (var0.player.getInventory().getStack(var6).isOf(Items.GLOWSTONE)) {
            var5++;
         }
      }

      if (var0.player.isCreative()) {
         var5 = Math.min(var5, 1);
      }

      for (int var8 = 0; var8 < 9 && var5 > 0; var8++) {
         ItemStack var7 = var0.player.getInventory().getStack(var8);
         if (var7.isOf(Items.GLOWSTONE)) {
            var5 -= var7.getCount();
         }
      }

      return var5 <= 0;
   }

   static BlockPos fn_13(MinecraftClient var0, ActivateKeyGroup var1, BlockPos var2, boolean var3) {
      if (!fn_10(var0, var1, var2)) {
         return null;
      }

      Vec3d var4 = var0.player.getEntityPos();
      BlockPos var5 = null;
      BlockPos var6 = null;

      for (int var7 = 39; var7 >= 1; var7--) {
         BlockPos var8 = BlockPos.ofFloored(var4.add(0.0, 0.1, 0.0).lerp(Vec3d.ofCenter(var2), var7 / 40.0));
         if (!var8.equals(var6)) {
            var6 = var8;
            if (fn_11(var0, var2, var8)) {
               if (fn_4(var0, var8)) {
                  return fn_12(var0, var1, var2, var3, false) ? var8 : null;
               }

               if (var5 == null && ModulesHelper_32.fn_14(var0, var8, false) != null) {
                  var5 = var8;
               }
            }
         }
      }

      return var5 != null && fn_12(var0, var1, var2, var3, true) ? var5 : null;
   }

   static void fn_14(ActivateKeyGroup var0, String var1, String var2) {
      if (var0.field_3 != AntiActionHitSelectEnum.AnchorPearlCatch) {
         var0.field_4.sendMessage(Text.literal(GuiManager.fn_3(var1, var2)), true);
      }

      var0.stop();
   }

   static boolean fn_15(MinecraftClient var0, ActivateKeyGroup var1, BlockPos var2) {
      BlockPos var3 = var1.field_25 = fn_13(var0, var1, var2, false);
      if (var3 != null && !fn_4(var0, var3)) {
         BlockHitResult var4 = ModulesHelper_32.fn_14(var0, var3, false);
         int var5 = fn_2(var1, var0, var2);
         if (var4 == null || var5 < 0 || !ModulesHelper_32.fn_8(var0, var4).equals(var3)) {
            return false;
         } else if (!ModulesHelper_32.fn_18(var0, var1, var5, var4)) {
            var1.stop();
            return true;
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   static void fn_16(MinecraftClient var0, ActivateKeyGroup var1) {
      if (!var1.field_15) {
         var1.stop();
      } else if (var1.field_7 == 7) {
         if (var0.crosshairTarget instanceof EntityHitResult var5 && var5.getEntity() instanceof EndCrystalEntity var8) {
            if (ModulesHelper_32.fn_3(var0, var8, var1.val("Range"))
               && ModulesHelper_27.fn_3(var1, var0, var8.getEntityPos(), null)
               && RangeGroup.fn_19(var8, var0.player.age)
               && ModulesHelper_32.fn_20(var0, var1, var8)) {
               var1.field_10 = var8.getId();
               var1.field_7 = 9;
            }
         } else {
            BlockHitResult var6 = ModulesHelper_32.fn_7(var0);
            if (var6 != null) {
               BlockPos var7 = var6.getBlockPos();
               if (ModulesHelper_27.fn_1(var0, var7)
                  && ModulesHelper_32.fn_11(var0, var7)
                  && ModulesHelper_27.fn_2(var0, var7)
                  && ModulesHelper_27.fn_3(var1, var0, Vec3d.ofBottomCenter(var7.up()), null)) {
                  if (!ModulesHelper_32.fn_18(var0, var1, ModulesHelper_32.fn_16(var0, Items.END_CRYSTAL), var6)) {
                     var1.stop();
                  } else {
                     var1.field_24 = var7.toImmutable();
                     var1.field_7 = 8;
                     var1.field_6 = var0.player.age + var1.num("BreakDelay");
                  }
               }
            }
         }
      } else if (var1.field_7 == 9) {
         if (var0.world.getEntityById(var1.field_10) == null) {
            var1.stop();
         }
      } else {
         Vec3d var2 = Vec3d.ofBottomCenter(var1.field_24.up());
         Iterator var3 = var0.world
            .getEntitiesByClass(
               EndCrystalEntity.class, new Box(var1.field_24.up()), var1x -> var1x.isAlive() && var1x.getEntityPos().squaredDistanceTo(var2) < 0.04
            )
            .iterator();
         if (var3.hasNext()) {
            EndCrystalEntity var4 = (EndCrystalEntity)var3.next();
            if (var0.world.getEntityById(var4.getId()) == var4
               && ModulesHelper_27.fn_3(var1, var0, var4.getEntityPos(), null)
               && RangeGroup.fn_19(var4, var0.player.age)
               && ModulesHelper_32.fn_20(var0, var1, var4)) {
               var1.field_10 = var4.getId();
               var1.field_7 = 9;
            } else {
               var1.stop();
            }
         }
      }
   }

   static void fn_17(ActivateKeyGroup var0, MinecraftClient var1, boolean var2) {
      ClientPlayerEntity var3 = var1.player;
      if (var0.field_3 == AntiActionHitSelectEnum.AnchorHitCrystal) {
         if (var0.field_7 == 7 || var0.field_7 == 8 || var0.field_7 == 9) {
            fn_16(var1, var0);
            return;
         }

         if (var0.field_7 != 0 && !var0.field_15) {
            var0.stop();
            return;
         }
      }

      SingleSafeEnum var4 = var0.field_3 == AntiActionHitSelectEnum.DoubleAnchor
         ? SingleSafeEnum.Double
         : (var0.field_3 == AntiActionHitSelectEnum.AnchorMacroV1 ? (SingleSafeEnum)var0.choice("AnchorMode") : SingleSafeEnum.Single);
      boolean var5 = var0.field_3 == AntiActionHitSelectEnum.SafeAnchorV1
         || var0.flag("PlaceCover")
         || var4 == SingleSafeEnum.Safe
         || var4 == SingleSafeEnum.DoubleSafe;
      if (var0.field_7 == 0) {
         var0.field_24 = fn_9(var1, var0, var2);
         if (var0.field_24 == null) {
            var0.field_17 = false;
            return;
         }

         var0.field_26 = var2
            && var0.field_20 != null
            && var0.field_20.getBlockPos().equals(var0.field_24)
            && var3.getMainHandStack().isOf(Items.TOTEM_OF_UNDYING)
            && fn_6(var1, var0.field_24)
            && (Integer)var1.world.getBlockState(var0.field_24).get(RespawnAnchorBlock.CHARGES) > 0;
         var0.field_19 = var0.field_19 | var1.options.useKey.isPressed();
         var0.field_9 = !var0.field_17 && var4 != SingleSafeEnum.Double && var4 != SingleSafeEnum.DoubleSafe ? 1 : 2;
         var0.field_7 = 1;
         var0.field_8 = var3.age
            + Math.max(50, 10 * var0.num("Delay (ticks)"))
            + var0.field_9 * (var0.num("GlowstoneDelay") + var0.num("SwitchDelay") + var0.num("ExplodeDelay"));
      }

      BlockPos var6 = var0.field_24;
      if (!ModulesHelper_32.fn_11(var1, var6)
         || var0.field_3 == AntiActionHitSelectEnum.SafeAnchorV1 && Vec3d.ofCenter(var6).subtract(var3.getEntityPos()).horizontalLength() > var0.val("Range")) {
         var0.stop();
      } else if (var0.field_7 == 6) {
         if (!fn_6(var1, var6)) {
            if (var0.field_3 == AntiActionHitSelectEnum.AnchorHitCrystal) {
               var0.field_7 = 7;
               var0.field_6 = var3.age + var0.num("PlaceDelay");
               var0.field_8 = var3.age + var0.num("ComboTimeout");
            } else if (var0.field_9 > 0) {
               var0.field_7 = 5;
            } else {
               var0.stop();
            }
         }
      } else {
         if (var0.field_7 == 5) {
            if (fn_6(var1, var6)) {
               var0.stop();
               return;
            }

            if (var0.flag("OnlyExisting")) {
               var0.stop();
               return;
            }

            if (ModulesHelper_32.fn_14(var1, var6, false) == null) {
               BlockPos var7 = fn_7(var1, var6, false);
               if (var7 == null) {
                  var0.stop();
                  return;
               }

               var6 = var7;
               var0.field_24 = var7;
            }

            var0.field_25 = null;
            var0.field_7 = 1;
         }

         if (var0.field_7 == 1) {
            var0.field_27 = !fn_6(var1, var6);
            if (var0.field_27) {
               if (!ModulesHelper_32.fn_19(var1, var0, var6, Items.RESPAWN_ANCHOR)) {
                  var0.stop();
                  return;
               }

               if (var0.field_3 == AntiActionHitSelectEnum.AnchorPlacer) {
                  var0.stop();
                  return;
               }

               var0.field_6 = Math.max(var0.field_6, var3.age + var0.num("GlowstoneDelay"));
               var0.field_7 = 2;
               return;
            }

            if (var0.field_3 == AntiActionHitSelectEnum.AnchorPlacer || var0.flag("OnlyOwn")) {
               var0.stop();
               return;
            }

            var0.field_7 = 2;
            if (var0.num("GlowstoneDelay") > 0) {
               var0.field_6 = var3.age + var0.num("GlowstoneDelay");
               return;
            }
         }

         if (!fn_6(var1, var6)) {
            var0.stop();
         } else {
            boolean var12 = (Integer)var1.world.getBlockState(var6).get(RespawnAnchorBlock.CHARGES) > 0;
            if (var0.field_7 == 2) {
               if (!var12) {
                  BlockHitResult var13 = ModulesHelper_32.fn_12(var1, var6);
                  if (var13 != null
                     && var0.field_3 != AntiActionHitSelectEnum.AnchorExploder
                     && ModulesHelper_32.fn_18(var1, var0, ModulesHelper_32.fn_16(var1, Items.GLOWSTONE), var13)) {
                     var0.field_7 = 3;
                     return;
                  }

                  var0.stop();
                  return;
               }

               var0.field_7 = 3;
            }

            if (!var12) {
               fn_14(var0, "Charge not confirmed", "Neo chưa nhận điện tích");
            } else if (var0.flag("OnlyCharge")) {
               var0.stop();
            } else {
               if (var0.field_7 == 3) {
                  var0.field_7 = 4;
                  if (var5 && fn_15(var1, var0, var6)) {
                     return;
                  }
               }

               if (var0.field_7 == 4 || var0.field_7 == 10) {
                  if (var5 && var0.flag("RequireCover") && !fn_5(var1, var6, var0.field_25)) {
                     fn_14(var0, "Cover required", "Đã bật yêu cầu khối che");
                  } else {
                     BlockHitResult var8 = ModulesHelper_32.fn_12(var1, var6);
                     if (var8 == null) {
                        fn_14(var0, "No visible anchor face", "Không thấy mặt neo trong tầm");
                     } else if (var0.field_3 != AntiActionHitSelectEnum.AnchorExploder && !var0.field_26 && !var0.flag("Activate charged anchor")) {
                        fn_14(var0, "Aim at anchor and use again with a totem", "Cầm vật tổ và bấm dùng lần nữa vào neo");
                     } else if (var12
                        && !var3.isSneaking()
                        && var1.world.getRegistryKey() != World.NETHER
                        && (!var0.flag("CheckLoot") || var1.world.getEntitiesByClass(ItemEntity.class, new Box(var6).expand(2.0), Entity::isAlive).isEmpty())) {
                        PlayerInventory var9 = var3.getInventory();
                        int var10 = var0.num("ExplodeSlot") - 1;
                        if (var10 < 0 || !var9.getStack(var10).isOf(Items.TOTEM_OF_UNDYING)) {
                           int var11 = var9.getStack(5).isOf(Items.TOTEM_OF_UNDYING) ? 5 : ModulesHelper_32.fn_16(var1, Items.TOTEM_OF_UNDYING);
                           if (var11 >= 0) {
                              var10 = var11;
                           }
                        }

                        if (var3.getOffHandStack().isOf(Items.GLOWSTONE)) {
                           fn_14(var0, "Remove glowstone from your offhand", "Bỏ đá phát sáng khỏi tay phụ trước khi kích nổ");
                        } else {
                           if (var10 < 0) {
                              var10 = ModulesHelper_32.fn_15(var1, var0x -> !var0x.isOf(Items.GLOWSTONE) && !(var0x.getItem() instanceof BlockItem));
                           }

                           if (var10 >= 0
                              && !var9.getStack(var10).isOf(Items.GLOWSTONE)
                              && (
                                 !var0.flag("RequireTotem")
                                    || var3.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)
                                    || var9.getStack(var10).isOf(Items.TOTEM_OF_UNDYING)
                              )) {
                              if (var0.field_7 == 4) {
                                 var0.field_13 = -1;
                                 var0.field_14 = var10;
                                 var0.field_7 = 10;
                                 var0.field_8 = Math.max(var0.field_8, var3.age + var0.num("SwitchDelay") + var0.num("ExplodeDelay") + 30);
                                 if (var0.num("SwitchDelay") > 0) {
                                    var0.field_6 = var3.age + var0.num("SwitchDelay");
                                    return;
                                 }
                              }

                              if (var0.field_14 != var10) {
                                 var0.stop();
                              } else if (var9.getSelectedSlot() == var10 && var0.num("ExplodeDelay") > 0 && var0.field_13 < 0) {
                                 var0.field_13 = var10;
                                 var0.field_6 = var3.age + var0.num("ExplodeDelay");
                              } else {
                                 if (var9.getSelectedSlot() != var10) {
                                    var0.field_13 = var10;
                                    var0.field_23.select(var1, var10, var0.flag("Swap back"));
                                    if (var0.field_3 != AntiActionHitSelectEnum.SafeAnchorV1 || !var0.flag("QuickAnchor") || var0.num("Delay (ticks)") != 0) {
                                       var0.field_6 = var3.age + Math.max(1, var0.num("ExplodeDelay"));
                                       return;
                                    }

                                    if (var9.getSelectedSlot() != var10 || !var3.getMainHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
                                       var0.field_6 = var3.age + 1;
                                       return;
                                    }
                                 }

                                 if (ModulesHelper_32.fn_18(var1, var0, var10, var8)) {
                                    var0.field_9--;
                                    var0.field_7 = 6;
                                 } else {
                                    var0.stop();
                                 }
                              }
                           } else {
                              fn_14(var0, "Need a totem before activation", "Cần vật tổ để kích nổ");
                           }
                        }
                     } else {
                        fn_14(var0, "Check cover, nearby drops and dimension", "Kiểm tra khối che, đồ rơi và chiều không gian");
                     }
                  }
               }
            }
         }
      }
   }

   static void fn_18(ActivateKeyGroup var0, MinecraftClient var1, boolean var2) {
      if (var0.field_7 == 0) {
         if (var0.field_3 == AntiActionHitSelectEnum.CartPearlCatch) {
            var0.field_24 = fn_8(var1, var0, true);
         } else {
            BlockHitResult var3 = ModulesHelper_32.fn_7(var1);
            if (!var2 || var3 == null) {
               return;
            }

            var0.field_24 = var1.world.getBlockState(var3.getBlockPos()).getBlock() instanceof AbstractRailBlock
               ? var3.getBlockPos()
               : ModulesHelper_32.fn_8(var1, var3);
         }

         if (!ModulesHelper_32.fn_11(var1, var0.field_24) || ModulesHelper_32.fn_16(var1, Items.TNT_MINECART) < 0) {
            return;
         }

         var0.field_8 = var1.player.age + 30;
         var0.field_7 = 1;
         if (!(var1.world.getBlockState(var0.field_24).getBlock() instanceof AbstractRailBlock)) {
            if (!ModulesHelper_32.fn_19(var1, var0, var0.field_24, Items.RAIL)) {
               var0.stop();
            }

            return;
         }
      }

      if (var1.world.getBlockState(var0.field_24).getBlock() instanceof AbstractRailBlock) {
         BlockHitResult var4 = ModulesHelper_32.fn_12(var1, var0.field_24);
         if (var4 != null && var1.world.isSpaceEmpty(new Box(var0.field_24))) {
            ModulesHelper_32.fn_18(var1, var0, ModulesHelper_32.fn_16(var1, Items.TNT_MINECART), var4);
         }

         var0.stop();
      }
   }
}
