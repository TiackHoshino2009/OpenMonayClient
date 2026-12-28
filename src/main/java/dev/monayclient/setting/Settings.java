package dev.monayclient.setting;

import dev.monayclient.hud.HudPosition;
import java.util.Locale;

public final class Settings {
   public static final int field_1 = -10496;

   private Settings() {
   }

   public static Setting<Boolean> bool(String var0, boolean var1) {
      return new Setting<>(var0, var1, var0x -> var0x);
   }

   public static Setting<String> string(String var0, String var1) {
      return new Setting<>(var0, var1, var0x -> var0x);
   }

   public static <E extends Enum<E>> Setting<E> enumValue(String var0, E var1) {
      return new Setting<>(var0, (E)var1, var0x -> var0x);
   }

   public static Setting<Integer> color(String var0) {
      return color(var0, -10496);
   }

   public static Setting<Integer> color(String var0, int var1) {
      return new Setting<>(var0 + (var0.toLowerCase(Locale.ROOT).contains("color") ? "" : " Color"), var1, var0x -> var0x);
   }

   public static Setting<Double> number(String var0, double var1, double var3, double var5, double var7) {
      if (Double.isFinite(var1) && Double.isFinite(var3) && Double.isFinite(var7) && !(var1 >= var3) && !(var7 <= 0.0)) {
         return new Setting<>(var0, var5, var6 -> {
            if (!Double.isFinite(var6)) {
               throw new IllegalArgumentException("Non-finite value");
            } else {
               return Math.max(var1, Math.min(var3, var1 + Math.round((Math.max(var1, Math.min(var3, var6)) - var1) / var7) * var7));
            }
         }).range(var1, var3);
      } else {
         throw new IllegalArgumentException("Invalid range");
      }
   }

   public static Setting<HudPosition> vec2i(String var0, int var1, int var2) {
      return new Setting<>(var0, new HudPosition(var1, var2), var0x -> var0x);
   }
}
