package dev.monayclient.render;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.monayclient.render.blur.BlurUniformBuffer;
import dev.monayclient.render.gl.BufferOffsetLengthRecord;
import dev.monayclient.render.gl.GlFramebuffer;
import dev.monayclient.render.gl.GlSampler;
import dev.monayclient.render.gl.TextureRecord;
import java.util.Arrays;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.SimpleFramebuffer;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BackdropBlurRenderer {
   private static final Logger field_1 = LoggerFactory.getLogger("Monay/Blur");
   private static final Framebuffer[] field_2 = new Framebuffer[5];
   private static final TextureRecord[] field_3 = new TextureRecord[5];
   private static int field_4;
   private static int field_5;
   private static int field_6;
   private static int field_7;
   private static int field_8;
   private static int field_9;
   private static long field_10;
   private static long field_11 = -1L;
   private static long field_12;
   private static TextureRecord field_13;
   private static TextureRecord field_14;
   private static Framebuffer field_15;
   private static GlSampler field_16;
   public static boolean field_17 = true;
   public static int field_18 = 3;
   public static float field_19 = 2.5F;

   private BackdropBlurRenderer() {
   }

   public static void fn_1() {
      field_10++;
   }

   public static boolean fn_2() {
      return field_17;
   }

   public static void fn_3(boolean var0) {
      if (fn_2() && var0) {
         field_11 = -1L;
         int var1 = field_18;
         float var2 = field_19;
         fn_13(var1, var2);
      }
   }

   public static TextureRecord fn_4() {
      if (!fn_2()) {
         return null;
      }

      int var0 = field_18;
      float var1 = field_19;
      return fn_13(var0, var1);
   }

   public static TextureRecord fn_5(int var0, float var1) {
      return !fn_2() ? null : fn_13(var0, var1);
   }

   public static GlSampler fn_6() {
      if (field_16 == null) {
         field_16 = new GlSampler(9729, 9729, 33071, 33071);
      }

      return field_16;
   }

   public static TextureRecord fn_7() {
      if (!fn_2()) {
         return null;
      } else {
         return field_11 == field_10 ? field_13 : null;
      }
   }

   public static boolean fn_8() {
      return fn_2() && field_11 == field_10 && field_13 != null;
   }

   public static TextureRecord fn_9() {
      if (field_14 == null) {
         field_15 = new SimpleFramebuffer("Monay", 1, 1, false);

         try (GlFramebuffer var0 = new GlFramebuffer()) {
            var0.bind(field_15, true);
            GL30.glClearBufferfv(6144, 0, new float[]{0.0F, 0.0F, 0.0F, 0.0F});
         }

         field_14 = new TextureRecord(GlFramebuffer.fn_2(field_15));
      }

      return field_14;
   }

   private static void fn_10(int var0, int var1) {
      if (field_2[0] == null || var0 != field_5 || var1 != field_6) {
         field_5 = var0;
         field_6 = var1;
         field_9 = 0;

         for (int var2 = 0; var2 < 5; var2++) {
            field_9++;
            if (Math.max(1, var0 >> var2 + 1) == 1 || Math.max(1, var1 >> var2 + 1) == 1) {
               break;
            }
         }

         if (field_2[0] == null || var0 > field_7 || var1 > field_8 || field_9 > field_4) {
            int var7 = Math.max(var0, field_7);
            int var3 = Math.max(var1, field_8);
            fn_20();
            field_7 = var7;
            field_8 = var3;

            for (int var4 = 0; var4 < 5; var4++) {
               int var5 = Math.max(1, var7 >> var4 + 1);
               int var6 = Math.max(1, var3 >> var4 + 1);
               field_2[var4] = new SimpleFramebuffer("Monay", var5, var6, false);
               field_3[var4] = new TextureRecord(GlFramebuffer.fn_2(field_2[var4]));
               field_4++;
               if (var5 == 1 || var6 == 1) {
                  break;
               }
            }
         }
      }
   }

   private static int fn_11(int var0) {
      return Math.max(1, field_5 >> var0 + 1);
   }

   private static int fn_12(int var0) {
      return Math.max(1, field_6 >> var0 + 1);
   }

   private static TextureRecord fn_13(int var0, float var1) {
      Framebuffer var2 = MinecraftClient.getInstance().getFramebuffer();
      if (var2 != null && var2.textureWidth > 0 && var2.textureHeight > 0) {
         boolean var3 = var2.textureWidth != field_5 || var2.textureHeight != field_6;
         if (!var3) {
            if (field_11 == field_10) {
               return field_13;
            }

            if (System.nanoTime() < field_12) {
               return null;
            }
         }

         try {
            fn_10(var2.textureWidth, var2.textureHeight);
            FullscreenQuad.fn_1();
            BufferOffsetLengthRecord var4 = MeshUniformBuffer.fn_2(Renderer3D.field_1, RenderSystem.getModelViewMatrix());
            BufferOffsetLengthRecord var5 = BlurUniformBuffer.fn_2(
               0.0F,
               0.0F,
               0.0F,
               (float)fn_11(0) / field_2[0].textureWidth,
               (float)fn_12(0) / field_2[0].textureHeight,
               1.0F,
               1.0F,
               1.0F / var2.textureWidth,
               1.0F / var2.textureHeight
            );
            fn_15(OutlinePostRenderer.field_19, new TextureRecord(GlFramebuffer.fn_2(var2)), field_3[0], var4, var5);
            int var6 = Math.max(0, Math.min(Math.max(1, var0), field_9 - 1));
            float var7 = Float.isFinite(var1) ? Math.max(1.0F, Math.min(4.0F, var1)) : 2.5F;

            for (int var8 = 0; var8 < var6; var8++) {
               fn_14(OutlinePostRenderer.field_15, var8, var8 + 1, var4, var7);
            }

            for (int var10 = var6; var10 > 0; var10--) {
               fn_14(OutlinePostRenderer.field_16, var10, var10 - 1, var4, var7);
            }

            field_11 = field_10;
            field_12 = 0L;
            field_13 = field_3[0];
            return field_13;
         } catch (RuntimeException var9) {
            fn_20();
            field_8 = 0;
            field_7 = 0;
            field_5 = var2.textureWidth;
            field_6 = var2.textureHeight;
            field_12 = System.nanoTime() + 5000000000L;
            field_1.warn("Backdrop blur failed; using flat surfaces and retrying in five seconds", var9);
            return null;
         }
      } else {
         return null;
      }
   }

   private static void fn_14(PipelineSpec var0, int var1, int var2, BufferOffsetLengthRecord var3, float var4) {
      int var5 = field_2[var1].textureWidth;
      int var6 = field_2[var1].textureHeight;
      BufferOffsetLengthRecord var7 = BlurUniformBuffer.fn_2(
         0.5F / field_2[var2].textureWidth,
         0.5F / field_2[var2].textureHeight,
         var4,
         (float)fn_11(var2) / field_2[var2].textureWidth,
         (float)fn_12(var2) / field_2[var2].textureHeight,
         (float)fn_11(var1) / var5,
         (float)fn_12(var1) / var6,
         1.0F / var5,
         1.0F / var6
      );
      fn_15(var0, field_3[var1], field_3[var2], var3, var7);
   }

   private static void fn_15(PipelineSpec var0, TextureRecord var1, TextureRecord var2, BufferOffsetLengthRecord var3, BufferOffsetLengthRecord var4) {
      int var5 = Arrays.asList(field_3).indexOf(var2);
      if (var5 < 0) {
         throw new IllegalArgumentException("Unknown blur target");
      }

      boolean var6 = GL11.glIsEnabled(3089);

      try {
         GL11.glDisable(3089);
         RenderPassExecutor.fn_1()
            .attachments(var2, field_2[var5].textureWidth, field_2[var5].textureHeight)
            .pipeline(var0)
            .fullscreen()
            .uniform("MeshData", var3)
            .uniform("BlurData", var4)
            .sampler("u_Texture", var1, fn_6())
            .end();
      } finally {
         if (var6) {
            GL11.glEnable(3089);
         }
      }
   }

   public static float fn_16() {
      return field_2[0] == null ? 1.0F : (float)fn_11(0) / field_2[0].textureWidth;
   }

   public static float fn_17() {
      return field_2[0] == null ? 1.0F : (float)fn_12(0) / field_2[0].textureHeight;
   }

   public static float fn_18() {
      return field_2[0] == null ? 0.0F : 1.0F / field_2[0].textureWidth;
   }

   public static float fn_19() {
      return field_2[0] == null ? 0.0F : 1.0F / field_2[0].textureHeight;
   }

   private static void fn_20() {
      field_13 = null;
      field_11 = -1L;

      for (int var0 = 0; var0 < 5; var0++) {
         if (field_3[var0] != null) {
            field_3[var0].texture().close();
         }

         if (field_2[var0] != null) {
            field_2[var0].delete();
         }

         field_3[var0] = null;
         field_2[var0] = null;
      }

      field_4 = 0;
   }

   public static void fn_21() {
      if (field_16 != null) {
         field_16.close();
         field_16 = null;
      }

      fn_20();
      if (field_14 != null) {
         field_14.texture().close();
      }

      if (field_15 != null) {
         field_15.delete();
      }

      field_14 = null;
      field_15 = null;
      field_8 = 0;
      field_7 = 0;
      field_6 = 0;
      field_5 = 0;
   }

   private static String fn_22() {
      return "Monay backdrop";
   }
}
