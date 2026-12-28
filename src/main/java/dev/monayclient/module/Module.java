package dev.monayclient.module;

import dev.monayclient.event.ModuleSafety;
import dev.monayclient.setting.Setting;
import java.util.List;
import net.minecraft.client.MinecraftClient;

public abstract class Module {
   private final String field_1;
   private final ModuleCategory field_2;
   private boolean field_3;
   private boolean field_4 = false;
   private boolean field_5 = true;
   private int field_6 = -1;

   public boolean toggleOnRelease() {
      return this.field_4;
   }

   public void setToggleOnRelease(boolean var1) {
      this.field_4 = var1;
   }

   public boolean chatFeedback() {
      return this.field_5;
   }

   public void setChatFeedback(boolean var1) {
      this.field_5 = var1;
   }

   public int keybind() {
      return this.field_6;
   }

   public void setKeybind(int var1) {
      this.field_6 = var1 >= 32 && var1 <= 348 && var1 != 344 ? var1 : -1;
   }

   protected Module(String var1, ModuleCategory var2) {
      this.field_1 = var1;
      this.field_2 = var2;
   }

   public final String name() {
      return this.field_1;
   }

   public final ModuleCategory category() {
      return this.field_2;
   }

   public final boolean enabled() {
      return this.field_3;
   }

   public final void setEnabled(boolean var1) {
      if (var1 != this.field_3) {
         this.field_3 = var1;

         try {
            if (var1) {
               this.onEnable();
               if (this.field_3) {
                  ModuleSafety.fn_2(this);
               }
            } else {
               ModuleSafety.fn_3(this);
               this.onDisable();
            }
         } catch (RuntimeException var5) {
            this.field_3 = false;
            ModuleSafety.fn_3(this);
            if (var1) {
               try {
                  this.onDisable();
               } catch (RuntimeException var4) {
                  var5.addSuppressed(var4);
               }
            }

            throw var5;
         }
      }
   }

   public List<Setting<?>> settings() {
      return List.of();
   }

   protected void onEnable() {
   }

   protected void onDisable() {
   }

   public void tick(MinecraftClient var1) {
   }
}
