package dev.monayclient.gui;

import dev.monayclient.MonayClient;
import dev.monayclient.config.ConfigManager;
import dev.monayclient.config.ConfigSync;
import dev.monayclient.hud.HudModuleIcons;
import dev.monayclient.module.Module;
import dev.monayclient.modules.AutoBuildModule;
import dev.monayclient.modules.BlockESPModule;
import dev.monayclient.modules.BoxRectEnum;
import dev.monayclient.modules.ESPRangeGroup;
import dev.monayclient.modules.FriendsModule;
import dev.monayclient.modules.KnifeModule;
import dev.monayclient.modules.ModelPresetGroup;
import dev.monayclient.modules.ModulesHelper_23;
import dev.monayclient.modules.ModulesHelper_34;
import dev.monayclient.modules.NameProtectModule;
import dev.monayclient.modules.PlayerESPModule;
import dev.monayclient.modules.StorageESPModule;
import dev.monayclient.modules.WorkRadiusGroup;
import dev.monayclient.scan.PosDescriptionScoreRecord;
import dev.monayclient.scan.ScanHelper_18;
import dev.monayclient.scan.SusChunkFinderModule;
import dev.monayclient.scan.SusHudOverlay;
import dev.monayclient.setting.Setting;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.Normalizer;
import java.text.Normalizer.Form;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.PlayerSkinDrawer;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import org.joml.Matrix3x2fStack;
import org.slf4j.LoggerFactory;

public final class SusEspScreen extends Screen {
   private static final int field_1 = -920843;
   private static final int field_2 = -5722179;
   private static final int field_3 = -8221793;
   private static final int field_4 = -14012357;
   private static final int field_5 = -15460579;
   private static final int field_6 = 76;
   private static final int field_7 = 708;
   private static final DateTimeFormatter field_8 = DateTimeFormatter.ofPattern("HH:mm");
   private static final String[] field_9 = new String[]{
      "Chiến đấu", "Di chuyển", "DonutSMP", "Hiển thị", "Tiện ích", "All", "Tự động", "Cài đặt", "Cấu hình", "Màu sắc", "Bạn bè"
   };
   private final Screen field_10;
   private final List<XYWRecord_4> field_11 = new ArrayList<>();
   private final Map<String, Float> field_12 = new HashMap<>();
   private final Map<Module, String> field_13 = new LinkedHashMap<>();
   private final Map<Module, String> field_14 = new LinkedHashMap<>();
   private final float[] field_15 = new float[12];
   private final Map<Module, String> field_16 = new HashMap<>();
   private static int field_17 = 5;
   private static int field_18 = 1;
   private int field_19 = 76;
   private int field_20;
   private static int field_21;
   private final Map<Module, Setting<Integer>> field_22 = new HashMap<>();
   private final Map<Module, Integer> field_23 = new HashMap<>();
   private int field_24 = field_17;
   private int field_25;
   private int field_26;
   private int field_27 = -1;
   private long field_28;
   private long field_29;
   private long field_30;
   private long field_31;
   private long field_32;
   private long field_33;
   private float field_34;
   private float field_35;
   private float field_36 = 1.0F;
   private float field_37;
   private float field_38;
   private float field_39;
   private float field_40;
   private float field_41;
   private float field_42;
   private float field_43;
   private float field_44;
   private float field_45;
   private float field_46;
   private float field_47;
   private boolean field_48;
   private boolean field_49;
   private boolean field_50;
   private boolean field_51;
   private XYWRecord_4 field_52;
   private GuiCanvas field_53;
   private Module field_54;
   private Module field_55;
   private GuiInputHelper field_56;
   private final Set<Module> field_57 = new HashSet<>();
   private String field_58 = "";
   private String field_59 = "";
   private String field_60 = "";
   private String field_61 = "";
   private String field_62 = "";
   private String field_63 = "";
   private Setting<?> field_64;
   private Setting<?> field_65;
   private Setting<?> field_66;
   private NONESEARCHEnum field_67 = NONESEARCHEnum.NONE;
   static final List<String> field_68 = List.of(
      "SusChunkFinder",
      "ChunkFinder",
      "PlayersChunkFinder",
      "MZSusChunkFinder",
      "SusScore",
      "SusZone",
      "SusLayers",
      "SusGeode",
      "SusGrowth",
      "SusPaths",
      "SusGarden",
      "CrystalFinder",
      "SusFarm",
      "SusBloom",
      "SusV2",
      "SusV3",
      "SusEcho",
      "DeepScan",
      "PrimeChunkFinder",
      "ChunkFinderBetter",
      "TunnelBaseFinder",
      "StashFinder",
      "SeedChunkFinder",
      "LightFinder",
      "LuckyFinder",
      "RtpBaseFinder",
      "MediaBaseFinder",
      "PlayerActivityV4",
      "SusSurface",
      "SusRooms",
      "CaveAnalyzer",
      "SmartTunnelGuide"
   );
   private ConfigSync field_69;

   private void fn_1() {
      for (int var1 = 0; var1 < GuiManager.field_7.size(); var1++) {
         for (Module var3 : GuiManager.field_7.get(var1)) {
            this.field_23.put(var3, var1);

            for (Setting var5 : var3.settings()) {
               if (var5.isColor() && (!this.field_22.containsKey(var3) || var5.name().equals("CombinedColor"))) {
                  this.field_22.put(var3, var5);
               }
            }
            String var7 = switch (var3.name()) {
               case "SusBloom" -> "apex suschunkfinder classic sus v1";
               case "SusV2" -> "apex suschunkv2 sus chunk v2";
               case "SusV3" -> "apex suschunkv3 sus chunk v3";
               case "SusEcho" -> "apex suschunkleakestan leakestan";
               case "SuspiciousESP" -> "apex sus esp";
               case "LootESP" -> "arrowitemfinder";
               case "DeepScan" -> "deepscanchunkfinder";
               case "AutoTool" -> "legitautotool dung cu dao khoi";
               case "PlayerESP" -> "ptplayeresp nguoi choi";
               case "AutoDTap" -> "dtap d tap double tap crystal pha le";
               case "SafeAnchorV1" -> "safe anchor v1 neo glowstone chan";
               case "DragonElytra" -> "elytra rong canh rong dragon wings flight bay";
               case "CometTrail" -> "motion movement duoi sao vet sang di chuyen";
               case "LandingNova" -> "nhay tiep dat song xung kich";
               case "KillEffect" -> "kill player killfx ha guc set rong";
               case "ItemFinder" -> "find item loot do roi khung vat pham";
               case "CrystalFinder" -> "amethyst cluster chunk tim thach anh";
               case "AutoTotem" -> "arrow auto totem autototem autotem refill vat to";
               case "InventoryTotemV1" -> "auto inventory totem v1 auto inv totem";
               case "AnchorMacroV1" -> "single anchor double anchor double anchor safe neo kep";
               case "PvPOverlay" -> "pvp hud armor giap vien tim";
               case "AutoShieldDisabler" -> "auto shield disabler auto shield breaker pha khien";
               case "TriggerBot" -> "trigger bot";
               case "SusChunkFinder" -> "sus base dau hieu tim can cu";
               case "PlayersChunkFinder" -> "nguoi choi hoat dong";
               default -> "";
            };
            this.field_14
               .put(
                  var3,
                  this.field_14.get(var3) + "|" + fn_3(var3.name()) + "|" + fn_3(var7 + " " + ModulesHelper_23.fn_1(var3)) + "|" + fn_3(GuiHelper_3.fn_1(var3))
               );
         }
      }
   }

   private void fn_2(Module var1, Setting<?> var2) {
      this.fn_12(NONESEARCHEnum.NONE);
      this.field_65 = null;
      this.field_49 = false;
      this.field_52 = null;
      this.field_11.clear();
      this.field_56 = new GuiInputHelper(var1, var2, var1x -> {
         this.field_56 = null;
         this.field_11.clear();
         if (var1x) {
            this.fn_10();
         }
      });
   }

   public SusEspScreen() {
      this(null);
   }

   public SusEspScreen(Screen var1) {
      super(Text.literal("Monay Client"));
      this.field_10 = var1;

      for (Module var3 : MonayClient.MODULES.all()) {
         String var4 = GuiManager.fn_4(var3);
         this.field_13.put(var3, var4);
         this.field_14.put(var3, fn_3(var4));
         if (GuiInputHelper.fn_1(var3)) {
            this.field_57.add(var3);
         }
      }

      this.fn_1();
      this.field_40 = this.field_39 = this.field_15[this.field_24];
   }

   protected void init() {
      this.field_28 = this.field_30 = System.nanoTime();
      this.field_52 = null;
      this.field_49 = false;
   }

   public boolean shouldPause() {
      return false;
   }

   public void renderBackground(DrawContext var1, int var2, int var3, float var4) {
   }

   private static String fn_3(String var0) {
      return Normalizer.normalize(var0.toLowerCase(Locale.ROOT).replace('đ', 'd'), Form.NFD).replaceAll("[^a-z0-9]", "");
   }

   private static float fn_4(float var0) {
      return Math.clamp(var0, 0.0F, 1.0F);
   }

   private static float fn_5(float var0) {
      return 1.0F - (1.0F - var0) * (1.0F - var0) * (1.0F - var0);
   }

   private boolean fn_6(float var1, float var2, float var3, float var4) {
      return this.field_37 >= var1
         && this.field_37 < var1 + var3
         && this.field_38 >= var2
         && this.field_38 < var2 + var4
         && (!this.field_48 || this.field_38 >= this.field_19 && this.field_38 < 708.0F);
   }

   private void fn_7(float var1, float var2, float var3, float var4, Runnable var5, Runnable var6) {
      float var7 = this.field_48 ? Math.max(this.field_19, var2) : var2;
      float var8 = this.field_48 ? Math.min(708.0F, var2 + var4) : var2 + var4;
      if (var8 > var7) {
         this.field_11.add(new XYWRecord_4(var1, var7, var3, var8 - var7, var5, var6));
      }
   }

   private void fn_8(float var1, float var2, float var3, float var4, Runnable var5) {
      this.fn_7(var1, var2, var3, var4, var5, null);
   }

   private void fn_9(String var1) {
      this.field_62 = var1;
      this.field_31 = System.nanoTime() + 1950000000L;
   }

   private void fn_10() {
      this.fn_9(GuiManager.fn_14() ? GuiManager.fn_3("Saved", "Đã lưu") : GuiManager.fn_3("Save failed", "Lỗi lưu file"));
   }

   private String fn_11(Module var1) {
      if (var1 == this.field_55) {
         return GuiManager.fn_3("Press a key", "Nhấn phím");
      } else {
         return var1.keybind() < 0
            ? ""
            : this.field_16
               .computeIfAbsent(var1, var0 -> InputUtil.fromKeyCode(new KeyInput(var0.keybind(), 0, 0)).getLocalizedText().getString().toUpperCase(Locale.ROOT));
      }
   }

   private void fn_12(NONESEARCHEnum var1) {
      this.field_67 = var1;
      this.field_55 = null;
      this.field_66 = null;
      this.field_64 = null;
      this.field_50 = var1 == NONESEARCHEnum.SEARCH;
      this.field_51 = false;
   }

   private void fn_13(int var1) {
      this.field_69 = null;
      if (this.field_54 == null && this.field_58.isEmpty()) {
         this.field_15[this.field_24] = this.field_40;
      }

      this.fn_12(NONESEARCHEnum.NONE);
      this.field_58 = "";
      this.field_54 = null;
      this.field_27 = -1;
      this.field_24 = var1;
      field_17 = var1;
      this.field_39 = this.field_40 = this.field_15[var1];
      this.field_47 = GuiManager.field_13 ? 1.0F : 0.0F;
   }

   public void showSettings(Module var1) {
      this.field_24 = this.field_23.getOrDefault(var1, this.field_24);
      this.fn_14(var1);
   }

   private void fn_14(Module var1) {
      this.field_41 = this.field_40;
      this.fn_12(NONESEARCHEnum.NONE);
      this.field_54 = var1;
      this.field_39 = this.field_40 = 0.0F;
      this.field_47 = GuiManager.field_13 ? 1.0F : 0.0F;
   }

