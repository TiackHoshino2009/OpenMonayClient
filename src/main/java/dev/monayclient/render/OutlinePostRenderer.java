package dev.monayclient.render;

import dev.monayclient.render.gl.GlShaderProgram;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.Identifier;

public final class OutlinePostRenderer {
   private static final List<PipelineSpec> field_1 = new ArrayList<>();
   private static final MapStringUniformsRecord field_2 = new PipelineBuilder().uniform("MeshData", UNIFORMBUFFEREnum.UNIFORM_BUFFER).buildSnippet();
   public static final PipelineSpec field_3 = fn_1(
      new PipelineBuilder()
         .location(Identifier.of("monayclient", "pipeline/post/outline"))
         .vertexFormat(VertexFormatType.POS2, DrawPrimitiveMode.TRIANGLES)
         .vertexShader(Identifier.of("monayclient", "shaders/post-process/base.vert"))
         .fragmentShader(Identifier.of("monayclient", "shaders/post-process/outline.frag"))
         .sampler("u_Texture")
         .uniform("PostData", UNIFORMBUFFEREnum.UNIFORM_BUFFER)
         .uniform("OutlineData", UNIFORMBUFFEREnum.UNIFORM_BUFFER)
         .depthTest(DepthTestMode.NO_DEPTH_TEST)
         .depthWrite(false)
         .blend(TRANSLUCENTEnum.TRANSLUCENT)
         .cull(false)
         .build()
   );
   public static final PipelineSpec field_4 = fn_1(
      new PipelineBuilder(field_2)
         .location(Identifier.of("monayclient", "pipeline/world_colored"))
         .vertexFormat(VertexFormatType.POSITION_COLOR, DrawPrimitiveMode.TRIANGLES)
         .vertexShader(Identifier.of("monayclient", "shaders/pos_color.vert"))
         .fragmentShader(Identifier.of("monayclient", "shaders/pos_color.frag"))
         .depthTest(DepthTestMode.NO_DEPTH_TEST)
         .depthWrite(false)
         .blend(TRANSLUCENTEnum.TRANSLUCENT)
         .cull(false)
         .build()
   );
   public static final PipelineSpec field_5 = fn_1(
      new PipelineBuilder(field_2)
         .lineSmooth()
         .location(Identifier.of("monayclient", "pipeline/world_colored_lines"))
         .vertexFormat(VertexFormatType.POSITION_COLOR, DrawPrimitiveMode.DEBUG_LINES)
         .vertexShader(Identifier.of("monayclient", "shaders/pos_color.vert"))
         .fragmentShader(Identifier.of("monayclient", "shaders/pos_color.frag"))
         .depthTest(DepthTestMode.NO_DEPTH_TEST)
         .depthWrite(false)
         .blend(TRANSLUCENTEnum.TRANSLUCENT)
         .cull(false)
         .build()
   );
   public static final PipelineSpec field_6 = fn_1(
      new PipelineBuilder(field_2)
         .location(Identifier.of("monayclient", "pipeline/world_colored_depth"))
         .vertexFormat(VertexFormatType.POSITION_COLOR, DrawPrimitiveMode.TRIANGLES)
         .vertexShader(Identifier.of("monayclient", "shaders/pos_color.vert"))
         .fragmentShader(Identifier.of("monayclient", "shaders/pos_color.frag"))
         .depthTest(DepthTestMode.LEQUAL_DEPTH_TEST)
         .depthWrite(false)
         .blend(TRANSLUCENTEnum.TRANSLUCENT)
         .cull(false)
         .build()
   );
   public static final PipelineSpec field_7 = fn_1(
      new PipelineBuilder(field_2)
         .lineSmooth()
         .location(Identifier.of("monayclient", "pipeline/world_colored_lines_depth"))
         .vertexFormat(VertexFormatType.POSITION_COLOR, DrawPrimitiveMode.DEBUG_LINES)
         .vertexShader(Identifier.of("monayclient", "shaders/pos_color.vert"))
         .fragmentShader(Identifier.of("monayclient", "shaders/pos_color.frag"))
         .depthTest(DepthTestMode.LEQUAL_DEPTH_TEST)
         .depthWrite(false)
         .blend(TRANSLUCENTEnum.TRANSLUCENT)
         .cull(false)
         .build()
   );
   public static final PipelineSpec field_8 = fn_1(
      new PipelineBuilder(field_2)
         .location(Identifier.of("monayclient", "pipeline/ui_colored"))
         .vertexFormat(VertexFormatType.POS2_COLOR, DrawPrimitiveMode.TRIANGLES)
         .vertexShader(Identifier.of("monayclient", "shaders/pos_color.vert"))
         .fragmentShader(Identifier.of("monayclient", "shaders/pos_color.frag"))
         .depthTest(DepthTestMode.NO_DEPTH_TEST)
         .depthWrite(false)
         .blend(TRANSLUCENTEnum.TRANSLUCENT)
         .cull(true)
         .build()
   );
   public static final PipelineSpec field_9 = fn_1(
      new PipelineBuilder(field_2)
         .location(Identifier.of("monayclient", "pipeline/ui_colored_lines"))
         .vertexFormat(VertexFormatType.POS2_COLOR, DrawPrimitiveMode.DEBUG_LINES)
         .vertexShader(Identifier.of("monayclient", "shaders/pos_color.vert"))
         .fragmentShader(Identifier.of("monayclient", "shaders/pos_color.frag"))
         .depthTest(DepthTestMode.NO_DEPTH_TEST)
         .depthWrite(false)
         .blend(TRANSLUCENTEnum.TRANSLUCENT)
         .cull(true)
         .build()
   );
   public static final PipelineSpec field_10 = fn_1(
      new PipelineBuilder(field_2)
         .location(Identifier.of("monayclient", "pipeline/ui_textured"))
         .vertexFormat(VertexFormatType.POS2_TEXTURE_COLOR, DrawPrimitiveMode.TRIANGLES)
         .vertexShader(Identifier.of("monayclient", "shaders/pos_tex_color.vert"))
         .fragmentShader(Identifier.of("monayclient", "shaders/pos_tex_color.frag"))
         .sampler("u_Texture")
         .depthTest(DepthTestMode.NO_DEPTH_TEST)
         .depthWrite(false)
         .blend(TRANSLUCENTEnum.TRANSLUCENT)
         .cull(true)
         .build()
   );
   public static final PipelineSpec field_11 = fn_1(
      new PipelineBuilder(field_2)
         .location(Identifier.of("monayclient", "pipeline/ui_sdf_icon"))
         .vertexFormat(VertexFormatType.POS2_TEXTURE_COLOR, DrawPrimitiveMode.TRIANGLES)
         .vertexShader(Identifier.of("monayclient", "shaders/sdf_icon.vert"))
         .fragmentShader(Identifier.of("monayclient", "shaders/sdf_icon.frag"))
         .sampler("u_Texture")
         .depthTest(DepthTestMode.NO_DEPTH_TEST)
         .depthWrite(false)
         .blend(TRANSLUCENTEnum.TRANSLUCENT)
         .cull(true)
         .build()
   );
   public static final PipelineSpec field_12 = fn_1(
      new PipelineBuilder(field_2)
         .location(Identifier.of("monayclient", "pipeline/world_textured"))
         .vertexFormat(VertexFormatType.POSITION_TEXTURE_COLOR, DrawPrimitiveMode.TRIANGLES)
         .vertexShader(Identifier.of("monayclient", "shaders/pos_tex_color.vert"))
         .fragmentShader(Identifier.of("monayclient", "shaders/pos_tex_color.frag"))
         .sampler("u_Texture")
         .depthTest(DepthTestMode.NO_DEPTH_TEST)
         .depthWrite(false)
         .blend(TRANSLUCENTEnum.TRANSLUCENT)
         .cull(false)
         .build()
   );
   public static final PipelineSpec field_13 = fn_1(
      new PipelineBuilder(field_2)
         .location(Identifier.of("monayclient", "pipeline/ui_text"))
         .vertexFormat(VertexFormatType.POS2_TEXTURE_COLOR, DrawPrimitiveMode.TRIANGLES)
         .vertexShader(Identifier.of("monayclient", "shaders/text.vert"))
         .fragmentShader(Identifier.of("monayclient", "shaders/text.frag"))
         .sampler("u_Texture")
         .depthTest(DepthTestMode.NO_DEPTH_TEST)
         .depthWrite(false)
         .blend(TRANSLUCENTEnum.TRANSLUCENT)
         .cull(true)
         .build()
   );
   public static final PipelineSpec field_14 = fn_1(
      new PipelineBuilder(field_2)
         .location(Identifier.of("monayclient", "pipeline/post/image"))
         .vertexFormat(VertexFormatType.POS2, DrawPrimitiveMode.TRIANGLES)
         .vertexShader(Identifier.of("monayclient", "shaders/post-process/base.vert"))
         .fragmentShader(Identifier.of("monayclient", "shaders/post-process/image.frag"))
         .sampler("u_Texture")
         .sampler("u_TextureI")
         .uniform("PostData", UNIFORMBUFFEREnum.UNIFORM_BUFFER)
         .uniform("ImageData", UNIFORMBUFFEREnum.UNIFORM_BUFFER)
         .depthTest(DepthTestMode.NO_DEPTH_TEST)
         .depthWrite(false)
         .blend(TRANSLUCENTEnum.TRANSLUCENT)
         .cull(false)
         .build()
   );
   public static final PipelineSpec field_15 = fn_1(
      new PipelineBuilder(field_2)
         .location(Identifier.of("monayclient", "pipeline/blur/down"))
         .vertexFormat(VertexFormatType.POS2, DrawPrimitiveMode.TRIANGLES)
         .vertexShader(Identifier.of("monayclient", "shaders/blur.vert"))
         .fragmentShader(Identifier.of("monayclient", "shaders/blur_down.frag"))
         .sampler("u_Texture")
         .uniform("BlurData", UNIFORMBUFFEREnum.UNIFORM_BUFFER)
         .depthTest(DepthTestMode.NO_DEPTH_TEST)
         .depthWrite(false)
         .blend(TRANSLUCENTEnum.TRANSLUCENT)
         .cull(false)
         .build()
   );
   public static final PipelineSpec field_16 = fn_1(
      new PipelineBuilder(field_2)
         .location(Identifier.of("monayclient", "pipeline/blur/up"))
         .vertexFormat(VertexFormatType.POS2, DrawPrimitiveMode.TRIANGLES)
         .vertexShader(Identifier.of("monayclient", "shaders/blur.vert"))
         .fragmentShader(Identifier.of("monayclient", "shaders/blur_up.frag"))
         .sampler("u_Texture")
         .uniform("BlurData", UNIFORMBUFFEREnum.UNIFORM_BUFFER)
         .depthTest(DepthTestMode.NO_DEPTH_TEST)
         .depthWrite(false)
         .blend(TRANSLUCENTEnum.TRANSLUCENT)
         .cull(false)
         .build()
   );
   public static final PipelineSpec field_17 = fn_1(
      new PipelineBuilder(field_2)
         .location(Identifier.of("monayclient", "pipeline/rounded_glass"))
         .vertexFormat(VertexFormatType.POS2, DrawPrimitiveMode.TRIANGLES)
         .vertexShader(Identifier.of("monayclient", "shaders/rounded_glass.vert"))
         .fragmentShader(Identifier.of("monayclient", "shaders/rounded_glass.frag"))
         .sampler("u_BlurTex")
         .uniform("GlassData", UNIFORMBUFFEREnum.UNIFORM_BUFFER)
         .depthTest(DepthTestMode.NO_DEPTH_TEST)
         .depthWrite(false)
         .blend(TRANSLUCENTEnum.TRANSLUCENT)
         .cull(false)
         .build()
   );
   public static final PipelineSpec field_18 = fn_1(
      new PipelineBuilder(field_2)
         .location(Identifier.of("monayclient", "pipeline/blur_sample"))
         .vertexFormat(VertexFormatType.POS2, DrawPrimitiveMode.TRIANGLES)
         .vertexShader(Identifier.of("monayclient", "shaders/blur_sample.vert"))
         .fragmentShader(Identifier.of("monayclient", "shaders/blur_sample.frag"))
         .sampler("u_BlurTex")
         .uniform("BlurSampleData", UNIFORMBUFFEREnum.UNIFORM_BUFFER)
         .depthTest(DepthTestMode.NO_DEPTH_TEST)
         .depthWrite(false)
         .blend(TRANSLUCENTEnum.TRANSLUCENT)
         .cull(false)
         .build()
   );
   public static final PipelineSpec field_19 = fn_1(
      new PipelineBuilder(field_2)
         .location(Identifier.of("monayclient", "pipeline/blur/passthrough"))
         .vertexFormat(VertexFormatType.POS2, DrawPrimitiveMode.TRIANGLES)
         .vertexShader(Identifier.of("monayclient", "shaders/passthrough.vert"))
         .fragmentShader(Identifier.of("monayclient", "shaders/passthrough.frag"))
         .sampler("u_Texture")
         .uniform("BlurData", UNIFORMBUFFEREnum.UNIFORM_BUFFER)
         .depthTest(DepthTestMode.NO_DEPTH_TEST)
         .depthWrite(false)
         .blend(TRANSLUCENTEnum.TRANSLUCENT)
         .cull(false)
         .build()
   );
   public static final PipelineSpec field_20 = fn_1(
      new PipelineBuilder(field_2)
         .location(Identifier.of("monayclient", "pipeline/rounded_solid"))
         .vertexFormat(VertexFormatType.POS2, DrawPrimitiveMode.TRIANGLES)
         .vertexShader(Identifier.of("monayclient", "shaders/rounded_glass.vert"))
         .fragmentShader(Identifier.of("monayclient", "shaders/rounded_solid.frag"))
         .uniform("GlassData", UNIFORMBUFFEREnum.UNIFORM_BUFFER)
         .depthTest(DepthTestMode.NO_DEPTH_TEST)
         .depthWrite(false)
         .blend(TRANSLUCENTEnum.TRANSLUCENT)
         .cull(false)
         .build()
   );
   public static final PipelineSpec field_21 = fn_1(
      new PipelineBuilder(field_2)
         .location(Identifier.of("monayclient", "pipeline/rounded_solid_batch"))
         .vertexFormat(VertexFormatType.ROUNDED_RECT, DrawPrimitiveMode.TRIANGLES)
         .vertexShader(Identifier.of("monayclient", "shaders/rounded_solid_batch.vert"))
         .fragmentShader(Identifier.of("monayclient", "shaders/rounded_solid_batch.frag"))
         .depthTest(DepthTestMode.NO_DEPTH_TEST)
         .depthWrite(false)
         .blend(TRANSLUCENTEnum.TRANSLUCENT)
         .cull(false)
         .build()
   );
   public static final PipelineSpec field_22 = fn_1(
      new PipelineBuilder(field_2)
         .location(Identifier.of("monayclient", "pipeline/rounded_glass_batch"))
         .vertexFormat(VertexFormatType.ROUNDED_RECT, DrawPrimitiveMode.TRIANGLES)
         .vertexShader(Identifier.of("monayclient", "shaders/rounded_solid_batch.vert"))
         .fragmentShader(Identifier.of("monayclient", "shaders/rounded_glass_batch.frag"))
         .sampler("u_BlurTex")
         .uniform("GlassBatchData", UNIFORMBUFFEREnum.UNIFORM_BUFFER)
         .depthTest(DepthTestMode.NO_DEPTH_TEST)
         .depthWrite(false)
         .blend(TRANSLUCENTEnum.TRANSLUCENT)
         .cull(false)
         .build()
   );

   private static PipelineSpec fn_1(PipelineSpec var0) {
      field_1.add(var0);
      return var0;
   }

   public static void fn_2() {
      for (PipelineSpec var1 : field_1) {
         try {
            GlShaderProgram var2 = var1.loadShader();
            if (var2 != null) {
               var2.close();
            }
         } catch (IOException var3) {
            throw new IllegalStateException(var3);
         }
      }
   }
}
