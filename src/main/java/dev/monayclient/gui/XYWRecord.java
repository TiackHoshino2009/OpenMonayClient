package dev.monayclient.gui;

record XYWRecord(float x, float y, float w, float h, Runnable action) {


   boolean has(double var1, double var3) {
      return var1 >= this.x && var1 < this.x + this.w && var3 >= this.y && var3 < this.y + this.h;
   }
}
