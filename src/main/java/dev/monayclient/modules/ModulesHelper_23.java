package dev.monayclient.modules;

import dev.monayclient.MonayClient;
import dev.monayclient.gui.GuiManager;
import dev.monayclient.module.Module;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public final class ModulesHelper_23 {
   static final Map<String, String> field_1 = new LinkedHashMap<>();

   ModulesHelper_23() {
   }

   public static String fn_1(Module var0) {
      return field_1.getOrDefault(var0.name(), "");
   }

   public static List<Module> fn_2() {
      Collection<Module> var0 = MonayClient.MODULES.all();
      HashMap<String, Module> var1 = new HashMap<>();

      for (Module var3 : var0) {
         var1.put(var3.name(), var3);
      }

      return field_1.keySet().stream().map(var1::get).filter(Objects::nonNull).toList();
   }

   public static String fn_3(String var0) {
      return switch (var0) {
         case "DqrHUD" -> GuiManager.fn_3("Show FPS, ping, position, armor and active modules.", "FPS, ping, tọa độ, giáp và danh sách đang bật.");
         case "NoBounce" -> GuiManager.fn_3("Remove the hotbar pickup bounce.", "Tắt hoạt ảnh nảy vật phẩm trên thanh nhanh.");
         case "Prevent" -> GuiManager.fn_3("Block extra glowstone on charged anchors. Sneak to override.", "Chặn nạp nhầm vào neo đã có điện. Cúi để bỏ qua.");
         case "DqrESP" -> GuiManager.fn_3(
            "Outline nearby players and dropped items with optional tracers.", "Viền người chơi và đồ rơi trong tầm, có đường nối."
         );
         case "AutoTotemHit" -> GuiManager.fn_3("Strike a visible opponent after a totem pop.", "Đánh mục tiêu vừa nổ vật tổ trong tầm và tầm nhìn.");
         case "Macro198" -> GuiManager.fn_3(
            "Hold use on a top face to set an obsidian base, place a crystal and break it.", "Giữ Dùng trên mặt trên để đặt hắc diện thạch, pha lê rồi phá."
         );
         case "LootYeeter" -> GuiManager.fn_3(
            "Open inventory and hold left Alt to drop surplus totems or pearls.", "Mở túi, giữ Alt trái để thả vật tổ và ngọc dư theo số giữ lại."
         );
         case "Glow" -> GuiManager.fn_3("Give nearby entities a local glowing outline.", "Hiện viền phát sáng cục bộ cho thực thể gần bạn.");
         case "QuickStrike" -> GuiManager.fn_3("Switch to a mace for a falling strike at the crosshair.", "Chọn chùy khi rơi, đánh mục tiêu dưới tâm ngắm.");
         case "WalksyOptimizer" -> GuiManager.fn_3(
            "Hold use with a crystal to replace it on the cleared base.", "Giữ Dùng khi cầm pha lê trên đế để đặt lại sau khi phá."
         );
         case "AnchorMacroV2" -> GuiManager.fn_3(
            "Hold use to set and charge an anchor with an optional detonation slot.", "Giữ Dùng để đặt và nạp neo, có thể chọn ô kích nổ."
         );
         case "AutoNethPot" -> GuiManager.fn_3(
            "Throw healing splashes at low health and refill an empty hotbar slot.", "Ném thuốc hồi máu xuống chân theo đợt khi yếu, tự bù ô trống."
         );
         case "StunSlam" -> GuiManager.fn_3(
            "While falling, break a shield with an axe then swap to a mace.", "Khi đang rơi, dùng rìu phá khiên rồi chuyển sang chùy."
         );
         case "Radium" -> GuiManager.fn_3(
            "Animate two menu accents and a compact status indicator.", "Đổi hai màu nhấn của menu theo nhịp và chỉnh bảng thông báo."
         );
         case "CrateBuyer" -> GuiManager.fn_3(
            "Check the open crate for the configured item and price.", "Tìm món trong cửa sổ Crate đang mở theo giá tối đa mỗi lô."
         );
         case "SilentHomeSetter" -> GuiManager.fn_3("Set one named home on the configured server.", "Bật để gửi một lệnh đặt nhà trên máy chủ đã chọn.");
         case "AhSell" -> GuiManager.fn_3(
            "List one stack of the selected item at the configured price.", "Đăng bán một chồng đang cầm theo đúng loại và giá đã nhập."
         );
         case "SpawnerDropper" -> GuiManager.fn_3(
            "Hold left Alt inside spawner storage to drop the selected stack.", "Giữ Alt trái trong kho lồng quái để thả chồng đã chọn."
         );
         case "AutoBoneOrder" -> GuiManager.fn_3(
            "Open bone orders, select one and deposit bones in the delivery screen.", "Mở đơn xương, chọn đơn và chuyển xương vào màn giao hàng."
         );
         case "AutoTreeFarmer" -> GuiManager.fn_3(
            "Mark a 2×2 soil patch with a sapling, plant, fertilize and harvest reachable spruce logs.",
            "Chọn đất 2×2 bằng cây non, tự trồng, bón và chặt thân vân sam trong tầm."
         );
         case "SafeCart" -> GuiManager.fn_3("Hold use to place rail, TNT cart and log cover.", "Giữ Dùng để đặt đường ray, xe TNT và khối gỗ chắn.");
         case "AntiAFK" -> GuiManager.fn_3("Jump at intervals while idle on level ground.", "Nhảy định kỳ khi đứng yên trên nền phẳng.");
         case "AuctionSniper" -> GuiManager.fn_3(
            "Find the lowest matching listing on the current auction page.", "Tìm lô rẻ nhất đúng loại và giá trần ở trang chợ hiện tại."
         );
         case "CartTrap" -> GuiManager.fn_3("Hold use to place a rail, TNT cart and a nearby cobweb.", "Giữ Dùng để đặt ray, xe TNT rồi mạng nhện bên cạnh.");
         case "LegitTridentFly" -> GuiManager.fn_3(
            "Select and charge Riptide while wet with a durability cutoff.", "Chọn đinh ba Sóng dữ và lướt liên tiếp khi ướt, kiểm tra độ bền."
         );
         case "AutoLava" -> GuiManager.fn_3("Hold use to pour lava at the feet of a targeted player.", "Giữ Dùng để đặt dung nham ở chân mục tiêu đang ngắm.");
         case "FakeScoreboard" -> GuiManager.fn_3("Replace the local sidebar with custom lines.", "Thay bảng điểm trên máy bằng các dòng tùy chỉnh.");
         case "ShopBuyer" -> GuiManager.fn_3(
            "Open the shop and find the selected item below the price cap.", "Mở cửa hàng và dò vật phẩm theo giá tối đa, không tự xác nhận."
         );
         case "AutoSell" -> GuiManager.fn_3(
            "Open the sell screen and move a limited number of matching stacks.", "Mở cửa sổ bán rồi chuyển số chồng đúng loại đã chọn."
         );
         case "HideScoreboard" -> GuiManager.fn_3("Hide the sidebar scoreboard.", "Ẩn bảng điểm bên phải màn hình.");
         case "AutoShulker" -> GuiManager.fn_3(
            "Filter boxes or shells by seller and price, or list a held stack.", "Lọc hộp hoặc vỏ shulker theo người bán và giá, hỗ trợ đăng bán."
         );
         case "AutoReconnect" -> GuiManager.fn_3(
            "Retry a dropped connection with a limit. Leave the screen to cancel.", "Kết nối lại có giới hạn sau mất mạng. Rời màn hình để hủy."
         );
         default -> "";
      };
   }

   public static String fn_4(String var0) {
      return switch (var0) {
         case "DqrHUD" -> "HUD";
         case "NoBounce" -> "No Bounce";
         case "Prevent" -> "Prevent";
         case "DqrESP" -> "ESP";
         case "AutoTotemHit" -> "Auto Totem Hit";
         case "Macro198" -> "Macro 198";
         case "LootYeeter" -> "Loot Yeeter";
         case "Glow" -> "Glow";
         case "QuickStrike" -> "Quick Strike";
         case "WalksyOptimizer" -> "Walksy Optimizer";
         case "AnchorMacroV2" -> "Anchor Macro V2";
         case "AutoNethPot" -> "Auto Neth Pot";
         case "StunSlam" -> "Stun Slam";
         case "Radium" -> "Radium";
         case "CrateBuyer" -> "Crate Buyer";
         case "SilentHomeSetter" -> "Silent Home Setter";
         case "AhSell" -> "Ah Sell";
         case "SpawnerDropper" -> "Spawner Dropper";
         case "AutoBoneOrder" -> "Auto Bone Order";
         case "AutoTreeFarmer" -> "Auto Tree Farmer";
         case "SafeCart" -> "Safe Cart";
         case "AntiAFK" -> "Anti AFK";
         case "AuctionSniper" -> "Auction Sniper";
         case "CartTrap" -> "Cart Trap";
         case "LegitTridentFly" -> "Legit Trident Fly";
         case "AutoLava" -> "Auto Lava";
         case "FakeScoreboard" -> "Fake Scoreboard";
         case "ShopBuyer" -> "Shop Buyer";
         case "AutoSell" -> "Auto Sell";
         case "HideScoreboard" -> "Hide Scoreboard";
         case "AutoShulker" -> "Auto Shulker";
         case "AutoReconnect" -> "Auto Reconnect";
         default -> GuiManager.fn_5(var0);
      };
   }

   static {
      field_1.put("DqrHUD", "dqrkis hud HUD");
      field_1.put("NoBounce", "dqrkis no bounce No Bounce");
      field_1.put("Prevent", "dqrkis prevent");
      field_1.put("DqrESP", "dqrkis esp");
      field_1.put("AutoTotemHit", "dqrkis auto totem hit");
      field_1.put("Macro198", "dqrkis macro 198");
      field_1.put("LootYeeter", "dqrkis loot yeeter");
      field_1.put("Glow", "dqrkis glow");
      field_1.put("QuickStrike", "dqrkis quick strike");
      field_1.put("WalksyOptimizer", "dqrkis walksy optimizer");
      field_1.put("AnchorMacroV2", "dqrkis anchor macro v2");
      field_1.put("AutoNethPot", "dqrkis auto neth pot");
      field_1.put("StunSlam", "dqrkis stun slam");
      field_1.put("Radium", "dqrkis Radium");
      field_1.put("CrateBuyer", "dqrkis CrateBuyer");
      field_1.put("SilentHomeSetter", "dqrkis SilentHomeSetter");
      field_1.put("AhSell", "dqrkis AhSell");
      field_1.put("SpawnerDropper", "dqrkis SpawnerDropper");
      field_1.put("AutoBoneOrder", "dqrkis AutoBoneOrder");
      field_1.put("AutoTreeFarmer", "dqrkis AutoTreeFarmer");
      field_1.put("SafeCart", "dqrkis Safe Cart");
      field_1.put("AntiAFK", "dqrkis AntiAFK");
      field_1.put("AuctionSniper", "dqrkis AuctionSniper");
      field_1.put("CartTrap", "dqrkis Cart Trap");
      field_1.put("LegitTridentFly", "dqrkis LegitTridentFly");
      field_1.put("AutoLava", "dqrkis Auto Lava");
      field_1.put("FakeScoreboard", "dqrkis FakeScoreboard");
      field_1.put("ShopBuyer", "dqrkis ShopBuyer");
      field_1.put("AutoSell", "dqrkis AutoSell");
      field_1.put("HideScoreboard", "dqrkis HideScoreboard");
      field_1.put("AutoShulker", "dqrkis AutoShulker");
      field_1.put("AutoReconnect", "dqrkis AutoReconnect");
      field_1.put("AnchorMacroV1", "dqrkis anchor macro");
      field_1.put("AutoDhand", "dqrkis auto double hand");
      field_1.put("HoverTotem", "dqrkis hover totem");
      field_1.put("InventoryTotemV1", "dqrkis auto inventory totem");
      field_1.put("SafeAnchorV1", "dqrkis safe anchor SafeAnchor");
      field_1.put("AutoShieldDisabler", "dqrkis shield disabler");
      field_1.put("AutoMace", "dqrkis auto mace");
      field_1.put("DoubleAnchor", "dqrkis double anchor double anchor");
      field_1.put("Freecam", "dqrkis fc");
      field_1.put("AutoCrystal", "dqrkis auto crystal");
      field_1.put("AutoHitCrystal", "dqrkis auto hit crystal");
      field_1.put("Hitboxes", "dqrkis hitboxes");
      field_1.put("PotionRefill", "dqrkis auto pot refill auto pot refill");
      field_1.put("TriggerBot", "dqrkis trigger bot");
      field_1.put("NameTags", "dqrkis nametags Nametags");
      field_1.put("AntiWeb", "dqrkis anti web anti web");
      field_1.put("AutoWeb", "dqrkis auto web auto web");
      field_1.put("FastPlace", "dqrkis fast place");
      field_1.put("KeyPearl", "dqrkis key pearl");
      field_1.put("AutoJumpReset", "dqrkis auto jump reset");
      field_1.put("MaceSwap", "dqrkis mace swap");
      field_1.put("AutoPot", "dqrkis auto pot");
      field_1.put("TotemGuard", "dqrkis totem offhand");
      field_1.put("AutoXP", "dqrkis bottle throw");
      field_1.put("AutoDTap", "dqrkis auto dtap");
      field_1.put("Sprint", "dqrkis sprint");
      field_1.put("AimAssist", "dqrkis aim assist");
      field_1.put("AutoHitCrystalV2", "dqrkis Auto Hit Crystal");
      field_1.put("SpawnerProtect", "dqrkis SpawnerProtect");
      field_1.put("AutoCart", "dqrkis Auto Cart");
      field_1.put("LightFinder", "dqrkis LightFinder");
      field_1.put("RtpBaseFinder", "dqrkis RTPBaseFinder");
      field_1.put("TunnelBaseFinder", "dqrkis TunnelBaseFinder");
      field_1.put("AntiTrap", "dqrkis AntiTrap");
      field_1.put("NameProtect", "dqrkis NameHider");
   }
}
