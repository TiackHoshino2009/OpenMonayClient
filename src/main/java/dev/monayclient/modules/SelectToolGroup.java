package dev.monayclient.modules;

import dev.monayclient.gui.GuiManager;
import dev.monayclient.input.AimController;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.module.ModuleManager;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.List;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Type;

public final class SelectToolGroup extends Module {
   final InstantShieldInstantCrossbowEnum field_1;
   private final Setting<Boolean> selectTool = Settings.bool("SelectTool", true);
   private final Setting<Boolean> swordOnly = Settings.bool("SwordOnly", true);
   private final Setting<Double> warnRadius = Settings.number("WarnRadius", 3.0, 30.0, 14.0, 1.0);
   private final Setting<Double> minDurability = Settings.number("MinDurability", 1.0, 60.0, 6.0, 1.0);
   private int field_2;
   private Object field_3;

   private SelectToolGroup(InstantShieldInstantCrossbowEnum var1) {
      super(var1.name(), ModuleCategory.COMBAT);
      this.field_1 = var1;
   }

   public static void registerModules(ModuleManager var0) {
      for (InstantShieldInstantCrossbowEnum var4 : InstantShieldInstantCrossbowEnum.values()) {
         var0.register(new SelectToolGroup(var4));
      }
   }

   @Override
   public List<Setting<?>> settings() {
      return switch (this.field_1) {
         case InstantShield -> List.of(this.swordOnly);
         default -> List.of();
         case AntiTrap -> List.of(this.selectTool);
         case PearlWarning -> List.of(this.warnRadius);
         case WeaponGuard -> List.of(this.minDurability);
      };
   }

   @Override
   protected void onDisable() {
      this.field_2 = 0;
      this.field_3 = null;
   }

   @Override
   public void tick(MinecraftClient var1) {
      ClientPlayerEntity var2 = var1.player;
      if (var2 != this.field_3) {
         this.field_3 = var2;
         this.field_2 = 0;
      }

      if (ActivateKeyGroup.fn_18(var1)
         && var2.age >= this.field_2
         && !ActivateKeyGroup.fn_1()
         && !ModulesHelper_18.fn_2()
         && !AutoBaseMineModule.fn_4()
         && !ModulesHelper_15.fn_2()
         && !AutoBuildModule.fn_4()) {
         ItemStack var3 = var2.getMainHandStack();
         PlayerInventory var4 = var2.getInventory();
         switch (this.field_1) {
            case InstantShield:
               if (var1.options.useKey.isPressed()
                  && !var1.options.attackKey.isPressed()
                  && !var2.isUsingItem()
                  && var2.getOffHandStack().isOf(Items.SHIELD)
                  && !var2.getItemCooldownManager().isCoolingDown(Items.SHIELD.getDefaultStack())
                  && (!this.swordOnly.get() || var3.isIn(ItemTags.SWORDS))
                  && !RangeGroup.fn_17(var1)) {
                  var1.interactionManager.interactItem(var2, Hand.OFF_HAND);
                  this.field_2 = var2.age + 4;
                  RangeGroup.fn_18(var1);
               }
               break;
            case InstantCrossbow:
               ItemStack var12 = var2.getActiveItem();
               if (var2.isUsingItem()
                  && var12.isOf(Items.CROSSBOW)
                  && !CrossbowItem.isCharged(var12)
                  && var2.getItemUseTime() >= CrossbowItem.getPullTime(var12, var2)) {
                  var1.interactionManager.stopUsingItem(var2);
                  this.field_2 = var2.age + 5;
                  RangeGroup.fn_18(var1);
               }
               break;
            case AntiTrap:
               if (var2.age % 3 != 0 || var2.isUsingItem()) {
                  return;
               }

               BlockPos var11 = var2.getBlockPos();
               int var14 = 0;
               boolean var15 = var1.world.getBlockState(var11).isOf(Blocks.COBWEB) || var1.world.getBlockState(var11.up()).isOf(Blocks.COBWEB);

               for (Direction var9 : Type.HORIZONTAL) {
                  if (var1.world.getBlockState(var11.offset(var9)).isOpaque()) {
                     var14++;
                  }
               }

               if (!var15 && (var14 < 3 || var1.world.isAir(var11.up(2)))) {
                  return;
               }

               var2.sendMessage(
                  Text.literal(
                     var15 ? GuiManager.fn_3("Web at feet", "Đang mắc mạng nhện") : GuiManager.fn_3("Enclosed · exit needed", "Bị vây kín · tìm lối ra")
                  ),
                  true
               );
               this.field_2 = var2.age + 20;
               if (this.selectTool.get() && !RangeGroup.fn_17(var1)) {
                  for (int var16 = 0; var16 < 9; var16++) {
                     ItemStack var17 = var4.getStack(var16);
                     if (var15 ? var17.isIn(ItemTags.SWORDS) || var17.isOf(Items.SHEARS) : var17.isIn(ItemTags.PICKAXES)) {
                        AimController.fn_1(var16);
                        RangeGroup.fn_18(var1);
                        return;
                     }
                  }
               }
               break;
            case PearlWarning:
               if (var2.age % 3 != 0) {
                  return;
               }

               for (EnderPearlEntity var13 : var1.world
                  .getEntitiesByClass(EnderPearlEntity.class, var2.getBoundingBox().expand(this.warnRadius.get()), var1x -> var1x.getOwner() != var2)) {
                  Vec3d var7 = var2.getEntityPos().subtract(var13.getEntityPos());
                  if (!(var13.getVelocity().dotProduct(var7) < 0.0)) {
                     var2.sendMessage(Text.literal(GuiManager.fn_3("Incoming pearl", "Ngọc đang bay tới") + " · " + Math.round(var7.length()) + "m"), true);
                     this.field_2 = var2.age + 15;
                     return;
                  }
               }
               break;
            case WeaponGuard:
               if (var2.isUsingItem() || !var3.isDamageable() || var3.getMaxDamage() - var3.getDamage() > this.minDurability.get() || RangeGroup.fn_17(var1)) {
                  return;
               }

               if (!var3.isIn(ItemTags.SWORDS) && !var3.isIn(ItemTags.AXES) && !var3.isOf(Items.MACE)) {
                  return;
               }

               for (int var5 = 0; var5 < 9; var5++) {
                  ItemStack var6 = var4.getStack(var5);
                  if (var6.isOf(var3.getItem()) && var6.getMaxDamage() - var6.getDamage() > this.minDurability.get()) {
                     AimController.fn_1(var5);
                     RangeGroup.fn_18(var1);
                     this.field_2 = var2.age + 10;
                     return;
                  }
               }
         }
      }
   }
}
