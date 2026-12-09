package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;

public final class Module_A27211 extends ToggleableModule {
   private final BooleanSetting Rusherhack$45;
   private final BooleanSetting C_04CC;
   private final BooleanSetting Ρ;
   private final BooleanSetting C_027A;
   private final EnumSetting<C_03DA> Rusherhack$42 = new EnumSetting<>(ItemUtils.$("o>S\u0004S\u001e"), InputBuilder.$("{QGPLF\tDFG@@@[G"), C_03DA.VOID);
   private final BooleanSetting Ƴ;
   private final BooleanSetting ƿ;
   private final BooleanSetting C_0442;
   private final BooleanSetting ʍ;
   private final BooleanSetting Rusherhack$145;
   private final BooleanSetting C_02B3;
   private final ColorSetting testCommand;
   private final BooleanSetting ԙ;
   private final ColorSetting ArgImpl9;
   private final ColorSetting C_0578;
   private final BooleanSetting Module_CC6D98;
   private final BooleanSetting ơ;
   private final ColorSetting Ʒ;
   private final ColorSetting Module_F69270;
   private final BooleanSetting Module_03F45A;
   private final BooleanSetting Module_BFD738;
   private final ColorSetting Û;
   private final BooleanSetting Ҭ;
   private static final long a = 14437627512366L;
   private static final Map e = new HashMap(13);

   @Override
   public String getMetadata() {
      return EnumSetting.getDisplayValue();
   }

