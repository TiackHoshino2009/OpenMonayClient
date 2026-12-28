package dev.monayclient.gui;

import dev.monayclient.MonayClient;
import dev.monayclient.hud.HudModuleIcons;
import dev.monayclient.module.Module;
import dev.monayclient.modules.WorkRadiusGroup;
import java.text.Normalizer;
import java.text.Normalizer.Form;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.util.InputUtil;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import org.joml.Matrix3x2fStack;

public final class CategoryScreen extends Screen {
   private static final int field_1 = 1060;
   private static final int field_2 = 534;
   private static final int field_3 = -789772;
   private static final int field_4 = -5855832;
   private static final int field_5 = -8289916;
   private static final int field_6 = -15790320;
   private static final int field_7 = -15132390;
   private static final int field_8 = -13948371;
   private static final int field_9 = -13953248;
   private static final int[] field_10 = new int[]{-27464, -9313596, -4348673, -12940};
   private static int field_11;
   private static final String[][] field_12 = new String[][]{
      {"AutoBuild", "Printer", "BuildRange", "BuildStorage", "BuildMarket", "BuildMaterials"},
      {"AutoBaseMine", "AutoMine", "AutoTool", "TunnelBaseFinder", "SmartTunnelGuide", "CaveAnalyzer"},
      {"AutoWalk", "Sprint", "SafeWalk", "AutoJump", "FreeLook", "ElytraGlide"},
      {"RegionMap", "ChunkBorders", "BlockOutline", "ItemFinder", "BaseFinder", "BaseHunter"},
      {"AutoEat", "AutoRefill", "AutoArmor", "AutoRespawn", "ItemDropper", "Waypoint"}
   };
   private static final String[] field_13 = new String[]{"combat", "bots", "movement", "visual", "misc"};
   private final List<XYWRecord> field_14 = new ArrayList<>();
   private final Map<String, Module> field_15 = new LinkedHashMap<>();
   private final Screen field_16;
   private int field_17;
   private int field_18;
   private int field_19;
   private int field_20;
   private float field_21;
   private float field_22;
   private float field_23;
   private float field_24;
   private float field_25;
   private boolean field_26;
   private boolean field_27;
   private boolean field_28;
   private boolean field_29;
   private boolean field_30;
   private boolean field_31;
   private Module field_32;
   private GuiCanvas field_33;
   private String field_34 = "";
   private String field_35 = "";
   private long field_36;
   private CompletableFuture<Map<Item, Integer>> field_37;

   public CategoryScreen(Screen var1, boolean var2) {
      super(Text.literal("Monay · " + GuiManager.fn_3("Building", "Xây dựng")));
      this.field_16 = var1;

      for (Module var4 : MonayClient.MODULES.all()) {
         this.field_15.put(var4.name(), var4);
      }

      if (var2) {
         this.fn_1();
      }
   }

   private void fn_1() {
      this.field_26 = true;
      this.field_20 = 0;
      this.field_27 = false;
      this.field_37 = WorkRadiusGroup.fn_8();
   }

   private void fn_2(String var1) {
      this.field_35 = var1;
      this.field_36 = System.nanoTime() + 2200000000L;
   }

   public void close() {
      this.client.setScreen(this.field_16);
   }

   public boolean shouldPause() {
      return false;
   }

   public void renderBackground(DrawContext var1, int var2, int var3, float var4) {
   }

   public void removed() {
      GuiManager.fn_14();
      super.removed();
   }

   private static String fn_3(String var0) {
      return Normalizer.normalize(var0.toLowerCase(Locale.ROOT), Form.NFD).replaceAll("\\p{M}", "").replace('đ', 'd');
   }

   private void fn_4(float var1, float var2, float var3, float var4, Runnable var5) {
      this.field_14.add(new XYWRecord(var1, var2, var3, var4, var5));
   }

   private boolean fn_5(float var1, float var2, float var3, float var4) {
      return this.field_24 >= var1 && this.field_25 >= var2 && this.field_24 < var1 + var3 && this.field_25 < var2 + var4;
   }

