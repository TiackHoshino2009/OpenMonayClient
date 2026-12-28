package dev.monayclient.gui;

record XYWRecord_4(float x, float y, float w, float h, Runnable left, Runnable right) {


   boolean has(float var1, float var2) {
      return var1 >= this.x && var1 < this.x + this.w && var2 >= this.y && var2 < this.y + this.h;
   }
}
