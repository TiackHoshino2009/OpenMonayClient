package dev.monayclient.modules;

import dev.monayclient.event.EventHandler;
import dev.monayclient.event.HudRenderEvent;
import dev.monayclient.event.Render2DEvent;
import dev.monayclient.event.Render3DEvent;
import dev.monayclient.format.TextFormatUtil;
import dev.monayclient.gui.GuiCanvas;
import dev.monayclient.gui.GuiManager;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.render.OutlinePostRenderer;
import dev.monayclient.render.RenderPassExecutor;
import dev.monayclient.render.Renderer3D;
import dev.monayclient.render.ShapeMode;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.Camera;
import net.minecraft.client.world.ClientChunkManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.WorldChunk;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public final class SpawnerESPModule extends Module {
   public final Setting<Double> range = Settings.number("Range", 1.0, 256.0, 96.0, 1.0);
   public final Setting<ShapeMode> shapeMode = Settings.enumValue("ShapeMode", ShapeMode.Both);
   public final Setting<Double> fillOpacity = Settings.number("FillOpacity", 0.0, 255.0, 65.0, 1.0);
   public final Setting<Double> lineWidth = Settings.number("LineWidth", 1.0, 5.0, 1.5, 0.5);
   public final Setting<Boolean> tracers = Settings.bool("Tracers", false);
   public final Setting<Integer> color = Settings.color("Color");
   private final Setting<Integer> sMPColor = Settings.color("SMPColor", -29848);
   private final Setting<Boolean> mobName = Settings.bool("MobName", true);
   private final Setting<Integer> trialColor = Settings.color("TrialColor", -10951458);
   private final Setting<AllNormalEnum> spawnerFilter = Settings.enumValue("SpawnerFilter", AllNormalEnum.All);
   private final Setting<Boolean> showLabel = Settings.bool("ShowLabel", true);
   private final Setting<Boolean> renderColumn = Settings.bool("RenderColumn", true);
   private final Setting<Boolean> worldHeight = Settings.bool("WorldHeight", false);
   private final Setting<Boolean> labelCoords = Settings.bool("LabelCoords", false);
   private final Setting<Double> columnBottomY = Settings.number("ColumnBottomY", -64.0, 319.0, -64.0, 1.0);
   private final Setting<Double> columnTopY = Settings.number("ColumnTopY", -64.0, 320.0, 90.0, 1.0);
   private final Setting<Double> columnWidth = Settings.number("ColumnWidth", 0.1, 2.0, 0.25, 0.05);
   private final Setting<Double> labelScale = Settings.number("LabelScale", 0.6, 1.6, 1.0, 0.1);
   private final Setting<Double> maxMarkers = Settings.number("MaxMarkers", 1.0, 256.0, 64.0, 1.0);
   private final List<Setting<?>> field_1 = List.of(
      this.range,
      this.spawnerFilter,
      this.showLabel,
      this.mobName,
      this.labelCoords,
      this.labelScale,
      this.renderColumn,
      this.worldHeight,
      this.columnBottomY,
      this.columnTopY,
      this.columnWidth,
      this.shapeMode,
      this.fillOpacity,
      this.lineWidth,
      this.tracers,
      this.maxMarkers,
      this.color,
      this.sMPColor,
      this.trialColor
   );
   private final Renderer3D field_2 = new Renderer3D(OutlinePostRenderer.field_5, OutlinePostRenderer.field_4);
   private static final SmpMobRecord field_3 = new SmpMobRecord(false, "");
   private final List<PosTrialSmpRecord> field_4 = new ArrayList<>();
   private final List<XYTitleRecord> field_5 = new ArrayList<>();
   private ClientWorld field_6;
   private int field_7;

   private SmpMobRecord fn_1(BlockPos var1) {
      if (!(this.field_6.getBlockEntity(var1) instanceof MobSpawnerBlockEntity var3)) {
         return field_3;
      } else {
         NbtCompound var4 = var3.createNbt(this.field_6.getRegistryManager());
         boolean var5 = var4.getShort("MinSpawnDelay", (short)0) == 32767
            && var4.getShort("MaxSpawnDelay", (short)0) == 32767
            && var4.contains("MaxNearbyEntities")
            && var4.getShort("MaxNearbyEntities", (short)0) == 0;
         String var6 = var4.getCompoundOrEmpty("SpawnData").getCompoundOrEmpty("entity").getString("id", "");
         Identifier var7 = Identifier.tryParse(var6);
         String var8 = var7 == null ? "" : Registries.ENTITY_TYPE.getOptionalValue(var7).map(var0 -> var0.getName().getString()).orElse("");
         return new SmpMobRecord(var5, var8);
      }
   }

   public SpawnerESPModule() {
      super("SpawnerESP", ModuleCategory.RENDER);
   }

   @Override
   public List<Setting<?>> settings() {
      return this.field_1;
   }

   @Override
   protected void onDisable() {
      this.field_4.clear();
      this.field_5.clear();
      this.field_6 = null;
      this.field_7 = 0;
   }

   public int results() {
      return this.field_4.size();
   }

   @Override
   public void tick(MinecraftClient var1) {
      if (this.field_6 != var1.world || var1.player == null) {
         this.onDisable();
         this.field_6 = var1.world;
      }

      if (this.field_6 != null && var1.player != null && --this.field_7 <= 0) {
         this.field_7 = 6;
         this.field_4.clear();
         int var2 = (int)Math.ceil(this.range.get() / 16.0);
         ChunkPos var3 = var1.player.getChunkPos();
         ClientChunkManager var4 = this.field_6.getChunkManager();
         var2 = Math.min(var2, var1.options.getClampedViewDistance() + 2);

         for (int var5 = var3.x - var2; var5 <= var3.x + var2; var5++) {
            for (int var6 = var3.z - var2; var6 <= var3.z + var2; var6++) {
               WorldChunk var7 = var4.getWorldChunk(var5, var6, false);
               if (var7 != null) {
                  for (BlockPos var9 : var7.getBlockEntityPositions()) {
                     double var10 = var1.player.squaredDistanceTo(Vec3d.ofCenter(var9));
                     if (!(var10 > this.range.get() * this.range.get())) {
                        BlockState var12 = var7.getBlockState(var9);
                        boolean var13 = var12.isOf(Blocks.TRIAL_SPAWNER);
                        if (var13 || var12.isOf(Blocks.SPAWNER)) {
                           SmpMobRecord var14 = var13 ? field_3 : this.fn_1(var9);
                           AllNormalEnum var15 = var13 ? AllNormalEnum.Trial : (var14.smp() ? AllNormalEnum.SMP : AllNormalEnum.Normal);
                           if (this.spawnerFilter.get() == AllNormalEnum.All || this.spawnerFilter.get() == var15) {
                              this.field_4.add(new PosTrialSmpRecord(var9.toImmutable(), var13, var14.smp(), var14.mob(), var10));
                           }
                        }
                     }
                  }
               }
            }
         }

         this.field_4.sort(Comparator.comparingDouble(PosTrialSmpRecord::dist));
         if (this.field_4.size() > this.maxMarkers.get().intValue()) {
            this.field_4.subList(this.maxMarkers.get().intValue(), this.field_4.size()).clear();
         }
      }
   }

   @EventHandler
   public void render(Render2DEvent var1) {
      this.field_5.clear();
      MinecraftClient var2 = MinecraftClient.getInstance();
      Render3DEvent var3 = var1.context();
      if (this.enabled()
         && this.field_6 != null
         && var2.world == this.field_6
         && var2.player != null
         && var3.matrixStack() != null
         && !var2.options.hudHidden
         && !this.field_4.isEmpty()) {
         Camera var4 = var3.camera();
         Vec3d var5 = var4.getCameraPos();
         Vec3d var6 = var5.add(Vec3d.fromPolar(var4.getPitch(), var4.getYaw()).multiply(0.15));
         Matrix4f var7 = new Matrix4f(RenderPassExecutor.field_2);
         Matrix4f var8 = new Matrix4f(var3.projectionMatrix()).mul(var3.positionMatrix());
         boolean var9 = RenderPassExecutor.field_1;
         RenderPassExecutor.field_2.set(var3.projectionMatrix());
         RenderPassExecutor.field_1 = true;

         try {
            this.field_2.begin();

            for (PosTrialSmpRecord var11 : this.field_4) {
               BlockPos var12 = var11.pos();
               if (this.field_6.isChunkLoaded(var12) && this.field_6.getBlockState(var12).isOf(var11.trial() ? Blocks.TRIAL_SPAWNER : Blocks.SPAWNER)) {
                  int var13 = var11.trial() ? this.trialColor.get() : (var11.smp() ? this.sMPColor.get() : this.color.get());
                  TextFormatUtil var14 = new TextFormatUtil(var13 >> 16 & 0xFF, var13 >> 8 & 0xFF, var13 & 0xFF, var13 >>> 24);
                  TextFormatUtil var15 = new TextFormatUtil(var14.field_15, var14.field_16, var14.field_17, this.fillOpacity.get().intValue());
                  double var16 = var12.getX() + 0.5;
                  double var18 = var12.getY();
                  double var20 = var12.getZ() + 0.5;
                  this.field_2.box(var16 - 0.5, var18, var20 - 0.5, var16 + 0.5, var18 + 1.0, var20 + 0.5, var15, var14, this.shapeMode.get(), 0);
                  if (this.renderColumn.get()) {
                     double var22 = this.columnWidth.get() * 0.5;
                     double var24 = this.worldHeight.get()
                        ? this.field_6.getBottomY()
                        : Math.max(this.field_6.getBottomY(), Math.min(this.columnBottomY.get(), this.columnTopY.get()));
                     double var26 = this.worldHeight.get()
                        ? this.field_6.getTopYInclusive() + 1
                        : Math.min(this.field_6.getTopYInclusive() + 1, Math.max(this.columnBottomY.get(), this.columnTopY.get()));
                     if (var26 > var24) {
                        this.field_2
                           .box(
                              var16 - var22,
                              var24,
                              var20 - var22,
                              var16 + var22,
                              var26,
                              var20 + var22,
                              new TextFormatUtil(var14.field_15, var14.field_16, var14.field_17, var15.field_18 / 3),
                              new TextFormatUtil(var14.field_15, var14.field_16, var14.field_17, var14.field_18 / 2),
                              this.shapeMode.get(),
                              0
                           );
                     }
                  }

                  if (this.tracers.get()) {
                     this.field_2.line(var16, var18 + 0.5, var20, var6.x, var6.y, var6.z, var14);
                  }

                  if (this.showLabel.get() && this.field_5.size() < 24) {
                     Vector4f var31 = new Vector4f((float)(var16 - var5.x), (float)(var18 + 1.26 - var5.y), (float)(var20 - var5.z), 1.0F).mul(var8);
                     if (!(var31.w <= 0.05F) && !(Math.abs(var31.x) > var31.w) && !(Math.abs(var31.y) > var31.w)) {
                        String var23 = var11.trial() ? GuiManager.fn_3("Trial Spawner", "Lồng thử thách") : GuiManager.fn_3("Spawner", "Lồng sinh quái");
                        if (var11.smp()) {
                           var23 = "SMP?  " + var23;
                        }

                        if (this.mobName.get() && !var11.mob().isBlank()) {
                           var23 = var23 + "  ·  " + var11.mob();
                        }

                        var23 = var23 + "   " + Math.round(var2.player.getEntityPos().distanceTo(Vec3d.ofCenter(var12))) + " m";
                        if (this.labelCoords.get()) {
                           var23 = var23 + "   " + var12.getX() + " / " + var12.getY() + " / " + var12.getZ();
                        }

                        this.field_5.add(new XYTitleRecord(0.5F + 0.5F * var31.x / var31.w, 0.5F - 0.5F * var31.y / var31.w, var23, var13 | 0xFF000000));
                     }
                  }
               }
            }

            this.field_2.render(var3.matrixStack(), this.lineWidth.get().floatValue());
         } finally {
            RenderPassExecutor.field_2.set(var7);
            RenderPassExecutor.field_1 = var9;
         }
      }
   }

   @EventHandler
   public void hud(HudRenderEvent var1) {
      if (!this.field_5.isEmpty() && this.field_6 == MinecraftClient.getInstance().world) {
         DrawContext var2 = var1.context();
         float var3 = var2.getScaledWindowWidth();
         float var4 = var2.getScaledWindowHeight();
         float var5 = this.labelScale.get().floatValue();
         ArrayList<float[]> var6 = new ArrayList<>();

         try (GuiCanvas var7 = new GuiCanvas(var2)) {
            for (XYTitleRecord var9 : this.field_5) {
               String var10 = GuiCanvas.fn_8(var9.title(), 10.0F * var5, var3 - 24.0F * var5);
               float var11 = GuiCanvas.fn_7(var10, 10.0F * var5) + 18.0F * var5;
               float var12 = 17.0F * var5;
               float var13 = Math.clamp(var9.x() * var3 - var11 / 2.0F, 2.0F, var3 - var11 - 2.0F);
               float var14 = Math.clamp(var9.y() * var4 - var12, 2.0F, var4 - var12 - 2.0F);
               boolean var15 = false;

               for (float[] var17 : var6) {
                  if (var13 < var17[2] && var13 + var11 > var17[0] && var14 < var17[3] && var14 + var12 > var17[1]) {
                     var15 = true;
                     break;
                  }
               }

               if (!var15) {
                  var6.add(new float[]{var13, var14, var13 + var11, var14 + var12});
                  var7.panel(var13, var14, var11, var12, 6.0F * var5, var9.color(), -317712866);
                  var7.center(var10, var13 + var11 / 2.0F, var14 + var12 / 2.0F, 10.0F * var5, -1);
               }
            }
         }
      }
   }
}
