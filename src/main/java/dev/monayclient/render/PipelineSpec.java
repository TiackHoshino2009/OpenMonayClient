package dev.monayclient.render;

import dev.monayclient.render.gl.GlPipelineState;
import dev.monayclient.render.gl.GlShaderProgram;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.util.Identifier;

public record PipelineSpec(
   Identifier location,
   VertexFormatType layout,
   DrawPrimitiveMode drawMode,
   Identifier vertex,
   Identifier fragment,
   List<String> samplers,
   Map<String, UNIFORMBUFFEREnum> uniforms,
   boolean lineSmooth,
   GlPipelineState pipeline
) {
   public PipelineSpec(
      Identifier location,
      VertexFormatType layout,
      DrawPrimitiveMode drawMode,
      Identifier vertex,
      Identifier fragment,
      List<String> samplers,
      Map<String, UNIFORMBUFFEREnum> uniforms,
      boolean lineSmooth,
      GlPipelineState pipeline
   ) {
      samplers = List.copyOf(samplers);
      uniforms = Collections.unmodifiableMap(new LinkedHashMap(uniforms));
      this.location = location;
      this.layout = layout;
      this.drawMode = drawMode;
      this.vertex = vertex;
      this.fragment = fragment;
      this.samplers = samplers;
      this.uniforms = uniforms;
      this.lineSmooth = lineSmooth;
      this.pipeline = pipeline;
   }

   public GlShaderProgram loadShader() throws IOException {
      return this.pipeline.loadOriginal(this.vertex.getPath(), this.fragment.getPath(), Map.of());
   }

   public Map<String, UNIFORMBUFFEREnum> uniforms() {
      return this.uniforms;
   }
}
