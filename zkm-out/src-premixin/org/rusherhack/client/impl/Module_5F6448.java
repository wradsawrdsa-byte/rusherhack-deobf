package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.world.InteractionHand;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.HitResult.class_240;
import net.minecraft.world.level.ClipContext.class_242;
import net.minecraft.world.level.ClipContext.class_3960;
import org.rusherhack.client.B;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.entity.IMixinEntity;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.system.IRotationManager;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.api.utils.objects.PlayerInput$Builder;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.StringUtils;
import org.rusherhack.core.utils.Timer;

public final class Module_5F6448 extends ToggleableModule {
   private final Timer member_022B;
   private BlockPos Rusherhack$41;
   private final NumberSetting<Integer> member_00C5;
   private final NumberSetting<Integer> Rusherhack$54;
   private final BooleanSetting AbstractCommand$5;
   private final NumberSetting<Float> member_0397;
   private List<BlockPos> member_03D1;
   private final BooleanSetting Rusherhack$96;
   private final NumberSetting<Integer> C_04A8;
   private final BooleanSetting member_04DD;
   private final NumberSetting<Integer> C_0234;
   private EnumSetting<C_00ED> c;
   private BlockPos Rusherhack$57;
   private final BooleanSetting member_00C0;
   private final Timer oeaCommand;
   private BlockPos member_0391;
   private static final Map f = new HashMap(13);

   private List<BlockPos> method_0425() {
      Module_5F6448 var4 = this;
      ArrayList var12 = new ArrayList();
      int var10000 = 360;
      boolean var10002 = true;
      int var5 = (Integer)Setting.getValue() / Integer.intValue();
      float var18 = Math.round(LocalPlayer.getYRot() / var5) * var5;
      member_0190.C_02B0();
      IMixinEntity.invokeCalculateViewVector(0.0F, var18);
      Float var10007 = (Float)Setting.getValue();
      Vec3 var13 = Vec3.scale(Float.floatValue());
      Integer var10009 = (Integer)Setting.getValue();
      int[] var7 = C_0217(Integer.intValue());
      Integer var3 = var10009;
      BlockPos var8 = LocalPlayer.blockPosition();
      LocalPlayer.dR();
      double var28;
      int var10012 = (var28 = Math.abs(Globals.mc.player - Math.floor(LocalPlayer.dR())) - 0.2) == 0.0 ? 0 : (var28 < 0.0 ? -1 : 1);
      if (var3 != null) {
         if (var10012 > 0) {
            var8 = BlockPos.d();
         }

         int var10013 = 5 >> 3;
         boolean var10015 = true;
         var10012 = -var7[var10013];
      }

      int var9 = var10012;

      label110:
      while (true) {
         int var10016 = 3 & 5;
         NumberSetting var21 = var7[3 & 5];

         while (var10012 <= var21) {
            var10012 = 3 ^ 3;
            boolean var10014 = true;
            int var10 = var10012;

            while (true) {
               var21 = var4.C_0234;
               if ((Integer)Setting.getValue() >= Integer.intValue()) {
                  var9++;
                  continue label110;
               }

               int var23 = 5 >> 3;
               boolean var10017 = true;
               float var22 = (float)(-var7[var23]);
               var23 = -var7[var23];
               if (var3 == null) {
                  break;
               }

               int var11 = var23;

               while (true) {
                  var10016 = 5 >> 2;
                  int var10018 = 5 >> 2;
                  if (!(var22 <= var7[var10016])) {
                     var10++;
                     break;
                  }

                  if (var3 == null) {
                     break;
                  }

                  float var15;
                  var22 = var15 = 1.0F;

                  while (true) {
                     if (!((Float)Setting.getValue() <= Float.floatValue())) {
                        Integer var26 = (Integer)Setting.getValue();
                        var10018 = Integer.intValue();
                        break;
                     }

                     Vec3 var6 = B.member_0243(var18, var15);
                     BlockPos var14 = BlockPos.method_10069((int)var6.x + var9, (int)var6.y + var10, (int)var6.z + var11);
                     var10018 = Module_0CA42A(var14);
                     if (var3 == null) {
                        break;
                     }

                     if (var3 != null && var10018 != 0) {
                        List.add(var14);
                     }

                     var15++;
                  }

                  if (var3 != null) {
                     boolean var10021 = true;
                     if (var10018 > 4) {
                        LocalPlayer.position();
                        Vec3 var16 = Vec3.add(var9, var10, var11);
                        Vec3 var19 = Vec3.e(var13);
                        if (var3 == null) {
                           continue;
                        }

                        BlockHitResult var17 = org.rusherhack.client.GlobalsImpl11.C_03B6(
                           new ClipContext(var16, var19, class_3960.OUTLINE, class_242.NONE, Globals.mc.player)
                        );
                        if (BlockHitResult.getType() == class_240.BLOCK) {
                           boolean var10024 = Module_0CA42A(BlockHitResult.getBlockPos());
                           if (var3 == null) {
                              continue;
                           }

                           if (var10024) {
                              List.add(BlockHitResult.getBlockPos());
                           }
                        }
                     }

                     var11++;
                  }
               }
            }
         }

         List.stream();
         Stream.distinct();
         return Stream.collect(Collectors.toList());
      }
   }

