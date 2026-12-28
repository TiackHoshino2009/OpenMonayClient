package dev.monayclient.modules;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import dev.monayclient.gui.GuiManager;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.StringJoiner;
import java.util.TreeSet;
import java.util.stream.Stream;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.command.argument.BlockArgumentParser;
import net.minecraft.datafixer.fix.BlockStateFlattening;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.NbtList;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.NbtSizeTracker;
import net.minecraft.registry.Registries;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.math.BlockPos;

public final class ModulesHelper_35 {
   public static final int field_1 = 65536;
   static final int field_2 = 2097152;
   static final int field_3 = 2048;
   final Map<BlockPos, BlockState> field_4 = new HashMap<>();
   int field_5 = Integer.MAX_VALUE;
   int field_6 = Integer.MAX_VALUE;
   int field_7 = Integer.MAX_VALUE;
   int field_8;

   static Path fn_1() {
      return FabricLoader.getInstance().getGameDir().resolve("schematics").toAbsolutePath().normalize();
   }

   static boolean fn_2(Path var0) {
      String var1 = var0.getFileName().toString().toLowerCase(Locale.ROOT);
      return var1.endsWith(".litematic") || var1.endsWith(".schem") || var1.endsWith(".schematic") || var1.endsWith(".nbt");
   }

   public static List<String> fn_3() {
      Path var0 = fn_1();

      try {
         Files.createDirectories(var0);

         try (Stream<Path> var1 = Files.walk(var0, 5)) {
            return var1.filter(var0x -> Files.isRegularFile(var0x, LinkOption.NOFOLLOW_LINKS) && fn_2(var0x))
               .map(var1x -> var0.relativize(var1x).toString().replace('\\', '/'))
               .sorted(String.CASE_INSENSITIVE_ORDER)
               .toList();
         }
      } catch (IOException | UncheckedIOException var6) {
         return List.of();
      }
   }

   static void fn_4(boolean var0, String var1) throws IOException {
      if (!var0) {
         throw new IOException(var1);
      }
   }

   public static List<OffsetStateRecord> fn_5(String var0, BlockRotation var1, boolean var2) throws IOException {
      if (var0.isBlank()) {
         List var3 = fn_3();
         fn_4(var3.size() == 1, GuiManager.fn_3("Select one file in schematics/", "Chọn một tệp trong schematics/"));
         var0 = (String)var3.getFirst();
      }

      Path var12 = fn_1();
      Path var4 = var12.resolve(var0).normalize();
      fn_4(
         var4.startsWith(var12) && fn_2(var4) && Files.isRegularFile(var4, LinkOption.NOFOLLOW_LINKS) && var4.toRealPath().startsWith(var12.toRealPath()),
         GuiManager.fn_3("File not found", "Không tìm thấy sơ đồ")
      );
      fn_4(Files.size(var4) <= 33554432L, "File > 32 MiB");
      DataInputStream var6 = new DataInputStream(new BufferedInputStream(Files.newInputStream(var4)));

      NbtCompound var5;
      try {
         var6.mark(4);
         boolean var7 = var6.readUnsignedShort() == 8075;
         var6.reset();
         NbtSizeTracker var8 = NbtSizeTracker.of(67108864L);
         var5 = var7 ? NbtIo.readCompressed(var6, var8) : NbtIo.readCompound(var6, var8);
      } catch (Throwable var11) {
         try {
            var6.close();
         } catch (Throwable var10) {
            var11.addSuppressed(var10);
         }

         throw var11;
      }

      var6.close();
      ModulesHelper_35 var13 = new ModulesHelper_35();
      NbtCompound var14 = var5.contains("Schematic") ? var5.getCompoundOrEmpty("Schematic") : var5;
      if (var14.contains("Regions")) {
         var13.fn_12(var14.getCompoundOrEmpty("Regions"));
      } else if (var14.contains("palette") && var14.contains("blocks")) {
         var13.fn_15(var14);
      } else if (var14.contains("Blocks")) {
         var13.fn_14(var14);
      } else {
         var13.fn_13(var14);
      }

      fn_4(!var13.field_4.isEmpty(), GuiManager.fn_3("Empty schematic", "Sơ đồ trống"));
      ArrayList var15 = new ArrayList(var13.field_4.size());
      BlockPos var9 = var2 ? BlockPos.ORIGIN : new BlockPos(var13.field_5, var13.field_6, var13.field_7);
      var13.field_4.forEach((var3x, var4x) -> var15.add(new OffsetStateRecord(var3x.subtract(var9).rotate(var1), var4x.rotate(var1))));
      var15.sort(
         Comparator.<OffsetStateRecord>comparingInt(var0x -> var0x.offset().getY())
            .thenComparingInt(var0x -> var0x.offset().getZ())
            .thenComparingInt(var0x -> (var0x.offset().getZ() & 1) == 0 ? var0x.offset().getX() : -var0x.offset().getX())
      );
      return List.copyOf(var15);
   }

