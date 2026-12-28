package dev.monayclient.modules;

import dev.monayclient.event.LifecycleHooks;
import dev.monayclient.event.Render2DEvent;
import dev.monayclient.event.Render3DEvent;
import dev.monayclient.gui.GuiManager;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.module.ModuleManager;
import dev.monayclient.render.WorldDrawSession;
import dev.monayclient.scan.SusHudOverlay;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Unload;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.block.BarrelBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.GlazedTerracottaBlock;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;
import org.joml.Matrix4f;

public final class MapPixelsGroup extends Module {
   private static final EnumMap<SweetBerryESPRotatedDeepslatEnum, MapPixelsGroup> field_1 = new EnumMap<>(SweetBerryESPRotatedDeepslatEnum.class);
   private static final LinkedHashSet<ChunkPos> field_2 = new LinkedHashSet<>();
   private static final Map<ChunkPos, EnumMap<SweetBerryESPRotatedDeepslatEnum, ModulesHelper_26>> field_3 = new LinkedHashMap<>();
   private static final EnumSet<SweetBerryESPRotatedDeepslatEnum> field_4 = EnumSet.noneOf(SweetBerryESPRotatedDeepslatEnum.class);
   private static Object field_5;
   private static int field_6;
   private static int field_7;
   private final SweetBerryESPRotatedDeepslatEnum field_8;
   private final Setting<Double> mapPixels = Settings.number("MapPixels", 72.0, 212.0, 112.0, 4.0);
   private final Setting<Boolean> regionHeader = Settings.bool("RegionHeader", true);
   private final Setting<Double> chunks = Settings.number("Chunks", 1.0, 10.0, 5.0, 1.0);
   private final Setting<Double> minimumBlocks = Settings.number("Minimum blocks", 1.0, 64.0, 1.0, 1.0);
   private final Setting<Double> maxMarkers = Settings.number("Max markers", 4.0, 256.0, 72.0, 1.0);
   private final Setting<Integer> color = Settings.color("Color");
   private final Setting<Boolean> tracers = Settings.bool("Tracers", false);
   private final Setting<Boolean> nearestCoordinates = Settings.bool("Nearest coordinates", true);

   private MapPixelsGroup(SweetBerryESPRotatedDeepslatEnum var1) {
      super(var1.name(), ModuleCategory.RENDER);
      this.field_8 = var1;
   }

   @Override
   public List<Setting<?>> settings() {
      return this.field_8 == SweetBerryESPRotatedDeepslatEnum.RegionMap
         ? List.of(this.chunks, this.mapPixels, this.regionHeader, this.color)
         : List.of(this.chunks, this.minimumBlocks, this.color, this.tracers, this.nearestCoordinates, this.maxMarkers);
   }

   @Override
   protected void onEnable() {
      field_4.add(this.field_8);
      fn_1();
   }

   @Override
   protected void onDisable() {
      field_4.remove(this.field_8);
      fn_1();
   }

   private static void fn_1() {
      field_2.clear();
      field_6 = 0;
      field_3.clear();
   }

   public static void registerModules(ModuleManager var0) {
      for (SweetBerryESPRotatedDeepslatEnum var4 : SweetBerryESPRotatedDeepslatEnum.values()) {
         MapPixelsGroup var5 = new MapPixelsGroup(var4);
         field_1.put(var4, var5);
         var0.register(var5);
      }

      ClientChunkEvents.CHUNK_UNLOAD.register((Unload)(var0x, var1) -> {
         if (field_5 == var0x) {
            field_2.remove(var1.getPos());
            field_3.remove(var1.getPos());
         }
      });
      ClientTickEvents.END_CLIENT_TICK.register(MapPixelsGroup::fn_9);
      LifecycleHooks.field_2.register(var0x -> fn_10(var0x.context()));
      HudRenderCallback.EVENT.register((HudRenderCallback)(var0x, var1) -> fn_11(MinecraftClient.getInstance(), var0x));
   }

   public static void fn_2(WorldChunk var0, BlockState var1, BlockState var2) {
      if (var0.getWorld() == field_5 && !field_4.isEmpty() && (fn_6(var1) || fn_6(var2))) {
         ChunkPos var3 = var0.getPos();
         field_3.remove(var3);
         field_2.addFirst(var3);
      }
   }

