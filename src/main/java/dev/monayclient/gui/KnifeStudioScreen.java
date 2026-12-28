package dev.monayclient.gui;

import dev.monayclient.modules.KnifeModule;
import dev.monayclient.modules.NgocLongVanKiem26Enum;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix3x2fStack;

public final class KnifeStudioScreen extends Screen {
   private final Screen field_1;
   private int field_2 = KnifeModule.skin.get().ordinal();
   private float field_3;
   private float field_4;
   private float field_5;
   private float field_6;

   public KnifeStudioScreen(Screen var1) {
      super(Text.literal("Knife Studio"));
      this.field_1 = var1;
   }

   public boolean shouldPause() {
      return false;
   }

   public void renderBackground(DrawContext var1, int var2, int var3, float var4) {
   }

   public void close() {
      this.client.setScreen(this.field_1);
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      this.field_3 = Math.min(this.width / 1080.0F, this.height / 700.0F);
      this.field_4 = (this.width - 1080.0F * this.field_3) / 2.0F;
      this.field_5 = (this.height - 700.0F * this.field_3) / 2.0F;
      var1.fill(0, 0, this.width, this.height, -872085486);
      Matrix3x2fStack var5 = var1.getMatrices();
      var5.pushMatrix();
      var5.translate(this.field_4, this.field_5);
      var5.scale(this.field_3, this.field_3);

      try {
         try (GuiCanvas var6 = new GuiCanvas(var1)) {
            var6.panel(20.0F, 24.0F, 1040.0F, 652.0F, 28.0F, -12102549, -16117991);
            var6.image("logo", 48.0F, 45.0F, 50.0F, 50.0F, GuiManager.fn_2());
            var6.text("Knife Studio", 112.0F, 69.0F, 29.0F, -1);
            var6.right(GuiManager.fn_3("Drag to rotate", "Kéo để xoay"), 1011.0F, 69.0F, 18.0F, -4734499);

            for (int var7 = 0; var7 < 2; var7++) {
               int var8 = 45 + var7 * 501;
               int var9 = var7 == 0 ? -9961514 : -26647;
               var6.panel(var8, 116.0F, 486.0F, 432.0F, 20.0F, this.field_2 == var7 ? var9 : -13287333, -15655893);
               var6.glow(var8 + 8, 125.0F, 470.0F, 400.0F, -15655893, var9, 0.16F);
               var6.text("0" + (var7 + 1), var8 + 25, 148.0F, 18.0F, var9);
               if (var7 == this.field_2) {
                  var6.star(var8 + 449, 149.0F, 12.0F, var9);
               }

               var6.center(
                  var7 == 0 ? GuiManager.fn_3("Jade Dragon Axe", "Rìu Ngọc Long") : GuiManager.fn_3("Cloud Blade 26", "Vân Kiếm 26"),
                  var8 + 243,
                  510.0F,
                  25.0F,
                  var9
               );
            }

            var6.round(48.0F, 583.0F, 192.0F, 59.0F, 15.0F, -14536120);
            var6.center(GuiManager.fn_3("Back", "Quay lại"), 144.0F, 613.0F, 20.0F, -1);
            var6.round(746.0F, 583.0F, 278.0F, 59.0F, 15.0F, GuiManager.fn_2());
            var6.center(GuiManager.fn_3("Equip", "Trang bị"), 885.0F, 613.0F, 20.0F, -15854560);
         }

         try (GuiVertexConsumer var21 = new GuiVertexConsumer(var1, true)) {
            MatrixStack var22 = new MatrixStack();

            for (int var23 = 0; var23 < 2; var23++) {
               var22.push();
               var22.translate(304 + var23 * 501, 365.0F, 185.0F);
               var22.scale(398.0F, -398.0F, 398.0F);
               var22.multiply(RotationAxis.POSITIVE_Z.rotation(var23 == 0 ? -0.39F : -0.55F));
               var22.multiply(
                  RotationAxis.POSITIVE_Y.rotation(this.field_6 + 0.27F + (GuiManager.field_13 ? (float)Math.sin(System.nanoTime() / 1.0E9) * 0.32F : 0.0F))
               );
               KnifeModule.fn_6(var22, var1x -> var21, NgocLongVanKiem26Enum.values()[var23], false, 15728880);
               var22.pop();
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
      float var8 = (float)(var3 - this.field_4) / this.field_3;
      float var9 = (float)(var5 - this.field_5) / this.field_3;
      if (var9 >= 116.0F && var9 < 548.0F && var8 >= 45.0F && var8 <= 1033.0F) {
         this.field_2 = var8 < 540.0F ? 0 : 1;
         GuiManager.fn_9();
      }

      if (var9 >= 583.0F && var9 <= 642.0F && var8 >= 746.0F && var8 <= 1024.0F) {
         KnifeModule.skin.set(NgocLongVanKiem26Enum.values()[this.field_2]);
         KnifeModule.field_1.setEnabled(true);
         GuiManager.fn_14();
         GuiManager.fn_9();
         this.close();
      }

      if (var9 >= 583.0F && var9 <= 642.0F && var8 <= 240.0F) {
         this.close();
      }

      return true;
   }

   public boolean mouseDragged(Click var1, double var2, double var4) {
      double var6 = var1.x();
      double var8 = var1.y();
      int var10 = var1.button();
      this.field_6 = (float)(this.field_6 + var2 * 0.012F / this.field_3);
      return true;
   }
}