   private void fn_15() {
      if (this.field_55 == null && this.field_66 == null && this.field_67 != NONESEARCHEnum.FIELD && this.field_67 != NONESEARCHEnum.FRIEND) {
         if (this.field_54 == null
            || !(this.field_10 instanceof LongVanScreen) && !(this.field_10 instanceof CategoryScreen) && !(this.field_10 instanceof DropScreen)) {
            if (this.field_54 != null) {
               this.field_54 = null;
               this.field_40 = this.field_39 = this.field_41;
               this.field_47 = GuiManager.field_13 ? 1.0F : 0.0F;
            } else if (this.field_58.isEmpty() && this.field_67 != NONESEARCHEnum.SEARCH) {
               this.close();
            } else {
               this.fn_12(NONESEARCHEnum.NONE);
               this.field_58 = "";
               this.field_40 = this.field_39 = this.field_15[this.field_24];
            }
         } else {
            this.close();
         }
      } else {
         this.fn_12(NONESEARCHEnum.NONE);
      }
   }

   private void fn_16(Module var1) {
      this.fn_12(NONESEARCHEnum.NONE);
      this.field_55 = var1;
      this.field_60 = GuiManager.fn_3("Esc cancels · Delete clears", "Esc hủy · Delete xóa");
   }

   private void fn_17(Module var1) {
      try {
         if (!HudModuleIcons.fn_4(var1)) {
            this.fn_9(GuiManager.fn_3("Enter a world first", "Vào thế giới trước"));
         }
      } catch (RuntimeException var3) {
         LoggerFactory.getLogger("MonayClient").error("Toggle " + var1.name(), var3);
         this.fn_9(GuiManager.fn_3("Unable to start", "Không thể bật"));
      }
   }

   private void fn_18(Module var1) {
      if (!GuiManager.field_8.remove(var1.name())) {
         GuiManager.field_8.add(var1.name());
      }
   }

   private String fn_19() {
      return NameProtectModule.fn_2(this.client.getSession().getUsername());
   }

   private String fn_20(String var1, boolean var2, float var3, int var4) {
      if (!var2) {
         return GuiCanvas.fn_8(var1, var4, var3);
      }

      while (var1.length() > 1 && GuiCanvas.fn_7(var1, var4) > var3 - 8.0F) {
         var1 = var1.substring(1);
      }

      return var1 + (this.field_29 / 500000000L % 2L == 0L ? "|" : "");
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      this.field_29 = System.nanoTime();
      this.field_45 = Math.min(0.08F, (float)(this.field_29 - this.field_30) * 1.0E-9F);
      this.field_30 = this.field_29;
      float var5 = GuiManager.field_13 ? fn_5(fn_4((float)(this.field_29 - this.field_28) / 1.8E8F)) : 1.0F;
      float var6 = Math.min(this.width / 1240.0F, this.height / 720.0F);
      float var7 = Math.min(0.964F, Math.max(0.789F, 1170.0F / this.client.getWindow().getFramebufferWidth()) * GuiManager.field_6[GuiManager.field_23] * 0.01F);
      if (this.width > this.height * 1.94F && this.client.getWindow().getFramebufferHeight() < 1160) {
         var7 = Math.max(var7, Math.min(0.965F, 0.93F * GuiManager.field_6[GuiManager.field_23] * 0.01F));
      }

      if (this.field_56 != null) {
         var7 = Math.max(var7, 0.942F);
      }

      this.field_36 = var6 * var7 * (0.968F + 0.032F * var5);
      this.field_34 = (this.width - 1240.0F * this.field_36) / 2.0F;
      this.field_35 = (this.height - 720.0F * this.field_36) / 2.0F + (1.0F - var5) * 9.0F * this.field_36;
      this.field_37 = (var2 - this.field_34) / this.field_36;
      this.field_38 = (var3 - this.field_35) / this.field_36;
      this.field_25 = GuiManager.fn_2();
      this.field_11.clear();
      this.field_61 = "";
      this.field_48 = false;
      this.field_47 = GuiManager.field_13 ? Math.max(0.0F, this.field_47 - this.field_45 * 6.0F) : 0.0F;
      this.field_39 = GuiManager.field_13 && !this.field_49
         ? this.field_39 + (this.field_40 - this.field_39) * (1.0F - (float)Math.exp(-this.field_45 * 22.0F))
         : this.field_40;
      if (Math.abs(this.field_39 - this.field_40) < 0.3F) {
         this.field_39 = this.field_40;
      }

      if (this.client.world == null) {
         WardrobePreviewRenderer.fn_1(var1, this.width, this.height, false);
      }

      var1.fill(0, 0, this.width, this.height, GuiCanvas.fn_5(0, (int)(var5 * (GuiManager.field_15 ? 151 : 55))));
      Matrix3x2fStack var8 = var1.getMatrices();
      var8.pushMatrix();
      var8.translate(this.field_34, this.field_35);
      var8.scale(this.field_36, this.field_36);
      if (this.field_56 != null) {
         try (GuiCanvas var40 = new GuiCanvas(var1)) {
            this.field_56.render(var40, this.field_37, this.field_38);
         } finally {
            var8.popMatrix();
         }
      } else {
         try (GuiCanvas var9 = new GuiCanvas(var1)) {
            this.field_53 = var9;
            this.field_53.round(-7.0F, -4.0F, 1254.0F, 735.0F, 30.0F, 1459815174);
            this.field_53.panel(0.0F, 0.0F, 1240.0F, 720.0F, 24.0F, GuiCanvas.fn_6(-14078664, this.field_25, 0.2F), -16184562);
            this.field_53.clip(12.0F, 12.0F, 1216.0F, 696.0F);
            this.field_53.glow(255.0F, 10.0F, 976.0F, 700.0F, -16184562, GuiCanvas.fn_6(this.field_25, -32732, 0.32F), 0.079F);
            this.field_53.resetClip();
            this.fn_21();
            this.fn_28();
            this.field_19 = !this.fn_24() && !this.fn_29() && !this.fn_22() ? 76 : 137;
            this.field_48 = true;
            this.field_53.clip(279.0F, this.field_19, 951.0F, 708 - this.field_19);
            this.field_44 = this.field_19 - this.field_39 + this.field_47 * 6.0F;
            int var10000;
            if (this.field_54 != null) {
               var10000 = this.fn_54();
            } else if (this.field_58.isEmpty() && this.field_24 >= 7 && this.field_24 != 11) {
               switch (this.field_24) {
                  case 7:
                     var10000 = this.fn_40();
                     break;
                  case 8:
                     var10000 = this.fn_43();
                     break;
                  case 9:
                     var10000 = this.fn_44();
                     break;
                  default:
                     var10000 = this.fn_46();
               }
            } else {
               var10000 = this.fn_35();
            }

            int var10 = var10000;
            this.field_48 = false;
            this.field_53.resetClip();
            this.field_26 = Math.max(0, var10 - (708 - this.field_19));
            this.field_40 = Math.clamp(this.field_40, 0.0F, this.field_26);
            if (this.field_26 > 0) {
               float var11 = 708 - this.field_19 - 12;
               this.field_46 = Math.max(45.0F, var11 * var11 / (this.field_26 + var11));
               this.field_53
                  .round(
                     1232.0F,
                     this.field_19 + 6 + (var11 - this.field_46) * fn_4(this.field_39 / this.field_26),
                     4.0F,
                     this.field_46,
                     2.0F,
                     this.fn_6(1228.0F, this.field_19, 12.0F, var11) ? this.field_25 : -11511707
                  );
            }

            if (this.field_55 != null || this.field_66 != null) {
               this.field_61 = this.field_60;
            }

            if (!this.field_61.isEmpty()) {
               float var41 = Math.min(670.0F, GuiCanvas.fn_7(this.field_61, 16.0F) + 32.0F);
               float var12 = Math.clamp(this.field_37 + 14.0F, 280.0F, 1228.0F - var41);
               float var13 = Math.clamp(this.field_38 + 20.0F, 10.0F, 666.0F);
               this.field_53.panel(var12, var13, var41, 38.0F, 10.0F, -11975112, -15921647);
               this.field_53.text(GuiCanvas.fn_8(this.field_61, 16.0F, var41 - 18.0F), var12 + 13.0F, var13 + 19.0F, 16.0F, -920843);
            }
         } finally {
            this.field_53 = null;
         }

         var1.drawTexture(RenderPipelines.GUI_TEXTURED, Identifier.of("monayclient", "logo.png"), 40, 35, 0.0F, 0.0F, 53, 53, 512, 512, 512, 512);
         PlayerSkinDrawer.draw(
            var1, this.client.player != null ? this.client.player.getSkin() : DefaultSkinHelper.getSkinTextures(this.client.getGameProfile()), 38, 634, 48
         );

         try (GuiCanvas var39 = new GuiCanvas(var1)) {
            var39.round(74.0F, 670.0F, 16.0F, 16.0F, 8.0F, -15653859);
            var39.round(77.0F, 673.0F, 10.0F, 10.0F, 5.0F, -13249403);
         }

         var8.popMatrix();
         HudModuleIcons.fn_9(var1);
      }
   }

   private void fn_21() {
      this.field_53.panel(12.0F, 12.0F, 256.0F, 696.0F, 14.0F, -14012357, -15855597);
      this.field_53.clip(13.0F, 13.0F, 254.0F, 694.0F);
      this.field_53.glow(14.0F, 18.0F, 252.0F, 601.0F, -15855597, GuiCanvas.fn_6(this.field_25, -31196, 0.52F), 0.093F);
      this.field_53.round(36.0F, 31.0F, 61.0F, 61.0F, 13.0F, -16370888);
      this.field_53.image("word", 101.0F, 40.0F, 140.0F, 23.0F, -1577994);
      this.field_53.text("v" + GuiManager.field_1, 105.0F, 79.0F, 14.0F, -8221793);
      this.field_53.text("1.21.11", 158.0F, 79.0F, 13.0F, -8221793);
      this.field_53.flag(218.0F, 70.0F, 24.0F);
      this.field_53.fill(44.0F, 108.0F, 192.0F, 1.0F, 587202559);
      this.field_53.text(GuiManager.fn_3("MODULES", "MÔ-ĐUN"), 44.0F, 127.0F, 14.0F, -8221793);
      this.field_53.text(GuiManager.fn_3("GENERAL", "CHUNG"), 44.0F, 425.0F, 14.0F, -8221793);

      for (int var1 = 0; var1 < 11; var1++) {
         int var2 = var1;
         int var3 = var1 < 7 ? 142 + var1 * 38 : 440 + (var1 - 7) * 38;
         boolean var4 = var1 == this.field_24;
         boolean var5 = this.fn_6(28.0F, var3, 239.0F, 36.0F);
         if (var4 || var5) {
            this.field_53
               .panel(
                  28.0F,
                  var3,
                  224.0F,
                  36.0F,
                  10.0F,
                  var4 ? GuiCanvas.fn_6(-14012357, this.field_25, 0.18F) : -14342614,
                  var4 ? GuiCanvas.fn_6(-15395559, this.field_25, 0.107F) : -14868701
               );
            if (var4) {
               this.field_53.round(34.0F, var3 + 9, 2.0F, 18.0F, 1.0F, this.field_25);
            }
         }

         this.field_53.image(GuiManager.field_3[var1], 47.0F, var3 + 4, 28.0F, 28.0F, var4 ? this.field_25 : (var5 ? -920843 : -8221793));
         this.field_53
            .text(GuiManager.field_16 ? field_9[var1] : GuiManager.field_2[var1], 91.0F, var3 + 18, 18.0F, var4 ? this.field_25 : (var5 ? -920843 : -5722179));
         int var6 = var1 == 5 ? this.field_13.size() : 0;
         if (var1 < 7) {
            for (Module var8 : GuiManager.field_7.get(var1)) {
               if (var8.enabled()) {
                  var6++;
               }
            }
         }

         if (var6 > 0) {
            this.field_53.round(208.0F, var3 + 7, 28.0F, 22.0F, 11.0F, -14145750);
            this.field_53.center(var6 + "", 222.0F, var3 + 18, 13.0F, var4 ? this.field_25 : -5722179);
         }

         this.fn_8(28.0F, var3, 240.0F, 36.0F, () -> this.fn_13(var2));
      }

      this.field_53.fill(44.0F, 602.0F, 192.0F, 1.0F, 587202559);
      this.field_53.panel(28.0F, 624.0F, 224.0F, 68.0F, 15.0F, this.field_24 == 11 ? this.field_25 : -14012357, -15657959);
      this.field_53.round(36.0F, 632.0F, 52.0F, 52.0F, 10.0F, -14407891);
      this.field_53.text(GuiCanvas.fn_8(this.fn_19(), 18.0F, 136.0F), 104.0F, 647.0F, 18.0F, -920843);
      this.field_53.text("MonayZooStudio", 104.0F, 671.0F, 14.0F, -5722179);
      if (this.fn_6(28.0F, 624.0F, 224.0F, 68.0F)) {
         this.field_61 = GuiManager.fn_3("Favorite modules", "Mô-đun yêu thích");
      }

      this.fn_8(28.0F, 624.0F, 224.0F, 68.0F, () -> this.fn_13(11));
      this.field_53.resetClip();
   }

