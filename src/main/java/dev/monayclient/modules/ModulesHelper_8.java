package dev.monayclient.modules;

import dev.monayclient.mixin.MinecraftClientAccessor;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import net.minecraft.block.BedBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.PlantBlock;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.entity.vehicle.AbstractMinecartEntity;
import net.minecraft.entity.vehicle.TntMinecartEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.ShieldItem;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public final class ModulesHelper_8 {
   static ClientPlayerEntity field_1;
   static float field_2;
   static ClientPlayerEntity field_3;
   static boolean field_4;

   ModulesHelper_8() {
   }

   public static boolean fn_1() {
      return ActivateKeyGroup.fn_15(AntiActionHitSelectEnum.AntiWeb) && ActivateKeyGroup.fn_14(AntiActionHitSelectEnum.AntiWeb).field_18;
   }

   static boolean fn_2(MinecraftClient var0, LivingEntity var1) {
      if (ActivateKeyGroup.fn_15(AntiActionHitSelectEnum.HitSelect)
         && var1.hurtTime > ActivateKeyGroup.fn_14(AntiActionHitSelectEnum.HitSelect).num("HurtWindow")) {
         return true;
      }

      if (!ActivateKeyGroup.fn_15(AntiActionHitSelectEnum.HitFix)) {
         return false;
      }

      ActivateKeyGroup var2 = ActivateKeyGroup.fn_14(AntiActionHitSelectEnum.HitFix);
      return var0.player.getAttackCooldownProgress(0.0F) * 100.0F + 0.001 < var2.val("MinCooldown")
         || var2.flag("PreventDouble") && var2.field_4 == var0.player && var2.field_12 == var0.player.age;
   }

   public static boolean fn_3(MinecraftClient var0, Entity var1) {
      if (var1 instanceof LivingEntity var2 && var0.player != null && var0.world != null) {
         for (AntiActionHitSelectEnum var6 : AntiActionHitSelectEnum.values()) {
            ActivateKeyGroup var7 = ActivateKeyGroup.fn_14(var6);
            if (var7 != null
               && var7.enabled()
               && var7.explosive()
               && var6 != AntiActionHitSelectEnum.AutoDTap
               && var6 != AntiActionHitSelectEnum.AutoHitCrystalV2
               && (var7.field_7 != 0 || var7.field_16)) {
               var7.interrupt(var0);
            }
         }

         if (ActivateKeyGroup.fn_15(AntiActionHitSelectEnum.HitSelect)
            && var2.hurtTime > ActivateKeyGroup.fn_14(AntiActionHitSelectEnum.HitSelect).num("HurtWindow")) {
            return false;
         }

         if (ActivateKeyGroup.fn_15(AntiActionHitSelectEnum.HitFix)
            && ActivateKeyGroup.fn_14(AntiActionHitSelectEnum.HitFix).flag("PreventDouble")
            && ActivateKeyGroup.fn_14(AntiActionHitSelectEnum.HitFix).field_4 == var0.player
            && ActivateKeyGroup.fn_14(AntiActionHitSelectEnum.HitFix).field_12 == var0.player.age) {
            return false;
         }

         if (ActivateKeyGroup.fn_18(var0)
            && ModulesHelper_32.fn_4(var0, var2, false)
            && ModulesHelper_32.fn_3(var0, var2, var0.player.getEntityInteractionRange())) {
            ClientPlayerEntity var8 = var0.player;
            ItemStack var9 = var8.getMainHandStack();
            if (!ActivateKeyGroup.fn_15(AntiActionHitSelectEnum.SwapHit)) {
               CheckTabGroup.fn_17(var0, var2);
            }

            if (ActivateKeyGroup.fn_15(AntiActionHitSelectEnum.SwapHit)) {
               ActivateKeyGroup var10 = ActivateKeyGroup.fn_14(AntiActionHitSelectEnum.SwapHit);
               if (var10.field_7 == 1 && var10.field_4 == var8) {
                  return false;
               }

               if (var10.field_7 == 0
                  && !var9.isIn(ItemTags.SWORDS)
                  && (!var10.flag("SkipAxes") || !var9.isIn(ItemTags.AXES))
                  && (!var10.flag("KeepTotem") || !var9.isOf(Items.TOTEM_OF_UNDYING))) {
                  int var11 = ModulesHelper_32.fn_15(var0, var0x -> var0x.isIn(ItemTags.SWORDS));
                  if (var11 >= 0) {
                     var10.field_4 = var8;
                     var10.field_5 = var0.world;
                     var10.field_11 = var2.getId();
                     var10.field_12 = var8.age;
                     var10.field_7 = 1;
                     var10.field_13 = var8.getInventory().getSelectedSlot();
                     var10.field_14 = var11;
                     ModulesHelper_32.fn_17(var0, var11);
                     var10.field_30 = System.nanoTime();
                     var10.field_31 = null;
                     RangeGroup.fn_18(var0);
                     return false;
                  }
               }
            }

            field_1 = var8;
            field_4 = ActivateKeyGroup.fn_15(AntiActionHitSelectEnum.KeepSprint) && var8.isSprinting();
            if (ActivateKeyGroup.fn_15(AntiActionHitSelectEnum.TotemHit)
               && ActivateKeyGroup.fn_14(AntiActionHitSelectEnum.TotemHit).flag("SprintHit")
               && (
                  !ActivateKeyGroup.fn_14(AntiActionHitSelectEnum.TotemHit).flag("RequireTotemTarget")
                     || var2.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)
                     || var2.getMainHandStack().isOf(Items.TOTEM_OF_UNDYING)
               )
               && var8.isOnGround()
               && !var8.isSneaking()
               && !var8.horizontalCollision
               && var8.getHungerManager().getFoodLevel() > 6
               && var8.forwardSpeed > 0.0F) {
               var8.setSprinting(true);
            }

            return true;
         } else {
            return true;
         }
      } else {
         return true;
      }
   }

   public static void fn_4(MinecraftClient var0, Entity var1) {
      if (var0.player != null && field_1 == var0.player && var1 instanceof LivingEntity) {
         ClientPlayerEntity var2 = var0.player;
         if (field_4
            && ActivateKeyGroup.fn_15(AntiActionHitSelectEnum.KeepSprint)
            && (!ActivateKeyGroup.fn_14(AntiActionHitSelectEnum.KeepSprint).flag("ForwardOnly") || var2.forwardSpeed > 0.0F)
            && !var2.isSneaking()
            && !var2.horizontalCollision
            && var2.getHungerManager().getFoodLevel() > 6) {
            var2.setSprinting(true);
         }

         field_1 = null;
         RangeGroup.fn_18(var0);
         ModulesHelper_18.fn_4(var0, (LivingEntity)var1);

         for (AntiActionHitSelectEnum var4 : List.of(AntiActionHitSelectEnum.HitFix, AntiActionHitSelectEnum.HitWeb, AntiActionHitSelectEnum.AutoHitCrystal)) {
            if (ActivateKeyGroup.fn_15(var4)) {
               ActivateKeyGroup var5 = ActivateKeyGroup.fn_14(var4);
               var5.field_4 = var2;
               var5.field_5 = var0.world;
               var5.field_12 = var2.age;
               var5.field_11 = var1.getId();
            }
         }
      }
   }

   public static boolean fn_5(MinecraftClient var0) {
      if ((
            ActivateKeyGroup.fn_15(AntiActionHitSelectEnum.Hitboxes)
               || ActivateKeyGroup.fn_15(AntiActionHitSelectEnum.SilentAim)
               || ActivateKeyGroup.fn_15(AntiActionHitSelectEnum.Piercing)
         )
         && ActivateKeyGroup.fn_18(var0)
         && !var0.player.isUsingItem()
         && !(var0.crosshairTarget instanceof EntityHitResult)
         && !RangeGroup.fn_17(var0)) {
         ClientPlayerEntity var1 = var0.player;
         BlockHitResult var2 = ModulesHelper_32.fn_7(var0);
         if (var2 != null) {
            if (!ActivateKeyGroup.fn_15(AntiActionHitSelectEnum.Piercing)) {
               return false;
            }

            ActivateKeyGroup var3 = ActivateKeyGroup.fn_14(AntiActionHitSelectEnum.Piercing);
            BlockState var4 = var0.world.getBlockState(var2.getBlockPos());
            if (!var4.getCollisionShape(var0.world, var2.getBlockPos()).isEmpty() || var3.flag("PlantsOnly") && !(var4.getBlock() instanceof PlantBlock)) {
               return false;
            }
         }

         Vec3d var20 = var1.getEyePos();

         for (AntiActionHitSelectEnum var5 : var2 != null
            ? List.of(AntiActionHitSelectEnum.Piercing)
            : List.of(AntiActionHitSelectEnum.Hitboxes, AntiActionHitSelectEnum.SilentAim)) {
            if (ActivateKeyGroup.fn_15(var5)) {
               ActivateKeyGroup var6 = ActivateKeyGroup.fn_14(var5);
               if (!var6.flag("Weapons only") || ModulesHelper_32.fn_1(var1.getMainHandStack())) {
                  double var7 = Math.min(var1.getEntityInteractionRange(), var6.val("Range"));
                  Vec3d var9 = var20.add(var1.getRotationVec(1.0F).multiply(var7));
                  LivingEntity var10 = null;
                  double var11 = Double.MAX_VALUE;

                  for (LivingEntity var14 : var0.world
                     .getEntitiesByClass(
                        LivingEntity.class, var1.getBoundingBox().expand(var7 + 1.0), var2x -> ModulesHelper_32.fn_4(var0, var2x, var6.flag("Players only"))
                     )) {
                     if (ModulesHelper_32.fn_3(var0, var14, var7)) {
                        Box var15 = var14.getBoundingBox().expand(var6.val("HitMargin"));
                        Optional<Vec3d> var16 = var15.raycast(var20, var9);
                        if (!var16.isEmpty() || var5 == AntiActionHitSelectEnum.SilentAim) {
                           Vec3d var17 = var16.orElseGet(
                              () -> ModulesHelper_32.fn_2(var15, var20.add(var1.getRotationVec(1.0F).multiply(var20.distanceTo(var15.getCenter()))))
                           );
                           if (var5 != AntiActionHitSelectEnum.SilentAim || !(ModulesHelper_32.fn_5(var0, var17) > var6.val("FOV") * 0.5)) {
                              double var18 = var20.squaredDistanceTo(var17);
                              if (var18 < var11 && !fn_2(var0, var14)) {
                                 var11 = var18;
                                 var10 = var14;
                              }
                           }
                        }
                     }
                  }

                  if (var10 != null) {
                     var6.field_4 = var1;
                     var6.field_5 = var0.world;
                     if (ModulesHelper_32.fn_20(var0, var6, var10)) {
                        return true;
                     }
                  }
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static boolean fn_6(MinecraftClient var0) {
      if (!ActivateKeyGroup.fn_18(var0)) {
         return false;
      }

      ItemStack var1 = var0.player.getMainHandStack();
      if (ModulesHelper_12.fn_3(var0)) {
         return true;
      }

      if (!ActivateKeyGroup.fn_17(var0)
         && !(var1.getItem() instanceof ShieldItem)
         && (!(var0.player.getOffHandStack().getItem() instanceof ShieldItem) || var1.getItem() instanceof BlockItem || var1.isOf(Items.END_CRYSTAL))) {
         if (!var0.player.isUsingItem()
            && (
               !var0.player.isSneaking()
                  || !ActivateKeyGroup.fn_15(AntiActionHitSelectEnum.AntiAction)
                  || ActivateKeyGroup.fn_15(AntiActionHitSelectEnum.BlockHelper)
                  || ActivateKeyGroup.fn_15(AntiActionHitSelectEnum.GhostPlace)
            )) {
            ClientPlayerEntity var10 = var0.player;
            ItemStack var11 = var10.getMainHandStack();
            BlockHitResult var12 = ModulesHelper_32.fn_7(var0);
            BlockState var13 = var12 == null ? Blocks.AIR.getDefaultState() : var0.world.getBlockState(var12.getBlockPos());
            if (AutoBuildModule.fn_4()) {
               return AutoBuildModule.fn_5(var0, var12);
            }

            boolean var14 = var13.isOf(Blocks.RESPAWN_ANCHOR);

            for (AntiActionHitSelectEnum var8 : List.of(
               AntiActionHitSelectEnum.SafeAnchorV1,
               AntiActionHitSelectEnum.DoubleAnchor,
               AntiActionHitSelectEnum.AnchorMacroV1,
               AntiActionHitSelectEnum.AnchorHitCrystal,
               AntiActionHitSelectEnum.AutoAnchor,
               AntiActionHitSelectEnum.AnchorExploder,
               AntiActionHitSelectEnum.AnchorPlacer,
               AntiActionHitSelectEnum.AnchorPearlCatch
            )) {
               if (ActivateKeyGroup.fn_15(var8)
                  && (ActivateKeyGroup.fn_14(var8).field_7 != 0 || ActivateKeyGroup.fn_14(var8).field_16 || ActivateKeyGroup.fn_14(var8).field_19)
                  && !var10.isSneaking()) {
                  return true;
               }
            }

            if (!var10.isSneaking()) {
               AntiActionHitSelectEnum var15 = null;
               boolean var16 = var11.isOf(Items.RESPAWN_ANCHOR)
                  || var14 && (var11.isOf(Items.TOTEM_OF_UNDYING) || var11.isOf(Items.OBSIDIAN) || var11.isOf(Items.GLOWSTONE) || var11.isOf(Items.STONE));
               if ((var11.isOf(Items.RESPAWN_ANCHOR) || var14) && fn_7(AntiActionHitSelectEnum.AnchorHitCrystal)) {
                  var15 = AntiActionHitSelectEnum.AnchorHitCrystal;
               } else if ((var14 || var16) && fn_7(AntiActionHitSelectEnum.DoubleAnchor)) {
                  var15 = AntiActionHitSelectEnum.DoubleAnchor;
               } else if ((var14 || var16) && fn_7(AntiActionHitSelectEnum.SafeAnchorV1)) {
                  var15 = AntiActionHitSelectEnum.SafeAnchorV1;
               } else if ((var14 || var11.isOf(Items.RESPAWN_ANCHOR)) && fn_7(AntiActionHitSelectEnum.AnchorMacroV1)) {
                  var15 = AntiActionHitSelectEnum.AnchorMacroV1;
               } else if (!ActivateKeyGroup.fn_15(AntiActionHitSelectEnum.AutoAnchor) || !var14 && !var11.isOf(Items.RESPAWN_ANCHOR)) {
                  if (var14 && (Integer)var13.get(RespawnAnchorBlock.CHARGES) > 0 && fn_7(AntiActionHitSelectEnum.AnchorExploder)) {
                     var15 = AntiActionHitSelectEnum.AnchorExploder;
                  } else if (var11.isOf(Items.RESPAWN_ANCHOR) && fn_7(AntiActionHitSelectEnum.AnchorPlacer)) {
                     var15 = AntiActionHitSelectEnum.AnchorPlacer;
                  } else if (var11.isOf(Items.COBWEB) && fn_7(AntiActionHitSelectEnum.CobwebPlacer)) {
                     var15 = AntiActionHitSelectEnum.CobwebPlacer;
                  } else if (var11.isOf(Items.LAVA_BUCKET) && fn_7(AntiActionHitSelectEnum.KeyLava)) {
                     var15 = AntiActionHitSelectEnum.KeyLava;
                  } else if ((var11.isOf(Items.RAIL) || var11.isOf(Items.TNT_MINECART)) && fn_7(AntiActionHitSelectEnum.AutoCart)) {
                     var15 = AntiActionHitSelectEnum.AutoCart;
                  }
               } else {
                  var15 = AntiActionHitSelectEnum.AutoAnchor;
               }

               if (var15 != null && ActivateKeyGroup.fn_14(var15).isAnchor() && !CheckTabGroup.fn_10(var0, false)) {
                  return true;
               }

               if (var15 != null && ActivateKeyGroup.fn_14(var15).blocked(var0)) {
                  return true;
               }

               if (var15 != null && var12 != null) {
                  ActivateKeyGroup var17 = ActivateKeyGroup.fn_14(var15);
                  if (var17.field_7 == 0 && !var17.field_16) {
                     var17.field_4 = var10;
                     var17.field_5 = var0.world;
                     var17.field_16 = true;
                     var17.field_20 = var12;
                     var17.field_21 = var10.age;
                     var17.field_19 = var17.isAnchor() && var0.options.useKey.isPressed();
                     if (var15 == AntiActionHitSelectEnum.SafeAnchorV1 && var17.flag("QuickAnchor")) {
                        var17.tick(var0);
                     }
                  }

                  return true;
               }

               if (RangeGroup.fn_5(var0, var12, var14 && (Integer)var13.get(RespawnAnchorBlock.CHARGES) > 0)) {
                  return true;
               }

               if (AutoBuildModule.fn_5(var0, var12) || ModulesHelper_18.fn_5(var0, var12)) {
                  return true;
               }

               if (ActivateKeyGroup.fn_15(AntiActionHitSelectEnum.AntiAction)) {
                  ActivateKeyGroup var9 = ActivateKeyGroup.fn_14(AntiActionHitSelectEnum.AntiAction);
                  if (var14
                     && var9.flag("ProtectAnchors")
                     && var0.world.getRegistryKey() != World.NETHER
                     && (Integer)var13.get(RespawnAnchorBlock.CHARGES) > 0
                     && !var11.isOf(Items.GLOWSTONE)) {
                     return true;
                  }

                  if (var13.getBlock() instanceof BedBlock && var9.flag("ProtectBeds") && var0.world.getRegistryKey() != World.OVERWORLD) {
                     return true;
                  }

                  if (var9.flag("ProtectFood")
                     && (var11.isOf(Items.GOLDEN_APPLE) || var11.isOf(Items.ENCHANTED_GOLDEN_APPLE))
                     && var10.getHealth() >= var10.getMaxHealth()
                     && var10.getAbsorptionAmount() > 0.0F) {
                     return true;
                  }
               }
            }

            return FastPlaceModule.fn_2(var0) || ModulesHelper_19.fn_1(var0, var12);
         } else {
            return false;
         }
      } else {
         for (AntiActionHitSelectEnum var5 : AntiActionHitSelectEnum.values()) {
            ActivateKeyGroup var6 = ActivateKeyGroup.fn_14(var5);
            if (var6 != null && var6.enabled() && var6.explosive()) {
               var6.interrupt(var0);
            }
         }

         return false;
      }
   }

   static boolean fn_7(AntiActionHitSelectEnum var0) {
      return ActivateKeyGroup.fn_15(var0) && ActivateKeyGroup.fn_14(var0).num("ActivateKey") < 32;
   }

   static boolean fn_8(ActivateKeyGroup var0, MinecraftClient var1) {
      IntegratedServer var2 = var1.getServer();
      if (var2 == null) {
         return true;
      }

      if (var0.field_31 != null) {
         if (!var0.field_31.isDone()) {
            return false;
         }

         boolean var3 = !var0.field_31.isCompletedExceptionally() && var0.field_31.getNow(false);
         var0.field_31 = null;
         if (var3) {
            return true;
         }
      }

      UUID var5 = var1.player.getUuid();
      int var4 = var0.field_14;
      var0.field_31 = var2.submit(
         () -> {
            ServerPlayerEntity var3x = var2.getPlayerManager().getPlayer(var5);
            return var3x != null
               && var3x.isAlive()
               && var3x.getInventory().getSelectedSlot() == var4
               && var3x.getMainHandStack().isIn(ItemTags.SWORDS)
               && var3x.getAttackCooldownProgress(0.5F) >= 0.99F;
         }
      );
      return false;
   }

   static void fn_9(ActivateKeyGroup var0, MinecraftClient var1) {
      if (var0.field_7 == 1) {
         ClientPlayerEntity var2 = var1.player;
         if (var2.getInventory().getSelectedSlot() != var0.field_14
            || !var2.getMainHandStack().isIn(ItemTags.SWORDS)
            || !(!var2.isUsingItem() && var1.world.getEntityById(var0.field_11) instanceof LivingEntity var4)
            || !ModulesHelper_32.fn_4(var1, var4, false)
            || !ModulesHelper_32.fn_3(var1, var4, var2.getEntityInteractionRange())
            || var2.age - var0.field_12 > 46
            || System.nanoTime() - var0.field_30 > 2500000000L) {
            ModulesHelper_9.fn_1(var0, var1);
            var0.stop();
         } else if (var2.age != var0.field_12 && !RangeGroup.fn_17(var1) && !fn_2(var1, var4)) {
            if (var0.flag("WaitForCharge")) {
               int var5 = 1 + (int)Math.ceil(var2.getAttackCooldownProgressPerTick());
               double var6 = Math.clamp(var1.world.getTickManager().getTickRate(), 1.0F, 20.0F);
               if (var2.age - var0.field_12 < var5
                  || var2.getAttackCooldownProgress(0.5F) < 0.99F
                  || (System.nanoTime() - var0.field_30) * 1.0E-9 * var6 < var5
                  || !fn_8(var0, var1)) {
                  return;
               }
            }

            var0.field_7 = 2;

            try {
               var1.interactionManager.attackEntity(var2, var4);
               var2.swingHand(Hand.MAIN_HAND);
            } finally {
               ModulesHelper_9.fn_1(var0, var1);
               var0.stop();
            }
         }
      }
   }

   static boolean fn_10(ActivateKeyGroup var0, MinecraftClient var1) {
      ClientPlayerEntity var2 = var1.player;
      switch (var0.field_3) {
         case Backtrack:
            PvPOverlayModule.fn_2(var1, var0);
            break;
         case NoMissDelay:
            if (var1 instanceof MinecraftClientAccessor var7 && var7.getAttackCooldown() > var0.num("MissTicks")) {
               var7.setAttackCooldown(var0.num("MissTicks"));
            }
            break;
         case SwapHit:
            fn_9(var0, var1);
            break;
         case PredictDoubleHand:
            ModulesHelper_9.fn_2(var0, var1);
            break;
         case AutoElytra:
            ModulesHelper_9.fn_8(var0, var1);
            break;
         case BowSpam:
            ModulesHelper_9.fn_9(var0, var1);
            break;
         case AntiWeb:
            ModulesHelper_9.fn_10(var0, var1);
            break;
         case HitFlick:
            float var3 = field_3 == var2 ? Math.abs(MathHelper.wrapDegrees(var2.getYaw() - field_2)) : 0.0F;
            field_2 = var2.getYaw();
            field_3 = var2;
            if (var3 >= var0.val("FlickAngle")
               && var1.options.attackKey.isPressed()
               && !var2.isUsingItem()
               && var2.getAttackCooldownProgress(0.5F) >= 0.91F
               && var1.crosshairTarget instanceof EntityHitResult var4
               && var4.getEntity() instanceof LivingEntity var5
               && ModulesHelper_32.fn_1(var2.getMainHandStack())
               && ModulesHelper_32.fn_4(var1, var5, true)
               && ModulesHelper_32.fn_3(var1, var5, var2.getEntityInteractionRange())
               && !fn_2(var1, var5)
               && !RangeGroup.fn_17(var1)) {
               var1.interactionManager.attackEntity(var2, var5);
               var2.swingHand(Hand.MAIN_HAND);
               RangeGroup.fn_18(var1);
            }
         case AntiAction:
         case HitFix:
         case HitSelect:
         case SilentAim:
         case Hitboxes:
         case Piercing:
         case KeepSprint:
         case TotemHit:
         case GhostPlace:
         case BlockHelper:
            break;
         default:
            return false;
      }

      return true;
   }

   static void fn_11(ActivateKeyGroup var0, MinecraftClient var1) {
      if (var0.field_3 == AntiActionHitSelectEnum.AutoElytra) {
         ModulesHelper_9.fn_6(var0, var1);
      }

      if (var0.field_3 == AntiActionHitSelectEnum.AntiWeb && var0.field_18 && var0.field_4 == var1.player && var1.interactionManager != null) {
         var1.interactionManager.cancelBlockBreaking();
      }

      if (var0.field_3 == AntiActionHitSelectEnum.AntiWeb
         || var0.field_3 == AntiActionHitSelectEnum.PredictDoubleHand
         || var0.field_3 == AntiActionHitSelectEnum.SwapHit) {
         ModulesHelper_9.fn_1(var0, var1);
      }

      if (var0.field_3 == AntiActionHitSelectEnum.Backtrack && var1.world != var0.field_5) {
         PvPOverlayModule.fn_1();
      }

      var0.stop();
      var0.field_15 = false;
      var0.field_18 = false;
      var0.field_11 = -1;
   }

   static void fn_12(ActivateKeyGroup var0, MinecraftClient var1) {
      fn_11(var0, var1);
      if (var0.field_3 == AntiActionHitSelectEnum.Backtrack) {
         PvPOverlayModule.fn_1();
      }

      if (var0.field_3 == AntiActionHitSelectEnum.AutoElytra && var0.field_4 == var1.player && ActivateKeyGroup.fn_18(var1) && var1.player.isOnGround()) {
         ModulesHelper_9.fn_7(var0, var1);
      }
   }

   static void fn_13(ActivateKeyGroup var0, MinecraftClient var1, boolean var2) {
      ClientPlayerEntity var3 = var1.player;
      switch (var0.field_3) {
         case SilentAura:
            if (ActivateKeyGroup.fn_15(AntiActionHitSelectEnum.KillAura)
               || var0.flag("Require mouse down") && !var1.options.attackKey.isPressed()
               || var0.flag("Weapons only") && !ModulesHelper_32.fn_1(var3.getMainHandStack())
               || ModulesHelper_34.fn_6()) {
               return;
            }

            double var14 = var0.val(var3.getMainHandStack().isIn(ItemTags.AXES) ? "AxeCooldown" : "SwordCooldown");
            if (var3.getAttackCooldownProgress(0.5F) * 100.0F + 0.001 < var14) {
               return;
            }

            LivingEntity var17 = ModulesHelper_32.fn_6(
               var1, var0.val("Range"), var0.flag("Players only"), var0.val("FOV"), (DistanceHealthEnum)var0.choice("Priority"), true
            );
            if (var17 != null && (!var0.flag("SkipShield") || !var17.isBlocking())) {
               ModulesHelper_32.fn_20(var1, var0, var17);
            }
            break;
         case KillAura:
            if (var0.flag("Require mouse down") && !var1.options.attackKey.isPressed()
               || var0.flag("Weapons only") && !ModulesHelper_32.fn_1(var3.getMainHandStack())
               || var3.getAttackCooldownProgress(0.0F) * 100.0F + 0.001 < var0.val("MinCooldown")) {
               return;
            }

            LivingEntity var13 = ModulesHelper_32.fn_6(
               var1, var0.val("Range"), var0.flag("Players only"), var0.val("FOV"), (DistanceHealthEnum)var0.choice("Priority"), true
            );
            if (var13 != null) {
               ModulesHelper_32.fn_20(var1, var0, var13);
            }
            break;
         case HitWeb:
            if (var0.field_11 < 0 || var3.age - var0.field_12 > 10 || var3.age == var0.field_12) {
               return;
            }

            if (var1.world.getEntityById(var0.field_11) instanceof LivingEntity var12 && ModulesHelper_32.fn_4(var1, var12, false) && var3.canSee(var12)) {
               Vec3d var16 = var12.getVelocity().multiply(var0.val("LeadTicks"), 0.0, var0.val("LeadTicks"));
               if (ModulesHelper_32.fn_19(var1, var0, BlockPos.ofFloored(var12.getEntityPos().add(var16)), Items.COBWEB)
                  || ModulesHelper_32.fn_19(var1, var0, var12.getBlockPos(), Items.COBWEB)) {
                  var0.field_11 = -1;
               }
            }
            break;
         case CartAura:
            AbstractMinecartEntity var11 = var1.world
               .getEntitiesByClass(
                  AbstractMinecartEntity.class,
                  var3.getBoundingBox().expand(var0.val("Range")),
                  var2x -> (!var0.flag("TNTOnly") || var2x instanceof TntMinecartEntity)
                     && (!var0.flag("SkipOccupied") || !var2x.hasPassengers())
                     && ModulesHelper_32.fn_3(var1, var2x, var0.val("Range"))
               )
               .stream()
               .min(Comparator.comparingDouble(var3::squaredDistanceTo))
               .orElse(null);
            if (var11 != null) {
               ModulesHelper_32.fn_20(var1, var0, var11);
            }
            break;
         case AutoSafeCart:
            TntMinecartEntity var10 = var1.world
               .getEntitiesByClass(
                  TntMinecartEntity.class,
                  var3.getBoundingBox().expand(var0.val("Range")),
                  var1x -> (!var0.flag("PrimedOnly") || var1x.getFuseTicks() >= 0) && var1x.getId() != var0.field_10
               )
               .stream()
               .min(Comparator.comparingDouble(var3::squaredDistanceTo))
               .orElse(null);
            if (var10 != null && ModulesHelper_19.fn_3(var0, var1, var10.getBlockPos())) {
               var0.field_10 = var10.getId();
            }
            break;
         case PearlFollow:
            if (var0.flag("Require mouse down") && !var1.options.useKey.isPressed()
               || var3.getItemCooldownManager().isCoolingDown(Items.ENDER_PEARL.getDefaultStack())) {
               return;
            }

            int var4 = ModulesHelper_32.fn_16(var1, Items.ENDER_PEARL);
            if (var4 < 0) {
               return;
            }

            EnderPearlEntity var5 = ModulesHelper_32.fn_22(var1, var0);
            if (var5 == null) {
               return;
            }

            BlockPos var6 = ModulesHelper_32.fn_23(var1, var5);
            if (var6 == null) {
               return;
            }

            Vec3d var7 = Vec3d.ofCenter(var6);
            double var8 = var3.getEntityPos().distanceTo(var7);
            if (ModulesHelper_32.fn_5(var1, var7.add(0.0, 0.0078 * var8 * var8, 0.0)) < 8.0 && ModulesHelper_32.fn_18(var1, var0, var4, null)) {
               var0.field_10 = var5.getId();
            }
            break;
         case AutoDTap:
         case AutoHitCrystalV2:
         case AutoCrystalV2:
         case CrystalMacro:
            var0.field_28.tick(var0, var1);
            break;
         case AutoPot:
            ModulesHelper_33.fn_2(var0, var1);
            break;
         case CrystalAura:
         case AutoCrystal:
         case AutoHitCrystal:
         case AutoObbyCrystal:
            ModulesHelper_27.fn_6(var1, var0);
            break;
         case DoubleAnchor:
         case AnchorMacroV1:
         case AutoAnchor:
         case AnchorHitCrystal:
         case SafeAnchorV1:
         case AnchorExploder:
         case AnchorPlacer:
         case AnchorPearlCatch:
            ModulesHelper_19.fn_17(var0, var1, var2);
            break;
         case AutoCart:
         case CartPearlCatch:
            ModulesHelper_19.fn_18(var0, var1, var2);
            break;
         case CobwebPlacer:
            if (var2) {
               ModulesHelper_32.fn_19(var1, var0, ModulesHelper_32.fn_8(var1, ModulesHelper_32.fn_7(var1)), Items.COBWEB);
            }
            break;
         case KeyLava:
         case AutoDrain:
            ModulesHelper_9.fn_12(var0, var1, var2);
      }
   }
}
