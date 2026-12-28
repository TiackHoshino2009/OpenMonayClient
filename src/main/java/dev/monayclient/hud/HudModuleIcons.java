package dev.monayclient.hud;

import dev.monayclient.gui.GuiCanvas;
import dev.monayclient.gui.GuiManager;
import dev.monayclient.module.Module;
import dev.monayclient.scan.ScanHelper_18;
import dev.monayclient.scan.SusChunkFinderModule;
import dev.monayclient.scan.WaypointHudOverlay;
import java.util.ArrayDeque;
import java.util.Deque;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.sound.SoundManager;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2fStack;

public final class HudModuleIcons {
   private static final SoundEvent field_1 = SoundEvent.of(Identifier.of("monayclient", "toggle.on"));
   private static final SoundEvent field_2 = SoundEvent.of(Identifier.of("monayclient", "toggle.off"));
   private static final Deque<HudModuleRow> field_3 = new ArrayDeque<>();
   private static long field_4;

   private HudModuleIcons() {
   }

   private static long fn_1() {
      return System.nanoTime() / 1000000L;
   }

   public static long fn_2() {
      return field_4;
   }

   private static Item fn_3(Module var0) {
      return switch (var0.name()) {
         case "StorageESP" -> Items.CHEST;
         case "AutoDTap", "AutoCrystalV2", "AutoHitCrystalV2", "AutoCrystal", "AutoHitCrystal", "AutoObbyCrystal" -> Items.END_CRYSTAL;
         case "AnchorHitCrystal", "SafeAnchorV1", "AnchorMacroV1", "AutoAnchor" -> Items.RESPAWN_ANCHOR;
         case "AutoPot" -> Items.SPLASH_POTION;
         case "TotemGuard", "InventoryTotemV1", "HoverTotem" -> Items.TOTEM_OF_UNDYING;
         case "PlayerESP", "NameTags" -> Items.PLAYER_HEAD;
         case "SpawnerESP", "SpawnerProtect" -> Items.SPAWNER;
         case "AutoTool", "AutoMine" -> Items.DIAMOND_PICKAXE;
         case "BlockESP", "BlockOutline" -> Items.DIAMOND_ORE;
         case "Freecam", "FreeLook" -> Items.ENDER_EYE;
         case "Fullbright" -> Items.GLOWSTONE;
         case "FastPlace" -> Items.GRASS_BLOCK;
         case "AutoEat" -> Items.GOLDEN_APPLE;
         case "ItemESP" -> Items.DIAMOND;
         case "ElytraSwap", "ElytraGlide" -> Items.ELYTRA;
         case "RegionMap" -> Items.COMPASS;
         default -> switch (var0.category()) {
            case COMBAT -> Items.DIAMOND_SWORD;
            case MOVEMENT -> Items.FEATHER;
            case RENDER -> Items.SPYGLASS;
            case HUD -> Items.COMPASS;
            default -> Items.REDSTONE;
         };
      };
   }

   public static boolean fn_4(Module var0) {
      boolean var1 = !var0.enabled();
      var0.setEnabled(var1);
      if (var0.enabled() != var1) {
         return false;
      }

      fn_7(var0.name(), GuiManager.fn_4(var0), var1, var0 instanceof SusChunkFinderModule, fn_3(var0));
      return true;
   }

   public static void fn_5() {
      fn_7("all", "All modules", false, false, Items.LEVER);
   }

   public static void fn_6(boolean var0) {
      fn_7("demo", "Storage ESP", var0, false, Items.CHEST);
   }

   private static void fn_7(String var0, String var1, boolean var2, boolean var3, Item var4) {
      field_4++;
      if (GuiManager.field_14) {
         SoundManager var5 = MinecraftClient.getInstance().getSoundManager();
         var5.play(PositionedSoundInstance.ui(var2 ? field_1 : field_2, 1.0F, 0.42F));
      }

      if (!GuiManager.field_19) {
         field_3.clear();
      } else {
         field_3.removeIf(var1x -> var1x.id().equals(var0));
         field_3.addFirst(new HudModuleRow(var0, BitmapPixelFont.fn_6(var1), var2, var3, new ItemStack(var4), fn_1()));

         while (field_3.size() > 3) {
            field_3.removeLast();
         }
      }
   }

   public static void fn_8() {
      field_3.clear();
   }

