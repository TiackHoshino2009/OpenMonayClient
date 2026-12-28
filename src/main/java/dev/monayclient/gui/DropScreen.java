package dev.monayclient.gui;

import dev.monayclient.hud.HudModuleIcons;
import dev.monayclient.module.Module;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.joml.Matrix3x2fStack;

public final class DropScreen extends Screen {
   private static final int field_1 = 202;
   private static final int field_2 = 31;
   private static final int field_3 = 44;
   private static final int field_4 = 16;
   private final Screen field_5;
   private final List<GuiHelper_2> field_6 = new ArrayList<>();
   private float field_7 = 1.0F;
   private float field_8;
   private float field_9;
   private float field_10;
   private float field_11;
   private GuiHelper_2 field_12;
   private static final String[] field_13 = new String[]{"Chiến đấu", "Di chuyển", "DonutSMP", "Hiệu ứng", "Tiện ích", "", "Tự động"};

   public DropScreen(Screen var1) {
      super(Text.literal("Monay · Drop"));
      this.field_5 = var1;
      this.fn_1();
      Properties var2 = new Properties();

      try (InputStream var3 = Files.newInputStream(GuiManager.fn_10().resolve("drop.properties"))) {
         var2.load(var3);

         for (GuiHelper_2 var5 : this.field_6) {
            String[] var6 = var2.getProperty("pane" + var5.field_3, "").split(",");
            if (var6.length == 3) {
               var5.field_5 = Boolean.parseBoolean(var6[2]);
               var5.place(Integer.parseInt(var6[0]), Integer.parseInt(var6[1]));
            }
         }
      } catch (Exception var9) {
      }
   }

   private void fn_1() {
      this.field_6.clear();

      for (int var4 : new int[]{0, 1, 2, 3, 4, 6}) {
         this.field_6.add(new GuiHelper_2(var4, this.field_6.size()));
      }
   }

   public void removed() {
      this.field_12 = null;
      Properties var1 = new Properties();

      for (GuiHelper_2 var3 : this.field_6) {
         var1.setProperty("pane" + var3.field_3, var3.field_1 + "," + var3.field_2 + "," + var3.field_5);
      }

      GuiManager.fn_14();

      try (OutputStream var8 = Files.newOutputStream(GuiManager.fn_10().resolve("drop.properties"))) {
         var1.store(var8, "Monay");
      } catch (Exception var7) {
      }
   }

   public void close() {
      this.client.setScreen(this.field_5);
   }

   public boolean shouldPause() {
      return false;
   }

   public void renderBackground(DrawContext var1, int var2, int var3, float var4) {
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      this.field_7 = Math.min(this.width / 1280.0F, this.height / 720.0F);
      this.field_8 = (this.width - 1280.0F * this.field_7) / 2.0F;
      this.field_9 = (this.height - 720.0F * this.field_7) / 2.0F;
      if (this.client.world == null) {
         WardrobePreviewRenderer.fn_1(var1, this.width, this.height, false);
      }

      var1.fill(0, 0, this.width, this.height, GuiManager.field_15 ? -1811609070 : 1107626514);
      Matrix3x2fStack var5 = var1.getMatrices();
      var5.pushMatrix();
      var5.translate(this.field_8, this.field_9);
      var5.scale(this.field_7, this.field_7);
      int var6 = GuiManager.fn_2();
      int var7 = -920326;
      float var8 = (var2 - this.field_8) / this.field_7;
      float var9 = (var3 - this.field_9) / this.field_7;

      try (GuiCanvas var10 = new GuiCanvas(var1)) {
         var10.panel(10.0F, 12.0F, 1257.0F, 54.0F, 15.0F, -13418164, -49606632);
         var10.image("logo", 22.0F, 17.0F, 44.0F, 44.0F, var6);
         var10.text("MONAY", 77.0F, 39.0F, 22.0F, var7);
         var10.text("DROP", 179.0F, 39.0F, 16.0F, var6);
         var10.flag(250.0F, 29.0F, 30.0F);
         var10.text(
            GuiManager.fn_3("Drag headers · Right-click to fold or edit", "Kéo tiêu đề · Chuột phải để thu gọn hoặc chỉnh module"),
            305.0F,
            39.0F,
            15.0F,
            -4799788
         );
         var10.round(915.0F, 20.0F, 129.0F, 38.0F, 10.0F, -14340549);
         var10.center(GuiManager.fn_3("Reset", "Xếp lại"), 980.0F, 39.0F, 16.0F, var7);
         var10.round(1054.0F, 20.0F, 201.0F, 38.0F, 10.0F, var6);
         var10.center(GuiManager.fn_3("Sidebar menu", "Menu thanh bên"), 1154.0F, 39.0F, 16.0F, -15985894);

         for (GuiHelper_2 var12 : this.field_6) {
            int var13 = var12.field_1;
            int var14 = var12.field_2;
            var10.round(var13 + 2, var14 + 6, 202.0F, var12.height(), 14.0F, 1543503872);
            var10.panel(var13, var14, 202.0F, var12.height(), 14.0F, var12 == this.field_12 ? var6 : -12695213, -83029478);
            var10.image(GuiManager.field_3[var12.field_3], var13 + 12, var14 + 10, 24.0F, 24.0F, var6);
            var10.text(GuiManager.fn_3(GuiManager.field_2[var12.field_3], field_13[var12.field_3]), var13 + 44, var14 + 22, 17.0F, var7);
            var10.right(var12.field_5 ? "+" : "-", var13 + 202 - 13, var14 + 21, 20.0F, var6);
            if (!var12.field_5) {
               var10.fill(var13 + 9, var14 + 44 - 2, 184.0F, 1.0F, -14076865);

               for (int var15 = 0; var15 < var12.rows(); var15++) {
                  Module var16 = GuiManager.field_7.get(var12.field_3).get(var15 + var12.field_4);
                  int var17 = var14 + 44 + var15 * 31;
                  boolean var18 = var12.hit(var8, var9) && var9 >= var17 && var9 < var17 + 31;
                  if (var18 || var16.enabled()) {
                     var10.round(var13 + 6, var17 + 2, 188.0F, 27.0F, 6.0F, var18 ? -14273213 : GuiCanvas.fn_5(var6, 28));
                  }

                  if (var16.enabled()) {
                     var10.round(var13 + 7, var17 + 7, 3.0F, 17.0F, 1.5F, var6);
                  }

                  var10.text(GuiCanvas.fn_8(GuiManager.fn_4(var16), 14.0F, 156.0F), var13 + 15, var17 + 15, 14.0F, var16.enabled() ? var6 : -3221793);

                  for (int var19 = 0; var19 < 3; var19++) {
                     var10.round(var13 + 202 - 23, var17 + 10 + var19 * 5, 3.0F, 3.0F, 1.5F, -7101003);
                  }
               }

               if (var12.count() > 16) {
                  float var27 = 496.0F / var12.count();
                  var10.round(var13 + 202 - 5, var14 + 44 + var12.field_4 * var27, 2.0F, 16.0F * var27, 1.0F, var6);
               }
            }
         }

         var10.round(10.0F, 677.0F, 1257.0F, 34.0F, 10.0F, -351727850);
         var10.center(
            GuiManager.fn_3("Click to toggle    /    Wheel to scroll    /    Esc to close", "Nhấp để bật tắt    /    Lăn chuột để cuộn    /    Esc để đóng"),
            640.0F,
            694.0F,
            14.0F,
            -4996914
         );
      } finally {
         var5.popMatrix();
      }
   }

