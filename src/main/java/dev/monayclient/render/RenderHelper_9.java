package dev.monayclient.render;

import dev.monayclient.format.TextFormatUtil;
import dev.monayclient.render.gl.GlSampler;
import dev.monayclient.render.gl.TextureRecord;
import dev.monayclient.render.glass.GlassBatchRenderer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;

public class RenderHelper_9 {
   public static RenderHelper_9 field_1;
   public static RenderHelper_9 field_2;
   static final TextFormatUtil field_3 = new TextFormatUtil();
   static final TextFormatUtil field_4 = new TextFormatUtil();
   public final MeshBuilder field_5;
   public final MeshBuilder field_6;
   final boolean field_7;
   int field_8;
   int field_9;
   double field_10;
   double field_11;
   double field_12;
   double field_13;

   public RenderHelper_9(boolean var1) {
      this.field_7 = var1;
      this.field_5 = new MeshBuilder(var1 ? OutlinePostRenderer.field_10 : OutlinePostRenderer.field_8);
      this.field_6 = new MeshBuilder(OutlinePostRenderer.field_9);
   }

   public static void fn_1() {
      field_1 = new RenderHelper_9(false);
      field_2 = new RenderHelper_9(true);
   }

   public static void fn_2(double var0, double var2, double var4, double var6, int var8) {
      if (TextFormatUtil.fn_5(var8) != 0) {
         int var9 = TextFormatUtil.fn_2(var8);
         int var10 = TextFormatUtil.fn_3(var8);
         int var11 = TextFormatUtil.fn_4(var8);
         int var12 = TextFormatUtil.fn_5(var8);
         TextFormatUtil var13 = field_3.set(var9, var10, var11, var12);
         boolean var14 = field_1.isBatching();
         if (!var14) {
            field_1.begin();
         }

         field_1.rect(var0, var2, var4 - var0, var6 - var2, var13);
         if (!var14) {
            field_1.draw();
         }
      }
   }

   public static void fn_3(double var0, double var2, double var4, double var6, TextFormatUtil var8) {
      int var9 = var8.getPacked();
      fn_2(var0, var2, var4, var6, var9);
   }

   public static void fn_4(TextFormatUtil var0, double var1, double var3, double var5, double var7, double var9) {
      fn_5(var0, var1, var3, var5, var7, var9, var9, var9, var9);
   }

