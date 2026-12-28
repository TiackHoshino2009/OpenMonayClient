package dev.monayclient.modules;

import dev.monayclient.event.EventHandler;
import dev.monayclient.event.Render2DEvent;
import dev.monayclient.event.Render3DEvent;
import dev.monayclient.format.TextFormatUtil;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.module.ModuleManager;
import dev.monayclient.render.OutlinePostRenderer;
import dev.monayclient.render.RenderPassExecutor;
import dev.monayclient.render.Renderer3D;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.DrownedEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.WorldChunk;
import org.joml.Matrix4f;

public final class ESPRangeGroup extends Module {
   private final BlockEntityESPLootESPEnum field_1;
   private final Setting<Double> eSPRange = Settings.number("ESPRange", 4.0, 160.0, 64.0, 1.0);
   private final Setting<Double> maxMarkers = Settings.number("MaxMarkers", 1.0, 192.0, 64.0, 1.0);
   private final Setting<Integer> markerColor;
   private final Setting<Boolean> tracers = Settings.bool("Tracers", false);
   private final Setting<Boolean> playerLines = Settings.bool("PlayerLines", true);
   private final Setting<Boolean> mobLines = Settings.bool("MobLines", false);
   private final Setting<Boolean> itemLines = Settings.bool("ItemLines", false);
   private static final Renderer3D field_2 = new Renderer3D(OutlinePostRenderer.field_5, OutlinePostRenderer.field_4);
   private final List<BlockPos> field_3 = new ArrayList<>();
   private Object field_4;
   private int field_5;

   public static void registerModules(ModuleManager var0) {
      for (BlockEntityESPLootESPEnum var4 : BlockEntityESPLootESPEnum.values()) {
         var0.register(new ESPRangeGroup(var4));
      }
   }

   private ESPRangeGroup(BlockEntityESPLootESPEnum var1) {
      super(var1.name(), ModuleCategory.RENDER);
      this.field_1 = var1;

      this.markerColor = Settings.color("MarkerColor", switch (var1) {
         case BlockEntityESP -> -8997633;
         case LootESP -> -12445;
         default -> -11475249;
         case InvisESP -> -1990401;
         case TargetESP -> -32357;
      });
   }

   @Override
   public List<Setting<?>> settings() {
      return this.field_1 == BlockEntityESPLootESPEnum.Tracers
         ? List.of(this.eSPRange, this.maxMarkers, this.markerColor, this.playerLines, this.mobLines, this.itemLines)
         : List.of(this.eSPRange, this.maxMarkers, this.markerColor, this.tracers);
   }

   @Override
   protected void onDisable() {
      this.field_3.clear();
      this.field_4 = null;
      this.field_5 = 0;
   }

