package dev.monayclient.modules;

import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.module.ModuleManager;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.pack.PackScreen;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.scoreboard.number.NumberFormat;
import net.minecraft.scoreboard.number.StyledNumberFormat;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;

public final class StreamerModeGroup extends Module {
   public static final StreamerModeGroup field_1 = new StreamerModeGroup("StreamerMode");
   public static final StreamerModeGroup field_2 = new StreamerModeGroup("StatsHider");
   public static final StreamerModeGroup field_3 = new StreamerModeGroup("FakeStats");
   public static final StreamerModeGroup field_4 = new StreamerModeGroup("CinematicGrading");
   private static final List<Setting<String>> field_5 = List.of(
      Settings.string("Money", "1.2M"),
      Settings.string("Shards", "250"),
      Settings.string("Kills", "42"),
      Settings.string("Deaths", "3"),
      Settings.string("Playtime", "2h 15m")
   );
   private static final Setting<SunsetLagoonEnum> grade = Settings.enumValue("Grade", SunsetLagoonEnum.Lagoon);
   private static final Setting<Double> intensity = Settings.number("Intensity", 1.0, 100.0, 38.0, 1.0);
   private static final Setting<Double> letterbox = Settings.number("Letterbox", 0.0, 18.0, 4.0, 1.0);
   private static final Setting<Boolean> vignette = Settings.bool("Vignette", true);
   private static final Pattern field_6 = Pattern.compile(
      "(?iu)(?<![\\p{L}0-9_])(money|balance|coins?|số dư|tiền|shards?|mảnh|kills?|hạ gục|deaths?|lần chết|play\\s*time|thời gian chơi|thời gian online)(?![\\p{L}_])"
   );
   private static final Pattern field_7 = Pattern.compile("(?iu)(?:[$€£₫¥]\\s*)?[+-]?[\\d][\\d.,:' ]*(?:[a-z₫%$]{1,7}\\b)?(?:\\s*\\d+[a-z]{1,7})*");
   private static boolean field_8;
   private static int field_9;

   private StreamerModeGroup(String var1) {
      super(var1, var1.equals("CinematicGrading") ? ModuleCategory.RENDER : ModuleCategory.MISC);
   }

   public static void registerModules(ModuleManager var0) {
      for (StreamerModeGroup var2 : List.of(field_1, field_2, field_3, field_4)) {
         var0.register(var2);
      }
   }

   @Override
   public List<Setting<?>> settings() {
      if (this == field_3) {
         return new ArrayList<>(field_5);
      } else {
         return this == field_4 ? List.of(grade, intensity, vignette, letterbox) : List.of();
      }
   }

   public static boolean fn_1() {
      return field_1.enabled();
   }

   public static boolean fn_2() {
      return fn_1() || field_2.enabled();
   }

