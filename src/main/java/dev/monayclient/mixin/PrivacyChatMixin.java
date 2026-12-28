package dev.monayclient.mixin;

import dev.monayclient.modules.StreamerModeGroup;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.gui.hud.ChatHudLine;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ChatHud.class)
public abstract class PrivacyChatMixin {
   @ModifyVariable(method = "addVisibleMessage(Lnet/minecraft/client/gui/hud/ChatHudLine;)V", at = @At("HEAD"), argsOnly = true, ordinal = 0, require = 1)
   private ChatHudLine monay$mask(ChatHudLine var1) {
      Text var2 = StreamerModeGroup.fn_7(var1.content());
      return var2 == var1.content() ? var1 : new ChatHudLine(var1.creationTick(), var2, var1.signature(), var1.indicator());
   }
}
