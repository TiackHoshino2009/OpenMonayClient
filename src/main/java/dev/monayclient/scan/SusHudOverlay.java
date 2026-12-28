package dev.monayclient.scan;

import dev.monayclient.event.LifecycleHooks;
import dev.monayclient.gui.GuiManager;
import dev.monayclient.module.ModuleManager;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Load;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Unload;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.PillagerEntity;
import net.minecraft.entity.mob.ZombieVillagerEntity;
import net.minecraft.entity.passive.FishEntity;
import net.minecraft.entity.passive.LlamaEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.passive.WanderingTraderEntity;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Direction.Type;
import net.minecraft.world.chunk.WorldChunk;

public final class SusHudOverlay {
   static final Set<SusChunkFinderModule> field_1 = new LinkedHashSet<>();
   static final Map<ChunkPos, ScanHelper_5> field_2 = new LinkedHashMap<>();
   static final Map<ChunkPos, ScanHelper_5> field_3 = new HashMap<>();
   static final Map<ChunkPos, Integer> field_4 = new HashMap<>();
   private static final LinkedHashSet<ChunkPos> field_5 = new LinkedHashSet<>();
   private static final Map<ChunkPos, Long> field_6 = new HashMap<>();
   private static final Map<ChunkPos, Long> field_7 = new HashMap<>();
   private static final Map<ChunkPos, LinkedHashMap<BlockPos, Long>> field_8 = new HashMap<>();
   private static final Set<ChunkPos> field_9 = new LinkedHashSet<>();
   static ClientWorld field_10;
   private static ChunkPos field_11;
   private static int field_12;
   private static int field_13;
   private static int field_14;
   private static int field_15 = 320;
   private static int field_16 = -65;
   private static long field_17;
   private static long field_18 = -100L;
   private static boolean field_19;
   private static boolean field_20;
   private static ScanHelper_5 field_21;
   private static WorldChunk field_22;

   private SusHudOverlay() {
   }

   public static void registerModules(ModuleManager var0) {
      for (SusDeepSusLightEnum var4 : SusDeepSusLightEnum.values()) {
         var0.register(new SusChunkFinderModule(var4));
      }

      ClientChunkEvents.CHUNK_LOAD.register((Load)(var0x, var1) -> {
         if (var0x == field_10 && !field_1.isEmpty() && fn_10(var1.getPos())) {
            fn_12(var1.getPos());
            field_5.add(var1.getPos());
            field_19 = true;
         }
      });
      ClientChunkEvents.CHUNK_UNLOAD.register((Unload)(var0x, var1) -> {
         if (var0x == field_10) {
            fn_12(var1.getPos());
         }
      });
      ClientTickEvents.END_CLIENT_TICK.register(SusHudOverlay::fn_21);
      LifecycleHooks.field_2.register(ScanHelper::fn_6);
      LifecycleHooks.field_1.register(ScanHelper_12::fn_5);
      ScanHelper_20.fn_10();
      AntiVanishModule.registerModules(var0);
   }

   public static int fn_1() {
      return field_13 == 0 ? field_9.size() : field_2.size();
   }

   public static int fn_2() {
      return field_9.size();
   }

   public static int fn_3() {
      return field_4.size();
   }

   public static int fn_4(ChunkPos var0, int var1) {
      return field_4.getOrDefault(var0, var1);
   }

   public static void fn_5() {
      fn_8();
      field_19 = true;
   }

   static void fn_6(SusChunkFinderModule var0) {
      field_1.add(var0);
      field_20 = true;
      field_19 = true;
   }

   static void fn_7(SusChunkFinderModule var0) {
      ScanHelper_19.fn_3(var0.field_2);
      if (var0.field_2 == SusDeepSusLightEnum.BaseHunter) {
         ScanHelper_9.field_1.clear();
      }

      if (var0.field_2 == SusDeepSusLightEnum.PlayersChunkFinder) {
         field_8.clear();
      }

      field_1.remove(var0);
      var0.clear();
      field_20 = true;
      field_19 = true;
      if (field_1.isEmpty()) {
         fn_8();
      } else {
         fn_17();
      }
   }

