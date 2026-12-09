package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2680;
import net.minecraft.class_2708;
import net.minecraft.class_2828;
import net.minecraft.class_3532;
import net.minecraft.class_638;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.entity.IMixinLocalPlayer;
import org.rusherhack.client.api.accessors.packet.IMixinServerboundMovePlayerPacket;
import org.rusherhack.client.api.events.client.EventTimerSpeed;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;

public final class Module_271E7A extends ToggleableModule {
   private int Module_77BB41;
   private double C_0104;
   public static Module_271E7A Ň;
   private final BooleanSetting C_01A0;
   public static boolean helpCommand;
   private final BooleanSetting Rusherhack$111;
   public final EnumSetting<C_022A> C_0247 = new EnumSetting<>(Scrollbar.$("\u0003S*Y"), C_022A.STRAFE);
   private final BooleanSetting Module_E23B24;
   private final BooleanSetting Ɵ;
   private int ң;
   private float CommandImpl9;
   private final NumberSetting<Float> ArgImpl15;
   private double ElementBaseImpl;
   private final BooleanSetting ɕ;
   private boolean C;
   private static final Map e = new HashMap(13);

   public double b() {
      Setting[] var10000 = Ű.Ã();
      double var4 = 0.2873;
      Setting[] var3 = var10000;
      if (var3 == null || Globals.mc.field_1724 != null) {
         class_746 var10001 = class_746.method_6059(class_1294.field_5904);
         if (var3 != null) {
            if (var10001 == 0) {
               return var4;
            }

            var10001 = Globals.mc.field_1724;
            class_746.method_6112(class_1294.field_5904);
            class_1293.method_5578();
         }

         class_746 var7 = var10001;
         int var10007 = 4 ^ 5;
         var4 *= 1.0 + 0.2 * (var7 + (4 ^ 5));
      }

      return var4;
   }

   @Subscribe
   private void Rusherhack$96(EventPlayerUpdate var1) {
      Setting[] var4 = Ű.Ã();
      Module_271E7A var19 = this;
      if (!helpCommand) {
         double var5 = class_746.method_23317() - Globals.mc.field_1724.field_6038;
         double var7 = class_746.method_23321() - Globals.mc.field_1724.field_5989;
         double var13 = Math.sqrt(var5 * var5 + var7 * var7);
         var19.C_0104 = var13;
         IFeature var10002 = Module_249EE9.Ǔ;
         if (var4 != null) {
            if (Module_249EE9.Ǔ.Ҳ) {
               return;
            }

            var10002 = var19.C_0247;
            Setting.getValue();
         }

         if (var10002 == C_022A.ENTITY) {
            class_238 var10005 = class_746.method_5829();
            class_238 var10006 = class_238.method_1014(class_3532.method_33723(1.5));
            Predicate var15 = var0 -> {
               Setting[] var3 = Ű.Ã();
               boolean var10001 = class_1297.method_5810();
               if (var3 != null) {
                  if (var10001) {
                     class_746 var5x = Globals.mc.field_1724;
                     double var4x;
                     int var10002x = (var4x = class_746.method_5739(var0) - 1.5) == 0.0 ? 0 : (var4x < 0.0 ? -1 : 1);
                     if (var3 == null) {
                        return (boolean)var5x;
                     }

                     if (var10002x < 0) {
                        int var10004 = 3 >> 1;
                        return (3 >> 1 != 0);
                     }
                  }

                  var10001 = false;
                  boolean var10003 = true;
               }

               return var10001;
            };
            class_238 var16 = var10006;
            List var17 = class_638.method_8333((class_1297)var10005, var16, var15);
            List var20 = List.isEmpty();
            if (var4 != null) {
               if (var20 != 0) {
                  return;
               }

               var20 = var17;
               List.size();
            }

            double[] var18 = PlayerUtils.getDirectionalSpeed((double)var20 * 0.08);
            int var10010 = 3 >> 2;
            boolean var10012 = true;
            double var10009 = var18[var10010];
            int var10014 = 4 ^ 5;
            class_746.method_45319(new class_243(var10009, 0.0, var18[4 ^ 5]));
         }
      }
   }

   @Subscribe
   private void ColorSetting$8(EventPacket$Send var1) {
      Setting[] var4 = Ű.Ã();
      Module_271E7A var7 = this;
      class_2596 var5;
      class_2596 var10001 = var5 = EventPacket.getPacket();
      if (var4 != null) {
         if (!(var10001 instanceof class_2828)) {
            return;
         }

         var10001 = var5;
      }

      class_2828 var6 = (class_2828)var10001;
      EnumSetting var8 = helpCommand;
      if (var4 != null) {
         if (helpCommand) {
            return;
         }

         var8 = var7.C_0247;
         C_022A var10002 = (C_022A)Setting.getValue();
         C_022A.equals(C_022A.ON_GROUND);
      }

      if (var4 != null) {
         if (var8 == false) {
            return;
         }

         var8 = var7.ң;
      }

      boolean var10004 = true;
      if (var8 == 3) {
         class_2828.method_12268(class_746.method_23318());
         IMixinServerboundMovePlayerPacket.setY(var7 + (Ŝ(Globals.mc.field_1724) ? 0.2 : 0.4));
      }
   }

   public void C_043C(PlayerInput var1, EventMove var2, double var3) {
      class_746 var7;
      float var8;
      float var9;
      int var18;
      var16 = PlayerInput.y();
      var8 = PlayerInput.x();
      Ű.Ã();
      class_746 var10003 = Globals.mc.field_1724;
      var9 = class_746.method_36454();
      var7 = var10003;
      float var25;
      var18 = (var25 = var16 - 0.0F) == 0.0F ? 0 : (var25 < 0.0F ? -1 : 1);
      label96:
      if (var7 != null) {
         if (var18 == 0) {
            float var26;
            var18 = (var26 = var8 - 0.0F) == 0.0F ? 0 : (var26 < 0.0F ? -1 : 1);
            if (var7 == null) {
               break label96;
            }

            if (var18 == 0) {
               new class_243();
               this(0.0, class_243.method_10214(), 0.0);
               EventMove.setMotion((class_243)var2);
               return;
            }
         }

         float var27;
         var18 = (var27 = var16 - 0.0F) == 0.0F ? 0 : (var27 < 0.0F ? -1 : 1);
      }

      label89: {
         label99: {
            if (var7 != null) {
               if (var18 == 0) {
                  break label99;
               }

               float var28;
               var18 = (var28 = var8 - 1.0F) == 0.0F ? 0 : (var28 < 0.0F ? -1 : 1);
            }

            label82: {
               label100: {
                  float var10004;
                  label101: {
                     if (var7 != null) {
                        if (var18 >= 0) {
                           var10004 = var16;
                           if (var7 != null) {
                              var10004 = var16 > 0.0F ? -45.0F : 45.0F;
                           }

                           var9 += var10004;
                           var8 = 0.0F;
                           var20 = var16;
                           break label82;
                        }

                        var19 = var8;
                        var10004 = -1.0F;
                        if (var7 == null) {
                           break label101;
                        }

                        float var29;
                        var18 = (var29 = var8 - -1.0F) == 0.0F ? 0 : (var29 < 0.0F ? -1 : 1);
                     }

                     if (var18 > 0) {
                        break label100;
                     }

                     var19 = var9;
                     var10004 = var16;
                  }

                  if (var7 != null) {
                     var10004 = var10004 > 0.0F ? 45.0F : -45.0F;
                  }

                  var9 = var19 + var10004;
                  var8 = 0.0F;
               }

               var20 = var16;
            }

            label103: {
               float var30;
               var18 = (var30 = var20 - 0.0F) == 0.0F ? 0 : (var30 < 0.0F ? -1 : 1);
               if (var7 != null) {
                  if (var18 > 0) {
                     var16 = 1.0F;
                     var23 = var9;
                     break label89;
                  }

                  var22 = var16;
                  if (var7 == null) {
                     break label103;
                  }

                  float var31;
                  var18 = (var31 = var16 - 0.0F) == 0.0F ? 0 : (var31 < 0.0F ? -1 : 1);
               }

               if (var18 >= 0) {
                  break label99;
               }

               var22 = -1.0F;
            }

            var16 = var22;
         }

         var23 = var9;
      }

      double var10 = Math.cos(Math.toRadians(var23 + 90.0F));
      double var12 = Math.sin(Math.toRadians(var9 + 90.0F));
      Object var14 = var16 * var3 * var10 + var8 * var3 * var12;
      var3 = var16 * var3 * var12 - var8 * var3 * var10;
      new class_243();
      this((double)EventMove.getMotion(), class_243.method_10214(), var3);
      EventMove.setMotion((class_243)var14);
   }

