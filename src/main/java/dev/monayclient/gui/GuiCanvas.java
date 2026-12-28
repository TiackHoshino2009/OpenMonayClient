package dev.monayclient.gui;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;

public final class GuiCanvas implements AutoCloseable {
   private static final Identifier field_1 = Identifier.of("monayclient", "textures/gui/monay.png");
   private static final Map<String, XYWRecord_2> field_2 = new HashMap<>();
   private static final XYWRecord_2[] field_3 = new XYWRecord_2[65536];
   private static final float field_4 = 9.765625E-4F;
   private final GuiVertexConsumer field_5;
   private float field_6;
   private float field_7;
   private float field_8;
   private float field_9;

   private static int fn_1(String var0) {
      return Integer.parseInt(var0);
   }

   private static XYWRecord_2 fn_2(char var0) {
      return field_3[var0] == null ? field_3[63] : field_3[var0];
   }

   public GuiCanvas(DrawContext var1) {
      this.field_5 = new GuiVertexConsumer(var1, false);
      this.resetClip();
   }

   public void clip(float var1, float var2, float var3, float var4) {
      this.field_6 = var1;
      this.field_7 = var2;
      this.field_8 = var1 + var3;
      this.field_9 = var2 + var4;
   }

   public void resetClip() {
      this.clip(-10000.0F, -10000.0F, 20000.0F, 20000.0F);
   }

   private void fn_3(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      if (!(var3 <= 0.0F)
         && !(var4 <= 0.0F)
         && var9 >>> 24 != 0
         && !(var1 + var3 <= this.field_6)
         && !(var2 + var4 <= this.field_7)
         && !(var1 >= this.field_8)
         && !(var2 >= this.field_9)) {
         float var10 = Math.max(this.field_6, var1);
         float var11 = Math.max(this.field_7, var2);
         float var12 = Math.min(this.field_8, var1 + var3);
         float var13 = Math.min(this.field_9, var2 + var4);
         float var14 = (var5 + var7 * (var10 - var1) / var3) * 9.765625E-4F;
         float var15 = (var6 + var8 * (var11 - var2) / var4) * 9.765625E-4F;
         float var16 = (var5 + var7 * (var12 - var1) / var3) * 9.765625E-4F;
         float var17 = (var6 + var8 * (var13 - var2) / var4) * 9.765625E-4F;
         this.field_5.vertex(var10, var11, 0.0F).texture(var14, var15).color(var9);
         this.field_5.vertex(var10, var13, 0.0F).texture(var14, var17).color(var9);
         this.field_5.vertex(var12, var13, 0.0F).texture(var16, var17).color(var9);
         this.field_5.vertex(var12, var11, 0.0F).texture(var16, var15).color(var9);
      }
   }

   public void glow(float var1, float var2, float var3, float var4, int var5, int var6, float var7) {
      int var8 = 20;
      int var9 = 14;
      XYWRecord_2 var10 = field_2.get("solid");
      float var11 = (var10.x() + 3) * 9.765625E-4F;
      float var12 = (var10.y() + 3) * 9.765625E-4F;
      float var13 = var3 / 20.0F;
      float var14 = var4 / 14.0F;
      int[] var15 = new int[21];
      int[] var16 = new int[21];
      Arrays.fill(var15, var5);

      for (int var17 = 0; var17 < 14; var17++) {
         float var18 = 2.0F * (var17 + 1) / 14.0F - 1.0F;

         for (int var19 = 0; var19 <= 20; var19++) {
            float var20 = 2.0F * var19 / 20.0F - 1.0F;
            float var21 = Math.max(0.0F, 1.0F - var20 * var20 - var18 * var18);
            var16[var19] = fn_6(var5, var6, var7 * var21 * var21);
         }

         float var24 = var2 + var17 * var14;
         float var25 = var2 + (var17 + 1) * var14;

         for (int var26 = 0; var26 < 20; var26++) {
            float var22 = var1 + var26 * var13;
            float var23 = var1 + (var26 + 1) * var13;
            this.field_5.vertex(var22, var24, 0.0F).texture(var11, var12).color(var15[var26]);
            this.field_5.vertex(var22, var25, 0.0F).texture(var11, var12).color(var16[var26]);
            this.field_5.vertex(var23, var25, 0.0F).texture(var11, var12).color(var16[var26 + 1]);
            this.field_5.vertex(var23, var24, 0.0F).texture(var11, var12).color(var15[var26 + 1]);
         }

         int[] var27 = var15;
         var15 = var16;
         var16 = var27;
      }
   }

