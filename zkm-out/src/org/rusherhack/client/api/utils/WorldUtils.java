package org.rusherhack.client.api.utils;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.function.Predicate;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.Vec3i;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.level.entity.LevelEntityGetter;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos.MutableBlockPos;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.world.IMixinClientChunkCache;
import org.rusherhack.client.api.accessors.world.IMixinLevel;

public final class WorldUtils implements Globals {
   public static List<Entity> getEntities() {
      return getEntities((Predicate<Entity>)null);
   }

   public static boolean isRaining() {
      String var2 = ItemUtils.member_04AF();
      if (IMixinLevel.getRainLevel() > 0.2) {
         int var3 = 4 ^ 5;
         return true ^ true;
      } else {
         boolean var10003 = true;
         return false;
      }
   }

   public static List<Entity> getEntitiesSorted() {
      return getEntitiesSorted(Minecraft.getCameraEntity());
   }

   public static List<BlockPos> getCircle(Vec3i var0, float var1) {
      float var12 = var1;
      Vec3i var14 = var0;
      ArrayList var9 = new ArrayList();
      String var15 = ItemUtils.member_04AF();
      int var13 = Mth.d(var12);
      String var4 = var15;
      int var6 = Vec3i.getX();
      int var7 = Vec3i.getZ();
      int var8;
      int var10002 = var8 = var6 - var13;

      label36:
      while (true) {
         int var10003 = var6 + var13;

         label33:
         while (var10002 <= var10003) {
            int var5;
            var10002 = var5 = var7 - var13;

            while (var10002 <= var7 + var13) {
               int var10 = Mth.i(var6 - var8);
               int var11 = Mth.i(var7 - var5);
               var10002 = var10 + var11;
               if (var4 == null) {
                  var10003 = Mth.i(var13);
                  if (var4 != null) {
                     continue label33;
                  }

                  if (var10002 <= var10003) {
                     BlockPos var16 = new BlockPos();
                     this((int)var14, Vec3i.getY(), var5);
                     List.add(var16);
                  }

                  var10002 = ++var5;
               }
            }

            var10002 = ++var8;
            continue label36;
         }

         return var9;
      }
   }

   public static List<Entity> getEntitiesSorted(Entity var0, Predicate<Entity> var1) {
      Predicate var3 = var1;
      Entity var5 = var0;
      List var4 = getEntities(var3);
      Entity var2 = var5;
      List.sort(Comparator.comparingDouble(var1x -> lambda$getEntitiesSorted$0(var2, (Entity)var1x)));
      return var4;
   }

   public static boolean checkCollision(BlockPos var0) {
      VoxelShape var10001 = Shapes.block();
      Object var7 = null;
      VoxelShape var8 = var10001;
      return checkCollision(var0, var8, (Predicate<Entity>)var7);
   }

   public static List<LevelChunk> getChunks() {
      String var10000 = ItemUtils.member_04AF();
      ArrayList var3 = new ArrayList();
      String var2 = var10000;
      if (var2 != null || Globals.mc.level != null) {
         IMixinClientChunkCache var10001 = (IMixinClientChunkCache)ClientLevel.j();
         AtomicReferenceArray var4 = IMixinClientChunkCache.getStorage().chunks;
         int var10002 = 3 ^ 3;
         boolean var10004 = true;

         for (int var5 = var10002; var4 < AtomicReferenceArray.length(); var5++) {
            LevelChunk var6;
            if ((var6 = (LevelChunk)AtomicReferenceArray.get(var5)) != null) {
               List.add(var6);
            }
         }
      }

      return var3;
   }

   public static List<Entity> getEntitiesSorted(Entity var0) {
      Object var7 = null;
      return getEntitiesSorted(var0, (Predicate<Entity>)var7);
   }

   public static int getMaxY() {
      return ClientLevel.getMaxY();
   }

   public static boolean checkCollision(BlockPos var0, VoxelShape var1, Predicate<Entity> var2) {
      String var5 = ItemUtils.member_04AF();
      BlockPos var6 = var0;
      if (var5 == null) {
         if (VoxelShape.isEmpty()) {
            int var17 = 5 >> 2;
            return (5 >> 2 != 0);
         }

         double var10003 = BlockPos.getX();
         VoxelShape.move(BlockPos.getY(), (double)var6, BlockPos.getZ());
      }

      var1 = var1;
      Object var10001 = null;
      AABB var12 = VoxelShape.bounds();
      ClientLevel.getEntities((Entity)var1, var12);
      Iterator var15 = List.iterator();

      label80:
      while (true) {
         Iterator var10004 = Iterator.hasNext();

         while (var10004 != false) {
            var10004 = var15;
            Entity var7 = (Entity)Iterator.next();
            boolean var10006 = Entity.isRemoved();
            if (var5 != null) {
               return var10006;
            }

            if (var5 == null) {
               if (var10006) {
                  continue label80;
               }

               var10006 = var7.blocksBuilding;
            }

            if (!var10006) {
               continue label80;
            }

            VoxelShape var10007;
            label87: {
               if (var5 != null || var2 != null) {
                  var10007 = Predicate.test(var7);
                  if (var5 != null) {
                     break label87;
                  }

                  if (var10007 == false) {
                     continue label80;
                  }
               }

               var10007 = var1;
               VoxelShape var10009 = Shapes.create(Entity.getBoundingBox());
               BooleanOp var13 = BooleanOp.AND;
               VoxelShape var14 = var10009;
               Shapes.c((VoxelShape)var7, var14, var13);
            }

            if (var10007 == false) {
               continue label80;
            }

            int var18 = 3 ^ 3;
            boolean var19 = true;
            if (var5 == null) {
               return (var18 != 0);
            }
         }

         return true;
      }
   }