   @Subscribe
   private void ListItemContent$6(EventPacket$Receive var1) {
      Setting[] var4 = Ű.Ã();
      Module_271E7A var17 = this;
      EnumSetting var10001 = EventPacket.getPacket() instanceof class_2708;
      if (var4 != null) {
         if (var10001 == false) {
            return;
         }

         var10001 = var17.C_0247;
         C_022A var10002 = (C_022A)Setting.getValue();
         C_022A.equals(C_022A.ON_GROUND);
      }

      label47: {
         label56: {
            label45:
            if (var4 != null) {
               if (var10001 == false) {
                  var10001 = var17.C_0247;
                  C_022A var19 = (C_022A)Setting.getValue();
                  boolean var10003 = C_022A.equals(C_022A.STRAFE);
                  if (var4 == null) {
                     break label45;
                  }

                  if (!var10003) {
                     return;
                  }
               }

               var18 = var17;
               boolean var10005 = true;
               int var9 = 6;
               var17.Module_77BB41 = var9;
               if (var4 == null) {
                  break label56;
               }

               var10001 = var17.C_0247;
               C_022A var20 = (C_022A)Setting.getValue();
               C_022A.equals(C_022A.ON_GROUND);
            }

            if (var10001 != false) {
               var18 = var17;
               boolean var23 = true;
               int var10 = 2;
               var17.ң = var10;
               break label47;
            }

            var18 = var17;
         }

         int var21 = 5 >> 3;
         int var11 = 3 & 5;
         var17.ң = var11;
         boolean var22 = true;
         int var12 = var21;
         var17.C = (var12 != 0);
      }

      double var13 = 0.0;
      var18.C_0104 = var13;
      double var15 = b();
      var17.ElementBaseImpl = var15;
   }

   @Override
   public void onDisable() {
      Setting[] var3 = Ű.Ã();
      int var10000 = 3 ^ 3;
      float var8 = 1.0F;
      this.CommandImpl9 = var8;
      int var10002 = 1;
      helpCommand = (var10000 != 0);
      if (var3 != null) {
         if (Globals.mc.field_1724 == null) {
            return;
         }

         Setting.getValue();
      }

      if (Boolean.booleanValue()) {
         var10002 = 3 >> 2;
         boolean var10004 = true;
         class_746.method_5728((var10002 != 0));
      }
   }

