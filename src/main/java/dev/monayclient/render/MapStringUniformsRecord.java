package dev.monayclient.render;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public record MapStringUniformsRecord(Map<String, UNIFORMBUFFEREnum> uniforms) {
   public MapStringUniformsRecord(Map<String, UNIFORMBUFFEREnum> uniforms) {
      uniforms = Collections.unmodifiableMap(new LinkedHashMap(uniforms));
      this.uniforms = uniforms;
   }

   public Map<String, UNIFORMBUFFEREnum> uniforms() {
      return this.uniforms;
   }
}
