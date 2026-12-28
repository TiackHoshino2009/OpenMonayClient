package dev.monayclient.modules;

import dev.monayclient.event.EventHandler;
import dev.monayclient.event.Render2DEvent;
import dev.monayclient.event.Render3DEvent;
import dev.monayclient.format.TextFormatUtil;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.render.OutlinePostRenderer;
import dev.monayclient.render.RenderPassExecutor;
import dev.monayclient.render.Renderer3D;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.WorldChunk;
import org.joml.Matrix4f;

public final class StorageESPModule extends Module {
   private static final List<Block> field_1 = List.of(
      Blocks.CHEST,
      Blocks.TRAPPED_CHEST,
      Blocks.ENDER_CHEST,
      Blocks.SHULKER_BOX,
      Blocks.WHITE_SHULKER_BOX,
      Blocks.ORANGE_SHULKER_BOX,
      Blocks.MAGENTA_SHULKER_BOX,
      Blocks.LIGHT_BLUE_SHULKER_BOX,
      Blocks.YELLOW_SHULKER_BOX,
      Blocks.LIME_SHULKER_BOX,
      Blocks.PINK_SHULKER_BOX,
      Blocks.GRAY_SHULKER_BOX,
      Blocks.LIGHT_GRAY_SHULKER_BOX,
      Blocks.CYAN_SHULKER_BOX,
      Blocks.PURPLE_SHULKER_BOX,
      Blocks.BLUE_SHULKER_BOX,
      Blocks.BROWN_SHULKER_BOX,
      Blocks.GREEN_SHULKER_BOX,
      Blocks.RED_SHULKER_BOX,
      Blocks.BLACK_SHULKER_BOX,
      Blocks.BARREL,
      Blocks.FURNACE,
      Blocks.BLAST_FURNACE,
      Blocks.SMOKER,
      Blocks.SPAWNER,
      Blocks.ENCHANTING_TABLE,
      Blocks.PISTON,
      Blocks.STICKY_PISTON,
      Blocks.HOPPER,
      Blocks.DROPPER,
      Blocks.DISPENSER,
      Blocks.BREWING_STAND
   );
   public final Setting<Double> renderDistance = Settings.number("RenderDistance", 1.0, 32.0, 8.0, 1.0);
   public final Setting<Double> alpha = Settings.number("Alpha", 1.0, 255.0, 125.0, 1.0);
   public final Setting<Boolean> tracers = Settings.bool("Tracers", false);
   private final Map<Block, Setting<Integer>> field_2 = new LinkedHashMap<>();
   private final Renderer3D field_3 = new Renderer3D(OutlinePostRenderer.field_5, OutlinePostRenderer.field_4);
   private final List<BlockEntity> field_4 = new ArrayList<>();
   private ClientWorld field_5;
   private int field_6;
   private int field_7;
   private int field_8;
   private int field_9;

   public StorageESPModule() {
      super("StorageESP", ModuleCategory.RENDER);

      for (Block var2 : field_1) {
         this.field_2.put(var2, Settings.color(Registries.BLOCK.getId(var2).getPath()));
      }
   }

   @Override
   public List<Setting<?>> settings() {
      ArrayList var1 = new ArrayList();
      var1.add(this.renderDistance);
      var1.add(this.alpha);
      var1.add(this.tracers);
      var1.addAll(this.field_2.values());
      return List.copyOf(var1);
   }

   @Override
   protected void onDisable() {
      this.field_4.clear();
      this.field_5 = null;
      this.field_6 = 0;
   }

   @Override
   public void tick(MinecraftClient var1) {
      if (var1.world != null && var1.player != null) {
         int var2 = Math.min(this.renderDistance.get().intValue(), var1.options.getClampedViewDistance() + 3);
         ChunkPos var3 = var1.player.getChunkPos();
         if (this.field_5 != var1.world
            || this.field_7 != var3.x
            || this.field_8 != var3.z
            || var2 != this.field_9
            || var1.player.age >= this.field_6
            || this.field_6 - var1.player.age > 4) {
            this.field_5 = var1.world;
            this.field_6 = var1.player.age + 4;
            this.field_7 = var3.x;
            this.field_8 = var3.z;
            this.field_9 = var2;
            this.field_4.clear();

            for (int var4 = this.field_7 - var2; var4 <= this.field_7 + var2; var4++) {
               for (int var5 = this.field_8 - var2; var5 <= this.field_8 + var2; var5++) {
                  WorldChunk var6 = this.field_5.getChunkManager().getWorldChunk(var4, var5, false);
                  if (var6 != null) {
                     for (BlockEntity var8 : var6.getBlockEntities().values()) {
                        if (!var8.isRemoved() && this.field_2.containsKey(var8.getCachedState().getBlock())) {
                           this.field_4.add(var8);
                        }
                     }
                  }
               }
            }
         }
      } else {
         this.onDisable();
      }
   }

   @EventHandler
   public void render(Render2DEvent var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      Render3DEvent var3 = var1.context();
      if (this.enabled() && var2.world != null && var2.world == this.field_5 && var2.player != null && var3.matrixStack() != null && !this.field_4.isEmpty()) {
         Camera var4 = var3.camera();
         Vec3d var5 = var4.getCameraPos().add(Vec3d.fromPolar(var4.getPitch(), var4.getYaw()).multiply(0.14));
         Matrix4f var6 = new Matrix4f(RenderPassExecutor.field_2);
         boolean var7 = RenderPassExecutor.field_1;
         RenderPassExecutor.field_2.set(var3.projectionMatrix());
         RenderPassExecutor.field_1 = true;

         try {
            this.field_3.begin();

            for (BlockEntity var9 : this.field_4) {
               if (!var9.isRemoved() && var9.getWorld() == this.field_5) {
                  Setting var10 = this.field_2.get(var9.getCachedState().getBlock());
                  if (var10 != null) {
                     BlockPos var11 = var9.getPos();
                     int var12 = (Integer)var10.get();
                     int var13 = ((var12 >>> 24) * this.alpha.get().intValue() + 127) / 255;
                     if (var13 != 0) {
                        TextFormatUtil var14 = new TextFormatUtil(var12 >> 16 & 0xFF, var12 >> 8 & 0xFF, var12 & 0xFF, var13);
                        double var15 = var11.getX();
                        double var17 = var11.getY();
                        double var19 = var11.getZ();
                        this.field_3.boxOutline(var15 + 0.1, var17 + 0.05, var19 + 0.1, var15 + 0.9, var17 + 0.85, var19 + 0.9, var14, 0);
                        if (this.tracers.get()) {
                           this.field_3
                              .line(
                                 var5.x,
                                 var5.y,
                                 var5.z,
                                 var15 + 0.5,
                                 var17 + 0.45,
                                 var19 + 0.5,
                                 new TextFormatUtil(var12 >> 16 & 0xFF, var12 >> 8 & 0xFF, var12 & 0xFF, Math.min(var12 >>> 24, var13 * 2))
                              );
                        }
                     }
                  }
               }
            }

            this.field_3.render(var3.matrixStack(), 1.5F);
         } finally {
            RenderPassExecutor.field_2.set(var6);
            RenderPassExecutor.field_1 = var7;
         }
      }
   }
}