   private boolean Module_0CA42A(BlockPos var1) {
      String[] var4 = member_0190.C_02B0();
      BlockState var13 = ClientLevel.getBlockState(var1);
      Block var6 = BlockState.getBlock();
      boolean var10003 = BlockState.isAir();
      if (var4 != null) {
         if (!var10003) {
            var10003 = var6 instanceof LiquidBlock;
            if (var4 == null) {
               return var10003;
            }

            label45:
            if (!var10003) {
               BlockPos var11 = var1;
               BlockState.f(Globals.mc.level, var11);
               BlockState var10005 = VoxelShape.isEmpty();
               if (var4 != null) {
                  if (var10005 != false) {
                     break label45;
                  }

                  var10005 = var13;
                  BlockPos var12 = var1;
                  float var16;
                  int var10006 = (var16 = BlockState.getDestroySpeed(Globals.mc.level, var12) - -1.0F) == 0.0F ? 0 : (var16 < 0.0F ? -1 : 1);
               }

               if (var4 != null) {
                  if (var10005 > 0) {
                     int var15 = 5 >> 2;
                     return (5 >> 2 != 0);
                  }

                  var10005 = false;
                  boolean var10007 = true;
               }

               return (boolean)var10005;
            }
         }

         var10003 = false;
         boolean var14 = true;
      }

      return var10003;
   }

   public static int[] C_0217(int var0) {
      int var4 = var0;
      member_0190.C_02B0();
      int var10004 = 1;
      var0 = var4 / 2;
      boolean var10003 = true;
      int var10000;
      if (var4 % 2 == 0) {
         var10000 = 3 & 5;
         int var10002 = 3 & 5;
      } else {
         var10000 = 0;
         boolean var8 = true;
      }

      int var5 = var10000;
      int var9 = 1;
      int[] var7 = new int[2];
      var9 = true;
      var9 = 3 >> 2;
      var10004 = true;
      if (var5 != 0) {
         var10004 = 4 ^ 5;
         int var10006 = 4 ^ 5;
      } else {
         var10004 = 0;
         boolean var15 = true;
      }

      var7[var9] = var0 - var10004;
      var10004 = 3 & 5;
      var7[3 & 5] = var0;
      return var7;
   }

