package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_1429;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.event.listener.EventListener;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

public final class C_E86424 extends Command implements EventListener {
   private int Д;
   private double ů;
   private class_1429 Į;
   private final List<class_1297> Ч;
   private static final long b = C_D10D50.a(-82291125192686486L, 1201305001959936457L, MethodHandles.lookup().lookupClass()).a(48048940953882L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[104];
   private static final String[] i = new String[104];

   @Override
   public boolean isListening() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_E86424.b J
      // 03: ldc2_w 130460903615021
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4819241632248606262
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_AF7537.ʇ ()Ljava/lang/String;
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w -4827676559504301675
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/impl/C_E86424.Ч Ljava/util/List;
      // 1c: ldc2_w -4826222811902003659
      // 1f: lload 1
      // 20: pop2
      // 21: pop2
      // 22: invokeinterface java/util/List.isEmpty ()Z 1
      // 27: aload 3
      // 28: ifnull 56
      // 2b: ifne 52
      // 2e: goto 3e
      // 31: ldc2_w -4827299724514497225
      // 34: lload 1
      // 35: pop2
      // 36: pop2
      // 37: checkcast net/minecraft/class_151
      // 3a: invokestatic org/rusherhack/client/impl/C_E86424.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3d: athrow
      // 3e: bipush 5
      // 3f: bipush 2
      // 40: ishr
      // 41: dup
      // 42: dup
      // 43: pop2
      // 44: ireturn
      // 45: ldc2_w -4827299724514497225
      // 48: lload 1
      // 49: pop2
      // 4a: pop2
      // 4b: checkcast net/minecraft/class_151
      // 4e: invokestatic org/rusherhack/client/impl/C_E86424.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 51: athrow
      // 52: bipush 0
      // 53: bipush 1
      // 54: dup
      // 55: pop2
      // 56: ireturn
   }

