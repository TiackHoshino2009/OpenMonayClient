package dev.monayclient.gui;

import dev.monayclient.hud.HudModuleIcons;
import dev.monayclient.module.Module;
import dev.monayclient.modules.ModulesHelper_23;
import dev.monayclient.modules.WatermarkGroup;
import dev.monayclient.scan.ScanHelper_18;
import dev.monayclient.scan.SusChunkFinderModule;
import dev.monayclient.scan.SusHudOverlay;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2fStack;
import org.slf4j.LoggerFactory;

public final class LongVanScreen extends Screen {
   private static final int field_1 = 1152;
   private static final int field_2 = 642;
   private static final int field_3 = -788737;
   private static final int field_4 = -5983545;
   private static final int field_5 = -10888;
   private static final int field_6 = -10949422;
   private static final int field_7 = -14142648;
   private static final float field_8 = (float) (Math.PI * 2);
   private static final List<String> field_9 = List.of(
      "AutoTotem",
      "InventoryTotemV1",
      "AutoDhand",
      "AntiBot",
      "PreCheck",
      "DoubleAnchor",
      "CrystalAura",
      "ClickCrystal",
      "FakeJitter",
      "AimOptimizer",
      "BreachSwap",
      "AutoMace",
      "SilentAura",
      "KnockbackDisplacement",
      "AutoWeb",
      "PlateWeb",
      "FastCart",
      "CartProtection",
      "XbowCart",
      "KeyGrapple",
      "KeyWindcharge",
      "PearlCatch",
      "PotAssist",
      "DragonElytra",
      "CometTrail",
      "LandingNova",
      "KillEffect",
      "HitMarker",
      "HitSound",
      "KillSound",
      "KillStreak",
      "RangeFinder",
      "ShieldWatch",
      "DragonImpact",
      "StarOrbit",
      "PrismTrail",
      "VictoryWings",
      "MaceSwap",
      "QuickShield",
      "DuelMeter",
      "ArmorAlert",
      "InstantShield",
      "InstantCrossbow",
      "PearlWarning",
      "AntiTrap",
      "WeaponGuard"
   );
   private static final List<String> field_10 = List.of(
      "SusDeep",
      "SusLight",
      "BaseFinder",
      "BaseHunter",
      "ItemFinder",
      "SusPaths",
      "SusGarden",
      "CrystalFinder",
      "SusScore",
      "SusZone",
      "SusLayers",
      "SusGeode",
      "SusGrowth",
      "MZSusChunkFinder",
      "SusChunkFinder",
      "PlayersChunkFinder",
      "ChunkFinder",
      "SusFarm",
      "SusBloom",
      "SusV2",
      "SusV3",
      "SusEcho",
      "DeepScan",
      "PrimeChunkFinder",
      "ChunkFinderBetter",
      "TunnelBaseFinder",
      "SeedChunkFinder",
      "LightFinder",
      "LuckyFinder",
      "RtpBaseFinder",
      "MediaBaseFinder",
      "PlayerActivityV4",
      "SusSurface",
      "SusRooms",
      "CaveAnalyzer",
      "SmartTunnelGuide",
      "SuspiciousESP"
   );
   private static final List<String> field_11 = List.of("SusBloom", "SusV2", "SusV3", "SusEcho", "SuspiciousESP");
   private final List<XYWRecord_5> field_12 = new ArrayList<>();
   private final Screen field_13;
   private final Map<Module, Float> field_14 = new HashMap<>();
   private final List<Module> field_15;
   private final List<Module> field_16;
   private float field_17;
   private float field_18;
   private float field_19;
   private float field_20;
   private float field_21;
   private float field_22;
   private float field_23;
   private long field_24;
   private long field_25;
   private long field_26;
   private long field_27;
   private int field_28;
   private int field_29;
   private int field_30;
   private int field_31;
   private String field_32 = "";
   private XYWRecord_5 field_33;
   private double field_34;
   private double field_35;
   private GuiCanvas field_36;