   public static int fn_3(String var0, ChunkPos var1) {
      EnumMap var2 = field_3.get(var1);
      ModulesHelper_26 var3 = var2 == null ? null : (ModulesHelper_26)var2.get(SweetBerryESPRotatedDeepslatEnum.valueOf(var0));
      return var3 == null ? 0 : var3.field_2;
   }

   private static boolean fn_4(Block var0) {
      return var0 instanceof ChestBlock || var0 instanceof BarrelBlock || var0 instanceof ShulkerBoxBlock || var0 == Blocks.ENDER_CHEST;
   }

   private static boolean fn_5(SweetBerryESPRotatedDeepslatEnum var0, BlockState var1) {
      Block var2 = var1.getBlock();

      return switch (var0) {
         case SweetBerryESP -> var2 == Blocks.SWEET_BERRY_BUSH && var1.get(Properties.AGE_3) == 3;
         case RotatedDeepslateESP -> var2 == Blocks.DEEPSLATE && var1.contains(Properties.AXIS) && var1.get(Properties.AXIS) != Axis.Y;
         case PistonESP -> var2 == Blocks.PISTON || var2 == Blocks.STICKY_PISTON || var2 == Blocks.MOVING_PISTON;
         case GlazedV5 -> var2 instanceof GlazedTerracottaBlock;
         case RegionMap -> false;
      };
   }

   private static boolean fn_6(BlockState var0) {
      if (var0.isAir()) {
         return false;
      }

      for (SweetBerryESPRotatedDeepslatEnum var2 : field_4) {
         if (fn_5(var2, var0)) {
            return true;
         }
      }

      return false;
   }

