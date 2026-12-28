package dev.monayclient.gui;

final class GuiHelper_4 {
   static final float field_1 = (float) Math.PI;
   final GuiCanvas field_2;
   final float field_3;
   final float field_4;
   final int field_5;

   GuiHelper_4(GuiCanvas var1, float var2, float var3, int var4) {
      this.field_2 = var1;
      this.field_3 = var2;
      this.field_4 = var3;
      this.field_5 = var4;
   }

   void fn_1(float var1, float var2, float var3, float var4) {
      this.field_2.stroke(this.field_3 + var1, this.field_4 + var2, this.field_3 + var3, this.field_4 + var4, 1.9F, this.field_5);
   }

   void fn_2(float var1, float var2) {
      this.field_2.round(this.field_3 + var1 - 2.0F, this.field_4 + var2 - 2.0F, 4.0F, 4.0F, 2.0F, this.field_5);
   }

   void fn_3(float var1, float var2, float var3) {
      WardrobePreviewRenderer.fn_3(this.field_2, this.field_3, this.field_4, var1, var2 * (float) Math.PI, var3 * (float) Math.PI, 1.9F, this.field_5);
   }

   void fn_4(int... var1) {
      for (int var2 = 2; var2 < var1.length; var2 += 2) {
         this.fn_1(var1[var2 - 2], var1[var2 - 1], var1[var2], var1[var2 + 1]);
      }
   }

   void fn_5() {
      this.fn_4(0, -12, 8, -5, 8, 6, 0, 12, -8, 6, -8, -5, 0, -12);
      this.fn_4(-8, -5, 0, -1, 8, -5);
      this.fn_1(0.0F, -1.0F, 0.0F, 12.0F);
   }

   void fn_6() {
      this.fn_4(-11, -6, 0, -12, 11, -6, 11, 6, 0, 12, -11, 6, -11, -6);
      this.fn_4(-11, -6, 0, 0, 11, -6);
      this.fn_1(0.0F, 0.0F, 0.0F, 12.0F);
   }

   void fn_7() {
      for (int var4 : new int[]{-1, 1}) {
         for (int var8 : new int[]{-1, 1}) {
            this.fn_4(var4 * 4, var8 * 10, var4 * 10, var8 * 10, var4 * 10, var8 * 4);
         }
      }

      this.fn_1(-10.0F, 0.0F, 10.0F, 0.0F);
   }

   boolean fn_8(String var1) {
      switch (var1) {
         case "PlayersChunkFinder":
            this.fn_6();
            break;
         case "CoveredHoleESP":
         case "OneByOneHoles":
            this.fn_7();
            break;
         case "ChunkFinder":
            this.fn_5();
            break;
         case "PlayerESP":
            this.field_2.image("visual", this.field_3 - 15.0F, this.field_4 - 15.0F, 30.0F, 30.0F, this.field_5);
            break;
         default:
            return false;
      }

      return true;
   }

   static boolean fn_9(GuiCanvas var0, String var1, float var2, float var3, int var4) {
      return new GuiHelper_4(var0, var2, var3, var4).fn_8(var1);
   }
}
