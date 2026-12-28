package dev.monayclient.gui;

final class GuiHelper_2 {
   int field_1;
   int field_2;
   int field_3;
   int field_4;
   boolean field_5;

   GuiHelper_2(int var1, int var2) {
      this.field_3 = var1;
      this.field_1 = 10 + var2 * 211;
      this.field_2 = 84;
   }

   int count() {
      return GuiManager.field_7.get(this.field_3).size();
   }

   int rows() {
      return Math.min(16, this.count());
   }

   int height() {
      return 44 + (this.field_5 ? 0 : this.rows() * 31 + 9);
   }

   void place(int var1, int var2) {
      this.field_1 = Math.clamp(var1, 5, 1073);
      this.field_2 = Math.clamp(var2, 78, 668 - this.height());
   }

   boolean hit(float var1, float var2) {
      return var1 >= this.field_1 && var1 < this.field_1 + 202 && var2 >= this.field_2 && var2 < this.field_2 + this.height();
   }
}
