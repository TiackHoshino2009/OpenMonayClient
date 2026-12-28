package dev.monayclient.modules;

import dev.monayclient.gui.GuiManager;
import dev.monayclient.input.AimController;
import dev.monayclient.input.KeyPressTracker;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.module.ModuleManager;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.debug.DebugHudEntries;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.LightType;
import org.lwjgl.glfw.GLFW;

public final class HealthGroup extends Module {
   private static final EnumMap<SafeWalkAutoJumpEnum, HealthGroup> field_1 = new EnumMap<>(SafeWalkAutoJumpEnum.class);
   private final SafeWalkAutoJumpEnum field_2;
   private final Setting<Double> delayTicks;
   private final Setting<Double> health;
   private final Setting<Double> light;
   private final Setting<String> name;
   private final Setting<Integer> x;
   private final Setting<Integer> z;
   private final Setting<Boolean> useCurrentPosition;
   private int field_3;
   private int field_4;
   private Object field_5;
   private boolean field_6;
   private boolean field_7;
   private boolean field_8;
   private boolean field_9;
   private long field_10;
   private Vec3d field_11;
   private double field_12;
   private ItemStack[] field_13;

   private HealthGroup(SafeWalkAutoJumpEnum var1) {
      super(var1.name(), switch (var1) {
         case SafeWalk, AutoJump, AutoSwim -> ModuleCategory.MOVEMENT;
         case AutoFish, AutoArmor, AutoRefill, AutoTorch, MiddleClickFriend, LowHealthAlert -> ModuleCategory.MISC;
         default -> ModuleCategory.RENDER;
      });
      this.delayTicks = Settings.number("Delay (ticks)", 1.0, 40.0, 5.0, 1.0);
      this.health = Settings.number("Health", 1.0, 20.0, 8.0, 1.0);
      this.light = Settings.number("Light", 0.0, 14.0, 4.0, 1.0);
      this.name = Settings.string("Name", "Home");
      this.x = new Setting<>("X", 0, var0 -> Math.clamp(var0.intValue(), -30000000, 30000000));
      this.z = new Setting<>("Z", 0, var0 -> Math.clamp(var0.intValue(), -30000000, 30000000));
      this.useCurrentPosition = Settings.bool("Use current position", true);
      this.field_13 = new ItemStack[9];
      this.field_2 = var1;
   }

   @Override
   public List<Setting<?>> settings() {
      return switch (this.field_2) {
         case AutoFish, AutoArmor, AutoRefill -> List.of(this.delayTicks);
         case AutoTorch -> List.of(this.light, this.delayTicks);
         default -> List.of();
         case LowHealthAlert -> List.of(this.health);
         case Waypoint -> List.of(this.name, this.useCurrentPosition, this.x, this.z);
      };
   }

   public static void registerModules(ModuleManager var0) {
      for (SafeWalkAutoJumpEnum var4 : SafeWalkAutoJumpEnum.values()) {
         HealthGroup var5 = new HealthGroup(var4);
         field_1.put(var4, var5);
         var0.register(var5);
      }

      HudRenderCallback.EVENT.register((HudRenderCallback)(var0x, var1) -> fn_9(MinecraftClient.getInstance(), var0x));
   }

   @Override
   protected void onEnable() {
      if (this.field_2 == SafeWalkAutoJumpEnum.ChunkBorders) {
         MinecraftClient var1 = MinecraftClient.getInstance();
         if (var1.debugHudEntryList != null) {
            boolean var2 = var1.debugHudEntryList.toggleVisibility(DebugHudEntries.CHUNK_BORDERS);
            if (!var2) {
               var1.debugHudEntryList.toggleVisibility(DebugHudEntries.CHUNK_BORDERS);
            }

            this.field_7 = !var2;
         }
      }
   }

   private KeyBinding fn_1(MinecraftClient var1) {
      return this.field_2 == SafeWalkAutoJumpEnum.SafeWalk ? var1.options.sneakKey : var1.options.jumpKey;
   }