   int fn_6(int var1, int var2, int var3, BlockPos var4) throws IOException {
      fn_4(var1 > 0 && var2 > 0 && var3 > 0 && var1 <= 2048 && var2 <= 2048 && var3 <= 2048, "Size 1–2048");
      long var5 = (long)var1 * var2 * var3;
      fn_4(var5 + this.field_8 <= 2097152L, "Volume > 2097152");
      this.field_8 += (int)var5;
      this.field_5 = Math.min(this.field_5, var4.getX());
      this.field_6 = Math.min(this.field_6, var4.getY());
      this.field_7 = Math.min(this.field_7, var4.getZ());
      return (int)var5;
   }

   void fn_7(BlockPos var1, BlockState var2) throws IOException {
      fn_4(var2 != null, "Palette ID");
      if (!var2.isAir() && !var2.isOf(Blocks.STRUCTURE_VOID)) {
         BlockState var3 = this.field_4.putIfAbsent(var1, var2);
         fn_4(var3 == null || var3.equals(var2), GuiManager.fn_3("Overlapping regions", "Vùng bị chồng tại ") + var1.toShortString());
         fn_4(this.field_4.size() <= 65536, "Max 65536 blocks");
      }
   }

   static BlockState fn_8(String var0) throws IOException {
      try {
         fn_4(var0.length() <= 1024, "Block ID");
         return BlockArgumentParser.block(Registries.BLOCK, var0, false).blockState();
      } catch (CommandSyntaxException var2) {
         throw new IOException(GuiManager.fn_3("Unknown block or state · ", "Khối hoặc thuộc tính lạ · ") + var0.split("\\[", 2)[0], var2);
      }
   }

   static BlockState fn_9(NbtCompound var0) throws IOException {
      NbtCompound var1 = var0.getCompoundOrEmpty("Properties");
      StringJoiner var2 = new StringJoiner(",", "[", "]");

      for (String var4 : var1.getKeys()) {
         var2.add(var4 + "=" + var1.getString(var4, ""));
      }

      return fn_8(var0.getString("Name", "") + (var1.isEmpty() ? "" : var2.toString()));
   }

   static List<BlockState> fn_10(NbtList var0) throws IOException {
      fn_4(!var0.isEmpty() && var0.size() <= 65536, "Palette");
      ArrayList var1 = new ArrayList(var0.size());

      for (int var2 = 0; var2 < var0.size(); var2++) {
         var1.add(fn_9(var0.getCompoundOrEmpty(var2)));
      }

      return var1;
   }

   static int[] fn_11(NbtCompound var0) throws IOException {
      int[] var1 = new int[3];
      int var2 = 0;

      for (String var4 : List.of("x", "y", "z")) {
         fn_4(var0.getInt(var4).isPresent() && Math.abs((long)var0.getInt(var4, 0)) < 1000000L, "Region " + var4);
         var1[var2++] = var0.getInt(var4, 0);
      }

      return var1;
   }

