package dev.monayclient.render;

import dev.monayclient.render.gl.GlBuffer;
import java.nio.ByteBuffer;
import org.lwjgl.system.MemoryStack;

public class FullscreenQuad {
   public static GlBuffer field_1;
   public static GlBuffer field_2;

   private FullscreenQuad() {
   }

   public static void fn_1() {
      if (field_1 == null) {
         MemoryStack var0 = MemoryStack.stackPush();

         try {
            ByteBuffer var1 = var0.malloc(32);
            var1.asFloatBuffer().put(new float[]{-1.0F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, 1.0F, -1.0F});
            ByteBuffer var2 = var0.malloc(24);
            var2.asIntBuffer().put(new int[]{0, 1, 2, 2, 3, 0});
            field_1 = new GlBuffer(34962, 32L);

            try {
               field_1.write(0L, var1);
               field_2 = new GlBuffer(34963, 24L);
               field_2.write(0L, var2);
            } catch (RuntimeException var5) {
               fn_2();
               throw var5;
            }
         } catch (Throwable var6) {
            if (var0 != null) {
               try {
                  var0.close();
               } catch (Throwable var4) {
                  var6.addSuppressed(var4);
               }
            }

            throw var6;
         }

         if (var0 != null) {
            var0.close();
         }
      }
   }

   public static void fn_2() {
      if (field_1 != null) {
         field_1.close();
      }

      if (field_2 != null) {
         field_2.close();
      }

      field_1 = null;
      field_2 = null;
   }

   private static String fn_3() {
      return "Monay fullscreen indices";
   }

   private static String fn_4() {
      return "Monay fullscreen vertices";
   }
}
