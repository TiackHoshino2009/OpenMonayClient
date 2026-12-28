package dev.monayclient.mixin;

import dev.monayclient.event.Events;
import dev.monayclient.modules.HitToneGroup;
import dev.monayclient.modules.WatermarkGroup;
import dev.monayclient.modules.WingsGroup;
import dev.monayclient.scan.AntiVanishModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityDamageS2CPacket;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.network.packet.s2c.play.GameJoinS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
public abstract class ClientPlayNetworkHandlerMixin {
   @Inject(method = "sendChatCommand(Ljava/lang/String;)V", at = @At("HEAD"), require = 1)
   private void monay$rtp(String var1, CallbackInfo var2) {
      AntiVanishModule.fn_2(var1);
   }

   @Inject(method = "onChunkData(Lnet/minecraft/network/packet/s2c/play/ChunkDataS2CPacket;)V", at = @At("TAIL"), require = 0)
   private void monay$chunk(ChunkDataS2CPacket var1, CallbackInfo var2) {
      Events.CHUNK_DATA_PACKET.dispatch(var1);
   }

   @Inject(method = "onEntitySpawn(Lnet/minecraft/network/packet/s2c/play/EntitySpawnS2CPacket;)V", at = @At("TAIL"), require = 0)
   private void monay$spawn(EntitySpawnS2CPacket var1, CallbackInfo var2) {
      Events.ENTITY_SPAWN_PACKET.dispatch(var1);
   }

   @Inject(method = "onGameJoin(Lnet/minecraft/network/packet/s2c/play/GameJoinS2CPacket;)V", at = @At("TAIL"), require = 0)
   private void monay$join(GameJoinS2CPacket var1, CallbackInfo var2) {
      Events.GAME_JOIN.dispatch(true);
   }

   @Inject(method = "onEntityDamage(Lnet/minecraft/network/packet/s2c/play/EntityDamageS2CPacket;)V", at = @At("TAIL"), require = 1)
   private void monay$damage(EntityDamageS2CPacket var1, CallbackInfo var2) {
      HitToneGroup.fn_6(var1);
   }

   @Inject(method = "onEntityStatus(Lnet/minecraft/network/packet/s2c/play/EntityStatusS2CPacket;)V", at = @At("TAIL"), require = 0)
   private void monay$status(EntityStatusS2CPacket var1, CallbackInfo var2) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      if (var3.world != null && (var1.getStatus() == 3 || var1.getStatus() == 35)) {
         HitToneGroup.fn_8(var1.getEntity(var3.world), var1.getStatus());
      }

      if (var3.world != null && var1.getStatus() == 35) {
         WatermarkGroup.fn_10(var1.getEntity(var3.world));
      }

      if (var3.world != null && var1.getStatus() == 35) {
         WingsGroup.fn_5(var1.getEntity(var3.world));
      }

      if (var3.world != null && var3.player != null && var1.getStatus() == 35 && var1.getEntity(var3.world) == var3.player) {
         Events.ENTITY_STATUS.dispatch(true);
      }
   }
}
