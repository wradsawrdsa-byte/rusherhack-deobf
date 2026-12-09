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
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_10185;
import net.minecraft.class_1297;
import net.minecraft.class_1671;
import net.minecraft.class_2596;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.entity.IMixinFireworkRocketEntity;
import org.rusherhack.client.api.events.client.EventTimerSpeed;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.player.EventTravel;
import org.rusherhack.client.api.events.render.EventRenderEntity$State;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.impl.events.game.C_72D21F;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Module_C7F15E extends ToggleableModule {
   public final BooleanSetting ԏ;
   public final BooleanSetting ʩ;
   private boolean ơ;
   public int В;
   private final NumberSetting<Integer> ԙ;
   private final Timer Ŀ;
   public boolean ĩ;
   private final NumberSetting<Float> ə;
   private final NumberSetting<Double> Ժ;
   public final BooleanSetting Η;
   private final NullSetting ɜ;
   private class_1671 º;
   private final BooleanSetting ʱ;
   private final NullSetting Û;
   private final NumberSetting<Double> ɧ;
   private final BooleanSetting ʪ;
   private final NumberSetting<Float> ǐ;
   private final BooleanSetting ȏ;
   private final NumberSetting<Integer> Ͷ;
   private class_10185 ӻ;
   private final BooleanSetting Ƿ;
   public final NumberSetting<Double> ě;
   public int փ;
   private final NumberSetting<Integer> ω;
   private final NullSetting ϝ;
   private final BooleanSetting ϫ;
   private final NumberSetting<Double> Ӌ;
   private final BooleanSetting հ;
   private final Timer ƌ;
   public final BooleanSetting Ʋ;
   public final NumberSetting<Double> ћ;
   private float Ђ;
   private final BooleanSetting ǩ;
   private final NullSetting Ѓ;
   private final ConcurrentLinkedQueue<class_2596<?>> Ң;
   private final NumberSetting<Double> Ш;
   private final BooleanSetting ʌ;
   private double ϊ;
   private final NumberSetting<Float> Ԋ;
   private final BooleanSetting Ҁ;
   public final NumberSetting<Integer> ɲ;
   private final NullSetting ԥ;
   private final NumberSetting<Integer> է;
   private final EnumSetting<Enum_9831DC> շ;
   private final NullSetting È;
   private final BooleanSetting ι;
   private final NumberSetting<Integer> ӑ;
   private final BooleanSetting Ѻ;
   private final NumberSetting<Integer> Ռ;
   private final NumberSetting<Float> Ʈ;
   private final BooleanSetting ճ;
   private final Timer J;
   public final NumberSetting<Integer> ф;
   private final NumberSetting<Double> Ǫ;
   public final EnumSetting<Enum_99D23D> ŝ;
   private final BooleanSetting Ћ;
   private final BooleanSetting ώ;
   private final EnumSetting<Enum_D3F810> å;
   private final NumberSetting<Float> Ӿ;
   public final NumberSetting<Integer> Ε;
   public final NumberSetting<Double> Ƽ;
   private final BindSetting ю;
   private final NumberSetting<Float> v;
   private float ԛ;
   private final BooleanSetting Ҵ;
   private final BooleanSetting γ;
   private boolean Ò;
   private final BooleanSetting Т;
   private int Ё;
   private final BooleanSetting ͼ;
   private final BooleanSetting Ƣ;
   private final BooleanSetting Ӳ;
   private final BooleanSetting Ȁ;
   private final EnumSetting<Enum_BDC584> Ҿ;
   private final BooleanSetting ʊ;
   private final ConcurrentLinkedQueue<Long> ƾ;
   public final NumberSetting<Float> Ж;
   private final NullSetting ʂ;
   private boolean Ȏ;
   private final NumberSetting<Integer> Ɣ;
   private final NumberSetting<Float> ƀ;
   private final BooleanSetting Ĳ;
   private final NumberSetting<Double> ȩ;
   private final BooleanSetting ò;
   private final C_391545 Ğ;
   private final BooleanSetting Ә;
   public static Module_C7F15E ӊ;
   private final NumberSetting<Double> ɪ;
   public final NumberSetting<Double> ͽ;
   private float ȯ;
   private final BooleanSetting ҋ;
   public final BooleanSetting Ư;
   public boolean ð;
   private final NumberSetting<Integer> ˡ;
   public Timer ʬ;
   public int ȧ;
   private final BooleanSetting Ҋ;
   private int ö;
   private final BooleanSetting С;
   private final BooleanSetting Ę;
   private boolean ù;
   private final NumberSetting<Double> ӵ;
   public boolean Ľ;
   public final BooleanSetting Ǚ;
   private final NumberSetting<Float> t;
   private final BooleanSetting ŕ;
   public int Ʃ;
   private final NumberSetting<Float> ȗ;
   public final BooleanSetting ų;
   private static Setting[] Ǐ;
   private static final long a = C_D10D50.a(-213445327098594236L, 2677708288068649700L, MethodHandles.lookup().lookupClass()).a(104884191175525L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final long j;
   private static final Object[] k = new Object[455];
   private static final String[] l = new String[455];

   private boolean r() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_C7F15E.a J
      // 003: ldc2_w 36262484877473
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -1783578112093235041
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 3
      // 012: aload 0
      // 013: astore 4
      // 015: aload 4
      // 017: ldc2_w -1782519869503258171
      // 01a: lload 1
      // 01b: pop2
      // 01c: pop2
      // 01d: getfield org/rusherhack/client/impl/Module_C7F15E.ʪ Lorg/rusherhack/core/setting/BooleanSetting;
      // 020: ldc2_w -1791405102515417481
      // 023: lload 1
      // 024: pop2
      // 025: pop2
      // 026: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 029: checkcast java/lang/Boolean
      // 02c: ldc2_w -1797784059325667888
      // 02f: lload 1
      // 030: pop2
      // 031: pop2
      // 032: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 035: aload 3
      // 036: ifnull 080
      // 039: ifne 060
      // 03c: goto 04c
      // 03f: ldc2_w -1787433857868608523
      // 042: lload 1
      // 043: pop2
      // 044: pop2
      // 045: checkcast java/lang/MatchException
      // 048: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 04b: athrow
      // 04c: bipush 5
      // 04d: bipush 3
      // 04e: ishr
      // 04f: bipush 1
      // 050: dup
      // 051: pop2
      // 052: ireturn
      // 053: ldc2_w -1787433857868608523
      // 056: lload 1
      // 057: pop2
      // 058: pop2
      // 059: checkcast java/lang/MatchException
      // 05c: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 05f: athrow
      // 060: aload 4
      // 062: ldc2_w -1797750824488096243
      // 065: lload 1
      // 066: pop2
      // 067: pop2
      // 068: getfield org/rusherhack/client/impl/Module_C7F15E.ճ Lorg/rusherhack/core/setting/BooleanSetting;
      // 06b: ldc2_w -1791405102515417481
      // 06e: lload 1
      // 06f: pop2
      // 070: pop2
      // 071: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 074: checkcast java/lang/Boolean
      // 077: ldc2_w -1797784059325667888
      // 07a: lload 1
      // 07b: pop2
      // 07c: pop2
      // 07d: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 080: aload 3
      // 081: ifnull 122
      // 084: ifeq 0ef
      // 087: goto 097
      // 08a: ldc2_w -1787433857868608523
      // 08d: lload 1
      // 08e: pop2
      // 08f: pop2
      // 090: checkcast java/lang/MatchException
      // 093: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 096: athrow
      // 097: ldc2_w -1773552941362454626
      // 09a: lload 1
      // 09b: pop2
      // 09c: pop2
      // 09d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0a0: ldc2_w -1788604393904434296
      // 0a3: lload 1
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0a9: ldc2_w -1765463043552198047
      // 0ac: lload 1
      // 0ad: pop2
      // 0ae: pop2
      // 0af: invokevirtual net/minecraft/class_1297.method_36455 ()F
      // 0b2: fconst_0
      // 0b3: fcmpg
      // 0b4: aload 3
      // 0b5: ifnull 122
      // 0b8: goto 0c8
      // 0bb: ldc2_w -1787433857868608523
      // 0be: lload 1
      // 0bf: pop2
      // 0c0: pop2
      // 0c1: checkcast java/lang/MatchException
      // 0c4: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c7: athrow
      // 0c8: ifge 0ef
      // 0cb: goto 0db
      // 0ce: ldc2_w -1787433857868608523
      // 0d1: lload 1
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: checkcast java/lang/MatchException
      // 0d7: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0da: athrow
      // 0db: bipush 3
      // 0dc: bipush 4
      // 0dd: iand
      // 0de: bipush 1
      // 0df: dup
      // 0e0: pop2
      // 0e1: ireturn
      // 0e2: ldc2_w -1787433857868608523
      // 0e5: lload 1
      // 0e6: pop2
      // 0e7: pop2
      // 0e8: checkcast java/lang/MatchException
      // 0eb: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ee: athrow
      // 0ef: ldc2_w -1773552941362454626
      // 0f2: lload 1
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0f8: ldc2_w -1788604393904434296
      // 0fb: lload 1
      // 0fc: pop2
      // 0fd: pop2
      // 0fe: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 101: ldc2_w -1778344139227773985
      // 104: lload 1
      // 105: pop2
      // 106: pop2
      // 107: getstatic net/minecraft/class_1304.field_6174 Lnet/minecraft/class_1304;
      // 10a: ldc2_w -1775253133959635387
      // 10d: lload 1
      // 10e: pop2
      // 10f: pop2
      // 110: checkcast net/minecraft/class_1304
      // 113: invokevirtual net/minecraft/class_1309.method_6118 (Lnet/minecraft/class_1304;)Lnet/minecraft/class_1799;
      // 116: ldc2_w -1789682158378269887
      // 119: lload 1
      // 11a: pop2
      // 11b: pop2
      // 11c: checkcast net/minecraft/class_1799
      // 11f: invokestatic org/rusherhack/client/api/utils/ItemUtils.isGlideable (Lnet/minecraft/class_1799;)Z
      // 122: aload 3
      // 123: ifnull 1d4
      // 126: ifne 1c0
      // 129: goto 139
      // 12c: ldc2_w -1787433857868608523
      // 12f: lload 1
      // 130: pop2
      // 131: pop2
      // 132: checkcast java/lang/MatchException
      // 135: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 138: athrow
      // 139: ldc2_w -1773687307924384784
      // 13c: lload 1
      // 13d: pop2
      // 13e: pop2
      // 13f: getstatic org/rusherhack/client/impl/Module_1C12D4.q Lorg/rusherhack/client/impl/Module_1C12D4;
      // 142: ldc2_w -1776992730012550528
      // 145: lload 1
      // 146: pop2
      // 147: pop2
      // 148: getfield org/rusherhack/client/impl/Module_1C12D4.í Lorg/rusherhack/core/setting/BooleanSetting;
      // 14b: ldc2_w -1791405102515417481
      // 14e: lload 1
      // 14f: pop2
      // 150: pop2
      // 151: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 154: checkcast java/lang/Boolean
      // 157: ldc2_w -1797784059325667888
      // 15a: lload 1
      // 15b: pop2
      // 15c: pop2
      // 15d: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 160: aload 3
      // 161: ifnull 1d8
      // 164: goto 174
      // 167: ldc2_w -1787433857868608523
      // 16a: lload 1
      // 16b: pop2
      // 16c: pop2
      // 16d: checkcast java/lang/MatchException
      // 170: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 173: athrow
      // 174: ifeq 1d7
      // 177: goto 187
      // 17a: ldc2_w -1787433857868608523
      // 17d: lload 1
      // 17e: pop2
      // 17f: pop2
      // 180: checkcast java/lang/MatchException
      // 183: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 186: athrow
      // 187: ldc2_w -1773687307924384784
      // 18a: lload 1
      // 18b: pop2
      // 18c: pop2
      // 18d: getstatic org/rusherhack/client/impl/Module_1C12D4.q Lorg/rusherhack/client/impl/Module_1C12D4;
      // 190: ldc2_w -1774455295237906610
      // 193: lload 1
      // 194: pop2
      // 195: pop2
      // 196: getfield org/rusherhack/client/impl/Module_1C12D4.љ Z
      // 199: aload 3
      // 19a: ifnull 1d8
      // 19d: goto 1ad
      // 1a0: ldc2_w -1787433857868608523
      // 1a3: lload 1
      // 1a4: pop2
      // 1a5: pop2
      // 1a6: checkcast java/lang/MatchException
      // 1a9: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1ac: athrow
      // 1ad: ifeq 1d7
      // 1b0: goto 1c0
      // 1b3: ldc2_w -1787433857868608523
      // 1b6: lload 1
      // 1b7: pop2
      // 1b8: pop2
      // 1b9: checkcast java/lang/MatchException
      // 1bc: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1bf: athrow
      // 1c0: bipush 1
      // 1c1: dup
      // 1c2: dup
      // 1c3: pop2
      // 1c4: goto 1d4
      // 1c7: ldc2_w -1787433857868608523
      // 1ca: lload 1
      // 1cb: pop2
      // 1cc: pop2
      // 1cd: checkcast java/lang/MatchException
      // 1d0: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1d3: athrow
      // 1d4: goto 1db
      // 1d7: bipush 0
      // 1d8: bipush 1
      // 1d9: dup
      // 1da: pop2
      // 1db: istore 0
      // 1dc: iload 0
      // 1dd: aload 3
      // 1de: ifnull 20a
      // 1e1: ifne 20b
      // 1e4: goto 1f4
      // 1e7: ldc2_w -1787433857868608523
      // 1ea: lload 1
      // 1eb: pop2
      // 1ec: pop2
      // 1ed: checkcast java/lang/MatchException
      // 1f0: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1f3: athrow
      // 1f4: bipush 2
      // 1f5: bipush 5
      // 1f6: iand
      // 1f7: bipush 1
      // 1f8: dup
      // 1f9: pop2
      // 1fa: goto 20a
      // 1fd: ldc2_w -1787433857868608523
      // 200: lload 1
      // 201: pop2
      // 202: pop2
      // 203: checkcast java/lang/MatchException
      // 206: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 209: athrow
      // 20a: ireturn
      // 20b: aload 4
      // 20d: bipush 4
      // 20e: bipush 5
      // 20f: ixor
      // 210: dup
      // 211: dup
      // 212: pop2
      // 213: ldc2_w -1769882563387833701
      // 216: lload 1
      // 217: pop2
      // 218: pop2
      // 219: invokevirtual org/rusherhack/client/impl/Module_C7F15E.Љ (Z)D
      // 21c: dup2
      // 21d: dstore 5
      // 21f: ldc2_w 4.0
      // 222: dcmpl
      // 223: aload 3
      // 224: ifnull 272
      // 227: ifle 25b
      // 22a: goto 23a
      // 22d: ldc2_w -1787433857868608523
      // 230: lload 1
      // 231: pop2
      // 232: pop2
      // 233: checkcast java/lang/MatchException
      // 236: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 239: athrow
      // 23a: aload 4
      // 23c: bipush 3
      // 23d: bipush 5
      // 23e: iand
      // 23f: dup
      // 240: dup
      // 241: pop2
      // 242: ldc2_w -1775178458092865061
      // 245: lload 1
      // 246: pop2
      // 247: pop2
      // 248: putfield org/rusherhack/client/impl/Module_C7F15E.ù Z
      // 24b: goto 25b
      // 24e: ldc2_w -1787433857868608523
      // 251: lload 1
      // 252: pop2
      // 253: pop2
      // 254: checkcast java/lang/MatchException
      // 257: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 25a: athrow
      // 25b: aload 4
      // 25d: ldc2_w -1775264677767149295
      // 260: lload 1
      // 261: pop2
      // 262: pop2
      // 263: getfield org/rusherhack/client/impl/Module_C7F15E.ʬ Lorg/rusherhack/core/utils/Timer;
      // 266: ldc2_w 500.0
      // 269: ldc2_w -1776208680225517527
      // 26c: lload 1
      // 26d: pop2
      // 26e: pop2
      // 26f: invokevirtual org/rusherhack/core/utils/Timer.passed (D)Z
      // 272: aload 3
      // 273: ifnull 300
      // 276: ifeq 2fc
      // 279: goto 289
      // 27c: ldc2_w -1787433857868608523
      // 27f: lload 1
      // 280: pop2
      // 281: pop2
      // 282: checkcast java/lang/MatchException
      // 285: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 288: athrow
      // 289: dload 5
      // 28b: ldc2_w 4.0
      // 28e: dcmpg
      // 28f: aload 3
      // 290: ifnull 300
      // 293: goto 2a3
      // 296: ldc2_w -1787433857868608523
      // 299: lload 1
      // 29a: pop2
      // 29b: pop2
      // 29c: checkcast java/lang/MatchException
      // 29f: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2a2: athrow
      // 2a3: ifgt 2fc
      // 2a6: goto 2b6
      // 2a9: ldc2_w -1787433857868608523
      // 2ac: lload 1
      // 2ad: pop2
      // 2ae: pop2
      // 2af: checkcast java/lang/MatchException
      // 2b2: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2b5: athrow
      // 2b6: aload 4
      // 2b8: ldc2_w -1775178458092865061
      // 2bb: lload 1
      // 2bc: pop2
      // 2bd: pop2
      // 2be: getfield org/rusherhack/client/impl/Module_C7F15E.ù Z
      // 2c1: aload 3
      // 2c2: ifnull 300
      // 2c5: goto 2d5
      // 2c8: ldc2_w -1787433857868608523
      // 2cb: lload 1
      // 2cc: pop2
      // 2cd: pop2
      // 2ce: checkcast java/lang/MatchException
      // 2d1: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2d4: athrow
      // 2d5: ifne 2fc
      // 2d8: goto 2e8
      // 2db: ldc2_w -1787433857868608523
      // 2de: lload 1
      // 2df: pop2
      // 2e0: pop2
      // 2e1: checkcast java/lang/MatchException
      // 2e4: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2e7: athrow
      // 2e8: bipush 2
      // 2e9: bipush 3
      // 2ea: ixor
      // 2eb: dup
      // 2ec: dup
      // 2ed: pop2
      // 2ee: ireturn
      // 2ef: ldc2_w -1787433857868608523
      // 2f2: lload 1
      // 2f3: pop2
      // 2f4: pop2
      // 2f5: checkcast java/lang/MatchException
      // 2f8: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2fb: athrow
      // 2fc: bipush 0
      // 2fd: bipush 1
      // 2fe: dup
      // 2ff: pop2
      // 300: ireturn
   }

   public double Љ(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_C7F15E.a J
      // 003: ldc2_w 134798574061745
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w -3517540788573736817
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 014: ldc2_w -3498372645816764530
      // 017: lload 2
      // 018: pop2
      // 019: pop2
      // 01a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01d: ldc2_w -3513437018694108264
      // 020: lload 2
      // 021: pop2
      // 022: pop2
      // 023: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 026: ldc2_w -3500229345236205596
      // 029: lload 2
      // 02a: pop2
      // 02b: pop2
      // 02c: invokevirtual net/minecraft/class_1297.method_5829 ()Lnet/minecraft/class_238;
      // 02f: astore 0
      // 030: bipush 5
      // 031: bipush 1
      // 032: dup
      // 033: pop2
      // 034: anewarray 318
      // 037: bipush 1
      // 038: dup
      // 039: pop2
      // 03a: dup
      // 03b: bipush 3
      // 03c: bipush 3
      // 03d: ixor
      // 03e: bipush 1
      // 03f: dup
      // 040: pop2
      // 041: new net/minecraft/class_243
      // 044: dup
      // 045: aload 0
      // 046: ldc2_w -3506265548049356089
      // 049: lload 2
      // 04a: pop2
      // 04b: pop2
      // 04c: getfield net/minecraft/class_238.field_1323 D
      // 04f: aload 0
      // 050: ldc2_w -3510758332982560071
      // 053: lload 2
      // 054: pop2
      // 055: pop2
      // 056: getfield net/minecraft/class_238.field_1322 D
      // 059: aload 0
      // 05a: ldc2_w -3504055333010897989
      // 05d: lload 2
      // 05e: pop2
      // 05f: pop2
      // 060: getfield net/minecraft/class_238.field_1321 D
      // 063: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 066: aastore
      // 067: dup
      // 068: bipush 3
      // 069: bipush 5
      // 06a: iand
      // 06b: dup
      // 06c: dup
      // 06d: pop2
      // 06e: new net/minecraft/class_243
      // 071: dup
      // 072: aload 0
      // 073: ldc2_w -3513990422025047017
      // 076: lload 2
      // 077: pop2
      // 078: pop2
      // 079: getfield net/minecraft/class_238.field_1320 D
      // 07c: aload 0
      // 07d: ldc2_w -3510758332982560071
      // 080: lload 2
      // 081: pop2
      // 082: pop2
      // 083: getfield net/minecraft/class_238.field_1322 D
      // 086: aload 0
      // 087: ldc2_w -3504055333010897989
      // 08a: lload 2
      // 08b: pop2
      // 08c: pop2
      // 08d: getfield net/minecraft/class_238.field_1321 D
      // 090: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 093: aastore
      // 094: dup
      // 095: bipush 2
      // 096: bipush 1
      // 097: dup
      // 098: pop2
      // 099: new net/minecraft/class_243
      // 09c: dup
      // 09d: aload 0
      // 09e: ldc2_w -3513990422025047017
      // 0a1: lload 2
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: getfield net/minecraft/class_238.field_1320 D
      // 0a7: aload 0
      // 0a8: ldc2_w -3510758332982560071
      // 0ab: lload 2
      // 0ac: pop2
      // 0ad: pop2
      // 0ae: getfield net/minecraft/class_238.field_1322 D
      // 0b1: aload 0
      // 0b2: ldc2_w -3510501834618295815
      // 0b5: lload 2
      // 0b6: pop2
      // 0b7: pop2
      // 0b8: getfield net/minecraft/class_238.field_1324 D
      // 0bb: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 0be: aastore
      // 0bf: dup
      // 0c0: bipush 3
      // 0c1: bipush 1
      // 0c2: dup
      // 0c3: pop2
      // 0c4: new net/minecraft/class_243
      // 0c7: dup
      // 0c8: aload 0
      // 0c9: ldc2_w -3506265548049356089
      // 0cc: lload 2
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: getfield net/minecraft/class_238.field_1323 D
      // 0d2: aload 0
      // 0d3: ldc2_w -3510758332982560071
      // 0d6: lload 2
      // 0d7: pop2
      // 0d8: pop2
      // 0d9: getfield net/minecraft/class_238.field_1322 D
      // 0dc: aload 0
      // 0dd: ldc2_w -3510501834618295815
      // 0e0: lload 2
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: getfield net/minecraft/class_238.field_1324 D
      // 0e6: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 0e9: aastore
      // 0ea: dup
      // 0eb: bipush 4
      // 0ec: bipush 1
      // 0ed: dup
      // 0ee: pop2
      // 0ef: ldc2_w -3498372645816764530
      // 0f2: lload 2
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0f8: ldc2_w -3513437018694108264
      // 0fb: lload 2
      // 0fc: pop2
      // 0fd: pop2
      // 0fe: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 101: ldc2_w -3503485956898969699
      // 104: lload 2
      // 105: pop2
      // 106: pop2
      // 107: invokevirtual net/minecraft/class_1297.method_73189 ()Lnet/minecraft/class_243;
      // 10a: aastore
      // 10b: astore 0
      // 10c: astore 4
      // 10e: ldc2_w 999.0
      // 111: dstore 6
      // 113: aload 0
      // 114: dup
      // 115: astore 0
      // 116: arraylength
      // 117: istore 8
      // 119: bipush 3
      // 11a: bipush 4
      // 11b: iand
      // 11c: bipush 1
      // 11d: dup
      // 11e: pop2
      // 11f: dup
      // 120: istore 9
      // 122: iload 8
      // 124: if_icmpge 212
      // 127: aload 0
      // 128: iload 9
      // 12a: aaload
      // 12b: astore 10
      // 12d: new net/minecraft/class_3959
      // 130: dup
      // 131: aload 10
      // 133: dup
      // 134: ldc2_w 5.0
      // 137: dconst_0
      // 138: dup2_x2
      // 139: ldc2_w -3502197552782924839
      // 13c: lload 2
      // 13d: pop2
      // 13e: pop2
      // 13f: invokevirtual net/minecraft/class_243.method_1023 (DDD)Lnet/minecraft/class_243;
      // 142: ldc2_w -3519474047651631385
      // 145: lload 2
      // 146: pop2
      // 147: pop2
      // 148: getstatic net/minecraft/class_3959$class_3960.field_17558 Lnet/minecraft/class_3959$class_3960;
      // 14b: iload 1
      // 14c: ifeq 168
      // 14f: ldc2_w -3506769632446596484
      // 152: lload 2
      // 153: pop2
      // 154: pop2
      // 155: getstatic net/minecraft/class_3959$class_242.field_1348 Lnet/minecraft/class_3959$class_242;
      // 158: goto 171
      // 15b: ldc2_w -3521366297732160539
      // 15e: lload 2
      // 15f: pop2
      // 160: pop2
      // 161: checkcast java/lang/MatchException
      // 164: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 167: athrow
      // 168: ldc2_w -3501063243358930199
      // 16b: lload 2
      // 16c: pop2
      // 16d: pop2
      // 16e: getstatic net/minecraft/class_3959$class_242.field_1347 Lnet/minecraft/class_3959$class_242;
      // 171: ldc2_w -3498372645816764530
      // 174: lload 2
      // 175: pop2
      // 176: pop2
      // 177: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 17a: ldc2_w -3513437018694108264
      // 17d: lload 2
      // 17e: pop2
      // 17f: pop2
      // 180: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 183: invokespecial net/minecraft/class_3959.<init> (Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_3959$class_3960;Lnet/minecraft/class_3959$class_242;Lnet/minecraft/class_1297;)V
      // 186: ldc2_w -3507779070128068412
      // 189: lload 2
      // 18a: pop2
      // 18b: pop2
      // 18c: checkcast net/minecraft/class_3959
      // 18f: invokestatic org/rusherhack/client/C_A5B9D1.ζ (Lnet/minecraft/class_3959;)Lnet/minecraft/class_3965;
      // 192: dup
      // 193: astore 11
      // 195: aload 4
      // 197: ifnull 1d1
      // 19a: ldc2_w -3509701441140481593
      // 19d: lload 2
      // 19e: pop2
      // 19f: pop2
      // 1a0: invokevirtual net/minecraft/class_3965.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 1a3: ldc2_w -3514136355185067920
      // 1a6: lload 2
      // 1a7: pop2
      // 1a8: pop2
      // 1a9: getstatic net/minecraft/class_239$class_240.field_1332 Lnet/minecraft/class_239$class_240;
      // 1ac: if_acmpne 20a
      // 1af: goto 1bf
      // 1b2: ldc2_w -3521366297732160539
      // 1b5: lload 2
      // 1b6: pop2
      // 1b7: pop2
      // 1b8: checkcast java/lang/MatchException
      // 1bb: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1be: athrow
      // 1bf: aload 11
      // 1c1: goto 1d1
      // 1c4: ldc2_w -3521366297732160539
      // 1c7: lload 2
      // 1c8: pop2
      // 1c9: pop2
      // 1ca: checkcast java/lang/MatchException
      // 1cd: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1d0: athrow
      // 1d1: ldc2_w -3511849112572104495
      // 1d4: lload 2
      // 1d5: pop2
      // 1d6: pop2
      // 1d7: invokevirtual net/minecraft/class_239.method_17784 ()Lnet/minecraft/class_243;
      // 1da: aload 10
      // 1dc: ldc2_w -3521975732093344341
      // 1df: lload 2
      // 1e0: pop2
      // 1e1: pop2
      // 1e2: checkcast net/minecraft/class_243
      // 1e5: invokevirtual net/minecraft/class_243.method_1022 (Lnet/minecraft/class_243;)D
      // 1e8: dup2
      // 1e9: dstore 12
      // 1eb: dload 6
      // 1ed: dcmpg
      // 1ee: aload 4
      // 1f0: ifnull 20f
      // 1f3: ifge 20a
      // 1f6: goto 206
      // 1f9: ldc2_w -3521366297732160539
      // 1fc: lload 2
      // 1fd: pop2
      // 1fe: pop2
      // 1ff: checkcast java/lang/MatchException
      // 202: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 205: athrow
      // 206: dload 12
      // 208: dstore 6
      // 20a: iinc 9 1
      // 20d: iload 9
      // 20f: goto 122
      // 212: dload 6
      // 214: dreturn
   }

   @Subscribe(
      stage = Stage.PRE
   )
   private void T(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_C7F15E.a J
      // 003: ldc2_w 117526869039211
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6920555772828639147
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: ldc2_w -6941919598157650092
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 020: aload 4
      // 022: ifnull 05a
      // 025: ldc2_w -6924332945610118334
      // 028: lload 2
      // 029: pop2
      // 02a: pop2
      // 02b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 02e: ifnull 1b1
      // 031: goto 041
      // 034: ldc2_w -6918786350359760065
      // 037: lload 2
      // 038: pop2
      // 039: pop2
      // 03a: checkcast java/lang/MatchException
      // 03d: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 040: athrow
      // 041: ldc2_w -6941919598157650092
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 04a: goto 05a
      // 04d: ldc2_w -6918786350359760065
      // 050: lload 2
      // 051: pop2
      // 052: pop2
      // 053: checkcast java/lang/MatchException
      // 056: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 059: athrow
      // 05a: aload 4
      // 05c: ifnull 094
      // 05f: ldc2_w -6923402268256174689
      // 062: lload 2
      // 063: pop2
      // 064: pop2
      // 065: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 068: ifnull 1b1
      // 06b: goto 07b
      // 06e: ldc2_w -6918786350359760065
      // 071: lload 2
      // 072: pop2
      // 073: pop2
      // 074: checkcast java/lang/MatchException
      // 077: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 07a: athrow
      // 07b: ldc2_w -6941919598157650092
      // 07e: lload 2
      // 07f: pop2
      // 080: pop2
      // 081: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 084: goto 094
      // 087: ldc2_w -6918786350359760065
      // 08a: lload 2
      // 08b: pop2
      // 08c: pop2
      // 08d: checkcast java/lang/MatchException
      // 090: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 093: athrow
      // 094: ldc2_w -6924332945610118334
      // 097: lload 2
      // 098: pop2
      // 099: pop2
      // 09a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 09d: ldc2_w -6937452153262373156
      // 0a0: lload 2
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: invokevirtual net/minecraft/class_1309.method_6128 ()Z
      // 0a6: aload 4
      // 0a8: ifnull 10b
      // 0ab: ifne 140
      // 0ae: goto 0be
      // 0b1: ldc2_w -6918786350359760065
      // 0b4: lload 2
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: checkcast java/lang/MatchException
      // 0ba: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0bd: athrow
      // 0be: aload 1
      // 0bf: aload 4
      // 0c1: ifnull 1b2
      // 0c4: goto 0d4
      // 0c7: ldc2_w -6918786350359760065
      // 0ca: lload 2
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: checkcast java/lang/MatchException
      // 0d0: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d3: athrow
      // 0d4: ldc2_w -6921561650824875134
      // 0d7: lload 2
      // 0d8: pop2
      // 0d9: pop2
      // 0da: getfield org/rusherhack/client/impl/Module_C7F15E.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 0dd: ldc2_w -6923742830892452163
      // 0e0: lload 2
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0e6: checkcast org/rusherhack/client/impl/Enum_99D23D
      // 0e9: ldc2_w -6920095842816839761
      // 0ec: lload 2
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: getstatic org/rusherhack/client/impl/Enum_99D23D.BOUNCE Lorg/rusherhack/client/impl/Enum_99D23D;
      // 0f2: ldc2_w -6944998354422809757
      // 0f5: lload 2
      // 0f6: pop2
      // 0f7: pop2
      // 0f8: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 0fb: goto 10b
      // 0fe: ldc2_w -6918786350359760065
      // 101: lload 2
      // 102: pop2
      // 103: pop2
      // 104: checkcast java/lang/MatchException
      // 107: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 10a: athrow
      // 10b: ifeq 1b1
      // 10e: aload 1
      // 10f: aload 4
      // 111: ifnull 1b2
      // 114: goto 124
      // 117: ldc2_w -6918786350359760065
      // 11a: lload 2
      // 11b: pop2
      // 11c: pop2
      // 11d: checkcast java/lang/MatchException
      // 120: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 123: athrow
      // 124: ldc2_w -6920232494463121176
      // 127: lload 2
      // 128: pop2
      // 129: pop2
      // 12a: getfield org/rusherhack/client/impl/Module_C7F15E.ð Z
      // 12d: ifeq 1b1
      // 130: goto 140
      // 133: ldc2_w -6918786350359760065
      // 136: lload 2
      // 137: pop2
      // 138: pop2
      // 139: checkcast java/lang/MatchException
      // 13c: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 13f: athrow
      // 140: aload 1
      // 141: dup
      // 142: dup
      // 143: ldc2_w -6924023720213688687
      // 146: lload 2
      // 147: pop2
      // 148: pop2
      // 149: getfield org/rusherhack/client/impl/Module_C7F15E.В I
      // 14c: bipush 5
      // 14d: bipush 2
      // 14e: ishr
      // 14f: dup
      // 150: dup
      // 151: pop2
      // 152: iadd
      // 153: ldc2_w -6924023720213688687
      // 156: lload 2
      // 157: pop2
      // 158: pop2
      // 159: putfield org/rusherhack/client/impl/Module_C7F15E.В I
      // 15c: ldc2_w -6953496928476167236
      // 15f: lload 2
      // 160: pop2
      // 161: pop2
      // 162: getfield org/rusherhack/client/impl/Module_C7F15E.º Lnet/minecraft/class_1671;
      // 165: aload 4
      // 167: ifnull 1a7
      // 16a: goto 17a
      // 16d: ldc2_w -6918786350359760065
      // 170: lload 2
      // 171: pop2
      // 172: pop2
      // 173: checkcast java/lang/MatchException
      // 176: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 179: athrow
      // 17a: ifnull 1cc
      // 17d: goto 18d
      // 180: ldc2_w -6918786350359760065
      // 183: lload 2
      // 184: pop2
      // 185: pop2
      // 186: checkcast java/lang/MatchException
      // 189: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 18c: athrow
      // 18d: aload 1
      // 18e: ldc2_w -6953496928476167236
      // 191: lload 2
      // 192: pop2
      // 193: pop2
      // 194: getfield org/rusherhack/client/impl/Module_C7F15E.º Lnet/minecraft/class_1671;
      // 197: goto 1a7
      // 19a: ldc2_w -6918786350359760065
      // 19d: lload 2
      // 19e: pop2
      // 19f: pop2
      // 1a0: checkcast java/lang/MatchException
      // 1a3: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1a6: athrow
      // 1a7: ldc2_w -6938918828241397321
      // 1aa: lload 2
      // 1ab: pop2
      // 1ac: pop2
      // 1ad: invokevirtual net/minecraft/class_1297.method_31472 ()V
      // 1b0: return
      // 1b1: aload 1
      // 1b2: aconst_null
      // 1b3: aload 1
      // 1b4: bipush 5
      // 1b5: bipush 3
      // 1b6: ishr
      // 1b7: bipush 1
      // 1b8: dup
      // 1b9: pop2
      // 1ba: ldc2_w -6924023720213688687
      // 1bd: lload 2
      // 1be: pop2
      // 1bf: pop2
      // 1c0: putfield org/rusherhack/client/impl/Module_C7F15E.В I
      // 1c3: ldc2_w -6953496928476167236
      // 1c6: lload 2
      // 1c7: pop2
      // 1c8: pop2
      // 1c9: putfield org/rusherhack/client/impl/Module_C7F15E.º Lnet/minecraft/class_1671;
      // 1cc: return
   }

   @Subscribe(
      stage = Stage.ALL
   )
   private void Ɓ(EventMove param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 0000: getstatic org/rusherhack/client/impl/Module_C7F15E.a J
      // 0003: ldc2_w 68173061393211
      // 0006: lxor
      // 0007: lstore 2
      // 0008: ldc2_w -3700432961005849851
      // 000b: lload 2
      // 000c: pop2
      // 000d: pop2
      // 000e: invokestatic org/rusherhack/client/impl/Ű.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 0011: astore 4
      // 0013: aload 0
      // 0014: aload 1
      // 0015: astore 0
      // 0016: astore 1
      // 0017: aload 1
      // 0018: ldc2_w -3701403938226855726
      // 001b: lload 2
      // 001c: pop2
      // 001d: pop2
      // 001e: getfield org/rusherhack/client/impl/Ű.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 0021: ldc2_w -3694719197299661331
      // 0024: lload 2
      // 0025: pop2
      // 0026: pop2
      // 0027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 002a: checkcast org/rusherhack/client/impl/Enum_99D23D
      // 002d: ldc2_w -3697876773002302470
      // 0030: lload 2
      // 0031: pop2
      // 0032: pop2
      // 0033: getstatic org/rusherhack/client/impl/ǖ.PACKET Lorg/rusherhack/client/impl/ǖ;
      // 0036: ldc2_w -3688944894041593805
      // 0039: lload 2
      // 003a: pop2
      // 003b: pop2
      // 003c: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 003f: aload 4
      // 0041: ifnull 00d6
      // 0044: ifeq 009e
      // 0047: goto 0057
      // 004a: ldc2_w -3698620107965046673
      // 004d: lload 2
      // 004e: pop2
      // 004f: pop2
      // 0050: checkcast java/lang/MatchException
      // 0053: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0056: athrow
      // 0057: aload 1
      // 0058: ldc2_w -3677094176588989877
      // 005b: lload 2
      // 005c: pop2
      // 005d: pop2
      // 005e: getfield org/rusherhack/client/impl/Ű.Ȁ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0061: ldc2_w -3694719197299661331
      // 0064: lload 2
      // 0065: pop2
      // 0066: pop2
      // 0067: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 006a: checkcast java/lang/Boolean
      // 006d: ldc2_w -3704525052594319798
      // 0070: lload 2
      // 0071: pop2
      // 0072: pop2
      // 0073: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0076: aload 4
      // 0078: ifnull 0149
      // 007b: goto 008b
      // 007e: ldc2_w -3698620107965046673
      // 0081: lload 2
      // 0082: pop2
      // 0083: pop2
      // 0084: checkcast java/lang/MatchException
      // 0087: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 008a: athrow
      // 008b: ifne 0135
      // 008e: goto 009e
      // 0091: ldc2_w -3698620107965046673
      // 0094: lload 2
      // 0095: pop2
      // 0096: pop2
      // 0097: checkcast java/lang/MatchException
      // 009a: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 009d: athrow
      // 009e: aload 1
      // 009f: ldc2_w -3701403938226855726
      // 00a2: lload 2
      // 00a3: pop2
      // 00a4: pop2
      // 00a5: getfield org/rusherhack/client/impl/Ű.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 00a8: ldc2_w -3694719197299661331
      // 00ab: lload 2
      // 00ac: pop2
      // 00ad: pop2
      // 00ae: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 00b1: checkcast org/rusherhack/client/impl/Enum_99D23D
      // 00b4: ldc2_w -3700070354276647681
      // 00b7: lload 2
      // 00b8: pop2
      // 00b9: pop2
      // 00ba: getstatic org/rusherhack/client/impl/ǖ.BOUNCE Lorg/rusherhack/client/impl/ǖ;
      // 00bd: ldc2_w -3688944894041593805
      // 00c0: lload 2
      // 00c1: pop2
      // 00c2: pop2
      // 00c3: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 00c6: goto 00d6
      // 00c9: ldc2_w -3698620107965046673
      // 00cc: lload 2
      // 00cd: pop2
      // 00ce: pop2
      // 00cf: checkcast java/lang/MatchException
      // 00d2: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 00d5: athrow
      // 00d6: aload 4
      // 00d8: ifnull 0151
      // 00db: ifeq 014d
      // 00de: goto 00ee
      // 00e1: ldc2_w -3698620107965046673
      // 00e4: lload 2
      // 00e5: pop2
      // 00e6: pop2
      // 00e7: checkcast java/lang/MatchException
      // 00ea: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 00ed: athrow
      // 00ee: aload 1
      // 00ef: ldc2_w -3688797534609991005
      // 00f2: lload 2
      // 00f3: pop2
      // 00f4: pop2
      // 00f5: getfield org/rusherhack/client/impl/Ű.Ę Lorg/rusherhack/core/setting/BooleanSetting;
      // 00f8: ldc2_w -3694719197299661331
      // 00fb: lload 2
      // 00fc: pop2
      // 00fd: pop2
      // 00fe: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0101: checkcast java/lang/Boolean
      // 0104: ldc2_w -3704525052594319798
      // 0107: lload 2
      // 0108: pop2
      // 0109: pop2
      // 010a: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 010d: aload 4
      // 010f: ifnull 0151
      // 0112: goto 0122
      // 0115: ldc2_w -3698620107965046673
      // 0118: lload 2
      // 0119: pop2
      // 011a: pop2
      // 011b: checkcast java/lang/MatchException
      // 011e: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0121: athrow
      // 0122: ifeq 014d
      // 0125: goto 0135
      // 0128: ldc2_w -3698620107965046673
      // 012b: lload 2
      // 012c: pop2
      // 012d: pop2
      // 012e: checkcast java/lang/MatchException
      // 0131: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0134: athrow
      // 0135: bipush 1
      // 0136: dup
      // 0137: dup
      // 0138: pop2
      // 0139: goto 0149
      // 013c: ldc2_w -3698620107965046673
      // 013f: lload 2
      // 0140: pop2
      // 0141: pop2
      // 0142: checkcast java/lang/MatchException
      // 0145: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0148: athrow
      // 0149: aload 1
      // 014a: goto 0152
      // 014d: bipush 0
      // 014e: bipush 1
      // 014f: dup
      // 0150: pop2
      // 0151: aload 1
      // 0152: ldc2_w -3697465659806990205
      // 0155: lload 2
      // 0156: pop2
      // 0157: pop2
      // 0158: getfield org/rusherhack/client/impl/Ű.Ҋ Lorg/rusherhack/core/setting/BooleanSetting;
      // 015b: ldc2_w -3690176431953752726
      // 015e: lload 2
      // 015f: pop2
      // 0160: pop2
      // 0161: invokevirtual org/rusherhack/core/setting/Setting.isHidden ()Z
      // 0164: aload 4
      // 0166: ifnull 01d7
      // 0169: ifne 01c3
      // 016c: goto 017c
      // 016f: ldc2_w -3698620107965046673
      // 0172: lload 2
      // 0173: pop2
      // 0174: pop2
      // 0175: checkcast java/lang/MatchException
      // 0178: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 017b: athrow
      // 017c: aload 1
      // 017d: ldc2_w -3697465659806990205
      // 0180: lload 2
      // 0181: pop2
      // 0182: pop2
      // 0183: getfield org/rusherhack/client/impl/Ű.Ҋ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0186: ldc2_w -3694719197299661331
      // 0189: lload 2
      // 018a: pop2
      // 018b: pop2
      // 018c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 018f: checkcast java/lang/Boolean
      // 0192: ldc2_w -3704525052594319798
      // 0195: lload 2
      // 0196: pop2
      // 0197: pop2
      // 0198: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 019b: aload 4
      // 019d: ifnull 01db
      // 01a0: goto 01b0
      // 01a3: ldc2_w -3698620107965046673
      // 01a6: lload 2
      // 01a7: pop2
      // 01a8: pop2
      // 01a9: checkcast java/lang/MatchException
      // 01ac: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 01af: athrow
      // 01b0: ifne 01da
      // 01b3: goto 01c3
      // 01b6: ldc2_w -3698620107965046673
      // 01b9: lload 2
      // 01ba: pop2
      // 01bb: pop2
      // 01bc: checkcast java/lang/MatchException
      // 01bf: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 01c2: athrow
      // 01c3: bipush 1
      // 01c4: dup
      // 01c5: dup
      // 01c6: pop2
      // 01c7: goto 01d7
      // 01ca: ldc2_w -3698620107965046673
      // 01cd: lload 2
      // 01ce: pop2
      // 01cf: pop2
      // 01d0: checkcast java/lang/MatchException
      // 01d3: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 01d6: athrow
      // 01d7: goto 01de
      // 01da: bipush 0
      // 01db: bipush 1
      // 01dc: dup
      // 01dd: pop2
      // 01de: ldc2_w -3677041547665180566
      // 01e1: lload 2
      // 01e2: invokedynamic ¢ (JJ)Lorg/rusherhack/client/impl/Module_1C12D4; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e7: ldc2_w -3700385099101035417
      // 01ea: lload 2
      // 01eb: pop2
      // 01ec: pop2
      // 01ed: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 01f0: aload 4
      // 01f2: ifnull 026e
      // 01f5: ifeq 026d
      // 01f8: goto 0208
      // 01fb: ldc2_w -3698620107965046673
      // 01fe: lload 2
      // 01ff: pop2
      // 0200: pop2
      // 0201: checkcast java/lang/MatchException
      // 0204: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0207: athrow
      // 0208: ldc2_w -3677041547665180566
      // 020b: lload 2
      // 020c: invokedynamic ¢ (JJ)Lorg/rusherhack/client/impl/Module_1C12D4; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0211: ldc2_w -3689357952957132518
      // 0214: lload 2
      // 0215: invokedynamic l (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021a: ldc2_w -3694719197299661331
      // 021d: lload 2
      // 021e: pop2
      // 021f: pop2
      // 0220: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0223: checkcast java/lang/Boolean
      // 0226: ldc2_w -3704525052594319798
      // 0229: lload 2
      // 022a: pop2
      // 022b: pop2
      // 022c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 022f: aload 4
      // 0231: ifnull 026e
      // 0234: goto 0244
      // 0237: ldc2_w -3698620107965046673
      // 023a: lload 2
      // 023b: pop2
      // 023c: pop2
      // 023d: checkcast java/lang/MatchException
      // 0240: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0243: athrow
      // 0244: ifeq 026d
      // 0247: goto 0257
      // 024a: ldc2_w -3698620107965046673
      // 024d: lload 2
      // 024e: pop2
      // 024f: pop2
      // 0250: checkcast java/lang/MatchException
      // 0253: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0256: athrow
      // 0257: bipush 5
      // 0258: bipush 2
      // 0259: ishr
      // 025a: dup
      // 025b: dup
      // 025c: pop2
      // 025d: goto 0271
      // 0260: ldc2_w -3698620107965046673
      // 0263: lload 2
      // 0264: pop2
      // 0265: pop2
      // 0266: checkcast java/lang/MatchException
      // 0269: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 026c: athrow
      // 026d: bipush 0
      // 026e: bipush 1
      // 026f: dup
      // 0270: pop2
      // 0271: bipush 0
      // 0272: bipush 1
      // 0273: dup
      // 0274: pop2
      // 0275: ldc2_w -3701605538895030136
      // 0278: lload 2
      // 0279: pop2
      // 027a: pop2
      // 027b: invokestatic org/rusherhack/client/impl/Ű.Ƣ (ZZZZ)Z
      // 027e: aload 4
      // 0280: ifnull 02df
      // 0283: ifne 02cd
      // 0286: goto 0296
      // 0289: ldc2_w -3698620107965046673
      // 028c: lload 2
      // 028d: pop2
      // 028e: pop2
      // 028f: checkcast java/lang/MatchException
      // 0292: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0295: athrow
      // 0296: fconst_1
      // 0297: aload 1
      // 0298: dup_x1
      // 0299: aload 1
      // 029a: bipush 2
      // 029b: bipush 5
      // 029c: iand
      // 029d: dup_x1
      // 029e: bipush 1
      // 029f: dup
      // 02a0: pop2
      // 02a1: ldc2_w -3705192645468125867
      // 02a4: lload 2
      // 02a5: pop2
      // 02a6: pop2
      // 02a7: putfield org/rusherhack/client/impl/Ű.Ё I
      // 02aa: bipush 1
      // 02ab: dup
      // 02ac: pop2
      // 02ad: ldc2_w -3697636298535832311
      // 02b0: lload 2
      // 02b1: pop2
      // 02b2: pop2
      // 02b3: putfield org/rusherhack/client/impl/Ű.Ľ Z
      // 02b6: ldc2_w -3685983231154935412
      // 02b9: lload 2
      // 02ba: pop2
      // 02bb: pop2
      // 02bc: putfield org/rusherhack/client/impl/Ű.ȯ F
      // 02bf: return
      // 02c0: ldc2_w -3698620107965046673
      // 02c3: lload 2
      // 02c4: pop2
      // 02c5: pop2
      // 02c6: checkcast java/lang/MatchException
      // 02c9: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 02cc: athrow
      // 02cd: ldc2_w -3677041547665180566
      // 02d0: lload 2
      // 02d1: invokedynamic ¢ (JJ)Lorg/rusherhack/client/impl/Module_1C12D4; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d6: ldc2_w -3700385099101035417
      // 02d9: lload 2
      // 02da: pop2
      // 02db: pop2
      // 02dc: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 02df: aload 4
      // 02e1: ifnull 035d
      // 02e4: ifeq 035c
      // 02e7: goto 02f7
      // 02ea: ldc2_w -3698620107965046673
      // 02ed: lload 2
      // 02ee: pop2
      // 02ef: pop2
      // 02f0: checkcast java/lang/MatchException
      // 02f3: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 02f6: athrow
      // 02f7: ldc2_w -3677041547665180566
      // 02fa: lload 2
      // 02fb: invokedynamic ¢ (JJ)Lorg/rusherhack/client/impl/Module_1C12D4; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0300: ldc2_w -3689357952957132518
      // 0303: lload 2
      // 0304: invokedynamic l (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0309: ldc2_w -3694719197299661331
      // 030c: lload 2
      // 030d: pop2
      // 030e: pop2
      // 030f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0312: checkcast java/lang/Boolean
      // 0315: ldc2_w -3704525052594319798
      // 0318: lload 2
      // 0319: pop2
      // 031a: pop2
      // 031b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 031e: aload 4
      // 0320: ifnull 035d
      // 0323: goto 0333
      // 0326: ldc2_w -3698620107965046673
      // 0329: lload 2
      // 032a: pop2
      // 032b: pop2
      // 032c: checkcast java/lang/MatchException
      // 032f: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0332: athrow
      // 0333: ifeq 035c
      // 0336: goto 0346
      // 0339: ldc2_w -3698620107965046673
      // 033c: lload 2
      // 033d: pop2
      // 033e: pop2
      // 033f: checkcast java/lang/MatchException
      // 0342: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0345: athrow
      // 0346: bipush 4
      // 0347: bipush 5
      // 0348: ixor
      // 0349: dup
      // 034a: dup
      // 034b: pop2
      // 034c: goto 0360
      // 034f: ldc2_w -3698620107965046673
      // 0352: lload 2
      // 0353: pop2
      // 0354: pop2
      // 0355: checkcast java/lang/MatchException
      // 0358: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 035b: athrow
      // 035c: bipush 0
      // 035d: bipush 1
      // 035e: dup
      // 035f: pop2
      // 0360: istore 5
      // 0362: aload 0
      // 0363: ldc2_w -3699468036742296602
      // 0366: lload 2
      // 0367: pop2
      // 0368: pop2
      // 0369: invokevirtual org/rusherhack/core/event/type/Event.getStage ()Lorg/rusherhack/core/event/stage/Stage;
      // 036c: ldc2_w -3692488915858513590
      // 036f: lload 2
      // 0370: pop2
      // 0371: pop2
      // 0372: getstatic org/rusherhack/core/event/stage/Stage.PRE Lorg/rusherhack/core/event/stage/Stage;
      // 0375: ldc2_w -3679596790790223343
      // 0378: lload 2
      // 0379: pop2
      // 037a: pop2
      // 037b: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 037e: aload 4
      // 0380: ifnull 03ce
      // 0383: ifne 0544
      // 0386: goto 0396
      // 0389: ldc2_w -3698620107965046673
      // 038c: lload 2
      // 038d: pop2
      // 038e: pop2
      // 038f: checkcast java/lang/MatchException
      // 0392: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0395: athrow
      // 0396: aload 1
      // 0397: ldc2_w -3701403938226855726
      // 039a: lload 2
      // 039b: pop2
      // 039c: pop2
      // 039d: getfield org/rusherhack/client/impl/Ű.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 03a0: ldc2_w -3694719197299661331
      // 03a3: lload 2
      // 03a4: pop2
      // 03a5: pop2
      // 03a6: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 03a9: checkcast org/rusherhack/client/impl/Enum_99D23D
      // 03ac: ldc2_w -3697876773002302470
      // 03af: lload 2
      // 03b0: pop2
      // 03b1: pop2
      // 03b2: getstatic org/rusherhack/client/impl/ǖ.PACKET Lorg/rusherhack/client/impl/ǖ;
      // 03b5: ldc2_w -3688944894041593805
      // 03b8: lload 2
      // 03b9: pop2
      // 03ba: pop2
      // 03bb: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 03be: goto 03ce
      // 03c1: ldc2_w -3698620107965046673
      // 03c4: lload 2
      // 03c5: pop2
      // 03c6: pop2
      // 03c7: checkcast java/lang/MatchException
      // 03ca: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 03cd: athrow
      // 03ce: aload 4
      // 03d0: ifnull 0411
      // 03d3: ifeq 0543
      // 03d6: goto 03e6
      // 03d9: ldc2_w -3698620107965046673
      // 03dc: lload 2
      // 03dd: pop2
      // 03de: pop2
      // 03df: checkcast java/lang/MatchException
      // 03e2: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 03e5: athrow
      // 03e6: ldc2_w -3676894405825793020
      // 03e9: lload 2
      // 03ea: pop2
      // 03eb: pop2
      // 03ec: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 03ef: ldc2_w -3695336275419351022
      // 03f2: lload 2
      // 03f3: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f8: ldc2_w -3692036094791039871
      // 03fb: lload 2
      // 03fc: invokedynamic X (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0401: goto 0411
      // 0404: ldc2_w -3698620107965046673
      // 0407: lload 2
      // 0408: pop2
      // 0409: pop2
      // 040a: checkcast java/lang/MatchException
      // 040d: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0410: athrow
      // 0411: aload 4
      // 0413: ifnull 048a
      // 0416: ifeq 0470
      // 0419: goto 0429
      // 041c: ldc2_w -3698620107965046673
      // 041f: lload 2
      // 0420: pop2
      // 0421: pop2
      // 0422: checkcast java/lang/MatchException
      // 0425: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0428: athrow
      // 0429: aload 1
      // 042a: ldc2_w -3677094176588989877
      // 042d: lload 2
      // 042e: pop2
      // 042f: pop2
      // 0430: getfield org/rusherhack/client/impl/Ű.Ȁ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0433: ldc2_w -3694719197299661331
      // 0436: lload 2
      // 0437: pop2
      // 0438: pop2
      // 0439: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 043c: checkcast java/lang/Boolean
      // 043f: ldc2_w -3704525052594319798
      // 0442: lload 2
      // 0443: pop2
      // 0444: pop2
      // 0445: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0448: aload 4
      // 044a: ifnull 048a
      // 044d: goto 045d
      // 0450: ldc2_w -3698620107965046673
      // 0453: lload 2
      // 0454: pop2
      // 0455: pop2
      // 0456: checkcast java/lang/MatchException
      // 0459: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 045c: athrow
      // 045d: ifeq 0543
      // 0460: goto 0470
      // 0463: ldc2_w -3698620107965046673
      // 0466: lload 2
      // 0467: pop2
      // 0468: pop2
      // 0469: checkcast java/lang/MatchException
      // 046c: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 046f: athrow
      // 0470: aload 1
      // 0471: ldc2_w -3693125477654796537
      // 0474: lload 2
      // 0475: pop2
      // 0476: pop2
      // 0477: getfield org/rusherhack/client/impl/Ű.Ʃ I
      // 047a: goto 048a
      // 047d: ldc2_w -3698620107965046673
      // 0480: lload 2
      // 0481: pop2
      // 0482: pop2
      // 0483: checkcast java/lang/MatchException
      // 0486: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0489: athrow
      // 048a: aload 4
      // 048c: ifnull 04a4
      // 048f: ifgt 0543
      // 0492: goto 04a2
      // 0495: ldc2_w -3698620107965046673
      // 0498: lload 2
      // 0499: pop2
      // 049a: pop2
      // 049b: checkcast java/lang/MatchException
      // 049e: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 04a1: athrow
      // 04a2: iload 5
      // 04a4: ifne 0543
      // 04a7: ldc2_w -3676894405825793020
      // 04aa: lload 2
      // 04ab: pop2
      // 04ac: pop2
      // 04ad: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 04b0: ldc2_w -3695336275419351022
      // 04b3: lload 2
      // 04b4: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b9: ldc2_w -3682172896705338355
      // 04bc: lload 2
      // 04bd: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c2: new net/minecraft/class_2848
      // 04c5: dup
      // 04c6: ldc2_w -3676894405825793020
      // 04c9: lload 2
      // 04ca: pop2
      // 04cb: pop2
      // 04cc: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 04cf: ldc2_w -3695336275419351022
      // 04d2: lload 2
      // 04d3: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d8: ldc2_w -3699233475484890875
      // 04db: lload 2
      // 04dc: pop2
      // 04dd: pop2
      // 04de: getstatic net/minecraft/class_2848$class_2849.field_12982 Lnet/minecraft/class_2848$class_2849;
      // 04e1: invokespecial net/minecraft/class_2848.<init> (Lnet/minecraft/class_1297;Lnet/minecraft/class_2848$class_2849;)V
      // 04e4: ldc2_w -3693380445634412686
      // 04e7: lload 2
      // 04e8: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04ed: ldc2_w -3676894405825793020
      // 04f0: lload 2
      // 04f1: pop2
      // 04f2: pop2
      // 04f3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 04f6: ldc2_w -3695336275419351022
      // 04f9: lload 2
      // 04fa: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04ff: ldc2_w -3682172896705338355
      // 0502: lload 2
      // 0503: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0508: new net/minecraft/class_2848
      // 050b: dup
      // 050c: ldc2_w -3676894405825793020
      // 050f: lload 2
      // 0510: pop2
      // 0511: pop2
      // 0512: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0515: ldc2_w -3695336275419351022
      // 0518: lload 2
      // 0519: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051e: ldc2_w -3699233475484890875
      // 0521: lload 2
      // 0522: pop2
      // 0523: pop2
      // 0524: getstatic net/minecraft/class_2848$class_2849.field_12982 Lnet/minecraft/class_2848$class_2849;
      // 0527: invokespecial net/minecraft/class_2848.<init> (Lnet/minecraft/class_1297;Lnet/minecraft/class_2848$class_2849;)V
      // 052a: ldc2_w -3693380445634412686
      // 052d: lload 2
      // 052e: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0533: goto 0543
      // 0536: ldc2_w -3698620107965046673
      // 0539: lload 2
      // 053a: pop2
      // 053b: pop2
      // 053c: checkcast java/lang/MatchException
      // 053f: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0542: athrow
      // 0543: return
      // 0544: ldc2_w -3700332546253164811
      // 0547: lload 2
      // 0548: pop2
      // 0549: pop2
      // 054a: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 054d: astore 5
      // 054f: aload 0
      // 0550: ldc2_w -3693092192455002475
      // 0553: lload 2
      // 0554: pop2
      // 0555: pop2
      // 0556: invokevirtual org/rusherhack/client/api/events/player/EventMove.getMotion ()Lnet/minecraft/class_243;
      // 0559: astore 7
      // 055b: bipush 2
      // 055c: bipush 5
      // 055d: iand
      // 055e: bipush 1
      // 055f: dup
      // 0560: pop2
      // 0561: istore 6
      // 0563: aload 1
      // 0564: ldc2_w -3701403938226855726
      // 0567: lload 2
      // 0568: pop2
      // 0569: pop2
      // 056a: getfield org/rusherhack/client/impl/Ű.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 056d: ldc2_w -3694719197299661331
      // 0570: lload 2
      // 0571: pop2
      // 0572: pop2
      // 0573: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0576: checkcast org/rusherhack/client/impl/Enum_99D23D
      // 0579: ldc2_w -3686358355914078258
      // 057c: lload 2
      // 057d: invokedynamic X (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0582: tableswitch 5164 0 6 42 1035 2734 4127 1521 5060 5158
      // 05ac: ldc2_w -3676894405825793020
      // 05af: lload 2
      // 05b0: pop2
      // 05b1: pop2
      // 05b2: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 05b5: goto 05c5
      // 05b8: ldc2_w -3698620107965046673
      // 05bb: lload 2
      // 05bc: pop2
      // 05bd: pop2
      // 05be: checkcast java/lang/MatchException
      // 05c1: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 05c4: athrow
      // 05c5: bipush 0
      // 05c6: ifne 19a5
      // 05c9: ldc2_w -3695336275419351022
      // 05cc: lload 2
      // 05cd: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d2: ldc2_w -3681291481897020020
      // 05d5: lload 2
      // 05d6: invokedynamic X (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05db: aload 4
      // 05dd: ifnull 0619
      // 05e0: goto 05f0
      // 05e3: ldc2_w -3698620107965046673
      // 05e6: lload 2
      // 05e7: pop2
      // 05e8: pop2
      // 05e9: checkcast java/lang/MatchException
      // 05ec: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 05ef: athrow
      // 05f0: ifne 061f
      // 05f3: goto 0603
      // 05f6: ldc2_w -3698620107965046673
      // 05f9: lload 2
      // 05fa: pop2
      // 05fb: pop2
      // 05fc: checkcast java/lang/MatchException
      // 05ff: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0602: athrow
      // 0603: bipush 3
      // 0604: bipush 1
      // 0605: ishr
      // 0606: dup
      // 0607: dup
      // 0608: pop2
      // 0609: goto 0619
      // 060c: ldc2_w -3698620107965046673
      // 060f: lload 2
      // 0610: pop2
      // 0611: pop2
      // 0612: checkcast java/lang/MatchException
      // 0615: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0618: athrow
      // 0619: istore 6
      // 061b: aload 1
      // 061c: goto 19af
      // 061f: aload 5
      // 0621: dup
      // 0622: dup_x1
      // 0623: ldc2_w -3684441441734531133
      // 0626: lload 2
      // 0627: pop2
      // 0628: pop2
      // 0629: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.hasHorizontalInput ()Z
      // 062c: istore 8
      // 062e: ldc2_w -3699533007575480491
      // 0631: lload 2
      // 0632: pop2
      // 0633: pop2
      // 0634: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.jumping ()Z
      // 0637: istore 9
      // 0639: ldc2_w -3695761112998598904
      // 063c: lload 2
      // 063d: pop2
      // 063e: pop2
      // 063f: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.sneaking ()Z
      // 0642: istore 10
      // 0644: aload 1
      // 0645: ldc2_w -3697186955181975575
      // 0648: lload 2
      // 0649: pop2
      // 064a: pop2
      // 064b: getfield org/rusherhack/client/impl/Ű.Ҿ Lorg/rusherhack/core/setting/EnumSetting;
      // 064e: ldc2_w -3694719197299661331
      // 0651: lload 2
      // 0652: pop2
      // 0653: pop2
      // 0654: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0657: checkcast org/rusherhack/client/impl/Enum_BDC584
      // 065a: ldc2_w -3682090072809624952
      // 065d: lload 2
      // 065e: pop2
      // 065f: pop2
      // 0660: getstatic org/rusherhack/client/impl/W.AIM Lorg/rusherhack/client/impl/W;
      // 0663: ldc2_w -3682801305529909111
      // 0666: lload 2
      // 0667: pop2
      // 0668: pop2
      // 0669: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 066c: aload 4
      // 066e: ifnull 0686
      // 0671: ifeq 079c
      // 0674: goto 0684
      // 0677: ldc2_w -3698620107965046673
      // 067a: lload 2
      // 067b: pop2
      // 067c: pop2
      // 067d: checkcast java/lang/MatchException
      // 0680: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0683: athrow
      // 0684: iload 9
      // 0686: aload 4
      // 0688: ifnull 06ff
      // 068b: ifne 06fd
      // 068e: goto 069e
      // 0691: ldc2_w -3698620107965046673
      // 0694: lload 2
      // 0695: pop2
      // 0696: pop2
      // 0697: checkcast java/lang/MatchException
      // 069a: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 069d: athrow
      // 069e: ldc2_w -3676894405825793020
      // 06a1: lload 2
      // 06a2: pop2
      // 06a3: pop2
      // 06a4: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 06a7: ldc2_w -3695336275419351022
      // 06aa: lload 2
      // 06ab: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b0: ldc2_w -3682310290275177989
      // 06b3: lload 2
      // 06b4: invokedynamic X (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b9: fconst_0
      // 06ba: fcmpg
      // 06bb: aload 4
      // 06bd: ifnull 06e5
      // 06c0: goto 06d0
      // 06c3: ldc2_w -3698620107965046673
      // 06c6: lload 2
      // 06c7: pop2
      // 06c8: pop2
      // 06c9: checkcast java/lang/MatchException
      // 06cc: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 06cf: athrow
      // 06d0: ifge 0788
      // 06d3: goto 06e3
      // 06d6: ldc2_w -3698620107965046673
      // 06d9: lload 2
      // 06da: pop2
      // 06db: pop2
      // 06dc: checkcast java/lang/MatchException
      // 06df: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 06e2: athrow
      // 06e3: iload 8
      // 06e5: aload 4
      // 06e7: ifnull 06ff
      // 06ea: ifeq 0788
      // 06ed: goto 06fd
      // 06f0: ldc2_w -3698620107965046673
      // 06f3: lload 2
      // 06f4: pop2
      // 06f5: pop2
      // 06f6: checkcast java/lang/MatchException
      // 06f9: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 06fc: athrow
      // 06fd: iload 9
      // 06ff: aload 4
      // 0701: ifnull 072d
      // 0704: ifeq 072f
      // 0707: goto 0717
      // 070a: ldc2_w -3698620107965046673
      // 070d: lload 2
      // 070e: pop2
      // 070f: pop2
      // 0710: checkcast java/lang/MatchException
      // 0713: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0716: athrow
      // 0717: bipush 3
      // 0718: bipush 5
      // 0719: iand
      // 071a: dup
      // 071b: dup
      // 071c: pop2
      // 071d: goto 072d
      // 0720: ldc2_w -3698620107965046673
      // 0723: lload 2
      // 0724: pop2
      // 0725: pop2
      // 0726: checkcast java/lang/MatchException
      // 0729: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 072c: athrow
      // 072d: istore 8
      // 072f: aload 1
      // 0730: ldc2_w -3683775830358415277
      // 0733: lload 2
      // 0734: pop2
      // 0735: pop2
      // 0736: getfield org/rusherhack/client/impl/Ű.J Lorg/rusherhack/core/utils/Timer;
      // 0739: iload 9
      // 073b: ifeq 0751
      // 073e: ldc2_w 1600.0
      // 0741: goto 0754
      // 0744: ldc2_w -3698620107965046673
      // 0747: lload 2
      // 0748: pop2
      // 0749: pop2
      // 074a: checkcast java/lang/MatchException
      // 074d: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0750: athrow
      // 0751: ldc2_w 900.0
      // 0754: ldc2_w -3691899021654393933
      // 0757: lload 2
      // 0758: pop2
      // 0759: pop2
      // 075a: invokevirtual org/rusherhack/core/utils/Timer.passed (D)Z
      // 075d: ifne 0771
      // 0760: aload 1
      // 0761: goto 19af
      // 0764: ldc2_w -3698620107965046673
      // 0767: lload 2
      // 0768: pop2
      // 0769: pop2
      // 076a: checkcast java/lang/MatchException
      // 076d: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0770: athrow
      // 0771: aload 1
      // 0772: ldc2_w -3683775830358415277
      // 0775: lload 2
      // 0776: pop2
      // 0777: pop2
      // 0778: getfield org/rusherhack/client/impl/Ű.J Lorg/rusherhack/core/utils/Timer;
      // 077b: ldc2_w -3701737353301367252
      // 077e: lload 2
      // 077f: pop2
      // 0780: pop2
      // 0781: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 0784: aload 0
      // 0785: goto 079d
      // 0788: aload 1
      // 0789: ldc2_w -3683775830358415277
      // 078c: lload 2
      // 078d: pop2
      // 078e: pop2
      // 078f: getfield org/rusherhack/client/impl/Ű.J Lorg/rusherhack/core/utils/Timer;
      // 0792: lconst_0
      // 0793: ldc2_w -3683969804396772885
      // 0796: lload 2
      // 0797: pop2
      // 0798: pop2
      // 0799: invokevirtual org/rusherhack/core/utils/Timer.setTime (J)V
      // 079c: aload 0
      // 079d: ldc2_w -3684552034280682656
      // 07a0: lload 2
      // 07a1: pop2
      // 07a2: pop2
      // 07a3: getstatic net/minecraft/class_243.field_1353 Lnet/minecraft/class_243;
      // 07a6: ldc2_w -3693560305363965461
      // 07a9: lload 2
      // 07aa: pop2
      // 07ab: pop2
      // 07ac: checkcast net/minecraft/class_243
      // 07af: invokevirtual org/rusherhack/client/api/events/player/EventMove.setMotion (Lnet/minecraft/class_243;)V
      // 07b2: aload 5
      // 07b4: aload 1
      // 07b5: dup_x1
      // 07b6: ldc2_w -3701145824077354615
      // 07b9: lload 2
      // 07ba: pop2
      // 07bb: pop2
      // 07bc: getfield org/rusherhack/client/impl/Ű.Ժ Lorg/rusherhack/core/setting/NumberSetting;
      // 07bf: ldc2_w -3694719197299661331
      // 07c2: lload 2
      // 07c3: pop2
      // 07c4: pop2
      // 07c5: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 07c8: checkcast java/lang/Double
      // 07cb: ldc2_w -3693932899082571593
      // 07ce: lload 2
      // 07cf: pop2
      // 07d0: pop2
      // 07d1: invokevirtual java/lang/Double.doubleValue ()D
      // 07d4: ldc2_w -3689211220243512672
      // 07d7: lload 2
      // 07d8: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;DJJ)D bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07dd: ldc2_w 1.7
      // 07e0: dmul
      // 07e1: dstore 11
      // 07e3: aload 1
      // 07e4: ldc2_w -3687186909396390493
      // 07e7: lload 2
      // 07e8: pop2
      // 07e9: pop2
      // 07ea: getfield org/rusherhack/client/impl/Ű.ɪ Lorg/rusherhack/core/setting/NumberSetting;
      // 07ed: ldc2_w -3694719197299661331
      // 07f0: lload 2
      // 07f1: pop2
      // 07f2: pop2
      // 07f3: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 07f6: checkcast java/lang/Double
      // 07f9: ldc2_w -3693932899082571593
      // 07fc: lload 2
      // 07fd: pop2
      // 07fe: pop2
      // 07ff: invokevirtual java/lang/Double.doubleValue ()D
      // 0802: dstore 13
      // 0804: aload 1
      // 0805: ldc2_w -3697186955181975575
      // 0808: lload 2
      // 0809: pop2
      // 080a: pop2
      // 080b: getfield org/rusherhack/client/impl/Ű.Ҿ Lorg/rusherhack/core/setting/EnumSetting;
      // 080e: ldc2_w -3694719197299661331
      // 0811: lload 2
      // 0812: pop2
      // 0813: pop2
      // 0814: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0817: checkcast org/rusherhack/client/impl/Enum_BDC584
      // 081a: ldc2_w -3699706241710556999
      // 081d: lload 2
      // 081e: pop2
      // 081f: pop2
      // 0820: getstatic org/rusherhack/client/impl/W.JUMP Lorg/rusherhack/client/impl/W;
      // 0823: ldc2_w -3682801305529909111
      // 0826: lload 2
      // 0827: pop2
      // 0828: pop2
      // 0829: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 082c: aload 4
      // 082e: ifnull 088e
      // 0831: ifeq 088c
      // 0834: goto 0844
      // 0837: ldc2_w -3698620107965046673
      // 083a: lload 2
      // 083b: pop2
      // 083c: pop2
      // 083d: checkcast java/lang/MatchException
      // 0840: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0843: athrow
      // 0844: iload 9
      // 0846: aload 4
      // 0848: ifnull 088e
      // 084b: goto 085b
      // 084e: ldc2_w -3698620107965046673
      // 0851: lload 2
      // 0852: pop2
      // 0853: pop2
      // 0854: checkcast java/lang/MatchException
      // 0857: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 085a: athrow
      // 085b: ifeq 088c
      // 085e: goto 086e
      // 0861: ldc2_w -3698620107965046673
      // 0864: lload 2
      // 0865: pop2
      // 0866: pop2
      // 0867: checkcast java/lang/MatchException
      // 086a: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 086d: athrow
      // 086e: iload 8
      // 0870: aload 0
      // 0871: dload 13
      // 0873: ldc2_w -3680176181740004146
      // 0876: lload 2
      // 0877: pop2
      // 0878: pop2
      // 0879: invokevirtual org/rusherhack/client/api/events/player/EventMove.setY (D)V
      // 087c: goto 08f8
      // 087f: ldc2_w -3698620107965046673
      // 0882: lload 2
      // 0883: pop2
      // 0884: pop2
      // 0885: checkcast java/lang/MatchException
      // 0888: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 088b: athrow
      // 088c: iload 10
      // 088e: aload 4
      // 0890: ifnull 08ca
      // 0893: aload 0
      // 0894: swap
      // 0895: ifeq 08cd
      // 0898: goto 08a8
      // 089b: ldc2_w -3698620107965046673
      // 089e: lload 2
      // 089f: pop2
      // 08a0: pop2
      // 08a1: checkcast java/lang/MatchException
      // 08a4: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 08a7: athrow
      // 08a8: dload 13
      // 08aa: dneg
      // 08ab: ldc2_w 0.01
      // 08ae: dsub
      // 08af: ldc2_w -3680176181740004146
      // 08b2: lload 2
      // 08b3: pop2
      // 08b4: pop2
      // 08b5: invokevirtual org/rusherhack/client/api/events/player/EventMove.setY (D)V
      // 08b8: iload 8
      // 08ba: goto 08ca
      // 08bd: ldc2_w -3698620107965046673
      // 08c0: lload 2
      // 08c1: pop2
      // 08c2: pop2
      // 08c3: checkcast java/lang/MatchException
      // 08c6: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 08c9: athrow
      // 08ca: goto 08f8
      // 08cd: aload 1
      // 08ce: ldc2_w -3699882835548747703
      // 08d1: lload 2
      // 08d2: pop2
      // 08d3: pop2
      // 08d4: getfield org/rusherhack/client/impl/Ű.ӵ Lorg/rusherhack/core/setting/NumberSetting;
      // 08d7: ldc2_w -3694719197299661331
      // 08da: lload 2
      // 08db: pop2
      // 08dc: pop2
      // 08dd: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 08e0: checkcast java/lang/Double
      // 08e3: ldc2_w -3693932899082571593
      // 08e6: lload 2
      // 08e7: pop2
      // 08e8: pop2
      // 08e9: invokevirtual java/lang/Double.doubleValue ()D
      // 08ec: dneg
      // 08ed: ldc2_w -3680176181740004146
      // 08f0: lload 2
      // 08f1: pop2
      // 08f2: pop2
      // 08f3: invokevirtual org/rusherhack/client/api/events/player/EventMove.setY (D)V
      // 08f6: iload 8
      // 08f8: ifne 0931
      // 08fb: ldc2_w -3676894405825793020
      // 08fe: lload 2
      // 08ff: pop2
      // 0900: pop2
      // 0901: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0904: ldc2_w -3695336275419351022
      // 0907: lload 2
      // 0908: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090d: aload 0
      // 090e: ldc2_w -3693092192455002475
      // 0911: lload 2
      // 0912: pop2
      // 0913: pop2
      // 0914: invokevirtual org/rusherhack/client/api/events/player/EventMove.getMotion ()Lnet/minecraft/class_243;
      // 0917: ldc2_w -3697689718626788763
      // 091a: lload 2
      // 091b: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0920: aload 1
      // 0921: goto 19af
      // 0924: ldc2_w -3698620107965046673
      // 0927: lload 2
      // 0928: pop2
      // 0929: pop2
      // 092a: checkcast java/lang/MatchException
      // 092d: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0930: athrow
      // 0931: dload 11
      // 0933: ldc2_w -3696491653257373735
      // 0936: lload 2
      // 0937: pop2
      // 0938: pop2
      // 0939: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getDirectionalSpeed (D)[D
      // 093c: astore 15
      // 093e: aload 1
      // 093f: aload 15
      // 0941: bipush 2
      // 0942: bipush 3
      // 0943: ixor
      // 0944: aload 0
      // 0945: dup_x2
      // 0946: aload 15
      // 0948: bipush 3
      // 0949: bipush 4
      // 094a: iand
      // 094b: bipush 1
      // 094c: dup
      // 094d: pop2
      // 094e: daload
      // 094f: ldc2_w -3681812916403575534
      // 0952: lload 2
      // 0953: pop2
      // 0954: pop2
      // 0955: invokevirtual org/rusherhack/client/api/events/player/EventMove.setX (D)V
      // 0958: bipush 1
      // 0959: dup
      // 095a: pop2
      // 095b: daload
      // 095c: ldc2_w -3685271529836792234
      // 095f: lload 2
      // 0960: pop2
      // 0961: pop2
      // 0962: invokevirtual org/rusherhack/client/api/events/player/EventMove.setZ (D)V
      // 0965: ldc2_w -3676894405825793020
      // 0968: lload 2
      // 0969: pop2
      // 096a: pop2
      // 096b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 096e: ldc2_w -3695336275419351022
      // 0971: lload 2
      // 0972: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0977: aload 0
      // 0978: ldc2_w -3693092192455002475
      // 097b: lload 2
      // 097c: pop2
      // 097d: pop2
      // 097e: invokevirtual org/rusherhack/client/api/events/player/EventMove.getMotion ()Lnet/minecraft/class_243;
      // 0981: ldc2_w -3697689718626788763
      // 0984: lload 2
      // 0985: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098a: goto 19af
      // 098d: ldc2_w -3676894405825793020
      // 0990: lload 2
      // 0991: pop2
      // 0992: pop2
      // 0993: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0996: ldc2_w -3695336275419351022
      // 0999: lload 2
      // 099a: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099f: ldc2_w -3681291481897020020
      // 09a2: lload 2
      // 09a3: invokedynamic X (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a8: aload 4
      // 09aa: ifnull 09d6
      // 09ad: ifne 09dc
      // 09b0: goto 09c0
      // 09b3: ldc2_w -3698620107965046673
      // 09b6: lload 2
      // 09b7: pop2
      // 09b8: pop2
      // 09b9: checkcast java/lang/MatchException
      // 09bc: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 09bf: athrow
      // 09c0: bipush 2
      // 09c1: bipush 3
      // 09c2: ixor
      // 09c3: dup
      // 09c4: dup
      // 09c5: pop2
      // 09c6: goto 09d6
      // 09c9: ldc2_w -3698620107965046673
      // 09cc: lload 2
      // 09cd: pop2
      // 09ce: pop2
      // 09cf: checkcast java/lang/MatchException
      // 09d2: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 09d5: athrow
      // 09d6: istore 6
      // 09d8: aload 1
      // 09d9: goto 19af
      // 09dc: aload 1
      // 09dd: dup
      // 09de: ldc2_w -3688148333663335567
      // 09e1: lload 2
      // 09e2: invokedynamic X (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e7: istore 8
      // 09e9: ldc2_w -3682581130346794962
      // 09ec: lload 2
      // 09ed: pop2
      // 09ee: pop2
      // 09ef: invokestatic java/lang/System.currentTimeMillis ()J
      // 09f2: iload 8
      // 09f4: sipush 9355
      // 09f7: ldc2_w 813960525017249174
      // 09fa: lload 2
      // 09fb: lxor
      // 09fc: pop2
      // 09fd: pop
      // 09fe: ldc_w " boosted: "
      // 0a01: swap
      // 0a02: invokedynamic makeConcatWithConstants (JLjava/lang/String;Z)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 0a07: ldc2_w -3685016887921222870
      // 0a0a: lload 2
      // 0a0b: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a10: aload 1
      // 0a11: ldc2_w -3700169502677648717
      // 0a14: lload 2
      // 0a15: pop2
      // 0a16: pop2
      // 0a17: getfield org/rusherhack/client/impl/Ű.ώ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0a1a: ldc2_w -3694719197299661331
      // 0a1d: lload 2
      // 0a1e: pop2
      // 0a1f: pop2
      // 0a20: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0a23: checkcast java/lang/Boolean
      // 0a26: ldc2_w -3704525052594319798
      // 0a29: lload 2
      // 0a2a: pop2
      // 0a2b: pop2
      // 0a2c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0a2f: aload 4
      // 0a31: ifnull 0a76
      // 0a34: ifeq 19ae
      // 0a37: goto 0a47
      // 0a3a: ldc2_w -3698620107965046673
      // 0a3d: lload 2
      // 0a3e: pop2
      // 0a3f: pop2
      // 0a40: checkcast java/lang/MatchException
      // 0a43: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a46: athrow
      // 0a47: aload 1
      // 0a48: ldc2_w -3687895279275353099
      // 0a4b: lload 2
      // 0a4c: pop2
      // 0a4d: pop2
      // 0a4e: getfield org/rusherhack/client/impl/Ű.ҋ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0a51: ldc2_w -3694719197299661331
      // 0a54: lload 2
      // 0a55: pop2
      // 0a56: pop2
      // 0a57: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0a5a: checkcast java/lang/Boolean
      // 0a5d: ldc2_w -3704525052594319798
      // 0a60: lload 2
      // 0a61: pop2
      // 0a62: pop2
      // 0a63: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0a66: goto 0a76
      // 0a69: ldc2_w -3698620107965046673
      // 0a6c: lload 2
      // 0a6d: pop2
      // 0a6e: pop2
      // 0a6f: checkcast java/lang/MatchException
      // 0a72: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a75: athrow
      // 0a76: aload 4
      // 0a78: ifnull 0aa1
      // 0a7b: ifeq 0a9f
      // 0a7e: goto 0a8e
      // 0a81: ldc2_w -3698620107965046673
      // 0a84: lload 2
      // 0a85: pop2
      // 0a86: pop2
      // 0a87: checkcast java/lang/MatchException
      // 0a8a: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a8d: athrow
      // 0a8e: aload 1
      // 0a8f: goto 19af
      // 0a92: ldc2_w -3698620107965046673
      // 0a95: lload 2
      // 0a96: pop2
      // 0a97: pop2
      // 0a98: checkcast java/lang/MatchException
      // 0a9b: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a9e: athrow
      // 0a9f: iload 8
      // 0aa1: aload 4
      // 0aa3: ifnull 0ad4
      // 0aa6: ifeq 19ae
      // 0aa9: goto 0ab9
      // 0aac: ldc2_w -3698620107965046673
      // 0aaf: lload 2
      // 0ab0: pop2
      // 0ab1: pop2
      // 0ab2: checkcast java/lang/MatchException
      // 0ab5: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ab8: athrow
      // 0ab9: aload 5
      // 0abb: ldc2_w -3699533007575480491
      // 0abe: lload 2
      // 0abf: pop2
      // 0ac0: pop2
      // 0ac1: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.jumping ()Z
      // 0ac4: goto 0ad4
      // 0ac7: ldc2_w -3698620107965046673
      // 0aca: lload 2
      // 0acb: pop2
      // 0acc: pop2
      // 0acd: checkcast java/lang/MatchException
      // 0ad0: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ad3: athrow
      // 0ad4: aload 4
      // 0ad6: ifnull 0b07
      // 0ad9: ifne 19ae
      // 0adc: goto 0aec
      // 0adf: ldc2_w -3698620107965046673
      // 0ae2: lload 2
      // 0ae3: pop2
      // 0ae4: pop2
      // 0ae5: checkcast java/lang/MatchException
      // 0ae8: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0aeb: athrow
      // 0aec: aload 5
      // 0aee: ldc2_w -3695761112998598904
      // 0af1: lload 2
      // 0af2: pop2
      // 0af3: pop2
      // 0af4: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.sneaking ()Z
      // 0af7: goto 0b07
      // 0afa: ldc2_w -3698620107965046673
      // 0afd: lload 2
      // 0afe: pop2
      // 0aff: pop2
      // 0b00: checkcast java/lang/MatchException
      // 0b03: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b06: athrow
      // 0b07: aload 4
      // 0b09: ifnull 0b3a
      // 0b0c: ifne 19ae
      // 0b0f: goto 0b1f
      // 0b12: ldc2_w -3698620107965046673
      // 0b15: lload 2
      // 0b16: pop2
      // 0b17: pop2
      // 0b18: checkcast java/lang/MatchException
      // 0b1b: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b1e: athrow
      // 0b1f: aload 5
      // 0b21: ldc2_w -3684441441734531133
      // 0b24: lload 2
      // 0b25: pop2
      // 0b26: pop2
      // 0b27: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.hasHorizontalInput ()Z
      // 0b2a: goto 0b3a
      // 0b2d: ldc2_w -3698620107965046673
      // 0b30: lload 2
      // 0b31: pop2
      // 0b32: pop2
      // 0b33: checkcast java/lang/MatchException
      // 0b36: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b39: athrow
      // 0b3a: aload 0
      // 0b3b: swap
      // 0b3c: ifne 0b64
      // 0b3f: ldc2_w -3684552034280682656
      // 0b42: lload 2
      // 0b43: pop2
      // 0b44: pop2
      // 0b45: getstatic net/minecraft/class_243.field_1353 Lnet/minecraft/class_243;
      // 0b48: ldc2_w -3693560305363965461
      // 0b4b: lload 2
      // 0b4c: pop2
      // 0b4d: pop2
      // 0b4e: checkcast net/minecraft/class_243
      // 0b51: invokevirtual org/rusherhack/client/api/events/player/EventMove.setMotion (Lnet/minecraft/class_243;)V
      // 0b54: goto 19ae
      // 0b57: ldc2_w -3698620107965046673
      // 0b5a: lload 2
      // 0b5b: pop2
      // 0b5c: pop2
      // 0b5d: checkcast java/lang/MatchException
      // 0b60: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b63: athrow
      // 0b64: dconst_0
      // 0b65: ldc2_w -3680176181740004146
      // 0b68: lload 2
      // 0b69: pop2
      // 0b6a: pop2
      // 0b6b: invokevirtual org/rusherhack/client/api/events/player/EventMove.setY (D)V
      // 0b6e: aload 4
      // 0b70: ifnonnull 19ae
      // 0b73: ldc2_w -3676894405825793020
      // 0b76: lload 2
      // 0b77: pop2
      // 0b78: pop2
      // 0b79: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0b7c: ldc2_w -3695336275419351022
      // 0b7f: lload 2
      // 0b80: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b85: ldc2_w -3681291481897020020
      // 0b88: lload 2
      // 0b89: invokedynamic X (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8e: aload 4
      // 0b90: ifnull 0bfa
      // 0b93: goto 0ba3
      // 0b96: ldc2_w -3698620107965046673
      // 0b99: lload 2
      // 0b9a: pop2
      // 0b9b: pop2
      // 0b9c: checkcast java/lang/MatchException
      // 0b9f: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ba2: athrow
      // 0ba3: ifeq 19ae
      // 0ba6: goto 0bb6
      // 0ba9: ldc2_w -3698620107965046673
      // 0bac: lload 2
      // 0bad: pop2
      // 0bae: pop2
      // 0baf: checkcast java/lang/MatchException
      // 0bb2: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0bb5: athrow
      // 0bb6: aload 1
      // 0bb7: aload 4
      // 0bb9: ifnull 0c0f
      // 0bbc: goto 0bcc
      // 0bbf: ldc2_w -3698620107965046673
      // 0bc2: lload 2
      // 0bc3: pop2
      // 0bc4: pop2
      // 0bc5: checkcast java/lang/MatchException
      // 0bc8: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0bcb: athrow
      // 0bcc: ldc2_w -3688797534609991005
      // 0bcf: lload 2
      // 0bd0: pop2
      // 0bd1: pop2
      // 0bd2: getfield org/rusherhack/client/impl/Ű.Ę Lorg/rusherhack/core/setting/BooleanSetting;
      // 0bd5: ldc2_w -3694719197299661331
      // 0bd8: lload 2
      // 0bd9: pop2
      // 0bda: pop2
      // 0bdb: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0bde: checkcast java/lang/Boolean
      // 0be1: ldc2_w -3704525052594319798
      // 0be4: lload 2
      // 0be5: pop2
      // 0be6: pop2
      // 0be7: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0bea: goto 0bfa
      // 0bed: ldc2_w -3698620107965046673
      // 0bf0: lload 2
      // 0bf1: pop2
      // 0bf2: pop2
      // 0bf3: checkcast java/lang/MatchException
      // 0bf6: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0bf9: athrow
      // 0bfa: ifne 0c0e
      // 0bfd: aload 1
      // 0bfe: goto 19af
      // 0c01: ldc2_w -3698620107965046673
      // 0c04: lload 2
      // 0c05: pop2
      // 0c06: pop2
      // 0c07: checkcast java/lang/MatchException
      // 0c0a: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c0d: athrow
      // 0c0e: aload 1
      // 0c0f: aload 4
      // 0c11: ifnull 0c74
      // 0c14: dup
      // 0c15: ldc2_w -3694998986972422719
      // 0c18: lload 2
      // 0c19: pop2
      // 0c1a: pop2
      // 0c1b: getfield org/rusherhack/client/impl/Ű.В I
      // 0c1e: swap
      // 0c1f: ldc2_w -3689544940424281552
      // 0c22: lload 2
      // 0c23: pop2
      // 0c24: pop2
      // 0c25: getfield org/rusherhack/client/impl/Ű.Ͷ Lorg/rusherhack/core/setting/NumberSetting;
      // 0c28: ldc2_w -3694719197299661331
      // 0c2b: lload 2
      // 0c2c: pop2
      // 0c2d: pop2
      // 0c2e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0c31: checkcast java/lang/Integer
      // 0c34: ldc2_w -3690244256605794397
      // 0c37: lload 2
      // 0c38: pop2
      // 0c39: pop2
      // 0c3a: invokevirtual java/lang/Integer.intValue ()I
      // 0c3d: if_icmpge 0c61
      // 0c40: goto 0c50
      // 0c43: ldc2_w -3698620107965046673
      // 0c46: lload 2
      // 0c47: pop2
      // 0c48: pop2
      // 0c49: checkcast java/lang/MatchException
      // 0c4c: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c4f: athrow
      // 0c50: aload 1
      // 0c51: goto 19af
      // 0c54: ldc2_w -3698620107965046673
      // 0c57: lload 2
      // 0c58: pop2
      // 0c59: pop2
      // 0c5a: checkcast java/lang/MatchException
      // 0c5d: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c60: athrow
      // 0c61: aload 1
      // 0c62: ldc2_w -3691734574195079916
      // 0c65: lload 2
      // 0c66: pop2
      // 0c67: pop2
      // 0c68: getfield org/rusherhack/client/impl/Ű.ȏ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0c6b: ldc2_w -3694719197299661331
      // 0c6e: lload 2
      // 0c6f: pop2
      // 0c70: pop2
      // 0c71: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0c74: checkcast java/lang/Boolean
      // 0c77: ldc2_w -3704525052594319798
      // 0c7a: lload 2
      // 0c7b: pop2
      // 0c7c: pop2
      // 0c7d: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0c80: aload 4
      // 0c82: ifnull 0d14
      // 0c85: ifeq 0cec
      // 0c88: goto 0c98
      // 0c8b: ldc2_w -3698620107965046673
      // 0c8e: lload 2
      // 0c8f: pop2
      // 0c90: pop2
      // 0c91: checkcast java/lang/MatchException
      // 0c94: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c97: athrow
      // 0c98: ldc2_w -3676894405825793020
      // 0c9b: lload 2
      // 0c9c: pop2
      // 0c9d: pop2
      // 0c9e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ca1: ldc2_w -3695336275419351022
      // 0ca4: lload 2
      // 0ca5: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0caa: ldc2_w -3695512139317708318
      // 0cad: lload 2
      // 0cae: invokedynamic l (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb3: aload 4
      // 0cb5: ifnull 0d14
      // 0cb8: goto 0cc8
      // 0cbb: ldc2_w -3698620107965046673
      // 0cbe: lload 2
      // 0cbf: pop2
      // 0cc0: pop2
      // 0cc1: checkcast java/lang/MatchException
      // 0cc4: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0cc7: athrow
      // 0cc8: ifne 0cec
      // 0ccb: goto 0cdb
      // 0cce: ldc2_w -3698620107965046673
      // 0cd1: lload 2
      // 0cd2: pop2
      // 0cd3: pop2
      // 0cd4: checkcast java/lang/MatchException
      // 0cd7: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0cda: athrow
      // 0cdb: aload 1
      // 0cdc: goto 19af
      // 0cdf: ldc2_w -3698620107965046673
      // 0ce2: lload 2
      // 0ce3: pop2
      // 0ce4: pop2
      // 0ce5: checkcast java/lang/MatchException
      // 0ce8: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ceb: athrow
      // 0cec: aload 1
      // 0ced: ldc2_w -3698270661011409893
      // 0cf0: lload 2
      // 0cf1: pop2
      // 0cf2: pop2
      // 0cf3: getfield org/rusherhack/client/impl/Ű.շ Lorg/rusherhack/core/setting/EnumSetting;
      // 0cf6: ldc2_w -3694719197299661331
      // 0cf9: lload 2
      // 0cfa: pop2
      // 0cfb: pop2
      // 0cfc: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0cff: checkcast org/rusherhack/client/impl/Enum_9831DC
      // 0d02: ldc2_w -3690313856001583770
      // 0d05: lload 2
      // 0d06: pop2
      // 0d07: pop2
      // 0d08: getstatic org/rusherhack/client/impl/ҧ.MULTIPLIER Lorg/rusherhack/client/impl/ҧ;
      // 0d0b: ldc2_w -3698307726433733736
      // 0d0e: lload 2
      // 0d0f: pop2
      // 0d10: pop2
      // 0d11: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 0d14: aload 4
      // 0d16: ifnull 0e8c
      // 0d19: ifne 0e82
      // 0d1c: goto 0d2c
      // 0d1f: ldc2_w -3698620107965046673
      // 0d22: lload 2
      // 0d23: pop2
      // 0d24: pop2
      // 0d25: checkcast java/lang/MatchException
      // 0d28: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d2b: athrow
      // 0d2c: aload 0
      // 0d2d: ldc2_w -3685443322650594275
      // 0d30: lload 2
      // 0d31: pop2
      // 0d32: pop2
      // 0d33: invokevirtual org/rusherhack/client/api/events/player/EventMove.getX ()D
      // 0d36: aload 0
      // 0d37: ldc2_w -3685443322650594275
      // 0d3a: lload 2
      // 0d3b: pop2
      // 0d3c: pop2
      // 0d3d: invokevirtual org/rusherhack/client/api/events/player/EventMove.getX ()D
      // 0d40: dmul
      // 0d41: aload 0
      // 0d42: ldc2_w -3700848943556490458
      // 0d45: lload 2
      // 0d46: pop2
      // 0d47: pop2
      // 0d48: invokevirtual org/rusherhack/client/api/events/player/EventMove.getZ ()D
      // 0d4b: aload 0
      // 0d4c: ldc2_w -3700848943556490458
      // 0d4f: lload 2
      // 0d50: pop2
      // 0d51: pop2
      // 0d52: invokevirtual org/rusherhack/client/api/events/player/EventMove.getZ ()D
      // 0d55: dmul
      // 0d56: dadd
      // 0d57: ldc2_w -3696730273227667739
      // 0d5a: lload 2
      // 0d5b: pop2
      // 0d5c: pop2
      // 0d5d: invokestatic java/lang/Math.sqrt (D)D
      // 0d60: ldc2_w 20.0
      // 0d63: dmul
      // 0d64: dstore 8
      // 0d66: ldc2_w -3676894405825793020
      // 0d69: lload 2
      // 0d6a: pop2
      // 0d6b: pop2
      // 0d6c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0d6f: ldc2_w -3695336275419351022
      // 0d72: lload 2
      // 0d73: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d78: ldc2_w -3692036094791039871
      // 0d7b: lload 2
      // 0d7c: invokedynamic X (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d81: aload 4
      // 0d83: ifnull 0dcb
      // 0d86: ifeq 19ae
      // 0d89: goto 0d99
      // 0d8c: ldc2_w -3698620107965046673
      // 0d8f: lload 2
      // 0d90: pop2
      // 0d91: pop2
      // 0d92: checkcast java/lang/MatchException
      // 0d95: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d98: athrow
      // 0d99: dload 8
      // 0d9b: aload 1
      // 0d9c: ldc2_w -3684776783334101718
      // 0d9f: lload 2
      // 0da0: pop2
      // 0da1: pop2
      // 0da2: getfield org/rusherhack/client/impl/Ű.Ӌ Lorg/rusherhack/core/setting/NumberSetting;
      // 0da5: ldc2_w -3694719197299661331
      // 0da8: lload 2
      // 0da9: pop2
      // 0daa: pop2
      // 0dab: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0dae: checkcast java/lang/Double
      // 0db1: ldc2_w -3693932899082571593
      // 0db4: lload 2
      // 0db5: pop2
      // 0db6: pop2
      // 0db7: invokevirtual java/lang/Double.doubleValue ()D
      // 0dba: dcmpg
      // 0dbb: goto 0dcb
      // 0dbe: ldc2_w -3698620107965046673
      // 0dc1: lload 2
      // 0dc2: pop2
      // 0dc3: pop2
      // 0dc4: checkcast java/lang/MatchException
      // 0dc7: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0dca: athrow
      // 0dcb: aload 4
      // 0dcd: ifnull 0e30
      // 0dd0: ifge 19ae
      // 0dd3: goto 0de3
      // 0dd6: ldc2_w -3698620107965046673
      // 0dd9: lload 2
      // 0dda: pop2
      // 0ddb: pop2
      // 0ddc: checkcast java/lang/MatchException
      // 0ddf: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0de2: athrow
      // 0de3: aload 1
      // 0de4: aload 4
      // 0de6: ifnull 0e7f
      // 0de9: goto 0df9
      // 0dec: ldc2_w -3698620107965046673
      // 0def: lload 2
      // 0df0: pop2
      // 0df1: pop2
      // 0df2: checkcast java/lang/MatchException
      // 0df5: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0df8: athrow
      // 0df9: ldc2_w -3698270661011409893
      // 0dfc: lload 2
      // 0dfd: pop2
      // 0dfe: pop2
      // 0dff: getfield org/rusherhack/client/impl/Ű.շ Lorg/rusherhack/core/setting/EnumSetting;
      // 0e02: ldc2_w -3694719197299661331
      // 0e05: lload 2
      // 0e06: pop2
      // 0e07: pop2
      // 0e08: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0e0b: checkcast org/rusherhack/client/impl/Enum_9831DC
      // 0e0e: ldc2_w -3698724788978882016
      // 0e11: lload 2
      // 0e12: pop2
      // 0e13: pop2
      // 0e14: getstatic org/rusherhack/client/impl/ҧ.GRIM3 Lorg/rusherhack/client/impl/ҧ;
      // 0e17: ldc2_w -3698307726433733736
      // 0e1a: lload 2
      // 0e1b: pop2
      // 0e1c: pop2
      // 0e1d: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 0e20: goto 0e30
      // 0e23: ldc2_w -3698620107965046673
      // 0e26: lload 2
      // 0e27: pop2
      // 0e28: pop2
      // 0e29: checkcast java/lang/MatchException
      // 0e2c: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0e2f: athrow
      // 0e30: ifeq 0e4e
      // 0e33: aload 0
      // 0e34: dconst_0
      // 0e35: ldc2_w -3680176181740004146
      // 0e38: lload 2
      // 0e39: pop2
      // 0e3a: pop2
      // 0e3b: invokevirtual org/rusherhack/client/api/events/player/EventMove.setY (D)V
      // 0e3e: goto 0e4e
      // 0e41: ldc2_w -3698620107965046673
      // 0e44: lload 2
      // 0e45: pop2
      // 0e46: pop2
      // 0e47: checkcast java/lang/MatchException
      // 0e4a: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0e4d: athrow
      // 0e4e: ldc2_w -3676894405825793020
      // 0e51: lload 2
      // 0e52: pop2
      // 0e53: pop2
      // 0e54: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0e57: ldc2_w -3695336275419351022
      // 0e5a: lload 2
      // 0e5b: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e60: aload 0
      // 0e61: ldc2_w -3685443322650594275
      // 0e64: lload 2
      // 0e65: pop2
      // 0e66: pop2
      // 0e67: invokevirtual org/rusherhack/client/api/events/player/EventMove.getX ()D
      // 0e6a: dconst_0
      // 0e6b: aload 0
      // 0e6c: ldc2_w -3700848943556490458
      // 0e6f: lload 2
      // 0e70: pop2
      // 0e71: pop2
      // 0e72: invokevirtual org/rusherhack/client/api/events/player/EventMove.getZ ()D
      // 0e75: ldc2_w -3698573833541973052
      // 0e78: lload 2
      // 0e79: invokedynamic X (Ljava/lang/Object;DDDJJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7e: aload 1
      // 0e7f: goto 19af
      // 0e82: aload 1
      // 0e83: ldc2_w -3700215252802774088
      // 0e86: lload 2
      // 0e87: pop2
      // 0e88: pop2
      // 0e89: getfield org/rusherhack/client/impl/Ű.ð Z
      // 0e8c: aload 4
      // 0e8e: ifnull 0ecf
      // 0e91: ifeq 19ae
      // 0e94: goto 0ea4
      // 0e97: ldc2_w -3698620107965046673
      // 0e9a: lload 2
      // 0e9b: pop2
      // 0e9c: pop2
      // 0e9d: checkcast java/lang/MatchException
      // 0ea0: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ea3: athrow
      // 0ea4: ldc2_w -3676894405825793020
      // 0ea7: lload 2
      // 0ea8: pop2
      // 0ea9: pop2
      // 0eaa: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ead: ldc2_w -3695336275419351022
      // 0eb0: lload 2
      // 0eb1: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb6: ldc2_w -3683112094177642780
      // 0eb9: lload 2
      // 0eba: invokedynamic X (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ebf: goto 0ecf
      // 0ec2: ldc2_w -3698620107965046673
      // 0ec5: lload 2
      // 0ec6: pop2
      // 0ec7: pop2
      // 0ec8: checkcast java/lang/MatchException
      // 0ecb: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ece: athrow
      // 0ecf: aload 4
      // 0ed1: ifnull 0f1b
      // 0ed4: ifne 19ae
      // 0ed7: goto 0ee7
      // 0eda: ldc2_w -3698620107965046673
      // 0edd: lload 2
      // 0ede: pop2
      // 0edf: pop2
      // 0ee0: checkcast java/lang/MatchException
      // 0ee3: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ee6: athrow
      // 0ee7: ldc2_w -3676894405825793020
      // 0eea: lload 2
      // 0eeb: pop2
      // 0eec: pop2
      // 0eed: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ef0: ldc2_w -3700718936483242577
      // 0ef3: lload 2
      // 0ef4: pop2
      // 0ef5: pop2
      // 0ef6: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 0ef9: ldc2_w -3688533277622666492
      // 0efc: lload 2
      // 0efd: pop2
      // 0efe: pop2
      // 0eff: getfield net/minecraft/class_315.field_1904 Lnet/minecraft/class_304;
      // 0f02: ldc2_w -3680008380092643735
      // 0f05: lload 2
      // 0f06: pop2
      // 0f07: pop2
      // 0f08: invokevirtual net/minecraft/class_304.method_1434 ()Z
      // 0f0b: goto 0f1b
      // 0f0e: ldc2_w -3698620107965046673
      // 0f11: lload 2
      // 0f12: pop2
      // 0f13: pop2
      // 0f14: checkcast java/lang/MatchException
      // 0f17: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0f1a: athrow
      // 0f1b: aload 4
      // 0f1d: ifnull 0f4e
      // 0f20: ifne 19ae
      // 0f23: goto 0f33
      // 0f26: ldc2_w -3698620107965046673
      // 0f29: lload 2
      // 0f2a: pop2
      // 0f2b: pop2
      // 0f2c: checkcast java/lang/MatchException
      // 0f2f: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0f32: athrow
      // 0f33: aload 5
      // 0f35: ldc2_w -3684441441734531133
      // 0f38: lload 2
      // 0f39: pop2
      // 0f3a: pop2
      // 0f3b: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.hasHorizontalInput ()Z
      // 0f3e: goto 0f4e
      // 0f41: ldc2_w -3698620107965046673
      // 0f44: lload 2
      // 0f45: pop2
      // 0f46: pop2
      // 0f47: checkcast java/lang/MatchException
      // 0f4a: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0f4d: athrow
      // 0f4e: ifne 0f62
      // 0f51: aload 1
      // 0f52: goto 19af
      // 0f55: ldc2_w -3698620107965046673
      // 0f58: lload 2
      // 0f59: pop2
      // 0f5a: pop2
      // 0f5b: checkcast java/lang/MatchException
      // 0f5e: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0f61: athrow
      // 0f62: ldc2_w -3676894405825793020
      // 0f65: lload 2
      // 0f66: pop2
      // 0f67: pop2
      // 0f68: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0f6b: ldc2_w -3695336275419351022
      // 0f6e: lload 2
      // 0f6f: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f74: ldc2_w -3681953990326826823
      // 0f77: lload 2
      // 0f78: invokedynamic X (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7d: f2d
      // 0f7e: ldc2_w -3682423215791304847
      // 0f81: lload 2
      // 0f82: pop2
      // 0f83: pop2
      // 0f84: invokestatic java/lang/Math.toRadians (D)D
      // 0f87: d2f
      // 0f88: fstore 8
      // 0f8a: aload 5
      // 0f8c: aload 1
      // 0f8d: dup_x1
      // 0f8e: ldc2_w -3682932817931206063
      // 0f91: lload 2
      // 0f92: pop2
      // 0f93: pop2
      // 0f94: getfield org/rusherhack/client/impl/Ű.ɧ Lorg/rusherhack/core/setting/NumberSetting;
      // 0f97: ldc2_w -3694719197299661331
      // 0f9a: lload 2
      // 0f9b: pop2
      // 0f9c: pop2
      // 0f9d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0fa0: checkcast java/lang/Double
      // 0fa3: ldc2_w -3693932899082571593
      // 0fa6: lload 2
      // 0fa7: pop2
      // 0fa8: pop2
      // 0fa9: invokevirtual java/lang/Double.doubleValue ()D
      // 0fac: ldc2_w -3689211220243512672
      // 0faf: lload 2
      // 0fb0: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;DJJ)D bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb5: dstore 9
      // 0fb7: fload 8
      // 0fb9: f2d
      // 0fba: ldc2_w -3693249146565055855
      // 0fbd: lload 2
      // 0fbe: pop2
      // 0fbf: pop2
      // 0fc0: invokestatic java/lang/Math.sin (D)D
      // 0fc3: dload 9
      // 0fc5: dmul
      // 0fc6: ldc2_w 20.0
      // 0fc9: ddiv
      // 0fca: dstore 11
      // 0fcc: fload 8
      // 0fce: f2d
      // 0fcf: ldc2_w -3695235507883258713
      // 0fd2: lload 2
      // 0fd3: pop2
      // 0fd4: pop2
      // 0fd5: invokestatic java/lang/Math.cos (D)D
      // 0fd8: dload 9
      // 0fda: dmul
      // 0fdb: ldc2_w 20.0
      // 0fde: ddiv
      // 0fdf: dstore 13
      // 0fe1: aload 1
      // 0fe2: aload 0
      // 0fe3: dup
      // 0fe4: ldc2_w -3693092192455002475
      // 0fe7: lload 2
      // 0fe8: pop2
      // 0fe9: pop2
      // 0fea: invokevirtual org/rusherhack/client/api/events/player/EventMove.getMotion ()Lnet/minecraft/class_243;
      // 0fed: dload 11
      // 0fef: dneg
      // 0ff0: dconst_0
      // 0ff1: dload 13
      // 0ff3: ldc2_w -3704587093153207477
      // 0ff6: lload 2
      // 0ff7: pop2
      // 0ff8: pop2
      // 0ff9: invokevirtual net/minecraft/class_243.method_1031 (DDD)Lnet/minecraft/class_243;
      // 0ffc: ldc2_w -3693560305363965461
      // 0fff: lload 2
      // 1000: pop2
      // 1001: pop2
      // 1002: checkcast net/minecraft/class_243
      // 1005: invokevirtual org/rusherhack/client/api/events/player/EventMove.setMotion (Lnet/minecraft/class_243;)V
      // 1008: ldc2_w -3676894405825793020
      // 100b: lload 2
      // 100c: pop2
      // 100d: pop2
      // 100e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1011: ldc2_w -3695336275419351022
      // 1014: lload 2
      // 1015: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101a: aload 0
      // 101b: ldc2_w -3693092192455002475
      // 101e: lload 2
      // 101f: pop2
      // 1020: pop2
      // 1021: invokevirtual org/rusherhack/client/api/events/player/EventMove.getMotion ()Lnet/minecraft/class_243;
      // 1024: ldc2_w -3697689718626788763
      // 1027: lload 2
      // 1028: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102d: goto 19af
      // 1030: ldc2_w -3676894405825793020
      // 1033: lload 2
      // 1034: pop2
      // 1035: pop2
      // 1036: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1039: ldc2_w -3695336275419351022
      // 103c: lload 2
      // 103d: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1042: ldc2_w -3681291481897020020
      // 1045: lload 2
      // 1046: invokedynamic X (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104b: aload 4
      // 104d: ifnull 10a3
      // 1050: ifne 1088
      // 1053: goto 1063
      // 1056: ldc2_w -3698620107965046673
      // 1059: lload 2
      // 105a: pop2
      // 105b: pop2
      // 105c: checkcast java/lang/MatchException
      // 105f: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1062: athrow
      // 1063: bipush 4
      // 1064: bipush 5
      // 1065: ixor
      // 1066: dup
      // 1067: dup
      // 1068: pop2
      // 1069: istore 6
      // 106b: aload 1
      // 106c: dup
      // 106d: ldc2_w -3682523439485104582
      // 1070: lload 2
      // 1071: pop2
      // 1072: pop2
      // 1073: getfield org/rusherhack/client/impl/Ű.Ğ Lorg/rusherhack/client/impl/ϔ;
      // 1076: bipush 5
      // 1077: bipush 2
      // 1078: ishr
      // 1079: dup
      // 107a: dup
      // 107b: pop2
      // 107c: ldc2_w -3684618034755966161
      // 107f: lload 2
      // 1080: invokedynamic X (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1085: goto 19af
      // 1088: ldc2_w -3676894405825793020
      // 108b: lload 2
      // 108c: pop2
      // 108d: pop2
      // 108e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1091: ldc2_w -3695336275419351022
      // 1094: lload 2
      // 1095: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109a: ldc2_w -3692036094791039871
      // 109d: lload 2
      // 109e: invokedynamic X (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a3: aload 4
      // 10a5: ifnull 1105
      // 10a8: ifeq 10e4
      // 10ab: goto 10bb
      // 10ae: ldc2_w -3698620107965046673
      // 10b1: lload 2
      // 10b2: pop2
      // 10b3: pop2
      // 10b4: checkcast java/lang/MatchException
      // 10b7: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 10ba: athrow
      // 10bb: aload 1
      // 10bc: ldc2_w -3682523439485104582
      // 10bf: lload 2
      // 10c0: pop2
      // 10c1: pop2
      // 10c2: getfield org/rusherhack/client/impl/Ű.Ğ Lorg/rusherhack/client/impl/ϔ;
      // 10c5: bipush 3
      // 10c6: bipush 5
      // 10c7: iand
      // 10c8: dup
      // 10c9: dup
      // 10ca: pop2
      // 10cb: ldc2_w -3684618034755966161
      // 10ce: lload 2
      // 10cf: invokedynamic X (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d4: goto 10e4
      // 10d7: ldc2_w -3698620107965046673
      // 10da: lload 2
      // 10db: pop2
      // 10dc: pop2
      // 10dd: checkcast java/lang/MatchException
      // 10e0: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 10e3: athrow
      // 10e4: aload 1
      // 10e5: ldc2_w -3687627745339309937
      // 10e8: lload 2
      // 10e9: pop2
      // 10ea: pop2
      // 10eb: getfield org/rusherhack/client/impl/Ű.ю Lorg/rusherhack/client/api/setting/BindSetting;
      // 10ee: ldc2_w -3694719197299661331
      // 10f1: lload 2
      // 10f2: pop2
      // 10f3: pop2
      // 10f4: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 10f7: checkcast org/rusherhack/core/bind/key/IKey
      // 10fa: ldc2_w -3699747912536449506
      // 10fd: lload 2
      // 10fe: pop2
      // 10ff: pop2
      // 1100: invokeinterface org/rusherhack/core/bind/key/IKey.isKeyDown ()Z 1
      // 1105: aload 4
      // 1107: ifnull 1187
      // 110a: ifeq 1168
      // 110d: goto 111d
      // 1110: ldc2_w -3698620107965046673
      // 1113: lload 2
      // 1114: pop2
      // 1115: pop2
      // 1116: checkcast java/lang/MatchException
      // 1119: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 111c: athrow
      // 111d: aload 1
      // 111e: aload 0
      // 111f: ldc2_w -3684552034280682656
      // 1122: lload 2
      // 1123: pop2
      // 1124: pop2
      // 1125: getstatic net/minecraft/class_243.field_1353 Lnet/minecraft/class_243;
      // 1128: ldc2_w -3693560305363965461
      // 112b: lload 2
      // 112c: pop2
      // 112d: pop2
      // 112e: checkcast net/minecraft/class_243
      // 1131: invokevirtual org/rusherhack/client/api/events/player/EventMove.setMotion (Lnet/minecraft/class_243;)V
      // 1134: ldc2_w -3676894405825793020
      // 1137: lload 2
      // 1138: pop2
      // 1139: pop2
      // 113a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 113d: ldc2_w -3695336275419351022
      // 1140: lload 2
      // 1141: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1146: ldc2_w -3684552034280682656
      // 1149: lload 2
      // 114a: pop2
      // 114b: pop2
      // 114c: getstatic net/minecraft/class_243.field_1353 Lnet/minecraft/class_243;
      // 114f: ldc2_w -3697689718626788763
      // 1152: lload 2
      // 1153: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1158: goto 19af
      // 115b: ldc2_w -3698620107965046673
      // 115e: lload 2
      // 115f: pop2
      // 1160: pop2
      // 1161: checkcast java/lang/MatchException
      // 1164: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1167: athrow
      // 1168: aload 1
      // 1169: ldc2_w -3694036985564460820
      // 116c: lload 2
      // 116d: pop2
      // 116e: pop2
      // 116f: getfield org/rusherhack/client/impl/Ű.Ƣ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1172: ldc2_w -3694719197299661331
      // 1175: lload 2
      // 1176: pop2
      // 1177: pop2
      // 1178: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 117b: checkcast java/lang/Boolean
      // 117e: ldc2_w -3704525052594319798
      // 1181: lload 2
      // 1182: pop2
      // 1183: pop2
      // 1184: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1187: aload 4
      // 1189: ifnull 11e8
      // 118c: ifeq 11b0
      // 118f: goto 119f
      // 1192: ldc2_w -3698620107965046673
      // 1195: lload 2
      // 1196: pop2
      // 1197: pop2
      // 1198: checkcast java/lang/MatchException
      // 119b: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 119e: athrow
      // 119f: aload 1
      // 11a0: goto 19af
      // 11a3: ldc2_w -3698620107965046673
      // 11a6: lload 2
      // 11a7: pop2
      // 11a8: pop2
      // 11a9: checkcast java/lang/MatchException
      // 11ac: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 11af: athrow
      // 11b0: aload 1
      // 11b1: dup
      // 11b2: ldc2_w -3682523439485104582
      // 11b5: lload 2
      // 11b6: pop2
      // 11b7: pop2
      // 11b8: getfield org/rusherhack/client/impl/Ű.Ğ Lorg/rusherhack/client/impl/ϔ;
      // 11bb: bipush 5
      // 11bc: bipush 2
      // 11bd: ishr
      // 11be: dup
      // 11bf: dup
      // 11c0: pop2
      // 11c1: ldc2_w -3684618034755966161
      // 11c4: lload 2
      // 11c5: invokedynamic X (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11ca: ldc2_w -3687123849048434866
      // 11cd: lload 2
      // 11ce: pop2
      // 11cf: pop2
      // 11d0: getfield org/rusherhack/client/impl/Ű.ʊ Lorg/rusherhack/core/setting/BooleanSetting;
      // 11d3: ldc2_w -3694719197299661331
      // 11d6: lload 2
      // 11d7: pop2
      // 11d8: pop2
      // 11d9: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 11dc: checkcast java/lang/Boolean
      // 11df: ldc2_w -3704525052594319798
      // 11e2: lload 2
      // 11e3: pop2
      // 11e4: pop2
      // 11e5: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 11e8: aload 4
      // 11ea: ifnull 1261
      // 11ed: ifeq 1256
      // 11f0: goto 1200
      // 11f3: ldc2_w -3698620107965046673
      // 11f6: lload 2
      // 11f7: pop2
      // 11f8: pop2
      // 11f9: checkcast java/lang/MatchException
      // 11fc: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 11ff: athrow
      // 1200: ldc2_w -3676894405825793020
      // 1203: lload 2
      // 1204: pop2
      // 1205: pop2
      // 1206: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1209: ldc2_w -3695336275419351022
      // 120c: lload 2
      // 120d: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1212: ldc2_w -3682310290275177989
      // 1215: lload 2
      // 1216: invokedynamic X (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121b: fconst_0
      // 121c: fcmpg
      // 121d: aload 4
      // 121f: ifnull 1261
      // 1222: goto 1232
      // 1225: ldc2_w -3698620107965046673
      // 1228: lload 2
      // 1229: pop2
      // 122a: pop2
      // 122b: checkcast java/lang/MatchException
      // 122e: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1231: athrow
      // 1232: ifge 1256
      // 1235: goto 1245
      // 1238: ldc2_w -3698620107965046673
      // 123b: lload 2
      // 123c: pop2
      // 123d: pop2
      // 123e: checkcast java/lang/MatchException
      // 1241: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1244: athrow
      // 1245: aload 1
      // 1246: goto 19af
      // 1249: ldc2_w -3698620107965046673
      // 124c: lload 2
      // 124d: pop2
      // 124e: pop2
      // 124f: checkcast java/lang/MatchException
      // 1252: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1255: athrow
      // 1256: aload 5
      // 1258: ldc2_w -3699533007575480491
      // 125b: lload 2
      // 125c: pop2
      // 125d: pop2
      // 125e: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.jumping ()Z
      // 1261: aload 4
      // 1263: ifnull 1307
      // 1266: ifne 12f3
      // 1269: goto 1279
      // 126c: ldc2_w -3698620107965046673
      // 126f: lload 2
      // 1270: pop2
      // 1271: pop2
      // 1272: checkcast java/lang/MatchException
      // 1275: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1278: athrow
      // 1279: aload 5
      // 127b: ldc2_w -3698666590359211635
      // 127e: lload 2
      // 127f: pop2
      // 1280: pop2
      // 1281: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.forward ()Z
      // 1284: aload 4
      // 1286: ifnull 130b
      // 1289: goto 1299
      // 128c: ldc2_w -3698620107965046673
      // 128f: lload 2
      // 1290: pop2
      // 1291: pop2
      // 1292: checkcast java/lang/MatchException
      // 1295: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1298: athrow
      // 1299: ifeq 130a
      // 129c: goto 12ac
      // 129f: ldc2_w -3698620107965046673
      // 12a2: lload 2
      // 12a3: pop2
      // 12a4: pop2
      // 12a5: checkcast java/lang/MatchException
      // 12a8: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 12ab: athrow
      // 12ac: aload 1
      // 12ad: ldc2_w -3687726888724215935
      // 12b0: lload 2
      // 12b1: pop2
      // 12b2: pop2
      // 12b3: getfield org/rusherhack/client/impl/Ű.ʱ Lorg/rusherhack/core/setting/BooleanSetting;
      // 12b6: ldc2_w -3694719197299661331
      // 12b9: lload 2
      // 12ba: pop2
      // 12bb: pop2
      // 12bc: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 12bf: checkcast java/lang/Boolean
      // 12c2: ldc2_w -3704525052594319798
      // 12c5: lload 2
      // 12c6: pop2
      // 12c7: pop2
      // 12c8: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 12cb: aload 4
      // 12cd: ifnull 130b
      // 12d0: goto 12e0
      // 12d3: ldc2_w -3698620107965046673
      // 12d6: lload 2
      // 12d7: pop2
      // 12d8: pop2
      // 12d9: checkcast java/lang/MatchException
      // 12dc: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 12df: athrow
      // 12e0: ifeq 130a
      // 12e3: goto 12f3
      // 12e6: ldc2_w -3698620107965046673
      // 12e9: lload 2
      // 12ea: pop2
      // 12eb: pop2
      // 12ec: checkcast java/lang/MatchException
      // 12ef: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 12f2: athrow
      // 12f3: bipush 1
      // 12f4: dup
      // 12f5: dup
      // 12f6: pop2
      // 12f7: goto 1307
      // 12fa: ldc2_w -3698620107965046673
      // 12fd: lload 2
      // 12fe: pop2
      // 12ff: pop2
      // 1300: checkcast java/lang/MatchException
      // 1303: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1306: athrow
      // 1307: goto 130e
      // 130a: bipush 0
      // 130b: bipush 1
      // 130c: dup
      // 130d: pop2
      // 130e: istore 8
      // 1310: iload 8
      // 1312: ifne 1326
      // 1315: aload 1
      // 1316: goto 19af
      // 1319: ldc2_w -3698620107965046673
      // 131c: lload 2
      // 131d: pop2
      // 131e: pop2
      // 131f: checkcast java/lang/MatchException
      // 1322: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1325: athrow
      // 1326: ldc2_w -3676894405825793020
      // 1329: lload 2
      // 132a: pop2
      // 132b: pop2
      // 132c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 132f: ldc2_w -3695336275419351022
      // 1332: lload 2
      // 1333: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1338: ldc2_w -3681953990326826823
      // 133b: lload 2
      // 133c: invokedynamic X (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1341: f2d
      // 1342: ldc2_w -3682423215791304847
      // 1345: lload 2
      // 1346: pop2
      // 1347: pop2
      // 1348: invokestatic java/lang/Math.toRadians (D)D
      // 134b: d2f
      // 134c: fstore 9
      // 134e: aload 5
      // 1350: aload 1
      // 1351: dup_x1
      // 1352: ldc2_w -3683807268057121747
      // 1355: lload 2
      // 1356: pop2
      // 1357: pop2
      // 1358: getfield org/rusherhack/client/impl/Ű.Ш Lorg/rusherhack/core/setting/NumberSetting;
      // 135b: ldc2_w -3694719197299661331
      // 135e: lload 2
      // 135f: pop2
      // 1360: pop2
      // 1361: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1364: checkcast java/lang/Double
      // 1367: ldc2_w -3693932899082571593
      // 136a: lload 2
      // 136b: pop2
      // 136c: pop2
      // 136d: invokevirtual java/lang/Double.doubleValue ()D
      // 1370: ldc2_w -3689211220243512672
      // 1373: lload 2
      // 1374: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;DJJ)D bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1379: dstore 10
      // 137b: fload 9
      // 137d: f2d
      // 137e: ldc2_w -3693249146565055855
      // 1381: lload 2
      // 1382: pop2
      // 1383: pop2
      // 1384: invokestatic java/lang/Math.sin (D)D
      // 1387: dload 10
      // 1389: dmul
      // 138a: ldc2_w 20.0
      // 138d: ddiv
      // 138e: dstore 12
      // 1390: fload 9
      // 1392: f2d
      // 1393: ldc2_w -3695235507883258713
      // 1396: lload 2
      // 1397: pop2
      // 1398: pop2
      // 1399: invokestatic java/lang/Math.cos (D)D
      // 139c: dload 10
      // 139e: dmul
      // 139f: ldc2_w 20.0
      // 13a2: ddiv
      // 13a3: dstore 14
      // 13a5: dconst_0
      // 13a6: dstore 16
      // 13a8: aload 1
      // 13a9: aload 0
      // 13aa: dup
      // 13ab: ldc2_w -3693092192455002475
      // 13ae: lload 2
      // 13af: pop2
      // 13b0: pop2
      // 13b1: invokevirtual org/rusherhack/client/api/events/player/EventMove.getMotion ()Lnet/minecraft/class_243;
      // 13b4: dload 12
      // 13b6: dneg
      // 13b7: dload 16
      // 13b9: dneg
      // 13ba: dload 14
      // 13bc: ldc2_w -3704587093153207477
      // 13bf: lload 2
      // 13c0: pop2
      // 13c1: pop2
      // 13c2: invokevirtual net/minecraft/class_243.method_1031 (DDD)Lnet/minecraft/class_243;
      // 13c5: ldc2_w -3693560305363965461
      // 13c8: lload 2
      // 13c9: pop2
      // 13ca: pop2
      // 13cb: checkcast net/minecraft/class_243
      // 13ce: invokevirtual org/rusherhack/client/api/events/player/EventMove.setMotion (Lnet/minecraft/class_243;)V
      // 13d1: aload 4
      // 13d3: ifnull 159e
      // 13d6: ldc2_w -3679915615292690300
      // 13d9: lload 2
      // 13da: pop2
      // 13db: pop2
      // 13dc: getfield org/rusherhack/client/impl/Ű.հ Lorg/rusherhack/core/setting/BooleanSetting;
      // 13df: ldc2_w -3694719197299661331
      // 13e2: lload 2
      // 13e3: pop2
      // 13e4: pop2
      // 13e5: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 13e8: checkcast java/lang/Boolean
      // 13eb: ldc2_w -3704525052594319798
      // 13ee: lload 2
      // 13ef: pop2
      // 13f0: pop2
      // 13f1: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 13f4: ifeq 1578
      // 13f7: goto 1407
      // 13fa: ldc2_w -3698620107965046673
      // 13fd: lload 2
      // 13fe: pop2
      // 13ff: pop2
      // 1400: checkcast java/lang/MatchException
      // 1403: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1406: athrow
      // 1407: aload 0
      // 1408: ldc2_w -3685443322650594275
      // 140b: lload 2
      // 140c: pop2
      // 140d: pop2
      // 140e: invokevirtual org/rusherhack/client/api/events/player/EventMove.getX ()D
      // 1411: ldc2_w 20.0
      // 1414: dmul
      // 1415: ldc2_w -3683597099679356290
      // 1418: lload 2
      // 1419: pop2
      // 141a: pop2
      // 141b: invokestatic java/lang/Math.abs (D)D
      // 141e: ldc2_w 3.6
      // 1421: dmul
      // 1422: aload 1
      // 1423: ldc2_w -3681351361990519945
      // 1426: lload 2
      // 1427: pop2
      // 1428: pop2
      // 1429: getfield org/rusherhack/client/impl/Ű.Ǫ Lorg/rusherhack/core/setting/NumberSetting;
      // 142c: ldc2_w -3694719197299661331
      // 142f: lload 2
      // 1430: pop2
      // 1431: pop2
      // 1432: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1435: checkcast java/lang/Double
      // 1438: ldc2_w -3693932899082571593
      // 143b: lload 2
      // 143c: pop2
      // 143d: pop2
      // 143e: invokevirtual java/lang/Double.doubleValue ()D
      // 1441: dcmpl
      // 1442: aload 4
      // 1444: ifnull 14cd
      // 1447: goto 1457
      // 144a: ldc2_w -3698620107965046673
      // 144d: lload 2
      // 144e: pop2
      // 144f: pop2
      // 1450: checkcast java/lang/MatchException
      // 1453: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1456: athrow
      // 1457: ifle 1492
      // 145a: goto 146a
      // 145d: ldc2_w -3698620107965046673
      // 1460: lload 2
      // 1461: pop2
      // 1462: pop2
      // 1463: checkcast java/lang/MatchException
      // 1466: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1469: athrow
      // 146a: aload 0
      // 146b: dup
      // 146c: ldc2_w -3685443322650594275
      // 146f: lload 2
      // 1470: pop2
      // 1471: pop2
      // 1472: invokevirtual org/rusherhack/client/api/events/player/EventMove.getX ()D
      // 1475: ldc2_w 0.9
      // 1478: dmul
      // 1479: ldc2_w -3681812916403575534
      // 147c: lload 2
      // 147d: pop2
      // 147e: pop2
      // 147f: invokevirtual org/rusherhack/client/api/events/player/EventMove.setX (D)V
      // 1482: goto 1492
      // 1485: ldc2_w -3698620107965046673
      // 1488: lload 2
      // 1489: pop2
      // 148a: pop2
      // 148b: checkcast java/lang/MatchException
      // 148e: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1491: athrow
      // 1492: aload 0
      // 1493: ldc2_w -3692865398591123226
      // 1496: lload 2
      // 1497: pop2
      // 1498: pop2
      // 1499: invokevirtual org/rusherhack/client/api/events/player/EventMove.getY ()D
      // 149c: ldc2_w 20.0
      // 149f: dmul
      // 14a0: ldc2_w -3683597099679356290
      // 14a3: lload 2
      // 14a4: pop2
      // 14a5: pop2
      // 14a6: invokestatic java/lang/Math.abs (D)D
      // 14a9: ldc2_w 3.6
      // 14ac: dmul
      // 14ad: aload 1
      // 14ae: ldc2_w -3681351361990519945
      // 14b1: lload 2
      // 14b2: pop2
      // 14b3: pop2
      // 14b4: getfield org/rusherhack/client/impl/Ű.Ǫ Lorg/rusherhack/core/setting/NumberSetting;
      // 14b7: ldc2_w -3694719197299661331
      // 14ba: lload 2
      // 14bb: pop2
      // 14bc: pop2
      // 14bd: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 14c0: checkcast java/lang/Double
      // 14c3: ldc2_w -3693932899082571593
      // 14c6: lload 2
      // 14c7: pop2
      // 14c8: pop2
      // 14c9: invokevirtual java/lang/Double.doubleValue ()D
      // 14cc: dcmpl
      // 14cd: aload 4
      // 14cf: ifnull 155d
      // 14d2: ifle 150d
      // 14d5: goto 14e5
      // 14d8: ldc2_w -3698620107965046673
      // 14db: lload 2
      // 14dc: pop2
      // 14dd: pop2
      // 14de: checkcast java/lang/MatchException
      // 14e1: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 14e4: athrow
      // 14e5: aload 0
      // 14e6: dup
      // 14e7: ldc2_w -3692865398591123226
      // 14ea: lload 2
      // 14eb: pop2
      // 14ec: pop2
      // 14ed: invokevirtual org/rusherhack/client/api/events/player/EventMove.getY ()D
      // 14f0: ldc2_w 0.9
      // 14f3: dmul
      // 14f4: ldc2_w -3680176181740004146
      // 14f7: lload 2
      // 14f8: pop2
      // 14f9: pop2
      // 14fa: invokevirtual org/rusherhack/client/api/events/player/EventMove.setY (D)V
      // 14fd: goto 150d
      // 1500: ldc2_w -3698620107965046673
      // 1503: lload 2
      // 1504: pop2
      // 1505: pop2
      // 1506: checkcast java/lang/MatchException
      // 1509: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 150c: athrow
      // 150d: aload 0
      // 150e: aload 4
      // 1510: ifnull 1561
      // 1513: ldc2_w -3700848943556490458
      // 1516: lload 2
      // 1517: pop2
      // 1518: pop2
      // 1519: invokevirtual org/rusherhack/client/api/events/player/EventMove.getZ ()D
      // 151c: ldc2_w 20.0
      // 151f: dmul
      // 1520: ldc2_w -3683597099679356290
      // 1523: lload 2
      // 1524: pop2
      // 1525: pop2
      // 1526: invokestatic java/lang/Math.abs (D)D
      // 1529: ldc2_w 3.6
      // 152c: dmul
      // 152d: aload 1
      // 152e: ldc2_w -3681351361990519945
      // 1531: lload 2
      // 1532: pop2
      // 1533: pop2
      // 1534: getfield org/rusherhack/client/impl/Ű.Ǫ Lorg/rusherhack/core/setting/NumberSetting;
      // 1537: ldc2_w -3694719197299661331
      // 153a: lload 2
      // 153b: pop2
      // 153c: pop2
      // 153d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1540: checkcast java/lang/Double
      // 1543: ldc2_w -3693932899082571593
      // 1546: lload 2
      // 1547: pop2
      // 1548: pop2
      // 1549: invokevirtual java/lang/Double.doubleValue ()D
      // 154c: dcmpl
      // 154d: goto 155d
      // 1550: ldc2_w -3698620107965046673
      // 1553: lload 2
      // 1554: pop2
      // 1555: pop2
      // 1556: checkcast java/lang/MatchException
      // 1559: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 155c: athrow
      // 155d: ifle 1578
      // 1560: aload 0
      // 1561: dup
      // 1562: ldc2_w -3700848943556490458
      // 1565: lload 2
      // 1566: pop2
      // 1567: pop2
      // 1568: invokevirtual org/rusherhack/client/api/events/player/EventMove.getZ ()D
      // 156b: ldc2_w 0.9
      // 156e: dmul
      // 156f: ldc2_w -3685271529836792234
      // 1572: lload 2
      // 1573: pop2
      // 1574: pop2
      // 1575: invokevirtual org/rusherhack/client/api/events/player/EventMove.setZ (D)V
      // 1578: ldc2_w -3676894405825793020
      // 157b: lload 2
      // 157c: pop2
      // 157d: pop2
      // 157e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1581: ldc2_w -3695336275419351022
      // 1584: lload 2
      // 1585: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158a: aload 0
      // 158b: ldc2_w -3693092192455002475
      // 158e: lload 2
      // 158f: pop2
      // 1590: pop2
      // 1591: invokevirtual org/rusherhack/client/api/events/player/EventMove.getMotion ()Lnet/minecraft/class_243;
      // 1594: ldc2_w -3697689718626788763
      // 1597: lload 2
      // 1598: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159d: aload 1
      // 159e: goto 19af
      // 15a1: bipush 0
      // 15a2: bipush 1
      // 15a3: dup
      // 15a4: pop2
      // 15a5: istore 6
      // 15a7: aload 1
      // 15a8: aload 4
      // 15aa: ifnull 1633
      // 15ad: ldc2_w -3693125477654796537
      // 15b0: lload 2
      // 15b1: pop2
      // 15b2: pop2
      // 15b3: getfield org/rusherhack/client/impl/Ű.Ʃ I
      // 15b6: ifle 15da
      // 15b9: goto 15c9
      // 15bc: ldc2_w -3698620107965046673
      // 15bf: lload 2
      // 15c0: pop2
      // 15c1: pop2
      // 15c2: checkcast java/lang/MatchException
      // 15c5: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 15c8: athrow
      // 15c9: aload 1
      // 15ca: goto 19af
      // 15cd: ldc2_w -3698620107965046673
      // 15d0: lload 2
      // 15d1: pop2
      // 15d2: pop2
      // 15d3: checkcast java/lang/MatchException
      // 15d6: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 15d9: athrow
      // 15da: ldc2_w -3676894405825793020
      // 15dd: lload 2
      // 15de: pop2
      // 15df: pop2
      // 15e0: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 15e3: ldc2_w -3695336275419351022
      // 15e6: lload 2
      // 15e7: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15ec: ldc2_w -3682172896705338355
      // 15ef: lload 2
      // 15f0: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f5: new net/minecraft/class_2848
      // 15f8: dup
      // 15f9: ldc2_w -3676894405825793020
      // 15fc: lload 2
      // 15fd: pop2
      // 15fe: pop2
      // 15ff: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1602: ldc2_w -3695336275419351022
      // 1605: lload 2
      // 1606: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160b: ldc2_w -3699233475484890875
      // 160e: lload 2
      // 160f: pop2
      // 1610: pop2
      // 1611: getstatic net/minecraft/class_2848$class_2849.field_12982 Lnet/minecraft/class_2848$class_2849;
      // 1614: invokespecial net/minecraft/class_2848.<init> (Lnet/minecraft/class_1297;Lnet/minecraft/class_2848$class_2849;)V
      // 1617: ldc2_w -3693380445634412686
      // 161a: lload 2
      // 161b: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1620: aload 1
      // 1621: ldc2_w -3700581990147471821
      // 1624: lload 2
      // 1625: pop2
      // 1626: pop2
      // 1627: getfield org/rusherhack/client/impl/Ű.ȩ Lorg/rusherhack/core/setting/NumberSetting;
      // 162a: ldc2_w -3694719197299661331
      // 162d: lload 2
      // 162e: pop2
      // 162f: pop2
      // 1630: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1633: checkcast java/lang/Double
      // 1636: ldc2_w -3693932899082571593
      // 1639: lload 2
      // 163a: pop2
      // 163b: pop2
      // 163c: invokevirtual java/lang/Double.doubleValue ()D
      // 163f: dstore 8
      // 1641: aload 1
      // 1642: aload 7
      // 1644: ldc2_w -3692966901603111763
      // 1647: lload 2
      // 1648: pop2
      // 1649: pop2
      // 164a: getfield net/minecraft/class_243.field_1352 D
      // 164d: aload 7
      // 164f: ldc2_w -3692966901603111763
      // 1652: lload 2
      // 1653: pop2
      // 1654: pop2
      // 1655: getfield net/minecraft/class_243.field_1352 D
      // 1658: dmul
      // 1659: aload 7
      // 165b: ldc2_w -3701794477040006855
      // 165e: lload 2
      // 165f: pop2
      // 1660: pop2
      // 1661: getfield net/minecraft/class_243.field_1350 D
      // 1664: aload 7
      // 1666: ldc2_w -3701794477040006855
      // 1669: lload 2
      // 166a: pop2
      // 166b: pop2
      // 166c: getfield net/minecraft/class_243.field_1350 D
      // 166f: dmul
      // 1670: dadd
      // 1671: ldc2_w -3696730273227667739
      // 1674: lload 2
      // 1675: pop2
      // 1676: pop2
      // 1677: invokestatic java/lang/Math.sqrt (D)D
      // 167a: dstore 10
      // 167c: aload 4
      // 167e: ifnull 1789
      // 1681: ldc2_w -3701403938226855726
      // 1684: lload 2
      // 1685: pop2
      // 1686: pop2
      // 1687: getfield org/rusherhack/client/impl/Ű.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 168a: ldc2_w -3694719197299661331
      // 168d: lload 2
      // 168e: pop2
      // 168f: pop2
      // 1690: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1693: checkcast org/rusherhack/client/impl/Enum_99D23D
      // 1696: ldc2_w -3687386086909040613
      // 1699: lload 2
      // 169a: pop2
      // 169b: pop2
      // 169c: getfield org/rusherhack/client/impl/ǖ.acceleration Lorg/rusherhack/core/setting/BooleanSetting;
      // 169f: ldc2_w -3694719197299661331
      // 16a2: lload 2
      // 16a3: pop2
      // 16a4: pop2
      // 16a5: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 16a8: checkcast java/lang/Boolean
      // 16ab: ldc2_w -3704525052594319798
      // 16ae: lload 2
      // 16af: pop2
      // 16b0: pop2
      // 16b1: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 16b4: ifeq 1788
      // 16b7: goto 16c7
      // 16ba: ldc2_w -3698620107965046673
      // 16bd: lload 2
      // 16be: pop2
      // 16bf: pop2
      // 16c0: checkcast java/lang/MatchException
      // 16c3: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 16c6: athrow
      // 16c7: ldc2_w -3676894405825793020
      // 16ca: lload 2
      // 16cb: pop2
      // 16cc: pop2
      // 16cd: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 16d0: ldc2_w -3695336275419351022
      // 16d3: lload 2
      // 16d4: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d9: ldc2_w -3692036094791039871
      // 16dc: lload 2
      // 16dd: invokedynamic X (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e2: aload 4
      // 16e4: ifnull 1744
      // 16e7: goto 16f7
      // 16ea: ldc2_w -3698620107965046673
      // 16ed: lload 2
      // 16ee: pop2
      // 16ef: pop2
      // 16f0: checkcast java/lang/MatchException
      // 16f3: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 16f6: athrow
      // 16f7: ifeq 1788
      // 16fa: goto 170a
      // 16fd: ldc2_w -3698620107965046673
      // 1700: lload 2
      // 1701: pop2
      // 1702: pop2
      // 1703: checkcast java/lang/MatchException
      // 1706: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1709: athrow
      // 170a: dload 8
      // 170c: aload 4
      // 170e: ifnull 1796
      // 1711: goto 1721
      // 1714: ldc2_w -3698620107965046673
      // 1717: lload 2
      // 1718: pop2
      // 1719: pop2
      // 171a: checkcast java/lang/MatchException
      // 171d: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1720: athrow
      // 1721: ldc2_w -3693665932099427471
      // 1724: lload 2
      // 1725: pop2
      // 1726: pop2
      // 1727: getstatic org/rusherhack/client/impl/ʟ.Ň Lorg/rusherhack/client/impl/ʟ;
      // 172a: ldc2_w -3687289347768789265
      // 172d: lload 2
      // 172e: invokedynamic X (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1733: dcmpg
      // 1734: goto 1744
      // 1737: ldc2_w -3698620107965046673
      // 173a: lload 2
      // 173b: pop2
      // 173c: pop2
      // 173d: checkcast java/lang/MatchException
      // 1740: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1743: athrow
      // 1744: ifge 1788
      // 1747: dload 10
      // 1749: aload 4
      // 174b: ifnull 1796
      // 174e: goto 175e
      // 1751: ldc2_w -3698620107965046673
      // 1754: lload 2
      // 1755: pop2
      // 1756: pop2
      // 1757: checkcast java/lang/MatchException
      // 175a: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 175d: athrow
      // 175e: ldc2_w -3693665932099427471
      // 1761: lload 2
      // 1762: pop2
      // 1763: pop2
      // 1764: getstatic org/rusherhack/client/impl/ʟ.Ň Lorg/rusherhack/client/impl/ʟ;
      // 1767: ldc2_w -3687289347768789265
      // 176a: lload 2
      // 176b: invokedynamic X (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1770: dcmpg
      // 1771: ifge 1788
      // 1774: goto 1784
      // 1777: ldc2_w -3698620107965046673
      // 177a: lload 2
      // 177b: pop2
      // 177c: pop2
      // 177d: checkcast java/lang/MatchException
      // 1780: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1783: athrow
      // 1784: dload 10
      // 1786: dstore 8
      // 1788: aload 1
      // 1789: aload 5
      // 178b: dload 8
      // 178d: ldc2_w -3689211220243512672
      // 1790: lload 2
      // 1791: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;DJJ)D bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1796: ldc2_w -3696491653257373735
      // 1799: lload 2
      // 179a: pop2
      // 179b: pop2
      // 179c: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getDirectionalSpeed (D)[D
      // 179f: dup
      // 17a0: astore 12
      // 17a2: aload 5
      // 17a4: ldc2_w -3695761112998598904
      // 17a7: lload 2
      // 17a8: pop2
      // 17a9: pop2
      // 17aa: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.sneaking ()Z
      // 17ad: istore 13
      // 17af: aload 12
      // 17b1: bipush 3
      // 17b2: bipush 4
      // 17b3: iand
      // 17b4: bipush 1
      // 17b5: dup
      // 17b6: pop2
      // 17b7: daload
      // 17b8: dstore 14
      // 17ba: dconst_0
      // 17bb: dstore 16
      // 17bd: bipush 4
      // 17be: bipush 5
      // 17bf: ixor
      // 17c0: dup
      // 17c1: dup
      // 17c2: pop2
      // 17c3: daload
      // 17c4: dstore 8
      // 17c6: iload 13
      // 17c8: aload 4
      // 17ca: ifnull 1819
      // 17cd: ifeq 17e5
      // 17d0: goto 17e0
      // 17d3: ldc2_w -3698620107965046673
      // 17d6: lload 2
      // 17d7: pop2
      // 17d8: pop2
      // 17d9: checkcast java/lang/MatchException
      // 17dc: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 17df: athrow
      // 17e0: ldc2_w -1.0
      // 17e3: dstore 16
      // 17e5: aload 1
      // 17e6: aload 4
      // 17e8: ifnull 18fe
      // 17eb: ldc2_w -3691777086380781254
      // 17ee: lload 2
      // 17ef: pop2
      // 17f0: pop2
      // 17f1: getfield org/rusherhack/client/impl/Ű.С Lorg/rusherhack/core/setting/BooleanSetting;
      // 17f4: ldc2_w -3694719197299661331
      // 17f7: lload 2
      // 17f8: pop2
      // 17f9: pop2
      // 17fa: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 17fd: checkcast java/lang/Boolean
      // 1800: ldc2_w -3704525052594319798
      // 1803: lload 2
      // 1804: pop2
      // 1805: pop2
      // 1806: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1809: goto 1819
      // 180c: ldc2_w -3698620107965046673
      // 180f: lload 2
      // 1810: pop2
      // 1811: pop2
      // 1812: checkcast java/lang/MatchException
      // 1815: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1818: athrow
      // 1819: ifeq 18fd
      // 181c: aload 5
      // 181e: ldc2_w -3684441441734531133
      // 1821: lload 2
      // 1822: pop2
      // 1823: pop2
      // 1824: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.hasHorizontalInput ()Z
      // 1827: aload 4
      // 1829: ifnull 1884
      // 182c: goto 183c
      // 182f: ldc2_w -3698620107965046673
      // 1832: lload 2
      // 1833: pop2
      // 1834: pop2
      // 1835: checkcast java/lang/MatchException
      // 1838: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 183b: athrow
      // 183c: ifne 18fd
      // 183f: goto 184f
      // 1842: ldc2_w -3698620107965046673
      // 1845: lload 2
      // 1846: pop2
      // 1847: pop2
      // 1848: checkcast java/lang/MatchException
      // 184b: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 184e: athrow
      // 184f: aload 1
      // 1850: dup
      // 1851: dup
      // 1852: ldc2_w -3704768531180965755
      // 1855: lload 2
      // 1856: pop2
      // 1857: pop2
      // 1858: getfield org/rusherhack/client/impl/Ű.ö I
      // 185b: bipush 4
      // 185c: bipush 5
      // 185d: ixor
      // 185e: dup
      // 185f: dup
      // 1860: pop2
      // 1861: iadd
      // 1862: ldc2_w -3704768531180965755
      // 1865: lload 2
      // 1866: pop2
      // 1867: pop2
      // 1868: putfield org/rusherhack/client/impl/Ű.ö I
      // 186b: ldc2_w -3704768531180965755
      // 186e: lload 2
      // 186f: pop2
      // 1870: pop2
      // 1871: getfield org/rusherhack/client/impl/Ű.ö I
      // 1874: goto 1884
      // 1877: ldc2_w -3698620107965046673
      // 187a: lload 2
      // 187b: pop2
      // 187c: pop2
      // 187d: checkcast java/lang/MatchException
      // 1880: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1883: athrow
      // 1884: sipush 22345
      // 1887: ldc2_w 6942442184075925529
      // 188a: lload 2
      // 188b: lxor
      // 188c: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1891: bipush 1
      // 1892: dup
      // 1893: pop2
      // 1894: if_icmple 190d
      // 1897: dload 14
      // 1899: new java/util/Random
      // 189c: dup
      // 189d: invokespecial java/util/Random.<init> ()V
      // 18a0: ldc2_w -3680388949160661486
      // 18a3: lload 2
      // 18a4: pop2
      // 18a5: pop2
      // 18a6: invokevirtual java/util/Random.nextDouble ()D
      // 18a9: ldc2_w 3.0
      // 18ac: ddiv
      // 18ad: dadd
      // 18ae: dup2
      // 18af: dstore 14
      // 18b1: new java/util/Random
      // 18b4: dup
      // 18b5: invokespecial java/util/Random.<init> ()V
      // 18b8: ldc2_w -3680388949160661486
      // 18bb: lload 2
      // 18bc: pop2
      // 18bd: pop2
      // 18be: invokevirtual java/util/Random.nextDouble ()D
      // 18c1: ldc2_w 3.0
      // 18c4: ddiv
      // 18c5: dsub
      // 18c6: dstore 14
      // 18c8: dload 8
      // 18ca: new java/util/Random
      // 18cd: dup
      // 18ce: invokespecial java/util/Random.<init> ()V
      // 18d1: ldc2_w -3680388949160661486
      // 18d4: lload 2
      // 18d5: pop2
      // 18d6: pop2
      // 18d7: invokevirtual java/util/Random.nextDouble ()D
      // 18da: ldc2_w 3.0
      // 18dd: ddiv
      // 18de: dadd
      // 18df: dup2
      // 18e0: dstore 8
      // 18e2: new java/util/Random
      // 18e5: dup
      // 18e6: invokespecial java/util/Random.<init> ()V
      // 18e9: ldc2_w -3680388949160661486
      // 18ec: lload 2
      // 18ed: pop2
      // 18ee: pop2
      // 18ef: invokevirtual java/util/Random.nextDouble ()D
      // 18f2: ldc2_w 3.0
      // 18f5: ddiv
      // 18f6: dsub
      // 18f7: dstore 8
      // 18f9: aload 0
      // 18fa: goto 190e
      // 18fd: aload 1
      // 18fe: bipush 3
      // 18ff: bipush 2
      // 1900: ishr
      // 1901: bipush 1
      // 1902: dup
      // 1903: pop2
      // 1904: ldc2_w -3704768531180965755
      // 1907: lload 2
      // 1908: pop2
      // 1909: pop2
      // 190a: putfield org/rusherhack/client/impl/Ű.ö I
      // 190d: aload 0
      // 190e: dload 14
      // 1910: dload 16
      // 1912: dload 8
      // 1914: ldc2_w -3676812450357382373
      // 1917: lload 2
      // 1918: pop2
      // 1919: pop2
      // 191a: invokevirtual org/rusherhack/client/api/events/player/EventMove.setMotion (DDD)V
      // 191d: ldc2_w -3676894405825793020
      // 1920: lload 2
      // 1921: pop2
      // 1922: pop2
      // 1923: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1926: ldc2_w -3695336275419351022
      // 1929: lload 2
      // 192a: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192f: aload 0
      // 1930: ldc2_w -3693092192455002475
      // 1933: lload 2
      // 1934: pop2
      // 1935: pop2
      // 1936: invokevirtual org/rusherhack/client/api/events/player/EventMove.getMotion ()Lnet/minecraft/class_243;
      // 1939: ldc2_w -3697689718626788763
      // 193c: lload 2
      // 193d: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1942: aload 1
      // 1943: goto 19af
      // 1946: ldc2_w -3676894405825793020
      // 1949: lload 2
      // 194a: pop2
      // 194b: pop2
      // 194c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 194f: ldc2_w -3695336275419351022
      // 1952: lload 2
      // 1953: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1958: ldc2_w -3681291481897020020
      // 195b: lload 2
      // 195c: invokedynamic X (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1961: aload 4
      // 1963: ifnull 198c
      // 1966: ifne 19ae
      // 1969: goto 1979
      // 196c: ldc2_w -3698620107965046673
      // 196f: lload 2
      // 1970: pop2
      // 1971: pop2
      // 1972: checkcast java/lang/MatchException
      // 1975: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1978: athrow
      // 1979: bipush 2
      // 197a: bipush 3
      // 197b: ixor
      // 197c: goto 198c
      // 197f: ldc2_w -3698620107965046673
      // 1982: lload 2
      // 1983: pop2
      // 1984: pop2
      // 1985: checkcast java/lang/MatchException
      // 1988: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 198b: athrow
      // 198c: aload 1
      // 198d: dup_x1
      // 198e: bipush 3
      // 198f: bipush 2
      // 1990: ishr
      // 1991: bipush 1
      // 1992: dup
      // 1993: pop2
      // 1994: ldc2_w -3705192645468125867
      // 1997: lload 2
      // 1998: pop2
      // 1999: pop2
      // 199a: putfield org/rusherhack/client/impl/Ű.Ё I
      // 199d: bipush 1
      // 199e: dup
      // 199f: pop2
      // 19a0: istore 6
      // 19a2: goto 19af
      // 19a5: goto 05c5
      // 19a8: bipush 1
      // 19a9: dup
      // 19aa: dup
      // 19ab: pop2
      // 19ac: istore 6
      // 19ae: aload 1
      // 19af: iload 6
      // 19b1: ldc2_w -3700494138129345402
      // 19b4: lload 2
      // 19b5: pop2
      // 19b6: pop2
      // 19b7: putfield org/rusherhack/client/impl/Ű.Ȏ Z
      // 19ba: return
   }

   private boolean Ґ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_C7F15E.a J
      // 003: ldc2_w 22903238139308
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -2724043323326241390
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 3
      // 012: aload 0
      // 013: astore 4
      // 015: aload 4
      // 017: ldc2_w -2715318915120751494
      // 01a: lload 1
      // 01b: pop2
      // 01c: pop2
      // 01d: getfield org/rusherhack/client/impl/Module_C7F15E.ǩ Lorg/rusherhack/core/setting/BooleanSetting;
      // 020: ldc2_w -2725079493715217542
      // 023: lload 1
      // 024: pop2
      // 025: pop2
      // 026: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 029: checkcast java/lang/Boolean
      // 02c: ldc2_w -2737686355284813603
      // 02f: lload 1
      // 030: pop2
      // 031: pop2
      // 032: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 035: aload 3
      // 036: ifnull 0a2
      // 039: ifeq 08e
      // 03c: goto 04c
      // 03f: ldc2_w -2721029251550382344
      // 042: lload 1
      // 043: pop2
      // 044: pop2
      // 045: checkcast java/lang/MatchException
      // 048: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 04b: athrow
      // 04c: ldc2_w -2707183648852548973
      // 04f: lload 1
      // 050: pop2
      // 051: pop2
      // 052: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 055: ldc2_w -2728990161466052987
      // 058: lload 1
      // 059: pop2
      // 05a: pop2
      // 05b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 05e: aload 3
      // 05f: ifnull 0b5
      // 062: goto 072
      // 065: ldc2_w -2721029251550382344
      // 068: lload 1
      // 069: pop2
      // 06a: pop2
      // 06b: checkcast java/lang/MatchException
      // 06e: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 071: athrow
      // 072: ldc2_w -2702645543152172261
      // 075: lload 1
      // 076: pop2
      // 077: pop2
      // 078: invokevirtual net/minecraft/class_1309.method_6128 ()Z
      // 07b: ifne 0a3
      // 07e: goto 08e
      // 081: ldc2_w -2721029251550382344
      // 084: lload 1
      // 085: pop2
      // 086: pop2
      // 087: checkcast java/lang/MatchException
      // 08a: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 08d: athrow
      // 08e: bipush 0
      // 08f: bipush 1
      // 090: dup
      // 091: pop2
      // 092: goto 0a2
      // 095: ldc2_w -2721029251550382344
      // 098: lload 1
      // 099: pop2
      // 09a: pop2
      // 09b: checkcast java/lang/MatchException
      // 09e: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a1: athrow
      // 0a2: ireturn
      // 0a3: ldc2_w -2707183648852548973
      // 0a6: lload 1
      // 0a7: pop2
      // 0a8: pop2
      // 0a9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ac: ldc2_w -2728990161466052987
      // 0af: lload 1
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0b5: ldc2_w -2702420837082752336
      // 0b8: lload 1
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: invokevirtual net/minecraft/class_1297.method_18798 ()Lnet/minecraft/class_243;
      // 0be: astore 0
      // 0bf: aload 4
      // 0c1: aload 0
      // 0c2: ldc2_w -2726690984192640454
      // 0c5: lload 1
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: getfield net/minecraft/class_243.field_1352 D
      // 0cb: aload 0
      // 0cc: ldc2_w -2726690984192640454
      // 0cf: lload 1
      // 0d0: pop2
      // 0d1: pop2
      // 0d2: getfield net/minecraft/class_243.field_1352 D
      // 0d5: dmul
      // 0d6: aload 0
      // 0d7: ldc2_w -2722497041811693650
      // 0da: lload 1
      // 0db: pop2
      // 0dc: pop2
      // 0dd: getfield net/minecraft/class_243.field_1350 D
      // 0e0: aload 0
      // 0e1: ldc2_w -2722497041811693650
      // 0e4: lload 1
      // 0e5: pop2
      // 0e6: pop2
      // 0e7: getfield net/minecraft/class_243.field_1350 D
      // 0ea: dmul
      // 0eb: dadd
      // 0ec: ldc2_w -2727569819685547918
      // 0ef: lload 1
      // 0f0: pop2
      // 0f1: pop2
      // 0f2: invokestatic java/lang/Math.sqrt (D)D
      // 0f5: ldc2_w 20.0
      // 0f8: dmul
      // 0f9: pop2
      // 0fa: bipush 3
      // 0fb: bipush 5
      // 0fc: iand
      // 0fd: dup
      // 0fe: dup
      // 0ff: pop2
      // 100: ldc2_w -2702959121295704170
      // 103: lload 1
      // 104: pop2
      // 105: pop2
      // 106: invokevirtual org/rusherhack/client/impl/Module_C7F15E.Љ (Z)D
      // 109: dconst_1
      // 10a: dcmpg
      // 10b: aload 3
      // 10c: ifnull 13a
      // 10f: ifge 136
      // 112: goto 122
      // 115: ldc2_w -2721029251550382344
      // 118: lload 1
      // 119: pop2
      // 11a: pop2
      // 11b: checkcast java/lang/MatchException
      // 11e: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 121: athrow
      // 122: bipush 2
      // 123: bipush 3
      // 124: ixor
      // 125: dup
      // 126: dup
      // 127: pop2
      // 128: ireturn
      // 129: ldc2_w -2721029251550382344
      // 12c: lload 1
      // 12d: pop2
      // 12e: pop2
      // 12f: checkcast java/lang/MatchException
      // 132: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 135: athrow
      // 136: bipush 0
      // 137: bipush 1
      // 138: dup
      // 139: pop2
      // 13a: ireturn
   }

   @Subscribe
   private void ϼ(EventInputTick param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_C7F15E.a J
      // 003: ldc2_w 132725470898530
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w -1226055083825213092
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 014: ldc2_w -1251918565600012707
      // 017: lload 2
      // 018: pop2
      // 019: pop2
      // 01a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01d: ldc2_w -1229832848910607797
      // 020: lload 2
      // 021: pop2
      // 022: pop2
      // 023: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 026: ldc2_w -1247450571493115947
      // 029: lload 2
      // 02a: pop2
      // 02b: pop2
      // 02c: invokevirtual net/minecraft/class_1309.method_6128 ()Z
      // 02f: istore 0
      // 030: astore 4
      // 032: aload 5
      // 034: ldc2_w -1227021935778364789
      // 037: lload 2
      // 038: pop2
      // 039: pop2
      // 03a: getfield org/rusherhack/client/impl/Module_C7F15E.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 03d: ldc2_w -1233706191311140940
      // 040: lload 2
      // 041: pop2
      // 042: pop2
      // 043: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 046: checkcast org/rusherhack/client/impl/Enum_99D23D
      // 049: ldc2_w -1224993205180506458
      // 04c: lload 2
      // 04d: pop2
      // 04e: pop2
      // 04f: getstatic org/rusherhack/client/impl/Enum_99D23D.BOUNCE Lorg/rusherhack/client/impl/Enum_99D23D;
      // 052: ldc2_w -1254399145142597014
      // 055: lload 2
      // 056: pop2
      // 057: pop2
      // 058: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 05b: aload 4
      // 05d: ifnull 241
      // 060: ifeq 218
      // 063: goto 073
      // 066: ldc2_w -1228750226359041482
      // 069: lload 2
      // 06a: pop2
      // 06b: pop2
      // 06c: checkcast java/lang/MatchException
      // 06f: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 072: athrow
      // 073: aload 5
      // 075: ldc2_w -1254652272493782307
      // 078: lload 2
      // 079: pop2
      // 07a: pop2
      // 07b: getfield org/rusherhack/client/impl/Module_C7F15E.ò Lorg/rusherhack/core/setting/BooleanSetting;
      // 07e: ldc2_w -1233706191311140940
      // 081: lload 2
      // 082: pop2
      // 083: pop2
      // 084: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 087: checkcast java/lang/Boolean
      // 08a: ldc2_w -1238590357432390637
      // 08d: lload 2
      // 08e: pop2
      // 08f: pop2
      // 090: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 093: aload 4
      // 095: ifnull 0ff
      // 098: goto 0a8
      // 09b: ldc2_w -1228750226359041482
      // 09e: lload 2
      // 09f: pop2
      // 0a0: pop2
      // 0a1: checkcast java/lang/MatchException
      // 0a4: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a7: athrow
      // 0a8: ifeq 0e4
      // 0ab: goto 0bb
      // 0ae: ldc2_w -1228750226359041482
      // 0b1: lload 2
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: checkcast java/lang/MatchException
      // 0b7: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ba: athrow
      // 0bb: iload 0
      // 0bc: aload 4
      // 0be: ifnull 0ff
      // 0c1: goto 0d1
      // 0c4: ldc2_w -1228750226359041482
      // 0c7: lload 2
      // 0c8: pop2
      // 0c9: pop2
      // 0ca: checkcast java/lang/MatchException
      // 0cd: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d0: athrow
      // 0d1: ifne 117
      // 0d4: goto 0e4
      // 0d7: ldc2_w -1228750226359041482
      // 0da: lload 2
      // 0db: pop2
      // 0dc: pop2
      // 0dd: checkcast java/lang/MatchException
      // 0e0: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0e3: athrow
      // 0e4: aload 5
      // 0e6: ldc2_w -1252369865674337508
      // 0e9: lload 2
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: getfield org/rusherhack/client/impl/Module_C7F15E.Ò Z
      // 0ef: goto 0ff
      // 0f2: ldc2_w -1228750226359041482
      // 0f5: lload 2
      // 0f6: pop2
      // 0f7: pop2
      // 0f8: checkcast java/lang/MatchException
      // 0fb: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0fe: athrow
      // 0ff: aload 4
      // 101: ifnull 198
      // 104: ifeq 178
      // 107: goto 117
      // 10a: ldc2_w -1228750226359041482
      // 10d: lload 2
      // 10e: pop2
      // 10f: pop2
      // 110: checkcast java/lang/MatchException
      // 113: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 116: athrow
      // 117: ldc2_w -1251918565600012707
      // 11a: lload 2
      // 11b: pop2
      // 11c: pop2
      // 11d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 120: ldc2_w -1229832848910607797
      // 123: lload 2
      // 124: pop2
      // 125: pop2
      // 126: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 129: checkcast org/rusherhack/client/api/accessors/entity/IMixinLivingEntity
      // 12c: bipush 5
      // 12d: bipush 3
      // 12e: ishr
      // 12f: bipush 1
      // 130: dup
      // 131: pop2
      // 132: ldc2_w -1232546150180351310
      // 135: lload 2
      // 136: pop2
      // 137: pop2
      // 138: invokeinterface org/rusherhack/client/api/accessors/entity/IMixinLivingEntity.setNoJumpDelay (I)V 2
      // 13d: aload 1
      // 13e: ldc2_w -1230533459887274742
      // 141: lload 2
      // 142: pop2
      // 143: pop2
      // 144: invokevirtual org/rusherhack/client/api/events/client/input/EventInputTick.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // 147: bipush 3
      // 148: bipush 5
      // 149: iand
      // 14a: dup
      // 14b: dup
      // 14c: pop2
      // 14d: ldc2_w -1253519643853764576
      // 150: lload 2
      // 151: pop2
      // 152: pop2
      // 153: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput$Builder.jump (Z)Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // 156: aload 5
      // 158: bipush 2
      // 159: bipush 5
      // 15a: iand
      // 15b: bipush 1
      // 15c: dup
      // 15d: pop2
      // 15e: ldc2_w -1252369865674337508
      // 161: lload 2
      // 162: pop2
      // 163: pop2
      // 164: putfield org/rusherhack/client/impl/Module_C7F15E.Ò Z
      // 167: pop
      // 168: goto 178
      // 16b: ldc2_w -1228750226359041482
      // 16e: lload 2
      // 16f: pop2
      // 170: pop2
      // 171: checkcast java/lang/MatchException
      // 174: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 177: athrow
      // 178: aload 5
      // 17a: ldc2_w -1257519828891050501
      // 17d: lload 2
      // 17e: pop2
      // 17f: pop2
      // 180: getfield org/rusherhack/client/impl/Module_C7F15E.Ҁ Lorg/rusherhack/core/setting/BooleanSetting;
      // 183: ldc2_w -1233706191311140940
      // 186: lload 2
      // 187: pop2
      // 188: pop2
      // 189: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 18c: checkcast java/lang/Boolean
      // 18f: ldc2_w -1238590357432390637
      // 192: lload 2
      // 193: pop2
      // 194: pop2
      // 195: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 198: istore 6
      // 19a: aload 5
      // 19c: ldc2_w -1239027327725452074
      // 19f: lload 2
      // 1a0: pop2
      // 1a1: pop2
      // 1a2: getfield org/rusherhack/client/impl/Module_C7F15E.Ѻ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1a5: ldc2_w -1233706191311140940
      // 1a8: lload 2
      // 1a9: pop2
      // 1aa: pop2
      // 1ab: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1ae: checkcast java/lang/Boolean
      // 1b1: ldc2_w -1238590357432390637
      // 1b4: lload 2
      // 1b5: pop2
      // 1b6: pop2
      // 1b7: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1ba: aload 4
      // 1bc: ifnull 1d4
      // 1bf: ifeq 328
      // 1c2: goto 1d2
      // 1c5: ldc2_w -1228750226359041482
      // 1c8: lload 2
      // 1c9: pop2
      // 1ca: pop2
      // 1cb: checkcast java/lang/MatchException
      // 1ce: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1d1: athrow
      // 1d2: iload 6
      // 1d4: aload 4
      // 1d6: ifnull 1ed
      // 1d9: ifeq 1f0
      // 1dc: goto 1ec
      // 1df: ldc2_w -1228750226359041482
      // 1e2: lload 2
      // 1e3: pop2
      // 1e4: pop2
      // 1e5: checkcast java/lang/MatchException
      // 1e8: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1eb: athrow
      // 1ec: iload 0
      // 1ed: ifeq 328
      // 1f0: aload 1
      // 1f1: ldc2_w -1230533459887274742
      // 1f4: lload 2
      // 1f5: pop2
      // 1f6: pop2
      // 1f7: invokevirtual org/rusherhack/client/api/events/client/input/EventInputTick.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // 1fa: bipush 5
      // 1fb: bipush 2
      // 1fc: ishr
      // 1fd: dup
      // 1fe: dup
      // 1ff: pop2
      // 200: ldc2_w -1255664024332876795
      // 203: lload 2
      // 204: pop2
      // 205: pop2
      // 206: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput$Builder.forward (Z)Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // 209: pop
      // 20a: return
      // 20b: ldc2_w -1228750226359041482
      // 20e: lload 2
      // 20f: pop2
      // 210: pop2
      // 211: checkcast java/lang/MatchException
      // 214: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 217: athrow
      // 218: aload 5
      // 21a: ldc2_w -1227021935778364789
      // 21d: lload 2
      // 21e: pop2
      // 21f: pop2
      // 220: getfield org/rusherhack/client/impl/Module_C7F15E.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 223: ldc2_w -1233706191311140940
      // 226: lload 2
      // 227: pop2
      // 228: pop2
      // 229: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 22c: checkcast org/rusherhack/client/impl/Enum_99D23D
      // 22f: ldc2_w -1227839040220675171
      // 232: lload 2
      // 233: pop2
      // 234: pop2
      // 235: getstatic org/rusherhack/client/impl/Enum_99D23D.CONTROL Lorg/rusherhack/client/impl/Enum_99D23D;
      // 238: ldc2_w -1254399145142597014
      // 23b: lload 2
      // 23c: pop2
      // 23d: pop2
      // 23e: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 241: aload 4
      // 243: ifnull 25a
      // 246: ifeq 328
      // 249: goto 259
      // 24c: ldc2_w -1228750226359041482
      // 24f: lload 2
      // 250: pop2
      // 251: pop2
      // 252: checkcast java/lang/MatchException
      // 255: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 258: athrow
      // 259: iload 0
      // 25a: aload 4
      // 25c: ifnull 2ab
      // 25f: ifeq 328
      // 262: goto 272
      // 265: ldc2_w -1228750226359041482
      // 268: lload 2
      // 269: pop2
      // 26a: pop2
      // 26b: checkcast java/lang/MatchException
      // 26e: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 271: athrow
      // 272: aload 5
      // 274: ldc2_w -1231256503428860496
      // 277: lload 2
      // 278: pop2
      // 279: pop2
      // 27a: getfield org/rusherhack/client/impl/Module_C7F15E.Ҿ Lorg/rusherhack/core/setting/EnumSetting;
      // 27d: ldc2_w -1233706191311140940
      // 280: lload 2
      // 281: pop2
      // 282: pop2
      // 283: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 286: checkcast org/rusherhack/client/impl/Enum_BDC584
      // 289: ldc2_w -1243046135960925999
      // 28c: lload 2
      // 28d: pop2
      // 28e: pop2
      // 28f: getstatic org/rusherhack/client/impl/Enum_BDC584.AIM Lorg/rusherhack/client/impl/Enum_BDC584;
      // 292: ldc2_w -1243757589618253104
      // 295: lload 2
      // 296: pop2
      // 297: pop2
      // 298: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 29b: goto 2ab
      // 29e: ldc2_w -1228750226359041482
      // 2a1: lload 2
      // 2a2: pop2
      // 2a3: pop2
      // 2a4: checkcast java/lang/MatchException
      // 2a7: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2aa: athrow
      // 2ab: aload 4
      // 2ad: ifnull 2fb
      // 2b0: ifeq 328
      // 2b3: goto 2c3
      // 2b6: ldc2_w -1228750226359041482
      // 2b9: lload 2
      // 2ba: pop2
      // 2bb: pop2
      // 2bc: checkcast java/lang/MatchException
      // 2bf: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2c2: athrow
      // 2c3: aload 1
      // 2c4: ldc2_w -1230533459887274742
      // 2c7: lload 2
      // 2c8: pop2
      // 2c9: pop2
      // 2ca: invokevirtual org/rusherhack/client/api/events/client/input/EventInputTick.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // 2cd: aload 4
      // 2cf: ifnull 327
      // 2d2: goto 2e2
      // 2d5: ldc2_w -1228750226359041482
      // 2d8: lload 2
      // 2d9: pop2
      // 2da: pop2
      // 2db: checkcast java/lang/MatchException
      // 2de: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2e1: athrow
      // 2e2: ldc2_w -1230422167755781708
      // 2e5: lload 2
      // 2e6: pop2
      // 2e7: pop2
      // 2e8: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput$Builder.jump ()Z
      // 2eb: goto 2fb
      // 2ee: ldc2_w -1228750226359041482
      // 2f1: lload 2
      // 2f2: pop2
      // 2f3: pop2
      // 2f4: checkcast java/lang/MatchException
      // 2f7: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2fa: athrow
      // 2fb: ifeq 328
      // 2fe: aload 1
      // 2ff: ldc2_w -1230533459887274742
      // 302: lload 2
      // 303: pop2
      // 304: pop2
      // 305: invokevirtual org/rusherhack/client/api/events/client/input/EventInputTick.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // 308: bipush 4
      // 309: bipush 5
      // 30a: ixor
      // 30b: dup
      // 30c: dup
      // 30d: pop2
      // 30e: ldc2_w -1255664024332876795
      // 311: lload 2
      // 312: pop2
      // 313: pop2
      // 314: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput$Builder.forward (Z)Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // 317: goto 327
      // 31a: ldc2_w -1228750226359041482
      // 31d: lload 2
      // 31e: pop2
      // 31f: pop2
      // 320: checkcast java/lang/MatchException
      // 323: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 326: athrow
      // 327: pop
      // 328: return
   }

   private boolean ԇ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_C7F15E.a J
      // 003: ldc2_w 1443173920778
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 4004918890807986228
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 3
      // 012: aload 0
      // 013: astore 4
      // 015: aload 4
      // 017: ldc2_w 4030586889548739594
      // 01a: lload 1
      // 01b: pop2
      // 01c: pop2
      // 01d: getfield org/rusherhack/client/impl/Module_C7F15E.Ә Lorg/rusherhack/core/setting/BooleanSetting;
      // 020: ldc2_w 4001596874399604444
      // 023: lload 1
      // 024: pop2
      // 025: pop2
      // 026: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 029: checkcast java/lang/Boolean
      // 02c: ldc2_w 4010417291657311611
      // 02f: lload 1
      // 030: pop2
      // 031: pop2
      // 032: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 035: aload 3
      // 036: ifnull 0d2
      // 039: ifeq 0d1
      // 03c: goto 04c
      // 03f: ldc2_w 4006765281218501470
      // 042: lload 1
      // 043: pop2
      // 044: pop2
      // 045: checkcast java/lang/MatchException
      // 048: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 04b: athrow
      // 04c: aload 4
      // 04e: ldc2_w 4032937755473205690
      // 051: lload 1
      // 052: pop2
      // 053: pop2
      // 054: getfield org/rusherhack/client/impl/Module_C7F15E.ʬ Lorg/rusherhack/core/utils/Timer;
      // 057: ldc2_w 300.0
      // 05a: ldc2_w 4031427788101156994
      // 05d: lload 1
      // 05e: pop2
      // 05f: pop2
      // 060: invokevirtual org/rusherhack/core/utils/Timer.passed (D)Z
      // 063: aload 3
      // 064: ifnull 0ce
      // 067: goto 077
      // 06a: ldc2_w 4006765281218501470
      // 06d: lload 1
      // 06e: pop2
      // 06f: pop2
      // 070: checkcast java/lang/MatchException
      // 073: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 076: athrow
      // 077: ifeq 0ba
      // 07a: goto 08a
      // 07d: ldc2_w 4006765281218501470
      // 080: lload 1
      // 081: pop2
      // 082: pop2
      // 083: checkcast java/lang/MatchException
      // 086: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 089: athrow
      // 08a: aload 4
      // 08c: ldc2_w 4003919878296984547
      // 08f: lload 1
      // 090: pop2
      // 091: pop2
      // 092: getfield org/rusherhack/client/impl/Module_C7F15E.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 095: ldc2_w 4001596874399604444
      // 098: lload 1
      // 099: pop2
      // 09a: pop2
      // 09b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 09e: ldc2_w 4029951763902298571
      // 0a1: lload 1
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: getstatic org/rusherhack/client/impl/Enum_99D23D.BOOST Lorg/rusherhack/client/impl/Enum_99D23D;
      // 0a7: if_acmpne 0d1
      // 0aa: goto 0ba
      // 0ad: ldc2_w 4006765281218501470
      // 0b0: lload 1
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: checkcast java/lang/MatchException
      // 0b6: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b9: athrow
      // 0ba: bipush 1
      // 0bb: dup
      // 0bc: dup
      // 0bd: pop2
      // 0be: goto 0ce
      // 0c1: ldc2_w 4006765281218501470
      // 0c4: lload 1
      // 0c5: pop2
      // 0c6: pop2
      // 0c7: checkcast java/lang/MatchException
      // 0ca: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0cd: athrow
      // 0ce: goto 0d5
      // 0d1: bipush 0
      // 0d2: bipush 1
      // 0d3: dup
      // 0d4: pop2
      // 0d5: istore 0
      // 0d6: ldc2_w 4019519103783145269
      // 0d9: lload 1
      // 0da: pop2
      // 0db: pop2
      // 0dc: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0df: ldc2_w 4005205217701209758
      // 0e2: lload 1
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 0e8: ldc2_w 4006072151367186324
      // 0eb: lload 1
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: getfield net/minecraft/class_315.field_1903 Lnet/minecraft/class_304;
      // 0f1: ldc2_w 4025308431230172504
      // 0f4: lload 1
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: invokevirtual net/minecraft/class_304.method_1434 ()Z
      // 0fa: aload 3
      // 0fb: ifnull 171
      // 0fe: ifne 14d
      // 101: goto 111
      // 104: ldc2_w 4006765281218501470
      // 107: lload 1
      // 108: pop2
      // 109: pop2
      // 10a: checkcast java/lang/MatchException
      // 10d: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 110: athrow
      // 111: iload 0
      // 112: aload 3
      // 113: ifnull 171
      // 116: goto 126
      // 119: ldc2_w 4006765281218501470
      // 11c: lload 1
      // 11d: pop2
      // 11e: pop2
      // 11f: checkcast java/lang/MatchException
      // 122: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 125: athrow
      // 126: ifne 14d
      // 129: goto 139
      // 12c: ldc2_w 4006765281218501470
      // 12f: lload 1
      // 130: pop2
      // 131: pop2
      // 132: checkcast java/lang/MatchException
      // 135: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 138: athrow
      // 139: bipush 5
      // 13a: bipush 3
      // 13b: ishr
      // 13c: bipush 1
      // 13d: dup
      // 13e: pop2
      // 13f: ireturn
      // 140: ldc2_w 4006765281218501470
      // 143: lload 1
      // 144: pop2
      // 145: pop2
      // 146: checkcast java/lang/MatchException
      // 149: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 14c: athrow
      // 14d: ldc2_w 4019519103783145269
      // 150: lload 1
      // 151: pop2
      // 152: pop2
      // 153: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 156: ldc2_w 4001088096161907491
      // 159: lload 1
      // 15a: pop2
      // 15b: pop2
      // 15c: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 15f: ldc2_w 4028160282591386606
      // 162: lload 1
      // 163: pop2
      // 164: pop2
      // 165: invokevirtual net/minecraft/class_1657.method_31549 ()Lnet/minecraft/class_1656;
      // 168: ldc2_w 4027124800261312935
      // 16b: lload 1
      // 16c: pop2
      // 16d: pop2
      // 16e: getfield net/minecraft/class_1656.field_7479 Z
      // 171: aload 3
      // 172: ifnull 1bc
      // 175: ifeq 19c
      // 178: goto 188
      // 17b: ldc2_w 4006765281218501470
      // 17e: lload 1
      // 17f: pop2
      // 180: pop2
      // 181: checkcast java/lang/MatchException
      // 184: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 187: athrow
      // 188: bipush 3
      // 189: bipush 2
      // 18a: ishr
      // 18b: bipush 1
      // 18c: dup
      // 18d: pop2
      // 18e: ireturn
      // 18f: ldc2_w 4006765281218501470
      // 192: lload 1
      // 193: pop2
      // 194: pop2
      // 195: checkcast java/lang/MatchException
      // 198: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 19b: athrow
      // 19c: aload 4
      // 19e: ldc2_w 4024520019737273390
      // 1a1: lload 1
      // 1a2: pop2
      // 1a3: pop2
      // 1a4: getfield org/rusherhack/client/impl/Module_C7F15E.Ӳ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1a7: ldc2_w 4001596874399604444
      // 1aa: lload 1
      // 1ab: pop2
      // 1ac: pop2
      // 1ad: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1b0: checkcast java/lang/Boolean
      // 1b3: ldc2_w 4010417291657311611
      // 1b6: lload 1
      // 1b7: pop2
      // 1b8: pop2
      // 1b9: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1bc: aload 3
      // 1bd: ifnull 2a1
      // 1c0: ifeq 25c
      // 1c3: goto 1d3
      // 1c6: ldc2_w 4006765281218501470
      // 1c9: lload 1
      // 1ca: pop2
      // 1cb: pop2
      // 1cc: checkcast java/lang/MatchException
      // 1cf: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1d2: athrow
      // 1d3: ldc2_w 4019519103783145269
      // 1d6: lload 1
      // 1d7: pop2
      // 1d8: pop2
      // 1d9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1dc: ldc2_w 4001088096161907491
      // 1df: lload 1
      // 1e0: pop2
      // 1e1: pop2
      // 1e2: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1e5: ldc2_w 4024255531032016662
      // 1e8: lload 1
      // 1e9: pop2
      // 1ea: pop2
      // 1eb: invokevirtual net/minecraft/class_1297.method_18798 ()Lnet/minecraft/class_243;
      // 1ee: ldc2_w 4010047124456573825
      // 1f1: lload 1
      // 1f2: pop2
      // 1f3: pop2
      // 1f4: getfield net/minecraft/class_243.field_1351 D
      // 1f7: dconst_0
      // 1f8: dcmpl
      // 1f9: aload 3
      // 1fa: ifnull 2a1
      // 1fd: goto 20d
      // 200: ldc2_w 4006765281218501470
      // 203: lload 1
      // 204: pop2
      // 205: pop2
      // 206: checkcast java/lang/MatchException
      // 209: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 20c: athrow
      // 20d: iflt 25c
      // 210: goto 220
      // 213: ldc2_w 4006765281218501470
      // 216: lload 1
      // 217: pop2
      // 218: pop2
      // 219: checkcast java/lang/MatchException
      // 21c: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 21f: athrow
      // 220: iload 0
      // 221: aload 3
      // 222: ifnull 2a1
      // 225: goto 235
      // 228: ldc2_w 4006765281218501470
      // 22b: lload 1
      // 22c: pop2
      // 22d: pop2
      // 22e: checkcast java/lang/MatchException
      // 231: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 234: athrow
      // 235: ifne 25c
      // 238: goto 248
      // 23b: ldc2_w 4006765281218501470
      // 23e: lload 1
      // 23f: pop2
      // 240: pop2
      // 241: checkcast java/lang/MatchException
      // 244: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 247: athrow
      // 248: bipush 3
      // 249: bipush 4
      // 24a: iand
      // 24b: bipush 1
      // 24c: dup
      // 24d: pop2
      // 24e: ireturn
      // 24f: ldc2_w 4006765281218501470
      // 252: lload 1
      // 253: pop2
      // 254: pop2
      // 255: checkcast java/lang/MatchException
      // 258: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 25b: athrow
      // 25c: aload 4
      // 25e: dup
      // 25f: ldc2_w 4029343256377848201
      // 262: lload 1
      // 263: pop2
      // 264: pop2
      // 265: getfield org/rusherhack/client/impl/Module_C7F15E.ə Lorg/rusherhack/core/setting/NumberSetting;
      // 268: ldc2_w 4001596874399604444
      // 26b: lload 1
      // 26c: pop2
      // 26d: pop2
      // 26e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 271: checkcast java/lang/Float
      // 274: ldc2_w 4000672909176803780
      // 277: lload 1
      // 278: pop2
      // 279: pop2
      // 27a: invokevirtual java/lang/Float.floatValue ()F
      // 27d: ldc2_w 4029031266391380669
      // 280: lload 1
      // 281: pop2
      // 282: pop2
      // 283: putfield org/rusherhack/client/impl/Module_C7F15E.ȯ F
      // 286: ldc2_w 4019519103783145269
      // 289: lload 1
      // 28a: pop2
      // 28b: pop2
      // 28c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 28f: ldc2_w 4001088096161907491
      // 292: lload 1
      // 293: pop2
      // 294: pop2
      // 295: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 298: ldc2_w 4002324571217926100
      // 29b: lload 1
      // 29c: pop2
      // 29d: pop2
      // 29e: invokevirtual net/minecraft/class_1657.method_23668 ()Z
      // 2a1: aload 3
      // 2a2: ifnull 319
      // 2a5: ifeq 315
      // 2a8: goto 2b8
      // 2ab: ldc2_w 4006765281218501470
      // 2ae: lload 1
      // 2af: pop2
      // 2b0: pop2
      // 2b1: checkcast java/lang/MatchException
      // 2b4: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2b7: athrow
      // 2b8: ldc2_w 4019519103783145269
      // 2bb: lload 1
      // 2bc: pop2
      // 2bd: pop2
      // 2be: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2c1: ldc2_w 4001088096161907491
      // 2c4: lload 1
      // 2c5: pop2
      // 2c6: pop2
      // 2c7: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2ca: ldc2_w 4023812415665430332
      // 2cd: lload 1
      // 2ce: pop2
      // 2cf: pop2
      // 2d0: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 2d3: new net/minecraft/class_2848
      // 2d6: dup
      // 2d7: ldc2_w 4019519103783145269
      // 2da: lload 1
      // 2db: pop2
      // 2dc: pop2
      // 2dd: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2e0: ldc2_w 4001088096161907491
      // 2e3: lload 1
      // 2e4: pop2
      // 2e5: pop2
      // 2e6: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2e9: ldc2_w 4006111916823458356
      // 2ec: lload 1
      // 2ed: pop2
      // 2ee: pop2
      // 2ef: getstatic net/minecraft/class_2848$class_2849.field_12982 Lnet/minecraft/class_2848$class_2849;
      // 2f2: invokespecial net/minecraft/class_2848.<init> (Lnet/minecraft/class_1297;Lnet/minecraft/class_2848$class_2849;)V
      // 2f5: ldc2_w 4003494860854379587
      // 2f8: lload 1
      // 2f9: pop2
      // 2fa: pop2
      // 2fb: checkcast net/minecraft/class_2596
      // 2fe: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 301: bipush 4
      // 302: bipush 5
      // 303: ixor
      // 304: dup
      // 305: dup
      // 306: pop2
      // 307: ireturn
      // 308: ldc2_w 4006765281218501470
      // 30b: lload 1
      // 30c: pop2
      // 30d: pop2
      // 30e: checkcast java/lang/MatchException
      // 311: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 314: athrow
      // 315: bipush 0
      // 316: bipush 1
      // 317: dup
      // 318: pop2
      // 319: ireturn
   }

   private void ǚ(String var1) {
      long var2 = a ^ 44734126174561L;
      String var5 = var1;
      Module_C7F15E var6 = this;

      try {
         long var8 = 8546834832361589170L;
         var8 = 8566883161383608247L;
         Boolean var7 = (Boolean)var6.ʌ.getValue();
         var8 = 8560486063577773072L;
         if (var7) {
            var8 = 8548644742017483354L;
            ChatUtils.print(var5);
         }
      } catch (MatchException var4) {
         long var10001 = 8570853891070548533L;
         throw a(var4);
      }
   }

   @Subscribe(
      stage = Stage.POST,
      priority = -100
   )
   private void g(EventPacket$Receive param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_C7F15E.a J
      // 003: ldc2_w 124530160668576
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -4017733611087235170
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 6
      // 016: aload 1
      // 017: ldc2_w -4003405217625576482
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 020: dup
      // 021: astore 0
      // 022: instanceof net/minecraft/class_2743
      // 025: aload 4
      // 027: ifnull 0d6
      // 02a: ifeq 0d5
      // 02d: goto 03d
      // 030: ldc2_w -4021551906869058316
      // 033: lload 2
      // 034: pop2
      // 035: pop2
      // 036: checkcast java/lang/MatchException
      // 039: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 03c: athrow
      // 03d: aload 0
      // 03e: checkcast net/minecraft/class_2743
      // 041: ldc2_w -4015634302456813064
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: invokevirtual net/minecraft/class_2743.method_11818 ()I
      // 04a: ldc2_w -4007566748587396961
      // 04d: lload 2
      // 04e: pop2
      // 04f: pop2
      // 050: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 053: ldc2_w -4022619920118989687
      // 056: lload 2
      // 057: pop2
      // 058: pop2
      // 059: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 05c: ldc2_w -4018082412330850155
      // 05f: lload 2
      // 060: pop2
      // 061: pop2
      // 062: invokevirtual net/minecraft/class_1297.method_5628 ()I
      // 065: aload 4
      // 067: ifnull 0d7
      // 06a: goto 07a
      // 06d: ldc2_w -4021551906869058316
      // 070: lload 2
      // 071: pop2
      // 072: pop2
      // 073: checkcast java/lang/MatchException
      // 076: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 079: athrow
      // 07a: if_icmpne 0d5
      // 07d: goto 08d
      // 080: ldc2_w -4021551906869058316
      // 083: lload 2
      // 084: pop2
      // 085: pop2
      // 086: checkcast java/lang/MatchException
      // 089: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 08c: athrow
      // 08d: aload 1
      // 08e: ldc2_w -4021989350776557840
      // 091: lload 2
      // 092: pop2
      // 093: pop2
      // 094: invokevirtual org/rusherhack/core/event/type/EventCancellable.isCancelled ()Z
      // 097: aload 4
      // 099: ifnull 0d6
      // 09c: goto 0ac
      // 09f: ldc2_w -4021551906869058316
      // 0a2: lload 2
      // 0a3: pop2
      // 0a4: pop2
      // 0a5: checkcast java/lang/MatchException
      // 0a8: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ab: athrow
      // 0ac: ifne 0d5
      // 0af: goto 0bf
      // 0b2: ldc2_w -4021551906869058316
      // 0b5: lload 2
      // 0b6: pop2
      // 0b7: pop2
      // 0b8: checkcast java/lang/MatchException
      // 0bb: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0be: athrow
      // 0bf: bipush 2
      // 0c0: bipush 3
      // 0c1: ixor
      // 0c2: dup
      // 0c3: dup
      // 0c4: pop2
      // 0c5: goto 0d9
      // 0c8: ldc2_w -4021551906869058316
      // 0cb: lload 2
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: checkcast java/lang/MatchException
      // 0d1: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d4: athrow
      // 0d5: bipush 0
      // 0d6: bipush 1
      // 0d7: dup
      // 0d8: pop2
      // 0d9: istore 5
      // 0db: iload 5
      // 0dd: aload 4
      // 0df: ifnull 12e
      // 0e2: ifeq 1ca
      // 0e5: goto 0f5
      // 0e8: ldc2_w -4021551906869058316
      // 0eb: lload 2
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: checkcast java/lang/MatchException
      // 0f1: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0f4: athrow
      // 0f5: aload 6
      // 0f7: ldc2_w -4018697441507826615
      // 0fa: lload 2
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: getfield org/rusherhack/client/impl/Module_C7F15E.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 100: ldc2_w -4025383307682963082
      // 103: lload 2
      // 104: pop2
      // 105: pop2
      // 106: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 109: checkcast org/rusherhack/client/impl/Enum_99D23D
      // 10c: ldc2_w -4017779454955423644
      // 10f: lload 2
      // 110: pop2
      // 111: pop2
      // 112: getstatic org/rusherhack/client/impl/Enum_99D23D.BOUNCE Lorg/rusherhack/client/impl/Enum_99D23D;
      // 115: ldc2_w -4011172988592395096
      // 118: lload 2
      // 119: pop2
      // 11a: pop2
      // 11b: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 11e: goto 12e
      // 121: ldc2_w -4021551906869058316
      // 124: lload 2
      // 125: pop2
      // 126: pop2
      // 127: checkcast java/lang/MatchException
      // 12a: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 12d: athrow
      // 12e: aload 4
      // 130: ifnull 176
      // 133: ifeq 1ca
      // 136: goto 146
      // 139: ldc2_w -4021551906869058316
      // 13c: lload 2
      // 13d: pop2
      // 13e: pop2
      // 13f: checkcast java/lang/MatchException
      // 142: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 145: athrow
      // 146: aload 6
      // 148: ldc2_w -4015533589876323424
      // 14b: lload 2
      // 14c: pop2
      // 14d: pop2
      // 14e: getfield org/rusherhack/client/impl/Module_C7F15E.Ә Lorg/rusherhack/core/setting/BooleanSetting;
      // 151: ldc2_w -4025383307682963082
      // 154: lload 2
      // 155: pop2
      // 156: pop2
      // 157: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 15a: checkcast java/lang/Boolean
      // 15d: ldc2_w -4031375509862315311
      // 160: lload 2
      // 161: pop2
      // 162: pop2
      // 163: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 166: goto 176
      // 169: ldc2_w -4021551906869058316
      // 16c: lload 2
      // 16d: pop2
      // 16e: pop2
      // 16f: checkcast java/lang/MatchException
      // 172: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 175: athrow
      // 176: ifeq 1ca
      // 179: sipush 22338
      // 17c: ldc2_w 612562984593162939
      // 17f: lload 2
      // 180: lxor
      // 181: pop2
      // 182: pop
      // 183: ldc_w "g\\u001Fl\\u0014z\\u001Ae\\u0001}\\u0011j\\u0016z"
      // 186: aload 6
      // 188: dup_x1
      // 189: sipush 5160
      // 18c: ldc2_w 6285659451903877105
      // 18f: lload 2
      // 190: lxor
      // 191: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: bipush 1
      // 197: dup
      // 198: pop2
      // 199: ldc2_w -4001647738924557864
      // 19c: lload 2
      // 19d: pop2
      // 19e: pop2
      // 19f: putfield org/rusherhack/client/impl/Module_C7F15E.ȧ I
      // 1a2: ldc2_w -4025594781128747235
      // 1a5: lload 2
      // 1a6: pop2
      // 1a7: pop2
      // 1a8: checkcast java/lang/String
      // 1ab: invokestatic org/rusherhack/client/api/utils/ItemUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1ae: ldc2_w -4015099905335500879
      // 1b1: lload 2
      // 1b2: pop2
      // 1b3: pop2
      // 1b4: checkcast java/lang/String
      // 1b7: invokevirtual org/rusherhack/client/impl/Module_C7F15E.ǚ (Ljava/lang/String;)V
      // 1ba: goto 1ca
      // 1bd: ldc2_w -4021551906869058316
      // 1c0: lload 2
      // 1c1: pop2
      // 1c2: pop2
      // 1c3: checkcast java/lang/MatchException
      // 1c6: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1c9: athrow
      // 1ca: return
   }

   @Subscribe
   private void i(EventEntity$Remove param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_C7F15E.a J
      // 003: ldc2_w 67470658541571
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -2333594072282800067
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w -2334557960774568982
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_C7F15E.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 021: ldc2_w -2341384538575718699
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast org/rusherhack/client/impl/Enum_99D23D
      // 02d: ldc2_w -2333150614619890987
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: getstatic org/rusherhack/client/impl/Enum_99D23D.FIREWORK Lorg/rusherhack/client/impl/Enum_99D23D;
      // 036: ldc2_w -2308587991245653237
      // 039: lload 2
      // 03a: pop2
      // 03b: pop2
      // 03c: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 03f: ifeq 15f
      // 042: aload 1
      // 043: ldc2_w -2316861012466422267
      // 046: lload 2
      // 047: pop2
      // 048: pop2
      // 049: invokevirtual org/rusherhack/client/api/events/world/EventEntity.getEntity ()Lnet/minecraft/class_1297;
      // 04c: dup
      // 04d: astore 0
      // 04e: aload 4
      // 050: ifnull 07a
      // 053: instanceof net/minecraft/class_1671
      // 056: ifeq 15f
      // 059: goto 069
      // 05c: ldc2_w -2336277738667019433
      // 05f: lload 2
      // 060: pop2
      // 061: pop2
      // 062: checkcast java/lang/MatchException
      // 065: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 068: athrow
      // 069: aload 0
      // 06a: goto 07a
      // 06d: ldc2_w -2336277738667019433
      // 070: lload 2
      // 071: pop2
      // 072: pop2
      // 073: checkcast java/lang/MatchException
      // 076: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 079: athrow
      // 07a: checkcast net/minecraft/class_1671
      // 07d: astore 1
      // 07e: aload 5
      // 080: ldc2_w -2317467257748233360
      // 083: lload 2
      // 084: pop2
      // 085: pop2
      // 086: getfield org/rusherhack/client/impl/Module_C7F15E.å Lorg/rusherhack/core/setting/EnumSetting;
      // 089: ldc2_w -2341384538575718699
      // 08c: lload 2
      // 08d: pop2
      // 08e: pop2
      // 08f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 092: checkcast org/rusherhack/client/impl/Enum_D3F810
      // 095: ldc2_w -2310081977719995188
      // 098: lload 2
      // 099: pop2
      // 09a: pop2
      // 09b: getstatic org/rusherhack/client/impl/Enum_D3F810.DYNAMIC Lorg/rusherhack/client/impl/Enum_D3F810;
      // 09e: ldc2_w -2329271500787872274
      // 0a1: lload 2
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 0a7: ifeq 15f
      // 0aa: aload 1
      // 0ab: checkcast org/rusherhack/client/api/accessors/entity/IMixinFireworkRocketEntity
      // 0ae: dup
      // 0af: astore 0
      // 0b0: ldc2_w -2316577140599408463
      // 0b3: lload 2
      // 0b4: pop2
      // 0b5: pop2
      // 0b6: invokeinterface org/rusherhack/client/api/accessors/entity/IMixinFireworkRocketEntity.getAttachedEntity ()Lnet/minecraft/class_1309; 1
      // 0bb: aload 4
      // 0bd: ifnull 0ef
      // 0c0: ifnull 15f
      // 0c3: goto 0d3
      // 0c6: ldc2_w -2336277738667019433
      // 0c9: lload 2
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: checkcast java/lang/MatchException
      // 0cf: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d2: athrow
      // 0d3: aload 0
      // 0d4: ldc2_w -2316577140599408463
      // 0d7: lload 2
      // 0d8: pop2
      // 0d9: pop2
      // 0da: invokeinterface org/rusherhack/client/api/accessors/entity/IMixinFireworkRocketEntity.getAttachedEntity ()Lnet/minecraft/class_1309; 1
      // 0df: goto 0ef
      // 0e2: ldc2_w -2336277738667019433
      // 0e5: lload 2
      // 0e6: pop2
      // 0e7: pop2
      // 0e8: checkcast java/lang/MatchException
      // 0eb: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ee: athrow
      // 0ef: ldc2_w -2323559057222736068
      // 0f2: lload 2
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0f8: ldc2_w -2337504127258809558
      // 0fb: lload 2
      // 0fc: pop2
      // 0fd: pop2
      // 0fe: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 101: ldc2_w -2310897429933459926
      // 104: lload 2
      // 105: pop2
      // 106: pop2
      // 107: invokevirtual net/minecraft/class_1297.equals (Ljava/lang/Object;)Z
      // 10a: aload 4
      // 10c: ifnull 15c
      // 10f: ifeq 15f
      // 112: goto 122
      // 115: ldc2_w -2336277738667019433
      // 118: lload 2
      // 119: pop2
      // 11a: pop2
      // 11b: checkcast java/lang/MatchException
      // 11e: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 121: athrow
      // 122: aload 5
      // 124: dup
      // 125: ldc2_w -2318105974294553458
      // 128: lload 2
      // 129: pop2
      // 12a: pop2
      // 12b: getfield org/rusherhack/client/impl/Module_C7F15E.ͼ Lorg/rusherhack/core/setting/BooleanSetting;
      // 12e: ldc2_w -2341384538575718699
      // 131: lload 2
      // 132: pop2
      // 133: pop2
      // 134: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 137: checkcast java/lang/Boolean
      // 13a: ldc2_w -2328676247595541134
      // 13d: lload 2
      // 13e: pop2
      // 13f: pop2
      // 140: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 143: ldc2_w -2339074974102806870
      // 146: lload 2
      // 147: pop2
      // 148: pop2
      // 149: invokevirtual org/rusherhack/client/impl/Module_C7F15E.Ʋ (Z)Z
      // 14c: goto 15c
      // 14f: ldc2_w -2336277738667019433
      // 152: lload 2
      // 153: pop2
      // 154: pop2
      // 155: checkcast java/lang/MatchException
      // 158: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 15b: athrow
      // 15c: ifeq 15f
      // 15f: return
   }

   @Override
   public boolean isListening() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_C7F15E.a J
      // 03: ldc2_w 31785888643747
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4810608306632850787
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w -4794402627185828591
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/impl/Module_C7F15E.ĩ Z
      // 1c: aload 3
      // 1d: ifnull 76
      // 20: ifne 72
      // 23: goto 33
      // 26: ldc2_w -4813223803161013769
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast java/lang/MatchException
      // 2f: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 32: athrow
      // 33: aload 0
      // 34: invokespecial org/rusherhack/client/api/feature/module/ToggleableModule.isListening ()Z
      // 37: aload 3
      // 38: ifnull 76
      // 3b: goto 4b
      // 3e: ldc2_w -4813223803161013769
      // 41: lload 1
      // 42: pop2
      // 43: pop2
      // 44: checkcast java/lang/MatchException
      // 47: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4a: athrow
      // 4b: ifeq 72
      // 4e: goto 5e
      // 51: ldc2_w -4813223803161013769
      // 54: lload 1
      // 55: pop2
      // 56: pop2
      // 57: checkcast java/lang/MatchException
      // 5a: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 5d: athrow
      // 5e: bipush 3
      // 5f: bipush 1
      // 60: ishr
      // 61: dup
      // 62: dup
      // 63: pop2
      // 64: ireturn
      // 65: ldc2_w -4813223803161013769
      // 68: lload 1
      // 69: pop2
      // 6a: pop2
      // 6b: checkcast java/lang/MatchException
      // 6e: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 71: athrow
      // 72: bipush 0
      // 73: bipush 1
      // 74: dup
      // 75: pop2
      // 76: ireturn
   }

   @Override
   public String getMetadata() {
      long var1 = a ^ 26097787824091L;
      long var10001 = 2324368707364932658L;
      var10001 = 2327685165484005844L;
      return this.ŝ.getDisplayValue();
   }

   private void ӏ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_C7F15E.a J
      // 003: ldc2_w 53745625388669
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: ldc2_w -7934386850860749245
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 014: aload 4
      // 016: dup
      // 017: ldc2_w -7933561896321315961
      // 01a: lload 1
      // 01b: pop2
      // 01c: pop2
      // 01d: invokevirtual org/rusherhack/client/impl/Module_C7F15E.Ի ()F
      // 020: fstore 0
      // 021: ldc2_w -7951225214098746812
      // 024: lload 1
      // 025: pop2
      // 026: pop2
      // 027: getfield org/rusherhack/client/impl/Module_C7F15E.Ʈ Lorg/rusherhack/core/setting/NumberSetting;
      // 02a: ldc2_w -7926416062515480405
      // 02d: lload 1
      // 02e: pop2
      // 02f: pop2
      // 030: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 033: checkcast java/lang/Float
      // 036: ldc2_w -7930259080848492621
      // 039: lload 1
      // 03a: pop2
      // 03b: pop2
      // 03c: invokevirtual java/lang/Float.floatValue ()F
      // 03f: fstore 5
      // 041: astore 3
      // 042: aload 4
      // 044: ldc2_w -7938874712060447517
      // 047: lload 1
      // 048: pop2
      // 049: pop2
      // 04a: getfield org/rusherhack/client/impl/Module_C7F15E.ԛ F
      // 04d: fload 0
      // 04e: fcmpg
      // 04f: aload 3
      // 050: ifnull 0cd
      // 053: ifge 09c
      // 056: goto 066
      // 059: ldc2_w -7931451943974388439
      // 05c: lload 1
      // 05d: pop2
      // 05e: pop2
      // 05f: checkcast java/lang/MatchException
      // 062: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 065: athrow
      // 066: aload 4
      // 068: dup
      // 069: ldc2_w -7938874712060447517
      // 06c: lload 1
      // 06d: pop2
      // 06e: pop2
      // 06f: getfield org/rusherhack/client/impl/Module_C7F15E.ԛ F
      // 072: fload 5
      // 074: fadd
      // 075: fload 0
      // 076: ldc2_w -7933039069192342809
      // 079: lload 1
      // 07a: pop2
      // 07b: pop2
      // 07c: invokestatic java/lang/Math.min (FF)F
      // 07f: ldc2_w -7938874712060447517
      // 082: lload 1
      // 083: pop2
      // 084: pop2
      // 085: putfield org/rusherhack/client/impl/Module_C7F15E.ԛ F
      // 088: aload 3
      // 089: ifnonnull 0f2
      // 08c: goto 09c
      // 08f: ldc2_w -7931451943974388439
      // 092: lload 1
      // 093: pop2
      // 094: pop2
      // 095: checkcast java/lang/MatchException
      // 098: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 09b: athrow
      // 09c: aload 4
      // 09e: aload 3
      // 09f: ifnull 0d2
      // 0a2: goto 0b2
      // 0a5: ldc2_w -7931451943974388439
      // 0a8: lload 1
      // 0a9: pop2
      // 0aa: pop2
      // 0ab: checkcast java/lang/MatchException
      // 0ae: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b1: athrow
      // 0b2: ldc2_w -7938874712060447517
      // 0b5: lload 1
      // 0b6: pop2
      // 0b7: pop2
      // 0b8: getfield org/rusherhack/client/impl/Module_C7F15E.ԛ F
      // 0bb: fload 0
      // 0bc: fcmpl
      // 0bd: goto 0cd
      // 0c0: ldc2_w -7931451943974388439
      // 0c3: lload 1
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: checkcast java/lang/MatchException
      // 0c9: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0cc: athrow
      // 0cd: ifle 0f2
      // 0d0: aload 4
      // 0d2: dup
      // 0d3: ldc2_w -7938874712060447517
      // 0d6: lload 1
      // 0d7: pop2
      // 0d8: pop2
      // 0d9: getfield org/rusherhack/client/impl/Module_C7F15E.ԛ F
      // 0dc: fload 5
      // 0de: fsub
      // 0df: fload 0
      // 0e0: ldc2_w -7934729636342570599
      // 0e3: lload 1
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: invokestatic java/lang/Math.max (FF)F
      // 0e9: ldc2_w -7938874712060447517
      // 0ec: lload 1
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: putfield org/rusherhack/client/impl/Module_C7F15E.ԛ F
      // 0f2: ldc2_w -7944628031869245118
      // 0f5: lload 1
      // 0f6: pop2
      // 0f7: pop2
      // 0f8: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0fb: ldc2_w -7930405886039628460
      // 0fe: lload 1
      // 0ff: pop2
      // 100: pop2
      // 101: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 104: aload 4
      // 106: ldc2_w -7938874712060447517
      // 109: lload 1
      // 10a: pop2
      // 10b: pop2
      // 10c: getfield org/rusherhack/client/impl/Module_C7F15E.ԛ F
      // 10f: ldc2_w -7927299007255592478
      // 112: lload 1
      // 113: pop2
      // 114: pop2
      // 115: invokevirtual net/minecraft/class_1297.method_36457 (F)V
      // 118: return
   }

   @Subscribe
   private void ʦ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_C7F15E.a J
      // 003: ldc2_w 85480256642281
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 6590763437441672407
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: ldc2_w 6569484920227324886
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 020: ldc2_w 6585938872793640896
      // 023: lload 2
      // 024: pop2
      // 025: pop2
      // 026: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 029: ldc2_w 6564665131831984023
      // 02c: lload 2
      // 02d: pop2
      // 02e: pop2
      // 02f: getstatic net/minecraft/class_1304.field_6174 Lnet/minecraft/class_1304;
      // 032: ldc2_w 6563264093082182157
      // 035: lload 2
      // 036: pop2
      // 037: pop2
      // 038: checkcast net/minecraft/class_1304
      // 03b: invokevirtual net/minecraft/class_1309.method_6118 (Lnet/minecraft/class_1304;)Lnet/minecraft/class_1799;
      // 03e: ldc2_w 6584729716967669513
      // 041: lload 2
      // 042: pop2
      // 043: pop2
      // 044: checkcast net/minecraft/class_1799
      // 047: invokestatic org/rusherhack/client/api/utils/ItemUtils.isGlideable (Lnet/minecraft/class_1799;)Z
      // 04a: aload 4
      // 04c: ifnull 0ff
      // 04f: ifne 0eb
      // 052: goto 062
      // 055: ldc2_w 6591492103265515453
      // 058: lload 2
      // 059: pop2
      // 05a: pop2
      // 05b: checkcast java/lang/MatchException
      // 05e: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 061: athrow
      // 062: ldc2_w 6569333001478401976
      // 065: lload 2
      // 066: pop2
      // 067: pop2
      // 068: getstatic org/rusherhack/client/impl/Module_1C12D4.q Lorg/rusherhack/client/impl/Module_1C12D4;
      // 06b: ldc2_w 6565887357314451144
      // 06e: lload 2
      // 06f: pop2
      // 070: pop2
      // 071: getfield org/rusherhack/client/impl/Module_1C12D4.í Lorg/rusherhack/core/setting/BooleanSetting;
      // 074: ldc2_w 6587582946380460607
      // 077: lload 2
      // 078: pop2
      // 079: pop2
      // 07a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 07d: checkcast java/lang/Boolean
      // 080: ldc2_w 6576541511873862040
      // 083: lload 2
      // 084: pop2
      // 085: pop2
      // 086: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 089: aload 4
      // 08b: ifnull 103
      // 08e: goto 09e
      // 091: ldc2_w 6591492103265515453
      // 094: lload 2
      // 095: pop2
      // 096: pop2
      // 097: checkcast java/lang/MatchException
      // 09a: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 09d: athrow
      // 09e: ifeq 102
      // 0a1: goto 0b1
      // 0a4: ldc2_w 6591492103265515453
      // 0a7: lload 2
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: checkcast java/lang/MatchException
      // 0ad: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b0: athrow
      // 0b1: ldc2_w 6569333001478401976
      // 0b4: lload 2
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: getstatic org/rusherhack/client/impl/Module_1C12D4.q Lorg/rusherhack/client/impl/Module_1C12D4;
      // 0ba: ldc2_w 6563911837737952006
      // 0bd: lload 2
      // 0be: pop2
      // 0bf: pop2
      // 0c0: getfield org/rusherhack/client/impl/Module_1C12D4.љ Z
      // 0c3: aload 4
      // 0c5: ifnull 103
      // 0c8: goto 0d8
      // 0cb: ldc2_w 6591492103265515453
      // 0ce: lload 2
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: checkcast java/lang/MatchException
      // 0d4: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d7: athrow
      // 0d8: ifeq 102
      // 0db: goto 0eb
      // 0de: ldc2_w 6591492103265515453
      // 0e1: lload 2
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: checkcast java/lang/MatchException
      // 0e7: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ea: athrow
      // 0eb: bipush 1
      // 0ec: dup
      // 0ed: dup
      // 0ee: pop2
      // 0ef: goto 0ff
      // 0f2: ldc2_w 6591492103265515453
      // 0f5: lload 2
      // 0f6: pop2
      // 0f7: pop2
      // 0f8: checkcast java/lang/MatchException
      // 0fb: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0fe: athrow
      // 0ff: goto 106
      // 102: bipush 0
      // 103: bipush 1
      // 104: dup
      // 105: pop2
      // 106: istore 0
      // 107: aload 1
      // 108: ldc2_w 6563709941886615859
      // 10b: lload 2
      // 10c: pop2
      // 10d: pop2
      // 10e: getfield org/rusherhack/client/impl/Module_C7F15E.ƾ Ljava/util/concurrent/ConcurrentLinkedQueue;
      // 111: ldc2_w 6592154994742517919
      // 114: lload 2
      // 115: pop2
      // 116: pop2
      // 117: invokevirtual java/util/concurrent/ConcurrentLinkedQueue.peek ()Ljava/lang/Object;
      // 11a: checkcast java/lang/Long
      // 11d: dup
      // 11e: astore 5
      // 120: ifnull 188
      // 123: ldc2_w 6572621334102271996
      // 126: lload 2
      // 127: pop2
      // 128: pop2
      // 129: invokestatic java/lang/System.currentTimeMillis ()J
      // 12c: aload 5
      // 12e: ldc2_w 6587904682881833915
      // 131: lload 2
      // 132: pop2
      // 133: pop2
      // 134: invokevirtual java/lang/Long.longValue ()J
      // 137: lsub
      // 138: getstatic org/rusherhack/client/impl/Module_C7F15E.j J
      // 13b: lcmp
      // 13c: aload 4
      // 13e: ifnull 189
      // 141: goto 151
      // 144: ldc2_w 6591492103265515453
      // 147: lload 2
      // 148: pop2
      // 149: pop2
      // 14a: checkcast java/lang/MatchException
      // 14d: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 150: athrow
      // 151: ifle 188
      // 154: goto 164
      // 157: ldc2_w 6591492103265515453
      // 15a: lload 2
      // 15b: pop2
      // 15c: pop2
      // 15d: checkcast java/lang/MatchException
      // 160: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 163: athrow
      // 164: aload 1
      // 165: ldc2_w 6563709941886615859
      // 168: lload 2
      // 169: pop2
      // 16a: pop2
      // 16b: getfield org/rusherhack/client/impl/Module_C7F15E.ƾ Ljava/util/concurrent/ConcurrentLinkedQueue;
      // 16e: ldc2_w 6575204969888015807
      // 171: lload 2
      // 172: pop2
      // 173: pop2
      // 174: invokevirtual java/util/concurrent/ConcurrentLinkedQueue.poll ()Ljava/lang/Object;
      // 177: pop
      // 178: goto 188
      // 17b: ldc2_w 6591492103265515453
      // 17e: lload 2
      // 17f: pop2
      // 180: pop2
      // 181: checkcast java/lang/MatchException
      // 184: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 187: athrow
      // 188: iload 0
      // 189: aload 4
      // 18b: ifnull 1d9
      // 18e: ifne 1ba
      // 191: goto 1a1
      // 194: ldc2_w 6591492103265515453
      // 197: lload 2
      // 198: pop2
      // 199: pop2
      // 19a: checkcast java/lang/MatchException
      // 19d: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1a0: athrow
      // 1a1: aload 1
      // 1a2: fconst_1
      // 1a3: ldc2_w 6560252041618800222
      // 1a6: lload 2
      // 1a7: pop2
      // 1a8: pop2
      // 1a9: putfield org/rusherhack/client/impl/Module_C7F15E.ȯ F
      // 1ac: return
      // 1ad: ldc2_w 6591492103265515453
      // 1b0: lload 2
      // 1b1: pop2
      // 1b2: pop2
      // 1b3: checkcast java/lang/MatchException
      // 1b6: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1b9: athrow
      // 1ba: aload 1
      // 1bb: aload 4
      // 1bd: ifnull 589
      // 1c0: ldc2_w 6590815269120901972
      // 1c3: lload 2
      // 1c4: pop2
      // 1c5: pop2
      // 1c6: getfield org/rusherhack/client/impl/Module_C7F15E.Ȏ Z
      // 1c9: goto 1d9
      // 1cc: ldc2_w 6591492103265515453
      // 1cf: lload 2
      // 1d0: pop2
      // 1d1: pop2
      // 1d2: checkcast java/lang/MatchException
      // 1d5: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1d8: athrow
      // 1d9: ifeq 578
      // 1dc: ldc2_w 6569484920227324886
      // 1df: lload 2
      // 1e0: pop2
      // 1e1: pop2
      // 1e2: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1e5: ldc2_w 6585938872793640896
      // 1e8: lload 2
      // 1e9: pop2
      // 1ea: pop2
      // 1eb: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1ee: ldc2_w 6573882545532158558
      // 1f1: lload 2
      // 1f2: pop2
      // 1f3: pop2
      // 1f4: invokevirtual net/minecraft/class_1309.method_6128 ()Z
      // 1f7: aload 4
      // 1f9: ifnull 263
      // 1fc: goto 20c
      // 1ff: ldc2_w 6591492103265515453
      // 202: lload 2
      // 203: pop2
      // 204: pop2
      // 205: checkcast java/lang/MatchException
      // 208: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 20b: athrow
      // 20c: ifne 578
      // 20f: goto 21f
      // 212: ldc2_w 6591492103265515453
      // 215: lload 2
      // 216: pop2
      // 217: pop2
      // 218: checkcast java/lang/MatchException
      // 21b: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 21e: athrow
      // 21f: aload 1
      // 220: aload 4
      // 222: ifnull 589
      // 225: goto 235
      // 228: ldc2_w 6591492103265515453
      // 22b: lload 2
      // 22c: pop2
      // 22d: pop2
      // 22e: checkcast java/lang/MatchException
      // 231: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 234: athrow
      // 235: ldc2_w 6557539311386762910
      // 238: lload 2
      // 239: pop2
      // 23a: pop2
      // 23b: getfield org/rusherhack/client/impl/Module_C7F15E.Т Lorg/rusherhack/core/setting/BooleanSetting;
      // 23e: ldc2_w 6587582946380460607
      // 241: lload 2
      // 242: pop2
      // 243: pop2
      // 244: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 247: checkcast java/lang/Boolean
      // 24a: ldc2_w 6576541511873862040
      // 24d: lload 2
      // 24e: pop2
      // 24f: pop2
      // 250: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 253: goto 263
      // 256: ldc2_w 6591492103265515453
      // 259: lload 2
      // 25a: pop2
      // 25b: pop2
      // 25c: checkcast java/lang/MatchException
      // 25f: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 262: athrow
      // 263: ifeq 578
      // 266: aload 1
      // 267: aload 4
      // 269: ifnull 589
      // 26c: goto 27c
      // 26f: ldc2_w 6591492103265515453
      // 272: lload 2
      // 273: pop2
      // 274: pop2
      // 275: checkcast java/lang/MatchException
      // 278: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 27b: athrow
      // 27c: ldc2_w 6589763529212901120
      // 27f: lload 2
      // 280: pop2
      // 281: pop2
      // 282: getfield org/rusherhack/client/impl/Module_C7F15E.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 285: ldc2_w 6587582946380460607
      // 288: lload 2
      // 289: pop2
      // 28a: pop2
      // 28b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 28e: ldc2_w 6592411223420648488
      // 291: lload 2
      // 292: pop2
      // 293: pop2
      // 294: getstatic org/rusherhack/client/impl/Enum_99D23D.PACKET Lorg/rusherhack/client/impl/Enum_99D23D;
      // 297: if_acmpeq 578
      // 29a: goto 2aa
      // 29d: ldc2_w 6591492103265515453
      // 2a0: lload 2
      // 2a1: pop2
      // 2a2: pop2
      // 2a3: checkcast java/lang/MatchException
      // 2a6: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2a9: athrow
      // 2aa: aload 1
      // 2ab: ldc2_w 6557539311386762910
      // 2ae: lload 2
      // 2af: pop2
      // 2b0: pop2
      // 2b1: getfield org/rusherhack/client/impl/Module_C7F15E.Т Lorg/rusherhack/core/setting/BooleanSetting;
      // 2b4: ldc2_w 6587582946380460607
      // 2b7: lload 2
      // 2b8: pop2
      // 2b9: pop2
      // 2ba: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2bd: checkcast java/lang/Boolean
      // 2c0: ldc2_w 6576541511873862040
      // 2c3: lload 2
      // 2c4: pop2
      // 2c5: pop2
      // 2c6: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 2c9: aload 4
      // 2cb: ifnull 34c
      // 2ce: goto 2de
      // 2d1: ldc2_w 6591492103265515453
      // 2d4: lload 2
      // 2d5: pop2
      // 2d6: pop2
      // 2d7: checkcast java/lang/MatchException
      // 2da: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2dd: athrow
      // 2de: ifne 338
      // 2e1: goto 2f1
      // 2e4: ldc2_w 6591492103265515453
      // 2e7: lload 2
      // 2e8: pop2
      // 2e9: pop2
      // 2ea: checkcast java/lang/MatchException
      // 2ed: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2f0: athrow
      // 2f1: aload 1
      // 2f2: ldc2_w 6560840332998433001
      // 2f5: lload 2
      // 2f6: pop2
      // 2f7: pop2
      // 2f8: getfield org/rusherhack/client/impl/Module_C7F15E.Ә Lorg/rusherhack/core/setting/BooleanSetting;
      // 2fb: ldc2_w 6587582946380460607
      // 2fe: lload 2
      // 2ff: pop2
      // 300: pop2
      // 301: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 304: checkcast java/lang/Boolean
      // 307: ldc2_w 6576541511873862040
      // 30a: lload 2
      // 30b: pop2
      // 30c: pop2
      // 30d: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 310: aload 4
      // 312: ifnull 350
      // 315: goto 325
      // 318: ldc2_w 6591492103265515453
      // 31b: lload 2
      // 31c: pop2
      // 31d: pop2
      // 31e: checkcast java/lang/MatchException
      // 321: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 324: athrow
      // 325: ifeq 34f
      // 328: goto 338
      // 32b: ldc2_w 6591492103265515453
      // 32e: lload 2
      // 32f: pop2
      // 330: pop2
      // 331: checkcast java/lang/MatchException
      // 334: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 337: athrow
      // 338: bipush 1
      // 339: dup
      // 33a: dup
      // 33b: pop2
      // 33c: goto 34c
      // 33f: ldc2_w 6591492103265515453
      // 342: lload 2
      // 343: pop2
      // 344: pop2
      // 345: checkcast java/lang/MatchException
      // 348: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 34b: athrow
      // 34c: goto 353
      // 34f: bipush 0
      // 350: bipush 1
      // 351: dup
      // 352: pop2
      // 353: istore 0
      // 354: aload 4
      // 356: ifnull 573
      // 359: iload 0
      // 35a: ifeq 558
      // 35d: goto 36d
      // 360: ldc2_w 6591492103265515453
      // 363: lload 2
      // 364: pop2
      // 365: pop2
      // 366: checkcast java/lang/MatchException
      // 369: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 36c: athrow
      // 36d: bipush 1
      // 36e: dup
      // 36f: pop2
      // 370: bipush 1
      // 371: dup
      // 372: pop2
      // 373: aload 4
      // 375: ifnull 573
      // 378: goto 388
      // 37b: ldc2_w 6591492103265515453
      // 37e: lload 2
      // 37f: pop2
      // 380: pop2
      // 381: checkcast java/lang/MatchException
      // 384: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 387: athrow
      // 388: bipush 3
      // 389: bipush 3
      // 38a: ixor
      // 38b: bipush 1
      // 38c: dup
      // 38d: pop2
      // 38e: bipush 3
      // 38f: bipush 3
      // 390: ixor
      // 391: dup_x1
      // 392: dup_x2
      // 393: bipush 1
      // 394: dup
      // 395: pop2
      // 396: ldc2_w 6589666623748411226
      // 399: lload 2
      // 39a: pop2
      // 39b: pop2
      // 39c: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ƣ (ZZZZ)Z
      // 39f: ifeq 558
      // 3a2: goto 3b2
      // 3a5: ldc2_w 6591492103265515453
      // 3a8: lload 2
      // 3a9: pop2
      // 3aa: pop2
      // 3ab: checkcast java/lang/MatchException
      // 3ae: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3b1: athrow
      // 3b2: aload 1
      // 3b3: ldc2_w 6585050718222693404
      // 3b6: lload 2
      // 3b7: pop2
      // 3b8: pop2
      // 3b9: invokevirtual org/rusherhack/client/impl/Module_C7F15E.ԇ ()Z
      // 3bc: aload 4
      // 3be: ifnull 5c2
      // 3c1: goto 3d1
      // 3c4: ldc2_w 6591492103265515453
      // 3c7: lload 2
      // 3c8: pop2
      // 3c9: pop2
      // 3ca: checkcast java/lang/MatchException
      // 3cd: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3d0: athrow
      // 3d1: ifeq 593
      // 3d4: goto 3e4
      // 3d7: ldc2_w 6591492103265515453
      // 3da: lload 2
      // 3db: pop2
      // 3dc: pop2
      // 3dd: checkcast java/lang/MatchException
      // 3e0: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3e3: athrow
      // 3e4: aload 1
      // 3e5: ldc2_w 6589763529212901120
      // 3e8: lload 2
      // 3e9: pop2
      // 3ea: pop2
      // 3eb: getfield org/rusherhack/client/impl/Module_C7F15E.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 3ee: ldc2_w 6587582946380460607
      // 3f1: lload 2
      // 3f2: pop2
      // 3f3: pop2
      // 3f4: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3f7: checkcast org/rusherhack/client/impl/Enum_99D23D
      // 3fa: ldc2_w 6590045003927477823
      // 3fd: lload 2
      // 3fe: pop2
      // 3ff: pop2
      // 400: getstatic org/rusherhack/client/impl/Enum_99D23D.FIREWORK Lorg/rusherhack/client/impl/Enum_99D23D;
      // 403: ldc2_w 6565209867863621601
      // 406: lload 2
      // 407: pop2
      // 408: pop2
      // 409: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 40c: aload 4
      // 40e: ifnull 4ac
      // 411: goto 421
      // 414: ldc2_w 6591492103265515453
      // 417: lload 2
      // 418: pop2
      // 419: pop2
      // 41a: checkcast java/lang/MatchException
      // 41d: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 420: athrow
      // 421: aload 1
      // 422: swap
      // 423: ifeq 475
      // 426: goto 436
      // 429: ldc2_w 6591492103265515453
      // 42c: lload 2
      // 42d: pop2
      // 42e: pop2
      // 42f: checkcast java/lang/MatchException
      // 432: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 435: athrow
      // 436: aload 1
      // 437: ldc2_w 6574725519852558436
      // 43a: lload 2
      // 43b: pop2
      // 43c: pop2
      // 43d: getfield org/rusherhack/client/impl/Module_C7F15E.ͼ Lorg/rusherhack/core/setting/BooleanSetting;
      // 440: ldc2_w 6587582946380460607
      // 443: lload 2
      // 444: pop2
      // 445: pop2
      // 446: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 449: checkcast java/lang/Boolean
      // 44c: ldc2_w 6576541511873862040
      // 44f: lload 2
      // 450: pop2
      // 451: pop2
      // 452: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 455: ldc2_w 6585282277925657152
      // 458: lload 2
      // 459: pop2
      // 45a: pop2
      // 45b: invokevirtual org/rusherhack/client/impl/Module_C7F15E.Ʋ (Z)Z
      // 45e: pop
      // 45f: aload 1
      // 460: aload 4
      // 462: ifnonnull 531
      // 465: goto 475
      // 468: ldc2_w 6591492103265515453
      // 46b: lload 2
      // 46c: pop2
      // 46d: pop2
      // 46e: checkcast java/lang/MatchException
      // 471: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 474: athrow
      // 475: ldc2_w 6589763529212901120
      // 478: lload 2
      // 479: pop2
      // 47a: pop2
      // 47b: getfield org/rusherhack/client/impl/Module_C7F15E.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 47e: ldc2_w 6587582946380460607
      // 481: lload 2
      // 482: pop2
      // 483: pop2
      // 484: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 487: checkcast org/rusherhack/client/impl/Enum_99D23D
      // 48a: ldc2_w 6574684784228467974
      // 48d: lload 2
      // 48e: pop2
      // 48f: pop2
      // 490: getstatic org/rusherhack/client/impl/Enum_99D23D.PITCH_PILOT Lorg/rusherhack/client/impl/Enum_99D23D;
      // 493: ldc2_w 6565209867863621601
      // 496: lload 2
      // 497: pop2
      // 498: pop2
      // 499: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 49c: goto 4ac
      // 49f: ldc2_w 6591492103265515453
      // 4a2: lload 2
      // 4a3: pop2
      // 4a4: pop2
      // 4a5: checkcast java/lang/MatchException
      // 4a8: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4ab: athrow
      // 4ac: aload 4
      // 4ae: ifnull 4de
      // 4b1: ifeq 530
      // 4b4: goto 4c4
      // 4b7: ldc2_w 6591492103265515453
      // 4ba: lload 2
      // 4bb: pop2
      // 4bc: pop2
      // 4bd: checkcast java/lang/MatchException
      // 4c0: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4c3: athrow
      // 4c4: aload 1
      // 4c5: ldc2_w 6560671296956818021
      // 4c8: lload 2
      // 4c9: pop2
      // 4ca: pop2
      // 4cb: invokevirtual org/rusherhack/client/impl/Module_C7F15E.ͻ ()Z
      // 4ce: goto 4de
      // 4d1: ldc2_w 6591492103265515453
      // 4d4: lload 2
      // 4d5: pop2
      // 4d6: pop2
      // 4d7: checkcast java/lang/MatchException
      // 4da: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4dd: athrow
      // 4de: aload 4
      // 4e0: ifnull 52f
      // 4e3: ifeq 530
      // 4e6: goto 4f6
      // 4e9: ldc2_w 6591492103265515453
      // 4ec: lload 2
      // 4ed: pop2
      // 4ee: pop2
      // 4ef: checkcast java/lang/MatchException
      // 4f2: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4f5: athrow
      // 4f6: aload 1
      // 4f7: dup
      // 4f8: ldc2_w 6573416514222507044
      // 4fb: lload 2
      // 4fc: pop2
      // 4fd: pop2
      // 4fe: getfield org/rusherhack/client/impl/Module_C7F15E.ι Lorg/rusherhack/core/setting/BooleanSetting;
      // 501: ldc2_w 6587582946380460607
      // 504: lload 2
      // 505: pop2
      // 506: pop2
      // 507: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 50a: checkcast java/lang/Boolean
      // 50d: ldc2_w 6576541511873862040
      // 510: lload 2
      // 511: pop2
      // 512: pop2
      // 513: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 516: ldc2_w 6585282277925657152
      // 519: lload 2
      // 51a: pop2
      // 51b: pop2
      // 51c: invokevirtual org/rusherhack/client/impl/Module_C7F15E.Ʋ (Z)Z
      // 51f: goto 52f
      // 522: ldc2_w 6591492103265515453
      // 525: lload 2
      // 526: pop2
      // 527: pop2
      // 528: checkcast java/lang/MatchException
      // 52b: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 52e: athrow
      // 52f: pop
      // 530: aload 1
      // 531: sipush 24013
      // 534: ldc2_w 4358344544066247468
      // 537: lload 2
      // 538: lxor
      // 539: pop2
      // 53a: pop
      // 53b: ldc_w "take off"
      // 53e: ldc2_w 6577392966628447312
      // 541: lload 2
      // 542: pop2
      // 543: pop2
      // 544: checkcast java/lang/String
      // 547: ldc2_w 6561255463381191928
      // 54a: lload 2
      // 54b: pop2
      // 54c: pop2
      // 54d: checkcast java/lang/String
      // 550: invokevirtual org/rusherhack/client/impl/Module_C7F15E.ǚ (Ljava/lang/String;)V
      // 553: aload 4
      // 555: ifnonnull 593
      // 558: aload 1
      // 559: fconst_1
      // 55a: ldc2_w 6560252041618800222
      // 55d: lload 2
      // 55e: pop2
      // 55f: pop2
      // 560: putfield org/rusherhack/client/impl/Module_C7F15E.ȯ F
      // 563: goto 573
      // 566: ldc2_w 6591492103265515453
      // 569: lload 2
      // 56a: pop2
      // 56b: pop2
      // 56c: checkcast java/lang/MatchException
      // 56f: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 572: athrow
      // 573: aload 4
      // 575: ifnonnull 593
      // 578: aload 1
      // 579: goto 589
      // 57c: ldc2_w 6591492103265515453
      // 57f: lload 2
      // 580: pop2
      // 581: pop2
      // 582: checkcast java/lang/MatchException
      // 585: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 588: athrow
      // 589: fconst_1
      // 58a: ldc2_w 6560252041618800222
      // 58d: lload 2
      // 58e: pop2
      // 58f: pop2
      // 590: putfield org/rusherhack/client/impl/Module_C7F15E.ȯ F
      // 593: aload 1
      // 594: dup
      // 595: bipush 2
      // 596: bipush 5
      // 597: iand
      // 598: bipush 1
      // 599: dup
      // 59a: pop2
      // 59b: ldc2_w 6590815269120901972
      // 59e: lload 2
      // 59f: pop2
      // 5a0: pop2
      // 5a1: putfield org/rusherhack/client/impl/Module_C7F15E.Ȏ Z
      // 5a4: ldc2_w 6589763529212901120
      // 5a7: lload 2
      // 5a8: pop2
      // 5a9: pop2
      // 5aa: getfield org/rusherhack/client/impl/Module_C7F15E.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 5ad: ldc2_w 6587582946380460607
      // 5b0: lload 2
      // 5b1: pop2
      // 5b2: pop2
      // 5b3: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 5b6: checkcast org/rusherhack/client/impl/Enum_99D23D
      // 5b9: ldc2_w 6558682680064233500
      // 5bc: lload 2
      // 5bd: pop2
      // 5be: pop2
      // 5bf: invokevirtual java/lang/Enum.ordinal ()I
      // 5c2: aload 4
      // 5c4: ifnull 649
      // 5c7: tableswitch 1427 1 5 881 1427 1427 46 1258
      // 5e8: ldc2_w 6591492103265515453
      // 5eb: lload 2
      // 5ec: pop2
      // 5ed: pop2
      // 5ee: checkcast java/lang/MatchException
      // 5f1: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 5f4: athrow
      // 5f5: aload 1
      // 5f6: dup
      // 5f7: ldc2_w 6565184121199216390
      // 5fa: lload 2
      // 5fb: pop2
      // 5fc: pop2
      // 5fd: invokevirtual org/rusherhack/client/impl/Module_C7F15E.r ()Z
      // 600: aload 1
      // 601: dup
      // 602: ldc2_w 6574822700533975697
      // 605: lload 2
      // 606: pop2
      // 607: pop2
      // 608: getfield org/rusherhack/client/impl/Module_C7F15E.ȧ I
      // 60b: swap
      // 60c: ldc2_w 6563032644818744665
      // 60f: lload 2
      // 610: pop2
      // 611: pop2
      // 612: getfield org/rusherhack/client/impl/Module_C7F15E.ʬ Lorg/rusherhack/core/utils/Timer;
      // 615: ldc2_w 6592317000162691645
      // 618: lload 2
      // 619: pop2
      // 61a: pop2
      // 61b: invokevirtual org/rusherhack/core/utils/Timer.getTime ()J
      // 61e: invokedynamic makeConcatWithConstants (ZIJ)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001 \u0001 \u0001" ]
      // 623: ldc2_w 6561255463381191928
      // 626: lload 2
      // 627: pop2
      // 628: pop2
      // 629: checkcast java/lang/String
      // 62c: invokevirtual org/rusherhack/client/impl/Module_C7F15E.ǚ (Ljava/lang/String;)V
      // 62f: aload 1
      // 630: ldc2_w 6574822700533975697
      // 633: lload 2
      // 634: pop2
      // 635: pop2
      // 636: getfield org/rusherhack/client/impl/Module_C7F15E.ȧ I
      // 639: goto 649
      // 63c: ldc2_w 6591492103265515453
      // 63f: lload 2
      // 640: pop2
      // 641: pop2
      // 642: checkcast java/lang/MatchException
      // 645: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 648: athrow
      // 649: aload 4
      // 64b: ifnull 66c
      // 64e: ifle 662
      // 651: goto 661
      // 654: ldc2_w 6591492103265515453
      // 657: lload 2
      // 658: pop2
      // 659: pop2
      // 65a: checkcast java/lang/MatchException
      // 65d: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 660: athrow
      // 661: return
      // 662: aload 1
      // 663: ldc2_w 6589965184821611626
      // 666: lload 2
      // 667: pop2
      // 668: pop2
      // 669: getfield org/rusherhack/client/impl/Module_C7F15E.ð Z
      // 66c: aload 4
      // 66e: ifnull 6d0
      // 671: ifeq 6b5
      // 674: goto 684
      // 677: ldc2_w 6591492103265515453
      // 67a: lload 2
      // 67b: pop2
      // 67c: pop2
      // 67d: checkcast java/lang/MatchException
      // 680: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 683: athrow
      // 684: ldc2_w 6569484920227324886
      // 687: lload 2
      // 688: pop2
      // 689: pop2
      // 68a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 68d: ldc2_w 6585938872793640896
      // 690: lload 2
      // 691: pop2
      // 692: pop2
      // 693: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 696: bipush 4
      // 697: bipush 5
      // 698: ixor
      // 699: dup
      // 69a: dup
      // 69b: pop2
      // 69c: ldc2_w 6591602655494642130
      // 69f: lload 2
      // 6a0: pop2
      // 6a1: pop2
      // 6a2: invokevirtual net/minecraft/class_1309.method_5728 (Z)V
      // 6a5: goto 6b5
      // 6a8: ldc2_w 6591492103265515453
      // 6ab: lload 2
      // 6ac: pop2
      // 6ad: pop2
      // 6ae: checkcast java/lang/MatchException
      // 6b1: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 6b4: athrow
      // 6b5: ldc2_w 6569484920227324886
      // 6b8: lload 2
      // 6b9: pop2
      // 6ba: pop2
      // 6bb: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 6be: ldc2_w 6585938872793640896
      // 6c1: lload 2
      // 6c2: pop2
      // 6c3: pop2
      // 6c4: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 6c7: ldc2_w 6573882545532158558
      // 6ca: lload 2
      // 6cb: pop2
      // 6cc: pop2
      // 6cd: invokevirtual net/minecraft/class_1309.method_6128 ()Z
      // 6d0: aload 4
      // 6d2: ifnull 917
      // 6d5: ifne 8fc
      // 6d8: goto 6e8
      // 6db: ldc2_w 6591492103265515453
      // 6de: lload 2
      // 6df: pop2
      // 6e0: pop2
      // 6e1: checkcast java/lang/MatchException
      // 6e4: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 6e7: athrow
      // 6e8: aload 1
      // 6e9: ldc2_w 6560840332998433001
      // 6ec: lload 2
      // 6ed: pop2
      // 6ee: pop2
      // 6ef: getfield org/rusherhack/client/impl/Module_C7F15E.Ә Lorg/rusherhack/core/setting/BooleanSetting;
      // 6f2: ldc2_w 6587582946380460607
      // 6f5: lload 2
      // 6f6: pop2
      // 6f7: pop2
      // 6f8: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 6fb: checkcast java/lang/Boolean
      // 6fe: ldc2_w 6576541511873862040
      // 701: lload 2
      // 702: pop2
      // 703: pop2
      // 704: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 707: aload 4
      // 709: ifnull 917
      // 70c: goto 71c
      // 70f: ldc2_w 6591492103265515453
      // 712: lload 2
      // 713: pop2
      // 714: pop2
      // 715: checkcast java/lang/MatchException
      // 718: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 71b: athrow
      // 71c: ifeq 8fc
      // 71f: goto 72f
      // 722: ldc2_w 6591492103265515453
      // 725: lload 2
      // 726: pop2
      // 727: pop2
      // 728: checkcast java/lang/MatchException
      // 72b: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 72e: athrow
      // 72f: ldc2_w 6569484920227324886
      // 732: lload 2
      // 733: pop2
      // 734: pop2
      // 735: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 738: ldc2_w 6585938872793640896
      // 73b: lload 2
      // 73c: pop2
      // 73d: pop2
      // 73e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 741: ldc2_w 6562082228678021971
      // 744: lload 2
      // 745: pop2
      // 746: pop2
      // 747: invokevirtual net/minecraft/class_1297.method_24828 ()Z
      // 74a: aload 4
      // 74c: ifnull 848
      // 74f: goto 75f
      // 752: ldc2_w 6591492103265515453
      // 755: lload 2
      // 756: pop2
      // 757: pop2
      // 758: checkcast java/lang/MatchException
      // 75b: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 75e: athrow
      // 75f: ifeq 812
      // 762: goto 772
      // 765: ldc2_w 6591492103265515453
      // 768: lload 2
      // 769: pop2
      // 76a: pop2
      // 76b: checkcast java/lang/MatchException
      // 76e: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 771: athrow
      // 772: aload 1
      // 773: ldc2_w 6563032644818744665
      // 776: lload 2
      // 777: pop2
      // 778: pop2
      // 779: getfield org/rusherhack/client/impl/Module_C7F15E.ʬ Lorg/rusherhack/core/utils/Timer;
      // 77c: ldc2_w 500.0
      // 77f: ldc2_w 6562253562668379233
      // 782: lload 2
      // 783: pop2
      // 784: pop2
      // 785: invokevirtual org/rusherhack/core/utils/Timer.passed (D)Z
      // 788: aload 4
      // 78a: ifnull 848
      // 78d: goto 79d
      // 790: ldc2_w 6591492103265515453
      // 793: lload 2
      // 794: pop2
      // 795: pop2
      // 796: checkcast java/lang/MatchException
      // 799: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 79c: athrow
      // 79d: ifeq 812
      // 7a0: goto 7b0
      // 7a3: ldc2_w 6591492103265515453
      // 7a6: lload 2
      // 7a7: pop2
      // 7a8: pop2
      // 7a9: checkcast java/lang/MatchException
      // 7ac: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 7af: athrow
      // 7b0: sipush 5160
      // 7b3: ldc2_w 6285645244161985720
      // 7b6: lload 2
      // 7b7: lxor
      // 7b8: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7bd: aload 1
      // 7be: dup_x1
      // 7bf: bipush 3
      // 7c0: bipush 3
      // 7c1: ixor
      // 7c2: bipush 3
      // 7c3: bipush 1
      // 7c4: ishr
      // 7c5: aload 1
      // 7c6: dup_x1
      // 7c7: ldc2_w 6563032644818744665
      // 7ca: lload 2
      // 7cb: pop2
      // 7cc: pop2
      // 7cd: getfield org/rusherhack/client/impl/Module_C7F15E.ʬ Lorg/rusherhack/core/utils/Timer;
      // 7d0: ldc2_w 6589534554965668350
      // 7d3: lload 2
      // 7d4: pop2
      // 7d5: pop2
      // 7d6: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 7d9: bipush 1
      // 7da: dup
      // 7db: pop2
      // 7dc: ldc2_w 6563298503094527639
      // 7df: lload 2
      // 7e0: pop2
      // 7e1: pop2
      // 7e2: putfield org/rusherhack/client/impl/Module_C7F15E.Ò Z
      // 7e5: bipush 1
      // 7e6: dup
      // 7e7: pop2
      // 7e8: ldc2_w 6592470364400444123
      // 7eb: lload 2
      // 7ec: pop2
      // 7ed: pop2
      // 7ee: putfield org/rusherhack/client/impl/Module_C7F15E.Ľ Z
      // 7f1: bipush 1
      // 7f2: dup
      // 7f3: pop2
      // 7f4: ldc2_w 6561984497228379172
      // 7f7: lload 2
      // 7f8: pop2
      // 7f9: pop2
      // 7fa: putfield org/rusherhack/client/impl/Module_C7F15E.փ I
      // 7fd: aload 4
      // 7ff: ifnonnull 8fc
      // 802: goto 812
      // 805: ldc2_w 6591492103265515453
      // 808: lload 2
      // 809: pop2
      // 80a: pop2
      // 80b: checkcast java/lang/MatchException
      // 80e: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 811: athrow
      // 812: ldc2_w 6569484920227324886
      // 815: lload 2
      // 816: pop2
      // 817: pop2
      // 818: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 81b: ldc2_w 6585938872793640896
      // 81e: lload 2
      // 81f: pop2
      // 820: pop2
      // 821: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 824: ldc2_w 6573650151453957109
      // 827: lload 2
      // 828: pop2
      // 829: pop2
      // 82a: invokevirtual net/minecraft/class_1297.method_18798 ()Lnet/minecraft/class_243;
      // 82d: ldc2_w 6576874433116694370
      // 830: lload 2
      // 831: pop2
      // 832: pop2
      // 833: getfield net/minecraft/class_243.field_1351 D
      // 836: dconst_0
      // 837: dcmpg
      // 838: goto 848
      // 83b: ldc2_w 6591492103265515453
      // 83e: lload 2
      // 83f: pop2
      // 840: pop2
      // 841: checkcast java/lang/MatchException
      // 844: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 847: athrow
      // 848: aload 4
      // 84a: ifnull 917
      // 84d: ifge 8fc
      // 850: goto 860
      // 853: ldc2_w 6591492103265515453
      // 856: lload 2
      // 857: pop2
      // 858: pop2
      // 859: checkcast java/lang/MatchException
      // 85c: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 85f: athrow
      // 860: ldc2_w 6569484920227324886
      // 863: lload 2
      // 864: pop2
      // 865: pop2
      // 866: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 869: ldc2_w 6585938872793640896
      // 86c: lload 2
      // 86d: pop2
      // 86e: pop2
      // 86f: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 872: ldc2_w 6586602486437018423
      // 875: lload 2
      // 876: pop2
      // 877: pop2
      // 878: invokevirtual net/minecraft/class_1657.method_23668 ()Z
      // 87b: aload 4
      // 87d: ifnull 917
      // 880: goto 890
      // 883: ldc2_w 6591492103265515453
      // 886: lload 2
      // 887: pop2
      // 888: pop2
      // 889: checkcast java/lang/MatchException
      // 88c: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 88f: athrow
      // 890: ifeq 8fc
      // 893: goto 8a3
      // 896: ldc2_w 6591492103265515453
      // 899: lload 2
      // 89a: pop2
      // 89b: pop2
      // 89c: checkcast java/lang/MatchException
      // 89f: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 8a2: athrow
      // 8a3: ldc2_w 6569484920227324886
      // 8a6: lload 2
      // 8a7: pop2
      // 8a8: pop2
      // 8a9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 8ac: ldc2_w 6585938872793640896
      // 8af: lload 2
      // 8b0: pop2
      // 8b1: pop2
      // 8b2: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 8b5: ldc2_w 6571940414461326303
      // 8b8: lload 2
      // 8b9: pop2
      // 8ba: pop2
      // 8bb: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 8be: new net/minecraft/class_2848
      // 8c1: dup
      // 8c2: ldc2_w 6569484920227324886
      // 8c5: lload 2
      // 8c6: pop2
      // 8c7: pop2
      // 8c8: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 8cb: ldc2_w 6585938872793640896
      // 8ce: lload 2
      // 8cf: pop2
      // 8d0: pop2
      // 8d1: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 8d4: ldc2_w 6592106014084161239
      // 8d7: lload 2
      // 8d8: pop2
      // 8d9: pop2
      // 8da: getstatic net/minecraft/class_2848$class_2849.field_12982 Lnet/minecraft/class_2848$class_2849;
      // 8dd: invokespecial net/minecraft/class_2848.<init> (Lnet/minecraft/class_1297;Lnet/minecraft/class_2848$class_2849;)V
      // 8e0: ldc2_w 6587651020394375328
      // 8e3: lload 2
      // 8e4: pop2
      // 8e5: pop2
      // 8e6: checkcast net/minecraft/class_2596
      // 8e9: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 8ec: goto 8fc
      // 8ef: ldc2_w 6591492103265515453
      // 8f2: lload 2
      // 8f3: pop2
      // 8f4: pop2
      // 8f5: checkcast java/lang/MatchException
      // 8f8: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 8fb: athrow
      // 8fc: ldc2_w 6569484920227324886
      // 8ff: lload 2
      // 900: pop2
      // 901: pop2
      // 902: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 905: ldc2_w 6585938872793640896
      // 908: lload 2
      // 909: pop2
      // 90a: pop2
      // 90b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 90e: ldc2_w 6562082228678021971
      // 911: lload 2
      // 912: pop2
      // 913: pop2
      // 914: invokevirtual net/minecraft/class_1297.method_24828 ()Z
      // 917: ifeq b5a
      // 91a: aload 1
      // 91b: bipush 3
      // 91c: bipush 2
      // 91d: ishr
      // 91e: bipush 1
      // 91f: dup
      // 920: pop2
      // 921: ldc2_w 6563189262494221715
      // 924: lload 2
      // 925: pop2
      // 926: pop2
      // 927: putfield org/rusherhack/client/impl/Module_C7F15E.ù Z
      // 92a: return
      // 92b: ldc2_w 6591492103265515453
      // 92e: lload 2
      // 92f: pop2
      // 930: pop2
      // 931: checkcast java/lang/MatchException
      // 934: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 937: athrow
      // 938: ldc2_w 6569484920227324886
      // 93b: lload 2
      // 93c: pop2
      // 93d: pop2
      // 93e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 941: bipush 0
      // 942: ifne aae
      // 945: ldc2_w 6585938872793640896
      // 948: lload 2
      // 949: pop2
      // 94a: pop2
      // 94b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 94e: ldc2_w 6573882545532158558
      // 951: lload 2
      // 952: pop2
      // 953: pop2
      // 954: invokevirtual net/minecraft/class_1309.method_6128 ()Z
      // 957: aload 4
      // 959: ifnull 99f
      // 95c: goto 96c
      // 95f: ldc2_w 6591492103265515453
      // 962: lload 2
      // 963: pop2
      // 964: pop2
      // 965: checkcast java/lang/MatchException
      // 968: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 96b: athrow
      // 96c: ifne 980
      // 96f: goto 97f
      // 972: ldc2_w 6591492103265515453
      // 975: lload 2
      // 976: pop2
      // 977: pop2
      // 978: checkcast java/lang/MatchException
      // 97b: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 97e: athrow
      // 97f: return
      // 980: aload 1
      // 981: ldc2_w 6574344158048610202
      // 984: lload 2
      // 985: pop2
      // 986: pop2
      // 987: getfield org/rusherhack/client/impl/Module_C7F15E.å Lorg/rusherhack/core/setting/EnumSetting;
      // 98a: ldc2_w 6587582946380460607
      // 98d: lload 2
      // 98e: pop2
      // 98f: pop2
      // 990: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 993: checkcast org/rusherhack/client/impl/Enum_D3F810
      // 996: ldc2_w 6573516727000383445
      // 999: lload 2
      // 99a: pop2
      // 99b: pop2
      // 99c: invokevirtual java/lang/Enum.ordinal ()I
      // 99f: aload 4
      // 9a1: ifnull a5e
      // 9a4: lookupswitch 41 2 0 64 1 135
      // 9c0: ldc2_w 6591492103265515453
      // 9c3: lload 2
      // 9c4: pop2
      // 9c5: pop2
      // 9c6: checkcast java/lang/MatchException
      // 9c9: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 9cc: athrow
      // 9cd: new java/lang/MatchException
      // 9d0: dup
      // 9d1: aconst_null
      // 9d2: dup
      // 9d3: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 9d6: athrow
      // 9d7: ldc2_w 6591492103265515453
      // 9da: lload 2
      // 9db: pop2
      // 9dc: pop2
      // 9dd: checkcast java/lang/MatchException
      // 9e0: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 9e3: athrow
      // 9e4: aload 1
      // 9e5: bipush 0
      // 9e6: ifne a1b
      // 9e9: ldc2_w 6558194468221279395
      // 9ec: lload 2
      // 9ed: pop2
      // 9ee: pop2
      // 9ef: invokevirtual org/rusherhack/client/impl/Module_C7F15E.ȷ ()Z
      // 9f2: ifne b5a
      // 9f5: goto a05
      // 9f8: ldc2_w 6591492103265515453
      // 9fb: lload 2
      // 9fc: pop2
      // 9fd: pop2
      // 9fe: checkcast java/lang/MatchException
      // a01: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // a04: athrow
      // a05: aload 1
      // a06: aload 4
      // a08: ifnonnull a62
      // a0b: goto a1b
      // a0e: ldc2_w 6591492103265515453
      // a11: lload 2
      // a12: pop2
      // a13: pop2
      // a14: checkcast java/lang/MatchException
      // a17: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // a1a: athrow
      // a1b: goto 9e5
      // a1e: ldc2_w 6591492103265515453
      // a21: lload 2
      // a22: pop2
      // a23: pop2
      // a24: checkcast java/lang/MatchException
      // a27: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // a2a: athrow
      // a2b: aload 1
      // a2c: dup
      // a2d: ldc2_w 6560102414409037496
      // a30: lload 2
      // a31: pop2
      // a32: pop2
      // a33: getfield org/rusherhack/client/impl/Module_C7F15E.Ŀ Lorg/rusherhack/core/utils/Timer;
      // a36: swap
      // a37: ldc2_w 6560953707361034187
      // a3a: lload 2
      // a3b: pop2
      // a3c: pop2
      // a3d: getfield org/rusherhack/client/impl/Module_C7F15E.Ɣ Lorg/rusherhack/core/setting/NumberSetting;
      // a40: ldc2_w 6587582946380460607
      // a43: lload 2
      // a44: pop2
      // a45: pop2
      // a46: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // a49: checkcast java/lang/Integer
      // a4c: ldc2_w 6565102397379090545
      // a4f: lload 2
      // a50: pop2
      // a51: pop2
      // a52: invokevirtual java/lang/Integer.intValue ()I
      // a55: ldc2_w 6591984075574507726
      // a58: lload 2
      // a59: pop2
      // a5a: pop2
      // a5b: invokevirtual org/rusherhack/core/utils/Timer.ticksPassed (I)Z
      // a5e: ifeq b5a
      // a61: aload 1
      // a62: aload 1
      // a63: ldc2_w 6574725519852558436
      // a66: lload 2
      // a67: pop2
      // a68: pop2
      // a69: getfield org/rusherhack/client/impl/Module_C7F15E.ͼ Lorg/rusherhack/core/setting/BooleanSetting;
      // a6c: ldc2_w 6587582946380460607
      // a6f: lload 2
      // a70: pop2
      // a71: pop2
      // a72: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // a75: checkcast java/lang/Boolean
      // a78: ldc2_w 6576541511873862040
      // a7b: lload 2
      // a7c: pop2
      // a7d: pop2
      // a7e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // a81: ldc2_w 6585282277925657152
      // a84: lload 2
      // a85: pop2
      // a86: pop2
      // a87: invokevirtual org/rusherhack/client/impl/Module_C7F15E.Ʋ (Z)Z
      // a8a: ifeq b5a
      // a8d: aload 1
      // a8e: ldc2_w 6560102414409037496
      // a91: lload 2
      // a92: pop2
      // a93: pop2
      // a94: getfield org/rusherhack/client/impl/Module_C7F15E.Ŀ Lorg/rusherhack/core/utils/Timer;
      // a97: ldc2_w 6589534554965668350
      // a9a: lload 2
      // a9b: pop2
      // a9c: pop2
      // a9d: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // aa0: return
      // aa1: ldc2_w 6591492103265515453
      // aa4: lload 2
      // aa5: pop2
      // aa6: pop2
      // aa7: checkcast java/lang/MatchException
      // aaa: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // aad: athrow
      // aae: goto 941
      // ab1: ldc2_w 6569484920227324886
      // ab4: lload 2
      // ab5: pop2
      // ab6: pop2
      // ab7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // aba: ldc2_w 6585938872793640896
      // abd: lload 2
      // abe: pop2
      // abf: pop2
      // ac0: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // ac3: ldc2_w 6573882545532158558
      // ac6: lload 2
      // ac7: pop2
      // ac8: pop2
      // ac9: invokevirtual net/minecraft/class_1309.method_6128 ()Z
      // acc: aload 4
      // ace: ifnull b08
      // ad1: ifeq b5a
      // ad4: goto ae4
      // ad7: ldc2_w 6591492103265515453
      // ada: lload 2
      // adb: pop2
      // adc: pop2
      // add: checkcast java/lang/MatchException
      // ae0: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // ae3: athrow
      // ae4: aload 1
      // ae5: dup
      // ae6: ldc2_w 6591048229775852463
      // ae9: lload 2
      // aea: pop2
      // aeb: pop2
      // aec: invokevirtual org/rusherhack/client/impl/Module_C7F15E.ӏ ()V
      // aef: ldc2_w 6560671296956818021
      // af2: lload 2
      // af3: pop2
      // af4: pop2
      // af5: invokevirtual org/rusherhack/client/impl/Module_C7F15E.ͻ ()Z
      // af8: goto b08
      // afb: ldc2_w 6591492103265515453
      // afe: lload 2
      // aff: pop2
      // b00: pop2
      // b01: checkcast java/lang/MatchException
      // b04: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // b07: athrow
      // b08: aload 4
      // b0a: ifnull b59
      // b0d: ifeq b5a
      // b10: goto b20
      // b13: ldc2_w 6591492103265515453
      // b16: lload 2
      // b17: pop2
      // b18: pop2
      // b19: checkcast java/lang/MatchException
      // b1c: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // b1f: athrow
      // b20: aload 1
      // b21: dup
      // b22: ldc2_w 6573416514222507044
      // b25: lload 2
      // b26: pop2
      // b27: pop2
      // b28: getfield org/rusherhack/client/impl/Module_C7F15E.ι Lorg/rusherhack/core/setting/BooleanSetting;
      // b2b: ldc2_w 6587582946380460607
      // b2e: lload 2
      // b2f: pop2
      // b30: pop2
      // b31: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // b34: checkcast java/lang/Boolean
      // b37: ldc2_w 6576541511873862040
      // b3a: lload 2
      // b3b: pop2
      // b3c: pop2
      // b3d: invokevirtual java/lang/Boolean.booleanValue ()Z
      // b40: ldc2_w 6585282277925657152
      // b43: lload 2
      // b44: pop2
      // b45: pop2
      // b46: invokevirtual org/rusherhack/client/impl/Module_C7F15E.Ʋ (Z)Z
      // b49: goto b59
      // b4c: ldc2_w 6591492103265515453
      // b4f: lload 2
      // b50: pop2
      // b51: pop2
      // b52: checkcast java/lang/MatchException
      // b55: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // b58: athrow
      // b59: pop
      // b5a: return
   }

   @Subscribe(
      stage = Stage.ALL
   )
   private void ѡ(C_72D21F param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_C7F15E.a J
      // 003: ldc2_w 66637520241566
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 4900032154194148256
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
      // 018: ldc2_w 4903817394502419267
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual org/rusherhack/core/event/type/Event.getStage ()Lorg/rusherhack/core/event/stage/Stage;
      // 021: ldc2_w 4905653258088466276
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: getstatic org/rusherhack/core/event/stage/Stage.ON Lorg/rusherhack/core/event/stage/Stage;
      // 02a: ldc2_w 4920869432645550772
      // 02d: lload 2
      // 02e: pop2
      // 02f: pop2
      // 030: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 033: aload 4
      // 035: ifnull 2d3
      // 038: ifeq 2b8
      // 03b: goto 04b
      // 03e: ldc2_w 4904101136488917194
      // 041: lload 2
      // 042: pop2
      // 043: pop2
      // 044: checkcast java/lang/MatchException
      // 047: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 04a: athrow
      // 04b: aload 1
      // 04c: ldc2_w 4901317314754062455
      // 04f: lload 2
      // 050: pop2
      // 051: pop2
      // 052: getfield org/rusherhack/client/impl/Module_C7F15E.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 055: ldc2_w 4908003219562671432
      // 058: lload 2
      // 059: pop2
      // 05a: pop2
      // 05b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 05e: checkcast org/rusherhack/client/impl/Enum_99D23D
      // 061: ldc2_w 4900962057513366618
      // 064: lload 2
      // 065: pop2
      // 066: pop2
      // 067: getstatic org/rusherhack/client/impl/Enum_99D23D.BOUNCE Lorg/rusherhack/client/impl/Enum_99D23D;
      // 06a: ldc2_w 4930103153124860054
      // 06d: lload 2
      // 06e: pop2
      // 06f: pop2
      // 070: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 073: aload 4
      // 075: ifnull 2d3
      // 078: goto 088
      // 07b: ldc2_w 4904101136488917194
      // 07e: lload 2
      // 07f: pop2
      // 080: pop2
      // 081: checkcast java/lang/MatchException
      // 084: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 087: athrow
      // 088: ifeq 2b8
      // 08b: goto 09b
      // 08e: ldc2_w 4904101136488917194
      // 091: lload 2
      // 092: pop2
      // 093: pop2
      // 094: checkcast java/lang/MatchException
      // 097: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 09a: athrow
      // 09b: aload 1
      // 09c: aload 4
      // 09e: ifnull 2a4
      // 0a1: goto 0b1
      // 0a4: ldc2_w 4904101136488917194
      // 0a7: lload 2
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: checkcast java/lang/MatchException
      // 0ad: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b0: athrow
      // 0b1: ldc2_w 4900817232002011933
      // 0b4: lload 2
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: getfield org/rusherhack/client/impl/Module_C7F15E.ð Z
      // 0ba: ifeq 2a3
      // 0bd: goto 0cd
      // 0c0: ldc2_w 4904101136488917194
      // 0c3: lload 2
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: checkcast java/lang/MatchException
      // 0c9: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0cc: athrow
      // 0cd: aload 0
      // 0ce: ldc2_w 4904302611536714624
      // 0d1: lload 2
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: invokevirtual org/rusherhack/client/impl/events/game/C_72D21F.m ()Z
      // 0d7: aload 4
      // 0d9: ifnull 12e
      // 0dc: goto 0ec
      // 0df: ldc2_w 4904101136488917194
      // 0e2: lload 2
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: checkcast java/lang/MatchException
      // 0e8: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0eb: athrow
      // 0ec: ifne 2a3
      // 0ef: goto 0ff
      // 0f2: ldc2_w 4904101136488917194
      // 0f5: lload 2
      // 0f6: pop2
      // 0f7: pop2
      // 0f8: checkcast java/lang/MatchException
      // 0fb: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0fe: athrow
      // 0ff: aload 1
      // 100: aload 4
      // 102: ifnull 2a4
      // 105: goto 115
      // 108: ldc2_w 4904101136488917194
      // 10b: lload 2
      // 10c: pop2
      // 10d: pop2
      // 10e: checkcast java/lang/MatchException
      // 111: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 114: athrow
      // 115: ldc2_w 4920472092680164838
      // 118: lload 2
      // 119: pop2
      // 11a: pop2
      // 11b: getfield org/rusherhack/client/impl/Module_C7F15E.ȧ I
      // 11e: goto 12e
      // 121: ldc2_w 4904101136488917194
      // 124: lload 2
      // 125: pop2
      // 126: pop2
      // 127: checkcast java/lang/MatchException
      // 12a: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 12d: athrow
      // 12e: ifgt 2a3
      // 131: bipush 1
      // 132: dup
      // 133: pop2
      // 134: aload 4
      // 136: ifnull 2b7
      // 139: goto 149
      // 13c: ldc2_w 4904101136488917194
      // 13f: lload 2
      // 140: pop2
      // 141: pop2
      // 142: checkcast java/lang/MatchException
      // 145: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 148: athrow
      // 149: bipush 3
      // 14a: bipush 4
      // 14b: iand
      // 14c: bipush 1
      // 14d: dup
      // 14e: pop2
      // 14f: bipush 5
      // 150: bipush 3
      // 151: ishr
      // 152: bipush 4
      // 153: bipush 5
      // 154: ixor
      // 155: dup_x2
      // 156: dup
      // 157: pop2
      // 158: bipush 3
      // 159: bipush 5
      // 15a: iand
      // 15b: dup
      // 15c: dup
      // 15d: pop2
      // 15e: ldc2_w 4901116805007380525
      // 161: lload 2
      // 162: pop2
      // 163: pop2
      // 164: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ƣ (ZZZZ)Z
      // 167: ifeq 2a3
      // 16a: goto 17a
      // 16d: ldc2_w 4904101136488917194
      // 170: lload 2
      // 171: pop2
      // 172: pop2
      // 173: checkcast java/lang/MatchException
      // 176: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 179: athrow
      // 17a: ldc2_w 4925828170084744353
      // 17d: lload 2
      // 17e: pop2
      // 17f: pop2
      // 180: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 183: ldc2_w 4905129900704346295
      // 186: lload 2
      // 187: pop2
      // 188: pop2
      // 189: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 18c: ldc2_w 4931952913775491993
      // 18f: lload 2
      // 190: pop2
      // 191: pop2
      // 192: invokevirtual net/minecraft/class_1657.method_23669 ()V
      // 195: aload 4
      // 197: ifnull 2b7
      // 19a: goto 1aa
      // 19d: ldc2_w 4904101136488917194
      // 1a0: lload 2
      // 1a1: pop2
      // 1a2: pop2
      // 1a3: checkcast java/lang/MatchException
      // 1a6: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1a9: athrow
      // 1aa: ldc2_w 4925828170084744353
      // 1ad: lload 2
      // 1ae: pop2
      // 1af: pop2
      // 1b0: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1b3: ldc2_w 4919687423544516807
      // 1b6: lload 2
      // 1b7: pop2
      // 1b8: pop2
      // 1b9: invokevirtual net/minecraft/class_310.method_1542 ()Z
      // 1bc: ifne 2a3
      // 1bf: goto 1cf
      // 1c2: ldc2_w 4904101136488917194
      // 1c5: lload 2
      // 1c6: pop2
      // 1c7: pop2
      // 1c8: checkcast java/lang/MatchException
      // 1cb: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1ce: athrow
      // 1cf: aload 1
      // 1d0: ldc2_w 4901206468634569743
      // 1d3: lload 2
      // 1d4: pop2
      // 1d5: pop2
      // 1d6: getfield org/rusherhack/client/impl/Module_C7F15E.Ƿ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1d9: ldc2_w 4908003219562671432
      // 1dc: lload 2
      // 1dd: pop2
      // 1de: pop2
      // 1df: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1e2: checkcast java/lang/Boolean
      // 1e5: ldc2_w 4914518510630471407
      // 1e8: lload 2
      // 1e9: pop2
      // 1ea: pop2
      // 1eb: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1ee: ifeq 25a
      // 1f1: goto 201
      // 1f4: ldc2_w 4904101136488917194
      // 1f7: lload 2
      // 1f8: pop2
      // 1f9: pop2
      // 1fa: checkcast java/lang/MatchException
      // 1fd: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 200: athrow
      // 201: ldc2_w 4925828170084744353
      // 204: lload 2
      // 205: pop2
      // 206: pop2
      // 207: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 20a: ldc2_w 4905129900704346295
      // 20d: lload 2
      // 20e: pop2
      // 20f: pop2
      // 210: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 213: ldc2_w 4918856418350345384
      // 216: lload 2
      // 217: pop2
      // 218: pop2
      // 219: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 21c: new net/minecraft/class_2848
      // 21f: dup
      // 220: ldc2_w 4925828170084744353
      // 223: lload 2
      // 224: pop2
      // 225: pop2
      // 226: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 229: ldc2_w 4905129900704346295
      // 22c: lload 2
      // 22d: pop2
      // 22e: pop2
      // 22f: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 232: ldc2_w 4903483602867569056
      // 235: lload 2
      // 236: pop2
      // 237: pop2
      // 238: getstatic net/minecraft/class_2848$class_2849.field_12982 Lnet/minecraft/class_2848$class_2849;
      // 23b: invokespecial net/minecraft/class_2848.<init> (Lnet/minecraft/class_1297;Lnet/minecraft/class_2848$class_2849;)V
      // 23e: ldc2_w 4907648804912936919
      // 241: lload 2
      // 242: pop2
      // 243: pop2
      // 244: checkcast net/minecraft/class_2596
      // 247: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 24a: goto 25a
      // 24d: ldc2_w 4904101136488917194
      // 250: lload 2
      // 251: pop2
      // 252: pop2
      // 253: checkcast java/lang/MatchException
      // 256: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 259: athrow
      // 25a: ldc2_w 4925828170084744353
      // 25d: lload 2
      // 25e: pop2
      // 25f: pop2
      // 260: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 263: ldc2_w 4905129900704346295
      // 266: lload 2
      // 267: pop2
      // 268: pop2
      // 269: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 26c: ldc2_w 4918856418350345384
      // 26f: lload 2
      // 270: pop2
      // 271: pop2
      // 272: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 275: new net/minecraft/class_2848
      // 278: dup
      // 279: ldc2_w 4925828170084744353
      // 27c: lload 2
      // 27d: pop2
      // 27e: pop2
      // 27f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 282: ldc2_w 4905129900704346295
      // 285: lload 2
      // 286: pop2
      // 287: pop2
      // 288: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 28b: ldc2_w 4903483602867569056
      // 28e: lload 2
      // 28f: pop2
      // 290: pop2
      // 291: getstatic net/minecraft/class_2848$class_2849.field_12982 Lnet/minecraft/class_2848$class_2849;
      // 294: invokespecial net/minecraft/class_2848.<init> (Lnet/minecraft/class_1297;Lnet/minecraft/class_2848$class_2849;)V
      // 297: ldc2_w 4907648804912936919
      // 29a: lload 2
      // 29b: pop2
      // 29c: pop2
      // 29d: checkcast net/minecraft/class_2596
      // 2a0: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 2a3: aload 1
      // 2a4: aload 0
      // 2a5: ldc2_w 4904302611536714624
      // 2a8: lload 2
      // 2a9: pop2
      // 2aa: pop2
      // 2ab: invokevirtual org/rusherhack/client/impl/events/game/C_72D21F.m ()Z
      // 2ae: ldc2_w 4900817232002011933
      // 2b1: lload 2
      // 2b2: pop2
      // 2b3: pop2
      // 2b4: putfield org/rusherhack/client/impl/Module_C7F15E.ð Z
      // 2b7: return
      // 2b8: ldc2_w 4925828170084744353
      // 2bb: lload 2
      // 2bc: pop2
      // 2bd: pop2
      // 2be: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2c1: ldc2_w 4905129900704346295
      // 2c4: lload 2
      // 2c5: pop2
      // 2c6: pop2
      // 2c7: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2ca: ldc2_w 4928699548193115172
      // 2cd: lload 2
      // 2ce: pop2
      // 2cf: pop2
      // 2d0: invokevirtual net/minecraft/class_1297.method_24828 ()Z
      // 2d3: aload 4
      // 2d5: ifnull 323
      // 2d8: ifne 346
      // 2db: goto 2eb
      // 2de: ldc2_w 4904101136488917194
      // 2e1: lload 2
      // 2e2: pop2
      // 2e3: pop2
      // 2e4: checkcast java/lang/MatchException
      // 2e7: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2ea: athrow
      // 2eb: aload 1
      // 2ec: ldc2_w 4901317314754062455
      // 2ef: lload 2
      // 2f0: pop2
      // 2f1: pop2
      // 2f2: getfield org/rusherhack/client/impl/Module_C7F15E.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 2f5: ldc2_w 4908003219562671432
      // 2f8: lload 2
      // 2f9: pop2
      // 2fa: pop2
      // 2fb: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2fe: checkcast org/rusherhack/client/impl/Enum_99D23D
      // 301: ldc2_w 4903155767573816159
      // 304: lload 2
      // 305: pop2
      // 306: pop2
      // 307: getstatic org/rusherhack/client/impl/Enum_99D23D.PACKET Lorg/rusherhack/client/impl/Enum_99D23D;
      // 30a: ldc2_w 4930103153124860054
      // 30d: lload 2
      // 30e: pop2
      // 30f: pop2
      // 310: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 313: goto 323
      // 316: ldc2_w 4904101136488917194
      // 319: lload 2
      // 31a: pop2
      // 31b: pop2
      // 31c: checkcast java/lang/MatchException
      // 31f: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 322: athrow
      // 323: ifeq 346
      // 326: aload 0
      // 327: bipush 2
      // 328: bipush 3
      // 329: ixor
      // 32a: dup
      // 32b: dup
      // 32c: pop2
      // 32d: ldc2_w 4906725340974039611
      // 330: lload 2
      // 331: pop2
      // 332: pop2
      // 333: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 336: goto 346
      // 339: ldc2_w 4904101136488917194
      // 33c: lload 2
      // 33d: pop2
      // 33e: pop2
      // 33f: checkcast java/lang/MatchException
      // 342: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 345: athrow
      // 346: return
   }

   @Subscribe(
      stage = Stage.ALL
   )
   private void ӗ(EventPacket$Send param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_C7F15E.a J
      // 003: ldc2_w 89948877261989
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -3802440933591321445
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 1
      // 017: ldc2_w -3786352291302971173
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 020: dup
      // 021: astore 0
      // 022: aload 4
      // 024: ifnull 04e
      // 027: instanceof net/minecraft/class_2848
      // 02a: ifeq 19d
      // 02d: goto 03d
      // 030: ldc2_w -3803937129430816783
      // 033: lload 2
      // 034: pop2
      // 035: pop2
      // 036: checkcast java/lang/MatchException
      // 039: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 03c: athrow
      // 03d: aload 0
      // 03e: goto 04e
      // 041: ldc2_w -3803937129430816783
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast java/lang/MatchException
      // 04a: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 04d: athrow
      // 04e: checkcast net/minecraft/class_2848
      // 051: ldc2_w -3808258617832065352
      // 054: lload 2
      // 055: pop2
      // 056: pop2
      // 057: invokevirtual net/minecraft/class_2848.method_12365 ()Lnet/minecraft/class_2848$class_2849;
      // 05a: ldc2_w -3803359090163954021
      // 05d: lload 2
      // 05e: pop2
      // 05f: pop2
      // 060: getstatic net/minecraft/class_2848$class_2849.field_12982 Lnet/minecraft/class_2848$class_2849;
      // 063: if_acmpne 19d
      // 066: aload 1
      // 067: ldc2_w -3803652012094305160
      // 06a: lload 2
      // 06b: pop2
      // 06c: pop2
      // 06d: invokevirtual org/rusherhack/core/event/type/Event.getStage ()Lorg/rusherhack/core/event/stage/Stage;
      // 070: ldc2_w -3792088975329155372
      // 073: lload 2
      // 074: pop2
      // 075: pop2
      // 076: getstatic org/rusherhack/core/event/stage/Stage.PRE Lorg/rusherhack/core/event/stage/Stage;
      // 079: ldc2_w -3787212857201717873
      // 07c: lload 2
      // 07d: pop2
      // 07e: pop2
      // 07f: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 082: ifeq 125
      // 085: goto 095
      // 088: ldc2_w -3803937129430816783
      // 08b: lload 2
      // 08c: pop2
      // 08d: pop2
      // 08e: checkcast java/lang/MatchException
      // 091: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 094: athrow
      // 095: ldc2_w -3795292589193146998
      // 098: lload 2
      // 099: pop2
      // 09a: pop2
      // 09b: getstatic org/rusherhack/client/impl/C_A3BEC9.ѣ Lorg/rusherhack/client/impl/C_A3BEC9;
      // 09e: ldc2_w -3795413062505663171
      // 0a1: lload 2
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: invokevirtual org/rusherhack/client/impl/C_A3BEC9.getInput ()Lnet/minecraft/class_10185;
      // 0a7: dup
      // 0a8: astore 0
      // 0a9: ldc2_w -3802917922879390483
      // 0ac: lload 2
      // 0ad: pop2
      // 0ae: pop2
      // 0af: invokevirtual net/minecraft/class_10185.comp_3163 ()Z
      // 0b2: ifeq 19d
      // 0b5: new org/rusherhack/client/api/utils/InputBuilder
      // 0b8: dup
      // 0b9: ldc2_w -3795292589193146998
      // 0bc: lload 2
      // 0bd: pop2
      // 0be: pop2
      // 0bf: getstatic org/rusherhack/client/impl/C_A3BEC9.ѣ Lorg/rusherhack/client/impl/C_A3BEC9;
      // 0c2: ldc2_w -3795413062505663171
      // 0c5: lload 2
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: invokevirtual org/rusherhack/client/impl/C_A3BEC9.getInput ()Lnet/minecraft/class_10185;
      // 0cb: invokespecial org/rusherhack/client/api/utils/InputBuilder.<init> (Lnet/minecraft/class_10185;)V
      // 0ce: dup
      // 0cf: astore 1
      // 0d0: bipush 3
      // 0d1: bipush 2
      // 0d2: ishr
      // 0d3: bipush 1
      // 0d4: dup
      // 0d5: pop2
      // 0d6: ldc2_w -3799432495007366648
      // 0d9: lload 2
      // 0da: pop2
      // 0db: pop2
      // 0dc: invokevirtual org/rusherhack/client/api/utils/InputBuilder.jump (Z)Lorg/rusherhack/client/api/utils/InputBuilder;
      // 0df: ldc2_w -3789950838854978662
      // 0e2: lload 2
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0e8: ldc2_w -3807255882140958836
      // 0eb: lload 2
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0f1: ldc2_w -3785235301082487917
      // 0f4: lload 2
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 0fa: new net/minecraft/class_2851
      // 0fd: dup
      // 0fe: aload 1
      // 0ff: ldc2_w -3798600085764985814
      // 102: lload 2
      // 103: pop2
      // 104: pop2
      // 105: invokevirtual org/rusherhack/client/api/utils/InputBuilder.build ()Lnet/minecraft/class_10185;
      // 108: invokespecial net/minecraft/class_2851.<init> (Lnet/minecraft/class_10185;)V
      // 10b: ldc2_w -3810021355203774228
      // 10e: lload 2
      // 10f: pop2
      // 110: pop2
      // 111: checkcast net/minecraft/class_2596
      // 114: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 117: aload 5
      // 119: aload 0
      // 11a: ldc2_w -3801484670499086416
      // 11d: lload 2
      // 11e: pop2
      // 11f: pop2
      // 120: putfield org/rusherhack/client/impl/Module_C7F15E.ӻ Lnet/minecraft/class_10185;
      // 123: pop
      // 124: return
      // 125: aload 5
      // 127: aload 4
      // 129: ifnull 193
      // 12c: ldc2_w -3801484670499086416
      // 12f: lload 2
      // 130: pop2
      // 131: pop2
      // 132: getfield org/rusherhack/client/impl/Module_C7F15E.ӻ Lnet/minecraft/class_10185;
      // 135: ifnull 19d
      // 138: goto 148
      // 13b: ldc2_w -3803937129430816783
      // 13e: lload 2
      // 13f: pop2
      // 140: pop2
      // 141: checkcast java/lang/MatchException
      // 144: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 147: athrow
      // 148: ldc2_w -3789950838854978662
      // 14b: lload 2
      // 14c: pop2
      // 14d: pop2
      // 14e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 151: ldc2_w -3807255882140958836
      // 154: lload 2
      // 155: pop2
      // 156: pop2
      // 157: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 15a: ldc2_w -3785235301082487917
      // 15d: lload 2
      // 15e: pop2
      // 15f: pop2
      // 160: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 163: new net/minecraft/class_2851
      // 166: dup
      // 167: aload 5
      // 169: ldc2_w -3801484670499086416
      // 16c: lload 2
      // 16d: pop2
      // 16e: pop2
      // 16f: getfield org/rusherhack/client/impl/Module_C7F15E.ӻ Lnet/minecraft/class_10185;
      // 172: invokespecial net/minecraft/class_2851.<init> (Lnet/minecraft/class_10185;)V
      // 175: ldc2_w -3810021355203774228
      // 178: lload 2
      // 179: pop2
      // 17a: pop2
      // 17b: checkcast net/minecraft/class_2596
      // 17e: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 181: aload 5
      // 183: goto 193
      // 186: ldc2_w -3803937129430816783
      // 189: lload 2
      // 18a: pop2
      // 18b: pop2
      // 18c: checkcast java/lang/MatchException
      // 18f: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 192: athrow
      // 193: aconst_null
      // 194: ldc2_w -3801484670499086416
      // 197: lload 2
      // 198: pop2
      // 199: pop2
      // 19a: putfield org/rusherhack/client/impl/Module_C7F15E.ӻ Lnet/minecraft/class_10185;
      // 19d: return
   }

   @Subscribe
   private void Ӷ(EventTravel param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_C7F15E.a J
      // 003: ldc2_w 109185356689217
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 2945132735995615103
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Ű.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: ldc2_w 2919266360349167742
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 020: ldc2_w 2940246310868900968
      // 023: lload 2
      // 024: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: ldc2_w 2923735196818125302
      // 02c: lload 2
      // 02d: invokedynamic X (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: ifne 043
      // 035: return
      // 036: ldc2_w 2941274791343916053
      // 039: lload 2
      // 03a: pop2
      // 03b: pop2
      // 03c: checkcast java/lang/MatchException
      // 03f: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 042: athrow
      // 043: ldc2_w 2945242465419823759
      // 046: lload 2
      // 047: pop2
      // 048: pop2
      // 049: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 04c: astore 5
      // 04e: aload 1
      // 04f: ldc2_w 2944129265294918824
      // 052: lload 2
      // 053: pop2
      // 054: pop2
      // 055: getfield org/rusherhack/client/impl/Ű.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 058: ldc2_w 2937443420745941399
      // 05b: lload 2
      // 05c: pop2
      // 05d: pop2
      // 05e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 061: checkcast org/rusherhack/client/impl/Enum_99D23D
      // 064: ldc2_w 2931053728579396532
      // 067: lload 2
      // 068: invokedynamic X (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: aload 4
      // 06f: ifnull 0bf
      // 072: tableswitch 813 0 5 417 620 340 813 51 793
      // 098: ldc2_w 2941274791343916053
      // 09b: lload 2
      // 09c: pop2
      // 09d: pop2
      // 09e: checkcast java/lang/MatchException
      // 0a1: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a4: athrow
      // 0a5: aload 1
      // 0a6: ldc2_w 2932994406425179310
      // 0a9: lload 2
      // 0aa: invokedynamic X (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: goto 0bf
      // 0b2: ldc2_w 2941274791343916053
      // 0b5: lload 2
      // 0b6: pop2
      // 0b7: pop2
      // 0b8: checkcast java/lang/MatchException
      // 0bb: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0be: athrow
      // 0bf: aload 4
      // 0c1: ifnull 11a
      // 0c4: ifeq 110
      // 0c7: goto 0d7
      // 0ca: ldc2_w 2941274791343916053
      // 0cd: lload 2
      // 0ce: pop2
      // 0cf: pop2
      // 0d0: checkcast java/lang/MatchException
      // 0d3: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d6: athrow
      // 0d7: aload 0
      // 0d8: aload 1
      // 0d9: ldc2_w 2931713968258445978
      // 0dc: lload 2
      // 0dd: pop2
      // 0de: pop2
      // 0df: getfield org/rusherhack/client/impl/Ű.Ж Lorg/rusherhack/core/setting/NumberSetting;
      // 0e2: ldc2_w 2937443420745941399
      // 0e5: lload 2
      // 0e6: pop2
      // 0e7: pop2
      // 0e8: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0eb: checkcast java/lang/Float
      // 0ee: ldc2_w 2940389645742706319
      // 0f1: lload 2
      // 0f2: pop2
      // 0f3: pop2
      // 0f4: invokevirtual java/lang/Float.floatValue ()F
      // 0f7: ldc2_w 2924898530775885256
      // 0fa: lload 2
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: invokevirtual org/rusherhack/client/api/events/player/EventTravel.setPitch (F)V
      // 100: goto 110
      // 103: ldc2_w 2941274791343916053
      // 106: lload 2
      // 107: pop2
      // 108: pop2
      // 109: checkcast java/lang/MatchException
      // 10c: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 10f: athrow
      // 110: aload 1
      // 111: ldc2_w 2932148802884297329
      // 114: lload 2
      // 115: invokedynamic X (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: ifeq 39f
      // 11d: aload 0
      // 11e: dup
      // 11f: ldc2_w 2925309764924869869
      // 122: lload 2
      // 123: pop2
      // 124: pop2
      // 125: invokevirtual org/rusherhack/client/api/events/player/EventTravel.getYaw ()F
      // 128: ldc2_w 2919266360349167742
      // 12b: lload 2
      // 12c: pop2
      // 12d: pop2
      // 12e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 131: ldc2_w 2940246310868900968
      // 134: lload 2
      // 135: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: aload 4
      // 13c: ifnull 1af
      // 13f: goto 14f
      // 142: ldc2_w 2941274791343916053
      // 145: lload 2
      // 146: pop2
      // 147: pop2
      // 148: checkcast java/lang/MatchException
      // 14b: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 14e: athrow
      // 14f: ldc2_w 2939929185485790616
      // 152: lload 2
      // 153: invokedynamic l (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: ifeq 19c
      // 15b: goto 16b
      // 15e: ldc2_w 2941274791343916053
      // 161: lload 2
      // 162: pop2
      // 163: pop2
      // 164: checkcast java/lang/MatchException
      // 167: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 16a: athrow
      // 16b: aload 1
      // 16c: ldc2_w 2941848654289134726
      // 16f: lload 2
      // 170: pop2
      // 171: pop2
      // 172: getfield org/rusherhack/client/impl/Ű.t Lorg/rusherhack/core/setting/NumberSetting;
      // 175: ldc2_w 2937443420745941399
      // 178: lload 2
      // 179: pop2
      // 17a: pop2
      // 17b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 17e: checkcast java/lang/Float
      // 181: ldc2_w 2940389645742706319
      // 184: lload 2
      // 185: pop2
      // 186: pop2
      // 187: invokevirtual java/lang/Float.floatValue ()F
      // 18a: fconst_2
      // 18b: fdiv
      // 18c: goto 1bb
      // 18f: ldc2_w 2941274791343916053
      // 192: lload 2
      // 193: pop2
      // 194: pop2
      // 195: checkcast java/lang/MatchException
      // 198: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 19b: athrow
      // 19c: aload 1
      // 19d: ldc2_w 2941848654289134726
      // 1a0: lload 2
      // 1a1: pop2
      // 1a2: pop2
      // 1a3: getfield org/rusherhack/client/impl/Ű.t Lorg/rusherhack/core/setting/NumberSetting;
      // 1a6: ldc2_w 2937443420745941399
      // 1a9: lload 2
      // 1aa: pop2
      // 1ab: pop2
      // 1ac: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1af: checkcast java/lang/Float
      // 1b2: ldc2_w 2940389645742706319
      // 1b5: lload 2
      // 1b6: pop2
      // 1b7: pop2
      // 1b8: invokevirtual java/lang/Float.floatValue ()F
      // 1bb: fadd
      // 1bc: ldc2_w 2936140868071705279
      // 1bf: lload 2
      // 1c0: pop2
      // 1c1: pop2
      // 1c2: invokevirtual org/rusherhack/client/api/events/player/EventTravel.setYaw (F)V
      // 1c5: return
      // 1c6: aload 1
      // 1c7: ldc2_w 2938169550261939350
      // 1ca: lload 2
      // 1cb: pop2
      // 1cc: pop2
      // 1cd: getfield org/rusherhack/client/impl/Ű.Ƣ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1d0: ldc2_w 2937443420745941399
      // 1d3: lload 2
      // 1d4: pop2
      // 1d5: pop2
      // 1d6: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1d9: checkcast java/lang/Boolean
      // 1dc: ldc2_w 2948942253179628080
      // 1df: lload 2
      // 1e0: pop2
      // 1e1: pop2
      // 1e2: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1e5: ifeq 39f
      // 1e8: aload 0
      // 1e9: aload 1
      // 1ea: ldc2_w 2927147601575619136
      // 1ed: lload 2
      // 1ee: pop2
      // 1ef: pop2
      // 1f0: getfield org/rusherhack/client/impl/Ű.Ğ Lorg/rusherhack/client/impl/ϔ;
      // 1f3: ldc2_w 2943622910006450749
      // 1f6: lload 2
      // 1f7: invokedynamic X (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: ldc2_w 2924898530775885256
      // 1ff: lload 2
      // 200: pop2
      // 201: pop2
      // 202: invokevirtual org/rusherhack/client/api/events/player/EventTravel.setPitch (F)V
      // 205: return
      // 206: ldc2_w 2941274791343916053
      // 209: lload 2
      // 20a: pop2
      // 20b: pop2
      // 20c: checkcast java/lang/MatchException
      // 20f: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 212: athrow
      // 213: aload 1
      // 214: bipush 0
      // 215: ifne 388
      // 218: ldc2_w 2939347803204645779
      // 21b: lload 2
      // 21c: pop2
      // 21d: pop2
      // 21e: getfield org/rusherhack/client/impl/Ű.Ҿ Lorg/rusherhack/core/setting/EnumSetting;
      // 221: ldc2_w 2937443420745941399
      // 224: lload 2
      // 225: pop2
      // 226: pop2
      // 227: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 22a: checkcast org/rusherhack/client/impl/Enum_BDC584
      // 22d: ldc2_w 2926438000119074546
      // 230: lload 2
      // 231: pop2
      // 232: pop2
      // 233: getstatic org/rusherhack/client/impl/W.AIM Lorg/rusherhack/client/impl/W;
      // 236: ldc2_w 2926868019537143027
      // 239: lload 2
      // 23a: pop2
      // 23b: pop2
      // 23c: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 23f: aload 4
      // 241: ifnull 282
      // 244: goto 254
      // 247: ldc2_w 2941274791343916053
      // 24a: lload 2
      // 24b: pop2
      // 24c: pop2
      // 24d: checkcast java/lang/MatchException
      // 250: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 253: athrow
      // 254: ifeq 39f
      // 257: goto 267
      // 25a: ldc2_w 2941274791343916053
      // 25d: lload 2
      // 25e: pop2
      // 25f: pop2
      // 260: checkcast java/lang/MatchException
      // 263: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 266: athrow
      // 267: aload 5
      // 269: ldc2_w 2941628022355944239
      // 26c: lload 2
      // 26d: pop2
      // 26e: pop2
      // 26f: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.jumping ()Z
      // 272: goto 282
      // 275: ldc2_w 2941274791343916053
      // 278: lload 2
      // 279: pop2
      // 27a: pop2
      // 27b: checkcast java/lang/MatchException
      // 27e: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 281: athrow
      // 282: aload 4
      // 284: ifnull 2c0
      // 287: ifeq 39f
      // 28a: goto 29a
      // 28d: ldc2_w 2941274791343916053
      // 290: lload 2
      // 291: pop2
      // 292: pop2
      // 293: checkcast java/lang/MatchException
      // 296: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 299: athrow
      // 29a: aload 1
      // 29b: ldc2_w 2925866597466557481
      // 29e: lload 2
      // 29f: pop2
      // 2a0: pop2
      // 2a1: getfield org/rusherhack/client/impl/Ű.J Lorg/rusherhack/core/utils/Timer;
      // 2a4: ldc2_w 1600.0
      // 2a7: ldc2_w 2934623107745357769
      // 2aa: lload 2
      // 2ab: pop2
      // 2ac: pop2
      // 2ad: invokevirtual org/rusherhack/core/utils/Timer.passed (D)Z
      // 2b0: goto 2c0
      // 2b3: ldc2_w 2941274791343916053
      // 2b6: lload 2
      // 2b7: pop2
      // 2b8: pop2
      // 2b9: checkcast java/lang/MatchException
      // 2bc: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2bf: athrow
      // 2c0: ifne 39f
      // 2c3: aload 0
      // 2c4: ldc_w -70.0
      // 2c7: ldc2_w 2924898530775885256
      // 2ca: lload 2
      // 2cb: pop2
      // 2cc: pop2
      // 2cd: invokevirtual org/rusherhack/client/api/events/player/EventTravel.setPitch (F)V
      // 2d0: return
      // 2d1: ldc2_w 2941274791343916053
      // 2d4: lload 2
      // 2d5: pop2
      // 2d6: pop2
      // 2d7: checkcast java/lang/MatchException
      // 2da: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2dd: athrow
      // 2de: aload 1
      // 2df: aload 4
      // 2e1: ifnull 326
      // 2e4: ldc2_w 2944235112861523657
      // 2e7: lload 2
      // 2e8: pop2
      // 2e9: pop2
      // 2ea: getfield org/rusherhack/client/impl/Ű.ώ Lorg/rusherhack/core/setting/BooleanSetting;
      // 2ed: ldc2_w 2937443420745941399
      // 2f0: lload 2
      // 2f1: pop2
      // 2f2: pop2
      // 2f3: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2f6: checkcast java/lang/Boolean
      // 2f9: ldc2_w 2948942253179628080
      // 2fc: lload 2
      // 2fd: pop2
      // 2fe: pop2
      // 2ff: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 302: ifeq 39f
      // 305: goto 315
      // 308: ldc2_w 2941274791343916053
      // 30b: lload 2
      // 30c: pop2
      // 30d: pop2
      // 30e: checkcast java/lang/MatchException
      // 311: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 314: athrow
      // 315: aload 1
      // 316: goto 326
      // 319: ldc2_w 2941274791343916053
      // 31c: lload 2
      // 31d: pop2
      // 31e: pop2
      // 31f: checkcast java/lang/MatchException
      // 322: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 325: athrow
      // 326: aload 5
      // 328: aload 0
      // 329: dup_x2
      // 32a: aload 1
      // 32b: aload 5
      // 32d: ldc2_w 2919266360349167742
      // 330: lload 2
      // 331: pop2
      // 332: pop2
      // 333: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 336: ldc2_w 2940246310868900968
      // 339: lload 2
      // 33a: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33f: ldc2_w 2927219917702565249
      // 342: lload 2
      // 343: invokedynamic X (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 348: ldc2_w 2936532553848641194
      // 34b: lload 2
      // 34c: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;FJJ)F bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 351: ldc2_w 2924898530775885256
      // 354: lload 2
      // 355: pop2
      // 356: pop2
      // 357: invokevirtual org/rusherhack/client/api/events/player/EventTravel.setPitch (F)V
      // 35a: ldc2_w 2919266360349167742
      // 35d: lload 2
      // 35e: pop2
      // 35f: pop2
      // 360: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 363: ldc2_w 2940246310868900968
      // 366: lload 2
      // 367: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36c: ldc2_w 2926582297127890115
      // 36f: lload 2
      // 370: invokedynamic X (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 375: ldc2_w 2934870807773085608
      // 378: lload 2
      // 379: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;FJJ)F bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37e: ldc2_w 2936140868071705279
      // 381: lload 2
      // 382: pop2
      // 383: pop2
      // 384: invokevirtual org/rusherhack/client/api/events/player/EventTravel.setYaw (F)V
      // 387: return
      // 388: goto 214
      // 38b: aload 0
      // 38c: aload 1
      // 38d: ldc2_w 2949611667014585823
      // 390: lload 2
      // 391: pop2
      // 392: pop2
      // 393: getfield org/rusherhack/client/impl/Ű.ԛ F
      // 396: ldc2_w 2924898530775885256
      // 399: lload 2
      // 39a: pop2
      // 39b: pop2
      // 39c: invokevirtual org/rusherhack/client/api/events/player/EventTravel.setPitch (F)V
      // 39f: return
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
      // 000: getstatic org/rusherhack/client/impl/Module_C7F15E.a J
      // 003: ldc2_w 34826660250824
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -4371224476483552010
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 3
      // 012: aload 0
      // 013: dup
      // 014: dconst_0
      // 015: aload 0
      // 016: dup_x2
      // 017: bipush 3
      // 018: bipush 2
      // 019: ishr
      // 01a: bipush 1
      // 01b: dup
      // 01c: pop2
      // 01d: ldc2_w -4374235127023562190
      // 020: lload 1
      // 021: pop2
      // 022: pop2
      // 023: putfield org/rusherhack/client/impl/Module_C7F15E.В I
      // 026: ldc2_w -4387960874100986453
      // 029: lload 1
      // 02a: pop2
      // 02b: pop2
      // 02c: putfield org/rusherhack/client/impl/Module_C7F15E.ϊ D
      // 02f: ldc2_w -4389270359046766135
      // 032: lload 1
      // 033: pop2
      // 034: pop2
      // 035: getfield org/rusherhack/client/impl/Module_C7F15E.Ğ Lorg/rusherhack/client/impl/C_391545;
      // 038: bipush 3
      // 039: bipush 3
      // 03a: ixor
      // 03b: bipush 1
      // 03c: dup
      // 03d: pop2
      // 03e: ldc2_w -4382360022836681508
      // 041: lload 1
      // 042: pop2
      // 043: pop2
      // 044: invokevirtual org/rusherhack/client/impl/C_391545.М (Z)V
      // 047: ldc2_w -4392648284124152841
      // 04a: lload 1
      // 04b: pop2
      // 04c: pop2
      // 04d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 050: ldc2_w -4376189800295778335
      // 053: lload 1
      // 054: pop2
      // 055: pop2
      // 056: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 059: aload 3
      // 05a: ifnull 092
      // 05d: ifnull 09e
      // 060: goto 070
      // 063: ldc2_w -4370465022207496292
      // 066: lload 1
      // 067: pop2
      // 068: pop2
      // 069: checkcast java/lang/MatchException
      // 06c: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 06f: athrow
      // 070: ldc2_w -4392648284124152841
      // 073: lload 1
      // 074: pop2
      // 075: pop2
      // 076: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 079: ldc2_w -4376189800295778335
      // 07c: lload 1
      // 07d: pop2
      // 07e: pop2
      // 07f: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 082: goto 092
      // 085: ldc2_w -4370465022207496292
      // 088: lload 1
      // 089: pop2
      // 08a: pop2
      // 08b: checkcast java/lang/MatchException
      // 08e: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 091: athrow
      // 092: ldc2_w -4389057039145572856
      // 095: lload 1
      // 096: pop2
      // 097: pop2
      // 098: invokevirtual net/minecraft/class_1297.method_36455 ()F
      // 09b: goto 09f
      // 09e: fconst_0
      // 09f: ldc2_w -4366700740516747690
      // 0a2: lload 1
      // 0a3: pop2
      // 0a4: pop2
      // 0a5: putfield org/rusherhack/client/impl/Module_C7F15E.ԛ F
      // 0a8: aconst_null
      // 0a9: aload 0
      // 0aa: dup
      // 0ab: dup_x2
      // 0ac: bipush 3
      // 0ad: bipush 3
      // 0ae: ixor
      // 0af: aload 0
      // 0b0: dup_x1
      // 0b1: bipush 3
      // 0b2: bipush 4
      // 0b3: iand
      // 0b4: dup
      // 0b5: aload 0
      // 0b6: dup_x1
      // 0b7: bipush 3
      // 0b8: bipush 2
      // 0b9: ishr
      // 0ba: bipush 1
      // 0bb: dup
      // 0bc: pop2
      // 0bd: ldc2_w -4385736889297886069
      // 0c0: lload 1
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: putfield org/rusherhack/client/impl/Module_C7F15E.ơ Z
      // 0c6: bipush 1
      // 0c7: dup
      // 0c8: pop2
      // 0c9: ldc2_w -4366341788108682586
      // 0cc: lload 1
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: putfield org/rusherhack/client/impl/Module_C7F15E.Ё I
      // 0d2: bipush 1
      // 0d3: dup
      // 0d4: pop2
      // 0d5: ldc2_w -4371282733602727051
      // 0d8: lload 1
      // 0d9: pop2
      // 0da: pop2
      // 0db: putfield org/rusherhack/client/impl/Module_C7F15E.Ȏ Z
      // 0de: bipush 1
      // 0df: dup
      // 0e0: pop2
      // 0e1: ldc2_w -4374050367745431308
      // 0e4: lload 1
      // 0e5: pop2
      // 0e6: pop2
      // 0e7: putfield org/rusherhack/client/impl/Module_C7F15E.Ʃ I
      // 0ea: ldc2_w -4379845778186069742
      // 0ed: lload 1
      // 0ee: pop2
      // 0ef: pop2
      // 0f0: getfield org/rusherhack/client/impl/Module_C7F15E.ƾ Ljava/util/concurrent/ConcurrentLinkedQueue;
      // 0f3: ldc2_w -4384918210098941710
      // 0f6: lload 1
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: invokevirtual java/util/concurrent/ConcurrentLinkedQueue.clear ()V
      // 0fc: ldc2_w -4383277384247546215
      // 0ff: lload 1
      // 100: pop2
      // 101: pop2
      // 102: getfield org/rusherhack/client/impl/Module_C7F15E.Ŀ Lorg/rusherhack/core/utils/Timer;
      // 105: ldc2_w -4371894828548462113
      // 108: lload 1
      // 109: pop2
      // 10a: pop2
      // 10b: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 10e: ldc2_w -4385588850775695585
      // 111: lload 1
      // 112: pop2
      // 113: pop2
      // 114: putfield org/rusherhack/client/impl/Module_C7F15E.º Lnet/minecraft/class_1671;
      // 117: return
   }

   private boolean ͻ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_C7F15E.a J
      // 003: ldc2_w 20959940895178
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -6461461760983033356
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 3
      // 012: aload 0
      // 013: ldc2_w -6463195494226139845
      // 016: lload 1
      // 017: pop2
      // 018: pop2
      // 019: getfield org/rusherhack/client/impl/Module_C7F15E.Ћ Lorg/rusherhack/core/setting/BooleanSetting;
      // 01c: ldc2_w -6464752991333495012
      // 01f: lload 1
      // 020: pop2
      // 021: pop2
      // 022: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 025: checkcast java/lang/Boolean
      // 028: ldc2_w -6455963910626614085
      // 02b: lload 1
      // 02c: pop2
      // 02d: pop2
      // 02e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 031: aload 3
      // 032: ifnull 136
      // 035: ifeq 132
      // 038: goto 048
      // 03b: ldc2_w -6459585134135932258
      // 03e: lload 1
      // 03f: pop2
      // 040: pop2
      // 041: checkcast java/lang/MatchException
      // 044: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 047: athrow
      // 048: ldc2_w -6482895293767573771
      // 04b: lload 1
      // 04c: pop2
      // 04d: pop2
      // 04e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 051: ldc2_w -6465293106390707485
      // 054: lload 1
      // 055: pop2
      // 056: pop2
      // 057: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 05a: ldc2_w -6478355538884935811
      // 05d: lload 1
      // 05e: pop2
      // 05f: pop2
      // 060: invokevirtual net/minecraft/class_1309.method_6128 ()Z
      // 063: aload 3
      // 064: ifnull 136
      // 067: goto 077
      // 06a: ldc2_w -6459585134135932258
      // 06d: lload 1
      // 06e: pop2
      // 06f: pop2
      // 070: checkcast java/lang/MatchException
      // 073: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 076: athrow
      // 077: ifeq 132
      // 07a: goto 08a
      // 07d: ldc2_w -6459585134135932258
      // 080: lload 1
      // 081: pop2
      // 082: pop2
      // 083: checkcast java/lang/MatchException
      // 086: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 089: athrow
      // 08a: ldc2_w -6482895293767573771
      // 08d: lload 1
      // 08e: pop2
      // 08f: pop2
      // 090: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 093: ldc2_w -6465293106390707485
      // 096: lload 1
      // 097: pop2
      // 098: pop2
      // 099: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 09c: ldc2_w -6467725292975445456
      // 09f: lload 1
      // 0a0: pop2
      // 0a1: pop2
      // 0a2: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 0a5: aload 0
      // 0a6: ldc2_w -6470047470837982012
      // 0a9: lload 1
      // 0aa: pop2
      // 0ab: pop2
      // 0ac: getfield org/rusherhack/client/impl/Module_C7F15E.է Lorg/rusherhack/core/setting/NumberSetting;
      // 0af: ldc2_w -6464752991333495012
      // 0b2: lload 1
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0b8: checkcast java/lang/Integer
      // 0bb: ldc2_w -6469223542572882606
      // 0be: lload 1
      // 0bf: pop2
      // 0c0: pop2
      // 0c1: invokevirtual java/lang/Integer.intValue ()I
      // 0c4: i2d
      // 0c5: dcmpg
      // 0c6: aload 3
      // 0c7: ifnull 136
      // 0ca: goto 0da
      // 0cd: ldc2_w -6459585134135932258
      // 0d0: lload 1
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: checkcast java/lang/MatchException
      // 0d6: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d9: athrow
      // 0da: ifge 132
      // 0dd: goto 0ed
      // 0e0: ldc2_w -6459585134135932258
      // 0e3: lload 1
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: checkcast java/lang/MatchException
      // 0e9: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ec: athrow
      // 0ed: aload 0
      // 0ee: ldc2_w -6476108432402079360
      // 0f1: lload 1
      // 0f2: pop2
      // 0f3: pop2
      // 0f4: invokevirtual org/rusherhack/client/impl/Module_C7F15E.ȷ ()Z
      // 0f7: aload 3
      // 0f8: ifnull 136
      // 0fb: goto 10b
      // 0fe: ldc2_w -6459585134135932258
      // 101: lload 1
      // 102: pop2
      // 103: pop2
      // 104: checkcast java/lang/MatchException
      // 107: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 10a: athrow
      // 10b: ifne 132
      // 10e: goto 11e
      // 111: ldc2_w -6459585134135932258
      // 114: lload 1
      // 115: pop2
      // 116: pop2
      // 117: checkcast java/lang/MatchException
      // 11a: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 11d: athrow
      // 11e: bipush 4
      // 11f: bipush 5
      // 120: ixor
      // 121: dup
      // 122: dup
      // 123: pop2
      // 124: ireturn
      // 125: ldc2_w -6459585134135932258
      // 128: lload 1
      // 129: pop2
      // 12a: pop2
      // 12b: checkcast java/lang/MatchException
      // 12e: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 131: athrow
      // 132: bipush 0
      // 133: bipush 1
      // 134: dup
      // 135: pop2
      // 136: ireturn
   }

   @Subscribe
   private void Ԕ(EventPlayerUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_C7F15E.a J
      // 003: ldc2_w 88878021233887
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 810934934014309601
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Ű.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w 795002993454340775
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Ű.ȧ I
      // 021: aload 4
      // 023: ifnull 06e
      // 026: ifle 064
      // 029: goto 039
      // 02c: ldc2_w 815066109418514315
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast java/lang/MatchException
      // 035: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 038: athrow
      // 039: aload 1
      // 03a: dup
      // 03b: ldc2_w 795002993454340775
      // 03e: lload 2
      // 03f: pop2
      // 040: pop2
      // 041: getfield org/rusherhack/client/impl/Ű.ȧ I
      // 044: bipush 3
      // 045: bipush 1
      // 046: ishr
      // 047: dup
      // 048: dup
      // 049: pop2
      // 04a: isub
      // 04b: ldc2_w 795002993454340775
      // 04e: lload 2
      // 04f: pop2
      // 050: pop2
      // 051: putfield org/rusherhack/client/impl/Ű.ȧ I
      // 054: goto 064
      // 057: ldc2_w 815066109418514315
      // 05a: lload 2
      // 05b: pop2
      // 05c: pop2
      // 05d: checkcast java/lang/MatchException
      // 060: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 063: athrow
      // 064: aload 1
      // 065: ldc2_w 818264407552893155
      // 068: lload 2
      // 069: pop2
      // 06a: pop2
      // 06b: getfield org/rusherhack/client/impl/Ű.Ʃ I
      // 06e: aload 4
      // 070: ifnull 0cc
      // 073: ifle 0b1
      // 076: goto 086
      // 079: ldc2_w 815066109418514315
      // 07c: lload 2
      // 07d: pop2
      // 07e: pop2
      // 07f: checkcast java/lang/MatchException
      // 082: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 085: athrow
      // 086: aload 1
      // 087: dup
      // 088: ldc2_w 818264407552893155
      // 08b: lload 2
      // 08c: pop2
      // 08d: pop2
      // 08e: getfield org/rusherhack/client/impl/Ű.Ʃ I
      // 091: bipush 2
      // 092: bipush 3
      // 093: ixor
      // 094: dup
      // 095: dup
      // 096: pop2
      // 097: isub
      // 098: ldc2_w 818264407552893155
      // 09b: lload 2
      // 09c: pop2
      // 09d: pop2
      // 09e: putfield org/rusherhack/client/impl/Ű.Ʃ I
      // 0a1: goto 0b1
      // 0a4: ldc2_w 815066109418514315
      // 0a7: lload 2
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: checkcast java/lang/MatchException
      // 0ad: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b0: athrow
      // 0b1: ldc2_w 800904961110586336
      // 0b4: lload 2
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ba: ldc2_w 816253145427116022
      // 0bd: lload 2
      // 0be: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: ldc2_w 796295129515332200
      // 0c6: lload 2
      // 0c7: invokedynamic X (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: ifne 0d0
      // 0cf: return
      // 0d0: ldc2_w 811116268042758417
      // 0d3: lload 2
      // 0d4: pop2
      // 0d5: pop2
      // 0d6: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 0d9: astore 5
      // 0db: aload 1
      // 0dc: ldc2_w 812220715091126070
      // 0df: lload 2
      // 0e0: pop2
      // 0e1: pop2
      // 0e2: getfield org/rusherhack/client/impl/Ű.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 0e5: ldc2_w 819046700367405577
      // 0e8: lload 2
      // 0e9: pop2
      // 0ea: pop2
      // 0eb: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0ee: checkcast org/rusherhack/client/impl/Enum_99D23D
      // 0f1: ldc2_w 806991292277653546
      // 0f4: lload 2
      // 0f5: invokedynamic X (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: aload 4
      // 0fc: ifnull 14b
      // 0ff: tableswitch 865 0 5 469 672 355 865 50 845
      // 124: ldc2_w 815066109418514315
      // 127: lload 2
      // 128: pop2
      // 129: pop2
      // 12a: checkcast java/lang/MatchException
      // 12d: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 130: athrow
      // 131: aload 1
      // 132: ldc2_w 804496471648507696
      // 135: lload 2
      // 136: invokedynamic X (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: goto 14b
      // 13e: ldc2_w 815066109418514315
      // 141: lload 2
      // 142: pop2
      // 143: pop2
      // 144: checkcast java/lang/MatchException
      // 147: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 14a: athrow
      // 14b: aload 4
      // 14d: ifnull 1bb
      // 150: ifeq 19c
      // 153: goto 163
      // 156: ldc2_w 815066109418514315
      // 159: lload 2
      // 15a: pop2
      // 15b: pop2
      // 15c: checkcast java/lang/MatchException
      // 15f: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 162: athrow
      // 163: aload 0
      // 164: aload 1
      // 165: ldc2_w 806630085671801092
      // 168: lload 2
      // 169: pop2
      // 16a: pop2
      // 16b: getfield org/rusherhack/client/impl/Ű.Ж Lorg/rusherhack/core/setting/NumberSetting;
      // 16e: ldc2_w 819046700367405577
      // 171: lload 2
      // 172: pop2
      // 173: pop2
      // 174: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 177: checkcast java/lang/Float
      // 17a: ldc2_w 815273947632184593
      // 17d: lload 2
      // 17e: pop2
      // 17f: pop2
      // 180: invokevirtual java/lang/Float.floatValue ()F
      // 183: ldc2_w 804728576229717336
      // 186: lload 2
      // 187: pop2
      // 188: pop2
      // 189: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.setPitch (F)V
      // 18c: goto 19c
      // 18f: ldc2_w 815066109418514315
      // 192: lload 2
      // 193: pop2
      // 194: pop2
      // 195: checkcast java/lang/MatchException
      // 198: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 19b: athrow
      // 19c: aload 1
      // 19d: aload 4
      // 19f: ifnull 1bf
      // 1a2: ldc2_w 805905005441008111
      // 1a5: lload 2
      // 1a6: invokedynamic X (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: goto 1bb
      // 1ae: ldc2_w 815066109418514315
      // 1b1: lload 2
      // 1b2: pop2
      // 1b3: pop2
      // 1b4: checkcast java/lang/MatchException
      // 1b7: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1ba: athrow
      // 1bb: ifeq 460
      // 1be: aload 1
      // 1bf: aload 0
      // 1c0: dup_x1
      // 1c1: ldc2_w 808344101241870477
      // 1c4: lload 2
      // 1c5: pop2
      // 1c6: pop2
      // 1c7: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.getYaw ()F
      // 1ca: ldc2_w 800904961110586336
      // 1cd: lload 2
      // 1ce: pop2
      // 1cf: pop2
      // 1d0: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1d3: ldc2_w 816253145427116022
      // 1d6: lload 2
      // 1d7: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dc: aload 4
      // 1de: ifnull 241
      // 1e1: ldc2_w 815865788722003462
      // 1e4: lload 2
      // 1e5: invokedynamic l (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: ifeq 22e
      // 1ed: goto 1fd
      // 1f0: ldc2_w 815066109418514315
      // 1f3: lload 2
      // 1f4: pop2
      // 1f5: pop2
      // 1f6: checkcast java/lang/MatchException
      // 1f9: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1fc: athrow
      // 1fd: aload 1
      // 1fe: ldc2_w 814509810775574296
      // 201: lload 2
      // 202: pop2
      // 203: pop2
      // 204: getfield org/rusherhack/client/impl/Ű.t Lorg/rusherhack/core/setting/NumberSetting;
      // 207: ldc2_w 819046700367405577
      // 20a: lload 2
      // 20b: pop2
      // 20c: pop2
      // 20d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 210: checkcast java/lang/Float
      // 213: ldc2_w 815273947632184593
      // 216: lload 2
      // 217: pop2
      // 218: pop2
      // 219: invokevirtual java/lang/Float.floatValue ()F
      // 21c: fconst_2
      // 21d: fdiv
      // 21e: goto 24d
      // 221: ldc2_w 815066109418514315
      // 224: lload 2
      // 225: pop2
      // 226: pop2
      // 227: checkcast java/lang/MatchException
      // 22a: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 22d: athrow
      // 22e: aload 1
      // 22f: ldc2_w 814509810775574296
      // 232: lload 2
      // 233: pop2
      // 234: pop2
      // 235: getfield org/rusherhack/client/impl/Ű.t Lorg/rusherhack/core/setting/NumberSetting;
      // 238: ldc2_w 819046700367405577
      // 23b: lload 2
      // 23c: pop2
      // 23d: pop2
      // 23e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 241: checkcast java/lang/Float
      // 244: ldc2_w 815273947632184593
      // 247: lload 2
      // 248: pop2
      // 249: pop2
      // 24a: invokevirtual java/lang/Float.floatValue ()F
      // 24d: fadd
      // 24e: dup_x1
      // 24f: ldc2_w 817357296885158949
      // 252: lload 2
      // 253: pop2
      // 254: pop2
      // 255: putfield org/rusherhack/client/impl/Ű.Ђ F
      // 258: ldc2_w 812697180728221734
      // 25b: lload 2
      // 25c: pop2
      // 25d: pop2
      // 25e: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.setYaw (F)V
      // 261: return
      // 262: aload 1
      // 263: ldc2_w 817484952747593480
      // 266: lload 2
      // 267: pop2
      // 268: pop2
      // 269: getfield org/rusherhack/client/impl/Ű.Ƣ Lorg/rusherhack/core/setting/BooleanSetting;
      // 26c: ldc2_w 819046700367405577
      // 26f: lload 2
      // 270: pop2
      // 271: pop2
      // 272: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 275: checkcast java/lang/Boolean
      // 278: ldc2_w 824876450160921006
      // 27b: lload 2
      // 27c: pop2
      // 27d: pop2
      // 27e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 281: ifeq 460
      // 284: aload 0
      // 285: aload 1
      // 286: dup
      // 287: ldc2_w 793023466202270174
      // 28a: lload 2
      // 28b: pop2
      // 28c: pop2
      // 28d: getfield org/rusherhack/client/impl/Ű.Ğ Lorg/rusherhack/client/impl/ϔ;
      // 290: ldc2_w 800904961110586336
      // 293: lload 2
      // 294: pop2
      // 295: pop2
      // 296: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 299: ldc2_w 816253145427116022
      // 29c: lload 2
      // 29d: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a2: ldc2_w 803514482408300829
      // 2a5: lload 2
      // 2a6: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ab: ldc2_w 793023466202270174
      // 2ae: lload 2
      // 2af: pop2
      // 2b0: pop2
      // 2b1: getfield org/rusherhack/client/impl/Ű.Ğ Lorg/rusherhack/client/impl/ϔ;
      // 2b4: ldc2_w 812876544130611619
      // 2b7: lload 2
      // 2b8: invokedynamic X (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bd: ldc2_w 804728576229717336
      // 2c0: lload 2
      // 2c1: pop2
      // 2c2: pop2
      // 2c3: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.setPitch (F)V
      // 2c6: return
      // 2c7: ldc2_w 815066109418514315
      // 2ca: lload 2
      // 2cb: pop2
      // 2cc: pop2
      // 2cd: checkcast java/lang/MatchException
      // 2d0: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2d3: athrow
      // 2d4: aload 1
      // 2d5: bipush 0
      // 2d6: ifne 449
      // 2d9: ldc2_w 816447688283410445
      // 2dc: lload 2
      // 2dd: pop2
      // 2de: pop2
      // 2df: getfield org/rusherhack/client/impl/Ű.Ҿ Lorg/rusherhack/core/setting/EnumSetting;
      // 2e2: ldc2_w 819046700367405577
      // 2e5: lload 2
      // 2e6: pop2
      // 2e7: pop2
      // 2e8: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2eb: checkcast org/rusherhack/client/impl/Enum_BDC584
      // 2ee: ldc2_w 793469451466534252
      // 2f1: lload 2
      // 2f2: pop2
      // 2f3: pop2
      // 2f4: getstatic org/rusherhack/client/impl/W.AIM Lorg/rusherhack/client/impl/W;
      // 2f7: ldc2_w 792740654465828717
      // 2fa: lload 2
      // 2fb: pop2
      // 2fc: pop2
      // 2fd: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 300: aload 4
      // 302: ifnull 343
      // 305: goto 315
      // 308: ldc2_w 815066109418514315
      // 30b: lload 2
      // 30c: pop2
      // 30d: pop2
      // 30e: checkcast java/lang/MatchException
      // 311: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 314: athrow
      // 315: ifeq 460
      // 318: goto 328
      // 31b: ldc2_w 815066109418514315
      // 31e: lload 2
      // 31f: pop2
      // 320: pop2
      // 321: checkcast java/lang/MatchException
      // 324: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 327: athrow
      // 328: aload 5
      // 32a: ldc2_w 814290073269321905
      // 32d: lload 2
      // 32e: pop2
      // 32f: pop2
      // 330: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.jumping ()Z
      // 333: goto 343
      // 336: ldc2_w 815066109418514315
      // 339: lload 2
      // 33a: pop2
      // 33b: pop2
      // 33c: checkcast java/lang/MatchException
      // 33f: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 342: athrow
      // 343: aload 4
      // 345: ifnull 381
      // 348: ifeq 460
      // 34b: goto 35b
      // 34e: ldc2_w 815066109418514315
      // 351: lload 2
      // 352: pop2
      // 353: pop2
      // 354: checkcast java/lang/MatchException
      // 357: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 35a: athrow
      // 35b: aload 1
      // 35c: ldc2_w 794031782875426743
      // 35f: lload 2
      // 360: pop2
      // 361: pop2
      // 362: getfield org/rusherhack/client/impl/Ű.J Lorg/rusherhack/core/utils/Timer;
      // 365: ldc2_w 1600.0
      // 368: ldc2_w 803843825240161367
      // 36b: lload 2
      // 36c: pop2
      // 36d: pop2
      // 36e: invokevirtual org/rusherhack/core/utils/Timer.passed (D)Z
      // 371: goto 381
      // 374: ldc2_w 815066109418514315
      // 377: lload 2
      // 378: pop2
      // 379: pop2
      // 37a: checkcast java/lang/MatchException
      // 37d: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 380: athrow
      // 381: ifne 460
      // 384: aload 0
      // 385: ldc_w -70.0
      // 388: ldc2_w 804728576229717336
      // 38b: lload 2
      // 38c: pop2
      // 38d: pop2
      // 38e: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.setPitch (F)V
      // 391: return
      // 392: ldc2_w 815066109418514315
      // 395: lload 2
      // 396: pop2
      // 397: pop2
      // 398: checkcast java/lang/MatchException
      // 39b: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 39e: athrow
      // 39f: aload 1
      // 3a0: aload 4
      // 3a2: ifnull 3e7
      // 3a5: ldc2_w 811269862743866711
      // 3a8: lload 2
      // 3a9: pop2
      // 3aa: pop2
      // 3ab: getfield org/rusherhack/client/impl/Ű.ώ Lorg/rusherhack/core/setting/BooleanSetting;
      // 3ae: ldc2_w 819046700367405577
      // 3b1: lload 2
      // 3b2: pop2
      // 3b3: pop2
      // 3b4: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3b7: checkcast java/lang/Boolean
      // 3ba: ldc2_w 824876450160921006
      // 3bd: lload 2
      // 3be: pop2
      // 3bf: pop2
      // 3c0: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 3c3: ifeq 460
      // 3c6: goto 3d6
      // 3c9: ldc2_w 815066109418514315
      // 3cc: lload 2
      // 3cd: pop2
      // 3ce: pop2
      // 3cf: checkcast java/lang/MatchException
      // 3d2: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3d5: athrow
      // 3d6: aload 1
      // 3d7: goto 3e7
      // 3da: ldc2_w 815066109418514315
      // 3dd: lload 2
      // 3de: pop2
      // 3df: pop2
      // 3e0: checkcast java/lang/MatchException
      // 3e3: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3e6: athrow
      // 3e7: aload 5
      // 3e9: aload 0
      // 3ea: dup_x2
      // 3eb: aload 1
      // 3ec: aload 5
      // 3ee: ldc2_w 800904961110586336
      // 3f1: lload 2
      // 3f2: pop2
      // 3f3: pop2
      // 3f4: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3f7: ldc2_w 816253145427116022
      // 3fa: lload 2
      // 3fb: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 400: ldc2_w 793091591514893855
      // 403: lload 2
      // 404: invokedynamic X (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 409: ldc2_w 819262970176533812
      // 40c: lload 2
      // 40d: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;FJJ)F bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 412: ldc2_w 804728576229717336
      // 415: lload 2
      // 416: pop2
      // 417: pop2
      // 418: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.setPitch (F)V
      // 41b: ldc2_w 800904961110586336
      // 41e: lload 2
      // 41f: pop2
      // 420: pop2
      // 421: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 424: ldc2_w 816253145427116022
      // 427: lload 2
      // 428: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42d: ldc2_w 793614916304310109
      // 430: lload 2
      // 431: invokedynamic X (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 436: ldc2_w 803033724751862838
      // 439: lload 2
      // 43a: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;FJJ)F bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43f: ldc2_w 812697180728221734
      // 442: lload 2
      // 443: pop2
      // 444: pop2
      // 445: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.setYaw (F)V
      // 448: return
      // 449: goto 2d5
      // 44c: aload 0
      // 44d: aload 1
      // 44e: ldc2_w 824461882432990785
      // 451: lload 2
      // 452: pop2
      // 453: pop2
      // 454: getfield org/rusherhack/client/impl/Ű.ԛ F
      // 457: ldc2_w 804728576229717336
      // 45a: lload 2
      // 45b: pop2
      // 45c: pop2
      // 45d: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.setPitch (F)V
      // 460: return
   }

   @Subscribe
   private void զ(EventTimerSpeed var1) {
      long var2 = a ^ 4739622132606L;
      EventTimerSpeed var5 = var1;
      Module_C7F15E var6 = this;

      try {
         long var8 = 2054355516002918434L;
         var8 = 2088687506039436712L;
         Boolean var7 = (Boolean)var6.Ĳ.getValue();
         var8 = 2077241729155685903L;
         if (var7) {
            long var10002 = 2062080768264600009L;
            var10002 = 2087241258446044155L;
            var5.setSpeed(var6.ȯ);
         }
      } catch (MatchException var4) {
         long var10001 = 2084857479514402858L;
         throw a(var4);
      }
   }

   public void қ() {
      long var1 = a ^ 123987309225123L;
      Module_C7F15E var3 = this;
      Module_C7F15E var10000 = this;

      while (true) {
         long var10001 = -6689176686912838066L;
         var10001 = -6668160412487377419L;
         class_2596 var5;
         class_2596 var7 = var5 = var10000.Ң.poll();

         try {
            if (var7 == null) {
               return;
            }

            long var10003 = -6684251903664443599L;
            Module_425F2B.Ӳ(var5);
            Class var10 = var5.getClass();
            long var10002 = -6666179284094313791L;
            String var11 = var10.getSimpleName();
            short var13 = 26241;
            var10003 = 2498721108066031728L ^ var1;
            String var12 = "sent queued packet " + var11;
            var10002 = -6682076932697377614L;
            var3.ǚ(var12);
            var10000 = var3;
         } catch (MatchException var4) {
            var10001 = -6686840083162722313L;
            throw a(var4);
         }
      }
   }

   private float Ի() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_C7F15E.a J
      // 003: ldc2_w 130823648280863
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -4142991523705292511
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 3
      // 012: aload 0
      // 013: ldc2_w -4135579776112949778
      // 016: lload 1
      // 017: pop2
      // 018: pop2
      // 019: getfield org/rusherhack/client/impl/Module_C7F15E.Ћ Lorg/rusherhack/core/setting/BooleanSetting;
      // 01c: ldc2_w -4134884398062555191
      // 01f: lload 1
      // 020: pop2
      // 021: pop2
      // 022: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 025: checkcast java/lang/Boolean
      // 028: ldc2_w -4129049975263165330
      // 02b: lload 1
      // 02c: pop2
      // 02d: pop2
      // 02e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 031: aload 3
      // 032: ifnull 0eb
      // 035: ifeq 0c6
      // 038: goto 048
      // 03b: ldc2_w -4138926389679199669
      // 03e: lload 1
      // 03f: pop2
      // 040: pop2
      // 041: checkcast java/lang/MatchException
      // 044: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 047: athrow
      // 048: aload 0
      // 049: ldc2_w -4110281938869010091
      // 04c: lload 1
      // 04d: pop2
      // 04e: pop2
      // 04f: invokevirtual org/rusherhack/client/impl/Module_C7F15E.ȷ ()Z
      // 052: aload 3
      // 053: ifnull 0eb
      // 056: goto 066
      // 059: ldc2_w -4138926389679199669
      // 05c: lload 1
      // 05d: pop2
      // 05e: pop2
      // 05f: checkcast java/lang/MatchException
      // 062: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 065: athrow
      // 066: ifeq 0c6
      // 069: goto 079
      // 06c: ldc2_w -4138926389679199669
      // 06f: lload 1
      // 070: pop2
      // 071: pop2
      // 072: checkcast java/lang/MatchException
      // 075: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 078: athrow
      // 079: bipush 5
      // 07a: bipush 3
      // 07b: ishr
      // 07c: aload 0
      // 07d: dup_x1
      // 07e: dup_x2
      // 07f: bipush 5
      // 080: bipush 2
      // 081: ishr
      // 082: dup
      // 083: dup
      // 084: pop2
      // 085: ldc2_w -4110147232425991844
      // 088: lload 1
      // 089: pop2
      // 08a: pop2
      // 08b: putfield org/rusherhack/client/impl/Module_C7F15E.ơ Z
      // 08e: bipush 1
      // 08f: dup
      // 090: pop2
      // 091: ldc2_w -4129578686209486991
      // 094: lload 1
      // 095: pop2
      // 096: pop2
      // 097: putfield org/rusherhack/client/impl/Module_C7F15E.Ё I
      // 09a: ldc2_w -4113989589343574318
      // 09d: lload 1
      // 09e: pop2
      // 09f: pop2
      // 0a0: getfield org/rusherhack/client/impl/Module_C7F15E.Ԋ Lorg/rusherhack/core/setting/NumberSetting;
      // 0a3: ldc2_w -4134884398062555191
      // 0a6: lload 1
      // 0a7: pop2
      // 0a8: pop2
      // 0a9: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0ac: checkcast java/lang/Float
      // 0af: ldc2_w -4138727261756399407
      // 0b2: lload 1
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: invokevirtual java/lang/Float.floatValue ()F
      // 0b8: freturn
      // 0b9: ldc2_w -4138926389679199669
      // 0bc: lload 1
      // 0bd: pop2
      // 0be: pop2
      // 0bf: checkcast java/lang/MatchException
      // 0c2: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c5: athrow
      // 0c6: aload 0
      // 0c7: dup
      // 0c8: dup
      // 0c9: ldc2_w -4129578686209486991
      // 0cc: lload 1
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: getfield org/rusherhack/client/impl/Module_C7F15E.Ё I
      // 0d2: bipush 2
      // 0d3: bipush 3
      // 0d4: ixor
      // 0d5: dup
      // 0d6: dup
      // 0d7: pop2
      // 0d8: iadd
      // 0d9: ldc2_w -4129578686209486991
      // 0dc: lload 1
      // 0dd: pop2
      // 0de: pop2
      // 0df: putfield org/rusherhack/client/impl/Module_C7F15E.Ё I
      // 0e2: ldc2_w -4110147232425991844
      // 0e5: lload 1
      // 0e6: pop2
      // 0e7: pop2
      // 0e8: getfield org/rusherhack/client/impl/Module_C7F15E.ơ Z
      // 0eb: aload 3
      // 0ec: ifnull 1de
      // 0ef: ifeq 1c0
      // 0f2: goto 102
      // 0f5: ldc2_w -4138926389679199669
      // 0f8: lload 1
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: checkcast java/lang/MatchException
      // 0fe: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 101: athrow
      // 102: aload 0
      // 103: aload 3
      // 104: ifnull 1c1
      // 107: goto 117
      // 10a: ldc2_w -4138926389679199669
      // 10d: lload 1
      // 10e: pop2
      // 10f: pop2
      // 110: checkcast java/lang/MatchException
      // 113: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 116: athrow
      // 117: dup
      // 118: ldc2_w -4129578686209486991
      // 11b: lload 1
      // 11c: pop2
      // 11d: pop2
      // 11e: getfield org/rusherhack/client/impl/Module_C7F15E.Ё I
      // 121: swap
      // 122: ldc2_w -4115954507407341221
      // 125: lload 1
      // 126: pop2
      // 127: pop2
      // 128: getfield org/rusherhack/client/impl/Module_C7F15E.ӑ Lorg/rusherhack/core/setting/NumberSetting;
      // 12b: ldc2_w -4134884398062555191
      // 12e: lload 1
      // 12f: pop2
      // 130: pop2
      // 131: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 134: checkcast java/lang/Integer
      // 137: ldc2_w -4112394912897956473
      // 13a: lload 1
      // 13b: pop2
      // 13c: pop2
      // 13d: invokevirtual java/lang/Integer.intValue ()I
      // 140: if_icmplt 1c0
      // 143: goto 153
      // 146: ldc2_w -4138926389679199669
      // 149: lload 1
      // 14a: pop2
      // 14b: pop2
      // 14c: checkcast java/lang/MatchException
      // 14f: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 152: athrow
      // 153: bipush 3
      // 154: bipush 4
      // 155: iand
      // 156: aload 0
      // 157: dup_x1
      // 158: dup_x2
      // 159: bipush 3
      // 15a: bipush 3
      // 15b: ixor
      // 15c: bipush 1
      // 15d: dup
      // 15e: pop2
      // 15f: ldc2_w -4110147232425991844
      // 162: lload 1
      // 163: pop2
      // 164: pop2
      // 165: putfield org/rusherhack/client/impl/Module_C7F15E.ơ Z
      // 168: bipush 1
      // 169: dup
      // 16a: pop2
      // 16b: ldc2_w -4129578686209486991
      // 16e: lload 1
      // 16f: pop2
      // 170: pop2
      // 171: putfield org/rusherhack/client/impl/Module_C7F15E.Ё I
      // 174: ldc2_w -4117058618611728864
      // 177: lload 1
      // 178: pop2
      // 179: pop2
      // 17a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 17d: ldc2_w -4137735176936639946
      // 180: lload 1
      // 181: pop2
      // 182: pop2
      // 183: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 186: ldc2_w -4113083922909050139
      // 189: lload 1
      // 18a: pop2
      // 18b: pop2
      // 18c: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 18f: sipush 17323
      // 192: ldc2_w 9107180891157731471
      // 195: lload 1
      // 196: lxor
      // 197: pop2
      // 198: pop
      // 199: ldc_w "DIVING AT Y LEVEL "
      // 19c: dup_x2
      // 19d: pop
      // 19e: invokedynamic makeConcatWithConstants (Ljava/lang/String;D)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 1a3: ldc2_w -4109402370248683250
      // 1a6: lload 1
      // 1a7: pop2
      // 1a8: pop2
      // 1a9: checkcast java/lang/String
      // 1ac: invokevirtual org/rusherhack/client/impl/Module_C7F15E.ǚ (Ljava/lang/String;)V
      // 1af: aload 0
      // 1b0: goto 28f
      // 1b3: ldc2_w -4138926389679199669
      // 1b6: lload 1
      // 1b7: pop2
      // 1b8: pop2
      // 1b9: checkcast java/lang/MatchException
      // 1bc: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1bf: athrow
      // 1c0: aload 0
      // 1c1: aload 3
      // 1c2: ifnull 1e2
      // 1c5: ldc2_w -4110147232425991844
      // 1c8: lload 1
      // 1c9: pop2
      // 1ca: pop2
      // 1cb: getfield org/rusherhack/client/impl/Module_C7F15E.ơ Z
      // 1ce: goto 1de
      // 1d1: ldc2_w -4138926389679199669
      // 1d4: lload 1
      // 1d5: pop2
      // 1d6: pop2
      // 1d7: checkcast java/lang/MatchException
      // 1da: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1dd: athrow
      // 1de: ifne 28e
      // 1e1: aload 0
      // 1e2: dup
      // 1e3: ldc2_w -4129578686209486991
      // 1e6: lload 1
      // 1e7: pop2
      // 1e8: pop2
      // 1e9: getfield org/rusherhack/client/impl/Module_C7F15E.Ё I
      // 1ec: swap
      // 1ed: ldc2_w -4134365234725584403
      // 1f0: lload 1
      // 1f1: pop2
      // 1f2: pop2
      // 1f3: getfield org/rusherhack/client/impl/Module_C7F15E.Ռ Lorg/rusherhack/core/setting/NumberSetting;
      // 1f6: ldc2_w -4134884398062555191
      // 1f9: lload 1
      // 1fa: pop2
      // 1fb: pop2
      // 1fc: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1ff: checkcast java/lang/Integer
      // 202: ldc2_w -4112394912897956473
      // 205: lload 1
      // 206: pop2
      // 207: pop2
      // 208: invokevirtual java/lang/Integer.intValue ()I
      // 20b: aload 3
      // 20c: ifnull 234
      // 20f: if_icmplt 28e
      // 212: goto 222
      // 215: ldc2_w -4138926389679199669
      // 218: lload 1
      // 219: pop2
      // 21a: pop2
      // 21b: checkcast java/lang/MatchException
      // 21e: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 221: athrow
      // 222: bipush 3
      // 223: bipush 3
      // 224: goto 234
      // 227: ldc2_w -4138926389679199669
      // 22a: lload 1
      // 22b: pop2
      // 22c: pop2
      // 22d: checkcast java/lang/MatchException
      // 230: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 233: athrow
      // 234: ixor
      // 235: aload 0
      // 236: dup_x1
      // 237: dup_x2
      // 238: bipush 3
      // 239: bipush 5
      // 23a: iand
      // 23b: dup
      // 23c: dup
      // 23d: pop2
      // 23e: ldc2_w -4110147232425991844
      // 241: lload 1
      // 242: pop2
      // 243: pop2
      // 244: putfield org/rusherhack/client/impl/Module_C7F15E.ơ Z
      // 247: bipush 1
      // 248: dup
      // 249: pop2
      // 24a: ldc2_w -4129578686209486991
      // 24d: lload 1
      // 24e: pop2
      // 24f: pop2
      // 250: putfield org/rusherhack/client/impl/Module_C7F15E.Ё I
      // 253: ldc2_w -4117058618611728864
      // 256: lload 1
      // 257: pop2
      // 258: pop2
      // 259: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 25c: ldc2_w -4137735176936639946
      // 25f: lload 1
      // 260: pop2
      // 261: pop2
      // 262: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 265: ldc2_w -4113083922909050139
      // 268: lload 1
      // 269: pop2
      // 26a: pop2
      // 26b: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 26e: sipush 21959
      // 271: ldc2_w 8239298601880555160
      // 274: lload 1
      // 275: lxor
      // 276: pop2
      // 277: pop
      // 278: ldc_w "CLIMBING AT Y LEVEL "
      // 27b: dup_x2
      // 27c: pop
      // 27d: invokedynamic makeConcatWithConstants (Ljava/lang/String;D)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 282: ldc2_w -4109402370248683250
      // 285: lload 1
      // 286: pop2
      // 287: pop2
      // 288: checkcast java/lang/String
      // 28b: invokevirtual org/rusherhack/client/impl/Module_C7F15E.ǚ (Ljava/lang/String;)V
      // 28e: aload 0
      // 28f: ldc2_w -4110147232425991844
      // 292: lload 1
      // 293: pop2
      // 294: pop2
      // 295: getfield org/rusherhack/client/impl/Module_C7F15E.ơ Z
      // 298: aload 3
      // 299: ifnull 2fb
      // 29c: ifeq 34b
      // 29f: goto 2af
      // 2a2: ldc2_w -4138926389679199669
      // 2a5: lload 1
      // 2a6: pop2
      // 2a7: pop2
      // 2a8: checkcast java/lang/MatchException
      // 2ab: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2ae: athrow
      // 2af: ldc2_w -4117058618611728864
      // 2b2: lload 1
      // 2b3: pop2
      // 2b4: pop2
      // 2b5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2b8: ldc2_w -4137735176936639946
      // 2bb: lload 1
      // 2bc: pop2
      // 2bd: pop2
      // 2be: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2c1: ldc2_w -4121795596424346109
      // 2c4: lload 1
      // 2c5: pop2
      // 2c6: pop2
      // 2c7: invokevirtual net/minecraft/class_1297.method_18798 ()Lnet/minecraft/class_243;
      // 2ca: aload 3
      // 2cb: ifnull 33e
      // 2ce: goto 2de
      // 2d1: ldc2_w -4138926389679199669
      // 2d4: lload 1
      // 2d5: pop2
      // 2d6: pop2
      // 2d7: checkcast java/lang/MatchException
      // 2da: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2dd: athrow
      // 2de: ldc2_w -4128680220481521004
      // 2e1: lload 1
      // 2e2: pop2
      // 2e3: pop2
      // 2e4: getfield net/minecraft/class_243.field_1351 D
      // 2e7: ldc2_w 0.2
      // 2ea: dcmpg
      // 2eb: goto 2fb
      // 2ee: ldc2_w -4138926389679199669
      // 2f1: lload 1
      // 2f2: pop2
      // 2f3: pop2
      // 2f4: checkcast java/lang/MatchException
      // 2f7: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2fa: athrow
      // 2fb: ifge 32b
      // 2fe: aload 0
      // 2ff: ldc2_w -4129578686209486991
      // 302: lload 1
      // 303: pop2
      // 304: pop2
      // 305: getfield org/rusherhack/client/impl/Module_C7F15E.Ё I
      // 308: sipush 20605
      // 30b: ldc2_w 9086449538505463042
      // 30e: lload 1
      // 30f: lxor
      // 310: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 315: bipush 1
      // 316: dup
      // 317: pop2
      // 318: if_icmplt 32b
      // 31b: goto 32b
      // 31e: ldc2_w -4138926389679199669
      // 321: lload 1
      // 322: pop2
      // 323: pop2
      // 324: checkcast java/lang/MatchException
      // 327: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 32a: athrow
      // 32b: aload 0
      // 32c: ldc2_w -4139229943609433603
      // 32f: lload 1
      // 330: pop2
      // 331: pop2
      // 332: getfield org/rusherhack/client/impl/Module_C7F15E.v Lorg/rusherhack/core/setting/NumberSetting;
      // 335: ldc2_w -4134884398062555191
      // 338: lload 1
      // 339: pop2
      // 33a: pop2
      // 33b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 33e: checkcast java/lang/Float
      // 341: ldc2_w -4138727261756399407
      // 344: lload 1
      // 345: pop2
      // 346: pop2
      // 347: invokevirtual java/lang/Float.floatValue ()F
      // 34a: freturn
      // 34b: aload 0
      // 34c: ldc2_w -4115734298199842105
      // 34f: lload 1
      // 350: pop2
      // 351: pop2
      // 352: getfield org/rusherhack/client/impl/Module_C7F15E.Ӿ Lorg/rusherhack/core/setting/NumberSetting;
      // 355: ldc2_w -4134884398062555191
      // 358: lload 1
      // 359: pop2
      // 35a: pop2
      // 35b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 35e: checkcast java/lang/Float
      // 361: ldc2_w -4138727261756399407
      // 364: lload 1
      // 365: pop2
      // 366: pop2
      // 367: invokevirtual java/lang/Float.floatValue ()F
      // 36a: freturn
   }

   public Module_C7F15E() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 0000: getstatic org/rusherhack/client/impl/Module_C7F15E.a J
      // 0003: ldc2_w 4145276528396
      // 0006: lxor
      // 0007: lstore 1
      // 0008: aload 0
      // 0009: dup
      // 000a: sipush 32333
      // 000d: ldc2_w 960687345747886973
      // 0010: lload 1
      // 0011: lxor
      // 0012: pop2
      // 0013: pop
      // 0014: ldc_w "ElytraFly"
      // 0017: sipush 6950
      // 001a: ldc2_w 717672990271596109
      // 001d: lload 1
      // 001e: lxor
      // 001f: pop2
      // 0020: pop
      // 0021: ldc_w "Fly easier with elytras"
      // 0024: ldc2_w 6958053483889446078
      // 0027: lload 1
      // 0028: pop2
      // 0029: pop2
      // 002a: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.MOVEMENT Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 002d: invokespecial org/rusherhack/client/api/feature/module/ToggleableModule.<init> (Ljava/lang/String;Ljava/lang/String;Lorg/rusherhack/client/api/feature/module/ModuleCategory;)V
      // 0030: new org/rusherhack/core/setting/EnumSetting
      // 0033: aload 0
      // 0034: dup_x2
      // 0035: dup
      // 0036: pop2
      // 0037: dup
      // 0038: sipush 14382
      // 003b: ldc2_w 5364801067371513148
      // 003e: lload 1
      // 003f: lxor
      // 0040: pop2
      // 0041: pop
      // 0042: ldc_w "Mode"
      // 0045: ldc2_w 6957573684838416305
      // 0048: lload 1
      // 0049: pop2
      // 004a: pop2
      // 004b: checkcast java/lang/String
      // 004e: ldc2_w 6961348510356458995
      // 0051: lload 1
      // 0052: pop2
      // 0053: pop2
      // 0054: getstatic org/rusherhack/client/impl/Enum_99D23D.CONTROL Lorg/rusherhack/client/impl/Enum_99D23D;
      // 0057: invokespecial org/rusherhack/core/setting/EnumSetting.<init> (Ljava/lang/String;Ljava/lang/Enum;)V
      // 005a: putfield org/rusherhack/client/impl/Module_C7F15E.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 005d: new org/rusherhack/core/setting/BooleanSetting
      // 0060: aload 0
      // 0061: dup
      // 0062: pop2
      // 0063: dup
      // 0064: sipush 27435
      // 0067: ldc2_w 1501562812420920946
      // 006a: lload 1
      // 006b: lxor
      // 006c: pop2
      // 006d: pop
      // 006e: ldc_w "TakeOff"
      // 0071: ldc2_w 6963363779214290869
      // 0074: lload 1
      // 0075: pop2
      // 0076: pop2
      // 0077: checkcast java/lang/String
      // 007a: sipush 22629
      // 007d: ldc2_w 940993793526703467
      // 0080: lload 1
      // 0081: lxor
      // 0082: pop2
      // 0083: pop
      // 0084: ldc_w "Automatically take off when you jump"
      // 0087: ldc2_w 6957573684838416305
      // 008a: lload 1
      // 008b: pop2
      // 008c: pop2
      // 008d: checkcast java/lang/String
      // 0090: bipush 3
      // 0091: bipush 5
      // 0092: iand
      // 0093: dup
      // 0094: dup
      // 0095: pop2
      // 0096: ldc2_w 6961786039265795164
      // 0099: lload 1
      // 009a: pop2
      // 009b: pop2
      // 009c: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 009f: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 00a2: aload 0
      // 00a3: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_C7F15E;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_C7F15E.lambda$new$0 ()Z, ()Z ]
      // 00a8: ldc2_w 6988921063194085218
      // 00ab: lload 1
      // 00ac: pop2
      // 00ad: pop2
      // 00ae: checkcast java/util/function/BooleanSupplier
      // 00b1: invokevirtual org/rusherhack/core/setting/BooleanSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/BooleanSetting;
      // 00b4: putfield org/rusherhack/client/impl/Module_C7F15E.Т Lorg/rusherhack/core/setting/BooleanSetting;
      // 00b7: ldc2_w 6958719026843279154
      // 00ba: lload 1
      // 00bb: pop2
      // 00bc: pop2
      // 00bd: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 00c0: new org/rusherhack/core/setting/BooleanSetting
      // 00c3: aload 0
      // 00c4: dup_x1
      // 00c5: dup_x1
      // 00c6: dup
      // 00c7: pop2
      // 00c8: dup
      // 00c9: sipush 15241
      // 00cc: ldc2_w 4807603624848967298
      // 00cf: lload 1
      // 00d0: lxor
      // 00d1: pop2
      // 00d2: pop
      // 00d3: ldc_w "Descending"
      // 00d6: ldc2_w 6963363779214290869
      // 00d9: lload 1
      // 00da: pop2
      // 00db: pop2
      // 00dc: checkcast java/lang/String
      // 00df: sipush 18591
      // 00e2: ldc2_w 565052637624415703
      // 00e5: lload 1
      // 00e6: lxor
      // 00e7: pop2
      // 00e8: pop
      // 00e9: ldc_w "Only activate when you are falling back down; Useful for 1.12.2 servers"
      // 00ec: ldc2_w 6957573684838416305
      // 00ef: lload 1
      // 00f0: pop2
      // 00f1: pop2
      // 00f2: checkcast java/lang/String
      // 00f5: bipush 4
      // 00f6: bipush 5
      // 00f7: ixor
      // 00f8: dup
      // 00f9: dup
      // 00fa: pop2
      // 00fb: ldc2_w 6961786039265795164
      // 00fe: lload 1
      // 00ff: pop2
      // 0100: pop2
      // 0101: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0104: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0107: putfield org/rusherhack/client/impl/Module_C7F15E.Ӳ Lorg/rusherhack/core/setting/BooleanSetting;
      // 010a: new org/rusherhack/core/setting/NumberSetting
      // 010d: aload 0
      // 010e: dup_x2
      // 010f: dup
      // 0110: pop2
      // 0111: dup
      // 0112: sipush 27232
      // 0115: ldc2_w 136715529836402474
      // 0118: lload 1
      // 0119: lxor
      // 011a: pop2
      // 011b: pop
      // 011c: ldc_w "Timer"
      // 011f: ldc2_w 6963363779214290869
      // 0122: lload 1
      // 0123: pop2
      // 0124: pop2
      // 0125: checkcast java/lang/String
      // 0128: fconst_1
      // 0129: ldc2_w 6959546504036682971
      // 012c: lload 1
      // 012d: pop2
      // 012e: pop2
      // 012f: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0132: ldc_w 0.05
      // 0135: ldc2_w 6959546504036682971
      // 0138: lload 1
      // 0139: pop2
      // 013a: pop2
      // 013b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 013e: fconst_1
      // 013f: ldc2_w 6959546504036682971
      // 0142: lload 1
      // 0143: pop2
      // 0144: pop2
      // 0145: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0148: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 014b: ldc2_w 0.05000000074505806
      // 014e: ldc2_w 6984478429215171350
      // 0151: lload 1
      // 0152: pop2
      // 0153: pop2
      // 0154: invokevirtual org/rusherhack/core/setting/NumberSetting.incremental (D)Lorg/rusherhack/core/setting/NumberSetting;
      // 0157: putfield org/rusherhack/client/impl/Module_C7F15E.ə Lorg/rusherhack/core/setting/NumberSetting;
      // 015a: new org/rusherhack/core/setting/BooleanSetting
      // 015d: aload 0
      // 015e: dup
      // 015f: pop2
      // 0160: dup
      // 0161: sipush 4728
      // 0164: ldc2_w 128122189415509788
      // 0167: lload 1
      // 0168: lxor
      // 0169: pop2
      // 016a: pop
      // 016b: ldc_w "AutoRedeploy"
      // 016e: ldc2_w 6957573684838416305
      // 0171: lload 1
      // 0172: pop2
      // 0173: pop2
      // 0174: checkcast java/lang/String
      // 0177: sipush 13702
      // 017a: ldc2_w 4589867500124063920
      // 017d: lload 1
      // 017e: lxor
      // 017f: pop2
      // 0180: pop
      // 0181: ldc_w "Automatically redeploy into elytra if the server un-deploys you"
      // 0184: ldc2_w 6963363779214290869
      // 0187: lload 1
      // 0188: pop2
      // 0189: pop2
      // 018a: checkcast java/lang/String
      // 018d: bipush 2
      // 018e: bipush 3
      // 018f: ixor
      // 0190: dup
      // 0191: dup
      // 0192: pop2
      // 0193: ldc2_w 6961786039265795164
      // 0196: lload 1
      // 0197: pop2
      // 0198: pop2
      // 0199: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 019c: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 019f: aload 0
      // 01a0: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_C7F15E;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_C7F15E.lambda$new$1 ()Z, ()Z ]
      // 01a5: ldc2_w 6988921063194085218
      // 01a8: lload 1
      // 01a9: pop2
      // 01aa: pop2
      // 01ab: checkcast java/util/function/BooleanSupplier
      // 01ae: invokevirtual org/rusherhack/core/setting/BooleanSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/BooleanSetting;
      // 01b1: putfield org/rusherhack/client/impl/Module_C7F15E.Ә Lorg/rusherhack/core/setting/BooleanSetting;
      // 01b4: new org/rusherhack/core/setting/BooleanSetting
      // 01b7: aload 0
      // 01b8: dup_x1
      // 01b9: dup_x2
      // 01ba: dup
      // 01bb: pop2
      // 01bc: dup
      // 01bd: sipush 12450
      // 01c0: ldc2_w 58144248252714391
      // 01c3: lload 1
      // 01c4: lxor
      // 01c5: pop2
      // 01c6: pop
      // 01c7: ldc_w "UseTimer"
      // 01ca: ldc2_w 6957573684838416305
      // 01cd: lload 1
      // 01ce: pop2
      // 01cf: pop2
      // 01d0: checkcast java/lang/String
      // 01d3: bipush 3
      // 01d4: bipush 5
      // 01d5: iand
      // 01d6: dup
      // 01d7: dup
      // 01d8: pop2
      // 01d9: ldc2_w 6961786039265795164
      // 01dc: lload 1
      // 01dd: pop2
      // 01de: pop2
      // 01df: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 01e2: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 01e5: putfield org/rusherhack/client/impl/Module_C7F15E.Ĳ Lorg/rusherhack/core/setting/BooleanSetting;
      // 01e8: new org/rusherhack/core/setting/BooleanSetting
      // 01eb: aload 0
      // 01ec: dup
      // 01ed: pop2
      // 01ee: dup
      // 01ef: sipush 20788
      // 01f2: ldc2_w 2322858233955363917
      // 01f5: lload 1
      // 01f6: lxor
      // 01f7: pop2
      // 01f8: pop
      // 01f9: ldc_w "PauseInLiquids"
      // 01fc: ldc2_w 6963363779214290869
      // 01ff: lload 1
      // 0200: pop2
      // 0201: pop2
      // 0202: checkcast java/lang/String
      // 0205: bipush 5
      // 0206: bipush 2
      // 0207: ishr
      // 0208: dup
      // 0209: dup
      // 020a: pop2
      // 020b: ldc2_w 6961786039265795164
      // 020e: lload 1
      // 020f: pop2
      // 0210: pop2
      // 0211: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0214: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0217: aload 0
      // 0218: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_C7F15E;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_C7F15E.lambda$new$2 ()Z, ()Z ]
      // 021d: ldc2_w 6988921063194085218
      // 0220: lload 1
      // 0221: pop2
      // 0222: pop2
      // 0223: checkcast java/util/function/BooleanSupplier
      // 0226: invokevirtual org/rusherhack/core/setting/BooleanSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/BooleanSetting;
      // 0229: putfield org/rusherhack/client/impl/Module_C7F15E.Ҋ Lorg/rusherhack/core/setting/BooleanSetting;
      // 022c: new org/rusherhack/core/setting/NullSetting
      // 022f: aload 0
      // 0230: dup
      // 0231: pop2
      // 0232: dup
      // 0233: sipush 325
      // 0236: ldc2_w 3318821163825069180
      // 0239: lload 1
      // 023a: lxor
      // 023b: pop2
      // 023c: pop
      // 023d: ldc_w "Control Settings"
      // 0240: ldc2_w 6957573684838416305
      // 0243: lload 1
      // 0244: pop2
      // 0245: pop2
      // 0246: checkcast java/lang/String
      // 0249: invokespecial org/rusherhack/core/setting/NullSetting.<init> (Ljava/lang/String;)V
      // 024c: aload 0
      // 024d: dup_x1
      // 024e: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_C7F15E;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_C7F15E.lambda$new$3 ()Z, ()Z ]
      // 0253: ldc2_w 6955581827935692261
      // 0256: lload 1
      // 0257: pop2
      // 0258: pop2
      // 0259: checkcast java/util/function/BooleanSupplier
      // 025c: invokevirtual org/rusherhack/core/setting/NullSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/NullSetting;
      // 025f: putfield org/rusherhack/client/impl/Module_C7F15E.Û Lorg/rusherhack/core/setting/NullSetting;
      // 0262: aload 0
      // 0263: dup
      // 0264: dup_x1
      // 0265: new org/rusherhack/core/setting/NumberSetting
      // 0268: aload 0
      // 0269: dup_x1
      // 026a: dup
      // 026b: pop2
      // 026c: dup
      // 026d: sipush 32466
      // 0270: ldc2_w 3392774395111211987
      // 0273: lload 1
      // 0274: lxor
      // 0275: pop2
      // 0276: pop
      // 0277: ldc_w "Speed"
      // 027a: ldc2_w 6963363779214290869
      // 027d: lload 1
      // 027e: pop2
      // 027f: pop2
      // 0280: checkcast java/lang/String
      // 0283: dconst_1
      // 0284: ldc2_w 6986841186240510940
      // 0287: lload 1
      // 0288: pop2
      // 0289: pop2
      // 028a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 028d: ldc2_w 0.1
      // 0290: ldc2_w 6986841186240510940
      // 0293: lload 1
      // 0294: pop2
      // 0295: pop2
      // 0296: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0299: ldc2_w 10.0
      // 029c: ldc2_w 6986841186240510940
      // 029f: lload 1
      // 02a0: pop2
      // 02a1: pop2
      // 02a2: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 02a5: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 02a8: ldc2_w 0.01
      // 02ab: ldc2_w 6984478429215171350
      // 02ae: lload 1
      // 02af: pop2
      // 02b0: pop2
      // 02b1: invokevirtual org/rusherhack/core/setting/NumberSetting.incremental (D)Lorg/rusherhack/core/setting/NumberSetting;
      // 02b4: putfield org/rusherhack/client/impl/Module_C7F15E.Ժ Lorg/rusherhack/core/setting/NumberSetting;
      // 02b7: new org/rusherhack/core/setting/NumberSetting
      // 02ba: aload 0
      // 02bb: dup_x2
      // 02bc: dup
      // 02bd: pop2
      // 02be: dup
      // 02bf: sipush 26022
      // 02c2: ldc2_w 3834524771044038817
      // 02c5: lload 1
      // 02c6: lxor
      // 02c7: pop2
      // 02c8: pop
      // 02c9: ldc_w "VerticalSpeed"
      // 02cc: ldc2_w 6957573684838416305
      // 02cf: lload 1
      // 02d0: pop2
      // 02d1: pop2
      // 02d2: checkcast java/lang/String
      // 02d5: dconst_1
      // 02d6: ldc2_w 6986841186240510940
      // 02d9: lload 1
      // 02da: pop2
      // 02db: pop2
      // 02dc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 02df: ldc2_w 0.1
      // 02e2: ldc2_w 6986841186240510940
      // 02e5: lload 1
      // 02e6: pop2
      // 02e7: pop2
      // 02e8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 02eb: ldc2_w 10.0
      // 02ee: ldc2_w 6986841186240510940
      // 02f1: lload 1
      // 02f2: pop2
      // 02f3: pop2
      // 02f4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 02f7: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 02fa: ldc2_w 0.1
      // 02fd: ldc2_w 6984478429215171350
      // 0300: lload 1
      // 0301: pop2
      // 0302: pop2
      // 0303: invokevirtual org/rusherhack/core/setting/NumberSetting.incremental (D)Lorg/rusherhack/core/setting/NumberSetting;
      // 0306: putfield org/rusherhack/client/impl/Module_C7F15E.ɪ Lorg/rusherhack/core/setting/NumberSetting;
      // 0309: new org/rusherhack/core/setting/EnumSetting
      // 030c: aload 0
      // 030d: dup
      // 030e: pop2
      // 030f: dup
      // 0310: sipush 32548
      // 0313: ldc2_w 5438218797475922436
      // 0316: lload 1
      // 0317: lxor
      // 0318: pop2
      // 0319: pop
      // 031a: ldc_w "Ascend"
      // 031d: ldc2_w 6963363779214290869
      // 0320: lload 1
      // 0321: pop2
      // 0322: pop2
      // 0323: checkcast java/lang/String
      // 0326: ldc2_w 6962350634367210638
      // 0329: lload 1
      // 032a: pop2
      // 032b: pop2
      // 032c: getstatic org/rusherhack/client/impl/Enum_BDC584.JUMP Lorg/rusherhack/client/impl/Enum_BDC584;
      // 032f: invokespecial org/rusherhack/core/setting/EnumSetting.<init> (Ljava/lang/String;Ljava/lang/Enum;)V
      // 0332: putfield org/rusherhack/client/impl/Module_C7F15E.Ҿ Lorg/rusherhack/core/setting/EnumSetting;
      // 0335: new org/rusherhack/core/setting/NumberSetting
      // 0338: aload 0
      // 0339: dup
      // 033a: pop2
      // 033b: dup
      // 033c: sipush 11560
      // 033f: ldc2_w 4162889781780664394
      // 0342: lload 1
      // 0343: lxor
      // 0344: pop2
      // 0345: pop
      // 0346: ldc_w "GlideSpeed"
      // 0349: ldc2_w 6957573684838416305
      // 034c: lload 1
      // 034d: pop2
      // 034e: pop2
      // 034f: checkcast java/lang/String
      // 0352: dconst_0
      // 0353: ldc2_w 6986841186240510940
      // 0356: lload 1
      // 0357: pop2
      // 0358: pop2
      // 0359: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 035c: dconst_0
      // 035d: ldc2_w 6986841186240510940
      // 0360: lload 1
      // 0361: pop2
      // 0362: pop2
      // 0363: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0366: ldc2_w 0.1
      // 0369: ldc2_w 6986841186240510940
      // 036c: lload 1
      // 036d: pop2
      // 036e: pop2
      // 036f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0372: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 0375: putfield org/rusherhack/client/impl/Module_C7F15E.ӵ Lorg/rusherhack/core/setting/NumberSetting;
      // 0378: new org/rusherhack/core/setting/NullSetting
      // 037b: aload 0
      // 037c: dup
      // 037d: pop2
      // 037e: dup
      // 037f: sipush 5901
      // 0382: ldc2_w 4296752880513903109
      // 0385: lload 1
      // 0386: lxor
      // 0387: pop2
      // 0388: pop
      // 0389: ldc_w "Firework Settings"
      // 038c: ldc2_w 6963363779214290869
      // 038f: lload 1
      // 0390: pop2
      // 0391: pop2
      // 0392: checkcast java/lang/String
      // 0395: invokespecial org/rusherhack/core/setting/NullSetting.<init> (Ljava/lang/String;)V
      // 0398: aload 0
      // 0399: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_C7F15E;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_C7F15E.lambda$new$4 ()Z, ()Z ]
      // 039e: ldc2_w 6955581827935692261
      // 03a1: lload 1
      // 03a2: pop2
      // 03a3: pop2
      // 03a4: checkcast java/util/function/BooleanSupplier
      // 03a7: invokevirtual org/rusherhack/core/setting/NullSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/NullSetting;
      // 03aa: putfield org/rusherhack/client/impl/Module_C7F15E.ԥ Lorg/rusherhack/core/setting/NullSetting;
      // 03ad: aload 0
      // 03ae: dup
      // 03af: dup_x1
      // 03b0: new org/rusherhack/core/setting/BooleanSetting
      // 03b3: aload 0
      // 03b4: dup_x1
      // 03b5: dup
      // 03b6: pop2
      // 03b7: dup
      // 03b8: sipush 853
      // 03bb: ldc2_w 8610198438504889956
      // 03be: lload 1
      // 03bf: lxor
      // 03c0: pop2
      // 03c1: pop
      // 03c2: ldc_w "Control"
      // 03c5: ldc2_w 6957573684838416305
      // 03c8: lload 1
      // 03c9: pop2
      // 03ca: pop2
      // 03cb: checkcast java/lang/String
      // 03ce: bipush 5
      // 03cf: bipush 2
      // 03d0: ishr
      // 03d1: dup
      // 03d2: dup
      // 03d3: pop2
      // 03d4: ldc2_w 6961786039265795164
      // 03d7: lload 1
      // 03d8: pop2
      // 03d9: pop2
      // 03da: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 03dd: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 03e0: putfield org/rusherhack/client/impl/Module_C7F15E.ώ Lorg/rusherhack/core/setting/BooleanSetting;
      // 03e3: new org/rusherhack/core/setting/BooleanSetting
      // 03e6: aload 0
      // 03e7: dup_x2
      // 03e8: dup
      // 03e9: pop2
      // 03ea: dup
      // 03eb: sipush 18230
      // 03ee: ldc2_w 9177539219715406417
      // 03f1: lload 1
      // 03f2: lxor
      // 03f3: pop2
      // 03f4: pop
      // 03f5: ldc_w "Strict"
      // 03f8: ldc2_w 6963363779214290869
      // 03fb: lload 1
      // 03fc: pop2
      // 03fd: pop2
      // 03fe: checkcast java/lang/String
      // 0401: bipush 2
      // 0402: bipush 3
      // 0403: ixor
      // 0404: dup
      // 0405: dup
      // 0406: pop2
      // 0407: ldc2_w 6961786039265795164
      // 040a: lload 1
      // 040b: pop2
      // 040c: pop2
      // 040d: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0410: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0413: putfield org/rusherhack/client/impl/Module_C7F15E.ҋ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0416: new org/rusherhack/core/setting/BooleanSetting
      // 0419: aload 0
      // 041a: dup
      // 041b: pop2
      // 041c: dup
      // 041d: sipush 15790
      // 0420: ldc2_w 3047899432243773602
      // 0423: lload 1
      // 0424: lxor
      // 0425: pop2
      // 0426: pop
      // 0427: ldc_w "Inventory"
      // 042a: ldc2_w 6957573684838416305
      // 042d: lload 1
      // 042e: pop2
      // 042f: pop2
      // 0430: checkcast java/lang/String
      // 0433: sipush 25459
      // 0436: ldc2_w 220392648805031424
      // 0439: lload 1
      // 043a: lxor
      // 043b: pop2
      // 043c: pop
      // 043d: ldc_w "Pulls fireworks from the inventory instead of just hotbar"
      // 0440: ldc2_w 6963363779214290869
      // 0443: lload 1
      // 0444: pop2
      // 0445: pop2
      // 0446: checkcast java/lang/String
      // 0449: bipush 5
      // 044a: bipush 2
      // 044b: ishr
      // 044c: dup
      // 044d: dup
      // 044e: pop2
      // 044f: ldc2_w 6961786039265795164
      // 0452: lload 1
      // 0453: pop2
      // 0454: pop2
      // 0455: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0458: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 045b: putfield org/rusherhack/client/impl/Module_C7F15E.ͼ Lorg/rusherhack/core/setting/BooleanSetting;
      // 045e: new org/rusherhack/core/setting/EnumSetting
      // 0461: aload 0
      // 0462: dup
      // 0463: pop2
      // 0464: dup
      // 0465: sipush 30191
      // 0468: ldc2_w 5746653491600525531
      // 046b: lload 1
      // 046c: lxor
      // 046d: pop2
      // 046e: pop
      // 046f: ldc_w "DelayMode"
      // 0472: ldc2_w 6957573684838416305
      // 0475: lload 1
      // 0476: pop2
      // 0477: pop2
      // 0478: checkcast java/lang/String
      // 047b: ldc2_w 6989531878611581891
      // 047e: lload 1
      // 047f: pop2
      // 0480: pop2
      // 0481: getstatic org/rusherhack/client/impl/Enum_D3F810.DYNAMIC Lorg/rusherhack/client/impl/Enum_D3F810;
      // 0484: invokespecial org/rusherhack/core/setting/EnumSetting.<init> (Ljava/lang/String;Ljava/lang/Enum;)V
      // 0487: putfield org/rusherhack/client/impl/Module_C7F15E.å Lorg/rusherhack/core/setting/EnumSetting;
      // 048a: new org/rusherhack/core/setting/NumberSetting
      // 048d: aload 0
      // 048e: dup
      // 048f: pop2
      // 0490: dup
      // 0491: sipush 13102
      // 0494: ldc2_w 2537823580472266311
      // 0497: lload 1
      // 0498: lxor
      // 0499: pop2
      // 049a: pop
      // 049b: ldc_w "StaticDelay"
      // 049e: ldc2_w 6963363779214290869
      // 04a1: lload 1
      // 04a2: pop2
      // 04a3: pop2
      // 04a4: checkcast java/lang/String
      // 04a7: sipush 5006
      // 04aa: ldc2_w 1310285806285140200
      // 04ad: lload 1
      // 04ae: lxor
      // 04af: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b4: bipush 1
      // 04b5: dup
      // 04b6: pop2
      // 04b7: ldc2_w 6957530399243625193
      // 04ba: lload 1
      // 04bb: pop2
      // 04bc: pop2
      // 04bd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 04c0: sipush 22969
      // 04c3: ldc2_w 4005519057396890310
      // 04c6: lload 1
      // 04c7: lxor
      // 04c8: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04cd: bipush 1
      // 04ce: dup
      // 04cf: pop2
      // 04d0: ldc2_w 6957530399243625193
      // 04d3: lload 1
      // 04d4: pop2
      // 04d5: pop2
      // 04d6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 04d9: sipush 14997
      // 04dc: ldc2_w 9195382718919547369
      // 04df: lload 1
      // 04e0: lxor
      // 04e1: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e6: bipush 1
      // 04e7: dup
      // 04e8: pop2
      // 04e9: ldc2_w 6957530399243625193
      // 04ec: lload 1
      // 04ed: pop2
      // 04ee: pop2
      // 04ef: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 04f2: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 04f5: aload 0
      // 04f6: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_C7F15E;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_C7F15E.lambda$new$5 ()Z, ()Z ]
      // 04fb: ldc2_w 6983868783922475876
      // 04fe: lload 1
      // 04ff: pop2
      // 0500: pop2
      // 0501: checkcast java/util/function/BooleanSupplier
      // 0504: invokevirtual org/rusherhack/core/setting/NumberSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/NumberSetting;
      // 0507: putfield org/rusherhack/client/impl/Module_C7F15E.Ɣ Lorg/rusherhack/core/setting/NumberSetting;
      // 050a: astore 3
      // 050b: new org/rusherhack/core/setting/NullSetting
      // 050e: aload 0
      // 050f: dup
      // 0510: pop2
      // 0511: dup
      // 0512: sipush 21953
      // 0515: ldc2_w 8786055751458433263
      // 0518: lload 1
      // 0519: lxor
      // 051a: pop2
      // 051b: pop
      // 051c: ldc_w "Boost Settings"
      // 051f: ldc2_w 6957573684838416305
      // 0522: lload 1
      // 0523: pop2
      // 0524: pop2
      // 0525: checkcast java/lang/String
      // 0528: invokespecial org/rusherhack/core/setting/NullSetting.<init> (Ljava/lang/String;)V
      // 052b: aload 0
      // 052c: dup_x1
      // 052d: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_C7F15E;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_C7F15E.lambda$new$6 ()Z, ()Z ]
      // 0532: ldc2_w 6955581827935692261
      // 0535: lload 1
      // 0536: pop2
      // 0537: pop2
      // 0538: checkcast java/util/function/BooleanSupplier
      // 053b: invokevirtual org/rusherhack/core/setting/NullSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/NullSetting;
      // 053e: putfield org/rusherhack/client/impl/Module_C7F15E.ϝ Lorg/rusherhack/core/setting/NullSetting;
      // 0541: aload 0
      // 0542: dup
      // 0543: dup2
      // 0544: dup2
      // 0545: dup2
      // 0546: dup2
      // 0547: new org/rusherhack/core/setting/BooleanSetting
      // 054a: aload 0
      // 054b: dup_x1
      // 054c: dup
      // 054d: pop2
      // 054e: dup
      // 054f: sipush 20919
      // 0552: ldc2_w 3605814456276692222
      // 0555: lload 1
      // 0556: lxor
      // 0557: pop2
      // 0558: pop
      // 0559: ldc_w "Automatic"
      // 055c: ldc2_w 6963363779214290869
      // 055f: lload 1
      // 0560: pop2
      // 0561: pop2
      // 0562: checkcast java/lang/String
      // 0565: bipush 3
      // 0566: bipush 1
      // 0567: ishr
      // 0568: dup
      // 0569: dup
      // 056a: pop2
      // 056b: ldc2_w 6961786039265795164
      // 056e: lload 1
      // 056f: pop2
      // 0570: pop2
      // 0571: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0574: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0577: putfield org/rusherhack/client/impl/Module_C7F15E.Ƣ Lorg/rusherhack/core/setting/BooleanSetting;
      // 057a: new org/rusherhack/core/setting/NumberSetting
      // 057d: aload 0
      // 057e: dup_x2
      // 057f: dup
      // 0580: pop2
      // 0581: dup
      // 0582: sipush 26989
      // 0585: ldc2_w 8860036706127811684
      // 0588: lload 1
      // 0589: lxor
      // 058a: pop2
      // 058b: pop
      // 058c: ldc_w "BoostTicks"
      // 058f: ldc2_w 6957573684838416305
      // 0592: lload 1
      // 0593: pop2
      // 0594: pop2
      // 0595: checkcast java/lang/String
      // 0598: sipush 30058
      // 059b: ldc2_w 5664742698419128446
      // 059e: lload 1
      // 059f: lxor
      // 05a0: pop2
      // 05a1: pop
      // 05a2: ldc_w "Number of ticks to boost for"
      // 05a5: ldc2_w 6963363779214290869
      // 05a8: lload 1
      // 05a9: pop2
      // 05aa: pop2
      // 05ab: checkcast java/lang/String
      // 05ae: sipush 4797
      // 05b1: ldc2_w 234407764546433512
      // 05b4: lload 1
      // 05b5: lxor
      // 05b6: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05bb: bipush 1
      // 05bc: dup
      // 05bd: pop2
      // 05be: ldc2_w 6957530399243625193
      // 05c1: lload 1
      // 05c2: pop2
      // 05c3: pop2
      // 05c4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 05c7: bipush 3
      // 05c8: bipush 2
      // 05c9: ishr
      // 05ca: bipush 1
      // 05cb: dup
      // 05cc: pop2
      // 05cd: ldc2_w 6957530399243625193
      // 05d0: lload 1
      // 05d1: pop2
      // 05d2: pop2
      // 05d3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 05d6: sipush 18425
      // 05d9: ldc2_w 4873120587050116225
      // 05dc: lload 1
      // 05dd: lxor
      // 05de: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e3: bipush 1
      // 05e4: dup
      // 05e5: pop2
      // 05e6: ldc2_w 6957530399243625193
      // 05e9: lload 1
      // 05ea: pop2
      // 05eb: pop2
      // 05ec: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 05ef: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 05f2: putfield org/rusherhack/client/impl/Module_C7F15E.ˡ Lorg/rusherhack/core/setting/NumberSetting;
      // 05f5: new org/rusherhack/core/setting/NumberSetting
      // 05f8: aload 0
      // 05f9: dup
      // 05fa: pop2
      // 05fb: dup
      // 05fc: sipush 10183
      // 05ff: ldc2_w 427004039830100658
      // 0602: lload 1
      // 0603: lxor
      // 0604: pop2
      // 0605: pop
      // 0606: ldc_w "TargetY"
      // 0609: ldc2_w 6957573684838416305
      // 060c: lload 1
      // 060d: pop2
      // 060e: pop2
      // 060f: checkcast java/lang/String
      // 0612: sipush 32185
      // 0615: ldc2_w 5921658325102756095
      // 0618: lload 1
      // 0619: lxor
      // 061a: pop2
      // 061b: pop
      // 061c: ldc_w "The minimum Y level to ascend to"
      // 061f: ldc2_w 6963363779214290869
      // 0622: lload 1
      // 0623: pop2
      // 0624: pop2
      // 0625: checkcast java/lang/String
      // 0628: sipush 626
      // 062b: ldc2_w 8886516072087920911
      // 062e: lload 1
      // 062f: lxor
      // 0630: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0635: bipush 1
      // 0636: dup
      // 0637: pop2
      // 0638: ldc2_w 6957530399243625193
      // 063b: lload 1
      // 063c: pop2
      // 063d: pop2
      // 063e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0641: sipush 25939
      // 0644: ldc2_w 3102414134697477694
      // 0647: lload 1
      // 0648: lxor
      // 0649: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064e: bipush 1
      // 064f: dup
      // 0650: pop2
      // 0651: ldc2_w 6957530399243625193
      // 0654: lload 1
      // 0655: pop2
      // 0656: pop2
      // 0657: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 065a: sipush 17362
      // 065d: ldc2_w 2843702925080649907
      // 0660: lload 1
      // 0661: lxor
      // 0662: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0667: bipush 1
      // 0668: dup
      // 0669: pop2
      // 066a: ldc2_w 6957530399243625193
      // 066d: lload 1
      // 066e: pop2
      // 066f: pop2
      // 0670: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0673: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 0676: putfield org/rusherhack/client/impl/Module_C7F15E.ԙ Lorg/rusherhack/core/setting/NumberSetting;
      // 0679: new org/rusherhack/core/setting/NumberSetting
      // 067c: aload 0
      // 067d: dup
      // 067e: pop2
      // 067f: dup
      // 0680: sipush 21307
      // 0683: ldc2_w 4195283663194893852
      // 0686: lload 1
      // 0687: lxor
      // 0688: pop2
      // 0689: pop
      // 068a: ldc_w "MaximumY"
      // 068d: ldc2_w 6957573684838416305
      // 0690: lload 1
      // 0691: pop2
      // 0692: pop2
      // 0693: checkcast java/lang/String
      // 0696: sipush 21050
      // 0699: ldc2_w 2865360346692693847
      // 069c: lload 1
      // 069d: lxor
      // 069e: pop2
      // 069f: pop
      // 06a0: ldc_w "The maximum Y level to ascend to"
      // 06a3: ldc2_w 6963363779214290869
      // 06a6: lload 1
      // 06a7: pop2
      // 06a8: pop2
      // 06a9: checkcast java/lang/String
      // 06ac: sipush 13354
      // 06af: ldc2_w 9155989512807061341
      // 06b2: lload 1
      // 06b3: lxor
      // 06b4: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b9: bipush 1
      // 06ba: dup
      // 06bb: pop2
      // 06bc: ldc2_w 6957530399243625193
      // 06bf: lload 1
      // 06c0: pop2
      // 06c1: pop2
      // 06c2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 06c5: sipush 20747
      // 06c8: ldc2_w 4969693205255123573
      // 06cb: lload 1
      // 06cc: lxor
      // 06cd: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d2: bipush 1
      // 06d3: dup
      // 06d4: pop2
      // 06d5: ldc2_w 6957530399243625193
      // 06d8: lload 1
      // 06d9: pop2
      // 06da: pop2
      // 06db: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 06de: sipush 8735
      // 06e1: ldc2_w 5792370994087887206
      // 06e4: lload 1
      // 06e5: lxor
      // 06e6: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06eb: bipush 1
      // 06ec: dup
      // 06ed: pop2
      // 06ee: ldc2_w 6957530399243625193
      // 06f1: lload 1
      // 06f2: pop2
      // 06f3: pop2
      // 06f4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 06f7: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 06fa: putfield org/rusherhack/client/impl/Module_C7F15E.ω Lorg/rusherhack/core/setting/NumberSetting;
      // 06fd: new org/rusherhack/core/setting/NumberSetting
      // 0700: aload 0
      // 0701: dup
      // 0702: pop2
      // 0703: dup
      // 0704: sipush 29412
      // 0707: ldc2_w 1449389945097261001
      // 070a: lload 1
      // 070b: lxor
      // 070c: pop2
      // 070d: pop
      // 070e: ldc_w "EmergeSpeed"
      // 0711: ldc2_w 6957573684838416305
      // 0714: lload 1
      // 0715: pop2
      // 0716: pop2
      // 0717: checkcast java/lang/String
      // 071a: sipush 32290
      // 071d: ldc2_w 2038195221069824889
      // 0720: lload 1
      // 0721: lxor
      // 0722: pop2
      // 0723: pop
      // 0724: ldc_w "Speed required to start ascending in km/h"
      // 0727: ldc2_w 6963363779214290869
      // 072a: lload 1
      // 072b: pop2
      // 072c: pop2
      // 072d: checkcast java/lang/String
      // 0730: ldc_w 140.0
      // 0733: ldc2_w 6959546504036682971
      // 0736: lload 1
      // 0737: pop2
      // 0738: pop2
      // 0739: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 073c: ldc_w 10.0
      // 073f: ldc2_w 6959546504036682971
      // 0742: lload 1
      // 0743: pop2
      // 0744: pop2
      // 0745: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0748: ldc_w 140.0
      // 074b: ldc2_w 6959546504036682971
      // 074e: lload 1
      // 074f: pop2
      // 0750: pop2
      // 0751: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0754: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 0757: ldc2_w 0.5
      // 075a: ldc2_w 6984478429215171350
      // 075d: lload 1
      // 075e: pop2
      // 075f: pop2
      // 0760: invokevirtual org/rusherhack/core/setting/NumberSetting.incremental (D)Lorg/rusherhack/core/setting/NumberSetting;
      // 0763: putfield org/rusherhack/client/impl/Module_C7F15E.ƀ Lorg/rusherhack/core/setting/NumberSetting;
      // 0766: new org/rusherhack/core/setting/BooleanSetting
      // 0769: aload 0
      // 076a: dup
      // 076b: pop2
      // 076c: dup
      // 076d: sipush 32644
      // 0770: ldc2_w 1707253644682461904
      // 0773: lload 1
      // 0774: lxor
      // 0775: pop2
      // 0776: pop
      // 0777: ldc_w "Stabilize"
      // 077a: ldc2_w 6957573684838416305
      // 077d: lload 1
      // 077e: pop2
      // 077f: pop2
      // 0780: checkcast java/lang/String
      // 0783: sipush 2533
      // 0786: ldc2_w 3091558017319073010
      // 0789: lload 1
      // 078a: lxor
      // 078b: pop2
      // 078c: pop
      // 078d: ldc_w "Hold glide while above TargetY"
      // 0790: ldc2_w 6963363779214290869
      // 0793: lload 1
      // 0794: pop2
      // 0795: pop2
      // 0796: checkcast java/lang/String
      // 0799: bipush 5
      // 079a: bipush 3
      // 079b: ishr
      // 079c: bipush 1
      // 079d: dup
      // 079e: pop2
      // 079f: ldc2_w 6961786039265795164
      // 07a2: lload 1
      // 07a3: pop2
      // 07a4: pop2
      // 07a5: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 07a8: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 07ab: putfield org/rusherhack/client/impl/Module_C7F15E.ŕ Lorg/rusherhack/core/setting/BooleanSetting;
      // 07ae: new org/rusherhack/core/setting/BooleanSetting
      // 07b1: aload 0
      // 07b2: dup
      // 07b3: pop2
      // 07b4: dup
      // 07b5: sipush 24274
      // 07b8: ldc2_w 95798156409873294
      // 07bb: lload 1
      // 07bc: lxor
      // 07bd: pop2
      // 07be: pop
      // 07bf: ldc_w "Constant"
      // 07c2: ldc2_w 6957573684838416305
      // 07c5: lload 1
      // 07c6: pop2
      // 07c7: pop2
      // 07c8: checkcast java/lang/String
      // 07cb: sipush 5082
      // 07ce: ldc2_w 4505885416971595337
      // 07d1: lload 1
      // 07d2: lxor
      // 07d3: pop2
      // 07d4: pop
      // 07d5: ldc_w "Boost constantly"
      // 07d8: ldc2_w 6963363779214290869
      // 07db: lload 1
      // 07dc: pop2
      // 07dd: pop2
      // 07de: checkcast java/lang/String
      // 07e1: bipush 2
      // 07e2: bipush 5
      // 07e3: iand
      // 07e4: bipush 1
      // 07e5: dup
      // 07e6: pop2
      // 07e7: ldc2_w 6961786039265795164
      // 07ea: lload 1
      // 07eb: pop2
      // 07ec: pop2
      // 07ed: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 07f0: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 07f3: putfield org/rusherhack/client/impl/Module_C7F15E.γ Lorg/rusherhack/core/setting/BooleanSetting;
      // 07f6: new org/rusherhack/core/setting/NumberSetting
      // 07f9: aload 0
      // 07fa: dup
      // 07fb: pop2
      // 07fc: dup
      // 07fd: sipush 6725
      // 0800: ldc2_w 624795540831037289
      // 0803: lload 1
      // 0804: lxor
      // 0805: pop2
      // 0806: pop
      // 0807: ldc_w "EmergePitch"
      // 080a: ldc2_w 6957573684838416305
      // 080d: lload 1
      // 080e: pop2
      // 080f: pop2
      // 0810: checkcast java/lang/String
      // 0813: ldc_w -40.0
      // 0816: ldc2_w 6959546504036682971
      // 0819: lload 1
      // 081a: pop2
      // 081b: pop2
      // 081c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 081f: ldc_w -90.0
      // 0822: ldc2_w 6959546504036682971
      // 0825: lload 1
      // 0826: pop2
      // 0827: pop2
      // 0828: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 082b: ldc_w 90.0
      // 082e: ldc2_w 6959546504036682971
      // 0831: lload 1
      // 0832: pop2
      // 0833: pop2
      // 0834: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0837: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 083a: dconst_1
      // 083b: ldc2_w 6984478429215171350
      // 083e: lload 1
      // 083f: pop2
      // 0840: pop2
      // 0841: invokevirtual org/rusherhack/core/setting/NumberSetting.incremental (D)Lorg/rusherhack/core/setting/NumberSetting;
      // 0844: bipush 3
      // 0845: bipush 5
      // 0846: iand
      // 0847: dup
      // 0848: dup
      // 0849: pop2
      // 084a: ldc2_w 6983998490200033424
      // 084d: lload 1
      // 084e: pop2
      // 084f: pop2
      // 0850: invokevirtual org/rusherhack/core/setting/NumberSetting.setHidden (Z)Lorg/rusherhack/core/setting/NumberSetting;
      // 0853: putfield org/rusherhack/client/impl/Module_C7F15E.ȗ Lorg/rusherhack/core/setting/NumberSetting;
      // 0856: new org/rusherhack/core/setting/NumberSetting
      // 0859: aload 0
      // 085a: dup
      // 085b: pop2
      // 085c: dup
      // 085d: sipush 17867
      // 0860: ldc2_w 2532009758143428740
      // 0863: lload 1
      // 0864: lxor
      // 0865: pop2
      // 0866: pop
      // 0867: ldc_w "GainPitch"
      // 086a: ldc2_w 6963363779214290869
      // 086d: lload 1
      // 086e: pop2
      // 086f: pop2
      // 0870: checkcast java/lang/String
      // 0873: ldc_w 40.0
      // 0876: ldc2_w 6959546504036682971
      // 0879: lload 1
      // 087a: pop2
      // 087b: pop2
      // 087c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 087f: ldc_w -90.0
      // 0882: ldc2_w 6959546504036682971
      // 0885: lload 1
      // 0886: pop2
      // 0887: pop2
      // 0888: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 088b: ldc_w 90.0
      // 088e: ldc2_w 6959546504036682971
      // 0891: lload 1
      // 0892: pop2
      // 0893: pop2
      // 0894: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0897: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 089a: dconst_1
      // 089b: ldc2_w 6984478429215171350
      // 089e: lload 1
      // 089f: pop2
      // 08a0: pop2
      // 08a1: invokevirtual org/rusherhack/core/setting/NumberSetting.incremental (D)Lorg/rusherhack/core/setting/NumberSetting;
      // 08a4: bipush 3
      // 08a5: bipush 1
      // 08a6: ishr
      // 08a7: dup
      // 08a8: dup
      // 08a9: pop2
      // 08aa: ldc2_w 6983998490200033424
      // 08ad: lload 1
      // 08ae: pop2
      // 08af: pop2
      // 08b0: invokevirtual org/rusherhack/core/setting/NumberSetting.setHidden (Z)Lorg/rusherhack/core/setting/NumberSetting;
      // 08b3: putfield org/rusherhack/client/impl/Module_C7F15E.ǐ Lorg/rusherhack/core/setting/NumberSetting;
      // 08b6: new org/rusherhack/core/setting/NumberSetting
      // 08b9: aload 0
      // 08ba: dup
      // 08bb: pop2
      // 08bc: dup
      // 08bd: sipush 31170
      // 08c0: ldc2_w 8150289980391130300
      // 08c3: lload 1
      // 08c4: lxor
      // 08c5: pop2
      // 08c6: pop
      // 08c7: ldc_w "Speed"
      // 08ca: ldc2_w 6957573684838416305
      // 08cd: lload 1
      // 08ce: pop2
      // 08cf: pop2
      // 08d0: checkcast java/lang/String
      // 08d3: ldc2_w 0.5
      // 08d6: ldc2_w 6986841186240510940
      // 08d9: lload 1
      // 08da: pop2
      // 08db: pop2
      // 08dc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 08df: ldc2_w 0.1
      // 08e2: ldc2_w 6986841186240510940
      // 08e5: lload 1
      // 08e6: pop2
      // 08e7: pop2
      // 08e8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 08eb: ldc2_w 3.0
      // 08ee: ldc2_w 6986841186240510940
      // 08f1: lload 1
      // 08f2: pop2
      // 08f3: pop2
      // 08f4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 08f7: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 08fa: ldc2_w 0.1
      // 08fd: ldc2_w 6984478429215171350
      // 0900: lload 1
      // 0901: pop2
      // 0902: pop2
      // 0903: invokevirtual org/rusherhack/core/setting/NumberSetting.incremental (D)Lorg/rusherhack/core/setting/NumberSetting;
      // 0906: putfield org/rusherhack/client/impl/Module_C7F15E.Ш Lorg/rusherhack/core/setting/NumberSetting;
      // 0909: new org/rusherhack/core/setting/NumberSetting
      // 090c: aload 0
      // 090d: dup
      // 090e: pop2
      // 090f: dup
      // 0910: sipush 19431
      // 0913: ldc2_w 7641486806691067615
      // 0916: lload 1
      // 0917: lxor
      // 0918: pop2
      // 0919: pop
      // 091a: ldc_w "SpeedLimit"
      // 091d: ldc2_w 6963363779214290869
      // 0920: lload 1
      // 0921: pop2
      // 0922: pop2
      // 0923: checkcast java/lang/String
      // 0926: sipush 18276
      // 0929: ldc2_w 7250607295637076492
      // 092c: lload 1
      // 092d: lxor
      // 092e: pop2
      // 092f: pop
      // 0930: ldc_w "Maximum speed to reach in km/h"
      // 0933: ldc2_w 6957573684838416305
      // 0936: lload 1
      // 0937: pop2
      // 0938: pop2
      // 0939: checkcast java/lang/String
      // 093c: ldc2_w 190.0
      // 093f: ldc2_w 6986841186240510940
      // 0942: lload 1
      // 0943: pop2
      // 0944: pop2
      // 0945: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0948: ldc2_w 60.0
      // 094b: ldc2_w 6986841186240510940
      // 094e: lload 1
      // 094f: pop2
      // 0950: pop2
      // 0951: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0954: ldc2_w 300.0
      // 0957: ldc2_w 6986841186240510940
      // 095a: lload 1
      // 095b: pop2
      // 095c: pop2
      // 095d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0960: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 0963: dconst_1
      // 0964: ldc2_w 6984478429215171350
      // 0967: lload 1
      // 0968: pop2
      // 0969: pop2
      // 096a: invokevirtual org/rusherhack/core/setting/NumberSetting.incremental (D)Lorg/rusherhack/core/setting/NumberSetting;
      // 096d: putfield org/rusherhack/client/impl/Module_C7F15E.Ǫ Lorg/rusherhack/core/setting/NumberSetting;
      // 0970: new org/rusherhack/core/setting/BooleanSetting
      // 0973: aload 0
      // 0974: dup
      // 0975: pop2
      // 0976: dup
      // 0977: sipush 10508
      // 097a: ldc2_w 8527024799119070302
      // 097d: lload 1
      // 097e: lxor
      // 097f: pop2
      // 0980: pop
      // 0981: ldc_w "PitchCheck"
      // 0984: ldc2_w 6963363779214290869
      // 0987: lload 1
      // 0988: pop2
      // 0989: pop2
      // 098a: checkcast java/lang/String
      // 098d: sipush 14938
      // 0990: ldc2_w 4242328164864313177
      // 0993: lload 1
      // 0994: lxor
      // 0995: pop2
      // 0996: pop
      // 0997: ldc_w "Only boost while looking down"
      // 099a: ldc2_w 6957573684838416305
      // 099d: lload 1
      // 099e: pop2
      // 099f: pop2
      // 09a0: checkcast java/lang/String
      // 09a3: bipush 4
      // 09a4: bipush 5
      // 09a5: ixor
      // 09a6: dup
      // 09a7: dup
      // 09a8: pop2
      // 09a9: ldc2_w 6961786039265795164
      // 09ac: lload 1
      // 09ad: pop2
      // 09ae: pop2
      // 09af: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 09b2: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 09b5: aload 0
      // 09b6: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_C7F15E;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_C7F15E.lambda$new$7 ()Z, ()Z ]
      // 09bb: ldc2_w 6988921063194085218
      // 09be: lload 1
      // 09bf: pop2
      // 09c0: pop2
      // 09c1: checkcast java/util/function/BooleanSupplier
      // 09c4: invokevirtual org/rusherhack/core/setting/BooleanSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/BooleanSetting;
      // 09c7: putfield org/rusherhack/client/impl/Module_C7F15E.ʊ Lorg/rusherhack/core/setting/BooleanSetting;
      // 09ca: new org/rusherhack/core/setting/BooleanSetting
      // 09cd: aload 0
      // 09ce: dup
      // 09cf: pop2
      // 09d0: dup
      // 09d1: sipush 23490
      // 09d4: ldc2_w 8032486736641631929
      // 09d7: lload 1
      // 09d8: lxor
      // 09d9: pop2
      // 09da: pop
      // 09db: ldc_w "UseForward"
      // 09de: ldc2_w 6963363779214290869
      // 09e1: lload 1
      // 09e2: pop2
      // 09e3: pop2
      // 09e4: checkcast java/lang/String
      // 09e7: sipush 3217
      // 09ea: ldc2_w 1296336740693406165
      // 09ed: lload 1
      // 09ee: lxor
      // 09ef: pop2
      // 09f0: pop
      // 09f1: ldc_w "Boost while holding forward"
      // 09f4: ldc2_w 6957573684838416305
      // 09f7: lload 1
      // 09f8: pop2
      // 09f9: pop2
      // 09fa: checkcast java/lang/String
      // 09fd: bipush 3
      // 09fe: bipush 1
      // 09ff: ishr
      // 0a00: dup
      // 0a01: dup
      // 0a02: pop2
      // 0a03: ldc2_w 6961786039265795164
      // 0a06: lload 1
      // 0a07: pop2
      // 0a08: pop2
      // 0a09: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0a0c: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0a0f: aload 0
      // 0a10: dup_x1
      // 0a11: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_C7F15E;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_C7F15E.lambda$new$8 ()Z, ()Z ]
      // 0a16: ldc2_w 6988921063194085218
      // 0a19: lload 1
      // 0a1a: pop2
      // 0a1b: pop2
      // 0a1c: checkcast java/util/function/BooleanSupplier
      // 0a1f: invokevirtual org/rusherhack/core/setting/BooleanSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/BooleanSetting;
      // 0a22: putfield org/rusherhack/client/impl/Module_C7F15E.ʱ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0a25: new org/rusherhack/core/setting/BooleanSetting
      // 0a28: aload 0
      // 0a29: dup_x1
      // 0a2a: dup_x1
      // 0a2b: dup
      // 0a2c: pop2
      // 0a2d: dup
      // 0a2e: sipush 6747
      // 0a31: ldc2_w 8405101968356665188
      // 0a34: lload 1
      // 0a35: lxor
      // 0a36: pop2
      // 0a37: pop
      // 0a38: ldc_w "UpdatedNCP"
      // 0a3b: ldc2_w 6963363779214290869
      // 0a3e: lload 1
      // 0a3f: pop2
      // 0a40: pop2
      // 0a41: checkcast java/lang/String
      // 0a44: sipush 15861
      // 0a47: ldc2_w 1175537251123839151
      // 0a4a: lload 1
      // 0a4b: lxor
      // 0a4c: pop2
      // 0a4d: pop
      // 0a4e: ldc_w "Increase speed after a rubberband"
      // 0a51: ldc2_w 6957573684838416305
      // 0a54: lload 1
      // 0a55: pop2
      // 0a56: pop2
      // 0a57: checkcast java/lang/String
      // 0a5a: bipush 3
      // 0a5b: bipush 2
      // 0a5c: ishr
      // 0a5d: bipush 1
      // 0a5e: dup
      // 0a5f: pop2
      // 0a60: ldc2_w 6961786039265795164
      // 0a63: lload 1
      // 0a64: pop2
      // 0a65: pop2
      // 0a66: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0a69: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0a6c: putfield org/rusherhack/client/impl/Module_C7F15E.հ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0a6f: new org/rusherhack/client/api/setting/BindSetting
      // 0a72: aload 0
      // 0a73: dup_x2
      // 0a74: dup
      // 0a75: pop2
      // 0a76: dup
      // 0a77: sipush 31175
      // 0a7a: ldc2_w 4828312153980044539
      // 0a7d: lload 1
      // 0a7e: lxor
      // 0a7f: pop2
      // 0a80: pop
      // 0a81: ldc_w "Pause"
      // 0a84: ldc2_w 6963363779214290869
      // 0a87: lload 1
      // 0a88: pop2
      // 0a89: pop2
      // 0a8a: checkcast java/lang/String
      // 0a8d: ldc2_w 6954584508033440704
      // 0a90: lload 1
      // 0a91: pop2
      // 0a92: pop2
      // 0a93: getstatic org/rusherhack/core/bind/key/NullKey.INSTANCE Lorg/rusherhack/core/bind/key/NullKey;
      // 0a96: invokespecial org/rusherhack/client/api/setting/BindSetting.<init> (Ljava/lang/String;Lorg/rusherhack/core/bind/key/IKey;)V
      // 0a99: putfield org/rusherhack/client/impl/Module_C7F15E.ю Lorg/rusherhack/client/api/setting/BindSetting;
      // 0a9c: new org/rusherhack/core/setting/NullSetting
      // 0a9f: aload 0
      // 0aa0: dup
      // 0aa1: pop2
      // 0aa2: dup
      // 0aa3: sipush 9254
      // 0aa6: ldc2_w 8406943275459172610
      // 0aa9: lload 1
      // 0aaa: lxor
      // 0aab: pop2
      // 0aac: pop
      // 0aad: ldc_w "Packet Settings"
      // 0ab0: ldc2_w 6957573684838416305
      // 0ab3: lload 1
      // 0ab4: pop2
      // 0ab5: pop2
      // 0ab6: checkcast java/lang/String
      // 0ab9: invokespecial org/rusherhack/core/setting/NullSetting.<init> (Ljava/lang/String;)V
      // 0abc: aload 0
      // 0abd: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_C7F15E;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_C7F15E.lambda$new$9 ()Z, ()Z ]
      // 0ac2: ldc2_w 6955581827935692261
      // 0ac5: lload 1
      // 0ac6: pop2
      // 0ac7: pop2
      // 0ac8: checkcast java/util/function/BooleanSupplier
      // 0acb: invokevirtual org/rusherhack/core/setting/NullSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/NullSetting;
      // 0ace: putfield org/rusherhack/client/impl/Module_C7F15E.ʂ Lorg/rusherhack/core/setting/NullSetting;
      // 0ad1: aload 0
      // 0ad2: dup
      // 0ad3: dup_x1
      // 0ad4: new org/rusherhack/core/setting/NumberSetting
      // 0ad7: aload 0
      // 0ad8: dup_x1
      // 0ad9: dup
      // 0ada: pop2
      // 0adb: dup
      // 0adc: sipush 24432
      // 0adf: ldc2_w 3791199030833357327
      // 0ae2: lload 1
      // 0ae3: lxor
      // 0ae4: pop2
      // 0ae5: pop
      // 0ae6: ldc_w "Speed"
      // 0ae9: ldc2_w 6963363779214290869
      // 0aec: lload 1
      // 0aed: pop2
      // 0aee: pop2
      // 0aef: checkcast java/lang/String
      // 0af2: dconst_1
      // 0af3: ldc2_w 6986841186240510940
      // 0af6: lload 1
      // 0af7: pop2
      // 0af8: pop2
      // 0af9: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0afc: ldc2_w 0.1
      // 0aff: ldc2_w 6986841186240510940
      // 0b02: lload 1
      // 0b03: pop2
      // 0b04: pop2
      // 0b05: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0b08: ldc2_w 10.0
      // 0b0b: ldc2_w 6986841186240510940
      // 0b0e: lload 1
      // 0b0f: pop2
      // 0b10: pop2
      // 0b11: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 0b14: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 0b17: ldc2_w 0.1
      // 0b1a: ldc2_w 6984478429215171350
      // 0b1d: lload 1
      // 0b1e: pop2
      // 0b1f: pop2
      // 0b20: invokevirtual org/rusherhack/core/setting/NumberSetting.incremental (D)Lorg/rusherhack/core/setting/NumberSetting;
      // 0b23: putfield org/rusherhack/client/impl/Module_C7F15E.ȩ Lorg/rusherhack/core/setting/NumberSetting;
      // 0b26: new org/rusherhack/core/setting/BooleanSetting
      // 0b29: aload 0
      // 0b2a: dup_x2
      // 0b2b: dup
      // 0b2c: pop2
      // 0b2d: dup
      // 0b2e: sipush 25943
      // 0b31: ldc2_w 5527367215757400103
      // 0b34: lload 1
      // 0b35: lxor
      // 0b36: pop2
      // 0b37: pop
      // 0b38: ldc_w "OnGround"
      // 0b3b: ldc2_w 6957573684838416305
      // 0b3e: lload 1
      // 0b3f: pop2
      // 0b40: pop2
      // 0b41: checkcast java/lang/String
      // 0b44: bipush 4
      // 0b45: bipush 5
      // 0b46: ixor
      // 0b47: dup
      // 0b48: dup
      // 0b49: pop2
      // 0b4a: ldc2_w 6961786039265795164
      // 0b4d: lload 1
      // 0b4e: pop2
      // 0b4f: pop2
      // 0b50: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0b53: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0b56: putfield org/rusherhack/client/impl/Module_C7F15E.Ȁ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0b59: new org/rusherhack/core/setting/BooleanSetting
      // 0b5c: aload 0
      // 0b5d: dup
      // 0b5e: pop2
      // 0b5f: dup
      // 0b60: sipush 18530
      // 0b63: ldc2_w 3467258102813505013
      // 0b66: lload 1
      // 0b67: lxor
      // 0b68: pop2
      // 0b69: pop
      // 0b6a: ldc_w "AutoRestart"
      // 0b6d: ldc2_w 6963363779214290869
      // 0b70: lload 1
      // 0b71: pop2
      // 0b72: pop2
      // 0b73: checkcast java/lang/String
      // 0b76: bipush 5
      // 0b77: bipush 3
      // 0b78: ishr
      // 0b79: bipush 1
      // 0b7a: dup
      // 0b7b: pop2
      // 0b7c: ldc2_w 6961786039265795164
      // 0b7f: lload 1
      // 0b80: pop2
      // 0b81: pop2
      // 0b82: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0b85: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0b88: putfield org/rusherhack/client/impl/Module_C7F15E.Ҵ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0b8b: new org/rusherhack/core/setting/BooleanSetting
      // 0b8e: aload 0
      // 0b8f: dup
      // 0b90: pop2
      // 0b91: dup
      // 0b92: sipush 9034
      // 0b95: ldc2_w 8668363064217460322
      // 0b98: lload 1
      // 0b99: lxor
      // 0b9a: pop2
      // 0b9b: pop
      // 0b9c: ldc_w "AntiAFK"
      // 0b9f: ldc2_w 6957573684838416305
      // 0ba2: lload 1
      // 0ba3: pop2
      // 0ba4: pop2
      // 0ba5: checkcast java/lang/String
      // 0ba8: bipush 3
      // 0ba9: bipush 4
      // 0baa: iand
      // 0bab: bipush 1
      // 0bac: dup
      // 0bad: pop2
      // 0bae: ldc2_w 6961786039265795164
      // 0bb1: lload 1
      // 0bb2: pop2
      // 0bb3: pop2
      // 0bb4: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0bb7: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0bba: putfield org/rusherhack/client/impl/Module_C7F15E.С Lorg/rusherhack/core/setting/BooleanSetting;
      // 0bbd: new org/rusherhack/core/setting/NullSetting
      // 0bc0: aload 0
      // 0bc1: dup
      // 0bc2: pop2
      // 0bc3: dup
      // 0bc4: sipush 9947
      // 0bc7: ldc2_w 3761799346778004433
      // 0bca: lload 1
      // 0bcb: lxor
      // 0bcc: pop2
      // 0bcd: pop
      // 0bce: ldc_w "PitchPilot Settings"
      // 0bd1: ldc2_w 6963363779214290869
      // 0bd4: lload 1
      // 0bd5: pop2
      // 0bd6: pop2
      // 0bd7: checkcast java/lang/String
      // 0bda: invokespecial org/rusherhack/core/setting/NullSetting.<init> (Ljava/lang/String;)V
      // 0bdd: aload 0
      // 0bde: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_C7F15E;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_C7F15E.lambda$new$10 ()Z, ()Z ]
      // 0be3: ldc2_w 6955581827935692261
      // 0be6: lload 1
      // 0be7: pop2
      // 0be8: pop2
      // 0be9: checkcast java/util/function/BooleanSupplier
      // 0bec: invokevirtual org/rusherhack/core/setting/NullSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/NullSetting;
      // 0bef: putfield org/rusherhack/client/impl/Module_C7F15E.È Lorg/rusherhack/core/setting/NullSetting;
      // 0bf2: aload 0
      // 0bf3: dup
      // 0bf4: dup2
      // 0bf5: dup2
      // 0bf6: dup2
      // 0bf7: new org/rusherhack/core/setting/NumberSetting
      // 0bfa: aload 0
      // 0bfb: dup_x1
      // 0bfc: dup
      // 0bfd: pop2
      // 0bfe: dup
      // 0bff: sipush 2571
      // 0c02: ldc2_w 4516831202554902372
      // 0c05: lload 1
      // 0c06: lxor
      // 0c07: pop2
      // 0c08: pop
      // 0c09: ldc_w "ClimbPitch"
      // 0c0c: ldc2_w 6957573684838416305
      // 0c0f: lload 1
      // 0c10: pop2
      // 0c11: pop2
      // 0c12: checkcast java/lang/String
      // 0c15: sipush 31172
      // 0c18: ldc2_w 8883468734352786597
      // 0c1b: lload 1
      // 0c1c: lxor
      // 0c1d: pop2
      // 0c1e: pop
      // 0c1f: ldc_w "Pitch to hold when converting speed into height"
      // 0c22: ldc2_w 6963363779214290869
      // 0c25: lload 1
      // 0c26: pop2
      // 0c27: pop2
      // 0c28: checkcast java/lang/String
      // 0c2b: ldc_w -40.0
      // 0c2e: ldc2_w 6959546504036682971
      // 0c31: lload 1
      // 0c32: pop2
      // 0c33: pop2
      // 0c34: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0c37: ldc_w -60.0
      // 0c3a: ldc2_w 6959546504036682971
      // 0c3d: lload 1
      // 0c3e: pop2
      // 0c3f: pop2
      // 0c40: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0c43: ldc_w -35.0
      // 0c46: ldc2_w 6959546504036682971
      // 0c49: lload 1
      // 0c4a: pop2
      // 0c4b: pop2
      // 0c4c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0c4f: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 0c52: dconst_1
      // 0c53: ldc2_w 6984478429215171350
      // 0c56: lload 1
      // 0c57: pop2
      // 0c58: pop2
      // 0c59: invokevirtual org/rusherhack/core/setting/NumberSetting.incremental (D)Lorg/rusherhack/core/setting/NumberSetting;
      // 0c5c: putfield org/rusherhack/client/impl/Module_C7F15E.v Lorg/rusherhack/core/setting/NumberSetting;
      // 0c5f: new org/rusherhack/core/setting/NumberSetting
      // 0c62: aload 0
      // 0c63: dup_x2
      // 0c64: dup
      // 0c65: pop2
      // 0c66: dup
      // 0c67: sipush 26502
      // 0c6a: ldc2_w 5299599506793175774
      // 0c6d: lload 1
      // 0c6e: lxor
      // 0c6f: pop2
      // 0c70: pop
      // 0c71: ldc_w "DivePitch"
      // 0c74: ldc2_w 6957573684838416305
      // 0c77: lload 1
      // 0c78: pop2
      // 0c79: pop2
      // 0c7a: checkcast java/lang/String
      // 0c7d: sipush 7618
      // 0c80: ldc2_w 3679355347256271015
      // 0c83: lload 1
      // 0c84: lxor
      // 0c85: pop2
      // 0c86: pop
      // 0c87: ldc_w "Pitch to hold when building speed"
      // 0c8a: ldc2_w 6963363779214290869
      // 0c8d: lload 1
      // 0c8e: pop2
      // 0c8f: pop2
      // 0c90: checkcast java/lang/String
      // 0c93: ldc_w 40.0
      // 0c96: ldc2_w 6959546504036682971
      // 0c99: lload 1
      // 0c9a: pop2
      // 0c9b: pop2
      // 0c9c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0c9f: ldc_w 25.0
      // 0ca2: ldc2_w 6959546504036682971
      // 0ca5: lload 1
      // 0ca6: pop2
      // 0ca7: pop2
      // 0ca8: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0cab: ldc_w 40.0
      // 0cae: ldc2_w 6959546504036682971
      // 0cb1: lload 1
      // 0cb2: pop2
      // 0cb3: pop2
      // 0cb4: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0cb7: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 0cba: dconst_1
      // 0cbb: ldc2_w 6984478429215171350
      // 0cbe: lload 1
      // 0cbf: pop2
      // 0cc0: pop2
      // 0cc1: invokevirtual org/rusherhack/core/setting/NumberSetting.incremental (D)Lorg/rusherhack/core/setting/NumberSetting;
      // 0cc4: putfield org/rusherhack/client/impl/Module_C7F15E.Ӿ Lorg/rusherhack/core/setting/NumberSetting;
      // 0cc7: new org/rusherhack/core/setting/NumberSetting
      // 0cca: aload 0
      // 0ccb: dup
      // 0ccc: pop2
      // 0ccd: dup
      // 0cce: sipush 1390
      // 0cd1: ldc2_w 450364507794077773
      // 0cd4: lload 1
      // 0cd5: lxor
      // 0cd6: pop2
      // 0cd7: pop
      // 0cd8: ldc_w "ClimbTicks"
      // 0cdb: ldc2_w 6957573684838416305
      // 0cde: lload 1
      // 0cdf: pop2
      // 0ce0: pop2
      // 0ce1: checkcast java/lang/String
      // 0ce4: sipush 31115
      // 0ce7: ldc2_w 5934591336206697636
      // 0cea: lload 1
      // 0ceb: lxor
      // 0cec: pop2
      // 0ced: pop
      // 0cee: ldc_w "Ticks to climb before diving"
      // 0cf1: ldc2_w 6963363779214290869
      // 0cf4: lload 1
      // 0cf5: pop2
      // 0cf6: pop2
      // 0cf7: checkcast java/lang/String
      // 0cfa: sipush 29708
      // 0cfd: ldc2_w 5861546142663300975
      // 0d00: lload 1
      // 0d01: lxor
      // 0d02: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d07: bipush 1
      // 0d08: dup
      // 0d09: pop2
      // 0d0a: ldc2_w 6957530399243625193
      // 0d0d: lload 1
      // 0d0e: pop2
      // 0d0f: pop2
      // 0d10: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d13: sipush 5160
      // 0d16: ldc2_w 6285713846486120285
      // 0d19: lload 1
      // 0d1a: lxor
      // 0d1b: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d20: bipush 1
      // 0d21: dup
      // 0d22: pop2
      // 0d23: ldc2_w 6957530399243625193
      // 0d26: lload 1
      // 0d27: pop2
      // 0d28: pop2
      // 0d29: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d2c: sipush 20747
      // 0d2f: ldc2_w 4969693205255123573
      // 0d32: lload 1
      // 0d33: lxor
      // 0d34: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d39: bipush 1
      // 0d3a: dup
      // 0d3b: pop2
      // 0d3c: ldc2_w 6957530399243625193
      // 0d3f: lload 1
      // 0d40: pop2
      // 0d41: pop2
      // 0d42: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d45: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 0d48: putfield org/rusherhack/client/impl/Module_C7F15E.ӑ Lorg/rusherhack/core/setting/NumberSetting;
      // 0d4b: new org/rusherhack/core/setting/NumberSetting
      // 0d4e: aload 0
      // 0d4f: dup
      // 0d50: pop2
      // 0d51: dup
      // 0d52: sipush 28610
      // 0d55: ldc2_w 1425485628972896999
      // 0d58: lload 1
      // 0d59: lxor
      // 0d5a: pop2
      // 0d5b: pop
      // 0d5c: ldc_w "DiveTicks"
      // 0d5f: ldc2_w 6957573684838416305
      // 0d62: lload 1
      // 0d63: pop2
      // 0d64: pop2
      // 0d65: checkcast java/lang/String
      // 0d68: sipush 30544
      // 0d6b: ldc2_w 8973014328347069005
      // 0d6e: lload 1
      // 0d6f: lxor
      // 0d70: pop2
      // 0d71: pop
      // 0d72: ldc_w "Ticks to dive before climbing"
      // 0d75: ldc2_w 6963363779214290869
      // 0d78: lload 1
      // 0d79: pop2
      // 0d7a: pop2
      // 0d7b: checkcast java/lang/String
      // 0d7e: sipush 14687
      // 0d81: ldc2_w 329549550545869353
      // 0d84: lload 1
      // 0d85: lxor
      // 0d86: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8b: bipush 1
      // 0d8c: dup
      // 0d8d: pop2
      // 0d8e: ldc2_w 6957530399243625193
      // 0d91: lload 1
      // 0d92: pop2
      // 0d93: pop2
      // 0d94: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d97: sipush 5160
      // 0d9a: ldc2_w 6285713846486120285
      // 0d9d: lload 1
      // 0d9e: lxor
      // 0d9f: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da4: bipush 1
      // 0da5: dup
      // 0da6: pop2
      // 0da7: ldc2_w 6957530399243625193
      // 0daa: lload 1
      // 0dab: pop2
      // 0dac: pop2
      // 0dad: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0db0: sipush 20747
      // 0db3: ldc2_w 4969693205255123573
      // 0db6: lload 1
      // 0db7: lxor
      // 0db8: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dbd: bipush 1
      // 0dbe: dup
      // 0dbf: pop2
      // 0dc0: ldc2_w 6957530399243625193
      // 0dc3: lload 1
      // 0dc4: pop2
      // 0dc5: pop2
      // 0dc6: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0dc9: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 0dcc: putfield org/rusherhack/client/impl/Module_C7F15E.Ռ Lorg/rusherhack/core/setting/NumberSetting;
      // 0dcf: new org/rusherhack/core/setting/NumberSetting
      // 0dd2: aload 0
      // 0dd3: dup
      // 0dd4: pop2
      // 0dd5: dup
      // 0dd6: sipush 15212
      // 0dd9: ldc2_w 5084185669942986287
      // 0ddc: lload 1
      // 0ddd: lxor
      // 0dde: pop2
      // 0ddf: pop
      // 0de0: ldc_w "Step"
      // 0de3: ldc2_w 6957573684838416305
      // 0de6: lload 1
      // 0de7: pop2
      // 0de8: pop2
      // 0de9: checkcast java/lang/String
      // 0dec: sipush 21085
      // 0def: ldc2_w 5464108542241091397
      // 0df2: lload 1
      // 0df3: lxor
      // 0df4: pop2
      // 0df5: pop
      // 0df6: ldc_w "Maximum pitch adjustment per tick"
      // 0df9: ldc2_w 6963363779214290869
      // 0dfc: lload 1
      // 0dfd: pop2
      // 0dfe: pop2
      // 0dff: checkcast java/lang/String
      // 0e02: ldc_w 10.0
      // 0e05: ldc2_w 6959546504036682971
      // 0e08: lload 1
      // 0e09: pop2
      // 0e0a: pop2
      // 0e0b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0e0e: ldc_w 0.1
      // 0e11: ldc2_w 6959546504036682971
      // 0e14: lload 1
      // 0e15: pop2
      // 0e16: pop2
      // 0e17: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0e1a: ldc_w 20.0
      // 0e1d: ldc2_w 6959546504036682971
      // 0e20: lload 1
      // 0e21: pop2
      // 0e22: pop2
      // 0e23: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0e26: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 0e29: ldc2_w 0.10000000149011612
      // 0e2c: ldc2_w 6984478429215171350
      // 0e2f: lload 1
      // 0e30: pop2
      // 0e31: pop2
      // 0e32: invokevirtual org/rusherhack/core/setting/NumberSetting.incremental (D)Lorg/rusherhack/core/setting/NumberSetting;
      // 0e35: putfield org/rusherhack/client/impl/Module_C7F15E.Ʈ Lorg/rusherhack/core/setting/NumberSetting;
      // 0e38: new org/rusherhack/core/setting/BooleanSetting
      // 0e3b: aload 0
      // 0e3c: dup
      // 0e3d: pop2
      // 0e3e: dup
      // 0e3f: sipush 16518
      // 0e42: ldc2_w 8961563657311239578
      // 0e45: lload 1
      // 0e46: lxor
      // 0e47: pop2
      // 0e48: pop
      // 0e49: ldc_w "Fireworks"
      // 0e4c: ldc2_w 6957573684838416305
      // 0e4f: lload 1
      // 0e50: pop2
      // 0e51: pop2
      // 0e52: checkcast java/lang/String
      // 0e55: sipush 5406
      // 0e58: ldc2_w 9071594706728609892
      // 0e5b: lload 1
      // 0e5c: lxor
      // 0e5d: pop2
      // 0e5e: pop
      // 0e5f: ldc_w "Use firework rockets when PitchPilot is below altitude"
      // 0e62: ldc2_w 6963363779214290869
      // 0e65: lload 1
      // 0e66: pop2
      // 0e67: pop2
      // 0e68: checkcast java/lang/String
      // 0e6b: bipush 2
      // 0e6c: bipush 5
      // 0e6d: iand
      // 0e6e: bipush 1
      // 0e6f: dup
      // 0e70: pop2
      // 0e71: ldc2_w 6961786039265795164
      // 0e74: lload 1
      // 0e75: pop2
      // 0e76: pop2
      // 0e77: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0e7a: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0e7d: putfield org/rusherhack/client/impl/Module_C7F15E.Ћ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0e80: new org/rusherhack/core/setting/NumberSetting
      // 0e83: aload 0
      // 0e84: dup
      // 0e85: pop2
      // 0e86: dup
      // 0e87: sipush 18318
      // 0e8a: ldc2_w 371989410101607080
      // 0e8d: lload 1
      // 0e8e: lxor
      // 0e8f: pop2
      // 0e90: pop
      // 0e91: ldc_w "Altitude"
      // 0e94: ldc2_w 6957573684838416305
      // 0e97: lload 1
      // 0e98: pop2
      // 0e99: pop2
      // 0e9a: checkcast java/lang/String
      // 0e9d: sipush 29610
      // 0ea0: ldc2_w 3308232890395430625
      // 0ea3: lload 1
      // 0ea4: lxor
      // 0ea5: pop2
      // 0ea6: pop
      // 0ea7: ldc_w "The altitude PitchPilot will use fireworks to reach"
      // 0eaa: ldc2_w 6963363779214290869
      // 0ead: lload 1
      // 0eae: pop2
      // 0eaf: pop2
      // 0eb0: checkcast java/lang/String
      // 0eb3: sipush 13994
      // 0eb6: ldc2_w 4823652346378819010
      // 0eb9: lload 1
      // 0eba: lxor
      // 0ebb: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec0: bipush 1
      // 0ec1: dup
      // 0ec2: pop2
      // 0ec3: ldc2_w 6957530399243625193
      // 0ec6: lload 1
      // 0ec7: pop2
      // 0ec8: pop2
      // 0ec9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ecc: sipush 12985
      // 0ecf: ldc2_w 4008684354200146393
      // 0ed2: lload 1
      // 0ed3: lxor
      // 0ed4: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed9: bipush 1
      // 0eda: dup
      // 0edb: pop2
      // 0edc: ldc2_w 6957530399243625193
      // 0edf: lload 1
      // 0ee0: pop2
      // 0ee1: pop2
      // 0ee2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ee5: sipush 17074
      // 0ee8: ldc2_w 857028246216073686
      // 0eeb: lload 1
      // 0eec: lxor
      // 0eed: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef2: bipush 1
      // 0ef3: dup
      // 0ef4: pop2
      // 0ef5: ldc2_w 6957530399243625193
      // 0ef8: lload 1
      // 0ef9: pop2
      // 0efa: pop2
      // 0efb: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0efe: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 0f01: putfield org/rusherhack/client/impl/Module_C7F15E.է Lorg/rusherhack/core/setting/NumberSetting;
      // 0f04: new org/rusherhack/core/setting/BooleanSetting
      // 0f07: aload 0
      // 0f08: dup
      // 0f09: pop2
      // 0f0a: dup
      // 0f0b: sipush 15249
      // 0f0e: ldc2_w 9219104500890126044
      // 0f11: lload 1
      // 0f12: lxor
      // 0f13: pop2
      // 0f14: pop
      // 0f15: ldc_w "Inventory"
      // 0f18: ldc2_w 6957573684838416305
      // 0f1b: lload 1
      // 0f1c: pop2
      // 0f1d: pop2
      // 0f1e: checkcast java/lang/String
      // 0f21: sipush 20620
      // 0f24: ldc2_w 2794951399940959693
      // 0f27: lload 1
      // 0f28: lxor
      // 0f29: pop2
      // 0f2a: pop
      // 0f2b: ldc_w "Pulls fireworks from the inventory instead of just hotbar"
      // 0f2e: ldc2_w 6963363779214290869
      // 0f31: lload 1
      // 0f32: pop2
      // 0f33: pop2
      // 0f34: checkcast java/lang/String
      // 0f37: bipush 2
      // 0f38: bipush 3
      // 0f39: ixor
      // 0f3a: dup
      // 0f3b: dup
      // 0f3c: pop2
      // 0f3d: ldc2_w 6961786039265795164
      // 0f40: lload 1
      // 0f41: pop2
      // 0f42: pop2
      // 0f43: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0f46: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0f49: putfield org/rusherhack/client/impl/Module_C7F15E.ι Lorg/rusherhack/core/setting/BooleanSetting;
      // 0f4c: new org/rusherhack/core/setting/NumberSetting
      // 0f4f: aload 0
      // 0f50: dup
      // 0f51: pop2
      // 0f52: dup
      // 0f53: sipush 24339
      // 0f56: ldc2_w 1959275002134766108
      // 0f59: lload 1
      // 0f5a: lxor
      // 0f5b: pop2
      // 0f5c: pop
      // 0f5d: ldc_w "Pitch"
      // 0f60: ldc2_w 6957573684838416305
      // 0f63: lload 1
      // 0f64: pop2
      // 0f65: pop2
      // 0f66: checkcast java/lang/String
      // 0f69: sipush 8252
      // 0f6c: ldc2_w 1770988760254962950
      // 0f6f: lload 1
      // 0f70: lxor
      // 0f71: pop2
      // 0f72: pop
      // 0f73: ldc_w "Pitch to hold while a firework rocket is gaining altitude"
      // 0f76: ldc2_w 6963363779214290869
      // 0f79: lload 1
      // 0f7a: pop2
      // 0f7b: pop2
      // 0f7c: checkcast java/lang/String
      // 0f7f: ldc_w -40.0
      // 0f82: ldc2_w 6959546504036682971
      // 0f85: lload 1
      // 0f86: pop2
      // 0f87: pop2
      // 0f88: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0f8b: ldc_w -90.0
      // 0f8e: ldc2_w 6959546504036682971
      // 0f91: lload 1
      // 0f92: pop2
      // 0f93: pop2
      // 0f94: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0f97: fconst_0
      // 0f98: ldc2_w 6959546504036682971
      // 0f9b: lload 1
      // 0f9c: pop2
      // 0f9d: pop2
      // 0f9e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0fa1: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 0fa4: dconst_1
      // 0fa5: ldc2_w 6984478429215171350
      // 0fa8: lload 1
      // 0fa9: pop2
      // 0faa: pop2
      // 0fab: invokevirtual org/rusherhack/core/setting/NumberSetting.incremental (D)Lorg/rusherhack/core/setting/NumberSetting;
      // 0fae: putfield org/rusherhack/client/impl/Module_C7F15E.Ԋ Lorg/rusherhack/core/setting/NumberSetting;
      // 0fb1: new org/rusherhack/core/setting/NullSetting
      // 0fb4: aload 0
      // 0fb5: dup
      // 0fb6: pop2
      // 0fb7: dup
      // 0fb8: sipush 8209
      // 0fbb: ldc2_w 3484528682478755095
      // 0fbe: lload 1
      // 0fbf: lxor
      // 0fc0: pop2
      // 0fc1: pop
      // 0fc2: ldc_w "Bounce Settings"
      // 0fc5: ldc2_w 6957573684838416305
      // 0fc8: lload 1
      // 0fc9: pop2
      // 0fca: pop2
      // 0fcb: checkcast java/lang/String
      // 0fce: invokespecial org/rusherhack/core/setting/NullSetting.<init> (Ljava/lang/String;)V
      // 0fd1: aload 0
      // 0fd2: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_C7F15E;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_C7F15E.lambda$new$11 ()Z, ()Z ]
      // 0fd7: ldc2_w 6955581827935692261
      // 0fda: lload 1
      // 0fdb: pop2
      // 0fdc: pop2
      // 0fdd: checkcast java/util/function/BooleanSupplier
      // 0fe0: invokevirtual org/rusherhack/core/setting/NullSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/NullSetting;
      // 0fe3: putfield org/rusherhack/client/impl/Module_C7F15E.ɜ Lorg/rusherhack/core/setting/NullSetting;
      // 0fe6: aload 0
      // 0fe7: dup
      // 0fe8: dup_x1
      // 0fe9: dup2
      // 0fea: dup2
      // 0feb: new org/rusherhack/core/setting/BooleanSetting
      // 0fee: aload 0
      // 0fef: dup_x1
      // 0ff0: dup
      // 0ff1: pop2
      // 0ff2: dup
      // 0ff3: sipush 15466
      // 0ff6: ldc2_w 2422017072658006347
      // 0ff9: lload 1
      // 0ffa: lxor
      // 0ffb: pop2
      // 0ffc: pop
      // 0ffd: ldc_w "PitchSpoof"
      // 1000: ldc2_w 6963363779214290869
      // 1003: lload 1
      // 1004: pop2
      // 1005: pop2
      // 1006: checkcast java/lang/String
      // 1009: sipush 21357
      // 100c: ldc2_w 2923898578924645984
      // 100f: lload 1
      // 1010: lxor
      // 1011: pop2
      // 1012: pop
      // 1013: ldc_w "Fake your pitch while flying"
      // 1016: ldc2_w 6957573684838416305
      // 1019: lload 1
      // 101a: pop2
      // 101b: pop2
      // 101c: checkcast java/lang/String
      // 101f: bipush 3
      // 1020: bipush 1
      // 1021: ishr
      // 1022: dup
      // 1023: dup
      // 1024: pop2
      // 1025: ldc2_w 6961786039265795164
      // 1028: lload 1
      // 1029: pop2
      // 102a: pop2
      // 102b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 102e: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 1031: putfield org/rusherhack/client/impl/Module_C7F15E.ʪ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1034: new org/rusherhack/core/setting/NumberSetting
      // 1037: aload 0
      // 1038: dup_x2
      // 1039: dup
      // 103a: pop2
      // 103b: dup
      // 103c: sipush 22036
      // 103f: ldc2_w 1760592982017977178
      // 1042: lload 1
      // 1043: lxor
      // 1044: pop2
      // 1045: pop
      // 1046: ldc_w "Pitch"
      // 1049: ldc2_w 6963363779214290869
      // 104c: lload 1
      // 104d: pop2
      // 104e: pop2
      // 104f: checkcast java/lang/String
      // 1052: ldc_w 75.0
      // 1055: ldc2_w 6959546504036682971
      // 1058: lload 1
      // 1059: pop2
      // 105a: pop2
      // 105b: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 105e: fconst_0
      // 105f: ldc2_w 6959546504036682971
      // 1062: lload 1
      // 1063: pop2
      // 1064: pop2
      // 1065: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1068: ldc_w 90.0
      // 106b: ldc2_w 6959546504036682971
      // 106e: lload 1
      // 106f: pop2
      // 1070: pop2
      // 1071: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1074: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 1077: dconst_1
      // 1078: ldc2_w 6984478429215171350
      // 107b: lload 1
      // 107c: pop2
      // 107d: pop2
      // 107e: invokevirtual org/rusherhack/core/setting/NumberSetting.incremental (D)Lorg/rusherhack/core/setting/NumberSetting;
      // 1081: putfield org/rusherhack/client/impl/Module_C7F15E.Ж Lorg/rusherhack/core/setting/NumberSetting;
      // 1084: new org/rusherhack/core/setting/BooleanSetting
      // 1087: aload 0
      // 1088: dup
      // 1089: pop2
      // 108a: dup
      // 108b: sipush 11247
      // 108e: ldc2_w 3096252480214750875
      // 1091: lload 1
      // 1092: lxor
      // 1093: pop2
      // 1094: pop
      // 1095: ldc_w "Control"
      // 1098: ldc2_w 6957573684838416305
      // 109b: lload 1
      // 109c: pop2
      // 109d: pop2
      // 109e: checkcast java/lang/String
      // 10a1: sipush 25538
      // 10a4: ldc2_w 8539476111678512786
      // 10a7: lload 1
      // 10a8: lxor
      // 10a9: pop2
      // 10aa: pop
      // 10ab: ldc_w "Only activate while looking down"
      // 10ae: ldc2_w 6963363779214290869
      // 10b1: lload 1
      // 10b2: pop2
      // 10b3: pop2
      // 10b4: checkcast java/lang/String
      // 10b7: bipush 3
      // 10b8: bipush 2
      // 10b9: ishr
      // 10ba: bipush 1
      // 10bb: dup
      // 10bc: pop2
      // 10bd: ldc2_w 6961786039265795164
      // 10c0: lload 1
      // 10c1: pop2
      // 10c2: pop2
      // 10c3: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 10c6: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 10c9: putfield org/rusherhack/client/impl/Module_C7F15E.ճ Lorg/rusherhack/core/setting/BooleanSetting;
      // 10cc: new org/rusherhack/core/setting/BooleanSetting
      // 10cf: aload 0
      // 10d0: dup
      // 10d1: pop2
      // 10d2: dup
      // 10d3: sipush 5810
      // 10d6: ldc2_w 7335256635003005936
      // 10d9: lload 1
      // 10da: lxor
      // 10db: pop2
      // 10dc: pop
      // 10dd: ldc_w "YawSpoof"
      // 10e0: ldc2_w 6957573684838416305
      // 10e3: lload 1
      // 10e4: pop2
      // 10e5: pop2
      // 10e6: checkcast java/lang/String
      // 10e9: sipush 19740
      // 10ec: ldc2_w 3946874314316689461
      // 10ef: lload 1
      // 10f0: lxor
      // 10f1: pop2
      // 10f2: pop
      // 10f3: ldc_w "Fake your yaw while flying"
      // 10f6: ldc2_w 6963363779214290869
      // 10f9: lload 1
      // 10fa: pop2
      // 10fb: pop2
      // 10fc: checkcast java/lang/String
      // 10ff: bipush 2
      // 1100: bipush 5
      // 1101: iand
      // 1102: bipush 1
      // 1103: dup
      // 1104: pop2
      // 1105: ldc2_w 6961786039265795164
      // 1108: lload 1
      // 1109: pop2
      // 110a: pop2
      // 110b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 110e: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 1111: putfield org/rusherhack/client/impl/Module_C7F15E.ǩ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1114: new org/rusherhack/core/setting/NumberSetting
      // 1117: aload 0
      // 1118: dup
      // 1119: pop2
      // 111a: dup
      // 111b: sipush 27005
      // 111e: ldc2_w 7055249961519912175
      // 1121: lload 1
      // 1122: lxor
      // 1123: pop2
      // 1124: pop
      // 1125: ldc_w "Offset"
      // 1128: ldc2_w 6957573684838416305
      // 112b: lload 1
      // 112c: pop2
      // 112d: pop2
      // 112e: checkcast java/lang/String
      // 1131: fconst_0
      // 1132: ldc2_w 6959546504036682971
      // 1135: lload 1
      // 1136: pop2
      // 1137: pop2
      // 1138: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 113b: ldc_w -1.0
      // 113e: ldc2_w 6959546504036682971
      // 1141: lload 1
      // 1142: pop2
      // 1143: pop2
      // 1144: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1147: fconst_1
      // 1148: ldc2_w 6959546504036682971
      // 114b: lload 1
      // 114c: pop2
      // 114d: pop2
      // 114e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 1151: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 1154: ldc2_w 0.5
      // 1157: ldc2_w 6984478429215171350
      // 115a: lload 1
      // 115b: pop2
      // 115c: pop2
      // 115d: invokevirtual org/rusherhack/core/setting/NumberSetting.incremental (D)Lorg/rusherhack/core/setting/NumberSetting;
      // 1160: putfield org/rusherhack/client/impl/Module_C7F15E.t Lorg/rusherhack/core/setting/NumberSetting;
      // 1163: new org/rusherhack/core/setting/BooleanSetting
      // 1166: aload 0
      // 1167: dup
      // 1168: pop2
      // 1169: dup
      // 116a: sipush 18054
      // 116d: ldc2_w 1187762075749759901
      // 1170: lload 1
      // 1171: lxor
      // 1172: pop2
      // 1173: pop
      // 1174: ldc_w "Packet"
      // 1177: ldc2_w 6963363779214290869
      // 117a: lload 1
      // 117b: pop2
      // 117c: pop2
      // 117d: checkcast java/lang/String
      // 1180: sipush 18790
      // 1183: ldc2_w 9197843780658148445
      // 1186: lload 1
      // 1187: lxor
      // 1188: pop2
      // 1189: pop
      // 118a: ldc_w "Prevent durability loss"
      // 118d: ldc2_w 6957573684838416305
      // 1190: lload 1
      // 1191: pop2
      // 1192: pop2
      // 1193: checkcast java/lang/String
      // 1196: bipush 5
      // 1197: bipush 3
      // 1198: ishr
      // 1199: bipush 1
      // 119a: dup
      // 119b: pop2
      // 119c: ldc2_w 6961786039265795164
      // 119f: lload 1
      // 11a0: pop2
      // 11a1: pop2
      // 11a2: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 11a5: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 11a8: putfield org/rusherhack/client/impl/Module_C7F15E.Ƿ Lorg/rusherhack/core/setting/BooleanSetting;
      // 11ab: new org/rusherhack/core/setting/BooleanSetting
      // 11ae: aload 0
      // 11af: dup
      // 11b0: pop2
      // 11b1: dup
      // 11b2: sipush 28741
      // 11b5: ldc2_w 8772820267415768376
      // 11b8: lload 1
      // 11b9: lxor
      // 11ba: pop2
      // 11bb: pop
      // 11bc: ldc_w "Boost"
      // 11bf: ldc2_w 6963363779214290869
      // 11c2: lload 1
      // 11c3: pop2
      // 11c4: pop2
      // 11c5: checkcast java/lang/String
      // 11c8: sipush 31460
      // 11cb: ldc2_w 7470962719187830706
      // 11ce: lload 1
      // 11cf: lxor
      // 11d0: pop2
      // 11d1: pop
      // 11d2: ldc_w "Fly faster while bouncing"
      // 11d5: ldc2_w 6957573684838416305
      // 11d8: lload 1
      // 11d9: pop2
      // 11da: pop2
      // 11db: checkcast java/lang/String
      // 11de: bipush 2
      // 11df: bipush 5
      // 11e0: iand
      // 11e1: bipush 1
      // 11e2: dup
      // 11e3: pop2
      // 11e4: ldc2_w 6961786039265795164
      // 11e7: lload 1
      // 11e8: pop2
      // 11e9: pop2
      // 11ea: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 11ed: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 11f0: putfield org/rusherhack/client/impl/Module_C7F15E.Ę Lorg/rusherhack/core/setting/BooleanSetting;
      // 11f3: new org/rusherhack/core/setting/EnumSetting
      // 11f6: aload 0
      // 11f7: dup
      // 11f8: pop2
      // 11f9: dup
      // 11fa: sipush 423
      // 11fd: ldc2_w 5998022719055395989
      // 1200: lload 1
      // 1201: lxor
      // 1202: pop2
      // 1203: pop
      // 1204: ldc_w "Mode"
      // 1207: ldc2_w 6963363779214290869
      // 120a: lload 1
      // 120b: pop2
      // 120c: pop2
      // 120d: checkcast java/lang/String
      // 1210: ldc2_w 6989132370871155025
      // 1213: lload 1
      // 1214: pop2
      // 1215: pop2
      // 1216: getstatic org/rusherhack/client/impl/Enum_9831DC.MULTIPLIER Lorg/rusherhack/client/impl/Enum_9831DC;
      // 1219: invokespecial org/rusherhack/core/setting/EnumSetting.<init> (Ljava/lang/String;Ljava/lang/Enum;)V
      // 121c: putfield org/rusherhack/client/impl/Module_C7F15E.շ Lorg/rusherhack/core/setting/EnumSetting;
      // 121f: new org/rusherhack/core/setting/NumberSetting
      // 1222: aload 0
      // 1223: dup
      // 1224: pop2
      // 1225: dup
      // 1226: sipush 13554
      // 1229: ldc2_w 2372691401176402276
      // 122c: lload 1
      // 122d: lxor
      // 122e: pop2
      // 122f: pop
      // 1230: ldc_w "Speed"
      // 1233: ldc2_w 6957573684838416305
      // 1236: lload 1
      // 1237: pop2
      // 1238: pop2
      // 1239: checkcast java/lang/String
      // 123c: ldc2_w 0.5
      // 123f: ldc2_w 6986841186240510940
      // 1242: lload 1
      // 1243: pop2
      // 1244: pop2
      // 1245: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1248: ldc2_w 0.1
      // 124b: ldc2_w 6986841186240510940
      // 124e: lload 1
      // 124f: pop2
      // 1250: pop2
      // 1251: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1254: ldc2_w 0.5
      // 1257: ldc2_w 6986841186240510940
      // 125a: lload 1
      // 125b: pop2
      // 125c: pop2
      // 125d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1260: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 1263: aload 0
      // 1264: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_C7F15E;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_C7F15E.lambda$new$12 ()Z, ()Z ]
      // 1269: ldc2_w 6983868783922475876
      // 126c: lload 1
      // 126d: pop2
      // 126e: pop2
      // 126f: checkcast java/util/function/BooleanSupplier
      // 1272: invokevirtual org/rusherhack/core/setting/NumberSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/NumberSetting;
      // 1275: ldc2_w 0.01
      // 1278: ldc2_w 6984478429215171350
      // 127b: lload 1
      // 127c: pop2
      // 127d: pop2
      // 127e: invokevirtual org/rusherhack/core/setting/NumberSetting.incremental (D)Lorg/rusherhack/core/setting/NumberSetting;
      // 1281: putfield org/rusherhack/client/impl/Module_C7F15E.ɧ Lorg/rusherhack/core/setting/NumberSetting;
      // 1284: new org/rusherhack/core/setting/NumberSetting
      // 1287: aload 0
      // 1288: dup
      // 1289: pop2
      // 128a: dup
      // 128b: sipush 27588
      // 128e: ldc2_w 293170551008302724
      // 1291: lload 1
      // 1292: lxor
      // 1293: pop2
      // 1294: pop
      // 1295: ldc_w "SpeedLimit"
      // 1298: ldc2_w 6963363779214290869
      // 129b: lload 1
      // 129c: pop2
      // 129d: pop2
      // 129e: checkcast java/lang/String
      // 12a1: sipush 27304
      // 12a4: ldc2_w 2955531483873613785
      // 12a7: lload 1
      // 12a8: lxor
      // 12a9: pop2
      // 12aa: pop
      // 12ab: ldc_w "Max speed for Grim"
      // 12ae: ldc2_w 6957573684838416305
      // 12b1: lload 1
      // 12b2: pop2
      // 12b3: pop2
      // 12b4: checkcast java/lang/String
      // 12b7: ldc2_w 105.0
      // 12ba: ldc2_w 6986841186240510940
      // 12bd: lload 1
      // 12be: pop2
      // 12bf: pop2
      // 12c0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 12c3: ldc2_w 50.0
      // 12c6: ldc2_w 6986841186240510940
      // 12c9: lload 1
      // 12ca: pop2
      // 12cb: pop2
      // 12cc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 12cf: ldc2_w 250.0
      // 12d2: ldc2_w 6986841186240510940
      // 12d5: lload 1
      // 12d6: pop2
      // 12d7: pop2
      // 12d8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 12db: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 12de: aload 0
      // 12df: dup_x1
      // 12e0: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_C7F15E;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_C7F15E.lambda$new$13 ()Z, ()Z ]
      // 12e5: ldc2_w 6983868783922475876
      // 12e8: lload 1
      // 12e9: pop2
      // 12ea: pop2
      // 12eb: checkcast java/util/function/BooleanSupplier
      // 12ee: invokevirtual org/rusherhack/core/setting/NumberSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/NumberSetting;
      // 12f1: ldc2_w 0.1
      // 12f4: ldc2_w 6984478429215171350
      // 12f7: lload 1
      // 12f8: pop2
      // 12f9: pop2
      // 12fa: invokevirtual org/rusherhack/core/setting/NumberSetting.incremental (D)Lorg/rusherhack/core/setting/NumberSetting;
      // 12fd: putfield org/rusherhack/client/impl/Module_C7F15E.Ӌ Lorg/rusherhack/core/setting/NumberSetting;
      // 1300: aload 0
      // 1301: dup
      // 1302: dup2
      // 1303: dup2
      // 1304: dup2
      // 1305: dup2
      // 1306: dup2
      // 1307: dup2
      // 1308: new org/rusherhack/core/setting/NumberSetting
      // 130b: aload 0
      // 130c: dup_x1
      // 130d: dup
      // 130e: pop2
      // 130f: dup
      // 1310: sipush 14791
      // 1313: ldc2_w 7799734048429294768
      // 1316: lload 1
      // 1317: lxor
      // 1318: pop2
      // 1319: pop
      // 131a: ldc_w "Delay"
      // 131d: ldc2_w 6963363779214290869
      // 1320: lload 1
      // 1321: pop2
      // 1322: pop2
      // 1323: checkcast java/lang/String
      // 1326: sipush 9741
      // 1329: ldc2_w 4066503427881032478
      // 132c: lload 1
      // 132d: lxor
      // 132e: pop2
      // 132f: pop
      // 1330: ldc_w "Ticks to wait before applying boost"
      // 1333: ldc2_w 6957573684838416305
      // 1336: lload 1
      // 1337: pop2
      // 1338: pop2
      // 1339: checkcast java/lang/String
      // 133c: bipush 3
      // 133d: bipush 2
      // 133e: ishr
      // 133f: bipush 1
      // 1340: dup
      // 1341: pop2
      // 1342: ldc2_w 6957530399243625193
      // 1345: lload 1
      // 1346: pop2
      // 1347: pop2
      // 1348: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 134b: bipush 3
      // 134c: bipush 2
      // 134d: ishr
      // 134e: bipush 1
      // 134f: dup
      // 1350: pop2
      // 1351: ldc2_w 6957530399243625193
      // 1354: lload 1
      // 1355: pop2
      // 1356: pop2
      // 1357: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 135a: sipush 11661
      // 135d: ldc2_w 5012984241097248484
      // 1360: lload 1
      // 1361: lxor
      // 1362: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1367: bipush 1
      // 1368: dup
      // 1369: pop2
      // 136a: ldc2_w 6957530399243625193
      // 136d: lload 1
      // 136e: pop2
      // 136f: pop2
      // 1370: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1373: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 1376: putfield org/rusherhack/client/impl/Module_C7F15E.Ͷ Lorg/rusherhack/core/setting/NumberSetting;
      // 1379: new org/rusherhack/core/setting/BooleanSetting
      // 137c: aload 0
      // 137d: dup_x2
      // 137e: dup
      // 137f: pop2
      // 1380: dup
      // 1381: sipush 6732
      // 1384: ldc2_w 3978138592555919197
      // 1387: lload 1
      // 1388: lxor
      // 1389: pop2
      // 138a: pop
      // 138b: ldc_w "CollisionCheck"
      // 138e: ldc2_w 6963363779214290869
      // 1391: lload 1
      // 1392: pop2
      // 1393: pop2
      // 1394: checkcast java/lang/String
      // 1397: sipush 13064
      // 139a: ldc2_w 33874772495191637
      // 139d: lload 1
      // 139e: lxor
      // 139f: pop2
      // 13a0: pop
      // 13a1: ldc_w "Only boost when colliding against a wall"
      // 13a4: ldc2_w 6957573684838416305
      // 13a7: lload 1
      // 13a8: pop2
      // 13a9: pop2
      // 13aa: checkcast java/lang/String
      // 13ad: bipush 2
      // 13ae: bipush 5
      // 13af: iand
      // 13b0: bipush 1
      // 13b1: dup
      // 13b2: pop2
      // 13b3: ldc2_w 6961786039265795164
      // 13b6: lload 1
      // 13b7: pop2
      // 13b8: pop2
      // 13b9: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 13bc: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 13bf: putfield org/rusherhack/client/impl/Module_C7F15E.ȏ Lorg/rusherhack/core/setting/BooleanSetting;
      // 13c2: new org/rusherhack/core/setting/BooleanSetting
      // 13c5: aload 0
      // 13c6: dup
      // 13c7: pop2
      // 13c8: dup
      // 13c9: sipush 20807
      // 13cc: ldc2_w 8563338704625970198
      // 13cf: lload 1
      // 13d0: lxor
      // 13d1: pop2
      // 13d2: pop
      // 13d3: ldc_w "Delay"
      // 13d6: ldc2_w 6963363779214290869
      // 13d9: lload 1
      // 13da: pop2
      // 13db: pop2
      // 13dc: checkcast java/lang/String
      // 13df: sipush 31035
      // 13e2: ldc2_w 5581771236816323629
      // 13e5: lload 1
      // 13e6: lxor
      // 13e7: pop2
      // 13e8: pop
      // 13e9: ldc_w "Old bypass for 2b2t's anticheat (not needed anymore)"
      // 13ec: ldc2_w 6957573684838416305
      // 13ef: lload 1
      // 13f0: pop2
      // 13f1: pop2
      // 13f2: checkcast java/lang/String
      // 13f5: bipush 3
      // 13f6: bipush 2
      // 13f7: ishr
      // 13f8: bipush 1
      // 13f9: dup
      // 13fa: pop2
      // 13fb: ldc2_w 6961786039265795164
      // 13fe: lload 1
      // 13ff: pop2
      // 1400: pop2
      // 1401: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1404: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 1407: putfield org/rusherhack/client/impl/Module_C7F15E.ϫ Lorg/rusherhack/core/setting/BooleanSetting;
      // 140a: new org/rusherhack/core/setting/BooleanSetting
      // 140d: aload 0
      // 140e: dup
      // 140f: pop2
      // 1410: dup
      // 1411: sipush 24632
      // 1414: ldc2_w 7489470581408079211
      // 1417: lload 1
      // 1418: lxor
      // 1419: pop2
      // 141a: pop
      // 141b: ldc_w "AutoJump"
      // 141e: ldc2_w 6963363779214290869
      // 1421: lload 1
      // 1422: pop2
      // 1423: pop2
      // 1424: checkcast java/lang/String
      // 1427: bipush 3
      // 1428: bipush 1
      // 1429: ishr
      // 142a: dup
      // 142b: dup
      // 142c: pop2
      // 142d: ldc2_w 6961786039265795164
      // 1430: lload 1
      // 1431: pop2
      // 1432: pop2
      // 1433: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1436: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 1439: putfield org/rusherhack/client/impl/Module_C7F15E.ò Lorg/rusherhack/core/setting/BooleanSetting;
      // 143c: new org/rusherhack/core/setting/BooleanSetting
      // 143f: aload 0
      // 1440: dup
      // 1441: pop2
      // 1442: dup
      // 1443: sipush 4065
      // 1446: ldc2_w 4595427289627947740
      // 1449: lload 1
      // 144a: lxor
      // 144b: pop2
      // 144c: pop
      // 144d: ldc_w "AutoWalk"
      // 1450: ldc2_w 6957573684838416305
      // 1453: lload 1
      // 1454: pop2
      // 1455: pop2
      // 1456: checkcast java/lang/String
      // 1459: bipush 3
      // 145a: bipush 2
      // 145b: ishr
      // 145c: bipush 1
      // 145d: dup
      // 145e: pop2
      // 145f: ldc2_w 6961786039265795164
      // 1462: lload 1
      // 1463: pop2
      // 1464: pop2
      // 1465: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1468: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 146b: putfield org/rusherhack/client/impl/Module_C7F15E.Ѻ Lorg/rusherhack/core/setting/BooleanSetting;
      // 146e: new org/rusherhack/core/setting/BooleanSetting
      // 1471: aload 0
      // 1472: dup
      // 1473: pop2
      // 1474: dup
      // 1475: sipush 18436
      // 1478: ldc2_w 5774099522307536129
      // 147b: lload 1
      // 147c: lxor
      // 147d: pop2
      // 147e: pop
      // 147f: ldc_w "In Flight"
      // 1482: ldc2_w 6963363779214290869
      // 1485: lload 1
      // 1486: pop2
      // 1487: pop2
      // 1488: checkcast java/lang/String
      // 148b: sipush 2373
      // 148e: ldc2_w 3496477059504567337
      // 1491: lload 1
      // 1492: lxor
      // 1493: pop2
      // 1494: pop
      // 1495: ldc_w "Only while in flight"
      // 1498: ldc2_w 6957573684838416305
      // 149b: lload 1
      // 149c: pop2
      // 149d: pop2
      // 149e: checkcast java/lang/String
      // 14a1: bipush 5
      // 14a2: bipush 3
      // 14a3: ishr
      // 14a4: bipush 1
      // 14a5: dup
      // 14a6: pop2
      // 14a7: ldc2_w 6961786039265795164
      // 14aa: lload 1
      // 14ab: pop2
      // 14ac: pop2
      // 14ad: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 14b0: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 14b3: putfield org/rusherhack/client/impl/Module_C7F15E.Ҁ Lorg/rusherhack/core/setting/BooleanSetting;
      // 14b6: new org/rusherhack/core/setting/BooleanSetting
      // 14b9: aload 0
      // 14ba: dup
      // 14bb: pop2
      // 14bc: dup
      // 14bd: sipush 31320
      // 14c0: ldc2_w 1648562214115215192
      // 14c3: lload 1
      // 14c4: lxor
      // 14c5: pop2
      // 14c6: pop
      // 14c7: ldc_w "HighwayObstaclePasser"
      // 14ca: ldc2_w 6963363779214290869
      // 14cd: lload 1
      // 14ce: pop2
      // 14cf: pop2
      // 14d0: checkcast java/lang/String
      // 14d3: sipush 20053
      // 14d6: ldc2_w 1531987452909531914
      // 14d9: lload 1
      // 14da: lxor
      // 14db: pop2
      // 14dc: pop
      // 14dd: ldc_w "Uses baritone to pass obstacles that get in your way"
      // 14e0: ldc2_w 6957573684838416305
      // 14e3: lload 1
      // 14e4: pop2
      // 14e5: pop2
      // 14e6: checkcast java/lang/String
      // 14e9: bipush 3
      // 14ea: bipush 3
      // 14eb: ixor
      // 14ec: bipush 1
      // 14ed: dup
      // 14ee: pop2
      // 14ef: ldc2_w 6961786039265795164
      // 14f2: lload 1
      // 14f3: pop2
      // 14f4: pop2
      // 14f5: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 14f8: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 14fb: putfield org/rusherhack/client/impl/Module_C7F15E.Η Lorg/rusherhack/core/setting/BooleanSetting;
      // 14fe: new org/rusherhack/core/setting/NullSetting
      // 1501: aload 0
      // 1502: dup
      // 1503: pop2
      // 1504: dup
      // 1505: sipush 3853
      // 1508: ldc2_w 2987773416276324977
      // 150b: lload 1
      // 150c: lxor
      // 150d: pop2
      // 150e: pop
      // 150f: ldc_w "Detection Settings"
      // 1512: ldc2_w 6963363779214290869
      // 1515: lload 1
      // 1516: pop2
      // 1517: pop2
      // 1518: checkcast java/lang/String
      // 151b: invokespecial org/rusherhack/core/setting/NullSetting.<init> (Ljava/lang/String;)V
      // 151e: putfield org/rusherhack/client/impl/Module_C7F15E.Ѓ Lorg/rusherhack/core/setting/NullSetting;
      // 1521: new org/rusherhack/core/setting/BooleanSetting
      // 1524: aload 0
      // 1525: dup
      // 1526: pop2
      // 1527: dup
      // 1528: sipush 17852
      // 152b: ldc2_w 4837790507668388042
      // 152e: lload 1
      // 152f: lxor
      // 1530: pop2
      // 1531: pop
      // 1532: ldc_w "RoundYaw"
      // 1535: ldc2_w 6957573684838416305
      // 1538: lload 1
      // 1539: pop2
      // 153a: pop2
      // 153b: checkcast java/lang/String
      // 153e: sipush 23561
      // 1541: ldc2_w 777611623338385763
      // 1544: lload 1
      // 1545: lxor
      // 1546: pop2
      // 1547: pop
      // 1548: ldc_w "Round the player's yaw to the nearest axis when determining the direction"
      // 154b: ldc2_w 6963363779214290869
      // 154e: lload 1
      // 154f: pop2
      // 1550: pop2
      // 1551: checkcast java/lang/String
      // 1554: bipush 5
      // 1555: bipush 3
      // 1556: ishr
      // 1557: bipush 1
      // 1558: dup
      // 1559: pop2
      // 155a: ldc2_w 6961786039265795164
      // 155d: lload 1
      // 155e: pop2
      // 155f: pop2
      // 1560: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1563: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 1566: putfield org/rusherhack/client/impl/Module_C7F15E.ų Lorg/rusherhack/core/setting/BooleanSetting;
      // 1569: new org/rusherhack/core/setting/BooleanSetting
      // 156c: aload 0
      // 156d: dup
      // 156e: pop2
      // 156f: dup
      // 1570: sipush 19063
      // 1573: ldc2_w 881816095640827879
      // 1576: lload 1
      // 1577: lxor
      // 1578: pop2
      // 1579: pop
      // 157a: ldc_w "Entities"
      // 157d: ldc2_w 6957573684838416305
      // 1580: lload 1
      // 1581: pop2
      // 1582: pop2
      // 1583: checkcast java/lang/String
      // 1586: sipush 3697
      // 1589: ldc2_w 3639154219593724896
      // 158c: lload 1
      // 158d: lxor
      // 158e: pop2
      // 158f: pop
      // 1590: ldc_w "Avoid colliding with entities"
      // 1593: ldc2_w 6963363779214290869
      // 1596: lload 1
      // 1597: pop2
      // 1598: pop2
      // 1599: checkcast java/lang/String
      // 159c: bipush 5
      // 159d: bipush 3
      // 159e: ishr
      // 159f: bipush 1
      // 15a0: dup
      // 15a1: pop2
      // 15a2: ldc2_w 6961786039265795164
      // 15a5: lload 1
      // 15a6: pop2
      // 15a7: pop2
      // 15a8: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 15ab: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 15ae: putfield org/rusherhack/client/impl/Module_C7F15E.ԏ Lorg/rusherhack/core/setting/BooleanSetting;
      // 15b1: new org/rusherhack/core/setting/NumberSetting
      // 15b4: aload 0
      // 15b5: dup
      // 15b6: pop2
      // 15b7: dup
      // 15b8: sipush 32060
      // 15bb: ldc2_w 8218359227787182082
      // 15be: lload 1
      // 15bf: lxor
      // 15c0: pop2
      // 15c1: pop
      // 15c2: ldc_w "Height"
      // 15c5: ldc2_w 6957573684838416305
      // 15c8: lload 1
      // 15c9: pop2
      // 15ca: pop2
      // 15cb: checkcast java/lang/String
      // 15ce: ldc2_w 3.0
      // 15d1: ldc2_w 6986841186240510940
      // 15d4: lload 1
      // 15d5: pop2
      // 15d6: pop2
      // 15d7: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 15da: ldc2_w 2.0
      // 15dd: ldc2_w 6986841186240510940
      // 15e0: lload 1
      // 15e1: pop2
      // 15e2: pop2
      // 15e3: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 15e6: ldc2_w 3.0
      // 15e9: ldc2_w 6986841186240510940
      // 15ec: lload 1
      // 15ed: pop2
      // 15ee: pop2
      // 15ef: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 15f2: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 15f5: ldc2_w 0.5
      // 15f8: ldc2_w 6984478429215171350
      // 15fb: lload 1
      // 15fc: pop2
      // 15fd: pop2
      // 15fe: invokevirtual org/rusherhack/core/setting/NumberSetting.incremental (D)Lorg/rusherhack/core/setting/NumberSetting;
      // 1601: putfield org/rusherhack/client/impl/Module_C7F15E.ͽ Lorg/rusherhack/core/setting/NumberSetting;
      // 1604: new org/rusherhack/core/setting/NumberSetting
      // 1607: aload 0
      // 1608: dup
      // 1609: pop2
      // 160a: dup
      // 160b: sipush 18916
      // 160e: ldc2_w 5486333481002317007
      // 1611: lload 1
      // 1612: lxor
      // 1613: pop2
      // 1614: pop
      // 1615: ldc_w "Width"
      // 1618: ldc2_w 6963363779214290869
      // 161b: lload 1
      // 161c: pop2
      // 161d: pop2
      // 161e: checkcast java/lang/String
      // 1621: ldc2_w 0.75
      // 1624: ldc2_w 6986841186240510940
      // 1627: lload 1
      // 1628: pop2
      // 1629: pop2
      // 162a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 162d: ldc2_w 0.5
      // 1630: ldc2_w 6986841186240510940
      // 1633: lload 1
      // 1634: pop2
      // 1635: pop2
      // 1636: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1639: ldc2_w 3.0
      // 163c: ldc2_w 6986841186240510940
      // 163f: lload 1
      // 1640: pop2
      // 1641: pop2
      // 1642: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1645: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 1648: ldc2_w 0.1
      // 164b: ldc2_w 6984478429215171350
      // 164e: lload 1
      // 164f: pop2
      // 1650: pop2
      // 1651: invokevirtual org/rusherhack/core/setting/NumberSetting.incremental (D)Lorg/rusherhack/core/setting/NumberSetting;
      // 1654: putfield org/rusherhack/client/impl/Module_C7F15E.Ƽ Lorg/rusherhack/core/setting/NumberSetting;
      // 1657: new org/rusherhack/core/setting/NumberSetting
      // 165a: aload 0
      // 165b: dup
      // 165c: pop2
      // 165d: dup
      // 165e: sipush 20927
      // 1661: ldc2_w 8323927955083275496
      // 1664: lload 1
      // 1665: lxor
      // 1666: pop2
      // 1667: pop
      // 1668: ldc_w "Distance"
      // 166b: ldc2_w 6957573684838416305
      // 166e: lload 1
      // 166f: pop2
      // 1670: pop2
      // 1671: checkcast java/lang/String
      // 1674: ldc2_w 3.0
      // 1677: ldc2_w 6986841186240510940
      // 167a: lload 1
      // 167b: pop2
      // 167c: pop2
      // 167d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1680: ldc2_w 2.0
      // 1683: ldc2_w 6986841186240510940
      // 1686: lload 1
      // 1687: pop2
      // 1688: pop2
      // 1689: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 168c: ldc2_w 5.0
      // 168f: ldc2_w 6986841186240510940
      // 1692: lload 1
      // 1693: pop2
      // 1694: pop2
      // 1695: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1698: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 169b: ldc2_w 0.1
      // 169e: ldc2_w 6984478429215171350
      // 16a1: lload 1
      // 16a2: pop2
      // 16a3: pop2
      // 16a4: invokevirtual org/rusherhack/core/setting/NumberSetting.incremental (D)Lorg/rusherhack/core/setting/NumberSetting;
      // 16a7: putfield org/rusherhack/client/impl/Module_C7F15E.ћ Lorg/rusherhack/core/setting/NumberSetting;
      // 16aa: new org/rusherhack/core/setting/NumberSetting
      // 16ad: aload 0
      // 16ae: dup
      // 16af: pop2
      // 16b0: dup
      // 16b1: sipush 31205
      // 16b4: ldc2_w 5276144424185332887
      // 16b7: lload 1
      // 16b8: lxor
      // 16b9: pop2
      // 16ba: pop
      // 16bb: ldc_w "Distance"
      // 16be: ldc2_w 6963363779214290869
      // 16c1: lload 1
      // 16c2: pop2
      // 16c3: pop2
      // 16c4: checkcast java/lang/String
      // 16c7: sipush 11907
      // 16ca: ldc2_w 7083440799706567580
      // 16cd: lload 1
      // 16ce: lxor
      // 16cf: pop2
      // 16d0: pop
      // 16d1: ldc_w "The distance that baritone will travel to bypass the obstacle"
      // 16d4: ldc2_w 6957573684838416305
      // 16d7: lload 1
      // 16d8: pop2
      // 16d9: pop2
      // 16da: checkcast java/lang/String
      // 16dd: ldc2_w 10.0
      // 16e0: ldc2_w 6986841186240510940
      // 16e3: lload 1
      // 16e4: pop2
      // 16e5: pop2
      // 16e6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 16e9: dconst_1
      // 16ea: ldc2_w 6986841186240510940
      // 16ed: lload 1
      // 16ee: pop2
      // 16ef: pop2
      // 16f0: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 16f3: ldc2_w 20.0
      // 16f6: ldc2_w 6986841186240510940
      // 16f9: lload 1
      // 16fa: pop2
      // 16fb: pop2
      // 16fc: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 16ff: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 1702: ldc2_w 0.5
      // 1705: ldc2_w 6984478429215171350
      // 1708: lload 1
      // 1709: pop2
      // 170a: pop2
      // 170b: invokevirtual org/rusherhack/core/setting/NumberSetting.incremental (D)Lorg/rusherhack/core/setting/NumberSetting;
      // 170e: putfield org/rusherhack/client/impl/Module_C7F15E.ě Lorg/rusherhack/core/setting/NumberSetting;
      // 1711: new org/rusherhack/core/setting/BooleanSetting
      // 1714: aload 0
      // 1715: dup
      // 1716: pop2
      // 1717: dup
      // 1718: sipush 13941
      // 171b: ldc2_w 2310597839070120731
      // 171e: lload 1
      // 171f: lxor
      // 1720: pop2
      // 1721: pop
      // 1722: ldc_w "AxisAlign"
      // 1725: ldc2_w 6963363779214290869
      // 1728: lload 1
      // 1729: pop2
      // 172a: pop2
      // 172b: checkcast java/lang/String
      // 172e: sipush 30010
      // 1731: ldc2_w 2282912597580777538
      // 1734: lload 1
      // 1735: lxor
      // 1736: pop2
      // 1737: pop
      // 1738: ldc_w "Attempts to align with the main 8 axis highways"
      // 173b: ldc2_w 6957573684838416305
      // 173e: lload 1
      // 173f: pop2
      // 1740: pop2
      // 1741: checkcast java/lang/String
      // 1744: bipush 3
      // 1745: bipush 2
      // 1746: ishr
      // 1747: bipush 1
      // 1748: dup
      // 1749: pop2
      // 174a: ldc2_w 6961786039265795164
      // 174d: lload 1
      // 174e: pop2
      // 174f: pop2
      // 1750: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1753: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 1756: putfield org/rusherhack/client/impl/Module_C7F15E.Ư Lorg/rusherhack/core/setting/BooleanSetting;
      // 1759: new org/rusherhack/core/setting/BooleanSetting
      // 175c: aload 0
      // 175d: dup
      // 175e: pop2
      // 175f: dup
      // 1760: sipush 31764
      // 1763: ldc2_w 9009838040364810612
      // 1766: lload 1
      // 1767: lxor
      // 1768: pop2
      // 1769: pop
      // 176a: ldc_w "XAlign"
      // 176d: ldc2_w 6963363779214290869
      // 1770: lload 1
      // 1771: pop2
      // 1772: pop2
      // 1773: checkcast java/lang/String
      // 1776: bipush 5
      // 1777: bipush 3
      // 1778: ishr
      // 1779: bipush 1
      // 177a: dup
      // 177b: pop2
      // 177c: ldc2_w 6961786039265795164
      // 177f: lload 1
      // 1780: pop2
      // 1781: pop2
      // 1782: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1785: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 1788: aload 0
      // 1789: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_C7F15E;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_C7F15E.lambda$new$14 ()Z, ()Z ]
      // 178e: ldc2_w 6988921063194085218
      // 1791: lload 1
      // 1792: pop2
      // 1793: pop2
      // 1794: checkcast java/util/function/BooleanSupplier
      // 1797: invokevirtual org/rusherhack/core/setting/BooleanSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/BooleanSetting;
      // 179a: putfield org/rusherhack/client/impl/Module_C7F15E.Ʋ Lorg/rusherhack/core/setting/BooleanSetting;
      // 179d: aload 0
      // 179e: dup
      // 179f: new org/rusherhack/core/setting/NumberSetting
      // 17a2: aload 0
      // 17a3: dup_x1
      // 17a4: dup
      // 17a5: pop2
      // 17a6: dup
      // 17a7: sipush 17490
      // 17aa: ldc2_w 6159773736658385227
      // 17ad: lload 1
      // 17ae: lxor
      // 17af: pop2
      // 17b0: pop
      // 17b1: ldc_w "Coord"
      // 17b4: ldc2_w 6957573684838416305
      // 17b7: lload 1
      // 17b8: pop2
      // 17b9: pop2
      // 17ba: checkcast java/lang/String
      // 17bd: bipush 3
      // 17be: bipush 4
      // 17bf: iand
      // 17c0: bipush 1
      // 17c1: dup
      // 17c2: pop2
      // 17c3: ldc2_w 6957530399243625193
      // 17c6: lload 1
      // 17c7: pop2
      // 17c8: pop2
      // 17c9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 17cc: bipush 2
      // 17cd: bipush 5
      // 17ce: iand
      // 17cf: bipush 1
      // 17d0: dup
      // 17d1: pop2
      // 17d2: ldc2_w 6957530399243625193
      // 17d5: lload 1
      // 17d6: pop2
      // 17d7: pop2
      // 17d8: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 17db: bipush 3
      // 17dc: bipush 3
      // 17dd: ixor
      // 17de: bipush 1
      // 17df: dup
      // 17e0: pop2
      // 17e1: ldc2_w 6957530399243625193
      // 17e4: lload 1
      // 17e5: pop2
      // 17e6: pop2
      // 17e7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 17ea: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 17ed: putfield org/rusherhack/client/impl/Module_C7F15E.Ε Lorg/rusherhack/core/setting/NumberSetting;
      // 17f0: new org/rusherhack/core/setting/BooleanSetting
      // 17f3: aload 0
      // 17f4: dup_x2
      // 17f5: dup
      // 17f6: pop2
      // 17f7: dup
      // 17f8: sipush 1818
      // 17fb: ldc2_w 1067808118445701753
      // 17fe: lload 1
      // 17ff: lxor
      // 1800: pop2
      // 1801: pop
      // 1802: ldc_w "YAlign"
      // 1805: ldc2_w 6963363779214290869
      // 1808: lload 1
      // 1809: pop2
      // 180a: pop2
      // 180b: checkcast java/lang/String
      // 180e: bipush 5
      // 180f: bipush 3
      // 1810: ishr
      // 1811: bipush 1
      // 1812: dup
      // 1813: pop2
      // 1814: ldc2_w 6961786039265795164
      // 1817: lload 1
      // 1818: pop2
      // 1819: pop2
      // 181a: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 181d: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 1820: putfield org/rusherhack/client/impl/Module_C7F15E.Ǚ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1823: new org/rusherhack/core/setting/NumberSetting
      // 1826: aload 0
      // 1827: dup
      // 1828: pop2
      // 1829: dup
      // 182a: sipush 18780
      // 182d: ldc2_w 348188362159371291
      // 1830: lload 1
      // 1831: lxor
      // 1832: pop2
      // 1833: pop
      // 1834: ldc_w "Level"
      // 1837: ldc2_w 6957573684838416305
      // 183a: lload 1
      // 183b: pop2
      // 183c: pop2
      // 183d: checkcast java/lang/String
      // 1840: sipush 31787
      // 1843: ldc2_w 8548064320543317829
      // 1846: lload 1
      // 1847: lxor
      // 1848: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184d: bipush 1
      // 184e: dup
      // 184f: pop2
      // 1850: ldc2_w 6957530399243625193
      // 1853: lload 1
      // 1854: pop2
      // 1855: pop2
      // 1856: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1859: bipush 5
      // 185a: bipush 1
      // 185b: dup
      // 185c: pop2
      // 185d: ldc2_w 6957530399243625193
      // 1860: lload 1
      // 1861: pop2
      // 1862: pop2
      // 1863: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1866: sipush 27889
      // 1869: ldc2_w 620476688205991818
      // 186c: lload 1
      // 186d: lxor
      // 186e: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1873: bipush 1
      // 1874: dup
      // 1875: pop2
      // 1876: ldc2_w 6957530399243625193
      // 1879: lload 1
      // 187a: pop2
      // 187b: pop2
      // 187c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 187f: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 1882: putfield org/rusherhack/client/impl/Module_C7F15E.ф Lorg/rusherhack/core/setting/NumberSetting;
      // 1885: new org/rusherhack/core/setting/BooleanSetting
      // 1888: aload 0
      // 1889: dup
      // 188a: pop2
      // 188b: dup
      // 188c: sipush 16720
      // 188f: ldc2_w 5672916743578336330
      // 1892: lload 1
      // 1893: lxor
      // 1894: pop2
      // 1895: pop
      // 1896: ldc_w "ZAlign"
      // 1899: ldc2_w 6963363779214290869
      // 189c: lload 1
      // 189d: pop2
      // 189e: pop2
      // 189f: checkcast java/lang/String
      // 18a2: bipush 3
      // 18a3: bipush 4
      // 18a4: iand
      // 18a5: bipush 1
      // 18a6: dup
      // 18a7: pop2
      // 18a8: ldc2_w 6961786039265795164
      // 18ab: lload 1
      // 18ac: pop2
      // 18ad: pop2
      // 18ae: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 18b1: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 18b4: aload 0
      // 18b5: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_C7F15E;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_C7F15E.lambda$new$15 ()Z, ()Z ]
      // 18ba: ldc2_w 6988921063194085218
      // 18bd: lload 1
      // 18be: pop2
      // 18bf: pop2
      // 18c0: checkcast java/util/function/BooleanSupplier
      // 18c3: invokevirtual org/rusherhack/core/setting/BooleanSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/BooleanSetting;
      // 18c6: putfield org/rusherhack/client/impl/Module_C7F15E.ʩ Lorg/rusherhack/core/setting/BooleanSetting;
      // 18c9: aconst_null
      // 18ca: aload 0
      // 18cb: dup_x1
      // 18cc: dup_x2
      // 18cd: ldc_w 1.4E-45
      // 18d0: bipush 5
      // 18d1: bipush 3
      // 18d2: ishr
      // 18d3: aload 0
      // 18d4: dup_x1
      // 18d5: dup_x2
      // 18d6: bipush 2
      // 18d7: bipush 5
      // 18d8: iand
      // 18d9: dup
      // 18da: aload 0
      // 18db: dup_x1
      // 18dc: bipush 3
      // 18dd: bipush 2
      // 18de: ishr
      // 18df: dup
      // 18e0: aload 0
      // 18e1: dup_x1
      // 18e2: bipush 2
      // 18e3: bipush 5
      // 18e4: iand
      // 18e5: dup
      // 18e6: aload 0
      // 18e7: dup_x1
      // 18e8: bipush 3
      // 18e9: bipush 2
      // 18ea: ishr
      // 18eb: dup
      // 18ec: aload 0
      // 18ed: dup_x1
      // 18ee: fconst_0
      // 18ef: aconst_null
      // 18f0: aload 0
      // 18f1: dup_x1
      // 18f2: dup_x2
      // 18f3: aload 0
      // 18f4: dup
      // 18f5: dconst_0
      // 18f6: aload 0
      // 18f7: dup_x2
      // 18f8: bipush 5
      // 18f9: bipush 3
      // 18fa: ishr
      // 18fb: dup
      // 18fc: aload 0
      // 18fd: dup
      // 18fe: dup_x2
      // 18ff: fconst_1
      // 1900: bipush 3
      // 1901: bipush 3
      // 1902: ixor
      // 1903: aload 0
      // 1904: dup
      // 1905: dup_x2
      // 1906: new org/rusherhack/core/setting/NumberSetting
      // 1909: aload 0
      // 190a: dup
      // 190b: pop2
      // 190c: dup
      // 190d: sipush 4740
      // 1910: ldc2_w 4582658009516011409
      // 1913: lload 1
      // 1914: lxor
      // 1915: pop2
      // 1916: pop
      // 1917: ldc_w "Coord"
      // 191a: ldc2_w 6957573684838416305
      // 191d: lload 1
      // 191e: pop2
      // 191f: pop2
      // 1920: checkcast java/lang/String
      // 1923: bipush 2
      // 1924: bipush 5
      // 1925: iand
      // 1926: bipush 1
      // 1927: dup
      // 1928: pop2
      // 1929: ldc2_w 6957530399243625193
      // 192c: lload 1
      // 192d: pop2
      // 192e: pop2
      // 192f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1932: bipush 5
      // 1933: bipush 3
      // 1934: ishr
      // 1935: bipush 1
      // 1936: dup
      // 1937: pop2
      // 1938: ldc2_w 6957530399243625193
      // 193b: lload 1
      // 193c: pop2
      // 193d: pop2
      // 193e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1941: bipush 3
      // 1942: bipush 4
      // 1943: iand
      // 1944: bipush 1
      // 1945: dup
      // 1946: pop2
      // 1947: ldc2_w 6957530399243625193
      // 194a: lload 1
      // 194b: pop2
      // 194c: pop2
      // 194d: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 1950: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 1953: putfield org/rusherhack/client/impl/Module_C7F15E.ɲ Lorg/rusherhack/core/setting/NumberSetting;
      // 1956: new org/rusherhack/core/setting/BooleanSetting
      // 1959: aload 0
      // 195a: dup
      // 195b: pop2
      // 195c: dup
      // 195d: sipush 23488
      // 1960: ldc2_w 4638712112874563294
      // 1963: lload 1
      // 1964: lxor
      // 1965: pop2
      // 1966: pop
      // 1967: ldc_w "Debug"
      // 196a: ldc2_w 6963363779214290869
      // 196d: lload 1
      // 196e: pop2
      // 196f: pop2
      // 1970: checkcast java/lang/String
      // 1973: bipush 5
      // 1974: bipush 3
      // 1975: ishr
      // 1976: bipush 1
      // 1977: dup
      // 1978: pop2
      // 1979: ldc2_w 6961786039265795164
      // 197c: lload 1
      // 197d: pop2
      // 197e: pop2
      // 197f: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1982: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 1985: bipush 3
      // 1986: bipush 5
      // 1987: iand
      // 1988: dup
      // 1989: dup
      // 198a: pop2
      // 198b: ldc2_w 6978064647250466697
      // 198e: lload 1
      // 198f: pop2
      // 1990: pop2
      // 1991: invokevirtual org/rusherhack/core/setting/BooleanSetting.setHidden (Z)Lorg/rusherhack/core/setting/BooleanSetting;
      // 1994: putfield org/rusherhack/client/impl/Module_C7F15E.ʌ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1997: bipush 1
      // 1998: dup
      // 1999: pop2
      // 199a: ldc2_w 6957925335878021622
      // 199d: lload 1
      // 199e: pop2
      // 199f: pop2
      // 19a0: putfield org/rusherhack/client/impl/Module_C7F15E.В I
      // 19a3: ldc2_w 6985078633271461307
      // 19a6: lload 1
      // 19a7: pop2
      // 19a8: pop2
      // 19a9: putfield org/rusherhack/client/impl/Module_C7F15E.ȯ F
      // 19ac: new org/rusherhack/core/utils/Timer
      // 19af: aload 0
      // 19b0: dup
      // 19b1: pop2
      // 19b2: dup
      // 19b3: invokespecial org/rusherhack/core/utils/Timer.<init> ()V
      // 19b6: ldc2_w 6985607559065341628
      // 19b9: lload 1
      // 19ba: pop2
      // 19bb: pop2
      // 19bc: putfield org/rusherhack/client/impl/Module_C7F15E.ʬ Lorg/rusherhack/core/utils/Timer;
      // 19bf: bipush 1
      // 19c0: dup
      // 19c1: pop2
      // 19c2: ldc2_w 6978823622601621694
      // 19c5: lload 1
      // 19c6: pop2
      // 19c7: pop2
      // 19c8: putfield org/rusherhack/client/impl/Module_C7F15E.ĩ Z
      // 19cb: bipush 1
      // 19cc: dup
      // 19cd: pop2
      // 19ce: ldc2_w 6958635275300190385
      // 19d1: lload 1
      // 19d2: pop2
      // 19d3: pop2
      // 19d4: putfield org/rusherhack/client/impl/Module_C7F15E.Ȏ Z
      // 19d7: ldc2_w 6980237185638157935
      // 19da: lload 1
      // 19db: pop2
      // 19dc: pop2
      // 19dd: putfield org/rusherhack/client/impl/Module_C7F15E.ϊ D
      // 19e0: new java/util/concurrent/ConcurrentLinkedQueue
      // 19e3: aload 0
      // 19e4: dup_x2
      // 19e5: dup
      // 19e6: pop2
      // 19e7: dup
      // 19e8: invokespecial java/util/concurrent/ConcurrentLinkedQueue.<init> ()V
      // 19eb: putfield org/rusherhack/client/impl/Module_C7F15E.ƾ Ljava/util/concurrent/ConcurrentLinkedQueue;
      // 19ee: new org/rusherhack/core/utils/Timer
      // 19f1: aload 0
      // 19f2: dup
      // 19f3: pop2
      // 19f4: dup
      // 19f5: invokespecial org/rusherhack/core/utils/Timer.<init> ()V
      // 19f8: putfield org/rusherhack/client/impl/Module_C7F15E.J Lorg/rusherhack/core/utils/Timer;
      // 19fb: new org/rusherhack/core/utils/Timer
      // 19fe: aload 0
      // 19ff: dup
      // 1a00: pop2
      // 1a01: dup
      // 1a02: invokespecial org/rusherhack/core/utils/Timer.<init> ()V
      // 1a05: putfield org/rusherhack/client/impl/Module_C7F15E.Ŀ Lorg/rusherhack/core/utils/Timer;
      // 1a08: new org/rusherhack/core/utils/Timer
      // 1a0b: aload 0
      // 1a0c: dup
      // 1a0d: pop2
      // 1a0e: dup
      // 1a0f: invokespecial org/rusherhack/core/utils/Timer.<init> ()V
      // 1a12: putfield org/rusherhack/client/impl/Module_C7F15E.ƌ Lorg/rusherhack/core/utils/Timer;
      // 1a15: ldc2_w 6982653395585957083
      // 1a18: lload 1
      // 1a19: invokedynamic a (Ljava/lang/Object;Lnet/minecraft/class_1671;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1e: new org/rusherhack/client/impl/C_391545
      // 1a21: aload 0
      // 1a22: dup
      // 1a23: pop2
      // 1a24: dup
      // 1a25: aload 0
      // 1a26: invokespecial org/rusherhack/client/impl/C_391545.<init> (Lorg/rusherhack/client/impl/Module_C7F15E;)V
      // 1a29: putfield org/rusherhack/client/impl/Module_C7F15E.Ğ Lorg/rusherhack/client/impl/C_391545;
      // 1a2c: ldc2_w 6963199057222878610
      // 1a2f: lload 1
      // 1a30: pop2
      // 1a31: pop2
      // 1a32: putfield org/rusherhack/client/impl/Module_C7F15E.ԛ F
      // 1a35: bipush 1
      // 1a36: dup
      // 1a37: pop2
      // 1a38: ldc2_w 6982452855887628111
      // 1a3b: lload 1
      // 1a3c: pop2
      // 1a3d: pop2
      // 1a3e: putfield org/rusherhack/client/impl/Module_C7F15E.ơ Z
      // 1a41: bipush 1
      // 1a42: dup
      // 1a43: pop2
      // 1a44: ldc2_w 6963619655765993826
      // 1a47: lload 1
      // 1a48: pop2
      // 1a49: pop2
      // 1a4a: putfield org/rusherhack/client/impl/Module_C7F15E.Ё I
      // 1a4d: bipush 1
      // 1a4e: dup
      // 1a4f: pop2
      // 1a50: ldc2_w 6962909599096511666
      // 1a53: lload 1
      // 1a54: pop2
      // 1a55: pop2
      // 1a56: putfield org/rusherhack/client/impl/Module_C7F15E.ö I
      // 1a59: bipush 1
      // 1a5a: dup
      // 1a5b: pop2
      // 1a5c: ldc2_w 6955911003214662448
      // 1a5f: lload 1
      // 1a60: pop2
      // 1a61: pop2
      // 1a62: putfield org/rusherhack/client/impl/Module_C7F15E.Ʃ I
      // 1a65: bipush 1
      // 1a66: dup
      // 1a67: pop2
      // 1a68: ldc2_w 6958356166058637199
      // 1a6b: lload 1
      // 1a6c: pop2
      // 1a6d: pop2
      // 1a6e: putfield org/rusherhack/client/impl/Module_C7F15E.ð Z
      // 1a71: bipush 1
      // 1a72: dup
      // 1a73: pop2
      // 1a74: ldc2_w 6979233697759867252
      // 1a77: lload 1
      // 1a78: pop2
      // 1a79: pop2
      // 1a7a: putfield org/rusherhack/client/impl/Module_C7F15E.ȧ I
      // 1a7d: bipush 1
      // 1a7e: dup
      // 1a7f: pop2
      // 1a80: ldc2_w 6985306556814613874
      // 1a83: lload 1
      // 1a84: pop2
      // 1a85: pop2
      // 1a86: putfield org/rusherhack/client/impl/Module_C7F15E.Ò Z
      // 1a89: bipush 1
      // 1a8a: dup
      // 1a8b: pop2
      // 1a8c: ldc2_w 6960426085096479038
      // 1a8f: lload 1
      // 1a90: pop2
      // 1a91: pop2
      // 1a92: putfield org/rusherhack/client/impl/Module_C7F15E.Ľ Z
      // 1a95: bipush 1
      // 1a96: dup
      // 1a97: pop2
      // 1a98: ldc2_w 6986653508703604673
      // 1a9b: lload 1
      // 1a9c: pop2
      // 1a9d: pop2
      // 1a9e: putfield org/rusherhack/client/impl/Module_C7F15E.փ I
      // 1aa1: new java/util/concurrent/ConcurrentLinkedQueue
      // 1aa4: aload 0
      // 1aa5: dup
      // 1aa6: pop2
      // 1aa7: dup
      // 1aa8: invokespecial java/util/concurrent/ConcurrentLinkedQueue.<init> ()V
      // 1aab: putfield org/rusherhack/client/impl/Module_C7F15E.Ң Ljava/util/concurrent/ConcurrentLinkedQueue;
      // 1aae: ldc2_w 6954830170674413558
      // 1ab1: lload 1
      // 1ab2: pop2
      // 1ab3: pop2
      // 1ab4: putfield org/rusherhack/client/impl/Module_C7F15E.Ђ F
      // 1ab7: ldc2_w 6960097576688530457
      // 1aba: lload 1
      // 1abb: pop2
      // 1abc: pop2
      // 1abd: putfield org/rusherhack/client/impl/Module_C7F15E.ӻ Lnet/minecraft/class_10185;
      // 1ac0: ldc2_w 6954982131724523214
      // 1ac3: lload 1
      // 1ac4: pop2
      // 1ac5: pop2
      // 1ac6: putstatic org/rusherhack/client/impl/Module_C7F15E.ӊ Lorg/rusherhack/client/impl/Module_C7F15E;
      // 1ac9: ldc2_w 6983914786478480365
      // 1acc: lload 1
      // 1acd: pop2
      // 1ace: pop2
      // 1acf: getstatic org/rusherhack/client/џ.π Lorg/rusherhack/client/џ;
      // 1ad2: ldc2_w 6956151188062040797
      // 1ad5: lload 1
      // 1ad6: invokedynamic X (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_95D639; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1adb: bipush 25
      // 1add: ldc2_w 5900928310844783999
      // 1ae0: lload 1
      // 1ae1: lxor
      // 1ae2: pop2
      // 1ae3: pop
      // 1ae4: ldc_w "isObstaclePasserRunning"
      // 1ae7: ldc2_w 6957573684838416305
      // 1aea: lload 1
      // 1aeb: pop2
      // 1aec: pop2
      // 1aed: checkcast java/lang/String
      // 1af0: invokestatic org/rusherhack/client/api/utils/ItemUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1af3: aload 0
      // 1af4: dup_x1
      // 1af5: invokedynamic getValue (Lorg/rusherhack/client/impl/Module_C7F15E;)Lorg/rusherhack/client/api/system/IFieldRegistry$Accessor; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, org/rusherhack/client/impl/Module_C7F15E.lambda$new$16 ()Ljava/lang/Object;, ()Ljava/lang/Object; ]
      // 1afa: ldc2_w 6988359128457014322
      // 1afd: lload 1
      // 1afe: pop2
      // 1aff: pop2
      // 1b00: checkcast org/rusherhack/client/api/system/IFieldRegistry$Accessor
      // 1b03: checkcast java/lang/String
      // 1b06: invokevirtual org/rusherhack/client/impl/C_95D639.registerField (Ljava/lang/Object;Ljava/lang/String;Lorg/rusherhack/client/api/system/IFieldRegistry$Accessor;)V
      // 1b09: aload 0
      // 1b0a: ldc2_w 6981777039396644219
      // 1b0d: lload 1
      // 1b0e: pop2
      // 1b0f: pop2
      // 1b10: getfield org/rusherhack/client/impl/Module_C7F15E.Т Lorg/rusherhack/core/setting/BooleanSetting;
      // 1b13: bipush 2
      // 1b14: bipush 1
      // 1b15: dup
      // 1b16: pop2
      // 1b17: anewarray 187
      // 1b1a: bipush 1
      // 1b1b: dup
      // 1b1c: pop2
      // 1b1d: dup
      // 1b1e: bipush 2
      // 1b1f: bipush 5
      // 1b20: iand
      // 1b21: bipush 1
      // 1b22: dup
      // 1b23: pop2
      // 1b24: aload 0
      // 1b25: ldc2_w 6980567566997599016
      // 1b28: lload 1
      // 1b29: pop2
      // 1b2a: pop2
      // 1b2b: getfield org/rusherhack/client/impl/Module_C7F15E.Ӳ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1b2e: aastore
      // 1b2f: dup
      // 1b30: bipush 2
      // 1b31: bipush 3
      // 1b32: ixor
      // 1b33: dup
      // 1b34: dup
      // 1b35: pop2
      // 1b36: aload 0
      // 1b37: ldc2_w 6984265821927646863
      // 1b3a: lload 1
      // 1b3b: pop2
      // 1b3c: pop2
      // 1b3d: getfield org/rusherhack/client/impl/Module_C7F15E.ə Lorg/rusherhack/core/setting/NumberSetting;
      // 1b40: aastore
      // 1b41: ldc2_w 6987317791162155863
      // 1b44: lload 1
      // 1b45: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4a: aload 0
      // 1b4b: ldc2_w 6956681722329113819
      // 1b4e: lload 1
      // 1b4f: pop2
      // 1b50: pop2
      // 1b51: getfield org/rusherhack/client/impl/Module_C7F15E.Ƣ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1b54: sipush 10615
      // 1b57: ldc2_w 4142876392469301763
      // 1b5a: lload 1
      // 1b5b: lxor
      // 1b5c: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b61: bipush 1
      // 1b62: dup
      // 1b63: pop2
      // 1b64: anewarray 187
      // 1b67: bipush 1
      // 1b68: dup
      // 1b69: pop2
      // 1b6a: dup
      // 1b6b: bipush 2
      // 1b6c: bipush 5
      // 1b6d: iand
      // 1b6e: bipush 1
      // 1b6f: dup
      // 1b70: pop2
      // 1b71: aload 0
      // 1b72: ldc2_w 6976299920454669366
      // 1b75: lload 1
      // 1b76: pop2
      // 1b77: pop2
      // 1b78: getfield org/rusherhack/client/impl/Module_C7F15E.ˡ Lorg/rusherhack/core/setting/NumberSetting;
      // 1b7b: aastore
      // 1b7c: dup
      // 1b7d: bipush 4
      // 1b7e: bipush 5
      // 1b7f: ixor
      // 1b80: dup
      // 1b81: dup
      // 1b82: pop2
      // 1b83: aload 0
      // 1b84: ldc2_w 6963320478994498516
      // 1b87: lload 1
      // 1b88: pop2
      // 1b89: pop2
      // 1b8a: getfield org/rusherhack/client/impl/Module_C7F15E.ԙ Lorg/rusherhack/core/setting/NumberSetting;
      // 1b8d: aastore
      // 1b8e: dup
      // 1b8f: bipush 2
      // 1b90: bipush 1
      // 1b91: dup
      // 1b92: pop2
      // 1b93: aload 0
      // 1b94: ldc2_w 6959775973976031655
      // 1b97: lload 1
      // 1b98: pop2
      // 1b99: pop2
      // 1b9a: getfield org/rusherhack/client/impl/Module_C7F15E.ω Lorg/rusherhack/core/setting/NumberSetting;
      // 1b9d: aastore
      // 1b9e: dup
      // 1b9f: bipush 3
      // 1ba0: bipush 1
      // 1ba1: dup
      // 1ba2: pop2
      // 1ba3: aload 0
      // 1ba4: ldc2_w 6980598878237899450
      // 1ba7: lload 1
      // 1ba8: pop2
      // 1ba9: pop2
      // 1baa: getfield org/rusherhack/client/impl/Module_C7F15E.ƀ Lorg/rusherhack/core/setting/NumberSetting;
      // 1bad: aastore
      // 1bae: dup
      // 1baf: bipush 4
      // 1bb0: bipush 1
      // 1bb1: dup
      // 1bb2: pop2
      // 1bb3: aload 0
      // 1bb4: ldc2_w 6984751963281231234
      // 1bb7: lload 1
      // 1bb8: pop2
      // 1bb9: pop2
      // 1bba: getfield org/rusherhack/client/impl/Module_C7F15E.γ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1bbd: aastore
      // 1bbe: dup
      // 1bbf: bipush 5
      // 1bc0: bipush 1
      // 1bc1: dup
      // 1bc2: pop2
      // 1bc3: aload 0
      // 1bc4: ldc2_w 6981294693386175790
      // 1bc7: lload 1
      // 1bc8: pop2
      // 1bc9: pop2
      // 1bca: getfield org/rusherhack/client/impl/Module_C7F15E.ŕ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1bcd: aastore
      // 1bce: dup
      // 1bcf: sipush 20651
      // 1bd2: ldc2_w 6679598606769451992
      // 1bd5: lload 1
      // 1bd6: lxor
      // 1bd7: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bdc: bipush 1
      // 1bdd: dup
      // 1bde: pop2
      // 1bdf: aload 0
      // 1be0: ldc2_w 6977526540092649766
      // 1be3: lload 1
      // 1be4: pop2
      // 1be5: pop2
      // 1be6: getfield org/rusherhack/client/impl/Module_C7F15E.ȗ Lorg/rusherhack/core/setting/NumberSetting;
      // 1be9: aastore
      // 1bea: dup
      // 1beb: sipush 8877
      // 1bee: ldc2_w 8202293574485443016
      // 1bf1: lload 1
      // 1bf2: lxor
      // 1bf3: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf8: bipush 1
      // 1bf9: dup
      // 1bfa: pop2
      // 1bfb: aload 0
      // 1bfc: ldc2_w 6959671219128225449
      // 1bff: lload 1
      // 1c00: pop2
      // 1c01: pop2
      // 1c02: getfield org/rusherhack/client/impl/Module_C7F15E.ǐ Lorg/rusherhack/core/setting/NumberSetting;
      // 1c05: aastore
      // 1c06: ldc2_w 6987317791162155863
      // 1c09: lload 1
      // 1c0a: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0f: aload 0
      // 1c10: ldc2_w 6980964131860136048
      // 1c13: lload 1
      // 1c14: pop2
      // 1c15: pop2
      // 1c16: getfield org/rusherhack/client/impl/Module_C7F15E.ϝ Lorg/rusherhack/core/setting/NullSetting;
      // 1c19: sipush 9482
      // 1c1c: ldc2_w 1667475972639753824
      // 1c1f: lload 1
      // 1c20: lxor
      // 1c21: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c26: bipush 1
      // 1c27: dup
      // 1c28: pop2
      // 1c29: anewarray 187
      // 1c2c: bipush 1
      // 1c2d: dup
      // 1c2e: pop2
      // 1c2f: dup
      // 1c30: bipush 3
      // 1c31: bipush 3
      // 1c32: ixor
      // 1c33: bipush 1
      // 1c34: dup
      // 1c35: pop2
      // 1c36: ldc2_w 6983747468470562509
      // 1c39: lload 1
      // 1c3a: pop2
      // 1c3b: pop2
      // 1c3c: getstatic org/rusherhack/client/impl/Enum_99D23D.BOOST Lorg/rusherhack/client/impl/Enum_99D23D;
      // 1c3f: ldc2_w 6981978164938802220
      // 1c42: lload 1
      // 1c43: pop2
      // 1c44: pop2
      // 1c45: getfield org/rusherhack/client/impl/Enum_99D23D.acceleration Lorg/rusherhack/core/setting/BooleanSetting;
      // 1c48: aastore
      // 1c49: dup
      // 1c4a: bipush 4
      // 1c4b: bipush 5
      // 1c4c: ixor
      // 1c4d: dup
      // 1c4e: dup
      // 1c4f: pop2
      // 1c50: aload 0
      // 1c51: ldc2_w 6956681722329113819
      // 1c54: lload 1
      // 1c55: pop2
      // 1c56: pop2
      // 1c57: getfield org/rusherhack/client/impl/Module_C7F15E.Ƣ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1c5a: aastore
      // 1c5b: dup
      // 1c5c: bipush 2
      // 1c5d: bipush 1
      // 1c5e: dup
      // 1c5f: pop2
      // 1c60: aload 0
      // 1c61: ldc2_w 6978117664423301146
      // 1c64: lload 1
      // 1c65: pop2
      // 1c66: pop2
      // 1c67: getfield org/rusherhack/client/impl/Module_C7F15E.Ш Lorg/rusherhack/core/setting/NumberSetting;
      // 1c6a: aastore
      // 1c6b: dup
      // 1c6c: bipush 3
      // 1c6d: bipush 1
      // 1c6e: dup
      // 1c6f: pop2
      // 1c70: aload 0
      // 1c71: ldc2_w 6980029345519648576
      // 1c74: lload 1
      // 1c75: pop2
      // 1c76: pop2
      // 1c77: getfield org/rusherhack/client/impl/Module_C7F15E.Ǫ Lorg/rusherhack/core/setting/NumberSetting;
      // 1c7a: aastore
      // 1c7b: dup
      // 1c7c: bipush 4
      // 1c7d: bipush 1
      // 1c7e: dup
      // 1c7f: pop2
      // 1c80: aload 0
      // 1c81: ldc2_w 6978730023762484403
      // 1c84: lload 1
      // 1c85: pop2
      // 1c86: pop2
      // 1c87: getfield org/rusherhack/client/impl/Module_C7F15E.հ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1c8a: aastore
      // 1c8b: dup
      // 1c8c: bipush 5
      // 1c8d: bipush 1
      // 1c8e: dup
      // 1c8f: pop2
      // 1c90: aload 0
      // 1c91: ldc2_w 6981575172411063161
      // 1c94: lload 1
      // 1c95: pop2
      // 1c96: pop2
      // 1c97: getfield org/rusherhack/client/impl/Module_C7F15E.ʊ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1c9a: aastore
      // 1c9b: dup
      // 1c9c: sipush 179
      // 1c9f: ldc2_w 3648562033654440924
      // 1ca2: lload 1
      // 1ca3: lxor
      // 1ca4: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca9: bipush 1
      // 1caa: dup
      // 1cab: pop2
      // 1cac: aload 0
      // 1cad: ldc2_w 6982182695099460534
      // 1cb0: lload 1
      // 1cb1: pop2
      // 1cb2: pop2
      // 1cb3: getfield org/rusherhack/client/impl/Module_C7F15E.ʱ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1cb6: aastore
      // 1cb7: dup
      // 1cb8: sipush 4472
      // 1cbb: ldc2_w 8338610466178052616
      // 1cbe: lload 1
      // 1cbf: lxor
      // 1cc0: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc5: bipush 1
      // 1cc6: dup
      // 1cc7: pop2
      // 1cc8: aload 0
      // 1cc9: ldc2_w 6982224152728612024
      // 1ccc: lload 1
      // 1ccd: pop2
      // 1cce: pop2
      // 1ccf: getfield org/rusherhack/client/impl/Module_C7F15E.ю Lorg/rusherhack/client/api/setting/BindSetting;
      // 1cd2: aastore
      // 1cd3: ldc2_w 6987317791162155863
      // 1cd6: lload 1
      // 1cd7: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cdc: aload 0
      // 1cdd: ldc2_w 6980227140841288601
      // 1ce0: lload 1
      // 1ce1: pop2
      // 1ce2: pop2
      // 1ce3: getfield org/rusherhack/client/impl/Module_C7F15E.Û Lorg/rusherhack/core/setting/NullSetting;
      // 1ce6: bipush 5
      // 1ce7: bipush 1
      // 1ce8: dup
      // 1ce9: pop2
      // 1cea: anewarray 187
      // 1ced: bipush 1
      // 1cee: dup
      // 1cef: pop2
      // 1cf0: dup
      // 1cf1: bipush 3
      // 1cf2: bipush 3
      // 1cf3: ixor
      // 1cf4: bipush 1
      // 1cf5: dup
      // 1cf6: pop2
      // 1cf7: ldc2_w 6961348510356458995
      // 1cfa: lload 1
      // 1cfb: pop2
      // 1cfc: pop2
      // 1cfd: getstatic org/rusherhack/client/impl/Enum_99D23D.CONTROL Lorg/rusherhack/client/impl/Enum_99D23D;
      // 1d00: ldc2_w 6981978164938802220
      // 1d03: lload 1
      // 1d04: pop2
      // 1d05: pop2
      // 1d06: getfield org/rusherhack/client/impl/Enum_99D23D.acceleration Lorg/rusherhack/core/setting/BooleanSetting;
      // 1d09: aastore
      // 1d0a: dup
      // 1d0b: bipush 4
      // 1d0c: bipush 5
      // 1d0d: ixor
      // 1d0e: dup
      // 1d0f: dup
      // 1d10: pop2
      // 1d11: aload 0
      // 1d12: ldc2_w 6959713708529763774
      // 1d15: lload 1
      // 1d16: pop2
      // 1d17: pop2
      // 1d18: getfield org/rusherhack/client/impl/Module_C7F15E.Ժ Lorg/rusherhack/core/setting/NumberSetting;
      // 1d1b: aastore
      // 1d1c: dup
      // 1d1d: bipush 2
      // 1d1e: bipush 1
      // 1d1f: dup
      // 1d20: pop2
      // 1d21: aload 0
      // 1d22: ldc2_w 6981501704345911700
      // 1d25: lload 1
      // 1d26: pop2
      // 1d27: pop2
      // 1d28: getfield org/rusherhack/client/impl/Module_C7F15E.ɪ Lorg/rusherhack/core/setting/NumberSetting;
      // 1d2b: aastore
      // 1d2c: dup
      // 1d2d: bipush 3
      // 1d2e: bipush 1
      // 1d2f: dup
      // 1d30: pop2
      // 1d31: aload 0
      // 1d32: ldc2_w 6955750012048128990
      // 1d35: lload 1
      // 1d36: pop2
      // 1d37: pop2
      // 1d38: getfield org/rusherhack/client/impl/Module_C7F15E.Ҿ Lorg/rusherhack/core/setting/EnumSetting;
      // 1d3b: aastore
      // 1d3c: dup
      // 1d3d: bipush 4
      // 1d3e: bipush 1
      // 1d3f: dup
      // 1d40: pop2
      // 1d41: aload 0
      // 1d42: ldc2_w 6958164692852991102
      // 1d45: lload 1
      // 1d46: pop2
      // 1d47: pop2
      // 1d48: getfield org/rusherhack/client/impl/Module_C7F15E.ӵ Lorg/rusherhack/core/setting/NumberSetting;
      // 1d4b: aastore
      // 1d4c: ldc2_w 6987317791162155863
      // 1d4f: lload 1
      // 1d50: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d55: aload 0
      // 1d56: ldc2_w 6958455826613638788
      // 1d59: lload 1
      // 1d5a: pop2
      // 1d5b: pop2
      // 1d5c: getfield org/rusherhack/client/impl/Module_C7F15E.ώ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1d5f: bipush 1
      // 1d60: dup
      // 1d61: dup
      // 1d62: pop2
      // 1d63: anewarray 187
      // 1d66: bipush 1
      // 1d67: dup
      // 1d68: pop2
      // 1d69: dup
      // 1d6a: bipush 0
      // 1d6b: bipush 1
      // 1d6c: dup
      // 1d6d: pop2
      // 1d6e: aload 0
      // 1d6f: ldc2_w 6982491531250005954
      // 1d72: lload 1
      // 1d73: pop2
      // 1d74: pop2
      // 1d75: getfield org/rusherhack/client/impl/Module_C7F15E.ҋ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1d78: aastore
      // 1d79: ldc2_w 6987317791162155863
      // 1d7c: lload 1
      // 1d7d: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d82: aload 0
      // 1d83: ldc2_w 6961283206336644970
      // 1d86: lload 1
      // 1d87: pop2
      // 1d88: pop2
      // 1d89: getfield org/rusherhack/client/impl/Module_C7F15E.ԥ Lorg/rusherhack/core/setting/NullSetting;
      // 1d8c: bipush 4
      // 1d8d: bipush 1
      // 1d8e: dup
      // 1d8f: pop2
      // 1d90: anewarray 187
      // 1d93: bipush 1
      // 1d94: dup
      // 1d95: pop2
      // 1d96: dup
      // 1d97: bipush 0
      // 1d98: bipush 1
      // 1d99: dup
      // 1d9a: pop2
      // 1d9b: aload 0
      // 1d9c: ldc2_w 6958455826613638788
      // 1d9f: lload 1
      // 1da0: pop2
      // 1da1: pop2
      // 1da2: getfield org/rusherhack/client/impl/Module_C7F15E.ώ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1da5: aastore
      // 1da6: dup
      // 1da7: bipush 1
      // 1da8: dup
      // 1da9: dup
      // 1daa: pop2
      // 1dab: aload 0
      // 1dac: ldc2_w 6979260549291369345
      // 1daf: lload 1
      // 1db0: pop2
      // 1db1: pop2
      // 1db2: getfield org/rusherhack/client/impl/Module_C7F15E.ͼ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1db5: aastore
      // 1db6: dup
      // 1db7: bipush 2
      // 1db8: bipush 1
      // 1db9: dup
      // 1dba: pop2
      // 1dbb: aload 0
      // 1dbc: ldc2_w 6978764500817140863
      // 1dbf: lload 1
      // 1dc0: pop2
      // 1dc1: pop2
      // 1dc2: getfield org/rusherhack/client/impl/Module_C7F15E.å Lorg/rusherhack/core/setting/EnumSetting;
      // 1dc5: aastore
      // 1dc6: dup
      // 1dc7: bipush 3
      // 1dc8: bipush 1
      // 1dc9: dup
      // 1dca: pop2
      // 1dcb: aload 0
      // 1dcc: ldc2_w 6982970696517313582
      // 1dcf: lload 1
      // 1dd0: pop2
      // 1dd1: pop2
      // 1dd2: getfield org/rusherhack/client/impl/Module_C7F15E.Ɣ Lorg/rusherhack/core/setting/NumberSetting;
      // 1dd5: aastore
      // 1dd6: ldc2_w 6987317791162155863
      // 1dd9: lload 1
      // 1dda: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ddf: aload 0
      // 1de0: ldc2_w 6978371652727461798
      // 1de3: lload 1
      // 1de4: pop2
      // 1de5: pop2
      // 1de6: getfield org/rusherhack/client/impl/Module_C7F15E.ʂ Lorg/rusherhack/core/setting/NullSetting;
      // 1de9: bipush 5
      // 1dea: bipush 1
      // 1deb: dup
      // 1dec: pop2
      // 1ded: anewarray 187
      // 1df0: bipush 1
      // 1df1: dup
      // 1df2: pop2
      // 1df3: dup
      // 1df4: bipush 0
      // 1df5: bipush 1
      // 1df6: dup
      // 1df7: pop2
      // 1df8: ldc2_w 6960802984198408141
      // 1dfb: lload 1
      // 1dfc: pop2
      // 1dfd: pop2
      // 1dfe: getstatic org/rusherhack/client/impl/Enum_99D23D.PACKET Lorg/rusherhack/client/impl/Enum_99D23D;
      // 1e01: ldc2_w 6981978164938802220
      // 1e04: lload 1
      // 1e05: pop2
      // 1e06: pop2
      // 1e07: getfield org/rusherhack/client/impl/Enum_99D23D.acceleration Lorg/rusherhack/core/setting/BooleanSetting;
      // 1e0a: aastore
      // 1e0b: dup
      // 1e0c: bipush 1
      // 1e0d: dup
      // 1e0e: dup
      // 1e0f: pop2
      // 1e10: aload 0
      // 1e11: ldc2_w 6959145047584074244
      // 1e14: lload 1
      // 1e15: pop2
      // 1e16: pop2
      // 1e17: getfield org/rusherhack/client/impl/Module_C7F15E.ȩ Lorg/rusherhack/core/setting/NumberSetting;
      // 1e1a: aastore
      // 1e1b: dup
      // 1e1c: bipush 2
      // 1e1d: bipush 1
      // 1e1e: dup
      // 1e1f: pop2
      // 1e20: aload 0
      // 1e21: ldc2_w 6975912622434997884
      // 1e24: lload 1
      // 1e25: pop2
      // 1e26: pop2
      // 1e27: getfield org/rusherhack/client/impl/Module_C7F15E.Ȁ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1e2a: aastore
      // 1e2b: dup
      // 1e2c: bipush 3
      // 1e2d: bipush 1
      // 1e2e: dup
      // 1e2f: pop2
      // 1e30: aload 0
      // 1e31: ldc2_w 6982361673420401483
      // 1e34: lload 1
      // 1e35: pop2
      // 1e36: pop2
      // 1e37: getfield org/rusherhack/client/impl/Module_C7F15E.Ҵ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1e3a: aastore
      // 1e3b: dup
      // 1e3c: bipush 4
      // 1e3d: bipush 1
      // 1e3e: dup
      // 1e3f: pop2
      // 1e40: aload 0
      // 1e41: ldc2_w 6985946727677132045
      // 1e44: lload 1
      // 1e45: pop2
      // 1e46: pop2
      // 1e47: getfield org/rusherhack/client/impl/Module_C7F15E.С Lorg/rusherhack/core/setting/BooleanSetting;
      // 1e4a: aastore
      // 1e4b: ldc2_w 6987317791162155863
      // 1e4e: lload 1
      // 1e4f: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e54: aload 0
      // 1e55: ldc2_w 6955824073764381693
      // 1e58: lload 1
      // 1e59: pop2
      // 1e5a: pop2
      // 1e5b: getfield org/rusherhack/client/impl/Module_C7F15E.Ћ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1e5e: bipush 3
      // 1e5f: bipush 1
      // 1e60: dup
      // 1e61: pop2
      // 1e62: anewarray 187
      // 1e65: bipush 1
      // 1e66: dup
      // 1e67: pop2
      // 1e68: dup
      // 1e69: bipush 0
      // 1e6a: bipush 1
      // 1e6b: dup
      // 1e6c: pop2
      // 1e6d: aload 0
      // 1e6e: ldc2_w 6986163635229907458
      // 1e71: lload 1
      // 1e72: pop2
      // 1e73: pop2
      // 1e74: getfield org/rusherhack/client/impl/Module_C7F15E.է Lorg/rusherhack/core/setting/NumberSetting;
      // 1e77: aastore
      // 1e78: dup
      // 1e79: bipush 1
      // 1e7a: dup
      // 1e7b: dup
      // 1e7c: pop2
      // 1e7d: aload 0
      // 1e7e: ldc2_w 6979516217413500865
      // 1e81: lload 1
      // 1e82: pop2
      // 1e83: pop2
      // 1e84: getfield org/rusherhack/client/impl/Module_C7F15E.ι Lorg/rusherhack/core/setting/BooleanSetting;
      // 1e87: aastore
      // 1e88: dup
      // 1e89: bipush 2
      // 1e8a: bipush 1
      // 1e8b: dup
      // 1e8c: pop2
      // 1e8d: aload 0
      // 1e8e: ldc2_w 6988277640355168449
      // 1e91: lload 1
      // 1e92: pop2
      // 1e93: pop2
      // 1e94: getfield org/rusherhack/client/impl/Module_C7F15E.Ԋ Lorg/rusherhack/core/setting/NumberSetting;
      // 1e97: aastore
      // 1e98: ldc2_w 6987317791162155863
      // 1e9b: lload 1
      // 1e9c: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea1: aload 0
      // 1ea2: ldc2_w 6962776480820533773
      // 1ea5: lload 1
      // 1ea6: pop2
      // 1ea7: pop2
      // 1ea8: getfield org/rusherhack/client/impl/Module_C7F15E.È Lorg/rusherhack/core/setting/NullSetting;
      // 1eab: sipush 179
      // 1eae: ldc2_w 3648562033654440924
      // 1eb1: lload 1
      // 1eb2: lxor
      // 1eb3: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb8: bipush 1
      // 1eb9: dup
      // 1eba: pop2
      // 1ebb: anewarray 187
      // 1ebe: bipush 1
      // 1ebf: dup
      // 1ec0: pop2
      // 1ec1: dup
      // 1ec2: bipush 0
      // 1ec3: bipush 1
      // 1ec4: dup
      // 1ec5: pop2
      // 1ec6: aload 0
      // 1ec7: ldc2_w 6961990482311661550
      // 1eca: lload 1
      // 1ecb: pop2
      // 1ecc: pop2
      // 1ecd: getfield org/rusherhack/client/impl/Module_C7F15E.v Lorg/rusherhack/core/setting/NumberSetting;
      // 1ed0: aastore
      // 1ed1: dup
      // 1ed2: bipush 1
      // 1ed3: dup
      // 1ed4: dup
      // 1ed5: pop2
      // 1ed6: aload 0
      // 1ed7: ldc2_w 6985800216515544276
      // 1eda: lload 1
      // 1edb: pop2
      // 1edc: pop2
      // 1edd: getfield org/rusherhack/client/impl/Module_C7F15E.Ӿ Lorg/rusherhack/core/setting/NumberSetting;
      // 1ee0: aastore
      // 1ee1: dup
      // 1ee2: bipush 2
      // 1ee3: bipush 1
      // 1ee4: dup
      // 1ee5: pop2
      // 1ee6: aload 0
      // 1ee7: ldc2_w 6985720808303292232
      // 1eea: lload 1
      // 1eeb: pop2
      // 1eec: pop2
      // 1eed: getfield org/rusherhack/client/impl/Module_C7F15E.ӑ Lorg/rusherhack/core/setting/NumberSetting;
      // 1ef0: aastore
      // 1ef1: dup
      // 1ef2: bipush 3
      // 1ef3: bipush 1
      // 1ef4: dup
      // 1ef5: pop2
      // 1ef6: aload 0
      // 1ef7: ldc2_w 6957143914731841534
      // 1efa: lload 1
      // 1efb: pop2
      // 1efc: pop2
      // 1efd: getfield org/rusherhack/client/impl/Module_C7F15E.Ռ Lorg/rusherhack/core/setting/NumberSetting;
      // 1f00: aastore
      // 1f01: dup
      // 1f02: bipush 4
      // 1f03: bipush 1
      // 1f04: dup
      // 1f05: pop2
      // 1f06: aload 0
      // 1f07: ldc2_w 6977942720892838709
      // 1f0a: lload 1
      // 1f0b: pop2
      // 1f0c: pop2
      // 1f0d: getfield org/rusherhack/client/impl/Module_C7F15E.Ʈ Lorg/rusherhack/core/setting/NumberSetting;
      // 1f10: aastore
      // 1f11: dup
      // 1f12: bipush 5
      // 1f13: bipush 1
      // 1f14: dup
      // 1f15: pop2
      // 1f16: aload 0
      // 1f17: ldc2_w 6955824073764381693
      // 1f1a: lload 1
      // 1f1b: pop2
      // 1f1c: pop2
      // 1f1d: getfield org/rusherhack/client/impl/Module_C7F15E.Ћ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1f20: aastore
      // 1f21: ldc2_w 6987317791162155863
      // 1f24: lload 1
      // 1f25: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2a: aload 0
      // 1f2b: ldc2_w 6984542755231188584
      // 1f2e: lload 1
      // 1f2f: pop2
      // 1f30: pop2
      // 1f31: getfield org/rusherhack/client/impl/Module_C7F15E.ʪ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1f34: bipush 2
      // 1f35: bipush 1
      // 1f36: dup
      // 1f37: pop2
      // 1f38: anewarray 187
      // 1f3b: bipush 1
      // 1f3c: dup
      // 1f3d: pop2
      // 1f3e: dup
      // 1f3f: bipush 0
      // 1f40: bipush 1
      // 1f41: dup
      // 1f42: pop2
      // 1f43: aload 0
      // 1f44: ldc2_w 6981400597266315991
      // 1f47: lload 1
      // 1f48: pop2
      // 1f49: pop2
      // 1f4a: getfield org/rusherhack/client/impl/Module_C7F15E.Ж Lorg/rusherhack/core/setting/NumberSetting;
      // 1f4d: aastore
      // 1f4e: dup
      // 1f4f: bipush 1
      // 1f50: dup
      // 1f51: dup
      // 1f52: pop2
      // 1f53: aload 0
      // 1f54: ldc2_w 6962626700828158368
      // 1f57: lload 1
      // 1f58: pop2
      // 1f59: pop2
      // 1f5a: getfield org/rusherhack/client/impl/Module_C7F15E.ճ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1f5d: aastore
      // 1f5e: ldc2_w 6987317791162155863
      // 1f61: lload 1
      // 1f62: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f67: aload 0
      // 1f68: ldc2_w 6985409323379173082
      // 1f6b: lload 1
      // 1f6c: pop2
      // 1f6d: pop2
      // 1f6e: getfield org/rusherhack/client/impl/Module_C7F15E.ǩ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1f71: bipush 1
      // 1f72: dup
      // 1f73: dup
      // 1f74: pop2
      // 1f75: anewarray 187
      // 1f78: bipush 1
      // 1f79: dup
      // 1f7a: pop2
      // 1f7b: dup
      // 1f7c: bipush 0
      // 1f7d: bipush 1
      // 1f7e: dup
      // 1f7f: pop2
      // 1f80: aload 0
      // 1f81: ldc2_w 6962260781887335627
      // 1f84: lload 1
      // 1f85: pop2
      // 1f86: pop2
      // 1f87: getfield org/rusherhack/client/impl/Module_C7F15E.t Lorg/rusherhack/core/setting/NumberSetting;
      // 1f8a: aastore
      // 1f8b: ldc2_w 6987317791162155863
      // 1f8e: lload 1
      // 1f8f: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f94: aload 0
      // 1f95: ldc2_w 6987897678799287956
      // 1f98: lload 1
      // 1f99: pop2
      // 1f9a: pop2
      // 1f9b: getfield org/rusherhack/client/impl/Module_C7F15E.Ę Lorg/rusherhack/core/setting/BooleanSetting;
      // 1f9e: bipush 5
      // 1f9f: bipush 1
      // 1fa0: dup
      // 1fa1: pop2
      // 1fa2: anewarray 187
      // 1fa5: bipush 1
      // 1fa6: dup
      // 1fa7: pop2
      // 1fa8: dup
      // 1fa9: bipush 0
      // 1faa: bipush 1
      // 1fab: dup
      // 1fac: pop2
      // 1fad: aload 0
      // 1fae: ldc2_w 6960919778534742060
      // 1fb1: lload 1
      // 1fb2: pop2
      // 1fb3: pop2
      // 1fb4: getfield org/rusherhack/client/impl/Module_C7F15E.շ Lorg/rusherhack/core/setting/EnumSetting;
      // 1fb7: aastore
      // 1fb8: dup
      // 1fb9: bipush 1
      // 1fba: dup
      // 1fbb: dup
      // 1fbc: pop2
      // 1fbd: aload 0
      // 1fbe: ldc2_w 6977384072338386534
      // 1fc1: lload 1
      // 1fc2: pop2
      // 1fc3: pop2
      // 1fc4: getfield org/rusherhack/client/impl/Module_C7F15E.ɧ Lorg/rusherhack/core/setting/NumberSetting;
      // 1fc7: aastore
      // 1fc8: dup
      // 1fc9: bipush 2
      // 1fca: bipush 1
      // 1fcb: dup
      // 1fcc: pop2
      // 1fcd: aload 0
      // 1fce: ldc2_w 6983454422838018333
      // 1fd1: lload 1
      // 1fd2: pop2
      // 1fd3: pop2
      // 1fd4: getfield org/rusherhack/client/impl/Module_C7F15E.Ӌ Lorg/rusherhack/core/setting/NumberSetting;
      // 1fd7: aastore
      // 1fd8: dup
      // 1fd9: bipush 3
      // 1fda: bipush 1
      // 1fdb: dup
      // 1fdc: pop2
      // 1fdd: aload 0
      // 1fde: ldc2_w 6988222855100788231
      // 1fe1: lload 1
      // 1fe2: pop2
      // 1fe3: pop2
      // 1fe4: getfield org/rusherhack/client/impl/Module_C7F15E.Ͷ Lorg/rusherhack/core/setting/NumberSetting;
      // 1fe7: aastore
      // 1fe8: dup
      // 1fe9: bipush 4
      // 1fea: bipush 1
      // 1feb: dup
      // 1fec: pop2
      // 1fed: aload 0
      // 1fee: ldc2_w 6986049711928289571
      // 1ff1: lload 1
      // 1ff2: pop2
      // 1ff3: pop2
      // 1ff4: getfield org/rusherhack/client/impl/Module_C7F15E.ȏ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1ff7: aastore
      // 1ff8: ldc2_w 6987317791162155863
      // 1ffb: lload 1
      // 1ffc: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2001: aload 0
      // 2002: ldc2_w 6962684073644640952
      // 2005: lload 1
      // 2006: pop2
      // 2007: pop2
      // 2008: getfield org/rusherhack/client/impl/Module_C7F15E.Ѻ Lorg/rusherhack/core/setting/BooleanSetting;
      // 200b: bipush 1
      // 200c: dup
      // 200d: dup
      // 200e: pop2
      // 200f: anewarray 187
      // 2012: bipush 1
      // 2013: dup
      // 2014: pop2
      // 2015: dup
      // 2016: bipush 0
      // 2017: bipush 1
      // 2018: dup
      // 2019: pop2
      // 201a: aload 0
      // 201b: ldc2_w 6981176540986332053
      // 201e: lload 1
      // 201f: pop2
      // 2020: pop2
      // 2021: getfield org/rusherhack/client/impl/Module_C7F15E.Ҁ Lorg/rusherhack/core/setting/BooleanSetting;
      // 2024: aastore
      // 2025: ldc2_w 6987317791162155863
      // 2028: lload 1
      // 2029: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202e: aload 0
      // 202f: ldc2_w 6984832523991904641
      // 2032: lload 1
      // 2033: pop2
      // 2034: pop2
      // 2035: getfield org/rusherhack/client/impl/Module_C7F15E.ɜ Lorg/rusherhack/core/setting/NullSetting;
      // 2038: sipush 9482
      // 203b: ldc2_w 1667475972639753824
      // 203e: lload 1
      // 203f: lxor
      // 2040: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2045: bipush 1
      // 2046: dup
      // 2047: pop2
      // 2048: anewarray 187
      // 204b: bipush 1
      // 204c: dup
      // 204d: pop2
      // 204e: dup
      // 204f: bipush 0
      // 2050: bipush 1
      // 2051: dup
      // 2052: pop2
      // 2053: ldc2_w 6958492811805413576
      // 2056: lload 1
      // 2057: pop2
      // 2058: pop2
      // 2059: getstatic org/rusherhack/client/impl/Enum_99D23D.BOUNCE Lorg/rusherhack/client/impl/Enum_99D23D;
      // 205c: ldc2_w 6981978164938802220
      // 205f: lload 1
      // 2060: pop2
      // 2061: pop2
      // 2062: getfield org/rusherhack/client/impl/Enum_99D23D.acceleration Lorg/rusherhack/core/setting/BooleanSetting;
      // 2065: aastore
      // 2066: dup
      // 2067: bipush 1
      // 2068: dup
      // 2069: dup
      // 206a: pop2
      // 206b: aload 0
      // 206c: ldc2_w 6984542755231188584
      // 206f: lload 1
      // 2070: pop2
      // 2071: pop2
      // 2072: getfield org/rusherhack/client/impl/Module_C7F15E.ʪ Lorg/rusherhack/core/setting/BooleanSetting;
      // 2075: aastore
      // 2076: dup
      // 2077: bipush 2
      // 2078: bipush 1
      // 2079: dup
      // 207a: pop2
      // 207b: aload 0
      // 207c: ldc2_w 6985409323379173082
      // 207f: lload 1
      // 2080: pop2
      // 2081: pop2
      // 2082: getfield org/rusherhack/client/impl/Module_C7F15E.ǩ Lorg/rusherhack/core/setting/BooleanSetting;
      // 2085: aastore
      // 2086: dup
      // 2087: bipush 3
      // 2088: bipush 1
      // 2089: dup
      // 208a: pop2
      // 208b: aload 0
      // 208c: ldc2_w 6959937253968332957
      // 208f: lload 1
      // 2090: pop2
      // 2091: pop2
      // 2092: getfield org/rusherhack/client/impl/Module_C7F15E.Ƿ Lorg/rusherhack/core/setting/BooleanSetting;
      // 2095: aastore
      // 2096: dup
      // 2097: bipush 4
      // 2098: bipush 1
      // 2099: dup
      // 209a: pop2
      // 209b: aload 0
      // 209c: ldc2_w 6987897678799287956
      // 209f: lload 1
      // 20a0: pop2
      // 20a1: pop2
      // 20a2: getfield org/rusherhack/client/impl/Module_C7F15E.Ę Lorg/rusherhack/core/setting/BooleanSetting;
      // 20a5: aastore
      // 20a6: dup
      // 20a7: bipush 5
      // 20a8: bipush 1
      // 20a9: dup
      // 20aa: pop2
      // 20ab: aload 0
      // 20ac: ldc2_w 6957728534482273727
      // 20af: lload 1
      // 20b0: pop2
      // 20b1: pop2
      // 20b2: getfield org/rusherhack/client/impl/Module_C7F15E.ϫ Lorg/rusherhack/core/setting/BooleanSetting;
      // 20b5: aastore
      // 20b6: dup
      // 20b7: sipush 179
      // 20ba: ldc2_w 3648562033654440924
      // 20bd: lload 1
      // 20be: lxor
      // 20bf: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c4: bipush 1
      // 20c5: dup
      // 20c6: pop2
      // 20c7: aload 0
      // 20c8: ldc2_w 6987597693164491955
      // 20cb: lload 1
      // 20cc: pop2
      // 20cd: pop2
      // 20ce: getfield org/rusherhack/client/impl/Module_C7F15E.ò Lorg/rusherhack/core/setting/BooleanSetting;
      // 20d1: aastore
      // 20d2: dup
      // 20d3: sipush 4472
      // 20d6: ldc2_w 8338610466178052616
      // 20d9: lload 1
      // 20da: lxor
      // 20db: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20e0: bipush 1
      // 20e1: dup
      // 20e2: pop2
      // 20e3: aload 0
      // 20e4: ldc2_w 6962684073644640952
      // 20e7: lload 1
      // 20e8: pop2
      // 20e9: pop2
      // 20ea: getfield org/rusherhack/client/impl/Module_C7F15E.Ѻ Lorg/rusherhack/core/setting/BooleanSetting;
      // 20ed: aastore
      // 20ee: ldc2_w 6987317791162155863
      // 20f1: lload 1
      // 20f2: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20f7: aload 0
      // 20f8: sipush 31057
      // 20fb: ldc2_w 6240217024294476331
      // 20fe: lload 1
      // 20ff: lxor
      // 2100: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2105: bipush 1
      // 2106: dup
      // 2107: pop2
      // 2108: anewarray 187
      // 210b: bipush 1
      // 210c: dup
      // 210d: pop2
      // 210e: dup
      // 210f: bipush 0
      // 2110: bipush 1
      // 2111: dup
      // 2112: pop2
      // 2113: aload 0
      // 2114: ldc2_w 6959967424496405733
      // 2117: lload 1
      // 2118: pop2
      // 2119: pop2
      // 211a: getfield org/rusherhack/client/impl/Module_C7F15E.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 211d: aastore
      // 211e: dup
      // 211f: bipush 1
      // 2120: dup
      // 2121: dup
      // 2122: pop2
      // 2123: aload 0
      // 2124: ldc2_w 6981777039396644219
      // 2127: lload 1
      // 2128: pop2
      // 2129: pop2
      // 212a: getfield org/rusherhack/client/impl/Module_C7F15E.Т Lorg/rusherhack/core/setting/BooleanSetting;
      // 212d: aastore
      // 212e: dup
      // 212f: bipush 2
      // 2130: bipush 1
      // 2131: dup
      // 2132: pop2
      // 2133: aload 0
      // 2134: ldc2_w 6983262226190983948
      // 2137: lload 1
      // 2138: pop2
      // 2139: pop2
      // 213a: getfield org/rusherhack/client/impl/Module_C7F15E.Ә Lorg/rusherhack/core/setting/BooleanSetting;
      // 213d: aastore
      // 213e: dup
      // 213f: bipush 3
      // 2140: bipush 1
      // 2141: dup
      // 2142: pop2
      // 2143: aload 0
      // 2144: ldc2_w 6960536800424651956
      // 2147: lload 1
      // 2148: pop2
      // 2149: pop2
      // 214a: getfield org/rusherhack/client/impl/Module_C7F15E.Ҋ Lorg/rusherhack/core/setting/BooleanSetting;
      // 214d: aastore
      // 214e: dup
      // 214f: bipush 4
      // 2150: bipush 1
      // 2151: dup
      // 2152: pop2
      // 2153: aload 0
      // 2154: ldc2_w 6980227140841288601
      // 2157: lload 1
      // 2158: pop2
      // 2159: pop2
      // 215a: getfield org/rusherhack/client/impl/Module_C7F15E.Û Lorg/rusherhack/core/setting/NullSetting;
      // 215d: aastore
      // 215e: dup
      // 215f: bipush 5
      // 2160: bipush 1
      // 2161: dup
      // 2162: pop2
      // 2163: aload 0
      // 2164: ldc2_w 6961283206336644970
      // 2167: lload 1
      // 2168: pop2
      // 2169: pop2
      // 216a: getfield org/rusherhack/client/impl/Module_C7F15E.ԥ Lorg/rusherhack/core/setting/NullSetting;
      // 216d: aastore
      // 216e: dup
      // 216f: sipush 179
      // 2172: ldc2_w 3648562033654440924
      // 2175: lload 1
      // 2176: lxor
      // 2177: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 217c: bipush 1
      // 217d: dup
      // 217e: pop2
      // 217f: aload 0
      // 2180: ldc2_w 6980964131860136048
      // 2183: lload 1
      // 2184: pop2
      // 2185: pop2
      // 2186: getfield org/rusherhack/client/impl/Module_C7F15E.ϝ Lorg/rusherhack/core/setting/NullSetting;
      // 2189: aastore
      // 218a: dup
      // 218b: sipush 4472
      // 218e: ldc2_w 8338610466178052616
      // 2191: lload 1
      // 2192: lxor
      // 2193: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2198: bipush 1
      // 2199: dup
      // 219a: pop2
      // 219b: aload 0
      // 219c: ldc2_w 6978371652727461798
      // 219f: lload 1
      // 21a0: pop2
      // 21a1: pop2
      // 21a2: getfield org/rusherhack/client/impl/Module_C7F15E.ʂ Lorg/rusherhack/core/setting/NullSetting;
      // 21a5: aastore
      // 21a6: dup
      // 21a7: sipush 9482
      // 21aa: ldc2_w 1667475972639753824
      // 21ad: lload 1
      // 21ae: lxor
      // 21af: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b4: bipush 1
      // 21b5: dup
      // 21b6: pop2
      // 21b7: aload 0
      // 21b8: ldc2_w 6962776480820533773
      // 21bb: lload 1
      // 21bc: pop2
      // 21bd: pop2
      // 21be: getfield org/rusherhack/client/impl/Module_C7F15E.È Lorg/rusherhack/core/setting/NullSetting;
      // 21c1: aastore
      // 21c2: dup
      // 21c3: sipush 2508
      // 21c6: ldc2_w 8993559664712919726
      // 21c9: lload 1
      // 21ca: lxor
      // 21cb: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d0: bipush 1
      // 21d1: dup
      // 21d2: pop2
      // 21d3: aload 0
      // 21d4: ldc2_w 6984832523991904641
      // 21d7: lload 1
      // 21d8: pop2
      // 21d9: pop2
      // 21da: getfield org/rusherhack/client/impl/Module_C7F15E.ɜ Lorg/rusherhack/core/setting/NullSetting;
      // 21dd: aastore
      // 21de: dup
      // 21df: bipush 92
      // 21e1: ldc2_w 8185240067629458231
      // 21e4: lload 1
      // 21e5: lxor
      // 21e6: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21eb: bipush 1
      // 21ec: dup
      // 21ed: pop2
      // 21ee: aload 0
      // 21ef: ldc2_w 6985469592274870239
      // 21f2: lload 1
      // 21f3: pop2
      // 21f4: pop2
      // 21f5: getfield org/rusherhack/client/impl/Module_C7F15E.ʌ Lorg/rusherhack/core/setting/BooleanSetting;
      // 21f8: aastore
      // 21f9: ldc2_w 6982065476151744560
      // 21fc: lload 1
      // 21fd: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2202: aload 3
      // 2203: ifnull 23ca
      // 2206: ldc2_w 6975799065008836489
      // 2209: lload 1
      // 220a: pop2
      // 220b: pop2
      // 220c: getstatic org/rusherhack/client/џ.Ƴ Z
      // 220f: ifeq 23ee
      // 2212: goto 2222
      // 2215: ldc2_w 6961686918975704152
      // 2218: lload 1
      // 2219: pop2
      // 221a: pop2
      // 221b: checkcast java/lang/MatchException
      // 221e: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2221: athrow
      // 2222: ldc2_w 6979679172731132802
      // 2225: lload 1
      // 2226: pop2
      // 2227: pop2
      // 2228: getstatic org/rusherhack/client/џ.Վ Lorg/rusherhack/core/event/EventBus;
      // 222b: ldc2_w 6979987968942743249
      // 222e: lload 1
      // 222f: pop2
      // 2230: pop2
      // 2231: getstatic org/rusherhack/client/impl/ɤ.Ъ Lorg/rusherhack/client/impl/ɤ;
      // 2234: ldc2_w 6980385572134710722
      // 2237: lload 1
      // 2238: pop2
      // 2239: pop2
      // 223a: invokevirtual org/rusherhack/core/event/EventBus.subscribe (Ljava/lang/Object;)V
      // 223d: aload 0
      // 223e: ldc2_w 6984626567415375245
      // 2241: lload 1
      // 2242: pop2
      // 2243: pop2
      // 2244: getfield org/rusherhack/client/impl/Module_C7F15E.Ʋ Lorg/rusherhack/core/setting/BooleanSetting;
      // 2247: bipush 1
      // 2248: dup
      // 2249: dup
      // 224a: pop2
      // 224b: anewarray 187
      // 224e: bipush 1
      // 224f: dup
      // 2250: pop2
      // 2251: dup
      // 2252: bipush 0
      // 2253: bipush 1
      // 2254: dup
      // 2255: pop2
      // 2256: aload 0
      // 2257: ldc2_w 6976372078290143767
      // 225a: lload 1
      // 225b: pop2
      // 225c: pop2
      // 225d: getfield org/rusherhack/client/impl/Module_C7F15E.Ε Lorg/rusherhack/core/setting/NumberSetting;
      // 2260: aastore
      // 2261: ldc2_w 6987317791162155863
      // 2264: lload 1
      // 2265: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226a: aload 0
      // 226b: ldc2_w 6978636023181399758
      // 226e: lload 1
      // 226f: pop2
      // 2270: pop2
      // 2271: getfield org/rusherhack/client/impl/Module_C7F15E.Ǚ Lorg/rusherhack/core/setting/BooleanSetting;
      // 2274: bipush 1
      // 2275: dup
      // 2276: dup
      // 2277: pop2
      // 2278: anewarray 187
      // 227b: bipush 1
      // 227c: dup
      // 227d: pop2
      // 227e: dup
      // 227f: bipush 0
      // 2280: bipush 1
      // 2281: dup
      // 2282: pop2
      // 2283: aload 0
      // 2284: ldc2_w 6988496117596293552
      // 2287: lload 1
      // 2288: pop2
      // 2289: pop2
      // 228a: getfield org/rusherhack/client/impl/Module_C7F15E.ф Lorg/rusherhack/core/setting/NumberSetting;
      // 228d: aastore
      // 228e: ldc2_w 6987317791162155863
      // 2291: lload 1
      // 2292: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2297: aload 0
      // 2298: ldc2_w 6977611893664900098
      // 229b: lload 1
      // 229c: pop2
      // 229d: pop2
      // 229e: getfield org/rusherhack/client/impl/Module_C7F15E.ʩ Lorg/rusherhack/core/setting/BooleanSetting;
      // 22a1: bipush 1
      // 22a2: dup
      // 22a3: dup
      // 22a4: pop2
      // 22a5: anewarray 187
      // 22a8: bipush 1
      // 22a9: dup
      // 22aa: pop2
      // 22ab: dup
      // 22ac: bipush 0
      // 22ad: bipush 1
      // 22ae: dup
      // 22af: pop2
      // 22b0: aload 0
      // 22b1: ldc2_w 6977310375737727731
      // 22b4: lload 1
      // 22b5: pop2
      // 22b6: pop2
      // 22b7: getfield org/rusherhack/client/impl/Module_C7F15E.ɲ Lorg/rusherhack/core/setting/NumberSetting;
      // 22ba: aastore
      // 22bb: ldc2_w 6987317791162155863
      // 22be: lload 1
      // 22bf: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22c4: aload 0
      // 22c5: ldc2_w 6982779136774008834
      // 22c8: lload 1
      // 22c9: pop2
      // 22ca: pop2
      // 22cb: getfield org/rusherhack/client/impl/Module_C7F15E.Ѓ Lorg/rusherhack/core/setting/NullSetting;
      // 22ce: bipush 5
      // 22cf: bipush 1
      // 22d0: dup
      // 22d1: pop2
      // 22d2: anewarray 187
      // 22d5: bipush 1
      // 22d6: dup
      // 22d7: pop2
      // 22d8: dup
      // 22d9: bipush 0
      // 22da: bipush 1
      // 22db: dup
      // 22dc: pop2
      // 22dd: aload 0
      // 22de: ldc2_w 6989425592373576982
      // 22e1: lload 1
      // 22e2: pop2
      // 22e3: pop2
      // 22e4: getfield org/rusherhack/client/impl/Module_C7F15E.ų Lorg/rusherhack/core/setting/BooleanSetting;
      // 22e7: aastore
      // 22e8: dup
      // 22e9: bipush 1
      // 22ea: dup
      // 22eb: dup
      // 22ec: pop2
      // 22ed: aload 0
      // 22ee: ldc2_w 6987057256615838707
      // 22f1: lload 1
      // 22f2: pop2
      // 22f3: pop2
      // 22f4: getfield org/rusherhack/client/impl/Module_C7F15E.ԏ Lorg/rusherhack/core/setting/BooleanSetting;
      // 22f7: aastore
      // 22f8: dup
      // 22f9: bipush 2
      // 22fa: bipush 1
      // 22fb: dup
      // 22fc: pop2
      // 22fd: aload 0
      // 22fe: ldc2_w 6954638478207472879
      // 2301: lload 1
      // 2302: pop2
      // 2303: pop2
      // 2304: getfield org/rusherhack/client/impl/Module_C7F15E.ͽ Lorg/rusherhack/core/setting/NumberSetting;
      // 2307: aastore
      // 2308: dup
      // 2309: bipush 3
      // 230a: bipush 1
      // 230b: dup
      // 230c: pop2
      // 230d: aload 0
      // 230e: ldc2_w 6954022514882066056
      // 2311: lload 1
      // 2312: pop2
      // 2313: pop2
      // 2314: getfield org/rusherhack/client/impl/Module_C7F15E.Ƽ Lorg/rusherhack/core/setting/NumberSetting;
      // 2317: aastore
      // 2318: dup
      // 2319: bipush 4
      // 231a: bipush 1
      // 231b: dup
      // 231c: pop2
      // 231d: aload 0
      // 231e: ldc2_w 6976171105328117255
      // 2321: lload 1
      // 2322: pop2
      // 2323: pop2
      // 2324: getfield org/rusherhack/client/impl/Module_C7F15E.ћ Lorg/rusherhack/core/setting/NumberSetting;
      // 2327: aastore
      // 2328: ldc2_w 6987317791162155863
      // 232b: lload 1
      // 232c: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2331: aload 0
      // 2332: ldc2_w 6984693743989925842
      // 2335: lload 1
      // 2336: pop2
      // 2337: pop2
      // 2338: getfield org/rusherhack/client/impl/Module_C7F15E.Η Lorg/rusherhack/core/setting/BooleanSetting;
      // 233b: sipush 179
      // 233e: ldc2_w 3648562033654440924
      // 2341: lload 1
      // 2342: lxor
      // 2343: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2348: bipush 1
      // 2349: dup
      // 234a: pop2
      // 234b: anewarray 187
      // 234e: bipush 1
      // 234f: dup
      // 2350: pop2
      // 2351: dup
      // 2352: bipush 0
      // 2353: bipush 1
      // 2354: dup
      // 2355: pop2
      // 2356: aload 0
      // 2357: ldc2_w 6982779136774008834
      // 235a: lload 1
      // 235b: pop2
      // 235c: pop2
      // 235d: getfield org/rusherhack/client/impl/Module_C7F15E.Ѓ Lorg/rusherhack/core/setting/NullSetting;
      // 2360: aastore
      // 2361: dup
      // 2362: bipush 1
      // 2363: dup
      // 2364: dup
      // 2365: pop2
      // 2366: aload 0
      // 2367: ldc2_w 6985522242080545090
      // 236a: lload 1
      // 236b: pop2
      // 236c: pop2
      // 236d: getfield org/rusherhack/client/impl/Module_C7F15E.ě Lorg/rusherhack/core/setting/NumberSetting;
      // 2370: aastore
      // 2371: dup
      // 2372: bipush 2
      // 2373: bipush 1
      // 2374: dup
      // 2375: pop2
      // 2376: aload 0
      // 2377: ldc2_w 6982564885494137885
      // 237a: lload 1
      // 237b: pop2
      // 237c: pop2
      // 237d: getfield org/rusherhack/client/impl/Module_C7F15E.Ư Lorg/rusherhack/core/setting/BooleanSetting;
      // 2380: aastore
      // 2381: dup
      // 2382: bipush 3
      // 2383: bipush 1
      // 2384: dup
      // 2385: pop2
      // 2386: aload 0
      // 2387: ldc2_w 6984626567415375245
      // 238a: lload 1
      // 238b: pop2
      // 238c: pop2
      // 238d: getfield org/rusherhack/client/impl/Module_C7F15E.Ʋ Lorg/rusherhack/core/setting/BooleanSetting;
      // 2390: aastore
      // 2391: dup
      // 2392: bipush 4
      // 2393: bipush 1
      // 2394: dup
      // 2395: pop2
      // 2396: aload 0
      // 2397: ldc2_w 6978636023181399758
      // 239a: lload 1
      // 239b: pop2
      // 239c: pop2
      // 239d: getfield org/rusherhack/client/impl/Module_C7F15E.Ǚ Lorg/rusherhack/core/setting/BooleanSetting;
      // 23a0: aastore
      // 23a1: dup
      // 23a2: bipush 5
      // 23a3: bipush 1
      // 23a4: dup
      // 23a5: pop2
      // 23a6: aload 0
      // 23a7: ldc2_w 6977611893664900098
      // 23aa: lload 1
      // 23ab: pop2
      // 23ac: pop2
      // 23ad: getfield org/rusherhack/client/impl/Module_C7F15E.ʩ Lorg/rusherhack/core/setting/BooleanSetting;
      // 23b0: aastore
      // 23b1: ldc2_w 6987317791162155863
      // 23b4: lload 1
      // 23b5: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23ba: goto 23ca
      // 23bd: ldc2_w 6961686918975704152
      // 23c0: lload 1
      // 23c1: pop2
      // 23c2: pop2
      // 23c3: checkcast java/lang/MatchException
      // 23c6: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 23c9: athrow
      // 23ca: aload 0
      // 23cb: bipush 1
      // 23cc: dup
      // 23cd: dup
      // 23ce: pop2
      // 23cf: anewarray 187
      // 23d2: bipush 1
      // 23d3: dup
      // 23d4: pop2
      // 23d5: dup
      // 23d6: bipush 0
      // 23d7: bipush 1
      // 23d8: dup
      // 23d9: pop2
      // 23da: aload 0
      // 23db: ldc2_w 6984693743989925842
      // 23de: lload 1
      // 23df: pop2
      // 23e0: pop2
      // 23e1: getfield org/rusherhack/client/impl/Module_C7F15E.Η Lorg/rusherhack/core/setting/BooleanSetting;
      // 23e4: aastore
      // 23e5: ldc2_w 6982065476151744560
      // 23e8: lload 1
      // 23e9: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23ee: aload 3
      // 23ef: ifnonnull 2429
      // 23f2: ldc2_w 6955609978118788799
      // 23f5: lload 1
      // 23f6: pop2
      // 23f7: pop2
      // 23f8: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 23fb: ifeq 241f
      // 23fe: goto 240e
      // 2401: ldc2_w 6961686918975704152
      // 2404: lload 1
      // 2405: pop2
      // 2406: pop2
      // 2407: checkcast java/lang/MatchException
      // 240a: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 240d: athrow
      // 240e: bipush 0
      // 240f: goto 2420
      // 2412: ldc2_w 6961686918975704152
      // 2415: lload 1
      // 2416: pop2
      // 2417: pop2
      // 2418: checkcast java/lang/MatchException
      // 241b: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 241e: athrow
      // 241f: bipush 1
      // 2420: ldc2_w 6956903332676277090
      // 2423: lload 1
      // 2424: pop2
      // 2425: pop2
      // 2426: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 2429: return
   }

   public static boolean Ƣ(boolean param0, boolean param1, boolean param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_C7F15E.a J
      // 003: ldc2_w 134501556430569
      // 006: lxor
      // 007: lstore 4
      // 009: iload 0
      // 00a: iload 1
      // 00b: istore 0
      // 00c: istore 1
      // 00d: ldc2_w 7023134401688821463
      // 010: lload 4
      // 012: pop2
      // 013: pop2
      // 014: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 017: ldc2_w 7001769554284403158
      // 01a: lload 4
      // 01c: pop2
      // 01d: pop2
      // 01e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 021: ldc2_w 7018230448596063680
      // 024: lload 4
      // 026: pop2
      // 027: pop2
      // 028: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 02b: ldc2_w 6997001463907468695
      // 02e: lload 4
      // 030: pop2
      // 031: pop2
      // 032: getstatic net/minecraft/class_1304.field_6174 Lnet/minecraft/class_1304;
      // 035: ldc2_w 6995587761412921357
      // 038: lload 4
      // 03a: pop2
      // 03b: pop2
      // 03c: checkcast net/minecraft/class_1304
      // 03f: invokevirtual net/minecraft/class_1309.method_6118 (Lnet/minecraft/class_1304;)Lnet/minecraft/class_1799;
      // 042: astore 7
      // 044: astore 6
      // 046: iload 1
      // 047: aload 6
      // 049: ifnull 0d7
      // 04c: ifne 0a8
      // 04f: goto 060
      // 052: ldc2_w 7023813110628994493
      // 055: lload 4
      // 057: pop2
      // 058: pop2
      // 059: checkcast java/lang/MatchException
      // 05c: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 05f: athrow
      // 060: ldc2_w 7001769554284403158
      // 063: lload 4
      // 065: pop2
      // 066: pop2
      // 067: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 06a: ldc2_w 7018230448596063680
      // 06d: lload 4
      // 06f: pop2
      // 070: pop2
      // 071: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 074: ldc2_w 6994377122880612691
      // 077: lload 4
      // 079: pop2
      // 07a: pop2
      // 07b: invokevirtual net/minecraft/class_1297.method_24828 ()Z
      // 07e: aload 6
      // 080: ifnull 226
      // 083: goto 094
      // 086: ldc2_w 7023813110628994493
      // 089: lload 4
      // 08b: pop2
      // 08c: pop2
      // 08d: checkcast java/lang/MatchException
      // 090: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 093: athrow
      // 094: ifne 225
      // 097: goto 0a8
      // 09a: ldc2_w 7023813110628994493
      // 09d: lload 4
      // 09f: pop2
      // 0a0: pop2
      // 0a1: checkcast java/lang/MatchException
      // 0a4: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a7: athrow
      // 0a8: ldc2_w 7001769554284403158
      // 0ab: lload 4
      // 0ad: pop2
      // 0ae: pop2
      // 0af: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0b2: ldc2_w 7018230448596063680
      // 0b5: lload 4
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0bc: ldc2_w 6991899911333710687
      // 0bf: lload 4
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: invokevirtual net/minecraft/class_1297.method_5765 ()Z
      // 0c6: goto 0d7
      // 0c9: ldc2_w 7023813110628994493
      // 0cc: lload 4
      // 0ce: pop2
      // 0cf: pop2
      // 0d0: checkcast java/lang/MatchException
      // 0d3: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d6: athrow
      // 0d7: aload 6
      // 0d9: ifnull 226
      // 0dc: ifne 225
      // 0df: goto 0f0
      // 0e2: ldc2_w 7023813110628994493
      // 0e5: lload 4
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: checkcast java/lang/MatchException
      // 0ec: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ef: athrow
      // 0f0: iload 3
      // 0f1: aload 6
      // 0f3: ifnull 164
      // 0f6: goto 107
      // 0f9: ldc2_w 7023813110628994493
      // 0fc: lload 4
      // 0fe: pop2
      // 0ff: pop2
      // 100: checkcast java/lang/MatchException
      // 103: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 106: athrow
      // 107: ifne 163
      // 10a: goto 11b
      // 10d: ldc2_w 7023813110628994493
      // 110: lload 4
      // 112: pop2
      // 113: pop2
      // 114: checkcast java/lang/MatchException
      // 117: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 11a: athrow
      // 11b: ldc2_w 7001769554284403158
      // 11e: lload 4
      // 120: pop2
      // 121: pop2
      // 122: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 125: ldc2_w 7018230448596063680
      // 128: lload 4
      // 12a: pop2
      // 12b: pop2
      // 12c: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 12f: ldc2_w 6993482821126641354
      // 132: lload 4
      // 134: pop2
      // 135: pop2
      // 136: invokevirtual net/minecraft/class_1657.method_6101 ()Z
      // 139: aload 6
      // 13b: ifnull 226
      // 13e: goto 14f
      // 141: ldc2_w 7023813110628994493
      // 144: lload 4
      // 146: pop2
      // 147: pop2
      // 148: checkcast java/lang/MatchException
      // 14b: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 14e: athrow
      // 14f: ifne 225
      // 152: goto 163
      // 155: ldc2_w 7023813110628994493
      // 158: lload 4
      // 15a: pop2
      // 15b: pop2
      // 15c: checkcast java/lang/MatchException
      // 15f: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 162: athrow
      // 163: iload 0
      // 164: aload 6
      // 166: ifnull 222
      // 169: ifne 20d
      // 16c: goto 17d
      // 16f: ldc2_w 7023813110628994493
      // 172: lload 4
      // 174: pop2
      // 175: pop2
      // 176: checkcast java/lang/MatchException
      // 179: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 17c: athrow
      // 17d: ldc2_w 7001769554284403158
      // 180: lload 4
      // 182: pop2
      // 183: pop2
      // 184: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 187: ldc2_w 7018230448596063680
      // 18a: lload 4
      // 18c: pop2
      // 18d: pop2
      // 18e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 191: ldc2_w 7018795040310128983
      // 194: lload 4
      // 196: pop2
      // 197: pop2
      // 198: invokevirtual net/minecraft/class_1297.method_5799 ()Z
      // 19b: aload 6
      // 19d: ifnull 226
      // 1a0: goto 1b1
      // 1a3: ldc2_w 7023813110628994493
      // 1a6: lload 4
      // 1a8: pop2
      // 1a9: pop2
      // 1aa: checkcast java/lang/MatchException
      // 1ad: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1b0: athrow
      // 1b1: ifne 225
      // 1b4: goto 1c5
      // 1b7: ldc2_w 7023813110628994493
      // 1ba: lload 4
      // 1bc: pop2
      // 1bd: pop2
      // 1be: checkcast java/lang/MatchException
      // 1c1: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1c4: athrow
      // 1c5: ldc2_w 7001769554284403158
      // 1c8: lload 4
      // 1ca: pop2
      // 1cb: pop2
      // 1cc: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1cf: ldc2_w 7018230448596063680
      // 1d2: lload 4
      // 1d4: pop2
      // 1d5: pop2
      // 1d6: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1d9: ldc2_w 6997130556907467082
      // 1dc: lload 4
      // 1de: pop2
      // 1df: pop2
      // 1e0: invokevirtual net/minecraft/class_1297.method_5771 ()Z
      // 1e3: aload 6
      // 1e5: ifnull 226
      // 1e8: goto 1f9
      // 1eb: ldc2_w 7023813110628994493
      // 1ee: lload 4
      // 1f0: pop2
      // 1f1: pop2
      // 1f2: checkcast java/lang/MatchException
      // 1f5: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1f8: athrow
      // 1f9: ifne 225
      // 1fc: goto 20d
      // 1ff: ldc2_w 7023813110628994493
      // 202: lload 4
      // 204: pop2
      // 205: pop2
      // 206: checkcast java/lang/MatchException
      // 209: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 20c: athrow
      // 20d: bipush 1
      // 20e: dup
      // 20f: dup
      // 210: pop2
      // 211: goto 222
      // 214: ldc2_w 7023813110628994493
      // 217: lload 4
      // 219: pop2
      // 21a: pop2
      // 21b: checkcast java/lang/MatchException
      // 21e: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 221: athrow
      // 222: goto 229
      // 225: bipush 0
      // 226: bipush 1
      // 227: dup
      // 228: pop2
      // 229: istore 8
      // 22b: iload 2
      // 22c: aload 6
      // 22e: ifnull 293
      // 231: ifne 27e
      // 234: goto 245
      // 237: ldc2_w 7023813110628994493
      // 23a: lload 4
      // 23c: pop2
      // 23d: pop2
      // 23e: checkcast java/lang/MatchException
      // 241: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 244: athrow
      // 245: aload 7
      // 247: ldc2_w 7017064655029519625
      // 24a: lload 4
      // 24c: pop2
      // 24d: pop2
      // 24e: checkcast net/minecraft/class_1799
      // 251: invokestatic org/rusherhack/client/api/utils/ItemUtils.isGlideable (Lnet/minecraft/class_1799;)Z
      // 254: aload 6
      // 256: ifnull 297
      // 259: goto 26a
      // 25c: ldc2_w 7023813110628994493
      // 25f: lload 4
      // 261: pop2
      // 262: pop2
      // 263: checkcast java/lang/MatchException
      // 266: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 269: athrow
      // 26a: ifeq 296
      // 26d: goto 27e
      // 270: ldc2_w 7023813110628994493
      // 273: lload 4
      // 275: pop2
      // 276: pop2
      // 277: checkcast java/lang/MatchException
      // 27a: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 27d: athrow
      // 27e: bipush 1
      // 27f: dup
      // 280: dup
      // 281: pop2
      // 282: goto 293
      // 285: ldc2_w 7023813110628994493
      // 288: lload 4
      // 28a: pop2
      // 28b: pop2
      // 28c: checkcast java/lang/MatchException
      // 28f: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 292: athrow
      // 293: goto 29a
      // 296: bipush 0
      // 297: bipush 1
      // 298: dup
      // 299: pop2
      // 29a: istore 0
      // 29b: iload 8
      // 29d: aload 6
      // 29f: ifnull 2fa
      // 2a2: ifeq 2f6
      // 2a5: goto 2b6
      // 2a8: ldc2_w 7023813110628994493
      // 2ab: lload 4
      // 2ad: pop2
      // 2ae: pop2
      // 2af: checkcast java/lang/MatchException
      // 2b2: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2b5: athrow
      // 2b6: iload 0
      // 2b7: aload 6
      // 2b9: ifnull 2fa
      // 2bc: goto 2cd
      // 2bf: ldc2_w 7023813110628994493
      // 2c2: lload 4
      // 2c4: pop2
      // 2c5: pop2
      // 2c6: checkcast java/lang/MatchException
      // 2c9: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2cc: athrow
      // 2cd: ifeq 2f6
      // 2d0: goto 2e1
      // 2d3: ldc2_w 7023813110628994493
      // 2d6: lload 4
      // 2d8: pop2
      // 2d9: pop2
      // 2da: checkcast java/lang/MatchException
      // 2dd: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2e0: athrow
      // 2e1: bipush 2
      // 2e2: bipush 3
      // 2e3: ixor
      // 2e4: dup
      // 2e5: dup
      // 2e6: pop2
      // 2e7: ireturn
      // 2e8: ldc2_w 7023813110628994493
      // 2eb: lload 4
      // 2ed: pop2
      // 2ee: pop2
      // 2ef: checkcast java/lang/MatchException
      // 2f2: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2f5: athrow
      // 2f6: bipush 0
      // 2f7: bipush 1
      // 2f8: dup
      // 2f9: pop2
      // 2fa: ireturn
   }

   private boolean ȷ() {
      long var1 = a ^ 73382599960815L;
      long var10000 = -1193146662566014767L;
      Setting[] var10 = Ã();
      long var10001 = -1190866139752975946L;
      List var15 = WorldUtils.getEntities();
      long var10002 = -1207255973222838543L;
      Iterator var4 = var15.iterator();
      Setting[] var3 = var10;

      label51:
      while (true) {
         var10001 = -1190087888589327961L;
         int var11 = var4.hasNext();

         do {
            if (var11 == 0) {
               boolean var26 = true;
               return false;
            }

            var10001 = -1190750077985744230L;
            class_1297 var8;
            class_1297 var12 = var8 = (class_1297)var4.next();

            label46: {
               try {
                  if (var3 == null) {
                     break label46;
                  }

                  if (!(var12 instanceof class_1671)) {
                     continue label51;
                  }
               } catch (MatchException var7) {
                  var10001 = -1189055688019131461L;
                  throw a(var7);
               }

               var12 = var8;
            }

            IMixinFireworkRocketEntity var9;
            IMixinFireworkRocketEntity var13 = var9 = (IMixinFireworkRocketEntity)((class_1671)var12);

            label39: {
               try {
                  var10001 = -1209881988813092771L;
                  var14 = var13.getAttachedEntity();
                  if (var3 == null) {
                     break label39;
                  }

                  if (var14 == null) {
                     continue label51;
                  }
               } catch (MatchException var6) {
                  var10001 = -1189055688019131461L;
                  throw a(var6);
               }

               var10001 = -1209881988813092771L;
               var14 = var9.getAttachedEntity();
            }

            var10001 = -1212188781986719792L;
            var10002 = -1196836544299295802L;
            var10002 = -1224287611273820474L;
            if (!var14.equals(Globals.mc.field_1724)) {
               continue label51;
            }

            var11 = 2 ^ 3;
            int var25 = 2 ^ 3;
         } while (var3 == null);

         return (boolean)var11;
      }
   }

   private boolean Ʋ(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_C7F15E.a J
      // 003: ldc2_w 1218441716718
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 7237377821634190288
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 6
      // 016: aload 6
      // 018: ldc2_w 7214459411405860901
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_C7F15E.ƌ Lorg/rusherhack/core/utils/Timer;
      // 021: ldc2_w 500.0
      // 024: ldc2_w 7212095326872654694
      // 027: lload 2
      // 028: pop2
      // 029: pop2
      // 02a: invokevirtual org/rusherhack/core/utils/Timer.passed (D)Z
      // 02d: aload 4
      // 02f: ifnull 075
      // 032: ifne 059
      // 035: goto 045
      // 038: ldc2_w 7241475393351502010
      // 03b: lload 2
      // 03c: pop2
      // 03d: pop2
      // 03e: checkcast java/lang/MatchException
      // 041: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 044: athrow
      // 045: bipush 3
      // 046: bipush 2
      // 047: ishr
      // 048: bipush 1
      // 049: dup
      // 04a: pop2
      // 04b: ireturn
      // 04c: ldc2_w 7241475393351502010
      // 04f: lload 2
      // 050: pop2
      // 051: pop2
      // 052: checkcast java/lang/MatchException
      // 055: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 058: athrow
      // 059: ldc2_w 7212758589778763886
      // 05c: lload 2
      // 05d: invokedynamic ¢ (JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: bipush 1
      // 063: dup
      // 064: pop2
      // 065: bipush 5
      // 066: bipush 2
      // 067: ishr
      // 068: dup
      // 069: dup_x1
      // 06a: dup
      // 06b: pop2
      // 06c: ldc2_w 7223132578884372069
      // 06f: lload 2
      // 070: invokedynamic Ä (Ljava/lang/Object;ZZJJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: dup
      // 076: istore 5
      // 078: aload 4
      // 07a: ifnull 0d5
      // 07d: bipush -1
      // 07e: bipush 1
      // 07f: dup
      // 080: pop2
      // 081: if_icmpne 0a8
      // 084: goto 094
      // 087: ldc2_w 7241475393351502010
      // 08a: lload 2
      // 08b: pop2
      // 08c: pop2
      // 08d: checkcast java/lang/MatchException
      // 090: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 093: athrow
      // 094: bipush 5
      // 095: bipush 3
      // 096: ishr
      // 097: bipush 1
      // 098: dup
      // 099: pop2
      // 09a: ireturn
      // 09b: ldc2_w 7241475393351502010
      // 09e: lload 2
      // 09f: pop2
      // 0a0: pop2
      // 0a1: checkcast java/lang/MatchException
      // 0a4: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a7: athrow
      // 0a8: ldc2_w 7218200513957027025
      // 0ab: lload 2
      // 0ac: pop2
      // 0ad: pop2
      // 0ae: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0b1: ldc2_w 7233546429385478343
      // 0b4: lload 2
      // 0b5: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: ldc2_w 7213161378217851092
      // 0bd: lload 2
      // 0be: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: ldc2_w 7212758589778763886
      // 0c6: lload 2
      // 0c7: invokedynamic ¢ (JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: ldc2_w 7214733605478994911
      // 0cf: lload 2
      // 0d0: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: istore 0
      // 0d6: ldc2_w 7218200513957027025
      // 0d9: lload 2
      // 0da: pop2
      // 0db: pop2
      // 0dc: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0df: ldc2_w 7233546429385478343
      // 0e2: lload 2
      // 0e3: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: ldc2_w 7212238776661946667
      // 0eb: lload 2
      // 0ec: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: ldc2_w 7212758589778763886
      // 0f4: lload 2
      // 0f5: invokedynamic ¢ (JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: ldc2_w 7214733605478994911
      // 0fd: lload 2
      // 0fe: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: istore 7
      // 105: iload 0
      // 106: aload 4
      // 108: ifnull 15f
      // 10b: ifne 15e
      // 10e: goto 11e
      // 111: ldc2_w 7241475393351502010
      // 114: lload 2
      // 115: pop2
      // 116: pop2
      // 117: checkcast java/lang/MatchException
      // 11a: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 11d: athrow
      // 11e: iload 7
      // 120: aload 4
      // 122: ifnull 15f
      // 125: goto 135
      // 128: ldc2_w 7241475393351502010
      // 12b: lload 2
      // 12c: pop2
      // 12d: pop2
      // 12e: checkcast java/lang/MatchException
      // 131: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 134: athrow
      // 135: ifne 15e
      // 138: goto 148
      // 13b: ldc2_w 7241475393351502010
      // 13e: lload 2
      // 13f: pop2
      // 140: pop2
      // 141: checkcast java/lang/MatchException
      // 144: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 147: athrow
      // 148: bipush 2
      // 149: bipush 3
      // 14a: ixor
      // 14b: dup
      // 14c: dup
      // 14d: pop2
      // 14e: goto 162
      // 151: ldc2_w 7241475393351502010
      // 154: lload 2
      // 155: pop2
      // 156: pop2
      // 157: checkcast java/lang/MatchException
      // 15a: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 15d: athrow
      // 15e: bipush 0
      // 15f: bipush 1
      // 160: dup
      // 161: pop2
      // 162: istore 0
      // 163: iload 0
      // 164: aload 4
      // 166: ifnull 17e
      // 169: ifeq 1f7
      // 16c: goto 17c
      // 16f: ldc2_w 7241475393351502010
      // 172: lload 2
      // 173: pop2
      // 174: pop2
      // 175: checkcast java/lang/MatchException
      // 178: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 17b: athrow
      // 17c: iload 5
      // 17e: sipush 29203
      // 181: ldc2_w 8235019626142979459
      // 184: lload 2
      // 185: lxor
      // 186: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: bipush 1
      // 18c: dup
      // 18d: pop2
      // 18e: aload 4
      // 190: ifnull 1ee
      // 193: if_icmpge 1e3
      // 196: goto 1a6
      // 199: ldc2_w 7241475393351502010
      // 19c: lload 2
      // 19d: pop2
      // 19e: pop2
      // 19f: checkcast java/lang/MatchException
      // 1a2: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1a5: athrow
      // 1a6: iload 1
      // 1a7: aload 4
      // 1a9: ifnull 1e5
      // 1ac: goto 1bc
      // 1af: ldc2_w 7241475393351502010
      // 1b2: lload 2
      // 1b3: pop2
      // 1b4: pop2
      // 1b5: checkcast java/lang/MatchException
      // 1b8: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1bb: athrow
      // 1bc: ifne 1e3
      // 1bf: goto 1cf
      // 1c2: ldc2_w 7241475393351502010
      // 1c5: lload 2
      // 1c6: pop2
      // 1c7: pop2
      // 1c8: checkcast java/lang/MatchException
      // 1cb: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1ce: athrow
      // 1cf: bipush 3
      // 1d0: bipush 4
      // 1d1: iand
      // 1d2: bipush 1
      // 1d3: dup
      // 1d4: pop2
      // 1d5: ireturn
      // 1d6: ldc2_w 7241475393351502010
      // 1d9: lload 2
      // 1da: pop2
      // 1db: pop2
      // 1dc: checkcast java/lang/MatchException
      // 1df: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1e2: athrow
      // 1e3: iload 5
      // 1e5: ldc2_w 7239069786862627777
      // 1e8: lload 2
      // 1e9: pop2
      // 1ea: pop2
      // 1eb: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 1ee: ldc2_w 7224191372791522312
      // 1f1: lload 2
      // 1f2: pop2
      // 1f3: pop2
      // 1f4: invokestatic org/rusherhack/client/api/utils/InventoryUtils.swapSlots (II)V
      // 1f7: ldc2_w 7218200513957027025
      // 1fa: lload 2
      // 1fb: pop2
      // 1fc: pop2
      // 1fd: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 200: ldc2_w 7236766183465334949
      // 203: lload 2
      // 204: pop2
      // 205: pop2
      // 206: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 209: ldc2_w 7218200513957027025
      // 20c: lload 2
      // 20d: pop2
      // 20e: pop2
      // 20f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 212: ldc2_w 7233546429385478343
      // 215: lload 2
      // 216: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: iload 7
      // 21d: ifeq 239
      // 220: ldc2_w 7222040251971751776
      // 223: lload 2
      // 224: pop2
      // 225: pop2
      // 226: getstatic net/minecraft/class_1268.field_5810 Lnet/minecraft/class_1268;
      // 229: goto 242
      // 22c: ldc2_w 7241475393351502010
      // 22f: lload 2
      // 230: pop2
      // 231: pop2
      // 232: checkcast java/lang/MatchException
      // 235: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 238: athrow
      // 239: ldc2_w 7241264569720823328
      // 23c: lload 2
      // 23d: pop2
      // 23e: pop2
      // 23f: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 242: ldc2_w 7236935173985413257
      // 245: lload 2
      // 246: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1269; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24b: pop
      // 24c: iload 0
      // 24d: aload 4
      // 24f: ifnull 2cf
      // 252: ifeq 289
      // 255: goto 265
      // 258: ldc2_w 7241475393351502010
      // 25b: lload 2
      // 25c: pop2
      // 25d: pop2
      // 25e: checkcast java/lang/MatchException
      // 261: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 264: athrow
      // 265: iload 5
      // 267: ldc2_w 7239069786862627777
      // 26a: lload 2
      // 26b: pop2
      // 26c: pop2
      // 26d: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 270: ldc2_w 7224191372791522312
      // 273: lload 2
      // 274: pop2
      // 275: pop2
      // 276: invokestatic org/rusherhack/client/api/utils/InventoryUtils.swapSlots (II)V
      // 279: goto 289
      // 27c: ldc2_w 7241475393351502010
      // 27f: lload 2
      // 280: pop2
      // 281: pop2
      // 282: checkcast java/lang/MatchException
      // 285: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 288: athrow
      // 289: aload 6
      // 28b: ldc2_w 7219807736803743995
      // 28e: lload 2
      // 28f: pop2
      // 290: pop2
      // 291: invokestatic java/lang/System.currentTimeMillis ()J
      // 294: iload 5
      // 296: sipush 9001
      // 299: ldc2_w 64406473815939785
      // 29c: lload 2
      // 29d: lxor
      // 29e: pop2
      // 29f: pop
      // 2a0: ldc_w " fire work!"
      // 2a3: swap
      // 2a4: invokedynamic makeConcatWithConstants (JLjava/lang/String;I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 2a9: ldc2_w 7208309933277803519
      // 2ac: lload 2
      // 2ad: pop2
      // 2ae: pop2
      // 2af: checkcast java/lang/String
      // 2b2: invokevirtual org/rusherhack/client/impl/Module_C7F15E.ǚ (Ljava/lang/String;)V
      // 2b5: bipush 3
      // 2b6: bipush 1
      // 2b7: ishr
      // 2b8: aload 6
      // 2ba: ldc2_w 7214459411405860901
      // 2bd: lload 2
      // 2be: pop2
      // 2bf: pop2
      // 2c0: getfield org/rusherhack/client/impl/Module_C7F15E.ƌ Lorg/rusherhack/core/utils/Timer;
      // 2c3: ldc2_w 7238962894342180601
      // 2c6: lload 2
      // 2c7: pop2
      // 2c8: pop2
      // 2c9: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 2cc: bipush 1
      // 2cd: dup
      // 2ce: pop2
      // 2cf: ireturn
   }

   private float Ȁ(PlayerInput param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_C7F15E.a J
      // 003: ldc2_w 120268352816416
      // 006: lxor
      // 007: lstore 3
      // 008: aload 0
      // 009: fload 2
      // 00a: fstore 0
      // 00b: astore 2
      // 00c: ldc2_w -4414028251724219106
      // 00f: lload 3
      // 010: pop2
      // 011: pop2
      // 012: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 015: aload 1
      // 016: dup
      // 017: ldc2_w -4412453496214335644
      // 01a: lload 3
      // 01b: pop2
      // 01c: pop2
      // 01d: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.y ()F
      // 020: fstore 1
      // 021: ldc2_w -4397168855904801783
      // 024: lload 3
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.x ()F
      // 02a: fstore 6
      // 02c: astore 5
      // 02e: fload 1
      // 02f: fconst_0
      // 030: fcmpl
      // 031: aload 5
      // 033: ifnull 19a
      // 036: ifeq 196
      // 039: goto 049
      // 03c: ldc2_w -4417872933519004044
      // 03f: lload 3
      // 040: pop2
      // 041: pop2
      // 042: checkcast java/lang/MatchException
      // 045: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 048: athrow
      // 049: fload 6
      // 04b: fconst_0
      // 04c: fcmpl
      // 04d: aload 5
      // 04f: ifnull 0f9
      // 052: goto 062
      // 055: ldc2_w -4417872933519004044
      // 058: lload 3
      // 059: pop2
      // 05a: pop2
      // 05b: checkcast java/lang/MatchException
      // 05e: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 061: athrow
      // 062: ifle 0e0
      // 065: goto 075
      // 068: ldc2_w -4417872933519004044
      // 06b: lload 3
      // 06c: pop2
      // 06d: pop2
      // 06e: checkcast java/lang/MatchException
      // 071: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 074: athrow
      // 075: fload 0
      // 076: ldc_w 90.0
      // 079: fload 1
      // 07a: fconst_0
      // 07b: fcmpl
      // 07c: aload 5
      // 07e: ifnull 0cf
      // 081: goto 091
      // 084: ldc2_w -4417872933519004044
      // 087: lload 3
      // 088: pop2
      // 089: pop2
      // 08a: checkcast java/lang/MatchException
      // 08d: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 090: athrow
      // 091: ifle 0b7
      // 094: goto 0a4
      // 097: ldc2_w -4417872933519004044
      // 09a: lload 3
      // 09b: pop2
      // 09c: pop2
      // 09d: checkcast java/lang/MatchException
      // 0a0: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a3: athrow
      // 0a4: ldc_w -0.5
      // 0a7: goto 0d9
      // 0aa: ldc2_w -4417872933519004044
      // 0ad: lload 3
      // 0ae: pop2
      // 0af: pop2
      // 0b0: checkcast java/lang/MatchException
      // 0b3: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b6: athrow
      // 0b7: fload 1
      // 0b8: aload 5
      // 0ba: ifnull 0d5
      // 0bd: fconst_0
      // 0be: fcmpg
      // 0bf: goto 0cf
      // 0c2: ldc2_w -4417872933519004044
      // 0c5: lload 3
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: checkcast java/lang/MatchException
      // 0cb: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ce: athrow
      // 0cf: ifge 0d8
      // 0d2: ldc_w 0.5
      // 0d5: goto 0d9
      // 0d8: fconst_0
      // 0d9: fmul
      // 0da: fadd
      // 0db: fstore 0
      // 0dc: fload 1
      // 0dd: goto 164
      // 0e0: fload 6
      // 0e2: fconst_0
      // 0e3: aload 5
      // 0e5: ifnull 110
      // 0e8: fcmpg
      // 0e9: goto 0f9
      // 0ec: ldc2_w -4417872933519004044
      // 0ef: lload 3
      // 0f0: pop2
      // 0f1: pop2
      // 0f2: checkcast java/lang/MatchException
      // 0f5: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0f8: athrow
      // 0f9: ifge 163
      // 0fc: fload 0
      // 0fd: ldc_w -90.0
      // 100: goto 110
      // 103: ldc2_w -4417872933519004044
      // 106: lload 3
      // 107: pop2
      // 108: pop2
      // 109: checkcast java/lang/MatchException
      // 10c: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 10f: athrow
      // 110: fload 1
      // 111: fconst_0
      // 112: fcmpl
      // 113: aload 5
      // 115: ifnull 156
      // 118: ifle 13e
      // 11b: goto 12b
      // 11e: ldc2_w -4417872933519004044
      // 121: lload 3
      // 122: pop2
      // 123: pop2
      // 124: checkcast java/lang/MatchException
      // 127: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 12a: athrow
      // 12b: ldc_w -0.5
      // 12e: goto 160
      // 131: ldc2_w -4417872933519004044
      // 134: lload 3
      // 135: pop2
      // 136: pop2
      // 137: checkcast java/lang/MatchException
      // 13a: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 13d: athrow
      // 13e: fload 1
      // 13f: aload 5
      // 141: ifnull 15c
      // 144: fconst_0
      // 145: fcmpg
      // 146: goto 156
      // 149: ldc2_w -4417872933519004044
      // 14c: lload 3
      // 14d: pop2
      // 14e: pop2
      // 14f: checkcast java/lang/MatchException
      // 152: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 155: athrow
      // 156: ifge 15f
      // 159: ldc_w 0.5
      // 15c: goto 160
      // 15f: fconst_0
      // 160: fmul
      // 161: fadd
      // 162: fstore 0
      // 163: fload 1
      // 164: fconst_0
      // 165: aload 5
      // 167: ifnull 194
      // 16a: fcmpg
      // 16b: ifge 1dc
      // 16e: goto 17e
      // 171: ldc2_w -4417872933519004044
      // 174: lload 3
      // 175: pop2
      // 176: pop2
      // 177: checkcast java/lang/MatchException
      // 17a: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 17d: athrow
      // 17e: fload 0
      // 17f: ldc_w 180.0
      // 182: fadd
      // 183: dup
      // 184: goto 194
      // 187: ldc2_w -4417872933519004044
      // 18a: lload 3
      // 18b: pop2
      // 18c: pop2
      // 18d: checkcast java/lang/MatchException
      // 190: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 193: athrow
      // 194: fstore 0
      // 195: freturn
      // 196: fload 6
      // 198: fconst_0
      // 199: fcmpl
      // 19a: aload 5
      // 19c: ifnull 1d3
      // 19f: ifle 1ba
      // 1a2: goto 1b2
      // 1a5: ldc2_w -4417872933519004044
      // 1a8: lload 3
      // 1a9: pop2
      // 1aa: pop2
      // 1ab: checkcast java/lang/MatchException
      // 1ae: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1b1: athrow
      // 1b2: fload 0
      // 1b3: ldc_w 90.0
      // 1b6: fsub
      // 1b7: dup
      // 1b8: fstore 0
      // 1b9: freturn
      // 1ba: fload 6
      // 1bc: aload 5
      // 1be: ifnull 1dd
      // 1c1: fconst_0
      // 1c2: fcmpg
      // 1c3: goto 1d3
      // 1c6: ldc2_w -4417872933519004044
      // 1c9: lload 3
      // 1ca: pop2
      // 1cb: pop2
      // 1cc: checkcast java/lang/MatchException
      // 1cf: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1d2: athrow
      // 1d3: ifge 1dc
      // 1d6: fload 0
      // 1d7: ldc_w 90.0
      // 1da: fadd
      // 1db: fstore 0
      // 1dc: fload 0
      // 1dd: freturn
   }

   @Subscribe(
      priority = -1001
   )
   private void Ы(EventPacket$Send param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_C7F15E.a J
      // 003: ldc2_w 27274527372815
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -5651651268351816143
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Ű.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 1
      // 017: ldc2_w -5629950718782401935
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 020: dup
      // 021: astore 6
      // 023: instanceof net/minecraft/class_2828
      // 026: aload 4
      // 028: ifnull 3a9
      // 02b: ifeq 36b
      // 02e: goto 03e
      // 031: ldc2_w -5647520163676283557
      // 034: lload 2
      // 035: pop2
      // 036: pop2
      // 037: checkcast java/lang/MatchException
      // 03a: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 03d: athrow
      // 03e: aload 6
      // 040: checkcast net/minecraft/class_2828
      // 043: dup
      // 044: astore 0
      // 045: ldc2_w -5646842161605048660
      // 048: lload 2
      // 049: pop2
      // 04a: pop2
      // 04b: invokevirtual net/minecraft/class_2828.method_36172 ()Z
      // 04e: aload 4
      // 050: ifnull 3a9
      // 053: ifeq 36b
      // 056: goto 066
      // 059: ldc2_w -5647520163676283557
      // 05c: lload 2
      // 05d: pop2
      // 05e: pop2
      // 05f: checkcast java/lang/MatchException
      // 062: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 065: athrow
      // 066: ldc2_w -5634800510495520464
      // 069: lload 2
      // 06a: pop2
      // 06b: pop2
      // 06c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 06f: ldc2_w -5655498642440862426
      // 072: lload 2
      // 073: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: ldc2_w -5630262422053640008
      // 07b: lload 2
      // 07c: invokedynamic X (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: aload 4
      // 083: ifnull 3a9
      // 086: goto 096
      // 089: ldc2_w -5647520163676283557
      // 08c: lload 2
      // 08d: pop2
      // 08e: pop2
      // 08f: checkcast java/lang/MatchException
      // 092: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 095: athrow
      // 096: ifeq 36b
      // 099: goto 0a9
      // 09c: ldc2_w -5647520163676283557
      // 09f: lload 2
      // 0a0: pop2
      // 0a1: pop2
      // 0a2: checkcast java/lang/MatchException
      // 0a5: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a8: athrow
      // 0a9: aload 5
      // 0ab: ldc2_w -5650365566656324122
      // 0ae: lload 2
      // 0af: pop2
      // 0b0: pop2
      // 0b1: getfield org/rusherhack/client/impl/Ű.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 0b4: ldc2_w -5652687436858566439
      // 0b7: lload 2
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0bd: checkcast org/rusherhack/client/impl/Enum_99D23D
      // 0c0: ldc2_w -5651209993467611943
      // 0c3: lload 2
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: getstatic org/rusherhack/client/impl/ǖ.FIREWORK Lorg/rusherhack/client/impl/ǖ;
      // 0c9: ldc2_w -5622151603412757241
      // 0cc: lload 2
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 0d2: aload 4
      // 0d4: ifnull 1e4
      // 0d7: goto 0e7
      // 0da: ldc2_w -5647520163676283557
      // 0dd: lload 2
      // 0de: pop2
      // 0df: pop2
      // 0e0: checkcast java/lang/MatchException
      // 0e3: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0e6: athrow
      // 0e7: ifeq 1bb
      // 0ea: goto 0fa
      // 0ed: ldc2_w -5647520163676283557
      // 0f0: lload 2
      // 0f1: pop2
      // 0f2: pop2
      // 0f3: checkcast java/lang/MatchException
      // 0f6: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0f9: athrow
      // 0fa: aload 5
      // 0fc: ldc2_w -5651316320693500025
      // 0ff: lload 2
      // 100: pop2
      // 101: pop2
      // 102: getfield org/rusherhack/client/impl/Ű.ώ Lorg/rusherhack/core/setting/BooleanSetting;
      // 105: ldc2_w -5652687436858566439
      // 108: lload 2
      // 109: pop2
      // 10a: pop2
      // 10b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 10e: checkcast java/lang/Boolean
      // 111: ldc2_w -5646734546263280770
      // 114: lload 2
      // 115: pop2
      // 116: pop2
      // 117: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 11a: aload 4
      // 11c: ifnull 1e4
      // 11f: goto 12f
      // 122: ldc2_w -5647520163676283557
      // 125: lload 2
      // 126: pop2
      // 127: pop2
      // 128: checkcast java/lang/MatchException
      // 12b: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 12e: athrow
      // 12f: ifeq 1bb
      // 132: goto 142
      // 135: ldc2_w -5647520163676283557
      // 138: lload 2
      // 139: pop2
      // 13a: pop2
      // 13b: checkcast java/lang/MatchException
      // 13e: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 141: athrow
      // 142: ldc2_w -5651487666087455807
      // 145: lload 2
      // 146: pop2
      // 147: pop2
      // 148: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 14b: astore 6
      // 14d: aload 0
      // 14e: checkcast org/rusherhack/client/api/accessors/packet/IMixinServerboundMovePlayerPacket
      // 151: aload 5
      // 153: aload 6
      // 155: ldc2_w -5634800510495520464
      // 158: lload 2
      // 159: pop2
      // 15a: pop2
      // 15b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 15e: ldc2_w -5655498642440862426
      // 161: lload 2
      // 162: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: ldc2_w -5633466012126309169
      // 16a: lload 2
      // 16b: invokedynamic X (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: ldc2_w -5652348144078204956
      // 173: lload 2
      // 174: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;FJJ)F bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: ldc2_w -5655672072506856235
      // 17c: lload 2
      // 17d: pop2
      // 17e: pop2
      // 17f: invokeinterface org/rusherhack/client/api/accessors/packet/IMixinServerboundMovePlayerPacket.setPitch (F)V 2
      // 184: aload 0
      // 185: checkcast org/rusherhack/client/api/accessors/packet/IMixinServerboundMovePlayerPacket
      // 188: aload 5
      // 18a: aload 6
      // 18c: ldc2_w -5634800510495520464
      // 18f: lload 2
      // 190: pop2
      // 191: pop2
      // 192: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 195: ldc2_w -5655498642440862426
      // 198: lload 2
      // 199: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: ldc2_w -5633100898237106803
      // 1a1: lload 2
      // 1a2: invokedynamic X (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: ldc2_w -5623664491030911258
      // 1aa: lload 2
      // 1ab: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;FJJ)F bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: ldc2_w -5634702682669826859
      // 1b3: lload 2
      // 1b4: pop2
      // 1b5: pop2
      // 1b6: invokeinterface org/rusherhack/client/api/accessors/packet/IMixinServerboundMovePlayerPacket.setYaw (F)V 2
      // 1bb: aload 5
      // 1bd: ldc2_w -5650365566656324122
      // 1c0: lload 2
      // 1c1: pop2
      // 1c2: pop2
      // 1c3: getfield org/rusherhack/client/impl/Ű.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 1c6: ldc2_w -5652687436858566439
      // 1c9: lload 2
      // 1ca: pop2
      // 1cb: pop2
      // 1cc: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1cf: checkcast org/rusherhack/client/impl/Enum_99D23D
      // 1d2: ldc2_w -5630716100497084448
      // 1d5: lload 2
      // 1d6: pop2
      // 1d7: pop2
      // 1d8: getstatic org/rusherhack/client/impl/ǖ.PITCH_PILOT Lorg/rusherhack/client/impl/ǖ;
      // 1db: ldc2_w -5622151603412757241
      // 1de: lload 2
      // 1df: pop2
      // 1e0: pop2
      // 1e1: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 1e4: aload 4
      // 1e6: ifnull 24f
      // 1e9: ifeq 226
      // 1ec: goto 1fc
      // 1ef: ldc2_w -5647520163676283557
      // 1f2: lload 2
      // 1f3: pop2
      // 1f4: pop2
      // 1f5: checkcast java/lang/MatchException
      // 1f8: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1fb: athrow
      // 1fc: aload 0
      // 1fd: checkcast org/rusherhack/client/api/accessors/packet/IMixinServerboundMovePlayerPacket
      // 200: aload 5
      // 202: ldc2_w -5647131658635897711
      // 205: lload 2
      // 206: pop2
      // 207: pop2
      // 208: getfield org/rusherhack/client/impl/Ű.ԛ F
      // 20b: ldc2_w -5655672072506856235
      // 20e: lload 2
      // 20f: pop2
      // 210: pop2
      // 211: invokeinterface org/rusherhack/client/api/accessors/packet/IMixinServerboundMovePlayerPacket.setPitch (F)V 2
      // 216: goto 226
      // 219: ldc2_w -5647520163676283557
      // 21c: lload 2
      // 21d: pop2
      // 21e: pop2
      // 21f: checkcast java/lang/MatchException
      // 222: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 225: athrow
      // 226: aload 5
      // 228: ldc2_w -5650365566656324122
      // 22b: lload 2
      // 22c: pop2
      // 22d: pop2
      // 22e: getfield org/rusherhack/client/impl/Ű.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 231: ldc2_w -5652687436858566439
      // 234: lload 2
      // 235: pop2
      // 236: pop2
      // 237: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 23a: checkcast org/rusherhack/client/impl/Enum_99D23D
      // 23d: ldc2_w -5651292596514160181
      // 240: lload 2
      // 241: pop2
      // 242: pop2
      // 243: getstatic org/rusherhack/client/impl/ǖ.BOUNCE Lorg/rusherhack/client/impl/ǖ;
      // 246: ldc2_w -5622151603412757241
      // 249: lload 2
      // 24a: pop2
      // 24b: pop2
      // 24c: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 24f: aload 4
      // 251: ifnull 3a9
      // 254: ifeq 36b
      // 257: goto 267
      // 25a: ldc2_w -5647520163676283557
      // 25d: lload 2
      // 25e: pop2
      // 25f: pop2
      // 260: checkcast java/lang/MatchException
      // 263: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 266: athrow
      // 267: aload 5
      // 269: ldc2_w -5622060940468179488
      // 26c: lload 2
      // 26d: invokedynamic X (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 272: aload 4
      // 274: ifnull 2e4
      // 277: goto 287
      // 27a: ldc2_w -5647520163676283557
      // 27d: lload 2
      // 27e: pop2
      // 27f: pop2
      // 280: checkcast java/lang/MatchException
      // 283: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 286: athrow
      // 287: ifeq 2d9
      // 28a: goto 29a
      // 28d: ldc2_w -5647520163676283557
      // 290: lload 2
      // 291: pop2
      // 292: pop2
      // 293: checkcast java/lang/MatchException
      // 296: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 299: athrow
      // 29a: aload 0
      // 29b: checkcast org/rusherhack/client/api/accessors/packet/IMixinServerboundMovePlayerPacket
      // 29e: aload 5
      // 2a0: ldc2_w -5628952175662208044
      // 2a3: lload 2
      // 2a4: pop2
      // 2a5: pop2
      // 2a6: getfield org/rusherhack/client/impl/Ű.Ж Lorg/rusherhack/core/setting/NumberSetting;
      // 2a9: ldc2_w -5652687436858566439
      // 2ac: lload 2
      // 2ad: pop2
      // 2ae: pop2
      // 2af: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2b2: checkcast java/lang/Float
      // 2b5: ldc2_w -5656477915389454399
      // 2b8: lload 2
      // 2b9: pop2
      // 2ba: pop2
      // 2bb: invokevirtual java/lang/Float.floatValue ()F
      // 2be: ldc2_w -5655672072506856235
      // 2c1: lload 2
      // 2c2: pop2
      // 2c3: pop2
      // 2c4: invokeinterface org/rusherhack/client/api/accessors/packet/IMixinServerboundMovePlayerPacket.setPitch (F)V 2
      // 2c9: goto 2d9
      // 2cc: ldc2_w -5647520163676283557
      // 2cf: lload 2
      // 2d0: pop2
      // 2d1: pop2
      // 2d2: checkcast java/lang/MatchException
      // 2d5: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2d8: athrow
      // 2d9: aload 5
      // 2db: ldc2_w -5620652524447663297
      // 2de: lload 2
      // 2df: invokedynamic X (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e4: aload 4
      // 2e6: ifnull 3a9
      // 2e9: ifeq 36b
      // 2ec: goto 2fc
      // 2ef: ldc2_w -5647520163676283557
      // 2f2: lload 2
      // 2f3: pop2
      // 2f4: pop2
      // 2f5: checkcast java/lang/MatchException
      // 2f8: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2fb: athrow
      // 2fc: aload 5
      // 2fe: ldc2_w -5654376833701351691
      // 301: lload 2
      // 302: pop2
      // 303: pop2
      // 304: getfield org/rusherhack/client/impl/Ű.Ђ F
      // 307: ldc_w 1.4E-45
      // 30a: fcmpl
      // 30b: aload 4
      // 30d: ifnull 3a9
      // 310: goto 320
      // 313: ldc2_w -5647520163676283557
      // 316: lload 2
      // 317: pop2
      // 318: pop2
      // 319: checkcast java/lang/MatchException
      // 31c: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 31f: athrow
      // 320: ifeq 36b
      // 323: goto 333
      // 326: ldc2_w -5647520163676283557
      // 329: lload 2
      // 32a: pop2
      // 32b: pop2
      // 32c: checkcast java/lang/MatchException
      // 32f: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 332: athrow
      // 333: aload 0
      // 334: checkcast org/rusherhack/client/api/accessors/packet/IMixinServerboundMovePlayerPacket
      // 337: aload 5
      // 339: ldc2_w -5654376833701351691
      // 33c: lload 2
      // 33d: pop2
      // 33e: pop2
      // 33f: getfield org/rusherhack/client/impl/Ű.Ђ F
      // 342: ldc2_w -5634702682669826859
      // 345: lload 2
      // 346: pop2
      // 347: pop2
      // 348: invokeinterface org/rusherhack/client/api/accessors/packet/IMixinServerboundMovePlayerPacket.setYaw (F)V 2
      // 34d: aload 5
      // 34f: ldc_w 1.4E-45
      // 352: ldc2_w -5654376833701351691
      // 355: lload 2
      // 356: pop2
      // 357: pop2
      // 358: putfield org/rusherhack/client/impl/Ű.Ђ F
      // 35b: goto 36b
      // 35e: ldc2_w -5647520163676283557
      // 361: lload 2
      // 362: pop2
      // 363: pop2
      // 364: checkcast java/lang/MatchException
      // 367: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 36a: athrow
      // 36b: aload 5
      // 36d: aload 4
      // 36f: ifnull 718
      // 372: ldc2_w -5650365566656324122
      // 375: lload 2
      // 376: pop2
      // 377: pop2
      // 378: getfield org/rusherhack/client/impl/Ű.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 37b: ldc2_w -5652687436858566439
      // 37e: lload 2
      // 37f: pop2
      // 380: pop2
      // 381: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 384: checkcast org/rusherhack/client/impl/Enum_99D23D
      // 387: ldc2_w -5651292596514160181
      // 38a: lload 2
      // 38b: pop2
      // 38c: pop2
      // 38d: getstatic org/rusherhack/client/impl/ǖ.BOUNCE Lorg/rusherhack/client/impl/ǖ;
      // 390: ldc2_w -5622151603412757241
      // 393: lload 2
      // 394: pop2
      // 395: pop2
      // 396: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 399: goto 3a9
      // 39c: ldc2_w -5647520163676283557
      // 39f: lload 2
      // 3a0: pop2
      // 3a1: pop2
      // 3a2: checkcast java/lang/MatchException
      // 3a5: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3a8: athrow
      // 3a9: ifeq 716
      // 3ac: aload 5
      // 3ae: aload 4
      // 3b0: ifnull 718
      // 3b3: goto 3c3
      // 3b6: ldc2_w -5647520163676283557
      // 3b9: lload 2
      // 3ba: pop2
      // 3bb: pop2
      // 3bc: checkcast java/lang/MatchException
      // 3bf: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3c2: athrow
      // 3c3: ldc2_w -5652639622118402884
      // 3c6: lload 2
      // 3c7: pop2
      // 3c8: pop2
      // 3c9: getfield org/rusherhack/client/impl/Ű.ϫ Lorg/rusherhack/core/setting/BooleanSetting;
      // 3cc: ldc2_w -5652687436858566439
      // 3cf: lload 2
      // 3d0: pop2
      // 3d1: pop2
      // 3d2: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3d5: checkcast java/lang/Boolean
      // 3d8: ldc2_w -5646734546263280770
      // 3db: lload 2
      // 3dc: pop2
      // 3dd: pop2
      // 3de: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 3e1: ifeq 716
      // 3e4: goto 3f4
      // 3e7: ldc2_w -5647520163676283557
      // 3ea: lload 2
      // 3eb: pop2
      // 3ec: pop2
      // 3ed: checkcast java/lang/MatchException
      // 3f0: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3f3: athrow
      // 3f4: ldc2_w -5634800510495520464
      // 3f7: lload 2
      // 3f8: pop2
      // 3f9: pop2
      // 3fa: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3fd: ldc2_w -5655498642440862426
      // 400: lload 2
      // 401: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 406: ldc2_w -5630262422053640008
      // 409: lload 2
      // 40a: invokedynamic X (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40f: aload 4
      // 411: ifnull 467
      // 414: goto 424
      // 417: ldc2_w -5647520163676283557
      // 41a: lload 2
      // 41b: pop2
      // 41c: pop2
      // 41d: checkcast java/lang/MatchException
      // 420: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 423: athrow
      // 424: ifeq 716
      // 427: goto 437
      // 42a: ldc2_w -5647520163676283557
      // 42d: lload 2
      // 42e: pop2
      // 42f: pop2
      // 430: checkcast java/lang/MatchException
      // 433: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 436: athrow
      // 437: aload 5
      // 439: aload 4
      // 43b: ifnull 718
      // 43e: goto 44e
      // 441: ldc2_w -5647520163676283557
      // 444: lload 2
      // 445: pop2
      // 446: pop2
      // 447: checkcast java/lang/MatchException
      // 44a: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 44d: athrow
      // 44e: ldc2_w -5630950818653302339
      // 451: lload 2
      // 452: pop2
      // 453: pop2
      // 454: getfield org/rusherhack/client/impl/Ű.ĩ Z
      // 457: goto 467
      // 45a: ldc2_w -5647520163676283557
      // 45d: lload 2
      // 45e: pop2
      // 45f: pop2
      // 460: checkcast java/lang/MatchException
      // 463: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 466: athrow
      // 467: ifne 716
      // 46a: aload 5
      // 46c: aload 4
      // 46e: ifnull 718
      // 471: goto 481
      // 474: ldc2_w -5647520163676283557
      // 477: lload 2
      // 478: pop2
      // 479: pop2
      // 47a: checkcast java/lang/MatchException
      // 47d: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 480: athrow
      // 481: ldc2_w -5631712741827387273
      // 484: lload 2
      // 485: pop2
      // 486: pop2
      // 487: getfield org/rusherhack/client/impl/Ű.ȧ I
      // 48a: ifgt 716
      // 48d: goto 49d
      // 490: ldc2_w -5647520163676283557
      // 493: lload 2
      // 494: pop2
      // 495: pop2
      // 496: checkcast java/lang/MatchException
      // 499: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 49c: athrow
      // 49d: aload 5
      // 49f: bipush 5
      // 4a0: bipush 2
      // 4a1: ishr
      // 4a2: dup
      // 4a3: dup
      // 4a4: pop2
      // 4a5: ldc2_w -5630021687092702155
      // 4a8: lload 2
      // 4a9: invokedynamic X (Ljava/lang/Object;ZJJ)D bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ae: ldc2_w 0.3
      // 4b1: dcmpg
      // 4b2: aload 4
      // 4b4: ifnull 516
      // 4b7: goto 4c7
      // 4ba: ldc2_w -5647520163676283557
      // 4bd: lload 2
      // 4be: pop2
      // 4bf: pop2
      // 4c0: checkcast java/lang/MatchException
      // 4c3: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4c6: athrow
      // 4c7: ifgt 4fb
      // 4ca: goto 4da
      // 4cd: ldc2_w -5647520163676283557
      // 4d0: lload 2
      // 4d1: pop2
      // 4d2: pop2
      // 4d3: checkcast java/lang/MatchException
      // 4d6: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4d9: athrow
      // 4da: aload 5
      // 4dc: bipush 3
      // 4dd: bipush 3
      // 4de: ixor
      // 4df: bipush 1
      // 4e0: dup
      // 4e1: pop2
      // 4e2: ldc2_w -5623149502002356542
      // 4e5: lload 2
      // 4e6: pop2
      // 4e7: pop2
      // 4e8: putfield org/rusherhack/client/impl/Ű.փ I
      // 4eb: goto 4fb
      // 4ee: ldc2_w -5647520163676283557
      // 4f1: lload 2
      // 4f2: pop2
      // 4f3: pop2
      // 4f4: checkcast java/lang/MatchException
      // 4f7: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4fa: athrow
      // 4fb: ldc2_w -5634800510495520464
      // 4fe: lload 2
      // 4ff: pop2
      // 500: pop2
      // 501: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 504: ldc2_w -5655498642440862426
      // 507: lload 2
      // 508: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50d: ldc2_w -5622912956118910539
      // 510: lload 2
      // 511: invokedynamic X (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 516: aload 4
      // 518: ifnull 54b
      // 51b: ifne 57a
      // 51e: goto 52e
      // 521: ldc2_w -5647520163676283557
      // 524: lload 2
      // 525: pop2
      // 526: pop2
      // 527: checkcast java/lang/MatchException
      // 52a: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 52d: athrow
      // 52e: aload 1
      // 52f: ldc2_w -5629950718782401935
      // 532: lload 2
      // 533: pop2
      // 534: pop2
      // 535: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 538: instanceof net/minecraft/class_2828
      // 53b: goto 54b
      // 53e: ldc2_w -5647520163676283557
      // 541: lload 2
      // 542: pop2
      // 543: pop2
      // 544: checkcast java/lang/MatchException
      // 547: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 54a: athrow
      // 54b: ifeq 57a
      // 54e: aload 5
      // 550: dup
      // 551: ldc2_w -5623149502002356542
      // 554: lload 2
      // 555: pop2
      // 556: pop2
      // 557: getfield org/rusherhack/client/impl/Ű.փ I
      // 55a: bipush 4
      // 55b: bipush 5
      // 55c: ixor
      // 55d: dup
      // 55e: dup
      // 55f: pop2
      // 560: iadd
      // 561: ldc2_w -5623149502002356542
      // 564: lload 2
      // 565: pop2
      // 566: pop2
      // 567: putfield org/rusherhack/client/impl/Ű.փ I
      // 56a: goto 57a
      // 56d: ldc2_w -5647520163676283557
      // 570: lload 2
      // 571: pop2
      // 572: pop2
      // 573: checkcast java/lang/MatchException
      // 576: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 579: athrow
      // 57a: aload 5
      // 57c: dup
      // 57d: ldc2_w -5623149502002356542
      // 580: lload 2
      // 581: pop2
      // 582: pop2
      // 583: getfield org/rusherhack/client/impl/Ű.փ I
      // 586: bipush 4
      // 587: bipush 1
      // 588: dup
      // 589: pop2
      // 58a: aload 4
      // 58c: ifnull 5ba
      // 58f: if_icmpgt 5b8
      // 592: goto 5a2
      // 595: ldc2_w -5647520163676283557
      // 598: lload 2
      // 599: pop2
      // 59a: pop2
      // 59b: checkcast java/lang/MatchException
      // 59e: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 5a1: athrow
      // 5a2: bipush 5
      // 5a3: bipush 2
      // 5a4: ishr
      // 5a5: dup
      // 5a6: dup
      // 5a7: pop2
      // 5a8: goto 5bc
      // 5ab: ldc2_w -5647520163676283557
      // 5ae: lload 2
      // 5af: pop2
      // 5b0: pop2
      // 5b1: checkcast java/lang/MatchException
      // 5b4: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 5b7: athrow
      // 5b8: bipush 0
      // 5b9: bipush 1
      // 5ba: dup
      // 5bb: pop2
      // 5bc: ldc2_w -5648783121282889667
      // 5bf: lload 2
      // 5c0: pop2
      // 5c1: pop2
      // 5c2: putfield org/rusherhack/client/impl/Ű.Ľ Z
      // 5c5: aload 5
      // 5c7: aload 4
      // 5c9: ifnull 65e
      // 5cc: ldc2_w -5648783121282889667
      // 5cf: lload 2
      // 5d0: pop2
      // 5d1: pop2
      // 5d2: getfield org/rusherhack/client/impl/Ű.Ľ Z
      // 5d5: ifeq 661
      // 5d8: goto 5e8
      // 5db: ldc2_w -5647520163676283557
      // 5de: lload 2
      // 5df: pop2
      // 5e0: pop2
      // 5e1: checkcast java/lang/MatchException
      // 5e4: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 5e7: athrow
      // 5e8: aload 1
      // 5e9: aload 5
      // 5eb: dup_x1
      // 5ec: ldc2_w -5654501105045179166
      // 5ef: lload 2
      // 5f0: pop2
      // 5f1: pop2
      // 5f2: getfield org/rusherhack/client/impl/Ű.Ң Ljava/util/concurrent/ConcurrentLinkedQueue;
      // 5f5: aload 1
      // 5f6: ldc2_w -5629950718782401935
      // 5f9: lload 2
      // 5fa: pop2
      // 5fb: pop2
      // 5fc: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 5ff: ldc2_w -5623019296213317425
      // 602: lload 2
      // 603: pop2
      // 604: pop2
      // 605: invokevirtual java/util/concurrent/ConcurrentLinkedQueue.add (Ljava/lang/Object;)Z
      // 608: aload 1
      // 609: bipush 3
      // 60a: bipush 5
      // 60b: iand
      // 60c: dup
      // 60d: dup
      // 60e: pop2
      // 60f: ldc2_w -5653964877936412758
      // 612: lload 2
      // 613: pop2
      // 614: pop2
      // 615: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 618: pop
      // 619: ldc2_w -5629950718782401935
      // 61c: lload 2
      // 61d: pop2
      // 61e: pop2
      // 61f: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 622: invokeinterface net/minecraft/class_2596.getClass ()Ljava/lang/Class; 1
      // 627: ldc2_w -5633843392170719123
      // 62a: lload 2
      // 62b: pop2
      // 62c: pop2
      // 62d: invokevirtual java/lang/Class.getSimpleName ()Ljava/lang/String;
      // 630: sipush 31348
      // 633: ldc2_w 1627440086082901554
      // 636: lload 2
      // 637: lxor
      // 638: pop2
      // 639: pop
      // 63a: ldc_w "queued "
      // 63d: swap
      // 63e: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 643: ldc2_w -5627223113436781026
      // 646: lload 2
      // 647: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64c: aload 5
      // 64e: goto 65e
      // 651: ldc2_w -5647520163676283557
      // 654: lload 2
      // 655: pop2
      // 656: pop2
      // 657: checkcast java/lang/MatchException
      // 65a: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 65d: athrow
      // 65e: goto 728
      // 661: aload 5
      // 663: ldc2_w -5654501105045179166
      // 666: lload 2
      // 667: pop2
      // 668: pop2
      // 669: getfield org/rusherhack/client/impl/Ű.Ң Ljava/util/concurrent/ConcurrentLinkedQueue;
      // 66c: ldc2_w -5631320989052170407
      // 66f: lload 2
      // 670: pop2
      // 671: pop2
      // 672: invokevirtual java/util/concurrent/ConcurrentLinkedQueue.poll ()Ljava/lang/Object;
      // 675: checkcast net/minecraft/class_2596
      // 678: dup
      // 679: astore 0
      // 67a: ifnull 6db
      // 67d: aload 5
      // 67f: aload 0
      // 680: dup
      // 681: ldc2_w -5651828121073336931
      // 684: lload 2
      // 685: invokedynamic Ä (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68a: invokeinterface net/minecraft/class_2596.getClass ()Ljava/lang/Class; 1
      // 68f: ldc2_w -5633843392170719123
      // 692: lload 2
      // 693: pop2
      // 694: pop2
      // 695: invokevirtual java/lang/Class.getSimpleName ()Ljava/lang/String;
      // 698: sipush 6195
      // 69b: ldc2_w 1569108184485377027
      // 69e: lload 2
      // 69f: lxor
      // 6a0: pop2
      // 6a1: pop
      // 6a2: ldc_w "sent queued packet "
      // 6a5: swap
      // 6a6: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 6ab: ldc2_w -5627223113436781026
      // 6ae: lload 2
      // 6af: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b4: aload 5
      // 6b6: aload 4
      // 6b8: ifnull 713
      // 6bb: goto 6cb
      // 6be: ldc2_w -5647520163676283557
      // 6c1: lload 2
      // 6c2: pop2
      // 6c3: pop2
      // 6c4: checkcast java/lang/MatchException
      // 6c7: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 6ca: athrow
      // 6cb: goto 663
      // 6ce: ldc2_w -5647520163676283557
      // 6d1: lload 2
      // 6d2: pop2
      // 6d3: pop2
      // 6d4: checkcast java/lang/MatchException
      // 6d7: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 6da: athrow
      // 6db: aload 5
      // 6dd: aload 1
      // 6de: ldc2_w -5629950718782401935
      // 6e1: lload 2
      // 6e2: pop2
      // 6e3: pop2
      // 6e4: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 6e7: invokeinterface net/minecraft/class_2596.getClass ()Ljava/lang/Class; 1
      // 6ec: ldc2_w -5633843392170719123
      // 6ef: lload 2
      // 6f0: pop2
      // 6f1: pop2
      // 6f2: invokevirtual java/lang/Class.getSimpleName ()Ljava/lang/String;
      // 6f5: sipush 5803
      // 6f8: ldc2_w 4275399573492841098
      // 6fb: lload 2
      // 6fc: lxor
      // 6fd: pop2
      // 6fe: pop
      // 6ff: ldc_w "real "
      // 702: swap
      // 703: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 708: ldc2_w -5627223113436781026
      // 70b: lload 2
      // 70c: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 711: aload 5
      // 713: goto 728
      // 716: aload 5
      // 718: dup
      // 719: bipush 3
      // 71a: bipush 2
      // 71b: ishr
      // 71c: bipush 1
      // 71d: dup
      // 71e: pop2
      // 71f: ldc2_w -5648783121282889667
      // 722: lload 2
      // 723: pop2
      // 724: pop2
      // 725: putfield org/rusherhack/client/impl/Ű.Ľ Z
      // 728: ldc2_w -5648783121282889667
      // 72b: lload 2
      // 72c: pop2
      // 72d: pop2
      // 72e: getfield org/rusherhack/client/impl/Ű.Ľ Z
      // 731: aload 4
      // 733: ifnull 782
      // 736: ifne 790
      // 739: goto 749
      // 73c: ldc2_w -5647520163676283557
      // 73f: lload 2
      // 740: pop2
      // 741: pop2
      // 742: checkcast java/lang/MatchException
      // 745: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 748: athrow
      // 749: aload 5
      // 74b: aload 4
      // 74d: ifnull 787
      // 750: goto 760
      // 753: ldc2_w -5647520163676283557
      // 756: lload 2
      // 757: pop2
      // 758: pop2
      // 759: checkcast java/lang/MatchException
      // 75c: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 75f: athrow
      // 760: ldc2_w -5654501105045179166
      // 763: lload 2
      // 764: pop2
      // 765: pop2
      // 766: getfield org/rusherhack/client/impl/Ű.Ң Ljava/util/concurrent/ConcurrentLinkedQueue;
      // 769: ldc2_w -5628184327255421667
      // 76c: lload 2
      // 76d: pop2
      // 76e: pop2
      // 76f: invokevirtual java/util/concurrent/ConcurrentLinkedQueue.isEmpty ()Z
      // 772: goto 782
      // 775: ldc2_w -5647520163676283557
      // 778: lload 2
      // 779: pop2
      // 77a: pop2
      // 77b: checkcast java/lang/MatchException
      // 77e: invokestatic org/rusherhack/client/impl/Ű.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 781: athrow
      // 782: ifne 790
      // 785: aload 5
      // 787: ldc2_w -5627503987455453492
      // 78a: lload 2
      // 78b: invokedynamic X (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C7F15E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 790: return
   }

   @Subscribe
   private void Ю(EventRenderEntity$State param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_C7F15E.a J
      // 003: ldc2_w 35015490495247
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 2634968670490434353
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w 2636252175197882598
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_C7F15E.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 021: ldc2_w 2633930335169531353
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast org/rusherhack/client/impl/Enum_99D23D
      // 02d: ldc2_w 2659478176989440718
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: getstatic org/rusherhack/client/impl/Enum_99D23D.BOOST Lorg/rusherhack/client/impl/Enum_99D23D;
      // 036: ldc2_w 2664475052621955079
      // 039: lload 2
      // 03a: pop2
      // 03b: pop2
      // 03c: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 03f: aload 4
      // 041: ifnull 165
      // 044: ifeq 13c
      // 047: goto 057
      // 04a: ldc2_w 2639106374279399515
      // 04d: lload 2
      // 04e: pop2
      // 04f: pop2
      // 050: checkcast java/lang/MatchException
      // 053: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 056: athrow
      // 057: aload 5
      // 059: ldc2_w 2632359714142445784
      // 05c: lload 2
      // 05d: pop2
      // 05e: pop2
      // 05f: getfield org/rusherhack/client/impl/Module_C7F15E.Ƣ Lorg/rusherhack/core/setting/BooleanSetting;
      // 062: ldc2_w 2633930335169531353
      // 065: lload 2
      // 066: pop2
      // 067: pop2
      // 068: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 06b: checkcast java/lang/Boolean
      // 06e: ldc2_w 2639887629584197246
      // 071: lload 2
      // 072: pop2
      // 073: pop2
      // 074: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 077: aload 4
      // 079: ifnull 165
      // 07c: goto 08c
      // 07f: ldc2_w 2639106374279399515
      // 082: lload 2
      // 083: pop2
      // 084: pop2
      // 085: checkcast java/lang/MatchException
      // 088: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 08b: athrow
      // 08c: ifeq 13c
      // 08f: goto 09f
      // 092: ldc2_w 2639106374279399515
      // 095: lload 2
      // 096: pop2
      // 097: pop2
      // 098: checkcast java/lang/MatchException
      // 09b: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 09e: athrow
      // 09f: ldc2_w 2651826181508504624
      // 0a2: lload 2
      // 0a3: pop2
      // 0a4: pop2
      // 0a5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0a8: ldc2_w 2631130105778753574
      // 0ab: lload 2
      // 0ac: pop2
      // 0ad: pop2
      // 0ae: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0b1: ldc2_w 2656364286588206520
      // 0b4: lload 2
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: invokevirtual net/minecraft/class_1309.method_6128 ()Z
      // 0ba: aload 4
      // 0bc: ifnull 165
      // 0bf: goto 0cf
      // 0c2: ldc2_w 2639106374279399515
      // 0c5: lload 2
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: checkcast java/lang/MatchException
      // 0cb: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ce: athrow
      // 0cf: ifeq 13c
      // 0d2: goto 0e2
      // 0d5: ldc2_w 2639106374279399515
      // 0d8: lload 2
      // 0d9: pop2
      // 0da: pop2
      // 0db: checkcast java/lang/MatchException
      // 0de: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0e1: athrow
      // 0e2: aload 1
      // 0e3: ldc2_w 2665705933562667190
      // 0e6: lload 2
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: invokevirtual org/rusherhack/client/api/events/render/EventRenderEntity$State.getRenderState ()Lnet/minecraft/class_10017;
      // 0ec: dup
      // 0ed: astore 0
      // 0ee: instanceof net/minecraft/class_10042
      // 0f1: aload 4
      // 0f3: ifnull 165
      // 0f6: ifeq 13c
      // 0f9: goto 109
      // 0fc: ldc2_w 2639106374279399515
      // 0ff: lload 2
      // 100: pop2
      // 101: pop2
      // 102: checkcast java/lang/MatchException
      // 105: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 108: athrow
      // 109: aload 0
      // 10a: checkcast net/minecraft/class_10042
      // 10d: dup
      // 10e: pop
      // 10f: aload 5
      // 111: ldc2_w 2652951860355540494
      // 114: lload 2
      // 115: pop2
      // 116: pop2
      // 117: getfield org/rusherhack/client/impl/Module_C7F15E.Ğ Lorg/rusherhack/client/impl/C_391545;
      // 11a: ldc2_w 2636758513306293875
      // 11d: lload 2
      // 11e: pop2
      // 11f: pop2
      // 120: invokevirtual org/rusherhack/client/impl/C_391545.ŷ ()F
      // 123: ldc2_w 2630736121769414099
      // 126: lload 2
      // 127: pop2
      // 128: pop2
      // 129: putfield net/minecraft/class_10042.field_53448 F
      // 12c: goto 13c
      // 12f: ldc2_w 2639106374279399515
      // 132: lload 2
      // 133: pop2
      // 134: pop2
      // 135: checkcast java/lang/MatchException
      // 138: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 13b: athrow
      // 13c: aload 5
      // 13e: ldc2_w 2636252175197882598
      // 141: lload 2
      // 142: pop2
      // 143: pop2
      // 144: getfield org/rusherhack/client/impl/Module_C7F15E.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 147: ldc2_w 2633930335169531353
      // 14a: lload 2
      // 14b: pop2
      // 14c: pop2
      // 14d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 150: checkcast org/rusherhack/client/impl/Enum_99D23D
      // 153: ldc2_w 2655903996074588896
      // 156: lload 2
      // 157: pop2
      // 158: pop2
      // 159: getstatic org/rusherhack/client/impl/Enum_99D23D.PITCH_PILOT Lorg/rusherhack/client/impl/Enum_99D23D;
      // 15c: ldc2_w 2664475052621955079
      // 15f: lload 2
      // 160: pop2
      // 161: pop2
      // 162: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 165: aload 4
      // 167: ifnull 1a8
      // 16a: ifeq 1fc
      // 16d: goto 17d
      // 170: ldc2_w 2639106374279399515
      // 173: lload 2
      // 174: pop2
      // 175: pop2
      // 176: checkcast java/lang/MatchException
      // 179: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 17c: athrow
      // 17d: ldc2_w 2651826181508504624
      // 180: lload 2
      // 181: pop2
      // 182: pop2
      // 183: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 186: ldc2_w 2631130105778753574
      // 189: lload 2
      // 18a: pop2
      // 18b: pop2
      // 18c: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 18f: ldc2_w 2656364286588206520
      // 192: lload 2
      // 193: pop2
      // 194: pop2
      // 195: invokevirtual net/minecraft/class_1309.method_6128 ()Z
      // 198: goto 1a8
      // 19b: ldc2_w 2639106374279399515
      // 19e: lload 2
      // 19f: pop2
      // 1a0: pop2
      // 1a1: checkcast java/lang/MatchException
      // 1a4: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1a7: athrow
      // 1a8: ifeq 1fc
      // 1ab: aload 1
      // 1ac: ldc2_w 2665705933562667190
      // 1af: lload 2
      // 1b0: pop2
      // 1b1: pop2
      // 1b2: invokevirtual org/rusherhack/client/api/events/render/EventRenderEntity$State.getRenderState ()Lnet/minecraft/class_10017;
      // 1b5: dup
      // 1b6: astore 0
      // 1b7: aload 4
      // 1b9: ifnull 1e3
      // 1bc: instanceof net/minecraft/class_10042
      // 1bf: ifeq 1fc
      // 1c2: goto 1d2
      // 1c5: ldc2_w 2639106374279399515
      // 1c8: lload 2
      // 1c9: pop2
      // 1ca: pop2
      // 1cb: checkcast java/lang/MatchException
      // 1ce: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1d1: athrow
      // 1d2: aload 0
      // 1d3: goto 1e3
      // 1d6: ldc2_w 2639106374279399515
      // 1d9: lload 2
      // 1da: pop2
      // 1db: pop2
      // 1dc: checkcast java/lang/MatchException
      // 1df: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1e2: athrow
      // 1e3: checkcast net/minecraft/class_10042
      // 1e6: dup
      // 1e7: pop
      // 1e8: aload 5
      // 1ea: ldc2_w 2639492818778292625
      // 1ed: lload 2
      // 1ee: pop2
      // 1ef: pop2
      // 1f0: getfield org/rusherhack/client/impl/Module_C7F15E.ԛ F
      // 1f3: ldc2_w 2630736121769414099
      // 1f6: lload 2
      // 1f7: pop2
      // 1f8: pop2
      // 1f9: putfield net/minecraft/class_10042.field_53448 F
      // 1fc: return
   }

   private float ҏ(PlayerInput param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_C7F15E.a J
      // 003: ldc2_w 102040363545471
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 8422022799335213889
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 5
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w 8425386743274225425
      // 01b: lload 3
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.jumping ()Z
      // 021: aload 5
      // 023: ifnull 075
      // 026: ifeq 06b
      // 029: goto 039
      // 02c: ldc2_w 8426162702147442731
      // 02f: lload 3
      // 030: pop2
      // 031: pop2
      // 032: checkcast java/lang/MatchException
      // 035: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 038: athrow
      // 039: aload 0
      // 03a: ldc2_w 8402132273355022215
      // 03d: lload 3
      // 03e: pop2
      // 03f: pop2
      // 040: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.hasHorizontalInput ()Z
      // 043: ifeq 067
      // 046: goto 056
      // 049: ldc2_w 8426162702147442731
      // 04c: lload 3
      // 04d: pop2
      // 04e: pop2
      // 04f: checkcast java/lang/MatchException
      // 052: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 055: athrow
      // 056: ldc_w -35.0
      // 059: freturn
      // 05a: ldc2_w 8426162702147442731
      // 05d: lload 3
      // 05e: pop2
      // 05f: pop2
      // 060: checkcast java/lang/MatchException
      // 063: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 066: athrow
      // 067: ldc_w -90.0
      // 06a: freturn
      // 06b: aload 0
      // 06c: ldc2_w 8426910104376352588
      // 06f: lload 3
      // 070: pop2
      // 071: pop2
      // 072: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.sneaking ()Z
      // 075: aload 5
      // 077: ifnull 0c9
      // 07a: ifeq 0bf
      // 07d: goto 08d
      // 080: ldc2_w 8426162702147442731
      // 083: lload 3
      // 084: pop2
      // 085: pop2
      // 086: checkcast java/lang/MatchException
      // 089: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 08c: athrow
      // 08d: aload 0
      // 08e: ldc2_w 8402132273355022215
      // 091: lload 3
      // 092: pop2
      // 093: pop2
      // 094: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.hasHorizontalInput ()Z
      // 097: ifeq 0bb
      // 09a: goto 0aa
      // 09d: ldc2_w 8426162702147442731
      // 0a0: lload 3
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: checkcast java/lang/MatchException
      // 0a6: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a9: athrow
      // 0aa: ldc_w 35.0
      // 0ad: freturn
      // 0ae: ldc2_w 8426162702147442731
      // 0b1: lload 3
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: checkcast java/lang/MatchException
      // 0b7: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ba: athrow
      // 0bb: ldc_w 90.0
      // 0be: freturn
      // 0bf: aload 0
      // 0c0: ldc2_w 8402132273355022215
      // 0c3: lload 3
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.hasHorizontalInput ()Z
      // 0c9: aload 5
      // 0cb: ifnull 143
      // 0ce: ifeq 124
      // 0d1: goto 0e1
      // 0d4: ldc2_w 8426162702147442731
      // 0d7: lload 3
      // 0d8: pop2
      // 0d9: pop2
      // 0da: checkcast java/lang/MatchException
      // 0dd: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0e0: athrow
      // 0e1: aload 1
      // 0e2: ldc2_w 8429853607248012677
      // 0e5: lload 3
      // 0e6: pop2
      // 0e7: pop2
      // 0e8: getfield org/rusherhack/client/impl/Module_C7F15E.В I
      // 0eb: aload 5
      // 0ed: ifnull 143
      // 0f0: goto 100
      // 0f3: ldc2_w 8426162702147442731
      // 0f6: lload 3
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: checkcast java/lang/MatchException
      // 0fc: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ff: athrow
      // 100: iflt 124
      // 103: goto 113
      // 106: ldc2_w 8426162702147442731
      // 109: lload 3
      // 10a: pop2
      // 10b: pop2
      // 10c: checkcast java/lang/MatchException
      // 10f: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 112: athrow
      // 113: ldc_w -1.0547
      // 116: freturn
      // 117: ldc2_w 8426162702147442731
      // 11a: lload 3
      // 11b: pop2
      // 11c: pop2
      // 11d: checkcast java/lang/MatchException
      // 120: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 123: athrow
      // 124: aload 1
      // 125: ldc2_w 8422357749004665591
      // 128: lload 3
      // 129: pop2
      // 12a: pop2
      // 12b: getfield org/rusherhack/client/impl/Module_C7F15E.ώ Lorg/rusherhack/core/setting/BooleanSetting;
      // 12e: ldc2_w 8430134569715867049
      // 131: lload 3
      // 132: pop2
      // 133: pop2
      // 134: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 137: checkcast java/lang/Boolean
      // 13a: ldc2_w 8417932324247713294
      // 13d: lload 3
      // 13e: pop2
      // 13f: pop2
      // 140: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 143: aload 5
      // 145: ifnull 18a
      // 148: ifeq 1ea
      // 14b: goto 15b
      // 14e: ldc2_w 8426162702147442731
      // 151: lload 3
      // 152: pop2
      // 153: pop2
      // 154: checkcast java/lang/MatchException
      // 157: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 15a: athrow
      // 15b: aload 1
      // 15c: ldc2_w 8400783436598961073
      // 15f: lload 3
      // 160: pop2
      // 161: pop2
      // 162: getfield org/rusherhack/client/impl/Module_C7F15E.ҋ Lorg/rusherhack/core/setting/BooleanSetting;
      // 165: ldc2_w 8430134569715867049
      // 168: lload 3
      // 169: pop2
      // 16a: pop2
      // 16b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 16e: checkcast java/lang/Boolean
      // 171: ldc2_w 8417932324247713294
      // 174: lload 3
      // 175: pop2
      // 176: pop2
      // 177: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 17a: goto 18a
      // 17d: ldc2_w 8426162702147442731
      // 180: lload 3
      // 181: pop2
      // 182: pop2
      // 183: checkcast java/lang/MatchException
      // 186: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 189: athrow
      // 18a: aload 5
      // 18c: ifnull 1d2
      // 18f: ifeq 1d5
      // 192: goto 1a2
      // 195: ldc2_w 8426162702147442731
      // 198: lload 3
      // 199: pop2
      // 19a: pop2
      // 19b: checkcast java/lang/MatchException
      // 19e: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1a1: athrow
      // 1a2: ldc2_w 8412001492871236672
      // 1a5: lload 3
      // 1a6: pop2
      // 1a7: pop2
      // 1a8: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1ab: ldc2_w 8427332158011932758
      // 1ae: lload 3
      // 1af: pop2
      // 1b0: pop2
      // 1b1: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1b4: ldc2_w 8428092064495223443
      // 1b7: lload 3
      // 1b8: pop2
      // 1b9: pop2
      // 1ba: getfield net/minecraft/class_1297.field_6012 I
      // 1bd: bipush 2
      // 1be: bipush 1
      // 1bf: dup
      // 1c0: pop2
      // 1c1: irem
      // 1c2: goto 1d2
      // 1c5: ldc2_w 8426162702147442731
      // 1c8: lload 3
      // 1c9: pop2
      // 1ca: pop2
      // 1cb: checkcast java/lang/MatchException
      // 1ce: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1d1: athrow
      // 1d2: ifle 1e6
      // 1d5: ldc_w -90.0
      // 1d8: freturn
      // 1d9: ldc2_w 8426162702147442731
      // 1dc: lload 3
      // 1dd: pop2
      // 1de: pop2
      // 1df: checkcast java/lang/MatchException
      // 1e2: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1e5: athrow
      // 1e6: ldc_w 90.0
      // 1e9: freturn
      // 1ea: fload 2
      // 1eb: freturn
   }

   @Override
   public void onDisable() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_C7F15E.a J
      // 003: ldc2_w 52777775890921
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -4145732973253658153
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 3
      // 012: aload 0
      // 013: aload 3
      // 014: ifnull 0bb
      // 017: ldc2_w -4178657099456521666
      // 01a: lload 1
      // 01b: pop2
      // 01c: pop2
      // 01d: getfield org/rusherhack/client/impl/Module_C7F15E.º Lnet/minecraft/class_1671;
      // 020: ifnull 08f
      // 023: goto 033
      // 026: ldc2_w -4145050418081273155
      // 029: lload 1
      // 02a: pop2
      // 02b: pop2
      // 02c: checkcast java/lang/MatchException
      // 02f: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 032: athrow
      // 033: ldc2_w -4167234812526985514
      // 036: lload 1
      // 037: pop2
      // 038: pop2
      // 039: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 03c: aload 3
      // 03d: ifnull 0cd
      // 040: goto 050
      // 043: ldc2_w -4145050418081273155
      // 046: lload 1
      // 047: pop2
      // 048: pop2
      // 049: checkcast java/lang/MatchException
      // 04c: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 04f: athrow
      // 050: ldc2_w -4149652875600550883
      // 053: lload 1
      // 054: pop2
      // 055: pop2
      // 056: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 059: ifnull 08f
      // 05c: goto 06c
      // 05f: ldc2_w -4145050418081273155
      // 062: lload 1
      // 063: pop2
      // 064: pop2
      // 065: checkcast java/lang/MatchException
      // 068: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 06b: athrow
      // 06c: aload 0
      // 06d: ldc2_w -4178657099456521666
      // 070: lload 1
      // 071: pop2
      // 072: pop2
      // 073: getfield org/rusherhack/client/impl/Module_C7F15E.º Lnet/minecraft/class_1671;
      // 076: ldc2_w -4164042994444107723
      // 079: lload 1
      // 07a: pop2
      // 07b: pop2
      // 07c: invokevirtual net/minecraft/class_1297.method_31472 ()V
      // 07f: goto 08f
      // 082: ldc2_w -4145050418081273155
      // 085: lload 1
      // 086: pop2
      // 087: pop2
      // 088: checkcast java/lang/MatchException
      // 08b: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 08e: athrow
      // 08f: aload 0
      // 090: bipush 3
      // 091: bipush 2
      // 092: ishr
      // 093: aload 0
      // 094: dup_x1
      // 095: bipush 3
      // 096: bipush 4
      // 097: iand
      // 098: aload 0
      // 099: aconst_null
      // 09a: ldc2_w -4178657099456521666
      // 09d: lload 1
      // 09e: pop2
      // 09f: pop2
      // 0a0: putfield org/rusherhack/client/impl/Module_C7F15E.º Lnet/minecraft/class_1671;
      // 0a3: bipush 1
      // 0a4: dup
      // 0a5: pop2
      // 0a6: ldc2_w -4146619170563600022
      // 0a9: lload 1
      // 0aa: pop2
      // 0ab: pop2
      // 0ac: putfield org/rusherhack/client/impl/Module_C7F15E.ð Z
      // 0af: bipush 1
      // 0b0: dup
      // 0b1: pop2
      // 0b2: ldc2_w -4173327902430930797
      // 0b5: lload 1
      // 0b6: pop2
      // 0b7: pop2
      // 0b8: putfield org/rusherhack/client/impl/Module_C7F15E.ù Z
      // 0bb: ldc2_w -4178990541074472662
      // 0be: lload 1
      // 0bf: pop2
      // 0c0: pop2
      // 0c1: invokevirtual org/rusherhack/client/impl/Module_C7F15E.қ ()V
      // 0c4: ldc2_w -4167234812526985514
      // 0c7: lload 1
      // 0c8: pop2
      // 0c9: pop2
      // 0ca: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0cd: ldc2_w -4150760586641296704
      // 0d0: lload 1
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0d6: aload 3
      // 0d7: ifnull 215
      // 0da: ifnull 202
      // 0dd: goto 0ed
      // 0e0: ldc2_w -4145050418081273155
      // 0e3: lload 1
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: checkcast java/lang/MatchException
      // 0e9: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ec: athrow
      // 0ed: aload 0
      // 0ee: ldc2_w -4146699552410326528
      // 0f1: lload 1
      // 0f2: pop2
      // 0f3: pop2
      // 0f4: getfield org/rusherhack/client/impl/Module_C7F15E.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 0f7: ldc2_w -4149022006728380609
      // 0fa: lload 1
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 100: checkcast org/rusherhack/client/impl/Enum_99D23D
      // 103: ldc2_w -4146483072458754515
      // 106: lload 1
      // 107: pop2
      // 108: pop2
      // 109: getstatic org/rusherhack/client/impl/Enum_99D23D.BOUNCE Lorg/rusherhack/client/impl/Enum_99D23D;
      // 10c: ldc2_w -4171404001479826719
      // 10f: lload 1
      // 110: pop2
      // 111: pop2
      // 112: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 115: aload 3
      // 116: ifnull 174
      // 119: goto 129
      // 11c: ldc2_w -4145050418081273155
      // 11f: lload 1
      // 120: pop2
      // 121: pop2
      // 122: checkcast java/lang/MatchException
      // 125: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 128: athrow
      // 129: ifne 1d1
      // 12c: goto 13c
      // 12f: ldc2_w -4145050418081273155
      // 132: lload 1
      // 133: pop2
      // 134: pop2
      // 135: checkcast java/lang/MatchException
      // 138: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 13b: athrow
      // 13c: aload 0
      // 13d: ldc2_w -4146699552410326528
      // 140: lload 1
      // 141: pop2
      // 142: pop2
      // 143: getfield org/rusherhack/client/impl/Module_C7F15E.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 146: ldc2_w -4149022006728380609
      // 149: lload 1
      // 14a: pop2
      // 14b: pop2
      // 14c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 14f: checkcast org/rusherhack/client/impl/Enum_99D23D
      // 152: ldc2_w -4144280695125466840
      // 155: lload 1
      // 156: pop2
      // 157: pop2
      // 158: getstatic org/rusherhack/client/impl/Enum_99D23D.PACKET Lorg/rusherhack/client/impl/Enum_99D23D;
      // 15b: ldc2_w -4171404001479826719
      // 15e: lload 1
      // 15f: pop2
      // 160: pop2
      // 161: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 164: goto 174
      // 167: ldc2_w -4145050418081273155
      // 16a: lload 1
      // 16b: pop2
      // 16c: pop2
      // 16d: checkcast java/lang/MatchException
      // 170: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 173: athrow
      // 174: aload 3
      // 175: ifnull 221
      // 178: ifeq 202
      // 17b: goto 18b
      // 17e: ldc2_w -4145050418081273155
      // 181: lload 1
      // 182: pop2
      // 183: pop2
      // 184: checkcast java/lang/MatchException
      // 187: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 18a: athrow
      // 18b: aload 0
      // 18c: ldc2_w -4167421384805355367
      // 18f: lload 1
      // 190: pop2
      // 191: pop2
      // 192: getfield org/rusherhack/client/impl/Module_C7F15E.Ȁ Lorg/rusherhack/core/setting/BooleanSetting;
      // 195: ldc2_w -4149022006728380609
      // 198: lload 1
      // 199: pop2
      // 19a: pop2
      // 19b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 19e: checkcast java/lang/Boolean
      // 1a1: ldc2_w -4159940571766815592
      // 1a4: lload 1
      // 1a5: pop2
      // 1a6: pop2
      // 1a7: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1aa: aload 3
      // 1ab: ifnull 221
      // 1ae: goto 1be
      // 1b1: ldc2_w -4145050418081273155
      // 1b4: lload 1
      // 1b5: pop2
      // 1b6: pop2
      // 1b7: checkcast java/lang/MatchException
      // 1ba: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1bd: athrow
      // 1be: ifeq 202
      // 1c1: goto 1d1
      // 1c4: ldc2_w -4145050418081273155
      // 1c7: lload 1
      // 1c8: pop2
      // 1c9: pop2
      // 1ca: checkcast java/lang/MatchException
      // 1cd: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1d0: athrow
      // 1d1: ldc2_w -4167234812526985514
      // 1d4: lload 1
      // 1d5: pop2
      // 1d6: pop2
      // 1d7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1da: ldc2_w -4150760586641296704
      // 1dd: lload 1
      // 1de: pop2
      // 1df: pop2
      // 1e0: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1e3: bipush 2
      // 1e4: bipush 5
      // 1e5: iand
      // 1e6: bipush 1
      // 1e7: dup
      // 1e8: pop2
      // 1e9: ldc2_w -4144879496983018286
      // 1ec: lload 1
      // 1ed: pop2
      // 1ee: pop2
      // 1ef: invokevirtual net/minecraft/class_1309.method_5728 (Z)V
      // 1f2: goto 202
      // 1f5: ldc2_w -4145050418081273155
      // 1f8: lload 1
      // 1f9: pop2
      // 1fa: pop2
      // 1fb: checkcast java/lang/MatchException
      // 1fe: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 201: athrow
      // 202: aload 0
      // 203: ldc2_w -4176052702666555081
      // 206: lload 1
      // 207: pop2
      // 208: pop2
      // 209: getfield org/rusherhack/client/impl/Module_C7F15E.Η Lorg/rusherhack/core/setting/BooleanSetting;
      // 20c: ldc2_w -4149022006728380609
      // 20f: lload 1
      // 210: pop2
      // 211: pop2
      // 212: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 215: checkcast java/lang/Boolean
      // 218: ldc2_w -4159940571766815592
      // 21b: lload 1
      // 21c: pop2
      // 21d: pop2
      // 21e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 221: ifeq 22d
      // 224: ldc2_w -4163714216642657133
      // 227: lload 1
      // 228: pop2
      // 229: pop2
      // 22a: invokestatic org/rusherhack/client/impl/ɤ.Ȇ ()V
      // 22d: return
   }

   private double Ј(PlayerInput param1, double param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_C7F15E.a J
      // 003: ldc2_w 47774868561713
      // 006: lxor
      // 007: lstore 4
      // 009: aload 0
      // 00a: aload 1
      // 00b: astore 0
      // 00c: astore 1
      // 00d: ldc2_w -7444592431899400433
      // 010: lload 4
      // 012: pop2
      // 013: pop2
      // 014: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 017: dload 2
      // 018: dstore 7
      // 01a: astore 6
      // 01c: aload 1
      // 01d: aload 6
      // 01f: ifnull 1e1
      // 022: ldc2_w -7445596111100971816
      // 025: lload 4
      // 027: pop2
      // 028: pop2
      // 029: getfield org/rusherhack/client/impl/Module_C7F15E.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 02c: ldc2_w -7443415523751530009
      // 02f: lload 4
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 036: checkcast org/rusherhack/client/impl/Enum_99D23D
      // 039: ldc2_w -7432680391777190895
      // 03c: lload 4
      // 03e: pop2
      // 03f: pop2
      // 040: getfield org/rusherhack/client/impl/Enum_99D23D.acceleration Lorg/rusherhack/core/setting/BooleanSetting;
      // 043: ldc2_w -7443415523751530009
      // 046: lload 4
      // 048: pop2
      // 049: pop2
      // 04a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 04d: checkcast java/lang/Boolean
      // 050: ldc2_w -7449807674144794048
      // 053: lload 4
      // 055: pop2
      // 056: pop2
      // 057: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 05a: ifeq 1e0
      // 05d: goto 06e
      // 060: ldc2_w -7448450310111349659
      // 063: lload 4
      // 065: pop2
      // 066: pop2
      // 067: checkcast java/lang/MatchException
      // 06a: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 06d: athrow
      // 06e: aload 1
      // 06f: ldc2_w -7429848624122382766
      // 072: lload 4
      // 074: pop2
      // 075: pop2
      // 076: getfield org/rusherhack/client/impl/Module_C7F15E.ϊ D
      // 079: dload 2
      // 07a: dcmpl
      // 07b: aload 6
      // 07d: ifnull 0bc
      // 080: goto 091
      // 083: ldc2_w -7448450310111349659
      // 086: lload 4
      // 088: pop2
      // 089: pop2
      // 08a: checkcast java/lang/MatchException
      // 08d: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 090: athrow
      // 091: ifle 0b1
      // 094: goto 0a5
      // 097: ldc2_w -7448450310111349659
      // 09a: lload 4
      // 09c: pop2
      // 09d: pop2
      // 09e: checkcast java/lang/MatchException
      // 0a1: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a4: athrow
      // 0a5: aload 1
      // 0a6: ldc2_w -7429848624122382766
      // 0a9: lload 4
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: getfield org/rusherhack/client/impl/Module_C7F15E.ϊ D
      // 0b0: dstore 2
      // 0b1: aload 0
      // 0b2: ldc2_w -7434271505906322487
      // 0b5: lload 4
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.hasHorizontalInput ()Z
      // 0bc: aload 6
      // 0be: ifnull 104
      // 0c1: ifeq 14b
      // 0c4: goto 0d5
      // 0c7: ldc2_w -7448450310111349659
      // 0ca: lload 4
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: checkcast java/lang/MatchException
      // 0d1: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d4: athrow
      // 0d5: ldc2_w -7425563359913992178
      // 0d8: lload 4
      // 0da: pop2
      // 0db: pop2
      // 0dc: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0df: ldc2_w -7440630137973249000
      // 0e2: lload 4
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0e9: ldc2_w -7437318991690526581
      // 0ec: lload 4
      // 0ee: pop2
      // 0ef: pop2
      // 0f0: invokevirtual net/minecraft/class_1297.method_24828 ()Z
      // 0f3: goto 104
      // 0f6: ldc2_w -7448450310111349659
      // 0f9: lload 4
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: checkcast java/lang/MatchException
      // 100: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 103: athrow
      // 104: ifne 14b
      // 107: dload 2
      // 108: aload 1
      // 109: ldc2_w -7445596111100971816
      // 10c: lload 4
      // 10e: pop2
      // 10f: pop2
      // 110: getfield org/rusherhack/client/impl/Module_C7F15E.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 113: ldc2_w -7443415523751530009
      // 116: lload 4
      // 118: pop2
      // 119: pop2
      // 11a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 11d: checkcast org/rusherhack/client/impl/Enum_99D23D
      // 120: ldc2_w -7436592775138863654
      // 123: lload 4
      // 125: pop2
      // 126: pop2
      // 127: getfield org/rusherhack/client/impl/Enum_99D23D.accelerationSpeed Lorg/rusherhack/core/setting/NumberSetting;
      // 12a: ldc2_w -7443415523751530009
      // 12d: lload 4
      // 12f: pop2
      // 130: pop2
      // 131: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 134: checkcast java/lang/Double
      // 137: ldc2_w -7442595398976822083
      // 13a: lload 4
      // 13c: pop2
      // 13d: pop2
      // 13e: invokevirtual java/lang/Double.doubleValue ()D
      // 141: ldc2_w 20.0
      // 144: ddiv
      // 145: dadd
      // 146: dup2
      // 147: dstore 2
      // 148: goto 15b
      // 14b: aload 1
      // 14c: dload 7
      // 14e: ldc2_w -7429848624122382766
      // 151: lload 4
      // 153: pop2
      // 154: pop2
      // 155: putfield org/rusherhack/client/impl/Module_C7F15E.ϊ D
      // 158: dload 7
      // 15a: dreturn
      // 15b: aload 1
      // 15c: ldc2_w -7445596111100971816
      // 15f: lload 4
      // 161: pop2
      // 162: pop2
      // 163: getfield org/rusherhack/client/impl/Module_C7F15E.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 166: ldc2_w -7443415523751530009
      // 169: lload 4
      // 16b: pop2
      // 16c: pop2
      // 16d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 170: checkcast org/rusherhack/client/impl/Enum_99D23D
      // 173: ldc2_w -7440654473567142394
      // 176: lload 4
      // 178: pop2
      // 179: pop2
      // 17a: getfield org/rusherhack/client/impl/Enum_99D23D.accelerationMaxSpeed Lorg/rusherhack/core/setting/NumberSetting;
      // 17d: ldc2_w -7443415523751530009
      // 180: lload 4
      // 182: pop2
      // 183: pop2
      // 184: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 187: checkcast java/lang/Double
      // 18a: ldc2_w -7442595398976822083
      // 18d: lload 4
      // 18f: pop2
      // 190: pop2
      // 191: invokevirtual java/lang/Double.doubleValue ()D
      // 194: dcmpl
      // 195: ifle 1d2
      // 198: aload 1
      // 199: ldc2_w -7445596111100971816
      // 19c: lload 4
      // 19e: pop2
      // 19f: pop2
      // 1a0: getfield org/rusherhack/client/impl/Module_C7F15E.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 1a3: ldc2_w -7443415523751530009
      // 1a6: lload 4
      // 1a8: pop2
      // 1a9: pop2
      // 1aa: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1ad: checkcast org/rusherhack/client/impl/Enum_99D23D
      // 1b0: ldc2_w -7440654473567142394
      // 1b3: lload 4
      // 1b5: pop2
      // 1b6: pop2
      // 1b7: getfield org/rusherhack/client/impl/Enum_99D23D.accelerationMaxSpeed Lorg/rusherhack/core/setting/NumberSetting;
      // 1ba: ldc2_w -7443415523751530009
      // 1bd: lload 4
      // 1bf: pop2
      // 1c0: pop2
      // 1c1: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1c4: checkcast java/lang/Double
      // 1c7: ldc2_w -7442595398976822083
      // 1ca: lload 4
      // 1cc: pop2
      // 1cd: pop2
      // 1ce: invokevirtual java/lang/Double.doubleValue ()D
      // 1d1: dstore 2
      // 1d2: aload 1
      // 1d3: dload 2
      // 1d4: ldc2_w -7429848624122382766
      // 1d7: lload 4
      // 1d9: pop2
      // 1da: pop2
      // 1db: putfield org/rusherhack/client/impl/Module_C7F15E.ϊ D
      // 1de: dload 2
      // 1df: dreturn
      // 1e0: aload 1
      // 1e1: dload 7
      // 1e3: ldc2_w -7429848624122382766
      // 1e6: lload 4
      // 1e8: pop2
      // 1e9: pop2
      // 1ea: putfield org/rusherhack/client/impl/Module_C7F15E.ϊ D
      // 1ed: dload 2
      // 1ee: dreturn
   }

   @Subscribe(
      stage = Stage.PRE
   )
   private void à(EventPacket$Receive param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_C7F15E.a J
      // 003: ldc2_w 27934237689212
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -4403873146125255358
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
      // 018: ldc2_w -4418765640524472062
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 021: instanceof net/minecraft/class_2708
      // 024: aload 4
      // 026: ifnull 0be
      // 029: ifne 03d
      // 02c: goto 03c
      // 02f: ldc2_w -4400865673599029720
      // 032: lload 2
      // 033: pop2
      // 034: pop2
      // 035: checkcast java/lang/MatchException
      // 038: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 03b: athrow
      // 03c: return
      // 03d: aload 1
      // 03e: dup
      // 03f: dup_x1
      // 040: ldc2_w -4430504424651122522
      // 043: lload 2
      // 044: pop2
      // 045: pop2
      // 046: getfield org/rusherhack/client/impl/Module_C7F15E.ƾ Ljava/util/concurrent/ConcurrentLinkedQueue;
      // 049: ldc2_w -4421425847075570071
      // 04c: lload 2
      // 04d: pop2
      // 04e: pop2
      // 04f: invokestatic java/lang/System.currentTimeMillis ()J
      // 052: ldc2_w -4426883109942450296
      // 055: lload 2
      // 056: pop2
      // 057: pop2
      // 058: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 05b: ldc2_w -4430411648022692932
      // 05e: lload 2
      // 05f: pop2
      // 060: pop2
      // 061: invokevirtual java/util/concurrent/ConcurrentLinkedQueue.add (Ljava/lang/Object;)Z
      // 064: pop
      // 065: ldc2_w -4430504424651122522
      // 068: lload 2
      // 069: pop2
      // 06a: pop2
      // 06b: getfield org/rusherhack/client/impl/Module_C7F15E.ƾ Ljava/util/concurrent/ConcurrentLinkedQueue;
      // 06e: ldc2_w -4396223108796366607
      // 071: lload 2
      // 072: pop2
      // 073: pop2
      // 074: invokevirtual java/util/concurrent/ConcurrentLinkedQueue.size ()I
      // 077: sipush 20438
      // 07a: ldc2_w 1686216096390287542
      // 07d: lload 2
      // 07e: lxor
      // 07f: pop2
      // 080: pop
      // 081: ldc_w "rubberband "
      // 084: swap
      // 085: invokedynamic makeConcatWithConstants (Ljava/lang/String;I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 08a: ldc2_w -4423916039030909587
      // 08d: lload 2
      // 08e: pop2
      // 08f: pop2
      // 090: checkcast java/lang/String
      // 093: invokevirtual org/rusherhack/client/impl/Module_C7F15E.ǚ (Ljava/lang/String;)V
      // 096: aload 1
      // 097: ldc2_w -4402585442901643627
      // 09a: lload 2
      // 09b: pop2
      // 09c: pop2
      // 09d: getfield org/rusherhack/client/impl/Module_C7F15E.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 0a0: ldc2_w -4395901294772474966
      // 0a3: lload 2
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0a9: checkcast org/rusherhack/client/impl/Enum_99D23D
      // 0ac: ldc2_w -4401802657584601667
      // 0af: lload 2
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: getstatic org/rusherhack/client/impl/Enum_99D23D.PACKET Lorg/rusherhack/client/impl/Enum_99D23D;
      // 0b5: ldc2_w -4428978732964518284
      // 0b8: lload 2
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 0be: aload 4
      // 0c0: ifnull 1e7
      // 0c3: ifeq 199
      // 0c6: goto 0d6
      // 0c9: ldc2_w -4400865673599029720
      // 0cc: lload 2
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: checkcast java/lang/MatchException
      // 0d2: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d5: athrow
      // 0d6: aload 1
      // 0d7: ldc2_w -4425263476420982469
      // 0da: lload 2
      // 0db: pop2
      // 0dc: pop2
      // 0dd: getfield org/rusherhack/client/impl/Module_C7F15E.Ҵ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0e0: ldc2_w -4395901294772474966
      // 0e3: lload 2
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0e9: checkcast java/lang/Boolean
      // 0ec: ldc2_w -4408525472575553523
      // 0ef: lload 2
      // 0f0: pop2
      // 0f1: pop2
      // 0f2: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0f5: aload 4
      // 0f7: ifnull 1e7
      // 0fa: goto 10a
      // 0fd: ldc2_w -4400865673599029720
      // 100: lload 2
      // 101: pop2
      // 102: pop2
      // 103: checkcast java/lang/MatchException
      // 106: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 109: athrow
      // 10a: ifeq 199
      // 10d: goto 11d
      // 110: ldc2_w -4400865673599029720
      // 113: lload 2
      // 114: pop2
      // 115: pop2
      // 116: checkcast java/lang/MatchException
      // 119: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 11c: athrow
      // 11d: aload 1
      // 11e: ldc2_w -4430504424651122522
      // 121: lload 2
      // 122: pop2
      // 123: pop2
      // 124: getfield org/rusherhack/client/impl/Module_C7F15E.ƾ Ljava/util/concurrent/ConcurrentLinkedQueue;
      // 127: ldc2_w -4396223108796366607
      // 12a: lload 2
      // 12b: pop2
      // 12c: pop2
      // 12d: invokevirtual java/util/concurrent/ConcurrentLinkedQueue.size ()I
      // 130: aload 4
      // 132: ifnull 1e7
      // 135: goto 145
      // 138: ldc2_w -4400865673599029720
      // 13b: lload 2
      // 13c: pop2
      // 13d: pop2
      // 13e: checkcast java/lang/MatchException
      // 141: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 144: athrow
      // 145: bipush 5
      // 146: bipush 1
      // 147: dup
      // 148: pop2
      // 149: if_icmplt 199
      // 14c: goto 15c
      // 14f: ldc2_w -4400865673599029720
      // 152: lload 2
      // 153: pop2
      // 154: pop2
      // 155: checkcast java/lang/MatchException
      // 158: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 15b: athrow
      // 15c: aload 1
      // 15d: dup
      // 15e: sipush 20282
      // 161: ldc2_w 2305058105609473595
      // 164: lload 2
      // 165: lxor
      // 166: invokedynamic q (IJ)I bsm=org/rusherhack/client/impl/Module_C7F15E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: bipush 1
      // 16c: dup
      // 16d: pop2
      // 16e: ldc2_w -4397687422775989952
      // 171: lload 2
      // 172: pop2
      // 173: pop2
      // 174: putfield org/rusherhack/client/impl/Module_C7F15E.Ʃ I
      // 177: ldc2_w -4430504424651122522
      // 17a: lload 2
      // 17b: pop2
      // 17c: pop2
      // 17d: getfield org/rusherhack/client/impl/Module_C7F15E.ƾ Ljava/util/concurrent/ConcurrentLinkedQueue;
      // 180: ldc2_w -4426577920851496634
      // 183: lload 2
      // 184: pop2
      // 185: pop2
      // 186: invokevirtual java/util/concurrent/ConcurrentLinkedQueue.clear ()V
      // 189: goto 199
      // 18c: ldc2_w -4400865673599029720
      // 18f: lload 2
      // 190: pop2
      // 191: pop2
      // 192: checkcast java/lang/MatchException
      // 195: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 198: athrow
      // 199: aload 1
      // 19a: aload 4
      // 19c: ifnull 1eb
      // 19f: dconst_0
      // 1a0: aload 1
      // 1a1: ldc2_w -4431040988391985972
      // 1a4: lload 2
      // 1a5: pop2
      // 1a6: pop2
      // 1a7: getfield org/rusherhack/client/impl/Module_C7F15E.ʬ Lorg/rusherhack/core/utils/Timer;
      // 1aa: ldc2_w -4402288313920755605
      // 1ad: lload 2
      // 1ae: pop2
      // 1af: pop2
      // 1b0: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 1b3: ldc2_w -4418363157609452513
      // 1b6: lload 2
      // 1b7: pop2
      // 1b8: pop2
      // 1b9: putfield org/rusherhack/client/impl/Module_C7F15E.ϊ D
      // 1bc: ldc2_w -4414042876591539645
      // 1bf: lload 2
      // 1c0: pop2
      // 1c1: pop2
      // 1c2: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1c5: ldc2_w -4399840521908341163
      // 1c8: lload 2
      // 1c9: pop2
      // 1ca: pop2
      // 1cb: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1ce: ldc2_w -4418511162693362741
      // 1d1: lload 2
      // 1d2: pop2
      // 1d3: pop2
      // 1d4: invokevirtual net/minecraft/class_1309.method_6128 ()Z
      // 1d7: goto 1e7
      // 1da: ldc2_w -4400865673599029720
      // 1dd: lload 2
      // 1de: pop2
      // 1df: pop2
      // 1e0: checkcast java/lang/MatchException
      // 1e3: invokestatic org/rusherhack/client/impl/Module_C7F15E.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1e6: athrow
      // 1e7: ifeq 203
      // 1ea: aload 1
      // 1eb: ldc2_w -4421924508936716163
      // 1ee: lload 2
      // 1ef: pop2
      // 1f0: pop2
      // 1f1: getfield org/rusherhack/client/impl/Module_C7F15E.Ğ Lorg/rusherhack/client/impl/C_391545;
      // 1f4: bipush 4
      // 1f5: bipush 5
      // 1f6: ixor
      // 1f7: dup
      // 1f8: dup
      // 1f9: pop2
      // 1fa: ldc2_w -4424016922399185560
      // 1fd: lload 2
      // 1fe: pop2
      // 1ff: pop2
      // 200: invokevirtual org/rusherhack/client/impl/C_391545.М (Z)V
      // 203: return
   }

   public static void Ϥ(Setting[] var0) {
      Ǐ = var0;
   }

   public static Setting[] Ã() {
      return Ǐ;
   }

   static {
      long var25 = a ^ 7528638765600L;
      b();
      Setting[] var10000 = new Setting[2];
      e<"Ä">(var10000, -7087742663549521877L, var25);
      Cipher var16;
      Cipher var30 = var16 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var25 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var17 = 1; var17 < 8; var17++) {
         var10003[var17] = (byte)((int)(var25 << var17 * 8 >>> 56));
      }

      var30.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var23 = new String[134];
      int var21 = 0;
      String var20 = "§sÖ\u00885t'\u0083Tîý$¾fa9ê~\u0085q\u0015NdQ§\t\u0083PÍÏ\u0013F\u0093\u0085ýªª´5\u008fªê\u0002x\u0082\u0080]i\u009a¾\u001a$Âpö\u0094°\u0096'\u0089©Ûí\u0013\u0010tÛn?\u0080$\u0095\u0000\u0084qKZ9i\u000e!\u0018-°\\Üð¿7Û_ë\u009bo\u0084\u0014wê,9¥ 4\u00865û\u0018z\u0088m®âG±\u0019ZE¸o\u001a\"úM\u0088°\u009f\u0086´!Ý·@E'&\u000fýJ·\u0004Ð\fÂe\u0084×)~Ù)[Ú3).Cê\u0002\u008e$ÂÝ²§@Ûjõ6*Ôí $ÉÐ\u0000ôö.\u007fx'\b\u007f,ð\r\u0094!ÓÀ\u0016|\u0004\u009cX×lL\u0097\u0081³ô+zï\u0081lØØ\u001e×ùätßU|\u009e·\u0011Û\u0085À>\u0014¾Ãí\u0096T·ÉÉ\u009fxÔØ?oÒ\u0095\u0088ÈÜ\u0082·Ø[Ýn0!QÞA(\u001eldõ\u0003\u0091?L¯¸±\u0092~@Ë\\\u0013 XÍê¸fu\u009d×!\u0010à´Ôµh1vk¹ïØ\u0017ÿ\u0017\u0007Ý8+ÐÞ%M¥Vù#\u001fqä\u001dI\u0096ÜW\u008fïw\t\u008c\u00116Ô¤ªM§Ç\u0005\u001cå\u008c\u0082z\u007fCbYv\u0092\u0012ù\u0090\t1äýqb(·?\u009b\u0000\u0010^J\u0006®¼\u008b´Ò\u0005\u0011\u0083ªßénó\u0010®\u0093@þ\u0000ñ©ªÜ\u0084¯\u008ab\u00ad\u001e°\u0010oYg\u001a\u001f\u0018æ\u008b7\u0016\rü\u000eÉ¸îH\u0010M\u0011Â¼2¨µÈ\u009a\t¹z°²å·\u0000ÖÈ@'Q¾².\u0000\u009d\u0013Ãt¨Ú·^\u001b,c*e9\u0083'R\u0010\u0001õ\u0087¥dL \u000bÖ\tD&x\rç\u008aG\u001dxý6+ë¥á\u0014Åp4q\u008e÷(v#fR\u0007\u00ad`°\u0004÷½Nìa»Î¿f¶ñ\u0091\u008cÂ®\u0002.°ãæZ,\u009bÀ\u0098©\\\u0007æVÃâ\u008cÚ×ìQkÊ<=\u009aU²`Úce\bd\u00140%é\u0004^\u0096+\u001b%RâÓèGØ\u0088(\u0088\u0083\u0082\u0096Ó,bÅ\u0082aB\u0002\u0005êEHm¿_¾Sø¨\u000f\u0006\u0091®X1:\u0010\u001b\u000bÉoèî\u0094\u008c«ß%*\u0099Ñ\u0086)8Ñ(ÍHuÐ\u0082ì>S\u0095ÕÁ\u001f[\u008d,\u008cpMÊ\u008d\u001fãq!\u0087 yÇíñ\u001f»e.\u0014ô¤2ºËE¾\u0014\rK1GéY\u0089Ä¸#\u001d ÑQ¥øÉáHÖâX|ciÕ:\u008bu\u0092ß¡}ð{¯Àß\u008dû\u0016M:Y8;áß\u0099\u0090K\u008a\u0095¾è68M3úEû]tOqñ»OµÁ.\u001bM½YôËL\u009b$\u0093´é³\u0001\u0001>îÌøû\bë7\u0003ß\u007fß¸\u0097 ¾ºÅ5|Nñ«Uü/\b\u0010\u0018¿4Å\u000esZII#\u0092êÀùÄ·èoe\u0010íÉcÛ¥'ßÿ^P\u0083@TcG<(ó3sÚ\u0083Þ¾s<§±¬«Ø+ÇäY\u0083\u00adh\u000fMõjÕMk[e/b\u0087ÏÕ\u001a\u001aZð} S>Û½@ÈK&c·\u001e¶¯Ø\"ý¯»\u008c\u0084¬T78Ã\u00196¬¹\u0005ó\u008d =\u0080V¦¶\u0093o&T\u0013\u0084\u001föap\u0011\u0010æÇv\u0004\nÒs6Øt,@õ®\u001e z¼ÉAb\u0087u=êí\u001f\u0083\u0086\u0017\rî´\u0013G\u008eÉÀß\u0096?Îý%²\u0081\u0006\r\u0018\u0092´o\nf\u009eXÓTe§«_\u001bH\u009e¿B÷\u008eí\u0094ýt \rfÓZ\u0006<!\u000f?)-#I\u001e\u00adn\u009cñãi*zP\u001cfÆ\u001e\\²µù\u0016(\u009cUL\u0085j\u0098!à3;0F¹`1®[%£t\u0012JCí£ü»&0Ð\u0080¸ÖêÔ¾WÆß$\u0018ZünÕÙ\u0013M)Ú?\u0007\u001b`Á(æ\u0011áíÎ\u0091\u0003¯w(S\u0015ú\u0095S»\u0082\u0017$\u008b}}='ç©®OQNÀ\u0013\u009e1¨|ñdKq\u0011é\u0086~Þè\n\u00036É\u0010f\u0095\u000fÜ\u0017C\u008dãíåÊ\u001bû@\u008cÚHK\u0016\u000e ·X¬\u009d\u001d\u001c\b\u008b\u007fô\u0091J\u0080S\u0002ÈôwÆ\râzcÞùô>b3\u0081§f´?¶ìÊL\u008d¼\u00046Fßçª\bv¤\rê\u009eScÿ\u0018ü¼urL\bSQ\næü©8/\u00058Á\u0010Á\u009bRðp\u0006ëË$°¸¡\u001a|ÙÒ\u0087r@®ñ½P\u0086BG\u001d\u0000Ò\u0005ú\u0088\u001c\u008ew^C¦\u000bW lÏ\u0081Eî\u0002KzZ¥ xÃ\u0003c\u0010\u000f\u000bcþWÞ«8y\u008b.nidQY¡è\u0092v\u0010^Ëßê\u000f¾(Ç\u00174\u008aA§:R£Ç{\u0099È£×}ê\u009a\u0003AÞÅ0¶ZÉ\u009azz0\u009càÐÒ\tcÀØfé\u0010úYÇ\u00ad²©B\u0095\u0004!pÂ³\u0014&5 K¿á\nÞ\u0001ÙöGÄ\u0082:°Z\u0012N+\u009d§¾Hl\u0016\nnº´hq#\"\u0081\u0018CÕG'\u0017 á\u0007WIÊ\u0001¬=ésÆ¤7!\u001f0\u0003®(AéÃ=\u001cá\u0015¦V)(:8#*ã¬ÓgÁ¢)\"EFãX[ +6F\u009a\u001aøCê¾\u001c\u001ch%\u0081w\u0096Æ¶Ùó\u0094õ\n±ä\u009c³¾\u009ax¶\u008b\u009aL%\u001f.*m÷¿cÐ-\u009cfØ¢°Iå´Ö\u008f~¿\u0097,âè\u0088\u0095»\u000b¾×\u0006\"ã\u0081\tôè\u0094\u0007U±3ä¥þYû¦Ù\u00069ï\u001b³\u0015¯9aç°?ÿ4þÅx\u0093\u009b\u0011I\réSè?å! ¸\u0003 ìÇ.éz>Û\u008aÈ@G¦V9\u0095\u0092\u0002y\n,\u0089Ð#\u0000j\u0004\u0086?ô»X) îd\u0004|5\u008b°óÏÚ«³îàï ü.Å\u009ahôVc3Ù¤\u0085$*<Y8¸?Ø7`V\f#töw»CÔ\u0015ºÑ\u0089\u009bÛ]d8c×c\u0088¸³T´i\u0011Î¤]BA\u001dP\u0088\u0019Ô\u009cÙ ô×²3d©S\u0088^ó`1\u009aH>ýO1Ç\u0085«:[h/\u0017Öî_¢V]âï\u000f\u0015 þ\r@b\u000f{ðó«áßrp\u0010\u001b$È\u001a\u0013\u0092¶Í\u0084Ø!ûïA\u008dD¦A\u0016\u0003\u0006ÖOs²2KL=\u0088¢£c:á«\"T\u009cµ\u009dÔÎ\u001f¥gÁ\u0099M`çjQõ\u0015ë(t¡\u0019/Vkð\u0087d\u00ad[\u0016\u008b\u0087\u0099cAã\u0013åwr\"\u009b1»ßKEÃHÇí;»sb\u0015½I ªhëA)ÂF1\u008e8h¤Ûk-Åj\u0095íËÓº\u0098Ì].BP¢\u008cúë ®¶4HÉ\u001auú\u0090àåÓÔ\u001aZy6ôõ/§lGÂN1 ¡'s»q\u0010£Õ\u0002\u0099èæ?þ\u0010\u001b\u0082ý$1¹ë ØÂø¥R´æÌ¶«;\u0088¡¦ñ¦<ªÑ\t\r¯A\u0017\u0017cÆ©2§2Ñ\u0010\u0087=¥þ£ß,e¡M\u0080\u001dó\u000f¡\u0099 :¬üºÊ\u0010H\u000bcô°¿\u001a\u008fb\u001eR)ÛÒº\u0010cæ¼J\r\u0006oc\u009fÌ\u0010X\u0015¬åÎ#iæûÍ¦Á;0eè \u0004^ºí2¢±çR;\u0019Ý`\u0001³|c\u0084¶G¥NEõ-'A7K2\u0094²\u0010÷DQ]\u0013º*\u0013QES¸qk?% 2Pç¹\u0011î°ìè\u0001gézc\u00913\u009e?|0Éï>>\u0001£\u001d.¾ªV\u009a ï>fñC¿n©\u0094²Jé\"`\u001e\u009e\u009c\u008b\u0016%\u0005Ë\u0098:ÏcR\u001d\u008b§TN \u009f\u007f\u0098\u001f.\u0095\u0001\u0083²aËS\u0000\u0019ÕåÅNÚà\u0019¡\u0098\u0090\u008e?i\u0081\u009b\"ú\u0093 ×¾\u0013`yÿwW¡£Âa\u000b^\u0007»:Ð\u008aÆëÄÖ\rÒ\u001d\u008bë·ÊæÓ\u0010Åá\u0003¤a&é\u0082`óHç\u0094w¿@ |\t\n4\u001f$jº\u008fåîi>ÓQJ\u0086~ÿvu¯uU§¨:þÕ@/Ð0Ú\u001f\u008b\r\u009b\u0093á\u0010\u008frÐ\n\u009a`\u0005\u0095¦Ð\f\u0004~·¼i2±\u008f\u0018°QÛý?½òm\u0087\u009bÔ*\u001aU\u0086Nµ}\u0098\u008a\u0010\u001dAÅ\u000bz\u0013$]\u0007Êºd\u0087GÞk@ó½\u0099\u0006Ye§¾\u000b\n93í>\u001b\u0095®\u0012+G\n\u001011Ã/¿cÕêÇ4q &Ôú±\u0000ó\f\u0010¯Ûª.\u0093èMj\u0080*+VÕN¸íJ#¸\u001e«p Ñmx8OàéHß\r\u0099ÃB>b8d´\u001dð\u000bB\u0003zÔìÐ\u0081ùq?4 Ðä6\u009d\u009a½|\u0087î\u0082§]aòtã$qVrúzK)Ð\u0004x\u0083\u001c\"Í5 zÝ\u0006¤Ú|Oð\u0015ßñ\u0004\u00048®ÅÙïG\u0095\u0088ë\u0089\u0011\u0006§îjì\u008e?Ó\u00180Q\u0097£üw\u009dq4ßsB«¨ûeÅÏ¨\u001fQ-0å\u0018ù]<8Æ¦C\u001bL×(ØÈr`à çA\u0081Ã\u0014ã¦\u0010\u0093¤\u0080È50R5wÛLõ\\Ö\u008a\u0087@\u0088ò\u009b°\u0004\u0003Õ©D\u008d\u008a\u0081´ÝáMîçÙ³´:åÄò\u0090¸\r\u0000,ôÜ=ï¡Ñðy¶ÞQáZÛ;Ò0Jh´\t¤\u00ad\u0001\n-\u001d\u0012\u001eÆ!ÓÅ\u0084\u0018+áZuJØ\u0090¿+\u0095¦\u001aª\u0090µ¾3©.÷MºxÖ0ST*d¼wø>\u0001üÉÏCà\u0005\u0018ßa_;¼\u001cü\r(\u0080O·bÒÎöÌà=\u009dÀ#GR\u0002+¤8Àä´!\u0018,i<à\u0098\u0084Ê\u009d^\u0004\u001azSSÀ~ÏK ø-^¢\u0086 \u0084AW BôP\u0098'0Ý\u0010ÊçÉQ\u0013\u0001\u0099ûî\u0086òCØr>\u009d³5äÂH¤³'»A½j¤h\u009fq\u0014êhÉ3\n#ï)^®\u009a1ØP%Tâ)B\u007f\u0010~¬@\u001fCbû\u000b\tæüt5GO\u000f\u0092\\\u009c§\u0007c\u0092ì÷ì¨«\u001e^MTð\u0015]+\u009f/¦H¬®Ó°*Åk0:\u000fñý°L0Á2bN|½¹\u000fH»ÜÃ-e\u0017\u0097ÉYU\u0081þ(¾Qd%\u0007©MqGw»\u0094At¡Î<Âx\u0097%åè\u001d5´¢tx\u0015\u0099Õ£B:\u0010\u0080_Å\u0087à1ÁíU\u008e\u009e\u009a¬Q\u0099\u0007\u0018\u008dÇÍ\fÅg1¢®\tÛ\u0001 >\u0018\u0012Ñè\b\u008e?ÿáJX\bvãj\téü-Ús%¼\u0097\u0010\bÑK½g\u0097·çh\u001f\u0081ªÅ\u0080#ä(ì\u00ad\u001a\r\u008a\u0002¼(ÇM\u0007´\u0082?\u0097µÞ\u0006d£\u00896\u0018¦ÐJ5·\u001a\u0006xp@Åd³`ßo\u0099ØZ\u0081»=Ûçì\u001c\u000fO0¸ÍÆ½\u009f(ä];k\u009f+Å\u0092íI\u009fÎF}¢a\u001ae\u001f\u0019©À\u0094\\ \u0010\u0000È»[Ê\u009f\u0085\u0083*é4¬\u009aÛP$1\u001bÿ6DSO,[ó~\u00131õ\u0003\u0091¸$\u00831\u0094\\\u009cíÇ=q_ïa[Ø \u000fM¬·\u000f\u0013XC\u001d¶\u0083b\u007f¾¬°²õ ÅWS\u009b\u008eJÑ^\u0093o\u0093çä>¾&rå¨lyg¶\u0088¼\u001eä\u0018¥ü[2u \u0019oZÆ:¾¿8Kµ¡R{ØÆ\"\u0015\u009b\u0010þ\u008dùm\u0006Hçkí¾5\u0099'±\"  :T\u0088â\u0093ÆçxÈû\u008d?¶\u0002l\n+\u008d¾H¸y\tÊ5°\u0097D36¢\u0085`þJ³\u0013®3P(=\u0005G\u0081f6'}ÃE;ÊæÑ\u001c\u0010P\u0015½T''Îsuô\u000b2\n@\u000b·±^²_ýØÜßçÃC\u0089\u001f\u0083ÞÒâ46\u0094\\È·\u008d-cº1)\u0013dû{ I\"ÝÞ\u0086è»\u0011\u0080\u0087¿{4ä@×TpÛ*1q\u0018£+o)F\u0014B\u0080\u001b\u008f\u0015¸uØ\u0003V\u0015_\u0003íöÝ8¦\u0010 )\u008cD^ëX\u00949X\u0090¥¿¬q@@\tf\u0000¦\u0080\n2]ûI¸o,ä>KçæV\u0015\u0002\u0091\"\u0003\u008c\u001c\u008fàÎd³µp1Udª®\u008cË\tEá\f%1a\u009cnÜL\u001f¾:\u001dDÐ|1È\u0018è\u000fÝ\u0010û\u0086E\u0000ý¬ù.\u009f \u0099\u0096Å·'\b0\u0015Q¢\u0013\u009fº´\u0087}\t\u0012&|I/q=ä\u00984ß·S*\u0016\u00039Ù¨äv%\u0081¤Z,³ð\u0016N@\u0099Z¬ÛÍbf`>V}ä¾\u009e¤\u0011q\u0098#%0µ\u001eÈõnúÕAÝ&RÏX\u008dýÿ\u009a¾ö(y\"#³éÇÇzÿ/£Ô\u008egìÒ)\u00037m\u0010È-ÅXvÇF\u0090Sá\u008c\u0097\u0017\u0001ñY6\u001e\u001e\u0089@e@?â½®\u0015¨K\u0001¦\"Ü\u0016¥.°Ùhù°\u0010fdD/ó²Ï@G$dq\u0015Y\u0091?\u0018ä,\u0088d1\u0087ì/ÀnQ=Àj\u009d±Y¢¦\u001f\u0099D½\u007fx®¶òá¦çóÕþ\u0006´Íà]¦:úKõR«\r~\u0081çø\u001e\b\u008b\u0095\u0087\u0097û)Óa³Ì\b¸\u009aPãÁ6±¨¦8q\u0007\u0018T*îÅ<É)3ñ\u0001µ'(¤ÞôÏ\u0015>Of\u0095üÖ\u0006!-«\u001bIìÞ¯)\u0012¦Çz\u008a|á50õ\u0096ã \u009dÈTÊ\u001e\u008eê2ñ\u0090\u0097\u0011¿H\fjÌ\u0003 ³L ê\u0094 )~»\u008bå³[&i*k6ZXøÍ\u000eÙÍnB0Ó5èÛÿTe\u0010 \u0081{ÓsÃ\u0094½T_]ylyêR Í|éj©u\u0090Ø\u000fég\u009d²É¨ÚÆ\u0000¶ÆmÀZ\u0017\u0086î\u001b§N9G·(')\u0017ë\u009aPÞL-\u0096lÒÎÍ\u0012á]\u0084\\\u009a@Ió\u0015.òêP¦X«xÒâÍ0ik7¼hVøF[ù±úâVTÂ5£\u0004*>õRGYü\r\u0092ØYÌ\u0089QÔ\u0093\u000eH|õr\u0004²\u0080i!Bcô5}«Ð\u0002W\u009c\u000bïßÔkèÅÍ\u0007\u00904XÓ¯K\u0010êM\u0018\u0089\u001dHÿàåx\u008fç\u009fx[\u0014¯Ì^ëò\u0096\u008cvAóâ\u009d®åÀ~b\u0099H]\u001b\u0012 /i´5V$\u001c¶\u0014ª\u0003H\u0087»ü\u0087Í\u001a g\u001dI¾h¤Qr?¶à¿á(ÆèÅg\u0084\f-R2\u0001ÿq·´é\u0018\u0012N©~<À]Ìd²¦=à\u001eÁ\u0001.¯b\u0018\u0019¸Ü¨\u0018Ç<zB@\u008f|O@F\u0007\u0010¶\u001e\u0010º\u008cû0_º\u0090v|\u0010¶W [\u0001b±¦¡\u0014þ¥>Ôä¤ 6úb£stòC\u0015ÊÍÝì\b½%\u0007\u0005¿ ¿TË°]Î\u0097Ä\u0018×Q\u001f\u0018»â.@Ë\u0081Ck\n\u0007\u0098\u0089kÃ:b\u009dà¾A0ÞR¸\u0018írG\u0088\u0087\u0019\u008eÁòu\b\u0083ZûF+á©x\u0002wEMx \u0005\u009eÃ[ÎÏþ\u008d\u0011;>A\u0018s¶$I·á\u0003Î¦¿u® ¾\u0094:õþ¡hîMÝ\f\u0012oJDÄæõ»ÑQÇ\u0091èû4úS\u0091\u0017æ(\u0018ûûL\u0001u\\ºÌv¶\u0000\u001eä\u00ad\u000b\u001c`\u008e\u009cÂ\u009bbXéÿ\u0006]àAn\u0014\u009a\u0099Ýw²\u0005\u009e'À\u0098ÿ*¾jÍx^t^uGV\u008c\u0086\u0017ÏÏq«tn«±\u0010=m¥k¿kêÅ\u008e¨\u0000m:\u0018\u00adw\u001d\rû\u001f\u0004Í\u0005b#\u0092·Ó 5é\u0001sMÕ\u0007r\u008bP\u0099C\u0097xo¡øBOÓá\n®Â÷Àªùc&¥XÂï8L\u009fÕñZ¸\u0001\u0095Ô©\u009bZ¡´èV\u0083?Ï\u0094\u0097¥÷3\"(oá\u008byj\bë\u0089#\u0015þ\u0096\u0003\u009e\u00ad\u0000nñ\t¾óÆmì\u009a\u00ado\u0095Ç\u0010ÑYe?Ã\u0019\u0006W×\u0004/ót\u0084\u0016\u001b\u0010\u0081!§\u0090=7yí\u001a¬\u00068e{¯t\u0010\u001dí¼ù´,\u008b×õ\u0099Ë?]í¶I(Ônuí^\u0016\u0081Èü2.ê\u001f9© MÀúÖîS*\u009f<¨¼éeÛ¥\u0080\u008b\u0089ß\u009a\u000eç½I\u0010,\u0088éHí\u001cÔ\tÏ\u0019r\u009eqØÒ\u00ad \u0089Ú\"íÛýL»¿¸QwñRÇò©\u0089í{\u0082\u0098ôM¿@s\u008d\u008cós\u008eXvO·\u000eÖ#ºÃÉ«³\u000bé2\u0085[H.¢wãµA\u0016\"¿\u0095\u0014\u0091e÷#Ìö\u0002AgÄ_\u009eMä\u001c\u0007º\u0001½0\u0000þ»\u0098\"j6ìÔìÇÀÓ·TÝ2\u0091\tQ-p\u0001\u0080\u001fc\u000bÜè:¶\u0086^\u008a\u0092kC,Î\u001e\u0010\u0088ö{\u0015&w\u0000öä\"+\u007fHþ=\u0084\u0010Ókó\n\u0011¦Ð\u00adDä A\t3\u001a\u0013(ø\u0016*^$ë§\u0011òÞ¦5w\u0015\u009d\u009e\u008c¥H\u008b\u0097G\f´\u001b°ü LC%\u000bü§Ü6:´\u001aò8×\u008d=`ºp\u0088\"\u009cR\u008cç¢\u0014,_\u001fÏC\u009dôä\u0082\u001eó\u00034æÂ'@\u0084Å\u0095HuFÕÂtï¯w\f\u0092\u0005e\u007fï\u0002½Ô¸\u009d4) [ý\u009ck\u001b\u0080º\u0006·\u0095mCVI\u0081A\u001fnÿ«\u007fæ\u0096Y\u001b>Ä\u0084|4\u0085»8ÒÎ<áUA'\u0094J©\u009d£ó=9ÈV'ï\u0093Gè\u000bÙ\tÑ5)Ù#¢¸\u000eG\"\u001déÔÎi×ñÊmvÐ\u0002ñ\u007fYT\u0018Þ4íïxZm¤é\u0006¨\u0016ñ\f\u0088\\\u0080dÃÿ®\"§yóvÅ<:JA\u0001\" s(\u0096÷µ\u0080ã\u0088\u0082:4ê^¾¿+\naÝka,Æ\u009büÀ/sM6p\u0013\u0088\u0093Qm¦MQ<jT\u0089\u00ad\u0092b¬ú\u0088\u0081y¦g\u0017\ns35\u0082t¬¬\bN%ú\u008d\u001e\b\u0091\u0085\u0012\fl\u009aO£Ó\u0092\u0097é\u0083ÿ^¼M\u0085}6®~ 47ù\u0088[C?EÎ0½«\u001cÅû¸§=\u0088\u0099BC¼\u008bØ\b`Q\u000bÐøÊ0`kLÚ\u001d¤\u0098ÀÖ\u0000q°\u0000b6´ì%\u009b\u001dL5\u000bhÅpÁc'ñå¦E¡\u0002£¿ió\u0087q÷\u0000Ò;(Á6 #ö7ö\u009a^\u0082²f/&¡ØÐ\u0084hx\u0090\u0013K\u0001\u001eCëI\u0019\u001e\u000fkéÛÆ É ¢\u0081n4¾B\u0019\u000bD>¾\u0084\u008eø\u001c\u008ed¹~1\u0016[pE\u0098ªõ8\u009cº@M,~\u0085Â\r+)U\f½\u0015{Ðt/g\u008dÑ«gð\u009b;gÑEÓG\u0004\u008eÙeü\u000fv.6\u0089áÕòÂ\u0003\u0012\u001cvæ\u009dDÌ|\t\u000f\u008cÁ\u0017\u0097/ÑD\u0084sã0\t\u0087\u00ad\u0001c\u008f¨U+#\u0092\nÖ}\u009e#m\u0099\u0005ä§\f\u0014dªPç\u0002)©ôg¸\u0017\b\u009fæjz\u008c\u0011÷¥×>E¥Ó(æÅ+\u0018h\u0011gb\u0002\u009bZ\u0015_á\u0019\u008dÊ½×\u000f»×~;Èxó6\u0084þ¿ìÉ»ST\u00ad$\u008a3\u0010ÎY]\u001f.Àùâß>\u0000a£ò}\"@\u001e\u009cwû\u001eJËË\u0091¨åP«.÷®ç§\u0011º\u0090è\u0015]7\\ÄO1\u001dCâ\u0089\"Ò\u0019ç\\qÚ{yÓj)ÀµÛÔ¨göÆ\u0097|ü\u0091øþópþ:i \u0019_\u0084IH}R\u001aò11\u0007Æ&³\u000eÄJKÕ\u0091Dü\u009dP7_ö#¹>½";
      int var22 = "§sÖ\u00885t'\u0083Tîý$¾fa9ê~\u0085q\u0015NdQ§\t\u0083PÍÏ\u0013F\u0093\u0085ýªª´5\u008fªê\u0002x\u0082\u0080]i\u009a¾\u001a$Âpö\u0094°\u0096'\u0089©Ûí\u0013\u0010tÛn?\u0080$\u0095\u0000\u0084qKZ9i\u000e!\u0018-°\\Üð¿7Û_ë\u009bo\u0084\u0014wê,9¥ 4\u00865û\u0018z\u0088m®âG±\u0019ZE¸o\u001a\"úM\u0088°\u009f\u0086´!Ý·@E'&\u000fýJ·\u0004Ð\fÂe\u0084×)~Ù)[Ú3).Cê\u0002\u008e$ÂÝ²§@Ûjõ6*Ôí $ÉÐ\u0000ôö.\u007fx'\b\u007f,ð\r\u0094!ÓÀ\u0016|\u0004\u009cX×lL\u0097\u0081³ô+zï\u0081lØØ\u001e×ùätßU|\u009e·\u0011Û\u0085À>\u0014¾Ãí\u0096T·ÉÉ\u009fxÔØ?oÒ\u0095\u0088ÈÜ\u0082·Ø[Ýn0!QÞA(\u001eldõ\u0003\u0091?L¯¸±\u0092~@Ë\\\u0013 XÍê¸fu\u009d×!\u0010à´Ôµh1vk¹ïØ\u0017ÿ\u0017\u0007Ý8+ÐÞ%M¥Vù#\u001fqä\u001dI\u0096ÜW\u008fïw\t\u008c\u00116Ô¤ªM§Ç\u0005\u001cå\u008c\u0082z\u007fCbYv\u0092\u0012ù\u0090\t1äýqb(·?\u009b\u0000\u0010^J\u0006®¼\u008b´Ò\u0005\u0011\u0083ªßénó\u0010®\u0093@þ\u0000ñ©ªÜ\u0084¯\u008ab\u00ad\u001e°\u0010oYg\u001a\u001f\u0018æ\u008b7\u0016\rü\u000eÉ¸îH\u0010M\u0011Â¼2¨µÈ\u009a\t¹z°²å·\u0000ÖÈ@'Q¾².\u0000\u009d\u0013Ãt¨Ú·^\u001b,c*e9\u0083'R\u0010\u0001õ\u0087¥dL \u000bÖ\tD&x\rç\u008aG\u001dxý6+ë¥á\u0014Åp4q\u008e÷(v#fR\u0007\u00ad`°\u0004÷½Nìa»Î¿f¶ñ\u0091\u008cÂ®\u0002.°ãæZ,\u009bÀ\u0098©\\\u0007æVÃâ\u008cÚ×ìQkÊ<=\u009aU²`Úce\bd\u00140%é\u0004^\u0096+\u001b%RâÓèGØ\u0088(\u0088\u0083\u0082\u0096Ó,bÅ\u0082aB\u0002\u0005êEHm¿_¾Sø¨\u000f\u0006\u0091®X1:\u0010\u001b\u000bÉoèî\u0094\u008c«ß%*\u0099Ñ\u0086)8Ñ(ÍHuÐ\u0082ì>S\u0095ÕÁ\u001f[\u008d,\u008cpMÊ\u008d\u001fãq!\u0087 yÇíñ\u001f»e.\u0014ô¤2ºËE¾\u0014\rK1GéY\u0089Ä¸#\u001d ÑQ¥øÉáHÖâX|ciÕ:\u008bu\u0092ß¡}ð{¯Àß\u008dû\u0016M:Y8;áß\u0099\u0090K\u008a\u0095¾è68M3úEû]tOqñ»OµÁ.\u001bM½YôËL\u009b$\u0093´é³\u0001\u0001>îÌøû\bë7\u0003ß\u007fß¸\u0097 ¾ºÅ5|Nñ«Uü/\b\u0010\u0018¿4Å\u000esZII#\u0092êÀùÄ·èoe\u0010íÉcÛ¥'ßÿ^P\u0083@TcG<(ó3sÚ\u0083Þ¾s<§±¬«Ø+ÇäY\u0083\u00adh\u000fMõjÕMk[e/b\u0087ÏÕ\u001a\u001aZð} S>Û½@ÈK&c·\u001e¶¯Ø\"ý¯»\u008c\u0084¬T78Ã\u00196¬¹\u0005ó\u008d =\u0080V¦¶\u0093o&T\u0013\u0084\u001föap\u0011\u0010æÇv\u0004\nÒs6Øt,@õ®\u001e z¼ÉAb\u0087u=êí\u001f\u0083\u0086\u0017\rî´\u0013G\u008eÉÀß\u0096?Îý%²\u0081\u0006\r\u0018\u0092´o\nf\u009eXÓTe§«_\u001bH\u009e¿B÷\u008eí\u0094ýt \rfÓZ\u0006<!\u000f?)-#I\u001e\u00adn\u009cñãi*zP\u001cfÆ\u001e\\²µù\u0016(\u009cUL\u0085j\u0098!à3;0F¹`1®[%£t\u0012JCí£ü»&0Ð\u0080¸ÖêÔ¾WÆß$\u0018ZünÕÙ\u0013M)Ú?\u0007\u001b`Á(æ\u0011áíÎ\u0091\u0003¯w(S\u0015ú\u0095S»\u0082\u0017$\u008b}}='ç©®OQNÀ\u0013\u009e1¨|ñdKq\u0011é\u0086~Þè\n\u00036É\u0010f\u0095\u000fÜ\u0017C\u008dãíåÊ\u001bû@\u008cÚHK\u0016\u000e ·X¬\u009d\u001d\u001c\b\u008b\u007fô\u0091J\u0080S\u0002ÈôwÆ\râzcÞùô>b3\u0081§f´?¶ìÊL\u008d¼\u00046Fßçª\bv¤\rê\u009eScÿ\u0018ü¼urL\bSQ\næü©8/\u00058Á\u0010Á\u009bRðp\u0006ëË$°¸¡\u001a|ÙÒ\u0087r@®ñ½P\u0086BG\u001d\u0000Ò\u0005ú\u0088\u001c\u008ew^C¦\u000bW lÏ\u0081Eî\u0002KzZ¥ xÃ\u0003c\u0010\u000f\u000bcþWÞ«8y\u008b.nidQY¡è\u0092v\u0010^Ëßê\u000f¾(Ç\u00174\u008aA§:R£Ç{\u0099È£×}ê\u009a\u0003AÞÅ0¶ZÉ\u009azz0\u009càÐÒ\tcÀØfé\u0010úYÇ\u00ad²©B\u0095\u0004!pÂ³\u0014&5 K¿á\nÞ\u0001ÙöGÄ\u0082:°Z\u0012N+\u009d§¾Hl\u0016\nnº´hq#\"\u0081\u0018CÕG'\u0017 á\u0007WIÊ\u0001¬=ésÆ¤7!\u001f0\u0003®(AéÃ=\u001cá\u0015¦V)(:8#*ã¬ÓgÁ¢)\"EFãX[ +6F\u009a\u001aøCê¾\u001c\u001ch%\u0081w\u0096Æ¶Ùó\u0094õ\n±ä\u009c³¾\u009ax¶\u008b\u009aL%\u001f.*m÷¿cÐ-\u009cfØ¢°Iå´Ö\u008f~¿\u0097,âè\u0088\u0095»\u000b¾×\u0006\"ã\u0081\tôè\u0094\u0007U±3ä¥þYû¦Ù\u00069ï\u001b³\u0015¯9aç°?ÿ4þÅx\u0093\u009b\u0011I\réSè?å! ¸\u0003 ìÇ.éz>Û\u008aÈ@G¦V9\u0095\u0092\u0002y\n,\u0089Ð#\u0000j\u0004\u0086?ô»X) îd\u0004|5\u008b°óÏÚ«³îàï ü.Å\u009ahôVc3Ù¤\u0085$*<Y8¸?Ø7`V\f#töw»CÔ\u0015ºÑ\u0089\u009bÛ]d8c×c\u0088¸³T´i\u0011Î¤]BA\u001dP\u0088\u0019Ô\u009cÙ ô×²3d©S\u0088^ó`1\u009aH>ýO1Ç\u0085«:[h/\u0017Öî_¢V]âï\u000f\u0015 þ\r@b\u000f{ðó«áßrp\u0010\u001b$È\u001a\u0013\u0092¶Í\u0084Ø!ûïA\u008dD¦A\u0016\u0003\u0006ÖOs²2KL=\u0088¢£c:á«\"T\u009cµ\u009dÔÎ\u001f¥gÁ\u0099M`çjQõ\u0015ë(t¡\u0019/Vkð\u0087d\u00ad[\u0016\u008b\u0087\u0099cAã\u0013åwr\"\u009b1»ßKEÃHÇí;»sb\u0015½I ªhëA)ÂF1\u008e8h¤Ûk-Åj\u0095íËÓº\u0098Ì].BP¢\u008cúë ®¶4HÉ\u001auú\u0090àåÓÔ\u001aZy6ôõ/§lGÂN1 ¡'s»q\u0010£Õ\u0002\u0099èæ?þ\u0010\u001b\u0082ý$1¹ë ØÂø¥R´æÌ¶«;\u0088¡¦ñ¦<ªÑ\t\r¯A\u0017\u0017cÆ©2§2Ñ\u0010\u0087=¥þ£ß,e¡M\u0080\u001dó\u000f¡\u0099 :¬üºÊ\u0010H\u000bcô°¿\u001a\u008fb\u001eR)ÛÒº\u0010cæ¼J\r\u0006oc\u009fÌ\u0010X\u0015¬åÎ#iæûÍ¦Á;0eè \u0004^ºí2¢±çR;\u0019Ý`\u0001³|c\u0084¶G¥NEõ-'A7K2\u0094²\u0010÷DQ]\u0013º*\u0013QES¸qk?% 2Pç¹\u0011î°ìè\u0001gézc\u00913\u009e?|0Éï>>\u0001£\u001d.¾ªV\u009a ï>fñC¿n©\u0094²Jé\"`\u001e\u009e\u009c\u008b\u0016%\u0005Ë\u0098:ÏcR\u001d\u008b§TN \u009f\u007f\u0098\u001f.\u0095\u0001\u0083²aËS\u0000\u0019ÕåÅNÚà\u0019¡\u0098\u0090\u008e?i\u0081\u009b\"ú\u0093 ×¾\u0013`yÿwW¡£Âa\u000b^\u0007»:Ð\u008aÆëÄÖ\rÒ\u001d\u008bë·ÊæÓ\u0010Åá\u0003¤a&é\u0082`óHç\u0094w¿@ |\t\n4\u001f$jº\u008fåîi>ÓQJ\u0086~ÿvu¯uU§¨:þÕ@/Ð0Ú\u001f\u008b\r\u009b\u0093á\u0010\u008frÐ\n\u009a`\u0005\u0095¦Ð\f\u0004~·¼i2±\u008f\u0018°QÛý?½òm\u0087\u009bÔ*\u001aU\u0086Nµ}\u0098\u008a\u0010\u001dAÅ\u000bz\u0013$]\u0007Êºd\u0087GÞk@ó½\u0099\u0006Ye§¾\u000b\n93í>\u001b\u0095®\u0012+G\n\u001011Ã/¿cÕêÇ4q &Ôú±\u0000ó\f\u0010¯Ûª.\u0093èMj\u0080*+VÕN¸íJ#¸\u001e«p Ñmx8OàéHß\r\u0099ÃB>b8d´\u001dð\u000bB\u0003zÔìÐ\u0081ùq?4 Ðä6\u009d\u009a½|\u0087î\u0082§]aòtã$qVrúzK)Ð\u0004x\u0083\u001c\"Í5 zÝ\u0006¤Ú|Oð\u0015ßñ\u0004\u00048®ÅÙïG\u0095\u0088ë\u0089\u0011\u0006§îjì\u008e?Ó\u00180Q\u0097£üw\u009dq4ßsB«¨ûeÅÏ¨\u001fQ-0å\u0018ù]<8Æ¦C\u001bL×(ØÈr`à çA\u0081Ã\u0014ã¦\u0010\u0093¤\u0080È50R5wÛLõ\\Ö\u008a\u0087@\u0088ò\u009b°\u0004\u0003Õ©D\u008d\u008a\u0081´ÝáMîçÙ³´:åÄò\u0090¸\r\u0000,ôÜ=ï¡Ñðy¶ÞQáZÛ;Ò0Jh´\t¤\u00ad\u0001\n-\u001d\u0012\u001eÆ!ÓÅ\u0084\u0018+áZuJØ\u0090¿+\u0095¦\u001aª\u0090µ¾3©.÷MºxÖ0ST*d¼wø>\u0001üÉÏCà\u0005\u0018ßa_;¼\u001cü\r(\u0080O·bÒÎöÌà=\u009dÀ#GR\u0002+¤8Àä´!\u0018,i<à\u0098\u0084Ê\u009d^\u0004\u001azSSÀ~ÏK ø-^¢\u0086 \u0084AW BôP\u0098'0Ý\u0010ÊçÉQ\u0013\u0001\u0099ûî\u0086òCØr>\u009d³5äÂH¤³'»A½j¤h\u009fq\u0014êhÉ3\n#ï)^®\u009a1ØP%Tâ)B\u007f\u0010~¬@\u001fCbû\u000b\tæüt5GO\u000f\u0092\\\u009c§\u0007c\u0092ì÷ì¨«\u001e^MTð\u0015]+\u009f/¦H¬®Ó°*Åk0:\u000fñý°L0Á2bN|½¹\u000fH»ÜÃ-e\u0017\u0097ÉYU\u0081þ(¾Qd%\u0007©MqGw»\u0094At¡Î<Âx\u0097%åè\u001d5´¢tx\u0015\u0099Õ£B:\u0010\u0080_Å\u0087à1ÁíU\u008e\u009e\u009a¬Q\u0099\u0007\u0018\u008dÇÍ\fÅg1¢®\tÛ\u0001 >\u0018\u0012Ñè\b\u008e?ÿáJX\bvãj\téü-Ús%¼\u0097\u0010\bÑK½g\u0097·çh\u001f\u0081ªÅ\u0080#ä(ì\u00ad\u001a\r\u008a\u0002¼(ÇM\u0007´\u0082?\u0097µÞ\u0006d£\u00896\u0018¦ÐJ5·\u001a\u0006xp@Åd³`ßo\u0099ØZ\u0081»=Ûçì\u001c\u000fO0¸ÍÆ½\u009f(ä];k\u009f+Å\u0092íI\u009fÎF}¢a\u001ae\u001f\u0019©À\u0094\\ \u0010\u0000È»[Ê\u009f\u0085\u0083*é4¬\u009aÛP$1\u001bÿ6DSO,[ó~\u00131õ\u0003\u0091¸$\u00831\u0094\\\u009cíÇ=q_ïa[Ø \u000fM¬·\u000f\u0013XC\u001d¶\u0083b\u007f¾¬°²õ ÅWS\u009b\u008eJÑ^\u0093o\u0093çä>¾&rå¨lyg¶\u0088¼\u001eä\u0018¥ü[2u \u0019oZÆ:¾¿8Kµ¡R{ØÆ\"\u0015\u009b\u0010þ\u008dùm\u0006Hçkí¾5\u0099'±\"  :T\u0088â\u0093ÆçxÈû\u008d?¶\u0002l\n+\u008d¾H¸y\tÊ5°\u0097D36¢\u0085`þJ³\u0013®3P(=\u0005G\u0081f6'}ÃE;ÊæÑ\u001c\u0010P\u0015½T''Îsuô\u000b2\n@\u000b·±^²_ýØÜßçÃC\u0089\u001f\u0083ÞÒâ46\u0094\\È·\u008d-cº1)\u0013dû{ I\"ÝÞ\u0086è»\u0011\u0080\u0087¿{4ä@×TpÛ*1q\u0018£+o)F\u0014B\u0080\u001b\u008f\u0015¸uØ\u0003V\u0015_\u0003íöÝ8¦\u0010 )\u008cD^ëX\u00949X\u0090¥¿¬q@@\tf\u0000¦\u0080\n2]ûI¸o,ä>KçæV\u0015\u0002\u0091\"\u0003\u008c\u001c\u008fàÎd³µp1Udª®\u008cË\tEá\f%1a\u009cnÜL\u001f¾:\u001dDÐ|1È\u0018è\u000fÝ\u0010û\u0086E\u0000ý¬ù.\u009f \u0099\u0096Å·'\b0\u0015Q¢\u0013\u009fº´\u0087}\t\u0012&|I/q=ä\u00984ß·S*\u0016\u00039Ù¨äv%\u0081¤Z,³ð\u0016N@\u0099Z¬ÛÍbf`>V}ä¾\u009e¤\u0011q\u0098#%0µ\u001eÈõnúÕAÝ&RÏX\u008dýÿ\u009a¾ö(y\"#³éÇÇzÿ/£Ô\u008egìÒ)\u00037m\u0010È-ÅXvÇF\u0090Sá\u008c\u0097\u0017\u0001ñY6\u001e\u001e\u0089@e@?â½®\u0015¨K\u0001¦\"Ü\u0016¥.°Ùhù°\u0010fdD/ó²Ï@G$dq\u0015Y\u0091?\u0018ä,\u0088d1\u0087ì/ÀnQ=Àj\u009d±Y¢¦\u001f\u0099D½\u007fx®¶òá¦çóÕþ\u0006´Íà]¦:úKõR«\r~\u0081çø\u001e\b\u008b\u0095\u0087\u0097û)Óa³Ì\b¸\u009aPãÁ6±¨¦8q\u0007\u0018T*îÅ<É)3ñ\u0001µ'(¤ÞôÏ\u0015>Of\u0095üÖ\u0006!-«\u001bIìÞ¯)\u0012¦Çz\u008a|á50õ\u0096ã \u009dÈTÊ\u001e\u008eê2ñ\u0090\u0097\u0011¿H\fjÌ\u0003 ³L ê\u0094 )~»\u008bå³[&i*k6ZXøÍ\u000eÙÍnB0Ó5èÛÿTe\u0010 \u0081{ÓsÃ\u0094½T_]ylyêR Í|éj©u\u0090Ø\u000fég\u009d²É¨ÚÆ\u0000¶ÆmÀZ\u0017\u0086î\u001b§N9G·(')\u0017ë\u009aPÞL-\u0096lÒÎÍ\u0012á]\u0084\\\u009a@Ió\u0015.òêP¦X«xÒâÍ0ik7¼hVøF[ù±úâVTÂ5£\u0004*>õRGYü\r\u0092ØYÌ\u0089QÔ\u0093\u000eH|õr\u0004²\u0080i!Bcô5}«Ð\u0002W\u009c\u000bïßÔkèÅÍ\u0007\u00904XÓ¯K\u0010êM\u0018\u0089\u001dHÿàåx\u008fç\u009fx[\u0014¯Ì^ëò\u0096\u008cvAóâ\u009d®åÀ~b\u0099H]\u001b\u0012 /i´5V$\u001c¶\u0014ª\u0003H\u0087»ü\u0087Í\u001a g\u001dI¾h¤Qr?¶à¿á(ÆèÅg\u0084\f-R2\u0001ÿq·´é\u0018\u0012N©~<À]Ìd²¦=à\u001eÁ\u0001.¯b\u0018\u0019¸Ü¨\u0018Ç<zB@\u008f|O@F\u0007\u0010¶\u001e\u0010º\u008cû0_º\u0090v|\u0010¶W [\u0001b±¦¡\u0014þ¥>Ôä¤ 6úb£stòC\u0015ÊÍÝì\b½%\u0007\u0005¿ ¿TË°]Î\u0097Ä\u0018×Q\u001f\u0018»â.@Ë\u0081Ck\n\u0007\u0098\u0089kÃ:b\u009dà¾A0ÞR¸\u0018írG\u0088\u0087\u0019\u008eÁòu\b\u0083ZûF+á©x\u0002wEMx \u0005\u009eÃ[ÎÏþ\u008d\u0011;>A\u0018s¶$I·á\u0003Î¦¿u® ¾\u0094:õþ¡hîMÝ\f\u0012oJDÄæõ»ÑQÇ\u0091èû4úS\u0091\u0017æ(\u0018ûûL\u0001u\\ºÌv¶\u0000\u001eä\u00ad\u000b\u001c`\u008e\u009cÂ\u009bbXéÿ\u0006]àAn\u0014\u009a\u0099Ýw²\u0005\u009e'À\u0098ÿ*¾jÍx^t^uGV\u008c\u0086\u0017ÏÏq«tn«±\u0010=m¥k¿kêÅ\u008e¨\u0000m:\u0018\u00adw\u001d\rû\u001f\u0004Í\u0005b#\u0092·Ó 5é\u0001sMÕ\u0007r\u008bP\u0099C\u0097xo¡øBOÓá\n®Â÷Àªùc&¥XÂï8L\u009fÕñZ¸\u0001\u0095Ô©\u009bZ¡´èV\u0083?Ï\u0094\u0097¥÷3\"(oá\u008byj\bë\u0089#\u0015þ\u0096\u0003\u009e\u00ad\u0000nñ\t¾óÆmì\u009a\u00ado\u0095Ç\u0010ÑYe?Ã\u0019\u0006W×\u0004/ót\u0084\u0016\u001b\u0010\u0081!§\u0090=7yí\u001a¬\u00068e{¯t\u0010\u001dí¼ù´,\u008b×õ\u0099Ë?]í¶I(Ônuí^\u0016\u0081Èü2.ê\u001f9© MÀúÖîS*\u009f<¨¼éeÛ¥\u0080\u008b\u0089ß\u009a\u000eç½I\u0010,\u0088éHí\u001cÔ\tÏ\u0019r\u009eqØÒ\u00ad \u0089Ú\"íÛýL»¿¸QwñRÇò©\u0089í{\u0082\u0098ôM¿@s\u008d\u008cós\u008eXvO·\u000eÖ#ºÃÉ«³\u000bé2\u0085[H.¢wãµA\u0016\"¿\u0095\u0014\u0091e÷#Ìö\u0002AgÄ_\u009eMä\u001c\u0007º\u0001½0\u0000þ»\u0098\"j6ìÔìÇÀÓ·TÝ2\u0091\tQ-p\u0001\u0080\u001fc\u000bÜè:¶\u0086^\u008a\u0092kC,Î\u001e\u0010\u0088ö{\u0015&w\u0000öä\"+\u007fHþ=\u0084\u0010Ókó\n\u0011¦Ð\u00adDä A\t3\u001a\u0013(ø\u0016*^$ë§\u0011òÞ¦5w\u0015\u009d\u009e\u008c¥H\u008b\u0097G\f´\u001b°ü LC%\u000bü§Ü6:´\u001aò8×\u008d=`ºp\u0088\"\u009cR\u008cç¢\u0014,_\u001fÏC\u009dôä\u0082\u001eó\u00034æÂ'@\u0084Å\u0095HuFÕÂtï¯w\f\u0092\u0005e\u007fï\u0002½Ô¸\u009d4) [ý\u009ck\u001b\u0080º\u0006·\u0095mCVI\u0081A\u001fnÿ«\u007fæ\u0096Y\u001b>Ä\u0084|4\u0085»8ÒÎ<áUA'\u0094J©\u009d£ó=9ÈV'ï\u0093Gè\u000bÙ\tÑ5)Ù#¢¸\u000eG\"\u001déÔÎi×ñÊmvÐ\u0002ñ\u007fYT\u0018Þ4íïxZm¤é\u0006¨\u0016ñ\f\u0088\\\u0080dÃÿ®\"§yóvÅ<:JA\u0001\" s(\u0096÷µ\u0080ã\u0088\u0082:4ê^¾¿+\naÝka,Æ\u009büÀ/sM6p\u0013\u0088\u0093Qm¦MQ<jT\u0089\u00ad\u0092b¬ú\u0088\u0081y¦g\u0017\ns35\u0082t¬¬\bN%ú\u008d\u001e\b\u0091\u0085\u0012\fl\u009aO£Ó\u0092\u0097é\u0083ÿ^¼M\u0085}6®~ 47ù\u0088[C?EÎ0½«\u001cÅû¸§=\u0088\u0099BC¼\u008bØ\b`Q\u000bÐøÊ0`kLÚ\u001d¤\u0098ÀÖ\u0000q°\u0000b6´ì%\u009b\u001dL5\u000bhÅpÁc'ñå¦E¡\u0002£¿ió\u0087q÷\u0000Ò;(Á6 #ö7ö\u009a^\u0082²f/&¡ØÐ\u0084hx\u0090\u0013K\u0001\u001eCëI\u0019\u001e\u000fkéÛÆ É ¢\u0081n4¾B\u0019\u000bD>¾\u0084\u008eø\u001c\u008ed¹~1\u0016[pE\u0098ªõ8\u009cº@M,~\u0085Â\r+)U\f½\u0015{Ðt/g\u008dÑ«gð\u009b;gÑEÓG\u0004\u008eÙeü\u000fv.6\u0089áÕòÂ\u0003\u0012\u001cvæ\u009dDÌ|\t\u000f\u008cÁ\u0017\u0097/ÑD\u0084sã0\t\u0087\u00ad\u0001c\u008f¨U+#\u0092\nÖ}\u009e#m\u0099\u0005ä§\f\u0014dªPç\u0002)©ôg¸\u0017\b\u009fæjz\u008c\u0011÷¥×>E¥Ó(æÅ+\u0018h\u0011gb\u0002\u009bZ\u0015_á\u0019\u008dÊ½×\u000f»×~;Èxó6\u0084þ¿ìÉ»ST\u00ad$\u008a3\u0010ÎY]\u001f.Àùâß>\u0000a£ò}\"@\u001e\u009cwû\u001eJËË\u0091¨åP«.÷®ç§\u0011º\u0090è\u0015]7\\ÄO1\u001dCâ\u0089\"Ò\u0019ç\\qÚ{yÓj)ÀµÛÔ¨göÆ\u0097|ü\u0091øþópþ:i \u0019_\u0084IH}R\u001aò11\u0007Æ&³\u000eÄJKÕ\u0091Dü\u009dP7_ö#¹>½"
         .length();
      char var19 = '@';
      int var29 = -1;

      label64:
      while (true) {
         String var31 = var20.substring(++var29, var29 + var19);
         int var10001 = -1;

         while (true) {
            byte[] var24 = var16.doFinal(var31.getBytes("ISO-8859-1"));
            String var44 = a(var24).intern();
            switch (var10001) {
               case 0:
                  var23[var21++] = var44;
                  if ((var29 += var19) >= var22) {
                     b = var23;
                     c = new String[134];
                     i = new HashMap(13);
                     Cipher var5;
                     Cipher var33 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var25 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var6 = 1; var6 < 8; var6++) {
                        var10003[var6] = (byte)((int)(var25 << var6 * 8 >>> 56));
                     }

                     var33.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var11 = new long[33];
                     int var8 = 0;
                     String var9 = "xßÂW\u0087\u0089\u008f(Xìl9J\t{öP\u0092~éÕëÉ_\u0080X\u009aR\u0096¢\u008c\u0011lT\u001b'p0zþ1Ä§b-\u001a\fZ\u00021®VÙ\u0001Ý\u008f\u0085@´²/-ûH¦\u009ftL\f\u0089ÚO]+\u0081\u0017TÍ½¤ â*aÇ.1/\u0094àÇµ%\u0019\u0092\u0084ãÔ\u0092{`½V\u0011º5ÒHoà5\u001fÁtÈõX\u007f\u001a\u008bE'\u0096¯¾ÄåPÌ\r\u001b\u0010m\u0099ÏT\u0013f4\u009a\u0019\u00024Å\u007fe\u0019\u0019àYè\u009b\u0004b<\u0005\"Ð'þ¬\u0092p\u000bèc.5ìV¹a<r\u0016íG\u0019ÛÚ¡\u0003\u0015-#*yN,{:aøÁç¦\u0004\bý¾\\ä\u0002ÇKÛ¶õö\u0096§<\u0091\u008a<úæI\u0019 ê$\u007fMÈ\u0015¶jHß\u0095@\u000bwÇÒ§v\u001dì`\u0017²ç\u0016\u008a\u0018\u0087";
                     int var10 = "xßÂW\u0087\u0089\u008f(Xìl9J\t{öP\u0092~éÕëÉ_\u0080X\u009aR\u0096¢\u008c\u0011lT\u001b'p0zþ1Ä§b-\u001a\fZ\u00021®VÙ\u0001Ý\u008f\u0085@´²/-ûH¦\u009ftL\f\u0089ÚO]+\u0081\u0017TÍ½¤ â*aÇ.1/\u0094àÇµ%\u0019\u0092\u0084ãÔ\u0092{`½V\u0011º5ÒHoà5\u001fÁtÈõX\u007f\u001a\u008bE'\u0096¯¾ÄåPÌ\r\u001b\u0010m\u0099ÏT\u0013f4\u009a\u0019\u00024Å\u007fe\u0019\u0019àYè\u009b\u0004b<\u0005\"Ð'þ¬\u0092p\u000bèc.5ìV¹a<r\u0016íG\u0019ÛÚ¡\u0003\u0015-#*yN,{:aøÁç¦\u0004\bý¾\\ä\u0002ÇKÛ¶õö\u0096§<\u0091\u008a<úæI\u0019 ê$\u007fMÈ\u0015¶jHß\u0095@\u000bwÇÒ§v\u001dì`\u0017²ç\u0016\u008a\u0018\u0087"
                        .length();
                     byte var7 = 0;

                     label46:
                     while (true) {
                        var10001 = var7;
                        var7 += 8;
                        byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
                        long[] var34 = var11;
                        var10001 = var8++;
                        long var48 = ((long)var12[0] & 255L) << 56
                           | ((long)var12[1] & 255L) << 48
                           | ((long)var12[2] & 255L) << 40
                           | ((long)var12[3] & 255L) << 32
                           | ((long)var12[4] & 255L) << 24
                           | ((long)var12[5] & 255L) << 16
                           | ((long)var12[6] & 255L) << 8
                           | (long)var12[7] & 255L;
                        byte var53 = -1;

                        while (true) {
                           long var13 = var48;
                           byte[] var15 = var5.doFinal(
                              new byte[]{
                                 (byte)((int)(var13 >>> 56)),
                                 (byte)((int)(var13 >>> 48)),
                                 (byte)((int)(var13 >>> 40)),
                                 (byte)((int)(var13 >>> 32)),
                                 (byte)((int)(var13 >>> 24)),
                                 (byte)((int)(var13 >>> 16)),
                                 (byte)((int)(var13 >>> 8)),
                                 (byte)((int)var13)
                              }
                           );
                           long var56 = ((long)var15[0] & 255L) << 56
                              | ((long)var15[1] & 255L) << 48
                              | ((long)var15[2] & 255L) << 40
                              | ((long)var15[3] & 255L) << 32
                              | ((long)var15[4] & 255L) << 24
                              | ((long)var15[5] & 255L) << 16
                              | ((long)var15[6] & 255L) << 8
                              | (long)var15[7] & 255L;
                           switch (var53) {
                              case 0:
                                 var34[var10001] = var56;
                                 if (var7 >= var10) {
                                    f = var11;
                                    g = new Integer[33];
                                    Cipher var0;
                                    Cipher var35 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)((int)(var25 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)((int)(var25 << var1 * 8 >>> 56));
                                    }

                                    var35.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long var2 = 8193813667143575930L;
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
                                    long var51 = ((long)var4[0] & 255L) << 56
                                       | ((long)var4[1] & 255L) << 48
                                       | ((long)var4[2] & 255L) << 40
                                       | ((long)var4[3] & 255L) << 32
                                       | ((long)var4[4] & 255L) << 24
                                       | ((long)var4[5] & 255L) << 16
                                       | ((long)var4[6] & 255L) << 8
                                       | (long)var4[7] & 255L;
                                    byte var42 = -1;
                                    j = var51;
                                    return;
                                 }
                                 break;
                              default:
                                 var34[var10001] = var56;
                                 if (var7 < var10) {
                                    continue label46;
                                 }

                                 var9 = "Í8øô\u0014Î¸\r#ÜAñÜT6\u009c";
                                 var10 = "Í8øô\u0014Î¸\r#ÜAñÜT6\u009c".length();
                                 var7 = 0;
                           }

                           byte var41 = var7;
                           var7 += 8;
                           var12 = var9.substring(var41, var7).getBytes("ISO-8859-1");
                           var34 = var11;
                           var10001 = var8++;
                           var48 = ((long)var12[0] & 255L) << 56
                              | ((long)var12[1] & 255L) << 48
                              | ((long)var12[2] & 255L) << 40
                              | ((long)var12[3] & 255L) << 32
                              | ((long)var12[4] & 255L) << 24
                              | ((long)var12[5] & 255L) << 16
                              | ((long)var12[6] & 255L) << 8
                              | (long)var12[7] & 255L;
                           var53 = 0;
                        }
                     }
                  }

                  var19 = var20.charAt(var29);
                  break;
               default:
                  var23[var21++] = var44;
                  if ((var29 += var19) < var22) {
                     var19 = var20.charAt(var29);
                     continue label64;
                  }

                  var20 = "«\u001eõ\u008f\u0087î\u0086?sË¬¡¡\u0004@\u0014EÕ»óVn¼C\u00109a~ú»\u0019L\u0012\u001bºÛC\u008aL\u008eì";
                  var22 = "«\u001eõ\u008f\u0087î\u0086?sË¬¡¡\u0004@\u0014EÕ»óVn¼C\u00109a~ú»\u0019L\u0012\u001bºÛC\u008aL\u008eì".length();
                  var19 = 24;
                  var29 = -1;
            }

            var31 = var20.substring(++var29, var29 + var19);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7596;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_C7F15E", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_C7F15E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 17354;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_C7F15E", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_C7F15E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      } else {
         Object var5 = k[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 45;
               case 1 -> 55;
               case 2 -> 19;
               case 3 -> 53;
               case 4 -> 6;
               case 5 -> 40;
               case 6 -> 41;
               case 7 -> 14;
               case 8 -> 21;
               case 9 -> 15;
               case 10 -> 38;
               case 11 -> 37;
               case 12 -> 8;
               case 13 -> 24;
               case 14 -> 51;
               case 15 -> 28;
               case 16 -> 2;
               case 17 -> 58;
               case 18 -> 49;
               case 19 -> 39;
               case 20 -> 30;
               case 21 -> 44;
               case 22 -> 54;
               case 23 -> 18;
               case 24 -> 9;
               case 25 -> 12;
               case 26 -> 4;
               case 27 -> 26;
               case 28 -> 17;
               case 29 -> 16;
               case 30 -> 52;
               case 31 -> 23;
               case 32 -> 11;
               case 33 -> 13;
               case 34 -> 43;
               case 35 -> 0;
               case 36 -> 50;
               case 37 -> 1;
               case 38 -> 5;
               case 39 -> 57;
               case 40 -> 60;
               case 41 -> 25;
               case 42 -> 42;
               case 43 -> 36;
               case 44 -> 27;
               case 45 -> 10;
               case 46 -> 7;
               case 47 -> 63;
               case 48 -> 29;
               case 49 -> 3;
               case 50 -> 35;
               case 51 -> 20;
               case 52 -> 48;
               case 53 -> 31;
               case 54 -> 47;
               case 55 -> 59;
               case 56 -> 56;
               case 57 -> 46;
               case 58 -> 61;
               case 59 -> 62;
               case 60 -> 32;
               case 61 -> 33;
               case 62 -> 34;
               default -> 22;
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

            l[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      k[0] = "+H\u0013eAR7R\u00119[F'QZ(_N!T\u0000eZJ4VZĻ";
      k[1] = "\"\r#_My>\u0017!\u0003Wm.\u0014j\u0012P~(Q7\u0014Kx$\u0011#_zb8\u0012\u0017\u0014Kx$\u0011#";
      k[2] = ",9\u0001/\u0016%0#\u0003s\f1  Hb\u000b\"&e\u0015d\u0010$*%\u0001/757?\u000fo\u0003";
      k[3] = "yK%Q\u0001(rD4\u001e`&yO0D";
      k[4] = "s@PX7\\xOA\u0017TQmBN|aS|QRPv^";
      k[5] = "i+;;%lu19g?xe2rv;pc7(;>tv5rǃ";
      k[6] = "VjCEcP]eR\n\u000eP]xF";
      k[7] = "2.PfJ\t9!A)7\u0011*&H`";
      k[8] = "<=\u0019\u0017&}\"5\u0003Xkg8?\u001a\u0004zm8(A5gf5)\u001d\u0004mf\"\u0010\u0006\u0018cm2\r\u001a\u0013}m";
      k[9] = "Nv\u001es\u0004RRl\u001c/\u001eFBoW>\u001aNDj\rs\u001fJQhWε";
      k[10] = "\ro\nEX\u0014\ro\u001d\u0019T\u001b\u0017$\u001d\u0007T\u000e\u0010UL^\fK";
      k[11] = void.class;
      l[11] = "java/lang/Void";
      k[12] = boolean.class;
      l[12] = "java/lang/Boolean";
      k[13] = "3vUi\fJ\u001aOIs\u000e\u0016\u0000[YpE\u0007\u0007H_5\u0018\u0001\u001cNSu\fJ;_No\u0002\n\u000f\u0001";
      k[14] = int.class;
      l[14] = "java/lang/Integer";
      k[15] = "\u001d+T6=\u007f\u00011Vj'k\u00112\u001d{ x\u0017wVn*d\u0006w@l.m\u0017w`l.m\u0017";
      k[16] = "u\u0006y8[\u001eu\u0006ndW\u0011oMnzW\u0004h<:\"\u0000";
      k[17] = "K)2=\u0017\"W30a\r6G0{p\n%Au g\f;Wu\u0001z\b2V";
      k[18] = double.class;
      l[18] = "java/lang/Double";
      k[19] = "z\u007f\"Y\u000fife \u0005\u0015}vfk\u0014\u0012np#6\u0012\th|c\"Y?sza \u0016\u0013Opy1\u001e\u0013{";
      k[20] = "f\u000ffc\u0018qf\u000fq?\u0014~|Dq!\u0014k{5 yF";
      k[21] = "4\u0013\"8\u001fO?\u001c3wsL1\u001e18_";
      k[22] = "cDd\u0016:l\u007f^fJ xo]-[$piXw\u0016!t|Z-o";
      k[23] = "RdH\u0007\u0011\u0017N~J[\u000b\u0003^}\u0001J\u000f\u000bXx[\u0007\u0002\u0012T8Z]\n\u000eN8@K\t\u0007^b\\\u00073\u000e\\oJ[*\fMc[";
      k[24] = "S\\<v\u000eTOF>*\u0014@_Eu;\u0013SY\u0000>.\u0019OH\u0000/!\fD\u0012k-=\u0012U";
      k[25] = "1[e\u000e_D1[rRSK+\u0010rLS^,a#\u0018\u0006\u0015{]}AA^\u0000\f)\u0014\u000b";
      k[26] = float.class;
      l[26] = "java/lang/Float";
      k[27] = "Y\u001d\u001e1t\u0004E\u0007\u001cmn\u0010U\u0004W|j\u0018S\u0001\r1o\u001cF\u0003WҸ";
      k[28] = "{1O\u0002IQg+M^SEw(\u0006OWMq-\\\u0002ZT}mMZ^J`0\u0006\\WEm&Z\u0002~Rq-\\aTRq";
      k[29] = "j\u0005%b\\nv\u001f'>Fzf\u001cl/Ai`Y1)Zol\u0019%b`nh\u0015'>}~q\u0003+\"I";
      k[30] = "/S\u0006\u0012Y~3I\u0004NCj#JO_Gb%O\u0015\u0012Bf0MOϨ";
      k[31] = long.class;
      l[31] = "java/lang/Long";
      k[32] = "dj\fg?qxp\u000e;%ehsE*!mnv\u001fg,tb6\u0018,9pbv\fg\u000fme|8,9pbv\f";
      k[33] = "xtuc\u000etdnw?\u0014`tm<.\u0010hrhfc\u0015lgj<˒";
      k[34] = "\u0017m#{B`\u0017m4'No\r&49Nz\nWdd\u001f";
      k[35] = "\u0010\u001c&H\u000eB\u0010\u001c1\u0014\u0002M\nW1\n\u0002X\r&aWV";
      k[36] = "\u0005\u0002\u0003\f\u0014a\u0019\u0018\u0001P\u000eu\t\u001bJA\n}\u000f\u001e\u0010\f\u0007d\u0003^\u0002G\u0007`\u001f\u0002\u0001\f\u000b{\u000e\u0005\bGH@\u0005\u0017\u0003N\u0003u\b\u001c\u0001o\tp\u001f\u001c\u0001";
      k[37] = "]v\u001aUn#Al\u0018\tt7QoS\u0018p?Wj\tU}&[*\b\u000fu:A*-\u0017}/Wv(\u000fu:A";
      k[38] = "%\u0007i\u0002c\u001c9\u001dk^y\b)\u001e O~\u001b/[lE\u007f\rd\u001ekU? \u0001\u0010w";
      k[39] = "o!gA3Dd.v\u000eYGp\"}E";
      k[40] = "\u0011p\u001c\u0002s \u0011p\u000b^\u007f/\u000b;\u000b@\u007f:\fJ^\u001f*";
      k[41] = "D@-6?eOO<y\\hZI";
      k[42] = "\u001a\u0017KP>r\u0004\u001fQ\u001fBf\u001e\u0012R\\";
      k[43] = ",(Q@\u000f\b,(F\u001c\u0003\u00076cF\u0002\u0003\u00121\u0012\u0016^V";
      k[44] = "\b\u001e";
      k[45] = "8U5\u000b#&3Z$DD$&Q$\u000f\u007f";
      k[46] = "Q\fv\u0016e/M\u0016tJ\u007f;]\u0015?[{3[\u0010e\u0016~7N\u0012?С";
      k[47] = "tX3&\u001b?\u007fW\"if*mM *";
      k[48] = "w\u0005*Ft;k\u001f(\u001an/{\u001cc\u000bj'}\u00199Fg>qY\n\u0004i,y\u001b>";
      k[49] = "\u0018$Z/aj\u0013+K`\tj\u001d$X";
      k[50] = "p3x\u0000^~l)z\\Dj|*1M@bz/k\u0000M{vozXIek21M@bz/k\u0000i}z/kzEfz3L^In{";
      k[51] = "\"k\u000fp\b:>q\r,\u0012..rF=\u0016&(w\u001cp\u0013\"=uFȺ";
      k[52] = "DWE&\u001f\fDWRz\u0013\u0003^\u001cRd\u0013\u0016Ym\u0000>ET";
      k[53] = "y\u001c\u0000|\u001a\ry\u001c\u0017 \u0016\u0002cW\u0017>\u0016\u0017d&BaO";
      k[54] = "\u0001\u0012l|3U\u001d\bn )A\r\u000b%1-I\u000b\u000e\u007f| P\u0007N~&(L\u001dNB<7E\u0000\u0014d 8u\u001a\tg!";
      k[55] = "?\b\u001c\u000eG\"?\b\u000bRK-%C\u000bLK8\"2Y\u0018\u001ay";
      k[56] = "]\u0000!G\u001fX]\u00006\u001b\u0013WGK6\u0005\u0013B@:d^K\u0003";
      k[57] = "\u0002n\"B\u0001P\u0002n5\u001e\r_\u0018%5\u0000\rJ\u001fTg^Z\u0001";
      k[58] = "\r0V@X`\r0A\u001cTo\u0017{A\u0002Tz\u0010\n\u0013Y\f0";
      k[59] = "s$\u0014\u000b[\u0012s$\u0003WW\u001dio\u0003IW\bn\u001eV\u0016\u0000";
      k[60] = "\u0005\u0000hf\u000fO\u0005\u0000\u007f:\u0003@\u001fK\u007f$\u0003U\u0018:-~W\u0011";
      k[61] = "\u0013[(\u0004\u000e\u0002\u0013[?X\u0002\r\t\u0010?F\u0002\u0018\u000eam\u0018UR";
      k[62] = "-t>xrQ-t)$~^7?):~K0Nyo*\u0001gr&7lK\u001c\"s`/";
      k[63] = "1\r$G\u0004o1\r3\u001b\b`+F3\u0005\bu,7cP\\?{\u000b<\b\u001au\u0000Zd[";
      k[64] = "xhsB(Kxhd\u001e$Db#d\u0000$QeR5_}";
      k[65] = "Wcm\bD0WczTH?M(zJH*JY*\u001f\u001fl";
      k[66] = "d};\n\u0016/d},V\u001a ~6,H\u001a5yG}\u0017Bbit.W\b\u00198,\u007f";
      k[67] = "#x\u0005=z\r?b\u0007a`\u0019/aLpd\u0011)d\u0016=ю";
      k[68] = ":V2A,\u0013:V%\u001d \u001c \u001d%\u0003 \t'luVtC";
      k[69] = ".\u000f_[2&2\u0015]\u0007(2\"\u0016\u0016\u0016,:$\u0013L[!#(SM\u0001)?2So\u001a2?%(L\u001c, ";
      k[70] = "0^\u001e\fib.V\u0004C\u000b~)K";
      k[71] = "Ey4&Cn[q.i$oJj#3\u0002i";
      k[72] = "]\u007f\u0000\u0013\trAe\u0002O\u0013fQfI^\u0017nWc\u0013\u0013\u001aw[#\u0006^\u0018bA~\bO\b)Wc\u0013T\u000f~\u001cD*T\u0003n\\K\u000eO\u001ep]\u007f\fo\u0014dYh\u0013x\u0015s[y\u001e";
      k[73] = "`\u0005\u0017\u0014%/`\u0005\u0000H) zN\u0000V)5}?R\tx\u007f";
      k[74] = "\"BYi:Y>X[5 M.[\u0010$$E(^Ji)\\$\u001eK3!@>\u001e}/)X\u0018DW+;";
      k[75] = "7sH$X37s_xT<-8_fT)*I\r:\u0005nk";
      k[76] = "\u001e#E\u0017\\t\u00029GKF`\u0012:\fZBh\u0014?V\u0017Oq\u0018\u007fGOKo\u0005\"\fKKo\u00154P\u0017kw\u0014?VkKo\u00154P|@u\u0018%[\u001d}u\u0010%G";
      k[77] = "B<\b8/5B<\u001fd#:Xw\u001fz#/_\u0006M&rm\u001b";
      k[78] = "b#\u0004\b\u001eC~9\u0006T\u0004Wn:ME\u0000_h?\u0017\b\rFd\u007f\u0006P\tXy\"MQ\u0003Da5Mc\u001aSc%&H\u0018_y(";
      k[79] = "\u000b\u0007b\u0011vJ\u000b\u0007uMzE\u0011LuSzP\u0016='\r\"\u0014";
      k[80] = "%3M3\u0006\"9)Oo\u001c6)*\u0004~\u0018>//^3\u001d::-\u0004ǂ";
      k[81] = "JyYA\u0005yJyN\u001d\tvP2N\u0003\tcWC\u001fW\\(";
      k[82] = "8)9P>t$3;\f$`40p\u001d h25*P%l'7pɁ";
      k[83] = "~C)l!=~C>0-2d\b>.-'cylr}l%";
      k[84] = "Cp'\tK)_j%UQ=OinDU5Il4\tX,E,%Q\\2XqnI\\([m2L\u0017\u0019Zg.Si=Oi%S";
      k[85] = "%W{cjo9My?p{)N2.ts/Khcyj#\u000bi9qv9\u000bU#ho>gi$t~/W";
      k[86] = "N0im8\u0016R*k1\"\u0002B)  &\nD,zm+\u0013Hlo )\u0006R1a19MQ#m(/\u0017\u000f\u000bC*2\nO\u0011k1<\u0006S a6$\u0007l-x&\u001a\u000f@;k1\u001a\u0002B)k7";
      k[87] = "\u001al]pf\u001d\u001alJ,j\u0012\u0000'J2j\u0007\u0007V\u001bf9L";
      k[88] = "W\u0003\u001d\u000fA\u0001K\u0019\u001fS[\u0015[\u001aTB\\\u0006]_\u001fWV\u001aL_\u000eXC\u0011\u00164\fD]\u0000{\u0010\u0014BV\u0018T\u0010\u0018MV";
      k[89] = "_`y\u0005_\u007fCz{YEkSy0HAcU|j\u0005LzY<k_DfC<qIGoSfm\u0005}fQk{Ydd@gj\u000fo\u007fY~zN_";
      k[90] = "\u0000QM\u0018U]\u001cKODOI\fH\u0004UKA\nM^\u0018FX\u0006\rKUDM\u001cPEDT\u0006\nM^_SQAjg__A\u0001oC@NF\bfDBN\\\u0016";
      k[91] = "%P.QKI9J,\rQ])Ig\u001cUU/L=QXL#\f,\t\\R>Qg\u001cUU/L=QPR:W=Q|J/L=6WL?V\u001d\u0016ZW";
      k[92] = "z}0(V\u0019fg2tL\rvdyeH\u0005pa#(M\u0001ecycR\t{{$(C\rxjyЅ";
      k[93] = "_4?6<z_4(j0uE\u007f(t0`B\u000ey/e ";
      k[94] = "\u0014[\bD 7\bA\n\u0018:#\u0018BA\t>+\u001eG\u001bD32\u0012\u0007\u001a\u001e;.\b\u0007&\u001e7/.]\u0006\u0006!";
      k[95] = "\u0002xe6e>+Ay,gb1Ui/,s6Fojqu-@c*e>\nQ~0k~>\u000f";
      k[96] = "z\"9S<6f8;\u000f&\"v;p\u001e\"*p>*S/3|~+\u0014`4|>:\u00129mB90\u0019!4C9;\n\u0006\"{42\u0018<\u0001t#;";
      k[97] = "x\u0012-\u0017\u001frd\b/K\u0005ft\u000bdZ\u0002urN9\\\u0019s~\u000e-\u0017#r{\f\u0019\\\u0019s~\u000e-";
      k[98] = "\u001fm|f(&\u0001ef)`&\u001bo~ni=[Nehj6\u0014bYrv#\u0019eou";
      k[99] = "H?-bRXT%/>HLD&d/LDB#>bѿ";
      k[100] = "*\u001cA\u0000h\t6\u0006C\\r\u001d&\u0005\bMv\u0015 \u0000R\u0000{\f,@@K{\b0\u001cC\u0000w\u0013!\u001bJK41*\nSB\u007f";
      k[101] = "Af?b2eh_#x09rK3{{(uX5>&.n^9~2eIO$d<%}\u0011";
      k[102] = "w4\u0018H\u001bHk.\u001a\u0014\u0001\\{-Q\u0005\u0005T}(\u000bH\bMqh\u0019\u0003\bIm4\u001aH\u0004R|3\u0013\u0003Gpw\"\n\n\f~y2\u001a\u0001\u0006Oa";
      k[103] = "$Sr><x8Ipb&l(J;s!\u007f.\u000fpf+c?\u000fPf+c?c`c";
      k[104] = "\u007f#\u0002I>|c9\u0000\u0015$hs:K\u0004 `u?\u0011I%d`=KǏ";
      k[105] = "\u0001\u000fTjC\b\u001d\u0015V6Y\u001c\r\u0016\u001d'^\u000f\u000bSQ-_\u0019@\u0016V=\u001f3\u001b\u0011_\u000fT\u0004";
      k[106] = "hqw%\\JtkuyF^dh>hBVbmd%OOn-cr]Kbn>BhVbotYKXnpdyW\u001bF`sn]Lhq";
      k[107] = "\u0000W({Ph\u0000W?'\\g\u001a\u001c?9\\r\u001dmmf\r5";
      k[108] = "`\u0004n\")#k\u000b\u007fmK d\u0002";
      k[109] = "$p\u001bl|c\rI\u0007v~?\u0017]\u0017u5.\u0010N\u00110h(\u000bH\u001dp|c,Y\u0000jr#\u0018\u0007";
      k[110] = "\t\u0001ID0l\t\u0001^\u0018<c\u0013J^\u0006<v\u0014;\f\\h3";
      k[111] = ":X<>]X&B>bGL6AusCD0D/>N]<\u0004>fJC!Yu`CL,O)>j[0D/@CL,O)E_I4^>";
      k[112] = "\b\u0018z\u007fy>\u0014\u0002x#c*\u0004\u000132g\"\u0002\u0004i\u007fj;\u000eDx'n%\u0013\u00193!g*\u001e\u000fo\u007fN=\u0002\u0004i\u0005y*\u0011\u000fq";
      k[113] = ";obq1Md6kh-&y)rb\nBe*`\u001a8Le3%*(_~+\u001bs;Agh+c(Z\u007fV+!:Vfkta;Y\u0002";
      k[114] = "+<\u0016\u001e\u001c\u0007.2Krѩ:-)H\u0017^\n=:S\u000f";
      k[115] = "(\u0001;]mB)\u0004<@l3|\u001b|ImH\u0011XaFuVk_fEp3!\u0003c\u0018j\ta\\`M\t";
      k[116] = "\u001c5o[s,\u00162e\u0005Hy\u001c\"l_$KHf6\u0002Hq\u001a=o\u0003x{\u001d718#\u007fJ16X0z\u000b:\f";
      k[117] = "\u0011\u001e%JN(\u0014\u0010x&ԡ\u0015\u001f\u0003,[B{\u001c\u0010l^";
      k[118] = "\f>5\u00125S\t0h~\u0558n\u0000|tD1\u0010S\u007f2\u0002";
      k[119] = "\u0015I\u000e\u0014\u0005jA\u000e\u000b\u0012\u001fZ\u00004WY^6\u0012E\u0006S\t=,\b\u0019\u001b\u0002d]Y\u0013L\tZ";
      k[120] = "n\u0007x\\7mk\t%0µPh\u0012&Uu`x\u0001=M";
      k[121] = "4\u0010+=(\u0000p\u000f<9*ah\u001a0?(\rZLrfp[\rG-=w\u00027\u0007r>\"a";
      k[122] = "\u0006L\u0006\u0000 ?\fK\f^\u001bj\u0006[\u0005\u0004wXR\u001f^Z\u001bd\b\u001c\nY{w\r]\u0001cplPH_\u0003ci\u0011Ce\bx4\u0004\u001d\u0005\u001b}u\u000f'\b\bxlP\u0017\u0002\u000fr2k";
      k[123] = "N\u0010\u0002*:o@\u0002\u0019(@gD\u0014\u00149)k}\u001a\u0014)-\r\u0013\u0012\u0012l#7SM\u00119@";
      k[124] = ";\u0011z@)_>\u001f',Ԯb8\u000e?I([*U#\u0017";
      k[125] = "\u00034-`jd\u0006:p\fѤY\u0000+hik`\u0012pt7";
      k[126] = ")vi0B\t#qcnyW%pn?.\u0000\u007f 3S\u0012Z\u007fr03\u0001_>y";
      k[127] = "\u0010\u0013HR $\u0015\u001d\u0015>\u009c\u0019F\u0012\u0012S?)\u0016]A\u0004l";
      k[128] = "yw1cd}~f32]TJY\nY3}t&k24lvw";
      k[129] = "E\u0018\u007fYenLS\u007f\u001c\tiBTe\u0004e[\u0012\u0017?S\t<NJ=\u00003|\u0011Ihc97DXa^fwEW\u0005";
      k[130] = "89G($?f3E-\u001e6*gS%x;W2J&&7mr\u0015%sT";
      k[131] = "056.7J5y7iVY28\u0002.?Y2D0(k\u000e.(b\"$\b_";
      k[132] = "\u0004\u000f\u001a,m\u0006\u0017BM\"\u0017\u0018\u000eTE3O\r\u0014DK$\u0017\r\u0005XCv'\u001d\u0016C[H'\u0005\r\u0007ErgZ\u000eR&";
      k[133] = "Y1\u00172$\u0000PiNnB\u0011_:\u0017?\u0015F\u000foHS?A\\g\u0002/~\u001bOn";
      k[134] = "1QjH\u0017GnLpVz\u00120SeA-Ek\u000f1\u0017z\u001c>Ud@AC#Oz";
      k[135] = "'\u0005Xj)\f\"\u000b\u0005\u0006)1+G\u0019<-OxD_z";
      k[136] = "HI\u0006.6DF[\u001d,LXLN\t=\u000bH%\u001a\u00152tE\u001fZJ1!&HI\u0006.6DF[\u001d,L";
      k[137] = "MPY\t\\YH^\u0004eӧd\u0012\u0014\u000b\u0015DYMT\n\u001a ";
      k[138] = "\u0014\u001b\u0007Wb\u0018P\bHBr|HaH[lDN[\b\u0004o\u0011-";
      k[139] = "xF|\u000bE\u0001}H!gG<t\u0004=]AB'\u0007{\u001b";
      k[140] = "8\u0007\fZ{->\u0007\rI;]o]\u0004F(\n<\fQ\u0012Dd:Y\u0011\u001d4b:X\u0002]";
      k[141] = "\u001c-.&H/\u001bn\u007fw5_$R\u000b%5r@svc\nu\u0003\"'";
      k[142] = ">:\u0016\u0006A\u001d`0\u0014\u0003{\u00186{\u0005\u0003\u0001\u001aQ1\u001b\bC\u0015kqD\u000b\u0016v";
      k[143] = "}+<ON}x%a#[@)o;\u001bX}x:hF2{)j=I\u000f*|9`#";
      k[144] = "%\u001dyx=},Vy=Qz\"Qc%=Hv\u001d3zi\u001f$N8-k\u007f7Ky&Qt,\u0016lx1g)WgB:|tB9\")y5I\u0003rjt?I>-*u0-";
      k[145] = "};w1a.x5*]\u0530\u0013+:-0~#{u~g-";
      k[146] = "(\fcp,-t\u0004)g]\u0004T;\u000eO\u001a\u000b\u0013F#$8>q\u001a+n/";
      k[147] = "v.WM+Gqm\u0006\u001cV\u0015mm^\u0011-x.pQ\t3\u0002)wR\fVHur\u000f\u0016l\b*qZu";
      k[148] = "\u0006e#8\u001f8\u0003k~TԜ\u0005P*a,\u0011i\u0006'q(";
      k[149] = "cY4{iA7\\05085_r\u0006mD;No&p8cYs73CbNj$08";
      k[150] = "\u0001\rkl\u0016QW\u0000{hdRUA\\u\u001fE\\TaJ\rYEP\u0010(\u0016\rT\u0003ay\u001cZ_=";
      k[151] = "\u0011~Z1IgJj\u001a0\u0018\u0000N\u007fV1%:HtZ(_=Ow_M";
      k[152] = "p\n;!Su3\fk4(nj\u0015W?J;v\u00039<Y{ss6<\u0018v{\u001d5/Xs\u000b\u00125nU{e\u0011&.P\u000b";
      k[153] = "=NkM\t\u0006i\u000fwKnDn\u001eh-T\\e\u000fnWS[f\n\u000b";
      k[154] = "';\u007fGZ-{35P+\u0017U\u0001\rowO';\u007fGZ-{35P";
      k[155] = " Xv\u0012\u0006S3\u0015!\u001c|^&\u0014\u0016\u0017\u0019\\K\f.\u001d\u0013\t!\u0010q\u0013\u001d1";
      k[156] = "<`u\u0019|25+u\\\u00105;,oD|\u0007o`0\u0012!P;;l@+`1<f\u001e\u0010`m;\u007fG-?-:p#";
      k[157] = "O]\u001b0!VJSF\\Ũk\u0010C@d>QP\u001cC1";
      k[158] = ":\twgV\u001fa\u001d7f\u0007xc\fp]W\b\u007fe;zX@`_{%[\u0015\u0003";
      k[159] = "\u0005$izv@\u0000*4\u0016҈}\u0006;,swD\u0014`0-";
      k[160] = "S7*\u0002\u0000DV9wnҏy\u0005-(P\fI\u0006,(\u000e\f";
      k[161] = "\n/2p|(\u000f!o\u001cԳ\u0015\u00042;ap{\u0007!{d\u0000";
      k[162] = "\u0007zgua@\r}m+Z\u001e\u000b|`z\rIQ,<\u00161\u0013Q~>v\"\u0016\u0010u";
      k[163] = "\u000bBS\rJm\u0018\u000f\u0004\u00030u\r\t\u0002\u00150?[\u0019\u001f\r\r`\u001b\u0018\u0010i";
      k[164] = "\u000389!Y6\u00066dMϤ\u000b\u000fzxw]u\\y>1";
      k[165] = "7|=R\u0003z2r`>ǕGhbf\u0006\u001c}(=eS\u007fw9a<]E7fbi>O&:;g\u0004\u000fy9n\u0004\u000e\u001e%``>NA&5\u00034_\u001d\u007f;9t\u0000\u001e*X";
      k[166] = "}K0'c\\xEmKǠa~Tu.bXl\u000fip";
      k[167] = "z<.IL\u000f\u007f2s%ť2,sl]B^z~|Y";
      k[168] = ":xU\\]/dz\u0016Q\u0002_m'JWQ\b:y\u001a\u000e\r_:xU\\]/dz\u0016Q\u0002";
      k[169] = "O{w\u0019.=E4b\rO%W!g\r\b5>$xP2+P'k\u00107[O{w\u0019.=E4b\rO";
      k[170] = "vq\b&(#s\u007fUJƌ\u001ez3Ip,`)0\u000f6";
      k[171] = "oK`'yqjE=KԷLc\t!q}20\ng7";
      k[172] = "Ao\b^q\u0007C \u000fA6=\u0000?Kq B{3U\u00104M\u00150FP1=Ki\\P-\u0000\u0014)]_I";
      k[173] = "\u0000.\u0014-~p_w\u001d4b\u001bVz\u0011\u001ds\u007fT|\u0011+r[^k\u0007/d@]p\u0011Fwq^rSvgbEjm";
      k[174] = "AyCG\u0016zH~\u000eRmĸ%s\u001d\u000f\u00107Kp\u000eO\u0015G";
      k[175] = "\b7\u00196\u001d9\u0004f\u0019kek\u0006q&[\u000egPbN;\u001db\u0011it";
      k[176] = "Fx4\nIG\u0005~d\u001f2\\TqX\u0014P\t@q6\u0017CIE\u00019\u0017\u0002DMo:\u0004BA=`:EOISc)\u0005J9";
      k[177] = ",T`b{\u007f \u00117i\u0000k*\u0002=bW<u^a\u000egc/\u000e?qn;vR";
      k[178] = "F>p6ww\u001e?h~\u0005Ӥxo+-d`\b! x<\u001eHk{7a#\u0017+z8\u0005";
      k[179] = "\u0002aj$#H\u0007o7Hɾu\u000e#+r'\u000b] m4";
      k[180] = "tUoA`Gq[2-Țz+K4\u0015\u007f@k\u00147@";
      k[181] = " \u0001IA\u00021%\u000f\u0014-µ\fuE\u0000\u0014Fl3\u0007\u0001PG\f";
      k[182] = "x]?P S}NvJ\u0010_{k*Y\u007fZm[M\u0006q\\8TwF._m7";
      k[183] = "JS\u000eJ\u0007\u001aJHIC8\u000e_Q2\\@\u001cN-\u001c\u0001T\r\bFB\u000bV\b2";
      k[184] = ":)\u001c\u000f\u000fH?'Ac\u008bue7G[\u0010O%hD\u000e";
      k[185] = "AE3!:(DKnM\u0380\u0015BZv(;,P\u0001jv";
      k[186] = "i$\u0012lXR5,X{)z\u0015\beBd0i$\u0012lXR5,X{";
      k[187] = ".\r%A\u0013/r\u0005oVb\u0003T&Y{%\u0017V|/US(d\u001es]\u0019?";
      k[188] = "3!\u00033/[0 \u0003m/ka#]u\bP3z\u0003\ro\nh|[7/Uk)8";
      k[189] = "L-0\u001eq\bI#mrӰ5@oqHuK\u0013l7\u000e";
      k[190] = "\u000eM&<a \u0007\u0006&y\r'\t\u0001<aa\u0015YCf6\r+\u000e\u001a98=;\u001d\u0001!\u0006";
      k[191] = "7|\"B\u001e\u001f/$r\u001c}\u000f5X\"T1\t1}O\u0015\u001c\fvxuUC\u000f#\u001b";
      k[192] = "\u0000[j\u001agt[Bi\u00124\u001a\\Ul\u00110vn\u0001*Ji'9X\u007f\u001a2w\u0002\u0007b\u0000,\u001a";
      k[193] = "U=K\u0015?\u001dP3\u0016yί \u0000y\u0002@{@F;\u0003\u0004z \ny\u0019\t'\u001dU9\u0018\u0006C";
      k[194] = "\u001dj7\u001as\u001b\u0018djvЕ&\u001b\u007fi\u00131\u0016\u000blr\u000b";
      k[195] = "G\"oV(\t\u0011?bM2e;\u0017\r}\t(8\fS\t>Y\u00184?_#T\u0003.";
      k[196] = "{\u0001!rhBuZ;kVFl\u00048y\u0011V\u0005\t/s3\u00065\u0019<h+8{\u0001!rhBuZ;kV";
      k[197] = "<.PS@\u0010e;\u0007_Yu)R\nF\u0015\u0019;#[LB\u0012\u0005nD\u0004IKt?NSBu";
      k[198] = "8tN\u0019@{`j\u0010Y?-llsM[?l\u0010\u0017DY>dj\u0010CZ;\u0001";
      k[199] = "`V\u0000*hgeX]FϷZcIE#icq\u0012Y}";
      k[200] = "[?e\u0018~-Rte]\u0012*\\s\u007fE~\u0018\u000b4!\u001c\"O\u0001n}\u001aquA1~O\u0012";
      k[201] = "W\u00159b7 \u0003T%dPa\bZ4\u00029p\u000eMg2)c\u0015UY";
      k[202] = "d3LP{AmxL\u0015\u0017Fc\u007fV\r{t5=\nW(#oa\u0006\u0017gMlrF\u0012\u0017\u00135hF\u000e*LuiIj";
      k[203] = "c>Q}\u0012wf0\f\u0011өJcz\u0004}T!=p\u0006xn+nq\u0015a\u0000(}1\u0010\u0011\u000f(<<\u0018\u007f\f;|9h";
      k[204] = "$P`\u0019X\u0018(\u00157\u0012#\f\"\u0006=\u0019t[|U`u\u001a_,\u00134\r]X>\u0016e";
      k[205] = "\na06^B\u0006$g=%V\f7m6r\u0001Sj6Z\u001c\u0001W$i9\u001e\u0007\u0006(0";
      k[206] = "\u0010Mv\u0018\u0017#\u0015C+tԯ\u001e\u001c\u000f7N\u0013`O\fq\b";
      k[207] = "_\u000e8h\u001dC\u0018\t*mL;\u0003^+p\u0017W1\tf)A;_\u000e4o\rV\u001cUk-\u000e;_\b2hOKY\b3{\u000f;_\r,\u007fLR\u0006S.h\u0017;";
      k[208] = "u~\u000fH\u0017\nppR$ǁ7vaJA\u0016\u000ed:V\u001f";
      k[209] = "\u0016^P==5@NJ94MTJR\u00015\u000fRBV\u000b?)FV..8*J\u0019\u001e>+1R'\u001e|9=K\u001aA<82/";
      k[210] = "\\JU\"(u\\SQfEpA^D=(BOGS4EwE\u0018Ac%d@YJY";
      k[211] = "\u0017\u0018?\u0005?\u000fO\u0006aE@ǒ.L=ZxU\u0014\fbY-6\u001eG7H$\u000bA\u00076G@";
      k[212] = "\riQTl\bPs\u000bM6kO|Nv8\r_|VY<\u00074!S_i\b\u000ea\f\\<k\u0004*YM5V[jXBQ";
      k[213] = "!\u0018\u0010X|\u0010*B\u0005\u0006@ĥGOE_#V=D\u001fJ}";
      k[214] = "\u0018_(/<1\u0019Z/2=@z`[\u000e\u0019\u000b!\u0005qh%$P\u0004to8%";
      k[215] = "A=]%\u007f\u001dMl]x\u0007[O{u/{AEa0%lCA<\u0000/kI\u001f\u0007\u0000slPF:_3m_\"";
      k[216] = "(3\u007fh\u0018V.*1vA=ƍC{3\u0018F*,3t\u0006\u0002nC";
      k[217] = "(u\u0005u3\f6}Le^\u0004?s\u0014m26o5K:aam4\u001ek \u0011#?K3^Qid\u0004nc\u000e)e\u000b\n";
      k[218] = "\u0014\u0015\u0014y1\u0000RD\u001f/8>JIH|\u0000WJSC\u0013:ZEA\u0016y&\u0005KO.";
      k[219] = "\u0010n\u0018|Y\u0001ShHi\"\u0004\nqthAD\u0004-\u0014{D\u0005\u000f\u0017\u001f`\u0019\u0010Qw\feX\u001bk";
      k[220] = "d^.>':aPsRј\u0007gAk7&>u\u001awi";
      k[221] = "w-\u0017`'>r#J\fǺ\u0003q8Iie3a+Rq";
      k[222] = "j f>9GfqfcA\u0015dfN4=\u001bn|\u000b>*\u0019j!;4-\u00134\u001a";
      k[223] = "(0Y)-;\"7Sw\u0016e$6^&A2~f\u0000J}h~4\u0000*nm??";
      k[224] = "`?tj8\u001b0p'=k+\",kY:P8+vc:W(A.x0Dd0(}%Q`A.y8F:q~6k\u0011iA";
      k[225] = "y)ob\"X!71\"]κ@}m=e\u0002z=2>0a";
      k[226] = "'\u0019\fc \t\"\u0017Q\u000fՓ4x\u0007W7?\u000e8XTb\\";
      k[227] = "rt[+T~wz\u0006GҞC$;\u0019?Z/r6\t;";
      k[228] = "\u0006ZR\r>(V\u0014P\u0017?WQ\nF\u000b?\u0000\u0006P\u0010USn\u000e\u0012I\u0002,>@\u0010S\u0003";
      k[229] = "(nQ\u0012{!zd\u001e\u0014\n\n\u0007\u0014\u0005P7u0xWZxs";
      k[230] = "\u0019*\u001a0\u001b|XcMn\u0005\u0002N{\u001bk\u000fU\u0019!L7ciC!\u00195\u0003zF`\u0012";
      k[231] = "nX3{ YkVn\u0017Ǧd1Fh/?^q\u0019kz\\T`E2tf\u0014?Fg\u0017";
      k[232] = ",0ozM\u000b)>2\u0016ӳ6,0ozM\u000b)>2";
      k[233] = "db \u0002Apz`)W<o{!\n\u0016Qyz]0\f\fif33\u001fLl\u0016mj\u0005Lp+2*\u0004C\u0014";
      k[234] = "2ZNm|\u001eq\\\u001ex\u0007\u001b0Y^\u0012l\u0003rL\u0018r\u007f\u00063G\"yd[&\u0019Bja\u001a-#";
      k[235] = "SvC\u0010(UZ=CUDYX+]F\u0013\t\u0001\u007f\u0003*-]^#\u0007\u001a=NE;";
      k[236] = "OJbr)\u0004JD?\u001eӿ9\u001e\b;~2\u0003JI'x";
      k[237] = "krC(\u001d6ki\u0004!\"\"~pr9X xp_?D$wWF5O!\u0013g]cMwstX\"FMniW>C1.oB;\"";
      k[238] = "~\u0005K\u0014W\u001b{\u000b\u0016xС&p\u0018B\u0005[Hs\u000b\u0002\u0000";
      k[239] = "%+kmuN|><al+},BnqGq>gn}+%kqwm\u0013gkw0w+,6o2s\u0011lilg\u0010";
      k[240] = "~\u0001\u0001LP\u0004tN\u0014X1\fkX\u0005Io\u000bkB\u00015P\u0000?B\u001c[S\u0013\u007fGl";
      k[241] = "J\u000e\u000b\f~\n\u0017\u0014Q\u0015$i\u0012\r#\f%\u0002\u001e\u0012\f\b/iC\u0017\n] S\u0003H\t\bC";
      k[242] = "JI*vq:\r\u001ey$5E16\u001bA\u0005\u0003;=@'u/\u001bM?`\"|I\t";
      k[243] = "v$[>D-s*\u0006R͍\u0010zf\u001ah@n)e\\.";
      k[244] = "R]5E ,\u000bZ8\u0010&@\u0004Juh*8\u0016[\t\u00105+[EcC-0\u0013K\t";
      k[245] = "\u0011\f'\u0003vIM\u0004m\u0014\u0007ld3\u0016]v\u001aO\ft\u0001~PX";
      k[246] = "s\u000f8o\u0011\bzD8*}\u000ftC\"2\u0011=$\u0000sd}Zx]z6G\u001a'^/U";
      k[247] = ".QE[JU}I^\u0013D?uUK\u0013(\u000fvJ\u0016\b\u0012O)ICk";
      k[248] = "\u001b\u00130B\u0010(E\u00192G*8\u0012E5MK%\u001b(lOH{\u0017\u0012,\u0010K.t";
      k[249] = "N,TH*\u000f\u0016:\u000f^{c\u0019\"\u0000C*4JxQ\u001bvc\u0016!]Z6\r\u00152\u001d_";
      k[250] = "s{'\u000b\u000e0vuzgǆ\r\u007f9f]\ns,: \u001b";
      k[251] = "g\u0018[pHFnS[5$JlEE&s\u0019<\u0017\u001fJ\u0014Eo\u0010BpT\u001alE";
      k[252] = "~]G>\u007f$!ALpzK<VBV}7,[>o~{:KPlm;?;\u000e5w;#\u0006Quv4G";
      k[253] = "Ka=i=\u0011\u0017iw~L\u001a\u001b{ah!\t\u0019lmk*6\u0019`Wt!\u001e\u001c\u0010o14I\bn<2r\u000f";
      k[254] = "\"5@!\u001ah.p\u0017*a|$c\u001d!6+z4EM\u000b\"?4\u0015/\u0002i?q";
      k[255] = "JT\u007f\u00160\u0004\tR/\u0003K\u0011VV\u0013\u0002(A^\u0017s\u0011-\u0000U-x\np\u0015\u000bMk\u000f1\u001e1";
      k[256] = "\u001d0]jC]A3TnY,IkT5D{\u00193\u0006m(\u0016\u001dn\u0002:YJ\u001eg\u0006 ";
      k[257] = "\n\u00058\u0001aF\u000f\u000bemŦ{\t\u001a}\b`B\u001bAaV";
      k[258] = "\u0018\u0015\u0011`qo\u0011^\u0011%\u001dh\u001fY\u000b=qZO\u001aTc\u001d=\u0013GS9'}LD\u0006Z";
      k[259] = "\u000303;x#\u000254&yRv\u0002O\u000fY\u0013qS0%&/^\"1 !2_";
      k[260] = ",6E\u0013mG*7\u001e\u0016h%pjY\u00146IB>\u001aKa\u0019\u0015jN\u00172\u001e%`I\u001dl%";
      k[261] = "w\u001aGdrupY\u00165\u000f\u000fH`{\u001dW\u000eTi}\\mtu\u001cZcj7$M";
      k[262] = "\u0013L8|3X\u001d\u0017\"e\rC\u000bQ\u0002si_\u0000-5pjGS\u001d%cq_m";
      k[263] = "8h\u001c\u001c\u0013r`vB\\l*zL\u001eM\u0000&g\fO@\u000esb6\u000f\u001f\r&\u0001";
      k[264] = "vH\rdk\u000b>J\f~*oФ,Y}=\u0012tH\u0011\u007f<\b5";
      k[265] = "!?^/3n\u007f/\u000b/2Vw2\u001aK90t2\u001cJ(?d2f(40'>\u0016,*n)2f";
      k[266] = "\"-v\f;m0vjRF/#1T\b=5$,n\b:%Ntu\u0002)i?rp\u0017<mN!j\u0015#)w31\t}T";
      k[267] = "f1w\u000f%S$1qH?k:`w\u0012?\u0007\b62OgW_40\u001c'\u0014=\u007ftO9\u0000_=j\u0010`\be}5\u00135k";
      k[268] = "\u000b\u0013qA^R\u000e\u001d,-Ѯo\u0007Q0\u0017Z\u0011TRvQ";
      k[269] = "_2=Sg4Z<`?҃\t\u0000,f\u0007x3@seR\u001b";
      k[270] = "Qk0MP[\u0002s+\u0005^1\u0006u!\u0002[K\u0004\u0012k\u001cP\t\u000b(+CS\\h+\"\u0016\u0002S\u0002x:\rJ]h";
      k[271] = "x\u000f\u001bo\u0019\b}\u0001F\u0003ǡ5|@\u001eg\u001fWo\rIi";
      k[272] = "\u0006sC:c\u0007\u0003}\u001eV͡:\n1\u0002lgDY2D*";
      k[273] = "DBR(RQAL\u000fDԬlH\u0000\u0013~V\u0012\u001b\u0003U8";
      k[274] = "RO\u0010\u0002+k\u001a\b\u000eFo\u0004\u0012\u001a\u0018\u0018kx\u0005\r9\u0018}`\u0004wM\u0019vx\r\rJ\u001eu}hK\u0005I|:\u0019\u001a\u000f\u001ew\u0004RN\u0005D}y\u0004\u0017NBm\u0004XL\u001c\tt9\u0007\f\u001d\u0006\u0010";
      k[275] = "f\u001e\u0018t]L~HG9/\u0093\u0019\u001b\u0018zJ\u000b \tCf\u0014";
      k[276] = "\u0003L\u0014B(^B\u0005C\u001c6 T\u001d\u0015\u0019<w\u0003GBGPKYG\u0017G0X\\\u0006\u001c";
      k[277] = "u8N-n\u0013p6\u0013AВ.u|\u001b-(E+v\u0019(\u0012Ey|\u0018{rV|=\u0013AyM!(M!jH`#w";
      k[278] = "D.)~p\u001e\f,(d1z\u0012'8B-\u0002\u00006D:.AC:t9/A\u001d:D";
      k[279] = "p\u000e}\\'\u00198S`\u0012z~'Uj\u0004/)y\n<QCGrZx\u001f!\f6\tf\u000b";
      k[280] = "$>e=HIx6/*9Ff2=<B+%/2$\\Q\"(1!9\u001b~-l;\u0003[!.9X";
      k[281] = "1(`fBo4&=\nDRn6;2]h.i8g>";
      k[282] = "qb(\u0001sIs-/\u001e4s02k'*\u000f ?\u0017\u001e)C6/y\u001d:\u00033_'D \u0003/bx\u0004!\fK";
      k[283] = "+`T|}=.n\t\u0010đ\u0000(\u007f\u0011u|9:$\r+";
      k[284] = "T?\u0005Qg^]t\u0005\u0014\u000bYSs\u001f\fgk\u00044DR;<UlD\u00041\\Fi\u0005\u000f\u000b";
      k[285] = "veXpa?\u007f.X5\r8q)B-a\n\"m\u001eu\rd )_75& /\u0018-\r";
      k[286] = "\u001cKnd\u0006r\u0015\u001378`c\u001a@ni74J\u00156\u0005\u001d3\u0019\u001d{y\\i\n\u0014";
      k[287] = "&^),Mh#Pt@ËU%Al%Ll7\u001ap{";
      k[288] = ",\u0014rUZ\u0001)\u001a/9ԡ</\u000b7\\[\u0005=P+\u0002";
      k[289] = "@x\u0017@\u000e\u0001L)\u0017\u001dvSN>+-\u001d_\u0018-@M\u000eZY&z";
      k[290] = "KS\r0YlN]P\\ȭQK\u0017X0\u001f:\u0015\u001dZ5%0F\u001cI,K3U\\L\\D3\u0014QD2G TT4";
      k[291] = "N]\u000b\u00163T\u0016CUVL\u0004\u001bU3V&6\u001aE\u0014J*\u0002\f9R\u0010<TOY\u0014R=\u0010N9X\u0010'\u001d\u0013\u0004\u0007P&\u0012w";
      k[292] = "\u0012DK%F1\u0012]Oa+&\u0001IM3l6hFSeDb\bUV$OX\u0012DK%F1\u0012]Oa+";
      k[293] = "R\u00076z\u0017aT\u0006m\u007f\u0012\u0003\u000e[*}Lo<\u000fi\"\u001b8k\u000fgdIn\u0014_)fSok";
      k[294] = "s\u001fqaNz!\u0015>g?N@(L0E+\"\u0014 bOd$";
      k[295] = "\u0018{5\u0002\u0000]Ds\u007f\u0015qVHai\u0003\u001cEJve\u0000\u0017d[gi\u000bq\\\u001er>\u001f\u000f\u000f\u001d4x";
      k[296] = "-\u000e\u0014UF\u0004$E\u0014\u0010*\u0003*B\u000e\bF1y\u0006Q^*_{B\u0013\u0012\u0012\u001d{DT\b*";
      k[297] = "4\u001b\u001d\u0013F\u0012uRJMXlcJ\u001cHR;4\u0010K\u0010>\u0007n\u0010\u001e\u0016^\u0014kQ\u0015";
      k[298] = "::\u0001zVw?4\\\u0016֡J</_s\u0014z,<Dk";
      k[299] = "\rC\b\u00183h\u0004DE\rHƿiB\u0004\u001ar9\u000bKO\u001a7UY\u0013_\u0010,h\u0006S^\u001fH";
      k[300] = "(d\u007f\u000f#\u007f|%c\tD,z5\u001fU$#j<eR# oY/\u000e&}ucoQ%(\u0016";
      k[301] = "nrBw;2g9B2W5i>X*;\u0007>~\bwgP4#Zu4jt|Y W";
      k[302] = "\u001f$F\u0018\u0016[\fi\u0011\u0016lA\u001do\u0001\u0011\u00009\u001fwA\u0013VY\fr\u0000\u0018l\t\u0015vB\u001fVIJu\u0017|";
      k[303] = "<R\u0005oD0oJ\u001e'JZgV\u000b'&jdIV<\u001c*;J\u0003_\u001f#n\u001b\f5L;uS\u0002_";
      k[304] = "s\t%}X\u0016v\u0007x\u0011Ѝ+p\u0016`tY\u0012bM|*";
      k[305] = "Y\u000ez5)S\\\u0000'YɒnZ\u0011?<(WHJ#b";
      k[306] = "B\u000fsj]kG\u0001.\u0006ƗV\u0013M*fFlG\f6`";
      k[307] = "t](|I0qSu\u0010՚\rx\u001fi*Ms+\u001c/l";
      k[308] = "98~;\u000e\"c?v>KOxk;T_0\u0003g%5K?md6uNO3=,uRrl}-z6";
      k[309] = "\u0018{\u0003AzS\u001du^-ӟn\u00149B\u0017~\u0010G:\u0004Q";
      k[310] = "s|F(5Qvr\u001bDҿl\u007f>\u0007~1\u0012,=A8";
      k[311] = "n\u0006&\f7\u000bvPyAEѠ\u0011_'\u001c}R+\u001fx\u001f(";
      k[312] = "\u001b5\"\u0019\nb\u001e;\u007fuƗ_\u0018*g\u0010\u000bf\nq{N";
      k[313] = ";2?m\u000ei><b\u0001˶T8-zd\u000fm*vf:";
      k[314] = "\u0012-\u0002>\u0018C\u0017#_Rŷ~\u001eoCh\u001c\u0000Ml\u0005.";
      k[315] = "\u0014)\u0018\nks\u0011'EfʳN\u0010f\u001d\u0002m,\u0003+J\f";
      k[316] = "0)&D\u0000#9b&\u0001l$7e<\u0019\u0000\u0016d eNl{`}g\u0015\u001d'ctc\u000flxfe!\u0003T:fcf\u0019l";
      k[317] = "W@9^s&RNd2þ\u001b\b^b\nl!H\u0001a_";
      k[318] = "!*9\u0018\u0006]$$dtŀ`\"5|\u0011\u0007Y0n`O";
      k[319] = "\u0002Y\u001eJ\u0011\u0002\u0007WC&·?]GE\u001e\u000e\u0005\u001d\u0018FK";
      k[320] = "\u0016D>H\b-\u0013Jc$Ƞ\u0010@EdI\u0017 \u0010\n7\u001eD";
      k[321] = "\u0014\u0003\u0004VIq\u0011\rY:ĂL\u0010L\u0001^O.\u0003\u0001VP";
      k[322] = "WMDmB/\tGFhx58\u0017J1\u00054V\u0014Yq\u0000D";
      k[323] = "\bmb\nST\rc?fȈi\u0006pk\u001b_\u0007\u0005c+\u001e";
      k[324] = "\u0016\u0002N\u000fLw\u0013\f\u0013cʒJ\u0015\u001d\u000b\u0006Ms\u0007F\u0017X";
      k[325] = ":\t-_*3?\u0007p3Ǭ\u000e9\u0016hV+7+Mt\b";
      k[326] = "eD4-\u0010v`JiAϳKf[q$\u0011rt\u0000mz";
      k[327] = "GK+?X:BEvSΟ\u0007DTn6Y>V\u000frh";
      k[328] = "\u0002y_L\u0013>\u0007w\u0002 Ⱦ\u0003\u000e;\u001e\u001a\u0017}]8X\\";
      k[329] = "K+M\u0015D;B`MP(<LgWHD\u000e\u001c$\t\u0012(i@y\u000fL\u0012)\u001fzZ/";
      k[330] = "|j1\b(Ip;1UP\u001br,\fe;\u0017$?f\u0005(\u0012e4\\";
      k[331] = "sh\u0013_9\u001d kU\u0019A\u0002v>\u0011\b$\u000ev)\u0002\u0001A\bsn\u0004_!\u001bv/\u000fe\"^ho\u0013\u001bq].)k";
      k[332] = "ph_\u0012:_#k\u0019TBZ~)gI.M~3'\u0018#C+6\u001dX|@~UD\u0015:\u001bk+\u0017\u0016|]\u0013";
      k[333] = "mk\u0013v\u0003ia:\u0013+{/c-,\u001b\u001075>D{\u00032t5~+@?~5Ct\u0000>qQ";
      k[334] = "f9!fe /;i1k\u001cϡPa6%~8:)6*f?Pamu{c2gl.~fP";
      k[335] = "\u001atU\r\u0017\u001aLn\u000b\u0014\u0005fAo\u000b\rjVBpV\u0016P\u0016\u001ds\u0003uS\u0000\u0018j\u0013\t\u0005\u001aFs\u0001u";
      k[336] = "kZ<u\bZnTa\u0019Ʀg8W5uJ\u0016i]b~tW?Nu}I\b\u007fOz\u0019";
      k[337] = "\u001bU$Ju\bG]n]\u0004 gcNs\u0004QQ\u0015p^f\rY_g";
      k[338] = "\t-taR Z.2'*%\u0007lR:Q?\u0000qh:V/j)s0Ec\u001b/v%Pgjs1#\u0010&\u0014 2eV^";
      k[339] = "NJmoWwHS#q\u000e\u001cο:j|\u000e\u007f\u0010Qle@aI";
      k[340] = "yXK|b@|V\u0016\u0010ӝ}u\u001a\n*f\u0003&\u0019Ll";
      k[341] = "V+\u00064JB\u0017bQjT<\u0001z\u0007o^kV P02W\f \u00051RD\ta\u000e";
      k[342] = "y!\rtn@p&@a\u0015ѩ\u001dzPn-\u001e':\u000fmx}-qZ|q@r1[s\u0015";
      k[343] = "lICzg\u0015fNI$\\K`ODu\u000b\u001c:\u001f\u001b\u00191NbA\u001b);Ih\u001f";
      k[344] = "u\u0013P:\fP+\u0019R?6[sS|1LZhOZ*__[ND+J;*I^nU\u0001j\u0016];6";
      k[345] = "\u001f\rg\u00182&\u001a\u0003:t̽\u001b@\u0013<L-!\u0000L?\u0019N";
      k[346] = "5!\fM\u0018-0/Q!Ҵ\u00106>ID\u0019)$eU\u001a";
      k[347] = "rU3(<W:Q;)f8.C(0gT\u001c\u0017m`9\bKG>7e\u0006{W-,}8";
      k[348] = "\u001f\u0018N[,\u000fM\u001fX\u001a/jHF_A*=\u001f\u001c\u000e\u0015FS\u0019[LO#\u0001\u001eM\rL";
      k[349] = "\u007f'CG,Uz)\u001e+ǌhse\u0002\u0011(\u0016 fDW";
      k[350] = "/\u0019_[\u000ea&R_\u001ebf(UE\u0006\u000eT{\u0010\u001dXb3$K\u001d\u0002Xs{HHa";
      k[351] = "\u001e\u0002 F\u0010A\rOwHjX\u0018N@C\u000fNuVxI\u0005\u001b\u001fJ'G\u000b#E\twR\u000e\u001e\u001aIv]j";
      k[352] = "\u0010UQ\u0018bZ\u0015[\ftƹg\u0013J\u0014\u0011c^\u0001\u0011\bO";
      k[353] = "1$\u0005p@U4*X\u001c\u008ehgc\\z\u0007\u001051Ul\u0003";
      k[354] = "]Q\u001e[\u0001$\t\u0010\u0002]f\u007f\u0018!\u001bC\u001aoc\\\u001fY^}Y\u001c@Z\u000b\u001e";
      k[355] = "?\u0014xR\u0007::\u001a%>Ѱ\u0007i\u0015\"S\u001879Zq\u0004K";
      k[356] = "rXQ5\u0012ewV\fYɑX-F\na\rbm\u0019\t4n";
      k[357] = "d[>'z^aUcKҺcgD{.{Zu\u001fgp";
      k[358] = "[\u0015sgi\u000b^\u001b.\u000bƼ6\u0004\u000b(3v\fDT+f";
      k[359] = ":FI\nlR?H\u0014fғo9Y\f\u0003mV+\u0002\u0010]";
      k[360] = "\u0012w$\u001c{\u0002\u0014,e\u0010#aF*0\u001as6\u0017wbO\u001fQI)e\u001d%\u0011\u0016*0";
      k[361] = "c\u0019:\u0002\u0018\u0015 Yn\u001e\u001av \u00048\u0001\u0013\n7\u0013\f\r\u0014\n;\u000f8\u001bhLa\u0019nX\b\n#\u0018*YhFa\u0002'\u0004U\u0019!\u0003(`";
      k[362] = "-U(\u0003}I([uoʸt.Jm\n|M<\u0011qT";
      k[363] = "VY\u0011#\u0014zSWLOЮG\\[\u0012pS*F\u001eI(";
      k[364] = "\u001d\f_Eo\b\u0018\u0002\u0002)Ҁ5BH\rYw\b\u001d\b\fV\u0013";
      k[365] = "B\u0006\u0004\u001d\u000f\u0001G\bYqљ<A\u0019A\u0014\u000e\u0005SB]J";
      k[366] = "i\f\u0019g-ekC\u001exj_<\\ZH| SPD)h/=SWim_";
      k[367] = "1\u0013\u0014\u0014L\u0015m\u001b^\u0003=\u001ea\tH\u0015P\rc\u001eD\u0016[wf\u0002Y\u0014@NtYEJ";
      k[368] = "\u0007-d+8M\fwqu\u0004]awcsk\r\u0001df2`7";
      k[369] = "] \u0004jE/X.Y\u0006ɛ\u0012QbE<Al\u0002a\u0003z";
      k[370] = "\u00008'\r\f2\u00056za˲\u000f\u0003'b\u0004\r6\u0011|~Z";
      k[371] = "K\u0018#\u000b4oBS#NXhLT9V4Z\u001b\u0013g\u000fi\r\u0011\u00132A<0NS3NX";
      k[372] = "-u\u0015@41({H,Ӏ\f.jPI55<1L\u0017";
      k[373] = "#d\u001dR\u001d{b-J\f\u0003\u0005t5\u001c\t\tR#oKTenyo\u001eW\u0005}|.\u0015";
      k[374] = "c&8\u0019xgf(euřZ`9}\u0010ycrbaN";
      k[375] = "i\r\u0016F\r\u0018l\u0003K*ѯ%eOW\u0010\t[6L\u0011V";
      k[376] = "ER'Y\u0016\u0019ML+C\u0014e\u0011EgRJ\u001e|\u0006z]R\u0000\u0006\u0001}^WeL]x\u0003M_\f\u0002{V.";
      k[377] = "M.+$I~H vHϠC\u001b/q%VsK`\"r\u0005";
      k[378] = "*_k3\b;~\u001ew5ojp\u000fb)o1/\t{7Rno\btS";
      k[379] = "Ur(-O\\\u0003hv4] \u0006ir1^ Uq(kB\u0010Vp(5B ";
      k[380] = "r\u0005RrQCw\u000b\u000f\u001eƥ~~G\u0013$U\u0000-DUb";
      k[381] = "\u001e\u0010#\u0019sPB\u0018i\u000e\u0002U_\rs\u001akV%\bx\u001bg\f\u0015\u0018k\u0000\u007f2";
      k[382] = "\u0000\u0007x\u0019i=FVsO`\u0003DU&\u000ekDT<&\u0017ml\u0002V:Hcb:\u0006yIll\u0004@(B:e:";
      k[383] = "?0tWLM6{t\u0012 J8|n\nLxn93Q\u0011/o<w\u000fDLig6\u0003\u001c/";
      k[384] = "x5i'\u001dMq~ibqJ\u007fysz\u001dx+5,,A/\u007fnp~J\u001fuiz q";
      k[385] = "\u0001*8OQ;Z8e\b\nAC%0\r\u0005;Y27vT!^$?\fS&]!ZFU*H<g\u0019\u0015+GX";
      k[386] = "a?!3,[>f(*006g>4\rL5cXaw^'y:*3\r9mXh-R`eb(rQ5\u0006h9.\b;<(f-]Xo2?)\u000eh\u007f!$10";
      k[387] = "p0*P~Ou>w<Ӹrs/oY\u007fKats\u0007";
      k[388] = "/G\r]WV*IP1ǉk#\u0005L\u000bS\u0015p\u0006\nM";
      k[389] = "H\u0019\u0019(B\u0012AR\u0019m.\u0015OU\u0003uB'\u001c\u0010Y\".@CK[q\u0014\u0000\u001cH\u000e\u0012";
      k[390] = "Qc\u0005P\u000fNTmX< s\u0007b_Q\u0010CW-\f\u0006C";
      k[391] = "\bJT63\u000f\rD\tZ\u038d2\fVV5uR\u001fS\u0017>";
      k[392] = "Z\u0006#SLC_\b~?б~\u0005\u0018x\u0007SDEG{R0\u0015VBu\u0005P\u0006S\u0003~?";
      k[393] = "'p\u000b>#wsx\tyq\u0014qx\u0018]w\u007f}x\u0018\u0005!/tt\u001auo$!,d";
      k[394] = "e\u0011AN\bQd\u0006X]\u000b*=\u0006QHYV;\u0000<\u000b\\V \u0016[PH\u0016!G<";
      k[395] = "Z\u001at'$DU\u001di4DД(\rc+:VZ\u0002d6)";
      k[396] = "\u001aa\u0006C}|\u001fo[/ΰA\u0019~CJ|x\u000b%_\u0014";
      k[397] = "?Q\u001eUWk6\u001a\u001e\u0010;l8\u001d\u0004\bW^jZ]_\n\t8\n\u0007\f\u000092\r\rR;";
      k[398] = "n3Xzs\u001co6_grm0*\u000efq\u00043P\u000bmp\bi`\u001b~k\u0010W";
      k[399] = "\"af\u000f;x$x(\u0011b\u0013՝\u0011a\u001e>*$k:\fcm\u007f";
      k[400] = "<}+Z\u001a#9sv6ɉ\u001e:huSX.*{nK";
      k[401] = "vBR\u000e\u000e\u0007sL\u000fb̆:u]\u0017\u0007\u000f\u0003g\u0006\u000bY";
      k[402] = "\u001c wU)C\u0010'6S\u0013\u001e\rns`t\u0005\nzb,x\u001b[q5Lk\u001e\u001az\u000f";
      k[403] = "[\b(\\)}]\b)Oi\r\fR @zZ_\u0003t\u001c\u00164YV5\u001bf2YW&[";
      k[404] = "\f\u0001\u0017\u0004SfV\u0006\u001f\u0001\u0016\u000bMRRb\nw]_.[\t;KO@X\u001a{N?\u001e\u0001\u0000{R\u0002AA\u0001t6";
      k[405] = "UZ\u0004\u0000lwY\u000b\u0004]\u00141[\u001c8m\u007f)\r\u000fS\rl,L\u0004i]/!F\u0004T\u0002o I`";
      k[406] = "C`\u0015H<\t\u0017!\tN[K\u001a9\u0011(aS\u001b!\u0010RfT\u0018$u";
      k[407] = "C\u0014\u001b+\f5\u0002N\b\"},SV\u0019|\u0011\u001e\u0007\u0016B'}y_HAxG9\u0000K\u0014\u001b";
      k[408] = "\u001f^su3y\u001aP.\u0019ƞD\u001cA6|2}\u000e\u001a*\"";
      k[409] = "\u0010\u0003266c\u0015\roZԲ^\u0013\u001cw?7g\u0001Gka";
      k[410] = "V\u0019.\u0007\u0006\fS\u0017sk\u00971\u0000Vl\u0013\b]V[|\u0017";
      k[411] = "7\b\u001cOkU2\u0006A#Ķhh\u0016G\u001btR(IDN";
      k[412] = "bnp@\u0014>g`-,ˢ\u00034o*A\u000b3d y\u0016X";
      k[413] = "Y\nZ\u0007 \u0001\u000b\u0000\u0015\u0001Q\u0000I\r\u000e[*m\n\u0010\u0001C4\u0017\r\u0017\u0002FQ]Q\u0012_\\k\u001d\u000e\u0011\n?";
      k[414] = "\u0004\u0007Y}H;X\u000f\u0013j9\u0001~*#Xn\u0001~2/D9bNG\ri[>F\r\u001a";
      k[415] = "\nR),p}\u0000U#rK(\nE*('\u001a^\u0001ptK&\u0004\u0002%u+5\u0001C.O .\\Vp/3+\u001d]J$(v\b\u0003*7-7\u00039'$(.\\\t-#\"pg";
      k[416] = "\u001dt\td*\u0016\u000f/\u0015:WT\u001ch5`;C\u001cru16MIwOqiN\u001c\u0014\u0019a+J\f-\u000b:7\u0014q";
      k[417] = "Dls\u0010% Ab.|ѹ\u001dH.2F!c\u001b-t\u0000";
      k[418] = "3\u0005X9c\u001c6\u000b\u0005U]!7J]1eC$\u0007\n?";
      k[419] = "ETSZJh\u0000VTIK\r\u0013XWh]q\u001dIZ%\u0002l\rX\u0011ZI6\u001c\\B%";
      k[420] = "?\rB\u000b6\u0018|\u000b\u0012\u001eM\u000f.\u000f.\u001f.]+NN\f+\u001c tE\u0017v\t~\u0014V\u00127\u0002D";
      k[421] = " vKI\u0011\u0003~|IL+\u0018O,E\u0015V\u0018!/VUSh";
      k[422] = "I\u001a(lr<L\u0014u\u0000ƨ\u0001EXi:v\u007f\u0016[/|";
      k[423] = "zN\u0017\u0005\u0019Q~\\VE]j,NW1[\u0016*HK\u0015K'%_J\u0004VjzM\u0016\u001a\u001f\u0016rS\u001a\u0000\u001dj";
      k[424] = "\u001eU\u0007\u001fi&\u001b[ZsȊ\u001b\u0012\u0017FImeA\u0014\u0000\u000f";
      k[425] = "V/t\fs\u000eS!)`ʮ3U01\u0005r\nGk-[";
      k[426] = "I^^\u0005?\u0003\u0013YV\u0000zn\u001c\r\u001bjn\u0011s\u0001\u0005\u000bz\u001e\u001d\u0002\u0016K\u007fn";
      k[427] = "\u0010\b\r!:<\u0019C\rdV;\u0017D\u0017|:\tD\u0001N&Vn\u001bZOxl.DY\u001a\u001b";
      k[428] = "Z$?\u0012B Vah\u00199?Pcf\u0019U\r\u0004\":D9j\\}>\u001d\u0003*\u0003~k~";
      k[429] = "{ \"g<\u0015~.\u007f\u000bȺ(wbc18V$a%w";
      k[430] = "\u0010\u0013Z\t\u001f\u0012\u0015\u001d\u0007eȌ/\u001cQ\u001b_\u001bQOR]\u0019";
      k[431] = "Y1=-('\u000b6+l+B\u000eo,7.\u0015Y5}lB{_r?9')Xd~:";
      k[432] = "@B=\u001cP)GS?Mi/WT7B\u0012B\u0014I8Z\f8\u0013N;_irOKfES2\u0010H3&";
      k[433] = "S=>aI-\u0001o7wMU\u000fh\"g\u00159=>g;Moj5el\u00021Wj%m\rU";
      k[434] = "/\u0003c1P+*\u0004x4<u~\u0011DlYbw\u0000YdYw\u0013Qm=P$b\u0000gj[\u001a";
      k[435] = "b&z\u0017JRpaxL6\bog|\u001eP\u001fN|c\u001es\u0002vyg\b6\u0007vviK\\\u001b)xgs";
      k[436] = "\njZ5:N\u000fd\u0007YŐs\u0001~_!=N\by\u00124";
      k[437] = "L]\u0013|\u001e)\u000f[Cie+P~\u0016o\u0004>Q_\u007fh\u0006lX\u001e\u001f{\u0003-S$\u0014`^8\rD\u0007e\u001f37";
      k[438] = "r4D/\u0010F}3Y<pȺ\u0000a\r:\u0000P=>M;\u000f4";
      k[439] = "\u00023\u0005{#\u001a\u000bx\u0005>O\u001d\u0005\u007f\u001f&#/S=C|rx\taO<?\u0016\nr\u000f9O";
      k[440] = "n \r\u0006V@k.Pjη}bbLPR\u00031a\n\u0016";
      k[441] = "\"]\u0003]+i+\u0016\u0003\u0018Ge)\u0000\u001d\u000b\u00100yQEg=q9\u0012\u0014\n#yp\u0002";
      k[442] = "Y\bTb\"$^\u0019V3\u001b\u0006v&76p,\rZ\\1a.\\";
      k[443] = "mg-\u0001MDd,-D!Cj+7\\Mq:gm\n!\u001f7;hC_^~l6]!";
      k[444] = "Zx\u001d=;bS3\u001dxWe]4\u0007`;W\u000bv[:k\u0000Q*Wz'nR9\u0017\u007fW";
      k[445] = "Y|\u0007<P\u001a\\rZPѿ'U>FjTY\u0006=\u0000,";
      k[446] = "\u0011u[b> \u001d$[?Ff\u001f3f\u000f-~I \fo>{\b+6?}v\u0002+\u000b`=w\rO";
      k[447] = "5\ny>'F0\u0004$Rʲ{9H8h#\u0005jK~.";
      k[448] = "\"K\b\\9M$RFB`&Ơ;\u0006^<\u001ex\u0001F\u0001?K";
      k[449] = ")\u00194X/\u0004,\u0017i4ɛ9*\u0006qQ.\u00008]m\u000f";
      k[450] = "\u001b;qp\u0013P\u0003m.=a\u0013d-xb\u0013\u0018^5.=^";
      k[451] = "7l5y0\u0017by .%zvx$s'z2puye\u000bcz\"r[J5i5qf\u0015uh:\u0015";
      k[452] = "\u000b8Kq\f\"\u001d>\u001fw28\u0010]F&\u000b1\u0000'Jc\\:";
      k[453] = "\u0002$g\u001b\u001d4\u000eugFer\fbO\u0011\u0019h\u0006x\n\u001d\u00062\u000e$j\u000e\u0003s\u0005\u001ea\u0015^f[~r\u0010\u001fmauiM\n3\u0001fl\f\u0001\tQ%a\u0006\u00014\u000ee`\te";
      k[454] = "V\u0003\u00046\u001d\"\t\u001f\u000fx\u0018M\u0014\b\u0001W\u00172o\u0004\u001f6\u0003=\u0001\u0007\fv\u0006M_^\u0016v\u001ap\u0000\u001e\u0017y~";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4]);
            k[var4] = var5;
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               k[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     k[var4] = var13;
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
               var12 = D(252945660096242L, 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = l[var4];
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
               k[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(252945660096242L, 0L);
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
                     k[var4] = var19;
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
               var23 = D(252945660096242L, 0L);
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
         if (var8 != 'l' && var8 != 'a' && var8 != 162 && var8 != 170) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'X') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 196) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'l') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'a') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 162) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_C7F15E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
