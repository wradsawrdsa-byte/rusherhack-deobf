package org.rusherhack.client.impl.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import net.minecraft.class_10017;
import net.minecraft.class_1058;
import net.minecraft.class_1087;
import net.minecraft.class_11785;
import net.minecraft.class_11788;
import net.minecraft.class_11791;
import net.minecraft.class_12075;
import net.minecraft.class_151;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_3879;
import net.minecraft.class_4587;
import net.minecraft.class_5481;
import net.minecraft.class_630;
import net.minecraft.class_777;
import net.minecraft.class_811;
import net.minecraft.class_10017.class_10018;
import net.minecraft.class_10017.class_11680;
import net.minecraft.class_10444.class_10445;
import net.minecraft.class_11659.class_11660;
import net.minecraft.class_11659.class_11947;
import net.minecraft.class_11683.class_11792;
import net.minecraft.class_327.class_6415;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionf;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class C_309D98 extends class_11788 {
   private final class_11785 ť;
   private final class_11785 ƌ;
   private static final long a = C_D10D50.a(-2430932974430537056L, 4577063944441819135L, MethodHandles.lookup().lookupClass()).a(234182954456098L);
   private static final Object[] b = new Object[54];
   private static final String[] c = new String[54];

   public void method_73483(class_4587 param1, class_1921 param2, class_11660 param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_309D98.a J
      // 03: ldc2_w 139410717056
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -8119353309917747651
      // 0c: lload 4
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/impl/render/C_A57604.Ԑ ()Ljava/lang/String;
      // 13: astore 6
      // 15: aload 0
      // 16: aload 3
      // 17: astore 0
      // 18: astore 3
      // 19: aload 3
      // 1a: dup
      // 1b: ldc2_w -8119372760589033130
      // 1e: lload 4
      // 20: pop2
      // 21: pop2
      // 22: getfield org/rusherhack/client/impl/render/C_309D98.ť Lnet/minecraft/class_11785;
      // 25: aload 1
      // 26: aload 2
      // 27: aload 0
      // 28: ldc2_w -8119964297856709288
      // 2b: lload 4
      // 2d: pop2
      // 2e: pop2
      // 2f: checkcast net/minecraft/class_11659$class_11660
      // 32: checkcast net/minecraft/class_1921
      // 35: checkcast net/minecraft/class_4587
      // 38: invokeinterface net/minecraft/class_11785.method_73483 (Lnet/minecraft/class_4587;Lnet/minecraft/class_1921;Lnet/minecraft/class_11659$class_11660;)V 4
      // 3d: ldc2_w -8119002485665102013
      // 40: lload 4
      // 42: pop2
      // 43: pop2
      // 44: getfield org/rusherhack/client/impl/render/C_309D98.ƌ Lnet/minecraft/class_11785;
      // 47: aload 6
      // 49: ifnull 7c
      // 4c: ifnull 94
      // 4f: goto 60
      // 52: ldc2_w -8119482270127870508
      // 55: lload 4
      // 57: pop2
      // 58: pop2
      // 59: checkcast net/minecraft/class_151
      // 5c: invokestatic org/rusherhack/client/impl/render/C_309D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5f: athrow
      // 60: aload 3
      // 61: ldc2_w -8119002485665102013
      // 64: lload 4
      // 66: pop2
      // 67: pop2
      // 68: getfield org/rusherhack/client/impl/render/C_309D98.ƌ Lnet/minecraft/class_11785;
      // 6b: goto 7c
      // 6e: ldc2_w -8119482270127870508
      // 71: lload 4
      // 73: pop2
      // 74: pop2
      // 75: checkcast net/minecraft/class_151
      // 78: invokestatic org/rusherhack/client/impl/render/C_309D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7b: athrow
      // 7c: aload 1
      // 7d: aload 2
      // 7e: aload 0
      // 7f: ldc2_w -8119964297856709288
      // 82: lload 4
      // 84: pop2
      // 85: pop2
      // 86: checkcast net/minecraft/class_11659$class_11660
      // 89: checkcast net/minecraft/class_1921
      // 8c: checkcast net/minecraft/class_4587
      // 8f: invokeinterface net/minecraft/class_11785.method_73483 (Lnet/minecraft/class_4587;Lnet/minecraft/class_1921;Lnet/minecraft/class_11659$class_11660;)V 4
      // 94: return
   }

   private C_309D98(C_C9BC42 var1, class_11785 var2, class_11785 var3) {
      super(var1);
      this.Ǆ = var1;
      this.ť = var2;
      this.ƌ = var3;
   }

   public void method_73478(
      class_4587 param1, float param2, float param3, class_5481 param4, boolean param5, class_6415 param6, int param7, int param8, int param9, int param10
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_309D98.a J
      // 03: ldc2_w 101355511658526
      // 06: lxor
      // 07: lstore 11
      // 09: ldc2_w -8157110602461354077
      // 0c: lload 11
      // 0e: invokedynamic Ð (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 13
      // 15: aload 0
      // 16: iload 10
      // 18: istore 0
      // 19: astore 10
      // 1b: aload 10
      // 1d: ldc2_w -8156618916233672995
      // 20: lload 11
      // 22: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_11785; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: aload 13
      // 29: ifnull 57
      // 2c: ifnull 71
      // 2f: goto 3d
      // 32: ldc2_w -8156139965027177398
      // 35: lload 11
      // 37: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 10
      // 3f: ldc2_w -8156618916233672995
      // 42: lload 11
      // 44: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_11785; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: goto 57
      // 4c: ldc2_w -8156139965027177398
      // 4f: lload 11
      // 51: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: aload 1
      // 58: fload 2
      // 59: fload 3
      // 5a: aload 4
      // 5c: iload 5
      // 5e: aload 6
      // 60: iload 7
      // 62: iload 8
      // 64: iload 9
      // 66: iload 0
      // 67: ldc2_w -8157170278152381067
      // 6a: lload 11
      // 6c: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;FFLjava/lang/Object;ZLjava/lang/Object;IIIIJJ)V bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: return
   }

   public void method_73482(
      class_4587 param1, @Nullable class_243 param2, int param3, class_2561 param4, boolean param5, int param6, double param7, class_12075 param9
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_309D98.a J
      // 03: ldc2_w 32199529601645
      // 06: lxor
      // 07: lstore 10
      // 09: ldc2_w 3224399520216729040
      // 0c: lload 10
      // 0e: invokedynamic Ð (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 12
      // 15: aload 0
      // 16: aload 9
      // 18: astore 0
      // 19: astore 9
      // 1b: aload 9
      // 1d: ldc2_w 3224189377717183662
      // 20: lload 10
      // 22: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_11785; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: aload 12
      // 29: ifnull 57
      // 2c: ifnull 6d
      // 2f: goto 3d
      // 32: ldc2_w 3223680739798322745
      // 35: lload 10
      // 37: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 9
      // 3f: ldc2_w 3224189377717183662
      // 42: lload 10
      // 44: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_11785; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: goto 57
      // 4c: ldc2_w 3223680739798322745
      // 4f: lload 10
      // 51: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: aload 1
      // 58: aload 2
      // 59: iload 3
      // 5a: aload 4
      // 5c: iload 5
      // 5e: iload 6
      // 60: dload 7
      // 62: aload 0
      // 63: ldc2_w 3224020415629306453
      // 66: lload 10
      // 68: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;ZIDLjava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: return
   }

   public void method_73494(
      class_630 param1,
      class_4587 param2,
      class_1921 param3,
      int param4,
      int param5,
      @Nullable class_1058 param6,
      boolean param7,
      boolean param8,
      int param9,
      @Nullable class_11792 param10,
      int param11
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_309D98.a J
      // 03: ldc2_w 138782019495837
      // 06: lxor
      // 07: lstore 12
      // 09: ldc2_w 1247282924161234976
      // 0c: lload 12
      // 0e: invokedynamic Ð (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 14
      // 15: aload 0
      // 16: iload 9
      // 18: istore 0
      // 19: astore 9
      // 1b: aload 9
      // 1d: dup
      // 1e: ldc2_w 1247302924923846475
      // 21: lload 12
      // 23: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_11785; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: aload 1
      // 29: aload 2
      // 2a: aload 3
      // 2b: iload 4
      // 2d: iload 5
      // 2f: aload 6
      // 31: iload 7
      // 33: iload 8
      // 35: iload 0
      // 36: aconst_null
      // 37: aload 9
      // 39: ldc2_w 1245293805500349946
      // 3c: lload 12
      // 3e: invokedynamic ¢ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/render/C_C9BC42; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: ldc2_w 1245323885496034341
      // 46: lload 12
      // 48: invokedynamic ¢ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: ldc2_w 1246870413463261222
      // 50: lload 12
      // 52: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IILjava/lang/Object;ZZILjava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: ldc2_w 1247211608931080542
      // 5a: lload 12
      // 5c: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_11785; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: aload 14
      // 63: ifnull 91
      // 66: ifnull ad
      // 69: goto 77
      // 6c: ldc2_w 1246569092485067721
      // 6f: lload 12
      // 71: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: aload 9
      // 79: ldc2_w 1247211608931080542
      // 7c: lload 12
      // 7e: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_11785; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: goto 91
      // 86: ldc2_w 1246569092485067721
      // 89: lload 12
      // 8b: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: athrow
      // 91: aload 1
      // 92: aload 2
      // 93: aload 3
      // 94: iload 4
      // 96: iload 5
      // 98: aload 6
      // 9a: iload 7
      // 9c: iload 8
      // 9e: iload 0
      // 9f: aload 10
      // a1: iload 11
      // a3: ldc2_w 1246870413463261222
      // a6: lload 12
      // a8: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IILjava/lang/Object;ZZILjava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad: return
   }

   public void method_73488(class_4587 param1, class_10017 param2, Quaternionf param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_309D98.a J
      // 03: ldc2_w 98426042408009
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 7681762769967252468
      // 0c: lload 4
      // 0e: invokedynamic Ð (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: aload 0
      // 16: aload 3
      // 17: astore 0
      // 18: astore 3
      // 19: aload 3
      // 1a: ldc2_w 7681693893236548234
      // 1d: lload 4
      // 1f: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_11785; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: aload 6
      // 26: ifnull 53
      // 29: ifnull 60
      // 2c: goto 3a
      // 2f: ldc2_w 7681052167150487581
      // 32: lload 4
      // 34: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 3
      // 3b: ldc2_w 7681693893236548234
      // 3e: lload 4
      // 40: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_11785; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: goto 53
      // 48: ldc2_w 7681052167150487581
      // 4b: lload 4
      // 4d: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: aload 1
      // 54: aload 2
      // 55: aload 0
      // 56: ldc2_w 7682308850629315156
      // 59: lload 4
      // 5b: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: return
   }

   public void method_73481(class_4587 param1, class_2680 param2, int param3, int param4, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_309D98.a J
      // 03: ldc2_w 136202821910638
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w 8555775989251186643
      // 0c: lload 6
      // 0e: invokedynamic Ð (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 8
      // 15: aload 0
      // 16: iload 4
      // 18: istore 0
      // 19: astore 4
      // 1b: aload 4
      // 1d: dup
      // 1e: ldc2_w 8555795573398853816
      // 21: lload 6
      // 23: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_11785; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: aload 1
      // 29: aload 2
      // 2a: iload 3
      // 2b: iload 0
      // 2c: aload 4
      // 2e: ldc2_w 8555477850755422729
      // 31: lload 6
      // 33: invokedynamic ¢ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/render/C_C9BC42; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38: ldc2_w 8555505177810207702
      // 3b: lload 6
      // 3d: invokedynamic ¢ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: ldc2_w 8556313361779942060
      // 45: lload 6
      // 47: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIIJJ)V bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: ldc2_w 8556269200228548269
      // 4f: lload 6
      // 51: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_11785; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: aload 8
      // 58: ifnull 86
      // 5b: ifnull 96
      // 5e: goto 6c
      // 61: ldc2_w 8556758085675635770
      // 64: lload 6
      // 66: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: aload 4
      // 6e: ldc2_w 8556269200228548269
      // 71: lload 6
      // 73: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_11785; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: goto 86
      // 7b: ldc2_w 8556758085675635770
      // 7e: lload 6
      // 80: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: athrow
      // 86: aload 1
      // 87: aload 2
      // 88: iload 3
      // 89: iload 0
      // 8a: iload 5
      // 8c: ldc2_w 8556313361779942060
      // 8f: lload 6
      // 91: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIIJJ)V bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: return
   }

   public void method_73480(
      class_4587 param1, class_811 param2, int param3, int param4, int param5, int[] param6, List<class_777> param7, class_1921 param8, class_10445 param9
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_309D98.a J
      // 03: ldc2_w 133329493947553
      // 06: lxor
      // 07: lstore 10
      // 09: ldc2_w -4435137103345702116
      // 0c: lload 10
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/impl/render/C_A57604.Ԑ ()Ljava/lang/String;
      // 13: astore 12
      // 15: aload 0
      // 16: aload 9
      // 18: astore 0
      // 19: astore 9
      // 1b: aload 9
      // 1d: dup
      // 1e: ldc2_w -4435121917254243209
      // 21: lload 10
      // 23: pop2
      // 24: pop2
      // 25: getfield org/rusherhack/client/impl/render/C_309D98.ť Lnet/minecraft/class_11785;
      // 28: aload 1
      // 29: aload 2
      // 2a: iload 3
      // 2b: iload 4
      // 2d: aload 9
      // 2f: ldc2_w -4434872017036939578
      // 32: lload 10
      // 34: pop2
      // 35: pop2
      // 36: getfield org/rusherhack/client/impl/render/C_309D98.Ǆ Lorg/rusherhack/client/impl/render/C_C9BC42;
      // 39: ldc2_w -4434849354298542311
      // 3c: lload 10
      // 3e: pop2
      // 3f: pop2
      // 40: getfield org/rusherhack/client/impl/render/C_C9BC42.Ӳ I
      // 43: aload 6
      // 45: aload 7
      // 47: aload 8
      // 49: aload 0
      // 4a: ldc2_w -4434952270098243986
      // 4d: lload 10
      // 4f: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: ldc2_w -4435206558821758366
      // 57: lload 10
      // 59: pop2
      // 5a: pop2
      // 5b: getfield org/rusherhack/client/impl/render/C_309D98.ƌ Lnet/minecraft/class_11785;
      // 5e: aload 12
      // 60: ifnull 94
      // 63: ifnull ac
      // 66: goto 77
      // 69: ldc2_w -4435847138153635595
      // 6c: lload 10
      // 6e: pop2
      // 6f: pop2
      // 70: checkcast net/minecraft/class_151
      // 73: invokestatic org/rusherhack/client/impl/render/C_309D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 76: athrow
      // 77: aload 9
      // 79: ldc2_w -4435206558821758366
      // 7c: lload 10
      // 7e: pop2
      // 7f: pop2
      // 80: getfield org/rusherhack/client/impl/render/C_309D98.ƌ Lnet/minecraft/class_11785;
      // 83: goto 94
      // 86: ldc2_w -4435847138153635595
      // 89: lload 10
      // 8b: pop2
      // 8c: pop2
      // 8d: checkcast net/minecraft/class_151
      // 90: invokestatic org/rusherhack/client/impl/render/C_309D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 93: athrow
      // 94: aload 1
      // 95: aload 2
      // 96: iload 3
      // 97: iload 4
      // 99: iload 5
      // 9b: aload 6
      // 9d: aload 7
      // 9f: aload 8
      // a1: aload 0
      // a2: ldc2_w -4434952270098243986
      // a5: lload 10
      // a7: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac: return
   }

   public void method_73479(class_4587 param1, float param2, List<class_11680> param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_309D98.a J
      // 03: ldc2_w 109997214644523
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -8072377958933404010
      // 0c: lload 4
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/impl/render/C_A57604.Ԑ ()Ljava/lang/String;
      // 13: astore 6
      // 15: aload 0
      // 16: aload 3
      // 17: astore 0
      // 18: astore 3
      // 19: aload 3
      // 1a: ldc2_w -8072448982107158552
      // 1d: lload 4
      // 1f: pop2
      // 20: pop2
      // 21: getfield org/rusherhack/client/impl/render/C_309D98.ƌ Lnet/minecraft/class_11785;
      // 24: aload 6
      // 26: ifnull 59
      // 29: ifnull 6e
      // 2c: goto 3d
      // 2f: ldc2_w -8071952679249433217
      // 32: lload 4
      // 34: pop2
      // 35: pop2
      // 36: checkcast net/minecraft/class_151
      // 39: invokestatic org/rusherhack/client/impl/render/C_309D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c: athrow
      // 3d: aload 3
      // 3e: ldc2_w -8072448982107158552
      // 41: lload 4
      // 43: pop2
      // 44: pop2
      // 45: getfield org/rusherhack/client/impl/render/C_309D98.ƌ Lnet/minecraft/class_11785;
      // 48: goto 59
      // 4b: ldc2_w -8071952679249433217
      // 4e: lload 4
      // 50: pop2
      // 51: pop2
      // 52: checkcast net/minecraft/class_151
      // 55: invokestatic org/rusherhack/client/impl/render/C_309D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 58: athrow
      // 59: aload 1
      // 5a: fload 2
      // 5b: aload 0
      // 5c: ldc2_w -8072548385092820725
      // 5f: lload 4
      // 61: pop2
      // 62: pop2
      // 63: checkcast java/util/List
      // 66: checkcast net/minecraft/class_4587
      // 69: invokeinterface net/minecraft/class_11785.method_73479 (Lnet/minecraft/class_4587;FLjava/util/List;)V 4
      // 6e: return
   }

   public void method_73486(class_4587 param1, class_10018 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_309D98.a J
      // 03: ldc2_w 54780638441632
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -8758812035433763043
      // 0b: lload 3
      // 0c: invokedynamic Ð (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: aload 0
      // 14: aload 2
      // 15: astore 0
      // 16: astore 2
      // 17: aload 2
      // 18: ldc2_w -8758459266667180445
      // 1b: lload 3
      // 1c: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_11785; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: aload 5
      // 23: ifnull 4d
      // 26: ifnull 58
      // 29: goto 36
      // 2c: ldc2_w -8758942628821981964
      // 2f: lload 3
      // 30: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 2
      // 37: ldc2_w -8758459266667180445
      // 3a: lload 3
      // 3b: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_11785; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: goto 4d
      // 43: ldc2_w -8758942628821981964
      // 46: lload 3
      // 47: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: aload 1
      // 4e: aload 0
      // 4f: ldc2_w -8757875703768781484
      // 52: lload 3
      // 53: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: return
   }

   public void method_74315(class_11947 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_309D98.a J
      // 03: ldc2_w 14878918325613
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 270020844348467920
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/render/C_A57604.Ԑ ()Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w 269811260160838574
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/impl/render/C_309D98.ƌ Lnet/minecraft/class_11785;
      // 21: aload 4
      // 23: ifnull 53
      // 26: ifnull 62
      // 29: goto 39
      // 2c: ldc2_w 269301514039763257
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: checkcast net/minecraft/class_151
      // 35: invokestatic org/rusherhack/client/impl/render/C_309D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38: athrow
      // 39: aload 1
      // 3a: ldc2_w 269811260160838574
      // 3d: lload 2
      // 3e: pop2
      // 3f: pop2
      // 40: getfield org/rusherhack/client/impl/render/C_309D98.ƌ Lnet/minecraft/class_11785;
      // 43: goto 53
      // 46: ldc2_w 269301514039763257
      // 49: lload 2
      // 4a: pop2
      // 4b: pop2
      // 4c: checkcast net/minecraft/class_151
      // 4f: invokestatic org/rusherhack/client/impl/render/C_309D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 52: athrow
      // 53: aload 0
      // 54: ldc2_w 269724686137352976
      // 57: lload 2
      // 58: pop2
      // 59: pop2
      // 5a: checkcast net/minecraft/class_11659$class_11947
      // 5d: invokeinterface net/minecraft/class_11785.method_74315 (Lnet/minecraft/class_11659$class_11947;)V 2
      // 62: return
   }

   public void method_73484(
      class_4587 param1, class_1921 param2, class_1087 param3, float param4, float param5, float param6, int param7, int param8, int param9
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_309D98.a J
      // 03: ldc2_w 4220921079638
      // 06: lxor
      // 07: lstore 10
      // 09: ldc2_w 5873891112526231787
      // 0c: lload 10
      // 0e: invokedynamic Ð (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 12
      // 15: aload 0
      // 16: iload 8
      // 18: istore 0
      // 19: astore 8
      // 1b: aload 8
      // 1d: dup
      // 1e: ldc2_w 5873875376397975424
      // 21: lload 10
      // 23: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_11785; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: aload 1
      // 29: aload 2
      // 2a: aload 3
      // 2b: fload 4
      // 2d: fload 5
      // 2f: fload 6
      // 31: iload 7
      // 33: iload 0
      // 34: aload 8
      // 36: ldc2_w 5873628431122365745
      // 39: lload 10
      // 3b: invokedynamic ¢ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/render/C_C9BC42; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: ldc2_w 5873602762041042158
      // 43: lload 10
      // 45: invokedynamic ¢ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: ldc2_w 5873293158876868533
      // 4d: lload 10
      // 4f: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;FFFIIIJJ)V bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: ldc2_w 5874243915584756117
      // 57: lload 10
      // 59: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_11785; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: aload 12
      // 60: ifnull 8e
      // 63: ifnull a6
      // 66: goto 74
      // 69: ldc2_w 5874890817242723074
      // 6c: lload 10
      // 6e: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: aload 8
      // 76: ldc2_w 5874243915584756117
      // 79: lload 10
      // 7b: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_11785; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: goto 8e
      // 83: ldc2_w 5874890817242723074
      // 86: lload 10
      // 88: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: aload 1
      // 8f: aload 2
      // 90: aload 3
      // 91: fload 4
      // 93: fload 5
      // 95: fload 6
      // 97: iload 7
      // 99: iload 0
      // 9a: iload 9
      // 9c: ldc2_w 5873293158876868533
      // 9f: lload 10
      // a1: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;FFFIIIJJ)V bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: return
   }

   public void method_73485(class_4587 param1, class_11791 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_309D98.a J
      // 03: ldc2_w 66683812857656
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 8208513633337546885
      // 0b: lload 3
      // 0c: invokedynamic Ð (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: aload 0
      // 14: aload 2
      // 15: astore 0
      // 16: astore 2
      // 17: aload 2
      // 18: dup
      // 19: ldc2_w 8208388631441137646
      // 1c: lload 3
      // 1d: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_11785; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: aload 1
      // 23: aload 0
      // 24: ldc2_w 8208067570553481536
      // 27: lload 3
      // 28: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: ldc2_w 8208864508024191483
      // 30: lload 3
      // 31: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_11785; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: aload 5
      // 38: ifnull 62
      // 3b: ifnull 6d
      // 3e: goto 4b
      // 41: ldc2_w 8208357201577694060
      // 44: lload 3
      // 45: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: aload 2
      // 4c: ldc2_w 8208864508024191483
      // 4f: lload 3
      // 50: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_11785; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: goto 62
      // 58: ldc2_w 8208357201577694060
      // 5b: lload 3
      // 5c: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: aload 1
      // 63: aload 0
      // 64: ldc2_w 8208067570553481536
      // 67: lload 3
      // 68: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: return
   }

   public <S> void method_73490(
      class_3879<? super S> param1,
      S param2,
      class_4587 param3,
      class_1921 param4,
      int param5,
      int param6,
      int param7,
      @Nullable class_1058 param8,
      int param9,
      @Nullable class_11792 param10
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_309D98.a J
      // 03: ldc2_w 133033779494674
      // 06: lxor
      // 07: lstore 11
      // 09: ldc2_w 5314313466282516655
      // 0c: lload 11
      // 0e: invokedynamic Ð (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 13
      // 15: aload 0
      // 16: aload 8
      // 18: astore 0
      // 19: astore 8
      // 1b: aload 8
      // 1d: dup
      // 1e: ldc2_w 5314328512725149636
      // 21: lload 11
      // 23: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_11785; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: aload 1
      // 29: aload 2
      // 2a: aload 3
      // 2b: aload 4
      // 2d: iload 5
      // 2f: iload 6
      // 31: iload 7
      // 33: aload 0
      // 34: aload 8
      // 36: ldc2_w 5316264995120866677
      // 39: lload 11
      // 3b: invokedynamic ¢ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/render/C_C9BC42; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: ldc2_w 5316290174577982634
      // 43: lload 11
      // 45: invokedynamic ¢ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: aconst_null
      // 4b: ldc2_w 5314453255648244991
      // 4e: lload 11
      // 50: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIILjava/lang/Object;ILjava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w 5314804597385511377
      // 58: lload 11
      // 5a: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_11785; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: aload 13
      // 61: ifnull 8f
      // 64: ifnull a9
      // 67: goto 75
      // 6a: ldc2_w 5315291249335331654
      // 6d: lload 11
      // 6f: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74: athrow
      // 75: aload 8
      // 77: ldc2_w 5314804597385511377
      // 7a: lload 11
      // 7c: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_11785; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: goto 8f
      // 84: ldc2_w 5315291249335331654
      // 87: lload 11
      // 89: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: athrow
      // 8f: aload 1
      // 90: aload 2
      // 91: aload 3
      // 92: aload 4
      // 94: iload 5
      // 96: iload 6
      // 98: iload 7
      // 9a: aload 0
      // 9b: iload 9
      // 9d: aload 10
      // 9f: ldc2_w 5314453255648244991
      // a2: lload 11
      // a4: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIILjava/lang/Object;ILjava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_309D98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: return
   }

   static {
      a();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      } else {
         Object var5 = b[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 50;
               case 1 -> 11;
               case 2 -> 53;
               case 3 -> 13;
               case 4 -> 15;
               case 5 -> 30;
               case 6 -> 40;
               case 7 -> 41;
               case 8 -> 8;
               case 9 -> 38;
               case 10 -> 44;
               case 11 -> 22;
               case 12 -> 61;
               case 13 -> 10;
               case 14 -> 43;
               case 15 -> 48;
               case 16 -> 59;
               case 17 -> 36;
               case 18 -> 23;
               case 19 -> 16;
               case 20 -> 57;
               case 21 -> 7;
               case 22 -> 60;
               case 23 -> 32;
               case 24 -> 29;
               case 25 -> 27;
               case 26 -> 14;
               case 27 -> 46;
               case 28 -> 31;
               case 29 -> 35;
               case 30 -> 6;
               case 31 -> 2;
               case 32 -> 28;
               case 33 -> 37;
               case 34 -> 62;
               case 35 -> 26;
               case 36 -> 63;
               case 37 -> 12;
               case 38 -> 58;
               case 39 -> 56;
               case 40 -> 18;
               case 41 -> 33;
               case 42 -> 17;
               case 43 -> 45;
               case 44 -> 24;
               case 45 -> 1;
               case 46 -> 51;
               case 47 -> 54;
               case 48 -> 3;
               case 49 -> 4;
               case 50 -> 39;
               case 51 -> 47;
               case 52 -> 19;
               case 53 -> 34;
               case 54 -> 52;
               case 55 -> 55;
               case 56 -> 0;
               case 57 -> 42;
               case 58 -> 5;
               case 59 -> 9;
               case 60 -> 20;
               case 61 -> 25;
               case 62 -> 21;
               default -> 49;
            };
            int[] var7 = new int[6];

            for (int var8 = 0; var8 < 6; var8++) {
               int var9 = 7 * (5 - var8);
               int var10 = (int)(var0 >>> var9 & 127L);
               var10 -= var6;
               if (var10 < 0) {
                  var10 += 128;
               }

               var7[var8] = var10;
            }

            char[] var13 = ((String)var5).toCharArray();

            for (int var14 = 0; var14 < var13.length; var14++) {
               int var16 = var7[var14 % var7.length];
               if (var16 == 0) {
                  break;
               }

               var13[var14] = (char)(var13[var14] ^ var16);
            }

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      b[0] = "7OH]9\u000b+UJ\u0001#\u001f;V\u0001\u0010'\u0017=S[]\"\u0013(Q\u0001\u0001.\u0010<X]]Ӗ";
      b[1] = "\u001f\u000fGb}a\u001f\u000fP>qn\u0005DP q{\u00025\u0002y!";
      b[2] = "\f\u0000T\u001c\u0014H\f\u0000C@\u0018G\u0016KC^\u0018R\u0011:\u0011\u0003N\u0019W";
      b[3] = "K4CJC*W.A\u0016Y>G-\n\u0007]6A(PJX2T*\n\u0016T1@#VJĘ";
      b[4] = "eg)KBbnh8\u0004?z}o1M";
      b[5] = "44\r\u0006_H44\u001aZSG.\u007f\u001aDSR)\u000eM\u001d\n\u0016";
      b[6] = "j\u000b?\u000bz*j\u000b(Wv%p@(Iv0w1s\u0014&";
      b[7] = int.class;
      c[7] = "java/lang/Integer";
      b[8] = "5\u0017";
      b[9] = "U$\u001a\u0019X~K,\u0000V:bL1";
      b[10] = "5Y09TI5Y'eXF/\u0012'{XS(cu.\u000b\u0011";
      b[11] = "\u001bb\u001dcST\u001bb\n?_[\u0001)\n!_N\u0006XX}\n\tA#\n!_N\u0006XX}\n\t@";
      b[12] = void.class;
      c[12] = "java/lang/Void";
      b[13] = "N\u007fbVRbRe`\nHvBf+\u001bL~DcqVIzQa+\nEyEhwVъ";
      b[14] = "@\u0006\u001eN\u001eL@\u0006\t\u0012\u0012CZM\t\f\u0012V]<[QE\u0010\u0017G\t\f\u0012V]<[QJ\u0011\u0019";
      b[15] = float.class;
      c[15] = "java/lang/Float";
      b[16] = "}<#4+4}<4h';gw4v'.`\u0006b.~l";
      b[17] = boolean.class;
      c[17] = "java/lang/Boolean";
      b[18] = "uKQ`z~uKF<vqo\u0000F\"vdhq\u0016| 3xBD=dH-\u001a\u0014{";
      b[19] = "b)1\u0005a\u0002b)&Ym\rxb&Gm\u0018\u007f\u0013v\u0013;R";
      b[20] = "\u00174JW% \u001c;[\u0018D.\u00170_B";
      b[21] = "J}(r\rVJ}?.\u0001YP6?0\u0001LWGmlU\u0007";
      b[22] = "*v ,)x*v7p%w0=7n%b7Le3r)w77n%b7Le3s(v";
      b[23] = "a\u001b(E$.a\u001b?\u0019(!{P?\u0007(4|!mZ\u007fr6Z?\u0007(4|!mZ\u007fq?";
      b[24] = "\u001f.\u0018\n^~\u001f.\u000fVRq\u0005e\u000fHRd\u0002\u0014]\u0014\u0003&F";
      b[25] = "\nRa9=Z\bL(F\"T\u0011Ety>Z\u000bF";
      b[26] = "\u001aC4d@N\u001aC#8LA\u0000\b#&LT\u0007yr|\u0015\u0017";
      b[27] = "\u0001tfR|Y\u0001tq\u000epV\u001b?q\u0010pC\u001cN$O!";
      b[28] = "Z\u001b\bk\u007fbZ\u001b\u001f7sm@P\u001f)sxG!Nq!";
      b[29] = "!v\"k3,!v57?#;=5)?6<Ldpht";
      b[30] = double.class;
      c[30] = "java/lang/Double";
      b[31] = "\\\u001aff6=\\\u001aq::2FQq$:'A #zkc\u0007";
      b[32] = " Rghw& Rp4{):\u0019p*{<=h\"w-v\u007f";
      b[33] = "e\\m\u0003(]e\\z_$R\u007f\u0017zA$Gxf(\u001du\u0005<\u001dzA$Gxf(\u001du\u00053";
      b[34] = "&+\u000f\"&3&+\u0018~*<<`\u0018`*);\u0011J<sm";
      b[35] = "!Qb%'ntHw\u0015uT#\u00035~no`C1g\u001cm!\u0004bg'.a\u0000{\u0015";
      b[36] = "[N^\\'=\u001c\u001eH\u001aV6\u000f\\P\u0005:\u0004]\u001b\fRmS^\u001bH\u0010o9\u0004K\f\u0004Vl\u000fKS].3\u001eE\u0001b9l\u001cEZ\u0001f)\u001fB0R6j\u001fBO\u001a;b\u0000 ";
      b[37] = "\u0015vU4ckR&Cr\u0012`Ad[m~R\u0013#\u0007:+\u0005\u0010#Cx+oJs\u0007l\u0012d@#\u0002xo9\u001ce\u0002\n.xJi\u0007khlJ(;6oc]$Zp{c\u001c\u0018\u0007wtt\u0010yAct5,([3ogS`V;p\u0005";
      b[38] = "\u000e\t\u0001<=BIY\u0017zLIZ\u001b\u000fe {\b\\S3p,U\u000b^h)\u0015\\W\u001ezL\u0010\f\u001f\u001d;&J\\[\t\u0002sA\\\u0004Pz,PRVo>1JF[\u000ex%J\u0007gS\u007f*]\u000b\u0006\u0015k*\u001c7\tVs<P\\\rW`u,\\\fP;tPU\f\u0004xLG\\XV:0N\\\f\u0015\u0002pQQ\u0016Sc6EQWol}\\RW\u000fh(\u0014KgS\u007f*]\u000b\u0006\u0015k*\u001c7W\u000f;1NH\u001f\u00023.,";
      b[39] = "\u0016a{T~\u0011Q1m\u0012\u000f\u001aBsu\rc(\u00104)Z2\u007f\u00134m\u00186\u0015Id)\f\u000f\u001aNl{\u00141\u001bNe~j?\u001f\u0016rw\u0015w\u0012\u001em\u0015";
      b[40] = "`\"\u001e\"\u0018S'r\bdiX40\u0010{\u0005jfwL,S=ew\bnPW?'Lzi_'r\u0016y\u000b\u0005;7\u0016\u001cU@?=L}\u0013T?|p\u007f\u0002@++\n,\u0012R`L\u001bwV\u0004a0\u0012w\u0002GYp\rz\u0018\u000186\u0019zY=:<M'R]c3\u001fxiXb=Hc\u0002X5s\f\u001cY]`1\u0012c\u0011Ph.p";
      b[41] = "\\\u0000ZCFD\u001bPL\u00057O\b\u0012T\u001a[}ZR\u000fD\n*T\u001cID\tV\u0007\n\t\u00077\u001a\u0005WI\u001fHR\b_V}";
      b[42] = ",@\u0015*K0yY\u0000\u001aǴ\n.G\u0010$\u0001di\u0017\u0006b";
      b[43] = "w`?nP#00)(!(#r17M\u001aq5mo\u0010Mr5)\"\u0018'(em6!$,6i\"O#1v=P\u001f/%c/0_0/pQ`At3l.(L|,\u000e";
      b[44] = "-}p\u000e\u0019oxde>ŏU/zu\u0000S;h*cF";
      b[45] = "IM\u000fV\\pBM\u001bU;Օs\u0017NVXrN@\u0001VDM";
      b[46] = "<j#K^c{:5\r/hhx-\u0012CZ:?qE\u0017\r9?5\u0007\u0016gcoq\u0013/1b|)\u000f\u0017rwe?u\u0013pcuq\u0014Udc4MIRkt8,\u000fFk5\u0004q\bI|9e7\u001cI=\u00059?\u001aAju{}\n\u0011\r;f&\u0018Qm{y,\u000b/2ho.JWmya|u\u001fd5h7\u000fOta}MEO4xf2\rB<g\u0004";
      b[47] = "C\u001d\u0018x\u001fF\u0004M\u000e>nM\u0017\u000f\u0016!\u0002\u007fEHJwV(\u0016\n\u0010#\u0002B\u0015\u001d\u000e)nE\u001b\u000fN _WK\u0014\u001dFR\u0013\u0002\u0001O,\bCF\u0015vy\u0003C\u0019L\u000e&\u0012MKsJ;\bYF\u0012\f/\b\u0018zO\u000b \u001f\u0014\u001b\t\u001f ^(F\u000e\u00107RI\u0000\u001a\u0010vnFC\u0002\u0006:\u0005BB\u0011OFRU\u001c\u0002J'\u0014A\u001cCv(_X\u001fC\u0016,\n\u0010\u0006sF&WU\u0018\f\u000e+_Jz";
      b[48] = "'hMs\u0007\u001eoyQ!=Ӟ\u0016=JxL\u0018w{^x\r";
      b[49] = "\u0011KP1\u000f\u0013DRE\u0001Ǹ)\u001bKAl\u000e\u0013SZ]>";
      b[50] = "qR*t{k6\u0002<2\n`%@$-fRw\u0007xu:\u0005t\u0007<83o.Wx,\nl*\u0004|8dk7D(Jcgp\u00046$dz0PD 7<u[(2r:3</!5<p@&!a\u007fHP| i9p\u0005+q1\u0005tA\";6d2U\"z\n95Z5vk\u007f!ZtJ6x.Mx+pl.\fDvwc9\u0000%0ccx<t*3x*C<';gH";
      b[51] = ":N\u0016\r+O}\u001e\u0000KZDn\\\u0018T6v<\u001bD\u0003d!?\u001b\u0000AcKeKDUZGc\u001e\u0016J1D~\u001a\u00193jA:]\u001aL\"L2Bx";
      b[52] = "#;|\u0003\u0014MdkjEeFw)rZ\tt%n.\rY#&njO\\I|>.[e\u001cw>q\u0002\u001dCf0#=\u0002\u001e**#\u0003\\\u001c{'\u0012T\u0007\u001b\"'|S\u001a[vU{_]\u001bh;|B\u001dO\u001a<p\u0005]Qt;mE\t#&(tLYB`<t\re\u001fg3c\u0001\u0004Ys3\"=Y^|$.\\\u001fJ|e\u0012\r\u0005\u001ag7mE\b\u0012xU";
      b[53] = "!O\u001c\f]Af\u001f\nJ,Ju]\u0012U@x'\u001aN\u0002\u001c/$\u001a\n@\u0015E~JNT,@c^IL@\u0011zA\u00132LTj\u0011B\u0002VP Sr\u0002L\u0016eC\rJA\u001ez!";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4]);
            b[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = b(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     b[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals("java.lang.Object")) {
               StringBuffer var19 = new StringBuffer();
               var19.append("NoSuchFieldException in ").append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b(1474893339794940L, 0L);
            }
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = b(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         int var11 = -1;
         int var12 = var9;

         do {
            var11++;
            var12++;
         } while ((var12 = var6.indexOf(8, var12)) > -1);

         int var13;
         Class[] var14 = new Class[var13 = var11 - 1];
         Class var15 = null;
         var12 = var9 + 1;

         for (int var16 = 0; var16 < var11; var16++) {
            int var17 = var6.indexOf(8, var12);
            var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = a(var23, var10, var15, var13, var14);
            if (var26 != null) {
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(1474893339794940L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = b(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     b[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals("java.lang.Object")) {
               StringBuffer var28 = new StringBuffer();
               var28.append("NoSuchMethodException in ").append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append(", ");
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(1474893339794940L, 0L);
            }
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 162 && var8 != 186 && var8 != 'l' && var8 != 'W') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'I') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 208) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 162) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 186) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'l') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append(" : ")
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : " null "))
            .append(" : ")
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/render/C_309D98" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
