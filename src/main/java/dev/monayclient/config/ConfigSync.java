package dev.monayclient.config;

import dev.monayclient.MonayClient;
import dev.monayclient.gui.GuiManager;
import dev.monayclient.module.Module;
import dev.monayclient.setting.Setting;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public final class ConfigSync {
   public static final String field_1 = "MZ34-";
   private static final Set<String> field_2 = Set.of(
      "DqrHUD",
      "NoBounce",
      "Prevent",
      "DqrESP",
      "AutoTotemHit",
      "Macro198",
      "LootYeeter",
      "Glow",
      "QuickStrike",
      "WalksyOptimizer",
      "AnchorMacroV2",
      "AutoNethPot",
      "StunSlam",
      "Radium",
      "CrateBuyer",
      "SilentHomeSetter",
      "AhSell",
      "SpawnerDropper",
      "AutoBoneOrder",
      "AutoTreeFarmer",
      "SafeCart",
      "AntiAFK",
      "AuctionSniper",
      "CartTrap",
      "LegitTridentFly",
      "AutoLava",
      "FakeScoreboard",
      "ShopBuyer",
      "AutoSell",
      "HideScoreboard",
      "AutoShulker",
      "AutoReconnect",
      "StreamerMode",
      "StatsHider",
      "MediaBaseFinder",
      "AntiVanish",
      "CaveAnalyzer",
      "SpotifyLyrics",
      "FakeStats",
      "Friends",
      "NameProtect",
      "SkinProtect",
      "Radio",
      "Waypoint",
      "OreSim",
      "SeedChunkFinder",
      "AutoBuild",
      "Printer",
      "BuildStorage",
      "BuildMarket",
      "BuildRange",
      "BuildMaterials",
      "ItemDropper"
   );
   private final Map<String, String> field_3;
   private static ConfigSync field_4;

   private ConfigSync(Map<String, String> var1) {
      this.field_3 = Map.copyOf(var1);
   }

   private static boolean fn_1(Setting<?> var0) {
      return !var0.name().equals("DigTunnel") && (!(var0.initial() instanceof String) || var0.name().equals("Blocks") || var0.name().equals("SelectedOres"));
   }

   public static ConfigSync fn_2() {
      TreeMap var0 = new TreeMap();

      for (Module var2 : MonayClient.MODULES.all()) {
         String var3 = var2.name();
         if (!field_2.contains(var3)) {
            if (var2.enabled()) {
               var0.put(var3, "1");
            }

            if (var2.keybind() >= 32) {
               var0.put(var3 + "/key", var2.keybind() + "");
            }

            if (var2.toggleOnRelease()) {
               var0.put(var3 + "/up", "1");
            }

            if (!var2.chatFeedback()) {
               var0.put(var3 + "/quiet", "1");
            }

            for (Setting var5 : var2.settings()) {
               if (fn_1(var5) && !var5.get().equals(var5.initial())) {
                  var0.put(var3 + "/s/" + var5.name(), var5.encode());
               }
            }
         }
      }

      var0.put("@palette", GuiManager.field_22 + "");
      var0.put("@motion", GuiManager.field_13 ? "1" : "0");
      return new ConfigSync(var0);
   }

   public String encode() throws IOException {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();

      try (DataOutputStream var2 = new DataOutputStream(new GZIPOutputStream(var1))) {
         var2.writeInt(1297757185);
         var2.writeInt(this.field_3.size());

         for (Entry var4 : new TreeMap<>(this.field_3).entrySet()) {
            var2.writeUTF((String)var4.getKey());
            var2.writeUTF((String)var4.getValue());
         }
      }

      return "MZ34-" + Base64.getUrlEncoder().withoutPadding().encodeToString(var1.toByteArray());
   }

   public static ConfigSync fn_3(String var0) throws IOException {
      if (var0 != null && var0.length() <= 64000) {
         String var1 = var0.strip();
         if (!var1.startsWith("MZ34-")) {
            throw new IOException("version");
         }

         byte[] var2;
         try {
            var2 = Base64.getUrlDecoder().decode(var1.substring("MZ34-".length()));
         } catch (IllegalArgumentException var14) {
            throw new IOException("base64", var14);
         }

         GZIPInputStream var4 = new GZIPInputStream(new ByteArrayInputStream(var2));

         byte[] var3;
         try {
            var3 = var4.readNBytes(196609);
         } catch (Throwable var13) {
            try {
               var4.close();
            } catch (Throwable var11) {
               var13.addSuppressed(var11);
            }

            throw var13;
         }

         var4.close();
         if (var3.length > 196608) {
            throw new IOException("limit");
         }

         HashMap<String, String> var16 = new HashMap<>();

         try (DataInputStream var5 = new DataInputStream(new ByteArrayInputStream(var3))) {
            if (var5.readInt() != 1297757185) {
               throw new IOException("header");
            }

            int var6 = var5.readInt();
            if (var6 < 2 || var6 > 4096) {
               throw new IOException("count");
            }

            for (int var7 = 0; var7 < var6; var7++) {
               String var8 = var5.readUTF();
               String var9 = var5.readUTF();
               if (var8.length() > 128 || var9.length() > 8192 || var16.put(var8, var9) != null) {
                  throw new IOException("invalid entry");
               }
            }

            if (var5.available() != 0) {
               throw new IOException("length");
            }
         }

         var16.keySet()
            .removeIf(
               var0x -> {
                  String[] var1x = var0x.split("/", 3);
                  if (var1x[0].equals("SusStorage") || var1x[0].equals("SusRedstone")) {
                     return true;
                  } else if (var1x[0].equals("FakePlayer") || var1x[0].equals("JoinBot")) {
                     return true;
                  } else {
                     return !var0x.equals("InventoryTotemV1/s/RefillHotbar")
                           && !var0x.equals("InventoryTotemV1/s/UseHotbarSource")
                           && !var0x.equals("InventoryTotemV1/s/RefillHighlight")
                           && !var0x.equals("TotemGuard/s/WaitForShield")
                        ? var1x.length == 3
                           && var1x[1].equals("s")
                           && var1x[0].startsWith("Sus")
                           && Set.of("Shulkers", "FortifiedBlocks", "Storage", "Redstone").contains(var1x[2])
                        : true;
                  }
               }
            );
         ConfigSync var17 = new ConfigSync(var16);

         try {
            var17.fn_4();
            return var17;
         } catch (IllegalArgumentException var12) {
            throw new IOException("value", var12);
         }
      } else {
         throw new IOException("size");
      }
   }

   private void fn_4() throws IOException {
      HashMap<String, String> var1 = new HashMap<>(this.field_3);
      int var2 = Integer.parseInt((String)var1.remove("@palette"));
      if (var2 >= 0 && var2 < GuiManager.field_4.length && "01".contains(var1.getOrDefault("@motion", "x")) && ((String)var1.remove("@motion")).length() == 1) {
         for (Module var4 : MonayClient.MODULES.all()) {
            String var5 = var4.name();
            if (!field_2.contains(var5)) {
               for (String var7 : List.of(var5, var5 + "/up", var5 + "/quiet")) {
                  String var8 = (String)var1.remove(var7);
                  if (var8 != null && !"1".equals(var8)) {
                     throw new IOException("flag");
                  }
               }

               String var10 = (String)var1.remove(var5 + "/key");
               if (var10 != null) {
                  int var11 = Integer.parseInt(var10);
                  if (var11 < 32 || var11 > 348 || var11 == 344) {
                     throw new IOException("key");
                  }
               }

               for (Setting var13 : var4.settings()) {
                  if (fn_1(var13)) {
                     String var9 = (String)var1.remove(var5 + "/s/" + var13.name());
                     if (var9 != null) {
                        if (var9.indexOf(10) >= 0 || var9.indexOf(13) >= 0 || var9.indexOf(0) >= 0) {
                           throw new IOException("text");
                        }

                        var13.checkEncoding(var9);
                     }
                  }
               }
            }
         }

         if (!var1.isEmpty()) {
            throw new IOException("unknown");
         }
      } else {
         throw new IOException("ui");
      }
   }

   public int enabledCount() {
      return (int)this.field_3.keySet().stream().filter(var0 -> !var0.startsWith("@") && !var0.contains("/")).count();
   }

   public String summary() {
      ArrayList var1 = new ArrayList();

      for (Module var3 : MonayClient.MODULES.all()) {
         if (this.field_3.containsKey(var3.name())) {
            var1.add(GuiManager.fn_4(var3));
         }
      }

      return String.join("  ·  ", var1);
   }

   private void fn_5(boolean var1) {
      for (Module var3 : MonayClient.MODULES.all()) {
         String var4 = var3.name();
         if (!field_2.contains(var4)) {
            if (var1 && var3.enabled() && !this.field_3.containsKey(var4)) {
               var3.setEnabled(false);
            }

            for (Setting var6 : var3.settings()) {
               if (fn_1(var6)) {
                  String var7 = this.field_3.get(var4 + "/s/" + var6.name());
                  if (var7 == null) {
                     var6.reset();
                  } else {
                     var6.decode(var7);
                  }
               }
            }

            var3.setKeybind(Integer.parseInt(this.field_3.getOrDefault(var4 + "/key", "-1")));
            var3.setToggleOnRelease(this.field_3.containsKey(var4 + "/up"));
            var3.setChatFeedback(!this.field_3.containsKey(var4 + "/quiet"));
         }
      }

      GuiManager.field_22 = Integer.parseInt(this.field_3.get("@palette"));
      GuiManager.field_13 = "1".equals(this.field_3.get("@motion"));
      if (var1) {
         for (Module var9 : MonayClient.MODULES.all()) {
            if (this.field_3.containsKey(var9.name())) {
               var9.setEnabled(true);
            }
         }
      }
   }

   public void install(boolean var1) {
      ConfigSync var2 = fn_2();

      try {
         this.fn_5(var1);
         field_4 = var2;
      } catch (RuntimeException var4) {
         var2.fn_5(true);
         throw var4;
      }
   }

   public static boolean fn_6() {
      return field_4 != null;
   }

   public static void fn_7() {
      if (field_4 != null) {
         field_4.fn_5(true);
         field_4 = null;
      }
   }
}
