package dev.monayclient.scan;

import dev.monayclient.event.Render2DEvent;
import dev.monayclient.event.Render3DEvent;
import dev.monayclient.format.TextFormatUtil;
import dev.monayclient.gui.GuiManager;
import dev.monayclient.render.OutlinePostRenderer;
import dev.monayclient.render.RenderPassExecutor;
import dev.monayclient.render.Renderer3D;
import dev.monayclient.render.ShapeMode;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

final class ScanHelper {
   static final Renderer3D field_1 = new Renderer3D(OutlinePostRenderer.field_5, OutlinePostRenderer.field_4);
   static final Map<ChunkPos, Integer> field_2 = new HashMap<>();

   static TextFormatUtil fn_1(int var0, int var1) {
      return new TextFormatUtil(var0 >> 16 & 0xFF, var0 >> 8 & 0xFF, var0 & 0xFF, (var0 >>> 24) * var1 / 255);
   }

   static String fn_2(SURFACELINKARTIFICIALEnum var0) {
      if (!GuiManager.field_16) {
         return GuiManager.fn_5(var0.name().toLowerCase(Locale.ROOT));
      }

      return switch (var0) {
         case SURFACE_LINK -> "Đá sâu trên mặt đất";
         case ARTIFICIAL -> "Khối nhân tạo";
         case GAZE -> "Hướng nhìn của quái";
         case SHIELD -> "Quái tồn tại xa";
         case ROOM -> "Phòng kín";
         case RUINS -> "Đã bị mở";
         case STILL -> "Vùng ít tăng trưởng";
         case BLOOM -> "Sinh trưởng quanh chunk";
         case ZOMBIE_VILLAGER -> "Dân làng thây ma";
         case TUNNEL -> "Hầm ngang";
         case ROCK_GAP -> "Lỗ đá nền";
         case DEBRIS -> "Mảnh vỡ cổ đại";
         case OPEN_BUD -> "Ô trống cạnh khối nảy chồi";
         case SEED_SHIFT -> "Đá sâu lệch mẫu";
         case DEEP_CHANGE -> "Thay đổi dưới Y 0";
         case LUCK -> "Gợi ý ngẫu nhiên";
         case LAMP -> "Khối phát sáng";
         case GROWTH_POINTS -> "Điểm phát triển";
         case TRACK -> "Sau dịch chuyển";
         case SIGHTING -> "Vị trí vừa thấy";
         case SPAWNER -> "Lồng sinh quái";
         case RIPE_BERRY -> "Quả mọng chín";
         case SURFACE_KELP -> "Tảo cao sát mặt nước";
         case KELP, KELP_50, KELP_62, TALL_KELP -> "Tảo bẹ";
         case VINE, GROUND_VINE, VINE_CHAIN -> "Dây leo";
         case CAVE_VINE, BERRIES, YOUNG, CAVE_HEAD -> "Dây leo hang";
         case HIVE -> "Tổ ong";
         case LIT_GEODE -> "Hốc sáng mức 5";
         case HONEY -> "Tổ ong đầy";
         case BAMBOO -> "Tre";
         case COCOA -> "Ca cao";
         case CANE -> "Mía";
         case BUDDING -> "Khối nảy chồi";
         case BUD -> "Nụ thạch anh";
         case CLUSTER -> "Cụm thạch anh tím";
         case AMETHYST, DARK, DEEP -> "Hốc thạch anh tím";
         case DRIPSTONE -> "Thạch nhũ";
         case FARM -> "Đất trồng";
         case ROTATED, BURIED_ROTATED, ESP_ROTATED -> "Đá sâu xoay";
         case COBBLED, BURIED_COBBLED -> "Đá cuội sâu";
         case SLATE, ESP_SLATE, BURIED_SLATE -> "Đá sâu";
         case END_STONE, BURIED_END -> "Đá End";
         case HOLE, CELL -> "Hố kín";
         case LIGHT, TORCH -> "Ánh sáng";
         case BASE, ENCLOSED -> "Khối dưới đất";
         case STORAGE -> "Kho đồ";
         case UTILITY -> "Khối chế tạo";
         case PILLAGER -> "Kẻ cướp";
         case LLAMA -> "Lạc đà";
         case TRADER -> "Thương nhân";
         case VILLAGER -> "Dân làng";
         case PLAYER_OBJECT -> "Vật trang trí";
         case ACTIVITY -> "Biến động khối (chưa xác nhận)";
         case PLAYER -> "Người chơi";
         case CACTUS -> "Xương rồng";
         case MATURE -> "Cây chín";
         case FISH -> "Cá";
         case HOSTILE -> "Quái";
         case CAVITY -> "Hốc kín";
         case COLUMN -> "Cột đá";
         case GRAVEL -> "Sỏi đáng ngờ";
         case SAND -> "Cát đáng ngờ";
         default -> "Cấu trúc";
      };
   }

