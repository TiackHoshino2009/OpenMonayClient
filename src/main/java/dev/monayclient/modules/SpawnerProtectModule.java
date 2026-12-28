package dev.monayclient.modules;

import dev.monayclient.MonayClient;
import dev.monayclient.event.EventHandler;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.WorldEventS2CPacket;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;

public final class SpawnerProtectModule extends Module {
   private final Setting<Boolean> ignoreFriends = Settings.bool("IgnoreFriends", true);
   private final Setting<Double> criticalDistance = Settings.number("CriticalDistance", 4.0, 20.0, 8.0, 1.0);
   private final Setting<Double> emergencyDistance = Settings.number("EmergencyDistance", 2.0, 10.0, 4.0, 1.0);
   private final Setting<Double> confirmationDelay = Settings.number("ConfirmationDelay", 20.0, 100.0, 30.0, 1.0);
   private final Setting<Double> worldLoadDelay = Settings.number("WorldLoadDelay", 20.0, 200.0, 60.0, 10.0);
   private final Setting<Double> breakThreshold = Settings.number("BreakThreshold", 1.0, 20.0, 5.0, 1.0);
   private final Setting<Boolean> blockBreakDetection = Settings.bool("BlockBreakDetection", false);
   private final Setting<Boolean> sound = Settings.bool("Sound", true);
   private final Setting<Integer> color = Settings.color("Color");
   private final Set<BlockPos> field_1 = new HashSet<>();
   private Object field_2;
   private BlockPos field_3;
   private int field_4;
   private int field_5;
   private int field_6;
   private int field_7;
   private int field_8;
   private int field_9;
   private UUID field_10;

   public SpawnerProtectModule() {
      super("SpawnerProtect", ModuleCategory.MISC);
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(
         this.ignoreFriends,
         this.criticalDistance,
         this.emergencyDistance,
         this.confirmationDelay,
         this.worldLoadDelay,
         this.blockBreakDetection,
         this.breakThreshold,
         this.sound,
         this.color
      );
   }

   private void fn_1() {
      this.field_2 = null;
      this.field_3 = null;
      this.field_1.clear();
      this.field_4 = this.field_5 = this.field_6 = this.field_7 = this.field_8 = this.field_9 = 0;
      this.field_10 = null;
   }

   @Override
   protected void onEnable() {
      this.fn_1();
   }

   @Override
   protected void onDisable() {
      this.fn_1();
   }

   private void fn_2(MinecraftClient var1, String var2) {
      MutableText var3 = Text.literal("[SpawnerProtect] " + var2).styled(var1x -> var1x.withColor(this.color.get() & 16777215));
      var1.player.sendMessage(var3, false);
      var1.player.sendMessage(var3, true);
      if (this.sound.get()) {
         var1.player.playSound((SoundEvent)SoundEvents.BLOCK_NOTE_BLOCK_PLING.value(), 0.7F, 1.0F);
      }
   }

   @EventHandler
   public void blockBreak(Packet<?> var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (this.enabled()
         && this.blockBreakDetection.get()
         && var2.player != null
         && var2.world != null
         && this.field_2 == var2.world
         && this.field_5 <= 0
         && !this.field_1.isEmpty()) {
         if (var1 instanceof WorldEventS2CPacket var3
            && var3.getEventId() == 2001
            && this.field_1.stream().anyMatch(var2x -> var2x.getSquaredDistance(var3.getPos()) <= this.criticalDistance.get() * this.criticalDistance.get())) {
            this.field_9 = 100;
            if (++this.field_8 >= this.breakThreshold.get()) {
               this.fn_2(var2, "Nearby block break threshold reached");
               this.field_8 = 0;
            }
         }
      }
   }

   @Override
   public void tick(MinecraftClient var1) {
      if (var1.world != null && var1.player != null) {
         BlockPos var2 = var1.player.getBlockPos();
         if (this.field_2 != var1.world || this.field_3 == null || this.field_3.getSquaredDistance(var2) > 2500.0) {
            this.fn_1();
            this.field_2 = var1.world;
            this.field_3 = var2;
            this.field_5 = this.worldLoadDelay.get().intValue();
         }

         if (this.field_5 > 0) {
            this.field_5--;
         } else {
            if (this.field_9 > 0 && --this.field_9 == 0) {
               this.field_8 = 0;
            }

            if (this.field_3.getSquaredDistance(var2) > 16.0) {
               this.field_3 = var2;
               this.field_4 = 0;
               this.field_1.clear();
            }

            for (int var3 = 0; var3 < 1024; var3++) {
               int var4 = this.field_4++;
               if (this.field_4 >= 35937) {
                  this.field_4 = 0;
               }

               BlockPos var5 = this.field_3.add(var4 % 33 - 16, var4 / 33 % 33 - 16, var4 / 1089 - 16);
               if (var1.world.isChunkLoaded(var5) && var1.world.getBlockEntity(var5) instanceof MobSpawnerBlockEntity) {
                  this.field_1.add(var5);
               } else {
                  this.field_1.remove(var5);
               }
            }

            FriendsModule var14 = null;

            for (Module var17 : MonayClient.MODULES.all()) {
               if (var17 instanceof FriendsModule var6) {
                  var14 = var6;
                  break;
               }
            }

            PlayerEntity var16 = null;
            BlockPos var18 = null;
            double var19 = Double.POSITIVE_INFINITY;

            for (PlayerEntity var9 : var1.world.getPlayers()) {
               if (var9 != var1.player && var9.isAlive() && !var9.isSpectator() && (!this.ignoreFriends.get() || var14 == null || !var14.isFriend(var9))) {
                  for (BlockPos var11 : this.field_1) {
                     double var12 = var9.squaredDistanceTo(var11.getX() + 0.5, var11.getY() + 0.5, var11.getZ() + 0.5);
                     if (var12 < var19) {
                        var19 = var12;
                        var16 = var9;
                        var18 = var11;
                     }
                  }
               }
            }

            if (var16 != null && !(var19 > Math.pow(Math.max(this.criticalDistance.get(), this.emergencyDistance.get()), 2.0))) {
               if (!var16.getUuid().equals(this.field_10)) {
                  this.field_10 = var16.getUuid();
                  this.field_6 = this.field_7 = 0;
               }

               int var20 = var19 <= this.emergencyDistance.get() * this.emergencyDistance.get() ? 2 : 1;
               if (this.field_6 < this.confirmationDelay.get().intValue()) {
                  this.field_6++;
               }

               if (this.field_6 >= this.confirmationDelay.get().intValue() && var20 > this.field_7) {
                  this.field_7 = var20;
                  this.fn_2(
                     var1,
                     (var20 == 2 ? "Emergency: " : "Warning: ")
                        + var16.getName().getString()
                        + " near spawner at "
                        + var18.getX()
                        + ", "
                        + var18.getY()
                        + ", "
                        + var18.getZ()
                  );
               }
            } else {
               this.field_10 = null;
               this.field_6 = this.field_7 = 0;
            }
         }
      } else {
         this.fn_1();
      }
   }
}
