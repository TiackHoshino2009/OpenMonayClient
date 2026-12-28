package dev.monayclient.util;

import net.minecraft.util.math.Direction;

public class UtilHelper_2 {
   public static final byte field_1 = 2;
   public static final byte field_2 = 4;
   public static final byte field_3 = 8;
   public static final byte field_4 = 16;
   public static final byte field_5 = 32;
   public static final byte field_6 = 64;

   UtilHelper_2() {
   }

   public static byte fn_1(Direction var0) {
      return switch (var0) {
         case UP -> 2;
         case DOWN -> 4;
         case NORTH -> 8;
         case SOUTH -> 16;
         case WEST -> 32;
         case EAST -> 64;
         default -> throw new MatchException(null, null);
      };
   }

   public static boolean fn_2(int var0, int var1) {
      return (~var0 & var1) == 0;
   }

   public static boolean fn_3(int var0, int var1) {
      return (var0 & var1) != var1;
   }
}
