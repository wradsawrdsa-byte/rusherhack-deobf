package org.rusherhack.client.impl;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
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
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_308;
import net.minecraft.class_3532;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.events.game.render.C_2E2A31;
import org.rusherhack.client.impl.events.game.render.C_70260F;
import org.rusherhack.client.impl.render.C_C0A43F;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_B1E7B6 extends ToggleableModule {
   private final BooleanSetting ʞ;
   private final BooleanSetting ǐ;
   private final NumberSetting<Integer> Š;
   public final NumberSetting<Float> Υ;
   private final NumberSetting<Float> Ř;
   private final NumberSetting<Float> Ď;
   private final NumberSetting<Float> ԥ;
   private final NumberSetting<Float> Ƌ;
   private final BooleanSetting ì;
   private final EnumSetting<Enum_E2E4C9> ɪ;
   private final BooleanSetting ș;
   private final BooleanSetting ŕ;
   private final NumberSetting<Integer> ʏ;
   private final BooleanSetting Ļ;
   private final NumberSetting<Float> ς;
   private final NumberSetting<Integer> ӑ;
   private final NumberSetting<Integer> ț;
   private final BooleanSetting Ɇ;
   private final NumberSetting<Float> Ӎ;
   private final BooleanSetting ά;
   private GpuBufferSlice Х;
   private final NumberSetting<Integer> Ƃ;
   private final NumberSetting<Float> ȇ;
   public static Module_B1E7B6 Ŗ;
   private final BooleanSetting ǘ;
   private final NumberSetting<Float> ք;
   private final C_C0A43F ӌ;
   private final NumberSetting<Float> ʅ;
   private final GpuBuffer G;
   private final NumberSetting<Float> ʟ;
   private final BooleanSetting Ҍ;
   private final NumberSetting<Float> Ċ;
   private final NumberSetting<Integer> ǯ;
   private final BooleanSetting ӹ;
   private final BooleanSetting ɖ;
   private final NumberSetting<Float> Қ;
   private final BooleanSetting ç;
   private final BooleanSetting ť;
   private final NumberSetting<Integer> Ђ;
   private final BooleanSetting Ȍ;
   private final NumberSetting<Integer> ϩ;
   private final BooleanSetting թ;
   private final BooleanSetting Δ;
   private final BooleanSetting ҋ;
   private final ColorSetting Ǎ;
   private static final long a = C_D10D50.a(6104825335666629480L, 8335602874755177653L, MethodHandles.lookup().lookupClass()).a(21542500339176L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[206];
   private static final String[] k = new String[206];

   @Subscribe
   private void š(C_70260F param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_B1E7B6.a J
      // 003: ldc2_w 5030763403942
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -3547317872143530331
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 6
      // 016: aload 1
      // 017: ldc2_w -3544809562344705699
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: invokevirtual org/rusherhack/client/impl/events/game/render/C_70260F.ī ()Lnet/minecraft/class_1306;
      // 020: ldc2_w -3542055799127014066
      // 023: lload 2
      // 024: pop2
      // 025: pop2
      // 026: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 029: ldc2_w -3547899360393587848
      // 02c: lload 2
      // 02d: pop2
      // 02e: pop2
      // 02f: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 032: ldc2_w -3548268728491134771
      // 035: lload 2
      // 036: pop2
      // 037: pop2
      // 038: invokevirtual net/minecraft/class_11890.method_6068 ()Lnet/minecraft/class_1306;
      // 03b: ldc2_w -3533356291464224960
      // 03e: lload 2
      // 03f: pop2
      // 040: pop2
      // 041: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 044: ifeq 060
      // 047: ldc2_w -3530855307530612980
      // 04a: lload 2
      // 04b: pop2
      // 04c: pop2
      // 04d: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 050: goto 069
      // 053: ldc2_w -3534158156549038581
      // 056: lload 2
      // 057: pop2
      // 058: pop2
      // 059: checkcast java/lang/Throwable
      // 05c: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 05f: athrow
      // 060: ldc2_w -3546119994871106109
      // 063: lload 2
      // 064: pop2
      // 065: pop2
      // 066: getstatic net/minecraft/class_1268.field_5810 Lnet/minecraft/class_1268;
      // 069: astore 5
      // 06b: ldc2_w -3542055799127014066
      // 06e: lload 2
      // 06f: pop2
      // 070: pop2
      // 071: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 074: ldc2_w -3547899360393587848
      // 077: lload 2
      // 078: pop2
      // 079: pop2
      // 07a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 07d: aload 5
      // 07f: ldc2_w -3548122774551709307
      // 082: lload 2
      // 083: pop2
      // 084: pop2
      // 085: checkcast net/minecraft/class_1268
      // 088: invokevirtual net/minecraft/class_1309.method_5998 (Lnet/minecraft/class_1268;)Lnet/minecraft/class_1799;
      // 08b: pop
      // 08c: aload 1
      // 08d: ldc2_w -3531923245343434810
      // 090: lload 2
      // 091: pop2
      // 092: pop2
      // 093: invokevirtual org/rusherhack/client/impl/events/game/render/C_70260F.պ ()Lnet/minecraft/class_4587;
      // 096: astore 0
      // 097: aload 6
      // 099: ldc2_w -3531699336701594829
      // 09c: lload 2
      // 09d: pop2
      // 09e: pop2
      // 09f: getfield org/rusherhack/client/impl/Module_B1E7B6.ç Lorg/rusherhack/core/setting/BooleanSetting;
      // 0a2: ldc2_w -3545838387670017468
      // 0a5: lload 2
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0ab: checkcast java/lang/Boolean
      // 0ae: ldc2_w -3532724774477876045
      // 0b1: lload 2
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0b7: aload 4
      // 0b9: ifnull 11e
      // 0bc: ifne 102
      // 0bf: goto 0cf
      // 0c2: ldc2_w -3534158156549038581
      // 0c5: lload 2
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: checkcast java/lang/Throwable
      // 0cb: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ce: athrow
      // 0cf: aload 1
      // 0d0: ldc2_w -3548608892344521032
      // 0d3: lload 2
      // 0d4: pop2
      // 0d5: pop2
      // 0d6: invokevirtual org/rusherhack/client/impl/events/game/render/C_70260F.ū ()Z
      // 0d9: aload 4
      // 0db: ifnull 11e
      // 0de: goto 0ee
      // 0e1: ldc2_w -3534158156549038581
      // 0e4: lload 2
      // 0e5: pop2
      // 0e6: pop2
      // 0e7: checkcast java/lang/Throwable
      // 0ea: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ed: athrow
      // 0ee: ifeq 102
      // 0f1: goto 101
      // 0f4: ldc2_w -3534158156549038581
      // 0f7: lload 2
      // 0f8: pop2
      // 0f9: pop2
      // 0fa: checkcast java/lang/Throwable
      // 0fd: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 100: athrow
      // 101: return
      // 102: aload 1
      // 103: ldc2_w -3544809562344705699
      // 106: lload 2
      // 107: pop2
      // 108: pop2
      // 109: invokevirtual org/rusherhack/client/impl/events/game/render/C_70260F.ī ()Lnet/minecraft/class_1306;
      // 10c: ldc2_w -3544711118053212292
      // 10f: lload 2
      // 110: pop2
      // 111: pop2
      // 112: getstatic net/minecraft/class_1306.field_6182 Lnet/minecraft/class_1306;
      // 115: ldc2_w -3533356291464224960
      // 118: lload 2
      // 119: pop2
      // 11a: pop2
      // 11b: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 11e: aload 4
      // 120: ifnull 512
      // 123: ifeq 4f6
      // 126: goto 136
      // 129: ldc2_w -3534158156549038581
      // 12c: lload 2
      // 12d: pop2
      // 12e: pop2
      // 12f: checkcast java/lang/Throwable
      // 132: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 135: athrow
      // 136: aload 6
      // 138: ldc2_w -3533052410375125613
      // 13b: lload 2
      // 13c: pop2
      // 13d: pop2
      // 13e: getfield org/rusherhack/client/impl/Module_B1E7B6.Ҍ Lorg/rusherhack/core/setting/BooleanSetting;
      // 141: ldc2_w -3545838387670017468
      // 144: lload 2
      // 145: pop2
      // 146: pop2
      // 147: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 14a: checkcast java/lang/Boolean
      // 14d: ldc2_w -3532724774477876045
      // 150: lload 2
      // 151: pop2
      // 152: pop2
      // 153: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 156: aload 4
      // 158: ifnull 19f
      // 15b: goto 16b
      // 15e: ldc2_w -3534158156549038581
      // 161: lload 2
      // 162: pop2
      // 163: pop2
      // 164: checkcast java/lang/Throwable
      // 167: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 16a: athrow
      // 16b: ifne 17f
      // 16e: goto 17e
      // 171: ldc2_w -3534158156549038581
      // 174: lload 2
      // 175: pop2
      // 176: pop2
      // 177: checkcast java/lang/Throwable
      // 17a: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 17d: athrow
      // 17e: return
      // 17f: aload 6
      // 181: ldc2_w -3532101187639439678
      // 184: lload 2
      // 185: pop2
      // 186: pop2
      // 187: getfield org/rusherhack/client/impl/Module_B1E7B6.ӹ Lorg/rusherhack/core/setting/BooleanSetting;
      // 18a: ldc2_w -3545838387670017468
      // 18d: lload 2
      // 18e: pop2
      // 18f: pop2
      // 190: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 193: checkcast java/lang/Boolean
      // 196: ldc2_w -3532724774477876045
      // 199: lload 2
      // 19a: pop2
      // 19b: pop2
      // 19c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 19f: aload 4
      // 1a1: ifnull 36d
      // 1a4: ifeq 34d
      // 1a7: goto 1b7
      // 1aa: ldc2_w -3534158156549038581
      // 1ad: lload 2
      // 1ae: pop2
      // 1af: pop2
      // 1b0: checkcast java/lang/Throwable
      // 1b3: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1b6: athrow
      // 1b7: aload 6
      // 1b9: ldc2_w -3548381026304493120
      // 1bc: lload 2
      // 1bd: pop2
      // 1be: pop2
      // 1bf: getfield org/rusherhack/client/impl/Module_B1E7B6.ŕ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1c2: ldc2_w -3545838387670017468
      // 1c5: lload 2
      // 1c6: pop2
      // 1c7: pop2
      // 1c8: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1cb: checkcast java/lang/Boolean
      // 1ce: ldc2_w -3532724774477876045
      // 1d1: lload 2
      // 1d2: pop2
      // 1d3: pop2
      // 1d4: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1d7: aload 4
      // 1d9: ifnull 22a
      // 1dc: goto 1ec
      // 1df: ldc2_w -3534158156549038581
      // 1e2: lload 2
      // 1e3: pop2
      // 1e4: pop2
      // 1e5: checkcast java/lang/Throwable
      // 1e8: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1eb: athrow
      // 1ec: ifne 2d3
      // 1ef: goto 1ff
      // 1f2: ldc2_w -3534158156549038581
      // 1f5: lload 2
      // 1f6: pop2
      // 1f7: pop2
      // 1f8: checkcast java/lang/Throwable
      // 1fb: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1fe: athrow
      // 1ff: ldc2_w -3542055799127014066
      // 202: lload 2
      // 203: pop2
      // 204: pop2
      // 205: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 208: ldc2_w -3547899360393587848
      // 20b: lload 2
      // 20c: pop2
      // 20d: pop2
      // 20e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 211: ldc2_w -3548441007551791020
      // 214: lload 2
      // 215: pop2
      // 216: pop2
      // 217: invokevirtual net/minecraft/class_746.method_6115 ()Z
      // 21a: goto 22a
      // 21d: ldc2_w -3534158156549038581
      // 220: lload 2
      // 221: pop2
      // 222: pop2
      // 223: checkcast java/lang/Throwable
      // 226: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 229: athrow
      // 22a: aload 4
      // 22c: ifnull 26d
      // 22f: ifeq 2d3
      // 232: goto 242
      // 235: ldc2_w -3534158156549038581
      // 238: lload 2
      // 239: pop2
      // 23a: pop2
      // 23b: checkcast java/lang/Throwable
      // 23e: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 241: athrow
      // 242: ldc2_w -3542055799127014066
      // 245: lload 2
      // 246: pop2
      // 247: pop2
      // 248: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 24b: ldc2_w -3547899360393587848
      // 24e: lload 2
      // 24f: pop2
      // 250: pop2
      // 251: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 254: ldc2_w -3547740565157062980
      // 257: lload 2
      // 258: pop2
      // 259: pop2
      // 25a: invokevirtual net/minecraft/class_1309.method_6048 ()I
      // 25d: goto 26d
      // 260: ldc2_w -3534158156549038581
      // 263: lload 2
      // 264: pop2
      // 265: pop2
      // 266: checkcast java/lang/Throwable
      // 269: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 26c: athrow
      // 26d: aload 4
      // 26f: ifnull 2bb
      // 272: ifle 2d3
      // 275: goto 285
      // 278: ldc2_w -3534158156549038581
      // 27b: lload 2
      // 27c: pop2
      // 27d: pop2
      // 27e: checkcast java/lang/Throwable
      // 281: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 284: athrow
      // 285: ldc2_w -3542055799127014066
      // 288: lload 2
      // 289: pop2
      // 28a: pop2
      // 28b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 28e: ldc2_w -3547899360393587848
      // 291: lload 2
      // 292: pop2
      // 293: pop2
      // 294: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 297: ldc2_w -3547701130807017547
      // 29a: lload 2
      // 29b: pop2
      // 29c: pop2
      // 29d: invokevirtual net/minecraft/class_746.method_6058 ()Lnet/minecraft/class_1268;
      // 2a0: aload 5
      // 2a2: ldc2_w -3544901683880603656
      // 2a5: lload 2
      // 2a6: pop2
      // 2a7: pop2
      // 2a8: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 2ab: goto 2bb
      // 2ae: ldc2_w -3534158156549038581
      // 2b1: lload 2
      // 2b2: pop2
      // 2b3: pop2
      // 2b4: checkcast java/lang/Throwable
      // 2b7: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2ba: athrow
      // 2bb: aload 4
      // 2bd: ifnull 36d
      // 2c0: ifne 34d
      // 2c3: goto 2d3
      // 2c6: ldc2_w -3534158156549038581
      // 2c9: lload 2
      // 2ca: pop2
      // 2cb: pop2
      // 2cc: checkcast java/lang/Throwable
      // 2cf: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2d2: athrow
      // 2d3: aload 0
      // 2d4: aload 6
      // 2d6: ldc2_w -3541854616593010838
      // 2d9: lload 2
      // 2da: pop2
      // 2db: pop2
      // 2dc: getfield org/rusherhack/client/impl/Module_B1E7B6.Ď Lorg/rusherhack/core/setting/NumberSetting;
      // 2df: ldc2_w -3545838387670017468
      // 2e2: lload 2
      // 2e3: pop2
      // 2e4: pop2
      // 2e5: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2e8: checkcast java/lang/Float
      // 2eb: ldc2_w -3545139024106499794
      // 2ee: lload 2
      // 2ef: pop2
      // 2f0: pop2
      // 2f1: invokevirtual java/lang/Float.floatValue ()F
      // 2f4: aload 6
      // 2f6: ldc2_w -3541885489381691127
      // 2f9: lload 2
      // 2fa: pop2
      // 2fb: pop2
      // 2fc: getfield org/rusherhack/client/impl/Module_B1E7B6.ք Lorg/rusherhack/core/setting/NumberSetting;
      // 2ff: ldc2_w -3545838387670017468
      // 302: lload 2
      // 303: pop2
      // 304: pop2
      // 305: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 308: checkcast java/lang/Float
      // 30b: ldc2_w -3545139024106499794
      // 30e: lload 2
      // 30f: pop2
      // 310: pop2
      // 311: invokevirtual java/lang/Float.floatValue ()F
      // 314: aload 6
      // 316: ldc2_w -3546763495201177880
      // 319: lload 2
      // 31a: pop2
      // 31b: pop2
      // 31c: getfield org/rusherhack/client/impl/Module_B1E7B6.Қ Lorg/rusherhack/core/setting/NumberSetting;
      // 31f: ldc2_w -3545838387670017468
      // 322: lload 2
      // 323: pop2
      // 324: pop2
      // 325: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 328: checkcast java/lang/Float
      // 32b: ldc2_w -3545139024106499794
      // 32e: lload 2
      // 32f: pop2
      // 330: pop2
      // 331: invokevirtual java/lang/Float.floatValue ()F
      // 334: ldc2_w -3531450315189317719
      // 337: lload 2
      // 338: pop2
      // 339: pop2
      // 33a: invokevirtual net/minecraft/class_4587.method_46416 (FFF)V
      // 33d: goto 34d
      // 340: ldc2_w -3534158156549038581
      // 343: lload 2
      // 344: pop2
      // 345: pop2
      // 346: checkcast java/lang/Throwable
      // 349: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 34c: athrow
      // 34d: aload 6
      // 34f: ldc2_w -3531611433003520097
      // 352: lload 2
      // 353: pop2
      // 354: pop2
      // 355: getfield org/rusherhack/client/impl/Module_B1E7B6.ș Lorg/rusherhack/core/setting/BooleanSetting;
      // 358: ldc2_w -3545838387670017468
      // 35b: lload 2
      // 35c: pop2
      // 35d: pop2
      // 35e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 361: checkcast java/lang/Boolean
      // 364: ldc2_w -3532724774477876045
      // 367: lload 2
      // 368: pop2
      // 369: pop2
      // 36a: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 36d: aload 4
      // 36f: ifnull 41f
      // 372: ifeq 3ff
      // 375: goto 385
      // 378: ldc2_w -3534158156549038581
      // 37b: lload 2
      // 37c: pop2
      // 37d: pop2
      // 37e: checkcast java/lang/Throwable
      // 381: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 384: athrow
      // 385: aload 0
      // 386: aload 6
      // 388: ldc2_w -3546303220368612352
      // 38b: lload 2
      // 38c: pop2
      // 38d: pop2
      // 38e: getfield org/rusherhack/client/impl/Module_B1E7B6.Ċ Lorg/rusherhack/core/setting/NumberSetting;
      // 391: ldc2_w -3545838387670017468
      // 394: lload 2
      // 395: pop2
      // 396: pop2
      // 397: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 39a: checkcast java/lang/Float
      // 39d: ldc2_w -3545139024106499794
      // 3a0: lload 2
      // 3a1: pop2
      // 3a2: pop2
      // 3a3: invokevirtual java/lang/Float.floatValue ()F
      // 3a6: aload 6
      // 3a8: ldc2_w -3545449826430777998
      // 3ab: lload 2
      // 3ac: pop2
      // 3ad: pop2
      // 3ae: getfield org/rusherhack/client/impl/Module_B1E7B6.ʟ Lorg/rusherhack/core/setting/NumberSetting;
      // 3b1: ldc2_w -3545838387670017468
      // 3b4: lload 2
      // 3b5: pop2
      // 3b6: pop2
      // 3b7: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3ba: checkcast java/lang/Float
      // 3bd: ldc2_w -3545139024106499794
      // 3c0: lload 2
      // 3c1: pop2
      // 3c2: pop2
      // 3c3: invokevirtual java/lang/Float.floatValue ()F
      // 3c6: aload 6
      // 3c8: ldc2_w -3544337496511565160
      // 3cb: lload 2
      // 3cc: pop2
      // 3cd: pop2
      // 3ce: getfield org/rusherhack/client/impl/Module_B1E7B6.Ƌ Lorg/rusherhack/core/setting/NumberSetting;
      // 3d1: ldc2_w -3545838387670017468
      // 3d4: lload 2
      // 3d5: pop2
      // 3d6: pop2
      // 3d7: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3da: checkcast java/lang/Float
      // 3dd: ldc2_w -3545139024106499794
      // 3e0: lload 2
      // 3e1: pop2
      // 3e2: pop2
      // 3e3: invokevirtual java/lang/Float.floatValue ()F
      // 3e6: ldc2_w -3545577064474897498
      // 3e9: lload 2
      // 3ea: pop2
      // 3eb: pop2
      // 3ec: invokevirtual net/minecraft/class_4587.method_22905 (FFF)V
      // 3ef: goto 3ff
      // 3f2: ldc2_w -3534158156549038581
      // 3f5: lload 2
      // 3f6: pop2
      // 3f7: pop2
      // 3f8: checkcast java/lang/Throwable
      // 3fb: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3fe: athrow
      // 3ff: aload 6
      // 401: ldc2_w -3533791885804706959
      // 404: lload 2
      // 405: pop2
      // 406: pop2
      // 407: getfield org/rusherhack/client/impl/Module_B1E7B6.Ȍ Lorg/rusherhack/core/setting/BooleanSetting;
      // 40a: ldc2_w -3545838387670017468
      // 40d: lload 2
      // 40e: pop2
      // 40f: pop2
      // 410: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 413: checkcast java/lang/Boolean
      // 416: ldc2_w -3532724774477876045
      // 419: lload 2
      // 41a: pop2
      // 41b: pop2
      // 41c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 41f: ifeq 8ec
      // 422: aload 0
      // 423: ldc2_w -3535239961533106728
      // 426: lload 2
      // 427: pop2
      // 428: pop2
      // 429: getstatic net/minecraft/class_7833.field_40714 Lnet/minecraft/class_7833;
      // 42c: aload 6
      // 42e: ldc2_w -3546216785380476327
      // 431: lload 2
      // 432: pop2
      // 433: pop2
      // 434: getfield org/rusherhack/client/impl/Module_B1E7B6.ϩ Lorg/rusherhack/core/setting/NumberSetting;
      // 437: ldc2_w -3545838387670017468
      // 43a: lload 2
      // 43b: pop2
      // 43c: pop2
      // 43d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 440: checkcast java/lang/Integer
      // 443: ldc2_w -3548758794614465922
      // 446: lload 2
      // 447: pop2
      // 448: pop2
      // 449: invokevirtual java/lang/Integer.intValue ()I
      // 44c: i2f
      // 44d: ldc2_w -3541324513920070809
      // 450: lload 2
      // 451: pop2
      // 452: pop2
      // 453: invokeinterface net/minecraft/class_7833.rotationDegrees (F)Lorg/joml/Quaternionf; 2
      // 458: ldc2_w -3546652792655284800
      // 45b: lload 2
      // 45c: pop2
      // 45d: pop2
      // 45e: checkcast org/joml/Quaternionfc
      // 461: invokevirtual net/minecraft/class_4587.method_22907 (Lorg/joml/Quaternionfc;)V
      // 464: aload 0
      // 465: ldc2_w -3547170262524541973
      // 468: lload 2
      // 469: pop2
      // 46a: pop2
      // 46b: getstatic net/minecraft/class_7833.field_40716 Lnet/minecraft/class_7833;
      // 46e: aload 6
      // 470: ldc2_w -3535102928786292574
      // 473: lload 2
      // 474: pop2
      // 475: pop2
      // 476: getfield org/rusherhack/client/impl/Module_B1E7B6.Ƃ Lorg/rusherhack/core/setting/NumberSetting;
      // 479: ldc2_w -3545838387670017468
      // 47c: lload 2
      // 47d: pop2
      // 47e: pop2
      // 47f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 482: checkcast java/lang/Integer
      // 485: ldc2_w -3548758794614465922
      // 488: lload 2
      // 489: pop2
      // 48a: pop2
      // 48b: invokevirtual java/lang/Integer.intValue ()I
      // 48e: i2f
      // 48f: ldc2_w -3541324513920070809
      // 492: lload 2
      // 493: pop2
      // 494: pop2
      // 495: invokeinterface net/minecraft/class_7833.rotationDegrees (F)Lorg/joml/Quaternionf; 2
      // 49a: ldc2_w -3546652792655284800
      // 49d: lload 2
      // 49e: pop2
      // 49f: pop2
      // 4a0: checkcast org/joml/Quaternionfc
      // 4a3: invokevirtual net/minecraft/class_4587.method_22907 (Lorg/joml/Quaternionfc;)V
      // 4a6: aload 0
      // 4a7: ldc2_w -3534240638453805948
      // 4aa: lload 2
      // 4ab: pop2
      // 4ac: pop2
      // 4ad: getstatic net/minecraft/class_7833.field_40718 Lnet/minecraft/class_7833;
      // 4b0: aload 6
      // 4b2: ldc2_w -3531554235176985419
      // 4b5: lload 2
      // 4b6: pop2
      // 4b7: pop2
      // 4b8: getfield org/rusherhack/client/impl/Module_B1E7B6.ǯ Lorg/rusherhack/core/setting/NumberSetting;
      // 4bb: ldc2_w -3545838387670017468
      // 4be: lload 2
      // 4bf: pop2
      // 4c0: pop2
      // 4c1: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4c4: checkcast java/lang/Integer
      // 4c7: ldc2_w -3548758794614465922
      // 4ca: lload 2
      // 4cb: pop2
      // 4cc: pop2
      // 4cd: invokevirtual java/lang/Integer.intValue ()I
      // 4d0: i2f
      // 4d1: ldc2_w -3541324513920070809
      // 4d4: lload 2
      // 4d5: pop2
      // 4d6: pop2
      // 4d7: invokeinterface net/minecraft/class_7833.rotationDegrees (F)Lorg/joml/Quaternionf; 2
      // 4dc: ldc2_w -3546652792655284800
      // 4df: lload 2
      // 4e0: pop2
      // 4e1: pop2
      // 4e2: checkcast org/joml/Quaternionfc
      // 4e5: invokevirtual net/minecraft/class_4587.method_22907 (Lorg/joml/Quaternionfc;)V
      // 4e8: return
      // 4e9: ldc2_w -3534158156549038581
      // 4ec: lload 2
      // 4ed: pop2
      // 4ee: pop2
      // 4ef: checkcast java/lang/Throwable
      // 4f2: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4f5: athrow
      // 4f6: aload 1
      // 4f7: ldc2_w -3544809562344705699
      // 4fa: lload 2
      // 4fb: pop2
      // 4fc: pop2
      // 4fd: invokevirtual org/rusherhack/client/impl/events/game/render/C_70260F.ī ()Lnet/minecraft/class_1306;
      // 500: ldc2_w -3533335495728358486
      // 503: lload 2
      // 504: pop2
      // 505: pop2
      // 506: getstatic net/minecraft/class_1306.field_6183 Lnet/minecraft/class_1306;
      // 509: ldc2_w -3533356291464224960
      // 50c: lload 2
      // 50d: pop2
      // 50e: pop2
      // 50f: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 512: aload 4
      // 514: ifnull 55a
      // 517: ifeq 8ec
      // 51a: goto 52a
      // 51d: ldc2_w -3534158156549038581
      // 520: lload 2
      // 521: pop2
      // 522: pop2
      // 523: checkcast java/lang/Throwable
      // 526: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 529: athrow
      // 52a: aload 6
      // 52c: ldc2_w -3541065331207920579
      // 52f: lload 2
      // 530: pop2
      // 531: pop2
      // 532: getfield org/rusherhack/client/impl/Module_B1E7B6.Δ Lorg/rusherhack/core/setting/BooleanSetting;
      // 535: ldc2_w -3545838387670017468
      // 538: lload 2
      // 539: pop2
      // 53a: pop2
      // 53b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 53e: checkcast java/lang/Boolean
      // 541: ldc2_w -3532724774477876045
      // 544: lload 2
      // 545: pop2
      // 546: pop2
      // 547: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 54a: goto 55a
      // 54d: ldc2_w -3534158156549038581
      // 550: lload 2
      // 551: pop2
      // 552: pop2
      // 553: checkcast java/lang/Throwable
      // 556: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 559: athrow
      // 55a: aload 4
      // 55c: ifnull 593
      // 55f: ifne 573
      // 562: goto 572
      // 565: ldc2_w -3534158156549038581
      // 568: lload 2
      // 569: pop2
      // 56a: pop2
      // 56b: checkcast java/lang/Throwable
      // 56e: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 571: athrow
      // 572: return
      // 573: aload 6
      // 575: ldc2_w -3544580401537183223
      // 578: lload 2
      // 579: pop2
      // 57a: pop2
      // 57b: getfield org/rusherhack/client/impl/Module_B1E7B6.ά Lorg/rusherhack/core/setting/BooleanSetting;
      // 57e: ldc2_w -3545838387670017468
      // 581: lload 2
      // 582: pop2
      // 583: pop2
      // 584: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 587: checkcast java/lang/Boolean
      // 58a: ldc2_w -3532724774477876045
      // 58d: lload 2
      // 58e: pop2
      // 58f: pop2
      // 590: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 593: aload 4
      // 595: ifnull 761
      // 598: ifeq 741
      // 59b: goto 5ab
      // 59e: ldc2_w -3534158156549038581
      // 5a1: lload 2
      // 5a2: pop2
      // 5a3: pop2
      // 5a4: checkcast java/lang/Throwable
      // 5a7: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 5aa: athrow
      // 5ab: aload 6
      // 5ad: ldc2_w -3532584447649105773
      // 5b0: lload 2
      // 5b1: pop2
      // 5b2: pop2
      // 5b3: getfield org/rusherhack/client/impl/Module_B1E7B6.ť Lorg/rusherhack/core/setting/BooleanSetting;
      // 5b6: ldc2_w -3545838387670017468
      // 5b9: lload 2
      // 5ba: pop2
      // 5bb: pop2
      // 5bc: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 5bf: checkcast java/lang/Boolean
      // 5c2: ldc2_w -3532724774477876045
      // 5c5: lload 2
      // 5c6: pop2
      // 5c7: pop2
      // 5c8: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 5cb: aload 4
      // 5cd: ifnull 61e
      // 5d0: goto 5e0
      // 5d3: ldc2_w -3534158156549038581
      // 5d6: lload 2
      // 5d7: pop2
      // 5d8: pop2
      // 5d9: checkcast java/lang/Throwable
      // 5dc: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 5df: athrow
      // 5e0: ifne 6c7
      // 5e3: goto 5f3
      // 5e6: ldc2_w -3534158156549038581
      // 5e9: lload 2
      // 5ea: pop2
      // 5eb: pop2
      // 5ec: checkcast java/lang/Throwable
      // 5ef: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 5f2: athrow
      // 5f3: ldc2_w -3542055799127014066
      // 5f6: lload 2
      // 5f7: pop2
      // 5f8: pop2
      // 5f9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 5fc: ldc2_w -3547899360393587848
      // 5ff: lload 2
      // 600: pop2
      // 601: pop2
      // 602: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 605: ldc2_w -3548441007551791020
      // 608: lload 2
      // 609: pop2
      // 60a: pop2
      // 60b: invokevirtual net/minecraft/class_746.method_6115 ()Z
      // 60e: goto 61e
      // 611: ldc2_w -3534158156549038581
      // 614: lload 2
      // 615: pop2
      // 616: pop2
      // 617: checkcast java/lang/Throwable
      // 61a: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 61d: athrow
      // 61e: aload 4
      // 620: ifnull 661
      // 623: ifeq 6c7
      // 626: goto 636
      // 629: ldc2_w -3534158156549038581
      // 62c: lload 2
      // 62d: pop2
      // 62e: pop2
      // 62f: checkcast java/lang/Throwable
      // 632: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 635: athrow
      // 636: ldc2_w -3542055799127014066
      // 639: lload 2
      // 63a: pop2
      // 63b: pop2
      // 63c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 63f: ldc2_w -3547899360393587848
      // 642: lload 2
      // 643: pop2
      // 644: pop2
      // 645: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 648: ldc2_w -3547740565157062980
      // 64b: lload 2
      // 64c: pop2
      // 64d: pop2
      // 64e: invokevirtual net/minecraft/class_1309.method_6048 ()I
      // 651: goto 661
      // 654: ldc2_w -3534158156549038581
      // 657: lload 2
      // 658: pop2
      // 659: pop2
      // 65a: checkcast java/lang/Throwable
      // 65d: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 660: athrow
      // 661: aload 4
      // 663: ifnull 6af
      // 666: ifle 6c7
      // 669: goto 679
      // 66c: ldc2_w -3534158156549038581
      // 66f: lload 2
      // 670: pop2
      // 671: pop2
      // 672: checkcast java/lang/Throwable
      // 675: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 678: athrow
      // 679: ldc2_w -3542055799127014066
      // 67c: lload 2
      // 67d: pop2
      // 67e: pop2
      // 67f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 682: ldc2_w -3547899360393587848
      // 685: lload 2
      // 686: pop2
      // 687: pop2
      // 688: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 68b: ldc2_w -3547701130807017547
      // 68e: lload 2
      // 68f: pop2
      // 690: pop2
      // 691: invokevirtual net/minecraft/class_746.method_6058 ()Lnet/minecraft/class_1268;
      // 694: aload 5
      // 696: ldc2_w -3544901683880603656
      // 699: lload 2
      // 69a: pop2
      // 69b: pop2
      // 69c: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 69f: goto 6af
      // 6a2: ldc2_w -3534158156549038581
      // 6a5: lload 2
      // 6a6: pop2
      // 6a7: pop2
      // 6a8: checkcast java/lang/Throwable
      // 6ab: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 6ae: athrow
      // 6af: aload 4
      // 6b1: ifnull 761
      // 6b4: ifne 741
      // 6b7: goto 6c7
      // 6ba: ldc2_w -3534158156549038581
      // 6bd: lload 2
      // 6be: pop2
      // 6bf: pop2
      // 6c0: checkcast java/lang/Throwable
      // 6c3: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 6c6: athrow
      // 6c7: aload 0
      // 6c8: aload 6
      // 6ca: ldc2_w -3545477615620949005
      // 6cd: lload 2
      // 6ce: pop2
      // 6cf: pop2
      // 6d0: getfield org/rusherhack/client/impl/Module_B1E7B6.ς Lorg/rusherhack/core/setting/NumberSetting;
      // 6d3: ldc2_w -3545838387670017468
      // 6d6: lload 2
      // 6d7: pop2
      // 6d8: pop2
      // 6d9: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 6dc: checkcast java/lang/Float
      // 6df: ldc2_w -3545139024106499794
      // 6e2: lload 2
      // 6e3: pop2
      // 6e4: pop2
      // 6e5: invokevirtual java/lang/Float.floatValue ()F
      // 6e8: aload 6
      // 6ea: ldc2_w -3531101625546152963
      // 6ed: lload 2
      // 6ee: pop2
      // 6ef: pop2
      // 6f0: getfield org/rusherhack/client/impl/Module_B1E7B6.ʅ Lorg/rusherhack/core/setting/NumberSetting;
      // 6f3: ldc2_w -3545838387670017468
      // 6f6: lload 2
      // 6f7: pop2
      // 6f8: pop2
      // 6f9: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 6fc: checkcast java/lang/Float
      // 6ff: ldc2_w -3545139024106499794
      // 702: lload 2
      // 703: pop2
      // 704: pop2
      // 705: invokevirtual java/lang/Float.floatValue ()F
      // 708: aload 6
      // 70a: ldc2_w -3545692037761167947
      // 70d: lload 2
      // 70e: pop2
      // 70f: pop2
      // 710: getfield org/rusherhack/client/impl/Module_B1E7B6.Ř Lorg/rusherhack/core/setting/NumberSetting;
      // 713: ldc2_w -3545838387670017468
      // 716: lload 2
      // 717: pop2
      // 718: pop2
      // 719: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 71c: checkcast java/lang/Float
      // 71f: ldc2_w -3545139024106499794
      // 722: lload 2
      // 723: pop2
      // 724: pop2
      // 725: invokevirtual java/lang/Float.floatValue ()F
      // 728: ldc2_w -3531450315189317719
      // 72b: lload 2
      // 72c: pop2
      // 72d: pop2
      // 72e: invokevirtual net/minecraft/class_4587.method_46416 (FFF)V
      // 731: goto 741
      // 734: ldc2_w -3534158156549038581
      // 737: lload 2
      // 738: pop2
      // 739: pop2
      // 73a: checkcast java/lang/Throwable
      // 73d: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 740: athrow
      // 741: aload 6
      // 743: ldc2_w -3541251051848194298
      // 746: lload 2
      // 747: pop2
      // 748: pop2
      // 749: getfield org/rusherhack/client/impl/Module_B1E7B6.թ Lorg/rusherhack/core/setting/BooleanSetting;
      // 74c: ldc2_w -3545838387670017468
      // 74f: lload 2
      // 750: pop2
      // 751: pop2
      // 752: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 755: checkcast java/lang/Boolean
      // 758: ldc2_w -3532724774477876045
      // 75b: lload 2
      // 75c: pop2
      // 75d: pop2
      // 75e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 761: aload 4
      // 763: ifnull 813
      // 766: ifeq 7f3
      // 769: goto 779
      // 76c: ldc2_w -3534158156549038581
      // 76f: lload 2
      // 770: pop2
      // 771: pop2
      // 772: checkcast java/lang/Throwable
      // 775: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 778: athrow
      // 779: aload 0
      // 77a: aload 6
      // 77c: ldc2_w -3531468224323380385
      // 77f: lload 2
      // 780: pop2
      // 781: pop2
      // 782: getfield org/rusherhack/client/impl/Module_B1E7B6.Ӎ Lorg/rusherhack/core/setting/NumberSetting;
      // 785: ldc2_w -3545838387670017468
      // 788: lload 2
      // 789: pop2
      // 78a: pop2
      // 78b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 78e: checkcast java/lang/Float
      // 791: ldc2_w -3545139024106499794
      // 794: lload 2
      // 795: pop2
      // 796: pop2
      // 797: invokevirtual java/lang/Float.floatValue ()F
      // 79a: aload 6
      // 79c: ldc2_w -3540964334136130369
      // 79f: lload 2
      // 7a0: pop2
      // 7a1: pop2
      // 7a2: getfield org/rusherhack/client/impl/Module_B1E7B6.ԥ Lorg/rusherhack/core/setting/NumberSetting;
      // 7a5: ldc2_w -3545838387670017468
      // 7a8: lload 2
      // 7a9: pop2
      // 7aa: pop2
      // 7ab: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 7ae: checkcast java/lang/Float
      // 7b1: ldc2_w -3545139024106499794
      // 7b4: lload 2
      // 7b5: pop2
      // 7b6: pop2
      // 7b7: invokevirtual java/lang/Float.floatValue ()F
      // 7ba: aload 6
      // 7bc: ldc2_w -3546324000927783328
      // 7bf: lload 2
      // 7c0: pop2
      // 7c1: pop2
      // 7c2: getfield org/rusherhack/client/impl/Module_B1E7B6.ȇ Lorg/rusherhack/core/setting/NumberSetting;
      // 7c5: ldc2_w -3545838387670017468
      // 7c8: lload 2
      // 7c9: pop2
      // 7ca: pop2
      // 7cb: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 7ce: checkcast java/lang/Float
      // 7d1: ldc2_w -3545139024106499794
      // 7d4: lload 2
      // 7d5: pop2
      // 7d6: pop2
      // 7d7: invokevirtual java/lang/Float.floatValue ()F
      // 7da: ldc2_w -3545577064474897498
      // 7dd: lload 2
      // 7de: pop2
      // 7df: pop2
      // 7e0: invokevirtual net/minecraft/class_4587.method_22905 (FFF)V
      // 7e3: goto 7f3
      // 7e6: ldc2_w -3534158156549038581
      // 7e9: lload 2
      // 7ea: pop2
      // 7eb: pop2
      // 7ec: checkcast java/lang/Throwable
      // 7ef: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 7f2: athrow
      // 7f3: aload 6
      // 7f5: ldc2_w -3532047623024793322
      // 7f8: lload 2
      // 7f9: pop2
      // 7fa: pop2
      // 7fb: getfield org/rusherhack/client/impl/Module_B1E7B6.ɖ Lorg/rusherhack/core/setting/BooleanSetting;
      // 7fe: ldc2_w -3545838387670017468
      // 801: lload 2
      // 802: pop2
      // 803: pop2
      // 804: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 807: checkcast java/lang/Boolean
      // 80a: ldc2_w -3532724774477876045
      // 80d: lload 2
      // 80e: pop2
      // 80f: pop2
      // 810: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 813: ifeq 8ec
      // 816: aload 0
      // 817: ldc2_w -3535239961533106728
      // 81a: lload 2
      // 81b: pop2
      // 81c: pop2
      // 81d: getstatic net/minecraft/class_7833.field_40714 Lnet/minecraft/class_7833;
      // 820: aload 6
      // 822: ldc2_w -3547117470410463604
      // 825: lload 2
      // 826: pop2
      // 827: pop2
      // 828: getfield org/rusherhack/client/impl/Module_B1E7B6.ț Lorg/rusherhack/core/setting/NumberSetting;
      // 82b: ldc2_w -3545838387670017468
      // 82e: lload 2
      // 82f: pop2
      // 830: pop2
      // 831: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 834: checkcast java/lang/Integer
      // 837: ldc2_w -3548758794614465922
      // 83a: lload 2
      // 83b: pop2
      // 83c: pop2
      // 83d: invokevirtual java/lang/Integer.intValue ()I
      // 840: i2f
      // 841: ldc2_w -3541324513920070809
      // 844: lload 2
      // 845: pop2
      // 846: pop2
      // 847: invokeinterface net/minecraft/class_7833.rotationDegrees (F)Lorg/joml/Quaternionf; 2
      // 84c: ldc2_w -3546652792655284800
      // 84f: lload 2
      // 850: pop2
      // 851: pop2
      // 852: checkcast org/joml/Quaternionfc
      // 855: invokevirtual net/minecraft/class_4587.method_22907 (Lorg/joml/Quaternionfc;)V
      // 858: aload 0
      // 859: ldc2_w -3547170262524541973
      // 85c: lload 2
      // 85d: pop2
      // 85e: pop2
      // 85f: getstatic net/minecraft/class_7833.field_40716 Lnet/minecraft/class_7833;
      // 862: aload 6
      // 864: ldc2_w -3534065670105210913
      // 867: lload 2
      // 868: pop2
      // 869: pop2
      // 86a: getfield org/rusherhack/client/impl/Module_B1E7B6.Š Lorg/rusherhack/core/setting/NumberSetting;
      // 86d: ldc2_w -3545838387670017468
      // 870: lload 2
      // 871: pop2
      // 872: pop2
      // 873: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 876: checkcast java/lang/Integer
      // 879: ldc2_w -3548758794614465922
      // 87c: lload 2
      // 87d: pop2
      // 87e: pop2
      // 87f: invokevirtual java/lang/Integer.intValue ()I
      // 882: i2f
      // 883: ldc2_w -3541324513920070809
      // 886: lload 2
      // 887: pop2
      // 888: pop2
      // 889: invokeinterface net/minecraft/class_7833.rotationDegrees (F)Lorg/joml/Quaternionf; 2
      // 88e: ldc2_w -3546652792655284800
      // 891: lload 2
      // 892: pop2
      // 893: pop2
      // 894: checkcast org/joml/Quaternionfc
      // 897: invokevirtual net/minecraft/class_4587.method_22907 (Lorg/joml/Quaternionfc;)V
      // 89a: aload 0
      // 89b: ldc2_w -3534240638453805948
      // 89e: lload 2
      // 89f: pop2
      // 8a0: pop2
      // 8a1: getstatic net/minecraft/class_7833.field_40718 Lnet/minecraft/class_7833;
      // 8a4: aload 6
      // 8a6: ldc2_w -3541100623449259378
      // 8a9: lload 2
      // 8aa: pop2
      // 8ab: pop2
      // 8ac: getfield org/rusherhack/client/impl/Module_B1E7B6.Ђ Lorg/rusherhack/core/setting/NumberSetting;
      // 8af: ldc2_w -3545838387670017468
      // 8b2: lload 2
      // 8b3: pop2
      // 8b4: pop2
      // 8b5: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 8b8: checkcast java/lang/Integer
      // 8bb: ldc2_w -3548758794614465922
      // 8be: lload 2
      // 8bf: pop2
      // 8c0: pop2
      // 8c1: invokevirtual java/lang/Integer.intValue ()I
      // 8c4: i2f
      // 8c5: ldc2_w -3541324513920070809
      // 8c8: lload 2
      // 8c9: pop2
      // 8ca: pop2
      // 8cb: invokeinterface net/minecraft/class_7833.rotationDegrees (F)Lorg/joml/Quaternionf; 2
      // 8d0: ldc2_w -3546652792655284800
      // 8d3: lload 2
      // 8d4: pop2
      // 8d5: pop2
      // 8d6: checkcast org/joml/Quaternionfc
      // 8d9: invokevirtual net/minecraft/class_4587.method_22907 (Lorg/joml/Quaternionfc;)V
      // 8dc: goto 8ec
      // 8df: ldc2_w -3534158156549038581
      // 8e2: lload 2
      // 8e3: pop2
      // 8e4: pop2
      // 8e5: checkcast java/lang/Throwable
      // 8e8: invokestatic org/rusherhack/client/impl/Module_B1E7B6.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 8eb: athrow
      // 8ec: return
   }

   public Module_B1E7B6() {
      long var1 = a ^ 57247049524895L;
      Module_B1E7B6 var4 = this;
      int var10003 = 18459;
      long var10004 = 1511535266510856285L ^ var1;
      short var54 = 4568;
      long var10005 = 7832368404323842445L ^ var1;
      var10005 = 8286556356736938646L;
      super("ViewModel", "Modify your viewmodel", ModuleCategory.RENDER);
      short var103 = 27442;
      long var10006 = 5644030910916871023L ^ var1;
      var10006 = 8285113162419838405L;
      String var104 = BlockReference.$("Shader");
      short var117 = 2980;
      long var10007 = 7546699359439201264L ^ var1;
      var10007 = 8272502923714308667L;
      String var118 = Notification.$("Use outline shader from ESP module");
      int var166 = 2 & 5;
      boolean var10009 = true;
      long var10008 = 8270435291399845741L;
      this.ʞ = new BooleanSetting(var104, var118, Boolean.valueOf((boolean)var166));
      short var55 = 7751;
      var10005 = 3035967344470373921L ^ var1;
      var10005 = 8285113162419838405L;
      String var56 = BlockReference.$("Color");
      short var107 = 22196;
      var10006 = 2836786103570202344L ^ var1;
      var10006 = 8272502923714308667L;
      String var108 = Notification.$("Color of the shader");
      var10006 = 8271051629831722040L;
      ColorSetting var10002 = new ColorSetting(var56, var108, Color.RED);
      var10003 = 3 ^ 3;
      boolean var109 = true;
      var10004 = 8269420528375105273L;
      var10002 = var10002.setAlphaAllowed((boolean)var10003);
      var10003 = 3 & 4;
      boolean var110 = true;
      var10004 = 8271319148985210822L;
      var10002 = var10002.setThemeSync((boolean)var10003);
      var10003 = 4 ^ 5;
      int var111 = 4 ^ 5;
      var10004 = 8282763273747272916L;
      this.Ǎ = var10002.setRainbow((boolean)var10003);
      int var48 = 15191;
      var10004 = 3733575726579356431L ^ var1;
      var10004 = 8285113162419838405L;
      String var49 = BlockReference.$("RainbowGradient");
      int var62 = 3 >> 1;
      int var122 = 3 >> 1;
      var10005 = 8270435291399845741L;
      BooleanSetting var10001 = new BooleanSetting(var49, Boolean.valueOf((boolean)var62));
      var10002 = e<"Í">(this, 8284126273905963060L, var1);
      var10004 = 8285489431308566300L;
      BooleanSupplier var27 = var10002::isRainbow;
      long var50 = 8284812655646881274L;
      this.ҋ = var10001.setVisibility(var27);
      long var10000 = 8285591642206714524L;
      Ͱ.Շ();
      int var10043 = 13044;
      long var10044 = 688337548678961811L ^ var1;
      var10044 = 8272502923714308667L;
      String var453 = Notification.$("Fill");
      short var467 = 17898;
      long var10045 = 5571611429834976688L ^ var1;
      var10045 = 8285113162419838405L;
      String var468 = BlockReference.$("Fill the inside of the object");
      int var480 = 4 ^ 5;
      int var10047 = 4 ^ 5;
      long var10046 = 8270435291399845741L;
      this.ǘ = new BooleanSetting(var453, var468, Boolean.valueOf((boolean)var480));
      var10043 = (short)26660;
      var10044 = 4547925807062433914L ^ var1;
      var10044 = 8272502923714308667L;
      short var471 = 16690;
      var10045 = 5394567241186011511L ^ var1;
      var10045 = 8285113162419838405L;
      String var472 = BlockReference.$("How the inside of the object should be filled");
      var10045 = 8272226023805420479L;
      this.ɪ = new EnumSetting<>("Filling", var472, Ё.FLAT);
      int var10042 = 14821;
      long var455 = 6686982465266291124L ^ var1;
      long var456 = 8272502923714308667L;
      var10043 = d<"d">(24659, 2681031740699426669L ^ var1);
      boolean var484 = true;
      var10044 = 8282999648153807793L;
      Integer var458 = var10043;
      int var474 = 3 ^ 3;
      boolean var489 = true;
      var10045 = 8282999648153807793L;
      Integer var475 = var474;
      int var486 = d<"d">(23976, 2505428425839772305L ^ var1);
      boolean var491 = true;
      var10046 = 8282999648153807793L;
      this.ʏ = new NumberSetting<>("Opacity", var458, var475, var486);
      int var10041 = 10703;
      long var444 = 7070927380231225730L ^ var1;
      long var445 = 8285113162419838405L;
      String var436 = BlockReference.$("Outline");
      var10042 = (short)2027;
      long var459 = 4196453122693640111L ^ var1;
      long var460 = 8272502923714308667L;
      String var447 = Notification.$("Outline the object");
      int var461 = 2 ^ 3;
      int var487 = 2 ^ 3;
      var10044 = 8270435291399845741L;
      this.ì = new BooleanSetting(var436, var447, Boolean.valueOf((boolean)var461));
      short var10040 = 17099;
      long var437 = 4945166478237428357L ^ var1;
      long var438 = 8285113162419838405L;
      String var427 = BlockReference.$("Width");
      int var462 = 1;
      long var448 = 8282999648153807793L;
      Integer var439 = 3;
      var10042 = 3 & 5;
      int var477 = 3 & 5;
      long var463 = 8282999648153807793L;
      Integer var450 = var10042;
      var462 = d<"d">(19368, 4141412985323787415L ^ var1);
      boolean var488 = true;
      var10044 = 8282999648153807793L;
      this.ӑ = new NumberSetting<>(var427, var439, var450, var462);
      int var10039 = 6771;
      long var428 = 5234947351065506355L ^ var1;
      long var429 = 8272502923714308667L;
      String var420 = Notification.$("Fade");
      var10040 = 31861;
      long var440 = 8999212831533388850L ^ var1;
      long var441 = 8285113162419838405L;
      String var431 = BlockReference.$("Fade the outline");
      var10041 = 4 ^ 5;
      var462 = 4 ^ 5;
      long var451 = 8270435291399845741L;
      this.Ļ = new BooleanSetting(var420, var431, Boolean.valueOf((boolean)var10041));
      int var10038 = 18414;
      long var421 = 3094708511847018428L ^ var1;
      long var422 = 8272502923714308667L;
      String var411 = Notification.$("FOV");
      long var432 = 8272878494946271068L;
      Float var423 = 75.0F;
      long var443 = 8272878494946271068L;
      Float var433 = 10.0F;
      long var452 = 8272878494946271068L;
      NumberSetting var10036 = new NumberSetting<>(var411, var423, var433, 150.0F);
      long var412 = 8270109215435607708L;
      this.Υ = var10036.incremental(1.0);
      int var10037 = 4827;
      long var413 = 2178146779710372482L ^ var1;
      long var414 = 8285113162419838405L;
      String var402 = BlockReference.$("Hands");
      var10038 = 5 >> 3;
      int var434 = 1;
      long var424 = 8270435291399845741L;
      this.ç = new BooleanSetting(var402, Boolean.valueOf((boolean)var10038));
      short var393 = 976;
      long var403 = 8217350653172657043L ^ var1;
      long var404 = 8272502923714308667L;
      String var394 = Notification.$("Sway");
      var10037 = (short)26970;
      long var416 = 2564613821199368460L ^ var1;
      long var417 = 8285113162419838405L;
      String var406 = BlockReference.$("Toggle vanilla motion sway");
      var10038 = 2 ^ 3;
      var434 = 2 ^ 3;
      long var425 = 8270435291399845741L;
      this.ǐ = new BooleanSetting(var394, var406, Boolean.valueOf((boolean)var10038));
      int var10035 = 23076;
      long var395 = 3414317902778331712L ^ var1;
      long var396 = 8272502923714308667L;
      String var386 = Notification.$("Shadow");
      short var397 = 8343;
      long var407 = 6242990262147025092L ^ var1;
      long var408 = 8285113162419838405L;
      String var398 = BlockReference.$("Toggle vanilla shadow");
      var10037 = 5 >> 2;
      var10039 = 5 >> 2;
      long var419 = 8270435291399845741L;
      this.Ɇ = new BooleanSetting(var386, var398, Boolean.valueOf((boolean)var10037));
      int var10034 = 27524;
      long var387 = 2246907597808550854L ^ var1;
      long var388 = 8272502923714308667L;
      String var378 = Notification.$("Left");
      var10035 = 2 ^ 3;
      var10037 = 2 ^ 3;
      long var399 = 8270435291399845741L;
      this.Ҍ = new BooleanSetting(var378, Boolean.valueOf((boolean)var10035));
      short var10033 = 20182;
      long var379 = 7913090266971727501L ^ var1;
      long var380 = 8285113162419838405L;
      String var371 = BlockReference.$("Scale");
      var10034 = 4 ^ 5;
      int var400 = 4 ^ 5;
      long var390 = 8270435291399845741L;
      this.ș = new BooleanSetting(var371, Boolean.valueOf((boolean)var10034));
      long var372 = 8272502923714308667L;
      String var10032 = Notification.$("{");
      long var382 = 8272878494946271068L;
      Float var373 = 1.0F;
      long var391 = 8272878494946271068L;
      Float var383 = 0.0F;
      long var401 = 8272878494946271068L;
      NumberSetting var10030 = new NumberSetting<>(var10032, var373, var383, 2.0F);
      long var362 = 8270109215435607708L;
      this.Ċ = var10030.incremental(0.1);
      long var363 = 8285113162419838405L;
      String var10031 = BlockReference.$("7");
      long var374 = 8272878494946271068L;
      Float var364 = 1.0F;
      long var384 = 8272878494946271068L;
      Float var375 = 0.0F;
      long var392 = 8272878494946271068L;
      NumberSetting var10029 = new NumberSetting<>(var10031, var364, var375, 2.0F);
      long var352 = 8270109215435607708L;
      this.ʟ = var10029.incremental(0.1);
      long var353 = 8272502923714308667L;
      String var339 = Notification.$("y");
      long var365 = 8272878494946271068L;
      Float var354 = 1.0F;
      long var376 = 8272878494946271068L;
      Float var366 = 0.0F;
      long var385 = 8272878494946271068L;
      NumberSetting var10028 = new NumberSetting<>(var339, var354, var366, 2.0F);
      long var340 = 8270109215435607708L;
      this.Ƌ = var10028.incremental(0.1);
      short var328 = 15944;
      long var341 = 3439525278063498776L ^ var1;
      long var342 = 8285113162419838405L;
      String var329 = BlockReference.$("Rotate");
      int var343 = 3 & 5;
      int var367 = 3 & 5;
      long var355 = 8270435291399845741L;
      this.Ȍ = new BooleanSetting(var329, Boolean.valueOf((boolean)var343));
      long var330 = 8272502923714308667L;
      String var320 = Notification.$("{");
      int var331 = 5 >> 3;
      boolean var356 = true;
      long var344 = 8282999648153807793L;
      Integer var332 = var331;
      int var345 = 3 ^ 3;
      boolean var368 = true;
      long var357 = 8282999648153807793L;
      Integer var346 = var345;
      int var358 = d<"d">(21381, 5707781795787869368L ^ var1);
      boolean var377 = true;
      long var369 = 8282999648153807793L;
      this.ϩ = new NumberSetting<>(var320, var332, var346, var358);
      long var321 = 8285113162419838405L;
      String var10027 = BlockReference.$("7");
      int var322 = 3 & 4;
      boolean var347 = true;
      long var333 = 8282999648153807793L;
      Integer var323 = var322;
      int var334 = 2 & 5;
      boolean var359 = true;
      long var348 = 8282999648153807793L;
      Integer var335 = var334;
      int var349 = d<"d">(3332, 4123162152128205375L ^ var1);
      boolean var370 = true;
      long var360 = 8282999648153807793L;
      this.Ƃ = new NumberSetting<>(var10027, var323, var335, var349);
      long var314 = 8272502923714308667L;
      String var10026 = Notification.$("y");
      int var315 = 2 & 5;
      boolean var336 = true;
      long var324 = 8282999648153807793L;
      Integer var316 = var315;
      int var325 = 3 >> 2;
      boolean var350 = true;
      long var337 = 8282999648153807793L;
      Integer var326 = var325;
      int var338 = d<"d">(3332, 4123162152128205375L ^ var1);
      boolean var361 = true;
      long var351 = 8282999648153807793L;
      this.ǯ = new NumberSetting<>(var10026, var316, var326, var338);
      int var10025 = 7186;
      long var308 = 3616475464350479443L ^ var1;
      long var309 = 8285113162419838405L;
      String var300 = BlockReference.$("Offset");
      int var310 = 3 & 5;
      int var327 = 3 & 5;
      long var317 = 8270435291399845741L;
      this.ӹ = new BooleanSetting(var300, Boolean.valueOf((boolean)var310));
      short var10024 = 12685;
      long var301 = 9198536995693500890L ^ var1;
      long var302 = 8272502923714308667L;
      String var294 = Notification.$("WhileEating");
      var10025 = 3 >> 2;
      boolean var318 = true;
      long var311 = 8270435291399845741L;
      this.ŕ = new BooleanSetting(var294, Boolean.valueOf((boolean)var10025));
      long var295 = 8285113162419838405L;
      String var10023 = BlockReference.$("6");
      long var304 = 8272878494946271068L;
      Float var296 = 0.0F;
      long var312 = 8272878494946271068L;
      Float var305 = -3.0F;
      long var319 = 8272878494946271068L;
      NumberSetting var10021 = new NumberSetting<>(var10023, var296, var305, 3.0F);
      long var288 = 8270109215435607708L;
      this.Ď = var10021.incremental(0.1);
      long var289 = 8272502923714308667L;
      String var10022 = Notification.$("z");
      long var297 = 8272878494946271068L;
      Float var290 = 0.0F;
      long var306 = 8272878494946271068L;
      Float var298 = -3.0F;
      long var313 = 8272878494946271068L;
      NumberSetting var10020 = new NumberSetting<>(var10022, var290, var298, 3.0F);
      long var282 = 8270109215435607708L;
      this.ք = var10020.incremental(0.1);
      long var283 = 8285113162419838405L;
      String var274 = BlockReference.$("4");
      long var291 = 8272878494946271068L;
      Float var284 = 0.0F;
      long var299 = 8272878494946271068L;
      Float var292 = -3.0F;
      long var307 = 8272878494946271068L;
      NumberSetting var10019 = new NumberSetting<>(var274, var284, var292, 3.0F);
      long var275 = 8270109215435607708L;
      this.Қ = var10019.incremental(0.1);
      short var266 = 3787;
      long var276 = 8388897016775878292L ^ var1;
      long var277 = 8272502923714308667L;
      int var278 = 2 ^ 3;
      int var293 = 2 ^ 3;
      long var285 = 8270435291399845741L;
      this.Δ = new BooleanSetting("Right", Boolean.valueOf((boolean)var278));
      short var258 = 25652;
      long var267 = 7231093707547397243L ^ var1;
      long var268 = 8285113162419838405L;
      String var259 = BlockReference.$("Scale");
      int var269 = 3 >> 1;
      int var286 = 3 >> 1;
      long var279 = 8270435291399845741L;
      this.թ = new BooleanSetting(var259, Boolean.valueOf((boolean)var269));
      long var260 = 8272502923714308667L;
      String var10018 = Notification.$("{");
      long var270 = 8272878494946271068L;
      Float var261 = 1.0F;
      long var280 = 8272878494946271068L;
      Float var271 = 0.0F;
      long var287 = 8272878494946271068L;
      NumberSetting var10016 = new NumberSetting<>(var10018, var261, var271, 2.0F);
      long var249 = 8270109215435607708L;
      this.Ӎ = var10016.incremental(0.1);
      long var250 = 8285113162419838405L;
      String var10017 = BlockReference.$("7");
      long var262 = 8272878494946271068L;
      Float var251 = 1.0F;
      long var272 = 8272878494946271068L;
      Float var263 = 0.0F;
      long var281 = 8272878494946271068L;
      NumberSetting var10015 = new NumberSetting<>(var10017, var251, var263, 2.0F);
      long var239 = 8270109215435607708L;
      this.ԥ = var10015.incremental(0.1);
      long var240 = 8272502923714308667L;
      String var226 = Notification.$("y");
      long var252 = 8272878494946271068L;
      Float var241 = 1.0F;
      long var264 = 8272878494946271068L;
      Float var253 = 0.0F;
      long var273 = 8272878494946271068L;
      NumberSetting var10014 = new NumberSetting<>(var226, var241, var253, 2.0F);
      long var227 = 8270109215435607708L;
      this.ȇ = var10014.incremental(0.1);
      short var215 = 16925;
      long var228 = 3595181380518046295L ^ var1;
      long var229 = 8285113162419838405L;
      String var216 = BlockReference.$("Rotate");
      int var230 = 2 ^ 3;
      int var254 = 2 ^ 3;
      long var242 = 8270435291399845741L;
      this.ɖ = new BooleanSetting(var216, Boolean.valueOf((boolean)var230));
      long var217 = 8272502923714308667L;
      String var207 = Notification.$("{");
      int var218 = 3 ^ 3;
      boolean var243 = true;
      long var231 = 8282999648153807793L;
      Integer var219 = var218;
      int var232 = 3 & 4;
      boolean var255 = true;
      long var244 = 8282999648153807793L;
      Integer var233 = var232;
      int var245 = d<"d">(3332, 4123162152128205375L ^ var1);
      boolean var265 = true;
      long var256 = 8282999648153807793L;
      this.ț = new NumberSetting<>(var207, var219, var233, var245);
      long var208 = 8285113162419838405L;
      String var10013 = BlockReference.$("7");
      int var209 = 2 & 5;
      boolean var234 = true;
      long var220 = 8282999648153807793L;
      Integer var210 = var209;
      int var221 = 2 & 5;
      boolean var246 = true;
      long var235 = 8282999648153807793L;
      Integer var222 = var221;
      int var236 = d<"d">(3332, 4123162152128205375L ^ var1);
      boolean var257 = true;
      long var247 = 8282999648153807793L;
      this.Š = new NumberSetting<>(var10013, var210, var222, var236);
      long var201 = 8272502923714308667L;
      String var10012 = Notification.$("y");
      int var202 = 3 >> 2;
      boolean var223 = true;
      long var211 = 8282999648153807793L;
      Integer var203 = var202;
      int var212 = 5 >> 3;
      boolean var237 = true;
      long var224 = 8282999648153807793L;
      Integer var213 = var212;
      int var225 = d<"d">(3332, 4123162152128205375L ^ var1);
      boolean var248 = true;
      long var238 = 8282999648153807793L;
      this.Ђ = new NumberSetting<>(var10012, var203, var213, var225);
      int var10011 = 29126;
      long var195 = 994698471495162250L ^ var1;
      long var196 = 8285113162419838405L;
      String var187 = BlockReference.$("Offset");
      int var197 = 4 ^ 5;
      int var214 = 4 ^ 5;
      long var204 = 8270435291399845741L;
      this.ά = new BooleanSetting(var187, Boolean.valueOf((boolean)var197));
      short var10010 = 29618;
      long var188 = 7229930655305587706L ^ var1;
      long var189 = 8272502923714308667L;
      String var181 = Notification.$("WhileEating");
      var10011 = 2 & 5;
      boolean var205 = true;
      long var198 = 8270435291399845741L;
      this.ť = new BooleanSetting(var181, Boolean.valueOf((boolean)var10011));
      long var182 = 8285113162419838405L;
      String var175 = BlockReference.$("6");
      long var191 = 8272878494946271068L;
      Float var183 = 0.0F;
      long var199 = 8272878494946271068L;
      Float var192 = -3.0F;
      long var206 = 8272878494946271068L;
      NumberSetting var167 = new NumberSetting<>(var175, var183, var192, 3.0F);
      long var176 = 8270109215435607708L;
      this.ς = var167.incremental(0.1);
      long var177 = 8272502923714308667L;
      String var170 = Notification.$("z");
      long var184 = 8272878494946271068L;
      Float var178 = 0.0F;
      long var193 = 8272878494946271068L;
      Float var185 = -3.0F;
      long var200 = 8272878494946271068L;
      NumberSetting var123 = new NumberSetting<>(var170, var178, var185, 3.0F);
      var10008 = 8270109215435607708L;
      this.ʅ = var123.incremental(0.1);
      var10008 = 8285113162419838405L;
      String var168 = BlockReference.$("4");
      long var179 = 8272878494946271068L;
      Float var173 = 0.0F;
      long var186 = 8272878494946271068L;
      Float var180 = -3.0F;
      long var194 = 8272878494946271068L;
      NumberSetting var113 = new NumberSetting<>(var168, var173, var180, 3.0F);
      var10007 = 8270109215435607708L;
      this.Ř = var113.incremental(0.1);
      int var174 = 3 >> 1;
      this.ӌ = new C_C0A43F((boolean)(3 >> 1));
      e<"J">(this, 8271468840322910660L, var1);
      var10001 = e<"Í">(this, 8286523628299646412L, var1);
      boolean var64 = true;
      Setting[] var28 = new Setting[2];
      boolean var65 = true;
      int var66 = 2 & 5;
      boolean var124 = true;
      var28[var66] = e<"Í">(this, 8271614990803712450L, var1);
      int var125 = 3 >> 1;
      var28[3 >> 1] = e<"Í">(this, 8272951435872234568L, var1);
      e<"c">(var10001, var28, 8269680605197671592L, var1);
      var10001 = e<"Í">(this, 8284404678435292928L, var1);
      boolean var67 = true;
      Setting[] var29 = new Setting[2];
      boolean var68 = true;
      int var69 = 3 >> 2;
      boolean var126 = true;
      var29[var69] = e<"Í">(this, 8282443020118230218L, var1);
      int var127 = 4 ^ 5;
      var29[4 ^ 5] = e<"Í">(this, 8272454777582590786L, var1);
      e<"c">(var10001, var29, 8269680605197671592L, var1);
      var10001 = e<"Í">(this, 8286419341458559203L, var1);
      boolean var70 = true;
      Setting[] var30 = new Setting[4];
      boolean var71 = true;
      int var72 = 3 >> 2;
      boolean var128 = true;
      var30[var72] = e<"Í">(this, 8284126273905963060L, var1);
      int var129 = 3 & 5;
      var30[3 & 5] = e<"Í">(this, 8283059047267399971L, var1);
      boolean var130 = true;
      var30[2] = e<"Í">(this, 8286523628299646412L, var1);
      boolean var131 = true;
      var30[3] = e<"Í">(this, 8284404678435292928L, var1);
      e<"c">(var10001, var30, 8269680605197671592L, var1);
      var10001 = e<"Í">(this, 8268928936886434218L, var1);
      boolean var73 = true;
      Setting[] var31 = new Setting[3];
      boolean var74 = true;
      int var75 = 5 >> 3;
      boolean var132 = true;
      var31[var75] = e<"Í">(this, 8269737699390084006L, var1);
      int var133 = 3 >> 1;
      var31[3 >> 1] = e<"Í">(this, 8272060846543429448L, var1);
      boolean var134 = true;
      var31[2] = e<"Í">(this, 8269246823836988155L, var1);
      e<"c">(var10001, var31, 8269680605197671592L, var1);
      var10001 = e<"Í">(this, 8269737699390084006L, var1);
      boolean var76 = true;
      Setting[] var32 = new Setting[3];
      boolean var77 = true;
      int var78 = 3 ^ 3;
      boolean var135 = true;
      var32[var78] = e<"Í">(this, 8282173045658507321L, var1);
      int var136 = 4 ^ 5;
      var32[4 ^ 5] = e<"Í">(this, 8283589389465893195L, var1);
      boolean var137 = true;
      var32[2] = e<"Í">(this, 8284032112584298145L, var1);
      e<"c">(var10001, var32, 8269680605197671592L, var1);
      var10001 = e<"Í">(this, 8272060846543429448L, var1);
      boolean var79 = true;
      Setting[] var33 = new Setting[3];
      boolean var80 = true;
      int var81 = 2 & 5;
      boolean var138 = true;
      var33[var81] = e<"Í">(this, 8282258377150482016L, var1);
      int var139 = 2 ^ 3;
      var33[2 ^ 3] = e<"Í">(this, 8271417198397930651L, var1);
      boolean var140 = true;
      var33[2] = e<"Í">(this, 8269830068972249228L, var1);
      e<"c">(var10001, var33, 8269680605197671592L, var1);
      var10001 = e<"Í">(this, 8269246823836988155L, var1);
      boolean var82 = true;
      Setting[] var34 = new Setting[4];
      boolean var83 = true;
      int var84 = 5 >> 3;
      boolean var141 = true;
      var34[var84] = e<"Í">(this, 8284563663762933241L, var1);
      int var142 = 3 >> 1;
      var34[3 >> 1] = e<"Í">(this, 8278176309523632979L, var1);
      boolean var143 = true;
      var34[2] = e<"Í">(this, 8278039883635461424L, var1);
      boolean var144 = true;
      var34[3] = e<"Í">(this, 8286181203462406865L, var1);
      e<"c">(var10001, var34, 8269680605197671592L, var1);
      var10001 = e<"Í">(this, 8278367443269064708L, var1);
      boolean var85 = true;
      Setting[] var35 = new Setting[3];
      boolean var86 = true;
      int var87 = 3 >> 2;
      boolean var145 = true;
      var35[var87] = e<"Í">(this, 8278674316880288575L, var1);
      int var146 = 2 ^ 3;
      var35[2 ^ 3] = e<"Í">(this, 8269336676804367663L, var1);
      boolean var147 = true;
      var35[2] = e<"Í">(this, 8283859572402171440L, var1);
      e<"c">(var10001, var35, 8269680605197671592L, var1);
      var10001 = e<"Í">(this, 8278674316880288575L, var1);
      boolean var88 = true;
      Setting[] var36 = new Setting[3];
      boolean var89 = true;
      int var90 = 5 >> 3;
      boolean var148 = true;
      var36[var90] = e<"Í">(this, 8269880912417695590L, var1);
      int var149 = 3 >> 1;
      var36[3 >> 1] = e<"Í">(this, 8278398080000047238L, var1);
      boolean var150 = true;
      var36[2] = e<"Í">(this, 8282644868112669273L, var1);
      e<"c">(var10001, var36, 8269680605197671592L, var1);
      var10001 = e<"Í">(this, 8269336676804367663L, var1);
      boolean var91 = true;
      Setting[] var37 = new Setting[3];
      boolean var92 = true;
      int var93 = 3 ^ 3;
      boolean var151 = true;
      var37[var93] = e<"Í">(this, 8286390182216374965L, var1);
      int var152 = 2 ^ 3;
      var37[2 ^ 3] = e<"Í">(this, 8272348891209884646L, var1);
      boolean var153 = true;
      var37[2] = e<"Í">(this, 8278261790823169719L, var1);
      e<"c">(var10001, var37, 8269680605197671592L, var1);
      var10001 = e<"Í">(this, 8283859572402171440L, var1);
      boolean var94 = true;
      Setting[] var38 = new Setting[4];
      boolean var95 = true;
      int var96 = 3 >> 2;
      boolean var154 = true;
      var38[var96] = e<"Í">(this, 8268764680426521770L, var1);
      int var155 = 3 & 5;
      var38[3 & 5] = e<"Í">(this, 8282927199707776970L, var1);
      boolean var156 = true;
      var38[2] = e<"Í">(this, 8270351934801895364L, var1);
      boolean var157 = true;
      var38[3] = e<"Í">(this, 8282712777382965644L, var1);
      e<"c">(var10001, var38, 8269680605197671592L, var1);
      int var39 = d<"d">(11893, 4247107790479126857L ^ var1);
      boolean var97 = true;
      Setting[] var40 = new Setting[var39];
      boolean var98 = true;
      int var99 = 3 >> 2;
      boolean var158 = true;
      var40[var99] = e<"Í">(this, 8286419341458559203L, var1);
      int var159 = 4 ^ 5;
      var40[4 ^ 5] = e<"Í">(this, 8284954697939934378L, var1);
      boolean var160 = true;
      var40[2] = e<"Í">(this, 8270247916992171786L, var1);
      boolean var161 = true;
      var40[3] = e<"Í">(this, 8269238288829900429L, var1);
      boolean var162 = true;
      var40[4] = e<"Í">(this, 8277699359927261969L, var1);
      boolean var163 = true;
      var40[5] = e<"Í">(this, 8268928936886434218L, var1);
      int var100 = d<"d">(11473, 7065696234805425131L ^ var1);
      boolean var164 = true;
      var40[var100] = e<"Í">(this, 8278367443269064708L, var1);
      e<"c">(this, var40, 8270872201356945557L, var1);
      long var19 = 8269137058830837965L;
      int var20 = class_308.field_60022;
      long var41 = 8272623219670520494L;
      GpuDevice var42 = RenderSystem.getDevice();
      long var51 = 8283679442050140942L;
      int var43 = var42.getUniformOffsetAlignment();
      long var52 = 8283245109687966788L;
      int var6 = class_3532.method_28139(var20, var43);

      try {
         long var21 = 8272623219670520494L;
         GpuDevice var22 = RenderSystem.getDevice();
         Supplier var44 = () -> {
            long var0 = a ^ 57134832629054L;
            short var10000x = 19641;
            long var10001x = 8924450132298987347L ^ var0;
            var10001x = 7015382677278199396L;
            return "RH ViewModel Lighting UBO";
         };
         var48 = d<"d">(9394, 4702716003144629130L ^ var1);
         boolean var114 = true;
         var10004 = (long)var6;
         var10005 = 8278569896476604250L;
         var4.G = var22.createBuffer(var44, var48, (long)((Supplier)var10004));
         var10000 = 8270648420721979589L;
         if (Setting.ԉ()) {
            long var23 = 8284687861911076798L;
            Ͱ.ϵ("kDaj1b");
         }
      } catch (class_151 var5) {
         throw e<"þ">(var5, 8272291601939227186L, var1);
      }
   }

   @Subscribe(
      stage = Stage.ALL
   )
   private void о(C_2E2A31 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_B1E7B6.a J
      // 003: ldc2_w 117200076477315
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 5179151889464102784
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Ͱ.Շ ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: ldc2_w 5177906425677337595
      // 01a: lload 2
      // 01b: invokedynamic Ý (JJ)[I bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: aload 0
      // 021: ldc2_w 5178008966957966178
      // 024: lload 2
      // 025: invokedynamic c (Ljava/lang/Object;JJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: ldc2_w 5177662467794508505
      // 02d: lload 2
      // 02e: pop2
      // 02f: pop2
      // 030: invokevirtual java/lang/Enum.ordinal ()I
      // 033: iaload
      // 034: lookupswitch 1604 2 1 28 2 1446
      // 050: aload 1
      // 051: goto 05e
      // 054: ldc2_w 5175000894666233646
      // 057: lload 2
      // 058: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: athrow
      // 05e: bipush 0
      // 05f: ifne 5d7
      // 062: ldc2_w 5180011465967429119
      // 065: lload 2
      // 066: invokedynamic Í (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: ldc2_w 5183582429323760481
      // 06e: lload 2
      // 06f: pop2
      // 070: pop2
      // 071: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 074: checkcast java/lang/Boolean
      // 077: ldc2_w 5178105534413716886
      // 07a: lload 2
      // 07b: pop2
      // 07c: pop2
      // 07d: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 080: aload 4
      // 082: ifnull 2b2
      // 085: goto 092
      // 088: ldc2_w 5175000894666233646
      // 08b: lload 2
      // 08c: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: athrow
      // 092: ifeq 293
      // 095: goto 0a2
      // 098: ldc2_w 5175000894666233646
      // 09b: lload 2
      // 09c: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: athrow
      // 0a2: aload 1
      // 0a3: dup
      // 0a4: ldc2_w 5182004717484925397
      // 0a7: lload 2
      // 0a8: invokedynamic Í (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/render/C_C0A43F; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: swap
      // 0ae: ldc2_w 5180260871964606672
      // 0b1: lload 2
      // 0b2: invokedynamic Í (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: ldc2_w 5183582429323760481
      // 0ba: lload 2
      // 0bb: pop2
      // 0bc: pop2
      // 0bd: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0c0: checkcast java/lang/Boolean
      // 0c3: ldc2_w 5178105534413716886
      // 0c6: lload 2
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0cc: aload 1
      // 0cd: ldc2_w 5175537539739081044
      // 0d0: lload 2
      // 0d1: invokedynamic Í (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: ldc2_w 5183582429323760481
      // 0d9: lload 2
      // 0da: pop2
      // 0db: pop2
      // 0dc: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0df: checkcast java/lang/Integer
      // 0e2: ldc2_w 5180591653635134299
      // 0e5: lload 2
      // 0e6: pop2
      // 0e7: pop2
      // 0e8: invokevirtual java/lang/Integer.intValue ()I
      // 0eb: i2f
      // 0ec: ldc_w 255.0
      // 0ef: fdiv
      // 0f0: aload 1
      // 0f1: ldc2_w 5176589276926086366
      // 0f4: lload 2
      // 0f5: invokedynamic Í (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: ldc2_w 5183582429323760481
      // 0fd: lload 2
      // 0fe: pop2
      // 0ff: pop2
      // 100: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 103: checkcast org/rusherhack/client/impl/Enum_E2E4C9
      // 106: ldc2_w 5174897986784199277
      // 109: lload 2
      // 10a: invokedynamic c (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: aload 1
      // 110: ldc2_w 5180336589789229596
      // 113: lload 2
      // 114: invokedynamic Í (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: ldc2_w 5183582429323760481
      // 11c: lload 2
      // 11d: pop2
      // 11e: pop2
      // 11f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 122: checkcast java/lang/Boolean
      // 125: ldc2_w 5178105534413716886
      // 128: lload 2
      // 129: pop2
      // 12a: pop2
      // 12b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 12e: aload 1
      // 12f: ldc2_w 5182931290951758294
      // 132: lload 2
      // 133: invokedynamic Í (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: ldc2_w 5183582429323760481
      // 13b: lload 2
      // 13c: pop2
      // 13d: pop2
      // 13e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 141: checkcast java/lang/Integer
      // 144: ldc2_w 5180591653635134299
      // 147: lload 2
      // 148: pop2
      // 149: pop2
      // 14a: invokevirtual java/lang/Integer.intValue ()I
      // 14d: aload 1
      // 14e: ldc2_w 5175189358733110878
      // 151: lload 2
      // 152: invokedynamic Í (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: ldc2_w 5183582429323760481
      // 15a: lload 2
      // 15b: pop2
      // 15c: pop2
      // 15d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 160: checkcast java/lang/Boolean
      // 163: ldc2_w 5178105534413716886
      // 166: lload 2
      // 167: pop2
      // 168: pop2
      // 169: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 16c: aload 1
      // 16d: ldc2_w 5182374830422689064
      // 170: lload 2
      // 171: invokedynamic Í (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: ldc2_w 5176338627841970789
      // 179: lload 2
      // 17a: pop2
      // 17b: pop2
      // 17c: invokevirtual org/rusherhack/client/api/setting/ColorSetting.isRainbow ()Z
      // 17f: aload 4
      // 181: ifnull 1f6
      // 184: goto 191
      // 187: ldc2_w 5175000894666233646
      // 18a: lload 2
      // 18b: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: athrow
      // 191: ifeq 1f5
      // 194: goto 1a1
      // 197: ldc2_w 5175000894666233646
      // 19a: lload 2
      // 19b: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: athrow
      // 1a1: aload 1
      // 1a2: ldc2_w 5183371413474855999
      // 1a5: lload 2
      // 1a6: invokedynamic Í (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: ldc2_w 5183582429323760481
      // 1ae: lload 2
      // 1af: pop2
      // 1b0: pop2
      // 1b1: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1b4: checkcast java/lang/Boolean
      // 1b7: ldc2_w 5178105534413716886
      // 1ba: lload 2
      // 1bb: pop2
      // 1bc: pop2
      // 1bd: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1c0: aload 4
      // 1c2: ifnull 1f6
      // 1c5: goto 1d2
      // 1c8: ldc2_w 5175000894666233646
      // 1cb: lload 2
      // 1cc: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: athrow
      // 1d2: ifeq 1f5
      // 1d5: goto 1e2
      // 1d8: ldc2_w 5175000894666233646
      // 1db: lload 2
      // 1dc: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: athrow
      // 1e2: bipush 5
      // 1e3: bipush 2
      // 1e4: ishr
      // 1e5: dup
      // 1e6: dup
      // 1e7: pop2
      // 1e8: goto 1f9
      // 1eb: ldc2_w 5175000894666233646
      // 1ee: lload 2
      // 1ef: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: athrow
      // 1f5: bipush 0
      // 1f6: bipush 1
      // 1f7: dup
      // 1f8: pop2
      // 1f9: ldc2_w 5176617366166447612
      // 1fc: lload 2
      // 1fd: invokedynamic Ý (JJ)Lorg/rusherhack/client/impl/Module_6E4AC5; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: ldc2_w 5175425215122520978
      // 205: lload 2
      // 206: invokedynamic Í (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: ldc2_w 5183582429323760481
      // 20e: lload 2
      // 20f: pop2
      // 210: pop2
      // 211: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 214: checkcast java/lang/Integer
      // 217: ldc2_w 5180591653635134299
      // 21a: lload 2
      // 21b: pop2
      // 21c: pop2
      // 21d: invokevirtual java/lang/Integer.intValue ()I
      // 220: i2f
      // 221: ldc_w 100.0
      // 224: fdiv
      // 225: ldc2_w 5179929205110341388
      // 228: lload 2
      // 229: pop2
      // 22a: pop2
      // 22b: invokestatic java/lang/System.currentTimeMillis ()J
      // 22e: ldc2_w 5182209518470377862
      // 231: lload 2
      // 232: pop2
      // 233: pop2
      // 234: getstatic org/rusherhack/client/џ.ӣ J
      // 237: lsub
      // 238: l2f
      // 239: ldc_w 1000.0
      // 23c: fdiv
      // 23d: ldc2_w 5182424941726579613
      // 240: lload 2
      // 241: invokedynamic c (Ljava/lang/Object;ZFIZIZZFFJJ)Lcom/mojang/blaze3d/buffers/GpuBufferSlice; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246: aload 0
      // 247: aload 1
      // 248: ldc2_w 5182004717484925397
      // 24b: lload 2
      // 24c: invokedynamic Í (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/render/C_C0A43F; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 251: aload 1
      // 252: dup_x1
      // 253: ldc2_w 5182374830422689064
      // 256: lload 2
      // 257: invokedynamic Í (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25c: ldc2_w 5174715495230328473
      // 25f: lload 2
      // 260: pop2
      // 261: pop2
      // 262: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 265: ldc2_w 5179601241105151898
      // 268: lload 2
      // 269: pop2
      // 26a: pop2
      // 26b: invokevirtual java/awt/Color.getRGB ()I
      // 26e: ldc2_w 5176858807597102425
      // 271: lload 2
      // 272: invokedynamic c (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 277: ldc2_w 5182004717484925397
      // 27a: lload 2
      // 27b: invokedynamic Í (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/render/C_C0A43F; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 280: ldc2_w 5180406897208039447
      // 283: lload 2
      // 284: invokedynamic c (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/render/C_C9BC42; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 289: ldc2_w 5179398455503835844
      // 28c: lload 2
      // 28d: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 292: pop
      // 293: aload 1
      // 294: ldc2_w 5187044179260304909
      // 297: lload 2
      // 298: invokedynamic Í (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29d: ldc2_w 5183582429323760481
      // 2a0: lload 2
      // 2a1: pop2
      // 2a2: pop2
      // 2a3: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2a6: checkcast java/lang/Boolean
      // 2a9: ldc2_w 5178105534413716886
      // 2ac: lload 2
      // 2ad: pop2
      // 2ae: pop2
      // 2af: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 2b2: aload 4
      // 2b4: ifnull 525
      // 2b7: ifne 506
      // 2ba: goto 2c7
      // 2bd: ldc2_w 5175000894666233646
      // 2c0: lload 2
      // 2c1: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c6: athrow
      // 2c7: aload 1
      // 2c8: ldc2_w 5176745664259851552
      // 2cb: lload 2
      // 2cc: pop2
      // 2cd: pop2
      // 2ce: getstatic com/mojang/blaze3d/systems/RenderSystem.shaderLightDirections Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 2d1: ldc2_w 5179648458283555637
      // 2d4: lload 2
      // 2d5: invokedynamic t (Ljava/lang/Object;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;JJ)V bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2da: ldc2_w 5187435390908009579
      // 2dd: lload 2
      // 2de: pop2
      // 2df: pop2
      // 2e0: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2e3: ldc2_w 5180892540246104669
      // 2e6: lload 2
      // 2e7: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ec: ldc2_w 5179264793863810389
      // 2ef: lload 2
      // 2f0: invokedynamic c (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f5: f2d
      // 2f6: ldc2_w 5179442512821394240
      // 2f9: lload 2
      // 2fa: pop2
      // 2fb: pop2
      // 2fc: invokestatic java/lang/Math.toRadians (D)D
      // 2ff: d2f
      // 300: fstore 0
      // 301: ldc2_w 5187435390908009579
      // 304: lload 2
      // 305: pop2
      // 306: pop2
      // 307: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 30a: ldc2_w 5180892540246104669
      // 30d: lload 2
      // 30e: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 313: ldc2_w 5187966369123723273
      // 316: lload 2
      // 317: invokedynamic c (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31c: f2d
      // 31d: ldc2_w 5179442512821394240
      // 320: lload 2
      // 321: pop2
      // 322: pop2
      // 323: invokestatic java/lang/Math.toRadians (D)D
      // 326: d2f
      // 327: fstore 5
      // 329: new org/joml/Vector3f
      // 32c: dup
      // 32d: fload 5
      // 32f: f2d
      // 330: ldc2_w 5187707671146315512
      // 333: lload 2
      // 334: pop2
      // 335: pop2
      // 336: invokestatic net/minecraft/class_3532.method_15374 (D)F
      // 339: fneg
      // 33a: fload 0
      // 33b: f2d
      // 33c: ldc2_w 5178044160267916213
      // 33f: lload 2
      // 340: pop2
      // 341: pop2
      // 342: invokestatic net/minecraft/class_3532.method_15362 (D)F
      // 345: fmul
      // 346: fload 0
      // 347: f2d
      // 348: ldc2_w 5187707671146315512
      // 34b: lload 2
      // 34c: pop2
      // 34d: pop2
      // 34e: invokestatic net/minecraft/class_3532.method_15374 (D)F
      // 351: fneg
      // 352: fload 5
      // 354: f2d
      // 355: ldc2_w 5178044160267916213
      // 358: lload 2
      // 359: pop2
      // 35a: pop2
      // 35b: invokestatic net/minecraft/class_3532.method_15362 (D)F
      // 35e: fload 0
      // 35f: f2d
      // 360: ldc2_w 5178044160267916213
      // 363: lload 2
      // 364: pop2
      // 365: pop2
      // 366: invokestatic net/minecraft/class_3532.method_15362 (D)F
      // 369: fmul
      // 36a: invokespecial org/joml/Vector3f.<init> (FFF)V
      // 36d: ldc2_w 5187365491628726375
      // 370: lload 2
      // 371: pop2
      // 372: pop2
      // 373: invokevirtual org/joml/Vector3f.normalize ()Lorg/joml/Vector3f;
      // 376: astore 0
      // 377: new org/joml/Vector3f
      // 37a: dup
      // 37b: aload 0
      // 37c: invokespecial org/joml/Vector3f.<init> (Lorg/joml/Vector3fc;)V
      // 37f: fconst_1
      // 380: fconst_0
      // 381: dup_x1
      // 382: ldc2_w 5177732893809498908
      // 385: lload 2
      // 386: pop2
      // 387: pop2
      // 388: invokevirtual org/joml/Vector3f.cross (FFF)Lorg/joml/Vector3f;
      // 38b: ldc2_w 5187365491628726375
      // 38e: lload 2
      // 38f: pop2
      // 390: pop2
      // 391: invokevirtual org/joml/Vector3f.normalize ()Lorg/joml/Vector3f;
      // 394: ldc_w 10000.0
      // 397: ldc2_w 5182816847634589644
      // 39a: lload 2
      // 39b: pop2
      // 39c: pop2
      // 39d: invokevirtual org/joml/Vector3f.mul (F)Lorg/joml/Vector3f;
      // 3a0: astore 5
      // 3a2: new org/joml/Vector3f
      // 3a5: dup
      // 3a6: aload 5
      // 3a8: invokespecial org/joml/Vector3f.<init> (Lorg/joml/Vector3fc;)V
      // 3ab: aload 0
      // 3ac: ldc2_w 5175946326927416787
      // 3af: lload 2
      // 3b0: pop2
      // 3b1: pop2
      // 3b2: checkcast org/joml/Vector3fc
      // 3b5: invokevirtual org/joml/Vector3f.cross (Lorg/joml/Vector3fc;)Lorg/joml/Vector3f;
      // 3b8: ldc2_w 5187365491628726375
      // 3bb: lload 2
      // 3bc: pop2
      // 3bd: pop2
      // 3be: invokevirtual org/joml/Vector3f.normalize ()Lorg/joml/Vector3f;
      // 3c1: ldc_w 10000.0
      // 3c4: ldc2_w 5182816847634589644
      // 3c7: lload 2
      // 3c8: pop2
      // 3c9: pop2
      // 3ca: invokevirtual org/joml/Vector3f.mul (F)Lorg/joml/Vector3f;
      // 3cd: astore 0
      // 3ce: ldc2_w 5175794491313002453
      // 3d1: lload 2
      // 3d2: pop2
      // 3d3: pop2
      // 3d4: invokestatic org/lwjgl/system/MemoryStack.stackPush ()Lorg/lwjgl/system/MemoryStack;
      // 3d7: astore 6
      // 3d9: aload 6
      // 3db: ldc2_w 5178504950401031633
      // 3de: lload 2
      // 3df: pop2
      // 3e0: pop2
      // 3e1: getstatic net/minecraft/class_308.field_60022 I
      // 3e4: ldc2_w 5176149140689399194
      // 3e7: lload 2
      // 3e8: pop2
      // 3e9: pop2
      // 3ea: checkcast org/lwjgl/system/MemoryStack
      // 3ed: invokestatic com/mojang/blaze3d/buffers/Std140Builder.onStack (Lorg/lwjgl/system/MemoryStack;I)Lcom/mojang/blaze3d/buffers/Std140Builder;
      // 3f0: aload 5
      // 3f2: ldc2_w 5178170203829513967
      // 3f5: lload 2
      // 3f6: pop2
      // 3f7: pop2
      // 3f8: checkcast org/joml/Vector3fc
      // 3fb: invokevirtual com/mojang/blaze3d/buffers/Std140Builder.putVec3 (Lorg/joml/Vector3fc;)Lcom/mojang/blaze3d/buffers/Std140Builder;
      // 3fe: aload 0
      // 3ff: ldc2_w 5178170203829513967
      // 402: lload 2
      // 403: pop2
      // 404: pop2
      // 405: checkcast org/joml/Vector3fc
      // 408: invokevirtual com/mojang/blaze3d/buffers/Std140Builder.putVec3 (Lorg/joml/Vector3fc;)Lcom/mojang/blaze3d/buffers/Std140Builder;
      // 40b: ldc2_w 5187135117767467652
      // 40e: lload 2
      // 40f: pop2
      // 410: pop2
      // 411: invokevirtual com/mojang/blaze3d/buffers/Std140Builder.get ()Ljava/nio/ByteBuffer;
      // 414: astore 7
      // 416: ldc2_w 5175230240367847346
      // 419: lload 2
      // 41a: pop2
      // 41b: pop2
      // 41c: invokestatic com/mojang/blaze3d/systems/RenderSystem.getDevice ()Lcom/mojang/blaze3d/systems/GpuDevice;
      // 41f: ldc2_w 5176810030026102800
      // 422: lload 2
      // 423: pop2
      // 424: pop2
      // 425: invokeinterface com/mojang/blaze3d/systems/GpuDevice.createCommandEncoder ()Lcom/mojang/blaze3d/systems/CommandEncoder; 1
      // 42a: aload 1
      // 42b: ldc2_w 5181661207847214344
      // 42e: lload 2
      // 42f: invokedynamic Í (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/buffers/GpuBuffer; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 434: ldc2_w 5179791745784405813
      // 437: lload 2
      // 438: pop2
      // 439: pop2
      // 43a: invokevirtual com/mojang/blaze3d/buffers/GpuBuffer.slice ()Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 43d: aload 7
      // 43f: ldc2_w 5175395095838390232
      // 442: lload 2
      // 443: pop2
      // 444: pop2
      // 445: checkcast java/nio/ByteBuffer
      // 448: checkcast com/mojang/blaze3d/buffers/GpuBufferSlice
      // 44b: invokeinterface com/mojang/blaze3d/systems/CommandEncoder.writeToBuffer (Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Ljava/nio/ByteBuffer;)V 3
      // 450: aload 6
      // 452: aload 4
      // 454: ifnull 45c
      // 457: ifnull 4e7
      // 45a: aload 6
      // 45c: ldc2_w 5178344897989453364
      // 45f: lload 2
      // 460: pop2
      // 461: pop2
      // 462: invokevirtual org/lwjgl/system/MemoryStack.close ()V
      // 465: goto 4e7
      // 468: astore 7
      // 46a: aload 6
      // 46c: aload 4
      // 46e: ifnull 483
      // 471: ifnull 4a3
      // 474: goto 481
      // 477: ldc2_w 5175000894666233646
      // 47a: lload 2
      // 47b: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 480: athrow
      // 481: aload 6
      // 483: ldc2_w 5178344897989453364
      // 486: lload 2
      // 487: pop2
      // 488: pop2
      // 489: invokevirtual org/lwjgl/system/MemoryStack.close ()V
      // 48c: aload 7
      // 48e: aload 4
      // 490: ifnonnull 4a5
      // 493: astore 0
      // 494: aload 7
      // 496: aload 0
      // 497: ldc2_w 5181852176786592338
      // 49a: lload 2
      // 49b: pop2
      // 49c: pop2
      // 49d: checkcast java/lang/Throwable
      // 4a0: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 4a3: aload 7
      // 4a5: athrow
      // 4a6: astore 6
      // 4a8: aload 1
      // 4a9: ldc2_w 5178514732265517147
      // 4ac: lload 2
      // 4ad: pop2
      // 4ae: pop2
      // 4af: invokevirtual org/rusherhack/client/api/feature/module/Module.getLogger ()Lorg/rusherhack/core/logging/ILogger;
      // 4b2: sipush 21621
      // 4b5: ldc2_w 1791815719810550048
      // 4b8: lload 2
      // 4b9: lxor
      // 4ba: pop2
      // 4bb: pop
      // 4bc: ldc_w "Failed to update lighting buffer"
      // 4bf: ldc2_w 5175070361649094439
      // 4c2: lload 2
      // 4c3: pop2
      // 4c4: pop2
      // 4c5: checkcast java/lang/String
      // 4c8: bipush 3
      // 4c9: bipush 5
      // 4ca: iand
      // 4cb: dup
      // 4cc: dup
      // 4cd: pop2
      // 4ce: anewarray 1208
      // 4d1: bipush 1
      // 4d2: dup
      // 4d3: pop2
      // 4d4: dup
      // 4d5: bipush 3
      // 4d6: bipush 2
      // 4d7: ishr
      // 4d8: bipush 1
      // 4d9: dup
      // 4da: pop2
      // 4db: aload 6
      // 4dd: aastore
      // 4de: ldc2_w 5175714374592530044
      // 4e1: lload 2
      // 4e2: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e7: aload 1
      // 4e8: ldc2_w 5181661207847214344
      // 4eb: lload 2
      // 4ec: invokedynamic Í (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/buffers/GpuBuffer; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f1: ldc2_w 5179791745784405813
      // 4f4: lload 2
      // 4f5: pop2
      // 4f6: pop2
      // 4f7: invokevirtual com/mojang/blaze3d/buffers/GpuBuffer.slice ()Lcom/mojang/blaze3d/buffers/GpuBufferSlice;
      // 4fa: ldc2_w 5181433730534070626
      // 4fd: lload 2
      // 4fe: pop2
      // 4ff: pop2
      // 500: checkcast com/mojang/blaze3d/buffers/GpuBufferSlice
      // 503: invokestatic com/mojang/blaze3d/systems/RenderSystem.setShaderLights (Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V
      // 506: aload 1
      // 507: ldc2_w 5178685397108249489
      // 50a: lload 2
      // 50b: invokedynamic Í (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 510: ldc2_w 5183582429323760481
      // 513: lload 2
      // 514: pop2
      // 515: pop2
      // 516: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 519: checkcast java/lang/Boolean
      // 51c: ldc2_w 5178105534413716886
      // 51f: lload 2
      // 520: pop2
      // 521: pop2
      // 522: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 525: ifne 678
      // 528: ldc2_w 5187435390908009579
      // 52b: lload 2
      // 52c: pop2
      // 52d: pop2
      // 52e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 531: ldc2_w 5180892540246104669
      // 534: lload 2
      // 535: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53a: ldc2_w 5187435390908009579
      // 53d: lload 2
      // 53e: pop2
      // 53f: pop2
      // 540: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 543: ldc2_w 5180892540246104669
      // 546: lload 2
      // 547: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54c: ldc2_w 5187435390908009579
      // 54f: lload 2
      // 550: pop2
      // 551: pop2
      // 552: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 555: ldc2_w 5180892540246104669
      // 558: lload 2
      // 559: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55e: ldc2_w 5179264793863810389
      // 561: lload 2
      // 562: invokedynamic c (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 567: dup_x1
      // 568: ldc2_w 5182658621085749217
      // 56b: lload 2
      // 56c: invokedynamic t (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 571: ldc2_w 5177400153191833374
      // 574: lload 2
      // 575: invokedynamic t (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57a: ldc2_w 5187435390908009579
      // 57d: lload 2
      // 57e: pop2
      // 57f: pop2
      // 580: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 583: ldc2_w 5180892540246104669
      // 586: lload 2
      // 587: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58c: ldc2_w 5187435390908009579
      // 58f: lload 2
      // 590: pop2
      // 591: pop2
      // 592: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 595: ldc2_w 5180892540246104669
      // 598: lload 2
      // 599: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59e: ldc2_w 5187435390908009579
      // 5a1: lload 2
      // 5a2: pop2
      // 5a3: pop2
      // 5a4: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 5a7: ldc2_w 5180892540246104669
      // 5aa: lload 2
      // 5ab: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b0: ldc2_w 5187966369123723273
      // 5b3: lload 2
      // 5b4: invokedynamic c (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b9: dup_x1
      // 5ba: ldc2_w 5181125709273177661
      // 5bd: lload 2
      // 5be: invokedynamic t (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c3: ldc2_w 5181676535572839020
      // 5c6: lload 2
      // 5c7: invokedynamic t (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5cc: return
      // 5cd: ldc2_w 5175000894666233646
      // 5d0: lload 2
      // 5d1: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d6: athrow
      // 5d7: goto 05e
      // 5da: aload 1
      // 5db: ldc2_w 5187044179260304909
      // 5de: lload 2
      // 5df: invokedynamic Í (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e4: ldc2_w 5183582429323760481
      // 5e7: lload 2
      // 5e8: pop2
      // 5e9: pop2
      // 5ea: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 5ed: checkcast java/lang/Boolean
      // 5f0: ldc2_w 5178105534413716886
      // 5f3: lload 2
      // 5f4: pop2
      // 5f5: pop2
      // 5f6: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 5f9: aload 4
      // 5fb: ifnull 662
      // 5fe: ifne 631
      // 601: goto 60e
      // 604: ldc2_w 5175000894666233646
      // 607: lload 2
      // 608: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60d: athrow
      // 60e: aload 1
      // 60f: ldc2_w 5179648458283555637
      // 612: lload 2
      // 613: invokedynamic Í (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/buffers/GpuBufferSlice; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 618: ldc2_w 5181433730534070626
      // 61b: lload 2
      // 61c: pop2
      // 61d: pop2
      // 61e: checkcast com/mojang/blaze3d/buffers/GpuBufferSlice
      // 621: invokestatic com/mojang/blaze3d/systems/RenderSystem.setShaderLights (Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V
      // 624: goto 631
      // 627: ldc2_w 5175000894666233646
      // 62a: lload 2
      // 62b: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 630: athrow
      // 631: aload 1
      // 632: aload 4
      // 634: ifnull 666
      // 637: ldc2_w 5180011465967429119
      // 63a: lload 2
      // 63b: invokedynamic Í (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 640: ldc2_w 5183582429323760481
      // 643: lload 2
      // 644: pop2
      // 645: pop2
      // 646: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 649: checkcast java/lang/Boolean
      // 64c: ldc2_w 5178105534413716886
      // 64f: lload 2
      // 650: pop2
      // 651: pop2
      // 652: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 655: goto 662
      // 658: ldc2_w 5175000894666233646
      // 65b: lload 2
      // 65c: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 661: athrow
      // 662: ifeq 678
      // 665: aload 1
      // 666: ldc2_w 5182004717484925397
      // 669: lload 2
      // 66a: invokedynamic Í (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/render/C_C0A43F; bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66f: ldc2_w 5183025183589353924
      // 672: lload 2
      // 673: invokedynamic c (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_B1E7B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 678: return
   }

   static {
      b();
      long var11 = a ^ 10871654484857L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[35];
      int var18 = 0;
      String var17 = "7\u0097ZÄG¡¦\u0086O\u009c\u001f\n×½ ¥\u008b\u0006t3¾`7\u0099_Ã_¹ä9¨%(!SuEß´\u000fUiö¶MáÐ§\u0003\u008b\u0017ï\"H^9Ý1+C=ÑÝ\u0091VG=g¢älM®(§\u0019áûã¶;\u0006Ì½1\u0000ò©UÌ#=\u0019R\u001f\u0083+ö\u0095Úg4 )¸Ë7[¿°àÔ/³H\u000b\u009d\u0013¨£N?\u0011ÈÑ$|LôB«÷\u008e\u0081àÂº\u0087ÖÃö\u0005ñ7¹C5£\u0011\u008a\t7u·\u0000\u008caÁÓû\u0083$ÚK\u0082_»{Õ\u008bÂy¨%XÒñ\u001aP¶©*0FÄFº\u0010\u0001b\u008aZ&±E¾kÕÒndÄ»Ï\u0010¢`Â¦Bª®»è\u0093Õ¼{Ê\u0007\u009f\u0010È´qÿQJ5ùÅ\u008eå¥E}¾Ù\u0010àb'áØÍBN:¿B¬á\nÌß\u0010\u0013Ô0\t\rØÿK\u0084)¦é¼\u0082çw\u0010tT[\u008cY\u009b4Q^dWjRúF\u0086\u0010î\u0096+\u001aDSÐP\u0001\u001cõ\u0010XÎ¢õ\u0010\u0014ÄEWï£\u00adÖð/äô1\u0081\u008fª\u0010ªÅ3Â\u0017Ú§ÑÅ\u0005±j\u009e\u0006Æ\u00998Ðå]¨©9\u001bÅ£ëÝo©FJ<¸.ã©\u0082¾²I\u0095\u0094\u00ad\u0019\u000b8Mµo\"\u0012Ò\u0091\"O;\u0003\u0089¥ß\u008c(w9\"MZg\u00adÏÔ\u0084 w@a÷ÂíÑ\u0085\u008bÈ8\u001b\u0080V}vC>qT5\u0003\u009a`LFy\u001cÉ\u0003°8@\u0019S£³X\u0099Mõ7£\u0084\f«N[[ñB\u000b_àÕ?[EÌ\u0091ø#\u0098\u009f\u0089CA¨\u0096ªØ\nf±#ä$\u0080E;Å·³\u009fÓP\u008eïã\u0093}\u009b'x\u0012 \u00138K\u0096\u0010¢2\u0000É&\u0002\u000e,\u0016bYì\u000f/üÜÌ'6q&¨ø!\u001fÿ\u0090\u0082\u0017<¦G\u0012+ãag²±\u0088B\u0080/ð\u0083\u0097~è\u0097qÝû\u008d\u0018ÌG0\u0093)B\u0081\u0092~Mk¿ \u0082èTµz×Å\u001aõ\u0096ü@\u0002\u000b\u0002â¶\u009d\u009c®ÊåÜ\"Ù[\u001f»\u0095 CÐÁ¬\u008eªo¤\u0091¶7\u0090åzÄáAþ&¤\u0005I·óµ\u0082Q¶vHvïM\u0092\bºu~\u0017\u0095§èóÂ6\u009a(&U\u00978A/o¥½\u0005\u008f\u0093XÏ\u001aeÞ\u0013$©\u009cÓ5©.G,A\u0089ömÑyA¾Yµ\u00981¸\u0010Ha¶\u001cù\u0006¡¸:äYþKpªØ(£\u0093\"«\u0011Ê«J1´4ß²\u0081\u009e]5ÂüÐÆMú\u0088KÈº\u0088\u0085\u0093æCqë\u0001½Ì\u0000ùº\u0010å \u009d8I\u001b¹\u009b\u0004r\u001d\u0005\u0006©½î\u00109MÑ_\u0081cù>³\u0084\u008ao¼\u0084Sh\u0010¸¿âvE9\u0005½¯û\u0012+{å\u0005J\u0010Z\u0096\u0097:\u009aóy9õá\u00ad+ß¼è\\(o±D'\u008e\u009f%ß\u009eKwt?\u0019Á¨¢Çè\"i1u\u001c©Â0¨zÒ9|ÿrÂ çEØA\u0010^\u0084\u0082rÉå\u0006\u001c\n\tVf\u0016K}\u00888Åat»\u008b\u001eM\"\u0083§(ÏSLãk\u0095ÏªZªª 3]9\u0084º\u0093\u009cê\u0019Ñûp{ð½\u0091ÒL\u000b³/\u0096»\u001fe<dqV(º\u0094ñ\u0010äLï\u0007\u0011\b@~\u000eË\u0006!L2\u001aÅ\u0018Ó%È©Þ1D5\u008f¶\u000fÕrÖÞaS\nºy\u0098hó}\u0010\u000b\u0001²*\u0003ê8L\u0080 \u0081£ÓÈ´\u009f\u0010Tüív$Sodt×¹Ìþ\u00989ã";
      int var19 = "7\u0097ZÄG¡¦\u0086O\u009c\u001f\n×½ ¥\u008b\u0006t3¾`7\u0099_Ã_¹ä9¨%(!SuEß´\u000fUiö¶MáÐ§\u0003\u008b\u0017ï\"H^9Ý1+C=ÑÝ\u0091VG=g¢älM®(§\u0019áûã¶;\u0006Ì½1\u0000ò©UÌ#=\u0019R\u001f\u0083+ö\u0095Úg4 )¸Ë7[¿°àÔ/³H\u000b\u009d\u0013¨£N?\u0011ÈÑ$|LôB«÷\u008e\u0081àÂº\u0087ÖÃö\u0005ñ7¹C5£\u0011\u008a\t7u·\u0000\u008caÁÓû\u0083$ÚK\u0082_»{Õ\u008bÂy¨%XÒñ\u001aP¶©*0FÄFº\u0010\u0001b\u008aZ&±E¾kÕÒndÄ»Ï\u0010¢`Â¦Bª®»è\u0093Õ¼{Ê\u0007\u009f\u0010È´qÿQJ5ùÅ\u008eå¥E}¾Ù\u0010àb'áØÍBN:¿B¬á\nÌß\u0010\u0013Ô0\t\rØÿK\u0084)¦é¼\u0082çw\u0010tT[\u008cY\u009b4Q^dWjRúF\u0086\u0010î\u0096+\u001aDSÐP\u0001\u001cõ\u0010XÎ¢õ\u0010\u0014ÄEWï£\u00adÖð/äô1\u0081\u008fª\u0010ªÅ3Â\u0017Ú§ÑÅ\u0005±j\u009e\u0006Æ\u00998Ðå]¨©9\u001bÅ£ëÝo©FJ<¸.ã©\u0082¾²I\u0095\u0094\u00ad\u0019\u000b8Mµo\"\u0012Ò\u0091\"O;\u0003\u0089¥ß\u008c(w9\"MZg\u00adÏÔ\u0084 w@a÷ÂíÑ\u0085\u008bÈ8\u001b\u0080V}vC>qT5\u0003\u009a`LFy\u001cÉ\u0003°8@\u0019S£³X\u0099Mõ7£\u0084\f«N[[ñB\u000b_àÕ?[EÌ\u0091ø#\u0098\u009f\u0089CA¨\u0096ªØ\nf±#ä$\u0080E;Å·³\u009fÓP\u008eïã\u0093}\u009b'x\u0012 \u00138K\u0096\u0010¢2\u0000É&\u0002\u000e,\u0016bYì\u000f/üÜÌ'6q&¨ø!\u001fÿ\u0090\u0082\u0017<¦G\u0012+ãag²±\u0088B\u0080/ð\u0083\u0097~è\u0097qÝû\u008d\u0018ÌG0\u0093)B\u0081\u0092~Mk¿ \u0082èTµz×Å\u001aõ\u0096ü@\u0002\u000b\u0002â¶\u009d\u009c®ÊåÜ\"Ù[\u001f»\u0095 CÐÁ¬\u008eªo¤\u0091¶7\u0090åzÄáAþ&¤\u0005I·óµ\u0082Q¶vHvïM\u0092\bºu~\u0017\u0095§èóÂ6\u009a(&U\u00978A/o¥½\u0005\u008f\u0093XÏ\u001aeÞ\u0013$©\u009cÓ5©.G,A\u0089ömÑyA¾Yµ\u00981¸\u0010Ha¶\u001cù\u0006¡¸:äYþKpªØ(£\u0093\"«\u0011Ê«J1´4ß²\u0081\u009e]5ÂüÐÆMú\u0088KÈº\u0088\u0085\u0093æCqë\u0001½Ì\u0000ùº\u0010å \u009d8I\u001b¹\u009b\u0004r\u001d\u0005\u0006©½î\u00109MÑ_\u0081cù>³\u0084\u008ao¼\u0084Sh\u0010¸¿âvE9\u0005½¯û\u0012+{å\u0005J\u0010Z\u0096\u0097:\u009aóy9õá\u00ad+ß¼è\\(o±D'\u008e\u009f%ß\u009eKwt?\u0019Á¨¢Çè\"i1u\u001c©Â0¨zÒ9|ÿrÂ çEØA\u0010^\u0084\u0082rÉå\u0006\u001c\n\tVf\u0016K}\u00888Åat»\u008b\u001eM\"\u0083§(ÏSLãk\u0095ÏªZªª 3]9\u0084º\u0093\u009cê\u0019Ñûp{ð½\u0091ÒL\u000b³/\u0096»\u001fe<dqV(º\u0094ñ\u0010äLï\u0007\u0011\b@~\u000eË\u0006!L2\u001aÅ\u0018Ó%È©Þ1D5\u008f¶\u000fÕrÖÞaS\nºy\u0098hó}\u0010\u000b\u0001²*\u0003ê8L\u0080 \u0081£ÓÈ´\u009f\u0010Tüív$Sodt×¹Ìþ\u00989ã"
         .length();
      char var16 = ' ';
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     b = var20;
                     c = new String[35];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[8];
                     int var3 = 0;
                     String var4 = "£À\u001f\u008c4Ó«,·À¼Þ\u0019\u0085\nõX¡kÊ.E\u008b´F\u000e\u0013$K®¸\u0000z\u000f&®#pcøæ»aÖ-hi\u0019";
                     int var5 = "£À\u001f\u008c4Ó«,·À¼Þ\u0019\u0085\nõX¡kÊ.E\u008b´F\u000e\u0013$K®¸\u0000z\u000f&®#pcøæ»aÖ-hi\u0019".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var40 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
                           byte[] var10 = var0.doFinal(
                              new byte[]{
                                 (byte)((int)(var8 >>> 56)),
                                 (byte)((int)(var8 >>> 48)),
                                 (byte)((int)(var8 >>> 40)),
                                 (byte)((int)(var8 >>> 32)),
                                 (byte)((int)(var8 >>> 24)),
                                 (byte)((int)(var8 >>> 16)),
                                 (byte)((int)(var8 >>> 8)),
                                 (byte)((int)var8)
                              }
                           );
                           long var45 = ((long)var10[0] & 255L) << 56
                              | ((long)var10[1] & 255L) << 48
                              | ((long)var10[2] & 255L) << 40
                              | ((long)var10[3] & 255L) << 32
                              | ((long)var10[4] & 255L) << 24
                              | ((long)var10[5] & 255L) << 16
                              | ((long)var10[6] & 255L) << 8
                              | (long)var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    f = var6;
                                    g = new Integer[8];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = ":Ú5`\u009b\u008e7Þ\u0091Úý\u0003SÞ¨\u009e";
                                 var5 = ":Ú5`\u009b\u008e7Þ\u0091Úý\u0003SÞ¨\u009e".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var40 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var24);
                  break;
               default:
                  var20[var18++] = var36;
                  if ((var24 += var16) < var19) {
                     var16 = var17.charAt(var24);
                     continue label54;
                  }

                  var17 = "ª£^ ®ôa\u0091°ýù¦)%î\u001b\u0010N\u0083z¦Ñ×÷\u0091þÒªPÑRZ\u0018";
                  var19 = "ª£^ ®ôa\u0091°ýù¦)%î\u001b\u0010N\u0083z¦Ñ×÷\u0091þÒªPÑRZ\u0018".length();
                  var16 = 16;
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
            var10001 = 0;
         }
      }
   }

   private static Throwable a(Throwable var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 23189;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_B1E7B6", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_B1E7B6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 11754;
      if (g[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)((int)(var1 >>> 56)),
            (byte)((int)(var1 >>> 48)),
            (byte)((int)(var1 >>> 40)),
            (byte)((int)(var1 >>> 32)),
            (byte)((int)(var1 >>> 24)),
            (byte)((int)(var1 >>> 16)),
            (byte)((int)(var1 >>> 8)),
            (byte)((int)var1)
         };
         long var5 = f[var3];
         byte[] var7 = new byte[]{
            (byte)((int)(var5 >>> 56)),
            (byte)((int)(var5 >>> 48)),
            (byte)((int)(var5 >>> 40)),
            (byte)((int)(var5 >>> 32)),
            (byte)((int)(var5 >>> 24)),
            (byte)((int)(var5 >>> 16)),
            (byte)((int)(var5 >>> 8)),
            (byte)((int)var5)
         };
         Long var8 = Thread.currentThread().threadId();
         Object[] var9 = (Object[])i.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_B1E7B6", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         g[var3] = var15;
      }

      return g[var3];
   }

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = d(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_B1E7B6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      } else {
         Object var5 = j[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 6;
               case 1 -> 58;
               case 2 -> 19;
               case 3 -> 17;
               case 4 -> 31;
               case 5 -> 34;
               case 6 -> 12;
               case 7 -> 10;
               case 8 -> 52;
               case 9 -> 22;
               case 10 -> 14;
               case 11 -> 55;
               case 12 -> 37;
               case 13 -> 9;
               case 14 -> 53;
               case 15 -> 21;
               case 16 -> 35;
               case 17 -> 16;
               case 18 -> 39;
               case 19 -> 59;
               case 20 -> 48;
               case 21 -> 4;
               case 22 -> 60;
               case 23 -> 2;
               case 24 -> 49;
               case 25 -> 44;
               case 26 -> 25;
               case 27 -> 38;
               case 28 -> 13;
               case 29 -> 26;
               case 30 -> 51;
               case 31 -> 30;
               case 32 -> 57;
               case 33 -> 33;
               case 34 -> 54;
               case 35 -> 7;
               case 36 -> 28;
               case 37 -> 36;
               case 38 -> 18;
               case 39 -> 41;
               case 40 -> 29;
               case 41 -> 23;
               case 42 -> 5;
               case 43 -> 43;
               case 44 -> 24;
               case 45 -> 0;
               case 46 -> 40;
               case 47 -> 20;
               case 48 -> 63;
               case 49 -> 8;
               case 50 -> 3;
               case 51 -> 27;
               case 52 -> 42;
               case 53 -> 15;
               case 54 -> 1;
               case 55 -> 32;
               case 56 -> 47;
               case 57 -> 56;
               case 58 -> 11;
               case 59 -> 45;
               case 60 -> 50;
               case 61 -> 46;
               case 62 -> 61;
               default -> 62;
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

            k[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      j[0] = ":i@rjq&sB.pe6p\t?tm0uSryt<5T9lp<u@r[k9tU\u000f}p!rI;";
      j[1] = "*3\u000646&7&^\u0016w+/ ";
      j[2] = ">7\u007f\u0005l\u001f\"-}Yv\u000b2.6Hr\u00034+l\u0005w\u0007!)6Շ";
      j[3] = "#S\u001f2\u0013:?I\u001dn\t./JV\u007f\u000e=)\u000f\u000by\u0015;%O\u001f2# #M\u001d}\u000f\u001c)U\fu\u000f(";
      j[4] = "\u000ew80VR\u0012m:lLF\u0002nq}HN\u0004k+0MJ\u0011iqП";
      j[5] = int.class;
      k[5] = "java/lang/Integer";
      j[6] = "d\u001d8\u0011}ex\u0007:Mgqh\u0004q\\`bnA,Z{db\u00018\u0011\\u\u007f\u001b6Qh";
      j[7] = "cQ6l1hh^'#PfcU#y";
      j[8] = "\u0001p%Y\tG\u0004e.Y\u0016I\u001dv'\u001aK}\u000bo-\u0005\u001cc\u001ac!\u001c";
      j[9] = void.class;
      k[9] = "java/lang/Void";
      j[10] = "\tSYe\u007fz\u0015I[9en\u0005J\u0010(af\u0003OJel\u007f\u000f\u000fX.l{\u0013S[e``\u0002TR.#B\tEK'h";
      j[11] = "k(\u001ad'!w2\u00188=5g1S):&at\u0011%23m4\u001ad\u001c\u0018k=\u001a/'";
      j[12] = "YV\u0016\u00023/EL\u0014^);UO_O.(S\n\u0002I5._J\u0016\u0002\u000f/[F\u0014^\u0012?BP\u0018B&";
      j[13] = "d$\u00141lud$\u0003m`z~o\u0003s`oy\u001eS/9";
      j[14] = "e\u001d\u00197x\u0014g\u0003POw\u0018~\u0000\f*t";
      j[15] = float.class;
      k[15] = "java/lang/Float";
      j[16] = "1]'h\u0013W:R6'\u007fT4P4hS";
      j[17] = boolean.class;
      k[17] = "java/lang/Boolean";
      j[18] = "\u0019m\u0018r[G\u0005w\u001a.AS\u0015tQ?E[\u0013q\u000br@_\u0006sQ.L\\\u0012z\rrć";
      j[19] = "-z\u001dG\u0011f-z\n\u001b\u001di71\n\u0005\u001d|0@Z\\O=";
      j[20] = double.class;
      k[20] = "java/lang/Double";
      j[21] = "\u007fgt8oEviwq,Hpics1N2jlpdOn{7EvN-<)TwCpl|d";
      j[22] = "}V2\u0007\u0019\u0010\u007fH{\u007f\u0016\u001cfK'\u001a\u0015\u001c";
      j[23] = "\u001d?U\u001cGn\u0001%W@]z\u0011&\u001cQYr\u0017#F\u001c\\v\u0002!\u001cWC~\u001c9A\u001cRz\u001f(\u001c@Pu\u0016(@\u001cø";
      j[24] = "PjPe%\u0012LpR9?\u0006\\s\u0019(8\u0015Z6R=2\tK6D?6\u0000Z6d?6\u0000Z";
      j[25] = "b'\u000eG^.b'\u0019\u001bR!xl\u0019\u0005R4\u007f\u001dM]\u0005";
      j[26] = "u8zw\u001c\u0010i\"x+\u0006\u0004y!3:\u0002\f\u007f$iw\u0007\bj&3Ю";
      j[27] = "Q4";
      j[28] = "\u0016d}U\u0003<\u001fj~\u001c@1\u0019jj\u001e]7[ie\u001d\b6\u0007x><\u001e&7~v\u001d\u000b!&gy\u0018\u000b";
      j[29] = "H, YCtT6\"\u0005Y`D5i\u0014]hB03YѮ";
      j[30] = long.class;
      k[30] = "java/lang/Long";
      j[31] = "=;#dN\u0002642+4\u0006%5\"d\u0002\u00022";
      j[32] = ";\u0013]y\nW2\u001d^0IZ4\u001dJ2T\\v\u000fI$\u0013]5\u000f\u001e\u0005\u0002V<\u0019B\u0004\u001eK,\u0019]";
      j[33] = "$F_e%\u0006-H\\,f\u000b+HH.{\riKG-.\f5Z\u001c\f8\u001c\u0005\\T--\u001b";
      j[34] = "_\u001f8\u000bY\u0018C\u0005:WC\fS\u0006qFG\u0004U\u0003+\u000bB\u0000@\u0001qŃ";
      j[35] = "Q#U_\u0003.X-V\u0016@#^-B\u0014]%\u001c?A\u0002\u001a$_?\u00166\u001e4v)N\u0018\r$";
      j[36] = "-xU8\u0005|$vVqFq\"vBs[w`dAe\u001cv#d\u0016U\u0007~#vVr-}-x\\s\u001a";
      j[37] = ",!\u0012bJ#,!\u0005>F,6j\u0005 F91\u001bU}\u0017";
      j[38] = "T-rhusH7p4ogX4;%ht^qf#srR1rhBhN2F#srR1r";
      j[39] = "'JO\u0012x^,E^]\u001f\\9N^\u0016$";
      j[40] = "a@t:\u001e(}Zvf\u0004<mY=w\u00004k\\g:\u00050~^=f\t3jWa:І";
      j[41] = "\u000flR\u0006\u0012;\u0013vPZ\b/\u0003u\u001bK\u000f<\u00050YG\u0007)\tpR\u0006)\u0002\u000fy";
      j[42] = "/IKH\ti$FZ\u0007tq7ASN";
      j[43] = "/\u000f$b%\u001bZ//m4T;!$f0\u000eO";
      j[44] = "\u0006\u001a()|T\r\u00159f\u0001A\u001f\u000f;%";
      j[45] = "\u001a\u0013Sj{H\u0011\u001cB%\u0018E\u0004\u001a";
      j[46] = "\u0010z<e\u0001\u0003\f`>9\u001b\u0017\u001ccu(\u001f\u001f\u001af/e\u001a\u001b\u000fdu̻";
      j[47] = "I~w#VOI~`\u007fZ@S5`aZUTD2<\r\u0013\u001e";
      j[48] = "\u001fj|g\u0004\b\u001cd$DS\u0012\u0010I\u007f`L\u0003\u0007";
      j[49] = "L\u0019F\n\u0019xP\u0003DV\u0003l@\u0000\u000fG\u0004\u007fFEOK\u001fdE\u0002BE\u001fdL\u0005\u000fP\u0012}FEoK\u001fdE\u0002BE\u001fdL\u0005";
      j[50] = "U\u000e\u000by\r;I\u0014\t%\u0017/Y\u0017B4\u0013'_\u0012\u0018y\u001e>SR+;\u0010,[\u0010\u001f";
      j[51] = "^\u0006D}Z?B\u001cF!@+R\u001f\r0D#T\u001aW}I:XZE6I>D\u0006F}K%\\\u0019B=LdP\u0006D}j&^\u0017H\u0001M,T\u0006F=K/";
      j[52] = "\\\u007f\u0015f\u0016a\\\u007f\u0002:\u001anF4\u0002$\u001a{AEU}C?";
      j[53] = "\foa7(g\fovk$h\u0016$vu$}\u0011U$+s6";
      j[54] = "uE\u00029j]i_\u0000epIy\\KttA\u007fY\u00119qEj[KrnMtC\u00169\u007fIwRKe}F~R\u00179ň";
      j[55] = "\u0005\\\rgPl\u0005\\\u001a;\\c\u001f\u0017\u001a%\\v\u0018fHz\r3";
      j[56] = "hX|BzJcWm\r\u0012JmX~";
      j[57] = "\u0006;O\u007fMV\u0006;X#AY\u001cpX=AL\u001b\u0001\nf\u0019\u0006";
      j[58] = "B27'\u0003\u0015B2 {\u000f\u001aXy e\u000f\u000f_\bt1]O";
      j[59] = "#}xi\nY!c1\u0016\u0015W8jm)\tY\"i|";
      j[60] = "S\u0019\u0014\u00152yQ\u0007]j-wH\u000e\u0001U1yR\r";
      j[61] = "0\\@\u000eW\u001e\u0019e\\\u0014UB\u0003qL\u0017\u001eS\u0004bJRCU\u001fdF\u0012W\u001e8u[\bY^\f+";
      j[62] = "?\u0011mK\t.!\u0019w\u0004h9?\u0015x^T";
      j[63] = "\u0019\tg8+`\u0007\u0001}wc`\u001d\u000be0j{]*~6ip\u0012\u0006B,ue\u001f\u0001t+";
      j[64] = "\u000fD\u000fW:,&}\u0013M8p<i\u0003Nsa;z\u0005\u000b.g |\tK:,\u0007m\u0014Q4l33";
      j[65] = "2\u0011\u001d]Ww.\u000b\u001f\u0001Mc>\bT\u0010Ik8\r\u000e]Dr4M\u001c\u0016Dv(\u0011\u001f]Hm9\u0016\u0016\u0016\u000bO2\u0007\u000f\u001f@A<\u0017\u001f\u0014Jp$";
      j[66] = "\u001c;[\u0004\u0006b\u00023AKNb\u00189Y\fGyX\tX\u0015X{\u001f?_";
      j[67] = "X=i\u001fE(\u001f)9]\"(\b*\t\u0010H\u001a\t:.\fD.\u001fFk\\\u001b{X>9\u0017\u0013#\u001eFl\u0004\u001a1\n\"j\u001d@(d";
      j[68] = "\u000eI\f9D=ZG\u0012.*ƈ7\u001c\u0016.U6S\u0018\u00114M";
      j[69] = "+Qii+\u0010\u007f_w~EҌ\u0012\u0004s~:\u001bv\u0000td\"";
      j[70] = "^\u000by/,\u0012\n\u0005g8Bȡg^c8=\u0019\u0003Zd\"%";
      j[71] = "T<\tDyk\u0006sXy;o\u0019DU\u0001 k,iU\u001e?o\t\r[\u0002#k\u00004]\u0007.|e<\u0000A};\fnO\u0010@";
      j[72] = ".':Gj\nz)$P\u0004ӣ\u0017r P{\u0001sv'Jc";
      j[73] = "1\u001fRhy.v\u001dO8\u0000#h\u0000X?\u0000ve_S<dp|\u0005JR";
      j[74] = "`(2onK!,#xP\u001a2i\u001dy?\u001a2oY.9\u0016=i |2\n.\u0015";
      j[75] = "\u001b[\r!r\u000fRD\u001e8\u001c\u0018KY\u0000,KH\u0012\f^z\u001cJ\u0010F\u001e<rOC^\u0007";
      j[76] = "&\u0016Z} \u00021DSdGV+\u001dFw.Z\u0012\u0013Fg*<&\u0001As\"\u0005 \u0004LdG";
      j[77] = "X,3X\u0013#\u000b>:Z}*Y<3M\u0011\u0018\r}h\u0014GOX?<G\u0004vT+cK}%\r%lCA1Y-.*";
      j[78] = "T\u00124\u001a2\u0004\u0000\u001c*\r\\ĄmG.\r#\u000f\tC)\u0017;";
      j[79] = "C\"\u0002t]\u0002\u0014\"F~-\u0003S/%)F@.=\u00016B\u001cO\"\u0005*G{C\"\u0002t]\u0002\u0014\"F~-";
      j[80] = ";\u007f.\u0010\u0011q|k~Rvԙ\u0007nn\u0001\u001f}>hk\f\b\u0018";
      j[81] = ":'*\t|@9}0\u0003\u0000A)+ \u0016\u0000@j)d\u0004<T>!&mj\u00136s2Q~G>1[\u00079Ol%g\u0013mG.L2\u0006qN/&1\\kDS";
      j[82] = ": 4&\u0001q'>&g?|83\u0011cV|8O%`O*+-//\u0001iU";
      j[83] = "q!+\u001d\u001e\u001du'r\bbќ\u0010&j\u001f\u0004NtvxI\u001e";
      j[84] = "~6WH/c*8I_AʃGiP\\?az#WJq";
      j[85] = "%[!\u0018\u0007-2\t(\u0001`m&S$\u0012'}O]\"\u001c\tvv['\u0011\u001e\u0013%[!\u0018\u0007-2\t(\u0001`";
      j[86] = "\nuKwk\u0013\u0000:\u00054\u0015\u0016\u001ffZ(|\u0015e6\u0001<o\r\u000b3R$vq";
      j[87] = "\u0005z,|!\u0001\u0005?\u007f*?1R\"}'2f\u0001s(s^\b\u0005\u007f/<n\b@,y\"";
      j[88] = "MsbbNIDtb)\u0015(ԆJ8c\u0013\u0011I b`KZ\u001aJ";
      j[89] = "\u0007sZ\u00198\u0003MtLWW_QbY\n2SQuJ\u0003WRHfN\u001en^\\9BggDNwLZ-CX9#";
      j[90] = "(.\\5i\u0000'8Pu\u0011_)<R$F\nyh\nH{\b-n_to\\%,";
      j[91] = "Aj:3(I\u0015d$$FËx? $9B\u001c;'>!";
      j[92] = "7%7&K\u0005c+)1%ɹ\u000ep-1Z\u000ejt*+B";
      j[93] = "2D\bRm#fJ\u0016E\u0003Ʃ\u000b\u001b\u000fF}!6Q\bP3";
      j[94] = "\u001aRobehN\\qu\u000bӀ#\rhvuj\u001eGo`;";
      j[95] = "xE\u0016QJ\"\"FN\u001a\u0019H$\u0010W\b\u0010$\u0016A\u0015TNvA\u0017\u0012\rH!}\u0003F\u0005\nH+DNW\u001et?\u0010F\u0015w\"x\u0018\u0014\u0001K6,\u0010VhI!y\rE\fO8#\u0014+";
      j[96] = "[Q\u001c\n\u0014PAZ\u0006\u0002s\u0016^W\n\u0000\t)_Q\u0006\u0011?\fDS\r\u0011\u0012\nXEf\u000f\b\t\u000eR\u001a\\\tVR";
      j[97] = "/\\r\u0003Ik-\u001c%\u0013#æIBd\u0012\\x0@$EL";
      j[98] = "h\u0007\u001eA2E;\u0007\u001cFLԑ\u0004\u0007DM6\u0001j\u0002\u0017U/}:RFO\"\u0019<K\u001cVL";
      j[99] = "_\u00077\u0017QfZ\u001c(V6=B\u0001%\u0012[\u001d_\t)\u0007P:u\n'\tZ;Bl+\u001cS(\u0006\tu\u0005\fk8";
      j[100] = "yx\u0013I2\u0010-v\r^\\ģ@.\u0001Y1\u0013-z\u000fG&";
      j[101] = "Z(-\u007f4e\bg|Blw1pt$gk\u0014\u0019\u007f9ne\u000e y<crk";
      j[102] = "]\u000f\r>\u001c\u0010\t\u0001\u0013)rȟd\u0019\u001cb\u000f\u0016X\u0006@(\u001c";
      j[103] = "E\t~Q\u000f.AX=\u001e\u001aW\u0012Tj\u0004\u0011\u0000@\r8YMWE\t~Q\u000f.AX=\u001e\u001a";
      j[104] = "|2@/6>+2\u0004%F w\u0018Ev-$\u0011~An|>w9Cs,G-yKe:)(*S|F*`:\to?}`~\u0003\u001f";
      j[105] = "u\u000eUO)~q_\u0016\u0000<\u0007\"SA\u001a7Pp\n\u0013Gg\u0007u\u000eUO)~q_\u0016\u0000<";
      j[106] = "\u00142\u0007~\u0010\rF}VCR\tY__.L\t~rY()\u000e^`V&\u0010\b[mAC\u0018U\u001d>\u0006*J\u001aL\u0003";
      j[107] = "2]hBr%fSvU\u001cǂ\u000b\u0002oVb'6Hh@,";
      j[108] = "JLW?\u001d\u000b\u000bHF(#O\u0018\u001e]5_X\u000f*Q2_T\u0013\u001eGN\u001a\u0004LK\u00006HOD\u0013FN\u001d\\M\u0001R*\u001bE\u0017\u0018<";
      j[109] = ":/\u0010{s\u0012}-\r+\n\u000f{>\n\"R\t|7a|r\u0005=.\u0007;p\u0018mW";
      j[110] = "\u0016[gHI=\u0011\u001b`%c\n$gs\u0019S*\u0018\u001dtYT";
      j[111] = "9\u0016XeXv:LBo$w*\u001aRz$r*\u000fFfEm.\u0013C\u0001Mw!\u0019UkN-;\u0013)";
      j[112] = ":9j@\t\u001ad|j\u0014\u000ee}kb\f\\\"m\u0002lHTZj>x\u001c\\\u0018\u0003;=\u001d\u0000]|ex\u001dTZ\u0003";
      j[113] = "\u0006M\u0005;k\u000eRC\u001b,\u0005ˤ?\u0012\u0002/{\f\u0002X\u000595";
      j[114] = "u3\u007f:;R0v4{\u000bVsqb}\u000bGibw=i\u0000ua;\u0007v\nq{\u007f6tD16\u00059b\u0003yea?{Y`\u000b";
      j[115] = ":\u001fnC\u0003\u0019~If\u0002Epn\\\u007f\u0014\u001d\u000b\u0003\u0018c\u0003D\u0014f\u001bl\u001b\u001cpi^a\u0014\u001cIo[l\u0003y";
      j[116] = "!A[GRWe\u0017S\u0006\u0014>v\u001aZ\u001dDi&B\u0007B(\u0007\"\u0017\t\u0003ACt\u001fHE";
      j[117] = "\u00147!\u0010Mj\u000e<;\u0018*8\u001c$\u0017\u001aT6\u001a5[\u0010A,\b?k\u0015Z3IX";
      j[118] = "\u0019U8-/C\u001b\u0015o=Eֶ\u007f\u001d,+;UBW+=u";
      j[119] = "DAd\u001a\u0000\u0000\u001aX;Y>\u001aYR}\tb\u0002iNo\nS\u001f#Qz\u0000\u000e\t_\u0002{_ReSMd\u0015B\u0002\u0012Yx_>[J\u000bq\nZ]SQhd";
      j[120] = "g\u0012~%u63\u001c`2\u001b2^\u00188\"|k4\u0018~'q[;Fi/+1;\u0000l\"\u001b";
      j[121] = "|5\u0007Kn~(;\u0019\\\u0000ŻEj\u0000_~|x \u0007I0";
      j[122] = "|\u0005RxI\b(\u000bLo'ŖEPHoX\u0003!TOu@";
      j[123] = "\u0016lpm\u0014o\u00021lv.yg-pg\\o\u0005jld\u0010U\u001b1y|\u00147\\-z0.";
      j[124] = "=`[\t5)o/\n4c-p\u000f\nPq-\f/_^a0v(\u001fY\f";
      j[125] = "+\u0013\u001b'[\u0018\u007f\u001d\u000505ɱ\u0012F\u00010J\u0013vB\u0006*R";
      j[126] = "x\u000eAu7z3\u0018\u001c\u007f\ft8\u001e\u0019(ewBNB<vo,K\u0011$o\u0013";
      j[127] = "u4\u0005>\u0019U>\"X4\"r\u000b\u0001`\u0005\u0018@vs\u0007lSV+y";
      j[128] = "E4,\u0001P;So#\u0006 .V`1\u0010g>?8v\u000fZ,Q=%\u0017CPE4,\u0001P;So#\u0006 ";
      j[129] = "XyHz\u00182\fwVmvӜa,Rm\t9\u0005(Uw\u0011";
      j[130] = "O1\u0018 KH\b%Hb,N\u001e6};H\\\u001eJ\u001e3R\u001c\u0017/\u001d<JDs";
      j[131] = "\u001e,#\u0013x<M>*\u0011\u00165\u001f<#\u0006z\u0007HpzZ'PNz1\u001bj>K))\u0002\u0016lH29\u001dxi\u001b* a*j\u0000:?\u000f/9\u0018#C";
      j[132] = "?\u001aR2\u0016,k\u0014L%xđ\u0006EU&\u0006.;\u000fR0H";
      j[133] = "q2a\\\u0003\f#}0aA\b<Y0\u0000\\\u000f'|Y\u000bA\u0006)f`\rD\u000b>\u0003hP\u0002Xyj:\u001fSe";
      j[134] = "uD)~\u001dX/Gq5N2)\u0011h'G^\u001bF.v\u0018\u000fL\u0016-\"\u001f[p\u0002y*]2&EqxI\u000e2\u0011y: Xu\u0019+.\u001cL!\u0011iG\u001e[t\fz#\u0018B.\u0015\u0014";
      j[135] = "dD'Z]\u000f0J9M3Ψ]\u001b NM\r`Q'X\u0003";
      j[136] = "Ll4\"\u0006h\u0018b*5hӜu336\u0016jHy4 X";
      j[137] = "hOS_G\u0014k\u0015IU;\u001b|@\"Q\u0002\u001b>M\u001eEV\u0013|$KPJ\u001a}NH\nP\u0010\u0001";
      j[138] = "\u001f*\u0010\u0013\u0007PL*\u0012\u0014yВs(\u0019U\t\u0006\u0017.\u0000\u000f\u0010h";
      j[139] = "}I\u001b\u001cD>)G\u0005\u000b*ɜD\u0016\u001c\bT<y\\\u001b\u001e\u001a";
      j[140] = "vx+V\"<\"v5ALœO',B2>rm+T|";
      j[141] = "Y.\u0003V u\r \u001dANϹ`q\u0004B0w];\u0003T~";
      j[142] = "6R@-\u0006\u001c6\u0017\u0013{\u0018,a\n\u0011v\u0015{2[E*y\u00156WCmI\u0015s\u0004\u0015s";
      j[143] = "2}0]\u0011F=k<\u001di\u00193o>L>Lc;d \u0003N7=3\u001c\u0017\u001a?\u007f";
      j[144] = "};7\n\u001d8)5)\u001dsƐDe{_Nl-74\u000e";
      j[145] = "E2GY4}L5G\u0012o\u001cş\u000b\u001dZ8\"\u0006bY\f0c@\u000b";
      j[146] = "p\u000f\u0014M>\u001e4Y\u001c\fxw'T\u0015\u0017( w\fHIDNsYF\t-\n%Q\u0007O";
      j[147] = "\u0019\u0016(r+\u0007J\u0016*uUՋu@3o<ZLF6b+?\u001f\u0013-3<\u0003\u000bG%qU\u0003OX2p;\u0006\u001c@+\f?D\u0016C-59A\u001bTH0oM\u000fV&5<U\u0016*\"w6V\u0010\u0013$r;Au@3o<ZLF6b+?\u001f\u0013-3<\u0003\u000bG%qUULOweiA\u0018G5\f7D\u0011\u001a$pdENFH";
      j[148] = "T#\u0019+|!\u0000-\u0007<\u0012Ϩmv\u0003<m*\tr\u0004&u";
      j[149] = "V66\u001cw:\u00028(\u000b\u0019ғo5w\u0011g)Wfw\u0013`";
      j[150] = "\u000e\"~\u0006^v\u0017cn\u0018>Ӱmy|\u0004Yr\u0012%y\rC";
      j[151] = "E\u0019J*,!\u0011\u0017T=BǏ|FM><#A\fJ(r";
      j[152] = "\u0012\u001d4r;;F\u0013*eUˁ+B3f+9\u0016\b4pe";
      j[153] = "*9]g:K%/Q'B\u0014++Sv\u0015A{}\u000e\u001a(C/y^&<\u0017';";
      j[154] = "uG\u000ew\u001cep\\\u00116{:\u007fP(h\u001a;uV\u0010I\u0015;iA\tG\u001f4}J\u0010c\u001d)\u0012\u0010O|\u0001)|\u0015\u001cd\u0018U";
      j[155] = "Q8\u0010\rT<Q~\u0015\u0000d?Xo!\u0017\u001c.Nn\u0001\u0011\t:4fA\u0000\u0003f^f\u0007\u0005\u000eV\njB\u001a\n2\fs\u0018\u0003d";
      j[156] = "z\u0007VH8z$BV\u001c?\u0005-X]\u0010|[*XG\u0014\u0000ozY\u0005\u0010<{.QGy";
      j[157] = "UOqEB(ODkM%n]\\PBLy]ZOCJuL[\u000b@^q\u0000Lw\u0013_.\\ 5K\u001de^D3RG|0";
      j[158] = " (>*wFt& =\u0019d\u0019!x:a\u0017c|s~(";
      j[159] = "QNi\u0019#\\Q\u000b:O=l\u0005\u000e(O8\u0017hJ4Xa\b\rI;@9l\u0002\f6O9U\u0004\t;X\\";
      j[160] = ")2E\u000f\u0019-&$IOay$1O\u0015\rKwu\u0011Ba%s!\u0011\b\ba%)PNa";
      j[161] = "FRx\u001e}uIDt^\u0005*G@v\u000fR\u007f\u0017\u0016(co}C\u0012{_{)KP";
      j[162] = "3e\u0016G=w<s\u001a\u0007E#>f\u001c])\u0011n+M\nE\u007fj&CEu\u007f/u\u0015[E\u007fh\u007f\u0003\u0007)6c&\u001eWE";
      j[163] = "fZS\u0006{=c\u0014B\u001a$O%\bK\u0019z52#U\u0002]2;\u00012Yz1b\u0001WZu):e\u000f\u0005er;\u0000\f\n}*_";
      j[164] = "|pbvC'(~|a-ϧE/ebS%xebt\u001d";
      j[165] = "fQD\u0014\u0014'fE]\fw0\u007fD@\u0011 g!\u0013\u0018}\u0017!tT\\L\u00187x\u0014";
      j[166] = "^+=\b\u0002\u0006\u0006w4O^eK\u0013y\u0016T\u0017]q>\nW[goe\u001fO_\u0005(y\u001c\u0003e";
      j[167] = "]pr(UrRf~h-&Psx2A\u0014\u00037$e-\u007f\u0007}b)CzTe{U";
      j[168] = "}BU\u001dUVm\u0010\u0012\u001bnό\u0002T\f\f\u001c\u000b`\u0013\u0010\u000fP1<AT\u0015\u0000U:X\u000e\fn";
      j[169] = "\u0014$U$z\u000e\u0002\u007fZ#\n\u0004\bhk1n\u0018\u0003\u0014\tbx\u001f\u0012z\f1`\u0006n";
      j[170] = "qG\r\u001d\r\u0012u@\u0017\u0005k\r&\\)\u0003\u0010\u0017!A\u0013\u0003\u0017\u0007K\u0019G\\\u000f\u0007,\u001d\u000fR\u0006\u0018K\u001a\u0010\u0018\u0014\u0010/\u001e\u0017\u0002\fv";
      j[171] = "HS\u0003UizAT\u0003\u001e2\u001bĒj\n\u0017jr\u0014S\f\u0012geq";
      j[172] = "hc5=Qz<m+*?óQ6/*@q52(0X";
      j[173] = "}6\u00018t\u001cr \rx\fHp5\u000b\"`z#pRx\fGf*\u0002 5Ac'\u0015E";
      j[174] = "E\u0001mo4k\u0011\u000fsxZś|Twx%`\u0018Ppb=";
      j[175] = "9\u00117\nf\u0019j\u00115\r\u0018ğUV>\u001da\u001f%A/\u0019e!";
      j[176] = "%_$@H!qQ:W&ɟ\u001c\u0000#TX#!J$B\u0016";
      j[177] = "e^\u0007\u001cw\u00181P\u0019\u000b\u0019ˣ\\\u000b\u001d\u000bf\u00138\u000f\u001a\u0011~";
      j[178] = "aHG'\u001ah5FY0tǕX\u001d]0\u000bc<\u0019Z*\u0013";
      j[179] = "\\}kw80\u00146}fr\u000f?\u0001AV\u0007Ueu6v'}Z=}`67";
      j[180] = "y>I\u00118'$5\rX\u0004&{d_\u0004\u0004?da\u0004\u0005xle>Xi";
      j[181] = "uF{-V7!He:8ӈL\u0019|9F5qS{/\b";
      j[182] = "G=6{6pHg8)N{G!3*(lf:,*\u000bq^?(<NtV<..1(S54G";
      j[183] = "N#\u0006:nm\u0014 ^q=\u0007\u0012vGc4k !\u00012k8w\"\u000688\u007f\rw\u0004h)dw%R;#i\u0013#Ka:\u0007";
      j[184] = "y7loX\u001cv!`/ Ht4fuLz'p;\" \u0014 t9m\u0010\u0014e'os ";
      j[185] = "-Eh\u0001]xk\u0013e\u0019$v4qf\u000eEc5P\u000f\u000e[e>R6\u0002O:2+c\u001dKg*\u0012o\t\u0014kS";
      j[186] = "&\u000b\u000f7h*r\u0005\u0011 \u0006Ѫ\u001f\u0006\t>6+cU\baj";
      j[187] = "S\n\u0002=YdTJ\u0005PFsQl'\u001a)\"\u0017D\u0012,G'D\\\u000bP";
      j[188] = "m=0xFBb+<8>\u0016`>:bR$6|f8\u0003sg{?:WOs/7x>";
      j[189] = "\u0012\u0015:0DY\u0002G}6\u007fձm\u0003c!\r\u0004\u000fD\u007f\"A>";
      j[190] = "';r\u001bB?:%`Z|ՒH+iB\u001c<**u\u0013\u0015]v=4R\u00129p$nK|";
      j[191] = "Oo%;\u00188K>ft\rA\u001821n\u0006\u0016Jkc3TAOo%;\u00188K>ft\r";
      j[192] = "X\u001d%dZ(W\u000b)$\"|U\u001e/~NN\u0003\\s$\u001e\u0019R[*&K%F\u000f\"d\"";
      j[193] = "K\u00141uf?N\u000f.4\u0001dV\u0012#plEQ\u0011$a{\u000f\u0015\u0016vlh3K\u000e(hh\u000f\u0010E8v}a\u0015\u0016 o\u0001k@\u0018-e~7E\u00117\fg4Q\u0007vv:?\u0015NJ";
      j[194] = "vQAO\r\br\u0000\u0002\u0000\u0018q5\nD\u0017\u0003\u0010(\u000bt\u0013\u0010\u000b\"\u0000C~\u0015H*RQB\u0001\u001c\"\u00108GB\u0015!\t\u0004\u001c\u0005\u000e~\n8";
      j[195] = "vX\u0014DsK\"V\nS\u001dՇO\r\u000eSb@+\t\tIz";
      j[196] = "\t\u0017 \u00025|Z\u0005)\u0000[u\b\u0007 \u00177G\\F{Og\u0010\t\u0004/\u001d\")\u0005\u0010p\u0011[z\\\u001e\u007f\u0019gn\b\u0016=p";
      j[197] = "$1_F\u0018/p?AQvш\u001dnXR\b- $_DF";
      j[198] = "OYatWV\u001bW\u007fc9Χv\f{cF]\u0012\b|y^";
      j[199] = "@\u001dR{1}\u0014\u0013Ll_ԽyBUo!\u007fD\bRyo";
      j[200] = "U<\u001c&av\u00142\u0006q\u0003uO[\u0000ccyG\"\u0000wza";
      j[201] = "\u0018\u001bVTw\u000e\u001bAL^\u000b\u0002\u0016\nBYo\u0005\u0003\u001d'Y`\u0015\u0015\fMZ:\u000f\u001fp";
      j[202] = "`\u0016|\n\r*4\u0018b\u001dc\u05cbYI{\u001e\u001d(d\u0003|\bS";
      j[203] = "\u0019o$\u001eb$Ma:\t\fŏ 0#\nr&\u001dz$\u001c<";
      j[204] = "N`\u0002ph`\u0019`Fz\u0018vNm{0f|Rm\u001cqr`\u0018\u0011";
      j[205] = "\u0015\u0003)k_MA\r7|1ɮ,V3|NFHR4fV";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4]);
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     j[var4] = var13;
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
               var12 = D(561021241716418L, 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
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
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(561021241716418L, 0L);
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
                     j[var4] = var19;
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
               var23 = D(561021241716418L, 0L);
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
         if (var8 != 205 && var8 != 't' && var8 != 221 && var8 != 'J') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'c') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 254) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 205) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 't') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 221) {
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

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_B1E7B6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
