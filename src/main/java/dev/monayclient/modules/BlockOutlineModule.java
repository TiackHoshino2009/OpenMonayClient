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
import java.awt.Color;
import java.util.List;
import net.minecraft.block.ShapeContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;

public final class BlockOutlineModule extends Module {
   public final Setting<ShapeBlockEnum> style = Settings.enumValue("Style", ShapeBlockEnum.Shape);
   public final Setting<Integer> color = new Setting<>("Color", -922757376, var0 -> var0);
   public final Setting<Double> width = Settings.number("Width", 1.0, 10.0, 2.5, 0.5);
   public final Setting<Boolean> rainbow = Settings.bool("Rainbow", false);
   public final Setting<Double> rainbowSpeed = Settings.number("RainbowSpeed", 1.0, 10.0, 3.0, 1.0);
   public final Setting<Boolean> pulse = Settings.bool("Pulse", false);
   public final Setting<Boolean> fill = Settings.bool("Fill", false);
   public final Setting<Integer> fillPaletteColor = new Setting<>("FillPalette Color", 687855360, var0 -> var0);
   public final Setting<Boolean> fillFollowsColor = Settings.bool("FillFollowsColor", true);
   public final Setting<Boolean> smooth = Settings.bool("Smooth", true);
   private final Renderer3D field_1 = new Renderer3D(OutlinePostRenderer.field_7, OutlinePostRenderer.field_6);
   private VoxelShape field_2 = VoxelShapes.empty();
   private BlockPos field_3;
   private Direction field_4 = Direction.UP;
   private double field_5;
   private double field_6;
   private double field_7;
   private double field_8;
   private long field_9;
   private Object field_10;

   public BlockOutlineModule() {
      super("BlockOutline", ModuleCategory.RENDER);
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(
         this.style, this.color, this.width, this.rainbow, this.rainbowSpeed, this.pulse, this.fill, this.fillPaletteColor, this.fillFollowsColor, this.smooth
      );
   }

   private void fn_1() {
      this.field_3 = null;
      this.field_8 = 0.0;
      this.field_2 = VoxelShapes.empty();
      this.field_9 = 0L;
   }

   @Override
   protected void onEnable() {
      this.fn_1();
   }

   @Override
   protected void onDisable() {
      this.fn_1();
      this.field_10 = null;
   }

