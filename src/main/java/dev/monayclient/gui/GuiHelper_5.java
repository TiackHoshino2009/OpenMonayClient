package dev.monayclient.gui;

import dev.monayclient.module.Module;
import dev.monayclient.modules.ActivateKeyGroup;
import dev.monayclient.modules.AutoBaseMineModule;
import dev.monayclient.modules.AutoBuildModule;
import dev.monayclient.modules.AutoToolModule;
import dev.monayclient.modules.AutoTridentModule;
import dev.monayclient.modules.CheckTabGroup;
import dev.monayclient.modules.FreecamModule;
import dev.monayclient.modules.KeyPearlModule;
import dev.monayclient.modules.ModelPresetGroup;
import dev.monayclient.modules.ModulesHelper_34;
import dev.monayclient.modules.PlayerESPModule;
import dev.monayclient.modules.PvPOverlayModule;
import dev.monayclient.modules.RangeGroup;
import dev.monayclient.modules.SpawnerESPModule;
import dev.monayclient.modules.WatermarkGroup;
import dev.monayclient.scan.SusChunkFinderModule;
import java.util.Locale;

final class GuiHelper_5 {
   static String fn_1(Module var0, String var1) {
      if (var1.equals("DragonFlight")) {
         return GuiManager.fn_3("Flying dragon", "Hiệu ứng rồng bay");
      }

      if (var1.equals("XPInterval")) {
         return GuiManager.fn_3("Interval (ticks)", "Nhịp ném (tick)");
      }

      if (var1.equals("ComboOnHit")) {
         return GuiManager.fn_3("Allow combo after hit", "Cho phép combo sau đòn đánh");
      }

      if (var0.name().equals("MZSusChunkFinder") && var1.equals("ChunkColor")) {
         return GuiManager.fn_3("Amethyst color", "Màu cụm thạch anh tím");
      }

      if (!GuiManager.field_16) {
         return GuiManager.fn_5(var1);
      }

      if (var0.name().equals("PreCheck") && var1.equals("CheckCrystal")) {
         return "Yêu cầu có pha lê";
      }

      if (var0.name().equals("PotionRefill")) {
         if (var1.equals("HoverOnly")) {
            return "Chỉ lấy thuốc dưới con trỏ";
         }

         if (var1.equals("PotionSlot")) {
            return "Ô bù thuốc (0 tự tìm)";
         }
      }

      if (var0 instanceof WatermarkGroup) {
         String var2 = switch (var1) {
            case "ActionDelay" -> "Khoảng chờ mỗi bước (tick)";
            case "AddCover" -> "Đặt khối chắn";
            case "AskPrice" -> "Giá bán cả chồng";
            case "BoardLines" -> "Nội dung (ngăn dòng bằng |)";
            case "BoardTitle" -> "Tên bảng điểm";
            case "BoneMeal" -> "Dùng bột xương";
            case "BoneOnly" -> "Chỉ lấy xương";
            case "BreakCrystal" -> "Phá pha lê sau khi đặt";
            case "BuyOne" -> "Bấm mua một lô";
            case "Coordinates" -> "Hiện tọa độ";
            case "CrystalsOnly" -> "Chỉ áp dụng cho pha lê";
            case "CycleSeconds" -> "Chu kỳ đổi màu (giây)";
            case "DepositBones" -> "Chuyển xương vào đơn";
            case "Detonate" -> "Kích nổ sau khi nạp";
            case "DurabilityCutoff" -> "Dừng ở mức độ bền";
            case "FirstColor" -> "Màu thứ nhất";
            case "GuiOpacity" -> "Độ đậm nền (%)";
            case "Harvest" -> "Chặt thân cây";
            case "HealthBar" -> "Thanh máu";
            case "HomeSlot" -> "Tên điểm nhà";
            case "HotbarRefill" -> "Bù ô trống trên thanh nhanh";
            case "HudColor" -> "Màu thông tin";
            case "IdleSeconds" -> "Thời gian đứng yên (giây)";
            case "ItemColor" -> "Màu vật phẩm";
            case "Items" -> "Vật phẩm rơi";
            case "KeepPearls" -> "Giữ lại số ngọc";
            case "KeepTotems" -> "Giữ lại số vật tổ";
            case "Latency" -> "Hiện độ trễ";
            case "ListLimit" -> "Số dòng tối đa";
            case "Mobs" -> "Quái và sinh vật";
            case "ModuleList" -> "Danh sách đang bật";
            case "Notifier" -> "Hiện số mô-đun đang bật";
            case "OrderName" -> "Tên đơn";
            case "PlayersOnly" -> "Chỉ người chơi";
            case "PopWindow" -> "Thời hạn sau khi vỡ vật tổ (tick)";
            case "PotCount" -> "Số bình mỗi lần";
            case "RecoverTicks" -> "Chờ thu dung nham (0 tắt)";
            case "Refill" -> "Tự bù thuốc";
            case "RefillSlot" -> "Ô bù thuốc";
            case "RequireSword" -> "Cần kiếm";
            case "RetryLimit" -> "Số lần thử lại";
            case "RetrySeconds" -> "Thời gian chờ (giây)";
            case "SecondColor" -> "Màu thứ hai";
            case "Seller" -> "Tên người bán (có thể bỏ trống)";
            case "ShulkerMode" -> "Chế độ mua bán";
            case "StackLimit" -> "Số chồng tối đa";
            case "SwapBack" -> "Trả về ô đã chọn";
            case "TitleColor" -> "Màu tiêu đề";
            case "TotemFirst" -> "Thả vật tổ trước";
            case "TradeItem" -> "Mã vật phẩm";
            case "Watermark" -> "Hiện tên và FPS";
            case "ArmorStrip" -> "Dãy trang bị";
            case "Tracers" -> "Đường chỉ";
            case "BoxColor" -> "Màu khung";
            case "MinFall" -> "Độ cao rơi tối thiểu";
            case "ChargeTicks" -> "Thời gian giữ (tick)";
            case "RiptideDelay" -> "Chờ giữa hai lần lướt (tick)";
            case "ExplodeSlot" -> "Ô kích nổ";
            case "Health" -> "Ngưỡng máu";
            case "Players" -> "Người chơi";
            case "Distance" -> "Hiện khoảng cách";
            default -> null;
         };
         if (var2 != null) {
            return var2;
         }
      }
      String var5 = switch (var1) {
         case "WorkRadius" -> "Bán kính đặt (khối)";
         case "ChestDelay" -> "Chờ khi lấy đồ (tick)";
         case "MarketServer" -> "Địa chỉ máy chủ cho phép";
         case "ListingLimit" -> "Giá cả lô tối đa (0 chỉ xem)";
         case "MissingOnly" -> "Chỉ hiện vật liệu còn thiếu";
         case "GroupBases" -> "Giữ chunk mạnh nhất mỗi cụm";
         case "BaseContainers" -> "Đếm kho trong Base Finder";
         case "IgnoreLocalRadius" -> "Bỏ qua thay đổi gần mình";
         case "BaseChanges" -> "Khối thay đổi từ xa";
         case "FindRooms" -> "Phòng kín";
         case "FindVillagers" -> "Dân làng";
         case "ArrowTap" -> "Cầm vật tổ trước khi bù";
         case "ArrowKeepTwo" -> "Dừng khi còn tối đa 2 vật tổ";
         case "RefillHighlight" -> "Tô sáng ô sắp lấy";
         case "CheckTab" -> "Kiểm tra danh sách Tab";
         case "CheckUUID" -> "Kiểm tra UUID rỗng";
         case "SpawnGrace" -> "Chờ sau khi xuất hiện (tick)";
         case "MinHealthCheck" -> "Yêu cầu đủ máu";
         case "JitterStrength" -> "Độ rung camera";
         case "Decay" -> "Mức rung giữ lại";
         case "OnAny" -> "Mọi lần dùng khối hoặc đánh";
         case "OnCrystal" -> "Khi dùng pha lê";
         case "OnAnchor" -> "Khi dùng neo";
         case "TrackingSpeed" -> "Tốc độ chuột gần mục tiêu (%)";
         case "OnlyMoving" -> "Chỉ khi di chuyển";
         case "ArmorOnly" -> "Chỉ mục tiêu có giáp";
         case "ObsidianOnly" -> "Chỉ hắc diện thạch";
         case "ToCrystal" -> "Chọn pha lê sau khi đặt";
         case "UseTNTCart" -> "Dùng xe TNT";
         case "AlsoButtons" -> "Thêm nút và cần gạt";
         case "Prediction" -> "Đón đầu (tick)";
         case "FallingOnly" -> "Chỉ khi mục tiêu rơi";
         case "CoverSlot" -> "Ô chắn (0 tự tìm hắc diện thạch)";
         case "AimDown" -> "Ngắm xuống chân";
         case "AutoJump" -> "Tự nhảy";
         case "AutoAim" -> "Tự ngắm";
         case "SkipActive" -> "Bỏ qua hiệu ứng đang đủ";
         case "BuildRail" -> "Đặt thêm ray khi cần";
         case "FlickDegrees" -> "Góc xoay khi đánh";
         case "KnockbackOnly" -> "Cần phù phép Đánh bật";
         case "SwordCooldown" -> "Hồi đòn kiếm (%)";
         case "AxeCooldown" -> "Hồi đòn rìu (%)";
         case "SkipShield" -> "Bỏ qua mục tiêu đỡ khiên";
         case "MembraneColor" -> "Màu màng cánh";
         case "WingEdgeColor" -> "Màu viền cánh";
         case "WingSize" -> "Sải cánh";
         case "FlapSpeed" -> "Tốc độ vỗ cánh";
         case "FlapStrength" -> "Biên độ vỗ cánh";
         case "WingGlow" -> "Viền phát sáng";
         case "FlightOnly" -> "Chỉ hiện khi bay";
         case "HitTone" -> "Âm trúng đòn";
         case "KillTone" -> "Âm hạ gục";
         case "HitVolume" -> "Âm lượng trúng đòn";
         case "KillVolume" -> "Âm lượng hạ gục";
         case "CritPitch" -> "Tăng cao độ đòn chí mạng";
         case "MarkerTicks" -> "Thời lượng dấu trúng (tick)";
         case "RangeMemory" -> "Giữ số đo sau đòn (tick)";
         case "ChainSeconds" -> "Thời gian nối chuỗi (giây)";
         case "BoxDistance" -> "Đo đến mặt gần nhất của khung";
         case "PlayerTargets" -> "Chỉ đo người chơi";
         case "RangeColor" -> "Màu khoảng cách";
         case "StreakColor" -> "Màu chuỗi hạ gục";
         case "ShieldColor" -> "Màu báo khiên";
         case "CometColor" -> "Màu dải sao";
         case "CometTailColor" -> "Màu đuôi sao";
         case "CometTicks" -> "Độ dài vệt (tick)";
         case "CometWidth" -> "Độ rộng vệt";
         case "DuringFlight" -> "Vệt sáng khi bay";
         case "CometSparks" -> "Bụi sao";
         case "NovaColor" -> "Màu vòng tiếp đất";
         case "NovaSize" -> "Cỡ vòng tiếp đất";
         case "KillStyle" -> "Kiểu hạ gục";
         case "KillAccentColor" -> "Màu phụ";
         case "KillTicks" -> "Thời lượng (tick)";
         case "KillScale" -> "Kích cỡ hiệu ứng";
         case "PlayerKillsOnly" -> "Chỉ khi hạ người chơi";
         case "KillSparks" -> "Mảnh sáng";
         case "VerticalGap" -> "Độ lệch Y tối đa";
         case "GardenTypes" -> "Số loại tối thiểu";
         case "RequireBudding" -> "Cần khối thạch anh nảy chồi";
         case "ItemIds" -> "ID vật phẩm, cách bằng dấu phẩy";
         case "FindRange" -> "Tầm tìm (khối)";
         case "ItemFrames" -> "Tính cả khung vật phẩm";
         case "ItemLabels" -> "Hiện tên trong thế giới";
         case "MineDepth" -> "Độ sâu ban đầu";
         case "LaneWidth" -> "Bề rộng mỗi dải";
         case "WorkTurn" -> "Tốc độ xoay (độ/tick)";
         case "BreakInterval" -> "Nghỉ sau khi đào (tick)";
         case "MineWalk" -> "Tự đi tới chỗ đào";
         case "WorkZone" -> "Hiện vùng xanh";
         case "DigTunnel" -> "Tự đi và đào hầm";
         case "TunnelLength" -> "Chiều dài hầm";
         case "DetourWidth" -> "Độ rộng đường vòng";
         case "TunnelPin" -> "Lưu mốc cuối hầm";
         case "Money" -> "Tiền";
         case "Shards" -> "Mảnh";
         case "Kills" -> "Số lần hạ gục";
         case "Deaths" -> "Số lần chết";
         case "Playtime" -> "Thời gian chơi";
         case "Grade" -> "Tông màu";
         case "Letterbox" -> "Dải đen (%)";
         case "Vignette" -> "Tối viền";
         case "SelectTool" -> "Chọn dụng cụ";
         case "SwordOnly" -> "Chỉ khi cầm kiếm";
         case "WarnRadius" -> "Bán kính cảnh báo";
         case "MinDurability" -> "Độ bền tối thiểu";
         case "ShowRaidedBases" -> "Hiện base đã bị mở";
         case "WhyMarked" -> "Lý do đánh dấu";
         case "SkipVisited" -> "Bỏ qua điểm đã tới";
         case "SurfaceLink" -> "Liên kết mặt đất";
         case "ArtificialBlocks" -> "Khối nhân tạo";
         case "MobGaze" -> "Hướng nhìn của quái";
         case "DespawnShield" -> "Quái còn ở xa lâu";
         case "MediaNames" -> "Tên Media, cách nhau bằng dấu phẩy";
         case "StaffNames" -> "Tên Staff, cách nhau bằng dấu phẩy";
         case "Goliath" -> "Goliath (trống để tự nhận)";
         case "IncludeStaff" -> "Hiện Staff";
         case "ShowHistory" -> "Hiện lịch sử bằng Shift";
         case "JoinLeave" -> "Báo vào và rời";
         case "SaveLastSeen" -> "Lưu vị trí cuối trên máy";
         case "LocationBeams" -> "Cột sáng vị trí";
         case "AlertRadius" -> "Tầm báo sau /rtp";
         case "DancingSkin" -> "Skin nhảy múa";
         case "Skin" -> "Mẫu vũ khí";
         case "BladeScale" -> "Kích cỡ vũ khí";
         case "BladeSounds" -> "Âm thanh vũ khí";
         case "Gloves" -> "Găng tay";
         case "Wings" -> "Cánh";
         case "HaloStyle" -> "Hào quang";
         case "GoldCrown" -> "Vương miện vàng";
         case "LightRibbon" -> "Dải sáng";
         case "Sparkles" -> "Lấp lánh";
         case "IceRadius" -> "Bán kính băng";
         case "ClockSource" -> "Nguồn thời gian";
         case "OffsetSeconds" -> "Tua thêm (giây)";
         case "PauseLyrics" -> "Tạm dừng lời";
         case "ScatterWords" -> "Rải chữ";
         case "WordsOnFloor" -> "Dòng thứ tư trên mặt đất";
         case "SmartPlacement" -> "Tránh tường";
         case "TurnToFaceYou" -> "Quay về phía bạn";
         case "LyricColor" -> "Màu chữ";
         case "EffectColor" -> "Màu hiệu ứng";
         default -> null;
      };
      if (var5 != null) {
         return var5;
      }

      if (!var0.name().equals("RegionMap")
         && !(var0 instanceof FreecamModule)
         && !(var0 instanceof KeyPearlModule)
         && !(var0 instanceof AutoBuildModule)
         && !(var0 instanceof AutoBaseMineModule)
         && !(var0 instanceof ActivateKeyGroup)
         && !(var0 instanceof RangeGroup)
         && !(var0 instanceof PvPOverlayModule)
         && !(var0 instanceof AutoTridentModule)
         && !(var0 instanceof SpawnerESPModule)
         && !(var0 instanceof ModulesHelper_34)
         && !(var0 instanceof SusChunkFinderModule)
         && !ModuleWarningInfo.fn_2(var0)
         && !(var0 instanceof PlayerESPModule)
         && !(var0 instanceof AutoToolModule)
         && !var0.name().equals("ItemESP")
         && !var0.name().equals("BreakIndicator")
         && !var0.name().equals("TotemPopCounter")) {
         return GuiManager.fn_5(var1);
      }

      if (var1.equals("RenderDistance")) {
         return !(var0 instanceof PlayerESPModule) && !var0.name().equals("ItemESP") ? "Tầm nhìn (chunk)" : "Tầm nhìn (khối)";
      }

      if (var1.equals("Alpha")) {
         return var0 instanceof SusChunkFinderModule ? "Độ đậm vùng tô" : "Độ đậm";
      }

      if (var1.equals("DeepLight") && var0.name().equals("SusEcho")) {
         return "Mẫu ánh sáng ở Y 20";
      }

      if (!var1.equals("BeeHoney") || !var0.name().equals("SusV3") && !var0.name().equals("SusEcho")) {
         if (!var1.equals("GrownKelp") || !var0.name().equals("SusV3") && !var0.name().equals("SusEcho")) {
            return switch (var1) {
               case "Chunks" -> "Bán kính (chunk)";
               case "ServerSeed" -> "Seed thế giới (số)";
               case "MapPixels" -> "Kích thước bản đồ";
               case "RegionHeader" -> "Tọa độ vùng và chunk";
               case "CheckSoil" -> "Kiểm tra đất và cỏ";
               case "CheckClimate" -> "Kiểm tra băng tuyết";
               case "ShowWeak" -> "Hiện cả vùng dưới ngưỡng";
               case "SimulationRadius" -> "Bán kính lan (chunk)";
               case "ScannedNeighbors" -> "Số chunk lân cận đã quét";
               case "ShaftDistance" -> "Khoảng cách tới hố (chunk)";
               case "ExcludeShafts" -> "Loại vùng gần hố";
               case "ZombieVillagers" -> "Dân làng thây ma";
               case "LightFloor" -> "Mức sáng tối thiểu";
               case "ESPRange" -> "Phạm vi (khối)";
               case "PlayerLines" -> "Đường chỉ người chơi";
               case "MobLines" -> "Đường chỉ sinh vật";
               case "ItemLines" -> "Đường chỉ đồ rơi";
               case "ContinueWalking" -> "Tiếp tục bước khi bật camera";
               case "SkyMode" -> "Kiểu bầu trời";
               case "StarCount" -> "Số ngôi sao";
               case "SkyOpacity" -> "Độ đậm màu (%)";
               case "ShootingStars" -> "Sao băng";
               case "RunStrength" -> "Biên độ khi chạy";
               case "JumpStrength" -> "Biên độ khi nhảy";
               case "SprintOnly" -> "Chỉ khi chạy nhanh";
               case "Grip" -> "Tư thế cầm";
               case "SwingAngle" -> "Góc vung tay";
               case "FirstPerson" -> "Áp dụng góc nhìn thứ nhất";
               case "ModelPreset" -> "Mẫu nhân vật";
               case "ModelExtras" -> "Đuôi";
               case "TailSwing" -> "Độ lắc đuôi";
               case "ShowVanillaArmor" -> "Hiện giáp gốc";
               case "WorldDragon" -> "Rồng tại điểm phát hiện";
               case "DragonSize" -> "Kích thước rồng";
               case "DragonSpeed" -> "Tốc độ bay";
               case "DragonSparks" -> "Đốm sáng quanh rồng";
               case "ZoneRadius" -> "Khoảng gộp vùng (chunk)";
               case "ZonePlayers" -> "Gộp vị trí người chơi";
               case "ZoneSpawners" -> "Gộp lồng sinh quái";
               case "RequireGrown" -> "Phải có cụm lớn";
               case "ScorePanel" -> "Ba chunk điểm cao nhất";
               case "AimScore" -> "Điểm chunk dưới tâm ngắm";
               case "CrystalBuds" -> "Nụ thạch anh tím";
               case "DeepLight" -> "Nguồn sáng dưới Y 32";
               case "RipeBerries" -> "Bụi quả mọng chín";
               case "TallKelp" -> "Tảo cao từ 12 khối";
               case "EffectTicks" -> "Thời gian hiệu ứng (tick)";
               case "Shockwave" -> "Sóng lan trên mặt đất";
               case "TrailTicks" -> "Thời gian vệt sáng (tick)";
               case "TrailSides" -> "Thêm hai ô bên cạnh";
               case "OrbitSpeed" -> "Tốc độ quay";
               case "ShowOnAim" -> "Hiện khi ngắm mục tiêu";
               case "LiftTicks" -> "Thời gian cánh bay (tick)";
               case "Halo" -> "Vòng hào quang";
               case "ComboWindow" -> "Thời gian nối đòn (tick)";
               case "ShieldCooldown" -> "Báo khi khiên đang hồi";
               case "ArmorPercent" -> "Cảnh báo độ bền (%)";
               case "ShowAllGear" -> "Hiện cả giáp còn tốt";
               case "FallThreshold" -> "Độ cao rơi tối thiểu";
               case "WeaponStart" -> "Chỉ khi cầm vũ khí";
               case "ProtectTotem" -> "Giữ vật tổ ở tay phụ";
               case "ImpactColor" -> "Màu vòng sáng";
               case "TileColor" -> "Màu ô sáng";
               case "WingColor" -> "Màu cánh";
               case "StarColor" -> "Màu sao";
               case "MeterColor" -> "Màu thanh hồi lực";
               case "RefillOnPop" -> "Bù ô dự phòng khi tay phụ nổ";
               case "ProtectRefill" -> "Nhường thao tác khi bạn chạm túi";
               case "WaitForShield" -> "Chờ hạ khiên";
               case "QuickAnchor" -> "Kích nổ ngay khi xác nhận";
               case "TapRelease" -> "Thời gian nhả tiến (tick)";
               case "TapInAir" -> "Cho phép trên không";
               case "AimDownXp" -> "Chỉ ném khi nhìn xuống";
               case "ThrowChance" -> "Tỉ lệ ném thêm (%)";
               case "PearlReturnSlot" -> "Ô sau khi ném (0 = ô cũ)";
               case "OnlyBothEmpty" -> "Chỉ mở túi khi hết cả hai";
               case "SelectAfterRefill" -> "Cầm ô dự phòng sau khi bù";
               case "DetectionProfile" -> "Bộ dấu hiệu";
               case "TrackSources" -> "Theo dõi";
               case "ActivitySeconds" -> "Cửa sổ theo dõi (giây)";
               case "DistinctChanges" -> "Số vị trí thay đổi";
               case "VineMinLength" -> "Độ dài dây leo tối thiểu";
               case "CaveVinesMinAge" -> "Tuổi tối thiểu của dây leo hang";
               case "BambooMinHeight" -> "Chiều cao tre tối thiểu";
               case "DripstoneMinLength" -> "Độ dài thạch nhũ tối thiểu";
               case "KelpMinCount" -> "Số cây tảo bẹ tối thiểu";
               case "FindClusters" -> "Cụm thạch anh tím lớn";
               case "FindHoney" -> "Tổ ong đầy mật (cấp 5)";
               case "FullHiveCount" -> "Số tổ tối thiểu trong chunk";
               case "HoneyColor" -> "Màu tổ ong";
               case "SurfaceColor" -> "Màu tảo gần mặt nước";
               case "FindSurfaceKelp" -> "Tảo bẹ cao từ 6 khối";
               case "SurfaceGap" -> "Lớp nước tối đa trên ngọn";
               case "SurfaceTipCount" -> "Số ngọn tối thiểu trong chunk";
               case "ClusterThreshold" -> "Báo khi vượt số cụm lớn";
               case "SwitchDelay" -> "Chờ trước đổi ô (tick)";
               case "GlowstoneDelay" -> "Chờ nạp neo (tick)";
               case "ExplodeDelay" -> "Chờ sau đổi ô (tick)";
               case "RequireCover" -> "Bắt buộc có chắn";
               case "OnlyOwn" -> "Chỉ neo vừa đặt";
               case "OnlyCharge" -> "Chỉ nạp neo";
               case "ComboTimeout" -> "Thời gian chờ chuỗi";
               case "GuidedBuild" -> "Xây theo tâm ngắm";
               case "StopDurability" -> "Dừng khi độ bền còn";
               case "AvoidLiquids" -> "Tránh khối cạnh chất lỏng";
               case "PickArea" -> "Vùng tác dụng của cúp";
               case "RepeatDamage" -> "Sát thương tối thiểu lần hai";
               case "AmethystThreshold" -> "Số cụm thạch anh tím";
               case "CaveVinesYoungCancel" -> "Bỏ qua nếu có dây leo non";
               case "VineRequireGround" -> "Dây leo phải chạm đất";
               case "GrownKelp" -> "Tảo bẹ trưởng thành";
               case "GrownVines" -> "Dây leo dài";
               case "BeeHoney" -> "Tổ ong đầy mật";
               case "CocoaPods" -> "Ca cao chín";
               case "MatureCrops" -> "Cây trồng đã chín";
               case "Workstations" -> "Khối chế tạo";
               case "BuiltColumn" -> "Cột đá lộ ba mặt";
               case "HiddenCavity" -> "Hốc kín ở Y 18–50";
               case "SugarCane" -> "Mía cao";
               case "Cactus" -> "Xương rồng cao";
               case "LitGeode" -> "Hốc thạch anh tím sáng";
               case "Fish" -> "Cá";
               case "HostileMobs" -> "Quái";
               case "Pattern" -> "Kiểu xây";
               case "SchematicFile" -> "Sơ đồ · bấm < hoặc > để chọn";
               case "FileOrigin" -> "Dùng gốc vị trí trong tệp";
               case "BuildRotation" -> "Góc xoay sơ đồ (độ)";
               case "BuildWalk" -> "Tự đi đến vị trí đặt";
               case "BuildRefill" -> "Lấy vật liệu vào ô trống";
               case "BuildWidth" -> "Chiều rộng hoặc chiều dài";
               case "BuildHeight" -> "Chiều cao hoặc chiều sâu";
               case "LayerDepth" -> "Độ dày lớp ngoài";
               case "OtherSkins" -> "Skin người chơi ở gần";
               case "RaisedSkin" -> "Làm nổi lớp ngoài";
               case "ShowModel" -> "Hiện mô hình trên HUD";
               case "ModelSize" -> "Cỡ mô hình";
               case "ModelX" -> "Vị trí ngang (%)";
               case "ModelY" -> "Vị trí dọc (%)";
               case "ModelTurn" -> "Xoay mô hình";
               case "MinCoverDistance" -> "Khoảng cách tối thiểu để chắn";
               case "RotationSpeed" -> "Tốc độ hạ góc (độ/tick)";
               case "CheckLoot" -> "Tránh kích nổ gần đồ rơi";
               case "HitTimeout" -> "Hạn xử lý sau đòn đánh (tick)";
               case "BuildBase" -> "Tự đặt hắc diện thạch";
               case "CrystalCount" -> "Số pha lê mỗi lượt";
               case "HoldToRepeat" -> "Giữ nút dùng để lặp";
               case "PlaceDelay" -> "Chờ trước khi đặt (tick)";
               case "BreakDelay" -> "Chờ trước khi phá (tick)";
               case "UseHotbarSource" -> "Lấy vật tổ từ các ô nhanh";
               case "AutoOpen" -> "Tự mở túi khi cần";
               case "StayOpen" -> "Giữ túi tự mở (tick)";
               case "HoldShift" -> "Cần giữ Shift";
               case "GroundOnly" -> "Chỉ khi chạm đất";
               case "OnlyExisting" -> "Chỉ dùng neo đã có";
               case "AnchorMode" -> "Chuỗi thao tác";
               case "Activate charged anchor" -> "Kích nổ sau khi nạp";
               case "ExplodeSlot" -> "Ô kích nổ (0 tự chọn)";
               case "RequireTotem" -> "Cần vật tổ trên tay lúc nổ";
               case "PlaceCover" -> "Đặt khối che trước khi nổ";
               case "CoverBlock" -> "Loại khối che";
               case "ProtectAnchors" -> "Chặn dùng nhầm neo";
               case "ProtectBeds" -> "Chặn dùng nhầm giường";
               case "ProtectFood" -> "Tránh ăn táo khi đủ máu";
               case "UseSword" -> "Dùng kiếm cắt tơ";
               case "UseWater" -> "Dùng xô nước";
               case "Water" -> "Thu nước";
               case "Lava" -> "Thu dung nham";
               case "MinFall" -> "Độ cao rơi tối thiểu";
               case "RestoreChest" -> "Trả áo giáp khi chạm đất";
               case "StartFlight" -> "Tự bung cánh";
               case "BreakMode" -> "Cách phá pha lê";
               case "PerfectTiming" -> "Canh nhịp sát thương";
               case "HurtWindow" -> "Đợi đến khi còn (tick)";
               case "RequireTarget" -> "Cần mục tiêu dưới tâm";
               case "DamageCheck" -> "Kiểm tra sát thương ước tính";
               case "MinDamage" -> "Sát thương địch tối thiểu";
               case "MaxSelfDamage" -> "Sát thương bản thân tối đa";
               case "PrimedOnly" -> "Chỉ xe đã châm ngòi";
               case "TNTOnly" -> "Chỉ xe TNT";
               case "SkipOccupied" -> "Bỏ qua xe có người";
               case "HistoryTicks" -> "Lưu vị trí trong (tick)";
               case "TrailColor" -> "Màu vị trí cũ";
               case "EdgeTolerance" -> "Khoảng bù mép khối";
               case "SneakOnly" -> "Chỉ khi cúi";
               case "DrawTicks" -> "Thời gian kéo cung (tick)";
               case "Redraw" -> "Tự kéo lại cung";
               case "FlickAngle" -> "Góc xoay khi đánh";
               case "RestoreView" -> "Trả góc nhìn";
               case "MinCooldown" -> "Hồi đòn tối thiểu (%)";
               case "PreventDouble" -> "Ngăn đòn trùng";
               case "LeadTicks" -> "Dự đoán trước (tick)";
               case "HitMargin" -> "Mở rộng vùng bắt tâm";
               case "ShowBounds" -> "Vẽ vùng bắt tâm";
               case "BoxColor" -> "Màu vùng bắt tâm";
               case "PickupOnTap" -> "Thu lại khi bấm nhanh";
               case "Priority" -> "Ưu tiên mục tiêu";
               case "MissTicks" -> "Chờ sau cú hụt (tick)";
               case "PlantsOnly" -> "Chỉ qua cây, cỏ";
               case "CheckCrystal" -> "Ước tính nguy cơ pha lê";
               case "RestoreHand" -> "Trả về ô ban đầu";
               case "WaitForCharge" -> "Chờ kiếm hồi đủ lực";
               case "SkipAxes" -> "Giữ rìu khi đang cầm";
               case "KeepTotem" -> "Không đổi vật tổ đang cầm";
               case "RequireTotemTarget" -> "Chỉ khi đối thủ cầm vật tổ";
               case "SprintHit" -> "Đánh chạy đà";
               case "ForwardOnly" -> "Chỉ khi tiến tới";
               case "ArmorStrip" -> "Giáp cạnh thanh nhanh";
               case "ImpactGrid" -> "Viền mặt đất";
               case "BrokenOnly" -> "Chỉ khối mới bị phá";
               case "GridColor" -> "Màu viền mặt đất";
               case "GridRange" -> "Bán kính viền";
               case "FadeTicks" -> "Thời gian mờ dần (tick)";
               case "Smoothness" -> "Độ bám tâm (%)";
               case "Randomness" -> "Biến thiên (%)";
               case "Turn speed" -> "Tốc độ xoay";
               case "Aim vertically" -> "Ngắm theo chiều dọc";
               case "Visible check" -> "Kiểm tra tầm nhìn";
               case "TPSSync" -> "Theo nhịp thế giới";
               case "Require mouse down" -> "Cần giữ nút chuột";
               case "Players only" -> "Chỉ người chơi";
               case "Rotate" -> "Xoay về mục tiêu";
               case "Weapons only" -> "Chỉ khi cầm vũ khí";
               case "Swap back" -> "Trả về ô cũ";
               case "Above head" -> "Chặn phía trên đầu";
               case "BaseMode" -> "Chế độ tìm căn cứ";
               case "ClusterRadius" -> "Khoảng cách gom nhóm (khối)";
               case "MinStorage" -> "Số khối chứa đồ tối thiểu";
               case "StrongColor" -> "Màu cụm nổi bật";
               case "CornerAlert" -> "Cảnh báo ở góc trên bên phải";
               case "AutoDig" -> "Tự đào hầm 1 × 2";
               case "AutoAdvance" -> "Tự bước tới";
               case "DigLength" -> "Chiều dài tối đa (khối)";
               case "StorageBlocks" -> "Khối cần tìm";
               case "MinimumStorage" -> "Số khối tối thiểu";
               case "Spawners" -> "Tìm lồng sinh quái";
               case "MinLength" -> "Chiều dài hầm cần tìm";
               case "MinY" -> "Y thấp nhất khi tìm";
               case "MaxY" -> "Y cao nhất khi tìm";
               case "Range" -> "Phạm vi (khối)";
               case "2x2" -> "Dò hầm 2 × 2";
               case "1x2" -> "Dò hầm 1 × 2";
               case "Notify" -> "Báo tọa độ trong chat";
               case "DetectStorage" -> "Dò kho chứa đồ";
               case "Delay (ticks)" -> "Thời gian chờ (tick)";
               case "ChargeTicks" -> "Thời gian giữ đinh ba";
               case "RiptideDelay" -> "Nghỉ giữa hai lần lướt";
               case "RefillPoppedHand" -> "Bù tay chính sau khi vỡ";
               case "TotemStyle" -> "Cách nạp vật tổ";
               case "RefillHotbar" -> "Dự trữ thêm ở ô cố định";
               case "HotbarSlot" -> "Ô dự phòng (1–9)";
               case "SwapOccupiedSlot" -> "Đổi cả khi ô có đồ";
               case "EmptyOffhandOnly" -> "Chỉ nạp khi tay phụ trống";
               case "Low health only" -> "Chỉ khi ít máu";
               case "Health" -> "Ngưỡng máu";
               case "SMPColor" -> "Màu lồng có dấu hiệu SMP";
               case "MobName" -> "Hiện tên sinh vật";
               case "SpawnerFilter" -> "Loại lồng";
               case "LabelCoords" -> "Hiện tọa độ";
               case "LabelScale" -> "Cỡ nhãn";
               case "RenderColumn" -> "Hiện cột đánh dấu";
               case "WorldHeight" -> "Theo chiều cao thế giới";
               case "ColumnBottomY" -> "Chân cột (Y)";
               case "ColumnTopY" -> "Đỉnh cột (Y)";
               case "ColumnWidth" -> "Chiều rộng cột";
               case "ShapeMode" -> "Kiểu khung";
               case "FillOpacity" -> "Độ đậm vùng tô";
               case "TrialColor" -> "Màu lồng thử thách";
               case "Preference" -> "Ưu tiên";
               case "SwitchBack" -> "Trả về ô ban đầu";
               case "ReturnDelay" -> "Chờ trước khi trả ô (tick)";
               case "AntiBreak" -> "Bảo vệ dụng cụ";
               case "AntiBreakPercentage" -> "Ngưỡng độ bền (%)";
               case "Mode" -> var0 instanceof PlayerESPModule ? "Kiểu hiển thị" : "Chế độ";
               case "LineWidth" -> "Độ dày viền 3D";
               case "Thickness" -> "Độ dày viền 2D";
               case "FillRect" -> "Tô nền khung";
               case "VisibleOnly" -> "Chỉ hiện khi nhìn thấy";
               case "ShowInvisible" -> "Hiện người tàng hình";
               case "IgnoreFriends" -> "Bỏ qua bạn bè";
               case "FlashOnDamage" -> "Đổi màu khi trúng đòn";
               case "TracerY" -> "Vị trí đường chỉ";
               case "Tracers" -> "Đường chỉ";
               case "CustomTracer" -> "Màu đường chỉ riêng";
               case "ShowDistance" -> "Hiện khoảng cách";
               case "HealthbarPosition" -> "Vị trí thanh máu";
               case "OutlineColor" -> "Màu viền";
               case "RectFill" -> "Màu nền khung";
               case "HealthBarColor" -> "Màu thanh máu";
               case "HealthBarBackground" -> "Nền thanh máu";
               case "FriendColor" -> "Màu bạn bè";
               case "DamageColor" -> "Màu khi trúng đòn";
               case "TracerColor" -> "Màu đường chỉ";
               case "ScanRadius", "SimulationDistance" -> "Bán kính quét (chunk)";
               case "Sensitivity", "MinFlag" -> "Ngưỡng đánh dấu";
               case "SmartAdjustment" -> "Lọc theo vùng lân cận";
               case "Aggression" -> "Độ khắt khe";
               case "Spread" -> "Mở rộng vùng đánh dấu";
               case "Chunks per tick" -> "Số chunk tối đa mỗi tick";
               case "SeparateDetections" -> "Màu riêng theo tín hiệu";
               case "StructureFilter" -> "Lọc công trình tự nhiên";
               case "MinSignals" -> "Số loại tín hiệu tối thiểu";
               case "BaseMinBlocks" -> "Số khối dưới đất tối thiểu";
               case "ShowOnRegionMap" -> "Đánh dấu trên Region Map";
               case "MaxMarkers" -> "Giới hạn đánh dấu";
               case "HighlightBlocks" -> "Viền từng khối";
               case "PulseGlow" -> "Hiệu ứng nhịp sáng";
               case "HoleMode" -> "Chế độ lọc hố";
               case "HoleFilter" -> "Chỉ vùng gần hố";
               case "HoleDistance" -> "Khoảng cách hố (chunk)";
               case "Enclosure" -> "Cần tín hiệu từ ba hướng";
               case "IgnoreExposed" -> "Chỉ khối bị che kín";
               case "MinAirDepth" -> "Độ sâu hố tối thiểu";
               case "MaxHoles" -> "Điểm hố tối đa";
               case "LowHole" -> "Hố có nắp";
               case "MergeRadius" -> "Bán kính gộp (chunk)";
               case "ChatAlerts" -> "Báo tọa độ trên máy";
               case "SoundAlert" -> "Âm báo";
               case "FillAlpha" -> "Độ đậm vùng tô";
               case "OutlineAlpha" -> "Độ đậm viền";
               case "UnknownAlpha" -> "Độ đậm dưới ngưỡng";
               case "ChunkColor", "CombinedColor", "MarkerColor" -> "Màu vùng đánh dấu";
               case "Amethyst" -> "Thạch anh tím";
               case "MinClusters" -> "Số cụm tinh thể tối thiểu";
               case "IncludeBudding" -> "Tính cả khối nảy chồi";
               case "IgnoreYoungBuds" -> "Bỏ qua nơi còn chồi non";
               case "CaveVines" -> "Dây leo hang";
               case "Vines" -> "Dây leo";
               case "Kelp" -> "Tảo bẹ";
               case "BeeNest" -> "Tổ ong đầy mật";
               case "Bamboo" -> "Tre";
               case "Cocoa" -> "Ca cao";
               case "ArtificialBlocks" -> "Khối nhân tạo";
               case "VineLength" -> "Độ dài dây leo tối thiểu";
               case "RequireGround" -> "Dây leo phải chạm đất";
               case "Dripstone" -> "Thạch nhũ";
               case "DripstoneLength" -> "Độ dài thạch nhũ tối thiểu";
               case "MinKelpColumns" -> "Số cột tảo tối thiểu";
               case "MinTopsAt62" -> "Số ngọn tảo tối thiểu tại Y 62";
               case "UndergroundBase" -> "Khối tiện ích dưới đất";
               case "DeepCrystal" -> "Tinh thể dưới sâu";
               case "DarkCrystal" -> "Tinh thể thiếu sáng";
               case "RotatedDeepslate" -> "Đá sâu xoay ngang";
               case "CobbledDeepslate" -> "Đá cuội sâu";
               case "EndStone" -> "Đá End";
               case "Deepslate" -> "Đá sâu";
               case "DeepslateMinY" -> "Y thấp nhất của đá sâu";
               case "DeepslateMaxY" -> "Y cao nhất của đá sâu";
               case "WanderingTraders" -> "Thương nhân lang thang";
               case "Villagers" -> "Dân làng";
               case "Llamas" -> "Lạc đà không bướu";
               case "Pillagers" -> "Kẻ cướp";
               case "AmethystClusters" -> "Cụm thạch anh tím";
               case "SuspiciousSand" -> "Cát đáng ngờ";
               case "SuspiciousGravel" -> "Sỏi đáng ngờ";
               case "Farm" -> "Đất trồng";
               case "PlacedEntities" -> "Khung đồ và giá giáp";
               case "Color" -> "Màu chính";
               case "MinStack" -> "Số lượng tối thiểu";
               case "ShowLabel" -> "Hiện nhãn";
               default -> var1.endsWith("Color") && var0 instanceof SusChunkFinderModule
                  ? "Màu " + fn_1(var0, var1.substring(0, var1.length() - 5)).toLowerCase(Locale.ROOT)
                  : GuiManager.fn_5(var1);
            };
         } else {
            return "Ngọn tảo bẹ";
         }
      } else {
         return "Tổ ong tự nhiên";
      }
   }