   void fn_12(NbtCompound var1) throws IOException {
      for (String var3 : new TreeSet<>(var1.getKeys())) {
         NbtCompound var4 = var1.getCompoundOrEmpty(var3);
         int[] var5 = fn_11(var4.getCompoundOrEmpty("Position"));
         int[] var6 = fn_11(var4.getCompoundOrEmpty("Size"));

         for (int var7 = 0; var7 < 3; var7++) {
            if (var6[var7] < 0) {
               var5[var7] += var6[var7] + 1;
            }
         }

         BlockPos var22 = new BlockPos(var5[0], var5[1], var5[2]);
         int var8 = Math.abs(var6[0]);
         int var9 = Math.abs(var6[1]);
         int var10 = Math.abs(var6[2]);
         int var11 = this.fn_6(var8, var9, var10, var22);
         List var12 = fn_10(var4.getListOrEmpty("BlockStatePalette"));
         long[] var13 = var4.getLongArray("BlockStates").orElseGet(() -> new long[0]);
         int var14 = Math.max(2, 32 - Integer.numberOfLeadingZeros(var12.size() - 1));
         fn_4(var13.length >= ((long)var11 * var14 + 63L) / 64L, "Truncated BlockStates");

         for (int var15 = 0; var15 < var11; var15++) {
            int var16 = var15 * var14;
            int var17 = var16 >>> 6;
            int var18 = var16 & 63;
            long var19 = var13[var17] >>> var18;
            if (var18 + var14 > 64) {
               var19 |= var13[var17 + 1] << 64 - var18;
            }

            int var21 = (int)(var19 & (1L << var14) - 1L);
            fn_4(var21 < var12.size(), "BlockStates ID");
            if (!((BlockState)var12.get(var21)).isAir()) {
               this.fn_7(var22.add(var15 % var8, var15 / (var8 * var10), var15 / var8 % var10), (BlockState)var12.get(var21));
            }
         }
      }
   }

   void fn_13(NbtCompound var1) throws IOException {
      int var2 = var1.getInt("Version", 0);
      fn_4(var2 >= 1 && var2 <= 3, GuiManager.fn_3("Unsupported schematic", "Định dạng sơ đồ chưa hỗ trợ"));
      int var3 = var1.getShort("Width", (short)0) & '\uffff';
      int var4 = var1.getShort("Height", (short)0) & '\uffff';
      int var5 = var1.getShort("Length", (short)0) & '\uffff';
      int[] var6 = var1.getIntArray("Offset").orElseGet(() -> new int[0]);
      fn_4(var6.length == 0 || var6.length == 3, "Offset");

      for (int var10 : var6) {
         fn_4(Math.abs((long)var10) < 1000000L, "Offset");
      }

      BlockPos var19 = var6.length == 3 ? new BlockPos(var6[0], var6[1], var6[2]) : BlockPos.ORIGIN;
      int var20 = this.fn_6(var3, var4, var5, var19);
      NbtCompound var21 = var2 == 3 ? var1.getCompoundOrEmpty("Blocks") : var1;
      NbtCompound var22 = var21.getCompoundOrEmpty("Palette");
      fn_4(var22.getSize() > 0 && var22.getSize() <= 65536, "Palette");
      HashMap var11 = new HashMap();

      for (String var13 : var22.getKeys()) {
         int var14 = var22.getInt(var13, 0);
         fn_4(var22.getInt(var13).isPresent() && var14 >= 0 && var11.put(var14, fn_8(var13)) == null, "Palette ID");
      }

      byte[] var23 = var21.getByteArray(var2 == 3 ? "Data" : "BlockData").orElseGet(() -> new byte[0]);
      int var24 = 0;

      for (int var25 = 0; var25 < var20; var25++) {
         int var15 = 0;
         int var16 = 0;

         int var17;
         do {
            fn_4(var24 < var23.length && var16 < 35, "Truncated VarInt");
            var17 = var23[var24++] & 255;
            fn_4(var16 < 28 || var17 < 8, "Invalid VarInt");
            var15 |= (var17 & 127) << var16;
            var16 += 7;
         } while ((var17 & 128) != 0);

         BlockState var18 = (BlockState)var11.get(var15);
         fn_4(var18 != null, "BlockData ID");
         if (!var18.isAir()) {
            this.fn_7(var19.add(var25 % var3, var25 / (var3 * var5), var25 / var3 % var5), var18);
         }
      }

      fn_4(var24 == var23.length, "Trailing BlockData");
   }

