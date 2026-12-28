package dev.monayclient.mixin;

import dev.monayclient.event.Events;
import net.minecraft.scoreboard.Team;
import net.minecraft.text.MutableText;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Team.class)
public abstract class TeamMixin {
   @Inject(
      method = "decorateName(Lnet/minecraft/scoreboard/AbstractTeam;Lnet/minecraft/text/Text;)Lnet/minecraft/text/MutableText;",
      at = @At("RETURN"),
      require = 0
   )
   private static void monay$observe(CallbackInfoReturnable<MutableText> var0) {
      Events.TEAM_DECORATE.dispatch(true);
   }
}