   static void fn_3(SusChunkFinderModule var0, Vec3d var1, double var2, double var4, double var6, TextFormatUtil var8) {
      if (var0.tracers.get()) {
         field_1.line(var1.x, var1.y, var1.z, var2, var4, var6, var8);
      }
   }

   static int fn_4(SusChunkFinderModule var0, ScanHelper_5 var1, SURFACELINKARTIFICIALEnum var2, int var3, Vec3d var4, TextFormatUtil var5) {
      if (var1 == null) {
         return 0;
      }

      int var6 = 0;

      for (BlockPos var8 : var1.samples(var2)) {
         if (var6 >= var3) {
            break;
         }

         if (ScanHelper_19.fn_13(var0, var1, var2, var8)
            && (
               var2 != SURFACELINKARTIFICIALEnum.HOLE
                  || var0.field_2 != SusDeepSusLightEnum.CoveredHoleESP
                  || !(var1.field_6.getOrDefault(var8, 0).intValue() < var0.minAirDepth.get())
            )) {
            int var9 = !ScanHelper_19.fn_11(var2) && var2 != SURFACELINKARTIFICIALEnum.TUNNEL ? 1 : 2;
            int var10 = var8.getX();
            int var11 = var8.getY();
            int var12 = var8.getZ();
            field_1.boxOutline(var10, var11, var12, var10 + 1, var11 + var9, var12 + 1, var5, 0);
            fn_3(var0, var4, var10 + 0.5, var11 + 0.5, var12 + 0.5, var5);
            var6++;
         }
      }

      return var6;
   }

   static void fn_5(SusChunkFinderModule var0, MinecraftClient var1, Vec3d var2) {
      int var3 = var0.maxMarkers.get().intValue();
      int var4 = var3;
      int var5 = var0.alpha.get().intValue();

      for (Entry var7 : var0.field_3.entrySet()) {
         if (var3 <= 0) {
            break;
         }

         ChunkPos var8 = (ChunkPos)var7.getKey();
         SignalAtScoreRecord var9 = (SignalAtScoreRecord)var7.getValue();

         ScanHelper_5 var10 = switch (var9.signal()) {
            case ZOMBIE_VILLAGER, DEEP_CHANGE, SIGHTING, PILLAGER, LLAMA, TRADER, VILLAGER, PLAYER_OBJECT, ACTIVITY, PLAYER, FISH, HOSTILE -> (ScanHelper_5)SusHudOverlay.field_3
               .get(var8);
            default -> (ScanHelper_5)SusHudOverlay.field_2.get(var8);
         };
         if (var10 != null) {
            if (!var9.marks().isEmpty()) {
               int var27 = 0;

               for (SignalAtCountRecord var30 : var9.marks()) {
                  int var32 = var0.tint(var30.signal());
                  TextFormatUtil var34 = fn_1(var32, var0.outlineAlpha.get().intValue());
                  BlockPos var36 = var30.at();
                  double var37 = var8.getStartX();
                  double var39 = var8.getStartZ();
                  double var21 = var0.markerY(var36);
                  double var23 = 0.06 + 0.19 * var27++;
                  field_1.horizontalQuad(
                     var37 + var23,
                     var21,
                     var39 + var23,
                     var37 + 16.0 - var23,
                     var39 + 16.0 - var23,
                     fn_1(var32, var5 / var9.marks().size()),
                     var34,
                     ShapeMode.Both
                  );
                  fn_3(var0, var2, var36.getX() + 0.5, var36.getY() + 0.5, var36.getZ() + 0.5, var34);
                  if (var0.highlightBlocks.get() && var4 > 0) {
                     field_1.boxOutline(var36.getX(), var36.getY(), var36.getZ(), var36.getX() + 1, var36.getY() + 1, var36.getZ() + 1, var34, 0);
                     var4--;
                  }
               }

               var3--;
            } else if (!var9.weak() || !var0.extended() || !(var0.unknownAlpha.get() <= 0.0)) {
               int var11 = var9.weak() && var0.field_2 == SusDeepSusLightEnum.PlayerActivityV4
                  ? -6182996
                  : (var9.weak() ? (var0.field_2 == SusDeepSusLightEnum.SusEcho ? -11415569 : -807845) : var0.tint(var9.signal()));
               TextFormatUtil var12 = fn_1(var11, var0.pointOnly() ? var5 : var0.outlineAlpha.get().intValue());
               if (var0.pointOnly()) {
                  SURFACELINKARTIFICIALEnum[] var29 = switch (var0.field_2) {
                     case SuspiciousESP -> ScanHelper_19.field_13;
                     case GeodeESP -> new SURFACELINKARTIFICIALEnum[]{
                        SURFACELINKARTIFICIALEnum.BUDDING, SURFACELINKARTIFICIALEnum.CLUSTER, SURFACELINKARTIFICIALEnum.BUD
                     };
                     case KelpESP -> new SURFACELINKARTIFICIALEnum[]{
                        SURFACELINKARTIFICIALEnum.SURFACE_KELP, SURFACELINKARTIFICIALEnum.TALL_KELP, SURFACELINKARTIFICIALEnum.KELP
                     };
                     case HoleTunnelESP -> new SURFACELINKARTIFICIALEnum[]{SURFACELINKARTIFICIALEnum.TUNNEL, SURFACELINKARTIFICIALEnum.HOLE};
                     default -> new SURFACELINKARTIFICIALEnum[]{var9.signal()};
                  };

                  for (SURFACELINKARTIFICIALEnum var17 : var29) {
                     ScanHelper_5 var38 = ScanHelper_19.fn_11(var17) ? SusHudOverlay.field_3.get(var8) : SusHudOverlay.field_2.get(var8);
                     if (var0.field_2 != SusDeepSusLightEnum.SuspiciousESP || ScanHelper_19.fn_12(var0, var38, var17)) {
                        if (var0.field_2 == SusDeepSusLightEnum.SuspiciousESP) {
                           TextFormatUtil var19 = fn_1(var0.tint(var17), var5);
                           if (var17 == SURFACELINKARTIFICIALEnum.KELP) {
                              double var40 = var8.getStartX();
                              double var41 = var8.getStartZ();
                              double var42 = var0.renderY.get() + 0.025;
                              field_1.horizontalQuad(var40, var42, var41, var40 + 16.0, var41 + 16.0, fn_1(var0.tint(var17), var5 / 4), var19, ShapeMode.Both);
                           }

                           var3 -= fn_4(var0, var38, var17, var3, var2, var19);
                        } else {
                           var3 -= fn_4(var0, var38, var17, var3, var2, var12);
                        }

                        if (var3 <= 0) {
                           break;
                        }
                     }
                  }
               } else {
                  var3--;
                  int var13 = field_2.getOrDefault(var8, 1);
                  int var14 = var9.weak() && var0.extended() ? var0.unknownAlpha.get().intValue() : var5;
                  TextFormatUtil var15 = fn_1(var11, var13 <= 1 ? var14 : Math.round(var14 / (float)Math.sqrt(var13)));
                  double var16 = var8.getStartX();
                  double var18 = var8.getStartZ();
                  double var20 = var0.markerY(var9.at());
                  double var22 = 8.0;
                  double var24 = 8.0;
                  field_1.horizontalQuad(
                     var16 + 8.0 - var22 + 0.06,
                     var20,
                     var18 + 8.0 - var24 + 0.06,
                     var16 + 8.0 + var22 - 0.06,
                     var18 + 8.0 + var24 - 0.06,
                     var15,
                     var12,
                     ShapeMode.Both
                  );
                  fn_3(var0, var2, var16 + 8.0, var20, var18 + 8.0, var12);
                  if (var0.highlightBlocks.get() && var4 > 0) {
                     BlockPos var26 = var9.at();
                     field_1.boxOutline(
                        var26.getX(),
                        var26.getY(),
                        var26.getZ(),
                        var26.getX() + 1,
                        var26.getY() + (var9.signal() == SURFACELINKARTIFICIALEnum.PLAYER ? 2 : 1),
                        var26.getZ() + 1,
                        var12,
                        0
                     );
                     var4--;
                  }
               }
            }
         }
      }
   }