   private static EnumMap<SweetBerryESPRotatedDeepslatEnum, ModulesHelper_26> fn_7(WorldChunk var0) {
      EnumMap<SweetBerryESPRotatedDeepslatEnum, ModulesHelper_26> var1 = new EnumMap<>(SweetBerryESPRotatedDeepslatEnum.class);
      ChunkPos var2 = var0.getPos();
      ChunkSection[] var3 = var0.getSectionArray();
      int var4 = var2.getStartX();
      int var5 = var2.getStartZ();

      for (int var6 = 0; var6 < var3.length; var6++) {
         ChunkSection var7 = var3[var6];
         if (var7 != null && !var7.isEmpty() && var7.hasAny(MapPixelsGroup::fn_6)) {
            int var8 = var0.getBottomY() + var6 * 16;

            for (int var9 = 0; var9 < 16; var9++) {
               for (int var10 = 0; var10 < 16; var10++) {
                  for (int var11 = 0; var11 < 16; var11++) {
                     BlockState var12 = var7.getBlockState(var11, var9, var10);
                     if (!var12.isAir()) {
                        for (SweetBerryESPRotatedDeepslatEnum var14 : field_4) {
                           if (fn_5(var14, var12)) {
                              var1.computeIfAbsent(var14, var0x -> new ModulesHelper_26()).take(var11 + var4, var9 + var8, var10 + var5);
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      return var1;
   }

   private static int fn_8(ChunkPos var0, ChunkPos var1) {
      return Math.max(Math.abs(var0.x - var1.x), Math.abs(var0.z - var1.z));
   }

   private static void fn_9(MinecraftClient var0) {
      if (field_5 != var0.world) {
         fn_1();
         field_5 = var0.world;
      }

      if (var0.player != null
         && var0.world != null
         && !field_4.isEmpty()
         && (field_4.size() != 1 || !field_4.contains(SweetBerryESPRotatedDeepslatEnum.RegionMap))) {
         ChunkPos var1 = var0.player.getChunkPos();
         int var2 = 1;

         for (SweetBerryESPRotatedDeepslatEnum var4 : field_4) {
            var2 = Math.max(var2, field_1.get(var4).chunks.get().intValue());
         }

         int var11 = Math.min(var2, var0.options.getClampedViewDistance());
         if (field_7 != var11) {
            field_7 = var11;
            fn_1();
         }

         if (--field_6 <= 0 && field_2.isEmpty()) {
            field_3.keySet().removeIf(var3 -> fn_8(var3, var1) > var11 || !var0.world.isChunkLoaded(var3.x, var3.z));

            for (int var12 = 0; var12 <= var11; var12++) {
               for (int var5 = -var12; var5 <= var12; var5++) {
                  for (int var6 = -var12; var6 <= var12; var6++) {
                     if (Math.max(Math.abs(var5), Math.abs(var6)) == var12) {
                        ChunkPos var7 = new ChunkPos(var1.x + var5, var1.z + var6);
                        if (var0.world.isChunkLoaded(var7.x, var7.z)) {
                           field_2.add(var7);
                        }
                     }
                  }
               }
            }

            field_6 = 80;
         }

         long var13 = System.nanoTime();
         Iterator var14 = field_2.iterator();

         for (int var15 = 0; var14.hasNext() && var15 < 6; var15++) {
            ChunkPos var8 = (ChunkPos)var14.next();
            var14.remove();
            WorldChunk var9 = var0.world.getChunkManager().getWorldChunk(var8.x, var8.z, false);
            if (var9 != null && fn_8(var8, var1) <= var11) {
               EnumMap var10 = fn_7(var9);
               if (var10.isEmpty()) {
                  field_3.remove(var8);
               } else {
                  field_3.put(var8, var10);
               }

               if (System.nanoTime() - var13 > 1100000L) {
                  break;
               }
            } else {
               field_3.remove(var8);
            }
         }
      }
   }

   private static void fn_10(Render3DEvent var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.player != null && !field_3.isEmpty() && var0.matrixStack() != null && field_5 == var1.world) {
         Vec3d var2 = var0.camera().getCameraPos();
         ChunkPos var3 = var1.player.getChunkPos();
         Matrix4f var4 = var0.matrixStack().peek().getPositionMatrix();
         Vec3d var5 = Vec3d.fromPolar(var0.camera().getPitch(), var0.camera().getYaw()).multiply(0.12);

         try (WorldDrawSession var6 = new WorldDrawSession(new Render2DEvent(var0))) {
            for (SweetBerryESPRotatedDeepslatEnum var8 : field_4) {
               MapPixelsGroup var9 = field_1.get(var8);
               int var10 = var9.maxMarkers.get().intValue();
               int var11 = var9.color.get();

               for (Entry var13 : field_3.entrySet()) {
                  ModulesHelper_26 var14 = (ModulesHelper_26)((EnumMap)var13.getValue()).get(var8);
                  if (var14 != null && !(var14.field_2 < var9.minimumBlocks.get()) && !(fn_8((ChunkPos)var13.getKey(), var3) > var9.chunks.get())) {
                     for (BlockPos var16 : var14.field_1) {
                        if (var10-- <= 0) {
                           break;
                        }

                        Vec3d var17 = Vec3d.of(var16);

                        for (int var18 = 0; var18 < 8; var18++) {
                           Vec3d var19 = var17.add(var18 & 1, var18 >> 1 & 1, var18 >> 2 & 1);
                           if ((var18 & 1) == 0) {
                              var6.line(var19, var19.add(1.0, 0.0, 0.0), var11, var11 >>> 24);
                           }

                           if ((var18 & 2) == 0) {
                              var6.line(var19, var19.add(0.0, 1.0, 0.0), var11, var11 >>> 24);
                           }

                           if ((var18 & 4) == 0) {
                              var6.line(var19, var19.add(0.0, 0.0, 1.0), var11, var11 >>> 24);
                           }
                        }

                        if (var9.tracers.get()) {
                           var6.line(var2.add(var5), var17.add(0.5, 0.5, 0.5), var11, var11 >>> 24);
                        }
                     }

                     if (var10 <= 0) {
                        break;
                     }
                  }
               }
            }
         }
      }
   }

   private static void fn_11(MinecraftClient var0, DrawContext var1) {
      if (!StreamerModeGroup.fn_1()) {
         if (var0.player != null && var0.world != null && !var0.options.hudHidden && var0.currentScreen == null && !field_4.isEmpty()) {
            ChunkPos var2 = var0.player.getChunkPos();
            int var3 = var1.getScaledWindowWidth();
            int var4 = var1.getScaledWindowHeight();
            int var5 = var4 - 92;
            if (GuiManager.field_19) {
               var5 -= 40;
            }

            if (field_4.contains(SweetBerryESPRotatedDeepslatEnum.RegionMap)) {
               MapPixelsGroup var6 = field_1.get(SweetBerryESPRotatedDeepslatEnum.RegionMap);
               int var7 = var6.chunks.get().intValue();
               int var8 = Math.max(3, Math.min(Math.max(48, var4 - 158), var6.mapPixels.get().intValue()) / (2 * var7 + 1));
               int var9 = var8 * (var7 * 2 + 1);
               int var10 = var3 - var9 - 7;
               int var11 = Math.max(4, var5 + 8 - var9);
               var1.fill(var10 - 3, var11 - 3, var10 + var9 + 3, var11 + var9 + 3, -653258474);

               for (int var12 = -var7; var12 <= var7; var12++) {
                  for (int var13 = -var7; var13 <= var7; var13++) {
                     ChunkPos var14 = new ChunkPos(var2.x + var13, var2.z + var12);
                     int var15 = var10 + (var13 + var7) * var8;
                     int var16 = var11 + (var12 + var7) * var8;
                     int var17 = var0.world.isChunkLoaded(var14.x, var14.z) ? -13023918 : -14933464;
                     EnumMap<SweetBerryESPRotatedDeepslatEnum, ModulesHelper_26> var18 = field_3.get(var14);
                     if (var18 != null) {
                        for (Entry<SweetBerryESPRotatedDeepslatEnum, ModulesHelper_26> var20 : var18.entrySet()) {
                           if (var20.getValue().field_2 >= field_1.get(var20.getKey()).minimumBlocks.get()) {
                              var17 = var6.color.get();
                           }
                        }
                     }

                     var17 = SusHudOverlay.fn_4(var14, var17);
                     var1.fill(var15, var16, var15 + var8 - 1, var16 + var8 - 1, var13 == 0 && var12 == 0 ? -1 : var17);
                  }
               }

               var5 = var11 - 19;
               if (var6.regionHeader.get() && var5 >= 3) {
                  String var27 = "R " + (var2.x >> 5) + "," + (var2.z >> 5) + "  C " + var2.x + "," + var2.z;
                  int var28 = var1.getScaledWindowWidth();
                  int var31 = var28 - var0.textRenderer.getWidth(var27) - 8;
                  var1.fill(Math.min(var10 - 3, var31 - 3), var5, var28 - 4, var5 + 14, -552594146);
                  var1.drawTextWithShadow(var0.textRenderer, var27, var31, var5 + 3, -10639);
                  var5 -= 16;
               }
            }

            for (SweetBerryESPRotatedDeepslatEnum var22 : field_4) {
               MapPixelsGroup var23 = field_1.get(var22);
               if (var22 != SweetBerryESPRotatedDeepslatEnum.RegionMap && var23.nearestCoordinates.get()) {
                  int var24 = 0;
                  BlockPos var25 = null;
                  double var26 = Double.MAX_VALUE;

                  for (Entry var32 : field_3.entrySet()) {
                     ModulesHelper_26 var34 = (ModulesHelper_26)((EnumMap)var32.getValue()).get(var22);
                     if (var34 != null && !(var34.field_2 < var23.minimumBlocks.get()) && !(fn_8((ChunkPos)var32.getKey(), var2) > var23.chunks.get())) {
                        var24 += var34.field_2;

                        for (BlockPos var37 : var34.field_1) {
                           double var38 = var37.getSquaredDistance(var0.player.getBlockPos());
                           if (var38 < var26) {
                              var25 = var37;
                              var26 = var38;
                           }
                        }
                     }
                  }

                  if (var25 != null && var5 >= 8) {
                     String var30 = var22.name() + "  " + var24 + "   " + var25.getX() + " / " + var25.getY() + " / " + var25.getZ();
                     int var33 = var3 - var0.textRenderer.getWidth(var30) - 9;
                     var1.fill(var33 - 3, var5 - 2, var3 - 4, var5 + 11, -602926570);
                     var1.drawTextWithShadow(var0.textRenderer, var30, var33, var5, var23.color.get());
                     var5 -= 15;
                  }
               }
            }
         }
      }
   }
}
