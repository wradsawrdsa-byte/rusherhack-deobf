package org.rusherhack.client.impl;

import net.minecraft.class_10017;
import net.minecraft.class_10042;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2680;
import net.minecraft.class_2708;
import net.minecraft.class_2828;
import net.minecraft.class_3532;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.packet.IMixinServerboundMovePlayerPacket;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.player.EventTravel;
import org.rusherhack.client.api.events.render.EventRenderEntity$State;
import org.rusherhack.client.api.system.IRotationManager;
import org.rusherhack.client.api.utils.RotationUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput$Builder;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;

public final class RotationManagerImpl implements IRotationManager, Globals {
   private boolean Rusherhack$42;
   private float Ժ;
   private boolean C_043C;
   private float PopupWindow$5;
   private boolean Ə;
   private float TextHudElementImpl;
   public float C_0473;
   private float C_0167;
   private boolean RusherhackImpl5;
   public float Module_B413A4;
   private boolean C_0254;
   public float C_0171;
   private long Renderer3DImpl;
   public float C_0201;
   private static int EventCancellableImpl2;

   public boolean Rusherhack$47() {
      int var3 = C_0122();
      if (!this.C_043C && !this.C_0254) {
         boolean var4 = true;
         return false;
      } else {
         boolean var10002 = true;
         return true;
      }
   }

   @Override
   public void updateRotation(float var1, float var2, float var3) {
      int var6 = RusherhackImpl38();
      RotationManagerImpl var7 = this;
      float var12 = class_3532.method_15393(var1);
      var7.TextHudElementImpl = var12;
      float var13 = class_3532.method_15393(var2);
      var7.PopupWindow$5 = var13;
      var1 = var7.Ժ;
      var2 = var7.C_0167;
      float var20;
      RotationManagerImpl var10000;
      if ((var20 = class_3532.method_15381(class_3532.method_15393(var7.Ժ), var7.TextHudElementImpl)) > 0.0F) {
         var1 += Math.min(var20, var3);
         var10000 = var7;
      } else {
         if (var20 < 0.0F) {
            var1 += Math.max(var20, -var3);
         }

         var10000 = var7;
      }

      float var21;
      if ((var21 = class_3532.method_15381(class_3532.method_15393(var10000.C_0167), var7.PopupWindow$5)) > 0.0F) {
         var2 += Math.min(var21, var3);
         var10000 = var7;
      } else {
         if (var21 < 0.0F) {
            var2 += Math.max(var21, -var3);
         }

         var10000 = var7;
      }

      float var14 = var1;
      var10000.C_0201 = var14;
      int var10004 = 3 >> 1;
      float var15 = var2;
      var7.C_0473 = var15;
      boolean var10006 = true;
      int var16 = var10004;
      var7.RusherhackImpl5 = (var16 != 0);
      long var17 = System.currentTimeMillis();
      var7.Renderer3DImpl = var17;
      boolean var19 = C_01F9();
      var7.C_043C = var19;
   }

