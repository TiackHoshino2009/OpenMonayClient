package dev.monayclient.scan;

import java.util.function.ToIntFunction;
import net.minecraft.util.math.ChunkPos;

final class ScanHelper_14 {
   private final ScanHelper_11 this$0;
   final int field_1;
   final int[] field_2;

   ScanHelper_14(ScanHelper_11 var1, ToIntFunction<ScanHelper_5> var2) {
      this.this$0 = var1;
      this.field_1 = this.this$0.field_3 + 1;
      this.field_2 = new int[this.field_1 * this.field_1];

      for (ScanHelper_5 var4 : var1.field_6) {
         this.field_2[(var4.field_5.z - var1.field_2 + 1) * this.field_1 + var4.field_5.x - var1.field_1 + 1] = var2.applyAsInt(var4);
      }

      for (int var7 = 1; var7 <= var1.field_3; var7++) {
         int var8 = 0;

         for (int var5 = 1; var5 <= var1.field_3; var5++) {
            int var6 = var7 * this.field_1 + var5;
            var8 += this.field_2[var6];
            this.field_2[var6] = this.field_2[var6 - this.field_1] + var8;
         }
      }
   }

   int box(ChunkPos var1, int var2) {
      return this.box(var1, -var2, -var2, var2, var2);
   }

   int box(ChunkPos var1, int var2, int var3, int var4, int var5) {
      int var6 = var1.x - this.this$0.field_1;
      int var7 = var1.z - this.this$0.field_2;
      int var8 = Math.max(0, var6 + var2);
      int var9 = Math.max(0, var7 + var3);
      int var10 = Math.min(this.this$0.field_3, var6 + var4 + 1);
      int var11 = Math.min(this.this$0.field_3, var7 + var5 + 1);
      return var8 < var10 && var9 < var11
         ? this.field_2[var11 * this.field_1 + var10]
            - this.field_2[var9 * this.field_1 + var10]
            - this.field_2[var11 * this.field_1 + var8]
            + this.field_2[var9 * this.field_1 + var8]
         : 0;
   }
}
