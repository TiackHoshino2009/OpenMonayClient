package dev.monayclient.modules;

import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.setting.Setting;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.player.PlayerEntity;

public final class FriendsModule extends Module {
   public final Setting<String> friends = new Setting<>("Friends", "", var0 -> var0.trim());
   public final Setting<Boolean> antiAttack = new Setting<>("AntiAttack", true, var0 -> var0);
   public final Setting<Boolean> antiTriggerBot = new Setting<>("AntiTriggerBot", true, var0 -> var0);
   public final Setting<Boolean> greenHitbox = new Setting<>("GreenHitbox", true, var0 -> var0);

   public FriendsModule() {
      super("Friends", ModuleCategory.MISC);
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(this.friends, this.antiAttack, this.antiTriggerBot, this.greenHitbox);
   }

   public boolean isFriend(PlayerEntity var1) {
      return var1 != null && this.isFriend(var1.getGameProfile().name());
   }

   public boolean isFriend(String var1) {
      return var1 != null && Arrays.stream(this.friends.get().split("[,;\\s]+")).anyMatch(var1x -> var1x.equalsIgnoreCase(var1));
   }

   public boolean isFriend(UUID var1) {
      ClientWorld var2 = MinecraftClient.getInstance().world;
      return var2 != null && var2.getPlayers().stream().anyMatch(var2x -> var2x.getUuid().equals(var1) && this.isFriend(var2x));
   }

   public void addFriend(String var1) {
      if (var1 != null && !var1.isBlank() && !this.isFriend(var1)) {
         this.friends.set(this.friends.get().isBlank() ? var1 : this.friends.get() + "," + var1);
      }
   }

   public void removeFriend(String var1) {
      this.friends
         .set(String.join(",", Arrays.stream(this.friends.get().split("[,;\\s]+")).filter(var1x -> !var1x.isBlank() && !var1x.equalsIgnoreCase(var1)).toList()));
   }
}
