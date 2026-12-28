package dev.monayclient.scan;

import net.minecraft.util.math.BlockPos;

public record PosDescriptionScoreRecord(BlockPos pos, String description, int score) {


   public String xyz() {
      return this.pos.getX() + " / " + this.pos.getY() + " / " + this.pos.getZ();
   }
}
