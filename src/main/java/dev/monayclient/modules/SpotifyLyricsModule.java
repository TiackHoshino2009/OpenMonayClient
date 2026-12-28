package dev.monayclient.modules;

import dev.monayclient.event.LifecycleHooks;
import dev.monayclient.event.Render2DEvent;
import dev.monayclient.gui.GuiManager;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.render.WorldDrawSession;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class SpotifyLyricsModule extends Module {
   private final Setting<ManualSpotifyEnum> clockSource = Settings.enumValue("ClockSource", ManualSpotifyEnum.Manual);
   private final Setting<Boolean> scatterWords = Settings.bool("ScatterWords", true);
   private final Setting<Boolean> wordsOnFloor = Settings.bool("WordsOnFloor", true);
   private final Setting<Boolean> smartPlacement = Settings.bool("SmartPlacement", true);
   private final Setting<Boolean> turnToFaceYou = Settings.bool("TurnToFaceYou", true);
   private final Setting<Boolean> sparkles = Settings.bool("Sparkles", true);
   private final Setting<Boolean> pauseLyrics = Settings.bool("PauseLyrics", false);
   private final Setting<Double> offsetSeconds = Settings.number("OffsetSeconds", -30.0, 600.0, 0.0, 0.1);
   private final Setting<Integer> lyricColor = Settings.color("LyricColor", -8836);
   private static final Pattern field_1 = Pattern.compile("^\\s*\\[(\\d{1,3}):(\\d{1,2}(?:\\.\\d{1,3})?)](.*)$");
   private static final Pattern field_2 = Pattern.compile("<(\\d{1,3}):(\\d{1,2}(?:\\.\\d{1,3})?)>|[^\\s<]+");
   private final List<AtEndWordsRecord> field_3 = new ArrayList<>();
   private final List<WordPRotRecord> field_4 = new ArrayList<>();
   private int field_5 = -1;
   private int field_6;
   private double field_7;
   private long field_8;
   private String field_9 = "";
   private ManualSpotifyEnum field_10;
   private Object field_11;
   private int field_12 = -1;

   public SpotifyLyricsModule() {
      super("SpotifyLyrics", ModuleCategory.RENDER);
      LifecycleHooks.field_2.register(this::fn_6);
      LifecycleHooks.field_1.register(var1 -> {
         if (this.enabled() && !this.field_9.isEmpty()) {
            var1.context().drawText(MinecraftClient.getInstance().textRenderer, this.field_9, 8, 23, -12700, true);
         }
      });
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(
         this.clockSource,
         this.offsetSeconds,
         this.pauseLyrics,
         this.scatterWords,
         this.wordsOnFloor,
         this.smartPlacement,
         this.turnToFaceYou,
         this.sparkles,
         this.lyricColor
      );
   }

   private static double fn_1(Matcher var0) {
      return 60 * Integer.parseInt(var0.group(1)) + Double.parseDouble(var0.group(2));
   }

   public int visibleWords() {
      return this.field_4.size();
   }

   private void fn_2() {
      this.field_3.clear();
      this.field_4.clear();
      this.field_12 = -1;
      this.field_5 = -1;
      this.field_7 = 0.0;
      this.field_8 = System.nanoTime();
      this.field_6 = 0;
      this.field_10 = this.clockSource.get();
      Path var1 = GuiManager.fn_10().resolve("lyrics.lrc");
      TreeMap<Double, String> var2 = new TreeMap<>();

      try {
         if (Files.size(var1) > 524288L) {
            throw new IOException();
         }

         for (String var4 : Files.readAllLines(var1)) {
            Matcher var5 = field_1.matcher(var4.replace("\ufeff", ""));
            if (var5.matches()) {
               var2.put(fn_1(var5), var5.group(3).strip());
            }
         }

         for (Entry<Double, String> var17 : var2.entrySet()) {
            double var18 = var17.getKey();
            double var7 = Objects.requireNonNullElse(var2.higherKey(var18), var18 + 5.0);
            ArrayList<SAtRecord> var9 = new ArrayList<>();
            Matcher var10 = field_2.matcher(var17.getValue());
            double var11 = -1.0;

            while (var10.find() && var9.size() < 48) {
               if (var10.group(1) != null) {
                  var11 = fn_1(var10);
               } else {
                  String var13 = var10.group().replace("§", "");
                  if (var13.length() > 32) {
                     var13 = var13.substring(0, 32);
                  }

                  var9.add(new SAtRecord(var13, var11));
                  var11 = -1.0;
               }
            }

            for (int var19 = 0; var19 < var9.size(); var19++) {
               SAtRecord var14 = (SAtRecord)var9.get(var19);
               if (var14.at() < 0.0) {
                  var9.set(var19, new SAtRecord(var14.s(), var18 + (var7 - var18) * var19 / var9.size()));
               }
            }

            if (!var9.isEmpty()) {
               this.field_3.add(new AtEndWordsRecord(var18, var7, List.copyOf(var9)));
            }
         }
      } catch (Exception var15) {
      }

      this.field_9 = this.field_3.isEmpty() ? GuiManager.fn_3("Add lyrics.lrc and re-enable Lyrics", "Thêm lyrics.lrc rồi bật lại Lyrics") : "";
   }

   @Override
   protected void onEnable() {
      this.fn_2();
   }

   @Override
   protected void onDisable() {
      this.field_3.clear();
      this.field_4.clear();
      this.field_11 = null;
   }

   private void fn_3() {
      Path var1 = GuiManager.fn_10().resolve("spotify-clock.txt");

      try {
         if (Files.size(var1) > 128L || System.currentTimeMillis() - Files.getLastModifiedTime(var1).toMillis() > 2300L) {
            throw new IOException();
         }

         double var2 = Double.parseDouble(Files.readString(var1).trim());
         if (!Double.isFinite(var2) || var2 < 0.0) {
            throw new IOException();
         }

         this.field_7 = var2;
         this.field_9 = "";
      } catch (Exception var4) {
         this.field_9 = GuiManager.fn_3("Waiting for Spotify clock", "Đang chờ đồng hồ Spotify");
         this.field_4.clear();
      }
   }

   private boolean fn_4(MinecraftClient var1, Vec3d var2, double var3, float var5) {
      Vec3d var6 = Vec3d.fromPolar(0.0F, var5 + 90.0F);

      for (double var10 : new double[]{-var3 / 2.0, 0.0, var3 / 2.0}) {
         Vec3d var12 = var2.add(var6.multiply(var10));
         if (!var1.world.isAir(BlockPos.ofFloored(var12))
            || var1.world.raycast(new RaycastContext(var1.player.getEyePos(), var12, ShapeType.COLLIDER, FluidHandling.NONE, var1.player)).getType()
               != Type.MISS) {
            return false;
         }
      }

      return true;
   }

   private void fn_5(MinecraftClient var1, AtEndWordsRecord var2, double var3) {
      this.field_4.clear();
      float var5 = var1.player.getYaw();
      Vec3d var6 = Vec3d.fromPolar(0.0F, var5);
      Vec3d var7 = Vec3d.fromPolar(0.0F, var5 + 90.0F);
      boolean var8 = this.wordsOnFloor.get() && (this.field_5 + 1) % 4 == 0;
      Random var9 = new Random(18331L * this.field_5);
      int var10 = 0;

      for (SAtRecord var12 : var2.words()) {
         if (var12.at() <= var3) {
            var10++;
         }
      }

      var10 = Math.max(0, var10 - 12);

      for (int var32 = 0; var32 < var2.words().size(); var32++) {
         SAtRecord var33 = var2.words().get(var32);
         double var13 = this.scatterWords.get() ? var9.nextDouble() * 0.44 - 0.22 : 0.0;
         double var15 = this.scatterWords.get() ? var9.nextDouble() * 0.46 : 0.0;
         float var17 = this.scatterWords.get() ? var9.nextFloat() * 25.0F - 12.0F : 0.0F;
         if (!(var33.at() > var3) && var32 >= var10) {
            int var18 = var32 / 4;
            int var19 = var32 % 4;
            int var20 = Math.min(4, var2.words().size() - 4 * var18);
            double var21 = 1.12 * (var19 - (var20 - 1) * 0.5);
            double var23 = var1.textRenderer.getWidth(var33.s()) * 0.024;

            for (int var25 = 0; var25 < 5; var25++) {
               double var26 = 1.0 - var25 * 0.163;
               Vec3d var28 = var1.player
                  .getEntityPos()
                  .add(var6.multiply((4.35 + var15 + (var8 ? -0.65 * (var18 % 3) : 0.0)) * var26))
                  .add(var7.multiply(var21 * var26));
               if (var8) {
                  BlockPos var29 = BlockPos.ofFloored(var28.add(0.0, 0.65, 0.0));
                  int var30 = 0;

                  while (var30++ < 4 && var1.world.isAir(var29.down())) {
                     var29 = var29.down();
                  }

                  if (!var1.world.getBlockState(var29.down()).isSideSolidFullSquare(var1.world, var29.down(), Direction.UP)) {
                     continue;
                  }

                  var28 = new Vec3d(var28.x, var29.getY() + 0.036, var28.z);
               } else {
                  var28 = var28.add(0.0, 1.98 - 0.47 * (var18 % 3) + var13, 0.0);
               }

               if (!this.smartPlacement.get() || this.fn_4(var1, var28, var23, var5)) {
                  this.field_4.add(new WordPRotRecord(var33, var28, var17, var5, var8));
                  break;
               }
            }
         }
      }
   }

   @Override
   public void tick(MinecraftClient var1) {
      if (var1.player != null && var1.world != null) {
         if (this.field_10 != this.clockSource.get() || this.field_11 != var1.world) {
            this.field_11 = var1.world;
            this.fn_2();
         }

         if (!this.field_3.isEmpty()) {
            long var2 = System.nanoTime();
            double var4 = (var2 - this.field_8) * 1.0E-9;
            this.field_8 = var2;
            if (!this.pauseLyrics.get()) {
               if (this.field_10 == ManualSpotifyEnum.Spotify) {
                  if (this.field_6++ % 3 == 0) {
                     this.fn_3();
                  }

                  if (!this.field_9.isEmpty()) {
                     this.field_12 = -1;
                     return;
                  }
               } else if (!var1.isPaused()) {
                  this.field_7 += var4;
               }

               double var6 = this.field_7 + this.offsetSeconds.get();
               int var8 = this.field_5;
               if (var8 < 0 || var8 >= this.field_3.size() || this.field_3.get(var8).at() > var6) {
                  var8 = -1;
               }

               while (var8 + 1 < this.field_3.size() && this.field_3.get(var8 + 1).at() <= var6) {
                  var8++;
               }

               if (var8 >= 0 && !(var6 > this.field_3.get(var8).end())) {
                  AtEndWordsRecord var9 = this.field_3.get(var8);
                  int var10 = 0;

                  for (SAtRecord var12 : var9.words()) {
                     if (var12.at() <= var6) {
                        var10++;
                     }
                  }

                  if (this.field_5 != var8 || this.field_12 != var10) {
                     this.field_5 = var8;
                     this.field_12 = var10;
                     this.fn_5(var1, var9, var6);
                  }
               } else {
                  this.field_4.clear();
                  this.field_12 = -1;
                  this.field_5 = var8;
               }
            }
         }
      } else {
         this.field_11 = null;
      }
   }

   private void fn_6(Render2DEvent var1) {
      if (this.enabled() && !this.field_4.isEmpty() && var1.context().matrixStack() != null && !MinecraftClient.getInstance().options.hudHidden) {
         MinecraftClient var2 = MinecraftClient.getInstance();
         if (var2.player != null && var2.world == this.field_11) {
            try (WorldDrawSession var3 = new WorldDrawSession(var1)) {
               for (WordPRotRecord var5 : this.field_4) {
                  SAtRecord var6 = var5.word();
                  double var7 = Math.max(0.0, this.field_7 + this.offsetSeconds.get() - var6.at());
                  float var9 = Math.min(0.024F, 1.05F / Math.max(1, var2.textRenderer.getWidth(var6.s())));
                  if (!this.smartPlacement.get()
                     || this.fn_4(
                        var2, var5.p(), var2.textRenderer.getWidth(var6.s()) * var9, this.turnToFaceYou.get() ? var2.player.getYaw() : var5.yaw()
                     )) {
                     var3.text(
                        var5.p(),
                        var6.s(),
                        this.lyricColor.get(),
                        var9 * (1.0F + (float)Math.sin(Math.min(1.0, var7 * 4.0) * Math.PI) * 0.23F),
                        this.turnToFaceYou.get(),
                        var5.flat(),
                        var5.rot(),
                        var5.yaw()
                     );
                     if (this.sparkles.get() && var7 < 0.45) {
                        var3.field_6.glint(var5.p().add(0.0, 0.14 + var7, 0.0), 0.13, this.lyricColor.get(), (int)(240.0 * (1.0 - var7 / 0.45)));
                     }
                  }
               }
            }
         }
      }
   }
}
