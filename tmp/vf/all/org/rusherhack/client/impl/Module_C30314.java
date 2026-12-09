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
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.events.internal.EventKeybindPress;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.ui.theme.ITheme;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public final class Module_C30314 extends Module {
   public final StringSetting ő;
   private final BooleanSetting ǎ;
   public final StringSetting տ;
   public static Module_C30314 ξ;
   public final StringSetting ʫ;
   private static final long a = C_D10D50.a(3355312459378544864L, 5759545168933231336L, MethodHandles.lookup().lookupClass()).a(280887253985483L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[92];
   private static final String[] g = new String[92];

   @Subscribe(
      stage = Stage.PRE
   )
   private void ӂ(EventKeybindPress param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_C30314.a J
      // 003: ldc2_w 3468927583613
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -1043149458186558093
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_0737C0.ʋ ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w -1036780843469427127
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_C30314.ǎ Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w -1043463239269783485
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w -1042791709688073246
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: aload 4
      // 038: ifnull 064
      // 03b: ifne 04f
      // 03e: goto 04e
      // 041: ldc2_w -1036818268279791780
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast net/minecraft/class_151
      // 04a: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04d: athrow
      // 04e: return
      // 04f: ldc2_w -1036130800594889542
      // 052: lload 2
      // 053: pop2
      // 054: pop2
      // 055: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 058: ldc2_w -1037791935161406952
      // 05b: lload 2
      // 05c: pop2
      // 05d: pop2
      // 05e: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 061: instanceof net/minecraft/class_442
      // 064: aload 4
      // 066: ifnull 0a1
      // 069: ifne 381
      // 06c: goto 07c
      // 06f: ldc2_w -1036818268279791780
      // 072: lload 2
      // 073: pop2
      // 074: pop2
      // 075: checkcast net/minecraft/class_151
      // 078: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07b: athrow
      // 07c: ldc2_w -1036130800594889542
      // 07f: lload 2
      // 080: pop2
      // 081: pop2
      // 082: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 085: ldc2_w -1037791935161406952
      // 088: lload 2
      // 089: pop2
      // 08a: pop2
      // 08b: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 08e: instanceof net/minecraft/class_429
      // 091: goto 0a1
      // 094: ldc2_w -1036818268279791780
      // 097: lload 2
      // 098: pop2
      // 099: pop2
      // 09a: checkcast net/minecraft/class_151
      // 09d: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a0: athrow
      // 0a1: aload 4
      // 0a3: ifnull 0de
      // 0a6: ifne 381
      // 0a9: goto 0b9
      // 0ac: ldc2_w -1036818268279791780
      // 0af: lload 2
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: checkcast net/minecraft/class_151
      // 0b5: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b8: athrow
      // 0b9: ldc2_w -1036130800594889542
      // 0bc: lload 2
      // 0bd: pop2
      // 0be: pop2
      // 0bf: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0c2: ldc2_w -1037791935161406952
      // 0c5: lload 2
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 0cb: instanceof net/minecraft/class_4667
      // 0ce: goto 0de
      // 0d1: ldc2_w -1036818268279791780
      // 0d4: lload 2
      // 0d5: pop2
      // 0d6: pop2
      // 0d7: checkcast net/minecraft/class_151
      // 0da: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0dd: athrow
      // 0de: aload 4
      // 0e0: ifnull 158
      // 0e3: ifeq 133
      // 0e6: goto 0f6
      // 0e9: ldc2_w -1036818268279791780
      // 0ec: lload 2
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: checkcast net/minecraft/class_151
      // 0f2: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f5: athrow
      // 0f6: ldc2_w -1036130800594889542
      // 0f9: lload 2
      // 0fa: pop2
      // 0fb: pop2
      // 0fc: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ff: ldc2_w -1037791935161406952
      // 102: lload 2
      // 103: pop2
      // 104: pop2
      // 105: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 108: instanceof net/minecraft/class_6599
      // 10b: aload 4
      // 10d: ifnull 158
      // 110: goto 120
      // 113: ldc2_w -1036818268279791780
      // 116: lload 2
      // 117: pop2
      // 118: pop2
      // 119: checkcast net/minecraft/class_151
      // 11c: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 11f: athrow
      // 120: ifeq 381
      // 123: goto 133
      // 126: ldc2_w -1036818268279791780
      // 129: lload 2
      // 12a: pop2
      // 12b: pop2
      // 12c: checkcast net/minecraft/class_151
      // 12f: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 132: athrow
      // 133: ldc2_w -1036130800594889542
      // 136: lload 2
      // 137: pop2
      // 138: pop2
      // 139: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 13c: ldc2_w -1037791935161406952
      // 13f: lload 2
      // 140: pop2
      // 141: pop2
      // 142: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 145: instanceof net/minecraft/class_433
      // 148: goto 158
      // 14b: ldc2_w -1036818268279791780
      // 14e: lload 2
      // 14f: pop2
      // 150: pop2
      // 151: checkcast net/minecraft/class_151
      // 154: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 157: athrow
      // 158: aload 4
      // 15a: ifnull 195
      // 15d: ifne 381
      // 160: goto 170
      // 163: ldc2_w -1036818268279791780
      // 166: lload 2
      // 167: pop2
      // 168: pop2
      // 169: checkcast net/minecraft/class_151
      // 16c: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16f: athrow
      // 170: ldc2_w -1036130800594889542
      // 173: lload 2
      // 174: pop2
      // 175: pop2
      // 176: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 179: ldc2_w -1037791935161406952
      // 17c: lload 2
      // 17d: pop2
      // 17e: pop2
      // 17f: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 182: instanceof net/minecraft/class_435
      // 185: goto 195
      // 188: ldc2_w -1036818268279791780
      // 18b: lload 2
      // 18c: pop2
      // 18d: pop2
      // 18e: checkcast net/minecraft/class_151
      // 191: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 194: athrow
      // 195: aload 4
      // 197: ifnull 1d2
      // 19a: ifne 381
      // 19d: goto 1ad
      // 1a0: ldc2_w -1036818268279791780
      // 1a3: lload 2
      // 1a4: pop2
      // 1a5: pop2
      // 1a6: checkcast net/minecraft/class_151
      // 1a9: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ac: athrow
      // 1ad: ldc2_w -1036130800594889542
      // 1b0: lload 2
      // 1b1: pop2
      // 1b2: pop2
      // 1b3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1b6: ldc2_w -1037791935161406952
      // 1b9: lload 2
      // 1ba: pop2
      // 1bb: pop2
      // 1bc: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 1bf: instanceof net/minecraft/class_3928
      // 1c2: goto 1d2
      // 1c5: ldc2_w -1036818268279791780
      // 1c8: lload 2
      // 1c9: pop2
      // 1ca: pop2
      // 1cb: checkcast net/minecraft/class_151
      // 1ce: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1d1: athrow
      // 1d2: aload 4
      // 1d4: ifnull 20f
      // 1d7: ifne 381
      // 1da: goto 1ea
      // 1dd: ldc2_w -1036818268279791780
      // 1e0: lload 2
      // 1e1: pop2
      // 1e2: pop2
      // 1e3: checkcast net/minecraft/class_151
      // 1e6: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e9: athrow
      // 1ea: ldc2_w -1036130800594889542
      // 1ed: lload 2
      // 1ee: pop2
      // 1ef: pop2
      // 1f0: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1f3: ldc2_w -1037791935161406952
      // 1f6: lload 2
      // 1f7: pop2
      // 1f8: pop2
      // 1f9: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 1fc: instanceof net/minecraft/class_7534
      // 1ff: goto 20f
      // 202: ldc2_w -1036818268279791780
      // 205: lload 2
      // 206: pop2
      // 207: pop2
      // 208: checkcast net/minecraft/class_151
      // 20b: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 20e: athrow
      // 20f: aload 4
      // 211: ifnull 24c
      // 214: ifne 381
      // 217: goto 227
      // 21a: ldc2_w -1036818268279791780
      // 21d: lload 2
      // 21e: pop2
      // 21f: pop2
      // 220: checkcast net/minecraft/class_151
      // 223: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 226: athrow
      // 227: ldc2_w -1036130800594889542
      // 22a: lload 2
      // 22b: pop2
      // 22c: pop2
      // 22d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 230: ldc2_w -1037791935161406952
      // 233: lload 2
      // 234: pop2
      // 235: pop2
      // 236: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 239: instanceof net/minecraft/class_424
      // 23c: goto 24c
      // 23f: ldc2_w -1036818268279791780
      // 242: lload 2
      // 243: pop2
      // 244: pop2
      // 245: checkcast net/minecraft/class_151
      // 248: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 24b: athrow
      // 24c: aload 4
      // 24e: ifnull 289
      // 251: ifne 381
      // 254: goto 264
      // 257: ldc2_w -1036818268279791780
      // 25a: lload 2
      // 25b: pop2
      // 25c: pop2
      // 25d: checkcast net/minecraft/class_151
      // 260: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 263: athrow
      // 264: ldc2_w -1036130800594889542
      // 267: lload 2
      // 268: pop2
      // 269: pop2
      // 26a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 26d: ldc2_w -1037791935161406952
      // 270: lload 2
      // 271: pop2
      // 272: pop2
      // 273: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 276: instanceof net/minecraft/class_419
      // 279: goto 289
      // 27c: ldc2_w -1036818268279791780
      // 27f: lload 2
      // 280: pop2
      // 281: pop2
      // 282: checkcast net/minecraft/class_151
      // 285: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 288: athrow
      // 289: aload 4
      // 28b: ifnull 2c6
      // 28e: ifne 381
      // 291: goto 2a1
      // 294: ldc2_w -1036818268279791780
      // 297: lload 2
      // 298: pop2
      // 299: pop2
      // 29a: checkcast net/minecraft/class_151
      // 29d: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2a0: athrow
      // 2a1: ldc2_w -1036130800594889542
      // 2a4: lload 2
      // 2a5: pop2
      // 2a6: pop2
      // 2a7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2aa: ldc2_w -1037791935161406952
      // 2ad: lload 2
      // 2ae: pop2
      // 2af: pop2
      // 2b0: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 2b3: instanceof net/minecraft/class_418
      // 2b6: goto 2c6
      // 2b9: ldc2_w -1036818268279791780
      // 2bc: lload 2
      // 2bd: pop2
      // 2be: pop2
      // 2bf: checkcast net/minecraft/class_151
      // 2c2: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2c5: athrow
      // 2c6: aload 4
      // 2c8: ifnull 303
      // 2cb: ifne 381
      // 2ce: goto 2de
      // 2d1: ldc2_w -1036818268279791780
      // 2d4: lload 2
      // 2d5: pop2
      // 2d6: pop2
      // 2d7: checkcast net/minecraft/class_151
      // 2da: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2dd: athrow
      // 2de: ldc2_w -1036130800594889542
      // 2e1: lload 2
      // 2e2: pop2
      // 2e3: pop2
      // 2e4: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2e7: ldc2_w -1037791935161406952
      // 2ea: lload 2
      // 2eb: pop2
      // 2ec: pop2
      // 2ed: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 2f0: instanceof net/minecraft/class_412
      // 2f3: goto 303
      // 2f6: ldc2_w -1036818268279791780
      // 2f9: lload 2
      // 2fa: pop2
      // 2fb: pop2
      // 2fc: checkcast net/minecraft/class_151
      // 2ff: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 302: athrow
      // 303: aload 4
      // 305: ifnull 340
      // 308: ifne 381
      // 30b: goto 31b
      // 30e: ldc2_w -1036818268279791780
      // 311: lload 2
      // 312: pop2
      // 313: pop2
      // 314: checkcast net/minecraft/class_151
      // 317: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 31a: athrow
      // 31b: ldc2_w -1036130800594889542
      // 31e: lload 2
      // 31f: pop2
      // 320: pop2
      // 321: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 324: ldc2_w -1037791935161406952
      // 327: lload 2
      // 328: pop2
      // 329: pop2
      // 32a: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 32d: instanceof net/minecraft/class_526
      // 330: goto 340
      // 333: ldc2_w -1036818268279791780
      // 336: lload 2
      // 337: pop2
      // 338: pop2
      // 339: checkcast net/minecraft/class_151
      // 33c: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 33f: athrow
      // 340: aload 4
      // 342: ifnull 37d
      // 345: ifne 381
      // 348: goto 358
      // 34b: ldc2_w -1036818268279791780
      // 34e: lload 2
      // 34f: pop2
      // 350: pop2
      // 351: checkcast net/minecraft/class_151
      // 354: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 357: athrow
      // 358: ldc2_w -1036130800594889542
      // 35b: lload 2
      // 35c: pop2
      // 35d: pop2
      // 35e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 361: ldc2_w -1037791935161406952
      // 364: lload 2
      // 365: pop2
      // 366: pop2
      // 367: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 36a: instanceof net/minecraft/class_500
      // 36d: goto 37d
      // 370: ldc2_w -1036818268279791780
      // 373: lload 2
      // 374: pop2
      // 375: pop2
      // 376: checkcast net/minecraft/class_151
      // 379: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 37c: athrow
      // 37d: ifne 381
      // 380: return
      // 381: ldc2_w -1036187586470330740
      // 384: lload 2
      // 385: pop2
      // 386: pop2
      // 387: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 38a: ldc2_w -1037816425965282454
      // 38d: lload 2
      // 38e: pop2
      // 38f: pop2
      // 390: invokevirtual org/rusherhack/client/C_D4316F.ӡ ()Lorg/rusherhack/client/impl/C_2EDE41;
      // 393: ldc2_w -1043660699497047766
      // 396: lload 2
      // 397: pop2
      // 398: pop2
      // 399: invokevirtual org/rusherhack/core/bind/BindManagerBase.getBindRegistry ()Lit/unimi/dsi/fastutil/objects/Object2ObjectMap;
      // 39c: astore 0
      // 39d: aload 1
      // 39e: aload 0
      // 39f: ldc2_w -1043305308490782588
      // 3a2: lload 2
      // 3a3: pop2
      // 3a4: pop2
      // 3a5: getstatic org/rusherhack/client/impl/Module_653C6C.ш Lorg/rusherhack/client/impl/Module_653C6C;
      // 3a8: ldc2_w -1036409431295328834
      // 3ab: lload 2
      // 3ac: pop2
      // 3ad: pop2
      // 3ae: invokeinterface it/unimi/dsi/fastutil/objects/Object2ObjectFunction.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 3b3: checkcast org/rusherhack/core/bind/key/IKey
      // 3b6: ldc2_w -1036902877198913248
      // 3b9: lload 2
      // 3ba: pop2
      // 3bb: pop2
      // 3bc: checkcast org/rusherhack/core/bind/key/IKey
      // 3bf: invokevirtual org/rusherhack/client/api/events/internal/EventKeybindPress.doesMatch (Lorg/rusherhack/core/bind/key/IKey;)Z
      // 3c2: aload 4
      // 3c4: ifnull 41f
      // 3c7: ifeq 3fa
      // 3ca: goto 3da
      // 3cd: ldc2_w -1036818268279791780
      // 3d0: lload 2
      // 3d1: pop2
      // 3d2: pop2
      // 3d3: checkcast net/minecraft/class_151
      // 3d6: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3d9: athrow
      // 3da: ldc2_w -1043305308490782588
      // 3dd: lload 2
      // 3de: pop2
      // 3df: pop2
      // 3e0: getstatic org/rusherhack/client/impl/Module_653C6C.ш Lorg/rusherhack/client/impl/Module_653C6C;
      // 3e3: ldc2_w -1042992759826974735
      // 3e6: lload 2
      // 3e7: pop2
      // 3e8: pop2
      // 3e9: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.onKeybindEvent ()V
      // 3ec: return
      // 3ed: ldc2_w -1036818268279791780
      // 3f0: lload 2
      // 3f1: pop2
      // 3f2: pop2
      // 3f3: checkcast net/minecraft/class_151
      // 3f6: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3f9: athrow
      // 3fa: aload 1
      // 3fb: aload 0
      // 3fc: ldc2_w -1037355354251361469
      // 3ff: lload 2
      // 400: pop2
      // 401: pop2
      // 402: getstatic org/rusherhack/client/impl/Module_D18B59.ƶ Lorg/rusherhack/client/impl/Module_D18B59;
      // 405: ldc2_w -1036409431295328834
      // 408: lload 2
      // 409: pop2
      // 40a: pop2
      // 40b: invokeinterface it/unimi/dsi/fastutil/objects/Object2ObjectFunction.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 410: checkcast org/rusherhack/core/bind/key/IKey
      // 413: ldc2_w -1036902877198913248
      // 416: lload 2
      // 417: pop2
      // 418: pop2
      // 419: checkcast org/rusherhack/core/bind/key/IKey
      // 41c: invokevirtual org/rusherhack/client/api/events/internal/EventKeybindPress.doesMatch (Lorg/rusherhack/core/bind/key/IKey;)Z
      // 41f: ifeq 442
      // 422: ldc2_w -1037355354251361469
      // 425: lload 2
      // 426: pop2
      // 427: pop2
      // 428: getstatic org/rusherhack/client/impl/Module_D18B59.ƶ Lorg/rusherhack/client/impl/Module_D18B59;
      // 42b: ldc2_w -1042992759826974735
      // 42e: lload 2
      // 42f: pop2
      // 430: pop2
      // 431: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.onKeybindEvent ()V
      // 434: return
      // 435: ldc2_w -1036818268279791780
      // 438: lload 2
      // 439: pop2
      // 43a: pop2
      // 43b: checkcast net/minecraft/class_151
      // 43e: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 441: athrow
      // 442: ldc2_w -1036187586470330740
      // 445: lload 2
      // 446: pop2
      // 447: pop2
      // 448: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 44b: ldc2_w -1043078967276640395
      // 44e: lload 2
      // 44f: pop2
      // 450: pop2
      // 451: invokevirtual org/rusherhack/client/C_D4316F.ę ()Lorg/rusherhack/client/impl/C_00B3D6;
      // 454: ldc2_w -1043048126819488290
      // 457: lload 2
      // 458: pop2
      // 459: pop2
      // 45a: invokevirtual org/rusherhack/client/impl/C_00B3D6.getFeatures ()Ljava/lang/Iterable;
      // 45d: ldc2_w -1042908946805085497
      // 460: lload 2
      // 461: pop2
      // 462: pop2
      // 463: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 468: astore 6
      // 46a: aload 6
      // 46c: ldc2_w -1038024143926311729
      // 46f: lload 2
      // 470: pop2
      // 471: pop2
      // 472: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 477: ifeq 4d0
      // 47a: aload 6
      // 47c: ldc2_w -1043264916609047145
      // 47f: lload 2
      // 480: pop2
      // 481: pop2
      // 482: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 487: checkcast org/rusherhack/client/api/feature/window/Window
      // 48a: astore 7
      // 48c: aload 1
      // 48d: aload 0
      // 48e: aload 7
      // 490: ldc2_w -1036409431295328834
      // 493: lload 2
      // 494: pop2
      // 495: pop2
      // 496: invokeinterface it/unimi/dsi/fastutil/objects/Object2ObjectFunction.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 49b: checkcast org/rusherhack/core/bind/key/IKey
      // 49e: ldc2_w -1036902877198913248
      // 4a1: lload 2
      // 4a2: pop2
      // 4a3: pop2
      // 4a4: checkcast org/rusherhack/core/bind/key/IKey
      // 4a7: invokevirtual org/rusherhack/client/api/events/internal/EventKeybindPress.doesMatch (Lorg/rusherhack/core/bind/key/IKey;)Z
      // 4aa: ifeq 46a
      // 4ad: ldc2_w -1037355354251361469
      // 4b0: lload 2
      // 4b1: pop2
      // 4b2: pop2
      // 4b3: getstatic org/rusherhack/client/impl/Module_D18B59.ƶ Lorg/rusherhack/client/impl/Module_D18B59;
      // 4b6: ldc2_w -1042992759826974735
      // 4b9: lload 2
      // 4ba: pop2
      // 4bb: pop2
      // 4bc: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.onKeybindEvent ()V
      // 4bf: aload 7
      // 4c1: ldc2_w -1036335820795881509
      // 4c4: lload 2
      // 4c5: pop2
      // 4c6: pop2
      // 4c7: invokevirtual org/rusherhack/client/api/feature/window/Window.onKeybindEvent ()V
      // 4ca: aload 4
      // 4cc: ifnull 48c
      // 4cf: return
      // 4d0: return
   }

   @Subscribe(
      priority = 10
   )
   private void ѡ(EventRusherHack$PostInit param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_C30314.a J
      // 003: ldc2_w 60333861722488
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -1332844625178576522
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_0737C0.ʋ ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: ldc2_w -1325310524844203383
      // 019: lload 2
      // 01a: pop2
      // 01b: pop2
      // 01c: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 01f: ldc2_w -1331175443305085619
      // 022: lload 2
      // 023: pop2
      // 024: pop2
      // 025: invokevirtual org/rusherhack/client/C_D4316F.Է ()Lorg/rusherhack/client/impl/C_B4FC8B;
      // 028: ldc2_w -1324712069953963051
      // 02b: lload 2
      // 02c: pop2
      // 02d: pop2
      // 02e: invokevirtual org/rusherhack/client/impl/C_B4FC8B.P ()Ljava/util/Set;
      // 031: ldc2_w -1325059625606589180
      // 034: lload 2
      // 035: pop2
      // 036: pop2
      // 037: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 03c: dup
      // 03d: astore 1
      // 03e: ldc2_w -1324894527849670454
      // 041: lload 2
      // 042: pop2
      // 043: pop2
      // 044: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 049: ifeq 239
      // 04c: aload 1
      // 04d: ldc2_w -1332887447055042158
      // 050: lload 2
      // 051: pop2
      // 052: pop2
      // 053: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 058: checkcast org/rusherhack/client/api/ui/theme/ITheme
      // 05b: dup
      // 05c: astore 0
      // 05d: aload 4
      // 05f: ifnull 0c5
      // 062: ldc2_w -1324355668183043264
      // 065: lload 2
      // 066: pop2
      // 067: pop2
      // 068: invokeinterface org/rusherhack/client/api/ui/theme/ITheme.getClickGuiHandler ()Lorg/rusherhack/client/api/ui/panel/PanelHandlerBase; 1
      // 06d: ifnull 0c4
      // 070: goto 080
      // 073: ldc2_w -1325942033023827111
      // 076: lload 2
      // 077: pop2
      // 078: pop2
      // 079: checkcast net/minecraft/class_151
      // 07c: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07f: athrow
      // 080: aload 5
      // 082: ldc2_w -1332619959477405303
      // 085: lload 2
      // 086: pop2
      // 087: pop2
      // 088: getfield org/rusherhack/client/impl/Module_C30314.ʫ Lorg/rusherhack/core/setting/StringSetting;
      // 08b: bipush 3
      // 08c: bipush 5
      // 08d: iand
      // 08e: dup
      // 08f: dup
      // 090: pop2
      // 091: anewarray 272
      // 094: bipush 1
      // 095: dup
      // 096: pop2
      // 097: dup
      // 098: bipush 2
      // 099: bipush 5
      // 09a: iand
      // 09b: bipush 1
      // 09c: dup
      // 09d: pop2
      // 09e: aload 0
      // 09f: ldc2_w -1324427507691778556
      // 0a2: lload 2
      // 0a3: pop2
      // 0a4: pop2
      // 0a5: invokeinterface org/rusherhack/core/interfaces/INamed.getName ()Ljava/lang/String; 1
      // 0aa: aastore
      // 0ab: ldc2_w -1331351038291119626
      // 0ae: lload 2
      // 0af: invokedynamic r (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C30314.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: goto 0c4
      // 0b7: ldc2_w -1325942033023827111
      // 0ba: lload 2
      // 0bb: pop2
      // 0bc: pop2
      // 0bd: checkcast net/minecraft/class_151
      // 0c0: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c3: athrow
      // 0c4: aload 0
      // 0c5: aload 4
      // 0c7: ifnull 12d
      // 0ca: ldc2_w -1326225362191144024
      // 0cd: lload 2
      // 0ce: pop2
      // 0cf: pop2
      // 0d0: invokeinterface org/rusherhack/client/api/ui/theme/ITheme.getHudHandler ()Lorg/rusherhack/client/api/ui/hud/HudHandlerBase; 1
      // 0d5: ifnull 12c
      // 0d8: goto 0e8
      // 0db: ldc2_w -1325942033023827111
      // 0de: lload 2
      // 0df: pop2
      // 0e0: pop2
      // 0e1: checkcast net/minecraft/class_151
      // 0e4: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e7: athrow
      // 0e8: aload 5
      // 0ea: ldc2_w -1325041695408610082
      // 0ed: lload 2
      // 0ee: pop2
      // 0ef: pop2
      // 0f0: getfield org/rusherhack/client/impl/Module_C30314.ő Lorg/rusherhack/core/setting/StringSetting;
      // 0f3: bipush 3
      // 0f4: bipush 5
      // 0f5: iand
      // 0f6: dup
      // 0f7: dup
      // 0f8: pop2
      // 0f9: anewarray 272
      // 0fc: bipush 1
      // 0fd: dup
      // 0fe: pop2
      // 0ff: dup
      // 100: bipush 3
      // 101: bipush 3
      // 102: ixor
      // 103: bipush 1
      // 104: dup
      // 105: pop2
      // 106: aload 0
      // 107: ldc2_w -1324427507691778556
      // 10a: lload 2
      // 10b: pop2
      // 10c: pop2
      // 10d: invokeinterface org/rusherhack/core/interfaces/INamed.getName ()Ljava/lang/String; 1
      // 112: aastore
      // 113: ldc2_w -1331351038291119626
      // 116: lload 2
      // 117: invokedynamic r (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C30314.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: goto 12c
      // 11f: ldc2_w -1325942033023827111
      // 122: lload 2
      // 123: pop2
      // 124: pop2
      // 125: checkcast net/minecraft/class_151
      // 128: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12b: athrow
      // 12c: aload 0
      // 12d: ldc2_w -1326282245086371591
      // 130: lload 2
      // 131: pop2
      // 132: pop2
      // 133: invokeinterface org/rusherhack/client/api/ui/theme/ITheme.getWindowHandler ()Lorg/rusherhack/client/api/ui/window/WindowHandlerBase; 1
      // 138: ifnull 17f
      // 13b: aload 5
      // 13d: ldc2_w -1324231161050227392
      // 140: lload 2
      // 141: pop2
      // 142: pop2
      // 143: getfield org/rusherhack/client/impl/Module_C30314.տ Lorg/rusherhack/core/setting/StringSetting;
      // 146: bipush 3
      // 147: bipush 5
      // 148: iand
      // 149: dup
      // 14a: dup
      // 14b: pop2
      // 14c: anewarray 272
      // 14f: bipush 1
      // 150: dup
      // 151: pop2
      // 152: dup
      // 153: bipush 3
      // 154: bipush 3
      // 155: ixor
      // 156: bipush 1
      // 157: dup
      // 158: pop2
      // 159: aload 0
      // 15a: ldc2_w -1324427507691778556
      // 15d: lload 2
      // 15e: pop2
      // 15f: pop2
      // 160: invokeinterface org/rusherhack/core/interfaces/INamed.getName ()Ljava/lang/String; 1
      // 165: aastore
      // 166: ldc2_w -1331351038291119626
      // 169: lload 2
      // 16a: invokedynamic r (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C30314.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: goto 17f
      // 172: ldc2_w -1325942033023827111
      // 175: lload 2
      // 176: pop2
      // 177: pop2
      // 178: checkcast net/minecraft/class_151
      // 17b: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 17e: athrow
      // 17f: new org/rusherhack/client/impl/Setting_CB8719
      // 182: dup
      // 183: aload 5
      // 185: aload 0
      // 186: ldc2_w -1324427507691778556
      // 189: lload 2
      // 18a: pop2
      // 18b: pop2
      // 18c: invokeinterface org/rusherhack/core/interfaces/INamed.getName ()Ljava/lang/String; 1
      // 191: invokespecial org/rusherhack/client/impl/Setting_CB8719.<init> (Lorg/rusherhack/client/impl/Module_C30314;Ljava/lang/String;)V
      // 194: astore 6
      // 196: aload 0
      // 197: ldc2_w -1326107351121358491
      // 19a: lload 2
      // 19b: pop2
      // 19c: pop2
      // 19d: invokeinterface org/rusherhack/core/feature/IFeatureConfigurable.getSettings ()Ljava/util/List; 1
      // 1a2: ldc2_w -1332445851905340424
      // 1a5: lload 2
      // 1a6: pop2
      // 1a7: pop2
      // 1a8: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1ad: dup
      // 1ae: astore 7
      // 1b0: ldc2_w -1324894527849670454
      // 1b3: lload 2
      // 1b4: pop2
      // 1b5: pop2
      // 1b6: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1bb: ifeq 208
      // 1be: aload 7
      // 1c0: ldc2_w -1332887447055042158
      // 1c3: lload 2
      // 1c4: pop2
      // 1c5: pop2
      // 1c6: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1cb: checkcast org/rusherhack/core/setting/Setting
      // 1ce: astore 8
      // 1d0: aload 6
      // 1d2: bipush 3
      // 1d3: bipush 5
      // 1d4: iand
      // 1d5: dup
      // 1d6: dup
      // 1d7: pop2
      // 1d8: anewarray 53
      // 1db: bipush 1
      // 1dc: dup
      // 1dd: pop2
      // 1de: dup
      // 1df: bipush 5
      // 1e0: bipush 3
      // 1e1: ishr
      // 1e2: bipush 1
      // 1e3: dup
      // 1e4: pop2
      // 1e5: aload 8
      // 1e7: aastore
      // 1e8: ldc2_w -1331119085133202937
      // 1eb: lload 2
      // 1ec: invokedynamic r (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C30314.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: aload 7
      // 1f3: aload 4
      // 1f5: ifnull 236
      // 1f8: goto 1b0
      // 1fb: ldc2_w -1325942033023827111
      // 1fe: lload 2
      // 1ff: pop2
      // 200: pop2
      // 201: checkcast net/minecraft/class_151
      // 204: invokestatic org/rusherhack/client/impl/Module_C30314.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 207: athrow
      // 208: aload 5
      // 20a: bipush 3
      // 20b: bipush 1
      // 20c: ishr
      // 20d: dup
      // 20e: dup
      // 20f: pop2
      // 210: anewarray 53
      // 213: bipush 1
      // 214: dup
      // 215: pop2
      // 216: dup
      // 217: bipush 2
      // 218: bipush 5
      // 219: iand
      // 21a: bipush 1
      // 21b: dup
      // 21c: pop2
      // 21d: aload 6
      // 21f: aastore
      // 220: ldc2_w -1324810689316074843
      // 223: lload 2
      // 224: invokedynamic r (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C30314.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 229: aload 1
      // 22a: aload 0
      // 22b: ldc2_w -1325756598483334672
      // 22e: lload 2
      // 22f: pop2
      // 230: pop2
      // 231: invokeinterface org/rusherhack/client/api/ui/theme/ITheme.initialize ()V 1
      // 236: goto 03e
      // 239: return
   }

   public Module_C30314() {
      long var1 = a ^ 15105638685588L;
      short var10001 = 29076;
      long var10002 = 7946809195143727798L ^ var1;
      String var3 = C_86EDD6.p("Aep`p");
      short var8 = 4140;
      long var10003 = 6787946517486398216L ^ var1;
      String var9 = C_7B66BF.Ӿ("Control the look and feel of RusherHack");
      var10003 = -1192552956714352888L;
      super(var3, var9, ModuleCategory.CLIENT);
      short var14 = 24339;
      long var10004 = 6535663115858617398L ^ var1;
      var10004 = -1194219854767897825L;
      String var15 = C_86EDD6.p("<enc:23a9780b>");
      short var29 = 5767;
      long var10005 = 2038173087221378470L ^ var1;
      var10005 = -1193740285987617277L;
      StringSetting var4 = new StringSetting(var15, C_7B66BF.Ӿ("<enc:12223aed>"));
      Consumer var10 = var0 -> {
         long var1x = a ^ 28639814546513L;
         String var5x = var0;
         long var10000 = 4659506200087139423L;
         Setting[] var8x = C_0737C0.ʋ();
         long var10001x = 4661966456962846624L;
         long var10002x = 4661113666333993060L;
         C_B4FC8B var4x;
         C_B4FC8B var12x = var4x = C_D4316F.π.Է();
         var10002x = 4662494140219856636L;
         Set var13x = var12x.P();
         var10002x = 4662735904515586093L;
         Iterator var7x = var13x.iterator();
         Setting[] var3x = var8x;

         label19:
         while (true) {
            var10001x = 4662399488570488291L;
            if (!var7x.hasNext()) {
               return;
            }

            var10001x = 4659410588582630587L;
            Object var9x = var7x.next();

            ITheme var6x;
            do {
               ITheme var10x = var6x = (ITheme)var9x;
               var10001x = 4663368430468670253L;
               String var11x = var10x.getName();
               var10002x = 4659294775912658126L;
               if (!var11x.equalsIgnoreCase(var5x)) {
                  continue label19;
               }

               var9x = var4x;
            } while (var3x == null);

            var10002x = 4663136798957197371L;
            var4x.ϐ(var6x);
            return;
         }
      };
      var10003 = -1193219557298173026L;
      this.ʫ = var4.onChange(var10);
      short var17 = 7756;
      var10004 = 155273342097548652L ^ var1;
      var10004 = -1194219854767897825L;
      String var18 = C_86EDD6.p("<enc:74a8d26c>");
      short var32 = 18234;
      var10005 = 3623592531320388636L ^ var1;
      var10005 = -1193740285987617277L;
      StringSetting var5 = new StringSetting(var18, C_7B66BF.Ӿ("<enc:7d1647d5>"));
      Consumer var11 = var0 -> {
         long var1x = a ^ 140510649918631L;
         String var5x = var0;
         long var10000 = -8043567521360231255L;
         Setting[] var8x = C_0737C0.ʋ();
         long var10001x = -8051094670352687274L;
         long var10002x = -8045117887337809774L;
         C_B4FC8B var4x;
         C_B4FC8B var12x = var4x = C_D4316F.π.Է();
         var10002x = -8051622011316877814L;
         Set var13x = var12x.P();
         var10002x = -8051529729200314149L;
         Iterator var7x = var13x.iterator();
         Setting[] var3x = var8x;

         label19:
         while (true) {
            var10001x = -8051786979703249643L;
            if (!var7x.hasNext()) {
               return;
            }

            var10001x = -8043454251341347763L;
            Object var9x = var7x.next();

            ITheme var6x;
            do {
               ITheme var10x = var6x = (ITheme)var9x;
               var10001x = -8051880715743923237L;
               String var11x = var10x.getName();
               var10002x = -8043633243116559304L;
               if (!var11x.equalsIgnoreCase(var5x)) {
                  continue label19;
               }

               var9x = var4x;
            } while (var3x == null);

            var10002x = -8051307739611323395L;
            var4x.ǘ(var6x);
            return;
         }
      };
      var10003 = -1193219557298173026L;
      this.ő = var5.onChange(var11);
      short var20 = 22760;
      var10004 = 821511897560523712L ^ var1;
      var10004 = -1194219854767897825L;
      String var21 = C_86EDD6.p("<enc:1517015c>");
      short var35 = 18234;
      var10005 = 3623592531320388636L ^ var1;
      var10005 = -1193740285987617277L;
      StringSetting var6 = new StringSetting(var21, C_7B66BF.Ӿ("<enc:16e1a441>"));
      Consumer var12 = var0 -> {
         long var1x = a ^ 97767453534068L;
         String var5x = var0;
         long var10000 = 1408684216534878074L;
         Setting[] var8x = C_0737C0.ʋ();
         long var10001x = 1411846793395756165L;
         long var10002x = 1408176188758702913L;
         C_B4FC8B var4x;
         C_B4FC8B var12x = var4x = C_D4316F.π.Է();
         var10002x = 1410122910073046489L;
         Set var13x = var12x.P();
         var10002x = 1409661312307440392L;
         Iterator var7x = var13x.iterator();
         Setting[] var3x = var8x;

         label19:
         while (true) {
            var10001x = 1410023910373238470L;
            if (!var7x.hasNext()) {
               return;
            }

            var10001x = 1408729314786477982L;
            Object var9x = var7x.next();

            ITheme var6x;
            do {
               ITheme var10x = var6x = (ITheme)var9x;
               var10001x = 1410433751635554312L;
               String var11x = var10x.getName();
               var10002x = 1408607499937196011L;
               if (!var11x.equalsIgnoreCase(var5x)) {
                  continue label19;
               }

               var9x = var4x;
            } while (var3x == null);

            var10002x = 1410198758476757803L;
            var4x.ġ(var6x);
            return;
         }
      };
      var10003 = -1193219557298173026L;
      this.տ = var6.onChange(var12);
      short var10006 = 23325;
      long var10007 = 1730635226928947262L ^ var1;
      var10007 = -1194219854767897825L;
      String var49 = C_86EDD6.p("<enc:24e82f43>");
      short var51 = 2727;
      long var10008 = 8237139735360205184L ^ var1;
      var10008 = -1193740285987617277L;
      String var52 = C_7B66BF.Ӿ("<enc:6b0fece4>");
      int var54 = 3 >> 1;
      int var10010 = 3 >> 1;
      long var10009 = -1192862727549299568L;
      this.ǎ = new BooleanSetting(var49, var52, Boolean.valueOf((boolean)var54));
      var10003 = -1193807162973474569L;
      ξ = this;
      boolean var24 = true;
      Setting[] var7 = new Setting[4];
      boolean var25 = true;
      int var26 = 3 >> 2;
      boolean var41 = true;
      var10005 = -1194106635172185243L;
      var7[var26] = this.ʫ;
      int var27 = 3 & 5;
      int var43 = 3 & 5;
      var10005 = -1193248311154727374L;
      var7[var27] = this.ő;
      boolean var45 = true;
      var10005 = -1192510911365636180L;
      var7[2] = this.տ;
      boolean var47 = true;
      var10005 = -1191884029484650336L;
      var7[3] = this.ǎ;
      c<"r">(this, var7, -1193057179939911607L, var1);
   }

   static {
      b();
      long var0 = a ^ 32070352106228L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[9];
      int var7 = 0;
      String var6 = "T³ý\u0096Zã\u008f88¦Èlµ\u0099¾×\u0010!þä\u008a\u009d>$\u0014îòã\u0091ÍAàý\u0010\u001c\u0004ò²Ú\u0099À*\"õ{Sæ\u001c\u0095\u008e dñð{UÅØ\u0001(Ò\u0091;\u0000÷$î\u0017Ç\u0013äw:Ñ#H[[\u0006¨q0Ê@ kñ\u0084ó\u0086Q\u0019\u0019\u0083¬0lÊz\bGvO:\u0012ù\u0001\nJ(usa\u009bÍ6ÉA\u0093Ùu/´3Ö\u0002W]\u0092S@\u001dnXçàv\u0095\fÍ\u0000Íá\u0087¹=p³\u00181\u0098õn£.gm}R±\u00190âé2ìù \u0014ÿn \u0012\u0010\u0005ß0jürÌ[\u0092cøÊ\u0004ê¡à";
      int var8 = "T³ý\u0096Zã\u008f88¦Èlµ\u0099¾×\u0010!þä\u008a\u009d>$\u0014îòã\u0091ÍAàý\u0010\u001c\u0004ò²Ú\u0099À*\"õ{Sæ\u001c\u0095\u008e dñð{UÅØ\u0001(Ò\u0091;\u0000÷$î\u0017Ç\u0013äw:Ñ#H[[\u0006¨q0Ê@ kñ\u0084ó\u0086Q\u0019\u0019\u0083¬0lÊz\bGvO:\u0012ù\u0001\nJ(usa\u009bÍ6ÉA\u0093Ùu/´3Ö\u0002W]\u0092S@\u001dnXçàv\u0095\fÍ\u0000Íá\u0087¹=p³\u00181\u0098õn£.gm}R±\u00190âé2ìù \u0014ÿn \u0012\u0010\u0005ß0jürÌ[\u0092cøÊ\u0004ê¡à"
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
                     c = new String[9];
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

                  var6 = "\u0017I\u0013·Þlß\u0099\u0083¶Û\u0004\u0014UH\u009fWrq\u001d\u008bÉ§YK\u009e~£í)5<\u001b>vI-ÜY\u0084\\@T_ü\u0089\u0093©\u008f·Êü\u009e0&Û@§\u0098Ê±¬·\u0091DyùëI\u007fZf\u0000~=îÉ_½\u0006\u0093\u0004µ¬\u0003Eÿ:Ìo¸µìò` m:/sù\u0082ã\u001d\u008d\\Asm:\u0018i\u0084\u009fµfyo6¦É'è[[i\u0005å\u00100\u0011²Vêi!×[õ)§u\u0086\u0081\u001a";
                  var8 = "\u0017I\u0013·Þlß\u0099\u0083¶Û\u0004\u0014UH\u009fWrq\u001d\u008bÉ§YK\u009e~£í)5<\u001b>vI-ÜY\u0084\\@T_ü\u0089\u0093©\u008f·Êü\u009e0&Û@§\u0098Ê±¬·\u0091DyùëI\u007fZf\u0000~=îÉ_½\u0006\u0093\u0004µ¬\u0003Eÿ:Ìo¸µìò` m:/sù\u0082ã\u001d\u008d\\Asm:\u0018i\u0084\u009fµfyo6¦É'è[[i\u0005å\u00100\u0011²Vêi!×[õ)§u\u0086\u0081\u001a"
                     .length();
                  var5 = 128;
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 5185;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_C30314", var10);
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_C30314" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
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
               case 0 -> 16;
               case 1 -> 32;
               case 2 -> 1;
               case 3 -> 13;
               case 4 -> 23;
               case 5 -> 43;
               case 6 -> 56;
               case 7 -> 52;
               case 8 -> 51;
               case 9 -> 26;
               case 10 -> 30;
               case 11 -> 49;
               case 12 -> 59;
               case 13 -> 40;
               case 14 -> 29;
               case 15 -> 48;
               case 16 -> 28;
               case 17 -> 10;
               case 18 -> 41;
               case 19 -> 33;
               case 20 -> 53;
               case 21 -> 63;
               case 22 -> 60;
               case 23 -> 35;
               case 24 -> 19;
               case 25 -> 8;
               case 26 -> 22;
               case 27 -> 6;
               case 28 -> 24;
               case 29 -> 45;
               case 30 -> 36;
               case 31 -> 62;
               case 32 -> 57;
               case 33 -> 0;
               case 34 -> 61;
               case 35 -> 21;
               case 36 -> 20;
               case 37 -> 25;
               case 38 -> 18;
               case 39 -> 34;
               case 40 -> 4;
               case 41 -> 44;
               case 42 -> 2;
               case 43 -> 17;
               case 44 -> 5;
               case 45 -> 27;
               case 46 -> 58;
               case 47 -> 3;
               case 48 -> 55;
               case 49 -> 14;
               case 50 -> 11;
               case 51 -> 15;
               case 52 -> 31;
               case 53 -> 39;
               case 54 -> 46;
               case 55 -> 42;
               case 56 -> 7;
               case 57 -> 9;
               case 58 -> 12;
               case 59 -> 37;
               case 60 -> 38;
               case 61 -> 47;
               case 62 -> 54;
               default -> 50;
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
      f[0] = "LDN\u0007\u0011+P^L[\u000b?@]\u0007J\u000f7FX]\u0007\n3SZ\u0007ѱ";
      f[1] = " hq~]|<rs\"Gh,q83@{*4t9AmaX\u007f>KD.tw7J{\r{e5";
      f[2] = "?gD\u000343;zD\u0012)3xu\u000b\u0005./\"z\u0006X58<v\t\u0002)t\u0019q\u0000\u00139.d\\\b\u001c?9\"^\u000b\u0006";
      f[3] = "b!&@\b\u0002~;$\u001c\u0012\u0016n8o\r\u0015\u0005h}2\u000b\u000e\u0003d=&@)\u0012y'(\u0000\u001d";
      f[4] = "\u0015!f\u007fX$\u001e.w09*\u0015%sj";
      f[5] = "y}ZSv6egX\u000fl\"ud\u0013\u001eh*saISm.fc\u0013ǽ";
      f[6] = "e\u0014\u0000MG1y\u000e\u0002\u0011]%i\rI\u0000Y-o\b\u0013M\\)z\nIȺ";
      f[7] = "?#n\u000b\"z\u0016\u001ar\u0011 &\f\u000eb\u0012k7\u000b\u001ddW61\u0010\u001bh\u0017\"z7\nu\r,:\u0003T";
      f[8] = "\u000f(u\r_o\u0011 oB8n\u0000;b\u0018\u001eh";
      f[9] = "An\u0005@\b0]t\u0007\u001c\u0012$MwL\r\u0016,Kr\u0016@\u0013(^pLƟ";
      f[10] = "Z-^\tC8Q\"OF$ U>I\n\u00011";
      f[11] = "5\u0000\"]f\u0000)\u001a \u0001|\u00149\u0019k\u0010x\u001c?\u001c1]ы";
      f[12] = "\u0003Z\u001a?F7\u001f@\u0018c\\#\u000fCSrX+\tF\t?]/\u001cDSǗ";
      f[13] = "\u0003*$'}=\u0003*3{q2\u0019a3eq'\u001e\u0010a<!";
      f[14] = "\u0004\u0013V\tQ\u0018\u0018\tTUK\f\b\n\u001fDO\u0004\u000e\u000fE\tB\u001d\u0002OTQF\u0003\u001f\u0012\u001fNM\u0019\u000e\u0013_FOC.\u0017TIW&\u000e\u0018SNM\t;\u0013TTP";
      f[15] = "\u001b>Pu&\u0001\u0007$R)<\u0015\u0017'\u00198;\u0006\u0011bU2:\u0010Z'R\"z=?)N";
      f[16] = boolean.class;
      g[16] = "java/lang/Boolean";
      f[17] = "<X\u0000AAM B\u0002\u001d[Y0AI\f\\J6\u0004\u0014\nGL:D\u0000AqW<F\u0002\u000e]k6^\u0013\u0006]_";
      f[18] = "52-KV!)(/\u0017L59+d\u0006H=?.>KE$3n,\u0000E /2/KI;>5&\u0000\n\u00005'-\tA58,/(K0/,/";
      f[19] = void.class;
      g[19] = "java/lang/Void";
      f[20] = "V\u0011-!+a]\u001e<nGbS\u001c>!k";
      f[21] = "_]\u0019\u0006l\u000fCG\u001bZv\u001bSDPKr\u0013UA\n\u0006w\u0017@CPĨ";
      f[22] = "*\u0007\u0015/\u001aM*\u0007\u0002s\u0016B0L\u0002m\u0016W7=R0G";
      f[23] = "E\u000f\u0005zADE\u000f\u0012&MK_D\u00128M^X5Eg\u001b";
      f[24] = "@z\u000f\u0000Zq\\`\r\\@eLcFMDmJf\u001c\u0000ItF&\u000eKIpZz\r\u0000_mAl\u0007Y\u0006SFf\fA_";
      f[25] = "K\u0000H\u001cH\u0012W\u001aJ@R\u0006G\u0019\u0001QV\u000eA\u001c[\u001c[\u0017M\\h^U\u0005E\u001e\\";
      f[26] = "\u001fI.\u0016\u0002\u0013\u0003S,J\u0018\u0007\u0013Pg[\u001f\u0014\u0015\u0015:]\u0004\u0012\u0019U.\u0016#\u0012\u0002R'_#\u0003\u0004O V\u0017";
      f[27] = "\\TP\u0005\u0018))t[\n\tfTlH\r\u0000/<";
      f[28] = "$Se\u0005\u0010|\rjy\u001f\u0012 \u0017~i\u001cY1\u0010moY\u00047\u000bkc\u0019\u0010|,z~\u0003\u001e<\u0018$";
      f[29] = "Ix<-\u0012{Ub>q\boEau`\fgCd/-\tcVfuң";
      f[30] = "S@U\u000ek\u0011OZWRq\u0005_Y\u001cCu\rY\\F\u000ex\u0014U\u001cGI7\u0010TW_E7-hZWM|";
      f[31] = "A\\Ik\u0010\u0014]FK7\n\u0000ME\u0000&\u000e\bK@Zk\u0003\u0011G\u0000[,L\u0011O@K)L1O@K)*\u0000@JB \u0010#O]K";
      f[32] = "]\u0005+z\u0013lA\u001f)&\txQ\u001cb7\u000ekWY%:\u0015|@\u0011-7\u0004j\u001c>\u00025\f|V";
      f[33] = "\u007f/\"\u00162\u0001t 3YO\u0019g':\u0010";
      f[34] = "DI\u001f\u0007+\u0012XS\u001d[1\u0006HPVJ5\u000eNU\f\u00078\u0017B\u0015\r@w\u000f^_Va,\u0003cZ\u0016M5\u0002Yy\u0019Z<";
      f[35] = "\n\u0016Xl\u0016r\u0014\u001eB#tn\u0013\u0003";
      f[36] = "\u001aH\u001dK4N\u0006R\u001f\u0017.Z\u0016QT\u0006*R\u0010T\u000eK'K\u001c\u0014\u000f\fhL\u001cT\u001e\n1\u0015\"S\u0014\u0001)L=[\u0014\u0001*^\u0007x\u001b\u0016#";
      f[37] = "xa@fN\u000fd{B:T\u001btx\t+P\u0013r}Sf]\n~=A-]\u000ebaBfQ\u0015sfK-\u00127xwR$Y";
      f[38] = "?\"\u000f)}Q\u0016\u001b\u00133\u007f\r\f\u000f\u000304\u001c\u000b\u001c\u0005ui\u001a\u0010\u001a\t5}Q7\u000b\u0014/s\u0011\u0003U";
      f[39] = "4\u001d|{N:(\u0007~'T.8\u000456S=>A}0];.\u001d~{u\t>\u000eo N*\u0018\u0000u3U(.\u001dz7P*";
      f[40] = "Gm5oK\"Ye/ 62Y";
      f[41] = "\\)Bp2\\@3@,(HP0\u000b=,@V5Qp!YZuC;!]F)@p-FW.I;nd\\?P2%jR/@9/[J";
      f[42] = ">{5\u0007s\u0018\"a7[i\f2b|Jm\u00044g&\u0007h\u0000!e|Ρ";
      f[43] = "qd\u000f\u0001B*m~\r]X>}}FL\\6{x\u001c\u0001Y2nzFî";
      f[44] = "\u0007yx8LZ\u0019qbw\u0004Z\u0003{z0\rAC[a7\u0011Z\u0000}|";
      f[45] = "0\u0012y\u0010z>-\u001cc\u0003\u00073=\u001eF\u0001{;6\u0014zyea)\u001dm\u0001gfkC\u0001\u0015hko\u001b~\u001cn>>r";
      f[46] = "#Y|*e\u001a~\u0011e.\u001c\u000euMGnv<t]`rz\bb!eva\b!Kr\u007fd\u000b\u0019Ms\"\"\u000efDuwsg";
      f[47] = "\u0010o.? UJki;Mԃ 2;6}_F1h(!<";
      f[48] = "MVO%WyK\n\u0018;-;1RI;B1_L\u0018+DCW\f\u00114_-I]\u00012-";
      f[49] = "?&W[=y%0\u0001< }9\b\u0006Z#J(-\u0006G3j4B^C&t\u007f,\u0006B&rE";
      f[50] = "5]`biEh\u0015yf\u0010WbY^2tEb%;1/\u0007tLjf+\u0007\u000f";
      f[51] = "z\u0018'p*\u001bs\u0016r`\u0015˒J\u001d{i|\f.\u0000uso";
      f[52] = ",ia/a\u001ffm: \u001aФ\u0017)p;d\u001flct`k";
      f[53] = "9ig`IS'8wf;P&,nk@|07`uVv6*j\u000f]\u0005?>uaCT/8\u0007eTFa><v_L0Q";
      f[54] = "jt\u000b}~Zg$\t:\u0018˩Vd\u0017?wR<s\u001e:tj";
      f[55] = "\u0012pAt\u0004\u0017\u0016.\u0002,~\u0003A8OJE\u000f\u0013wH#\u0014X\u0017w3";
      f[56] = "w\u0015P@\u0004htFXEu|$\nsG\u001co4\fPQu,v\u0012EN\u001cy(\u001bP*";
      f[57] = "\u000b\u001e?t\u000b_Q\u001axpfħ;\u001e&r\fG@\u001duz\t6";
      f[58] = "\u001cs\u0017d_-I-\u001eq;%_!\tuG#YLM$IzY>Iz\n\"#";
      f[59] = "DV3H|\u0019\u0010\u0000:\u0014\r\u001dN/9^g\u001bN\u0000\u0019Q`\u001cTl8@<DA\u00131Fi\u0015(";
      f[60] = "\u0019\f\n\u007f\u0000u\u0014JEmn.\u0013P\u001e{\u0007\"*^\u001ek\u0003D\u001eX\u0001(\u0001\u007f\rS\u000byn";
      f[61] = "{OO!(\u0003b[\r;N\u0006`[\u0005-2\u0000f6A|<YfDE\"\u007f\u0001\u001c";
      f[62] = "!\u000e\u0013DW#f\n\u001eC8Ҿ\\\u0006EGW:2\u0018\u0014WQH:X\u001dHJ&$\t\rN8";
      f[63] = "\u001b@U|&\n\u0012N\u0000l\u0019ϖ+\u0014\r!x_A\u001d\u0003th";
      f[64] = "`\u00067`((u\r!2Iiu\u001b)t5~b/%s5r~\u001b3\u000f0ve\u001bpe'\u007f`\u0018Hc&\"&\u001d7j wwt";
      f[65] = "\u007f~[p\\q{ \u0018(&c(=o#V\u007fA,F5\u0018lz?M?I\u0003";
      f[66] = "\u0002CJ\u00000\u0003XG\r\u0004]҃2\u0010J\u0002<\u0004\u000e\u001b]\u000f'j";
      f[67] = "J.-'m\\I}3{\u000eb);>r>SV$sx4:";
      f[68] = "c!~W!/|lt]H1e=a\u000e47cP%_:nc\"!\u0001y6\u0019";
      f[69] = ";c?\u0002W{li:X9l4n#Pn;j>z<Wp$}~\\\u0004o8q";
      f[70] = "ws\u0016y1\u0016j}\fjL\u0015pX\u000ey*\u001d{\u0013\u0013v+\nsj\u0007l2\u001d\u0016r\u000eh%\u000fro\u0000r6r";
      f[71] = "\u0016\u007f6:_K\u001fqc*`Ÿ&zj#\t\\Bgd9\u001a";
      f[72] = ";t$z\u0006\u007f2zqj9բ\u000bqxcPholvyC";
      f[73] = "X\u0001@;W^\u001cK@<ii`x1\u001f5\"X\u0001@;W^\u001cK@<";
      f[74] = "\u0016P\u00132\u001c\u000b\u0015\u0003\rn\u007fεu[NgB\u0010\u001fR\u001b8\u0018m\u0019P@<\u0016\u0012\u0010V\u0015m\u007f";
      f[75] = "d\"x7Z$%(xGƙ\u001dd\"x7Z$%(x";
      f[76] = "ljM#_co9S\u007f<Ĭ\u000fa\u0010v\u0001xehE)[\u0005cj\u001e-UzjlK|<";
      f[77] = "\u0011G\u0018\u0003_\n\u001c\u0001W\u00111E\u0015\u0018\u0015\u0007vU|\u0016\u0007\u0011\u000fTG\u0005\f\u001b^;\u0011G\u0018\u0003_\n\u001c\u0001W\u00111";
      f[78] = "%\u001d91Y^,Hfk$[,^\u0017hE_\"m!md]'N8a^4$\u001a.t\u0019E/\u0013>f$";
      f[79] = "%4Wb\u0010\u0003}6Ta*\u0003-/syO\u0001@5\rpE\u001e.+\\`Cl";
      f[80] = "\u001d+#]q_\u0014%vMN\\-~v\u0000\"V\u0010uvP55\u001c&#P-\b\u0017&sGN";
      f[81] = "uh28\u001civj!c\u007fz{i8E\u0016jwdCjGvd|;y\u0016ry\u0004)o\u0004(s?:d\u000ey\u001c";
      f[82] = "iF\u0001\u00053\u0019`\u0013^_N\u0012k\u0018\u0018Y'\u0017l\u000b\t8\"\u001c<G\rG+\u001ai\u0016d";
      f[83] = "w\u0018'a'p~\u0016rq\u0018ǜG\u0016dgu|-\u0005$i)";
      f[84] = "_t\t\u0007\u0000lV!V]}iV7,G\u0011FR-\u0000^\u0010|;-\u0014X\u0005x\u0001{\u0010JM\u0006";
      f[85] = "[$\u0016\be\bRqIR\u0018\rRg,T~\u000eXd3\\~\u000e[v\t5`SR%L\f$\u0012\u0005}s";
      f[86] = "\u0006\n\u0015\f*P^\u000b\u0015\n\u0010QR\t|Sz\u0001\u0000\u000e\u0015\u0002-\u0005\u0000uG\u0002/\u0001D\u001c\u0016U+\u0001?";
      f[87] = ",2\u0004%Hoh~Tix8;say\u0004+7iUox0/?_r\u001c);}E\u0014";
      f[88] = "=d\u0007#Wj>7\u0019\u007f4ǜ^oZv\tq4f\u000f)S\f2dT-]s;b\u0001|4";
      f[89] = ">eCCq'ha\u0019\u0003\u0018x7^\u0010\rr~7q0\u0002uy-\u001d\u0011\u0013)!8b\u0018\u0015|pQ";
      f[90] = ",3aO9\u0000#;.\u000fB_'Iq^:\u0004\"0&T?^";
      f[91] = "\u0011,\u0017/\u001a\u0004K(P+wΥ!\"S>\u001c\u0000HxWy\u0018";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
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

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = f(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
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
               var12 = j(336277575981187L, 0L);
            }
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = f(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = e(var23, var10, var15, var13, var14);
            if (var26 != null) {
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(336277575981187L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = f(var27[var18], var10, var15, var13, var14);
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
               var23 = j(336277575981187L, 0L);
            }
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 220 && var8 != 'I' && var8 != 'U' && var8 != 195) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'r') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'C') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 220) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'I') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'U') {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_C30314" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