   public static void fn_5(TextFormatUtil var0, double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15) {
      if (var0.field_18 != 0) {
         if (var5 < var1) {
            double var17 = var1;
            var1 = var5;
            var5 = var17;
         }

         if (var7 < var3) {
            double var56 = var3;
            var3 = var7;
            var7 = var56;
         }

         double var57 = var5 - var1;
         double var19 = var7 - var3;
         if (!(var57 <= 0.0)) {
            if (!(var19 <= 0.0)) {
               double var21 = Math.min(var57, var19) / 2.0;
               double var23 = fn_14(var9, var21);
               double var25 = fn_14(var11, var21);
               double var27 = fn_14(var13, var21);
               double var29 = fn_14(var15, var21);
               TextFormatUtil var31 = field_3.set(var0.field_15, var0.field_16, var0.field_17, var0.field_18);
               TextFormatUtil var32 = field_4.set(var0.field_15, var0.field_16, var0.field_17, var0.field_18);
               int var33 = var0.field_18;
               int var34 = (int)Math.floor(var3);
               int var35 = (int)Math.ceil(var7);
               double var36 = var3 + Math.max(var23, var25);
               double var38 = var7 - Math.max(var27, var29);
               boolean var40 = field_1.isBatching();
               if (!var40) {
                  field_1.begin();
               }

               int var41 = Math.max(var34, (int)Math.ceil(var3 + Math.max(var23, var25)));
               int var42 = Math.min(var35, (int)Math.floor(var7 - Math.max(var27, var29)));
               if (var42 > var41) {
                  double var43 = Math.ceil(var1);
                  double var45 = Math.floor(var5);
                  double var47 = var42 - var41;
                  if (var45 > var43) {
                     field_1.rect(var43, var41, var45 - var43, var47, var31);
                  }

                  if (var43 > var1) {
                     var32.field_18 = (int)(var33 * (var43 - var1));
                     field_1.rect(var43 - 1.0, var41, 1.0, var47, var32);
                  }

                  if (var5 > var45) {
                     var32.field_18 = (int)(var33 * (var5 - var45));
                     field_1.rect(var45, var41, 1.0, var47, var32);
                  }
               }

               for (int var58 = var34; var58 < var35; var58++) {
                  if (var58 >= var41 && var58 < var42) {
                     var58 = var42 - 1;
                  } else {
                     double var44 = var58 + 0.5;
                     var31.field_18 = (int)(var33 * MathHelper.clamp(Math.min(var44 - var3, var7 - var44) + 0.5, 0.0, 1.0));
                     double var46 = fn_12(var1, var3, var7, var44, var23, var27);
                     double var48 = fn_13(var5, var3, var7, var44, var25, var29);
                     if (!(var48 <= var46)) {
                        if (!(var44 < var36) && !(var44 > var38)) {
                           int var59 = (int)Math.ceil(var46);
                           int var60 = (int)Math.floor(var48);
                           double var61 = var59 - var46;
                           if (var61 > 0.01 && var61 < 0.99) {
                              var32.field_18 = (int)(var0.field_18 * var61);
                              field_1.rect(var59 - 1, var58, 1.0, 1.0, var32);
                           }

                           if (var60 > var59) {
                              field_1.rect(var59, var58, var60 - var59, 1.0, var31);
                           }

                           double var54 = var48 - var60;
                           if (var54 > 0.01 && var54 < 0.99) {
                              var32.field_18 = (int)(var0.field_18 * var54);
                              field_1.rect(var60, var58, 1.0, 1.0, var32);
                           }
                        } else {
                           int var50 = (int)Math.floor(var46) - 1;
                           int var51 = (int)Math.ceil(var46) + 2;
                           int var52 = (int)Math.ceil(var48) + 1;
                           int var53 = (int)Math.floor(var48) - 2;
                           if (var53 > var51) {
                              fn_6(var50, var51, var58, var44, var1, var3, var5, var7, var23, var25, var27, var29, var33, var31, var32);
                              field_1.rect(var51, var58, var53 - var51, 1.0, var31);
                              fn_6(var53, var52, var58, var44, var1, var3, var5, var7, var23, var25, var27, var29, var33, var31, var32);
                           } else {
                              fn_6(var50, var52, var58, var44, var1, var3, var5, var7, var23, var25, var27, var29, var33, var31, var32);
                           }
                        }
                     }
                  }
               }

               if (!var40) {
                  field_1.draw();
               }
            }
         }
      }
   }

   static void fn_6(
      int var0,
      int var1,
      int var2,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      double var17,
      double var19,
      int var21,
      TextFormatUtil var22,
      TextFormatUtil var23
   ) {
      for (int var24 = var0; var24 < var1; var24++) {
         double var25 = (
               fn_7(var24 + 0.25, var3 - 0.25, var5, var7, var9, var11, var13, var15, var17, var19)
                  + fn_7(var24 + 0.75, var3 - 0.25, var5, var7, var9, var11, var13, var15, var17, var19)
                  + fn_7(var24 + 0.25, var3 + 0.25, var5, var7, var9, var11, var13, var15, var17, var19)
                  + fn_7(var24 + 0.75, var3 + 0.25, var5, var7, var9, var11, var13, var15, var17, var19)
            )
            * 0.25;
         if (!(var25 <= 0.004)) {
            if (var25 >= 0.996) {
               field_1.rect(var24, var2, 1.0, 1.0, var22);
            } else {
               var23.field_18 = (int)(var21 * var25);
               field_1.rect(var24, var2, 1.0, 1.0, var23);
            }
         }
      }
   }

