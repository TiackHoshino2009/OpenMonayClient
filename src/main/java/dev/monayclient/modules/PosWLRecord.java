package dev.monayclient.modules;

import net.minecraft.util.math.BlockPos;

record PosWLRecord(BlockPos pos, int w, int l) {

   public int fn_1() {
      return this.l;
   }
}
