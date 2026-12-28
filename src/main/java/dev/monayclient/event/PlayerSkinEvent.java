package dev.monayclient.event;

import com.mojang.authlib.GameProfile;
import net.minecraft.entity.player.SkinTextures;

public final class PlayerSkinEvent {
   public final GameProfile field_1;
   private SkinTextures field_2;

   public PlayerSkinEvent(GameProfile var1, SkinTextures var2) {
      this.field_1 = var1;
      this.field_2 = var2;
   }

   public SkinTextures textures() {
      return this.field_2;
   }

   public void setTextures(SkinTextures var1) {
      if (var1 != null) {
         this.field_2 = var1;
      }
   }
}
