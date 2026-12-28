package dev.monayclient.render;

import dev.monayclient.format.TextFormatUtil;
import dev.monayclient.render.gl.GlBuffer;
import java.nio.ByteBuffer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.BufferUtils;
import org.lwjgl.system.MemoryUtil;

public class MeshBuilder {
   private final VertexFormatType field_1;
   private final int field_2;
   public double field_3 = 1.0;
   private ByteBuffer field_4 = null;
   private long field_5;
   private long field_6;
   private ByteBuffer field_7 = null;
   private long field_8;
   private int field_9;
   private int field_10;
   private boolean field_11;
   private double field_12;
   private double field_13;

   public MeshBuilder(PipelineSpec var1) {
      this(var1.layout(), var1.drawMode());
   }

   public MeshBuilder(VertexFormatType var1, DrawPrimitiveMode var2) {
      this.field_1 = var1;
      this.field_2 = var1.stride;
   }

   public MeshBuilder(VertexFormatType var1, DrawPrimitiveMode var2, int var3, int var4) {
      this(var1, var2);
      this.fn_1(var3, var4);
   }

   public void begin() {
      if (this.field_11) {
         throw new IllegalStateException("Mesh.begin() called while already building.");
      }

      if (this.field_4 == null) {
         this.fn_1(1024, 2048);
      }

      this.field_6 = this.field_5;
      this.field_9 = 0;
      this.field_10 = 0;
      this.field_11 = true;
      if (RenderPassExecutor.field_1) {
         Vec3d var1 = MinecraftClient.getInstance().gameRenderer.getCamera().getCameraPos();
         this.field_12 = var1.x;
         this.field_13 = var1.z;
      } else {
         this.field_12 = 0.0;
         this.field_13 = 0.0;
      }
   }

   public MeshBuilder vec3(double var1, double var3, double var5) {
      this.fn_2(12);
      long var7 = this.field_6;
      MemoryUtil.memPutFloat(var7, (float)(var1 - this.field_12));
      MemoryUtil.memPutFloat(var7 + 4L, (float)var3);
      MemoryUtil.memPutFloat(var7 + 8L, (float)(var5 - this.field_13));
      this.field_6 += 12L;
      return this;
   }

   public MeshBuilder vec2(double var1, double var3) {
      this.fn_2(8);
      long var5 = this.field_6;
      MemoryUtil.memPutFloat(var5, (float)var1);
      MemoryUtil.memPutFloat(var5 + 4L, (float)var3);
      this.field_6 += 8L;
      return this;
   }

   public MeshBuilder float4(float var1, float var2, float var3, float var4) {
      this.fn_2(16);
      long var5 = this.field_6;
      MemoryUtil.memPutFloat(var5, var1);
      MemoryUtil.memPutFloat(var5 + 4L, var2);
      MemoryUtil.memPutFloat(var5 + 8L, var3);
      MemoryUtil.memPutFloat(var5 + 12L, var4);
      this.field_6 += 16L;
      return this;
   }

   public MeshBuilder float1(float var1) {
      this.fn_2(4);
      MemoryUtil.memPutFloat(this.field_6, var1);
      this.field_6 += 4L;
      return this;
   }

   public MeshBuilder float2(float var1, float var2) {
      this.fn_2(8);
      long var3 = this.field_6;
      MemoryUtil.memPutFloat(var3, var1);
      MemoryUtil.memPutFloat(var3 + 4L, var2);
      this.field_6 += 8L;
      return this;
   }

   public MeshBuilder color(TextFormatUtil var1) {
      return this.color(var1.field_15 << 24 | var1.field_16 << 16 | var1.field_17 << 8 | var1.field_18);
   }

   public MeshBuilder color(int var1) {
      this.fn_2(4);
      long var2 = this.field_6;
      MemoryUtil.memPutByte(var2, (byte)(var1 >>> 24 & 0xFF));
      MemoryUtil.memPutByte(var2 + 1L, (byte)(var1 >>> 16 & 0xFF));
      MemoryUtil.memPutByte(var2 + 2L, (byte)(var1 >>> 8 & 0xFF));
      MemoryUtil.memPutByte(var2 + 3L, (byte)((var1 & 0xFF) * (float)this.field_3));
      this.field_6 += 4L;
      return this;
   }

   public int next() {
      if (this.fn_4() != Math.multiplyExact(this.field_9 + 1, this.field_2)) {
         throw new IllegalStateException("Incomplete vertex");
      } else {
         return this.field_9++;
      }
   }

   public void line(int var1, int var2) {
      if (!this.field_11) {
         throw new IllegalStateException("Not building");
      }

      this.reserve(0, 2);
      long var3 = this.field_8 + this.field_10 * 4L;
      MemoryUtil.memPutInt(var3, var1);
      MemoryUtil.memPutInt(var3 + 4L, var2);
      this.field_10 += 2;
   }

