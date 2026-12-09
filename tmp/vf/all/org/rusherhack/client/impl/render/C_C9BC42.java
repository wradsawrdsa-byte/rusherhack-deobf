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
import net.minecraft.class_11661;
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

public final class C_C9BC42 extends class_11661 {
   private int Ӳ;
   private final class_11661 Ȟ;
   private static final long a = C_D10D50.a(-5975123915644029633L, -5377491104518898778L, MethodHandles.lookup().lookupClass()).a(257488278532268L);
   private static final Object[] b = new Object[63];
   private static final String[] c = new String[63];

   public void method_73483(class_4587 param1, class_1921 param2, class_11660 param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_C9BC42.a J
      // 03: ldc2_w 111683136540660
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w -8767730305841171092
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
      // 1b: bipush 5
      // 1c: bipush 3
      // 1d: ishr
      // 1e: bipush 1
      // 1f: dup
      // 20: pop2
      // 21: invokespecial net/minecraft/class_11661.method_73531 (I)Lnet/minecraft/class_11788;
      // 24: aload 1
      // 25: aload 2
      // 26: aload 0
      // 27: ldc2_w -8766310036560890264
      // 2a: lload 4
      // 2c: pop2
      // 2d: pop2
      // 2e: checkcast net/minecraft/class_11659$class_11660
      // 31: checkcast net/minecraft/class_1921
      // 34: checkcast net/minecraft/class_4587
      // 37: invokevirtual net/minecraft/class_11788.method_73483 (Lnet/minecraft/class_4587;Lnet/minecraft/class_1921;Lnet/minecraft/class_11659$class_11660;)V
      // 3a: ldc2_w -8766417840253584717
      // 3d: lload 4
      // 3f: pop2
      // 40: pop2
      // 41: getfield org/rusherhack/client/impl/render/C_C9BC42.Ȟ Lnet/minecraft/class_11661;
      // 44: aload 6
      // 46: ifnull 79
      // 49: ifnull 8f
      // 4c: goto 5d
      // 4f: ldc2_w -8766654843069514126
      // 52: lload 4
      // 54: pop2
      // 55: pop2
      // 56: checkcast net/minecraft/class_151
      // 59: invokestatic org/rusherhack/client/impl/render/C_C9BC42.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5c: athrow
      // 5d: aload 3
      // 5e: ldc2_w -8766417840253584717
      // 61: lload 4
      // 63: pop2
      // 64: pop2
      // 65: getfield org/rusherhack/client/impl/render/C_C9BC42.Ȟ Lnet/minecraft/class_11661;
      // 68: goto 79
      // 6b: ldc2_w -8766654843069514126
      // 6e: lload 4
      // 70: pop2
      // 71: pop2
      // 72: checkcast net/minecraft/class_151
      // 75: invokestatic org/rusherhack/client/impl/render/C_C9BC42.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 78: athrow
      // 79: aload 1
      // 7a: aload 2
      // 7b: aload 0
      // 7c: ldc2_w -8766506307135039818
      // 7f: lload 4
      // 81: pop2
      // 82: pop2
      // 83: checkcast net/minecraft/class_11659$class_11660
      // 86: checkcast net/minecraft/class_1921
      // 89: checkcast net/minecraft/class_4587
      // 8c: invokevirtual net/minecraft/class_11661.method_73483 (Lnet/minecraft/class_4587;Lnet/minecraft/class_1921;Lnet/minecraft/class_11659$class_11660;)V
      // 8f: return
   }

