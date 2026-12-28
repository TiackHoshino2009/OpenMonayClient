package dev.monayclient.setting;

import dev.monayclient.hud.HudPosition;
import dev.monayclient.modules.XYRecord;
import java.util.Locale;
import java.util.Objects;
import java.util.function.UnaryOperator;

public final class Setting<T> {
   private final String field_1;
   private final T field_2;
   private final UnaryOperator<T> field_3;
   private T field_4;
   private double field_5 = Double.NaN;
   private double field_6 = Double.NaN;

   public Setting<T> range(double var1, double var3) {
      this.field_5 = var1;
      this.field_6 = var3;
      return this;
   }

   public double minimum(double var1) {
      return Double.isNaN(this.field_5) ? var1 : this.field_5;
   }

   public double maximum(double var1) {
      return Double.isNaN(this.field_6) ? var1 : this.field_6;
   }

   public Setting(String var1, T var2, UnaryOperator<T> var3) {
      this.field_1 = Objects.requireNonNull(var1);
      this.field_3 = Objects.requireNonNull(var3);
      this.field_2 = (T)var3.apply(var2);
      this.field_4 = this.field_2;
   }

   public String name() {
      return this.field_1;
   }

   public T get() {
      return this.field_4;
   }

   public void set(T var1) {
      this.field_4 = this.field_3.apply(Objects.requireNonNull((T)var1));
   }

   public void reset() {
      this.field_4 = this.field_2;
   }

   public T initial() {
      return this.field_2;
   }

   public boolean isColor() {
      return this.field_2 instanceof Integer
         && (
            this.field_1.toLowerCase(Locale.ROOT).contains("color")
               || this.field_1.equalsIgnoreCase("RectFill")
               || this.field_1.equalsIgnoreCase("HealthBarBackground")
         );
   }

   public void checkEncoding(String var1) {
      new Setting<>(this.field_1, this.field_2, this.field_3).decode(var1);
   }

   public String encode() {
      Object var1 = this.get();
      if (this.isColor()) {
         return String.format(Locale.ROOT, "#%08X", (Integer)var1);
      } else if (var1 instanceof Enum var4) {
         return var4.name();
      } else if (var1 instanceof XYRecord var3) {
         return var3.x() + "," + var3.y();
      } else {
         return var1 instanceof HudPosition var2 ? var2.x() + "," + var2.y() : var1.toString();
      }
   }

   public void decode(String var1) {
      Object var2 = this.field_2;
      String var4 = var1.trim();
      Object var3;
      if (var2 instanceof Boolean) {
         if (!var4.equalsIgnoreCase("true") && !var4.equalsIgnoreCase("false")) {
            throw new IllegalArgumentException("true/false");
         }

         var3 = Boolean.parseBoolean(var4);
      } else if (var2 instanceof Double) {
         double var6 = Double.parseDouble(var4);
         if (!Double.isFinite(var6)) {
            throw new IllegalArgumentException("finite number required");
         }

         var3 = var6;
      } else if (var2 instanceof Integer) {
         if (var4.startsWith("#")) {
            String var9 = var4.substring(1);
            if (var9.length() != 6 && var9.length() != 8) {
               throw new IllegalArgumentException("RGB or ARGB");
            }

            var3 = (int)(Long.parseLong(var9, 16) | (var9.length() == 6 ? 4278190080L : 0L));
         } else {
            var3 = Integer.parseInt(var4);
         }
      } else if (var2 instanceof Enum var5) {
         var3 = Enum.valueOf(var5.getDeclaringClass(), var4);
      } else if (var2 instanceof XYRecord) {
         String[] var10 = var4.split(",", -1);
         if (var10.length != 2) {
            throw new IllegalArgumentException("x,y");
         }

         int var7 = Integer.parseInt(var10[0].trim());
         int var8 = Integer.parseInt(var10[1].trim());
         var3 = new XYRecord(var7, var8);
      } else if (var2 instanceof HudPosition) {
         String[] var11 = var4.split(",", -1);
         if (var11.length != 2) {
            throw new IllegalArgumentException("x,y");
         }

         var3 = new HudPosition(Integer.parseInt(var11[0].trim()), Integer.parseInt(var11[1].trim()));
      } else {
         if (!(var2 instanceof String)) {
            throw new IllegalArgumentException("Unsupported setting");
         }

         var3 = var1;
      }

      this.set((T)var3);
   }
}
