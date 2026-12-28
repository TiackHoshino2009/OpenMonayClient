package dev.monayclient.scan;

import dev.monayclient.event.LifecycleHooks;
import dev.monayclient.gui.GuiManager;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.module.ModuleManager;
import dev.monayclient.modules.StreamerModeGroup;
import dev.monayclient.render.ShapeRenderer;
import dev.monayclient.render.WorldDrawSession;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix3x2fStack;

public final class AntiVanishModule extends Module {
   static final AntiVanishModule field_1 = new AntiVanishModule();
   static SusChunkFinderModule field_2;
   static final Setting<Boolean> includeStaff = Settings.bool("IncludeStaff", true);
   static final Setting<Boolean> showHistory = Settings.bool("ShowHistory", true);
   static final Setting<Boolean> saveLastSeen = Settings.bool("SaveLastSeen", true);
   static final Setting<Boolean> locationBeams = Settings.bool("LocationBeams", true);
   static final Setting<Boolean> dancingSkin = Settings.bool("DancingSkin", true);
   static final Setting<Boolean> joinLeave = Settings.bool("JoinLeave", true);
   static final Setting<String> mediaNames = Settings.string("MediaNames", "");
   static final Setting<String> staffNames = Settings.string("StaffNames", "");
   static final Setting<String> goliath = Settings.string("Goliath", "");
   static final Setting<Double> alertRadius = Settings.number("AlertRadius", 16.0, 512.0, 160.0, 8.0);
   private static final Pattern field_3 = Pattern.compile("(?i)(?<![a-z])(?:media|creator|youtuber|streamer|yt)(?![a-z])");
   private static final Pattern field_4 = Pattern.compile("(?i)(?<![a-z])(?:staff|admin|mod|moderator|helper|owner)(?![a-z])");
   private static final Pattern field_5 = Pattern.compile("(?i)goliath\\s*[-#: ]*\\s*([\\w-]{1,16})");
   private static final Map<UUID, ScanHelper_6> field_6 = new LinkedHashMap<>();
   private static final Map<String, Deque<String>> field_7 = new LinkedHashMap<>();
   private static final Properties field_8 = new Properties();
   private static final Path field_9 = GuiManager.fn_10().resolve("last-seen.properties");
   private static String field_10 = "";
   private static String field_11 = "";
   private static Object field_12;
   private static boolean field_13;
   private static boolean field_14;
   private static long field_15;
   private static long field_16;
   private static long field_17;
   private static int field_18;
   private static int field_19;
   private static BlockPos field_20;
   private static BlockPos field_21;
   private static String field_22 = "";

   private AntiVanishModule() {
      super("AntiVanish", ModuleCategory.MISC);
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(dancingSkin);
   }