   public Module_5F6448() {
      String[] var10000 = member_0190.C_02B0();
      super(StringUtils.$("%$\u0010>0$\n?\u0001="), org.rusherhack.client.impl.RusherhackImpl38.U("^SkIrGkO|GsJf\u0006kSqHzJl\u0006kNmIjAw\u0006}JpEtU"), ModuleCategory.WORLD);
      EnumSetting var8 = new EnumSetting<>(StringUtils.$(")>\u00004"), C_00ED.NORMAL);
      this.c = var8;
      String var10014 = org.rusherhack.client.impl.RusherhackImpl38.U("WCvAwR");
      int var10017 = 1;
      Integer var10015 = 2;
      int var10018 = 2 ^ 3;
      Integer var10016 = 2 ^ 3;
      boolean var10019 = true;
      this.C_0234 = new NumberSetting<>(var10014, var10015, var10016, 5);
      String var10013 = StringUtils.$("\u0006\r5\u00109");
      int var38 = 3 >> 1;
      Integer var32 = 3 >> 1;
      var10017 = 4 ^ 5;
      var10015 = 4 ^ 5;
      boolean var42 = true;
      this.C_04A8 = new NumberSetting<>(var10013, var32, var10015, 5);
      String var10012 = org.rusherhack.client.impl.RusherhackImpl38.U("^HxJzU");
      boolean var36 = true;
      Integer var30 = 4;
      boolean var39 = true;
      Integer var33 = 4;
      boolean var41 = true;
      this.member_00C5 = new NumberSetting<>(var10012, var30, var33, 24);
      this.member_0397 = new NumberSetting<>(StringUtils.$("\u0003\u0005?\u00034"), 4.5F, 1.0F, 4.5F);
      String var10010 = org.rusherhack.client.impl.RusherhackImpl38.U("bzJ~_");
      int var31 = 3 >> 1;
      Integer var10011 = 3 >> 1;
      int var27 = 2 & 5;
      boolean var34 = true;
      Integer var28 = var27;
      boolean var37 = true;
      this.Rusherhack$54 = new NumberSetting<>(var10010, var10011, var28, 20);
      String var10009 = StringUtils.$("\u0006\f8\b4)>\u00128\n6");
      int var29 = 2 ^ 3;
      this.Rusherhack$96 = new BooleanSetting(var10009, true ^ true);
      String var10008 = org.rusherhack.client.impl.RusherhackImpl38.U("MIkGkC");
      int var26 = 3 & 5;
      this.AbstractCommand$5 = new BooleanSetting(var10008, true & true);
      String var10007 = StringUtils.$("64\n5\u0001#");
      int var25 = 5 >> 2;
      this.member_04DD = new BooleanSetting(var10007, Boolean.valueOf((5 >> 2 != 0)));
      String var10006 = org.rusherhack.client.impl.RusherhackImpl38.U("^SkIHGsM");
      int var23 = 3 >> 2;
      boolean var24 = true;
      this.member_00C0 = new BooleanSetting(var10006, Boolean.valueOf((var23 != 0)));
      this.member_022B = new Timer();
      this.oeaCommand = new Timer();
      String[] var3 = var10000;
      if (var3 != null) {
         if (org.rusherhack.client.RusherhackImpl49.member_01B3) {
            int var10003 = 5 >> 2;
            Setting[] var10001 = new Setting[5 >> 2];
            int var10 = 1;
            var10 = 3 & 4;
            boolean var10005 = true;
            var10001[var10] = this.c;
            Module.registerSettings(var10001);
         }

         int var12 = 1;
         Setting[] var9 = new Setting[8];
         var12 = true;
         var12 = 3 & 4;
         int var15 = 1;
         var9[var12] = this.C_0234;
         var15 = 5 >> 2;
         var9[5 >> 2] = this.C_04A8;
         boolean var17 = true;
         var9[2] = this.member_0397;
         var17 = true;
         var9[3] = this.Rusherhack$54;
         var17 = true;
         var9[4] = this.Rusherhack$96;
         var17 = true;
         var9[5] = this.AbstractCommand$5;
         var17 = true;
         var9[6] = this.member_04DD;
         var17 = true;
         var9[7] = this.member_00C0;
         Module.registerSettings(var9);
      }
   }

   @Override
   public void onDisable() {
      C_00ED var10001 = (C_00ED)Setting.getValue();
      if (C_00ED.equals(C_00ED.BARITONE)) {
         RusherhackImpl9.Rusherhack();
      }
   }

