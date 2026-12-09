package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2596;
import net.minecraft.class_2828;
import net.minecraft.class_6373;
import net.minecraft.class_6374;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.events.game.C_8FBDD2;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Module_8EAD79 extends ToggleableModule {
   private int о;
   private class_2828 Ц;
   private boolean ʀ;
   private final Timer Ƕ;
   private final Set<class_6374> Â;
   private boolean ǵ;
   private final NumberSetting<Integer> Ɩ;
   private final NumberSetting<Integer> Ԑ;
   private final BooleanSetting ʌ;
   private final BooleanSetting ɣ;
   private final BooleanSetting o;
   private final NumberSetting<Integer> Ā;
   private int Ƴ;
   private final BooleanSetting Э;
   private final BooleanSetting Ĥ;
   private final BooleanSetting З;
   private final NumberSetting<Integer> ԝ;
   private final Queue<class_6373> ů;
   private final EnumSetting<Enum_C7FBF9> p;
   private boolean Ʉ;
   private static final long a = C_D10D50.a(-5418811357358264398L, -4029847937536185698L, MethodHandles.lookup().lookupClass()).a(129587641930563L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[181];
   private static final String[] k = new String[181];

   @Override
   public String getMetadata() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_8EAD79.a J
      // 03: ldc2_w 90256076803336
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 2339087398173255210
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w 2327561874555071625
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/impl/Module_8EAD79.p Lorg/rusherhack/core/setting/EnumSetting;
      // 1c: aload 3
      // 1d: ifnull 5f
      // 20: ldc2_w 2326358062711347313
      // 23: lload 1
      // 24: pop2
      // 25: pop2
      // 26: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 29: ldc2_w 2338414896831757585
      // 2c: lload 1
      // 2d: pop2
      // 2e: pop2
      // 2f: getstatic org/rusherhack/client/impl/Enum_C7FBF9.VANILLA Lorg/rusherhack/client/impl/Enum_C7FBF9;
      // 32: if_acmpeq 69
      // 35: goto 45
      // 38: ldc2_w 2340575911619025133
      // 3b: lload 1
      // 3c: pop2
      // 3d: pop2
      // 3e: checkcast net/minecraft/class_151
      // 41: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 44: athrow
      // 45: aload 0
      // 46: ldc2_w 2327561874555071625
      // 49: lload 1
      // 4a: pop2
      // 4b: pop2
      // 4c: getfield org/rusherhack/client/impl/Module_8EAD79.p Lorg/rusherhack/core/setting/EnumSetting;
      // 4f: goto 5f
      // 52: ldc2_w 2340575911619025133
      // 55: lload 1
      // 56: pop2
      // 57: pop2
      // 58: checkcast net/minecraft/class_151
      // 5b: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5e: athrow
      // 5f: ldc2_w 2337726524548217560
      // 62: lload 1
      // 63: pop2
      // 64: pop2
      // 65: invokevirtual org/rusherhack/core/setting/EnumSetting.getDisplayValue ()Ljava/lang/String;
      // 68: areturn
      // 69: sipush 1847
      // 6c: ldc2_w 5604459150455575593
      // 6f: lload 1
      // 70: lxor
      // 71: pop2
      // 72: pop
      // 73: ldc "H: %s, V: %s"
      // 75: ldc2_w 2328094312435365036
      // 78: lload 1
      // 79: pop2
      // 7a: pop2
      // 7b: checkcast java/lang/String
      // 7e: bipush 2
      // 7f: bipush 1
      // 80: dup
      // 81: pop2
      // 82: anewarray 130
      // 85: bipush 1
      // 86: dup
      // 87: pop2
      // 88: dup
      // 89: bipush 3
      // 8a: bipush 3
      // 8b: ixor
      // 8c: bipush 1
      // 8d: dup
      // 8e: pop2
      // 8f: aload 0
      // 90: ldc2_w 2338305421032471497
      // 93: lload 1
      // 94: pop2
      // 95: pop2
      // 96: getfield org/rusherhack/client/impl/Module_8EAD79.ԝ Lorg/rusherhack/core/setting/NumberSetting;
      // 99: ldc2_w 2326358062711347313
      // 9c: lload 1
      // 9d: pop2
      // 9e: pop2
      // 9f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // a2: aastore
      // a3: dup
      // a4: bipush 2
      // a5: bipush 3
      // a6: ixor
      // a7: dup
      // a8: dup
      // a9: pop2
      // aa: aload 0
      // ab: ldc2_w 2324081328321085898
      // ae: lload 1
      // af: pop2
      // b0: pop2
      // b1: getfield org/rusherhack/client/impl/Module_8EAD79.Ā Lorg/rusherhack/core/setting/NumberSetting;
      // b4: ldc2_w 2326358062711347313
      // b7: lload 1
      // b8: pop2
      // b9: pop2
      // ba: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // bd: aastore
      // be: ldc2_w 2341772571794599892
      // c1: lload 1
      // c2: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_8EAD79.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c7: areturn
   }

   @Subscribe
   private void F(C_8FBDD2 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_8EAD79.a J
      // 003: ldc2_w 108717486952689
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 9047497931495635923
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w 9046808230827663276
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_8EAD79.Э Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w 9057251926329247112
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w 9044117821832003044
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: aload 4
      // 038: ifnull 06c
      // 03b: ifne 04f
      // 03e: goto 04e
      // 041: ldc2_w 9043885090080687380
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast net/minecraft/class_151
      // 04a: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04d: athrow
      // 04e: return
      // 04f: ldc2_w 9056823936961803363
      // 052: lload 2
      // 053: pop2
      // 054: pop2
      // 055: getstatic org/rusherhack/client/impl/C_4AA912.Ź [I
      // 058: aload 0
      // 059: ldc2_w 9058104192598427340
      // 05c: lload 2
      // 05d: pop2
      // 05e: pop2
      // 05f: invokevirtual org/rusherhack/client/impl/events/game/C_8FBDD2.ҽ ()Lorg/rusherhack/client/impl/events/game/Enum_8A3BC9;
      // 062: ldc2_w 9047623959879943391
      // 065: lload 2
      // 066: pop2
      // 067: pop2
      // 068: invokevirtual java/lang/Enum.ordinal ()I
      // 06b: iaload
      // 06c: tableswitch 514 1 3 28 313 380
      // 088: aload 1
      // 089: bipush 0
      // 08a: ifne 1e5
      // 08d: ldc2_w 9057103704121466432
      // 090: lload 2
      // 091: pop2
      // 092: pop2
      // 093: getfield org/rusherhack/client/impl/Module_8EAD79.Ĥ Lorg/rusherhack/core/setting/BooleanSetting;
      // 096: ldc2_w 9057251926329247112
      // 099: lload 2
      // 09a: pop2
      // 09b: pop2
      // 09c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 09f: checkcast java/lang/Boolean
      // 0a2: ldc2_w 9044117821832003044
      // 0a5: lload 2
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0ab: aload 4
      // 0ad: ifnull 0fe
      // 0b0: goto 0c0
      // 0b3: ldc2_w 9043885090080687380
      // 0b6: lload 2
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: checkcast net/minecraft/class_151
      // 0bc: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0bf: athrow
      // 0c0: ifeq 26e
      // 0c3: goto 0d3
      // 0c6: ldc2_w 9043885090080687380
      // 0c9: lload 2
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: checkcast net/minecraft/class_151
      // 0cf: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d2: athrow
      // 0d3: ldc2_w 9060125665904402258
      // 0d6: lload 2
      // 0d7: pop2
      // 0d8: pop2
      // 0d9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0dc: ldc2_w 9058571073170534627
      // 0df: lload 2
      // 0e0: pop2
      // 0e1: pop2
      // 0e2: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0e5: ldc2_w 9059240628933177508
      // 0e8: lload 2
      // 0e9: pop2
      // 0ea: pop2
      // 0eb: invokevirtual net/minecraft/class_746.method_6115 ()Z
      // 0ee: goto 0fe
      // 0f1: ldc2_w 9043885090080687380
      // 0f4: lload 2
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: checkcast net/minecraft/class_151
      // 0fa: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fd: athrow
      // 0fe: aload 4
      // 100: ifnull 14d
      // 103: ifeq 194
      // 106: goto 116
      // 109: ldc2_w 9043885090080687380
      // 10c: lload 2
      // 10d: pop2
      // 10e: pop2
      // 10f: checkcast net/minecraft/class_151
      // 112: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 115: athrow
      // 116: ldc2_w 9060125665904402258
      // 119: lload 2
      // 11a: pop2
      // 11b: pop2
      // 11c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 11f: ldc2_w 9058571073170534627
      // 122: lload 2
      // 123: pop2
      // 124: pop2
      // 125: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 128: ldc2_w 9058153818133857262
      // 12b: lload 2
      // 12c: pop2
      // 12d: pop2
      // 12e: invokevirtual net/minecraft/class_1309.method_6030 ()Lnet/minecraft/class_1799;
      // 131: ldc2_w 9047719247079347193
      // 134: lload 2
      // 135: pop2
      // 136: pop2
      // 137: checkcast net/minecraft/class_1799
      // 13a: invokestatic org/rusherhack/client/C_C69C99.ε (Lnet/minecraft/class_1799;)Z
      // 13d: goto 14d
      // 140: ldc2_w 9043885090080687380
      // 143: lload 2
      // 144: pop2
      // 145: pop2
      // 146: checkcast net/minecraft/class_151
      // 149: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14c: athrow
      // 14d: aload 4
      // 14f: ifnull 190
      // 152: ifeq 194
      // 155: goto 165
      // 158: ldc2_w 9043885090080687380
      // 15b: lload 2
      // 15c: pop2
      // 15d: pop2
      // 15e: checkcast net/minecraft/class_151
      // 161: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 164: athrow
      // 165: ldc2_w 9060125665904402258
      // 168: lload 2
      // 169: pop2
      // 16a: pop2
      // 16b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 16e: ldc2_w 9058571073170534627
      // 171: lload 2
      // 172: pop2
      // 173: pop2
      // 174: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 177: ldc2_w 9046308746202519565
      // 17a: lload 2
      // 17b: pop2
      // 17c: pop2
      // 17d: invokevirtual net/minecraft/class_1297.method_5721 ()Z
      // 180: goto 190
      // 183: ldc2_w 9043885090080687380
      // 186: lload 2
      // 187: pop2
      // 188: pop2
      // 189: checkcast net/minecraft/class_151
      // 18c: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 18f: athrow
      // 190: ifeq 194
      // 193: return
      // 194: aload 0
      // 195: bipush 2
      // 196: bipush 3
      // 197: ixor
      // 198: dup
      // 199: dup
      // 19a: pop2
      // 19b: ldc2_w 9057756883145442370
      // 19e: lload 2
      // 19f: pop2
      // 1a0: pop2
      // 1a1: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 1a4: return
      // 1a5: aload 1
      // 1a6: ldc2_w 9043270216876395577
      // 1a9: lload 2
      // 1aa: pop2
      // 1ab: pop2
      // 1ac: getfield org/rusherhack/client/impl/Module_8EAD79.o Lorg/rusherhack/core/setting/BooleanSetting;
      // 1af: ldc2_w 9057251926329247112
      // 1b2: lload 2
      // 1b3: pop2
      // 1b4: pop2
      // 1b5: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1b8: checkcast java/lang/Boolean
      // 1bb: ldc2_w 9044117821832003044
      // 1be: lload 2
      // 1bf: pop2
      // 1c0: pop2
      // 1c1: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1c4: ifeq 26e
      // 1c7: aload 0
      // 1c8: bipush 3
      // 1c9: bipush 5
      // 1ca: iand
      // 1cb: dup
      // 1cc: dup
      // 1cd: pop2
      // 1ce: ldc2_w 9057756883145442370
      // 1d1: lload 2
      // 1d2: pop2
      // 1d3: pop2
      // 1d4: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 1d7: return
      // 1d8: ldc2_w 9043885090080687380
      // 1db: lload 2
      // 1dc: pop2
      // 1dd: pop2
      // 1de: checkcast net/minecraft/class_151
      // 1e1: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e4: athrow
      // 1e5: goto 089
      // 1e8: aload 1
      // 1e9: ldc2_w 9047114179288605160
      // 1ec: lload 2
      // 1ed: pop2
      // 1ee: pop2
      // 1ef: getfield org/rusherhack/client/impl/Module_8EAD79.ɣ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1f2: ldc2_w 9057251926329247112
      // 1f5: lload 2
      // 1f6: pop2
      // 1f7: pop2
      // 1f8: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1fb: checkcast java/lang/Boolean
      // 1fe: aload 4
      // 200: ifnull 242
      // 203: ldc2_w 9044117821832003044
      // 206: lload 2
      // 207: pop2
      // 208: pop2
      // 209: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 20c: ifeq 26e
      // 20f: goto 21f
      // 212: ldc2_w 9043885090080687380
      // 215: lload 2
      // 216: pop2
      // 217: pop2
      // 218: checkcast net/minecraft/class_151
      // 21b: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 21e: athrow
      // 21f: aload 1
      // 220: ldc2_w 9057893096390242672
      // 223: lload 2
      // 224: pop2
      // 225: pop2
      // 226: getfield org/rusherhack/client/impl/Module_8EAD79.p Lorg/rusherhack/core/setting/EnumSetting;
      // 229: ldc2_w 9057251926329247112
      // 22c: lload 2
      // 22d: pop2
      // 22e: pop2
      // 22f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 232: goto 242
      // 235: ldc2_w 9043885090080687380
      // 238: lload 2
      // 239: pop2
      // 23a: pop2
      // 23b: checkcast net/minecraft/class_151
      // 23e: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 241: athrow
      // 242: ldc2_w 9045204287109222869
      // 245: lload 2
      // 246: pop2
      // 247: pop2
      // 248: getstatic org/rusherhack/client/impl/Enum_C7FBF9.GRIM Lorg/rusherhack/client/impl/Enum_C7FBF9;
      // 24b: if_acmpeq 26e
      // 24e: aload 0
      // 24f: bipush 3
      // 250: bipush 1
      // 251: ishr
      // 252: dup
      // 253: dup
      // 254: pop2
      // 255: ldc2_w 9057756883145442370
      // 258: lload 2
      // 259: pop2
      // 25a: pop2
      // 25b: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 25e: goto 26e
      // 261: ldc2_w 9043885090080687380
      // 264: lload 2
      // 265: pop2
      // 266: pop2
      // 267: checkcast net/minecraft/class_151
      // 26a: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 26d: athrow
      // 26e: return
   }

   @Subscribe(
      stage = Stage.PRE,
      priority = -1000
   )
   private void І(EventPacket$Send param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_8EAD79.a J
      // 003: ldc2_w 78879477608986
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6961423509303191240
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 6
      // 016: aload 6
      // 018: ldc2_w -6962779864424033381
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_8EAD79.p Lorg/rusherhack/core/setting/EnumSetting;
      // 021: ldc2_w -6963981199419299997
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast org/rusherhack/client/impl/Enum_C7FBF9
      // 02d: ldc2_w -6961654766835239163
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Enum.ordinal ()I
      // 036: lookupswitch 681 2 1 26 2 169
      // 050: aload 1
      // 051: goto 061
      // 054: ldc2_w -6959907710809085953
      // 057: lload 2
      // 058: pop2
      // 059: pop2
      // 05a: checkcast net/minecraft/class_151
      // 05d: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 060: athrow
      // 061: bipush 0
      // 062: ifne 061
      // 065: ldc2_w -6963779187021845327
      // 068: lload 2
      // 069: pop2
      // 06a: pop2
      // 06b: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 06e: dup
      // 06f: astore 0
      // 070: aload 4
      // 072: ifnull 09c
      // 075: instanceof net/minecraft/class_2828
      // 078: ifeq 0c3
      // 07b: goto 08b
      // 07e: ldc2_w -6959907710809085953
      // 081: lload 2
      // 082: pop2
      // 083: pop2
      // 084: checkcast net/minecraft/class_151
      // 087: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08a: athrow
      // 08b: aload 0
      // 08c: goto 09c
      // 08f: ldc2_w -6959907710809085953
      // 092: lload 2
      // 093: pop2
      // 094: pop2
      // 095: checkcast net/minecraft/class_151
      // 098: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09b: athrow
      // 09c: checkcast net/minecraft/class_2828
      // 09f: astore 5
      // 0a1: aload 4
      // 0a3: ifnull 0de
      // 0a6: aload 1
      // 0a7: ldc2_w -6963482672428371684
      // 0aa: lload 2
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: invokevirtual org/rusherhack/core/event/type/EventCancellable.isCancelled ()Z
      // 0b0: ifeq 0d1
      // 0b3: goto 0c3
      // 0b6: ldc2_w -6959907710809085953
      // 0b9: lload 2
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: checkcast net/minecraft/class_151
      // 0bf: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c2: athrow
      // 0c3: return
      // 0c4: ldc2_w -6959907710809085953
      // 0c7: lload 2
      // 0c8: pop2
      // 0c9: pop2
      // 0ca: checkcast net/minecraft/class_151
      // 0cd: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d0: athrow
      // 0d1: aload 6
      // 0d3: aload 5
      // 0d5: ldc2_w -6963962295982099739
      // 0d8: lload 2
      // 0d9: pop2
      // 0da: pop2
      // 0db: putfield org/rusherhack/client/impl/Module_8EAD79.Ц Lnet/minecraft/class_2828;
      // 0de: return
      // 0df: aload 1
      // 0e0: ldc2_w -6963779187021845327
      // 0e3: lload 2
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 0e9: dup
      // 0ea: astore 0
      // 0eb: instanceof net/minecraft/class_6374
      // 0ee: aload 4
      // 0f0: ifnull 240
      // 0f3: ifeq 21e
      // 0f6: goto 106
      // 0f9: ldc2_w -6959907710809085953
      // 0fc: lload 2
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: checkcast net/minecraft/class_151
      // 102: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 105: athrow
      // 106: aload 0
      // 107: checkcast net/minecraft/class_6374
      // 10a: astore 5
      // 10c: aload 6
      // 10e: ldc2_w -6962538840633434285
      // 111: lload 2
      // 112: pop2
      // 113: pop2
      // 114: getfield org/rusherhack/client/impl/Module_8EAD79.о I
      // 117: aload 4
      // 119: ifnull 240
      // 11c: ifne 21e
      // 11f: goto 12f
      // 122: ldc2_w -6959907710809085953
      // 125: lload 2
      // 126: pop2
      // 127: pop2
      // 128: checkcast net/minecraft/class_151
      // 12b: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12e: athrow
      // 12f: aload 6
      // 131: ldc2_w -6961578418269235718
      // 134: lload 2
      // 135: pop2
      // 136: pop2
      // 137: getfield org/rusherhack/client/impl/Module_8EAD79.Â Ljava/util/Set;
      // 13a: aload 4
      // 13c: ifnull 1ac
      // 13f: goto 14f
      // 142: ldc2_w -6959907710809085953
      // 145: lload 2
      // 146: pop2
      // 147: pop2
      // 148: checkcast net/minecraft/class_151
      // 14b: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14e: athrow
      // 14f: aload 5
      // 151: ldc2_w -6962273717880767977
      // 154: lload 2
      // 155: pop2
      // 156: pop2
      // 157: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 15c: ifeq 196
      // 15f: goto 16f
      // 162: ldc2_w -6959907710809085953
      // 165: lload 2
      // 166: pop2
      // 167: pop2
      // 168: checkcast net/minecraft/class_151
      // 16b: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16e: athrow
      // 16f: aload 6
      // 171: ldc2_w -6961578418269235718
      // 174: lload 2
      // 175: pop2
      // 176: pop2
      // 177: getfield org/rusherhack/client/impl/Module_8EAD79.Â Ljava/util/Set;
      // 17a: aload 5
      // 17c: ldc2_w -6965175776425893359
      // 17f: lload 2
      // 180: pop2
      // 181: pop2
      // 182: invokeinterface java/util/Set.remove (Ljava/lang/Object;)Z 2
      // 187: pop
      // 188: return
      // 189: ldc2_w -6959907710809085953
      // 18c: lload 2
      // 18d: pop2
      // 18e: pop2
      // 18f: checkcast net/minecraft/class_151
      // 192: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 195: athrow
      // 196: aload 6
      // 198: ldc2_w -6960335232725379612
      // 19b: lload 2
      // 19c: pop2
      // 19d: pop2
      // 19e: getfield org/rusherhack/client/impl/Module_8EAD79.ů Ljava/util/Queue;
      // 1a1: ldc2_w -6962726621381922211
      // 1a4: lload 2
      // 1a5: pop2
      // 1a6: pop2
      // 1a7: invokeinterface java/util/Queue.poll ()Ljava/lang/Object; 1
      // 1ac: checkcast net/minecraft/class_6373
      // 1af: dup
      // 1b0: astore 0
      // 1b1: aload 4
      // 1b3: ifnull 23d
      // 1b6: ifnull 21e
      // 1b9: goto 1c9
      // 1bc: ldc2_w -6959907710809085953
      // 1bf: lload 2
      // 1c0: pop2
      // 1c1: pop2
      // 1c2: checkcast net/minecraft/class_151
      // 1c5: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c8: athrow
      // 1c9: new net/minecraft/class_6374
      // 1cc: dup
      // 1cd: aload 0
      // 1ce: ldc2_w -6963005629060018374
      // 1d1: lload 2
      // 1d2: pop2
      // 1d3: pop2
      // 1d4: invokevirtual net/minecraft/class_6373.method_36950 ()I
      // 1d7: invokespecial net/minecraft/class_6374.<init> (I)V
      // 1da: astore 7
      // 1dc: aload 6
      // 1de: ldc2_w -6961578418269235718
      // 1e1: lload 2
      // 1e2: pop2
      // 1e3: pop2
      // 1e4: getfield org/rusherhack/client/impl/Module_8EAD79.Â Ljava/util/Set;
      // 1e7: aload 7
      // 1e9: ldc2_w -6966832955368265444
      // 1ec: lload 2
      // 1ed: pop2
      // 1ee: pop2
      // 1ef: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 1f4: ldc2_w -6965048721147986503
      // 1f7: lload 2
      // 1f8: pop2
      // 1f9: pop2
      // 1fa: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1fd: ldc2_w -6963225586647199224
      // 200: lload 2
      // 201: pop2
      // 202: pop2
      // 203: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 206: ldc2_w -6966694935925932866
      // 209: lload 2
      // 20a: pop2
      // 20b: pop2
      // 20c: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 20f: aload 7
      // 211: ldc2_w -6964471196153456173
      // 214: lload 2
      // 215: pop2
      // 216: pop2
      // 217: checkcast net/minecraft/class_2596
      // 21a: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 21d: pop
      // 21e: aload 1
      // 21f: aload 4
      // 221: ifnull 244
      // 224: ldc2_w -6963779187021845327
      // 227: lload 2
      // 228: pop2
      // 229: pop2
      // 22a: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 22d: goto 23d
      // 230: ldc2_w -6959907710809085953
      // 233: lload 2
      // 234: pop2
      // 235: pop2
      // 236: checkcast net/minecraft/class_151
      // 239: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 23c: athrow
      // 23d: instanceof net/minecraft/class_2824
      // 240: ifeq 2df
      // 243: aload 1
      // 244: ldc2_w -6958425329138448508
      // 247: lload 2
      // 248: pop2
      // 249: pop2
      // 24a: invokevirtual org/rusherhack/core/event/type/Event.getStage ()Lorg/rusherhack/core/event/stage/Stage;
      // 24d: ldc2_w -6959337678522534845
      // 250: lload 2
      // 251: pop2
      // 252: pop2
      // 253: getstatic org/rusherhack/core/event/stage/Stage.PRE Lorg/rusherhack/core/event/stage/Stage;
      // 256: if_acmpne 2df
      // 259: aload 6
      // 25b: goto 26b
      // 25e: ldc2_w -6959907710809085953
      // 261: lload 2
      // 262: pop2
      // 263: pop2
      // 264: checkcast net/minecraft/class_151
      // 267: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 26a: athrow
      // 26b: ldc2_w -6960335232725379612
      // 26e: lload 2
      // 26f: pop2
      // 270: pop2
      // 271: getfield org/rusherhack/client/impl/Module_8EAD79.ů Ljava/util/Queue;
      // 274: ldc2_w -6962726621381922211
      // 277: lload 2
      // 278: pop2
      // 279: pop2
      // 27a: invokeinterface java/util/Queue.poll ()Ljava/lang/Object; 1
      // 27f: checkcast net/minecraft/class_6373
      // 282: dup
      // 283: astore 5
      // 285: ifnull 2df
      // 288: new net/minecraft/class_6374
      // 28b: dup
      // 28c: aload 5
      // 28e: ldc2_w -6963005629060018374
      // 291: lload 2
      // 292: pop2
      // 293: pop2
      // 294: invokevirtual net/minecraft/class_6373.method_36950 ()I
      // 297: invokespecial net/minecraft/class_6374.<init> (I)V
      // 29a: astore 0
      // 29b: aload 6
      // 29d: dup
      // 29e: ldc2_w -6961578418269235718
      // 2a1: lload 2
      // 2a2: pop2
      // 2a3: pop2
      // 2a4: getfield org/rusherhack/client/impl/Module_8EAD79.Â Ljava/util/Set;
      // 2a7: aload 0
      // 2a8: ldc2_w -6966832955368265444
      // 2ab: lload 2
      // 2ac: pop2
      // 2ad: pop2
      // 2ae: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 2b3: ldc2_w -6965048721147986503
      // 2b6: lload 2
      // 2b7: pop2
      // 2b8: pop2
      // 2b9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2bc: ldc2_w -6963225586647199224
      // 2bf: lload 2
      // 2c0: pop2
      // 2c1: pop2
      // 2c2: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2c5: ldc2_w -6966694935925932866
      // 2c8: lload 2
      // 2c9: pop2
      // 2ca: pop2
      // 2cb: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 2ce: aload 0
      // 2cf: ldc2_w -6964471196153456173
      // 2d2: lload 2
      // 2d3: pop2
      // 2d4: pop2
      // 2d5: checkcast net/minecraft/class_2596
      // 2d8: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 2db: pop
      // 2dc: goto 26b
      // 2df: return
   }

   @Subscribe
   private void q(EventPacket$Receive param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_8EAD79.a J
      // 03: ldc2_w 119674599789819
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: aload 1
      // 0a: astore 0
      // 0b: astore 1
      // 0c: aload 1
      // 0d: ldc2_w -450896589121178246
      // 10: lload 2
      // 11: pop2
      // 12: pop2
      // 13: getfield org/rusherhack/client/impl/Module_8EAD79.p Lorg/rusherhack/core/setting/EnumSetting;
      // 16: ldc2_w -451524806871793278
      // 19: lload 2
      // 1a: pop2
      // 1b: pop2
      // 1c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1f: ldc2_w -465132504982793488
      // 22: lload 2
      // 23: pop2
      // 24: pop2
      // 25: getstatic org/rusherhack/client/impl/Enum_C7FBF9.JUMP Lorg/rusherhack/client/impl/Enum_C7FBF9;
      // 28: if_acmpeq 59
      // 2b: ldc2_w -453167577329099944
      // 2e: lload 2
      // 2f: pop2
      // 30: pop2
      // 31: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 34: ldc2_w -451331576047340311
      // 37: lload 2
      // 38: pop2
      // 39: pop2
      // 3a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 3d: ldc2_w -451610649570681277
      // 40: lload 2
      // 41: pop2
      // 42: pop2
      // 43: invokevirtual net/minecraft/class_1309.method_6128 ()Z
      // 46: ifeq 67
      // 49: goto 59
      // 4c: ldc2_w -466021794814066402
      // 4f: lload 2
      // 50: pop2
      // 51: pop2
      // 52: checkcast net/minecraft/class_151
      // 55: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 58: athrow
      // 59: return
      // 5a: ldc2_w -466021794814066402
      // 5d: lload 2
      // 5e: pop2
      // 5f: pop2
      // 60: checkcast net/minecraft/class_151
      // 63: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 66: athrow
      // 67: aload 1
      // 68: aload 0
      // 69: ldc2_w -451902766622602672
      // 6c: lload 2
      // 6d: pop2
      // 6e: pop2
      // 6f: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 72: aload 0
      // 73: ldc2_w -465975836611578509
      // 76: lload 2
      // 77: pop2
      // 78: pop2
      // 79: checkcast org/rusherhack/client/api/events/network/EventPacket$Receive
      // 7c: checkcast net/minecraft/class_2596
      // 7f: invokevirtual org/rusherhack/client/impl/Module_8EAD79.Ț (Lnet/minecraft/class_2596;Lorg/rusherhack/client/api/events/network/EventPacket$Receive;)V
      // 82: return
   }

   public Module_8EAD79() {
      long var1 = a ^ 63726447860208L;
      int var10003 = 3265;
      long var10004 = 865520649663089454L ^ var1;
      short var60 = 7348;
      long var10005 = 7024286365555563341L ^ var1;
      var10005 = 3787418131063785319L;
      super("Velocity", "Reduces knockback velocity", ModuleCategory.MOVEMENT);
      short var87 = 13159;
      long var10006 = 9156143253260645516L ^ var1;
      var10006 = 3798617589462933588L;
      int var142 = 2 ^ 3;
      int var10008 = 2 ^ 3;
      long var10007 = 3784572281187281599L;
      this.Э = new BooleanSetting("Pushing", Boolean.valueOf((boolean)var142));
      short var61 = 10259;
      var10005 = 3947435066946793449L ^ var1;
      var10005 = 3798876051702012554L;
      int var90 = 3 & 5;
      int var157 = 3 & 5;
      var10006 = 3784572281187281599L;
      this.Ĥ = new BooleanSetting("Entities", Boolean.valueOf((boolean)var90));
      var10003 = (short)26249;
      var10004 = 7599448407198261600L ^ var1;
      var10004 = 3798617589462933588L;
      int var64 = 3 >> 1;
      int var144 = 3 >> 1;
      var10005 = 3784572281187281599L;
      BooleanSetting var10001 = new BooleanSetting("Water", Boolean.valueOf((boolean)var64));
      BooleanSupplier var10002 = () -> {
         long var1x = a ^ 68294692437564L;

         try {
            long var4x = 6014914893212065725L;
            var4x = 6015839738345483077L;
            Object var10000x = this.p.getValue();
            var4x = 6001707988533739288L;
            if (var10000x != Enum_C7FBF9.GRIM) {
               int var7x = 3 & 5;
               return (boolean)(3 & 5);
            }
         } catch (class_151 var3x) {
            long var10001x = 6003027202741316569L;
            throw a(var3x);
         }

         boolean var10002x = true;
         return false;
      };
      long var26 = 3799111556845965580L;
      this.ɣ = var10001.setVisibility(var10002);
      short var65 = 8990;
      var10005 = 7643720447270626557L ^ var1;
      var10005 = 3798876051702012554L;
      int var94 = 3 >> 1;
      int var158 = 3 >> 1;
      var10006 = 3784572281187281599L;
      this.o = new BooleanSetting("Blocks", Boolean.valueOf((boolean)var94));
      short var66 = 8588;
      var10005 = 2502107881919620717L ^ var1;
      var10005 = 3798617589462933588L;
      String var67 = "Mode";
      var10005 = 3785988022113079497L;
      this.p = new EnumSetting<>(var67, Enum_C7FBF9.NEW_GRIM);
      var10003 = (short)5996;
      var10004 = 2955434373008199824L ^ var1;
      var10004 = 3798876051702012554L;
      int var70 = 5 >> 3;
      boolean var146 = true;
      var10005 = 3796659010228511099L;
      Integer var71 = var70;
      int var99 = 3 >> 2;
      boolean var159 = true;
      var10006 = 3796659010228511099L;
      Integer var100 = var99;
      int var148 = d<"e">(29354, 1979031362469118078L ^ var1);
      short var166 = 1;
      var10007 = 3796659010228511099L;
      NumberSetting var3 = new NumberSetting<>("Horizontal", var71, var100, var148);
      var10002 = () -> {
         long var1x = a ^ 99597123175747L;

         try {
            long var4x = 7495715679398044866L;
            var4x = 7495092410759172154L;
            Object var10000x = this.p.getValue();
            var4x = 7508540930805515080L;
            if (var10000x != Enum_C7FBF9.JUMP) {
               int var7x = 4 ^ 5;
               return (boolean)(4 ^ 5);
            }
         } catch (class_151 var3x) {
            long var10001x = 7507621418396487846L;
            throw a(var3x);
         }

         boolean var10002x = true;
         return false;
      };
      long var28 = 3785359669504746720L;
      this.ԝ = var3.setVisibility(var10002);
      short var15 = 23777;
      long var29 = 3035879033818241798L ^ var1;
      long var30 = 3798617589462933588L;
      String var16 = "Vertical";
      var10003 = 3 & 4;
      boolean var101 = true;
      var10004 = 3796659010228511099L;
      Integer var32 = var10003;
      int var73 = 5 >> 3;
      boolean var149 = true;
      var10005 = 3796659010228511099L;
      Integer var74 = var73;
      int var103 = d<"e">(16049, 4712040986393742435L ^ var1);
      boolean var161 = true;
      var10006 = 3796659010228511099L;
      NumberSetting var4 = new NumberSetting<>(var16, var32, var74, var103);
      var10002 = () -> {
         long var1x = a ^ 120557707770060L;

         try {
            long var4x = 1551796296416090445L;
            var4x = 1552859955650604469L;
            Object var10000x = this.p.getValue();
            var4x = 1566273010134531783L;
            if (var10000x != Enum_C7FBF9.JUMP) {
               int var7x = 2 ^ 3;
               return (boolean)(2 ^ 3);
            }
         } catch (class_151 var3x) {
            long var10001x = 1567071078635695401L;
            throw a(var3x);
         }

         boolean var10002x = true;
         return false;
      };
      long var33 = 3785359669504746720L;
      this.Ā = var4.setVisibility(var10002);
      short var18 = 9057;
      long var34 = 3403957336422884506L ^ var1;
      long var35 = 3798876051702012554L;
      int var36 = d<"e">(26068, 2769234634209548035L ^ var1);
      boolean var104 = true;
      var10004 = 3796659010228511099L;
      Integer var37 = var36;
      int var76 = d<"e">(7132, 4774827498599655689L ^ var1);
      boolean var151 = true;
      var10005 = 3796659010228511099L;
      Integer var77 = var76;
      int var106 = d<"e">(14121, 6654965838667023857L ^ var1);
      boolean var162 = true;
      var10006 = 3796659010228511099L;
      NumberSetting var5 = new NumberSetting<>("TransactionDelay", var37, var77, var106);
      var10002 = () -> {
         long var1x = a ^ 175400823161L;

         try {
            long var4x = -8918117854217680648L;
            var4x = -8918903610543752192L;
            Object var10000x = this.p.getValue();
            var4x = -8934101721830744000L;
            if (var10000x == Enum_C7FBF9.NEW_GRIM) {
               int var7x = 3 >> 1;
               return (boolean)(3 >> 1);
            }
         } catch (class_151 var3x) {
            long var10001x = -8932266048259687268L;
            throw a(var3x);
         }

         boolean var10002x = true;
         return false;
      };
      long var38 = 3785359669504746720L;
      NumberSetting var6 = var5.setVisibility(var10002);
      int var20 = 3 >> 1;
      int var78 = 3 >> 1;
      long var39 = 3784989155291328311L;
      this.Ԑ = var6.setHidden((boolean)var20);
      short var21 = 7776;
      long var40 = 8323674935889467778L ^ var1;
      long var41 = 3798617589462933588L;
      String var22 = "PauseTicks";
      int var42 = d<"e">(7132, 4774827498599655689L ^ var1);
      boolean var107 = true;
      var10004 = 3796659010228511099L;
      Integer var43 = var42;
      int var80 = 5 >> 2;
      int var153 = 5 >> 2;
      var10005 = 3796659010228511099L;
      Integer var81 = var80;
      int var109 = d<"e">(12373, 150830408696136325L ^ var1);
      boolean var163 = true;
      var10006 = 3796659010228511099L;
      NumberSetting var7 = new NumberSetting<>(var22, var43, var81, var109);
      var10002 = () -> {
         long var1x = a ^ 56110494918701L;

         try {
            long var4x = -8833731301398591060L;
            var4x = -8832258934929801900L;
            Object var10000x = this.p.getValue();
            var4x = -8838451770822188780L;
            if (var10000x == Enum_C7FBF9.NEW_GRIM) {
               int var7x = 3 >> 1;
               return (boolean)(3 >> 1);
            }
         } catch (class_151 var3x) {
            long var10001x = -8836620495301837368L;
            throw a(var3x);
         }

         boolean var10002x = true;
         return false;
      };
      long var44 = 3785359669504746720L;
      NumberSetting var8 = var7.setVisibility(var10002);
      int var24 = 4 ^ 5;
      int var82 = 4 ^ 5;
      long var45 = 3784989155291328311L;
      this.Ɩ = var8.setHidden((boolean)var24);
      var166 = 22593;
      long var10009 = 3255197300155965357L ^ var1;
      var10009 = 3798876051702012554L;
      int var173 = 2 & 5;
      int var10011 = 1;
      long var10010 = 3784572281187281599L;
      BooleanSetting var155 = new BooleanSetting("Debug", Boolean.valueOf((boolean)var173));
      int var164 = 5 >> 2;
      int var174 = 5 >> 2;
      long var168 = 3798384223428713931L;
      this.ʌ = var155.setHidden((boolean)var164);
      var166 = 1826;
      var10009 = 1561982581158904006L ^ var1;
      var10009 = 3798617589462933588L;
      String var170 = "GrimMotionTest";
      int var177 = 4 ^ 5;
      var10011 = 4 ^ 5;
      var10010 = 3784572281187281599L;
      BooleanSetting var156 = new BooleanSetting(var170, Boolean.valueOf((boolean)var177));
      int var165 = 3 & 5;
      int var178 = 3 & 5;
      long var171 = 3798384223428713931L;
      this.З = var156.setHidden((boolean)var165);
      this.ů = new ArrayDeque<>();
      this.Â = new HashSet<>();
      this.Ƕ = new Timer();
      boolean var46 = true;
      String[] var9 = new String[3];
      boolean var47 = true;
      int var48 = 3 & 4;
      boolean var110 = true;
      short var83 = 27139;
      var10005 = 8270961975920225763L ^ var1;
      var10005 = 3798876051702012554L;
      var9[var48] = "AntiKnockback";
      var48 = 3 & 5;
      int var113 = 3 & 5;
      byte var84 = 21;
      var10005 = 8175400090916521976L ^ var1;
      var10005 = 3798617589462933588L;
      var9[var48] = "AntiKB";
      boolean var116 = true;
      short var85 = 30666;
      var10005 = 2105214775598018594L ^ var1;
      var10005 = 3798876051702012554L;
      var9[2] = "NoPush";
      e<"ç">(this, var9, 3799754863895803519L, var1);
      long var10 = 3786932669316159149L;
      BooleanSetting var10000 = this.Э;
      int var50 = 1;
      Setting[] var11 = new Setting[3];
      var50 = (boolean)1;
      var50 = 5 >> 3;
      boolean var119 = true;
      var10005 = 3796552905535887169L;
      var11[var50] = this.Ĥ;
      var50 = 5 >> 2;
      int var121 = 5 >> 2;
      var10005 = 3786565747218376937L;
      var11[var50] = this.ɣ;
      boolean var123 = true;
      var10005 = 3783442931360253240L;
      var11[2] = this.o;
      e<"ç">(var10000, var11, 3783182980159164994L, var1);
      int var12 = d<"e">(30400, 4622094420411859987L ^ var1);
      int var54 = 1;
      Setting[] var13 = new Setting[var12];
      var54 = (boolean)1;
      var54 = 3 >> 2;
      boolean var125 = true;
      var10005 = 3786932669316159149L;
      var13[var54] = this.Э;
      var54 = 2 ^ 3;
      int var127 = 2 ^ 3;
      var10005 = 3798015332559681649L;
      var13[var54] = this.p;
      boolean var129 = true;
      var10005 = 3786189761395207985L;
      var13[2] = this.ԝ;
      boolean var131 = true;
      var10005 = 3798962501930865970L;
      var13[3] = this.Ā;
      boolean var133 = true;
      var10005 = 3797421362511883039L;
      var13[4] = this.Ԑ;
      boolean var135 = true;
      var10005 = 3798573641452652231L;
      var13[5] = this.Ɩ;
      var54 = d<"e">(13873, 8691374695873873120L ^ var1);
      boolean var137 = true;
      var10005 = 3797182880502864746L;
      var13[var54] = this.ʌ;
      var54 = d<"e">(5062, 7469703258407870736L ^ var1);
      boolean var139 = true;
      var10005 = 3784037827795544161L;
      var13[var54] = this.З;
      e<"ç">(this, var13, 3786110689628866500L, var1);
   }

   @Subscribe(
      priority = -1000,
      stage = Stage.ALL
   )
   private void ě(EventPlayerUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_8EAD79.a J
      // 003: ldc2_w 89210924806867
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 2282507717768354289
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w 2281880470725453221
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.getStage ()Lorg/rusherhack/core/event/stage/Stage;
      // 021: ldc2_w 2279491969156232330
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: getstatic org/rusherhack/core/event/stage/Stage.PRE Lorg/rusherhack/core/event/stage/Stage;
      // 02a: ldc2_w 2276199006333899664
      // 02d: lload 2
      // 02e: pop2
      // 02f: pop2
      // 030: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 033: aload 4
      // 035: ifnull 065
      // 038: ifeq 116
      // 03b: goto 04b
      // 03e: ldc2_w 2278933911373178678
      // 041: lload 2
      // 042: pop2
      // 043: pop2
      // 044: checkcast net/minecraft/class_151
      // 047: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04a: athrow
      // 04b: aload 1
      // 04c: ldc2_w 2278595478681540935
      // 04f: lload 2
      // 050: pop2
      // 051: pop2
      // 052: getfield org/rusherhack/client/impl/Module_8EAD79.Ƴ I
      // 055: goto 065
      // 058: ldc2_w 2278933911373178678
      // 05b: lload 2
      // 05c: pop2
      // 05d: pop2
      // 05e: checkcast net/minecraft/class_151
      // 061: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 064: athrow
      // 065: aload 4
      // 067: ifnull 0c1
      // 06a: ifle 116
      // 06d: goto 07d
      // 070: ldc2_w 2278933911373178678
      // 073: lload 2
      // 074: pop2
      // 075: pop2
      // 076: checkcast net/minecraft/class_151
      // 079: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07c: athrow
      // 07d: aload 1
      // 07e: aload 4
      // 080: ifnull 0fc
      // 083: goto 093
      // 086: ldc2_w 2278933911373178678
      // 089: lload 2
      // 08a: pop2
      // 08b: pop2
      // 08c: checkcast net/minecraft/class_151
      // 08f: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 092: athrow
      // 093: ldc2_w 2274640382432342089
      // 096: lload 2
      // 097: pop2
      // 098: pop2
      // 099: getfield org/rusherhack/client/impl/Module_8EAD79.ʌ Lorg/rusherhack/core/setting/BooleanSetting;
      // 09c: ldc2_w 2275410041137309610
      // 09f: lload 2
      // 0a0: pop2
      // 0a1: pop2
      // 0a2: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0a5: checkcast java/lang/Boolean
      // 0a8: ldc2_w 2279132566652460998
      // 0ab: lload 2
      // 0ac: pop2
      // 0ad: pop2
      // 0ae: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0b1: goto 0c1
      // 0b4: ldc2_w 2278933911373178678
      // 0b7: lload 2
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: checkcast net/minecraft/class_151
      // 0bd: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c0: athrow
      // 0c1: ifeq 0fb
      // 0c4: ldc2_w 2276978612852383175
      // 0c7: lload 2
      // 0c8: pop2
      // 0c9: pop2
      // 0ca: invokestatic java/lang/System.currentTimeMillis ()J
      // 0cd: sipush 31778
      // 0d0: ldc2_w 238419304857817323
      // 0d3: lload 2
      // 0d4: lxor
      // 0d5: pop2
      // 0d6: pop
      // 0d7: ldc_w " sent 2"
      // 0da: invokedynamic makeConcatWithConstants (JLjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 0df: ldc2_w 2278797215998519819
      // 0e2: lload 2
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: checkcast java/lang/String
      // 0e8: invokestatic org/rusherhack/client/api/utils/ChatUtils.print (Ljava/lang/String;)V
      // 0eb: goto 0fb
      // 0ee: ldc2_w 2278933911373178678
      // 0f1: lload 2
      // 0f2: pop2
      // 0f3: pop2
      // 0f4: checkcast net/minecraft/class_151
      // 0f7: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fa: athrow
      // 0fb: aload 1
      // 0fc: dup
      // 0fd: ldc2_w 2278595478681540935
      // 100: lload 2
      // 101: pop2
      // 102: pop2
      // 103: getfield org/rusherhack/client/impl/Module_8EAD79.Ƴ I
      // 106: bipush 4
      // 107: bipush 5
      // 108: ixor
      // 109: dup
      // 10a: dup
      // 10b: pop2
      // 10c: isub
      // 10d: ldc2_w 2278595478681540935
      // 110: lload 2
      // 111: pop2
      // 112: pop2
      // 113: putfield org/rusherhack/client/impl/Module_8EAD79.Ƴ I
      // 116: return
   }

   private void Ț(class_2596<?> param1, EventPacket$Receive param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_8EAD79.a J
      // 003: ldc2_w 108067331225130
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 1969247072799661320
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 5
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w 1976826723389331371
      // 01b: lload 3
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_8EAD79.p Lorg/rusherhack/core/setting/EnumSetting;
      // 021: ldc2_w 1975622327479608147
      // 024: lload 3
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: ldc2_w 1968305790419025683
      // 02d: lload 3
      // 02e: pop2
      // 02f: pop2
      // 030: getstatic org/rusherhack/client/impl/Enum_C7FBF9.NEW_GRIM Lorg/rusherhack/client/impl/Enum_C7FBF9;
      // 033: if_acmpne 1e4
      // 036: aload 0
      // 037: instanceof net/minecraft/class_2708
      // 03a: aload 5
      // 03c: ifnull 0d6
      // 03f: goto 04f
      // 042: ldc2_w 1970700023950042063
      // 045: lload 3
      // 046: pop2
      // 047: pop2
      // 048: checkcast net/minecraft/class_151
      // 04b: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04e: athrow
      // 04f: ifeq 0a3
      // 052: goto 062
      // 055: ldc2_w 1970700023950042063
      // 058: lload 3
      // 059: pop2
      // 05a: pop2
      // 05b: checkcast net/minecraft/class_151
      // 05e: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 061: athrow
      // 062: bipush 4
      // 063: bipush 5
      // 064: ixor
      // 065: aload 1
      // 066: dup_x1
      // 067: dup_x2
      // 068: bipush 3
      // 069: bipush 2
      // 06a: ishr
      // 06b: bipush 1
      // 06c: dup
      // 06d: pop2
      // 06e: ldc2_w 1970521914595612386
      // 071: lload 3
      // 072: pop2
      // 073: pop2
      // 074: putfield org/rusherhack/client/impl/Module_8EAD79.ǵ Z
      // 077: bipush 1
      // 078: dup
      // 079: pop2
      // 07a: ldc2_w 1975910005201615322
      // 07d: lload 3
      // 07e: pop2
      // 07f: pop2
      // 080: putfield org/rusherhack/client/impl/Module_8EAD79.Ʉ Z
      // 083: ldc2_w 1969296929505969058
      // 086: lload 3
      // 087: pop2
      // 088: pop2
      // 089: getfield org/rusherhack/client/impl/Module_8EAD79.Ƕ Lorg/rusherhack/core/utils/Timer;
      // 08c: ldc2_w 1969833728253065117
      // 08f: lload 3
      // 090: pop2
      // 091: pop2
      // 092: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 095: return
      // 096: ldc2_w 1970700023950042063
      // 099: lload 3
      // 09a: pop2
      // 09b: pop2
      // 09c: checkcast net/minecraft/class_151
      // 09f: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a2: athrow
      // 0a3: aload 1
      // 0a4: dup
      // 0a5: ldc2_w 1969296929505969058
      // 0a8: lload 3
      // 0a9: pop2
      // 0aa: pop2
      // 0ab: getfield org/rusherhack/client/impl/Module_8EAD79.Ƕ Lorg/rusherhack/core/utils/Timer;
      // 0ae: swap
      // 0af: ldc2_w 1976347025324157213
      // 0b2: lload 3
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: getfield org/rusherhack/client/impl/Module_8EAD79.Ɩ Lorg/rusherhack/core/setting/NumberSetting;
      // 0b8: ldc2_w 1975622327479608147
      // 0bb: lload 3
      // 0bc: pop2
      // 0bd: pop2
      // 0be: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0c1: checkcast java/lang/Integer
      // 0c4: ldc2_w 1973454666033999468
      // 0c7: lload 3
      // 0c8: pop2
      // 0c9: pop2
      // 0ca: invokevirtual java/lang/Integer.intValue ()I
      // 0cd: ldc2_w 1972316202834424711
      // 0d0: lload 3
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: invokevirtual org/rusherhack/core/utils/Timer.ticksPassed (I)Z
      // 0d6: aload 5
      // 0d8: ifnull 110
      // 0db: ifne 10c
      // 0de: goto 0ee
      // 0e1: ldc2_w 1970700023950042063
      // 0e4: lload 3
      // 0e5: pop2
      // 0e6: pop2
      // 0e7: checkcast net/minecraft/class_151
      // 0ea: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ed: athrow
      // 0ee: aload 1
      // 0ef: bipush 2
      // 0f0: bipush 5
      // 0f1: iand
      // 0f2: bipush 1
      // 0f3: dup
      // 0f4: pop2
      // 0f5: ldc2_w 1975910005201615322
      // 0f8: lload 3
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: putfield org/rusherhack/client/impl/Module_8EAD79.Ʉ Z
      // 0fe: return
      // 0ff: ldc2_w 1970700023950042063
      // 102: lload 3
      // 103: pop2
      // 104: pop2
      // 105: checkcast net/minecraft/class_151
      // 108: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10b: athrow
      // 10c: aload 0
      // 10d: instanceof net/minecraft/class_6373
      // 110: aload 5
      // 112: ifnull 1e8
      // 115: ifeq 1e4
      // 118: goto 128
      // 11b: ldc2_w 1970700023950042063
      // 11e: lload 3
      // 11f: pop2
      // 120: pop2
      // 121: checkcast net/minecraft/class_151
      // 124: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 127: athrow
      // 128: aload 0
      // 129: checkcast net/minecraft/class_6373
      // 12c: astore 6
      // 12e: aload 1
      // 12f: ldc2_w 1970521914595612386
      // 132: lload 3
      // 133: pop2
      // 134: pop2
      // 135: getfield org/rusherhack/client/impl/Module_8EAD79.ǵ Z
      // 138: aload 5
      // 13a: ifnull 193
      // 13d: ifeq 189
      // 140: goto 150
      // 143: ldc2_w 1970700023950042063
      // 146: lload 3
      // 147: pop2
      // 148: pop2
      // 149: checkcast net/minecraft/class_151
      // 14c: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14f: athrow
      // 150: aload 1
      // 151: dup
      // 152: ldc2_w 1975247488334562501
      // 155: lload 3
      // 156: pop2
      // 157: pop2
      // 158: getfield org/rusherhack/client/impl/Module_8EAD79.Ԑ Lorg/rusherhack/core/setting/NumberSetting;
      // 15b: ldc2_w 1975622327479608147
      // 15e: lload 3
      // 15f: pop2
      // 160: pop2
      // 161: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 164: checkcast java/lang/Integer
      // 167: ldc2_w 1973454666033999468
      // 16a: lload 3
      // 16b: pop2
      // 16c: pop2
      // 16d: invokevirtual java/lang/Integer.intValue ()I
      // 170: ldc2_w 1968128170195589987
      // 173: lload 3
      // 174: pop2
      // 175: pop2
      // 176: putfield org/rusherhack/client/impl/Module_8EAD79.о I
      // 179: goto 189
      // 17c: ldc2_w 1970700023950042063
      // 17f: lload 3
      // 180: pop2
      // 181: pop2
      // 182: checkcast net/minecraft/class_151
      // 185: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 188: athrow
      // 189: aload 1
      // 18a: ldc2_w 1968128170195589987
      // 18d: lload 3
      // 18e: pop2
      // 18f: pop2
      // 190: getfield org/rusherhack/client/impl/Module_8EAD79.о I
      // 193: aload 5
      // 195: ifnull 1e2
      // 198: ifle 1e3
      // 19b: goto 1ab
      // 19e: ldc2_w 1970700023950042063
      // 1a1: lload 3
      // 1a2: pop2
      // 1a3: pop2
      // 1a4: checkcast net/minecraft/class_151
      // 1a7: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1aa: athrow
      // 1ab: aload 1
      // 1ac: ldc2_w 1970269927329305044
      // 1af: lload 3
      // 1b0: pop2
      // 1b1: pop2
      // 1b2: getfield org/rusherhack/client/impl/Module_8EAD79.ů Ljava/util/Queue;
      // 1b5: aload 6
      // 1b7: ldc2_w 1971867472208252665
      // 1ba: lload 3
      // 1bb: pop2
      // 1bc: pop2
      // 1bd: invokeinterface java/util/Queue.add (Ljava/lang/Object;)Z 2
      // 1c2: aload 2
      // 1c3: bipush 4
      // 1c4: bipush 5
      // 1c5: ixor
      // 1c6: dup
      // 1c7: dup
      // 1c8: pop2
      // 1c9: ldc2_w 1975001388633596569
      // 1cc: lload 3
      // 1cd: pop2
      // 1ce: pop2
      // 1cf: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 1d2: goto 1e2
      // 1d5: ldc2_w 1970700023950042063
      // 1d8: lload 3
      // 1d9: pop2
      // 1da: pop2
      // 1db: checkcast net/minecraft/class_151
      // 1de: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e1: athrow
      // 1e2: pop
      // 1e3: return
      // 1e4: aload 0
      // 1e5: instanceof net/minecraft/class_8042
      // 1e8: aload 5
      // 1ea: ifnull 22a
      // 1ed: ifeq 226
      // 1f0: goto 200
      // 1f3: ldc2_w 1970700023950042063
      // 1f6: lload 3
      // 1f7: pop2
      // 1f8: pop2
      // 1f9: checkcast net/minecraft/class_151
      // 1fc: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ff: athrow
      // 200: aload 0
      // 201: checkcast net/minecraft/class_8042
      // 204: dup
      // 205: astore 6
      // 207: ldc2_w 1971575741687057648
      // 20a: lload 3
      // 20b: pop2
      // 20c: pop2
      // 20d: invokevirtual net/minecraft/class_8038.method_48324 ()Ljava/lang/Iterable;
      // 210: aload 1
      // 211: aload 2
      // 212: invokedynamic accept (Lorg/rusherhack/client/impl/Module_8EAD79;Lorg/rusherhack/client/api/events/network/EventPacket$Receive;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, org/rusherhack/client/impl/Module_8EAD79.lambda$processPacket$5 (Lorg/rusherhack/client/api/events/network/EventPacket$Receive;Lnet/minecraft/class_2596;)V, (Lnet/minecraft/class_2596;)V ]
      // 217: ldc2_w 1974901237686158574
      // 21a: lload 3
      // 21b: pop2
      // 21c: pop2
      // 21d: checkcast java/util/function/Consumer
      // 220: invokeinterface java/lang/Iterable.forEach (Ljava/util/function/Consumer;)V 2
      // 225: return
      // 226: aload 0
      // 227: instanceof net/minecraft/class_2743
      // 22a: aload 5
      // 22c: ifnull 73a
      // 22f: ifeq 721
      // 232: goto 242
      // 235: ldc2_w 1970700023950042063
      // 238: lload 3
      // 239: pop2
      // 23a: pop2
      // 23b: checkcast net/minecraft/class_151
      // 23e: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 241: athrow
      // 242: aload 0
      // 243: checkcast net/minecraft/class_2743
      // 246: astore 6
      // 248: aload 1
      // 249: ldc2_w 1975910005201615322
      // 24c: lload 3
      // 24d: pop2
      // 24e: pop2
      // 24f: getfield org/rusherhack/client/impl/Module_8EAD79.Ʉ Z
      // 252: aload 5
      // 254: ifnull 2c9
      // 257: ifeq 299
      // 25a: goto 26a
      // 25d: ldc2_w 1970700023950042063
      // 260: lload 3
      // 261: pop2
      // 262: pop2
      // 263: checkcast net/minecraft/class_151
      // 266: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 269: athrow
      // 26a: aload 1
      // 26b: ldc2_w 1976826723389331371
      // 26e: lload 3
      // 26f: pop2
      // 270: pop2
      // 271: getfield org/rusherhack/client/impl/Module_8EAD79.p Lorg/rusherhack/core/setting/EnumSetting;
      // 274: ldc2_w 1975622327479608147
      // 277: lload 3
      // 278: pop2
      // 279: pop2
      // 27a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 27d: ldc2_w 1968305790419025683
      // 280: lload 3
      // 281: pop2
      // 282: pop2
      // 283: getstatic org/rusherhack/client/impl/Enum_C7FBF9.NEW_GRIM Lorg/rusherhack/client/impl/Enum_C7FBF9;
      // 286: if_acmpeq 2e7
      // 289: goto 299
      // 28c: ldc2_w 1970700023950042063
      // 28f: lload 3
      // 290: pop2
      // 291: pop2
      // 292: checkcast net/minecraft/class_151
      // 295: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 298: athrow
      // 299: aload 6
      // 29b: aload 5
      // 29d: ifnull 2f7
      // 2a0: goto 2b0
      // 2a3: ldc2_w 1970700023950042063
      // 2a6: lload 3
      // 2a7: pop2
      // 2a8: pop2
      // 2a9: checkcast net/minecraft/class_151
      // 2ac: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2af: athrow
      // 2b0: ldc2_w 1968834467128287577
      // 2b3: lload 3
      // 2b4: pop2
      // 2b5: pop2
      // 2b6: invokevirtual net/minecraft/class_2743.method_11818 ()I
      // 2b9: goto 2c9
      // 2bc: ldc2_w 1970700023950042063
      // 2bf: lload 3
      // 2c0: pop2
      // 2c1: pop2
      // 2c2: checkcast net/minecraft/class_151
      // 2c5: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2c8: athrow
      // 2c9: ldc2_w 1974556735921387913
      // 2cc: lload 3
      // 2cd: pop2
      // 2ce: pop2
      // 2cf: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2d2: ldc2_w 1976379624927925816
      // 2d5: lload 3
      // 2d6: pop2
      // 2d7: pop2
      // 2d8: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2db: ldc2_w 1969584722577463390
      // 2de: lload 3
      // 2df: pop2
      // 2e0: pop2
      // 2e1: invokevirtual net/minecraft/class_1297.method_5628 ()I
      // 2e4: if_icmpeq 2f5
      // 2e7: return
      // 2e8: ldc2_w 1970700023950042063
      // 2eb: lload 3
      // 2ec: pop2
      // 2ed: pop2
      // 2ee: checkcast net/minecraft/class_151
      // 2f1: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2f4: athrow
      // 2f5: aload 6
      // 2f7: checkcast org/rusherhack/client/api/accessors/packet/IMixinClientboundSetEntityMotionPacket
      // 2fa: dup
      // 2fb: astore 7
      // 2fd: ldc2_w 1976662395663704791
      // 300: lload 3
      // 301: pop2
      // 302: pop2
      // 303: invokeinterface org/rusherhack/client/api/accessors/packet/IMixinClientboundSetEntityMotionPacket.getMotion ()Lnet/minecraft/class_243; 1
      // 308: astore 8
      // 30a: aload 1
      // 30b: aload 8
      // 30d: dup
      // 30e: dup_x1
      // 30f: ldc2_w 1975329734363651890
      // 312: lload 3
      // 313: pop2
      // 314: pop2
      // 315: getfield net/minecraft/class_243.field_1352 D
      // 318: dstore 9
      // 31a: ldc2_w 1970585971315827269
      // 31d: lload 3
      // 31e: pop2
      // 31f: pop2
      // 320: getfield net/minecraft/class_243.field_1351 D
      // 323: dstore 11
      // 325: ldc2_w 1969812970618373638
      // 328: lload 3
      // 329: pop2
      // 32a: pop2
      // 32b: getfield net/minecraft/class_243.field_1350 D
      // 32e: dstore 13
      // 330: ldc2_w 1974852669767644336
      // 333: lload 3
      // 334: pop2
      // 335: pop2
      // 336: getfield org/rusherhack/client/impl/Module_8EAD79.ʌ Lorg/rusherhack/core/setting/BooleanSetting;
      // 339: ldc2_w 1975622327479608147
      // 33c: lload 3
      // 33d: pop2
      // 33e: pop2
      // 33f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 342: checkcast java/lang/Boolean
      // 345: ldc2_w 1970370553088842559
      // 348: lload 3
      // 349: pop2
      // 34a: pop2
      // 34b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 34e: aload 5
      // 350: ifnull 3ca
      // 353: ifeq 3b1
      // 356: goto 366
      // 359: ldc2_w 1970700023950042063
      // 35c: lload 3
      // 35d: pop2
      // 35e: pop2
      // 35f: checkcast net/minecraft/class_151
      // 362: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 365: athrow
      // 366: ldc2_w 1972647651650459966
      // 369: lload 3
      // 36a: pop2
      // 36b: pop2
      // 36c: invokestatic java/lang/System.currentTimeMillis ()J
      // 36f: dload 9
      // 371: ldc2_w 8000.0
      // 374: ddiv
      // 375: dload 11
      // 377: ldc2_w 8000.0
      // 37a: ddiv
      // 37b: dload 13
      // 37d: ldc2_w 8000.0
      // 380: ddiv
      // 381: dstore 19
      // 383: dstore 21
      // 385: dstore 23
      // 387: sipush 7419
      // 38a: ldc2_w 8966988106607015119
      // 38d: lload 3
      // 38e: lxor
      // 38f: pop2
      // 390: pop
      // 391: ldc_w " receive velocity packet "
      // 394: dload 23
      // 396: ldc_w " "
      // 399: dload 21
      // 39b: ldc_w " "
      // 39e: dload 19
      // 3a0: invokedynamic makeConcatWithConstants (JLjava/lang/String;DLjava/lang/String;DLjava/lang/String;D)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001\u0001\u0001\u0001" ]
      // 3a5: ldc2_w 1974505819683008242
      // 3a8: lload 3
      // 3a9: pop2
      // 3aa: pop2
      // 3ab: checkcast java/lang/String
      // 3ae: invokestatic org/rusherhack/client/api/utils/ChatUtils.print (Ljava/lang/String;)V
      // 3b1: dload 9
      // 3b3: dconst_0
      // 3b4: aload 5
      // 3b6: ifnull 438
      // 3b9: dcmpl
      // 3ba: goto 3ca
      // 3bd: ldc2_w 1970700023950042063
      // 3c0: lload 3
      // 3c1: pop2
      // 3c2: pop2
      // 3c3: checkcast net/minecraft/class_151
      // 3c6: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c9: athrow
      // 3ca: ifne 433
      // 3cd: dload 11
      // 3cf: dconst_0
      // 3d0: aload 5
      // 3d2: ifnull 438
      // 3d5: goto 3e5
      // 3d8: ldc2_w 1970700023950042063
      // 3db: lload 3
      // 3dc: pop2
      // 3dd: pop2
      // 3de: checkcast net/minecraft/class_151
      // 3e1: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3e4: athrow
      // 3e5: dcmpl
      // 3e6: ifne 433
      // 3e9: goto 3f9
      // 3ec: ldc2_w 1970700023950042063
      // 3ef: lload 3
      // 3f0: pop2
      // 3f1: pop2
      // 3f2: checkcast net/minecraft/class_151
      // 3f5: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3f8: athrow
      // 3f9: dload 13
      // 3fb: dconst_0
      // 3fc: aload 5
      // 3fe: ifnull 438
      // 401: goto 411
      // 404: ldc2_w 1970700023950042063
      // 407: lload 3
      // 408: pop2
      // 409: pop2
      // 40a: checkcast net/minecraft/class_151
      // 40d: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 410: athrow
      // 411: dcmpl
      // 412: ifne 433
      // 415: goto 425
      // 418: ldc2_w 1970700023950042063
      // 41b: lload 3
      // 41c: pop2
      // 41d: pop2
      // 41e: checkcast net/minecraft/class_151
      // 421: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 424: athrow
      // 425: return
      // 426: ldc2_w 1970700023950042063
      // 429: lload 3
      // 42a: pop2
      // 42b: pop2
      // 42c: checkcast net/minecraft/class_151
      // 42f: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 432: athrow
      // 433: dload 9
      // 435: ldc2_w 8000.0
      // 438: ddiv
      // 439: ldc2_w 1976471521911315458
      // 43c: lload 3
      // 43d: pop2
      // 43e: pop2
      // 43f: invokestatic java/lang/Math.abs (D)D
      // 442: dstore 15
      // 444: dload 13
      // 446: ldc2_w 8000.0
      // 449: ddiv
      // 44a: ldc2_w 1976471521911315458
      // 44d: lload 3
      // 44e: pop2
      // 44f: pop2
      // 450: invokestatic java/lang/Math.abs (D)D
      // 453: dstore 17
      // 455: dload 15
      // 457: ldc2_w 0.01
      // 45a: dcmpl
      // 45b: aload 5
      // 45d: ifnull 52e
      // 460: ifgt 51a
      // 463: goto 473
      // 466: ldc2_w 1970700023950042063
      // 469: lload 3
      // 46a: pop2
      // 46b: pop2
      // 46c: checkcast net/minecraft/class_151
      // 46f: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 472: athrow
      // 473: dload 17
      // 475: ldc2_w 0.01
      // 478: dcmpl
      // 479: aload 5
      // 47b: ifnull 52e
      // 47e: goto 48e
      // 481: ldc2_w 1970700023950042063
      // 484: lload 3
      // 485: pop2
      // 486: pop2
      // 487: checkcast net/minecraft/class_151
      // 48a: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 48d: athrow
      // 48e: ifgt 51a
      // 491: goto 4a1
      // 494: ldc2_w 1970700023950042063
      // 497: lload 3
      // 498: pop2
      // 499: pop2
      // 49a: checkcast net/minecraft/class_151
      // 49d: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4a0: athrow
      // 4a1: aload 1
      // 4a2: ldc2_w 1970819510182004667
      // 4a5: lload 3
      // 4a6: pop2
      // 4a7: pop2
      // 4a8: getfield org/rusherhack/client/impl/Module_8EAD79.З Lorg/rusherhack/core/setting/BooleanSetting;
      // 4ab: ldc2_w 1975622327479608147
      // 4ae: lload 3
      // 4af: pop2
      // 4b0: pop2
      // 4b1: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4b4: checkcast java/lang/Boolean
      // 4b7: ldc2_w 1970370553088842559
      // 4ba: lload 3
      // 4bb: pop2
      // 4bc: pop2
      // 4bd: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 4c0: aload 5
      // 4c2: ifnull 532
      // 4c5: goto 4d5
      // 4c8: ldc2_w 1970700023950042063
      // 4cb: lload 3
      // 4cc: pop2
      // 4cd: pop2
      // 4ce: checkcast net/minecraft/class_151
      // 4d1: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4d4: athrow
      // 4d5: ifeq 531
      // 4d8: goto 4e8
      // 4db: ldc2_w 1970700023950042063
      // 4de: lload 3
      // 4df: pop2
      // 4e0: pop2
      // 4e1: checkcast net/minecraft/class_151
      // 4e4: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4e7: athrow
      // 4e8: dload 11
      // 4ea: ldc2_w 8000.0
      // 4ed: ddiv
      // 4ee: ldc2_w 0.03
      // 4f1: dcmpl
      // 4f2: aload 5
      // 4f4: ifnull 532
      // 4f7: goto 507
      // 4fa: ldc2_w 1970700023950042063
      // 4fd: lload 3
      // 4fe: pop2
      // 4ff: pop2
      // 500: checkcast net/minecraft/class_151
      // 503: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 506: athrow
      // 507: ifle 531
      // 50a: goto 51a
      // 50d: ldc2_w 1970700023950042063
      // 510: lload 3
      // 511: pop2
      // 512: pop2
      // 513: checkcast net/minecraft/class_151
      // 516: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 519: athrow
      // 51a: bipush 1
      // 51b: dup
      // 51c: dup
      // 51d: pop2
      // 51e: goto 52e
      // 521: ldc2_w 1970700023950042063
      // 524: lload 3
      // 525: pop2
      // 526: pop2
      // 527: checkcast net/minecraft/class_151
      // 52a: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 52d: athrow
      // 52e: goto 535
      // 531: bipush 0
      // 532: bipush 1
      // 533: dup
      // 534: pop2
      // 535: istore 6
      // 537: aload 1
      // 538: ldc2_w 1976826723389331371
      // 53b: lload 3
      // 53c: pop2
      // 53d: pop2
      // 53e: getfield org/rusherhack/client/impl/Module_8EAD79.p Lorg/rusherhack/core/setting/EnumSetting;
      // 541: ldc2_w 1975622327479608147
      // 544: lload 3
      // 545: pop2
      // 546: pop2
      // 547: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 54a: checkcast org/rusherhack/client/impl/Enum_C7FBF9
      // 54d: ldc2_w 1968950633469637429
      // 550: lload 3
      // 551: pop2
      // 552: pop2
      // 553: invokevirtual java/lang/Enum.ordinal ()I
      // 556: lookupswitch 158 2 1 26 2 91
      // 570: iload 6
      // 572: goto 582
      // 575: ldc2_w 1970700023950042063
      // 578: lload 3
      // 579: pop2
      // 57a: pop2
      // 57b: checkcast net/minecraft/class_151
      // 57e: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 581: athrow
      // 582: bipush 0
      // 583: ifne 5ae
      // 586: ifne 59a
      // 589: goto 599
      // 58c: ldc2_w 1970700023950042063
      // 58f: lload 3
      // 590: pop2
      // 591: pop2
      // 592: checkcast net/minecraft/class_151
      // 595: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 598: athrow
      // 599: return
      // 59a: aload 1
      // 59b: dup
      // 59c: bipush 5
      // 59d: bipush 2
      // 59e: ishr
      // 59f: dup
      // 5a0: dup
      // 5a1: pop2
      // 5a2: ldc2_w 1974267589136211390
      // 5a5: lload 3
      // 5a6: pop2
      // 5a7: pop2
      // 5a8: putfield org/rusherhack/client/impl/Module_8EAD79.Ƴ I
      // 5ab: goto 5f5
      // 5ae: goto 582
      // 5b1: iload 6
      // 5b3: ifne 5d4
      // 5b6: aload 1
      // 5b7: bipush 5
      // 5b8: bipush 3
      // 5b9: ishr
      // 5ba: bipush 1
      // 5bb: dup
      // 5bc: pop2
      // 5bd: ldc2_w 1970521914595612386
      // 5c0: lload 3
      // 5c1: pop2
      // 5c2: pop2
      // 5c3: putfield org/rusherhack/client/impl/Module_8EAD79.ǵ Z
      // 5c6: return
      // 5c7: ldc2_w 1970700023950042063
      // 5ca: lload 3
      // 5cb: pop2
      // 5cc: pop2
      // 5cd: checkcast net/minecraft/class_151
      // 5d0: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5d3: athrow
      // 5d4: aload 1
      // 5d5: bipush 2
      // 5d6: bipush 5
      // 5d7: iand
      // 5d8: aload 1
      // 5d9: bipush 2
      // 5da: bipush 3
      // 5db: ixor
      // 5dc: dup
      // 5dd: dup
      // 5de: pop2
      // 5df: ldc2_w 1970521914595612386
      // 5e2: lload 3
      // 5e3: pop2
      // 5e4: pop2
      // 5e5: putfield org/rusherhack/client/impl/Module_8EAD79.ǵ Z
      // 5e8: bipush 1
      // 5e9: dup
      // 5ea: pop2
      // 5eb: ldc2_w 1975910005201615322
      // 5ee: lload 3
      // 5ef: pop2
      // 5f0: pop2
      // 5f1: putfield org/rusherhack/client/impl/Module_8EAD79.Ʉ Z
      // 5f4: aload 1
      // 5f5: ldc2_w 1968464717752336619
      // 5f8: lload 3
      // 5f9: pop2
      // 5fa: pop2
      // 5fb: getfield org/rusherhack/client/impl/Module_8EAD79.ԝ Lorg/rusherhack/core/setting/NumberSetting;
      // 5fe: ldc2_w 1975622327479608147
      // 601: lload 3
      // 602: pop2
      // 603: pop2
      // 604: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 607: checkcast java/lang/Integer
      // 60a: bipush 2
      // 60b: bipush 5
      // 60c: iand
      // 60d: bipush 1
      // 60e: dup
      // 60f: pop2
      // 610: ldc2_w 1975438652928347809
      // 613: lload 3
      // 614: pop2
      // 615: pop2
      // 616: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 619: ldc2_w 1970157391467743026
      // 61c: lload 3
      // 61d: pop2
      // 61e: pop2
      // 61f: invokevirtual java/lang/Integer.equals (Ljava/lang/Object;)Z
      // 622: aload 5
      // 624: ifnull 678
      // 627: ifeq 699
      // 62a: goto 63a
      // 62d: ldc2_w 1970700023950042063
      // 630: lload 3
      // 631: pop2
      // 632: pop2
      // 633: checkcast net/minecraft/class_151
      // 636: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 639: athrow
      // 63a: aload 1
      // 63b: ldc2_w 1973416631731518184
      // 63e: lload 3
      // 63f: pop2
      // 640: pop2
      // 641: getfield org/rusherhack/client/impl/Module_8EAD79.Ā Lorg/rusherhack/core/setting/NumberSetting;
      // 644: ldc2_w 1975622327479608147
      // 647: lload 3
      // 648: pop2
      // 649: pop2
      // 64a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 64d: checkcast java/lang/Integer
      // 650: bipush 5
      // 651: bipush 3
      // 652: ishr
      // 653: bipush 1
      // 654: dup
      // 655: pop2
      // 656: ldc2_w 1975438652928347809
      // 659: lload 3
      // 65a: pop2
      // 65b: pop2
      // 65c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 65f: ldc2_w 1970157391467743026
      // 662: lload 3
      // 663: pop2
      // 664: pop2
      // 665: invokevirtual java/lang/Integer.equals (Ljava/lang/Object;)Z
      // 668: goto 678
      // 66b: ldc2_w 1970700023950042063
      // 66e: lload 3
      // 66f: pop2
      // 670: pop2
      // 671: checkcast net/minecraft/class_151
      // 674: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 677: athrow
      // 678: ifeq 699
      // 67b: aload 2
      // 67c: bipush 2
      // 67d: bipush 3
      // 67e: ixor
      // 67f: dup
      // 680: dup
      // 681: pop2
      // 682: ldc2_w 1975001388633596569
      // 685: lload 3
      // 686: pop2
      // 687: pop2
      // 688: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 68b: return
      // 68c: ldc2_w 1970700023950042063
      // 68f: lload 3
      // 690: pop2
      // 691: pop2
      // 692: checkcast net/minecraft/class_151
      // 695: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 698: athrow
      // 699: aload 7
      // 69b: aload 8
      // 69d: aload 1
      // 69e: ldc2_w 1968464717752336619
      // 6a1: lload 3
      // 6a2: pop2
      // 6a3: pop2
      // 6a4: getfield org/rusherhack/client/impl/Module_8EAD79.ԝ Lorg/rusherhack/core/setting/NumberSetting;
      // 6a7: ldc2_w 1975622327479608147
      // 6aa: lload 3
      // 6ab: pop2
      // 6ac: pop2
      // 6ad: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 6b0: checkcast java/lang/Integer
      // 6b3: ldc2_w 1973454666033999468
      // 6b6: lload 3
      // 6b7: pop2
      // 6b8: pop2
      // 6b9: invokevirtual java/lang/Integer.intValue ()I
      // 6bc: i2d
      // 6bd: ldc2_w 100.0
      // 6c0: ddiv
      // 6c1: aload 1
      // 6c2: ldc2_w 1973416631731518184
      // 6c5: lload 3
      // 6c6: pop2
      // 6c7: pop2
      // 6c8: getfield org/rusherhack/client/impl/Module_8EAD79.Ā Lorg/rusherhack/core/setting/NumberSetting;
      // 6cb: ldc2_w 1975622327479608147
      // 6ce: lload 3
      // 6cf: pop2
      // 6d0: pop2
      // 6d1: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 6d4: checkcast java/lang/Integer
      // 6d7: ldc2_w 1973454666033999468
      // 6da: lload 3
      // 6db: pop2
      // 6dc: pop2
      // 6dd: invokevirtual java/lang/Integer.intValue ()I
      // 6e0: i2d
      // 6e1: ldc2_w 100.0
      // 6e4: ddiv
      // 6e5: aload 1
      // 6e6: ldc2_w 1968464717752336619
      // 6e9: lload 3
      // 6ea: pop2
      // 6eb: pop2
      // 6ec: getfield org/rusherhack/client/impl/Module_8EAD79.ԝ Lorg/rusherhack/core/setting/NumberSetting;
      // 6ef: ldc2_w 1975622327479608147
      // 6f2: lload 3
      // 6f3: pop2
      // 6f4: pop2
      // 6f5: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 6f8: checkcast java/lang/Integer
      // 6fb: ldc2_w 1973454666033999468
      // 6fe: lload 3
      // 6ff: pop2
      // 700: pop2
      // 701: invokevirtual java/lang/Integer.intValue ()I
      // 704: i2d
      // 705: ldc2_w 100.0
      // 708: ddiv
      // 709: ldc2_w 1969549077491373146
      // 70c: lload 3
      // 70d: pop2
      // 70e: pop2
      // 70f: invokevirtual net/minecraft/class_243.method_18805 (DDD)Lnet/minecraft/class_243;
      // 712: ldc2_w 1969913043614384980
      // 715: lload 3
      // 716: pop2
      // 717: pop2
      // 718: checkcast net/minecraft/class_243
      // 71b: invokeinterface org/rusherhack/client/api/accessors/packet/IMixinClientboundSetEntityMotionPacket.setMotion (Lnet/minecraft/class_243;)V 2
      // 720: return
      // 721: aload 0
      // 722: aload 5
      // 724: ifnull 73e
      // 727: instanceof net/minecraft/class_2664
      // 72a: goto 73a
      // 72d: ldc2_w 1970700023950042063
      // 730: lload 3
      // 731: pop2
      // 732: pop2
      // 733: checkcast net/minecraft/class_151
      // 736: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 739: athrow
      // 73a: ifeq a1e
      // 73d: aload 0
      // 73e: checkcast net/minecraft/class_2664
      // 741: astore 0
      // 742: aload 1
      // 743: aload 5
      // 745: ifnull 787
      // 748: ldc2_w 1975910005201615322
      // 74b: lload 3
      // 74c: pop2
      // 74d: pop2
      // 74e: getfield org/rusherhack/client/impl/Module_8EAD79.Ʉ Z
      // 751: ifeq 7a1
      // 754: goto 764
      // 757: ldc2_w 1970700023950042063
      // 75a: lload 3
      // 75b: pop2
      // 75c: pop2
      // 75d: checkcast net/minecraft/class_151
      // 760: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 763: athrow
      // 764: aload 1
      // 765: ldc2_w 1976826723389331371
      // 768: lload 3
      // 769: pop2
      // 76a: pop2
      // 76b: getfield org/rusherhack/client/impl/Module_8EAD79.p Lorg/rusherhack/core/setting/EnumSetting;
      // 76e: ldc2_w 1975622327479608147
      // 771: lload 3
      // 772: pop2
      // 773: pop2
      // 774: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 777: goto 787
      // 77a: ldc2_w 1970700023950042063
      // 77d: lload 3
      // 77e: pop2
      // 77f: pop2
      // 780: checkcast net/minecraft/class_151
      // 783: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 786: athrow
      // 787: ldc2_w 1968305790419025683
      // 78a: lload 3
      // 78b: pop2
      // 78c: pop2
      // 78d: getstatic org/rusherhack/client/impl/Enum_C7FBF9.NEW_GRIM Lorg/rusherhack/client/impl/Enum_C7FBF9;
      // 790: if_acmpne 7a1
      // 793: return
      // 794: ldc2_w 1970700023950042063
      // 797: lload 3
      // 798: pop2
      // 799: pop2
      // 79a: checkcast net/minecraft/class_151
      // 79d: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7a0: athrow
      // 7a1: aload 0
      // 7a2: ldc2_w 1972742566600878482
      // 7a5: lload 3
      // 7a6: pop2
      // 7a7: pop2
      // 7a8: invokevirtual net/minecraft/class_2664.comp_2884 ()Ljava/util/Optional;
      // 7ab: astore 7
      // 7ad: aload 1
      // 7ae: ldc2_w 1974852669767644336
      // 7b1: lload 3
      // 7b2: pop2
      // 7b3: pop2
      // 7b4: getfield org/rusherhack/client/impl/Module_8EAD79.ʌ Lorg/rusherhack/core/setting/BooleanSetting;
      // 7b7: ldc2_w 1975622327479608147
      // 7ba: lload 3
      // 7bb: pop2
      // 7bc: pop2
      // 7bd: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 7c0: checkcast java/lang/Boolean
      // 7c3: ldc2_w 1970370553088842559
      // 7c6: lload 3
      // 7c7: pop2
      // 7c8: pop2
      // 7c9: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 7cc: aload 5
      // 7ce: ifnull 847
      // 7d1: ifeq 827
      // 7d4: goto 7e4
      // 7d7: ldc2_w 1970700023950042063
      // 7da: lload 3
      // 7db: pop2
      // 7dc: pop2
      // 7dd: checkcast net/minecraft/class_151
      // 7e0: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7e3: athrow
      // 7e4: ldc2_w 1972647651650459966
      // 7e7: lload 3
      // 7e8: pop2
      // 7e9: pop2
      // 7ea: invokestatic java/lang/System.currentTimeMillis ()J
      // 7ed: aload 7
      // 7ef: ldc2_w 1968880838625580773
      // 7f2: lload 3
      // 7f3: pop2
      // 7f4: pop2
      // 7f5: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 7f8: sipush 23372
      // 7fb: ldc2_w 5792789153736553331
      // 7fe: lload 3
      // 7ff: lxor
      // 800: pop2
      // 801: pop
      // 802: ldc_w " receive explosion packet "
      // 805: swap
      // 806: invokedynamic makeConcatWithConstants (JLjava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 80b: ldc2_w 1974505819683008242
      // 80e: lload 3
      // 80f: pop2
      // 810: pop2
      // 811: checkcast java/lang/String
      // 814: invokestatic org/rusherhack/client/api/utils/ChatUtils.print (Ljava/lang/String;)V
      // 817: goto 827
      // 81a: ldc2_w 1970700023950042063
      // 81d: lload 3
      // 81e: pop2
      // 81f: pop2
      // 820: checkcast net/minecraft/class_151
      // 823: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 826: athrow
      // 827: aload 7
      // 829: aload 5
      // 82b: ifnull 856
      // 82e: ldc2_w 1971690628812879908
      // 831: lload 3
      // 832: pop2
      // 833: pop2
      // 834: invokevirtual java/util/Optional.isEmpty ()Z
      // 837: goto 847
      // 83a: ldc2_w 1970700023950042063
      // 83d: lload 3
      // 83e: pop2
      // 83f: pop2
      // 840: checkcast net/minecraft/class_151
      // 843: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 846: athrow
      // 847: ifeq 84b
      // 84a: return
      // 84b: aload 7
      // 84d: ldc2_w 1970435880770857707
      // 850: lload 3
      // 851: pop2
      // 852: pop2
      // 853: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 856: checkcast net/minecraft/class_243
      // 859: ldc2_w 1975329734363651890
      // 85c: lload 3
      // 85d: pop2
      // 85e: pop2
      // 85f: getfield net/minecraft/class_243.field_1352 D
      // 862: dstore 8
      // 864: aload 7
      // 866: ldc2_w 1970435880770857707
      // 869: lload 3
      // 86a: pop2
      // 86b: pop2
      // 86c: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 86f: checkcast net/minecraft/class_243
      // 872: ldc2_w 1970585971315827269
      // 875: lload 3
      // 876: pop2
      // 877: pop2
      // 878: getfield net/minecraft/class_243.field_1351 D
      // 87b: dstore 10
      // 87d: aload 7
      // 87f: ldc2_w 1970435880770857707
      // 882: lload 3
      // 883: pop2
      // 884: pop2
      // 885: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 888: checkcast net/minecraft/class_243
      // 88b: ldc2_w 1969812970618373638
      // 88e: lload 3
      // 88f: pop2
      // 890: pop2
      // 891: getfield net/minecraft/class_243.field_1350 D
      // 894: dstore 12
      // 896: dload 8
      // 898: dconst_0
      // 899: dcmpl
      // 89a: aload 5
      // 89c: ifnull 92a
      // 89f: ifne 90b
      // 8a2: goto 8b2
      // 8a5: ldc2_w 1970700023950042063
      // 8a8: lload 3
      // 8a9: pop2
      // 8aa: pop2
      // 8ab: checkcast net/minecraft/class_151
      // 8ae: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8b1: athrow
      // 8b2: dload 10
      // 8b4: dconst_0
      // 8b5: dcmpl
      // 8b6: aload 5
      // 8b8: ifnull 92a
      // 8bb: goto 8cb
      // 8be: ldc2_w 1970700023950042063
      // 8c1: lload 3
      // 8c2: pop2
      // 8c3: pop2
      // 8c4: checkcast net/minecraft/class_151
      // 8c7: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8ca: athrow
      // 8cb: ifne 90b
      // 8ce: goto 8de
      // 8d1: ldc2_w 1970700023950042063
      // 8d4: lload 3
      // 8d5: pop2
      // 8d6: pop2
      // 8d7: checkcast net/minecraft/class_151
      // 8da: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8dd: athrow
      // 8de: dload 12
      // 8e0: dconst_0
      // 8e1: dcmpl
      // 8e2: aload 5
      // 8e4: ifnull 92a
      // 8e7: goto 8f7
      // 8ea: ldc2_w 1970700023950042063
      // 8ed: lload 3
      // 8ee: pop2
      // 8ef: pop2
      // 8f0: checkcast net/minecraft/class_151
      // 8f3: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8f6: athrow
      // 8f7: ifne 90b
      // 8fa: goto 90a
      // 8fd: ldc2_w 1970700023950042063
      // 900: lload 3
      // 901: pop2
      // 902: pop2
      // 903: checkcast net/minecraft/class_151
      // 906: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 909: athrow
      // 90a: return
      // 90b: aload 1
      // 90c: ldc2_w 1976826723389331371
      // 90f: lload 3
      // 910: pop2
      // 911: pop2
      // 912: getfield org/rusherhack/client/impl/Module_8EAD79.p Lorg/rusherhack/core/setting/EnumSetting;
      // 915: ldc2_w 1975622327479608147
      // 918: lload 3
      // 919: pop2
      // 91a: pop2
      // 91b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 91e: checkcast org/rusherhack/client/impl/Enum_C7FBF9
      // 921: ldc2_w 1968950633469637429
      // 924: lload 3
      // 925: pop2
      // 926: pop2
      // 927: invokevirtual java/lang/Enum.ordinal ()I
      // 92a: lookupswitch 82 2 1 26 2 66
      // 944: aload 1
      // 945: bipush 0
      // 946: ifne 969
      // 949: bipush 5
      // 94a: bipush 2
      // 94b: ishr
      // 94c: dup
      // 94d: dup
      // 94e: pop2
      // 94f: ldc2_w 1974267589136211390
      // 952: lload 3
      // 953: pop2
      // 954: pop2
      // 955: putfield org/rusherhack/client/impl/Module_8EAD79.Ƴ I
      // 958: aload 0
      // 959: goto 97d
      // 95c: ldc2_w 1970700023950042063
      // 95f: lload 3
      // 960: pop2
      // 961: pop2
      // 962: checkcast net/minecraft/class_151
      // 965: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 968: athrow
      // 969: goto 945
      // 96c: aload 1
      // 96d: bipush 2
      // 96e: bipush 3
      // 96f: ixor
      // 970: dup
      // 971: dup
      // 972: pop2
      // 973: ldc2_w 1970521914595612386
      // 976: lload 3
      // 977: pop2
      // 978: pop2
      // 979: putfield org/rusherhack/client/impl/Module_8EAD79.ǵ Z
      // 97c: aload 0
      // 97d: checkcast org/rusherhack/client/api/accessors/packet/IMixinClientboundExplodePacket
      // 980: astore 14
      // 982: new net/minecraft/class_243
      // 985: aload 14
      // 987: dup_x1
      // 988: dup
      // 989: pop2
      // 98a: dup
      // 98b: dload 8
      // 98d: aload 1
      // 98e: ldc2_w 1968464717752336619
      // 991: lload 3
      // 992: pop2
      // 993: pop2
      // 994: getfield org/rusherhack/client/impl/Module_8EAD79.ԝ Lorg/rusherhack/core/setting/NumberSetting;
      // 997: ldc2_w 1975622327479608147
      // 99a: lload 3
      // 99b: pop2
      // 99c: pop2
      // 99d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 9a0: checkcast java/lang/Integer
      // 9a3: ldc2_w 1973454666033999468
      // 9a6: lload 3
      // 9a7: pop2
      // 9a8: pop2
      // 9a9: invokevirtual java/lang/Integer.intValue ()I
      // 9ac: i2f
      // 9ad: ldc_w 100.0
      // 9b0: fdiv
      // 9b1: f2d
      // 9b2: dmul
      // 9b3: dload 10
      // 9b5: aload 1
      // 9b6: ldc2_w 1973416631731518184
      // 9b9: lload 3
      // 9ba: pop2
      // 9bb: pop2
      // 9bc: getfield org/rusherhack/client/impl/Module_8EAD79.Ā Lorg/rusherhack/core/setting/NumberSetting;
      // 9bf: ldc2_w 1975622327479608147
      // 9c2: lload 3
      // 9c3: pop2
      // 9c4: pop2
      // 9c5: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 9c8: checkcast java/lang/Integer
      // 9cb: ldc2_w 1973454666033999468
      // 9ce: lload 3
      // 9cf: pop2
      // 9d0: pop2
      // 9d1: invokevirtual java/lang/Integer.intValue ()I
      // 9d4: i2f
      // 9d5: ldc_w 100.0
      // 9d8: fdiv
      // 9d9: f2d
      // 9da: dmul
      // 9db: dload 12
      // 9dd: aload 1
      // 9de: ldc2_w 1968464717752336619
      // 9e1: lload 3
      // 9e2: pop2
      // 9e3: pop2
      // 9e4: getfield org/rusherhack/client/impl/Module_8EAD79.ԝ Lorg/rusherhack/core/setting/NumberSetting;
      // 9e7: ldc2_w 1975622327479608147
      // 9ea: lload 3
      // 9eb: pop2
      // 9ec: pop2
      // 9ed: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 9f0: checkcast java/lang/Integer
      // 9f3: ldc2_w 1973454666033999468
      // 9f6: lload 3
      // 9f7: pop2
      // 9f8: pop2
      // 9f9: invokevirtual java/lang/Integer.intValue ()I
      // 9fc: i2f
      // 9fd: ldc_w 100.0
      // a00: fdiv
      // a01: f2d
      // a02: dmul
      // a03: invokespecial net/minecraft/class_243.<init> (DDD)V
      // a06: ldc2_w 1975109719888837402
      // a09: lload 3
      // a0a: pop2
      // a0b: pop2
      // a0c: invokestatic java/util/Optional.of (Ljava/lang/Object;)Ljava/util/Optional;
      // a0f: ldc2_w 1971775208460250104
      // a12: lload 3
      // a13: pop2
      // a14: pop2
      // a15: checkcast java/util/Optional
      // a18: invokeinterface org/rusherhack/client/api/accessors/packet/IMixinClientboundExplodePacket.setPlayerKnockback (Ljava/util/Optional;)V 2
      // a1d: return
      // a1e: aload 1
      // a1f: bipush 3
      // a20: bipush 4
      // a21: iand
      // a22: bipush 1
      // a23: dup
      // a24: pop2
      // a25: ldc2_w 1975910005201615322
      // a28: lload 3
      // a29: pop2
      // a2a: pop2
      // a2b: putfield org/rusherhack/client/impl/Module_8EAD79.Ʉ Z
      // a2e: return
   }

   @Subscribe(
      priority = 1000
   )
   private void ȵ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_8EAD79.a J
      // 003: ldc2_w 69417088754046
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 864821611561912924
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w 881372942092976383
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_8EAD79.p Lorg/rusherhack/core/setting/EnumSetting;
      // 021: ldc2_w 882300224084227079
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast org/rusherhack/client/impl/Enum_C7FBF9
      // 02d: ldc2_w 866735397029667937
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Enum.ordinal ()I
      // 036: tableswitch 1184 1 3 26 663 757
      // 050: aload 1
      // 051: goto 061
      // 054: ldc2_w 868359442984105115
      // 057: lload 2
      // 058: pop2
      // 059: pop2
      // 05a: checkcast net/minecraft/class_151
      // 05d: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 060: athrow
      // 061: bipush 0
      // 062: ifne 061
      // 065: ldc2_w 878866592988842730
      // 068: lload 2
      // 069: pop2
      // 06a: pop2
      // 06b: getfield org/rusherhack/client/impl/Module_8EAD79.Ƴ I
      // 06e: aload 4
      // 070: ifnull 0da
      // 073: goto 083
      // 076: ldc2_w 868359442984105115
      // 079: lload 2
      // 07a: pop2
      // 07b: pop2
      // 07c: checkcast net/minecraft/class_151
      // 07f: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 082: athrow
      // 083: ifle 4d6
      // 086: goto 096
      // 089: ldc2_w 868359442984105115
      // 08c: lload 2
      // 08d: pop2
      // 08e: pop2
      // 08f: checkcast net/minecraft/class_151
      // 092: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 095: athrow
      // 096: aload 1
      // 097: aload 4
      // 099: ifnull 115
      // 09c: goto 0ac
      // 09f: ldc2_w 868359442984105115
      // 0a2: lload 2
      // 0a3: pop2
      // 0a4: pop2
      // 0a5: checkcast net/minecraft/class_151
      // 0a8: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ab: athrow
      // 0ac: ldc2_w 881662507967734756
      // 0af: lload 2
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: getfield org/rusherhack/client/impl/Module_8EAD79.ʌ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0b5: ldc2_w 882300224084227079
      // 0b8: lload 2
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0be: checkcast java/lang/Boolean
      // 0c1: ldc2_w 868197467056311403
      // 0c4: lload 2
      // 0c5: pop2
      // 0c6: pop2
      // 0c7: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0ca: goto 0da
      // 0cd: ldc2_w 868359442984105115
      // 0d0: lload 2
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: checkcast net/minecraft/class_151
      // 0d6: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d9: athrow
      // 0da: ifeq 114
      // 0dd: ldc2_w 879360801346637418
      // 0e0: lload 2
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: invokestatic java/lang/System.currentTimeMillis ()J
      // 0e6: sipush 27019
      // 0e9: ldc2_w 2294209910622803709
      // 0ec: lload 2
      // 0ed: lxor
      // 0ee: pop2
      // 0ef: pop
      // 0f0: ldc_w " sent 1"
      // 0f3: invokedynamic makeConcatWithConstants (JLjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 0f8: ldc2_w 878914410522655142
      // 0fb: lload 2
      // 0fc: pop2
      // 0fd: pop2
      // 0fe: checkcast java/lang/String
      // 101: invokestatic org/rusherhack/client/api/utils/ChatUtils.print (Ljava/lang/String;)V
      // 104: goto 114
      // 107: ldc2_w 868359442984105115
      // 10a: lload 2
      // 10b: pop2
      // 10c: pop2
      // 10d: checkcast net/minecraft/class_151
      // 110: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 113: athrow
      // 114: aload 1
      // 115: ldc2_w 882549052130025857
      // 118: lload 2
      // 119: pop2
      // 11a: pop2
      // 11b: getfield org/rusherhack/client/impl/Module_8EAD79.Ц Lnet/minecraft/class_2828;
      // 11e: ifnull 268
      // 121: new net/minecraft/class_2828$class_2830
      // 124: dup
      // 125: aload 1
      // 126: ldc2_w 882549052130025857
      // 129: lload 2
      // 12a: pop2
      // 12b: pop2
      // 12c: getfield org/rusherhack/client/impl/Module_8EAD79.Ц Lnet/minecraft/class_2828;
      // 12f: ldc2_w 879140398352297693
      // 132: lload 2
      // 133: pop2
      // 134: pop2
      // 135: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 138: ldc2_w 880981111070458220
      // 13b: lload 2
      // 13c: pop2
      // 13d: pop2
      // 13e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 141: ldc2_w 866401057106303273
      // 144: lload 2
      // 145: pop2
      // 146: pop2
      // 147: invokevirtual net/minecraft/class_1297.method_23317 ()D
      // 14a: ldc2_w 880473032998290000
      // 14d: lload 2
      // 14e: pop2
      // 14f: pop2
      // 150: invokevirtual net/minecraft/class_2828.method_12269 (D)D
      // 153: aload 1
      // 154: ldc2_w 882549052130025857
      // 157: lload 2
      // 158: pop2
      // 159: pop2
      // 15a: getfield org/rusherhack/client/impl/Module_8EAD79.Ц Lnet/minecraft/class_2828;
      // 15d: ldc2_w 879140398352297693
      // 160: lload 2
      // 161: pop2
      // 162: pop2
      // 163: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 166: ldc2_w 880981111070458220
      // 169: lload 2
      // 16a: pop2
      // 16b: pop2
      // 16c: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 16f: ldc2_w 879851272148507628
      // 172: lload 2
      // 173: pop2
      // 174: pop2
      // 175: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 178: ldc2_w 867817750881319608
      // 17b: lload 2
      // 17c: pop2
      // 17d: pop2
      // 17e: invokevirtual net/minecraft/class_2828.method_12268 (D)D
      // 181: aload 1
      // 182: ldc2_w 882549052130025857
      // 185: lload 2
      // 186: pop2
      // 187: pop2
      // 188: getfield org/rusherhack/client/impl/Module_8EAD79.Ц Lnet/minecraft/class_2828;
      // 18b: ldc2_w 879140398352297693
      // 18e: lload 2
      // 18f: pop2
      // 190: pop2
      // 191: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 194: ldc2_w 880981111070458220
      // 197: lload 2
      // 198: pop2
      // 199: pop2
      // 19a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 19d: ldc2_w 867694283507204897
      // 1a0: lload 2
      // 1a1: pop2
      // 1a2: pop2
      // 1a3: invokevirtual net/minecraft/class_1297.method_23321 ()D
      // 1a6: ldc2_w 868030580911492032
      // 1a9: lload 2
      // 1aa: pop2
      // 1ab: pop2
      // 1ac: invokevirtual net/minecraft/class_2828.method_12274 (D)D
      // 1af: aload 1
      // 1b0: ldc2_w 882549052130025857
      // 1b3: lload 2
      // 1b4: pop2
      // 1b5: pop2
      // 1b6: getfield org/rusherhack/client/impl/Module_8EAD79.Ц Lnet/minecraft/class_2828;
      // 1b9: ldc2_w 867380581393002978
      // 1bc: lload 2
      // 1bd: pop2
      // 1be: pop2
      // 1bf: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 1c2: ldc2_w 868429274550289995
      // 1c5: lload 2
      // 1c6: pop2
      // 1c7: pop2
      // 1c8: invokevirtual org/rusherhack/client/C_D4316F.А ()Lorg/rusherhack/client/impl/C_89894F;
      // 1cb: ldc2_w 878829171927082243
      // 1ce: lload 2
      // 1cf: pop2
      // 1d0: pop2
      // 1d1: getfield org/rusherhack/client/impl/C_89894F.ɓ F
      // 1d4: ldc2_w 879454526787501302
      // 1d7: lload 2
      // 1d8: pop2
      // 1d9: pop2
      // 1da: invokevirtual net/minecraft/class_2828.method_12271 (F)F
      // 1dd: aload 1
      // 1de: ldc2_w 882549052130025857
      // 1e1: lload 2
      // 1e2: pop2
      // 1e3: pop2
      // 1e4: getfield org/rusherhack/client/impl/Module_8EAD79.Ц Lnet/minecraft/class_2828;
      // 1e7: ldc2_w 867380581393002978
      // 1ea: lload 2
      // 1eb: pop2
      // 1ec: pop2
      // 1ed: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 1f0: ldc2_w 868429274550289995
      // 1f3: lload 2
      // 1f4: pop2
      // 1f5: pop2
      // 1f6: invokevirtual org/rusherhack/client/C_D4316F.А ()Lorg/rusherhack/client/impl/C_89894F;
      // 1f9: ldc2_w 880149332601540108
      // 1fc: lload 2
      // 1fd: pop2
      // 1fe: pop2
      // 1ff: getfield org/rusherhack/client/impl/C_89894F.ű F
      // 202: ldc2_w 881186411929965960
      // 205: lload 2
      // 206: pop2
      // 207: pop2
      // 208: invokevirtual net/minecraft/class_2828.method_12270 (F)F
      // 20b: aload 1
      // 20c: ldc2_w 882549052130025857
      // 20f: lload 2
      // 210: pop2
      // 211: pop2
      // 212: getfield org/rusherhack/client/impl/Module_8EAD79.Ц Lnet/minecraft/class_2828;
      // 215: ldc2_w 869173286094249315
      // 218: lload 2
      // 219: pop2
      // 21a: pop2
      // 21b: invokevirtual net/minecraft/class_2828.method_12273 ()Z
      // 21e: aload 1
      // 21f: ldc2_w 882549052130025857
      // 222: lload 2
      // 223: pop2
      // 224: pop2
      // 225: getfield org/rusherhack/client/impl/Module_8EAD79.Ц Lnet/minecraft/class_2828;
      // 228: ldc2_w 879898587400743498
      // 22b: lload 2
      // 22c: pop2
      // 22d: pop2
      // 22e: invokevirtual net/minecraft/class_2828.method_61225 ()Z
      // 231: invokespecial net/minecraft/class_2828$class_2830.<init> (DDDFFZZ)V
      // 234: astore 0
      // 235: aload 1
      // 236: aload 0
      // 237: ldc2_w 882549052130025857
      // 23a: lload 2
      // 23b: pop2
      // 23c: pop2
      // 23d: putfield org/rusherhack/client/impl/Module_8EAD79.Ц Lnet/minecraft/class_2828;
      // 240: ldc2_w 879140398352297693
      // 243: lload 2
      // 244: pop2
      // 245: pop2
      // 246: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 249: ldc2_w 880981111070458220
      // 24c: lload 2
      // 24d: pop2
      // 24e: pop2
      // 24f: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 252: ldc2_w 879656864928477146
      // 255: lload 2
      // 256: pop2
      // 257: pop2
      // 258: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 25b: aload 0
      // 25c: ldc2_w 881934525893036727
      // 25f: lload 2
      // 260: pop2
      // 261: pop2
      // 262: checkcast net/minecraft/class_2596
      // 265: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 268: ldc2_w 879140398352297693
      // 26b: lload 2
      // 26c: pop2
      // 26d: pop2
      // 26e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 271: ldc2_w 880981111070458220
      // 274: lload 2
      // 275: pop2
      // 276: pop2
      // 277: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 27a: ldc2_w 879656864928477146
      // 27d: lload 2
      // 27e: pop2
      // 27f: pop2
      // 280: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 283: new net/minecraft/class_2846
      // 286: dup
      // 287: ldc2_w 865610436582049679
      // 28a: lload 2
      // 28b: pop2
      // 28c: pop2
      // 28d: getstatic net/minecraft/class_2846$class_2847.field_12973 Lnet/minecraft/class_2846$class_2847;
      // 290: ldc2_w 879140398352297693
      // 293: lload 2
      // 294: pop2
      // 295: pop2
      // 296: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 299: ldc2_w 880981111070458220
      // 29c: lload 2
      // 29d: pop2
      // 29e: pop2
      // 29f: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2a2: ldc2_w 865192043734486555
      // 2a5: lload 2
      // 2a6: pop2
      // 2a7: pop2
      // 2a8: invokevirtual net/minecraft/class_1297.method_24515 ()Lnet/minecraft/class_2338;
      // 2ab: ldc2_w 865839722966877256
      // 2ae: lload 2
      // 2af: pop2
      // 2b0: pop2
      // 2b1: invokevirtual net/minecraft/class_2338.method_10084 ()Lnet/minecraft/class_2338;
      // 2b4: ldc2_w 882131806354217757
      // 2b7: lload 2
      // 2b8: pop2
      // 2b9: pop2
      // 2ba: getstatic net/minecraft/class_2350.field_11033 Lnet/minecraft/class_2350;
      // 2bd: invokespecial net/minecraft/class_2846.<init> (Lnet/minecraft/class_2846$class_2847;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)V
      // 2c0: ldc2_w 881934525893036727
      // 2c3: lload 2
      // 2c4: pop2
      // 2c5: pop2
      // 2c6: checkcast net/minecraft/class_2596
      // 2c9: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 2cc: return
      // 2cd: aload 1
      // 2ce: aload 4
      // 2d0: ifnull 31b
      // 2d3: ldc2_w 865939416256580663
      // 2d6: lload 2
      // 2d7: pop2
      // 2d8: pop2
      // 2d9: getfield org/rusherhack/client/impl/Module_8EAD79.о I
      // 2dc: ifle 31a
      // 2df: goto 2ef
      // 2e2: ldc2_w 868359442984105115
      // 2e5: lload 2
      // 2e6: pop2
      // 2e7: pop2
      // 2e8: checkcast net/minecraft/class_151
      // 2eb: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2ee: athrow
      // 2ef: aload 1
      // 2f0: dup
      // 2f1: ldc2_w 865939416256580663
      // 2f4: lload 2
      // 2f5: pop2
      // 2f6: pop2
      // 2f7: getfield org/rusherhack/client/impl/Module_8EAD79.о I
      // 2fa: bipush 3
      // 2fb: bipush 1
      // 2fc: ishr
      // 2fd: dup
      // 2fe: dup
      // 2ff: pop2
      // 300: isub
      // 301: ldc2_w 865939416256580663
      // 304: lload 2
      // 305: pop2
      // 306: pop2
      // 307: putfield org/rusherhack/client/impl/Module_8EAD79.о I
      // 30a: goto 31a
      // 30d: ldc2_w 868359442984105115
      // 310: lload 2
      // 311: pop2
      // 312: pop2
      // 313: checkcast net/minecraft/class_151
      // 316: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 319: athrow
      // 31a: aload 1
      // 31b: bipush 5
      // 31c: bipush 3
      // 31d: ishr
      // 31e: bipush 1
      // 31f: dup
      // 320: pop2
      // 321: ldc2_w 868330884457103798
      // 324: lload 2
      // 325: pop2
      // 326: pop2
      // 327: putfield org/rusherhack/client/impl/Module_8EAD79.ǵ Z
      // 32a: return
      // 32b: ldc2_w 879140398352297693
      // 32e: lload 2
      // 32f: pop2
      // 330: pop2
      // 331: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 334: ldc2_w 880981111070458220
      // 337: lload 2
      // 338: pop2
      // 339: pop2
      // 33a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 33d: ldc2_w 880399494047315926
      // 340: lload 2
      // 341: pop2
      // 342: pop2
      // 343: getfield net/minecraft/class_1309.field_6235 I
      // 346: aload 4
      // 348: ifnull 497
      // 34b: ifle 48d
      // 34e: goto 35e
      // 351: ldc2_w 868359442984105115
      // 354: lload 2
      // 355: pop2
      // 356: pop2
      // 357: checkcast net/minecraft/class_151
      // 35a: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 35d: athrow
      // 35e: ldc2_w 879140398352297693
      // 361: lload 2
      // 362: pop2
      // 363: pop2
      // 364: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 367: ldc2_w 880981111070458220
      // 36a: lload 2
      // 36b: pop2
      // 36c: pop2
      // 36d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 370: ldc2_w 880399494047315926
      // 373: lload 2
      // 374: pop2
      // 375: pop2
      // 376: getfield net/minecraft/class_1309.field_6235 I
      // 379: aload 4
      // 37b: ifnull 497
      // 37e: goto 38e
      // 381: ldc2_w 868359442984105115
      // 384: lload 2
      // 385: pop2
      // 386: pop2
      // 387: checkcast net/minecraft/class_151
      // 38a: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38d: athrow
      // 38e: sipush 2279
      // 391: ldc2_w 1730562519241982640
      // 394: lload 2
      // 395: lxor
      // 396: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/Module_8EAD79.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39b: bipush 1
      // 39c: dup
      // 39d: pop2
      // 39e: if_icmpge 48d
      // 3a1: goto 3b1
      // 3a4: ldc2_w 868359442984105115
      // 3a7: lload 2
      // 3a8: pop2
      // 3a9: pop2
      // 3aa: checkcast net/minecraft/class_151
      // 3ad: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b0: athrow
      // 3b1: ldc2_w 879140398352297693
      // 3b4: lload 2
      // 3b5: pop2
      // 3b6: pop2
      // 3b7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3ba: ldc2_w 880981111070458220
      // 3bd: lload 2
      // 3be: pop2
      // 3bf: pop2
      // 3c0: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 3c3: ldc2_w 867561292859460950
      // 3c6: lload 2
      // 3c7: pop2
      // 3c8: pop2
      // 3c9: invokevirtual net/minecraft/class_1297.method_5624 ()Z
      // 3cc: aload 4
      // 3ce: ifnull 45e
      // 3d1: goto 3e1
      // 3d4: ldc2_w 868359442984105115
      // 3d7: lload 2
      // 3d8: pop2
      // 3d9: pop2
      // 3da: checkcast net/minecraft/class_151
      // 3dd: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3e0: athrow
      // 3e1: ifne 42e
      // 3e4: goto 3f4
      // 3e7: ldc2_w 868359442984105115
      // 3ea: lload 2
      // 3eb: pop2
      // 3ec: pop2
      // 3ed: checkcast net/minecraft/class_151
      // 3f0: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3f3: athrow
      // 3f4: ldc2_w 879140398352297693
      // 3f7: lload 2
      // 3f8: pop2
      // 3f9: pop2
      // 3fa: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3fd: ldc2_w 880981111070458220
      // 400: lload 2
      // 401: pop2
      // 402: pop2
      // 403: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 406: aload 1
      // 407: bipush 2
      // 408: bipush 3
      // 409: ixor
      // 40a: dup
      // 40b: dup
      // 40c: pop2
      // 40d: dup_x1
      // 40e: ldc2_w 879805938933592382
      // 411: lload 2
      // 412: pop2
      // 413: pop2
      // 414: putfield org/rusherhack/client/impl/Module_8EAD79.ʀ Z
      // 417: ldc2_w 867594091946560988
      // 41a: lload 2
      // 41b: pop2
      // 41c: pop2
      // 41d: invokevirtual net/minecraft/class_1309.method_5728 (Z)V
      // 420: return
      // 421: ldc2_w 868359442984105115
      // 424: lload 2
      // 425: pop2
      // 426: pop2
      // 427: checkcast net/minecraft/class_151
      // 42a: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 42d: athrow
      // 42e: ldc2_w 879140398352297693
      // 431: lload 2
      // 432: pop2
      // 433: pop2
      // 434: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 437: ldc2_w 880981111070458220
      // 43a: lload 2
      // 43b: pop2
      // 43c: pop2
      // 43d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 440: aload 4
      // 442: ifnull 483
      // 445: ldc2_w 869092412473279418
      // 448: lload 2
      // 449: pop2
      // 44a: pop2
      // 44b: invokevirtual net/minecraft/class_1297.method_24828 ()Z
      // 44e: goto 45e
      // 451: ldc2_w 868359442984105115
      // 454: lload 2
      // 455: pop2
      // 456: pop2
      // 457: checkcast net/minecraft/class_151
      // 45a: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 45d: athrow
      // 45e: ifeq 4d6
      // 461: ldc2_w 879140398352297693
      // 464: lload 2
      // 465: pop2
      // 466: pop2
      // 467: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 46a: ldc2_w 880981111070458220
      // 46d: lload 2
      // 46e: pop2
      // 46f: pop2
      // 470: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 473: goto 483
      // 476: ldc2_w 868359442984105115
      // 479: lload 2
      // 47a: pop2
      // 47b: pop2
      // 47c: checkcast net/minecraft/class_151
      // 47f: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 482: athrow
      // 483: ldc2_w 880548906636556949
      // 486: lload 2
      // 487: pop2
      // 488: pop2
      // 489: invokevirtual net/minecraft/class_1309.method_6043 ()V
      // 48c: return
      // 48d: aload 1
      // 48e: ldc2_w 879805938933592382
      // 491: lload 2
      // 492: pop2
      // 493: pop2
      // 494: getfield org/rusherhack/client/impl/Module_8EAD79.ʀ Z
      // 497: ifeq 4d6
      // 49a: ldc2_w 879140398352297693
      // 49d: lload 2
      // 49e: pop2
      // 49f: pop2
      // 4a0: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4a3: ldc2_w 880981111070458220
      // 4a6: lload 2
      // 4a7: pop2
      // 4a8: pop2
      // 4a9: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 4ac: aload 1
      // 4ad: bipush 3
      // 4ae: bipush 4
      // 4af: iand
      // 4b0: bipush 1
      // 4b1: dup
      // 4b2: pop2
      // 4b3: dup_x1
      // 4b4: ldc2_w 879805938933592382
      // 4b7: lload 2
      // 4b8: pop2
      // 4b9: pop2
      // 4ba: putfield org/rusherhack/client/impl/Module_8EAD79.ʀ Z
      // 4bd: ldc2_w 867594091946560988
      // 4c0: lload 2
      // 4c1: pop2
      // 4c2: pop2
      // 4c3: invokevirtual net/minecraft/class_1309.method_5728 (Z)V
      // 4c6: goto 4d6
      // 4c9: ldc2_w 868359442984105115
      // 4cc: lload 2
      // 4cd: pop2
      // 4ce: pop2
      // 4cf: checkcast net/minecraft/class_151
      // 4d2: invokestatic org/rusherhack/client/impl/Module_8EAD79.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4d5: athrow
      // 4d6: return
   }

   @Override
   public void onEnable() {
      long var1 = a ^ 98984140762651L;
      int var10002 = 2 & 5;
      boolean var10004 = true;
      long var5 = -4368198707810843822L;
      this.о = var10002;
      long var3 = -4370961526360111729L;
      this.Ƴ = var10002;
      int var10003 = 5 >> 3;
      boolean var10005 = true;
      long var7 = -4369916735671672341L;
      this.Ʉ = (boolean)var10003;
      long var6 = -4365805040439931181L;
      this.ǵ = (boolean)var10003;
      long var4 = -4372757795556245925L;
      this.ʀ = (boolean)var10003;
   }

   static {
      b();
      long var11 = a ^ 15743744023137L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[21];
      int var18 = 0;
      String var17 = "Ró</\u007f\u008c\u00ad\u0096äE\u00952\r;ª\u0082\u0010ÒË.\bw\u0082«Sø¢³!\u0007\u009dóû\u0010\u0099/ áoä*\u0088#Å\u0016\u001e\u0012ÜY=\u0010ÍÛRÓÛ«#²\u007fÂx\u001fI\bòÛ\u0010ñâÑ\rÌÐ?y½Ý,:»²~\u0011\u0010\u007fØ\u0095Á\u0015À\u008cÕ«wFÚk1\u0018\u00838\u0017µ5\u0084ä8þ\u0091\u0013Õ'\u001f&f\u0086Í@çb\u0090\u0095\u00993P\u008bªùÓ2\u0092¬\u0012\u009bpÑ\u0015\u0011·Êëqr\u0017¾.\u0099yêiG\u0001Ñ!\u0080ÜÛ \u0007ß²\u0089ê|\u0086]íoê:/1ÀÐâbêCÚ×5°¿&Úf(RÙd øbkO1>\u0083\u0000-!Ôü\u0087ô\u007foÞ(ò\u0014`\u0005DI·\"ÆÄ¸¼,¹\u0010Gsv¯òòJ\u009fY\u0084æ¡\u0089¬0Å\u0018WÛ\u0018ê\u0097\u0015'Kä\u0001\u0081¹d\tëÛÕê\u009a\u009eÁæxÔ\u0010\u001d\u0094\u0000[\u00937\u0097XªN¬k\u0016]/© 9Ö\u0006\u008cj\u0091\u0011-¡\u00ad\u0018\u001e+\u000bw4Óü*x×TpøûÍ·N¬¼mÕ8\n\u008d\u0097\u0011\u009e\u001c\u0092ôZ´ø4\u0017µ\u001dH[\u0099\u0080:rß¤\u0086(Ù©¨0g\u0085\u0007\u0084ÄÏ¤Í\n!\t\u009d\u009f\u0000¿&4I&ÅH\u0014\u001b\fø¹[ TrÎ\u0097\u0088Çó»'\u009f\u0099½#Å\u0001±6ÞÊVÁ\u0089<z\u0005\u009dA1cÛ8\u001c <I¡Ìòù8\u0002_Õ\u000b|\u0088ÊðZÍþ\u0099`GÂ\u0006G\u0096\u0016ôn\u0005 2Û\u0010;ÌÚ%\u0085pWÇÍ\u0081;\u0004÷ío²8>Ú¸¥wôF\u0082\u0001\u001bE \u0007Â^ ìè©s¸`ÞÍæD×uU!AÊG/j\u0018uûkÕë.¡u@ÅFMOÃ×,-ñ\u008al ú\u00ad¢ðñó{\u000b³É\u0084\u008eÈ;V\u009aMÐI}r\u0010Öm\u001e\u0005î5ÝøSÇ";
      int var19 = "Ró</\u007f\u008c\u00ad\u0096äE\u00952\r;ª\u0082\u0010ÒË.\bw\u0082«Sø¢³!\u0007\u009dóû\u0010\u0099/ áoä*\u0088#Å\u0016\u001e\u0012ÜY=\u0010ÍÛRÓÛ«#²\u007fÂx\u001fI\bòÛ\u0010ñâÑ\rÌÐ?y½Ý,:»²~\u0011\u0010\u007fØ\u0095Á\u0015À\u008cÕ«wFÚk1\u0018\u00838\u0017µ5\u0084ä8þ\u0091\u0013Õ'\u001f&f\u0086Í@çb\u0090\u0095\u00993P\u008bªùÓ2\u0092¬\u0012\u009bpÑ\u0015\u0011·Êëqr\u0017¾.\u0099yêiG\u0001Ñ!\u0080ÜÛ \u0007ß²\u0089ê|\u0086]íoê:/1ÀÐâbêCÚ×5°¿&Úf(RÙd øbkO1>\u0083\u0000-!Ôü\u0087ô\u007foÞ(ò\u0014`\u0005DI·\"ÆÄ¸¼,¹\u0010Gsv¯òòJ\u009fY\u0084æ¡\u0089¬0Å\u0018WÛ\u0018ê\u0097\u0015'Kä\u0001\u0081¹d\tëÛÕê\u009a\u009eÁæxÔ\u0010\u001d\u0094\u0000[\u00937\u0097XªN¬k\u0016]/© 9Ö\u0006\u008cj\u0091\u0011-¡\u00ad\u0018\u001e+\u000bw4Óü*x×TpøûÍ·N¬¼mÕ8\n\u008d\u0097\u0011\u009e\u001c\u0092ôZ´ø4\u0017µ\u001dH[\u0099\u0080:rß¤\u0086(Ù©¨0g\u0085\u0007\u0084ÄÏ¤Í\n!\t\u009d\u009f\u0000¿&4I&ÅH\u0014\u001b\fø¹[ TrÎ\u0097\u0088Çó»'\u009f\u0099½#Å\u0001±6ÞÊVÁ\u0089<z\u0005\u009dA1cÛ8\u001c <I¡Ìòù8\u0002_Õ\u000b|\u0088ÊðZÍþ\u0099`GÂ\u0006G\u0096\u0016ôn\u0005 2Û\u0010;ÌÚ%\u0085pWÇÍ\u0081;\u0004÷ío²8>Ú¸¥wôF\u0082\u0001\u001bE \u0007Â^ ìè©s¸`ÞÍæD×uU!AÊG/j\u0018uûkÕë.¡u@ÅFMOÃ×,-ñ\u008al ú\u00ad¢ðñó{\u000b³É\u0084\u008eÈ;V\u009aMÐI}r\u0010Öm\u001e\u0005î5ÝøSÇ"
         .length();
      char var16 = 16;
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
                     c = new String[21];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[10];
                     int var3 = 0;
                     String var4 = "ó«Oë5dÁ\u0081C>ñrØd\u0001&×1B]øîÂ\u000f\u0098ñ\nDÖT\u0085ão[\u001amgòÓF\u0010Úþ\u0088M\u0081*Þ®N\u001evÉ\"^ÄÇÙqûà\u0080îb";
                     int var5 = "ó«Oë5dÁ\u0081C>ñrØd\u0001&×1B]øîÂ\u000f\u0098ñ\nDÖT\u0085ão[\u001amgòÓF\u0010Úþ\u0088M\u0081*Þ®N\u001evÉ\"^ÄÇÙqûà\u0080îb"
                        .length();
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
                                    g = new Integer[10];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "`ï\u0095'¢0]\u0015¹iuØnK¶ý";
                                 var5 = "`ï\u0095'¢0]\u0015¹iuØnK¶ý".length();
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

                  var17 = "û\u0092¹®>s÷}IôYÿ]\u001b\u0017ÎµS\u000bï\u000fwÊq·'\"BMÙ\u0001\u0000A?OFpQCç\u0018\u008c\u0089|\u0083=\u001aN\u0007±µ\u0013~â½äÁìÊ\u009cN¢\u009bæ\u001e";
                  var19 = "û\u0092¹®>s÷}IôYÿ]\u001b\u0017ÎµS\u000bï\u000fwÊq·'\"BMÙ\u0001\u0000A?OFpQCç\u0018\u008c\u0089|\u0083=\u001aN\u0007±µ\u0013~â½äÁìÊ\u009cN¢\u009bæ\u001e"
                     .length();
                  var16 = '(';
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 13176;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_8EAD79", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_8EAD79" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1600;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_8EAD79", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_8EAD79" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 13;
               case 1 -> 39;
               case 2 -> 52;
               case 3 -> 43;
               case 4 -> 0;
               case 5 -> 40;
               case 6 -> 2;
               case 7 -> 29;
               case 8 -> 30;
               case 9 -> 50;
               case 10 -> 60;
               case 11 -> 59;
               case 12 -> 56;
               case 13 -> 19;
               case 14 -> 55;
               case 15 -> 4;
               case 16 -> 14;
               case 17 -> 36;
               case 18 -> 31;
               case 19 -> 26;
               case 20 -> 7;
               case 21 -> 63;
               case 22 -> 41;
               case 23 -> 49;
               case 24 -> 15;
               case 25 -> 38;
               case 26 -> 21;
               case 27 -> 24;
               case 28 -> 5;
               case 29 -> 12;
               case 30 -> 22;
               case 31 -> 1;
               case 32 -> 33;
               case 33 -> 48;
               case 34 -> 17;
               case 35 -> 62;
               case 36 -> 11;
               case 37 -> 9;
               case 38 -> 37;
               case 39 -> 25;
               case 40 -> 20;
               case 41 -> 53;
               case 42 -> 34;
               case 43 -> 35;
               case 44 -> 8;
               case 45 -> 28;
               case 46 -> 61;
               case 47 -> 51;
               case 48 -> 54;
               case 49 -> 46;
               case 50 -> 45;
               case 51 -> 42;
               case 52 -> 18;
               case 53 -> 6;
               case 54 -> 44;
               case 55 -> 10;
               case 56 -> 3;
               case 57 -> 32;
               case 58 -> 23;
               case 59 -> 27;
               case 60 -> 58;
               case 61 -> 16;
               case 62 -> 47;
               default -> 57;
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
      j[0] = "\u0019\u001bD\\Xz\u0005\u0001F\u0000Bn\u0015\u0002\r\u0011Ff\u0013\u0007W\\Ŝ";
      j[1] = "O\u001acpb,O\u001at,n#UQt2n6R &i6|";
      j[2] = boolean.class;
      k[2] = "java/lang/Boolean";
      j[3] = "Bud\u0001u~^of]ojNl-LkbHiw\u0001nf]k-E";
      j[4] = "h/v+H6t5twR\"d6?fU1bsb`N7n3v+x,h1tdT\u0010b)elT$";
      j[5] = "\u0018\u001aUk6'\u0018\u001aB7:(\u0002QB):=\u0005 \u0012tk";
      j[6] = "!\u001b[\fT<!\u001bLPX3;PLNX&<!\u0018\u0016\u000f";
      j[7] = "\u000216t\u001bC\u001e+4(\u0001W\u000e(\u007f9\u0006D\bm\"?\u001dB\u0004-6t:S\u0019784\u000e";
      j[8] = "8\u0010H0\u000613\u001fY\u007fg?8\u0014]%";
      j[9] = "66I\u001eD3*,KB^':/\u0000SZ/<*Z\u001e_+)(\u0000҉";
      j[10] = "\t9";
      j[11] = "?\rLD.s#\u0017N\u00184g3\u0014\u0005\t0o5\u0011_D5k \u0013\u0005Ϧ";
      j[12] = "\u0004\u0014/\n\u0012w\u000f\u001b>E~t\u0001\u0019<\nR";
      j[13] = "\nm\u0018xG~\u0016w\u001a$]j\u0006tQ5Yb\u0000q\u000bx\\f\u0015sQĦ";
      j[14] = "vT]L\u0005\u001d_mAV\u0007AEyQULPBjW\u0010\u0011VYl[P\u0005\u001d~}FJ\u000b]J#";
      j[15] = "\u001e`#:u\u001d\u0002z!fo\t\u0012yjwh\u001a\u0014<7qs\u001c\u0018|#:B\u0006\u0004\u007f\u0017qs\u001c\u0018|#";
      j[16] = ";=Uytf''W%nr7$\u001c4jz1!Fyo~$#\u001c2pv:;Ayar9*\u001cɻ";
      j[17] = "\u007f\u000bo\u0007}\tc\u0011m[g\u001ds\u0012&Jc\u0015u\u0017|\u0007f\u0011`\u0015&Ly\u0019~\r{\u0007h\u001d}\u001c&ʚ";
      j[18] = "\u000f\fwc\r\f\u0013\u0016u?\u0017\u0018\u0003\u0015>.\u0010\u000b\u0005Pu;\u001a\u0017\u0014Pd4\u000f\u001cN;f(\u0011\r#\u001f~.\u001a\u0015\f\u001fr!\u001a";
      j[19] = void.class;
      k[19] = "java/lang/Void";
      j[20] = int.class;
      k[20] = "java/lang/Integer";
      j[21] = "5ET32\u001b5ECo>\u0014/\u000eCq>\u0001(\u007f\u0011(n";
      j[22] = "jnfG7\u0016vtd\u001b-\u0002fw/\n)\n`ruG$\u0013l2F\u0005*\u0001dpr";
      j[23] = "Wx\u001ah)kWx\r4%dM3\r*%qJBXup";
      j[24] = "B)aE[MB)v\u0019WBXbv\u0007WW_\u0013'^\u000f\u0012";
      j[25] = "{\u0003Q?Dng\u0019Sc^zw\u001a\u0018rYiq_SgSu`_BhF~:4@tXo";
      j[26] = ".I\u000bT_]2S\t\bEI\"PB\u0019BZ$\u0015\t\fHF5\u0015\u001f\u000eLO$\u0015?\u000eLO$";
      j[27] = "!\u001f?u$E!\u001f()(J;T(7(_<%}h~\u001f";
      j[28] = "odOP4/qlU\u001fI?q";
      j[29] = "q+x`Qrq+o<]}k`o\"]hl\u0011>v\u000e#";
      j[30] = "$(3e \u00178219:\u0003(1z(>\u000b.4 e3\u0012\"t1=7\f?)z%7\u0016<5& |'=?:?\u0002\u0003(11?";
      j[31] = "\u0006\u001bU\u007f\\\u0018\u0018\u0013O0#\u0018\t\u000fF";
      j[32] = "D[^b!&XA\\>;2HB\u0017/?:NGMb2#B\u0007\\:6=_Z\u0017\"6'\\FK'}\u0016]LW8\u00032HB\\8w\u0001NJ\\%%6";
      j[33] = "ZFY]#QZFN\u0001/^@\rN\u001f/KG|\u001f@}\u0000";
      j[34] = "AJ[[\u0005<]PY\u0007\u001f(MS\u0012\u0016\u001b KVH[\u001e$^T\u0012ġ";
      j[35] = float.class;
      k[35] = "java/lang/Float";
      j[36] = "\u001b\bK\u0018]&\u0007\u0012IDG2\u0017\u0011\u0002UC:\u0011\u0014X\u0018Ѱ";
      j[37] = double.class;
      k[37] = "java/lang/Double";
      j[38] = "]t\u001e#bkV{\u000fl\u001f~Da\r/";
      j[39] = long.class;
      k[39] = "java/lang/Long";
      j[40] = "D\u00173O,CD\u0017$\u0013 L^\\$\r YY-uRt\u001a";
      j[41] = "0EL/\u0004z0E[s\bu*\u000e[m\b`-\u007f\n9]%zCT`\u001a`\u0001\u0012\u00005^";
      j[42] = "R`x\u0000O>Nzz\\U*^y1MQ\"X|k\u0000\\;T<jZT'N<\\F\\?hfvBN";
      j[43] = ":^l\u0018\u0017d1Q}Wj|\"Vt\u001e";
      j[44] = "~>IH\u0016-b$K\u0014\f9r'\u0000\u0005\u000b*tb]\u0003\u0010,x\"IH*-|.K\u00147=e8G\b\u0003";
      j[45] = "2\u0001V\u001b}dG!]\u0014l+&/V\u001fhqR";
      j[46] = "|J\u0006\u0019 6`P\u0004E:\"pSOT=1v\u0016\u0014C;/`\u00165^?&a";
      j[47] = "353^\u0018;//1\u0002\u0002/?,z\u0013\u0006'9) ^\u000b>5i1\u0006\u000f (4z\u0000\u0006/%\"&^/89)  \u0006/%\"&%\u001a*=31";
      j[48] = "ZL)IldZL>\u0015`k@\u0007>\u000b`~GvoS2";
      j[49] = " !TO(~ !C\u0013$q:jC\r$d=\u001b\u0012Vq$";
      j[50] = "@\f\"\u001b\u0013IK\u00033TtK^\b3\u001fO";
      j[51] = "LL&>\u001fQGC7q|\\RE";
      j[52] = "Ef\u0014[^\u0007[n\u000e\u0014?\u0002[n\rT\u0011\u001e";
      j[53] = "_*BU\ndT%S\u001am|P9UVHm";
      j[54] = ">-Yo\u000fe %C Ge:/[gN~z\u000f@`Re9)]";
      j[55] = "v!}\fvgj;\u007fPlsz84Ah{|=n\febp}{Agwj uPw<i2yIaf7\u001aWK|{w\u0010vKa|m1uWjvJ6ngjfp'cokfp<treqr6n";
      j[56] = "\u001c\u000e.?L[\u001c\u000e9c@T\u0006E9}@A\u00014h'\u0017\u0006";
      j[57] = "\u001c+\u00056i)\u001c+\u0012je&\u0006`\u0012te3\u0001\u0011I(0r";
      j[58] = "q\u000e:-\r%m\u00148q\u00171}\u0017s`\u00139{\u0012)-\u001e wR<`\u001c5m\u000f2q\f~n\u001d>h\u001a$05\u0010j\u00079p?1j\u001a>j\u001e2v\u00114[\u0004-o\u00104{,<`\u00145j";
      j[59] = "u~=Y\u00117\\G!C\u0013kFS1@XzA@7\u0005\u0005|ZF;E\u00117}W&_\u001fwI\t";
      j[60] = "2\" \u007f\t\u001e.8\"#\u0013\n>;i2\u0017\u00028>3\u007f\u001a\u001b4~!4\u001a\u001f(\"\"\u007f\u0016\u00049%+4U&242=\u001e(<$\"6\u0014\u0019$";
      j[61] = "Q&F&>3M<Dz$']?\u000fk /[:U&-6WzT|%*Mzhf<3J\u0016Ta \"[&";
      j[62] = "RF\u0014e4lN\\\u00169.x^_](*pXZ\u0007e'iT\u001a\u0015.'mHF\u0016e+vYA\u001f.hTRP\u0006'#";
      j[63] = "n%<%ki\u001b\u00057*z&f\u001d$-so\u000e";
      j[64] = " \u000fu1(8>\u0007o~`8$\rw9i#d,l?j(+\u0000P%v=&\u0007f\"";
      j[65] = "p-P\u0019\\*Y\u0014L\u0003^vC\u0000\\\u0000\u0015gD\u0013ZEHa_\u0015V\u0005\\*x\u0004K\u001fRjLZ";
      j[66] = "\u0011v?\u0012P,Lu%V9\fsO\u001b-\u00062R5*O[1Hq";
      j[67] = "eiB\u000bW^f&\u0006\u001d)G5t \nCu4d\u0007\u0016OA\"\u0018BFFE#x\u001cLW\\4\u0018\u0017\u0019GG\"'\u0007\u0012PAY";
      j[68] = "\u0007]A,e%E\u0016E-Xz=VL*gpP\u000b_z)";
      j[69] = "[\u001d^\u00190R\\^^\u000e@{`o&\u0011\u007f[SRW\u0016<[D";
      j[70] = "K&mFe\u001e\u0015|iT\u0006\u0004Ejt_j6\u0011,.\u0007=a\u0011jrB9[Wf%C\u0006";
      j[71] = "~M\u0003e}l;_Sv\fd/MYz`Vx\r\t'<\u0001{M_g3;=A\bf\f";
      j[72] = "Uo6l.O\n0%fA\\\u0002m>l(P;c>|,6\\v<{~\f\u001azkzA";
      j[73] = "L\"9:=g\u000fp!k#\u001d\u001aw'[bm\u0010`ga=\u007f\tp[";
      j[74] = "o6Z82$-}^9\u000fǡU>[bu#oxW5t";
      j[75] = "\u0015&\rf\b?\u00016\t&10\u0004%Uzfg^u\b\u0016HoY)If[&\u00024";
      j[76] = "}\u0005H\u0012\u0013Ff@C\u0019hб\u0005]\u000e\f\u0007SoXN\\\u0019)";
      j[77] = "?\u001dM\u0005xQ}VI\u0004E\u0000\u0005AJ\t7\u000b8B\bI!ihV\u0000K'Tk\u0014@]E";
      j[78] = "t2<OAs6y8N|əNcp\u0014\u0013w!f%\u0017\u001aK+3;\u001d\u0015'u\u007f\"\n|' m(\bC7+z.s";
      j[79] = "*NB]\u0012oh\u0005F\\/ш\u0010EO[\u0010:}\u0018\\\u000b^";
      j[80] = "+<\u0017~\u001f@n.GmnHz<Ma\u0002z*\u007f\u00176n\u0014k&W9TRgqV\u0006\u0002Cy)V9\u0012Hn/-";
      j[81] = "B^b\u0004x\"\u0007L2\u0017\t*\u0013^8\u001be\u0018C\u001cb@\tv\u0002D\"C30\u000e\u0013#|";
      j[82] = "\u000f@r\u001a~;\u0012\u001d6G\u0018:\u0002]\u0017^q:\u0002!-\u001d`<\u001fP*^`+o";
      j[83] = "\u00044=b\u0007zA&mqvrU4g}\u001a@\u0002s< O\u0017Ay;{\u000egR0`fv";
      j[84] = "\u0012\u007fjA<:\\\u007fc\u000bL4\f)f\u000b\u0014!\u00169h\u001cL%R0l\u001dt4\u001c8zpu4\u000b8:J38\\9\u0005";
      j[85] = "{i9oE\u0010%3=}&\nu% vJ8!cz/\u0016oah|p^\u001fr!'m&\u0016)e!iV\u0005`><\u0011";
      j[86] = "y\"\u0018\u0006o$'x\u001c\u0014\f>wn\u0001\u001f`\f#([G0[c#]\u0019t+pj\u0006\u0004\f\"+.\u0000\u0000|1bu\u001dx";
      j[87] = "zcDjhs%<W`\u0007t#bUj@dJ?Ta}5pyX6|\nzcDjhs%<W`\u0007";
      j[88] = "0LRcQvmOH'8[Uqk\\\u0007hs\u000fG>ZkiK";
      j[89] = " [\u00059BQ(X\r;Q#|\r\u001c<OON\\Pg\u0012\u001f\u0019YYbILiQ\u0006-QG\u0019";
      j[90] = "}V\u00040\u001d,xU\fw'ln\u0016thK{n\f40[qyU\u000evW&xjJ5\u0017.9QO6\u001fi\u0003";
      j[91] = "\u0017^Rhs3T\fJ9mIO\u001d}li5_f\tuw3\u0011\\Oy 2.";
      j[92] = "Sw\u0015D\u007fiZ)\u0001B&\u0017\u0011&\u0007$\"~\u001b&\u0001? p\u0001(\u0011\u0015-tjrC\u001e'u\u00101\u0011\u0006vkj'\u0015\u0012/lU7\u001e\u0005)\u0017";
      j[93] = "\f,c\u0015bj\u0002e'J\u001e\u007f\u0005{Z\u0013ns\u0013+`L|j\u0003\u0017cRxlV-%^/mi";
      j[94] = "\u000fy0WW=N\">\u001cgj\u00158:\u000e\u001b\u0004\u000fy0WW=N\">\u001cgz\u001f; [\bj\u000e20g\u001a?\u001dro^[d\u00139_";
      j[95] = "4t\u0002V6!/1\t]MΆL2\u0007\u001c<5#)B\u00177";
      j[96] = ":\"&.Kz?!.iq:)bHv\n .\u007frv\r0D'&k\u0015=4rdk\u001cyD`*'H{\u007fe)/\u000fA";
      j[97] = "\u00197\u0012#\u0000c\\%B0qkH7H<\u001dY\u001fp\u0013bN\u000e\\z\u0014:\t~O3O'q";
      j[98] = "(03\u0004R=gs3\u0006734rm\u001c[\u0001`7=B\u0007V41\u007f\u0012Zn%\u007fw\u00047";
      j[99] = "c\u007f\fEI4\"$\u0002\u000eysw \u001e\u0018>c\u001ey\u0013\u0010\u00031$&\u0001\t\u0013\rc\u007f\fEI4\"$\u0002\u000ey";
      j[100] = "\u001fV7?D>BU-{-;ZF*fD8 GtrD1\u0018V:zR\\";
      j[101] = "\u0019(\\\ta?\u0019bL\t\u0007m\u001el|\n|z\u0017yA5nf\u000e}0\u0016<mC \tWgc\b\u0010";
      j[102] = "T#hCLT\u0016hlBq¦npd\r\u001c\\\u001cmo\u0019H";
      j[103] = "sL+.C'2\tg*3:aHLjZ:a4v)K<|EqjK+\f";
      j[104] = "\u0006-\u007fXW;Df{Yjе<q=\u0016\u0003n\u0004`s\u001e\u0015";
      j[105] = "hv^\f\u0014\u001ew&U\u0011o@c:P\b\u0003r7~\b_S%hv^\f\u0014\u001ew&U\u0011o";
      j[106] = "nu!_[C47!@\u000b)-'s[@U:0GWGU6,sA;\u0010f%w@[Nl4nW;E9$uA\u0004U23s:";
      j[107] = "\u001d7k)sI@4qm\u001amo\u0014@Y@jgK(jf\u0014K)ui|P";
      j[108] = "XL:\u0019~\u0013EG.MN\n][4\u001d/\u0007A=u\u0004+\u001b\u0006\u0007*\u00162\u000b:\u00044\u00124^\u0000B8E5a";
      j[109] = "7\u0006zr\u001e%uM~s#Ԉ\rI;~\u001a'6L8v]";
      j[110] = "m3u{P\u001a00o?9&\u001b\tH\u0000}1Rpu8\u0006\u00110-v\"B";
      j[111] = "\b\u0014YV1|M\u0006\tE@tY\u0014\u0003I,F\tWY\u0017@(H\u000e\u0019\u0011znDY\u0018.";
      j[112] = ",GZ\u001d\u0007!8W^]>.=D\u0002\u0001iyg\u0014^mGq`H\u001e\u001dT8;U";
      j[113] = "B;7\u001f**\f;>UZ\"P}5RZ4Sh1Ue$X\u007f7.";
      j[114] = "%s;%|\u001dn,a ~qg$&\u0005d\r}.<@s\u001f 9c!g\u000f$yZ,m\u001fu2e<f\bsI";
      j[115] = "vH\u0019%\u001b_4\u0003\u001d$&ȌLC\u0014#\u0019\n!\u001e\u0007sW";
      j[116] = "pu a\u000406=.:k;m u4<l6|.ck)4|(7\u000eo|rs";
      j[117] = ".!*\u0013\u001c\u0015#\u007f$\u0001$\t%ar\u000e_dal~\u0010\u0018^>~g\u0000$] zaU\u001e\u001b,-`j";
      j[118] = "WK^\u001f\u0017+\u0015\u0000Z\u001e*жm@S\u0019\u0015~\u0000\u001d@I[";
      j[119] = "\u007f:@.>$=qD/\u0003ŻEn\u0006+8`9`Oog";
      j[120] = "\u000ea\u001c&-2\u000em[<]È?iV06y_7\\!/n?";
      j[121] = "$ZX7'yf\u0011\\6\u001aƿ\u001e\u0014\u0018d+1lZ\u0018ma";
      j[122] = "g 2b\u0004wb$6v<\u007fv!9uU|\f gaUu41)iC\u0018";
      j[123] = "\u0016\f_Z[;\u0017\u001d@aΉ@DE^\n^xAD\u001eP4y\u0001\u0012^^\u000e?\rE_a";
      j[124] = "euL6R<qeHvk8xg\u0010!\u0007\n,+@~V]l*L'\u0013-\u007fc\u0017:k$$'\u0011>\u001b7m|\fF\u0012l)z\b6\u0001%rgp6\u0005ae\"\u0011\"\u0015e%\u001b";
      j[125] = "\u0007\raF\u0015\u001fB\u001f1Ud\u0017V\r;Y\b%\u0006Oa\u000ed\u001f\u0004\u00032S\\\u000eJ\u000b$>";
      j[126] = "\f\tVB\n\u0011I\u001b\u0006Q{\u0019]\t\f]\u0017+\nIQ\u0003F|VE\u0002Y\u0000GI\u0015\tD{";
      j[127] = "A\u00117{\u001b\u001d\u0017N(yQy=k\u0019\u000e,4>pGzT\t@^#,\u000b\u0016B\u0014";
      j[128] = "hDguDMe\u001aig|Bs\u001d+a;R\u001a\u0014i~\u0015Q\"\u0005'v\u0003<hDguDMe\u001aig|";
      j[129] = "b3=1+\u0018 x90\u0016ČX807)M5e#gg";
      j[130] = ">u;\u0003=({gk\u0010L oua\u001c \u0012<0;KL|~o{Dv:r8z{";
      j[131] = "\u0015ZjxL\u001b\u0016\u0015.n2\u0004DW\rmV\u0016D+ntW\u0011\u0015\u00111fN\u0001)";
      j[132] = "8\b\u0006)b+zC\u0002(_н\u0002ZKl!p}\u0004\u0011h3";
      j[133] = "Hw|:\u0000r\nm).jĸv/$|\u000es\u0017r'>\u0014";
      j[134] = "Vn#=0S\u0003n99JA_~\u0006=!M_~^4{I]>11.JT\u0002";
      j[135] = "\u0007V5x\"RE\u001d1y\u001fȦ=^4\"eU\u0007\u00188ud";
      j[136] = "\u0002\r\n2\rc@F\u000e30˟8\u0006\u00074\u000f6U[\u0014dA";
      j[137] = "x'D/_epx\u000b7T\u0015/y\u0000\u0003Y~!\u001eCwU~?{\u0015#\\dz\u001e\u0016 ^|:!\u0006+IzA";
      j[138] = "b\u001d\u0007\\\u0005z6\u0018YK=fd\u0006-E[vd\u001e\u0002AQ\u001d0\u0006\u0000V\u0002'v\nWW=qg\u0014\u000fW\u0002al\u0003\t,";
      j[139] = "`\u0002kPOG#Ps\u0001Q=>T\t\f]X#\u00063SOA3:0\tO\\;@s[W\r%:";
      j[140] = "_&)N\u0001\u001aO&8\bj\u0013]f4W\u0006!\r k\u0000UvP+3_V\u0019U~0Vj\u001a^t=KU\nUc;0";
      j[141] = "(X_d\u0012Gj\u0013[e/է\u0012\u0017\u001eh\u0016E)\u0012\u001d`Q";
      j[142] = "3.>T\u00144-&%\u000fy )* \u0007.wq\u007f\u007fPy5!={\u0006\u0003+)& ";
      j[143] = "\u001dO\u0005>3\u001b\t_\u0001~\n\u0014\fL]\"]CV\u001c\u0003NsKQ@A>`\u0002\n]";
      j[144] = "\u0003\u0002>[-2F\u0010nH\\:R\u0002dD0\b\u0001F?\u001b\\f\u000e\u0004oIdc\u000fD5#";
      j[145] = "}q6\r\u0011  'x_\u007fzr2&V\u0013H$pw\fG\u001frq4X\u0012'c?<N\u007f";
      j[146] = "ohx;\u001fv$7\">\u001d\u001a9?e\u001b\u0007f75\u007f^\u0010tj\" ?\u0004dnb\u0019";
      j[147] = "\u0001\u0001kfFg_[ot%}\u000fMr\u007fIO[\u000b('\u001d\u0018\u0005N`%YsSV(%%\u007f\u001dC/dN)\u0005\u000b/\u0018";
      j[148] = "5S^3P\u001dw\u0018Z2m]\u000f\b\u001bc\u000fC2\bQs\u000f";
      j[149] = "2(+\u0013E\n<aoL9\u000e0wv(\u0004\u00062i.\u0012[\u0014+y\u0012";
      j[150] = "\u0001PX\u0007\"\u001c\u0006\u0013X\u0010R\u0000\u0019\u0012I\n)m]\u001fE\u0014nW\u0002\r\\\u0004RT\u001c\tZQh\u0012\u0010^[n";
      j[151] = "l<'c:\\=e.tAҍ\u0006k#e0\u0000in'a$8";
      j[152] = "S50*\u0012l\u0016'`9cd\u00025j5\u000fVQq6icm\u0001'c)\\}\n0eR";
      j[153] = "2NLS\u0000jl\u0014HAcp<\u0002UJ\u000fBhD\u000f\u0013R\u0015(O\tL\u001be;\u0006RQcl`BTU\u0013\u007f)\u0019I-";
      j[154] = "\u0010^\u000b'{:D[U0C<\u0000r\u00031(0\u001f]\u0007;Cd\u0007_\u0010hy\"\u000b\b\u0011W";
      j[155] = "M,[!CJ\u0010?\u000bo.\\\u001a !\u007fBK\u001a:a'RA\rc[a^\u0016\f\\[n\u0014\u0018\u001a1\u0006}DVw";
      j[156] = "\u000fTQX\u0016sATX\u0012f-p\u0014\u0005\u0006V1IU^\b\u001d\u0001\rRQYV8L\t_\u0012f";
      j[157] = "\u0014\"\f\"m{Vi\b#Pǝ.mM.iy\u0015hN&.";
      j[158] = "wYH)n\u0003 G\u0003}\u0007\u0001-J\u0017)PVs\u001dOE;\u0013v_\u0002(~\u0001&L";
      j[159] = "V;Rn\u0002c\u0014 \u0013*h{N0h/Y.E3\u0018<\u0010uXK\u0011gTs\\;\u0002.\u000fn$";
      j[160] = "bM\u0016#*`8\u000e\u00151k\u0010ws\nf= kJK=3k[\u000eL2b bO\u0017<)\u0010";
      j[161] = "Rhl=FB\f2h/%X\\$u$Ij\u000fa/y\u0018=\b$s9\u001a\u0007N($8%";
      j[162] = "D\tUT=?AI\u0005JGĬ\"\u0013EIz)IE]\u0001z";
      j[163] = "`c\"N\u0019;\"(&O$ċZ,cB\u001d9a)`JZ";
      j[164] = "c{c0\u000f\u0002n%m\"7\u0012w:\f S\u000e|F?vE\u001a|~.8M\f\u0011";
      j[165] = "1(_}Val;\u000f3;wf$;#@ma9\u0001#G}\u000baU>_p{4\u0017>V4\u000bb\u0015x\u0004af?\u0006(J\f";
      j[166] = "y\u0010t\t/B<\u0002$\u001a^A$\u0001*\u001d\t\u0011\u007fWsq3\u00107\u0005#I\"^?\u0013";
      j[167] = "\u001az+_\u0019\u001e_h{Lh\u0016Kzq@\u0004$\u0018?(\u001ahJZ`k\u0018R\fV7j'";
      j[168] = "3T \u00026\u0013m\u000e$\u0010U\t=\u00189\u001b9;i^cCll7\u001b+A)\u0007a\u0003cAU\u000b/\u0016d\u0000>]7^d|";
      j[169] = "\fts,\u0007\u0017\u0016ba1u\u000e\bey'\u0013\u0019)~f'0\u0004\u0011{b1u\u001f\u0013`f{D\u0001Ie;J";
      j[170] = "*\u00036_PY.\u0003pQR x_nFj\u001a#\b7>\u0004\u0018qYiDGJi\bw>";
      j[171] = "5.V~Q\u0019(%B*a\u0002;3$.\u0011\u000e-c\u001eq\u0003\u0017=_\u001do\u0007\u0011he[cP\u0010W";
      j[172] = "tl6\u0007&Z..6\u0018v0$?g+\"Q$(f\u0019F\t}lj\f=Wr91\u000bF\\#=b\u0019yL(*db";
      j[173] = "\u00196uTX{\\$%G)xD'+@~-\u0014vs,F*X4$@V*Ir";
      j[174] = "\u001a)JB]\u0002_;\u001aQ,\nK)\u0010]@8\u001cnK\u0003\u001co_dL[T\u001fL-\u0017F,";
      j[175] = "\u001aFN tWX\rJ!I˧ NOz3P\u001a\bC-2";
      j[176] = "\u0019Y*k8D[\u0012.j\u0005Ǉ#\u0005h%l\u0011\u001b\u0014&-z";
      j[177] = "\u0006=\u001bT4s\u0003}KJNɂ`'\u000bIse\u000bq\u0013\u0001s";
      j[178] = "1\u0005:{\u0004W,\u000e./4_>\u0011/hY%n\u0004-l\b\u001f1\u00164|4\u001c/\u00122)\u000eZ#E3\u0016";
      j[179] = "ca*LHhyjo\u001a6{e`w]6~$n!\u0011\u000f?\u007f`j!Zmqhj\u001eJffn\u0011";
      j[180] = "n)Sbv\"`%\u0017=K,kJQ\u007fp%i&\u0006a;q";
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
               var12 = D(602679441157391L, 0L);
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
               var23 = D(602679441157391L, 0L);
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
               var23 = D(602679441157391L, 0L);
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
         if (var8 != 'Y' && var8 != 196 && var8 != 220 && var8 != 252) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 231) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 186) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Y') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 196) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 220) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_8EAD79" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
