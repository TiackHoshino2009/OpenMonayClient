package dev.monayclient.modules;

import dev.monayclient.event.EventHandler;
import dev.monayclient.event.HudRenderEvent;
import dev.monayclient.hud.HudPosition;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public final class BlockNotifierModule extends Module {
   public final Setting<String> blocks = Settings.string("Blocks", "minecraft:spawner");
   public final Setting<HudPosition> position = Settings.vec2i("Position", -1, 8);
   public final Setting<Integer> accentColor = Settings.color("AccentColor");
   private final Set<BlockPos> field_1 = new HashSet<>();
   private final Map<Block, Integer> field_2 = new HashMap<>();
   private Object field_3;
   private String field_4 = "";
   private String field_5 = "";
   private String field_6 = "";
   private int field_7;
   private long field_8;

   public BlockNotifierModule() {
      super("BlockNotifier", ModuleCategory.RENDER);
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(this.blocks, this.position, this.accentColor);
   }

   private void fn_1() {
      this.field_1.clear();
      this.field_2.clear();
      this.field_7 = 0;
      this.field_8 = 0L;
   }

   @Override
   protected void onEnable() {
      this.fn_1();
      this.field_3 = null;
   }

   @Override
   protected void onDisable() {
      this.fn_1();
      this.field_3 = null;
   }

   @Override
   public void tick(MinecraftClient var1) {
      if (var1.world != null && var1.player != null) {
         if (this.field_3 != var1.world || !this.field_4.equals(this.blocks.get())) {
            this.fn_1();
            this.field_3 = var1.world;
            this.field_4 = this.blocks.get();
         }

         if (System.currentTimeMillis() >= this.field_8) {
            HashSet var2 = new HashSet();

            for (String var6 : this.field_4.split("[,;]")) {
               var6 = var6.trim();
               if (!var6.isEmpty() && var2.size() < 20) {
                  var2.add(var6.contains(":") ? var6 : "minecraft:" + var6);
               }
            }

            if (!var2.isEmpty()) {
               BlockPos var13 = var1.player.getBlockPos();

               for (int var14 = 0; var14 < 1024; var14++) {
                  int var15 = this.field_7++ % 35937;
                  if (this.field_7 >= 35937) {
                     this.field_7 = 0;
                  }

                  BlockPos var17 = var13.add(var15 % 33 - 16, var15 / 33 % 33 - 16, var15 / 1089 - 16);
                  if (var1.world.isChunkLoaded(var17)) {
                     Block var7 = var1.world.getBlockState(var17).getBlock();
                     if (var2.contains(Registries.BLOCK.getId(var7).toString()) && this.field_2.getOrDefault(var7, 0) < 3 && !this.field_1.contains(var17)) {
                        boolean var8 = false;

                        for (Direction var12 : Direction.values()) {
                           if (var1.world.getBlockState(var17.offset(var12)).isAir()) {
                              var8 = true;
                              break;
                           }
                        }

                        if (var8) {
                           this.field_1.add(var17);
                           this.field_2.merge(var7, 1, Integer::sum);
                           this.field_5 = var7.getName().getString();
                           this.field_6 = "at " + var17.getX() + ", " + var17.getY() + ", " + var17.getZ();
                           this.field_8 = System.currentTimeMillis() + 10000L;
                           var1.player
                              .sendMessage(
                                 Text.literal("[BlockNotifier] " + this.field_5 + " " + this.field_6)
                                    .styled(var1x -> var1x.withColor(this.accentColor.get() & 16777215)),
                                 false
                              );
                           return;
                        }
                     }
                  }
               }
            }
         }
      } else {
         this.fn_1();
         this.field_3 = null;
      }
   }

   @EventHandler
   public void render(HudRenderEvent var1) {
      if (this.enabled() && System.currentTimeMillis() < this.field_8) {
         MinecraftClient var2 = MinecraftClient.getInstance();
         DrawContext var3 = var1.context();
         TextRenderer var4 = var2.textRenderer;
         int var5 = Math.min(var3.getScaledWindowWidth(), Math.max(170, Math.max(var4.getWidth(this.field_5), var4.getWidth(this.field_6)) + 16));
         int var6 = 40;
         int var7 = this.position.get().x() < 0
            ? (var3.getScaledWindowWidth() - var5) / 2
            : Math.max(0, Math.min(this.position.get().x(), var3.getScaledWindowWidth() - var5));
         int var8 = Math.max(0, Math.min(this.position.get().y(), var3.getScaledWindowHeight() - var6));
         var3.fill(var7, var8, var7 + var5, var8 + var6, -451209201);
         var3.drawTextWithShadow(var4, var4.trimToWidth(this.field_5, var5 - 12), var7 + 6, var8 + 5, this.accentColor.get());
         var3.drawTextWithShadow(var4, var4.trimToWidth(this.field_6, var5 - 12), var7 + 6, var8 + 18, -3355444);
         var3.fill(
            var7 + 6,
            var8 + 34,
            var7 + 6 + (int)((var5 - 12) * Math.max(0.0, Math.min(1.0, (this.field_8 - System.currentTimeMillis()) / 10000.0))),
            var8 + 36,
            this.accentColor.get()
         );
      }
   }
}
