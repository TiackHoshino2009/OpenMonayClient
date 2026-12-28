package dev.monayclient.gui;

import dev.monayclient.module.Module;
import dev.monayclient.modules.BlockESPModule;
import dev.monayclient.modules.BlockOutlineModule;
import dev.monayclient.modules.MapPixelsGroup;
import dev.monayclient.modules.MobESPModule;
import dev.monayclient.modules.PlayerESPModule;
import dev.monayclient.modules.SpawnerESPModule;
import dev.monayclient.modules.StorageESPModule;
import dev.monayclient.scan.SusChunkFinderModule;
import dev.monayclient.setting.Setting;
import java.text.Normalizer;
import java.text.Normalizer.Form;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Consumer;
import net.minecraft.block.Block;
import net.minecraft.client.MinecraftClient;
import net.minecraft.registry.Registries;

final class GuiInputHelper {
   static final int[] field_1 = new int[]{
      16726095, 16741947, 16757816, 16766720, 12450354, 4450722, 57289, 3725311, 4359679, 6511615, 10845183, 15882982, 16747958, 16448250, 9608106, 1315870
   };
   static final int field_2 = -16052975;
   static final int field_3 = -15592165;
   static final int field_4 = -14078666;
   static final int field_5 = -16118767;
   static final int field_6 = -855049;
   static final int field_7 = -5525313;
   static final int field_8 = 402;
   static final int field_9 = 166;
   static final int field_10 = 454;
   static final int field_11 = 246;
   static final int field_12 = 436;
   static final int field_13 = 24;
   static final int field_14 = 218;
   static final int field_15 = 54;
   final Module field_16;
   final boolean field_17;
   final boolean field_18;
   final Consumer<Boolean> field_19;
   final List<GuiHelper> field_20 = new ArrayList<>();
   final List<GuiHelper> field_21 = new ArrayList<>();
   final List<GuiHelper> field_22 = new ArrayList<>();
   final List<XYWRecord_3> field_23 = new ArrayList<>();
   GuiHelper field_24;
   boolean field_25;
   boolean field_26;
   NONEHEXEnum field_27 = NONEHEXEnum.NONE;
   NONESVEnum field_28 = NONESVEnum.NONE;
   XYWRecord_3 field_29;
   String field_30 = "";
   String field_31 = "";
   String field_32 = "";
   float field_33;
   float field_34;
   float field_35;
   float field_36;
   float field_37;
   float field_38;
   float field_39;
   float field_40;
   int field_41;
   long field_42;
   GuiCanvas field_43;
   final Map<String, String> field_44 = new HashMap<>();
   final Map<String, String> field_45 = new HashMap<>();

   static boolean fn_1(Module var0) {
      return var0 instanceof BlockESPModule || var0.settings().stream().anyMatch(Setting::isColor);
   }

   GuiInputHelper(Module var1, Setting<?> var2, Consumer<Boolean> var3) {
      this.field_16 = var1;
      this.field_19 = var3;
      this.field_17 = var1 instanceof BlockESPModule;
      this.field_18 = var1 instanceof StorageESPModule;
      if (var1 instanceof BlockESPModule var4) {
         LinkedHashMap<String, Integer> var5 = BlockESPModule.fn_2(var4.blocks.initial());
         BlockESPModule.fn_2(var4.blocks.get())
            .forEach((var2x, var3x) -> this.field_20.add(new GuiHelper(var2x, null, var3x, var5.getOrDefault(var2x, -10496))));
      } else {
         for (Setting var6 : var1.settings()) {
            if (var6.isColor()) {
               GuiHelper var7 = new GuiHelper(var6.name(), var6, (Integer)var6.get(), (Integer)var6.initial());
               this.field_20.add(var7);
               if (var6 == var2) {
                  this.field_24 = var7;
               }
            }
         }
      }

      if (this.field_24 == null && !this.field_20.isEmpty()) {
         this.field_24 = this.field_20.getFirst();
      }

      if (this.field_24 != null) {
         this.fn_3(this.field_24);
      } else {
         this.field_25 = this.field_17;
      }

      this.fn_20(true);
   }

   void fn_2() {
      if (this.fn_13()) {
         if (this.field_16 instanceof BlockESPModule var1) {
            LinkedHashMap var6 = new LinkedHashMap();

            for (GuiHelper var4 : this.field_20) {
               var6.put(var4.field_1, var4.field_5);
            }

            var1.blocks.set(BlockESPModule.fn_3(var6));
         } else {
            for (GuiHelper var8 : this.field_20) {
               if (var8.field_5 != var8.field_3) {
                  var8.field_2.decode(Integer.toString(var8.field_5));
                  if (this.field_16 instanceof BlockOutlineModule var9) {
                     if (var8.field_2 == var9.color) {
                        var9.rainbow.set(false);
                     }

                     if (var8.field_2 == var9.fillPaletteColor) {
                        var9.fill.set(true);
                        var9.fillFollowsColor.set(false);
                     }
                  }

                  if (this.field_16 instanceof PlayerESPModule var10) {
                     if (var8.field_2 == var10.tracerColor) {
                        var10.customTracer.set(true);
                     }

                     if (var8.field_2 == var10.rectFill) {
                        var10.fillRect.set(true);
                     }
                  }
               }
            }
         }

         this.field_19.accept(true);
      }
   }

   void fn_3(GuiHelper var1) {
      this.field_24 = var1;
      int var2 = var1.field_5;
      float var3 = (var2 >> 16 & 0xFF) / 255.0F;
      float var4 = (var2 >> 8 & 0xFF) / 255.0F;
      float var5 = (var2 & 0xFF) / 255.0F;
      this.field_40 = Math.max(var3, Math.max(var4, var5));
      float var6 = this.field_40 - Math.min(var3, Math.min(var4, var5));
      this.field_39 = this.field_40 == 0.0F ? 0.0F : var6 / this.field_40;
      if (var6 > 0.0F) {
         this.field_38 = (this.field_40 == var3 ? (var4 - var5) / var6 : (this.field_40 == var4 ? (var5 - var3) / var6 + 2.0F : (var3 - var4) / var6 + 4.0F))
            / 6.0F;
         if (this.field_38 < 0.0F) {
            this.field_38++;
         }
      }
   }