   private static void fn_8() {
      ScanHelper_19.fn_4();
      ScanHelper_20.fn_1();
      ScanHelper_9.field_1.clear();
      field_10 = null;
      field_21 = null;
      field_22 = null;
      field_11 = null;
      field_13 = 0;
      field_12 = 0;
      field_14 = 0;
      field_18 = -100L;
      field_2.clear();
      field_3.clear();
      field_8.clear();
      field_4.clear();
      field_5.clear();
      field_6.clear();
      field_9.clear();
      field_7.clear();

      for (SusChunkFinderModule var1 : field_1) {
         var1.clear();
      }
   }

   private static int fn_9(ChunkPos var0, ChunkPos var1) {
      return Math.max(Math.abs(var0.x - var1.x), Math.abs(var0.z - var1.z));
   }

   private static boolean fn_10(ChunkPos var0) {
      return field_11 != null && fn_9(var0, field_11) <= field_12;
   }

   private static boolean fn_11(ChunkPos var0) {
      return field_10 != null && field_10.getChunkManager().getWorldChunk(var0.x, var0.z, false) != null;
   }

   private static void fn_12(ChunkPos var0) {
      ScanHelper_19.fn_5(var0);
      field_8.remove(var0);
      ScanHelper_9.field_1.remove(var0);
      field_2.remove(var0);
      field_5.remove(var0);
      field_9.remove(var0);
      field_4.remove(var0);
      field_7.remove(var0);
      field_6.remove(var0);
      field_3.remove(var0);
      if (field_21 != null && field_21.field_5.equals(var0)) {
         field_21 = null;
         field_22 = null;
      }

      for (SusChunkFinderModule var2 : field_1) {
         var2.field_3.remove(var0);
         var2.field_8.remove(var0);
         var2.field_9.remove(var0);
      }

      field_20 = true;
   }

   public static void fn_13(WorldChunk var0, BlockPos var1) {
      fn_14(var0, var1, null, null);
   }

   public static void fn_14(WorldChunk var0, BlockPos var1, BlockState var2, BlockState var3) {
      if (var0.getWorld() == field_10 && !field_1.isEmpty() && MinecraftClient.getInstance().isOnThread() && fn_10(var0.getPos())) {
         field_6.putIfAbsent(var0.getPos(), field_17 + 3L);
         if (var2 != null && var3 != null) {
            ScanHelper_19.fn_7(var0.getPos(), var1, field_17, var2, var3);
         }

         ClientPlayerEntity var4 = MinecraftClient.getInstance().player;
         if (var4 != null && field_9.contains(var0.getPos()) && var1.getSquaredDistance(var4.getEntityPos()) > 64.0) {
            for (SusChunkFinderModule var6 : field_1) {
               if (var6.field_2 == SusDeepSusLightEnum.BaseHunter
                  && var6.on(SURFACELINKARTIFICIALEnum.ACTIVITY)
                  && var6.within(var1)
                  && var2 != null
                  && var3 != null
                  && var2 != var3
                  && var1.getSquaredDistance(var4.getEntityPos()) > Math.pow(var6.ignoreLocalRadius.get(), 2.0)) {
                  ScanHelper_9.fn_1(var0.getPos(), var1, field_17);
               }
            }

            for (SusChunkFinderModule var10 : field_1) {
               if (var10.field_2 == SusDeepSusLightEnum.PlayersChunkFinder && var10.trackSources.get() != PlayersChangesEnum.Players) {
                  LinkedHashMap var7 = field_8.computeIfAbsent(var0.getPos(), var0x -> new LinkedHashMap<>());
                  var7.remove(var1);
                  var7.put(var1.toImmutable(), field_17);
                  if (var7.size() > 64) {
                     var7.pollFirstEntry();
                  }
               }
            }
         }

         if ((var1.getX() & 15) == 0 || (var1.getX() & 15) == 15 || (var1.getZ() & 15) == 0 || (var1.getZ() & 15) == 15) {
            for (Direction var11 : Type.HORIZONTAL) {
               ChunkPos var12 = new ChunkPos(var1.offset(var11));
               if (!var12.equals(var0.getPos()) && field_2.containsKey(var12)) {
                  field_6.putIfAbsent(var12, field_17 + 3L);
               }
            }
         }
      }
   }