   public LongVanScreen(Screen var1) {
      super(Text.literal("Monay • Long Vân"));
      this.field_13 = var1;
      ArrayList var2 = new ArrayList<>(GuiManager.field_7.get(0));

      for (Module var4 : GuiManager.field_7.get(3)) {
         if (field_9.contains(var4.name())) {
            var2.add(var4);
         }
      }

      this.field_15 = List.copyOf(var2);
      this.field_16 = GuiManager.field_7
         .get(2)
         .stream()
         .filter(var0 -> field_10.contains(var0.name()))
         .sorted(Comparator.comparingInt(var0 -> field_10.indexOf(var0.name())))
         .toList();
   }

   public int currentTab() {
      return this.field_28;
   }

   public int currentPage() {
      return this.field_30;
   }

   public boolean shouldPause() {
      return false;
   }

   public void renderBackground(DrawContext var1, int var2, int var3, float var4) {
   }

   protected void init() {
      this.field_25 = this.field_24 = System.nanoTime();
      this.field_33 = null;
      this.field_12.clear();
   }

   public void removed() {
      GuiManager.fn_14();
      super.removed();
   }

   public void close() {
      this.client.setScreen(this.field_13);
   }

   private void fn_1() {
      if (this.field_13 instanceof SusEspScreen) {
         this.close();
      } else {
         this.client.setScreen(new SusEspScreen(this.field_13));
      }
   }

   private void fn_2(Module var1) {
      SusEspScreen var2 = new SusEspScreen(this);
      var2.showSettings(var1);
      this.client.setScreen(var2);
   }

   private void fn_3(String var1) {
      this.field_32 = var1;
      this.field_27 = System.nanoTime() + 1800000000L;
   }

   private void fn_4(Module var1) {
      try {
         if (!HudModuleIcons.fn_4(var1)) {
            this.fn_3(GuiManager.fn_3("Join a world first", "Hãy vào thế giới trước"));
         } else {
            this.fn_3(GuiManager.fn_4(var1) + (var1.enabled() ? GuiManager.fn_3("  ·  On", "  ·  Đã bật") : GuiManager.fn_3("  ·  Off", "  ·  Đã tắt")));
         }
      } catch (RuntimeException var3) {
         this.fn_3(GuiManager.fn_3("Could not change module", "Không đổi được trạng thái"));
         LoggerFactory.getLogger("MonayClient").error("Long Van toggle {}", var1.name(), var3);
      }
   }

   private void fn_5(int var1) {
      this.field_28 = var1;
      this.field_30 = this.field_29 = 0;
      this.field_33 = null;
   }

   private void fn_6(int var1) {
      this.field_30 = Math.clamp(this.field_30 + var1, 0, Math.max(0, this.field_31 - 1));
      this.field_33 = null;
   }

   private boolean fn_7(float var1, float var2, float var3, float var4) {
      return this.field_20 >= var1 && this.field_21 >= var2 && this.field_20 < var1 + var3 && this.field_21 < var2 + var4;
   }

   private void fn_8(float var1, float var2, float var3, float var4, Runnable var5) {
      this.field_12.add(new XYWRecord_5(var1, var2, var3, var4, var5, null));
   }