   static int fn_4(int var0, int var1, int var2) {
      return 0xFF000000 | var0 << 16 | var1 << 8 | var2;
   }

   static int fn_5(float var0) {
      float var1 = 6.0F * var0;
      int var2 = (int)var1;
      int var3 = Math.round((var1 - var2) * 255.0F);

      return switch (var2 % 6) {
         case 0 -> fn_4(255, var3, 0);
         case 1 -> fn_4(255 - var3, 255, 0);
         case 2 -> fn_4(0, 255, var3);
         case 3 -> fn_4(0, 255 - var3, 255);
         case 4 -> fn_4(var3, 0, 255);
         default -> fn_4(255, 0, 255 - var3);
      };
   }

   static float fn_6(float var0) {
      return Math.clamp(var0, 0.0F, 1.0F);
   }

   static String fn_7(int var0) {
      return String.format(Locale.ROOT, "#%06X", var0 & 16777215);
   }

   void fn_8(int var1) {
      this.field_24.field_5 = this.field_24.field_5 & 0xFF000000 | var1 & 16777215;
      this.fn_3(this.field_24);
   }

   void fn_9() {
      int var1 = GuiCanvas.fn_6(-16777216, GuiCanvas.fn_6(-1, fn_5(this.field_38), this.field_39), this.field_40);
      this.field_24.field_5 = this.field_24.field_5 & 0xFF000000 | var1 & 16777215;
   }

   boolean fn_10() {
      return this.field_24 != null
         && (
            this.field_16 instanceof PlayerESPModule
               || this.field_16 instanceof StorageESPModule
               || this.field_16 instanceof MobESPModule
               || this.field_16 instanceof BlockOutlineModule
               || this.field_16 instanceof SpawnerESPModule
               || this.field_16 instanceof MapPixelsGroup
               || this.field_16 instanceof SusChunkFinderModule
               || this.field_24.field_1.toLowerCase(Locale.ROOT).contains("background")
         );
   }

   void fn_11(String var1) {
      this.field_32 = var1;
      this.field_42 = System.nanoTime() + 1800000000L;
   }

   void fn_12() {
      this.field_27 = NONEHEXEnum.HEX;
      this.field_26 = true;
      this.field_31 = fn_7(this.field_24.field_5).substring(1);
   }

   boolean fn_13() {
      if (this.field_27 != NONEHEXEnum.HEX) {
         return true;
      }

      if (this.field_31.length() == 6 || this.field_31.length() == 8 && this.fn_10()) {
         int var1 = (int)Long.parseLong(this.field_31, 16);
         if (this.field_31.length() == 8) {
            this.field_24.field_5 = var1;
            this.fn_3(this.field_24);
         } else {
            this.fn_8(var1);
         }

         this.field_27 = NONEHEXEnum.NONE;
         return true;
      } else {
         this.fn_11(GuiManager.fn_3("Use six HEX digits", "Nhập 6 ký tự HEX"));
         return false;
      }
   }

   static String fn_14(String var0) {
      return Normalizer.normalize(var0.toLowerCase(Locale.ROOT).replace('đ', 'd'), Form.NFD).replaceAll("[^a-z0-9:]", "");
   }

   String fn_15(GuiHelper var1) {
      return this.field_44.computeIfAbsent(var1.field_1, this::fn_16);
   }

   String fn_16(String var1) {
      if (!this.field_18 && !this.field_17) {
         if (GuiManager.field_16) {
            return switch (var1) {
               case "OutlineColor" -> this.field_16 instanceof PlayerESPModule ? "Viền người chơi" : "Viền thực thể";
               case "RectFill" -> "Nền khung";
               case "HealthBarBackground" -> "Nền thanh máu";
               case "HealthBarColor" -> "Thanh máu";
               case "FriendColor" -> "Bạn bè";
               case "DamageColor" -> "Khi trúng đòn";
               case "TracerColor" -> "Đường chỉ";
               case "Hostile Color" -> "Sinh vật thù địch";
               case "Friendly Color" -> "Sinh vật hiền";
               case "Neutral Color" -> "Sinh vật trung lập";
               case "MarkerColor" -> "Vùng đánh dấu";
               case "Color" -> "Màu chính";
               case "HUDColor" -> "Màu HUD";
               case "RingColor" -> "Vòng sáng";
               case "BackgroundColor" -> "Nền";
               case "BedrockColor" -> "Đá nền";
               case "MixedColor" -> "Hỗn hợp";
               default -> GuiHelper_5.fn_1(this.field_16, var1);
            };
         } else {
            return GuiManager.fn_5(var1);
         }
      } else {
         String var2 = this.field_18 ? var1.substring(0, var1.length() - 6) : var1;
         String var3 = var2.replace("minecraft:", "");

         String var4 = switch (var3) {
            case "chest" -> "Rương";
            case "trapped_chest" -> "Rương bẫy";
            case "ender_chest" -> "Rương Ender";
            case "barrel" -> "Thùng gỗ";
            case "furnace" -> "Lò nung";
            case "blast_furnace" -> "Lò luyện kim";
            case "diamond_ore" -> "Quặng kim cương";
            case "deepslate_diamond_ore" -> "Quặng kim cương đá sâu";
            case "ancient_debris" -> "Mảnh vỡ cổ đại";
            case "gold_ore" -> "Quặng vàng";
            case "iron_ore" -> "Quặng sắt";
            case "emerald_ore" -> "Quặng ngọc lục bảo";
            case "shulker_box" -> "Hộp Shulker";
            case "hopper" -> "Phễu";
            case "piston" -> "Pít-tông";
            case "sticky_piston" -> "Pít-tông dính";
            case "spawner" -> "Lồng sinh quái";
            case "enchanting_table" -> "Bàn phù phép";
            case "brewing_stand" -> "Giàn pha thuốc";
            case "smoker" -> "Lò hun khói";
            case "dropper" -> "Máy thả";
            case "dispenser" -> "Máy phát";
            case "item_frame" -> "Khung vật phẩm";
            default -> null;
         };
         if (GuiManager.field_16 && var4 != null) {
            return var4;
         }

         String var9 = var3.replace('_', ' ');
         return var9.isEmpty() ? var2 : Character.toUpperCase(var9.charAt(0)) + var9.substring(1);
      }
   }