   private static void fn_15() {
      field_19 = false;

      for (ChunkPos var1 : List.copyOf(field_9)) {
         if (!fn_10(var1) || !fn_11(var1)) {
            fn_12(var1);
         }
      }

      field_5.removeIf(var0 -> !fn_10(var0));
      field_9.clear();

      for (int var4 = 0; var4 <= field_12; var4++) {
         for (int var6 = -var4; var6 <= var4; var6++) {
            for (int var2 = -var4; var2 <= var4; var2++) {
               if (Math.max(Math.abs(var6), Math.abs(var2)) == var4) {
                  ChunkPos var3 = new ChunkPos(field_11.x + var6, field_11.z + var2);
                  if (fn_11(var3)) {
                     field_9.add(var3);
                     if ((field_21 == null || !var3.equals(field_21.field_5))
                        && (!field_2.containsKey(var3) || field_17 - field_7.getOrDefault(var3, -1000L) >= 180L)) {
                        field_5.add(var3);
                     }
                  }
               }
            }
         }
      }

      LinkedHashSet var5 = new LinkedHashSet();

      for (ChunkPos var8 : field_9) {
         if (field_5.contains(var8) && !field_2.containsKey(var8)) {
            var5.add(var8);
         }
      }

      var5.addAll(field_5);
      field_5.clear();
      field_5.addAll(var5);
   }

   private static void fn_16() {
      Iterator var0 = field_6.entrySet().iterator();

      while (var0.hasNext()) {
         Entry var1 = (Entry)var0.next();
         if (field_17 >= (Long)var1.getValue()) {
            if (fn_10((ChunkPos)var1.getKey()) && fn_11((ChunkPos)var1.getKey())) {
               field_5.addFirst((ChunkPos)var1.getKey());
            }

            var0.remove();
         }
      }

      long var6 = System.nanoTime() + 1600000L;
      int var3 = 0;
      int var4 = 0;

      while (var3++ < 192 && var4 < 8) {
         if (field_21 == null) {
            if (field_5.isEmpty()) {
               break;
            }

            ChunkPos var5 = field_5.removeFirst();
            field_22 = field_10.getChunkManager().getWorldChunk(var5.x, var5.z, false);
            if (!fn_10(var5) || field_22 == null) {
               fn_12(var5);
               field_22 = null;
               continue;
            }

            field_21 = new ScanHelper_5(var5);
            field_14 = 0;
         }

         if (fn_10(field_21.field_5) && field_22 == field_10.getChunkManager().getWorldChunk(field_21.field_5.x, field_21.field_5.z, false)) {
            field_21.section(
               field_10,
               field_22,
               field_14++,
               (field_13 & 1) != 0,
               field_15,
               field_16,
               (field_13 & 2) != 0,
               (field_13 & 4) != 0,
               (field_13 & 8) != 0,
               (field_13 & 16) != 0,
               field_13,
               ScanHelper_19.field_1
            );
            if (field_14 == field_22.getSectionArray().length) {
               if ((field_13 & 49152) != 0) {
                  field_21.field_18.finish(field_10, field_22, field_13);
               }

               field_2.put(field_21.field_5, field_21);
               field_7.put(field_21.field_5, field_17);
               field_21 = null;
               field_22 = null;
               var4++;
               field_20 = true;
            }

            if (System.nanoTime() >= var6) {
               break;
            }
         } else {
            ChunkPos var7 = field_21.field_5;
            fn_12(var7);
         }
      }
   }

   private static void fn_17() {
      field_4.clear();

      for (SusChunkFinderModule var1 : field_1) {
         if (var1.showOnRegionMap.get()) {
            var1.field_3
               .forEach(
                  (var1x, var2) -> {
                     if (!var2.weak()) {
                        if (var1.v3()) {
                           field_4.put(
                              var1x, var2.score() >= 75 ? -44422 : (var2.score() >= 50 ? -21939 : (var2.score() >= 25 ? -11737155 : var1.tint(var2.signal())))
                           );
                        } else {
                           field_4.putIfAbsent(var1x, var1.tint(var2.signal()));
                        }
                     }
                  }
               );
         }
      }
   }