   @Subscribe
   private void C_04EF(EventRender3D var1) {
      String[] var4 = member_0190.C_02B0();
      Module_5F6448 var6 = this;
      IFeature var10000 = var6;
      if (var4 != null) {
         var10000 = var6.member_04DD;
         Boolean var10001 = (Boolean)Setting.getValue();
         if (!Boolean.booleanValue()) {
            return;
         }
      }

      if (var4 == null || ((Module_5F6448)var10000).member_03D1 != null) {
         label82: {
            EnumSetting var17 = List.isEmpty();
            if (var4 != null) {
               if (var17 != false) {
                  return;
               }

               if (var4 == null) {
                  break label82;
               }

               var17 = var6.c;
               C_00ED var10002 = (C_00ED)Setting.getValue();
               C_00ED.equals(C_00ED.BARITONE);
            }

            if (var17 != false) {
               return;
            }

            EventRender3D.getMatrixStack();
            PoseStack.pushPose();
            EventRender3D.getRenderer();
            IRenderer3D.begin(EventRender3D.getMatrixStack());
            EventRender3D.getRenderer();
            IRenderer3D.setLineWidth(2.0F);
         }

         Iterator var5 = List.iterator();

         while (true) {
            if (!Iterator.hasNext()) {
               EventRender3D.getRenderer();
               IRenderer3D.end();
               EventRender3D.getMatrixStack();
               PoseStack.popPose();
               break;
            }

            BlockPos var16 = (BlockPos)Iterator.next();
            if (var4 == null) {
               break;
            }

            BlockPos var10012 = ClientLevel.isEmptyBlock(var16);
            if (var4 != null) {
               if (var10012 != false) {
                  continue;
               }

               var10012 = var16;
               BlockPos.equals(var6.member_0391);
            }

            Color var18 = var10012 != false ? Color.RED : Color.CYAN;
            boolean var10015 = true;
            int var12 = 50;
            ColorUtils.transparency(var18, var12);
            int var7 = Color.getRGB();
            EventRender3D.getRenderer();
            boolean var10018 = true;
            int var10017 = 3 >> 1;
            int var10019 = 3 >> 1;
            int var13 = var7;
            int var14 = var10017;
            int var15 = var10019;
            IRenderer3D.drawBox(var16, (var15 != 0), (var14 != 0), var13);
         }
      }
   }

   @Subscribe
   private void u(EventInputTick var1) {
      String[] var4 = member_0190.C_02B0();
      Module_5F6448 var5 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      EnumSetting var10002 = Boolean.booleanValue();
      if (var4 != null) {
         if (var10002 == false) {
            return;
         }

         var10002 = var5.c;
         C_00ED var10003 = (C_00ED)Setting.getValue();
         C_00ED.equals(C_00ED.BARITONE);
      }

      if (var10002 == false) {
         EventInputTick.getInput();
         int var10006 = 2 ^ 3;
         PlayerInput$Builder.forward(true ^ true);
      }
   }

   @Override
   public void onEnable() {
      C_00ED var10001 = (C_00ED)Setting.getValue();
      if (C_00ED.equals(C_00ED.BARITONE)) {
         RusherhackImpl9.C_0247();
      }
   }

