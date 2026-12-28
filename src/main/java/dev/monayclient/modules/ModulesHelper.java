package dev.monayclient.modules;

import dev.monayclient.event.HudRenderEvent;
import dev.monayclient.gui.GuiCanvas;
import dev.monayclient.gui.GuiManager;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import net.minecraft.block.AbstractFireBlock;
import net.minecraft.block.AbstractSignBlock;
import net.minecraft.block.BedBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.DoorBlock;
import net.minecraft.block.LeavesBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.StairsBlock;
import net.minecraft.block.TallPlantBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.state.property.Properties;
import net.minecraft.state.property.Property;
import net.minecraft.text.Text;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;

final class ModulesHelper {
   final ModulesHelper_12 field_1 = new ModulesHelper_12();
   final ModulesHelper_30 field_2 = new ModulesHelper_30();
   final AutoBuildModule field_3;
   CompletableFuture<List<OffsetStateRecord>> field_4;
   ClientWorld field_5;
   ClientPlayerEntity field_6;
   BlockPos field_7;
   BlockPos field_8;
   BlockPos field_9;
   BlockPos field_10;
   BlockState field_11;
   int field_12;
   int field_13;
   int field_14;
   int field_15;
   int field_16;
   int field_17;
   int field_18;
   int field_19;
   int field_20 = -1;
   final ArrayDeque<OffsetStateRecord> field_21 = new ArrayDeque<>();
   List<OffsetStateRecord> field_22;
   boolean field_23;
   boolean field_24;
   boolean field_25;
   int field_26;
   int field_27;
   SchematicWallEnum field_28;
   BlockPos field_29;
   final Set<BlockPos> field_30 = new HashSet<>();
   Box field_31;

   void preview(MinecraftClient var1, ModulesHelper_7 var2) {
      if (this.field_5 == var1.world && this.field_7 != null) {
         ArrayList var3 = new ArrayList();

         for (OffsetStateRecord var5 : this.field_21) {
            if (var3.size() >= 96) {
               break;
            }

            var3.add(this.field_7.add(var5.offset()));
         }

         var2.draw(this.field_31, this.field_9 != null ? this.field_9 : (var3.isEmpty() ? this.field_7 : (BlockPos)var3.getFirst()), var3, this.field_2);
      }
   }

   ModulesHelper(AutoBuildModule var1) {
      this.field_3 = var1;
   }

   boolean active() {
      return this.field_5 != null;
   }

   void pattern(MinecraftClient var1, BlockPos var2, Block var3, Set<BlockPos> var4) {
      this.fn_1(var1, var2);
      this.field_4 = CompletableFuture.completedFuture(var4.stream().map(var2x -> new OffsetStateRecord(var2x.subtract(var2), var3.getDefaultState())).toList());
      this.fn_2(GuiManager.fn_3("Building · ", "Đang xây · ") + var4.size() + GuiManager.fn_3(" blocks", " khối"));
   }

   void fn_1(MinecraftClient var1, BlockPos var2) {
      this.field_6 = var1.player;
      this.field_5 = var1.world;
      this.field_7 = var2.toImmutable();
      this.field_12 = this.field_13 = this.field_6.getInventory().getSelectedSlot();
      this.field_16 = this.field_6.age + 240;
      this.field_17 = this.field_15 = this.field_14 = this.field_18 = this.field_19 = this.field_26 = this.field_27 = 0;
      this.field_23 = false;
      this.field_20 = -1;
      this.field_28 = this.field_3.pattern.get();
      this.field_24 = !this.field_3.importing();
      this.field_25 = this.field_24 && this.field_3.guidedBuild.get();
      this.field_29 = null;
      this.field_30.clear();
   }

   void start(MinecraftClient var1, BlockPos var2) {
      if (!this.active()) {
         this.fn_1(var1, var2);
         int var3 = this.field_3.buildRotation.get().intValue();
         String var4 = this.field_3.schematicFile.get().strip();
         boolean var5 = this.field_3.fileOrigin.get();
         BlockRotation var6 = BlockRotation.values()[Math.floorMod(var3 / 90, 4)];
         this.field_4 = CompletableFuture.supplyAsync(() -> {
            try {
               return ModulesHelper_35.fn_5(var4, var6, var5);
            } catch (Exception var4x) {
               throw new CompletionException(var4x);
            }
         });
         this.fn_2(GuiManager.fn_3("Reading schematic", "Đọc sơ đồ") + " · " + var2.toShortString());
      }
   }

