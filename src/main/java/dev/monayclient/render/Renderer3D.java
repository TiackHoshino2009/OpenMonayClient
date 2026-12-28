package dev.monayclient.render;

import dev.monayclient.format.TextFormatUtil;
import dev.monayclient.gui.GuiHelper_6;
import dev.monayclient.util.UtilHelper_2;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.joml.FrustumIntersection;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL11;

public class Renderer3D {
   public static final Matrix4f field_1 = new Matrix4f();
   private static final Matrix4f field_2 = new Matrix4f();
   private static final Matrix4f field_3 = new Matrix4f();
   private static float field_4 = -1.0F;
   private static float field_5 = -1.0F;
   private static float field_6 = -1.0F;
   private static float field_7 = -1.0F;
   private static final FrustumIntersection field_8 = new FrustumIntersection();
   private static final Matrix4f field_9 = new Matrix4f();
   private static boolean field_10;
   private static final Matrix4f field_11 = new Matrix4f();
   private static final Matrix4f field_12 = new Matrix4f();
   private static final Vector4f field_13 = new Vector4f();
   public static Vec3d field_14;
   public static boolean field_15 = true;
   public final MeshBuilder field_16;
   public final MeshBuilder field_17;
   private final PipelineSpec field_18;
   private final PipelineSpec field_19;
   private static final String field_20 = "monay-projection-matrix";

   public Renderer3D(PipelineSpec var1, PipelineSpec var2) {
      this.field_16 = new MeshBuilder(var1);
      this.field_17 = new MeshBuilder(var2);
      this.field_18 = var1;
      this.field_19 = var2;
   }

   public static void fn_1() {
      float var0 = (float)(MinecraftClient.getInstance().getWindow().getFramebufferWidth() / GuiHelper_6.fn_8());
      float var1 = (float)(MinecraftClient.getInstance().getWindow().getFramebufferHeight() / GuiHelper_6.fn_8());
      if (RenderHelper_9.field_1 != null) {
         RenderHelper_9.field_1.flush();
      }

      if (var0 != field_4 || var1 != field_5) {
         field_2.set(new Matrix4f().setOrtho(0.0F, var0, var1, 0.0F, -10.0F, 100.0F));
         field_4 = var0;
         field_5 = var1;
      }

      field_1.set(field_2);
      RenderPassExecutor.field_2.set(field_1);
      RenderPassExecutor.field_1 = false;
      field_15 = false;
   }

   public static void fn_2() {
      float var0 = MinecraftClient.getInstance().getWindow().getFramebufferWidth() / MinecraftClient.getInstance().getWindow().getScaleFactor();
      float var1 = MinecraftClient.getInstance().getWindow().getFramebufferHeight() / MinecraftClient.getInstance().getWindow().getScaleFactor();
      if (RenderHelper_9.field_1 != null) {
         RenderHelper_9.field_1.flush();
      }

      if (var0 != field_6 || var1 != field_7) {
         field_3.set(new Matrix4f().setOrtho(0.0F, var0, var1, 0.0F, -10.0F, 100.0F));
         field_6 = var0;
         field_7 = var1;
      }

      field_1.set(field_3);
      RenderPassExecutor.field_2.set(field_1);
      RenderPassExecutor.field_1 = false;
      field_15 = true;
   }

   public static Vector3f fn_3(double var0, double var2, double var4) {
      Vector3f var6 = new Vector3f();
      return fn_4(var0, var2, var4, var6) ? var6 : null;
   }

   public static boolean fn_4(double var0, double var2, double var4, Vector3f var6) {
      Vec3d var7 = MinecraftClient.getInstance().gameRenderer.getCamera().getCameraPos();
      field_13.set((float)(var0 - var7.x), (float)(var2 - var7.y), (float)(var4 - var7.z), 1.0F);
      field_13.mul(field_9);
      if (field_13.w <= 0.0F) {
         return false;
      }

      float var8 = 1.0F / field_13.w;
      float var9 = field_13.x * var8;
      float var10 = field_13.y * var8;
      float var11 = MinecraftClient.getInstance().getWindow().getScaleFactor();
      float var12 = (var9 * 0.5F + 0.5F) * MinecraftClient.getInstance().getWindow().getFramebufferWidth() / var11;
      float var13 = (1.0F - (var10 * 0.5F + 0.5F)) * MinecraftClient.getInstance().getWindow().getFramebufferHeight() / var11;
      var6.set(var12, var13, field_13.z * var8);
      return true;
   }

   public static void fn_5(Matrix4f var0, Matrix4f var1) {
      field_8.set(var0.mul(var1, field_9));
      field_10 = true;
   }