   void fn_17() {
      if (this.field_21.isEmpty()) {
         LinkedHashSet<String> var1 = new LinkedHashSet<>();

         for (String var3 : List.of(
            "diamond_ore",
            "deepslate_diamond_ore",
            "ancient_debris",
            "gold_ore",
            "iron_ore",
            "emerald_ore",
            "nether_gold_ore",
            "lapis_ore",
            "copper_ore",
            "redstone_ore",
            "spawner",
            "chest",
            "ender_chest",
            "barrel",
            "shulker_box",
            "hopper",
            "piston",
            "beehive",
            "amethyst_block",
            "item_frame",
            "glow_item_frame"
         )) {
            var1.add("minecraft:" + var3);
         }

         Registries.BLOCK
            .getIds()
            .stream()
            .filter(var0 -> !((Block)Registries.BLOCK.get(var0)).getDefaultState().isAir())
            .map(Object::toString)
            .sorted()
            .forEach(var1::add);

         for (String var5 : var1) {
            this.field_21.add(new GuiHelper(var5, null, -10496, -10496));
         }
      }
   }

   int fn_18() {
      return this.field_17 && !this.field_25 ? 608 : 675;
   }

   float fn_19() {
      return Math.max(0, this.field_22.size() * 54 - (this.fn_18() - 218));
   }

   void fn_20(boolean var1) {
      this.field_22.clear();
      if (this.field_25) {
         this.fn_17();
      }

      String var2 = fn_14(this.field_30);
      HashSet var3 = new HashSet();
      if (this.field_25) {
         for (GuiHelper var5 : this.field_20) {
            var3.add(var5.field_1);
         }
      }

      for (GuiHelper var7 : this.field_25 ? this.field_21 : this.field_20) {
         if (!var3.contains(var7.field_1)
            && (var2.isEmpty() || this.field_45.computeIfAbsent(var7.field_1, var2x -> fn_14(var2x + " " + this.fn_15(var7))).contains(var2))) {
            this.field_22.add(var7);
         }
      }

      this.field_33 = var1 ? Math.max(0, (this.field_22.indexOf(this.field_24) - 2) * 54) : 0.0F;
      this.field_33 = Math.min(this.field_33, this.fn_19());
   }

   void fn_21(boolean var1) {
      this.field_25 = var1;
      this.field_30 = "";
      this.field_27 = NONEHEXEnum.NONE;
      this.fn_20(!var1);
   }

   void fn_22(GuiHelper var1) {
      if (this.field_25) {
         GuiHelper var2 = new GuiHelper(var1.field_1, null, -10496, -10496);
         this.field_20.add(var2);
         this.fn_3(var2);
         this.fn_21(false);
      } else {
         this.fn_3(var1);
      }
   }

   void fn_23() {
      if (this.field_24 != null) {
         int var1 = this.field_20.indexOf(this.field_24);
         this.field_20.remove(this.field_24);
         if (this.field_20.isEmpty()) {
            this.field_24 = null;
            this.fn_21(true);
         } else {
            this.fn_3(this.field_20.get(Math.min(var1, this.field_20.size() - 1)));
            this.fn_21(false);
         }
      }
   }

   boolean fn_24(float var1, float var2, float var3, float var4) {
      return this.field_34 >= var1 && this.field_34 < var1 + var3 && this.field_35 >= var2 && this.field_35 < var2 + var4;
   }

   void fn_25(float var1, float var2, float var3, float var4, Runnable var5) {
      this.field_23.add(new XYWRecord_3(var1, var2, var3, var4, var5));
   }

   void fn_26(float var1, float var2, float var3, float var4, String var5, boolean var6, Runnable var7) {
      boolean var8 = this.fn_24(var1, var2, var3, var4);
      this.field_43.panel(var1, var2, var3, var4, 11.0F, !var8 && !var6 ? -13025718 : this.field_41, var6 ? this.field_41 : (var8 ? -14210252 : -14999769));
      this.field_43
         .center(GuiCanvas.fn_8(var5, 17.0F, var3 - 12.0F), var1 + var3 / 2.0F, var2 + var4 / 2.0F, 17.0F, var6 ? -15002876 : (var8 ? this.field_41 : -855049));
      this.fn_25(var1, var2, var3, var4, var7);
   }

