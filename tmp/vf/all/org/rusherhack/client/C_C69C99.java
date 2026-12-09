package org.rusherhack.client;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Optional;
import java.util.function.Function;
import net.minecraft.class_1282;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_169;
import net.minecraft.class_173;
import net.minecraft.class_1799;
import net.minecraft.class_181;
import net.minecraft.class_1887;
import net.minecraft.class_1893;
import net.minecraft.class_243;
import net.minecraft.class_47;
import net.minecraft.class_5321;
import net.minecraft.class_5819;
import net.minecraft.class_6880;
import net.minecraft.class_8567;
import net.minecraft.class_6880.class_6883;
import net.minecraft.class_7225.class_7226;
import net.minecraft.class_8567.class_8568;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class C_C69C99 implements Globals {
   private static class_7226<class_1887> թ;
   private static final long a = C_D10D50.a(-276217925879228716L, -3574056029191842818L, MethodHandles.lookup().lookupClass()).a(197225065810073L);
   private static final Object[] b = new Object[149];
   private static final String[] c = new String[149];

   public static class_47 c(int var0, class_1297 var1, class_1282 var2) {
      long var3 = a ^ 47631770243008L;
      class_8568 var8 = new class_8568(null);
      long var10001 = 5830637368034882525L;
      long var10003 = 5831565189378590524L;
      var8 = var8.method_51874(class_181.field_1226, (class_169)var1);
      var10001 = 5823528406723712983L;
      class_169 var16 = class_181.field_51805;
      var10003 = 5836412252436684879L;
      Integer var10002 = var0;
      var10003 = 5831565189378590524L;
      var8 = var8.method_51874(var16, (class_169)var10002);
      var10001 = 5831008027190837987L;
      class_169 var18 = class_181.field_24424;
      class_243 var25 = a<"z">(var1, 5836663100380993295L, var3);
      var10003 = 5831565189378590524L;
      var8 = var8.method_51874(var18, (class_169)var25);
      var10001 = 5831298294507487592L;
      var10003 = 5831565189378590524L;
      var8 = var8.method_51874(class_181.field_1231, (class_169)var2);
      var10001 = 5829464587537483443L;
      class_169 var21 = class_181.field_1230;
      class_1297 var26 = a<"z">(var2, 5830525633118456552L, var3);
      var10003 = 5824186486588130431L;
      var8 = var8.method_51877(var21, (class_169)var26);
      var10001 = 5829860970095544709L;
      class_169 var23 = class_181.field_1227;
      class_1297 var27 = a<"z">(var2, 5828159717462601115L, var3);
      var10003 = 5824186486588130431L;
      var8 = var8.method_51877(var23, (class_169)var27);
      var10001 = 5823275737443316147L;
      long var28 = 5828605445826923431L;
      class_8567 var6 = var8.method_51875(class_173.field_51801);
      var10003 = 5824767938064725536L;
      class_5819 var36 = a<"Ï">(a<"Ï">(Globals.mc, 5827783009865517801L, var3), 5829742032515010861L, var3);
      long var10004 = 5824767938064725536L;
      return new class_47(var6, var36, a<"z">(a<"Ï">(Globals.mc, 5827783009865517801L, var3), 5827927124486630446L, var3));
   }

   public static int Ʈ(class_6880<class_1887> var0, class_1799 var1) {
      long var2 = a ^ 39892387193183L;
      return a<"ÿ">(var0, var1, -108770188621165462L, var2);
   }

   public static int Ё(class_5321<class_1887> param0, class_1309 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/C_C69C99.a J
      // 03: ldc2_w 66552858259921
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 3384632894484567579
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/C_A5B9D1.Ĳ ()I
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: ldc2_w 3370007818746316849
      // 1a: lload 2
      // 1b: pop2
      // 1c: pop2
      // 1d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 20: ldc2_w 3382597017976976632
      // 23: lload 2
      // 24: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: iload 4
      // 2b: ifeq 8c
      // 2e: ifnonnull 55
      // 31: goto 41
      // 34: ldc2_w 3384325117235056217
      // 37: lload 2
      // 38: pop2
      // 39: pop2
      // 3a: checkcast net/minecraft/class_151
      // 3d: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 40: athrow
      // 41: bipush 3
      // 42: bipush 4
      // 43: iand
      // 44: bipush 1
      // 45: dup
      // 46: pop2
      // 47: ireturn
      // 48: ldc2_w 3384325117235056217
      // 4b: lload 2
      // 4c: pop2
      // 4d: pop2
      // 4e: checkcast net/minecraft/class_151
      // 51: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 54: athrow
      // 55: aload 1
      // 56: ldc2_w 3369809724112894164
      // 59: lload 2
      // 5a: pop2
      // 5b: pop2
      // 5c: checkcast net/minecraft/class_5321
      // 5f: invokestatic org/rusherhack/client/C_C69C99.ƽ (Lnet/minecraft/class_5321;)Ljava/util/Optional;
      // 62: aload 0
      // 63: invokedynamic apply (Lnet/minecraft/class_1309;)Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, org/rusherhack/client/C_C69C99.lambda$getEnchantLevel$1 (Lnet/minecraft/class_1309;Lnet/minecraft/class_6880$class_6883;)Ljava/lang/Integer;, (Lnet/minecraft/class_6880$class_6883;)Ljava/lang/Integer; ]
      // 68: ldc2_w 3369572020173670286
      // 6b: lload 2
      // 6c: pop2
      // 6d: pop2
      // 6e: checkcast java/util/function/Function
      // 71: invokevirtual java/util/Optional.map (Ljava/util/function/Function;)Ljava/util/Optional;
      // 74: bipush 2
      // 75: bipush 5
      // 76: iand
      // 77: bipush 1
      // 78: dup
      // 79: pop2
      // 7a: ldc2_w 3381655561316507230
      // 7d: lload 2
      // 7e: pop2
      // 7f: pop2
      // 80: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 83: ldc2_w 3385088735827296918
      // 86: lload 2
      // 87: pop2
      // 88: pop2
      // 89: invokevirtual java/util/Optional.orElse (Ljava/lang/Object;)Ljava/lang/Object;
      // 8c: checkcast java/lang/Integer
      // 8f: ldc2_w 3385727868839739068
      // 92: lload 2
      // 93: pop2
      // 94: pop2
      // 95: invokevirtual java/lang/Integer.intValue ()I
      // 98: ireturn
   }

   public static float F(class_1309 param0, class_1282 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/C_C69C99.a J
      // 003: ldc2_w 119016028159283
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w 2458317712923697837
      // 00e: lload 2
      // 00f: invokedynamic ÿ (JJ)I bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014: fconst_0
      // 015: fstore 7
      // 017: istore 4
      // 019: aload 5
      // 01b: ldc2_w 2459614604232361799
      // 01e: lload 2
      // 01f: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: ldc2_w 2454564751301882625
      // 027: lload 2
      // 028: invokedynamic z (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: astore 9
      // 02f: aload 9
      // 031: ldc2_w 2458958715955787286
      // 034: lload 2
      // 035: invokedynamic z (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: ifeq 2d5
      // 03d: aload 9
      // 03f: ldc2_w 2457152232490115953
      // 042: lload 2
      // 043: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: checkcast net/minecraft/class_1799
      // 04b: dup
      // 04c: astore 0
      // 04d: iload 4
      // 04f: ifne 084
      // 052: ldc2_w 2459046871640413761
      // 055: lload 2
      // 056: invokedynamic Ð (JJ)Lnet/minecraft/class_9331; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: ldc2_w 2456392932777205214
      // 05e: lload 2
      // 05f: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: ifne 083
      // 067: goto 074
      // 06a: ldc2_w 2456108291929359035
      // 06d: lload 2
      // 06e: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: athrow
      // 074: aload 9
      // 076: goto 031
      // 079: ldc2_w 2456108291929359035
      // 07c: lload 2
      // 07d: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: aload 0
      // 084: ldc2_w 2456255535496753173
      // 087: lload 2
      // 088: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_9304; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: ldc2_w 2456077010299404919
      // 090: lload 2
      // 091: invokedynamic z (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: ldc2_w 2457904085324389941
      // 099: lload 2
      // 09a: invokedynamic z (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: dup
      // 0a0: astore 8
      // 0a2: ldc2_w 2458958715955787286
      // 0a5: lload 2
      // 0a6: invokedynamic z (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: ifeq 02f
      // 0ae: aload 8
      // 0b0: ldc2_w 2457152232490115953
      // 0b3: lload 2
      // 0b4: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: checkcast it/unimi/dsi/fastutil/objects/Object2IntMap$Entry
      // 0bc: dup
      // 0bd: astore 6
      // 0bf: ldc2_w 2455995341392268027
      // 0c2: lload 2
      // 0c3: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: checkcast net/minecraft/class_6880
      // 0cb: astore 10
      // 0cd: aload 0
      // 0ce: aload 6
      // 0d0: ldc2_w 2455560922460366287
      // 0d3: lload 2
      // 0d4: invokedynamic z (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: istore 6
      // 0db: ldc2_w 2455720624783260398
      // 0de: lload 2
      // 0df: invokedynamic Ð (JJ)Lnet/minecraft/class_6862; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: ldc2_w 2459142380659478747
      // 0e7: lload 2
      // 0e8: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: iload 4
      // 0ef: ifne 03a
      // 0f2: iload 4
      // 0f4: ifne 03a
      // 0f7: iload 4
      // 0f9: ifne 1cd
      // 0fc: ifne 1ba
      // 0ff: goto 10c
      // 102: ldc2_w 2456108291929359035
      // 105: lload 2
      // 106: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: athrow
      // 10c: aload 0
      // 10d: ldc2_w 2454695049172576608
      // 110: lload 2
      // 111: invokedynamic Ð (JJ)Lnet/minecraft/class_6862; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: ldc2_w 2459142380659478747
      // 119: lload 2
      // 11a: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: iload 4
      // 121: ifne 1cd
      // 124: goto 131
      // 127: ldc2_w 2456108291929359035
      // 12a: lload 2
      // 12b: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: athrow
      // 131: ifne 1ba
      // 134: goto 141
      // 137: ldc2_w 2456108291929359035
      // 13a: lload 2
      // 13b: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: athrow
      // 141: aload 0
      // 142: ldc2_w 2455134870530783795
      // 145: lload 2
      // 146: invokedynamic Ð (JJ)Lnet/minecraft/class_6862; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: ldc2_w 2459142380659478747
      // 14e: lload 2
      // 14f: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: iload 4
      // 156: ifne 1cd
      // 159: goto 166
      // 15c: ldc2_w 2456108291929359035
      // 15f: lload 2
      // 160: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: athrow
      // 166: ifne 1ba
      // 169: goto 176
      // 16c: ldc2_w 2456108291929359035
      // 16f: lload 2
      // 170: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: athrow
      // 176: aload 0
      // 177: ldc2_w 2453828550722760039
      // 17a: lload 2
      // 17b: invokedynamic Ð (JJ)Lnet/minecraft/class_6862; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: ldc2_w 2459142380659478747
      // 183: lload 2
      // 184: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: iload 4
      // 18b: ifne 1cd
      // 18e: goto 19b
      // 191: ldc2_w 2456108291929359035
      // 194: lload 2
      // 195: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: athrow
      // 19b: ifne 1ba
      // 19e: goto 1ab
      // 1a1: ldc2_w 2456108291929359035
      // 1a4: lload 2
      // 1a5: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: athrow
      // 1ab: aload 8
      // 1ad: goto 0a2
      // 1b0: ldc2_w 2456108291929359035
      // 1b3: lload 2
      // 1b4: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: athrow
      // 1ba: aload 0
      // 1bb: ldc2_w 2453750627222797901
      // 1be: lload 2
      // 1bf: invokedynamic Ð (JJ)Lnet/minecraft/class_9331; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: ldc2_w 2453759028983885514
      // 1c7: lload 2
      // 1c8: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: iload 4
      // 1cf: ifne 205
      // 1d2: ifne 1f1
      // 1d5: goto 1e2
      // 1d8: ldc2_w 2456108291929359035
      // 1db: lload 2
      // 1dc: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: athrow
      // 1e2: aload 8
      // 1e4: goto 0a2
      // 1e7: ldc2_w 2456108291929359035
      // 1ea: lload 2
      // 1eb: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: athrow
      // 1f1: aload 10
      // 1f3: ldc2_w 2460829362052890365
      // 1f6: lload 2
      // 1f7: invokedynamic Ð (JJ)Lnet/minecraft/class_5321; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: ldc2_w 2456603087629804072
      // 1ff: lload 2
      // 200: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205: iload 4
      // 207: ifne 21c
      // 20a: ifeq 2bc
      // 20d: goto 21a
      // 210: ldc2_w 2456108291929359035
      // 213: lload 2
      // 214: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 219: athrow
      // 21a: iload 6
      // 21c: ifne 2bc
      // 21f: ldc2_w 2456483279129454344
      // 222: lload 2
      // 223: invokedynamic Ð (JJ)Lnet/minecraft/class_5321; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 228: ldc2_w 2459432337084707894
      // 22b: lload 2
      // 22c: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/util/Optional; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 231: astore 11
      // 233: aload 0
      // 234: ldc2_w 2459046871640413761
      // 237: lload 2
      // 238: invokedynamic Ð (JJ)Lnet/minecraft/class_9331; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d: ldc2_w 2453600338763013161
      // 240: lload 2
      // 241: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246: checkcast net/minecraft/class_10192
      // 249: ldc2_w 2456794704344566357
      // 24c: lload 2
      // 24d: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_1304; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 252: ldc2_w 2458426749198331948
      // 255: lload 2
      // 256: invokedynamic Ð (JJ)Lnet/minecraft/class_1304; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: ldc2_w 2459747735123277389
      // 25e: lload 2
      // 25f: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: iload 4
      // 266: ifne 2ba
      // 269: ifeq 2b6
      // 26c: goto 279
      // 26f: ldc2_w 2456108291929359035
      // 272: lload 2
      // 273: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 278: athrow
      // 279: aload 11
      // 27b: ldc2_w 2455260539473703865
      // 27e: lload 2
      // 27f: invokedynamic z (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 284: iload 4
      // 286: ifne 2ba
      // 289: goto 296
      // 28c: ldc2_w 2456108291929359035
      // 28f: lload 2
      // 290: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 295: athrow
      // 296: ifeq 2b6
      // 299: goto 2a6
      // 29c: ldc2_w 2456108291929359035
      // 29f: lload 2
      // 2a0: invokedynamic ÿ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a5: athrow
      // 2a6: aload 11
      // 2a8: ldc2_w 2454652821612896026
      // 2ab: lload 2
      // 2ac: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b1: checkcast net/minecraft/class_6880
      // 2b4: astore 10
      // 2b6: bipush 4
      // 2b7: bipush 1
      // 2b8: dup
      // 2b9: pop2
      // 2ba: istore 6
      // 2bc: fload 7
      // 2be: aload 10
      // 2c0: iload 6
      // 2c2: aload 1
      // 2c3: ldc2_w 2459674314523177650
      // 2c6: lload 2
      // 2c7: invokedynamic ÿ (Ljava/lang/Object;ILjava/lang/Object;JJ)I bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cc: i2f
      // 2cd: fadd
      // 2ce: fstore 7
      // 2d0: aload 8
      // 2d2: goto 0a2
      // 2d5: fload 7
      // 2d7: freturn
   }

   public static float ҋ(class_1309 var0) {
      long var1 = a ^ 66023494030608L;
      long var10000 = 736362101138721711L;
      return (float)a<"ÿ">(class_1893.field_38223, var0, 733945833095931215L, var1) * 0.15F;
   }

   private static int Ӹ(class_6880<class_1887> param0, int param1, class_1282 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/C_C69C99.a J
      // 003: ldc2_w 87280495043706
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -4948169903842673692
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/C_A5B9D1.Վ ()I
      // 011: istore 5
      // 013: aload 0
      // 014: aload 2
      // 015: astore 0
      // 016: astore 2
      // 017: aload 0
      // 018: ldc2_w -4946341571773244423
      // 01b: lload 3
      // 01c: pop2
      // 01d: pop2
      // 01e: getstatic net/minecraft/class_8103.field_42242 Lnet/minecraft/class_6862;
      // 021: ldc2_w -4947039420120908822
      // 024: lload 3
      // 025: pop2
      // 026: pop2
      // 027: checkcast net/minecraft/class_6862
      // 02a: invokevirtual net/minecraft/class_1282.method_48789 (Lnet/minecraft/class_6862;)Z
      // 02d: iload 5
      // 02f: ifne 071
      // 032: ifeq 059
      // 035: goto 045
      // 038: ldc2_w -4945803251914843150
      // 03b: lload 3
      // 03c: pop2
      // 03d: pop2
      // 03e: checkcast net/minecraft/class_151
      // 041: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 044: athrow
      // 045: bipush 5
      // 046: bipush 3
      // 047: ishr
      // 048: bipush 1
      // 049: dup
      // 04a: pop2
      // 04b: ireturn
      // 04c: ldc2_w -4945803251914843150
      // 04f: lload 3
      // 050: pop2
      // 051: pop2
      // 052: checkcast net/minecraft/class_151
      // 055: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 058: athrow
      // 059: aload 2
      // 05a: ldc2_w -4940523440761149516
      // 05d: lload 3
      // 05e: pop2
      // 05f: pop2
      // 060: getstatic net/minecraft/class_1893.field_9111 Lnet/minecraft/class_5321;
      // 063: ldc2_w -4945312888416961695
      // 066: lload 3
      // 067: pop2
      // 068: pop2
      // 069: checkcast net/minecraft/class_5321
      // 06c: invokeinterface net/minecraft/class_6880.method_40225 (Lnet/minecraft/class_5321;)Z 2
      // 071: iload 5
      // 073: ifne 0b0
      // 076: ifeq 098
      // 079: goto 089
      // 07c: ldc2_w -4945803251914843150
      // 07f: lload 3
      // 080: pop2
      // 081: pop2
      // 082: checkcast net/minecraft/class_151
      // 085: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 088: athrow
      // 089: iload 1
      // 08a: ireturn
      // 08b: ldc2_w -4945803251914843150
      // 08e: lload 3
      // 08f: pop2
      // 090: pop2
      // 091: checkcast net/minecraft/class_151
      // 094: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 097: athrow
      // 098: aload 2
      // 099: ldc2_w -4946504786812871488
      // 09c: lload 3
      // 09d: pop2
      // 09e: pop2
      // 09f: getstatic net/minecraft/class_1893.field_9095 Lnet/minecraft/class_5321;
      // 0a2: ldc2_w -4945312888416961695
      // 0a5: lload 3
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: checkcast net/minecraft/class_5321
      // 0ab: invokeinterface net/minecraft/class_6880.method_40225 (Lnet/minecraft/class_5321;)Z 2
      // 0b0: iload 5
      // 0b2: ifne 132
      // 0b5: ifeq 11a
      // 0b8: goto 0c8
      // 0bb: ldc2_w -4945803251914843150
      // 0be: lload 3
      // 0bf: pop2
      // 0c0: pop2
      // 0c1: checkcast net/minecraft/class_151
      // 0c4: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c7: athrow
      // 0c8: aload 0
      // 0c9: ldc2_w -4948070624610894173
      // 0cc: lload 3
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: getstatic net/minecraft/class_8103.field_42246 Lnet/minecraft/class_6862;
      // 0d2: ldc2_w -4947039420120908822
      // 0d5: lload 3
      // 0d6: pop2
      // 0d7: pop2
      // 0d8: checkcast net/minecraft/class_6862
      // 0db: invokevirtual net/minecraft/class_1282.method_48789 (Lnet/minecraft/class_6862;)Z
      // 0de: iload 5
      // 0e0: ifne 132
      // 0e3: goto 0f3
      // 0e6: ldc2_w -4945803251914843150
      // 0e9: lload 3
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: checkcast net/minecraft/class_151
      // 0ef: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f2: athrow
      // 0f3: ifeq 11a
      // 0f6: goto 106
      // 0f9: ldc2_w -4945803251914843150
      // 0fc: lload 3
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: checkcast net/minecraft/class_151
      // 102: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 105: athrow
      // 106: iload 1
      // 107: bipush 2
      // 108: bipush 1
      // 109: dup
      // 10a: pop2
      // 10b: imul
      // 10c: ireturn
      // 10d: ldc2_w -4945803251914843150
      // 110: lload 3
      // 111: pop2
      // 112: pop2
      // 113: checkcast net/minecraft/class_151
      // 116: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 119: athrow
      // 11a: aload 2
      // 11b: ldc2_w -4947695979956383695
      // 11e: lload 3
      // 11f: pop2
      // 120: pop2
      // 121: getstatic net/minecraft/class_1893.field_9129 Lnet/minecraft/class_5321;
      // 124: ldc2_w -4945312888416961695
      // 127: lload 3
      // 128: pop2
      // 129: pop2
      // 12a: checkcast net/minecraft/class_5321
      // 12d: invokeinterface net/minecraft/class_6880.method_40225 (Lnet/minecraft/class_5321;)Z 2
      // 132: iload 5
      // 134: ifne 1b4
      // 137: ifeq 19c
      // 13a: goto 14a
      // 13d: ldc2_w -4945803251914843150
      // 140: lload 3
      // 141: pop2
      // 142: pop2
      // 143: checkcast net/minecraft/class_151
      // 146: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 149: athrow
      // 14a: aload 0
      // 14b: ldc2_w -4940640752281570619
      // 14e: lload 3
      // 14f: pop2
      // 150: pop2
      // 151: getstatic net/minecraft/class_8103.field_42250 Lnet/minecraft/class_6862;
      // 154: ldc2_w -4947039420120908822
      // 157: lload 3
      // 158: pop2
      // 159: pop2
      // 15a: checkcast net/minecraft/class_6862
      // 15d: invokevirtual net/minecraft/class_1282.method_48789 (Lnet/minecraft/class_6862;)Z
      // 160: iload 5
      // 162: ifne 1b4
      // 165: goto 175
      // 168: ldc2_w -4945803251914843150
      // 16b: lload 3
      // 16c: pop2
      // 16d: pop2
      // 16e: checkcast net/minecraft/class_151
      // 171: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 174: athrow
      // 175: ifeq 19c
      // 178: goto 188
      // 17b: ldc2_w -4945803251914843150
      // 17e: lload 3
      // 17f: pop2
      // 180: pop2
      // 181: checkcast net/minecraft/class_151
      // 184: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 187: athrow
      // 188: iload 1
      // 189: bipush 3
      // 18a: bipush 1
      // 18b: dup
      // 18c: pop2
      // 18d: imul
      // 18e: ireturn
      // 18f: ldc2_w -4945803251914843150
      // 192: lload 3
      // 193: pop2
      // 194: pop2
      // 195: checkcast net/minecraft/class_151
      // 198: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 19b: athrow
      // 19c: aload 2
      // 19d: ldc2_w -4945500119312023999
      // 1a0: lload 3
      // 1a1: pop2
      // 1a2: pop2
      // 1a3: getstatic net/minecraft/class_1893.field_9107 Lnet/minecraft/class_5321;
      // 1a6: ldc2_w -4945312888416961695
      // 1a9: lload 3
      // 1aa: pop2
      // 1ab: pop2
      // 1ac: checkcast net/minecraft/class_5321
      // 1af: invokeinterface net/minecraft/class_6880.method_40225 (Lnet/minecraft/class_5321;)Z 2
      // 1b4: iload 5
      // 1b6: ifne 236
      // 1b9: ifeq 21e
      // 1bc: goto 1cc
      // 1bf: ldc2_w -4945803251914843150
      // 1c2: lload 3
      // 1c3: pop2
      // 1c4: pop2
      // 1c5: checkcast net/minecraft/class_151
      // 1c8: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1cb: athrow
      // 1cc: aload 0
      // 1cd: ldc2_w -4947918146457580348
      // 1d0: lload 3
      // 1d1: pop2
      // 1d2: pop2
      // 1d3: getstatic net/minecraft/class_8103.field_42249 Lnet/minecraft/class_6862;
      // 1d6: ldc2_w -4947039420120908822
      // 1d9: lload 3
      // 1da: pop2
      // 1db: pop2
      // 1dc: checkcast net/minecraft/class_6862
      // 1df: invokevirtual net/minecraft/class_1282.method_48789 (Lnet/minecraft/class_6862;)Z
      // 1e2: iload 5
      // 1e4: ifne 236
      // 1e7: goto 1f7
      // 1ea: ldc2_w -4945803251914843150
      // 1ed: lload 3
      // 1ee: pop2
      // 1ef: pop2
      // 1f0: checkcast net/minecraft/class_151
      // 1f3: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1f6: athrow
      // 1f7: ifeq 21e
      // 1fa: goto 20a
      // 1fd: ldc2_w -4945803251914843150
      // 200: lload 3
      // 201: pop2
      // 202: pop2
      // 203: checkcast net/minecraft/class_151
      // 206: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 209: athrow
      // 20a: iload 1
      // 20b: bipush 2
      // 20c: bipush 1
      // 20d: dup
      // 20e: pop2
      // 20f: imul
      // 210: ireturn
      // 211: ldc2_w -4945803251914843150
      // 214: lload 3
      // 215: pop2
      // 216: pop2
      // 217: checkcast net/minecraft/class_151
      // 21a: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 21d: athrow
      // 21e: aload 2
      // 21f: ldc2_w -4948481464221438094
      // 222: lload 3
      // 223: pop2
      // 224: pop2
      // 225: getstatic net/minecraft/class_1893.field_9096 Lnet/minecraft/class_5321;
      // 228: ldc2_w -4945312888416961695
      // 22b: lload 3
      // 22c: pop2
      // 22d: pop2
      // 22e: checkcast net/minecraft/class_5321
      // 231: invokeinterface net/minecraft/class_6880.method_40225 (Lnet/minecraft/class_5321;)Z 2
      // 236: iload 5
      // 238: ifne 2a4
      // 23b: ifeq 2a0
      // 23e: goto 24e
      // 241: ldc2_w -4945803251914843150
      // 244: lload 3
      // 245: pop2
      // 246: pop2
      // 247: checkcast net/minecraft/class_151
      // 24a: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 24d: athrow
      // 24e: aload 0
      // 24f: ldc2_w -4948418214628116524
      // 252: lload 3
      // 253: pop2
      // 254: pop2
      // 255: getstatic net/minecraft/class_8103.field_42247 Lnet/minecraft/class_6862;
      // 258: ldc2_w -4947039420120908822
      // 25b: lload 3
      // 25c: pop2
      // 25d: pop2
      // 25e: checkcast net/minecraft/class_6862
      // 261: invokevirtual net/minecraft/class_1282.method_48789 (Lnet/minecraft/class_6862;)Z
      // 264: iload 5
      // 266: ifne 2a4
      // 269: goto 279
      // 26c: ldc2_w -4945803251914843150
      // 26f: lload 3
      // 270: pop2
      // 271: pop2
      // 272: checkcast net/minecraft/class_151
      // 275: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 278: athrow
      // 279: ifeq 2a0
      // 27c: goto 28c
      // 27f: ldc2_w -4945803251914843150
      // 282: lload 3
      // 283: pop2
      // 284: pop2
      // 285: checkcast net/minecraft/class_151
      // 288: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 28b: athrow
      // 28c: iload 1
      // 28d: bipush 2
      // 28e: bipush 1
      // 28f: dup
      // 290: pop2
      // 291: imul
      // 292: ireturn
      // 293: ldc2_w -4945803251914843150
      // 296: lload 3
      // 297: pop2
      // 298: pop2
      // 299: checkcast net/minecraft/class_151
      // 29c: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 29f: athrow
      // 2a0: bipush 0
      // 2a1: bipush 1
      // 2a2: dup
      // 2a3: pop2
      // 2a4: ireturn
   }

   public static boolean Լ(class_1309 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/C_C69C99.a J
      // 03: ldc2_w 60234000476304
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 4015429523545837402
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/C_A5B9D1.Ĳ ()I
      // 11: istore 3
      // 12: ldc2_w 4014025478464428878
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic net/minecraft/class_1893.field_9128 Lnet/minecraft/class_5321;
      // 1b: aload 0
      // 1c: ldc2_w 4012554558861777103
      // 1f: lload 1
      // 20: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: iload 3
      // 26: ifeq 54
      // 29: ifle 50
      // 2c: goto 3c
      // 2f: ldc2_w 4014540758260406040
      // 32: lload 1
      // 33: pop2
      // 34: pop2
      // 35: checkcast net/minecraft/class_151
      // 38: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b: athrow
      // 3c: bipush 3
      // 3d: bipush 5
      // 3e: iand
      // 3f: dup
      // 40: dup
      // 41: pop2
      // 42: ireturn
      // 43: ldc2_w 4014540758260406040
      // 46: lload 1
      // 47: pop2
      // 48: pop2
      // 49: checkcast net/minecraft/class_151
      // 4c: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4f: athrow
      // 50: bipush 0
      // 51: bipush 1
      // 52: dup
      // 53: pop2
      // 54: ireturn
   }

   public static int Đ(class_5321<class_1887> var0, class_1799 var1) {
      long var2 = a ^ 133829339784071L;
      long var10001 = -4857768647455905150L;
      Optional var6 = ƽ(var0);
      Function var9 = var1x -> {
         long var2x = a ^ 99962969430297L;
         int var6x = a<"ÿ">(var1x, var1, 447324722921278248L, var2x);
         long var10001x = 443160073084057238L;
         return var6x;
      };
      long var10002 = -4857876746491947560L;
      var6 = var6.map(var9);
      int var10 = 2 & 5;
      boolean var10003 = true;
      var10002 = -4848044867965350904L;
      Integer var11 = var10;
      var10002 = -4851496697826504512L;
      Integer var8 = var6.orElse(var11);
      var10001 = -4851853722345624342L;
      return var8;
   }

   public static float Ő(class_1799 param0, class_1309 param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/C_C69C99.a J
      // 003: ldc2_w 105804137348892
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 2320126676753653890
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/C_A5B9D1.Վ ()I
      // 011: istore 5
      // 013: aload 0
      // 014: astore 6
      // 016: aload 6
      // 018: iload 5
      // 01a: ifne 053
      // 01d: ldc2_w 2319958937679135165
      // 020: lload 3
      // 021: invokedynamic Ð (JJ)Lnet/minecraft/class_9331; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: ldc2_w 2322116191422128113
      // 029: lload 3
      // 02a: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: ifne 051
      // 032: goto 042
      // 035: ldc2_w 2322403297560248468
      // 038: lload 3
      // 039: pop2
      // 03a: pop2
      // 03b: checkcast net/minecraft/class_151
      // 03e: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 041: athrow
      // 042: fload 2
      // 043: freturn
      // 044: ldc2_w 2322403297560248468
      // 047: lload 3
      // 048: pop2
      // 049: pop2
      // 04a: checkcast net/minecraft/class_151
      // 04d: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 050: athrow
      // 051: aload 6
      // 053: ldc2_w 2321978761795334714
      // 056: lload 3
      // 057: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_9304; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: ldc2_w 2322363187761463384
      // 05f: lload 3
      // 060: invokedynamic z (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: ldc2_w 2320258409270402074
      // 068: lload 3
      // 069: pop2
      // 06a: pop2
      // 06b: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 070: astore 8
      // 072: aload 8
      // 074: ldc2_w 2319624186688189497
      // 077: lload 3
      // 078: pop2
      // 079: pop2
      // 07a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 07f: ifeq 1af
      // 082: aload 8
      // 084: ldc2_w 2321186604836757854
      // 087: lload 3
      // 088: pop2
      // 089: pop2
      // 08a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 08f: checkcast it/unimi/dsi/fastutil/objects/Object2IntMap$Entry
      // 092: dup
      // 093: astore 7
      // 095: ldc2_w 2322307941423794388
      // 098: lload 3
      // 099: pop2
      // 09a: pop2
      // 09b: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 0a0: checkcast net/minecraft/class_6880
      // 0a3: ldc2_w 2320482754590046626
      // 0a6: lload 3
      // 0a7: pop2
      // 0a8: pop2
      // 0a9: invokeinterface net/minecraft/class_6880.comp_349 ()Ljava/lang/Object; 1
      // 0ae: checkcast net/minecraft/class_1887
      // 0b1: astore 0
      // 0b2: aload 7
      // 0b4: ldc2_w 2322990593086957536
      // 0b7: lload 3
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: invokeinterface it/unimi/dsi/fastutil/objects/Object2IntMap$Entry.getIntValue ()I 1
      // 0bf: dup
      // 0c0: istore 7
      // 0c2: aload 1
      // 0c3: ldc2_w 2308641251137013500
      // 0c6: lload 3
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0cc: ldc2_w 2322796022850140725
      // 0cf: lload 3
      // 0d0: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: ldc2_w 2309818575390640309
      // 0d8: lload 3
      // 0d9: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_8109; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: ldc2_w 2308641251137013500
      // 0e1: lload 3
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0e7: ldc2_w 2320743436012352320
      // 0ea: lload 3
      // 0eb: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: ldc2_w 2320015144598153161
      // 0f3: lload 3
      // 0f4: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1282; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: ldc2_w 2309401714748689474
      // 0fc: lload 3
      // 0fd: invokedynamic ÿ (ILjava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_47; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: astore 9
      // 104: aload 0
      // 105: ldc2_w 2323420819453922227
      // 108: lload 3
      // 109: invokedynamic Ð (JJ)Lnet/minecraft/class_9331; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: ldc2_w 2320457761593541556
      // 111: lload 3
      // 112: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: ldc2_w 2323665706313986350
      // 11a: lload 3
      // 11b: pop2
      // 11c: pop2
      // 11d: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 122: astore 0
      // 123: aload 0
      // 124: ldc2_w 2319624186688189497
      // 127: lload 3
      // 128: pop2
      // 129: pop2
      // 12a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 12f: ifeq 072
      // 132: aload 0
      // 133: ldc2_w 2321186604836757854
      // 136: lload 3
      // 137: pop2
      // 138: pop2
      // 139: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 13e: checkcast net/minecraft/class_9698
      // 141: dup
      // 142: astore 10
      // 144: iload 5
      // 146: ifne 17f
      // 149: aload 9
      // 14b: ldc2_w 2308383418973790109
      // 14e: lload 3
      // 14f: pop2
      // 150: pop2
      // 151: checkcast net/minecraft/class_47
      // 154: invokevirtual net/minecraft/class_9698.method_60006 (Lnet/minecraft/class_47;)Z
      // 157: iload 5
      // 159: ifne 12f
      // 15c: goto 16c
      // 15f: ldc2_w 2322403297560248468
      // 162: lload 3
      // 163: pop2
      // 164: pop2
      // 165: checkcast net/minecraft/class_151
      // 168: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16b: athrow
      // 16c: iload 5
      // 16e: ifne 07f
      // 171: ifeq 123
      // 174: aload 10
      // 176: ldc2_w 2322075562804064217
      // 179: lload 3
      // 17a: pop2
      // 17b: pop2
      // 17c: invokevirtual net/minecraft/class_9698.comp_2680 ()Ljava/lang/Object;
      // 17f: checkcast net/minecraft/class_9723
      // 182: iload 7
      // 184: ldc2_w 2308641251137013500
      // 187: lload 3
      // 188: pop2
      // 189: pop2
      // 18a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 18d: ldc2_w 2320743436012352320
      // 190: lload 3
      // 191: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: ldc2_w 2308125410889912453
      // 199: lload 3
      // 19a: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_5819; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: fload 2
      // 1a0: ldc2_w 2320387909116886117
      // 1a3: lload 3
      // 1a4: invokedynamic z (Ljava/lang/Object;ILjava/lang/Object;FJJ)F bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: fstore 2
      // 1aa: iload 5
      // 1ac: ifeq 123
      // 1af: fload 2
      // 1b0: freturn
   }

   public static Optional<class_6883<class_1887>> ƽ(class_5321<class_1887> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/C_C69C99.a J
      // 003: ldc2_w 90286086063181
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 1973575872436509651
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/C_A5B9D1.Վ ()I
      // 011: istore 3
      // 012: aload 0
      // 013: astore 4
      // 015: ldc2_w 1970539084367986093
      // 018: lload 1
      // 019: pop2
      // 01a: pop2
      // 01b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01e: ldc2_w 1976245201353507172
      // 021: lload 1
      // 022: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: iload 3
      // 028: ifne 060
      // 02b: ifnull 0d0
      // 02e: goto 03e
      // 031: ldc2_w 1975927233995701189
      // 034: lload 1
      // 035: pop2
      // 036: pop2
      // 037: checkcast net/minecraft/class_151
      // 03a: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03d: athrow
      // 03e: ldc2_w 1970539084367986093
      // 041: lload 1
      // 042: pop2
      // 043: pop2
      // 044: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 047: ldc2_w 1976245201353507172
      // 04a: lload 1
      // 04b: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: goto 060
      // 053: ldc2_w 1975927233995701189
      // 056: lload 1
      // 057: pop2
      // 058: pop2
      // 059: checkcast net/minecraft/class_151
      // 05c: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05f: athrow
      // 060: ldc2_w 1976391499541899171
      // 063: lload 1
      // 064: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_5455; bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: ldc2_w 1975619062504988396
      // 06c: lload 1
      // 06d: pop2
      // 06e: pop2
      // 06f: getstatic net/minecraft/class_7924.field_41265 Lnet/minecraft/class_5321;
      // 072: ldc2_w 1972543595850716404
      // 075: lload 1
      // 076: pop2
      // 077: pop2
      // 078: checkcast net/minecraft/class_5321
      // 07b: invokeinterface net/minecraft/class_5455.method_46759 (Lnet/minecraft/class_5321;)Ljava/util/Optional; 2
      // 080: dup
      // 081: astore 0
      // 082: iload 3
      // 083: ifne 0cf
      // 086: ldc2_w 1976209768756218567
      // 089: lload 1
      // 08a: pop2
      // 08b: pop2
      // 08c: invokevirtual java/util/Optional.isPresent ()Z
      // 08f: ifeq 0d0
      // 092: goto 0a2
      // 095: ldc2_w 1975927233995701189
      // 098: lload 1
      // 099: pop2
      // 09a: pop2
      // 09b: checkcast net/minecraft/class_151
      // 09e: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a1: athrow
      // 0a2: aload 0
      // 0a3: ldc2_w 1976679600476366436
      // 0a6: lload 1
      // 0a7: pop2
      // 0a8: pop2
      // 0a9: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 0ac: checkcast net/minecraft/class_2378
      // 0af: aload 4
      // 0b1: ldc2_w 1974495304880357769
      // 0b4: lload 1
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: checkcast net/minecraft/class_5321
      // 0ba: invokeinterface net/minecraft/class_7871.method_46746 (Lnet/minecraft/class_5321;)Ljava/util/Optional; 2
      // 0bf: goto 0cf
      // 0c2: ldc2_w 1975927233995701189
      // 0c5: lload 1
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: checkcast net/minecraft/class_151
      // 0cb: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ce: athrow
      // 0cf: areturn
      // 0d0: ldc2_w 1971943414529084579
      // 0d3: lload 1
      // 0d4: pop2
      // 0d5: pop2
      // 0d6: invokestatic org/rusherhack/client/C_C69C99.ս ()Lnet/minecraft/class_7225$class_7226;
      // 0d9: iload 3
      // 0da: ifne 110
      // 0dd: ifnonnull 107
      // 0e0: goto 0f0
      // 0e3: ldc2_w 1975927233995701189
      // 0e6: lload 1
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: checkcast net/minecraft/class_151
      // 0ec: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ef: athrow
      // 0f0: ldc2_w 1976842851400329460
      // 0f3: lload 1
      // 0f4: pop2
      // 0f5: pop2
      // 0f6: invokestatic java/util/Optional.empty ()Ljava/util/Optional;
      // 0f9: areturn
      // 0fa: ldc2_w 1975927233995701189
      // 0fd: lload 1
      // 0fe: pop2
      // 0ff: pop2
      // 100: checkcast net/minecraft/class_151
      // 103: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 106: athrow
      // 107: ldc2_w 1971943414529084579
      // 10a: lload 1
      // 10b: pop2
      // 10c: pop2
      // 10d: invokestatic org/rusherhack/client/C_C69C99.ս ()Lnet/minecraft/class_7225$class_7226;
      // 110: aload 4
      // 112: ldc2_w 1971838424509216076
      // 115: lload 1
      // 116: pop2
      // 117: pop2
      // 118: checkcast net/minecraft/class_5321
      // 11b: invokeinterface net/minecraft/class_7871.method_46746 (Lnet/minecraft/class_5321;)Ljava/util/Optional; 2
      // 120: areturn
   }

   public static boolean ε(class_1799 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/C_C69C99.a J
      // 03: ldc2_w 63614311901417
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 4017392233578090275
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/C_A5B9D1.Ĳ ()I
      // 11: istore 3
      // 12: ldc2_w 4020686090374007837
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic net/minecraft/class_1893.field_9104 Lnet/minecraft/class_5321;
      // 1b: aload 0
      // 1c: ldc2_w 4017341932102541939
      // 1f: lload 1
      // 20: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: iload 3
      // 26: ifeq 54
      // 29: ifle 50
      // 2c: goto 3c
      // 2f: ldc2_w 4021587609849780065
      // 32: lload 1
      // 33: pop2
      // 34: pop2
      // 35: checkcast net/minecraft/class_151
      // 38: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b: athrow
      // 3c: bipush 4
      // 3d: bipush 5
      // 3e: ixor
      // 3f: dup
      // 40: dup
      // 41: pop2
      // 42: ireturn
      // 43: ldc2_w 4021587609849780065
      // 46: lload 1
      // 47: pop2
      // 48: pop2
      // 49: checkcast net/minecraft/class_151
      // 4c: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4f: athrow
      // 50: bipush 0
      // 51: bipush 1
      // 52: dup
      // 53: pop2
      // 54: ireturn
   }

   public static boolean Ȩ(class_1309 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/C_C69C99.a J
      // 03: ldc2_w 101676670592646
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -5068657720356259560
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/C_A5B9D1.Վ ()I
      // 11: istore 3
      // 12: ldc2_w -5074113528682828833
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic net/minecraft/class_1893.field_9105 Lnet/minecraft/class_5321;
      // 1b: aload 0
      // 1c: ldc2_w -5063981475944065319
      // 1f: lload 1
      // 20: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: iload 3
      // 26: ifne 54
      // 29: ifle 50
      // 2c: goto 3c
      // 2f: ldc2_w -5070796729606547186
      // 32: lload 1
      // 33: pop2
      // 34: pop2
      // 35: checkcast net/minecraft/class_151
      // 38: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b: athrow
      // 3c: bipush 3
      // 3d: bipush 1
      // 3e: ishr
      // 3f: dup
      // 40: dup
      // 41: pop2
      // 42: ireturn
      // 43: ldc2_w -5070796729606547186
      // 46: lload 1
      // 47: pop2
      // 48: pop2
      // 49: checkcast net/minecraft/class_151
      // 4c: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4f: athrow
      // 50: bipush 0
      // 51: bipush 1
      // 52: dup
      // 53: pop2
      // 54: ireturn
   }

   public static class_7226<class_1887> ս() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/C_C69C99.a J
      // 03: ldc2_w 93000615577467
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w 6365145675560999141
      // 0b: lload 0
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/C_A5B9D1.Վ ()I
      // 11: istore 2
      // 12: ldc2_w 6363909408184677755
      // 15: lload 0
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/C_C69C99.թ Lnet/minecraft/class_7225$class_7226;
      // 1b: iload 2
      // 1c: ifne 74
      // 1f: ifnonnull 6b
      // 22: goto 32
      // 25: ldc2_w 6367493738333485299
      // 28: lload 0
      // 29: pop2
      // 2a: pop2
      // 2b: checkcast net/minecraft/class_151
      // 2e: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 31: athrow
      // 32: ldc2_w 6364607222868007952
      // 35: lload 0
      // 36: pop2
      // 37: pop2
      // 38: invokestatic net/minecraft/class_7887.method_46817 ()Lnet/minecraft/class_7225$class_7874;
      // 3b: ldc2_w 6367185635562282458
      // 3e: lload 0
      // 3f: pop2
      // 40: pop2
      // 41: getstatic net/minecraft/class_7924.field_41265 Lnet/minecraft/class_5321;
      // 44: ldc2_w 6365395879798945003
      // 47: lload 0
      // 48: pop2
      // 49: pop2
      // 4a: checkcast net/minecraft/class_5321
      // 4d: invokeinterface net/minecraft/class_7225$class_7874.method_46762 (Lnet/minecraft/class_5321;)Lnet/minecraft/class_7225$class_7226; 2
      // 52: ldc2_w 6363909408184677755
      // 55: lload 0
      // 56: pop2
      // 57: pop2
      // 58: putstatic org/rusherhack/client/C_C69C99.թ Lnet/minecraft/class_7225$class_7226;
      // 5b: goto 6b
      // 5e: ldc2_w 6367493738333485299
      // 61: lload 0
      // 62: pop2
      // 63: pop2
      // 64: checkcast net/minecraft/class_151
      // 67: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6a: athrow
      // 6b: ldc2_w 6363909408184677755
      // 6e: lload 0
      // 6f: pop2
      // 70: pop2
      // 71: getstatic org/rusherhack/client/C_C69C99.թ Lnet/minecraft/class_7225$class_7226;
      // 74: areturn
   }

   public static boolean ο(class_1799 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/C_C69C99.a J
      // 03: ldc2_w 59526046390935
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 412616969361229065
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/C_A5B9D1.Վ ()I
      // 11: istore 3
      // 12: ldc2_w 410697356205757682
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic net/minecraft/class_1893.field_9113 Lnet/minecraft/class_5321;
      // 1b: aload 0
      // 1c: ldc2_w 413901033147715597
      // 1f: lload 1
      // 20: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/C_C69C99.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: iload 3
      // 26: ifne 54
      // 29: ifle 50
      // 2c: goto 3c
      // 2f: ldc2_w 410253521998996767
      // 32: lload 1
      // 33: pop2
      // 34: pop2
      // 35: checkcast net/minecraft/class_151
      // 38: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b: athrow
      // 3c: bipush 4
      // 3d: bipush 5
      // 3e: ixor
      // 3f: dup
      // 40: dup
      // 41: pop2
      // 42: ireturn
      // 43: ldc2_w 410253521998996767
      // 46: lload 1
      // 47: pop2
      // 48: pop2
      // 49: checkcast net/minecraft/class_151
      // 4c: invokestatic org/rusherhack/client/C_C69C99.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4f: athrow
      // 50: bipush 0
      // 51: bipush 1
      // 52: dup
      // 53: pop2
      // 54: ireturn
   }

   static {
      b();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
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
               case 0 -> 10;
               case 1 -> 36;
               case 2 -> 43;
               case 3 -> 2;
               case 4 -> 44;
               case 5 -> 42;
               case 6 -> 57;
               case 7 -> 30;
               case 8 -> 33;
               case 9 -> 54;
               case 10 -> 24;
               case 11 -> 29;
               case 12 -> 13;
               case 13 -> 45;
               case 14 -> 63;
               case 15 -> 40;
               case 16 -> 0;
               case 17 -> 7;
               case 18 -> 41;
               case 19 -> 34;
               case 20 -> 23;
               case 21 -> 53;
               case 22 -> 17;
               case 23 -> 58;
               case 24 -> 48;
               case 25 -> 62;
               case 26 -> 49;
               case 27 -> 5;
               case 28 -> 22;
               case 29 -> 25;
               case 30 -> 4;
               case 31 -> 6;
               case 32 -> 51;
               case 33 -> 3;
               case 34 -> 11;
               case 35 -> 60;
               case 36 -> 14;
               case 37 -> 37;
               case 38 -> 46;
               case 39 -> 19;
               case 40 -> 16;
               case 41 -> 38;
               case 42 -> 28;
               case 43 -> 8;
               case 44 -> 20;
               case 45 -> 59;
               case 46 -> 35;
               case 47 -> 18;
               case 48 -> 55;
               case 49 -> 31;
               case 50 -> 27;
               case 51 -> 1;
               case 52 -> 21;
               case 53 -> 56;
               case 54 -> 12;
               case 55 -> 61;
               case 56 -> 32;
               case 57 -> 39;
               case 58 -> 47;
               case 59 -> 52;
               case 60 -> 9;
               case 61 -> 50;
               case 62 -> 15;
               default -> 26;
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

   private static void b() {
      b[0] = "\u000e\u0018#\u0000\u001d\u0012\u000e\u00184\\\u0011\u001d\u0014S4B\u0011\b\u0013\"a\u0016HK";
      b[1] = "`\"\u00151F\u0003k-\u0004~'\r`&\u0000$";
      b[2] = "Ys6Qz\u0012Ys!\rv\u001dC8!\u0013v\bDIqN'";
      b[3] = "0U\u0015\t4\u00020U\u0002U8\r*\u001e\u0002K8\u0018-oV\u0013o";
      b[4] = "F}Gb\"bXu]-EcInPwce";
      b[5] = "_j\u0011\n\r!_j\u0006V\u0001.E!\u0006H\u0001;BPS\u0017X";
      b[6] = "p\u0004\u000ez=0t\u0019\u000ek 07\u0016A|',m\u0019L!<;s\u0015C{ wV\u0012Jj0-+9N{\u001e8iTea'+`";
      b[7] = int.class;
      c[7] = "java/lang/Integer";
      b[8] = "$\u0002y\u00013 :\ncNQ<=\u0017";
      b[9] = "vBv\u001dn\u0017vBaAb\u0018l\ta_b\rkx;\u00043O";
      b[10] = "r]0\f\u00025r]'P\u000e:h\u0016'N\u000e/og}\u0011\\m";
      b[11] = boolean.class;
      c[11] = "java/lang/Boolean";
      b[12] = "\f7Q\u0014 K\u0012?K[][\u0012";
      b[13] = "U\u0011!1\n)U\u00116m\u0006&OZ6s\u00063H+l(Us";
      b[14] = "ln\"\u001f&1ln5C*>v%5]*+qTc\tza";
      b[15] = float.class;
      c[15] = "java/lang/Float";
      b[16] = "W-\bL\u000e,W-\u001f\u0010\u0002#Mf\u001f\u000e\u00026J\u0017MUZ|";
      b[17] = "\"md#S2\"ms\u007f_=8&sa_(?W)>\u000eo";
      b[18] = "i\u0006EO,Ii\u0006R\u0013 FsMR\r St<\u0000Yy\u0017";
      b[19] = "9O]NGZ9OJ\u0012KU#\u0004J\fK@$u\u0010S\u0019\u0007";
      b[20] = "W\u0011\u0019+\u0004rW\u0011\u000ew\b}MZ\u000ei\bhJ+T3P#";
      b[21] = "_Cc%\u001a3_Cty\u0016<E\btg\u0016)By/:Gc";
      b[22] = "(\b\u007fRa\u0010(\bh\u000em\u001f2Ch\u0010m\n52:J9N";
      b[23] = "RZL\u001f*\u0000RZ[C&\u000fH\u0011[]&\u001aO`\t\u0003\u007f[";
      b[24] = "/~\fy>\u00183d\u000e%$\f#gE4 \u0004%b\u001fyЊ";
      b[25] = "V5B\u0013%\\J/@O?HZ,\u000b^;@\\)Q\u0013ġ";
      b[26] = "azFce\nazQ?i\u0005{1Q!i\u0010|@\u0003\u007f1T";
      b[27] = "j=8f\n~j=/:\u0006qpv/$\u0006dw\u0007x\u007f";
      b[28] = "6\u00135%xM*\t7ybY:\n|hfQ<\u000f&%kH0O\u0015geZ8\r!";
      b[29] = "uQi\u0001\n#uQ~]\u0006,o\u001a~C\u00069hk,\u001aV";
      b[30] = "):\u0019A\u0018\u0014):\u000e\u001d\u0014\u001b3q\u000e\u0003\u0014\u000e4\u0000\\WLM";
      b[31] = "JU\u001dD\u0000\u0015JU\n\u0018\f\u001aP\u001e\n\u0006\f\u000fWoXZ\\E\u0016";
      b[32] = "\u000e@l^oZ\u000e@{\u0002cU\u0014\u000b{\u001cc@\u0013z)C2\u0007";
      b[33] = "U+d_\u001c\rU+s\u0003\u0010\u0002O`s\u001d\u0010\u0017H\u0011#EI]";
      b[34] = "c]C\u0016dpc]TJh\u007fy\u0016TThj~g\u0001\u0000?+";
      b[35] = "Q\b\u0007\u0019jNO\u0000\u001dV\u000bKO\u0000\u001e\u0016%W";
      b[36] = "((\u0003W\u000e2((\u0014\u000b\u0002=2c\u0014\u0015\u0002(5\u0012FAZh";
      b[37] = "<dIoA\f<d^3M\u0003&/^-M\u0016!^\br\u001eT";
      b[38] = "GsK\u001a\u0012{[iIF\boKj\u0002W\fgMoX\u001a\u0001~A/Y@\tb[/|X\u0001wMsy@\tb[";
      b[39] = "gfqu`\fgff)l\u0003}-f7l\u0016z\\4h=\\";
      b[40] = "gK:%hVlD+j\u000fTyO+!4";
      b[41] = "`RGF>\"`RP\u001a2-z\u0019P\u000428}h\u000bYcx";
      b[42] = "G5,S\u001ahY=6\u001cRhC7.[[s\u0003\u0012/\\WiD;4";
      b[43] = "8[\u001av\u0016\u00008[\r*\u001a\u000f\"\u0010\r4\u001a\u001a%aY`C^";
      b[44] = "8=<=Xv8=+aTy\"v+\u007fTl%\u0007\u007f!\u0007*r;$rFl\top$\u0001";
      b[45] = "JP\u0010U9XJP\u0007\t5WP\u001b\u0007\u00175BWjSIf\u0004\u0000V\b\u001a'B{\u0002VIb";
      b[46] = "\u000e]+Z~\u001b\u000e]<\u0006r\u0014\u0014\u0016<\u0018r\u0001\u0013ghM!F";
      b[47] = "\u0001@0\u0017!\u0001\u0001@'K-\u000e\u001b\u000b'U-\u001b\u001czu\u0001}";
      b[48] = "V<\u0017E\u0003\u0002V<\u0000\u0019\u000f\rLw\u0000\u0007\u000f\u0018K\u0006R]W";
      b[49] = "[; Y\u000f\b[;7\u0005\u0003\u0007Ap7\u001b\u0003\u0012F\u0001fCQ";
      b[50] = "*+H6t~*+_jxq0`_txd7\u0011\r/*";
      b[51] = "o fZ`\u0010o q\u0006l\u001fukq\u0018l\nr\u001a#C;";
      b[52] = "@\u0006ir\b8@\u0006~.\u00047ZM~0\u0004\"]<%iSf\n\u0000q=\u0016\"q[(j]";
      b[53] = "e]vys\u0016e]a%\u007f\u0019\u007f\u0016a;\u007f\fxg7c+J";
      b[54] = "j\u0019g+fQj\u0019pwj^pRpijKw#+0=\u000f";
      b[55] = "k[3*,_k[$v Pq\u0010$h Evau7v\u000e";
      b[56] = "\u0005\u0010U-Tq\u000b\u001bO.;тe\fX7\u00074\u001e\u0010\u0013lBK\u001f\u0015PjC4\u000f\u0014C/;vT\u000fT-G\"Z\u0014YW";
      b[57] = "7)_?i\u0002 )\u001f`UL%wYc\u0012\\L.\u0015u)H0z\u001bn$27)_?i\u0002 )\u001f`U";
      b[58] = "SbMTE\u001bO9\r\u0017t\u0006_.\\L\u00184\ri\u0005\u001bEcC=\u0007S\u0018\bO\"\rJt";
      b[59] = "_\u0006\u007f{3\u0002N\bx`L\u001eX\u001fyn ,\bS'8p{\n\u0002ct6\u001eR\u0004akL\u000bT\u0006us|\u001fS\u0004\u0019";
      b[60] = "ZQPg\u0012pS\r\u0001y~/S\u0011Z}\u0012\u001d\u000eW\u0002!~*\u0007\u001d\u0005+FpLR:`\u001f2\u0003\u0015Ep\u001e!Fm\u0007+\u00056D\u0011S%\u001e;>";
      b[61] = "?\n`iJvf\u0014mnvs`\u0000vl! 8S/1v\"`\u0017oz\u0013zf\u0015p";
      b[62] = "5\u000eWx\u0017\u0010<R\u0006f{O<N]b\u0017}o\n\u00049A*;W[w\u0004S*Y\\l{\u00150H@\u007f\u001eM6J_\u0005DS0RXk\u0016C4\t=";
      b[63] = ".\tW\u007f\u000f\u000f)X_q\u007fX)\rU#(\nxZ\u0000s\u007fP9\u0019Mu\u0018\u0006!\u0005\u000e";
      b[64] = "\u00014vXoz\u0010hpQ\u001fn\u001ccxQH<G4 \u0007\u001ff\fw`\u0007x0\u0014k#";
      b[65] = "\u000ebOYH\u0000\t3GW8W\tfM\u0005o\u0005X1\u0018T8_\u0019rUS_\t\u0001n\u0016";
      b[66] = "\u000fb.]g:\u001bj6\u0007V#\r'1\u0003:\u0011]fkZV'P*.U.;\u000bjmd";
      b[67] = "MGgL~\u0007G_lN\u0012[QagBiWLE\u001d\u0010k[J\\sB{_\u00119";
      b[68] = "5\u0004a4\u007f[`\u0019pf\u0000\nm\u0017y`W]2J\"\f<Xv\u0005 0q]g\u0017";
      b[69] = "y?\u0016E?bg9\u0000\u0002Ca`2\n\u0015\u0014>9nSy;\u007fac\u0011\u0002'4:&";
      b[70] = "Y9sIa\u000e\u0014<b[\\W\byiQ0e^=2\nm2\\<8\n;Y\u0019yd\b 2";
      b[71] = "nZN'9cj^\u0016,Pq?]01,@;E\f:P#cZ\r-,wmA\u0000W";
      b[72] = "9ZamaG0\\:ht&e\u000fvraJW_3\"9\u001b\u0000\u0010vbd\u001f}\u00056lf&9[dw~E|\u0003;ot&";
      b[73] = "xY5\u0010.\u001b=\u001eh\u0010\u0016\u00169N~\u0005j\u0010?#?VzHtNnVz\fE";
      b[74] = "(J8,\u000b8\"R3.gj\"HB?\u0006`#Nr+\u0001bO";
      b[75] = "6]W(uh1\f_&\u0005?1YUtRm`\u000e\u0000&\u00057!MM\"ba9Q\u000e";
      b[76] = "zk0Z>Nps;XR\u001exm6HR\u0014co)Uo\u001e{d+9";
      b[77] = "\u0011\u001eoArnH\u0000bFNkN\u0014yD\u00198\u0016G#\u0011N:N\u0003`R+bH\u0001\u007f";
      b[78] = "@\f0sJgT\u0004(){~BI/-\u0017L\u0013\u0005pzJ\u001bID66A|\u001f\\*u{$VT//\u0015vFPtJ";
      b[79] = "c_\\\u0019.Xj\u0003\r\u0007B\u0007j\u001fV\u0003.57Y\fYB\u0002>\u0013\tUzXu\\6\u000e'\u0004u\u001cO\u001f)\u0003nc\u000bU9\u001e}\u001f_[\"\u0013\u0007";
      b[80] = "G\b\u0017#+HY\u000e\u0001dWK^\u0005\u000bs\u0000\u0014\u0006PS\u001f/U_T\u0010d3\u001e\u0004\u0011";
      b[81] = "g<xAWbv2\u007fZ(~`%~TDL0i \u000e\u0017\u001bf4cXL&s?pQ(";
      b[82] = "1F^d\u0004y'Z\u0004cd\":SE^^wm\u000e=y\u0005,1L\rm\u0002.]";
      b[83] = "=DBs\u0007<,JEhx :]Df\u0014\u0012j\u001e\u0014;FEh@^|\u0002 0F\\cxz.@Dd\u0016(>D\u001f\u0001";
      b[84] = "z.JW+:d(\\\u0010W9c#V\u0007\u0000f;v\rk/'brM\u00103l97";
      b[85] = "cz;C\u0005F}|-\u0004yEzw'\u0013.\u001a\"#x\u007f\u0001[{&<\u0004\u001d\u0010 c";
      b[86] = "\u0010\u007fdhW(J4+W\u0003}\f&s;1,H|.jfh\u0000&((\u001dtK}mWYi\u0011&q9\u000by\u0015}\u0014";
      b[87] = "\"\u0014\u001f,0?<\u0012\tkL<;\u0019\u0003|\u001bccNW\u00104\":H\u0018k(ia\r";
      b[88] = "wF&\u001cj\f:C7\u000eW^*\u00178\u000f\u0000\u0001q@mcfK+\u001fl\u0019&Z7\u0004";
      b[89] = "QAV{\u000f\u0003V\u0010^u\u007fTVET'(\u0006\u0007\u0012\u0001t\u007f\\FQLq\u0018\n^M\u000f";
      b[90] = "\u0011bW\u0017'\u0007\r/\fR\u0016\u0006\u00002\nCAQ[eQ/f\u0012\u0001:\u0013P,\u0016\u001dc";
      b[91] = "|\fnK>\"d\u0019|\u000b[>b\u000fh\u0016\fl:X2G[(s\u00020\u0005 48Yu";
      b[92] = ":\u0015\u0012b8p&XI'\tq+EO6^&p\u0013\u0013Zye*MV%3a6\u0014";
      b[93] = "<=;,}189c'\u0014#m:G1eLp'a0n|d c\\";
      b[94] = "t pL~ra+cE\u001a*r1m@v\u0018\"r0\u001c+O/<r\u001dy5a,u\u001d\u001a";
      b[95] = "X`q\r@-Vkk\u000e/~8gt\u0014H.RomKR\u0017[|o\u0010\u0016}Se0\n/";
      b[96] = "sP\u001cY`5}[\u0006Z\u000fė\u0013L\u0011C3phPZ\u0018v\u000fyQ\u0007Qpvh_\u0000J\u000f2\"O\u001dYsf,T\u0010#";
      b[97] = "^ZZcfF@\\L$\u001aEGWF3M\u001a\u001e\u000b\u001c_b[F\u0006]$~\u0010\u001dC";
      b[98] = "-\u00075\u0011\u0005q<[3\u0018ue0P;\u0018\"7k\u0007cKum D#N\u0012;8X`";
      b[99] = "g\u001f=\u0007Up|\u0015`\u00111ű\u0007\u00180\u0010M1{L>\u000b@K";
      b[100] = "M3*F\"G\u0017xeyx\u0018Hr\rB/N-z;\u001c\u007f\u0005\u001dn<\u001e\u0013";
      b[101] = "n+Xl';p-N+[8w&D<\fm&q\u001ak[.f+\u001c/ 2-pY";
      b[102] = ":\u000b\u0013\u0014\u0019&.Z\u001f\u0012~%*\u001c\u001cO\u0012\u0017{^L\u0011A@9XFW\u001c?{\u0019@C~";
      b[103] = "N';\bpy\u001b:*Z\u000f(\u00164#\\X\u007fHc{05*\u00172z\\l)\ff";
      b[104] = "\"`\u001bBO|(x\u0010@#&?S\u0005ZNA5\u007f\u0004MYq!x\u0006!S  r\u001b\u0011G'\"\u001e";
      b[105] = "4G%c?gm^=4C17R#\rxco\u000b[?$$?S'`&9/7";
      b[106] = "*},u\u0018h60w0)i;-q!~=f|/q)w  p0V=$<)";
      b[107] = "Wi!\u0013/,\u00059$\u0019bR\u000b>%\u0001u>9og^.ln+)\u0001.-\u00157bZkR\t-#\u0002~o\u00035(\u0000\u0012";
      b[108] = "e)\u0013L|@k\"\tO\u0013ԛ\u00053\b\rq\u001ey<^Gj";
      b[109] = "\u0011og\u0012$v\u0005g\u007fH\u0015o\u0013*xLy]Ck\"\u001a\u0015kN'g\u001amw\u0015g$+";
      b[110] = "/Ri\u0011_2~RiUn9y\u0018y.\u001e>q\u0004\u007f\u001e\n9sh";
      b[111] = "\u0007yD2-\u001d\u001b4\u001fw\u001c\u001c\u0016)\u0019fKKM~C\nl\b\u0017!\u0000u&\f\u000bx";
      b[112] = "tu7={U+w*-\u001fGp\u007f->H\u0017(-sRzNo}-.%Lrm";
      b[113] = "B\\0\n)|\u0000\u001d6\u001eKfQ\u0018j\u0012'T\u0000Z5Kq\u0003D\u0014jI4xX_1\fK}Z_h\u00117r\f\u0015su";
      b[114] = "8\u007f\u001c\u0000\u0013s1yG\u0005\u0006\u0012d*\u000b\u001f\u0013~VzNOK.\u00017\r\u001f\u0011o~}\t\u0003H\u0012q&\u0012\u0013\u000e\"e!\u0010\u007fM*j8\u0010\u001eD,1=\u0005\u007f";
      b[115] = "ID\u007f\"#k^D?}\u001f:T\u0002Zz{&_~9\"d'H\u0002m,\u007f*2";
      b[116] = "sk>h\u0003x}`$klǤ\u0013ozbSs+51-l(vi1m\u00159xn*\u0012Qshs9n\u0005}s~C";
      b[117] = "b\u00184\b;\u0016|\u001e\"OG\u0015{\u0015(X\u0010J#B}4?\u000bzD3O#@!\u0001";
      b[118] = "`HWN^:|\u0005\f\u000bo;q\u0018\n\u001a8l*NWv\u001f/p\u0010\u0013\tU+lI";
      b[119] = "(>\"$R2y>\"`c?z\u007f\bv\u0013#\u0013;7z\u0003:}i'~X_";
      b[120] = ",=t'1kb-s'Rp`!qt.vfL0'>.-!a'>j\u001c";
      b[121] = "1~:r!\u000b \"<{Q\u001f,)4{\u0006Mw~l&Q\u0017<=,-6A$!o";
      b[122] = "K\u000f.sSv\u0002^ql=(\u0017\u0012q{Q\u001aDV+%\u0006MG_j`G1\u0013Qqm=|\u0001\u000et,G<\u0010\u0012o\u001cT+\u0002\u0014, R(@\u001f\u0011u[5\u0000S-sXw\u000bn";
      b[123] = "&=?QQ\u00180}%L \u0017 95[L%s}m\u0007\u001crr$/AZ\u0017*\"-^ O7t)\u0004L\np))<";
      b[124] = "Hs\u0012\u000e lAf@\u0000IhEg\u001c\b\u001e:\u00154C_I9Ep\u0005\u001e,aCr\u001a";
      b[125] = "Q\u001b8+\u001bw_Z#}q#Q\u00178s\u001d\u0011\u0000[h,KFR\u0002hu\u0000-U\u0005hoq)\u0005\u0014a%\r=\r\f;\u0014";
      b[126] = "{`\u0019s09`jDeTՄ\u001bg\u0014d(xg3\u001a\u007f%\u0002";
      b[127] = "I%I\u0005/FXyO\f_RTrG\f\b\u0000\u000f%\u001f^_ZDf_Z8\f\\z\u001c";
      b[128] = "\u001ad\n-X\u001e\u0006)Qhi\u001f\u000b4Wy>LSi\u000b(i\u0001\u00109Vh\u0016K\u0014%\u000f";
      b[129] = "\u000bvQ*td\u0002lAb\u0011s\u001fqqit{\bVDzz\u007f\t\rBri!\nrRszdr0B\"m$\u001eu\u0005\u007fm\u001c";
      b[130] = "\u0005`K\u001fv\u0012\u000bkQ\u001c\u0019Әed\u000f\u0015&\u0019]>DZ\u0019\u0015T\u007fJ\u001feAZdGev\u0011\u001a=\u0007\u0019b\u0019\u0002g6X(S\u0019~J\f&H\u0014\u0004";
      b[131] = "\u0019\bRcd[F\nOs\u0000J\u0005\u0012Eh{'\f\u000eI`z\u0017\u0018\tK\f?^\u001d\u000fIbmN\u0019T,";
      b[132] = "9\u0011ZOy+%HDLH&*LL]\u001fur\u0011\u0010\bH:7QJ\b5/w_H";
      b[133] = "XOq{4XW\u0019;`PAKU*~<s\u001a\u0017u%n$^Y*%/_B\u0012q`PCXS)umI@X+\u0019";
      b[134] = "R\u0014\u007f.{\u0001\\\u001fe-\u0014P2M3/hAN\u0019=4e;S@s+%CO\u001b3h\u0014T\u000b\u000f;eh@\u0003\u0017aTuF\u0002K8mw\u0006CH\u0002";
      b[135] = "\u007f\"d\u001fDaq)~\u001c+Ԯ\u001f8\u007f^I?c7)\u0014R[";
      b[136] = "<(G5\u0003^\".Qr\u007f]%%[e(\u0002}p\u0002\t\u0007C$t@r\u001b\b\u007f1";
      b[137] = "Ek:?\u0002\\L~h1kXH\u007f49<\u000b\u0015+akk\tHh-/\u000eQNj2";
      b[138] = "\u001a\u001c\u001d\u0007\u0015'\u000b\u0012\u001a\u001cj;\u001d\u0005\u001b\u0012\u0006\tK@FJQ^\u0016\b\u0002\tP9@\u0010\u001eJja\t\u0018\u001b\u0010\u00043\u0019\u001c@u";
      b[139] = "\u0004\u0001rba\u001a\r\u0007)gt{XTe}a\u0017j\u0004 -9D=Ic}c\u0006B\u0003ga:{MX|q|KY_~\u001d?CVF~|6E\rCk\u001d";
      b[140] = "D\u001cW,\u0011_\t\u0019F>,\u0006\u0015\\M4@4D\u0010\u001cm\u0017c\u0015PMlFR\u001b\u0011V:,";
      b[141] = "25hdE\b8-cf)P<3\u0012{B[/-haJ\b8KuySV9v\u007faXTU";
      b[142] = "\\H]A\u0017JRCGBxǅ<TP[D\u000fGH\u001b\u0000\u0001p[RZX\u0014MQJQZx";
      b[143] = "!O\u0003v\u007f\u001ad\n_tdq}\u001bN*\u007f\u001dOJ\fu%@\u0018\u000eB*$\u000ec\u0012\tqaq\u007f\bH)tLu\u0010C+\u0018";
      b[144] = "i\u0007r\\\n+\u007f\u001b([j~h\u000bqV\u0006L;O)\tT\u001bd\n!\nP\"fJ`\tj$|\u0016qT\u0004vl\u0012*1";
      b[145] = "\u001a\u0001Yx&+\u000b]_qV?\u0007VWq\u0001m\\\u0001\u000e%V7\u0017BO'1a\u000f^\f";
      b[146] = "\u001aJi\u0012b9\u0004L\u007fU\u001e:\u0003GuBIe[\u0013(.f$\u0002\u0016nUzoYS";
      b[147] = "\u0004\u0004f;0<\u0017\u0018&zI(\rtg=5u\u0019K2 $'";
      b[148] = " v@ka\u007fyu[?\\vwf@g0D'+\u0011:f\u0013+a@elikp\\~\\";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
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

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = d(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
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
               var12 = f(94555902922404L, 0L);
            }
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = d(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = c(var23, var10, var15, var13, var14);
            if (var26 != null) {
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(94555902922404L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = d(var27[var18], var10, var15, var13, var14);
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
               var23 = f(94555902922404L, 0L);
            }
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 207 && var8 != 228 && var8 != 208 && var8 != 217) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'z') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 255) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 207) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 228) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 208) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/C_C69C99" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
