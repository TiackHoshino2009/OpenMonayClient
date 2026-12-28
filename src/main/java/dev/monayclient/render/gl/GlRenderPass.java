package dev.monayclient.render.gl;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL32;
import org.lwjgl.opengl.GL33;

public final class GlRenderPass implements AutoCloseable {
   private final int field_1 = GL11.glGetInteger(34016);
   private GlPipelineState field_2;
   private boolean field_3;
   private final Map<Integer, Integer> field_4 = new HashMap<>();
   private final Map<Integer, Integer> field_5 = new HashMap<>();
   private final Map<Integer, NameIndexSliceRecord> field_6 = new LinkedHashMap<>();

   private void fn_1() {
      RenderSystem.assertOnRenderThread();
      if (this.field_3) {
         throw new IllegalStateException("Closed pass");
      }
   }

   public void setPipeline(GlPipelineState var1) {
      this.fn_1();
      this.field_2 = Objects.requireNonNull(var1);
   }

   public void bindTexture(int var1, TextureRecord var2, GlSampler var3) {
      this.fn_1();
      GL13.glActiveTexture(33984 + var1);
      this.field_5.putIfAbsent(var1, GL11.glGetInteger(32873));
      this.field_4.putIfAbsent(var1, GL30.glGetIntegeri(35097, var1));
      var2.bind(var1);
      if (var3 != null) {
         var3.bind(var1);
      } else {
         GL33.glBindSampler(var1, 0);
      }
   }

   public void bindUniform(String var1, int var2, BufferOffsetLengthRecord var3) {
      this.fn_1();
      this.field_6.put(var2, new NameIndexSliceRecord(var1, var2, Objects.requireNonNull(var3)));
   }

   public void drawCustom(GlShaderProgram var1, Map<String, Integer> var2, Runnable var3) {
      this.fn_1();
      LinkedHashMap<Integer, long[]> var4 = new LinkedHashMap<>();
      int var5 = GL11.glGetInteger(35368);

      try {
         Objects.requireNonNull(this.field_2).drawCustom(var1, () -> {
            for (NameIndexSliceRecord var5x : this.field_6.values()) {
               int var6 = var5x.index();
               var4.put(var6, new long[]{GL30.glGetIntegeri(35368, var6), GL32.glGetInteger64i(35369, var6), GL32.glGetInteger64i(35370, var6)});
               var1.bindBlock(var5x.name(), var6, var5x.slice());
            }

            var2.forEach(var1::sampler);
         }, var3);
      } finally {
         var4.forEach((var0, var1x) -> {
            if (var1x[0] != 0L && var1x[2] != 0L) {
               GL30.glBindBufferRange(35345, var0, (int)var1x[0], var1x[1], var1x[2]);
            } else {
               GL30.glBindBufferBase(35345, var0, (int)var1x[0]);
            }
         });
         GL15.glBindBuffer(35345, var5);
      }
   }

   @Override
   public void close() {
      if (!this.field_3) {
         this.fn_1();
         this.field_5.forEach((var0, var1) -> {
            GL13.glActiveTexture(33984 + var0);
            GL11.glBindTexture(3553, var1);
         });
         GL13.glActiveTexture(this.field_1);
         this.field_4.forEach(GL33::glBindSampler);
         this.field_3 = true;
      }
   }
}
