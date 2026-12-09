package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.local.LocalAccess;

public final class C_F0F09E implements IArg<IFeature> {
   private static final long a = C_D10D50.a(7048058272892309954L, -947791743923955215L, MethodHandles.lookup().lookupClass()).a(27845748693704L);
   private static final String c;
   private static final Object[] d = new Object[46];
   private static final String[] e = new String[46];

   @Override
   public List<String> getSuggestions(CommandProcessingSink param1, CommandData$ArgumentData param2, String param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_F0F09E.a J
      // 003: ldc2_w 6070278541715
      // 006: lxor
      // 007: lstore 4
      // 009: aload 0
      // 00a: astore 9
      // 00c: ldc2_w -8292012520576232
      // 00f: lload 4
      // 011: pop2
      // 012: pop2
      // 013: invokestatic org/rusherhack/client/impl/C_4E6970.Ĭ ()Z
      // 016: new java/util/ArrayList
      // 019: dup
      // 01a: invokespecial java/util/ArrayList.<init> ()V
      // 01d: astore 1
      // 01e: istore 6
      // 020: ldc2_w -8736337546425114
      // 023: lload 4
      // 025: pop2
      // 026: pop2
      // 027: invokestatic org/rusherhack/client/api/RusherHackAPI.getModuleManager ()Lorg/rusherhack/core/feature/IFeatureManager;
      // 02a: ldc2_w -8098833578866292
      // 02d: lload 4
      // 02f: pop2
      // 030: pop2
      // 031: invokeinterface org/rusherhack/core/feature/IFeatureManager.getFeatures ()Ljava/lang/Iterable; 1
      // 036: ldc2_w -8890582592789207
      // 039: lload 4
      // 03b: pop2
      // 03c: pop2
      // 03d: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 042: astore 2
      // 043: aload 2
      // 044: ldc2_w -8362599672539914
      // 047: lload 4
      // 049: pop2
      // 04a: pop2
      // 04b: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 050: ifeq 0fd
      // 053: aload 2
      // 054: ldc2_w -4750820040591339
      // 057: lload 4
      // 059: pop2
      // 05a: pop2
      // 05b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 060: checkcast org/rusherhack/client/api/feature/module/IModule
      // 063: dup
      // 064: pop
      // 065: ldc2_w -8796410454702996
      // 068: lload 4
      // 06a: pop2
      // 06b: pop2
      // 06c: invokeinterface org/rusherhack/core/interfaces/INamed.getAliases ()[Ljava/lang/String; 1
      // 071: dup
      // 072: astore 7
      // 074: arraylength
      // 075: istore 8
      // 077: bipush 3
      // 078: bipush 2
      // 079: ishr
      // 07a: bipush 1
      // 07b: dup
      // 07c: pop2
      // 07d: dup
      // 07e: iload 6
      // 080: ifne 238
      // 083: istore 0
      // 084: iload 8
      // 086: if_icmpge 043
      // 089: aload 7
      // 08b: iload 0
      // 08c: aaload
      // 08d: dup
      // 08e: astore 10
      // 090: ldc2_w -4629316382957708
      // 093: lload 4
      // 095: pop2
      // 096: pop2
      // 097: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 09a: aload 3
      // 09b: ldc2_w -4629316382957708
      // 09e: lload 4
      // 0a0: pop2
      // 0a1: pop2
      // 0a2: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 0a5: ldc2_w -8517514879728385
      // 0a8: lload 4
      // 0aa: pop2
      // 0ab: pop2
      // 0ac: checkcast java/lang/CharSequence
      // 0af: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 0b2: iload 6
      // 0b4: ifne 050
      // 0b7: iload 6
      // 0b9: ifne 0fa
      // 0bc: ifeq 0f6
      // 0bf: goto 0d0
      // 0c2: ldc2_w -8482765297699268
      // 0c5: lload 4
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: checkcast net/minecraft/class_151
      // 0cc: invokestatic org/rusherhack/client/impl/C_F0F09E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0cf: athrow
      // 0d0: aload 1
      // 0d1: aload 10
      // 0d3: ldc2_w -4869747513988759
      // 0d6: lload 4
      // 0d8: pop2
      // 0d9: pop2
      // 0da: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0df: pop
      // 0e0: iload 6
      // 0e2: ifeq 043
      // 0e5: goto 0f6
      // 0e8: ldc2_w -8482765297699268
      // 0eb: lload 4
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: checkcast net/minecraft/class_151
      // 0f2: invokestatic org/rusherhack/client/impl/C_F0F09E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f5: athrow
      // 0f6: iinc 0 1
      // 0f9: iload 0
      // 0fa: goto 084
      // 0fd: ldc2_w -4694305152311376
      // 100: lload 4
      // 102: pop2
      // 103: pop2
      // 104: invokestatic org/rusherhack/client/api/RusherHackAPI.getHudManager ()Lorg/rusherhack/client/api/system/IHudManager;
      // 107: ldc2_w -8098833578866292
      // 10a: lload 4
      // 10c: pop2
      // 10d: pop2
      // 10e: invokeinterface org/rusherhack/core/feature/IFeatureManager.getFeatures ()Ljava/lang/Iterable; 1
      // 113: ldc2_w -8890582592789207
      // 116: lload 4
      // 118: pop2
      // 119: pop2
      // 11a: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 11f: astore 2
      // 120: aload 2
      // 121: ldc2_w -8362599672539914
      // 124: lload 4
      // 126: pop2
      // 127: pop2
      // 128: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 12d: ifeq 1da
      // 130: aload 2
      // 131: ldc2_w -4750820040591339
      // 134: lload 4
      // 136: pop2
      // 137: pop2
      // 138: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 13d: checkcast org/rusherhack/client/api/feature/hud/IHudElement
      // 140: dup
      // 141: pop
      // 142: ldc2_w -8796410454702996
      // 145: lload 4
      // 147: pop2
      // 148: pop2
      // 149: invokeinterface org/rusherhack/core/interfaces/INamed.getAliases ()[Ljava/lang/String; 1
      // 14e: dup
      // 14f: astore 7
      // 151: arraylength
      // 152: istore 8
      // 154: bipush 3
      // 155: bipush 2
      // 156: ishr
      // 157: bipush 1
      // 158: dup
      // 159: pop2
      // 15a: dup
      // 15b: iload 6
      // 15d: ifne 238
      // 160: istore 0
      // 161: iload 8
      // 163: if_icmpge 120
      // 166: aload 7
      // 168: iload 0
      // 169: aaload
      // 16a: dup
      // 16b: astore 10
      // 16d: ldc2_w -4629316382957708
      // 170: lload 4
      // 172: pop2
      // 173: pop2
      // 174: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 177: aload 3
      // 178: ldc2_w -4629316382957708
      // 17b: lload 4
      // 17d: pop2
      // 17e: pop2
      // 17f: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 182: ldc2_w -8517514879728385
      // 185: lload 4
      // 187: pop2
      // 188: pop2
      // 189: checkcast java/lang/CharSequence
      // 18c: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 18f: iload 6
      // 191: ifne 12d
      // 194: iload 6
      // 196: ifne 1d7
      // 199: ifeq 1d3
      // 19c: goto 1ad
      // 19f: ldc2_w -8482765297699268
      // 1a2: lload 4
      // 1a4: pop2
      // 1a5: pop2
      // 1a6: checkcast net/minecraft/class_151
      // 1a9: invokestatic org/rusherhack/client/impl/C_F0F09E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ac: athrow
      // 1ad: aload 1
      // 1ae: aload 10
      // 1b0: ldc2_w -4869747513988759
      // 1b3: lload 4
      // 1b5: pop2
      // 1b6: pop2
      // 1b7: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1bc: pop
      // 1bd: iload 6
      // 1bf: ifeq 120
      // 1c2: goto 1d3
      // 1c5: ldc2_w -8482765297699268
      // 1c8: lload 4
      // 1ca: pop2
      // 1cb: pop2
      // 1cc: checkcast net/minecraft/class_151
      // 1cf: invokestatic org/rusherhack/client/impl/C_F0F09E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1d2: athrow
      // 1d3: iinc 0 1
      // 1d6: iload 0
      // 1d7: goto 161
      // 1da: ldc2_w -8374004650606984
      // 1dd: lload 4
      // 1df: pop2
      // 1e0: pop2
      // 1e1: invokestatic org/rusherhack/client/api/RusherHackAPI.getWindowManager ()Lorg/rusherhack/client/api/system/IWindowManager;
      // 1e4: ldc2_w -8098833578866292
      // 1e7: lload 4
      // 1e9: pop2
      // 1ea: pop2
      // 1eb: invokeinterface org/rusherhack/core/feature/IFeatureManager.getFeatures ()Ljava/lang/Iterable; 1
      // 1f0: ldc2_w -8890582592789207
      // 1f3: lload 4
      // 1f5: pop2
      // 1f6: pop2
      // 1f7: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 1fc: astore 2
      // 1fd: aload 2
      // 1fe: ldc2_w -8362599672539914
      // 201: lload 4
      // 203: pop2
      // 204: pop2
      // 205: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 20a: ifeq 2b2
      // 20d: aload 2
      // 20e: ldc2_w -4750820040591339
      // 211: lload 4
      // 213: pop2
      // 214: pop2
      // 215: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 21a: checkcast org/rusherhack/core/feature/IFeature
      // 21d: dup
      // 21e: pop
      // 21f: ldc2_w -8796410454702996
      // 222: lload 4
      // 224: pop2
      // 225: pop2
      // 226: invokeinterface org/rusherhack/core/interfaces/INamed.getAliases ()[Ljava/lang/String; 1
      // 22b: dup
      // 22c: astore 7
      // 22e: arraylength
      // 22f: istore 8
      // 231: bipush 3
      // 232: bipush 4
      // 233: iand
      // 234: bipush 1
      // 235: dup
      // 236: pop2
      // 237: dup
      // 238: istore 0
      // 239: iload 8
      // 23b: if_icmpge 1fd
      // 23e: aload 7
      // 240: iload 0
      // 241: aaload
      // 242: dup
      // 243: astore 10
      // 245: ldc2_w -4629316382957708
      // 248: lload 4
      // 24a: pop2
      // 24b: pop2
      // 24c: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 24f: aload 3
      // 250: ldc2_w -4629316382957708
      // 253: lload 4
      // 255: pop2
      // 256: pop2
      // 257: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 25a: ldc2_w -8517514879728385
      // 25d: lload 4
      // 25f: pop2
      // 260: pop2
      // 261: checkcast java/lang/CharSequence
      // 264: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 267: iload 6
      // 269: ifne 20a
      // 26c: iload 6
      // 26e: ifne 2af
      // 271: ifeq 2ab
      // 274: goto 285
      // 277: ldc2_w -8482765297699268
      // 27a: lload 4
      // 27c: pop2
      // 27d: pop2
      // 27e: checkcast net/minecraft/class_151
      // 281: invokestatic org/rusherhack/client/impl/C_F0F09E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 284: athrow
      // 285: aload 1
      // 286: aload 10
      // 288: ldc2_w -4869747513988759
      // 28b: lload 4
      // 28d: pop2
      // 28e: pop2
      // 28f: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 294: pop
      // 295: iload 6
      // 297: ifeq 1fd
      // 29a: goto 2ab
      // 29d: ldc2_w -8482765297699268
      // 2a0: lload 4
      // 2a2: pop2
      // 2a3: pop2
      // 2a4: checkcast net/minecraft/class_151
      // 2a7: invokestatic org/rusherhack/client/impl/C_F0F09E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2aa: athrow
      // 2ab: iinc 0 1
      // 2ae: iload 0
      // 2af: goto 239
      // 2b2: aload 1
      // 2b3: ldc2_w -4982092012446363
      // 2b6: lload 4
      // 2b8: pop2
      // 2b9: pop2
      // 2ba: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 2bd: ifeq 2f3
      // 2c0: iload 6
      // 2c2: ifeq 2e8
      // 2c5: goto 2d6
      // 2c8: ldc2_w -8482765297699268
      // 2cb: lload 4
      // 2cd: pop2
      // 2ce: pop2
      // 2cf: checkcast net/minecraft/class_151
      // 2d2: invokestatic org/rusherhack/client/impl/C_F0F09E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2d5: athrow
      // 2d6: bipush 0
      // 2d7: goto 2e9
      // 2da: ldc2_w -8482765297699268
      // 2dd: lload 4
      // 2df: pop2
      // 2e0: pop2
      // 2e1: checkcast net/minecraft/class_151
      // 2e4: invokestatic org/rusherhack/client/impl/C_F0F09E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2e7: athrow
      // 2e8: bipush 1
      // 2e9: ldc2_w -8054847909259905
      // 2ec: lload 4
      // 2ee: pop2
      // 2ef: pop2
      // 2f0: invokestatic org/rusherhack/client/impl/C_4E6970.ԟ (Z)V
      // 2f3: areturn
   }

