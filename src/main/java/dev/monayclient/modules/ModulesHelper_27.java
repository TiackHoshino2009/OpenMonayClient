package dev.monayclient.modules;

import java.util.Comparator;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

final class ModulesHelper_27 {
   static boolean fn_1(MinecraftClient var0, BlockPos var1) {
      BlockState var2 = var0.world.getBlockState(var1);
      return var2.isOf(Blocks.OBSIDIAN) || var2.isOf(Blocks.BEDROCK);
   }

   static boolean fn_2(MinecraftClient var0, BlockPos var1) {
      return var0.world.isAir(var1.up()) && var0.world.getOtherEntities(null, new Box(var1.up()).stretch(0.0, 1.0, 0.0)).isEmpty();
   }

   static boolean fn_3(ActivateKeyGroup var0, MinecraftClient var1, Vec3d var2, LivingEntity var3) {
      if (!var0.flag("DamageCheck")) {
         return true;
      }

      if (var3 != null && ModulesHelper_32.fn_21(var2, var3) < var0.val("MinDamage")) {
         return false;
      }

      double var4 = ModulesHelper_32.fn_21(var2, var1.player);
      return var4 <= var0.val("MaxSelfDamage") && (var1.player.isCreative() || var4 < var1.player.getHealth() + var1.player.getAbsorptionAmount());
   }

   static BlockPos fn_4(ActivateKeyGroup var0, MinecraftClient var1, LivingEntity var2) {
      BlockPos var3 = var2.getBlockPos();
      double var4 = Double.NEGATIVE_INFINITY;
      BlockPos var6 = null;

      for (BlockPos var8 : BlockPos.iterateOutwards(var3, 2, 1, 2)) {
         if (var8.getY() <= var3.getY() && ModulesHelper_32.fn_11(var1, var8) && fn_2(var1, var8)) {
            boolean var9 = fn_1(var1, var8);
            if ((var9 || var0.field_3 != AntiActionHitSelectEnum.CrystalAura || var0.flag("BuildBase"))
               && (var9 ? ModulesHelper_32.fn_12(var1, var8) != null : ModulesHelper_32.fn_14(var1, var8, false) != null)) {
               Vec3d var10 = Vec3d.ofBottomCenter(var8.up());
               double var11 = (var9 ? 1 : 0) - var2.getEntityPos().distanceTo(var10) + 0.45 * var1.player.getEntityPos().distanceTo(var10);
               if (!(var11 <= var4) && fn_3(var0, var1, var10, var2)) {
                  var4 = var11;
                  var6 = var8.toImmutable();
               }
            }
         }
      }

      return var6;
   }

   static boolean fn_5(ActivateKeyGroup var0, MinecraftClient var1, EndCrystalEntity var2, LivingEntity var3) {
      if (!RangeGroup.fn_19(var2, var1.player.age) || !ModulesHelper_32.fn_3(var1, var2, var0.val("Range")) || !fn_3(var0, var1, var2.getEntityPos(), var3)) {
         return false;
      }

      if (var0.field_3 == AntiActionHitSelectEnum.AutoHitCrystal && var0.flag("PerfectTiming") && var3 != null && var3.hurtTime > var0.num("HurtWindow")) {
         return false;
      }

      int var4 = var1.player.getInventory().getSelectedSlot();
      if ((var0.field_3 == AntiActionHitSelectEnum.AutoObbyCrystal || var0.field_3 == AntiActionHitSelectEnum.CrystalAura)
         && var0.choice("BreakMode") == ManualAttackEnum.SwapAttack) {
         ModulesHelper_32.fn_17(var1, ModulesHelper_32.fn_15(var1, var0x -> var0x.isIn(ItemTags.SWORDS)));
      }

      try {
         return ModulesHelper_32.fn_20(var1, var0, var2);
      } finally {
         if (var0.flag("Swap back")) {
            ModulesHelper_32.fn_17(var1, var4);
         }
      }
   }

