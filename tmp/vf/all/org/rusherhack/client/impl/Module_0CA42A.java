package org.rusherhack.client.impl;

import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_2248;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BlockListSetting;
import org.rusherhack.client.impl.events.game.C_2A19AA;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_0CA42A extends ToggleableModule {
   private final BooleanSetting ɢ;
   private final BlockListSetting ɕ;
   private final BooleanSetting Ц;
   private final BooleanSetting ω;
   private final BooleanSetting Ӌ;
   private final BooleanSetting Ø;
   private final BooleanSetting ʄ;
   private final BooleanSetting ж;
   private final BooleanSetting ѵ;
   private final BooleanSetting Τ;
   public static Module_0CA42A Þ;
   private final BooleanSetting ʣ;
   private static final long a = C_D10D50.a(-8567482481749828748L, -2833714536562807385L, MethodHandles.lookup().lookupClass()).a(100038969835739L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long f;
   private static final Object[] g = new Object[116];
   private static final String[] i = new String[116];

   private boolean ɻ(class_1297 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_0CA42A.a J
      // 003: ldc2_w 100536912495248
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 7794489684864279891
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: instanceof net/minecraft/class_1657
      // 01b: iload 4
      // 01d: ifne 123
      // 020: ifeq 11f
      // 023: goto 033
      // 026: ldc2_w 7795227422640710071
      // 029: lload 2
      // 02a: pop2
      // 02b: pop2
      // 02c: checkcast net/minecraft/class_151
      // 02f: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 032: athrow
      // 033: aload 1
      // 034: ldc2_w 7793486877816720925
      // 037: lload 2
      // 038: pop2
      // 039: pop2
      // 03a: getfield org/rusherhack/client/impl/Module_0CA42A.ʄ Lorg/rusherhack/core/setting/BooleanSetting;
      // 03d: ldc2_w 7796010848678156763
      // 040: lload 2
      // 041: pop2
      // 042: pop2
      // 043: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 046: checkcast java/lang/Boolean
      // 049: ldc2_w 7796383043062932116
      // 04c: lload 2
      // 04d: pop2
      // 04e: pop2
      // 04f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 052: iload 4
      // 054: ifne 123
      // 057: goto 067
      // 05a: ldc2_w 7795227422640710071
      // 05d: lload 2
      // 05e: pop2
      // 05f: pop2
      // 060: checkcast net/minecraft/class_151
      // 063: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 066: athrow
      // 067: ifeq 11f
      // 06a: goto 07a
      // 06d: ldc2_w 7795227422640710071
      // 070: lload 2
      // 071: pop2
      // 072: pop2
      // 073: checkcast net/minecraft/class_151
      // 076: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 079: athrow
      // 07a: aload 1
      // 07b: ldc2_w 7793227189093746093
      // 07e: lload 2
      // 07f: pop2
      // 080: pop2
      // 081: getfield org/rusherhack/client/impl/Module_0CA42A.ʣ Lorg/rusherhack/core/setting/BooleanSetting;
      // 084: ldc2_w 7796010848678156763
      // 087: lload 2
      // 088: pop2
      // 089: pop2
      // 08a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 08d: checkcast java/lang/Boolean
      // 090: ldc2_w 7796383043062932116
      // 093: lload 2
      // 094: pop2
      // 095: pop2
      // 096: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 099: iload 4
      // 09b: ifne 119
      // 09e: goto 0ae
      // 0a1: ldc2_w 7795227422640710071
      // 0a4: lload 2
      // 0a5: pop2
      // 0a6: pop2
      // 0a7: checkcast net/minecraft/class_151
      // 0aa: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ad: athrow
      // 0ae: ifeq 105
      // 0b1: goto 0c1
      // 0b4: ldc2_w 7795227422640710071
      // 0b7: lload 2
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: checkcast net/minecraft/class_151
      // 0bd: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c0: athrow
      // 0c1: ldc2_w 7793829202122700635
      // 0c4: lload 2
      // 0c5: pop2
      // 0c6: pop2
      // 0c7: getstatic org/rusherhack/client/џ.π Lorg/rusherhack/client/џ;
      // 0ca: ldc2_w 7791773528905893600
      // 0cd: lload 2
      // 0ce: invokedynamic Æ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_188B1C; bsm=org/rusherhack/client/impl/Module_0CA42A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: aload 0
      // 0d4: ldc2_w 7793178356336944946
      // 0d7: lload 2
      // 0d8: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_0CA42A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: iload 4
      // 0df: ifne 11e
      // 0e2: goto 0f2
      // 0e5: ldc2_w 7795227422640710071
      // 0e8: lload 2
      // 0e9: pop2
      // 0ea: pop2
      // 0eb: checkcast net/minecraft/class_151
      // 0ee: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f1: athrow
      // 0f2: ifeq 11a
      // 0f5: goto 105
      // 0f8: ldc2_w 7795227422640710071
      // 0fb: lload 2
      // 0fc: pop2
      // 0fd: pop2
      // 0fe: checkcast net/minecraft/class_151
      // 101: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 104: athrow
      // 105: bipush 1
      // 106: dup
      // 107: dup
      // 108: pop2
      // 109: goto 119
      // 10c: ldc2_w 7795227422640710071
      // 10f: lload 2
      // 110: pop2
      // 111: pop2
      // 112: checkcast net/minecraft/class_151
      // 115: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 118: athrow
      // 119: ireturn
      // 11a: bipush 0
      // 11b: bipush 1
      // 11c: dup
      // 11d: pop2
      // 11e: ireturn
      // 11f: aload 0
      // 120: instanceof net/minecraft/class_1511
      // 123: iload 4
      // 125: ifne 17b
      // 128: ifeq 168
      // 12b: goto 13b
      // 12e: ldc2_w 7795227422640710071
      // 131: lload 2
      // 132: pop2
      // 133: pop2
      // 134: checkcast net/minecraft/class_151
      // 137: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13a: athrow
      // 13b: aload 1
      // 13c: ldc2_w 7792768174385041528
      // 13f: lload 2
      // 140: pop2
      // 141: pop2
      // 142: getfield org/rusherhack/client/impl/Module_0CA42A.ω Lorg/rusherhack/core/setting/BooleanSetting;
      // 145: ldc2_w 7796010848678156763
      // 148: lload 2
      // 149: pop2
      // 14a: pop2
      // 14b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 14e: checkcast java/lang/Boolean
      // 151: ldc2_w 7796383043062932116
      // 154: lload 2
      // 155: pop2
      // 156: pop2
      // 157: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 15a: ireturn
      // 15b: ldc2_w 7795227422640710071
      // 15e: lload 2
      // 15f: pop2
      // 160: pop2
      // 161: checkcast net/minecraft/class_151
      // 164: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 167: athrow
      // 168: ldc2_w 7793600820472371249
      // 16b: lload 2
      // 16c: pop2
      // 16d: pop2
      // 16e: getstatic org/rusherhack/client/impl/Module_78B2C1.ҹ Lorg/rusherhack/client/impl/Module_78B2C1;
      // 171: aload 0
      // 172: ldc2_w 7794830977877070131
      // 175: lload 2
      // 176: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_0CA42A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: iload 4
      // 17d: ifne 1d3
      // 180: ifeq 1c0
      // 183: goto 193
      // 186: ldc2_w 7795227422640710071
      // 189: lload 2
      // 18a: pop2
      // 18b: pop2
      // 18c: checkcast net/minecraft/class_151
      // 18f: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 192: athrow
      // 193: aload 1
      // 194: ldc2_w 7794396663577010467
      // 197: lload 2
      // 198: pop2
      // 199: pop2
      // 19a: getfield org/rusherhack/client/impl/Module_0CA42A.Ø Lorg/rusherhack/core/setting/BooleanSetting;
      // 19d: ldc2_w 7796010848678156763
      // 1a0: lload 2
      // 1a1: pop2
      // 1a2: pop2
      // 1a3: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1a6: checkcast java/lang/Boolean
      // 1a9: ldc2_w 7796383043062932116
      // 1ac: lload 2
      // 1ad: pop2
      // 1ae: pop2
      // 1af: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1b2: ireturn
      // 1b3: ldc2_w 7795227422640710071
      // 1b6: lload 2
      // 1b7: pop2
      // 1b8: pop2
      // 1b9: checkcast net/minecraft/class_151
      // 1bc: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1bf: athrow
      // 1c0: ldc2_w 7793600820472371249
      // 1c3: lload 2
      // 1c4: pop2
      // 1c5: pop2
      // 1c6: getstatic org/rusherhack/client/impl/Module_78B2C1.ҹ Lorg/rusherhack/client/impl/Module_78B2C1;
      // 1c9: aload 0
      // 1ca: ldc2_w 7793992879032010286
      // 1cd: lload 2
      // 1ce: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_0CA42A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d3: iload 4
      // 1d5: ifne 22b
      // 1d8: ifeq 218
      // 1db: goto 1eb
      // 1de: ldc2_w 7795227422640710071
      // 1e1: lload 2
      // 1e2: pop2
      // 1e3: pop2
      // 1e4: checkcast net/minecraft/class_151
      // 1e7: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ea: athrow
      // 1eb: aload 1
      // 1ec: ldc2_w 7793919748808072428
      // 1ef: lload 2
      // 1f0: pop2
      // 1f1: pop2
      // 1f2: getfield org/rusherhack/client/impl/Module_0CA42A.ж Lorg/rusherhack/core/setting/BooleanSetting;
      // 1f5: ldc2_w 7796010848678156763
      // 1f8: lload 2
      // 1f9: pop2
      // 1fa: pop2
      // 1fb: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1fe: checkcast java/lang/Boolean
      // 201: ldc2_w 7796383043062932116
      // 204: lload 2
      // 205: pop2
      // 206: pop2
      // 207: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 20a: ireturn
      // 20b: ldc2_w 7795227422640710071
      // 20e: lload 2
      // 20f: pop2
      // 210: pop2
      // 211: checkcast net/minecraft/class_151
      // 214: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 217: athrow
      // 218: ldc2_w 7793600820472371249
      // 21b: lload 2
      // 21c: pop2
      // 21d: pop2
      // 21e: getstatic org/rusherhack/client/impl/Module_78B2C1.ҹ Lorg/rusherhack/client/impl/Module_78B2C1;
      // 221: aload 0
      // 222: ldc2_w 7791677934749798796
      // 225: lload 2
      // 226: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_0CA42A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22b: iload 4
      // 22d: ifne 28f
      // 230: ifeq 270
      // 233: goto 243
      // 236: ldc2_w 7795227422640710071
      // 239: lload 2
      // 23a: pop2
      // 23b: pop2
      // 23c: checkcast net/minecraft/class_151
      // 23f: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 242: athrow
      // 243: aload 1
      // 244: ldc2_w 7794989392407334030
      // 247: lload 2
      // 248: pop2
      // 249: pop2
      // 24a: getfield org/rusherhack/client/impl/Module_0CA42A.Ӌ Lorg/rusherhack/core/setting/BooleanSetting;
      // 24d: ldc2_w 7796010848678156763
      // 250: lload 2
      // 251: pop2
      // 252: pop2
      // 253: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 256: checkcast java/lang/Boolean
      // 259: ldc2_w 7796383043062932116
      // 25c: lload 2
      // 25d: pop2
      // 25e: pop2
      // 25f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 262: ireturn
      // 263: ldc2_w 7795227422640710071
      // 266: lload 2
      // 267: pop2
      // 268: pop2
      // 269: checkcast net/minecraft/class_151
      // 26c: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 26f: athrow
      // 270: aload 1
      // 271: ldc2_w 7794731999894855494
      // 274: lload 2
      // 275: pop2
      // 276: pop2
      // 277: getfield org/rusherhack/client/impl/Module_0CA42A.Ц Lorg/rusherhack/core/setting/BooleanSetting;
      // 27a: ldc2_w 7796010848678156763
      // 27d: lload 2
      // 27e: pop2
      // 27f: pop2
      // 280: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 283: checkcast java/lang/Boolean
      // 286: ldc2_w 7796383043062932116
      // 289: lload 2
      // 28a: pop2
      // 28b: pop2
      // 28c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 28f: iload 4
      // 291: ifne 2fa
      // 294: ifeq 2f6
      // 297: goto 2a7
      // 29a: ldc2_w 7795227422640710071
      // 29d: lload 2
      // 29e: pop2
      // 29f: pop2
      // 2a0: checkcast net/minecraft/class_151
      // 2a3: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2a6: athrow
      // 2a7: ldc2_w 7793600820472371249
      // 2aa: lload 2
      // 2ab: pop2
      // 2ac: pop2
      // 2ad: getstatic org/rusherhack/client/impl/Module_78B2C1.ҹ Lorg/rusherhack/client/impl/Module_78B2C1;
      // 2b0: aload 0
      // 2b1: ldc2_w 7793901325710971785
      // 2b4: lload 2
      // 2b5: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_0CA42A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ba: iload 4
      // 2bc: ifne 2fa
      // 2bf: goto 2cf
      // 2c2: ldc2_w 7795227422640710071
      // 2c5: lload 2
      // 2c6: pop2
      // 2c7: pop2
      // 2c8: checkcast net/minecraft/class_151
      // 2cb: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2ce: athrow
      // 2cf: ifeq 2f6
      // 2d2: goto 2e2
      // 2d5: ldc2_w 7795227422640710071
      // 2d8: lload 2
      // 2d9: pop2
      // 2da: pop2
      // 2db: checkcast net/minecraft/class_151
      // 2de: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2e1: athrow
      // 2e2: bipush 2
      // 2e3: bipush 3
      // 2e4: ixor
      // 2e5: dup
      // 2e6: dup
      // 2e7: pop2
      // 2e8: ireturn
      // 2e9: ldc2_w 7795227422640710071
      // 2ec: lload 2
      // 2ed: pop2
      // 2ee: pop2
      // 2ef: checkcast net/minecraft/class_151
      // 2f2: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2f5: athrow
      // 2f6: bipush 0
      // 2f7: bipush 1
      // 2f8: dup
      // 2f9: pop2
      // 2fa: ireturn
   }

   @Subscribe
   private void X(C_2A19AA param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_0CA42A.a J
      // 003: ldc2_w 15485157040980
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w 5615921077758985367
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 014: aload 1
      // 015: ldc2_w 5614368262967618287
      // 018: lload 2
      // 019: pop2
      // 01a: pop2
      // 01b: invokevirtual org/rusherhack/client/impl/events/game/C_2A19AA.Ш ()F
      // 01e: fstore 1
      // 01f: istore 4
      // 021: ldc2_w 5612899359573596788
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 02a: ldc2_w 5614286122439630850
      // 02d: lload 2
      // 02e: pop2
      // 02f: pop2
      // 030: getfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 033: dup
      // 034: astore 0
      // 035: ifnull 072
      // 038: ldc2_w 5612899359573596788
      // 03b: lload 2
      // 03c: pop2
      // 03d: pop2
      // 03e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 041: ldc2_w 5615101752782227247
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 04a: iload 4
      // 04c: ifne 087
      // 04f: goto 05f
      // 052: ldc2_w 5614409215010275443
      // 055: lload 2
      // 056: pop2
      // 057: pop2
      // 058: checkcast net/minecraft/class_151
      // 05b: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05e: athrow
      // 05f: ifnonnull 073
      // 062: goto 072
      // 065: ldc2_w 5614409215010275443
      // 068: lload 2
      // 069: pop2
      // 06a: pop2
      // 06b: checkcast net/minecraft/class_151
      // 06e: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 071: athrow
      // 072: return
      // 073: aload 5
      // 075: ldc2_w 5612314572665508210
      // 078: lload 2
      // 079: pop2
      // 07a: pop2
      // 07b: getfield org/rusherhack/client/impl/Module_0CA42A.ɢ Lorg/rusherhack/core/setting/BooleanSetting;
      // 07e: ldc2_w 5617303659654264863
      // 081: lload 2
      // 082: pop2
      // 083: pop2
      // 084: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 087: checkcast java/lang/Boolean
      // 08a: ldc2_w 5617682496202802000
      // 08d: lload 2
      // 08e: pop2
      // 08f: pop2
      // 090: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 093: iload 4
      // 095: ifne 11b
      // 098: ifeq 0fb
      // 09b: goto 0ab
      // 09e: ldc2_w 5614409215010275443
      // 0a1: lload 2
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: checkcast net/minecraft/class_151
      // 0a7: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0aa: athrow
      // 0ab: ldc2_w 5612899359573596788
      // 0ae: lload 2
      // 0af: pop2
      // 0b0: pop2
      // 0b1: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0b4: ldc2_w 5615101752782227247
      // 0b7: lload 2
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0bd: ldc2_w 5612563064084080147
      // 0c0: lload 2
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: invokevirtual net/minecraft/class_1309.method_6047 ()Lnet/minecraft/class_1799;
      // 0c6: ldc2_w 5617381499605437706
      // 0c9: lload 2
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: checkcast net/minecraft/class_1799
      // 0cf: invokestatic org/rusherhack/client/api/utils/ItemUtils.isPickaxe (Lnet/minecraft/class_1799;)Z
      // 0d2: iload 4
      // 0d4: ifne 11b
      // 0d7: goto 0e7
      // 0da: ldc2_w 5614409215010275443
      // 0dd: lload 2
      // 0de: pop2
      // 0df: pop2
      // 0e0: checkcast net/minecraft/class_151
      // 0e3: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e6: athrow
      // 0e7: ifne 0fb
      // 0ea: goto 0fa
      // 0ed: ldc2_w 5614409215010275443
      // 0f0: lload 2
      // 0f1: pop2
      // 0f2: pop2
      // 0f3: checkcast net/minecraft/class_151
      // 0f6: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f9: athrow
      // 0fa: return
      // 0fb: aload 5
      // 0fd: ldc2_w 5615687070648069454
      // 100: lload 2
      // 101: pop2
      // 102: pop2
      // 103: getfield org/rusherhack/client/impl/Module_0CA42A.Τ Lorg/rusherhack/core/setting/BooleanSetting;
      // 106: ldc2_w 5617303659654264863
      // 109: lload 2
      // 10a: pop2
      // 10b: pop2
      // 10c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 10f: checkcast java/lang/Boolean
      // 112: ldc2_w 5617682496202802000
      // 115: lload 2
      // 116: pop2
      // 117: pop2
      // 118: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 11b: iload 4
      // 11d: ifne 167
      // 120: ifeq 16b
      // 123: goto 133
      // 126: ldc2_w 5614409215010275443
      // 129: lload 2
      // 12a: pop2
      // 12b: pop2
      // 12c: checkcast net/minecraft/class_151
      // 12f: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 132: athrow
      // 133: ldc2_w 5612899359573596788
      // 136: lload 2
      // 137: pop2
      // 138: pop2
      // 139: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 13c: ldc2_w 5612480287206487227
      // 13f: lload 2
      // 140: pop2
      // 141: pop2
      // 142: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 145: ldc2_w 5612056284045619628
      // 148: lload 2
      // 149: pop2
      // 14a: pop2
      // 14b: getfield net/minecraft/class_315.field_1904 Lnet/minecraft/class_304;
      // 14e: ldc2_w 5613957297878095347
      // 151: lload 2
      // 152: pop2
      // 153: pop2
      // 154: invokevirtual net/minecraft/class_304.method_1434 ()Z
      // 157: goto 167
      // 15a: ldc2_w 5614409215010275443
      // 15d: lload 2
      // 15e: pop2
      // 15f: pop2
      // 160: checkcast net/minecraft/class_151
      // 163: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 166: athrow
      // 167: ifeq 16b
      // 16a: return
      // 16b: aload 0
      // 16c: ldc2_w 5611733995571220324
      // 16f: lload 2
      // 170: pop2
      // 171: pop2
      // 172: invokevirtual net/minecraft/class_239.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 175: ldc2_w 5611497968579332814
      // 178: lload 2
      // 179: pop2
      // 17a: pop2
      // 17b: getstatic net/minecraft/class_239$class_240.field_1331 Lnet/minecraft/class_239$class_240;
      // 17e: iload 4
      // 180: ifne 291
      // 183: if_acmpne 269
      // 186: goto 196
      // 189: ldc2_w 5614409215010275443
      // 18c: lload 2
      // 18d: pop2
      // 18e: pop2
      // 18f: checkcast net/minecraft/class_151
      // 192: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 195: athrow
      // 196: aload 0
      // 197: iload 4
      // 199: ifne 26a
      // 19c: goto 1ac
      // 19f: ldc2_w 5614409215010275443
      // 1a2: lload 2
      // 1a3: pop2
      // 1a4: pop2
      // 1a5: checkcast net/minecraft/class_151
      // 1a8: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ab: athrow
      // 1ac: instanceof net/minecraft/class_3966
      // 1af: ifeq 269
      // 1b2: goto 1c2
      // 1b5: ldc2_w 5614409215010275443
      // 1b8: lload 2
      // 1b9: pop2
      // 1ba: pop2
      // 1bb: checkcast net/minecraft/class_151
      // 1be: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c1: athrow
      // 1c2: aload 0
      // 1c3: checkcast net/minecraft/class_3966
      // 1c6: astore 7
      // 1c8: aload 5
      // 1ca: ldc2_w 5617857300276450379
      // 1cd: lload 2
      // 1ce: pop2
      // 1cf: pop2
      // 1d0: getfield org/rusherhack/client/impl/Module_0CA42A.ѵ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1d3: ldc2_w 5617303659654264863
      // 1d6: lload 2
      // 1d7: pop2
      // 1d8: pop2
      // 1d9: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1dc: checkcast java/lang/Boolean
      // 1df: ldc2_w 5617682496202802000
      // 1e2: lload 2
      // 1e3: pop2
      // 1e4: pop2
      // 1e5: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1e8: ifne 1f9
      // 1eb: return
      // 1ec: ldc2_w 5614409215010275443
      // 1ef: lload 2
      // 1f0: pop2
      // 1f1: pop2
      // 1f2: checkcast net/minecraft/class_151
      // 1f5: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1f8: athrow
      // 1f9: aload 7
      // 1fb: ldc2_w 5617235833170975757
      // 1fe: lload 2
      // 1ff: pop2
      // 200: pop2
      // 201: invokevirtual net/minecraft/class_3966.method_17782 ()Lnet/minecraft/class_1297;
      // 204: astore 6
      // 206: aload 5
      // 208: aload 6
      // 20a: ldc2_w 5613853623562879697
      // 20d: lload 2
      // 20e: pop2
      // 20f: pop2
      // 210: checkcast net/minecraft/class_1297
      // 213: invokevirtual org/rusherhack/client/impl/Module_0CA42A.ɻ (Lnet/minecraft/class_1297;)Z
      // 216: ifne 227
      // 219: return
      // 21a: ldc2_w 5614409215010275443
      // 21d: lload 2
      // 21e: pop2
      // 21f: pop2
      // 220: checkcast net/minecraft/class_151
      // 223: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 226: athrow
      // 227: ldc2_w 5614468815229538024
      // 22a: lload 2
      // 22b: pop2
      // 22c: pop2
      // 22d: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getBlockReach ()D
      // 230: dstore 8
      // 232: ldc2_w 5612899359573596788
      // 235: lload 2
      // 236: pop2
      // 237: pop2
      // 238: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 23b: ldc2_w 5612899359573596788
      // 23e: lload 2
      // 23f: pop2
      // 240: pop2
      // 241: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 244: ldc2_w 5611847342918985896
      // 247: lload 2
      // 248: pop2
      // 249: pop2
      // 24a: invokevirtual net/minecraft/class_310.method_1560 ()Lnet/minecraft/class_1297;
      // 24d: dload 8
      // 24f: fload 1
      // 250: bipush 2
      // 251: bipush 5
      // 252: iand
      // 253: bipush 1
      // 254: dup
      // 255: pop2
      // 256: ldc2_w 5615828904174462074
      // 259: lload 2
      // 25a: pop2
      // 25b: pop2
      // 25c: invokevirtual net/minecraft/class_1297.method_5745 (DFZ)Lnet/minecraft/class_239;
      // 25f: ldc2_w 5614286122439630850
      // 262: lload 2
      // 263: pop2
      // 264: pop2
      // 265: putfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 268: return
      // 269: aload 0
      // 26a: iload 4
      // 26c: ifne 295
      // 26f: ldc2_w 5611733995571220324
      // 272: lload 2
      // 273: pop2
      // 274: pop2
      // 275: invokevirtual net/minecraft/class_239.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 278: ldc2_w 5614638527139917584
      // 27b: lload 2
      // 27c: pop2
      // 27d: pop2
      // 27e: getstatic net/minecraft/class_239$class_240.field_1332 Lnet/minecraft/class_239$class_240;
      // 281: goto 291
      // 284: ldc2_w 5614409215010275443
      // 287: lload 2
      // 288: pop2
      // 289: pop2
      // 28a: checkcast net/minecraft/class_151
      // 28d: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 290: athrow
      // 291: if_acmpne 35d
      // 294: aload 0
      // 295: iload 4
      // 297: ifne 2c1
      // 29a: instanceof net/minecraft/class_3965
      // 29d: ifeq 35d
      // 2a0: goto 2b0
      // 2a3: ldc2_w 5614409215010275443
      // 2a6: lload 2
      // 2a7: pop2
      // 2a8: pop2
      // 2a9: checkcast net/minecraft/class_151
      // 2ac: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2af: athrow
      // 2b0: aload 0
      // 2b1: goto 2c1
      // 2b4: ldc2_w 5614409215010275443
      // 2b7: lload 2
      // 2b8: pop2
      // 2b9: pop2
      // 2ba: checkcast net/minecraft/class_151
      // 2bd: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2c0: athrow
      // 2c1: checkcast net/minecraft/class_3965
      // 2c4: astore 1
      // 2c5: aload 5
      // 2c7: ldc2_w 5614709697319813687
      // 2ca: lload 2
      // 2cb: pop2
      // 2cc: pop2
      // 2cd: getfield org/rusherhack/client/impl/Module_0CA42A.ɕ Lorg/rusherhack/client/api/setting/BlockListSetting;
      // 2d0: ldc2_w 5614201715826026288
      // 2d3: lload 2
      // 2d4: pop2
      // 2d5: pop2
      // 2d6: invokevirtual org/rusherhack/core/setting/ListSetting.isToggled ()Z
      // 2d9: ifne 2ea
      // 2dc: return
      // 2dd: ldc2_w 5614409215010275443
      // 2e0: lload 2
      // 2e1: pop2
      // 2e2: pop2
      // 2e3: checkcast net/minecraft/class_151
      // 2e6: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2e9: athrow
      // 2ea: aload 1
      // 2eb: ldc2_w 5612984848675629609
      // 2ee: lload 2
      // 2ef: pop2
      // 2f0: pop2
      // 2f1: invokevirtual net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 2f4: astore 6
      // 2f6: ldc2_w 5612899359573596788
      // 2f9: lload 2
      // 2fa: pop2
      // 2fb: pop2
      // 2fc: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2ff: ldc2_w 5618214983008135511
      // 302: lload 2
      // 303: pop2
      // 304: pop2
      // 305: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 308: aload 6
      // 30a: ldc2_w 5611969727513896972
      // 30d: lload 2
      // 30e: pop2
      // 30f: pop2
      // 310: checkcast net/minecraft/class_2338
      // 313: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 316: astore 8
      // 318: aload 5
      // 31a: ldc2_w 5614709697319813687
      // 31d: lload 2
      // 31e: pop2
      // 31f: pop2
      // 320: getfield org/rusherhack/client/impl/Module_0CA42A.ɕ Lorg/rusherhack/client/api/setting/BlockListSetting;
      // 323: aload 8
      // 325: ldc2_w 5615023686489944894
      // 328: lload 2
      // 329: pop2
      // 32a: pop2
      // 32b: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 32e: ldc2_w 5614135992053668342
      // 331: lload 2
      // 332: pop2
      // 333: pop2
      // 334: invokevirtual org/rusherhack/core/setting/ListSetting.contains (Ljava/lang/Object;)Z
      // 337: ifeq 35d
      // 33a: ldc2_w 5612899359573596788
      // 33d: lload 2
      // 33e: pop2
      // 33f: pop2
      // 340: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 343: aconst_null
      // 344: ldc2_w 5614286122439630850
      // 347: lload 2
      // 348: pop2
      // 349: pop2
      // 34a: putfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 34d: goto 35d
      // 350: ldc2_w 5614409215010275443
      // 353: lload 2
      // 354: pop2
      // 355: pop2
      // 356: checkcast net/minecraft/class_151
      // 359: invokestatic org/rusherhack/client/impl/Module_0CA42A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 35c: athrow
      // 35d: return
   }

   public Module_0CA42A() {
      long var1 = a ^ 126589070937156L;
      Module_0CA42A var4 = this;
      int var10011 = 331;
      long var10012 = 6506301319624402978L ^ var1;
      short var129 = 11389;
      long var10013 = 2763353594615137564L ^ var1;
      var10013 = -6708308937569264909L;
      super("HitboxIgnore", "Ignore entity hitboxes when mining", ModuleCategory.MISC);
      short var137 = 16806;
      long var10014 = 7979096038885157058L ^ var1;
      var10014 = -6708389445008036156L;
      int var144 = 5 >> 2;
      int var10016 = 5 >> 2;
      long var10015 = -6702598650730243267L;
      this.ɢ = new BooleanSetting("PickaxeOnly", Boolean.valueOf((boolean)var144));
      short var130 = 7071;
      var10013 = 1334742220206060284L ^ var1;
      var10013 = -6701881185835827850L;
      int var140 = 4 ^ 5;
      int var147 = 4 ^ 5;
      var10014 = -6702598650730243267L;
      this.Τ = new BooleanSetting("RightClickCompatibility", Boolean.valueOf((boolean)var140));
      var10011 = (short)6788;
      var10012 = 1471884811601785832L ^ var1;
      var10012 = -6708389445008036156L;
      int var133 = 4 ^ 5;
      int var146 = 4 ^ 5;
      var10013 = -6702598650730243267L;
      this.ѵ = new BooleanSetting("Entities", Boolean.valueOf((boolean)var133));
      int var10010 = 26451;
      long var124 = 6458024678256365115L ^ var1;
      long var125 = -6701881185835827850L;
      var10011 = 5 >> 2;
      int var142 = 5 >> 2;
      var10012 = -6702598650730243267L;
      this.ʄ = new BooleanSetting("Players", Boolean.valueOf((boolean)var10011));
      int var10009 = 15552;
      long var118 = 2373554789274293664L ^ var1;
      long var119 = -6708389445008036156L;
      var10010 = 3 ^ 3;
      boolean var135 = true;
      long var127 = -6702598650730243267L;
      this.ʣ = new BooleanSetting("OnlyFriends", Boolean.valueOf((boolean)var10010));
      int var10008 = 20503;
      long var113 = 422811894365354362L ^ var1;
      long var114 = -6701881185835827850L;
      var10009 = 3 >> 1;
      var10011 = 3 >> 1;
      long var121 = -6702598650730243267L;
      this.ω = new BooleanSetting("Crystals", Boolean.valueOf((boolean)var10009));
      int var10007 = 14510;
      long var107 = 4661189489314468296L ^ var1;
      long var108 = -6708389445008036156L;
      var10008 = 2 & 5;
      boolean var122 = true;
      long var116 = -6702598650730243267L;
      this.Ø = new BooleanSetting("Hostiles", Boolean.valueOf((boolean)var10008));
      int var10006 = 24894;
      long var101 = 8317453388215306332L ^ var1;
      long var102 = -6701881185835827850L;
      var10007 = 2 & 5;
      boolean var117 = true;
      long var110 = -6702598650730243267L;
      this.Ӌ = new BooleanSetting("Passives", Boolean.valueOf((boolean)var10007));
      int var10005 = 26261;
      long var92 = 7571166902430060517L ^ var1;
      long var93 = -6708389445008036156L;
      var10006 = 3 >> 2;
      boolean var111 = true;
      long var104 = -6702598650730243267L;
      this.ж = new BooleanSetting("Neutrals", Boolean.valueOf((boolean)var10006));
      short var10004 = 3705;
      long var63 = 3671901500300928798L ^ var1;
      long var64 = -6701881185835827850L;
      var10005 = 3 ^ 3;
      int var105 = 1;
      long var95 = -6702598650730243267L;
      this.Ц = new BooleanSetting("Vehicles", Boolean.valueOf((boolean)var10005));
      int var10003 = 11181;
      long var53 = 85005081531744962L ^ var1;
      long var54 = -6708389445008036156L;
      var10004 = 3206;
      long var66 = 2469683083847706093L ^ var1;
      long var67 = -6701881185835827850L;
      boolean var96 = true;
      var10005 = 3 >> 2;
      var105 = 3 >> 1;
      class_2248[] var97 = new class_2248[var10005];
      var111 = true;
      this.ɕ = new BlockListSetting("Blocks", "Configure the blocks for HitboxIgnore", (boolean)var105, var97);
      long var10000 = -6701427423777920121L;
      int var9 = C_95FCAA.ǘ();
      int var10002 = 3 & 5;
      long var56 = -6705260050569725138L;
      Þ = this;
      int var57 = 1;
      String[] var29 = new String[var10002];
      var57 = (boolean)1;
      var57 = 3 >> 2;
      var96 = true;
      short var69 = 4861;
      long var99 = 8856121364217772947L ^ var1;
      long var100 = -6708389445008036156L;
      var29[var57] = "NoEntityMine";
      d<"Æ">(this, var29, -6705630406531266453L, var1);
      long var30 = -6702753121457427161L;
      var10002 = 3 >> 2;
      boolean var60 = true;
      long var35 = -6702894170616902988L;
      this.ɕ.setToggled((boolean)var10002);
      int var3 = var9;
      if (var3 == 0) {
         short var32 = 12359;
         long var36 = 6572707596326574381L ^ var1;
         long var37 = -6701881185835827850L;
         var10003 = (short)8966;
         long var61 = 1162789663880972899L ^ var1;
         long var62 = -6708389445008036156L;
         C_063B22 var7;
         C_063B22 var10 = var7 = new C_063B22("hitboxignore", "blocks");
         long var10001 = -6705846702260179647L;
         File var11 = var10.getFile();
         var10001 = -6702487231602098781L;
         if (var11.exists()) {
            long var39 = -6708118848174817704L;
            var7.read(var7);
            var10001 = -6704912652077986333L;
            List var12 = var7.ɖ();
            var10001 = -6708494048295202384L;
            Iterator var8;
            Iterator var13 = var8 = var12.iterator();

            while (true) {
               var10001 = -6701697494475841682L;
               if (!var13.hasNext()) {
                  break;
               }

               var10001 = -6701412529062373902L;
               C_BA9177 var5 = (C_BA9177)var8.next();

               try {
                  if (var3 != 0) {
                     return;
                  }

                  var13 = var8;
                  long var33 = -6702753121457427161L;
                  BlockListSetting var22 = var4.ɕ;
                  long var40 = -6708667553737190425L;
                  class_2248 var34 = var5.Ҟ();
                  long var41 = -6705394766806801057L;
                  var22.add(var34);
               } catch (class_151 var6) {
                  var10001 = -6703011714909212829L;
                  throw a(var6);
               }
            }
         }

         var10001 = -6702430091177049911L;
         BooleanSetting var14 = var4.ʄ;
         var10003 = 2 ^ 3;
         Setting[] var24 = new Setting[2 ^ 3];
         int var43 = 1;
         var43 = 5 >> 3;
         int var70 = 1;
         long var71 = -6704959863451645063L;
         var24[var43] = var4.ʣ;
         d<"Æ">(var14, var24, -6709109136695763779L, var1);
         var10001 = -6708430195880887461L;
         BooleanSetting var15 = var4.ѵ;
         int var26 = (int)f;
         int var45 = 1;
         Setting[] var27 = new Setting[var26];
         var45 = (boolean)1;
         var45 = 5 >> 3;
         var70 = (boolean)1;
         long var73 = -6702430091177049911L;
         var27[var45] = var4.ʄ;
         var45 = 2 ^ 3;
         var70 = 2 ^ 3;
         long var75 = -6705489257636602196L;
         var27[var45] = var4.ω;
         int var76 = 1;
         long var77 = -6701520992678662153L;
         var27[2] = var4.Ø;
         var76 = (boolean)1;
         long var79 = -6703196981536275878L;
         var27[3] = var4.Ӌ;
         var76 = (boolean)1;
         long var81 = -6701997370563587528L;
         var27[4] = var4.ж;
         var76 = (boolean)1;
         long var83 = -6703507829133307502L;
         var27[5] = var4.Ц;
         d<"Æ">(var15, var27, -6709109136695763779L, var1);
         int var49 = 1;
         Setting[] var28 = new Setting[4];
         var49 = (boolean)1;
         var49 = 5 >> 3;
         var76 = (boolean)1;
         long var85 = -6705139205801361822L;
         var28[var49] = var4.ɢ;
         var49 = 2 ^ 3;
         var76 = 2 ^ 3;
         long var87 = -6701760214910598562L;
         var28[var49] = var4.Τ;
         boolean var88 = true;
         long var89 = -6708430195880887461L;
         var28[2] = var4.ѵ;
         var88 = true;
         long var91 = -6702753121457427161L;
         var28[3] = var4.ɕ;
         d<"Æ">(var4, var28, -6701831690192583245L, var1);
      }
   }

   static {
      b();
      long var5 = a ^ 129402305438230L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[17];
      int var12 = 0;
      String var11 = "*ï\u0093óSj\u001aáÚÐ\u0097C\u001f\u000e\u001by\u0011[æh\u0082}ô2@t\u001afÑ\b\u0001§eZ>Æ{QÇ0z\u0018W\u009eV÷ÿk\u0012>\u0011É©6hä$ÌÞ¾§(«3yBÈÙô¢ª÷£uËh\u0084êþJ¶ÚæjKIâN\u0096\u0018_}\u009bX\u000f\u008b\u0089K\u00903Þ\u0085z)âè[$\u009b\u0010emïò(ã\u008a\u008at\u00027Çâ^3+i.\u0004ð\u0013X=Tè\u0082;5\u0002\u0097 ÷3Ù][±Z\u009a\u0011OPR4~ \u009e¼\u001a0h\u001a\u009fymÀÖ!³\u008eò\u0089\u001b\u009cù\u0006\u0012£\u000f\u0010\u008fCÅ\u001aw\u0005e\u009c\u0010\u009fOi\u008d*-\u0097&\u009b¸üc»Cë\u0012 Qÿ\u0085«s\u001b6öj0²\u0083\u001c(\u009aLÜÍÜôdp\u0097Úý\u0080üÁÍ\u009d`¸\u0018ÀLºÕ\u009c\u0088\u0016Ì#È\u0019Û\u001e@'vÕ½\u0010¼V\u009cð`\u0010¡ªG\u000b\u009d÷¢E4\u008bþ'ê\u008a8\u0096 u.½éT¹\u0084É+\u0093O\u0001\u001e+ü\u009e\u0017\u0087{s\u009b\u0004×p\u0096\u0006ý§W\u0019÷r\u0018o\u0016Æí\u008b6\u0094Ø8þÌÙ}R¿\u0001\u000e\u0001\u0097)\t\t¡/@\u001c\u009e½\u0088Å¦~\u0097Ûj\u0016\u000b¼½\n\u008bÃÖ}ÛTòÐ\u000b(¶¹#(\u0001±\u009aH«q©:~@Y\u001a¥}+ãaÖN\u0097èVÞ\u0006\u0000\u0095µ\t\u0017(Å\u0019\u0013)ö\u0018/?ùú×dr2\u0081q\u009co~å1g\u008b\u0085PsA\u001fYª Ä=î®O\u0083ô\tét·\u009a!\u0016þ\"©\u0015\nC\u009d\u000f¬ñWNö+\u0092\u0007\u000få\u0018°ü(\u0004a¿9UÏó\u0092C\u0000\u009b)ÓG{ª\u000eyil<";
      int var13 = "*ï\u0093óSj\u001aáÚÐ\u0097C\u001f\u000e\u001by\u0011[æh\u0082}ô2@t\u001afÑ\b\u0001§eZ>Æ{QÇ0z\u0018W\u009eV÷ÿk\u0012>\u0011É©6hä$ÌÞ¾§(«3yBÈÙô¢ª÷£uËh\u0084êþJ¶ÚæjKIâN\u0096\u0018_}\u009bX\u000f\u008b\u0089K\u00903Þ\u0085z)âè[$\u009b\u0010emïò(ã\u008a\u008at\u00027Çâ^3+i.\u0004ð\u0013X=Tè\u0082;5\u0002\u0097 ÷3Ù][±Z\u009a\u0011OPR4~ \u009e¼\u001a0h\u001a\u009fymÀÖ!³\u008eò\u0089\u001b\u009cù\u0006\u0012£\u000f\u0010\u008fCÅ\u001aw\u0005e\u009c\u0010\u009fOi\u008d*-\u0097&\u009b¸üc»Cë\u0012 Qÿ\u0085«s\u001b6öj0²\u0083\u001c(\u009aLÜÍÜôdp\u0097Úý\u0080üÁÍ\u009d`¸\u0018ÀLºÕ\u009c\u0088\u0016Ì#È\u0019Û\u001e@'vÕ½\u0010¼V\u009cð`\u0010¡ªG\u000b\u009d÷¢E4\u008bþ'ê\u008a8\u0096 u.½éT¹\u0084É+\u0093O\u0001\u001e+ü\u009e\u0017\u0087{s\u009b\u0004×p\u0096\u0006ý§W\u0019÷r\u0018o\u0016Æí\u008b6\u0094Ø8þÌÙ}R¿\u0001\u000e\u0001\u0097)\t\t¡/@\u001c\u009e½\u0088Å¦~\u0097Ûj\u0016\u000b¼½\n\u008bÃÖ}ÛTòÐ\u000b(¶¹#(\u0001±\u009aH«q©:~@Y\u001a¥}+ãaÖN\u0097èVÞ\u0006\u0000\u0095µ\t\u0017(Å\u0019\u0013)ö\u0018/?ùú×dr2\u0081q\u009co~å1g\u008b\u0085PsA\u001fYª Ä=î®O\u0083ô\tét·\u009a!\u0016þ\"©\u0015\nC\u009d\u000f¬ñWNö+\u0092\u0007\u000få\u0018°ü(\u0004a¿9UÏó\u0092C\u0000\u009b)ÓG{ª\u000eyil<"
         .length();
      char var10 = 24;
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var11.substring(++var17, var17 + var10);
         byte var10001 = -1;

         while (true) {
            byte[] var15 = var7.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = a(var15).intern();
            switch (var10001) {
               case 0:
                  var14[var12++] = var26;
                  if ((var17 += var10) >= var13) {
                     b = var14;
                     c = new String[17];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -3875069059482670781L;
                     byte[] var4 = var0.doFinal(
                        new byte[]{
                           (byte)((int)(var2 >>> 56)),
                           (byte)((int)(var2 >>> 48)),
                           (byte)((int)(var2 >>> 40)),
                           (byte)((int)(var2 >>> 32)),
                           (byte)((int)(var2 >>> 24)),
                           (byte)((int)(var2 >>> 16)),
                           (byte)((int)(var2 >>> 8)),
                           (byte)((int)var2)
                        }
                     );
                     long var30 = ((long)var4[0] & 255L) << 56
                        | ((long)var4[1] & 255L) << 48
                        | ((long)var4[2] & 255L) << 40
                        | ((long)var4[3] & 255L) << 32
                        | ((long)var4[4] & 255L) << 24
                        | ((long)var4[5] & 255L) << 16
                        | ((long)var4[6] & 255L) << 8
                        | (long)var4[7] & 255L;
                     var10001 = -1;
                     f = var30;
                     return;
                  }

                  var10 = var11.charAt(var17);
                  break;
               default:
                  var14[var12++] = var26;
                  if ((var17 += var10) < var13) {
                     var10 = var11.charAt(var17);
                     continue label37;
                  }

                  var11 = "å×~.\u0003\u0082:ñ%Yf\u009b|¼Å4 È·\u0085\u0004Ö¬z5{´×wÝbc=\u009e+Å\u0001×ñç\u009b\u0086ñ{;þ_Iå";
                  var13 = "å×~.\u0003\u0082:ñ%Yf\u009b|¼Å4 È·\u0085\u0004Ö¬z5{´×wÝbc=\u009e+Å\u0001×ñç\u009b\u0086ñ{;þ_Iå".length();
                  var10 = 16;
                  var17 = -1;
            }

            var18 = var11.substring(++var17, var17 + var10);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2953;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_0CA42A", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_0CA42A" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = g[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 54;
               case 1 -> 34;
               case 2 -> 36;
               case 3 -> 46;
               case 4 -> 6;
               case 5 -> 12;
               case 6 -> 8;
               case 7 -> 27;
               case 8 -> 0;
               case 9 -> 29;
               case 10 -> 45;
               case 11 -> 4;
               case 12 -> 25;
               case 13 -> 52;
               case 14 -> 43;
               case 15 -> 17;
               case 16 -> 55;
               case 17 -> 38;
               case 18 -> 41;
               case 19 -> 26;
               case 20 -> 3;
               case 21 -> 15;
               case 22 -> 44;
               case 23 -> 20;
               case 24 -> 1;
               case 25 -> 35;
               case 26 -> 31;
               case 27 -> 32;
               case 28 -> 58;
               case 29 -> 56;
               case 30 -> 14;
               case 31 -> 49;
               case 32 -> 60;
               case 33 -> 28;
               case 34 -> 42;
               case 35 -> 21;
               case 36 -> 63;
               case 37 -> 22;
               case 38 -> 40;
               case 39 -> 53;
               case 40 -> 50;
               case 41 -> 9;
               case 42 -> 18;
               case 43 -> 51;
               case 44 -> 57;
               case 45 -> 47;
               case 46 -> 37;
               case 47 -> 33;
               case 48 -> 24;
               case 49 -> 39;
               case 50 -> 19;
               case 51 -> 5;
               case 52 -> 2;
               case 53 -> 59;
               case 54 -> 61;
               case 55 -> 7;
               case 56 -> 62;
               case 57 -> 10;
               case 58 -> 11;
               case 59 -> 23;
               case 60 -> 16;
               case 61 -> 13;
               case 62 -> 48;
               default -> 30;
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

   private static void b() {
      g[0] = "\u0004Dr,9>\u0004Dep51\u001e\u000fen5$\u0019~5;ba";
      g[1] = "\u0000\bXD$\u0006\u0000\bO\u0018(\t\u001aCO\u0006(\u001c\u001d2\u001dXpX";
      g[2] = "^n|g7!Bt~;-5Rw5*)=Trog$$X2n=,8B2R= 9dhr%6";
      g[3] = "\u001eQO:\u001a\u0003\u001eQXf\u0016\f\u0004\u001aXx\u0016\u0019\u0003k\n#NS";
      g[4] = boolean.class;
      i[4] = "java/lang/Boolean";
      g[5] = "Yl\u0000\u0016V\u0016Yl\u0017JZ\u0019C'\u0017TZ\fDVG\t\u000b";
      g[6] = "\u0014\f\u0007\n\u0006\u000f\u0014\f\u0010V\n\u0000\u000eG\u0010H\n\u0015\t6D\u0010]";
      g[7] = "\u0002Qv)+I\u001eKtu1]\u000eH?d6N\b\rbb-H\u0004Mv)\nY\u0019Wxi>";
      g[8] = "M3y9B?F<hv#1M7l,";
      g[9] = "T_9\"f[T_.~jTN\u0014.`jAIe\u007f:3\u0002";
      g[10] = ".v\u0014\u001c/\u001e.v\u0003@#\u00114=\u0003^#\u00043LR\u0000vO";
      g[11] = double.class;
      i[11] = "java/lang/Double";
      g[12] = float.class;
      i[12] = "java/lang/Float";
      g[13] = "JWQ1g\u001aJWFmk\u0015P\u001cFsk\u0000Wm\u0017,3";
      g[14] = "9 ^\u0005\u001c\u0005%:\\Y\u0006\u001159\u0017H\u0002\u00193<M\u0005\u0007\u001d&>\u0017͗";
      g[15] = int.class;
      i[15] = "java/lang/Integer";
      g[16] = "5\u0015w+[.5\u0015`wW!/^`iW4(/56\u000e";
      g[17] = "~\u001a\"Zt;u\u00153\u0015\u00188{\u00171Z4";
      g[18] = "+\u001f\u000b\u0006\b\r7\u0005\tZ\u0012\u0019'\u0006BK\u0016\u0011!\u0003\u0018\u0006\u0013\u00154\u0001Bɍ";
      g[19] = "t\\dt./hFf(4;xE-93(~\u0000p?(.r@dt\u001e5tBf;2\t~Zw32=";
      g[20] = "Bs\u000fH0]^i\r\u0014*INjF\u0005-ZH/\u001b\u00036\\Do\u000fH\u000eA^u;\u00036\\Do\u000f";
      g[21] = "\rG{p4\n\rGl,8\u0005\u0017\fl28\u0010\u0010}=mj[";
      g[22] = "+E\n\u001c8\t+E\u001d@4\u00061\u000e\u001d^4\u00136\u007fL\u0001lD&L\u001fA&?w\u0014N";
      g[23] = "lzTt;VlzC(7Yv1C67Lq@\u0013jb";
      g[24] = "t )\u0012kfh:+Nqrx9`_uz~<:\u0012xcr|=Ymgr<)\u0012[\u007ft1%pp`o\u0001+Hmzu5";
      g[25] = "B`CzpIB`T&|FX+T8|S_Z\u0006a,";
      g[26] = "\u0011\u0011b\u001fZI\u0011\u0011uCVF\u000bZu]VS\f+%\u0000\u0002";
      g[27] = "Q\u0005sj^?M\u001fq6D+]\u001c:'@#[\u0019`jE'N\u001b:!Z/P\u0003gjK+S\u0012:ǘ";
      g[28] = "F\u0015|gVqZ\u000f~;LeJ\f5*HmL\togEt@In=MhZIK%E}L\u0015N=MhZ";
      g[29] = "x\u000fh*Z%x\u000f\u007fvV*bD\u007fhV?e5/=\u0001y";
      g[30] = "b\u001d\u0014 sv~\u0007\u0016|ibn\u0004]mmjh\u0001\u0007 `sdA4bnal\u0003\u0000";
      g[31] = "g/\u007fmv0N\u0016cwtlT\u0002st?}S\u0011u1b{H\u0017yqv0o\u0006dkxp[X";
      g[32] = void.class;
      i[32] = "java/lang/Void";
      g[33] = "3PZ;>L/JXg$X?I\u0013v P9LI;-I5\fHa%U/\fRw&\\?VN;\u001cU=[Xg\u0005W,WI";
      g[34] = "x(&l/'s'7#R?` >j";
      g[35] = "Gi\f\u0013F\u0013[s\u000eO\\\u0007KpE^X\u000fMu\u001f\u0013U\u0016A5\rXU\u0012]i\u000e\u0013Y\tLn\u0007X\u001a+G\u007f\u001eQQ%Io\u000eZ[\u0014Q";
      g[36] = "\u001e\\\u0018blm\u0000T\u0002-\u000bl\u0011O\u000fw-j";
      g[37] = "\u0007BvWk\u0005\u001bXt\u000bq\u0011\u000b[?\u001au\u0019\r^eWx\u0000\u0001\u001er\u0016w\u0016\u0001W?3j\u001f\u0006s~\u0017\u007f\u0019\u000fEc\u0018m\u0019\u0007^";
      g[38] = "\u0019,e\u0014S9\u00056gHI-\u00155,YN>\u0013pq_S%\u00172k@Db?\rgHH-\u001a7x[C \u0013";
      g[39] = "\b\fh4\u0002\u007f\u0014\u0016jh\u0018k\u0004\u0015!y\u001cc\u0002\u0010{4\u0019g\u0017\u0012!ϐ";
      g[40] = "\u0000j|\u0018\u0001Q\u001cp~D\u001bE\fs5U\u001cV\n6y_\u001d@AZrX\u0017i\u000evzQ\u0016V-yhS";
      g[41] = "vt00\u0002Zh|*\u007f`Foa";
      g[42] = "\u0012}v\u000e\u001de\u000egtR\u0007q\u001ed?C\u0003y\u0018ae\u000e\u000e`\u0014!wE\u000ed\b}t\u000e\u0002\u007f\u0019z}EA]\u0012kdL\n";
      g[43] = "\u001e\u000f >'w76<$%+-\",'n:*1*b3<17&\"'w\u0016&;8)7\"x";
      g[44] = "1T,OX[-N.\u0013BO=Me\u0002FG;H?OK^7\b(\u000eDH7Ae\"E@8O,\u0014XO*O$\u000f";
      g[45] = "Ok;=\u0017\u000fJ$\u000b5U\u0003";
      g[46] = "\u0019dQ\u0003tPlDZ\fe\u001f\u0011\\I\u000blVy";
      g[47] = "('\n\u0014M\u000f4=\bHW\u001b$>CYS\u0013\";\u0019\u0014V\u001779Cʺ";
      g[48] = "\u00030\u0017e\u001c!\u001f*\u00159\u00065\u000f)^(\u0002=\t,\u0004e\u00079\u001c.^Ѭ";
      g[49] = "u\u0004\u000er\u0011\u001bi\u001e\f.\u000b\u000fy\u001dG?\u000f\u0007\u007f\u0018\u001dr\u0002\u001esX\u001a%\u0010\u001a\u007f\u001bG\u00151\u000bv\u0017\u001d5\f\u0000W\u0017\u0007=\u0004\u000bh";
      g[50] = "Sd{WK\u0012O~y\u000bQ\u0006_}2\u001aU\u000eYxhWѦ";
      g[51] = "N\u0010\u0019f\nHR\n\u001b:\u0010\\B\tP+\u0014TD\f\nf\u0011PQ\u000ePǴ";
      g[52] = "\u0007R\t^\u0006F\u0013VHb\u0000[\u0012K\u0010\u000e2\u000fQ\u0014GXe\u000fTPO^\u0015TTS\u001cb";
      g[53] = "tn\u0012'8D4o\u0006uQP%o4k;b$\u007f\u0013w7V2\u0003\u0012'lS7{\u000em0BIf\u000b{0\u0002\"3\u000el(9";
      g[54] = "jlYF/P)&\u000bSDW+\u000e\t\\'_ ;h\r*H?2\u001aO8I7VS\u0007.Z\"g\u0011N5IP";
      g[55] = "JVNy%J\nWZ+LX\u001aGm!(J\u001a;\u000e++T\u0011EAx.Kw";
      g[56] = "\u007fXqAu^}B?T\u001a\u0003\u0019Ty\u0013qCv\f1Kb/~\u000b}Dv@&C%W\u001a";
      g[57] = "4Pe\u0017,ei@t\u001cTK\u0012w^f3r#]m\rnb2V";
      g[58] = "\u0013\r,ZX%\u0016\rxY%tN[$Ir#\u0011\u0006\u007f%O$\u0011Ty]TjUZ";
      g[59] = "9<H1TB qVv&T-jGN_L<=\u0014q\u001b\u0017?b++BC!8@~GT9\u0003";
      g[60] = "Ws\u0000&;{S4P&^Ҝ-v\u0001*.2\u0017-\rx2\n";
      g[61] = "UUb@\b=G\u0015-DvhY\b8C\u001fd`\u00068S\u001b\u0002\u0005_6B\u00043G\u0016-Qv";
      g[62] = "?<\u0002g_P|\"^\u007f?C8-\u0018wCE>@\u001a'R\u0018}?\u0004/SED";
      g[63] = "T\u000f\u000e0DX\u0001\r\u0016>&ј8Y\u0005/\u001a^FO\n,V";
      g[64] = "\u0006`f*5\u0018Za\"l\u000e\u000e\f9e~o\u0003\u0010_$ti\u0006\r!k'l\u0019kd)}b\u0017Z&`fqe";
      g[65] = "Gn\\\\te\u0012lDR\u0016ӛ+8WC*cU.X@f";
      g[66] = "K \u007f SqN +#. \u0016vw3ywH%._\u001f)\u000f!cdB(I`";
      g[67] = "\u001fYXbqCCX\u001c$J_\t:@0%Z\u001f\n'dzT\u001e\u0014\u0016&3O\rf";
      g[68] = "\u0019d+n\u0016sLf3`tɽugwqL2\u0005<wr\u001f\u000eNn'f\u0006?\f'<ut";
      g[69] = "\u0014v+cW'At3m5Ѵx  |\t!\u00066/\u007fE";
      g[70] = "*Y\u00187\u0010q?J\u00123/l(L\t(C^|\fRs/2uZ\u0005=\u001ep<A\u0016O";
      g[71] = "3KT\u007f\tk>APleh8fZ~\u0019h'Kxb\u000f\tz\u001cF=Yy!\u001cEne2sLQwTp:WB\u0005";
      g[72] = " F\u00104}3uD\b:\u001fȓL\u0013\n9|.%\u0005Hm\"";
      g[73] = "v\u001a\fI\u0005#s\u0010\u0003V93y\u001bXGnd#M\u0006+W1(\u0014\u0000UR;'\u000b";
      g[74] = "C:&|!\u000fQzix_NAde\u007f\u0018^(;(x3B\u0019yac 0C:&|!\u000fQzix_";
      g[75] = "}N~7B[lJbd;ZsU{\"@78\u0004j2I\u0006zMq!;";
      g[76] = "ld\u0015G\u0007)9f\rIe=\u0000>\u0013\u001f\nl9bME\u0018T`>OL]m<`\u0015^e";
      g[77] = "pF|f$xs\u0007r4Cл\u0012Kaf,kw\u0003m6(\u001b";
      g[78] = "Hj\u0000<\u001b@\u0014kDz FH)#fORA8\u0013\u0001\u001b\rO9\r0YDT*\u007fdDPDn\u00141AG\\U";
      g[79] = "\t\u0012\u0015UIj\u0006JYOqc\u0007WnM\u0016g\tqI@\u001alj\u001bN\u0019H5\u0014NAG\u0016\f";
      g[80] = "`iRXz\"t/\u0012\u0003\u001c΄\u0012!RZ$*|5\u0014\u001a\u007f";
      g[81] = "\u001b{f\u0006=d\u0016qb\u0015Qg\u0010Hb\u001c0m\u000f{B\u001a-g\u0017g\u000fEk}S*\u007f\u001ek~\u0000\u00164L;j\u0019'v\u0005 yk";
      g[82] = "+x&F%J~z>HGЉG.-Y{L98\"Z7";
      g[83] = "}g\u0019:-bpm\u001d)AavL\u001d==zdn5'+\u000040\u000bx}po0\b+A;=`\u001c2pyt{\u000f@";
      g[84] = "b\u0007V0Yz7\u0005N>;ʋ\u000eQ]/\u0007|pGR,K";
      g[85] = "l'\u001fy=\u0017a-\u001bjQӄ\u001c:\u001bj+\u0019~7\u0011n8";
      g[86] = "w&~\r\u0013\u0010r&*\u000enA*pv\u001e9\u0016t'.rRS'\u007fu\u000b\u0017R!g";
      g[87] = "BWU\u007f-\u0010CHVvWD\u0011V\b`;vF\u0014R?k!C@\u0001wo\u001b\u0018LSkW";
      g[88] = "h\u0012k\u001d)53\u0012hN\u0015 <TpBy\u0012l\u0017,\u0018\u0015u;\u0018)\u001ck 4Fw%%)>G`@m%nC\u0010\u001e%/=Z!\\l4.(!Bm\u007f!\u0013|C+>Q";
      g[89] = "N*-rfe\u001b(5|\u0004È\"|&m8c\\j)nt";
      g[90] = "\u0003a6\r/M\bd#\bWǣj1(F/PP:-X*3";
      g[91] = "-t\u0006oVc3|\u00072oz8=\u0017UR\u007f2.\r+\u001d,71k";
      g[92] = "e;z#\u00153yf{z.\"\u001ea%{Ebq9m#V\u000ey>!,Ba!vy?.";
      g[93] = "\u000f?52Tv\u0013d}h24\u001e6lwN#\t\u0002`pN/\u00156v\fO\u007fN3stS5\u0012\"\riV#\u0012bf<S4\nY";
      g[94] = "W5\u0014|o\u000e\u00027\fr\rϟ;c\u001fc1\bEu\u0010`}";
      g[95] = "|k>p\u000f=bc?-6\"m)\u0015'F>\u0004ic Z05+*;IB";
      g[96] = "m\u0011\u000fVX\u0003h\u0011[U%Y<V\u0003NIkh\u0017]\u0011%\u0005kQ[\u0015U^kR\b)";
      g[97] = "ApF0+{\u0014r^>Iχ-&M/u}S0B,9";
      g[98] = "\u0016z~4SrJ{:rhf\u0017)\u00014\u000bh\u0018#\u007f{Xm\u0007E:9\u0002c\ttxp\u0019p{";
      g[99] = "s$UT!Jhj\u0011Z\u0018Wtf\u000bQte)!Q\u000e\u0018_eq\u0019\ra@'}\u00056&O$b\u0011\u0007'P'kk";
      g[100] = "\rA6#.EKF&<\u001fG\u001e\u0006\u0017%{Es\u0004#:vQ\u001f\u0015'&%(";
      g[101] = "mOAS_bhENLcrbN\u0015]4%8\u0018H1\rp3AMO\bz<^";
      g[102] = "E\u0011f \b;\u0018\u0010 axe\u0019\n~}\u0014WMI!*C\u0000\u001a\u001a.xD~\u001f\u0010!gx";
      g[103] = "$\b`USZ8S(\u000f5\u000b4\u0002\u0011\u000fT\u000b#\u0003#kJ\u000e*\u000b%S[\r$\u0001X\u000eQ\u000f9U3[T\u0018!n";
      g[104] = "I|6X9e\u001c~.V[ʳ%*=Ggc[<2D+";
      g[105] = "N_\u0011J/\u0004\nI\u001d\u0012LȦ1[]\u00125\u0018C\u0018CN-x";
      g[106] = "\u001f\u0003\u00118]4Z\u0002\u0017 :(N\u0003\u001d=V\u001a\u001dGAe:wM\u0001\u0012>H5_\u0000\u001aZ";
      g[107] = "[\u0011o\u0014\u001d\u000f^\u0011;\u0017`^\u0006Gg\u00077\tY\u001b;k\u0001T\u000b\u0016r\u0002\u000f[\\X";
      g[108] = "PH}*p[\u0005Je$\u0012ð<\u001e!(vDAK#0x";
      g[109] = "\u007frx\\ Wq}/\u0012QP\u007f{p\f\u0006\u0007/.(`>Won+\u0018+Dej";
      g[110] = "?R\u0015}n#jP\rs\fȴS\u0004\u001eb0%-\u0012\u0011a|";
      g[111] = "\u0007U0C#b\u001aC1\u0013S=\fiz\u0012>:\u001b'9I(dKWbI+7w\u001c0\u0019?.F^y\u0002,\\";
      g[112] = "x^gWJZ Vh\u000e6RvEc\nZ`\"\u0006<R\t7vEh\u001f\rNi\u0007d\u00036";
      g[113] = "\u0011Yg}b\u000bLRu#\u0018\u0003\u001e3%(t\u0019\b\f ( \u001a";
      g[114] = "d_}Z-\u0015iUyIA\u0016oj}[:\u0016j_QG+w-\bo\u0018}\u0007v\blKAL$XxRp\u000emCk ";
      g[115] = "7W\u0002\u0015,,#\u0011BNJҜE\u001fYV2rz\u0011\u0000\u0012qB";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               g[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     g[var4] = var13;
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
               var12 = D(566147701510409L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               g[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(566147701510409L, 0L);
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
                     g[var4] = var19;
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
               var23 = D(566147701510409L, 0L);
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
         if (var8 != 225 && var8 != 234 && var8 != 'g' && var8 != 250) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 198) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'E') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 225) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 234) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'g') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_0CA42A" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