   void render(GuiCanvas var1, float var2, float var3) {
      this.field_43 = var1;
      this.field_34 = var2;
      this.field_35 = var3;
      this.field_41 = GuiManager.fn_2();
      this.field_23.clear();
      this.field_43.panel(0.0F, 0.0F, 1240.0F, 720.0F, 23.0F, -10597588, -16052975);
      this.field_43.image("theme", 33.0F, 26.0F, 44.0F, 44.0F, this.field_41);
      this.field_43.text(GuiManager.fn_3("Colors", "Bảng màu"), 92.0F, 48.0F, 25.0F, -855049);
      this.field_43.fill(236.0F, 30.0F, 1.0F, 36.0F, -12500148);
      this.field_43.text(GuiCanvas.fn_8(GuiManager.fn_4(this.field_16), 22.0F, 346.0F), 259.0F, 48.0F, 22.0F, this.field_41);
      if (System.nanoTime() < this.field_42) {
         this.field_43.right(GuiCanvas.fn_8(this.field_32, 16.0F, 298.0F), 906.0F, 48.0F, 16.0F, this.field_41);
      }

      this.fn_26(928.0F, 24.0F, 109.0F, 48.0F, GuiManager.fn_3("Cancel", "Hủy"), false, () -> this.field_19.accept(false));
      this.fn_26(1049.0F, 24.0F, 169.0F, 48.0F, GuiManager.fn_3("Save colors", "Lưu màu"), true, this::fn_2);
      this.field_43.panel(22.0F, 95.0F, 340.0F, 603.0F, 17.0F, -14078666, -15592165);
      this.field_43.panel(378.0F, 95.0F, 502.0F, 603.0F, 17.0F, -14078666, -15592165);
      this.field_43.panel(896.0F, 95.0F, 322.0F, 603.0F, 17.0F, -14078666, -15592165);
      this.fn_27();
      if (this.field_24 == null) {
         this.field_43.center(GuiManager.fn_3("Choose a block on the left", "Chọn khối ở danh sách bên trái"), 629.0F, 387.0F, 20.0F, -855049);
      } else {
         this.fn_28();
         this.fn_32();
      }

      this.field_43 = null;
   }

   void fn_27() {
      String var1 = this.field_17
         ? (this.field_25 ? GuiManager.fn_3("Add a block", "Thêm khối") : GuiManager.fn_3("Blocks", "Khối"))
         : (this.field_18 ? GuiManager.fn_3("Storage", "Kho chứa") : GuiManager.fn_3("Channels", "Thành phần"));
      this.field_43.text(var1, 41.0F, 131.0F, 20.0F, -855049);
      if (this.field_17) {
         this.fn_26(
            228.0F,
            111.0F,
            113.0F,
            40.0F,
            this.field_25 ? GuiManager.fn_3("Back", "Trở lại") : GuiManager.fn_3("+ Add", "+ Thêm"),
            false,
            () -> this.fn_21(!this.field_25)
         );
      } else {
         this.field_43.right(this.field_20.size() + "", 337.0F, 131.0F, 17.0F, this.field_41);
      }

      this.field_43.panel(38.0F, 162.0F, 306.0F, 43.0F, 10.0F, this.field_27 == NONEHEXEnum.SEARCH ? this.field_41 : -14078666, -16118767);
      this.field_43.image("search", 51.0F, 174.0F, 19.0F, 19.0F, -5525313);
      String var2 = this.field_30;

      while (var2.length() > 1 && GuiCanvas.fn_7(var2, 16.0F) > 214.0F) {
         var2 = var2.substring(1);
      }

      this.field_43
         .text(
            var2.isEmpty() && this.field_27 != NONEHEXEnum.SEARCH
               ? GuiManager.fn_3("Search", "Tìm theo tên hoặc ID")
               : var2 + (this.field_27 == NONEHEXEnum.SEARCH ? "|" : ""),
            81.0F,
            183.0F,
            16.0F,
            this.field_30.isEmpty() ? -5525313 : -855049
         );
      this.fn_25(38.0F, 162.0F, 306.0F, 43.0F, () -> this.field_27 = NONEHEXEnum.SEARCH);
      if (!this.field_30.isEmpty()) {
         this.field_43.center("×", 322.0F, 183.0F, 21.0F, -5525313);
         this.fn_25(300.0F, 162.0F, 44.0F, 43.0F, () -> {
            this.field_30 = "";
            this.fn_20(false);
         });
      }

      this.field_43.clip(32.0F, 218.0F, 320.0F, this.fn_18() - 218);
      if (this.field_22.isEmpty()) {
         this.field_43.center(GuiManager.fn_3("No results", "Không có kết quả"), 191.0F, 270.0F, 17.0F, -5525313);
      }

      int var3 = Math.max(0, (int)(this.field_33 / 54.0F));

      for (int var4 = var3; var4 < this.field_22.size() && var4 <= var3 + 9; var4++) {
         GuiHelper var5 = this.field_22.get(var4);
         float var6 = 218 + var4 * 54 - this.field_33;
         if (var6 >= this.fn_18()) {
            break;
         }

         boolean var7 = var5 == this.field_24;
         boolean var8 = this.fn_24(37.0F, var6, 303.0F, 49.0F);
         if (var7 || var8) {
            this.field_43
               .panel(
                  37.0F,
                  var6,
                  303.0F,
                  49.0F,
                  10.0F,
                  var7 ? GuiCanvas.fn_6(-14078666, this.field_41, 0.51F) : -14078666,
                  var7 ? GuiCanvas.fn_6(-15592165, this.field_41, 0.095F) : -14670805
               );
         }

         if (this.field_25) {
            this.field_43.center("+", 60.0F, var6 + 24.0F, 23.0F, this.field_41);
         } else {
            this.field_43.round(49.0F, var6 + 11.0F, 27.0F, 27.0F, 7.0F, -9933448);
            this.field_43.round(50.0F, var6 + 12.0F, 25.0F, 25.0F, 6.0F, var5.field_5 | 0xFF000000);
         }

         this.field_43
            .text(
               GuiCanvas.fn_8(this.fn_15(var5), 16.0F, 215.0F),
               89.0F,
               var6 + (!this.field_17 && !this.field_18 ? 24 : 15),
               16.0F,
               var7 ? this.field_41 : -855049
            );
         if (this.field_17 || this.field_18) {
            String var9 = this.field_18 ? var5.field_1.substring(0, var5.field_1.length() - 6) : var5.field_1.replace("minecraft:", "");
            this.field_43.text(GuiCanvas.fn_8(var9, 13.0F, 230.0F), 90.0F, var6 + 34.0F, 13.0F, -5525313);
         }

         if (var7) {
            this.field_43.image("check", 309.0F, var6 + 15.0F, 18.0F, 18.0F, this.field_41);
         }

         float var13 = Math.max(var6, 218.0F);
         float var10 = Math.min(this.fn_18(), var6 + 49.0F);
         if (var10 > var13) {
            this.fn_25(36.0F, var13, 304.0F, var10 - var13, () -> this.fn_22(var5));
         }
      }

      this.field_43.resetClip();
      if (this.fn_19() > 0.0F) {
         float var11 = this.fn_18() - 218;
         float var12 = Math.max(26.0F, var11 * var11 / (this.field_22.size() * 54));
         this.field_43.round(347.0F, 218.0F, 4.0F, var11, 2.0F, -14078666);
         this.field_43.round(347.0F, 218.0F + (var11 - var12) * this.field_33 / this.fn_19(), 4.0F, var12, 2.0F, -5525313);
      }

      if (this.field_17 && !this.field_25 && this.field_24 != null) {
         this.field_43.fill(39.0F, 621.0F, 303.0F, 1.0F, -14078666);
         this.fn_26(40.0F, 636.0F, 303.0F, 44.0F, GuiManager.fn_3("Remove selected block", "Bỏ khối đang chọn"), false, this::fn_23);
      }
   }

