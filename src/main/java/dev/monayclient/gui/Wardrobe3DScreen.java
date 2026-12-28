package dev.monayclient.gui;

import dev.monayclient.modules.JadeDragonPeachCatEnum;
import dev.monayclient.modules.ModelPresetGroup;
import dev.monayclient.render.RenderHelper_5;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix3x2fStack;

public final class Wardrobe3DScreen extends Screen {
   private final Screen field_1;
   private float field_2;
   private float field_3;
   private float field_4;
   private float field_5;
   private int field_6 = ModelPresetGroup.modelPreset.get().ordinal();
   private int field_7 = -1;
   private boolean field_8;
   private static final JadeDragonPeachCatEnum[] field_9 = JadeDragonPeachCatEnum.values();
   private static final int[] field_10 = new int[]{-12000827, -24378, -21151, -5256705};

   public Wardrobe3DScreen(Screen var1) {
      super(Text.literal("Monay • 3D"));
      this.field_1 = var1;
   }

   public boolean shouldPause() {
      return false;
   }

   public void close() {
      this.client.setScreen(this.field_1);
   }

   public void renderBackground(DrawContext var1, int var2, int var3, float var4) {
   }

   private void fn_1() {
      ModelPresetGroup.modelPreset.set(field_9[this.field_6]);
      ModelPresetGroup.field_1.setEnabled(true);
      GuiManager.fn_14();
      GuiManager.fn_9();
      this.close();
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      if (this.client.world == null) {
         WardrobePreviewRenderer.fn_1(var1, this.width, this.height, false);
      }

      var1.fill(0, 0, this.width, this.height, -1727853799);
      this.field_4 = 0.946F * Math.min(this.width / 1140.0F, this.height / 600.0F);
      this.field_2 = (this.width - 1140.0F * this.field_4) / 2.0F;
      this.field_3 = (this.height - 600.0F * this.field_4) / 2.0F;
      Matrix3x2fStack var5 = var1.getMatrices();
      var5.pushMatrix();
      var5.translate(this.field_2, this.field_3);
      var5.scale(this.field_4, this.field_4);
      float var6 = GuiManager.field_13
         ? (this.client.player == null ? (float)(System.nanoTime() % 500000000000L) / 5.0E7F : this.client.player.age + var4)
         : 0.0F;

      try {
         try (GuiCanvas var7 = new GuiCanvas(var1)) {
            var7.panel(0.0F, 0.0F, 1140.0F, 600.0F, 26.0F, -8232903, -16183780);
            var7.flag(34.0F, 34.0F, 35.0F);
            var7.text(GuiManager.fn_3("Monay  /  3D wardrobe", "Monay  /  Tủ đồ 3D"), 87.0F, 45.0F, 26.0F, -11148);
            var7.right(GuiManager.fn_3("Drag to rotate   ·   Local appearance", "Kéo để xoay   ·   Chỉ hiện trên máy bạn"), 1102.0F, 45.0F, 17.0F, -5851442);

            for (int var8 = 0; var8 < 4; var8++) {
               int var9 = 25 + var8 * 275;
               int var10 = field_10[var8];
               boolean var11 = var8 == this.field_6;
               var7.panel(var9, 93.0F, 261.0F, 394.0F, 19.0F, var11 ? var10 : -13878447, var11 ? GuiCanvas.fn_6(-15722454, var10, 0.095F) : -15656662);
               var7.image("aura", var9 + 4, 135.0F, 252.0F, 252.0F, GuiCanvas.fn_5(var10, 61));
               var7.image("circle", var9 + 36, 386.0F, 189.0F, 24.0F, GuiCanvas.fn_5(var10, 52));
               var7.image("circle", var9 + 62, 391.0F, 137.0F, 13.0F, -1610610669);
               var7.center("0" + (var8 + 1), var9 + 27, 119.0F, 15.0F, var11 ? var10 : -7759701);
               if (var11) {
                  var7.round(var9 + 210, 108.0F, 32.0F, 32.0F, 16.0F, var10);
                  var7.image("check", var9 + 215, 113.0F, 22.0F, 22.0F, -15788767);
               }

               var7.center(GuiHelper_5.fn_2(ModelPresetGroup.field_1, field_9[var8].name()), var9 + 130, 450.0F, 23.0F, var10);
            }

            var7.panel(25.0F, 514.0F, 174.0F, 59.0F, 13.0F, -13352870, -15327701);
            var7.center(GuiManager.fn_3("Back", "Quay lại"), 112.0F, 544.0F, 18.0F, -985089);
            var7.panel(215.0F, 514.0F, 230.0F, 59.0F, 13.0F, -13352870, -15327701);
            var7.center(GuiManager.fn_3("Original skin", "Về skin gốc"), 330.0F, 544.0F, 18.0F, -1051649);
            var7.round(817.0F, 514.0F, 298.0F, 59.0F, 14.0F, field_10[this.field_6]);
            var7.center(GuiManager.fn_3("Wear this model", "Dùng mẫu này"), 966.0F, 544.0F, 20.0F, -16247774);
         }

         try (GuiVertexConsumer var23 = new GuiVertexConsumer(var1, true)) {
            MatrixStack var24 = new MatrixStack();

            for (int var25 = 0; var25 < 4; var25++) {
               var24.push();
               var24.translate(155 + var25 * 275, 230.0F, 190.0F);
               var24.scale(112.0F, 112.0F, 112.0F);
               var24.multiply(RotationAxis.POSITIVE_X.rotation(-0.083F));
               var24.multiply(RotationAxis.POSITIVE_Y.rotation((float) Math.PI + this.field_5 + (float)Math.sin(var6 * 0.031 + var25 * 0.42F) * 0.29F));
               RenderHelper_5.fn_9(var24, var1x -> var23, null, field_9[var25], 15728880, OverlayTexture.DEFAULT_UV, var6 + var25 * 7);
               var24.pop();
            }
         }
      } finally {
         var5.popMatrix();
      }
   }

