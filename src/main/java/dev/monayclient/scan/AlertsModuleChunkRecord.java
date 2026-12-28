package dev.monayclient.scan;

import dev.monayclient.module.Module;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;

record AlertsModuleChunkRecord(WaypointHudOverlay alerts, Module module, ChunkPos chunk, BlockPos pos, String reason) {


   boolean valid() {
      return this.module.enabled() && this.alerts.cornerAlert.get() && this.module instanceof SusChunkFinderModule var1 && var1.contains(this.pos);
   }
}