   private void fn_9(float var1, float var2, float var3, float var4, String var5, int var6, Runnable var7) {
      boolean var8 = this.fn_7(var1, var2, var3, var4);
      this.field_36
         .panel(var1, var2, var3, var4, 11.0F, var8 ? var6 : GuiCanvas.fn_6(-14142648, var6, 0.2F), GuiCanvas.fn_6(-15919836, var6, var8 ? 0.15F : 0.054F));
      this.field_36.center(GuiCanvas.fn_8(var5, 16.0F, var3 - 10.0F), var1 + var3 / 2.0F, var2 + var4 / 2.0F, 16.0F, var6);
      this.fn_8(var1, var2, var3, var4, var7);
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      long var5 = System.nanoTime();
      this.field_23 = Math.min(0.1F, (float)(var5 - this.field_25) * 1.0E-9F);
      this.field_25 = var5;
      float var7 = GuiManager.field_13 ? 1.0F - (float)Math.pow(1.0F - Math.min(1.0F, (float)(var5 - this.field_24) / 1.85E8F), 3.0) : 1.0F;
      this.field_22 = GuiManager.field_13 ? (float)(var5 % 600000000000L * 1.0E-9) : 0.0F;
      this.field_17 = Math.min(this.width / 1152.0F, this.height / 642.0F) * (0.914F + 0.038F * var7);
      this.field_18 = (this.width - this.field_17 * 1152.0F) / 2.0F;
      this.field_19 = (this.height - this.field_17 * 642.0F) / 2.0F + (1.0F - var7) * 10.0F;
      this.field_20 = (var2 - this.field_18) / this.field_17;
      this.field_21 = (var3 - this.field_19) / this.field_17;
      this.field_12.clear();
      if (this.client.world == null) {
         WardrobePreviewRenderer.fn_1(var1, this.width, this.height, false);
      }

      var1.fill(0, 0, this.width, this.height, GuiManager.field_15 ? -1761409524 : 1376060937);
      Matrix3x2fStack var8 = var1.getMatrices();
      var8.pushMatrix();
      var8.translate(this.field_18, this.field_19);
      var8.scale(this.field_17, this.field_17);

      try {
         try (GuiCanvas var9 = new GuiCanvas(var1)) {
            this.field_36 = var9;
            this.field_36.round(-6.0F, -1.0F, 1164.0F, 655.0F, 28.0F, 1962934278);
            this.field_36.panel(0.0F, 0.0F, 1152.0F, 642.0F, 23.0F, -11253451, -16051939);
            this.field_36.panel(12.0F, 12.0F, 282.0F, 618.0F, 16.0F, -14141614, -16512742);
            this.field_36.glow(15.0F, 20.0F, 275.0F, 368.0F, -16512742, -15899542, 0.48F);
            this.field_36.flag(35.0F, 35.0F, 27.0F);
            this.field_36.text("MONAY", 75.0F, 44.0F, 18.0F, -788737);
            this.field_36.right(GuiManager.field_1, 265.0F, 44.0F, 15.0F, -5983545);
            this.field_36.fill(33.0F, 72.0F, 237.0F, 1.0F, -14142648);
            this.field_36.round(56.0F, 98.0F, 194.0F, 194.0F, 97.0F, -16711144);
            this.field_36.center("Long Vân", 153.0F, 329.0F, 35.0F, -10888);
            WardrobePreviewRenderer.fn_6(this.field_36, 153.0F, 364.0F, 103.0F);
            this.field_36.center("Việt Nam Vô Địch", 153.0F, 391.0F, 17.0F, -788737);
            this.fn_10();
            this.fn_11();
            this.fn_15();
            String var10 = var5 < this.field_27
               ? this.field_32
               : GuiManager.fn_3("Tap a card to toggle. Hold for settings.", "Chạm thẻ để bật tắt. Giữ để cài đặt.");
            this.field_36.text(GuiCanvas.fn_8(var10, 16.0F, 475.0F), 321.0F, 600.0F, 16.0F, var5 < this.field_27 ? -10949422 : -5983545);
            this.field_36.center(this.field_30 + 1 + " / " + this.field_31, 983.0F, 601.0F, 16.0F, -788737);
            this.fn_9(860.0F, 578.0F, 73.0F, 45.0F, "<", this.field_30 > 0 ? -10888 : -5983545, () -> this.fn_6(-1));
            this.fn_9(1036.0F, 578.0F, 78.0F, 45.0F, ">", this.field_30 + 1 < this.field_31 ? -10888 : -5983545, () -> this.fn_6(1));
         }

         var1.drawTexture(RenderPipelines.GUI_TEXTURED, Identifier.of("monayclient", "logo.png"), 82, 124, 0.0F, 0.0F, 142, 142, 512, 512, 512, 512);

         try (GuiCanvas var23 = new GuiCanvas(var1)) {
            this.field_36 = var23;

            for (int var24 = 0; var24 < 3; var24++) {
               float var11 = this.field_22 * 0.61F + (float) (Math.PI * 2) * var24 / 3.0F;
               WardrobePreviewRenderer.fn_3(this.field_36, 153.0F, 195.0F, 100.0F, var11, var11 + 1.63F, 1.8F, -641230761);
               WardrobePreviewRenderer.fn_3(this.field_36, 153.0F, 195.0F, 107.0F, -var11, -var11 + 1.3F, 1.4F, -2143233594);
               WardrobePreviewRenderer.fn_2(this.field_36, 153.0F + 100.0F * (float)Math.cos(var11), 195.0F + 100.0F * (float)Math.sin(var11), 5.0F, 224);
            }

            for (int var25 = 0; var25 < 28; var25++) {
               float var26 = (float) (Math.PI * 2) * var25 / 28.0F;
               this.field_36.diamond(153.0F + 111.0F * (float)Math.cos(var26), 195.0F + 111.0F * (float)Math.sin(var26), 1.4F, 1.4F, -8162991);
            }
         }
      } finally {
         this.field_36 = null;
         var8.popMatrix();
      }
   }