   @EventHandler
   public void render(Render2DEvent var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      Render3DEvent var3 = var1.context();
      if (this.field_10 != var2.world) {
         this.fn_1();
         this.field_10 = var2.world;
      }

      if (this.enabled() && var2.world != null && var2.player != null && var3.matrixStack() != null) {
         long var4 = System.nanoTime();
         double var6 = this.field_9 == 0L ? 0.016666666666666666 : Math.min(0.1, (var4 - this.field_9) / 1.0E9);
         this.field_9 = var4;
         BlockPos var8 = null;
         if (var2.crosshairTarget instanceof BlockHitResult var9 && var9.getType() == Type.BLOCK) {
            BlockPos var27 = var9.getBlockPos();
            VoxelShape var11 = var2.world.getBlockState(var27).getOutlineShape(var2.world, var27, ShapeContext.of(var2.player));
            if (!var11.isEmpty()) {
               var8 = var27;
               this.field_2 = var11;
               this.field_4 = var9.getSide();
            }
         }

         if (var8 != null) {
            if (this.field_3 == null || var8.getSquaredDistance(this.field_5, this.field_6, this.field_7) > 6.25 || !this.smooth.get()) {
               this.field_5 = var8.getX();
               this.field_6 = var8.getY();
               this.field_7 = var8.getZ();
            }

            double var25 = -Math.expm1(-var6 * 22.0);
            this.field_5 = this.field_5 + (var8.getX() - this.field_5) * var25;
            this.field_6 = this.field_6 + (var8.getY() - this.field_6) * var25;
            this.field_7 = this.field_7 + (var8.getZ() - this.field_7) * var25;
         }

         this.field_3 = var8;
         double var26 = var8 == null ? 0.0 : 1.0;
         this.field_8 = this.smooth.get() ? this.field_8 + (var26 - this.field_8) * -Math.expm1(-var6 * 16.0) : var26;
         if (Math.abs(this.field_8 - var26) < 0.01) {
            this.field_8 = var26;
         }

         if (!(this.field_8 <= 0.0) && !this.field_2.isEmpty()) {
            double var28 = this.field_8 * (this.pulse.get() ? 0.65 + 0.35 * Math.sin(System.currentTimeMillis() / 350.0) : 1.0);
            int var13 = this.color.get();
            int var14 = var13 & 16777215;
            if (this.rainbow.get()) {
               var14 = Color.HSBtoRGB((float)(System.currentTimeMillis() % 20000L * this.rainbowSpeed.get() / 20000.0 % 1.0), 0.75F, 1.0F) & 16777215;
            }

            TextFormatUtil var15 = fn_2(var14, (int)((var13 >>> 24) * var28));
            int var16 = this.fillPaletteColor.get();
            TextFormatUtil var17 = fn_2(this.fillFollowsColor.get() ? var14 : var16, (int)((var16 >>> 24) * var28));
            Matrix4f var18 = new Matrix4f(RenderPassExecutor.field_2);
            boolean var19 = RenderPassExecutor.field_1;
            float var20 = GL11.glGetFloat(2849);
            RenderPassExecutor.field_2.set(var3.projectionMatrix());
            RenderPassExecutor.field_1 = true;

            try {
               this.field_1.begin();
               VoxelShape var21 = this.style.get() == ShapeBlockEnum.Block ? VoxelShapes.fullCube() : this.field_2;
               if (this.style.get() == ShapeBlockEnum.Face) {
                  this.fn_3(var21.getBoundingBox(), var15, var17);
               } else {
                  var21.forEachEdge(
                     (var2x, var4x, var6x, var8x, var10, var12) -> this.field_1
                        .line(
                           this.field_5 + var2x,
                           this.field_6 + var4x,
                           this.field_7 + var6x,
                           this.field_5 + var8x,
                           this.field_6 + var10,
                           this.field_7 + var12,
                           var15
                        )
                  );
                  if (this.fill.get()) {
                     var21.forEachBox(
                        (var2x, var4x, var6x, var8x, var10, var12) -> this.field_1
                           .filledBox(
                              this.field_5 + var2x,
                              this.field_6 + var4x,
                              this.field_7 + var6x,
                              this.field_5 + var8x,
                              this.field_6 + var10,
                              this.field_7 + var12,
                              var17,
                              0
                           )
                     );
                  }
               }

               GL11.glLineWidth(this.width.get().floatValue() * Math.max(1.0F, var2.getWindow().getFramebufferWidth() / 1920.0F));
               this.field_1.render(var3.matrixStack());
            } finally {
               GL11.glLineWidth(var20);
               RenderPassExecutor.field_2.set(var18);
               RenderPassExecutor.field_1 = var19;
            }
         }
      }
   }

   private static TextFormatUtil fn_2(int var0, int var1) {
      return new TextFormatUtil(var0 >> 16 & 0xFF, var0 >> 8 & 0xFF, var0 & 0xFF, var1);
   }

   private void fn_3(Box var1, TextFormatUtil var2, TextFormatUtil var3) {
      double var4 = this.field_5 + var1.minX;
      double var6 = this.field_6 + var1.minY;
      double var8 = this.field_7 + var1.minZ;
      double var10 = this.field_5 + var1.maxX;
      double var12 = this.field_6 + var1.maxY;
      double var14 = this.field_7 + var1.maxZ;

      double[][] var16 = switch (this.field_4) {
         case DOWN -> new double[][]{{var4, var6, var8}, {var10, var6, var8}, {var10, var6, var14}, {var4, var6, var14}};
         case UP -> new double[][]{{var4, var12, var8}, {var4, var12, var14}, {var10, var12, var14}, {var10, var12, var8}};
         case NORTH -> new double[][]{{var4, var6, var8}, {var4, var12, var8}, {var10, var12, var8}, {var10, var6, var8}};
         case SOUTH -> new double[][]{{var4, var6, var14}, {var10, var6, var14}, {var10, var12, var14}, {var4, var12, var14}};
         case WEST -> new double[][]{{var4, var6, var8}, {var4, var6, var14}, {var4, var12, var14}, {var4, var12, var8}};
         case EAST -> new double[][]{{var10, var6, var8}, {var10, var12, var8}, {var10, var12, var14}, {var10, var6, var14}};
         default -> throw new MatchException(null, null);
      };

      for (int var17 = 0; var17 < 4; var17++) {
         double[] var18 = var16[var17];
         double[] var19 = var16[(var17 + 1) % 4];
         this.field_1.line(var18[0], var18[1], var18[2], var19[0], var19[1], var19[2], var2);
      }

      if (this.fill.get()) {
         this.field_1
            .quad(
               var16[0][0],
               var16[0][1],
               var16[0][2],
               var16[1][0],
               var16[1][1],
               var16[1][2],
               var16[2][0],
               var16[2][1],
               var16[2][2],
               var16[3][0],
               var16[3][1],
               var16[3][2],
               var3
            );
      }
   }
}