   static String fn_2(Module var0, String var1) {
      if (!GuiManager.field_16) {
         return GuiManager.fn_5(var1);
      }

      String var2 = switch (var1) {
         case "NgocLong" -> "Rìu Ngọc Long";
         case "VanKiem26" -> "Vân Kiếm 26";
         case "Stay" -> "Đứng yên";
         case "Look" -> "Nhìn theo";
         case "Follow" -> "Đi theo";
         case "Stand" -> "Đứng tại chỗ";
         case "Strafe" -> "Đi ngang";
         case "Circle" -> "Đi vòng";
         case "Thunder" -> "Sấm sét";
         case "Helix" -> "Xoắn ốc";
         case "Crystal" -> "Pha lê";
         case "Metal" -> "Kim loại";
         case "Pearl" -> "Ngọc";
         case "Bell" -> "Chuông";
         case "Lagoon" -> "Xanh biển";
         case "Noir" -> "Xám đêm";
         case "Amber" -> "Hổ phách";
         case "Phoenix" -> "Phượng hoàng";
         case "Jade" -> "Ngọc bích";
         case "Butterfly" -> "Bươm bướm";
         case "Raven" -> "Quạ";
         case "Ice" -> "Băng";
         case "Dawn" -> "Bình minh";
         case "Dragon" -> "Rồng";
         case "Rose" -> "Hoa hồng";
         case "Sun" -> "Mặt trời";
         case "Moon" -> "Mặt trăng";
         case "Orbit" -> "Quỹ đạo";
         case "Lotus" -> "Sen";
         case "Stars" -> "Sao";
         case "Eclipse" -> "Nhật thực";
         case "Manual" -> "Thủ công";
         default -> null;
      };
      if (var2 != null) {
         return var2;
      }

      if (var0 instanceof ModelPresetGroup) {
         return switch (var1) {
            case "JadeDragon" -> "Rồng Ngọc";
            case "PeachCat" -> "Mèo Đào";
            case "FireFox" -> "Cáo Lửa";
            case "Panda" -> "Gấu Trúc";
            case "Aurora" -> "Cực quang";
            case "Lotus" -> "Sen tím";
            case "Sunset" -> "Hoàng hôn";
            case "Reverse" -> "Nghiêng ngược";
            case "Guard" -> "Phòng thủ";
            default -> var1;
         };
      } else if (var0 instanceof SusChunkFinderModule) {
         return switch (var1) {
            case "Signal" -> "Y của tín hiệu";
            case "Fixed" -> "Y cố định";
            case "Classic" -> "Cơ bản";
            case "Extended" -> "Mở rộng";
            case "Players" -> "Người chơi";
            case "Changes" -> "Thay đổi khối";
            case "Both" -> "Cả hai";
            default -> var1;
         };
      } else {
         if (var0 instanceof AutoBaseMineModule) {
            return var1.equals("Single") ? "Cúp thường" : "Cúp 3×3";
         }

         if (var0 instanceof AutoBuildModule) {
            return switch (var1) {
               case "Schematic" -> "Sơ đồ · dùng gậy để bắt đầu";
               case "Wall" -> "Tường";
               case "Frame" -> "Khung";
               case "Floor" -> "Sàn";
               case "Bridge" -> "Cầu";
               case "Stairs" -> "Cầu thang";
               default -> var1;
            };
         } else {
            if (!(var0 instanceof AutoBuildModule)
               && !(var0 instanceof AutoBaseMineModule)
               && !(var0 instanceof ActivateKeyGroup)
               && !(var0 instanceof CheckTabGroup)
               && !(var0 instanceof ModulesHelper_34)
               && !(var0 instanceof SpawnerESPModule)
               && !(var0 instanceof SusChunkFinderModule)
               && !(var0 instanceof AutoToolModule)
               && !(var0 instanceof PlayerESPModule)) {
               return var1;
            }

            return switch (var1) {
               case "Single" -> "Neo đơn";
               case "Safe" -> "Neo đơn có chắn";
               case "Double" -> "Neo kép";
               case "DoubleSafe" -> "Neo kép có chắn";
               case "Manual" -> "Tự tay phá";
               case "Attack" -> "Tự đánh";
               case "SwapAttack" -> "Đổi kiếm và đánh";
               case "ThreeByThree" -> "Cúp 3×3";
               case "Glowstone" -> "Đá phát sáng";
               case "Obsidian" -> "Hắc diện thạch";
               case "Stone" -> "Đá";
               case "AnySolid" -> "Khối đặc có sẵn";
               case "Distance" -> "Gần nhất";
               case "Health" -> "Máu thấp";
               case "FiveStep" -> "Mở túi nhanh";
               case "Direct" -> "Đổi trực tiếp";
               case "Balanced" -> "Cân bằng";
               case "Strict" -> "Lọc kỹ";
               case "Wide" -> "Quét rộng";
               case "SMP" -> "Có dấu hiệu SMP";
               case "Normal" -> "Lồng thường";
               case "Trial" -> "Lồng thử thách";
               case "Lines" -> "Viền";
               case "Sides" -> "Tô nền";
               case "Both" -> "Viền và nền";
               case "Box" -> "Hộp 3D";
               case "Rect" -> "Khung 2D";
               case "Corners" -> "Khung góc";
               case "Left" -> "Trái";
               case "Right" -> "Phải";
               case "Top" -> "Trên";
               case "Off" -> "Tắt";
               case "Crosshair" -> var0 instanceof ActivateKeyGroup ? "Gần tâm ngắm" : "Tâm đến chân";
               case "Feet" -> "Dưới màn hình";
               case "Center" -> "Tâm đến thân";
               case "Player" -> "Theo người chơi";
               case "Signal" -> "Theo tín hiệu";
               case "Fixed" -> "Y cố định";
               case "Speed" -> "Tốc độ";
               case "Fortune" -> "Gia tài";
               case "SilkTouch" -> "Mềm mại";
               case "All" -> "Tất cả";
               case "WithHoles" -> "Có hố";
               case "WithoutHoles" -> "Không có hố";
               default -> var1;
            };
         }
      }
   }
}
