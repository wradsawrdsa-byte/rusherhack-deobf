package org.rusherhack.client.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.client.multiplayer.ClientLevel;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.system.IChunkProcessor$Processee;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;

public final class Rusherhack$70 implements IChunkProcessor$Processee {
   private static final Map d = new HashMap(13);

   private Pair<BlockPos, BlockPos> C_0239(BlockPos var1) {
      String var4 = field_0370.member_0547();
      if (var4 != null) {
         var1 = var1;
         ClientLevel.getBlockState(var1);
         BlockPos var15 = var1;
         BlockState.g(Globals.mc.level, var15);
         if (!VoxelShape.isEmpty()) {
            return null;
         }
      }

      BlockPos var7;
      int var8;
      BlockPos var9;
      int var22;
      int var10008;
      var9 = BlockPos.d();
      var7 = BlockPos.e();
      BlockState var6 = ClientLevel.getBlockState(var9);
      ClientLevel.getBlockState(var7);
      BlockPos var16 = var9;
      BlockState.g(Globals.mc.level, var16);
      var22 = VoxelShape.isEmpty();
      BlockPos var17 = var7;
      BlockState.g(Globals.mc.level, var17);
      var8 = VoxelShape.isEmpty();
      var10008 = var22;
      label97:
      if (var4 != null) {
         if (var22 == 0) {
            var10008 = var8;
            if (var4 == null) {
               break label97;
            }

            if (var8 == 0) {
               return null;
            }
         }

         var10008 = var8;
      }

      label90: {
         label89:
         if (var4 != null) {
            if (var10008 != 0) {
               var10008 = var22;
               if (var4 == null) {
                  break label89;
               }

               if (var22 != 0) {
                  var10008 = 4 ^ 5;
                  int var10010 = 4 ^ 5;
                  break label90;
               }
            }

            var10008 = 0;
         }

         boolean var24 = true;
      }

      BlockPos var10;
      label101: {
         int var20 = var10008;
         var10008 = var20;
         if (var4 != null) {
            if (var20 != 0) {
               var21 = var9;
               var10 = var7;
               break label101;
            }

            var10008 = var22;
         }

         var21 = var10008 != 0 ? var9 : var1;
         var10 = var8 != 0 ? var7 : var1;
      }

      ClientLevel.getBlockState(BlockPos.d());
      BlockPos var18 = BlockPos.d();
      BlockState.g((BlockGetter)var21, var18);
      ClientLevel var10013 = VoxelShape.isEmpty();
      if (var4 != null) {
         if (var10013 != false) {
            return null;
         }

         var10013 = Globals.mc.level;
         ClientLevel.getBlockState(BlockPos.e());
         BlockPos var19 = BlockPos.e();
         BlockState.g((BlockGetter)var10, var19);
         VoxelShape.isEmpty();
      }

      return var10013 == false ? new Pair<>(var21, var10) : null;
   }

   private int C_03F3(BlockPos var1, BlockPos var2) {
      String var5;
      Object var6;
      Object var10005;
      var19 = var2;
      String var10000 = field_0370.member_0547();
      Object var10001 = 3 & 4;
      boolean var10003 = true;
      var6 = var10001;
      var5 = var10000;
      ClientLevel.getBlockState(BlockPos.f());
      BlockPos var11 = BlockPos.f();
      BlockState.g((BlockGetter)var1, var11);
      var10005 = VoxelShape.isEmpty();
      label83:
      if (var5 != null) {
         if (var10005 == 0) {
            var10005 = Globals.mc.level;
            ClientLevel.getBlockState(BlockPos.f());
            BlockPos var12 = BlockPos.f();
            BlockState.g((BlockGetter)var19, var12);
            boolean var10010 = VoxelShape.isEmpty();
            if (var5 == null) {
               break label83;
            }

            if (!var10010) {
               var6++;
            }
         }

         var10005 = Globals.mc.level;
         ClientLevel.getBlockState(BlockPos.i());
         BlockPos var13 = BlockPos.i();
         BlockState.g((BlockGetter)var1, var13);
         VoxelShape.isEmpty();
      }

      label76:
      if (var5 != null) {
         if (var10005 == 0) {
            var10005 = Globals.mc.level;
            ClientLevel.getBlockState(BlockPos.i());
            BlockPos var14 = BlockPos.i();
            BlockState.g((BlockGetter)var19, var14);
            boolean var20 = VoxelShape.isEmpty();
            if (var5 == null) {
               break label76;
            }

            if (!var20) {
               var6++;
            }
         }

         var10005 = Globals.mc.level;
         ClientLevel.getBlockState(BlockPos.g());
         BlockPos var15 = BlockPos.g();
         BlockState.g((BlockGetter)var1, var15);
         VoxelShape.isEmpty();
      }

      label69:
      if (var5 != null) {
         if (var10005 == 0) {
            var10005 = Globals.mc.level;
            ClientLevel.getBlockState(BlockPos.g());
            BlockPos var16 = BlockPos.g();
            BlockState.g((BlockGetter)var19, var16);
            boolean var21 = VoxelShape.isEmpty();
            if (var5 == null) {
               break label69;
            }

            if (!var21) {
               var6++;
            }
         }

         var10005 = Globals.mc.level;
         ClientLevel.getBlockState(BlockPos.h());
         BlockPos var17 = BlockPos.h();
         BlockState.g((BlockGetter)var1, var17);
         VoxelShape.isEmpty();
      }

      if (var5 != null) {
         if (var10005 == 0) {
            var10005 = Globals.mc.level;
            ClientLevel.getBlockState(BlockPos.h());
            BlockPos var18 = BlockPos.h();
            BlockState.g((BlockGetter)var19, var18);
            boolean var22 = VoxelShape.isEmpty();
            if (var5 == null) {
               return (int)var10005;
            }

            if (!var22) {
               var6++;
            }
         }

         var10005 = (I)var6;
      }

      return (int)var10005;
   }