   @Subscribe
   private void ɪ(EventMove var1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: invalid constant type: Ljava/lang/Object; with value 0
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.toJava(ConstExprent.java:368)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:169)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:865)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SequenceStatement.toJava(SequenceStatement.java:107)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.RootStatement.toJava(RootStatement.java:36)
      //   at org.jetbrains.java.decompiler.main.ClassWriter.writeMethod(ClassWriter.java:1355)
      //
      // Bytecode:
      // 000: aload 0
      // 001: astore 5
      // 003: invokestatic org/rusherhack/client/impl/Ű.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 006: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 009: astore 0
      // 00a: astore 4
      // 00c: getstatic org/rusherhack/client/impl/Module_249EE9.Ǔ Lorg/rusherhack/client/impl/Module_249EE9;
      // 00f: checkcast org/rusherhack/client/impl/Module_249EE9
      // 012: getfield org/rusherhack/client/impl/Module_249EE9.Ҳ Z
      // 015: aload 4
      // 017: ifnull 02b
      // 01a: ifeq 028
      // 01d: goto 027
      // 020: checkcast net/minecraft/class_151
      // 023: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 026: athrow
      // 027: return
      // 028: getstatic org/rusherhack/client/impl/Module_271E7A.helpCommand Z
      // 02b: aload 4
      // 02d: ifnull 04e
      // 030: ifne 060
      // 033: goto 03d
      // 036: checkcast net/minecraft/class_151
      // 039: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03c: athrow
      // 03d: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getFallDistance ()F
      // 040: ldc_w 4.0
      // 043: fcmpl
      // 044: goto 04e
      // 047: checkcast net/minecraft/class_151
      // 04a: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04d: athrow
      // 04e: aload 4
      // 050: ifnull 06d
      // 053: iflt 061
      // 056: goto 060
      // 059: checkcast net/minecraft/class_151
      // 05c: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05f: athrow
      // 060: return
      // 061: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 064: checkcast net/minecraft/class_310
      // 067: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 06a: invokestatic net/minecraft/class_746.method_6128 ()Z
      // 06d: aload 4
      // 06f: ifnull 086
      // 072: ifeq 080
      // 075: goto 07f
      // 078: checkcast net/minecraft/class_151
      // 07b: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07e: athrow
      // 07f: return
      // 080: getstatic org/rusherhack/client/impl/Й.q Lorg/rusherhack/client/impl/Й;
      // 083: invokestatic org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 086: aload 4
      // 088: ifnull 0fd
      // 08b: ifeq 0ec
      // 08e: goto 098
      // 091: checkcast net/minecraft/class_151
      // 094: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 097: athrow
      // 098: getstatic org/rusherhack/client/impl/Й.q Lorg/rusherhack/client/impl/Й;
      // 09b: checkcast org/rusherhack/client/impl/Й
      // 09e: getfield org/rusherhack/client/impl/Й.C_00ED Lorg/rusherhack/core/setting/BooleanSetting;
      // 0a1: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0a4: checkcast java/lang/Boolean
      // 0a7: invokestatic java/lang/Boolean.booleanValue ()Z
      // 0aa: aload 4
      // 0ac: ifnull 0fd
      // 0af: goto 0b9
      // 0b2: checkcast net/minecraft/class_151
      // 0b5: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b8: athrow
      // 0b9: ifeq 0ec
      // 0bc: goto 0c6
      // 0bf: checkcast net/minecraft/class_151
      // 0c2: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c5: athrow
      // 0c6: getstatic org/rusherhack/client/impl/Й.q Lorg/rusherhack/client/impl/Й;
      // 0c9: checkcast org/rusherhack/client/impl/Й
      // 0cc: getfield org/rusherhack/client/impl/Й.Rusherhack$120 Z
      // 0cf: aload 4
      // 0d1: ifnull 0fd
      // 0d4: goto 0de
      // 0d7: checkcast net/minecraft/class_151
      // 0da: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0dd: athrow
      // 0de: ifeq 0ec
      // 0e1: goto 0eb
      // 0e4: checkcast net/minecraft/class_151
      // 0e7: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ea: athrow
      // 0eb: return
      // 0ec: aload 5
      // 0ee: checkcast org/rusherhack/client/impl/Module_271E7A
      // 0f1: getfield org/rusherhack/client/impl/Module_271E7A.Ɵ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0f4: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0f7: checkcast java/lang/Boolean
      // 0fa: invokestatic java/lang/Boolean.booleanValue ()Z
      // 0fd: aload 4
      // 0ff: ifnull 168
      // 102: ifne 160
      // 105: goto 10f
      // 108: checkcast net/minecraft/class_151
      // 10b: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10e: athrow
      // 10f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 112: checkcast net/minecraft/class_310
      // 115: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 118: invokestatic net/minecraft/class_746.method_5799 ()Z
      // 11b: aload 4
      // 11d: ifnull 14d
      // 120: goto 12a
      // 123: checkcast net/minecraft/class_151
      // 126: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 129: athrow
      // 12a: ifne 15f
      // 12d: goto 137
      // 130: checkcast net/minecraft/class_151
      // 133: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 136: athrow
      // 137: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 13a: checkcast net/minecraft/class_310
      // 13d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 140: invokestatic net/minecraft/class_746.method_5771 ()Z
      // 143: goto 14d
      // 146: checkcast net/minecraft/class_151
      // 149: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14c: athrow
      // 14d: aload 4
      // 14f: ifnull 168
      // 152: ifeq 160
      // 155: goto 15f
      // 158: checkcast net/minecraft/class_151
      // 15b: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 15e: athrow
      // 15f: return
      // 160: aload 5
      // 162: checkcast org/rusherhack/client/impl/Module_271E7A
      // 165: getfield org/rusherhack/client/impl/Module_271E7A.Module_77BB41 I
      // 168: aload 4
      // 16a: ifnull 1af
      // 16d: ifle 19e
      // 170: goto 17a
      // 173: checkcast net/minecraft/class_151
      // 176: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 179: athrow
      // 17a: aload 5
      // 17c: dup
      // 17d: checkcast org/rusherhack/client/impl/Module_271E7A
      // 180: getfield org/rusherhack/client/impl/Module_271E7A.Module_77BB41 I
      // 183: bipush 3
      // 184: bipush 1
      // 185: ishr
      // 186: dup
      // 187: dup
      // 188: pop2
      // 189: isub
      // 18a: istore 16
      // 18c: checkcast org/rusherhack/client/impl/Module_271E7A
      // 18f: iload 16
      // 191: putfield org/rusherhack/client/impl/Module_271E7A.Module_77BB41 I
      // 194: goto 19e
      // 197: checkcast net/minecraft/class_151
      // 19a: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 19d: athrow
      // 19e: aload 5
      // 1a0: checkcast org/rusherhack/client/impl/Module_271E7A
      // 1a3: getfield org/rusherhack/client/impl/Module_271E7A.Module_E23B24 Lorg/rusherhack/core/setting/BooleanSetting;
      // 1a6: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1a9: checkcast java/lang/Boolean
      // 1ac: invokestatic java/lang/Boolean.booleanValue ()Z
      // 1af: aload 4
      // 1b1: ifnull 219
      // 1b4: ifeq 208
      // 1b7: goto 1c1
      // 1ba: checkcast net/minecraft/class_151
      // 1bd: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c0: athrow
      // 1c1: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1c4: checkcast net/minecraft/class_310
      // 1c7: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1ca: checkcast org/rusherhack/client/api/accessors/entity/IMixinLocalPlayer
      // 1cd: invokestatic org/rusherhack/client/api/accessors/entity/IMixinLocalPlayer.invokeCanStartSprinting ()Z
      // 1d0: aload 4
      // 1d2: ifnull 219
      // 1d5: goto 1df
      // 1d8: checkcast net/minecraft/class_151
      // 1db: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1de: athrow
      // 1df: ifeq 208
      // 1e2: goto 1ec
      // 1e5: checkcast net/minecraft/class_151
      // 1e8: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1eb: athrow
      // 1ec: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1ef: checkcast net/minecraft/class_310
      // 1f2: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1f5: bipush 4
      // 1f6: bipush 5
      // 1f7: ixor
      // 1f8: dup
      // 1f9: dup
      // 1fa: pop2
      // 1fb: invokestatic net/minecraft/class_746.method_5728 (Z)V
      // 1fe: goto 208
      // 201: checkcast net/minecraft/class_151
      // 204: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 207: athrow
      // 208: aload 5
      // 20a: checkcast org/rusherhack/client/impl/Module_271E7A
      // 20d: getfield org/rusherhack/client/impl/Module_271E7A.C_0247 Lorg/rusherhack/core/setting/EnumSetting;
      // 210: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 213: checkcast org/rusherhack/client/impl/C_022A
      // 216: invokestatic org/rusherhack/client/impl/C_022A.ordinal ()I
      // 219: tableswitch 2670 0 3 31 1496 2156 2608
      // 238: aload 1
      // 239: bipush 0
      // 23a: ifne c46
      // 23d: invokestatic org/rusherhack/client/api/events/player/EventMove.getMotion ()Lnet/minecraft/class_243;
      // 240: astore 6
      // 242: aload 5
      // 244: aload 6
      // 246: dup
      // 247: dup_x1
      // 248: checkcast net/minecraft/class_243
      // 24b: getfield net/minecraft/class_243.field_1352 D
      // 24e: pop2
      // 24f: checkcast net/minecraft/class_243
      // 252: getfield net/minecraft/class_243.field_1351 D
      // 255: dstore 8
      // 257: checkcast net/minecraft/class_243
      // 25a: getfield net/minecraft/class_243.field_1350 D
      // 25d: pop2
      // 25e: checkcast org/rusherhack/client/impl/Module_271E7A
      // 261: getfield org/rusherhack/client/impl/Module_271E7A.Rusherhack$111 Lorg/rusherhack/core/setting/BooleanSetting;
      // 264: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 267: checkcast java/lang/Boolean
      // 26a: invokestatic java/lang/Boolean.booleanValue ()Z
      // 26d: aload 4
      // 26f: ifnull 2f2
      // 272: ifeq 2c5
      // 275: goto 27f
      // 278: checkcast net/minecraft/class_151
      // 27b: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 27e: athrow
      // 27f: aload 5
      // 281: checkcast org/rusherhack/client/impl/Module_271E7A
      // 284: getfield org/rusherhack/client/impl/Module_271E7A.ɕ Lorg/rusherhack/core/setting/BooleanSetting;
      // 287: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 28a: checkcast java/lang/Boolean
      // 28d: invokestatic java/lang/Boolean.booleanValue ()Z
      // 290: aload 4
      // 292: ifnull 2f2
      // 295: goto 29f
      // 298: checkcast net/minecraft/class_151
      // 29b: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 29e: athrow
      // 29f: ifne 2c5
      // 2a2: goto 2ac
      // 2a5: checkcast net/minecraft/class_151
      // 2a8: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2ab: athrow
      // 2ac: aload 5
      // 2ae: ldc_w 1.08
      // 2b1: fstore 17
      // 2b3: checkcast org/rusherhack/client/impl/Module_271E7A
      // 2b6: fload 17
      // 2b8: putfield org/rusherhack/client/impl/Module_271E7A.CommandImpl9 F
      // 2bb: goto 2c5
      // 2be: checkcast net/minecraft/class_151
      // 2c1: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2c4: athrow
      // 2c5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2c8: checkcast net/minecraft/class_310
      // 2cb: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2ce: invokestatic net/minecraft/class_746.method_23318 ()D
      // 2d1: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2d4: checkcast net/minecraft/class_310
      // 2d7: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2da: invokestatic net/minecraft/class_746.method_23318 ()D
      // 2dd: d2i
      // 2de: i2d
      // 2df: dsub
      // 2e0: bipush 3
      // 2e1: bipush 1
      // 2e2: dup
      // 2e3: pop2
      // 2e4: invokestatic org/rusherhack/core/utils/MathUtils.round (DI)D
      // 2e7: ldc2_w 0.138
      // 2ea: bipush 3
      // 2eb: bipush 1
      // 2ec: dup
      // 2ed: pop2
      // 2ee: invokestatic org/rusherhack/core/utils/MathUtils.round (DI)D
      // 2f1: dcmpl
      // 2f2: aload 4
      // 2f4: ifnull 358
      // 2f7: ifne 350
      // 2fa: goto 304
      // 2fd: checkcast net/minecraft/class_151
      // 300: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 303: athrow
      // 304: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 307: checkcast net/minecraft/class_310
      // 30a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 30d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 310: checkcast net/minecraft/class_310
      // 313: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 316: invokestatic net/minecraft/class_746.method_18798 ()Lnet/minecraft/class_243;
      // 319: checkcast net/minecraft/class_243
      // 31c: getfield net/minecraft/class_243.field_1352 D
      // 31f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 322: checkcast net/minecraft/class_310
      // 325: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 328: invokestatic net/minecraft/class_746.method_18798 ()Lnet/minecraft/class_243;
      // 32b: checkcast net/minecraft/class_243
      // 32e: getfield net/minecraft/class_243.field_1351 D
      // 331: dconst_1
      // 332: dsub
      // 333: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 336: checkcast net/minecraft/class_310
      // 339: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 33c: invokestatic net/minecraft/class_746.method_18798 ()Lnet/minecraft/class_243;
      // 33f: checkcast net/minecraft/class_243
      // 342: getfield net/minecraft/class_243.field_1350 D
      // 345: invokestatic net/minecraft/class_746.method_18800 (DDD)V
      // 348: dload 8
      // 34a: ldc2_w 0.0931
      // 34d: dsub
      // 34e: dstore 8
      // 350: aload 5
      // 352: checkcast org/rusherhack/client/impl/Module_271E7A
      // 355: getfield org/rusherhack/client/impl/Module_271E7A.ң I
      // 358: bipush 2
      // 359: bipush 1
      // 35a: dup
      // 35b: pop2
      // 35c: aload 4
      // 35e: ifnull 59b
      // 361: if_icmpne 580
      // 364: goto 36e
      // 367: checkcast net/minecraft/class_151
      // 36a: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 36d: athrow
      // 36e: aload 0
      // 36f: invokestatic org/rusherhack/client/api/utils/objects/PlayerInput.hasHorizontalInput ()Z
      // 372: aload 4
      // 374: ifnull 588
      // 377: goto 381
      // 37a: checkcast net/minecraft/class_151
      // 37d: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 380: athrow
      // 381: ifeq 580
      // 384: goto 38e
      // 387: checkcast net/minecraft/class_151
      // 38a: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38d: athrow
      // 38e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 391: checkcast net/minecraft/class_310
      // 394: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 397: checkcast net/minecraft/class_746
      // 39a: getfield net/minecraft/class_746.field_5992 Z
      // 39d: aload 4
      // 39f: ifnull 588
      // 3a2: goto 3ac
      // 3a5: checkcast net/minecraft/class_151
      // 3a8: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3ab: athrow
      // 3ac: ifeq 580
      // 3af: goto 3b9
      // 3b2: checkcast net/minecraft/class_151
      // 3b5: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b8: athrow
      // 3b9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3bc: checkcast net/minecraft/class_310
      // 3bf: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 3c2: invokestatic net/minecraft/class_746.method_5799 ()Z
      // 3c5: aload 4
      // 3c7: ifnull 406
      // 3ca: goto 3d4
      // 3cd: checkcast net/minecraft/class_151
      // 3d0: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3d3: athrow
      // 3d4: ifne 44b
      // 3d7: goto 3e1
      // 3da: checkcast net/minecraft/class_151
      // 3dd: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3e0: athrow
      // 3e1: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3e4: checkcast net/minecraft/class_310
      // 3e7: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 3ea: aload 4
      // 3ec: ifnull 41c
      // 3ef: goto 3f9
      // 3f2: checkcast net/minecraft/class_151
      // 3f5: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3f8: athrow
      // 3f9: invokestatic net/minecraft/class_746.method_5771 ()Z
      // 3fc: goto 406
      // 3ff: checkcast net/minecraft/class_151
      // 402: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 405: athrow
      // 406: ifne 44b
      // 409: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 40c: checkcast net/minecraft/class_310
      // 40f: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 412: goto 41c
      // 415: checkcast net/minecraft/class_151
      // 418: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 41b: athrow
      // 41c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 41f: checkcast net/minecraft/class_310
      // 422: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 425: invokestatic net/minecraft/class_746.method_18798 ()Lnet/minecraft/class_243;
      // 428: checkcast net/minecraft/class_243
      // 42b: getfield net/minecraft/class_243.field_1352 D
      // 42e: ldc2_w 0.39936
      // 431: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 434: checkcast net/minecraft/class_310
      // 437: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 43a: invokestatic net/minecraft/class_746.method_18798 ()Lnet/minecraft/class_243;
      // 43d: checkcast net/minecraft/class_243
      // 440: getfield net/minecraft/class_243.field_1350 D
      // 443: invokestatic net/minecraft/class_746.method_18800 (DDD)V
      // 446: ldc2_w 0.4
      // 449: dstore 8
      // 44b: aload 5
      // 44d: dup
      // 44e: checkcast org/rusherhack/client/impl/Module_271E7A
      // 451: getfield org/rusherhack/client/impl/Module_271E7A.C Z
      // 454: aload 4
      // 456: ifnull 477
      // 459: ifne 476
      // 45c: goto 466
      // 45f: checkcast net/minecraft/class_151
      // 462: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 465: athrow
      // 466: bipush 4
      // 467: bipush 5
      // 468: ixor
      // 469: dup
      // 46a: dup
      // 46b: pop2
      // 46c: goto 47a
      // 46f: checkcast net/minecraft/class_151
      // 472: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 475: athrow
      // 476: bipush 0
      // 477: bipush 1
      // 478: dup
      // 479: pop2
      // 47a: istore 18
      // 47c: checkcast org/rusherhack/client/impl/Module_271E7A
      // 47f: iload 18
      // 481: putfield org/rusherhack/client/impl/Module_271E7A.C Z
      // 484: aload 5
      // 486: checkcast org/rusherhack/client/impl/Module_271E7A
      // 489: getfield org/rusherhack/client/impl/Module_271E7A.ɕ Lorg/rusherhack/core/setting/BooleanSetting;
      // 48c: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 48f: checkcast java/lang/Boolean
      // 492: invokestatic java/lang/Boolean.booleanValue ()Z
      // 495: aload 4
      // 497: ifnull 4c8
      // 49a: ifeq 501
      // 49d: goto 4a7
      // 4a0: checkcast net/minecraft/class_151
      // 4a3: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4a6: athrow
      // 4a7: aload 5
      // 4a9: aload 4
      // 4ab: ifnull 4e7
      // 4ae: goto 4b8
      // 4b1: checkcast net/minecraft/class_151
      // 4b4: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4b7: athrow
      // 4b8: checkcast org/rusherhack/client/impl/Module_271E7A
      // 4bb: getfield org/rusherhack/client/impl/Module_271E7A.C Z
      // 4be: goto 4c8
      // 4c1: checkcast net/minecraft/class_151
      // 4c4: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4c7: athrow
      // 4c8: aload 5
      // 4ca: swap
      // 4cb: ifeq 4ec
      // 4ce: ldc_w 1.08
      // 4d1: fstore 19
      // 4d3: checkcast org/rusherhack/client/impl/Module_271E7A
      // 4d6: fload 19
      // 4d8: putfield org/rusherhack/client/impl/Module_271E7A.CommandImpl9 F
      // 4db: aload 5
      // 4dd: goto 4e7
      // 4e0: checkcast net/minecraft/class_151
      // 4e3: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4e6: athrow
      // 4e7: aload 4
      // 4e9: ifnonnull 503
      // 4ec: fconst_1
      // 4ed: fstore 20
      // 4ef: checkcast org/rusherhack/client/impl/Module_271E7A
      // 4f2: fload 20
      // 4f4: putfield org/rusherhack/client/impl/Module_271E7A.CommandImpl9 F
      // 4f7: goto 501
      // 4fa: checkcast net/minecraft/class_151
      // 4fd: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 500: athrow
      // 501: aload 5
      // 503: dup
      // 504: checkcast org/rusherhack/client/impl/Module_271E7A
      // 507: getfield org/rusherhack/client/impl/Module_271E7A.ElementBaseImpl D
      // 50a: aload 5
      // 50c: checkcast org/rusherhack/client/impl/Module_271E7A
      // 50f: getfield org/rusherhack/client/impl/Module_271E7A.ɕ Lorg/rusherhack/core/setting/BooleanSetting;
      // 512: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 515: checkcast java/lang/Boolean
      // 518: invokestatic java/lang/Boolean.booleanValue ()Z
      // 51b: aload 4
      // 51d: ifnull 55d
      // 520: ifeq 555
      // 523: goto 52d
      // 526: checkcast net/minecraft/class_151
      // 529: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 52c: athrow
      // 52d: aload 5
      // 52f: checkcast org/rusherhack/client/impl/Module_271E7A
      // 532: getfield org/rusherhack/client/impl/Module_271E7A.C Z
      // 535: ifeq 54f
      // 538: goto 542
      // 53b: checkcast net/minecraft/class_151
      // 53e: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 541: athrow
      // 542: ldc2_w 1.9
      // 545: goto 570
      // 548: checkcast net/minecraft/class_151
      // 54b: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 54e: athrow
      // 54f: ldc2_w 1.85
      // 552: goto 570
      // 555: aload 5
      // 557: checkcast org/rusherhack/client/impl/Module_271E7A
      // 55a: getfield org/rusherhack/client/impl/Module_271E7A.C Z
      // 55d: ifeq 56d
      // 560: ldc2_w 1.55
      // 563: goto 570
      // 566: checkcast net/minecraft/class_151
      // 569: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 56c: athrow
      // 56d: ldc2_w 1.395
      // 570: dmul
      // 571: dstore 21
      // 573: checkcast org/rusherhack/client/impl/Module_271E7A
      // 576: dload 21
      // 578: putfield org/rusherhack/client/impl/Module_271E7A.ElementBaseImpl D
      // 57b: aload 5
      // 57d: goto 731
      // 580: aload 5
      // 582: checkcast org/rusherhack/client/impl/Module_271E7A
      // 585: getfield org/rusherhack/client/impl/Module_271E7A.ң I
      // 588: aload 4
      // 58a: ifnull 6c5
      // 58d: bipush 3
      // 58e: bipush 1
      // 58f: dup
      // 590: pop2
      // 591: goto 59b
      // 594: checkcast net/minecraft/class_151
      // 597: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 59a: athrow
      // 59b: if_icmpne 673
      // 59e: ldc2_w 0.66
      // 5a1: aload 5
      // 5a3: checkcast org/rusherhack/client/impl/Module_271E7A
      // 5a6: getfield org/rusherhack/client/impl/Module_271E7A.C_0104 D
      // 5a9: aload 5
      // 5ab: invokestatic org/rusherhack/client/impl/Module_271E7A.b ()D
      // 5ae: dsub
      // 5af: dmul
      // 5b0: dstore 10
      // 5b2: aload 5
      // 5b4: dup
      // 5b5: dup_x1
      // 5b6: checkcast org/rusherhack/client/impl/Module_271E7A
      // 5b9: getfield org/rusherhack/client/impl/Module_271E7A.C_0104 D
      // 5bc: dload 10
      // 5be: dsub
      // 5bf: dstore 23
      // 5c1: checkcast org/rusherhack/client/impl/Module_271E7A
      // 5c4: dload 23
      // 5c6: putfield org/rusherhack/client/impl/Module_271E7A.ElementBaseImpl D
      // 5c9: aload 4
      // 5cb: ifnull 5f6
      // 5ce: checkcast org/rusherhack/client/impl/Module_271E7A
      // 5d1: getfield org/rusherhack/client/impl/Module_271E7A.Rusherhack$111 Lorg/rusherhack/core/setting/BooleanSetting;
      // 5d4: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 5d7: checkcast java/lang/Boolean
      // 5da: invokestatic java/lang/Boolean.booleanValue ()Z
      // 5dd: ifeq 72f
      // 5e0: goto 5ea
      // 5e3: checkcast net/minecraft/class_151
      // 5e6: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5e9: athrow
      // 5ea: aload 5
      // 5ec: goto 5f6
      // 5ef: checkcast net/minecraft/class_151
      // 5f2: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5f5: athrow
      // 5f6: dup
      // 5f7: checkcast org/rusherhack/client/impl/Module_271E7A
      // 5fa: getfield org/rusherhack/client/impl/Module_271E7A.C Z
      // 5fd: aload 4
      // 5ff: ifnull 651
      // 602: ifeq 640
      // 605: goto 60f
      // 608: checkcast net/minecraft/class_151
      // 60b: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 60e: athrow
      // 60f: aload 5
      // 611: checkcast org/rusherhack/client/impl/Module_271E7A
      // 614: getfield org/rusherhack/client/impl/Module_271E7A.ɕ Lorg/rusherhack/core/setting/BooleanSetting;
      // 617: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 61a: checkcast java/lang/Boolean
      // 61d: invokestatic java/lang/Boolean.booleanValue ()Z
      // 620: ifeq 63a
      // 623: goto 62d
      // 626: checkcast net/minecraft/class_151
      // 629: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 62c: athrow
      // 62d: ldc_w 1.08
      // 630: goto 664
      // 633: checkcast net/minecraft/class_151
      // 636: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 639: athrow
      // 63a: ldc_w 1.125
      // 63d: goto 664
      // 640: aload 5
      // 642: checkcast org/rusherhack/client/impl/Module_271E7A
      // 645: getfield org/rusherhack/client/impl/Module_271E7A.ɕ Lorg/rusherhack/core/setting/BooleanSetting;
      // 648: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 64b: checkcast java/lang/Boolean
      // 64e: invokestatic java/lang/Boolean.booleanValue ()Z
      // 651: ifeq 661
      // 654: ldc_w 1.05
      // 657: goto 664
      // 65a: checkcast net/minecraft/class_151
      // 65d: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 660: athrow
      // 661: ldc_w 1.0088
      // 664: fstore 25
      // 666: checkcast org/rusherhack/client/impl/Module_271E7A
      // 669: fload 25
      // 66b: putfield org/rusherhack/client/impl/Module_271E7A.CommandImpl9 F
      // 66e: aload 4
      // 670: ifnonnull 72f
      // 673: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 676: checkcast net/minecraft/class_310
      // 679: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 67c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 67f: checkcast net/minecraft/class_310
      // 682: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 685: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 688: checkcast net/minecraft/class_310
      // 68b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 68e: invokestatic net/minecraft/class_746.method_5829 ()Lnet/minecraft/class_238;
      // 691: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 694: checkcast net/minecraft/class_310
      // 697: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 69a: invokestatic net/minecraft/class_746.method_18798 ()Lnet/minecraft/class_243;
      // 69d: checkcast net/minecraft/class_243
      // 6a0: getfield net/minecraft/class_243.field_1351 D
      // 6a3: dconst_0
      // 6a4: dup2_x2
      // 6a5: invokestatic net/minecraft/class_238.method_1012 (DDD)Lnet/minecraft/class_238;
      // 6a8: astore 26
      // 6aa: checkcast net/minecraft/class_1297
      // 6ad: aload 26
      // 6af: checkcast net/minecraft/class_238
      // 6b2: invokestatic net/minecraft/class_638.method_20812 (Lnet/minecraft/class_1297;Lnet/minecraft/class_238;)Ljava/lang/Iterable;
      // 6b5: invokestatic java/lang/Iterable.iterator ()Ljava/util/Iterator;
      // 6b8: invokestatic java/util/Iterator.hasNext ()Z
      // 6bb: goto 6c5
      // 6be: checkcast net/minecraft/class_151
      // 6c1: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6c4: athrow
      // 6c5: aload 4
      // 6c7: ifnull 6f0
      // 6ca: ifne 6f3
      // 6cd: goto 6d7
      // 6d0: checkcast net/minecraft/class_151
      // 6d3: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6d6: athrow
      // 6d7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 6da: checkcast net/minecraft/class_310
      // 6dd: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 6e0: checkcast net/minecraft/class_746
      // 6e3: getfield net/minecraft/class_746.field_5992 Z
      // 6e6: goto 6f0
      // 6e9: checkcast net/minecraft/class_151
      // 6ec: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6ef: athrow
      // 6f0: ifeq 70f
      // 6f3: aload 5
      // 6f5: bipush 4
      // 6f6: bipush 5
      // 6f7: ixor
      // 6f8: dup
      // 6f9: dup
      // 6fa: pop2
      // 6fb: istore 27
      // 6fd: checkcast org/rusherhack/client/impl/Module_271E7A
      // 700: iload 27
      // 702: putfield org/rusherhack/client/impl/Module_271E7A.ң I
      // 705: goto 70f
      // 708: checkcast net/minecraft/class_151
      // 70b: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 70e: athrow
      // 70f: aload 5
      // 711: dup
      // 712: checkcast org/rusherhack/client/impl/Module_271E7A
      // 715: getfield org/rusherhack/client/impl/Module_271E7A.C_0104 D
      // 718: aload 5
      // 71a: checkcast org/rusherhack/client/impl/Module_271E7A
      // 71d: getfield org/rusherhack/client/impl/Module_271E7A.C_0104 D
      // 720: ldc2_w 159.0
      // 723: ddiv
      // 724: dsub
      // 725: dstore 28
      // 727: checkcast org/rusherhack/client/impl/Module_271E7A
      // 72a: dload 28
      // 72c: putfield org/rusherhack/client/impl/Module_271E7A.ElementBaseImpl D
      // 72f: aload 5
      // 731: aload 5
      // 733: checkcast org/rusherhack/client/impl/Module_271E7A
      // 736: getfield org/rusherhack/client/impl/Module_271E7A.ElementBaseImpl D
      // 739: aload 5
      // 73b: invokestatic org/rusherhack/client/impl/Module_271E7A.b ()D
      // 73e: invokestatic java/lang/Math.max (DD)D
      // 741: aload 5
      // 743: checkcast org/rusherhack/client/impl/Module_271E7A
      // 746: getfield org/rusherhack/client/impl/Module_271E7A.ɕ Lorg/rusherhack/core/setting/BooleanSetting;
      // 749: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 74c: checkcast java/lang/Boolean
      // 74f: invokestatic java/lang/Boolean.booleanValue ()Z
      // 752: aload 4
      // 754: ifnull 776
      // 757: ifeq 78c
      // 75a: goto 764
      // 75d: checkcast net/minecraft/class_151
      // 760: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 763: athrow
      // 764: aload 5
      // 766: checkcast org/rusherhack/client/impl/Module_271E7A
      // 769: getfield org/rusherhack/client/impl/Module_271E7A.C Z
      // 76c: goto 776
      // 76f: checkcast net/minecraft/class_151
      // 772: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 775: athrow
      // 776: ifeq 786
      // 779: ldc2_w 0.983
      // 77c: goto 78d
      // 77f: checkcast net/minecraft/class_151
      // 782: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 785: athrow
      // 786: ldc2_w 0.975
      // 789: goto 78d
      // 78c: dconst_1
      // 78d: dmul
      // 78e: dstore 30
      // 790: checkcast org/rusherhack/client/impl/Module_271E7A
      // 793: dload 30
      // 795: putfield org/rusherhack/client/impl/Module_271E7A.ElementBaseImpl D
      // 798: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 79b: checkcast net/minecraft/class_310
      // 79e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 7a1: invokestatic net/minecraft/class_746.method_36454 ()F
      // 7a4: aload 5
      // 7a6: checkcast org/rusherhack/client/impl/Module_271E7A
      // 7a9: getfield org/rusherhack/client/impl/Module_271E7A.ElementBaseImpl D
      // 7ac: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getDirectionalSpeed (FD)[D
      // 7af: astore 10
      // 7b1: aload 5
      // 7b3: new net/minecraft/class_243
      // 7b6: aload 1
      // 7b7: dup_x1
      // 7b8: dup
      // 7b9: pop2
      // 7ba: dup
      // 7bb: aload 10
      // 7bd: bipush 3
      // 7be: bipush 2
      // 7bf: ishr
      // 7c0: bipush 1
      // 7c1: dup
      // 7c2: pop2
      // 7c3: daload
      // 7c4: dload 8
      // 7c6: aload 10
      // 7c8: bipush 2
      // 7c9: bipush 3
      // 7ca: ixor
      // 7cb: dup
      // 7cc: dup
      // 7cd: pop2
      // 7ce: daload
      // 7cf: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 7d2: checkcast net/minecraft/class_243
      // 7d5: invokestatic org/rusherhack/client/api/events/player/EventMove.setMotion (Lnet/minecraft/class_243;)V
      // 7d8: dup
      // 7d9: checkcast org/rusherhack/client/impl/Module_271E7A
      // 7dc: getfield org/rusherhack/client/impl/Module_271E7A.ң I
      // 7df: bipush 3
      // 7e0: bipush 1
      // 7e1: ishr
      // 7e2: dup
      // 7e3: dup
      // 7e4: pop2
      // 7e5: iadd
      // 7e6: istore 32
      // 7e8: checkcast org/rusherhack/client/impl/Module_271E7A
      // 7eb: iload 32
      // 7ed: putfield org/rusherhack/client/impl/Module_271E7A.ң I
      // 7f0: return
      // 7f1: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 7f4: checkcast net/minecraft/class_310
      // 7f7: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 7fa: checkcast net/minecraft/class_746
      // 7fd: getfield net/minecraft/class_746.field_5976 Z
      // 800: aload 4
      // 802: ifnull 820
      // 805: ifne a77
      // 808: goto 812
      // 80b: checkcast net/minecraft/class_151
      // 80e: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 811: athrow
      // 812: aload 0
      // 813: invokestatic org/rusherhack/client/api/utils/objects/PlayerInput.hasHorizontalInput ()Z
      // 816: goto 820
      // 819: checkcast net/minecraft/class_151
      // 81c: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 81f: athrow
      // 820: aload 4
      // 822: ifnull 84d
      // 825: ifeq a77
      // 828: goto 832
      // 82b: checkcast net/minecraft/class_151
      // 82e: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 831: athrow
      // 832: aload 5
      // 834: checkcast org/rusherhack/client/impl/Module_271E7A
      // 837: getfield org/rusherhack/client/impl/Module_271E7A.C_01A0 Lorg/rusherhack/core/setting/BooleanSetting;
      // 83a: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 83d: checkcast java/lang/Boolean
      // 840: invokestatic java/lang/Boolean.booleanValue ()Z
      // 843: goto 84d
      // 846: checkcast net/minecraft/class_151
      // 849: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 84c: athrow
      // 84d: aload 4
      // 84f: ifnull 8a2
      // 852: ifeq 88c
      // 855: goto 85f
      // 858: checkcast net/minecraft/class_151
      // 85b: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 85e: athrow
      // 85f: aload 5
      // 861: aload 4
      // 863: ifnull a79
      // 866: goto 870
      // 869: checkcast net/minecraft/class_151
      // 86c: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 86f: athrow
      // 870: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 873: checkcast net/minecraft/class_310
      // 876: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 879: checkcast net/minecraft/class_746
      // 87c: invokestatic org/rusherhack/client/impl/Module_271E7A.Ŝ (Lnet/minecraft/class_746;)Z
      // 87f: ifeq a77
      // 882: goto 88c
      // 885: checkcast net/minecraft/class_151
      // 888: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 88b: athrow
      // 88c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 88f: checkcast net/minecraft/class_310
      // 892: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 895: invokestatic net/minecraft/class_746.method_24828 ()Z
      // 898: goto 8a2
      // 89b: checkcast net/minecraft/class_151
      // 89e: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8a1: athrow
      // 8a2: aload 4
      // 8a4: ifnull 8c6
      // 8a7: ifeq a31
      // 8aa: goto 8b4
      // 8ad: checkcast net/minecraft/class_151
      // 8b0: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8b3: athrow
      // 8b4: aload 5
      // 8b6: checkcast org/rusherhack/client/impl/Module_271E7A
      // 8b9: getfield org/rusherhack/client/impl/Module_271E7A.ң I
      // 8bc: goto 8c6
      // 8bf: checkcast net/minecraft/class_151
      // 8c2: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8c5: athrow
      // 8c6: bipush 2
      // 8c7: bipush 1
      // 8c8: dup
      // 8c9: pop2
      // 8ca: aload 4
      // 8cc: ifnull 97e
      // 8cf: if_icmpne 963
      // 8d2: goto 8dc
      // 8d5: checkcast net/minecraft/class_151
      // 8d8: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8db: athrow
      // 8dc: aload 5
      // 8de: dup
      // 8df: aload 4
      // 8e1: ifnull 93a
      // 8e4: goto 8ee
      // 8e7: checkcast net/minecraft/class_151
      // 8ea: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8ed: athrow
      // 8ee: fconst_1
      // 8ef: fstore 33
      // 8f1: checkcast org/rusherhack/client/impl/Module_271E7A
      // 8f4: fload 33
      // 8f6: putfield org/rusherhack/client/impl/Module_271E7A.CommandImpl9 F
      // 8f9: checkcast org/rusherhack/client/impl/Module_271E7A
      // 8fc: getfield org/rusherhack/client/impl/Module_271E7A.Module_77BB41 I
      // 8ff: aload 5
      // 901: swap
      // 902: ifle 92f
      // 905: goto 90f
      // 908: checkcast net/minecraft/class_151
      // 90b: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 90e: athrow
      // 90f: aload 5
      // 911: invokestatic org/rusherhack/client/impl/Module_271E7A.b ()D
      // 914: dstore 34
      // 916: checkcast org/rusherhack/client/impl/Module_271E7A
      // 919: dload 34
      // 91b: putfield org/rusherhack/client/impl/Module_271E7A.ElementBaseImpl D
      // 91e: aload 5
      // 920: aload 4
      // 922: ifnonnull 950
      // 925: goto 92f
      // 928: checkcast net/minecraft/class_151
      // 92b: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 92e: athrow
      // 92f: dup
      // 930: goto 93a
      // 933: checkcast net/minecraft/class_151
      // 936: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 939: athrow
      // 93a: checkcast org/rusherhack/client/impl/Module_271E7A
      // 93d: getfield org/rusherhack/client/impl/Module_271E7A.ElementBaseImpl D
      // 940: ldc2_w 2.149
      // 943: dmul
      // 944: dstore 36
      // 946: checkcast org/rusherhack/client/impl/Module_271E7A
      // 949: dload 36
      // 94b: putfield org/rusherhack/client/impl/Module_271E7A.ElementBaseImpl D
      // 94e: aload 5
      // 950: bipush 3
      // 951: bipush 1
      // 952: dup
      // 953: pop2
      // 954: istore 38
      // 956: checkcast org/rusherhack/client/impl/Module_271E7A
      // 959: iload 38
      // 95b: putfield org/rusherhack/client/impl/Module_271E7A.ң I
      // 95e: aload 5
      // 960: goto a40
      // 963: aload 5
      // 965: checkcast org/rusherhack/client/impl/Module_271E7A
      // 968: getfield org/rusherhack/client/impl/Module_271E7A.ң I
      // 96b: aload 4
      // 96d: ifnull 9ab
      // 970: bipush 3
      // 971: bipush 1
      // 972: dup
      // 973: pop2
      // 974: goto 97e
      // 977: checkcast net/minecraft/class_151
      // 97a: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 97d: athrow
      // 97e: if_icmpne a3e
      // 981: aload 5
      // 983: aload 4
      // 985: ifnull 9d9
      // 988: goto 992
      // 98b: checkcast net/minecraft/class_151
      // 98e: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 991: athrow
      // 992: checkcast org/rusherhack/client/impl/Module_271E7A
      // 995: getfield org/rusherhack/client/impl/Module_271E7A.Rusherhack$111 Lorg/rusherhack/core/setting/BooleanSetting;
      // 998: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 99b: checkcast java/lang/Boolean
      // 99e: invokestatic java/lang/Boolean.booleanValue ()Z
      // 9a1: goto 9ab
      // 9a4: checkcast net/minecraft/class_151
      // 9a7: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9aa: athrow
      // 9ab: aload 5
      // 9ad: swap
      // 9ae: ifeq 9de
      // 9b1: fconst_1
      // 9b2: new java/util/Random
      // 9b5: dup
      // 9b6: invokespecial java/util/Random.<init> ()V
      // 9b9: invokestatic java/util/Random.nextFloat ()F
      // 9bc: fadd
      // 9bd: ldc_w 1.2
      // 9c0: invokestatic java/lang/Math.max (FF)F
      // 9c3: fstore 39
      // 9c5: checkcast org/rusherhack/client/impl/Module_271E7A
      // 9c8: fload 39
      // 9ca: putfield org/rusherhack/client/impl/Module_271E7A.CommandImpl9 F
      // 9cd: aload 5
      // 9cf: goto 9d9
      // 9d2: checkcast net/minecraft/class_151
      // 9d5: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9d8: athrow
      // 9d9: aload 4
      // 9db: ifnonnull 9f5
      // 9de: fconst_1
      // 9df: fstore 40
      // 9e1: checkcast org/rusherhack/client/impl/Module_271E7A
      // 9e4: fload 40
      // 9e6: putfield org/rusherhack/client/impl/Module_271E7A.CommandImpl9 F
      // 9e9: aload 5
      // 9eb: goto 9f5
      // 9ee: checkcast net/minecraft/class_151
      // 9f1: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9f4: athrow
      // 9f5: bipush 2
      // 9f6: bipush 1
      // 9f7: dup
      // 9f8: pop2
      // 9f9: istore 41
      // 9fb: checkcast org/rusherhack/client/impl/Module_271E7A
      // 9fe: iload 41
      // a00: putfield org/rusherhack/client/impl/Module_271E7A.ң I
      // a03: ldc2_w 0.66
      // a06: aload 5
      // a08: checkcast org/rusherhack/client/impl/Module_271E7A
      // a0b: getfield org/rusherhack/client/impl/Module_271E7A.C_0104 D
      // a0e: aload 5
      // a10: invokestatic org/rusherhack/client/impl/Module_271E7A.b ()D
      // a13: dsub
      // a14: dmul
      // a15: dstore 6
      // a17: aload 5
      // a19: dup
      // a1a: dup_x1
      // a1b: checkcast org/rusherhack/client/impl/Module_271E7A
      // a1e: getfield org/rusherhack/client/impl/Module_271E7A.C_0104 D
      // a21: dload 6
      // a23: dsub
      // a24: dstore 42
      // a26: checkcast org/rusherhack/client/impl/Module_271E7A
      // a29: dload 42
      // a2b: putfield org/rusherhack/client/impl/Module_271E7A.ElementBaseImpl D
      // a2e: goto a40
      // a31: aload 5
      // a33: fconst_1
      // a34: fstore 44
      // a36: checkcast org/rusherhack/client/impl/Module_271E7A
      // a39: fload 44
      // a3b: putfield org/rusherhack/client/impl/Module_271E7A.CommandImpl9 F
      // a3e: aload 5
      // a40: aload 5
      // a42: checkcast org/rusherhack/client/impl/Module_271E7A
      // a45: getfield org/rusherhack/client/impl/Module_271E7A.ElementBaseImpl D
      // a48: aload 5
      // a4a: invokestatic org/rusherhack/client/impl/Module_271E7A.b ()D
      // a4d: invokestatic java/lang/Math.max (DD)D
      // a50: dstore 45
      // a52: checkcast org/rusherhack/client/impl/Module_271E7A
      // a55: dload 45
      // a57: putfield org/rusherhack/client/impl/Module_271E7A.ElementBaseImpl D
      // a5a: aload 0
      // a5b: aload 1
      // a5c: aload 5
      // a5e: dup_x2
      // a5f: checkcast org/rusherhack/client/impl/Module_271E7A
      // a62: getfield org/rusherhack/client/impl/Module_271E7A.ElementBaseImpl D
      // a65: astore 47
      // a67: astore 48
      // a69: checkcast org/rusherhack/client/api/utils/objects/PlayerInput
      // a6c: aload 48
      // a6e: checkcast org/rusherhack/client/api/events/player/EventMove
      // a71: aload 47
      // a73: invokestatic org/rusherhack/client/impl/Module_271E7A.C_043C (Lorg/rusherhack/client/api/utils/objects/PlayerInput;Lorg/rusherhack/client/api/events/player/EventMove;D)V
      // a76: return
      // a77: aload 5
      // a79: fconst_1
      // a7a: fstore 49
      // a7c: checkcast org/rusherhack/client/impl/Module_271E7A
      // a7f: fload 49
      // a81: putfield org/rusherhack/client/impl/Module_271E7A.CommandImpl9 F
      // a84: return
      // a85: aload 0
      // a86: invokestatic org/rusherhack/client/api/utils/objects/PlayerInput.hasHorizontalInput ()Z
      // a89: aload 4
      // a8b: ifnull ab4
      // a8e: ifeq c2e
      // a91: goto a9b
      // a94: checkcast net/minecraft/class_151
      // a97: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a9a: athrow
      // a9b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // a9e: checkcast net/minecraft/class_310
      // aa1: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // aa4: checkcast net/minecraft/class_746
      // aa7: getfield net/minecraft/class_746.field_5976 Z
      // aaa: goto ab4
      // aad: checkcast net/minecraft/class_151
      // ab0: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ab3: athrow
      // ab4: aload 4
      // ab6: ifnull ad4
      // ab9: ifne c87
      // abc: goto ac6
      // abf: checkcast net/minecraft/class_151
      // ac2: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ac5: athrow
      // ac6: aload 0
      // ac7: invokestatic org/rusherhack/client/api/utils/objects/PlayerInput.sneaking ()Z
      // aca: goto ad4
      // acd: checkcast net/minecraft/class_151
      // ad0: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ad3: athrow
      // ad4: aload 4
      // ad6: ifnull afc
      // ad9: ifne c87
      // adc: goto ae6
      // adf: checkcast net/minecraft/class_151
      // ae2: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ae5: athrow
      // ae6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // ae9: checkcast net/minecraft/class_310
      // aec: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // aef: invokestatic net/minecraft/class_746.method_24828 ()Z
      // af2: goto afc
      // af5: checkcast net/minecraft/class_151
      // af8: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // afb: athrow
      // afc: aload 4
      // afe: ifnull b2c
      // b01: ifeq be4
      // b04: goto b0e
      // b07: checkcast net/minecraft/class_151
      // b0a: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b0d: athrow
      // b0e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // b11: checkcast net/minecraft/class_310
      // b14: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // b17: checkcast net/minecraft/class_746
      // b1a: getfield net/minecraft/class_746.field_6012 I
      // b1d: bipush 2
      // b1e: bipush 1
      // b1f: dup
      // b20: pop2
      // b21: irem
      // b22: goto b2c
      // b25: checkcast net/minecraft/class_151
      // b28: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b2b: athrow
      // b2c: aload 5
      // b2e: swap
      // b2f: aload 4
      // b31: ifnull b88
      // b34: ifne b6c
      // b37: goto b41
      // b3a: checkcast net/minecraft/class_151
      // b3d: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b40: athrow
      // b41: fconst_1
      // b42: fstore 50
      // b44: checkcast org/rusherhack/client/impl/Module_271E7A
      // b47: fload 50
      // b49: putfield org/rusherhack/client/impl/Module_271E7A.CommandImpl9 F
      // b4c: aload 5
      // b4e: dup
      // b4f: bipush 2
      // b50: bipush 1
      // b51: dup
      // b52: pop2
      // b53: istore 51
      // b55: checkcast org/rusherhack/client/impl/Module_271E7A
      // b58: iload 51
      // b5a: putfield org/rusherhack/client/impl/Module_271E7A.ң I
      // b5d: aload 4
      // b5f: ifnonnull bd0
      // b62: goto b6c
      // b65: checkcast net/minecraft/class_151
      // b68: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b6b: athrow
      // b6c: checkcast org/rusherhack/client/impl/Module_271E7A
      // b6f: getfield org/rusherhack/client/impl/Module_271E7A.Rusherhack$111 Lorg/rusherhack/core/setting/BooleanSetting;
      // b72: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // b75: checkcast java/lang/Boolean
      // b78: invokestatic java/lang/Boolean.booleanValue ()Z
      // b7b: aload 5
      // b7d: swap
      // b7e: goto b88
      // b81: checkcast net/minecraft/class_151
      // b84: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b87: athrow
      // b88: ifeq ba9
      // b8b: ldc_w 1.2
      // b8e: fstore 52
      // b90: checkcast org/rusherhack/client/impl/Module_271E7A
      // b93: fload 52
      // b95: putfield org/rusherhack/client/impl/Module_271E7A.CommandImpl9 F
      // b98: aload 5
      // b9a: aload 4
      // b9c: ifnonnull bc0
      // b9f: goto ba9
      // ba2: checkcast net/minecraft/class_151
      // ba5: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ba8: athrow
      // ba9: fconst_1
      // baa: fstore 53
      // bac: checkcast org/rusherhack/client/impl/Module_271E7A
      // baf: fload 53
      // bb1: putfield org/rusherhack/client/impl/Module_271E7A.CommandImpl9 F
      // bb4: aload 5
      // bb6: goto bc0
      // bb9: checkcast net/minecraft/class_151
      // bbc: invokestatic org/rusherhack/client/impl/Module_271E7A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // bbf: athrow
      // bc0: bipush 3
      // bc1: bipush 1
      // bc2: dup
      // bc3: pop2
      // bc4: istore 54
      // bc6: checkcast org/rusherhack/client/impl/Module_271E7A
      // bc9: iload 54
      // bcb: putfield org/rusherhack/client/impl/Module_271E7A.ң I
      // bce: aload 5
      // bd0: aload 5
      // bd2: invokestatic org/rusherhack/client/impl/Module_271E7A.b ()D
      // bd5: dstore 55
      // bd7: checkcast org/rusherhack/client/impl/Module_271E7A
      // bda: dload 55
      // bdc: putfield org/rusherhack/client/impl/Module_271E7A.ElementBaseImpl D
      // bdf: aload 5
      // be1: goto bf7
      // be4: aload 5
      // be6: dup
      // be7: bipush 2
      // be8: bipush 5
      // be9: iand
      // bea: bipush 1
      // beb: dup
      // bec: pop2
      // bed: istore 57
      // bef: checkcast org/rusherhack/client/impl/Module_271E7A
      // bf2: iload 57
      // bf4: putfield org/rusherhack/client/impl/Module_271E7A.ң I
      // bf7: aload 5
      // bf9: checkcast org/rusherhack/client/impl/Module_271E7A
      // bfc: getfield org/rusherhack/client/impl/Module_271E7A.ElementBaseImpl D
      // bff: aload 5
      // c01: invokestatic org/rusherhack/client/impl/Module_271E7A.b ()D
      // c04: invokestatic java/lang/Math.max (DD)D
      // c07: dstore 58
      // c09: checkcast org/rusherhack/client/impl/Module_271E7A
      // c0c: dload 58
      // c0e: putfield org/rusherhack/client/impl/Module_271E7A.ElementBaseImpl D
      // c11: aload 0
      // c12: aload 1
      // c13: aload 5
      // c15: dup_x2
      // c16: checkcast org/rusherhack/client/impl/Module_271E7A
      // c19: getfield org/rusherhack/client/impl/Module_271E7A.ElementBaseImpl D
      // c1c: astore 60
      // c1e: astore 61
      // c20: checkcast org/rusherhack/client/api/utils/objects/PlayerInput
      // c23: aload 61
      // c25: checkcast org/rusherhack/client/api/events/player/EventMove
      // c28: aload 60
      // c2a: invokestatic org/rusherhack/client/impl/Module_271E7A.C_043C (Lorg/rusherhack/client/api/utils/objects/PlayerInput;Lorg/rusherhack/client/api/events/player/EventMove;D)V
      // c2d: return
      // c2e: aload 1
      // c2f: new net/minecraft/class_243
      // c32: dup
      // c33: aload 1
      // c34: invokestatic org/rusherhack/client/api/events/player/EventMove.getMotion ()Lnet/minecraft/class_243;
      // c37: invokestatic net/minecraft/class_243.method_10214 ()D
      // c3a: dconst_0
      // c3b: dup2_x2
      // c3c: invokespecial net/minecraft/class_243.<init> (DDD)V
      // c3f: checkcast net/minecraft/class_243
      // c42: invokestatic org/rusherhack/client/api/events/player/EventMove.setMotion (Lnet/minecraft/class_243;)V
      // c45: return
      // c46: goto 239
      // c49: aload 5
      // c4b: aload 0
      // c4c: aload 1
      // c4d: aload 5
      // c4f: checkcast org/rusherhack/client/impl/Module_271E7A
      // c52: getfield org/rusherhack/client/impl/Module_271E7A.ArgImpl15 Lorg/rusherhack/core/setting/NumberSetting;
      // c55: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // c58: checkcast java/lang/Float
      // c5b: invokestatic java/lang/Float.floatValue ()F
      // c5e: ldc_w 5.0
      // c61: fdiv
      // c62: f2d
      // c63: astore 62
      // c65: astore 63
      // c67: checkcast org/rusherhack/client/api/utils/objects/PlayerInput
      // c6a: aload 63
      // c6c: checkcast org/rusherhack/client/api/events/player/EventMove
      // c6f: aload 62
      // c71: invokestatic org/rusherhack/client/impl/Module_271E7A.C_043C (Lorg/rusherhack/client/api/utils/objects/PlayerInput;Lorg/rusherhack/client/api/events/player/EventMove;D)V
      // c74: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // c77: checkcast net/minecraft/class_310
      // c7a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // c7d: aload 1
      // c7e: invokestatic org/rusherhack/client/api/events/player/EventMove.getMotion ()Lnet/minecraft/class_243;
      // c81: checkcast net/minecraft/class_243
      // c84: invokestatic net/minecraft/class_746.method_18799 (Lnet/minecraft/class_243;)V
      // c87: return
   }

   public Module_271E7A() {
      super(Scrollbar.$("o>Y+X"), InputBuilder.$("gYQLPZ\u0014\\D\t@AQ\tDEUPQ["), ModuleCategory.MOVEMENT);
      String var10003 = InputBuilder.$("g]F@W]");
      int var10004 = 3 ^ 3;
      boolean var10006 = true;
      (new BooleanSetting(var10003, Boolean.valueOf((var10004 != 0)))).ɕ = BooleanSetting.setVisibility(() -> {
         C_022A var10001 = (C_022A)Setting.getValue();
         return C_022A.equals(C_022A.STRAFE);
      });
      var10003 = Scrollbar.$("\u0001R\tN!I X\u001dH<U-H");
      var10004 = 3 & 4;
      var10006 = true;
      (new BooleanSetting(var10003, Boolean.valueOf((var10004 != 0)))).C_01A0 = BooleanSetting.setVisibility(() -> {
         C_022A var10001 = (C_022A)Setting.getValue();
         return C_022A.equals(C_022A.ON_GROUND);
      });
      (new NumberSetting<Float>(InputBuilder.$("zDLQM"), 5.0F, 0.0F, 10.0F)).ArgImpl15 = NumberSetting.setVisibility(() -> {
         C_022A var10001 = (C_022A)Setting.getValue();
         return C_022A.equals(C_022A.VANILLA);
      });
      String var10005 = Scrollbar.$("h'Q+N");
      int var10008 = 2 ^ 3;
      (new BooleanSetting(var10005, true ^ true)).Rusherhack$111 = BooleanSetting.setVisibility(() -> {
         Setting[] var3 = Ű.Ã();
         C_022A var10001 = (C_022A)Setting.getValue();
         boolean var10002 = C_022A.equals(C_022A.VANILLA);
         if (var3 != null) {
            if (!var10002) {
               EnumSetting var5 = this.C_0247;
               C_022A var10003x = (C_022A)Setting.getValue();
               boolean var10004x = C_022A.equals(C_022A.ENTITY);
               if (var3 == null) {
                  return (boolean)var5;
               }

               if (!var10004x) {
                  int var10006x = 5 >> 2;
                  return (5 >> 2 != 0);
               }
            }

            var10002 = false;
            boolean var4 = true;
         }

         return var10002;
      });
      String var14 = InputBuilder.$("u\\@FgYF@Z]");
      int var10009 = 3 & 4;
      int var10011 = 1;
      this.Module_E23B24 = new BooleanSetting(var14, Boolean.valueOf((var10009 != 0)));
      String var10007 = Scrollbar.$("k/H+N");
      var10008 = 3 >> 2;
      int var10010 = 1;
      (new BooleanSetting(var10007, Boolean.valueOf((var10008 != 0)))).Ɵ = BooleanSetting.setVisibility(() -> {
         Setting[] var3 = Ű.Ã();
         C_022A var10001 = (C_022A)Setting.getValue();
         if (!C_022A.equals(C_022A.ENTITY)) {
            int var4 = 3 & 5;
            return true & true;
         } else {
            boolean var10004x = true;
            return false;
         }
      });
      var10011 = 3 & 4;
      int var10013 = 3 & 4;
      boolean var10015 = true;
      int var7 = var10013;
      this.Module_77BB41 = var7;
      boolean var27 = true;
      int var8 = var10011;
      this.C = (var8 != 0);
      float var9 = 1.0F;
      this.CommandImpl9 = var9;
      Ň = this;
      int var16 = 1;
      Setting[] var13 = new Setting[7];
      var16 = true;
      var16 = 3 & 4;
      var10010 = true;
      var13[var16] = this.C_0247;
      var10010 = 3 & 5;
      var13[3 & 5] = this.ɕ;
      boolean var21 = true;
      var13[2] = this.C_01A0;
      var21 = true;
      var13[3] = this.ArgImpl15;
      var21 = true;
      var13[4] = this.Rusherhack$111;
      var21 = true;
      var13[5] = this.Module_E23B24;
      var21 = true;
      var13[6] = this.Ɵ;
      Module.registerSettings(var13);
   }

   static {
      int var10000 = 3 ^ 3;
      boolean var10002 = true;
      helpCommand = (var10000 != 0);
   }

   @Subscribe
   private void C_043C(EventTimerSpeed var1) {
      Module_271E7A var2 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         EventTimerSpeed.setSpeed(var2.CommandImpl9);
      }
   }

   @Override
   public void onEnable() {
      int var10003 = 3 & 4;
      boolean var10007 = true;
      int var7 = 2;
      this.ң = var7;
      boolean var10005 = true;
      helpCommand = (var10003 != 0);
      double var8 = 0.0;
      this.C_0104 = var8;
      double var10 = b();
      this.ElementBaseImpl = var10;
   }

   @Override
   public String getMetadata() {
      return EnumSetting.getDisplayValue();
   }

   private boolean Ŝ(class_746 var1) {
      Setting[] var4 = Ű.Ã();
      class_746 var11 = var1;
      if (var11 == null) {
         int var10000 = 5 >> 3;
         boolean var10002 = true;
         return (var10000 != 0);
      } else {
         class_746.method_24515();
         boolean var10004 = true;
         class_2338 var12 = class_2338.method_10086(2);
         class_638.method_8320(var12);
         class_2350 var9 = class_2350.field_11033;
         class_2338 var10 = var12;
         return class_2680.method_26206(Globals.mc.field_1687, var10, var9);
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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