   public static int getMinY() {
      return ClientLevel.getMinY();
   }

   public static boolean isThundering() {
      String var2 = ItemUtils.member_04AF();
      ClientLevel.dimensionType();
      boolean var10002 = DimensionType.hasSkyLight();
      if (var2 == null) {
         label38:
         if (var10002) {
            ClientLevel.dimensionType();
            IMixinLevel var10004 = DimensionType.hasCeiling();
            if (var2 == null) {
               if (var10004 != false) {
                  break label38;
               }

               var10004 = (IMixinLevel)Globals.mc.level;
               IMixinLevel.getThunderLevel();
               double var6;
               int var10006 = (var6 = (IMixinLevel)Globals.mc.level * IMixinLevel.getRainLevel() - 0.9) == 0.0 ? 0 : (var6 < 0.0 ? -1 : 1);
            }

            if (var2 == null) {
               if (var10004 > 0) {
                  int var5 = 4 ^ 5;
                  return true ^ true;
               }

               var10004 = false;
               boolean var4 = true;
            }

            return (boolean)var10004;
         }

         var10002 = false;
         boolean var3 = true;
      }

      return var10002;
   }

   public static List<Entity> getEntities(Predicate<Entity> var0) {
      String var3 = ItemUtils.member_04AF();
      Predicate var5 = var0;
      if (Globals.mc.level == null) {
         return new ArrayList<>();
      }

      ArrayList var4 = new ArrayList();
      IMixinLevel.getEntities();
      LevelEntityGetter.getAll();
      Iterator var7 = Iterable.iterator();

      while (Iterator.hasNext()) {
         Entity var6;
         if ((var6 = (Entity)Iterator.next()) != null) {
            label54: {
               if (var3 != null || var5 != null) {
                  boolean var10006 = Predicate.test(var6);
                  if (var3 != null) {
                     break label54;
                  }

                  if (!var10006) {
                     continue;
                  }
               }

               List.add(var6);
            }

            if (var3 != null) {
               break;
            }
         }
      }

      return var4;
   }

   public static List<BlockEntity> getBlockEntities(boolean var0) {
      boolean var4 = var0;
      ArrayList var8 = new ArrayList();
      ItemUtils.member_04AF();
      List var10001 = getChunks();
      Iterator var5 = List.iterator();
      List var3 = var10001;

      while (Iterator.hasNext()) {
         LevelChunk var10003 = (LevelChunk)Iterator.next();
         LevelChunk.getBlockEntities();
         Map.entrySet();
         Set.iterator();

         while (Iterator.hasNext()) {
            Entry var7 = (Entry)Iterator.next();
            List.add((BlockEntity)Entry.getValue());
            if (var3 == null && var3 != null) {
               break;
            }
         }
      }

      if (var4) {
         List.sort(Comparator.comparingDouble(var0x -> {
            BlockEntity.getBlockPos();
            BlockPos.getCenter();
            Minecraft.getCameraEntity();
            return Vec3.distanceTo(Entity.position());
         }));
      }

      return var8;
   }

   public static List<BlockPos> getSphere(Vec3i var0, float var1) {
      float var10 = var1;
      Vec3i var11 = var0;
      Object var8 = null;
      float var9 = var10;
      return getSphere(var11, var9, (Predicate<BlockPos>)var8);
   }

   public static BlockPos getBlockPos(Vec3 var0) {
      return new BlockPos(Mth.floor(var0.x), Mth.floor(var0.y), Mth.floor(var0.z));
   }

   public static boolean isReplaceble(BlockPos var0) {
      ClientLevel.getBlockState(var0);
      return BlockState.canBeReplaced();
   }

   public static List<BlockPos> getSphere(Vec3i var0, float var1, Predicate<BlockPos> var2) {
      float var19 = var1;
      String var10000 = ItemUtils.member_04AF();
      ArrayList var15 = new ArrayList();
      String var5 = var10000;
      int var20 = Mth.d(var19);
      int var7 = Vec3i.getX();
      int var8 = Vec3i.getY();
      int var9 = Vec3i.getZ();
      Object var10 = Math.max(var8 - var20, getMinY());
      int var11 = Math.min(var8 + var20, getMaxY());
      class_2339 var12 = new class_2339();
      Object var13;
      Object var10003 = var13 = var7 - var20;

      label74:
      while (true) {
         Object var10004 = var7 + var20;

         label71:
         while (var10003 <= var10004) {
            Object var14;
            var10003 = var14 = var9 - var20;

            label69:
            while (true) {
               var10004 = var9 + var20;

               label66:
               while (var10003 <= var10004) {
                  var10003 = var10;
                  var10004 = var10;
                  if (var5 != null) {
                     continue label71;
                  }

                  Object var6 = var10;

                  while (var10003 <= var11) {
                     int var16 = Mth.i(var7 - var13);
                     int var17 = Mth.i(var8 - var6);
                     int var18 = Mth.i(var9 - var14);
                     var10003 = var16 + var17 + var18;
                     if (var5 == null) {
                        var10004 = Mth.i(var20);
                        if (var5 != null) {
                           continue label66;
                        }

                        label59:
                        if (var10003 <= var10004) {
                           var10003 = var2;
                           class_2339.d((int)var13, (int)var6, (int)var14);
                           if (var5 != null || var12 != null) {
                              boolean var10005 = Predicate.test(var12);
                              if (var5 != null) {
                                 continue;
                              }

                              if (!var10005) {
                                 break label59;
                              }
                           }

                           List.add(class_2339.immutable());
                        }

                        var10003 = ++var6;
                     }
                  }

                  var10003 = ++var14;
                  continue label69;
               }

               var10003 = ++var13;
               continue label74;
            }
         }

         return var15;
      }
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