   public void method_73481(class_4587 param1, class_2680 param2, int param3, int param4, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_C9BC42.a J
      // 03: ldc2_w 24287690500818
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w -2056825374508281782
      // 0c: lload 6
      // 0e: invokedynamic æ (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 8
      // 15: aload 0
      // 16: iload 4
      // 18: istore 0
      // 19: astore 4
      // 1b: aload 4
      // 1d: dup
      // 1e: bipush 2
      // 1f: bipush 5
      // 20: iand
      // 21: bipush 1
      // 22: dup
      // 23: pop2
      // 24: invokespecial net/minecraft/class_11661.method_73531 (I)Lnet/minecraft/class_11788;
      // 27: aload 1
      // 28: aload 2
      // 29: iload 3
      // 2a: iload 0
      // 2b: aload 4
      // 2d: ldc2_w -2056697348868017352
      // 30: lload 6
      // 32: invokedynamic ú (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: ldc2_w -2056646024472838358
      // 3a: lload 6
      // 3c: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIIJJ)V bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: ldc2_w -2057829546684719211
      // 44: lload 6
      // 46: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_11661; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: aload 8
      // 4d: ifnull 7b
      // 50: ifnull 8b
      // 53: goto 61
      // 56: ldc2_w -2057891748626670764
      // 59: lload 6
      // 5b: invokedynamic æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: aload 4
      // 63: ldc2_w -2057829546684719211
      // 66: lload 6
      // 68: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_11661; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: goto 7b
      // 70: ldc2_w -2057891748626670764
      // 73: lload 6
      // 75: invokedynamic æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: aload 1
      // 7c: aload 2
      // 7d: iload 3
      // 7e: iload 0
      // 7f: iload 5
      // 81: ldc2_w -2057151329381845888
      // 84: lload 6
      // 86: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIIJJ)V bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: return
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
      // 00: getstatic org/rusherhack/client/impl/render/C_C9BC42.a J
      // 03: ldc2_w 79732085172930
      // 06: lxor
      // 07: lstore 10
      // 09: ldc2_w -2061260311979388838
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
      // 1e: bipush 3
      // 1f: bipush 2
      // 20: ishr
      // 21: bipush 1
      // 22: dup
      // 23: pop2
      // 24: invokespecial net/minecraft/class_11661.method_73531 (I)Lnet/minecraft/class_11788;
      // 27: aload 1
      // 28: aload 2
      // 29: iload 3
      // 2a: iload 4
      // 2c: aload 9
      // 2e: ldc2_w -2061106862517062872
      // 31: lload 10
      // 33: pop2
      // 34: pop2
      // 35: getfield org/rusherhack/client/impl/render/C_C9BC42.Ӳ I
      // 38: aload 6
      // 3a: aload 7
      // 3c: aload 8
      // 3e: aload 0
      // 3f: ldc2_w -2062203812570394317
      // 42: lload 10
      // 44: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: ldc2_w -2062296249209790587
      // 4c: lload 10
      // 4e: pop2
      // 4f: pop2
      // 50: getfield org/rusherhack/client/impl/render/C_C9BC42.Ȟ Lnet/minecraft/class_11661;
      // 53: aload 12
      // 55: ifnull 89
      // 58: ifnull a1
      // 5b: goto 6c
      // 5e: ldc2_w -2062445454275028156
      // 61: lload 10
      // 63: pop2
      // 64: pop2
      // 65: checkcast net/minecraft/class_151
      // 68: invokestatic org/rusherhack/client/impl/render/C_C9BC42.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6b: athrow
      // 6c: aload 9
      // 6e: ldc2_w -2062296249209790587
      // 71: lload 10
      // 73: pop2
      // 74: pop2
      // 75: getfield org/rusherhack/client/impl/render/C_C9BC42.Ȟ Lnet/minecraft/class_11661;
      // 78: goto 89
      // 7b: ldc2_w -2062445454275028156
      // 7e: lload 10
      // 80: pop2
      // 81: pop2
      // 82: checkcast net/minecraft/class_151
      // 85: invokestatic org/rusherhack/client/impl/render/C_C9BC42.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 88: athrow
      // 89: aload 1
      // 8a: aload 2
      // 8b: iload 3
      // 8c: iload 4
      // 8e: iload 5
      // 90: aload 6
      // 92: aload 7
      // 94: aload 8
      // 96: aload 0
      // 97: ldc2_w -2060653268580631005
      // 9a: lload 10
      // 9c: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: return
   }

   public class_11788 method_73531(int var1) {
      long var2 = a ^ 38094985112179L;
      int var5 = var1;
      C_C9BC42 var6 = this;

      C_309D98 var7;
      C_309D98 var8;
      C_C9BC42 var10002;
      class_11788 var10003;
      class_11788 var10004;
      label17: {
         try {
            var7 = new C_309D98;
            var8 = var7;
            var10003 = var6.method_73531(var5);
            var10002 = var6;
            long var10005 = -2031076851536240844L;
            if (var6.Ȟ != null) {
               var10005 = -2031076851536240844L;
               long var10006 = -2029465064461173194L;
               var10004 = var6.Ȟ.method_73531(var5);
               break label17;
            }
         } catch (class_151 var4) {
            long var10001 = -2030610059372635147L;
            throw a(var4);
         }

         var10004 = null;
      }

      var8./* $VF: Unable to resugar constructor */<init>(var10002, var10003, var10004);
      return var7;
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
      // 00: getstatic org/rusherhack/client/impl/render/C_C9BC42.a J
      // 03: ldc2_w 51751288649449
      // 06: lxor
      // 07: lstore 12
      // 09: ldc2_w -49670164896314255
      // 0c: lload 12
      // 0e: invokedynamic æ (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 14
      // 15: aload 0
      // 16: iload 9
      // 18: istore 0
      // 19: astore 9
      // 1b: aload 9
      // 1d: dup
      // 1e: bipush 2
      // 1f: bipush 5
      // 20: iand
      // 21: bipush 1
      // 22: dup
      // 23: pop2
      // 24: invokespecial net/minecraft/class_11661.method_73531 (I)Lnet/minecraft/class_11788;
      // 27: aload 1
      // 28: aload 2
      // 29: aload 3
      // 2a: iload 4
      // 2c: iload 5
      // 2e: aload 6
      // 30: iload 7
      // 32: iload 8
      // 34: iload 0
      // 35: aconst_null
      // 36: aload 9
      // 38: ldc2_w -50069904837251325
      // 3b: lload 12
      // 3d: invokedynamic ú (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: ldc2_w -50282403071909672
      // 45: lload 12
      // 47: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IILjava/lang/Object;ZZILjava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: ldc2_w -51184560866933842
      // 4f: lload 12
      // 51: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_11661; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: aload 14
      // 58: ifnull 86
      // 5b: ifnull a2
      // 5e: goto 6c
      // 61: ldc2_w -50701383566801041
      // 64: lload 12
      // 66: invokedynamic æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: aload 9
      // 6e: ldc2_w -51184560866933842
      // 71: lload 12
      // 73: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_11661; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: goto 86
      // 7b: ldc2_w -50701383566801041
      // 7e: lload 12
      // 80: invokedynamic æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: athrow
      // 86: aload 1
      // 87: aload 2
      // 88: aload 3
      // 89: iload 4
      // 8b: iload 5
      // 8d: aload 6
      // 8f: iload 7
      // 91: iload 8
      // 93: iload 0
      // 94: aload 10
      // 96: iload 11
      // 98: ldc2_w -51534555259824207
      // 9b: lload 12
      // 9d: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IILjava/lang/Object;ZZILjava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: return
   }

