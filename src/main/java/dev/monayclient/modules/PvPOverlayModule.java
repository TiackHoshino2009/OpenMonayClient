package dev.monayclient.modules;

import dev.monayclient.event.HudRenderEvent;
import dev.monayclient.event.LifecycleHooks;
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
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Direction.Type;
import net.minecraft.world.World;
import org.joml.Matrix4f;

public final class PvPOverlayModule extends Module {
   private final Map<Integer, Deque<AgeBoxRecord>> field_1 = new HashMap<>();
   private final LinkedHashMap<BlockPos, Integer> field_2 = new LinkedHashMap<>();
   private final Renderer3D field_3 = new Renderer3D(OutlinePostRenderer.field_5, OutlinePostRenderer.field_4);
   private final Setting<Boolean> armorStrip = Settings.bool("ArmorStrip", true);
   private final Setting<Boolean> impactGrid = Settings.bool("ImpactGrid", true);
   private final Setting<Boolean> brokenOnly = Settings.bool("BrokenOnly", false);
   private final Setting<Double> gridRange = Settings.number("GridRange", 2.0, 16.0, 7.0, 1.0);
   private final Setting<Double> fadeTicks = Settings.number("FadeTicks", 6.0, 240.0, 75.0, 1.0);
   private final Setting<Integer> gridColor = Settings.color("GridColor", -658596609);
   private static PvPOverlayModule field_4;
   private World field_5;
   private World field_6;
   private final List<BlockPos> field_7 = new ArrayList<>();

   public PvPOverlayModule() {
      super("PvPOverlay", ModuleCategory.COMBAT);
      field_4 = this;
      LifecycleHooks.field_2.register(this::fn_7);
      LifecycleHooks.field_1.register(this::fn_5);
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(this.armorStrip, this.impactGrid, this.gridColor, this.brokenOnly, this.gridRange, this.fadeTicks);
   }

   @Override
   protected void onDisable() {
      this.field_2.clear();
      this.field_7.clear();
      this.field_5 = null;
   }

   static void fn_1() {
      if (field_4 != null) {
         field_4.field_1.clear();
         field_4.field_6 = null;
      }
   }

   static void fn_2(MinecraftClient var0, ActivateKeyGroup var1) {
      PvPOverlayModule var2 = field_4;
      if (var2.field_6 != var0.world) {
         fn_1();
         var2.field_6 = var0.world;
      }

      HashSet var3 = new HashSet();

      for (LivingEntity var5 : var0.world
         .getEntitiesByClass(
            LivingEntity.class,
            var0.player.getBoundingBox().expand(var1.val("Range")),
            var2x -> ModulesHelper_32.fn_4(var0, var2x, var1.flag("Players only")) && var0.player.canSee(var2x)
         )) {
         if (var3.size() >= 24) {
            break;
         }

         var3.add(var5.getId());
         Deque<AgeBoxRecord> var6 = var2.field_1.computeIfAbsent(var5.getId(), var0x -> new ArrayDeque<>());
         if (!var6.isEmpty() && var6.getLast().box().getCenter().squaredDistanceTo(var5.getBoundingBox().getCenter()) > 64.0) {
            var6.clear();
         }

         var6.addLast(new AgeBoxRecord(var0.player.age, var5.getBoundingBox()));

         while (var6.size() > var1.num("HistoryTicks") + 1) {
            var6.removeFirst();
         }
      }

      var2.field_1.keySet().retainAll(var3);
   }

   public static void fn_3(World var0, BlockPos var1, BlockState var2, BlockState var3) {
      PvPOverlayModule var4 = field_4;
      if (var4 != null && var4.enabled() && var4.field_5 == var0 && var4.impactGrid.get() && var3.isAir() && !var2.isAir()) {
         MinecraftClient var5 = MinecraftClient.getInstance();
         if (var5.player != null && var5.isOnThread() && !(var1.getSquaredDistance(var5.player.getEntityPos()) > Math.pow(var4.gridRange.get(), 2.0))) {
            if (var4.field_2.size() >= 200) {
               var4.field_2.remove(var4.field_2.keySet().iterator().next());
            }

            var4.field_2.put(var1.toImmutable(), var5.player.age);
         }
      }
   }

