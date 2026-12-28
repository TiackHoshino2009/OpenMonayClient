package dev.monayclient.gui;

record XYWRecord_3(float x, float y, float w, float h, Runnable action) {


   boolean contains(float var1, float var2) {
      return var1 >= this.x && var1 < this.x + this.w && var2 >= this.y && var2 < this.y + this.h;
   }
}
