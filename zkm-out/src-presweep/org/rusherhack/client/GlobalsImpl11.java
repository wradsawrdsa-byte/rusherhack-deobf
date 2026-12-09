package org.rusherhack.client;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraft.class_1297;
import net.minecraft.class_1922;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3532;
import net.minecraft.class_3610;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.entity.IMixinEntity;
import org.rusherhack.client.api.accessors.world.IMixinClipContext;
import org.rusherhack.client.api.utils.RotationUtils;

public final class GlobalsImpl11 implements Globals {
   private static final Int2ObjectMap<class_243[]> Module_E56D34 = new Int2ObjectOpenHashMap();
   private static int Ϧ;
   private static final Map d = new HashMap(13);

   public static class_243 Module_0FEF57(class_1297 param0, boolean param1) {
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
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:327)
      //
      // Bytecode:
      // 000: aload 0
      // 001: astore 5
      // 003: aload 5
      // 005: invokestatic net/minecraft/class_1297.method_5829 ()Lnet/minecraft/class_238;
      // 008: dup
      // 009: astore 14
      // 00b: invokestatic net/minecraft/class_238.method_1005 ()Lnet/minecraft/class_243;
      // 00e: astore 11
      // 010: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 013: checkcast net/minecraft/class_310
      // 016: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 019: invokestatic net/minecraft/class_746.method_33571 ()Lnet/minecraft/class_243;
      // 01c: aload 14
      // 01e: dup_x1
      // 01f: astore 19
      // 021: checkcast net/minecraft/class_243
      // 024: aload 19
      // 026: checkcast net/minecraft/class_238
      // 029: invokestatic org/rusherhack/client/GlobalsImpl11.Ğ (Lnet/minecraft/class_243;Lnet/minecraft/class_238;)Lnet/minecraft/class_243;
      // 02c: astore 7
      // 02e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 031: checkcast net/minecraft/class_310
      // 034: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 037: invokestatic net/minecraft/class_746.method_33571 ()Lnet/minecraft/class_243;
      // 03a: astore 8
      // 03c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 03f: checkcast net/minecraft/class_310
      // 042: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 045: checkcast net/minecraft/class_1297
      // 048: invokestatic net/minecraft/class_3726.method_16195 (Lnet/minecraft/class_1297;)Lnet/minecraft/class_3726;
      // 04b: astore 9
      // 04d: ldc2_w 2.0
      // 050: dstore 20
      // 052: checkcast net/minecraft/class_238
      // 055: dload 20
      // 057: invokestatic org/rusherhack/client/GlobalsImpl11.ƿ (Lnet/minecraft/class_238;D)[Lnet/minecraft/class_243;
      // 05a: astore 10
      // 05c: invokestatic org/rusherhack/client/GlobalsImpl11.Ĳ ()I
      // 05f: aload 11
      // 061: astore 6
      // 063: istore 4
      // 065: aload 10
      // 067: arraylength
      // 068: iload 4
      // 06a: ifeq 09f
      // 06d: ifne 084
      // 070: goto 07a
      // 073: checkcast java/lang/MatchException
      // 076: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 079: athrow
      // 07a: aload 6
      // 07c: areturn
      // 07d: checkcast java/lang/MatchException
      // 080: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 083: athrow
      // 084: aload 10
      // 086: dup
      // 087: bipush 3
      // 088: bipush 4
      // 089: iand
      // 08a: bipush 1
      // 08b: dup
      // 08c: pop2
      // 08d: aload 7
      // 08f: aload 14
      // 091: invokestatic net/minecraft/class_238.method_61125 ()Lnet/minecraft/class_243;
      // 094: checkcast net/minecraft/class_243
      // 097: invokestatic net/minecraft/class_243.method_1020 (Lnet/minecraft/class_243;)Lnet/minecraft/class_243;
      // 09a: aastore
      // 09b: dup
      // 09c: astore 10
      // 09e: arraylength
      // 09f: istore 12
      // 0a1: bipush 5
      // 0a2: bipush 3
      // 0a3: ishr
      // 0a4: bipush 1
      // 0a5: dup
      // 0a6: pop2
      // 0a7: dup
      // 0a8: istore 13
      // 0aa: iload 12
      // 0ac: if_icmpge 1da
      // 0af: aload 10
      // 0b1: iload 13
      // 0b3: aaload
      // 0b4: dup
      // 0b5: astore 0
      // 0b6: aload 14
      // 0b8: invokestatic net/minecraft/class_238.method_61125 ()Lnet/minecraft/class_243;
      // 0bb: checkcast net/minecraft/class_243
      // 0be: invokestatic net/minecraft/class_243.method_1019 (Lnet/minecraft/class_243;)Lnet/minecraft/class_243;
      // 0c1: astore 0
      // 0c2: aload 8
      // 0c4: iload 4
      // 0c6: ifeq 1dc
      // 0c9: aload 0
      // 0ca: checkcast net/minecraft/class_243
      // 0cd: invokestatic net/minecraft/class_243.method_1025 (Lnet/minecraft/class_243;)D
      // 0d0: aload 8
      // 0d2: aload 6
      // 0d4: checkcast net/minecraft/class_243
      // 0d7: invokestatic net/minecraft/class_243.method_1025 (Lnet/minecraft/class_243;)D
      // 0da: dcmpl
      // 0db: iload 4
      // 0dd: ifeq 111
      // 0e0: goto 0ea
      // 0e3: checkcast java/lang/MatchException
      // 0e6: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0e9: athrow
      // 0ea: ifle 106
      // 0ed: goto 0f7
      // 0f0: checkcast java/lang/MatchException
      // 0f3: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0f6: athrow
      // 0f7: iload 4
      // 0f9: ifne 1d2
      // 0fc: goto 106
      // 0ff: checkcast java/lang/MatchException
      // 102: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 105: athrow
      // 106: iload 1
      // 107: goto 111
      // 10a: checkcast java/lang/MatchException
      // 10d: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 110: athrow
      // 111: iload 4
      // 113: ifeq 1c3
      // 116: ifeq 1a4
      // 119: goto 123
      // 11c: checkcast java/lang/MatchException
      // 11f: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 122: athrow
      // 123: aload 6
      // 125: aload 11
      // 127: invokestatic net/minecraft/class_243.equals (Ljava/lang/Object;)Z
      // 12a: iload 4
      // 12c: ifeq 1c3
      // 12f: goto 139
      // 132: checkcast java/lang/MatchException
      // 135: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 138: athrow
      // 139: ifne 1a4
      // 13c: goto 146
      // 13f: checkcast java/lang/MatchException
      // 142: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 145: athrow
      // 146: aload 8
      // 148: aload 0
      // 149: iload 4
      // 14b: ifeq 1c0
      // 14e: goto 158
      // 151: checkcast java/lang/MatchException
      // 154: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 157: athrow
      // 158: getstatic net/minecraft/class_3959$class_3960.field_17559 Lnet/minecraft/class_3959$class_3960;
      // 15b: getstatic net/minecraft/class_3959$class_242.field_1348 Lnet/minecraft/class_3959$class_242;
      // 15e: aload 9
      // 160: astore 22
      // 162: astore 23
      // 164: astore 24
      // 166: astore 25
      // 168: checkcast net/minecraft/class_243
      // 16b: aload 25
      // 16d: checkcast net/minecraft/class_243
      // 170: aload 24
      // 172: checkcast net/minecraft/class_3959$class_3960
      // 175: aload 23
      // 177: checkcast net/minecraft/class_3959$class_242
      // 17a: aload 22
      // 17c: checkcast net/minecraft/class_3726
      // 17f: invokestatic org/rusherhack/client/GlobalsImpl11.Rusherhack$53 (Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_3959$class_3960;Lnet/minecraft/class_3959$class_242;Lnet/minecraft/class_3726;)Lnet/minecraft/class_3965;
      // 182: invokestatic net/minecraft/class_3965.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 185: getstatic net/minecraft/class_239$class_240.field_1332 Lnet/minecraft/class_239$class_240;
      // 188: if_acmpne 1a4
      // 18b: goto 195
      // 18e: checkcast java/lang/MatchException
      // 191: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 194: athrow
      // 195: iload 4
      // 197: ifne 1d2
      // 19a: goto 1a4
      // 19d: checkcast java/lang/MatchException
      // 1a0: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1a3: athrow
      // 1a4: aload 0
      // 1a5: iload 4
      // 1a7: ifeq 1d0
      // 1aa: goto 1b4
      // 1ad: checkcast java/lang/MatchException
      // 1b0: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1b3: athrow
      // 1b4: aload 7
      // 1b6: goto 1c0
      // 1b9: checkcast java/lang/MatchException
      // 1bc: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1bf: athrow
      // 1c0: invokestatic net/minecraft/class_243.equals (Ljava/lang/Object;)Z
      // 1c3: ifeq 1cf
      // 1c6: aload 0
      // 1c7: areturn
      // 1c8: checkcast java/lang/MatchException
      // 1cb: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1ce: athrow
      // 1cf: aload 0
      // 1d0: astore 6
      // 1d2: iinc 13 1
      // 1d5: iload 13
      // 1d7: goto 0aa
      // 1da: aload 6
      // 1dc: areturn
   }

   public static class_3965 C_03B6(class_3959 var0) {
      class_3959 var3 = var0;
      IMixinClipContext var12 = (IMixinClipContext)var3;
      class_3959.method_17750();
      class_3959.method_17747();
      class_3960 var10005 = IMixinClipContext.getBlock();
      class_242 var10007 = IMixinClipContext.getFluid();
      class_3726 var8 = IMixinClipContext.getCollisionContext();
      IMixinClipContext var9 = var12;
      class_242 var10 = var10007;
      IMixinClipContext var11 = var12;
      return Rusherhack$53((class_243)var10005, (class_243)var11, (class_3960)var10, (class_242)var9, var8);
   }

   public static class_3965 Module_C30314(class_3959 var0, Predicate<class_2338> var1) {
      class_3959 var4 = var0;
      IMixinClipContext var16 = (IMixinClipContext)var4;
      class_3959.method_17750();
      class_243 var10003 = class_3959.method_17747();
      class_3959 var15;
      class_3959 var10004 = var15 = var4;
      IMixinClipContext var14 = var16;
      Predicate var13 = var1;
      BiFunction var10005 = (var3, var4x) -> lambda$raycast$0(var13, var14, var15, (class_3959)var3, (class_2338)var4x);
      Function var9 = var0x -> {
         class_3959.method_17750();
         class_243 var7 = class_3959.method_17747();
         return ŋ((class_243)var0x, var7);
      };
      BiFunction var10 = var10005;
      class_3959 var11 = var10004;
      class_243 var12 = var10003;
      return class_1922.method_17744((class_243)var4, var12, var11, var10, var9);
   }

   public static class_3965 ό(class_243 var0, class_243 var1, class_2338 var2, class_2680 var3, class_3960 var4, class_242 var5, class_3726 var6) {
      int var9 = Ĳ();
      class_3726 var32 = var6;
      class_243 var34 = var0;
      class_3726 var21 = var32;
      class_2338 var22 = var2;
      class_638 var23 = Globals.mc.field_1687;
      class_3960.get(var3, var23, var22, var21);
      class_2338 var24 = var2;
      class_243 var25 = var1;
      class_3965 var33;
      if ((var33 = class_265.method_1092(var34, var25, var24)) != null && var4 != class_3960.field_17558) {
         class_2338 var26 = var2;
         class_2680.method_26224(Globals.mc.field_1687, var26);
         class_2338 var27 = var2;
         class_243 var28 = var1;
         class_3965 var10;
         if (var9 == 0 || (var10 = class_265.method_1092(var34, var28, var27)) != null) {
            double var11 = class_243.method_1025(class_3965.method_17784());
            if (class_243.method_1025(class_3965.method_17784()) < var11) {
               var33 = class_3965.method_17779(class_3965.method_17780());
            }
         }
      }

      if (var5 == class_242.field_1348) {
         return var33;
      }

      class_3610 var35 = class_2680.method_26227();
      if (!class_242.method_17751(var35)) {
         return var33;
      }

      class_2338 var29 = var2;
      class_265 var36;
      if (var9 != 0 && (var36 = class_3610.method_17776(Globals.mc.field_1687, var29)) == class_259.method_1073()) {
         return var33;
      }

      class_2338 var30 = var2;
      class_243 var31 = var1;
      class_3965 var12 = class_265.method_1092(var34, var31, var30);
      class_243 var10006;
      if (var33 == null) {
         var10006 = Double.MAX_VALUE;
      } else {
         var10006 = var34;
         class_243.method_1025(class_3965.method_17784());
      }

      class_243 var13 = var10006;
      if (var12 == null) {
         var10006 = Double.MAX_VALUE;
      } else {
         var10006 = var34;
         class_243.method_1025(class_3965.method_17784());
      }

      class_243 var15 = var10006;
      return var13 <= var15 ? var33 : var12;
   }

   public static boolean disconnectCommand(class_2338 param0, class_2350 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(1)], [const(2)], [const(3)], [const(4)], [const(5)], [const(6)], [null]] for selector of type [I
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
      // 000: invokestatic org/rusherhack/client/GlobalsImpl11.Վ ()I
      // 003: istore 4
      // 005: aload 0
      // 006: astore 5
      // 008: aload 5
      // 00a: checkcast net/minecraft/class_2338
      // 00d: invokestatic org/rusherhack/client/GlobalsImpl3.Ɛ (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 010: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 013: checkcast net/minecraft/class_310
      // 016: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 019: aload 5
      // 01b: astore 11
      // 01d: checkcast net/minecraft/class_1922
      // 020: aload 11
      // 022: checkcast net/minecraft/class_2338
      // 025: invokestatic net/minecraft/class_2680.method_26218 (Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;)Lnet/minecraft/class_265;
      // 028: dup
      // 029: astore 0
      // 02a: iload 4
      // 02c: ifne 068
      // 02f: invokestatic net/minecraft/class_265.method_1110 ()Z
      // 032: ifeq 052
      // 035: goto 03f
      // 038: checkcast java/lang/MatchException
      // 03b: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 03e: athrow
      // 03f: new net/minecraft/class_238
      // 042: dup
      // 043: aload 5
      // 045: invokespecial net/minecraft/class_238.<init> (Lnet/minecraft/class_2338;)V
      // 048: goto 06b
      // 04b: checkcast java/lang/MatchException
      // 04e: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 051: athrow
      // 052: aload 0
      // 053: aload 5
      // 055: invokestatic net/minecraft/class_2338.method_10263 ()I
      // 058: i2d
      // 059: aload 5
      // 05b: invokestatic net/minecraft/class_2338.method_10264 ()I
      // 05e: i2d
      // 05f: aload 5
      // 061: invokestatic net/minecraft/class_2338.method_10260 ()I
      // 064: i2d
      // 065: invokestatic net/minecraft/class_265.method_1096 (DDD)Lnet/minecraft/class_265;
      // 068: invokestatic net/minecraft/class_265.method_1107 ()Lnet/minecraft/class_238;
      // 06b: astore 6
      // 06d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 070: checkcast net/minecraft/class_310
      // 073: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 076: invokestatic net/minecraft/class_746.method_73189 ()Lnet/minecraft/class_243;
      // 079: astore 0
      // 07a: new net/minecraft/class_238
      // 07d: dup
      // 07e: aload 0
      // 07f: checkcast net/minecraft/class_243
      // 082: getfield net/minecraft/class_243.field_1352 D
      // 085: aload 0
      // 086: checkcast net/minecraft/class_243
      // 089: getfield net/minecraft/class_243.field_1351 D
      // 08c: ldc2_w 0.4
      // 08f: dadd
      // 090: aload 0
      // 091: checkcast net/minecraft/class_243
      // 094: getfield net/minecraft/class_243.field_1350 D
      // 097: aload 0
      // 098: checkcast net/minecraft/class_243
      // 09b: getfield net/minecraft/class_243.field_1352 D
      // 09e: aload 0
      // 09f: checkcast net/minecraft/class_243
      // 0a2: getfield net/minecraft/class_243.field_1351 D
      // 0a5: ldc2_w 1.62
      // 0a8: dadd
      // 0a9: aload 0
      // 0aa: checkcast net/minecraft/class_243
      // 0ad: getfield net/minecraft/class_243.field_1350 D
      // 0b0: invokespecial net/minecraft/class_238.<init> (DDDDDD)V
      // 0b3: dup
      // 0b4: astore 0
      // 0b5: aload 6
      // 0b7: checkcast net/minecraft/class_238
      // 0ba: invokestatic net/minecraft/class_238.method_994 (Lnet/minecraft/class_238;)Z
      // 0bd: iload 4
      // 0bf: ifne 0e5
      // 0c2: ifeq 0dd
      // 0c5: goto 0cf
      // 0c8: checkcast java/lang/MatchException
      // 0cb: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ce: athrow
      // 0cf: bipush 3
      // 0d0: bipush 1
      // 0d1: ishr
      // 0d2: dup
      // 0d3: dup
      // 0d4: pop2
      // 0d5: ireturn
      // 0d6: checkcast java/lang/MatchException
      // 0d9: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0dc: athrow
      // 0dd: getstatic org/rusherhack/client/Rusherhack$122.C_0296 [I
      // 0e0: aload 1
      // 0e1: invokestatic net/minecraft/class_2350.ordinal ()I
      // 0e4: iaload
      // 0e5: iload 4
      // 0e7: ifne 202
      // 0ea: tableswitch 45 1 6 62 113 150 187 224 264
      // 110: checkcast java/lang/MatchException
      // 113: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 116: athrow
      // 117: new java/lang/MatchException
      // 11a: dup
      // 11b: aconst_null
      // 11c: dup
      // 11d: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 120: athrow
      // 121: checkcast java/lang/MatchException
      // 124: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 127: athrow
      // 128: aload 0
      // 129: bipush 0
      // 12a: ifne 1ef
      // 12d: checkcast net/minecraft/class_238
      // 130: getfield net/minecraft/class_238.field_1322 D
      // 133: aload 6
      // 135: checkcast net/minecraft/class_238
      // 138: getfield net/minecraft/class_238.field_1322 D
      // 13b: dcmpl
      // 13c: iload 4
      // 13e: ifne 21b
      // 141: goto 14b
      // 144: checkcast java/lang/MatchException
      // 147: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 14a: athrow
      // 14b: ifle 217
      // 14e: goto 158
      // 151: checkcast java/lang/MatchException
      // 154: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 157: athrow
      // 158: goto 21c
      // 15b: aload 0
      // 15c: checkcast net/minecraft/class_238
      // 15f: getfield net/minecraft/class_238.field_1325 D
      // 162: aload 6
      // 164: checkcast net/minecraft/class_238
      // 167: getfield net/minecraft/class_238.field_1325 D
      // 16a: dcmpg
      // 16b: iload 4
      // 16d: ifne 21b
      // 170: ifge 217
      // 173: goto 17d
      // 176: checkcast java/lang/MatchException
      // 179: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 17c: athrow
      // 17d: goto 21c
      // 180: aload 0
      // 181: checkcast net/minecraft/class_238
      // 184: getfield net/minecraft/class_238.field_1321 D
      // 187: aload 6
      // 189: checkcast net/minecraft/class_238
      // 18c: getfield net/minecraft/class_238.field_1321 D
      // 18f: dcmpl
      // 190: iload 4
      // 192: ifne 21b
      // 195: ifle 217
      // 198: goto 1a2
      // 19b: checkcast java/lang/MatchException
      // 19e: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1a1: athrow
      // 1a2: goto 21c
      // 1a5: aload 0
      // 1a6: checkcast net/minecraft/class_238
      // 1a9: getfield net/minecraft/class_238.field_1324 D
      // 1ac: aload 6
      // 1ae: checkcast net/minecraft/class_238
      // 1b1: getfield net/minecraft/class_238.field_1324 D
      // 1b4: dcmpg
      // 1b5: iload 4
      // 1b7: ifne 21b
      // 1ba: ifge 217
      // 1bd: goto 1c7
      // 1c0: checkcast java/lang/MatchException
      // 1c3: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1c6: athrow
      // 1c7: goto 21c
      // 1ca: aload 0
      // 1cb: checkcast net/minecraft/class_238
      // 1ce: getfield net/minecraft/class_238.field_1323 D
      // 1d1: aload 6
      // 1d3: checkcast net/minecraft/class_238
      // 1d6: getfield net/minecraft/class_238.field_1323 D
      // 1d9: dcmpl
      // 1da: iload 4
      // 1dc: ifne 21b
      // 1df: ifle 217
      // 1e2: goto 1ec
      // 1e5: checkcast java/lang/MatchException
      // 1e8: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1eb: athrow
      // 1ec: goto 21c
      // 1ef: goto 129
      // 1f2: aload 0
      // 1f3: checkcast net/minecraft/class_238
      // 1f6: getfield net/minecraft/class_238.field_1320 D
      // 1f9: aload 6
      // 1fb: checkcast net/minecraft/class_238
      // 1fe: getfield net/minecraft/class_238.field_1320 D
      // 201: dcmpg
      // 202: iload 4
      // 204: ifne 21b
      // 207: ifge 217
      // 20a: goto 214
      // 20d: checkcast java/lang/MatchException
      // 210: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 213: athrow
      // 214: goto 21c
      // 217: bipush 1
      // 218: dup
      // 219: dup
      // 21a: pop2
      // 21b: ireturn
      // 21c: bipush 0
      // 21d: bipush 1
      // 21e: dup
      // 21f: pop2
      // 220: ireturn
   }

   private static class_243 Ğ(class_243 var0, class_238 var1) {
      class_238 var6 = var1;
      class_243 var8 = var0;
      float var4 = class_3532.method_15363((float)var8.field_1352, (float)var6.field_1323, (float)var6.field_1320);
      float var5 = class_3532.method_15363((float)var8.field_1351, (float)var6.field_1322, (float)var6.field_1325);
      float var7 = class_3532.method_15363((float)var8.field_1350, (float)var6.field_1321, (float)var6.field_1324);
      return new class_243(var4, var5, var7);
   }

   public static float Μ(class_2338 var0) {
      int var3 = Վ();
      class_2338 var4 = var0;
      GlobalsImpl3.Ɛ(var4);
      class_2338 var9 = var4;
      class_265 var10 = class_2680.method_26218(Globals.mc.field_1687, var9);
      Object var10003;
      if (var3 == 0 && class_265.method_1110()) {
         class_259.method_1077();
         var10003 = class_265.method_1107();
      } else {
         class_265.method_1107();
         var10003 = var4;
      }

      return C_0578(class_238.method_996((class_2338)var10003));
   }

   private static boolean m(class_238 var0, float var1, float var2) {
      Վ();
      class_746 var10001 = Globals.mc.field_1724;
      class_243 var12 = class_746.method_33571();
      class_746 var5 = var10001;
      int var10002 = class_238.method_1006(var12);
      if (var5 == false) {
         if (var10002 == 0) {
            class_243.method_1030(var2, var1);
            class_243 var13 = class_243.method_1019(class_243.method_1021(class_243.method_1022(class_238.method_1005())));
            class_243 var11 = var13;
            class_238.method_992(var12, var11);
            return Optional.isPresent();
         }

         var10002 = 4 ^ 5;
         int var10004 = 4 ^ 5;
      }

      return (var10002 != 0);
   }

   public static class_243 Rusherhack$17(class_2338 param0, @Nullable class_2350 param1, boolean param2) {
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
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:327)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/GlobalsImpl11.Վ ()I
      // 003: istore 5
      // 005: aload 0
      // 006: astore 6
      // 008: aload 6
      // 00a: checkcast net/minecraft/class_2338
      // 00d: invokestatic org/rusherhack/client/GlobalsImpl3.Ɛ (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 010: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 013: checkcast net/minecraft/class_310
      // 016: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 019: aload 6
      // 01b: astore 22
      // 01d: checkcast net/minecraft/class_1922
      // 020: aload 22
      // 022: checkcast net/minecraft/class_2338
      // 025: invokestatic net/minecraft/class_2680.method_26218 (Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;)Lnet/minecraft/class_265;
      // 028: dup
      // 029: astore 9
      // 02b: iload 5
      // 02d: ifne 052
      // 030: invokestatic net/minecraft/class_265.method_1110 ()Z
      // 033: ifeq 050
      // 036: goto 040
      // 039: checkcast java/lang/MatchException
      // 03c: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 03f: athrow
      // 040: invokestatic net/minecraft/class_259.method_1077 ()Lnet/minecraft/class_265;
      // 043: invokestatic net/minecraft/class_265.method_1107 ()Lnet/minecraft/class_238;
      // 046: goto 055
      // 049: checkcast java/lang/MatchException
      // 04c: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 04f: athrow
      // 050: aload 9
      // 052: invokestatic net/minecraft/class_265.method_1107 ()Lnet/minecraft/class_238;
      // 055: astore 7
      // 057: aload 7
      // 059: aload 6
      // 05b: checkcast net/minecraft/class_2338
      // 05e: invokestatic net/minecraft/class_238.method_996 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_238;
      // 061: invokestatic net/minecraft/class_238.method_1005 ()Lnet/minecraft/class_243;
      // 064: astore 8
      // 066: aload 1
      // 067: iload 5
      // 069: ifne 084
      // 06c: ifnonnull 083
      // 06f: goto 079
      // 072: checkcast java/lang/MatchException
      // 075: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 078: athrow
      // 079: aload 8
      // 07b: areturn
      // 07c: checkcast java/lang/MatchException
      // 07f: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 082: athrow
      // 083: aload 1
      // 084: invokestatic net/minecraft/class_2350.method_62676 ()Lnet/minecraft/class_243;
      // 087: astore 0
      // 088: aload 8
      // 08a: aload 9
      // 08c: aload 1
      // 08d: invokestatic net/minecraft/class_2350.method_10166 ()Lnet/minecraft/class_2350$class_2351;
      // 090: checkcast net/minecraft/class_2350$class_2351
      // 093: invokestatic net/minecraft/class_265.method_1105 (Lnet/minecraft/class_2350$class_2351;)D
      // 096: ldc2_w 2.0
      // 099: ddiv
      // 09a: dstore 10
      // 09c: aload 0
      // 09d: checkcast net/minecraft/class_243
      // 0a0: getfield net/minecraft/class_243.field_1352 D
      // 0a3: dload 10
      // 0a5: dmul
      // 0a6: aload 0
      // 0a7: checkcast net/minecraft/class_243
      // 0aa: getfield net/minecraft/class_243.field_1351 D
      // 0ad: dload 10
      // 0af: dmul
      // 0b0: aload 0
      // 0b1: checkcast net/minecraft/class_243
      // 0b4: getfield net/minecraft/class_243.field_1350 D
      // 0b7: dload 10
      // 0b9: dmul
      // 0ba: invokestatic net/minecraft/class_243.method_1031 (DDD)Lnet/minecraft/class_243;
      // 0bd: astore 9
      // 0bf: iload 2
      // 0c0: ifne 0cd
      // 0c3: aload 9
      // 0c5: areturn
      // 0c6: checkcast java/lang/MatchException
      // 0c9: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0cc: athrow
      // 0cd: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0d0: checkcast net/minecraft/class_310
      // 0d3: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0d6: invokestatic net/minecraft/class_746.method_33571 ()Lnet/minecraft/class_243;
      // 0d9: astore 2
      // 0da: aload 9
      // 0dc: astore 8
      // 0de: aload 2
      // 0df: aload 8
      // 0e1: getstatic net/minecraft/class_3959$class_3960.field_17559 Lnet/minecraft/class_3959$class_3960;
      // 0e4: getstatic net/minecraft/class_3959$class_242.field_1348 Lnet/minecraft/class_3959$class_242;
      // 0e7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ea: checkcast net/minecraft/class_310
      // 0ed: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0f0: astore 23
      // 0f2: astore 24
      // 0f4: astore 25
      // 0f6: astore 26
      // 0f8: checkcast net/minecraft/class_243
      // 0fb: aload 26
      // 0fd: checkcast net/minecraft/class_243
      // 100: aload 25
      // 102: checkcast net/minecraft/class_3959$class_3960
      // 105: aload 24
      // 107: checkcast net/minecraft/class_3959$class_242
      // 10a: aload 23
      // 10c: checkcast net/minecraft/class_1297
      // 10f: invokestatic org/rusherhack/client/GlobalsImpl11.C_0271 (Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_3959$class_3960;Lnet/minecraft/class_3959$class_242;Lnet/minecraft/class_1297;)Lnet/minecraft/class_3965;
      // 112: dup
      // 113: astore 0
      // 114: invokestatic net/minecraft/class_3965.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 117: getstatic net/minecraft/class_239$class_240.field_1332 Lnet/minecraft/class_239$class_240;
      // 11a: invokestatic net/minecraft/class_239$class_240.equals (Ljava/lang/Object;)Z
      // 11d: iload 5
      // 11f: ifne 142
      // 122: ifeq 17c
      // 125: goto 12f
      // 128: checkcast java/lang/MatchException
      // 12b: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 12e: athrow
      // 12f: aload 0
      // 130: invokestatic net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 133: aload 6
      // 135: invokestatic net/minecraft/class_2338.equals (Ljava/lang/Object;)Z
      // 138: goto 142
      // 13b: checkcast java/lang/MatchException
      // 13e: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 141: athrow
      // 142: iload 5
      // 144: ifne 166
      // 147: ifeq 17c
      // 14a: goto 154
      // 14d: checkcast java/lang/MatchException
      // 150: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 153: athrow
      // 154: aload 0
      // 155: invokestatic net/minecraft/class_3965.method_17780 ()Lnet/minecraft/class_2350;
      // 158: aload 1
      // 159: invokestatic net/minecraft/class_2350.equals (Ljava/lang/Object;)Z
      // 15c: goto 166
      // 15f: checkcast java/lang/MatchException
      // 162: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 165: athrow
      // 166: ifeq 17c
      // 169: aload 2
      // 16a: aload 8
      // 16c: checkcast net/minecraft/class_243
      // 16f: invokestatic net/minecraft/class_243.method_1025 (Lnet/minecraft/class_243;)D
      // 172: goto 17f
      // 175: checkcast java/lang/MatchException
      // 178: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 17b: athrow
      // 17c: ldc2_w 1.7976931348623157E308
      // 17f: dstore 10
      // 181: invokestatic net/minecraft/class_2350.values ()[Lnet/minecraft/class_2350;
      // 184: dup
      // 185: astore 0
      // 186: arraylength
      // 187: istore 12
      // 189: bipush 3
      // 18a: bipush 4
      // 18b: iand
      // 18c: bipush 1
      // 18d: dup
      // 18e: pop2
      // 18f: dup
      // 190: istore 13
      // 192: iload 12
      // 194: if_icmpge 2fc
      // 197: aload 0
      // 198: iload 13
      // 19a: aaload
      // 19b: dup
      // 19c: astore 14
      // 19e: iload 5
      // 1a0: ifne 1d5
      // 1a3: invokestatic net/minecraft/class_2350.method_10166 ()Lnet/minecraft/class_2350$class_2351;
      // 1a6: aload 1
      // 1a7: invokestatic net/minecraft/class_2350.method_10166 ()Lnet/minecraft/class_2350$class_2351;
      // 1aa: invokestatic net/minecraft/class_2350$class_2351.equals (Ljava/lang/Object;)Z
      // 1ad: ifeq 1c9
      // 1b0: goto 1ba
      // 1b3: checkcast java/lang/MatchException
      // 1b6: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1b9: athrow
      // 1ba: iload 5
      // 1bc: ifeq 2f4
      // 1bf: goto 1c9
      // 1c2: checkcast java/lang/MatchException
      // 1c5: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1c8: athrow
      // 1c9: aload 14
      // 1cb: goto 1d5
      // 1ce: checkcast java/lang/MatchException
      // 1d1: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1d4: athrow
      // 1d5: invokestatic net/minecraft/class_2350.method_62676 ()Lnet/minecraft/class_243;
      // 1d8: astore 15
      // 1da: aload 9
      // 1dc: aload 7
      // 1de: aload 14
      // 1e0: invokestatic net/minecraft/class_2350.method_10166 ()Lnet/minecraft/class_2350$class_2351;
      // 1e3: checkcast net/minecraft/class_2350$class_2351
      // 1e6: invokestatic net/minecraft/class_238.method_990 (Lnet/minecraft/class_2350$class_2351;)D
      // 1e9: ldc2_w 3.0
      // 1ec: ddiv
      // 1ed: dstore 16
      // 1ef: aload 15
      // 1f1: checkcast net/minecraft/class_243
      // 1f4: getfield net/minecraft/class_243.field_1352 D
      // 1f7: dload 16
      // 1f9: dmul
      // 1fa: aload 15
      // 1fc: checkcast net/minecraft/class_243
      // 1ff: getfield net/minecraft/class_243.field_1351 D
      // 202: dload 16
      // 204: dmul
      // 205: aload 15
      // 207: checkcast net/minecraft/class_243
      // 20a: getfield net/minecraft/class_243.field_1350 D
      // 20d: dload 16
      // 20f: dmul
      // 210: invokestatic net/minecraft/class_243.method_1031 (DDD)Lnet/minecraft/class_243;
      // 213: dup
      // 214: astore 14
      // 216: aload 2
      // 217: dup_x1
      // 218: aload 14
      // 21a: checkcast net/minecraft/class_243
      // 21d: invokestatic net/minecraft/class_243.method_1025 (Lnet/minecraft/class_243;)D
      // 220: dstore 16
      // 222: getstatic net/minecraft/class_3959$class_3960.field_17559 Lnet/minecraft/class_3959$class_3960;
      // 225: getstatic net/minecraft/class_3959$class_242.field_1348 Lnet/minecraft/class_3959$class_242;
      // 228: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 22b: checkcast net/minecraft/class_310
      // 22e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 231: astore 27
      // 233: astore 28
      // 235: astore 29
      // 237: astore 30
      // 239: checkcast net/minecraft/class_243
      // 23c: aload 30
      // 23e: checkcast net/minecraft/class_243
      // 241: aload 29
      // 243: checkcast net/minecraft/class_3959$class_3960
      // 246: aload 28
      // 248: checkcast net/minecraft/class_3959$class_242
      // 24b: aload 27
      // 24d: checkcast net/minecraft/class_1297
      // 250: invokestatic org/rusherhack/client/GlobalsImpl11.C_0271 (Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_3959$class_3960;Lnet/minecraft/class_3959$class_242;Lnet/minecraft/class_1297;)Lnet/minecraft/class_3965;
      // 253: dup
      // 254: astore 15
      // 256: invokestatic net/minecraft/class_3965.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 259: getstatic net/minecraft/class_239$class_240.field_1332 Lnet/minecraft/class_239$class_240;
      // 25c: invokestatic net/minecraft/class_239$class_240.equals (Ljava/lang/Object;)Z
      // 25f: iload 5
      // 261: ifne 2da
      // 264: ifeq 2cb
      // 267: goto 271
      // 26a: checkcast java/lang/MatchException
      // 26d: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 270: athrow
      // 271: aload 15
      // 273: invokestatic net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 276: aload 6
      // 278: invokestatic net/minecraft/class_2338.equals (Ljava/lang/Object;)Z
      // 27b: iload 5
      // 27d: ifne 2f9
      // 280: goto 28a
      // 283: checkcast java/lang/MatchException
      // 286: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 289: athrow
      // 28a: ifeq 2f4
      // 28d: goto 297
      // 290: checkcast java/lang/MatchException
      // 293: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 296: athrow
      // 297: aload 15
      // 299: invokestatic net/minecraft/class_3965.method_17780 ()Lnet/minecraft/class_2350;
      // 29c: aload 1
      // 29d: invokestatic net/minecraft/class_2350.equals (Ljava/lang/Object;)Z
      // 2a0: iload 5
      // 2a2: ifne 2da
      // 2a5: goto 2af
      // 2a8: checkcast java/lang/MatchException
      // 2ab: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2ae: athrow
      // 2af: ifne 2cb
      // 2b2: goto 2bc
      // 2b5: checkcast java/lang/MatchException
      // 2b8: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2bb: athrow
      // 2bc: iload 5
      // 2be: ifeq 2f4
      // 2c1: goto 2cb
      // 2c4: checkcast java/lang/MatchException
      // 2c7: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2ca: athrow
      // 2cb: dload 16
      // 2cd: dload 10
      // 2cf: dcmpg
      // 2d0: goto 2da
      // 2d3: checkcast java/lang/MatchException
      // 2d6: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2d9: athrow
      // 2da: iload 5
      // 2dc: ifne 2f9
      // 2df: ifge 2f4
      // 2e2: goto 2ec
      // 2e5: checkcast java/lang/MatchException
      // 2e8: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2eb: athrow
      // 2ec: aload 14
      // 2ee: astore 8
      // 2f0: dload 16
      // 2f2: dstore 10
      // 2f4: iinc 13 1
      // 2f7: iload 13
      // 2f9: goto 192
      // 2fc: aload 8
      // 2fe: areturn
   }

   public static class_3965 C_0271(class_243 var0, class_243 var1, class_3960 var2, class_242 var3, class_1297 var4) {
      class_1297 var15 = var4;
      class_243 var16 = var0;
      class_3726 var11 = class_3726.method_16195(var15);
      class_242 var12 = var3;
      class_3960 var13 = var2;
      class_243 var14 = var1;
      return Rusherhack$53(var16, var14, var13, var12, var11);
   }

   public static class_3965 Rusherhack$53(class_243 param0, class_243 param1, class_3960 param2, class_242 param3, class_3726 param4) {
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
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:327)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/GlobalsImpl11.Ĳ ()I
      // 003: istore 7
      // 005: aload 0
      // 006: aload 1
      // 007: astore 0
      // 008: astore 1
      // 009: aload 1
      // 00a: aload 0
      // 00b: iload 7
      // 00d: ifeq 02c
      // 010: invokestatic net/minecraft/class_243.equals (Ljava/lang/Object;)Z
      // 013: ifeq 03a
      // 016: goto 020
      // 019: checkcast java/lang/MatchException
      // 01c: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 01f: athrow
      // 020: aload 1
      // 021: aload 0
      // 022: goto 02c
      // 025: checkcast java/lang/MatchException
      // 028: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 02b: athrow
      // 02c: astore 35
      // 02e: checkcast net/minecraft/class_243
      // 031: aload 35
      // 033: checkcast net/minecraft/class_243
      // 036: invokestatic org/rusherhack/client/GlobalsImpl11.ŋ (Lnet/minecraft/class_243;Lnet/minecraft/class_243;)Lnet/minecraft/class_3965;
      // 039: areturn
      // 03a: ldc2_w -1.0E-7
      // 03d: aload 0
      // 03e: checkcast net/minecraft/class_243
      // 041: getfield net/minecraft/class_243.field_1352 D
      // 044: aload 1
      // 045: checkcast net/minecraft/class_243
      // 048: getfield net/minecraft/class_243.field_1352 D
      // 04b: invokestatic net/minecraft/class_3532.method_16436 (DDD)D
      // 04e: dstore 8
      // 050: ldc2_w -1.0E-7
      // 053: aload 0
      // 054: checkcast net/minecraft/class_243
      // 057: getfield net/minecraft/class_243.field_1351 D
      // 05a: aload 1
      // 05b: checkcast net/minecraft/class_243
      // 05e: getfield net/minecraft/class_243.field_1351 D
      // 061: invokestatic net/minecraft/class_3532.method_16436 (DDD)D
      // 064: dstore 10
      // 066: ldc2_w -1.0E-7
      // 069: aload 0
      // 06a: checkcast net/minecraft/class_243
      // 06d: getfield net/minecraft/class_243.field_1350 D
      // 070: aload 1
      // 071: checkcast net/minecraft/class_243
      // 074: getfield net/minecraft/class_243.field_1350 D
      // 077: invokestatic net/minecraft/class_3532.method_16436 (DDD)D
      // 07a: dstore 12
      // 07c: ldc2_w -1.0E-7
      // 07f: aload 1
      // 080: checkcast net/minecraft/class_243
      // 083: getfield net/minecraft/class_243.field_1352 D
      // 086: aload 0
      // 087: checkcast net/minecraft/class_243
      // 08a: getfield net/minecraft/class_243.field_1352 D
      // 08d: invokestatic net/minecraft/class_3532.method_16436 (DDD)D
      // 090: dstore 14
      // 092: ldc2_w -1.0E-7
      // 095: aload 1
      // 096: checkcast net/minecraft/class_243
      // 099: getfield net/minecraft/class_243.field_1351 D
      // 09c: aload 0
      // 09d: checkcast net/minecraft/class_243
      // 0a0: getfield net/minecraft/class_243.field_1351 D
      // 0a3: invokestatic net/minecraft/class_3532.method_16436 (DDD)D
      // 0a6: dstore 16
      // 0a8: ldc2_w -1.0E-7
      // 0ab: aload 1
      // 0ac: checkcast net/minecraft/class_243
      // 0af: getfield net/minecraft/class_243.field_1350 D
      // 0b2: aload 0
      // 0b3: checkcast net/minecraft/class_243
      // 0b6: getfield net/minecraft/class_243.field_1350 D
      // 0b9: invokestatic net/minecraft/class_3532.method_16436 (DDD)D
      // 0bc: dstore 18
      // 0be: dload 14
      // 0c0: invokestatic net/minecraft/class_3532.method_15357 (D)I
      // 0c3: istore 20
      // 0c5: dload 16
      // 0c7: invokestatic net/minecraft/class_3532.method_15357 (D)I
      // 0ca: istore 21
      // 0cc: dload 18
      // 0ce: invokestatic net/minecraft/class_3532.method_15357 (D)I
      // 0d1: istore 22
      // 0d3: new net/minecraft/class_2338$class_2339
      // 0d6: dup
      // 0d7: iload 20
      // 0d9: iload 21
      // 0db: iload 22
      // 0dd: invokespecial net/minecraft/class_2338$class_2339.<init> (III)V
      // 0e0: astore 23
      // 0e2: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0e5: checkcast net/minecraft/class_310
      // 0e8: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 0eb: aload 23
      // 0ed: invokestatic net/minecraft/class_2338$class_2339.method_10263 ()I
      // 0f0: bipush 4
      // 0f1: bipush 1
      // 0f2: dup
      // 0f3: pop2
      // 0f4: ishr
      // 0f5: aload 23
      // 0f7: invokestatic net/minecraft/class_2338$class_2339.method_10260 ()I
      // 0fa: bipush 4
      // 0fb: bipush 1
      // 0fc: dup
      // 0fd: pop2
      // 0fe: ishr
      // 0ff: getstatic net/minecraft/class_2806.field_12803 Lnet/minecraft/class_2806;
      // 102: bipush 3
      // 103: bipush 4
      // 104: iand
      // 105: bipush 1
      // 106: dup
      // 107: pop2
      // 108: astore 36
      // 10a: checkcast net/minecraft/class_2806
      // 10d: aload 36
      // 10f: invokestatic net/minecraft/class_638.method_8402 (IILnet/minecraft/class_2806;Z)Lnet/minecraft/class_2791;
      // 112: checkcast net/minecraft/class_2818
      // 115: dup
      // 116: astore 24
      // 118: ifnonnull 132
      // 11b: aload 1
      // 11c: aload 0
      // 11d: astore 37
      // 11f: checkcast net/minecraft/class_243
      // 122: aload 37
      // 124: checkcast net/minecraft/class_243
      // 127: invokestatic org/rusherhack/client/GlobalsImpl11.ŋ (Lnet/minecraft/class_243;Lnet/minecraft/class_243;)Lnet/minecraft/class_3965;
      // 12a: areturn
      // 12b: checkcast java/lang/MatchException
      // 12e: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 131: athrow
      // 132: aload 1
      // 133: aload 0
      // 134: aload 24
      // 136: aload 23
      // 138: dup_x1
      // 139: checkcast net/minecraft/class_2338
      // 13c: invokestatic net/minecraft/class_2818.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 13f: aload 2
      // 140: aload 3
      // 141: aload 4
      // 143: astore 38
      // 145: astore 39
      // 147: astore 40
      // 149: astore 41
      // 14b: astore 42
      // 14d: astore 43
      // 14f: checkcast net/minecraft/class_243
      // 152: aload 43
      // 154: checkcast net/minecraft/class_243
      // 157: aload 42
      // 159: checkcast net/minecraft/class_2338
      // 15c: aload 41
      // 15e: checkcast net/minecraft/class_2680
      // 161: aload 40
      // 163: checkcast net/minecraft/class_3959$class_3960
      // 166: aload 39
      // 168: checkcast net/minecraft/class_3959$class_242
      // 16b: aload 38
      // 16d: checkcast net/minecraft/class_3726
      // 170: invokestatic org/rusherhack/client/GlobalsImpl11.ό (Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Lnet/minecraft/class_3959$class_3960;Lnet/minecraft/class_3959$class_242;Lnet/minecraft/class_3726;)Lnet/minecraft/class_3965;
      // 173: dup
      // 174: astore 25
      // 176: iload 7
      // 178: ifeq 18a
      // 17b: ifnull 18b
      // 17e: goto 188
      // 181: checkcast java/lang/MatchException
      // 184: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 187: athrow
      // 188: aload 25
      // 18a: areturn
      // 18b: dload 8
      // 18d: dload 14
      // 18f: dsub
      // 190: dstore 8
      // 192: dload 10
      // 194: dload 16
      // 196: dsub
      // 197: dstore 10
      // 199: dload 12
      // 19b: dload 18
      // 19d: dsub
      // 19e: dstore 12
      // 1a0: dload 8
      // 1a2: invokestatic net/minecraft/class_3532.method_17822 (D)I
      // 1a5: istore 25
      // 1a7: dload 10
      // 1a9: invokestatic net/minecraft/class_3532.method_17822 (D)I
      // 1ac: istore 26
      // 1ae: dload 12
      // 1b0: invokestatic net/minecraft/class_3532.method_17822 (D)I
      // 1b3: istore 27
      // 1b5: iload 25
      // 1b7: iload 7
      // 1b9: ifeq 1d8
      // 1bc: ifne 1d6
      // 1bf: goto 1c9
      // 1c2: checkcast java/lang/MatchException
      // 1c5: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1c8: athrow
      // 1c9: ldc2_w 1.7976931348623157E308
      // 1cc: goto 1dc
      // 1cf: checkcast java/lang/MatchException
      // 1d2: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1d5: athrow
      // 1d6: iload 25
      // 1d8: i2d
      // 1d9: dload 8
      // 1db: ddiv
      // 1dc: dstore 28
      // 1de: iload 26
      // 1e0: iload 7
      // 1e2: ifeq 201
      // 1e5: ifne 1ff
      // 1e8: goto 1f2
      // 1eb: checkcast java/lang/MatchException
      // 1ee: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1f1: athrow
      // 1f2: ldc2_w 1.7976931348623157E308
      // 1f5: goto 205
      // 1f8: checkcast java/lang/MatchException
      // 1fb: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1fe: athrow
      // 1ff: iload 26
      // 201: i2d
      // 202: dload 10
      // 204: ddiv
      // 205: dstore 8
      // 207: iload 27
      // 209: iload 7
      // 20b: ifeq 22a
      // 20e: ifne 228
      // 211: goto 21b
      // 214: checkcast java/lang/MatchException
      // 217: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 21a: athrow
      // 21b: ldc2_w 1.7976931348623157E308
      // 21e: goto 22e
      // 221: checkcast java/lang/MatchException
      // 224: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 227: athrow
      // 228: iload 27
      // 22a: i2d
      // 22b: dload 12
      // 22d: ddiv
      // 22e: dstore 10
      // 230: dload 28
      // 232: iload 25
      // 234: ifle 248
      // 237: dconst_1
      // 238: dload 14
      // 23a: invokestatic net/minecraft/class_3532.method_15385 (D)D
      // 23d: dsub
      // 23e: goto 24d
      // 241: checkcast java/lang/MatchException
      // 244: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 247: athrow
      // 248: dload 14
      // 24a: invokestatic net/minecraft/class_3532.method_15385 (D)D
      // 24d: dmul
      // 24e: dstore 12
      // 250: dload 8
      // 252: iload 26
      // 254: ifle 268
      // 257: dconst_1
      // 258: dload 16
      // 25a: invokestatic net/minecraft/class_3532.method_15385 (D)D
      // 25d: dsub
      // 25e: goto 26d
      // 261: checkcast java/lang/MatchException
      // 264: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 267: athrow
      // 268: dload 16
      // 26a: invokestatic net/minecraft/class_3532.method_15385 (D)D
      // 26d: dmul
      // 26e: dstore 14
      // 270: dload 10
      // 272: iload 27
      // 274: ifle 288
      // 277: dconst_1
      // 278: dload 18
      // 27a: invokestatic net/minecraft/class_3532.method_15385 (D)D
      // 27d: dsub
      // 27e: goto 28d
      // 281: checkcast java/lang/MatchException
      // 284: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 287: athrow
      // 288: dload 18
      // 28a: invokestatic net/minecraft/class_3532.method_15385 (D)D
      // 28d: dmul
      // 28e: dstore 16
      // 290: dload 12
      // 292: dconst_1
      // 293: dcmpg
      // 294: ifle 2e6
      // 297: dload 14
      // 299: dconst_1
      // 29a: dcmpg
      // 29b: iload 7
      // 29d: ifeq 2f5
      // 2a0: goto 2aa
      // 2a3: checkcast java/lang/MatchException
      // 2a6: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2a9: athrow
      // 2aa: iload 7
      // 2ac: ifeq 2f5
      // 2af: goto 2b9
      // 2b2: checkcast java/lang/MatchException
      // 2b5: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2b8: athrow
      // 2b9: ifle 2e6
      // 2bc: goto 2c6
      // 2bf: checkcast java/lang/MatchException
      // 2c2: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2c5: athrow
      // 2c6: dload 16
      // 2c8: dconst_1
      // 2c9: dcmpg
      // 2ca: iload 7
      // 2cc: ifeq 2f5
      // 2cf: goto 2d9
      // 2d2: checkcast java/lang/MatchException
      // 2d5: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2d8: athrow
      // 2d9: ifgt 4a2
      // 2dc: goto 2e6
      // 2df: checkcast java/lang/MatchException
      // 2e2: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2e5: athrow
      // 2e6: dload 12
      // 2e8: dload 14
      // 2ea: dcmpg
      // 2eb: goto 2f5
      // 2ee: checkcast java/lang/MatchException
      // 2f1: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2f4: athrow
      // 2f5: iload 7
      // 2f7: ifeq 353
      // 2fa: ifge 34e
      // 2fd: goto 307
      // 300: checkcast java/lang/MatchException
      // 303: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 306: athrow
      // 307: dload 12
      // 309: dload 16
      // 30b: dcmpg
      // 30c: iload 7
      // 30e: ifeq 340
      // 311: goto 31b
      // 314: checkcast java/lang/MatchException
      // 317: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 31a: athrow
      // 31b: ifge 33b
      // 31e: goto 328
      // 321: checkcast java/lang/MatchException
      // 324: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 327: athrow
      // 328: iload 20
      // 32a: iload 25
      // 32c: iadd
      // 32d: istore 20
      // 32f: dload 12
      // 331: dload 28
      // 333: dadd
      // 334: dstore 12
      // 336: aload 23
      // 338: goto 388
      // 33b: iload 22
      // 33d: iload 27
      // 33f: iadd
      // 340: istore 22
      // 342: dload 16
      // 344: dload 10
      // 346: dadd
      // 347: dstore 16
      // 349: aload 23
      // 34b: goto 388
      // 34e: dload 14
      // 350: dload 16
      // 352: dcmpg
      // 353: iload 7
      // 355: ifeq 37d
      // 358: ifge 378
      // 35b: goto 365
      // 35e: checkcast java/lang/MatchException
      // 361: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 364: athrow
      // 365: iload 21
      // 367: iload 26
      // 369: iadd
      // 36a: istore 21
      // 36c: dload 14
      // 36e: dload 8
      // 370: dadd
      // 371: dstore 14
      // 373: aload 23
      // 375: goto 388
      // 378: iload 22
      // 37a: iload 27
      // 37c: iadd
      // 37d: istore 22
      // 37f: dload 16
      // 381: dload 10
      // 383: dadd
      // 384: dstore 16
      // 386: aload 23
      // 388: iload 20
      // 38a: iload 21
      // 38c: iload 22
      // 38e: invokestatic net/minecraft/class_2338$class_2339.method_10103 (III)Lnet/minecraft/class_2338$class_2339;
      // 391: iload 20
      // 393: bipush 4
      // 394: bipush 1
      // 395: dup
      // 396: pop2
      // 397: ishr
      // 398: istore 18
      // 39a: iload 22
      // 39c: bipush 4
      // 39d: bipush 1
      // 39e: dup
      // 39f: pop2
      // 3a0: ishr
      // 3a1: istore 19
      // 3a3: pop
      // 3a4: aload 24
      // 3a6: iload 7
      // 3a8: ifeq 412
      // 3ab: invokestatic net/minecraft/class_2818.method_12004 ()Lnet/minecraft/class_1923;
      // 3ae: checkcast net/minecraft/class_1923
      // 3b1: getfield net/minecraft/class_1923.field_9181 I
      // 3b4: iload 18
      // 3b6: if_icmpne 3ec
      // 3b9: goto 3c3
      // 3bc: checkcast java/lang/MatchException
      // 3bf: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3c2: athrow
      // 3c3: aload 24
      // 3c5: iload 7
      // 3c7: ifeq 43d
      // 3ca: goto 3d4
      // 3cd: checkcast java/lang/MatchException
      // 3d0: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3d3: athrow
      // 3d4: invokestatic net/minecraft/class_2818.method_12004 ()Lnet/minecraft/class_1923;
      // 3d7: checkcast net/minecraft/class_1923
      // 3da: getfield net/minecraft/class_1923.field_9180 I
      // 3dd: iload 19
      // 3df: if_icmpeq 43b
      // 3e2: goto 3ec
      // 3e5: checkcast java/lang/MatchException
      // 3e8: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3eb: athrow
      // 3ec: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3ef: checkcast net/minecraft/class_310
      // 3f2: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 3f5: iload 18
      // 3f7: iload 19
      // 3f9: getstatic net/minecraft/class_2806.field_12803 Lnet/minecraft/class_2806;
      // 3fc: bipush 3
      // 3fd: bipush 2
      // 3fe: ishr
      // 3ff: bipush 1
      // 400: dup
      // 401: pop2
      // 402: astore 44
      // 404: checkcast net/minecraft/class_2806
      // 407: aload 44
      // 409: invokestatic net/minecraft/class_638.method_8402 (IILnet/minecraft/class_2806;Z)Lnet/minecraft/class_2791;
      // 40c: checkcast net/minecraft/class_2818
      // 40f: dup
      // 410: astore 24
      // 412: iload 7
      // 414: ifeq 43d
      // 417: ifnonnull 43b
      // 41a: goto 424
      // 41d: checkcast java/lang/MatchException
      // 420: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 423: athrow
      // 424: aload 1
      // 425: aload 0
      // 426: astore 45
      // 428: checkcast net/minecraft/class_243
      // 42b: aload 45
      // 42d: checkcast net/minecraft/class_243
      // 430: invokestatic org/rusherhack/client/GlobalsImpl11.ŋ (Lnet/minecraft/class_243;Lnet/minecraft/class_243;)Lnet/minecraft/class_3965;
      // 433: areturn
      // 434: checkcast java/lang/MatchException
      // 437: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 43a: athrow
      // 43b: aload 24
      // 43d: aload 23
      // 43f: checkcast net/minecraft/class_2338
      // 442: invokestatic net/minecraft/class_2818.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 445: dup
      // 446: astore 30
      // 448: invokestatic net/minecraft/class_2680.method_26215 ()Z
      // 44b: ifeq 45a
      // 44e: dload 12
      // 450: goto 292
      // 453: checkcast java/lang/MatchException
      // 456: invokestatic org/rusherhack/client/GlobalsImpl11.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 459: athrow
      // 45a: aload 1
      // 45b: aload 0
      // 45c: aload 23
      // 45e: aload 30
      // 460: aload 2
      // 461: aload 3
      // 462: aload 4
      // 464: astore 46
      // 466: astore 47
      // 468: astore 48
      // 46a: astore 49
      // 46c: astore 50
      // 46e: astore 51
      // 470: checkcast net/minecraft/class_243
      // 473: aload 51
      // 475: checkcast net/minecraft/class_243
      // 478: aload 50
      // 47a: checkcast net/minecraft/class_2338
      // 47d: aload 49
      // 47f: checkcast net/minecraft/class_2680
      // 482: aload 48
      // 484: checkcast net/minecraft/class_3959$class_3960
      // 487: aload 47
      // 489: checkcast net/minecraft/class_3959$class_242
      // 48c: aload 46
      // 48e: checkcast net/minecraft/class_3726
      // 491: invokestatic org/rusherhack/client/GlobalsImpl11.ό (Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_2338;Lnet/minecraft/class_2680;Lnet/minecraft/class_3959$class_3960;Lnet/minecraft/class_3959$class_242;Lnet/minecraft/class_3726;)Lnet/minecraft/class_3965;
      // 494: dup
      // 495: astore 30
      // 497: ifnull 290
      // 49a: aload 30
      // 49c: iload 7
      // 49e: ifeq 497
      // 4a1: areturn
      // 4a2: aload 1
      // 4a3: aload 0
      // 4a4: astore 52
      // 4a6: checkcast net/minecraft/class_243
      // 4a9: aload 52
      // 4ab: checkcast net/minecraft/class_243
      // 4ae: invokestatic org/rusherhack/client/GlobalsImpl11.ŋ (Lnet/minecraft/class_243;Lnet/minecraft/class_243;)Lnet/minecraft/class_3965;
      // 4b1: areturn
   }

   private static int Ρ(class_238 var0, double var1) {
      class_238 var5 = var0;
      int var6 = Double.hashCode(class_238.method_17939());
      boolean var10003 = true;
      int var10001 = 31 * var6;
      int var7 = var5 + Double.hashCode(class_238.method_17940());
      boolean var10004 = true;
      int var10002 = 31 * var7;
      int var8 = var5 + Double.hashCode(class_238.method_17941());
      boolean var10005 = true;
      return 31 * var8 + Double.hashCode(var1);
   }

   static {
      EventImpl6(67);
   }

   @Deprecated
   public static boolean Render$21(class_243 var0) {
      class_3959 var10001 = new class_3959();
      this(class_746.method_33571(), var0, class_3960.field_17559, class_242.field_1348, Globals.mc.field_1724);
      C_03B6(var10001);
      if (class_3965.method_17783() != class_240.field_1333) {
         int var1 = 2 ^ 3;
         return true ^ true;
      } else {
         boolean var10004 = true;
         return false;
      }
   }

   @Deprecated
   public static boolean Ǩ(class_2338 var0) {
      class_2338 var4 = var0;
      Ĳ();
      float var7 = Μ(var4) + 1.74F;
      class_746 var10002 = Globals.mc.field_1724;
      class_243 var5 = class_746.method_33571();
      float[] var6 = RotationUtils.getRotations(class_243.method_24953((class_2382)var10002));
      class_2338 var3 = var4;
      int var10006 = 3 & 5;
      float var10003 = var6[3 & 5];
      int var10005 = 5 >> 3;
      boolean var10007 = true;
      IMixinEntity.invokeCalculateViewVector(var10003, var6[var10005]);
      class_243 var8 = class_243.method_1019(class_243.method_1021(var7));
      class_3965 var9 = C_03B6(new class_3959(var5, var8, class_3960.field_17559, class_242.field_1348, Globals.mc.field_1724));
      label20:
      if (class_3965.method_17783() != class_240.field_1333) {
         var10007 = class_2338.equals(class_3965.method_17777());
         if (var3 != false) {
            if (!var10007) {
               break label20;
            }

            var10007 = false;
            boolean var10009 = true;
         }

         return var10007;
      }

      var10007 = true;
      return true;
   }

   public static class_243 RusherhackImpl11(class_2338 var0, @Nullable class_2350 var1) {
      int var4 = Վ();
      class_2338 var5 = var0;
      GlobalsImpl3.Ɛ(var5);
      class_2338 var14 = var5;
      class_265 var7 = class_2680.method_26218(Globals.mc.field_1687, var14);
      Object var10003;
      if (var4 == 0 && class_265.method_1110()) {
         class_259.method_1077();
         var10003 = class_265.method_1107();
      } else {
         class_265.method_1107();
         var10003 = var5;
      }

      class_238.method_996((class_2338)var10003);
      class_243 var6 = class_238.method_1005();
      if (var4 == 0 && var1 == null) {
         return var6;
      }

      class_243 var15 = class_2350.method_62676();
      double var8 = class_265.method_1105(class_2350.method_10166()) / 2.0;
      return class_243.method_1031(var15.field_1352 * var8, var15.field_1351 * var8, var15.field_1350 * var8);
   }

   private static class_3965 ŋ(class_243 var0, class_243 var1) {
      var0 = var1;
      class_2350 var10002 = class_2350.method_58251(class_243.method_1020(var0));
      class_2338 var8 = class_2338.method_49638(var0);
      class_2350 var9 = var10002;
      return class_3965.method_17778(var0, var9, var8);
   }

   private static float C_0578(class_238 var0) {
      class_243 var10002 = class_746.method_33571();
      class_238 var7 = var0;
      return (float)class_243.method_1022(Ğ(var10002, var7));
   }

   public static class_243[] ƿ(class_238 var0, double var1) {
      int var42;
      class_238 var13 = var0;
      Վ();
      class_238 var40;
      double var6 = 1.0
         / (((var40 = class_238.method_989(-var13.field_1323, -var13.field_1322, -var13.field_1321)).field_1320 - var40.field_1323) * var1 + 1.0);
      class_238 var5 = var13;
      Object var8 = 1.0 / ((var40.field_1325 - var40.field_1322) * var1 + 1.0);
      double var10 = 1.0 / ((var40.field_1324 - var40.field_1321) * var1 + 1.0);
      double var51;
      var42 = (var51 = var6 - 0.0) == 0.0 ? 0 : (var51 < 0.0 ? -1 : 1);
      label71:
      if (var5 == false) {
         if (var42 >= 0) {
            double var52;
            var42 = (var52 = var8 - 0.0) == 0.0 ? 0 : (var52 < 0.0 ? -1 : 1);
            if (var5 != false) {
               break label71;
            }

            label78:
            if (var42 >= 0) {
               double var53;
               var42 = (var53 = var10 - 0.0) == 0.0 ? 0 : (var53 < 0.0 ? -1 : 1);
               if (var5 == false) {
                  if (var42 < 0) {
                     break label78;
                  }

                  double var34 = var1;
                  var42 = Ρ(var40, var34);
               }

               int var12 = var42;
               class_243[] var37;
               class_243[] var45 = var37 = (class_243[])Int2ObjectMap.get(var12);
               if (var5 == false) {
                  if (var45 == null) {
                     var1 = (1.0 - Math.floor(1.0 / var6) * var6) / 2.0;
                     double var14 = (1.0 - Math.floor(1.0 / var8) * var8) / 2.0;
                     double var16 = (1.0 - Math.floor(1.0 / var10) * var10) / 2.0;
                     ArrayList var38 = new ArrayList();
                     double var18;
                     ArrayList var46 = var18 = 0.0;

                     while (var46 <= 1.0) {
                        double var20 = class_3532.method_16436(var18 + var1, var40.field_1323, var40.field_1320);
                        Object var22;
                        var46 = (ArrayList)(var22 = 0.0);

                        double var10003;
                        label60:
                        while (true) {
                           if (!(var46 <= 1.0)) {
                              var46 = var18 + var6;
                              var10003 = var18 + var6;
                              break;
                           }

                           double var24 = class_3532.method_16436(var22 + var14, var40.field_1322, var40.field_1325);
                           var46 = 0.0;
                           var10003 = 0.0;
                           if (var5 != false) {
                              break;
                           }

                           double var26 = 0.0;

                           while (var46 <= 1.0) {
                              double var28 = class_3532.method_16436(var26 + var16, var40.field_1321, var40.field_1324);
                              var46 = var38;
                              List.add(new class_243(var20, var24, var28));
                              var26 += var10;
                              if (var5 != false) {
                                 continue label60;
                              }
                           }

                           var46 = (ArrayList)(var22 += var8);
                        }

                        var18 = var10003;
                     }

                     class_243 var41 = class_238.method_1005();
                     class_243 var36 = var41;
                     List.sort(Comparator.comparingDouble(var1x -> lambda$getSamplePoints$2(var36, (class_243)var1x)));
                     int var10005 = 2 & 5;
                     boolean var10007 = true;
                     class_243[] var49 = new class_243[var10005];
                     var10007 = true;
                     class_243[] var19 = List.toArray(var49);
                     Int2ObjectMap.put(var12, var19);
                     return var19;
                  }

                  var45 = var37;
               }

               return var45;
            }
         }

         var42 = 0;
         boolean var47 = true;
      }

      class_243[] var44 = new class_243[var42];
      boolean var48 = true;
      return var44;
   }

   public static boolean Ώ(class_1297 var0, float var1, float var2) {
      float var11 = var2;
      class_238 var10001 = class_1297.method_5829();
      float var9 = var11;
      float var10 = var1;
      return m(var10001, var10, var9);
   }

   public static float Ʀ(class_1297 var0) {
      return C_0578(class_1297.method_5829());
   }

   public static boolean B(class_2338 var0, float var1, float var2) {
      class_2338 var6;
      label21: {
         int var5 = Վ();
         var6 = var0;
         class_2680 var10000 = var18 = GlobalsImpl3.Ɛ(var6);
         if (var5 == 0) {
            if (!class_2680.method_26215()) {
               break label21;
            }

            class_2248.method_9564();
         }

         var18 = var10000;
      }

      class_243 var7 = class_746.method_33571();
      class_243.method_1030(var2, var1);
      class_243 var10005 = class_243.method_1019(class_243.method_1021(class_243.method_1022(class_243.method_24953(var6))));
      class_3960 var10008 = class_3960.field_17559;
      class_242 var10009 = class_242.field_1345;
      class_3726 var12 = class_3726.method_16195(Globals.mc.field_1724);
      class_242 var13 = var10009;
      class_3960 var14 = var10008;
      class_2680 var15 = var18;
      class_2338 var16 = var6;
      class_243 var17 = var10005;
      if (ό(var7, var17, var16, var15, var14, var13, var12) != null) {
         int var19 = 2 ^ 3;
         return true ^ true;
      } else {
         boolean var10006 = true;
         return false;
      }
   }

   public static void EventImpl6(int var0) {
      Ϧ = var0;
   }

   public static int Ĳ() {
      return Ϧ;
   }

   public static int Վ() {
      int var0 = Ĳ();
      return var0 == 0 ? 24 : 0;
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }
}
