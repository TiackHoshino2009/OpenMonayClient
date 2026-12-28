package dev.monayclient.scan;

import dev.monayclient.gui.GuiCanvas;
import dev.monayclient.gui.GuiManager;
import dev.monayclient.module.Module;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import org.joml.Matrix3x2fStack;

public final class WaypointHudOverlay {
   public final Setting<Boolean> cornerAlert = Settings.bool("CornerAlert", true);
   public final Setting<Boolean> dragonFlight = Settings.bool("DragonFlight", true);
   private static final long field_1 = 4700L;
   private static final Map<ChunkPos, AlertsModuleChunkRecord> field_2 = new LinkedHashMap<>();
   private static final Map<ChunkPos, Long> field_3 = new LinkedHashMap<>();
   private static AlertsModuleChunkRecord field_4;
   private static int field_5;
   private static Object field_6;
   private static long field_7;

   private static long fn_1() {
      return System.nanoTime() / 1000000L;
   }

   public void clear() {
      field_2.values().removeIf(var1 -> var1.alerts() == this);
      if (field_4 != null && field_4.alerts() == this) {
         field_4 = null;
         field_5 = 0;
      }

      if (field_4 == null && field_2.isEmpty()) {
         field_3.clear();
         field_6 = null;
      }
   }

   public void add(Module var1, ChunkPos var2, BlockPos var3, String var4) {
      if (this.cornerAlert.get()) {
         MinecraftClient var5 = MinecraftClient.getInstance();
         if (var5.world != null && var5.player != null) {
            if (var5.world != field_6) {
               field_2.clear();
               field_3.clear();
               field_4 = null;
               field_5 = 0;
               field_6 = var5.world;
            }

            long var6 = fn_1();
            boolean var8 = var1.name().equals("MZSusChunkFinder");
            if (var8 || field_3.getOrDefault(var2, var6 - 30000L) <= var6 - 20000L) {
               if (field_3.size() >= 1024) {
                  field_3.remove(field_3.keySet().iterator().next());
               }

               field_3.put(var2, var6);
               if (!var8 || field_4 != null && !var2.equals(field_4.chunk()) && field_4.module().name().equals("MZSusChunkFinder")) {
                  if (field_2.size() < 256) {
                     field_2.put(var2, new AlertsModuleChunkRecord(this, var1, var2, var3, var4));
                  }
               } else {
                  field_2.remove(var2);
                  field_4 = new AlertsModuleChunkRecord(this, var1, var2, var3, var4);
                  field_7 = var6;
                  field_5 = 0;
               }
            }
         }
      }
   }

   public static boolean fn_2() {
      return field_4 != null || !field_2.isEmpty();
   }

   public static void fn_3(MinecraftClient var0, DrawContext var1) {
      if (fn_2() && field_6 == var0.world && var0.player != null) {
         long var2 = fn_1();
         if (field_4 != null && (!field_4.valid() || var2 - field_7 >= 4700L)) {
            field_4 = null;
            field_5 = 0;
         }

         if (!field_2.isEmpty()) {
            field_2.values().removeIf(var0x -> !var0x.valid());
            if (field_4 == null && !field_2.isEmpty()) {
               field_4 = field_2.values()
                  .stream()
                  .min(
                     Comparator.comparingDouble(
                        var1x -> var0.player.squaredDistanceTo(var1x.chunk().getCenterX(), var0.player.getY(), var1x.chunk().getCenterZ())
                     )
                  )
                  .orElseThrow();
               field_2.remove(field_4.chunk());
               field_7 = var2;
            }

            if (field_4 != null && var2 - field_7 < 1400L) {
               field_5 = field_5 + field_2.size();
               field_2.clear();
            }
         }

         if (field_4 != null) {
            AlertsModuleChunkRecord var4 = field_4;
            BlockPos var5 = var4.pos();
            String var6 = var5 == null
               ? "X " + var4.chunk().getCenterX() + "   Z " + var4.chunk().getCenterZ()
               : "X " + var5.getX() + "   Y " + var5.getY() + "   Z " + var5.getZ();
            long var7 = var2 - field_7;
            float var9 = GuiManager.field_13 ? Math.clamp(Math.min((float)var7 / 220.0F, (float)(4700L - var7) / 250.0F), 0.0F, 1.0F) : 1.0F;
            float var10 = Math.min(1.0F, (var1.getScaledWindowWidth() - 12) / 174.0F);
            float var11 = (1.0F - var9) * (1.0F - var9) * (1.0F - var9) * 184.0F;
            float var12 = var0.player.getStatusEffects().isEmpty() ? 7.0F : 57.0F;
            Matrix3x2fStack var13 = var1.getMatrices();
            var13.pushMatrix();

            try {
               var13.translate(var1.getScaledWindowWidth() - 7 - (174.0F - var11) * var10, var12);
               var13.scale(var10, var10);

               try (GuiCanvas var14 = new GuiCanvas(var1)) {
                  var14.round(1.0F, 2.0F, 174.0F, 41.0F, 7.0F, 1426063360);
                  var14.panel(0.0F, 0.0F, 174.0F, 41.0F, 7.0F, -6853834, -15722720);
                  var14.round(1.0F, 1.0F, 40.0F, 39.0F, 6.0F, -15717070);
                  ScanHelper_18.fn_1(var14, 21.0F, 20.0F, 1.0F, GuiManager.field_13 && var4.alerts().dragonFlight.get());
                  var14.text(GuiCanvas.fn_8(GuiManager.fn_4(var4.module()), 10.0F, field_5 > 0 ? 100.0F : 123.0F), 46.0F, 9.0F, 10.0F, -1);
                  if (field_5 > 0) {
                     var14.right("+" + field_5, 168.0F, 9.0F, 9.0F, -10917);
                  }

                  SusChunkFinderModule var15 = (SusChunkFinderModule)var4.module();
                  SignalAtScoreRecord var16 = var15.field_3.get(var4.chunk());
                  int var17 = var16 != null && !var16.marks().isEmpty() ? var15.tint(var16.signal()) | 0xFF000000 : -4667945;
                  var14.text(
                     GuiCanvas.fn_8(var16 != null && !var16.marks().isEmpty() ? var16.caption() : var4.reason(), 9.0F, 123.0F), 46.0F, 20.0F, 9.0F, var17
                  );
                  var14.text(GuiCanvas.fn_8(var6, 8.6F, 123.0F), 46.0F, 31.0F, 8.6F, -2957331);
                  var14.round(7.0F, 39.0F, 160.0F * (1.0F - (float)var7 / 4700.0F), 1.5F, 0.75F, -15281);
               }
            } finally {
               var13.popMatrix();
            }
         }
      }
   }
}