   void fn_28() {
      this.field_43.text(GuiCanvas.fn_8(this.fn_15(this.field_24), 20.0F, 335.0F), 402.0F, 131.0F, 20.0F, -855049);
      this.fn_26(750.0F, 111.0F, 106.0F, 39.0F, GuiManager.fn_3("Reset", "Mặc định"), false, () -> {
         this.field_24.field_5 = this.field_24.field_4;
         this.fn_3(this.field_24);
      });
      int var1 = fn_5(this.field_38);

      for (int var2 = 0; var2 < 8; var2++) {
         for (int var3 = 0; var3 < 20; var3++) {
            int var4 = GuiCanvas.fn_6(-1, var1, var3 / 20.0F);
            int var5 = GuiCanvas.fn_6(-1, var1, (var3 + 1) / 20.0F);
            float var6 = var2 / 8.0F;
            float var7 = (var2 + 1) / 8.0F;
            this.field_43
               .gradient(
                  402.0F + 454 * var3 / 20.0F,
                  166.0F + 246 * var2 / 8.0F,
                  22.7F,
                  30.75F,
                  GuiCanvas.fn_6(var4, -16777216, var6),
                  GuiCanvas.fn_6(var5, -16777216, var6),
                  GuiCanvas.fn_6(var5, -16777216, var7),
                  GuiCanvas.fn_6(var4, -16777216, var7)
               );
         }
      }

      float var10 = 402.0F + 454.0F * this.field_39;
      float var11 = 166.0F + 246.0F * (1.0F - this.field_40);
      this.field_43.round(var10 - 11.0F, var11 - 11.0F, 22.0F, 22.0F, 11.0F, -15592679);
      this.field_43.round(var10 - 9.0F, var11 - 9.0F, 18.0F, 18.0F, 9.0F, -1);
      this.field_43.round(var10 - 6.0F, var11 - 6.0F, 12.0F, 12.0F, 6.0F, this.field_24.field_5 | 0xFF000000);

      for (int var12 = 0; var12 < 6; var12++) {
         int var14 = fn_5(var12 / 6.0F);
         int var16 = fn_5((var12 + 1) / 6.0F);
         this.field_43.gradient(402.0F + 454 * var12 / 6.0F, 436.0F, 75.666664F, 24.0F, var14, var16, var16, var14);
      }

      float var13 = 402.0F + 454.0F * this.field_38;
      this.field_43.round(var13 - 7.0F, 431.0F, 14.0F, 34.0F, 5.0F, -15921904);
      this.field_43.round(var13 - 5.0F, 433.0F, 10.0F, 30.0F, 4.0F, -1);
      this.field_43.round(var13 - 2.0F, 437.0F, 4.0F, 22.0F, 2.0F, var1);
      this.field_43.text(GuiManager.fn_3("Swatches", "Màu có sẵn"), 402.0F, 499.0F, 18.0F, -855049);
      if (this.field_17 || this.field_18) {
         this.fn_26(679.0F, 479.0F, 177.0F, 40.0F, GuiManager.fn_3("Color all", "Tô tất cả"), false, () -> {
            for (GuiHelper var2x : this.field_20) {
               var2x.field_5 = var2x.field_5 & 0xFF000000 | this.field_24.field_5 & 16777215;
            }

            this.fn_11(GuiManager.fn_3("All colors set", "Đã tô tất cả"));
         });
      }

      for (int var15 = 0; var15 < field_1.length; var15++) {
         int var17 = field_1[var15] | 0xFF000000;
         float var18 = 402 + var15 % 8 * 58;
         float var8 = 531 + var15 / 8 * 59;
         boolean var9 = (this.field_24.field_5 | 0xFF000000) == var17;
         this.field_43.panel(var18, var8, 48.0F, 48.0F, 11.0F, !var9 && !this.fn_24(var18, var8, 48.0F, 48.0F) ? -13025979 : -1, var17);
         if (var9) {
            this.field_43.image("check", var18 + 12.0F, var8 + 12.0F, 24.0F, 24.0F, fn_29(var17));
         }

         this.fn_25(var18, var8, 48.0F, 48.0F, () -> this.fn_8(var17));
      }

      this.field_43.text(GuiManager.fn_3("Drag to adjust shade and hue", "Kéo trên bảng và dải màu để chọn"), 402.0F, 668.0F, 15.0F, -5525313);
   }

   static int fn_29(int var0) {
      return (var0 >> 16 & 0xFF) * 3 + (var0 >> 8 & 0xFF) * 6 + (var0 & 0xFF) > 1440 ? -15133938 : -1;
   }

   int fn_30(String var1, int var2) {
      for (GuiHelper var4 : this.field_20) {
         if (var4.field_1.equals(var1)) {
            return var4.field_5;
         }
      }

      return var2;
   }