   static double fn_7(
      double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16, double var18
   ) {
      double var20 = (var8 - var4) * 0.5;
      double var22 = (var10 - var6) * 0.5;
      double var24 = var0 - (var4 + var20);
      double var26 = var2 - (var6 + var22);
      double var28 = var24 < 0.0 ? (var26 < 0.0 ? var12 : var16) : (var26 < 0.0 ? var14 : var18);
      double var30 = Math.abs(var24) - (var20 - var28);
      double var32 = Math.abs(var26) - (var22 - var28);
      double var34 = Math.max(var30, 0.0);
      double var36 = Math.max(var32, 0.0);
      double var38 = Math.sqrt(var34 * var34 + var36 * var36) + Math.min(Math.max(var30, var32), 0.0) - var28;
      return MathHelper.clamp(0.5 - var38, 0.0, 1.0);
   }

   public static void fn_8(
      TextFormatUtil var0, double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15, double var17
   ) {
      if (var0.field_18 != 0) {
         if (!(var17 <= 0.0)) {
            if (var5 < var1) {
               double var19 = var1;
               var1 = var5;
               var5 = var19;
            }

            if (var7 < var3) {
               double var83 = var3;
               var3 = var7;
               var7 = var83;
            }

            double var84 = var5 - var1;
            double var21 = var7 - var3;
            if (!(var84 <= 0.0)) {
               if (!(var21 <= 0.0)) {
                  double var23 = Math.min(var17, Math.min(var84, var21) / 2.0);
                  double var25 = Math.min(var84, var21) / 2.0;
                  double var27 = fn_14(var9, var25);
                  double var29 = fn_14(var11, var25);
                  double var31 = fn_14(var13, var25);
                  double var33 = fn_14(var15, var25);
                  double var35 = var1 + var23;
                  double var37 = var3 + var23;
                  double var39 = var5 - var23;
                  double var41 = var7 - var23;
                  if (!(var39 <= var35) && !(var41 <= var37)) {
                     double var43 = Math.max(0.0, var27 - var23);
                     double var45 = Math.max(0.0, var29 - var23);
                     double var47 = Math.max(0.0, var31 - var23);
                     double var49 = Math.max(0.0, var33 - var23);
                     TextFormatUtil var51 = field_3.set(var0.field_15, var0.field_16, var0.field_17, var0.field_18);
                     TextFormatUtil var52 = field_4.set(var0.field_15, var0.field_16, var0.field_17, var0.field_18);
                     int var53 = (int)Math.ceil(var3);
                     int var54 = (int)Math.floor(var7);
                     int var55 = (int)Math.ceil(var37);
                     int var56 = (int)Math.floor(var41);
                     boolean var57 = field_1.isBatching();
                     if (!var57) {
                        field_1.begin();
                     }

                     for (int var58 = var53; var58 < var54; var58++) {
                        double var59 = var58 + 0.5;
                        double var61 = fn_12(var1, var3, var7, var59, var27, var31);
                        double var63 = fn_13(var5, var3, var7, var59, var29, var33);
                        if (!(var63 <= var61)) {
                           int var65 = (int)Math.ceil(var61);
                           int var66 = (int)Math.floor(var63);
                           double var67 = var65 - var61;
                           double var69 = var63 - var66;
                           if (var58 >= var55 && var58 < var56) {
                              double var71 = fn_12(var35, var37, var41, var59, var43, var47);
                              double var73 = fn_13(var39, var37, var41, var59, var45, var49);
                              int var75 = (int)Math.floor(var71);
                              int var76 = (int)Math.ceil(var73);
                              double var77 = var71 - var75;
                              double var79 = var76 - var73;
                              if (var67 > 0.01 && var67 < 0.99) {
                                 var52.field_18 = (int)(var0.field_18 * var67);
                                 field_1.rect(var65 - 1, var58, 1.0, 1.0, var52);
                              }

                              int var81 = Math.min(var75, var66);
                              if (var81 > var65) {
                                 field_1.rect(var65, var58, var81 - var65, 1.0, var51);
                              }

                              if (var77 > 0.01 && var77 < 0.99 && var75 >= var65 && var75 < var66) {
                                 var52.field_18 = (int)(var0.field_18 * var77);
                                 field_1.rect(var75, var58, 1.0, 1.0, var52);
                              }

                              if (var79 > 0.01 && var79 < 0.99 && var76 - 1 >= var65 && var76 - 1 < var66) {
                                 var52.field_18 = (int)(var0.field_18 * var79);
                                 field_1.rect(var76 - 1, var58, 1.0, 1.0, var52);
                              }

                              int var82 = Math.max(var76, var65);
                              if (var66 > var82) {
                                 field_1.rect(var82, var58, var66 - var82, 1.0, var51);
                              }

                              if (var69 > 0.01 && var69 < 0.99) {
                                 var52.field_18 = (int)(var0.field_18 * var69);
                                 field_1.rect(var66, var58, 1.0, 1.0, var52);
                              }
                           } else {
                              if (var67 > 0.01 && var67 < 0.99) {
                                 var52.field_18 = (int)(var0.field_18 * var67);
                                 field_1.rect(var65 - 1, var58, 1.0, 1.0, var52);
                              }

                              if (var66 > var65) {
                                 field_1.rect(var65, var58, var66 - var65, 1.0, var51);
                              }

                              if (var69 > 0.01 && var69 < 0.99) {
                                 var52.field_18 = (int)(var0.field_18 * var69);
                                 field_1.rect(var66, var58, 1.0, 1.0, var52);
                              }
                           }
                        }
                     }

                     if (!var57) {
                        field_1.draw();
                     }
                  } else {
                     fn_5(var0, var1, var3, var5, var7, var27, var29, var31, var33);
                  }
               }
            }
         }
      }
   }

