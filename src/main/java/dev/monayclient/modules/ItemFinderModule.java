package dev.monayclient.modules;

import dev.monayclient.event.EventHandler;
import dev.monayclient.event.HudRenderEvent;
import dev.monayclient.event.Render2DEvent;
import dev.monayclient.gui.GuiCanvas;
import dev.monayclient.gui.GuiManager;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.render.WorldDrawSession;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;

public final class ItemFinderModule extends Module {
   private final Setting<String> itemIds = Settings.string("ItemIds", "elytra,totem_of_undying,netherite_ingot,mace");
   private final Setting<Double> findRange = Settings.number("FindRange", 4.0, 192.0, 64.0, 4.0);
   private final Setting<Double> maxMarkers = Settings.number("MaxMarkers", 1.0, 24.0, 8.0, 1.0);
   private final Setting<Boolean> itemFrames = Settings.bool("ItemFrames", true);
   private final Setting<Boolean> chatAlerts = Settings.bool("ChatAlerts", false);
   private final Setting<Boolean> soundAlert = Settings.bool("SoundAlert", true);
   private final Setting<Boolean> itemLabels = Settings.bool("ItemLabels", true);
   private final Setting<Integer> markerColor = Settings.color("MarkerColor", -10223660);
   private final Set<UUID> field_1 = new HashSet<>();
   private List<Entity> field_2 = List.of();
   private Set<Identifier> field_3 = Set.of();
   private Object field_4;
   private int field_5;
   private int field_6;
   private int field_7;
   private String field_8 = "";

   public ItemFinderModule() {
      super("ItemFinder", ModuleCategory.RENDER);
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(this.itemIds, this.findRange, this.itemFrames, this.maxMarkers, this.itemLabels, this.chatAlerts, this.soundAlert, this.markerColor);
   }

   static Set<Identifier> fn_1(String var0) {
      HashSet var1 = new HashSet();

      for (String var5 : var0.toLowerCase(Locale.ROOT).split("[,;\\s]+", 129)) {
         Identifier var6 = Identifier.tryParse(var5);
         if (var6 != null && !var6.getPath().isEmpty()) {
            var1.add(var6);
         }

         if (var1.size() == 64) {
            break;
         }
      }

      return Set.copyOf(var1);
   }

   private ItemStack fn_2(Entity var1) {
      if (var1 instanceof ItemEntity var3) {
         return var3.getStack();
      } else {
         return this.itemFrames.get() && var1 instanceof ItemFrameEntity var2 ? var2.getHeldItemStack() : ItemStack.EMPTY;
      }
   }

   private boolean fn_3(Entity var1) {
      if (!var1.isRemoved() && var1.getEntityWorld() == this.field_4) {
         ItemStack var2 = this.fn_2(var1);
         return !var2.isEmpty() && this.field_3.contains(Registries.ITEM.getId(var2.getItem()));
      } else {
         return false;
      }
   }

   @Override
   protected void onDisable() {
      this.field_4 = null;
      this.field_2 = List.of();
      this.field_1.clear();
      this.field_5 = this.field_7 = this.field_6 = 0;
   }