   public boolean mouseClicked(Click var1, boolean var2) {
      double var3 = var1.x();
      double var5 = var1.y();
      int var7 = var1.button();
      float var8 = (float)(var3 - this.field_8) / this.field_7;
      float var9 = (float)(var5 - this.field_9) / this.field_7;
      if (var9 >= 20.0F && var9 <= 58.0F && var7 == 0) {
         if (var8 >= 1054.0F && var8 <= 1255.0F) {
            GuiManager.field_12 = false;
            this.client.setScreen(new SusEspScreen(this.field_5));
            return true;
         }

         if (var8 >= 915.0F && var8 <= 1044.0F) {
            this.fn_1();
            return true;
         }
      }

      for (int var10 = this.field_6.size() - 1; var10 >= 0; var10--) {
         GuiHelper_2 var11 = this.field_6.get(var10);
         if (var11.hit(var8, var9)) {
            this.field_6.remove(var10);
            this.field_6.add(var11);
            if (var9 < var11.field_2 + 44) {
               if (var7 == 1 || var8 > var11.field_1 + 202 - 32) {
                  var11.field_5 = !var11.field_5;
                  var11.place(var11.field_1, var11.field_2);
               } else if (var7 == 0) {
                  this.field_12 = var11;
                  this.field_10 = var8 - var11.field_1;
                  this.field_11 = var9 - var11.field_2;
               }
            } else {
               int var12 = (int)(var9 - var11.field_2 - 44.0F) / 31;
               if (var12 >= var11.rows()) {
                  return true;
               }

               Module var13 = GuiManager.field_7.get(var11.field_3).get(var11.field_4 + var12);
               if (var7 == 1 || var8 > var11.field_1 + 202 - 35) {
                  SusEspScreen var14 = new SusEspScreen(this);
                  var14.showSettings(var13);
                  this.client.setScreen(var14);
               } else if (var7 == 0) {
                  HudModuleIcons.fn_4(var13);
               }
            }

            return true;
         }
      }

      return false;
   }

   public boolean mouseDragged(Click var1, double var2, double var4) {
      double var6 = var1.x();
      double var8 = var1.y();
      int var10 = var1.button();
      if (this.field_12 == null) {
         return false;
      }

      this.field_12
         .place(
            Math.round((float)(var6 - this.field_8) / this.field_7 - this.field_10), Math.round((float)(var8 - this.field_9) / this.field_7 - this.field_11)
         );
      return true;
   }

   public boolean mouseReleased(Click var1) {
      double var2 = var1.x();
      double var4 = var1.y();
      int var6 = var1.button();
      this.field_12 = null;
      return true;
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      for (int var9 = this.field_6.size() - 1; var9 >= 0; var9--) {
         GuiHelper_2 var10 = this.field_6.get(var9);
         if (var10.hit((float)(var1 - this.field_8) / this.field_7, (float)(var3 - this.field_9) / this.field_7)) {
            var10.field_4 = Math.clamp(var10.field_4 - (int)Math.signum(var7) * 3, 0, var10.count() - var10.rows());
            return true;
         }
      }

      return false;
   }

   public boolean keyPressed(KeyInput var1) {
      int var2 = var1.key();
      int var3 = var1.scancode();
      int var4 = var1.modifiers();
      if (var2 == 344) {
         this.close();
         return true;
      } else {
         return super.keyPressed(var1);
      }
   }
}
