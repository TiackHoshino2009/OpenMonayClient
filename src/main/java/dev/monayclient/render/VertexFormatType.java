package dev.monayclient.render;

import java.util.List;

public enum VertexFormatType {
   POS2(8, a(0, 2, 0)),
   POS2_COLOR(12, a(0, 2, 0), color(1, 8)),
   POS2_TEXTURE_COLOR(20, a(0, 2, 0), a(1, 2, 8), color(2, 16)),
   POSITION_COLOR(16, a(0, 3, 0), color(1, 12)),
   POSITION_TEXTURE_COLOR(24, a(0, 3, 0), a(1, 2, 12), color(2, 20)),
   ROUNDED_RECT(60, a(0, 2, 0), a(1, 4, 8), a(2, 4, 24), a(3, 4, 40), a(4, 1, 56));

   public final int stride;
   public final List<IndexComponentsTypeRecord> attributes;

   VertexFormatType(int var3, IndexComponentsTypeRecord... var4) {
      this.stride = var3;
      this.attributes = List.of(var4);
   }

   private static IndexComponentsTypeRecord a(int var0, int var1, int var2) {
      return new IndexComponentsTypeRecord(var0, var1, 5126, false, var2);
   }

   private static IndexComponentsTypeRecord color(int var0, int var1) {
      return new IndexComponentsTypeRecord(var0, 4, 5121, true, var1);
   }
}