   @Override
   public void tick(MinecraftClient var1) {
      ClientPlayerEntity var2 = var1.player;
      if (var1.world != this.field_4 || var2 == null || var2.age < this.field_7) {
         this.onDisable();
         this.field_4 = var1.world;
      }

      if (var2 != null && this.field_4 != null) {
         this.field_7 = var2.age;
         if (!this.field_8.equals(this.itemIds.get())) {
            this.field_8 = this.itemIds.get();
            this.field_3 = fn_1(this.field_8);
            this.field_1.clear();
            this.field_5 = this.field_6 = 0;
         }

         if (this.field_7 >= this.field_5) {
            this.field_5 = this.field_7 + 6;
            int var3 = this.maxMarkers.get().intValue();
            ArrayList var4 = new ArrayList(var3 + 1);
            HashSet var5 = new HashSet();

            for (Entity var7 : var1.world.getEntities()) {
               if ((var7 instanceof ItemEntity || var7 instanceof ItemFrameEntity)
                  && !(var7.squaredDistanceTo(var2) > this.findRange.get() * this.findRange.get())
                  && this.fn_3(var7)) {
                  var5.add(var7.getUuid());
                  int var8 = var4.size();

                  while (var8 > 0 && ((Entity)var4.get(var8 - 1)).squaredDistanceTo(var2) > var7.squaredDistanceTo(var2)) {
                     var8--;
                  }

                  if (var8 < var3) {
                     var4.add(var8, var7);
                     if (var4.size() > var3) {
                        var4.removeLast();
                     }
                  }
               }
            }

            this.field_1.retainAll(var5);
            this.field_2 = List.copyOf(var4);
            if (this.field_7 >= this.field_6 && !StreamerModeGroup.fn_1()) {
               for (Entity var10 : this.field_2) {
                  if (this.field_1.add(var10.getUuid())) {
                     this.field_6 = this.field_7 + 48;
                     if (this.soundAlert.get()) {
                        var1.getSoundManager().play(PositionedSoundInstance.ui((SoundEvent)SoundEvents.BLOCK_NOTE_BLOCK_PLING.value(), 1.45F, 0.37F));
                     }

                     if (this.chatAlerts.get()) {
                        var2.sendMessage(Text.literal("Monay · " + this.fn_4(var10, var2) + "   " + var10.getBlockPos().toShortString()), false);
                     }
                     break;
                  }
               }
            }
         }
      }
   }

   private String fn_4(Entity var1, Entity var2) {
      ItemStack var3 = this.fn_2(var1);
      return var3.getItem().getName().getString() + " ×" + var3.getCount() + "  ·  " + Math.round(var2.distanceTo(var1)) + " m";
   }

   @EventHandler
   public void hud(HudRenderEvent var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (this.enabled() && !this.field_2.isEmpty() && var2.player != null && this.fn_3(this.field_2.getFirst())) {
         Entity var3 = this.field_2.getFirst();
         DrawContext var4 = var1.context();

         try (GuiCanvas var5 = new GuiCanvas(var4)) {
            float var6 = Math.min(178, var4.getScaledWindowWidth() - 10);
            float var7 = var4.getScaledWindowWidth() - var6 - 5.0F;
            float var8 = var4.getScaledWindowHeight() * 0.34F;
            var5.panel(var7, var8, var6, 32.0F, 7.0F, this.markerColor.get(), -469167069);
            var5.text(GuiCanvas.fn_8(this.fn_4(var3, var2.player), 9.0F, var6 - 12.0F), var7 + 6.0F, var8 + 10.0F, 9.0F, -655361);
            var5.text(
               GuiCanvas.fn_8(GuiManager.fn_3("Item", "Đồ") + "  ·  " + var3.getBlockPos().toShortString(), 9.0F, var6 - 12.0F),
               var7 + 6.0F,
               var8 + 22.0F,
               9.0F,
               this.markerColor.get()
            );
         }
      }
   }

   @EventHandler
   public void render(Render2DEvent var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (this.enabled()
         && this.itemLabels.get()
         && !this.field_2.isEmpty()
         && this.field_4 == var2.world
         && var2.player != null
         && var1.context().matrixStack() != null
         && !var2.options.hudHidden
         && !StreamerModeGroup.fn_1()) {
         try (WorldDrawSession var3 = new WorldDrawSession(var1, true)) {
            for (Entity var5 : this.field_2) {
               if (this.fn_3(var5)) {
                  Vec3d var6 = var5.getLerpedPos(var3.field_8).add(0.0, 0.56, 0.0);
                  var3.field_6.glint(var6, 0.17, this.markerColor.get(), 210);
                  var3.text(
                     var6.add(0.0, 0.3, 0.0),
                     this.fn_4(var5, var2.player),
                     this.markerColor.get(),
                     Math.clamp(var5.distanceTo(var2.player) * 0.0022F, 0.022F, 0.09F),
                     true,
                     false,
                     0.0F,
                     0.0F
                  );
               }
            }
         }
      }
   }
}