   private static void fn_3() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      if (var0 != null && var0.getWindow() != null) {
         var0.updateWindowTitle();
         if (var0.inGameHud != null) {
            var0.inGameHud.getChatHud().reset();
         }
      }
   }

   @Override
   protected void onEnable() {
      if (this == field_1) {
         field_8 = !field_2.enabled();
         field_2.setEnabled(true);
      }

      if (this != field_4) {
         fn_3();
      }
   }

   @Override
   protected void onDisable() {
      if (this == field_1 && field_8) {
         field_2.setEnabled(false);
      }

      if (this != field_4) {
         fn_3();
      }
   }

   @Override
   public void tick(MinecraftClient var1) {
      if (this == field_1 && !field_2.enabled()) {
         field_2.setEnabled(true);
      }

      if (this == field_3 && var1.currentScreen == null && var1.player != null && var1.player.age % 10 == 0) {
         int var2 = 1;

         for (Setting var4 : field_5) {
            var2 = var2 * 31 + ((String)var4.get()).hashCode();
         }

         if (var2 != field_9) {
            field_9 = var2;
            fn_3();
         }
      }
   }

   public static boolean fn_4(Screen var0) {
      if (var0 != null && fn_1()) {
         String var1 = var0.getClass().getName().toLowerCase(Locale.ROOT);
         return var0 instanceof PackScreen || var1.contains(".modmenu.");
      } else {
         return false;
      }
   }

   private static String fn_5(String var0) {
      String var1 = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘꞯʀꜱᴛᴜᴠᴡxʏᴢ";
      StringBuilder var2 = new StringBuilder();

      for (char var6 : var0.toCharArray()) {
         int var7 = var1.indexOf(var6);
         var2.append(var7 < 0 ? var6 : (char)(97 + var7));
      }

      return var2.toString();
   }

   private static String fn_6(String var0) {
      if (fn_2()) {
         return "***";
      }

      int var1 = switch (var0.toLowerCase(Locale.ROOT)) {
         case "shard", "shards", "mảnh" -> 1;
         case "kill", "kills", "hạ gục" -> 2;
         case "death", "deaths", "lần chết" -> 3;
         case "money", "balance", "coin", "coins", "tiền", "số dư" -> 0;
         default -> 4;
      };
      String var4 = field_5.get(var1).get().replaceAll("[^0-9a-zA-Z.,:$+ -]", "").trim();
      return var4.isEmpty() ? "0" : var4.substring(0, Math.min(16, var4.length()));
   }

   public static Text fn_7(Text var0) {
      if (var0 != null && (fn_2() || field_3.enabled())) {
         String var1 = var0.getString().replaceAll("§.", "");
         String var2 = fn_5(var1);
         Matcher var3 = field_6.matcher(var2);
         StringBuilder var4 = new StringBuilder();
         int var5 = 0;

         while (var3.find()) {
            if (var3.start() >= var5) {
               int var6 = var3.end();
               Matcher var7 = field_6.matcher(var2);
               int var8 = var7.find(var6) ? var7.start() : var1.length();
               Matcher var9 = field_7.matcher(var2).region(var6, var8);
               if (var9.find()) {
                  var4.append(var1, var5, var9.start()).append(fn_6(var3.group()));
                  var5 = var9.end();
                  if (var5 > 0 && var1.charAt(var5 - 1) == ' ') {
                     var4.append(' ');
                  }
               }
            }
         }

         return (Text)(var5 == 0 ? var0 : Text.literal(var4.append(var1.substring(var5)).toString()).setStyle(var0.getStyle()));
      } else {
         return var0;
      }
   }

   public static boolean fn_8(DrawContext var0, ScoreboardObjective var1) {
      if (!fn_2() && !field_3.enabled()) {
         return false;
      }

      MinecraftClient var2 = MinecraftClient.getInstance();
      TextRenderer var3 = var2.textRenderer;
      Scoreboard var4 = var1.getScoreboard();
      List<ScoreboardEntry> var5 = var4.getScoreboardEntries(var1)
         .stream()
         .filter(var0x -> !var0x.hidden())
         .sorted(Comparator.comparingInt(ScoreboardEntry::value).reversed().thenComparing(ScoreboardEntry::owner, String.CASE_INSENSITIVE_ORDER))
         .limit(15L)
         .toList();
      NumberFormat var6 = var1.getNumberFormatOr(StyledNumberFormat.RED);
      Text var7 = fn_7(var1.getDisplayName());
      int var8 = var3.getWidth(var7);
      ArrayList<Text[]> var9 = new ArrayList<>();

      for (ScoreboardEntry var11 : var5) {
         MutableText var12 = Team.decorateName(var4.getScoreHolderTeam(var11.owner()), var11.name());
         Matcher var13 = field_6.matcher(fn_5(var12.getString()));
         Text var14 = fn_7(var12);
         MutableText var15 = var11.formatted(var6);
         if (var13.find() && !var15.getString().isBlank()) {
            var15 = Text.literal(fn_6(var13.group()));
         }

         var8 = Math.max(var8, var3.getWidth(var14) + var3.getWidth(var15) + 6);
         var9.add(new Text[]{var14, var15});
      }

      int var16 = var0.getScaledWindowWidth() - 3;
      int var17 = var16 - var8;
      int var18 = var0.getScaledWindowHeight() / 2 - var5.size() * 6 - 10;
      var0.fill(var17 - 3, var18 - 2, var16 + 3, var18 + 9, -1761277683);
      var0.drawText(var3, var7, var17 + (var8 - var3.getWidth(var7)) / 2, var18, -1, false);

      for (Text[] var20 : var9) {
         var18 += 9;
         var0.fill(var17 - 3, var18, var16 + 3, var18 + 9, 1879378189);
         var0.drawText(var3, var20[0], var17, var18, -1, false);
         var0.drawText(var3, var20[1], var16 - var3.getWidth(var20[1]), var18, -35981, false);
      }

      if (!fn_2()) {
         var0.drawText(var3, "MZ  ·  LOCAL", var17, var18 + 11, -13738, true);
      }

      return true;
   }

   public static void fn_9(DrawContext var0) {
      if (field_4.enabled()) {
         int var1 = var0.getScaledWindowWidth();
         int var2 = var0.getScaledWindowHeight();
         int var3 = intensity.get().intValue();
         int var4 = grade.get().ordinal();
         int[] var5 = new int[]{12798550, 25739, 2700355, 16689477};
         int[] var6 = new int[]{16755256, 135988, 263697, 5511183};
         var0.fillGradient(0, 0, var1, var2, var3 << 24 | var5[var4], var3 << 24 | var6[var4]);
         if (vignette.get()) {
            var0.fillGradient(0, 0, var1, var2 / 4, var3 << 24, 0);
            var0.fillGradient(0, var2 * 3 / 4, var1, var2, 0, var3 << 24);
         }

         int var7 = var2 * letterbox.get().intValue() / 100;
         if (var7 > 0) {
            var0.fill(0, 0, var1, var7, -16579577);
            var0.fill(0, var2 - var7, var1, var2, -16579577);
         }
      }
   }
}