   private boolean fn_22() {
      return this.field_24 == 5 && this.field_54 == null;
   }

   private void fn_23() {
      String[] var1 = new String[]{
         GuiManager.fn_3("All", "Tất cả"),
         "NEW",
         GuiManager.fn_3("Warning", "Cảnh báo"),
         GuiManager.fn_3("Safe", "An toàn"),
         GuiManager.fn_3("Active", "Đang bật")
      };
      String var2 = fn_3(this.field_58);
      this.field_53.panel(280.0F, 75.0F, 948.0F, 54.0F, 12.0F, -14012357, -15460579);

      for (int var3 = 0; var3 < var1.length; var3++) {
         int var4 = var3;
         int var5 = 286 + var4 * 187;
         boolean var6 = this.fn_6(var5, 81.0F, 185.0F, 42.0F);
         int var7 = 0;

         for (Module var9 : this.field_13.keySet()) {
            if (ModuleWarningInfo.fn_3(var9, var4) && this.field_14.get(var9).contains(var2)) {
               var7++;
            }
         }

         if (this.field_20 == var3 || var6) {
            this.field_53.round(var5, 81.0F, 185.0F, 42.0F, 9.0F, this.field_20 == var3 ? GuiCanvas.fn_6(-15460579, this.field_25, 0.23F) : -14604236);
         }

         int var10 = var3 == 2 ? -31092 : (var3 == 3 ? -9576525 : (this.field_20 != var3 && var3 != 1 ? -5722179 : this.field_25));
         this.field_53.center(var1[var3] + "  ·  " + var7, var5 + 92, 102.0F, 16.0F, var10);
         if (var6 && GuiManager.field_20 && var3 == 3) {
            this.field_61 = GuiManager.fn_3("Local features. Check server rules.", "Tiện ích cục bộ. Hãy xem quy định máy chủ.");
         }

         this.fn_8(var5, 81.0F, 185.0F, 42.0F, () -> {
            this.field_20 = var4;
            this.field_39 = this.field_40 = 0.0F;
         });
      }
   }

   private boolean fn_24() {
      return this.field_24 == 2 && this.field_54 == null && this.field_58.isEmpty();
   }

   private boolean fn_25() {
      return this.fn_24() && field_18 == 1;
   }

   private boolean fn_26(Module var1) {
      return var1.name().endsWith("ESP") || var1 instanceof ESPRangeGroup || var1 instanceof SusChunkFinderModule var2 && !var2.chunkTool();
   }

   private boolean fn_27(Module var1) {
      return switch (field_18) {
         case 1 -> field_68.contains(var1.name());
         case 2 -> !field_68.contains(var1.name()) && !this.fn_26(var1);
         case 3 -> this.fn_26(var1);
         case 4 -> var1.enabled();
         default -> true;
      };
   }

   private void fn_28() {
      boolean var1 = !this.field_58.isBlank();
      String var2 = var1
         ? GuiManager.fn_3("Results", "Kết quả")
         : (
            this.field_24 == 11
               ? GuiManager.fn_3("Favorites", "Yêu thích")
               : (GuiManager.field_16 ? field_9[this.field_24] : GuiManager.field_2[this.field_24])
         );
      int var3 = this.field_13.size();
      int var4 = 0;

      for (Module var6 : this.field_13.keySet()) {
         if (var6.enabled()) {
            var4++;
         }
      }

      this.field_53.panel(280.0F, 12.0F, 948.0F, 56.0F, 14.0F, -14013133, -15460578);
      this.field_53.image(this.field_24 == 11 ? "star" : (var1 ? "search" : GuiManager.field_3[this.field_24]), 300.0F, 25.0F, 30.0F, 30.0F, this.field_25);
      float var8 = this.field_53.text(var2, 345.0F, 40.0F, 21.0F, -920843);
      this.field_53.fill(var8 + 17.0F, 31.0F, 1.0F, 18.0F, -12828340);
      this.field_53.text(var4 + " / " + var3 + GuiManager.fn_3(" active", " đang bật"), var8 + 34.0F, 41.0F, 16.0F, -5722179);
      if (this.field_29 < this.field_31) {
         this.field_53.center(GuiCanvas.fn_8(this.field_62, 16.0F, 233.0F), 783.0F, 40.0F, 16.0F, this.field_25);
      } else {
         this.field_53.panel(701.0F, 20.0F, 184.0F, 40.0F, 11.0F, -7969484, this.fn_6(701.0F, 20.0F, 184.0F, 40.0F) ? -11979494 : -13950440);
         this.field_53.star(724.0F, 40.0F, 10.0F, -11928);
         this.field_53.center("Long Vân  ·  PvP", 801.0F, 40.0F, 16.0F, -8303);
         this.fn_8(701.0F, 20.0F, 184.0F, 40.0F, () -> this.client.setScreen(this.field_10 instanceof LongVanScreen ? this.field_10 : new LongVanScreen(this)));
      }

      boolean var9 = this.field_67 == NONESEARCHEnum.SEARCH;
      this.field_53.panel(912.0F, 20.0F, 300.0F, 40.0F, 12.0F, var9 ? this.field_25 : -13354683, -16052974);
      this.field_53.image("search", 926.0F, 28.0F, 24.0F, 24.0F, -5722179);
      boolean var7 = this.field_58.isEmpty() && !var9;
      if (var9 && this.field_50) {
         this.field_53.round(958.0F, 28.0F, Math.min(178.0F, GuiCanvas.fn_7(this.field_58, 17.0F)), 24.0F, 3.0F, GuiCanvas.fn_5(this.field_25, 60));
      }

      this.field_53
         .text(
            var7 ? GuiManager.fn_3("Search modules", "Tìm mô-đun") : this.fn_20(this.field_58, var9, 177.0F, 17),
            962.0F,
            40.0F,
            17.0F,
            var7 ? -5722436 : -920843
         );
      this.field_53.panel(1146.0F, 27.0F, 54.0F, 26.0F, 8.0F, -14012357, -14999511);
      this.field_53.center(this.field_58.isEmpty() ? "Ctrl K" : "×", 1173.0F, 40.0F, this.field_58.isEmpty() ? 13.0F : 20.0F, -5722179);
      this.fn_8(912.0F, 20.0F, 300.0F, 40.0F, this::fn_33);
      if (!this.field_58.isEmpty()) {
         this.fn_8(1146.0F, 26.0F, 54.0F, 28.0F, () -> {
            this.field_58 = "";
            this.field_54 = null;
            this.fn_12(NONESEARCHEnum.NONE);
            this.field_39 = this.field_40 = 0.0F;
         });
      }

      if (this.fn_22()) {
         this.fn_23();
      } else if (this.fn_24()) {
         this.fn_32();
      } else if (this.fn_29()) {
         this.fn_31();
      }
   }

   private boolean fn_29() {
      return this.field_24 == 0 && this.field_54 == null && this.field_58.isEmpty();
   }

   static int fn_30(Module var0) {
      if (var0.name().contains("Anchor") || var0.name().equals("AirplaceOptimizer")) {
         return 2;
      }

      if (var0.name().equals("AutoDTap") || var0.name().contains("Crystal")) {
         return 3;
      }

      if (var0.name().contains("Cart")) {
         return 4;
      }

      return switch (var0.name()) {
         case "KnockbackDisplacement", "SilentAura", "AimOptimizer", "AutoMace", "BreachSwap", "ShieldWatch", "RangeFinder", "MaceSwap", "AimAssist", "AutoWTap", "AutoClicker", "AutoJumpReset", "AutoShieldDisabler", "AutoSword", "Backtrack", "Criticals", "HitFix", "HitFlick", "HitSelect", "HitWeb", "Hitboxes", "KeepSprint", "KillAura", "NoMissDelay", "Piercing", "SilentAim", "SwapHit", "TotemHit", "TriggerBot" -> 1;
         case "AutoTotem", "AutoDhand", "KeyGrapple", "KeyWindcharge", "PearlCatch", "PotAssist", "QuickShield", "ArmorAlert", "PotionRefill", "TotemGuard", "InventoryTotemV1", "HoverTotem", "AutoPot", "AutoHotbar", "AutoShield", "AutoElytra", "KeyLava", "KeyPearl", "AutoDrain", "AutoXP", "PredictDoubleHand", "AutoAggroPearl", "PearlFollow", "BowSpam", "AntiWeb" -> 5;
         default -> 6;
      };
   }

   private void fn_31() {
      String[] var1 = new String[]{
         GuiManager.fn_3("All", "Tất cả"),
         GuiManager.fn_3("Sword", "Kiếm"),
         "Anchor",
         "Crystal",
         GuiManager.fn_3("Cart", "Xe TNT"),
         GuiManager.fn_3("Gear", "Trang bị"),
         GuiManager.fn_3("Other", "Khác"),
         GuiManager.fn_3("Active", "Đang bật")
      };
      int[] var2 = new int[]{98, 98, 119, 120, 109, 124, 100, 131};
      float var3 = 288.0F;
      this.field_53.panel(280.0F, 76.0F, 948.0F, 53.0F, 12.0F, -14273472, -15984866);

      for (int var4 = 0; var4 < var1.length; var4++) {
         int var5 = var4;
         float var6 = var2[var4];
         boolean var7 = field_21 == var4;
         long var8 = GuiManager.field_7.get(0).stream().filter(var1x -> var5 == 0 || (var5 == 7 ? var1x.enabled() : fn_30(var1x) == var5)).count();
         if (var7 || this.fn_6(var3, 82.0F, var6, 41.0F)) {
            this.field_53
               .panel(
                  var3,
                  82.0F,
                  var6,
                  41.0F,
                  10.0F,
                  var7 ? GuiCanvas.fn_6(-15460579, this.field_25, 0.72F) : -14012357,
                  GuiCanvas.fn_6(-15720403, this.field_25, var7 ? 0.19F : 0.06F)
               );
         }

         this.field_53.text(var1[var4], var3 + 11.0F, 102.0F, 16.0F, var7 ? this.field_25 : -920843);
         this.field_53.right(Long.toString(var8), var3 + var6 - 10.0F, 102.0F, 14.0F, var7 ? this.field_25 : -5722179);
         this.fn_8(var3, 82.0F, var6, 41.0F, () -> {
            field_21 = var5;
            this.field_40 = this.field_39 = this.field_15[0] = 0.0F;
            this.field_47 = GuiManager.field_13 ? 1.0F : 0.0F;
         });
         var3 += var6 + 4.0F;
      }
   }

