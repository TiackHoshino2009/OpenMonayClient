package dev.monayclient.modules;

import dev.monayclient.event.EventHandler;
import dev.monayclient.event.HudRenderEvent;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.setting.Setting;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;

public final class TargetHUDModule extends Module {
   public final Setting<Boolean> details = new Setting<>("Details", true, var0 -> var0);
   public final Setting<Boolean> armor = new Setting<>("Armor", true, var0 -> var0);
   public final Setting<Boolean> effects = new Setting<>("Effects", false, var0 -> var0);
   public final Setting<Integer> healthColor = new Setting<>("HealthColor", -10496, var0 -> var0);
   public final Setting<Integer> nameColor = new Setting<>("NameColor", -10496, var0 -> var0);
   public final Setting<XYRecord> position = new Setting<>("Position", new XYRecord(50, 50), var0 -> var0);
   private PlayerEntity field_1;
   private long field_2;
   private double field_3;

   @Override
   public List<Setting<?>> settings() {
      return List.of(this.details, this.armor, this.effects, this.healthColor, this.nameColor, this.position);
   }

   public TargetHUDModule() {
      super("TargetHUD", ModuleCategory.RENDER);
   }

   public void onAttack(PlayerEntity var1) {
      if (this.enabled()) {
         if (this.field_1 != var1) {
            this.field_1 = var1;
            this.field_3 = var1.getHealth();
         }

         this.field_2 = System.nanoTime();
      }
   }

   @Override
   protected void onDisable() {
      this.field_1 = null;
   }

   @EventHandler
   public void render(HudRenderEvent var1) {
      if (this.enabled()) {
         MinecraftClient var2 = MinecraftClient.getInstance();
         if (this.field_1 != null
            && var2.player != null
            && this.field_1.isAlive()
            && this.field_1.getEntityWorld() == var2.world
            && !(var2.player.distanceTo(this.field_1) >= 50.0F)
            && System.nanoTime() - this.field_2 <= 10000000000L) {
            DrawContext var3 = var1.context();
            TextRenderer var4 = var2.textRenderer;
            int var5 = this.effects.get() ? Math.min(11, this.field_1.getStatusEffects().size()) : 0;
            int var6 = var5 > 0 ? 68 : 50;
            int var7 = Math.max(0, Math.min(this.position.get().x(), var3.getScaledWindowWidth() - 180));
            int var8 = Math.max(0, Math.min(this.position.get().y(), var3.getScaledWindowHeight() - var6));
            var3.fill(var7, var8, var7 + 180, var8 + var6, -451209201);
            var3.fill(var7, var8, var7 + 180, var8 + 1, -10496);
            PlayerListEntry var9 = var2.getNetworkHandler() == null ? null : var2.getNetworkHandler().getPlayerListEntry(this.field_1.getUuid());
            Identifier var10 = var9 == null
               ? DefaultSkinHelper.getSkinTextures(this.field_1.getUuid()).body().texturePath()
               : var9.getSkinTextures().body().texturePath();
            var3.drawTexture(RenderPipelines.GUI_TEXTURED, var10, var7 + 5, var8 + 5, 8.0F, 8.0F, 28, 28, 8, 8, 64, 64);
            var3.drawTexture(RenderPipelines.GUI_TEXTURED, var10, var7 + 5, var8 + 5, 40.0F, 8.0F, 28, 28, 8, 8, 64, 64);
            String var11 = this.details.get() ? String.format(Locale.ROOT, "%.1fm", var2.player.distanceTo(this.field_1)) : "";
            int var12 = var4.getWidth(var11);
            String var13 = var4.trimToWidth(this.field_1.getName().getString(), Math.max(0, 135 - var12 - 4));
            var3.drawTextWithShadow(var4, var13, var7 + 40, var8 + 5, this.nameColor.get());
            if (this.details.get()) {
               var3.drawTextWithShadow(var4, var11, var7 + 175 - var12, var8 + 5, -3355444);
               var3.drawTextWithShadow(var4, var9 == null ? "--" : var9.getLatency() + "ms", var7 + 4, var8 + 39, -3355444);
            }

            if (this.armor.get()) {
               ItemStack[] var14 = new ItemStack[]{
                  this.field_1.getMainHandStack(),
                  this.field_1.getEquippedStack(EquipmentSlot.HEAD),
                  this.field_1.getEquippedStack(EquipmentSlot.CHEST),
                  this.field_1.getEquippedStack(EquipmentSlot.LEGS),
                  this.field_1.getEquippedStack(EquipmentSlot.FEET),
                  this.field_1.getOffHandStack()
               };

               for (int var15 = 0; var15 < var14.length; var15++) {
                  int var16 = var7 + 40 + var15 * 18;
                  var3.fill(var16, var8 + 15, var16 + 16, var8 + 31, 587202559);
                  if (!var14[var15].isEmpty()) {
                     var3.drawItem(var14[var15], var16, var8 + 15);
                     var3.drawStackOverlay(var4, var14[var15], var16, var8 + 15);
                  }
               }
            }

            double var26 = Math.max(1.0F, this.field_1.getMaxHealth());
            double var27 = Math.max(0.0, Math.min(var26, this.field_1.getHealth()));
            this.field_3 = this.field_3 + (var27 - this.field_3) * 0.14;
            int var18 = (int)Math.round(135.0 * Math.max(0.0, Math.min(1.0, this.field_3 / var26)));
            var3.fill(var7 + 40, var8 + 36, var7 + 175, var8 + 46, 872415231);
            if (var18 > 0) {
               var3.fill(var7 + 40, var8 + 36, var7 + 40 + var18, var8 + 46, this.healthColor.get());
            }

            int var19 = (int)Math.min(135.0, 135.0F * this.field_1.getAbsorptionAmount() / var26);
            if (var19 > 0) {
               var3.fill(var7 + 175 - var19, var8 + 43, var7 + 175, var8 + 46, -340636);
            }

            String var20 = Long.toString(Math.round(var27 + this.field_1.getAbsorptionAmount()));
            var3.drawTextWithShadow(var4, var20, var7 + 107 - var4.getWidth(var20) / 2, var8 + 37, -1);
            if (var5 > 0) {
               int var21 = 0;

               for (StatusEffectInstance var23 : this.field_1.getStatusEffects()) {
                  if (var21 >= var5) {
                     break;
                  }

                  Optional var24 = var23.getEffectType().getKey();
                  if (var24.isPresent()) {
                     Identifier var25 = ((RegistryKey)var24.get()).getValue();
                     var3.drawGuiTexture(
                        RenderPipelines.GUI_TEXTURED,
                        Identifier.of(var25.getNamespace(), "mob_effect/" + var25.getPath()),
                        var7 + 4 + var21 * 16,
                        var8 + 51,
                        15,
                        15
                     );
                     var21++;
                  }
               }
            }
         } else {
            this.field_1 = null;
         }
      }
   }
}