   private void fn_6(float var1, float var2, float var3, float var4, String var5, float var6, boolean var7, Runnable var8) {
      this.field_33
         .panel(
            var1, var2, var3, var4, 7.0F, var7 ? this.field_19 : -13948371, var7 ? this.field_19 : (this.fn_5(var1, var2, var3, var4) ? -13553612 : -15132390)
         );
      if (var5.startsWith("@")) {
         this.field_33.image(var5.substring(1), var1 + var3 / 2.0F - 9.0F, var2 + var4 / 2.0F - 9.0F, 18.0F, 18.0F, var7 ? -13953248 : -5855832);
      } else {
         this.field_33.center(GuiCanvas.fn_8(var5, var6, var3 - 6.0F), var1 + var3 / 2.0F, var2 + var4 / 2.0F, var6, var7 ? -13953248 : -789772);
      }

      this.fn_4(var1, var2, var3, var4, var8);
   }

   private void fn_7(int var1) {
      this.field_17 = var1;
      this.field_20 = 0;
      this.field_26 = this.field_27 = false;
      this.field_34 = "";
      this.field_32 = null;
   }

   private String fn_8(int var1) {
      return switch (var1) {
         case 0 -> GuiManager.fn_3("Building", "Xây dựng");
         case 1 -> GuiManager.fn_3("Mining", "Đào");
         case 2 -> GuiManager.fn_3("Movement", "Di chuyển");
         case 3 -> GuiManager.fn_3("Display", "Hiển thị");
         default -> GuiManager.fn_3("Other", "Khác");
      };
   }

   private void fn_9(int var1, float var2, float var3, float var4, int var5) {
      if (var1 == 1) {
         this.field_33.stroke(var2 + 0.45F * var4, var3 + 0.35F * var4, var2 + 0.45F * var4, var3 + 0.92F * var4, 0.14F * var4, var5);
         this.field_33.stroke(var2 + 0.14F * var4, var3 + 0.28F * var4, var2 + 0.68F * var4, var3 + 0.28F * var4, 0.27F * var4, var5);
         this.field_33
            .triangle(var2 + 0.67F * var4, var3 + 0.14F * var4, var2 + 0.67F * var4, var3 + 0.42F * var4, var2 + 0.95F * var4, var3 + 0.41F * var4, var5);
      } else {
         this.field_33.image(field_13[var1], var2, var3, var4, var4, var5);
      }
   }

   private void fn_10() {
      this.field_33.panel(0.0F, 0.0F, 1060.0F, 76.0F, 15.0F, -13948371, -15658734);
      this.field_33.fill(1.0F, 57.0F, 1058.0F, 19.0F, -15658734);
      this.fn_6(20.0F, 18.0F, 41.0F, 41.0F, "", 18.0F, true, () -> this.fn_7(0));
      this.field_33.stroke(40.0F, 30.0F, 33.0F, 47.0F, 2.0F, -13953248);
      this.field_33.stroke(40.0F, 30.0F, 47.0F, 47.0F, 2.0F, -13953248);
      this.field_33.stroke(35.0F, 42.0F, 45.0F, 42.0F, 1.8F, -13953248);
      this.field_33.round(37.0F, 27.0F, 6.0F, 6.0F, 3.0F, -13953248);
      this.field_33.round(152.0F, 16.0F, 630.0F, 44.0F, 11.0F, -15132390);

      for (int var1 = 0; var1 < 5; var1++) {
         int var2 = var1;
         int var3 = 155 + var1 * 125;
         boolean var4 = var1 == this.field_17;
         if (var4 || this.fn_5(var3, 19.0F, 120.0F, 38.0F)) {
            this.field_33.round(var3, 19.0F, 120.0F, 38.0F, 10.0F, var4 ? this.field_19 : -14079957);
         }

         int var5 = var4 ? -13953248 : -3224111;
         float var6 = GuiCanvas.fn_7(this.fn_8(var1), 14.5F);
         float var7 = var3 + 60 - (var6 + 25.0F) / 2.0F;
         this.fn_9(var1, var7, 29.0F, 18.0F, var5);
         this.field_33.text(this.fn_8(var1), var7 + 24.0F, 38.0F, 14.5F, var5);
         this.fn_4(var3, 18.0F, 120.0F, 40.0F, () -> this.fn_7(var2));
      }

      this.fn_6(870.0F, 18.0F, 37.0F, 41.0F, "@star", 16.0F, this.field_28, () -> {
         this.field_28 = !this.field_28;
         this.field_20 = 0;
         this.field_26 = false;
      });
      this.fn_6(912.0F, 18.0F, 37.0F, 41.0F, "", 18.0F, this.field_31, () -> {
         this.field_31 = !this.field_31;
         this.field_20 = 0;
         this.field_26 = false;
      });

      for (int var8 = 0; var8 < 4; var8++) {
         this.field_33
            .panel(922 + var8 % 2 * 10, 30 + var8 / 2 * 10, 7.0F, 7.0F, 1.0F, this.field_31 ? -13953248 : -5855832, this.field_31 ? -13953248 : -15132390);
      }

      this.fn_6(954.0F, 18.0F, 37.0F, 41.0F, "×", 21.0F, false, this::close);
      this.fn_6(999.0F, 18.0F, 41.0F, 41.0F, "@theme", 16.0F, true, () -> field_11 = (field_11 + 1) % field_10.length);
   }