   private class_1429 Ǘ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_E86424.b J
      // 003: ldc2_w 97716055172284
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 6
      // 00b: ldc2_w 8327071309902946139
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/C_AF7537.ʇ ()Ljava/lang/String;
      // 014: ldc2_w 20.0
      // 017: dstore 4
      // 019: aconst_null
      // 01a: astore 8
      // 01c: astore 3
      // 01d: aload 6
      // 01f: ldc2_w 8327590874096922372
      // 022: lload 1
      // 023: pop2
      // 024: pop2
      // 025: getfield org/rusherhack/client/impl/C_E86424.Ч Ljava/util/List;
      // 028: ldc2_w 8326192221435622399
      // 02b: lload 1
      // 02c: pop2
      // 02d: pop2
      // 02e: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 033: astore 7
      // 035: aload 7
      // 037: ldc2_w 8329357048522772073
      // 03a: lload 1
      // 03b: pop2
      // 03c: pop2
      // 03d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 042: ifeq 1a2
      // 045: aload 7
      // 047: ldc2_w 8328345859084982061
      // 04a: lload 1
      // 04b: pop2
      // 04c: pop2
      // 04d: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 052: checkcast net/minecraft/class_1297
      // 055: dup
      // 056: astore 0
      // 057: instanceof net/minecraft/class_1429
      // 05a: aload 3
      // 05b: ifnull 093
      // 05e: ifeq 07c
      // 061: goto 071
      // 064: ldc2_w 8327386617155691430
      // 067: lload 1
      // 068: pop2
      // 069: pop2
      // 06a: checkcast net/minecraft/class_151
      // 06d: invokestatic org/rusherhack/client/impl/C_E86424.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 070: athrow
      // 071: aload 0
      // 072: checkcast net/minecraft/class_1429
      // 075: astore 9
      // 077: aload 6
      // 079: goto 099
      // 07c: aload 6
      // 07e: ldc2_w 8327590874096922372
      // 081: lload 1
      // 082: pop2
      // 083: pop2
      // 084: getfield org/rusherhack/client/impl/C_E86424.Ч Ljava/util/List;
      // 087: aload 0
      // 088: ldc2_w 8328070981607100411
      // 08b: lload 1
      // 08c: pop2
      // 08d: pop2
      // 08e: invokeinterface java/util/List.remove (Ljava/lang/Object;)Z 2
      // 093: pop
      // 094: aload 7
      // 096: goto 037
      // 099: aload 9
      // 09b: ldc2_w 8325482948204934622
      // 09e: lload 1
      // 09f: pop2
      // 0a0: pop2
      // 0a1: checkcast net/minecraft/class_1429
      // 0a4: invokevirtual org/rusherhack/client/impl/C_E86424.ä (Lnet/minecraft/class_1429;)Z
      // 0a7: aload 3
      // 0a8: ifnull 138
      // 0ab: ifeq 111
      // 0ae: goto 0be
      // 0b1: ldc2_w 8327386617155691430
      // 0b4: lload 1
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: checkcast net/minecraft/class_151
      // 0ba: invokestatic org/rusherhack/client/impl/C_E86424.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0bd: athrow
      // 0be: ldc2_w 8329627776021078375
      // 0c1: lload 1
      // 0c2: pop2
      // 0c3: pop2
      // 0c4: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0c7: ldc2_w 8328768956174404464
      // 0ca: lload 1
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0d0: aload 0
      // 0d1: ldc2_w 8329567854877077903
      // 0d4: lload 1
      // 0d5: pop2
      // 0d6: pop2
      // 0d7: checkcast net/minecraft/class_1297
      // 0da: invokevirtual net/minecraft/class_1297.method_5739 (Lnet/minecraft/class_1297;)F
      // 0dd: f2d
      // 0de: aload 6
      // 0e0: ldc2_w 8328925439929584872
      // 0e3: lload 1
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: getfield org/rusherhack/client/impl/C_E86424.ů D
      // 0e9: dcmpl
      // 0ea: aload 3
      // 0eb: ifnull 175
      // 0ee: goto 0fe
      // 0f1: ldc2_w 8327386617155691430
      // 0f4: lload 1
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: checkcast net/minecraft/class_151
      // 0fa: invokestatic org/rusherhack/client/impl/C_E86424.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fd: athrow
      // 0fe: ifle 13e
      // 101: goto 111
      // 104: ldc2_w 8327386617155691430
      // 107: lload 1
      // 108: pop2
      // 109: pop2
      // 10a: checkcast net/minecraft/class_151
      // 10d: invokestatic org/rusherhack/client/impl/C_E86424.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 110: athrow
      // 111: aload 6
      // 113: ldc2_w 8327590874096922372
      // 116: lload 1
      // 117: pop2
      // 118: pop2
      // 119: getfield org/rusherhack/client/impl/C_E86424.Ч Ljava/util/List;
      // 11c: aload 0
      // 11d: ldc2_w 8328070981607100411
      // 120: lload 1
      // 121: pop2
      // 122: pop2
      // 123: invokeinterface java/util/List.remove (Ljava/lang/Object;)Z 2
      // 128: goto 138
      // 12b: ldc2_w 8327386617155691430
      // 12e: lload 1
      // 12f: pop2
      // 130: pop2
      // 131: checkcast net/minecraft/class_151
      // 134: invokestatic org/rusherhack/client/impl/C_E86424.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 137: athrow
      // 138: pop
      // 139: aload 7
      // 13b: goto 037
      // 13e: ldc2_w 8329627776021078375
      // 141: lload 1
      // 142: pop2
      // 143: pop2
      // 144: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 147: ldc2_w 8328768956174404464
      // 14a: lload 1
      // 14b: pop2
      // 14c: pop2
      // 14d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 150: aload 0
      // 151: ldc2_w 8329567854877077903
      // 154: lload 1
      // 155: pop2
      // 156: pop2
      // 157: checkcast net/minecraft/class_1297
      // 15a: invokevirtual net/minecraft/class_1297.method_5739 (Lnet/minecraft/class_1297;)F
      // 15d: f2d
      // 15e: aload 3
      // 15f: ifnull 198
      // 162: dload 4
      // 164: dcmpg
      // 165: goto 175
      // 168: ldc2_w 8327386617155691430
      // 16b: lload 1
      // 16c: pop2
      // 16d: pop2
      // 16e: checkcast net/minecraft/class_151
      // 171: invokestatic org/rusherhack/client/impl/C_E86424.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 174: athrow
      // 175: ifge 035
      // 178: ldc2_w 8329627776021078375
      // 17b: lload 1
      // 17c: pop2
      // 17d: pop2
      // 17e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 181: ldc2_w 8328768956174404464
      // 184: lload 1
      // 185: pop2
      // 186: pop2
      // 187: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 18a: aload 0
      // 18b: ldc2_w 8329567854877077903
      // 18e: lload 1
      // 18f: pop2
      // 190: pop2
      // 191: checkcast net/minecraft/class_1297
      // 194: invokevirtual net/minecraft/class_1297.method_5739 (Lnet/minecraft/class_1297;)F
      // 197: f2d
      // 198: dstore 4
      // 19a: aload 9
      // 19c: astore 8
      // 19e: aload 3
      // 19f: ifnonnull 035
      // 1a2: aload 8
      // 1a4: areturn
   }

   private boolean Ή(class_1297 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_E86424.b J
      // 03: ldc2_w 91775630561374
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 5146972927983791033
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_AF7537.ʇ ()Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: astore 5
      // 16: aload 1
      // 17: instanceof net/minecraft/class_1429
      // 1a: aload 4
      // 1c: ifnull 3f
      // 1f: ifeq 3b
      // 22: goto 32
      // 25: ldc2_w 5148416628373985092
      // 28: lload 2
      // 29: pop2
      // 2a: pop2
      // 2b: checkcast net/minecraft/class_151
      // 2e: invokestatic org/rusherhack/client/impl/C_E86424.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 31: athrow
      // 32: aload 1
      // 33: checkcast net/minecraft/class_1429
      // 36: dup
      // 37: astore 0
      // 38: goto 40
      // 3b: bipush 0
      // 3c: bipush 1
      // 3d: dup
      // 3e: pop2
      // 3f: ireturn
      // 40: ldc2_w 5146535169354684532
      // 43: lload 2
      // 44: pop2
      // 45: pop2
      // 46: invokevirtual net/minecraft/class_1429.method_6482 ()Z
      // 49: aload 4
      // 4b: ifnull ab
      // 4e: ifeq a7
      // 51: goto 61
      // 54: ldc2_w 5148416628373985092
      // 57: lload 2
      // 58: pop2
      // 59: pop2
      // 5a: checkcast net/minecraft/class_151
      // 5d: invokestatic org/rusherhack/client/impl/C_E86424.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 60: athrow
      // 61: aload 0
      // 62: ldc2_w 5147113546058262405
      // 65: lload 2
      // 66: pop2
      // 67: pop2
      // 68: invokevirtual net/minecraft/class_1296.method_6109 ()Z
      // 6b: aload 4
      // 6d: ifnull ab
      // 70: goto 80
      // 73: ldc2_w 5148416628373985092
      // 76: lload 2
      // 77: pop2
      // 78: pop2
      // 79: checkcast net/minecraft/class_151
      // 7c: invokestatic org/rusherhack/client/impl/C_E86424.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7f: athrow
      // 80: ifne a7
      // 83: goto 93
      // 86: ldc2_w 5148416628373985092
      // 89: lload 2
      // 8a: pop2
      // 8b: pop2
      // 8c: checkcast net/minecraft/class_151
      // 8f: invokestatic org/rusherhack/client/impl/C_E86424.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 92: athrow
      // 93: bipush 2
      // 94: bipush 3
      // 95: ixor
      // 96: dup
      // 97: dup
      // 98: pop2
      // 99: ireturn
      // 9a: ldc2_w 5148416628373985092
      // 9d: lload 2
      // 9e: pop2
      // 9f: pop2
      // a0: checkcast net/minecraft/class_151
      // a3: invokestatic org/rusherhack/client/impl/C_E86424.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a6: athrow
      // a7: bipush 0
      // a8: bipush 1
      // a9: dup
      // aa: pop2
      // ab: ireturn
   }

   private boolean լ(class_1429 param1, class_1799 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_E86424.b J
      // 003: ldc2_w 135691123654496
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -1705860909015759737
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_AF7537.ʇ ()Ljava/lang/String;
      // 011: astore 5
      // 013: aload 0
      // 014: aload 2
      // 015: astore 0
      // 016: astore 2
      // 017: aload 1
      // 018: instanceof net/minecraft/class_1496
      // 01b: aload 5
      // 01d: ifnull 10c
      // 020: ifeq 0fe
      // 023: goto 033
      // 026: ldc2_w -1707724402192238470
      // 029: lload 3
      // 02a: pop2
      // 02b: pop2
      // 02c: checkcast net/minecraft/class_151
      // 02f: invokestatic org/rusherhack/client/impl/C_E86424.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 032: athrow
      // 033: aload 1
      // 034: checkcast net/minecraft/class_1496
      // 037: ldc2_w -1709748331696840693
      // 03a: lload 3
      // 03b: pop2
      // 03c: pop2
      // 03d: invokevirtual net/minecraft/class_1496.method_6727 ()Z
      // 040: aload 5
      // 042: ifnull 0fd
      // 045: goto 055
      // 048: ldc2_w -1707724402192238470
      // 04b: lload 3
      // 04c: pop2
      // 04d: pop2
      // 04e: checkcast net/minecraft/class_151
      // 051: invokestatic org/rusherhack/client/impl/C_E86424.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 054: athrow
      // 055: ifeq 0f9
      // 058: goto 068
      // 05b: ldc2_w -1707724402192238470
      // 05e: lload 3
      // 05f: pop2
      // 060: pop2
      // 061: checkcast net/minecraft/class_151
      // 064: invokestatic org/rusherhack/client/impl/C_E86424.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 067: athrow
      // 068: aload 0
      // 069: ldc2_w -1708537482959008815
      // 06c: lload 3
      // 06d: pop2
      // 06e: pop2
      // 06f: getstatic net/minecraft/class_1802.field_8463 Lnet/minecraft/class_1792;
      // 072: ldc2_w -1708260012393844473
      // 075: lload 3
      // 076: pop2
      // 077: pop2
      // 078: checkcast net/minecraft/class_1792
      // 07b: invokevirtual net/minecraft/class_1799.method_31574 (Lnet/minecraft/class_1792;)Z
      // 07e: aload 5
      // 080: ifnull 0f8
      // 083: goto 093
      // 086: ldc2_w -1707724402192238470
      // 089: lload 3
      // 08a: pop2
      // 08b: pop2
      // 08c: checkcast net/minecraft/class_151
      // 08f: invokestatic org/rusherhack/client/impl/C_E86424.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 092: athrow
      // 093: ifne 0e4
      // 096: goto 0a6
      // 099: ldc2_w -1707724402192238470
      // 09c: lload 3
      // 09d: pop2
      // 09e: pop2
      // 09f: checkcast net/minecraft/class_151
      // 0a2: invokestatic org/rusherhack/client/impl/C_E86424.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a5: athrow
      // 0a6: aload 0
      // 0a7: ldc2_w -1709797491057157461
      // 0aa: lload 3
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: getstatic net/minecraft/class_1802.field_8071 Lnet/minecraft/class_1792;
      // 0b0: ldc2_w -1708260012393844473
      // 0b3: lload 3
      // 0b4: pop2
      // 0b5: pop2
      // 0b6: checkcast net/minecraft/class_1792
      // 0b9: invokevirtual net/minecraft/class_1799.method_31574 (Lnet/minecraft/class_1792;)Z
      // 0bc: aload 5
      // 0be: ifnull 0fd
      // 0c1: goto 0d1
      // 0c4: ldc2_w -1707724402192238470
      // 0c7: lload 3
      // 0c8: pop2
      // 0c9: pop2
      // 0ca: checkcast net/minecraft/class_151
      // 0cd: invokestatic org/rusherhack/client/impl/C_E86424.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d0: athrow
      // 0d1: ifeq 0f9
      // 0d4: goto 0e4
      // 0d7: ldc2_w -1707724402192238470
      // 0da: lload 3
      // 0db: pop2
      // 0dc: pop2
      // 0dd: checkcast net/minecraft/class_151
      // 0e0: invokestatic org/rusherhack/client/impl/C_E86424.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e3: athrow
      // 0e4: bipush 1
      // 0e5: dup
      // 0e6: dup
      // 0e7: pop2
      // 0e8: goto 0f8
      // 0eb: ldc2_w -1707724402192238470
      // 0ee: lload 3
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: checkcast net/minecraft/class_151
      // 0f4: invokestatic org/rusherhack/client/impl/C_E86424.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f7: athrow
      // 0f8: ireturn
      // 0f9: bipush 0
      // 0fa: bipush 1
      // 0fb: dup
      // 0fc: pop2
      // 0fd: ireturn
      // 0fe: aload 1
      // 0ff: aload 0
      // 100: ldc2_w -1707198496093495792
      // 103: lload 3
      // 104: pop2
      // 105: pop2
      // 106: checkcast net/minecraft/class_1799
      // 109: invokevirtual net/minecraft/class_1429.method_6481 (Lnet/minecraft/class_1799;)Z
      // 10c: ireturn
   }

   @CommandExecutor
   @CommandExecutor$Argument({"range"})
   private String ʨ(Optional<Double> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_E86424.b J
      // 003: ldc2_w 32777116872008
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -397453472838642001
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_AF7537.ʇ ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: ldc2_w -401790940552943469
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 020: aload 4
      // 022: ifnull 05a
      // 025: ldc2_w -398537581007865072
      // 028: lload 2
      // 029: pop2
      // 02a: pop2
      // 02b: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 02e: ifnull 07b
      // 031: goto 041
      // 034: ldc2_w -404031959631549870
      // 037: lload 2
      // 038: pop2
      // 039: pop2
      // 03a: checkcast net/minecraft/class_151
      // 03d: invokestatic org/rusherhack/client/impl/C_E86424.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 040: athrow
      // 041: ldc2_w -401790940552943469
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 04a: goto 05a
      // 04d: ldc2_w -404031959631549870
      // 050: lload 2
      // 051: pop2
      // 052: pop2
      // 053: checkcast net/minecraft/class_151
      // 056: invokestatic org/rusherhack/client/impl/C_E86424.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 059: athrow
      // 05a: ldc2_w -404763025888116092
      // 05d: lload 2
      // 05e: pop2
      // 05f: pop2
      // 060: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 063: aload 4
      // 065: ifnull 0b7
      // 068: ifnonnull 0a5
      // 06b: goto 07b
      // 06e: ldc2_w -404031959631549870
      // 071: lload 2
      // 072: pop2
      // 073: pop2
      // 074: checkcast net/minecraft/class_151
      // 077: invokestatic org/rusherhack/client/impl/C_E86424.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07a: athrow
      // 07b: new org/rusherhack/core/command/exceptions/ValidationException
      // 07e: dup
      // 07f: sipush 18686
      // 082: ldc2_w 2556527274506288071
      // 085: lload 2
      // 086: lxor
      // 087: pop2
      // 088: pop
      // 089: ldc "You must be in-game to use this command."
      // 08b: ldc2_w -404062297118245638
      // 08e: lload 2
      // 08f: pop2
      // 090: pop2
      // 091: checkcast java/lang/String
      // 094: invokespecial org/rusherhack/core/command/exceptions/ValidationException.<init> (Ljava/lang/String;)V
      // 097: athrow
      // 098: ldc2_w -404031959631549870
      // 09b: lload 2
      // 09c: pop2
      // 09d: pop2
      // 09e: checkcast net/minecraft/class_151
      // 0a1: invokestatic org/rusherhack/client/impl/C_E86424.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a4: athrow
      // 0a5: ldc2_w -401790940552943469
      // 0a8: lload 2
      // 0a9: pop2
      // 0aa: pop2
      // 0ab: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ae: ldc2_w -404763025888116092
      // 0b1: lload 2
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0b7: aload 4
      // 0b9: ifnull 118
      // 0bc: ldc2_w -398245656111550631
      // 0bf: lload 2
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: invokevirtual net/minecraft/class_1657.method_68878 ()Z
      // 0c5: ifeq 102
      // 0c8: goto 0d8
      // 0cb: ldc2_w -404031959631549870
      // 0ce: lload 2
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: checkcast net/minecraft/class_151
      // 0d4: invokestatic org/rusherhack/client/impl/C_E86424.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d7: athrow
      // 0d8: new org/rusherhack/core/command/exceptions/ValidationException
      // 0db: dup
      // 0dc: sipush 22249
      // 0df: ldc2_w 5176155976957715925
      // 0e2: lload 2
      // 0e3: lxor
      // 0e4: pop2
      // 0e5: pop
      // 0e6: ldc "Cannot breed in creative"
      // 0e8: ldc2_w -404902736215835449
      // 0eb: lload 2
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: checkcast java/lang/String
      // 0f1: invokespecial org/rusherhack/core/command/exceptions/ValidationException.<init> (Ljava/lang/String;)V
      // 0f4: athrow
      // 0f5: ldc2_w -404031959631549870
      // 0f8: lload 2
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: checkcast net/minecraft/class_151
      // 0fe: invokestatic org/rusherhack/client/impl/C_E86424.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 101: athrow
      // 102: aload 0
      // 103: ldc2_w 3.0
      // 106: ldc2_w -396690859144121373
      // 109: lload 2
      // 10a: pop2
      // 10b: pop2
      // 10c: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 10f: ldc2_w -404897137475296473
      // 112: lload 2
      // 113: pop2
      // 114: pop2
      // 115: invokevirtual java/util/Optional.orElse (Ljava/lang/Object;)Ljava/lang/Object;
      // 118: checkcast java/lang/Double
      // 11b: ldc2_w -397587290860422240
      // 11e: lload 2
      // 11f: pop2
      // 120: pop2
      // 121: invokevirtual java/lang/Double.doubleValue ()D
      // 124: dup2
      // 125: dstore 5
      // 127: aload 1
      // 128: dup_x2
      // 129: dload 5
      // 12b: ldc2_w -404747135962184420
      // 12e: lload 2
      // 12f: pop2
      // 130: pop2
      // 131: putfield org/rusherhack/client/impl/C_E86424.ů D
      // 134: invokedynamic test (Lorg/rusherhack/client/impl/C_E86424;D)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/C_E86424.lambda$execute$0 (DLnet/minecraft/class_1297;)Z, (Lnet/minecraft/class_1297;)Z ]
      // 139: ldc2_w -403909691537903244
      // 13c: lload 2
      // 13d: pop2
      // 13e: pop2
      // 13f: checkcast java/util/function/Predicate
      // 142: invokestatic org/rusherhack/client/api/utils/WorldUtils.getEntities (Ljava/util/function/Predicate;)Ljava/util/List;
      // 145: astore 0
      // 146: aload 1
      // 147: dup
      // 148: ldc2_w -403689166552078608
      // 14b: lload 2
      // 14c: pop2
      // 14d: pop2
      // 14e: getfield org/rusherhack/client/impl/C_E86424.Ч Ljava/util/List;
      // 151: aload 0
      // 152: ldc2_w -398416145524742605
      // 155: lload 2
      // 156: pop2
      // 157: pop2
      // 158: checkcast java/util/Collection
      // 15b: invokeinterface java/util/List.addAll (Ljava/util/Collection;)Z 2
      // 160: pop
      // 161: ldc2_w -403689166552078608
      // 164: lload 2
      // 165: pop2
      // 166: pop2
      // 167: getfield org/rusherhack/client/impl/C_E86424.Ч Ljava/util/List;
      // 16a: ldc2_w -398108886816167408
      // 16d: lload 2
      // 16e: pop2
      // 16f: pop2
      // 170: invokeinterface java/util/List.size ()I 1
      // 175: sipush 15491
      // 178: ldc2_w 6685993264349548476
      // 17b: lload 2
      // 17c: lxor
      // 17d: pop2
      // 17e: pop
      // 17f: ldc_w "Breeding "
      // 182: swap
      // 183: sipush 1155
      // 186: ldc2_w 8640672898036774843
      // 189: lload 2
      // 18a: lxor
      // 18b: pop2
      // 18c: pop
      // 18d: ldc_w " animals"
      // 190: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 195: areturn
   }

   public C_E86424() {
      long var1 = b ^ 83250037234054L;
      short var10008 = 26817;
      long var10009 = 7816567367021145906L ^ var1;
      short var4 = 28152;
      long var10010 = 2059565432196639240L ^ var1;
      super("breed", "Breeds animals around you");
      this.Ч = new CopyOnWriteArrayList<>();
      boolean var10007 = true;
      long var10006 = 1057938071442031310L;
      this.Д = -1;
      long var10004 = 1058183574232507165L;
      this.Į = null;
      long var10002 = 1057319962816016850L;
      this.ů = 3.0;
      long var10000 = 1059967079592083880L;
      var10002 = 1060368079462591849L;
      C_D4316F.Վ.subscribe(this);
   }

   private boolean ä(class_1429 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_E86424.b J
      // 03: ldc2_w 68721102822128
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -8231501068493561577
      // 0b: lload 2
      // 0c: invokedynamic é (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: aload 0
      // 19: ldc2_w -8226654656955792536
      // 1c: lload 2
      // 1d: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: aload 4
      // 24: ifnull 62
      // 27: ifne 48
      // 2a: goto 37
      // 2d: ldc2_w -8224500507209245206
      // 30: lload 2
      // 31: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: bipush 3
      // 38: bipush 4
      // 39: iand
      // 3a: bipush 1
      // 3b: dup
      // 3c: pop2
      // 3d: ireturn
      // 3e: ldc2_w -8224500507209245206
      // 41: lload 2
      // 42: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: aload 1
      // 49: aload 0
      // 4a: invokedynamic test (Lorg/rusherhack/client/impl/C_E86424;Lnet/minecraft/class_1429;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/C_E86424.lambda$canBreedAnimal$2 (Lnet/minecraft/class_1429;Lnet/minecraft/class_1799;)Z, (Lnet/minecraft/class_1799;)Z ]
      // 4f: bipush 1
      // 50: dup
      // 51: pop2
      // 52: bipush 3
      // 53: bipush 1
      // 54: ishr
      // 55: dup
      // 56: dup_x1
      // 57: dup
      // 58: pop2
      // 59: ldc2_w -8223662771186044589
      // 5c: lload 2
      // 5d: invokedynamic é (Ljava/lang/Object;ZZJJ)I bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: bipush -1
      // 63: bipush 1
      // 64: dup
      // 65: pop2
      // 66: aload 4
      // 68: ifnull 8e
      // 6b: if_icmpeq 8c
      // 6e: goto 7b
      // 71: ldc2_w -8224500507209245206
      // 74: lload 2
      // 75: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: bipush 4
      // 7c: bipush 5
      // 7d: ixor
      // 7e: dup
      // 7f: dup
      // 80: pop2
      // 81: ireturn
      // 82: ldc2_w -8224500507209245206
      // 85: lload 2
      // 86: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: athrow
      // 8c: bipush 0
      // 8d: bipush 1
      // 8e: dup
      // 8f: pop2
      // 90: ireturn
   }

   @Subscribe
   private void Ç(EventRender3D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_E86424.b J
      // 003: ldc2_w 139010191951200
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 1320563554105032327
      // 00b: lload 2
      // 00c: invokedynamic é (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w 1318900987444432600
      // 01b: lload 2
      // 01c: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: ldc2_w 1317521860643789176
      // 024: lload 2
      // 025: invokedynamic ê (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: ifeq 038
      // 02d: return
      // 02e: ldc2_w 1318697830234538618
      // 031: lload 2
      // 032: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: athrow
      // 038: aload 1
      // 039: ldc2_w 1320244908103670519
      // 03c: lload 2
      // 03d: invokedynamic ê (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer3D; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: astore 0
      // 043: aload 5
      // 045: aload 0
      // 046: aload 1
      // 047: ldc2_w 1320390145708563167
      // 04a: lload 2
      // 04b: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_4587; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: ldc2_w 1318043099863088448
      // 053: lload 2
      // 054: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: ldc2_w 1318900987444432600
      // 05c: lload 2
      // 05d: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: ldc2_w 1319753721845322275
      // 065: lload 2
      // 066: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: dup
      // 06c: astore 6
      // 06e: ldc2_w 1318416319590559669
      // 071: lload 2
      // 072: invokedynamic ê (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: ifeq 113
      // 07a: aload 6
      // 07c: ldc2_w 1317334624078558961
      // 07f: lload 2
      // 080: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: checkcast net/minecraft/class_1297
      // 088: astore 7
      // 08a: aload 0
      // 08b: aload 4
      // 08d: ifnull 114
      // 090: aload 1
      // 091: ldc2_w 1319080397322603555
      // 094: lload 2
      // 095: invokedynamic ê (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: aload 5
      // 09c: ldc2_w 1317682773559951355
      // 09f: lload 2
      // 0a0: invokedynamic Ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_1429; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: aload 7
      // 0a7: dup_x2
      // 0a8: if_acmpne 0cb
      // 0ab: goto 0b8
      // 0ae: ldc2_w 1318697830234538618
      // 0b1: lload 2
      // 0b2: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: athrow
      // 0b8: bipush 3
      // 0b9: bipush 1
      // 0ba: ishr
      // 0bb: dup
      // 0bc: dup
      // 0bd: pop2
      // 0be: goto 0cf
      // 0c1: ldc2_w 1318697830234538618
      // 0c4: lload 2
      // 0c5: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: athrow
      // 0cb: bipush 0
      // 0cc: bipush 1
      // 0cd: dup
      // 0ce: pop2
      // 0cf: bipush 1
      // 0d0: dup
      // 0d1: dup
      // 0d2: pop2
      // 0d3: ldc2_w 1319189508792043978
      // 0d6: lload 2
      // 0d7: invokedynamic c (JJ)Lorg/rusherhack/client/impl/Module_6E4AC5; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: aload 7
      // 0de: ldc2_w 1319283866694265202
      // 0e1: lload 2
      // 0e2: invokedynamic c (JJ)Lorg/rusherhack/client/api/system/Colors$ColorMode; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: ldc2_w 1319459997403465192
      // 0ea: lload 2
      // 0eb: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: ldc_w 0.2
      // 0f3: ldc2_w 1320513555035723548
      // 0f6: lload 2
      // 0f7: invokedynamic é (Ljava/lang/Object;FJJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: ldc2_w 1318135851072605592
      // 0ff: lload 2
      // 100: invokedynamic ê (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: ldc2_w 1318332030741724444
      // 108: lload 2
      // 109: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;FZZIJJ)V bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: aload 6
      // 110: goto 06e
      // 113: aload 0
      // 114: ldc2_w 1321402673363016497
      // 117: lload 2
      // 118: invokedynamic ê (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: return
   }

   @Subscribe
   private void Í(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_E86424.b J
      // 003: ldc2_w 68175458437124
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 2249501708908950499
      // 00b: lload 2
      // 00c: invokedynamic é (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: dup
      // 019: ldc2_w 2245740983017561018
      // 01c: lload 2
      // 01d: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_1429; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: dup_x1
      // 023: ldc2_w 2246480293958922911
      // 026: lload 2
      // 027: invokedynamic Ô (Ljava/lang/Object;Lnet/minecraft/class_1429;JJ)V bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: dup
      // 02d: astore 0
      // 02e: ifnonnull 032
      // 031: return
      // 032: aload 1
      // 033: aload 0
      // 034: invokedynamic test (Lorg/rusherhack/client/impl/C_E86424;Lnet/minecraft/class_1429;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/C_E86424.lambda$onUpdate$1 (Lnet/minecraft/class_1429;Lnet/minecraft/class_1799;)Z, (Lnet/minecraft/class_1799;)Z ]
      // 039: bipush 1
      // 03a: dup
      // 03b: pop2
      // 03c: bipush 4
      // 03d: bipush 5
      // 03e: ixor
      // 03f: dup
      // 040: dup_x1
      // 041: dup
      // 042: pop2
      // 043: ldc2_w 2246081008892797863
      // 046: lload 2
      // 047: invokedynamic é (Ljava/lang/Object;ZZJJ)I bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: dup
      // 04d: istore 5
      // 04f: bipush -1
      // 050: bipush 1
      // 051: dup
      // 052: pop2
      // 053: aload 4
      // 055: ifnull 0c2
      // 058: if_icmpne 088
      // 05b: goto 068
      // 05e: ldc2_w 2245243271663210270
      // 061: lload 2
      // 062: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: athrow
      // 068: aload 1
      // 069: ldc2_w 2245586582233842620
      // 06c: lload 2
      // 06d: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: aload 0
      // 073: ldc2_w 2245931381191631683
      // 076: lload 2
      // 077: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: pop
      // 07d: return
      // 07e: ldc2_w 2245243271663210270
      // 081: lload 2
      // 082: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: athrow
      // 088: ldc2_w 2247076895365991341
      // 08b: lload 2
      // 08c: invokedynamic é (JJ)Lorg/rusherhack/client/api/system/IRotationManager; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: aload 0
      // 092: ldc2_w 2246230967393180681
      // 095: lload 2
      // 096: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: aload 1
      // 09c: aload 0
      // 09d: ldc2_w 2242984523833593311
      // 0a0: lload 2
      // 0a1: invokedynamic c (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: ldc2_w 2246695755990034376
      // 0a9: lload 2
      // 0aa: invokedynamic Ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: ldc2_w 2248941767223333158
      // 0b2: lload 2
      // 0b3: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: ldc2_w 2245479892432311232
      // 0bb: lload 2
      // 0bc: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: dup
      // 0c2: istore 6
      // 0c4: aload 4
      // 0c6: ifnull 135
      // 0c9: ifne 134
      // 0cc: goto 0d9
      // 0cf: ldc2_w 2245243271663210270
      // 0d2: lload 2
      // 0d3: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: athrow
      // 0d9: aload 1
      // 0da: aload 0
      // 0db: ldc2_w 2242984523833593311
      // 0de: lload 2
      // 0df: invokedynamic c (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: ldc2_w 2246695755990034376
      // 0e7: lload 2
      // 0e8: invokedynamic Ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: ldc2_w 2242910878468196522
      // 0f0: lload 2
      // 0f1: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: ldc2_w 2245479892432311232
      // 0f9: lload 2
      // 0fa: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: aload 4
      // 101: ifnull 135
      // 104: goto 111
      // 107: ldc2_w 2245243271663210270
      // 10a: lload 2
      // 10b: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: athrow
      // 111: ifne 134
      // 114: goto 121
      // 117: ldc2_w 2245243271663210270
      // 11a: lload 2
      // 11b: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: athrow
      // 121: bipush 4
      // 122: bipush 5
      // 123: ixor
      // 124: dup
      // 125: dup
      // 126: pop2
      // 127: goto 138
      // 12a: ldc2_w 2245243271663210270
      // 12d: lload 2
      // 12e: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: athrow
      // 134: bipush 0
      // 135: bipush 1
      // 136: dup
      // 137: pop2
      // 138: istore 7
      // 13a: ldc2_w 2247076895365991341
      // 13d: lload 2
      // 13e: invokedynamic é (JJ)Lorg/rusherhack/client/api/system/IRotationManager; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: aload 0
      // 144: ldc2_w 2245299612608170596
      // 147: lload 2
      // 148: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: aload 4
      // 14f: ifnull 165
      // 152: ifne 163
      // 155: goto 162
      // 158: ldc2_w 2245243271663210270
      // 15b: lload 2
      // 15c: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: athrow
      // 162: return
      // 163: iload 7
      // 165: aload 4
      // 167: ifnull 194
      // 16a: ifeq 1a6
      // 16d: goto 17a
      // 170: ldc2_w 2245243271663210270
      // 173: lload 2
      // 174: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: athrow
      // 17a: aload 1
      // 17b: iload 5
      // 17d: dup_x1
      // 17e: ldc2_w 2246443699082105676
      // 181: lload 2
      // 182: invokedynamic Ô (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: goto 194
      // 18a: ldc2_w 2245243271663210270
      // 18d: lload 2
      // 18e: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: athrow
      // 194: ldc2_w 2243187820035068403
      // 197: lload 2
      // 198: invokedynamic é (JJ)I bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: ldc2_w 2247921075746928283
      // 1a0: lload 2
      // 1a1: invokedynamic é (IIJJ)V bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: aload 0
      // 1a7: iload 6
      // 1a9: ifeq 1c2
      // 1ac: ldc2_w 2249243044003399998
      // 1af: lload 2
      // 1b0: invokedynamic c (JJ)Lnet/minecraft/class_1268; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: goto 1cb
      // 1b8: ldc2_w 2245243271663210270
      // 1bb: lload 2
      // 1bc: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: athrow
      // 1c2: ldc2_w 2245060184512122700
      // 1c5: lload 2
      // 1c6: invokedynamic c (JJ)Lnet/minecraft/class_1268; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cb: ldc2_w 2245414669764700397
      // 1ce: lload 2
      // 1cf: invokedynamic é (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: aload 1
      // 1d5: ldc2_w 2245586582233842620
      // 1d8: lload 2
      // 1d9: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: aload 0
      // 1df: ldc2_w 2245931381191631683
      // 1e2: lload 2
      // 1e3: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: aload 1
      // 1e9: aconst_null
      // 1ea: ldc2_w 2246480293958922911
      // 1ed: lload 2
      // 1ee: invokedynamic Ô (Ljava/lang/Object;Lnet/minecraft/class_1429;JJ)V bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: pop2
      // 1f4: aload 1
      // 1f5: ldc2_w 2245586582233842620
      // 1f8: lload 2
      // 1f9: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: ldc2_w 2246319067518145564
      // 201: lload 2
      // 202: invokedynamic ê (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 207: aload 4
      // 209: ifnull 233
      // 20c: ifeq 275
      // 20f: goto 21c
      // 212: ldc2_w 2245243271663210270
      // 215: lload 2
      // 216: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: athrow
      // 21c: aload 1
      // 21d: ldc2_w 2246443699082105676
      // 220: lload 2
      // 221: invokedynamic Ã (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: goto 233
      // 229: ldc2_w 2245243271663210270
      // 22c: lload 2
      // 22d: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: athrow
      // 233: bipush -1
      // 234: bipush 1
      // 235: dup
      // 236: pop2
      // 237: aload 4
      // 239: ifnull 26c
      // 23c: if_icmpeq 275
      // 23f: goto 24c
      // 242: ldc2_w 2245243271663210270
      // 245: lload 2
      // 246: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24b: athrow
      // 24c: aload 1
      // 24d: ldc2_w 2246443699082105676
      // 250: lload 2
      // 251: invokedynamic Ã (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 256: ldc2_w 2243187820035068403
      // 259: lload 2
      // 25a: invokedynamic é (JJ)I bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25f: goto 26c
      // 262: ldc2_w 2245243271663210270
      // 265: lload 2
      // 266: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26b: athrow
      // 26c: ldc2_w 2247921075746928283
      // 26f: lload 2
      // 270: invokedynamic é (IIJJ)V bsm=org/rusherhack/client/impl/C_E86424.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 275: return
   }

   static {
      d();
      long var0 = b ^ 122071545209404L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[6];
      int var7 = 0;
      String var6 = "\u001esbç(oJ\u009dFÂ¾æ)oÑÈ8\u001b¿\u0081ð\u0013\u0094}*&Qü÷eÒ®]§Ç(\u009dÏ\u001eV#\u008cÇF\u0097×\u0080UÙ}^@øDÁ_`ÝösDÈ«¨l\u0096·øWñCåJ\u0018!?Ù\u0086I\u001eËîû?4Ë\u0084ìñ;¶ú®\u008dµË3Ê0\u008a¹ùç4g\u008c_\u008eðÃºZ\u008e\u0003\u00ad´ûU\u001a# °J}¦\u0005=cBa¤\u0096Á\u0080gã\u008aÍYn¬®\u0011Ã\u00981\u001f";
      int var8 = "\u001esbç(oJ\u009dFÂ¾æ)oÑÈ8\u001b¿\u0081ð\u0013\u0094}*&Qü÷eÒ®]§Ç(\u009dÏ\u001eV#\u008cÇF\u0097×\u0080UÙ}^@øDÁ_`ÝösDÈ«¨l\u0096·øWñCåJ\u0018!?Ù\u0086I\u001eËîû?4Ë\u0084ìñ;¶ú®\u008dµË3Ê0\u008a¹ùç4g\u008c_\u008eðÃºZ\u008e\u0003\u00ad´ûU\u001a# °J}¦\u0005=cBa¤\u0096Á\u0080gã\u008aÍYn¬®\u0011Ã\u00981\u001f"
         .length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = b(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     c = var9;
                     d = new String[6];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "\u000fþNüstò>¾\u0013Ø\u0019é.\u0019\u0089nºB\u0087²\u0006$bø£Jj9×?\u0091õ\u009dÒÛð$aDÆ2KQ¸<Nd-}ªjÅ$\u0013EiöÏþ:Þ\u0014\u0010à\u0007TÂ\u0014~×\u0006\u0097g\\\u0007%\u000fpæ \u0097+\u0089ïtÉðI'Ö\u0092b¶(ç?i~\u0086Ès\u0014*/FË¨Ø\fàP9";
                  var8 = "\u000fþNüstò>¾\u0013Ø\u0019é.\u0019\u0089nºB\u0087²\u0006$bø£Jj9×?\u0091õ\u009dÒÛð$aDÆ2KQ¸<Nd-}ªjÅ$\u0013EiöÏþ:Þ\u0014\u0010à\u0007TÂ\u0014~×\u0006\u0097g\\\u0007%\u000fpæ \u0097+\u0089ïtÉðI'Ö\u0092b¶(ç?i~\u0086Ès\u0014*/FË¨Ø\fàP9"
                     .length();
                  var5 = 'P';
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 18760;
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])g.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_E86424", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes("ISO-8859-1");
         d[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_E86424" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = h[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 45;
               case 1 -> 16;
               case 2 -> 31;
               case 3 -> 25;
               case 4 -> 48;
               case 5 -> 40;
               case 6 -> 18;
               case 7 -> 21;
               case 8 -> 1;
               case 9 -> 58;
               case 10 -> 52;
               case 11 -> 26;
               case 12 -> 35;
               case 13 -> 8;
               case 14 -> 14;
               case 15 -> 51;
               case 16 -> 32;
               case 17 -> 46;
               case 18 -> 61;
               case 19 -> 23;
               case 20 -> 41;
               case 21 -> 47;
               case 22 -> 49;
               case 23 -> 12;
               case 24 -> 63;
               case 25 -> 11;
               case 26 -> 39;
               case 27 -> 27;
               case 28 -> 7;
               case 29 -> 10;
               case 30 -> 29;
               case 31 -> 33;
               case 32 -> 55;
               case 33 -> 62;
               case 34 -> 34;
               case 35 -> 19;
               case 36 -> 57;
               case 37 -> 56;
               case 38 -> 22;
               case 39 -> 20;
               case 40 -> 36;
               case 41 -> 44;
               case 42 -> 0;
               case 43 -> 3;
               case 44 -> 15;
               case 45 -> 37;
               case 46 -> 30;
               case 47 -> 50;
               case 48 -> 24;
               case 49 -> 4;
               case 50 -> 42;
               case 51 -> 43;
               case 52 -> 5;
               case 53 -> 9;
               case 54 -> 60;
               case 55 -> 28;
               case 56 -> 54;
               case 57 -> 38;
               case 58 -> 59;
               case 59 -> 2;
               case 60 -> 6;
               case 61 -> 17;
               case 62 -> 53;
               default -> 13;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void d() {
      h[0] = "\"^\u0011r\u000f.\"^\u0006.\u0003!8\u0015\u00060\u00034?dThP~";
      h[1] = "G'I;\u0018\u0014G'^g\u0014\u001b]l^y\u0014\u000eZ\u001d\f\"LD";
      h[2] = boolean.class;
      i[2] = "java/lang/Boolean";
      h[3] = "\u001aB\\\u0015q?\u001aBKI}0\u0000\tKW}%\u0007x\u0019\u0003,d";
      h[4] = "2-(\u0007\u0014\u00052-?[\u0018\n(f?E\u0018\u001f/\u0017m\u001e@^";
      h[5] = "iX:\u001fL\u0015iX-C@\u001as\u0013-]@\u000ftb\u007f\u0005\u0018J";
      h[6] = "Q0pAH2M*r\u001dR&])9\fV.[,cAS*N.9\u0087";
      h[7] = "a\"Wb\u0000-a\"@>\f\"{i@ \f7|\u0018\u0012y\\";
      h[8] = "*H\u0012I\r'6R\u0010\u0015\u00173&Q[\u0004\u0013; T\u0001I\u0016?5V[ş";
      h[9] = "qOwr\u0017\u001bz@f=j\u0003iGot";
      h[10] = "i\r\u001b|iLu\u0017\u0019 sXe\u0014R1tKcQ\u0019$~WrQ9$~Wr=\t!";
      h[11] = "D\ntS,vO\u0005e\u001cMxD\u000eaF";
      h[12] = void.class;
      i[12] = "java/lang/Void";
      h[13] = double.class;
      i[13] = "java/lang/Double";
      h[14] = int.class;
      i[14] = "java/lang/Integer";
      h[15] = ">?Q\u0015CU\"%SIYA2&\u0018X]I4#B\u0015Ѯ";
      h[16] = "\u000by8{8\u0012\u0000v)4R\u0011\u0014z\"\u007f";
      h[17] = "7\"HX\u00190+8J\u0004\u0003$;;\u0001\u0015\u0007,=>[X\n51~]\u0013\u0005!=\"\u0001$\u000e+<5]5\u0004+,5W\u0002";
      h[18] = "\u00113\b+5\u0003\u00113\u001fw9\f\u000bx\u001fi9\u0019\f\tK1n";
      h[19] = "uWz7X\u0017uWmkT\u0018o\u001cmuT\rhm=(\u0005";
      h[20] = "C\u0016\u000be\u0002t]\u001e\u0011*cq]\u001e\u0012jMm";
      h[21] = "}?2\u001b\u0019\u0001a%0G\u0003\u0015q&{V\u0007\u001dw#!\u001b\n\u0004{c A\u0002\u0018ac\u0002Z\u0019\u0018v\u0018!\\\u0007\u0007";
      h[22] = "\u0011&T4\u0003V\u000f.N{KV\u0015$V<BMU\u0017P0IJ\u0018&V0";
      h[23] = "9M\u0012\u0006?&'E\bI]: X";
      h[24] = "zV\u0007,stfL\u0005pi`vONansp\n\u0015vhmf\n6gsr|K\u000e";
      h[25] = "\f^hgB\u0019\f^\u007f;N\u0016\u0016\u0015\u007f%N\u0003\u0011d*z\u0017";
      h[26] = "c;u9f\u000e}3ov\u000b\u0014e6f;<\u0012f4";
      h[27] = "TC8;\u0000vHY:g\u001abXZqv\u001ej^_+;\u0013sR\u001f\u0018y\u001daZ],";
      h[28] = "]ml\u0016+\\AwnJ1HQt%[5@Wq\u007f\u00168Y[1nN<GFl%J<GVzy\u0016\u001c_Wq\u007fj<GVzy";
      h[29] = float.class;
      i[29] = "java/lang/Float";
      h[30] = "~\u0017\t\t,`b\r\u000bU6tr\u000e@D2|t\u000b\u001a\t?exK\u001cB0qt\u0017@n\fp\u007f\u0001\u000bU;g\"!";
      h[31] = "i(\u0015\\\u000b*u2\u0017\u0000\u0011>e1\\\u0011\u00156c4\u0006\\\u00102v6\\Ĕ";
      h[32] = "\u001a\u001bC[Xg\u001a\u001bT\u0007Th\u0000PT\u0019T}\u0007!\u0003@\r9";
      h[33] = "kL\u0002\u0005\u0000\u0005wV\u0000Y\u001a\u0011gUKH\u001e\u0019aP\u0011\u0005\u0013\u0000m\u0010\u0000]\u0017\u001epMKY\u0017\u001e`[\u0017\u00057\u0006aP\u0011y\u0017\u001e`[\u0017\u00186";
      h[34] = "~O\u0016:)~cZN\u0018hs{\\";
      h[35] = "]\u0019EYA@C\u0011_\u0016&AR\nRL\u0000G";
      h[36] = "\f!m53~\f!zi?q\u0016jzw?d\u0011\u001b()g ";
      h[37] = "q@\u0002`},mZ\u0000<g8}YK-`+{\u001c\u0010:f5m\u001c&!c6lg\u0011'c*";
      h[38] = "S'/4\u0005\u0015O=-h\u001f\u0001_>fy\u001b\tY;<4\u0016\u0010U{;c\u0004\u0014Y8fY\u0018\fS';>4\u000fP::W\u0018\u0004Y";
      h[39] = "t\nft~?h\u0010d(d+x\u0013/9`#~\u0016utm:rVt.e&hVH4z/u\fn(u\u001fo\u0011m)";
      h[40] = "'=\u0006X\u007f\u0004'=\u0011\u0004s\u000b=v\u0011\u001as\u001e:\u0007CD$U";
      h[41] = "\u0004\u00192]\u00130\u0018\u00030\u0001\t$\b\u0000{\u0010\r,\u000e\u0005!]«";
      h[42] = "=\tH='\u0014!\u0013Ja=\u00001\u0010\u0001p9\b7\u0015[=4\u0011;U\\j&\u00157\u0016\u0001Z\u0007\u000e&\u001a[z:\u000f\u001f\u001aAr2\u0004 ";
      h[43] = "N!y\u0003<\u0016R;{_&\u0002B80N\"\nD=j\u0003/\u0013H}LX=\u000bD!VL-\b`\u0003W";
      h[44] = "yTZC\u000b9yJWZe¤ERXV\u0019&,TB\ter}GM^\u001994HZ8";
      h[45] = "K}\u000b\bUB@mGW*\u0002Nv\u0003cN\u001eMd{QA\u0000Q{\u001f\u0002M\u0012\b\u001f\u0012SS\u0019U{A_A@1/\u001bB\u0012\u0010]&\u001fT\u0015y";
      h[46] = "\u0006\u0003AQ3%X\t\u0000Z\u000b8\u0004U|\fk/ZP\u0010\u0005o9]9";
      h[47] = "E\u000f:_ic\u0015^:]P-FUx@\u0017=/\u0000oB(*HIzC SE\u000f:_ic\u0015^:]P";
      h[48] = "\u0014-]1V'DlS`17V{IbK-A|29X,W-UhZ,\u0010\u0011\u0002iKtB}\u000bm]s+";
      h[49] = "G]@\u007fjQRW_a\u0017LAS^v{~\u0012\u001f\u000e.')\u0016\u0017NtqU]^Ac\u0017";
      h[50] = "1Ls#\u000bq$Fl=vl7Bm*\u001a^d\u00062|vu0Rh<IufG\r";
      h[51] = "E\t\rD\u001cIA\u000b\u001a\u0019b\\K@\u0010t\u000bLSR\u0019\u0010X@A\u000b}";
      h[52] = "V>8\u0018_?P$gdT;O.1\bfh\nvgd\u000bnC+0\u0018@'L<V";
      h[53] = "wKRvD=zQU{~?zD[p)h%\u0019\u0000\u001c\u001e j[^s\u0000?!M";
      h[54] = "q\\'H> u^0\u0015@/b\n-\u0011<)dg0\u0017xqf\f&\u0014:3\u001e";
      h[55] = "C\u0011\u0017wxzG\u0013\u0000*\u0006}@F.#b\u0014M\u0013\r+8f^Z\u0004&\u0006.\u0014Z\u0002!ze]U\u0015G";
      h[56] = "\u00033r'a\u001aSbr%XF\u000ep'15t\u0000i08X\u001b\u0003b5,?R\u0016c=U";
      h[57] = "^SU}<rC\u000fV\u007fEp]\u0002Q<=e]\u0006Q,4\f@RV\"+lN\u0001[:Eo^\u0013\u0006996\\PRG\"5F\u000eY',fK\u00167";
      h[58] = "\u000f\b'{MA\tR?&<ʲ2P:8CPR\u0004'$Z=";
      h[59] = "s*\u001av}|~)\u0001-\u001dՄ\u001az\\)%eq*\u001d't";
      h[60] = "$\u000fZ\u0004b<\"\u0015\u0005xi8=\u001fS\u0014[k}O\u000ex6m1\u001aR\u0004}$>\r4";
      h[61] = "\u001eXYL]s\u001b\u000fXS`f\u0015\u001f`L\u0006e\u0015\u0019W[`mB^W\u0019\u00103H\u001f\\!";
      h[62] = "f\"7 iSto*'\u0002\u0003|~(wUP-*t\u001by\\f('%k\u0011{/";
      h[63] = "e<P\u0010=\u000b`kQ\u000f\u0000\u001en{v\u0014|\u000bbwh\u0001i\u001a`\u0007V\u0000:O\u007ff\\G8\u0001\u0003";
      h[64] = "\"N\u0016>/^8ODyDѪYH\u000ez4\u0004i\u0010\u00188x9\"\u001e\u0004|/\u00070S\u0019{D\u0003a_\u001a!8H(P\rG";
      h[65] = "A\f\u000f#\u0004b@\u0018A!`4A\u0000s5\u001c:P\u001dS(`5S\u0004U.\\$H\u0015BS\u000f`\\L@=\u000bbK\u0011>";
      h[66] = "\u0019tfL@\u000b\u0019jkU.ѕ%x/G\u001e\u0004K|-PC";
      h[67] = "k@\u001dNq\u000ek^\u0010W\u001fԛWF\u001f[c\u0011>@\u0005\u0004\u001f\u0003=O\nD \u0003kZo\u000f'\u000f2E\u0013Dn\u0000%#";
      h[68] = "\u0000\u001e\fu\u000fc\r\u0013\u0013}w%oF\u0001j\bd\u000f\u0012\u001cv\u0011\tQ\u001a\u001dk\u001ai\u0005\u0007\u0001rw";
      h[69] = "}yI/flo4T(\r<g%VxZo6p\u0002\u0014vc}sY*d.`t";
      h[70] = "Jd\u0012pmRJaGp\u0000RMZOucRPqan\u0000TG#X/0\fQa\u0014\u0012:\u000bF{NnqBIl(";
      h[71] = "[6\u0013kqg[(\u001er\u001f\u007fgh\u000babk\r,\u0013/f\u0016Z?\u0010mb|\u001e'^i\u001f";
      h[72] = "V-p\u0005{\u0018\u0014fr\u0013J(s\u001f\u0012=\u0001sV-p\u0005{\u0018\u0014fr\u0013";
      h[73] = "`;\u001c3<*d9\u000bnB>be\u000b}/D?i\f\u007f~#nk\f8B~7p\te>5~\u007f\u001e\u0003";
      h[74] = "\\3:|;#\u0004-ds\u0005tU2\u0018uyzD?\u001eta|BN2b8k\u0005~jtz'87.-|*Sue/j\u001b_w4vk{Q$9n\u0005";
      h[75] = "bwo\u001e9@ig#AF\u0015ysso:\u0016}\u0015qQ>\u0010e)`J/\u0007\u0018/'^#\u001dddnQ4{\"-oK \u0007id`\\F\u0012sl\u007fJ\"A\u007f~&.";
      h[76] = "uVF4\u0011\buHK-\u007fƦIPD!\u0003\u0017 V^~\u007f";
      h[77] = "\u0019\u0013]mDG\u001e\u001f_?=\u0010\u0016\u001dhoG\u0003\u001a\bTZ\\\u0014\u0018\u001a0eD\u0007J\u001fL<FD\u001ea";
      h[78] = "0%t9Hnh;*6v¢T<f9\u0019hldxg\u0016";
      h[79] = "P}\t\u0016=]VgVj6YIm\u0000\u0006\u0004\n\t=^j/^Yh\u0016U/\bL\r]R#QSq\u0016\u001b,F5";
      h[80] = "$=qO;\u001e)-'\u0016R[N}}\t-\u001a.)`\u00154wp!a\b?\u0017$<}\u0011R";
      h[81] = "u%;`Xpu;6y6ħI#9uJo %#*";
      h[82] = "I<>\u007f\r[D&9r7YD37y`\u000e\u001ado\u0015\\E[0.mIOD.";
      h[83] = "}\u0006T\u0018\u0018%q\f_\u0015&!j&Q\tKF \u0002U\u000e\u001a!q\u0000UI&vy\u000bINA'{\u000b\u000er";
      h[84] = "-\u0011,\rf\u001a;\u0012nO\u001e\u0017'\u000eh2.\u0018*\u0002(U\u007f\u001a*E\u0014";
      h[85] = "#x.\u00122h#}{\u0012_t'n}\f2S8~}\f>n9\u0002s\u0001byb2+\u0017 5_2t\ng`3;p\u001c`\t";
      h[86] = "U qQd&U>|H\nыi*hSj3\rydA3";
      h[87] = "\u0003o\"f\u0006\u0019\u0007m5;x\u0016\u0017\u00197.\u0004\u0006lnj&\u001d\u0011\u0010%#)\nw";
      h[88] = "vFr\"awv\u0010gGu%vLy+Gs3\u0011!{\u0010rxI{6+*aAeG*pzIx;a9u^\u001e";
      h[89] = "6]\u0019&\u0019[6I\u00145p\u0004'\\',\f\u00026A\u001a-5\u0002,I\u0012&\nk6ZG)\u001d\n6_\u0012)p";
      h[90] = "?ooW\u0010{ae.\\(g!<-pO{[2#\u0007X6kj5E\u0014\u000b8,*\u000bVwa.i_(1c%7\\Tz** :\u00123+04FYz$'RSCr;16\u0000O`bUbZR329k^D4[";
      h[91] = "\u001d\u0005hm\u0002<\u000b\u0006*/z7\u0013\u0011\u0016?\n+zPh\"\u001f1\u0006\u001b!-\bW";
      h[92] = "f`^%q/,x_(\u001b>=iTtL``:\u000b\u0018!\"9aA#y;1\u007f";
      h[93] = "FK[;\u0001+FUV\"oĽz\u0019C/\u0017#\u001dPV.\u001f";
      h[94] = "}V(3\u0017\u001e#\\i8/\u0004t\u0003t8/\u000bdV+\"N\u0001#Te^\u001f\u000ecT|2\u0016\nuS\u0015";
      h[95] = "<\rZ\u001fPT2^W\u0007>[6Ha5t42_B\u001aZPaSPC>";
      h[96] = "\f\"\u0019qz\t\u00072U.\u0005]\u001b<2,a_\u001d<\u0004-EU\n*\u0000;^V\u0011<i(nK\u0016$\r{bYO@";
      h[97] = "\u000f!Q'ds\u000f?\\>\n\u03833%Raz?\u0003}D#6\u0002\tzS9l~B3\\.\n";
      h[98] = "\b\u0005>e4\u0010B\u001d?h^\u0001S\f44\t_\n^iXd\u001dW\u0004!c<\u0004_\u001a";
      h[99] = "\u0019\u001d9*\u001eRN\u000e>{b]O\u001b'$\u000eo\u001cX}|b\u0002\u001a\u0017\"%\u001eIS\u00185C";
      h[100] = "\u0010KBze\u0004\u0005A]d\u0018\u0019\u0016E\\st+E\u0001\u0000+\u0018\u0000\u0011UYe'\u0000G@<";
      h[101] = "EW|w\u0017eE\u0001i\u0012\u00037E]w~1e\b\u0003(\u0012\\bIXvn\u0017+FO\u0010";
      h[102] = ")$hx9&<.wfD;/*vq(\t\u007fi-'D93kf+ta%)*\u0016'':ghj~%y3\u0016";
      h[103] = "n!\u001fI\u0012Tj,\u000eWrVd^\u0013Z\u001fY52\u001e@\u0018T";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            h[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = h(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     h[var4] = var13;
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
               var12 = n(842086352930727L, 0L);
            }
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = h(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = g(var23, var10, var15, var13, var14);
            if (var26 != null) {
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(842086352930727L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = h(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     h[var4] = var19;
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
               var23 = n(842086352930727L, 0L);
            }
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 195 && var8 != 212 && var8 != 'c' && var8 != 'Y') {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 234) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 233) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 195) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 212) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'c') {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_E86424" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