   public static List<PosDescriptionScoreRecord> fn_18() {
      ArrayList<PosDescriptionScoreRecord> var0 = new ArrayList<>();

      for (SusChunkFinderModule var2 : field_1) {
         if (!var2.pointOnly()) {
            for (SignalAtScoreRecord var4 : var2.field_3.values()) {
               String var5 = switch (var2.field_2) {
                  case SusChunkFinder -> "Sus";
                  case ChunkFinder -> "Chunk";
                  case MZSusChunkFinder -> "MZ";
                  case SusFarm -> "Farm";
                  case PlayersChunkFinder -> "Players";
                  default -> GuiManager.fn_4(var2);
               };
               if (!var4.marks().isEmpty()) {
                  for (SignalAtCountRecord var7 : var4.marks()) {
                     var0.add(new PosDescriptionScoreRecord(var7.at(), var5 + " · " + ScanHelper.fn_2(var7.signal()) + " × " + var7.count(), var7.count()));
                  }
               } else {
                  var0.add(new PosDescriptionScoreRecord(var4.at(), var5 + " · " + ScanHelper_12.fn_4(var2, var4), var4.score()));
               }
            }
         }
      }

      ClientPlayerEntity var8 = MinecraftClient.getInstance().player;
      if (var8 != null) {
         var0.sort(Comparator.comparingDouble(var1 -> var1.pos().getSquaredDistance(var8.getEntityPos())));
      }

      return var0.subList(0, Math.min(128, var0.size()));
   }

   private static void fn_19(MinecraftClient var0) {
      field_3.clear();
      ScanHelper_19.fn_9(var0, field_17);
      if ((field_13 & 65536) != 0) {
         ScanHelper_20.fn_2(var0, field_17);
      }

      boolean var1 = false;
      boolean var2 = false;

      for (SusChunkFinderModule var4 : field_1) {
         if (var4.field_2 == SusDeepSusLightEnum.BaseFinder && var4.on(SURFACELINKARTIFICIALEnum.PLAYER)) {
            var2 = true;
         }

         if (var4.field_2 == SusDeepSusLightEnum.SusZone && var4.zonePlayers.get()) {
            for (AbstractClientPlayerEntity var6 : field_10.getPlayers()) {
               if (var6 != var0.player && var6.isAlive() && !var6.isSpectator() && field_9.contains(var6.getChunkPos())) {
                  ScanHelper_5 var7 = field_3.computeIfAbsent(var6.getChunkPos(), ScanHelper_5::new);
                  var7.add(SURFACELINKARTIFICIALEnum.PLAYER_OBJECT, var6.getBlockPos());
               }
            }
         }

         if (var4.field_2 == SusDeepSusLightEnum.PlayersChunkFinder) {
            if (var4.trackSources.get() == PlayersChangesEnum.Players) {
               field_8.clear();
            }

            if (var4.trackSources.get() != PlayersChangesEnum.Changes) {
               for (AbstractClientPlayerEntity var16 : field_10.getPlayers()) {
                  if (var16 != var0.player && var16.isAlive() && !var16.isSpectator() && field_9.contains(var16.getChunkPos())) {
                     field_3.computeIfAbsent(var16.getChunkPos(), ScanHelper_5::new).add(SURFACELINKARTIFICIALEnum.PLAYER, var16.getBlockPos());
                  }
               }
            }

            long var13 = field_17 - 20L * var4.activitySeconds.get().intValue();
            field_8.entrySet().removeIf(var3 -> {
               var3.getValue().values().removeIf(var2xx -> var2xx < var13);
               if (var3.getValue().isEmpty()) {
                  return true;
               }

               if (var4.trackSources.get() != PlayersChangesEnum.Players) {
                  ScanHelper_5 var4x = field_3.computeIfAbsent(var3.getKey(), ScanHelper_5::new);

                  for (BlockPos var6x : var3.getValue().keySet()) {
                     var4x.add(SURFACELINKARTIFICIALEnum.ACTIVITY, var6x);
                  }
               }

               return false;
            });
         }

         if (var4.field_2 == SusDeepSusLightEnum.PlayersChunkFinder && var4.trackSources.get() != PlayersChangesEnum.Changes) {
            var2 = false;
         }

         var1 |= var4.on(SURFACELINKARTIFICIALEnum.TRADER)
            || var4.on(SURFACELINKARTIFICIALEnum.VILLAGER)
            || var4.on(SURFACELINKARTIFICIALEnum.ZOMBIE_VILLAGER)
            || var4.on(SURFACELINKARTIFICIALEnum.LLAMA)
            || var4.on(SURFACELINKARTIFICIALEnum.PILLAGER)
            || var4.on(SURFACELINKARTIFICIALEnum.HOSTILE)
            || var4.on(SURFACELINKARTIFICIALEnum.FISH);
      }

      if (var2) {
         for (AbstractClientPlayerEntity var10 : field_10.getPlayers()) {
            if (var10 != var0.player && var10.isAlive() && !var10.isSpectator() && field_9.contains(var10.getChunkPos())) {
               ScanHelper_5 var14 = field_3.computeIfAbsent(var10.getChunkPos(), ScanHelper_5::new);
               if (!var14.samples(SURFACELINKARTIFICIALEnum.PLAYER).contains(var10.getBlockPos())) {
                  var14.add(SURFACELINKARTIFICIALEnum.PLAYER, var10.getBlockPos());
               }
            }
         }
      }

      if (var1) {
         for (Entity var11 : field_10.getEntities()) {
            if (var11.isAlive() && field_9.contains(var11.getChunkPos())) {
               SURFACELINKARTIFICIALEnum var15 = var11 instanceof LlamaEntity
                  ? SURFACELINKARTIFICIALEnum.LLAMA
                  : (
                     var11 instanceof PillagerEntity
                        ? SURFACELINKARTIFICIALEnum.PILLAGER
                        : (
                           var11 instanceof WanderingTraderEntity
                              ? SURFACELINKARTIFICIALEnum.TRADER
                              : (
                                 var11 instanceof VillagerEntity
                                    ? SURFACELINKARTIFICIALEnum.VILLAGER
                                    : (
                                       var11 instanceof ZombieVillagerEntity
                                          ? SURFACELINKARTIFICIALEnum.ZOMBIE_VILLAGER
                                          : (
                                             var11 instanceof FishEntity
                                                ? SURFACELINKARTIFICIALEnum.FISH
                                                : (var11 instanceof HostileEntity ? SURFACELINKARTIFICIALEnum.HOSTILE : null)
                                          )
                                    )
                              )
                        )
                  );
               if (var15 != null && (var15 != SURFACELINKARTIFICIALEnum.VILLAGER || (field_13 & 65536) == 0)) {
                  ScanHelper_5 var17 = field_3.computeIfAbsent(var11.getChunkPos(), ScanHelper_5::new);
                  var17.add(var15, var11.getBlockPos());
                  if (var15 == SURFACELINKARTIFICIALEnum.PILLAGER || var15 == SURFACELINKARTIFICIALEnum.ZOMBIE_VILLAGER) {
                     var17.add(SURFACELINKARTIFICIALEnum.HOSTILE, var11.getBlockPos());
                  }
               }
            }
         }
      }
   }