   private void fn_11(Module var1) {
      if (var1.name().equals("BuildMaterials")) {
         this.fn_1();
      } else {
         SusEspScreen var2 = new SusEspScreen(this);
         var2.showSettings(var1);
         this.client.setScreen(var2);
      }
   }

   private String fn_12(Module var1) {
      return switch (var1.name()) {
         case "AutoBuild" -> GuiManager.fn_3("Build a Litematica schematic", "Tự xây theo schematic Litematica");
         case "Printer" -> GuiManager.fn_3("Stand still, place reachable blocks", "Đứng yên, đặt các khối trong tầm");
         case "BuildRange" -> GuiManager.fn_3("Build outline and scan radius", "Khung vùng xây và bán kính quét");
         case "BuildStorage" -> GuiManager.fn_3("Restock from a chest before buying", "Lấy đồ từ rương trước khi mua");
         case "BuildMarket" -> GuiManager.fn_3("Shop for missing materials", "Thiếu vật liệu thì mua ở chợ");
         case "BuildMaterials" -> GuiManager.fn_3("Required, available and missing materials", "Cần gì, có gì, thiếu gì cho schematic");
         default -> GuiHelper_3.fn_1(var1);
      };
   }

   private void fn_13(Module var1, float var2, float var3, float var4) {
      boolean var5 = var1.name().equals("BuildMaterials");
      boolean var6 = var1.enabled();
      boolean var7 = GuiManager.field_8.contains(var1.name());
      this.field_33
         .panel(
            var2,
            var3,
            var4,
            89.0F,
            10.0F,
            var6 ? GuiCanvas.fn_6(-13948371, this.field_19, 0.59F) : -13948371,
            this.fn_5(var2, var3, var4, 89.0F) ? -14737888 : -15395562
         );
      this.field_33.image("star", var2 + 11.0F, var3 + 13.0F, 18.0F, 18.0F, var7 ? this.field_19 : -11185063);
      this.fn_4(var2, var3, 35.0F, 41.0F, () -> {
         if (!GuiManager.field_8.remove(var1.name())) {
            GuiManager.field_8.add(var1.name());
         }
      });
      this.field_33.text(GuiCanvas.fn_8(GuiManager.fn_4(var1), 16.0F, var4 - 130.0F), var2 + 38.0F, var3 + 22.0F, 16.0F, -789772);
      float var8 = var2 + var4 - (var5 ? 24 : 60);
      this.field_33.image("settings", var8 - 10.0F, var3 + 12.0F, 20.0F, 20.0F, this.fn_5(var8 - 17.0F, var3 + 3.0F, 34.0F, 36.0F) ? this.field_19 : -5855832);
      this.fn_4(var8 - 17.0F, var3, 34.0F, 43.0F, () -> this.fn_11(var1));
      if (!var5) {
         float var9 = var2 + var4 - 42.0F;
         this.field_33.round(var9, var3 + 14.0F, 30.0F, 16.0F, 8.0F, var6 ? this.field_19 : -13619149);
         this.field_33.round(var9 + (var6 ? 15 : 2), var3 + 16.0F, 12.0F, 12.0F, 6.0F, var6 ? -13953248 : -5855832);
         this.fn_4(var9 - 6.0F, var3, 47.0F, 43.0F, () -> HudModuleIcons.fn_4(var1));
         String var10 = this.field_32 == var1
            ? "..."
            : (
               var1.keybind() < 32
                  ? GuiManager.fn_3("KEY", "PHÍM")
                  : InputUtil.fromKeyCode(new KeyInput(var1.keybind(), 0, 0)).getLocalizedText().getString().toUpperCase(Locale.ROOT)
            );
         this.fn_6(var2 + var4 - 66.0F, var3 + 54.0F, 54.0F, 25.0F, var10, 11.8F, this.field_32 == var1, () -> {
            this.field_32 = var1;
            this.field_27 = false;
         });
      }

      this.field_33.text(GuiCanvas.fn_8(this.fn_12(var1), 13.6F, var4 - (var5 ? 26 : 85)), var2 + 12.0F, var3 + 66.0F, 13.6F, -5855832);
      this.fn_4(var2, var3, var4, 89.0F, () -> this.fn_11(var1));
   }

