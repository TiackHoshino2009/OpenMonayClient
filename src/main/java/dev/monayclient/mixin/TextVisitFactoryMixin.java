package dev.monayclient.mixin;

import dev.monayclient.event.Events;
import net.minecraft.text.TextVisitFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(TextVisitFactory.class)
public abstract class TextVisitFactoryMixin {
   @Inject(method = "visitFormatted(Ljava/lang/String;ILnet/minecraft/text/Style;Lnet/minecraft/text/CharacterVisitor;)Z", at = @At("HEAD"), require = 0)
   private static void monay$observe(CallbackInfoReturnable<Boolean> var0) {
      Events.TEXT_VISIT.dispatch(true);
   }
}