   private void fn_32() {
      String[] var1 = new String[]{GuiManager.fn_3("All", "Tất cả"), "Chunk", GuiManager.fn_3("Other", "Khác"), "ESP", GuiManager.fn_3("Active", "Đang bật")};
      int[] var2 = new int[]{96, 100, 115, 78, 133};
      float var3 = 280.0F;
      this.field_53.panel(280.0F, 76.0F, 948.0F, 53.0F, 13.0F, -14341837, -15657958);

      for (int var4 = 0; var4 < var1.length; var4++) {
         int var5 = var4;
         float var6 = var2[var4];
         boolean var7 = field_18 == var4;
         boolean var8 = this.fn_6(var3 + 6.0F, 81.0F, var6, 43.0F);
         if (var7 || var8) {
            this.field_53.round(var3 + 6.0F, 82.0F, var6, 41.0F, 10.0F, var7 ? this.field_25 : -14341322);
         }

         this.field_53.center(var1[var4], var3 + 6.0F + var6 / 2.0F, 102.0F, 17.0F, var7 ? -15133429 : (var8 ? -920843 : -5722179));
         this.fn_8(var3 + 6.0F, 81.0F, var6, 43.0F, () -> {
            field_18 = var5;
            this.field_40 = this.field_39 = this.field_15[2] = 0.0F;
            this.field_47 = GuiManager.field_13 ? 1.0F : 0.0F;
         });
         var3 += var6 + 4.0F;
      }

      int var9 = SusHudOverlay.fn_1();
      int var10 = SusHudOverlay.fn_2();
      String var11 = this.client.world == null
         ? GuiManager.fn_3("Outside world", "Chưa vào thế giới")
         : (var10 == 0 ? GuiManager.fn_3("Scan idle", "Chưa quét") : var9 + " / " + var10 + " chunk");
      int var12 = var10 == 0 ? -8221793 : -10426715;
      this.field_53.round(855.0F, 98.0F, 9.0F, 9.0F, 5.0F, var12);
      this.field_53.text(var11, 875.0F, 102.0F, 15.0F, -5722179);
      this.fn_37(1066.0F, 82.0F, 155.0F, 41.0F, GuiManager.fn_3("Rescan", "Quét lại"), false, () -> {
         if (this.client.world == null) {
            this.fn_9(GuiManager.fn_3("Enter a world first", "Vào thế giới trước"));
         } else if (GuiManager.field_7.get(2).stream().noneMatch(var0 -> var0 instanceof SusChunkFinderModule && var0.enabled())) {
            this.fn_9(GuiManager.fn_3("Enable a detector", "Hãy bật một bộ quét"));
         } else {
            SusHudOverlay.fn_5();
            this.fn_9(GuiManager.fn_3("Scan restarted", "Đang quét lại"));
         }
      });
   }

   private void fn_33() {
      if (this.field_54 != null) {
         this.field_54 = null;
      }

      if (this.field_24 >= 7) {
         this.field_24 = 0;
      }

      this.fn_12(NONESEARCHEnum.SEARCH);
      this.field_39 = this.field_40 = 0.0F;
   }

   private void fn_34(float var1, float var2, boolean var3, String var4) {
      float var5 = var3 ? 1.0F : 0.0F;
      float var6 = this.field_12.getOrDefault(var4, var5);
      float var7 = GuiManager.field_13 ? var6 + (var5 - var6) * (1.0F - (float)Math.exp(-this.field_45 * 23.0F)) : var5;
      if (Math.abs(var7 - var5) < 0.01F) {
         var7 = var5;
      }

      this.field_12.put(var4, var7);
      this.field_53.round(var1, var2, 44.0F, 21.0F, 11.0F, GuiCanvas.fn_6(-13354167, this.field_25, var7));
      this.field_53.round(var1 + 2.5F + 23.0F * var7, var2 + 2.5F, 16.0F, 16.0F, 8.0F, GuiCanvas.fn_6(-5195314, -15329769, var7));
   }

   private int fn_35() {
      String var1 = fn_3(this.field_58);
      List<Module> var2 = !var1.isEmpty()
         ? this.field_13.keySet().stream().filter(var2x -> this.field_14.get(var2x).contains(var1)).toList()
         : (
            this.field_24 == 11
               ? this.field_13.keySet().stream().filter(var0 -> GuiManager.field_8.contains(var0.name())).toList()
               : GuiManager.field_7.get(Math.min(this.field_24, 6))
         );
      if (this.fn_22()) {
         var2 = this.field_13
            .keySet()
            .stream()
            .filter(var2x -> this.field_14.get(var2x).contains(var1) && ModuleWarningInfo.fn_3(var2x, this.field_20))
            .sorted(Comparator.comparing(var1x -> this.field_13.get(var1x), String.CASE_INSENSITIVE_ORDER))
            .toList();
      } else if (this.fn_29() && field_21 > 0) {
         var2 = var2.stream().filter(var0 -> field_21 == 7 ? var0.enabled() : fn_30(var0) == field_21).toList();
      } else if (this.fn_25()) {
         var2 = this.field_13.keySet().stream().filter(this::fn_27).sorted(Comparator.comparingInt(var0 -> field_68.indexOf(var0.name()))).toList();
      } else if (this.fn_24()) {
         var2 = var2.stream().filter(this::fn_27).toList();
      }

      if (var2.isEmpty()) {
         boolean var26 = this.field_24 == 11 && var1.isEmpty();
         this.field_53.panel(280.0F, this.field_19, 948.0F, 708 - this.field_19, 17.0F, -14012357, -15460579);
         this.field_53.image(var26 ? "star" : "search", 731.0F, 320.0F, 46.0F, 46.0F, this.field_25);
         this.field_53
            .center(
               var26 ? GuiManager.fn_3("No favorites yet", "Chưa có mục yêu thích") : GuiManager.fn_3("No matches", "Không có kết quả"),
               754.0F,
               403.0F,
               23.0F,
               -920843
            );
         String var27 = var26
            ? GuiManager.fn_3("Open a module and tap the star.", "Mở một mô-đun và nhấn ngôi sao.")
            : (
               this.fn_24()
                  ? GuiManager.fn_3("Switch to All to enable a module.", "Chọn Tất cả để bật một mô-đun.")
                  : GuiManager.fn_3("Try a shorter name or press Esc.", "Thử tên ngắn hơn hoặc nhấn Esc.")
            );
         this.field_53.center(var27, 754.0F, 442.0F, 17.0F, -5722179);
         return 0;
      }

      int var3 = GuiManager.field_18 ? 62 : (this.fn_24() ? 82 : 80);
      int var4 = var3 - 8;

      for (int var5 = 0; var5 < var2.size(); var5++) {
         Module var6 = (Module)var2.get(var5);
         float var7 = 280 + var5 % 2 * 478;
         float var8 = this.field_44 + var5 / 2 * var3;
         if (!(var8 + var4 <= this.field_19) && !(var8 >= 708.0F)) {
            boolean var9 = this.fn_6(var7, var8, 470.0F, var4);
            boolean var10 = var6.enabled();
            boolean var11 = GuiManager.field_8.contains(var6.name());
            boolean var12 = ModuleWarningInfo.fn_1(var6);
            int var13 = var10 ? GuiCanvas.fn_6(-15460579, this.field_25, 0.067F) : -15394529;
            this.field_53
               .panel(
                  var7,
                  var8,
                  470.0F,
                  var4,
                  14.0F,
                  var9 ? GuiCanvas.fn_6(-14012357, this.field_25, 0.45F) : (var10 ? GuiCanvas.fn_6(-14012357, this.field_25, 0.34F) : -14078409),
                  var9 ? GuiCanvas.fn_6(var13, this.field_25, 0.04F) : var13
               );
            float var14 = var8 + var4 / 2.0F;
            this.fn_7(var7, var8, 470.0F, var4, () -> this.fn_17(var6), () -> this.fn_14(var6));
            if (var10) {
               this.field_53.round(var7 + 1.0F, var14 - 14.0F, 3.0F, 28.0F, 1.5F, this.field_25);
            }

            boolean var15 = this.field_57.contains(var6);
            boolean var16 = this.fn_6(var7 + 9.0F, var14 - 24.0F, 50.0F, 48.0F);
            int var17 = this.field_25;
            Setting var18 = this.field_22.get(var6);
            if (var18 != null) {
               var17 = (Integer)var18.get() | 0xFF000000;
            }

            if ((var17 >> 16 & 0xFF) + (var17 >> 8 & 0xFF) + (var17 & 0xFF) < 160) {
               var17 = GuiCanvas.fn_6(var17, -920843, 0.4F);
            }

            this.field_53.round(var7 + 14.0F, var14 - 21.0F, 42.0F, 42.0F, 12.0F, GuiCanvas.fn_6(var13, var17, var16 ? 0.26F : 0.115F));
            if (var6 instanceof SusChunkFinderModule var19 && !var16 && var14 - 15.0F >= this.field_19 && var14 + 15.0F <= 708.0F) {
               ScanHelper_18.fn_1(this.field_53, var7 + 35.0F, var14, 0.88F, false);
            } else if (!var15
               || var16
               || var14 - 15.0F < this.field_19
               || var14 + 15.0F > 708.0F
               || !GuiHelper_4.fn_9(this.field_53, var6.name(), var7 + 35.0F, var14, var17)) {
               this.field_53
                  .image(
                     var15 ? "theme" : (GuiManager.field_21 && var12 ? "warning" : GuiManager.field_3[this.field_23.getOrDefault(var6, 4)]),
                     var7 + 21.0F,
                     var14 - 14.0F,
                     28.0F,
                     28.0F,
                     var15 ? var17 : (GuiManager.field_21 && var12 ? -31092 : this.field_25)
                  );
            }

            if (var15) {
               this.fn_7(var7 + 9.0F, var14 - 24.0F, 50.0F, 48.0F, () -> this.fn_2(var6, null), () -> this.fn_14(var6));
               if (var16) {
                  this.field_61 = GuiManager.fn_3("Pick colors", "Chọn màu");
               }
            } else if (GuiManager.field_20 && var16) {
               this.field_61 = ModuleWarningInfo.fn_4(var6);
            }

            float var29 = var14 - (!GuiManager.field_18 && GuiManager.field_20 ? 12 : 0);
            float var20 = (var11 ? 220 : 242) - ModuleWarningInfo.fn_6(var6);
            float var21 = this.field_53
               .text(GuiCanvas.fn_8(this.field_13.get(var6), 18.0F, var20), var7 + 69.0F, var29, 18.0F, var10 ? this.field_25 : -920843);
            if (var11) {
               this.field_53.image("star", var21 + 5.0F, var29 - 8.0F, 16.0F, 16.0F, this.field_25);
            }

            ModuleWarningInfo.fn_7(this.field_53, var6, var21 + (var11 ? 24 : 6), var29);
            if (GuiManager.field_20 && this.fn_6(var7 + 64.0F, var29 - 11.0F, 248.0F, 22.0F)) {
               this.field_61 = this.field_13.get(var6) + " · " + ModuleWarningInfo.fn_4(var6);
            }

            String var22 = GuiHelper_3.fn_1(var6);
            if (var10 && this.client.world != null && var6 instanceof SusChunkFinderModule) {
               int var23 = ((SusChunkFinderModule)var6).results();
               var22 = var23 + GuiManager.fn_3(" marked chunks", " chunk được đánh dấu");
            }

            if (!GuiManager.field_18 && GuiManager.field_20) {
               this.field_53.text(GuiCanvas.fn_8(var22, 15.5F, 246.0F), var7 + 69.0F, var14 + 13.0F, 15.5F, var10 ? -3685191 : -5722179);
            }

            if (GuiManager.field_20 && this.fn_6(var7 + 63.0F, var14 + 3.0F, 248.0F, 22.0F) && GuiCanvas.fn_7(var22, 15.5F) > 246.0F) {
               this.field_61 = var22;
            }

            String var30 = this.fn_11(var6);
            boolean var24 = this.fn_6(var7 + 316.0F, var14 - 23.0F, 42.0F, 46.0F);
            this.field_53.round(var7 + 320.0F, var14 - 15.0F, 34.0F, 30.0F, 7.0F, var24 ? -13025462 : -15921130);
            if (var30.isBlank()) {
               this.field_53.image("bind", var7 + 328.0F, var14 - 9.0F, 18.0F, 18.0F, var24 ? -920843 : -5722179);
            } else {
               this.field_53.center(var6 == this.field_55 ? "…" : GuiCanvas.fn_8(var30, 14.0F, 30.0F), var7 + 337.0F, var14, 14.0F, this.field_25);
            }

            this.fn_7(var7 + 316.0F, var14 - 23.0F, 42.0F, 46.0F, () -> this.fn_16(var6), () -> this.fn_14(var6));
            if (var24) {
               this.field_61 = var30.isBlank() ? GuiManager.fn_3("Set keybind", "Gán phím tắt") : var30;
            }

            boolean var25 = this.fn_6(var7 + 359.0F, var14 - 24.0F, 43.0F, 48.0F);
            this.field_53.image("settings", var7 + 367.0F, var14 - 13.0F, 26.0F, 26.0F, var25 ? this.field_25 : -5722179);
            this.fn_7(var7 + 359.0F, var14 - 24.0F, 43.0F, 48.0F, () -> this.fn_14(var6), () -> this.fn_14(var6));
            if (var25) {
               this.field_61 = GuiManager.fn_3("Open settings", "Mở cài đặt");
            }

            this.fn_34(var7 + 410.0F, var14 - 10.0F, var10, var6.name());
         }
      }

      int var28 = (var2.size() + 1) / 2 * var3 - 8;
      if (this.fn_25()) {
         var28 += 12 + this.fn_36(this.field_44 + var28 + 12.0F);
      }

      return var28;
   }

