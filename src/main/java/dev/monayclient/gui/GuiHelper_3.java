package dev.monayclient.gui;

import dev.monayclient.module.Module;
import dev.monayclient.modules.ModulesHelper_23;
import dev.monayclient.modules.WatermarkGroup;

final class GuiHelper_3 {
   static String fn_1(Module var0) {
      if (var0 instanceof WatermarkGroup) {
         return ModulesHelper_23.fn_3(var0.name());
      }

      return switch (var0.name()) {
         case "AutoTotem" -> GuiManager.fn_3(
            "Equip offhand, refill a chosen slot and close your own inventory.", "Bù tay phụ và ô đã chọn. Mặc định đổi cả đồ ở ô 1."
         );
         case "AutoDhand" -> GuiManager.fn_3("Select a totem after an offhand pop.", "Cầm vật tổ sau khi vật tổ tay phụ vỡ.");
         case "AntiBot" -> GuiManager.fn_3(
            "Filter player targets by UUID and tab list after a grace period.", "Lọc mục tiêu theo UUID và danh sách Tab sau thời gian chờ."
         );
         case "PreCheck" -> GuiManager.fn_3(
            "Check health, offhand and crystals before automatic combos.", "Kiểm tra máu, vật tổ và pha lê trước chuỗi tự động."
         );
         case "DoubleAnchor" -> GuiManager.fn_3(
            "Use two successive anchor cycles with optional cover.", "Chạy hai lượt neo liên tiếp, có tùy chọn đặt khối chắn."
         );
         case "CrystalAura" -> GuiManager.fn_3(
            "Find a base for a crystal beside a visible target. Hold use.", "Giữ Dùng để chọn bệ, đặt và phá pha lê gần mục tiêu."
         );
         case "ClickCrystal" -> GuiManager.fn_3(
            "Shorten block placement delay and select a crystal after obsidian.", "Rút ngắn nhịp đặt khối, chọn pha lê sau khi đặt hắc diện thạch."
         );
         case "FakeJitter" -> GuiManager.fn_3(
            "Add a short local camera shake to anchors, crystals or hits.", "Rung góc nhìn khi dùng neo, pha lê hoặc đánh trúng."
         );
         case "AimOptimizer" -> GuiManager.fn_3(
            "Slow the mouse near a target, release over the hitbox.", "Giảm tốc chuột gần mục tiêu, trả tốc độ trong vùng trúng."
         );
         case "BreachSwap" -> GuiManager.fn_3("Use a Breach mace for a sword hit and switch back.", "Đổi kiếm sang chùy Breach khi đánh rồi trả ô cũ.");
         case "AutoMace" -> GuiManager.fn_3("Hold attack while falling to aim and smash with a mace.", "Giữ đánh khi rơi để ngắm và đánh chùy trong tầm.");
         case "SilentAura" -> GuiManager.fn_3(
            "Hold attack to hit in view without rotating the camera.", "Giữ đánh để chọn mục tiêu trong góc nhìn, giữ nguyên camera."
         );
         case "KnockbackDisplacement" -> GuiManager.fn_3(
            "Hold the assigned key to turn and hit at the chosen angle.", "Giữ phím đã gán để xoay và đánh theo góc đẩy."
         );
         case "AutoWeb" -> GuiManager.fn_3(
            "Hold the action key or use with a cobweb to web a target.", "Giữ phím đã gán hoặc cầm mạng nhện và giữ Dùng để đặt ở chân đối thủ."
         );
         case "PlateWeb" -> GuiManager.fn_3("Place a cobweb above your pressure plate.", "Đặt mạng nhện trên tấm áp lực vừa đặt.");
         case "FastCart" -> GuiManager.fn_3("Put a minecart on a rail you just placed.", "Đặt xe lên đường ray vừa đặt. Mặc định dùng xe thường.");
         case "CartProtection" -> GuiManager.fn_3("Place a cover block between you and a nearby TNT cart.", "Đặt khối chắn giữa bạn và xe TNT gần đó.");
         case "XbowCart" -> GuiManager.fn_3(
            "Hold the bound key to place a rail, TNT cart and fire a loaded crossbow.", "Giữ phím để đặt ray, xe TNT và bắn nỏ đã nạp. Thả để hủy."
         );
         case "KeyGrapple" -> GuiManager.fn_3("Bind a key to aim a pearl toward a moving target.", "Gán phím để ngắm đón đầu và ném ngọc về phía mục tiêu.");
         case "KeyWindcharge" -> GuiManager.fn_3("Throw a wind charge on key press. Optionally jump.", "Gán phím để ném cầu gió, có tùy chọn nhảy.");
         case "PearlCatch" -> GuiManager.fn_3("Throw a pearl and aim a wind charge at its flight path.", "Gán phím để ném ngọc rồi bắn cầu gió theo quỹ đạo.");
         case "PotAssist" -> GuiManager.fn_3(
            "Press the bound key to splash a beneficial potion at your feet.", "Gán phím để ném thuốc có lợi dưới chân, bỏ qua hiệu ứng đang đủ."
         );
         case "DragonElytra" -> GuiManager.fn_3("Fold on landing and flap during flight.", "Cánh rồng xếp khi đáp, vỗ khi lượn.");
         case "CometTrail" -> GuiManager.fn_3("Twin light trails follow your movement.", "Hai dải sao bám theo bước chân và đường bay.");
         case "LandingNova" -> GuiManager.fn_3("A burst of light when you land.", "Vòng sáng và tia lửa khi tiếp đất.");
         case "HitMarker" -> GuiManager.fn_3("Flash at the crosshair after a hit.", "Tâm ngắm lóe lên khi đòn đánh trúng.");
         case "HitSound" -> GuiManager.fn_3("Choose a hit sound and critical pitch.", "Chọn âm trúng đòn và cao độ chí mạng.");
         case "KillSound" -> GuiManager.fn_3("Play a sound on a player knockout.", "Phát âm báo khi hạ người chơi.");
         case "KillStreak" -> GuiManager.fn_3("Count player knockouts within a time window.", "Đếm chuỗi hạ gục trong thời gian đã chọn.");
         case "RangeFinder" -> GuiManager.fn_3("Measure eye distance to the target box.", "Đo từ mắt tới khung hoặc tâm mục tiêu.");
         case "ShieldWatch" -> GuiManager.fn_3("Show when the aimed player blocks.", "Báo khi mục tiêu đang đỡ bằng khiên.");
         case "Printer" -> GuiManager.fn_3("Stand still and print reachable cells only.", "Đứng yên, đặt block schematic trong tầm.");
         case "BuildRange" -> GuiManager.fn_3("Preview and local placement radius.", "Khung vùng xây và bán kính quét.");
         case "BuildStorage" -> GuiManager.fn_3("Sneak and use a stick to link a chest.", "Cúi + Dùng gậy chọn rương. Lấy đồ trước khi mua.");
         case "BuildMarket" -> GuiManager.fn_3("Set server and price cap. Zero means browse only.", "Đặt đúng server và giá tối đa. 0 chỉ mở chợ.");
         case "BuildMaterials" -> GuiManager.fn_3("Compare the plan with inventory counts.", "Đối chiếu sơ đồ với hành trang.");
         case "SusDeep" -> GuiManager.fn_3(
            "Combine deep cave clues and filter natural structures.", "Ghép đá xoay, ong, thạch anh, nhũ đá và trạm chế tạo dưới sâu."
         );
         case "SusLight" -> GuiManager.fn_3("Match placed lights to rooms or tunnels.", "Tìm cụm đèn gần phòng hoặc đường hầm ở cùng độ cao.");
         case "BaseFinder" -> GuiManager.fn_3("Group storage, spawners and players below the Y limit.", "Gộp kho, lồng quái và người chơi ở độ cao đã chọn.");
         case "BaseHunter" -> GuiManager.fn_3("Rank distant changes, rooms and mob clues.", "Chấm điểm phòng, khối thay đổi từ xa và sinh vật.");
         case "SusPaths" -> GuiManager.fn_3("Match covered tunnels and rooms by height.", "Ghép đường hầm và phòng gần cùng độ cao.");
         case "SusGarden" -> GuiManager.fn_3("Find mixed patches of ripe plants and honey.", "Tìm cụm nhiều loại cây chín và tổ đầy mật.");
         case "CrystalFinder" -> GuiManager.fn_3("Count mature amethyst clusters by height.", "Đếm cụm thạch anh tím lớn theo khoảng Y.");
         case "ItemFinder" -> GuiManager.fn_3("Find matching drops and items on display.", "Tìm đồ rơi và vật phẩm trong khung theo ID.");
         case "StreamerMode" -> GuiManager.fn_3("Hide overlays, F3, packs, title and stats.", "Ẩn HUD, F3, gói, tiêu đề và chỉ số.");
         case "StatsHider" -> GuiManager.fn_3("Mask five stats on chat and the sidebar.", "Che 5 chỉ số trong chat và bảng bên.");
         case "FakeStats" -> GuiManager.fn_3("Local display only. Hiding takes priority.", "Chỉ đổi số trên máy bạn. Ưu tiên ẩn số.");
         case "CinematicGrading" -> GuiManager.fn_3("Tint the scene with a vignette and bars.", "Chọn tông, tối viền và dải đen điện ảnh.");
         case "InstantShield" -> GuiManager.fn_3("Hold use to raise your offhand shield.", "Giữ dùng để giơ khiên tay phụ khi sẵn sàng.");
         case "InstantCrossbow" -> GuiManager.fn_3("Release the string at full charge.", "Ngừng kéo khi nỏ vừa nạp đủ.");
         case "AntiTrap" -> GuiManager.fn_3("Warn on webs or a blocked exit. Select tools.", "Cảnh báo bẫy và chọn dụng cụ phù hợp.");
         case "WeaponGuard" -> GuiManager.fn_3("Swap worn weapons for matching spares.", "Đổi sang vũ khí cùng loại khi gần hỏng.");
         case "PearlWarning" -> GuiManager.fn_3("Warn when another pearl flies your way.", "Báo khi ngọc của người khác bay tới.");
         case "PlayerActivityV4" -> GuiManager.fn_3("Hold Shift for all marking reasons.", "Giữ Shift để xem đủ lý do đánh dấu.");
         case "SusRooms" -> GuiManager.fn_3("Find broad spaces with flat floors and ceilings.", "Tìm phòng có sàn phẳng và trần.");
         case "SusSurface" -> GuiManager.fn_3("Look for deep rock carried to the surface.", "Tìm dấu đá sâu sát mặt đất.");
         case "CaveAnalyzer" -> GuiManager.fn_3("Check rooms, tunnels and local world seed.", "Tìm hầm, phòng và so seed thế giới đơn.");
         case "SmartTunnelGuide" -> GuiManager.fn_3("Guide to nearby unvisited cave marks.", "Chỉ hướng tới hầm, phòng chưa kiểm tra.");
         case "AntiVanish" -> GuiManager.fn_3("Flag received profiles missing from TAB.", "Báo hồ sơ còn nhận được nhưng vắng TAB.");
         case "Knife" -> GuiManager.fn_3("Equip a sword or axe. Press I to inspect.", "Cầm kiếm hoặc rìu. Nhấn I để xem.");
         case "SpotifyLyrics" -> GuiManager.fn_3("Open a local lyrics.lrc with timed words.", "Đọc chữ có mốc giờ từ lyrics.lrc.");
         case "Aurora" -> GuiManager.fn_3("Turn on aurora and night meteors.", "Cực quang và sao băng ban đêm.");
         case "FrostSpread" -> GuiManager.fn_3("A visual ice field grows from your feet.", "Băng lan dưới chân khi đứng yên.");
         case "DamageNumbers" -> GuiManager.fn_3("Show measured health loss after a hit.", "Hiện máu thực mất sau đòn đánh.");
         case "KillEffect" -> GuiManager.fn_3("Lightning and twin spirals at a knockout.", "Sét và vòng sáng xoắn tại nơi hạ gục.");
         case "TotemGhost" -> GuiManager.fn_3("Show a spirit when a totem pops.", "Bóng sáng bay lên lúc nổ vật tổ.");
         case "PearlTrail" -> GuiManager.fn_3("Fade the paths of nearby pearls.", "Vệt sáng mờ dần sau ngọc Ender.");
         case "CritWave" -> GuiManager.fn_3("Airborne hit rings around the target.", "Vòng sáng khi đánh lúc đang rơi.");
         case "JumpCircles" -> GuiManager.fn_3("Rotate the MZ emblem at takeoff.", "Vòng MZ xoay nơi bạn nhảy.");
         case "CustomAccessories" -> GuiManager.fn_3("Third-person wings, halos and crown.", "Chọn cánh, hào quang và vương miện.");
         case "SusBloom" -> GuiManager.fn_3("Seven growth filters and independent colours.", "Bảy nhóm sinh trưởng với màu riêng.");
         case "SusV2" -> GuiManager.fn_3("Look for quiet areas surrounded by growth.", "Tìm vùng ít tăng trưởng giữa cụm đang lớn.");
         case "SusV3" -> GuiManager.fn_3("Score spawners, growth and rotated slate.", "Chấm lồng, sinh trưởng và đá sâu xoay.");
         case "SusEcho" -> GuiManager.fn_3("Separate weak signals from stronger ones.", "Tách tín hiệu yếu và tín hiệu đạt ngưỡng.");
         case "SuspiciousESP" -> GuiManager.fn_3("Highlight selected blocks and five mob types.", "Lọc khối đáng chú ý và năm loại sinh vật.");
         case "DeepScan" -> GuiManager.fn_3("Rate crystal growth, merge adjacent sites.", "Chấm độ lớn tinh thể, gộp điểm liền kề.");
         case "PrimeChunkFinder" -> GuiManager.fn_3("Distinct light changes below Y 0.", "Lọc thay đổi ánh sáng dưới Y 0.");
         case "ChunkFinderBetter" -> GuiManager.fn_3("Holes, tunnels, pillars and rotated stone.", "Tìm hốc, hầm, cột và đá sâu xoay.");
         case "TunnelBaseFinder" -> GuiManager.fn_3("Enable digging, then use a pickaxe to start.", "Bật đào, dùng cúp để đi hoặc dừng.");
         case "StashFinder" -> GuiManager.fn_3("Merge adjacent groups of containers.", "Gộp vùng kho ở các chunk liền nhau.");
         case "SeedChunkFinder" -> GuiManager.fn_3("Compare deepslate to a seed you supply.", "So đá sâu với seed số do bạn nhập.");
         case "LightFinder" -> GuiManager.fn_3("Filter light sources by Y and brightness.", "Lọc khối sáng theo Y và cường độ.");
         case "LuckyFinder" -> GuiManager.fn_3("Suggest a random loaded chunk every 20s.", "Gợi ý ngẫu nhiên một chunk mỗi 20 giây.");
         case "RtpBaseFinder" -> GuiManager.fn_3("Scan after a long teleport or activation.", "Quét khi bật hoặc sau dịch chuyển xa.");
         case "MediaBaseFinder" -> GuiManager.fn_3("Match role labels or names. Shift for history.", "Lọc theo nhãn hoặc tên. Giữ Shift xem lịch sử.");
         case "NetheriteFinder" -> GuiManager.fn_3("Highlight ancient debris in loaded chunks.", "Đánh dấu mảnh vỡ cổ đại trong chunk đã tải.");
         case "GeodeESP" -> GuiManager.fn_3("Mark budding blocks, buds and clusters.", "Tô khối nảy chồi, nụ và cụm thạch anh.");
         case "ClusterESP" -> GuiManager.fn_3("Find dark gaps next to budding amethyst.", "Tìm ô tối trống cạnh khối nảy chồi.");
         case "BedrockVoidESP" -> GuiManager.fn_3("Mark gaps in the bedrock floor or roof.", "Tìm lỗ trên đá nền ở đáy hoặc trần Nether.");
         case "HoleTunnelESP" -> GuiManager.fn_3("Mark shafts and 1 × 2 tunnels.", "Tô hố dọc và hầm ngang cỡ 1 × 2.");
         case "BeehiveESP" -> GuiManager.fn_3("Highlight bee nests and hives at level 5.", "Viền tổ ong đạt mức mật 5.");
         case "KelpESP" -> GuiManager.fn_3("Highlight tall or mature kelp tips.", "Tô ngọn tảo bẹ cao hoặc trưởng thành.");
         case "BlockEntityESP" -> GuiManager.fn_3("Outline loaded block entities.", "Viền các khối có dữ liệu riêng.");
         case "LootESP" -> GuiManager.fn_3("Find valuable dropped items.", "Đánh dấu vật phẩm giá trị rơi trên đất.");
         case "DrownedTridentESP" -> GuiManager.fn_3("Drowned carrying tridents.", "Đánh dấu thây ma đuối nước cầm đinh ba.");
         case "InvisESP" -> GuiManager.fn_3("Mark invisible players known to the game.", "Viền người tàng hình đã được tải.");
         case "TargetESP" -> GuiManager.fn_3("Outline the creature under the crosshair.", "Viền sinh vật dưới tâm ngắm.");
         case "Tracers" -> GuiManager.fn_3("Draw lines to players, mobs or loot.", "Đường chỉ tới người, sinh vật hoặc đồ rơi.");
         case "Skin3D" -> GuiManager.fn_3("Choose a rounded local avatar.", "Chọn nhân vật 3D bo tròn trên máy bạn.");
         case "Sky" -> GuiManager.fn_3("Animated sky, aurora and shooting stars.", "Cực quang, sao và sao băng.");
         case "JumpAnimation" -> GuiManager.fn_3("Airborne arm and leg movement.", "Co chân và vung tay khi nhảy.");
         case "RunAnimation" -> GuiManager.fn_3("Animated running posture and hand sway.", "Nghiêng người và vung tay khi chạy.");
         case "WeaponPose" -> GuiManager.fn_3("Change how weapons are held and swung.", "Tùy chỉnh tư thế cầm và vung vũ khí.");
         case "SusGrowth" -> GuiManager.fn_3("Score ripe plants, hives and crystals.", "Đếm cây chín, tổ đầy và cụm tím.");
         case "SusGeode" -> GuiManager.fn_3("Score buds, crystals and light near geodes.", "Xét nụ, cụm tím và sáng mức 5.");
         case "SusLayers" -> GuiManager.fn_3("Count distinct types of evidence.", "Đếm các loại dấu hiệu khác nhau.");
         case "SusScore" -> GuiManager.fn_3("Rank loaded chunks on a 100 point scale.", "Xếp hạng chunk theo thang 100.");
         case "SusZone" -> GuiManager.fn_3("Group mature crops and spawners.", "Gộp cây chín và lồng ở chunk lân cận.");
         case "MaceSwap" -> GuiManager.fn_3("Select a mace on descent. Strike manually.", "Cầm chùy khi rơi và tự tay đánh.");
         case "QuickShield" -> GuiManager.fn_3("Use the action key to swap a shield.", "Đổi khiên tay phụ bằng phím riêng.");
         case "DragonImpact" -> GuiManager.fn_3("Spiral flash and impact wave on hits.", "Vòng sáng xoắn khi đánh trúng.");
         case "PrismTrail" -> GuiManager.fn_3("Leave fading light tiles as you move.", "Ô sáng mờ dần sau bước chân.");
         case "StarOrbit" -> GuiManager.fn_3("Spin gold and jade stars around the target.", "Sao vàng và ngọc quanh mục tiêu.");
         case "VictoryWings" -> GuiManager.fn_3("Light wings when a target falls.", "Cánh sáng khi mục tiêu gục.");
         case "DuelMeter" -> GuiManager.fn_3("Streak, attack charge and shield status.", "Chuỗi đòn, hồi lực và trạng thái khiên.");
         case "ArmorAlert" -> GuiManager.fn_3("Warn when armor durability is low.", "Báo từng món giáp sắp hỏng.");
         case "FastXP" -> GuiManager.fn_3("Hold Use with XP bottles in your main hand.", "Giữ Dùng với chai XP ở tay chính.");
         case "SusFarm" -> GuiManager.fn_3("Count mature crops per chunk.", "Báo cụm cây đã chín trong chunk.");
         case "AnchorExploder" -> GuiManager.fn_3("Activate a charged anchor with a designated hand slot.", "Kích nổ neo đã nạp bằng ô đã chọn.");
         case "AnchorPlacer" -> GuiManager.fn_3("Place a respawn anchor at the crosshair.", "Đặt neo tại tâm ngắm bằng phím.");
         case "AnchorPearlCatch" -> GuiManager.fn_3("Prepare an anchor near an estimated pearl landing.", "Đặt neo gần điểm ngọc sắp rơi nếu trong tầm.");
         case "AntiAction" -> GuiManager.fn_3("Block risky bed, anchor and food uses. Sneak to override.", "Chặn dùng nhầm giường, neo và táo. Cúi để bỏ qua.");
         case "AntiWeb" -> GuiManager.fn_3("Use water or a sword to get out of a cobweb.", "Thoát mạng nhện bằng nước hoặc kiếm.");
         case "AutoAnchor" -> GuiManager.fn_3("Find a placement beside a nearby target and charge the anchor.", "Chọn chỗ đặt và nạp neo cạnh mục tiêu.");
         case "AutoDrain" -> GuiManager.fn_3("Collect visible water or lava sources using empty buckets.", "Dùng xô rỗng lấy nước hoặc dung nham gần bạn.");
         case "AutoElytra" -> GuiManager.fn_3("Equip wings during a fall and swap back on landing.", "Mặc cánh khi rơi và trả giáp khi tiếp đất.");
         case "AutoObbyCrystal" -> GuiManager.fn_3("Choose a spot, place obsidian, then use a crystal.", "Chọn vị trí, đặt hắc diện thạch rồi đặt pha lê.");
         case "AutoSafeCart" -> GuiManager.fn_3("Place cover between you and a nearby TNT cart.", "Đặt khối che giữa bạn và xe TNT.");
         case "Backtrack" -> GuiManager.fn_3("Draw recent target positions locally.", "Vẽ lại những vị trí vừa đi qua của mục tiêu.");
         case "BlockHelper" -> GuiManager.fn_3("Guide near-miss placements to the closest visible face.", "Căn cú đặt hụt mép vào mặt khối gần nhất.");
         case "BowSpam" -> GuiManager.fn_3("While holding use, fire and draw again after a chosen delay.", "Giữ dùng để tự nhả và kéo lại cung theo nhịp.");
         case "CartAura" -> GuiManager.fn_3("Strike nearby minecarts in reach.", "Tự đánh xe mỏ ở trong tầm.");
         case "CartPearlCatch" -> GuiManager.fn_3("Prepare a rail and TNT cart near a pearl landing.", "Đón điểm ngọc rơi bằng ray và xe TNT.");
         case "CobwebPlacer" -> GuiManager.fn_3("Place a cobweb on the aimed surface using one key.", "Đặt mạng nhện tại tâm ngắm bằng một phím.");
         case "GhostPlace" -> GuiManager.fn_3("Place on a visible block behind the targeted entity.", "Đặt khối sau mục tiêu thay vì tương tác với họ.");
         case "HitFix" -> GuiManager.fn_3("Avoid duplicate swings and attacks below cooldown.", "Lọc đòn trùng hoặc chưa hồi đủ lực.");
         case "HitFlick" -> GuiManager.fn_3("Hold attack while flicking onto a player.", "Giữ đánh khi tự lia tâm vào người chơi.");
         case "HitSelect" -> GuiManager.fn_3("Skip the early part of a target's hurt window.", "Bỏ qua đòn khi mục tiêu vừa nhận sát thương.");
         case "HitWeb" -> GuiManager.fn_3("Place a cobweb near the predicted position after a hit.", "Đặt mạng nhện theo hướng văng sau cú đánh.");
         case "Hitboxes" -> GuiManager.fn_3("Widen local aim tolerance within normal reach.", "Mở rộng vùng bắt tâm trong tầm đánh gốc.");
         case "KeyLava" -> GuiManager.fn_3("Tap to place and recover lava. Hold to leave it.", "Chạm để đổ rồi thu dung nham, giữ để đổ.");
         case "KillAura" -> GuiManager.fn_3("Attack reachable targets by distance, health or angle.", "Đánh mục tiêu theo khoảng cách, máu hoặc góc.");
         case "KeepSprint" -> GuiManager.fn_3("Resume sprinting after a hit when movement allows.", "Giữ chạy nhanh sau cú đánh nếu đủ điều kiện.");
         case "NoMissDelay" -> GuiManager.fn_3("Shorten the client pause after a missed swing.", "Giảm thời gian chờ sau khi đánh hụt.");
         case "PearlFollow" -> GuiManager.fn_3("Aim at the predicted landing point to throw a pearl.", "Tự ngắm vào điểm rơi dự kiến để ném ngọc.");
         case "Piercing" -> GuiManager.fn_3("Target through grass and other non-colliding blocks.", "Nhắm qua cỏ hoặc khối không có va chạm.");
         case "PredictDoubleHand" -> GuiManager.fn_3(
            "Select a spare totem when health or crystal risk warrants it.", "Chọn vật tổ ở tay chính khi có nguy cơ mất máu."
         );
         case "AnchorHitCrystal" -> GuiManager.fn_3(
            "Hold to activate an anchor, then aim at a crystal or base.", "Giữ dùng để nổ neo, sau đó ngắm pha lê hoặc bệ."
         );
         case "SafeAnchorV1" -> GuiManager.fn_3(
            "Try cover, select a totem, activate and return to your slot.", "Thử đặt chắn, chọn vật tổ, nổ neo và trả ô cũ."
         );
         case "AutoDTap" -> GuiManager.fn_3("Follow a confirmed hit with a base and crystal combo.", "Đánh trúng rồi đặt bệ và phá pha lê đúng nhịp.");
         case "AutoCrystalV2" -> GuiManager.fn_3(
            "Use a base to place and break its crystal with separate timers.", "Giữ dùng trên bệ, chỉnh riêng nhịp đặt và phá pha lê."
         );
         case "AutoHitCrystalV2" -> GuiManager.fn_3("Aim at one crystal near the opponent you just hit.", "Ngắm pha lê cạnh mục tiêu vừa trúng đòn để phá.");
         case "InventoryTotemV1" -> GuiManager.fn_3("V1 3.4.0 · Use slot 6 first. Refill after offhand pop.", "V1 3.4.0 · Ưu tiên ô 6. Bù sau khi tay phụ nổ.");
         case "HoverTotem" -> GuiManager.fn_3("Move the hovered totem to your offhand.", "Rê chuột lên vật tổ trong túi để đổi sang tay phụ.");
         case "AutoPot" -> GuiManager.fn_3("Look down to throw a healing potion at low health.", "Nhìn xuống để tự ném thuốc hồi máu khi máu thấp.");
         case "SilentAim" -> GuiManager.fn_3("Correct near misses in a narrow cone without moving the view.", "Hỗ trợ đánh lệch nhẹ mà không xoay màn hình.");
         case "SwapHit" -> GuiManager.fn_3("Equip a sword for a hit and return to the same slot.", "Đổi sang kiếm khi đánh rồi trả ô cũ.");
         case "TotemHit" -> GuiManager.fn_3("Use a sprint hit against a target holding a totem.", "Đánh chạy đà khi đối thủ cầm vật tổ.");
         case "PvPOverlay" -> GuiManager.fn_3("Armor by the hotbar and purple ground outlines.", "Giáp cạnh thanh nhanh và viền tím trên mặt đất.");
         case "AimAssist" -> GuiManager.fn_3("Hold attack to guide the camera toward a nearby target.", "Giữ đánh để hướng camera về mục tiêu gần.");
         case "AnchorMacroV1" -> GuiManager.fn_3("Charge and cover with glowstone. Activation is optional.", "Nạp và chắn bằng đá phát sáng, tùy chọn kích nổ.");
         case "AutoAggroPearl" -> GuiManager.fn_3("Hold use with a pearl to follow another throw.", "Giữ dùng khi cầm ngọc để ném theo quỹ đạo ngọc khác.");
         case "AutoCart" -> GuiManager.fn_3("Place a rail then a TNT minecart on the same spot.", "Một phím đặt ray rồi đặt xe TNT.");
         case "AutoClicker" -> GuiManager.fn_3("Hold attack while aiming at your target.", "Giữ nút đánh khi trỏ vào mục tiêu.");
         case "AutoHitCrystal" -> GuiManager.fn_3("Time crystal hits using the target hurt timer.", "Canh nhịp phá pha lê theo lúc đối thủ trúng đòn.");
         case "AutoHotbar" -> GuiManager.fn_3("Organizes your hotbar one slot at a time.", "Tự sắp xếp lần lượt các ô thanh nhanh.");
         case "AutoWTap" -> GuiManager.fn_3("Briefly release forward after a sprint hit.", "Tạm nhả tiến sau đòn chạy nước rút.");
         case "AirplaceOptimizer" -> GuiManager.fn_3(
            "Use a charged anchor once while holding another anchor.", "Cầm neo và nhấn dùng để kích neo đã nạp một lần."
         );
         case "AutoJumpReset" -> GuiManager.fn_3(
            "Jump when hit on the ground, using the chosen chance.", "Khi đứng trên đất và trúng đòn, tự nhảy theo tỉ lệ đã chọn."
         );
         case "AutoShieldDisabler" -> GuiManager.fn_3("Switch to an axe against a raised shield.", "Đổi sang rìu khi đối thủ giơ khiên.");
         case "TotemGuard" -> GuiManager.fn_3(
            "Equip a spare totem in your offhand without opening a screen.", "Bù tay phụ trực tiếp khi chế độ hai ô đang tắt."
         );
         case "AutoTrap" -> GuiManager.fn_3("Hold use to build an obsidian trap beside a target.", "Giữ dùng để đặt hắc diện thạch quanh mục tiêu.");
         case "AutoXP" -> GuiManager.fn_3("Hold use while aiming XP bottles at the floor.", "Cầm chai kinh nghiệm, nhìn xuống đất và giữ dùng.");
         case "Criticals" -> GuiManager.fn_3("Hold attack to jump and strike while falling.", "Giữ đánh để nhảy và đánh khi rơi xuống.");
         case "AutoCrystal" -> GuiManager.fn_3("Place on a targeted base and break the spawned crystal.", "Đặt và phá pha lê trên bệ đang ngắm.");
         case "CrystalOptimizer" -> GuiManager.fn_3(
            "Avoid hitting the same crystal repeatedly while waiting for it to break.", "Tránh đánh lặp vào cùng pha lê khi chờ nó vỡ."
         );
         case "TriggerBot" -> GuiManager.fn_3(
            "Attack when the crosshair is on target and the swing is ready.", "Đánh khi tâm ngắm trúng mục tiêu và đủ hồi đòn."
         );
         case "AutoShield" -> GuiManager.fn_3("Equip a shield in your offhand to guard near a target.", "Cầm khiên ở tay phụ để tự đỡ khi mục tiêu đến gần.");
         case "AutoSword" -> GuiManager.fn_3("Hold attack while aiming at your target.", "Giữ nút đánh khi trỏ vào mục tiêu.");
         case "KeyPearl" -> GuiManager.fn_3(
            "Use the action key with an ender pearl on your hotbar.", "Đặt ngọc Ender trên thanh nhanh rồi nhấn phím thực hiện."
         );
         case "RealHitBox" -> GuiManager.fn_3("Outlines the actual collision boxes of nearby entities.", "Vẽ khung va chạm thật của các thực thể ở gần.");
         case "TargetHUD" -> GuiManager.fn_3("Shows details about the target, including health and armor.", "Hiện máu, giáp và thông tin của mục tiêu.");
         case "PearlTrajectory" -> GuiManager.fn_3(
            "Preview the flight and estimated landing point of your pearl.", "Xem trước đường bay và điểm rơi dự kiến của ngọc Ender."
         );
         case "AutoFirework" -> GuiManager.fn_3(
            "Press the action key while gliding with rockets on your hotbar.", "Khi bay bằng cánh, nhấn phím thực hiện để dùng pháo trên thanh nhanh."
         );
         case "AutoJump" -> GuiManager.fn_3("Jump over obstacles while moving forward on the ground.", "Tự nhảy khi đi tới và chạm vật cản.");
         case "AutoSwim" -> GuiManager.fn_3("Stay afloat in water. Sneak to dive.", "Tự nổi khi ở trong nước. Nhấn phím đi rón rén để lặn.");
         case "AutoTrident" -> GuiManager.fn_3(
            "Hold use in rain or water to repeat Riptide.", "Giữ nút dùng khi ở dưới nước hoặc trời mưa để lướt bằng đinh ba Sóng dữ."
         );
         case "AutoWalk" -> GuiManager.fn_3("Keep moving forward until you turn this module off.", "Tự đi thẳng về phía trước cho đến khi tắt.");
         case "ElytraGlide" -> GuiManager.fn_3(
            "Wear elytra and use a rocket in your main hand to take off.", "Mặc cánh, cầm pháo ở tay chính rồi nhấn dùng để cất cánh."
         );
         case "ElytraSwap" -> GuiManager.fn_3("Use the action key to swap your elytra and chestplate.", "Nhấn phím thực hiện để đổi giữa cánh và giáp ngực.");
         case "Freecam" -> GuiManager.fn_3("Move the camera independently to inspect loaded terrain.", "Di chuyển máy quay tự do để xem khu vực đã tải.");
         case "FreeLook" -> GuiManager.fn_3("Look around without changing the direction of movement.", "Nhìn xung quanh mà vẫn giữ hướng di chuyển.");
         case "KeyWindCharge" -> GuiManager.fn_3(
            "Use the action key with a wind charge on the hotbar.", "Đặt cầu gió trên thanh nhanh rồi nhấn phím thực hiện."
         );
         case "SafeWalk" -> GuiManager.fn_3(
            "Sneak when approaching an edge. Watch your footing.", "Tự đi rón rén khi đến gần mép khối. Vẫn cần chú ý chỗ đặt chân."
         );
         case "Sprint" -> GuiManager.fn_3("Sprint automatically when moving forward.", "Tự chạy nhanh khi tiến về phía trước.");
         case "BlockNotifier" -> GuiManager.fn_3("Watch for block IDs separated by commas.", "Nhập mã các khối muốn theo dõi, cách nhau bằng dấu phẩy.");
         case "ChunkBorders" -> GuiManager.fn_3("Toggle the game's chunk boundary lines.", "Hiện đường ranh giới giữa các chunk.");
         case "GlazedV5" -> GuiManager.fn_3("Marks glazed terracotta blocks in loaded chunks.", "Đánh dấu đất nung tráng men trong chunk đã tải.");
         case "HoleESP" -> GuiManager.fn_3("Highlight nearby shafts according to size and depth.", "Đánh dấu hố ở gần theo kích thước và độ sâu.");
         case "OreSim" -> GuiManager.fn_3(
            "Estimate ore locations from a seed. Results may differ from the world.", "Ước tính vị trí quặng từ seed. Kết quả có thể lệch so với thực tế."
         );
         case "PistonESP" -> GuiManager.fn_3("Locate normal, sticky and moving pistons.", "Đánh dấu pít-tông thường, pít-tông dính và pít-tông đang di chuyển.");
         case "RegionMap" -> GuiManager.fn_3(
            "Show loaded chunks and nearby results on a small grid.", "Hiện các chunk đã tải và kết quả ở gần trên bản đồ ô vuông."
         );
         case "RotatedDeepslateESP" -> GuiManager.fn_3(
            "Highlight deepslate with a horizontal block axis.", "Đánh dấu đá bảng sâu được đặt theo trục nằm ngang."
         );
         case "SpawnerESP" -> GuiManager.fn_3("Spawner boxes, distance labels and columns.", "Vẽ cột, tên lồng và khoảng cách.");
         case "SpawnerProtect" -> GuiManager.fn_3(
            "Warns when players approach a spawner you are watching.", "Cảnh báo khi có người chơi đến gần lồng sinh quái đang theo dõi."
         );
         case "StorageESP" -> GuiManager.fn_3(
            "Highlight storage blocks with a separate color for each type.", "Đánh dấu khối chứa đồ bằng màu riêng cho từng loại."
         );
         case "SweetBerryESP" -> GuiManager.fn_3("Locate fully grown sweet berry bushes.", "Tìm bụi quả mọng ngọt đã chín.");
         case "Waypoint" -> GuiManager.fn_3(
            "Mark your current X and Z or enter coordinates to track distance.", "Lưu vị trí hiện tại hoặc nhập X và Z để xem khoảng cách đến điểm đích."
         );
         case "BlockESP" -> GuiManager.fn_3(
            "Open Colors to add blocks and pick individual colors.", "Mở Bảng màu để thêm khối và chọn màu riêng cho từng loại."
         );
         case "BlockOutline" -> GuiManager.fn_3("Customize the border and fill of the block under your crosshair.", "Chỉnh viền và màu nền của khối đang ngắm.");
         case "Fullbright" -> GuiManager.fn_3("Brighten the scene on your screen in dark areas.", "Tăng độ sáng hiển thị khi đi vào vùng tối.");
         case "MobESP" -> GuiManager.fn_3("Give each group of creatures a different outline color.", "Đặt màu viền riêng cho từng nhóm sinh vật.");
         case "NameTags" -> GuiManager.fn_3(
            "Choose names and details to show above objects and players.", "Chọn thông tin hiện phía trên người chơi và vật thể."
         );
         case "PlayerESP" -> GuiManager.fn_3("Boxes, corners and health bars", "Khung 3D, góc và thanh máu");
         case "SwingSpeed" -> GuiManager.fn_3("Change the speed of the hand animation on your screen.", "Chỉnh tốc độ hoạt ảnh vung tay trên màn hình.");
         case "CordSnapper" -> GuiManager.fn_3(
            "Press the action key to copy coordinates and dimension locally.", "Nhấn phím thực hiện để sao chép tọa độ và chiều không gian."
         );
         case "FastPlace" -> GuiManager.fn_3(
            "Adjust the wait between uses of selected blocks or items.", "Chỉnh thời gian chờ giữa các lần dùng khối hoặc vật phẩm đã chọn."
         );
         case "Friends" -> GuiManager.fn_3("Manage protected names here or through Socials.", "Chỉnh danh sách bạn ở đây hoặc trong mục Bạn bè.");
         case "LowHealthAlert" -> GuiManager.fn_3("Warn when your health reaches the selected threshold.", "Cảnh báo khi máu giảm tới ngưỡng đã chọn.");
         case "MiddleClickFriend" -> GuiManager.fn_3(
            "Middle-click a player to add or remove them from friends.", "Nhấn chuột giữa vào người chơi để thêm hoặc xóa bạn."
         );
         case "NameProtect" -> GuiManager.fn_3("Substitute a chosen name on supported local displays.", "Thay tên của bạn trên các giao diện cục bộ có hỗ trợ.");
         case "Radio" -> GuiManager.fn_3("Supply a compatible audio stream in Stream URL.", "Nhập đường dẫn âm thanh được Java hỗ trợ vào Stream URL.");
         case "SkinProtect" -> GuiManager.fn_3(
            "Set a Minecraft username to preview its skin locally.", "Nhập tên người chơi Minecraft để xem trang phục trên máy của bạn."
         );
         case "AutoArmor" -> GuiManager.fn_3("Equip armor from your inventory into empty armor slots.", "Tự mặc giáp từ túi đồ vào các ô giáp còn trống.");
         case "AutoEat" -> GuiManager.fn_3("Eat available food when health or hunger drops low.", "Tự ăn thức ăn sẵn có khi máu hoặc thanh thức ăn xuống thấp.");
         case "AutoFish" -> GuiManager.fn_3(
            "Cast once and hold the rod. A dipping bobber triggers reeling.", "Quăng câu lần đầu và giữ cần. Phao chìm sẽ kích hoạt kéo câu."
         );
         case "AutoMine" -> GuiManager.fn_3("Mine the block in your crosshair.", "Đào khối trong tâm ngắm, tự điều khiển góc nhìn.");
         case "AutoRefill" -> GuiManager.fn_3(
            "Refill a newly empty hotbar slot with a matching stack.", "Lấp ô thanh nhanh vừa hết đồ bằng vật phẩm cùng loại trong túi."
         );
         case "AutoRespawn" -> GuiManager.fn_3(
            "Choose how long to wait at the death screen. 20 ticks is about 1 s.", "Chọn thời gian chờ hồi sinh. 20 tick tương đương khoảng một giây."
         );
         case "SusChunkFinder" -> GuiManager.fn_3(
            "Score crop maturity, vines, hives, and signs of construction.", "Chấm điểm cây trưởng thành, tổ ong và dấu hiệu xây dựng."
         );
         case "MZSusChunkFinder" -> GuiManager.fn_3(
            "Spot mature amethyst, full hives and tall kelp near the surface.", "Dò cụm tím lớn, tổ ong đầy mật và tảo cao gần mặt nước."
         );
         case "AutoBaseMine" -> GuiManager.fn_3("Pickaxe + B, scroll depth, B again. Use to dig.", "Cầm cúp, bấm B, lăn chỉnh sâu, B chốt. Dùng để đào.");
         case "ChunkFinder" -> GuiManager.fn_3(
            "Inspect cavities, unusual blocks and growth in loaded chunks.", "Dò hốc kín, khối lạ và cây cao trong chunk đã tải."
         );
         case "PlayersChunkFinder" -> GuiManager.fn_3(
            "Show other players by chunk. Block activity is only a clue.", "Gom người chơi theo chunk. Thay đổi khối chỉ là gợi ý."
         );
         case "AutoBuild" -> GuiManager.fn_3("Walk, aim and build. Use a block or stick.", "Tự đi, ngắm và đặt. Cầm khối xây mẫu, gậy xây tệp.");
         case "CrystalMacro" -> GuiManager.fn_3(
            "Use an obsidian or crystal stack to start a crystal sequence.", "Bấm dùng với hắc diện thạch hoặc pha lê để chạy chuỗi."
         );
         case "AutoTool" -> GuiManager.fn_3("Select a tool on the first hit", "Chọn dụng cụ ngay cú đầu");
         case "AutoTorch" -> GuiManager.fn_3(
            "Keep torches on the hotbar to place one in low block light.", "Để đuốc trên thanh nhanh để tự đặt khi ánh sáng từ khối quá thấp."
         );
         case "ItemDropper" -> GuiManager.fn_3(
            "Drops matching stacks from your inventory in singleplayer only.", "Thả cả chồng vật phẩm đã chọn từ túi đồ. Chỉ hoạt động khi chơi đơn."
         );
         case "PotionRefill" -> GuiManager.fn_3(
            "Open your inventory to move potions to empty hotbar slots.", "Mở túi đồ để chuyển thuốc vào ô trống trên thanh nhanh."
         );
         case "CoveredHoleESP" -> GuiManager.fn_3("Capped vertical air shafts", "Hố đứng có nắp che");
         case "OneByOneHoles" -> GuiManager.fn_3("Sealed single-block air pockets", "Ô không khí kín kích thước 1×1");
         case "ItemESP" -> GuiManager.fn_3("Highlight dropped stacks", "Đánh dấu đồ rơi trên đất");
         default -> GuiManager.fn_3("Select a setting to edit it.", "Chọn một mục để chỉnh sửa.");
      };
   }
}