   void fn_31(int var1) {
      this.field_43.round(916.0F, 157.0F, 282.0F, 169.0F, 12.0F, -16052716);

      for (int var2 = 0; var2 < 11; var2++) {
         this.field_43.fill(932 + var2 * 25, 163.0F, 1.0F, 156.0F, -15262425);
      }

      for (int var6 = 0; var6 < 6; var6++) {
         this.field_43.fill(922.0F, 179 + var6 * 25, 270.0F, 1.0F, -15262425);
      }

      if (this.field_16 instanceof PlayerESPModule) {
         int var7 = this.fn_30("OutlineColor", var1);
         if (this.field_24.field_1.equals("DamageColor") || this.field_24.field_1.equals("FriendColor")) {
            var7 = var1;
         }

         int var3 = this.fn_30("HealthBarColor", this.field_41);
         int var4 = this.fn_30("HealthBarBackground", -11184811);
         int var5 = this.fn_30("RectFill", var1);
         this.field_43.fill(1008.0F, 177.0F, 97.0F, 129.0F, var5);
         this.field_43.fill(1038.0F, 188.0F, 36.0F, 32.0F, -5472154);
         this.field_43.fill(1038.0F, 188.0F, 36.0F, 8.0F, -12111316);
         this.field_43.fill(1038.0F, 196.0F, 6.0F, 6.0F, -12111316);
         this.field_43.fill(1068.0F, 196.0F, 6.0F, 6.0F, -12111316);
         this.field_43.fill(1044.0F, 204.0F, 6.0F, 5.0F, -15327958);
         this.field_43.fill(1062.0F, 204.0F, 6.0F, 5.0F, -15327958);
         this.field_43.fill(1050.0F, 214.0F, 12.0F, 4.0F, -8236735);
         this.field_43.fill(1023.0F, 220.0F, 66.0F, 20.0F, -12950917);
         this.field_43.fill(1023.0F, 240.0F, 15.0F, 20.0F, -5472154);
         this.field_43.fill(1074.0F, 240.0F, 15.0F, 20.0F, -5472154);
         this.field_43.fill(1038.0F, 220.0F, 36.0F, 41.0F, -11697769);
         this.field_43.fill(1038.0F, 261.0F, 17.0F, 31.0F, -14141352);
         this.field_43.fill(1057.0F, 261.0F, 17.0F, 31.0F, -13351577);
         this.field_43.fill(1038.0F, 288.0F, 17.0F, 7.0F, -14933453);
         this.field_43.fill(1057.0F, 288.0F, 17.0F, 7.0F, -14933453);
         this.field_43.fill(1008.0F, 177.0F, 97.0F, 3.0F, var7);
         this.field_43.fill(1008.0F, 303.0F, 97.0F, 3.0F, var7);
         this.field_43.fill(1008.0F, 177.0F, 3.0F, 129.0F, var7);
         this.field_43.fill(1102.0F, 177.0F, 3.0F, 129.0F, var7);
         this.field_43.fill(993.0F, 177.0F, 9.0F, 129.0F, var4);
         this.field_43.fill(993.0F, 208.0F, 9.0F, 98.0F, var3);
         if (this.field_24.field_1.equals("TracerColor")) {
            this.field_43.stroke(1171.0F, 313.0F, 1057.0F, 304.0F, 3.0F, var1);
         }
      } else {
         int var8 = -15789287;
         int var9 = this.field_18 ? -6398423 : -12299926;
         this.field_43.fill(995.0F, 207.0F, 89.0F, 93.0F, var9);
         this.field_43.triangle(995.0F, 207.0F, 1084.0F, 207.0F, 1119.0F, 183.0F, GuiCanvas.fn_6(var9, -1, 0.31F));
         this.field_43.triangle(995.0F, 207.0F, 1030.0F, 183.0F, 1119.0F, 183.0F, GuiCanvas.fn_6(var9, -1, 0.31F));
         this.field_43.triangle(1084.0F, 207.0F, 1119.0F, 183.0F, 1119.0F, 276.0F, GuiCanvas.fn_6(var9, var8, 0.46F));
         this.field_43.triangle(1084.0F, 207.0F, 1119.0F, 276.0F, 1084.0F, 300.0F, GuiCanvas.fn_6(var9, var8, 0.46F));
         if (this.field_18) {
            this.field_43.fill(997.0F, 231.0F, 88.0F, 6.0F, var8);
            this.field_43.stroke(1084.0F, 234.0F, 1119.0F, 210.0F, 5.0F, var8);
            this.field_43.fill(1030.0F, 224.0F, 18.0F, 26.0F, var8);
            this.field_43.fill(1033.0F, 226.0F, 12.0F, 21.0F, -4933952);
            this.field_43.fill(1033.0F, 226.0F, 12.0F, 5.0F, -1446918);
         } else {
            for (int var10 = 0; var10 < 23; var10++) {
               this.field_43
                  .fill(
                     1001 + var10 * 31 % 67,
                     213 + var10 * 19 % 70,
                     10.0F,
                     9.0F,
                     var10 % 3 == 0 ? GuiCanvas.fn_6(var9, var1, 0.63F) : (var10 % 2 == 0 ? -13550771 : -11114876)
                  );
            }
         }

         int var11 = GuiCanvas.fn_5(var1, Math.max(30, var1 >>> 24));
         this.field_43.fill(995.0F, 206.0F, 90.0F, 3.0F, var11);
         this.field_43.fill(995.0F, 298.0F, 90.0F, 3.0F, var11);
         this.field_43.fill(994.0F, 206.0F, 3.0F, 95.0F, var11);
         this.field_43.fill(1083.0F, 206.0F, 3.0F, 95.0F, var11);
         this.field_43.stroke(995.0F, 207.0F, 1030.0F, 183.0F, 3.0F, var11);
         this.field_43.stroke(1084.0F, 207.0F, 1119.0F, 183.0F, 3.0F, var11);
         this.field_43.stroke(1084.0F, 300.0F, 1119.0F, 276.0F, 3.0F, var11);
         this.field_43.fill(1030.0F, 182.0F, 91.0F, 3.0F, var11);
         this.field_43.fill(1118.0F, 182.0F, 3.0F, 95.0F, var11);
      }
   }

