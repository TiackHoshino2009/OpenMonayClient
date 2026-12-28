package dev.monayclient;

import dev.monayclient.event.EventBus;
import dev.monayclient.event.LifecycleHooks;
import dev.monayclient.gui.CategoryScreen;
import dev.monayclient.gui.GuiManager;
import dev.monayclient.gui.LongVanScreen;
import dev.monayclient.gui.MainMenuScreen;
import dev.monayclient.hud.HudModuleIcons;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleManager;
import dev.monayclient.modules.AutoBaseMineModule;
import dev.monayclient.modules.AutoBuildModule;
import dev.monayclient.modules.AutoEatModule;
import dev.monayclient.modules.AutoFireworkModule;
import dev.monayclient.modules.AutoMineModule;
import dev.monayclient.modules.AutoRespawnModule;
import dev.monayclient.modules.AutoToolModule;
import dev.monayclient.modules.AutoTridentModule;
import dev.monayclient.modules.AutoWalkModule;
import dev.monayclient.modules.BlockESPModule;
import dev.monayclient.modules.BlockNotifierModule;
import dev.monayclient.modules.BlockOutlineModule;
import dev.monayclient.modules.CheckTabGroup;
import dev.monayclient.modules.CometColorGroup;
import dev.monayclient.modules.CordSnapperModule;
import dev.monayclient.modules.DragonElytraModule;
import dev.monayclient.modules.ESPRangeGroup;
import dev.monayclient.modules.ElytraGlideModule;
import dev.monayclient.modules.ElytraSwapModule;
import dev.monayclient.modules.FastPlaceModule;
import dev.monayclient.modules.FastXPModule;
import dev.monayclient.modules.FreeLookModule;
import dev.monayclient.modules.FreecamModule;
import dev.monayclient.modules.FriendsModule;
import dev.monayclient.modules.FullbrightModule;
import dev.monayclient.modules.HealthGroup;
import dev.monayclient.modules.HitToneGroup;
import dev.monayclient.modules.HoleESPModule;
import dev.monayclient.modules.ImpactColorGroup;
import dev.monayclient.modules.ItemDropperModule;
import dev.monayclient.modules.ItemFinderModule;
import dev.monayclient.modules.KeyPearlModule;
import dev.monayclient.modules.KeyWindChargeModule;
import dev.monayclient.modules.KnifeModule;
import dev.monayclient.modules.MapPixelsGroup;
import dev.monayclient.modules.MobESPModule;
import dev.monayclient.modules.ModelPresetGroup;
import dev.monayclient.modules.ModulesHelper_15;
import dev.monayclient.modules.ModulesHelper_5;
import dev.monayclient.modules.ModulesHelper_7;
import dev.monayclient.modules.ModulesHelper_8;
import dev.monayclient.modules.NameProtectModule;
import dev.monayclient.modules.NameTagsModule;
import dev.monayclient.modules.OreSimModule;
import dev.monayclient.modules.PearlTrajectoryModule;
import dev.monayclient.modules.PlayerESPModule;
import dev.monayclient.modules.PotionRefillModule;
import dev.monayclient.modules.RadioModule;
import dev.monayclient.modules.RangeGroup;
import dev.monayclient.modules.RealHitBoxModule;
import dev.monayclient.modules.SelectToolGroup;
import dev.monayclient.modules.SkinProtectModule;
import dev.monayclient.modules.SpawnerESPModule;
import dev.monayclient.modules.SpawnerProtectModule;
import dev.monayclient.modules.SpotifyLyricsModule;
import dev.monayclient.modules.SprintModule;
import dev.monayclient.modules.StorageESPModule;
import dev.monayclient.modules.StreamerModeGroup;
import dev.monayclient.modules.SwingSpeedModule;
import dev.monayclient.modules.TargetHUDModule;
import dev.monayclient.modules.WatermarkGroup;
import dev.monayclient.modules.WingsGroup;
import dev.monayclient.modules.WorkRadiusGroup;
import dev.monayclient.render.ShaderReloadListener;
import dev.monayclient.scan.SusHudOverlay;
import dev.monayclient.scan.WaypointHudOverlay;
import java.util.HashSet;
import java.util.Set;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStarted;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterInit;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterRender;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.option.KeyBinding.Category;
import net.minecraft.client.util.InputUtil.Type;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.resource.ResourceType;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;
import org.slf4j.LoggerFactory;

public final class MonayClient implements ClientModInitializer {
   public static final Category KEYS = Category.create(Identifier.of("monayclient", "keys"));
   private final Set<Integer> held = new HashSet<>();
   public static final ModuleManager MODULES = new ModuleManager();
   public static final EventBus<MinecraftClient> TICKS = new EventBus<>();

