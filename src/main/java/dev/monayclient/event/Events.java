package dev.monayclient.event;

import java.util.Optional;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.entity.LivingEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.util.math.BlockPos;

public final class Events {
   public static final EventBus<Packet<?>> PACKET_RECEIVE = new EventBus<>();
   public static final EventBus<Packet<?>> PACKET_SEND = new EventBus<>();
   public static final EventBus<Packet<?>> CHUNK_DATA_PACKET = new EventBus<>();
   public static final EventBus<Packet<?>> ENTITY_SPAWN_PACKET = new EventBus<>();
   public static final EventBus<Boolean> PLAYER_TICK = new EventBus<>();
   public static final EventBus<Boolean> SEND_MOVEMENT_PACKETS = new EventBus<>();
   public static final EventBus<Boolean> GAME_JOIN = new EventBus<>();
   public static final EventBus<Boolean> ENTITY_STATUS = new EventBus<>();
   public static final EventBus<Float> CAMERA_UPDATE = new EventBus<>();
   public static final EventBus<Boolean> CHUNK_BORDER_RENDER = new EventBus<>();
   public static final EventBus<BlockPos> CHUNK_OCCLUSION = new EventBus<>();
   public static final EventBus<BlockBreakEvent> BLOCK_INTERACT = new EventBus<>();
   public static final EventBus<ServerConnectEvent> SERVER_CONNECT = new EventBus<>();
   public static final EventBus<EntityMoveEvent> ENTITY_CHANGE_LOOK = new EventBus<>();
   public static final EventBus<Boolean> DISCONNECTED_SCREEN = new EventBus<>();
   public static final EventBus<Boolean> HEIGHT_CONTEXT = new EventBus<>();
   public static final EventBus<Boolean> HELD_ITEM_RENDER = new EventBus<>();
   public static final EventBus<KeyEvent> KEY_INPUT = new EventBus<>();
   public static final EventBus<Boolean> IN_GAME_HUD = new EventBus<>();
   public static final EventBus<Boolean> LIGHTING_PROVIDER = new EventBus<>();
   public static final EventBus<Boolean> CLIENT_TICK = new EventBus<>();
   public static final EventBus<Boolean> AFTER_ITEM_USE = new EventBus<>();
   public static final EventBus<Boolean> CLIENT_STOP = new EventBus<>();
   public static final EventBus<LivingEntity> HAND_SWING_ENTITY = new EventBus<>();
   public static final EventBus<Optional<Screen>> SET_SCREEN = new EventBus<>();
   public static final EventBus<MouseButtonEvent> MOUSE_BUTTON = new EventBus<>();
   public static final EventBus<Boolean> RENDER_SYSTEM = new EventBus<>();
   public static final EventBus<Boolean> SCREEN_BACKGROUND = new EventBus<>();
   public static final EventBus<Boolean> TEAM_DECORATE = new EventBus<>();
   public static final EventBus<Boolean> TEXT_VISIT = new EventBus<>();
   public static final EventBus<Boolean> WORLD_CHUNK = new EventBus<>();
   public static final EventBus<Boolean> WORLD_RENDER = new EventBus<>();
   public static final EventBus<CancellableEvent> MOUSE_LOOK = new EventBus<>();
   public static final EventBus<RotationOverrideEvent> CAMERA_ROTATION = new EventBus<>();
   public static final EventBus<SwingDurationEvent> HAND_SWING_DURATION = new EventBus<>();
   public static final EventBus<PlayerSkinEvent> PLAYER_SKIN = new EventBus<>();

   private Events() {
   }
}