   public IFeature ȃ(CommandProcessingSink param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_F0F09E.a J
      // 003: ldc2_w 28949372667693
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 2980421587014270374
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_4E6970.Ĭ ()Z
      // 011: istore 5
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: ldc2_w 2981076782048909912
      // 01a: lload 3
      // 01b: pop2
      // 01c: pop2
      // 01d: invokestatic org/rusherhack/client/api/RusherHackAPI.getModuleManager ()Lorg/rusherhack/core/feature/IFeatureManager;
      // 020: aload 2
      // 021: ldc2_w 2977148779681369316
      // 024: lload 3
      // 025: pop2
      // 026: pop2
      // 027: checkcast java/lang/String
      // 02a: invokeinterface org/rusherhack/core/feature/IFeatureManager.getFeature (Ljava/lang/String;)Ljava/util/Optional; 2
      // 02f: dup
      // 030: astore 0
      // 031: ldc2_w 2980837086617103749
      // 034: lload 3
      // 035: pop2
      // 036: pop2
      // 037: invokevirtual java/util/Optional.isPresent ()Z
      // 03a: iload 5
      // 03c: ifne 090
      // 03f: ifeq 06d
      // 042: goto 052
      // 045: ldc2_w 2981316060787990658
      // 048: lload 3
      // 049: pop2
      // 04a: pop2
      // 04b: checkcast net/minecraft/class_151
      // 04e: invokestatic org/rusherhack/client/impl/C_F0F09E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 051: athrow
      // 052: aload 0
      // 053: ldc2_w 2981169650471277548
      // 056: lload 3
      // 057: pop2
      // 058: pop2
      // 059: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 05c: checkcast org/rusherhack/core/feature/IFeature
      // 05f: areturn
      // 060: ldc2_w 2981316060787990658
      // 063: lload 3
      // 064: pop2
      // 065: pop2
      // 066: checkcast net/minecraft/class_151
      // 069: invokestatic org/rusherhack/client/impl/C_F0F09E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06c: athrow
      // 06d: ldc2_w 2977245890449049870
      // 070: lload 3
      // 071: pop2
      // 072: pop2
      // 073: invokestatic org/rusherhack/client/api/RusherHackAPI.getHudManager ()Lorg/rusherhack/client/api/system/IHudManager;
      // 076: aload 2
      // 077: ldc2_w 2977148779681369316
      // 07a: lload 3
      // 07b: pop2
      // 07c: pop2
      // 07d: checkcast java/lang/String
      // 080: invokeinterface org/rusherhack/core/feature/IFeatureManager.getFeature (Ljava/lang/String;)Ljava/util/Optional; 2
      // 085: dup
      // 086: astore 0
      // 087: ldc2_w 2980837086617103749
      // 08a: lload 3
      // 08b: pop2
      // 08c: pop2
      // 08d: invokevirtual java/util/Optional.isPresent ()Z
      // 090: iload 5
      // 092: ifne 0e6
      // 095: ifeq 0c3
      // 098: goto 0a8
      // 09b: ldc2_w 2981316060787990658
      // 09e: lload 3
      // 09f: pop2
      // 0a0: pop2
      // 0a1: checkcast net/minecraft/class_151
      // 0a4: invokestatic org/rusherhack/client/impl/C_F0F09E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a7: athrow
      // 0a8: aload 0
      // 0a9: ldc2_w 2981169650471277548
      // 0ac: lload 3
      // 0ad: pop2
      // 0ae: pop2
      // 0af: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 0b2: checkcast org/rusherhack/core/feature/IFeature
      // 0b5: areturn
      // 0b6: ldc2_w 2981316060787990658
      // 0b9: lload 3
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: checkcast net/minecraft/class_151
      // 0bf: invokestatic org/rusherhack/client/impl/C_F0F09E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c2: athrow
      // 0c3: ldc2_w 2980292452778977478
      // 0c6: lload 3
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: invokestatic org/rusherhack/client/api/RusherHackAPI.getWindowManager ()Lorg/rusherhack/client/api/system/IWindowManager;
      // 0cc: aload 2
      // 0cd: ldc2_w 2977148779681369316
      // 0d0: lload 3
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: checkcast java/lang/String
      // 0d6: invokeinterface org/rusherhack/core/feature/IFeatureManager.getFeature (Ljava/lang/String;)Ljava/util/Optional; 2
      // 0db: dup
      // 0dc: astore 0
      // 0dd: ldc2_w 2980837086617103749
      // 0e0: lload 3
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: invokevirtual java/util/Optional.isPresent ()Z
      // 0e6: iload 5
      // 0e8: ifne 151
      // 0eb: ifeq 119
      // 0ee: goto 0fe
      // 0f1: ldc2_w 2981316060787990658
      // 0f4: lload 3
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: checkcast net/minecraft/class_151
      // 0fa: invokestatic org/rusherhack/client/impl/C_F0F09E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fd: athrow
      // 0fe: aload 0
      // 0ff: ldc2_w 2981169650471277548
      // 102: lload 3
      // 103: pop2
      // 104: pop2
      // 105: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 108: checkcast org/rusherhack/core/feature/IFeature
      // 10b: areturn
      // 10c: ldc2_w 2981316060787990658
      // 10f: lload 3
      // 110: pop2
      // 111: pop2
      // 112: checkcast net/minecraft/class_151
      // 115: invokestatic org/rusherhack/client/impl/C_F0F09E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 118: athrow
      // 119: ldc2_w 2977388565532239365
      // 11c: lload 3
      // 11d: pop2
      // 11e: pop2
      // 11f: invokestatic org/rusherhack/client/api/RusherHackAPI.getCommandManager ()Lorg/rusherhack/core/command/ICommandManager;
      // 122: aload 2
      // 123: ldc2_w 2977148779681369316
      // 126: lload 3
      // 127: pop2
      // 128: pop2
      // 129: checkcast java/lang/String
      // 12c: invokeinterface org/rusherhack/core/feature/IFeatureManager.getFeature (Ljava/lang/String;)Ljava/util/Optional; 2
      // 131: dup
      // 132: astore 0
      // 133: iload 5
      // 135: ifne 16e
      // 138: ldc2_w 2980837086617103749
      // 13b: lload 3
      // 13c: pop2
      // 13d: pop2
      // 13e: invokevirtual java/util/Optional.isPresent ()Z
      // 141: goto 151
      // 144: ldc2_w 2981316060787990658
      // 147: lload 3
      // 148: pop2
      // 149: pop2
      // 14a: checkcast net/minecraft/class_151
      // 14d: invokestatic org/rusherhack/client/impl/C_F0F09E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 150: athrow
      // 151: ifeq 172
      // 154: aload 0
      // 155: ldc2_w 2981169650471277548
      // 158: lload 3
      // 159: pop2
      // 15a: pop2
      // 15b: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 15e: goto 16e
      // 161: ldc2_w 2981316060787990658
      // 164: lload 3
      // 165: pop2
      // 166: pop2
      // 167: checkcast net/minecraft/class_151
      // 16a: invokestatic org/rusherhack/client/impl/C_F0F09E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16d: athrow
      // 16e: checkcast org/rusherhack/core/feature/IFeature
      // 171: areturn
      // 172: new org/rusherhack/core/command/exceptions/ArgumentException
      // 175: dup
      // 176: getstatic org/rusherhack/client/impl/C_F0F09E.c Ljava/lang/String;
      // 179: ldc2_w 2981206869547536758
      // 17c: lload 3
      // 17d: pop2
      // 17e: pop2
      // 17f: checkcast java/lang/String
      // 182: invokestatic org/rusherhack/core/bind/BindManagerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 185: bipush 3
      // 186: bipush 1
      // 187: ishr
      // 188: dup
      // 189: dup
      // 18a: pop2
      // 18b: anewarray 5
      // 18e: bipush 1
      // 18f: dup
      // 190: pop2
      // 191: dup
      // 192: bipush 3
      // 193: bipush 3
      // 194: ixor
      // 195: bipush 1
      // 196: dup
      // 197: pop2
      // 198: aload 2
      // 199: aastore
      // 19a: ldc2_w 2980473365871905279
      // 19d: lload 3
      // 19e: invokedynamic s (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_F0F09E.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: invokespecial org/rusherhack/core/command/exceptions/ArgumentException.<init> (Ljava/lang/String;)V
      // 1a6: athrow
   }