   @Override
   public void tick(MinecraftClient var1) {
      if (this.field_1 == BlockEntityESPLootESPEnum.BlockEntityESP) {
         if (var1.world != this.field_4 || var1.player == null) {
            this.onDisable();
            this.field_4 = var1.world;
         }

         if (var1.player != null && var1.world != null && this.field_5 <= var1.player.age) {
            this.field_5 = var1.player.age + 10;
            this.field_3.clear();
            int var2 = Math.min((int)Math.ceil(this.eSPRange.get() / 16.0), var1.options.getClampedViewDistance());
            ChunkPos var3 = var1.player.getChunkPos();

            for (int var4 = 0; var4 <= var2; var4++) {
               for (int var5 = -var4; var5 <= var4; var5++) {
                  for (int var6 = -var4; var6 <= var4; var6++) {
                     if (Math.max(Math.abs(var5), Math.abs(var6)) == var4) {
                        WorldChunk var7 = var1.world.getChunkManager().getWorldChunk(var3.x + var5, var3.z + var6, false);
                        if (var7 != null) {
                           for (BlockPos var9 : var7.getBlockEntities().keySet()) {
                              if (!(var9.getSquaredDistance(var1.player.getEntityPos()) > this.eSPRange.get() * this.eSPRange.get())) {
                                 this.field_3.add(var9.toImmutable());
                                 if (this.field_3.size() >= this.maxMarkers.get()) {
                                    return;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private boolean fn_1(ItemStack var1) {
      return var1.isOf(Items.TOTEM_OF_UNDYING)
         || var1.isOf(Items.ELYTRA)
         || var1.isOf(Items.MACE)
         || var1.isOf(Items.TRIDENT)
         || var1.isOf(Items.DIAMOND)
         || var1.isOf(Items.NETHERITE_INGOT)
         || var1.getItem() instanceof BlockItem var2 && var2.getBlock() instanceof ShulkerBoxBlock
         || Registries.ITEM.getId(var1.getItem()).getPath().startsWith("netherite_");
   }

   private boolean fn_2(Entity var1, MinecraftClient var2) {
      if (var1 != var2.player && !var1.isSpectator() && var1.isAlive() && !(var1.squaredDistanceTo(var2.player) > this.eSPRange.get() * this.eSPRange.get())) {
         return switch (this.field_1) {
            case LootESP -> {
               if (var1 instanceof ItemEntity var6 && this.fn_1(var6.getStack())) {
                  yield true;
               }

               yield false;
            }
            case DrownedTridentESP -> {
               if (var1 instanceof DrownedEntity var5 && var5.isHolding(Items.TRIDENT)) {
                  yield true;
               }

               yield false;
            }
            case InvisESP -> var1 instanceof PlayerEntity && var1.isInvisible();
            case TargetESP -> {
               if (var1 instanceof LivingEntity && var2.crosshairTarget instanceof EntityHitResult var3 && var3.getEntity() == var1) {
                  yield true;
               }

               yield false;
            }
            case Tracers -> var1 instanceof PlayerEntity
               ? this.playerLines.get()
               : (var1 instanceof LivingEntity ? this.mobLines.get() : var1 instanceof ItemEntity && this.itemLines.get());
            default -> false;
         };
      } else {
         return false;
      }
   }

   private void fn_3(Box var1, Vec3d var2, TextFormatUtil var3) {
      if (this.field_1 != BlockEntityESPLootESPEnum.Tracers) {
         field_2.boxOutline(var1.minX, var1.minY, var1.minZ, var1.maxX, var1.maxY, var1.maxZ, var3, 0);
      }

      if (this.field_1 == BlockEntityESPLootESPEnum.Tracers || this.tracers.get()) {
         Vec3d var4 = var1.getCenter();
         field_2.line(var2.x, var2.y, var2.z, var4.x, var4.y, var4.z, var3);
      }
   }

   @EventHandler
   public void render(Render2DEvent var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      Render3DEvent var3 = var1.context();
      if (this.enabled() && var2.world != null && var2.player != null && var3.matrixStack() != null && !var2.options.hudHidden) {
         Camera var4 = var3.camera();
         Vec3d var5 = var4.getCameraPos().add(Vec3d.fromPolar(var4.getPitch(), var4.getYaw()).multiply(0.15));
         Matrix4f var6 = new Matrix4f(RenderPassExecutor.field_2);
         boolean var7 = RenderPassExecutor.field_1;
         RenderPassExecutor.field_2.set(var3.projectionMatrix());
         RenderPassExecutor.field_1 = true;

         try {
            field_2.begin();
            int var8 = this.markerColor.get();
            int var9 = 0;
            TextFormatUtil var10 = new TextFormatUtil(var8 >> 16 & 0xFF, var8 >> 8 & 0xFF, var8 & 0xFF, var8 >>> 24);
            if (this.field_1 == BlockEntityESPLootESPEnum.BlockEntityESP) {
               if (var2.world == this.field_4) {
                  for (BlockPos var18 : this.field_3) {
                     this.fn_3(new Box(var18), var5, var10);
                  }
               }
            } else {
               for (Entity var12 : var2.world.getEntities()) {
                  if (this.fn_2(var12, var2)) {
                     Box var13 = var12.getBoundingBox().offset(var12.getLerpedPos(var3.tickCounter().getTickProgress(false)).subtract(var12.getEntityPos()));
                     this.fn_3(var13.expand(0.025), var5, var10);
                     if (++var9 >= this.maxMarkers.get()) {
                        break;
                     }
                  }
               }
            }

            field_2.render(var3.matrixStack(), 1.5F);
         } finally {
            RenderPassExecutor.field_2.set(var6);
            RenderPassExecutor.field_1 = var7;
         }
      }
   }
}
