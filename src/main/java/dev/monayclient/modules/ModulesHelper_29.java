package dev.monayclient.modules;

final class ModulesHelper_29 {
   static final int field_1 = 40;

   static int fn_1(long var0, int var2, int var3) {
      long var4 = var0 & (1L << var3) - 1L & -1L << var2;
      return var4 == 0L ? -1 : Long.numberOfTrailingZeros(var4);
   }

   static FromToRecord fn_2(long var0, boolean var2, int var3, boolean var4, boolean var5, boolean var6, boolean var7) {
      if (var7 && Long.bitCount(var0) <= 2) {
         return null;
      }

      int var8 = fn_1(var0, 9, 36);
      long var9 = var0 & 511L;
      int var11 = fn_1(var9, 0, 9);
      if (var2) {
         if (!var6 && var3 >= 0 && (var9 & 1L << var3) != 0L) {
            return new FromToRecord(var3, 40);
         }

         if (var8 >= 0) {
            return new FromToRecord(var8, 40);
         }

         if (var5 && var11 >= 0) {
            int var12 = var3 < 0 ? -1 : fn_1(var9 & ~(1L << var3), 0, 9);
            return new FromToRecord(var12 >= 0 ? var12 : var11, 40);
         }
      } else if (var4 && var3 >= 0 && (var9 & 1L << var3) == 0L) {
         if (var8 >= 0) {
            return new FromToRecord(var8, var3);
         }

         if (var5 && var11 >= 0) {
            return new FromToRecord(var11, var3);
         }
      }

      return null;
   }

   static int fn_3(int var0) {
      if (var0 == 40) {
         return 45;
      } else if (var0 >= 0 && var0 < 36) {
         return var0 < 9 ? 36 + var0 : var0;
      } else {
         throw new IllegalArgumentException("not a player slot");
      }
   }
}