   public Module_A27211() {
      super(ItemUtils.$("0Y\u0000R\u0017D\u0001"), InputBuilder.$("gA[^G\tWAAG_\tUGP\tFLS@[G\u0014K[[PLFZ"), ModuleCategory.RENDER);
      String var10025 = ItemUtils.$("1^\u0007X\u0019");
      String var10026 = InputBuilder.$("w\\F[QG@\tWAAG_\tVFFMQ[");
      int var10029 = 4 ^ 5;
      this.ԙ = new BooleanSetting(var10025, var10026, true ^ true);
      String var10024 = ItemUtils.$("1Y\u001eY\u0000");
      var10025 = InputBuilder.$("j[E[[\u0014FR\t@AQ\tVFFMQ[");
      boolean var106 = true;
      int var7 = 64;
      this.C_0578 = new ColorSetting(var10024, var10025, ColorUtils.transparency(Color.RED, var7));
      String var10023 = ItemUtils.$("p\u001bZ\u001e");
      var10024 = InputBuilder.$("o]EX\t@AQ\tVFFMQ[");
      int var102 = 2 & 5;
      boolean var10027 = true;
      this.ơ = new BooleanSetting(var10023, var10024, Boolean.valueOf((var102 != 0)));
      String var10022 = ItemUtils.$("=C\u0006Z\u001bX\u0017");
      var10023 = InputBuilder.$("{\\@E]GQ\t@AQ\tVFFMQ[");
      int var105 = 2 ^ 3;
      this.C_02B3 = new BooleanSetting(var10022, var10023, true ^ true);
      String var10021 = ItemUtils.$("{\u0013F3D\u0006");
      var10022 = InputBuilder.$("w\\F[QG@\tYHD\tU[@\tVFFMQ[");
      int var103 = 4 ^ 5;
      this.C_04CC = new BooleanSetting(var10021, var10022, true ^ true);
      String var10020 = ItemUtils.$("1Y\u001eY\u0000");
      var10021 = InputBuilder.$("j[E[[\u0014FR\t@AQ\tVFFMQ[");
      boolean var104 = true;
      int var8 = 64;
      this.Û = new ColorSetting(var10020, var10021, ColorUtils.transparency(Color.YELLOW, var8));
      String var10019 = ItemUtils.$("p\u001bZ\u001e");
      var10020 = InputBuilder.$("o]EX\t@AQ\tVFFMQ[");
      int var93 = 3 >> 2;
      boolean var99 = true;
      this.ƿ = new BooleanSetting(var10019, var10020, Boolean.valueOf((var93 != 0)));
      String var10018 = ItemUtils.$("=C\u0006Z\u001bX\u0017");
      var10019 = InputBuilder.$("{\\@E]GQ\t@AQ\tVFFMQ[");
      int var97 = 3 & 5;
      this.ʍ = new BooleanSetting(var10018, var10019, true & true);
      String var10017 = ItemUtils.$("d\u0017Q\u001bY\u001c");
      var10018 = InputBuilder.$("jA[FLZ]\u0014[QN]FZ\tVFFMQ[");
      int var94 = 4 ^ 5;
      this.Rusherhack$45 = new BooleanSetting(var10017, var10018, true ^ true);
      String var10016 = ItemUtils.$("1Y\u001eY\u0000");
      var10017 = InputBuilder.$("j[E[[\u0014FR\t@AQ\tVFFMQ[");
      boolean var95 = true;
      int var9 = 64;
      this.Module_F69270 = new ColorSetting(var10016, var10017, ColorUtils.transparency(Color.BLUE, var9));
      String var10015 = ItemUtils.$("p\u001bZ\u001e");
      var10016 = InputBuilder.$("o]EX\t@AQ\tVFFMQ[");
      int var85 = 3 >> 2;
      boolean var90 = true;
      this.Ρ = new BooleanSetting(var10015, var10016, Boolean.valueOf((var85 != 0)));
      String var10014 = ItemUtils.$("=C\u0006Z\u001bX\u0017");
      var10015 = InputBuilder.$("{\\@E]GQ\t@AQ\tVFFMQ[");
      int var88 = 4 ^ 5;
      this.Rusherhack$145 = new BooleanSetting(var10014, var10015, true ^ true);
      String var10013 = ItemUtils.$("w\n_\u0001");
      var10014 = InputBuilder.$("uQ]Z\u0014E]GQZ");
      int var86 = 3 & 5;
      this.C_0442 = new BooleanSetting(var10013, var10014, true & true);
      ColorSetting var10010 = new ColorSetting(ItemUtils.$("1Y\u001eY\u0000"), InputBuilder.$("j[E[[\u0014FR\t@AQ\tX@ZL"), Color.GREEN);
      int var10011 = 2 & 5;
      boolean var75 = true;
      var10010.Ʒ = ColorSetting.setAlphaAllowed((var10011 != 0));
      String var10012 = ItemUtils.$("t\u0017W\u0011Y\u001c");
      var10013 = InputBuilder.$("vLUJ[G\u0014LROQJ@\tVFFMQ[");
      int var82 = 3 & 5;
      this.Module_CC6D98 = new BooleanSetting(var10012, var10013, true & true);
      String var59 = ItemUtils.$("1Y\u001eY\u0000");
      var10012 = InputBuilder.$("j[E[[\u0014FR\t@AQ\tVFFMQ[");
      boolean var83 = true;
      int var10 = 64;
      this.ArgImpl9 = new ColorSetting(var59, var10012, ColorUtils.transparency(Color.ORANGE, var10));
      String var50 = ItemUtils.$("p\u001bZ\u001e");
      String var60 = InputBuilder.$("o]EX\t@AQ\tVFFMQ[");
      int var65 = 3 ^ 3;
      boolean var79 = true;
      this.Ҭ = new BooleanSetting(var50, var60, Boolean.valueOf((var65 != 0)));
      String var10009 = ItemUtils.$("=C\u0006Z\u001bX\u0017");
      String var51 = InputBuilder.$("{\\@E]GQ\t@AQ\tVFFMQ[");
      int var77 = 2 ^ 3;
      this.Module_BFD738 = new BooleanSetting(var10009, var51, true ^ true);
      String var10008 = ItemUtils.$("!F\u0013A\u001cS\u0000w\u0011B\u001b@\u0013B\u001bY\u001c");
      var10009 = InputBuilder.$("zDHCGQ[\u0014HW]]_U]]FZ\tVFFMQ[");
      int var66 = 3 & 5;
      this.Module_03F45A = new BooleanSetting(var10008, var10009, true & true);
      String var10007 = ItemUtils.$("1Y\u001eY\u0000");
      var10008 = InputBuilder.$("j[E[[\u0014FR\t@AQ\tVFFMQ[");
      boolean var67 = true;
      int var11 = 64;
      this.testCommand = new ColorSetting(var10007, var10008, ColorUtils.transparency(Color.PINK, var11));
      String var10006 = ItemUtils.$("p\u001bZ\u001e");
      var10007 = InputBuilder.$("o]EX\t@AQ\tVFFMQ[");
      int var36 = 5 >> 3;
      boolean var52 = true;
      this.Ƴ = new BooleanSetting(var10006, var10007, Boolean.valueOf((var36 != 0)));
      String var10005 = ItemUtils.$("=C\u0006Z\u001bX\u0017");
      var10006 = InputBuilder.$("{\\@E]GQ\t@AQ\tVFFMQ[");
      int var45 = 4 ^ 5;
      this.C_027A = new BooleanSetting(var10005, var10006, true ^ true);
      int var10004 = 1;
      Setting[] var10002 = new Setting[3];
      var10004 = true;
      var10004 = 3 >> 2;
      boolean var20 = true;
      var10002[var10004] = this.C_0578;
      int var21 = 4 ^ 5;
      var10002[4 ^ 5] = this.ơ;
      boolean var22 = true;
      var10002[2] = this.ʍ;
      Setting.addSubSettings(var10002);
      boolean var15 = true;
      Setting[] var10003 = new Setting[3];
      boolean var16 = true;
      int var17 = 2 & 5;
      boolean var28 = true;
      var10003[var17] = this.Û;
      int var29 = 3 >> 1;
      var10003[3 >> 1] = this.ƿ;
      boolean var30 = true;
      var10003[2] = this.C_02B3;
      Setting.addSubSettings(var10003);
      boolean var23 = true;
      Setting[] var14 = new Setting[3];
      boolean var24 = true;
      int var25 = 2 & 5;
      boolean var37 = true;
      var14[var25] = this.Module_F69270;
      int var38 = 2 ^ 3;
      var14[2 ^ 3] = this.Ρ;
      boolean var39 = true;
      var14[2] = this.Rusherhack$145;
      Setting.addSubSettings(var14);
      int var31 = 4 ^ 5;
      Setting[] var18 = new Setting[4 ^ 5];
      boolean var32 = true;
      int var33 = 5 >> 3;
      boolean var46 = true;
      var18[var33] = this.Ʒ;
      Setting.addSubSettings(var18);
      boolean var40 = true;
      Setting[] var26 = new Setting[3];
      boolean var41 = true;
      int var42 = 3 ^ 3;
      boolean var53 = true;
      var26[var42] = this.ArgImpl9;
      int var54 = 3 >> 1;
      var26[3 >> 1] = this.Ҭ;
      boolean var55 = true;
      var26[2] = this.Module_BFD738;
      Setting.addSubSettings(var26);
      boolean var47 = true;
      Setting[] var34 = new Setting[3];
      boolean var48 = true;
      int var49 = 5 >> 3;
      int var61 = 1;
      var34[var49] = this.testCommand;
      var61 = 5 >> 2;
      var34[5 >> 2] = this.Ƴ;
      boolean var63 = true;
      var34[2] = this.C_027A;
      Setting.addSubSettings(var34);
      boolean var56 = true;
      Setting[] var43 = new Setting[7];
      boolean var57 = true;
      int var58 = 5 >> 3;
      boolean var68 = true;
      var43[var58] = this.Rusherhack$42;
      int var69 = 3 & 5;
      var43[3 & 5] = this.ԙ;
      boolean var70 = true;
      var43[2] = this.C_04CC;
      boolean var71 = true;
      var43[3] = this.Rusherhack$45;
      boolean var72 = true;
      var43[4] = this.C_0442;
      boolean var73 = true;
      var43[5] = this.Module_CC6D98;
      boolean var74 = true;
      var43[6] = this.Module_03F45A;
      Module.registerSettings(var43);
   }

