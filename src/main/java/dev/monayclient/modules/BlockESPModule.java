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
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.Map.Entry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

public final class BlockESPModule extends Module {
   public final Setting<Double> renderDistance = Settings.number("RenderDistance", 1.0, 32.0, 8.0, 1.0);
   public final Setting<Double> alpha = Settings.number("Alpha", 1.0, 255.0, 125.0, 1.0);
   public final Setting<Boolean> tracers = Settings.bool("Tracers", false);
   public final Setting<String> blocks = Settings.string(
      "Blocks", "minecraft:diamond_ore=#6BEADB,minecraft:deepslate_diamond_ore=#6BEADB,minecraft:ancient_debris=#FFD700"
   );
   private final Renderer3D field_1 = new Renderer3D(OutlinePostRenderer.field_5, OutlinePostRenderer.field_4);
   private final Map<BlockPos, Integer> field_2 = new LinkedHashMap<>();
   private final Map<String, Integer> field_3 = new HashMap<>();
   private Object field_4;
   private BlockPos field_5;
   private String field_6;
   private int field_7;
   private int field_8;

   public BlockESPModule() {
      super("BlockESP", ModuleCategory.RENDER);
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(this.renderDistance, this.alpha, this.tracers, this.blocks);
   }

   private void fn_1() {
      this.field_2.clear();
      this.field_3.clear();
      this.field_4 = null;
      this.field_5 = null;
      this.field_6 = null;
      this.field_7 = 0;
   }

   @Override
   protected void onEnable() {
      this.fn_1();
   }

   @Override
   protected void onDisable() {
      this.fn_1();
   }

   public static LinkedHashMap<String, Integer> fn_2(String var0) {
      LinkedHashMap var1 = new LinkedHashMap();

      for (String var5 : var0.split("[,;]")) {
         String[] var6 = var5.trim().split("=", 2);
         String var7 = var6[0].trim();
         if (!var7.isEmpty()) {
            int var8 = 16766720;

            try {
               if (var6.length == 2) {
                  var8 = Integer.parseInt(var6[1].trim().replace("#", ""), 16) & 16777215;
               }
            } catch (NumberFormatException var10) {
            }

            var1.put(var7.contains(":") ? var7 : "minecraft:" + var7, var8 | 0xFF000000);
         }
      }

      return var1;
   }

   public static String fn_3(Map<String, Integer> var0) {
      StringJoiner var1 = new StringJoiner(",");
      var0.forEach((var1x, var2) -> var1.add(var1x + "=" + String.format(Locale.ROOT, "#%06X", var2 & 16777215)));
      return var1.toString();
   }

   private void fn_4() {
      LinkedHashMap var1 = fn_2(this.blocks.get());
      if (!var1.keySet().equals(this.field_3.keySet())) {
         this.field_2.clear();
         this.field_7 = 0;
      }

      this.field_3.clear();
      this.field_3.putAll(var1);
      this.field_6 = this.blocks.get();
   }