   private void fn_14() {
      ArrayList<Module> var1 = new ArrayList<>();
      int var2 = 0;
      int var3 = 0;
      String var4 = fn_3(this.field_34);

      for (String var8 : field_12[this.field_17]) {
         Module var9 = this.field_15.get(var8);
         if (var9 != null) {
            var3++;
            if (var9.enabled()) {
               var2++;
            }

            if ((!this.field_28 || GuiManager.field_8.contains(var8)) && fn_3(GuiManager.fn_4(var9) + " " + var8 + " " + this.fn_12(var9)).contains(var4)) {
               var1.add(var9);
            }
         }
      }

      if (this.field_18 == 1) {
         var1.sort(Comparator.comparing(var0 -> fn_3(GuiManager.fn_4(var0))));
      } else if (this.field_18 == 2) {
         var1.sort(Comparator.comparing(Module::enabled).reversed());
      }

      if (this.field_30) {
         Collections.reverse(var1);
      }

      if (this.field_29) {
         var1.sort(Comparator.comparing(var0 -> !GuiManager.field_8.contains(var0.name())));
      }

      this.fn_9(this.field_17, 27.0F, 94.0F, 28.0F, this.field_19);
      float var10 = this.field_33.text(this.fn_8(this.field_17), 68.0F, 101.0F, 19.0F, -789772) + 13.0F;
      this.field_33.round(var10, 91.0F, 46.0F, 21.0F, 5.0F, -13950682);
      this.field_33.center(var2 + GuiManager.fn_3(" on", " bật"), var10 + 23.0F, 101.0F, 12.0F, this.field_19);
      this.field_33.round(var10 + 54.0F, 91.0F, 68.0F, 21.0F, 5.0F, -14540251);
      this.field_33.center(var3 + " module", var10 + 88.0F, 101.0F, 12.0F, -5855832);
      this.field_33
         .text(
            this.field_17 == 0
               ? GuiManager.fn_3("Schematics, chests and materials.", "Xây theo schematic, kho rương và vật liệu.")
               : GuiManager.fn_3("Open a card to change its settings.", "Bấm vào thẻ để mở cài đặt."),
            68.0F,
            125.0F,
            13.5F,
            -5855832
         );
      this.fn_6(559.0F, 92.0F, 35.0F, 36.0F, "", 17.0F, !this.field_30, () -> this.field_30 = !this.field_30);
      int var11 = this.field_30 ? -5855832 : -13953248;
      this.field_33.stroke(573.0F, 107.0F, 577.0F, 103.0F, 1.6F, var11);
      this.field_33.stroke(577.0F, 103.0F, 581.0F, 107.0F, 1.6F, var11);
      this.field_33.stroke(573.0F, 113.0F, 577.0F, 117.0F, 1.6F, var11);
      this.field_33.stroke(577.0F, 117.0F, 581.0F, 113.0F, 1.6F, var11);
      this.fn_6(601.0F, 92.0F, 37.0F, 36.0F, "@star", 16.0F, this.field_29, () -> this.field_29 = !this.field_29);

      this.fn_6(645.0F, 92.0F, 148.0F, 36.0F, switch (this.field_18) {
         case 1 -> "A – Z";
         case 2 -> GuiManager.fn_3("Active first", "Đang bật trước");
         default -> GuiManager.fn_3("Default order", "Thứ tự gốc");
      }, 13.0F, false, () -> this.field_18 = (this.field_18 + 1) % 3);
      this.field_33.panel(801.0F, 92.0F, 235.0F, 36.0F, 7.0F, this.field_27 ? this.field_19 : -13948371, -15132390);
      this.field_33
         .text(
            GuiCanvas.fn_8(
               this.field_34.isEmpty() && !this.field_27 ? GuiManager.fn_3("Search modules…", "Tìm module…") : this.field_34 + (this.field_27 ? "|" : ""),
               14.0F,
               188.0F
            ),
            812.0F,
            110.0F,
            14.0F,
            this.field_34.isEmpty() ? -8289916 : -789772
         );
      this.field_33.image("search", 1005.0F, 101.0F, 18.0F, 18.0F, -5855832);
      this.fn_4(801.0F, 92.0F, 235.0F, 36.0F, () -> this.field_27 = true);
      int var12 = this.field_31 ? 2 : 3;
      float var13 = (1020 - (var12 - 1) * 10) / var12;

      for (int var14 = 0; var14 < var1.size(); var14++) {
         this.fn_13((Module)var1.get(var14), 20.0F + var14 % var12 * (var13 + 10.0F), 146 + var14 / var12 * 99, var13);
      }

      if (var1.isEmpty()) {
         this.field_33.center(GuiManager.fn_3("No matching modules", "Không có module phù hợp"), 530.0F, 240.0F, 16.0F, -5855832);
      }

      if (this.field_17 == 0) {
         this.field_33.fill(21.0F, 464.0F, 1018.0F, 1.0F, -13948371);
         this.field_33.text(GuiManager.fn_3("Schematic", "Sơ đồ"), 27.0F, 494.0F, 14.0F, -5855832);
         this.fn_6(108.0F, 477.0F, 34.0F, 34.0F, "<", 15.0F, false, () -> this.fn_2(WorkRadiusGroup.fn_5(-1)));
         this.fn_6(
            149.0F,
            477.0F,
            304.0F,
            34.0F,
            WorkRadiusGroup.fn_6().isBlank() ? GuiManager.fn_3("Choose schematic", "Chọn sơ đồ") : WorkRadiusGroup.fn_6(),
            14.0F,
            false,
            () -> this.fn_2(WorkRadiusGroup.fn_5(1))
         );
         this.fn_6(460.0F, 477.0F, 34.0F, 34.0F, ">", 15.0F, false, () -> this.fn_2(WorkRadiusGroup.fn_5(1)));
         this.field_33
            .right(
               this.field_32 != null
                  ? GuiManager.fn_3("Press a key · Delete to clear", "Nhấn phím · Delete để gỡ")
                  : GuiManager.fn_3("Stick + Use to start", "Cầm gậy + Dùng để bắt đầu"),
               1033.0F,
               494.0F,
               14.0F,
               this.field_19
            );
      }
   }

