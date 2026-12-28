package dev.monayclient.gui;

import net.minecraft.client.MinecraftClient;

public class GuiHelper_6 {
   static double field_1 = 1.0;
   static double field_2;
   public static int[] field_3 = new int[6];

   GuiHelper_6() {
   }

   public static double fn_1() {
      return field_2 > 0.0 ? field_2 : MinecraftClient.getInstance().getWindow().getScaleFactor();
   }

   public static void fn_2() {
      if (field_2 == 0.0) {
         field_2 = fn_1();
      }
   }

   public static void fn_3() {
      field_2 = 0.0;
   }

   public static double fn_4() {
      return MinecraftClient.getInstance().getWindow().getScaleFactor() / fn_1();
   }

   public static int fn_5() {
      return (int)Math.floor(MinecraftClient.getInstance().getWindow().getFramebufferWidth() / fn_1());
   }

   public static int fn_6() {
      return (int)Math.floor(MinecraftClient.getInstance().getWindow().getFramebufferHeight() / fn_1());
   }

   public static double fn_7() {
      return field_1;
   }

   public static double fn_8() {
      return field_1;
   }

   public static void fn_9(double var0) {
      field_1 = var0;
   }

   public static void fn_10() {
      field_1 = 1.0;
   }
}