   @Override
   public void tick(MinecraftClient var1) {
      if (var1.world != this.field_5) {
         this.onDisable();
         this.field_5 = var1.world;
      }

      if (var1.player != null && this.field_5 != null) {
         this.field_2.values().removeIf(var2x -> var1.player.age - var2x >= this.fadeTicks.get());
         if (var1.player.age % 6 == 0) {
            this.field_7.clear();
            if (this.impactGrid.get() && !this.brokenOnly.get()) {
               int var2 = this.gridRange.get().intValue();
               BlockPos var3 = var1.player.getBlockPos();

               for (BlockPos var5 : BlockPos.iterateOutwards(var3, var2, 3, var2)) {
                  if (this.field_7.size() >= 64) {
                     break;
                  }

                  if (!(var5.getSquaredDistance(var1.player.getEntityPos()) > var2 * var2)
                     && this.field_5.isChunkLoaded(var5)
                     && this.field_5.isAir(var5.up())
                     && this.field_5.getBlockState(var5).isSolidBlock(this.field_5, var5)) {
                     for (Direction var7 : Type.HORIZONTAL) {
                        BlockPos var8 = var5.offset(var7);
                        if (this.field_5.isAir(var8) && !this.field_5.isAir(var8.down())) {
                           this.field_7.add(var5.toImmutable());
                           break;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   static boolean fn_4() {
      return field_4 != null && field_4.enabled() && field_4.armorStrip.get();
   }

   private void fn_5(HudRenderEvent var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (this.enabled() && this.armorStrip.get() && var2.player != null && !var2.player.isSpectator()) {
         DrawContext var3 = var1.context();
         int var4 = var3.getScaledWindowWidth() / 2 - 194;
         int var5 = var3.getScaledWindowHeight() - 20;
         if (var4 < 3) {
            var4 = var3.getScaledWindowWidth() / 2 - 36;
            var5 -= 60;
         }

         var3.fill(var4 - 3, var5 - 2, var4 + 74, var5 + 20, -603190503);

         for (EquipmentSlot var8 : List.of(EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET)) {
            ItemStack var9 = var2.player.getEquippedStack(var8);
            var3.fill(var4, var5, var4 + 16, var5 + 16, 1140850688);
            if (var9.isEmpty()) {
               var3.fill(var4 + 3, var5 + 14, var4 + 13, var5 + 15, -2107025261);
            } else {
               var3.drawItem(var9, var4, var5);
               var3.drawStackOverlay(var2.textRenderer, var9, var4, var5);
            }

            var4 += 18;
         }
      }
   }

   private void fn_6(Box var1, int var2, double var3) {
      int var5 = (int)((var2 >>> 24) * Math.clamp(var3, 0.0, 1.0));
      if (var5 != 0) {
         TextFormatUtil var6 = new TextFormatUtil(var2 >> 16 & 0xFF, var2 >> 8 & 0xFF, var2 & 0xFF, var5);
         this.field_3.boxOutline(var1.minX, var1.minY, var1.minZ, var1.maxX, var1.maxY, var1.maxZ, var6, 0);
      }
   }

   private void fn_7(Render2DEvent var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      Render3DEvent var3 = var1.context();
      boolean var4 = ActivateKeyGroup.fn_15(AntiActionHitSelectEnum.Backtrack) && var2.world == this.field_6;
      boolean var5 = ActivateKeyGroup.fn_15(AntiActionHitSelectEnum.Hitboxes) && ActivateKeyGroup.fn_14(AntiActionHitSelectEnum.Hitboxes).flag("ShowBounds");
      boolean var6 = this.enabled() && this.impactGrid.get() && this.field_5 == var2.world;
      if ((var4 || var5 || var6) && var2.player != null && var3.matrixStack() != null && !var2.options.hudHidden) {
         Matrix4f var7 = new Matrix4f(RenderPassExecutor.field_2);
         boolean var8 = RenderPassExecutor.field_1;
         RenderPassExecutor.field_2.set(var3.projectionMatrix());
         RenderPassExecutor.field_1 = true;

         try {
            this.field_3.begin();
            if (var6) {
               if (!this.brokenOnly.get()) {
                  for (BlockPos var10 : this.field_7) {
                     this.fn_6(
                        new Box(var10.getX(), var10.getY() + 1.004, var10.getZ(), var10.getX() + 1, var10.getY() + 1.012, var10.getZ() + 1),
                        this.gridColor.get(),
                        0.47
                     );
                  }
               }

               for (Entry var21 : this.field_2.entrySet()) {
                  BlockPos var11 = (BlockPos)var21.getKey();
                  if (this.field_5.isAir(var11)) {
                     double var12 = 1.0 - (var2.player.age - (Integer)var21.getValue()) / this.fadeTicks.get();
                     if (!this.field_5.isAir(var11.down())) {
                        this.fn_6(
                           new Box(var11.getX(), var11.getY() + 0.004, var11.getZ(), var11.getX() + 1, var11.getY() + 0.025, var11.getZ() + 1),
                           this.gridColor.get(),
                           var12
                        );
                     }
                  }
               }
            }

            if (var4) {
               ActivateKeyGroup var19 = ActivateKeyGroup.fn_14(AntiActionHitSelectEnum.Backtrack);

               for (Deque<AgeBoxRecord> var24 : this.field_1.values()) {
                  for (AgeBoxRecord var13 : var24) {
                     int var14 = var2.player.age - var13.age();
                     if (var14 > 0 && (var14 % 3 == 0 || var14 == var19.num("HistoryTicks"))) {
                        this.fn_6(var13.box(), var19.num("TrailColor"), Math.min(0.9, var14 / var19.val("HistoryTicks")));
                     }
                  }
               }
            }

            if (var5) {
               ActivateKeyGroup var20 = ActivateKeyGroup.fn_14(AntiActionHitSelectEnum.Hitboxes);

               for (LivingEntity var25 : var2.world
                  .getEntitiesByClass(
                     LivingEntity.class,
                     var2.player.getBoundingBox().expand(var20.val("Range")),
                     var2x -> ModulesHelper_32.fn_4(var2, var2x, var20.flag("Players only")) && ModulesHelper_32.fn_3(var2, var2x, var20.val("Range"))
                  )) {
                  this.fn_6(var25.getBoundingBox().expand(var20.val("HitMargin")), var20.num("BoxColor"), 1.0);
               }
            }

            this.field_3.render(var3.matrixStack(), 1.7F);
         } finally {
            RenderPassExecutor.field_2.set(var7);
            RenderPassExecutor.field_1 = var8;
         }
      }
   }
}