   private int fn_36(float var1) {
      List<PosDescriptionScoreRecord> var2 = SusHudOverlay.fn_18();
      int var3 = var2.size();
      boolean var4 = GuiManager.field_7.get(2).stream().anyMatch(var0 -> field_68.contains(var0.name()) && var0.enabled());
      int var5 = var3 == 0 ? 150 : 57 + var3 * 61;
      this.field_53.panel(280.0F, var1, 948.0F, var5, 15.0F, -14012357, -15723493);
      this.field_53.text(GuiManager.fn_3("Chunk signals", "Tín hiệu theo chunk"), 302.0F, var1 + 26.0F, 19.0F, -920843);
      this.field_53
         .right(var4 ? var3 + GuiManager.fn_3(" locations", " vị trí") : GuiManager.fn_3("Off", "Đang tắt"), 1206.0F, var1 + 26.0F, 16.0F, this.field_25);
      if (var3 == 0) {
         this.field_53
            .text(
               !var4
                  ? GuiManager.fn_3("Enable a Finder to check nearby chunks.", "Bật một trong ba Finder để kiểm tra các chunk xung quanh.")
                  : (
                     this.client.world == null
                        ? GuiManager.fn_3("Enter a world to start scanning.", "Vào thế giới để bắt đầu quét.")
                        : (
                           SusHudOverlay.fn_1() < SusHudOverlay.fn_2()
                              ? GuiManager.fn_3("Scanning loaded chunks…", "Đang quét các chunk đã tải…")
                              : GuiManager.fn_3("No cluster matches the current filters.", "Chưa thấy cụm khối phù hợp với bộ lọc.")
                        )
                  ),
               302.0F,
               var1 + 75.0F,
               17.0F,
               -920843
            );
         this.field_53
            .text(
               GuiManager.fn_3(
                  "Only loaded chunks are shown. A change does not prove another player is present.",
                  "Chỉ quét chunk đã tải. Thay đổi khối chưa đủ để xác nhận có người chơi."
               ),
               302.0F,
               var1 + 110.0F,
               15.0F,
               -5722179
            );
      } else {
         int var6 = 0;

         for (PosDescriptionScoreRecord var8 : var2) {
            float var9 = var1 + 49.0F + var6 * 61;
            if (var9 + 56.0F >= this.field_19 && var9 < 708.0F) {
               boolean var10 = this.fn_6(292.0F, var9, 924.0F, 55.0F);
               this.field_53.round(292.0F, var9, 924.0F, 55.0F, 9.0F, var10 ? -14143686 : -15065563);
               int var11 = var8.score() >= 18 ? -30529 : -11413;
               this.field_53.round(306.0F, var9 + 13.0F, 54.0F, 29.0F, 7.0F, GuiCanvas.fn_6(-15460579, var11, 0.12F));
               this.field_53.center("#" + (var6 + 1), 333.0F, var9 + 27.0F, 15.0F, var11);
               this.field_53.text(var8.xyz(), 378.0F, var9 + 27.0F, 17.0F, -920843);
               this.field_53.text(GuiCanvas.fn_8(var8.description(), 16.0F, 358.0F), 652.0F, var9 + 27.0F, 16.0F, -5722179);
               this.fn_37(1018.0F, var9 + 9.0F, 99.0F, 37.0F, GuiManager.fn_3("Copy", "Sao chép"), false, () -> {
                  BlockPos var2x = var8.pos();
                  this.client.keyboard.setClipboard(var2x.getX() + " " + var2x.getY() + " " + var2x.getZ());
                  this.fn_9(GuiManager.fn_3("Copied coordinates", "Đã sao chép tọa độ"));
               });
               if (this.client.player != null) {
                  this.field_53
                     .right(Math.round(Math.sqrt(var8.pos().getSquaredDistance(this.client.player.getEntityPos()))) + " m", 1193.0F, var9 + 27.0F, 17.0F, var11);
               }
            }

            var6++;
         }
      }

      return var5;
   }

   private void fn_37(float var1, float var2, float var3, float var4, String var5, boolean var6, Runnable var7) {
      boolean var8 = this.fn_6(var1, var2, var3, var4);
      this.field_53.panel(var1, var2, var3, var4, 10.0F, !var6 && !var8 ? -13223616 : this.field_25, var6 ? this.field_25 : (var8 ? -14079441 : -15065821));
      this.field_53
         .center(GuiCanvas.fn_8(var5, 16.0F, var3 - 12.0F), var1 + var3 / 2.0F, var2 + var4 / 2.0F, 16.0F, var6 ? -15264504 : (var8 ? this.field_25 : -920843));
      this.fn_8(var1, var2, var3, var4, var7);
   }

   private void fn_38(String var1, String var2) {
      this.field_53.panel(280.0F, this.field_44, 948.0F, 85.0F, 16.0F, -14012357, -15460579);
      this.field_53.text(var1, 305.0F, this.field_44 + 29.0F, 23.0F, -920843);
      this.field_53.text(GuiCanvas.fn_8(var2, 16.0F, 875.0F), 306.0F, this.field_44 + 58.0F, 16.0F, -5722179);
   }

   private void fn_39(int var1, String var2, boolean var3, Runnable var4) {
      float var5 = this.field_44 + 95.0F + var1 * 62;
      this.field_53.panel(280.0F, var5, 948.0F, 55.0F, 12.0F, -14012357, this.fn_6(280.0F, var5, 948.0F, 55.0F) ? -14671322 : -15460579);
      this.field_53.text(var2, 305.0F, var5 + 27.0F, 17.0F, -920843);
      this.fn_34(1160.0F, var5 + 17.0F, var3, "ui:" + var2);
      this.fn_8(280.0F, var5, 948.0F, 55.0F, var4);
   }

   private int fn_40() {
      this.fn_38(
         GuiManager.fn_3("Settings", "Cài đặt"),
         GuiManager.fn_3("Right-click or tap the gear to open module settings.", "Nhấn chuột phải hoặc chạm bánh răng để chỉnh mô-đun.")
      );
      this.fn_39(0, "Tiếng Việt", GuiManager.field_16, () -> GuiManager.field_16 = !GuiManager.field_16);
      this.fn_39(1, GuiManager.fn_3("Menu animations", "Hiệu ứng menu"), GuiManager.field_13, () -> GuiManager.field_13 = !GuiManager.field_13);
      this.fn_39(2, GuiManager.fn_3("Click sound", "Âm thanh khi nhấn"), GuiManager.field_14, () -> GuiManager.field_14 = !GuiManager.field_14);
      this.fn_39(3, GuiManager.fn_3("Dim the world", "Làm tối nền"), GuiManager.field_15, () -> GuiManager.field_15 = !GuiManager.field_15);
      this.fn_39(4, GuiManager.fn_3("Compact cards", "Thẻ thu gọn"), GuiManager.field_18, () -> GuiManager.field_18 = !GuiManager.field_18);
      this.fn_39(5, GuiManager.fn_3("Monay title screen", "Màn hình chính Monay"), GuiManager.field_17, () -> GuiManager.field_17 = !GuiManager.field_17);
      float var1 = this.field_44 + 467.0F;
      this.field_53.panel(280.0F, var1, 948.0F, 63.0F, 13.0F, -14012357, -15460579);
      this.field_53.text(GuiManager.fn_3("Menu scale", "Kích thước menu"), 305.0F, var1 + 31.0F, 17.0F, -920843);

      for (int var2 = 0; var2 < GuiManager.field_6.length; var2++) {
         int var3 = var2;
         this.fn_37(733 + var2 * 96, var1 + 12.0F, 85.0F, 39.0F, GuiManager.field_6[var2] + "%", var2 == GuiManager.field_23, () -> GuiManager.field_23 = var3);
      }

      this.fn_37(280.0F, this.field_44 + 547.0F, 300.0F, 58.0F, GuiManager.fn_3("Test alert", "Thử thông báo"), true, () -> HudModuleIcons.fn_6(true));
      this.fn_37(592.0F, this.field_44 + 547.0F, 305.0F, 58.0F, GuiManager.fn_3("Disable all modules", "Tắt mọi mô-đun"), false, () -> {
         boolean var1x = false;

         for (Module var3x : this.field_13.keySet()) {
            if (var3x.enabled()) {
               var3x.setEnabled(false);
               var1x = true;
            }
         }

         if (var1x) {
            HudModuleIcons.fn_5();
         }

         this.fn_10();
      });
      this.fn_37(909.0F, this.field_44 + 547.0F, 319.0F, 58.0F, GuiManager.fn_3("Save changes", "Lưu thay đổi"), false, this::fn_10);
      this.fn_39(
         9, GuiManager.fn_3("Warning and safe badges", "Nhãn Cảnh báo và An toàn"), GuiManager.field_21, () -> GuiManager.field_21 = !GuiManager.field_21
      );
      this.fn_39(
         10,
         GuiManager.fn_3("Descriptions and safety notes", "Mô tả và ghi chú cảnh báo"),
         GuiManager.field_20,
         () -> GuiManager.field_20 = !GuiManager.field_20
      );
      this.fn_39(11, GuiManager.fn_3("Toggle notifications", "Thông báo khi bật và tắt"), GuiManager.field_19, () -> GuiManager.field_19 = !GuiManager.field_19);
      return 840;
   }

   private void fn_41() {
      try {
         this.field_69 = ConfigSync.fn_3(this.client.keyboard.getClipboard());
      } catch (Exception var2) {
         this.field_69 = null;
         this.fn_9(GuiManager.fn_3("Invalid Monay code", "Mã Monay không hợp lệ"));
      }
   }

   private void fn_42(boolean var1) {
      try {
         this.field_69.install(var1);
         this.field_69 = null;
         this.field_16.clear();
         this.fn_10();
      } catch (RuntimeException var3) {
         this.fn_9(GuiManager.fn_3("Could not apply", "Không thể áp dụng"));
      }
   }

