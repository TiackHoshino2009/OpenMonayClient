package dev.monayclient.render.gl;

public final class Std140ReaderWriter {
   private int field_1;

   static int fn_1(int var0, int var1) {
      if (var0 >= 0 && var1 > 0) {
         return Math.toIntExact(((long)var0 + var1 - 1L) / var1 * var1);
      } else {
         throw new IllegalArgumentException();
      }
   }

   private Std140ReaderWriter fn_2(int var1, int var2) {
      this.field_1 = Math.addExact(fn_1(this.field_1, var1), var2);
      return this;
   }

   public Std140ReaderWriter putFloat() {
      return this.fn_2(4, 4);
   }

   public Std140ReaderWriter putInt() {
      return this.fn_2(4, 4);
   }

   public Std140ReaderWriter putVec2() {
      return this.fn_2(8, 8);
   }

   public Std140ReaderWriter putVec3() {
      return this.fn_2(16, 12);
   }

   public Std140ReaderWriter putVec4() {
      return this.fn_2(16, 16);
   }

   public Std140ReaderWriter putMat4f() {
      return this.fn_2(16, 64);
   }

   public int get() {
      return fn_1(this.field_1, 16);
   }
}
