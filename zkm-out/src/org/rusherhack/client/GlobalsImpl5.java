package org.rusherhack.client;

import io.netty.buffer.Unpooled;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.Future;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Predicate;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.core.IdMapper;
import net.minecraft.core.Vec3i;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundSectionBlocksUpdatePacket;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.GlobalPalette;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.Palette;
import net.minecraft.core.SectionPos;
import net.minecraft.client.multiplayer.ClientChunkCache;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.util.BitStorage;
import net.minecraft.util.ZeroBitStorage;
import net.minecraft.world.level.chunk.SingleValuePalette;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.level.chunk.PalettedContainer.class_6561;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.packet.IMixinClientboundSectionBlocksUpdatePacket;
import org.rusherhack.client.api.accessors.world.IMixinPalettedContainer;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.events.world.EventChunk;
import org.rusherhack.client.api.events.world.EventChunk$Load;
import org.rusherhack.client.api.events.world.EventChunk$Unload;
import org.rusherhack.client.api.system.IChunkProcessor;
import org.rusherhack.client.api.system.IChunkProcessor$Processee;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;

public final class GlobalsImpl5 implements Globals, IChunkProcessor {
   private final ConcurrentNavigableMap<ChunkPos, Boolean> member_00E7;
   private final LinkedHashSet<IChunkProcessor$Processee> C_0450 = new LinkedHashSet<>();
   private final Future<?>[] Module_646CB5;
   private static final Map d = new HashMap(13);

   private static boolean[] member_049A(Predicate<BlockState> var0) {
      AutoCloseableImpl.Rusherhack$42();
      IdMapper var10001 = Block.BLOCK_STATE_REGISTRY;
      boolean[] var10002 = new boolean[IdMapper.size()];
      boolean var10004 = true;
      boolean[] var4 = var10002;
      IdMapper var3 = var10001;
      Iterator var5 = IdMapper.iterator();

      while (Iterator.hasNext()) {
         BlockState var7 = (BlockState)Iterator.next();
         if (var3 != null) {
            if (!Predicate.test(var7)) {
               continue;
            }

            ((Object[])Block.BLOCK_STATE_REGISTRY)[IdMapper.getId(var7)] = 2 ^ 3;
         }

         if (var3 == null) {
            break;
         }
      }

      return var4;
   }

   public static void member_017B(LevelChunkSection var0, Predicate<BlockState> var1, BiConsumer<Vec3i, BlockState> var2) {
      int[] var5 = AutoCloseableImpl.Rusherhack$42();
      LevelChunkSection var7 = var0;
      if (var5 == null || var7 != null) {
         IMixinPalettedContainer var10001 = (IMixinPalettedContainer)LevelChunkSection.getStates();
         class_6561 var13 = IMixinPalettedContainer.getData();
         BitStorage var24;
         BitStorage var10003 = var24 = class_6561.storage();
         if (var5 != null) {
            if (var10003 == null) {
               return;
            }

            var10003 = var24;
         }

         if (!(var10003 instanceof ZeroBitStorage)) {
            Palette var27;
            if (!((var27 = class_6561.palette()) instanceof SingleValuePalette)) {
               Palette var23 = var27;
               boolean[] var26;
               if ((var26 = member_0123(var1, var23)).length != 0) {
                  long[] var25 = BitStorage.getRaw();
                  int var8 = BitStorage.getSize();
                  int var9 = BitStorage.getBits();
                  long var10 = (1L << var9) - 1L;
                  int var10007 = 2 & 5;
                  int var10009 = 1;
                  int var12 = var10007;
                  var10007 = 3 >> 2;
                  var10009 = true;
                  int var6 = var10007;
                  var10007 = var12;

                  label77:
                  while (true) {
                     int var10008 = var25.length;

                     label75:
                     while (var10007 < var10008 && var6 < var8) {
                        long var14 = var25[var12];
                        var10007 = 2 & 5;
                        var10009 = true;
                        int var16 = var10007;

                        while (true) {
                           int var10010 = 1;
                           if (var10007 > 64 - var9) {
                              break;
                           }

                           var10007 = var6;
                           if (var5 == null) {
                              continue label77;
                           }

                           var10008 = var8;
                           if (var5 == null) {
                              continue label75;
                           }

                           if (var6 >= var8) {
                              break;
                           }

                           int var17 = (int)(var14 >> var16 & var10);
                           var10007 = var26[var17];
                           if (var5 != null) {
                              if (var10007 != 0) {
                                 boolean var10012 = true;
                                 var10009 = var6 & 0xFF;
                                 var10012 = true;
                                 var10009 &= 15;
                                 boolean var10013 = true;
                                 var10010 = var6 >> 8;
                                 boolean var10014 = true;
                                 int var10011 = var6 & 0xFF;
                                 var10014 = true;
                                 Vec3i var18 = new Vec3i(var10009, var10010, var10011 >> 4);
                                 BiConsumer.accept(var27, (BlockState)Palette.valueFor(var17));
                              }

                              var6++;
                              var16 += var9;
                              var10007 = var16;
                           }
                        }

                        var10007 = ++var12;
                        continue label77;
                     }

                     return;
                  }
               }
            }
         }
      }
   }