   private int fn_43() {
      this.fn_38(
         GuiManager.fn_3("Configs", "Cấu hình"),
         GuiManager.fn_3(
            "Snapshots store module states, keybinds and individual options. The active setup saves on exit.",
            "Lưu trạng thái, phím tắt và cài đặt của từng mô-đun. Tự lưu khi đóng menu."
         )
      );

      for (int var1 = 1; var1 <= 4; var1++) {
         int var2 = var1;
         float var3 = this.field_44 + 97.0F + (var1 - 1) * 111;
         Path var4 = GuiManager.fn_11(var1);
         boolean var5 = Files.isRegularFile(var4);
         String var6 = GuiManager.fn_3("Empty slot", "Chưa lưu");
         if (var5) {
            try {
               var6 = DateTimeFormatter.ofPattern("dd/MM/yyyy  HH:mm").format(Files.getLastModifiedTime(var4).toInstant().atZone(ZoneId.systemDefault()));
            } catch (IOException var8) {
            }
         }

         this.field_53.panel(280.0F, var3, 948.0F, 100.0F, 16.0F, -14012357, -15460579);
         this.field_53.image("configs", 310.0F, var3 + 31.0F, 38.0F, 38.0F, var5 ? this.field_25 : -8221793);
         this.field_53.text(GuiManager.fn_3("Profile ", "Hồ sơ ") + "0" + var1, 374.0F, var3 + 36.0F, 19.0F, -920843);
         this.field_53.text(var6, 374.0F, var3 + 66.0F, 16.0F, -5722179);
         boolean var7 = this.field_27 == var1 && this.field_29 < this.field_33;
         this.fn_37(848.0F, var3 + 27.0F, 166.0F, 46.0F, var7 ? GuiManager.fn_3("Overwrite?", "Ghi đè?") : GuiManager.fn_3("Save", "Lưu"), var7, () -> {
            if (Files.isRegularFile(var4) && !var7) {
               this.field_27 = var2;
               this.field_33 = System.nanoTime() + 3000000000L;
            } else {
               try {
                  new ConfigManager(var4).save(MonayClient.MODULES);
                  this.fn_9(GuiManager.fn_3("Profile saved", "Đã lưu hồ sơ"));
                  this.field_27 = -1;
               } catch (Exception var5x) {
                  this.fn_9(GuiManager.fn_3("Save failed", "Lỗi khi lưu"));
               }
            }
         });
         this.fn_37(1026.0F, var3 + 27.0F, 174.0F, 46.0F, GuiManager.fn_3("Load", "Tải"), var5, () -> {
            if (!Files.isRegularFile(var4)) {
               this.fn_9(GuiManager.fn_3("Empty slot", "Chưa có hồ sơ"));
            } else {
               try {
                  new ConfigManager(var4).load(MonayClient.MODULES);
                  this.field_16.clear();
                  this.fn_10();
               } catch (Exception var3x) {
                  this.fn_9(GuiManager.fn_3("Invalid profile", "Hồ sơ lỗi"));
               }
            }
         });
      }

      float var9 = this.field_44 + 549.0F;
      if (this.field_69 != null) {
         this.field_53.panel(280.0F, var9, 948.0F, 72.0F, 11.0F, this.field_25, -15460579);
         this.field_53.text(GuiManager.fn_3("Enabled", "Sẽ bật") + "  ·  " + this.field_69.enabledCount(), 299.0F, var9 + 22.0F, 17.0F, -920843);
         this.field_53.text(GuiCanvas.fn_8(this.field_69.summary(), 14.0F, 337.0F), 299.0F, var9 + 49.0F, 14.0F, -5722179);
         this.fn_37(648.0F, var9 + 12.0F, 212.0F, 48.0F, GuiManager.fn_3("Settings only", "Chỉ lấy tùy chọn"), false, () -> this.fn_42(false));
         this.fn_37(868.0F, var9 + 12.0F, 213.0F, 48.0F, GuiManager.fn_3("Apply all", "Áp dụng tất cả"), true, () -> this.fn_42(true));
         this.fn_37(1089.0F, var9 + 12.0F, 124.0F, 48.0F, GuiManager.fn_3("Cancel", "Hủy"), false, () -> this.field_69 = null);
         return 621;
      } else {
         this.fn_37(
            280.0F,
            var9,
            221.0F,
            55.0F,
            GuiManager.fn_3("Share config", "Chia sẻ CF"),
            true,
            () -> {
               try {
                  String var1x = ConfigSync.fn_2().encode();
                  this.client.keyboard.setClipboard(var1x);
                  this.fn_9(
                     var1x.equals(this.client.keyboard.getClipboard())
                        ? GuiManager.fn_3("Code copied", "Đã sao chép mã CF")
                        : GuiManager.fn_3("Clipboard unavailable", "Không sao chép được")
                  );
               } catch (Exception var2x) {
                  this.fn_9(GuiManager.fn_3("Copy failed", "Không sao chép được"));
               }
            }
         );
         this.fn_37(511.0F, var9, 220.0F, 55.0F, GuiManager.fn_3("Paste config", "Dán CF"), false, this::fn_41);
         this.fn_37(741.0F, var9, 220.0F, 55.0F, GuiManager.fn_3("Undo paste", "Hoàn tác dán"), false, () -> {
            if (!ConfigSync.fn_6()) {
               this.fn_9(GuiManager.fn_3("Nothing pasted", "Chưa dán mã"));
            } else {
               ConfigSync.fn_7();
               this.field_16.clear();
               this.fn_10();
            }
         });
         this.fn_37(971.0F, var9, 257.0F, 55.0F, GuiManager.fn_3("Save current", "Lưu cấu hình"), false, this::fn_10);
         return 604;
      }
   }

   private int fn_44() {
      this.fn_38(
         GuiManager.fn_3("Theme", "Màu sắc"),
         GuiManager.fn_3("Choose ESP colors here, or select a menu theme below.", "Chọn màu ESP theo từng mục. Sáu bảng màu bên dưới dành cho menu.")
      );
      this.fn_37(980.0F, this.field_44 + 7.0F, 248.0F, 44.0F, GuiManager.fn_3("Menu style · Drop", "Kiểu menu · Thả xuống"), false, () -> {
         GuiManager.field_12 = true;
         GuiManager.fn_14();
         this.client.setScreen(new DropScreen(this.field_10));
      });
      this.fn_37(280.0F, this.field_44 + 96.0F, 308.0F, 50.0F, "Block ESP", false, () -> this.fn_2(GuiManager.fn_6(BlockESPModule.class), null));
      this.fn_37(600.0F, this.field_44 + 96.0F, 308.0F, 50.0F, "Storage ESP", false, () -> this.fn_2(GuiManager.fn_6(StorageESPModule.class), null));
      this.fn_37(920.0F, this.field_44 + 96.0F, 308.0F, 50.0F, "Player ESP", false, () -> this.fn_2(GuiManager.fn_6(PlayerESPModule.class), null));

      for (int var1 = 0; var1 < GuiManager.field_4.length; var1++) {
         int var2 = var1;
         int var3 = GuiManager.field_4[var1];
         float var4 = 280 + var1 % 2 * 478;
         float var5 = this.field_44 + 159.0F + var1 / 2 * 158;
         this.field_53
            .panel(var4, var5, 470.0F, 148.0F, 18.0F, GuiManager.field_22 != var1 && !this.fn_6(var4, var5, 470.0F, 148.0F) ? -14012357 : var3, -15460579);
         this.field_53.glow(var4 + 9.0F, var5 + 8.0F, 166.0F, 132.0F, -15460579, var3, 0.16F);
         this.field_53.image("logo", var4 + 52.0F, var5 + 40.0F, 76.0F, 76.0F, var3);
         this.field_53.text(GuiManager.field_5[var1], var4 + 166.0F, var5 + 65.0F, 22.0F, -920843);
         this.field_53.text(String.format(Locale.ROOT, "#%06X", var3 & 16777215), var4 + 166.0F, var5 + 98.0F, 17.0F, var3);
         this.field_53.round(var4 + 411.0F, var5 + 63.0F, 30.0F, 30.0F, 15.0F, GuiManager.field_22 == var1 ? var3 : -14012357);
         if (GuiManager.field_22 == var1) {
            this.field_53.round(var4 + 420.0F, var5 + 72.0F, 12.0F, 12.0F, 6.0F, -15724010);
         }

         this.fn_8(var4, var5, 470.0F, 148.0F, () -> GuiManager.field_22 = var2);
      }

      return 623;
   }

   private void fn_45() {
      String var1 = this.field_63.trim();
      if (!var1.matches("[A-Za-z0-9_]{1,16}")) {
         this.fn_9(GuiManager.fn_3("Invalid username", "Tên không hợp lệ"));
      } else {
         FriendsModule var2 = GuiManager.fn_6(FriendsModule.class);
         var2.addFriend(var1);
         var2.setEnabled(true);
         this.field_63 = "";
         this.fn_12(NONESEARCHEnum.NONE);
         this.fn_9(GuiManager.fn_3("Friend added", "Đã thêm bạn"));
      }
   }

   private int fn_46() {
      FriendsModule var1 = GuiManager.fn_6(FriendsModule.class);
      this.fn_38(
         GuiManager.fn_3("Socials", "Bạn bè"),
         GuiManager.fn_3("Your local friends list is shared with targeting and name tags.", "Bạn bè được đánh dấu ở bảng tên và loại khỏi mục tiêu tự động.")
      );
      float var2 = this.field_44 + 100.0F;
      this.field_53.panel(280.0F, var2, 658.0F, 53.0F, 12.0F, this.field_67 == NONESEARCHEnum.FRIEND ? this.field_25 : -14012357, -15460579);
      this.field_53
         .text(
            this.field_63.isEmpty() && this.field_67 != NONESEARCHEnum.FRIEND
               ? GuiManager.fn_3("Minecraft username", "Tên Minecraft")
               : this.fn_20(this.field_63, this.field_67 == NONESEARCHEnum.FRIEND, 610.0F, 17),
            302.0F,
            var2 + 26.0F,
            17.0F,
            -920843
         );
      this.fn_8(280.0F, var2, 658.0F, 53.0F, () -> this.fn_12(NONESEARCHEnum.FRIEND));
      this.fn_37(950.0F, var2, 278.0F, 53.0F, GuiManager.fn_3("Add friend", "Thêm bạn"), true, this::fn_45);
      int var3 = 0;

      for (String var7 : var1.friends.get().split("[,;\\s]+")) {
         if (!var7.isBlank()) {
            float var8 = var2 + 70.0F + 65 * var3++;
            this.field_53.panel(280.0F, var8, 948.0F, 57.0F, 12.0F, -14012357, -15460579);
            this.field_53.text(GuiCanvas.fn_8(var7, 18.0F, 640.0F), 304.0F, var8 + 28.0F, 18.0F, -920843);
            this.fn_37(1050.0F, var8 + 9.0F, 158.0F, 39.0F, GuiManager.fn_3("Remove", "Xóa"), false, () -> var1.removeFriend(var7));
         }
      }

      if (var3 == 0) {
         this.field_53.center(GuiManager.fn_3("No friends saved yet", "Chưa thêm bạn bè"), 754.0F, var2 + 220.0F, 19.0F, -920843);
      }

      return 171 + 65 * var3;
   }

