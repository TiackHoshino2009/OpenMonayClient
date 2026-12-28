package dev.monayclient.event;

import dev.monayclient.module.Module;

public final class ModuleSafety {
   private ModuleSafety() {
   }

   private static EventBus<?>[] fn_1(Module var0) {
      return switch (var0.name()) {
         case "BlockESP" -> new EventBus[]{LifecycleHooks.field_2};
         case "BlockNotifier" -> new EventBus[]{LifecycleHooks.field_1};
         case "BlockOutline" -> new EventBus[]{LifecycleHooks.field_2};
         case "FastXP", "FastPlace" -> new EventBus[]{Events.AFTER_ITEM_USE};
         case "FreeLook" -> new EventBus[]{Events.CAMERA_ROTATION, Events.MOUSE_LOOK};
         case "Freecam" -> new EventBus[]{Events.MOUSE_LOOK};
         case "HoleESP" -> new EventBus[]{LifecycleHooks.field_2};
         case "MobESP" -> new EventBus[]{LifecycleHooks.field_2};
         case "NameTags" -> new EventBus[]{LifecycleHooks.field_1, LifecycleHooks.field_2};
         case "OreSim" -> new EventBus[]{LifecycleHooks.field_2};
         case "PearlTrajectory" -> new EventBus[]{LifecycleHooks.field_2};
         case "PlayerESP" -> new EventBus[]{LifecycleHooks.field_1, LifecycleHooks.field_2};
         case "RealHitBox" -> new EventBus[]{LifecycleHooks.field_2};
         case "SkinProtect" -> new EventBus[]{Events.PLAYER_SKIN};
         case "SpawnerProtect" -> new EventBus[]{Events.PACKET_RECEIVE};
         case "ItemFinder", "SpawnerESP" -> new EventBus[]{LifecycleHooks.field_2, LifecycleHooks.field_1};
         case "StorageESP" -> new EventBus[]{LifecycleHooks.field_2};
         case "SwingSpeed" -> new EventBus[]{Events.HAND_SWING_DURATION};
         case "TargetHUD" -> new EventBus[]{LifecycleHooks.field_1};
         default -> new EventBus[0];
      };
   }

   public static void fn_2(Module var0) {
      for (EventBus var4 : fn_1(var0)) {
         var4.register(var0);
      }
   }

   public static void fn_3(Module var0) {
      for (EventBus var4 : fn_1(var0)) {
         var4.unregister(var0);
      }
   }
}
