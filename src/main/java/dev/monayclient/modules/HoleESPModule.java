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
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;
import org.joml.Matrix4f;

public final class HoleESPModule extends Module {
   public final Setting<Double> renderDistance = Settings.number("RenderDistance", 1.0, 32.0, 8.0, 1.0);
   public final Setting<Double> minDepth = Settings.number("MinDepth", 1.0, 20.0, 4.0, 1.0);
   public final Setting<Boolean> n1x1Holes = Settings.bool("1x1Holes", true);
   public final Setting<Boolean> n3x1Holes = Settings.bool("3x1Holes", true);
   public final Setting<Double> alpha = Settings.number("Alpha", 1.0, 255.0, 120.0, 1.0);
   private final Setting<Integer> bedrockColor = Settings.color("BedrockColor");
   private final Setting<Integer> mixedColor = Settings.color("MixedColor", -23296);
   private final Map<PosWLRecord, Boolean> field_1 = new LinkedHashMap<>();
   private final Renderer3D field_2 = new Renderer3D(OutlinePostRenderer.field_5, OutlinePostRenderer.field_4);
   private Object field_3;
   private BlockPos field_4;
   private int field_5;
   private int field_6;
   private int field_7;

   public HoleESPModule() {
      super("HoleESP", ModuleCategory.RENDER);
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(this.renderDistance, this.minDepth, this.n1x1Holes, this.n3x1Holes, this.alpha, this.bedrockColor, this.mixedColor);
   }

   private void fn_1() {
      this.field_1.clear();
      this.field_3 = null;
      this.field_4 = null;
      this.field_5 = 0;
   }

   @Override
   protected void onEnable() {
      this.fn_1();
   }

   @Override
   protected void onDisable() {
      this.fn_1();
   }

   private int fn_2(MinecraftClient var1, BlockPos var2) {
      if (!var1.world.isChunkLoaded(var2)) {
         return 0;
      }

      BlockState var3 = var1.world.getBlockState(var2);
      return var3.isOf(Blocks.BEDROCK) ? 2 : (!var3.isOf(Blocks.OBSIDIAN) && !var3.isOf(Blocks.CRYING_OBSIDIAN) && !var3.isOf(Blocks.RESPAWN_ANCHOR) ? 0 : 1);
   }

   private boolean fn_3(MinecraftClient var1, BlockPos var2) {
      return var1.world.isChunkLoaded(var2) && var1.world.getBlockState(var2).isAir();
   }

   private int fn_4(MinecraftClient var1, PosWLRecord var2) {
      int var3 = 2;
      BlockPos var4 = var2.pos();

      for (int var5 = 0; var5 < var2.w(); var5++) {
         for (int var6 = 0; var6 < var2.fn_1(); var6++) {
            BlockPos var7 = var4.add(var5, 0, var6);

            for (int var8 = 0; var8 < this.field_7; var8++) {
               if (!this.fn_3(var1, var7.up(var8))) {
                  return 0;
               }
            }

            var3 = Math.min(var3, this.fn_2(var1, var7.down()));
            if (var3 == 0) {
               return 0;
            }
         }
      }

      for (int var11 = 0; var11 < var2.w(); var11++) {
         var3 = Math.min(var3, this.fn_2(var1, var4.add(var11, 0, -1)));
         var3 = Math.min(var3, this.fn_2(var1, var4.add(var11, 0, var2.fn_1())));
      }

      for (int var12 = 0; var12 < var2.fn_1(); var12++) {
         var3 = Math.min(var3, this.fn_2(var1, var4.add(-1, 0, var12)));
         var3 = Math.min(var3, this.fn_2(var1, var4.add(var2.w(), 0, var12)));
      }

      return var3;
   }

   private void fn_5(MinecraftClient var1, PosWLRecord var2, boolean var3) {
      int var4 = var3 ? this.fn_4(var1, var2) : 0;
      if (var4 == 0) {
         this.field_1.remove(var2);
      } else if (this.field_1.size() < 2048 || this.field_1.containsKey(var2)) {
         this.field_1.put(var2, var4 == 2);
      }
   }

   @Override
   public void tick(MinecraftClient var1) {
      if (var1.world != null && var1.player != null) {
         int var2 = Math.min(32, this.renderDistance.get().intValue() * 16);
         int var3 = Math.max(2, this.minDepth.get().intValue());
         BlockPos var4 = var1.player.getBlockPos();
         if (this.field_3 != var1.world || this.field_4 == null || this.field_4.getSquaredDistance(var4) > 64.0 || this.field_6 != var2 || this.field_7 != var3
            )
          {
            this.fn_1();
            this.field_3 = var1.world;
            this.field_4 = var4;
            this.field_6 = var2;
            this.field_7 = var3;
         }

         int var5 = 2 * var2 + 1;
         int var6 = var5 * var5 * 33;

         for (int var7 = 0; var7 < 512; var7++) {
            int var8 = this.field_5++;
            if (this.field_5 >= var6) {
               this.field_5 = 0;
            }

            BlockPos var9 = this.field_4.add(var8 % var5 - var2, var8 / var5 / var5 - 16, var8 / var5 % var5 - var2);
            this.fn_5(var1, new PosWLRecord(var9, 1, 1), this.n1x1Holes.get());
            this.fn_5(var1, new PosWLRecord(var9, 3, 1), this.n3x1Holes.get());
            this.fn_5(var1, new PosWLRecord(var9, 1, 3), this.n3x1Holes.get());
         }
      } else {
         this.fn_1();
      }
   }

   @EventHandler
   public void render(Render2DEvent var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      Render3DEvent var3 = var1.context();
      if (this.enabled() && var2.world != null && var2.player != null && this.field_3 == var2.world && var3.matrixStack() != null) {
         Matrix4f var4 = new Matrix4f(RenderPassExecutor.field_2);
         boolean var5 = RenderPassExecutor.field_1;
         RenderPassExecutor.field_2.set(var3.projectionMatrix());
         RenderPassExecutor.field_1 = true;

         try {
            this.field_2.begin();
            int var6 = 0;

            for (PosWLRecord var8 : this.field_1.keySet()) {
               if (var6 >= 512) {
                  break;
               }

               if (var8.w() == 1 && var8.fn_1() == 1 ? this.n1x1Holes.get() : this.n3x1Holes.get()) {
                  int var9 = this.fn_4(var2, var8);
                  if (var9 != 0) {
                     BlockPos var10 = var8.pos();
                     int var11 = var9 == 2 ? this.bedrockColor.get() : this.mixedColor.get();
                     TextFormatUtil var12 = new TextFormatUtil(var11 >> 16 & 0xFF, var11 >> 8 & 0xFF, var11 & 0xFF, this.alpha.get().intValue());
                     this.field_2
                        .boxOutline(
                           var10.getX(), var10.getY(), var10.getZ(), var10.getX() + var8.w(), var10.getY() + this.field_7, var10.getZ() + var8.fn_1(), var12, 0
                        );
                     var6++;
                  }
               }
            }

            this.field_2.render(var3.matrixStack());
         } finally {
            RenderPassExecutor.field_2.set(var4);
            RenderPassExecutor.field_1 = var5;
         }
      }
   }
}