   @Override
   public void scanChunk(ChunkPos var1, Predicate<BlockState> var2, Consumer<HashMap<BlockPos, BlockState>> var3) {
      int[] var6 = AutoCloseableImpl.Rusherhack$42();
      LevelChunk var7 = ClientLevel.d(var1.x, var1.z);
      int var10002 = LevelChunk.isEmpty();
      if (var6 != null) {
         if (var10002 != 0) {
            return;
         }

         var10002 = WorldUtils.getMinY();
      }

      int var8 = var10002;
      HashMap var9 = new HashMap();
      var10002 = 3 ^ 3;
      boolean var10004 = true;
      int var22 = var10002;

      while (true) {
         if (!(var7 < LevelChunk.getSections().length)) {
            Consumer.accept(var9);
            break;
         }

         if (var6 == null) {
            break;
         }

         LevelChunkSection var11;
         label48:
         if (var6 == null || (var11 = LevelChunk.getSections()[var22]) != null) {
            int var10005 = LevelChunkSection.hasOnlyAir();
            if (var6 != null) {
               if (var10005 != 0 && var6 != null) {
                  break label48;
               }

               boolean var10009 = true;
               var10005 = var8 + var22 * 16;
            }

            int var12 = var10005;
            HashMap var21 = var9;
            int var20 = var12;
            ChunkPos var19 = var1;
            BiConsumer var17 = (var3x, var4) -> lambda$scanChunk$1(var19, var20, var21, (Vec3i)var3x, (BlockState)var4);
            Predicate var18 = var2;
            member_017B(var11, var18, var17);
         }

         var22++;
      }
   }

   private static BlockState[] member_03F0(Palette<BlockState> var0) {
      int[] var3 = AutoCloseableImpl.Rusherhack$42();
      Palette var6 = var0;
      if (var6 instanceof GlobalPalette) {
         return null;
      }

      FriendlyByteBuf var4 = new FriendlyByteBuf(Unpooled.buffer());
      IdMapper var12 = Block.BLOCK_STATE_REGISTRY;
      Palette.write(var4, var12);
      int var7;
      BlockState[] var10002 = new BlockState[var7 = FriendlyByteBuf.readVarInt()];
      boolean var10004 = true;
      BlockState[] var13 = var10002;
      var10002 = 5 >> 3;
      var10004 = true;
      BlockState[] var5 = var10002;

      while (true) {
         if (!(var10002 < var7)) {
            var10002 = var13;
            break;
         }

         var10002 = var13;
         if (var3 == null) {
            break;
         }

         IdMapper var16 = Block.BLOCK_STATE_REGISTRY;
         BlockState var10006 = (BlockState)IdMapper.byId(FriendlyByteBuf.readVarInt());
         var5++;
         ((Object[])var16)[var4] = var10006;
      }

      return var10002;
   }

   @Override
   public void reloadChunks() {
      WorldUtils.getChunks();
      Iterator var5 = List.iterator();

      while (Iterator.hasNext()) {
         LevelChunk var4 = (LevelChunk)Iterator.next();
         ChunkPos var10006 = LevelChunk.getPos();
         int var10009 = 3 >> 1;
         ConcurrentNavigableMap.putIfAbsent(var10006, Boolean.valueOf((3 >> 1 != 0)));
      }
   }