   void cancel(MinecraftClient var1, String var2) {
      if (this.active()) {
         this.field_2.stop();
         this.field_1.reset();
         if (this.field_4 != null) {
            this.field_4.cancel(false);
         }

         if (var1.player == this.field_6 && var1.world == this.field_5 && this.field_6.isAlive()) {
            if (this.field_6.getInventory().getSelectedSlot() == this.field_13 && var1.interactionManager != null) {
               ModulesHelper_32.fn_17(var1, this.field_12);
            }

            if (var2 != null) {
               this.fn_2(var2);
            }
         }

         this.field_31 = null;
         this.field_21.clear();
         this.field_4 = null;
         this.field_22 = null;
         this.field_8 = this.field_9 = this.field_10 = null;
         this.field_11 = null;
         this.field_6 = null;
         this.field_5 = null;
      }
   }

   void hud(HudRenderEvent var1) {
      if (this.active() && this.field_14 != 0 && AutoBuildModule.fn_1()) {
         String var2 = this.field_2.walking()
            ? GuiManager.fn_3("Walking", "Đang đi")
            : (
               this.field_8 == null && this.field_10 == null
                  ? (
                     this.field_21.isEmpty()
                        ? GuiManager.fn_3("Checking", "Đối chiếu")
                        : (this.field_25 ? GuiManager.fn_3("Aim manually", "Tự ngắm") : GuiManager.fn_3("Aiming", "Đang ngắm"))
                  )
                  : GuiManager.fn_3("Confirming", "Chờ xác nhận")
            );
         DrawContext var3 = var1.context();
         float var4 = var3.getScaledWindowWidth() * 0.5F;
         String var5 = (WorkRadiusGroup.field_2.enabled() ? "Printer" : "Auto Build") + "  ·  " + var2 + "  ·  " + this.field_15 + "/" + this.field_14;
         float var6 = Math.min(1.0F, (2.0F * var4 - 12.0F) / (GuiCanvas.fn_7(var5, 10.0F) + 26.0F));
         float var7 = (GuiCanvas.fn_7(var5, 10.0F) + 26.0F) * var6;

         try (GuiCanvas var8 = new GuiCanvas(var3)) {
            var8.panel(var4 - var7 / 2.0F, 12.0F, var7, 26.0F * var6, 7.0F, -10685234, -452389340);
            var8.center(var5, var4, 12.0F + 10.0F * var6, 10.0F * var6, -3473422);
            var8.round(var4 - var7 / 2.0F + 9.0F, 12.0F + 19.0F * var6, var7 - 18.0F, 2.0F, 1.0F, -14136233);
            float var9 = (var7 - 18.0F) * this.field_15 / this.field_14;
            if (var9 > 1.0F) {
               var8.round(var4 - var7 / 2.0F + 9.0F, 12.0F + 19.0F * var6, var9, 2.0F, 1.0F, -10685234);
            }
         }
      }
   }

   void fn_2(String var1) {
      this.field_6.sendMessage(Text.literal((this.field_14 > 0 ? this.field_15 + "/" + this.field_14 + "  ·  " : "") + var1), true);
   }

   boolean fn_3(MinecraftClient var1) {
      GameOptions var2 = var1.options;
      return var2.attackKey.isPressed()
         || var2.forwardKey.isPressed()
         || var2.backKey.isPressed()
         || var2.leftKey.isPressed()
         || var2.rightKey.isPressed()
         || var2.sneakKey.isPressed()
         || var2.jumpKey.isPressed()
         || this.field_6.isSneaking();
   }

   void steer(MinecraftClient var1, Input var2) {
      if (!this.field_25
         && var1.player == this.field_6
         && var1.world == this.field_5
         && !this.fn_3(var1)
         && this.field_6.getInventory().getSelectedSlot() == this.field_13
         && this.field_3.movable()
         && !ActivateKeyGroup.fn_1()
         && !ModulesHelper_18.fn_2()
         && FreecamModule.fn_3() == null) {
         this.field_2.steer(var1, var2);
      }
   }

   static boolean fn_4(BlockState var0) {
      Block var1 = var0.getBlock();
      return var1.asItem() instanceof BlockItem var2
         && var2.getBlock() == var1
         && var1 != Blocks.TNT
         && var1 != Blocks.RESPAWN_ANCHOR
         && !(var1 instanceof AbstractSignBlock)
         && !(var1 instanceof BedBlock)
         && !(var1 instanceof DoorBlock)
         && !(var1 instanceof TallPlantBlock);
   }