   void fn_32() {
      int var1 = this.field_24.field_5;
      this.field_43.text(GuiManager.fn_3("Preview", "Xem trước"), 917.0F, 131.0F, 20.0F, -855049);
      this.field_43.image("visual", 1166.0F, 118.0F, 28.0F, 28.0F, -5525313);
      this.fn_31(var1);
      int var2 = this.field_24.field_3 | 0xFF000000;
      int var3 = var1 | 0xFF000000;
      this.field_43.round(916.0F, 341.0F, 136.0F, 46.0F, 9.0F, var2);
      this.field_43.center(GuiManager.fn_3("Original", "Màu gốc"), 984.0F, 364.0F, 16.0F, fn_29(var2));
      this.fn_25(916.0F, 341.0F, 136.0F, 46.0F, () -> {
         this.field_24.field_5 = this.field_24.field_3;
         this.fn_3(this.field_24);
      });
      this.field_43.round(1062.0F, 341.0F, 136.0F, 46.0F, 9.0F, var3);
      this.field_43.center(GuiManager.fn_3("New", "Màu mới"), 1130.0F, 364.0F, 16.0F, fn_29(var3));
      this.field_43.panel(916.0F, 404.0F, 170.0F, 48.0F, 9.0F, this.field_27 == NONEHEXEnum.HEX ? this.field_41 : -14078666, -16118767);
      String var4 = this.field_27 == NONEHEXEnum.HEX ? "#" + this.field_31 + (this.field_26 ? "" : "|") : fn_7(var1);
      if (this.field_27 == NONEHEXEnum.HEX && this.field_26) {
         this.field_43.round(929.0F, 414.0F, 141.0F, 28.0F, 4.0F, -11975881);
      }

      this.field_43.center(var4, 1001.0F, 428.0F, 18.0F, -855049);
      this.fn_25(916.0F, 404.0F, 170.0F, 48.0F, this::fn_12);
      this.fn_26(1096.0F, 404.0F, 102.0F, 48.0F, GuiManager.fn_3("Copy", "Sao chép"), false, () -> {
         MinecraftClient.getInstance().keyboard.setClipboard(fn_7(this.field_24.field_5));
         this.fn_11(GuiManager.fn_3("Copied", "Đã sao chép"));
      });

      for (int var5 = 0; var5 < (this.fn_10() ? 4 : 3); var5++) {
         int var6 = var5 == 3 ? 24 : 16 - var5 * 8;
         int var7 = var1 >>> var6 & 0xFF;
         int var8 = var1 & ~(255 << var6) | 0xFF000000;
         int var9 = 491 + var5 * 55;
         int var10 = var5 == 3 ? -14408401 : var8;
         int var11 = var5 == 3 ? var3 : var8 | 255 << var6;
         this.field_43
            .text(String.valueOf("RGBA".charAt(var5)), 919.0F, var9, 17.0F, var5 == 0 ? -35710 : (var5 == 1 ? -11083879 : (var5 == 2 ? -9979649 : -5525313)));
         this.field_43.gradient(947.0F, var9 - 6, 193.0F, 12.0F, var10, var11, var11, var10);
         float var12 = 947.0F + 193 * var7 / 255.0F;
         this.field_43.round(var12 - 9.0F, var9 - 10, 18.0F, 20.0F, 6.0F, -16250867);
         this.field_43.round(var12 - 7.0F, var9 - 8, 14.0F, 16.0F, 5.0F, -1);
         this.field_43.right(Integer.toString(var7), 1194.0F, var9, 17.0F, -855049);
      }

      if (!this.fn_10()) {
         this.field_43.center(GuiManager.fn_3("Tap HEX to edit", "Chạm mã HEX để nhập"), 1057.0F, 659.0F, 15.0F, -5525313);
      }
   }

   void fn_33(float var1, float var2) {
      if (this.field_24 != null) {
         switch (this.field_28) {
            case SV:
               this.field_39 = fn_6((var1 - 402.0F) / 454.0F);
               this.field_40 = 1.0F - fn_6((var2 - 166.0F) / 246.0F);
               this.fn_9();
               break;
            case HUE:
               this.field_38 = fn_6((var1 - 402.0F) / 454.0F);
               this.fn_9();
               break;
            case RED:
            case GREEN:
            case BLUE:
            case ALPHA:
               int var3 = switch (this.field_28) {
                  case RED -> 16;
                  case GREEN -> 8;
                  case BLUE -> 0;
                  default -> 24;
               };
               int var4 = Math.round(255.0F * fn_6((var1 - 947.0F) / 193.0F));
               this.field_24.field_5 = this.field_24.field_5 & ~(255 << var3) | var4 << var3;
               this.fn_3(this.field_24);
         }
      }
   }

   void fn_34(float var1) {
      float var2 = this.fn_18() - 218;
      float var3 = Math.max(26.0F, var2 * var2 / Math.max(1, this.field_22.size() * 54));
      this.field_33 = fn_6((var1 - 218.0F - var3 / 2.0F) / (var2 - var3)) * this.fn_19();
   }