   public void member_0565(ChunkPos var1, boolean var2) {
      GlobalsImpl5 var6 = this;
      AutoCloseableImpl.Rusherhack$42();
      LinkedHashSet var10001 = var6.C_0450;
      Iterator var13 = LinkedHashSet.iterator();
      LinkedHashSet var5 = var10001;

      while (Iterator.hasNext()) {
         IChunkProcessor$Processee var7 = (IChunkProcessor$Processee)Iterator.next();
         if (var5 == null || IChunkProcessor$Processee.isActive()) {
            boolean var12 = var2;
            IChunkProcessor$Processee.process(var1, var12);
            if (var5 == null) {
               break;
            }
         }
      }
   }

   public static double Module_646CB5(ChunkPos var0) {
      int[] var3 = AutoCloseableImpl.Rusherhack$42();
      if (Globals.mc.player == null) {
         return 0.0;
      }

      double var10002 = ChunkPos.getMinBlockX();
      return LocalPlayer.h(LocalPlayer.dR(), (double)var0, ChunkPos.getMinBlockZ());
   }

   @Subscribe
   private void RusherhackImpl4(EventChunk$Unload var1) {
      ConcurrentNavigableMap.remove(EventChunk.getChunkPos());
   }

   @Subscribe(stage = Stage.POST)
   private void member_0132(EventRender2D var1) {
      int[] var4 = AutoCloseableImpl.Rusherhack$42();
      GlobalsImpl5 var11 = this;
      if (var4 != null) {
         if (Globals.mc.level != null && Globals.mc.player != null) {
            ConcurrentNavigableMap var10000 = 0;
            boolean var10002 = true;
            int var10 = 0;

            while (var10000 < var11.Module_646CB5.length) {
               GlobalsImpl5 var10001;
               label84: {
                  var10000 = var11.member_00E7;
                  var10001 = ConcurrentNavigableMap.isEmpty();
                  if (var4 != null) {
                     if (var10001 != false) {
                        return;
                     }

                     var10001 = var11;
                     if (var4 == null) {
                        break label84;
                     }

                     Q();
                  }

                  if (var10001 == false) {
                     return;
                  }

                  var10001 = var11;
               }

               label66: {
                  if (var4 != null && var10001.Module_646CB5[var10] != null) {
                     Future var12 = var11.Module_646CB5[var10];
                     if (var4 != null) {
                        if (var12 == null) {
                           break label66;
                        }

                        Future var13 = var11.Module_646CB5[var10];
                     }

                     var10002 = Future.isDone();
                     if (var4 == null) {
                        continue;
                     }

                     if (!var10002) {
                        break label66;
                     }
                  }

                  Entry var5 = ConcurrentNavigableMap.pollFirstEntry();
                  ChunkPos var6 = (ChunkPos)Entry.getKey();
                  Entry var9 = var5;
                  ChunkPos var8 = var6;
                  GlobalsImpl5 var7 = var11;
                  var11.Module_646CB5[var10] = RusherhackImpl43.ListHudElementImpl4(() -> var7.lambda$onTick$0(var8, var9));
               }

               var10++;
            }

            return;
         }

         ConcurrentNavigableMap.clear();
      }
   }

   @Override
   public void registerProcessee(IChunkProcessor$Processee var1) {
      IChunkProcessor$Processee var2 = var1;
      LinkedHashSet.add(var2);
   }

   public GlobalsImpl5() {
      this.member_00E7 = new ConcurrentSkipListMap<>(Comparator.comparing(GlobalsImpl5::Module_646CB5));
      boolean var10003 = true;
      Future[] var10001 = new Future[4];
      var10003 = true;
      this.Module_646CB5 = var10001;
      EventBus.subscribe(this);
   }

   private static boolean[] member_0123(Predicate<BlockState> var0, Palette<BlockState> var1) {
      int[] var4 = AutoCloseableImpl.Rusherhack$42();
      Predicate var5 = var0;
      BlockState[] var10;
      BlockState[] var10000 = var10 = member_03F0(var1);
      if (var4 != null) {
         if (var10000 == null) {
            return member_049A(var5);
         }

         var10000 = var10;
      }

      int var7;
      boolean[] var11 = new boolean[var7 = var10000.length];
      boolean var10002 = true;
      boolean[] var6 = var11;
      boolean[] var12 = (boolean[])(2 & 5);
      var10002 = true;
      boolean[] var9 = var12;

      while (true) {
         if (!(var12 < var7)) {
            var12 = var6;
            break;
         }

         BlockState var8 = var10[var9];
         var12 = var6;
         if (var4 == null) {
            break;
         }

         boolean[] var10001 = var9;
         boolean var10003 = Predicate.test(var8);
         var9++;
         var10001[var5] = var10003;
      }

      return var12;
   }