   static void fn_6(Render2DEvent var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      Render3DEvent var2 = var0.context();
      if (var1.player != null
         && SusHudOverlay.field_10 == var1.world
         && var2.matrixStack() != null
         && !SusHudOverlay.field_1.isEmpty()
         && !var1.options.hudHidden) {
         Camera var3 = var2.camera();
         Vec3d var4 = var3.getCameraPos().add(Vec3d.fromPolar(var3.getPitch(), var3.getYaw()).multiply(0.14));
         Matrix4f var5 = new Matrix4f(RenderPassExecutor.field_2);
         boolean var6 = RenderPassExecutor.field_1;
         RenderPassExecutor.field_2.set(var2.projectionMatrix());
         RenderPassExecutor.field_1 = true;

         try {
            field_2.clear();
            if (SusHudOverlay.field_1.size() > 1) {
               for (SusChunkFinderModule var8 : SusHudOverlay.field_1) {
                  if (!var8.pointOnly()) {
                     for (ChunkPos var10 : var8.field_3.keySet()) {
                        field_2.merge(var10, 1, Integer::sum);
                     }
                  }
               }
            }

            field_1.begin();

            for (SusChunkFinderModule var15 : SusHudOverlay.field_1) {
               if (!var15.field_3.isEmpty()) {
                  fn_5(var15, var1, var4);
               }
            }

            ScanHelper_17.fn_3(field_1, var3, (var1.player.age + var2.tickCounter().getTickProgress(false)) * 0.05);
            field_1.render(var2.matrixStack(), 1.5F);
         } finally {
            RenderPassExecutor.field_2.set(var5);
            RenderPassExecutor.field_1 = var6;
         }
      }
   }
}