   public static void fn_9(TextFormatUtil var0, double var1, double var3, double var5) {
      if (!(var5 <= 0.0) && Double.isFinite(var5)) {
         fn_4(var0, var1 - var5, var3 - var5, var1 + var5, var3 + var5, var5);
      }
   }

   public static void fn_10(int var0, double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15) {
      fn_5(field_3.setPacked(var0), var1, var3, var5, var7, var9, var11, var13, var15);
   }

   public static void fn_11(int var0, double var1, double var3, double var5) {
      if (!(var5 <= 0.0) && Double.isFinite(var5)) {
         fn_4(field_3.setPacked(var0), var1 - var5, var3 - var5, var1 + var5, var3 + var5, var5);
      }
   }

   static double fn_12(double var0, double var2, double var4, double var6, double var8, double var10) {
      if (var8 > 0.0 && var6 < var2 + var8) {
         double var20 = var0 + var8;
         double var21 = var2 + var8;
         double var22 = var6 - var21;
         double var23 = Math.sqrt(Math.max(0.0, var8 * var8 - var22 * var22));
         return var20 - var23;
      } else if (var10 > 0.0 && var6 > var4 - var10) {
         double var12 = var0 + var10;
         double var14 = var4 - var10;
         double var16 = var6 - var14;
         double var18 = Math.sqrt(Math.max(0.0, var10 * var10 - var16 * var16));
         return var12 - var18;
      } else {
         return var0;
      }
   }

