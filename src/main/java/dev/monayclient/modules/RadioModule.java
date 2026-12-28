package dev.monayclient.modules;

import dev.monayclient.enums.RadioStation;
import dev.monayclient.module.Module;
import dev.monayclient.module.ModuleCategory;
import dev.monayclient.setting.Setting;
import dev.monayclient.setting.Settings;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.SourceDataLine;
import javax.sound.sampled.AudioFormat.Encoding;
import net.minecraft.client.MinecraftClient;

public final class RadioModule extends Module {
   public final Setting<Double> volume = Settings.number("Volume", 0.0, 100.0, 50.0, 1.0);
   public final Setting<RadioStation> station = Settings.enumValue("Station", RadioStation.CMRadio);
   public final Setting<String> streamURL = Settings.string("StreamURL", "");
   private volatile long field_1;
   private volatile String field_2 = "Stopped";
   private volatile Thread field_3;
   private volatile SourceDataLine field_4;
   private volatile double field_5 = 0.5;
   private String field_6 = "";
   private RadioStation field_7;

   public RadioModule() {
      super("Radio", ModuleCategory.MISC);
   }

   @Override
   public List<Setting<?>> settings() {
      return List.of(this.volume, this.station, this.streamURL);
   }

   @Override
   protected void onEnable() {
      this.fn_2();
   }

   @Override
   protected void onDisable() {
      this.fn_1();
      this.field_2 = "Stopped";
   }

   private void fn_1() {
      this.field_1++;
      Thread var1 = this.field_3;
      this.field_3 = null;
      if (var1 != null) {
         var1.interrupt();
      }

      SourceDataLine var2 = this.field_4;
      this.field_4 = null;
      if (var2 != null) {
         Thread var3 = new Thread(() -> {
            try {
               var2.close();
            } catch (Exception var2x) {
            }
         }, "Monay-Radio-close");
         var3.setDaemon(true);
         var3.start();
      }
   }

   private void fn_2() {
      this.fn_1();
      this.field_6 = this.streamURL.get().trim();
      this.field_7 = this.station.get();
      this.field_5 = this.volume.get() / 100.0;
      this.field_2 = "Enter stream URL";
      if (!this.field_6.isEmpty()) {
         long var1 = this.field_1;
         String var3 = this.field_6;
         this.field_2 = "Connecting";
         Thread var4 = new Thread(() -> this.fn_3(var3, var1), "Monay-Radio");
         var4.setDaemon(true);
         this.field_3 = var4;
         var4.start();
      }
   }

   @Override
   public void tick(MinecraftClient var1) {
      if (this.field_7 != this.station.get() || !this.field_6.equals(this.streamURL.get().trim())) {
         this.fn_2();
      }

      this.field_5 = this.volume.get() / 100.0;
   }

   private void fn_3(String var1, long var2) {
      HttpURLConnection var4 = null;
      SourceDataLine var5 = null;

      try {
         URI var6 = URI.create(var1);
         if (!"https".equalsIgnoreCase(var6.getScheme()) && !"http".equalsIgnoreCase(var6.getScheme())) {
            throw new IOException("HTTP(S) required");
         }

         var4 = (HttpURLConnection)var6.toURL().openConnection();
         var4.setConnectTimeout(8000);
         var4.setReadTimeout(8000);
         var4.setInstanceFollowRedirects(false);
         if (var4.getResponseCode() != 200) {
            throw new IOException("HTTP " + var4.getResponseCode());
         }

         try (
            BufferedInputStream var7 = new BufferedInputStream(var4.getInputStream());
            AudioInputStream var8 = AudioSystem.getAudioInputStream(var7);
         ) {
            AudioFormat var9 = var8.getFormat();
            AudioFormat var10 = new AudioFormat(
               Encoding.PCM_SIGNED, var9.getSampleRate(), 16, var9.getChannels(), var9.getChannels() * 2, var9.getSampleRate(), false
            );

            try (AudioInputStream var11 = AudioSystem.getAudioInputStream(var10, var8)) {
               var5 = AudioSystem.getSourceDataLine(var10);
               var5.open(var10);
               if (var2 == this.field_1) {
                  this.field_4 = var5;
                  var5.start();
                  this.field_2 = "Live";
                  int var12 = var10.getFrameSize();
                  byte[] var13 = new byte[Math.max(var12, 8192 / var12 * var12)];

                  int var14;
                  while (var2 == this.field_1 && !Thread.currentThread().isInterrupted() && (var14 = var11.read(var13)) != -1) {
                     double var15 = this.field_5;

                     for (int var17 = 0; var17 + 1 < var14; var17 += 2) {
                        short var18 = (short)(var13[var17] & 0xFF | var13[var17 + 1] << 8);
                        int var19 = (int)(var18 * var15);
                        var13[var17] = (byte)var19;
                        var13[var17 + 1] = (byte)(var19 >> 8);
                     }

                     if (var2 == this.field_1) {
                        var5.write(var13, 0, var14);
                     }
                  }

                  if (var2 == this.field_1) {
                     this.field_2 = "Stream ended";
                  }

                  return;
               }
            }
         }
      } catch (Exception var35) {
         if (var2 == this.field_1) {
            this.field_2 = "Playback unavailable";
         }

         return;
      } finally {
         if (var5 != null) {
            var5.close();
         }

         if (var4 != null) {
            var4.disconnect();
         }

         if (var2 == this.field_1) {
            this.field_4 = null;
         }
      }
   }
}
