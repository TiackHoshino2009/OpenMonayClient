package dev.monayclient.modules;

import dev.monayclient.event.LifecycleHooks;
import dev.monayclient.render.ShapeRenderer;
import dev.monayclient.render.WorldDrawSession;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.GameOptions;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public final class ModulesHelper_7 {
   final WorldDrawSession field_1;

   public static void fn_1() {
      LifecycleHooks.field_2.register(var0 -> {
         MinecraftClient var1 = MinecraftClient.getInstance();
         if (var1.world != null && var1.player != null && !var1.options.hudHidden && var0.context().matrixStack() != null) {
            if (AutoBaseMineModule.fn_7() || AutoBuildModule.fn_1() || ModulesHelper_15.fn_4()) {
               try (WorldDrawSession var2 = new WorldDrawSession(var0)) {
                  ModulesHelper_7 var3 = new ModulesHelper_7(var2);
                  AutoBuildModule.fn_2(var1, var3);
                  AutoBaseMineModule.fn_8(var1, var3);
                  ModulesHelper_15.fn_12(var1, var3);
               }
            }
         }
      });
   }

   ModulesHelper_7(WorldDrawSession var1) {
      this.field_1 = var1;
   }

   void draw(Box var1, BlockPos var2, Iterable<BlockPos> var3, ModulesHelper_30 var4) {
      if (var1 != null) {
         this.field_1.box(var1.expand(0.009), 3667100, 15);
         double var5 = var1.minY + 0.022;

         for (int var7 = 1; var7 < Math.min(65.0, var1.getLengthX()); var7++) {
            this.field_1.line(new Vec3d(var1.minX + var7, var5, var1.minZ), new Vec3d(var1.minX + var7, var5, var1.maxZ), 5111720, 110);
         }

         for (int var12 = 1; var12 < Math.min(65.0, var1.getLengthZ()); var12++) {
            this.field_1.line(new Vec3d(var1.minX, var5, var1.minZ + var12), new Vec3d(var1.maxX, var5, var1.minZ + var12), 5111720, 110);
         }

         String var13 = (int)var1.getLengthX() + " × " + (int)var1.getLengthY() + " × " + (int)var1.getLengthZ();
         this.field_1.text(new Vec3d(var1.getCenter().x, var1.maxY + 0.31, var1.getCenter().z), var13, -8126508, 0.023F, true, false, 0.0F, 0.0F);
      }

      if (var3 != null) {
         int var9 = 0;

         for (BlockPos var14 : var3) {
            if (var9++ >= 96) {
               break;
            }

            this.field_1.box(new Box(var14).contract(0.023), 4255649, 21);
         }
      }

      if (var2 != null) {
         this.field_1.box(new Box(var2).expand(0.023), 16767835, 50);
      }

      if (var4 != null) {
         Vec3d var10 = MinecraftClient.getInstance().player.getEntityPos().add(0.0, 0.07, 0.0);

         for (BlockPos var15 : var4.steps()) {
            Vec3d var8 = Vec3d.ofBottomCenter(var15).add(0.0, 0.064, 0.0);
            this.field_1.field_6.stroke(var10, var8, 0.046, 0.046, ShapeRenderer.fn_1(3735452, 225), ShapeRenderer.fn_1(8781788, 230));
            this.field_1.field_6.ring(var8, 0.115, 0.035, 3407785, 200, 0.0);
            var10 = var8;
         }
      }
   }

   void mine(Box var1, BlockPos var2, ModulesHelper_30 var3, boolean var4, boolean var5, BlockPos var6) {
      int var7 = var4 ? 3798731 : 7456255;
      this.field_1.box(var1.expand(0.008), var7, var4 ? 15 : 24);
      if (var5 && var6 != null) {
         this.field_1.box(new Box(var6).expand(0.015), 8506623, 42);
      }

      if (var2 != null) {
         this.field_1.box(new Box(var2).expand(0.02), 14744063, 49);
      }

      if (var3 != null) {
         this.draw(null, null, null, var3);
      }
   }

   static boolean fn_2(MinecraftClient var0) {
      GameOptions var1 = var0.options;
      return var1.forwardKey.isPressed()
         || var1.backKey.isPressed()
         || var1.leftKey.isPressed()
         || var1.rightKey.isPressed()
         || var1.jumpKey.isPressed()
         || var1.sneakKey.isPressed();
   }

   static void fn_3(MinecraftClient var0, Vec3d var1) {
      Vec3d var2 = var1.subtract(var0.player.getEyePos());
      var0.player.setYaw((float)Math.toDegrees(Math.atan2(-var2.x, var2.z)));
      var0.player.setPitch((float)(-Math.toDegrees(Math.atan2(var2.y, var2.horizontalLength()))));
   }
}