   static double fn_13(double var0, double var2, double var4, double var6, double var8, double var10) {
      if (var8 > 0.0 && var6 < var2 + var8) {
         double var20 = var0 - var8;
         double var21 = var2 + var8;
         double var22 = var6 - var21;
         double var23 = Math.sqrt(Math.max(0.0, var8 * var8 - var22 * var22));
         return var20 + var23;
      } else if (var10 > 0.0 && var6 > var4 - var10) {
         double var12 = var0 - var10;
         double var14 = var4 - var10;
         double var16 = var6 - var14;
         double var18 = Math.sqrt(Math.max(0.0, var10 * var10 - var16 * var16));
         return var12 + var18;
      } else {
         return var0;
      }
   }

   static double fn_14(double var0, double var2) {
      return Double.isNaN(var0) ? 0.0 : MathHelper.clamp(var0, 0.0, var2);
   }

   public void setAlpha(double var1) {
      this.field_5.field_3 = var1;
   }

   public void begin() {
      this.field_5.begin();
      this.field_6.begin();
      this.field_9 = 0;
   }

   void fn_15(double var1, double var3) {
      if (this.field_9++ == 0) {
         this.field_12 = var1;
         this.field_10 = var1;
         this.field_13 = var3;
         this.field_11 = var3;
      } else {
         if (var1 < this.field_10) {
            this.field_10 = var1;
         } else if (var1 > this.field_12) {
            this.field_12 = var1;
         }

         if (var3 < this.field_11) {
            this.field_11 = var3;
         } else if (var3 > this.field_13) {
            this.field_13 = var3;
         }
      }
   }

   public void flush() {
      if (this.field_8 != 0) {
         if (this == field_1) {
            GlassBatchRenderer.fn_5();
         }

         if (this.field_9 > 0) {
            this.draw();
            this.begin();
         }

         if (this == field_1) {
            RenderHelper_7.fn_6();
         }
      }
   }

   public void flushIfOverlapping(double var1, double var3, double var5, double var7) {
      if (this.field_8 != 0) {
         if (var5 < var1) {
            double var9 = var1;
            var1 = var5;
            var5 = var9;
         }

         if (var7 < var3) {
            double var11 = var3;
            var3 = var7;
            var7 = var11;
         }

         boolean var12 = this.field_9 > 0 && !(var5 < this.field_10) && !(var1 > this.field_12) && !(var7 < this.field_11) && !(var3 > this.field_13);
         if (var12 || this == field_1 && (RenderHelper_7.fn_1(var1, var3, var5, var7) || GlassBatchRenderer.fn_2(var1, var3, var5, var7))) {
            this.flush();
         }
      }
   }

   public void flushIfOverlappingShapes(double var1, double var3, double var5, double var7) {
      if (this.field_8 != 0) {
         if (var5 < var1) {
            double var9 = var1;
            var1 = var5;
            var5 = var9;
         }

         if (var7 < var3) {
            double var11 = var3;
            var3 = var7;
            var7 = var11;
         }

         boolean var12 = this.field_9 > 0 && !(var5 < this.field_10) && !(var1 > this.field_12) && !(var7 < this.field_11) && !(var3 > this.field_13);
         if (var12 || this == field_1 && RenderHelper_7.fn_1(var1, var3, var5, var7)) {
            this.flush();
         }
      }
   }

   void fn_16(double var1, double var3, double var5, double var7) {
      if (this == field_1 && RenderHelper_7.fn_1(var1, var3, var5, var7)) {
         this.flush();
      }
   }

   public void endMeshes() {
      this.field_5.end();
      this.field_6.end();
   }

   public void beginBatch() {
      if (this.field_8++ == 0) {
         this.begin();
      }
   }

   public void endBatch() {
      if (this.field_8 != 0) {
         if (--this.field_8 == 0) {
            if (this == field_1) {
               GlassBatchRenderer.fn_5();
            }

            this.draw();
            if (this == field_1) {
               RenderHelper_7.fn_6();
            }
         }
      }
   }

   public boolean isBatching() {
      return this.field_8 > 0;
   }

   public void draw() {
      this.draw(null, null, null);
   }