   boolean fn_5(BlockState var1, BlockState var2) {
      if (!var1.isOf(var2.getBlock())) {
         return false;
      }

      if (this.field_24) {
         return true;
      }

      for (Property var4 : var2.getProperties()) {
         String var5 = var4.getName();
         if (!var5.equals("north")
            && !var5.equals("west")
            && !var5.equals("east")
            && !var5.equals("south")
            && (!var5.equals("shape") || !(var2.getBlock() instanceof StairsBlock))
            && (!var5.equals("distance") || !(var2.getBlock() instanceof LeavesBlock))
            && !var1.get(var4).equals(var2.get(var4))) {
            return false;
         }
      }

      return true;
   }

   BlockHitResult fn_6(MinecraftClient var1, BlockPos var2, BlockState var3, ItemStack var4) {
      if (!ModulesHelper_32.fn_11(var1, var2)
         || !this.field_5.isAir(var2)
         || !var3.canPlaceAt(this.field_5, var2)
         || !this.field_5.canPlace(var3, var2, ShapeContext.of(this.field_6))
         || new Box(var2).intersects(this.field_6.getBoundingBox())) {
         return null;
      }

      if (!this.field_25) {
         return ModulesHelper_13.fn_5(var1, this.field_6.getEyePos(), var2, var4x -> {
            ItemPlacementContext var5x = new ItemPlacementContext(this.field_6, Hand.MAIN_HAND, var4, var4x);
            if (!var5x.canPlace() || !var5x.getBlockPos().equals(var2)) {
               return false;
            } else if (!this.field_24 && var3.contains(Properties.BLOCK_HALF)) {
               BlockState var6 = var3.getBlock().getPlacementState(var5x);
               return var6 != null && var6.contains(Properties.BLOCK_HALF) && var6.get(Properties.BLOCK_HALF) == var3.get(Properties.BLOCK_HALF);
            } else {
               return true;
            }
         });
      }

      BlockHitResult var5 = ModulesHelper_32.fn_7(var1);
      return var5 != null
            && ModulesHelper_32.fn_13(var1, var5, var5.getBlockPos())
            && var2.equals(ModulesHelper_32.fn_8(var1, var5))
            && ModulesHelper_13.fn_4(this.field_5.getBlockState(var5.getBlockPos()))
         ? var5
         : null;
   }

   boolean fn_7(ItemStack var1, BlockHitResult var2, BlockPos var3, BlockState var4) {
      ItemPlacementContext var5 = new ItemPlacementContext(this.field_6, Hand.MAIN_HAND, var1, var2);
      BlockState var6 = var4.getBlock().getPlacementState(var5);
      return var5.canPlace() && var5.getBlockPos().equals(var3) && var6 != null && this.fn_5(var6, var4);
   }

   boolean fn_8(MinecraftClient var1, BlockPos var2, BlockState var3) {
      if (this.field_25) {
         if (++this.field_27 >= Math.min(this.field_21.size(), 128)) {
            this.fn_2(GuiManager.fn_3("Aim at · ", "Ngắm vào · ") + var2.toShortString());
            this.field_27 = 0;
         }

         if (this.field_21.size() > 1) {
            this.field_21.addLast(this.field_21.removeFirst());
            this.field_9 = null;
         }

         return false;
      } else {
         if (!this.field_6.isOnGround() && !this.field_6.getAbilities().flying) {
            return false;
         }

         boolean var4 = false;

         for (Direction var8 : Direction.values()) {
            BlockPos var9 = var2.offset(var8);
            if (this.field_5.isChunkLoaded(var9) && ModulesHelper_13.fn_4(this.field_5.getBlockState(var9))) {
               var4 = true;
               break;
            }
         }

         if (var4
            && this.field_3.movable()
            && !this.field_6.getAbilities().flying
            && this.field_18++ < 7
            && this.field_2.work(var1, var2, null, false, this.field_30)) {
            this.fn_2(GuiManager.fn_3("Walking · ", "Đang đi · ") + this.fn_10(var2, var3));
            return true;
         } else if (++this.field_27 < (WorkRadiusGroup.field_2.enabled() ? this.field_21.size() : Math.min(this.field_21.size(), 128))) {
            this.field_21.addLast(this.field_21.removeFirst());
            this.field_9 = this.field_29 = null;
            this.field_18 = this.field_26 = 0;
            this.field_30.clear();
            this.field_17 = this.field_6.age + 1;
            return true;
         } else {
            this.cancel(var1, GuiManager.fn_3("Check support or facing · ", "Kiểm tra mặt đỡ và hướng · ") + this.fn_10(var2, var3));
            return false;
         }
      }
   }