   private void fn_10() {
      this.field_36.panel(29.0F, 424.0F, 248.0F, 124.0F, 13.0F, -14142648, -15919576);
      int var1 = (int)this.field_15.stream().filter(Module::enabled).count();
      int var2 = (int)this.field_16.stream().filter(Module::enabled).count();
      this.field_36.text("PvP", 47.0F, 449.0F, 17.0F, -788737);
      this.field_36.right(var1 + " / " + this.field_15.size(), 258.0F, 449.0F, 17.0F, -10888);
      this.field_36.text("Sus", 47.0F, 483.0F, 17.0F, -788737);
      this.field_36.right(var2 + " / " + this.field_16.size(), 258.0F, 483.0F, 17.0F, -10949422);
      this.field_36.fill(46.0F, 500.0F, 214.0F, 1.0F, -14142648);
      if (this.field_28 == 1) {
         this.field_36.text(GuiManager.fn_3("Chunks", "Đã quét"), 47.0F, 522.0F, 16.0F, -5983545);
         this.field_36.right(SusHudOverlay.fn_1() + " / " + SusHudOverlay.fn_2(), 258.0F, 522.0F, 16.0F, -788737);
         this.fn_9(29.0F, 562.0F, 248.0F, 49.0F, GuiManager.fn_3("Rescan chunks", "Quét lại chunk"), -10949422, () -> {
            if (this.client.world != null && var2 != 0) {
               SusHudOverlay.fn_5();
               this.fn_3(GuiManager.fn_3("Scanning…", "Đang quét lại…"));
            } else {
               this.fn_3(GuiManager.fn_3("Enable a detector in game", "Bật một bộ dò trong game"));
            }
         });
      } else {
         this.field_36.text(GuiManager.fn_3("Motion", "Hoạt ảnh"), 47.0F, 522.0F, 16.0F, -5983545);
         this.fn_13(213.0F, 511.0F, GuiManager.field_13 ? 1.0F : 0.0F, -10949422);
         this.fn_8(29.0F, 502.0F, 248.0F, 46.0F, () -> GuiManager.field_13 = !GuiManager.field_13);
         this.fn_9(29.0F, 562.0F, 117.0F, 49.0F, GuiManager.fn_3("Build", "Xây dựng"), -26693, () -> this.client.setScreen(new CategoryScreen(this, false)));
         this.fn_9(152.0F, 562.0F, 125.0F, 49.0F, GuiManager.fn_3("All", "Đầy đủ"), -10888, this::fn_1);
      }
   }