   public boolean mouseClicked(Click var1, boolean var2) {
      double var3 = var1.x();
      double var5 = var1.y();
      int var7 = var1.button();
      if (var7 != 0) {
         return false;
      }

      float var8 = (float)(var3 - this.field_2) / this.field_4;
      float var9 = (float)(var5 - this.field_3) / this.field_4;
      if (var9 >= 93.0F && var9 < 487.0F && var8 >= 25.0F && var8 < 1115.0F) {
         this.field_7 = (int)((var8 - 25.0F) / 275.0F);
         this.field_8 = false;
      }

      if (var9 >= 514.0F && var9 <= 573.0F) {
         if (var8 >= 25.0F && var8 < 199.0F) {
            this.close();
         } else if (var8 >= 215.0F && var8 < 445.0F) {
            ModelPresetGroup.field_1.setEnabled(false);
            GuiManager.fn_14();
            GuiManager.fn_9();
            this.close();
         } else if (var8 >= 817.0F && var8 <= 1115.0F) {
            this.fn_1();
         }
      }

      return true;
   }

   public boolean mouseDragged(Click var1, double var2, double var4) {
      double var6 = var1.x();
      double var8 = var1.y();
      int var10 = var1.button();
      if (this.field_7 >= 0) {
         this.field_5 = (float)(this.field_5 + var2 * 0.017F / this.field_4);
         this.field_8 = true;
         return true;
      } else {
         return false;
      }
   }

   public boolean mouseReleased(Click var1) {
      double var2 = var1.x();
      double var4 = var1.y();
      int var6 = var1.button();
      if (this.field_7 >= 0 && !this.field_8) {
         this.field_6 = this.field_7;
         GuiManager.fn_9();
      }

      this.field_7 = -1;
      return true;
   }

   public boolean keyPressed(KeyInput var1) {
      int var2 = var1.key();
      int var3 = var1.scancode();
      int var4 = var1.modifiers();
      if (var2 == 263 || var2 == 262) {
         this.field_6 = Math.floorMod(this.field_6 + (var2 == 262 ? 1 : -1), 4);
         return true;
      }

      if (var2 != 257 && var2 != 335) {
         return super.keyPressed(var1);
      }

      this.fn_1();
      return true;
   }
}