   int fn_9(MinecraftClient var1, Item var2) {
      int var3 = ModulesHelper_32.fn_16(var1, var2);
      if (var3 >= 0) {
         return var3;
      }

      if (!this.field_3.buildRefill.get()) {
         return -1;
      }

      PlayerInventory var4 = this.field_6.getInventory();
      int var5 = -1;

      for (int var6 = 0; var6 < 9; var6++) {
         if ((this.field_24 || var6 != this.field_12) && !ModulesHelper_34.fn_3(var6) && var4.getStack(var6).isEmpty()) {
            var5 = var6;
            break;
         }
      }

      if (var5 < 0) {
         return -1;
      }

      for (int var7 = 9; var7 < 36; var7++) {
         if (var4.getStack(var7).isOf(var2)) {
            var1.interactionManager.clickSlot(this.field_6.playerScreenHandler.syncId, var7, var5, SlotActionType.SWAP, this.field_6);
            this.field_20 = var5;
            this.field_17 = this.field_6.age + 2;
            RangeGroup.fn_18(var1);
            return -2;
         }
      }

      return -1;
   }

   String fn_10(BlockPos var1, BlockState var2) {
      return var2.getBlock().getName().getString() + " · " + var1.toShortString();
   }

   void tick(MinecraftClient var1) {
      if (this.active()) {
         if (this.field_1.active()) {
            if (this.field_5 == var1.world
               && this.field_6 == var1.player
               && this.field_6 != null
               && this.field_6.isAlive()
               && var1.interactionManager != null
               && !this.fn_3(var1)
               && this.field_6.getInventory().getSelectedSlot() == this.field_13
               && (!this.field_23 || !var1.options.useKey.isPressed())) {
               String var13 = this.field_1.tick(var1);
               if (var13 != null) {
                  this.cancel(var1, var13);
               } else {
                  this.field_17 = this.field_6.age + 2;
               }
            } else {
               this.cancel(var1, null);
            }
         } else if (this.field_5 != var1.world
            || this.field_6 != var1.player
            || !ActivateKeyGroup.fn_18(var1)
            || this.field_6.isUsingItem()
            || this.field_6.hasVehicle()
            || this.field_6.isGliding()
            || this.field_6.getAbilities().flying && this.field_2.walking()
            || this.field_6.isTouchingWater()
            || this.field_6.isInLava()
            || this.field_6.getInventory().getSelectedSlot() != this.field_13
            || !this.field_25 && this.fn_3(var1)
            || var1.options.attackKey.isPressed()
            || ActivateKeyGroup.fn_1()
            || ModulesHelper_18.fn_2()
            || AutoBaseMineModule.fn_4()
            || FreecamModule.fn_3() != null
            || this.field_28 != this.field_3.pattern.get()) {
            this.cancel(var1, GuiManager.fn_3("Build stopped", "Đã dừng xây"));
         } else if (this.field_25 && !var1.options.useKey.isPressed()) {
            this.cancel(var1, null);
         } else {
            if (!var1.options.useKey.isPressed()) {
               this.field_23 = true;
            }

            if (this.field_23 && var1.options.useKey.isPressed()) {
               this.cancel(var1, GuiManager.fn_3("Build stopped", "Đã dừng xây"));
            } else {
               if (this.field_4 != null) {
                  if (this.field_6.age > this.field_16) {
                     this.cancel(var1, GuiManager.fn_3("Read timeout", "Đọc sơ đồ quá lâu"));
                     return;
                  }

                  if (!this.field_4.isDone()) {
                     return;
                  }

                  try {
                     this.field_22 = this.field_4.join();
                  } catch (CompletionException var11) {
                     String var3 = var11.getCause() instanceof IOException ? var11.getCause().getMessage() : null;
                     this.cancel(var1, var3 != null ? var3 : GuiManager.fn_3("Invalid schematic", "Sơ đồ không hợp lệ"));
                     return;
                  }

                  this.field_4 = null;
                  this.field_14 = this.field_22.size();

                  for (OffsetStateRecord var14 : this.field_22) {
                     BlockPos var4 = this.field_7.add(var14.offset());
                     if (!this.field_5.isInBuildLimit(var4) || !this.field_5.getWorldBorder().contains(var4)) {
                        this.cancel(var1, GuiManager.fn_3("Out of bounds · ", "Ngoài giới hạn · ") + var4.toShortString());
                        return;
                     }

                     this.field_31 = this.field_31 == null ? new Box(var4) : this.field_31.union(new Box(var4));
                     this.field_21.add(var14);
                  }
               }

               if (this.field_2.walking()) {
                  if (!this.field_3.movable() || !this.field_2.tick(var1, this.field_3.workTurn.get().floatValue())) {
                     this.field_2.stop();
                     this.field_17 = this.field_6.age + 3;
                     return;
                  }

                  if (this.field_2.walking()) {
                     return;
                  }

                  this.field_17 = this.field_6.age + 2;
               }

               if (!ModulesHelper_16.fn_9(var1) && !RangeGroup.fn_17(var1) && this.field_6.age >= this.field_17) {
                  if (this.field_10 != null) {
                     if (ModulesHelper_16.fn_10(var1) || !this.field_5.isChunkLoaded(this.field_10) || !this.field_5.isAir(this.field_10)) {
                        this.cancel(var1, GuiManager.fn_3("Fire not cleared · ", "Chưa dập được lửa · ") + this.field_10.toShortString());
                        return;
                     }

                     this.field_10 = null;
                  }

                  if (this.field_8 != null) {
                     if (ModulesHelper_16.fn_10(var1)
                        || !this.field_5.isChunkLoaded(this.field_8)
                        || !this.fn_5(this.field_5.getBlockState(this.field_8), this.field_11)) {
                        this.cancel(var1, GuiManager.fn_3("Unconfirmed · ", "Chưa xác nhận · ") + this.fn_10(this.field_8, this.field_11));
                        return;
                     }

                     this.field_21.removeFirst();
                     this.field_15++;
                     this.field_18 = this.field_26 = this.field_27 = 0;
                     this.field_8 = this.field_9 = this.field_29 = null;
                     this.field_30.clear();
                  }

                  int var12 = 0;

                  while (!this.field_21.isEmpty() && var12++ < 128) {
                     OffsetStateRecord var15 = this.field_21.getFirst();
                     BlockState var17 = var15.state();
                     BlockPos var5 = this.field_7.add(var15.offset());
                     if (WorkRadiusGroup.field_2.enabled()
                        && (!this.field_5.isChunkLoaded(var5) || !ModulesHelper_32.fn_11(var1, var5) || !this.field_3.inRadius(var1, var5))) {
                        if (++this.field_27 >= this.field_21.size()) {
                           this.cancel(var1, GuiManager.fn_3("Printer · no more reachable blocks", "Printer · hết khối trong tầm"));
                           return;
                        }

                        this.field_21.addLast(this.field_21.removeFirst());
                        this.field_9 = this.field_29 = null;
                     } else {
                        if (!this.field_5.isChunkLoaded(var5)) {
                           this.cancel(var1, GuiManager.fn_3("Chunk not loaded · ", "Chunk chưa tải · ") + var5.toShortString());
                           return;
                        }

                        BlockState var6 = this.field_5.getBlockState(var5);
                        if (!this.fn_5(var6, var17)) {
                           if (!this.field_3.inRadius(var1, var5)) {
                              this.fn_8(var1, var5, var17);
                              return;
                           }

                           if (!ModulesHelper_32.fn_10(var6)) {
                              this.cancel(var1, GuiManager.fn_3("Blocked · ", "Có vật cản · ") + this.fn_10(var5, var17));
                              return;
                           }

                           if (!fn_4(var17)) {
                              this.cancel(var1, GuiManager.fn_3("Place manually · ", "Đặt thủ công · ") + this.fn_10(var5, var17));
                              return;
                           }

                           if (!var5.equals(this.field_9)) {
                              this.field_9 = var5;
                              this.field_18 = this.field_26 = 0;
                              this.field_30.clear();
                           }

                           Item var7 = var17.getBlock().asItem();
                           if (this.field_20 >= 0) {
                              boolean var8 = this.field_6.getInventory().getStack(this.field_20).isOf(var7);
                              this.field_20 = -1;
                              if (!var8) {
                                 this.cancel(var1, GuiManager.fn_3("Check hotbar", "Kiểm tra thanh nhanh"));
                                 return;
                              }
                           }

                           int var20 = this.fn_9(var1, var7);
                           if (var20 == -2) {
                              return;
                           }

                           if (var20 < 0) {
                              if (this.field_6.getInventory().count(var7) == 0
                                 && this.field_6.getInventory().getEmptySlot() >= 0
                                 && this.field_1.request(var1, var7)) {
                                 return;
                              }

                              this.cancel(var1, GuiManager.fn_3("Need on hotbar · ", "Cần trên thanh nhanh · ") + this.fn_10(var5, var17));
                              return;
                           }

                           if (this.field_13 != var20) {
                              ModulesHelper_32.fn_17(var1, var20);
                              this.field_13 = var20;
                              this.field_17 = this.field_6.age + 1;
                              return;
                           }

                           boolean var9 = var6.getBlock() instanceof AbstractFireBlock;
                           BlockHitResult var10 = var9
                              ? ModulesHelper_32.fn_14(var1, var5, false)
                              : this.fn_6(var1, var5, var17, this.field_6.getMainHandStack());
                           if (var10 == null) {
                              this.fn_8(var1, var5, var17);
                              return;
                           }

                           if (!this.field_25) {
                              if (!this.field_6.isOnGround() && !this.field_6.getAbilities().flying) {
                                 return;
                              }

                              if (!var5.equals(this.field_29)) {
                                 this.field_29 = var5;
                                 this.field_26 = 0;
                              }

                              if (++this.field_26 > 90) {
                                 this.cancel(var1, GuiManager.fn_3("View blocked · ", "Bị chắn tầm nhìn · ") + var5.toShortString());
                                 return;
                              }

                              if (!ModulesHelper_13.fn_2(var1, var10.getPos(), this.field_3.workTurn.get().floatValue())) {
                                 return;
                              }

                              var10 = ModulesHelper_13.fn_3(var1, var10);
                              if (var10 == null) {
                                 return;
                              }
                           }

                           if (var9) {
                              if (!ModulesHelper_16.fn_2(var1, var5, var10)) {
                                 this.cancel(var1, GuiManager.fn_3("Aim at fire · ", "Ngắm lửa · ") + var5.toShortString());
                                 return;
                              }

                              this.field_10 = var5;
                              this.field_17 = this.field_6.age + 1;
                              return;
                           }

                           if (!this.fn_7(this.field_6.getMainHandStack(), var10, var5, var17)) {
                              this.field_30.add(this.field_6.getBlockPos());
                              this.fn_8(var1, var5, var17);
                              return;
                           }

                           if (!ModulesHelper_16.fn_1(var1, Hand.MAIN_HAND, var10).isAccepted()) {
                              this.cancel(var1, GuiManager.fn_3("Cannot place · ", "Không đặt được · ") + this.fn_10(var5, var17));
                              return;
                           }

                           RangeGroup.fn_18(var1);
                           this.field_6.swingHand(Hand.MAIN_HAND);
                           this.field_8 = var5;
                           this.field_11 = var17;
                           this.field_17 = this.field_6.age + this.field_3.delayTicks.get().intValue();
                           this.fn_2(this.fn_10(var5, var17));
                           return;
                        }

                        this.field_27 = 0;
                        this.field_15++;
                        this.field_21.removeFirst();
                        this.field_18 = this.field_26 = 0;
                        this.field_9 = this.field_29 = null;
                        this.field_30.clear();
                     }
                  }

                  if (this.field_21.isEmpty()) {
                     for (int var16 = Math.min(this.field_19 + 256, this.field_14); this.field_19 < var16; this.field_19++) {
                        OffsetStateRecord var18 = this.field_22.get(this.field_19);
                        BlockPos var19 = this.field_7.add(var18.offset());
                        if (!this.field_5.isChunkLoaded(var19)
                           || (
                              this.field_24
                                 ? !this.field_5.getBlockState(var19).isOf(var18.state().getBlock())
                                 : !this.field_5.getBlockState(var19).equals(var18.state())
                           )) {
                           this.cancel(var1, GuiManager.fn_3("Recheck · ", "Cần kiểm tra lại · ") + this.fn_10(var19, var18.state()));
                           return;
                        }
                     }

                     if (this.field_19 == this.field_14) {
                        this.cancel(
                           var1,
                           this.field_24
                              ? GuiManager.fn_3("Pattern finished", "Đã xây xong mẫu")
                              : GuiManager.fn_3("Schematic verified", "Đã đối chiếu đủ khối")
                        );
                     }
                  }
               }
            }
         }
      }
   }
}
