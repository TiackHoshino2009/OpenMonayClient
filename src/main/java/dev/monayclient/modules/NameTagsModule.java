package dev.monayclient.modules;

import dev.monayclient.event.EventHandler;
import dev.monayclient.event.HudRenderEvent;
import dev.monayclient.event.Render2DEvent;
import dev.monayclient.event.Render3DEvent;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.render.Renderer3D;
import dev.monayclient.setting.Setting;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix3x2fStack;
import org.joml.Vector3f;

public final class NameTagsModule extends Module {
   public final Setting<Boolean> field_1 = fn_1("Players", true);
   public final Setting<Boolean> field_2 = fn_1("Items", false);
   public final Setting<Boolean> field_3 = fn_1("Spawners", false);
   public final Setting<Double> field_4 = fn_2("Scale", 1.0, 0.25, 3.0, 0.05);
   public final Setting<Boolean> field_5 = fn_1("DistanceScaling", false);
   public final Setting<Double> field_6 = fn_2("MinScale", 0.6, 0.25, 1.0, 0.05);
   public final Setting<Boolean> field_7 = fn_1("IgnoreSelf", true);
   public final Setting<Boolean> field_8 = fn_1("IgnoreFriends", false);
   public final Setting<Double> field_9 = fn_2("MaxRange", 200.0, 10.0, 500.0, 10.0);
   public final Setting<Boolean> field_10 = fn_1("Health", true);
   public final Setting<Boolean> field_11 = fn_1("Ping", true);
   public final Setting<Boolean> field_12 = fn_1("ShowDistance", false);
   public final Setting<Boolean> field_13 = fn_1("ShowArmor", true);
   public final Setting<Integer> field_14 = fn_3("NameColor", -10496);
   public final Setting<Integer> field_15 = fn_3("FriendColor", -11147097);
   public final Setting<Integer> field_16 = fn_3("SpawnerColor", -10496);
   public final Setting<Integer> field_17 = fn_3("BackgroundColor", -921693416);
   private Predicate<UUID> field_18 = var0 -> false;
   private UnaryOperator<String> field_19 = UnaryOperator.identity();
   private boolean field_20;

   @Override
   public List<Setting<?>> settings() {
      return List.of(
         this.field_1,
         this.field_2,
         this.field_3,
         this.field_4,
         this.field_5,
         this.field_6,
         this.field_7,
         this.field_8,
         this.field_9,
         this.field_10,
         this.field_11,
         this.field_12,
         this.field_13,
         this.field_14,
         this.field_15,
         this.field_16,
         this.field_17
      );
   }

   private static Setting<Boolean> fn_1(String var0, boolean var1) {
      return new Setting<>(var0, var1, var0x -> var0x);
   }

   private static Setting<Double> fn_2(String var0, double var1, double var3, double var5, double var7) {
      return new Setting<>(var0, var1, var8 -> Double.isFinite(var8) ? Math.max(var3, Math.min(var5, var3 + Math.round((var8 - var3) / var7) * var7)) : var1);
   }

   private static Setting<Integer> fn_3(String var0, int var1) {
      return new Setting<>(var0, var1, var0x -> var0x);
   }

   public NameTagsModule() {
      super("NameTags", ModuleCategory.RENDER);
   }

   public void setFriends(Predicate<UUID> var1) {
      this.field_18 = Objects.requireNonNull(var1);
   }

   public void setNameProtect(UnaryOperator<String> var1) {
      this.field_19 = Objects.requireNonNull(var1);
   }

   @EventHandler
   public void world(Render2DEvent var1) {
      if (this.enabled()) {
         Render3DEvent var2 = var1.context();
         if (var2.matrixStack() != null) {
            Renderer3D.fn_6(var2.projectionMatrix(), var2.positionMatrix());
            this.field_20 = true;
         }
      }
   }

   @Override
   protected void onDisable() {
      this.field_20 = false;
   }