   private void fn_15() {
      this.fn_6(21.0F, 92.0F, 102.0F, 38.0F, GuiManager.fn_3("< Back", "< Trở lại"), 14.0F, false, () -> this.field_26 = false);
      this.field_33
         .text(GuiCanvas.fn_8(GuiManager.fn_3("Materials", "Vật liệu") + "   /   " + WorkRadiusGroup.fn_6(), 17.0F, 557.0F), 145.0F, 111.0F, 17.0F, -789772);
      this.fn_6(724.0F, 92.0F, 174.0F, 38.0F, GuiManager.fn_3("Only missing", "Chỉ hiện đồ thiếu"), 14.0F, WorkRadiusGroup.fn_3(), () -> {
         WorkRadiusGroup.fn_4();
         this.field_20 = 0;
      });
      this.fn_6(905.0F, 92.0F, 134.0F, 38.0F, GuiManager.fn_3("Recount", "Đếm lại"), 14.0F, false, this::fn_1);
      if (this.field_37.isDone() && !this.field_37.isCompletedExceptionally()) {
         Map<Item, Integer> var10 = this.field_37.join();
         ArrayList<Item> var2 = new ArrayList<>(var10.keySet());
         HashMap<Item, Integer> var3 = new HashMap<>();
         if (this.client.player != null) {
            for (int var4 = 0; var4 < 36; var4++) {
               ItemStack var5 = this.client.player.getInventory().getStack(var4);
               if (!var5.isEmpty()) {
                  var3.merge(var5.getItem(), var5.getCount(), Integer::sum);
               }
            }
         }

         if (WorkRadiusGroup.fn_3()) {
            var2.removeIf(var2x -> var3.getOrDefault(var2x, 0) >= (Integer)var10.get(var2x));
         }

         var2.sort(Comparator.comparing(var0 -> var0.getName().getString()));
         int var11 = Math.max(1, (var2.size() + 6) / 7);
         this.field_20 = Math.clamp(this.field_20, 0, var11 - 1);
         this.field_33.text(GuiManager.fn_3("Block", "Khối"), 42.0F, 161.0F, 14.0F, -5855832);
         this.field_33.right(GuiManager.fn_3("Required", "Cần"), 632.0F, 161.0F, 14.0F, -5855832);
         this.field_33.right(GuiManager.fn_3("In bag", "Đang có"), 811.0F, 161.0F, 14.0F, -5855832);
         this.field_33.right(GuiManager.fn_3("Missing", "Còn thiếu"), 1000.0F, 161.0F, 14.0F, this.field_19);

         for (int var12 = 0; var12 < 7 && this.field_20 * 7 + var12 < var2.size(); var12++) {
            Item var6 = (Item)var2.get(this.field_20 * 7 + var12);
            int var7 = (Integer)var10.get(var6);
            int var8 = var3.getOrDefault(var6, 0);
            int var9 = 199 + var12 * 39;
            this.field_33.round(24.0F, var9 - 17, 1012.0F, 35.0F, 5.0F, -15132390);
            this.field_33.text(GuiCanvas.fn_8(var6.getName().getString(), 16.0F, 470.0F), 42.0F, var9, 16.0F, -789772);
            this.field_33.right(var7 + "", 632.0F, var9, 16.0F, -789772);
            this.field_33.right(var8 + "", 811.0F, var9, 16.0F, -789772);
            this.field_33.right(Math.max(0, var7 - var8) + "", 1000.0F, var9, 16.0F, var8 >= var7 ? -8920130 : this.field_19);
         }

         if (var2.isEmpty()) {
            this.field_33.center(GuiManager.fn_3("Nothing missing", "Đã đủ vật liệu"), 530.0F, 291.0F, 18.0F, this.field_19);
         }

         this.fn_6(23.0F, 475.0F, 50.0F, 37.0F, "<", 16.0F, false, () -> this.field_20 = Math.max(0, this.field_20 - 1));
         this.field_33.center(this.field_20 + 1 + " / " + var11, 126.0F, 493.0F, 14.0F, -789772);
         this.fn_6(177.0F, 475.0F, 50.0F, 37.0F, ">", 16.0F, false, () -> this.field_20 = Math.min(var11 - 1, this.field_20 + 1));
         this.field_33
            .right(
               GuiManager.fn_3("Whole file · Placed blocks are not deducted", "Tổng theo tệp · Chưa trừ khối đã xây trong thế giới"),
               1032.0F,
               492.0F,
               14.0F,
               -5855832
            );
      } else {
         String var1 = GuiManager.fn_3("Reading…", "Đang đọc sơ đồ…");
         if (this.field_37.isCompletedExceptionally()) {
            var1 = GuiManager.fn_3("Check the schematic file in schematics/", "Hãy chọn tệp hợp lệ trong schematics/");
         }

         this.field_33.center(var1, 530.0F, 265.0F, 19.0F, this.field_19);
      }
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      this.field_21 = Math.min(this.width / 1100.0F, this.height / 596.0F);
      this.field_22 = (this.width - 1060.0F * this.field_21) / 2.0F;
      this.field_23 = (this.height - 534.0F * this.field_21) / 2.0F;
      this.field_24 = (var2 - this.field_22) / this.field_21;
      this.field_25 = (var3 - this.field_23) / this.field_21;
      this.field_14.clear();
      this.field_19 = field_10[field_11];
      var1.fill(0, 0, this.width, this.height, -1140324591);
      Matrix3x2fStack var5 = var1.getMatrices();
      var5.pushMatrix();
      var5.translate(this.field_22, this.field_23);
      var5.scale(this.field_21, this.field_21);

      try (GuiCanvas var6 = new GuiCanvas(var1)) {
         this.field_33 = var6;
         this.field_33.round(-5.0F, 0.0F, 1070.0F, 540.0F, 20.0F, 1946157056);
         this.field_33.panel(0.0F, 0.0F, 1060.0F, 534.0F, 16.0F, -13948371, -15790320);
         this.fn_10();
         if (this.field_26) {
            this.fn_15();
         } else {
            this.fn_14();
         }

         if (this.field_36 > System.nanoTime() && !this.field_26) {
            this.field_33.center(GuiCanvas.fn_8(this.field_35, 14.0F, 770.0F), 530.0F, 449.0F, 14.0F, this.field_19);
         }
      } finally {
         var5.popMatrix();
      }
   }