   private static String fn_47(Setting<?> var0) {
      return var0.get() instanceof Double var1
         ? BigDecimal.valueOf(var1).setScale(4, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString()
         : var0.encode();
   }

   private void fn_48(Setting<?> var1) {
      this.fn_12(NONESEARCHEnum.FIELD);
      this.field_64 = var1;
      this.field_59 = fn_47(var1);
      this.field_50 = true;
   }

   private void fn_49() {
      try {
         if (this.field_64 != null) {
            this.field_64.decode(this.field_59);
         }

         this.fn_12(NONESEARCHEnum.NONE);
      } catch (RuntimeException var2) {
         this.fn_9(GuiManager.fn_3("Invalid value", "Giá trị không hợp lệ"));
      }
   }

   private static double fn_50(Setting<?> var0) {
      return var0.minimum(Double.NaN);
   }

   private static double fn_51(Setting<?> var0) {
      return var0.maximum(Double.NaN);
   }

   private void fn_52(double var1) {
      if (this.field_65 != null) {
         double var3 = fn_50(this.field_65) + (fn_51(this.field_65) - fn_50(this.field_65)) * Math.clamp((var1 - 640.0) / 292.0, 0.0, 1.0);
         this.field_65.decode(this.field_65.get() instanceof Integer ? Math.round(var3) + "" : var3 + "");
      }
   }

   private void fn_53(Setting<?> var1, int var2) {
      if (var1.get() instanceof Enum var3) {
         Enum[] var5 = (Enum[])var3.getDeclaringClass().getEnumConstants();
         var1.decode(var5[Math.floorMod(var3.ordinal() + var2, var5.length)].name());
      }
   }

   private int fn_54() {
      Module var1 = this.field_54;
      this.field_53.panel(280.0F, this.field_44, 948.0F, 85.0F, 16.0F, -14012357, -15460579);
      this.fn_37(299.0F, this.field_44 + 19.0F, 82.0F, 46.0F, GuiManager.fn_3("Back", "Quay lại"), false, this::fn_15);
      float var2 = this.field_53.text(this.field_13.get(var1), 405.0F, this.field_44 + 29.0F, 21.0F, -920843);
      ModuleWarningInfo.fn_7(this.field_53, var1, var2 + 10.0F, this.field_44 + 29.0F);
      if (GuiManager.field_20) {
         this.field_53
            .text(
               GuiCanvas.fn_8(
                  GuiHelper_3.fn_1(var1),
                  15.0F,
                  !this.field_57.contains(var1) && !(var1 instanceof AutoBuildModule) && var1 != ModelPresetGroup.field_1 && var1 != KnifeModule.field_1
                     ? 650.0F
                     : 456.0F
               ),
               405.0F,
               this.field_44 + 58.0F,
               15.0F,
               -5722179
            );
      }

      if (var1 instanceof AutoBuildModule && !(this.field_10 instanceof CategoryScreen)) {
         this.fn_37(
            894.0F,
            this.field_44 + 19.0F,
            174.0F,
            46.0F,
            GuiManager.fn_3("Build panel", "Bảng xây dựng"),
            true,
            () -> this.client.setScreen(new CategoryScreen(this, false))
         );
      }

      if (var1 == KnifeModule.field_1) {
         this.fn_37(894.0F, this.field_44 + 19.0F, 174.0F, 46.0F, "Knife Studio", true, () -> this.client.setScreen(new KnifeStudioScreen(this)));
      }

      if (var1 == ModelPresetGroup.field_1) {
         this.fn_37(
            894.0F,
            this.field_44 + 19.0F,
            174.0F,
            46.0F,
            GuiManager.fn_3("3D skins", "Tủ đồ 3D"),
            true,
            () -> this.client.setScreen(new Wardrobe3DScreen(this))
         );
      }

      if (this.field_57.contains(var1)) {
         this.fn_37(924.0F, this.field_44 + 19.0F, 144.0F, 46.0F, GuiManager.fn_3("Colors", "Bảng màu"), true, () -> this.fn_2(var1, null));
      }

      this.field_53.image("star", 1093.0F, this.field_44 + 27.0F, 30.0F, 30.0F, GuiManager.field_8.contains(var1.name()) ? this.field_25 : -8221793);
      this.fn_8(1080.0F, this.field_44 + 12.0F, 60.0F, 60.0F, () -> this.fn_18(var1));
      this.fn_34(1160.0F, this.field_44 + 32.0F, var1.enabled(), var1.name());
      this.fn_8(1142.0F, this.field_44 + 10.0F, 80.0F, 64.0F, () -> this.fn_17(var1));
      float var3 = this.field_44 + 95.0F;
      int var4 = 0;
      List<Setting<?>> var5 = var1.settings();
      this.field_53.panel(280.0F, var3, 948.0F, 55.0F, 12.0F, -14012357, -15460579);
      this.field_53.text(GuiManager.fn_3("KeyBind", "Phím tắt"), 305.0F, var3 + 27.0F, 17.0F, -920843);
      this.fn_37(
         875.0F,
         var3 + 8.0F,
         231.0F,
         39.0F,
         this.fn_11(var1).isBlank() ? GuiManager.fn_3("Set key", "Gán phím") : this.fn_11(var1),
         var1 == this.field_55,
         () -> this.fn_16(var1)
      );
      this.fn_37(1115.0F, var3 + 8.0F, 90.0F, 39.0F, GuiManager.fn_3("Clear", "Xóa"), false, () -> {
         var1.setKeybind(-1);
         this.field_55 = null;
         this.field_16.remove(var1);
      });
      this.fn_39(1, GuiManager.fn_3("Toggle on release", "Bật khi thả phím"), var1.toggleOnRelease(), () -> var1.setToggleOnRelease(!var1.toggleOnRelease()));
      this.fn_39(2, GuiManager.fn_3("Chat feedback", "Báo trạng thái trong chat"), var1.chatFeedback(), () -> var1.setChatFeedback(!var1.chatFeedback()));
      var4 = 3;

      for (Setting var7 : var5) {
         if (!(var1 instanceof SusChunkFinderModule var8 && var7.name().equals("RenderY") && !var8.fixedHeight())
            && !(
               var1 instanceof SusChunkFinderModule var20
                  && !var20.dragonVisible()
                  && (var7.name().equals("DragonSize") || var7.name().equals("DragonSpeed") || var7.name().equals("DragonSparks"))
            )
            && !(var1 instanceof ModulesHelper_34 var21 && !var21.visible(var7))
            && !(var1 instanceof AutoBuildModule var22 && !var22.visible(var7))
            && !(
               var1 instanceof PlayerESPModule var23
                  && (
                     var7 == var23.lineWidth && var23.mode.get() != BoxRectEnum.Box
                        || var7 == var23.thickness && var23.mode.get() == BoxRectEnum.Box
                        || !var23.tracers.get() && (var7 == var23.tracerY || var7 == var23.customTracer)
                  )
            )) {
            float var24 = var3 + var4++ * 62;
            if (!(var24 + 55.0F < 76.0F) && !(var24 > 708.0F)) {
               boolean var9 = var7 == this.field_64 && this.field_67 == NONESEARCHEnum.FIELD;
               this.field_53
                  .panel(280.0F, var24, 948.0F, 55.0F, 12.0F, var9 ? this.field_25 : -14012357, this.fn_6(280.0F, var24, 948.0F, 55.0F) ? -15065822 : -15460579);
               if ((var7.name().equals("ActivateKey") || var7.name().equals("DoubleKey")) && var7.get() instanceof Number var25) {
                  this.field_53
                     .text(
                        var7.name().equals("DoubleKey")
                           ? GuiManager.fn_3("Double anchor key", "Phím neo kép")
                           : GuiManager.fn_3("Action key", "Phím thực hiện"),
                        305.0F,
                        var24 + 27.0F,
                        17.0F,
                        -920843
                     );
                  int var27 = var25.intValue();
                  String var28 = var7 == this.field_66
                     ? GuiManager.fn_3("Press a key", "Nhấn phím")
                     : (
                        var27 < 32
                           ? GuiManager.fn_3("Set key", "Gán phím")
                           : InputUtil.fromKeyCode(new KeyInput(var27, 0, 0)).getLocalizedText().getString().toUpperCase(Locale.ROOT)
                     );
                  this.fn_37(875.0F, var24 + 8.0F, 231.0F, 39.0F, GuiCanvas.fn_8(var28, 16.0F, 208.0F), var7 == this.field_66, () -> {
                     this.fn_12(NONESEARCHEnum.NONE);
                     this.field_66 = var7;
                     this.field_60 = GuiManager.fn_3("Esc cancels · Delete clears", "Esc hủy · Delete xóa");
                  });
                  this.fn_37(1115.0F, var24 + 8.0F, 90.0F, 39.0F, GuiManager.fn_3("Clear", "Xóa"), false, () -> var7.decode("-1"));
               } else {
                  this.field_53.text(GuiCanvas.fn_8(GuiHelper_5.fn_1(var1, var7.name()), 17.0F, 320.0F), 305.0F, var24 + 27.0F, 17.0F, -920843);
                  Object var10 = var7.get();
                  if (var7.isColor()) {
                     int var30 = (Integer)var10;
                     this.field_53
                        .panel(849.0F, var24 + 7.0F, 355.0F, 41.0F, 9.0F, this.fn_6(849.0F, var24 + 7.0F, 355.0F, 41.0F) ? this.field_25 : -14012357, -16052976);
                     this.field_53.round(860.0F, var24 + 13.0F, 45.0F, 29.0F, 6.0F, var30 | 0xFF000000);
                     this.field_53.text(var7.encode(), 921.0F, var24 + 27.0F, 16.0F, -920843);
                     this.field_53.right(GuiManager.fn_3("Choose color", "Chọn màu"), 1151.0F, var24 + 27.0F, 16.0F, this.field_25);
                     this.field_53.image("theme", 1164.0F, var24 + 14.0F, 26.0F, 26.0F, this.field_25);
                     this.fn_7(280.0F, var24, 948.0F, 55.0F, () -> this.fn_2(var1, var7), var7::reset);
                  } else if (WorkRadiusGroup.fn_7(var1, var7)) {
                     this.fn_37(640.0F, var24 + 6.0F, 55.0F, 43.0F, "<", false, () -> {
                        this.fn_12(NONESEARCHEnum.NONE);
                        this.fn_9(WorkRadiusGroup.fn_5(-1));
                     });
                     this.fn_37(1152.0F, var24 + 6.0F, 55.0F, 43.0F, ">", false, () -> {
                        this.fn_12(NONESEARCHEnum.NONE);
                        this.fn_9(WorkRadiusGroup.fn_5(1));
                     });
                     this.field_53.panel(705.0F, var24 + 6.0F, 437.0F, 43.0F, 10.0F, var9 ? this.field_25 : -14012357, -16052976);
                     String var29 = var9
                        ? this.fn_20(this.field_59, true, 396.0F, 16)
                        : (
                           var7.encode().isBlank()
                              ? GuiManager.fn_3("schematics/ · choose file", "schematics/ · chọn tệp")
                              : GuiCanvas.fn_8(var7.encode(), 16.0F, 403.0F)
                        );
                     this.field_53.text(var29, 718.0F, var24 + 27.0F, 16.0F, var9 ? -920843 : this.field_25);
                     this.fn_7(705.0F, var24 + 6.0F, 437.0F, 43.0F, () -> this.fn_48(var7), var7::reset);
                  } else if (var1 instanceof BlockESPModule var26 && var7 == var26.blocks) {
                     this.fn_37(633.0F, var24 + 7.0F, 265.0F, 41.0F, GuiManager.fn_3("Blocks and colors", "Khối và màu"), false, () -> this.fn_2(var1, var7));
                     this.field_53.panel(906.0F, var24 + 7.0F, 298.0F, 41.0F, 10.0F, var9 ? this.field_25 : -14012357, -16052976);
                     this.field_53
                        .text(
                           var9 ? this.fn_20(this.field_59, true, 270.0F, 15) : GuiManager.fn_3("Edit raw IDs", "Sửa mã khối"),
                           920.0F,
                           var24 + 27.0F,
                           15.0F,
                           var9 ? -920843 : -5722179
                        );
                     this.fn_7(906.0F, var24 + 7.0F, 298.0F, 41.0F, () -> this.fn_48(var7), var7::reset);
                  } else if (var10 instanceof Boolean var12) {
                     this.fn_34(1160.0F, var24 + 17.0F, var12, "s:" + var1.name() + var7.name());
                     this.fn_7(280.0F, var24, 948.0F, 55.0F, () -> var7.decode(!var12 + ""), var7::reset);
                  } else if (var10 instanceof Enum) {
                     this.field_53
                        .right(GuiCanvas.fn_8(GuiHelper_5.fn_2(var1, fn_47(var7)), 17.0F, 456.0F) + "  >", 1196.0F, var24 + 27.0F, 17.0F, this.field_25);
                     this.fn_7(280.0F, var24, 948.0F, 55.0F, () -> this.fn_53(var7, 1), () -> this.fn_53(var7, -1));
                  } else {
                     boolean var13 = var10 instanceof Number && Double.isFinite(fn_50(var7)) && fn_51(var7) > fn_50(var7);
                     float var14 = var13 ? 964.0F : 639.0F;
                     if (var13) {
                        double var15 = (((Number)var10).doubleValue() - fn_50(var7)) / (fn_51(var7) - fn_50(var7));
                        this.field_53.round(640.0F, var24 + 25.0F, 292.0F, 5.0F, 2.0F, -13486269);
                        this.field_53.round(640.0F, var24 + 25.0F, (float)(292.0 * var15), 5.0F, 2.0F, this.field_25);
                        this.field_53.round(632.0F + (float)(292.0 * var15), var24 + 19.0F, 16.0F, 16.0F, 8.0F, this.field_25);
                        this.fn_7(630.0F, var24 + 3.0F, 313.0F, 49.0F, () -> {
                           this.field_65 = var7;
                           this.fn_52(this.field_42);
                        }, var7::reset);
                     }

                     this.field_53
                        .round(
                           var14,
                           var24 + 8.0F,
                           1205.0F - var14,
                           39.0F,
                           10.0F,
                           var9 && this.field_50 ? GuiCanvas.fn_6(-15460579, this.field_25, 0.17F) : -16052976
                        );
                     String var31 = var9 ? this.field_59 : fn_47(var7);
                     this.field_53
                        .right(
                           var31.isEmpty() && !var9 ? GuiManager.fn_3("Tap to edit", "Chạm để sửa") : this.fn_20(var31, var9, 1172.0F - var14, 16),
                           1190.0F,
                           var24 + 27.0F,
                           16.0F,
                           var9 ? -920843 : this.field_25
                        );
                     this.fn_7(var14, var24 + 4.0F, 1213.0F - var14, 47.0F, () -> this.fn_48(var7), var7::reset);
                  }
               }
            }
         }
      }

      float var18 = var3 + var4 * 62;
      int var19 = var4 == 8 ? 41 : 55;
      this.fn_37(280.0F, var18, 460.0F, var19, GuiManager.fn_3("Reset module options", "Đặt lại tùy chọn"), false, () -> {
         for (Setting var3x : var1.settings()) {
            var3x.reset();
         }

         this.fn_12(NONESEARCHEnum.NONE);
      });
      this.fn_37(750.0F, var18, 478.0F, var19, GuiManager.fn_3("Save and return", "Lưu và quay lại"), true, () -> {
         this.fn_12(NONESEARCHEnum.NONE);
         this.fn_10();
         this.fn_15();
      });
      return (int)(var18 - this.field_44) + var19;
   }

   private String fn_55() {
      return switch (this.field_67) {
         case SEARCH -> this.field_58;
         case FIELD -> this.field_59;
         case FRIEND -> this.field_63;
         default -> "";
      };
   }

   private void fn_56(String var1) {
      String var2 = var1.substring(
         0, Math.min(var1.length(), this.field_67 == NONESEARCHEnum.SEARCH ? 50 : (this.field_67 == NONESEARCHEnum.FRIEND ? 16 : 2048))
      );
      switch (this.field_67) {
         case SEARCH:
            this.field_58 = var2;
            this.field_40 = this.field_39 = 0.0F;
            break;
         case FIELD:
            this.field_59 = var2;
            break;
         case FRIEND:
            this.field_63 = var2;
      }

      this.field_50 = false;
   }

   public boolean keyPressed(KeyInput var1) {
      int var2 = var1.key();
      int var3 = var1.scancode();
      int var4 = var1.modifiers();
      if (this.field_56 != null) {
         this.field_56.key(var2, var4);
         return true;
      }

      if (this.field_55 == null && this.field_66 == null) {
         if (var2 == 256) {
            if (this.field_69 != null) {
               this.field_69 = null;
            } else {
               this.fn_15();
            }

            return true;
         } else {
            if (this.field_24 == 8 && this.field_67 == NONESEARCHEnum.NONE && this.field_54 == null && var1.isPaste()) {
               this.fn_41();
               return true;
            }

            if ((var4 & 2) == 0 || var2 != 75 && var2 != 70) {
               if (this.field_67 == NONESEARCHEnum.NONE) {
                  if (GuiManager.field_10.matchesKey(new KeyInput(var2, var3, 0))) {
                     if (this.field_10 instanceof LongVanScreen) {
                        this.close();
                     } else {
                        this.client.setScreen(new LongVanScreen(this));
                     }

                     return true;
                  } else {
                     if (GuiManager.field_9.matchesKey(new KeyInput(var2, var3, 0))) {
                        this.close();
                        return true;
                     }

                     if (var2 != 267 && var2 != 266) {
                        return super.keyPressed(var1);
                     }

                     this.field_40 = Math.clamp(this.field_40 + (var2 == 267 ? 550 : -550), 0.0F, this.field_26);
                     return true;
                  }
               } else if (var2 != 257 && var2 != 335) {
                  if (var1.isSelectAll()) {
                     this.field_50 = true;
                     return true;
                  }

                  if (var1.isPaste()) {
                     this.fn_56((this.field_50 ? "" : this.fn_55()) + this.client.keyboard.getClipboard().replaceAll("[\\r\\n\\p{Cntrl}]", ""));
                     return true;
                  }

                  if (var1.isCopy()) {
                     this.client.keyboard.setClipboard(this.fn_55());
                     return true;
                  }

                  if (var2 != 259 && var2 != 261) {
                     return true;
                  }

                  String var6 = this.fn_55();
                  this.fn_56(!this.field_50 && !var6.isEmpty() ? var6.substring(0, var6.offsetByCodePoints(var6.length(), -1)) : "");
                  return true;
               } else {
                  if (this.field_67 == NONESEARCHEnum.FIELD) {
                     this.fn_49();
                  } else if (this.field_67 == NONESEARCHEnum.FRIEND) {
                     this.fn_45();
                  } else {
                     this.fn_12(NONESEARCHEnum.NONE);
                  }

                  return true;
               }
            } else {
               this.fn_33();
               return true;
            }
         }
      } else {
         if (var2 == 256) {
            this.fn_12(NONESEARCHEnum.NONE);
            return true;
         }

         if (var2 != -1
            && !GuiManager.field_9.matchesKey(new KeyInput(var2, var3, 0))
            && !GuiManager.field_10.matchesKey(new KeyInput(var2, var3, 0))
            && var2 != 344) {
            int var5 = var2 != 259 && var2 != 261 ? var2 : -1;
            if (this.field_66 != null) {
               if (var5 >= 0 && this.field_54 != null && this.field_54.keybind() == var5) {
                  this.fn_9(GuiManager.fn_3("Choose a different key from KeyBind", "Chọn phím khác với phím bật tắt"));
                  return true;
               }

               if (var5 >= 0
                  && this.field_54 != null
                  && this.field_54
                     .settings()
                     .stream()
                     .anyMatch(
                        var2x -> var2x != this.field_66
                           && (var2x.name().equals("DoubleKey") || var2x.name().equals("ActivateKey"))
                           && var2x.get() instanceof Number var3x
                           && var3x.intValue() == var5
                     )) {
                  this.fn_9(GuiManager.fn_3("Key already in use", "Phím đã được gán"));
                  return true;
               }

               this.field_66.decode(Integer.toString(var5));
            } else {
               if (var5 >= 0
                  && this.field_55
                     .settings()
                     .stream()
                     .anyMatch(
                        var1x -> (var1x.name().equals("ActivateKey") || var1x.name().equals("DoubleKey"))
                           && var1x.get() instanceof Number var2x
                           && var2x.intValue() == var5
                     )) {
                  this.fn_9(GuiManager.fn_3("Choose a different key from Action key", "Chọn phím khác với phím thực hiện"));
                  return true;
               }

               this.field_55.setKeybind(var5);
               this.field_16.remove(this.field_55);
            }

            this.fn_12(NONESEARCHEnum.NONE);
            return true;
         } else {
            this.fn_9(GuiManager.fn_3("Reserved key", "Phím dành cho menu"));
            return true;
         }
      }
   }

   public boolean charTyped(CharInput var1) {
      if (!Character.isBmpCodePoint(var1.codepoint())) {
         return false;
      } else {
         char var2 = (char)var1.codepoint();
         int var3 = var1.modifiers();
         if (this.field_56 != null) {
            this.field_56.typed(var2);
            return true;
         } else if (this.field_67 != NONESEARCHEnum.NONE && !Character.isISOControl(var2)) {
            this.fn_56((this.field_50 ? "" : this.fn_55()) + var2);
            return true;
         } else {
            return false;
         }
      }
   }

   public boolean mouseClicked(Click var1, boolean var2) {
      double var3 = var1.x();
      double var5 = var1.y();
      int var7 = var1.button();
      if (this.field_56 != null) {
         this.field_56.down((float)(var3 - this.field_34) / this.field_36, (float)(var5 - this.field_35) / this.field_36, var7);
         return true;
      }

      this.field_42 = (float)(var3 - this.field_34) / this.field_36;
      this.field_43 = (float)(var5 - this.field_35) / this.field_36;
      this.field_32 = System.nanoTime();
      this.field_49 = this.field_51 = false;
      this.field_52 = null;
      if (this.field_55 == null && this.field_66 == null) {
         if (this.field_67 == NONESEARCHEnum.FIELD) {
            this.fn_49();
            if (this.field_67 == NONESEARCHEnum.FIELD) {
               return true;
            }
         }

         this.fn_12(NONESEARCHEnum.NONE);
         if (var7 == 0 && this.field_26 > 0 && this.field_42 >= 1228.0F && this.field_42 < 1240.0F && this.field_43 > this.field_19 && this.field_43 < 708.0F) {
            this.field_51 = true;
            this.fn_57(this.field_43);
            return true;
         }

         for (int var8 = this.field_11.size() - 1; var8 >= 0; var8--) {
            XYWRecord_4 var9 = this.field_11.get(var8);
            if (var9.has(this.field_42, this.field_43)) {
               if (var7 == 1) {
                  if (var9.right() != null) {
                     GuiManager.fn_9();
                     var9.right().run();
                  }

                  return true;
               }

               if (var7 == 0) {
                  this.field_52 = var9;
                  if (this.field_54 != null && var9.x() == 630.0F) {
                     var9.left().run();
                     this.field_52 = null;
                  }

                  return true;
               }
            }
         }

         return true;
      } else {
         this.fn_12(NONESEARCHEnum.NONE);
         return true;
      }
   }

   private void fn_57(float var1) {
      this.field_40 = this.field_39 = fn_4((var1 - this.field_19 - 6.0F - this.field_46 * 0.5F) / (708 - this.field_19 - 12 - this.field_46)) * this.field_26;
   }

   public boolean mouseDragged(Click var1, double var2, double var4) {
      double var6 = var1.x();
      double var8 = var1.y();
      int var10 = var1.button();
      if (this.field_56 != null) {
         if (var10 == 0) {
            this.field_56.move((float)(var6 - this.field_34) / this.field_36, (float)(var8 - this.field_35) / this.field_36);
         }

         return true;
      } else {
         if (var10 != 0) {
            return false;
         }

         float var11 = (float)(var8 - this.field_35) / this.field_36;
         if (this.field_51) {
            this.fn_57(var11);
            return true;
         }

         if (this.field_65 != null) {
            this.fn_52((var6 - this.field_34) / this.field_36);
            return true;
         }

         if (this.field_42 > 275.0F && this.field_43 >= this.field_19 && this.field_26 > 0 && (this.field_49 || Math.abs(var11 - this.field_43) > 9.0F)) {
            this.field_49 = true;
            this.field_52 = null;
            this.field_40 = this.field_39 = Math.clamp(this.field_40 - (float)var4 / this.field_36, 0.0F, this.field_26);
         }

         return true;
      }
   }

   public boolean mouseReleased(Click var1) {
      double var2 = var1.x();
      double var4 = var1.y();
      int var6 = var1.button();
      if (this.field_56 != null) {
         if (var6 == 0) {
            this.field_56.up((float)(var2 - this.field_34) / this.field_36, (float)(var4 - this.field_35) / this.field_36);
         }

         return true;
      } else {
         if (var6 != 0) {
            return true;
         }

         XYWRecord_4 var7 = this.field_52;
         this.field_52 = null;
         this.field_65 = null;
         if (!this.field_51
            && !this.field_49
            && var7 != null
            && var7.has((float)(var2 - this.field_34) / this.field_36, (float)(var4 - this.field_35) / this.field_36)) {
            long var8 = HudModuleIcons.fn_2();
            boolean var10 = false;
            if (this.field_54 == null && var7.right() != null && System.nanoTime() - this.field_32 > 550000000L) {
               var7.right().run();
            } else {
               var7.left().run();
            }

            if (!var10 && var8 == HudModuleIcons.fn_2()) {
               GuiManager.fn_9();
            }
         }

         this.field_51 = this.field_49 = false;
         return true;
      }
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      if (this.field_56 != null) {
         this.field_56.wheel(var7);
         return true;
      }

      if ((var1 - this.field_34) / this.field_36 >= 272.0) {
         this.field_40 = Math.clamp(this.field_40 - (float)var7 * (GuiManager.field_18 ? 62 : (this.fn_24() ? 82 : 80)), 0.0F, this.field_26);
         this.field_52 = null;
      }

      return true;
   }

   public void close() {
      if (this.field_56 != null) {
         this.field_56 = null;
      } else {
         if (this.client != null) {
            if (this.field_10 instanceof MainMenuScreen && !GuiManager.field_17) {
               this.client.setScreen(new TitleScreen());
            } else {
               this.client.setScreen(this.field_10);
            }
         }
      }
   }

   public void removed() {
      GuiManager.fn_14();
      super.removed();
   }
}
