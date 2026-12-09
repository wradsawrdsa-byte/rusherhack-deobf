package org.rusherhack.client.impl;

import baritone.api.BaritoneAPI;
import baritone.api.IBaritone;
import baritone.api.IBaritoneProvider;
import baritone.api.behavior.IPathingBehavior;
import baritone.api.pathing.goals.Goal;
import baritone.api.process.ICustomGoalProcess;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.player.EventTravel;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public final class GlobalsImpl15 implements Globals {
   private boolean PopupWindowImpl;
   public static final GlobalsImpl15 Ъ = new GlobalsImpl15();
   private float C_0217;
   public boolean Module_B2AB97;
   private float ShortListHudElementImpl2;
   private static boolean ӛ;
   private static final Map d = new HashMap(13);

   @Subscribe
   private void С(EventPlayerUpdate var1) {
      boolean var4 = Module_ADB0EF();
      GlobalsImpl15 var5 = this;
      Object var10000 = var5.Module_B2AB97;
      if (var4) {
         if (!var5.Module_B2AB97) {
            return;
         }

         var10000 = var5.PopupWindowImpl;
      }

      if (var4) {
         if (var10000 != 0) {
            return;
         }

         var10000 = Globals.mc.field_1724;
         class_746.method_24828();
      }

      label40:
      if (var4) {
         if (var10000 != 0) {
            var10000 = Globals.mc.field_1724;
            boolean var10001 = class_746.method_6128();
            if (!var4) {
               break label40;
            }

            if (!var10001) {
               return;
            }
         }

         var10000 = Ű.ӊ.Module_1ECB3E;
         Timer.passed(500.0);
      }

      if (var10000 != 0) {
         Float var10002 = (Float)Setting.getValue();
         EventPlayerUpdate.setPitch(Float.floatValue());
      }
   }

   @Subscribe
   private void Å(EventMove var1) {
   }

   @Subscribe
   private void Render$4(EventTravel var1) {
      boolean var4 = Module_ADB0EF();
      GlobalsImpl15 var5 = this;
      Object var10000 = var5.Module_B2AB97;
      if (var4) {
         if (!var5.Module_B2AB97) {
            return;
         }

         var10000 = var5.PopupWindowImpl;
      }

      if (var4) {
         if (var10000 != 0) {
            return;
         }

         var10000 = Globals.mc.field_1724;
         class_746.method_24828();
      }

      label40:
      if (var4) {
         if (var10000 != 0) {
            var10000 = Globals.mc.field_1724;
            boolean var10001 = class_746.method_6128();
            if (!var4) {
               break label40;
            }

            if (!var10001) {
               return;
            }
         }

         var10000 = Ű.ӊ.Module_1ECB3E;
         Timer.passed(500.0);
      }

      if (var10000 != 0) {
         Float var10002 = (Float)Setting.getValue();
         EventTravel.setPitch(Float.floatValue());
      }
   }

   static {
      Module_406737(true);
   }

   public GlobalsImpl15() {
      int var10001 = 3 ^ 3;
      int var10003 = 5 >> 3;
      super();
      boolean var10005 = true;
      int var7 = var10003;
      this.Module_B2AB97 = (var7 != 0);
      boolean var9 = true;
      int var8 = var10001;
      this.PopupWindowImpl = (var8 != 0);
   }

   @Subscribe
   private void Ġ(EventUpdate param1) {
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
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:327)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/GlobalsImpl15.Ĉ ()Z
      // 003: istore 4
      // 005: aload 0
      // 006: astore 5
      // 008: getstatic org/rusherhack/client/impl/Ű.ӊ Lorg/rusherhack/client/impl/Ű;
      // 00b: iload 4
      // 00d: ifne 09c
      // 010: ifnull 06d
      // 013: goto 01d
      // 016: checkcast net/minecraft/class_151
      // 019: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 01c: athrow
      // 01d: getstatic org/rusherhack/client/impl/Ű.ӊ Lorg/rusherhack/client/impl/Ű;
      // 020: iload 4
      // 022: ifne 09c
      // 025: goto 02f
      // 028: checkcast net/minecraft/class_151
      // 02b: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 02e: athrow
      // 02f: invokestatic org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 032: ifeq 06d
      // 035: goto 03f
      // 038: checkcast net/minecraft/class_151
      // 03b: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03e: athrow
      // 03f: getstatic org/rusherhack/client/impl/Ű.ӊ Lorg/rusherhack/client/impl/Ű;
      // 042: checkcast org/rusherhack/client/impl/Ű
      // 045: getfield org/rusherhack/client/impl/Ű.Η Lorg/rusherhack/core/setting/BooleanSetting;
      // 048: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 04b: checkcast java/lang/Boolean
      // 04e: iload 4
      // 050: ifne 0b9
      // 053: goto 05d
      // 056: checkcast net/minecraft/class_151
      // 059: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05c: athrow
      // 05d: invokestatic java/lang/Boolean.booleanValue ()Z
      // 060: ifne 0ad
      // 063: goto 06d
      // 066: checkcast net/minecraft/class_151
      // 069: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06c: athrow
      // 06d: aload 5
      // 06f: aload 5
      // 071: bipush 5
      // 072: bipush 3
      // 073: ishr
      // 074: dup_x1
      // 075: bipush 1
      // 076: dup
      // 077: pop2
      // 078: istore 32
      // 07a: checkcast org/rusherhack/client/impl/GlobalsImpl15
      // 07d: iload 32
      // 07f: putfield org/rusherhack/client/impl/GlobalsImpl15.Module_B2AB97 Z
      // 082: bipush 1
      // 083: dup
      // 084: pop2
      // 085: istore 33
      // 087: checkcast org/rusherhack/client/impl/GlobalsImpl15
      // 08a: iload 33
      // 08c: putfield org/rusherhack/client/impl/GlobalsImpl15.PopupWindowImpl Z
      // 08f: getstatic org/rusherhack/client/impl/Ű.ӊ Lorg/rusherhack/client/impl/Ű;
      // 092: goto 09c
      // 095: checkcast net/minecraft/class_151
      // 098: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09b: athrow
      // 09c: bipush 2
      // 09d: bipush 5
      // 09e: iand
      // 09f: bipush 1
      // 0a0: dup
      // 0a1: pop2
      // 0a2: istore 34
      // 0a4: checkcast org/rusherhack/client/impl/Ű
      // 0a7: iload 34
      // 0a9: putfield org/rusherhack/client/impl/Ű.Render$21 Z
      // 0ac: return
      // 0ad: getstatic org/rusherhack/client/impl/Ű.ӊ Lorg/rusherhack/client/impl/Ű;
      // 0b0: checkcast org/rusherhack/client/impl/Ű
      // 0b3: getfield org/rusherhack/client/impl/Ű.PanelItemBaseImpl Lorg/rusherhack/core/setting/EnumSetting;
      // 0b6: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0b9: checkcast org/rusherhack/client/impl/C_01D6
      // 0bc: astore 1
      // 0bd: getstatic org/rusherhack/client/impl/Ű.ӊ Lorg/rusherhack/client/impl/Ű;
      // 0c0: checkcast org/rusherhack/client/impl/Ű
      // 0c3: getfield org/rusherhack/client/impl/Ű.Rusherhack$144 Lorg/rusherhack/core/setting/BooleanSetting;
      // 0c6: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0c9: checkcast java/lang/Boolean
      // 0cc: invokestatic java/lang/Boolean.booleanValue ()Z
      // 0cf: iload 4
      // 0d1: ifne 103
      // 0d4: ifeq 107
      // 0d7: goto 0e1
      // 0da: checkcast net/minecraft/class_151
      // 0dd: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e0: athrow
      // 0e1: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0e4: checkcast net/minecraft/class_310
      // 0e7: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0ea: invokestatic net/minecraft/class_746.method_36454 ()F
      // 0ed: ldc 45.0
      // 0ef: fdiv
      // 0f0: invokestatic java/lang/Math.round (F)I
      // 0f3: bipush 45
      // 0f5: bipush 1
      // 0f6: dup
      // 0f7: pop2
      // 0f8: imul
      // 0f9: goto 103
      // 0fc: checkcast net/minecraft/class_151
      // 0ff: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 102: athrow
      // 103: i2f
      // 104: goto 113
      // 107: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 10a: checkcast net/minecraft/class_310
      // 10d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 110: invokestatic net/minecraft/class_746.method_36454 ()F
      // 113: fstore 7
      // 115: aload 5
      // 117: checkcast org/rusherhack/client/impl/GlobalsImpl15
      // 11a: getfield org/rusherhack/client/impl/GlobalsImpl15.Module_B2AB97 Z
      // 11d: iload 4
      // 11f: ifne 154
      // 122: ifeq 14e
      // 125: goto 12f
      // 128: checkcast net/minecraft/class_151
      // 12b: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12e: athrow
      // 12f: getstatic org/rusherhack/client/impl/Ű.ӊ Lorg/rusherhack/client/impl/Ű;
      // 132: bipush 3
      // 133: bipush 4
      // 134: iand
      // 135: bipush 1
      // 136: dup
      // 137: pop2
      // 138: istore 35
      // 13a: checkcast org/rusherhack/client/impl/Ű
      // 13d: iload 35
      // 13f: putfield org/rusherhack/client/impl/Ű.C_00F0 Z
      // 142: aload 5
      // 144: goto 530
      // 147: checkcast net/minecraft/class_151
      // 14a: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14d: athrow
      // 14e: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 151: invokestatic org/rusherhack/client/api/utils/objects/PlayerInput.hasHorizontalInput ()Z
      // 154: iload 4
      // 156: ifne 176
      // 159: ifne 172
      // 15c: goto 166
      // 15f: checkcast net/minecraft/class_151
      // 162: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 165: athrow
      // 166: aload 5
      // 168: goto 530
      // 16b: checkcast net/minecraft/class_151
      // 16e: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 171: athrow
      // 172: bipush 0
      // 173: bipush 1
      // 174: dup
      // 175: pop2
      // 176: istore 14
      // 178: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 17b: checkcast net/minecraft/class_310
      // 17e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 181: iload 4
      // 183: ifne 1e2
      // 186: invokestatic net/minecraft/class_746.method_6128 ()Z
      // 189: ifne 1d9
      // 18c: goto 196
      // 18f: checkcast net/minecraft/class_151
      // 192: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 195: athrow
      // 196: aload 1
      // 197: getstatic org/rusherhack/client/impl/C_01D6.OFF Lorg/rusherhack/client/impl/C_01D6;
      // 19a: invokestatic org/rusherhack/client/impl/C_01D6.equals (Ljava/lang/Object;)Z
      // 19d: iload 4
      // 19f: ifne 1ca
      // 1a2: goto 1ac
      // 1a5: checkcast net/minecraft/class_151
      // 1a8: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ab: athrow
      // 1ac: ifne 1d9
      // 1af: goto 1b9
      // 1b2: checkcast net/minecraft/class_151
      // 1b5: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b8: athrow
      // 1b9: aload 1
      // 1ba: getstatic org/rusherhack/client/impl/C_01D6.PACKET Lorg/rusherhack/client/impl/C_01D6;
      // 1bd: invokestatic org/rusherhack/client/impl/C_01D6.equals (Ljava/lang/Object;)Z
      // 1c0: goto 1ca
      // 1c3: checkcast net/minecraft/class_151
      // 1c6: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c9: athrow
      // 1ca: ifne 1d9
      // 1cd: aload 5
      // 1cf: goto 530
      // 1d2: checkcast net/minecraft/class_151
      // 1d5: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1d8: athrow
      // 1d9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1dc: checkcast net/minecraft/class_310
      // 1df: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1e2: fload 7
      // 1e4: ldc2_w 3.0
      // 1e7: fconst_1
      // 1e8: fconst_0
      // 1e9: fstore 36
      // 1eb: fstore 37
      // 1ed: dstore 38
      // 1ef: fstore 40
      // 1f1: checkcast net/minecraft/class_746
      // 1f4: fload 40
      // 1f6: dload 38
      // 1f8: fload 37
      // 1fa: fload 36
      // 1fc: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getDirectionalSpeed (Lnet/minecraft/class_746;FDFF)[D
      // 1ff: astore 0
      // 200: getstatic org/rusherhack/client/impl/Ű.ӊ Lorg/rusherhack/client/impl/Ű;
      // 203: checkcast org/rusherhack/client/impl/Ű
      // 206: getfield org/rusherhack/client/impl/Ű.Rusherhack$12 Lorg/rusherhack/core/setting/NumberSetting;
      // 209: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 20c: checkcast java/lang/Double
      // 20f: invokestatic java/lang/Double.doubleValue ()D
      // 212: dstore 8
      // 214: getstatic org/rusherhack/client/impl/Ű.ӊ Lorg/rusherhack/client/impl/Ű;
      // 217: checkcast org/rusherhack/client/impl/Ű
      // 21a: getfield org/rusherhack/client/impl/Ű.Ƽ Lorg/rusherhack/core/setting/NumberSetting;
      // 21d: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 220: checkcast java/lang/Double
      // 223: invokestatic java/lang/Double.doubleValue ()D
      // 226: dstore 10
      // 228: getstatic org/rusherhack/client/impl/Ű.ӊ Lorg/rusherhack/client/impl/Ű;
      // 22b: checkcast org/rusherhack/client/impl/Ű
      // 22e: getfield org/rusherhack/client/impl/Ű.Rusherhack$2 Lorg/rusherhack/core/setting/NumberSetting;
      // 231: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 234: checkcast java/lang/Double
      // 237: invokestatic java/lang/Double.doubleValue ()D
      // 23a: dstore 12
      // 23c: new net/minecraft/class_243
      // 23f: dup
      // 240: aload 0
      // 241: bipush 3
      // 242: bipush 3
      // 243: ixor
      // 244: bipush 1
      // 245: dup
      // 246: pop2
      // 247: daload
      // 248: dconst_0
      // 249: aload 0
      // 24a: bipush 3
      // 24b: bipush 5
      // 24c: iand
      // 24d: dup
      // 24e: dup
      // 24f: pop2
      // 250: daload
      // 251: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 254: invokestatic net/minecraft/class_243.method_1029 ()Lnet/minecraft/class_243;
      // 257: dload 8
      // 259: invokestatic net/minecraft/class_243.method_1021 (D)Lnet/minecraft/class_243;
      // 25c: astore 6
      // 25e: new net/minecraft/class_238
      // 261: dup
      // 262: dconst_0
      // 263: dup2
      // 264: dup2_x2
      // 265: dload 12
      // 267: dconst_0
      // 268: dup2_x2
      // 269: invokespecial net/minecraft/class_238.<init> (DDDDDD)V
      // 26c: dload 10
      // 26e: ldc2_w 2.0
      // 271: ddiv
      // 272: dconst_0
      // 273: dload 10
      // 275: ldc2_w 2.0
      // 278: ddiv
      // 279: invokestatic net/minecraft/class_238.method_1009 (DDD)Lnet/minecraft/class_238;
      // 27c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 27f: checkcast net/minecraft/class_310
      // 282: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 285: invokestatic net/minecraft/class_746.method_73189 ()Lnet/minecraft/class_243;
      // 288: checkcast net/minecraft/class_243
      // 28b: invokestatic net/minecraft/class_238.method_997 (Lnet/minecraft/class_243;)Lnet/minecraft/class_238;
      // 28e: astore 15
      // 290: bipush 3
      // 291: bipush 4
      // 292: iand
      // 293: bipush 1
      // 294: dup
      // 295: pop2
      // 296: istore 16
      // 298: getstatic org/rusherhack/client/impl/Ű.ӊ Lorg/rusherhack/client/impl/Ű;
      // 29b: iload 4
      // 29d: ifne 2cc
      // 2a0: checkcast org/rusherhack/client/impl/Ű
      // 2a3: getfield org/rusherhack/client/impl/Ű.PanelItemBaseImpl Lorg/rusherhack/core/setting/EnumSetting;
      // 2a6: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2a9: checkcast org/rusherhack/client/impl/C_01D6
      // 2ac: getstatic org/rusherhack/client/impl/C_01D6.BOUNCE Lorg/rusherhack/client/impl/C_01D6;
      // 2af: invokestatic org/rusherhack/client/impl/C_01D6.equals (Ljava/lang/Object;)Z
      // 2b2: ifeq 2d8
      // 2b5: goto 2bf
      // 2b8: checkcast net/minecraft/class_151
      // 2bb: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2be: athrow
      // 2bf: getstatic org/rusherhack/client/impl/Ű.ӊ Lorg/rusherhack/client/impl/Ű;
      // 2c2: goto 2cc
      // 2c5: checkcast net/minecraft/class_151
      // 2c8: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2cb: athrow
      // 2cc: bipush 2
      // 2cd: bipush 5
      // 2ce: iand
      // 2cf: bipush 1
      // 2d0: dup
      // 2d1: pop2
      // 2d2: invokestatic org/rusherhack/client/impl/Ű.Љ (Z)D
      // 2d5: goto 2d9
      // 2d8: dconst_0
      // 2d9: dstore 17
      // 2db: dload 17
      // 2dd: ldc2_w 5.0
      // 2e0: dcmpl
      // 2e1: iload 4
      // 2e3: ifne 310
      // 2e6: ifle 2fb
      // 2e9: goto 2f3
      // 2ec: checkcast net/minecraft/class_151
      // 2ef: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2f2: athrow
      // 2f3: dconst_0
      // 2f4: dstore 17
      // 2f6: dload 10
      // 2f8: goto 318
      // 2fb: dload 17
      // 2fd: iload 4
      // 2ff: ifne 314
      // 302: ldc2_w 0.01
      // 305: dcmpg
      // 306: goto 310
      // 309: checkcast net/minecraft/class_151
      // 30c: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 30f: athrow
      // 310: ifge 316
      // 313: dconst_0
      // 314: dstore 17
      // 316: dload 10
      // 318: dneg
      // 319: ldc2_w 2.0
      // 31c: ddiv
      // 31d: dup2
      // 31e: dstore 19
      // 320: dload 10
      // 322: ldc2_w 2.0
      // 325: ddiv
      // 326: dcmpg
      // 327: ifge 4a5
      // 32a: iload 4
      // 32c: ifne 52f
      // 32f: goto 339
      // 332: checkcast net/minecraft/class_151
      // 335: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 338: athrow
      // 339: dconst_0
      // 33a: dup2
      // 33b: dstore 21
      // 33d: dload 12
      // 33f: dcmpg
      // 340: ifge 499
      // 343: fload 7
      // 345: ldc 90.0
      // 347: fadd
      // 348: f2d
      // 349: invokestatic java/lang/Math.toRadians (D)D
      // 34c: dup2
      // 34d: dstore 23
      // 34f: invokestatic java/lang/Math.cos (D)D
      // 352: dstore 25
      // 354: dload 23
      // 356: invokestatic java/lang/Math.sin (D)D
      // 359: dstore 23
      // 35b: dload 19
      // 35d: dload 23
      // 35f: dmul
      // 360: dstore 23
      // 362: dload 19
      // 364: dneg
      // 365: dload 25
      // 367: dmul
      // 368: dstore 25
      // 36a: iload 4
      // 36c: ifne 4a5
      // 36f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 372: checkcast net/minecraft/class_310
      // 375: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 378: invokestatic net/minecraft/class_746.method_73189 ()Lnet/minecraft/class_243;
      // 37b: dload 23
      // 37d: dload 21
      // 37f: dload 25
      // 381: invokestatic net/minecraft/class_243.method_1031 (DDD)Lnet/minecraft/class_243;
      // 384: dload 17
      // 386: dconst_0
      // 387: dup2_x2
      // 388: invokestatic net/minecraft/class_243.method_1023 (DDD)Lnet/minecraft/class_243;
      // 38b: dup
      // 38c: astore 23
      // 38e: dup
      // 38f: aload 6
      // 391: checkcast net/minecraft/class_243
      // 394: invokestatic net/minecraft/class_243.method_1019 (Lnet/minecraft/class_243;)Lnet/minecraft/class_243;
      // 397: dup
      // 398: astore 24
      // 39a: getstatic net/minecraft/class_3959$class_3960.field_17558 Lnet/minecraft/class_3959$class_3960;
      // 39d: getstatic net/minecraft/class_3959$class_242.field_1348 Lnet/minecraft/class_3959$class_242;
      // 3a0: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3a3: checkcast net/minecraft/class_310
      // 3a6: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 3a9: astore 41
      // 3ab: astore 42
      // 3ad: astore 43
      // 3af: astore 44
      // 3b1: checkcast net/minecraft/class_243
      // 3b4: aload 44
      // 3b6: checkcast net/minecraft/class_243
      // 3b9: aload 43
      // 3bb: checkcast net/minecraft/class_3959$class_3960
      // 3be: aload 42
      // 3c0: checkcast net/minecraft/class_3959$class_242
      // 3c3: aload 41
      // 3c5: checkcast net/minecraft/class_1297
      // 3c8: invokestatic org/rusherhack/client/Module_CC334E.C_0271 (Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_3959$class_3960;Lnet/minecraft/class_3959$class_242;Lnet/minecraft/class_1297;)Lnet/minecraft/class_3965;
      // 3cb: invokestatic net/minecraft/class_3965.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 3ce: iload 4
      // 3d0: ifne 3fc
      // 3d3: getstatic net/minecraft/class_239$class_240.field_1333 Lnet/minecraft/class_239$class_240;
      // 3d6: if_acmpeq 3f0
      // 3d9: goto 3e3
      // 3dc: checkcast net/minecraft/class_151
      // 3df: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3e2: athrow
      // 3e3: bipush 3
      // 3e4: bipush 1
      // 3e5: ishr
      // 3e6: dup
      // 3e7: dup
      // 3e8: pop2
      // 3e9: istore 16
      // 3eb: dload 21
      // 3ed: goto 48f
      // 3f0: getstatic org/rusherhack/client/impl/Ű.ӊ Lorg/rusherhack/client/impl/Ű;
      // 3f3: checkcast org/rusherhack/client/impl/Ű
      // 3f6: getfield org/rusherhack/client/impl/Ű.CommandImpl Lorg/rusherhack/core/setting/BooleanSetting;
      // 3f9: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3fc: checkcast java/lang/Boolean
      // 3ff: invokestatic java/lang/Boolean.booleanValue ()Z
      // 402: ifeq 48d
      // 405: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 408: checkcast net/minecraft/class_310
      // 40b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 40e: aload 23
      // 410: aload 24
      // 412: aload 15
      // 414: aload 6
      // 416: checkcast net/minecraft/class_243
      // 419: invokestatic net/minecraft/class_238.method_18804 (Lnet/minecraft/class_243;)Lnet/minecraft/class_238;
      // 41c: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, net/minecraft/class_1297.method_5810 ()Z, (Lnet/minecraft/class_1297;)Z ]
      // 421: dload 8
      // 423: dstore 45
      // 425: astore 47
      // 427: astore 48
      // 429: astore 49
      // 42b: astore 50
      // 42d: checkcast net/minecraft/class_1297
      // 430: aload 50
      // 432: checkcast net/minecraft/class_243
      // 435: aload 49
      // 437: checkcast net/minecraft/class_243
      // 43a: aload 48
      // 43c: checkcast net/minecraft/class_238
      // 43f: aload 47
      // 441: checkcast java/util/function/Predicate
      // 444: dload 45
      // 446: invokestatic net/minecraft/class_1675.method_18075 (Lnet/minecraft/class_1297;Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_238;Ljava/util/function/Predicate;D)Lnet/minecraft/class_3966;
      // 449: dup
      // 44a: astore 27
      // 44c: iload 4
      // 44e: ifne 460
      // 451: ifnull 48d
      // 454: goto 45e
      // 457: checkcast net/minecraft/class_151
      // 45a: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 45d: athrow
      // 45e: aload 27
      // 460: invokestatic net/minecraft/class_3966.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 463: getstatic net/minecraft/class_239$class_240.field_1333 Lnet/minecraft/class_239$class_240;
      // 466: invokestatic net/minecraft/class_239$class_240.equals (Ljava/lang/Object;)Z
      // 469: iload 4
      // 46b: ifne 48b
      // 46e: ifne 48d
      // 471: goto 47b
      // 474: checkcast net/minecraft/class_151
      // 477: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 47a: athrow
      // 47b: bipush 2
      // 47c: bipush 3
      // 47d: ixor
      // 47e: dup
      // 47f: dup
      // 480: pop2
      // 481: goto 48b
      // 484: checkcast net/minecraft/class_151
      // 487: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 48a: athrow
      // 48b: istore 16
      // 48d: dload 21
      // 48f: ldc2_w 0.5
      // 492: dadd
      // 493: dup2
      // 494: dstore 21
      // 496: goto 33d
      // 499: dload 19
      // 49b: ldc2_w 0.1
      // 49e: dadd
      // 49f: dup2
      // 4a0: dstore 19
      // 4a2: goto 320
      // 4a5: iload 16
      // 4a7: ifeq 52f
      // 4aa: ldc_w "LGoUuH{\u0006sDoR}EpC"
      // 4ad: checkcast java/lang/String
      // 4b0: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 4b3: checkcast java/lang/String
      // 4b6: invokestatic org/rusherhack/client/api/utils/ChatUtils.print (Ljava/lang/String;)V
      // 4b9: aload 5
      // 4bb: dup
      // 4bc: dup_x1
      // 4bd: bipush 3
      // 4be: bipush 1
      // 4bf: ishr
      // 4c0: dup
      // 4c1: dup
      // 4c2: pop2
      // 4c3: istore 51
      // 4c5: checkcast org/rusherhack/client/impl/GlobalsImpl15
      // 4c8: iload 51
      // 4ca: putfield org/rusherhack/client/impl/GlobalsImpl15.Module_B2AB97 Z
      // 4cd: getstatic org/rusherhack/client/impl/Ű.ӊ Lorg/rusherhack/client/impl/Ű;
      // 4d0: bipush 3
      // 4d1: bipush 3
      // 4d2: ixor
      // 4d3: bipush 1
      // 4d4: dup
      // 4d5: pop2
      // 4d6: istore 52
      // 4d8: checkcast org/rusherhack/client/impl/Ű
      // 4db: iload 52
      // 4dd: putfield org/rusherhack/client/impl/Ű.Ľ Z
      // 4e0: getstatic org/rusherhack/client/impl/Ű.ӊ Lorg/rusherhack/client/impl/Ű;
      // 4e3: invokestatic org/rusherhack/client/impl/Ű.қ ()V
      // 4e6: getstatic org/rusherhack/client/impl/Ű.ӊ Lorg/rusherhack/client/impl/Ű;
      // 4e9: bipush 3
      // 4ea: bipush 5
      // 4eb: iand
      // 4ec: dup
      // 4ed: dup
      // 4ee: pop2
      // 4ef: istore 53
      // 4f1: checkcast org/rusherhack/client/impl/Ű
      // 4f4: iload 53
      // 4f6: putfield org/rusherhack/client/impl/Ű.Render$21 Z
      // 4f9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4fc: checkcast net/minecraft/class_310
      // 4ff: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 502: invokestatic net/minecraft/class_746.method_36454 ()F
      // 505: fstore 54
      // 507: checkcast org/rusherhack/client/impl/GlobalsImpl15
      // 50a: fload 54
      // 50c: putfield org/rusherhack/client/impl/GlobalsImpl15.C_0217 F
      // 50f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 512: checkcast net/minecraft/class_310
      // 515: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 518: invokestatic net/minecraft/class_746.method_36455 ()F
      // 51b: fstore 55
      // 51d: checkcast org/rusherhack/client/impl/GlobalsImpl15
      // 520: fload 55
      // 522: putfield org/rusherhack/client/impl/GlobalsImpl15.ShortListHudElementImpl2 F
      // 525: goto 52f
      // 528: checkcast net/minecraft/class_151
      // 52b: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 52e: athrow
      // 52f: return
      // 530: checkcast org/rusherhack/client/impl/GlobalsImpl15
      // 533: getfield org/rusherhack/client/impl/GlobalsImpl15.Module_B2AB97 Z
      // 536: iload 4
      // 538: ifne 564
      // 53b: ifne 549
      // 53e: goto 548
      // 541: checkcast net/minecraft/class_151
      // 544: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 547: athrow
      // 548: return
      // 549: getstatic org/rusherhack/client/impl/Ű.ӊ Lorg/rusherhack/client/impl/Ű;
      // 54c: bipush 5
      // 54d: bipush 3
      // 54e: ishr
      // 54f: bipush 1
      // 550: dup
      // 551: pop2
      // 552: istore 56
      // 554: checkcast org/rusherhack/client/impl/Ű
      // 557: iload 56
      // 559: putfield org/rusherhack/client/impl/Ű.Render$6 I
      // 55c: aload 5
      // 55e: checkcast org/rusherhack/client/impl/GlobalsImpl15
      // 561: getfield org/rusherhack/client/impl/GlobalsImpl15.PopupWindowImpl Z
      // 564: iload 4
      // 566: ifne ad5
      // 569: ifne ac9
      // 56c: goto 576
      // 56f: checkcast net/minecraft/class_151
      // 572: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 575: athrow
      // 576: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 579: checkcast net/minecraft/class_310
      // 57c: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 57f: invokestatic net/minecraft/class_746.method_24828 ()Z
      // 582: iload 4
      // 584: ifne 5d7
      // 587: goto 591
      // 58a: checkcast net/minecraft/class_151
      // 58d: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 590: athrow
      // 591: ifeq 5c6
      // 594: goto 59e
      // 597: checkcast net/minecraft/class_151
      // 59a: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 59d: athrow
      // 59e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 5a1: checkcast net/minecraft/class_310
      // 5a4: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 5a7: iload 4
      // 5a9: ifne 64d
      // 5ac: goto 5b6
      // 5af: checkcast net/minecraft/class_151
      // 5b2: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5b5: athrow
      // 5b6: invokestatic net/minecraft/class_746.method_6128 ()Z
      // 5b9: ifeq 644
      // 5bc: goto 5c6
      // 5bf: checkcast net/minecraft/class_151
      // 5c2: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5c5: athrow
      // 5c6: aload 1
      // 5c7: getstatic org/rusherhack/client/impl/C_01D6.OFF Lorg/rusherhack/client/impl/C_01D6;
      // 5ca: invokestatic org/rusherhack/client/impl/C_01D6.equals (Ljava/lang/Object;)Z
      // 5cd: goto 5d7
      // 5d0: checkcast net/minecraft/class_151
      // 5d3: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5d6: athrow
      // 5d7: iload 4
      // 5d9: ifne 60e
      // 5dc: ifne 644
      // 5df: goto 5e9
      // 5e2: checkcast net/minecraft/class_151
      // 5e5: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5e8: athrow
      // 5e9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 5ec: checkcast net/minecraft/class_310
      // 5ef: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 5f2: iload 4
      // 5f4: ifne 624
      // 5f7: goto 601
      // 5fa: checkcast net/minecraft/class_151
      // 5fd: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 600: athrow
      // 601: invokestatic net/minecraft/class_746.method_6128 ()Z
      // 604: goto 60e
      // 607: checkcast net/minecraft/class_151
      // 60a: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 60d: athrow
      // 60e: ifeq 643
      // 611: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 614: checkcast net/minecraft/class_310
      // 617: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 61a: goto 624
      // 61d: checkcast net/minecraft/class_151
      // 620: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 623: athrow
      // 624: checkcast net/minecraft/class_746
      // 627: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 62a: new net/minecraft/class_2848
      // 62d: dup
      // 62e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 631: checkcast net/minecraft/class_310
      // 634: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 637: getstatic net/minecraft/class_2848$class_2849.field_12982 Lnet/minecraft/class_2848$class_2849;
      // 63a: invokespecial net/minecraft/class_2848.<init> (Lnet/minecraft/class_1297;Lnet/minecraft/class_2848$class_2849;)V
      // 63d: checkcast net/minecraft/class_2596
      // 640: invokestatic net/minecraft/class_634.method_52787 (Lnet/minecraft/class_2596;)V
      // 643: return
      // 644: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 647: checkcast net/minecraft/class_310
      // 64a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 64d: invokestatic net/minecraft/class_746.method_73189 ()Lnet/minecraft/class_243;
      // 650: dup
      // 651: astore 14
      // 653: fload 7
      // 655: getstatic org/rusherhack/client/impl/Ű.ӊ Lorg/rusherhack/client/impl/Ű;
      // 658: checkcast org/rusherhack/client/impl/Ű
      // 65b: getfield org/rusherhack/client/impl/Ű.RusherhackImpl9 Lorg/rusherhack/core/setting/NumberSetting;
      // 65e: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 661: checkcast java/lang/Double
      // 664: invokestatic java/lang/Double.doubleValue ()D
      // 667: dstore 57
      // 669: fstore 59
      // 66b: checkcast net/minecraft/class_243
      // 66e: fload 59
      // 670: dload 57
      // 672: invokestatic baritone/api/pathing/goals/GoalXZ.fromDirection (Lnet/minecraft/class_243;FD)Lbaritone/api/pathing/goals/GoalXZ;
      // 675: astore 0
      // 676: getstatic org/rusherhack/client/impl/Ű.ӊ Lorg/rusherhack/client/impl/Ű;
      // 679: checkcast org/rusherhack/client/impl/Ű
      // 67c: getfield org/rusherhack/client/impl/Ű.Ư Lorg/rusherhack/core/setting/BooleanSetting;
      // 67f: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 682: checkcast java/lang/Boolean
      // 685: invokestatic java/lang/Boolean.booleanValue ()Z
      // 688: iload 4
      // 68a: ifne 967
      // 68d: ifeq 94b
      // 690: goto 69a
      // 693: checkcast net/minecraft/class_151
      // 696: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 699: athrow
      // 69a: aload 0
      // 69b: checkcast baritone/api/pathing/goals/GoalXZ
      // 69e: dup
      // 69f: astore 8
      // 6a1: dup
      // 6a2: invokestatic baritone/api/pathing/goals/GoalXZ.getX ()I
      // 6a5: invokestatic java/lang/Math.abs (I)I
      // 6a8: istore 9
      // 6aa: invokestatic baritone/api/pathing/goals/GoalXZ.getZ ()I
      // 6ad: invokestatic java/lang/Math.abs (I)I
      // 6b0: istore 10
      // 6b2: iload 9
      // 6b4: sipush 500
      // 6b7: bipush 1
      // 6b8: dup
      // 6b9: pop2
      // 6ba: iload 4
      // 6bc: ifne 72b
      // 6bf: if_icmple 729
      // 6c2: goto 6cc
      // 6c5: checkcast net/minecraft/class_151
      // 6c8: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6cb: athrow
      // 6cc: iload 10
      // 6ce: sipush 500
      // 6d1: bipush 1
      // 6d2: dup
      // 6d3: pop2
      // 6d4: iload 4
      // 6d6: ifne 72b
      // 6d9: goto 6e3
      // 6dc: checkcast net/minecraft/class_151
      // 6df: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6e2: athrow
      // 6e3: if_icmple 729
      // 6e6: goto 6f0
      // 6e9: checkcast net/minecraft/class_151
      // 6ec: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6ef: athrow
      // 6f0: iload 9
      // 6f2: iload 10
      // 6f4: isub
      // 6f5: invokestatic java/lang/Math.abs (I)I
      // 6f8: bipush 100
      // 6fa: bipush 1
      // 6fb: dup
      // 6fc: pop2
      // 6fd: iload 4
      // 6ff: ifne 72b
      // 702: goto 70c
      // 705: checkcast net/minecraft/class_151
      // 708: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 70b: athrow
      // 70c: if_icmpge 729
      // 70f: goto 719
      // 712: checkcast net/minecraft/class_151
      // 715: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 718: athrow
      // 719: bipush 4
      // 71a: bipush 5
      // 71b: ixor
      // 71c: dup
      // 71d: dup
      // 71e: pop2
      // 71f: goto 72d
      // 722: checkcast net/minecraft/class_151
      // 725: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 728: athrow
      // 729: bipush 0
      // 72a: bipush 1
      // 72b: dup
      // 72c: pop2
      // 72d: istore 11
      // 72f: iload 11
      // 731: iload 4
      // 733: ifne 8e1
      // 736: ifeq 8d5
      // 739: goto 743
      // 73c: checkcast net/minecraft/class_151
      // 73f: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 742: athrow
      // 743: aload 8
      // 745: invokestatic baritone/api/pathing/goals/GoalXZ.getX ()I
      // 748: iload 4
      // 74a: ifne 775
      // 74d: goto 757
      // 750: checkcast net/minecraft/class_151
      // 753: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 756: athrow
      // 757: ifge 774
      // 75a: goto 764
      // 75d: checkcast net/minecraft/class_151
      // 760: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 763: athrow
      // 764: bipush 3
      // 765: bipush 5
      // 766: iand
      // 767: dup
      // 768: dup
      // 769: pop2
      // 76a: goto 778
      // 76d: checkcast net/minecraft/class_151
      // 770: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 773: athrow
      // 774: bipush 0
      // 775: bipush 1
      // 776: dup
      // 777: pop2
      // 778: istore 12
      // 77a: aload 8
      // 77c: invokestatic baritone/api/pathing/goals/GoalXZ.getZ ()I
      // 77f: iload 4
      // 781: ifne 7a2
      // 784: ifge 7a1
      // 787: goto 791
      // 78a: checkcast net/minecraft/class_151
      // 78d: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 790: athrow
      // 791: bipush 2
      // 792: bipush 3
      // 793: ixor
      // 794: dup
      // 795: dup
      // 796: pop2
      // 797: goto 7a5
      // 79a: checkcast net/minecraft/class_151
      // 79d: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7a0: athrow
      // 7a1: bipush 0
      // 7a2: bipush 1
      // 7a3: dup
      // 7a4: pop2
      // 7a5: istore 13
      // 7a7: iload 9
      // 7a9: i2d
      // 7aa: aload 14
      // 7ac: checkcast net/minecraft/class_243
      // 7af: getfield net/minecraft/class_243.field_1352 D
      // 7b2: invokestatic java/lang/Math.abs (D)D
      // 7b5: dcmpg
      // 7b6: iload 4
      // 7b8: ifne 801
      // 7bb: iflt 7f3
      // 7be: goto 7c8
      // 7c1: checkcast net/minecraft/class_151
      // 7c4: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7c7: athrow
      // 7c8: iload 10
      // 7ca: i2d
      // 7cb: aload 14
      // 7cd: checkcast net/minecraft/class_243
      // 7d0: getfield net/minecraft/class_243.field_1350 D
      // 7d3: invokestatic java/lang/Math.abs (D)D
      // 7d6: dcmpg
      // 7d7: iload 4
      // 7d9: ifne 805
      // 7dc: goto 7e6
      // 7df: checkcast net/minecraft/class_151
      // 7e2: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7e5: athrow
      // 7e6: ifge 804
      // 7e9: goto 7f3
      // 7ec: checkcast net/minecraft/class_151
      // 7ef: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7f2: athrow
      // 7f3: bipush 1
      // 7f4: dup
      // 7f5: dup
      // 7f6: pop2
      // 7f7: goto 801
      // 7fa: checkcast net/minecraft/class_151
      // 7fd: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 800: athrow
      // 801: goto 808
      // 804: bipush 0
      // 805: bipush 1
      // 806: dup
      // 807: pop2
      // 808: istore 6
      // 80a: iload 6
      // 80c: iload 4
      // 80e: ifne 84a
      // 811: ifeq 83e
      // 814: goto 81e
      // 817: checkcast net/minecraft/class_151
      // 81a: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 81d: athrow
      // 81e: iload 9
      // 820: iload 4
      // 822: ifne 84a
      // 825: goto 82f
      // 828: checkcast net/minecraft/class_151
      // 82b: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 82e: athrow
      // 82f: iload 10
      // 831: if_icmpgt 863
      // 834: goto 83e
      // 837: checkcast net/minecraft/class_151
      // 83a: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 83d: athrow
      // 83e: iload 6
      // 840: goto 84a
      // 843: checkcast net/minecraft/class_151
      // 846: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 849: athrow
      // 84a: iload 4
      // 84c: ifne 85e
      // 84f: ifne 89c
      // 852: goto 85c
      // 855: checkcast net/minecraft/class_151
      // 858: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 85b: athrow
      // 85c: iload 9
      // 85e: iload 10
      // 860: if_icmpge 89c
      // 863: new baritone/api/pathing/goals/GoalXZ
      // 866: dup
      // 867: iload 12
      // 869: iload 9
      // 86b: swap
      // 86c: ifeq 886
      // 86f: goto 879
      // 872: checkcast net/minecraft/class_151
      // 875: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 878: athrow
      // 879: ineg
      // 87a: iload 13
      // 87c: goto 888
      // 87f: checkcast net/minecraft/class_151
      // 882: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 885: athrow
      // 886: iload 13
      // 888: ifeq 891
      // 88b: iload 9
      // 88d: ineg
      // 88e: goto 893
      // 891: iload 9
      // 893: invokespecial baritone/api/pathing/goals/GoalXZ.<init> (II)V
      // 896: astore 0
      // 897: iload 4
      // 899: ifeq 9e7
      // 89c: new baritone/api/pathing/goals/GoalXZ
      // 89f: dup
      // 8a0: iload 12
      // 8a2: iload 10
      // 8a4: swap
      // 8a5: ifeq 8bf
      // 8a8: goto 8b2
      // 8ab: checkcast net/minecraft/class_151
      // 8ae: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8b1: athrow
      // 8b2: ineg
      // 8b3: iload 13
      // 8b5: goto 8c1
      // 8b8: checkcast net/minecraft/class_151
      // 8bb: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8be: athrow
      // 8bf: iload 13
      // 8c1: ifeq 8ca
      // 8c4: iload 10
      // 8c6: ineg
      // 8c7: goto 8cc
      // 8ca: iload 10
      // 8cc: invokespecial baritone/api/pathing/goals/GoalXZ.<init> (II)V
      // 8cf: astore 0
      // 8d0: iload 4
      // 8d2: ifeq 9e7
      // 8d5: iload 9
      // 8d7: goto 8e1
      // 8da: checkcast net/minecraft/class_151
      // 8dd: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8e0: athrow
      // 8e1: bipush 100
      // 8e3: bipush 1
      // 8e4: dup
      // 8e5: pop2
      // 8e6: iload 4
      // 8e8: ifne 930
      // 8eb: if_icmpgt 910
      // 8ee: goto 8f8
      // 8f1: checkcast net/minecraft/class_151
      // 8f4: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8f7: athrow
      // 8f8: new baritone/api/pathing/goals/GoalXZ
      // 8fb: dup
      // 8fc: bipush 3
      // 8fd: bipush 2
      // 8fe: ishr
      // 8ff: bipush 1
      // 900: dup
      // 901: pop2
      // 902: aload 8
      // 904: invokestatic baritone/api/pathing/goals/GoalXZ.getZ ()I
      // 907: invokespecial baritone/api/pathing/goals/GoalXZ.<init> (II)V
      // 90a: astore 0
      // 90b: iload 4
      // 90d: ifeq 9e7
      // 910: iload 10
      // 912: iload 4
      // 914: ifne 9f9
      // 917: goto 921
      // 91a: checkcast net/minecraft/class_151
      // 91d: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 920: athrow
      // 921: bipush 100
      // 923: bipush 1
      // 924: dup
      // 925: pop2
      // 926: goto 930
      // 929: checkcast net/minecraft/class_151
      // 92c: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 92f: athrow
      // 930: if_icmpgt 9e7
      // 933: new baritone/api/pathing/goals/GoalXZ
      // 936: dup
      // 937: aload 8
      // 939: invokestatic baritone/api/pathing/goals/GoalXZ.getX ()I
      // 93c: bipush 2
      // 93d: bipush 5
      // 93e: iand
      // 93f: bipush 1
      // 940: dup
      // 941: pop2
      // 942: invokespecial baritone/api/pathing/goals/GoalXZ.<init> (II)V
      // 945: astore 0
      // 946: iload 4
      // 948: ifeq 9e7
      // 94b: getstatic org/rusherhack/client/impl/Ű.ӊ Lorg/rusherhack/client/impl/Ű;
      // 94e: checkcast org/rusherhack/client/impl/Ű
      // 951: getfield org/rusherhack/client/impl/Ű.C_01B2 Lorg/rusherhack/core/setting/BooleanSetting;
      // 954: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 957: checkcast java/lang/Boolean
      // 95a: invokestatic java/lang/Boolean.booleanValue ()Z
      // 95d: goto 967
      // 960: checkcast net/minecraft/class_151
      // 963: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 966: athrow
      // 967: iload 4
      // 969: ifne 9b0
      // 96c: ifeq 99e
      // 96f: goto 979
      // 972: checkcast net/minecraft/class_151
      // 975: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 978: athrow
      // 979: aload 0
      // 97a: checkcast baritone/api/pathing/goals/GoalXZ
      // 97d: astore 8
      // 97f: new baritone/api/pathing/goals/GoalXZ
      // 982: dup
      // 983: getstatic org/rusherhack/client/impl/Ű.ӊ Lorg/rusherhack/client/impl/Ű;
      // 986: checkcast org/rusherhack/client/impl/Ű
      // 989: getfield org/rusherhack/client/impl/Ű.Ε Lorg/rusherhack/core/setting/NumberSetting;
      // 98c: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 98f: checkcast java/lang/Integer
      // 992: invokestatic java/lang/Integer.intValue ()I
      // 995: aload 8
      // 997: invokestatic baritone/api/pathing/goals/GoalXZ.getZ ()I
      // 99a: invokespecial baritone/api/pathing/goals/GoalXZ.<init> (II)V
      // 99d: astore 0
      // 99e: getstatic org/rusherhack/client/impl/Ű.ӊ Lorg/rusherhack/client/impl/Ű;
      // 9a1: checkcast org/rusherhack/client/impl/Ű
      // 9a4: getfield org/rusherhack/client/impl/Ű.ModuleCommand$6 Lorg/rusherhack/core/setting/BooleanSetting;
      // 9a7: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 9aa: checkcast java/lang/Boolean
      // 9ad: invokestatic java/lang/Boolean.booleanValue ()Z
      // 9b0: iload 4
      // 9b2: ifne 9f9
      // 9b5: ifeq 9e7
      // 9b8: goto 9c2
      // 9bb: checkcast net/minecraft/class_151
      // 9be: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9c1: athrow
      // 9c2: aload 0
      // 9c3: checkcast baritone/api/pathing/goals/GoalXZ
      // 9c6: astore 8
      // 9c8: new baritone/api/pathing/goals/GoalXZ
      // 9cb: dup
      // 9cc: aload 8
      // 9ce: invokestatic baritone/api/pathing/goals/GoalXZ.getX ()I
      // 9d1: getstatic org/rusherhack/client/impl/Ű.ӊ Lorg/rusherhack/client/impl/Ű;
      // 9d4: checkcast org/rusherhack/client/impl/Ű
      // 9d7: getfield org/rusherhack/client/impl/Ű.Module_474312 Lorg/rusherhack/core/setting/NumberSetting;
      // 9da: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 9dd: checkcast java/lang/Integer
      // 9e0: invokestatic java/lang/Integer.intValue ()I
      // 9e3: invokespecial baritone/api/pathing/goals/GoalXZ.<init> (II)V
      // 9e6: astore 0
      // 9e7: getstatic org/rusherhack/client/impl/Ű.ӊ Lorg/rusherhack/client/impl/Ű;
      // 9ea: checkcast org/rusherhack/client/impl/Ű
      // 9ed: getfield org/rusherhack/client/impl/Ű.Ǚ Lorg/rusherhack/core/setting/BooleanSetting;
      // 9f0: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 9f3: checkcast java/lang/Boolean
      // 9f6: invokestatic java/lang/Boolean.booleanValue ()Z
      // 9f9: ifeq a26
      // 9fc: aload 0
      // 9fd: checkcast baritone/api/pathing/goals/GoalXZ
      // a00: astore 8
      // a02: new baritone/api/pathing/goals/GoalBlock
      // a05: dup
      // a06: aload 8
      // a08: invokestatic baritone/api/pathing/goals/GoalXZ.getX ()I
      // a0b: getstatic org/rusherhack/client/impl/Ű.ӊ Lorg/rusherhack/client/impl/Ű;
      // a0e: checkcast org/rusherhack/client/impl/Ű
      // a11: getfield org/rusherhack/client/impl/Ű.BooleanSetting$2 Lorg/rusherhack/core/setting/NumberSetting;
      // a14: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // a17: checkcast java/lang/Integer
      // a1a: invokestatic java/lang/Integer.intValue ()I
      // a1d: aload 8
      // a1f: invokestatic baritone/api/pathing/goals/GoalXZ.getZ ()I
      // a22: invokespecial baritone/api/pathing/goals/GoalBlock.<init> (III)V
      // a25: astore 0
      // a26: invokestatic baritone/api/BaritoneAPI.getProvider ()Lbaritone/api/IBaritoneProvider;
      // a29: invokestatic baritone/api/IBaritoneProvider.getPrimaryBaritone ()Lbaritone/api/IBaritone;
      // a2c: invokestatic baritone/api/IBaritone.getPathingControlManager ()Lbaritone/api/pathing/calc/IPathingControlManager;
      // a2f: invokestatic baritone/api/pathing/calc/IPathingControlManager.mostRecentInControl ()Ljava/util/Optional;
      // a32: dup
      // a33: astore 8
      // a35: invokestatic java/util/Optional.isPresent ()Z
      // a38: iload 4
      // a3a: ifne a71
      // a3d: ifeq aa6
      // a40: goto a4a
      // a43: checkcast net/minecraft/class_151
      // a46: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a49: athrow
      // a4a: aload 8
      // a4c: invokestatic java/util/Optional.get ()Ljava/lang/Object;
      // a4f: checkcast baritone/api/process/IBaritoneProcess
      // a52: invokestatic baritone/api/process/IBaritoneProcess.displayName ()Ljava/lang/String;
      // a55: invokestatic java/lang/String.toLowerCase ()Ljava/lang/String;
      // a58: ldc_w "Y\u0010\\\u0002L^[\u0014Z\u0004D\u0014"
      // a5b: checkcast java/lang/String
      // a5e: invokestatic org/rusherhack/client/api/ui/window/context/ContextAction.$ (Ljava/lang/String;)Ljava/lang/String;
      // a61: checkcast java/lang/CharSequence
      // a64: invokestatic java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // a67: goto a71
      // a6a: checkcast net/minecraft/class_151
      // a6d: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a70: athrow
      // a71: iload 4
      // a73: ifne aa5
      // a76: ifeq aa6
      // a79: goto a83
      // a7c: checkcast net/minecraft/class_151
      // a7f: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a82: athrow
      // a83: invokestatic baritone/api/BaritoneAPI.getProvider ()Lbaritone/api/IBaritoneProvider;
      // a86: invokestatic baritone/api/IBaritoneProvider.getPrimaryBaritone ()Lbaritone/api/IBaritone;
      // a89: invokestatic baritone/api/IBaritone.getCommandManager ()Lbaritone/api/command/manager/ICommandManager;
      // a8c: ldc_w "oRsV"
      // a8f: checkcast java/lang/String
      // a92: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // a95: checkcast java/lang/String
      // a98: invokestatic baritone/api/command/manager/ICommandManager.execute (Ljava/lang/String;)Z
      // a9b: goto aa5
      // a9e: checkcast net/minecraft/class_151
      // aa1: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // aa4: athrow
      // aa5: pop
      // aa6: invokestatic baritone/api/BaritoneAPI.getProvider ()Lbaritone/api/IBaritoneProvider;
      // aa9: invokestatic baritone/api/IBaritoneProvider.getPrimaryBaritone ()Lbaritone/api/IBaritone;
      // aac: invokestatic baritone/api/IBaritone.getCustomGoalProcess ()Lbaritone/api/process/ICustomGoalProcess;
      // aaf: aload 0
      // ab0: checkcast baritone/api/pathing/goals/Goal
      // ab3: invokestatic baritone/api/process/ICustomGoalProcess.setGoalAndPath (Lbaritone/api/pathing/goals/Goal;)V
      // ab6: aload 5
      // ab8: bipush 2
      // ab9: bipush 3
      // aba: ixor
      // abb: dup
      // abc: dup
      // abd: pop2
      // abe: istore 60
      // ac0: checkcast org/rusherhack/client/impl/GlobalsImpl15
      // ac3: iload 60
      // ac5: putfield org/rusherhack/client/impl/GlobalsImpl15.PopupWindowImpl Z
      // ac8: return
      // ac9: invokestatic baritone/api/BaritoneAPI.getProvider ()Lbaritone/api/IBaritoneProvider;
      // acc: invokestatic baritone/api/IBaritoneProvider.getPrimaryBaritone ()Lbaritone/api/IBaritone;
      // acf: invokestatic baritone/api/IBaritone.getCustomGoalProcess ()Lbaritone/api/process/ICustomGoalProcess;
      // ad2: invokestatic baritone/api/process/ICustomGoalProcess.isActive ()Z
      // ad5: iload 4
      // ad7: ifne b6c
      // ada: ifne b6d
      // add: goto ae7
      // ae0: checkcast net/minecraft/class_151
      // ae3: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ae6: athrow
      // ae7: bipush 3
      // ae8: bipush 3
      // ae9: ixor
      // aea: aload 5
      // aec: dup_x1
      // aed: bipush 3
      // aee: bipush 3
      // aef: ixor
      // af0: bipush 1
      // af1: dup
      // af2: pop2
      // af3: istore 61
      // af5: checkcast org/rusherhack/client/impl/GlobalsImpl15
      // af8: iload 61
      // afa: putfield org/rusherhack/client/impl/GlobalsImpl15.Module_B2AB97 Z
      // afd: getstatic org/rusherhack/client/impl/Ű.ӊ Lorg/rusherhack/client/impl/Ű;
      // b00: bipush 3
      // b01: bipush 3
      // b02: ixor
      // b03: bipush 1
      // b04: dup
      // b05: pop2
      // b06: istore 62
      // b08: checkcast org/rusherhack/client/impl/Ű
      // b0b: iload 62
      // b0d: putfield org/rusherhack/client/impl/Ű.Render$21 Z
      // b10: getstatic org/rusherhack/client/impl/Ű.ӊ Lorg/rusherhack/client/impl/Ű;
      // b13: bipush 3
      // b14: bipush 1
      // b15: dup
      // b16: pop2
      // b17: istore 63
      // b19: checkcast org/rusherhack/client/impl/Ű
      // b1c: iload 63
      // b1e: putfield org/rusherhack/client/impl/Ű.ResizeableWindowImpl8 I
      // b21: bipush 1
      // b22: dup
      // b23: pop2
      // b24: istore 64
      // b26: checkcast org/rusherhack/client/impl/GlobalsImpl15
      // b29: iload 64
      // b2b: putfield org/rusherhack/client/impl/GlobalsImpl15.PopupWindowImpl Z
      // b2e: invokestatic baritone/api/BaritoneAPI.getProvider ()Lbaritone/api/IBaritoneProvider;
      // b31: invokestatic baritone/api/IBaritoneProvider.getPrimaryBaritone ()Lbaritone/api/IBaritone;
      // b34: invokestatic baritone/api/IBaritone.getPathingBehavior ()Lbaritone/api/behavior/IPathingBehavior;
      // b37: invokestatic baritone/api/behavior/IPathingBehavior.cancelEverything ()Z
      // b3a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // b3d: checkcast net/minecraft/class_310
      // b40: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // b43: aload 5
      // b45: checkcast org/rusherhack/client/impl/GlobalsImpl15
      // b48: getfield org/rusherhack/client/impl/GlobalsImpl15.C_0217 F
      // b4b: invokestatic net/minecraft/class_746.method_36456 (F)V
      // b4e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // b51: checkcast net/minecraft/class_310
      // b54: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // b57: aload 5
      // b59: checkcast org/rusherhack/client/impl/GlobalsImpl15
      // b5c: getfield org/rusherhack/client/impl/GlobalsImpl15.ShortListHudElementImpl2 F
      // b5f: invokestatic net/minecraft/class_746.method_36457 (F)V
      // b62: goto b6c
      // b65: checkcast net/minecraft/class_151
      // b68: invokestatic org/rusherhack/client/impl/GlobalsImpl15.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b6b: athrow
      // b6c: pop
      // b6d: return
   }

   public static void Ȇ() {
      boolean var2 = Module_ADB0EF();
      if (var2 && Ű.ӊ.Render$21) {
         BaritoneAPI.getProvider();
         IBaritoneProvider.getPrimaryBaritone();
         IBaritone.getCustomGoalProcess();
         ICustomGoalProcess.setGoalAndPath((Goal)null);
         BaritoneAPI.getProvider();
         IBaritoneProvider.getPrimaryBaritone();
         IBaritone.getPathingBehavior();
         IPathingBehavior.cancelEverything();
      }

      int var10001 = 2 & 5;
      boolean var10003 = true;
      int var7 = var10001;
      Ъ.Module_B2AB97 = (var7 != 0);
      if (!var2) {
         Setting.Ǭ(!Setting.ԉ());
      }
   }

   public static void Module_406737(boolean var0) {
      ӛ = var0;
   }

   public static boolean Module_ADB0EF() {
      return ӛ;
   }

   public static boolean Ĉ() {
      boolean var0 = Module_ADB0EF();
      return !var0;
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
