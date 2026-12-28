package dev.monayclient.event;

import dev.monayclient.modules.StreamerModeGroup;
import dev.monayclient.render.RenderHelper_10;
import dev.monayclient.render.Renderer3D;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.AfterEntities;
import net.minecraft.client.MinecraftClient;

public final class LifecycleHooks {
   public static final EventBus<HudRenderEvent> field_1 = new EventBus<>();
   public static final EventBus<Render2DEvent> field_2 = new EventBus<>();

   private LifecycleHooks() {
   }

   public static void fn_1() {
      WorldRenderEvents.AFTER_ENTITIES.register((AfterEntities)var0 -> {
         Render3DEvent var1 = new Render3DEvent(var0);
         if (MinecraftClient.getInstance().world != null) {
            RenderHelper_10.fn_2(var1.positionMatrix(), var1.projectionMatrix(), var1.tickCounter().getTickProgress(false), var1.camera(), false);
            Renderer3D.fn_5(var1.projectionMatrix(), var1.positionMatrix());
            field_2.dispatch(new Render2DEvent(var1));
         }
      });
      HudRenderCallback.EVENT.register((HudRenderCallback)(var0, var1) -> {
         MinecraftClient var2 = MinecraftClient.getInstance();
         if (!StreamerModeGroup.fn_1() && var2.player != null && !var2.options.hudHidden && var2.currentScreen == null) {
            field_1.dispatch(new HudRenderEvent(var0, var1.getTickProgress(false)));
         }
      });
   }
}
