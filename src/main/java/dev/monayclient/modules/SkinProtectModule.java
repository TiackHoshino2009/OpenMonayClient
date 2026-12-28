package dev.monayclient.modules;

import com.google.gson.JsonParser;
import com.mojang.authlib.GameProfile;
import dev.monayclient.event.EventHandler;
import dev.monayclient.event.PlayerSkinEvent;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.entity.player.SkinTextures;

public final class SkinProtectModule extends Module {
   public final Setting<String> skinOwner = Settings.string("SkinOwner", "");
   public final Setting<Boolean> changeOwnSkin = Settings.bool("ChangeOwnSkin", true);
   public final Setting<Boolean> changeOthersSkin = Settings.bool("ChangeOthersSkin", true);
   private String field_1 = "";
   private Supplier<SkinTextures> field_2;
   private int field_3;

   public SkinProtectModule() {
      super("SkinProtect", ModuleCategory.MISC);
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(this.skinOwner, this.changeOwnSkin, this.changeOthersSkin);
   }

   @Override
   protected void onEnable() {
      this.fn_1();
   }

   @Override
   protected void onDisable() {
      this.field_3++;
      this.field_1 = "";
      this.field_2 = null;
   }

   @Override
   public void tick(MinecraftClient var1) {
      if (this.enabled() && !this.skinOwner.get().trim().equals(this.field_1)) {
         this.fn_1();
      }
   }

   private void fn_1() {
      this.field_1 = this.skinOwner.get().trim();
      this.field_2 = null;
      int var1 = ++this.field_3;
      String var2 = this.field_1;
      if (var2.matches("[A-Za-z0-9_]{1,16}")) {
         CompletableFuture.<GameProfile>supplyAsync(() -> fn_2(var2)).thenAccept(var2x -> MinecraftClient.getInstance().execute(() -> {
            if (this.enabled() && var1 == this.field_3 && var2x != null) {
               this.field_2 = MinecraftClient.getInstance().getSkinProvider().supplySkinTextures(var2x, true);
            }
         }));
      }
   }

   private static GameProfile fn_2(String var0) {
      try {
         HttpClient var1 = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(8L)).build();
         HttpRequest var2 = HttpRequest.newBuilder(URI.create("https://api.mojang.com/users/profiles/minecraft/" + var0))
            .timeout(Duration.ofSeconds(10L))
            .build();
         HttpResponse var3 = var1.send(var2, BodyHandlers.ofString());
         if (var3.statusCode() != 200) {
            return null;
         }

         String var4 = JsonParser.parseString((String)var3.body()).getAsJsonObject().get("id").getAsString();
         if (!var4.matches("[0-9a-fA-F]{32}")) {
            return null;
         }

         UUID var5 = UUID.fromString(var4.replaceFirst("(........)(....)(....)(....)(............)", "$1-$2-$3-$4-$5"));
         return new GameProfile(var5, var0);
      } catch (Exception var6) {
         return null;
      }
   }

   @EventHandler
   public void skin(PlayerSkinEvent var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (this.enabled() && var2.player != null) {
         boolean var3 = var2.player.getUuid().equals(var1.field_1.id());
         if (var3 ? this.changeOwnSkin.get() : this.changeOthersSkin.get()) {
            SkinTextures var4 = this.field_2 == null ? null : this.field_2.get();
            if (var4 == null) {
               var4 = DefaultSkinHelper.getSkinTextures(UUID.nameUUIDFromBytes(this.field_1.getBytes(StandardCharsets.UTF_8)));
            }

            var1.setTextures(var4);
         }
      }
   }
}
