package dev.monayclient.render.gl;

import com.mojang.blaze3d.systems.RenderSystem;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Map.Entry;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL31;

public final class GlShaderProgram implements AutoCloseable {
   private int field_1;

   private static String fn_1(String var0) throws IOException {
      try (InputStream var1 = GlShaderProgram.class.getResourceAsStream("/assets/monayclient/" + var0)) {
         if (var1 == null) {
            throw new FileNotFoundException(var0);
         } else {
            return new String(var1.readAllBytes(), StandardCharsets.UTF_8);
         }
      }
   }

   public static GlShaderProgram fn_2(String var0, String var1, Map<Integer, String> var2) throws IOException {
      if (var0.startsWith("shaders/") && var0.endsWith(".vert") && var1.startsWith("shaders/") && var1.endsWith(".frag")) {
         return new GlShaderProgram(var0, var1, var2);
      } else {
         throw new IllegalArgumentException("Expected original shader paths");
      }
   }

   private static int fn_3(int var0, String var1) {
      int var2 = GL20.glCreateShader(var0);
      GL20.glShaderSource(var2, var1);
      GL20.glCompileShader(var2);
      if (GL20.glGetShaderi(var2, 35713) == 0) {
         String var3 = GL20.glGetShaderInfoLog(var2);
         GL20.glDeleteShader(var2);
         throw new IllegalStateException(var3);
      } else {
         return var2;
      }
   }

   public GlShaderProgram(String var1, String var2, Map<Integer, String> var3) throws IOException {
      RenderSystem.assertOnRenderThread();
      int var4 = 0;
      int var5 = 0;
      int var6 = 0;

      try {
         var4 = fn_3(35633, fn_1(var1));
         var5 = fn_3(35632, fn_1(var2));
         var6 = GL20.glCreateProgram();
         GL20.glAttachShader(var6, var4);
         GL20.glAttachShader(var6, var5);

         for (Entry var8 : var3.entrySet()) {
            GL20.glBindAttribLocation(var6, (Integer)var8.getKey(), (CharSequence)var8.getValue());
         }

         GL20.glLinkProgram(var6);
         if (GL20.glGetProgrami(var6, 35714) == 0) {
            throw new IllegalStateException(GL20.glGetProgramInfoLog(var6));
         }

         this.field_1 = var6;
         var6 = 0;
      } finally {
         if (var6 != 0) {
            GL20.glDeleteProgram(var6);
         }

         if (var4 != 0) {
            GL20.glDeleteShader(var4);
         }

         if (var5 != 0) {
            GL20.glDeleteShader(var5);
         }
      }
   }

   public int id() {
      RenderSystem.assertOnRenderThread();
      if (this.field_1 == 0) {
         throw new IllegalStateException("Closed shader");
      } else {
         return this.field_1;
      }
   }

   public void bindBlock(String var1, int var2, BufferOffsetLengthRecord var3) {
      int var4 = GL31.glGetUniformBlockIndex(this.id(), var1);
      if (var4 == -1) {
         throw new IllegalArgumentException("Unknown uniform block: " + var1);
      }

      int var5 = GL31.glGetActiveUniformBlocki(this.id(), var4, 35392);
      if (var3.length() < var5) {
         throw new IllegalArgumentException("Uniform block too small: " + var1);
      }

      GL31.glUniformBlockBinding(this.id(), var4, var2);
      var3.bindUniform(var2);
   }

   public void sampler(String var1, int var2) {
      int var3 = GL20.glGetUniformLocation(this.id(), var1);
      if (var3 < 0) {
         throw new IllegalArgumentException("Unknown sampler: " + var1);
      }

      GL20.glUniform1i(var3, var2);
   }

   @Override
   public void close() {
      RenderSystem.assertOnRenderThread();
      if (this.field_1 != 0) {
         GL20.glDeleteProgram(this.field_1);
         this.field_1 = 0;
      }
   }
}