   @EventHandler
   public void render(HudRenderEvent var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (this.enabled() && this.field_20 && var2.world != null && var2.player != null) {
         this.field_20 = false;
         Vec3d var3 = var2.gameRenderer.getCamera().getCameraPos();
         double var4 = this.field_9.get();

         for (Entity var7 : var2.world.getEntities()) {
            double var8 = var7.getEntityPos().distanceTo(var3);
            if (!(var8 > var4)) {
               if (var7 instanceof PlayerEntity var10 && this.field_1.get()) {
                  boolean var22 = var10 == var2.player;
                  boolean var13 = this.field_18.test(var10.getUuid());
                  if ((!var22 || !this.field_7.get()) && (!var13 || !this.field_8.get())) {
                     String var14 = var10.getName().getString();
                     if (var22) {
                        var14 = this.field_19.apply(var14);
                     } else if (NameProtectModule.fn_1()) {
                        var14 = "Player";
                     }

                     if (this.field_10.get()) {
                        var14 = var14 + String.format(Locale.ROOT, " %.1f HP", var10.getHealth() + var10.getAbsorptionAmount());
                     }

                     PlayerListEntry var15 = var2.getNetworkHandler() == null ? null : var2.getNetworkHandler().getPlayerListEntry(var10.getUuid());
                     if (this.field_11.get() && var15 != null) {
                        var14 = var14 + " " + var15.getLatency() + "ms";
                     }

                     ItemStack[] var16 = this.field_13.get()
                        ? new ItemStack[]{
                           var10.getMainHandStack(),
                           var10.getEquippedStack(EquipmentSlot.HEAD),
                           var10.getEquippedStack(EquipmentSlot.CHEST),
                           var10.getEquippedStack(EquipmentSlot.LEGS),
                           var10.getEquippedStack(EquipmentSlot.FEET),
                           var10.getOffHandStack()
                        }
                        : new ItemStack[0];
                     this.fn_4(
                        var1,
                        var10.getEntityPos().add(0.0, var10.getHeight() + 0.35, 0.0),
                        var14,
                        var8,
                        var13 ? this.field_15.get() : this.field_14.get(),
                        var16
                     );
                  }
               } else if (var7 instanceof ItemEntity var11 && this.field_2.get()) {
                  ItemStack var12 = var11.getStack();
                  this.fn_4(
                     var1,
                     var11.getEntityPos().add(0.0, 0.5, 0.0),
                     var12.getName().getString() + " x" + var12.getCount(),
                     var8,
                     this.field_14.get(),
                     new ItemStack[]{var12}
                  );
               }
            }
         }

         if (this.field_3.get()) {
            int var17 = (int)Math.ceil(var4 / 16.0);
            int var18 = (int)Math.floor(var3.x / 16.0);
            int var19 = (int)Math.floor(var3.z / 16.0);

            for (int var9 = var18 - var17; var9 <= var18 + var17; var9++) {
               for (int var20 = var19 - var17; var20 <= var19 + var17; var20++) {
                  if (var2.world.isChunkLoaded(var9, var20)) {
                     for (BlockEntity var23 : var2.world.getChunk(var9, var20).getBlockEntities().values()) {
                        if (var23 instanceof MobSpawnerBlockEntity) {
                           Vec3d var24 = Vec3d.ofCenter(var23.getPos()).add(0.0, 0.5, 0.0);
                           double var25 = var24.distanceTo(var3);
                           if (var25 <= var4) {
                              this.fn_4(var1, var24, "Spawner", var25, this.field_16.get(), new ItemStack[0]);
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void fn_4(HudRenderEvent var1, Vec3d var2, String var3, double var4, int var6, ItemStack[] var7) {
      Vector3f var8 = Renderer3D.fn_3(var2.x, var2.y, var2.z);
      DrawContext var9 = var1.context();
      if (var8 != null
         && !(var8.z < -1.0F)
         && !(var8.z > 1.0F)
         && !(var8.x < 0.0F)
         && !(var8.y < 0.0F)
         && !(var8.x > var9.getScaledWindowWidth())
         && !(var8.y > var9.getScaledWindowHeight())) {
         if (this.field_12.get()) {
            var3 = var3 + String.format(Locale.ROOT, " %.1fm", var4);
         }

         float var10 = this.field_4.get().floatValue();
         if (this.field_5.get()) {
            var10 *= 1.0F - (1.0F - this.field_6.get().floatValue()) * (float)Math.min(1.0, var4 / this.field_9.get());
         }

         TextRenderer var11 = MinecraftClient.getInstance().textRenderer;
         int var12 = var11.getWidth(var3);
         Matrix3x2fStack var13 = var9.getMatrices();
         var13.pushMatrix();

         try {
            var13.translate(var8.x, var8.y);
            var13.scale(var10, var10);
            var9.fill(-var12 / 2 - 3, -12, (var12 + 1) / 2 + 3, 1, this.field_17.get());
            var9.drawTextWithShadow(var11, var3, -var12 / 2, -10, var6);

            for (int var14 = 0; var14 < var7.length; var14++) {
               if (!var7[var14].isEmpty()) {
                  int var15 = var14 * 18 - var7.length * 9;
                  var9.drawItem(var7[var14], var15, -30);
                  var9.drawStackOverlay(var11, var7[var14], var15, -30);
               }
            }
         } finally {
            var13.popMatrix();
         }
      }
   }
}
