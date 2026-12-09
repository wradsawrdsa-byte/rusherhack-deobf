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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2248;
import net.minecraft.class_758.class_4596;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BlockListSetting;
import org.rusherhack.client.impl.events.game.render.EventRenderFog;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Module_A93C6F extends ToggleableModule {
   private final BlockListSetting դ;
   private final Timer ϧ;
   public final EnumSetting<Enum_2F96E2> Ξ;
   public static Module_A93C6F ư;
   private static final long a = C_D10D50.a(-5252574209667000250L, -4054092307506041920L, MethodHandles.lookup().lookupClass()).a(2007311811499L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[97];
   private static final String[] g = new String[97];

   public Module_A93C6F() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_A93C6F.a J
      // 003: ldc2_w 75277797188662
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: aload 4
      // 00d: sipush 1037
      // 010: ldc2_w 3470247998665234992
      // 013: lload 1
      // 014: lxor
      // 015: pop2
      // 016: pop
      // 017: ldc "Xray"
      // 019: sipush 20410
      // 01c: ldc2_w 2584468142544802181
      // 01f: lload 1
      // 020: lxor
      // 021: pop2
      // 022: pop
      // 023: ldc "See ores through blocks"
      // 025: ldc2_w -5037166817909107092
      // 028: lload 1
      // 029: pop2
      // 02a: pop2
      // 02b: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.RENDER Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 02e: invokespecial org/rusherhack/client/api/feature/module/ToggleableModule.<init> (Ljava/lang/String;Ljava/lang/String;Lorg/rusherhack/client/api/feature/module/ModuleCategory;)V
      // 031: ldc2_w -5035536604935651545
      // 034: lload 1
      // 035: pop2
      // 036: pop2
      // 037: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 03a: new org/rusherhack/core/setting/EnumSetting
      // 03d: aload 4
      // 03f: dup
      // 040: pop2
      // 041: dup
      // 042: sipush 13311
      // 045: ldc2_w 3182379831139610052
      // 048: lload 1
      // 049: lxor
      // 04a: pop2
      // 04b: pop
      // 04c: ldc "Mode"
      // 04e: ldc2_w -5038572118072367737
      // 051: lload 1
      // 052: pop2
      // 053: pop2
      // 054: checkcast java/lang/String
      // 057: pop
      // 058: ldc "Mode"
      // 05a: ldc2_w -5036969655495466041
      // 05d: lload 1
      // 05e: pop2
      // 05f: pop2
      // 060: getstatic org/rusherhack/client/impl/Enum_2F96E2.NORMAL Lorg/rusherhack/client/impl/Enum_2F96E2;
      // 063: invokespecial org/rusherhack/core/setting/EnumSetting.<init> (Ljava/lang/String;Ljava/lang/Enum;)V
      // 066: aload 4
      // 068: dup_x1
      // 069: invokedynamic accept (Lorg/rusherhack/client/impl/Module_A93C6F;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, org/rusherhack/client/impl/Module_A93C6F.lambda$new$0 (Lorg/rusherhack/client/impl/Enum_2F96E2;)V, (Lorg/rusherhack/client/impl/Enum_2F96E2;)V ]
      // 06e: ldc2_w -5042052139942680980
      // 071: lload 1
      // 072: pop2
      // 073: pop2
      // 074: checkcast java/util/function/Consumer
      // 077: invokevirtual org/rusherhack/core/setting/EnumSetting.onChange (Ljava/util/function/Consumer;)Lorg/rusherhack/core/setting/EnumSetting;
      // 07a: putfield org/rusherhack/client/impl/Module_A93C6F.Ξ Lorg/rusherhack/core/setting/EnumSetting;
      // 07d: new org/rusherhack/client/api/setting/BlockListSetting
      // 080: aload 4
      // 082: dup_x1
      // 083: dup
      // 084: pop2
      // 085: dup
      // 086: sipush 523
      // 089: ldc2_w 8452843769958636593
      // 08c: lload 1
      // 08d: lxor
      // 08e: pop2
      // 08f: pop
      // 090: ldc "Blocks"
      // 092: ldc2_w -5042240884960316797
      // 095: lload 1
      // 096: pop2
      // 097: pop2
      // 098: checkcast java/lang/String
      // 09b: pop
      // 09c: ldc "Blocks"
      // 09e: sipush 30140
      // 0a1: ldc2_w 410099419226106754
      // 0a4: lload 1
      // 0a5: lxor
      // 0a6: pop2
      // 0a7: pop
      // 0a8: ldc "Modify the Xray Blocks"
      // 0aa: ldc2_w -5038572118072367737
      // 0ad: lload 1
      // 0ae: pop2
      // 0af: pop2
      // 0b0: checkcast java/lang/String
      // 0b3: pop
      // 0b4: ldc "Modify the Xray Blocks"
      // 0b6: bipush 2
      // 0b7: bipush 1
      // 0b8: dup
      // 0b9: pop2
      // 0ba: anewarray 127
      // 0bd: bipush 1
      // 0be: dup
      // 0bf: pop2
      // 0c0: dup
      // 0c1: bipush 5
      // 0c2: bipush 3
      // 0c3: ishr
      // 0c4: bipush 1
      // 0c5: dup
      // 0c6: pop2
      // 0c7: sipush 3374
      // 0ca: ldc2_w 6932997730766197527
      // 0cd: lload 1
      // 0ce: lxor
      // 0cf: pop2
      // 0d0: pop
      // 0d1: ldc "ores"
      // 0d3: ldc2_w -5042240884960316797
      // 0d6: lload 1
      // 0d7: pop2
      // 0d8: pop2
      // 0d9: checkcast java/lang/String
      // 0dc: pop
      // 0dd: ldc "ores"
      // 0df: ldc2_w -5037072778230529183
      // 0e2: lload 1
      // 0e3: invokedynamic ÿ (Ljava/lang/Object;JJ)[Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_A93C6F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: ldc2_w -5035705681849114171
      // 0eb: lload 1
      // 0ec: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/util/stream/Stream; bsm=org/rusherhack/client/impl/Module_A93C6F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: aastore
      // 0f2: dup
      // 0f3: bipush 1
      // 0f4: dup
      // 0f5: pop2
      // 0f6: bipush 5
      // 0f7: bipush 2
      // 0f8: bipush 3
      // 0f9: ixor
      // 0fa: dup_x1
      // 0fb: dup
      // 0fc: pop2
      // 0fd: anewarray 30
      // 100: bipush 1
      // 101: dup
      // 102: pop2
      // 103: dup
      // 104: bipush 5
      // 105: bipush 3
      // 106: ishr
      // 107: bipush 1
      // 108: dup
      // 109: pop2
      // 10a: ldc2_w -5035191653983298839
      // 10d: lload 1
      // 10e: invokedynamic o (JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_A93C6F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: aastore
      // 114: dup
      // 115: bipush 5
      // 116: bipush 2
      // 117: ishr
      // 118: dup
      // 119: dup
      // 11a: pop2
      // 11b: ldc2_w -5036177409332838986
      // 11e: lload 1
      // 11f: invokedynamic o (JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_A93C6F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: aastore
      // 125: dup
      // 126: bipush 2
      // 127: bipush 1
      // 128: dup
      // 129: pop2
      // 12a: ldc2_w -5036535063378127324
      // 12d: lload 1
      // 12e: invokedynamic o (JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_A93C6F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: aastore
      // 134: dup
      // 135: bipush 3
      // 136: bipush 1
      // 137: dup
      // 138: pop2
      // 139: ldc2_w -5042790979980814612
      // 13c: lload 1
      // 13d: invokedynamic o (JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_A93C6F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: aastore
      // 143: dup
      // 144: bipush 4
      // 145: bipush 1
      // 146: dup
      // 147: pop2
      // 148: ldc2_w -5037025167878926135
      // 14b: lload 1
      // 14c: invokedynamic o (JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_A93C6F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: aastore
      // 152: ldc2_w -5035705681849114171
      // 155: lload 1
      // 156: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/util/stream/Stream; bsm=org/rusherhack/client/impl/Module_A93C6F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: aastore
      // 15c: ldc2_w -5036480900422329037
      // 15f: lload 1
      // 160: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/util/stream/Stream; bsm=org/rusherhack/client/impl/Module_A93C6F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: invokedynamic apply ()Ljava/util/function/IntFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (I)Ljava/lang/Object;, org/rusherhack/client/impl/Module_A93C6F.lambda$new$1 (I)[Lnet/minecraft/class_2248;, (I)[Lnet/minecraft/class_2248; ]
      // 16a: ldc2_w -5035398130506579520
      // 16d: lload 1
      // 16e: pop2
      // 16f: pop2
      // 170: checkcast java/util/function/IntFunction
      // 173: invokeinterface java/util/stream/Stream.toArray (Ljava/util/function/IntFunction;)[Ljava/lang/Object; 2
      // 178: checkcast [Lnet/minecraft/class_2248;
      // 17b: invokespecial org/rusherhack/client/api/setting/BlockListSetting.<init> (Ljava/lang/String;Ljava/lang/String;[Lnet/minecraft/class_2248;)V
      // 17e: putfield org/rusherhack/client/impl/Module_A93C6F.դ Lorg/rusherhack/client/api/setting/BlockListSetting;
      // 181: astore 3
      // 182: bipush 2
      // 183: bipush 3
      // 184: ixor
      // 185: aload 4
      // 187: dup
      // 188: dup_x2
      // 189: new org/rusherhack/core/utils/Timer
      // 18c: aload 4
      // 18e: dup
      // 18f: pop2
      // 190: dup
      // 191: invokespecial org/rusherhack/core/utils/Timer.<init> ()V
      // 194: putfield org/rusherhack/client/impl/Module_A93C6F.ϧ Lorg/rusherhack/core/utils/Timer;
      // 197: ldc2_w -5042302015478177635
      // 19a: lload 1
      // 19b: pop2
      // 19c: pop2
      // 19d: putstatic org/rusherhack/client/impl/Module_A93C6F.ư Lorg/rusherhack/client/impl/Module_A93C6F;
      // 1a0: bipush 1
      // 1a1: dup
      // 1a2: pop2
      // 1a3: anewarray 200
      // 1a6: bipush 1
      // 1a7: dup
      // 1a8: pop2
      // 1a9: dup
      // 1aa: bipush 3
      // 1ab: bipush 4
      // 1ac: iand
      // 1ad: bipush 1
      // 1ae: dup
      // 1af: pop2
      // 1b0: aload 4
      // 1b2: ldc2_w -5035133581475603972
      // 1b5: lload 1
      // 1b6: pop2
      // 1b7: pop2
      // 1b8: getfield org/rusherhack/client/impl/Module_A93C6F.դ Lorg/rusherhack/client/api/setting/BlockListSetting;
      // 1bb: aastore
      // 1bc: ldc2_w -5036412584796007522
      // 1bf: lload 1
      // 1c0: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_A93C6F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: aload 4
      // 1c7: ldc2_w -5035133581475603972
      // 1ca: lload 1
      // 1cb: pop2
      // 1cc: pop2
      // 1cd: getfield org/rusherhack/client/impl/Module_A93C6F.դ Lorg/rusherhack/client/api/setting/BlockListSetting;
      // 1d0: aload 4
      // 1d2: invokedynamic accept (Lorg/rusherhack/client/impl/Module_A93C6F;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, org/rusherhack/client/impl/Module_A93C6F.lambda$new$2 (Lorg/rusherhack/core/setting/ListSetting$ListHolder;)V, (Lorg/rusherhack/core/setting/ListSetting$ListHolder;)V ]
      // 1d7: ldc2_w -5036348073920102795
      // 1da: lload 1
      // 1db: pop2
      // 1dc: pop2
      // 1dd: checkcast java/util/function/Consumer
      // 1e0: invokevirtual org/rusherhack/core/setting/ListSetting.onChange (Ljava/util/function/Consumer;)Lorg/rusherhack/core/setting/ListSetting;
      // 1e3: new org/rusherhack/client/impl/C_063B22
      // 1e6: dup
      // 1e7: sipush 32658
      // 1ea: ldc2_w 7145411843291865514
      // 1ed: lload 1
      // 1ee: lxor
      // 1ef: pop2
      // 1f0: pop
      // 1f1: ldc "05)>"
      // 1f3: ldc2_w -5038572118072367737
      // 1f6: lload 1
      // 1f7: pop2
      // 1f8: pop2
      // 1f9: checkcast java/lang/String
      // 1fc: pop
      // 1fd: ldc "xray"
      // 1ff: bipush 21
      // 201: ldc2_w 4362786955563179561
      // 204: lload 1
      // 205: lxor
      // 206: pop2
      // 207: pop
      // 208: ldc "blocks"
      // 20a: ldc2_w -5042240884960316797
      // 20d: lload 1
      // 20e: pop2
      // 20f: pop2
      // 210: checkcast java/lang/String
      // 213: pop
      // 214: ldc "blocks"
      // 216: invokespecial org/rusherhack/client/impl/C_063B22.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 219: astore 0
      // 21a: pop
      // 21b: aload 0
      // 21c: aload 3
      // 21d: ifnull 261
      // 220: ldc2_w -5037214647695755881
      // 223: lload 1
      // 224: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/io/File; bsm=org/rusherhack/client/impl/Module_A93C6F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 229: ldc2_w -5035065076307090823
      // 22c: lload 1
      // 22d: pop2
      // 22e: pop2
      // 22f: invokevirtual java/io/File.exists ()Z
      // 232: ifeq 2fb
      // 235: goto 245
      // 238: ldc2_w -5042516151071948631
      // 23b: lload 1
      // 23c: pop2
      // 23d: pop2
      // 23e: checkcast net/minecraft/class_151
      // 241: invokestatic org/rusherhack/client/impl/Module_A93C6F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 244: athrow
      // 245: aload 0
      // 246: dup
      // 247: dup_x1
      // 248: ldc2_w -5042403633778566077
      // 24b: lload 1
      // 24c: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_A93C6F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 251: goto 261
      // 254: ldc2_w -5042516151071948631
      // 257: lload 1
      // 258: pop2
      // 259: pop2
      // 25a: checkcast net/minecraft/class_151
      // 25d: invokestatic org/rusherhack/client/impl/Module_A93C6F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 260: athrow
      // 261: ldc2_w -5035374797521018121
      // 264: lload 1
      // 265: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_A93C6F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26a: ldc2_w -5042756982746954763
      // 26d: lload 1
      // 26e: pop2
      // 26f: pop2
      // 270: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 275: dup
      // 276: astore 0
      // 277: ldc2_w -5036228344923786870
      // 27a: lload 1
      // 27b: pop2
      // 27c: pop2
      // 27d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 282: ifeq 2cb
      // 285: aload 0
      // 286: ldc2_w -5042126577908925186
      // 289: lload 1
      // 28a: pop2
      // 28b: pop2
      // 28c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 291: checkcast org/rusherhack/client/impl/C_BA9177
      // 294: astore 5
      // 296: aload 3
      // 297: ifnull 2fb
      // 29a: aload 0
      // 29b: aload 4
      // 29d: ldc2_w -5035133581475603972
      // 2a0: lload 1
      // 2a1: pop2
      // 2a2: pop2
      // 2a3: getfield org/rusherhack/client/impl/Module_A93C6F.դ Lorg/rusherhack/client/api/setting/BlockListSetting;
      // 2a6: aload 5
      // 2a8: ldc2_w -5042647955525479502
      // 2ab: lload 1
      // 2ac: pop2
      // 2ad: pop2
      // 2ae: invokevirtual org/rusherhack/client/impl/C_BA9177.Ҟ ()Lnet/minecraft/class_2248;
      // 2b1: ldc2_w -5036728422781327154
      // 2b4: lload 1
      // 2b5: pop2
      // 2b6: pop2
      // 2b7: invokevirtual org/rusherhack/core/setting/ListSetting.add (Ljava/lang/Object;)Z
      // 2ba: pop
      // 2bb: goto 277
      // 2be: ldc2_w -5042516151071948631
      // 2c1: lload 1
      // 2c2: pop2
      // 2c3: pop2
      // 2c4: checkcast net/minecraft/class_151
      // 2c7: invokestatic org/rusherhack/client/impl/Module_A93C6F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2ca: athrow
      // 2cb: ldc2_w -5036138034947229588
      // 2ce: lload 1
      // 2cf: pop2
      // 2d0: pop2
      // 2d1: getstatic org/rusherhack/client/џ.π Lorg/rusherhack/client/џ;
      // 2d4: ldc2_w -5042617268404070091
      // 2d7: lload 1
      // 2d8: invokedynamic Í (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_75C6FC; bsm=org/rusherhack/client/impl/Module_A93C6F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dd: ldc2_w -5041876551967914255
      // 2e0: lload 1
      // 2e1: invokedynamic Í (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_E4830C; bsm=org/rusherhack/client/impl/Module_A93C6F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e6: aload 4
      // 2e8: ldc2_w -5035133581475603972
      // 2eb: lload 1
      // 2ec: pop2
      // 2ed: pop2
      // 2ee: getfield org/rusherhack/client/impl/Module_A93C6F.դ Lorg/rusherhack/client/api/setting/BlockListSetting;
      // 2f1: ldc2_w -5036828621059222384
      // 2f4: lload 1
      // 2f5: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_A93C6F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fa: pop
      // 2fb: return
   }

   @Subscribe
   private void å(EventRenderFog var1) {
      long var2 = a ^ 120369373664149L;
      EventRenderFog var5 = var1;

      try {
         long var6 = -8232755019865910901L;
         class_4596 var10000 = var5.u();
         var6 = -8240028262069324767L;
         if (var10000 == class_4596.field_60102) {
            long var10004 = -8233036268711976240L;
            var5.ѭ(-1.0F);
            long var10002 = -8234479634896066272L;
            var5.Ӎ(1000000.0F);
         }
      } catch (class_151 var4) {
         long var10001 = -8239815688123713782L;
         throw a(var4);
      }
   }

   public boolean ǡ(class_2248 var1) {
      long var2 = a ^ 18525110498912L;
      long var10001 = -6320300697103594582L;
      long var10002 = -6319594205117287098L;
      return this.դ.contains(var1);
   }

   @Override
   public void onDisable() {
      long var1 = a ^ 32315673417831L;
      long var10000 = -4157459042906189523L;
      int var10001 = 5 >> 2;
      int var10003 = 5 >> 2;
      long var10002 = -4157440320530002107L;
      Globals.mc.field_1730 = (boolean)var10001;
      long var3 = -4155313450128337018L;
      this.ւ();
   }

   private void ւ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_A93C6F.a J
      // 03: ldc2_w 18753236073870
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -6654495766323632481
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 11: astore 3
      // 12: ldc2_w -6654999266218330940
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1b: aload 3
      // 1c: ifnull 52
      // 1f: ldc2_w -6647893942897519401
      // 22: lload 1
      // 23: pop2
      // 24: pop2
      // 25: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 28: ifnonnull 49
      // 2b: goto 3b
      // 2e: ldc2_w -6648096734418642671
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast net/minecraft/class_151
      // 37: invokestatic org/rusherhack/client/impl/Module_A93C6F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3a: athrow
      // 3b: return
      // 3c: ldc2_w -6648096734418642671
      // 3f: lload 1
      // 40: pop2
      // 41: pop2
      // 42: checkcast net/minecraft/class_151
      // 45: invokestatic org/rusherhack/client/impl/Module_A93C6F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 48: athrow
      // 49: ldc2_w -6654999266218330940
      // 4c: lload 1
      // 4d: pop2
      // 4e: pop2
      // 4f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 52: ldc2_w -6654627791358973301
      // 55: lload 1
      // 56: pop2
      // 57: pop2
      // 58: getfield net/minecraft/class_310.field_1769 Lnet/minecraft/class_761;
      // 5b: ldc2_w -6647409937983859949
      // 5e: lload 1
      // 5f: pop2
      // 60: pop2
      // 61: invokevirtual net/minecraft/class_761.method_3279 ()V
      // 64: aload 0
      // 65: ldc2_w -6654235471414173429
      // 68: lload 1
      // 69: pop2
      // 6a: pop2
      // 6b: getfield org/rusherhack/client/impl/Module_A93C6F.ϧ Lorg/rusherhack/core/utils/Timer;
      // 6e: ldc2_w -6656018433980115990
      // 71: lload 1
      // 72: pop2
      // 73: pop2
      // 74: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 77: return
   }

   @Override
   public void onEnable() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_A93C6F.a J
      // 03: ldc2_w 55838502755654
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4364453556718795177
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 11: astore 3
      // 12: ldc2_w -4364952671707966452
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1b: aload 3
      // 1c: ifnull 5c
      // 1f: ldc2_w -4362355913014037473
      // 22: lload 1
      // 23: pop2
      // 24: pop2
      // 25: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 28: ifnonnull 53
      // 2b: goto 3b
      // 2e: ldc2_w -4362557604469360167
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast net/minecraft/class_151
      // 37: invokestatic org/rusherhack/client/impl/Module_A93C6F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3a: athrow
      // 3b: aload 0
      // 3c: ldc2_w -4364715061283083840
      // 3f: lload 1
      // 40: pop2
      // 41: pop2
      // 42: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.toggle ()V
      // 45: return
      // 46: ldc2_w -4362557604469360167
      // 49: lload 1
      // 4a: pop2
      // 4b: pop2
      // 4c: checkcast net/minecraft/class_151
      // 4f: invokestatic org/rusherhack/client/impl/Module_A93C6F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 52: athrow
      // 53: ldc2_w -4364952671707966452
      // 56: lload 1
      // 57: pop2
      // 58: pop2
      // 59: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 5c: bipush 2
      // 5d: bipush 5
      // 5e: iand
      // 5f: bipush 1
      // 60: dup
      // 61: pop2
      // 62: ldc2_w -4364865849542096284
      // 65: lload 1
      // 66: pop2
      // 67: pop2
      // 68: putfield net/minecraft/class_310.field_1730 Z
      // 6b: aload 0
      // 6c: ldc2_w -4362734861206580569
      // 6f: lload 1
      // 70: pop2
      // 71: pop2
      // 72: invokevirtual org/rusherhack/client/impl/Module_A93C6F.ւ ()V
      // 75: return
   }

   static {
      b();
      long var0 = a ^ 7003303220772L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[8];
      int var7 = 0;
      String var6 = "þ\u000f}\u0086ãxCã\u0017w\u0005â\u0089æô\u0087\u0010\u0019§.\u0092¡êò\u008e.cÖ¢»ü×è\u0010Á\u00adZV\u001dO\u0086z\u0007Á\u009d\u001d\u00877\"\u0093\u0010ÝI\u0090&¢d\u001bA\u0094b\u0002:Ä\u001b¡»(?à¤¨Ëý+E¾¿M`°0\u0012ÀÑ3¨:»Ë_\u001c\u0004+/\u0095F\tÕ %\u00107YM\u0011\u0015\u0085(\u0093nÂ\u0017g\u000f\u0083A/4Ãóx5ùÏ³ô6\u0081\u0095ÏCfÛ\u0091Å¨ÎN\t\u0081°!\u0016o+CnØ";
      int var8 = "þ\u000f}\u0086ãxCã\u0017w\u0005â\u0089æô\u0087\u0010\u0019§.\u0092¡êò\u008e.cÖ¢»ü×è\u0010Á\u00adZV\u001dO\u0086z\u0007Á\u009d\u001d\u00877\"\u0093\u0010ÝI\u0090&¢d\u001bA\u0094b\u0002:Ä\u001b¡»(?à¤¨Ëý+E¾¿M`°0\u0012ÀÑ3¨:»Ë_\u001c\u0004+/\u0095F\tÕ %\u00107YM\u0011\u0015\u0085(\u0093nÂ\u0017g\u000f\u0083A/4Ãóx5ùÏ³ô6\u0081\u0095ÏCfÛ\u0091Å¨ÎN\t\u0081°!\u0016o+CnØ"
         .length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     b = var9;
                     c = new String[8];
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

                  var6 = "ó\u000eÁò\u0015\u0010Ø÷©\u0085»°hí®ß\u0010§ß\u000bJX]ÙØEà\u007f¶\u0093Ä§Y";
                  var8 = "ó\u000eÁò\u0015\u0010Ø÷©\u0085»°hí®ß\u0010§ß\u000bJX]ÙØEà\u007f¶\u0093Ä§Y".length();
                  var5 = 16;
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

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 9264;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_A93C6F", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes("ISO-8859-1");
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
   }

   private static Object c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = c(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_A93C6F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      } else {
         Object var5 = f[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 18;
               case 1 -> 0;
               case 2 -> 35;
               case 3 -> 21;
               case 4 -> 33;
               case 5 -> 63;
               case 6 -> 61;
               case 7 -> 22;
               case 8 -> 2;
               case 9 -> 27;
               case 10 -> 32;
               case 11 -> 23;
               case 12 -> 15;
               case 13 -> 7;
               case 14 -> 55;
               case 15 -> 10;
               case 16 -> 38;
               case 17 -> 5;
               case 18 -> 9;
               case 19 -> 31;
               case 20 -> 30;
               case 21 -> 49;
               case 22 -> 53;
               case 23 -> 57;
               case 24 -> 24;
               case 25 -> 48;
               case 26 -> 1;
               case 27 -> 6;
               case 28 -> 56;
               case 29 -> 4;
               case 30 -> 12;
               case 31 -> 58;
               case 32 -> 36;
               case 33 -> 16;
               case 34 -> 19;
               case 35 -> 52;
               case 36 -> 42;
               case 37 -> 8;
               case 38 -> 37;
               case 39 -> 41;
               case 40 -> 13;
               case 41 -> 60;
               case 42 -> 45;
               case 43 -> 34;
               case 44 -> 51;
               case 45 -> 25;
               case 46 -> 17;
               case 47 -> 29;
               case 48 -> 14;
               case 49 -> 62;
               case 50 -> 47;
               case 51 -> 26;
               case 52 -> 39;
               case 53 -> 28;
               case 54 -> 20;
               case 55 -> 43;
               case 56 -> 46;
               case 57 -> 40;
               case 58 -> 44;
               case 59 -> 50;
               case 60 -> 54;
               case 61 -> 11;
               case 62 -> 59;
               default -> 3;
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

            g[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      f[0] = "'[l=B?;AnaX++B%p\\#-G\u007f=Y'8E%q";
      f[1] = "\u0002-W|?\u0006\u001e7U %\u0012\u000e4\u001e1!\u001a\b1D|,\u0003\u0004qC79\u0007\u00041W|\u000f\u001f\u0002<[\u001e$\u0000\u0019\fU&9\u001a\u00038";
      f[2] = "e_JMe{yEH\u0011\u007foiF\u0003\u0000x|o\u0003^\u0006czcCJM[gyY~\u0006czcCJ";
      f[3] = "\f>K \u0018`\u00071Zoyn\f:^5";
      f[4] = boolean.class;
      g[4] = "java/lang/Boolean";
      f[5] = "9\u000f\u0012`\u0004\u0003%\u0015\u0010<\u001e\u00175\u0016[-\u0019\u00043S\u0006+\u0002\u0002?\u0013\u0012`3\u0018#\u0010&+\u0002\u0002?\u0013\u0012";
      f[6] = "^HVk#\u001c@@L$k\u001cZJTcb\u0007\u001ajOd~\u001cYLR";
      f[7] = "\u001bvQ\u001aP1\u0007lSFJ%\u0017o\u0018WN-\u0011jB\u001aK)\u0004h\u0018Ï";
      f[8] = "4w\u007f6%T(m}j?@8n6{;H>kl6>L+i6Ʉ";
      f[9] = "\u00031r\u0019m\u0000\u001f+pEw\u0014\u000f(;Ts\u001c\t-a\u0019~\u0005\u0005m`Cv\u0019\u001fm\\Cz\u001897|[l";
      f[10] = "e\u001c#\nx\u0003n\u00132E\u0005\u001b}\u0014;\f";
      f[11] = "'/5f\u001b]9'/)|\\(<\"sZZ";
      f[12] = "\u0015r76Y\u001d\u0015r jU\u0012\u000f9 tU\u0007\bHr-\u0005";
      f[13] = "\\ ^C\u001by@:\\\u001f\u0001mP9\u0017\u000e\u0005eV<MCж";
      f[14] = "x\u0019:\u0017/(d\u00038K5<t\u0000sZ14r\u0005)\u0017<-~E>V3;~\fss.2y(2W;4p\u001e/X)4x\u0005";
      f[15] = "\u0016\n3RtE\n\u00101\u000enQ\u001a\u0013z\u001fiB\u001cV'\u0019tY\u0018\u0014=\u0006c\u001e0+1\u000eoQ\u0015\u0011.\u001dd\\\u001c";
      f[16] = void.class;
      g[16] = "java/lang/Void";
      f[17] = "\r@-?=[\r@:c1T\u0017\u000b:}1A\u0010zk#d\u0004";
      f[18] = "FN\u0012#|$FN\u0005\u007fp+\\\u0005\u0005ap>[tT?%u";
      f[19] = "\u0000\u0004CC%3\u001c\u001eA\u001f?'\f\u001d\n\u000e;/\n\u0018PC>+\u001f\u001a\nΧ";
      f[20] = "&Ge|\u0001\u00018O\u007f3c\u001d?R";
      f[21] = "DjY\u0015d`Xp[I~tHs\u0010Xz|NvJ\u0015weB6X^wa^j[\u0015{zOmR^8XD|KWs";
      f[22] = "S\u001f&v*\u001ez&:l(B`2*ocSg!,*>U|' j*\u001e[6=p$^oh";
      f[23] = "\tN\u0019\u001eD\u0000\u0005F\u0018U\r\f\u0005L\u0019_MA\tN\u0018\\F\f\u001e\u000f'DQ\n\u000bL\u0007";
      f[24] = ".)t\u0015'Z[\u0010j\u001d=\u0015\u0006\u0011l\u00110V[6j\u00064Z\u0018^";
      f[25] = "=:Q%L<#2Kj\u0011=%>F)L\u001a#)B%\u000f";
      f[26] = "]D\u000e\u0016J)A^\fJP=Q]G[T5WX\u001d\u0016Q1BZGӓ";
      f[27] = "\bj#U$0\u0014p!\t>$\u0004sj\u001897\u00026-\u0015\" \u0015~%\u001836IQ\u0016\u001e0 \u0015}*\u00183$\u0005t!";
      f[28] = "HXKA-\u0005TBI\u001d7\u0011DA\u0002\f3\u0019BDXA>\u0000N\u0004J\n>\u0004RXIA2\u001fC_@\nq=HNY\u0003:3F^I\b0\u0002^";
      f[29] = "aMf\u0006\u000e\u001e}WdZ\u0014\nmT/K\u0010\u0002kQu\u0006\u001d\u001bg\u0011bG\u0012\rgX/k\u0013\u0005hVf]\u000e\nzVnF";
      f[30] = "4V1%e\u001e1\u0019\u0001-'\u0012";
      f[31] = "\u0011I>P^F\rS<\fDR\u001dPw\u001d@Z\u001bU-PMC\u0017\u0015,\nE_\r\u0015+\u001bKZ\rO+\u0007\u0002q\u0012T:\u0015~V\u0019R*\n^J";
      f[32] = "!\u000fD`p:\u0017*D`gf\u001b%^+gx\u001b0YZ6&N{\u0011";
      f[33] = "\u0006QQnO.\u001aKS2U:\nH\u0018#Q2\fMBnT6\u0019O\u0018̰";
      f[34] = "\u0010Kk\u00042a\fQiX(u\u001cR\"I,}\u001aWx\u0004)y\u000fU\"ʪ";
      f[35] = "k:n\u0007WLu2tH\u001fLo8l\u000f\u0016W/\u0012v\u0012?Lo8l\u000f\u0016W";
      f[36] = "U)=\u001ag# \t6\u0015vlA\u0007=\u001er65";
      f[37] = "zb\u0003\f\u0003Ndj\u0019ClIbb\f\u001e";
      f[38] = "C\"V=:\u00166\u0002]2+YW\fV9/\u0003#";
      f[39] = "?\u007f\u0018h5s#e\u001a4/g3fQ%(t5#\u001a0\"h$#\f3%u3\u007f\u0016$\"(\u0003x\u001d5$t9o\u001a4\u0005g#h";
      f[40] = "\u0000JDR5e\u0000JS\u000e9j\u001a\u0001S\u00109\u007f\u001dp\u0003Mh";
      f[41] = "/L_zW,/LH&[#5\u0007H8[62v\u001dg\u0002";
      f[42] = ">)k\u0017\b7\"3iK\u0012#20\"Z\u0016+45x\u0017\u001b28uj\\\u001b6$)i\u0017\u0017-5.`\\T\u0016><kU\u001f#37it\u0015&$7i";
      f[43] = "[Z\u007fRPQG@}\u000eJEWC6\u001fNMQFlRCT]\u0006_\u0010MFUDk";
      f[44] = "yo\u0004Oo$yo\u0013\u0013c+c$\u0013\rc>dUGW3";
      f[45] = "sl_j\u0010Uov]6\nA\u007fu\u0016'\rRy0M0\u000bLo0l-\u000fEn";
      f[46] = "pW\u0016\u0012\u0014SpW\u0001N\u0018\\j\u001c\u0001P\u0018ImmU\tA\u001e}^\u0003O\ne*\u0007[\n";
      f[47] = "^+ZW9=B1X\u000b#)R2\u0013\u001a'!T7IW\"%A5\u0013\u001c=-_-NW,)\\<\u0013\u000b.&U<OW\u000e>T7I+.&U<O?$/";
      f[48] = float.class;
      g[48] = "java/lang/Float";
      f[49] = "#m(I2Os\u007f8\u0005\u000fY~[*\u001diQu\u0010v\u000fd\u0006%s'O2[\u0018+7\u00162\u0003i{%\u0006~>";
      f[50] = "\u000fc>u\u0007\u0004\u000b!'k7\u0013\u001c'9c[!Jaf57\u001c\u0017a6oUK\u0018!8\u0004";
      f[51] = "I\u0010y\u0013VK\u0012\u0000*\u001c6ȗtOm\u0007LZ\u0004\u001bqT_7";
      f[52] = "|\u0016<\u001b\u0019@sW,\u0002wRBVh\u0012\u001bO$\u00040\u0016G~}V9\u0010F\u0018/\u000e=Lw";
      f[53] = "j/\n*\u0010l->OIƙ\u0002j/\n*\u0010l->O";
      f[54] = "\u0002\u0004`LY#Y\u000f+F`>P\u0013&+Z6_\u001b#S\n<S\u000eZ";
      f[55] = "#%YW\u001cj?!\u0006_x`=*\\]/0d~\u0000\u000bxq>&^U\u001cm:yV";
      f[56] = "A\bl(R~\u0006\u0019)K\n\u0010N\u001a)z_ @\u001cd)c \u0013\u000bdwS.\u0015F7K";
      f[57] = "uPl\u0006}yu\u001ebW\u0019ʥDRoPda8\t\u007f\u0003k\u0001";
      f[58] = "jk\fG+#+\u007f\u0000FL26xQw&sa.PM5t *=\u001d*r4z_J%2:\u0011";
      f[59] = "\u0019STF\"\u000f\b\u0016\u0015\u0005NZ\u0003\u0005O\u0017\u0019\r\\X\u0014{5F\u0019\u0014IDtZ\u0018\u0004";
      f[60] = "YLmM>\u0014CStCZ\u0006R^pS\rQ\u000b\b-\u0001Z\u0003L\u0003oV#X\u0002Ax";
      f[61] = "\u0005\u0018\"oWAB\tg\f\u05ec/P\u0001!c\rM\u0007\u000eamf";
      f[62] = "\u000f\u00006FUR\u0013E.T2Ҿc\u0011.\u0014IA\u001aJ`V^(";
      f[63] = "~O\u0005Nn\u0000oV\u000b\u001aW\u0003o@\u0015\u001a+\u0005i-P\u0014m\u0005*V\u000b\u001f&\u000f\u0013";
      f[64] = "\u001bs)w\thH:5&o2DA/!\t:O\ns3\u0004m\u001fi\"sR0\"36.P3\u001f`\u007f2\u0001U";
      f[65] = "\"7S\u001a@\u00131\"]R<\u0004\"!C[@\u00135\u0015O\\@\u001f)!Y R\u0017*%AL_\f7%\"JZD %@\u001dU\u0004.N";
      f[66] = "sd\u0016\u0000\u0012Xi{\u000f\u000evJxv\u000b\u001e!\u001d! _HvOf+\u0014\u001b\u000f\u0014(i\u0003";
      f[67] = "w-,d^*,&gng1!1Pn\u0017-Hpfe\b>.t-a\rQ";
      f[68] = "&Va>.rn\u001ftaJӌV\u0016l'0ehYl'*\t<\u000075!kk\u000fw;J";
      f[69] = "Wm#|z@\u0004$?-\u001c\u0016\tr9*}\u001b\u0015\u0014\u007f-~\u0005\u0017l/'r\u0010n.5%s\u0012\b*~!v}";
      f[70] = "\u000b**Bpi\u000f; \u0019\u0012g\u0002>;An\f\n((En6^%5P\u0012l\u00078>Vm1\u001ef!(";
      f[71] = "d9\u0016E9X~&\u000fK]Jo+\u000b[\n\u001d6\u007fQ\u000b]Oqv\u0014^$\u0014?4\u0003";
      f[72] = "\u001dk\u0003aL/\u000f5\nh+n\u000e \u0000p+~\u0005a\u0002gI)\n!\f\f";
      f[73] = "a\u0001\u0010nA-n\u0000\u0004.\"\rG<*\u001ffKa\u0001\u0010nA-n\u0000\u0004.";
      f[74] = "Z\u001e2bm\u0016\tW.3\u000bB\u000f\u000bTgeI\u001b\u001e,7oE\u000egn-mD\f\u0001jfiAc";
      f[75] = "O$I+K\u0014\u001b8\u001a8&ѭr?Z1[\u0019\u000b1I`XdH.F>I\u0002LeB;&";
      f[76] = "vl\u0016<+2ff\u0016 F\u000fYZ!\u0013\u001cUvl\u0016<+2ff\u0016 ";
      f[77] = "^c\u0017GqpAvLY\u0016|Pe<Tr~=}KMw)\u0005y\u0000E&\u0013";
      f[78] = "RaN\u0006(EH~W\bLWYsS\u0018\u001b\u0000\u0000&\rKLRG.L\u001d5\t\tl[";
      f[79] = "C\u0012W%/u\u0018\f[!B%J\u0015z(%!D\u00120s}$KXV!% \u0017iU,({\u0019\u0013\u000f=-#'";
      f[80] = "\u001e;D\u0006f_\u0004$]\b\u0002M\u0015)Y\u0018U\u0019N}\u0005E\u0002H\u000btF\u001d{\u0013E6Q";
      f[81] = "{ .RTF<1k1Ί(:oy\\\u0002\u0013(1pU";
      f[82] = "k\u0011c\u001d\u0012RoZkL(\u0007\u007fI`\u0000Sj5X}\u0013G\f1\u0013y\u0016(";
      f[83] = "xs5\r\u0000\u000f?bpn՝a~gpV\u0000\f#gf\u001e";
      f[84] = "\u0018y\u000bR\u000b&\t<J\u0011gs\u0002/\u0010\u00030$\\|Eo\u0019%\u00043D\u001d\u001dg\u001d-";
      f[85] = ":+\u0004[=\u001e,%U\bZԳ\\*[\t6M:x\u0003\rj|";
      f[86] = "Vp;Ue M5.L\u0000ȅ0d%C=bRu<Mi[";
      f[87] = "|\u0004_77b!\u001d\u0001(Ia{/E# l\u001c\u0001R`-q`VV%7\u001de\u001dV9v\"d\r\u0003:I";
      f[88] = "v@\u0013*sJ>\t\u0006u\u0017є\u0006\u0000\u001e3m]8O\u001e3w1l\u0016E!|S;\u0019\u0005/\u0017";
      f[89] = "U%h\u0012Jo\u0016pnA'aN%>KJ\u001dC,k@L\u007f\u0014#+N'";
      f[90] = ".%\f\\:]mp\n\u000fWN)\u0016R\u000e8K?&5['I=%S_lM8J";
      f[91] = "eJ\u0013D{*q\u001c\u0003N\u0000l`\t\u0007\u001ce\u0017e\b\u0003\u0015?(d\u0018V\u0016\u0000w~\u0013\u0004\u000b\u007f*gM\u001bu";
      f[92] = "M1Gw\u0015\u0017\u0005xR(q\u0011=~Ir\u0017\bYbM-\u001fl";
      f[93] = "B\u001d/x?FBS!)[϶s\u0013q!cZ\u000b\u0013?/2";
      f[94] = "L@[k/QH\u001eFw\u0015\u000bZ/E.jS]\u0014Tk+\u0010";
      f[95] = "\u000fHD&\u0007C\u001e\r\u0005ek\u0016\u0015\u001e_w<AKH\u0003\u001bQ\b\u0012\u001cT}UC\u0016\u0019";
      f[96] = "^ -\u0013b%Zc:^\u0000q$!h\u0000llBs0\u00040]\u001b!9\u00021;Iy=^\u0000";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4]);
            f[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field o(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field p(Class var0, String var1, Class var2) {
      Field var3 = o(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = p(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field E(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     f[var4] = var13;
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
               var12 = D(246981515276858L, 0L);
            }
         }
      }
   }

   private static Method o(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method p(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = o(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = p(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method F(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = D(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = o(var23, var10, var15, var13, var14);
            if (var26 != null) {
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(246981515276858L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = p(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     f[var4] = var19;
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
               var23 = D(246981515276858L, 0L);
            }
         }
      }
   }

   private static MethodHandle h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 193 && var8 != 'y' && var8 != 'o' && var8 != 'D') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 205) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 255) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 193) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'y') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'o') {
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

   private static Object h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = h(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_A93C6F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