   private static void fn_20(MinecraftClient var0) {
      fn_19(var0);
      field_20 = false;

      for (SusChunkFinderModule var2 : field_1) {
         HashMap var3 = new HashMap<>(var2.field_3);
         var2.field_3.clear();
         var2.field_8.clear();
         if (var2.field_2 == SusDeepSusLightEnum.BaseHunter) {
            ScanHelper_9.fn_2(field_17, var2.activitySeconds.get().intValue());
         }

         if (var2.field_2 != SusDeepSusLightEnum.SusV2 && var2.field_2 != SusDeepSusLightEnum.SusBloom) {
            for (ChunkPos var5 : field_9) {
               if (fn_9(field_11, var5) <= var2.range()) {
                  ScanHelper_5 var6 = field_2.get(var5);
                  if (var6 != null || var2.field_2 == SusDeepSusLightEnum.PlayersChunkFinder) {
                     SignalAtScoreRecord var7 = var2.evaluate(var6, field_3.get(var5));
                     if (var7 != null) {
                        var2.field_3.put(var5, var7);
                     }
                  }
               }
            }
         } else {
            new ScanHelper_11(var2, field_11, Math.min(field_12, var2.range()));
         }

         if ((var2.field_2 == SusDeepSusLightEnum.BaseFinder || var2.field_2 == SusDeepSusLightEnum.BaseHunter) && var2.groupBases.get()) {
            ScanHelper_12.fn_3(var2);
         }

         if (var2.field_2 == SusDeepSusLightEnum.SusZone || var2.field_2 == SusDeepSusLightEnum.DeepScan || var2.field_2 == SusDeepSusLightEnum.StashFinder) {
            ScanHelper_12.fn_3(var2);
         }

         for (Entry var13 : var2.field_3.entrySet()) {
            ChunkPos var14 = (ChunkPos)var13.getKey();
            SignalAtScoreRecord var15 = (SignalAtScoreRecord)var13.getValue();
            String var8 = !var2.advanced() && (!var2.extended() || !var15.marks().isEmpty()) ? var15.caption() : ScanHelper_12.fn_4(var2, var15);
            boolean var9 = var15.newSignal((SignalAtScoreRecord)var3.get(var14))
               || var2.v3() && var3.containsKey(var14) && ((SignalAtScoreRecord)var3.get(var14)).score() < 60 && var15.score() >= 60;
            if (!var2.pointOnly() && !var15.weak() && var9) {
               var2.field_1.add(var2, var14, var15.at(), var8);
            }

            if (!var15.weak()
               && (!var2.v3() || var15.score() >= 60)
               && (var2.chatAlerts.get() || var2.soundAlert.get())
               && var9
               && field_17 - field_18 >= 20L
               && field_17 - var2.field_4 >= 60L) {
               field_18 = var2.field_4 = field_17;
               BlockPos var10 = var15.at();
               String var11 = GuiManager.fn_4(var2) + "  ·  " + var8 + "  " + var10.getX() + " / " + var10.getY() + " / " + var10.getZ();
               if (var2.chatAlerts.get()) {
                  var0.player.sendMessage(Text.literal(var11).styled(var2x -> var2x.withColor(var2.tint(var15.signal()) & 16777215)), false);
               }

               if (var2.soundAlert.get()) {
                  var0.getSoundManager().play(PositionedSoundInstance.ui((SoundEvent)SoundEvents.BLOCK_NOTE_BLOCK_PLING.value(), 1.35F, 0.45F));
               }
            }
         }
      }

      ScanHelper_20.fn_8(var0);
      fn_17();
   }

