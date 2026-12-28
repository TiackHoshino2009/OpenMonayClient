package dev.monayclient.render;

import dev.monayclient.format.TextFormatUtil;
import dev.monayclient.gui.GuiCanvas;
import dev.monayclient.gui.GuiManager;
import dev.monayclient.modules.AuroraLotusEnum;
import dev.monayclient.modules.ModelPresetGroup;
import dev.monayclient.modules.WingsGroup;
import net.minecraft.block.enums.CameraSubmersionType;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.joml.Matrix4f;

public final class RenderHelper_10 {
   static final Renderer3D field_1 = new Renderer3D(OutlinePostRenderer.field_7, OutlinePostRenderer.field_6);
   static final double field_2 = Math.PI * 2;

   static Vec3d fn_1(double var0, double var2) {
      double var4 = 55.0 * Math.cos(var2);
      return new Vec3d(var4 * Math.sin(var0), 55.0 * Math.sin(var2), var4 * Math.cos(var0));
   }

   public static void fn_2(Matrix4f var0, Matrix4f var1, float var2, Camera var3, boolean var4) {
      MinecraftClient var5 = MinecraftClient.getInstance();
      boolean var6 = WingsGroup.fn_1(var5);
      if ((var6 || ModelPresetGroup.field_2.enabled())
         && !var4
         && var5.world != null
         && var5.world.getRegistryKey() == World.OVERWORLD
         && var3.getSubmersionType() == CameraSubmersionType.NONE
         && var5.player != null) {
         int[] var7 = switch (var6 ? AuroraLotusEnum.Aurora : (AuroraLotusEnum)ModelPresetGroup.skyMode.get()) {
            case Aurora -> new int[]{-9202757, -15325609, -16446683, -12714018, -4814337};
            case Lotus -> new int[]{-409953, -10076781, -14412734, -35914, -4550401};
            case Sunset -> new int[]{-13200, -7063211, -14674377, -26276, -12683};
         };
         Matrix4f var8 = new Matrix4f(RenderPassExecutor.field_2);
         boolean var9 = RenderPassExecutor.field_1;
         RenderPassExecutor.field_1 = false;
         RenderPassExecutor.field_2.set(var1);
         MatrixStack var10 = new MatrixStack();
         var10.peek().getPositionMatrix().set(var0);

         try {
            field_1.begin();
            ShapeRenderer var11 = new ShapeRenderer(field_1, var3);
            int var12 = (int)(2.55 * ModelPresetGroup.skyOpacity.get() * (1.0 - 0.48 * var5.world.getRainGradient(var2)));
            double var13 = GuiManager.field_13 ? (var5.player.age + var2) * 0.05 : 0.0;
            TextFormatUtil var15 = ShapeRenderer.fn_1(var7[0], 0);
            TextFormatUtil var16 = ShapeRenderer.fn_1(var7[0], var12);
            TextFormatUtil var17 = ShapeRenderer.fn_1(var7[1], var12);
            TextFormatUtil var18 = ShapeRenderer.fn_1(var7[2], var12);

            for (int var19 = 0; var19 < 96; var19++) {
               double var20 = (Math.PI * 2) * var19 / 96.0;
               double var22 = (Math.PI * 2) * (var19 + 1) / 96.0;
               var11.face(fn_1(var20, -0.24), fn_1(var22, -0.24), fn_1(var22, 0.06), fn_1(var20, 0.06), var15, var15, var16, var16);
               var11.face(fn_1(var20, 0.06), fn_1(var22, 0.06), fn_1(var22, 0.47), fn_1(var20, 0.47), var16, var16, var17, var17);
               var11.face(fn_1(var20, 0.47), fn_1(var22, 0.47), fn_1(var22, Math.PI / 2), fn_1(var20, Math.PI / 2), var17, var17, var18, var18);
            }

            for (int var39 = 0; var39 < 2; var39++) {
               Vec3d var42 = null;
               Vec3d var21 = null;
               Vec3d var45 = null;
               TextFormatUtil var23 = ShapeRenderer.fn_1(var7[3 + var39], 0);
               TextFormatUtil var24 = var23;

               for (int var25 = 0; var25 <= 152; var25++) {
                  double var26 = (Math.PI * 2) * var25 / 152.0;
                  double var28 = 0.31 + 0.22 * var39 + 0.078 * Math.sin(var26 * 4.0 + var13 * 0.39 + var39 * 2) + 0.034 * Math.sin(var26 * 9.0 + var13 * 0.72);
                  double var30 = 0.5 + 0.5 * Math.cos(var26 * 5.0 + var13 * 0.32 + var39);
                  TextFormatUtil var32 = ShapeRenderer.fn_1(GuiCanvas.fn_6(var7[3 + var39], var7[4 - var39], (float)var30), (int)(var12 * (0.2 + 0.33 * var30)));
                  Vec3d var33 = fn_1(var26, var28);
                  Vec3d var34 = fn_1(var26, var28 - 0.067);
                  Vec3d var35 = fn_1(var26, var28 + 0.18 + var30 * 0.14);
                  if (var25 > 0) {
                     var11.face(var42, var34, var33, var21, var23, var23, var32, var24);
                     var11.face(var21, var33, var35, var45, var24, var32, var23, var23);
                  }

                  var21 = var33;
                  var42 = var34;
                  var45 = var35;
                  var24 = var32;
               }
            }

            for (int var40 = 0; var40 < ModelPresetGroup.starCount.get(); var40++) {
               double var43 = Math.asin(0.079 + 0.917 * ((var40 * 0.61803399 + 0.36) % 1.0));
               Vec3d var46 = fn_1(var40 * 2.448212, var43);
               if (!(var46.dotProduct(var11.field_4) < 2.0)) {
                  int var48 = (int)(var12 * (0.74 + 0.26 * Math.sin(var13 * 2.1 + var40 * 7.3)));
                  var11.glint(var46, var40 % 13 == 0 ? 0.59 : 0.12 + var40 % 7 * 0.023, 14745596, var48);
               }
            }

            if (ModelPresetGroup.shootingStars.get() && GuiManager.field_13) {
               for (int var41 = 0; var41 < 6; var41++) {
                  double var44 = (var13 * 0.33 + var41 * 0.381) % 1.0;
                  double var47 = var41 * 1.33 + var44 * 0.67;
                  double var49 = 0.84 - 0.54 * var44;
                  Vec3d var50 = fn_1(var47, var49);
                  int var27 = (int)(var12 * Math.sin(var44 * Math.PI));
                  var11.stroke(var50, fn_1(var47 - 0.2, var49 + 0.16), 0.072, 0.002, ShapeRenderer.fn_1(16777215, var27), ShapeRenderer.fn_1(var7[3], 0));
                  var11.glint(var50, 0.64, 16777215, var27);
               }
            }

            field_1.render(var10);
         } finally {
            RenderPassExecutor.field_1 = var9;
            RenderPassExecutor.field_2.set(var8);
         }
      }
   }
}