   @Override
   public void process(ChunkPos var1, boolean var2) {
      String var5 = field_0370.member_0547();
      Rusherhack$70 var6 = this;
      LevelChunk var40 = ClientLevel.d(var1.x, var1.z);
      if (!LevelChunk.isEmpty()) {
         ArrayList var16 = new ArrayList();
         ArrayList var7 = new ArrayList();
         int var8 = LevelChunk.getMinY();
         int var10003 = 5 >> 3;
         boolean var10005 = true;
         int var9 = var10003;

         int var10013;
         label350:
         while (true) {
            LevelChunk var10004 = var40;
            LevelChunkSection var53 = LevelChunk.getSections().length;

            label348:
            while (var10004 < var53) {
               var10004 = var40;
               LevelChunkSection var10;
               var53 = var10 = LevelChunk.getSections()[var9];
               if (var5 == null) {
                  break label350;
               }

               label355: {
                  if (var5 != null) {
                     if (var53 == null) {
                        break label355;
                     }

                     var53 = var10;
                  }

                  int var10006 = LevelChunkSection.hasOnlyAir();
                  if (var5 != null) {
                     if (var10006 != 0 && var5 != null) {
                        break label355;
                     }

                     boolean var10010 = true;
                     var10006 = var8 + var9 * 16;
                  }

                  int var11 = var10006;
                  var10006 = 3 & 4;
                  int var10008 = 1;
                  Object var12 = var10006;

                  label333:
                  while (true) {
                     Object var10007 = 16;
                     int var10009 = 1;

                     while (true) {
                        if (var10006 >= var10007) {
                           break label333;
                        }

                        var10006 = 5 >> 3;
                        var10008 = true;
                        if (var5 == null) {
                           continue label348;
                        }

                        Object var13 = var10006;

                        while (true) {
                           var10009 = true;
                           if (var10006 >= 16) {
                              var10006 = (int)(++var12);
                              continue label333;
                           }

                           ArrayList var14 = new ArrayList();
                           var10006 = 2 & 5;
                           var10008 = true;
                           var10007 = var10006;
                           if (var5 == null) {
                              break;
                           }

                           Object var15 = var10006;

                           label325:
                           while (true) {
                              while (true) {
                                 var10009 = true;
                                 if (var10006 >= 16) {
                                    var10006 = (int)var14;
                                    ArrayList.size();
                                    break label325;
                                 }

                                 boolean var10011 = true;
                                 var10008 = var1.x * 16 + var12;
                                 var10009 = var11 + var15;
                                 var10013 = 1;
                                 BlockPos var38 = new BlockPos(var10008, var10009, var1.z * 16 + var13);
                                 var10006 = (int)field_01D1.member_01CA.Render$23;
                                 var10007 = (Boolean)Setting.getValue();
                                 var10008 = Boolean.booleanValue();
                                 if (var5 == null) {
                                    break label325;
                                 }

                                 label285: {
                                    label360: {
                                       if (var5 != null) {
                                          if (var10008 == 0) {
                                             break label360;
                                          }

                                          var10008 = (int)Globals.mc.level;
                                          ClientLevel.getBlockState(var38);
                                          BlockPos var30 = var38;
                                          BlockState.g(Globals.mc.level, var30);
                                          VoxelShape.isEmpty();
                                       }

                                       if (var5 != null) {
                                          if (var10008 == 0) {
                                             break label360;
                                          }

                                          var10008 = (int)Globals.mc.level;
                                          ClientLevel.getBlockState(BlockPos.d());
                                          BlockPos var31 = BlockPos.d();
                                          BlockState.g((BlockGetter)var38, var31);
                                          VoxelShape.isEmpty();
                                       }

                                       if (var5 != null) {
                                          if (var10008 == 0) {
                                             break label360;
                                          }

                                          var10008 = (int)var6;
                                          var64 = var38;
                                          BlockPos var68 = BlockPos.d();
                                          if (var5 == null) {
                                             break label285;
                                          }

                                          BlockPos var32 = var38;
                                          C_03F3(var68, var32);
                                       }

                                       var10011 = true;
                                       if (var10008 == 4) {
                                          ArrayList.add(var38);
                                       }
                                    }

                                    var64 = var38;
                                 }

                                 Pair var17;
                                 Pair var65 = var17 = C_04A7(var64);
                                 if (var5 != null) {
                                    if (var65 == null && var5 != null) {
                                       break;
                                    }

                                    var65 = var17;
                                    Pair.getA();
                                 }

                                 BlockPos var18 = (BlockPos)var65;
                                 BlockPos var19 = (BlockPos)Pair.getB();
                                 BlockPos.getY();
                                 int var10012 = Math.abs(var19 - BlockPos.getY());
                                 var10013 = 5 >> 2;
                                 int var10015 = 5 >> 2;
                                 if (var5 != null) {
                                    if (var10012 > var10013) {
                                       int var10014 = 2 ^ 3;
                                    } else {
                                       boolean var74 = false;
                                       boolean var76 = true;
                                    }
                                 }

                                 BlockPos var33 = var19;
                                 Object var77 = C_03F3(var18, var33);
                                 int var79 = 2;
                                 int var10016 = 1;
                                 if (var5 != null) {
                                    if (var77 != 2 && var5 != null) {
                                       break;
                                    }

                                    var77 = false;
                                    boolean var84 = true;
                                    var77 = 2 & 5;
                                    boolean var80 = true;
                                 }

                                 Object var20 = var77;
                                 var79 = 3 >> 2;
                                 var10016 = true;
                                 int var34 = var79;
                                 BlockPos[] var21;
                                 int var22 = (var21 = org.rusherhack.client.GlobalsImpl3.member_0231(var19, (var34 != 0))).length;
                                 var10013 = 3 & 4;
                                 boolean var85 = true;
                                 Object var23 = var10013;

                                 while (var10013 < var22) {
                                    BlockPos var24 = var21[var23];
                                    var10013 = (int)var6;
                                    Pair var51;
                                    Pair var82 = var51 = C_04A7(var24);
                                    if (var5 == null) {
                                       break label350;
                                    }

                                    label363: {
                                       if (var5 != null) {
                                          if (var82 == null && var5 != null) {
                                             break label363;
                                          }

                                          var82 = var51;
                                          Pair.getA();
                                       }

                                       BlockPos var25 = (BlockPos)var82;
                                       var24 = (BlockPos)Pair.getB();
                                       BlockPos var35 = var24;
                                       var10016 = C_03F3(var25, var35);
                                       if (var5 == null) {
                                          continue;
                                       }

                                       boolean var10019 = true;
                                       if (var10016 == 2) {
                                          var20++;
                                       }
                                    }

                                    var23++;
                                 }

                                 var10013 = (int)var20;
                                 if (var5 != null) {
                                    boolean var88 = true;
                                    if (var20 >= 2) {
                                       ArrayList.add(var19);
                                    }
                                    break;
                                 }
                              }

                              var15 += 2;
                              var10013 = (int)var15;
                           }

                           if (var5 != null) {
                              Integer var69 = (Integer)Setting.getValue();
                              int var72 = Integer.intValue();
                              var10013 = 1;
                              boolean var83 = true;
                              if (var69 >= var72 / 2) {
                                 ArrayList.addAll(var14);
                              }

                              var13++;
                           }
                        }
                     }
                  }
               }

               var9++;
               continue label350;
            }

            Setting.getValue();
            break;
         }

         int var55 = var9 = Integer.intValue();
         int var66 = 1;
         int var42 = var55 / 2;
         ArrayList var43 = new ArrayList();
         Iterator var44 = ArrayList.iterator();

         while (true) {
            if (Iterator.hasNext()) {
               BlockPos var46 = (BlockPos)Iterator.next();
               var66 = 3 ^ 3;
               boolean var73 = true;
               int var48 = var66;
               Iterator var70 = ArrayList.iterator();
               if (var5 == null) {
                  break;
               }

               Iterator var50 = var70;

               label237:
               while (true) {
                  while (true) {
                     while (true) {
                        while (true) {
                           if (!Iterator.hasNext()) {
                              break label237;
                           }

                           var39 = (BlockPos)Iterator.next();
                           var10013 = BlockPos.equals(var39);
                           if (var5 == null) {
                              break label237;
                           }

                           if (var5 == null) {
                              break;
                           }

                           if (var10013 == 0) {
                              var10013 = (int)var43;
                              List.contains(var39);
                              break;
                           }

                           var10013 = (int)var50;
                        }

                        if (var5 == null) {
                           break;
                        }

                        if (var10013 == 0) {
                           var10013 = (int)var39;
                           BlockPos.getY();
                           Math.abs(var46 - BlockPos.getY());
                           break;
                        }

                        var10013 = (int)var50;
                     }

                     if (var5 == null) {
                        break;
                     }

                     if (var10013 <= var9) {
                        var10013 = (int)(new BlockPos());
                        BlockPos.getX();
                        this(BlockPos.getY(), (int)var39, BlockPos.getZ());
                        BlockPos.distManhattan(var46);
                        break;
                     }

                     var10013 = (int)var50;
                  }

                  double var90;
                  var10013 = (var90 = (double)var10013 - var9) == 0.0 ? 0 : (var90 < 0.0 ? -1 : 1);
                  if (var10013 <= 0) {
                     var48++;
                     var10013 = (int)var5;
                     if (var5 == null) {
                        break;
                     }
                  }
               }

               if (var5 != null) {
                  if (var10013 >= var9) {
                     continue;
                  }

                  List.add(var46);
               }

               var10013 = (int)var5;
               if (var5 != null) {
                  continue;
               }
            }

            ArrayList.removeAll(var43);
            ArrayList.addAll(var7);
            int var36 = 5 >> 2;
            field_01D1.member_01CA.Module_BFD738 = (var36 != 0);
            ChunkPos var37 = var1;
            List.removeIf(var1x -> lambda$process$0(var37, (BlockPos)var1x));
            List.addAll(var16);
            Setting.getValue();
            break;
         }

         if (C_045C.equals(C_045C.QUADS)) {
            org.rusherhack.client.impl.render.RenderImpl3 var45 = new org.rusherhack.client.impl.render.RenderImpl3();
            Iterator var47 = ArrayList.iterator();

            do {
               if (!Iterator.hasNext()) {
                  org.rusherhack.client.impl.render.RenderImpl3.member_04AC();
                  HashMap.put(var1, var45);
                  break;
               }

               BlockPos var49 = (BlockPos)Iterator.next();
               double var89 = 0.0;
               Shapes.box(0.0, 0.0, 0.0, 1.0, 1.0, 1.0);
               AABB var10022 = VoxelShape.bounds();
               org.rusherhack.client.impl.render.RenderImpl3.method_022F(AABB.a(var49));
               Shapes.box((double)var10022, 0.0, 0.0, 1.0, 1.0, 1.0);
               VoxelShape.bounds();
               org.rusherhack.client.impl.render.RenderImpl3.method_022F(AABB.a(BlockPos.d()));
            } while (var5 != null);
         }
      }
   }