   void down(float var1, float var2, int var3) {
      this.field_29 = null;
      this.field_28 = NONESVEnum.NONE;
      if (var3 == 0) {
         if (var1 >= 928.0F && var1 < 1037.0F && var2 >= 24.0F && var2 < 72.0F) {
            this.field_19.accept(false);
         } else if (this.fn_13()) {
            this.field_27 = NONEHEXEnum.NONE;
            this.field_26 = false;
            this.field_36 = var2;
            this.field_37 = this.field_33;
            if (var2 >= 218.0F && var2 < this.fn_18() && var1 >= 35.0F && var1 <= 361.0F) {
               if (var1 > 338.0F && this.fn_19() > 0.0F) {
                  this.field_28 = NONESVEnum.BAR;
                  this.fn_34(var2);
                  return;
               }

               this.field_28 = NONESVEnum.LIST;
            }

            if (this.field_24 != null) {
               if (var1 >= 395.0F && var1 <= 863.0F) {
                  if (var2 >= 159.0F && var2 <= 419.0F) {
                     this.field_28 = NONESVEnum.SV;
                  }

                  if (var2 >= 426.0F && var2 <= 470.0F) {
                     this.field_28 = NONESVEnum.HUE;
                  }
               }

               if (var1 >= 935.0F && var1 <= 1154.0F) {
                  int var4 = Math.round((var2 - 491.0F) / 55.0F);
                  if (var4 >= 0 && var4 < (this.fn_10() ? 4 : 3) && Math.abs(var2 - (491 + 55 * var4)) < 24.0F) {
                     this.field_28 = NONESVEnum.values()[NONESVEnum.RED.ordinal() + var4];
                  }
               }

               if (this.field_28 != NONESVEnum.NONE && this.field_28 != NONESVEnum.LIST) {
                  this.fn_33(var1, var2);
                  return;
               }
            }

            for (int var5 = this.field_23.size() - 1; var5 >= 0; var5--) {
               if (this.field_23.get(var5).contains(var1, var2)) {
                  this.field_29 = this.field_23.get(var5);
                  break;
               }
            }
         }
      }
   }

   void move(float var1, float var2) {
      if (this.field_28 == NONESVEnum.LIST) {
         if (Math.abs(var2 - this.field_36) > 6.0F) {
            this.field_29 = null;
         }

         if (this.field_29 == null) {
            this.field_33 = Math.clamp(this.field_37 + this.field_36 - var2, 0.0F, this.fn_19());
         }
      } else if (this.field_28 == NONESVEnum.BAR) {
         this.fn_34(var2);
      } else {
         this.fn_33(var1, var2);
      }
   }

   void up(float var1, float var2) {
      XYWRecord_3 var3 = this.field_29;
      this.field_29 = null;
      if (this.field_28 != NONESVEnum.LIST && this.field_28 != NONESVEnum.BAR) {
         this.fn_33(var1, var2);
      }

      this.field_28 = NONESVEnum.NONE;
      if (var3 != null && var3.contains(var1, var2)) {
         GuiManager.fn_9();
         var3.action().run();
      }
   }

   void wheel(double var1) {
      this.field_33 = Math.clamp(this.field_33 - (float)var1 * 54.0F, 0.0F, this.fn_19());
      this.field_29 = null;
   }

   void typed(char var1) {
      if (!Character.isISOControl(var1)) {
         if (this.field_27 == NONEHEXEnum.SEARCH && this.field_30.length() < 80) {
            this.field_30 = this.field_30 + var1;
            this.fn_20(false);
         } else if (this.field_27 == NONEHEXEnum.HEX && "0123456789ABCDEFabcdef".indexOf(var1) >= 0) {
            if (this.field_26) {
               this.field_31 = "";
               this.field_26 = false;
            }

            if (this.field_31.length() < (this.fn_10() ? 8 : 6)) {
               this.field_31 = this.field_31 + Character.toUpperCase(var1);
            }
         }
      }
   }

   void key(int var1, int var2) {
      boolean var3 = (var2 & 10) != 0;
      if (var1 == 256) {
         if (this.field_27 != NONEHEXEnum.NONE) {
            this.field_27 = NONEHEXEnum.NONE;
         } else {
            if (this.field_25 && this.field_24 != null) {
               this.fn_21(false);
            } else {
               this.field_19.accept(false);
            }
         }
      } else if (var3 && var1 == 70) {
         if (this.fn_13()) {
            this.field_27 = NONEHEXEnum.SEARCH;
         }
      } else if (var3 && var1 == 65 && this.field_27 == NONEHEXEnum.HEX) {
         this.field_26 = true;
      } else if (var3 && var1 == 67 && this.field_24 != null) {
         MinecraftClient.getInstance().keyboard.setClipboard(fn_7(this.field_24.field_5));
         this.fn_11(GuiManager.fn_3("Copied", "Đã sao chép"));
      } else if (var3 && var1 == 86) {
         String var4 = MinecraftClient.getInstance().keyboard.getClipboard().trim();
         if (this.field_27 == NONEHEXEnum.SEARCH) {
            this.field_30 = var4.substring(0, Math.min(80, var4.length()));
            this.fn_20(false);
         } else if (this.field_24 != null) {
            String var5 = var4.replaceFirst("^#", "").toUpperCase(Locale.ROOT);
            if (!var5.matches("[0-9A-F]{6}") && (!this.fn_10() || !var5.matches("[0-9A-F]{8}"))) {
               this.fn_11(GuiManager.fn_3("Invalid HEX value", "Mã HEX không hợp lệ"));
            } else {
               this.field_27 = NONEHEXEnum.HEX;
               this.field_31 = var5;
               this.fn_13();
            }
         }
      } else {
         if (var1 == 259 || var1 == 261) {
            if (this.field_27 == NONEHEXEnum.HEX) {
               this.field_31 = !this.field_26 && !this.field_31.isEmpty() ? this.field_31.substring(0, this.field_31.length() - 1) : "";
               this.field_26 = false;
            }

            if (this.field_27 == NONEHEXEnum.SEARCH && !this.field_30.isEmpty()) {
               this.field_30 = this.field_30.substring(0, this.field_30.offsetByCodePoints(this.field_30.length(), -1));
               this.fn_20(false);
            }
         }

         if (var1 == 257 || var1 == 335) {
            if (this.field_27 == NONEHEXEnum.HEX) {
               this.fn_13();
            } else if (this.field_27 == NONEHEXEnum.SEARCH) {
               if (!this.field_22.isEmpty()) {
                  this.fn_22(this.field_22.getFirst());
               }

               this.field_27 = NONEHEXEnum.NONE;
            } else {
               this.fn_2();
            }
         }
      }
   }
}
