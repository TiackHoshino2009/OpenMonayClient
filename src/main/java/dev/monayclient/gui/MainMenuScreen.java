package dev.monayclient.gui;

import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerWarningScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2fStack;

public final class MainMenuScreen extends Screen {
   private final TitleScreen field_1;
   public static TitleScreen field_2;
   private float field_3;
   private float field_4;
   private float field_5;
   private int field_6 = -1;
   private int field_7 = -1;
   private long field_8;
   private final float[][] field_9 = new float[][]{
      {40.0F, 310.0F, 440.0F, 63.0F},
      {40.0F, 384.0F, 440.0F, 63.0F},
      {40.0F, 458.0F, 440.0F, 63.0F},
      {40.0F, 532.0F, 214.0F, 57.0F},
      {266.0F, 532.0F, 214.0F, 57.0F},
      {140.0F, 600.0F, 240.0F, 40.0F}
   };

   public MainMenuScreen(TitleScreen var1) {
      super(Text.literal("Monay Client"));
      this.field_1 = var1;
   }

   protected void init() {
      this.field_8 = System.nanoTime();
   }

   public boolean shouldCloseOnEsc() {
      return false;
   }

   public boolean shouldPause() {
      return false;
   }

   private int fn_1(double var1, double var3) {
      var1 = (var1 - this.field_3) / this.field_5;
      var3 = (var3 - this.field_4) / this.field_5;

      for (int var5 = 0; var5 < this.field_9.length; var5++) {
         float[] var6 = this.field_9[var5];
         if (var1 >= var6[0] && var1 < var6[0] + var6[2] && var3 >= var6[1] && var3 < var6[1] + var6[3]) {
            return var5;
         }
      }

      return -1;
   }

   private static void fn_2(GuiCanvas var0, float var1, float var2, float var3, float var4, float var5, int var6, int var7) {
      var0.round(var1, var2, var3, var4, var5, var6);
      var0.round(var1 + 1.6F, var2 + 1.6F, var3 - 3.2F, var4 - 3.2F, var5 - 1.6F, var7);
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      WardrobePreviewRenderer.fn_1(var1, this.width, this.height, true);
      float var5 = GuiManager.field_13 ? (float)(System.nanoTime() - this.field_8) * 1.0E-9F : 0.0F;
      float var6 = GuiManager.field_13 ? Math.min(1.0F, var5 / 0.42F) : 1.0F;
      this.field_5 = Math.min(this.width / 1440.0F, this.height / 808.0F);
      if ((float)this.width / this.height < 1.47) {
         this.field_5 = Math.min(this.width / 1040.0F, this.height / 805.0F);
      }

      this.field_3 = this.width / 2.0F - 260.0F * this.field_5;
      this.field_4 = this.height / 2.0F - 336.0F * this.field_5 + 18.0F * (1.0F - var6) * (1.0F - var6) * this.field_5;
      this.field_6 = this.fn_1(var2, var3);
      String[] var7 = new String[]{
         GuiManager.fn_3("Singleplayer", "Chơi đơn"),
         GuiManager.fn_3("Multiplayer", "Chơi mạng"),
         "Monay Client",
         GuiManager.fn_3("Options", "Tùy chọn"),
         GuiManager.fn_3("Quit Game", "Thoát game"),
         GuiManager.fn_3("Minecraft menu", "Menu Minecraft")
      };
      Matrix3x2fStack var8 = var1.getMatrices();
      var8.pushMatrix();
      var8.translate(this.field_3, this.field_4);
      var8.scale(this.field_5, this.field_5);

      try (GuiCanvas var9 = new GuiCanvas(var1)) {
         var9.round(-10.0F, -5.0F, 540.0F, 694.0F, 35.0F, 1091305987);
         var9.round(-4.0F, 0.0F, 528.0F, 681.0F, 29.0F, 1997472515);
         fn_2(var9, 0.0F, 0.0F, 520.0F, 672.0F, 26.0F, -274313, -15907762);
         fn_2(var9, 5.0F, 5.0F, 510.0F, 662.0F, 22.0F, -15044224, -16443868);
         var9.glow(12.0F, 7.0F, 496.0F, 293.0F, -16443868, -16018785, 0.36F);

         for (int var10 = 0; var10 < 4; var10++) {
            WardrobePreviewRenderer.fn_5(var9, var10 % 2 == 0 ? 19.0F : 501.0F, var10 < 2 ? 19.0F : 653.0F, var10 % 2 == 0 ? 1 : -1, var10 < 2 ? 1 : -1);
         }

         WardrobePreviewRenderer.fn_4(var9, 260.0F, 105.0F, var5);
         var9.image("aura", 161.0F, 9.0F, 198.0F, 193.0F, 1627362591);
         var9.round(204.0F, 49.0F, 112.0F, 112.0F, 11.0F, -3431329);
         if (GuiManager.field_13) {
            float var28 = (float)Math.pow(0.5 + 0.5 * Math.sin(var5 * 1.57F), 5.0);
            WardrobePreviewRenderer.fn_2(var9, 298.0F, 70.0F, 11.0F, (int)(240.0F * var28));
         }

         var9.image("word", 118.0F, 194.0F, 284.0F, 45.0F, -2855);
         var9.flag(152.0F, 252.0F, 30.0F);
         var9.text("VIỆT NAM", 194.0F, 262.0F, 16.5F, -8562);
         var9.diamond(294.0F, 262.0F, 3.5F, 3.5F, -2650062);
         var9.text("1.21.11", 313.0F, 262.0F, 16.5F, -8562);
         WardrobePreviewRenderer.fn_6(var9, 260.0F, 289.0F, 207.0F);

         for (int var29 = 0; var29 < 6; var29++) {
            float[] var11 = this.field_9[var29];
            boolean var12 = var29 == this.field_6 || this.field_6 == -1 && this.field_7 == var29;
            boolean var13 = var29 == 0;
            boolean var14 = var29 == 1 && !this.client.isMultiplayerEnabled();
            float var15 = var11[0];
            float var16 = var11[1];
            float var17 = var11[2];
            float var18 = var11[3];
            int var19 = var14 ? -6718863 : (var13 ? -12382202 : (var12 ? -9106 : (var29 == 5 ? -2441829 : -4131)));
            int var20 = GuiManager.field_22 == 0 ? -13513 : GuiManager.fn_2();
            if (var29 != 5) {
               if (var13) {
                  fn_2(var9, var15, var16, var17, var18, 13.0F, -4689, var12 ? GuiCanvas.fn_6(var20, -1, 0.32F) : var20);
                  var9.image("line", var15 + 13.0F, var16 + 1.0F, var17 - 26.0F, 3.0F, -1711277102);
                  if (GuiManager.field_13) {
                     float var21 = var5 * 0.3F % 1.0F;
                     if (var21 < 0.7F) {
                        var9.clip(var15 + 7.0F, var16 + 1.0F, var17 - 14.0F, var18 - 2.0F);
                        float var22 = var15 - 100.0F + var21 * 920.0F;
                        int var23 = var12 ? GuiCanvas.fn_6(var20, -1, 0.32F) : var20;

                        for (int var24 = -32; var24 < 32; var24++) {
                           int var25 = GuiCanvas.fn_6(var23, -1330, 0.43F * (1.0F - Math.abs(var24) / 32.0F));
                           var9.fill(var22 + var24 * 3, var16 + 3.0F, 3.0F, var18 - 6.0F, var25);
                        }

                        var9.resetClip();
                     }
                  }
               } else {
                  fn_2(var9, var15, var16, var17, var18, 12.0F, var12 ? -737443 : -14129545, var12 ? -15509909 : -15914182);
               }

               WardrobePreviewRenderer.fn_7(var9, var29, var15 + (var29 < 3 ? 32 : 24), var16 + var18 / 2.0F, var13 ? var19 : (var14 ? -7116204 : -13455));
               if (var29 < 3) {
                  float var30 = var15 + var17 - 29.0F + (var12 && GuiManager.field_13 ? 3 : 0);
                  var9.stroke(var30 - 4.0F, var16 + var18 / 2.0F - 6.0F, var30 + 2.0F, var16 + var18 / 2.0F, 2.0F, var13 ? var19 : -1791646);
                  var9.stroke(var30 + 2.0F, var16 + var18 / 2.0F, var30 - 4.0F, var16 + var18 / 2.0F + 6.0F, 2.0F, var13 ? var19 : -1791646);
               }
            }

            var9.center(
               var7[var29],
               var15 + var17 / 2.0F + (var29 != 3 && var29 != 4 ? 0 : 8),
               var16 + var18 / 2.0F,
               var29 == 5 ? 16.0F : (var29 > 2 ? 18.0F : 21.0F),
               var19
            );
         }

         if (this.field_6 == 1 && !this.client.isMultiplayerEnabled()) {
            var9.center(GuiManager.fn_3("Multiplayer unavailable", "Chơi mạng chưa khả dụng"), 260.0F, 649.0F, 14.0F, -13455);
         } else {
            var9.diamond(157.0F, 620.0F, 25.0F, 0.9F, -5610949);
            var9.diamond(363.0F, 620.0F, 25.0F, 0.9F, -5610949);
         }
      }

      var1.drawTexture(RenderPipelines.GUI_TEXTURED, Identifier.of("monayclient", "logo.png"), 206, 51, 0.0F, 0.0F, 108, 108, 512, 512, 512, 512);
      var8.popMatrix();
   }