   private Pair<BlockPos, BlockPos> C_04A7(BlockPos var1) {
      String var4 = field_0370.member_0547();
      Rusherhack$70 var5 = this;
      Pair var6;
      Object var10001 = var6 = C_0239(var1);
      if (var4 != null) {
         if (var10001 != null) {
            return var6;
         }

         var10001 = var5;
         var6 = C_0239(BlockPos.d());
      }

      if (var4 != null) {
         if (var10001 != null) {
            return var6;
         }

         var10001 = var5;
         var6 = C_0239(BlockPos.e());
      }

      if (var4 != null) {
         if (var10001 != null) {
            return var6;
         }

         var10001 = var5;
         boolean var10005 = true;
         var6 = C_0239(BlockPos.b(2));
      }

      if (var4 != null) {
         if (var10001 != null) {
            return var6;
         }

         var10001 = var5;
         boolean var7 = true;
         C_0239(BlockPos.c(2));
      }

      return (Pair<BlockPos, BlockPos>)var10001;
   }

   @Override
   public boolean isActive() {
      String var3 = field_0370.member_0547();
      if (var3 == null || field_01D1.member_01CA != null) {
         boolean var10001 = ToggleableModule.isToggled();
         if (var3 == null) {
            return var10001;
         }

         if (var10001) {
            BooleanSetting var5 = field_01D1.member_01CA.C_022A;
            Boolean var10002 = (Boolean)Setting.getValue();
            boolean var10003 = Boolean.booleanValue();
            if (var3 == null) {
               return (boolean)var5;
            }

            if (var10003) {
               int var10005 = 5 >> 2;
               return (5 >> 2 != 0);
            }
         }
      }

      boolean var4 = true;
      return false;
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