   @Subscribe
   private void Љ(EventInputTick var1) {
      int var4 = C_0122();
      RotationManagerImpl var6 = this;
      boolean var10001 = Ԅ();
      if (var4 != 0) {
         if (!var10001) {
            return;
         }

         var10001 = var6.C_043C;
      }

      label134: {
         if (var4 != 0) {
            if (var10001) {
               break label134;
            }

            var10001 = var6.C_0254;
         }

         if (!var10001) {
            return;
         }
      }

      float var9;
      float var30;
      float var36;
      label123: {
         PlayerInput$Builder var5 = EventInputTick.getInput();
         float var25;
         float var7 = class_3532.method_15374((var25 = class_746.method_36454()) * (float) Math.PI / 180.0F);
         float var26 = class_3532.method_15362(var25 * (float) Math.PI / 180.0F);
         Object var10005 = var5;
         var30 = PlayerInput$Builder.x();
         float var8 = PlayerInput$Builder.y();
         var9 = var30 * var26 - var8 * var7;
         var30 = var8 * var26 + var30 * var7;
         if (var4 != 0) {
            if (((RotationManagerImpl)var5).RusherhackImpl5) {
               var36 = var6.C_0201;
               break label123;
            }

            var10005 = var6;
         }

         var36 = ((RotationManagerImpl)var10005).Module_B413A4;
      }

      float var27 = var36;
      float var31 = class_3532.method_15374(var27 * (float) Math.PI / 180.0F);
      float var28 = class_3532.method_15362(var27 * (float) Math.PI / 180.0F);
      int var10007 = 1;
      int[] var37 = new int[3];
      var10007 = true;
      var10007 = 3 ^ 3;
      boolean var10009 = true;
      boolean var10010 = true;
      var37[var10007] = -1;
      int var10008 = 1;
      var37[2 ^ 3] = 3 >> 2;
      var10009 = true;
      var37[2] = 3 & 5;
      int[] var32 = var37;
      float var10 = Float.MAX_VALUE;
      int var38 = 3 & 4;
      int var56 = 1;
      int var11 = var38;
      int var39 = 2 & 5;
      var56 = true;
      int var12 = var39;
      int var40 = 3 & 4;
      var56 = true;
      int var13 = var40;
      int var41 = 3 & 4;
      var56 = true;
      int var14 = var41;
      int[] var15 = var32;
      int var16 = var32.length;
      int var42 = 3 ^ 3;
      var56 = true;
      int var17 = var42;

      label116:
      while (true) {
         if (var42 >= var16) {
            EventInputTick.getInput();
            PlayerInput$Builder.forward((var11 != 0));
            PlayerInput$Builder.backwards((var12 != 0));
            PlayerInput$Builder.left((var13 != 0));
            PlayerInput$Builder.right((var14 != 0));
            break;
         }

         int var18 = var15[var17];
         int[] var19 = var32;
         int var20 = var32.length;
         if (var4 == 0) {
            break;
         }

         var42 = 5 >> 3;
         var56 = true;
         int var21 = var42;

         while (var42 < var20) {
            int var22 = var19[var21];
            float var23 = var18 * var28 - var22 * var31;
            float var24 = var22 * var28 + var18 * var31;
            var23 = var9 - var23;
            var24 = var30 - var24;
            float var34;
            float var71;
            var42 = (var71 = (var34 = class_3532.method_15355(var23 * var23 + var24 * var24)) - var10) == 0.0F ? 0 : (var71 < 0.0F ? -1 : 1);
            if (var4 == 0) {
               continue label116;
            }

            if (var4 != 0) {
               if (var42 < 0) {
                  var10 = var34;
                  int var43 = var22;
                  int var10006 = 5 >> 2;
                  var10008 = 5 >> 2;
                  if (var4 != 0) {
                     if (var22 == var10006) {
                        var43 = 4 ^ 5;
                        var56 = 4 ^ 5;
                     } else {
                        var43 = 0;
                        boolean var47 = true;
                     }
                  }

                  var11 = var43;
                  int var44 = var22;
                  var10006 = -1;
                  int var67 = 1;
                  if (var4 != 0) {
                     if (var22 == -1) {
                        var44 = 3 & 5;
                        var56 = 3 & 5;
                     } else {
                        var44 = 0;
                        boolean var49 = true;
                     }
                  }

                  var12 = var44;
                  int var45 = var18;
                  var10006 = 2 ^ 3;
                  var67 = 2 ^ 3;
                  if (var4 != 0) {
                     if (var18 == var10006) {
                        var45 = 2 ^ 3;
                        var56 = 2 ^ 3;
                     } else {
                        var45 = 0;
                        boolean var51 = true;
                     }
                  }

                  var13 = var45;
                  int var46 = var18;
                  var10006 = -1;
                  boolean var69 = true;
                  if (var4 != 0) {
                     if (var18 == -1) {
                        var46 = 3 & 5;
                        var56 = 3 & 5;
                     } else {
                        var46 = 0;
                        boolean var53 = true;
                     }
                  }

                  var14 = var46;
               }

               var42 = ++var21;
            }
         }

         var42 = ++var17;
      }
   }