   public static void fn_6(Matrix4f var0, Matrix4f var1) {
      field_1.set(var0);
      RenderPassExecutor.field_2.set(var0);
      RenderPassExecutor.field_1 = true;
      field_12.set(var0);
      field_11.set(var1);
      field_8.set(var0.mul(var1, field_9));
      field_10 = true;
      field_15 = true;
      Matrix4f var2 = new Matrix4f(var0).invert();
      Matrix4f var3 = new Matrix4f(var1).invert();
      Vector4f var4 = new Vector4f(0.0F, 0.0F, 0.0F, 1.0F).mul(var2).mul(var3);
      float var5 = var4.w;
      var4.div(var5);
      Vec3d var6 = MinecraftClient.getInstance().gameRenderer.getCamera().getCameraPos();
      field_14 = new Vec3d(var6.x + var4.x, var6.y + var4.y, var6.z + var4.z);
   }

   public void begin() {
      this.field_16.begin();
      this.field_17.begin();
   }

   public void render(MatrixStack var1) {
      RenderPassExecutor.fn_1().attachments(MinecraftClient.getInstance().getFramebuffer()).pipeline(this.field_18).mesh(this.field_16, var1).end();
      RenderPassExecutor.fn_1().attachments(MinecraftClient.getInstance().getFramebuffer()).pipeline(this.field_19).mesh(this.field_17, var1).end();
   }

   public void render(MatrixStack var1, float var2) {
      RenderPassExecutor.fn_1().attachments(MinecraftClient.getInstance().getFramebuffer()).pipeline(this.field_19).mesh(this.field_17, var1).end();
      GL11.glLineWidth(var2);

      try {
         RenderPassExecutor.fn_1().attachments(MinecraftClient.getInstance().getFramebuffer()).pipeline(this.field_18).mesh(this.field_16, var1).end();
      } finally {
         GL11.glLineWidth(1.0F);
      }
   }

   public void gradientLine(double var1, double var3, double var5, double var7, double var9, double var11, TextFormatUtil var13, TextFormatUtil var14) {
      this.field_16.reserveLine();
      int var15 = this.field_16.vec3(var1, var3, var5).color(var13).next();
      int var16 = this.field_16.vec3(var7, var9, var11).color(var14).next();
      this.field_16.line(var15, var16);
   }

   public void line(double var1, double var3, double var5, double var7, double var9, double var11, TextFormatUtil var13) {
      this.gradientLine(var1, var3, var5, var7, var9, var11, var13, var13);
   }

   public void boxOutline(double var1, double var3, double var5, double var7, double var9, double var11, TextFormatUtil var13, int var14) {
      if (var13.field_18 > 0 && fn_9(var1, var3, var5, var7, var9, var11)) {
         this.fn_7(var1, var3, var5, var7, var9, var11, var13, var14);
      }
   }

   private void fn_7(double var1, double var3, double var5, double var7, double var9, double var11, TextFormatUtil var13, int var14) {
      this.field_16.reserve(8, 24);
      int var15 = this.field_16.vec3(var1, var3, var5).color(var13).next();
      int var16 = this.field_16.vec3(var1, var3, var11).color(var13).next();
      int var17 = this.field_16.vec3(var7, var3, var5).color(var13).next();
      int var18 = this.field_16.vec3(var7, var3, var11).color(var13).next();
      int var19 = this.field_16.vec3(var1, var9, var5).color(var13).next();
      int var20 = this.field_16.vec3(var1, var9, var11).color(var13).next();
      int var21 = this.field_16.vec3(var7, var9, var5).color(var13).next();
      int var22 = this.field_16.vec3(var7, var9, var11).color(var13).next();
      if (var14 == 0) {
         this.field_16.line(var15, var19);
         this.field_16.line(var16, var20);
         this.field_16.line(var17, var21);
         this.field_16.line(var18, var22);
         this.field_16.line(var15, var16);
         this.field_16.line(var17, var18);
         this.field_16.line(var15, var17);
         this.field_16.line(var16, var18);
         this.field_16.line(var19, var20);
         this.field_16.line(var21, var22);
         this.field_16.line(var19, var21);
         this.field_16.line(var20, var22);
      } else {
         if (UtilHelper_2.fn_3(var14, 32) && UtilHelper_2.fn_3(var14, 8)) {
            this.field_16.line(var15, var19);
         }

         if (UtilHelper_2.fn_3(var14, 32) && UtilHelper_2.fn_3(var14, 16)) {
            this.field_16.line(var16, var20);
         }

         if (UtilHelper_2.fn_3(var14, 64) && UtilHelper_2.fn_3(var14, 8)) {
            this.field_16.line(var17, var21);
         }

         if (UtilHelper_2.fn_3(var14, 64) && UtilHelper_2.fn_3(var14, 16)) {
            this.field_16.line(var18, var22);
         }

         if (UtilHelper_2.fn_3(var14, 32) && UtilHelper_2.fn_3(var14, 4)) {
            this.field_16.line(var15, var16);
         }

         if (UtilHelper_2.fn_3(var14, 64) && UtilHelper_2.fn_3(var14, 4)) {
            this.field_16.line(var17, var18);
         }

         if (UtilHelper_2.fn_3(var14, 8) && UtilHelper_2.fn_3(var14, 4)) {
            this.field_16.line(var15, var17);
         }

         if (UtilHelper_2.fn_3(var14, 16) && UtilHelper_2.fn_3(var14, 4)) {
            this.field_16.line(var16, var18);
         }

         if (UtilHelper_2.fn_3(var14, 32) && UtilHelper_2.fn_3(var14, 2)) {
            this.field_16.line(var19, var20);
         }

         if (UtilHelper_2.fn_3(var14, 64) && UtilHelper_2.fn_3(var14, 2)) {
            this.field_16.line(var21, var22);
         }

         if (UtilHelper_2.fn_3(var14, 8) && UtilHelper_2.fn_3(var14, 2)) {
            this.field_16.line(var19, var21);
         }

         if (UtilHelper_2.fn_3(var14, 16) && UtilHelper_2.fn_3(var14, 2)) {
            this.field_16.line(var20, var22);
         }
      }
   }