   @Subscribe
   private void GlobalsImpl14(EventUpdate var1) {
      String[] var4 = member_0190.C_02B0();
      Module_5F6448 var25 = this;
      C_00ED var10001 = (C_00ED)Setting.getValue();
      Object var10002 = C_00ED.equals(C_00ED.BARITONE);
      if (var4 != null) {
         if (var10002 != 0) {
            Integer var33 = (Integer)Setting.getValue();
            Integer.intValue();
            RusherhackImpl9.C_0207((Integer)Setting.getValue(), Integer.intValue());
            return;
         }

         var10002 = AutoEat.member_010D;
         AutoEat.method_0553();
      }

      label190: {
         if (var4 != null) {
            if (var10002 != 0) {
               break label190;
            }

            var10002 = org.rusherhack.client.impl.Module_9862F5.field_02A0;
            org.rusherhack.client.impl.Module_9862F5.RusherhackImpl55();
         }

         if (var4 != null) {
            if (var10002 != 0) {
               break label190;
            }

            var10002 = var25.Rusherhack$96;
            Boolean var10003 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         label179: {
            label180: {
               label161:
               if (var4 != null) {
                  if (var10002 != 0) {
                     var10002 = PlayerUtils.getInput();
                     boolean var29 = PlayerInput.hasHorizontalInput();
                     if (var4 == null) {
                        break label161;
                     }

                     if (!var29) {
                        return;
                     }
                  }

                  var10002 = var25;
                  List var13 = method_0425();
                  var25.member_03D1 = var13;
                  if (var4 == null) {
                     break label180;
                  }

                  Integer var10005 = (Integer)Setting.getValue();
                  Timer.ticksPassed(Integer.intValue());
               }

               if (var10002 != 0) {
                  Object var14 = null;
                  var25.Rusherhack$41 = (BlockPos)var14;
                  var10002 = var25.member_03D1;
                  List.sort(Comparator.comparing(org.rusherhack.client.GlobalsImpl11::member_039C));
                  Iterator var23 = List.iterator();

                  label147:
                  while (true) {
                     if (!Iterator.hasNext()) {
                        break;
                     }

                     Object var10006 = Iterator.next();

                     BlockPos var5;
                     while (!org.rusherhack.client.GlobalsImpl11.member_01E8(var5 = (BlockPos)var10006)) {
                        var10006 = var25;
                        BlockPos var15 = var5;
                        var25.Rusherhack$41 = var15;
                        if (var4 != null) {
                           break label147;
                        }
                     }
                  }

                  Timer.reset();
                  break label179;
               }

               var10002 = var25;
            }

            label184: {
               if (var4 != null) {
                  if (((Module_5F6448)var10002).Rusherhack$57 == null) {
                     break label184;
                  }

                  var10002 = var25;
               }

               Object var30 = var10002;
               if (var4 != null) {
                  var30 = var10002;
                  var10002 = ((Module_5F6448)var10002).member_03D1;
                  if (!List.contains(((Module_5F6448)var30).Rusherhack$57)) {
                     break label184;
                  }

                  var30 = var25;
               }

               BlockPos var16 = ((Module_5F6448)var30).Rusherhack$57;
               ((Module_5F6448)var10002).Rusherhack$41 = var16;
            }

            var10002 = var25;
         }

         BlockPos var17 = var25.Rusherhack$41;
         ((Module_5F6448)var10002).member_0391 = var17;
         var10002 = var25;
         if (var4 != null) {
            label123:
            if (var25.Rusherhack$41 != null) {
               IFeature var32 = ClientLevel.isEmptyBlock(var25.Rusherhack$41);
               if (var4 != null) {
                  if (var32 != false) {
                     break label123;
                  }

                  var32 = member_0190.ResizeableHudElementImpl4;
                  member_0190.RichTextView$2(var25.Rusherhack$41);
               }

               if (var4 != null) {
                  if (var32 != false) {
                     return;
                  }

                  var32 = var25.AbstractCommand$5;
                  Boolean var10004 = (Boolean)Setting.getValue();
                  Boolean.booleanValue();
               }

               if (var32 != false) {
                  RusherHackAPI.getRotationManager();
                  IRotationManager.updateRotation(var25.Rusherhack$41);
               }

               label187: {
                  RusherHackAPI.getRotationManager();
                  var24 = IRotationManager.getLookRaycast(var25.Rusherhack$41);
                  class_240 var35 = BlockHitResult.getType();
                  if (var4 != null) {
                     if (var35 != class_240.MISS) {
                        break label187;
                     }

                     Setting.getValue();
                  }

                  if (Boolean.booleanValue()) {
                     return;
                  }

                  LocalPlayer.getDirection();
                  Direction var26 = Direction.getOpposite();
                  Direction var19 = var26;
                  Vec3 var10010 = org.rusherhack.client.GlobalsImpl11.RusherhackImpl11(var25.Rusherhack$41, var19);
                  int var10013 = 3 & 4;
                  boolean var10015 = true;
                  var24 = new BlockHitResult(var10010, var26, var25.Rusherhack$41, (var10013 != 0));
               }

               Direction var20 = BlockHitResult.getDirection();
               MultiPlayerGameMode.continueDestroyBlock((BlockPos)var24, var20);
               LocalPlayer.a(InteractionHand.MAIN_HAND);
               BlockPos var21 = var25.Rusherhack$41;
               var25.Rusherhack$57 = var21;
               Object var22 = null;
               var25.Rusherhack$41 = (BlockPos)var22;
               return;
            }

            var10002 = Globals.mc.gameMode;
            MultiPlayerGameMode.stopDestroyBlock();
         }

         Object var18 = null;
         ((Module_5F6448)var10002).Rusherhack$41 = (BlockPos)var18;
         return;
      }

      MultiPlayerGameMode.stopDestroyBlock();
      Object var10;
      Object var36 = var10 = null;
      var25.member_0391 = (BlockPos)var10;
      Object var11;
      Object var34 = var11 = var36;
      var25.Rusherhack$57 = (BlockPos)var11;
      Object var12 = var34;
      var25.Rusherhack$41 = (BlockPos)var12;
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }

   private static String keyCodec(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
