package dev.monayclient.event;

import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;

public record ServerConnectEvent(ServerAddress address, ServerInfo info) {
}
