package dev.monayclient.module;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import org.slf4j.LoggerFactory;

public final class ModuleManager {
   private final Map<String, Module> field_1 = new LinkedHashMap<>();
   private final Collection<Module> field_2 = Collections.unmodifiableCollection(this.field_1.values());

   public void register(Module var1) {
      if (this.field_1.putIfAbsent(var1.name(), var1) != null) {
         throw new IllegalArgumentException(var1.name());
      }
   }

   public Collection<Module> all() {
      return this.field_2;
   }

   public void tick(MinecraftClient var1) {
      for (Module var3 : this.all()) {
         if (var3.enabled()) {
            try {
               var3.tick(var1);
            } catch (RuntimeException var7) {
               LoggerFactory.getLogger("MonayClient").error("Module failed: " + var3.name(), var7);

               try {
                  var3.setEnabled(false);
               } catch (RuntimeException var6) {
                  LoggerFactory.getLogger("MonayClient").error("Disable failed", var6);
               }
            }
         }
      }
   }
}