   static void registerModules(ModuleManager var0) {
      var0.register(field_1);
      ClientTickEvents.END_CLIENT_TICK.register(AntiVanishModule::fn_9);
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var0x -> fn_6());
      LifecycleHooks.field_1.register(var0x -> fn_10(var0x.context()));
      LifecycleHooks.field_2
         .register(
            var0x -> {
               MinecraftClient var1 = MinecraftClient.getInstance();
               if (var1.player != null
                  && field_2.enabled()
                  && locationBeams.get()
                  && field_20 != null
                  && !var1.options.hudHidden
                  && var0x.context().matrixStack() != null) {
                  try (WorldDrawSession var2 = new WorldDrawSession(var0x)) {
                     fn_1(var2, field_20, 12813055, field_22);
                     if (field_21 != null) {
                        fn_1(var2, field_21, 16763719, "Lead " + field_19 + "%");
                     }
                  }
               }
            }
         );
   }

   private static void fn_1(WorldDrawSession var0, BlockPos var1, int var2, String var3) {
      Vec3d var4 = Vec3d.ofCenter(var1);
      if (!(var4.squaredDistanceTo(var0.field_9) > 262144.0)) {
         ShapeRenderer var5 = var0.field_6;
         var5.ring(var4, 1.1, 0.09, var2, 195, field_15 * 0.05);
         var5.stroke(var4, var4.add(0.0, 72.0, 0.0), 0.14, 0.055, ShapeRenderer.fn_1(var2, 214), ShapeRenderer.fn_1(var2, 20));
         var0.text(var4.add(0.0, 2.0, 0.0), var3, var2 | 0xFF000000, 0.04F, true, false, 0.0F, 0.0F);
      }
   }

   public static void fn_2(String var0) {
      if (field_2 != null && field_2.enabled() && var0.strip().matches("(?i)/?rtp(?:\\s.*)?")) {
         field_16 = field_15 + 500L;
         field_18 = 0;
         field_17 = field_15;
      }
   }

   private static boolean fn_3(String var0, String var1) {
      for (String var5 : var0.split("[,;\\s]+")) {
         if (var5.equalsIgnoreCase(var1)) {
            return true;
         }
      }

      return false;
   }

   private static int fn_4(String var0, PlayerListEntry var1) {
      if (!field_2.enabled()) {
         return 0;
      }

      String var2 = "";
      if (var1 != null) {
         if (var1.getDisplayName() != null) {
            var2 = var1.getDisplayName().getString().replace(var0, "");
         }

         Team var3 = var1.getScoreboardTeam();
         if (var3 != null) {
            var2 = var2 + " " + var3.getPrefix().getString() + " " + var3.getSuffix().getString() + " " + var3.getName();
         }
      }

      if (!fn_3(staffNames.get(), var0) && !field_4.matcher(var2).find()) {
         return !fn_3(mediaNames.get(), var0) && !field_3.matcher(var2).find() ? 0 : 1;
      } else {
         return includeStaff.get() ? 2 : 0;
      }
   }

   private static String fn_5(MinecraftClient var0) {
      String var1 = goliath.get().strip();
      Scoreboard var2 = var0.world.getScoreboard();
      ScoreboardObjective var3 = var2.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
      if (var1.isEmpty() && var3 != null) {
         StringBuilder var4 = new StringBuilder(var3.getDisplayName().getString());

         for (ScoreboardEntry var6 : var2.getScoreboardEntries(var3)) {
            if (!var6.hidden()) {
               var4.append(" ").append(Team.decorateName(var2.getScoreHolderTeam(var6.owner()), var6.name()).getString());
            }
         }

         Matcher var7 = field_5.matcher(var4);
         if (var7.find()) {
            var1 = "Goliath " + var7.group(1);
         }
      }

      field_11 = var1.isEmpty() ? var0.world.getRegistryKey().getValue().getPath() : var1;
      return (var0.getCurrentServerEntry() == null ? "local" : var0.getCurrentServerEntry().address)
         + "|"
         + var0.world.getRegistryKey().getValue()
         + "|"
         + field_11;
   }

   private static void fn_6() {
      if (field_14) {
         try {
            Files.createDirectories(field_9.getParent());
            Path var0 = field_9.resolveSibling("last-seen.tmp");

            try (OutputStream var1 = Files.newOutputStream(var0)) {
               field_8.store(var1, "Monay | local observations");
            }

            Files.move(var0, field_9, StandardCopyOption.REPLACE_EXISTING);
            field_14 = false;
         } catch (Exception var6) {
         }
      }
   }

   private static void fn_7(ScanHelper_6 var0, boolean var1) {
      if (var0.field_2 != 0 && field_2.enabled()) {
         String var2 = (var1 ? "+ " : "- ") + var0.field_1 + "  " + field_15 / 20L + "s";
         Deque var3 = field_7.computeIfAbsent(field_10, var0x -> new ArrayDeque<>());
         var3.addFirst(var2);
         if (var3.size() > 64) {
            var3.removeLast();
         }

         if (field_7.size() > 48) {
            field_7.remove(field_7.keySet().iterator().next());
         }

         if (joinLeave.get() && !StreamerModeGroup.fn_1()) {
            ClientPlayerEntity var4 = MinecraftClient.getInstance().player;
            if (var4 != null) {
               var4.sendMessage(Text.literal(field_11 + "  ·  " + var2).styled(var1x -> var1x.withColor(var0.field_2 == 2 ? 16473955 : 13470719)), false);
            }
         }
      }
   }

   static void fn_8(Consumer<BlockPos> var0) {
      for (ScanHelper_6 var2 : field_6.values()) {
         if (var2.field_2 != 0 && var2.field_5 != null && field_15 - var2.field_6 <= 20.0 * field_2.activitySeconds.get()) {
            var0.accept(var2.field_5);
         }
      }
   }

   private static void fn_9(MinecraftClient var0) {
      field_15++;
      if ((field_1.enabled() || field_2.enabled()) && var0.world != null && var0.player != null && var0.getNetworkHandler() != null) {
         if (field_15 % 10L == 0L) {
            ClientPlayNetworkHandler var1 = var0.getNetworkHandler();
            if (var1 != field_12) {
               field_6.clear();
               field_10 = "";
               field_12 = var1;
            }

            String var2 = fn_5(var0);
            if (!field_10.equals(var2)) {
               field_6.clear();
               field_10 = var2;
               field_21 = null;
               field_20 = null;
               field_18 = 0;
            }

            if (field_2.enabled() && saveLastSeen.get() && !field_13) {
               field_13 = true;

               try (InputStream var3 = Files.newInputStream(field_9)) {
                  field_8.load(var3);
               } catch (Exception var20) {
               }
            }

            HashSet var21 = new HashSet();
            HashSet var4 = new HashSet();

            for (PlayerListEntry var6 : var1.getListedPlayerListEntries()) {
               var21.add(var6.getProfile().id());
            }

            HashMap<UUID, AbstractClientPlayerEntity> var22 = new HashMap<>();

            for (AbstractClientPlayerEntity var7 : var0.world.getPlayers()) {
               if (var7 != var0.player && var7.getId() >= 0) {
                  var22.put(var7.getUuid(), var7);
               }
            }

            LinkedHashMap<UUID, PlayerListEntry> var24 = new LinkedHashMap<>();

            for (PlayerListEntry var8 : var1.getPlayerList()) {
               var24.put(var8.getProfile().id(), var8);
            }

            for (UUID var29 : var22.keySet()) {
               var24.putIfAbsent(var29, null);
            }

            for (Entry var30 : var24.entrySet()) {
               UUID var9 = (UUID)var30.getKey();
               PlayerListEntry var10 = (PlayerListEntry)var30.getValue();
               PlayerEntity var11 = (PlayerEntity)var22.get(var9);
               if (!var9.equals(var0.player.getUuid())) {
                  String var12 = var10 == null ? var11.getGameProfile().name() : var10.getProfile().name();
                  if (var12 != null && !var12.isBlank()) {
                     int var13 = fn_4(var12, var10);
                     if (var13 != 0 || field_1.enabled() && !var21.contains(var9)) {
                        var4.add(var9);
                        boolean var14 = !field_6.containsKey(var9);
                        ScanHelper_6 var15 = field_6.computeIfAbsent(var9, var1x -> new ScanHelper_6(var12));
                        var15.field_2 = var13;
                        if (var10 != null) {
                           var15.field_4 = var10.getSkinTextures().body().texturePath();
                        } else if (var11 instanceof AbstractClientPlayerEntity var16) {
                           var15.field_4 = var16.getSkin().body().texturePath();
                        }

                        if (var14) {
                           fn_7(var15, true);
                        }

                        if (var21.contains(var9)) {
                           var15.field_3 = -1L;
                        } else if (var15.field_3 < 0L) {
                           var15.field_3 = field_15;
                        }

                        if (var11 != null && var13 > 0) {
                           var15.field_5 = var11.getBlockPos().toImmutable();
                           var15.field_6 = field_15;
                           if (var13 == 1 && saveLastSeen.get()) {
                              String var43 = var12 + "," + var15.field_5.asLong() + "," + System.currentTimeMillis();
                              field_8.setProperty(field_10 + "|" + var9, var43);
                              field_14 = true;
                           }
                        }
                     }
                  }
               }
            }

            field_6.entrySet().removeIf(var1x -> {
               if (var4.contains(var1x.getKey())) {
                  return false;
               }

               fn_7(var1x.getValue(), false);
               return true;
            });
            if (field_15 % 200L == 0L) {
               fn_6();
            }

            if (field_2.enabled()) {
               field_21 = null;
               field_20 = null;
               field_19 = 0;
               long var28 = 0L;
               double var31 = Double.MAX_VALUE;

               for (ScanHelper_6 var35 : field_6.values()) {
                  if (var35.field_2 == 1 && var35.field_5 != null) {
                     double var38 = var35.field_5.getSquaredDistance(var0.player.getEntityPos());
                     if (var38 < var31) {
                        var31 = var38;
                        field_20 = var35.field_5;
                        field_22 = var35.field_1;
                     }
                  }
               }

               if (field_20 == null && saveLastSeen.get()) {
                  for (String var36 : field_8.stringPropertyNames()) {
                     if (var36.startsWith(field_10 + "|")) {
                        try {
                           String[] var39 = field_8.getProperty(var36).split(",");
                           long var41 = Long.parseLong(var39[2]);
                           if (var41 > var28) {
                              field_20 = BlockPos.fromLong(Long.parseLong(var39[1]));
                              var28 = var41;
                              field_22 = var39[0];
                           }
                        } catch (Exception var17) {
                        }
                     }
                  }
               }

               if (field_20 != null) {
                  for (Entry var37 : SusHudOverlay.field_2.entrySet()) {
                     if (!(field_20.getSquaredDistance(((ChunkPos)var37.getKey()).getCenterAtY(field_20.getY())) > 25600.0)) {
                        SignalAtScoreRecord var40 = ScanHelper_20.fn_7((ScanHelper_5)var37.getValue(), SusHudOverlay.field_3.get(var37.getKey()), null);
                        if (var40 != null) {
                           double var42 = Math.sqrt(field_20.getSquaredDistance(var40.at()));
                           if (!(var42 > 144.0)) {
                              int var44 = (int)Math.min(99.0, var40.score() * 0.66 + 34.0 * (1.0 - var42 / 144.0));
                              if (var44 > field_19) {
                                 field_21 = var40.at();
                                 field_19 = var44;
                              }
                           }
                        }
                     }
                  }

                  if (field_15 <= field_16
                     && field_15 - field_17 >= 20L
                     && field_21 != null
                     && field_21.getSquaredDistance(var0.player.getEntityPos()) < alertRadius.get() * alertRadius.get()) {
                     field_18 = (int)field_15 + 110;
                     field_16 = 0L;
                  }
               }
            }
         }
      } else {
         if (!field_6.isEmpty() || !field_10.isEmpty()) {
            fn_6();
            field_6.clear();
            field_10 = "";
            field_21 = null;
            field_20 = null;
         }

         if (var0.world == null) {
            field_7.clear();
            field_12 = null;
            field_18 = 0;
            field_16 = 0;
         }
      }
   }

   private static void fn_10(DrawContext var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.player != null && (field_1.enabled() || field_2.enabled())) {
         TextRenderer var2 = var1.textRenderer;
         int var3 = (WaypointHudOverlay.fn_2() ? 55 : 17) + (var1.player.getStatusEffects().isEmpty() ? 0 : 50);
         int var4 = var0.getScaledWindowWidth() - 178;
         boolean var5 = false;
         if (field_1.enabled()) {
            for (ScanHelper_6 var7 : field_6.values()) {
               if (var7.field_3 >= 0L && field_15 - var7.field_3 >= 40L) {
                  if (!var5 && dancingSkin.get() && var7.field_4 != null) {
                     var5 = true;
                     fn_12(var0, var7.field_4, var4 - 28, var3 + 24);
                  }

                  var0.fill(var4, var3, var0.getScaledWindowWidth() - 4, var3 + 12, -1156572889);
                  var0.drawText(var2, var7.field_1 + "  ·  TAB?  " + (field_15 - var7.field_3) / 20L + "s", var4 + 4, var3 + 2, -27011, true);
                  var3 += 12;
                  if (var3 > 145) {
                     break;
                  }
               }
            }
         }

         if (field_2.enabled()) {
            if (field_15 < field_18) {
               Matrix3x2fStack var10 = var0.getMatrices();
               var10.pushMatrix();
               var10.translate(var0.getScaledWindowWidth() / 2.0F, 34.0F);
               var10.scale(1.6F, 1.6F);
               var0.drawCenteredTextWithShadow(var2, GuiManager.fn_3("Possible media base", "Gần điểm nghi có base Media"), 0, 0, -12972);
               var10.popMatrix();
            }

            var3 += 4;

            for (ScanHelper_6 var13 : field_6.values()) {
               if (var13.field_2 > 0 && var3 < Math.min(240, var0.getScaledWindowHeight() - 40)) {
                  var0.drawText(
                     var2,
                     var13.field_1 + "  " + (var13.field_5 == null ? "?" : ScanHelper_20.fn_9(var1.player.getEntityPos(), var13.field_5)),
                     var4,
                     var3,
                     var13.field_2 == 2 ? -40337 : -1919745,
                     true
                  );
                  var3 += 12;
               }
            }

            if (field_20 != null) {
               var0.drawText(var2, "Lead " + field_19 + "%  ·  " + field_22, var4, var3, -12964, true);
               var3 += 12;
            }

            if (showHistory.get() && MinecraftClient.getInstance().isShiftPressed()) {
               var0.drawText(var2, field_11, var4, var3, -7668778, true);
               var3 += 12;

               for (String var14 : field_7.getOrDefault(field_10, new ArrayDeque<>())) {
                  if (var3 > Math.min(260, var0.getScaledWindowHeight() - 22)) {
                     break;
                  }

                  var0.drawText(var2, var14, var4, var3, -1709328, true);
                  var3 += 11;
               }
            }
         }
      }
   }

   private static void fn_11(DrawContext var0, Identifier var1, int var2, int var3, int var4, int var5, float var6) {
      Matrix3x2fStack var7 = var0.getMatrices();
      var7.pushMatrix();
      var7.translate(var2, var3);
      var7.rotate((float)Math.toRadians(var6));
      var0.drawTexture(RenderPipelines.GUI_TEXTURED, var1, -2, 0, var4, var5, 4, 12, 4, 12, 64, 64);
      var7.popMatrix();
   }

   private static void fn_12(DrawContext var0, Identifier var1, int var2, int var3) {
      float var4 = (float)field_15 * 0.36F;
      float var5 = (float)Math.sin(var4);
      Matrix3x2fStack var6 = var0.getMatrices();
      var6.pushMatrix();
      var6.translate(var2, var3 + 3.0F * Math.abs(var5));
      var6.scale(1.65F, 1.65F);
      var6.rotate((float)Math.toRadians(10.0F * var5));
      var0.drawTexture(RenderPipelines.GUI_TEXTURED, var1, -4, -16, 8.0F, 8.0F, 8, 8, 8, 8, 64, 64);
      var0.drawTexture(RenderPipelines.GUI_TEXTURED, var1, -4, -16, 40.0F, 8.0F, 8, 8, 8, 8, 64, 64);
      var0.drawTexture(RenderPipelines.GUI_TEXTURED, var1, -4, -8, 20.0F, 20.0F, 8, 12, 8, 12, 64, 64);
      fn_11(var0, var1, -6, -8, 44, 20, 85.0F + 56.0F * var5);
      fn_11(var0, var1, 6, -8, 36, 52, -85.0F + 56.0F * var5);
      fn_11(var0, var1, -2, 4, 4, 20, 15.0F - 24.0F * var5);
      fn_11(var0, var1, 2, 4, 20, 52, -15.0F - 24.0F * var5);
      var6.popMatrix();
   }
}
