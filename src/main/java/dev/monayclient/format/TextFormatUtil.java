package dev.monayclient.format;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.text.Style;
import net.minecraft.text.TextColor;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class TextFormatUtil {
   public static final TextFormatUtil field_1 = new TextFormatUtil(255, 215, 0);
   public static final TextFormatUtil field_2 = new TextFormatUtil(255, 255, 255);
   public static final TextFormatUtil field_3 = new TextFormatUtil(192, 192, 192);
   public static final TextFormatUtil field_4 = new TextFormatUtil(128, 128, 128);
   public static final TextFormatUtil field_5 = new TextFormatUtil(64, 64, 64);
   public static final TextFormatUtil field_6 = new TextFormatUtil(0, 0, 0);
   public static final TextFormatUtil field_7 = new TextFormatUtil(255, 0, 0);
   public static final TextFormatUtil field_8 = new TextFormatUtil(255, 175, 175);
   public static final TextFormatUtil field_9 = new TextFormatUtil(255, 200, 0);
   public static final TextFormatUtil field_10 = new TextFormatUtil(255, 255, 0);
   public static final TextFormatUtil field_11 = new TextFormatUtil(0, 255, 0);
   public static final TextFormatUtil field_12 = new TextFormatUtil(255, 0, 255);
   public static final TextFormatUtil field_13 = new TextFormatUtil(0, 255, 255);
   public static final TextFormatUtil field_14 = new TextFormatUtil(0, 0, 255);
   public int field_15;
   public int field_16;
   public int field_17;
   public int field_18;

   public TextFormatUtil() {
      this(255, 255, 255, 255);
   }

   public TextFormatUtil(int var1, int var2, int var3) {
      this.field_15 = var1;
      this.field_16 = var2;
      this.field_17 = var3;
      this.field_18 = 255;
      this.validate();
   }

   public TextFormatUtil(int var1, int var2, int var3, int var4) {
      this.field_15 = var1;
      this.field_16 = var2;
      this.field_17 = var3;
      this.field_18 = var4;
      this.validate();
   }

   public TextFormatUtil(float var1, float var2, float var3, float var4) {
      this.field_15 = (int)(var1 * 255.0F);
      this.field_16 = (int)(var2 * 255.0F);
      this.field_17 = (int)(var3 * 255.0F);
      this.field_18 = (int)(var4 * 255.0F);
      this.validate();
   }

   public TextFormatUtil(int var1) {
      this.field_15 = fn_2(var1);
      this.field_16 = fn_3(var1);
      this.field_17 = fn_4(var1);
      this.field_18 = fn_5(var1);
   }

   public TextFormatUtil(TextFormatUtil var1) {
      this.field_15 = var1.field_15;
      this.field_16 = var1.field_16;
      this.field_17 = var1.field_17;
      this.field_18 = var1.field_18;
   }

   public TextFormatUtil(Formatting var1) {
      if (var1.isColor()) {
         this.field_15 = fn_2(var1.getColorValue());
         this.field_16 = fn_3(var1.getColorValue());
         this.field_17 = fn_4(var1.getColorValue());
         this.field_18 = fn_5(var1.getColorValue());
      } else {
         this.field_15 = 255;
         this.field_16 = 255;
         this.field_17 = 255;
         this.field_18 = 255;
      }
   }

   public TextFormatUtil(TextColor var1) {
      this.field_15 = fn_2(var1.getRgb());
      this.field_16 = fn_3(var1.getRgb());
      this.field_17 = fn_4(var1.getRgb());
      this.field_18 = fn_5(var1.getRgb());
   }

   public TextFormatUtil(Style var1) {
      TextColor var2 = var1.getColor();
      if (var2 == null) {
         this.field_15 = 255;
         this.field_16 = 255;
         this.field_17 = 255;
         this.field_18 = 255;
      } else {
         this.field_15 = fn_2(var2.getRgb());
         this.field_16 = fn_3(var2.getRgb());
         this.field_17 = fn_4(var2.getRgb());
         this.field_18 = fn_5(var2.getRgb());
      }
   }

   public static int fn_1(int var0, int var1, int var2, int var3) {
      return (var0 << 16) + (var1 << 8) + var2 + (var3 << 24);
   }

   public static int fn_2(int var0) {
      return var0 >> 16 & 0xFF;
   }

   public static int fn_3(int var0) {
      return var0 >> 8 & 0xFF;
   }

   public static int fn_4(int var0) {
      return var0 & 0xFF;
   }

   public static int fn_5(int var0) {
      return var0 >> 24 & 0xFF;
   }

   public static TextFormatUtil fn_6(double var0, double var2, double var4) {
      if (var2 <= 0.0) {
         return new TextFormatUtil(fn_7(var4), fn_7(var4), fn_7(var4), 255);
      }

      double var6 = var0;
      if (var6 >= 360.0) {
         var6 = 0.0;
      }

      double var8 = var6 / 60.0;
      int var10 = (int)var8;
      double var11 = var8 - var10;
      double var13 = var4 * (1.0 - var2);
      double var15 = var4 * (1.0 - var2 * var11);
      double var17 = var4 * (1.0 - var2 * (1.0 - var11));
      double var19;
      double var21;
      double var23;
      switch (var10) {
         case 0:
            var19 = var4;
            var21 = var17;
            var23 = var13;
            break;
         case 1:
            var19 = var15;
            var21 = var4;
            var23 = var13;
            break;
         case 2:
            var19 = var13;
            var21 = var4;
            var23 = var17;
            break;
         case 3:
            var19 = var13;
            var21 = var15;
            var23 = var4;
            break;
         case 4:
            var19 = var17;
            var21 = var13;
            var23 = var4;
            break;
         default:
            var19 = var4;
            var21 = var13;
            var23 = var15;
      }

      return new TextFormatUtil(fn_7(var19), fn_7(var21), fn_7(var23), 255);
   }

   private static int fn_7(double var0) {
      return (int)Math.round(Math.max(0.0, Math.min(1.0, var0)) * 255.0);
   }

   public static float[] fn_8(int var0, int var1, int var2, float[] var3) {
      if (var3 == null) {
         var3 = new float[3];
      }

      int var4 = Math.max(var0, Math.max(var1, var2));
      int var5 = Math.min(var0, Math.min(var1, var2));
      float var6 = var4 / 255.0F;
      float var7 = var4 == 0 ? 0.0F : (float)(var4 - var5) / var4;
      float var8;
      if (var7 == 0.0F) {
         var8 = 0.0F;
      } else {
         float var9 = (float)(var4 - var0) / (var4 - var5);
         float var10 = (float)(var4 - var1) / (var4 - var5);
         float var11 = (float)(var4 - var2) / (var4 - var5);
         if (var0 == var4) {
            var8 = var11 - var10;
         } else if (var1 == var4) {
            var8 = 2.0F + var9 - var11;
         } else {
            var8 = 4.0F + var10 - var9;
         }

         var8 /= 6.0F;
         if (var8 < 0.0F) {
            var8++;
         }
      }

      var3[0] = var8;
      var3[1] = var7;
      var3[2] = var6;
      return var3;
   }

   public static int fn_9(float var0, float var1, float var2) {
      int var3 = 0;
      int var4 = 0;
      int var5 = 0;
      if (var1 == 0.0F) {
         int var6 = (int)(var2 * 255.0F + 0.5F);
         var3 = var6;
         var4 = var6;
         var5 = var6;
      } else {
         float var11 = (var0 - (float)Math.floor(var0)) * 6.0F;
         float var7 = var11 - (float)Math.floor(var11);
         float var8 = var2 * (1.0F - var1);
         float var9 = var2 * (1.0F - var1 * var7);
         float var10 = var2 * (1.0F - var1 * (1.0F - var7));
         switch ((int)var11) {
            case 0:
               var3 = (int)(var2 * 255.0F + 0.5F);
               var4 = (int)(var10 * 255.0F + 0.5F);
               var5 = (int)(var8 * 255.0F + 0.5F);
               break;
            case 1:
               var3 = (int)(var9 * 255.0F + 0.5F);
               var4 = (int)(var2 * 255.0F + 0.5F);
               var5 = (int)(var8 * 255.0F + 0.5F);
               break;
            case 2:
               var3 = (int)(var8 * 255.0F + 0.5F);
               var4 = (int)(var2 * 255.0F + 0.5F);
               var5 = (int)(var10 * 255.0F + 0.5F);
               break;
            case 3:
               var3 = (int)(var8 * 255.0F + 0.5F);
               var4 = (int)(var9 * 255.0F + 0.5F);
               var5 = (int)(var2 * 255.0F + 0.5F);
               break;
            case 4:
               var3 = (int)(var10 * 255.0F + 0.5F);
               var4 = (int)(var8 * 255.0F + 0.5F);
               var5 = (int)(var2 * 255.0F + 0.5F);
               break;
            case 5:
               var3 = (int)(var2 * 255.0F + 0.5F);
               var4 = (int)(var8 * 255.0F + 0.5F);
               var5 = (int)(var9 * 255.0F + 0.5F);
         }
      }

      return 0xFF000000 | var3 << 16 | var4 << 8 | var5;
   }

   public static TextFormatUtil fn_10(float var0, float var1, float var2) {
      int var3 = fn_9(var0, var1, var2);
      return new TextFormatUtil(var3 >> 16 & 0xFF, var3 >> 8 & 0xFF, var3 & 0xFF, 255);
   }

   public TextFormatUtil set(int var1, int var2, int var3, int var4) {
      this.field_15 = var1;
      this.field_16 = var2;
      this.field_17 = var3;
      this.field_18 = var4;
      this.validate();
      return this;
   }

   public TextFormatUtil setR(int var1) {
      this.field_15 = var1;
      this.validate();
      return this;
   }

   public TextFormatUtil setG(int var1) {
      this.field_16 = var1;
      this.validate();
      return this;
   }

   public TextFormatUtil setB(int var1) {
      this.field_17 = var1;
      this.validate();
      return this;
   }

   public TextFormatUtil setA(int var1) {
      this.field_18 = var1;
      this.validate();
      return this;
   }

   public TextFormatUtil setPacked(int var1) {
      return this.set(fn_2(var1), fn_3(var1), fn_4(var1), fn_5(var1));
   }

   public TextFormatUtil set(TextFormatUtil var1) {
      this.field_15 = var1.field_15;
      this.field_16 = var1.field_16;
      this.field_17 = var1.field_17;
      this.field_18 = var1.field_18;
      this.validate();
      return this;
   }

   public boolean parse(String var1) {
      String[] var2 = var1.split(",");
      if (var2.length != 3 && var2.length != 4) {
         return false;
      }

      try {
         int var3 = Integer.parseInt(var2[0]);
         int var4 = Integer.parseInt(var2[1]);
         int var5 = Integer.parseInt(var2[2]);
         int var6 = var2.length == 4 ? Integer.parseInt(var2[3]) : this.field_18;
         this.field_15 = var3;
         this.field_16 = var4;
         this.field_17 = var5;
         this.field_18 = var6;
         return true;
      } catch (NumberFormatException var7) {
         return false;
      }
   }

   public TextFormatUtil copy() {
      return new TextFormatUtil(this.field_15, this.field_16, this.field_17, this.field_18);
   }

   public TextColor toTextColor() {
      return TextColor.fromRgb(this.pack());
   }

   public Style toStyle() {
      return Style.EMPTY.withColor(this.toTextColor());
   }

   public Style applyTo(Style var1) {
      return var1.withColor(this.toTextColor());
   }

   public int getR() {
      return this.field_15;
   }

   public int getG() {
      return this.field_16;
   }

   public int getB() {
      return this.field_17;
   }

   public int getA() {
      return this.field_18;
   }

   public int getPacked() {
      return this.pack();
   }

   public TextFormatUtil brighter() {
      int var1 = 3;
      int var2 = this.field_15;
      int var3 = this.field_16;
      int var4 = this.field_17;
      if (var2 == 0 && var3 == 0 && var4 == 0) {
         return new TextFormatUtil(var1, var1, var1, this.field_18);
      }

      if (var2 > 0 && var2 < var1) {
         var2 = var1;
      }

      if (var3 > 0 && var3 < var1) {
         var3 = var1;
      }

      if (var4 > 0 && var4 < var1) {
         var4 = var1;
      }

      return new TextFormatUtil(Math.min((int)(var2 / 0.7), 255), Math.min((int)(var3 / 0.7), 255), Math.min((int)(var4 / 0.7), 255), this.field_18);
   }

   public TextFormatUtil darker() {
      return new TextFormatUtil(
         Math.max((int)(this.field_15 * 0.7), 0), Math.max((int)(this.field_16 * 0.7), 0), Math.max((int)(this.field_17 * 0.7), 0), this.field_18
      );
   }

   public void validate() {
      if (this.field_15 < 0) {
         this.field_15 = 0;
      } else if (this.field_15 > 255) {
         this.field_15 = 255;
      }

      if (this.field_16 < 0) {
         this.field_16 = 0;
      } else if (this.field_16 > 255) {
         this.field_16 = 255;
      }

      if (this.field_17 < 0) {
         this.field_17 = 0;
      } else if (this.field_17 > 255) {
         this.field_17 = 255;
      }

      if (this.field_18 < 0) {
         this.field_18 = 0;
      } else if (this.field_18 > 255) {
         this.field_18 = 255;
      }
   }

   public Vec3d getVec3d() {
      return new Vec3d(this.field_15 / 255.0, this.field_16 / 255.0, this.field_17 / 255.0);
   }

   public Vector3f getVec3f() {
      return new Vector3f(this.field_15 / 255.0F, this.field_16 / 255.0F, this.field_17 / 255.0F);
   }

   public Vector4f getVec4f() {
      return new Vector4f(this.field_15 / 255.0F, this.field_16 / 255.0F, this.field_17 / 255.0F, this.field_18 / 255.0F);
   }

   public int pack() {
      return fn_1(this.field_15, this.field_16, this.field_17, this.field_18);
   }

   public NbtCompound toTag() {
      NbtCompound var1 = new NbtCompound();
      var1.putInt("r", this.field_15);
      var1.putInt("g", this.field_16);
      var1.putInt("b", this.field_17);
      var1.putInt("a", this.field_18);
      return var1;
   }

   public TextFormatUtil fromTag(NbtCompound var1) {
      this.field_15 = var1.getInt("r", 0);
      this.field_16 = var1.getInt("g", 0);
      this.field_17 = var1.getInt("b", 0);
      this.field_18 = var1.getInt("a", 0);
      this.validate();
      return this;
   }

   @Override
   public String toString() {
      return this.field_15 + " " + this.field_16 + " " + this.field_17 + " " + this.field_18;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         TextFormatUtil var2 = (TextFormatUtil)var1;
         return this.field_15 == var2.field_15 && this.field_16 == var2.field_16 && this.field_17 == var2.field_17 && this.field_18 == var2.field_18;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.field_15;
      var1 = 31 * var1 + this.field_16;
      var1 = 31 * var1 + this.field_17;
      return 31 * var1 + this.field_18;
   }
}
