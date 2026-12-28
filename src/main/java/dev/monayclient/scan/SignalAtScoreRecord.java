package dev.monayclient.scan;

import dev.monayclient.gui.GuiManager;
import java.util.List;
import java.util.StringJoiner;
import net.minecraft.util.math.BlockPos;

record SignalAtScoreRecord(SURFACELINKARTIFICIALEnum signal, BlockPos at, int score, boolean weak, List<SignalAtCountRecord> marks) {   SignalAtScoreRecord(SURFACELINKARTIFICIALEnum var1, BlockPos var2, int var3, boolean var4) {
      this(var1, var2, var3, var4, List.of());
   }
   boolean newSignal(SignalAtScoreRecord var1) {
      if (var1 != null && !var1.weak) {
         for (SignalAtCountRecord var3 : this.marks) {
            if (var1.marks.stream().noneMatch(var1x -> var1x.signal() == var3.signal())) {
               return true;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   String caption() {
      if (this.marks.isEmpty()) {
         return ScanHelper.fn_2(this.signal);
      }

      if (this.marks.size() == 1) {
         return ScanHelper.fn_2(this.signal) + " × " + this.score;
      }

      StringJoiner var1 = new StringJoiner(" · ");

      for (SignalAtCountRecord var3 : this.marks) {
         var1.add(switch (var3.signal()) {
            case HONEY -> GuiManager.fn_3("Hives", "Ong");
            case SURFACE_KELP -> GuiManager.fn_3("Kelp", "Tảo");
            default -> ScanHelper.fn_2(var3.signal());
         } + " " + var3.count());
      }

      return var1.toString();
   }
}
