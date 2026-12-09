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
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.render.C_B3684F;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_B413A4 extends ToggleableModule {
   private float ĭ;
   private final NumberSetting<Float> ӟ;
   private final BooleanSetting ѹ;
   private final NumberSetting<Float> ϼ;
   private final EnumSetting<Enum_45FC7E> ճ;
   private float Ɂ;
   private final NumberSetting<Float> Բ;
   private final EnumSetting<Enum_F2B657> Ѩ;
   private static final long a = C_D10D50.a(-322545056546847034L, -1494015907635136224L, MethodHandles.lookup().lookupClass()).a(145504814203378L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long f;
   private static final Object[] g = new Object[73];
   private static final String[] i = new String[73];

   @Subscribe(
      priority = 50
   )
   public void ҧ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_B413A4.a J
      // 003: ldc2_w 138170449285318
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -2276035661018880883
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: ldc2_w -2274023837987467064
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 020: ldc2_w -2275290994699167478
      // 023: lload 2
      // 024: pop2
      // 025: pop2
      // 026: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 029: ldc2_w -2273709103129999873
      // 02c: lload 2
      // 02d: pop2
      // 02e: pop2
      // 02f: getfield net/minecraft/class_315.field_1886 Lnet/minecraft/class_304;
      // 032: ldc2_w -2275115274703808368
      // 035: lload 2
      // 036: pop2
      // 037: pop2
      // 038: invokevirtual net/minecraft/class_304.method_1434 ()Z
      // 03b: iload 4
      // 03d: ifne 09c
      // 040: ifne 09f
      // 043: goto 053
      // 046: ldc2_w -2276176585888621514
      // 049: lload 2
      // 04a: pop2
      // 04b: pop2
      // 04c: checkcast java/lang/MatchException
      // 04f: invokestatic org/rusherhack/client/impl/Module_B413A4.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 052: athrow
      // 053: ldc2_w -2274023837987467064
      // 056: lload 2
      // 057: pop2
      // 058: pop2
      // 059: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 05c: ldc2_w -2275290994699167478
      // 05f: lload 2
      // 060: pop2
      // 061: pop2
      // 062: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 065: ldc2_w -2273436705137172748
      // 068: lload 2
      // 069: pop2
      // 06a: pop2
      // 06b: getfield net/minecraft/class_315.field_1904 Lnet/minecraft/class_304;
      // 06e: iload 4
      // 070: ifne 0c8
      // 073: goto 083
      // 076: ldc2_w -2276176585888621514
      // 079: lload 2
      // 07a: pop2
      // 07b: pop2
      // 07c: checkcast java/lang/MatchException
      // 07f: invokestatic org/rusherhack/client/impl/Module_B413A4.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 082: athrow
      // 083: ldc2_w -2275115274703808368
      // 086: lload 2
      // 087: pop2
      // 088: pop2
      // 089: invokevirtual net/minecraft/class_304.method_1434 ()Z
      // 08c: goto 09c
      // 08f: ldc2_w -2276176585888621514
      // 092: lload 2
      // 093: pop2
      // 094: pop2
      // 095: checkcast java/lang/MatchException
      // 098: invokestatic org/rusherhack/client/impl/Module_B413A4.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 09b: athrow
      // 09c: ifeq 0a0
      // 09f: return
      // 0a0: aload 1
      // 0a1: iload 4
      // 0a3: ifne 127
      // 0a6: ldc2_w -2273199567931715480
      // 0a9: lload 2
      // 0aa: pop2
      // 0ab: pop2
      // 0ac: getfield org/rusherhack/client/impl/Module_B413A4.ճ Lorg/rusherhack/core/setting/EnumSetting;
      // 0af: ldc2_w -2275866289477336337
      // 0b2: lload 2
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0b8: goto 0c8
      // 0bb: ldc2_w -2276176585888621514
      // 0be: lload 2
      // 0bf: pop2
      // 0c0: pop2
      // 0c1: checkcast java/lang/MatchException
      // 0c4: invokestatic org/rusherhack/client/impl/Module_B413A4.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c7: athrow
      // 0c8: ldc2_w -2275988058037826688
      // 0cb: lload 2
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: getstatic org/rusherhack/client/impl/Enum_45FC7E.OFF Lorg/rusherhack/client/impl/Enum_45FC7E;
      // 0d1: if_acmpne 126
      // 0d4: aload 1
      // 0d5: iload 4
      // 0d7: ifne 127
      // 0da: goto 0ea
      // 0dd: ldc2_w -2276176585888621514
      // 0e0: lload 2
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: checkcast java/lang/MatchException
      // 0e6: invokestatic org/rusherhack/client/impl/Module_B413A4.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0e9: athrow
      // 0ea: ldc2_w -2274408626090826303
      // 0ed: lload 2
      // 0ee: pop2
      // 0ef: pop2
      // 0f0: getfield org/rusherhack/client/impl/Module_B413A4.Ѩ Lorg/rusherhack/core/setting/EnumSetting;
      // 0f3: ldc2_w -2275866289477336337
      // 0f6: lload 2
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0fc: ldc2_w -2274494425117751541
      // 0ff: lload 2
      // 100: pop2
      // 101: pop2
      // 102: getstatic org/rusherhack/client/impl/Enum_F2B657.OFF Lorg/rusherhack/client/impl/Enum_F2B657;
      // 105: if_acmpne 126
      // 108: goto 118
      // 10b: ldc2_w -2276176585888621514
      // 10e: lload 2
      // 10f: pop2
      // 110: pop2
      // 111: checkcast java/lang/MatchException
      // 114: invokestatic org/rusherhack/client/impl/Module_B413A4.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 117: athrow
      // 118: return
      // 119: ldc2_w -2276176585888621514
      // 11c: lload 2
      // 11d: pop2
      // 11e: pop2
      // 11f: checkcast java/lang/MatchException
      // 122: invokestatic org/rusherhack/client/impl/Module_B413A4.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 125: athrow
      // 126: aload 1
      // 127: dup
      // 128: ldc2_w -2273199567931715480
      // 12b: lload 2
      // 12c: pop2
      // 12d: pop2
      // 12e: getfield org/rusherhack/client/impl/Module_B413A4.ճ Lorg/rusherhack/core/setting/EnumSetting;
      // 131: ldc2_w -2275866289477336337
      // 134: lload 2
      // 135: pop2
      // 136: pop2
      // 137: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 13a: checkcast org/rusherhack/client/impl/Enum_45FC7E
      // 13d: ldc2_w -2275629447811643969
      // 140: lload 2
      // 141: pop2
      // 142: pop2
      // 143: invokevirtual java/lang/Enum.ordinal ()I
      // 146: tableswitch 38 0 5 95 61 145 191 207 243
      // 16c: new java/lang/MatchException
      // 16f: dup
      // 170: aconst_null
      // 171: dup
      // 172: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 175: athrow
      // 176: ldc2_w -2276176585888621514
      // 179: lload 2
      // 17a: pop2
      // 17b: pop2
      // 17c: checkcast java/lang/MatchException
      // 17f: invokestatic org/rusherhack/client/impl/Module_B413A4.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 182: athrow
      // 183: aload 1
      // 184: ldc2_w -2274354289074247942
      // 187: lload 2
      // 188: pop2
      // 189: pop2
      // 18a: getfield org/rusherhack/client/impl/Module_B413A4.ӟ Lorg/rusherhack/core/setting/NumberSetting;
      // 18d: ldc2_w -2275866289477336337
      // 190: lload 2
      // 191: pop2
      // 192: pop2
      // 193: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 196: checkcast java/lang/Float
      // 199: ldc2_w -2273673458244745605
      // 19c: lload 2
      // 19d: pop2
      // 19e: pop2
      // 19f: invokevirtual java/lang/Float.floatValue ()F
      // 1a2: goto 254
      // 1a5: ldc2_w -2274023837987467064
      // 1a8: lload 2
      // 1a9: pop2
      // 1aa: pop2
      // 1ab: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1ae: bipush 0
      // 1af: ifne 236
      // 1b2: ldc2_w -2275729141439451194
      // 1b5: lload 2
      // 1b6: pop2
      // 1b7: pop2
      // 1b8: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1bb: ldc2_w -2275207254457533201
      // 1be: lload 2
      // 1bf: pop2
      // 1c0: pop2
      // 1c1: invokevirtual net/minecraft/class_1297.method_36454 ()F
      // 1c4: ldc 180.0
      // 1c6: fadd
      // 1c7: goto 254
      // 1ca: ldc2_w -2276176585888621514
      // 1cd: lload 2
      // 1ce: pop2
      // 1cf: pop2
      // 1d0: checkcast java/lang/MatchException
      // 1d3: invokestatic org/rusherhack/client/impl/Module_B413A4.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1d6: athrow
      // 1d7: aload 1
      // 1d8: dup
      // 1d9: ldc2_w -2274590072975878763
      // 1dc: lload 2
      // 1dd: pop2
      // 1de: pop2
      // 1df: getfield org/rusherhack/client/impl/Module_B413A4.ĭ F
      // 1e2: swap
      // 1e3: ldc2_w -2276092334003390067
      // 1e6: lload 2
      // 1e7: pop2
      // 1e8: pop2
      // 1e9: getfield org/rusherhack/client/impl/Module_B413A4.Բ Lorg/rusherhack/core/setting/NumberSetting;
      // 1ec: ldc2_w -2275866289477336337
      // 1ef: lload 2
      // 1f0: pop2
      // 1f1: pop2
      // 1f2: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1f5: checkcast java/lang/Float
      // 1f8: ldc2_w -2273673458244745605
      // 1fb: lload 2
      // 1fc: pop2
      // 1fd: pop2
      // 1fe: invokevirtual java/lang/Float.floatValue ()F
      // 201: fadd
      // 202: goto 254
      // 205: aload 1
      // 206: ldc2_w -2274590072975878763
      // 209: lload 2
      // 20a: pop2
      // 20b: pop2
      // 20c: getfield org/rusherhack/client/impl/Module_B413A4.ĭ F
      // 20f: ldc 180.0
      // 211: fadd
      // 212: goto 254
      // 215: ldc2_w -2274023837987467064
      // 218: lload 2
      // 219: pop2
      // 21a: pop2
      // 21b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 21e: ldc2_w -2275729141439451194
      // 221: lload 2
      // 222: pop2
      // 223: pop2
      // 224: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 227: ldc2_w -2275207254457533201
      // 22a: lload 2
      // 22b: pop2
      // 22c: pop2
      // 22d: invokevirtual net/minecraft/class_1297.method_36454 ()F
      // 230: ldc 90.0
      // 232: fsub
      // 233: goto 254
      // 236: goto 1ae
      // 239: ldc2_w -2274023837987467064
      // 23c: lload 2
      // 23d: pop2
      // 23e: pop2
      // 23f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 242: ldc2_w -2275729141439451194
      // 245: lload 2
      // 246: pop2
      // 247: pop2
      // 248: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 24b: ldc2_w -2275207254457533201
      // 24e: lload 2
      // 24f: pop2
      // 250: pop2
      // 251: invokevirtual net/minecraft/class_1297.method_36454 ()F
      // 254: ldc2_w -2274590072975878763
      // 257: lload 2
      // 258: pop2
      // 259: pop2
      // 25a: putfield org/rusherhack/client/impl/Module_B413A4.ĭ F
      // 25d: aload 1
      // 25e: dup
      // 25f: ldc2_w -2274408626090826303
      // 262: lload 2
      // 263: pop2
      // 264: pop2
      // 265: getfield org/rusherhack/client/impl/Module_B413A4.Ѩ Lorg/rusherhack/core/setting/EnumSetting;
      // 268: ldc2_w -2275866289477336337
      // 26b: lload 2
      // 26c: pop2
      // 26d: pop2
      // 26e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 271: checkcast org/rusherhack/client/impl/Enum_F2B657
      // 274: ldc2_w -2274828402550307024
      // 277: lload 2
      // 278: pop2
      // 279: pop2
      // 27a: invokevirtual java/lang/Enum.ordinal ()I
      // 27d: tableswitch 39 0 5 62 113 146 151 156 217
      // 2a4: new java/lang/MatchException
      // 2a7: dup
      // 2a8: aconst_null
      // 2a9: dup
      // 2aa: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 2ad: athrow
      // 2ae: ldc2_w -2276176585888621514
      // 2b1: lload 2
      // 2b2: pop2
      // 2b3: pop2
      // 2b4: checkcast java/lang/MatchException
      // 2b7: invokestatic org/rusherhack/client/impl/Module_B413A4.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2ba: athrow
      // 2bb: aload 1
      // 2bc: bipush 0
      // 2bd: ifne 353
      // 2c0: ldc2_w -2275481845927627706
      // 2c3: lload 2
      // 2c4: pop2
      // 2c5: pop2
      // 2c6: getfield org/rusherhack/client/impl/Module_B413A4.ϼ Lorg/rusherhack/core/setting/NumberSetting;
      // 2c9: ldc2_w -2275866289477336337
      // 2cc: lload 2
      // 2cd: pop2
      // 2ce: pop2
      // 2cf: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2d2: checkcast java/lang/Float
      // 2d5: ldc2_w -2273673458244745605
      // 2d8: lload 2
      // 2d9: pop2
      // 2da: pop2
      // 2db: invokevirtual java/lang/Float.floatValue ()F
      // 2de: goto 371
      // 2e1: ldc2_w -2276176585888621514
      // 2e4: lload 2
      // 2e5: pop2
      // 2e6: pop2
      // 2e7: checkcast java/lang/MatchException
      // 2ea: invokestatic org/rusherhack/client/impl/Module_B413A4.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2ed: athrow
      // 2ee: ldc2_w -2274023837987467064
      // 2f1: lload 2
      // 2f2: pop2
      // 2f3: pop2
      // 2f4: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2f7: ldc2_w -2275729141439451194
      // 2fa: lload 2
      // 2fb: pop2
      // 2fc: pop2
      // 2fd: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 300: ldc2_w -2274987530028284464
      // 303: lload 2
      // 304: pop2
      // 305: pop2
      // 306: invokevirtual net/minecraft/class_1297.method_36455 ()F
      // 309: ldc 180.0
      // 30b: fadd
      // 30c: goto 371
      // 30f: ldc 90.0
      // 311: goto 371
      // 314: ldc -90.0
      // 316: goto 371
      // 319: ldc2_w -2274023837987467064
      // 31c: lload 2
      // 31d: pop2
      // 31e: pop2
      // 31f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 322: ldc2_w -2275729141439451194
      // 325: lload 2
      // 326: pop2
      // 327: pop2
      // 328: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 32b: ldc2_w -2273305493654029745
      // 32e: lload 2
      // 32f: pop2
      // 330: pop2
      // 331: getfield net/minecraft/class_1297.field_6012 I
      // 334: bipush 2
      // 335: bipush 1
      // 336: dup
      // 337: pop2
      // 338: irem
      // 339: ifne 34e
      // 33c: ldc 90.0
      // 33e: goto 371
      // 341: ldc2_w -2276176585888621514
      // 344: lload 2
      // 345: pop2
      // 346: pop2
      // 347: checkcast java/lang/MatchException
      // 34a: invokestatic org/rusherhack/client/impl/Module_B413A4.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 34d: athrow
      // 34e: ldc -45.0
      // 350: goto 371
      // 353: goto 2bc
      // 356: ldc2_w -2274023837987467064
      // 359: lload 2
      // 35a: pop2
      // 35b: pop2
      // 35c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 35f: ldc2_w -2275729141439451194
      // 362: lload 2
      // 363: pop2
      // 364: pop2
      // 365: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 368: ldc2_w -2274987530028284464
      // 36b: lload 2
      // 36c: pop2
      // 36d: pop2
      // 36e: invokevirtual net/minecraft/class_1297.method_36455 ()F
      // 371: ldc2_w -2274602711300175623
      // 374: lload 2
      // 375: pop2
      // 376: pop2
      // 377: putfield org/rusherhack/client/impl/Module_B413A4.Ɂ F
      // 37a: iload 4
      // 37c: ifne 40b
      // 37f: aload 1
      // 380: ldc2_w -2275417046442809119
      // 383: lload 2
      // 384: pop2
      // 385: pop2
      // 386: getfield org/rusherhack/client/impl/Module_B413A4.ѹ Lorg/rusherhack/core/setting/BooleanSetting;
      // 389: ldc2_w -2275866289477336337
      // 38c: lload 2
      // 38d: pop2
      // 38e: pop2
      // 38f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 392: checkcast java/lang/Boolean
      // 395: ldc2_w -2276517457448174833
      // 398: lload 2
      // 399: pop2
      // 39a: pop2
      // 39b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 39e: ifeq 3e2
      // 3a1: goto 3b1
      // 3a4: ldc2_w -2276176585888621514
      // 3a7: lload 2
      // 3a8: pop2
      // 3a9: pop2
      // 3aa: checkcast java/lang/MatchException
      // 3ad: invokestatic org/rusherhack/client/impl/Module_B413A4.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3b0: athrow
      // 3b1: aload 1
      // 3b2: dup
      // 3b3: ldc2_w -2274602711300175623
      // 3b6: lload 2
      // 3b7: pop2
      // 3b8: pop2
      // 3b9: getfield org/rusherhack/client/impl/Module_B413A4.Ɂ F
      // 3bc: ldc -90.0
      // 3be: ldc 90.0
      // 3c0: ldc2_w -2275306377795767567
      // 3c3: lload 2
      // 3c4: pop2
      // 3c5: pop2
      // 3c6: invokestatic net/minecraft/class_3532.method_15363 (FFF)F
      // 3c9: ldc2_w -2274602711300175623
      // 3cc: lload 2
      // 3cd: pop2
      // 3ce: pop2
      // 3cf: putfield org/rusherhack/client/impl/Module_B413A4.Ɂ F
      // 3d2: goto 3e2
      // 3d5: ldc2_w -2276176585888621514
      // 3d8: lload 2
      // 3d9: pop2
      // 3da: pop2
      // 3db: checkcast java/lang/MatchException
      // 3de: invokestatic org/rusherhack/client/impl/Module_B413A4.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3e1: athrow
      // 3e2: ldc2_w -2276355590049735409
      // 3e5: lload 2
      // 3e6: pop2
      // 3e7: pop2
      // 3e8: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // 3eb: aload 1
      // 3ec: dup
      // 3ed: ldc2_w -2274590072975878763
      // 3f0: lload 2
      // 3f1: pop2
      // 3f2: pop2
      // 3f3: getfield org/rusherhack/client/impl/Module_B413A4.ĭ F
      // 3f6: swap
      // 3f7: ldc2_w -2274602711300175623
      // 3fa: lload 2
      // 3fb: pop2
      // 3fc: pop2
      // 3fd: getfield org/rusherhack/client/impl/Module_B413A4.Ɂ F
      // 400: ldc2_w -2277434793840586172
      // 403: lload 2
      // 404: pop2
      // 405: pop2
      // 406: invokeinterface org/rusherhack/client/api/system/IRotationManager.updateRotation (FF)V 3
      // 40b: return
   }

   public Module_B413A4() {
      long var1 = a ^ 64631162372764L;
      int var10003 = 30519;
      long var10004 = 6472731629032933525L ^ var1;
      String var17 = C_A4B63F.U("gqRvgvK");
      short var37 = 29818;
      long var10005 = 194765864143719388L ^ var1;
      String var38 = C_B3684F.ȭ("Ratel foj sopk?cmaey");
      var10005 = 3617369823800331514L;
      super(var17, var38, ModuleCategory.MISC);
      short var50 = 15291;
      long var10006 = 8561069544346567706L ^ var1;
      var10006 = 3618546719413688675L;
      String var51 = C_A4B63F.U("<enc:7ff4f301>");
      var10006 = 3616945041402506824L;
      this.ճ = new EnumSetting<>(var51, Enum_45FC7E.JITTER);
      short var39 = 11337;
      var10005 = 7637465148593656812L ^ var1;
      var10005 = 3617528148171974982L;
      String var40 = C_B3684F.ȭ("Oyksw");
      var10005 = 3616649013508845307L;
      this.Ѩ = new EnumSetting<>(var40, Enum_F2B657.DOWN);
      var10003 = (short)5935;
      var10004 = 2332705602119395464L ^ var1;
      var10004 = 3618546719413688675L;
      String var19 = C_A4B63F.U("uoOquoCzB");
      var10005 = 3617782392699711719L;
      Float var43 = 5.0F;
      var10006 = 3617782392699711719L;
      Float var56 = -30.0F;
      long var10007 = 3617782392699711719L;
      NumberSetting var10001 = new NumberSetting<>(var19, var43, var56, 30.0F);
      BooleanSupplier var10002 = () -> {
         long var1x = a ^ 137678159088396L;

         try {
            long var4x = -4919626701449491550L;
            var4x = -4926798117839136475L;
            Object var10000 = this.ճ.getValue();
            var4x = -4919976729730345783L;
            if (var10000 == Enum_45FC7E.SPIN) {
               int var7x = 2 ^ 3;
               return (boolean)(2 ^ 3);
            }
         } catch (MatchException var3x) {
            long var10001x = -4925981513574234116L;
            throw a(var3x);
         }

         boolean var10002x = true;
         return false;
      };
      long var20 = 3614325281984983583L;
      this.Բ = var10001.setVisibility(var10002);
      short var8 = 8475;
      long var21 = 411273909068226235L ^ var1;
      long var22 = 3617528148171974982L;
      String var9 = C_B3684F.ȭ("\\eldp}Fqh");
      var10004 = 3617782392699711719L;
      Float var23 = 180.0F;
      var10005 = 3617782392699711719L;
      Float var45 = 0.0F;
      var10006 = 3617782392699711719L;
      var10001 = new NumberSetting<>(var9, var23, var45, 360.0F);
      var10002 = () -> {
         long var1x = a ^ 17580710597080L;

         try {
            long var4x = 2408734613524779382L;
            var4x = 2410567084986860529L;
            Object var10000 = this.ճ.getValue();
            var4x = 2410951111095009549L;
            if (var10000 == Enum_45FC7E.CUSTOM) {
               int var7x = 3 & 5;
               return (boolean)(3 & 5);
            }
         } catch (MatchException var3x) {
            long var10001x = 2411421566526217512L;
            throw a(var3x);
         }

         boolean var10002x = true;
         return false;
      };
      long var24 = 3614325281984983583L;
      this.ӟ = var10001.setVisibility(var10002);
      short var11 = 24034;
      long var25 = 6110542654501626438L ^ var1;
      long var26 = 3618546719413688675L;
      String var12 = C_A4B63F.U("ejUkIrvvR|N");
      var10004 = 3617782392699711719L;
      Float var27 = -90.0F;
      var10005 = 3617782392699711719L;
      Float var47 = 0.0F;
      var10006 = 3617782392699711719L;
      var10001 = new NumberSetting<>(var12, var27, var47, 90.0F);
      var10002 = () -> {
         long var1x = a ^ 110506095531013L;

         try {
            long var4x = 7254371341583261954L;
            var4x = 7253441381634885164L;
            Object var10000 = this.Ѩ.getValue();
            var4x = 7255412443021694294L;
            if (var10000 == Enum_F2B657.CUSTOM) {
               int var7x = 4 ^ 5;
               return (boolean)(4 ^ 5);
            }
         } catch (MatchException var3x) {
            long var10001x = 7253746897634040053L;
            throw a(var3x);
         }

         boolean var10002x = true;
         return false;
      };
      long var28 = 3614325281984983583L;
      this.ϼ = var10001.setVisibility(var10002);
      short var14 = 10047;
      long var29 = 5019889278582675612L ^ var1;
      long var30 = 3617528148171974982L;
      String var15 = C_B3684F.ȭ("\"}\"k");
      var10003 = 3 >> 1;
      int var59 = 3 >> 1;
      var10004 = 3618427532425715731L;
      BooleanSetting var5 = new BooleanSetting(var15, Boolean.valueOf((boolean)var10003));
      var10002 = () -> {
         long var1x = a ^ 68245212157125L;

         try {
            long var4x = 7236421331630760386L;
            var4x = 7235380320869435116L;
            Object var10000 = this.Ѩ.getValue();
            var4x = 7236190470084002568L;
            if (var10000 != Enum_F2B657.OFF) {
               int var7x = 4 ^ 5;
               return (boolean)(4 ^ 5);
            }
         } catch (MatchException var3x) {
            long var10001x = 7235638424829466677L;
            throw a(var3x);
         }

         boolean var10002x = true;
         return false;
      };
      long var32 = 3617016692272081710L;
      this.ѹ = var5.setVisibility(var10002);
      int var6 = (int)f;
      int var33 = 1;
      Setting[] var7 = new Setting[var6];
      var33 = (boolean)1;
      var33 = 5 >> 3;
      boolean var60 = true;
      var10005 = 3614629543721959986L;
      var7[var33] = this.ճ;
      var33 = 3 & 5;
      int var62 = 3 & 5;
      var10005 = 3618055186786842523L;
      var7[var33] = this.Ѩ;
      boolean var64 = true;
      var10005 = 3617504815384964055L;
      var7[2] = this.Բ;
      boolean var66 = true;
      var10005 = 3617966859936216224L;
      var7[3] = this.ӟ;
      boolean var68 = true;
      var10005 = 3616841521692141084L;
      var7[4] = this.ϼ;
      boolean var70 = true;
      var10005 = 3618183951129885371L;
      var7[5] = this.ѹ;
      d<"G">(this, var7, 3617204303303479708L, var1);
   }

   static {
      b();
      long var5 = a ^ 63787376224501L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[8];
      int var12 = 0;
      String var11 = "\u001d¬b\u008d½¬å\u0081¬rq±ªr\u0012k\u0010\u0094B¤Å\u001acµáóE8S\rj=ó\u0018ü\u0097Òn\u008bjuo±uÎgß÷·YõU\u008fÍ%Ý$!\u0010û0i3S\u0019Ô¦\u008fàºá@º9>(v<ø@\u0097±*B(Ì\u0013Ë+ÒúT8ëñìü<î+õÖßªÙ\t1ê\u0088¢Qûz\u000b:= RS<_÷¨\u0003Jø\u0093©\u008ffÈ¸u¾\u0090\u0003\u000bbhÞõa6òJJ)7%";
      int var13 = "\u001d¬b\u008d½¬å\u0081¬rq±ªr\u0012k\u0010\u0094B¤Å\u001acµáóE8S\rj=ó\u0018ü\u0097Òn\u008bjuo±uÎgß÷·YõU\u008fÍ%Ý$!\u0010û0i3S\u0019Ô¦\u008fàºá@º9>(v<ø@\u0097±*B(Ì\u0013Ë+ÒúT8ëñìü<î+õÖßªÙ\t1ê\u0088¢Qûz\u000b:= RS<_÷¨\u0003Jø\u0093©\u008ffÈ¸u¾\u0090\u0003\u000bbhÞõa6òJJ)7%"
         .length();
      char var10 = 16;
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
                     c = new String[8];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -259219396295663668L;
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

                  var11 = "2kS\u0089\u0007\u0080]Êi%}\u008e\u0081Ô²\týû $ºª\u0082M/\u0017¯Õ'ß7l\u0010ý¿ï,\u00818ð2\u0095k\u008b¶#\u000e\u0095ð";
                  var13 = "2kS\u0089\u0007\u0080]Êi%}\u008e\u0081Ô²\týû $ºª\u0082M/\u0017¯Õ'ß7l\u0010ý¿ï,\u00818ð2\u0095k\u008b¶#\u000e\u0095ð".length();
                  var10 = ' ';
                  var17 = -1;
            }

            var18 = var11.substring(++var17, var17 + var10);
            var10001 = 0;
         }
      }
   }

   private static MatchException a(MatchException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 19867;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_B413A4", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_B413A4" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 44;
               case 1 -> 19;
               case 2 -> 39;
               case 3 -> 8;
               case 4 -> 14;
               case 5 -> 9;
               case 6 -> 21;
               case 7 -> 17;
               case 8 -> 37;
               case 9 -> 48;
               case 10 -> 49;
               case 11 -> 51;
               case 12 -> 52;
               case 13 -> 32;
               case 14 -> 63;
               case 15 -> 45;
               case 16 -> 12;
               case 17 -> 4;
               case 18 -> 34;
               case 19 -> 25;
               case 20 -> 60;
               case 21 -> 42;
               case 22 -> 1;
               case 23 -> 62;
               case 24 -> 29;
               case 25 -> 2;
               case 26 -> 50;
               case 27 -> 10;
               case 28 -> 13;
               case 29 -> 56;
               case 30 -> 33;
               case 31 -> 61;
               case 32 -> 15;
               case 33 -> 54;
               case 34 -> 31;
               case 35 -> 36;
               case 36 -> 23;
               case 37 -> 7;
               case 38 -> 57;
               case 39 -> 22;
               case 40 -> 26;
               case 41 -> 5;
               case 42 -> 47;
               case 43 -> 35;
               case 44 -> 46;
               case 45 -> 11;
               case 46 -> 20;
               case 47 -> 18;
               case 48 -> 3;
               case 49 -> 40;
               case 50 -> 28;
               case 51 -> 16;
               case 52 -> 41;
               case 53 -> 58;
               case 54 -> 53;
               case 55 -> 0;
               case 56 -> 27;
               case 57 -> 30;
               case 58 -> 6;
               case 59 -> 59;
               case 60 -> 55;
               case 61 -> 24;
               case 62 -> 43;
               default -> 38;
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
      g[0] = "~C\u001f\u0011GlbY\u001dM]xrZV\\Zkt\u001f\u000bZAmx_\u001f\u0011f|eE\u0011QR";
      g[1] = "T5\u001a,j\b_:\u000bc\u000b\u0006T1\u000f9";
      g[2] = "&^\u001b\u000e@x:D\u0019RZl*GRC^d,B\b\u000e[`9@Rɳ";
      g[3] = ":ngv*V1av9I[$lyR|Y5\u007fe~kT";
      g[4] = "C\u001b(rE\u001b_\u0001*._\u000fO\u0002a?X\u001cIG<9C\u001aE\u0007(rr\u0000Y\u0004\u001c9C\u001aE\u0007(";
      g[5] = "d+\u001f%\t#x1\u001dy\u00137h2Vh\u0017?n7\f%\u0012;{5Vʻ";
      g[6] = "P\b>_:\u0004L\u0012<\u0003 \u0010\\\u0011w\u0012'\u0003ZT*\u0014<\u0005V\u0014>_\u0006\u0004R\u0018<\u0003\u001b\u0014K\u000e0\u001f/";
      g[7] = "W\u0013/3\u001b\u0007K\t-o\u0001\u0013[\nf~\u0005\u001b]\u000f<3\u0000\u001fH\rfo\f\u001c\\\u0004:3Ȅ";
      g[8] = "vR:\u0003{7}]+L\u0006/nZ\"\u0005";
      g[9] = "\u0003\u001aS%nU\b\u0015Bj\u0006U\u0006\u001aQ";
      g[10] = float.class;
      i[10] = "java/lang/Float";
      g[11] = "v\u0012\u0015)[Jj\b\u0017uA^z\u000b\\dEV|\u000e\u0006)@Ri\f\\ȱ";
      g[12] = "\u0001'g`\u0011z\n(v/}y\u0004*t`Q";
      g[13] = boolean.class;
      i[13] = "java/lang/Boolean";
      g[14] = "\u0007[[3p\u0010\u001bAYoj\u0004\u000bB\u0012~n\f\rGH3c\u0015\u0001\u0007Zxc\u0011\u001d[Y3o\n\f\\Px,(\u0007MIqg&\t]Yzm\u0017\u0011";
      g[15] = "b\u001b\u00026\u0004R~\u0001\u0000j\u001eFn\u0002K{\u001aNh\u0007\u00116\u001fJ}\u0005Kα";
      g[16] = "m\u0004+r<2q\u001e).&&a\u001db?!5gX?9:3k\u0018+r\f(m\u001a)= \u0014g\u000285  ";
      g[17] = "t}\u0014$\tEju\u000ekAEp\u007f\u0016,H^0^\r*KU\u007fr10W@ru\u00077";
      g[18] = "lfcy\u001bgp|a%\u0001s`\u007f*4\u0005{fzpy\bbj:b2\bfvfay\u0004}gah2G_lpq;\f";
      g[19] = "Y(Xo\u001f\u0014p\u0011Du\u001dHj\u0005TvVYm\u0016R3\u000b_v\u0010^s\u001f\u0014Q\u0001Ci\u0011Te_";
      g[20] = void.class;
      i[20] = "java/lang/Void";
      g[21] = "h*t/h2t0vsr&d3=bv.b6g/{7nv`xi3b5=HH(s9ghu)J9}`}\"u";
      g[22] = int.class;
      i[22] = "java/lang/Integer";
      g[23] = "^\u0011\u0006&\u0014(^\u0011\u0011z\u0018'DZ\u0011d\u00182C+A9I";
      g[24] = "O!\u0003[g8O!\u0014\u0007k7Uj\u0014\u0019k\"R\u001b@A<";
      g[25] = "h\u0002W5h)t\u0018Uir=d\u001b\u001exv5b\u001eD5s1w\u001c\u001eͧ";
      g[26] = "\u0004U7\u0000n\u001e\u0018O5\\t\n\bL~Mp\u0002\u000eI$\u0000}\u001b\u0002\t\u0002[o\u0003\u000eU\u0018O\u007f\u0000*w\u0019";
      g[27] = "=JNl\u0019B=JY0\u0015M'\u0001Y.\u0015X p\tr@";
      g[28] = "\fh\u001d\r}6\fh\nQq9\u0016#\nOq,\u0011RZ\u0016#m";
      g[29] = "a\u0016\"\u0006NYa\u00165ZBV{]5DBC|,e\u0019\u0016";
      g[30] = "S\u000b\n[4\\O\u0011\b\u0007.H_\u0012C\u0016*@Y\u0017\u0019['YUW*\u0019)K]\u0015\u001e";
      g[31] = "\u001c7{&.oL4b\u007fN|\t?s<#[\u0016/s</f\u0017S%!)zOnep4eql{'5?L,*:*\u0001\u001c9#>3n\u000b5d2N";
      g[32] = ";K3\u007f\u0002\u0005\u007f\u000b2z:!]i_\u0006\u007fj;K3\u007f\u0002\u0005\u007f\u000b2z";
      g[33] = "+\u0018@\u0010=yoXA\u0015\u0005qj\r\u0011Hlr\u0010\u000f\u0000@fgz\n\u001e\\t\u0016";
      g[34] = "{p%C\u001d\u0001?0$F%,\u0001UI0\u007fn{p%C\u001d\u0001?0$F";
      g[35] = "VS\u000f2\u0006\u001b\u000b\u0018\u0007'fΗlU\u0006)\b\fS\u0016\u001e=\u001d";
      g[36] = "'[\u007fEr)c\u001b~@J\u0001RlO@3v\"\u001a \u0004sw'";
      g[37] = "k\ryRl`h\u000ez,j1}9bHx1\u0001^a\\\u007fd}\u0016d\u00148\\";
      g[38] = "\u0001\u0006@\u001cLKSE\u001aC<yy&a{\u0003JY\u001eW\u0005Q\t\u0003A";
      g[39] = "G\nv\u0019kkH\n0\u0017\u000fkI\u0006o\u0017X<\u0017Q7{o>\u0018\u00141\u001a`{I\u0002";
      g[40] = "\u000fi\u0003/>I\u0000xYaUn'Y*P<@\u0004}\n23Q^3";
      g[41] = "\"wrJ\u0006;\u007f<z_f*\u0018wg\b\u001c$&=&M\u0016C\"4#O\u0001}hufEf";
      g[42] = "P\u0003\r\u0007w*\rH\u0005\u0012\u0017ըj\u0005\u0004\u001cy=UF\u001c\bl";
      g[43] = "-,\u001eiz_\"{\\+FǫM(\u0013>%J'-\r\"7;";
      g[44] = "\u0011\"\u0001zdS\u0010:_=\u000e^F&\u0002ogR\u007f(\u0002\u007fc4\u0010y\rdm]Y0Zi\u000e";
      g[45] = "RNz)\u001e-^G`?r,UY]%\t6RDg%\u000e&8N=+\bnB\u001ea&\u0017WRNz)\u001e-^G`?r";
      g[46] = "Nf\u00012t\u0005K.\u0002h\u0010\u0004Hx\u0004.l\u0013_L\b)l\u001fCx\u001eU|\u0017X,\u0015%y\u0005Are8zG[j\n/v\u0000W\u0017";
      g[47] = "-\"\"\u0010g5%9~\u0012V7!<\u001a\u0005*10!'\u0004\u00131*)/\u000f,X!$!\u000466q'8]V";
      g[48] = ">BmNW:c\te[7ŧ\u0004G`VL|9\u00071KS";
      g[49] = "\u00029\u007f\"\\HPz%},qs\b\u0018zSQZ6f(\u0010\u000b\u0005";
      g[50] = "!_}+nm|\u0014u>\u000eѵ\u001b^)d2l#\bi45";
      g[51] = "\u0006_\\\u0019;/[\u0014T\f[Ҁ<YU\u000258\u0003\u001aM\u0016 ";
      g[52] = " B7\\fUr\u0001m\u0003\u0016LeQ1]\u007fO\u001fS UuZuV>Ig+";
      g[53] = "<iVE_\u0001}jD\u0019:ɖ\u0001oJB\u0006\u0011yh\u0010^Hs<5J\u0019X\u000b;oVW:";
      g[54] = "emWEK!>r\n\u001e{:2g\u0014N<*[<\bD\u0000zf|YY\u001fDemWEK!>r\n\u001e{";
      g[55] = "\"8\u0002hQr\u007fs\n}1Ƀ\u0018=\u000fpJ4%}^mU";
      g[56] = "Ww9j?=G,1}D#X24h(\u0011\fro3Dw\r%2l->Dr?\u000f";
      g[57] = "xf*Lury~t\u000b\u001fk!a0YX{H4u_yv!}<\bt\u0015xf*Lury~t\u000b\u001f";
      g[58] = "\taByvE\u0006$\u0013oLA\u0004&\u0012a sRdN;q$V;\u0015}r\u0019\u0016j\bbL";
      g[59] = ">\"-\nLJ;g'\b0iT',\u0012\fV, v\u000eB4i},IRLn'0\u00070";
      g[60] = "\u001c3-?k\u0004Ax%*\u000bЍ&c*9f\u0010\\o##p";
      g[61] = "\u001aKeo\u000f?\b@?he7\u0015Lbe\t\u0005A\r9<^RGQey[o\u0007\u0000xfem\u0019Wy<X-HJf\u0002Z3\u001fK<?\u001ab\u0002T\u0002=\u00045\u0003\u000e?}U(\u001c0";
      g[62] = ">%\u0006P\u000f<1%@^k<0)\u001f^<kouC2\b;0<@\u0002\u00199/+";
      g[63] = "=\\e*\u000be2\u00194<1a0\u001b52]SfYih\r\u0004b\u00062.\u000f9\"W/11";
      g[64] = "\u0005po\u000b\u007f^\u0014rp\u001cD\u0000\u0007tj\u001f\u0013WW!2s&W\u000b|u\b6\f\u0003k";
      g[65] = "\u000b@\u001d!SHY\u0003G~#}id&\u0001f6\u000b@\u001d!SHY\u0003G~";
      g[66] = "c?7A/|lzfW\u0015sbicRB#;==>{mmgvT~squ";
      g[67] = "lZ\u0013\u0016A$1\u0011\u001b\u0003!ԧV[GY\u001d%n\r\u0007\t\u001a";
      g[68] = "\t\",-\u0015O\u0018 3:.\u0011\u000b&)9yFZ{sULF\u0007.6.\\\u001d\u000f9";
      g[69] = "_v\u0012Oxa\u0004iO\u0014Hj\u0005\u007fEU\u0016m\u0005eA)we\u0006c\u0012\u001474\u001b|,";
      g[70] = "!EMN\u0000Ue\u0005LK8aB};p\u0003C*\u0002E\u001fG\u0003+\u0007";
      g[71] = "d\u007f:\u001e\u0005?'g.\u000bj{5f\u0000\u0011\u0011a2{:\u0011\u0016qXq`\u001f\u00109\"!<\u0012\u000f\u0000d\u007f:\u001e\u0005?'g.\u000bj";
      g[72] = "_\u0004\u0014<B\u0010V\u000f\u001b6=\u0012P5D0@\u0015_[K0\u0006\u001b";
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
               var12 = D(135237006504581L, 0L);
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
               var23 = D(135237006504581L, 0L);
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
               var23 = D(135237006504581L, 0L);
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
         if (var8 != 196 && var8 != 'O' && var8 != 'm' && var8 != 251) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'G') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 221) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 196) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'O') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'm') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_B413A4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