   private void fn_11() {
      String[] var1 = new String[]{"PvP", "Sus", GuiManager.fn_3("Active", "Đang bật")};
      String[] var2 = new String[]{"combat", "donutsmp", "star"};

      for (int var3 = 0; var3 < 3; var3++) {
         int var4 = var3;
         float var5 = 317 + var3 * 177;
         boolean var6 = this.field_28 == var3;
         int var7 = var3 == 1 ? -10949422 : -10888;
         if (var6 || this.fn_7(var5, 26.0F, 164.0F, 57.0F)) {
            this.field_36.round(var5, 26.0F, 164.0F, 57.0F, 13.0F, GuiCanvas.fn_6(-15853271, var7, var6 ? 0.125F : 0.055F));
         }

         this.field_36.image(var2[var3], var5 + 17.0F, 39.0F, 31.0F, 31.0F, var6 ? var7 : -5983545);
         this.field_36.text(var1[var3], var5 + 61.0F, 54.0F, 20.0F, var6 ? var7 : -788737);
         if (var6) {
            this.field_36.round(var5 + 23.0F, 82.0F, 118.0F, 2.0F, 1.0F, var7);
         }

         this.fn_8(var5, 26.0F, 164.0F, 57.0F, () -> this.fn_5(var4));
      }

      this.fn_9(880.0F, 29.0F, 161.0F, 50.0F, GuiManager.fn_3("3D skins", "Tủ đồ 3D"), -10949422, () -> this.client.setScreen(new Wardrobe3DScreen(this)));
      this.fn_9(1060.0F, 29.0F, 55.0F, 50.0F, "×", -788737, this::close);
      this.field_36.fill(318.0F, 96.0F, 797.0F, 1.0F, -14142648);
      String[] var9 = this.field_28 == 0
         ? new String[]{
            GuiManager.fn_3("New", "Mới"),
            GuiManager.fn_3("Sword", "Kiếm"),
            "Anchor",
            "Crystal",
            GuiManager.fn_3("Cart", "Xe TNT"),
            GuiManager.fn_3("Gear", "Đồ"),
            GuiManager.fn_3("Other", "Khác"),
            GuiManager.fn_3("All", "Tất cả"),
            "DQRKIS"
         }
         : (
            this.field_28 == 1
               ? new String[]{GuiManager.fn_3("All", "Tất cả"), GuiManager.fn_3("New", "Mới"), GuiManager.fn_3("Active", "Đang bật"), "Monay 5"}
               : new String[]{GuiManager.fn_3("All", "Tất cả"), "PvP", "Sus"}
         );
      float var10 = var9.length <= 4 ? 142.0F : 797.0F / var9.length;

      for (int var11 = 0; var11 < var9.length; var11++) {
         int var12 = var11;
         float var13 = 318.0F + var11 * var10;
         boolean var8 = this.field_29 == var12;
         if (var8 || this.fn_7(var13, 109.0F, var10 - 5.0F, 43.0F)) {
            this.field_36.round(var13, 109.0F, var10 - 5.0F, 43.0F, 11.0F, var8 ? -14405049 : -15458510);
         }

         this.field_36.center(var9[var11], var13 + (var10 - 5.0F) / 2.0F, 130.0F, 16.0F, var8 ? (this.field_28 == 1 ? -10949422 : -10888) : -5983545);
         this.fn_8(var13, 109.0F, var10 - 5.0F, 43.0F, () -> {
            this.field_29 = var12;
            this.field_30 = 0;
         });
      }
   }

   private List<Module> fn_12() {
      if (this.field_28 == 0) {
         if (this.field_29 == 0) {
            return this.field_15
               .stream()
               .filter(var0 -> var0 instanceof WatermarkGroup || field_9.contains(var0.name()))
               .sorted(Comparator.comparingInt(var0 -> field_9.indexOf(var0.name())))
               .toList();
         } else if (this.field_29 == 8) {
            return ModulesHelper_23.fn_2();
         } else {
            return this.field_29 == 7 ? this.field_15 : this.field_15.stream().filter(var1x -> SusEspScreen.fn_30(var1x) == this.field_29).toList();
         }
      } else {
         if (this.field_28 == 1 && this.field_29 == 3) {
            return this.field_16
               .stream()
               .filter(var0 -> field_11.contains(var0.name()))
               .sorted(Comparator.comparingInt(var0 -> field_11.indexOf(var0.name())))
               .toList();
         }

         if (this.field_28 == 1) {
            return this.field_16
               .stream()
               .filter(var1x -> this.field_29 == 0 || (this.field_29 == 1 ? ModuleWarningInfo.fn_2(var1x) : var1x.enabled()))
               .toList();
         }

         ArrayList var1 = new ArrayList();
         if (this.field_29 != 2) {
            for (Module var3 : this.field_15) {
               if (var3.enabled()) {
                  var1.add(var3);
               }
            }
         }

         if (this.field_29 != 1) {
            for (Module var5 : this.field_16) {
               if (var5.enabled()) {
                  var1.add(var5);
               }
            }
         }

         return var1;
      }
   }

