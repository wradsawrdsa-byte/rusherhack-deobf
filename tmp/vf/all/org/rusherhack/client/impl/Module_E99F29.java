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
import java.util.List;
import java.util.Map;
import java.util.Queue;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2596;
import net.minecraft.class_2813;
import net.minecraft.class_304;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.events.game.C_FE5CEA;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public final class Module_E99F29 extends ToggleableModule {
   private final BooleanSetting Ȯ;
   private final BooleanSetting Ń;
   private final NullSetting В;
   private final Queue<class_2813> Ԓ;
   private final BooleanSetting Ț;
   private final BooleanSetting Ǐ;
   private long һ;
   private final BooleanSetting ҳ;
   private final BooleanSetting ş;
   public static Module_E99F29 ϭ;
   private final NumberSetting<Float> Ĩ;
   private final EnumSetting<Enum_31EB40> ɞ;
   private final BooleanSetting ԝ;
   public static final List<class_304> ƪ;
   private final BooleanSetting ξ;
   private static final long a = C_D10D50.a(6897165804839470440L, 5638777790979016388L, MethodHandles.lookup().lookupClass()).a(149441584767836L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[154];
   private static final String[] k = new String[154];

   @Subscribe
   private void x(EventPacket$Send param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_E99F29.a J
      // 003: ldc2_w 136907924676120
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 1987090365868414236
      // 00b: lload 2
      // 00c: invokedynamic k (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: astore 6
      // 016: aload 1
      // 017: ldc2_w 1991233606842623902
      // 01a: lload 2
      // 01b: invokedynamic À (Ljava/lang/Object;JJ)Lnet/minecraft/class_2596; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: dup
      // 021: astore 0
      // 022: aload 4
      // 024: ifnull 048
      // 027: instanceof net/minecraft/class_2813
      // 02a: ifeq 33b
      // 02d: goto 03a
      // 030: ldc2_w 1994021058757687735
      // 033: lload 2
      // 034: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: athrow
      // 03a: aload 0
      // 03b: goto 048
      // 03e: ldc2_w 1994021058757687735
      // 041: lload 2
      // 042: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: athrow
      // 048: checkcast net/minecraft/class_2813
      // 04b: astore 5
      // 04d: aload 6
      // 04f: ldc2_w 1986955457036858523
      // 052: lload 2
      // 053: invokedynamic Þ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: ldc2_w 1990890710887124078
      // 05b: lload 2
      // 05c: invokedynamic À (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: checkcast org/rusherhack/client/impl/Enum_31EB40
      // 064: ldc2_w 1994301431188042754
      // 067: lload 2
      // 068: invokedynamic À (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: lookupswitch 718 2 0 27 1 153
      // 088: aload 6
      // 08a: goto 097
      // 08d: ldc2_w 1994021058757687735
      // 090: lload 2
      // 091: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: athrow
      // 097: bipush 0
      // 098: ifne 097
      // 09b: aload 5
      // 09d: ldc2_w 1987328744935716372
      // 0a0: lload 2
      // 0a1: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: aload 4
      // 0a8: ifnull 104
      // 0ab: goto 0b8
      // 0ae: ldc2_w 1994021058757687735
      // 0b1: lload 2
      // 0b2: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: athrow
      // 0b8: ifne 0de
      // 0bb: goto 0c8
      // 0be: ldc2_w 1994021058757687735
      // 0c1: lload 2
      // 0c2: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: aload 6
      // 0ca: ldc2_w 1993318963095798704
      // 0cd: lload 2
      // 0ce: invokedynamic À (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: return
      // 0d4: ldc2_w 1994021058757687735
      // 0d7: lload 2
      // 0d8: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: aload 6
      // 0e0: ldc2_w 1993896398705303775
      // 0e3: lload 2
      // 0e4: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/util/Queue; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: aload 5
      // 0eb: ldc2_w 1993348340810408147
      // 0ee: lload 2
      // 0ef: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: aload 1
      // 0f5: bipush 5
      // 0f6: bipush 2
      // 0f7: ishr
      // 0f8: dup
      // 0f9: dup
      // 0fa: pop2
      // 0fb: ldc2_w 1991949454310719423
      // 0fe: lload 2
      // 0ff: invokedynamic À (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: pop
      // 105: return
      // 106: ldc2_w 1987610677129820705
      // 109: lload 2
      // 10a: invokedynamic Õ (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: ldc2_w 1994142747553857142
      // 112: lload 2
      // 113: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: ldc2_w 1992247529852699712
      // 11b: lload 2
      // 11c: invokedynamic À (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: aload 4
      // 123: ifnull 17e
      // 126: ifeq 17d
      // 129: goto 136
      // 12c: ldc2_w 1994021058757687735
      // 12f: lload 2
      // 130: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: athrow
      // 136: ldc2_w 1987886068449812157
      // 139: lload 2
      // 13a: invokedynamic k (JJ)Lorg/rusherhack/client/api/system/IServerState; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: ldc2_w 1992600115082425942
      // 142: lload 2
      // 143: invokedynamic À (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: aload 4
      // 14a: ifnull 17e
      // 14d: goto 15a
      // 150: ldc2_w 1994021058757687735
      // 153: lload 2
      // 154: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: athrow
      // 15a: ifeq 17d
      // 15d: goto 16a
      // 160: ldc2_w 1994021058757687735
      // 163: lload 2
      // 164: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: athrow
      // 16a: bipush 2
      // 16b: bipush 3
      // 16c: ixor
      // 16d: dup
      // 16e: dup
      // 16f: pop2
      // 170: goto 181
      // 173: ldc2_w 1994021058757687735
      // 176: lload 2
      // 177: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: athrow
      // 17d: bipush 0
      // 17e: bipush 1
      // 17f: dup
      // 180: pop2
      // 181: istore 0
      // 182: iload 0
      // 183: aload 4
      // 185: ifnull 206
      // 188: ifeq 1eb
      // 18b: goto 198
      // 18e: ldc2_w 1994021058757687735
      // 191: lload 2
      // 192: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: athrow
      // 198: ldc2_w 1987610677129820705
      // 19b: lload 2
      // 19c: invokedynamic Õ (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: ldc2_w 1994142747553857142
      // 1a4: lload 2
      // 1a5: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: ldc2_w 1986675447240920615
      // 1ad: lload 2
      // 1ae: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: new net/minecraft/class_2848
      // 1b6: dup
      // 1b7: ldc2_w 1987610677129820705
      // 1ba: lload 2
      // 1bb: invokedynamic Õ (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: ldc2_w 1994142747553857142
      // 1c3: lload 2
      // 1c4: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: ldc2_w 1991016907941917220
      // 1cc: lload 2
      // 1cd: invokedynamic Õ (JJ)Lnet/minecraft/class_2848$class_2849; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: invokespecial net/minecraft/class_2848.<init> (Lnet/minecraft/class_1297;Lnet/minecraft/class_2848$class_2849;)V
      // 1d5: ldc2_w 1992022738090949705
      // 1d8: lload 2
      // 1d9: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: goto 1eb
      // 1e1: ldc2_w 1994021058757687735
      // 1e4: lload 2
      // 1e5: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: athrow
      // 1eb: ldc2_w 1987610677129820705
      // 1ee: lload 2
      // 1ef: invokedynamic Õ (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: ldc2_w 1994142747553857142
      // 1f7: lload 2
      // 1f8: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: ldc2_w 1991319551212306974
      // 200: lload 2
      // 201: invokedynamic À (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: aload 4
      // 208: ifnull 2d5
      // 20b: ifeq 2c9
      // 20e: goto 21b
      // 211: ldc2_w 1994021058757687735
      // 214: lload 2
      // 215: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: athrow
      // 21b: ldc2_w 1987610677129820705
      // 21e: lload 2
      // 21f: invokedynamic Õ (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 224: ldc2_w 1994142747553857142
      // 227: lload 2
      // 228: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d: ldc2_w 1986675447240920615
      // 230: lload 2
      // 231: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 236: new net/minecraft/class_2828$class_2829
      // 239: dup
      // 23a: ldc2_w 1987610677129820705
      // 23d: lload 2
      // 23e: invokedynamic Õ (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 243: ldc2_w 1994142747553857142
      // 246: lload 2
      // 247: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24c: ldc2_w 1993629986775172368
      // 24f: lload 2
      // 250: invokedynamic À (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 255: ldc2_w 1987610677129820705
      // 258: lload 2
      // 259: invokedynamic Õ (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25e: ldc2_w 1994142747553857142
      // 261: lload 2
      // 262: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: ldc2_w 1986773616116399430
      // 26a: lload 2
      // 26b: invokedynamic À (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 270: ldc2_w 0.1
      // 273: dadd
      // 274: ldc2_w 1987610677129820705
      // 277: lload 2
      // 278: invokedynamic Õ (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27d: ldc2_w 1994142747553857142
      // 280: lload 2
      // 281: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 286: ldc2_w 1992409377080632298
      // 289: lload 2
      // 28a: invokedynamic À (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28f: bipush 3
      // 290: bipush 3
      // 291: ixor
      // 292: bipush 1
      // 293: dup
      // 294: pop2
      // 295: ldc2_w 1987610677129820705
      // 298: lload 2
      // 299: invokedynamic Õ (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29e: ldc2_w 1994142747553857142
      // 2a1: lload 2
      // 2a2: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a7: ldc2_w 1994063189118956454
      // 2aa: lload 2
      // 2ab: invokedynamic Þ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b0: invokespecial net/minecraft/class_2828$class_2829.<init> (DDDZZ)V
      // 2b3: ldc2_w 1992022738090949705
      // 2b6: lload 2
      // 2b7: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bc: goto 2c9
      // 2bf: ldc2_w 1994021058757687735
      // 2c2: lload 2
      // 2c3: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c8: athrow
      // 2c9: aload 5
      // 2cb: ldc2_w 1986889454272437887
      // 2ce: lload 2
      // 2cf: invokedynamic k (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d4: iload 0
      // 2d5: ifeq 32b
      // 2d8: ldc2_w 1987610677129820705
      // 2db: lload 2
      // 2dc: invokedynamic Õ (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e1: ldc2_w 1994142747553857142
      // 2e4: lload 2
      // 2e5: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ea: ldc2_w 1986675447240920615
      // 2ed: lload 2
      // 2ee: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f3: new net/minecraft/class_2848
      // 2f6: dup
      // 2f7: ldc2_w 1987610677129820705
      // 2fa: lload 2
      // 2fb: invokedynamic Õ (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 300: ldc2_w 1994142747553857142
      // 303: lload 2
      // 304: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 309: ldc2_w 1993592753274889620
      // 30c: lload 2
      // 30d: invokedynamic Õ (JJ)Lnet/minecraft/class_2848$class_2849; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 312: invokespecial net/minecraft/class_2848.<init> (Lnet/minecraft/class_1297;Lnet/minecraft/class_2848$class_2849;)V
      // 315: ldc2_w 1992022738090949705
      // 318: lload 2
      // 319: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31e: goto 32b
      // 321: ldc2_w 1994021058757687735
      // 324: lload 2
      // 325: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32a: athrow
      // 32b: aload 1
      // 32c: bipush 5
      // 32d: bipush 2
      // 32e: ishr
      // 32f: dup
      // 330: dup
      // 331: pop2
      // 332: ldc2_w 1991949454310719423
      // 335: lload 2
      // 336: invokedynamic À (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33b: return
   }

   private boolean Ն(class_2813 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_E99F29.a J
      // 003: ldc2_w 30469580956263
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 2876945957294647651
      // 00b: lload 2
      // 00c: invokedynamic k (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: aload 4
      // 01a: ifnull 048
      // 01d: ldc2_w 2871102176777175440
      // 020: lload 2
      // 021: invokedynamic À (Ljava/lang/Object;JJ)S bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: ifge 047
      // 029: goto 036
      // 02c: ldc2_w 2869717259148674504
      // 02f: lload 2
      // 030: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: athrow
      // 036: bipush 5
      // 037: bipush 3
      // 038: ishr
      // 039: bipush 1
      // 03a: dup
      // 03b: pop2
      // 03c: ireturn
      // 03d: ldc2_w 2869717259148674504
      // 040: lload 2
      // 041: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: athrow
      // 047: aload 0
      // 048: aload 4
      // 04a: ifnull 081
      // 04d: ldc2_w 2876201140185880196
      // 050: lload 2
      // 051: invokedynamic À (Ljava/lang/Object;JJ)Lnet/minecraft/class_1713; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: ldc2_w 2870864576362583522
      // 059: lload 2
      // 05a: invokedynamic Õ (JJ)Lnet/minecraft/class_1713; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: if_acmpeq 080
      // 062: goto 06f
      // 065: ldc2_w 2869717259148674504
      // 068: lload 2
      // 069: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: athrow
      // 06f: bipush 2
      // 070: bipush 5
      // 071: iand
      // 072: bipush 1
      // 073: dup
      // 074: pop2
      // 075: ireturn
      // 076: ldc2_w 2869717259148674504
      // 079: lload 2
      // 07a: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: athrow
      // 080: aload 0
      // 081: ldc2_w 2872598506730299870
      // 084: lload 2
      // 085: invokedynamic À (Ljava/lang/Object;JJ)Lnet/minecraft/class_10938; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: ldc2_w 2871293682480088131
      // 08d: lload 2
      // 08e: invokedynamic Õ (JJ)Lnet/minecraft/class_10938; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: invokeinterface net/minecraft/class_10938.equals (Ljava/lang/Object;)Z 2
      // 098: aload 4
      // 09a: ifnull 0c8
      // 09d: ifeq 0be
      // 0a0: goto 0ad
      // 0a3: ldc2_w 2869717259148674504
      // 0a6: lload 2
      // 0a7: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: athrow
      // 0ad: bipush 2
      // 0ae: bipush 5
      // 0af: iand
      // 0b0: bipush 1
      // 0b1: dup
      // 0b2: pop2
      // 0b3: ireturn
      // 0b4: ldc2_w 2869717259148674504
      // 0b7: lload 2
      // 0b8: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: athrow
      // 0be: aload 0
      // 0bf: ldc2_w 2872877682374727577
      // 0c2: lload 2
      // 0c3: invokedynamic À (Ljava/lang/Object;JJ)B bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: bipush 3
      // 0c9: bipush 5
      // 0ca: iand
      // 0cb: dup
      // 0cc: dup
      // 0cd: pop2
      // 0ce: aload 4
      // 0d0: ifnull 161
      // 0d3: if_icmpne 15f
      // 0d6: goto 0e3
      // 0d9: ldc2_w 2869717259148674504
      // 0dc: lload 2
      // 0dd: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: ldc2_w 2876127063128114782
      // 0e6: lload 2
      // 0e7: invokedynamic Õ (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: ldc2_w 2869911653169054217
      // 0ef: lload 2
      // 0f0: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: ldc2_w 2864430637006852188
      // 0f8: lload 2
      // 0f9: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: aload 0
      // 0ff: ldc2_w 2871102176777175440
      // 102: lload 2
      // 103: invokedynamic À (Ljava/lang/Object;JJ)S bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: ldc2_w 2876855419939512103
      // 10b: lload 2
      // 10c: invokedynamic À (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1735; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: ldc2_w 2872152625876607135
      // 114: lload 2
      // 115: invokedynamic À (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: ldc2_w 2872016010950007751
      // 11d: lload 2
      // 11e: invokedynamic Õ (JJ)Lnet/minecraft/class_6862; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: ldc2_w 2877424824822205858
      // 126: lload 2
      // 127: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: aload 4
      // 12e: ifnull 163
      // 131: goto 13e
      // 134: ldc2_w 2869717259148674504
      // 137: lload 2
      // 138: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: athrow
      // 13e: ifeq 15f
      // 141: goto 14e
      // 144: ldc2_w 2869717259148674504
      // 147: lload 2
      // 148: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: athrow
      // 14e: bipush 3
      // 14f: bipush 4
      // 150: iand
      // 151: bipush 1
      // 152: dup
      // 153: pop2
      // 154: ireturn
      // 155: ldc2_w 2869717259148674504
      // 158: lload 2
      // 159: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: athrow
      // 15f: bipush 1
      // 160: dup
      // 161: dup
      // 162: pop2
      // 163: ireturn
   }

   public Module_E99F29() {
      long var1 = a ^ 133260033744771L;
      c<"p">(27503, 730275759168829362L ^ var1);
      super("InventoryMove", C_78E698.ġ(c<"p">(5839, 5660035262281730579L ^ var1)), e<"Õ">(-2721437605746657744L, var1));
      this.ɞ = new EnumSetting<>(e<"k">(c<"p">(10628, 3663131647323731295L ^ var1), -2720349490658310016L, var1), e<"Õ">(-2724080811672799281L, var1));
      String var10016 = e<"k">(c<"p">(22721, 5932199623349699602L ^ var1), -2733724038177000075L, var1);
      int var10019 = 4 ^ 5;
      this.ҳ = new BooleanSetting(var10016, e<"k">((boolean)(4 ^ 5), -2720778573944862561L, var1));
      String var10015 = e<"k">(c<"p">(30055, 7793214458281699774L ^ var1), -2720349490658310016L, var1);
      int var31 = 2 & 5;
      boolean var10018 = true;
      this.Ń = new BooleanSetting(var10015, e<"k">((boolean)var31, -2720778573944862561L, var1));
      this.Ĩ = new NumberSetting<>(
         e<"k">(c<"p">(1058, 1894412411859228925L ^ var1), -2733724038177000075L, var1),
         e<"k">(8.0F, -2723305052223523004L, var1),
         e<"k">(1.0F, -2723305052223523004L, var1),
         e<"k">(20.0F, -2723305052223523004L, var1)
      );
      this.В = new NullSetting(e<"k">(c<"p">(22863, 6465939610916259226L ^ var1), -2720349490658310016L, var1));
      String var10012 = e<"k">(c<"p">(2868, 4991196731581585386L ^ var1), -2733724038177000075L, var1);
      int var30 = 2 ^ 3;
      this.Ț = new BooleanSetting(var10012, e<"k">((boolean)(2 ^ 3), -2720778573944862561L, var1));
      String var10011 = e<"k">(c<"p">(17726, 2469061309478672873L ^ var1), -2720349490658310016L, var1);
      int var10014 = 5 >> 2;
      this.ԝ = new BooleanSetting(var10011, e<"k">((boolean)(5 >> 2), -2720778573944862561L, var1));
      String var10010 = e<"k">(c<"p">(17065, 4798942348925345395L ^ var1), -2733724038177000075L, var1);
      int var10013 = 2 ^ 3;
      this.Ȯ = new BooleanSetting(var10010, e<"k">((boolean)(2 ^ 3), -2720778573944862561L, var1));
      String var10009 = e<"k">(c<"p">(25179, 7005383799319117455L ^ var1), -2720349490658310016L, var1);
      int var26 = 5 >> 3;
      boolean var29 = true;
      this.Ǐ = new BooleanSetting(var10009, e<"k">((boolean)var26, -2720778573944862561L, var1));
      String var10008 = e<"k">(c<"p">(7648, 2264829939044532534L ^ var1), -2733724038177000075L, var1);
      int var28 = 2 ^ 3;
      this.ş = new BooleanSetting(var10008, e<"k">((boolean)(2 ^ 3), -2720778573944862561L, var1));
      String var10007 = e<"k">(c<"p">(20310, 773183902220424078L ^ var1), -2720349490658310016L, var1);
      int var25 = 3 & 4;
      boolean var27 = true;
      this.ξ = new BooleanSetting(var10007, e<"k">((boolean)var25, -2720778573944862561L, var1));
      this.Ԓ = new ArrayDeque<>();
      e<"K">(this, e<"k">(-2734930206975185543L, var1), -2722876754718689649L, var1);
      e<"£">(this, -2723542226506030285L, var1);
      NullSetting var10000 = e<"Þ">(this, -2724570987611435827L, var1);
      int var10001 = d<"l">(26170, 4307295005848824495L ^ var1);
      int var10003 = 1;
      Setting[] var4 = new Setting[var10001];
      var10003 = (boolean)1;
      var10003 = 2 & 5;
      int var10005 = 1;
      var4[var10003] = e<"Þ">(this, -2735332445514342980L, var1);
      var10005 = 4 ^ 5;
      var4[4 ^ 5] = e<"Þ">(this, -2721047339369145166L, var1);
      int var16 = 1;
      var4[2] = e<"Þ">(this, -2721513097516013463L, var1);
      var16 = (boolean)1;
      var4[3] = e<"Þ">(this, -2734030585316213786L, var1);
      var16 = (boolean)1;
      var4[4] = e<"Þ">(this, -2722754572576310158L, var1);
      var16 = (boolean)1;
      var4[5] = e<"Þ">(this, -2720574650015383340L, var1);
      e<"À">(var10000, var4, -2721503147698019722L, var1);
      BooleanSetting var3 = e<"Þ">(this, -2724629799265112705L, var1);
      int var9 = 1;
      Setting[] var5 = new Setting[2];
      var9 = (boolean)1;
      var9 = 3 & 4;
      var16 = (boolean)1;
      var5[var9] = e<"Þ">(this, -2722411157288307186L, var1);
      var16 = 3 >> 1;
      var5[3 >> 1] = e<"Þ">(this, -2734840875353269338L, var1);
      e<"À">(var3, var5, -2721503147698019722L, var1);
      int var12 = 1;
      Setting[] var6 = new Setting[3];
      var12 = (boolean)1;
      var12 = 3 & 4;
      int var22 = 1;
      var6[var12] = e<"Þ">(this, -2735918345500330752L, var1);
      var22 = 5 >> 2;
      var6[5 >> 2] = e<"Þ">(this, -2724629799265112705L, var1);
      boolean var24 = true;
      var6[2] = e<"Þ">(this, -2724570987611435827L, var1);
      e<"À">(this, var6, -2723244927321876907L, var1);
   }

   @Subscribe
   private void Ŀ(EventRender3D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_E99F29.a J
      // 003: ldc2_w 17571984663456
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -1861144054060750684
      // 00b: lload 2
      // 00c: invokedynamic k (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: aload 4
      // 01a: ifnull 0bf
      // 01d: ldc2_w -1868046709217177252
      // 020: lload 2
      // 021: invokedynamic Þ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: ldc2_w -1866350676332924458
      // 029: lload 2
      // 02a: invokedynamic À (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: checkcast java/lang/Boolean
      // 032: ldc2_w -1865649990583319094
      // 035: lload 2
      // 036: invokedynamic À (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: ifeq 0be
      // 03e: goto 04b
      // 041: ldc2_w -1867765787403058161
      // 044: lload 2
      // 045: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: aload 1
      // 04c: ldc2_w -1865761617348982227
      // 04f: lload 2
      // 050: invokedynamic Þ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: ldc2_w -1866350676332924458
      // 058: lload 2
      // 059: invokedynamic À (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: checkcast java/lang/Boolean
      // 061: ldc2_w -1865649990583319094
      // 064: lload 2
      // 065: invokedynamic À (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: aload 4
      // 06c: ifnull 0bb
      // 06f: goto 07c
      // 072: ldc2_w -1867765787403058161
      // 075: lload 2
      // 076: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: athrow
      // 07c: ifne 0d2
      // 07f: goto 08c
      // 082: ldc2_w -1867765787403058161
      // 085: lload 2
      // 086: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: athrow
      // 08c: aload 1
      // 08d: aload 4
      // 08f: ifnull 0bf
      // 092: goto 09f
      // 095: ldc2_w -1867765787403058161
      // 098: lload 2
      // 099: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: athrow
      // 09f: bipush 3
      // 0a0: bipush 1
      // 0a1: ishr
      // 0a2: dup
      // 0a3: dup
      // 0a4: pop2
      // 0a5: ldc2_w -1860861316443473035
      // 0a8: lload 2
      // 0a9: invokedynamic À (Ljava/lang/Object;ZJJ)Z bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: goto 0bb
      // 0b1: ldc2_w -1867765787403058161
      // 0b4: lload 2
      // 0b5: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: athrow
      // 0bb: ifne 0d2
      // 0be: aload 1
      // 0bf: ldc2_w -1861985834180538022
      // 0c2: lload 2
      // 0c3: invokedynamic k (JJ)J bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: ldc2_w -1867567998545638740
      // 0cb: lload 2
      // 0cc: invokedynamic K (Ljava/lang/Object;JJJ)V bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: return
      // 0d2: ldc2_w -1860802353309399143
      // 0d5: lload 2
      // 0d6: invokedynamic Õ (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: ldc2_w -1868672390891723345
      // 0de: lload 2
      // 0df: invokedynamic À (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: astore 0
      // 0e5: dconst_0
      // 0e6: dstore 5
      // 0e8: dconst_0
      // 0e9: dstore 7
      // 0eb: aload 0
      // 0ec: bipush 66
      // 0ee: ldc2_w 1408656304194072822
      // 0f1: lload 2
      // 0f2: lxor
      // 0f3: invokedynamic l (IJ)I bsm=org/rusherhack/client/impl/Module_E99F29.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: bipush 1
      // 0f9: dup
      // 0fa: pop2
      // 0fb: ldc2_w -1861014900233656380
      // 0fe: lload 2
      // 0ff: invokedynamic k (Ljava/lang/Object;IJJ)Z bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: aload 4
      // 106: ifnull 158
      // 109: ifeq 13e
      // 10c: goto 119
      // 10f: ldc2_w -1867765787403058161
      // 112: lload 2
      // 113: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: athrow
      // 119: dload 7
      // 11b: aload 1
      // 11c: ldc2_w -1862077371821611131
      // 11f: lload 2
      // 120: invokedynamic Þ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: ldc2_w -1866350676332924458
      // 128: lload 2
      // 129: invokedynamic À (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: checkcast java/lang/Float
      // 131: ldc2_w -1868344446098270250
      // 134: lload 2
      // 135: invokedynamic À (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: f2d
      // 13b: dsub
      // 13c: dstore 7
      // 13e: aload 0
      // 13f: sipush 17347
      // 142: ldc2_w 7943665290526487414
      // 145: lload 2
      // 146: lxor
      // 147: invokedynamic l (IJ)I bsm=org/rusherhack/client/impl/Module_E99F29.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: bipush 1
      // 14d: dup
      // 14e: pop2
      // 14f: ldc2_w -1861014900233656380
      // 152: lload 2
      // 153: invokedynamic k (Ljava/lang/Object;IJJ)Z bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: aload 4
      // 15a: ifnull 1ac
      // 15d: ifeq 192
      // 160: goto 16d
      // 163: ldc2_w -1867765787403058161
      // 166: lload 2
      // 167: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: athrow
      // 16d: dload 7
      // 16f: aload 1
      // 170: ldc2_w -1862077371821611131
      // 173: lload 2
      // 174: invokedynamic Þ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: ldc2_w -1866350676332924458
      // 17c: lload 2
      // 17d: invokedynamic À (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: checkcast java/lang/Float
      // 185: ldc2_w -1868344446098270250
      // 188: lload 2
      // 189: invokedynamic À (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: f2d
      // 18f: dadd
      // 190: dstore 7
      // 192: aload 0
      // 193: sipush 23521
      // 196: ldc2_w 6183577436064770902
      // 199: lload 2
      // 19a: lxor
      // 19b: invokedynamic l (IJ)I bsm=org/rusherhack/client/impl/Module_E99F29.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: bipush 1
      // 1a1: dup
      // 1a2: pop2
      // 1a3: ldc2_w -1861014900233656380
      // 1a6: lload 2
      // 1a7: invokedynamic k (Ljava/lang/Object;IJJ)Z bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: aload 4
      // 1ae: ifnull 200
      // 1b1: ifeq 1e6
      // 1b4: goto 1c1
      // 1b7: ldc2_w -1867765787403058161
      // 1ba: lload 2
      // 1bb: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: athrow
      // 1c1: dload 5
      // 1c3: aload 1
      // 1c4: ldc2_w -1862077371821611131
      // 1c7: lload 2
      // 1c8: invokedynamic Þ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: ldc2_w -1866350676332924458
      // 1d0: lload 2
      // 1d1: invokedynamic À (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: checkcast java/lang/Float
      // 1d9: ldc2_w -1868344446098270250
      // 1dc: lload 2
      // 1dd: invokedynamic À (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e2: f2d
      // 1e3: dsub
      // 1e4: dstore 5
      // 1e6: aload 0
      // 1e7: sipush 20029
      // 1ea: ldc2_w 4466775476417855118
      // 1ed: lload 2
      // 1ee: lxor
      // 1ef: invokedynamic l (IJ)I bsm=org/rusherhack/client/impl/Module_E99F29.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: bipush 1
      // 1f5: dup
      // 1f6: pop2
      // 1f7: ldc2_w -1861014900233656380
      // 1fa: lload 2
      // 1fb: invokedynamic k (Ljava/lang/Object;IJJ)Z bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: aload 4
      // 202: ifnull 23e
      // 205: ifeq 23a
      // 208: goto 215
      // 20b: ldc2_w -1867765787403058161
      // 20e: lload 2
      // 20f: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: athrow
      // 215: dload 5
      // 217: aload 1
      // 218: ldc2_w -1862077371821611131
      // 21b: lload 2
      // 21c: invokedynamic Þ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: ldc2_w -1866350676332924458
      // 224: lload 2
      // 225: invokedynamic À (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22a: checkcast java/lang/Float
      // 22d: ldc2_w -1868344446098270250
      // 230: lload 2
      // 231: invokedynamic À (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 236: f2d
      // 237: dadd
      // 238: dstore 5
      // 23a: dload 7
      // 23c: dconst_0
      // 23d: dcmpl
      // 23e: aload 4
      // 240: ifnull 264
      // 243: ifne 267
      // 246: goto 253
      // 249: ldc2_w -1867765787403058161
      // 24c: lload 2
      // 24d: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 252: athrow
      // 253: dload 5
      // 255: dconst_0
      // 256: dcmpl
      // 257: goto 264
      // 25a: ldc2_w -1867765787403058161
      // 25d: lload 2
      // 25e: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 263: athrow
      // 264: ifeq 2ae
      // 267: ldc2_w -1861985834180538022
      // 26a: lload 2
      // 26b: invokedynamic k (JJ)J bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 270: aload 1
      // 271: ldc2_w -1867567998545638740
      // 274: lload 2
      // 275: invokedynamic Þ (Ljava/lang/Object;JJ)J bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: lsub
      // 27b: l2f
      // 27c: ldc_w 1000.0
      // 27f: fdiv
      // 280: fstore 0
      // 281: ldc2_w -1860802353309399143
      // 284: lload 2
      // 285: invokedynamic Õ (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28a: ldc2_w -1867607101811031090
      // 28d: lload 2
      // 28e: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 293: dload 5
      // 295: ldc2_w 100.0
      // 298: dmul
      // 299: fload 0
      // 29a: f2d
      // 29b: dmul
      // 29c: dload 7
      // 29e: ldc2_w 100.0
      // 2a1: dmul
      // 2a2: fload 0
      // 2a3: f2d
      // 2a4: dmul
      // 2a5: ldc2_w -1867726220116175648
      // 2a8: lload 2
      // 2a9: invokedynamic À (Ljava/lang/Object;DDJJ)V bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ae: aload 1
      // 2af: ldc2_w -1861985834180538022
      // 2b2: lload 2
      // 2b3: invokedynamic k (JJ)J bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b8: ldc2_w -1867567998545638740
      // 2bb: lload 2
      // 2bc: invokedynamic K (Ljava/lang/Object;JJJ)V bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c1: return
   }

   private void ʷ() {
      long var1 = a ^ 13671402478230L;
      Module_E99F29 var10000 = this;

      try {
         while (!e<"À">(e<"Þ">(var10000, 2244427444891395153L, var1), 2245159721875137013L, var1)) {
            e<"k">((class_2596)e<"À">(e<"Þ">(this, 2244427444891395153L, var1), 2244657454557202215L, var1), 2241853106486893297L, var1);
            var10000 = this;
         }
      } catch (class_151 var3) {
         throw e<"k">(var3, 2243460558395768121L, var1);
      }
   }

   public boolean ϣ(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_E99F29.a J
      // 003: ldc2_w 124148798465412
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6913135082369732992
      // 00b: lload 2
      // 00c: invokedynamic k (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: ldc2_w -6914884647630995011
      // 019: lload 2
      // 01a: invokedynamic Õ (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f: ldc2_w -6903230090580925300
      // 022: lload 2
      // 023: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: dup
      // 029: astore 0
      // 02a: aload 4
      // 02c: ifnull 040
      // 02f: ifnull 058
      // 032: goto 03f
      // 035: ldc2_w -6903978666056105429
      // 038: lload 2
      // 039: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: athrow
      // 03f: aload 0
      // 040: instanceof net/minecraft/class_408
      // 043: aload 4
      // 045: ifnull 068
      // 048: ifeq 067
      // 04b: goto 058
      // 04e: ldc2_w -6903978666056105429
      // 051: lload 2
      // 052: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: athrow
      // 058: bipush 0
      // 059: bipush 1
      // 05a: dup
      // 05b: pop2
      // 05c: ireturn
      // 05d: ldc2_w -6903978666056105429
      // 060: lload 2
      // 061: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: athrow
      // 067: iload 1
      // 068: aload 4
      // 06a: ifnull 109
      // 06d: ifeq 105
      // 070: goto 07d
      // 073: ldc2_w -6903978666056105429
      // 076: lload 2
      // 077: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: athrow
      // 07d: aload 0
      // 07e: ldc2_w -6902771814205641370
      // 081: lload 2
      // 082: invokedynamic À (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: ldc2_w -6899566495814525196
      // 08a: lload 2
      // 08b: invokedynamic À (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: astore 1
      // 091: aload 1
      // 092: ldc2_w -6903272649130279520
      // 095: lload 2
      // 096: invokedynamic À (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: ifeq 0d6
      // 09e: aload 1
      // 09f: ldc2_w -6903549748901633560
      // 0a2: lload 2
      // 0a3: invokedynamic À (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: checkcast net/minecraft/class_364
      // 0ab: dup
      // 0ac: astore 6
      // 0ae: instanceof net/minecraft/class_342
      // 0b1: aload 4
      // 0b3: ifnull 0c7
      // 0b6: ifeq 091
      // 0b9: aload 6
      // 0bb: checkcast net/minecraft/class_342
      // 0be: ldc2_w -6913700094955727828
      // 0c1: lload 2
      // 0c2: invokedynamic À (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: ifeq 091
      // 0ca: bipush 3
      // 0cb: bipush 2
      // 0cc: ishr
      // 0cd: bipush 1
      // 0ce: dup
      // 0cf: pop2
      // 0d0: aload 4
      // 0d2: ifnull 0b1
      // 0d5: ireturn
      // 0d6: ldc2_w -6901390709355544203
      // 0d9: lload 2
      // 0da: invokedynamic Õ (JJ)Z bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: aload 4
      // 0e1: ifnull 109
      // 0e4: ifeq 105
      // 0e7: goto 0f4
      // 0ea: ldc2_w -6903978666056105429
      // 0ed: lload 2
      // 0ee: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: athrow
      // 0f4: bipush 2
      // 0f5: bipush 5
      // 0f6: iand
      // 0f7: bipush 1
      // 0f8: dup
      // 0f9: pop2
      // 0fa: ireturn
      // 0fb: ldc2_w -6903978666056105429
      // 0fe: lload 2
      // 0ff: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: athrow
      // 105: aload 0
      // 106: instanceof net/minecraft/class_465
      // 109: aload 4
      // 10b: ifnull 14d
      // 10e: ifeq 149
      // 111: goto 11e
      // 114: ldc2_w -6903978666056105429
      // 117: lload 2
      // 118: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: athrow
      // 11e: aload 5
      // 120: ldc2_w -6913820955891128389
      // 123: lload 2
      // 124: invokedynamic Þ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: ldc2_w -6900327304317962254
      // 12c: lload 2
      // 12d: invokedynamic À (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: checkcast java/lang/Boolean
      // 135: ldc2_w -6899622221501873170
      // 138: lload 2
      // 139: invokedynamic À (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: ireturn
      // 13f: ldc2_w -6903978666056105429
      // 142: lload 2
      // 143: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: athrow
      // 149: aload 0
      // 14a: instanceof org/rusherhack/client/impl/C_A5A566
      // 14d: aload 4
      // 14f: ifnull 191
      // 152: ifeq 18d
      // 155: goto 162
      // 158: ldc2_w -6903978666056105429
      // 15b: lload 2
      // 15c: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: athrow
      // 162: aload 5
      // 164: ldc2_w -6900662492728383819
      // 167: lload 2
      // 168: invokedynamic Þ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: ldc2_w -6900327304317962254
      // 170: lload 2
      // 171: invokedynamic À (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: checkcast java/lang/Boolean
      // 179: ldc2_w -6899622221501873170
      // 17c: lload 2
      // 17d: invokedynamic À (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: ireturn
      // 183: ldc2_w -6903978666056105429
      // 186: lload 2
      // 187: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: athrow
      // 18d: aload 0
      // 18e: instanceof org/rusherhack/client/impl/C_ECFE96
      // 191: aload 4
      // 193: ifnull 1d5
      // 196: ifeq 1d1
      // 199: goto 1a6
      // 19c: ldc2_w -6903978666056105429
      // 19f: lload 2
      // 1a0: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: athrow
      // 1a6: aload 5
      // 1a8: ldc2_w -6900579388382948754
      // 1ab: lload 2
      // 1ac: invokedynamic Þ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: ldc2_w -6900327304317962254
      // 1b4: lload 2
      // 1b5: invokedynamic À (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: checkcast java/lang/Boolean
      // 1bd: ldc2_w -6899622221501873170
      // 1c0: lload 2
      // 1c1: invokedynamic À (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c6: ireturn
      // 1c7: ldc2_w -6903978666056105429
      // 1ca: lload 2
      // 1cb: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: athrow
      // 1d1: aload 0
      // 1d2: instanceof org/rusherhack/client/impl/C_0DF0B1
      // 1d5: aload 4
      // 1d7: ifnull 219
      // 1da: ifeq 215
      // 1dd: goto 1ea
      // 1e0: ldc2_w -6903978666056105429
      // 1e3: lload 2
      // 1e4: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: athrow
      // 1ea: aload 5
      // 1ec: ldc2_w -6914770964247150111
      // 1ef: lload 2
      // 1f0: invokedynamic Þ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f5: ldc2_w -6900327304317962254
      // 1f8: lload 2
      // 1f9: invokedynamic À (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: checkcast java/lang/Boolean
      // 201: ldc2_w -6899622221501873170
      // 204: lload 2
      // 205: invokedynamic À (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: ireturn
      // 20b: ldc2_w -6903978666056105429
      // 20e: lload 2
      // 20f: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: athrow
      // 215: aload 0
      // 216: instanceof net/minecraft/class_433
      // 219: aload 4
      // 21b: ifnull 279
      // 21e: ifeq 259
      // 221: goto 22e
      // 224: ldc2_w -6903978666056105429
      // 227: lload 2
      // 228: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d: athrow
      // 22e: aload 5
      // 230: ldc2_w -6903493766092044683
      // 233: lload 2
      // 234: invokedynamic Þ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: ldc2_w -6900327304317962254
      // 23c: lload 2
      // 23d: invokedynamic À (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 242: checkcast java/lang/Boolean
      // 245: ldc2_w -6899622221501873170
      // 248: lload 2
      // 249: invokedynamic À (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24e: ireturn
      // 24f: ldc2_w -6903978666056105429
      // 252: lload 2
      // 253: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: athrow
      // 259: aload 5
      // 25b: ldc2_w -6901315493868078381
      // 25e: lload 2
      // 25f: invokedynamic Þ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: ldc2_w -6900327304317962254
      // 267: lload 2
      // 268: invokedynamic À (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: checkcast java/lang/Boolean
      // 270: ldc2_w -6899622221501873170
      // 273: lload 2
      // 274: invokedynamic À (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 279: ireturn
   }

   @Subscribe
   private void ϗ(EventPacket$Receive param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_E99F29.a J
      // 003: ldc2_w 16058941857718
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -2720769870831430478
      // 00b: lload 2
      // 00c: invokedynamic k (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: astore 6
      // 016: aload 6
      // 018: ldc2_w -2720904892103953099
      // 01b: lload 2
      // 01c: invokedynamic Þ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: ldc2_w -2733858065446302272
      // 024: lload 2
      // 025: invokedynamic À (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: ldc2_w -2736102493737453574
      // 02d: lload 2
      // 02e: invokedynamic Õ (JJ)Lorg/rusherhack/client/impl/Enum_31EB40; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: if_acmpne 10b
      // 036: aload 1
      // 037: ldc2_w -2734746599415781840
      // 03a: lload 2
      // 03b: invokedynamic À (Ljava/lang/Object;JJ)Lnet/minecraft/class_2596; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: dup
      // 041: astore 0
      // 042: aload 4
      // 044: ifnull 068
      // 047: instanceof net/minecraft/class_2645
      // 04a: ifeq 10b
      // 04d: goto 05a
      // 050: ldc2_w -2737522777034082279
      // 053: lload 2
      // 054: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: athrow
      // 05a: aload 0
      // 05b: goto 068
      // 05e: ldc2_w -2737522777034082279
      // 061: lload 2
      // 062: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: athrow
      // 068: checkcast net/minecraft/class_2645
      // 06b: astore 5
      // 06d: ldc2_w -2721551321472074865
      // 070: lload 2
      // 071: invokedynamic Õ (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: ldc2_w -2737365742852784168
      // 079: lload 2
      // 07a: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: ldc2_w -2720964213388658785
      // 082: lload 2
      // 083: invokedynamic À (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: aload 4
      // 08a: ifnull 0b5
      // 08d: ifne 10b
      // 090: goto 09d
      // 093: ldc2_w -2737522777034082279
      // 096: lload 2
      // 097: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: aload 5
      // 09f: ldc2_w -2734699620867827434
      // 0a2: lload 2
      // 0a3: invokedynamic À (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: goto 0b5
      // 0ab: ldc2_w -2737522777034082279
      // 0ae: lload 2
      // 0af: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: athrow
      // 0b5: ifne 10b
      // 0b8: aload 1
      // 0b9: bipush 3
      // 0ba: bipush 1
      // 0bb: ishr
      // 0bc: dup
      // 0bd: dup
      // 0be: pop2
      // 0bf: ldc2_w -2735196360775500271
      // 0c2: lload 2
      // 0c3: invokedynamic À (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: ldc2_w -2721551321472074865
      // 0cb: lload 2
      // 0cc: invokedynamic Õ (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: ldc2_w -2737365742852784168
      // 0d4: lload 2
      // 0d5: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: ldc2_w -2733239320868491891
      // 0dd: lload 2
      // 0de: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: ldc2_w -2721551321472074865
      // 0e6: lload 2
      // 0e7: invokedynamic Õ (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: ldc2_w -2737365742852784168
      // 0ef: lload 2
      // 0f0: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: ldc2_w -2722289700527433904
      // 0f8: lload 2
      // 0f9: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: goto 10b
      // 101: ldc2_w -2737522777034082279
      // 104: lload 2
      // 105: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: athrow
      // 10b: return
   }

   public void ɞ(CallbackInfoReturnable<Boolean> var1) {
      long var2 = a ^ 114640980991067L;
      CallbackInfoReturnable var5 = var1;
      Module_E99F29 var6 = this;

      try {
         if (e<"À">((Boolean)e<"À">(e<"Þ">(var6, 6478492741688913575L, var2), 6476743930452381229L, var2), 6476324214927768113L, var2)) {
            int var10002 = 3 >> 2;
            boolean var10004 = true;
            e<"À">(var5, e<"k">((boolean)var10002, 6477807104203574087L, var2), 6479438104359948027L, var2);
            e<"À">(var5, 6476868065218930544L, var2);
         }
      } catch (class_151 var4) {
         throw e<"k">(var4, 6480463608477334516L, var2);
      }
   }

   @Subscribe(
      stage = Stage.PRE
   )
   private void Þ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_E99F29.a J
      // 003: ldc2_w 115268558199703
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -7053617253837664109
      // 00b: lload 2
      // 00c: invokedynamic k (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: bipush 2
      // 019: bipush 3
      // 01a: ixor
      // 01b: dup
      // 01c: dup
      // 01d: pop2
      // 01e: ldc2_w -7053900008645557438
      // 021: lload 2
      // 022: invokedynamic À (Ljava/lang/Object;ZJJ)Z bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: ifeq 0ca
      // 02a: ldc2_w -7051298362039173792
      // 02d: lload 2
      // 02e: invokedynamic Õ (JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: ldc2_w -7049038398912798489
      // 036: lload 2
      // 037: invokedynamic À (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: dup
      // 03d: astore 0
      // 03e: ldc2_w -7052146469447121997
      // 041: lload 2
      // 042: invokedynamic À (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: ifeq 187
      // 04a: aload 0
      // 04b: ldc2_w -7051878165013848069
      // 04e: lload 2
      // 04f: invokedynamic À (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: checkcast net/minecraft/class_304
      // 057: dup
      // 058: astore 5
      // 05a: aload 4
      // 05c: ifnull 088
      // 05f: ldc2_w -7054136785012527308
      // 062: lload 2
      // 063: invokedynamic À (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: ifeq 086
      // 06b: goto 078
      // 06e: ldc2_w -7051726875300266952
      // 071: lload 2
      // 072: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: athrow
      // 078: aload 0
      // 079: goto 03e
      // 07c: ldc2_w -7051726875300266952
      // 07f: lload 2
      // 080: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: athrow
      // 086: aload 5
      // 088: checkcast org/rusherhack/client/api/accessors/client/IMixinKeyMapping
      // 08b: ldc2_w -7048186145862589472
      // 08e: lload 2
      // 08f: invokedynamic À (Ljava/lang/Object;JJ)Lnet/minecraft/class_3675$class_306; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: astore 6
      // 096: aload 0
      // 097: ldc2_w -7054188207866888274
      // 09a: lload 2
      // 09b: invokedynamic Õ (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: ldc2_w -7050874013089669736
      // 0a3: lload 2
      // 0a4: invokedynamic À (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: aload 6
      // 0ab: dup_x1
      // 0ac: ldc2_w -7051121994918475060
      // 0af: lload 2
      // 0b0: invokedynamic À (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: ldc2_w -7053974144281649165
      // 0b8: lload 2
      // 0b9: invokedynamic k (Ljava/lang/Object;IJJ)Z bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: ldc2_w -7052428088837303467
      // 0c1: lload 2
      // 0c2: invokedynamic k (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: goto 03e
      // 0ca: ldc2_w -7051298362039173792
      // 0cd: lload 2
      // 0ce: invokedynamic Õ (JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: ldc2_w -7049038398912798489
      // 0d6: lload 2
      // 0d7: invokedynamic À (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: astore 0
      // 0dd: aload 0
      // 0de: ldc2_w -7052146469447121997
      // 0e1: lload 2
      // 0e2: invokedynamic À (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: ifeq 187
      // 0ea: aload 0
      // 0eb: ldc2_w -7051878165013848069
      // 0ee: lload 2
      // 0ef: invokedynamic À (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: checkcast net/minecraft/class_304
      // 0f7: dup
      // 0f8: astore 5
      // 0fa: aload 4
      // 0fc: ifnull 128
      // 0ff: ldc2_w -7054136785012527308
      // 102: lload 2
      // 103: invokedynamic À (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: ifeq 126
      // 10b: goto 118
      // 10e: ldc2_w -7051726875300266952
      // 111: lload 2
      // 112: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: aload 0
      // 119: goto 0de
      // 11c: ldc2_w -7051726875300266952
      // 11f: lload 2
      // 120: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: athrow
      // 126: aload 5
      // 128: checkcast org/rusherhack/client/api/accessors/client/IMixinKeyMapping
      // 12b: ldc2_w -7048186145862589472
      // 12e: lload 2
      // 12f: invokedynamic À (Ljava/lang/Object;JJ)Lnet/minecraft/class_3675$class_306; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: astore 6
      // 136: aload 4
      // 138: ifnull 182
      // 13b: ldc2_w -7054188207866888274
      // 13e: lload 2
      // 13f: invokedynamic Õ (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: ldc2_w -7050874013089669736
      // 147: lload 2
      // 148: invokedynamic À (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: aload 6
      // 14f: ldc2_w -7051121994918475060
      // 152: lload 2
      // 153: invokedynamic À (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: ldc2_w -7053974144281649165
      // 15b: lload 2
      // 15c: invokedynamic k (Ljava/lang/Object;IJJ)Z bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: ifne 0dd
      // 164: goto 171
      // 167: ldc2_w -7051726875300266952
      // 16a: lload 2
      // 16b: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: athrow
      // 171: aload 6
      // 173: bipush 3
      // 174: bipush 3
      // 175: ixor
      // 176: bipush 1
      // 177: dup
      // 178: pop2
      // 179: ldc2_w -7052428088837303467
      // 17c: lload 2
      // 17d: invokedynamic k (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_E99F29.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: aload 4
      // 184: ifnonnull 0dd
      // 187: return
   }

   @Subscribe
   private void М(C_FE5CEA var1) {
      long var2 = a ^ 66719457269351L;
      e<"À">(this, 6041281083442154447L, var2);
   }

   static {
      long var20 = a ^ 135283844540427L;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var20 << var12 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[13];
      int var16 = 0;
      String var15 = "\u0012,o\u008dBh¼oü'nBw=×õ ý·mðF\u0014\u001a\u008c\u000e\u001buóv\u0007ïÐ\u0011Aª_wZ\u001a\u0089Ûsµu,\u001fu~ éÀ\u009bØö==.°Q\u0098x\rÙ9aò\u0087\u009e}'ª\u0085ßâ\u008c\u0082Ë\u0001\u0087V»P×\u001eÐ\u0004µ\u001bÎ*\u0095²Ï\u007fyU\u0091\u0016üVÔÒÉrñ*\u0013åHå\u000b\u00826ß\u001d5fûr\u0088ó\u008drB]\u009e\u0093èÐ^\u0081Û1\u001f\u000e\u0099[\u0016Ig:K\u0085õúÎJeæ\u0003'×(\u0019U\u0018>\u0006\u0094átD\u0010JìqOg¤\u0088 \u00adL\u0011;ëÜl½\u0018E\u001e-\u008f\u0001\rLÌó\u008bû\u0099\u001e\u0090\nMÈ\u0007?úI\u0093kU\u00104½\u001b\u0006ðiÖ3¶'[ðöa\b¼\u0010ïÖ\u0086±\u0010\u0096|Õ¦û6]ÂÕÇ\r \u0097¥\u008f\u000bÓ\n¹»oËÚÃ\u0080ïá7VÝ\u001be-,Û{L\tyÓ·#À| \u009eaÂ}\t\u001a#Ûî±#\u0098\u0096\u009a_Ý|nãÏ¹tð=\u0007XëÔ¡z2¸\u0010\u0089¬åÙÛ6M\u0095\u0018÷\u0000Ùõßs\u0004";
      int var17 = "\u0012,o\u008dBh¼oü'nBw=×õ ý·mðF\u0014\u001a\u008c\u000e\u001buóv\u0007ïÐ\u0011Aª_wZ\u001a\u0089Ûsµu,\u001fu~ éÀ\u009bØö==.°Q\u0098x\rÙ9aò\u0087\u009e}'ª\u0085ßâ\u008c\u0082Ë\u0001\u0087V»P×\u001eÐ\u0004µ\u001bÎ*\u0095²Ï\u007fyU\u0091\u0016üVÔÒÉrñ*\u0013åHå\u000b\u00826ß\u001d5fûr\u0088ó\u008drB]\u009e\u0093èÐ^\u0081Û1\u001f\u000e\u0099[\u0016Ig:K\u0085õúÎJeæ\u0003'×(\u0019U\u0018>\u0006\u0094átD\u0010JìqOg¤\u0088 \u00adL\u0011;ëÜl½\u0018E\u001e-\u008f\u0001\rLÌó\u008bû\u0099\u001e\u0090\nMÈ\u0007?úI\u0093kU\u00104½\u001b\u0006ðiÖ3¶'[ðöa\b¼\u0010ïÖ\u0086±\u0010\u0096|Õ¦û6]ÂÕÇ\r \u0097¥\u008f\u000bÓ\n¹»oËÚÃ\u0080ïá7VÝ\u001be-,Û{L\tyÓ·#À| \u009eaÂ}\t\u001a#Ûî±#\u0098\u0096\u009a_Ý|nãÏ¹tð=\u0007XëÔ¡z2¸\u0010\u0089¬åÙÛ6M\u0095\u0018÷\u0000Ùõßs\u0004"
         .length();
      char var14 = 16;
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var15.substring(++var24, var24 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var36;
                  if ((var24 += var14) >= var17) {
                     b = var18;
                     c = new String[13];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[5];
                     int var3 = 0;
                     String var4 = "¥\u0016ï\u00952ô³õ+©\u0001õò\u0016@ðçO§R\"x\u000bI";
                     int var5 = "¥\u0016ï\u00952ô³õ+©\u0001õò\u0016@ðçO§R\"x\u000bI".length();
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
                                    g = new Integer[5];
                                    ƪ = e<"k">(
                                       e<"Þ">(e<"Þ">(e<"Õ">(-1331254666271372238L, var20), -1332582607928974186L, var20), -1332221019074229385L, var20),
                                       e<"Þ">(e<"Þ">(e<"Õ">(-1331254666271372238L, var20), -1332582607928974186L, var20), -1316047701691741296L, var20),
                                       e<"Þ">(e<"Þ">(e<"Õ">(-1331254666271372238L, var20), -1332582607928974186L, var20), -1332109370084773273L, var20),
                                       e<"Þ">(e<"Þ">(e<"Õ">(-1331254666271372238L, var20), -1332582607928974186L, var20), -1315795780366788672L, var20),
                                       e<"Þ">(e<"Þ">(e<"Õ">(-1331254666271372238L, var20), -1332582607928974186L, var20), -1317967879429351033L, var20),
                                       e<"Þ">(e<"Þ">(e<"Õ">(-1331254666271372238L, var20), -1332582607928974186L, var20), -1319479524794546063L, var20),
                                       -1332416945562853136L,
                                       var20
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "´Ù\u0014CêR·¯·/°\u0097\u0096\u009d¨§";
                                 var5 = "´Ù\u0014CêR·¯·/°\u0097\u0096\u009d¨§".length();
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

                  var14 = var15.charAt(var24);
                  break;
               default:
                  var18[var16++] = var36;
                  if ((var24 += var14) < var17) {
                     var14 = var15.charAt(var24);
                     continue label54;
                  }

                  var15 = "ø\u0004o?rVJÀC_\u008d$y\u0003¼Á\u0010tùë\u0083Èm!«Ã|Þ½\u0000ïo8";
                  var17 = "ø\u0004o?rVJÀC_\u008d$y\u0003¼Á\u0010tùë\u0083Èm!«Ã|Þ½\u0000ïo8".length();
                  var14 = 16;
                  var24 = -1;
            }

            var25 = var15.substring(++var24, var24 + var14);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 1780;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_E99F29", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_E99F29" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22207;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_E99F29", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_E99F29" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 53;
               case 1 -> 11;
               case 2 -> 27;
               case 3 -> 19;
               case 4 -> 54;
               case 5 -> 38;
               case 6 -> 5;
               case 7 -> 23;
               case 8 -> 24;
               case 9 -> 43;
               case 10 -> 39;
               case 11 -> 42;
               case 12 -> 6;
               case 13 -> 33;
               case 14 -> 62;
               case 15 -> 22;
               case 16 -> 15;
               case 17 -> 7;
               case 18 -> 31;
               case 19 -> 32;
               case 20 -> 48;
               case 21 -> 59;
               case 22 -> 36;
               case 23 -> 8;
               case 24 -> 55;
               case 25 -> 13;
               case 26 -> 14;
               case 27 -> 3;
               case 28 -> 25;
               case 29 -> 35;
               case 30 -> 12;
               case 31 -> 47;
               case 32 -> 50;
               case 33 -> 16;
               case 34 -> 4;
               case 35 -> 29;
               case 36 -> 61;
               case 37 -> 28;
               case 38 -> 17;
               case 39 -> 44;
               case 40 -> 63;
               case 41 -> 45;
               case 42 -> 20;
               case 43 -> 10;
               case 44 -> 51;
               case 45 -> 56;
               case 46 -> 30;
               case 47 -> 60;
               case 48 -> 9;
               case 49 -> 34;
               case 50 -> 41;
               case 51 -> 40;
               case 52 -> 37;
               case 53 -> 18;
               case 54 -> 1;
               case 55 -> 58;
               case 56 -> 21;
               case 57 -> 26;
               case 58 -> 46;
               case 59 -> 52;
               case 60 -> 49;
               case 61 -> 57;
               case 62 -> 2;
               default -> 0;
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
      j[0] = "=R0Opv!H2\u0013jb1Ky\u0002nj7N#Okn\"LyҸ";
      j[1] = "\n\u0013<SKn\u0016\t>\u000fQz\u0006\nu\u001eVi\u0000O(\u0018Mo\f\u000f<S{t\n\r>\u001cWH\u0000\u0015/\u0014W|";
      j[2] = "#LZ7h\n#LMkd\u00059\u0007Mud\u0010>v\u001f,4";
      j[3] = "\u0017\"*zC\u0014\u000b8(&Y\u0000\u001b;c7^\u0013\u001d~>1E\u0015\u0011>*zb\u0004\f$$:V";
      j[4] = "H4\u0017KyRC;\u0006\u0004\u0018\\H0\u0002^";
      j[5] = "=}\u001bT'3=a\u001b\u001f$,%j\u000e\u001f0m3|\u0011T9**f\u0012T=-8j\u001f\u000e=,<!\u001f\u001b8/0n\u001f\u0011z\u00003c\u0010\u00185 9F\u0012\u001c;\u00117{\t\b:\"0c\u0019";
      j[6] = void.class;
      k[6] = "java/lang/Void";
      j[7] = "~zE0C.uuT\u007f/-{wV0\u0003";
      j[8] = boolean.class;
      k[8] = "java/lang/Boolean";
      j[9] = "IV9Y<QW^#\u0016CQFB*";
      j[10] = "pOXkAwlUZ7[c|V\u0011&_kzSKkZooQ\u0011έ";
      j[11] = "\u001e8WO;/\u001e8@\u00137 \u0004s@\r75\u0003\u0002\u0011Top";
      j[12] = "wV4^(2wV#\u0002$=m\u001d#\u001c$(jlwDs";
      j[13] = "RQ\n\u0012\u0013dRQ\u001dN\u001fkH\u001a\u001dP\u001f~OkO\u000bN>";
      j[14] = "\u001chka@\r\u001ch|=L\u0002\u0006#|#L\u0017\u0001R,~\u001d";
      j[15] = ".\u00147[\u0015\u001f.\u0014 \u0007\u0019\u00104_ \u0019\u0019\u00053.qCLC";
      j[16] = int.class;
      k[16] = "java/lang/Integer";
      j[17] = "E<\u0019\u007fv\u0017Y&\u001b#l\u0003I%P2h\u000bO \n\u007fe\u0012C`\u001b'a\f^=P?a\u0016]!\f:*'\\+\u0010%T\u0003I%\u001b%";
      j[18] = "Sf\u0002W64O|\u0000\u000b, _\u007fK\u001a+3Y:\u0016\u001c05Uz\u0002W\u0001/Iy6\u001c05Uz\u0002";
      j[19] = "G5%{J\u0002[/''P\u0016K,l6T\u001eM)6{Q\u001aX+lĥ";
      j[20] = "\u0018viZC/1Ou@As+[eC\nb,Hc\u0006Wd7NoFC/\u0010_r\\Mo$\u0001";
      j[21] = "`o0:B\"|u2fX6lvyw\\>js#:Y:\u007fqyȹ";
      j[22] = "\n\u0012>\bOQ\u0016\b<TUE\u0006\u000bwERV\u0000N<PXJ\u0011N-_MAK%/CSP&\u00017EXH\t\u0001;JX";
      j[23] = "_]?\u0002McCG=^WwSDvOS\u007fUA,\u0002^fY\u0001\u001f@PtQC+";
      j[24] = "Nz\u0011\u001d`5Nz\u0006Al:T1\u0006_l/S@T\u00058k";
      j[25] = "Jr+H~hJr<\u0014rgP9<\nrrWHlV'";
      j[26] = "cVCj]ecVT6Qjy\u001dT(Q\u007f~l\u0004r\u00079)P[%C\u007fR\u0000\u0007r";
      j[27] = "W8K`@%I0Q/\"9N-";
      j[28] = "v)\u0001\\.%j3\u0003\u000041z0H\u001109|5\u0012\\= pu\u0007\u0011?5j(\t\u0000/~z7\u000f\u00172$7\u0012+\u001b$9w\u0010\u0003\u000b\u00111i+\u000f\u001c;";
      j[29] = "^.V`N\u0012@&L/)\u0013Q=Au\u000f\u0015";
      j[30] = "aidE\u0001Iais\u0019\rF{\"s\u0007\rS|S#][\u0015";
      j[31] = "&\u0011-\u0007o\u0000&\u0011:[c\u000f<Z:Ec\u001a;+h\u00196X";
      j[32] = "E.S\u000fB|N!B@*|@.Q";
      j[33] = float.class;
      k[33] = "java/lang/Float";
      j[34] = ")av54w\u0000Xj/6+\u001aLz,}:\u001d_|i <\u0006Yp)4w!Hm3:7\u0015\u0016";
      j[35] = "KaYC[\u0011W{[\u001fA\u0005Gx\u0010\u000eF\u0016A=M\b]\u0010M}YCg\u0011H\u007fm\b]\u0010M}Y";
      j[36] = "c*\u0011~^.\u007f0\u0013\"D:o3X3@2i6\u0002~M+ev\u00105M/y*\u0013~A4h-\u001a5\u0002\u0016c<\u0003<I\u0018m,\u00137C)u";
      j[37] = "$8\u0006QNs/7\u0017\u001e3f=-\u0015]";
      j[38] = long.class;
      k[38] = "java/lang/Long";
      j[39] = ".0<F\u0005d2*>\u001a\u001fp\")u\u000b\u0018c$l(\r\u0003e(,<F9d, >\u001a$t562\u0006\u0010";
      j[40] = "\u001f\u001c+%R\u007f\u0003\u0006)yHk\u0013\u0005bhLc\u0015\u00008%Az\u0019@*nA~\u0005\u001c)%Me\u0014\u001b n\u000eG\u001f\n9gE";
      j[41] = "a$SY(RH\u001dOC*\u000eR\t_@a\u001fU\u001aY\u0005<\u0019N\u001cUE(Ri\rH_&\u0012]S";
      j[42] = "Z_\u001b\u001ck\u0003FE\u0019@q\u0017VFRQv\u0004P\u0003\u001f]t\u001bTC\u0018\u001cx\u0004RX\u0011Ww\u0002\u001b~\b@p\u0018Rn\u001dBm\u0003GH";
      j[43] = "\u0016\u007f\rteu\u001dp\u001c;\u0018m\u000ew\u0015r";
      j[44] = "1ge3z\b-}go`\u001c=~,~d\u0014;{v3a\u0010.y,š";
      j[45] = double.class;
      k[45] = "java/lang/Double";
      j[46] = "]\u00131S\u00018]\u0013&\u000f\r7GX&\u0011\r\"@)wEXi\u0017\u0015)\u001c\u001f\"lD}IU";
      j[47] = "E5YfX\fE5N:T\u0003_~N$T\u0016X\u000f\u001b{\u0001";
      j[48] = "F\u000b\u001fB\u0013#Z\u0011\u001d\u001e\t7J\u0012V\u000f\r?L\u0017\fB\u0000&@W\u000b\u0015\u0012\"L\u0014V%23[\u000f\u001d\u001e2\"H\r\u001d";
      j[49] = "Zb\u007fZ\"tZbh\u0006.{@)h\u0018.nGX9L~.";
      j[50] = "0/uW%L,5w\u000b?X<6<\u001a;P:3fW6I6s@\f$Q:/Z\u00184R\u001e\r[";
      j[51] = "Nx!;eKNx6giDT36yiQSBf$=";
      j[52] = byte.class;
      k[52] = "java/lang/Byte";
      j[53] = "a+.*:\fa+9v6\u0003{`9h6\u0016|\u0011k3n\\";
      j[54] = "#LvuI^#La)EQ9\u0007a7ED>v4c\u0012\u0005";
      j[55] = short.class;
      k[55] = "java/lang/Short";
      j[56] = "*\u0003\u0005\u0018AN*\u0003\u0012DMA0H\u0012ZMT79@\u0006\u0015\u0014|";
      j[57] = "~\b.lQ\f~\b90]\u0003dC9.]\u0016c2ku\rV";
      j[58] = "/OavxC/Ov*tL5\u0004v4tY2u$o&\u001f";
      j[59] = "\"!8W\u0011Z\"!/\u000b\u001dU8j/\u0015\u001d@?\u001b\u007fMD\n";
      j[60] = "n\re};\u0001r\u0017g!!\u0015b\u0014,0%\u001dd\u0011v} \u0019q\u0013,ɭ";
      j[61] = "\u0016@{\u0017G8\u0016@lKK7\f\u000blUK\"\u000bz<\r\u0018";
      j[62] = "Yh\u0001j\u000f\u0003Yh\u00166\u0003\fC#\u0016(\u0003\u0019DRAwU";
      j[63] = "E\\1\f~\u0016\u0007\u0007>_B\b\u0014S*_\u0015YH\u0007t3s\u000f\u000eD~X-\tLR";
      j[64] = "\u001bsPoaL\u0010&TTɿ'S.\u000f*(\u0018@ ]";
      j[65] = "CeYm\u007f\r\u0007wD>E[\u0015`x!/i\u0014p_=#]\u0002\fX2!\u0002G<Ga%Ty0CfzTG1C282";
      j[66] = "\u001d^\u0001-DQ\u0004\u0002@/-%\"c4W`&9=\u0001qU_\f\f\u0018-\u0014]";
      j[67] = "e\u001aT`!\u001c{\u0000\u001ffBIj\u001blm3&fZVj{\u001a=\u0018\u0016=B";
      j[68] = "\u001d\"\u0015_6\u0004Y0\b\f\fTJ71\u0007hFJKTPuA\u001a0\u0010\b~W'";
      j[69] = "\tt\u0003T.+C<\u0012OJ+[c\u0017[.@\u000eeF\t,~\u000fe\u0012KJ";
      j[70] = "\u001e\bg?om\u0001\n}&\u0013:\u0000Zc:Dm[\u00067k\u0013+^Wn**4\\Mw";
      j[71] = "Q~]CHW_vX\u001e3RG+B-\b\t\u001cs:C\u000bAL<KBVRL*:";
      j[72] = "tu`R\u000f\u0014}|j_f\u001dplq\b\n/&.(SVxwz`\u0003\u0001\tl`!\u0006f";
      j[73] = "t\u0007\u001aP:\u0010z\t\u0012\u001eA\u0018r\u0016 \u0006*\u0014r\u0016x_z\u0006a\u0012\u001d\u000eq\u0017zj";
      j[74] = "bPNo@\u0017 \u000bA<|\u0002?NQ7\u00100h\u000e\u0001jLgl\u000bA;\u0007\f1I\\*|";
      j[75] = "\u0005w\u0001?\t\u0019\u000b\u007f\u0004br\u001c\u0013\"\u001eQIGHwf?IN\u0004&\fk\u0000O\u000b+f";
      j[76] = "\u0005qHFrl\u000e$L}ā\u0007M,\u0017\u0003;8^\"E";
      j[77] = "t\fZ0\u001bMj\u000b\u00181 Ig\u001fB'w\u001e6L\u0019K@G=\u0014H-MF}\u0012";
      j[78] = "`?`w#a?x4h\u0012w:d;g{{\u0003j;w\u007f\u001dc:/aiv>x2p\u0012";
      j[79] = "D\u0011N6!\u0013I\u001fK;GCZMU.;E\\ L.;RCX]-7\u0019&";
      j[80] = "\u001fN2)\u000f\t\u001f\u00030e\u0002xH\u0012=?\u0004/\u001bOjjTx\u001fJ\"2\u000bEH\u001350\u0016";
      j[81] = "HW\u0018`\u001a\u0013W\u0006Z2}_4\u0017\u001a0M\u0002\u0004\u000b]>\u0007sH\u0016\u0006a\fCTQ\b+}";
      j[82] = "\u0013U}:c'VW{o3\u001cO\u0004g6=p}V%ie\u001c\u0013P =gz\u0013\u0010g'f\u001c";
      j[83] = "l*\u0004OOB2{\u0000O&\u0006ogvG@\u0016o\u007fYCJ}<\"ME]\u0016a`PT&Ab!\u0002H\u0018@bu@.";
      j[84] = "\u0000`lX\u0004YF k\f?\f\u0012li\u0006S>B*6Q\u0000iO+x\u001fG\f\u001e i\u0004?U\u001f*6\u0007\u0001T\u001f~ta";
      j[85] = "\\.f<I:\u0004* $[^Ǧ\u0010elG5\u001e{8.Z$";
      j[86] = "\u007fm4uF#t80NψH70k0\u000fw$>9";
      j[87] = "?g3)\u0019&}<<z%3by,qI\u00012;v*%h6u'mN5th6\u0016";
      j[88] = "\u0015!6\u0005kRW#?M[HP\r+\r'X+~w\u00050R@#5\u0018!)";
      j[89] = "\\\n<1U3\u001eQ3bi&\u0001\u0014#i\u0005\u0014VSx4PC\u0012\u0003r2\u0005(\u0012\u0013-ji";
      j[90] = "eLHE\u0018\u0005{K\nD#\u0001v_PRtV&\n\u000f>C\u000f,TZXN\u000elR";
      j[91] = "3]e/Nrl\u001a10\u007fpg\u0005'?8`\u000e_c\"\u0014ue\u0002!?\u0005\u000e3]e/Nrl\u001a10\u007f";
      j[92] = "~|(rLx>*1r=)uK+dL%tH7w\\.rr)b=v7c$vV+u~5\r";
      j[93] = "gcBxL4ikG%71q6]\u0016\fj*o%x\r=-\"K{J;/#%";
      j[94] = "\u001f\u0010m?};KYl0pQHJ9+p\u0006\u001b\u001bmp\"Q\u001f\u0010m?};KYl0p";
      j[95] = "\rN9;Kd\u0006\u001b=\u0000զ\u000fE\u0013f~\u00020V\u001d4";
      j[96] = "*g\u0010#7*qa\u0006{\"\u0012}=\u000fy5E,cS%Y+(.\\sap.8\u0004f";
      j[97] = "\u000b/mT+;Wj-\u0012h\u0007W}/\t0ke*nRf92rb\b&a\u0003\u007fl\r+\u0007";
      j[98] = "|k\u0017\u0016\u001a36#\u0006\r~#*f2\u0019\u0002%=|6\u001d\u001a%*\u001aSJ\u0007\"za\u0017\u0012\f4G&\bNA>y'\b\u001a\u0003X";
      j[99] = "\u000b\r\u007f0.\fI\u000fvx\u001e\u000fR\bc@%IL\u0016:;a\u0011G\u0000\u0007";
      j[100] = "\u0013z\u0004`@\t\u0012f\u0006p9t3\\/Ucs;\u0003\u0015cEH\u00078\u0014\u007fGX";
      j[101] = "A<w\u0013gENrp\u0006X\u001d\u001d?/\u00054/JyqRcx\u0014</Rh\u0002\u0002z*\u0018X";
      j[102] = "c/y'\u0010\u0013hz}\u001cʗxn~##NFo~wa(";
      j[103] = "\u0005N\u0016%N\u0010GL\u001fm~\u0002WCnn@\u0012A\u0012\u0015*\u0018\u0019W/Pl\u000e\u0000@D\r.\u0013\u0011;";
      j[104] = "8E\f\u000e}94\u001b^\t@%9E\u000b\f\u001e\"9_\u000fp&%`\u001e_\u001f1%,\u001ab";
      j[105] = "\u0007b94+P\\ yc\u0012\t\u000b# 9~;_c|b\u0012\u0006\f.,9c\u001d\u0016o)^";
      j[106] = ")icQ$I6kyHX\u001e7;gT\u000fIlg3\u0001X\u000fi6jDa\u0010k,s";
      j[107] = "\u000eN\u0017'\tXL\u0015\u0018t5MSP\b\u007fY\u007f\u0004\u0017S!\n(@GY$YC@W\u0006|5";
      j[108] = "=b\u0001XY,67\u0005cӚGu?^\u001d\u0010xf1\f";
      j[109] = "\u0017<\u0014+MU\u001ci\u0010\u0010ѯ>Ag\u001ab\u0018[HjMa";
      j[110] = "0_(\u0019B\b;\n,\"ՠc?\u000f0RJ\u0018}\r9\u001a";
      j[111] = "`a\rq\u0001)k4\tJƛB3a\f;_s>o\t6";
      j[112] = "\ra8\u000b\u000fa\u00064<0^\n\u0005)9RNg^6fI73E1:IZhZn!0";
      j[113] = "x{\u001c\u0012-': \u0013A\u00119)t\u0007AFjy&]-/n8r\u0018Fr,%c";
      j[114] = "V\u0018\u001c0\u0000\u0007YV\u001b%?T\u0006\n@-h\u0003X]\u0018A\u000fX\u0018X\u00181M\u0003\u0017\u000b";
      j[115] = ".i3\u001dw>l2<NK+sw,E'\u0019#;s\u0018K0u:pN 0ee(\"5%/7 I55poL\u001e+t!mr\u001f+ c\u000b";
      j[116] = "q\u0015Y]+\u001ep\t[MRBf\u0000DA;A\u001c\u0006OV>Bm\u001dU\u0017;%";
      j[117] = ";to*.\n0!k\u0011ҥas5}m,\u0013z{mv";
      j[118] = ",\u000e\u001f\u0001+w=\r\u0013JNi\"\u0017\u001fqu16\u001d^\n1i=\u000bc";
      j[119] = "\u0006SB@\u0002\\\r\u0006F{ŭ7N\u000e\u001d\u0005K\b]\u0000O";
      j[120] = "\u001e\u0006J4\t<\u0003NLke!\bXT \u00196\u001flX'\u0019:\u0003XN[\u001e5\u0001\u0007\u000bk\u0001f\u0005Q5g\u0005aZQ\u000bf\u00055\u00187";
      j[121] = "$\n`xU7:\r\"yn37\u0019xo9dfH-\u0003\u000e=m\u0012re\u0003<-\u0014";
      j[122] = "2*\\3b\u0010#)Px\u0007\b88f.w\u0014Q}\u00193l\u0013: [.}h";
      j[123] = "\u001f0)agR\u0010~.tX\u0001O\"u|\u000fV\u0011r,\u0010aP\u0010rm,=\u0015P4.";
      j[124] = "\u001eP8=\u00049\u0015\u0005<\u0006ϙR\u001eP8=\u00049\u0015\u0005<";
      j[125] = "{EFJvNeB\u0004KMJhV^]\u001a\u001d9\u000b\u00031-D2]TW Er[";
      j[126] = "=Y\u0019J\bP0XYLfS0EBK\nad\u0005\u001b\u0012fW`@H\u0015Z\f\"\u0000\u001f,X\u000f-RYG\u0005M0C\"\u0010\u0006\fb_\u001c\u0011\u0006X 9";
      j[127] = " 8\u0006N\u00000,fTI=<,;\u0015]z,E9\u0006\r\u0001\u007f*.\u0006A\u0005B 8\u0006N\u00000,fTI=";
      j[128] = "O\u0004\u001cxt,Q\u0003^yO(\\\u0017\u0004o\u0018\u007f\rK\\\u0003/&\u0006\u001c\u000ee\"'F\u001a";
      j[129] = "7$R97k)#\u00108\fo$7J.[8tc\u0015Bla~<@$a`>:";
      j[130] = "$\u000fW3\u001dx6\f\u0012n'p!\bQ=Ag\u0000\u0013N=bz8\u0016J+'b,\u0000WjUkb\u0010LP";
      j[131] = "`!\u001cTA\u0018kt\u0018ořs+!\u0019QAK,}\u0013T";
      j[132] = "\u001a\u0003J[Y\u0012\u0011VN`ɳyR^\u0015\u001e\u0010FAPG";
      j[133] = "8\u0017P \u0005\u001d5\u0019U-cK4&\no\u001aVg]N7\u0011@Z\u001d\u000f(\u0019\u0011!YW#\u000f,a\u0018H+^W%@C=c\u0017d_Kl\u0018S<T]QX\u0012#\\\f*\u001cJ(J1j]U \u001bJ.\u0005^6&S`\u0002]<\u0017^n\u0007PZ";
      j[134] = "zQ@*N2}\u0011O&BI&\u0002L$F%\u0014U\r\u007f\u001eqCQ\t4J2(\fK)[I";
      j[135] = "F\u00021\u0001g\u0005FBv\u001bfc\u001aVv\n=\u000f(\u00003WeX\u007f\u00023\u00183\u0000BUj\u000f1\u001d\u007f\u00053\u001a1\u0018\u0014Xq\u0007 c";
      j[136] = "B\u0007S_'\u0007\u0000\\\\\f\u001b\u0019\u0013\bH\fLLCY\u0010`d\u0007\u0017\\\u0017P\"G\u0010\b";
      j[137] = "zh\u0007yr\u001783\b*N\u0002'v\u0018!\"0p1C\u007f~g4aIz\"\f4q\u0016\"N";
      j[138] = "v\u000f4p5\u0010yA3e\nC&\u001dhm]\u0014yA4\u0001xS;\u000b7kfTy\n";
      j[139] = "\u0005LO\u0018-yW\u001c\u0014\n_ө:\u0010\u0012\n!k_A\u0019\u001b:\u0013\u0006@\u0013D9-\u0007@G\u0006_";
      j[140] = "tj\u0013mvp\u007f?\u0017VȘ\u001b.9\u0013o2#7&\ng";
      j[141] = ";c\u0006\u001b\f&y8\tH03f}\u0019C\\\u000110D\u001c\fV58\tOK=hz\u0014^0";
      j[142] = "E\u007fz[@\rG}'Dx¼)~x[HI\u0019a+_\u001ew";
      j[143] = "E\nzh\u0000L\u001b\f8~0B\u0019\u001fau\\pK]8+0M\u001e\u0012muAV\u0004Sh\u0012\t\u001b\u0012\u000f8)L\u0019\u0014Zh\u0012";
      j[144] = "Jv\u0007\u000e\u0004TJdCOdXC`\u001b\u0013\bj\u0017!JD[=Jc\u001bDTG\\%\u001e\u000edWDm\u0017\u0013\u0015L^,\u0012tZ\u0004^w\u0000\u001f\u0007FCf{";
      j[145] = "th\u0004lc\u007f\u007f=\u0000Wԕ\u00144i\u0003n z:a\u00063[*|)\u000f,0w>4\u001eW";
      j[146] = "UbEnK]^7AUΘ6ZjU>\b]\u0007(H/s\b]#N.\u0018U\u001f>_U";
      j[147] = "KbR2DM\tzF.\"ċ6`A7\u0012S\u0006|\u00069X\"Ja]fS\u0012V&S,\"";
      j[148] = "\u001f1\u007f]^p\u00119z\u0000%u\td`3\u001e.R?\u0018]\u001elPo \u0006\u0018z\bz\u0018";
      j[149] = "9agWTg8j1\r3d<\u0010;I\u000bph-4\u0007\fe";
      j[150] = "S\u0003\u001d{8i^\u0002]}Vj^\u001fFz:X\n_\u001f V1\n\u0013Mf=lH\u000e\\\u001d";
      j[151] = "6\u0001TF:w=TP}ǅ\u001c~\\\u000b\u0003s#mRY";
      j[152] = "YW|\u0005<[\u0007Q>\u0013\fU\u0005Bg\u0018`gW\u00036B\f_\u0012O8\u001ej_\u0003\u0002y\u007f0PR\u0001aA1P\u0006C\u0007";
      j[153] = "\f\u0010o05!\u0004\u0006dwG5\u0010\nYd=$\u0010\fYu.&\u0010vrf %\fF209%}";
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
               var12 = D(323703121723753L, 0L);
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
               var23 = D(323703121723753L, 0L);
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
               var23 = D(323703121723753L, 0L);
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
         if (var8 != 222 && var8 != 'K' && var8 != 213 && var8 != 163) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 192) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'k') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 222) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'K') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 213) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_E99F29" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
