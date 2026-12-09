package org.rusherhack.client.impl;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.RenderSystem;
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
import java.util.function.BiConsumer;
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_10366;
import net.minecraft.class_11286;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_243;
import net.minecraft.class_4184;
import org.joml.Matrix4f;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.render.IMixinGameRenderer;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.system.Colors$ColorMode;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_6E2431 extends ToggleableModule {
   private final BooleanSetting R;
   private final EnumSetting<Enum_742A29> և;
   private final EnumSetting<Enum_9B63DF> Ť;
   private final NullSetting ξ;
   private final EnumSetting<Colors$ColorMode> ª;
   private final BooleanSetting ώ;
   private final BooleanSetting ΰ;
   public final NumberSetting<Float> Җ;
   private final BooleanSetting Ė;
   public static Module_6E2431 ʐ;
   public final NumberSetting<Integer> Ȓ;
   private final BooleanSetting ɋ;
   private final BooleanSetting ӌ;
   private final BooleanSetting Á;
   private final BooleanSetting Ƚ;
   private final BooleanSetting ӿ;
   private final BooleanSetting ѫ;
   private final BooleanSetting Ԗ;
   private final BooleanSetting Ѧ;
   private static class_11286 Έ;
   private static final long a = C_D10D50.a(925507490191088081L, -1370856837892073671L, MethodHandles.lookup().lookupClass()).a(67357360656463L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[159];
   private static final String[] k = new String[159];

   private boolean Ȩ(class_1297 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_6E2431.a J
      // 003: ldc2_w 20743645545203
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -2462177821709924452
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w -2461913495649579064
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 021: ldc2_w -2461665857622653012
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual net/minecraft/class_310.method_1560 ()Lnet/minecraft/class_1297;
      // 02a: ldc2_w -2456724464317084879
      // 02d: lload 2
      // 02e: pop2
      // 02f: pop2
      // 030: invokevirtual net/minecraft/class_1297.equals (Ljava/lang/Object;)Z
      // 033: aload 4
      // 035: ifnull 063
      // 038: ifeq 05f
      // 03b: goto 04b
      // 03e: ldc2_w -2462241828981922776
      // 041: lload 2
      // 042: pop2
      // 043: pop2
      // 044: checkcast net/minecraft/class_151
      // 047: invokestatic org/rusherhack/client/impl/Module_6E2431.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04a: athrow
      // 04b: bipush 3
      // 04c: bipush 3
      // 04d: ixor
      // 04e: bipush 1
      // 04f: dup
      // 050: pop2
      // 051: ireturn
      // 052: ldc2_w -2462241828981922776
      // 055: lload 2
      // 056: pop2
      // 057: pop2
      // 058: checkcast net/minecraft/class_151
      // 05b: invokestatic org/rusherhack/client/impl/Module_6E2431.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05e: athrow
      // 05f: aload 0
      // 060: instanceof net/minecraft/class_1657
      // 063: aload 4
      // 065: ifnull 1fa
      // 068: ifeq 1e4
      // 06b: goto 07b
      // 06e: ldc2_w -2462241828981922776
      // 071: lload 2
      // 072: pop2
      // 073: pop2
      // 074: checkcast net/minecraft/class_151
      // 077: invokestatic org/rusherhack/client/impl/Module_6E2431.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07a: athrow
      // 07b: aload 0
      // 07c: instanceof net/minecraft/class_746
      // 07f: aload 4
      // 081: ifnull 107
      // 084: goto 094
      // 087: ldc2_w -2462241828981922776
      // 08a: lload 2
      // 08b: pop2
      // 08c: pop2
      // 08d: checkcast net/minecraft/class_151
      // 090: invokestatic org/rusherhack/client/impl/Module_6E2431.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 093: athrow
      // 094: ifeq 0d4
      // 097: goto 0a7
      // 09a: ldc2_w -2462241828981922776
      // 09d: lload 2
      // 09e: pop2
      // 09f: pop2
      // 0a0: checkcast net/minecraft/class_151
      // 0a3: invokestatic org/rusherhack/client/impl/Module_6E2431.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a6: athrow
      // 0a7: aload 1
      // 0a8: ldc2_w -2456107949116720118
      // 0ab: lload 2
      // 0ac: pop2
      // 0ad: pop2
      // 0ae: getfield org/rusherhack/client/impl/Module_6E2431.ӿ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0b1: ldc2_w -2456340194493562604
      // 0b4: lload 2
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0ba: checkcast java/lang/Boolean
      // 0bd: ldc2_w -2458126868920717547
      // 0c0: lload 2
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0c6: ireturn
      // 0c7: ldc2_w -2462241828981922776
      // 0ca: lload 2
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: checkcast net/minecraft/class_151
      // 0d0: invokestatic org/rusherhack/client/impl/Module_6E2431.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d3: athrow
      // 0d4: ldc2_w -2458429361260784848
      // 0d7: lload 2
      // 0d8: pop2
      // 0d9: pop2
      // 0da: getstatic org/rusherhack/client/џ.π Lorg/rusherhack/client/џ;
      // 0dd: ldc2_w -2455589932659213730
      // 0e0: lload 2
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: invokevirtual org/rusherhack/client/C_D4316F.Ӗ ()Lorg/rusherhack/client/impl/C_188B1C;
      // 0e6: aload 0
      // 0e7: ldc2_w -2457130655874457589
      // 0ea: lload 2
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: invokevirtual net/minecraft/class_1297.method_5477 ()Lnet/minecraft/class_2561;
      // 0f0: ldc2_w -2455228627393730055
      // 0f3: lload 2
      // 0f4: pop2
      // 0f5: pop2
      // 0f6: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 0fb: ldc2_w -2450813121002289642
      // 0fe: lload 2
      // 0ff: pop2
      // 100: pop2
      // 101: checkcast java/lang/String
      // 104: invokevirtual org/rusherhack/client/impl/C_188B1C.isFriend (Ljava/lang/String;)Z
      // 107: aload 4
      // 109: ifnull 17f
      // 10c: ifeq 14c
      // 10f: goto 11f
      // 112: ldc2_w -2462241828981922776
      // 115: lload 2
      // 116: pop2
      // 117: pop2
      // 118: checkcast net/minecraft/class_151
      // 11b: invokestatic org/rusherhack/client/impl/Module_6E2431.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 11e: athrow
      // 11f: aload 1
      // 120: ldc2_w -2462031749942622376
      // 123: lload 2
      // 124: pop2
      // 125: pop2
      // 126: getfield org/rusherhack/client/impl/Module_6E2431.Á Lorg/rusherhack/core/setting/BooleanSetting;
      // 129: ldc2_w -2456340194493562604
      // 12c: lload 2
      // 12d: pop2
      // 12e: pop2
      // 12f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 132: checkcast java/lang/Boolean
      // 135: ldc2_w -2458126868920717547
      // 138: lload 2
      // 139: pop2
      // 13a: pop2
      // 13b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 13e: ireturn
      // 13f: ldc2_w -2462241828981922776
      // 142: lload 2
      // 143: pop2
      // 144: pop2
      // 145: checkcast net/minecraft/class_151
      // 148: invokestatic org/rusherhack/client/impl/Module_6E2431.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14b: athrow
      // 14c: ldc2_w -2458429361260784848
      // 14f: lload 2
      // 150: pop2
      // 151: pop2
      // 152: getstatic org/rusherhack/client/џ.π Lorg/rusherhack/client/џ;
      // 155: ldc2_w -2455589932659213730
      // 158: lload 2
      // 159: pop2
      // 15a: pop2
      // 15b: invokevirtual org/rusherhack/client/C_D4316F.Ӗ ()Lorg/rusherhack/client/impl/C_188B1C;
      // 15e: aload 0
      // 15f: ldc2_w -2457130655874457589
      // 162: lload 2
      // 163: pop2
      // 164: pop2
      // 165: invokevirtual net/minecraft/class_1297.method_5477 ()Lnet/minecraft/class_2561;
      // 168: ldc2_w -2455228627393730055
      // 16b: lload 2
      // 16c: pop2
      // 16d: pop2
      // 16e: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 173: ldc2_w -2461740964405078240
      // 176: lload 2
      // 177: pop2
      // 178: pop2
      // 179: checkcast java/lang/String
      // 17c: invokevirtual org/rusherhack/client/impl/C_188B1C.isEnemy (Ljava/lang/String;)Z
      // 17f: aload 4
      // 181: ifnull 1e3
      // 184: ifeq 1c4
      // 187: goto 197
      // 18a: ldc2_w -2462241828981922776
      // 18d: lload 2
      // 18e: pop2
      // 18f: pop2
      // 190: checkcast net/minecraft/class_151
      // 193: invokestatic org/rusherhack/client/impl/Module_6E2431.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 196: athrow
      // 197: aload 1
      // 198: ldc2_w -2462417618684766375
      // 19b: lload 2
      // 19c: pop2
      // 19d: pop2
      // 19e: getfield org/rusherhack/client/impl/Module_6E2431.ɋ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1a1: ldc2_w -2456340194493562604
      // 1a4: lload 2
      // 1a5: pop2
      // 1a6: pop2
      // 1a7: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1aa: checkcast java/lang/Boolean
      // 1ad: ldc2_w -2458126868920717547
      // 1b0: lload 2
      // 1b1: pop2
      // 1b2: pop2
      // 1b3: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1b6: ireturn
      // 1b7: ldc2_w -2462241828981922776
      // 1ba: lload 2
      // 1bb: pop2
      // 1bc: pop2
      // 1bd: checkcast net/minecraft/class_151
      // 1c0: invokestatic org/rusherhack/client/impl/Module_6E2431.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c3: athrow
      // 1c4: aload 1
      // 1c5: ldc2_w -2454763299766467645
      // 1c8: lload 2
      // 1c9: pop2
      // 1ca: pop2
      // 1cb: getfield org/rusherhack/client/impl/Module_6E2431.ӌ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1ce: ldc2_w -2456340194493562604
      // 1d1: lload 2
      // 1d2: pop2
      // 1d3: pop2
      // 1d4: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1d7: checkcast java/lang/Boolean
      // 1da: ldc2_w -2458126868920717547
      // 1dd: lload 2
      // 1de: pop2
      // 1df: pop2
      // 1e0: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1e3: ireturn
      // 1e4: ldc2_w -2462801146711449370
      // 1e7: lload 2
      // 1e8: pop2
      // 1e9: pop2
      // 1ea: getstatic org/rusherhack/client/impl/Module_78B2C1.ҹ Lorg/rusherhack/client/impl/Module_78B2C1;
      // 1ed: aload 0
      // 1ee: ldc2_w -2458718850139527531
      // 1f1: lload 2
      // 1f2: pop2
      // 1f3: pop2
      // 1f4: checkcast net/minecraft/class_1297
      // 1f7: invokevirtual org/rusherhack/client/impl/Module_78B2C1.isHostileMob (Lnet/minecraft/class_1297;)Z
      // 1fa: aload 4
      // 1fc: ifnull 255
      // 1ff: ifeq 23f
      // 202: goto 212
      // 205: ldc2_w -2462241828981922776
      // 208: lload 2
      // 209: pop2
      // 20a: pop2
      // 20b: checkcast net/minecraft/class_151
      // 20e: invokestatic org/rusherhack/client/impl/Module_6E2431.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 211: athrow
      // 212: aload 1
      // 213: ldc2_w -2461448819280285845
      // 216: lload 2
      // 217: pop2
      // 218: pop2
      // 219: getfield org/rusherhack/client/impl/Module_6E2431.ѫ Lorg/rusherhack/core/setting/BooleanSetting;
      // 21c: ldc2_w -2456340194493562604
      // 21f: lload 2
      // 220: pop2
      // 221: pop2
      // 222: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 225: checkcast java/lang/Boolean
      // 228: ldc2_w -2458126868920717547
      // 22b: lload 2
      // 22c: pop2
      // 22d: pop2
      // 22e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 231: ireturn
      // 232: ldc2_w -2462241828981922776
      // 235: lload 2
      // 236: pop2
      // 237: pop2
      // 238: checkcast net/minecraft/class_151
      // 23b: invokestatic org/rusherhack/client/impl/Module_6E2431.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 23e: athrow
      // 23f: ldc2_w -2462801146711449370
      // 242: lload 2
      // 243: pop2
      // 244: pop2
      // 245: getstatic org/rusherhack/client/impl/Module_78B2C1.ҹ Lorg/rusherhack/client/impl/Module_78B2C1;
      // 248: aload 0
      // 249: ldc2_w -2457028726284405122
      // 24c: lload 2
      // 24d: pop2
      // 24e: pop2
      // 24f: checkcast net/minecraft/class_1297
      // 252: invokevirtual org/rusherhack/client/impl/Module_78B2C1.isNeutralMob (Lnet/minecraft/class_1297;)Z
      // 255: aload 4
      // 257: ifnull 2b0
      // 25a: ifeq 29a
      // 25d: goto 26d
      // 260: ldc2_w -2462241828981922776
      // 263: lload 2
      // 264: pop2
      // 265: pop2
      // 266: checkcast net/minecraft/class_151
      // 269: invokestatic org/rusherhack/client/impl/Module_6E2431.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 26c: athrow
      // 26d: aload 1
      // 26e: ldc2_w -2462717951067242589
      // 271: lload 2
      // 272: pop2
      // 273: pop2
      // 274: getfield org/rusherhack/client/impl/Module_6E2431.Ԗ Lorg/rusherhack/core/setting/BooleanSetting;
      // 277: ldc2_w -2456340194493562604
      // 27a: lload 2
      // 27b: pop2
      // 27c: pop2
      // 27d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 280: checkcast java/lang/Boolean
      // 283: ldc2_w -2458126868920717547
      // 286: lload 2
      // 287: pop2
      // 288: pop2
      // 289: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 28c: ireturn
      // 28d: ldc2_w -2462241828981922776
      // 290: lload 2
      // 291: pop2
      // 292: pop2
      // 293: checkcast net/minecraft/class_151
      // 296: invokestatic org/rusherhack/client/impl/Module_6E2431.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 299: athrow
      // 29a: ldc2_w -2462801146711449370
      // 29d: lload 2
      // 29e: pop2
      // 29f: pop2
      // 2a0: getstatic org/rusherhack/client/impl/Module_78B2C1.ҹ Lorg/rusherhack/client/impl/Module_78B2C1;
      // 2a3: aload 0
      // 2a4: ldc2_w -2455689925796305766
      // 2a7: lload 2
      // 2a8: pop2
      // 2a9: pop2
      // 2aa: checkcast net/minecraft/class_1297
      // 2ad: invokevirtual org/rusherhack/client/impl/Module_78B2C1.isPassiveMob (Lnet/minecraft/class_1297;)Z
      // 2b0: aload 4
      // 2b2: ifnull 30b
      // 2b5: ifeq 2f5
      // 2b8: goto 2c8
      // 2bb: ldc2_w -2462241828981922776
      // 2be: lload 2
      // 2bf: pop2
      // 2c0: pop2
      // 2c1: checkcast net/minecraft/class_151
      // 2c4: invokestatic org/rusherhack/client/impl/Module_6E2431.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2c7: athrow
      // 2c8: aload 1
      // 2c9: ldc2_w -2455093919830466930
      // 2cc: lload 2
      // 2cd: pop2
      // 2ce: pop2
      // 2cf: getfield org/rusherhack/client/impl/Module_6E2431.Ƚ Lorg/rusherhack/core/setting/BooleanSetting;
      // 2d2: ldc2_w -2456340194493562604
      // 2d5: lload 2
      // 2d6: pop2
      // 2d7: pop2
      // 2d8: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2db: checkcast java/lang/Boolean
      // 2de: ldc2_w -2458126868920717547
      // 2e1: lload 2
      // 2e2: pop2
      // 2e3: pop2
      // 2e4: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 2e7: ireturn
      // 2e8: ldc2_w -2462241828981922776
      // 2eb: lload 2
      // 2ec: pop2
      // 2ed: pop2
      // 2ee: checkcast net/minecraft/class_151
      // 2f1: invokestatic org/rusherhack/client/impl/Module_6E2431.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2f4: athrow
      // 2f5: ldc2_w -2462801146711449370
      // 2f8: lload 2
      // 2f9: pop2
      // 2fa: pop2
      // 2fb: getstatic org/rusherhack/client/impl/Module_78B2C1.ҹ Lorg/rusherhack/client/impl/Module_78B2C1;
      // 2fe: aload 0
      // 2ff: ldc2_w -2455329578780565955
      // 302: lload 2
      // 303: pop2
      // 304: pop2
      // 305: checkcast net/minecraft/class_1297
      // 308: invokevirtual org/rusherhack/client/impl/Module_78B2C1.isVehicleEntity (Lnet/minecraft/class_1297;)Z
      // 30b: aload 4
      // 30d: ifnull 354
      // 310: ifeq 350
      // 313: goto 323
      // 316: ldc2_w -2462241828981922776
      // 319: lload 2
      // 31a: pop2
      // 31b: pop2
      // 31c: checkcast net/minecraft/class_151
      // 31f: invokestatic org/rusherhack/client/impl/Module_6E2431.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 322: athrow
      // 323: aload 1
      // 324: ldc2_w -2456179862878310094
      // 327: lload 2
      // 328: pop2
      // 329: pop2
      // 32a: getfield org/rusherhack/client/impl/Module_6E2431.ΰ Lorg/rusherhack/core/setting/BooleanSetting;
      // 32d: ldc2_w -2456340194493562604
      // 330: lload 2
      // 331: pop2
      // 332: pop2
      // 333: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 336: checkcast java/lang/Boolean
      // 339: ldc2_w -2458126868920717547
      // 33c: lload 2
      // 33d: pop2
      // 33e: pop2
      // 33f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 342: ireturn
      // 343: ldc2_w -2462241828981922776
      // 346: lload 2
      // 347: pop2
      // 348: pop2
      // 349: checkcast net/minecraft/class_151
      // 34c: invokestatic org/rusherhack/client/impl/Module_6E2431.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 34f: athrow
      // 350: aload 0
      // 351: instanceof net/minecraft/class_1511
      // 354: aload 4
      // 356: ifnull 39d
      // 359: ifeq 399
      // 35c: goto 36c
      // 35f: ldc2_w -2462241828981922776
      // 362: lload 2
      // 363: pop2
      // 364: pop2
      // 365: checkcast net/minecraft/class_151
      // 368: invokestatic org/rusherhack/client/impl/Module_6E2431.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 36b: athrow
      // 36c: aload 1
      // 36d: ldc2_w -2462101951607354795
      // 370: lload 2
      // 371: pop2
      // 372: pop2
      // 373: getfield org/rusherhack/client/impl/Module_6E2431.Ѧ Lorg/rusherhack/core/setting/BooleanSetting;
      // 376: ldc2_w -2456340194493562604
      // 379: lload 2
      // 37a: pop2
      // 37b: pop2
      // 37c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 37f: checkcast java/lang/Boolean
      // 382: ldc2_w -2458126868920717547
      // 385: lload 2
      // 386: pop2
      // 387: pop2
      // 388: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 38b: ireturn
      // 38c: ldc2_w -2462241828981922776
      // 38f: lload 2
      // 390: pop2
      // 391: pop2
      // 392: checkcast net/minecraft/class_151
      // 395: invokestatic org/rusherhack/client/impl/Module_6E2431.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 398: athrow
      // 399: aload 0
      // 39a: instanceof net/minecraft/class_1542
      // 39d: aload 4
      // 39f: ifnull 3e6
      // 3a2: ifeq 3e2
      // 3a5: goto 3b5
      // 3a8: ldc2_w -2462241828981922776
      // 3ab: lload 2
      // 3ac: pop2
      // 3ad: pop2
      // 3ae: checkcast net/minecraft/class_151
      // 3b1: invokestatic org/rusherhack/client/impl/Module_6E2431.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b4: athrow
      // 3b5: aload 1
      // 3b6: ldc2_w -2457383341968443745
      // 3b9: lload 2
      // 3ba: pop2
      // 3bb: pop2
      // 3bc: getfield org/rusherhack/client/impl/Module_6E2431.Ė Lorg/rusherhack/core/setting/BooleanSetting;
      // 3bf: ldc2_w -2456340194493562604
      // 3c2: lload 2
      // 3c3: pop2
      // 3c4: pop2
      // 3c5: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3c8: checkcast java/lang/Boolean
      // 3cb: ldc2_w -2458126868920717547
      // 3ce: lload 2
      // 3cf: pop2
      // 3d0: pop2
      // 3d1: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 3d4: ireturn
      // 3d5: ldc2_w -2462241828981922776
      // 3d8: lload 2
      // 3d9: pop2
      // 3da: pop2
      // 3db: checkcast net/minecraft/class_151
      // 3de: invokestatic org/rusherhack/client/impl/Module_6E2431.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3e1: athrow
      // 3e2: bipush 0
      // 3e3: bipush 1
      // 3e4: dup
      // 3e5: pop2
      // 3e6: ireturn
   }

   private static class_11286 Ɯ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_6E2431.a J
      // 03: ldc2_w 64350113263906
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w 7927951676044555341
      // 0b: lload 0
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 11: astore 2
      // 12: ldc2_w 7927235438413606477
      // 15: lload 0
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/impl/Module_6E2431.Έ Lnet/minecraft/class_11286;
      // 1b: aload 2
      // 1c: ifnull 75
      // 1f: ifnonnull 6c
      // 22: goto 32
      // 25: ldc2_w 7927870542858098681
      // 28: lload 0
      // 29: pop2
      // 2a: pop2
      // 2b: checkcast net/minecraft/class_151
      // 2e: invokestatic org/rusherhack/client/impl/Module_6E2431.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 31: athrow
      // 32: new net/minecraft/class_11286
      // 35: dup
      // 36: sipush 18222
      // 39: ldc2_w 1734439758026231615
      // 3c: lload 0
      // 3d: lxor
      // 3e: pop2
      // 3f: pop
      // 40: ldc_w "`OaRwHz[qQMN`[q_`IMO|X}Xp_v"
      // 43: ldc2_w 7927555868568461420
      // 46: lload 0
      // 47: pop2
      // 48: pop2
      // 49: checkcast java/lang/String
      // 4c: pop
      // 4d: ldc_w "rusherhack_tracers_unbobbed"
      // 50: invokespecial net/minecraft/class_11286.<init> (Ljava/lang/String;)V
      // 53: ldc2_w 7927235438413606477
      // 56: lload 0
      // 57: pop2
      // 58: pop2
      // 59: putstatic org/rusherhack/client/impl/Module_6E2431.Έ Lnet/minecraft/class_11286;
      // 5c: goto 6c
      // 5f: ldc2_w 7927870542858098681
      // 62: lload 0
      // 63: pop2
      // 64: pop2
      // 65: checkcast net/minecraft/class_151
      // 68: invokestatic org/rusherhack/client/impl/Module_6E2431.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6b: athrow
      // 6c: ldc2_w 7927235438413606477
      // 6f: lload 0
      // 70: pop2
      // 71: pop2
      // 72: getstatic org/rusherhack/client/impl/Module_6E2431.Έ Lnet/minecraft/class_11286;
      // 75: areturn
   }

   static {
      long var20 = a ^ 79488684380158L;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var20 << var12 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[21];
      int var16 = 0;
      String var15 = "Ý \u001fÝ¸¶p\u009eQ]\u007fÊ\u0087\u001c¡;\u0011É%òíä[Ð °LRÌ\u0082æ¢\u0018/iÐ¼\u0012h\u0094È\u001b\u0080RaYw\u0002ñ\u0010IQ»/Êñh\u0010a\u0088]üà~¤ª¿¯\u0080Ì\u001d\\\u0092\n\u0018'5Ñ\u001fûô\u009c@þ>ªc@/+¶ \u0090û\u008fé\u0018\u008a£\u0010ïÆF6¶õ\u001fhSª\tö¨\u00006@\u0010|\u0017±V¤ÔE^\u0081æ\u007f-7ºÚî -\u009eÇ¤§!>}åª\rö\u008d³\u0091\u0093tÙp\u0083X\u0002\bÝ +bÒÛbËÄ\u0010rdYIÔÝ¸q±Á¤Màö7ý\u0018³cÀ\u009e\u0083r \u0091\u009aÊRhM8ô«\be²Ð]³m¨\u0018#ô\u007f\u008ej ^LJËu\u001fg\u0080\u0082ý\f{f\u00027}Ùd8×\u0098¸Ý\\O\u001eÁÙ2å\u0012©ïíé\u008d\u0092\u0010H\u0003ôæM}{\u0014þ¢%ó\u0089+a\u0005%½Ø\u00ad\u0081®Ò29ý\bwø\u0013uÌp\u009c×AQ(\u008ft![\u008f\u0013\u0002\u009bbôÿÏ^Ég\u001dýüV\u00935aZøy(Ý\u00850U\u001b\f'\u0013î,KSóø\u0010<±\u0082A\\E\u008c\u009c\u0080,ÌÌ\u008cçÕ, ì\u008fÎ[\u0080ô[dp\bÊÐt\u0003À\u0006H\u0004+\u007f\u0082ßïÁÂ;\u008e1³\u0098¯q\u0010\u008b'PÐV\u00ad\u0003\u0087Ã'\u0097\u009a \u0089nj\u0010\u009e\u0010RÏ\u0010\u0093÷7$Æ\u0015\u0099\u0012\u0012j³\u0010S§Â\u0017 û=\u0091gÍ¿\u008b\u008eÍUÇ\u0010\u0003\u0017\u0084éJÔl\u008c}#\u0084ÇÝ½Ñø \u009c\u009cV\u008adÅ'\u0017ëæD·Û,Ù(\u0004\u0094\u0092Õ9õ¦\räÆ\u0000¤§:\u0017\u0019";
      int var17 = "Ý \u001fÝ¸¶p\u009eQ]\u007fÊ\u0087\u001c¡;\u0011É%òíä[Ð °LRÌ\u0082æ¢\u0018/iÐ¼\u0012h\u0094È\u001b\u0080RaYw\u0002ñ\u0010IQ»/Êñh\u0010a\u0088]üà~¤ª¿¯\u0080Ì\u001d\\\u0092\n\u0018'5Ñ\u001fûô\u009c@þ>ªc@/+¶ \u0090û\u008fé\u0018\u008a£\u0010ïÆF6¶õ\u001fhSª\tö¨\u00006@\u0010|\u0017±V¤ÔE^\u0081æ\u007f-7ºÚî -\u009eÇ¤§!>}åª\rö\u008d³\u0091\u0093tÙp\u0083X\u0002\bÝ +bÒÛbËÄ\u0010rdYIÔÝ¸q±Á¤Màö7ý\u0018³cÀ\u009e\u0083r \u0091\u009aÊRhM8ô«\be²Ð]³m¨\u0018#ô\u007f\u008ej ^LJËu\u001fg\u0080\u0082ý\f{f\u00027}Ùd8×\u0098¸Ý\\O\u001eÁÙ2å\u0012©ïíé\u008d\u0092\u0010H\u0003ôæM}{\u0014þ¢%ó\u0089+a\u0005%½Ø\u00ad\u0081®Ò29ý\bwø\u0013uÌp\u009c×AQ(\u008ft![\u008f\u0013\u0002\u009bbôÿÏ^Ég\u001dýüV\u00935aZøy(Ý\u00850U\u001b\f'\u0013î,KSóø\u0010<±\u0082A\\E\u008c\u009c\u0080,ÌÌ\u008cçÕ, ì\u008fÎ[\u0080ô[dp\bÊÐt\u0003À\u0006H\u0004+\u007f\u0082ßïÁÂ;\u008e1³\u0098¯q\u0010\u008b'PÐV\u00ad\u0003\u0087Ã'\u0097\u009a \u0089nj\u0010\u009e\u0010RÏ\u0010\u0093÷7$Æ\u0015\u0099\u0012\u0012j³\u0010S§Â\u0017 û=\u0091gÍ¿\u008b\u008eÍUÇ\u0010\u0003\u0017\u0084éJÔl\u008c}#\u0084ÇÝ½Ñø \u009c\u009cV\u008adÅ'\u0017ëæD·Û,Ù(\u0004\u0094\u0092Õ9õ¦\räÆ\u0000¤§:\u0017\u0019"
         .length();
      char var14 = 24;
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var15.substring(++var24, var24 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var25.getBytes("ISO-8859-1"));
            String var37 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var37;
                  if ((var24 += var14) >= var17) {
                     b = var18;
                     c = new String[21];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[8];
                     int var3 = 0;
                     String var4 = "H\u009d\u0010w\u009dqñé¨\u0096ð°g\u001aÑ±p\\2\u0000ù±\u0001ýG¾\u0087sÊQ\u0093Ý\u000f\u009cH5AJK¨z\u009e³\u0090\u000f2r¤";
                     int var5 = "H\u009d\u0010w\u009dqñé¨\u0096ð°g\u001aÑ±p\\2\u0000ù±\u0001ýG¾\u0087sÊQ\u0093Ý\u000f\u009cH5AJK¨z\u009e³\u0090\u000f2r¤"
                        .length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var41 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var44 = -1;

                        while (true) {
                           long var8 = var41;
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
                           long var46 = ((long)var10[0] & 255L) << 56
                              | ((long)var10[1] & 255L) << 48
                              | ((long)var10[2] & 255L) << 40
                              | ((long)var10[3] & 255L) << 32
                              | ((long)var10[4] & 255L) << 24
                              | ((long)var10[5] & 255L) << 16
                              | ((long)var10[6] & 255L) << 8
                              | (long)var10[7] & 255L;
                           switch (var44) {
                              case 0:
                                 var28[var10001] = var46;
                                 if (var2 >= var5) {
                                    f = var6;
                                    g = new Integer[8];
                                    long var35 = -3395924760089571183L;
                                    Έ = null;
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var46;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "PC\u009dvØ\u00033â0$ñÆDÆ)¹";
                                 var5 = "PC\u009dvØ\u00033â0$ñÆDÆ)¹".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var41 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var44 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var24);
                  break;
               default:
                  var18[var16++] = var37;
                  if ((var24 += var14) < var17) {
                     var14 = var15.charAt(var24);
                     continue label54;
                  }

                  var15 = "ÁÔ¼(\u008ec¢øÖl\u0083©\u0003KSI\u0010q°ùâ\u0011®ó®ØçJ}Z\t¯d";
                  var17 = "ÁÔ¼(\u008ec¢øÖl\u0083©\u0003KSI\u0010q°ùâ\u0011®ó®ØçJ}Z\t¯d".length();
                  var14 = 16;
                  var24 = -1;
            }

            var25 = var15.substring(++var24, var24 + var14);
            var10001 = 0;
         }
      }
   }

   public Module_6E2431() {
      long var1 = a ^ 68095981847196L;
      int var10016 = 31549;
      long var10017 = 523217288300265608L ^ var1;
      short var156 = 23239;
      long var10018 = 8989486228933550441L ^ var1;
      var10018 = 2141533997038140293L;
      super("Tracers", "Draws lines to entities", ModuleCategory.RENDER);
      short var165 = 25871;
      long var10019 = 6110084454447554238L ^ var1;
      var10019 = 2142114075633341394L;
      String var166 = "w}^w";
      var10019 = 2129390230553633116L;
      this.և = new EnumSetting<>(var166, Enum_742A29.THREE_DIMENSIONAL);
      short var157 = 22188;
      var10018 = 2648633608316366107L ^ var1;
      var10018 = 2128255833651324856L;
      String var158 = "ColorMode";
      var10018 = 2142664752559587654L;
      this.ª = new EnumSetting<>(var158, Colors$ColorMode.DISTANCE);
      var10016 = (short)27867;
      var10017 = 3027959009975244662L ^ var1;
      var10017 = 2142114075633341394L;
      String var151 = "n`[|Ib[`_|Yk";
      int var161 = d<"h">(25230, 2724093360399909572L ^ var1);
      boolean var176 = true;
      var10018 = 2127934551542104360L;
      Integer var162 = var161;
      int var171 = 3 ^ 3;
      boolean var10020 = true;
      var10019 = 2127934551542104360L;
      Integer var172 = var171;
      int var178 = d<"h">(19399, 8243282689276488587L ^ var1);
      boolean var10021 = true;
      long var179 = 2127934551542104360L;
      this.Ȓ = new NumberSetting<>(var151, var162, var172, var178);
      short var10015 = 6613;
      long var152 = 8737224376760525431L ^ var1;
      long var153 = 2128255833651324856L;
      String var145 = "HideF1";
      var10016 = 5 >> 2;
      int var173 = 5 >> 2;
      var10017 = 2129668906038335974L;
      this.ώ = new BooleanSetting(var145, Boolean.valueOf((boolean)var10016));
      int var10014 = 2677;
      long var146 = 5212107726096953795L ^ var1;
      long var147 = 2142114075633341394L;
      this.ξ = new NullSetting("F[`]wNa");
      int var10013 = 22747;
      long var140 = 2452406177934549883L ^ var1;
      long var141 = 2128255833651324856L;
      String var134 = "Players";
      var10014 = 2 ^ 3;
      var10016 = 2 ^ 3;
      long var148 = 2129668906038335974L;
      this.ӌ = new BooleanSetting(var134, Boolean.valueOf((boolean)var10014));
      int var10012 = 6333;
      long var135 = 1750235562476692247L ^ var1;
      long var136 = 2142114075633341394L;
      String var128 = "iwVt";
      var10013 = 5 >> 3;
      boolean var149 = true;
      long var143 = 2129668906038335974L;
      this.ӿ = new BooleanSetting(var128, Boolean.valueOf((boolean)var10013));
      int var10011 = 30303;
      long var129 = 1438769380329786859L ^ var1;
      long var130 = 2128255833651324856L;
      String var122 = "Friends";
      var10012 = 5 >> 2;
      var10014 = 5 >> 2;
      long var138 = 2129668906038335974L;
      this.Á = new BooleanSetting(var122, Boolean.valueOf((boolean)var10012));
      int var10010 = 9985;
      long var123 = 43310066610363562L ^ var1;
      long var124 = 2142114075633341394L;
      var10011 = 2 ^ 3;
      var10013 = 2 ^ 3;
      long var132 = 2129668906038335974L;
      this.ɋ = new BooleanSetting("Enemies", Boolean.valueOf((boolean)var10011));
      int var10009 = 25033;
      long var117 = 4126947309651532397L ^ var1;
      long var118 = 2128255833651324856L;
      String var111 = "Hostiles";
      var10010 = 4 ^ 5;
      var10012 = 4 ^ 5;
      long var126 = 2129668906038335974L;
      this.ѫ = new BooleanSetting(var111, Boolean.valueOf((boolean)var10010));
      int var10008 = 15020;
      long var112 = 6499835706635895050L ^ var1;
      long var113 = 2142114075633341394L;
      String var105 = "jsIaSd_a";
      var10009 = 4 ^ 5;
      var10011 = 4 ^ 5;
      long var120 = 2129668906038335974L;
      this.Ƚ = new BooleanSetting(var105, Boolean.valueOf((boolean)var10009));
      int var10007 = 22203;
      long var106 = 5332537664286338327L ^ var1;
      long var107 = 2128255833651324856L;
      String var99 = "Neutrals";
      var10008 = 3 >> 1;
      var10010 = 3 >> 1;
      long var115 = 2129668906038335974L;
      this.Ԗ = new BooleanSetting(var99, Boolean.valueOf((boolean)var10008));
      int var10006 = 24352;
      long var100 = 3119577462736069768L ^ var1;
      long var101 = 2142114075633341394L;
      String var92 = "lwR{Y~_a";
      var10007 = 5 >> 3;
      boolean var116 = true;
      long var109 = 2129668906038335974L;
      this.ΰ = new BooleanSetting(var92, Boolean.valueOf((boolean)var10007));
      int var10005 = 3087;
      long var93 = 7674668112069490604L ^ var1;
      long var94 = 2128255833651324856L;
      String var52 = "Crystals";
      var10006 = 3 >> 2;
      boolean var110 = true;
      long var103 = 2129668906038335974L;
      this.Ѧ = new BooleanSetting(var52, Boolean.valueOf((boolean)var10006));
      int var10004 = 25761;
      long var53 = 1184853674450591488L ^ var1;
      long var54 = 2142114075633341394L;
      String var46 = "[NwWa";
      var10005 = 3 ^ 3;
      boolean var104 = true;
      long var96 = 2129668906038335974L;
      this.Ė = new BooleanSetting(var46, Boolean.valueOf((boolean)var10005));
      int var10003 = 14469;
      long var47 = 4539499419806941986L ^ var1;
      long var48 = 2128255833651324856L;
      String var21 = "Spine";
      var10004 = 3 ^ 3;
      boolean var97 = true;
      long var56 = 2129668906038335974L;
      BooleanSetting var10001 = new BooleanSetting(var21, Boolean.valueOf((boolean)var10004));
      BooleanSupplier var10002 = () -> {
         long var1x = a ^ 38378475711469L;
         long var10001x = 8415238840397148255L;
         var10001x = 8428314771144845322L;
         Enum_742A29 var10000x = this.և.getValue();
         var10001x = 8429614975566235693L;
         long var10002x = 8426695395533558023L;
         return var10000x.equals(Enum_742A29.THREE_DIMENSIONAL);
      };
      long var22 = 2143527236528448436L;
      this.R = var10001.setVisibility(var10002);
      short var14 = 14614;
      long var23 = 5575573170945966771L ^ var1;
      long var24 = 2142114075633341394L;
      long var50 = 2128513804091001919L;
      Float var25 = 1.0F;
      long var57 = 2128513804091001919L;
      Float var51 = 0.1F;
      long var98 = 2128513804091001919L;
      NumberSetting var10000 = new NumberSetting<>("Thickness", var25, var51, 5.0F);
      long var15 = 2129745568927674521L;
      NumberSetting var5 = var10000.incremental(0.1F);
      var10002 = () -> {
         long var1x = a ^ 87141223517416L;
         long var10001x = 6038626184176342874L;
         var10001x = 6048912675415592719L;
         Enum_742A29 var10000x = this.և.getValue();
         var10001x = 6050990230179508008L;
         long var10002x = 6049688306721469954L;
         return var10000x.equals(Enum_742A29.THREE_DIMENSIONAL);
      };
      long var26 = 2129788979359744810L;
      this.Җ = var5.setVisibility(var10002);
      short var17 = 21409;
      long var27 = 2024593271159040008L ^ var1;
      long var28 = 2128255833651324856L;
      String var18 = "Target";
      long var29 = 2142625721674484411L;
      EnumSetting var6 = new EnumSetting<>(var18, Enum_9B63DF.FEET);
      var10002 = () -> {
         long var1x = a ^ 128798452828275L;
         long var10001x = 6293420802056328129L;
         var10001x = 6298623151516027796L;
         Enum_742A29 var10000x = this.և.getValue();
         var10001x = 6296689697202531251L;
         long var10002x = 6300523866814722713L;
         return var10000x.equals(Enum_742A29.THREE_DIMENSIONAL);
      };
      long var30 = 2129524738609183103L;
      this.Ť = var6.setVisibility(var10002);
      long var20 = 2127535223604018537L;
      ʐ = this;
      long var7 = 2126194886424249260L;
      BooleanSetting var3 = this.ӌ;
      var10003 = 3 & 5;
      Setting[] var8 = new Setting[3 & 5];
      int var32 = 1;
      var32 = 3 & 4;
      int var58 = 1;
      long var59 = 2127117283652451429L;
      var8[var32] = this.ӿ;
      e<"Ô">(var3, var8, 2130799407036728430L, var1);
      long var9 = 2130058035715351148L;
      NullSetting var4 = this.ξ;
      int var10 = d<"h">(15729, 4405347804043369784L ^ var1);
      int var34 = 1;
      Setting[] var11 = new Setting[var10];
      var34 = (boolean)1;
      var34 = 5 >> 3;
      var58 = (boolean)1;
      long var61 = 2126194886424249260L;
      var11[var34] = this.ӌ;
      var34 = 3 & 5;
      var58 = 3 & 5;
      long var63 = 2142081858567866167L;
      var11[var34] = this.Á;
      int var64 = 1;
      long var65 = 2142749202217785142L;
      var11[2] = this.ɋ;
      var64 = (boolean)1;
      long var67 = 2141464251346104068L;
      var11[3] = this.ѫ;
      var64 = (boolean)1;
      long var69 = 2126523818885799649L;
      var11[4] = this.Ƚ;
      var64 = (boolean)1;
      long var71 = 2143014276140924876L;
      var11[5] = this.Ԗ;
      var34 = d<"h">(26428, 681516923800389492L ^ var1);
      var64 = (boolean)1;
      long var73 = 2127610381436940637L;
      var11[var34] = this.ΰ;
      var34 = d<"h">(4669, 5984449174394270322L ^ var1);
      var64 = (boolean)1;
      long var75 = 2142574752860277306L;
      var11[var34] = this.Ѧ;
      var34 = d<"h">(9266, 2819420938468508793L ^ var1);
      var64 = (boolean)1;
      long var77 = 2128709409047770864L;
      var11[var34] = this.Ė;
      e<"Ô">(var4, var11, 2130799407036728430L, var1);
      int var12 = d<"h">(25973, 4174571193464259899L ^ var1);
      int var41 = 1;
      Setting[] var13 = new Setting[var12];
      var41 = (boolean)1;
      var41 = 2 & 5;
      var64 = (boolean)1;
      long var79 = 2128595576851624885L;
      var13[var41] = this.ª;
      var41 = 4 ^ 5;
      var64 = 4 ^ 5;
      long var81 = 2143351130448644743L;
      var13[var41] = this.Ȓ;
      boolean var82 = true;
      long var83 = 2128108073830877769L;
      var13[2] = this.ώ;
      var82 = true;
      long var85 = 2130058035715351148L;
      var13[3] = this.ξ;
      var82 = true;
      long var87 = 2127873127360528196L;
      var13[4] = this.R;
      var82 = true;
      long var89 = 2126862430902171967L;
      var13[5] = this.Җ;
      var41 = d<"h">(7976, 3677027044326145893L ^ var1);
      var82 = true;
      long var91 = 2127411079867804423L;
      var13[var41] = this.Ť;
      e<"Ô">(this, var13, 2128873474246290584L, var1);
   }

   public static class_243 ձ() {
      long var0 = a ^ 100429084819583L;
      long var10000 = 2259064506160500036L;
      long var10001 = 2260918115037138056L;
      var10001 = 2261195387413921063L;
      class_4184 var2 = Globals.mc.field_1773.method_19418();
      class_243 var3 = new class_243(0.0, 0.0, 1.0);
      long var10002 = 2265617088969702890L;
      double var7 = (double)var2.method_19329();
      var10002 = 2259607611122555486L;
      float var8 = -((float)Math.toRadians(var7));
      var10002 = 2261484998370735319L;
      class_243 var4 = var3.method_1037(var8);
      var10002 = 2263650372948578054L;
      double var9 = (double)var2.method_19330();
      var10002 = 2259607611122555486L;
      float var10 = -((float)Math.toRadians(var9));
      var10002 = 2262801190232909843L;
      class_243 var5 = var4.method_1024(var10);
      var10002 = 2259647770939597467L;
      class_243 var11 = var2.method_71156();
      var10002 = 2260856776026735577L;
      return var5.method_1019(var11);
   }

   private float ô(class_1297 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "classStruct" because "classNode" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifyNewEnumSwitch(SwitchHelper.java:319)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplify(SwitchHelper.java:41)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:30)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:376)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_6E2431.a J
      // 03: ldc2_w 52702075299289
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: aload 1
      // 0a: astore 0
      // 0b: astore 1
      // 0c: aload 1
      // 0d: ldc2_w 4234235889191291970
      // 10: lload 2
      // 11: pop2
      // 12: pop2
      // 13: getfield org/rusherhack/client/impl/Module_6E2431.Ť Lorg/rusherhack/core/setting/EnumSetting;
      // 16: ldc2_w 4234349742799676990
      // 19: lload 2
      // 1a: pop2
      // 1b: pop2
      // 1c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1f: checkcast org/rusherhack/client/impl/Enum_9B63DF
      // 22: ldc2_w 4234663727035034653
      // 25: lload 2
      // 26: pop2
      // 27: pop2
      // 28: invokevirtual java/lang/Enum.ordinal ()I
      // 2b: lookupswitch 82 2 1 25 2 71
      // 44: aload 0
      // 45: goto 55
      // 48: ldc2_w 4250941928239612674
      // 4b: lload 2
      // 4c: pop2
      // 4d: pop2
      // 4e: checkcast net/minecraft/class_151
      // 51: invokestatic org/rusherhack/client/impl/Module_6E2431.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 54: athrow
      // 55: bipush 0
      // 56: ifne 55
      // 59: ldc2_w 4249692523982859227
      // 5c: lload 2
      // 5d: pop2
      // 5e: pop2
      // 5f: invokevirtual net/minecraft/class_1297.method_5751 ()F
      // 62: fconst_2
      // 63: fdiv
      // 64: freturn
      // 65: ldc2_w 4250941928239612674
      // 68: lload 2
      // 69: pop2
      // 6a: pop2
      // 6b: checkcast net/minecraft/class_151
      // 6e: invokestatic org/rusherhack/client/impl/Module_6E2431.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 71: athrow
      // 72: aload 0
      // 73: ldc2_w 4249692523982859227
      // 76: lload 2
      // 77: pop2
      // 78: pop2
      // 79: invokevirtual net/minecraft/class_1297.method_5751 ()F
      // 7c: freturn
      // 7d: fconst_0
      // 7e: freturn
   }

   @Subscribe
   private void Υ(EventRender3D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_6E2431.a J
      // 003: ldc2_w 79911389733524
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -4777250337951913989
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: ldc2_w -4777513502590799953
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 020: ldc2_w -4787920087871833479
      // 023: lload 2
      // 024: pop2
      // 025: pop2
      // 026: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 029: ldc2_w -4790674049726700906
      // 02c: lload 2
      // 02d: pop2
      // 02e: pop2
      // 02f: getfield net/minecraft/class_315.field_1842 Z
      // 032: aload 4
      // 034: ifnull 079
      // 037: ifeq 07d
      // 03a: goto 04a
      // 03d: ldc2_w -4777467726567521201
      // 040: lload 2
      // 041: pop2
      // 042: pop2
      // 043: checkcast net/minecraft/class_151
      // 046: invokestatic org/rusherhack/client/impl/Module_6E2431.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 049: athrow
      // 04a: aload 1
      // 04b: ldc2_w -4791554818031998399
      // 04e: lload 2
      // 04f: pop2
      // 050: pop2
      // 051: getfield org/rusherhack/client/impl/Module_6E2431.ώ Lorg/rusherhack/core/setting/BooleanSetting;
      // 054: ldc2_w -4787878447117311629
      // 057: lload 2
      // 058: pop2
      // 059: pop2
      // 05a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 05d: checkcast java/lang/Boolean
      // 060: ldc2_w -4790245800586031246
      // 063: lload 2
      // 064: pop2
      // 065: pop2
      // 066: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 069: goto 079
      // 06c: ldc2_w -4777467726567521201
      // 06f: lload 2
      // 070: pop2
      // 071: pop2
      // 072: checkcast net/minecraft/class_151
      // 075: invokestatic org/rusherhack/client/impl/Module_6E2431.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 078: athrow
      // 079: ifeq 07d
      // 07c: return
      // 07d: aload 0
      // 07e: dup
      // 07f: dup_x1
      // 080: ldc2_w -4789458370890118667
      // 083: lload 2
      // 084: pop2
      // 085: pop2
      // 086: invokevirtual org/rusherhack/client/api/events/render/EventRender3D.getRenderer ()Lorg/rusherhack/client/api/render/IRenderer3D;
      // 089: astore 0
      // 08a: ldc2_w -4789622480955104907
      // 08d: lload 2
      // 08e: pop2
      // 08f: pop2
      // 090: invokevirtual org/rusherhack/client/api/events/render/EventRender3D.getMatrixStack ()Lnet/minecraft/class_4587;
      // 093: astore 5
      // 095: ldc2_w -4788747051196420785
      // 098: lload 2
      // 099: pop2
      // 09a: pop2
      // 09b: invokevirtual org/rusherhack/client/api/events/render/EventRender.getPartialTicks ()F
      // 09e: fstore 6
      // 0a0: ldc2_w -4787974517263904943
      // 0a3: lload 2
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: invokestatic org/rusherhack/client/impl/Module_6E2431.ձ ()Lnet/minecraft/class_243;
      // 0a9: astore 7
      // 0ab: ldc2_w -4776465579529091504
      // 0ae: lload 2
      // 0af: pop2
      // 0b0: pop2
      // 0b1: invokestatic com/mojang/blaze3d/systems/RenderSystem.backupProjectionMatrix ()V
      // 0b4: ldc2_w -4790807677221906557
      // 0b7: lload 2
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: invokestatic org/rusherhack/client/impl/Module_6E2431.Ճ ()V
      // 0bd: aload 0
      // 0be: aload 5
      // 0c0: ldc2_w -4791082984718367336
      // 0c3: lload 2
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: checkcast net/minecraft/class_4587
      // 0c9: invokeinterface org/rusherhack/client/api/render/IRenderer3D.begin (Lnet/minecraft/class_4587;)V 2
      // 0ce: aload 1
      // 0cf: dup
      // 0d0: fload 6
      // 0d2: aload 0
      // 0d3: aload 7
      // 0d5: invokedynamic accept (Lorg/rusherhack/client/impl/Module_6E2431;FLorg/rusherhack/client/api/render/IRenderer3D;Lnet/minecraft/class_243;)Ljava/util/function/BiConsumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)V, org/rusherhack/client/impl/Module_6E2431.lambda$onRender3D$3 (FLorg/rusherhack/client/api/render/IRenderer3D;Lnet/minecraft/class_243;Lnet/minecraft/class_1297;Ljava/lang/Integer;)V, (Lnet/minecraft/class_1297;Ljava/lang/Integer;)V ]
      // 0da: ldc2_w -4790495979089942784
      // 0dd: lload 2
      // 0de: pop2
      // 0df: pop2
      // 0e0: checkcast java/util/function/BiConsumer
      // 0e3: invokevirtual org/rusherhack/client/impl/Module_6E2431.ծ (Ljava/util/function/BiConsumer;)V
      // 0e6: aload 0
      // 0e7: ldc2_w -4787541474085864763
      // 0ea: lload 2
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: invokeinterface org/rusherhack/client/api/render/IRenderer3D.end ()V 1
      // 0f2: ldc2_w -4789745567779652490
      // 0f5: lload 2
      // 0f6: pop2
      // 0f7: pop2
      // 0f8: invokestatic com/mojang/blaze3d/systems/RenderSystem.restoreProjectionMatrix ()V
      // 0fb: return
      // 0fc: astore 8
      // 0fe: ldc2_w -4789745567779652490
      // 101: lload 2
      // 102: pop2
      // 103: pop2
      // 104: invokestatic com/mojang/blaze3d/systems/RenderSystem.restoreProjectionMatrix ()V
      // 107: aload 8
      // 109: athrow
   }

   public static void Ճ() {
      long var0 = a ^ 25014491425719L;
      long var10000 = 3787952410306995852L;
      long var10001 = 3794327341589980992L;
      var10001 = 3794613294095128303L;
      class_4184 var2;
      class_4184 var6 = var2 = Globals.mc.field_1773.method_19418();
      var10001 = 3799211730807029142L;
      float var3 = var6.method_55437();
      var10000 = 3787952410306995852L;
      var10001 = 3794327341589980992L;
      IMixinGameRenderer var8 = (IMixinGameRenderer)Globals.mc.field_1773;
      int var10003 = 3 & 5;
      int var10005 = 3 & 5;
      long var10004 = 3788248090629336869L;
      var3 = var8.invokeGetFov(var2, var3, (boolean)((class_4184)var10003));
      var10000 = 3787952410306995852L;
      var10001 = 3794327341589980992L;
      long var10002 = 3792894073662553450L;
      Matrix4f var5 = Globals.mc.field_1773.method_22973(var3);
      var10000 = 3794181472193006390L;
      class_11286 var11 = җ.Ɯ();
      var10002 = 3788810853608921779L;
      GpuBufferSlice var12 = var11.method_71123(var5);
      var10001 = 3796102383483167834L;
      var10002 = 3789025300448146807L;
      RenderSystem.setProjectionMatrix(var12, (GpuBufferSlice)class_10366.field_54953);
   }

   private void ծ(BiConsumer<class_1297, Integer> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_6E2431.a J
      // 003: ldc2_w 102018674794139
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 125212676906441716
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 6
      // 016: ldc2_w 112375682794893057
      // 019: lload 2
      // 01a: pop2
      // 01b: pop2
      // 01c: invokestatic org/rusherhack/client/api/utils/WorldUtils.getEntities ()Ljava/util/List;
      // 01f: ldc2_w 109795289101332056
      // 022: lload 2
      // 023: pop2
      // 024: pop2
      // 025: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 02a: dup
      // 02b: astore 5
      // 02d: ldc2_w 111684801375388090
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 038: ifeq 108
      // 03b: aload 5
      // 03d: ldc2_w 111582917835365148
      // 040: lload 2
      // 041: pop2
      // 042: pop2
      // 043: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 048: checkcast net/minecraft/class_1297
      // 04b: astore 0
      // 04c: aload 6
      // 04e: aload 0
      // 04f: ldc2_w 114196217195049214
      // 052: lload 2
      // 053: pop2
      // 054: pop2
      // 055: checkcast net/minecraft/class_1297
      // 058: invokevirtual org/rusherhack/client/impl/Module_6E2431.Ȩ (Lnet/minecraft/class_1297;)Z
      // 05b: aload 4
      // 05d: ifnull 0e9
      // 060: ifne 085
      // 063: goto 073
      // 066: ldc2_w 124994745078151232
      // 069: lload 2
      // 06a: pop2
      // 06b: pop2
      // 06c: checkcast net/minecraft/class_151
      // 06f: invokestatic org/rusherhack/client/impl/Module_6E2431.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 072: athrow
      // 073: aload 5
      // 075: goto 02d
      // 078: ldc2_w 124994745078151232
      // 07b: lload 2
      // 07c: pop2
      // 07d: pop2
      // 07e: checkcast net/minecraft/class_151
      // 081: invokestatic org/rusherhack/client/impl/Module_6E2431.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 084: athrow
      // 085: ldc2_w 124618744237223258
      // 088: lload 2
      // 089: pop2
      // 08a: pop2
      // 08b: invokestatic org/rusherhack/client/api/RusherHackAPI.colors ()Lorg/rusherhack/client/api/system/Colors;
      // 08e: aload 0
      // 08f: aload 6
      // 091: ldc2_w 111793128132145074
      // 094: lload 2
      // 095: pop2
      // 096: pop2
      // 097: getfield org/rusherhack/client/impl/Module_6E2431.ª Lorg/rusherhack/core/setting/EnumSetting;
      // 09a: ldc2_w 108400368885587324
      // 09d: lload 2
      // 09e: pop2
      // 09f: pop2
      // 0a0: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0a3: checkcast org/rusherhack/client/api/system/Colors$ColorMode
      // 0a6: ldc2_w 110213996159647315
      // 0a9: lload 2
      // 0aa: pop2
      // 0ab: pop2
      // 0ac: checkcast org/rusherhack/client/api/system/Colors$ColorMode
      // 0af: checkcast net/minecraft/class_1297
      // 0b2: invokeinterface org/rusherhack/client/api/system/Colors.getEntityColor (Lnet/minecraft/class_1297;Lorg/rusherhack/client/api/system/Colors$ColorMode;)Ljava/awt/Color; 3
      // 0b7: ldc2_w 125057486148968063
      // 0ba: lload 2
      // 0bb: pop2
      // 0bc: pop2
      // 0bd: invokevirtual java/awt/Color.getRGB ()I
      // 0c0: aload 6
      // 0c2: ldc2_w 124367239855134336
      // 0c5: lload 2
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: getfield org/rusherhack/client/impl/Module_6E2431.Ȓ Lorg/rusherhack/core/setting/NumberSetting;
      // 0cb: ldc2_w 108400368885587324
      // 0ce: lload 2
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0d4: checkcast java/lang/Integer
      // 0d7: ldc2_w 123964931750845629
      // 0da: lload 2
      // 0db: pop2
      // 0dc: pop2
      // 0dd: invokevirtual java/lang/Integer.intValue ()I
      // 0e0: ldc2_w 111274315852871840
      // 0e3: lload 2
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: invokestatic org/rusherhack/core/utils/ColorUtils.transparency (II)I
      // 0e9: istore 7
      // 0eb: aload 5
      // 0ed: aload 1
      // 0ee: aload 0
      // 0ef: iload 7
      // 0f1: ldc2_w 108244809044630831
      // 0f4: lload 2
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0fa: ldc2_w 123991952434661576
      // 0fd: lload 2
      // 0fe: pop2
      // 0ff: pop2
      // 100: invokeinterface java/util/function/BiConsumer.accept (Ljava/lang/Object;Ljava/lang/Object;)V 3
      // 105: goto 02d
      // 108: return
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 26168;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_6E2431", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_6E2431" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 32210;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_6E2431", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_6E2431" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 5;
               case 1 -> 58;
               case 2 -> 50;
               case 3 -> 16;
               case 4 -> 10;
               case 5 -> 1;
               case 6 -> 4;
               case 7 -> 31;
               case 8 -> 48;
               case 9 -> 25;
               case 10 -> 54;
               case 11 -> 21;
               case 12 -> 17;
               case 13 -> 3;
               case 14 -> 63;
               case 15 -> 12;
               case 16 -> 51;
               case 17 -> 52;
               case 18 -> 39;
               case 19 -> 41;
               case 20 -> 38;
               case 21 -> 2;
               case 22 -> 19;
               case 23 -> 37;
               case 24 -> 60;
               case 25 -> 27;
               case 26 -> 47;
               case 27 -> 49;
               case 28 -> 36;
               case 29 -> 30;
               case 30 -> 34;
               case 31 -> 43;
               case 32 -> 35;
               case 33 -> 11;
               case 34 -> 8;
               case 35 -> 56;
               case 36 -> 46;
               case 37 -> 44;
               case 38 -> 32;
               case 39 -> 55;
               case 40 -> 57;
               case 41 -> 6;
               case 42 -> 26;
               case 43 -> 23;
               case 44 -> 28;
               case 45 -> 13;
               case 46 -> 33;
               case 47 -> 18;
               case 48 -> 45;
               case 49 -> 42;
               case 50 -> 40;
               case 51 -> 61;
               case 52 -> 62;
               case 53 -> 0;
               case 54 -> 59;
               case 55 -> 20;
               case 56 -> 7;
               case 57 -> 9;
               case 58 -> 29;
               case 59 -> 53;
               case 60 -> 22;
               case 61 -> 14;
               case 62 -> 15;
               default -> 24;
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
      j[0] = "C\u0015?2\u0018b_\u000f=n\u0002vO\fv\u007f\u0006~I\t,2\u0003z\\\u000bvɭ";
      j[1] = "[m9\u001b^CPb(T?M[i,\u000e";
      j[2] = boolean.class;
      k[2] = "java/lang/Boolean";
      j[3] = "z\u0005\u001c\u0017#4f\u001f\u001eK9 v\u001cUZ>3pY\b\\%5|\u0019\u001c\u0017\u0002$a\u0003\u0012W6";
      j[4] = "\u0019#\u0003?%\u0006\u00059\u0001c?\u0012\u0015:Jr;\u001a\u0013?\u0010?>\u001e\u0006=J҆";
      j[5] = "\u001e}l\u0007\u001cI\u0002gn[\u0006]\u0012d%J\u0001N\u0014!xL\u001aH\u0018al\u0007+R\u0004bXL\u001aH\u0018al";
      j[6] = "zpY*\u0018ZSIE0\u001a\u0006I]U3Q\u0017NNSv\f\u0011UH_6\u0018ZrYB,\u0016\u001aF\u0007";
      j[7] = void.class;
      k[7] = "java/lang/Void";
      j[8] = "Al-\u000fdq]v/S~eMudByvK09DbpGp-\u000fTkAr/@xWKj>Hxc";
      j[9] = "\\|8<}iWs)s\u001akBx)8!";
      j[10] = int.class;
      k[10] = "java/lang/Integer";
      j[11] = ",\u001ckdWb0\u0006i8Mv \u0005\")I~&\u0000xdLz3\u0002\"П";
      j[12] = "^6-\")-B,/~39R/do71T*>\":(Xj9u(,T)dO44^69(\u00187]+8A4<T";
      j[13] = "1\u001dr<#[/\u0015hsk[5\u001fp4b@u>k2aK:\u0012W(}^7\u0015a/";
      j[14] = "9!~\t\bn%;|U\u0012z587D\u0016r3=m\t\u001bk?}\u007fB\u001bo#!|\t\u0017t2&uBTV97lK\u001f";
      j[15] = "GM=\u001a!Ont!\u0000#\u0013t`1\u0003h\u0002ss7F5\u0004hu;\u0006!OOd&\u001c/\u000f{:";
      j[16] = "]<\u001d\bz[A&\u001fT`OQ%TEg\\W`\tC|Z[ \u001d\bF[_,\u001fT[KF:\u0013Ho";
      j[17] = "\u0007\u0019\u0001:5}\u001b\u0003\u0003f/i\u000b\u0000Hw+a\r\u0005\u0012:&x\u0001E\u0000q&|\u001d\u0019\u0003:*g\f\u001e\nqiE\u0007\u000f\u0013x\"K\t\u001f\u0003s(z\u0011";
      j[18] = "a(QH\n\u0016j'@\u0007b\u0016d(S";
      j[19] = float.class;
      k[19] = "java/lang/Float";
      j[20] = "\u001c\u0000q\u001f=/\u0000\u001asC';\u0010\u00198R (\u0016\\eT;.\u001a\u001cq\u001f\u0001/\u001f\u001eET;.\u001a\u001cq";
      j[21] = "lJA,-\ngEPcA\tiGR,m";
      j[22] = double.class;
      k[22] = "java/lang/Double";
      j[23] = "L\u0016\u001b#\u001c<P\f\u0019\u007f\u0006(@\u000fRn\u0001;FJ\u001fb\u0003$B\n\u0018#\u000b1@\u0001\fy\u0007&M\u0017RN\u0001$N\u0005\u0012i+1@\u0001\fy\u0007&M";
      j[24] = "$>V\u0016\u0012Q/1GYoI<6N\u0010";
      j[25] = "Kc\u0006\u0019\"\u0015Wy\u0004E8\u0001GzOT?\u0012A?\u0004A5\u000eP?\u0012B2\u0013Gc\bU5Nwd\u0003D3\u0012Ms\u0004E\u0012\u0001Wt";
      j[26] = "J\\{K\u001f\u001dJ\\l\u0017\u0013\u0012P\u0017l\t\u0013\u0007Wf;TJ@";
      j[27] = "iU\u007fj-yiUh6!vs\u001eh(!cto9ps";
      j[28] = "11\u0013Z@U:>\u0002\u0015#X/8";
      j[29] = "s#%g\u00029s#2;\u000e6ih2%\u000e#n\u0019bx_";
      j[30] = "\u0015\u0007c\u0005\u001dd\u0015\u0007tY\u0011k\u000fLtG\u0011~\b= \u001eG";
      j[31] = "\\\u000en%_{@\u0014lyEoP\u0017'hAgV\u0012}%L~ZRNgBlR\u0010z";
      j[32] = "\u0002[\u007f\t\u001d;\u0000E6j\u0016 \u001f@`\u0013\u0011";
      j[33] = "H1=;j(H1*gf'Rz*yf2U\u000bx%4w\u0010";
      j[34] = "\u0016#=BJ>\u0016#*\u001eF1\fh*\u0000F$\u000b\u0019x]\u0015oN";
      j[35] = "\b;IX(\u0016\u00015J\u0011k\u001b\u00075^\u0013v\u001dE6Q\u0010#\u001c\u0019'\n15\f)!B\u0010 \u000b88M\u0015 ";
      j[36] = "5\"\u0019(_v<,\u001aa\u001c{:,\u000ec\u0001}x>\ruF|;>ZTWw2(\u0006UKj\"(\u0019";
      j[37] = "j.\u000fgj2v4\r;p&f7F*t.`2\u001cgy7lr\t*{\"v/\u0007;kiw9\u0006-}5+\u0015% `.k\u001b\t$}\u0015`2\f,j\"w";
      j[38] = "A\u0001_\u0016\u0017,A\u0001HJ\u001b#[JHT\u001b6\\;\u001a\rK";
      j[39] = "m?M\u0005_Wm?ZYSXwtZGSMp\u0005\b\u0019\u000b\t";
      j[40] = "\u0016:n?:n\n lc z\u001a#'r$r\u001c&}?)k\u0010flg-u\r;'c-u\u001d-{?\rm\u001c&}C-u\u001d-{";
      j[41] = "\u0015V,E|&\tL.\u0019f2\u0019Oe\bb:\u001fJ?Eo#\u0013\n9\u000e`7\u001fVe\"\\6\u0014@.\u0019k!I`";
      j[42] = "oY?O\u001a5oY(\u0013\u0016:u\u0012(\r\u0016/rc\u007fTOk";
      j[43] = "H\u001eptt_T\u0004r(nKD\u000799jCB\u0002ctgZNBr,cDS\u001f9(cDC\tetC\\B\u0002c\bcDC\teiB";
      j[44] = "Q]\u0000Y1NMG\u0002\u0005+Z]DI\u0014/R[A\u0013Y*VNCİ";
      j[45] = "gJ.\u0007\n\u000bgJ9[\u0006\u0004}\u00019E\u0006\u0011zpi\u0018R";
      j[46] = "s$\"I\u00054m,8\u0006M4w& AD/7\u0007=kD/j09MY";
      j[47] = "bpi&\u0014\u001e~jkz\u000e\nni k\n\u0002hlz&\u000f\u0006}n ƴ";
      j[48] = "\u001e$fWtC\u001e$q\u000bxL\u0004oq\u0015xY\u0003\u001e L/\u001b";
      j[49] = "&Ave\u001a\u001b:[t9\u0000\u000f*X?(\u0004\u0007,]ee\u0001\u00039_?Ѭ";
      j[50] = "=esM\u000bs!\u007fq\u0011\u0011g1|:\u0000\u0015o7y`MЦ";
      j[51] = "%SVSbB9IT\u000fxV)J\u001f\u001e|^/OESqG#\u000fD\ty[9\u000ff\u0012b[.tE\u0014|D";
      j[52] = "`Ct`\u0004@~Kn/f\\yV";
      j[53] = "\t\u001c}h\u000bL\u0014\t%JJA\f\u000f";
      j[54] = "Uydtf*Icf(|>Y`-9x6_ewtu/S%Q/g7_yK;w4{[J";
      j[55] = "u:D#T5i F\u007fN!y#\rnJ)\u007f&W#G0sfPtU4\u007f%\rNI,u:P";
      j[56] = "}\u001b~w\u0010]c\u0013d8w\\r\bibQZ";
      j[57] = "q/YKRIm5[\u0017H]}6\u0010\u0006ON{sK\u0011IPms}\nLSl\bJ\fLO";
      j[58] = ".P\\dNT2J^8T@\"I\u0015)PH$LOd]Q(\fN>UM2\f~$HH5[n>UM2";
      j[59] = "(\u0019C\u0015J3i\bD\u001a+9,,P\u0005F>;bE\u001aF&&XZ[O!W[P[T3h\u0003F\u0004OX";
      j[60] = "M/30\u001b\u0000I*.+'\u000e\u001bx\r?M<\u001ah*#A\b\f\u0014?#\u001c\u001d\u000fe?.\u001aZw)m~\u001f\u0015\u000ev6;\u001eg";
      j[61] = "TjpJL\fIweU/\u001bXr}NC)\f?&\u0013\u001e~Yel\u0017\u0013\u001c\tr$F/";
      j[62] = " \u0017\u001e\u007f\u0010s=\n\u000b`sd,\u000f\u0013{\u001fV|NO'L\u0001-\u0018\u0002\"Oc}\u000fJss";
      j[63] = "\u0015\rqpRDW\u001d 2,Ȏ.\u001bqiPQ_Y(`R.\u0017\u001b/sG\u0011O\rph,";
      j[64] = "\u001f\byE\u0016\u000b\u000fRj$!u)!Ys1t6!R\u007f<r5%P$\u0011Q\u001e\r\u007f\u001a\u0001\u000b\r";
      j[65] = "*/\u0018\u0001n\b2)\u0004@\u0012]&)\u001eZ~ormE\u0004\u0012V+8\u0003V+J1$\u0004=|X&(\u0015\u0004`B:/~SrU6>GOhI1U\u001fGt\u00047e\u0007AhEK";
      j[66] = "3TZ;|C1QZc\u0013Gb\u0014kdh]e\tQdoM\u000fYP=\u007f\fs\u0014\r}#<3TZ;|C1QZc\u0013";
      j[67] = "M\u001e\tX\u0016\u001eG\u001a\u0004]/KDE\u000f\fFG}K\u000f\u001cB!\u001aXT\u001eD\u001eBN\u000b\u0005/";
      j[68] = "!kCm\u0004_qj\u001dz\u0016?d-\u0016f\u001cGq-\u0012f\fN\u0018h\u001d}\u0004Vso\u001c?]?'5\u0002c\u000eT 4@:g\u0000z*\u001ci\f\u0007{hE\u0000";
      j[69] = "\u001c\u0004'tx3\u0019\u0006;f\u00072\u0003\u0004.qPeRUp\u001d>&]\u0016!\"f0\u0002\r";
      j[70] = ";`\u0001C1*ypP\u0001Oǔ\u0000j\u001cF*#qi\u0003Z1@";
      j[71] = ".zB9\u000e:lj\u0013{pԶ\u0015i\u001f|\u0000n)y\u001e$\u0014P(-\u001f}\u0002)wvZ|p";
      j[72] = "y&+$2Wmv8-\n\u0010l='3p\u0007Y<<6g\u0001}'<2O\u0003}<:$\nW:zc&s\ba?bT";
      j[73] = "\u0001:c +-C*2bUϱ:;` 9:\u0007kg3k";
      j[74] = "\u000bV\u001f=Fl\u000e\nK8;=\u001b\u0017?=G(\u0017\u001b!(R9\u0015k\u00060\u0001#O\u000e\u0016%\u00030v";
      j[75] = "k1ap!K\u007f>'dFVa\u001exq:V~3Zm,7`?zv9F\"fstF\u000e`a`ayVv>{\n";
      j[76] = "\fBeHXk\u0006FhMa*\u000b\u001az\u001c&:bG}N\u001e?]\u001fk\u0011\u0005T\fBeHXk\u0006FhMa";
      j[77] = "U\u001f?\u0012L\u000e\u000f@f\u00047\u0000Y\u0011 \u0007R\fY\u00063\u000e7\u000f_\u0017'\u0001\u000e\u0013E\u000b j]\u0004Z\u0002!\u0005\u0007[\u0003\u0014Z";
      j[78] = "\u001d[h#isG\u000415\u0012g\u001aBS:i}\u001d_i:nmw\u000fhc~,\u000bB5#\"\u001c\u001d[h#isG\u000415\u0012";
      j[79] = "jl|*\u0005o}b!4hυ\u0018.(>\u0018`z9&c\u0006";
      j[80] = "\u0005nFM\u000bi^4CUb?ecEE\u001cb_|\u0004L\u001b\u0013\nrVV\u0013)\u00153_Qb";
      j[81] = "C\u0012z6\u0015,^\u000fo)v;O\nw2\u001a\t\u001bG,nN^N\u001dfkJ<\u001e\n.:v";
      j[82] = "cM\u001dc\u0013\u001b!\u0014\u0014al\u000ftP\u0018x\u0000=$\u0010G l\u001azA\u0014}T\u001b}E\u0018\u001f";
      j[83] = "\u0010;a\r@\u0010\u00044'\u0019'\r\u001a\u0012r\n[\u0016\b0Z\u0010Ml\u001b5z\u000bX\u001dYls\t'U\u001bk`\u001c\u0018\r\r4{w";
      j[84] = "{g\fE>5zg\u0010\u001b\u000f=ug\u001d\u0013c\u000f\"!LK4Xtp\fJ3:$gD\u001b\u000f=)cMM`\"h&Gt";
      j[85] = "0#t/!\u007f<$i/Bo/$Ku>a>9khB9z?\u007f.~0?$t.B";
      j[86] = "\u0000RqFQ.BB \u0004/\u0382;\u0000/\\\u00114[Al\nP";
      j[87] = "\u0018`CJnVZ9JH\u0011J\u001b|ORj'\u0018xBT!J\u001ezT6(]]~M\tpK\u0002e&";
      j[88] = "zB33pg \t #j\\%\u0015<2\u000b&:\u001c.~f 8\nL";
      j[89] = "mIr\u0015]&i\u0005{D' i\u0017y\u0000[7~#u\u0007[;b\u0017c{N;?\u0002`\nN69E\u0018F\u001cf<\na\u0019G#=x";
      j[90] = "`\u0003J\u001f\u001a::HY\u000f\u0000\u00019PN$\fq%9\f\u0018^~2\u0006T\u000e\u0001eY";
      j[91] = "?/\u007fe`:}?.'\u001eԛ\u0004~%%&\"}!~`'P";
      j[92] = "E~\u0005+\u0011\u001aE'\u00008a\u001e@!\u0013;&\u000e))\u0005'_\\Ky\u0012o\u000e`E~\u0005+\u0011\u001aE'\u00008a";
      j[93] = "]\u000f7`E\u001d\u001f\u001ff\";Õf_js\u0005\u0018\u0019]os]";
      j[94] = "jy\u001ab?\u0002(iK AŶQ+Dx\u007f\u00181j\u0007.>";
      j[95] = "m=\\\u000eI}\u007f>\u0000\u0007xo{-Q\u0002xyrxA]\u001digzRdE>*zB\u001d\u001aeo{0";
      j[96] = "dg&fE\n&ww$;җ_5x|\u0005\u0010?t;*D";
      j[97] = "%LF\u0002h=9\u0010JD\u0006?\"\u001fPQQl\u007fC\t\u0006\u00067}\u0000\u000bSj+!\fM";
      j[98] = "-3\u0003vP)<.\f0k&/<\u0018&<qp`DJ\u0015%#8\u0003%\u0010'?*";
      j[99] = "F!\tXNu\u00041X\u001a0զ},\u0012B\fcM4\u0014^M\u001f";
      j[100] = "LF KFk\u000eVq\t8ҟw@$R@z\u0018\u001a{\u000bV";
      j[101] = "u<Z\u001d$wm:F\\X\"y:\\F4\u0010-~\u0006\u001dX+\u007f7\u0002\u001d:{h\u007fS!9=rz@\u0011!;n;<";
      j[102] = ",v\u0005^\u0005\u00148yCJb\t&A\u0012_\u0019\t#t>C\bh'x\u001eX\u001d\u0019e!\u0017ZbQ'&\u0004O]\t1y\u001f$";
      j[103] = "y\bJ\u001a*Fn\u0006\u0017\u0004GӺ\u000bGU\u00036E`\u0006D\u00049$";
      j[104] = "7\u0003u\u000ecT%\u0000)\u0007R@6\u0015f 3J!|x\u001e4\u00100L`\u0018(QL\u001dc\u0002nP|\u0005e\u001e/, \u0017hZnNp\u0000 \u000bR\u0013.\u0001z\r9\u0014/C#do\u0017pDk\u001d0L5E\u0019";
      j[105] = "%\u001ay\u0004\\W7\u0019%\rmB8\t\u0015SV\u0013f\u0017l\f\rVge";
      j[106] = "l|N3E%.l\u001fq;\u0015W.\u0010)\u0005?7oS\u007fD";
      j[107] = "YM-p\u001cP\n\\+$#Q\u000eYjqdAg\u0002ua@F\f\u0005t#\u0019/YM-p\u001cP\n\\+$#";
      j[108] = "]YC*\u0015r\u001fI\u0012hkŴf\t\u001e9Uw\u0019\u000b\u001b9\r";
      j[109] = "\u001e|\u001eE#+\u001ay\u0003^\u001f#I;%^{1IG\u0001N{.\u0014*\u0007LmL";
      j[110] = "KH&Bh3\tXw\u0000\u0016ˁp\u001f+_j'\u001a];\u000e(";
      j[111] = "`\u00069<ja\"\u0016h~\u0014γ[Tg&*{;\u0015$pk";
      j[112] = "\u0004%e\u000eQO\u001c#yO-\u001a\b#cUA(\\g8\r-\u0013\u000e.=\u000eOC\u0019fl2L\u0005\u0003c\u007f\u0002T\u0003\u001f\"\u0003";
      j[113] = "+(8nt\u0010\"m#et,sl2m Puj_.sSokdt8@\u007fq_";
      j[114] = "K2]z>F\r6X1\u0005J\u000e'GllIttDwfD\u001fsE5?-";
      j[115] = "izUqde+j\u00043\u001aӋR(\u000bk$\u007f2iH=e";
      j[116] = "8Y]#<w=\u0005\t&A&(\u0018b''%(\u001eU0A2:\bR{9 9T[J";
      j[117] = "#R4ZZ\u0017aBe\u0018$\u0081\u0018D4CX\u0002i\u0006mJZ}tU$\u0018\u0018\u001f$BlI$";
      j[118] = "[ psI|Kzc\u0012O;J-yi\"8N \u007f\"O>L6\u001d+X}H/\"sN\"SD";
      j[119] = "0&WE\u001a]8#\u0011A\u001a$fq\u0017r\fXh`\u001at\r@nfkE\u000bAuc\u001a\u0007RHw\u001c[N\u000bDrcP\u0005SF\t%R\u0000\u0007]u \u0019F\u0018E\t";
      j[120] = "\u0018z\u000e=^U\tg\u0001{eZ\u001au\u0015m2\rD'J\u0001\u0006H\n)@l\u0007H\u0016w";
      j[121] = "\u0012U4RdF\nS(\u0013\u0018\u0013\u001eS2\tt!J\u0017k_\u0018\u0017\tIn\u0012(\u000f\u000fU/ny\f\u0015\u0013.^a\n\tRR";
      j[122] = "Vt\u0007I(MV-\u0002ZXY^(\u0005H\u0006^^2\u000144\\KqPVdK\u0003 l";
      j[123] = "AJ\u001bw5VUE]cRKK{\bm3ATH(k.KLTew3OLZ\u00145jFN%\\wmU[\u001a\u0004a2N0";
      j[124] = "M)So\u00061L)O179C)B9[\u000b\u0017d\u001eg\u0007\\O1O=T.R,Z\"7";
      j[125] = "FY\u0010P]jG^\u0014\\?=[F&@E3PU}SA?HKGL\u00006O:";
      j[126] = "\u0018\u001c`\u0000N^\u0007H.@vP\u000e\f\u0007W\fC\u0002\u0019;b\u0017T\u0000\u000b_R\u001dN]L=\u0002\n\u0006\fp";
      j[127] = "1g\u0014\u0018\u001f=swEZaɢ\n5J\u0002_'jt\tT\u001e";
      j[128] = "b3\u001d=\u0019? #L\u007fgϕY9\u00008\u00026(:\u001f$\u0019";
      j[129] = "Jz^ 3\u0002^u\u00184Tӏ;dO$.\u0019Gp@b:";
      j[130] = "\u000f$C\u0012WLM4\u0012P)Ը4v\u001d\b\u0017VT7^^V";
      j[131] = "s\u0003\u0018W,u2\\S\u001bu\r!]\u0007MlvJ\u0003Y\u0016l}3\u000b\\Ph}J";
      j[132] = "Da\u0012\u001e&n\u0002e\u0017U\u001dK6U5n\"|\u0000hR\u0005dx\u0005#";
      j[133] = "Q\u0014\u001e\u001fu_Z_F\u001d\u000el >#6Hk,eO\u000eo@\u001a\u001aDE7B";
      j[134] = "=xPu\u001f\u001d\u007fh\u00017aȴ\u0006*\u000eo_\u0007fkM9\u001e";
      j[135] = "\nK\u0014En\u0003H\u0012\u001dG\u0011\u0017\u001dV\u0011^}%M\u0015L\u0000\u0011\u001e\u001b[O\u0005sN\f\u0013\u001e9";
      j[136] = "wn<)\u001d`$\u007f:}\"~/bX,Fb$\u001e9'_| u>&\u001d%I";
      j[137] = "^\u0018wx.k\u001f[!9^p\r[O'%j\nFu'\"z`\u0016t~2;\u001c[)>n\u000b^\u0018wx.k\u001f[!9^";
      j[138] = "w~'zH5ta;a+!|~>xG\u0013.;g%\u0010Dt3&/\u0012+krc%+#ub mN!jd>\u001f";
      j[139] = "AUUg?}QT\rs\u0001(U\u0002\u0001o}AD\u0010\bu1,B\u0012\u001e\u0017{8Z\u000b\\z}:LiQ,=yL\u0010\u000ewxx>";
      j[140] = "c\t\f\u0004\u001d\u000e4\n\u000e\r\u0011d;S\u0017\u0018\b\u001c=Q\u0002\t\u001f)<I\n\t\u0003:7^k\u000f\u0013\u0001&J\u001aMJ\b$5\u0007\u001e\u0003ZfWW\tK\u000bZT\u0011\u0013N\u0018jL\u0017\u000f\u000fd";
      j[141] = "8]G@h#,\rTIPe-AoJ7|-VKQ7x\u0005TKJ1n@ZSP.l%XLV0\u001e&\u0003E\u000f>r:_IIP#{\u0001\u000fB)| D\u000e0";
      j[142] = "K\u0003Usd\u001c\t\u0013\u00041\u001aɬp\u0005Qjb\r\u001f_\u000e3t";
      j[143] = "Okh|^\t[;{uf^^`{q\u001elMlza\rHVl~I\u000fHMjh\f[\u000f\u000b3ju\u0004TN2\u0018";
      j[144] = "`Hcj\nC!YdekId~lv\u000eY\u001f\\tv\u0015Y%C5\u007f\u0012(&I5d\u0000\u0017~_j\u007fk";
      j[145] = "qE\u0013w8\\`X\u001c1\u0003X\u007f[\f,oj+\u001aRs\u0003GsB\u00104r\u0005*K\u0012K";
      j[146] = "be>D\u000fot:mBv3}%eK\u001b\u001dv'LO\bRz?oK\u0015 g\"zTv>p*<\u0014\u0014ngbm(O($$i\u0017\u0017>{?\u0002D\u001d#%g`\u0014\nkt[";
      j[147] = "c)kS\rG!9:\u0011s֢Xy6@MB'{3@\u0015";
      j[148] = "n\u0019Dl]=,\t\u0015.#дUK\u001av\u001d'5\nY \\";
      j[149] = "OV\r^-VZU]K\u00106hk-|JlOV\r^-VZU]K";
      j[150] = "\u007f{3\u000038bf&\u001fP/sc>\u0004<\u001d!&g^nJ\u007fe8_,zgc$\u001eP";
      j[151] = "~~\u0012\f\u000f{\"c\u001e\u0017~x{[\u000b\u0012\u001fmzzb\u0010\u001eiaj[\f\u0004uf\u0001\f\u001e\u0013yw8\u0010\u0004\u000f~\u001c";
      j[152] = "6~;\u001c[$35}\u0003CX`*x+m\u0012\u000fxf\fA1d\u007fgN\u0018X";
      j[153] = "\u0013\"D\u000f#^Q2\u0015M]](7]\u00179\rA?UHg4Q6A\u0017d]Y>\u001eI]";
      j[154] = "\u0013\u0003\tbQm\u0011\u000f\u0015j*ԛmP\tjT%WOHcST";
      j[155] = "r!fRos017\u0010\u0011ѷIs8H/i)2{\u001en";
      j[156] = "t<\u0007wR{6,V5,ØOnYm\u0012a//\u001a;S";
      j[157] = "\u0012c\u0017xbx\u0002u\u0007z\u0012i}b\u0019~l4G}XwkE\u0012s\nmc\u007f\r2\u0003j\u0012";
      j[158] = "?^^1>\u0014:Z\u0000)\u0005N0&Z2z\u0017`GK/uQ";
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
               var12 = D(78254311182947L, 0L);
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
               var23 = D(78254311182947L, 0L);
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
               var23 = D(78254311182947L, 0L);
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
         if (var8 != 228 && var8 != 194 && var8 != 231 && var8 != 'e') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 212) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'v') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 228) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 194) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 231) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_6E2431" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