   private boolean fn_5(MinecraftClient var1, BlockPos var2) {
      for (Direction var6 : Direction.values()) {
         BlockPos var7 = var2.offset(var6);
         if (var1.world.isChunkLoaded(var7) && var1.world.getBlockState(var7).isAir()) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void tick(MinecraftClient var1) {
      if (var1.world != null && var1.player != null) {
         int var2 = Math.min(32, Math.min(this.renderDistance.get().intValue() * 16, var1.options.getClampedViewDistance() * 16));
         BlockPos var3 = var1.player.getBlockPos();
         if (this.field_4 != var1.world || this.field_8 != var2) {
            this.fn_1();
            this.field_4 = var1.world;
            this.field_8 = var2;
         }

         if (!Objects.equals(this.field_6, this.blocks.get())) {
            this.fn_4();
         }

         if (this.field_5 == null || this.field_5.getSquaredDistance(var3) > 64.0) {
            this.field_5 = var3;
            this.field_7 = 0;
            this.field_2.clear();
         }

         if (!this.field_3.isEmpty()) {
            int var4 = 2 * this.field_8 + 1;
            int var5 = 33;
            int var6 = var4 * var4 * var5;

            for (int var7 = 0; var7 < 2048; var7++) {
               int var8 = this.field_7++;
               if (this.field_7 >= var6) {
                  this.field_7 = 0;
               }

               BlockPos var9 = this.field_5.add(var8 % var4 - this.field_8, var8 / var4 / var4 % var5 - 16, var8 / var4 % var4 - this.field_8);
               if (!var1.world.isChunkLoaded(var9)) {
                  this.field_2.remove(var9);
               } else {
                  Integer var10 = this.field_3.get(Registries.BLOCK.getId(var1.world.getBlockState(var9).getBlock()).toString());
                  if (var10 != null && this.fn_5(var1, var9)) {
                     if (this.field_2.size() < 4096 || this.field_2.containsKey(var9)) {
                        this.field_2.put(var9, var10);
                     }
                  } else {
                     this.field_2.remove(var9);
                  }
               }
            }
         }
      } else {
         this.fn_1();
      }
   }

   @EventHandler
   public void render(Render2DEvent var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      Render3DEvent var3 = var1.context();
      if (this.enabled() && var2.world != null && var2.player != null && this.field_4 == var2.world && var3.matrixStack() != null) {
         Matrix4f var4 = new Matrix4f(RenderPassExecutor.field_2);
         boolean var5 = RenderPassExecutor.field_1;
         RenderPassExecutor.field_2.set(var3.projectionMatrix());
         RenderPassExecutor.field_1 = true;

         try {
            this.field_1.begin();
            Vec3d var6 = var3.camera().getCameraPos();
            int var7 = 0;

            for (Entry var9 : this.field_2.entrySet()) {
               BlockPos var10 = (BlockPos)var9.getKey();
               if (var7 >= 1024) {
                  break;
               }

               if (var2.world.isChunkLoaded(var10) && this.fn_5(var2, var10)) {
                  Integer var11 = this.field_3.get(Registries.BLOCK.getId(var2.world.getBlockState(var10).getBlock()).toString());
                  if (var11 != null) {
                     Box var12 = new Box(var10);
                     this.fn_6(var12, var11, var6);
                     var7++;
                  }
               }
            }

            for (Entity var17 : var2.world.getEntities()) {
               if (var7 >= 1024) {
                  break;
               }

               if (var17 instanceof ItemFrameEntity && !(var17.squaredDistanceTo(var2.player) > (double)this.field_8 * this.field_8)) {
                  Integer var18 = this.field_3.get(Registries.ENTITY_TYPE.getId(var17.getType()).toString());
                  if (var18 != null) {
                     this.fn_6(var17.getBoundingBox().expand(0.02), var18, var6);
                     var7++;
                  }
               }
            }

            this.field_1.render(var3.matrixStack());
         } finally {
            RenderPassExecutor.field_2.set(var4);
            RenderPassExecutor.field_1 = var5;
         }
      }
   }

   private void fn_6(Box var1, int var2, Vec3d var3) {
      TextFormatUtil var4 = new TextFormatUtil(var2 >> 16 & 0xFF, var2 >> 8 & 0xFF, var2 & 0xFF, this.alpha.get().intValue());
      this.field_1.boxOutline(var1.minX, var1.minY, var1.minZ, var1.maxX, var1.maxY, var1.maxZ, var4, 0);
      if (this.tracers.get()) {
         this.field_1
            .line(
               var3.x,
               var3.y,
               var3.z,
               var1.getCenter().x,
               var1.getCenter().y,
               var1.getCenter().z,
               new TextFormatUtil(var2 >> 16 & 0xFF, var2 >> 8 & 0xFF, var2 & 0xFF, 255)
            );
      }
   }
}