   public void quad(int var1, int var2, int var3, int var4) {
      if (!this.field_11) {
         throw new IllegalStateException("Not building");
      }

      this.reserve(0, 6);
      long var5 = this.field_8 + this.field_10 * 4L;
      MemoryUtil.memPutInt(var5, var1);
      MemoryUtil.memPutInt(var5 + 4L, var2);
      MemoryUtil.memPutInt(var5 + 8L, var3);
      MemoryUtil.memPutInt(var5 + 12L, var3);
      MemoryUtil.memPutInt(var5 + 16L, var4);
      MemoryUtil.memPutInt(var5 + 20L, var1);
      this.field_10 += 6;
   }

   public void triangle(int var1, int var2, int var3) {
      if (!this.field_11) {
         throw new IllegalStateException("Not building");
      }

      this.reserve(0, 3);
      long var4 = this.field_8 + this.field_10 * 4L;
      MemoryUtil.memPutInt(var4, var1);
      MemoryUtil.memPutInt(var4 + 4L, var2);
      MemoryUtil.memPutInt(var4 + 8L, var3);
      this.field_10 += 3;
   }

   public void reserveQuad() {
      this.reserve(4, 6);
   }

   public void reserveTriangle() {
      this.reserve(3, 3);
   }

   public void reserveLine() {
      this.reserve(2, 2);
   }

   public void reserve(int var1, int var2) {
      if (var1 >= 0 && var2 >= 0) {
         int var3 = Math.multiplyExact(Math.addExact(this.field_9, var1), this.field_2);
         int var4 = Math.multiplyExact(Math.addExact(this.field_10, var2), 4);
         if (this.field_4 != null && this.field_7 != null) {
            if (var3 > this.field_4.capacity()) {
               int var5 = this.fn_4();
               int var6 = (int)Math.min(2147483647L, Math.max(this.field_4.capacity() * 2L, var3));
               ByteBuffer var7 = BufferUtils.createByteBuffer(var6);
               MemoryUtil.memCopy(MemoryUtil.memAddress0(this.field_4), MemoryUtil.memAddress0(var7), var5);
               this.field_4 = var7;
               this.field_5 = MemoryUtil.memAddress0(this.field_4);
               this.field_6 = this.field_5 + var5;
            }

            if (var4 > this.field_7.capacity()) {
               int var8 = (int)Math.min(2147483647L, Math.max(this.field_7.capacity() * 2L, var4));
               ByteBuffer var9 = BufferUtils.createByteBuffer(var8);
               MemoryUtil.memCopy(MemoryUtil.memAddress0(this.field_7), MemoryUtil.memAddress0(var9), this.field_10 * 4L);
               this.field_7 = var9;
               this.field_8 = MemoryUtil.memAddress0(this.field_7);
            }
         } else {
            this.fn_1(Math.max(1024, var1), Math.max(2048, var2));
         }
      } else {
         throw new IllegalArgumentException("Negative mesh reservation");
      }
   }

   private void fn_1(int var1, int var2) {
      this.field_4 = BufferUtils.createByteBuffer(Math.multiplyExact(this.field_2, var1));
      this.field_6 = this.field_5 = MemoryUtil.memAddress0(this.field_4);
      this.field_7 = BufferUtils.createByteBuffer(Math.multiplyExact(var2, 4));
      this.field_8 = MemoryUtil.memAddress0(this.field_7);
   }

   public void end() {
      if (!this.field_11) {
         throw new IllegalStateException("Mesh.end() called while not building.");
      }

      this.field_11 = false;
   }

   public boolean isBuilding() {
      return this.field_11;
   }

   public GlBuffer getVertexBuffer() {
      return fn_3(34962, this.field_4, this.fn_4());
   }

   public GlBuffer getIndexBuffer() {
      return fn_3(34963, this.field_7, Math.multiplyExact(this.field_10, 4));
   }

   public int getIndicesCount() {
      return this.field_10;
   }

   public VertexFormatType layout() {
      return this.field_1;
   }

   private void fn_2(int var1) {
      if (!this.field_11) {
         throw new IllegalStateException("Not building");
      }

      if (this.fn_4() + var1 > Math.multiplyExact(this.field_9 + 1, this.field_2)) {
         throw new IllegalStateException("Vertex exceeds stride");
      }

      this.reserve(1, 0);
   }

   private static GlBuffer fn_3(int var0, ByteBuffer var1, int var2) {
      if (var2 <= 0) {
         throw new IllegalStateException("Empty mesh");
      }

      GlBuffer var3 = new GlBuffer(var0, var2);

      try {
         var3.write(0L, var1.duplicate().position(0).limit(var2));
         return var3;
      } catch (RuntimeException | Error var5) {
         var3.close();
         throw var5;
      }
   }

   private int fn_4() {
      return (int)(this.field_6 - this.field_5);
   }
}
