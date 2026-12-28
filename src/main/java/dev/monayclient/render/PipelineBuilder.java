package dev.monayclient.render;

import dev.monayclient.render.gl.GlPipelineState;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import net.minecraft.util.Identifier;

public final class PipelineBuilder {
   private Identifier field_1;
   private Identifier field_2;
   private Identifier field_3;
   private VertexFormatType field_4;
   private DrawPrimitiveMode field_5;
   private boolean field_6;
   private boolean field_7;
   private boolean field_8 = true;
   private boolean field_9 = true;
   private boolean field_10 = true;
   private final Set<String> field_11 = new LinkedHashSet<>();
   private final Map<String, UNIFORMBUFFEREnum> field_12 = new LinkedHashMap<>();

   public PipelineBuilder(MapStringUniformsRecord... var1) {
      for (MapStringUniformsRecord var5 : var1) {
         this.field_12.putAll(var5.uniforms());
      }
   }

   public PipelineBuilder lineSmooth() {
      this.field_6 = true;
      return this;
   }

   public PipelineBuilder location(Identifier var1) {
      this.field_1 = Objects.requireNonNull(var1);
      return this;
   }

   public PipelineBuilder vertexFormat(VertexFormatType var1, DrawPrimitiveMode var2) {
      this.field_4 = Objects.requireNonNull(var1);
      this.field_5 = Objects.requireNonNull(var2);
      return this;
   }

   public PipelineBuilder vertexShader(Identifier var1) {
      this.field_2 = Objects.requireNonNull(var1);
      return this;
   }

   public PipelineBuilder fragmentShader(Identifier var1) {
      this.field_3 = Objects.requireNonNull(var1);
      return this;
   }

   public PipelineBuilder sampler(String var1) {
      this.field_11.add(Objects.requireNonNull(var1));
      return this;
   }

   public PipelineBuilder uniform(String var1, UNIFORMBUFFEREnum var2) {
      this.field_12.put(Objects.requireNonNull(var1), Objects.requireNonNull(var2));
      return this;
   }

   public PipelineBuilder depthTest(DepthTestMode var1) {
      this.field_8 = Objects.requireNonNull(var1) != DepthTestMode.NO_DEPTH_TEST;
      return this;
   }

   public PipelineBuilder depthWrite(boolean var1) {
      this.field_9 = var1;
      return this;
   }

   public PipelineBuilder blend(TRANSLUCENTEnum var1) {
      Objects.requireNonNull(var1);
      this.field_7 = true;
      return this;
   }

   public PipelineBuilder cull(boolean var1) {
      this.field_10 = var1;
      return this;
   }

   public MapStringUniformsRecord buildSnippet() {
      return new MapStringUniformsRecord(this.field_12);
   }

   public PipelineSpec build() {
      Objects.requireNonNull(this.field_1, "location");
      Objects.requireNonNull(this.field_4, "layout");
      Objects.requireNonNull(this.field_5, "draw mode");
      Objects.requireNonNull(this.field_2, "vertex shader");
      Objects.requireNonNull(this.field_3, "fragment shader");
      if (this.field_2.getPath().startsWith("shaders/")
         && this.field_2.getPath().endsWith(".vert")
         && this.field_3.getPath().startsWith("shaders/")
         && this.field_3.getPath().endsWith(".frag")) {
         return new PipelineSpec(
            this.field_1,
            this.field_4,
            this.field_5,
            this.field_2,
            this.field_3,
            new ArrayList<>(this.field_11),
            this.field_12,
            this.field_6,
            new GlPipelineState(!this.field_11.isEmpty(), this.field_7, this.field_8, this.field_9, this.field_10)
         );
      } else {
         throw new IllegalArgumentException("Invalid original shader paths");
      }
   }
}
