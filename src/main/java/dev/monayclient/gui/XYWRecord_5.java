package dev.monayclient.gui;

record XYWRecord_5(float x, float y, float w, float h, Runnable tap, Runnable hold) {


   boolean has(double var1, double var3) {
      return var1 >= this.x && var3 >= this.y && var1 < this.x + this.w && var3 < this.y + this.h;
   }
}