   @Subscribe(stage = Stage.POST)
   private void ModuleCommand$6(EventPacket$Receive var1) {
      Object var10001;
      label28: {
         int[] var4 = AutoCloseableImpl.Rusherhack$42();
         Packet var6;
         var10001 = (var6 = EventPacket.getPacket()) instanceof ClientboundBlockUpdatePacket;
         if (var4 != null) {
            if (var10001 != 0) {
               BlockPos var8 = ClientboundBlockUpdatePacket.getPos();
               ChunkPos var10003 = new ChunkPos(var8);
               int var10006 = 5 >> 2;
               ConcurrentNavigableMap.put(var10003, Boolean.valueOf((5 >> 2 != 0)));
               return;
            }

            var10001 = var1;
            Packet var10002 = var6 = EventPacket.getPacket();
            if (var4 == null) {
               break label28;
            }

            boolean var9 = var10002 instanceof ClientboundSectionBlocksUpdatePacket;
         }

         if (var10001 == 0) {
            return;
         }

         var10001 = var6;
      }

      var var7 = (ClientboundSectionBlocksUpdatePacket & IMixinClientboundSectionBlocksUpdatePacket)var10001;
      IMixinClientboundSectionBlocksUpdatePacket.getSectionPos();
      ChunkPos var10004 = SectionPos.chunk();
      int var10007 = 5 >> 2;
      ConcurrentNavigableMap.put(var10004, Boolean.valueOf((5 >> 2 != 0)));
   }

   public boolean Q() {
      GlobalsImpl5 var4 = this;
      AutoCloseableImpl.Rusherhack$42();
      LinkedHashSet var10001 = var4.C_0450;
      Iterator var5 = LinkedHashSet.iterator();
      LinkedHashSet var3 = var10001;

      while (Iterator.hasNext()) {
         IChunkProcessor$Processee var10003 = (IChunkProcessor$Processee)Iterator.next();
         int var10004 = IChunkProcessor$Processee.isActive();

         while (var10004 != 0) {
            var10004 = 4 ^ 5;
            int var10006 = 4 ^ 5;
            if (var3 != null) {
               return (var10004 != 0);
            }
         }
      }

      boolean var6 = true;
      return false;
   }

   @Subscribe
   private void method_0461(EventChunk$Load var1) {
      AutoCloseableImpl.Rusherhack$42();
      ChunkPos var10003 = EventChunk.getChunkPos();
      int var10004 = 2 & 5;
      boolean var10006 = true;
      ConcurrentNavigableMap.put(var10003, Boolean.valueOf((var10004 != 0)));
      var10006 = true;
      Object var7 = -1;
      EventChunk$Load var4 = var1;
      Object var10002 = var7;

      while (true) {
         boolean var10005 = true;
         if (var10002 > 1) {
            return;
         }

         var10002 = -1;
         boolean var12 = true;
         int var6 = -1;

         while (true) {
            var10005 = true;
            if (var10002 > 1) {
               var10002 = ++var7;
               break;
            }

            var10002 = var1;
            int var10 = EventChunk.getChunkPos().x + var7;
            int var8 = EventChunk.getChunkPos().z + var6;
            ChunkPos var9 = new ChunkPos(var10, var8);
            var10005 = ConcurrentNavigableMap.containsKey(var9);
            if (var4 == null) {
               break;
            }

            if (!var10005 || var4 == null) {
               ClientLevel.j();
               LevelChunk var11;
               if (var4 == null || (var11 = ClientChunkCache.getChunkNow(var10, var8)) != null) {
                  boolean var10008 = LevelChunk.isEmpty();
                  if (var4 == null) {
                     continue;
                  }

                  if (!var10008) {
                     int var10012 = 4 ^ 5;
                     ConcurrentNavigableMap.put(var9, true ^ true);
                  }
               }
            }

            var6++;
         }
      }
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