   public void flushTextured(TextureRecord var1, GlSampler var2) {
      if (!this.field_7) {
         throw new IllegalStateException("Tried to render with a texture with a non-textured Renderer2D");
      }

      this.draw("u_Texture", var1, var2);
   }

   public void draw(String var1, TextureRecord var2, GlSampler var3) {
      if (this.field_6.isBuilding()) {
         this.field_6.end();
      }

      if (this.field_5.isBuilding()) {
         this.field_5.end();
      }

      RenderPassExecutor.fn_1().attachments(MinecraftClient.getInstance().getFramebuffer()).pipeline(OutlinePostRenderer.field_9).mesh(this.field_6).end();
      RenderPassExecutor.fn_1()
         .attachments(MinecraftClient.getInstance().getFramebuffer())
         .pipeline(this.field_7 ? OutlinePostRenderer.field_10 : OutlinePostRenderer.field_8)
         .mesh(this.field_5)
         .sampler(var1, var2, var3)
         .end();
   }

   public void triangle(double var1, double var3, double var5, double var7, double var9, double var11, TextFormatUtil var13) {
      this.fn_16(
         Math.min(var1, Math.min(var5, var9)),
         Math.min(var3, Math.min(var7, var11)),
         Math.max(var1, Math.max(var5, var9)),
         Math.max(var3, Math.max(var7, var11))
      );
      this.field_5.reserveTriangle();
      this.fn_15(var1, var3);
      this.fn_15(var5, var7);
      this.fn_15(var9, var11);
      int var14 = this.field_5.vec2(var1, var3).color(var13).next();
      int var15 = this.field_5.vec2(var5, var7).color(var13).next();
      int var16 = this.field_5.vec2(var9, var11).color(var13).next();
      this.field_5.triangle(var14, var15, var16);
   }

   public void line(double var1, double var3, double var5, double var7, TextFormatUtil var9) {
      this.fn_16(var1, var3, var5, var7);
      this.field_6.reserveLine();
      this.fn_15(var1, var3);
      this.fn_15(var5, var7);
      int var10 = this.field_6.vec2(var1, var3).color(var9).next();
      int var11 = this.field_6.vec2(var5, var7).color(var9).next();
      this.field_6.line(var10, var11);
   }

   public void rectOutline(double var1, double var3, double var5, double var7, TextFormatUtil var9) {
      this.fn_16(var1, var3, var1 + var5, var3 + var7);
      this.field_6.reserve(4, 8);
      this.fn_15(var1, var3);
      this.fn_15(var1 + var5, var3 + var7);
      int var10 = this.field_6.vec2(var1, var3).color(var9).next();
      int var11 = this.field_6.vec2(var1, var3 + var7).color(var9).next();
      int var12 = this.field_6.vec2(var1 + var5, var3 + var7).color(var9).next();
      int var13 = this.field_6.vec2(var1 + var5, var3).color(var9).next();
      this.field_6.line(var10, var11);
      this.field_6.line(var11, var12);
      this.field_6.line(var12, var13);
      this.field_6.line(var13, var10);
   }

   public void gradientRect(
      double var1, double var3, double var5, double var7, TextFormatUtil var9, TextFormatUtil var10, TextFormatUtil var11, TextFormatUtil var12
   ) {
      this.fn_16(var1, var3, var1 + var5, var3 + var7);
      this.field_5.reserveQuad();
      this.fn_15(var1, var3);
      this.fn_15(var1 + var5, var3 + var7);
      int var13 = this.field_5.vec2(var1, var3).color(var9).next();
      int var14 = this.field_5.vec2(var1, var3 + var7).color(var12).next();
      int var15 = this.field_5.vec2(var1 + var5, var3 + var7).color(var11).next();
      int var16 = this.field_5.vec2(var1 + var5, var3).color(var10).next();
      this.field_5.quad(var13, var14, var15, var16);
   }

