package dev.monayclient.modules;

import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

final class ModulesHelper_18 {
   static final int field_1 = 1;
   static final int field_2 = 2;
   static final int field_3 = 3;
   static final int field_4 = 4;
   static final int field_5 = 5;
   LivingEntity field_6;
   int field_7 = -1;
   int field_8;
   int field_9;
   int field_10;
   int field_11;
   float field_12;
   boolean field_13;

   void clear() {
      this.field_6 = null;
      this.field_7 = -1;
      this.field_13 = false;
      this.field_9 = -1;
      this.field_10 = 0;
   }

   boolean untouched(ActivateKeyGroup var1) {
      return this.field_7 < 0 || var1.field_23.controls(this.field_7) || var1.field_4.getInventory().getSelectedSlot() == this.field_7;
   }

   static boolean fn_1(AntiActionHitSelectEnum var0) {
      return ActivateKeyGroup.fn_15(var0) && ActivateKeyGroup.fn_14(var0).field_7 != 0;
   }

   static boolean fn_2() {
      return fn_1(AntiActionHitSelectEnum.AutoDTap)
         || fn_1(AntiActionHitSelectEnum.AutoHitCrystalV2)
         || fn_1(AntiActionHitSelectEnum.AutoCrystalV2)
         || fn_1(AntiActionHitSelectEnum.CrystalMacro);
   }

   static boolean fn_3(ActivateKeyGroup var0) {
      return switch (var0.field_3) {
         case AutoCrystal -> ActivateKeyGroup.fn_15(AntiActionHitSelectEnum.AutoCrystalV2) || fn_2();
         case AutoHitCrystal -> ActivateKeyGroup.fn_15(AntiActionHitSelectEnum.AutoHitCrystalV2) || fn_2();
         case AutoObbyCrystal -> fn_2() || fn_1(AntiActionHitSelectEnum.CrystalAura);
         case CrystalAura -> fn_2()
            || fn_1(AntiActionHitSelectEnum.AutoObbyCrystal)
            || fn_1(AntiActionHitSelectEnum.AutoCrystal)
            || fn_1(AntiActionHitSelectEnum.AutoHitCrystal);
         case AutoDTap -> ActivateKeyGroup.fn_1();
         case AutoHitCrystalV2 -> ActivateKeyGroup.fn_1() || fn_1(AntiActionHitSelectEnum.AutoDTap);
         case AutoCrystalV2 -> ActivateKeyGroup.fn_1()
            || fn_1(AntiActionHitSelectEnum.AutoDTap)
            || fn_1(AntiActionHitSelectEnum.AutoHitCrystalV2)
            || fn_1(AntiActionHitSelectEnum.CrystalMacro);
         case CrystalMacro -> ActivateKeyGroup.fn_1()
            || fn_1(AntiActionHitSelectEnum.AutoDTap)
            || fn_1(AntiActionHitSelectEnum.AutoHitCrystalV2)
            || fn_1(AntiActionHitSelectEnum.AutoCrystalV2);
         default -> false;
      };
   }

   static void fn_4(MinecraftClient var0, LivingEntity var1) {
      if ((ActivateKeyGroup.fn_15(AntiActionHitSelectEnum.AutoDTap) || ActivateKeyGroup.fn_15(AntiActionHitSelectEnum.AutoHitCrystalV2))
         && ActivateKeyGroup.fn_18(var0)
         && CheckTabGroup.fn_10(var0, true)
         && !ActivateKeyGroup.fn_1()
         && !ActivateKeyGroup.fn_17(var0)) {
         for (AntiActionHitSelectEnum var3 : List.of(AntiActionHitSelectEnum.AutoDTap, AntiActionHitSelectEnum.AutoHitCrystalV2)) {
            if (ActivateKeyGroup.fn_15(var3) && ActivateKeyGroup.fn_14(var3).flag("ComboOnHit") && !ActivateKeyGroup.fn_14(var3).blocked(var0)) {
               ActivateKeyGroup var4 = ActivateKeyGroup.fn_14(var3);
               if (var4.field_7 != 0) {
                  if (var4.field_28.field_6 == var1) {
                     return;
                  }

                  var4.stop();
               }

               if (ModulesHelper_32.fn_4(var0, var1, var4.flag("Players only"))
                  && (!var4.flag("Weapons only") || ModulesHelper_32.fn_1(var0.player.getMainHandStack()))
                  && (var3 != AntiActionHitSelectEnum.AutoDTap || ModulesHelper_32.fn_16(var0, Items.END_CRYSTAL) >= 0)) {
                  var4.field_4 = var0.player;
                  var4.field_5 = var0.world;
                  var4.field_7 = 1;
                  var4.field_12 = var0.player.age;
                  var4.field_8 = var4.field_12 + var4.num("HitTimeout");
                  var4.field_9 = var3 == AntiActionHitSelectEnum.AutoDTap ? var4.num("CrystalCount") : 1;
                  ModulesHelper_18 var5 = var4.field_28;
                  var5.field_6 = var1;
                  var5.field_8 = var1.hurtTime;
                  var5.field_12 = var1.getHealth();
                  var5.field_7 = var0.player.getInventory().getSelectedSlot();
                  ActivateKeyGroup var6 = ActivateKeyGroup.fn_14(AntiActionHitSelectEnum.SwapHit);
                  if (ActivateKeyGroup.fn_15(AntiActionHitSelectEnum.SwapHit)
                     && var6.field_7 == 2
                     && var6.field_4 == var0.player
                     && var6.field_14 == var5.field_7
                     && var6.flag("Swap back")
                     && var6.field_13 >= 0) {
                     var5.field_7 = var6.field_13;
                  }

                  return;
               }
            }
         }
      }
   }