   void fn_14(NbtCompound var1) throws IOException {
      int var2 = var1.getShort("Width", (short)0) & '\uffff';
      int var3 = var1.getShort("Height", (short)0) & '\uffff';
      int var4 = var1.getShort("Length", (short)0) & '\uffff';
      int var5 = this.fn_6(var2, var3, var4, BlockPos.ORIGIN);
      byte[] var6 = var1.getByteArray("Blocks").orElseGet(() -> new byte[0]);
      byte[] var7 = var1.getByteArray("Data").orElseGet(() -> new byte[0]);
      byte[] var8 = var1.getByteArray("AddBlocks").orElseGet(() -> new byte[0]);
      fn_4(var6.length == var5 && var7.length == var5 && (var8.length == 0 || var8.length >= (var5 + 1) / 2), "Legacy Blocks");
      HashMap var9 = new HashMap();

      for (int var10 = 0; var10 < var5; var10++) {
         int var11 = (var6[var10] & 255) + (var8.length == 0 ? 0 : (var8[var10 / 2] >> (var10 & 1) * 4 & 15) * 256);
         if (var11 != 0) {
            fn_4(var11 <= 255, "Legacy modded block");
            int var12 = var11 * 16 + (var7[var10] & 15);
            BlockState var13 = (BlockState)var9.get(var12);
            if (var13 == null) {
               NbtElement var14 = (NbtElement)BlockStateFlattening.lookupState(var12).convert(NbtOps.INSTANCE).getValue();
               fn_4(var14 instanceof NbtCompound, "Legacy ID");
               var13 = fn_9((NbtCompound)var14);
               fn_4(!var13.isAir(), "Legacy ID " + var11);
               var9.put(var12, var13);
            }

            this.fn_7(new BlockPos(var10 % var2, var10 / (var2 * var4), var10 / var2 % var4), var13);
         }
      }
   }

   void fn_15(NbtCompound var1) throws IOException {
      NbtList var2 = var1.getListOrEmpty("size");
      fn_4(var2.size() == 3, "Structure size");
      int var3 = var2.getInt(0, 0);
      int var4 = var2.getInt(1, 0);
      int var5 = var2.getInt(2, 0);
      int var6 = this.fn_6(var3, var4, var5, BlockPos.ORIGIN);
      List var7 = fn_10(var1.getListOrEmpty("palette"));
      NbtList var8 = var1.getListOrEmpty("blocks");
      fn_4(var8.size() <= var6, "Structure blocks");

      for (int var9 = 0; var9 < var8.size(); var9++) {
         NbtCompound var10 = var8.getCompoundOrEmpty(var9);
         NbtList var11 = var10.getListOrEmpty("pos");
         int var12 = var10.getInt("state", 0);
         fn_4(var11.size() == 3 && var12 >= 0 && var12 < var7.size() && var10.getInt("state").isPresent(), "Structure ID");
         int var13 = var11.getInt(0, 0);
         int var14 = var11.getInt(1, 0);
         int var15 = var11.getInt(2, 0);
         fn_4(var13 >= 0 && var14 >= 0 && var15 >= 0 && var13 < var3 && var14 < var4 && var15 < var5, "Structure pos");
         this.fn_7(new BlockPos(var13, var14, var15), (BlockState)var7.get(var12));
      }
   }
}
