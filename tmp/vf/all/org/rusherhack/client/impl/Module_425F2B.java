package org.rusherhack.client.impl;

import io.netty.channel.Channel;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.RejectedExecutionException;
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2535;
import net.minecraft.class_2547;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_2987;
import net.minecraft.class_5250;
import net.minecraft.class_9145;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.client.IMixinConnection;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_425F2B extends ToggleableModule {
   public final List<class_9145<?>> Ё;
   private final EnumSetting<Enum_8B75B4> ɲ;
   private final EnumSetting<Enum_771C08> í;
   private final NumberSetting<Integer> ȃ;
   public static Module_425F2B ά;
   private boolean Ƹ;
   private final Map<class_2596<?>, Long> ҩ;
   private final Map<class_2596<?>, Long> Ϩ;
   private static final long a = C_D10D50.a(-783151568196302018L, 7160423914673756601L, MethodHandles.lookup().lookupClass()).a(72204426168308L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[123];
   private static final String[] k = new String[123];

   @Subscribe(
      priority = -1010,
      ignoreCancelled = true
   )
   private void Σ(EventPacket$Send param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_425F2B.a J
      // 003: ldc2_w 74251696364312
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 5458857489521201785
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w 5459922688129285433
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_425F2B.ɲ Lorg/rusherhack/core/setting/EnumSetting;
      // 021: ldc2_w 5465281618803506803
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast org/rusherhack/client/impl/Enum_8B75B4
      // 02d: ldc2_w 5461384316980963182
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: getstatic org/rusherhack/client/impl/Enum_8B75B4.OUT Lorg/rusherhack/client/impl/Enum_8B75B4;
      // 036: ldc2_w 5459254807953577308
      // 039: lload 2
      // 03a: pop2
      // 03b: pop2
      // 03c: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 03f: iload 4
      // 041: ifne 08f
      // 044: ifne 093
      // 047: goto 057
      // 04a: ldc2_w 5460501721631977264
      // 04d: lload 2
      // 04e: pop2
      // 04f: pop2
      // 050: checkcast java/util/ConcurrentModificationException
      // 053: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 056: athrow
      // 057: aload 1
      // 058: ldc2_w 5461793098636503371
      // 05b: lload 2
      // 05c: pop2
      // 05d: pop2
      // 05e: getfield org/rusherhack/client/impl/Module_425F2B.í Lorg/rusherhack/core/setting/EnumSetting;
      // 061: ldc2_w 5465281618803506803
      // 064: lload 2
      // 065: pop2
      // 066: pop2
      // 067: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 06a: checkcast org/rusherhack/client/impl/Enum_771C08
      // 06d: ldc2_w 5465357956960090061
      // 070: lload 2
      // 071: pop2
      // 072: pop2
      // 073: getstatic org/rusherhack/client/impl/Enum_771C08.DELAY Lorg/rusherhack/client/impl/Enum_771C08;
      // 076: ldc2_w 5460226125991381447
      // 079: lload 2
      // 07a: pop2
      // 07b: pop2
      // 07c: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 07f: goto 08f
      // 082: ldc2_w 5460501721631977264
      // 085: lload 2
      // 086: pop2
      // 087: pop2
      // 088: checkcast java/util/ConcurrentModificationException
      // 08b: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 08e: athrow
      // 08f: ifeq 093
      // 092: return
      // 093: ldc2_w 5461620825507895279
      // 096: lload 2
      // 097: pop2
      // 098: pop2
      // 099: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 09c: iload 4
      // 09e: ifne 0d6
      // 0a1: ldc2_w 5460362433698152159
      // 0a4: lload 2
      // 0a5: pop2
      // 0a6: pop2
      // 0a7: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 0aa: ifnull 1c6
      // 0ad: goto 0bd
      // 0b0: ldc2_w 5460501721631977264
      // 0b3: lload 2
      // 0b4: pop2
      // 0b5: pop2
      // 0b6: checkcast java/util/ConcurrentModificationException
      // 0b9: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 0bc: athrow
      // 0bd: ldc2_w 5461620825507895279
      // 0c0: lload 2
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0c6: goto 0d6
      // 0c9: ldc2_w 5460501721631977264
      // 0cc: lload 2
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: checkcast java/util/ConcurrentModificationException
      // 0d2: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 0d5: athrow
      // 0d6: ldc2_w 5458694512850079408
      // 0d9: lload 2
      // 0da: pop2
      // 0db: pop2
      // 0dc: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0df: iload 4
      // 0e1: ifne 119
      // 0e4: ifnull 1c6
      // 0e7: goto 0f7
      // 0ea: ldc2_w 5460501721631977264
      // 0ed: lload 2
      // 0ee: pop2
      // 0ef: pop2
      // 0f0: checkcast java/util/ConcurrentModificationException
      // 0f3: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 0f6: athrow
      // 0f7: ldc2_w 5461620825507895279
      // 0fa: lload 2
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 100: ldc2_w 5458694512850079408
      // 103: lload 2
      // 104: pop2
      // 105: pop2
      // 106: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 109: goto 119
      // 10c: ldc2_w 5460501721631977264
      // 10f: lload 2
      // 110: pop2
      // 111: pop2
      // 112: checkcast java/util/ConcurrentModificationException
      // 115: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 118: athrow
      // 119: ldc2_w 5458812473841859376
      // 11c: lload 2
      // 11d: pop2
      // 11e: pop2
      // 11f: invokevirtual net/minecraft/class_1309.method_5805 ()Z
      // 122: iload 4
      // 124: ifne 15c
      // 127: ifeq 1c6
      // 12a: goto 13a
      // 12d: ldc2_w 5460501721631977264
      // 130: lload 2
      // 131: pop2
      // 132: pop2
      // 133: checkcast java/util/ConcurrentModificationException
      // 136: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 139: athrow
      // 13a: ldc2_w 5461620825507895279
      // 13d: lload 2
      // 13e: pop2
      // 13f: pop2
      // 140: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 143: ldc2_w 5462724240689250679
      // 146: lload 2
      // 147: pop2
      // 148: pop2
      // 149: invokevirtual net/minecraft/class_310.method_1542 ()Z
      // 14c: goto 15c
      // 14f: ldc2_w 5460501721631977264
      // 152: lload 2
      // 153: pop2
      // 154: pop2
      // 155: checkcast java/util/ConcurrentModificationException
      // 158: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 15b: athrow
      // 15c: iload 4
      // 15e: ifne 1ae
      // 161: ifne 1c6
      // 164: goto 174
      // 167: ldc2_w 5460501721631977264
      // 16a: lload 2
      // 16b: pop2
      // 16c: pop2
      // 16d: checkcast java/util/ConcurrentModificationException
      // 170: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 173: athrow
      // 174: aload 1
      // 175: ldc2_w 5459428438125002428
      // 178: lload 2
      // 179: pop2
      // 17a: pop2
      // 17b: getfield org/rusherhack/client/impl/Module_425F2B.Ё Ljava/util/List;
      // 17e: aload 0
      // 17f: ldc2_w 5460069776596315378
      // 182: lload 2
      // 183: pop2
      // 184: pop2
      // 185: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 188: ldc2_w 5462418125365174417
      // 18b: lload 2
      // 18c: pop2
      // 18d: pop2
      // 18e: invokeinterface net/minecraft/class_2596.method_65080 ()Lnet/minecraft/class_9145; 1
      // 193: ldc2_w 5459184039585927779
      // 196: lload 2
      // 197: pop2
      // 198: pop2
      // 199: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 19e: goto 1ae
      // 1a1: ldc2_w 5460501721631977264
      // 1a4: lload 2
      // 1a5: pop2
      // 1a6: pop2
      // 1a7: checkcast java/util/ConcurrentModificationException
      // 1aa: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 1ad: athrow
      // 1ae: iload 4
      // 1b0: ifne 204
      // 1b3: ifne 1c7
      // 1b6: goto 1c6
      // 1b9: ldc2_w 5460501721631977264
      // 1bc: lload 2
      // 1bd: pop2
      // 1be: pop2
      // 1bf: checkcast java/util/ConcurrentModificationException
      // 1c2: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 1c5: athrow
      // 1c6: return
      // 1c7: aload 1
      // 1c8: ldc2_w 5461793098636503371
      // 1cb: lload 2
      // 1cc: pop2
      // 1cd: pop2
      // 1ce: getfield org/rusherhack/client/impl/Module_425F2B.í Lorg/rusherhack/core/setting/EnumSetting;
      // 1d1: ldc2_w 5465281618803506803
      // 1d4: lload 2
      // 1d5: pop2
      // 1d6: pop2
      // 1d7: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1da: checkcast org/rusherhack/client/impl/Enum_771C08
      // 1dd: iload 4
      // 1df: ifne 28d
      // 1e2: ldc2_w 5465357956960090061
      // 1e5: lload 2
      // 1e6: pop2
      // 1e7: pop2
      // 1e8: getstatic org/rusherhack/client/impl/Enum_771C08.DELAY Lorg/rusherhack/client/impl/Enum_771C08;
      // 1eb: ldc2_w 5460226125991381447
      // 1ee: lload 2
      // 1ef: pop2
      // 1f0: pop2
      // 1f1: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 1f4: goto 204
      // 1f7: ldc2_w 5460501721631977264
      // 1fa: lload 2
      // 1fb: pop2
      // 1fc: pop2
      // 1fd: checkcast java/util/ConcurrentModificationException
      // 200: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 203: athrow
      // 204: ifne 23c
      // 207: aload 0
      // 208: ldc2_w 5460069776596315378
      // 20b: lload 2
      // 20c: pop2
      // 20d: pop2
      // 20e: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 211: iload 4
      // 213: ifne 28d
      // 216: goto 226
      // 219: ldc2_w 5460501721631977264
      // 21c: lload 2
      // 21d: pop2
      // 21e: pop2
      // 21f: checkcast java/util/ConcurrentModificationException
      // 222: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 225: athrow
      // 226: instanceof net/minecraft/class_2827
      // 229: ifeq 28e
      // 22c: goto 23c
      // 22f: ldc2_w 5460501721631977264
      // 232: lload 2
      // 233: pop2
      // 234: pop2
      // 235: checkcast java/util/ConcurrentModificationException
      // 238: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 23b: athrow
      // 23c: aload 1
      // 23d: ldc2_w 5462060520001313220
      // 240: lload 2
      // 241: pop2
      // 242: pop2
      // 243: getfield org/rusherhack/client/impl/Module_425F2B.Ϩ Ljava/util/Map;
      // 246: aload 0
      // 247: ldc2_w 5460069776596315378
      // 24a: lload 2
      // 24b: pop2
      // 24c: pop2
      // 24d: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 250: ldc2_w 5462226251770430871
      // 253: lload 2
      // 254: pop2
      // 255: pop2
      // 256: invokestatic java/lang/System.currentTimeMillis ()J
      // 259: ldc2_w 5461675333814816138
      // 25c: lload 2
      // 25d: pop2
      // 25e: pop2
      // 25f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 262: ldc2_w 5461958138860929235
      // 265: lload 2
      // 266: pop2
      // 267: pop2
      // 268: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 26d: aload 0
      // 26e: bipush 3
      // 26f: bipush 1
      // 270: ishr
      // 271: dup
      // 272: dup
      // 273: pop2
      // 274: ldc2_w 5459632919406335712
      // 277: lload 2
      // 278: pop2
      // 279: pop2
      // 27a: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 27d: goto 28d
      // 280: ldc2_w 5460501721631977264
      // 283: lload 2
      // 284: pop2
      // 285: pop2
      // 286: checkcast java/util/ConcurrentModificationException
      // 289: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 28c: athrow
      // 28d: pop
      // 28e: return
   }

   @Subscribe(
      stage = Stage.POST
   )
   private void Ѥ(EventRender2D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_425F2B.a J
      // 003: ldc2_w 129250823157688
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6382361322573640050
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.Ӆ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: astore 6
      // 016: iload 4
      // 018: ifeq 0a0
      // 01b: ldc2_w -6382826414061847729
      // 01e: lload 2
      // 01f: pop2
      // 020: pop2
      // 021: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 024: ldc2_w -6384084805471055233
      // 027: lload 2
      // 028: pop2
      // 029: pop2
      // 02a: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 02d: ifnull 065
      // 030: goto 040
      // 033: ldc2_w -6383941089424669808
      // 036: lload 2
      // 037: pop2
      // 038: pop2
      // 039: checkcast java/util/ConcurrentModificationException
      // 03c: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 03f: athrow
      // 040: ldc2_w -6382826414061847729
      // 043: lload 2
      // 044: pop2
      // 045: pop2
      // 046: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 049: ldc2_w -6381802137950081577
      // 04c: lload 2
      // 04d: pop2
      // 04e: pop2
      // 04f: invokevirtual net/minecraft/class_310.method_1542 ()Z
      // 052: ifeq 0a1
      // 055: goto 065
      // 058: ldc2_w -6383941089424669808
      // 05b: lload 2
      // 05c: pop2
      // 05d: pop2
      // 05e: checkcast java/util/ConcurrentModificationException
      // 061: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 064: athrow
      // 065: aload 6
      // 067: dup
      // 068: ldc2_w -6385058214297872293
      // 06b: lload 2
      // 06c: pop2
      // 06d: pop2
      // 06e: getfield org/rusherhack/client/impl/Module_425F2B.ҩ Ljava/util/Map;
      // 071: ldc2_w -6384302717775477043
      // 074: lload 2
      // 075: pop2
      // 076: pop2
      // 077: invokeinterface java/util/Map.clear ()V 1
      // 07c: ldc2_w -6382421873744415388
      // 07f: lload 2
      // 080: pop2
      // 081: pop2
      // 082: getfield org/rusherhack/client/impl/Module_425F2B.Ϩ Ljava/util/Map;
      // 085: ldc2_w -6384302717775477043
      // 088: lload 2
      // 089: pop2
      // 08a: pop2
      // 08b: invokeinterface java/util/Map.clear ()V 1
      // 090: goto 0a0
      // 093: ldc2_w -6383941089424669808
      // 096: lload 2
      // 097: pop2
      // 098: pop2
      // 099: checkcast java/util/ConcurrentModificationException
      // 09c: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 09f: athrow
      // 0a0: return
      // 0a1: new java/util/ArrayList
      // 0a4: dup
      // 0a5: invokespecial java/util/ArrayList.<init> ()V
      // 0a8: astore 1
      // 0a9: aload 6
      // 0ab: ldc2_w -6382421873744415388
      // 0ae: lload 2
      // 0af: pop2
      // 0b0: pop2
      // 0b1: getfield org/rusherhack/client/impl/Module_425F2B.Ϩ Ljava/util/Map;
      // 0b4: ldc2_w -6379037931737231687
      // 0b7: lload 2
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 0bf: ldc2_w -6381638665320288396
      // 0c2: lload 2
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 0ca: astore 5
      // 0cc: aload 5
      // 0ce: ldc2_w -6381675459244796715
      // 0d1: lload 2
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0d9: ifeq 19a
      // 0dc: aload 5
      // 0de: ldc2_w -6382100293652592018
      // 0e1: lload 2
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0e9: checkcast java/util/Map$Entry
      // 0ec: astore 0
      // 0ed: iload 4
      // 0ef: ifeq 1c4
      // 0f2: ldc2_w -6382286971669190345
      // 0f5: lload 2
      // 0f6: pop2
      // 0f7: pop2
      // 0f8: invokestatic java/lang/System.currentTimeMillis ()J
      // 0fb: aload 0
      // 0fc: ldc2_w -6385896083822792932
      // 0ff: lload 2
      // 100: pop2
      // 101: pop2
      // 102: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 107: checkcast java/lang/Long
      // 10a: ldc2_w -6385477553844002791
      // 10d: lload 2
      // 10e: pop2
      // 10f: pop2
      // 110: invokevirtual java/lang/Long.longValue ()J
      // 113: lsub
      // 114: aload 6
      // 116: ldc2_w -6383917732132641296
      // 119: lload 2
      // 11a: pop2
      // 11b: pop2
      // 11c: getfield org/rusherhack/client/impl/Module_425F2B.ȃ Lorg/rusherhack/core/setting/NumberSetting;
      // 11f: ldc2_w -6379170027268222253
      // 122: lload 2
      // 123: pop2
      // 124: pop2
      // 125: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 128: checkcast java/lang/Integer
      // 12b: ldc2_w -6381975904519363694
      // 12e: lload 2
      // 12f: pop2
      // 130: pop2
      // 131: invokevirtual java/lang/Integer.intValue ()I
      // 134: i2l
      // 135: lcmp
      // 136: iload 4
      // 138: ifeq 194
      // 13b: goto 14b
      // 13e: ldc2_w -6383941089424669808
      // 141: lload 2
      // 142: pop2
      // 143: pop2
      // 144: checkcast java/util/ConcurrentModificationException
      // 147: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 14a: athrow
      // 14b: iflt 0cc
      // 14e: goto 15e
      // 151: ldc2_w -6383941089424669808
      // 154: lload 2
      // 155: pop2
      // 156: pop2
      // 157: checkcast java/util/ConcurrentModificationException
      // 15a: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 15d: athrow
      // 15e: aload 0
      // 15f: ldc2_w -6381938516300352407
      // 162: lload 2
      // 163: pop2
      // 164: pop2
      // 165: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 16a: checkcast net/minecraft/class_2596
      // 16d: ldc2_w -6383059626536590944
      // 170: lload 2
      // 171: pop2
      // 172: pop2
      // 173: checkcast net/minecraft/class_2596
      // 176: invokestatic org/rusherhack/client/impl/Module_425F2B.Ӳ (Lnet/minecraft/class_2596;)V
      // 179: aload 1
      // 17a: aload 0
      // 17b: ldc2_w -6381938516300352407
      // 17e: lload 2
      // 17f: pop2
      // 180: pop2
      // 181: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 186: checkcast net/minecraft/class_2596
      // 189: ldc2_w -6382212656539598914
      // 18c: lload 2
      // 18d: pop2
      // 18e: pop2
      // 18f: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 194: pop
      // 195: goto 0cc
      // 198: astore 5
      // 19a: aload 1
      // 19b: aload 6
      // 19d: ldc2_w -6382421873744415388
      // 1a0: lload 2
      // 1a1: pop2
      // 1a2: pop2
      // 1a3: getfield org/rusherhack/client/impl/Module_425F2B.Ϩ Ljava/util/Map;
      // 1a6: dup
      // 1a7: ldc2_w -6385863444577096620
      // 1aa: lload 2
      // 1ab: pop2
      // 1ac: pop2
      // 1ad: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 1b0: pop
      // 1b1: invokedynamic accept (Ljava/util/Map;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object;, (Lnet/minecraft/class_2596;)V ]
      // 1b6: ldc2_w -6384602062580212530
      // 1b9: lload 2
      // 1ba: pop2
      // 1bb: pop2
      // 1bc: checkcast java/util/function/Consumer
      // 1bf: invokeinterface java/lang/Iterable.forEach (Ljava/util/function/Consumer;)V 2
      // 1c4: return
   }

   @Subscribe(
      stage = Stage.PRE
   )
   private void у(EventUpdate var1) {
   }

   @Override
   public String getMetadata() {
      long var1 = a ^ 92110602973350L;
      short var10000 = 16306;
      long var10001 = 2306970081181498032L ^ var1;
      var10001 = 2338870282938253443L;
      String var3 = "%sms";
      int var10003 = 5 >> 2;
      Object[] var5 = new Object[5 >> 2];
      int var6 = 1;
      var6 = 3 ^ 3;
      boolean var10005 = true;
      long var8 = 2340150996485350126L;
      long var9 = 2334699568210925005L;
      var5[var6] = this.ȃ.getValue();
      return e<"æ">(var3, var5, 2341386610059557851L, var1);
   }

   public static void ƫ(class_2596<?> var0) {
      long var1 = a ^ 52646355431164L;
      class_2596 var3 = var0;
      long var10000 = 9092766949945516555L;
      long var10001 = 9089743807366413140L;
      var10001 = 9092341095425668500L;
      var10001 = 9092605972098552612L;
      class_2535 var8;
      class_2535 var9 = var8 = Globals.mc.field_1724.field_3944.method_48296();

      label35: {
         try {
            IMixinConnection var10 = (IMixinConnection)var9;
            var10001 = 9097006845528585770L;
            Channel var11 = var10.getChannel();
            var10001 = 9090572614785035392L;
            if (!var11.isOpen()) {
               return;
            }

            try {
               long var31 = 9088704071586520318L;
               class_2547 var23 = var8.method_10744();
               var31 = 9091667031019751364L;
               IMixinConnection.invokeGenericsFtw(var3, (class_2596)var23);
               return;
            } catch (class_2987 var4) {
               return;
            } catch (RejectedExecutionException var5) {
               break label35;
            } catch (ClassCastException var6) {
            }
         } catch (ConcurrentModificationException var7) {
            var10001 = 9089377901562059476L;
            throw a(var7);
         }

         short var17 = 1597;
         long var10002 = 1124045965211442530L ^ var1;
         var10002 = 9092532381748158169L;
         String var18 = "multiplayer.disconnect.invalid_packet";
         var10002 = 9091905171925168042L;
         class_5250 var19 = class_2561.method_43471(var18);
         var10002 = 9089463472864051588L;
         var8.method_10747((class_2561)var19);
         return;
      }

      short var20 = 15487;
      long var27 = 6523271736835417892L ^ var1;
      var27 = 9096190868657222501L;
      String var21 = "multiplayer.disconnect.server_shutdown";
      var27 = 9091905171925168042L;
      class_5250 var22 = class_2561.method_43471(var21);
      var27 = 9089463472864051588L;
      var8.method_10747((class_2561)var22);
   }

   public boolean ą(class_2596<?> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_425F2B.a J
      // 003: ldc2_w 109994477983164
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -8834401704329765667
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w -8835590487374072931
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_425F2B.ɲ Lorg/rusherhack/core/setting/EnumSetting;
      // 021: ldc2_w -8827984154932743977
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast org/rusherhack/client/impl/Enum_8B75B4
      // 02d: ldc2_w -8832617429837086088
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: getstatic org/rusherhack/client/impl/Enum_8B75B4.IN Lorg/rusherhack/client/impl/Enum_8B75B4;
      // 036: ldc2_w -8834078053175960584
      // 039: lload 2
      // 03a: pop2
      // 03b: pop2
      // 03c: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 03f: iload 4
      // 041: ifne 0bc
      // 044: ifeq 0a8
      // 047: goto 057
      // 04a: ldc2_w -8835008172516335212
      // 04d: lload 2
      // 04e: pop2
      // 04f: pop2
      // 050: checkcast java/util/ConcurrentModificationException
      // 053: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 056: athrow
      // 057: aload 5
      // 059: ldc2_w -8833801457777154065
      // 05c: lload 2
      // 05d: pop2
      // 05e: pop2
      // 05f: getfield org/rusherhack/client/impl/Module_425F2B.í Lorg/rusherhack/core/setting/EnumSetting;
      // 062: ldc2_w -8827984154932743977
      // 065: lload 2
      // 066: pop2
      // 067: pop2
      // 068: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 06b: checkcast org/rusherhack/client/impl/Enum_771C08
      // 06e: ldc2_w -8827902336270583447
      // 071: lload 2
      // 072: pop2
      // 073: pop2
      // 074: getstatic org/rusherhack/client/impl/Enum_771C08.DELAY Lorg/rusherhack/client/impl/Enum_771C08;
      // 077: ldc2_w -8835295862651107485
      // 07a: lload 2
      // 07b: pop2
      // 07c: pop2
      // 07d: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 080: iload 4
      // 082: ifne 0bc
      // 085: goto 095
      // 088: ldc2_w -8835008172516335212
      // 08b: lload 2
      // 08c: pop2
      // 08d: pop2
      // 08e: checkcast java/util/ConcurrentModificationException
      // 091: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 094: athrow
      // 095: ifne 0bd
      // 098: goto 0a8
      // 09b: ldc2_w -8835008172516335212
      // 09e: lload 2
      // 09f: pop2
      // 0a0: pop2
      // 0a1: checkcast java/util/ConcurrentModificationException
      // 0a4: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 0a7: athrow
      // 0a8: bipush 0
      // 0a9: bipush 1
      // 0aa: dup
      // 0ab: pop2
      // 0ac: goto 0bc
      // 0af: ldc2_w -8835008172516335212
      // 0b2: lload 2
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: checkcast java/util/ConcurrentModificationException
      // 0b8: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 0bb: athrow
      // 0bc: ireturn
      // 0bd: ldc2_w -8831641649559643829
      // 0c0: lload 2
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0c6: iload 4
      // 0c8: ifne 100
      // 0cb: ldc2_w -8835150741812088709
      // 0ce: lload 2
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 0d4: ifnull 1e8
      // 0d7: goto 0e7
      // 0da: ldc2_w -8835008172516335212
      // 0dd: lload 2
      // 0de: pop2
      // 0df: pop2
      // 0e0: checkcast java/util/ConcurrentModificationException
      // 0e3: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 0e6: athrow
      // 0e7: ldc2_w -8831641649559643829
      // 0ea: lload 2
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0f0: goto 100
      // 0f3: ldc2_w -8835008172516335212
      // 0f6: lload 2
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: checkcast java/util/ConcurrentModificationException
      // 0fc: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 0ff: athrow
      // 100: ldc2_w -8834643828654194668
      // 103: lload 2
      // 104: pop2
      // 105: pop2
      // 106: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 109: iload 4
      // 10b: ifne 143
      // 10e: ifnull 1e8
      // 111: goto 121
      // 114: ldc2_w -8835008172516335212
      // 117: lload 2
      // 118: pop2
      // 119: pop2
      // 11a: checkcast java/util/ConcurrentModificationException
      // 11d: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 120: athrow
      // 121: ldc2_w -8831641649559643829
      // 124: lload 2
      // 125: pop2
      // 126: pop2
      // 127: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 12a: ldc2_w -8834643828654194668
      // 12d: lload 2
      // 12e: pop2
      // 12f: pop2
      // 130: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 133: goto 143
      // 136: ldc2_w -8835008172516335212
      // 139: lload 2
      // 13a: pop2
      // 13b: pop2
      // 13c: checkcast java/util/ConcurrentModificationException
      // 13f: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 142: athrow
      // 143: ldc2_w -8834445603315026540
      // 146: lload 2
      // 147: pop2
      // 148: pop2
      // 149: invokevirtual net/minecraft/class_1309.method_5805 ()Z
      // 14c: iload 4
      // 14e: ifne 1fc
      // 151: ifeq 1e8
      // 154: goto 164
      // 157: ldc2_w -8835008172516335212
      // 15a: lload 2
      // 15b: pop2
      // 15c: pop2
      // 15d: checkcast java/util/ConcurrentModificationException
      // 160: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 163: athrow
      // 164: ldc2_w -8831641649559643829
      // 167: lload 2
      // 168: pop2
      // 169: pop2
      // 16a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 16d: ldc2_w -8832868099523407917
      // 170: lload 2
      // 171: pop2
      // 172: pop2
      // 173: invokevirtual net/minecraft/class_310.method_1542 ()Z
      // 176: iload 4
      // 178: ifne 1fc
      // 17b: goto 18b
      // 17e: ldc2_w -8835008172516335212
      // 181: lload 2
      // 182: pop2
      // 183: pop2
      // 184: checkcast java/util/ConcurrentModificationException
      // 187: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 18a: athrow
      // 18b: ifne 1e8
      // 18e: goto 19e
      // 191: ldc2_w -8835008172516335212
      // 194: lload 2
      // 195: pop2
      // 196: pop2
      // 197: checkcast java/util/ConcurrentModificationException
      // 19a: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 19d: athrow
      // 19e: aload 5
      // 1a0: ldc2_w -8833829638897733608
      // 1a3: lload 2
      // 1a4: pop2
      // 1a5: pop2
      // 1a6: getfield org/rusherhack/client/impl/Module_425F2B.Ё Ljava/util/List;
      // 1a9: aload 1
      // 1aa: ldc2_w -8833159921190162891
      // 1ad: lload 2
      // 1ae: pop2
      // 1af: pop2
      // 1b0: invokeinterface net/minecraft/class_2596.method_65080 ()Lnet/minecraft/class_9145; 1
      // 1b5: ldc2_w -8834147704713667385
      // 1b8: lload 2
      // 1b9: pop2
      // 1ba: pop2
      // 1bb: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 1c0: iload 4
      // 1c2: ifne 1fc
      // 1c5: goto 1d5
      // 1c8: ldc2_w -8835008172516335212
      // 1cb: lload 2
      // 1cc: pop2
      // 1cd: pop2
      // 1ce: checkcast java/util/ConcurrentModificationException
      // 1d1: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 1d4: athrow
      // 1d5: ifne 1fd
      // 1d8: goto 1e8
      // 1db: ldc2_w -8835008172516335212
      // 1de: lload 2
      // 1df: pop2
      // 1e0: pop2
      // 1e1: checkcast java/util/ConcurrentModificationException
      // 1e4: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 1e7: athrow
      // 1e8: bipush 0
      // 1e9: bipush 1
      // 1ea: dup
      // 1eb: pop2
      // 1ec: goto 1fc
      // 1ef: ldc2_w -8835008172516335212
      // 1f2: lload 2
      // 1f3: pop2
      // 1f4: pop2
      // 1f5: checkcast java/util/ConcurrentModificationException
      // 1f8: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 1fb: athrow
      // 1fc: ireturn
      // 1fd: new java/util/ArrayList
      // 200: dup
      // 201: invokespecial java/util/ArrayList.<init> ()V
      // 204: astore 7
      // 206: aload 5
      // 208: ldc2_w -8833908638730225057
      // 20b: lload 2
      // 20c: pop2
      // 20d: pop2
      // 20e: getfield org/rusherhack/client/impl/Module_425F2B.ҩ Ljava/util/Map;
      // 211: ldc2_w -8827887273822360387
      // 214: lload 2
      // 215: pop2
      // 216: pop2
      // 217: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 21c: ldc2_w -8832740885545317008
      // 21f: lload 2
      // 220: pop2
      // 221: pop2
      // 222: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 227: astore 6
      // 229: aload 6
      // 22b: ldc2_w -8832778791864633647
      // 22e: lload 2
      // 22f: pop2
      // 230: pop2
      // 231: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 236: ifeq 2f8
      // 239: aload 6
      // 23b: ldc2_w -8833203603993466774
      // 23e: lload 2
      // 23f: pop2
      // 240: pop2
      // 241: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 246: checkcast java/util/Map$Entry
      // 249: astore 0
      // 24a: ldc2_w -8833355093322314957
      // 24d: lload 2
      // 24e: pop2
      // 24f: pop2
      // 250: invokestatic java/lang/System.currentTimeMillis ()J
      // 253: aload 0
      // 254: ldc2_w -8834746491332457192
      // 257: lload 2
      // 258: pop2
      // 259: pop2
      // 25a: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 25f: checkcast java/lang/Long
      // 262: ldc2_w -8834329121010302435
      // 265: lload 2
      // 266: pop2
      // 267: pop2
      // 268: invokevirtual java/lang/Long.longValue ()J
      // 26b: lsub
      // 26c: aload 5
      // 26e: ldc2_w -8834983697732761612
      // 271: lload 2
      // 272: pop2
      // 273: pop2
      // 274: getfield org/rusherhack/client/impl/Module_425F2B.ȃ Lorg/rusherhack/core/setting/NumberSetting;
      // 277: ldc2_w -8827984154932743977
      // 27a: lload 2
      // 27b: pop2
      // 27c: pop2
      // 27d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 280: checkcast java/lang/Integer
      // 283: ldc2_w -8833041845133360746
      // 286: lload 2
      // 287: pop2
      // 288: pop2
      // 289: invokevirtual java/lang/Integer.intValue ()I
      // 28c: i2l
      // 28d: lcmp
      // 28e: iload 4
      // 290: ifne 353
      // 293: iload 4
      // 295: ifne 2f2
      // 298: goto 2a8
      // 29b: ldc2_w -8835008172516335212
      // 29e: lload 2
      // 29f: pop2
      // 2a0: pop2
      // 2a1: checkcast java/util/ConcurrentModificationException
      // 2a4: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 2a7: athrow
      // 2a8: iflt 229
      // 2ab: goto 2bb
      // 2ae: ldc2_w -8835008172516335212
      // 2b1: lload 2
      // 2b2: pop2
      // 2b3: pop2
      // 2b4: checkcast java/util/ConcurrentModificationException
      // 2b7: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 2ba: athrow
      // 2bb: aload 0
      // 2bc: ldc2_w -8833004465521453459
      // 2bf: lload 2
      // 2c0: pop2
      // 2c1: pop2
      // 2c2: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 2c7: checkcast net/minecraft/class_2596
      // 2ca: ldc2_w -8836058728714790900
      // 2cd: lload 2
      // 2ce: pop2
      // 2cf: pop2
      // 2d0: checkcast net/minecraft/class_2596
      // 2d3: invokestatic org/rusherhack/client/impl/Module_425F2B.ƫ (Lnet/minecraft/class_2596;)V
      // 2d6: aload 7
      // 2d8: aload 0
      // 2d9: ldc2_w -8833004465521453459
      // 2dc: lload 2
      // 2dd: pop2
      // 2de: pop2
      // 2df: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 2e4: checkcast net/minecraft/class_2596
      // 2e7: ldc2_w -8833314924007825990
      // 2ea: lload 2
      // 2eb: pop2
      // 2ec: pop2
      // 2ed: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 2f2: pop
      // 2f3: iload 4
      // 2f5: ifeq 229
      // 2f8: aload 7
      // 2fa: aload 5
      // 2fc: ldc2_w -8833908638730225057
      // 2ff: lload 2
      // 300: pop2
      // 301: pop2
      // 302: getfield org/rusherhack/client/impl/Module_425F2B.ҩ Ljava/util/Map;
      // 305: dup
      // 306: ldc2_w -8834713915985539504
      // 309: lload 2
      // 30a: pop2
      // 30b: pop2
      // 30c: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 30f: pop
      // 310: invokedynamic accept (Ljava/util/Map;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object;, (Lnet/minecraft/class_2596;)V ]
      // 315: ldc2_w -8835702070360064310
      // 318: lload 2
      // 319: pop2
      // 31a: pop2
      // 31b: checkcast java/util/function/Consumer
      // 31e: invokeinterface java/lang/Iterable.forEach (Ljava/util/function/Consumer;)V 2
      // 323: bipush 3
      // 324: bipush 1
      // 325: ishr
      // 326: aload 5
      // 328: ldc2_w -8833908638730225057
      // 32b: lload 2
      // 32c: pop2
      // 32d: pop2
      // 32e: getfield org/rusherhack/client/impl/Module_425F2B.ҩ Ljava/util/Map;
      // 331: aload 1
      // 332: ldc2_w -8833355093322314957
      // 335: lload 2
      // 336: pop2
      // 337: pop2
      // 338: invokestatic java/lang/System.currentTimeMillis ()J
      // 33b: ldc2_w -8831590457101368530
      // 33e: lload 2
      // 33f: pop2
      // 340: pop2
      // 341: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 344: ldc2_w -8833561633714745737
      // 347: lload 2
      // 348: pop2
      // 349: pop2
      // 34a: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 34f: pop
      // 350: bipush 1
      // 351: dup
      // 352: pop2
      // 353: ireturn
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
      // 00: getstatic org/rusherhack/client/impl/Module_425F2B.a J
      // 03: ldc2_w 128068376057492
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4157396380570624011
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 11: istore 3
      // 12: iload 3
      // 13: ifne 9a
      // 16: ldc2_w -4159174560044443037
      // 19: lload 1
      // 1a: pop2
      // 1b: pop2
      // 1c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1f: ldc2_w -4158180051562220717
      // 22: lload 1
      // 23: pop2
      // 24: pop2
      // 25: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 28: ifnull 60
      // 2b: goto 3b
      // 2e: ldc2_w -4158037894583557444
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast java/util/ConcurrentModificationException
      // 37: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 3a: athrow
      // 3b: ldc2_w -4159174560044443037
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 44: ldc2_w -4160401146298413829
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: invokevirtual net/minecraft/class_310.method_1542 ()Z
      // 4d: ifeq 9b
      // 50: goto 60
      // 53: ldc2_w -4158037894583557444
      // 56: lload 1
      // 57: pop2
      // 58: pop2
      // 59: checkcast java/util/ConcurrentModificationException
      // 5c: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 5f: athrow
      // 60: aload 0
      // 61: dup
      // 62: ldc2_w -4161021591302532024
      // 65: lload 1
      // 66: pop2
      // 67: pop2
      // 68: getfield org/rusherhack/client/impl/Module_425F2B.Ϩ Ljava/util/Map;
      // 6b: ldc2_w -4158397543999871007
      // 6e: lload 1
      // 6f: pop2
      // 70: pop2
      // 71: invokeinterface java/util/Map.clear ()V 1
      // 76: ldc2_w -4156903177792472713
      // 79: lload 1
      // 7a: pop2
      // 7b: pop2
      // 7c: getfield org/rusherhack/client/impl/Module_425F2B.ҩ Ljava/util/Map;
      // 7f: ldc2_w -4158397543999871007
      // 82: lload 1
      // 83: pop2
      // 84: pop2
      // 85: invokeinterface java/util/Map.clear ()V 1
      // 8a: goto 9a
      // 8d: ldc2_w -4158037894583557444
      // 90: lload 1
      // 91: pop2
      // 92: pop2
      // 93: checkcast java/util/ConcurrentModificationException
      // 96: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 99: athrow
      // 9a: return
      // 9b: aload 0
      // 9c: ldc2_w -4161021591302532024
      // 9f: lload 1
      // a0: pop2
      // a1: pop2
      // a2: getfield org/rusherhack/client/impl/Module_425F2B.Ϩ Ljava/util/Map;
      // a5: ldc2_w -4157028491138995857
      // a8: lload 1
      // a9: pop2
      // aa: pop2
      // ab: invokeinterface java/util/Map.keySet ()Ljava/util/Set; 1
      // b0: invokedynamic accept ()Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, org/rusherhack/client/impl/Module_425F2B.Ӳ (Lnet/minecraft/class_2596;)V, (Lnet/minecraft/class_2596;)V ]
      // b5: ldc2_w -4161142899733678145
      // b8: lload 1
      // b9: pop2
      // ba: pop2
      // bb: checkcast java/util/function/Consumer
      // be: invokeinterface java/lang/Iterable.forEach (Ljava/util/function/Consumer;)V 2
      // c3: aload 0
      // c4: ldc2_w -4161021591302532024
      // c7: lload 1
      // c8: pop2
      // c9: pop2
      // ca: getfield org/rusherhack/client/impl/Module_425F2B.Ϩ Ljava/util/Map;
      // cd: ldc2_w -4158397543999871007
      // d0: lload 1
      // d1: pop2
      // d2: pop2
      // d3: invokeinterface java/util/Map.clear ()V 1
      // d8: return
   }

   public Module_425F2B() {
      long var1 = a ^ 102913640681674L;
      short var10002 = 22456;
      long var10003 = 5639170867755840208L ^ var1;
      short var6 = 1158;
      long var10004 = 1109763513536946668L ^ var1;
      var10004 = -4608479998686575611L;
      super("PingSpoof", "Spoof your ping", ModuleCategory.MISC);
      short var19 = 17362;
      long var10005 = 668725338436200121L ^ var1;
      var10005 = -4608771082594710189L;
      String var20 = "Mode";
      var10005 = -4608836072216832559L;
      this.í = new EnumSetting<>(var20, Enum_771C08.SPOOF);
      short var7 = 19942;
      var10004 = 4836920968397842569L ^ var1;
      var10004 = -4604551844755447569L;
      String var8 = "V_~[kw}^w";
      var10004 = -4604752461049582404L;
      EnumSetting var10001 = new EnumSetting<>(var8, Enum_8B75B4.OUT);
      BooleanSupplier var4 = () -> {
         long var1x = a ^ 110206732057137L;
         long var10001x = -6132486172669556638L;
         var10001x = -6128920673782800550L;
         Enum_771C08 var10000 = this.í.getValue();
         var10001x = -6128838713535097116L;
         long var10002x = -6129477119624353554L;
         return var10000.equals(Enum_771C08.DELAY);
      };
      var10003 = -4605701149368796219L;
      this.ɲ = var10001.setVisibility(var4);
      int var32 = 5 >> 3;
      short var10012 = 5953;
      long var10013 = 9119638142985974317L ^ var1;
      var10013 = -4608771082594710189L;
      String var42 = "Delay";
      int var44 = d<"g">(4357, 2692612000981818410L ^ var1);
      int var10015 = 1;
      long var10014 = -4608914755990343292L;
      Integer var45 = var44;
      int var46 = 5 >> 3;
      boolean var10016 = true;
      long var48 = -4608914755990343292L;
      Integer var47 = var46;
      var10015 = d<"g">(7614, 5774889059714961552L ^ var1);
      boolean var10017 = true;
      long var50 = -4608914755990343292L;
      this.ȃ = new NumberSetting<>(var42, var45, var47, var10015);
      LinkedHashMap var10009 = new LinkedHashMap();
      long var10010 = -4607039345327270031L;
      this.Ϩ = Collections.synchronizedMap(var10009);
      LinkedHashMap var10008 = new LinkedHashMap();
      long var41 = -4607039345327270031L;
      this.ҩ = Collections.synchronizedMap(var10008);
      this.Ё = new ArrayList<>();
      boolean var10007 = true;
      long var10006 = -4605195796755535808L;
      this.Ƹ = (boolean)var32;
      var10004 = -4608946146647412014L;
      ά = this;
      var10003 = -4606664358366694034L;
      List var5 = this.Ё;
      var10003 = -4608363094373487524L;
      var10004 = -4605230222451262157L;
      Set var12 = C_21404A.ħ.keySet();
      var10004 = -4605420476485381864L;
      var5.addAll(var12);
      var10004 = -4606664358366694034L;
      List var13 = this.Ё;
      var10004 = -4608441969822214053L;
      var10005 = -4605230222451262157L;
      Set var29 = C_21404A.Ћ.keySet();
      var10005 = -4605420476485381864L;
      var13.addAll(var29);
      boolean var14 = true;
      Setting[] var3 = new Setting[3];
      boolean var15 = true;
      int var16 = 2 & 5;
      boolean var35 = true;
      var10005 = -4603186845958135143L;
      var3[var16] = this.í;
      int var17 = 3 >> 1;
      int var37 = 3 >> 1;
      var10005 = -4605048470136932629L;
      var3[var17] = this.ɲ;
      boolean var39 = true;
      var10005 = -4605514796355108222L;
      var3[2] = this.ȃ;
      e<"B">(this, var3, -4603474517174296878L, var1);
   }

   public static void Ӳ(class_2596<?> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_425F2B.a J
      // 03: ldc2_w 108873433050826
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 9088082326438909948
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/ͼ.Ӆ ()I
      // 11: istore 3
      // 12: aload 0
      // 13: astore 4
      // 15: aload 4
      // 17: ifnonnull 25
      // 1a: return
      // 1b: ldc2_w 9085372261702654690
      // 1e: lload 1
      // 1f: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/util/ConcurrentModificationException; bsm=org/rusherhack/client/impl/Module_425F2B.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: athrow
      // 25: ldc2_w 9086491331185287741
      // 28: lload 1
      // 29: pop2
      // 2a: pop2
      // 2b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2e: ldc2_w 9084619381408578402
      // 31: lload 1
      // 32: invokedynamic Æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_425F2B.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: ldc2_w 9086066026253481378
      // 3a: lload 1
      // 3b: invokedynamic Æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_425F2B.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: ldc2_w 9086328977439232786
      // 43: lload 1
      // 44: invokedynamic B (Ljava/lang/Object;JJ)Lnet/minecraft/class_2535; bsm=org/rusherhack/client/impl/Module_425F2B.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: checkcast org/rusherhack/client/api/accessors/client/IMixinConnection
      // 4c: dup
      // 4d: astore 0
      // 4e: ldc2_w 9081864218568439324
      // 51: lload 1
      // 52: pop2
      // 53: pop2
      // 54: invokeinterface org/rusherhack/client/api/accessors/client/IMixinConnection.getChannel ()Lio/netty/channel/Channel; 1
      // 59: dup
      // 5a: astore 5
      // 5c: ldc2_w 9084706141720201109
      // 5f: lload 1
      // 60: pop2
      // 61: pop2
      // 62: invokeinterface io/netty/channel/Channel.eventLoop ()Lio/netty/channel/EventLoop; 1
      // 67: iload 3
      // 68: ifeq b9
      // 6b: ldc2_w 9083840521255781048
      // 6e: lload 1
      // 6f: pop2
      // 70: pop2
      // 71: invokeinterface io/netty/util/concurrent/EventExecutor.inEventLoop ()Z 1
      // 76: ifeq ac
      // 79: goto 86
      // 7c: ldc2_w 9085372261702654690
      // 7f: lload 1
      // 80: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/util/ConcurrentModificationException; bsm=org/rusherhack/client/impl/Module_425F2B.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: athrow
      // 86: aload 0
      // 87: aload 4
      // 89: aconst_null
      // 8a: bipush 4
      // 8b: bipush 5
      // 8c: ixor
      // 8d: dup
      // 8e: dup
      // 8f: pop2
      // 90: ldc2_w 9085126289481023478
      // 93: lload 1
      // 94: pop2
      // 95: pop2
      // 96: checkcast io/netty/channel/ChannelFutureListener
      // 99: checkcast net/minecraft/class_2596
      // 9c: invokeinterface org/rusherhack/client/api/accessors/client/IMixinConnection.invokeDoSendPacket (Lnet/minecraft/class_2596;Lio/netty/channel/ChannelFutureListener;Z)V 4
      // a1: return
      // a2: ldc2_w 9085372261702654690
      // a5: lload 1
      // a6: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/util/ConcurrentModificationException; bsm=org/rusherhack/client/impl/Module_425F2B.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab: athrow
      // ac: aload 5
      // ae: ldc2_w 9084706141720201109
      // b1: lload 1
      // b2: pop2
      // b3: pop2
      // b4: invokeinterface io/netty/channel/Channel.eventLoop ()Lio/netty/channel/EventLoop; 1
      // b9: aload 0
      // ba: aload 4
      // bc: invokedynamic run (Lorg/rusherhack/client/api/accessors/client/IMixinConnection;Lnet/minecraft/class_2596;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/Module_425F2B.lambda$sendPacket$1 (Lorg/rusherhack/client/api/accessors/client/IMixinConnection;Lnet/minecraft/class_2596;)V, ()V ]
      // c1: ldc2_w 9086089629487982884
      // c4: lload 1
      // c5: pop2
      // c6: pop2
      // c7: checkcast java/lang/Runnable
      // ca: invokeinterface java/util/concurrent/Executor.execute (Ljava/lang/Runnable;)V 2
      // cf: return
   }

   static {
      b();
      long var11 = a ^ 65930533394634L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[8];
      int var18 = 0;
      String var17 = "C3\u0005{Ï-ïNx½xè¥Ô¸î\u0018Þ\u001a \u0097êÊPF§ðkÌ¨äù2(^fçGÂ¾\u008a\u0010TæÙð\u0017µE\u0091;\u009a\u0098ä\u000f\u0089³|@¿Þ\u0015\fÚ\u0093\u001dõ×0\u0099\u008b*\u0001\u009fZ\u0091u\t\u008b*iÁÕ\u008eÜa4\u00891\r\u008e\u0018òN\u0093iinh+P¾\u008cÂ{\u001dJ\u0089 3²¡\u008fí3¬ÑLkö\u0017´¿ \u0015\u0002Eà$]>\u0019\fÐ¼jzb\u0096¶å\u001bäÜ9¾\u0085\u0097C\"\bö¼\u0004Bl\u0010sr}¿ÃmE\u0016s8ÂU\tæ¨\u0093";
      int var19 = "C3\u0005{Ï-ïNx½xè¥Ô¸î\u0018Þ\u001a \u0097êÊPF§ðkÌ¨äù2(^fçGÂ¾\u008a\u0010TæÙð\u0017µE\u0091;\u009a\u0098ä\u000f\u0089³|@¿Þ\u0015\fÚ\u0093\u001dõ×0\u0099\u008b*\u0001\u009fZ\u0091u\t\u008b*iÁÕ\u008eÜa4\u00891\r\u008e\u0018òN\u0093iinh+P¾\u008cÂ{\u001dJ\u0089 3²¡\u008fí3¬ÑLkö\u0017´¿ \u0015\u0002Eà$]>\u0019\fÐ¼jzb\u0096¶å\u001bäÜ9¾\u0085\u0097C\"\bö¼\u0004Bl\u0010sr}¿ÃmE\u0016s8ÂU\tæ¨\u0093"
         .length();
      char var16 = 16;
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     b = var20;
                     c = new String[8];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "\u0012\u0084\u0085\u001f/\u009eP\u0002ÄHa\u0093¦\u0085F4";
                     int var5 = "\u0012\u0084\u0085\u001f/\u009eP\u0002ÄHa\u0093¦\u0085F4".length();
                     byte var2 = 0;

                     do {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        var10001 = var3++;
                        long var8 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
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
                        long var10004 = ((long)var10[0] & 255L) << 56
                           | ((long)var10[1] & 255L) << 48
                           | ((long)var10[2] & 255L) << 40
                           | ((long)var10[3] & 255L) << 32
                           | ((long)var10[4] & 255L) << 24
                           | ((long)var10[5] & 255L) << 16
                           | ((long)var10[6] & 255L) << 8
                           | (long)var10[7] & 255L;
                        byte var38 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     f = var6;
                     g = new Integer[2];
                     return;
                  }

                  var16 = var17.charAt(var23);
                  break;
               default:
                  var20[var18++] = var33;
                  if ((var23 += var16) < var19) {
                     var16 = var17.charAt(var23);
                     continue label45;
                  }

                  var17 = "]$'#\nmõã¾æ¼ç\u001aE\u008eåýV\u008c\u008b\u0005±Æ:b«uã'4ìÎHÊFÊ\u008bSj®5º@\u009dì\u0099\u0099-\u0012\u009eªNå\u000fÞNíÒ.¿óí23ORÈ>émÝ1bÈ·ögw(Ï«#@E\u0013l\u009eC\u0004rð\t\u0080°®\u0096#ìÜ´23\u0010{Å";
                  var19 = "]$'#\nmõã¾æ¼ç\u001aE\u008eåýV\u008c\u008b\u0005±Æ:b«uã'4ìÎHÊFÊ\u008bSj®5º@\u009dì\u0099\u0099-\u0012\u009eªNå\u000fÞNíÒ.¿óí23ORÈ>émÝ1bÈ·ögw(Ï«#@E\u0013l\u009eC\u0004rð\t\u0080°®\u0096#ìÜ´23\u0010{Å"
                     .length();
                  var16 = ' ';
                  var23 = -1;
            }

            var24 = var17.substring(++var23, var23 + var16);
            var10001 = 0;
         }
      }
   }

   private static ConcurrentModificationException a(ConcurrentModificationException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 25962;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_425F2B", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_425F2B" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 19754;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_425F2B", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_425F2B" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 63;
               case 1 -> 3;
               case 2 -> 29;
               case 3 -> 17;
               case 4 -> 25;
               case 5 -> 57;
               case 6 -> 42;
               case 7 -> 60;
               case 8 -> 40;
               case 9 -> 39;
               case 10 -> 49;
               case 11 -> 47;
               case 12 -> 59;
               case 13 -> 14;
               case 14 -> 48;
               case 15 -> 45;
               case 16 -> 10;
               case 17 -> 62;
               case 18 -> 37;
               case 19 -> 19;
               case 20 -> 12;
               case 21 -> 54;
               case 22 -> 38;
               case 23 -> 50;
               case 24 -> 26;
               case 25 -> 5;
               case 26 -> 51;
               case 27 -> 41;
               case 28 -> 34;
               case 29 -> 58;
               case 30 -> 7;
               case 31 -> 35;
               case 32 -> 1;
               case 33 -> 52;
               case 34 -> 27;
               case 35 -> 31;
               case 36 -> 0;
               case 37 -> 9;
               case 38 -> 23;
               case 39 -> 24;
               case 40 -> 55;
               case 41 -> 56;
               case 42 -> 18;
               case 43 -> 15;
               case 44 -> 11;
               case 45 -> 33;
               case 46 -> 22;
               case 47 -> 2;
               case 48 -> 44;
               case 49 -> 30;
               case 50 -> 43;
               case 51 -> 21;
               case 52 -> 16;
               case 53 -> 53;
               case 54 -> 20;
               case 55 -> 4;
               case 56 -> 46;
               case 57 -> 13;
               case 58 -> 6;
               case 59 -> 36;
               case 60 -> 8;
               case 61 -> 61;
               case 62 -> 32;
               default -> 28;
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
      j[0] = "kxQu\u0001[upK:|Ku";
      j[1] = "sV\u001b{\u0002\u0012m^\u00014J\u0012wT\u0019sC\t7t\u0002t_\u0012tR\u001f";
      j[2] = void.class;
      k[2] = "java/lang/Void";
      j[3] = "?\n!=\u0013A#\u0010#a\tU3\u0013hp\r]5\u00162=\bY \u0014hϻ";
      j[4] = "\u0015,d\u001dO\f\u000b$~R,\u0018\u000f";
      j[5] = "1\th)\u0006%-\u0013ju\u001c1=\u0010!d\u00189;\u0015{)\u001d=.\u0017!ͻ";
      j[6] = int.class;
      k[6] = "java/lang/Integer";
      j[7] = "T5\u0007 V\u001bT5\u0010|Z\u0014N~\u0010bZ\u0001I\u000f@?\u000b";
      j[8] = "V'u}\u0001\u000bV'b!\r\u0004Llb?\r\u0011K\u001d7`T";
      j[9] = "\u0014bxC0>\njb\f]$\u0010`{Pl.\u0010wCMz\"\u0018jmCj\"\u0011mKZ}.\u000ewgMp";
      j[10] = boolean.class;
      k[10] = "java/lang/Boolean";
      j[11] = "'\b1!w?;\u00123}m++\u0011xli#-\u0014\"!d:!T\u0011cj()\u0016%";
      j[12] = "\\7\u001b^\u0003)@-\u0019\u0002\u0019=P.R\u0013\u001d5V+\b^\u0010,Zk\u001d\u0013\u00129@6\u0013\u0002\u0002rP)\u0015\u0015\u001f(\u001d\f1\u0019\t5]\u0006\u0013\u001e\u001f9P1\u0015\u001f\u001f";
      j[13] = "{%\t\u000bG5f3\t\u0006J |$B\t\f\u0002z+I\u000bG-";
      j[14] = "z\u0000\u0003O\u0019\u001ag\u0016\u0003B\u0014\u000f}\u0001HMR+e\nCU0\u0001|\u001f";
      j[15] = "Wb9Q4\u0005Wb.\r8\nM).\u00138\u001fJXzKo";
      j[16] = "I2=(\u0015&I2*t\u0019)Sy*j\u0019<T\b\u007f5L";
      j[17] = "`ZA\u000b:\u007f`ZVW6pz\u0011VI6e}`\u0007\u0010n ";
      j[18] = "r\u0015\u0001\u001dD\bo\u0003\u0001\u0010I\u001du\u0014J\u001f\u000f?s\u001bA\u001dD\u0010]\u000f[\u0006S\u0019W\u0013\\\u0007D\u0012~\b";
      j[19] = "\u001ds\u0001%\u000e8\u0016|\u0010jr!\u0019|\u0016&L1";
      j[20] = "\u0004\u0014o[a \u0004\u0014x\u0007m/\u001e_x\u0019m:\u0019.)@?|";
      j[21] = "$\u001dbe\u000b@8\u0007`9\u0011T(\u0004+(\u0016G.Av.\rA\"\u0001be<[>\u0002V.\rA\"\u0001b";
      j[22] = "}@\u0015henvO\u0004'\u0004`}D\u0000}";
      j[23] = "fuS`\u0010imzB/m|\u007f`@l";
      j[24] = long.class;
      k[24] = "java/lang/Long";
      j[25] = "\\!Y\u0006\rZ@;[Z\u0017NP8\u0010K\u0010]V}MM\u000b[Z=Y\u0006,JG'WF\u0018";
      j[26] = "|\u0004y\u00194\u0001`\u001e{E.\u0015p\u001d0T*\u001dv\u0018j\u0019/\u0019c\u001a0ȶ";
      j[27] = " {\u0015-Nk<a\u0017qT\u007f,b\\`Pw*g\u0006-]n&'\u0017uYp;z\\mYj8f\u0000h\u0012[9l\u001cwl\u007f,b\u0017w";
      j[28] = "\fJc6>&\u0012Byy\\:\u0015_";
      j[29] = "\r<0Mge\r<'\u0011kj\u0017w'\u000fk\u007f\u0010\u0006}R>9";
      j[30] = "Q,>pYiM6<,C}]5w=Gu[0-pBqN2wƂ";
      j[31] = "?th<X\b#nj`B\u001c3m!qE\u000f5(jdO\u0013$({kZ\u0018~CywD\t\u0013gaqO\u0011<gm~O";
      j[32] = "\tjE\u000b<i\u0002eTD^j\rl";
      j[33] = ")\tM{,b7\u0001W4Ov3L~tve:";
      j[34] = "L;\u0005\u0016'=R3\u001fYF*L?\u0010\u0003z";
      j[35] = "0D@ca6.LZ,\u00067?WWv 1";
      j[36] = "!M\u0016Y:F*B\u0007\u0016]D?I\u0007]f";
      j[37] = "\u0005\u0013^A*\u0019\u0019\t\\\u001d0\r\t\n\u0017\f7\u001e\u000fOJ\n,\u0018\u0003\u000f^A\u0016\u0019\u0007\u0003\\\u001d\u000b\t\u001e\u0015P\u0001?";
      j[38] = "\u0005\u0006Htkf\u0005\u0006_(gi\u001fM_6g|\u0018<\u000eo28";
      j[39] = "xR0i8\u001adH25\"\u000etKy$&\u0006rN#i+\u001f~\u000e\"3#\u0003d\u000e\u001e3/\u0002BT>+9";
      j[40] = "*oe\u0002p1!`tM\r)2g}\u0004";
      j[41] = "y N>\u00079y Yb\u000b6ckY|\u000b#d\u001a\b%\\a";
      j[42] = "\u0014\tifX;\b\u0013k:B/\u0018\u0010 +E<\u001eUm'G#\u001a\u0015jfO6\u0018\u001e~<C!\u0015\b \u000bE#\u0016\u001a`,o6\u0018\u001e~<C!\u0015";
      j[43] = "vQ'?c-vQ0co\"l\u001a0}o7kkf#;t";
      j[44] = "9_>!@3L\u007f5.Q|-q>%U&Y";
      j[45] = "\u0010\u001bb\u0005\tb\f\u0001`Y\u0013v\u001c\u0002+H\u0017~\u001a\u0007q\u0005\u001ag\u0016GcN\u001ac\n\u001b`\u0005\u0016x\u001b\u001ciNUZ\u0010\rpG\u001eT\u001e\u001d`L\u0014e\u0006";
      j[46] = "jA#-!\u0012v[!q;\u0006fXj`?\u000e`]0-:\nu_jб";
      j[47] = "r\u0004[\\ ml\fA\u0013Fyk\r`\\~";
      j[48] = "g\u0007\u0015 9\u000ey\u000f\u000foT\u0014a\n\u0006\"c\u0012b\b\u0010";
      j[49] = "zgSs\u0016AdoI<^A~eQ{WZ>DJ}TQqhvgHD|o@`";
      j[50] = "\u001d9d` \\\u0001#f<:H\u0011 -->@\u0017%w`3Y\u001bee+3]\u00079f`?F\u0016>o+|d\u001d/v\"7";
      j[51] = "+W\u001ec\u001eT\u0002n\u0002y\u001c\b\u0018z\u0012zW\u0019\u001fi\u0014?\n\u001f\u0004o\u0018\u007f\u001eT#~\u0005e\u0010\u0014\u0017 ";
      j[52] = "}\\hf8\u0016cTr)U\f{Q{db\nxS";
      j[53] = "e\u000561r?-\u0012pa\fk8\u0002@meb3\u0013o\r=ehNrso|3\u0003\u000b";
      j[54] = "\u0013t'\u001alz\u0012ej\u0012Tϡ)!5\u000e=}\u0016 $C5";
      j[55] = "ky\u0014\u000f\u0012u.+\u0019\u0013.5z\u007f\u0003\u0019i%\u0013'\u0007\u000e\u0015vj$@\u0004LKky\u0014\u000f\u0012u.+\u0019\u0013.";
      j[56] = ",xZFuup(WU\u0012\u0017\u0015\u000fzk\u0012-}/^B+q-\"M";
      j[57] = "\t\fAz\u0001|\u0011\u0019\u0000ph9s\u0012\u0011o\u0016kC\u0018\u001dm\u0018\u0015\b\u0002\na\u0016%\u0002\u000e\boh";
      j[58] = "!ekh\\\u0006z6\u007f5;\n,wN`_\u0018,\u000b~h\\\n8a.iZ\\A";
      j[59] = "8\u0007\u0000\u000f\u001d$dW\r\u001czQ\u0014s.=z|iP\u0004\u000bC 9]\u0017";
      j[60] = "b_JInd7IQ\u0019\u001fv?MHVDv%1\fD%wi\r\t\u001fy\u001b";
      j[61] = "l\u0002}6M\\y\u0005%6}#SgR\u000f\u0003Xv\u0005)5\u0016_.\u0005";
      j[62] = "qg\"S,}?f*\\\u0016ц\u000e&8\u0003,7w2;T.";
      j[63] = "\u0012QYL\u0018\u001a\\PQC\"čm\u0010C\u001c\u0018P\u0014\u0004@K\u001a";
      j[64] = "7!z,R\u0006(!'~.\u001b80\u001c~E\u001780D}^H0(6wB\u0019%L";
      j[65] = "YE[4PV\fS@d!B\u0006FJ !\u0010\u001aDQ \u001fU\bUDZ";
      j[66] = "]v4}\u001a3\u0001&9n}gE;:z\u0006\nR'4q\u0004`\u0002&2'}5\u0003/\"a\u00124\r(h\u001e";
      j[67] = "/\u0005aJ.tg\u0012'\u001aP.y\u0000;\u0015=\u0003x%1\u0010<\u0017v\u0015?\u001b,Ou\u000e`\u00134=\u007f\u00121\u0006P$oB<\u001a- m\u0011!vopv\u000f#\u0019n~qE\\O( m\u0004b\n:1x~";
      j[68] = "%\u0002`FH!r\u0002k[1>x\u001f4Tfi'Bo8\f+`\u0019(\b\u000f(xI";
      j[69] = "be^d,+>aTqFkb~iy=qecSy:a\u000fs\u0006i%tulWy+\u0010be^d,+>aTqF";
      j[70] = "\u0014V\u0003k\u0007c\u0015GNc?5.\u0007\u0001k\u0001%HZAkZ\\\u0010F\u0017<F:M\u0006\u0017g?";
      j[71] = "&_@1im'N\r9Qə\u001cIT717{QLf7";
      j[72] = "}\n\u0012\u001c1r|\u001b_\u0014\tǮG\u000f\u001fIl)5\u0005\u0003\u0018yM~\u001d\u0000\u0007ss;\u000f\u0011\u0012\t";
      j[73] = "\u001aX19\u001f\u0007\u0016B9yq\u0012\u0014R\nm\u0015{A\u0006yxA\u0016\u0001\u00033v\u0014{G\u0001*x\u000e\u0014F\u000f-2q";
      j[74] = "\u000b\u0003yPJ]\fA2O'X\u0002\u0001\u0003XAH\u0002\u0019,\\K#PB!@XLQL&\n'\u001a\u0017\u0012:K\u0019_\u0005\u0003/1";
      j[75] = "\rV014z\u0019Ug3F`\u001fZZf:\u0003LH;gv?I\u0013g\u000b";
      j[76] = "VU]p\u0018+WD\u0010x Ƥl\u0005\u001fpQk\u0003\u0004\u0011w\u001b";
      j[77] = "zDuZ\rXv^}\u001acJ\u007fXJ\u0003\bD\u0018\u001b?\u0011YX\u007f\\hP\u0003$!Zh\u0018\u0019\u001adHy\rc";
      j[78] = "\u0004\u0006q`gn\u0005\u0017<h_ȫ>\u0004k`#;\u0005Xoj6";
      j[79] = "oyewJFh}#o8Zo>>qTh;za*\u0004?{,d)XTr':s8";
      j[80] = "Sx7}\u0011'[x6{i.Qx;B\u0000.KsT|V-Iw*`\u0010)W\u001e";
      j[81] = "@\u0011$ \"c\n\u0002\"e[\u007f\u0017\"=6=b5\b$#[!N\u00062$4 @\u0001x[";
      j[82] = "~\u0016%'iPr@r\"\u0017\u0015\u007f\u001at|m\th\u001dmq{+g\u0004\u001f'y\u0016`\r`ro\r0|$ro\u0000\u007f\u0003qdtP\u000e";
      j[83] = "\\M\\\u0010yUPWTP\u0017BYMRIvOE+@ApFGA\u0010@v\u0010>\u0014\u0011IfVQ\u0015\u001fN,)";
      j[84] = "?jN\u0019w\u0010>m\u0011\u000b\u001b\u0005%hF\u0001`h2tH\nb\u0002buN\\\u001bWc|^\u001atVm{\u0014e";
      j[85] = "\\\u001edr-\\\t\b\u007f\"\\@\n\u0001Gq #Y\u0013&pl\u001f\\Hz\u001c";
      j[86] = "\u001fa2\u0017C\u0015\u001ep\u007f\u001f{ҋ%5!\u0006\u0015[Z`7\u001dE";
      j[87] = "!\u007f/Pz} nbXBы\u001br4Kr,g~.C2";
      j[88] = "cRwm9\u000bdV1uK\u0017c\u0015,k'%7Qs0tru\r'|&\u00116\u0017,<KKv\u0006>vu\u000ed\u0017+\f";
      j[89] = "5\u0019CsD\u0016?\u0015A}:H)\bVdF&5\u0019CsD\u0016?\u0015A}:[.\u0002S4S\u0016tI\u000e\rAM>\fM=KA<\u00023";
      j[90] = "\u0004e@,\u00150Py@`r3\fk\u007f5\u0016!\f\u0017O=\u00153\u0018}\u001f<\u0013ea";
      j[91] = "_}<5\"{Z\"7g\u001alU9qj`{~'jMgr\\@bj}yA*2k{/8.mluoR~lj#\u0016";
      j[92] = "S\u0011\u00189?S\u0004\u0011\u0013$FL\u000e\fL+\u0011\u001bP[\u0014G/Z\u0013^N:<F\u0003\n";
      j[93] = "Jc)\u0007\u0011\b\u0018zrJh\u001b\u0005orK,\u0011\u001cz\u0014\u0006\u0016\u0011\u0000{iL\u0005\u0017E\u0002";
      j[94] = "CT6Z!!PH&\u000eG9GP*\u0002+\u000b\u0017\u001crXGc\u0015E;\u001a(b\u001bBqe";
      j[95] = "\u0011\u000f}RQBE\f0Q#ǿ*IxV\u0018\u0012SJ?\\A/";
      j[96] = "UvGxU\u0000]vG\u007f%\u0005_iXDK\u0002Uv].\u001b\u0003S $";
      j[97] = "\u001b=p\u0001\\[\u0011!!\u00148L\u001c1,\u0003T~OptT\u0000)\u0012/|^G\u0015\u000e?&_8";
      j[98] = "\u0004bEGNcA0H[r<\u001a|qU\u0016 \u0011\u0000\u0013E\bfAy\u0010\u0002\u0002?|";
      j[99] = "u \u00161\u0014\u0010!<\u0016}s\u0013}.4,\u0002|~3\u0010.\n\u0016.2\u0016xs";
      j[100] = "dT9O\b#,Ds\u0017vexJh\b\nro~d\u000f\n~sJrs\u0004n(Jl\u0010\u0018m\u007fX\tJ\u000epg_7\u000f\u001car%";
      j[101] = "\r\u001f(\u0015swZ\u001f#\b\nc\\\u0013x\ffQ\bR$Q\n9\u000e\u0006i\u0014e8\u0000\u0001#k";
      j[102] = "F\u0018|o\u001dJN\u0018|hmIH\fY>\u001dU!H :\u001cVNI.=V)";
      j[103] = "Pr=0DZU)a\\\u0015\u001a\u0003kn \u0013\u001cnvh?H\u0016\r~h?Of";
      j[104] = "\u001eb\\\u00029V\u001fs\u0011\n\u0001\u008c$`F\u0002}\u0003\u001f<B\bh";
      j[105] = "}Q`Q\r\u007f/H;\u001ct`7w%\f\u0012\u0001s\u000f4\u0010\u000bnr\u00013Zt";
      j[106] = "7>+(\u0014\u001a2ewDJAs\u0010x/D&0ej~XAw2+$$\u001fq2c>\u001aZc#vD";
      j[107] = "]\u001b7v ?\b\r,&Q8\u001b\tOv0'\t\f%&1!_u!y6/\u001f\u001fqx0yf\u001b.\u007f>9\fK/yh@";
      j[108] = "lMRQ;Nm\\\u001fY\u0003ΑV\u0019A@m\u0000)LW[=";
      j[109] = "\u001e\u000e\u0007<T6J\rJ?&Җ%H\u00028\u001df\\KE2D[";
      j[110] = "t-\u0002~4T#{Q2\tEfk\u0011#oRGp\u000e#LO\u007fu\n5\tN$v\u0014'wRbr\nN";
      j[111] = "ib\u000ej\u001agex\u0006*trgh|4\u0015|d}\u0016d\u0014z2\u0004Ce\u001djtkBk\u001a \u000b";
      j[112] = "\u0011qG3\u0001\u000b\u0002mWgg\u0018\u0019d_`0MI5\u0007\f\r\u0011@p\u0002s\n\u0006Eq";
      j[113] = "*\f]+\t\u001f`\u001f[np\u000fk\u001fQ-\f\u000f\u001b\u001eC-L\u000ee\u000fB9\bb\"\nU\"\n\\g\u0018D7p";
      j[114] = "\u0013/v\u0002^i\u0012()\u00102V-\f\u0017\u001dMp\f<o\u001cJ/\u001e";
      j[115] = "sD\u0007xh\u0016rUJpPӓIA\n-5M;K\u0016| )pS\u0015c*\u00175A\u0004vP";
      j[116] = ".kP).,)|U(\u00176)p\b7{\u0004x<Ra)S)7S1e*.3\u0015)\u0017";
      j[117] = "k\u000fpJ}^wVqX\u000f\u0015\u0017\u0017dXqG'\u001dhZ\u007f9l\u0007\u007fVq\tf\u000b}X\u000f";
      j[118] = "\f\u0001O\u00030hI\u0006HZ\toXyM\u00169tJ\b\u001a\u00162i";
      j[119] = "\"\u000e2??z*\u000e39Gi.\f,3\u0000yG\bn98~9\u0014(=&\u0017\"\u000e2??z*\u000e39G";
      j[120] = "y\u0007tA9)x\u0000+SU\u0010\\xvB4-v\u0000wEk?";
      j[121] = "\u0019\u0005G\u001c8bQ\u0012\u0001LF8O\u0000\u001dC+\u0016D\u0018\u0017Z'2R0\u0006_F3YB\u001fD49E\u0013\n ?7\u0013A\u001aK6<M\u001bz\u0019>6[\u0004D\\,'N~";
      j[122] = "\u0013th\u0003}fPncC\u0010`\u0005lc\u0014|RT+?L)\u0005\u0013{s\rn5\u0019wq\u0003\u0010y\u0015k~Ibc\u0005`~s";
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
               var12 = D(1576096487715097L, 0L);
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
               var23 = D(1576096487715097L, 0L);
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
               var23 = D(1576096487715097L, 0L);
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
         if (var8 != 198 && var8 != 'C' && var8 != 165 && var8 != 'J') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'B') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 230) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 198) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'C') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 165) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_425F2B" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
