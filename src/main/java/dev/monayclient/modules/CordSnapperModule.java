package dev.monayclient.modules;

import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import org.lwjgl.glfw.GLFW;

public final class CordSnapperModule extends Module {
   private final Setting<Double> activateKey = Settings.number("ActivateKey", -1.0, 348.0, -1.0, 1.0);
   private boolean field_1;
   private int field_2;

   public CordSnapperModule() {
      super("CordSnapper", ModuleCategory.MISC);
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(this.activateKey);
   }

   @Override
   public void tick(MinecraftClient var1) {
      if (this.field_2 > 0) {
         this.field_2--;
      }

      if (var1.player != null && var1.world != null && var1.currentScreen == null && var1.player.isAlive()) {
         int var2 = this.activateKey.get().intValue();
         boolean var3 = var2 >= 32 && var2 <= 348 && GLFW.glfwGetKey(var1.getWindow().getHandle(), var2) == 1;
         boolean var4 = var3 && !this.field_1;
         this.field_1 = var3;
         if (var4 && this.field_2 <= 0) {
            BlockPos var5 = var1.player.getBlockPos();
            String var6 = var1.world.getRegistryKey().getValue().toString();

            String var7 = switch (var6) {
               case "minecraft:overworld" -> "Overworld";
               case "minecraft:the_nether" -> "Nether";
               case "minecraft:the_end" -> "End";
               default -> var6;
            };
            String var10 = "X: " + var5.getX() + ", Y: " + var5.getY() + ", Z: " + var5.getZ() + " (" + var7 + ")";
            var1.keyboard.setClipboard(var10);
            var1.player.sendMessage(Text.literal("[MonayClient] Copied: " + var10).styled(var0 -> var0.withColor(16766720)), false);
            this.field_2 = 40;
         }
      } else {
         this.field_1 = false;
      }
   }

   @Override
   protected void onDisable() {
      this.field_1 = false;
      this.field_2 = 0;
   }
}