   public void rect(double var1, double var3, double var5, double var7, TextFormatUtil var9) {
      this.gradientRect(var1, var3, var5, var7, var9, var9, var9, var9);
   }

   public void texturedRect(double var1, double var3, double var5, double var7, TextFormatUtil var9) {
      this.field_5.reserveQuad();
      this.fn_15(var1, var3);
      this.fn_15(var1 + var5, var3 + var7);
      int var10 = this.field_5.vec2(var1, var3).vec2(0.0, 0.0).color(var9).next();
      int var11 = this.field_5.vec2(var1, var3 + var7).vec2(0.0, 1.0).color(var9).next();
      int var12 = this.field_5.vec2(var1 + var5, var3 + var7).vec2(1.0, 1.0).color(var9).next();
      int var13 = this.field_5.vec2(var1 + var5, var3).vec2(1.0, 0.0).color(var9).next();
      this.field_5.quad(var10, var11, var12, var13);
   }

   public void texturedRect(double var1, double var3, double var5, double var7, RenderHelper_6 var9, TextFormatUtil var10) {
      this.field_5.reserveQuad();
      this.fn_15(var1, var3);
      this.fn_15(var1 + var5, var3 + var7);
      int var11 = this.field_5.vec2(var1, var3).vec2(var9.field_1, var9.field_2).color(var10).next();
      int var12 = this.field_5.vec2(var1, var3 + var7).vec2(var9.field_1, var9.field_4).color(var10).next();
      int var13 = this.field_5.vec2(var1 + var5, var3 + var7).vec2(var9.field_3, var9.field_4).color(var10).next();
      int var14 = this.field_5.vec2(var1 + var5, var3).vec2(var9.field_3, var9.field_2).color(var10).next();
      this.field_5.quad(var11, var12, var13, var14);
   }

   public void rotatedTexturedRect(
      double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15, double var17, TextFormatUtil var19
   ) {
      this.field_5.reserveQuad();
      double var20 = Math.toRadians(var9);
      double var22 = Math.cos(var20);
      double var24 = Math.sin(var20);
      double var26 = var1 + var5 / 2.0;
      double var28 = var3 + var7 / 2.0;
      double var30 = (var1 - var26) * var22 - (var3 - var28) * var24 + var26;
      double var32 = (var3 - var28) * var22 + (var1 - var26) * var24 + var28;
      this.fn_15(var30, var32);
      int var34 = this.field_5.vec2(var30, var32).vec2(var11, var13).color(var19).next();
      double var35 = (var1 - var26) * var22 - (var3 + var7 - var28) * var24 + var26;
      double var37 = (var3 + var7 - var28) * var22 + (var1 - var26) * var24 + var28;
      this.fn_15(var35, var37);
      int var39 = this.field_5.vec2(var35, var37).vec2(var11, var17).color(var19).next();
      double var40 = (var1 + var5 - var26) * var22 - (var3 + var7 - var28) * var24 + var26;
      double var42 = (var3 + var7 - var28) * var22 + (var1 + var5 - var26) * var24 + var28;
      this.fn_15(var40, var42);
      int var44 = this.field_5.vec2(var40, var42).vec2(var15, var17).color(var19).next();
      double var45 = (var1 + var5 - var26) * var22 - (var3 - var28) * var24 + var26;
      double var47 = (var3 - var28) * var22 + (var1 + var5 - var26) * var24 + var28;
      this.fn_15(var45, var47);
      int var49 = this.field_5.vec2(var45, var47).vec2(var15, var13).color(var19).next();
      this.field_5.quad(var34, var39, var44, var49);
   }

   public void rotatedTexturedRect(double var1, double var3, double var5, double var7, double var9, RenderHelper_6 var11, TextFormatUtil var12) {
      this.rotatedTexturedRect(var1, var3, var5, var7, var9, var11.field_1, var11.field_2, var11.field_3, var11.field_4, var12);
   }
}