   static {
      b();
      long var0 = a ^ 11261282634225L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("\"S\u0090O\u0012e\u009fú«Mð«bã )\u0013Ç<«,\u009a1R".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      c = var5;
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

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      } else {
         Object var5 = d[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 10;
               case 1 -> 37;
               case 2 -> 14;
               case 3 -> 21;
               case 4 -> 8;
               case 5 -> 30;
               case 6 -> 59;
               case 7 -> 11;
               case 8 -> 1;
               case 9 -> 57;
               case 10 -> 7;
               case 11 -> 23;
               case 12 -> 56;
               case 13 -> 26;
               case 14 -> 18;
               case 15 -> 22;
               case 16 -> 9;
               case 17 -> 20;
               case 18 -> 48;
               case 19 -> 3;
               case 20 -> 53;
               case 21 -> 28;
               case 22 -> 15;
               case 23 -> 25;
               case 24 -> 51;
               case 25 -> 62;
               case 26 -> 19;
               case 27 -> 63;
               case 28 -> 41;
               case 29 -> 33;
               case 30 -> 55;
               case 31 -> 4;
               case 32 -> 45;
               case 33 -> 36;
               case 34 -> 38;
               case 35 -> 42;
               case 36 -> 31;
               case 37 -> 43;
               case 38 -> 61;
               case 39 -> 32;
               case 40 -> 12;
               case 41 -> 44;
               case 42 -> 60;
               case 43 -> 29;
               case 44 -> 58;
               case 45 -> 47;
               case 46 -> 40;
               case 47 -> 27;
               case 48 -> 46;
               case 49 -> 50;
               case 50 -> 39;
               case 51 -> 5;
               case 52 -> 49;
               case 53 -> 13;
               case 54 -> 0;
               case 55 -> 35;
               case 56 -> 17;
               case 57 -> 52;
               case 58 -> 2;
               case 59 -> 16;
               case 60 -> 24;
               case 61 -> 54;
               case 62 -> 6;
               default -> 34;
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

            e[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      d[0] = "\u0004U5JS0\u0018O7\u0016I$\bL|\u0007N7\u000e\t!\u0001U1\u0002I5Jr \u001fS;\nF";
      d[1] = boolean.class;
      e[1] = "java/lang/Boolean";
      d[2] = "=mxk!A#eb$C]$x";
      d[3] = "-cJca:&l[,\u00004-g_v";
      d[4] = "bG\u0000l\u001c\\~]\u00020\u0006Hn^I!\u0002@h[\u0013l\u000fYd\u001b57\u001dAhG/#\rBLe.";
      d[5] = "`\u001c/AH\b|\u0006-\u001dR\u001cl\u0005f\fV\u0014j\u0000<A[\rf@;\u0016I\tj\u0003f&r\bk#)\u0001[\u001aj\u001c";
      d[6] = "=\u0006a'^S#\u000e{h9R2\u0015v2\u001fT";
      d[7] = "RjFd tYeW+]lJb^b";
      d[8] = "^\u001b\u001ftY3U\u0014\u000e;>+Q\b\bw\u001b:";
      d[9] = "p@1\r\u0017RlZ3Q\rF|Yx@\nUz\u001c0F\u0004Sj@3\r,azS\"V\u0017BRS8B\u0002Bm";
      d[10] = "/\u000f\f~\f03\u0015\u000e\"\u0016$#\u0016E3\u00117%S\u0002>\n 2\u001b\n3\u001b6n4%1\u0013 $";
      d[11] = "\u0011{xWacd[sXp,\u0019C`_yeq";
      d[12] = "-^J(\u0005T1DHt\u001f@!G\u0003e\u001bH'BY(\u001eL2@\u0003ο";
      d[13] = "(F{Pek(Fl\fid2\rl\u0012iq5|>K9";
      d[14] = "(\"+\u0001}7#-:N\u00103#1\u000e\u0005\".'->\u0005";
      d[15] = "[R\u0015\u001csxGH\u0017@ilWK\\QmdQN\u0006\u001c`}]\u000e\u0001KryQM\\{VdZD\u001dELlZA\u0015Ws";
      d[16] = "+-*/*]77(s0I'4cb4A!19/1E43cҥ";
      d[17] = void.class;
      e[17] = "java/lang/Void";
      d[18] = ",\u0013\u0012\u0002\n\b0\t\u0010^\u0010\u001c \n[O\u0017\u000f&O\u0016C\u0015\u0010\"\u000f\u0011\u0002\b\u000f,\u0002\u0010_\u000b\u0014-\u0006[o\u0017\u0010.\u0000\u001bH(\u000f,\u0002\u0010_\u000b\u0014-\u0006&E\u0016\u0016";
      d[19] = "B\u0002G\fgc^\u0018EP}wN\u001b\u000eAzdH^FGtbX\u0002E\f\\PH\u0011TWgs";
      d[20] = "~\u001e^HWn`\u0016D\u00076k`\u0016GG\u0018w";
      d[21] = "k\u0003I)(cw\u0019Ku2wg\u001a\u0000d5da_Mh7{e\u001fJ)\u0013Uk\u001cCf4rI\u0010@f=sv";
      d[22] = "\fxr-:\u001c\u0010bpq \b\u0000a;`'\u001b\u0006$wj&\rMH|m,$\u0002dtd-\u001b!kff";
      d[23] = "(9'4/\u0002]\u0019,;>M<\u0017'0:\u0017H";
      d[24] = "MOc*p|\u000f\\4JՍ\u0004M\u0005rq7=\nLc*L";
      d[25] = "VHhb\u0010eZC-n-ȔfR/0A!\u0004HnbF\u001fZG+tP\"\u000b^o}-sY\u00009fMx\\In\f";
      d[26] = ".eVIDf/o\u001e\u0019/i})jDFzm/I)\u0013xm-Y\u0014Ba)$$D\u0010bun\u0015JB{,U";
      d[27] = "$M\r\u0004>'s\\M\u001c\u0002?q[|]c: \u000e\u000e\u001d97|7EW~mf\u000e\u0002\u001eo6\u001d";
      d[28] = "\u0013,F\u0014D!\u0014>V[\"%E:l\u001bN\u000fA E\tO0(}R\u0001\\(A'@\u001c\\J";
      d[29] = "ns_-U;l-\u000fvn:?aHHT=>,\r:\u0014g3p4";
      d[30] = "mmh^m[j\u007fx\u0011\u000b_;{IKnU?anibV?hoV\u000b]*jmIiYl83,";
      d[31] = "ukP/E>$r\u0014&8\u007f.QJ(Uy\u0002|V:8?7hU*\u0005n.,\\W";
      d[32] = "7.\u000e\rt({h\t^\u0018uuz\u0011^dss\u0017WUsq2pU\u000b#*\t";
      d[33] = "\r\u0018;D6v\u0003J\"\u001d\r&\u001b\u007f%Lv*\u0006[_\u0018=;[\\f_t*\u0000'";
      d[34] = "\\\u0015g/G2[\u0007w`!6\n\u0003H:M$\u0003\u0012H4G0\b\u0012w]\u001fi\u0015\u001ff=\u001ec]O\r";
      d[35] = "WKea0'W@\" N4\u0005^Q</2\u0013OcXq)\u0019^q>) YL\u0018";
      d[36] = ")\u001e\u0012\u0006?=y\u0011I\u001fQ-GLT\u0005)|z\u001dMA \u0001{\u000eW\u0000,<*\u0017\u0013\tQ";
      d[37] = "?\u0017@PA\u000e1EY\tzP?T$\u000f\u001bSo\u0011VOA^3(";
      d[38] = "\u0006}PUlh\nv\u0015YQ{6=W\u000b<oTk\u001e\u0000?\u0012\u00075^V,pQ|UUQ";
      d[39] = "/GfT0S~^\"]M\u0005t_gE,\bh9*Rr\tm\u0001p\u0010+_\u0013\u0000+Pv\u0015*GbA-n";
      d[40] = "B3\u001f}.\n@mO&\u0015\r\u0017*2ue\u0011~hDd.\u0016G/\ruum";
      d[41] = "U4\u0013= 8R&\u0003rF<\u0003\"&. ?\t!<& :\u00013\u0003O/)\u0001/\u000b/!5\u0004/y";
      d[42] = "oL/LgO>UkE\u001a\u001c4H7]froL/LgO>UkE\u001a\u001d:\u0002iY}LbRj4&\f.J/\tw\u0015jCR";
      d[43] = "\u0017Y\t|\u0013WALF8}Đ}\t\bxFODNAi\u001d4";
      d[44] = "o\u007frf&i9j=\"Hԝ\u0005/sbsq<h:s(\nok%zqiyv9dH";
      d[45] = "1\u000b\u0000\u00183 0\u0001HHX/bG<\u00151<rA\u001f\u0003X~6^H\u0014d2pY\u001bx";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4]);
            d[var4] = var5;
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = e[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               d[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     d[var4] = var13;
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
               var12 = f(254929630232970L, 0L);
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = e[var4];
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
               d[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(254929630232970L, 0L);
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
                     d[var4] = var19;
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
               var23 = f(254929630232970L, 0L);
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
         if (var8 != 199 && var8 != 'S' && var8 != 196 && var8 != 'a') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'W') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 's') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 199) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'S') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 196) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_F0F09E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
