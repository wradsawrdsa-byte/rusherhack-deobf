package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import org.jetbrains.annotations.Nullable;

public final class Rusherhack$130 extends org.rusherhack.client.GlobalsImpl4 {
   public int Ǆ;
   public class_243 S;
   private static String s;
   private static final Map e = new HashMap(13);

   @Override
   public void method_6033(float param1) {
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
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:327)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/Rusherhack$130.ɖ ()Ljava/lang/String;
      // 003: astore 4
      // 005: aload 0
      // 006: fload 1
      // 007: fstore 0
      // 008: astore 1
      // 009: aload 1
      // 00a: checkcast org/rusherhack/client/impl/Rusherhack$130
      // 00d: getfield org/rusherhack/client/impl/Rusherhack$130.Ǆ I
      // 010: aload 4
      // 012: ifnull 04b
      // 015: ifle 045
      // 018: goto 022
      // 01b: checkcast net/minecraft/class_151
      // 01e: invokestatic org/rusherhack/client/impl/Rusherhack$130.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 021: athrow
      // 022: fload 0
      // 023: aload 1
      // 024: invokestatic org/rusherhack/client/impl/Rusherhack$130.method_6032 ()F
      // 027: fcmpg
      // 028: aload 4
      // 02a: ifnull 04b
      // 02d: goto 037
      // 030: checkcast net/minecraft/class_151
      // 033: invokestatic org/rusherhack/client/impl/Rusherhack$130.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 036: athrow
      // 037: ifge 045
      // 03a: goto 044
      // 03d: checkcast net/minecraft/class_151
      // 040: invokestatic org/rusherhack/client/impl/Rusherhack$130.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 043: athrow
      // 044: return
      // 045: fload 0
      // 046: aload 1
      // 047: invokestatic org/rusherhack/client/impl/Rusherhack$130.method_6032 ()F
      // 04a: fcmpg
      // 04b: aload 4
      // 04d: ifnull 07a
      // 050: ifge 077
      // 053: goto 05d
      // 056: checkcast net/minecraft/class_151
      // 059: invokestatic org/rusherhack/client/impl/Rusherhack$130.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05c: athrow
      // 05d: aload 1
      // 05e: bipush 10
      // 060: bipush 1
      // 061: dup
      // 062: pop2
      // 063: istore 9
      // 065: checkcast org/rusherhack/client/impl/Rusherhack$130
      // 068: iload 9
      // 06a: putfield org/rusherhack/client/impl/Rusherhack$130.Ǆ I
      // 06d: goto 077
      // 070: checkcast net/minecraft/class_151
      // 073: invokestatic org/rusherhack/client/impl/Rusherhack$130.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 076: athrow
      // 077: fload 0
      // 078: fconst_0
      // 079: fcmpg
      // 07a: aload 4
      // 07c: ifnull 116
      // 07f: ifgt 159
      // 082: goto 08c
      // 085: checkcast net/minecraft/class_151
      // 088: invokestatic org/rusherhack/client/impl/Rusherhack$130.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08b: athrow
      // 08c: getstatic org/rusherhack/client/C_045F.Վ Lorg/rusherhack/core/event/EventBus;
      // 08f: new org/rusherhack/client/impl/events/game/EventImpl10
      // 092: dup
      // 093: aload 1
      // 094: invokespecial org/rusherhack/client/impl/events/game/EventImpl10.<init> (Lnet/minecraft/class_1657;)V
      // 097: checkcast org/rusherhack/core/event/type/Event
      // 09a: invokestatic org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;)V
      // 09d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0a0: checkcast net/minecraft/class_310
      // 0a3: getfield net/minecraft/class_310.field_1713 Lnet/minecraft/class_702;
      // 0a6: aload 1
      // 0a7: getstatic net/minecraft/class_2398.field_11220 Lnet/minecraft/class_2400;
      // 0aa: bipush 30
      // 0ac: bipush 1
      // 0ad: dup
      // 0ae: pop2
      // 0af: astore 10
      // 0b1: astore 11
      // 0b3: checkcast net/minecraft/class_1297
      // 0b6: aload 11
      // 0b8: checkcast net/minecraft/class_2394
      // 0bb: aload 10
      // 0bd: invokestatic net/minecraft/class_702.method_3051 (Lnet/minecraft/class_1297;Lnet/minecraft/class_2394;I)V
      // 0c0: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0c3: checkcast net/minecraft/class_310
      // 0c6: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 0c9: aload 1
      // 0ca: invokestatic org/rusherhack/client/impl/Rusherhack$130.method_23317 ()D
      // 0cd: aload 1
      // 0ce: invokestatic org/rusherhack/client/impl/Rusherhack$130.method_23318 ()D
      // 0d1: aload 1
      // 0d2: invokestatic org/rusherhack/client/impl/Rusherhack$130.method_23321 ()D
      // 0d5: getstatic net/minecraft/class_3417.field_14931 Lnet/minecraft/class_3414;
      // 0d8: aload 1
      // 0d9: invokestatic org/rusherhack/client/impl/Rusherhack$130.method_5634 ()Lnet/minecraft/class_3419;
      // 0dc: fconst_1
      // 0dd: dup
      // 0de: bipush 3
      // 0df: bipush 2
      // 0e0: ishr
      // 0e1: bipush 1
      // 0e2: dup
      // 0e3: pop2
      // 0e4: fstore 12
      // 0e6: fstore 13
      // 0e8: astore 14
      // 0ea: astore 15
      // 0ec: checkcast net/minecraft/class_3414
      // 0ef: aload 15
      // 0f1: checkcast net/minecraft/class_3419
      // 0f4: aload 14
      // 0f6: fload 13
      // 0f8: fload 12
      // 0fa: invokestatic net/minecraft/class_638.method_8486 (DDDLnet/minecraft/class_3414;Lnet/minecraft/class_3419;FFZ)V
      // 0fd: ldc 8.0
      // 0ff: aload 1
      // 100: dup_x1
      // 101: dup_x2
      // 102: fconst_1
      // 103: invokespecial org/rusherhack/client/ListHudElementImpl5.method_6033 (F)V
      // 106: invokestatic org/rusherhack/client/impl/Rusherhack$130.method_6073 (F)V
      // 109: invokestatic org/rusherhack/client/impl/Rusherhack$130.method_6012 ()Z
      // 10c: goto 116
      // 10f: checkcast net/minecraft/class_151
      // 112: invokestatic org/rusherhack/client/impl/Rusherhack$130.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 115: athrow
      // 116: new net/minecraft/class_1293
      // 119: aload 1
      // 11a: dup_x1
      // 11b: dup
      // 11c: pop2
      // 11d: dup
      // 11e: getstatic net/minecraft/class_1294.field_5924 Lnet/minecraft/class_6880;
      // 121: sipush 900
      // 124: bipush 1
      // 125: dup
      // 126: pop2
      // 127: bipush 4
      // 128: bipush 5
      // 129: ixor
      // 12a: dup
      // 12b: dup
      // 12c: pop2
      // 12d: invokespecial net/minecraft/class_1293.<init> (Lnet/minecraft/class_6880;II)V
      // 130: checkcast net/minecraft/class_1293
      // 133: invokestatic org/rusherhack/client/impl/Rusherhack$130.method_6092 (Lnet/minecraft/class_1293;)Z
      // 136: new net/minecraft/class_1293
      // 139: aload 1
      // 13a: dup_x1
      // 13b: dup
      // 13c: pop2
      // 13d: dup
      // 13e: getstatic net/minecraft/class_1294.field_5898 Lnet/minecraft/class_6880;
      // 141: sipush 900
      // 144: bipush 1
      // 145: dup
      // 146: pop2
      // 147: bipush 3
      // 148: bipush 1
      // 149: ishr
      // 14a: dup
      // 14b: dup
      // 14c: pop2
      // 14d: invokespecial net/minecraft/class_1293.<init> (Lnet/minecraft/class_6880;II)V
      // 150: checkcast net/minecraft/class_1293
      // 153: invokestatic org/rusherhack/client/impl/Rusherhack$130.method_6092 (Lnet/minecraft/class_1293;)Z
      // 156: pop
      // 157: pop2
      // 158: return
      // 159: aload 1
      // 15a: fload 0
      // 15b: invokespecial org/rusherhack/client/ListHudElementImpl5.method_6033 (F)V
      // 15e: return
   }

   public Rusherhack$130(@Nullable class_1657 var1, String var2) {
      String var10 = var2;
      Rusherhack$130 var11 = this;
      int var10003 = 3 >> 1;
      this(var1, var10);
      boolean var10005 = true;
      org.rusherhack.client.GlobalsImpl4.Á((var10003 != 0));
      class_243 var9 = method_73189();
      var11.S = var9;
   }

   public static void Module_A8B988(String var0) {
      s = var0;
   }

   public static String ɖ() {
      return s;
   }

   static {
      Module_A8B988("ExeKq");
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }
}