   public void image(String var1, float var2, float var3, float var4, float var5, int var6) {
      XYWRecord_2 var7 = field_2.get(var1);
      if (var7 != null) {
         this.fn_3(var2, var3, var4, var5, var7.x(), var7.y(), var7.w(), var7.h(), var6);
      }
   }

   public void fill(float var1, float var2, float var3, float var4, int var5) {
      XYWRecord_2 var6 = field_2.get("solid");
      this.fn_3(var1, var2, var3, var4, var6.x() + 2, var6.y() + 2, 3.0F, 3.0F, var5);
   }

   public void gradient(float var1, float var2, float var3, float var4, int var5, int var6, int var7, int var8) {
      XYWRecord_2 var9 = field_2.get("solid");
      float var10 = (var9.x() + 3) * 9.765625E-4F;
      float var11 = (var9.y() + 3) * 9.765625E-4F;
      this.field_5.vertex(var1, var2, 0.0F).texture(var10, var11).color(var5);
      this.field_5.vertex(var1, var2 + var4, 0.0F).texture(var10, var11).color(var8);
      this.field_5.vertex(var1 + var3, var2 + var4, 0.0F).texture(var10, var11).color(var7);
      this.field_5.vertex(var1 + var3, var2, 0.0F).texture(var10, var11).color(var6);
   }

   private void fn_4(float var1, float var2, int var3) {
      XYWRecord_2 var4 = field_2.get("solid");
      this.field_5.vertex(var1, var2, 0.0F).texture((var4.x() + 3) * 9.765625E-4F, (var4.y() + 3) * 9.765625E-4F).color(var3);
   }

   public void stroke(float var1, float var2, float var3, float var4, float var5, int var6) {
      float var7 = var3 - var1;
      float var8 = var4 - var2;
      float var9 = (float)Math.sqrt(var7 * var7 + var8 * var8);
      if (!(var9 < 1.0E-4F)) {
         float var10 = -var8 * var5 / (var9 * 2.0F);
         float var11 = var7 * var5 / (var9 * 2.0F);
         this.fn_4(var1 - var10, var2 - var11, var6);
         this.fn_4(var1 + var10, var2 + var11, var6);
         this.fn_4(var3 + var10, var4 + var11, var6);
         this.fn_4(var3 - var10, var4 - var11, var6);
      }
   }

   public void triangle(float var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      this.fn_4(var1, var2, var7);
      if ((var3 - var1) * (var6 - var2) > (var4 - var2) * (var5 - var1)) {
         this.fn_4(var5, var6, var7);
         this.fn_4(var3, var4, var7);
      } else {
         this.fn_4(var3, var4, var7);
         this.fn_4(var5, var6, var7);
      }

      this.fn_4(var1, var2, var7);
   }

   public void diamond(float var1, float var2, float var3, float var4, int var5) {
      this.fn_4(var1, var2 - var4, var5);
      this.fn_4(var1 - var3, var2, var5);
      this.fn_4(var1, var2 + var4, var5);
      this.fn_4(var1 + var3, var2, var5);
   }

   public void star(float var1, float var2, float var3, int var4) {
      for (int var5 = 0; var5 < 10; var5++) {
         double var6 = Math.PI * (0.2 * var5 - 0.5);
         double var8 = var6 + (Math.PI / 5);
         float var10 = var3 * (var5 % 2 == 0 ? 1.0F : 0.381966F);
         float var11 = var3 * (var5 % 2 == 0 ? 0.381966F : 1.0F);
         this.triangle(
            var1,
            var2,
            var1 + (float)Math.cos(var6) * var10,
            var2 + (float)Math.sin(var6) * var10,
            var1 + (float)Math.cos(var8) * var11,
            var2 + (float)Math.sin(var8) * var11,
            var4
         );
      }
   }

   public void flag(float var1, float var2, float var3) {
      this.round(var1, var2, var3, var3 * 2.0F / 3.0F, Math.max(1.0F, var3 / 15.0F), -2484451);
      this.star(var1 + var3 * 0.5F, var2 + var3 / 3.0F, var3 * 0.2F, -256);
   }