   private void fn_2(MinecraftClient var1) {
      if (this.field_6) {
         this.field_6 = false;
         if (this.fn_1(var1) instanceof KeyPressTracker var2) {
            var2.syncPressedState();
         } else {
            this.fn_1(var1).setPressed(false);
         }
      }
   }

   private void fn_3(MinecraftClient var1) {
      this.fn_2(var1);
      this.field_7 = false;
      this.field_3 = 0;
      this.field_8 = false;
      this.field_11 = null;
      this.field_10 = System.nanoTime();
      this.field_12 = 0.0;
      this.field_4 = 0;
      this.field_9 = false;
      Arrays.fill(this.field_13, null);
   }

   @Override
   protected void onDisable() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (this.field_2 == SafeWalkAutoJumpEnum.ChunkBorders && !this.field_7 && var1.debugHudEntryList != null) {
         var1.debugHudEntryList.toggleVisibility(DebugHudEntries.CHUNK_BORDERS);
      }

      this.fn_3(var1);
      this.field_5 = null;
   }

   private static int fn_4(MinecraftClient var0) {
      ClientPlayNetworkHandler var1 = var0.getNetworkHandler();
      PlayerListEntry var2 = var1 != null && var0.player != null ? var1.getPlayerListEntry(var0.player.getUuid()) : null;
      return var2 == null ? 0 : var2.getLatency();
   }

   private void fn_5(MinecraftClient var1, boolean var2, String var3) {
      if (var2 && !this.field_8) {
         var1.player.sendMessage(Text.literal("Monay  " + var3).styled(var0 -> var0.withColor(16756277)), true);
      }

      this.field_8 = var2;
   }

   private void fn_6(MinecraftClient var1, ClientPlayerEntity var2) {
      PlayerInventory var3 = var2.getInventory();

      for (int var4 = 0; var4 < 9; var4++) {
         ItemStack var5 = var3.getStack(var4);
         if (!var5.isEmpty()) {
            this.field_13[var4] = var5.getMaxCount() > 1 ? var5.copy() : null;
         } else if (this.field_13[var4] != null && !ModulesHelper_34.fn_3(var4)) {
            for (int var6 = 9; var6 < 36; var6++) {
               ItemStack var7 = var3.getStack(var6);
               if (ItemStack.areItemsAndComponentsEqual(this.field_13[var4], var7)) {
                  var1.interactionManager.clickSlot(var2.currentScreenHandler.syncId, var6, var4, SlotActionType.SWAP, var2);
                  this.field_3 = var2.age + this.delayTicks.get().intValue();
                  this.field_13[var4] = null;
                  return;
               }
            }

            this.field_13[var4] = null;
         }
      }
   }

   private void fn_7(MinecraftClient var1, ClientPlayerEntity var2) {
      for (EquipmentSlot var4 : List.of(EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET)) {
         if (var2.getEquippedStack(var4).isEmpty()) {
            int var5 = -1;
            int var6 = -1;

            for (int var7 = 0; var7 < 36; var7++) {
               ItemStack var8 = var2.getInventory().getStack(var7);
               EquippableComponent var9 = (EquippableComponent)var8.get(DataComponentTypes.EQUIPPABLE);
               if (var9 != null && var9.slot() == var4 && !var8.isOf(Items.ELYTRA)) {
                  AttributeModifiersComponent var10 = (AttributeModifiersComponent)var8.get(DataComponentTypes.ATTRIBUTE_MODIFIERS);
                  if (var10 != null) {
                     int var11 = (int)var10.modifiers()
                        .stream()
                        .filter(var0 -> var0.attribute().equals(EntityAttributes.ARMOR))
                        .mapToDouble(var0 -> var0.modifier().value())
                        .sum();
                     if (var11 > var6 && var11 > 0) {
                        var5 = var7;
                        var6 = var11;
                     }
                  }
               }
            }

            if (var5 != -1) {
               var1.interactionManager.clickSlot(var2.currentScreenHandler.syncId, var5 < 9 ? 36 + var5 : var5, 0, SlotActionType.QUICK_MOVE, var2);
               this.field_3 = var2.age + this.delayTicks.get().intValue();
               return;
            }
         }
      }
   }

   @Override
   public void tick(MinecraftClient var1) {
      ClientPlayerEntity var2 = var1.player;
      if (var1.world != this.field_5) {
         if (this.field_2 != SafeWalkAutoJumpEnum.ChunkBorders) {
            this.fn_3(var1);
         }

         this.field_5 = var1.world;
      }

      if (var2 == null || var1.world == null || var1.interactionManager == null || !var2.isAlive() || var1.currentScreen != null) {
         this.fn_2(var1);
      } else if (var2.age >= this.field_3) {
         switch (this.field_2) {
            case SafeWalk:
            case AutoJump:
            case AutoSwim:
               Vec3d var12 = var2.getVelocity();

               boolean var14 = switch (this.field_2) {
                  case AutoJump -> {
                     if (var2.isOnGround() && var2.horizontalCollision && var2.forwardSpeed > 0.0F && !var2.isSneaking()) {
                        yield true;
                     }

                     yield false;
                  }
                  case AutoSwim -> {
                     if (var2.isTouchingWater() && !var2.isSneaking() && !var2.isSwimming()) {
                        yield true;
                     }

                     yield false;
                  }
                  default -> var2.isOnGround()
                     && !var2.hasVehicle()
                     && !var2.getAbilities().flying
                     && var1.world.isSpaceEmpty(var2, var2.getBoundingBox().offset(var12.x * 2.0, -0.12, var12.z * 2.0).contract(0.12, 0.0, 0.12));
               };
               if (var14 && !this.fn_1(var1).isPressed()) {
                  this.fn_1(var1).setPressed(true);
                  this.field_6 = true;
               } else if (!var14) {
                  this.fn_2(var1);
               }
               break;
            case AutoFish:
               if (!var2.getMainHandStack().isOf(Items.FISHING_ROD)) {
                  this.field_4 = 0;
                  this.field_9 = false;
                  return;
               }

               if (var2.fishHook == null) {
                  if (this.field_4 != 0 && var2.age >= this.field_4) {
                     var1.interactionManager.interactItem(var2, Hand.MAIN_HAND);
                     this.field_4 = 0;
                  }

                  this.field_9 = false;
               } else if (var2.fishHook.isTouchingWater()) {
                  if (this.field_9 && var2.fishHook.getVelocity().y < -0.085 && this.field_4 == 0) {
                     var1.interactionManager.interactItem(var2, Hand.MAIN_HAND);
                     this.field_4 = var2.age + this.delayTicks.get().intValue() + 10;
                  }

                  this.field_9 = true;
               }
               break;
            case AutoArmor:
            case AutoRefill:
               if (var2.isSpectator()
                  || var2.currentScreenHandler != var2.playerScreenHandler
                  || !var2.currentScreenHandler.getCursorStack().isEmpty()
                  || var2.isUsingItem()) {
                  return;
               }

               if (this.field_2 == SafeWalkAutoJumpEnum.AutoArmor) {
                  this.fn_7(var1, var2);
               } else {
                  this.fn_6(var1, var2);
               }
               break;
            case AutoTorch:
               if (ModulesHelper_16.fn_9(var1)
                  || var2.isUsingItem()
                  || var2.isSpectator()
                  || !var2.isOnGround()
                  || var1.world.getLightLevel(LightType.BLOCK, var2.getBlockPos()) > this.light.get()) {
                  return;
               }

               BlockPos var11 = var2.getBlockPos();
               BlockPos var13 = var11.down();
               if (!var1.world.getBlockState(var11).isAir() || !var1.world.getBlockState(var13).isSolidBlock(var1.world, var13)) {
                  return;
               }

               PlayerInventory var15 = var2.getInventory();
               int var18 = var15.getSelectedSlot();

               for (int var19 = 0; var19 < 9; var19++) {
                  if (var15.getStack(var19).isOf(Items.TORCH)) {
                     AimController.fn_1(var19);

                     try {
                        ModulesHelper_16.fn_1(var1, Hand.MAIN_HAND, new BlockHitResult(Vec3d.ofBottomCenter(var11), Direction.UP, var13, false));
                     } finally {
                        AimController.fn_1(var18);
                     }

                     this.field_3 = var2.age + Math.max(10, this.delayTicks.get().intValue());
                     return;
                  }
               }
               break;
            case MiddleClickFriend:
               boolean var3 = GLFW.glfwGetMouseButton(var1.getWindow().getHandle(), 2) == 1;
               if (var3 && !this.field_7 && var1.crosshairTarget instanceof EntityHitResult var4 && var4.getEntity() instanceof PlayerEntity var5) {
                  FriendsModule var17 = GuiManager.fn_6(FriendsModule.class);
                  String var7 = var5.getGameProfile().name();
                  if (var17.isFriend(var7)) {
                     var17.removeFriend(var7);
                  } else {
                     var17.addFriend(var7);
                     var17.setEnabled(true);
                  }

                  var2.sendMessage(Text.literal((var17.isFriend(var7) ? "+ " : "- ") + var7), true);
               }

               this.field_7 = var3;
               break;
            case LowHealthAlert:
               this.fn_5(var1, var2.getHealth() <= this.health.get(), GuiManager.fn_3("Low health!", "Máu thấp!"));
            case ChunkBorders:
            default:
               break;
            case Waypoint:
               if (this.useCurrentPosition.get()) {
                  this.x.set(var2.getBlockX());
                  this.z.set(var2.getBlockZ());
                  this.useCurrentPosition.set(false);
               }
         }
      }
   }

   static void fn_8(BlockPos var0) {
      HealthGroup var1 = field_1.get(SafeWalkAutoJumpEnum.Waypoint);

      try {
         Files.createDirectories(GuiManager.fn_10());
         String var2 = var1.name.get().replaceAll("[\r\n]", " ")
            + "  "
            + var1.x.get()
            + "  "
            + var1.z.get()
            + "  ->  "
            + var0.toShortString()
            + System.lineSeparator();
         Files.writeString(GuiManager.fn_10().resolve("tunnels.txt"), var2, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
      } catch (IOException var3) {
         if (var1.enabled()) {
            return;
         }
      }

      var1.name.set("Hầm · Y " + var0.getY());
      var1.x.set(var0.getX());
      var1.z.set(var0.getZ());
      var1.useCurrentPosition.set(false);
      var1.setEnabled(true);
      GuiManager.fn_14();
   }

   private static void fn_9(MinecraftClient var0, DrawContext var1) {
      if (!StreamerModeGroup.fn_1()) {
         if (var0.player != null && var0.world != null && var0.currentScreen == null && !var0.options.hudHidden) {
            int var2 = var1.getScaledWindowWidth();
            int var3 = var1.getScaledWindowHeight();
            int var4 = GuiManager.fn_2();
            int var5 = var3 - 76;
            HealthGroup var6 = field_1.get(SafeWalkAutoJumpEnum.Waypoint);
            if (var6 != null && var6.enabled()) {
               ClientPlayerEntity var7 = var0.player;
               String var8 = var6.name.get()
                  + "   "
                  + var6.x.get()
                  + ", "
                  + var6.z.get()
                  + "   "
                  + Math.round(Math.hypot(var7.getX() - var6.x.get().intValue(), var7.getZ() - var6.z.get().intValue()))
                  + " m";
               var8 = var0.textRenderer.trimToWidth(var8, Math.max(40, var2 / 3));
               int var9 = var0.textRenderer.getWidth(var8) + 10;
               var1.fill(5, var5, 5 + var9, var5 + 14, -703589865);
               var1.fill(5, var5, 7, var5 + 14, var4);
               var1.drawTextWithShadow(var0.textRenderer, var8, 10, var5 + 3, -1);
               var5 -= 16;
            }
         }
      }
   }
}
