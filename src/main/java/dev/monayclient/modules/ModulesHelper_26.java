package dev.monayclient.modules;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.math.BlockPos;

final class ModulesHelper_26 {
   final List<BlockPos> field_1 = new ArrayList<>();
   int field_2;

   ModulesHelper_26() {
   }

   void take(int var1, int var2, int var3) {
      this.field_2++;
      if (this.field_1.size() < 24) {
         this.field_1.add(new BlockPos(var1, var2, var3));
      }
   }
}