   @Subscribe
   private void C_0109(EventRender3D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.modules.decompiler.exps.Exprent.getAllExprents()" because "exprent" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:255)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:256)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:147)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:440)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_A27211.a J
      // 003: ldc2_w 38933539478175
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: invokestatic org/rusherhack/client/impl/Ͱ.Շ ()Ljava/lang/String;
      // 00e: aload 1
      // 00f: invokestatic org/rusherhack/client/api/events/render/EventRender3D.getRenderer ()Lorg/rusherhack/client/api/render/IRenderer3D;
      // 012: astore 0
      // 013: astore 4
      // 015: aload 5
      // 017: fconst_2
      // 018: aload 0
      // 019: dup_x1
      // 01a: aload 1
      // 01b: invokestatic org/rusherhack/client/api/events/render/EventRender3D.getMatrixStack ()Lnet/minecraft/class_4587;
      // 01e: checkcast net/minecraft/class_4587
      // 021: invokestatic org/rusherhack/client/api/render/IRenderer3D.begin (Lnet/minecraft/class_4587;)V
      // 024: invokestatic org/rusherhack/client/api/render/IRenderer3D.setLineWidth (F)V
      // 027: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 02a: checkcast net/minecraft/class_310
      // 02d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 030: invokestatic net/minecraft/class_746.method_23317 ()D
      // 033: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 036: checkcast net/minecraft/class_310
      // 039: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 03c: checkcast net/minecraft/class_746
      // 03f: getfield net/minecraft/class_746.field_6038 D
      // 042: aload 1
      // 043: invokestatic org/rusherhack/client/api/events/render/EventRender.getPartialTicks ()F
      // 046: f2d
      // 047: invokestatic org/rusherhack/core/utils/MathUtils.interpolate (DDD)D
      // 04a: dstore 6
      // 04c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 04f: checkcast net/minecraft/class_310
      // 052: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 055: invokestatic net/minecraft/class_746.method_23318 ()D
      // 058: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 05b: checkcast net/minecraft/class_310
      // 05e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 061: checkcast net/minecraft/class_746
      // 064: getfield net/minecraft/class_746.field_5971 D
      // 067: aload 1
      // 068: invokestatic org/rusherhack/client/api/events/render/EventRender.getPartialTicks ()F
      // 06b: f2d
      // 06c: invokestatic org/rusherhack/core/utils/MathUtils.interpolate (DDD)D
      // 06f: dstore 8
      // 071: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 074: checkcast net/minecraft/class_310
      // 077: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 07a: invokestatic net/minecraft/class_746.method_23321 ()D
      // 07d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 080: checkcast net/minecraft/class_310
      // 083: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 086: checkcast net/minecraft/class_746
      // 089: getfield net/minecraft/class_746.field_5989 D
      // 08c: aload 1
      // 08d: invokestatic org/rusherhack/client/api/events/render/EventRender.getPartialTicks ()F
      // 090: f2d
      // 091: invokestatic org/rusherhack/core/utils/MathUtils.interpolate (DDD)D
      // 094: dstore 10
      // 096: checkcast org/rusherhack/client/impl/Module_A27211
      // 099: getfield org/rusherhack/client/impl/Module_A27211.Rusherhack$42 Lorg/rusherhack/core/setting/EnumSetting;
      // 09c: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 09f: checkcast org/rusherhack/client/impl/C_03DA
      // 0a2: invokestatic org/rusherhack/client/impl/C_03DA.ordinal ()I
      // 0a5: tableswitch 27 0 2 44 62 71
      // 0c0: new java/lang/MatchException
      // 0c3: dup
      // 0c4: aconst_null
      // 0c5: dup
      // 0c6: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 0c9: athrow
      // 0ca: checkcast java/lang/MatchException
      // 0cd: invokestatic org/rusherhack/client/impl/Module_A27211.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d0: athrow
      // 0d1: invokestatic org/rusherhack/client/api/utils/WorldUtils.getMinY ()I
      // 0d4: bipush 0
      // 0d5: ifne 0d4
      // 0d8: i2d
      // 0d9: goto 0ee
      // 0dc: checkcast java/lang/MatchException
      // 0df: invokestatic org/rusherhack/client/impl/Module_A27211.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0e2: athrow
      // 0e3: dload 8
      // 0e5: ldc2_w 20.0
      // 0e8: dadd
      // 0e9: goto 0ee
      // 0ec: dload 8
      // 0ee: dstore 12
      // 0f0: aload 5
      // 0f2: checkcast org/rusherhack/client/impl/Module_A27211
      // 0f5: getfield org/rusherhack/client/impl/Module_A27211.Rusherhack$45 Lorg/rusherhack/core/setting/BooleanSetting;
      // 0f8: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0fb: checkcast java/lang/Boolean
      // 0fe: invokestatic java/lang/Boolean.booleanValue ()Z
      // 101: aload 4
      // 103: ifnull 197
      // 106: ifeq 186
      // 109: goto 113
      // 10c: checkcast java/lang/MatchException
      // 10f: invokestatic org/rusherhack/client/impl/Module_A27211.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 112: athrow
      // 113: dload 6
      // 115: ldc2_w 512.0
      // 118: ddiv
      // 119: invokestatic net/minecraft/class_3532.method_15357 (D)I
      // 11c: sipush 512
      // 11f: bipush 1
      // 120: dup
      // 121: pop2
      // 122: imul
      // 123: i2d
      // 124: dstore 8
      // 126: dload 10
      // 128: ldc2_w 512.0
      // 12b: ddiv
      // 12c: invokestatic net/minecraft/class_3532.method_15357 (D)I
      // 12f: sipush 512
      // 132: bipush 1
      // 133: dup
      // 134: pop2
      // 135: imul
      // 136: i2d
      // 137: dstore 15
      // 139: aload 0
      // 13a: dload 8
      // 13c: dload 12
      // 13e: dload 15
      // 140: ldc2_w 512.0
      // 143: dup2
      // 144: getstatic net/minecraft/class_2350.field_11036 Lnet/minecraft/class_2350;
      // 147: aload 5
      // 149: checkcast org/rusherhack/client/impl/Module_A27211
      // 14c: getfield org/rusherhack/client/impl/Module_A27211.Ρ Lorg/rusherhack/core/setting/BooleanSetting;
      // 14f: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 152: checkcast java/lang/Boolean
      // 155: invokestatic java/lang/Boolean.booleanValue ()Z
      // 158: aload 5
      // 15a: checkcast org/rusherhack/client/impl/Module_A27211
      // 15d: getfield org/rusherhack/client/impl/Module_A27211.Rusherhack$145 Lorg/rusherhack/core/setting/BooleanSetting;
      // 160: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 163: checkcast java/lang/Boolean
      // 166: invokestatic java/lang/Boolean.booleanValue ()Z
      // 169: aload 5
      // 16b: checkcast org/rusherhack/client/impl/Module_A27211
      // 16e: getfield org/rusherhack/client/impl/Module_A27211.Module_F69270 Lorg/rusherhack/client/api/setting/ColorSetting;
      // 171: invokestatic org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 174: istore 25
      // 176: istore 26
      // 178: astore 27
      // 17a: checkcast net/minecraft/class_2350
      // 17d: aload 27
      // 17f: iload 26
      // 181: iload 25
      // 183: invokestatic org/rusherhack/client/api/render/IRenderer3D.drawPlane (DDDDDLnet/minecraft/class_2350;ZZI)V
      // 186: aload 5
      // 188: checkcast org/rusherhack/client/impl/Module_A27211
      // 18b: getfield org/rusherhack/client/impl/Module_A27211.C_04CC Lorg/rusherhack/core/setting/BooleanSetting;
      // 18e: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 191: checkcast java/lang/Boolean
      // 194: invokestatic java/lang/Boolean.booleanValue ()Z
      // 197: aload 4
      // 199: ifnull 241
      // 19c: ifeq 230
      // 19f: goto 1a9
      // 1a2: checkcast java/lang/MatchException
      // 1a5: invokestatic org/rusherhack/client/impl/Module_A27211.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1a8: athrow
      // 1a9: dload 6
      // 1ab: ldc2_w 64.0
      // 1ae: dadd
      // 1af: ldc2_w 128.0
      // 1b2: ddiv
      // 1b3: invokestatic net/minecraft/class_3532.method_15357 (D)I
      // 1b6: sipush 128
      // 1b9: bipush 1
      // 1ba: dup
      // 1bb: pop2
      // 1bc: imul
      // 1bd: bipush 64
      // 1bf: bipush 1
      // 1c0: dup
      // 1c1: pop2
      // 1c2: isub
      // 1c3: i2d
      // 1c4: dstore 8
      // 1c6: dload 10
      // 1c8: ldc2_w 64.0
      // 1cb: dadd
      // 1cc: ldc2_w 128.0
      // 1cf: ddiv
      // 1d0: invokestatic net/minecraft/class_3532.method_15357 (D)I
      // 1d3: sipush 128
      // 1d6: bipush 1
      // 1d7: dup
      // 1d8: pop2
      // 1d9: imul
      // 1da: bipush 64
      // 1dc: bipush 1
      // 1dd: dup
      // 1de: pop2
      // 1df: isub
      // 1e0: i2d
      // 1e1: dstore 15
      // 1e3: aload 0
      // 1e4: dload 8
      // 1e6: dload 12
      // 1e8: dload 15
      // 1ea: ldc2_w 128.0
      // 1ed: dup2
      // 1ee: getstatic net/minecraft/class_2350.field_11036 Lnet/minecraft/class_2350;
      // 1f1: aload 5
      // 1f3: checkcast org/rusherhack/client/impl/Module_A27211
      // 1f6: getfield org/rusherhack/client/impl/Module_A27211.ƿ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1f9: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1fc: checkcast java/lang/Boolean
      // 1ff: invokestatic java/lang/Boolean.booleanValue ()Z
      // 202: aload 5
      // 204: checkcast org/rusherhack/client/impl/Module_A27211
      // 207: getfield org/rusherhack/client/impl/Module_A27211.ʍ Lorg/rusherhack/core/setting/BooleanSetting;
      // 20a: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 20d: checkcast java/lang/Boolean
      // 210: invokestatic java/lang/Boolean.booleanValue ()Z
      // 213: aload 5
      // 215: checkcast org/rusherhack/client/impl/Module_A27211
      // 218: getfield org/rusherhack/client/impl/Module_A27211.Û Lorg/rusherhack/client/api/setting/ColorSetting;
      // 21b: invokestatic org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 21e: istore 28
      // 220: istore 29
      // 222: astore 30
      // 224: checkcast net/minecraft/class_2350
      // 227: aload 30
      // 229: iload 29
      // 22b: iload 28
      // 22d: invokestatic org/rusherhack/client/api/render/IRenderer3D.drawPlane (DDDDDLnet/minecraft/class_2350;ZZI)V
      // 230: aload 5
      // 232: checkcast org/rusherhack/client/impl/Module_A27211
      // 235: getfield org/rusherhack/client/impl/Module_A27211.ԙ Lorg/rusherhack/core/setting/BooleanSetting;
      // 238: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 23b: checkcast java/lang/Boolean
      // 23e: invokestatic java/lang/Boolean.booleanValue ()Z
      // 241: aload 4
      // 243: ifnull 2e7
      // 246: ifeq 2d6
      // 249: goto 253
      // 24c: checkcast java/lang/MatchException
      // 24f: invokestatic org/rusherhack/client/impl/Module_A27211.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 252: athrow
      // 253: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 256: checkcast net/minecraft/class_310
      // 259: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 25c: invokestatic net/minecraft/class_746.method_31476 ()Lnet/minecraft/class_1923;
      // 25f: checkcast net/minecraft/class_1923
      // 262: getfield net/minecraft/class_1923.field_9181 I
      // 265: bipush 16
      // 267: bipush 1
      // 268: dup
      // 269: pop2
      // 26a: imul
      // 26b: i2d
      // 26c: dstore 8
      // 26e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 271: checkcast net/minecraft/class_310
      // 274: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 277: invokestatic net/minecraft/class_746.method_31476 ()Lnet/minecraft/class_1923;
      // 27a: checkcast net/minecraft/class_1923
      // 27d: getfield net/minecraft/class_1923.field_9180 I
      // 280: bipush 16
      // 282: bipush 1
      // 283: dup
      // 284: pop2
      // 285: imul
      // 286: i2d
      // 287: dstore 15
      // 289: aload 0
      // 28a: dload 8
      // 28c: dload 12
      // 28e: dload 15
      // 290: ldc2_w 16.0
      // 293: dup2
      // 294: getstatic net/minecraft/class_2350.field_11036 Lnet/minecraft/class_2350;
      // 297: aload 5
      // 299: checkcast org/rusherhack/client/impl/Module_A27211
      // 29c: getfield org/rusherhack/client/impl/Module_A27211.ơ Lorg/rusherhack/core/setting/BooleanSetting;
      // 29f: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2a2: checkcast java/lang/Boolean
      // 2a5: invokestatic java/lang/Boolean.booleanValue ()Z
      // 2a8: aload 5
      // 2aa: checkcast org/rusherhack/client/impl/Module_A27211
      // 2ad: getfield org/rusherhack/client/impl/Module_A27211.C_02B3 Lorg/rusherhack/core/setting/BooleanSetting;
      // 2b0: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2b3: checkcast java/lang/Boolean
      // 2b6: invokestatic java/lang/Boolean.booleanValue ()Z
      // 2b9: aload 5
      // 2bb: checkcast org/rusherhack/client/impl/Module_A27211
      // 2be: getfield org/rusherhack/client/impl/Module_A27211.C_0578 Lorg/rusherhack/client/api/setting/ColorSetting;
      // 2c1: invokestatic org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 2c4: istore 31
      // 2c6: istore 32
      // 2c8: astore 33
      // 2ca: checkcast net/minecraft/class_2350
      // 2cd: aload 33
      // 2cf: iload 32
      // 2d1: iload 31
      // 2d3: invokestatic org/rusherhack/client/api/render/IRenderer3D.drawPlane (DDDDDLnet/minecraft/class_2350;ZZI)V
      // 2d6: aload 5
      // 2d8: checkcast org/rusherhack/client/impl/Module_A27211
      // 2db: getfield org/rusherhack/client/impl/Module_A27211.Module_CC6D98 Lorg/rusherhack/core/setting/BooleanSetting;
      // 2de: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2e1: checkcast java/lang/Boolean
      // 2e4: invokestatic java/lang/Boolean.booleanValue ()Z
      // 2e7: aload 4
      // 2e9: ifnull 334
      // 2ec: ifne 326
      // 2ef: goto 2f9
      // 2f2: checkcast java/lang/MatchException
      // 2f5: invokestatic org/rusherhack/client/impl/Module_A27211.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2f8: athrow
      // 2f9: aload 5
      // 2fb: checkcast org/rusherhack/client/impl/Module_A27211
      // 2fe: getfield org/rusherhack/client/impl/Module_A27211.Module_03F45A Lorg/rusherhack/core/setting/BooleanSetting;
      // 301: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 304: checkcast java/lang/Boolean
      // 307: invokestatic java/lang/Boolean.booleanValue ()Z
      // 30a: aload 4
      // 30c: ifnull 500
      // 30f: goto 319
      // 312: checkcast java/lang/MatchException
      // 315: invokestatic org/rusherhack/client/impl/Module_A27211.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 318: athrow
      // 319: ifeq 4eb
      // 31c: goto 326
      // 31f: checkcast java/lang/MatchException
      // 322: invokestatic org/rusherhack/client/impl/Module_A27211.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 325: athrow
      // 326: bipush 0
      // 327: bipush 1
      // 328: dup
      // 329: pop2
      // 32a: goto 334
      // 32d: checkcast java/lang/MatchException
      // 330: invokestatic org/rusherhack/client/impl/Module_A27211.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 333: athrow
      // 334: invokestatic org/rusherhack/client/api/utils/WorldUtils.getBlockEntities (Z)Ljava/util/List;
      // 337: invokestatic java/util/List.iterator ()Ljava/util/Iterator;
      // 33a: astore 8
      // 33c: aload 8
      // 33e: invokestatic java/util/Iterator.hasNext ()Z
      // 341: ifeq 4eb
      // 344: aload 8
      // 346: invokestatic java/util/Iterator.next ()Ljava/lang/Object;
      // 349: checkcast net/minecraft/class_2586
      // 34c: astore 14
      // 34e: aload 5
      // 350: checkcast org/rusherhack/client/impl/Module_A27211
      // 353: getfield org/rusherhack/client/impl/Module_A27211.Module_CC6D98 Lorg/rusherhack/core/setting/BooleanSetting;
      // 356: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 359: checkcast java/lang/Boolean
      // 35c: invokestatic java/lang/Boolean.booleanValue ()Z
      // 35f: aload 4
      // 361: ifnull 500
      // 364: aload 4
      // 366: ifnull 44b
      // 369: goto 373
      // 36c: checkcast java/lang/MatchException
      // 36f: invokestatic org/rusherhack/client/impl/Module_A27211.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 372: athrow
      // 373: ifeq 43a
      // 376: goto 380
      // 379: checkcast java/lang/MatchException
      // 37c: invokestatic org/rusherhack/client/impl/Module_A27211.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 37f: athrow
      // 380: aload 14
      // 382: instanceof net/minecraft/class_2580
      // 385: aload 4
      // 387: ifnull 44b
      // 38a: goto 394
      // 38d: checkcast java/lang/MatchException
      // 390: invokestatic org/rusherhack/client/impl/Module_A27211.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 393: athrow
      // 394: ifeq 43a
      // 397: goto 3a1
      // 39a: checkcast java/lang/MatchException
      // 39d: invokestatic org/rusherhack/client/impl/Module_A27211.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3a0: athrow
      // 3a1: aload 14
      // 3a3: checkcast net/minecraft/class_2580
      // 3a6: dup
      // 3a7: astore 15
      // 3a9: checkcast org/rusherhack/client/api/accessors/world/IMixinBeaconBlockEntity
      // 3ac: invokestatic org/rusherhack/client/api/accessors/world/IMixinBeaconBlockEntity.getLevels ()I
      // 3af: bipush 10
      // 3b1: bipush 1
      // 3b2: dup
      // 3b3: pop2
      // 3b4: imul
      // 3b5: bipush 10
      // 3b7: bipush 1
      // 3b8: dup
      // 3b9: pop2
      // 3ba: iadd
      // 3bb: i2d
      // 3bc: dstore 16
      // 3be: new net/minecraft/class_238
      // 3c1: dup
      // 3c2: aload 15
      // 3c4: invokestatic net/minecraft/class_2580.method_11016 ()Lnet/minecraft/class_2338;
      // 3c7: invokespecial net/minecraft/class_238.<init> (Lnet/minecraft/class_2338;)V
      // 3ca: dload 16
      // 3cc: invokestatic net/minecraft/class_238.method_1014 (D)Lnet/minecraft/class_238;
      // 3cf: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3d2: checkcast net/minecraft/class_310
      // 3d5: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 3d8: invokestatic net/minecraft/class_638.method_31605 ()I
      // 3db: i2d
      // 3dc: dconst_0
      // 3dd: dup2_x2
      // 3de: invokestatic net/minecraft/class_238.method_1012 (DDD)Lnet/minecraft/class_238;
      // 3e1: astore 18
      // 3e3: aload 0
      // 3e4: aload 18
      // 3e6: checkcast net/minecraft/class_238
      // 3e9: invokestatic net/minecraft/class_259.method_1078 (Lnet/minecraft/class_238;)Lnet/minecraft/class_265;
      // 3ec: dconst_0
      // 3ed: dup2
      // 3ee: dup2_x2
      // 3ef: aload 5
      // 3f1: checkcast org/rusherhack/client/impl/Module_A27211
      // 3f4: getfield org/rusherhack/client/impl/Module_A27211.Ҭ Lorg/rusherhack/core/setting/BooleanSetting;
      // 3f7: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3fa: checkcast java/lang/Boolean
      // 3fd: invokestatic java/lang/Boolean.booleanValue ()Z
      // 400: aload 5
      // 402: checkcast org/rusherhack/client/impl/Module_A27211
      // 405: getfield org/rusherhack/client/impl/Module_A27211.Module_BFD738 Lorg/rusherhack/core/setting/BooleanSetting;
      // 408: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 40b: checkcast java/lang/Boolean
      // 40e: invokestatic java/lang/Boolean.booleanValue ()Z
      // 411: aload 5
      // 413: checkcast org/rusherhack/client/impl/Module_A27211
      // 416: getfield org/rusherhack/client/impl/Module_A27211.ArgImpl9 Lorg/rusherhack/client/api/setting/ColorSetting;
      // 419: invokestatic org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 41c: istore 34
      // 41e: istore 35
      // 420: dstore 36
      // 422: dstore 38
      // 424: dstore 40
      // 426: astore 42
      // 428: checkcast net/minecraft/class_265
      // 42b: aload 42
      // 42d: dload 40
      // 42f: dload 38
      // 431: dload 36
      // 433: iload 35
      // 435: iload 34
      // 437: invokestatic org/rusherhack/client/api/render/IRenderer3D.drawShape (Lnet/minecraft/class_265;DDDZZI)V
      // 43a: aload 5
      // 43c: checkcast org/rusherhack/client/impl/Module_A27211
      // 43f: getfield org/rusherhack/client/impl/Module_A27211.Module_03F45A Lorg/rusherhack/core/setting/BooleanSetting;
      // 442: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 445: checkcast java/lang/Boolean
      // 448: invokestatic java/lang/Boolean.booleanValue ()Z
      // 44b: aload 4
      // 44d: ifnull 471
      // 450: ifeq 33c
      // 453: goto 45d
      // 456: checkcast java/lang/MatchException
      // 459: invokestatic org/rusherhack/client/impl/Module_A27211.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 45c: athrow
      // 45d: aload 14
      // 45f: aload 4
      // 461: ifnull 476
      // 464: instanceof net/minecraft/class_2636
      // 467: goto 471
      // 46a: checkcast java/lang/MatchException
      // 46d: invokestatic org/rusherhack/client/impl/Module_A27211.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 470: athrow
      // 471: ifeq 33c
      // 474: aload 14
      // 476: checkcast net/minecraft/class_2636
      // 479: astore 15
      // 47b: new net/minecraft/class_238
      // 47e: dup
      // 47f: aload 15
      // 481: invokestatic net/minecraft/class_2636.method_11016 ()Lnet/minecraft/class_2338;
      // 484: invokespecial net/minecraft/class_238.<init> (Lnet/minecraft/class_2338;)V
      // 487: ldc2_w 16.0
      // 48a: invokestatic net/minecraft/class_238.method_1014 (D)Lnet/minecraft/class_238;
      // 48d: astore 16
      // 48f: aload 0
      // 490: aload 16
      // 492: checkcast net/minecraft/class_238
      // 495: invokestatic net/minecraft/class_259.method_1078 (Lnet/minecraft/class_238;)Lnet/minecraft/class_265;
      // 498: dconst_0
      // 499: dup2
      // 49a: dup2_x2
      // 49b: aload 5
      // 49d: checkcast org/rusherhack/client/impl/Module_A27211
      // 4a0: getfield org/rusherhack/client/impl/Module_A27211.Ƴ Lorg/rusherhack/core/setting/BooleanSetting;
      // 4a3: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4a6: checkcast java/lang/Boolean
      // 4a9: invokestatic java/lang/Boolean.booleanValue ()Z
      // 4ac: aload 5
      // 4ae: checkcast org/rusherhack/client/impl/Module_A27211
      // 4b1: getfield org/rusherhack/client/impl/Module_A27211.C_027A Lorg/rusherhack/core/setting/BooleanSetting;
      // 4b4: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4b7: checkcast java/lang/Boolean
      // 4ba: invokestatic java/lang/Boolean.booleanValue ()Z
      // 4bd: aload 5
      // 4bf: checkcast org/rusherhack/client/impl/Module_A27211
      // 4c2: getfield org/rusherhack/client/impl/Module_A27211.testCommand Lorg/rusherhack/client/api/setting/ColorSetting;
      // 4c5: invokestatic org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 4c8: istore 43
      // 4ca: istore 44
      // 4cc: dstore 45
      // 4ce: dstore 47
      // 4d0: dstore 49
      // 4d2: astore 51
      // 4d4: checkcast net/minecraft/class_265
      // 4d7: aload 51
      // 4d9: dload 49
      // 4db: dload 47
      // 4dd: dload 45
      // 4df: iload 44
      // 4e1: iload 43
      // 4e3: invokestatic org/rusherhack/client/api/render/IRenderer3D.drawShape (Lnet/minecraft/class_265;DDDZZI)V
      // 4e6: aload 4
      // 4e8: ifnonnull 33c
      // 4eb: aload 0
      // 4ec: invokestatic org/rusherhack/client/api/render/IRenderer3D.end ()V
      // 4ef: aload 5
      // 4f1: checkcast org/rusherhack/client/impl/Module_A27211
      // 4f4: getfield org/rusherhack/client/impl/Module_A27211.C_0442 Lorg/rusherhack/core/setting/BooleanSetting;
      // 4f7: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4fa: checkcast java/lang/Boolean
      // 4fd: invokestatic java/lang/Boolean.booleanValue ()Z
      // 500: ifeq 647
      // 503: aload 1
      // 504: invokestatic org/rusherhack/client/api/events/render/EventRender3D.getMatrixStack ()Lnet/minecraft/class_4587;
      // 507: astore 8
      // 509: sipush 10976
      // 50c: dload 6
      // 50e: ldc2_w 500.0
      // 511: dadd
      // 512: dstore 14
      // 514: ldc2_w 8736509028109878220
      // 517: lload 2
      // 518: lxor
      // 519: dload 6
      // 51b: ldc2_w 500.0
      // 51e: dsub
      // 51f: dstore 16
      // 521: dload 10
      // 523: ldc2_w 500.0
      // 526: dadd
      // 527: dstore 18
      // 529: dload 10
      // 52b: ldc2_w 500.0
      // 52e: dsub
      // 52f: dstore 6
      // 531: new net/minecraft/class_243
      // 534: dup
      // 535: dload 12
      // 537: dconst_0
      // 538: dup2_x2
      // 539: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 53c: astore 1
      // 53d: pop2
      // 53e: pop
      // 53f: bipush 8
      // 541: bipush 1
      // 542: dup
      // 543: pop2
      // 544: anewarray 450
      // 547: bipush 1
      // 548: dup
      // 549: pop2
      // 54a: dup
      // 54b: bipush 3
      // 54c: bipush 3
      // 54d: ixor
      // 54e: bipush 1
      // 54f: dup
      // 550: pop2
      // 551: new net/minecraft/class_243
      // 554: dup
      // 555: dload 14
      // 557: dload 12
      // 559: dconst_0
      // 55a: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 55d: aastore
      // 55e: dup
      // 55f: bipush 4
      // 560: bipush 5
      // 561: ixor
      // 562: dup
      // 563: dup
      // 564: pop2
      // 565: new net/minecraft/class_243
      // 568: dup
      // 569: dload 16
      // 56b: dload 12
      // 56d: dconst_0
      // 56e: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 571: aastore
      // 572: dup
      // 573: bipush 2
      // 574: bipush 1
      // 575: dup
      // 576: pop2
      // 577: new net/minecraft/class_243
      // 57a: dup
      // 57b: dconst_0
      // 57c: dload 12
      // 57e: dload 18
      // 580: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 583: aastore
      // 584: dup
      // 585: bipush 3
      // 586: bipush 1
      // 587: dup
      // 588: pop2
      // 589: new net/minecraft/class_243
      // 58c: dup
      // 58d: dconst_0
      // 58e: dload 12
      // 590: dload 6
      // 592: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 595: aastore
      // 596: dup
      // 597: bipush 4
      // 598: bipush 1
      // 599: dup
      // 59a: pop2
      // 59b: new net/minecraft/class_243
      // 59e: dup
      // 59f: dload 14
      // 5a1: dload 12
      // 5a3: dload 18
      // 5a5: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 5a8: aastore
      // 5a9: dup
      // 5aa: bipush 5
      // 5ab: bipush 1
      // 5ac: dup
      // 5ad: pop2
      // 5ae: new net/minecraft/class_243
      // 5b1: dup
      // 5b2: dload 16
      // 5b4: dload 12
      // 5b6: dload 6
      // 5b8: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 5bb: aastore
      // 5bc: dup
      // 5bd: bipush 6
      // 5bf: bipush 1
      // 5c0: dup
      // 5c1: pop2
      // 5c2: new net/minecraft/class_243
      // 5c5: dup
      // 5c6: dload 14
      // 5c8: dload 12
      // 5ca: dload 6
      // 5cc: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 5cf: aastore
      // 5d0: dup
      // 5d1: bipush 7
      // 5d3: bipush 1
      // 5d4: dup
      // 5d5: pop2
      // 5d6: new net/minecraft/class_243
      // 5d9: dup
      // 5da: dload 16
      // 5dc: dload 12
      // 5de: dload 18
      // 5e0: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 5e3: aastore
      // 5e4: aload 0
      // 5e5: aload 8
      // 5e7: checkcast net/minecraft/class_4587
      // 5ea: invokestatic org/rusherhack/client/api/render/IRenderer3D.begin (Lnet/minecraft/class_4587;)V
      // 5ed: dup
      // 5ee: astore 20
      // 5f0: arraylength
      // 5f1: istore 6
      // 5f3: bipush 5
      // 5f4: bipush 3
      // 5f5: ishr
      // 5f6: bipush 1
      // 5f7: dup
      // 5f8: pop2
      // 5f9: dup
      // 5fa: istore 7
      // 5fc: iload 6
      // 5fe: if_icmpge 643
      // 601: aload 20
      // 603: iload 7
      // 605: aaload
      // 606: astore 8
      // 608: aload 0
      // 609: aload 1
      // 60a: aload 8
      // 60c: ldc_w 4.0
      // 60f: aload 5
      // 611: iinc 7 1
      // 614: checkcast org/rusherhack/client/impl/Module_A27211
      // 617: getfield org/rusherhack/client/impl/Module_A27211.Ʒ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 61a: invokestatic org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 61d: fstore 52
      // 61f: astore 53
      // 621: astore 54
      // 623: checkcast net/minecraft/class_243
      // 626: aload 54
      // 628: checkcast net/minecraft/class_243
      // 62b: aload 53
      // 62d: fload 52
      // 62f: invokestatic org/rusherhack/client/api/render/IRenderer3D.drawLine (Lnet/minecraft/class_243;Lnet/minecraft/class_243;FI)V
      // 632: aload 4
      // 634: ifnull 647
      // 637: iload 7
      // 639: goto 5fc
      // 63c: checkcast java/lang/MatchException
      // 63f: invokestatic org/rusherhack/client/impl/Module_A27211.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 642: athrow
      // 643: aload 0
      // 644: invokestatic org/rusherhack/client/api/render/IRenderer3D.end ()V
      // 647: return
   }

   private static MatchException a(MatchException var0) {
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