   public void blockOutline(int var1, int var2, int var3, TextFormatUtil var4, int var5) {
      this.boxOutline(var1, var2, var3, var1 + 1, var2 + 1, var3 + 1, var4, var5);
   }

   public void gradientQuad(
      double var1,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      double var17,
      double var19,
      double var21,
      double var23,
      TextFormatUtil var25,
      TextFormatUtil var26,
      TextFormatUtil var27,
      TextFormatUtil var28
   ) {
      this.field_17.reserveQuad();
      int var29 = this.field_17.vec3(var1, var3, var5).color(var28).next();
      int var30 = this.field_17.vec3(var7, var9, var11).color(var25).next();
      int var31 = this.field_17.vec3(var13, var15, var17).color(var26).next();
      int var32 = this.field_17.vec3(var19, var21, var23).color(var27).next();
      this.field_17.quad(var29, var30, var31, var32);
   }

   public void quad(
      double var1,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      double var17,
      double var19,
      double var21,
      double var23,
      TextFormatUtil var25
   ) {
      this.gradientQuad(var1, var3, var5, var7, var9, var11, var13, var15, var17, var19, var21, var23, var25, var25, var25, var25);
   }

   public void verticalQuad(double var1, double var3, double var5, double var7, double var9, double var11, TextFormatUtil var13) {
      this.quad(var1, var3, var5, var1, var9, var5, var7, var9, var11, var7, var3, var11, var13);
   }

   public void horizontalQuad(double var1, double var3, double var5, double var7, double var9, TextFormatUtil var11) {
      this.quad(var1, var3, var5, var1, var3, var9, var7, var3, var9, var7, var3, var5, var11);
   }

   public void verticalGradientQuad(double var1, double var3, double var5, double var7, double var9, double var11, TextFormatUtil var13, TextFormatUtil var14) {
      this.gradientQuad(var1, var3, var5, var1, var9, var5, var7, var9, var11, var7, var3, var11, var13, var13, var14, var14);
   }

   public void quad(
      double var1,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      double var17,
      double var19,
      double var21,
      double var23,
      TextFormatUtil var25,
      TextFormatUtil var26,
      ShapeMode var27
   ) {
      if (var27.hasLines()) {
         this.field_16.reserve(4, 8);
         int var28 = this.field_16.vec3(var1, var3, var5).color(var26).next();
         int var29 = this.field_16.vec3(var7, var9, var11).color(var26).next();
         int var30 = this.field_16.vec3(var13, var15, var17).color(var26).next();
         int var31 = this.field_16.vec3(var19, var21, var23).color(var26).next();
         this.field_16.line(var28, var29);
         this.field_16.line(var29, var30);
         this.field_16.line(var30, var31);
         this.field_16.line(var31, var28);
      }

      if (var27.hasSides()) {
         this.quad(var1, var3, var5, var7, var9, var11, var13, var15, var17, var19, var21, var23, var25);
      }
   }

   public void verticalQuad(
      double var1, double var3, double var5, double var7, double var9, double var11, TextFormatUtil var13, TextFormatUtil var14, ShapeMode var15
   ) {
      this.quad(var1, var3, var5, var1, var9, var5, var7, var9, var11, var7, var3, var11, var13, var14, var15);
   }

