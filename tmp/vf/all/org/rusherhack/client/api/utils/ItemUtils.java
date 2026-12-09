package org.rusherhack.client.api.utils;

import com.google.common.collect.Multimap;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.List;
import net.minecraft.class_1304;
import net.minecraft.class_1320;
import net.minecraft.class_1322;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2680;
import net.minecraft.class_3489;
import net.minecraft.class_6880;
import net.minecraft.class_9334;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class ItemUtils {
   private static String ý;
   private static final long a = C_D10D50.a(-1367277839759003908L, 5448275615541907398L, MethodHandles.lookup().lookupClass()).a(33735911009613L);
   private static final Object[] b = new Object[89];
   private static final String[] c = new String[89];

   public static Collection<class_1322> getAttributeModifiers(class_1799 param0, class_6880<class_1320> param1, class_1304 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/utils/ItemUtils.a J
      // 003: ldc2_w 76608714739592
      // 006: lxor
      // 007: lstore 3
      // 008: aload 0
      // 009: astore 6
      // 00b: ldc2_w 4419883868991080296
      // 00e: lload 3
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/api/utils/ItemUtils.ү ()Ljava/lang/String;
      // 014: new java/util/ArrayList
      // 017: dup
      // 018: invokespecial java/util/ArrayList.<init> ()V
      // 01b: astore 7
      // 01d: astore 5
      // 01f: aload 6
      // 021: ldc2_w 4418072203998968949
      // 024: lload 3
      // 025: pop2
      // 026: pop2
      // 027: getstatic net/minecraft/class_9334.field_49636 Lnet/minecraft/class_9331;
      // 02a: ldc2_w 4416383245585580779
      // 02d: lload 3
      // 02e: pop2
      // 02f: pop2
      // 030: getstatic net/minecraft/class_9285.field_49326 Lnet/minecraft/class_9285;
      // 033: ldc2_w 4420046343441052242
      // 036: lload 3
      // 037: pop2
      // 038: pop2
      // 039: checkcast net/minecraft/class_9331
      // 03c: invokeinterface net/minecraft/class_9322.method_58695 (Lnet/minecraft/class_9331;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 041: checkcast net/minecraft/class_9285
      // 044: ldc2_w 4416851718654365831
      // 047: lload 3
      // 048: pop2
      // 049: pop2
      // 04a: invokevirtual net/minecraft/class_9285.comp_2393 ()Ljava/util/List;
      // 04d: ldc2_w 4417875099031444820
      // 050: lload 3
      // 051: pop2
      // 052: pop2
      // 053: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 058: dup
      // 059: astore 0
      // 05a: ldc2_w 4419413923339708869
      // 05d: lload 3
      // 05e: pop2
      // 05f: pop2
      // 060: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 065: ifeq 110
      // 068: aload 0
      // 069: ldc2_w 4419639654702201390
      // 06c: lload 3
      // 06d: pop2
      // 06e: pop2
      // 06f: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 074: checkcast net/minecraft/class_9285$class_9287
      // 077: dup
      // 078: astore 8
      // 07a: ldc2_w 4416758583675605987
      // 07d: lload 3
      // 07e: pop2
      // 07f: pop2
      // 080: invokevirtual net/minecraft/class_9285$class_9287.comp_2397 ()Lnet/minecraft/class_9274;
      // 083: aload 2
      // 084: ldc2_w 4418279564882034732
      // 087: lload 3
      // 088: pop2
      // 089: pop2
      // 08a: checkcast net/minecraft/class_1304
      // 08d: invokevirtual net/minecraft/class_9274.method_57286 (Lnet/minecraft/class_1304;)Z
      // 090: aload 5
      // 092: ifnonnull 0ca
      // 095: ifne 0b9
      // 098: goto 0a8
      // 09b: ldc2_w 4417627008154622778
      // 09e: lload 3
      // 09f: pop2
      // 0a0: pop2
      // 0a1: checkcast net/minecraft/class_151
      // 0a4: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a7: athrow
      // 0a8: aload 0
      // 0a9: goto 05a
      // 0ac: ldc2_w 4417627008154622778
      // 0af: lload 3
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: checkcast net/minecraft/class_151
      // 0b5: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b8: athrow
      // 0b9: aload 8
      // 0bb: ldc2_w 4418153635401319548
      // 0be: lload 3
      // 0bf: pop2
      // 0c0: pop2
      // 0c1: invokevirtual net/minecraft/class_9285$class_9287.comp_2395 ()Lnet/minecraft/class_6880;
      // 0c4: aload 1
      // 0c5: invokeinterface net/minecraft/class_6880.equals (Ljava/lang/Object;)Z 2
      // 0ca: aload 5
      // 0cc: ifnonnull 10b
      // 0cf: ifne 0f3
      // 0d2: goto 0e2
      // 0d5: ldc2_w 4417627008154622778
      // 0d8: lload 3
      // 0d9: pop2
      // 0da: pop2
      // 0db: checkcast net/minecraft/class_151
      // 0de: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e1: athrow
      // 0e2: aload 0
      // 0e3: goto 05a
      // 0e6: ldc2_w 4417627008154622778
      // 0e9: lload 3
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: checkcast net/minecraft/class_151
      // 0ef: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f2: athrow
      // 0f3: aload 7
      // 0f5: aload 8
      // 0f7: ldc2_w 4416553526555961707
      // 0fa: lload 3
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: invokevirtual net/minecraft/class_9285$class_9287.comp_2396 ()Lnet/minecraft/class_1322;
      // 100: ldc2_w 4419764545770416120
      // 103: lload 3
      // 104: pop2
      // 105: pop2
      // 106: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 10b: pop
      // 10c: aload 0
      // 10d: goto 05a
      // 110: aload 7
      // 112: areturn
   }

   public static List<class_1799> getContainerItemsFromStack(class_1799 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/utils/ItemUtils.a J
      // 03: ldc2_w 130490714155360
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 6610905973469094272
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/utils/ItemUtils.ү ()Ljava/lang/String;
      // 11: astore 3
      // 12: aload 0
      // 13: astore 4
      // 15: aload 4
      // 17: ldc2_w 6602996127101900360
      // 1a: lload 1
      // 1b: pop2
      // 1c: pop2
      // 1d: getstatic net/minecraft/class_9334.field_49622 Lnet/minecraft/class_9331;
      // 20: aload 3
      // 21: ifnonnull 60
      // 24: ldc2_w 6602650376271581971
      // 27: lload 1
      // 28: pop2
      // 29: pop2
      // 2a: checkcast net/minecraft/class_9331
      // 2d: invokeinterface net/minecraft/class_9322.method_57826 (Lnet/minecraft/class_9331;)Z 2
      // 32: ifeq a6
      // 35: goto 45
      // 38: ldc2_w 6604145507787423186
      // 3b: lload 1
      // 3c: pop2
      // 3d: pop2
      // 3e: checkcast net/minecraft/class_151
      // 41: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 44: athrow
      // 45: aload 4
      // 47: ldc2_w 6602996127101900360
      // 4a: lload 1
      // 4b: pop2
      // 4c: pop2
      // 4d: getstatic net/minecraft/class_9334.field_49622 Lnet/minecraft/class_9331;
      // 50: goto 60
      // 53: ldc2_w 6604145507787423186
      // 56: lload 1
      // 57: pop2
      // 58: pop2
      // 59: checkcast net/minecraft/class_151
      // 5c: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5f: athrow
      // 60: ldc2_w 6603853696665981022
      // 63: lload 1
      // 64: pop2
      // 65: pop2
      // 66: checkcast net/minecraft/class_9331
      // 69: invokeinterface net/minecraft/class_9322.method_58694 (Lnet/minecraft/class_9331;)Ljava/lang/Object; 2
      // 6e: checkcast net/minecraft/class_9288
      // 71: dup
      // 72: ldc2_w 6602474639657559217
      // 75: lload 1
      // 76: pop2
      // 77: pop2
      // 78: getfield net/minecraft/class_9288.field_49338 Lnet/minecraft/class_2371;
      // 7b: ldc2_w 6603491892208369453
      // 7e: lload 1
      // 7f: pop2
      // 80: pop2
      // 81: invokevirtual net/minecraft/class_2371.size ()I
      // 84: ldc2_w 6610455294764058168
      // 87: lload 1
      // 88: pop2
      // 89: pop2
      // 8a: getstatic net/minecraft/class_1799.field_8037 Lnet/minecraft/class_1799;
      // 8d: ldc2_w 6605364486729643364
      // 90: lload 1
      // 91: pop2
      // 92: pop2
      // 93: invokestatic net/minecraft/class_2371.method_10213 (ILjava/lang/Object;)Lnet/minecraft/class_2371;
      // 96: dup
      // 97: astore 0
      // 98: ldc2_w 6604481644849760149
      // 9b: lload 1
      // 9c: pop2
      // 9d: pop2
      // 9e: checkcast net/minecraft/class_2371
      // a1: invokevirtual net/minecraft/class_9288.method_57492 (Lnet/minecraft/class_2371;)V
      // a4: aload 0
      // a5: areturn
      // a6: ldc2_w 6609204931355135558
      // a9: lload 1
      // aa: pop2
      // ab: pop2
      // ac: invokestatic java/util/Collections.emptyList ()Ljava/util/List;
      // af: areturn
   }

   public static boolean isArmor(class_1799 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/utils/ItemUtils.a J
      // 003: ldc2_w 82091482558267
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -7069072569338173477
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/api/utils/ItemUtils.ү ()Ljava/lang/String;
      // 011: astore 3
      // 012: aload 0
      // 013: ldc2_w -7062947029255767158
      // 016: lload 1
      // 017: pop2
      // 018: pop2
      // 019: getstatic net/minecraft/class_3489.field_48297 Lnet/minecraft/class_6862;
      // 01c: ldc2_w -7070022262564675944
      // 01f: lload 1
      // 020: pop2
      // 021: pop2
      // 022: checkcast net/minecraft/class_6862
      // 025: invokevirtual net/minecraft/class_1799.method_31573 (Lnet/minecraft/class_6862;)Z
      // 028: aload 3
      // 029: ifnonnull 10a
      // 02c: ifne 0f6
      // 02f: goto 03f
      // 032: ldc2_w -7062313414409258103
      // 035: lload 1
      // 036: pop2
      // 037: pop2
      // 038: checkcast net/minecraft/class_151
      // 03b: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03e: athrow
      // 03f: aload 0
      // 040: ldc2_w -7062764794269262478
      // 043: lload 1
      // 044: pop2
      // 045: pop2
      // 046: getstatic net/minecraft/class_3489.field_48296 Lnet/minecraft/class_6862;
      // 049: ldc2_w -7070022262564675944
      // 04c: lload 1
      // 04d: pop2
      // 04e: pop2
      // 04f: checkcast net/minecraft/class_6862
      // 052: invokevirtual net/minecraft/class_1799.method_31573 (Lnet/minecraft/class_6862;)Z
      // 055: aload 3
      // 056: ifnonnull 10a
      // 059: goto 069
      // 05c: ldc2_w -7062313414409258103
      // 05f: lload 1
      // 060: pop2
      // 061: pop2
      // 062: checkcast net/minecraft/class_151
      // 065: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 068: athrow
      // 069: ifne 0f6
      // 06c: goto 07c
      // 06f: ldc2_w -7062313414409258103
      // 072: lload 1
      // 073: pop2
      // 074: pop2
      // 075: checkcast net/minecraft/class_151
      // 078: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07b: athrow
      // 07c: aload 0
      // 07d: ldc2_w -7061910074695390718
      // 080: lload 1
      // 081: pop2
      // 082: pop2
      // 083: getstatic net/minecraft/class_3489.field_48295 Lnet/minecraft/class_6862;
      // 086: ldc2_w -7070022262564675944
      // 089: lload 1
      // 08a: pop2
      // 08b: pop2
      // 08c: checkcast net/minecraft/class_6862
      // 08f: invokevirtual net/minecraft/class_1799.method_31573 (Lnet/minecraft/class_6862;)Z
      // 092: aload 3
      // 093: ifnonnull 10a
      // 096: goto 0a6
      // 099: ldc2_w -7062313414409258103
      // 09c: lload 1
      // 09d: pop2
      // 09e: pop2
      // 09f: checkcast net/minecraft/class_151
      // 0a2: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a5: athrow
      // 0a6: ifne 0f6
      // 0a9: goto 0b9
      // 0ac: ldc2_w -7062313414409258103
      // 0af: lload 1
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: checkcast net/minecraft/class_151
      // 0b5: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b8: athrow
      // 0b9: aload 0
      // 0ba: ldc2_w -7061952464112652339
      // 0bd: lload 1
      // 0be: pop2
      // 0bf: pop2
      // 0c0: getstatic net/minecraft/class_3489.field_48294 Lnet/minecraft/class_6862;
      // 0c3: ldc2_w -7070022262564675944
      // 0c6: lload 1
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: checkcast net/minecraft/class_6862
      // 0cc: invokevirtual net/minecraft/class_1799.method_31573 (Lnet/minecraft/class_6862;)Z
      // 0cf: aload 3
      // 0d0: ifnonnull 10f
      // 0d3: goto 0e3
      // 0d6: ldc2_w -7062313414409258103
      // 0d9: lload 1
      // 0da: pop2
      // 0db: pop2
      // 0dc: checkcast net/minecraft/class_151
      // 0df: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e2: athrow
      // 0e3: ifeq 10b
      // 0e6: goto 0f6
      // 0e9: ldc2_w -7062313414409258103
      // 0ec: lload 1
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: checkcast net/minecraft/class_151
      // 0f2: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f5: athrow
      // 0f6: bipush 1
      // 0f7: dup
      // 0f8: dup
      // 0f9: pop2
      // 0fa: goto 10a
      // 0fd: ldc2_w -7062313414409258103
      // 100: lload 1
      // 101: pop2
      // 102: pop2
      // 103: checkcast net/minecraft/class_151
      // 106: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 109: athrow
      // 10a: ireturn
      // 10b: bipush 0
      // 10c: bipush 1
      // 10d: dup
      // 10e: pop2
      // 10f: ireturn
   }

   public static String $(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/utils/ItemUtils.a J
      // 03: ldc2_w 10135329584894
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: bipush 2
      // 0c: bipush 5
      // 0d: ixor
      // 0e: bipush 4
      // 0f: ishl
      // 10: bipush 2
      // 11: bipush 3
      // 12: ixor
      // 13: dup
      // 14: ishl
      // 15: ixor
      // 16: bipush 3
      // 17: bipush 5
      // 18: ixor
      // 19: bipush 4
      // 1a: ishl
      // 1b: bipush 3
      // 1c: bipush 5
      // 1d: ixor
      // 1e: bipush 3
      // 1f: ishl
      // 20: bipush 3
      // 21: bipush 5
      // 22: ixor
      // 23: ixor
      // 24: aload 5
      // 26: checkcast java/lang/String
      // 29: dup
      // 2a: astore 5
      // 2c: ldc2_w -8917694607429894488
      // 2f: lload 1
      // 30: pop2
      // 31: pop2
      // 32: invokevirtual java/lang/String.length ()I
      // 35: dup
      // 36: newarray 5
      // 38: bipush 1
      // 39: dup
      // 3a: pop2
      // 3b: swap
      // 3c: bipush 5
      // 3d: bipush 2
      // 3e: ishr
      // 3f: isub
      // 40: dup_x2
      // 41: istore 0
      // 42: astore 3
      // 43: istore 6
      // 45: dup_x2
      // 46: pop2
      // 47: istore 4
      // 49: iflt 9d
      // 4c: aload 3
      // 4d: aload 5
      // 4f: iload 0
      // 50: dup_x1
      // 51: ldc2_w -8918476091409438195
      // 54: lload 1
      // 55: pop2
      // 56: pop2
      // 57: invokevirtual java/lang/String.charAt (I)C
      // 5a: iinc 0 -1
      // 5d: iload 4
      // 5f: ixor
      // 60: i2c
      // 61: castore
      // 62: iload 0
      // 63: iflt 9d
      // 66: goto 76
      // 69: ldc2_w -8919136341850529204
      // 6c: lload 1
      // 6d: pop2
      // 6e: pop2
      // 6f: checkcast net/minecraft/class_151
      // 72: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 75: athrow
      // 76: aload 3
      // 77: aload 5
      // 79: iload 0
      // 7a: iinc 0 -1
      // 7d: dup_x1
      // 7e: ldc2_w -8918476091409438195
      // 81: lload 1
      // 82: pop2
      // 83: pop2
      // 84: invokevirtual java/lang/String.charAt (I)C
      // 87: iload 6
      // 89: ixor
      // 8a: i2c
      // 8b: castore
      // 8c: iload 0
      // 8d: goto 49
      // 90: ldc2_w -8919136341850529204
      // 93: lload 1
      // 94: pop2
      // 95: pop2
      // 96: checkcast net/minecraft/class_151
      // 99: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9c: athrow
      // 9d: new java/lang/String
      // a0: dup
      // a1: aload 3
      // a2: invokespecial java/lang/String.<init> ([C)V
      // a5: areturn
   }

   public static boolean isSword(class_1799 var0) {
      long var1 = a ^ 86884202820228L;
      long var10001 = 18204961570409168L;
      long var10002 = 26240505651725095L;
      return var0.method_31573(class_3489.field_42611);
   }

   public static boolean isRangedWeapon(class_1799 param0, boolean param1, boolean param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/utils/ItemUtils.a J
      // 003: ldc2_w 91425010509626
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w -3034156778648653862
      // 00c: lload 4
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/api/utils/ItemUtils.ү ()Ljava/lang/String;
      // 013: astore 6
      // 015: aload 0
      // 016: iload 3
      // 017: istore 0
      // 018: astore 3
      // 019: iload 1
      // 01a: aload 6
      // 01c: ifnonnull 076
      // 01f: ifeq 075
      // 022: goto 033
      // 025: ldc2_w -3027396613346249848
      // 028: lload 4
      // 02a: pop2
      // 02b: pop2
      // 02c: checkcast net/minecraft/class_151
      // 02f: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 032: athrow
      // 033: aload 3
      // 034: ldc2_w -3034415232413601801
      // 037: lload 4
      // 039: pop2
      // 03a: pop2
      // 03b: getstatic net/minecraft/class_1802.field_8102 Lnet/minecraft/class_1792;
      // 03e: ldc2_w -3033604252205588562
      // 041: lload 4
      // 043: pop2
      // 044: pop2
      // 045: checkcast net/minecraft/class_1792
      // 048: invokevirtual net/minecraft/class_1799.method_31574 (Lnet/minecraft/class_1792;)Z
      // 04b: aload 6
      // 04d: ifnonnull 138
      // 050: goto 061
      // 053: ldc2_w -3027396613346249848
      // 056: lload 4
      // 058: pop2
      // 059: pop2
      // 05a: checkcast net/minecraft/class_151
      // 05d: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 060: athrow
      // 061: ifne 123
      // 064: goto 075
      // 067: ldc2_w -3027396613346249848
      // 06a: lload 4
      // 06c: pop2
      // 06d: pop2
      // 06e: checkcast net/minecraft/class_151
      // 071: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 074: athrow
      // 075: iload 2
      // 076: aload 6
      // 078: ifnonnull 0d2
      // 07b: ifeq 0d1
      // 07e: goto 08f
      // 081: ldc2_w -3027396613346249848
      // 084: lload 4
      // 086: pop2
      // 087: pop2
      // 088: checkcast net/minecraft/class_151
      // 08b: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08e: athrow
      // 08f: aload 3
      // 090: ldc2_w -3033852513321403694
      // 093: lload 4
      // 095: pop2
      // 096: pop2
      // 097: getstatic net/minecraft/class_1802.field_8399 Lnet/minecraft/class_1792;
      // 09a: ldc2_w -3033604252205588562
      // 09d: lload 4
      // 09f: pop2
      // 0a0: pop2
      // 0a1: checkcast net/minecraft/class_1792
      // 0a4: invokevirtual net/minecraft/class_1799.method_31574 (Lnet/minecraft/class_1792;)Z
      // 0a7: aload 6
      // 0a9: ifnonnull 138
      // 0ac: goto 0bd
      // 0af: ldc2_w -3027396613346249848
      // 0b2: lload 4
      // 0b4: pop2
      // 0b5: pop2
      // 0b6: checkcast net/minecraft/class_151
      // 0b9: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0bc: athrow
      // 0bd: ifne 123
      // 0c0: goto 0d1
      // 0c3: ldc2_w -3027396613346249848
      // 0c6: lload 4
      // 0c8: pop2
      // 0c9: pop2
      // 0ca: checkcast net/minecraft/class_151
      // 0cd: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d0: athrow
      // 0d1: iload 0
      // 0d2: aload 6
      // 0d4: ifnonnull 13d
      // 0d7: ifeq 139
      // 0da: goto 0eb
      // 0dd: ldc2_w -3027396613346249848
      // 0e0: lload 4
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: checkcast net/minecraft/class_151
      // 0e7: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ea: athrow
      // 0eb: aload 3
      // 0ec: ldc2_w -3028546879132051644
      // 0ef: lload 4
      // 0f1: pop2
      // 0f2: pop2
      // 0f3: checkcast net/minecraft/class_1799
      // 0f6: invokestatic org/rusherhack/client/api/utils/ItemUtils.isTrident (Lnet/minecraft/class_1799;)Z
      // 0f9: aload 6
      // 0fb: ifnonnull 13d
      // 0fe: goto 10f
      // 101: ldc2_w -3027396613346249848
      // 104: lload 4
      // 106: pop2
      // 107: pop2
      // 108: checkcast net/minecraft/class_151
      // 10b: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10e: athrow
      // 10f: ifeq 139
      // 112: goto 123
      // 115: ldc2_w -3027396613346249848
      // 118: lload 4
      // 11a: pop2
      // 11b: pop2
      // 11c: checkcast net/minecraft/class_151
      // 11f: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 122: athrow
      // 123: bipush 1
      // 124: dup
      // 125: dup
      // 126: pop2
      // 127: goto 138
      // 12a: ldc2_w -3027396613346249848
      // 12d: lload 4
      // 12f: pop2
      // 130: pop2
      // 131: checkcast net/minecraft/class_151
      // 134: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 137: athrow
      // 138: ireturn
      // 139: bipush 0
      // 13a: bipush 1
      // 13b: dup
      // 13c: pop2
      // 13d: ireturn
   }

   public static Multimap<class_6880<class_1320>, class_1322> getAttributeModifiers(class_1799 param0, class_1304 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/utils/ItemUtils.a J
      // 03: ldc2_w 6661187297025
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: astore 6
      // 0b: ldc2_w 7917283426275170273
      // 0e: lload 2
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/client/api/utils/ItemUtils.ү ()Ljava/lang/String;
      // 14: ldc2_w 7910226984373059096
      // 17: lload 2
      // 18: pop2
      // 19: pop2
      // 1a: invokestatic com/google/common/collect/HashMultimap.create ()Lcom/google/common/collect/HashMultimap;
      // 1d: astore 5
      // 1f: astore 4
      // 21: aload 6
      // 23: ldc2_w 7915470935592529148
      // 26: lload 2
      // 27: pop2
      // 28: pop2
      // 29: getstatic net/minecraft/class_9334.field_49636 Lnet/minecraft/class_9331;
      // 2c: ldc2_w 7909278120053887586
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: getstatic net/minecraft/class_9285.field_49326 Lnet/minecraft/class_9285;
      // 35: ldc2_w 7916882950771712731
      // 38: lload 2
      // 39: pop2
      // 3a: pop2
      // 3b: checkcast net/minecraft/class_9331
      // 3e: invokeinterface net/minecraft/class_9322.method_58695 (Lnet/minecraft/class_9331;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 43: checkcast net/minecraft/class_9285
      // 46: ldc2_w 7909038508625281038
      // 49: lload 2
      // 4a: pop2
      // 4b: pop2
      // 4c: invokevirtual net/minecraft/class_9285.comp_2393 ()Ljava/util/List;
      // 4f: ldc2_w 7910065169820634589
      // 52: lload 2
      // 53: pop2
      // 54: pop2
      // 55: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 5a: dup
      // 5b: astore 0
      // 5c: ldc2_w 7916670836388231500
      // 5f: lload 2
      // 60: pop2
      // 61: pop2
      // 62: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 67: ifeq e1
      // 6a: aload 0
      // 6b: ldc2_w 7916472156648139431
      // 6e: lload 2
      // 6f: pop2
      // 70: pop2
      // 71: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 76: checkcast net/minecraft/class_9285$class_9287
      // 79: dup
      // 7a: astore 7
      // 7c: ldc2_w 7908946730185196394
      // 7f: lload 2
      // 80: pop2
      // 81: pop2
      // 82: invokevirtual net/minecraft/class_9285$class_9287.comp_2397 ()Lnet/minecraft/class_9274;
      // 85: aload 1
      // 86: ldc2_w 7915536460011278501
      // 89: lload 2
      // 8a: pop2
      // 8b: pop2
      // 8c: checkcast net/minecraft/class_1304
      // 8f: invokevirtual net/minecraft/class_9274.method_57286 (Lnet/minecraft/class_1304;)Z
      // 92: aload 4
      // 94: ifnonnull dc
      // 97: ifne bb
      // 9a: goto aa
      // 9d: ldc2_w 7910524339277204403
      // a0: lload 2
      // a1: pop2
      // a2: pop2
      // a3: checkcast net/minecraft/class_151
      // a6: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a9: athrow
      // aa: aload 0
      // ab: goto 5c
      // ae: ldc2_w 7910524339277204403
      // b1: lload 2
      // b2: pop2
      // b3: pop2
      // b4: checkcast net/minecraft/class_151
      // b7: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ba: athrow
      // bb: aload 5
      // bd: aload 7
      // bf: ldc2_w 7915407231661315317
      // c2: lload 2
      // c3: pop2
      // c4: pop2
      // c5: invokevirtual net/minecraft/class_9285$class_9287.comp_2395 ()Lnet/minecraft/class_6880;
      // c8: aload 7
      // ca: ldc2_w 7909310138494007778
      // cd: lload 2
      // ce: pop2
      // cf: pop2
      // d0: invokevirtual net/minecraft/class_9285$class_9287.comp_2396 ()Lnet/minecraft/class_1322;
      // d3: ldc2_w 7917082479616327323
      // d6: lload 2
      // d7: pop2
      // d8: pop2
      // d9: invokevirtual com/google/common/collect/HashMultimap.put (Ljava/lang/Object;Ljava/lang/Object;)Z
      // dc: pop
      // dd: aload 0
      // de: goto 5c
      // e1: aload 5
      // e3: areturn
   }

   public static boolean isAxe(class_1799 var0) {
      long var1 = a ^ 31326703248749L;
      long var10001 = 6318904678963652440L;
      long var10002 = 6319793693001143502L;
      return var0.method_31573(class_3489.field_42612);
   }

   public static boolean isPickaxe(class_1799 var0) {
      long var1 = a ^ 19626022807891L;
      long var10001 = -7236602082042688787L;
      long var10002 = -7238859904624322320L;
      return var0.method_31573(class_3489.field_42614);
   }

   public static boolean isGlideable(class_1799 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/utils/ItemUtils.a J
      // 03: ldc2_w 28140460586924
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -8830775135542444212
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/utils/ItemUtils.ү ()Ljava/lang/String;
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w -8833607373102423477
      // 16: lload 1
      // 17: invokedynamic p (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/ItemUtils.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c: aload 3
      // 1d: ifnonnull 85
      // 20: ifeq 81
      // 23: goto 33
      // 26: ldc2_w -8833023003925617890
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: ldc2_w -8831084783416918088
      // 37: lload 1
      // 38: pop2
      // 39: pop2
      // 3a: getstatic net/minecraft/class_1304.field_6174 Lnet/minecraft/class_1304;
      // 3d: ldc2_w -8833196486445538551
      // 40: lload 1
      // 41: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/ItemUtils.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: aload 3
      // 47: ifnonnull 85
      // 4a: goto 5a
      // 4d: ldc2_w -8833023003925617890
      // 50: lload 1
      // 51: pop2
      // 52: pop2
      // 53: checkcast net/minecraft/class_151
      // 56: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 59: athrow
      // 5a: ifeq 81
      // 5d: goto 6d
      // 60: ldc2_w -8833023003925617890
      // 63: lload 1
      // 64: pop2
      // 65: pop2
      // 66: checkcast net/minecraft/class_151
      // 69: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6c: athrow
      // 6d: bipush 4
      // 6e: bipush 5
      // 6f: ixor
      // 70: dup
      // 71: dup
      // 72: pop2
      // 73: ireturn
      // 74: ldc2_w -8833023003925617890
      // 77: lload 1
      // 78: pop2
      // 79: pop2
      // 7a: checkcast net/minecraft/class_151
      // 7d: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 80: athrow
      // 81: bipush 0
      // 82: bipush 1
      // 83: dup
      // 84: pop2
      // 85: ireturn
   }

   public static boolean isTool(class_1799 var0) {
      long var1 = a ^ 77217171288765L;
      long var10001 = 27841321033825455L;
      long var10002 = 35011870490167502L;
      return var0.method_57826(class_9334.field_50077);
   }

   public static boolean isItemEquipableInSlot(class_1799 param0, class_1304 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/utils/ItemUtils.a J
      // 03: ldc2_w 60922654229270
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -5636001829526320138
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/utils/ItemUtils.ү ()Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w -5634265743646793927
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getstatic net/minecraft/class_9334.field_54196 Lnet/minecraft/class_9331;
      // 21: ldc2_w -5632012680768800411
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: checkcast net/minecraft/class_9331
      // 2a: invokeinterface net/minecraft/class_9322.method_57826 (Lnet/minecraft/class_9331;)Z 2
      // 2f: aload 4
      // 31: ifnonnull b5
      // 34: ifeq b1
      // 37: goto 47
      // 3a: ldc2_w -5633753957937784924
      // 3d: lload 2
      // 3e: pop2
      // 3f: pop2
      // 40: checkcast net/minecraft/class_151
      // 43: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 46: athrow
      // 47: aload 1
      // 48: ldc2_w -5634265743646793927
      // 4b: lload 2
      // 4c: pop2
      // 4d: pop2
      // 4e: getstatic net/minecraft/class_9334.field_54196 Lnet/minecraft/class_9331;
      // 51: ldc2_w -5632920989450962392
      // 54: lload 2
      // 55: pop2
      // 56: pop2
      // 57: checkcast net/minecraft/class_9331
      // 5a: invokeinterface net/minecraft/class_9322.method_58694 (Lnet/minecraft/class_9331;)Ljava/lang/Object; 2
      // 5f: checkcast net/minecraft/class_10192
      // 62: ldc2_w -5635382369889067134
      // 65: lload 2
      // 66: pop2
      // 67: pop2
      // 68: invokevirtual net/minecraft/class_10192.comp_3174 ()Lnet/minecraft/class_1304;
      // 6b: aload 0
      // 6c: ldc2_w -5636102444176873722
      // 6f: lload 2
      // 70: pop2
      // 71: pop2
      // 72: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 75: aload 4
      // 77: ifnonnull b5
      // 7a: goto 8a
      // 7d: ldc2_w -5633753957937784924
      // 80: lload 2
      // 81: pop2
      // 82: pop2
      // 83: checkcast net/minecraft/class_151
      // 86: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 89: athrow
      // 8a: ifeq b1
      // 8d: goto 9d
      // 90: ldc2_w -5633753957937784924
      // 93: lload 2
      // 94: pop2
      // 95: pop2
      // 96: checkcast net/minecraft/class_151
      // 99: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9c: athrow
      // 9d: bipush 3
      // 9e: bipush 1
      // 9f: ishr
      // a0: dup
      // a1: dup
      // a2: pop2
      // a3: ireturn
      // a4: ldc2_w -5633753957937784924
      // a7: lload 2
      // a8: pop2
      // a9: pop2
      // aa: checkcast net/minecraft/class_151
      // ad: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b0: athrow
      // b1: bipush 0
      // b2: bipush 1
      // b3: dup
      // b4: pop2
      // b5: ireturn
   }

   public static boolean isMace(class_1799 var0) {
      long var1 = a ^ 20397339040847L;
      long var10001 = 7966724224661342662L;
      long var10002 = 7967774472659297499L;
      return var0.method_31574(class_1802.field_49814);
   }

   public static boolean isCorrectToolForDrops(class_1799 param0, class_2680 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/utils/ItemUtils.a J
      // 03: ldc2_w 82076247671962
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -701264122156839814
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/utils/ItemUtils.ү ()Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: astore 5
      // 16: aload 5
      // 18: ldc2_w -700902276116870520
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getstatic net/minecraft/class_9334.field_50077 Lnet/minecraft/class_9331;
      // 21: ldc2_w -693653327999484508
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: checkcast net/minecraft/class_9331
      // 2a: invokeinterface net/minecraft/class_9322.method_58694 (Lnet/minecraft/class_9331;)Ljava/lang/Object; 2
      // 2f: checkcast net/minecraft/class_9424
      // 32: dup
      // 33: astore 0
      // 34: aload 4
      // 36: ifnonnull 4d
      // 39: ifnull 86
      // 3c: goto 4c
      // 3f: ldc2_w -694505064805003224
      // 42: lload 2
      // 43: pop2
      // 44: pop2
      // 45: checkcast net/minecraft/class_151
      // 48: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4b: athrow
      // 4c: aload 0
      // 4d: aload 1
      // 4e: ldc2_w -693783063900561487
      // 51: lload 2
      // 52: pop2
      // 53: pop2
      // 54: checkcast net/minecraft/class_2680
      // 57: invokevirtual net/minecraft/class_9424.method_58426 (Lnet/minecraft/class_2680;)Z
      // 5a: aload 4
      // 5c: ifnonnull 8a
      // 5f: ifeq 86
      // 62: goto 72
      // 65: ldc2_w -694505064805003224
      // 68: lload 2
      // 69: pop2
      // 6a: pop2
      // 6b: checkcast net/minecraft/class_151
      // 6e: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 71: athrow
      // 72: bipush 2
      // 73: bipush 3
      // 74: ixor
      // 75: dup
      // 76: dup
      // 77: pop2
      // 78: ireturn
      // 79: ldc2_w -694505064805003224
      // 7c: lload 2
      // 7d: pop2
      // 7e: pop2
      // 7f: checkcast net/minecraft/class_151
      // 82: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 85: athrow
      // 86: bipush 0
      // 87: bipush 1
      // 88: dup
      // 89: pop2
      // 8a: ireturn
   }

   public static boolean isMeleeWeapon(class_1799 param0, boolean param1, boolean param2, boolean param3, boolean param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/utils/ItemUtils.a J
      // 003: ldc2_w 87397748518035
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w -7039796756140596109
      // 00c: lload 5
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/api/utils/ItemUtils.ү ()Ljava/lang/String;
      // 013: astore 7
      // 015: aload 0
      // 016: iload 4
      // 018: istore 0
      // 019: astore 4
      // 01b: iload 1
      // 01c: aload 7
      // 01e: ifnonnull 06f
      // 021: ifeq 06e
      // 024: goto 035
      // 027: ldc2_w -7037548917688240095
      // 02a: lload 5
      // 02c: pop2
      // 02d: pop2
      // 02e: checkcast net/minecraft/class_151
      // 031: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 034: athrow
      // 035: aload 4
      // 037: ldc2_w -7038321042609650068
      // 03a: lload 5
      // 03c: pop2
      // 03d: pop2
      // 03e: checkcast net/minecraft/class_1799
      // 041: invokestatic org/rusherhack/client/api/utils/ItemUtils.isSword (Lnet/minecraft/class_1799;)Z
      // 044: aload 7
      // 046: ifnonnull 17c
      // 049: goto 05a
      // 04c: ldc2_w -7037548917688240095
      // 04f: lload 5
      // 051: pop2
      // 052: pop2
      // 053: checkcast net/minecraft/class_151
      // 056: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 059: athrow
      // 05a: ifne 167
      // 05d: goto 06e
      // 060: ldc2_w -7037548917688240095
      // 063: lload 5
      // 065: pop2
      // 066: pop2
      // 067: checkcast net/minecraft/class_151
      // 06a: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06d: athrow
      // 06e: iload 2
      // 06f: aload 7
      // 071: ifnonnull 0c2
      // 074: ifeq 0c1
      // 077: goto 088
      // 07a: ldc2_w -7037548917688240095
      // 07d: lload 5
      // 07f: pop2
      // 080: pop2
      // 081: checkcast net/minecraft/class_151
      // 084: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 087: athrow
      // 088: aload 4
      // 08a: ldc2_w -7039120531422409282
      // 08d: lload 5
      // 08f: pop2
      // 090: pop2
      // 091: checkcast net/minecraft/class_1799
      // 094: invokestatic org/rusherhack/client/api/utils/ItemUtils.isAxe (Lnet/minecraft/class_1799;)Z
      // 097: aload 7
      // 099: ifnonnull 17c
      // 09c: goto 0ad
      // 09f: ldc2_w -7037548917688240095
      // 0a2: lload 5
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: checkcast net/minecraft/class_151
      // 0a9: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ac: athrow
      // 0ad: ifne 167
      // 0b0: goto 0c1
      // 0b3: ldc2_w -7037548917688240095
      // 0b6: lload 5
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: checkcast net/minecraft/class_151
      // 0bd: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c0: athrow
      // 0c1: iload 3
      // 0c2: aload 7
      // 0c4: ifnonnull 115
      // 0c7: ifeq 114
      // 0ca: goto 0db
      // 0cd: ldc2_w -7037548917688240095
      // 0d0: lload 5
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: checkcast net/minecraft/class_151
      // 0d7: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0da: athrow
      // 0db: aload 4
      // 0dd: ldc2_w -7038724953294758675
      // 0e0: lload 5
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: checkcast net/minecraft/class_1799
      // 0e7: invokestatic org/rusherhack/client/api/utils/ItemUtils.isTrident (Lnet/minecraft/class_1799;)Z
      // 0ea: aload 7
      // 0ec: ifnonnull 17c
      // 0ef: goto 100
      // 0f2: ldc2_w -7037548917688240095
      // 0f5: lload 5
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: checkcast net/minecraft/class_151
      // 0fc: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ff: athrow
      // 100: ifne 167
      // 103: goto 114
      // 106: ldc2_w -7037548917688240095
      // 109: lload 5
      // 10b: pop2
      // 10c: pop2
      // 10d: checkcast net/minecraft/class_151
      // 110: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 113: athrow
      // 114: iload 0
      // 115: aload 7
      // 117: ifnonnull 181
      // 11a: ifeq 17d
      // 11d: goto 12e
      // 120: ldc2_w -7037548917688240095
      // 123: lload 5
      // 125: pop2
      // 126: pop2
      // 127: checkcast net/minecraft/class_151
      // 12a: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12d: athrow
      // 12e: aload 4
      // 130: ldc2_w -7037452621231983575
      // 133: lload 5
      // 135: pop2
      // 136: pop2
      // 137: checkcast net/minecraft/class_1799
      // 13a: invokestatic org/rusherhack/client/api/utils/ItemUtils.isMace (Lnet/minecraft/class_1799;)Z
      // 13d: aload 7
      // 13f: ifnonnull 181
      // 142: goto 153
      // 145: ldc2_w -7037548917688240095
      // 148: lload 5
      // 14a: pop2
      // 14b: pop2
      // 14c: checkcast net/minecraft/class_151
      // 14f: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 152: athrow
      // 153: ifeq 17d
      // 156: goto 167
      // 159: ldc2_w -7037548917688240095
      // 15c: lload 5
      // 15e: pop2
      // 15f: pop2
      // 160: checkcast net/minecraft/class_151
      // 163: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 166: athrow
      // 167: bipush 1
      // 168: dup
      // 169: dup
      // 16a: pop2
      // 16b: goto 17c
      // 16e: ldc2_w -7037548917688240095
      // 171: lload 5
      // 173: pop2
      // 174: pop2
      // 175: checkcast net/minecraft/class_151
      // 178: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 17b: athrow
      // 17c: ireturn
      // 17d: bipush 0
      // 17e: bipush 1
      // 17f: dup
      // 180: pop2
      // 181: ireturn
   }

   public static boolean isRangedWeapon(class_1799 var0) {
      long var1 = a ^ 17436378938949L;
      boolean var10002 = true;
      var10002 = true;
      return a<"p">(var0, (boolean)(3 >> 1), (boolean)(3 >> 1), (boolean)(3 >> 1), -8315351301225195092L, var1);
   }

   public static float getDurability(class_1799 var0) {
      long var1 = a ^ 39087766099202L;
      long var10001 = 7476717810028412444L;
      int var10000 = var0.method_7936();
      long var10002 = 7483720897295334164L;
      float var3 = (float)(var10000 - var0.method_7919());
      var10002 = 7476717810028412444L;
      return var3 / (float)var0.method_7936();
   }

   public static boolean isMeleeWeapon(class_1799 var0) {
      long var1 = a ^ 61169119181533L;
      int var10002 = 1;
      var10002 = (boolean)1;
      int var10003 = 4 ^ 5;
      var10002 = 4 ^ 5;
      int var10001 = 4 ^ 5;
      int var10006 = 3 >> 1;
      return a<"p">(var0, (boolean)var10003, (boolean)var10001, (boolean)var10002, (boolean)(3 >> 1), 577067474996069160L, var1);
   }

   public static boolean isTrident(class_1799 var0) {
      long var1 = a ^ 13343155760478L;
      long var10001 = -6952066767419783956L;
      long var10002 = -6952953070055418422L;
      return var0.method_31574(class_1802.field_8547);
   }

   public static boolean isElytra(class_1799 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/utils/ItemUtils.a J
      // 03: ldc2_w 119275191191124
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8397732400992161460
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/utils/ItemUtils.ү ()Ljava/lang/String;
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w 8398450493647166075
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getstatic net/minecraft/class_9334.field_54196 Lnet/minecraft/class_9331;
      // 1c: ldc2_w 8400701340389178407
      // 1f: lload 1
      // 20: pop2
      // 21: pop2
      // 22: checkcast net/minecraft/class_9331
      // 25: invokeinterface net/minecraft/class_9322.method_57826 (Lnet/minecraft/class_9331;)Z 2
      // 2a: aload 3
      // 2b: ifnonnull 98
      // 2e: ifeq 94
      // 31: goto 41
      // 34: ldc2_w 8399980272579646182
      // 37: lload 1
      // 38: pop2
      // 39: pop2
      // 3a: checkcast net/minecraft/class_151
      // 3d: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 40: athrow
      // 41: aload 0
      // 42: ldc2_w 8399843985152440492
      // 45: lload 1
      // 46: pop2
      // 47: pop2
      // 48: getstatic net/minecraft/class_9334.field_54197 Lnet/minecraft/class_9331;
      // 4b: ldc2_w 8400701340389178407
      // 4e: lload 1
      // 4f: pop2
      // 50: pop2
      // 51: checkcast net/minecraft/class_9331
      // 54: invokeinterface net/minecraft/class_9322.method_57826 (Lnet/minecraft/class_9331;)Z 2
      // 59: aload 3
      // 5a: ifnonnull 98
      // 5d: goto 6d
      // 60: ldc2_w 8399980272579646182
      // 63: lload 1
      // 64: pop2
      // 65: pop2
      // 66: checkcast net/minecraft/class_151
      // 69: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6c: athrow
      // 6d: ifeq 94
      // 70: goto 80
      // 73: ldc2_w 8399980272579646182
      // 76: lload 1
      // 77: pop2
      // 78: pop2
      // 79: checkcast net/minecraft/class_151
      // 7c: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7f: athrow
      // 80: bipush 3
      // 81: bipush 1
      // 82: ishr
      // 83: dup
      // 84: dup
      // 85: pop2
      // 86: ireturn
      // 87: ldc2_w 8399980272579646182
      // 8a: lload 1
      // 8b: pop2
      // 8c: pop2
      // 8d: checkcast net/minecraft/class_151
      // 90: invokestatic org/rusherhack/client/api/utils/ItemUtils.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 93: athrow
      // 94: bipush 0
      // 95: bipush 1
      // 96: dup
      // 97: pop2
      // 98: ireturn
   }

   public static void Е(String var0) {
      ý = var0;
   }

   public static String ү() {
      return ý;
   }

   static {
      long var0 = a ^ 48579771800183L;
      a();
      long var10000 = 2930151707516162711L;
      if (ү() != null) {
         long var10001 = 2933811557653818599L;
         Е("LZKMdb");
      }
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
               case 0 -> 30;
               case 1 -> 47;
               case 2 -> 34;
               case 3 -> 48;
               case 4 -> 13;
               case 5 -> 3;
               case 6 -> 55;
               case 7 -> 10;
               case 8 -> 29;
               case 9 -> 8;
               case 10 -> 51;
               case 11 -> 9;
               case 12 -> 4;
               case 13 -> 57;
               case 14 -> 19;
               case 15 -> 50;
               case 16 -> 42;
               case 17 -> 23;
               case 18 -> 60;
               case 19 -> 52;
               case 20 -> 15;
               case 21 -> 37;
               case 22 -> 33;
               case 23 -> 1;
               case 24 -> 40;
               case 25 -> 54;
               case 26 -> 2;
               case 27 -> 32;
               case 28 -> 14;
               case 29 -> 44;
               case 30 -> 5;
               case 31 -> 27;
               case 32 -> 43;
               case 33 -> 62;
               case 34 -> 12;
               case 35 -> 45;
               case 36 -> 36;
               case 37 -> 31;
               case 38 -> 20;
               case 39 -> 38;
               case 40 -> 61;
               case 41 -> 53;
               case 42 -> 24;
               case 43 -> 26;
               case 44 -> 56;
               case 45 -> 59;
               case 46 -> 18;
               case 47 -> 46;
               case 48 -> 39;
               case 49 -> 21;
               case 50 -> 63;
               case 51 -> 16;
               case 52 -> 17;
               case 53 -> 28;
               case 54 -> 11;
               case 55 -> 58;
               case 56 -> 0;
               case 57 -> 35;
               case 58 -> 25;
               case 59 -> 7;
               case 60 -> 6;
               case 61 -> 41;
               case 62 -> 22;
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
      b[0] = "LfML^\u0018P|O\u0010D\f@\u007f\u0004\u0001@\u0004Fz^LM\u001dJ:_\u0016E\u0001P:c\u0016I\u0000v`C\u000e_";
      b[1] = "*Jq2b\"!E`}\u001f:2Bi4";
      b[2] = "3L7P\u001f13L \f\u0013>)\u0007 \u0012\u0013+.vpJJa";
      b[3] = "[@76k\t[@ jg\u0006A\u000b tg\u0013Fzu 0R";
      b[4] = "E\\\u000ej1:E\\\u00196=5_\u0017\u0019(= XfKsej";
      b[5] = boolean.class;
      c[5] = "java/lang/Boolean";
      b[6] = "B\u0007\u0010F\u0005VB\u0007\u0007\u001a\tYXL\u0007\u0004\tL_=U]Y";
      b[7] = int.class;
      c[7] = "java/lang/Integer";
      b[8] = void.class;
      c[8] = "java/lang/Void";
      b[9] = "9*\u001bcE\n9*\f?I\u0005#a\f!I\u0010$\u0010]~\u001fR";
      b[10] = "|\u0010UFJPw\u001fD\t+^|\u0014@S";
      b[11] = "^EZ5S\u001f^EMi_\u0010D\u000eMw_\u0005C\u007f\u0017(\rG";
      b[12] = "b\r[\u001flob\rLC``xFL]`u\u007f7\u0016\u000222";
      b[13] = "\u0011\u001cc\u0003,R\u0011\u001ct_ ]\u000bWtA H\f&.\u001fy\u0003";
      b[14] = "\u0017=p\u001aG\"\t5jU*8\u00110c\u0018\u001d>\u00122u";
      b[15] = "LYyeY\u0006RQc*;\u001aUL";
      b[16] = "]Cer\u0010d]Cr.\u001ckG\br0\u001c~@y dM?";
      b[17] = "\u0004!yrV:\u0004!n.Z5\u001ejn0Z \u0019\u001b<k\u0002a";
      b[18] = "\u0014\f\u0015@)l\u0014\f\u0002\u001c%c\u000eG\u0002\u0002%v\t6X\\|0";
      b[19] = "H&\u0012>paH&\u0005b|nRm\u0005||{U\u001c_\"%=\u0002 \nqn{yzT(*";
      b[20] = "l3Mrj9l3Z.f6vxZ0f#q\t\bo5b";
      b[21] = "q\fa\u001b\u001d'}\u0004`PT+}\u000eaZ\u0014fq\f`Y\u001f+fMDT\t _\u0016`A\u0013%s\u0013";
      b[22] = "?ej\u0017Vs!mpX1r0v}\u0002\u0017t";
      b[23] = "Rwe'b<Rwr{n3H<ren&OM'17e";
      b[24] = "\b'3x`&\b'$$l)\u0012l$:l<\u0015\u001d~d:{";
      b[25] = "r&s\u0014QUr&dH]ZhmdV]Oo\u001c6\t\f\b";
      b[26] = "z\u001d5{:hz\u001d\"'6g`V\"96rg'pef8&";
      b[27] = "tRN\u0019\bvtRYE\u0004yn\u0019Y[\u0004lih\u0003\u0003W+";
      b[28] = "}f\u0015;\"X}f\u0002g.Wg-\u0002y.B`\\S#w\u0001";
      b[29] = "R\u001ci-#rR\u001c~q/}HW~o/hO&,0~\"";
      b[30] = char.class;
      c[30] = "java/lang/Character";
      b[31] = "u\bG\u00124-uIA\u001a^/&DF\u00112\u001dr\u0000\u001cOeJvZM\u0011# &\bG\u0019^utQX\rb'uXMv`z*\\L\u0011`;,T&";
      b[32] = "lpvD\u0011P4q(B,Z`pq\\@h0<-\u0001\u0012?ona\u0000SNt|lC,\u000305zIL\u0002n}|;";
      b[33] = "i\"{R#\fw}b,8U|;BPS\bw*lQ9X% d,7\bx\"a]:\\\u007f=\u000b";
      b[34] = "u(83\t2~1x5b+\"*%k\u000e\u0019rf{=^N\u007f?4g]63k97bqp?;w^#q6.\f";
      b[35] = "\u001fHb\u000f'NFE`\u001a\\MGBc\r\u000b\u001f\u0016\u00156]\\\u0019EW~^.X@Q}";
      b[36] = "5\u000bdq\u0014\tl\u0006fdo\nm\u0001es8X<V0\"o^o\u0014x \u001d\u001fj\u0012{";
      b[37] = "\t>}\u0001P\u0006\t\u007f{\t:\u001aV|qe\u0007\u0003\\ia\u000fWQVa\u001c";
      b[38] = "\u001b\u001cXv\u0019\u000bB\u0011Zcb\bC\u0016Yt5Z\u0018E\u0004!b\\A\u0003D'\u0010\u001dD\u0005G";
      b[39] = "?SiGO02X*8NpOPjDUb\u0002\u000eeE\u0010`~\u0005|\u0005\u0016\u000b>\t\"S]k?WjU/";
      b[40] = "v[,'\u000b\u001e/V.2p\u001d.Q-%'O\u007f\u0006xwpI,D0v\u0002\b)B3";
      b[41] = "\u00117\u000f\u0013/\u0002@{\t\u0010\u0013\u0005\u0004'\u0014\u0002o\u0003\u0002J\u0000\u0011\"\u0004\u001d7T\u000b/\\x";
      b[42] = "T]MJ\u0002!C\u001aU\u001dbt@\tGQ\u000f\u001fT]MJ\u0002!C\u001aU\u001db";
      b[43] = "x\u0015A<d{&H\tv\u0019|$\u000fP+uNtL\f}#\u0019wCQ(s~w\u0002W \u0019'u\rO '~vOPL";
      b[44] = "'\u0003G1g_z\n^:\u001cWv\tJ8K\u0004+]\u001fk\u001c\t~\u0015EkdE*\u0018\u0015";
      b[45] = "2md\u007fV*28q./.<zouC\u001co=1(\u0013Kkxr-D7`a2+/++dp#Qtoh5\u0012\u0013vhm}r\u0012( k\u000f";
      b[46] = "S\u0018k\u0011yw^\u0013(npLR\u001dt\u001fvq\u0015\u001ec\u0001\u0019p\f\u0012h\u0001$7\u000f\u0005vn";
      b[47] = "O(\bFr\u000eB#K9sN7&\u0011T\u0012\u000f\f2ERn\u0004\u0015rC9.\bK$\bY/V\u0003\"z";
      b[48] = "\u0018p\f\u007fk\fA}\u000ej\u0010\u000f@z\r}G]\u001b)P-\u0010[Bo\u0010.b\u001aGi\u0013";
      b[49] = "\u0016dEJ\u0019S\u001d}\u0005LrJAfX\u0012\u001ex\u0011%\bOL/\u001csI\u001eMWP'DNr\u0013\u0011#S\u0007\u0012\u0012OkUu";
      b[50] = "\u0015k\u0001\u00178\u0016\u0018`Bhх-To\u0003\u0016(\u0014J0\u001ahf\u0011Vs\u001fV?\u0012\u0014ls";
      b[51] = "F6\u00166B\u001fK=UIC_ .\u00033N$A/\u0019vIXJ6Yp\"\u0018Fh\u000f;B\u0019\u0018 \tI";
      b[52] = "S9\u00010yqD`\u0001r\u0016rX3\u0002 A \bn_p\u0016w\u0007>\\ .g\u0005o[";
      b[53] = "LxntS5\u0015ula(6\u0014rov\u007fdE%:%(b\u0016gr%Z#\u0013aq";
      b[54] = ">\\gw<\r`\u0001/=A\u0001nWrk\u0016S>\u0001-7AQ?[rm&Q~]z";
      b[55] = ";=\u001ecP'0$^e;>l?\u0003;W\f>rXb;fc(\u0004!Q61\"\f\\";
      b[56] = "\u0017k<&\u001c\u001e\u001a`\u007fY\u001d^c|#YF[W3%%MB\u00175NeA\u001cA~.d\u001fTG\f";
      b[57] = "\u001d\u001dj/$\u0011K\u0013fkTF\u0016\u001bo\u0007n\u0016@A\u0017?+AO\u0014u*.G\u0018~";
      b[58] = "n\u007f5~.Mp ,\u0000:\u0019ts9`^Ipw\"}4\u0019\"}*\u0000";
      b[59] = "WO\u0017\u000f2\u001bSN\u0018EJJ[J\u0001\"p\u001a\r\u0014y\u001c7@D\u0013\u001fM{FG/";
      b[60] = "\u0012\u001c\u0019R\u0011\"\u0016\u001d\u0016\u0018iv\u0018\u0011\u0013D>$HGM\u0016is\u0019\u0012\rPSw\u0018\u001dG";
      b[61] = "q\u0019[K3:|\u0012\u001842z\u0010\u0004HX>g0~\u0013J.>'\u0002\u0018Sn8LB\u0014\r8s,CJE>\u0001";
      b[62] = "YAm]t?\u0004HtV\u000f7\bK`TXeX\u0018>\u0002\u000fi\u0000Wo\u0007w%TZ?";
      b[63] = "l\u0002\rk}?:\f\u0001/\rhg\u0004\bC781_py7zbQM}\u007f?ba";
      b[64] = "c\b\u0007eg*h\u0011Gc\f88\u001b\u001e6[faMEZ6($I\u0011&=1dO";
      b[65] = "en\u000f<\u0019Bb5\u00135 Fcn\u000b\f\u001b\u0014;7s;ZO{:\rd\u001eC>\u000b";
      b[66] = "+\u001f.@\u00072\u007f\u0005#\u0018b)(\u0015c ]p,\u001bd\u001c\u000fq%\u000e\u001f";
      b[67] = "D6CG`K\u001brO\u0002Q[E!ET\u0006\u000b\u001ds\u001d81OF3\u0010Fn\u000bJv";
      b[68] = "\u0019\u0001&?\\#@\f$*' A\u000b'=pr\u001aXzk'tC\u001e:nU5F\u00189";
      b[69] = "-\u000b^o;i&\u0012\u001eiPpz\tC7<B,L\u001eol\u0015|KCj<-lI\u0012mP)*LH\"0(t\u0004NP";
      b[70] = "\n{\u000e\u0000lM\u0007pM\u007fm\rmu\u001a\u0010a\u001ahq\u0015\u0007k\u00107&\u0002\u00023\u001dK-\u001bB5v\u000b!E\u0014~\u0016\n\u007f\r\u0012\fJ\n%\u0017\rlKTm\u0011\u007f0K\u000ew\u000e\u001f1\u0015Fq|C1O\\n\u001cBo\u0007Z\u001c";
      b[71] = "mN|`t\u00059Tq8\u0011\u0018jO\u000bma\u0004\u0003\bp9z\nc\t.q|x";
      b[72] = "?~Lj\r\u00134g\flf\nh|Q2\n880\u000fd[o5i@>Y\u0017y=MnfP:iO.Z\u0002;`ZUYPl~Ji\u000bQek1";
      b[73] = "1\u007f\fs`\u0019<tO\faYIu\u001aam}aq\u0006kf\"6f\u00033k^=\u007fC5\u0000\u001e1!\u0015~`\u001foi\u0013\f<\u001f5s\fl=A}u~0=\u001bgj\u001e1cSa\u0018B19I~xCoqO\f$C5kPl%\u001d}m\"";
      b[74] = "\n\u007f\".N\u0015\u001d&\"l!\u0016\u0001u!>vH[)tRJF\u0000\")jZDQ%";
      b[75] = "a8?,\u001a!<1&'a)022%6zigivaw8.=v\u0019;l#m";
      b[76] = "\u00163 c1cG\u007f&`\rl\u0013\"A$2l\u00015}v3e\u0014N}&4n\r.|x|h\u007f";
      b[77] = "S-\u0014\u0014gvDj\fC\u00070@hwL8!CoK\u001e9(V\u0014HLn6F(\u001aMg#=(JJl:])\u0014\u0002jH";
      b[78] = "I_\n\"TFDTI]ғ}\b[\b#DD\u0016\u0004\u0011]";
      b[79] = "\u0002ax&JU]%tc{F\u001bfs=\u0000+]$s'\u0000\u0017\u000f%z2{\u0017_\"q+\u001b\u0016\u0001jwY";
      b[80] = "{|\\R`\u001fpe\u001cT\u000b\u0006,~A\ng4z;\u001cR0c{aY\u00144\u0011:d_\u0017\u000b_|;J\u001fk^\"sLm";
      b[81] = "x^e\u00135%%W|\u0018N-)Th\u001a\u0019~t\u0000=HNs!HgI6?uE7";
      b[82] = "\u0003[#KX.\u0014\u0002#\t7-\bQ [`sP\u0004~7\\}\t\u0006(\u000fL\u007fX\u0001";
      b[83] = "[\u007f:uG2Pfzs,+\f}'-@\u0019^0~{,s\u0003j 7F#Q`(J";
      b[84] = "\\gqI\u0017|\u0001nhBlt\rm|@;&]>#\u0012l*\u0005qs\u0013\u0014fQ|#";
      b[85] = "`\r\u00152NI6\u0003\u0019v>\u001ek\u000b\u0010\u001a\u0004N=Sh#O\n|\u0017Q3O\nwn";
      b[86] = "$\rFTv(0^\u0015\\\u0017:(H\u0000KS66L|Sj65\f\u001a\u0002&060";
      b[87] = "\u001be3n\u0007>\u000e`59m9\u0019f?7\u0001\u000bI%e`S\\\u0014`=/\\\"K$1jm`I#4\"\ra\u0017k2P";
      b[88] = "\u0019ZW\u001a~\u0007\u000e\u0003WX\u0011\u0004\u0012PT\nFZN\u0001\u000ffzT\u0013\u0007\\^jVB\u0000";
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
               var12 = b(731520288357456L, 0L);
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
               var23 = b(731520288357456L, 0L);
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
               var23 = b(731520288357456L, 0L);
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
         if (var8 != 'C' && var8 != 225 && var8 != 'M' && var8 != 214) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 196) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'p') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'C') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 225) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'M') {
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
         throw new RuntimeException("org/rusherhack/client/api/utils/ItemUtils" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