   private void fn_13(float var1, float var2, float var3, int var4) {
      this.field_36.round(var1, var2, 46.0F, 23.0F, 12.0F, GuiCanvas.fn_6(-12891808, var4, var3));
      this.field_36.round(var1 + 3.0F + var3 * 23.0F, var2 + 3.0F, 17.0F, 17.0F, 9.0F, GuiCanvas.fn_6(-1182721, -15853532, var3));
   }

   private void fn_14(Module var1, float var2, float var3, int var4) {
      this.field_36.round(var2 - 21.0F, var3 - 21.0F, 42.0F, 42.0F, 12.0F, GuiCanvas.fn_6(-15656149, var4, 0.105F));
      switch (var1.name()) {
         case "MaceSwap":
            this.field_36.stroke(var2 - 9.0F, var3 + 11.0F, var2 + 8.0F, var3 - 7.0F, 4.0F, var4);
            this.field_36.stroke(var2 - 1.0F, var3 - 12.0F, var2 + 12.0F, var3 + 1.0F, 10.0F, var4);
            this.field_36.stroke(var2 + 3.0F, var3 - 11.0F, var2 + 11.0F, var3 - 3.0F, 2.0F, -788737);
            break;
         case "DragonImpact":
            WardrobePreviewRenderer.fn_2(this.field_36, var2 - 1.0F, var3, 12.0F, 255);
            WardrobePreviewRenderer.fn_2(this.field_36, var2 + 10.0F, var3 - 10.0F, 4.0F, 240);
            break;
         case "StarOrbit":
            this.field_36.star(var2, var3, 11.0F, var4);
            WardrobePreviewRenderer.fn_3(this.field_36, var2, var3, 14.0F, this.field_22, this.field_22 + 4.7F, 1.65F, var4);
            break;
         case "DragonElytra":
            for (int var11 = -1; var11 <= 1; var11 += 2) {
               float var12 = GuiManager.field_13 ? 3.0F * (float)Math.sin(this.field_22 * 5.0F) : 0.0F;
               this.field_36.triangle(var2 + var11, var3 + 4.0F, var2 + var11 * 9, var3 - 9.0F - var12, var2 + var11 * 17, var3 - 4.0F - var12, var4);
               this.field_36.triangle(var2 + var11, var3 + 4.0F, var2 + var11 * 15, var3 - 3.0F - var12, var2 + var11 * 8, var3 + 10.0F, -10949422);
               this.field_36.stroke(var2 + var11, var3 + 4.0F, var2 + var11 * 9, var3 - 9.0F - var12, 1.4F, -10888);
            }
            break;
         case "CometTrail":
         case "LandingNova":
         case "KillEffect":
         case "HitMarker":
         case "KillStreak":
            this.field_36.star(var2, var3, 12.0F, var4);
            WardrobePreviewRenderer.fn_2(this.field_36, var2 + 9.0F, var3 - 9.0F, 5.0F, 211);
            break;
         case "PrismTrail":
            for (int var10 = -1; var10 < 2; var10++) {
               this.field_36.diamond(var2, var3 + var10 * 8, 13.0F, 6.0F, GuiCanvas.fn_5(var4, 170 - var10 * 80));
            }
            break;
         case "VictoryWings":
            for (int var9 = -1; var9 < 2; var9 += 2) {
               for (int var8 = 0; var8 < 3; var8++) {
                  this.field_36
                     .triangle(
                        var2 + var9 * 2,
                        var3 + 2.0F + var8 * 3,
                        var2 + var9 * (15 - 3 * var8),
                        var3 - 10.0F + 5 * var8,
                        var2 + var9 * (10 - 3 * var8),
                        var3 + 3.0F + 4 * var8,
                        var4
                     );
               }
            }
            break;
         case "QuickShield":
         case "ArmorAlert":
            this.field_36.stroke(var2 - 10.0F, var3 - 9.0F, var2 + 10.0F, var3 - 9.0F, 3.0F, var4);
            this.field_36.fill(var2 - 10.0F, var3 - 9.0F, 20.0F, 11.0F, var4);
            this.field_36.triangle(var2 - 10.0F, var3 + 2.0F, var2 + 10.0F, var3 + 2.0F, var2, var3 + 13.0F, var4);
            this.field_36.star(var2, var3 - 1.0F, 7.0F, -15129803);
            break;
         case "DuelMeter":
            for (int var7 = 0; var7 < 4; var7++) {
               this.field_36.round(var2 - 12.0F + var7 * 7, var3 + 4.0F - var7 * 5, 4.0F, 8 + var7 * 5, 2.0F, var4);
            }
            break;
         default:
            if (var1 instanceof SusChunkFinderModule) {
               ScanHelper_18.fn_1(this.field_36, var2, var3, 1.0F, false);
            } else {
               this.field_36.image("combat", var2 - 14.0F, var3 - 14.0F, 28.0F, 28.0F, var4);
            }
      }
   }