   public void Rusherhack$132(class_243 var1, class_2338 var2, class_2350 var3, float var4) {
      RotationManagerImpl var8 = this;
      int var10000 = C_0122();
      class_2350 var16 = var3;
      class_243 var24 = org.rusherhack.client.GlobalsImpl11.RusherhackImpl11(var2, var16);
      int var7 = var10000;
      class_243 var17 = var24;
      float[] var25 = RotationUtils.getRotations(var1, var17);
      int var10003 = 2 & 5;
      boolean var10005 = true;
      float var26 = var25[var10003];
      int var10004 = 4 ^ 5;
      float var9 = var25[4 ^ 5];
      if (C_01F9()) {
         for (float var10 = class_746.method_36454(); Globals.mc.field_1724 < class_746.method_36454() + 360.0F && var7 != 0; var10 += 90.0F) {
            float var18 = var9;
            float var19 = var10;
            class_2338 var20 = var2;
            class_3965 var11 = C_0407(var1, var20, var19, var18);
            var10005 = (boolean)class_3965.method_17783();
            Object var10006 = class_240.field_1333;
            if (var7 != 0) {
               if (var10005 != class_240.field_1333 && (var7 != 0 && var3 == null || var11 == class_3965.method_17780())) {
                  var26 = var10;
                  break;
               }

               var10005 = (boolean)var8;
               float var10008 = var10 - 45.0F;
               float var21 = var9;
               float var22 = var10008;
               class_2338 var23 = var2;
               var10006 = var11 = C_0407(var1, var23, var22, var21);
               class_3965.method_17783();
            }

            if (var10005 != var10006 && (var7 != 0 && var3 == null || var11 == class_3965.method_17780())) {
               var26 = var10 - 45.0F;
               break;
            }
         }
      }

      updateRotation(var26, var9, var4);
   }