   public void horizontalQuad(double var1, double var3, double var5, double var7, double var9, TextFormatUtil var11, TextFormatUtil var12, ShapeMode var13) {
      this.quad(var1, var3, var5, var1, var3, var9, var7, var3, var9, var7, var3, var5, var11, var12, var13);
   }

   public void filledBox(double var1, double var3, double var5, double var7, double var9, double var11, TextFormatUtil var13, int var14) {
      if (var13.field_18 > 0 && fn_9(var1, var3, var5, var7, var9, var11)) {
         this.fn_8(var1, var3, var5, var7, var9, var11, var13, var14);
      }
   }

   private void fn_8(double var1, double var3, double var5, double var7, double var9, double var11, TextFormatUtil var13, int var14) {
      this.field_17.reserve(8, 36);
      int var15 = this.field_17.vec3(var1, var3, var5).color(var13).next();
      int var16 = this.field_17.vec3(var1, var3, var11).color(var13).next();
      int var17 = this.field_17.vec3(var7, var3, var5).color(var13).next();
      int var18 = this.field_17.vec3(var7, var3, var11).color(var13).next();
      int var19 = this.field_17.vec3(var1, var9, var5).color(var13).next();
      int var20 = this.field_17.vec3(var1, var9, var11).color(var13).next();
      int var21 = this.field_17.vec3(var7, var9, var5).color(var13).next();
      int var22 = this.field_17.vec3(var7, var9, var11).color(var13).next();
      if (var14 == 0) {
         this.field_17.quad(var15, var16, var20, var19);
         this.field_17.quad(var17, var21, var22, var18);
         this.field_17.quad(var15, var19, var21, var17);
         this.field_17.quad(var16, var18, var22, var20);
         this.field_17.quad(var15, var17, var18, var16);
         this.field_17.quad(var19, var20, var22, var21);
      } else {
         if (UtilHelper_2.fn_3(var14, 32)) {
            this.field_17.quad(var15, var16, var20, var19);
         }

         if (UtilHelper_2.fn_3(var14, 64)) {
            this.field_17.quad(var17, var21, var22, var18);
         }

         if (UtilHelper_2.fn_3(var14, 8)) {
            this.field_17.quad(var15, var19, var21, var17);
         }

         if (UtilHelper_2.fn_3(var14, 16)) {
            this.field_17.quad(var16, var18, var22, var20);
         }

         if (UtilHelper_2.fn_3(var14, 4)) {
            this.field_17.quad(var15, var17, var18, var16);
         }

         if (UtilHelper_2.fn_3(var14, 2)) {
            this.field_17.quad(var19, var20, var22, var21);
         }
      }
   }

   public void filledBlock(int var1, int var2, int var3, TextFormatUtil var4, int var5) {
      this.filledBox(var1, var2, var3, var1 + 1, var2 + 1, var3 + 1, var4, var5);
   }

   public void box(
      double var1, double var3, double var5, double var7, double var9, double var11, TextFormatUtil var13, TextFormatUtil var14, ShapeMode var15, int var16
   ) {
      if (fn_9(var1, var3, var5, var7, var9, var11)) {
         if (var15.hasLines() && var14.field_18 > 0) {
            this.fn_7(var1, var3, var5, var7, var9, var11, var14, var16);
         }

         if (var15.hasSides() && var13.field_18 > 0) {
            this.fn_8(var1, var3, var5, var7, var9, var11, var13, var16);
         }
      }
   }

   public void block(BlockPos var1, TextFormatUtil var2, TextFormatUtil var3, ShapeMode var4) {
      this.box(var1.getX(), var1.getY(), var1.getZ(), var1.getX() + 1, var1.getY() + 1, var1.getZ() + 1, var2, var3, var4, 0);
   }

   public void box(Box var1, TextFormatUtil var2, TextFormatUtil var3, ShapeMode var4, int var5) {
      this.box(var1.minX, var1.minY, var1.minZ, var1.maxX, var1.maxY, var1.maxZ, var2, var3, var4, var5);
   }

   public static boolean fn_9(double var0, double var2, double var4, double var6, double var8, double var10) {
      if (field_10 && field_15 && MinecraftClient.getInstance().world != null && Double.isFinite(var0 + var2 + var4 + var6 + var8 + var10)) {
         Vec3d var12 = MinecraftClient.getInstance().gameRenderer.getCamera().getCameraPos();
         return field_8.testAab(
            (float)(Math.min(var0, var6) - var12.x),
            (float)(Math.min(var2, var8) - var12.y),
            (float)(Math.min(var4, var10) - var12.z),
            (float)(Math.max(var0, var6) - var12.x),
            (float)(Math.max(var2, var8) - var12.y),
            (float)(Math.max(var4, var10) - var12.z)
         );
      } else {
         return true;
      }
   }
}
