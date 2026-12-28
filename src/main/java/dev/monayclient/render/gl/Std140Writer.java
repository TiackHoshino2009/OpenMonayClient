package dev.monayclient.render.gl;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.joml.Matrix4fc;

public final class Std140Writer {
   private final ByteBuffer field_1;
   private final int field_2;

   private Std140Writer(ByteBuffer var1) {
      this.field_1 = var1.order(ByteOrder.nativeOrder());
      this.field_2 = var1.position();
   }

   public static Std140Writer fn_1(ByteBuffer var0) {
      return new Std140Writer(var0);
   }

   private void fn_2(int var1) {
      int var2 = Math.addExact(this.field_2, Std140ReaderWriter.fn_1(this.field_1.position() - this.field_2, var1));

      while (this.field_1.position() < var2) {
         this.field_1.put((byte)0);
      }
   }

   public Std140Writer putFloat(float var1) {
      this.fn_2(4);
      this.field_1.putFloat(var1);
      return this;
   }

   public Std140Writer putInt(int var1) {
      this.fn_2(4);
      this.field_1.putInt(var1);
      return this;
   }

   public Std140Writer putVec2(float var1, float var2) {
      this.fn_2(8);
      this.field_1.putFloat(var1).putFloat(var2);
      return this;
   }

   public Std140Writer putVec3(float var1, float var2, float var3) {
      this.fn_2(16);
      this.field_1.putFloat(var1).putFloat(var2).putFloat(var3);
      return this;
   }

   public Std140Writer putVec4(float var1, float var2, float var3, float var4) {
      this.fn_2(16);
      this.field_1.putFloat(var1).putFloat(var2).putFloat(var3).putFloat(var4);
      return this;
   }

   public Std140Writer putMat4f(Matrix4fc var1) {
      this.fn_2(16);
      this.field_1.putFloat(var1.m00()).putFloat(var1.m01()).putFloat(var1.m02()).putFloat(var1.m03());
      this.field_1.putFloat(var1.m10()).putFloat(var1.m11()).putFloat(var1.m12()).putFloat(var1.m13());
      this.field_1.putFloat(var1.m20()).putFloat(var1.m21()).putFloat(var1.m22()).putFloat(var1.m23());
      this.field_1.putFloat(var1.m30()).putFloat(var1.m31()).putFloat(var1.m32()).putFloat(var1.m33());
      return this;
   }

   public ByteBuffer finish() {
      this.fn_2(16);
      return this.field_1;
   }
}
