package dev.monayclient.render;

public enum ShapeMode {
   Lines("Lines"),
   Sides("Sides"),
   Both("Both");

   private final String displayName;

   ShapeMode(String var3) {
      this.displayName = var3;
   }

   public boolean hasLines() {
      return this == Lines || this == Both;
   }

   public boolean hasSides() {
      return this == Sides || this == Both;
   }

   @Override
   public String toString() {
      return this.displayName;
   }
}