   public void Ӕ(int var1) {
      long var2 = a ^ 93361128955537L;
      long var10002 = -7550735198003099781L;
      this.Ӳ = var1;
   }

   public void method_73488(class_4587 param1, class_10017 param2, Quaternionf param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_C9BC42.a J
      // 03: ldc2_w 7809883372849
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 3789674858868393897
      // 0c: lload 4
      // 0e: invokedynamic æ (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 6
      // 15: aload 0
      // 16: aload 3
      // 17: astore 0
      // 18: astore 3
      // 19: aload 3
      // 1a: ldc2_w 3788107702458452086
      // 1d: lload 4
      // 1f: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_11661; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: aload 6
      // 26: ifnull 53
      // 29: ifnull 60
      // 2c: goto 3a
      // 2f: ldc2_w 3788643664895315127
      // 32: lload 4
      // 34: invokedynamic æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 3
      // 3b: ldc2_w 3788107702458452086
      // 3e: lload 4
      // 40: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_11661; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: goto 53
      // 48: ldc2_w 3788643664895315127
      // 4b: lload 4
      // 4d: invokedynamic æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: aload 1
      // 54: aload 2
      // 55: aload 0
      // 56: ldc2_w 3788996824545457522
      // 59: lload 4
      // 5b: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: return
   }

   public void method_74315(class_11947 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_C9BC42.a J
      // 03: ldc2_w 88777943907262
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -5613465832995045082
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
      // 18: ldc2_w -5612232499483078919
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/impl/render/C_C9BC42.Ȟ Lnet/minecraft/class_11661;
      // 21: aload 4
      // 23: ifnull 53
      // 26: ifnull 60
      // 29: goto 39
      // 2c: ldc2_w -5612434068831270344
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: checkcast net/minecraft/class_151
      // 35: invokestatic org/rusherhack/client/impl/render/C_C9BC42.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38: athrow
      // 39: aload 1
      // 3a: ldc2_w -5612232499483078919
      // 3d: lload 2
      // 3e: pop2
      // 3f: pop2
      // 40: getfield org/rusherhack/client/impl/render/C_C9BC42.Ȟ Lnet/minecraft/class_11661;
      // 43: goto 53
      // 46: ldc2_w -5612434068831270344
      // 49: lload 2
      // 4a: pop2
      // 4b: pop2
      // 4c: checkcast net/minecraft/class_151
      // 4f: invokestatic org/rusherhack/client/impl/render/C_C9BC42.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 52: athrow
      // 53: aload 0
      // 54: ldc2_w -5612537723658112080
      // 57: lload 2
      // 58: pop2
      // 59: pop2
      // 5a: checkcast net/minecraft/class_11659$class_11947
      // 5d: invokevirtual net/minecraft/class_11661.method_74315 (Lnet/minecraft/class_11659$class_11947;)V
      // 60: return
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
      // 00: getstatic org/rusherhack/client/impl/render/C_C9BC42.a J
      // 03: ldc2_w 31593039256035
      // 06: lxor
      // 07: lstore 11
      // 09: ldc2_w 1172548427442512763
      // 0c: lload 11
      // 0e: invokedynamic æ (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 13
      // 15: aload 0
      // 16: iload 10
      // 18: istore 0
      // 19: astore 10
      // 1b: aload 10
      // 1d: ldc2_w 1170958181737049252
      // 20: lload 11
      // 22: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_11661; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: aload 13
      // 29: ifnull 57
      // 2c: ifnull 71
      // 2f: goto 3d
      // 32: ldc2_w 1171477922086496357
      // 35: lload 11
      // 37: invokedynamic æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 10
      // 3f: ldc2_w 1170958181737049252
      // 42: lload 11
      // 44: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_11661; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: goto 57
      // 4c: ldc2_w 1171477922086496357
      // 4f: lload 11
      // 51: invokedynamic æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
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
      // 67: ldc2_w 1172366914869255031
      // 6a: lload 11
      // 6c: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;FFLjava/lang/Object;ZLjava/lang/Object;IIIIJJ)V bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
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
      // 00: getstatic org/rusherhack/client/impl/render/C_C9BC42.a J
      // 03: ldc2_w 69656938791472
      // 06: lxor
      // 07: lstore 10
      // 09: ldc2_w 835023506655770792
      // 0c: lload 10
      // 0e: invokedynamic æ (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 12
      // 15: aload 0
      // 16: aload 9
      // 18: astore 0
      // 19: astore 9
      // 1b: aload 9
      // 1d: ldc2_w 834071527932573559
      // 20: lload 10
      // 22: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_11661; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: aload 12
      // 29: ifnull 57
      // 2c: ifnull 6d
      // 2f: goto 3d
      // 32: ldc2_w 833956579628528566
      // 35: lload 10
      // 37: invokedynamic æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 9
      // 3f: ldc2_w 834071527932573559
      // 42: lload 10
      // 44: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_11661; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: goto 57
      // 4c: ldc2_w 833956579628528566
      // 4f: lload 10
      // 51: invokedynamic æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: athrow
      // 57: aload 1
      // 58: aload 2
      // 59: iload 3
      // 5a: aload 4
      // 5c: iload 5
      // 5e: iload 6
      // 60: dload 7
      // 62: aload 0
      // 63: ldc2_w 833908329901753029
      // 66: lload 10
      // 68: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;ZIDLjava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: return
   }

