package dev.monayclient.render;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.monayclient.render.gl.BufferOffsetLengthRecord;
import dev.monayclient.render.gl.GlBuffer;
import dev.monayclient.render.gl.GlFramebuffer;
import dev.monayclient.render.gl.GlRenderPass;
import dev.monayclient.render.gl.GlSampler;
import dev.monayclient.render.gl.GlShaderProgram;
import dev.monayclient.render.gl.TextureRecord;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL33;
import org.lwjgl.system.MemoryStack;

public final class RenderPassExecutor {
   public static boolean field_1;
   public static Matrix4f field_2 = new Matrix4f();
   private static boolean field_3;
   private static final Map<PipelineSpec, GlShaderProgram> field_4 = new HashMap<>();
   private final Map<String, BufferOffsetLengthRecord> field_5 = new LinkedHashMap<>();
   private final Map<String, ViewSamplerRecord> field_6 = new LinkedHashMap<>();
   private PipelineSpec field_7;
   private MeshBuilder field_8;
   private GlBuffer field_9;
   private GlBuffer field_10;
   private Framebuffer field_11;
   private int field_12;
   private int field_13;
   private int field_14;
   private Matrix4f field_15;
   private Integer field_16;

   public RenderPassExecutor attachments(TextureRecord var1, int var2, int var3) {
      this.field_12 = var1.id();
      this.field_13 = var2;
      this.field_14 = var3;
      return this;
   }

   private RenderPassExecutor() {
   }

   public static RenderPassExecutor fn_1() {
      RenderSystem.assertOnRenderThread();
      if (field_3) {
         throw new IllegalStateException("Nested mesh render");
      }

      field_3 = true;
      return new RenderPassExecutor();
   }

   public RenderPassExecutor pipeline(PipelineSpec var1) {
      this.field_7 = var1;
      return this;
   }

   public RenderPassExecutor attachments(Framebuffer var1) {
      this.field_11 = var1;
      return this;
   }

   public RenderPassExecutor clearColor(int var1) {
      this.field_16 = var1;
      return this;
   }

   public RenderPassExecutor buffers(GlBuffer var1, GlBuffer var2) {
      this.field_9 = var1;
      this.field_10 = var2;
      return this;
   }

   public RenderPassExecutor fullscreen() {
      FullscreenQuad.fn_1();
      return this.buffers(FullscreenQuad.field_1, FullscreenQuad.field_2);
   }

   public RenderPassExecutor mesh(MeshBuilder var1) {
      this.field_8 = var1;
      return this;
   }

   public RenderPassExecutor mesh(MeshBuilder var1, Matrix4f var2) {
      return this.mesh(var1).transform(var2);
   }

   public RenderPassExecutor mesh(MeshBuilder var1, MatrixStack var2) {
      return this.mesh(var1).transform(var2);
   }

   public RenderPassExecutor transform(Matrix4f var1) {
      this.field_15 = new Matrix4f(var1);
      return this;
   }

   public RenderPassExecutor transform(MatrixStack var1) {
      return this.transform(var1.peek().getPositionMatrix());
   }

   public RenderPassExecutor uniform(String var1, BufferOffsetLengthRecord var2) {
      this.field_5.put(var1, var2);
      return this;
   }

   public RenderPassExecutor sampler(String var1, TextureRecord var2, GlSampler var3) {
      this.field_6.put(var1, new ViewSamplerRecord(var2, var3));
      return this;
   }

   public static void fn_2() {
      RenderSystem.assertOnRenderThread();
      field_4.values().forEach(GlShaderProgram::close);
      field_4.clear();
   }