   public static void fn_9(DrawContext var0) {
      if (!field_3.isEmpty()) {
         if (!GuiManager.field_19) {
            field_3.clear();
         } else {
            int var1 = var0.getScaledWindowWidth();
            int var2 = var0.getScaledWindowHeight();
            long var3 = fn_1();
            long var5 = 2050L;
            field_3.removeIf(var4 -> var3 - var4.start() >= var5);
            if (!field_3.isEmpty()) {
               boolean var7 = true;
               boolean var8 = true;
               float var9 = Math.min(0.86F, Math.min((var1 - 14) / 192.0F, var2 / 188.0F));
               float var10 = 192.0F * var9;
               float var11 = 41.0F * var9;
               float var12 = 7.0F;
               boolean var13 = MinecraftClient.getInstance().currentScreen != null;
               float var14 = !var13 && var1 < 2.0F * (var10 + 112.0F) ? 55.0F : 0.0F;
               float var15 = var8 ? var2 - var11 - var12 - var14 : var12;
               if (!var13 && !var8 && var7 && WaypointHudOverlay.fn_2()) {
                  var15 += 66.0F;
               }

               int var16 = 0;

               for (HudModuleRow var18 : field_3) {
                  float var19 = (float)(var3 - var18.start());
                  float var20 = GuiManager.field_13 ? Math.clamp(Math.min(var19 / 220.0F, ((float)var5 - var19) / 175.0F), 0.0F, 1.0F) : 1.0F;
                  float var21 = (var10 + 9.0F) * (1.0F - var20) * (1.0F - var20) * (1.0F - var20);
                  float var22 = var7 ? var1 - var12 - var10 + var21 : var12 - var21;
                  float var23 = var15 + (var8 ? -1 : 1) * (var11 + 4.0F) * var16++;
                  if (var23 < 2.0F || var23 + var11 > var2 - 2) {
                     break;
                  }

                  fn_10(var0, var18, var22, var23, var9, var19 / (float)var5, GuiManager.field_13);
               }
            }
         }
      }
   }

   private static void fn_10(DrawContext var0, HudModuleRow var1, float var2, float var3, float var4, float var5, boolean var6) {
      int var7 = var1.on() ? -43305 : -4282374;
      Matrix3x2fStack var8 = var0.getMatrices();
      var8.pushMatrix();

      try {
         var8.translate(var2, var3);
         var8.scale(var4, var4);
         GuiCanvas var9 = new GuiCanvas(var0);

         try {
            var9.round(0.0F, 1.5F, 192.0F, 41.0F, 8.0F, 923336720);
            var9.panel(0.0F, 0.0F, 192.0F, 41.0F, 8.0F, var1.on() ? -1992352441 : -1992872616, -1005582052);
            var9.round(2.0F, 2.0F, 188.0F, 37.0F, 6.0F, 554238738);
            var9.round(6.5F, 6.0F, 29.0F, 29.0F, 7.0F, 1393034512);
            var9.round(9.0F, 8.5F, 24.0F, 24.0F, 7.0F, GuiCanvas.fn_5(var7, 25));
            if (var6 && var5 < 0.48F) {
               float var10 = -30.0F + var5 * 480.0F;
               var9.clip(6.0F, 2.0F, 180.0F, 37.0F);

               for (int var11 = 0; var11 < 9; var11++) {
                  float var12 = var10 + var11 * 2.7F;
                  if (var12 > 7.0F && var12 < 159.0F) {
                     var9.stroke(var12, 3.0F, var12 + 23.0F, 38.0F, 2.7F, GuiCanvas.fn_5(var7, 12 + 4 * (4 - Math.abs(4 - var11))));
                  }
               }

               var9.resetClip();
            }

            float var20 = 8.1F;
            BitmapPixelFont.fn_5(var9, var1.title(), 41.4F, 14.6F, var20, 143.0F, -1441724391);
            BitmapPixelFont.fn_5(var9, var1.title(), 41.0F, 14.0F, var20, 143.0F, -2049);
            String var21 = var1.on() ? "ENABLED" : "DISABLED";
            float var22 = BitmapPixelFont.fn_4(var21, 7.3F);
            var9.round(37.5F, 21.0F, var22 + 8.0F, 13.0F, 5.0F, GuiCanvas.fn_5(var7, 30));
            BitmapPixelFont.fn_5(var9, var21, 41.6F, 27.8F, 7.3F, 134.0F, GuiCanvas.fn_5(var7, 85));
            BitmapPixelFont.fn_5(var9, var21, 41.0F, 27.2F, 7.3F, 134.0F, var7);
            if (var6) {
               var9.round(7.0F, 39.0F, Math.max(0.0F, 178.0F * (1.0F - var5)), 1.0F, 0.5F, GuiCanvas.fn_5(var7, 154));
            }

            if (var1.flag()) {
               ScanHelper_18.fn_1(var9, 21.0F, 20.0F, 0.88F, GuiManager.field_13);
            }
         } catch (Throwable var18) {
            try {
               var9.close();
            } catch (Throwable var17) {
               var18.addSuppressed(var17);
            }

            throw var18;
         }

         var9.close();
         if (!var1.flag()) {
            var8.translate(11.0F, 10.5F);
            var8.scale(1.25F, 1.25F);
            var0.drawItem(var1.icon(), 0, 0);
         }
      } finally {
         var8.popMatrix();
      }
   }
}