   public void method_72953() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_C9BC42.a J
      // 03: ldc2_w 122319572294437
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1334130991612125629
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/render/C_A57604.Ԑ ()Ljava/lang/String;
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnull 57
      // 17: ldc2_w 1334868445166055010
      // 1a: lload 1
      // 1b: pop2
      // 1c: pop2
      // 1d: getfield org/rusherhack/client/impl/render/C_C9BC42.Ȟ Lnet/minecraft/class_11661;
      // 20: ifnull 56
      // 23: goto 33
      // 26: ldc2_w 1335211129960114851
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/impl/render/C_C9BC42.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: ldc2_w 1334868445166055010
      // 37: lload 1
      // 38: pop2
      // 39: pop2
      // 3a: getfield org/rusherhack/client/impl/render/C_C9BC42.Ȟ Lnet/minecraft/class_11661;
      // 3d: ldc2_w 1333864883407571081
      // 40: lload 1
      // 41: pop2
      // 42: pop2
      // 43: invokevirtual net/minecraft/class_11661.method_72953 ()V
      // 46: goto 56
      // 49: ldc2_w 1335211129960114851
      // 4c: lload 1
      // 4d: pop2
      // 4e: pop2
      // 4f: checkcast net/minecraft/class_151
      // 52: invokestatic org/rusherhack/client/impl/render/C_C9BC42.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 55: athrow
      // 56: aload 0
      // 57: invokespecial net/minecraft/class_11661.method_72953 ()V
      // 5a: return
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
      // 00: getstatic org/rusherhack/client/impl/render/C_C9BC42.a J
      // 03: ldc2_w 281560186435
      // 06: lxor
      // 07: lstore 11
      // 09: ldc2_w -5195563598120893221
      // 0c: lload 11
      // 0e: invokedynamic æ (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 13
      // 15: aload 0
      // 16: aload 8
      // 18: astore 0
      // 19: astore 8
      // 1b: aload 8
      // 1d: dup
      // 1e: bipush 5
      // 1f: bipush 3
      // 20: ishr
      // 21: bipush 1
      // 22: dup
      // 23: pop2
      // 24: invokespecial net/minecraft/class_11661.method_73531 (I)Lnet/minecraft/class_11788;
      // 27: aload 1
      // 28: aload 2
      // 29: aload 3
      // 2a: aload 4
      // 2c: iload 5
      // 2e: iload 6
      // 30: iload 7
      // 32: aload 0
      // 33: aload 8
      // 35: ldc2_w -5195971998955952215
      // 38: lload 11
      // 3a: invokedynamic ú (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: aconst_null
      // 40: ldc2_w -5196471308417078805
      // 43: lload 11
      // 45: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIILjava/lang/Object;ILjava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: ldc2_w -5197144377294812412
      // 4d: lload 11
      // 4f: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_11661; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: aload 13
      // 56: ifnull 84
      // 59: ifnull 9e
      // 5c: goto 6a
      // 5f: ldc2_w -5196608556425080891
      // 62: lload 11
      // 64: invokedynamic æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: athrow
      // 6a: aload 8
      // 6c: ldc2_w -5197144377294812412
      // 6f: lload 11
      // 71: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_11661; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: goto 84
      // 79: ldc2_w -5196608556425080891
      // 7c: lload 11
      // 7e: invokedynamic æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: aload 1
      // 85: aload 2
      // 86: aload 3
      // 87: aload 4
      // 89: iload 5
      // 8b: iload 6
      // 8d: iload 7
      // 8f: aload 0
      // 90: iload 9
      // 92: aload 10
      // 94: ldc2_w -5195652122007166321
      // 97: lload 11
      // 99: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIILjava/lang/Object;ILjava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e: return
   }

   public void method_73485(class_4587 param1, class_11791 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_C9BC42.a J
      // 03: ldc2_w 32361204510526
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -6442193381549419098
      // 0b: lload 3
      // 0c: invokedynamic æ (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: aload 0
      // 14: aload 2
      // 15: astore 0
      // 16: astore 2
      // 17: aload 2
      // 18: dup
      // 19: bipush 3
      // 1a: bipush 4
      // 1b: iand
      // 1c: bipush 1
      // 1d: dup
      // 1e: pop2
      // 1f: invokespecial net/minecraft/class_11661.method_73531 (I)Lnet/minecraft/class_11788;
      // 22: aload 1
      // 23: aload 0
      // 24: ldc2_w -6440375862216545622
      // 27: lload 3
      // 28: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: ldc2_w -6440968156591777159
      // 30: lload 3
      // 31: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_11661; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: aload 5
      // 38: ifnull 62
      // 3b: ifnull 6d
      // 3e: goto 4b
      // 41: ldc2_w -6441012628745281864
      // 44: lload 3
      // 45: invokedynamic æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: aload 2
      // 4c: ldc2_w -6440968156591777159
      // 4f: lload 3
      // 50: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_11661; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: goto 62
      // 58: ldc2_w -6441012628745281864
      // 5b: lload 3
      // 5c: invokedynamic æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: aload 1
      // 63: aload 0
      // 64: ldc2_w -6441339571755444592
      // 67: lload 3
      // 68: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d: return
   }

   public void method_73486(class_4587 param1, class_10018 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_C9BC42.a J
      // 03: ldc2_w 137661169601857
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -4258194002951817255
      // 0b: lload 3
      // 0c: invokedynamic æ (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: aload 0
      // 14: aload 2
      // 15: astore 0
      // 16: astore 2
      // 17: aload 2
      // 18: ldc2_w -4259712781529712634
      // 1b: lload 3
      // 1c: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_11661; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: aload 5
      // 23: ifnull 4d
      // 26: ifnull 58
      // 29: goto 36
      // 2c: ldc2_w -4259405246787126073
      // 2f: lload 3
      // 30: invokedynamic æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 2
      // 37: ldc2_w -4259712781529712634
      // 3a: lload 3
      // 3b: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_11661; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: goto 4d
      // 43: ldc2_w -4259405246787126073
      // 46: lload 3
      // 47: invokedynamic æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: aload 1
      // 4e: aload 0
      // 4f: ldc2_w -4259532554296534790
      // 52: lload 3
      // 53: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: return
   }

   public void method_73479(class_4587 param1, float param2, List<class_11680> param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_C9BC42.a J
      // 03: ldc2_w 99797563714924
      // 06: lxor
      // 07: lstore 4
      // 09: ldc2_w 7262895444698798068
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
      // 1a: ldc2_w 7264115137746982955
      // 1d: lload 4
      // 1f: pop2
      // 20: pop2
      // 21: getfield org/rusherhack/client/impl/render/C_C9BC42.Ȟ Lnet/minecraft/class_11661;
      // 24: aload 6
      // 26: ifnull 59
      // 29: ifnull 6c
      // 2c: goto 3d
      // 2f: ldc2_w 7263930778501373162
      // 32: lload 4
      // 34: pop2
      // 35: pop2
      // 36: checkcast net/minecraft/class_151
      // 39: invokestatic org/rusherhack/client/impl/render/C_C9BC42.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c: athrow
      // 3d: aload 3
      // 3e: ldc2_w 7264115137746982955
      // 41: lload 4
      // 43: pop2
      // 44: pop2
      // 45: getfield org/rusherhack/client/impl/render/C_C9BC42.Ȟ Lnet/minecraft/class_11661;
      // 48: goto 59
      // 4b: ldc2_w 7263930778501373162
      // 4e: lload 4
      // 50: pop2
      // 51: pop2
      // 52: checkcast net/minecraft/class_151
      // 55: invokestatic org/rusherhack/client/impl/render/C_C9BC42.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 58: athrow
      // 59: aload 1
      // 5a: fload 2
      // 5b: aload 0
      // 5c: ldc2_w 7262450648497463492
      // 5f: lload 4
      // 61: pop2
      // 62: pop2
      // 63: checkcast java/util/List
      // 66: checkcast net/minecraft/class_4587
      // 69: invokevirtual net/minecraft/class_11661.method_73479 (Lnet/minecraft/class_4587;FLjava/util/List;)V
      // 6c: return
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
      // 00: getstatic org/rusherhack/client/impl/render/C_C9BC42.a J
      // 03: ldc2_w 117153050984677
      // 06: lxor
      // 07: lstore 10
      // 09: ldc2_w -3944083852192138627
      // 0c: lload 10
      // 0e: invokedynamic æ (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 12
      // 15: aload 0
      // 16: iload 8
      // 18: istore 0
      // 19: astore 8
      // 1b: aload 8
      // 1d: dup
      // 1e: bipush 3
      // 1f: bipush 3
      // 20: ixor
      // 21: bipush 1
      // 22: dup
      // 23: pop2
      // 24: invokespecial net/minecraft/class_11661.method_73531 (I)Lnet/minecraft/class_11788;
      // 27: aload 1
      // 28: aload 2
      // 29: aload 3
      // 2a: fload 4
      // 2c: fload 5
      // 2e: fload 6
      // 30: iload 7
      // 32: iload 0
      // 33: aload 8
      // 35: ldc2_w -3944493350560933617
      // 38: lload 10
      // 3a: invokedynamic ú (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: ldc2_w -3944897822827197993
      // 42: lload 10
      // 44: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;FFFIIIJJ)V bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: ldc2_w -3943356172700289630
      // 4c: lload 10
      // 4e: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_11661; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: aload 12
      // 55: ifnull 83
      // 58: ifnull 9b
      // 5b: goto 69
      // 5e: ldc2_w -3943012792299064989
      // 61: lload 10
      // 63: invokedynamic æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: aload 8
      // 6b: ldc2_w -3943356172700289630
      // 6e: lload 10
      // 70: invokedynamic ú (Ljava/lang/Object;JJ)Lnet/minecraft/class_11661; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: goto 83
      // 78: ldc2_w -3943012792299064989
      // 7b: lload 10
      // 7d: invokedynamic æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: athrow
      // 83: aload 1
      // 84: aload 2
      // 85: aload 3
      // 86: fload 4
      // 88: fload 5
      // 8a: fload 6
      // 8c: iload 7
      // 8e: iload 0
      // 8f: iload 9
      // 91: ldc2_w -3944712738186760701
      // 94: lload 10
      // 96: invokedynamic Â (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;FFFIIIJJ)V bsm=org/rusherhack/client/impl/render/C_C9BC42.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: return
   }

   public C_C9BC42(class_11661 var1) {
      long var2 = a ^ 86232455786079L;
      int var10003 = 3 & 4;
      super();
      boolean var10005 = true;
      long var10004 = -1731496810709190731L;
      this.Ӳ = var10003;
      this.Ȟ = var1;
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
               case 0 -> 17;
               case 1 -> 10;
               case 2 -> 16;
               case 3 -> 0;
               case 4 -> 46;
               case 5 -> 18;
               case 6 -> 33;
               case 7 -> 13;
               case 8 -> 57;
               case 9 -> 41;
               case 10 -> 25;
               case 11 -> 14;
               case 12 -> 40;
               case 13 -> 2;
               case 14 -> 55;
               case 15 -> 26;
               case 16 -> 9;
               case 17 -> 36;
               case 18 -> 1;
               case 19 -> 7;
               case 20 -> 45;
               case 21 -> 37;
               case 22 -> 20;
               case 23 -> 58;
               case 24 -> 29;
               case 25 -> 4;
               case 26 -> 52;
               case 27 -> 42;
               case 28 -> 62;
               case 29 -> 43;
               case 30 -> 6;
               case 31 -> 5;
               case 32 -> 15;
               case 33 -> 21;
               case 34 -> 53;
               case 35 -> 12;
               case 36 -> 22;
               case 37 -> 44;
               case 38 -> 11;
               case 39 -> 28;
               case 40 -> 23;
               case 41 -> 34;
               case 42 -> 63;
               case 43 -> 54;
               case 44 -> 48;
               case 45 -> 24;
               case 46 -> 39;
               case 47 -> 49;
               case 48 -> 47;
               case 49 -> 8;
               case 50 -> 51;
               case 51 -> 27;
               case 52 -> 50;
               case 53 -> 56;
               case 54 -> 35;
               case 55 -> 38;
               case 56 -> 3;
               case 57 -> 60;
               case 58 -> 31;
               case 59 -> 61;
               case 60 -> 30;
               case 61 -> 19;
               case 62 -> 32;
               default -> 59;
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
      b[0] = "C\u0012U+fuC\u0012BwjzYYBijo^(\u00104<$\u0015";
      b[1] = "/\\)\u001e\u001c6/\\>B\u001095\u0017>\\\u0010,2fk\u0003A";
      b[2] = "\u0011\u0019]b\u0016o\u0011\u0019J>\u001a`\u000bRJ \u001au\f#\u001dyC1";
      b[3] = "-Jx~_'-Jo\"S(7\u0001o<S=0p=i\u0000\u007f";
      b[4] = int.class;
      c[4] = "java/lang/Integer";
      b[5] = "\u0019]\u001bJO:\u0019]\f\u0016C5\u0003\u0016\f\bC \u0004g^T\u0017k";
      b[6] = boolean.class;
      c[6] = "java/lang/Boolean";
      b[7] = "\u0005/o#0;\u0005/x\u007f<4\u001fdxa<!\u0018\u0015*<kjXnxa<!\u0018\u0015*<jkY";
      b[8] = void.class;
      c[8] = "java/lang/Void";
      b[9] = "r\u0018\u0013rG\fr\u0018\u0004.K\u0003hS\u00040K\u0016o\"Vm\u001cS-";
      b[10] = "@71w[6\\-3+A\"L.x:E*J+\"w@._)x+L-K $wĀ";
      b[11] = "G]3Jc@LR\"\u0005\u001eX_U+L";
      b[12] = "\u0005[>\u0016\bP\u0019A<J\u0012D\tBw[\u0016L\u000fG-\u0016\u0013H\u001aEwJ\u001fK\u000eL+\u0016А";
      b[13] = "O]\u0002<rFO]\u0015`~IU\u0016\u0015~~\\RgG'.";
      b[14] = "t)<8\u0019@t)+d\u0015Onb+z\u0015Zi\u0013{.C\u0010";
      b[15] = "\u0019[\u001b-_[\u0012T\nb>U\u0019_\u000e8";
      b[16] = "Y\u0012T\u0005Y Y\u0012CYU/CYCGU:D(\u0011\u001a\u0002|\u000eSCGU:D(\u0011\u001a\r}\u0000";
      b[17] = "\u00198yI}{\u00198n\u0015qt\u0003sn\u000bqa\u0004\u0002<V&'Nyn\u000bqa\u0004\u0002<V&$G";
      b[18] = "\u000526k&k\u00052!7*d\u001fy!)*q\u0018\bst|;Z";
      b[19] = "zo\u00178\u0007Wzo\u0000d\u000bX`$\u0000z\u000bMgUR&Z\u000f#.\u0000z\u000bMgUR&Z\u000f,";
      b[20] = "sb9\u001a|\u0015sb.Fp\u001ai).Xp\u000fnX\u007f\u0002)L";
      b[21] = "Oh4cj\u001dOh#?f\u0012U##!f\u0007RRq}7E\u0016";
      b[22] = "EMXX\u0002IGS\u0011'\u001dG^ZM\u0018\u0001IDY";
      b[23] = "4\u0011H\u00130g4\u0011_O<h.Z_Q<})+\u0004\fl";
      b[24] = "L\b";
      b[25] = "2:,5N\f,26z,\u0010+/";
      b[26] = "I9\u001f-C'I9\bqO(Sr\boO=T\u0003Z3\u001az\u0013x\boO=T\u0003Z3\u001az\u0012";
      b[27] = "=\u0010";
      b[28] = "\t3a0H5\t3vlD:\u0013xvrD/\u0014\t$.\u001dk";
      b[29] = float.class;
      c[29] = "java/lang/Float";
      b[30] = "$u\u001b^/\n$u\f\u0002#\u0005>>\f\u001c#\u00109OZDzR";
      b[31] = "gT)\u0019P5gT>E\\:}\u001f>[\\/znn\u0005\nxj]<DN\u0003?\u0005l\u0002";
      b[32] = "UA\u0003\u0012TPUA\u0014NX_O\n\u0014PXJH{E\b\n";
      b[33] = "LL-rtGLL:.xHV\u0007:0x]Qvki/\u001f";
      b[34] = double.class;
      c[34] = "java/lang/Double";
      b[35] = "!BF\u0012~W!BQNrX;\tQPrM<x\u0003\u000e#\tz";
      b[36] = "\u0003\u001d\u0010?mZT\u0007\u001fEjNO\u001eF)X\u001c\bB\u0011x\u000f\u001aVAC81HN\u001d\u001bEdYH\u0017C'4NSO!{?\u001d\\\u001aX*\u007fDV~";
      b[37] = "LeL\u0010Y\u0006\u001b\u007fCj^\u0012\u0000f\u001a\u0006l@G:LR;N\u0003?\u0012\u001b\u0003\u001d\u001ak\u001bjR\u000e\u001d<C\u0006\u0001\u000e\f8}S^@\u001e{C\u0001F\u001cF\u0006G\u0001\u0007\u0003\u0016kC\u0006B\u0012|=\u0010\u0018Z\u0011Mb\u001cR\\\u007fGk\u000f\u000bUN\u0018gE\r;D\u0011t\u001c\u0004\n\u001b\u001d>\u001aj\u0000\u001e\u0019:\u0007[J\u0015\u00139}QV\r\u001dhL\u000eZG\u001b\u0006@\u0003Q\u0005\u0002\u007fB\u0017JN|8MTT\u001b\u0005i\r\r^\u007f";
      b[38] = "\u0014K8\u0005\u000bpXO|\u0007v$GR'\u001c\u001a\u0016\u0015\u0015{KOA\u0013Kx\u0019\u000b\u007fAS$Av,G@-\u0017O{GS,{M,XO)J\u0012 \u0012IG@\u001b3K@v\u001f\u0017yM.|\u0016\u0004 D\u001f#\u001aN&*\u0010wE\u0019%SA7\u001c\u0013A";
      b[39] = "/\u001a\u007f\u001cGhc\u001e;\u001e:<|\u0003`\u0005V\u000e.D<S\u0006Yn\u001d9\u0006Q'u\u001b0b\u0003<.\u001d}\\Q$rE\u0000XQem\u0015m\\V |\u007f;\u000fH8\u007fNd\u0003\u0002>\u0011Dm\u0010[7 \u001baZ]Y*\u001ee^@h`\u0015o]:es\u001f?_E+`\u0018qb\u0006;q@=\u001dH(v\u000e\u0000YW+p\u00111\u0006[av\u007f=\u000bP#o\u0006?\u001fKh\u0011Dm\u0010[7 \u001baZ]Y/O>\r^ ~\u000fg\u0007:";
      b[40] = "'{zA\u001c5k\u007f>CaatbeX\rS&\">\u0006\\\u0004s{tE\u0011hv'{\u0002a:) j[\u0018kiy`?";
      b[41] = "N\u000bo+B+\u0002\u000f+)?\u007f\u001d\u0012p2SMOU,e\u0001\u001aI\u000b/7B$\u001b\u0013so?v\u0013\u001en5]jJ\u0012.U\u0001*N\u0001t,Pj\u0017\u000b\u0010";
      b[42] = "\u0002-9\u0014\u0017\u0014N)}\u0016j@Q4&\r\u0006r\u0003szZP%\u0005-y\b\u0017\u001bW5%Pj@_sv\t\u0001XD/|jQHN)([\u000eD\u0004/F\fW\u0018[t{\u000e\u001bJMHz\b\n\u001a\u000174\u001b\rT<s+\u0018\u000bK\r,'R\r%Z+#V\u001bD\u0005&%\u0007jBE\"7S\u001bX\u00030yjT\u0015\u0002'\"\u0013\u0005U[-F";
      b[43] = "\u0002BKVxyN\u001b\u001f@Bi2\u0013MO\"|[\u001b\u001b\fy\u0000\u0003M]P>i\u000b\u001b\u001e\u000bB";
      b[44] = "u73)b79ng?XɘEi?0&3t%;t$";
      b[45] = "\u0016%\u0010q\t|Z!Tst(E<\u000fh\u0018\u001a\u0017{S?OM\u0011%Pm\tsC=\f5twC|\u0013e\u0019sD9\u0002\u000f\u001f'E*\u0001wM}P+o1DsG$\u0016`\u0004*M@";
      b[46] = "\u0018XQm!nOB^\u0017&zT[\u0007{\u0014(\u0013\u0007P,C.M\u0004\u0002j}|UXZ\u0017y|\u0014G\nz}{QV`|)zBU\u0018.soC;^'}xLB\u000fg$r(";
      b[47] = "r`KS,J%zD)+^>c\u001dE\u0019\fy?J\u0011N\n'<\u0018TpX?`@)!Y(bG\u00191]zsz\u0012#A#mKM/\u000b%\u0003AD<R,2\u001eHvTB8\u0017[/]sg\u001b\u0011)3 >G\u0010?\\|~CKNS'zAO~Y.b\u0000)tX~\u007f\u0010Dp_;nzHsN)8@S'H+\u0003D\u0019p\\&z\u0015Y)VB";
      b[48] = "[e1U \u0004\u0017auW]P\b|.L1bZ;r\u001bm5\\eqI \u000b\u000e}-\u0011]X\u0003k*G,ZX0s+3K\u0006q$La\u0005\nlN\u0015m\u000b\nd7D-R\u0000\u0000";
      b[49] = "t\u0005#+o.#\u001f,Qh:8\u0006u=Zh\u007fZ#m\r(&_v:s3 V\u0012hhh&\u001b,:p4~f(:1+.\u000b,=t:D]\u007f#l9u\u0002sijW\u007f\u000b`0cf \u0007*6\rl%\u0003.+<&.\t-Q15$Y/.\u007f&#\u0017\u0012mo7{[m#|05f)<\u007f6*Wv050D[{;w)=Yo <W\u007f\u000b`0cf \u0007*6\ritX}5t84\u0001wQ";
      b[50] = "\u0005Sr^LPI\n&HvLXO{_\u001a~\n\b&\u0003O)\u000e^iY\u0018\u0018QR#_v\u0019V\u0002aZ\u000fNL\r\u001b";
      b[51] = "C]U\bc/\u000fY\u0011\n\u001e{\u0010DJ\u0011rIB\u0003\u0016F\"\u001eD]\u0015\u0014c \u0016EIL\u001e$\u0016\u0004V\u001cs \u0011AGv|~\u0011\u0006R\u001fzw\u0006]*\u0015\u007f}LX\u0016Kb%F8I\u0017}/\u001d\u0004\u0017\n%%}[K\u0015/~A\u0005VM%\u001eFUX\u0017p/\u0019Y\u0012\u0011\u001e%\u0010JK\u0018/z\u001c\u0000Mv%s\u000fYDGz\u007fE_*H. \u0012\\S\u0019ny\u00188";
      b[52] = "\u0006d5N\u000eJJ`qLs\u001eU}*W\u001f,\u0007:v\u000fB{\u0001duR\u000eES|)\ns\u0018Yb{POFD:q0\u0013\u001eA:,\u0000\u0019\u0017Y{J\u000eCEWe3_\u0003\u001c]\u0001";
      b[53] = "U;c,\t2\u0019?'.tf\u0006\"|5\u0018TTe bL\u0003R;#0\t=\u0000#\u007fhtl\u00014}oD|\u0005flROn\u0019?rc\u0010bS9\u001ci\u0019q\n0-6\u0015;\f^'?\u0006b\u0005ox3Ldk<!oMr\u0004`ak\u0016\u0003\u000b;ei\u00123\u00012}(t9\u0000b`8\u0019=\u0007'qR\u0015>\u00165'h\u000ej\u00107\u001clD=\u0004:e=\u0004d\u000e^";
      b[54] = "D;\u001b\u0006!\u0015\u0013!\u0014|&\u0001\b8M\u0010\u0014SOd\u001a@CU\u0011gH\u0001}\u0007\t;\u0010|y\u0007H$@\u0011}\u0000\r5*\u001e#\u0000J C\u0018*\u0017\u0011XI\u001d ]\u0014d\u0017\u0000xWt;K\u001fr\fHeVGxl\u00179IM#PI$\u0011GCW\u0019*K\u0012r\b\u0015`M|x\u0001\u00069DM'\rL?*G.\u001e\u00156\u001b\u0018\"T\u0013X\u0014L}\u0003\u0010!E\f$\tt";
      b[55] = "):u87Qe>1:J\u0005z#j!&7(d6vw`.:5$7^|\"i|J\u000bm$c$([z?;FtP)0n?%\u0010p:\n";
      b[56] = "\u001eNh\b\u0018*RJ,\ne~MWw\u0011\tL\u001f\u0010+IU\u001b\u0019N(\u0014\u0018%KVtLexAH&\u0016Y&\\\u0010,v\u0006zC\u001awJXg\u001b\u0010\u0017\u0012\ta]\u0017q\r\u0019k\u001f++\u0014\u0005$\u001dTe\u0007\u0002j OmK\u000b \u0011A+\u0016\u001f\u001b\u001bFe\u0017\u000b*DJ/\u0011e MYv\u0018T\u007fA\u0013pv^vRJyG\u0001z\u0018L\u0017M\biAE&\u0012\u0004#G+)F[tDRx\u0006\u0002~ ";
      b[57] = "`;\u00172Qg,?S0,33\"\b+@\u0001aeT}\u0014Vo!Q#]n<8\u0005*,?/?Rr@l/.VL\u00153a<\u0015rG+=dhvGj\"4\u0005r@/3^S!^70o\f-\u00141^e\u0005>M8o:\ttKVe3\u001a-Bg:?P+,m?;T6\u001d'41WL\u0017;,?\u0006}H7f9hqE<$ \u0011sQ'o^V|\u00129:'\u0007<K3^";
      b[58] = "@\u0004bx\t\u001aEG#69ի\u007f\u0001a%K\u0018\u0019Ro0Vs";
      b[59] = " \u007f\u000bgiwl{Oe\u0014#sf\u0014~x\u0011!!I\"-F%w\u0006xzwz{L~\u0014v}+\u000e{m!g$t";
      b[60] = "\t\txu!DEP,c\u001bӇ9R|azS\b\rp+|";
      b[61] = "536'nmb)9]iyy0`1[+>l7d\f-`oe 2\u007fx3=]ayk:kd6yx;\u0007fafd>69m,bP<0~ukac<4s\u0005kj/mz44fek\u0014;`92hmj `8\f";
      b[62] = "up?3}a9t{1\u00005&i *l\u0007t/qp;Pu%~\"d)$e'(\u0000";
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
               var12 = b(1112932596826698L, 0L);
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
               var23 = b(1112932596826698L, 0L);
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
               var23 = b(1112932596826698L, 0L);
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
         if (var8 != 250 && var8 != 'N' && var8 != 195 && var8 != 170) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 194) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 230) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 250) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'N') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 195) {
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
         throw new RuntimeException("org/rusherhack/client/impl/render/C_C9BC42" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