   public boolean mouseClicked(Click var1, boolean var2) {
      double var3 = var1.x();
      double var5 = var1.y();
      int var7 = var1.button();
      double var8 = (var3 - this.field_22) / this.field_21;
      double var10 = (var5 - this.field_23) / this.field_21;
      this.field_27 = false;
      this.field_32 = null;

      for (XYWRecord var13 : List.copyOf(this.field_14)) {
         if (var13.has(var8, var10)) {
            GuiManager.fn_9();
            var13.action().run();
            return true;
         }
      }

      return true;
   }

   public boolean charTyped(CharInput var1) {
      if (!Character.isBmpCodePoint(var1.codepoint())) {
         return false;
      }

      char var2 = (char)var1.codepoint();
      int var3 = var1.modifiers();
      if (this.field_27 && !Character.isISOControl(var2) && this.field_34.length() < 45) {
         this.field_34 = this.field_34 + var2;
      }

      return true;
   }

   public boolean keyPressed(KeyInput var1) {
      int var2 = var1.key();
      int var3 = var1.scancode();
      int var4 = var1.modifiers();
      if (this.field_32 != null) {
         if (var2 == 261 || var2 == 259) {
            this.field_32.setKeybind(-1);
         } else if (var2 >= 32
            && !GuiManager.field_11.matchesKey(new KeyInput(var2, var3, 0))
            && !GuiManager.field_10.matchesKey(new KeyInput(var2, var3, 0))
            && !GuiManager.field_9.matchesKey(new KeyInput(var2, var3, 0))) {
            this.field_32.setKeybind(var2);
         }

         this.field_32 = null;
         return true;
      } else if (this.field_27) {
         if (var2 == 259 && !this.field_34.isEmpty()) {
            this.field_34 = this.field_34.substring(0, this.field_34.offsetByCodePoints(this.field_34.length(), -1));
         }

         if (var2 == 256 || var2 == 257) {
            this.field_27 = false;
            if (var2 == 256) {
               this.field_34 = "";
            }
         }

         return true;
      } else {
         if (var2 == 256 && this.field_26) {
            this.field_26 = false;
            return true;
         }

         if (!GuiManager.field_11.matchesKey(new KeyInput(var2, var3, 0)) && !GuiManager.field_10.matchesKey(new KeyInput(var2, var3, 0))) {
            return super.keyPressed(var1);
         }

         this.close();
         return true;
      }
   }
}
