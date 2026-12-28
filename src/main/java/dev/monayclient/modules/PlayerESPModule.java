package dev.monayclient.modules;

import dev.monayclient.event.EventHandler;
import dev.monayclient.event.HudRenderEvent;
import dev.monayclient.event.Render2DEvent;
import dev.monayclient.event.Render3DEvent;
import dev.monayclient.format.TextFormatUtil;
import dev.monayclient.gui.GuiManager;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.render.OutlinePostRenderer;
import dev.monayclient.render.RenderPassExecutor;
import dev.monayclient.render.Renderer3D;
import dev.monayclient.render.ShapeMode;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public final class PlayerESPModule extends Module {
   public final Setting<BoxRectEnum> mode = Settings.enumValue("Mode", BoxRectEnum.Box);
   public final Setting<Double> alpha = Settings.number("Alpha", 0.0, 255.0, 255.0, 1.0);
   public final Setting<Double> lineWidth = Settings.number("LineWidth", 1.0, 6.0, 2.0, 0.5);
   public final Setting<Double> thickness = Settings.number("Thickness", 0.25, 5.0, 1.0, 0.25);
   public final Setting<Double> renderDistance = Settings.number("RenderDistance", 8.0, 512.0, 128.0, 8.0);
   public final Setting<Boolean> fillRect = Settings.bool("FillRect", false);
   public final Setting<Boolean> tracers = Settings.bool("Tracers", false);
   public final Setting<Boolean> flashOnDamage = Settings.bool("FlashOnDamage", true);
   public final Setting<Boolean> ignoreFriends = Settings.bool("IgnoreFriends", false);
   public final Setting<Boolean> visibleOnly = Settings.bool("VisibleOnly", false);
   public final Setting<Boolean> showInvisible = Settings.bool("ShowInvisible", false);
   public final Setting<Boolean> showDistance = Settings.bool("ShowDistance", false);
   public final Setting<Boolean> customTracer = Settings.bool("CustomTracer", false);
   public final Setting<CrosshairFeetEnum> tracerY = Settings.enumValue("TracerY", CrosshairFeetEnum.Crosshair);
   public final Setting<LeftRightEnum> healthbarPosition = Settings.enumValue("HealthbarPosition", LeftRightEnum.Left);
   public final Setting<Integer> outlineColor = Settings.color("OutlineColor", -10925);
   public final Setting<Integer> rectFill = new Setting<>("RectFill", 1090508115, var0 -> var0);
   public final Setting<Integer> healthBarBackground = new Setting<>("HealthBarBackground", -719840223, var0 -> var0);
   public final Setting<Integer> healthBarColor = Settings.color("HealthBarColor", -11343982);
   public final Setting<Integer> friendColor = Settings.color("FriendColor", -10697217);
   public final Setting<Integer> damageColor = Settings.color("DamageColor", -46756);
   public final Setting<Integer> tracerColor = Settings.color("TracerColor", -10925);
   private final List<Setting<?>> field_1 = List.of(
      this.mode,
      this.renderDistance,
      this.visibleOnly,
      this.showInvisible,
      this.ignoreFriends,
      this.healthbarPosition,
      this.showDistance,
      this.fillRect,
      this.alpha,
      this.lineWidth,
      this.thickness,
      this.tracers,
      this.tracerY,
      this.customTracer,
      this.flashOnDamage,
      this.outlineColor,
      this.rectFill,
      this.healthBarBackground,
      this.healthBarColor,
      this.friendColor,
      this.damageColor,
      this.tracerColor
   );
   private final Renderer3D field_2 = new Renderer3D(OutlinePostRenderer.field_5, OutlinePostRenderer.field_4);
   private final List<X1Y1X2Record> field_3 = new ArrayList<>();
   private final Matrix4f field_4 = new Matrix4f();
   private final Vector4f field_5 = new Vector4f();
   private Object field_6;

   public PlayerESPModule() {
      super("PlayerESP", ModuleCategory.RENDER);
   }

   @Override
   public List<Setting<?>> settings() {
      return this.field_1;
   }

   @Override
   protected void onDisable() {
      this.field_3.clear();
      this.field_6 = null;
   }

   private int fn_1(int var1) {
      return var1 & 16777215 | ((var1 >>> 24) * this.alpha.get().intValue() + 127) / 255 << 24;
   }

   private static TextFormatUtil fn_2(int var0) {
      return new TextFormatUtil(var0 >> 16 & 0xFF, var0 >> 8 & 0xFF, var0 & 0xFF, var0 >>> 24);
   }

   private void fn_3(Box var1, Vec3d var2, int var3, PlayerEntity var4, double var5) {
      float var7 = Float.MAX_VALUE;
      float var8 = var7;
      float var9 = -var7;
      float var10 = -var7;

      for (int var11 = 0; var11 < 8; var11++) {
         this.field_5
            .set(
               (float)(((var11 & 1) == 0 ? var1.minX : var1.maxX) - var2.x),
               (float)(((var11 & 2) == 0 ? var1.minY : var1.maxY) - var2.y),
               (float)(((var11 & 4) == 0 ? var1.minZ : var1.maxZ) - var2.z),
               1.0F
            )
            .mul(this.field_4);
         if (this.field_5.w <= 0.04F || !Float.isFinite(this.field_5.w)) {
            return;
         }

         float var12 = 0.5F + 0.5F * this.field_5.x / this.field_5.w;
         float var13 = 0.5F - 0.5F * this.field_5.y / this.field_5.w;
         var7 = Math.min(var7, var12);
         var9 = Math.max(var9, var12);
         var8 = Math.min(var8, var13);
         var10 = Math.max(var10, var13);
      }

      if (!(var9 <= 0.0F) && !(var7 >= 1.0F) && !(var10 <= 0.0F) && !(var8 >= 1.0F)) {
         float var14 = Math.clamp(var4.getHealth() / Math.max(1.0F, var4.getMaxHealth()), 0.0F, 1.0F);
         this.field_3.add(new X1Y1X2Record(var7, var8, var9, var10, var3, var14, (int)Math.round(Math.sqrt(var5))));
      }
   }

   @EventHandler
   public void world(Render2DEvent var1) {
      this.field_3.clear();
      MinecraftClient var2 = MinecraftClient.getInstance();
      Render3DEvent var3 = var1.context();
      this.field_6 = var2.world;
      if (this.enabled() && var2.player != null && var2.world != null && !var2.options.hudHidden && var3.matrixStack() != null) {
         Vec3d var4 = var3.camera().getCameraPos();
         float var5 = var3.tickCounter().getTickProgress(false);
         this.field_4.set(var3.projectionMatrix()).mul(var3.positionMatrix());
         FriendsModule var6 = GuiManager.fn_6(FriendsModule.class);
         Matrix4f var7 = new Matrix4f(RenderPassExecutor.field_2);
         boolean var8 = RenderPassExecutor.field_1;
         boolean var9 = this.mode.get() == BoxRectEnum.Box;
         if (var9) {
            RenderPassExecutor.field_2.set(var3.projectionMatrix());
            RenderPassExecutor.field_1 = true;
            this.field_2.begin();
         }

         try {
            for (AbstractClientPlayerEntity var11 : var2.world.getPlayers()) {
               if (var11 != var2.player && var11 != var2.getCameraEntity() && !var11.isRemoved() && var11.isAlive() && !var11.isSpectator()) {
                  double var12 = var2.player.squaredDistanceTo(var11);
                  if (!(var12 > this.renderDistance.get() * this.renderDistance.get())
                     && (this.showInvisible.get() || !var11.isInvisibleTo(var2.player))
                     && (!this.visibleOnly.get() || var2.player.canSee(var11))) {
                     boolean var14 = var6 != null && var6.enabled() && var6.isFriend(var11);
                     if (!var14 || !this.ignoreFriends.get()) {
                        int var15 = this.flashOnDamage.get() && var11.hurtTime > 0
                           ? this.damageColor.get()
                           : (var14 && var6.greenHitbox.get() ? this.friendColor.get() : this.outlineColor.get());
                        Box var16 = var11.getBoundingBox().offset(var11.getLerpedPos(var5).subtract(var11.getEntityPos()));
                        if (var9) {
                           this.field_2
                              .box(
                                 var16, fn_2(this.fn_1(this.rectFill.get())), fn_2(this.fn_1(var15)), this.fillRect.get() ? ShapeMode.Both : ShapeMode.Lines, 0
                              );
                        }

                        if (!var9 || this.healthbarPosition.get() != LeftRightEnum.Off || this.tracers.get() || this.showDistance.get()) {
                           this.fn_3(var16, var4, this.fn_1(var15), var11, var12);
                        }
                     }
                  }
               }
            }

            if (var9) {
               this.field_2.render(var3.matrixStack(), this.lineWidth.get().floatValue());
            }
         } finally {
            RenderPassExecutor.field_2.set(var7);
            RenderPassExecutor.field_1 = var8;
         }
      }
   }

   private static void fn_4(DrawContext var0, int var1, int var2, int var3, int var4, int var5) {
      int var6 = var3 - var1;
      int var7 = var4 - var2;
      int var8 = (int)Math.round(Math.hypot(var6, var7));
      if (var8 != 0) {
         Matrix3x2fStack var9 = var0.getMatrices();
         var9.pushMatrix();

         try {
            var9.translate(var1, var2);
            var9.rotate((float)Math.atan2(var7, var6));
            var0.fill(0, 0, var8, 1, var5);
         } finally {
            var9.popMatrix();
         }
      }
   }

   private void fn_5(DrawContext var1, int var2, int var3, int var4, int var5, int var6) {
      int var7 = var4 - var2;
      int var8 = var5 - var3;
      int var9 = Math.clamp((int)Math.round(this.thickness.get()), 1, Math.max(1, Math.min(var7, var8) / 2));
      if (this.fillRect.get()) {
         var1.fill(var2, var3, var4, var5, this.fn_1(this.rectFill.get()));
      }

      if (this.mode.get() == BoxRectEnum.Rect) {
         var1.fill(var2, var3, var4, var3 + var9, var6);
         var1.fill(var2, var5 - var9, var4, var5, var6);
         var1.fill(var2, var3 + var9, var2 + var9, var5 - var9, var6);
         var1.fill(var4 - var9, var3 + var9, var4, var5 - var9, var6);
      } else {
         int var10 = Math.min(var7 / 2, Math.max(var9, var7 / 3));
         int var11 = Math.min(var8 / 2, Math.max(var9, var8 / 4));

         for (int var12 = 0; var12 < 4; var12++) {
            int var13 = (var12 & 1) == 0 ? var2 : var4 - var10;
            int var14 = (var12 & 2) == 0 ? var3 : var5 - var9;
            var1.fill(var13, var14, var13 + var10, var14 + var9, var6);
            var13 = (var12 & 1) == 0 ? var2 : var4 - var9;
            var14 = (var12 & 2) == 0 ? var3 : var5 - var11;
            var1.fill(var13, var14, var13 + var9, var14 + var11, var6);
         }
      }
   }

   @EventHandler
   public void hud(HudRenderEvent var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (this.field_6 == var2.world && var2.player != null && !this.field_3.isEmpty() && this.enabled()) {
         DrawContext var3 = var1.context();
         int var4 = var3.getScaledWindowWidth();
         int var5 = var3.getScaledWindowHeight();

         for (X1Y1X2Record var7 : this.field_3) {
            int var8 = Math.clamp(Math.round(var7.x1() * var4), 0, var4 - 2);
            int var9 = Math.clamp(Math.round(var7.x2() * var4), var8 + 2, var4);
            int var10 = Math.clamp(Math.round(var7.y1() * var5), 0, var5 - 2);
            int var11 = Math.clamp(Math.round(var7.y2() * var5), var10 + 2, var5);
            if (this.tracers.get()) {
               fn_4(
                  var3,
                  var4 / 2,
                  this.tracerY.get() == CrosshairFeetEnum.Feet ? var5 - 1 : var5 / 2,
                  (var8 + var9) / 2,
                  this.tracerY.get() == CrosshairFeetEnum.Center ? (var10 + var11) / 2 : var11 - 1,
                  this.customTracer.get() ? this.fn_1(this.tracerColor.get()) : var7.color()
               );
            }

            if (this.mode.get() != BoxRectEnum.Box) {
               this.fn_5(var3, var8, var10, var9, var11, var7.color());
            }

            int var12 = this.fn_1(this.healthBarBackground.get());
            int var13 = this.fn_1(this.healthBarColor.get());
            switch ((LeftRightEnum)this.healthbarPosition.get()) {
               case Left:
               case Right:
                  int var14 = this.healthbarPosition.get() == LeftRightEnum.Left ? var8 - 4 : var9 + 2;
                  var3.fill(var14, var10, var14 + 2, var11, var12);
                  var3.fill(var14, var11 - Math.round((var11 - var10) * var7.hp()), var14 + 2, var11, var13);
                  break;
               case Top:
                  var3.fill(var8, var10 - 4, var9, var10 - 2, var12);
                  var3.fill(var8, var10 - 4, var8 + Math.round((var9 - var8) * var7.hp()), var10 - 2, var13);
               case Off:
            }

            if (this.showDistance.get()) {
               String var18 = var7.meters() + " m";
               int var15 = var2.textRenderer.getWidth(var18);
               int var16 = Math.clamp((var8 + var9 - var15) / 2, 2, Math.max(2, var4 - var15 - 2));
               int var17 = Math.max(2, var10 - (this.healthbarPosition.get() == LeftRightEnum.Top ? 16 : 11));
               var3.fill(var16 - 2, var17 - 1, var16 + var15 + 2, var17 + 9, -1257106405);
               var3.drawTextWithShadow(var2.textRenderer, var18, var16, var17, var7.color());
            }
         }

         this.field_3.clear();
      }
   }
}
