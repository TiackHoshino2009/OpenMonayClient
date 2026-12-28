package dev.monayclient.mixin;

import dev.monayclient.event.Events;
import dev.monayclient.event.ServerConnectEvent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.network.CookieStorage;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ConnectScreen.class)
public abstract class ConnectScreenMixin {
   @Inject(
      method = "connect(Lnet/minecraft/client/MinecraftClient;Lnet/minecraft/client/network/ServerAddress;Lnet/minecraft/client/network/ServerInfo;Lnet/minecraft/client/network/CookieStorage;)V",
      at = @At("HEAD"),
      require = 0
   )
   private void monay$observe(MinecraftClient var1, ServerAddress var2, ServerInfo var3, CookieStorage var4, CallbackInfo var5) {
      Events.SERVER_CONNECT.dispatch(new ServerConnectEvent(var2, var3));
   }
}
