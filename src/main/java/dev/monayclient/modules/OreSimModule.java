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
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

public final class OreSimModule extends Module {
   private final Setting<String> seed = Settings.string("Seed", "");
   private final Setting<Double> chunkRange = Settings.number("ChunkRange", 1.0, 10.0, 5.0, 1.0);
   private final Setting<Boolean> airCheckOnLoad = Settings.bool("AirCheckOnLoad", false);
   private final Setting<Boolean> airCheckRecheck = Settings.bool("AirCheckRecheck", true);
   private final Setting<Boolean> tracers = Settings.bool("Tracers", false);
   private final Setting<String> selectedOres = Settings.string("SelectedOres", "");
   private final Setting<Integer> color = Settings.color("Color");
   private final Renderer3D field_1 = new Renderer3D(OutlinePostRenderer.field_5, OutlinePostRenderer.field_4);
   private final Map<BlockPos, String> field_2 = new LinkedHashMap<>();
   private Object field_3;
   private String field_4;
   private int field_5;
   private int field_6;
   private int field_7;
   private static final List<NameLowHighRecord> field_8 = List.of(
      new NameLowHighRecord("diamond", -64, 16, 7, false),
      new NameLowHighRecord("ancient_debris", 8, 24, 2, true),
      new NameLowHighRecord("gold", -64, 32, 4, false),
      new NameLowHighRecord("redstone", -64, 15, 8, false),
      new NameLowHighRecord("iron", -64, 72, 10, false),
      new NameLowHighRecord("emerald", -16, 256, 3, false)
   );

   public OreSimModule() {
      super("OreSim", ModuleCategory.RENDER);
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(this.seed, this.chunkRange, this.airCheckOnLoad, this.airCheckRecheck, this.tracers, this.selectedOres, this.color);
   }

   private void fn_1() {
      this.field_2.clear();
      this.field_3 = null;
      this.field_4 = null;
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

   @Override
   public void tick(MinecraftClient var1) {
      if (var1.world != null && var1.player != null) {
         long var2;
         try {
            var2 = Long.parseLong(this.seed.get().trim());
         } catch (NumberFormatException var21) {
            this.fn_1();
            return;
         }

         int var4 = this.chunkRange.get().intValue();
         int var5 = var1.player.getBlockX() >> 4;
         int var6 = var1.player.getBlockZ() >> 4;
         String var7 = this.seed.get() + "|" + this.selectedOres.get() + "|" + var4 + "|" + this.airCheckOnLoad.get();
         if (this.field_3 != var1.world || !Objects.equals(var7, this.field_4) || var5 != this.field_5 || var6 != this.field_6) {
            this.fn_1();
            this.field_3 = var1.world;
            this.field_4 = var7;
            this.field_5 = var5;
            this.field_6 = var6;
         }

         HashSet var8 = new HashSet();

         for (String var12 : this.selectedOres.get().toLowerCase(Locale.ROOT).split("[,;]")) {
            var8.add(var12.trim().replace("minecraft:", "").replace("_ore", ""));
         }

         int var22 = 2 * var4 + 1;
         boolean var23 = var1.world.getRegistryKey().getValue().getPath().equals("the_nether");

         for (int var24 = 0; var24 < 2 && this.field_7 < var22 * var22; var24++) {
            int var25 = this.field_7++;
            int var13 = this.field_5 + var25 % var22 - var4;
            int var14 = this.field_6 + var25 / var22 - var4;

            for (NameLowHighRecord var16 : field_8) {
               if (var16.nether() == var23 && var8.contains(var16.name())) {
                  Random var17 = new Random(var2 ^ var13 * 341873128712L ^ var14 * 132897987541L ^ var16.name().hashCode());

                  for (int var18 = 0; var18 < var16.count(); var18++) {
                     int var19 = var16.low() + var17.nextInt(var16.high() - var16.low() + 1);
                     BlockPos var20 = new BlockPos(var13 * 16 + var17.nextInt(16), var19, var14 * 16 + var17.nextInt(16));
                     if (var19 >= var1.world.getBottomY()
                        && var19 < var1.world.getBottomY() + var1.world.getHeight()
                        && (!this.airCheckOnLoad.get() || var1.world.isChunkLoaded(var20) && !var1.world.getBlockState(var20).isAir())) {
                        this.field_2.put(var20, var16.name());
                     }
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
      if (this.enabled() && var2.world != null && var2.player != null && this.field_3 == var2.world && var3.matrixStack() != null) {
         Matrix4f var4 = new Matrix4f(RenderPassExecutor.field_2);
         boolean var5 = RenderPassExecutor.field_1;
         RenderPassExecutor.field_2.set(var3.projectionMatrix());
         RenderPassExecutor.field_1 = true;

         try {
            this.field_1.begin();
            int var6 = this.color.get();
            int var7 = 0;
            TextFormatUtil var8 = new TextFormatUtil(var6 >> 16 & 0xFF, var6 >> 8 & 0xFF, var6 & 0xFF, 150);
            Vec3d var9 = var3.camera().getCameraPos();

            for (BlockPos var11 : this.field_2.keySet()) {
               if (var7 >= 1024) {
                  break;
               }

               if (var2.world.isChunkLoaded(var11)) {
                  boolean var12 = false;

                  for (Direction var16 : Direction.values()) {
                     BlockPos var17 = var11.offset(var16);
                     if (var2.world.isChunkLoaded(var17) && var2.world.getBlockState(var17).isAir()) {
                        var12 = true;
                        break;
                     }
                  }

                  if (var12 && (!this.airCheckRecheck.get() || !var2.world.getBlockState(var11).isAir())) {
                     this.field_1.blockOutline(var11.getX(), var11.getY(), var11.getZ(), var8, 0);
                     if (this.tracers.get()) {
                        this.field_1.line(var9.x, var9.y, var9.z, var11.getX() + 0.5, var11.getY() + 0.5, var11.getZ() + 0.5, var8);
                     }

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
}