   public void round(float var1, float var2, float var3, float var4, float var5, int var6) {
      float var7 = Math.min(var5, Math.min(var3, var4) / 2.0F);
      if (var7 < 0.6F) {
         this.fill(var1, var2, var3, var4, var6);
      } else {
         XYWRecord_2 var8 = field_2.get("circle");
         this.fill(var1 + var7, var2, var3 - 2.0F * var7, var4, var6);
         this.fill(var1, var2 + var7, var7, var4 - 2.0F * var7, var6);
         this.fill(var1 + var3 - var7, var2 + var7, var7, var4 - 2.0F * var7, var6);
         this.fn_3(var1, var2, var7, var7, var8.x(), var8.y(), 32.0F, 32.0F, var6);
         this.fn_3(var1 + var3 - var7, var2, var7, var7, var8.x() + 32, var8.y(), 32.0F, 32.0F, var6);
         this.fn_3(var1, var2 + var4 - var7, var7, var7, var8.x(), var8.y() + 32, 32.0F, 32.0F, var6);
         this.fn_3(var1 + var3 - var7, var2 + var4 - var7, var7, var7, var8.x() + 32, var8.y() + 32, 32.0F, 32.0F, var6);
      }
   }

   public void panel(float var1, float var2, float var3, float var4, float var5, int var6, int var7) {
      this.round(var1, var2, var3, var4, var5, var6);
      this.round(var1 + 1.0F, var2 + 1.0F, var3 - 2.0F, var4 - 2.0F, var5 - 1.0F, var7);
   }

   public static int fn_5(int var0, int var1) {
      return var0 & 16777215 | Math.clamp(var1, 0, 255) << 24;
   }

   public static int fn_6(int var0, int var1, float var2) {
      return 0xFF000000
         | Math.round((var0 >> 16 & 0xFF) * (1.0F - var2) + (var1 >> 16 & 0xFF) * var2) << 16
         | Math.round((var0 >> 8 & 0xFF) * (1.0F - var2) + (var1 >> 8 & 0xFF) * var2) << 8
         | Math.round((var0 & 0xFF) * (1.0F - var2) + (var1 & 0xFF) * var2);
   }

   public static float fn_7(String var0, float var1) {
      float var2 = 0.0F;

      for (int var3 = 0; var3 < var0.length(); var3++) {
         var2 += fn_2(var0.charAt(var3)).advance() - 0.95F;
      }

      return var2 * var1 / 36.0F;
   }

   public static String fn_8(String var0, float var1, float var2) {
      if (fn_7(var0, var1) <= var2) {
         return var0;
      }

      float var3 = fn_7("…", var1);
      int var4 = 0;

      while (var4 < var0.length() && (var3 += (fn_2(var0.charAt(var4)).advance() - 0.95F) * var1 / 36.0F) <= var2) {
         var4++;
      }

      return var0.substring(0, var4) + "…";
   }

   public float text(String var1, float var2, float var3, float var4, int var5) {
      float var6 = var4 / 36.0F;
      float var7 = var3 + var4 * 0.36F;

      for (int var8 = 0; var8 < var1.length(); var8++) {
         char var9 = var1.charAt(var8);
         XYWRecord_2 var10 = fn_2(var9);
         if (var9 != ' ') {
            this.fn_3(
               var2 + var10.left() * var6,
               var7 + var10.top() * var6,
               var10.w() * var6,
               var10.h() * var6,
               var10.x(),
               var10.y(),
               var10.w(),
               var10.h(),
               var5
            );
         }

         var2 += (var10.advance() - 0.95F) * var6;
      }

      return var2;
   }

   public void center(String var1, float var2, float var3, float var4, int var5) {
      this.text(var1, var2 - fn_7(var1, var4) / 2.0F, var3, var4, var5);
   }

   public void right(String var1, float var2, float var3, float var4, int var5) {
      this.text(var1, var2 - fn_7(var1, var4), var3, var4, var5);
   }

   @Override
   public void close() {
      this.field_5.close();
   }

   static {
      try (BufferedReader var0 = new BufferedReader(
            new InputStreamReader(Objects.requireNonNull(GuiCanvas.class.getResourceAsStream("/assets/monayclient/atlas.txt")), StandardCharsets.UTF_8)
         )) {
         String var1;
         while ((var1 = var0.readLine()) != null) {
            String[] var2 = var1.split(" ");
            XYWRecord_2 var3 = new XYWRecord_2(
               fn_1(var2[1]), fn_1(var2[2]), fn_1(var2[3]), fn_1(var2[4]), fn_1(var2[5]), fn_1(var2[6]), Float.parseFloat(var2[7])
            );
            if (Character.isDigit(var2[0].charAt(0))) {
               field_3[fn_1(var2[0])] = var3;
            } else {
               field_2.put(var2[0], var3);
            }
         }
      } catch (IOException var6) {
         throw new UncheckedIOException(var6);
      }
   }
}
