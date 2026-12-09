package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_151;
import net.minecraft.class_1511;
import net.minecraft.class_1541;
import net.minecraft.class_1548;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1796;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2586;
import net.minecraft.class_2587;
import net.minecraft.class_2680;
import net.minecraft.class_2815;
import net.minecraft.class_304;
import net.minecraft.class_465;
import net.minecraft.class_476;
import net.minecraft.class_490;
import net.minecraft.class_634;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_9334;
import org.rusherhack.client.B;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.bind.key.GLFWKey;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventKeyboard;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.api.system.IFieldRegistry$Accessor;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.client.impl.events.game.EventImpl10;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public final class Module_9862F5 extends ToggleableModule {
   private final BooleanSetting ŋ;
   private final NumberSetting<Integer> Ϝ;
   private final BindSetting C_050D;
   private final Timer URLClassLoaderImpl;
   private final BooleanSetting EventImpl10;
   private final BooleanSetting Ȥ;
   public static Module_9862F5 ʠ;
   private boolean Ȇ;
   private final BooleanSetting Rusherhack$91;
   private final BooleanSetting E;
   private final BooleanSetting Ɨ;
   private final NumberSetting<Integer> Render$25;
   private boolean Rusherhack$52;
   private final BooleanSetting C_0207;
   private final BooleanSetting C_0466;
   private final BooleanSetting ό;
   private final Queue<Runnable> Rusherhack$38;
   private final EnumSetting<C_038E> Ŧ;
   private final BooleanSetting Rusherhack$41;
   private final BooleanSetting Ġ;
   private final BooleanSetting Ƣ;
   private final BooleanSetting w;
   private int ɕ;
   private final BooleanSetting ė;
   private final EnumSetting<C_0203> Game$6 = new EnumSetting<>(Scrollbar.$("\u0003S*Y"), C_0203.NORMAL);
   private int Ȗ;
   private final NumberSetting<Integer> Ə;
   private final BooleanSetting ő;
   private final BooleanSetting C_0293;
   private final BooleanSetting EnumSetting$2;
   private static int[] Ӕ;
   private static final Map e = new HashMap(13);

   private boolean Module_8EDE0D() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: No common supertype for ternary expression
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.FunctionExprent.getExprType(FunctionExprent.java:224)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.FunctionExprent.checkExprTypeBounds(FunctionExprent.java:361)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.checkTypeExpr(VarTypeProcessor.java:156)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.checkTypeExprent(VarTypeProcessor.java:132)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.lambda$processVarTypes$2(VarTypeProcessor.java:125)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.DirectGraph.iterateExprents(DirectGraph.java:114)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.processVarTypes(VarTypeProcessor.java:125)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.calculateVarTypes(VarTypeProcessor.java:44)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarVersionsProcessor.setVarVersions(VarVersionsProcessor.java:68)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarProcessor.setVarVersions(VarProcessor.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:241)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 003: astore 3
      // 004: aload 0
      // 005: astore 5
      // 007: aload 5
      // 009: checkcast org/rusherhack/client/impl/Module_9862F5
      // 00c: getfield org/rusherhack/client/impl/Module_9862F5.Game$6 Lorg/rusherhack/core/setting/EnumSetting;
      // 00f: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 012: aload 3
      // 013: ifnonnull 0a5
      // 016: getstatic org/rusherhack/client/impl/C_0203.HEALTH Lorg/rusherhack/client/impl/C_0203;
      // 019: if_acmpne 09a
      // 01c: goto 026
      // 01f: checkcast net/minecraft/class_151
      // 022: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 025: athrow
      // 026: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 029: checkcast net/minecraft/class_310
      // 02c: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 02f: invokestatic net/minecraft/class_746.method_6032 ()F
      // 032: aload 5
      // 034: checkcast org/rusherhack/client/impl/Module_9862F5
      // 037: getfield org/rusherhack/client/impl/Module_9862F5.w Lorg/rusherhack/core/setting/BooleanSetting;
      // 03a: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 03d: checkcast java/lang/Boolean
      // 040: invokestatic java/lang/Boolean.booleanValue ()Z
      // 043: ifeq 066
      // 046: goto 050
      // 049: checkcast net/minecraft/class_151
      // 04c: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04f: athrow
      // 050: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 053: checkcast net/minecraft/class_310
      // 056: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 059: invokestatic net/minecraft/class_746.method_6067 ()F
      // 05c: goto 067
      // 05f: checkcast net/minecraft/class_151
      // 062: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 065: athrow
      // 066: fconst_0
      // 067: fadd
      // 068: aload 5
      // 06a: checkcast org/rusherhack/client/impl/Module_9862F5
      // 06d: getfield org/rusherhack/client/impl/Module_9862F5.Ə Lorg/rusherhack/core/setting/NumberSetting;
      // 070: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 073: checkcast java/lang/Integer
      // 076: invokestatic java/lang/Integer.intValue ()I
      // 079: i2f
      // 07a: fcmpg
      // 07b: aload 3
      // 07c: ifnonnull 0ab
      // 07f: ifgt 09a
      // 082: goto 08c
      // 085: checkcast net/minecraft/class_151
      // 088: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08b: athrow
      // 08c: bipush 2
      // 08d: bipush 5
      // 08e: iand
      // 08f: bipush 1
      // 090: dup
      // 091: pop2
      // 092: ireturn
      // 093: checkcast net/minecraft/class_151
      // 096: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 099: athrow
      // 09a: aload 5
      // 09c: checkcast org/rusherhack/client/impl/Module_9862F5
      // 09f: getfield org/rusherhack/client/impl/Module_9862F5.Ɨ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0a2: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0a5: checkcast java/lang/Boolean
      // 0a8: invokestatic java/lang/Boolean.booleanValue ()Z
      // 0ab: aload 3
      // 0ac: ifnonnull 252
      // 0af: ifeq 233
      // 0b2: goto 0bc
      // 0b5: checkcast net/minecraft/class_151
      // 0b8: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0bb: athrow
      // 0bc: aload 5
      // 0be: checkcast org/rusherhack/client/impl/Module_9862F5
      // 0c1: getfield org/rusherhack/client/impl/Module_9862F5.Ϝ Lorg/rusherhack/core/setting/NumberSetting;
      // 0c4: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0c7: checkcast java/lang/Integer
      // 0ca: invokestatic java/lang/Integer.intValue ()I
      // 0cd: aload 3
      // 0ce: ifnonnull 138
      // 0d1: goto 0db
      // 0d4: checkcast net/minecraft/class_151
      // 0d7: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0da: athrow
      // 0db: ifeq 127
      // 0de: goto 0e8
      // 0e1: checkcast net/minecraft/class_151
      // 0e4: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e7: athrow
      // 0e8: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getFallDistance ()F
      // 0eb: aload 5
      // 0ed: checkcast org/rusherhack/client/impl/Module_9862F5
      // 0f0: getfield org/rusherhack/client/impl/Module_9862F5.Ϝ Lorg/rusherhack/core/setting/NumberSetting;
      // 0f3: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0f6: checkcast java/lang/Integer
      // 0f9: invokestatic java/lang/Integer.intValue ()I
      // 0fc: i2f
      // 0fd: fcmpl
      // 0fe: aload 3
      // 0ff: ifnonnull 138
      // 102: goto 10c
      // 105: checkcast net/minecraft/class_151
      // 108: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10b: athrow
      // 10c: iflt 127
      // 10f: goto 119
      // 112: checkcast net/minecraft/class_151
      // 115: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 118: athrow
      // 119: bipush 2
      // 11a: bipush 5
      // 11b: iand
      // 11c: bipush 1
      // 11d: dup
      // 11e: pop2
      // 11f: ireturn
      // 120: checkcast net/minecraft/class_151
      // 123: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 126: athrow
      // 127: aload 5
      // 129: checkcast org/rusherhack/client/impl/Module_9862F5
      // 12c: getfield org/rusherhack/client/impl/Module_9862F5.C_0207 Lorg/rusherhack/core/setting/BooleanSetting;
      // 12f: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 132: checkcast java/lang/Boolean
      // 135: invokestatic java/lang/Boolean.booleanValue ()Z
      // 138: aload 3
      // 139: ifnonnull 19b
      // 13c: ifeq 18a
      // 13f: goto 149
      // 142: checkcast net/minecraft/class_151
      // 145: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 148: athrow
      // 149: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getArmorStacks ()Ljava/util/List;
      // 14c: invokestatic java/util/List.iterator ()Ljava/util/Iterator;
      // 14f: astore 4
      // 151: aload 4
      // 153: invokestatic java/util/Iterator.hasNext ()Z
      // 156: ifeq 18a
      // 159: aload 4
      // 15b: invokestatic java/util/Iterator.next ()Ljava/lang/Object;
      // 15e: checkcast net/minecraft/class_1799
      // 161: dup
      // 162: astore 0
      // 163: invokestatic net/minecraft/class_1799.method_7960 ()Z
      // 166: aload 3
      // 167: ifnonnull 189
      // 16a: ifne 181
      // 16d: aload 0
      // 16e: checkcast net/minecraft/class_1799
      // 171: invokestatic org/rusherhack/client/api/utils/ItemUtils.isElytra (Lnet/minecraft/class_1799;)Z
      // 174: ifeq 151
      // 177: goto 181
      // 17a: checkcast net/minecraft/class_151
      // 17d: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 180: athrow
      // 181: bipush 0
      // 182: bipush 1
      // 183: dup
      // 184: pop2
      // 185: aload 3
      // 186: ifnonnull 166
      // 189: ireturn
      // 18a: aload 5
      // 18c: checkcast org/rusherhack/client/impl/Module_9862F5
      // 18f: getfield org/rusherhack/client/impl/Module_9862F5.ŋ Lorg/rusherhack/core/setting/BooleanSetting;
      // 192: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 195: checkcast java/lang/Boolean
      // 198: invokestatic java/lang/Boolean.booleanValue ()Z
      // 19b: aload 3
      // 19c: ifnonnull 252
      // 19f: ifeq 233
      // 1a2: goto 1ac
      // 1a5: checkcast net/minecraft/class_151
      // 1a8: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ab: athrow
      // 1ac: invokestatic org/rusherhack/client/api/utils/WorldUtils.getEntities ()Ljava/util/List;
      // 1af: invokestatic java/util/List.iterator ()Ljava/util/Iterator;
      // 1b2: astore 4
      // 1b4: aload 4
      // 1b6: invokestatic java/util/Iterator.hasNext ()Z
      // 1b9: ifeq 233
      // 1bc: aload 4
      // 1be: invokestatic java/util/Iterator.next ()Ljava/lang/Object;
      // 1c1: checkcast net/minecraft/class_1297
      // 1c4: dup
      // 1c5: astore 0
      // 1c6: aload 3
      // 1c7: ifnonnull 1db
      // 1ca: instanceof net/minecraft/class_1511
      // 1cd: goto 1d7
      // 1d0: checkcast net/minecraft/class_151
      // 1d3: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1d6: athrow
      // 1d7: ifeq 1b4
      // 1da: aload 0
      // 1db: checkcast net/minecraft/class_1511
      // 1de: dup
      // 1df: astore 7
      // 1e1: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1e4: checkcast net/minecraft/class_310
      // 1e7: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1ea: bipush 1
      // 1eb: dup
      // 1ec: pop2
      // 1ed: bipush 3
      // 1ee: bipush 2
      // 1ef: ishr
      // 1f0: bipush 5
      // 1f1: bipush 2
      // 1f2: ishr
      // 1f3: dup_x1
      // 1f4: dup
      // 1f5: pop2
      // 1f6: istore 13
      // 1f8: istore 14
      // 1fa: astore 15
      // 1fc: checkcast net/minecraft/class_1511
      // 1ff: aload 15
      // 201: checkcast net/minecraft/class_1309
      // 204: iload 14
      // 206: iload 13
      // 208: invokestatic org/rusherhack/client/AbstractCommand$5.ColorSetting$10 (Lnet/minecraft/class_1511;Lnet/minecraft/class_1309;ZI)F
      // 20b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 20e: checkcast net/minecraft/class_310
      // 211: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 214: invokestatic net/minecraft/class_746.method_6032 ()F
      // 217: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 21a: checkcast net/minecraft/class_310
      // 21d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 220: invokestatic net/minecraft/class_746.method_6067 ()F
      // 223: fadd
      // 224: fcmpl
      // 225: iflt 1b4
      // 228: bipush 5
      // 229: bipush 3
      // 22a: ishr
      // 22b: bipush 1
      // 22c: dup
      // 22d: pop2
      // 22e: aload 3
      // 22f: ifnonnull 1d7
      // 232: ireturn
      // 233: aload 5
      // 235: checkcast org/rusherhack/client/impl/Module_9862F5
      // 238: getfield org/rusherhack/client/impl/Module_9862F5.EnumSetting$2 Lorg/rusherhack/core/setting/BooleanSetting;
      // 23b: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 23e: checkcast java/lang/Boolean
      // 241: aload 3
      // 242: ifnonnull 68a
      // 245: invokestatic java/lang/Boolean.booleanValue ()Z
      // 248: goto 252
      // 24b: checkcast net/minecraft/class_151
      // 24e: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 251: athrow
      // 252: ifeq 67f
      // 255: aload 5
      // 257: checkcast org/rusherhack/client/impl/Module_9862F5
      // 25a: getfield org/rusherhack/client/impl/Module_9862F5.C_0293 Lorg/rusherhack/core/setting/BooleanSetting;
      // 25d: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 260: checkcast java/lang/Boolean
      // 263: invokestatic java/lang/Boolean.booleanValue ()Z
      // 266: aload 3
      // 267: ifnonnull 2d2
      // 26a: goto 274
      // 26d: checkcast net/minecraft/class_151
      // 270: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 273: athrow
      // 274: ifeq 2b0
      // 277: goto 281
      // 27a: checkcast net/minecraft/class_151
      // 27d: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 280: athrow
      // 281: getstatic org/rusherhack/client/impl/T.C_043F Lorg/rusherhack/client/impl/T;
      // 284: invokestatic org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 287: aload 3
      // 288: ifnonnull 2d2
      // 28b: goto 295
      // 28e: checkcast net/minecraft/class_151
      // 291: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 294: athrow
      // 295: ifne 2b0
      // 298: goto 2a2
      // 29b: checkcast net/minecraft/class_151
      // 29e: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2a1: athrow
      // 2a2: bipush 3
      // 2a3: bipush 4
      // 2a4: iand
      // 2a5: bipush 1
      // 2a6: dup
      // 2a7: pop2
      // 2a8: ireturn
      // 2a9: checkcast net/minecraft/class_151
      // 2ac: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2af: athrow
      // 2b0: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2b3: checkcast net/minecraft/class_310
      // 2b6: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2b9: invokestatic net/minecraft/class_746.method_6047 ()Lnet/minecraft/class_1799;
      // 2bc: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2bf: checkcast net/minecraft/class_310
      // 2c2: getfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 2c5: astore 16
      // 2c7: checkcast net/minecraft/class_1799
      // 2ca: aload 16
      // 2cc: checkcast net/minecraft/class_239
      // 2cf: invokestatic org/rusherhack/client/GlobalsImpl7.EventImpl8 (Lnet/minecraft/class_1799;Lnet/minecraft/class_239;)Z
      // 2d2: aload 3
      // 2d3: ifnonnull 32e
      // 2d6: ifne 320
      // 2d9: goto 2e3
      // 2dc: checkcast net/minecraft/class_151
      // 2df: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2e2: athrow
      // 2e3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2e6: checkcast net/minecraft/class_310
      // 2e9: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2ec: invokestatic net/minecraft/class_746.method_6079 ()Lnet/minecraft/class_1799;
      // 2ef: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2f2: checkcast net/minecraft/class_310
      // 2f5: getfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 2f8: astore 17
      // 2fa: checkcast net/minecraft/class_1799
      // 2fd: aload 17
      // 2ff: checkcast net/minecraft/class_239
      // 302: invokestatic org/rusherhack/client/GlobalsImpl7.EventImpl8 (Lnet/minecraft/class_1799;Lnet/minecraft/class_239;)Z
      // 305: aload 3
      // 306: ifnonnull 332
      // 309: goto 313
      // 30c: checkcast net/minecraft/class_151
      // 30f: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 312: athrow
      // 313: ifeq 331
      // 316: goto 320
      // 319: checkcast net/minecraft/class_151
      // 31c: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 31f: athrow
      // 320: bipush 1
      // 321: dup
      // 322: dup
      // 323: pop2
      // 324: goto 32e
      // 327: checkcast net/minecraft/class_151
      // 32a: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32d: athrow
      // 32e: goto 335
      // 331: bipush 0
      // 332: bipush 1
      // 333: dup
      // 334: pop2
      // 335: istore 4
      // 337: aload 5
      // 339: checkcast org/rusherhack/client/impl/Module_9862F5
      // 33c: getfield org/rusherhack/client/impl/Module_9862F5.Ŧ Lorg/rusherhack/core/setting/EnumSetting;
      // 33f: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 342: checkcast org/rusherhack/client/impl/C_038E
      // 345: checkcast org/rusherhack/client/impl/C_038E
      // 348: getfield org/rusherhack/client/impl/C_038E.item Lnet/minecraft/class_1792;
      // 34b: invokestatic net/minecraft/class_1792.method_7854 ()Lnet/minecraft/class_1799;
      // 34e: getstatic net/minecraft/class_9334.field_50075 Lnet/minecraft/class_9331;
      // 351: checkcast net/minecraft/class_9331
      // 354: invokestatic net/minecraft/class_1799.method_57826 (Lnet/minecraft/class_9331;)Z
      // 357: istore 0
      // 358: aload 5
      // 35a: checkcast org/rusherhack/client/impl/Module_9862F5
      // 35d: getfield org/rusherhack/client/impl/Module_9862F5.E Lorg/rusherhack/core/setting/BooleanSetting;
      // 360: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 363: checkcast java/lang/Boolean
      // 366: invokestatic java/lang/Boolean.booleanValue ()Z
      // 369: aload 3
      // 36a: ifnonnull 447
      // 36d: ifeq 436
      // 370: goto 37a
      // 373: checkcast net/minecraft/class_151
      // 376: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 379: athrow
      // 37a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 37d: checkcast net/minecraft/class_310
      // 380: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 383: checkcast net/minecraft/class_315
      // 386: getfield net/minecraft/class_315.field_1904 Lnet/minecraft/class_304;
      // 389: invokestatic net/minecraft/class_304.method_1434 ()Z
      // 38c: aload 3
      // 38d: ifnonnull 447
      // 390: goto 39a
      // 393: checkcast net/minecraft/class_151
      // 396: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 399: athrow
      // 39a: ifeq 436
      // 39d: goto 3a7
      // 3a0: checkcast net/minecraft/class_151
      // 3a3: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3a6: athrow
      // 3a7: iload 0
      // 3a8: aload 3
      // 3a9: ifnonnull 447
      // 3ac: goto 3b6
      // 3af: checkcast net/minecraft/class_151
      // 3b2: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b5: athrow
      // 3b6: ifeq 436
      // 3b9: goto 3c3
      // 3bc: checkcast net/minecraft/class_151
      // 3bf: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c2: athrow
      // 3c3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3c6: checkcast net/minecraft/class_310
      // 3c9: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 3cc: invokestatic net/minecraft/class_746.method_6047 ()Lnet/minecraft/class_1799;
      // 3cf: checkcast net/minecraft/class_1799
      // 3d2: invokestatic org/rusherhack/client/api/utils/ItemUtils.isSword (Lnet/minecraft/class_1799;)Z
      // 3d5: aload 3
      // 3d6: ifnonnull 447
      // 3d9: goto 3e3
      // 3dc: checkcast net/minecraft/class_151
      // 3df: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3e2: athrow
      // 3e3: ifeq 436
      // 3e6: goto 3f0
      // 3e9: checkcast net/minecraft/class_151
      // 3ec: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3ef: athrow
      // 3f0: aload 5
      // 3f2: iload 4
      // 3f4: aload 3
      // 3f5: ifnonnull 420
      // 3f8: goto 402
      // 3fb: checkcast net/minecraft/class_151
      // 3fe: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 401: athrow
      // 402: ifne 41f
      // 405: goto 40f
      // 408: checkcast net/minecraft/class_151
      // 40b: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 40e: athrow
      // 40f: bipush 3
      // 410: bipush 5
      // 411: iand
      // 412: dup
      // 413: dup
      // 414: pop2
      // 415: goto 423
      // 418: checkcast net/minecraft/class_151
      // 41b: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 41e: athrow
      // 41f: bipush 0
      // 420: bipush 1
      // 421: dup
      // 422: pop2
      // 423: istore 18
      // 425: checkcast org/rusherhack/client/impl/Module_9862F5
      // 428: iload 18
      // 42a: putfield org/rusherhack/client/impl/Module_9862F5.Rusherhack$52 Z
      // 42d: aload 5
      // 42f: checkcast org/rusherhack/client/impl/Module_9862F5
      // 432: getfield org/rusherhack/client/impl/Module_9862F5.Rusherhack$52 Z
      // 435: ireturn
      // 436: aload 5
      // 438: checkcast org/rusherhack/client/impl/Module_9862F5
      // 43b: getfield org/rusherhack/client/impl/Module_9862F5.ό Lorg/rusherhack/core/setting/BooleanSetting;
      // 43e: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 441: checkcast java/lang/Boolean
      // 444: invokestatic java/lang/Boolean.booleanValue ()Z
      // 447: aload 3
      // 448: ifnonnull 47a
      // 44b: aload 5
      // 44d: swap
      // 44e: ifeq 46b
      // 451: goto 45b
      // 454: checkcast net/minecraft/class_151
      // 457: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 45a: athrow
      // 45b: checkcast org/rusherhack/client/impl/Module_9862F5
      // 45e: getfield org/rusherhack/client/impl/Module_9862F5.Ȇ Z
      // 461: goto 4b5
      // 464: checkcast net/minecraft/class_151
      // 467: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 46a: athrow
      // 46b: checkcast org/rusherhack/client/impl/Module_9862F5
      // 46e: getfield org/rusherhack/client/impl/Module_9862F5.C_050D Lorg/rusherhack/client/api/setting/BindSetting;
      // 471: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 474: checkcast org/rusherhack/core/bind/key/IKey
      // 477: invokestatic org/rusherhack/core/bind/key/IKey.isKeyDown ()Z
      // 47a: aload 3
      // 47b: ifnonnull 4b2
      // 47e: ifeq 4b1
      // 481: goto 48b
      // 484: checkcast net/minecraft/class_151
      // 487: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 48a: athrow
      // 48b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 48e: checkcast net/minecraft/class_310
      // 491: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 494: ifnonnull 4b1
      // 497: goto 4a1
      // 49a: checkcast net/minecraft/class_151
      // 49d: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4a0: athrow
      // 4a1: bipush 3
      // 4a2: bipush 5
      // 4a3: iand
      // 4a4: dup
      // 4a5: dup
      // 4a6: pop2
      // 4a7: goto 4b5
      // 4aa: checkcast net/minecraft/class_151
      // 4ad: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4b0: athrow
      // 4b1: bipush 0
      // 4b2: bipush 1
      // 4b3: dup
      // 4b4: pop2
      // 4b5: istore 7
      // 4b7: iload 7
      // 4b9: aload 3
      // 4ba: ifnonnull 553
      // 4bd: ifeq 54f
      // 4c0: goto 4ca
      // 4c3: checkcast net/minecraft/class_151
      // 4c6: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4c9: athrow
      // 4ca: aload 5
      // 4cc: checkcast org/rusherhack/client/impl/Module_9862F5
      // 4cf: getfield org/rusherhack/client/impl/Module_9862F5.ό Lorg/rusherhack/core/setting/BooleanSetting;
      // 4d2: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4d5: checkcast java/lang/Boolean
      // 4d8: invokestatic java/lang/Boolean.booleanValue ()Z
      // 4db: aload 3
      // 4dc: ifnonnull 553
      // 4df: goto 4e9
      // 4e2: checkcast net/minecraft/class_151
      // 4e5: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4e8: athrow
      // 4e9: ifne 54f
      // 4ec: goto 4f6
      // 4ef: checkcast net/minecraft/class_151
      // 4f2: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4f5: athrow
      // 4f6: iload 0
      // 4f7: aload 3
      // 4f8: ifnonnull 553
      // 4fb: goto 505
      // 4fe: checkcast net/minecraft/class_151
      // 501: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 504: athrow
      // 505: ifeq 54f
      // 508: goto 512
      // 50b: checkcast net/minecraft/class_151
      // 50e: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 511: athrow
      // 512: aload 5
      // 514: iload 4
      // 516: aload 3
      // 517: ifnonnull 542
      // 51a: goto 524
      // 51d: checkcast net/minecraft/class_151
      // 520: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 523: athrow
      // 524: ifne 541
      // 527: goto 531
      // 52a: checkcast net/minecraft/class_151
      // 52d: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 530: athrow
      // 531: bipush 3
      // 532: bipush 5
      // 533: iand
      // 534: dup
      // 535: dup
      // 536: pop2
      // 537: goto 545
      // 53a: checkcast net/minecraft/class_151
      // 53d: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 540: athrow
      // 541: bipush 0
      // 542: bipush 1
      // 543: dup
      // 544: pop2
      // 545: istore 19
      // 547: checkcast org/rusherhack/client/impl/Module_9862F5
      // 54a: iload 19
      // 54c: putfield org/rusherhack/client/impl/Module_9862F5.Rusherhack$52 Z
      // 54f: bipush 0
      // 550: bipush 1
      // 551: dup
      // 552: pop2
      // 553: istore 0
      // 554: aload 5
      // 556: checkcast org/rusherhack/client/impl/Module_9862F5
      // 559: getfield org/rusherhack/client/impl/Module_9862F5.C_050D Lorg/rusherhack/client/api/setting/BindSetting;
      // 55c: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 55f: dup
      // 560: astore 8
      // 562: instanceof org/rusherhack/client/api/bind/key/GLFWKey
      // 565: aload 3
      // 566: ifnonnull 621
      // 569: ifeq 61f
      // 56c: goto 576
      // 56f: checkcast net/minecraft/class_151
      // 572: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 575: athrow
      // 576: aload 8
      // 578: checkcast org/rusherhack/client/api/bind/key/GLFWKey
      // 57b: astore 6
      // 57d: new net/minecraft/class_11908
      // 580: dup
      // 581: aload 6
      // 583: invokestatic org/rusherhack/client/api/bind/key/GLFWKey.getKeyCode ()I
      // 586: aload 6
      // 588: invokestatic org/rusherhack/client/api/bind/key/GLFWKey.getScanCode ()I
      // 58b: bipush -1
      // 58c: bipush 1
      // 58d: dup
      // 58e: pop2
      // 58f: invokespecial net/minecraft/class_11908.<init> (III)V
      // 592: astore 8
      // 594: new net/minecraft/class_11909
      // 597: dup
      // 598: dconst_0
      // 599: dup2
      // 59a: new net/minecraft/class_11910
      // 59d: dup
      // 59e: aload 6
      // 5a0: invokestatic org/rusherhack/client/api/bind/key/GLFWKey.getKeyCode ()I
      // 5a3: bipush -1
      // 5a4: bipush 1
      // 5a5: dup
      // 5a6: pop2
      // 5a7: invokespecial net/minecraft/class_11910.<init> (II)V
      // 5aa: invokespecial net/minecraft/class_11909.<init> (DDLnet/minecraft/class_11910;)V
      // 5ad: astore 6
      // 5af: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 5b2: checkcast net/minecraft/class_310
      // 5b5: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 5b8: checkcast net/minecraft/class_315
      // 5bb: getfield net/minecraft/class_315.field_1904 Lnet/minecraft/class_304;
      // 5be: aload 8
      // 5c0: checkcast net/minecraft/class_11908
      // 5c3: invokestatic net/minecraft/class_304.method_1417 (Lnet/minecraft/class_11908;)Z
      // 5c6: aload 3
      // 5c7: ifnonnull 617
      // 5ca: ifne 609
      // 5cd: goto 5d7
      // 5d0: checkcast net/minecraft/class_151
      // 5d3: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5d6: athrow
      // 5d7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 5da: checkcast net/minecraft/class_310
      // 5dd: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 5e0: checkcast net/minecraft/class_315
      // 5e3: getfield net/minecraft/class_315.field_1904 Lnet/minecraft/class_304;
      // 5e6: aload 6
      // 5e8: checkcast net/minecraft/class_11909
      // 5eb: invokestatic net/minecraft/class_304.method_1433 (Lnet/minecraft/class_11909;)Z
      // 5ee: aload 3
      // 5ef: ifnonnull 61b
      // 5f2: goto 5fc
      // 5f5: checkcast net/minecraft/class_151
      // 5f8: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5fb: athrow
      // 5fc: ifeq 61a
      // 5ff: goto 609
      // 602: checkcast net/minecraft/class_151
      // 605: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 608: athrow
      // 609: bipush 1
      // 60a: dup
      // 60b: dup
      // 60c: pop2
      // 60d: goto 617
      // 610: checkcast net/minecraft/class_151
      // 613: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 616: athrow
      // 617: goto 61e
      // 61a: bipush 0
      // 61b: bipush 1
      // 61c: dup
      // 61d: pop2
      // 61e: istore 0
      // 61f: iload 7
      // 621: aload 3
      // 622: ifnonnull 67e
      // 625: ifeq 67a
      // 628: goto 632
      // 62b: checkcast net/minecraft/class_151
      // 62e: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 631: athrow
      // 632: iload 4
      // 634: aload 3
      // 635: ifnonnull 679
      // 638: goto 642
      // 63b: checkcast net/minecraft/class_151
      // 63e: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 641: athrow
      // 642: ifeq 66b
      // 645: goto 64f
      // 648: checkcast net/minecraft/class_151
      // 64b: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 64e: athrow
      // 64f: iload 0
      // 650: aload 3
      // 651: ifnonnull 67e
      // 654: goto 65e
      // 657: checkcast net/minecraft/class_151
      // 65a: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 65d: athrow
      // 65e: ifne 67a
      // 661: goto 66b
      // 664: checkcast net/minecraft/class_151
      // 667: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 66a: athrow
      // 66b: bipush 1
      // 66c: dup
      // 66d: dup
      // 66e: pop2
      // 66f: goto 679
      // 672: checkcast net/minecraft/class_151
      // 675: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 678: athrow
      // 679: ireturn
      // 67a: bipush 0
      // 67b: bipush 1
      // 67c: dup
      // 67d: pop2
      // 67e: ireturn
      // 67f: aload 5
      // 681: checkcast org/rusherhack/client/impl/Module_9862F5
      // 684: getfield org/rusherhack/client/impl/Module_9862F5.Game$6 Lorg/rusherhack/core/setting/EnumSetting;
      // 687: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 68a: getstatic org/rusherhack/client/impl/C_0203.HEALTH Lorg/rusherhack/client/impl/C_0203;
      // 68d: if_acmpne 69e
      // 690: bipush 4
      // 691: bipush 5
      // 692: ixor
      // 693: dup
      // 694: dup
      // 695: pop2
      // 696: ireturn
      // 697: checkcast net/minecraft/class_151
      // 69a: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 69d: athrow
      // 69e: bipush 0
      // 69f: bipush 1
      // 6a0: dup
      // 6a1: pop2
      // 6a2: ireturn
   }

   @Subscribe
   private void EventCancellableImpl14(EventImpl10 var1) {
      label30: {
         int[] var4 = ƒ();
         org.rusherhack.client.impl.events.game.EventImpl10.Ä();
         class_746 var10002 = class_1657.equals(Globals.mc.field_1724);
         if (var4 == null) {
            if (var10002 == false) {
               return;
            }

            var10002 = Globals.mc.field_1724;
            if (var4 != null) {
               break label30;
            }

            class_746.method_45015();
         }

         if (var10002 == false) {
            return;
         }
      }

      class_1799 var9 = class_1799.field_8037;
      class_746.method_5673(class_1304.field_6171, var9);
   }

   public Module_9862F5() {
      super(Scrollbar.$("};H!h!H+Q"), DrawMode.$("Erphifpngfhk}'tkedat$f$sksaj$nj'}hqu$hbalfjc"), ModuleCategory.COMBAT);
      String var10003 = DrawMode.$("Lbekpo");
      boolean var10006 = true;
      Integer var10004 = 8;
      int var10005 = 3 & 4;
      int var10007 = 1;
      Integer var9 = var10005;
      int var10008 = 1;
      (new NumberSetting<Integer>(var10003, var10004, var9, 20)).Ə = NumberSetting.setVisibility(() -> {
         C_0203 var10001 = (C_0203)Setting.getValue();
         return C_0203.equals(C_0203.HEALTH);
      });
      this.Ŧ = new EnumSetting<>(Scrollbar.$("}\"H+N ]:Y\u0007H+Q"), C_038E.CRYSTAL);
      String var8 = DrawMode.$("FqskEhhgl");
      String var10 = Scrollbar.$("\u000fI:S#]:U-]\"P7\u001c,P!_%OnI=U [nE!I<\u001c=T'Y\"X");
      var10008 = 2 ^ 3;
      (new BooleanSetting(var8, var10, true ^ true)).Ȥ = BooleanSetting.setVisibility(() -> {
         if (Setting.getValue() == C_038E.SHIELD) {
            int var1 = 3 & 5;
            return true & true;
         } else {
            boolean var10003x = true;
            return false;
         }
      });
      String var14 = DrawMode.$("Kih~MiA\u007ftkktmhjUeicb");
      String var20 = Scrollbar.$("\u0001R\"En^\"S-WnE!I<\u001c=T'Y\"XnR+]<\u001c/RnY6L\"S=U!R");
      int var10011 = 3 & 5;
      this.Ƣ = new BooleanSetting(var14, var20, true & true);
      String var15 = DrawMode.$("FhsaujfpbSoai");
      var10008 = 5 >> 3;
      int var10010 = 1;
      this.EnumSetting$2 = new BooleanSetting(var15, Boolean.valueOf((var10008 != 0)));
      String var12 = Scrollbar.$("n+M;U<Y=};H!\u007f<E=H/P");
      var10007 = 2 & 5;
      int var10009 = 1;
      this.C_0293 = new BooleanSetting(var12, Boolean.valueOf((var10007 != 0)));
      String var11 = DrawMode.$("Wpku`Rwb");
      var10008 = 2 ^ 3;
      (new BooleanSetting(var11, true ^ true)).E = BooleanSetting.setVisibility(() -> {
         class_1792.method_7854();
         return class_1799.method_57826(class_9334.field_50075);
      });
      this.C_050D = new BindSetting(Scrollbar.$("w+E\u0006Y\"X"), NullKey.INSTANCE);
      String var13 = DrawMode.$("Phc`hb");
      var10009 = 3 >> 1;
      (new BooleanSetting(var13, Boolean.valueOf((3 >> 1 != 0)))).ό = BooleanSetting.onChange(var1 -> {
         Module_9862F5 var9x = this;
         int var10001 = 5 >> 3;
         boolean var10003x = true;
         int var8x = var10001;
         var9x.Ȇ = (var8x != 0);
      });
      String var10014 = Scrollbar.$("h!H+Q\u0019T+R");
      int var10017 = 3 & 5;
      this.Ɨ = new BooleanSetting(var10014, true & true);
      var10014 = DrawMode.$("Bfhk@nwseigb");
      int var68 = 1;
      Integer var10015 = 20;
      int var10016 = 3 & 4;
      int var10018 = 1;
      Integer var59 = var10016;
      int var10019 = 1;
      this.Ϝ = new NumberSetting<>(var10014, var10015, var59, 20);
      String var10013 = Scrollbar.$("\u0000S z;P\"}<Q!N");
      int var60 = 2 ^ 3;
      this.C_0207 = new BooleanSetting(var10013, true ^ true);
      String var10012 = DrawMode.$("KaslfhDv~wsek");
      int var41 = 2 & 5;
      boolean var52 = true;
      this.ŋ = new BooleanSetting(var10012, Boolean.valueOf((var41 != 0)));
      String var31 = Scrollbar.$("\u0006S:^/N\u001eN'S<U:E");
      int var36 = 3 & 4;
      boolean var49 = true;
      this.EventImpl10 = new BooleanSetting(var31, Boolean.valueOf((var36 != 0)));
      String var27 = DrawMode.$("Cake~");
      var10011 = 3 & 4;
      boolean var42 = true;
      Integer var33 = var10011;
      int var37 = 2 & 5;
      boolean var50 = true;
      Integer var38 = var37;
      boolean var53 = true;
      this.Render$25 = new NumberSetting<>(var27, var33, var38, 20);
      String var25 = Scrollbar.$("\u001dH!L\u0003S:U!R");
      var10010 = 3 >> 2;
      boolean var39 = true;
      this.C_0466 = new BooleanSetting(var25, Boolean.valueOf((var10010 != 0)));
      String var23 = DrawMode.$("WskwAfpnj`");
      int var34 = 3 >> 1;
      this.ő = new BooleanSetting(var23, Boolean.valueOf((3 >> 1 != 0)));
      String var17 = Scrollbar.$("k&U\"Y\u000b]:U [");
      var10010 = 3 & 5;
      (new BooleanSetting(var17, true & true)).Rusherhack$91 = BooleanSetting.setVisibility(() -> {
         int[] var3 = ƒ();
         Boolean var10001 = (Boolean)Setting.getValue();
         if (!Boolean.booleanValue()) {
            int var4 = 3 & 5;
            return true & true;
         } else {
            boolean var10004x = true;
            return false;
         }
      });
      String var18 = DrawMode.$("FftkutsmhjDlbgl");
      var10010 = 2 ^ 3;
      (new BooleanSetting(var18, true ^ true)).w = BooleanSetting.setVisibility(() -> {
         C_0203 var10001 = (C_0203)Setting.getValue();
         return C_0203.equals(C_0203.HEALTH);
      });
      var10013 = Scrollbar.$("u J+R:S<E");
      var60 = 3 & 5;
      this.Ġ = new BooleanSetting(var10013, true & true);
      var10013 = DrawMode.$("Ghjsenjbvt");
      var60 = 2 ^ 3;
      this.ė = new BooleanSetting(var10013, true ^ true);
      var10012 = Scrollbar.$("\u001dS(H");
      int var45 = 3 >> 2;
      boolean var54 = true;
      this.Rusherhack$41 = new BooleanSetting(var10012, Boolean.valueOf((var45 != 0)));
      this.Rusherhack$38 = new ConcurrentLinkedQueue<>();
      this.URLClassLoaderImpl = new Timer();
      ʠ = this;
      org.rusherhack.client.RusherhackImpl49.Ɣ();
      String var26 = DrawMode.$("mtEdpnrb");
      IFieldRegistry$Accessor var7 = this::RusherhackImpl55;
      FieldRegistryImpl.registerField(this, var26, var7);
      var34 = 3 & 5;
      BooleanSetting.setHidden(true & true);
      int var46 = 5 >> 2;
      BooleanSetting.setHidden((5 >> 2 != 0));
      var60 = 3 & 5;
      BooleanSetting.setHidden(true & true);
      var10018 = 4 ^ 5;
      BooleanSetting.setHidden(true ^ true);
      int var55 = 3 >> 1;
      Setting[] var47 = new Setting[3 >> 1];
      int var56 = 1;
      var56 = 3 ^ 3;
      var68 = true;
      var47[var56] = this.Ƣ;
      Setting.addSubSettings(var47);
      int var64 = 1;
      Setting[] var51 = new Setting[3];
      var64 = true;
      var64 = 3 >> 2;
      int var75 = 1;
      var51[var64] = this.C_0293;
      var75 = 2 ^ 3;
      var51[2 ^ 3] = this.E;
      int var77 = 1;
      var51[2] = this.C_050D;
      Setting.addSubSettings(var51);
      var68 = 4 ^ 5;
      Setting[] var58 = new Setting[4 ^ 5];
      int var71 = 1;
      var71 = 3 & 4;
      var10019 = true;
      var58[var71] = this.ό;
      Setting.addSubSettings(var58);
      var77 = true;
      Setting[] var67 = new Setting[3];
      var77 = true;
      var77 = 3 ^ 3;
      int var10020 = 1;
      var67[var77] = this.Ϝ;
      var10020 = 4 ^ 5;
      var67[4 ^ 5] = this.C_0207;
      boolean var86 = true;
      var67[2] = this.ŋ;
      Setting.addSubSettings(var67);
      var10019 = true;
      Setting[] var73 = new Setting[15];
      var10019 = true;
      var10019 = 3 & 4;
      int var10021 = 1;
      var73[var10019] = this.Game$6;
      var10021 = 4 ^ 5;
      var73[4 ^ 5] = this.Ə;
      boolean var88 = true;
      var73[2] = this.w;
      var88 = true;
      var73[3] = this.Ŧ;
      var88 = true;
      var73[4] = this.Ȥ;
      var88 = true;
      var73[5] = this.EnumSetting$2;
      var88 = true;
      var73[6] = this.Ɨ;
      var88 = true;
      var73[7] = this.EventImpl10;
      var88 = true;
      var73[8] = this.Ġ;
      var88 = true;
      var73[9] = this.ė;
      var88 = true;
      var73[10] = this.Render$25;
      var88 = true;
      var73[11] = this.Rusherhack$41;
      var88 = true;
      var73[12] = this.C_0466;
      var88 = true;
      var73[13] = this.ő;
      var88 = true;
      var73[14] = this.Rusherhack$91;
      Module.registerSettings(var73);
   }

   @Subscribe(priority = 50)
   private void Ɨ(EventUpdate var1) {
      int[] var4 = ƒ();
      Module_9862F5 var21 = this;
      int var10003 = 2 & 5;
      boolean var10005 = true;
      int var10 = 3 & 5;
      int var11 = var10003;
      int var12 = InventoryUtils.getItemCount(class_1802.field_8288, (var11 != 0), (var10 != 0));
      var21.Ȗ = var12;
      Object var10000 = var21.ɕ;
      if (var4 == null) {
         if (var21.ɕ > 0) {
            Queue var24 = var21.Rusherhack$38;
            Queue.clear();
            Timer var25 = ((Module_9862F5)var24).URLClassLoaderImpl;
            Timer.reset();
            int var35 = 4 ^ 5;
            int var13 = ((Module_9862F5)var25).ɕ - (4 ^ 5);
            ((Module_9862F5)var25).ɕ = var13;
            return;
         }

         var10000 = var21;
         RusherhackImpl55();
      }

      Module_9862F5 var34;
      label285: {
         Object var10001;
         label258: {
            if (var4 == null) {
               if (var10000 == 0) {
                  Object var10002;
                  var10000 = var21.Rusherhack$41;
                  var10001 = (Boolean)Setting.getValue();
                  var10002 = Boolean.booleanValue();
                  label253:
                  if (var4 == null) {
                     if (var10002 != 0) {
                        var10002 = Globals.mc.field_1724;
                        class_746.method_6079();
                        boolean var10004 = class_1799.method_7960();
                        if (var4 != null) {
                           break label253;
                        }

                        if (!var10004) {
                           return;
                        }
                     }

                     var10002 = Globals.mc.field_1724;
                     class_746.method_68878();
                  }

                  if (var4 == null) {
                     if (var10002 != 0) {
                        return;
                     }

                     var10002 = Globals.mc.field_1755 instanceof class_476;
                  }

                  label202:
                  if (var4 == null) {
                     if (var10002 != 0) {
                        var10002 = var21.Ġ;
                        Boolean var26 = (Boolean)Setting.getValue();
                        boolean var32 = Boolean.booleanValue();
                        if (var4 != null) {
                           break label202;
                        }

                        if (!var32) {
                           return;
                        }
                     }

                     var10002 = var21.ė;
                     Boolean var27 = (Boolean)Setting.getValue();
                     Boolean.booleanValue();
                  }

                  label245: {
                     label267: {
                        var10003 = (int)var4;
                        label243:
                        if (var4 == null) {
                           if (var10002 == 0) {
                              var10002 = Globals.mc.field_1755 instanceof class_490;
                              var10003 = (int)var4;
                              if (var4 != null) {
                                 break label243;
                              }

                              if (var10002 == 0) {
                                 var10002 = Globals.mc.field_1755 instanceof class_465;
                                 var10003 = (int)var4;
                                 if (var4 != null) {
                                    break label243;
                                 }

                                 if (var10002 != 0) {
                                    return;
                                 }
                              }
                           }

                           var10002 = var21;
                           var29 = var4;
                           if (var4 != null) {
                              break label267;
                           }

                           var10003 = Module_8EDE0D();
                        }

                        if (var10002 == 0) {
                           break label245;
                        }

                        var29 = Setting.getValue();
                     }

                     var10003 = (int)((C_038E)var29).item;
                  }

                  Object var19 = var10003;
                  class_746.method_6079();
                  var10005 = class_1799.method_31574((class_1792)var19);
                  if (var4 == null) {
                     if (var10005 != 0) {
                        return;
                     }

                     var10005 = (boolean)var19;
                     Boolean var10007 = (Boolean)Setting.getValue();
                     boolean var10008 = Boolean.booleanValue();
                     int var10009 = 3 ^ 3;
                     boolean var10011 = true;
                     int var14 = var10009;
                     boolean var15 = var10008;
                     InventoryUtils.findItem((class_1792)var10007, var15, (var14 != 0));
                  }

                  Object var5 = var10005;
                  boolean var40 = true;
                  if (var4 != null) {
                     break label258;
                  }

                  if (var10005 != -1) {
                     label269: {
                        BooleanSetting var10006 = AutoEat.Փ();
                        if (var4 == null) {
                           if (var10006 == false) {
                              break label269;
                           }

                           var10006 = var21.ő;
                           Boolean var36 = (Boolean)Setting.getValue();
                           Boolean.booleanValue();
                        }

                        if (var4 == null) {
                           if (var10006 != false) {
                              int var38 = 3 ^ 3;
                              boolean var42 = true;
                              int var16 = var38;
                              AutoEat.č.Ն = (var16 != 0);
                              var38 = 5 >> 3;
                              var42 = true;
                              class_304.method_23481((var38 != 0));
                              break label269;
                           }

                           var34 = var21;
                           if (var4 != null) {
                              break label285;
                           }

                           var10006 = var21.Rusherhack$91;
                           Boolean var37 = (Boolean)Setting.getValue();
                           Boolean.booleanValue();
                        }

                        if (var10006 == false) {
                           var34 = var21;
                           break label285;
                        }
                     }

                     Object var18 = var5;
                     Queue.offer(() -> lambda$onUpdate$6(var18));
                  }
               }

               var10000 = var21;
               RusherhackImpl55();
            }

            var10001 = var10000;
         }

         Object var20 = var10001;

         while (true) {
            if (var10000 != 0) {
               var10000 = var21.URLClassLoaderImpl;
               Integer var23 = (Integer)Setting.getValue();
               boolean var30 = Timer.ticksPassed(Integer.intValue());
               if (var4 != null || var4 != null) {
                  break;
               }

               Runnable var22;
               if (var30 && (var22 = (Runnable)Queue.poll()) != null) {
                  Runnable.run();
                  Timer.reset();
                  continue;
               }
            }

            var10000 = var20;
            break;
         }

         if (var4 == null) {
            if (var10000 == 0) {
               return;
            }

            var10000 = var21;
            RusherhackImpl55();
         }

         if (var4 == null) {
            if (var10000 != 0) {
               return;
            }

            var10000 = Globals.mc.field_1755 instanceof class_465;
         }

         if (var4 == null) {
            if (var10000 == 0) {
               class_634.method_52787(new class_2815(Globals.mc.field_1724.field_7512.field_7763));
            }

            var10000 = Globals.mc.field_1690.field_1904;
            class_304.method_1434();
         }

         if (var4 == null) {
            if (var10000 != 0) {
               return;
            }

            var10000 = var21.Rusherhack$52;
         }

         if (var10000 != 0) {
            var10003 = 2 ^ 3;
            class_304.method_23481(true ^ true);
         }

         return;
      }

      boolean var41 = true;
      int var17 = 10;
      var34.ɕ = var17;
   }

   @Override
   public String getMetadata() {
      return String.valueOf(this.Ȗ);
   }

   @Subscribe
   private void ColorSetting$10(EventKeyboard var1) {
      int[] var4;
      Object var6;
      Object var10001;
      label45: {
         var4 = ƒ();
         var6 = this;
         var10001 = EventKeyboard.getAction();
         if (var4 == null) {
            int var10002 = 4 ^ 5;
            int var10004 = 4 ^ 5;
            if (var10001 != var10002) {
               return;
            }

            var10001 = ((Module_9862F5)var6).C_050D;
            var10002 = (int)(this = Setting.getValue());
            if (var4 != null) {
               break label45;
            }

            boolean var13 = var10002 instanceof KeyboardKey;
         }

         if (var10001 == 0) {
            return;
         }

         var10001 = this;
      }

      KeyboardKey var5 = (KeyboardKey)var10001;
      EventKeyboard.getKey();
      if (var5 == GLFWKey.getKeyCode()) {
         int var14;
         label30: {
            var14 = ((Module_9862F5)var6).Ȇ;
            if (var4 == null) {
               if (!((Module_9862F5)var6).Ȇ) {
                  var14 = 5 >> 2;
                  int var15 = 5 >> 2;
                  break label30;
               }

               var14 = 0;
            }

            boolean var10006 = true;
         }

         int var11 = var14;
         ((Module_9862F5)var6).Ȇ = (var11 != 0);
      }
   }

   @Subscribe(priority = -1337)
   private void Rusherhack$113(EventMove var1) {
      int[] var4 = ƒ();
      EventMove var5 = var1;
      Module_9862F5 var6 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      Queue var10002 = Boolean.booleanValue();
      if (var4 == null) {
         if (var10002 == false) {
            return;
         }

         var10002 = var6.Rusherhack$38;
         Queue.isEmpty();
      }

      if (var10002 == false) {
         double var10003 = 0.0;
         EventMove.setMotion((double)var5, Math.min(EventMove.getY(), 0.0), 0.0);
      }
   }

   @Subscribe
   private void C_0517(EventMouse$Key param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(0)], [const(1)], [null]] for selector of type Lorg/rusherhack/client/impl/Module_9862F5;
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchHeadExprent.checkExprTypeBounds(SwitchHeadExprent.java:63)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.checkTypeExpr(VarTypeProcessor.java:156)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.checkTypeExprent(VarTypeProcessor.java:137)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.lambda$processVarTypes$2(VarTypeProcessor.java:125)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.DirectGraph.iterateExprents(DirectGraph.java:114)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.processVarTypes(VarTypeProcessor.java:125)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.calculateVarTypes(VarTypeProcessor.java:44)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarVersionsProcessor.setVarVersions(VarVersionsProcessor.java:68)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarProcessor.setVarVersions(VarProcessor.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:241)
      //
      // Bytecode:
      // 00: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 03: astore 4
      // 05: aload 0
      // 06: astore 6
      // 08: aload 1
      // 09: invokestatic org/rusherhack/client/api/events/client/input/EventMouse$Key.getAction ()I
      // 0c: aload 4
      // 0e: ifnonnull 52
      // 11: lookupswitch 181 2 0 154 1 34
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 6
      // 35: checkcast org/rusherhack/client/impl/Module_9862F5
      // 38: getfield org/rusherhack/client/impl/Module_9862F5.C_050D Lorg/rusherhack/client/api/setting/BindSetting;
      // 3b: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3e: dup
      // 3f: astore 0
      // 40: aload 4
      // 42: ifnonnull 56
      // 45: instanceof org/rusherhack/client/api/bind/key/MouseKey
      // 48: goto 52
      // 4b: checkcast net/minecraft/class_151
      // 4e: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 51: athrow
      // 52: ifeq c6
      // 55: aload 0
      // 56: checkcast org/rusherhack/client/api/bind/key/MouseKey
      // 59: astore 5
      // 5b: aload 1
      // 5c: invokestatic org/rusherhack/client/api/events/client/input/EventMouse$Key.getButton ()I
      // 5f: aload 5
      // 61: invokestatic org/rusherhack/client/api/bind/key/GLFWKey.getKeyCode ()I
      // 64: if_icmpne c6
      // 67: aload 6
      // 69: dup
      // 6a: checkcast org/rusherhack/client/impl/Module_9862F5
      // 6d: getfield org/rusherhack/client/impl/Module_9862F5.Ȇ Z
      // 70: aload 4
      // 72: ifnonnull 9d
      // 75: goto 7f
      // 78: checkcast net/minecraft/class_151
      // 7b: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7e: athrow
      // 7f: ifne 9c
      // 82: goto 8c
      // 85: checkcast net/minecraft/class_151
      // 88: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8b: athrow
      // 8c: bipush 4
      // 8d: bipush 5
      // 8e: ixor
      // 8f: dup
      // 90: dup
      // 91: pop2
      // 92: goto a0
      // 95: checkcast net/minecraft/class_151
      // 98: invokestatic org/rusherhack/client/impl/Module_9862F5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9b: athrow
      // 9c: bipush 0
      // 9d: bipush 1
      // 9e: dup
      // 9f: pop2
      // a0: istore 11
      // a2: checkcast org/rusherhack/client/impl/Module_9862F5
      // a5: iload 11
      // a7: putfield org/rusherhack/client/impl/Module_9862F5.Ȇ Z
      // aa: return
      // ab: aload 6
      // ad: bipush 0
      // ae: ifne ad
      // b1: bipush 2
      // b2: bipush 5
      // b3: iand
      // b4: bipush 1
      // b5: dup
      // b6: pop2
      // b7: aload 4
      // b9: ifnonnull ae
      // bc: istore 12
      // be: checkcast org/rusherhack/client/impl/Module_9862F5
      // c1: iload 12
      // c3: putfield org/rusherhack/client/impl/Module_9862F5.Rusherhack$52 Z
      // c6: return
   }

   @Override
   public void onDisable() {
      int var10001 = 3 ^ 3;
      boolean var10003 = true;
      int var7 = var10001;
      this.Ȇ = (var7 != 0);
   }

   public boolean RusherhackImpl55() {
      int[] var3 = ƒ();
      boolean var10001 = ToggleableModule.isToggled();
      if (var3 == null) {
         if (var10001) {
            Queue var4 = this.Rusherhack$38;
            boolean var10002 = Queue.isEmpty();
            if (var3 != null) {
               return (boolean)var4;
            }

            if (!var10002) {
               int var10004 = 4 ^ 5;
               return true ^ true;
            }
         }

         var10001 = false;
         boolean var10003 = true;
      }

      return var10001;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private boolean Ԍ() {
      int[] var3 = ƒ();
      Module_9862F5 var5 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      boolean var10002 = Boolean.booleanValue();
      if (var3 == null) {
         if (var10002) {
            class_746 var34 = Globals.mc.field_1724;
            boolean var10003 = class_746.method_6115();
            if (var3 != null) {
               return (boolean)var34;
            }

            label189:
            if (!var10003) {
               class_746.method_7357();
               BooleanSetting var10006 = class_1796.method_7904(class_746.method_6079());
               if (var3 == null) {
                  if (var10006 != false) {
                     break label189;
                  }

                  var10006 = var5.Ƣ;
                  Boolean var10007 = (Boolean)Setting.getValue();
                  Boolean.booleanValue();
               }

               if (var3 == null) {
                  if (var10006 != false) {
                     WorldUtils.getEntities();
                     Iterator var4 = List.iterator();

                     label174:
                     while (Iterator.hasNext()) {
                        class_1297 var13;
                        class_746 var10009 = (var13 = (class_1297)Iterator.next()) instanceof class_1511;

                        int var10011;
                        do {
                           label151:
                           if (var3 == null) {
                              if (var10009 != false) {
                                 class_1511 var7 = (class_1511)var13;
                                 var10009 = Globals.mc.field_1724;
                                 float var32;
                                 int var10010 = (var32 = class_746.method_5739(var7) - 12.0F) == 0.0F ? 0 : (var32 < 0.0F ? -1 : 1);
                                 if (var3 != null) {
                                    break label151;
                                 }

                                 if (var10010 <= 0) {
                                    int var10012 = 3 & 5;
                                    return true & true;
                                 }
                              }

                              var10009 = var13 instanceof class_1541;
                           }

                           label209: {
                              label168:
                              if (var3 == null) {
                                 if (var10009 != false) {
                                    class_1541 var6 = (class_1541)var13;
                                    var10009 = Globals.mc.field_1724;
                                    float var33;
                                    int var22 = (var33 = class_746.method_5739(var6) - 8.0F) == 0.0F ? 0 : (var33 < 0.0F ? -1 : 1);
                                    if (var3 != null) {
                                       break label168;
                                    }

                                    if (var22 <= 0) {
                                       int var26 = 5 >> 2;
                                       return (5 >> 2 != 0);
                                    }
                                 }

                                 var19 = var13;
                                 if (var3 != null) {
                                    break label209;
                                 }

                                 var10009 = var13 instanceof class_1548;
                              }

                              if (var10009 == false) {
                                 continue label174;
                              }

                              var19 = var13;
                           }

                           class_1548 var18;
                           int var27;
                           label158: {
                              var18 = (class_1548)var19;
                              var10009 = Globals.mc.field_1724;
                              class_746.method_5739(var18);
                              var27 = class_1548.method_61492();
                              if (var3 == null) {
                                 if (var27 != 0) {
                                    var27 = 12;
                                    boolean var30 = true;
                                    break label158;
                                 }

                                 var27 = 6;
                              }

                              boolean var10014 = true;
                           }

                           if (!(var18 <= var27)) {
                              continue label174;
                           }

                           var10011 = 2 ^ 3;
                           int var10013 = 2 ^ 3;
                        } while (var3 != null);

                        return (var10011 != 0);
                     }

                     Dimension var20 = Dimension.isLoaded();
                     if (var3 == null) {
                        if (var20 == false) {
                           int var21 = 3 & 4;
                           boolean var24 = true;
                           WorldUtils.getBlockEntities((var21 != 0));
                           var4 = List.iterator();

                           while (Iterator.hasNext()) {
                              class_2586 var14;
                              class_2586 var28 = var14 = (class_2586)Iterator.next();
                              if (var3 == null) {
                                 if (!(var28 instanceof class_2587)) {
                                    continue;
                                 }

                                 var28 = var14;
                              }

                              int var29;
                              do {
                                 var28 = (class_2587)var28;
                                 if (!(B.T(class_2587.method_11016()) <= 10.0F)) {
                                    break;
                                 }

                                 var29 = 4 ^ 5;
                                 int var10015 = 4 ^ 5;
                                 if (var3 == null) {
                                    return (var29 != 0);
                                 }
                              } while (var29 != 0);
                           }
                        }

                        var20 = Dimension.NETHER;
                        Dimension.isLoaded();
                     }

                     if (var3 == null) {
                        if (var20 == false) {
                           class_2338 var23 = class_746.method_24515();
                           float var12 = 10.0F;
                           WorldUtils.getSphere(var23, var12);
                           var4 = List.iterator();

                           while (Iterator.hasNext()) {
                              class_2338 var15 = (class_2338)Iterator.next();
                              class_638.method_8320(var15);
                              int var31 = class_2680.method_27852(class_2246.field_23152);

                              while (var31 != 0) {
                                 var31 = 2 ^ 3;
                                 int var10017 = 2 ^ 3;
                                 if (var3 == null) {
                                    return (var31 != 0);
                                 }
                              }
                           }
                        }

                        var20 = false;
                        boolean var25 = true;
                     }

                     return (boolean)var20;
                  }

                  var10006 = true;
                  boolean var10008 = true;
               }

               return (boolean)var10006;
            }
         }

         var10002 = false;
         boolean var10004 = true;
      }

      return var10002;
   }

   @Subscribe(stage = Stage.POST, priority = -100)
   private void b(EventPlayerUpdate var1) {
      int[] var4 = ƒ();
      Module_9862F5 var10 = this;
      if (Setting.getValue() == C_038E.SHIELD) {
         class_746.method_6079();
         Module_9862F5 var10003 = class_1799.method_31574(class_1802.field_8255);
         if (var4 == null) {
            if (var10003 == false) {
               return;
            }

            var10003 = var10;
            Ԍ();
         }

         if (var10003 != false) {
            class_1268 var9 = class_1268.field_5810;
            class_636.method_2919(Globals.mc.field_1724, var9);
            return;
         }
      }
   }

   public static void ʄ(int[] var0) {
      Ӕ = var0;
   }

   public static int[] ƒ() {
      return Ӕ;
   }

   static {
      ʄ((int[])null);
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