   private void fn_15() {
      List var1 = this.fn_12();
      this.field_31 = Math.max(1, (var1.size() + 7) / 8);
      this.field_30 = Math.min(this.field_31 - 1, this.field_30);
      if (var1.isEmpty()) {
         this.field_36.image("star", 692.0F, 289.0F, 44.0F, 44.0F, -10888);
         this.field_36.center(GuiManager.fn_3("No active modules here", "Chưa bật mô-đun trong nhóm này"), 714.0F, 361.0F, 21.0F, -788737);
         this.field_36.center(GuiManager.fn_3("Choose PvP or Sus to start.", "Chọn PvP hoặc Sus để bắt đầu."), 714.0F, 401.0F, 17.0F, -5983545);
      }

      for (int var2 = 0; var2 < 8 && this.field_30 * 8 + var2 < var1.size(); var2++) {
         Module var3 = (Module)var1.get(this.field_30 * 8 + var2);
         boolean var4 = var3.enabled();
         float var5 = 318 + var2 % 2 * 404;
         float var6 = 168 + var2 / 2 * 101;
         int var7 = var3 instanceof SusChunkFinderModule ? -10949422 : -10888;

         int var8 = switch (var3.name()) {
            case "DragonElytra", "CometTrail", "ItemFinder" -> -10949422;
            case "KillEffect", "DragonImpact" -> -21778;
            case "StarOrbit" -> -10888;
            case "PrismTrail" -> -5202177;
            case "QuickShield", "MaceSwap" -> -8205569;
            case "DuelMeter" -> -10949422;
            case "ArmorAlert" -> -28009;
            default -> var7;
         };
         boolean var13 = this.fn_7(var5, var6, 392.0F, 90.0F);
         boolean var14 = this.fn_7(var5 + 265.0F, var6 + 5.0F, 54.0F, 51.0F);
         this.field_36
            .panel(
               var5,
               var6,
               392.0F,
               90.0F,
               15.0F,
               GuiCanvas.fn_6(-14142648, var7, var4 ? 0.54F : (var13 ? 0.28F : 0.0F)),
               GuiCanvas.fn_6(-15590098, var7, var4 ? 0.074F : (var13 ? 0.039F : 0.0F))
            );
         this.fn_14(var3, var5 + 35.0F, var6 + 32.0F, var8);
         this.field_36.text(GuiCanvas.fn_8(GuiManager.fn_4(var3), 19.0F, 198.0F), var5 + 67.0F, var6 + 31.0F, 19.0F, var4 ? var7 : -788737);
         String var11 = GuiHelper_3.fn_1(var3);
         if (var3 instanceof SusChunkFinderModule var12 && var4 && this.client.world != null) {
            var11 = var12.results() + GuiManager.fn_3(" results  ·  ", " kết quả  ·  ") + var11;
         }

         this.field_36.text(GuiCanvas.fn_8(var11, 15.5F, 354.0F), var5 + 18.0F, var6 + 67.0F, 15.5F, -5983545);
         this.field_36.image("settings", var5 + 278.0F, var6 + 17.0F, 27.0F, 27.0F, var14 ? var7 : -5983545);
         float var15 = this.field_14.getOrDefault(var3, var4 ? 1.0F : 0.0F);
         var15 += ((var4 ? 1.0F : 0.0F) - var15) * (GuiManager.field_13 ? 1.0F - (float)Math.exp(-this.field_23 * 21.0F) : 1.0F);
         this.field_14.put(var3, var15);
         this.fn_13(var5 + 325.0F, var6 + 20.0F, var15, var7);
         this.field_12.add(new XYWRecord_5(var5, var6, 392.0F, 90.0F, () -> this.fn_4(var3), () -> this.fn_2(var3)));
         this.fn_8(var5 + 265.0F, var6 + 5.0F, 54.0F, 51.0F, () -> this.fn_2(var3));
      }
   }