   private static <T extends Module> T add(T var0) {
      MODULES.register(var0);
      return (T)var0;
   }

   public void onInitializeClient() {
      ResourceManagerHelper.get(ResourceType.CLIENT_RESOURCES).registerReloadListener(new ShaderReloadListener());
      LifecycleHooks.fn_1();
      RangeGroup.registerModules(MODULES);
      CheckTabGroup.registerModules(MODULES);
      HealthGroup.registerModules(MODULES);
      MapPixelsGroup.registerModules(MODULES);
      ModulesHelper_5.registerModules(MODULES);
      ImpactColorGroup.registerModules(MODULES);
      ModelPresetGroup.registerModules(MODULES);
      ModulesHelper_7.fn_1();
      StreamerModeGroup.registerModules(MODULES);
      SelectToolGroup.registerModules(MODULES);
      WingsGroup.registerModules(MODULES);
      add(KnifeModule.field_1);
      add(new SpotifyLyricsModule());
      ESPRangeGroup.registerModules(MODULES);
      add(new AutoRespawnModule());
      SusHudOverlay.registerModules(MODULES);
      add(new OreSimModule());
      AutoBuildModule var1 = add(new AutoBuildModule());
      WorkRadiusGroup.fn_1(MODULES, var1);
      add(new AutoBaseMineModule());
      AutoBaseMineModule.fn_3();
      add(new SpawnerProtectModule());
      add(new PlayerESPModule());
      add(new ItemDropperModule());
      add(new PotionRefillModule());
      add(new HoleESPModule());
      add(new BlockESPModule());
      add(new BlockNotifierModule());
      add(new AutoMineModule());
      add(new FreecamModule());
      add(new FastPlaceModule());
      add(new FastXPModule());
      add(new AutoEatModule());
      add(new AutoToolModule());
      add(new ElytraGlideModule());
      add(new AutoFireworkModule());
      add(new KeyWindChargeModule());
      add(new KeyPearlModule());
      add(new CordSnapperModule());
      add(new RealHitBoxModule());
      add(new ElytraSwapModule());
      add(new SkinProtectModule());
      add(new SwingSpeedModule());
      HitToneGroup.registerModules(MODULES);
      CometColorGroup.registerModules(MODULES);
      add(DragonElytraModule.field_1);
      add(new ItemFinderModule());
      RadioModule var2 = add(new RadioModule());
      NameTagsModule var3 = add(new NameTagsModule());
      FriendsModule var4 = add(new FriendsModule());
      add(new NameProtectModule());
      var3.setFriends(var1x -> var4.enabled() && var4.isFriend(var1x));
      var3.setNameProtect(NameProtectModule::fn_2);
      TargetHUDModule var5 = add(new TargetHUDModule());
      AttackEntityCallback.EVENT.register((AttackEntityCallback)(var2x, var3x, var4x, var5x, var6) -> {
         if (var3x.isClient() && var2x == MinecraftClient.getInstance().player) {
            if (var4.enabled() && var4.antiAttack.get() && RangeGroup.fn_3(var5x)) {
               return ActionResult.FAIL;
            }

            if (!ModulesHelper_8.fn_3(MinecraftClient.getInstance(), var5x)) {
               return ActionResult.FAIL;
            }

            if (var5x instanceof PlayerEntity var7) {
               var5.onAttack(var7);
            }

            RangeGroup.fn_6(MinecraftClient.getInstance(), var5x);
            ImpactColorGroup.fn_4(MinecraftClient.getInstance(), var5x);
         }

         return ActionResult.PASS;
      });
      add(new FullbrightModule());
      HudRenderCallback.EVENT.register((HudRenderCallback)(var0, var1x) -> {
         MinecraftClient var2x = MinecraftClient.getInstance();
         if (!StreamerModeGroup.fn_1() && var2x.currentScreen == null && var2x.player != null && !var2x.options.hudHidden) {
            WaypointHudOverlay.fn_3(var2x, var0);
            HudModuleIcons.fn_9(var0);
         }
      });
      add(new AutoWalkModule());
      add(new AutoTridentModule());
      add(new SprintModule());
      add(new BlockOutlineModule());
      add(new StorageESPModule());
      add(new SpawnerESPModule());
      add(new MobESPModule());
      add(new FreeLookModule());
      add(new PearlTrajectoryModule());
      WatermarkGroup.registerModules(MODULES);
      GuiManager.fn_7();
      GuiManager.field_9 = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.monayclient.open", Type.KEYSYM, 344, KEYS));
      GuiManager.field_11 = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.monayclient.build", Type.KEYSYM, 74, KEYS));
      GuiManager.field_10 = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.monayclient.quick", Type.KEYSYM, 71, KEYS));
      ScreenEvents.AFTER_INIT
         .register(
            (AfterInit)(var0, var1x, var2x, var3x) -> {
               if (!StreamerModeGroup.fn_1() && (var1x instanceof GameMenuScreen || var1x instanceof TitleScreen)) {
                  ButtonWidget var4x = ButtonWidget.builder(
                        Text.literal("    Monay").styled(var0x -> var0x.withColor(GuiManager.fn_2() & 16777215)),
                        var2xx -> var0.setScreen(GuiManager.fn_1(var1x))
                     )
                     .dimensions(5, 5, 66, 20)
                     .build();
                  Screens.getButtons(var1x).add(var4x);
                  Screens.getButtons(var1x)
                     .add(
                        ButtonWidget.builder(
                              Text.literal("Long Vân").styled(var0x -> var0x.withColor(16764005)), var2xx -> var0.setScreen(new LongVanScreen(var1x))
                           )
                           .dimensions(5, 28, 66, 20)
                           .build()
                     );
                  ScreenEvents.afterRender(var1x)
                     .register(
                        (AfterRender)(var1xx, var2xx, var3xx, var4xx, var5x) -> {
                           if (var4x.visible && Screens.getButtons(var1xx).contains(var4x)) {
                              var2xx.drawTexture(
                                 RenderPipelines.GUI_TEXTURED,
                                 Identifier.of("monayclient", "icon.png"),
                                 var4x.getX() + 5,
                                 var4x.getY() + 2,
                                 0.0F,
                                 0.0F,
                                 16,
                                 16,
                                 128,
                                 128,
                                 128,
                                 128
                              );
                           }
                        }
                     );
               }
            }
         );
      ClientLifecycleEvents.CLIENT_STARTED.register((ClientStarted)var0 -> {
         try {
            GuiManager.main().load(MODULES);
         } catch (Exception var2x) {
            LoggerFactory.getLogger("MonayClient").error("Config load failed", var2x);
         }
      });
      TICKS.register(MODULES::tick);
      TICKS.register(ModulesHelper_15::fn_14);
      ClientTickEvents.END_CLIENT_TICK
         .register(
            (EndTick)var1x -> {
               if (var1x.currentScreen instanceof TitleScreen var2x
                  && var2x.getClass() == TitleScreen.class
                  && var2x != MainMenuScreen.field_2
                  && var1x.getOverlay() == null
                  && var1x.isFinishedLoading()
                  && GuiManager.field_17
                  && !var1x.isDemo()) {
                  var1x.setScreen(new MainMenuScreen(var2x));
               }

               while (GuiManager.field_9.wasPressed()) {
                  if (var1x.currentScreen == null && var1x.player != null) {
                     var1x.setScreen(GuiManager.fn_1(null));
                  }
               }

               while (GuiManager.field_10.wasPressed()) {
                  if (var1x.currentScreen == null && var1x.player != null) {
                     var1x.setScreen(new LongVanScreen(null));
                  }
               }

               while (GuiManager.field_11.wasPressed()) {
                  if (var1x.currentScreen == null && var1x.player != null) {
                     var1x.setScreen(new CategoryScreen(null, false));
                  }
               }

               this.shortcuts(var1x);
               TICKS.dispatch(var1x);
            }
         );
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var1x -> {
         GuiManager.fn_14();
         var2.setEnabled(false);
      });
      LoggerFactory.getLogger("MonayClient").info("Monay Client VN loaded {} modules", MODULES.all().size());
   }

   private void shortcuts(MinecraftClient var1) {
      HashSet var2 = new HashSet();

      for (Module var4 : MODULES.all()) {
         int var5 = var4.keybind();
         if (var5 >= 0
            && !GuiManager.field_9.matchesKey(new KeyInput(var5, 0, 0))
            && !GuiManager.field_10.matchesKey(new KeyInput(var5, 0, 0))
            && !GuiManager.field_11.matchesKey(new KeyInput(var5, 0, 0))) {
            boolean var6 = GLFW.glfwGetKey(var1.getWindow().getHandle(), var5) == 1;
            if (var6) {
               var2.add(var5);
            }

            if (var1.currentScreen == null
               && var1.player != null
               && (var4.toggleOnRelease() ? !var6 && this.held.contains(var5) : var6 && !this.held.contains(var5))) {
               try {
                  if (!HudModuleIcons.fn_4(var4)) {
                  }
               } catch (RuntimeException var8) {
                  LoggerFactory.getLogger("MonayClient").warn("Cannot toggle " + var4.name(), var8);
               }
            }
         }
      }

      this.held.clear();
      this.held.addAll(var2);
   }
}
