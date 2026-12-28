package dev.monayclient.hud;

import dev.monayclient.setting.Setting;

public final class HudHelper_3 {
   public final String field_1;
   public final Setting<HudPosition> field_2;
   public float field_3;
   public float field_4;
   public float field_5;
   public float field_6;
   public String field_7;
   public String field_8;
   public String field_9;
   public boolean field_10;
   public boolean field_11;

   public HudHelper_3(String var1, Setting<HudPosition> var2) {
      this.field_1 = var1;
      this.field_2 = var2;
      this.sync();
   }

   public void sync() {
      if (this.field_2 != null) {
         this.field_3 = this.field_2.get().x();
         this.field_4 = this.field_2.get().y();
      }
   }

   public void move(int var1, int var2) {
      this.field_3 = var1;
      this.field_4 = var2;
      this.field_10 = true;
      if (this.field_2 != null) {
         this.field_2.set(new HudPosition(var1, var2));
      }
   }
}