   static boolean fn_5(MinecraftClient var0, BlockHitResult var1) {
      if (!CheckTabGroup.fn_10(var0, true)) {
         return false;
      }

      if (ActivateKeyGroup.fn_15(AntiActionHitSelectEnum.CrystalMacro) && !var0.player.isSneaking()) {
         ActivateKeyGroup var2 = ActivateKeyGroup.fn_14(AntiActionHitSelectEnum.CrystalMacro);
         if (var2.blocked(var0)) {
            return true;
         }

         if (var2.field_7 != 0 || var2.field_19) {
            return true;
         }

         ItemStack var3 = var0.player.getMainHandStack();
         if (var1 != null
            && ModulesHelper_32.fn_13(var0, var1, var1.getBlockPos())
            && (var3.isOf(Items.OBSIDIAN) || var3.isOf(Items.END_CRYSTAL))
            && ModulesHelper_32.fn_16(var0, Items.END_CRYSTAL) >= 0
            && !fn_3(var2)) {
            boolean var4 = ModulesHelper_27.fn_1(var0, var1.getBlockPos());
            BlockPos var5 = var4 ? var1.getBlockPos() : ModulesHelper_32.fn_8(var0, var1);
            if ((var4 || var2.flag("BuildBase") && ModulesHelper_32.fn_16(var0, Items.OBSIDIAN) >= 0 && ModulesHelper_32.fn_14(var0, var5, false) != null)
               && fn_7(var0, var2, var5)
               && ModulesHelper_27.fn_2(var0, var5)) {
               var2.field_4 = var0.player;
               var2.field_5 = var0.world;
               var2.field_24 = var5.toImmutable();
               var2.field_7 = var4 ? 2 : 5;
               var2.field_19 = !var2.flag("HoldToRepeat") && var0.options.useKey.isPressed();
               var2.field_8 = var0.player.age + 60;
               var2.field_9 = 1;
               var2.field_28.field_7 = var0.player.getInventory().getSelectedSlot();
               var2.field_28.field_10 = var0.player.age + var2.num("PlaceDelay");
               return true;
            }
         }
      }

      if (ActivateKeyGroup.fn_15(AntiActionHitSelectEnum.AutoCrystalV2)
         && var0.player.getMainHandStack().isOf(Items.END_CRYSTAL)
         && var1 != null
         && !var0.player.isSneaking()
         && ModulesHelper_27.fn_1(var0, var1.getBlockPos())
         && ModulesHelper_32.fn_16(var0, Items.END_CRYSTAL) >= 0
         && ModulesHelper_32.fn_13(var0, var1, var1.getBlockPos())) {
         ActivateKeyGroup var6 = ActivateKeyGroup.fn_14(AntiActionHitSelectEnum.AutoCrystalV2);
         if (var6.blocked(var0)) {
            return true;
         } else if (!fn_3(var6) && var6.field_7 == 0 && !var6.field_19 && (var6.field_4 != var0.player || var0.player.age >= var6.field_6)) {
            var6.field_4 = var0.player;
            var6.field_5 = var0.world;
            var6.field_7 = 2;
            var6.field_24 = var1.getBlockPos().toImmutable();
            var6.field_19 = !var6.flag("HoldToRepeat") && var0.options.useKey.isPressed();
            var6.field_8 = var0.player.age + 32;
            var6.field_9 = 1;
            var6.field_28.field_7 = var0.player.getInventory().getSelectedSlot();
            var6.field_28.field_10 = var0.player.age + var6.num("PlaceDelay");
            return true;
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   boolean fn_6(ActivateKeyGroup var1, MinecraftClient var2) {
      return var1.field_3 != AntiActionHitSelectEnum.AutoCrystalV2 && var1.field_3 != AntiActionHitSelectEnum.CrystalMacro
         ? this.field_6 != null
            && var2.world.getEntityById(this.field_6.getId()) == this.field_6
            && ModulesHelper_32.fn_4(var2, this.field_6, var1.flag("Players only"))
            && var2.player.canSee(this.field_6)
            && var2.player.distanceTo(this.field_6) <= var1.val("Range") + 2.0
         : true;
   }

   static boolean fn_7(MinecraftClient var0, ActivateKeyGroup var1, BlockPos var2) {
      Vec3d var3 = Vec3d.ofBottomCenter(var2.up());
      Vec3d var4 = var0.player.getEyePos();
      double var5 = Math.min(var0.player.getEntityInteractionRange(), var1.val("Range"));
      return ModulesHelper_32.fn_11(var0, var2)
         && var4.squaredDistanceTo(ModulesHelper_32.fn_2(new Box(var3.add(-1.0, 0.0, -1.0), var3.add(1.0, 2.0, 1.0)), var4)) <= var5 * var5;
   }

   BlockPos fn_8(ActivateKeyGroup var1, MinecraftClient var2) {
      boolean var3 = var1.flag("BuildBase") && ModulesHelper_32.fn_16(var2, Items.OBSIDIAN) >= 0;
      double var4 = Double.NEGATIVE_INFINITY;
      BlockPos var6 = null;

      for (BlockPos var8 : BlockPos.iterateOutwards(this.field_6.getBlockPos(), 2, 1, 2)) {
         if (var8.getY() <= this.field_6.getBlockY() && fn_7(var2, var1, var8) && ModulesHelper_27.fn_2(var2, var8)) {
            boolean var9 = ModulesHelper_27.fn_1(var2, var8);
            if (var9 ? ModulesHelper_32.fn_12(var2, var8) != null : var3 && ModulesHelper_32.fn_14(var2, var8, false) != null) {
               Vec3d var10 = Vec3d.ofBottomCenter(var8.up());
               double var11 = this.field_6.getEntityPos().distanceTo(var10);
               if (!(var11 > 2.65)) {
                  double var13 = (var9 ? 1.4 : 0.0) - var11 + 0.3 * var2.player.getEntityPos().distanceTo(var10);
                  if (var13 > var4 && (!var9 || ModulesHelper_27.fn_3(var1, var2, var10, this.field_6))) {
                     var6 = var8.toImmutable();
                     var4 = var13;
                  }
               }
            }
         }
      }

      return var6;
   }

   EndCrystalEntity fn_9(ActivateKeyGroup var1, MinecraftClient var2) {
      if (var1.field_3 == AntiActionHitSelectEnum.AutoHitCrystalV2) {
         return var2.crosshairTarget instanceof EntityHitResult var6
               && var6.getEntity() instanceof EndCrystalEntity var4
               && var4.isAlive()
               && var2.world.getEntityById(var4.getId()) == var4
               && var4.squaredDistanceTo(this.field_6) < 16.0
            ? var4
            : null;
      }

      Vec3d var3 = Vec3d.ofBottomCenter(var1.field_24.up());
      return (EndCrystalEntity)var2.world
         .getEntitiesByClass(
            EndCrystalEntity.class,
            new Box(var1.field_24.up()),
            var3x -> var3x.isAlive()
               && var2.world.getEntityById(var3x.getId()) == var3x
               && var3x.getEntityPos().squaredDistanceTo(var3) < 0.04
               && var3x.getId() != this.field_9
         )
         .stream()
         .findFirst()
         .orElse(null);
   }

   void tick(ActivateKeyGroup var1, MinecraftClient var2) {
      if (var1.field_7 != 0) {
         if (!this.fn_6(var1, var2)) {
            var1.stop();
         } else {
            int var3 = var2.player.age;
            if (var1.field_7 == 5) {
               if (ModulesHelper_27.fn_2(var2, var1.field_24)
                  && fn_7(var2, var1, var1.field_24)
                  && ModulesHelper_32.fn_19(var2, var1, var1.field_24, Items.OBSIDIAN)) {
                  var1.field_7 = 2;
                  this.field_10 = var3 + var1.num("PlaceDelay");
               } else {
                  var1.stop();
               }
            } else {
               if (var1.field_7 == 1) {
                  if (!this.field_13) {
                     if (this.field_6.hurtTime <= this.field_8 && this.field_6.getHealth() >= this.field_12) {
                        this.field_8 = this.field_6.hurtTime;
                        return;
                     }

                     this.field_13 = true;
                  }

                  if (var1.field_3 == AntiActionHitSelectEnum.AutoHitCrystalV2) {
                     var1.field_7 = 3;
                     this.field_10 = var3 + var1.num("BreakDelay");
                  } else {
                     if (ModulesHelper_32.fn_16(var2, Items.END_CRYSTAL) < 0) {
                        var1.stop();
                        return;
                     }

                     var1.field_24 = this.fn_8(var1, var2);
                     if (var1.field_24 == null) {
                        return;
                     }

                     var1.field_7 = 2;
                     if (!ModulesHelper_27.fn_1(var2, var1.field_24)) {
                        if (!ModulesHelper_32.fn_19(var2, var1, var1.field_24, Items.OBSIDIAN)) {
                           var1.stop();
                        }

                        return;
                     }
                  }
               }

               if (var1.field_7 == 4) {
                  if (var2.world.getEntityById(this.field_9) != null) {
                     return;
                  }

                  if (var1.field_9 == 0
                     || var1.flag("DamageCheck") && ModulesHelper_32.fn_21(Vec3d.ofBottomCenter(var1.field_24.up()), this.field_6) < var1.val("RepeatDamage")) {
                     var1.stop();
                     return;
                  }

                  if (this.field_6.hurtTime <= this.field_11 && this.field_6.getHealth() >= this.field_12) {
                     this.field_11 = this.field_6.hurtTime;
                     return;
                  }

                  var1.field_7 = 2;
               }

               if (var1.field_24 != null && (!ModulesHelper_27.fn_1(var2, var1.field_24) || !fn_7(var2, var1, var1.field_24))) {
                  var1.stop();
               } else if (var1.field_7 == 2) {
                  if (var3 >= this.field_10) {
                     Vec3d var6 = Vec3d.ofBottomCenter(var1.field_24.up());
                     BlockHitResult var5 = ModulesHelper_32.fn_12(var2, var1.field_24);
                     if (var5 == null
                        || !ModulesHelper_27.fn_2(var2, var1.field_24)
                        || !ModulesHelper_27.fn_3(var1, var2, var6, this.field_6)
                        || this.field_6 != null && var6.squaredDistanceTo(this.field_6.getEntityPos()) > 16.0) {
                        var1.stop();
                     } else if (!ModulesHelper_32.fn_18(var2, var1, ModulesHelper_32.fn_16(var2, Items.END_CRYSTAL), var5)) {
                        var1.stop();
                     } else {
                        this.field_10 = var3 + var1.num("BreakDelay");
                        var1.field_7 = 3;
                     }
                  }
               } else if (var1.field_7 == 3 && var3 >= this.field_10) {
                  if (this.field_6 == null || !var1.flag("PerfectTiming") || this.field_6.hurtTime <= var1.num("HurtWindow")) {
                     EndCrystalEntity var4 = this.fn_9(var1, var2);
                     if (var4 != null) {
                        if (!ModulesHelper_32.fn_3(var2, var4, var1.val("Range"))
                           || !ModulesHelper_27.fn_3(var1, var2, var4.getEntityPos(), this.field_6)
                           || this.field_6 != null && var4.squaredDistanceTo(this.field_6) > 16.0) {
                           var1.stop();
                        } else if (!RangeGroup.fn_19(var4, var3)) {
                           var1.stop();
                        } else {
                           if (this.field_6 != null) {
                              this.field_12 = this.field_6.getHealth();
                              this.field_11 = this.field_6.hurtTime;
                           }

                           if (!ModulesHelper_32.fn_20(var2, var1, var4)) {
                              var1.stop();
                           } else {
                              this.field_9 = var4.getId();
                              var1.field_7 = 4;
                              if (--var1.field_9 > 0) {
                                 var1.field_8 = var3 + var1.num("HitTimeout");
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