   @Subscribe(priority = -999)
   private void Ȟ(EventPlayerUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: Invalid argument: OBJECT
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.getZeroConstant(ConstExprent.java:614)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:391)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:256)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:147)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:327)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/RotationManagerImpl.C_0122 ()I
      // 003: istore 4
      // 005: aload 0
      // 006: aload 1
      // 007: astore 0
      // 008: astore 1
      // 009: aload 1
      // 00a: iload 4
      // 00c: ifeq 064
      // 00f: invokestatic org/rusherhack/client/impl/RotationManagerImpl.Ԅ ()Z
      // 012: ifeq 040
      // 015: goto 01f
      // 018: checkcast net/minecraft/class_151
      // 01b: invokestatic org/rusherhack/client/impl/RotationManagerImpl.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 01e: athrow
      // 01f: aload 0
      // 020: aload 1
      // 021: dup_x1
      // 022: aload 0
      // 023: aload 1
      // 024: checkcast org/rusherhack/client/impl/RotationManagerImpl
      // 027: getfield org/rusherhack/client/impl/RotationManagerImpl.C_0201 F
      // 02a: invokestatic org/rusherhack/client/api/events/player/EventPlayerUpdate.setYaw (F)V
      // 02d: checkcast org/rusherhack/client/impl/RotationManagerImpl
      // 030: getfield org/rusherhack/client/impl/RotationManagerImpl.C_0473 F
      // 033: invokestatic org/rusherhack/client/api/events/player/EventPlayerUpdate.setPitch (F)V
      // 036: goto 087
      // 039: checkcast net/minecraft/class_151
      // 03c: invokestatic org/rusherhack/client/impl/RotationManagerImpl.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03f: athrow
      // 040: aload 1
      // 041: dup
      // 042: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 045: checkcast net/minecraft/class_310
      // 048: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 04b: invokestatic net/minecraft/class_746.method_36454 ()F
      // 04e: dup_x1
      // 04f: fstore 9
      // 051: checkcast org/rusherhack/client/impl/RotationManagerImpl
      // 054: fload 9
      // 056: putfield org/rusherhack/client/impl/RotationManagerImpl.C_0201 F
      // 059: fstore 10
      // 05b: checkcast org/rusherhack/client/impl/RotationManagerImpl
      // 05e: fload 10
      // 060: putfield org/rusherhack/client/impl/RotationManagerImpl.TextHudElementImpl F
      // 063: aload 1
      // 064: dup
      // 065: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 068: checkcast net/minecraft/class_310
      // 06b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 06e: invokestatic net/minecraft/class_746.method_36455 ()F
      // 071: dup_x1
      // 072: fstore 11
      // 074: checkcast org/rusherhack/client/impl/RotationManagerImpl
      // 077: fload 11
      // 079: putfield org/rusherhack/client/impl/RotationManagerImpl.C_0473 F
      // 07c: fstore 12
      // 07e: checkcast org/rusherhack/client/impl/RotationManagerImpl
      // 081: fload 12
      // 083: putfield org/rusherhack/client/impl/RotationManagerImpl.PopupWindow$5 F
      // 086: aload 1
      // 087: aload 0
      // 088: invokestatic org/rusherhack/client/api/events/player/EventPlayerUpdate.getYaw ()F
      // 08b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 08e: checkcast net/minecraft/class_310
      // 091: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 094: invokestatic net/minecraft/class_746.method_36454 ()F
      // 097: fcmpl
      // 098: iload 4
      // 09a: ifeq 0e5
      // 09d: ifne 0d7
      // 0a0: goto 0aa
      // 0a3: checkcast net/minecraft/class_151
      // 0a6: invokestatic org/rusherhack/client/impl/RotationManagerImpl.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a9: athrow
      // 0aa: aload 0
      // 0ab: invokestatic org/rusherhack/client/api/events/player/EventPlayerUpdate.getPitch ()F
      // 0ae: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0b1: checkcast net/minecraft/class_310
      // 0b4: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0b7: invokestatic net/minecraft/class_746.method_36455 ()F
      // 0ba: fcmpl
      // 0bb: iload 4
      // 0bd: ifeq 0e9
      // 0c0: goto 0ca
      // 0c3: checkcast net/minecraft/class_151
      // 0c6: invokestatic org/rusherhack/client/impl/RotationManagerImpl.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c9: athrow
      // 0ca: ifeq 0e8
      // 0cd: goto 0d7
      // 0d0: checkcast net/minecraft/class_151
      // 0d3: invokestatic org/rusherhack/client/impl/RotationManagerImpl.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d6: athrow
      // 0d7: bipush 1
      // 0d8: dup
      // 0d9: dup
      // 0da: pop2
      // 0db: goto 0e5
      // 0de: checkcast net/minecraft/class_151
      // 0e1: invokestatic org/rusherhack/client/impl/RotationManagerImpl.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e4: athrow
      // 0e5: goto 0ec
      // 0e8: bipush 0
      // 0e9: bipush 1
      // 0ea: dup
      // 0eb: pop2
      // 0ec: istore 13
      // 0ee: checkcast org/rusherhack/client/impl/RotationManagerImpl
      // 0f1: iload 13
      // 0f3: putfield org/rusherhack/client/impl/RotationManagerImpl.Rusherhack$42 Z
      // 0f6: aload 0
      // 0f7: aload 1
      // 0f8: dup_x1
      // 0f9: aload 0
      // 0fa: invokestatic org/rusherhack/client/api/events/player/EventPlayerUpdate.getYaw ()F
      // 0fd: fstore 14
      // 0ff: checkcast org/rusherhack/client/impl/RotationManagerImpl
      // 102: fload 14
      // 104: putfield org/rusherhack/client/impl/RotationManagerImpl.Ժ F
      // 107: invokestatic org/rusherhack/client/api/events/player/EventPlayerUpdate.getPitch ()F
      // 10a: fstore 15
      // 10c: checkcast org/rusherhack/client/impl/RotationManagerImpl
      // 10f: fload 15
      // 111: putfield org/rusherhack/client/impl/RotationManagerImpl.C_0167 F
      // 114: return
   }

   @Override
   public void updateRotation(class_2338 var1, class_2350 var2, float var3) {
      class_243 var14 = class_746.method_33571();
      float var11 = var3;
      class_2350 var12 = var2;
      class_2338 var13 = var1;
      Rusherhack$132(var14, var13, var12, var11);
   }

   @Override
   public void updateRotation(class_3965 var1, float var2) {
      label28: {
         class_243 var10002;
         label30: {
            int var5 = RusherhackImpl38();
            var13 = var1;
            class_243 var6 = class_3965.method_17784();
            var10002 = class_243.equals(class_243.field_1353);
            if (var5 == 0) {
               if (var10002 != false) {
                  break label28;
               }

               var10002 = var6;
               if (var5 != 0) {
                  break label30;
               }

               class_243.equals(class_243.method_24953(class_3965.method_17777()));
            }

            if (var10002 != false) {
               break label28;
            }

            var10002 = var6;
         }

         float[] var14 = RotationUtils.getRotations(var10002);
         int var10004 = 3 & 4;
         boolean var10006 = true;
         float var10003 = var14[var10004];
         int var10007 = 3 & 5;
         updateRotation(var10003, var14[3 & 5], var2);
         return;
      }

      class_3965.method_17777();
      class_2350 var15 = class_3965.method_17780();
      float var11 = var2;
      class_2350 var12 = var15;
      updateRotation((class_2338)var13, var12, var11);
   }

   @Override
   public void updateRotation(class_1297 var1, float var2) {
      class_1297 var10 = var1;
      int var9 = 5 >> 2;
      float[] var11 = RotationUtils.getRotations(org.rusherhack.client.GlobalsImpl11.Module_0FEF57(var10, (var9 != 0)));
      int var10002 = 2 & 5;
      boolean var10004 = true;
      float var10001 = var11[var10002];
      int var10005 = 3 & 5;
      updateRotation(var10001, var11[3 & 5], var2);
   }

   @Deprecated
   public boolean j(class_1297 var1, float var2, float var3) {
      float var12 = var3;
      float var10 = var12;
      float var11 = var2;
      return org.rusherhack.client.GlobalsImpl11.Ώ(var1, var11, var10);
   }

   public class_3965 Module_CC6D98(class_2338 var1, float var2, float var3) {
      class_243 var14 = class_746.method_33571();
      float var11 = var3;
      float var12 = var2;
      class_2338 var13 = var1;
      return C_0407(var14, var13, var12, var11);
   }

   @Subscribe(stage = Stage.ALL, priority = -999)
   private void Δ(EventPacket$Send var1) {
      int var4 = C_0122();
      RotationManagerImpl var6 = this;
      class_2596 var13;
      class_2596 var10001 = var13 = EventPacket.getPacket();
      if (var4 != 0) {
         if (!(var10001 instanceof class_2828)) {
            return;
         }

         var10001 = var13;
      }

      class_2828 var5 = (class_2828)var10001;
      EventPacket$Send var10002 = class_2828.method_36172();
      if (var4 != 0) {
         if (var10002 == false) {
            return;
         }

         var10002 = var1;
         Event.getStage();
         Stage.equals(Stage.PRE);
      }

      label38: {
         if (var4 != 0) {
            if (var10002 == false || var4 == 0) {
               break label38;
            }

            var10002 = var6.Rusherhack$42;
         }

         if (var10002 != false) {
            IMixinServerboundMovePlayerPacket var14 = (IMixinServerboundMovePlayerPacket)var5;
            IMixinServerboundMovePlayerPacket.setYaw(var6.Ժ);
            IMixinServerboundMovePlayerPacket.setPitch(((RotationManagerImpl)var14).C_0167);
         }
      }

      float var11 = class_2828.method_12271(-999.0F);
      ((RotationManagerImpl)var5).Module_B413A4 = var11;
      float var12 = class_2828.method_12270((float)var6);
      ((RotationManagerImpl)-999.0F).C_0171 = var12;
   }

   @Subscribe
   private void Rusherhack$38(EventPacket$Receive var1) {
      int var4 = C_0122();
      RotationManagerImpl var11 = this;
      class_2596 var10;
      if ((var10 = EventPacket.getPacket()) instanceof class_2708) {
         int var10002 = 3 & 4;
         boolean var10004 = true;
         int var9 = var10002;
         var11.Rusherhack$42 = (var9 != 0);
      }
   }

   @Override
   public boolean isLookingAt(class_2338 var1, class_2350 var2) {
      int var5 = RusherhackImpl38();
      class_2338 var6 = var1;
      class_3965 var7 = getLookRaycast(var6);
      if (class_3965.method_17783() == class_240.field_1333 || (var5 != 0 || var2 != null) && var7 != class_3965.method_17780()) {
         boolean var10004 = true;
         return false;
      } else {
         boolean var10005 = true;
         return true;
      }
   }

   public boolean C_01F9() {
      Boolean var10001 = (Boolean)Setting.getValue();
      return Boolean.booleanValue();
   }

   @Override
   public class_3965 getLookRaycast(class_2338 var1) {
      class_2338 var10 = var1;
      RotationManagerImpl var11 = this;
      float var8 = var11.C_0171;
      float var9 = var11.Module_B413A4;
      return Module_CC6D98(var10, var9, var8);
   }

   @Subscribe(priority = -999)
   private void l(EventTravel var1) {
      int var4;
      RotationManagerImpl var10000;
      var4 = RusherhackImpl38();
      var5 = this;
      var10000 = var5.C_043C;
      label57:
      if (var4 == 0) {
         if (!var5.C_043C) {
            var10000 = var5.C_0254;
            if (var4 != 0) {
               break label57;
            }

            if (!var5.C_0254) {
               return;
            }
         }

         var10000 = var5;
         Ԅ();
      }

      if (var10000 != false) {
         float var6;
         label47: {
            RotationManagerImpl var10001 = var5;
            if (var4 == 0) {
               if (var5.RusherhackImpl5) {
                  var6 = var5.C_0201;
                  break label47;
               }

               var10001 = var5;
            }

            var6 = var10001.Module_B413A4;
         }

         float var7;
         label41: {
            EventTravel.setYaw(var6);
            RotationManagerImpl var10002 = var5;
            if (var4 == 0) {
               if (var5.RusherhackImpl5) {
                  var7 = var5.C_0473;
                  break label41;
               }

               var10002 = var5;
            }

            var7 = var10002.C_0171;
         }

         EventTravel.setPitch(var7);
      }
   }

   @Override
   public boolean isLookingAt(class_1297 var1) {
      class_1297 var10 = var1;
      RotationManagerImpl var11 = this;
      float var8 = var11.C_0171;
      float var9 = var11.Module_B413A4;
      return j(var10, var9, var8);
   }

   public RotationManagerImpl() {
      RusherhackImpl38();
      int var10002 = 3 >> 2;
      int var10004 = 3 & 4;
      int var10006 = 3 & 4;
      int var10010 = 3 >> 2;
      int var10012 = 2 & 5;
      super();
      boolean var10014 = true;
      int var8 = var10012;
      this.RusherhackImpl5 = (var8 != 0);
      boolean var17 = true;
      int var9 = var10010;
      this.Ə = (var9 != 0);
      long var10 = 0L;
      this.Renderer3DImpl = var10;
      boolean var10008 = true;
      int var12 = var10006;
      this.Rusherhack$42 = (var12 != 0);
      boolean var16 = true;
      int var13 = var10004;
      this.C_043C = (var13 != 0);
      boolean var15 = true;
      int var14 = var10002;
      this.C_0254 = (var14 != 0);
      EventBus.subscribe(this);
   }

   private class_3965 C_0407(class_243 var1, class_2338 var2, float var3, float var4) {
      int var7 = RusherhackImpl38();
      float var20 = var3;
      class_243.method_1030(var4, var20);
      class_243 var21;
      class_243 var10004 = var21 = class_243.method_1019(class_243.method_1021(class_243.method_1022(class_243.method_24953(var2))));
      class_638 var10006 = Globals.mc.field_1687;
      class_2680 var10007 = class_638.method_8320(var2);
      class_3960 var10008 = class_3960.field_17559;
      class_242 var10009 = class_242.field_1348;
      class_3726 var12 = class_3726.method_16195(Globals.mc.field_1724);
      class_242 var13 = var10009;
      class_3960 var14 = var10008;
      class_2680 var15 = var10007;
      class_638 var16 = var10006;
      class_2338 var17 = var2;
      class_3965 var22;
      if ((var22 = org.rusherhack.client.GlobalsImpl11.ό(var10004, (class_243)var17, (class_2338)var16, var15, var14, var13, var12)) == null) {
         class_2350 var23 = class_2350.method_58251(class_243.method_1020(var21));
         class_2338 var18 = class_2338.method_49638(var21);
         class_2350 var19 = var23;
         return class_3965.method_17778(var21, var19, var18);
      } else {
         return var22;
      }
   }

   @Subscribe
   private void EventImpl6(EventRenderEntity$State var1) {
      int var4 = RusherhackImpl38();
      RotationManagerImpl var14 = this;
      class_1297 var5;
      class_1297 var10001 = (var5 = EventRenderEntity$State.getEntity()) instanceof class_746;
      if (var4 == 0) {
         if (var10001 == false) {
            return;
         }

         var10001 = var5;
         class_1297.equals(Globals.mc.field_1724);
      }

      if (var10001 != false) {
         class_10017 var13;
         class_10017 var10002 = var13 = EventRenderEntity$State.getRenderState();
         if (var4 == 0) {
            if (!(var10002 instanceof class_10042)) {
               return;
            }

            var10002 = var13;
         }

         class_10042 var6 = (class_10042)var10002;
         if (Ԅ()) {
            float var11 = var14.C_0201;
            var6.field_53446 = var11;
            float var12 = var14.C_0473;
            var6.field_53448 = var12;
         }
      }
   }

   public boolean Ԅ() {
      int var3 = RusherhackImpl38();
      if (!this.RusherhackImpl5 && !this.Ə) {
         boolean var4 = true;
         return false;
      } else {
         boolean var10002 = true;
         return true;
      }
   }

   @Subscribe(priority = 1000, stage = Stage.PRE)
   private void Դ(EventUpdate var1) {
      RotationManagerImpl var13 = this;
      int var10002 = 5 >> 3;
      boolean var8 = var13.RusherhackImpl5;
      var13.Ə = var8;
      boolean var10004 = true;
      int var9;
      int var10001 = var9 = var10002;
      var13.Rusherhack$42 = (var9 != 0);
      int var10 = var10001;
      var13.RusherhackImpl5 = (var10 != 0);
      var10001 = 3 ^ 3;
      boolean var11 = var13.C_043C;
      var13.C_0254 = var11;
      boolean var10003 = true;
      int var12 = var10001;
      var13.C_043C = (var12 != 0);
   }

   public static void ListView$3(int var0) {
      EventCancellableImpl2 = var0;
   }

   public static int C_0122() {
      return EventCancellableImpl2;
   }

   public static int RusherhackImpl38() {
      int var0 = C_0122();
      return var0 == 0 ? 45 : 0;
   }

   static {
      if (C_0122() == 0) {
         ListView$3(99);
      }
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }
}