   private void fn_3(int var1) {
      if (var1 >= 0) {
         GuiManager.fn_9();
         switch (var1) {
            case 0:
               this.client.setScreen(new SelectWorldScreen(this));
               break;
            case 1:
               if (this.client.isMultiplayerEnabled()) {
                  this.client
                     .setScreen((Screen)(this.client.options.skipMultiplayerWarning ? new MultiplayerScreen(this) : new MultiplayerWarningScreen(this)));
               }
               break;
            case 2:
               this.client.setScreen(GuiManager.fn_1(this));
               break;
            case 3:
               this.client.setScreen(new OptionsScreen(this, this.client.options));
               break;
            case 4:
               this.client.scheduleStop();
               break;
            case 5:
               field_2 = this.field_1;
               this.client.setScreen(this.field_1);
         }
      }
   }

   public boolean mouseClicked(Click var1, boolean var2) {
      double var3 = var1.x();
      double var5 = var1.y();
      int var7 = var1.button();
      if (var7 == 0) {
         this.fn_3(this.fn_1(var3, var5));
         return true;
      } else {
         return false;
      }
   }

   public boolean keyPressed(KeyInput var1) {
      int var2 = var1.key();
      int var3 = var1.scancode();
      int var4 = var1.modifiers();
      if (GuiManager.field_10.matchesKey(new KeyInput(var2, var3, 0))) {
         this.client.setScreen(new LongVanScreen(this));
         return true;
      }

      if (GuiManager.field_9.matchesKey(new KeyInput(var2, var3, 0))) {
         this.fn_3(2);
         return true;
      }

      if (var2 == 264 || var2 == 258 || var2 == 265) {
         this.field_7 = Math.floorMod(this.field_7 + (var2 == 265 ? -1 : 1), 6);
         return true;
      }

      if (var2 != 257 && var2 != 335) {
         return super.keyPressed(var1);
      }

      this.fn_3(this.field_7);
      return true;
   }
}