   public boolean mouseClicked(Click var1, boolean var2) {
      double var3 = var1.x();
      double var5 = var1.y();
      int var7 = var1.button();
      this.field_33 = null;
      this.field_34 = (var3 - this.field_18) / this.field_17;
      this.field_35 = (var5 - this.field_19) / this.field_17;
      this.field_26 = System.nanoTime();

      for (int var8 = this.field_12.size() - 1; var8 >= 0; var8--) {
         XYWRecord_5 var9 = this.field_12.get(var8);
         if (var9.has(this.field_34, this.field_35)) {
            if (var7 == 1 && var9.hold() != null) {
               GuiManager.fn_9();
               var9.hold().run();
               return true;
            }

            if (var7 == 0) {
               this.field_33 = var9;
            }

            return true;
         }
      }

      return true;
   }

   public boolean mouseReleased(Click var1) {
      double var2 = var1.x();
      double var4 = var1.y();
      int var6 = var1.button();
      XYWRecord_5 var7 = this.field_33;
      this.field_33 = null;
      if (var6 == 0 && var7 != null) {
         double var8 = (var2 - this.field_18) / this.field_17;
         double var10 = (var4 - this.field_19) / this.field_17;
         if (Math.abs(var8 - this.field_34) > 64.0 && Math.abs(var8 - this.field_34) > Math.abs(var10 - this.field_35)) {
            this.fn_6(var8 < this.field_34 ? 1 : -1);
            return true;
         }

         if (!var7.has(var8, var10)) {
            return true;
         }

         long var12 = HudModuleIcons.fn_2();
         if (var7.hold() != null && System.nanoTime() - this.field_26 > 490000000L) {
            var7.hold().run();
         } else {
            var7.tap().run();
         }

         if (var12 == HudModuleIcons.fn_2()) {
            GuiManager.fn_9();
         }

         return true;
      } else {
         return true;
      }
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      if (var7 != 0.0) {
         this.fn_6(var7 > 0.0 ? -1 : 1);
      }

      return true;
   }

   public boolean keyPressed(KeyInput var1) {
      int var2 = var1.key();
      int var3 = var1.scancode();
      int var4 = var1.modifiers();
      if (!GuiManager.field_10.matchesKey(new KeyInput(var2, var3, 0)) && var2 != 256) {
         if (GuiManager.field_9.matchesKey(new KeyInput(var2, var3, 0))) {
            this.fn_1();
            return true;
         }

         if (var2 == 258) {
            this.fn_5((this.field_28 + 1) % 3);
            return true;
         }

         if (var2 == 262 || var2 == 267) {
            this.fn_6(1);
            return true;
         }

         if (var2 != 263 && var2 != 266) {
            return super.keyPressed(var1);
         }

         this.fn_6(-1);
         return true;
      } else {
         this.close();
         return true;
      }
   }
}