   static void fn_6(MinecraftClient var0, ActivateKeyGroup var1) {
      ClientPlayerEntity var2 = var0.player;
      BlockHitResult var3 = ModulesHelper_32.fn_7(var0);
      Entity var4 = var0.crosshairTarget instanceof EntityHitResult var5 ? var5.getEntity() : null;
      boolean var9 = var1.field_3 == AntiActionHitSelectEnum.CrystalAura;
      if (!var9 || (!var1.flag("Require mouse down") || var0.options.useKey.isPressed()) && !var2.isSneaking()) {
         if (var9
            || var1.field_7 != 0
            || var0.options.useKey.isPressed()
               && (
                  var2.getMainHandStack().isOf(Items.END_CRYSTAL)
                     || var1.field_3 == AntiActionHitSelectEnum.AutoObbyCrystal && var2.getMainHandStack().isOf(Items.OBSIDIAN)
               )) {
            if (var1.field_7 != 0 || !var1.flag("RequireTarget") || var3 != null || var4 != null) {
               LivingEntity var10 = null;
               if (var1.field_11 >= 0
                  && var0.world.getEntityById(var1.field_11) instanceof LivingEntity var7
                  && ModulesHelper_32.fn_4(var0, var7, var1.flag("Players only"))
                  && var2.canSee(var7)
                  && var2.squaredDistanceTo(var7) < 64.0
                  && (var1.field_7 != 0 || var2.age - var1.field_12 <= 14)) {
                  var10 = var7;
               }

               if (var9) {
                  if (var1.field_7 == 0) {
                     var10 = ModulesHelper_32.fn_6(
                        var0, var1.val("Range"), var1.flag("Players only"), var1.val("FOV"), (DistanceHealthEnum)var1.choice("Priority"), false
                     );
                  }

                  if (var10 == null || var2.squaredDistanceTo(var10) > var1.val("Range") * var1.val("Range")) {
                     var1.stop();
                     return;
                  }
               }

               if (var10 == null && var4 instanceof LivingEntity var11 && ModulesHelper_32.fn_4(var0, var11, var1.flag("Players only"))) {
                  var10 = var11;
               }

               if (var1.field_3 == AntiActionHitSelectEnum.AutoObbyCrystal && var10 == null) {
                  var1.stop();
               } else if (var1.field_7 == 2) {
                  EndCrystalEntity var14 = var0.world
                     .getEntitiesByClass(
                        EndCrystalEntity.class,
                        new Box(var1.field_24.up()),
                        var1x -> var1x.isAlive() && var1x.getEntityPos().squaredDistanceTo(Vec3d.ofBottomCenter(var1.field_24.up())) < 0.04
                     )
                     .stream()
                     .min(Comparator.comparingDouble(var2::squaredDistanceTo))
                     .orElse(null);
                  if (var14 != null && fn_5(var1, var0, var14, var10)) {
                     var1.stop();
                  }
               } else {
                  if (!var9 && var1.field_3 != AntiActionHitSelectEnum.AutoObbyCrystal) {
                     EndCrystalEntity var12 = var4 instanceof EndCrystalEntity var15 ? var15 : null;
                     if (var12 != null) {
                        fn_5(var1, var0, var12, var10);
                        return;
                     }

                     if (var1.field_3 == AntiActionHitSelectEnum.AutoHitCrystal) {
                        return;
                     }
                  }

                  int var13 = ModulesHelper_32.fn_16(var0, Items.END_CRYSTAL);
                  if (var13 < 0) {
                     var1.stop();
                  } else {
                     if (var1.field_7 == 0) {
                        if (var1.field_3 == AntiActionHitSelectEnum.AutoCrystal) {
                           if (var3 == null || !fn_1(var0, var3.getBlockPos())) {
                              return;
                           }

                           var1.field_24 = var3.getBlockPos();
                        } else {
                           if (var2.age % 2 != 0) {
                              return;
                           }

                           var1.field_24 = fn_4(var1, var0, var10);
                           if (var1.field_24 == null) {
                              return;
                           }

                           var1.field_11 = var10.getId();
                        }

                        var1.field_8 = var2.age + Math.max(22, var1.num("Delay (ticks)") * 3 + 8);
                        var1.field_7 = 1;
                        if (!fn_1(var0, var1.field_24)) {
                           if (!ModulesHelper_32.fn_19(var0, var1, var1.field_24, Items.OBSIDIAN)) {
                              var1.stop();
                           }

                           return;
                        }
                     }

                     if (fn_1(var0, var1.field_24)) {
                        if (fn_2(var0, var1.field_24) && fn_3(var1, var0, Vec3d.ofBottomCenter(var1.field_24.up()), var10)) {
                           BlockHitResult var16 = ModulesHelper_32.fn_12(var0, var1.field_24);
                           if (var16 == null) {
                              var1.stop();
                           } else {
                              if (!ModulesHelper_32.fn_18(var0, var1, var13, var16)
                                 || var1.field_3 != AntiActionHitSelectEnum.AutoCrystal && var1.choice("BreakMode") == ManualAttackEnum.Manual) {
                                 var1.stop();
                              } else {
                                 var1.field_7 = 2;
                              }
                           }
                        } else {
                           var1.stop();
                        }
                     }
                  }
               }
            }
         }
      } else {
         var1.stop();
      }
   }
}