   public void end() {
      GlBuffer var1 = null;
      GlBuffer var2 = null;
      int var3 = 0;
      int var4 = GL11.glGetInteger(34229);
      int var5 = GL11.glGetInteger(34964);
      GlFramebuffer var6 = new GlFramebuffer();
      int var7 = GL11.glGetInteger(34016);
      boolean var8 = GL11.glIsEnabled(2848);
      LinkedHashMap<Integer, int[]> var9 = new LinkedHashMap<>();

      try {
         Objects.requireNonNull(this.field_7, "Pipeline");
         if (this.field_8 != null) {
            if (this.field_8.isBuilding()) {
               this.field_8.end();
            }

            if (this.field_8.getIndicesCount() == 0) {
               return;
            }

            if (this.field_8.layout() != this.field_7.layout()) {
               throw new IllegalArgumentException("Layout mismatch");
            }

            var1 = this.field_8.getVertexBuffer();
            var2 = this.field_8.getIndexBuffer();
         } else {
            var1 = Objects.requireNonNull(this.field_9);
            var2 = Objects.requireNonNull(this.field_10);
         }

         int var10 = this.field_8 != null ? this.field_8.getIndicesCount() : Math.toIntExact(var2.size() / 4L);
         if (var10 != 0) {
            if (this.field_12 != 0) {
               var6.attach(this.field_12, 0, this.field_13, this.field_14);
            } else if (this.field_11 != null) {
               var6.bind(this.field_11, false);
            }

            if (this.field_16 != null) {
               MemoryStack var11 = MemoryStack.stackPush();

               try {
                  int var12 = this.field_16;
                  GL30.glClearBufferfv(
                     6144,
                     0,
                     var11.floats((var12 >>> 16 & 0xFF) / 255.0F, (var12 >>> 8 & 0xFF) / 255.0F, (var12 & 0xFF) / 255.0F, (var12 >>> 24 & 0xFF) / 255.0F)
                  );
               } catch (Throwable var30) {
                  if (var11 != null) {
                     try {
                        var11.close();
                     } catch (Throwable var28) {
                        var30.addSuppressed(var28);
                     }
                  }

                  throw var30;
               }

               if (var11 != null) {
                  var11.close();
               }
            }

            GlShaderProgram var33 = field_4.get(this.field_7);
            if (var33 == null) {
               try {
                  var33 = this.field_7.loadShader();
               } catch (IOException var29) {
                  throw new IllegalStateException(var29);
               }

               field_4.put(this.field_7, var33);
            }

            Matrix4f var34 = new Matrix4f(RenderSystem.getModelViewMatrix());
            if (this.field_15 != null) {
               var34.mul(this.field_15);
            }

            if (field_1) {
               var34.translate(0.0F, -((float)MinecraftClient.getInstance().gameRenderer.getCamera().getCameraPos().y), 0.0F);
            }

            if (this.field_7.uniforms().containsKey("MeshData")) {
               this.field_5.putIfAbsent("MeshData", MeshUniformBuffer.fn_2(field_2, var34));
            }

            var3 = GL30.glGenVertexArrays();
            GL30.glBindVertexArray(var3);
            GL15.glBindBuffer(34962, var1.id());
            GL15.glBindBuffer(34963, var2.id());

            for (IndexComponentsTypeRecord var14 : this.field_7.layout().attributes) {
               GL20.glEnableVertexAttribArray(var14.index());
               GL20.glVertexAttribPointer(var14.index(), var14.components(), var14.type(), var14.normalized(), this.field_7.layout().stride, var14.offset());
            }

            if (this.field_7.lineSmooth()) {
               GL11.glEnable(2848);
            } else {
               GL11.glDisable(2848);
            }

            try (GlRenderPass var35 = new GlRenderPass()) {
               var35.setPipeline(this.field_7.pipeline());
               int var36 = 0;

               for (Entry var16 : this.field_5.entrySet()) {
                  var35.bindUniform((String)var16.getKey(), var36++, (BufferOffsetLengthRecord)var16.getValue());
               }

               LinkedHashMap var37 = new LinkedHashMap();
               int var38 = 0;

               for (String var18 : this.field_7.samplers()) {
                  ViewSamplerRecord var19 = Objects.requireNonNull(this.field_6.get(var18), var18);
                  GL13.glActiveTexture(33984 + var38);
                  var9.put(var38, new int[]{GL11.glGetInteger(32873), GL30.glGetIntegeri(35097, var38)});
                  GL11.glBindTexture(3553, var19.view().id());
                  if (var19.sampler() != null) {
                     var19.sampler().bind(var38);
                  } else {
                     GL33.glBindSampler(var38, 0);
                  }

                  var37.put(var18, var38++);
               }

               var35.drawCustom(var33, var37, () -> GL11.glDrawElements(this.field_7.drawMode().glMode, var10, 5125, 0L));
            }
         }
      } finally {
         var9.forEach((var0, var1x) -> {
            GL13.glActiveTexture(33984 + var0);
            GL11.glBindTexture(3553, var1x[0]);
            GL33.glBindSampler(var0, var1x[1]);
         });
         GL13.glActiveTexture(var7);
         if (var8) {
            GL11.glEnable(2848);
         } else {
            GL11.glDisable(2848);
         }

         GL30.glBindVertexArray(var4);
         GL15.glBindBuffer(34962, var5);
         if (var3 != 0) {
            GL30.glDeleteVertexArrays(var3);
         }

         var6.close();
         if (this.field_8 != null) {
            if (var1 != null) {
               var1.close();
            }

            if (var2 != null) {
               var2.close();
            }
         }

         field_3 = false;
      }
   }
}
