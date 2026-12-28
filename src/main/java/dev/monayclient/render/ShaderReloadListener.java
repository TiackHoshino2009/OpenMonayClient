package dev.monayclient.render;

import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.client.MinecraftClient;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;
import org.slf4j.LoggerFactory;

public final class ShaderReloadListener implements SimpleSynchronousResourceReloadListener {
   public Identifier getFabricId() {
      return Identifier.of("monayclient", "custom_shaders");
   }

   public void reload(ResourceManager var1) {
      if (RenderSystem.isOnRenderThread()) {
         fn_1();
      } else {
         MinecraftClient.getInstance().execute(ShaderReloadListener::fn_1);
      }
   }

   private static void fn_1() {
      try {
         RenderPassExecutor.fn_2();
      } catch (RuntimeException | LinkageError var1) {
         LoggerFactory.getLogger("MonayClient").warn("Shader cleanup skipped", var1);
      }
   }
}