   private static void fn_21(MinecraftClient var0) {
      if (!field_1.isEmpty()) {
         field_17++;
         if (field_10 != var0.world || var0.player == null) {
            if (field_10 != null || !field_2.isEmpty()) {
               fn_8();
            }

            if (var0.player == null || var0.world == null) {
               return;
            }

            field_10 = var0.world;
            field_19 = true;
         }

         if (field_10 != null) {
            int var1 = 1;
            int var2 = 0;
            int var3 = 320;
            int var4 = -65;

            for (SusChunkFinderModule var6 : field_1) {
               var1 = Math.max(var1, var6.range());
               if (var6.needHoles()) {
                  var2 |= 1;
               }

               if (var6.extended()) {
                  var2 |= ScanHelper_19.fn_1(var6);
               }

               if (var6.on(SURFACELINKARTIFICIALEnum.ESP_SLATE)) {
                  var3 = var6.deepslateMinY.get().intValue();
                  var4 = var6.deepslateMaxY.get().intValue();
               }

               if (var6.field_2 == SusDeepSusLightEnum.SusLayers && var6.on(SURFACELINKARTIFICIALEnum.LIGHT)) {
                  var2 |= 4;
               }

               if (var6.advanced()
                  || var6.individual() != null
                  || var6.field_2 == SusDeepSusLightEnum.MZSusChunkFinder
                  || var6.field_2 == SusDeepSusLightEnum.ChunkFinder
                  || var6.field_2 == SusDeepSusLightEnum.SusChunkFinder) {
                  var2 |= 16;
               }
            }

            var1 = Math.min(var1, Math.max(2, var0.options.getClampedViewDistance()));
            if (ScanHelper_19.fn_2(var0) || field_13 != var2 || field_15 != var3 || field_16 != var4) {
               for (SusChunkFinderModule var10 : field_1) {
                  var10.field_9.clear();
               }

               field_15 = var3;
               field_16 = var4;
               field_13 = var2;
               field_21 = null;
               field_22 = null;
               field_5.clear();
               field_2.clear();
               field_7.clear();
               field_20 = true;
               field_19 = true;
            }

            ChunkPos var9 = var0.player.getChunkPos();
            if (!var9.equals(field_11) || field_12 != var1) {
               field_11 = var9;
               field_12 = var1;
               field_20 = true;
               field_19 = true;
            }

            if (field_19 || field_17 % 40L == 0L) {
               fn_15();
            }

            if (var2 != 0) {
               fn_16();
            } else {
               field_5.clear();
               field_6.clear();
            }

            if (field_20 && field_17 % 4L == 0L || field_17 % 12L == 0L) {
               fn_20(var0);
            }
         }
      }
   }
}
