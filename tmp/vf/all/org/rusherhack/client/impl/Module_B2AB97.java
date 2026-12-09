package org.rusherhack.client.impl;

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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_243;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_B2AB97 extends ToggleableModule {
   private final BooleanSetting ƒ;
   private final BooleanSetting ӛ;
   private final BooleanSetting յ;
   private final BooleanSetting Җ;
   private final ColorSetting Ы;
   private final NumberSetting<Float> ή;
   private final NumberSetting<Float> ξ;
   private final BooleanSetting ϩ;
   private final EnumSetting<Enum_0B538F> Ӵ;
   private final BooleanSetting ս;
   private final BooleanSetting m;
   private static final long a = C_D10D50.a(3409684644335048402L, -8443519351296520668L, MethodHandles.lookup().lookupClass()).a(187913595639492L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[191];
   private static final String[] k = new String[191];

   private HashMap<Waypoint, class_243> Ќ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_B2AB97.a J
      // 003: ldc2_w 25412676182375
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 5
      // 00b: new java/util/HashMap
      // 00e: dup
      // 00f: invokespecial java/util/HashMap.<init> ()V
      // 012: astore 8
      // 014: ldc2_w -8914015331730265849
      // 017: lload 1
      // 018: pop2
      // 019: pop2
      // 01a: getstatic org/rusherhack/client/impl/C_A3BEC9.ѣ Lorg/rusherhack/client/impl/C_A3BEC9;
      // 01d: ldc2_w -8917103593133825452
      // 020: lload 1
      // 021: pop2
      // 022: pop2
      // 023: invokevirtual org/rusherhack/client/impl/C_A3BEC9.getServerIP ()Ljava/lang/String;
      // 026: astore 0
      // 027: ldc2_w -8901458443179642122
      // 02a: lload 1
      // 02b: pop2
      // 02c: pop2
      // 02d: getstatic org/rusherhack/client/џ.π Lorg/rusherhack/client/џ;
      // 030: ldc2_w -8901410464896512658
      // 033: lload 1
      // 034: pop2
      // 035: pop2
      // 036: invokevirtual org/rusherhack/client/C_D4316F.Ǿ ()Lorg/rusherhack/client/impl/C_74E8E5;
      // 039: aload 0
      // 03a: ldc2_w -8913348218093900234
      // 03d: lload 1
      // 03e: pop2
      // 03f: pop2
      // 040: checkcast java/lang/String
      // 043: invokevirtual org/rusherhack/client/impl/C_74E8E5.getWaypointsForServer (Ljava/lang/String;)Ljava/util/List;
      // 046: astore 0
      // 047: ldc2_w -8900023431176180688
      // 04a: lload 1
      // 04b: pop2
      // 04c: pop2
      // 04d: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 050: ldc2_w -8899847866329480766
      // 053: lload 1
      // 054: pop2
      // 055: pop2
      // 056: invokestatic org/rusherhack/client/api/utils/objects/Dimension.getLoaded ()Lorg/rusherhack/client/api/utils/objects/Dimension;
      // 059: astore 7
      // 05b: astore 3
      // 05c: aload 0
      // 05d: ldc2_w -8915957511185585560
      // 060: lload 1
      // 061: pop2
      // 062: pop2
      // 063: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 068: astore 0
      // 069: aload 0
      // 06a: ldc2_w -8900438624605452384
      // 06d: lload 1
      // 06e: pop2
      // 06f: pop2
      // 070: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 075: ifeq 2a5
      // 078: aload 0
      // 079: ldc2_w -8900771847781462190
      // 07c: lload 1
      // 07d: pop2
      // 07e: pop2
      // 07f: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 084: checkcast org/rusherhack/client/api/system/waypoint/Waypoint
      // 087: dup
      // 088: astore 6
      // 08a: ldc2_w -8902120081549152999
      // 08d: lload 1
      // 08e: pop2
      // 08f: pop2
      // 090: invokevirtual org/rusherhack/client/api/system/waypoint/Waypoint.isEnabled ()Z
      // 093: aload 3
      // 094: ifnull 0c6
      // 097: ifne 0bb
      // 09a: goto 0aa
      // 09d: ldc2_w -8899626850796508017
      // 0a0: lload 1
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: checkcast net/minecraft/class_151
      // 0a6: invokestatic org/rusherhack/client/impl/Module_B2AB97.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a9: athrow
      // 0aa: aload 0
      // 0ab: goto 06a
      // 0ae: ldc2_w -8899626850796508017
      // 0b1: lload 1
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: checkcast net/minecraft/class_151
      // 0b7: invokestatic org/rusherhack/client/impl/Module_B2AB97.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ba: athrow
      // 0bb: aload 7
      // 0bd: ldc2_w -8901292516746363544
      // 0c0: lload 1
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: invokevirtual org/rusherhack/client/api/utils/objects/Dimension.isEnd ()Z
      // 0c6: aload 3
      // 0c7: ifnull 113
      // 0ca: ifeq 104
      // 0cd: goto 0dd
      // 0d0: ldc2_w -8899626850796508017
      // 0d3: lload 1
      // 0d4: pop2
      // 0d5: pop2
      // 0d6: checkcast net/minecraft/class_151
      // 0d9: invokestatic org/rusherhack/client/impl/Module_B2AB97.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0dc: athrow
      // 0dd: aload 6
      // 0df: ldc2_w -8914118702515682484
      // 0e2: lload 1
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: invokevirtual org/rusherhack/client/api/system/waypoint/Waypoint.getDimension ()Lorg/rusherhack/client/api/utils/objects/Dimension;
      // 0e8: ldc2_w -8901292516746363544
      // 0eb: lload 1
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: invokevirtual org/rusherhack/client/api/utils/objects/Dimension.isEnd ()Z
      // 0f1: ifeq 069
      // 0f4: goto 104
      // 0f7: ldc2_w -8899626850796508017
      // 0fa: lload 1
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: checkcast net/minecraft/class_151
      // 100: invokestatic org/rusherhack/client/impl/Module_B2AB97.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 103: athrow
      // 104: aload 7
      // 106: ldc2_w -8901292516746363544
      // 109: lload 1
      // 10a: pop2
      // 10b: pop2
      // 10c: invokevirtual org/rusherhack/client/api/utils/objects/Dimension.isEnd ()Z
      // 10f: aload 3
      // 110: ifnull 075
      // 113: aload 3
      // 114: ifnull 162
      // 117: ifne 176
      // 11a: goto 12a
      // 11d: ldc2_w -8899626850796508017
      // 120: lload 1
      // 121: pop2
      // 122: pop2
      // 123: checkcast net/minecraft/class_151
      // 126: invokestatic org/rusherhack/client/impl/Module_B2AB97.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 129: athrow
      // 12a: aload 6
      // 12c: aload 3
      // 12d: ifnull 178
      // 130: goto 140
      // 133: ldc2_w -8899626850796508017
      // 136: lload 1
      // 137: pop2
      // 138: pop2
      // 139: checkcast net/minecraft/class_151
      // 13c: invokestatic org/rusherhack/client/impl/Module_B2AB97.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13f: athrow
      // 140: ldc2_w -8914118702515682484
      // 143: lload 1
      // 144: pop2
      // 145: pop2
      // 146: invokevirtual org/rusherhack/client/api/system/waypoint/Waypoint.getDimension ()Lorg/rusherhack/client/api/utils/objects/Dimension;
      // 149: ldc2_w -8901292516746363544
      // 14c: lload 1
      // 14d: pop2
      // 14e: pop2
      // 14f: invokevirtual org/rusherhack/client/api/utils/objects/Dimension.isEnd ()Z
      // 152: goto 162
      // 155: ldc2_w -8899626850796508017
      // 158: lload 1
      // 159: pop2
      // 15a: pop2
      // 15b: checkcast net/minecraft/class_151
      // 15e: invokestatic org/rusherhack/client/impl/Module_B2AB97.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 161: athrow
      // 162: ifeq 176
      // 165: aload 0
      // 166: goto 06a
      // 169: ldc2_w -8899626850796508017
      // 16c: lload 1
      // 16d: pop2
      // 16e: pop2
      // 16f: checkcast net/minecraft/class_151
      // 172: invokestatic org/rusherhack/client/impl/Module_B2AB97.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 175: athrow
      // 176: aload 6
      // 178: dup
      // 179: ldc2_w -8915098195325726991
      // 17c: lload 1
      // 17d: pop2
      // 17e: pop2
      // 17f: invokevirtual org/rusherhack/client/api/system/waypoint/Waypoint.getPos ()Lnet/minecraft/class_243;
      // 182: astore 4
      // 184: ldc2_w -8914118702515682484
      // 187: lload 1
      // 188: pop2
      // 189: pop2
      // 18a: invokevirtual org/rusherhack/client/api/system/waypoint/Waypoint.getDimension ()Lorg/rusherhack/client/api/utils/objects/Dimension;
      // 18d: ldc2_w -8900492690507951286
      // 190: lload 1
      // 191: pop2
      // 192: pop2
      // 193: invokevirtual org/rusherhack/client/api/utils/objects/Dimension.isOverworld ()Z
      // 196: aload 3
      // 197: ifnull 22a
      // 19a: ifeq 216
      // 19d: goto 1ad
      // 1a0: ldc2_w -8899626850796508017
      // 1a3: lload 1
      // 1a4: pop2
      // 1a5: pop2
      // 1a6: checkcast net/minecraft/class_151
      // 1a9: invokestatic org/rusherhack/client/impl/Module_B2AB97.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ac: athrow
      // 1ad: aload 7
      // 1af: ldc2_w -8899511975039354100
      // 1b2: lload 1
      // 1b3: pop2
      // 1b4: pop2
      // 1b5: invokevirtual org/rusherhack/client/api/utils/objects/Dimension.isNether ()Z
      // 1b8: aload 3
      // 1b9: ifnull 22a
      // 1bc: goto 1cc
      // 1bf: ldc2_w -8899626850796508017
      // 1c2: lload 1
      // 1c3: pop2
      // 1c4: pop2
      // 1c5: checkcast net/minecraft/class_151
      // 1c8: invokestatic org/rusherhack/client/impl/Module_B2AB97.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1cb: athrow
      // 1cc: ifeq 216
      // 1cf: goto 1df
      // 1d2: ldc2_w -8899626850796508017
      // 1d5: lload 1
      // 1d6: pop2
      // 1d7: pop2
      // 1d8: checkcast net/minecraft/class_151
      // 1db: invokestatic org/rusherhack/client/impl/Module_B2AB97.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1de: athrow
      // 1df: new net/minecraft/class_243
      // 1e2: dup
      // 1e3: aload 4
      // 1e5: ldc2_w -8915469198661368597
      // 1e8: lload 1
      // 1e9: pop2
      // 1ea: pop2
      // 1eb: getfield net/minecraft/class_243.field_1352 D
      // 1ee: ldc2_w 8.0
      // 1f1: ddiv
      // 1f2: aload 4
      // 1f4: ldc2_w -8902237674034510982
      // 1f7: lload 1
      // 1f8: pop2
      // 1f9: pop2
      // 1fa: getfield net/minecraft/class_243.field_1351 D
      // 1fd: aload 4
      // 1ff: ldc2_w -8900291661624112173
      // 202: lload 1
      // 203: pop2
      // 204: pop2
      // 205: getfield net/minecraft/class_243.field_1350 D
      // 208: ldc2_w 8.0
      // 20b: ddiv
      // 20c: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 20f: astore 4
      // 211: aload 8
      // 213: goto 293
      // 216: aload 6
      // 218: ldc2_w -8914118702515682484
      // 21b: lload 1
      // 21c: pop2
      // 21d: pop2
      // 21e: invokevirtual org/rusherhack/client/api/system/waypoint/Waypoint.getDimension ()Lorg/rusherhack/client/api/utils/objects/Dimension;
      // 221: ldc2_w -8899511975039354100
      // 224: lload 1
      // 225: pop2
      // 226: pop2
      // 227: invokevirtual org/rusherhack/client/api/utils/objects/Dimension.isNether ()Z
      // 22a: aload 3
      // 22b: ifnull 25c
      // 22e: ifeq 291
      // 231: goto 241
      // 234: ldc2_w -8899626850796508017
      // 237: lload 1
      // 238: pop2
      // 239: pop2
      // 23a: checkcast net/minecraft/class_151
      // 23d: invokestatic org/rusherhack/client/impl/Module_B2AB97.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 240: athrow
      // 241: aload 7
      // 243: ldc2_w -8900492690507951286
      // 246: lload 1
      // 247: pop2
      // 248: pop2
      // 249: invokevirtual org/rusherhack/client/api/utils/objects/Dimension.isOverworld ()Z
      // 24c: goto 25c
      // 24f: ldc2_w -8899626850796508017
      // 252: lload 1
      // 253: pop2
      // 254: pop2
      // 255: checkcast net/minecraft/class_151
      // 258: invokestatic org/rusherhack/client/impl/Module_B2AB97.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 25b: athrow
      // 25c: ifeq 291
      // 25f: new net/minecraft/class_243
      // 262: dup
      // 263: aload 4
      // 265: ldc2_w -8915469198661368597
      // 268: lload 1
      // 269: pop2
      // 26a: pop2
      // 26b: getfield net/minecraft/class_243.field_1352 D
      // 26e: ldc2_w 8.0
      // 271: dmul
      // 272: aload 4
      // 274: ldc2_w -8902237674034510982
      // 277: lload 1
      // 278: pop2
      // 279: pop2
      // 27a: getfield net/minecraft/class_243.field_1351 D
      // 27d: aload 4
      // 27f: ldc2_w -8900291661624112173
      // 282: lload 1
      // 283: pop2
      // 284: pop2
      // 285: getfield net/minecraft/class_243.field_1350 D
      // 288: ldc2_w 8.0
      // 28b: dmul
      // 28c: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 28f: astore 4
      // 291: aload 8
      // 293: aload 6
      // 295: aload 4
      // 297: ldc2_w -8901120440082280761
      // 29a: lload 1
      // 29b: pop2
      // 29c: pop2
      // 29d: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 2a0: pop
      // 2a1: aload 0
      // 2a2: goto 06a
      // 2a5: aload 8
      // 2a7: areturn
   }

   @Subscribe
   private void b(EventRender3D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_B2AB97.a J
      // 003: ldc2_w 130998098523360
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 1295809566750980535
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Ɛ.ʰ ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w 1282548381772473987
      // 01b: lload 2
      // 01c: invokedynamic ì (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: dup
      // 022: astore 0
      // 023: ldc2_w 1280538790932811423
      // 026: lload 2
      // 027: pop2
      // 028: pop2
      // 029: invokevirtual java/util/HashMap.isEmpty ()Z
      // 02c: ifeq 03a
      // 02f: return
      // 030: ldc2_w 1295150688960477448
      // 033: lload 2
      // 034: invokedynamic c (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: athrow
      // 03a: aload 1
      // 03b: ldc2_w 1280089623392749319
      // 03e: lload 2
      // 03f: pop2
      // 040: pop2
      // 041: invokevirtual org/rusherhack/client/api/events/render/EventRender3D.getRenderer ()Lorg/rusherhack/client/api/render/IRenderer3D;
      // 044: astore 6
      // 046: ldc2_w 1281360853945321393
      // 049: lload 2
      // 04a: pop2
      // 04b: pop2
      // 04c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 04f: ldc2_w 1294924431714590181
      // 052: lload 2
      // 053: pop2
      // 054: pop2
      // 055: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 058: ldc2_w 1281159845331204285
      // 05b: lload 2
      // 05c: pop2
      // 05d: pop2
      // 05e: invokevirtual net/minecraft/class_315.method_42503 ()Lnet/minecraft/class_7172;
      // 061: ldc2_w 1295252702246182609
      // 064: lload 2
      // 065: pop2
      // 066: pop2
      // 067: invokevirtual net/minecraft/class_7172.method_41753 ()Ljava/lang/Object;
      // 06a: checkcast java/lang/Integer
      // 06d: ldc2_w 1282866566189441093
      // 070: lload 2
      // 071: pop2
      // 072: pop2
      // 073: invokevirtual java/lang/Integer.intValue ()I
      // 076: istore 7
      // 078: aload 0
      // 079: aload 6
      // 07b: aload 1
      // 07c: ldc2_w 1293339470474164286
      // 07f: lload 2
      // 080: pop2
      // 081: pop2
      // 082: invokevirtual org/rusherhack/client/api/events/render/EventRender3D.getMatrixStack ()Lnet/minecraft/class_4587;
      // 085: ldc2_w 1295591373821123482
      // 088: lload 2
      // 089: pop2
      // 08a: pop2
      // 08b: checkcast net/minecraft/class_4587
      // 08e: invokeinterface org/rusherhack/client/api/render/IRenderer3D.begin (Lnet/minecraft/class_4587;)V 2
      // 093: ldc2_w 1279687365923620384
      // 096: lload 2
      // 097: pop2
      // 098: pop2
      // 099: invokevirtual java/util/HashMap.entrySet ()Ljava/util/Set;
      // 09c: ldc2_w 1296163517339741711
      // 09f: lload 2
      // 0a0: pop2
      // 0a1: pop2
      // 0a2: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 0a7: astore 1
      // 0a8: aload 1
      // 0a9: ldc2_w 1295956984034513447
      // 0ac: lload 2
      // 0ad: pop2
      // 0ae: pop2
      // 0af: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0b4: ifeq 39e
      // 0b7: aload 1
      // 0b8: ldc2_w 1296327581445511893
      // 0bb: lload 2
      // 0bc: pop2
      // 0bd: pop2
      // 0be: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0c3: checkcast java/util/Map$Entry
      // 0c6: dup
      // 0c7: astore 0
      // 0c8: ldc2_w 1282652388144791990
      // 0cb: lload 2
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 0d3: checkcast org/rusherhack/client/api/system/waypoint/Waypoint
      // 0d6: pop
      // 0d7: aload 0
      // 0d8: ldc2_w 1296550315515361259
      // 0db: lload 2
      // 0dc: pop2
      // 0dd: pop2
      // 0de: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 0e3: checkcast net/minecraft/class_243
      // 0e6: astore 0
      // 0e7: aload 4
      // 0e9: ifnull 3ab
      // 0ec: aload 5
      // 0ee: ldc2_w 1296879769421473122
      // 0f1: lload 2
      // 0f2: invokedynamic y (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: ldc2_w 1280674024264311143
      // 0fa: lload 2
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 100: checkcast java/lang/Boolean
      // 103: ldc2_w 1293630780802988370
      // 106: lload 2
      // 107: pop2
      // 108: pop2
      // 109: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 10c: ifeq 18c
      // 10f: goto 11c
      // 112: ldc2_w 1295150688960477448
      // 115: lload 2
      // 116: invokedynamic c (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: athrow
      // 11c: aload 6
      // 11e: aload 0
      // 11f: ldc2_w 1279730136886006124
      // 122: lload 2
      // 123: pop2
      // 124: pop2
      // 125: getfield net/minecraft/class_243.field_1352 D
      // 128: ldc2_w 0.3
      // 12b: dsub
      // 12c: aload 0
      // 12d: ldc2_w 1293525096882460413
      // 130: lload 2
      // 131: pop2
      // 132: pop2
      // 133: getfield net/minecraft/class_243.field_1351 D
      // 136: aload 0
      // 137: ldc2_w 1296104148733763156
      // 13a: lload 2
      // 13b: pop2
      // 13c: pop2
      // 13d: getfield net/minecraft/class_243.field_1350 D
      // 140: ldc2_w 0.3
      // 143: dsub
      // 144: ldc2_w 2.0
      // 147: ldc2_w 0.6
      // 14a: dup2_x2
      // 14b: bipush 5
      // 14c: bipush 3
      // 14d: ishr
      // 14e: bipush 1
      // 14f: dup
      // 150: pop2
      // 151: bipush 2
      // 152: bipush 3
      // 153: ixor
      // 154: dup
      // 155: dup
      // 156: pop2
      // 157: aload 5
      // 159: ldc2_w 1282820214453036549
      // 15c: lload 2
      // 15d: invokedynamic y (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: ldc2_w 1280953144997172254
      // 165: lload 2
      // 166: pop2
      // 167: pop2
      // 168: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 16b: ldc2_w 1282086685110257386
      // 16e: lload 2
      // 16f: pop2
      // 170: pop2
      // 171: invokevirtual java/awt/Color.getRGB ()I
      // 174: ldc2_w 1292865239967516518
      // 177: lload 2
      // 178: pop2
      // 179: pop2
      // 17a: invokeinterface org/rusherhack/client/api/render/IRenderer3D.drawBox (DDDDDDZZI)V 16
      // 17f: goto 18c
      // 182: ldc2_w 1295150688960477448
      // 185: lload 2
      // 186: invokedynamic c (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: athrow
      // 18c: ldc2_w 1281360853945321393
      // 18f: lload 2
      // 190: pop2
      // 191: pop2
      // 192: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 195: ldc2_w 1279216787314455094
      // 198: lload 2
      // 199: pop2
      // 19a: pop2
      // 19b: getfield net/minecraft/class_310.field_1773 Lnet/minecraft/class_757;
      // 19e: ldc2_w 1283474832483862498
      // 1a1: lload 2
      // 1a2: pop2
      // 1a3: pop2
      // 1a4: invokevirtual net/minecraft/class_757.method_19418 ()Lnet/minecraft/class_4184;
      // 1a7: ldc2_w 1282385845080135395
      // 1aa: lload 2
      // 1ab: pop2
      // 1ac: pop2
      // 1ad: invokevirtual net/minecraft/class_4184.method_71156 ()Lnet/minecraft/class_243;
      // 1b0: dup
      // 1b1: astore 8
      // 1b3: aload 0
      // 1b4: ldc2_w 1293710593823694959
      // 1b7: lload 2
      // 1b8: pop2
      // 1b9: pop2
      // 1ba: checkcast net/minecraft/class_243
      // 1bd: invokevirtual net/minecraft/class_243.method_1022 (Lnet/minecraft/class_243;)D
      // 1c0: dstore 9
      // 1c2: iload 7
      // 1c4: i2f
      // 1c5: iload 7
      // 1c7: i2f
      // 1c8: ldc_w 8.0
      // 1cb: fdiv
      // 1cc: fsub
      // 1cd: ldc_w 16.0
      // 1d0: fmul
      // 1d1: f2d
      // 1d2: dstore 11
      // 1d4: dload 9
      // 1d6: dload 11
      // 1d8: dcmpl
      // 1d9: aload 4
      // 1db: ifnull 25e
      // 1de: ifle 23e
      // 1e1: goto 1ee
      // 1e4: ldc2_w 1295150688960477448
      // 1e7: lload 2
      // 1e8: invokedynamic c (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: athrow
      // 1ee: aload 0
      // 1ef: aload 8
      // 1f1: ldc2_w 1295882244894915789
      // 1f4: lload 2
      // 1f5: pop2
      // 1f6: pop2
      // 1f7: checkcast net/minecraft/class_243
      // 1fa: invokevirtual net/minecraft/class_243.method_1020 (Lnet/minecraft/class_243;)Lnet/minecraft/class_243;
      // 1fd: ldc2_w 1279850033673577133
      // 200: lload 2
      // 201: pop2
      // 202: pop2
      // 203: invokevirtual net/minecraft/class_243.method_1029 ()Lnet/minecraft/class_243;
      // 206: astore 9
      // 208: aload 8
      // 20a: aload 9
      // 20c: ldc2_w 1279730136886006124
      // 20f: lload 2
      // 210: pop2
      // 211: pop2
      // 212: getfield net/minecraft/class_243.field_1352 D
      // 215: dload 11
      // 217: dmul
      // 218: aload 9
      // 21a: ldc2_w 1293525096882460413
      // 21d: lload 2
      // 21e: pop2
      // 21f: pop2
      // 220: getfield net/minecraft/class_243.field_1351 D
      // 223: dload 11
      // 225: dmul
      // 226: aload 9
      // 228: ldc2_w 1296104148733763156
      // 22b: lload 2
      // 22c: pop2
      // 22d: pop2
      // 22e: getfield net/minecraft/class_243.field_1350 D
      // 231: dload 11
      // 233: dmul
      // 234: ldc2_w 1293381450874717324
      // 237: lload 2
      // 238: pop2
      // 239: pop2
      // 23a: invokevirtual net/minecraft/class_243.method_1031 (DDD)Lnet/minecraft/class_243;
      // 23d: astore 0
      // 23e: aload 5
      // 240: ldc2_w 1296972188687902559
      // 243: lload 2
      // 244: invokedynamic y (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: ldc2_w 1280674024264311143
      // 24c: lload 2
      // 24d: pop2
      // 24e: pop2
      // 24f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 252: checkcast java/lang/Boolean
      // 255: ldc2_w 1293630780802988370
      // 258: lload 2
      // 259: pop2
      // 25a: pop2
      // 25b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 25e: aload 4
      // 260: ifnull 2ec
      // 263: ifeq 2ba
      // 266: goto 273
      // 269: ldc2_w 1295150688960477448
      // 26c: lload 2
      // 26d: invokedynamic c (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 272: athrow
      // 273: aload 6
      // 275: ldc2_w 1294791771704218436
      // 278: lload 2
      // 279: pop2
      // 27a: pop2
      // 27b: invokestatic org/rusherhack/client/impl/җ.ձ ()Lnet/minecraft/class_243;
      // 27e: aload 0
      // 27f: aload 5
      // 281: ldc2_w 1282820214453036549
      // 284: lload 2
      // 285: invokedynamic y (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28a: ldc2_w 1280953144997172254
      // 28d: lload 2
      // 28e: pop2
      // 28f: pop2
      // 290: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 293: ldc2_w 1282086685110257386
      // 296: lload 2
      // 297: pop2
      // 298: pop2
      // 299: invokevirtual java/awt/Color.getRGB ()I
      // 29c: ldc2_w 1280623994550166800
      // 29f: lload 2
      // 2a0: pop2
      // 2a1: pop2
      // 2a2: checkcast net/minecraft/class_243
      // 2a5: checkcast net/minecraft/class_243
      // 2a8: invokeinterface org/rusherhack/client/api/render/IRenderer3D.drawLine (Lnet/minecraft/class_243;Lnet/minecraft/class_243;I)V 4
      // 2ad: goto 2ba
      // 2b0: ldc2_w 1295150688960477448
      // 2b3: lload 2
      // 2b4: invokedynamic c (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b9: athrow
      // 2ba: aload 5
      // 2bc: aload 4
      // 2be: ifnull 2f1
      // 2c1: ldc2_w 1292924791698348125
      // 2c4: lload 2
      // 2c5: invokedynamic y (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ca: ldc2_w 1280674024264311143
      // 2cd: lload 2
      // 2ce: pop2
      // 2cf: pop2
      // 2d0: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2d3: checkcast java/lang/Boolean
      // 2d6: ldc2_w 1293630780802988370
      // 2d9: lload 2
      // 2da: pop2
      // 2db: pop2
      // 2dc: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 2df: goto 2ec
      // 2e2: ldc2_w 1295150688960477448
      // 2e5: lload 2
      // 2e6: invokedynamic c (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2eb: athrow
      // 2ec: ifeq 0a8
      // 2ef: aload 5
      // 2f1: aload 0
      // 2f2: dup
      // 2f3: ldc2_w 1279730136886006124
      // 2f6: lload 2
      // 2f7: pop2
      // 2f8: pop2
      // 2f9: getfield net/minecraft/class_243.field_1352 D
      // 2fc: dstore 9
      // 2fe: ldc2_w 1282446931261174778
      // 301: lload 2
      // 302: pop2
      // 303: pop2
      // 304: invokestatic org/rusherhack/client/api/utils/WorldUtils.getMinY ()I
      // 307: i2d
      // 308: dstore 11
      // 30a: ldc2_w 1296104148733763156
      // 30d: lload 2
      // 30e: pop2
      // 30f: pop2
      // 310: getfield net/minecraft/class_243.field_1350 D
      // 313: dstore 13
      // 315: ldc2_w 1281360853945321393
      // 318: lload 2
      // 319: pop2
      // 31a: pop2
      // 31b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 31e: ldc2_w 1280181748555734677
      // 321: lload 2
      // 322: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 327: ldc2_w 1283168732289695555
      // 32a: lload 2
      // 32b: invokedynamic ì (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 330: i2d
      // 331: dstore 15
      // 333: ldc2_w 1282820214453036549
      // 336: lload 2
      // 337: invokedynamic y (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33c: ldc2_w 1280953144997172254
      // 33f: lload 2
      // 340: pop2
      // 341: pop2
      // 342: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 345: sipush 1288
      // 348: ldc2_w 4387424856061732441
      // 34b: lload 2
      // 34c: lxor
      // 34d: invokedynamic a (IJ)I bsm=org/rusherhack/client/impl/Module_B2AB97.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 352: bipush 1
      // 353: dup
      // 354: pop2
      // 355: ldc2_w 1281252548151965123
      // 358: lload 2
      // 359: pop2
      // 35a: pop2
      // 35b: checkcast java/awt/Color
      // 35e: invokestatic org/rusherhack/core/utils/ColorUtils.transparency (Ljava/awt/Color;I)Ljava/awt/Color;
      // 361: astore 0
      // 362: aload 6
      // 364: dload 9
      // 366: ldc2_w 0.1
      // 369: dsub
      // 36a: dload 11
      // 36c: dload 13
      // 36e: ldc2_w 0.1
      // 371: dsub
      // 372: dload 15
      // 374: ldc2_w 0.2
      // 377: dup2_x2
      // 378: bipush 1
      // 379: dup
      // 37a: pop2
      // 37b: bipush 3
      // 37c: bipush 3
      // 37d: ixor
      // 37e: bipush 3
      // 37f: bipush 1
      // 380: ishr
      // 381: dup_x1
      // 382: dup
      // 383: pop2
      // 384: aload 0
      // 385: ldc2_w 1282086685110257386
      // 388: lload 2
      // 389: pop2
      // 38a: pop2
      // 38b: invokevirtual java/awt/Color.getRGB ()I
      // 38e: ldc2_w 1292865239967516518
      // 391: lload 2
      // 392: pop2
      // 393: pop2
      // 394: invokeinterface org/rusherhack/client/api/render/IRenderer3D.drawBox (DDDDDDZZI)V 16
      // 399: aload 4
      // 39b: ifnonnull 0a8
      // 39e: aload 6
      // 3a0: ldc2_w 1280432334181555074
      // 3a3: lload 2
      // 3a4: pop2
      // 3a5: pop2
      // 3a6: invokeinterface org/rusherhack/client/api/render/IRenderer3D.end ()V 1
      // 3ab: return
   }

   @Subscribe
   private void η(EventRender2D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_B2AB97.a J
      // 003: ldc2_w 46237737922409
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 5364630235368120894
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Ɛ.ʰ ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: aload 4
      // 01a: ifnull 058
      // 01d: ldc2_w 5352622652354099344
      // 020: lload 2
      // 021: invokedynamic y (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: ldc2_w 5353798181937838830
      // 029: lload 2
      // 02a: pop2
      // 02b: pop2
      // 02c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02f: checkcast java/lang/Boolean
      // 032: ldc2_w 5366808058097083099
      // 035: lload 2
      // 036: pop2
      // 037: pop2
      // 038: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 03b: ifne 056
      // 03e: goto 04b
      // 041: ldc2_w 5363806506548863617
      // 044: lload 2
      // 045: invokedynamic c (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: return
      // 04c: ldc2_w 5363806506548863617
      // 04f: lload 2
      // 050: invokedynamic c (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: athrow
      // 056: aload 5
      // 058: ldc2_w 5351925474133916938
      // 05b: lload 2
      // 05c: invokedynamic ì (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: dup
      // 062: astore 0
      // 063: ldc2_w 5353722326522909974
      // 066: lload 2
      // 067: pop2
      // 068: pop2
      // 069: invokevirtual java/util/HashMap.isEmpty ()Z
      // 06c: ifeq 07a
      // 06f: return
      // 070: ldc2_w 5363806506548863617
      // 073: lload 2
      // 074: invokedynamic c (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: athrow
      // 07a: aload 1
      // 07b: ldc2_w 5350491824609045199
      // 07e: lload 2
      // 07f: pop2
      // 080: pop2
      // 081: invokevirtual org/rusherhack/client/api/events/render/EventRender2D.getMatrixStack ()Lorg/joml/Matrix3x2fStack;
      // 084: astore 13
      // 086: ldc2_w 5364379212208337033
      // 089: lload 2
      // 08a: pop2
      // 08b: pop2
      // 08c: invokestatic org/rusherhack/client/api/RusherHackAPI.getRenderer3D ()Lorg/rusherhack/client/api/render/IRenderer3D;
      // 08f: astore 7
      // 091: ldc2_w 5364253269316223277
      // 094: lload 2
      // 095: pop2
      // 096: pop2
      // 097: invokestatic org/rusherhack/client/api/RusherHackAPI.getRenderer2D ()Lorg/rusherhack/client/api/render/IRenderer2D;
      // 09a: astore 8
      // 09c: aload 5
      // 09e: ldc2_w 5354202749826366760
      // 0a1: lload 2
      // 0a2: invokedynamic y (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: ldc2_w 5353798181937838830
      // 0aa: lload 2
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0b0: checkcast java/lang/Boolean
      // 0b3: ldc2_w 5366808058097083099
      // 0b6: lload 2
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0bc: ifeq 0e0
      // 0bf: ldc2_w 5354617354358862277
      // 0c2: lload 2
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: invokestatic org/rusherhack/client/api/RusherHackAPI.fonts ()Lorg/rusherhack/client/api/system/Fonts;
      // 0c8: ldc2_w 5365906516438626642
      // 0cb: lload 2
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: invokeinterface org/rusherhack/client/api/system/Fonts.getCustomFontRenderer ()Lorg/rusherhack/client/api/render/font/IFontRenderer; 1
      // 0d3: goto 0f4
      // 0d6: ldc2_w 5363806506548863617
      // 0d9: lload 2
      // 0da: invokedynamic c (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: athrow
      // 0e0: ldc2_w 5354617354358862277
      // 0e3: lload 2
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: invokestatic org/rusherhack/client/api/RusherHackAPI.fonts ()Lorg/rusherhack/client/api/system/Fonts;
      // 0e9: ldc2_w 5364474085141025080
      // 0ec: lload 2
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: invokeinterface org/rusherhack/client/api/system/Fonts.getVanillaFontRenderer ()Lorg/rusherhack/client/api/render/font/IFontRenderer; 1
      // 0f4: astore 9
      // 0f6: ldc2_w 5350579554900630584
      // 0f9: lload 2
      // 0fa: pop2
      // 0fb: pop2
      // 0fc: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ff: ldc2_w 5364107944009123436
      // 102: lload 2
      // 103: pop2
      // 104: pop2
      // 105: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 108: ldc2_w 5354433880183317300
      // 10b: lload 2
      // 10c: pop2
      // 10d: pop2
      // 10e: invokevirtual net/minecraft/class_315.method_42503 ()Lnet/minecraft/class_7172;
      // 111: ldc2_w 5364055787267081560
      // 114: lload 2
      // 115: pop2
      // 116: pop2
      // 117: invokevirtual net/minecraft/class_7172.method_41753 ()Ljava/lang/Object;
      // 11a: checkcast java/lang/Integer
      // 11d: ldc2_w 5351672125103225804
      // 120: lload 2
      // 121: pop2
      // 122: pop2
      // 123: invokevirtual java/lang/Integer.intValue ()I
      // 126: istore 10
      // 128: aload 0
      // 129: aload 8
      // 12b: aload 1
      // 12c: ldc2_w 5350714224640442955
      // 12f: lload 2
      // 130: pop2
      // 131: pop2
      // 132: invokevirtual org/rusherhack/client/api/events/render/EventRender2D.getGraphics ()Lnet/minecraft/class_332;
      // 135: aload 9
      // 137: ldc2_w 5367636550932234045
      // 13a: lload 2
      // 13b: pop2
      // 13c: pop2
      // 13d: checkcast org/rusherhack/client/api/render/font/IFontRenderer
      // 140: checkcast net/minecraft/class_332
      // 143: invokeinterface org/rusherhack/client/api/render/IRenderer2D.begin (Lnet/minecraft/class_332;Lorg/rusherhack/client/api/render/font/IFontRenderer;)V 3
      // 148: ldc2_w 5353374543882722729
      // 14b: lload 2
      // 14c: pop2
      // 14d: pop2
      // 14e: invokevirtual java/util/HashMap.entrySet ()Ljava/util/Set;
      // 151: ldc2_w 5365397888472610182
      // 154: lload 2
      // 155: pop2
      // 156: pop2
      // 157: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 15c: dup
      // 15d: astore 1
      // 15e: ldc2_w 5365325559482091950
      // 161: lload 2
      // 162: pop2
      // 163: pop2
      // 164: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 169: ifeq 5f9
      // 16c: aload 1
      // 16d: ldc2_w 5364955082297737564
      // 170: lload 2
      // 171: pop2
      // 172: pop2
      // 173: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 178: checkcast java/util/Map$Entry
      // 17b: dup
      // 17c: astore 0
      // 17d: ldc2_w 5351886750161312319
      // 180: lload 2
      // 181: pop2
      // 182: pop2
      // 183: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 188: checkcast org/rusherhack/client/api/system/waypoint/Waypoint
      // 18b: astore 11
      // 18d: aload 0
      // 18e: ldc2_w 5365784477813959778
      // 191: lload 2
      // 192: pop2
      // 193: pop2
      // 194: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 199: checkcast net/minecraft/class_243
      // 19c: dup
      // 19d: astore 0
      // 19e: astore 12
      // 1a0: ldc2_w 5350579554900630584
      // 1a3: lload 2
      // 1a4: pop2
      // 1a5: pop2
      // 1a6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1a9: ldc2_w 5353071084588067263
      // 1ac: lload 2
      // 1ad: pop2
      // 1ae: pop2
      // 1af: getfield net/minecraft/class_310.field_1773 Lnet/minecraft/class_757;
      // 1b2: ldc2_w 5352119854126832747
      // 1b5: lload 2
      // 1b6: pop2
      // 1b7: pop2
      // 1b8: invokevirtual net/minecraft/class_757.method_19418 ()Lnet/minecraft/class_4184;
      // 1bb: ldc2_w 5351030658400308586
      // 1be: lload 2
      // 1bf: pop2
      // 1c0: pop2
      // 1c1: invokevirtual net/minecraft/class_4184.method_71156 ()Lnet/minecraft/class_243;
      // 1c4: dup
      // 1c5: astore 6
      // 1c7: aload 0
      // 1c8: ldc2_w 5367573631911345126
      // 1cb: lload 2
      // 1cc: pop2
      // 1cd: pop2
      // 1ce: checkcast net/minecraft/class_243
      // 1d1: invokevirtual net/minecraft/class_243.method_1022 (Lnet/minecraft/class_243;)D
      // 1d4: dstore 14
      // 1d6: iload 10
      // 1d8: i2f
      // 1d9: iload 10
      // 1db: i2f
      // 1dc: ldc_w 8.0
      // 1df: fdiv
      // 1e0: fsub
      // 1e1: ldc_w 16.0
      // 1e4: fmul
      // 1e5: f2d
      // 1e6: dstore 16
      // 1e8: aload 4
      // 1ea: ifnull 606
      // 1ed: dload 14
      // 1ef: dload 16
      // 1f1: dcmpl
      // 1f2: ifle 253
      // 1f5: goto 202
      // 1f8: ldc2_w 5363806506548863617
      // 1fb: lload 2
      // 1fc: invokedynamic c (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: athrow
      // 202: aload 0
      // 203: aload 6
      // 205: ldc2_w 5364555856516163396
      // 208: lload 2
      // 209: pop2
      // 20a: pop2
      // 20b: checkcast net/minecraft/class_243
      // 20e: invokevirtual net/minecraft/class_243.method_1020 (Lnet/minecraft/class_243;)Lnet/minecraft/class_243;
      // 211: ldc2_w 5353563874772908324
      // 214: lload 2
      // 215: pop2
      // 216: pop2
      // 217: invokevirtual net/minecraft/class_243.method_1029 ()Lnet/minecraft/class_243;
      // 21a: astore 18
      // 21c: aload 6
      // 21e: aload 18
      // 220: ldc2_w 5353617698689551077
      // 223: lload 2
      // 224: pop2
      // 225: pop2
      // 226: getfield net/minecraft/class_243.field_1352 D
      // 229: dload 16
      // 22b: dmul
      // 22c: aload 18
      // 22e: ldc2_w 5366842772888882548
      // 231: lload 2
      // 232: pop2
      // 233: pop2
      // 234: getfield net/minecraft/class_243.field_1351 D
      // 237: dload 16
      // 239: dmul
      // 23a: aload 18
      // 23c: ldc2_w 5365461656069391837
      // 23f: lload 2
      // 240: pop2
      // 241: pop2
      // 242: getfield net/minecraft/class_243.field_1350 D
      // 245: dload 16
      // 247: dmul
      // 248: ldc2_w 5366706060577398533
      // 24b: lload 2
      // 24c: pop2
      // 24d: pop2
      // 24e: invokevirtual net/minecraft/class_243.method_1031 (DDD)Lnet/minecraft/class_243;
      // 251: astore 12
      // 253: aload 7
      // 255: aload 12
      // 257: ldc2_w 5352547343554459848
      // 25a: lload 2
      // 25b: pop2
      // 25c: pop2
      // 25d: checkcast net/minecraft/class_243
      // 260: invokeinterface org/rusherhack/client/api/render/IRenderer3D.projectToScreen (Lnet/minecraft/class_243;)Lnet/minecraft/class_241; 2
      // 265: dup
      // 266: astore 18
      // 268: aload 4
      // 26a: ifnull 2b0
      // 26d: ifnonnull 28b
      // 270: goto 27d
      // 273: ldc2_w 5363806506548863617
      // 276: lload 2
      // 277: invokedynamic c (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27c: athrow
      // 27d: aload 1
      // 27e: goto 15e
      // 281: ldc2_w 5363806506548863617
      // 284: lload 2
      // 285: invokedynamic c (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28a: athrow
      // 28b: aload 6
      // 28d: aload 0
      // 28e: ldc2_w 5367573631911345126
      // 291: lload 2
      // 292: pop2
      // 293: pop2
      // 294: checkcast net/minecraft/class_243
      // 297: invokevirtual net/minecraft/class_243.method_1022 (Lnet/minecraft/class_243;)D
      // 29a: dstore 14
      // 29c: aload 5
      // 29e: ldc2_w 5352326743173638740
      // 2a1: lload 2
      // 2a2: invokedynamic y (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a7: ldc2_w 5353798181937838830
      // 2aa: lload 2
      // 2ab: pop2
      // 2ac: pop2
      // 2ad: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2b0: checkcast java/lang/Float
      // 2b3: ldc2_w 5351993849598406281
      // 2b6: lload 2
      // 2b7: pop2
      // 2b8: pop2
      // 2b9: invokevirtual java/lang/Float.floatValue ()F
      // 2bc: f2d
      // 2bd: ldc2_w 1.5
      // 2c0: ddiv
      // 2c1: aload 5
      // 2c3: ldc2_w 5352326743173638740
      // 2c6: lload 2
      // 2c7: invokedynamic y (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cc: ldc2_w 5353798181937838830
      // 2cf: lload 2
      // 2d0: pop2
      // 2d1: pop2
      // 2d2: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2d5: checkcast java/lang/Float
      // 2d8: ldc2_w 5351993849598406281
      // 2db: lload 2
      // 2dc: pop2
      // 2dd: pop2
      // 2de: invokevirtual java/lang/Float.floatValue ()F
      // 2e1: f2d
      // 2e2: ldc2_w 1.5
      // 2e5: ddiv
      // 2e6: ldc2_w 8.0
      // 2e9: dload 14
      // 2eb: ddiv
      // 2ec: dmul
      // 2ed: ldc2_w 5351517508550114043
      // 2f0: lload 2
      // 2f1: pop2
      // 2f2: pop2
      // 2f3: invokestatic java/lang/Math.max (DD)D
      // 2f6: dstore 14
      // 2f8: aload 13
      // 2fa: ldc2_w 5352042271042154261
      // 2fd: lload 2
      // 2fe: pop2
      // 2ff: pop2
      // 300: invokevirtual org/joml/Matrix3x2fStack.pushMatrix ()Lorg/joml/Matrix3x2fStack;
      // 303: aload 13
      // 305: aload 18
      // 307: dup
      // 308: ldc2_w 5352981733418364519
      // 30b: lload 2
      // 30c: pop2
      // 30d: pop2
      // 30e: getfield net/minecraft/class_241.field_1343 F
      // 311: swap
      // 312: ldc2_w 5352225766925117375
      // 315: lload 2
      // 316: pop2
      // 317: pop2
      // 318: getfield net/minecraft/class_241.field_1342 F
      // 31b: ldc2_w 5352923134432762701
      // 31e: lload 2
      // 31f: pop2
      // 320: pop2
      // 321: invokevirtual org/joml/Matrix3x2f.translate (FF)Lorg/joml/Matrix3x2f;
      // 324: aload 13
      // 326: dload 14
      // 328: d2f
      // 329: dload 14
      // 32b: d2f
      // 32c: ldc2_w 5352767838969295497
      // 32f: lload 2
      // 330: pop2
      // 331: pop2
      // 332: invokevirtual org/joml/Matrix3x2f.scale (FF)Lorg/joml/Matrix3x2f;
      // 335: new java/util/ArrayList
      // 338: dup
      // 339: invokespecial java/util/ArrayList.<init> ()V
      // 33c: astore 12
      // 33e: pop
      // 33f: pop2
      // 340: aload 5
      // 342: ldc2_w 5353331971785656277
      // 345: lload 2
      // 346: invokedynamic y (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34b: ldc2_w 5353798181937838830
      // 34e: lload 2
      // 34f: pop2
      // 350: pop2
      // 351: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 354: checkcast java/lang/Boolean
      // 357: ldc2_w 5366808058097083099
      // 35a: lload 2
      // 35b: pop2
      // 35c: pop2
      // 35d: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 360: ifeq 373
      // 363: ldc_w ""
      // 366: goto 383
      // 369: ldc2_w 5363806506548863617
      // 36c: lload 2
      // 36d: invokedynamic c (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 372: athrow
      // 373: aload 11
      // 375: ldc2_w 5353998985818134052
      // 378: lload 2
      // 379: pop2
      // 37a: pop2
      // 37b: invokevirtual org/rusherhack/client/api/system/waypoint/Waypoint.getName ()Ljava/lang/String;
      // 37e: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001 " ]
      // 383: astore 6
      // 385: aload 5
      // 387: ldc2_w 5351107535230891346
      // 38a: lload 2
      // 38b: invokedynamic y (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 390: ldc2_w 5353798181937838830
      // 393: lload 2
      // 394: pop2
      // 395: pop2
      // 396: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 399: checkcast org/rusherhack/client/impl/Enum_0B538F
      // 39c: ldc2_w 5366207553058264057
      // 39f: lload 2
      // 3a0: invokedynamic ì (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a5: lookupswitch 320 2 0 27 1 196
      // 3c0: aload 6
      // 3c2: goto 3cf
      // 3c5: ldc2_w 5363806506548863617
      // 3c8: lload 2
      // 3c9: invokedynamic c (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ce: athrow
      // 3cf: bipush 0
      // 3d0: ifne 466
      // 3d3: sipush 24832
      // 3d6: ldc2_w 4247245046011429783
      // 3d9: lload 2
      // 3da: lxor
      // 3db: pop2
      // 3dc: pop
      // 3dd: ldc_w "%s(%.1f, %.1f, %.1f)"
      // 3e0: ldc2_w 5354338519515216163
      // 3e3: lload 2
      // 3e4: pop2
      // 3e5: pop2
      // 3e6: checkcast java/lang/String
      // 3e9: bipush 4
      // 3ea: bipush 1
      // 3eb: dup
      // 3ec: pop2
      // 3ed: anewarray 307
      // 3f0: bipush 1
      // 3f1: dup
      // 3f2: pop2
      // 3f3: dup
      // 3f4: bipush 3
      // 3f5: bipush 2
      // 3f6: ishr
      // 3f7: bipush 1
      // 3f8: dup
      // 3f9: pop2
      // 3fa: ldc2_w 5366637932757359412
      // 3fd: lload 2
      // 3fe: pop2
      // 3ff: pop2
      // 400: getstatic net/minecraft/class_124.field_1080 Lnet/minecraft/class_124;
      // 403: aastore
      // 404: dup
      // 405: bipush 3
      // 406: bipush 1
      // 407: ishr
      // 408: dup
      // 409: dup
      // 40a: pop2
      // 40b: aload 0
      // 40c: ldc2_w 5353617698689551077
      // 40f: lload 2
      // 410: pop2
      // 411: pop2
      // 412: getfield net/minecraft/class_243.field_1352 D
      // 415: ldc2_w 5367478162532299618
      // 418: lload 2
      // 419: pop2
      // 41a: pop2
      // 41b: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 41e: aastore
      // 41f: dup
      // 420: bipush 2
      // 421: bipush 1
      // 422: dup
      // 423: pop2
      // 424: aload 0
      // 425: ldc2_w 5366842772888882548
      // 428: lload 2
      // 429: pop2
      // 42a: pop2
      // 42b: getfield net/minecraft/class_243.field_1351 D
      // 42e: ldc2_w 5367478162532299618
      // 431: lload 2
      // 432: pop2
      // 433: pop2
      // 434: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 437: aastore
      // 438: dup
      // 439: bipush 3
      // 43a: bipush 1
      // 43b: dup
      // 43c: pop2
      // 43d: aload 0
      // 43e: ldc2_w 5365461656069391837
      // 441: lload 2
      // 442: pop2
      // 443: pop2
      // 444: getfield net/minecraft/class_243.field_1350 D
      // 447: ldc2_w 5367478162532299618
      // 44a: lload 2
      // 44b: pop2
      // 44c: pop2
      // 44d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 450: aastore
      // 451: ldc2_w 5366454182112474439
      // 454: lload 2
      // 455: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45a: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 45f: astore 6
      // 461: aload 5
      // 463: goto 4e7
      // 466: goto 3cf
      // 469: aload 6
      // 46b: sipush 26078
      // 46e: ldc2_w 819603104462341959
      // 471: lload 2
      // 472: lxor
      // 473: pop2
      // 474: pop
      // 475: ldc_w "%s(%.1f meters)"
      // 478: ldc2_w 5353463078155742562
      // 47b: lload 2
      // 47c: pop2
      // 47d: pop2
      // 47e: checkcast java/lang/String
      // 481: bipush 2
      // 482: bipush 1
      // 483: dup
      // 484: pop2
      // 485: anewarray 307
      // 488: bipush 1
      // 489: dup
      // 48a: pop2
      // 48b: dup
      // 48c: bipush 5
      // 48d: bipush 3
      // 48e: ishr
      // 48f: bipush 1
      // 490: dup
      // 491: pop2
      // 492: ldc2_w 5366637932757359412
      // 495: lload 2
      // 496: pop2
      // 497: pop2
      // 498: getstatic net/minecraft/class_124.field_1080 Lnet/minecraft/class_124;
      // 49b: aastore
      // 49c: dup
      // 49d: bipush 5
      // 49e: bipush 2
      // 49f: ishr
      // 4a0: dup
      // 4a1: dup
      // 4a2: pop2
      // 4a3: ldc2_w 5350579554900630584
      // 4a6: lload 2
      // 4a7: pop2
      // 4a8: pop2
      // 4a9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4ac: ldc2_w 5352418266563642569
      // 4af: lload 2
      // 4b0: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b5: ldc2_w 5353180594917332860
      // 4b8: lload 2
      // 4b9: invokedynamic ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4be: aload 0
      // 4bf: ldc2_w 5367573631911345126
      // 4c2: lload 2
      // 4c3: pop2
      // 4c4: pop2
      // 4c5: checkcast net/minecraft/class_243
      // 4c8: invokevirtual net/minecraft/class_243.method_1022 (Lnet/minecraft/class_243;)D
      // 4cb: ldc2_w 5367478162532299618
      // 4ce: lload 2
      // 4cf: pop2
      // 4d0: pop2
      // 4d1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 4d4: aastore
      // 4d5: ldc2_w 5366454182112474439
      // 4d8: lload 2
      // 4d9: invokedynamic c (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4de: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 4e3: astore 6
      // 4e5: aload 5
      // 4e7: ldc2_w 5353331971785656277
      // 4ea: lload 2
      // 4eb: invokedynamic y (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f0: ldc2_w 5353798181937838830
      // 4f3: lload 2
      // 4f4: pop2
      // 4f5: pop2
      // 4f6: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4f9: checkcast java/lang/Boolean
      // 4fc: ldc2_w 5366808058097083099
      // 4ff: lload 2
      // 500: pop2
      // 501: pop2
      // 502: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 505: aload 4
      // 507: ifnull 552
      // 50a: ifeq 540
      // 50d: goto 51a
      // 510: ldc2_w 5363806506548863617
      // 513: lload 2
      // 514: invokedynamic c (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 519: athrow
      // 51a: aload 12
      // 51c: aload 11
      // 51e: ldc2_w 5353998985818134052
      // 521: lload 2
      // 522: pop2
      // 523: pop2
      // 524: invokevirtual org/rusherhack/client/api/system/waypoint/Waypoint.getName ()Ljava/lang/String;
      // 527: ldc2_w 5363895362030923540
      // 52a: lload 2
      // 52b: pop2
      // 52c: pop2
      // 52d: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 532: pop
      // 533: goto 540
      // 536: ldc2_w 5363806506548863617
      // 539: lload 2
      // 53a: invokedynamic c (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53f: athrow
      // 540: aload 12
      // 542: aload 6
      // 544: ldc2_w 5363895362030923540
      // 547: lload 2
      // 548: pop2
      // 549: pop2
      // 54a: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 54f: dconst_0
      // 550: dstore 14
      // 552: aload 12
      // 554: ldc2_w 5353120728251524198
      // 557: lload 2
      // 558: pop2
      // 559: pop2
      // 55a: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 55f: astore 0
      // 560: pop
      // 561: aload 0
      // 562: ldc2_w 5365325559482091950
      // 565: lload 2
      // 566: pop2
      // 567: pop2
      // 568: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 56d: ifeq 5e9
      // 570: aload 0
      // 571: ldc2_w 5364955082297737564
      // 574: lload 2
      // 575: pop2
      // 576: pop2
      // 577: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 57c: checkcast java/lang/String
      // 57f: astore 11
      // 581: aload 0
      // 582: aload 11
      // 584: aload 9
      // 586: dup_x1
      // 587: aload 11
      // 589: ldc2_w 5367682999920943282
      // 58c: lload 2
      // 58d: pop2
      // 58e: pop2
      // 58f: checkcast java/lang/String
      // 592: invokeinterface org/rusherhack/client/api/render/font/IFontRenderer.getStringWidth (Ljava/lang/String;)D 2
      // 597: ldc2_w 2.0
      // 59a: ddiv
      // 59b: dneg
      // 59c: dload 14
      // 59e: ldc2_w 5351159849806844341
      // 5a1: lload 2
      // 5a2: pop2
      // 5a3: pop2
      // 5a4: getstatic java/awt/Color.WHITE Ljava/awt/Color;
      // 5a7: ldc2_w 5351329851818122595
      // 5aa: lload 2
      // 5ab: pop2
      // 5ac: pop2
      // 5ad: invokevirtual java/awt/Color.getRGB ()I
      // 5b0: bipush 4
      // 5b1: bipush 5
      // 5b2: ixor
      // 5b3: dup
      // 5b4: dup
      // 5b5: pop2
      // 5b6: ldc2_w 5366387949036687989
      // 5b9: lload 2
      // 5ba: pop2
      // 5bb: pop2
      // 5bc: checkcast java/lang/String
      // 5bf: invokeinterface org/rusherhack/client/api/render/font/IFontRenderer.drawString (Ljava/lang/String;DDIZ)D 8
      // 5c4: dload 14
      // 5c6: aload 9
      // 5c8: ldc2_w 5350650940816595173
      // 5cb: lload 2
      // 5cc: pop2
      // 5cd: pop2
      // 5ce: invokeinterface org/rusherhack/client/api/render/font/IFontRenderer.getFontHeight ()D 1
      // 5d3: dadd
      // 5d4: dstore 14
      // 5d6: pop2
      // 5d7: aload 4
      // 5d9: ifnull 5f6
      // 5dc: goto 562
      // 5df: ldc2_w 5363806506548863617
      // 5e2: lload 2
      // 5e3: invokedynamic c (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B2AB97.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e8: athrow
      // 5e9: aload 13
      // 5eb: ldc2_w 5365873567119153454
      // 5ee: lload 2
      // 5ef: pop2
      // 5f0: pop2
      // 5f1: invokevirtual org/joml/Matrix3x2fStack.popMatrix ()Lorg/joml/Matrix3x2fStack;
      // 5f4: pop
      // 5f5: aload 1
      // 5f6: goto 15e
      // 5f9: aload 8
      // 5fb: ldc2_w 5366915472024695693
      // 5fe: lload 2
      // 5ff: pop2
      // 600: pop2
      // 601: invokeinterface org/rusherhack/client/api/render/IRenderer2D.end ()V 1
      // 606: return
   }

   @Subscribe
   private void э(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_B2AB97.a J
      // 003: ldc2_w 4717439816629
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -671370039935541534
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w -678718001713373740
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_B2AB97.ӛ Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w -679852970075240910
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w -673687020686139897
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: ifeq 252
      // 039: ldc2_w -677478253164848171
      // 03c: lload 2
      // 03d: pop2
      // 03e: pop2
      // 03f: getstatic org/rusherhack/client/impl/C_A3BEC9.ѣ Lorg/rusherhack/client/impl/C_A3BEC9;
      // 042: ldc2_w -679473101658107770
      // 045: lload 2
      // 046: pop2
      // 047: pop2
      // 048: invokevirtual org/rusherhack/client/impl/C_A3BEC9.getServerIP ()Ljava/lang/String;
      // 04b: astore 0
      // 04c: ldc2_w -673928181597978588
      // 04f: lload 2
      // 050: pop2
      // 051: pop2
      // 052: getstatic org/rusherhack/client/џ.π Lorg/rusherhack/client/џ;
      // 055: ldc2_w -673915903100026948
      // 058: lload 2
      // 059: pop2
      // 05a: pop2
      // 05b: invokevirtual org/rusherhack/client/C_D4316F.Ǿ ()Lorg/rusherhack/client/impl/C_74E8E5;
      // 05e: aload 0
      // 05f: ldc2_w -675682520880341788
      // 062: lload 2
      // 063: pop2
      // 064: pop2
      // 065: checkcast java/lang/String
      // 068: invokevirtual org/rusherhack/client/impl/C_74E8E5.getWaypointsForServer (Ljava/lang/String;)Ljava/util/List;
      // 06b: astore 0
      // 06c: ldc2_w -671193770721299696
      // 06f: lload 2
      // 070: pop2
      // 071: pop2
      // 072: invokestatic org/rusherhack/client/api/utils/objects/Dimension.getLoaded ()Lorg/rusherhack/client/api/utils/objects/Dimension;
      // 075: astore 5
      // 077: aload 0
      // 078: ldc2_w -678296731584767814
      // 07b: lload 2
      // 07c: pop2
      // 07d: pop2
      // 07e: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 083: astore 0
      // 084: aload 0
      // 085: ldc2_w -672908345704467086
      // 088: lload 2
      // 089: pop2
      // 08a: pop2
      // 08b: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 090: ifeq 252
      // 093: aload 0
      // 094: ldc2_w -673278801950917248
      // 097: lload 2
      // 098: pop2
      // 099: pop2
      // 09a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 09f: checkcast org/rusherhack/client/api/system/waypoint/Waypoint
      // 0a2: dup
      // 0a3: astore 6
      // 0a5: aload 4
      // 0a7: ifnull 0d9
      // 0aa: ldc2_w -673495243257126965
      // 0ad: lload 2
      // 0ae: pop2
      // 0af: pop2
      // 0b0: invokevirtual org/rusherhack/client/api/system/waypoint/Waypoint.isEnabled ()Z
      // 0b3: ifne 0d7
      // 0b6: goto 0c6
      // 0b9: ldc2_w -672092019381461411
      // 0bc: lload 2
      // 0bd: pop2
      // 0be: pop2
      // 0bf: checkcast net/minecraft/class_151
      // 0c2: invokestatic org/rusherhack/client/impl/Module_B2AB97.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c5: athrow
      // 0c6: aload 0
      // 0c7: goto 085
      // 0ca: ldc2_w -672092019381461411
      // 0cd: lload 2
      // 0ce: pop2
      // 0cf: pop2
      // 0d0: checkcast net/minecraft/class_151
      // 0d3: invokestatic org/rusherhack/client/impl/Module_B2AB97.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d6: athrow
      // 0d7: aload 6
      // 0d9: ldc2_w -677612444499480162
      // 0dc: lload 2
      // 0dd: pop2
      // 0de: pop2
      // 0df: invokevirtual org/rusherhack/client/api/system/waypoint/Waypoint.getDimension ()Lorg/rusherhack/client/api/utils/objects/Dimension;
      // 0e2: aload 5
      // 0e4: if_acmpeq 0f8
      // 0e7: aload 0
      // 0e8: goto 085
      // 0eb: ldc2_w -672092019381461411
      // 0ee: lload 2
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: checkcast net/minecraft/class_151
      // 0f4: invokestatic org/rusherhack/client/impl/Module_B2AB97.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f7: athrow
      // 0f8: new net/minecraft/class_243
      // 0fb: dup
      // 0fc: aload 6
      // 0fe: ldc2_w -678594136332813277
      // 101: lload 2
      // 102: pop2
      // 103: pop2
      // 104: invokevirtual org/rusherhack/client/api/system/waypoint/Waypoint.getPos ()Lnet/minecraft/class_243;
      // 107: ldc2_w -677808608192219591
      // 10a: lload 2
      // 10b: pop2
      // 10c: pop2
      // 10d: getfield net/minecraft/class_243.field_1352 D
      // 110: ldc2_w -676316721640677148
      // 113: lload 2
      // 114: pop2
      // 115: pop2
      // 116: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 119: ldc2_w -676751289006933995
      // 11c: lload 2
      // 11d: pop2
      // 11e: pop2
      // 11f: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 122: ldc2_w -676541392799968651
      // 125: lload 2
      // 126: pop2
      // 127: pop2
      // 128: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 12b: aload 6
      // 12d: ldc2_w -678594136332813277
      // 130: lload 2
      // 131: pop2
      // 132: pop2
      // 133: invokevirtual org/rusherhack/client/api/system/waypoint/Waypoint.getPos ()Lnet/minecraft/class_243;
      // 136: ldc2_w -672763998506288895
      // 139: lload 2
      // 13a: pop2
      // 13b: pop2
      // 13c: getfield net/minecraft/class_243.field_1350 D
      // 13f: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 142: ldc2_w -679556197251224346
      // 145: lload 2
      // 146: pop2
      // 147: pop2
      // 148: checkcast net/minecraft/class_243
      // 14b: invokestatic org/rusherhack/client/C_B160FD.Ο (Lnet/minecraft/class_243;)F
      // 14e: aload 1
      // 14f: ldc2_w -676083042847379373
      // 152: lload 2
      // 153: pop2
      // 154: pop2
      // 155: getfield org/rusherhack/client/impl/Module_B2AB97.ή Lorg/rusherhack/core/setting/NumberSetting;
      // 158: ldc2_w -679852970075240910
      // 15b: lload 2
      // 15c: pop2
      // 15d: pop2
      // 15e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 161: checkcast java/lang/Float
      // 164: ldc2_w -677171297108503979
      // 167: lload 2
      // 168: pop2
      // 169: pop2
      // 16a: invokevirtual java/lang/Float.floatValue ()F
      // 16d: fcmpg
      // 16e: ifgt 084
      // 171: ldc2_w -679149056413180048
      // 174: lload 2
      // 175: pop2
      // 176: pop2
      // 177: getstatic org/rusherhack/client/impl/Module_20654F.ż Lorg/rusherhack/client/impl/Module_20654F;
      // 17a: ldc2_w -675981751429390342
      // 17d: lload 2
      // 17e: pop2
      // 17f: pop2
      // 180: getfield org/rusherhack/client/impl/Module_20654F.C Lorg/rusherhack/core/setting/BooleanSetting;
      // 183: aload 4
      // 185: ifnull 239
      // 188: ldc2_w -679852970075240910
      // 18b: lload 2
      // 18c: pop2
      // 18d: pop2
      // 18e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 191: checkcast java/lang/Boolean
      // 194: ldc2_w -673687020686139897
      // 197: lload 2
      // 198: pop2
      // 199: pop2
      // 19a: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 19d: aload 4
      // 19f: ifnull 090
      // 1a2: goto 1b2
      // 1a5: ldc2_w -672092019381461411
      // 1a8: lload 2
      // 1a9: pop2
      // 1aa: pop2
      // 1ab: checkcast net/minecraft/class_151
      // 1ae: invokestatic org/rusherhack/client/impl/Module_B2AB97.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b1: athrow
      // 1b2: ifeq 1dd
      // 1b5: ldc2_w -675379470325235243
      // 1b8: lload 2
      // 1b9: pop2
      // 1ba: pop2
      // 1bb: getstatic org/rusherhack/client/impl/Module_7A6F06.Ŀ Lorg/rusherhack/client/impl/Module_7A6F06;
      // 1be: bipush 3
      // 1bf: bipush 3
      // 1c0: ixor
      // 1c1: bipush 1
      // 1c2: dup
      // 1c3: pop2
      // 1c4: ldc2_w -676925894038025799
      // 1c7: lload 2
      // 1c8: pop2
      // 1c9: pop2
      // 1ca: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.setToggled (Z)V
      // 1cd: goto 1dd
      // 1d0: ldc2_w -672092019381461411
      // 1d3: lload 2
      // 1d4: pop2
      // 1d5: pop2
      // 1d6: checkcast net/minecraft/class_151
      // 1d9: invokestatic org/rusherhack/client/impl/Module_B2AB97.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1dc: athrow
      // 1dd: ldc2_w -676316721640677148
      // 1e0: lload 2
      // 1e1: pop2
      // 1e2: pop2
      // 1e3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1e6: ldc2_w -676751289006933995
      // 1e9: lload 2
      // 1ea: pop2
      // 1eb: pop2
      // 1ec: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1ef: ldc2_w -676623942092264554
      // 1f2: lload 2
      // 1f3: pop2
      // 1f4: pop2
      // 1f5: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 1f8: ldc2_w -671627560850473717
      // 1fb: lload 2
      // 1fc: pop2
      // 1fd: pop2
      // 1fe: invokevirtual net/minecraft/class_634.method_48296 ()Lnet/minecraft/class_2535;
      // 201: sipush 18719
      // 204: ldc2_w 2841591383874279261
      // 207: lload 2
      // 208: lxor
      // 209: pop2
      // 20a: pop
      // 20b: ldc_w "[rusherhack] Disconnected from Waypoints Range"
      // 20e: ldc2_w -677936838366277186
      // 211: lload 2
      // 212: pop2
      // 213: pop2
      // 214: checkcast java/lang/String
      // 217: ldc2_w -673172118096376447
      // 21a: lload 2
      // 21b: pop2
      // 21c: pop2
      // 21d: checkcast java/lang/String
      // 220: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 223: ldc2_w -674143743029308818
      // 226: lload 2
      // 227: pop2
      // 228: pop2
      // 229: checkcast net/minecraft/class_2561
      // 22c: invokevirtual net/minecraft/class_2535.method_10747 (Lnet/minecraft/class_2561;)V
      // 22f: aload 1
      // 230: ldc2_w -678718001713373740
      // 233: lload 2
      // 234: pop2
      // 235: pop2
      // 236: getfield org/rusherhack/client/impl/Module_B2AB97.ӛ Lorg/rusherhack/core/setting/BooleanSetting;
      // 239: bipush 3
      // 23a: bipush 4
      // 23b: iand
      // 23c: bipush 1
      // 23d: dup
      // 23e: pop2
      // 23f: ldc2_w -673326164542318811
      // 242: lload 2
      // 243: pop2
      // 244: pop2
      // 245: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 248: ldc2_w -671097510425975179
      // 24b: lload 2
      // 24c: pop2
      // 24d: pop2
      // 24e: invokevirtual org/rusherhack/core/setting/Setting.setValue (Ljava/lang/Object;)V
      // 251: return
      // 252: return
   }

   public Module_B2AB97() {
      long var1 = a ^ 20079870623589L;
      int var10012 = 15167;
      long var10013 = 5984813267066472872L ^ var1;
      short var93 = 22877;
      long var10014 = 6724903207602498499L ^ var1;
      var10014 = -2716598117416792161L;
      super("Waypoints", "Save points in the world and view them", ModuleCategory.WORLD);
      short var102 = 12673;
      long var10015 = 1248975714722988829L ^ var1;
      var10015 = -2719515784687998673L;
      String var103 = "Mode";
      var10015 = -2703327266111043143L;
      this.Ӵ = new EnumSetting<>(var103, Enum_0B538F.COORDS);
      short var94 = 14470;
      var10014 = 6716647057643063830L ^ var1;
      var10014 = -2718087297670316690L;
      String var95 = "Nametag";
      int var106 = 2 ^ 3;
      int var10016 = 2 ^ 3;
      var10015 = -2704469425944806411L;
      this.ƒ = new BooleanSetting(var95, Boolean.valueOf((boolean)var106));
      var10012 = (short)12675;
      var10013 = 3991295834635617040L ^ var1;
      var10013 = -2719515784687998673L;
      String var86 = "CustomFont";
      int var98 = 5 >> 2;
      int var113 = 5 >> 2;
      var10014 = -2704469425944806411L;
      this.Җ = new BooleanSetting(var86, Boolean.valueOf((boolean)var98));
      short var10011 = 23081;
      long var87 = 471666402514118847L ^ var1;
      long var88 = -2718087297670316690L;
      String var79 = "Vertical";
      var10012 = 3 & 5;
      int var108 = 3 & 5;
      var10013 = -2704469425944806411L;
      this.m = new BooleanSetting(var79, Boolean.valueOf((boolean)var10012));
      int var10010 = 28855;
      long var80 = 8668528737474708008L ^ var1;
      long var81 = -2719515784687998673L;
      String var73 = "Scale";
      long var90 = -2702436414863785600L;
      Float var82 = 1.0F;
      var10013 = -2702436414863785600L;
      Float var91 = 0.1F;
      var10014 = -2702436414863785600L;
      this.ξ = new NumberSetting<>(var73, var82, var91, 5.0F);
      int var10009 = 19352;
      long var74 = 4329117926146128133L ^ var1;
      long var75 = -2718087297670316690L;
      String var66 = "Beam";
      var10010 = 3 & 5;
      var10012 = 3 & 5;
      long var83 = -2704469425944806411L;
      this.ս = new BooleanSetting(var66, Boolean.valueOf((boolean)var10010));
      int var10008 = 16637;
      long var67 = 6296970125192344165L ^ var1;
      long var68 = -2719515784687998673L;
      String var60 = "Box";
      var10009 = 2 & 5;
      boolean var84 = true;
      long var77 = -2704469425944806411L;
      this.յ = new BooleanSetting(var60, Boolean.valueOf((boolean)var10009));
      int var10007 = 22454;
      long var61 = 3650938126518887724L ^ var1;
      long var62 = -2718087297670316690L;
      String var54 = "Tracer";
      var10008 = 5 >> 3;
      boolean var78 = true;
      long var70 = -2704469425944806411L;
      this.ϩ = new BooleanSetting(var54, Boolean.valueOf((boolean)var10008));
      short var10006 = 25273;
      long var55 = 9068530394573967392L ^ var1;
      long var56 = -2719515784687998673L;
      String var50 = "AutoDisconnect";
      var10007 = 5 >> 3;
      boolean var71 = true;
      long var64 = -2704469425944806411L;
      this.ӛ = new BooleanSetting(var50, Boolean.valueOf((boolean)var10007));
      int var10005 = 8762;
      long var51 = 6173326636784341163L ^ var1;
      long var52 = -2718087297670316690L;
      String var23 = "Range";
      long var58 = -2702436414863785600L;
      Float var53 = 20.0F;
      long var65 = -2702436414863785600L;
      Float var59 = 0.0F;
      long var72 = -2702436414863785600L;
      this.ή = new NumberSetting<>(var23, var53, var59, 100.0F);
      short var10004 = 23505;
      long var24 = 6700974996793829701L ^ var1;
      long var25 = -2719515784687998673L;
      String var21 = "Color";
      long var26 = -2719090466509133684L;
      ColorSetting var10002 = new ColorSetting(var21, Color.CYAN);
      int var10003 = 4 ^ 5;
      var10005 = 4 ^ 5;
      long var22 = -2704254661289229630L;
      this.Ы = var10002.setThemeSync((boolean)var10003);
      long var10001 = -2718927604291082084L;
      BooleanSetting var10000 = this.ƒ;
      int var9 = 1;
      Setting[] var4 = new Setting[3];
      var9 = (boolean)1;
      var9 = 5 >> 3;
      int var28 = 1;
      long var29 = -2719669195147154140L;
      var4[var9] = this.Җ;
      var9 = 4 ^ 5;
      var28 = 4 ^ 5;
      long var31 = -2718235331844827175L;
      var4[var9] = this.m;
      int var32 = 1;
      long var33 = -2716954125965215144L;
      var4[2] = this.ξ;
      e<"ì">(var10000, var4, -2706390274950987861L, var1);
      var10001 = -2718868386126024444L;
      var10000 = this.ӛ;
      var9 = 3 & 5;
      Setting[] var6 = new Setting[3 & 5];
      int var14 = 1;
      var14 = 3 ^ 3;
      var32 = (boolean)1;
      long var35 = -2716229107603497853L;
      var6[var14] = this.ή;
      e<"ì">(var10000, var6, -2706390274950987861L, var1);
      int var7 = d<"a">(15096, 6010009216058102317L ^ var1);
      int var16 = 1;
      Setting[] var8 = new Setting[var7];
      var16 = (boolean)1;
      var16 = 3 & 4;
      var32 = (boolean)1;
      long var37 = -2716009512478317218L;
      var8[var16] = this.Ӵ;
      var16 = 2 ^ 3;
      var32 = 2 ^ 3;
      long var39 = -2718927604291082084L;
      var8[var16] = this.ƒ;
      boolean var40 = true;
      long var41 = -2705535998257327144L;
      var8[2] = this.ս;
      var40 = true;
      long var43 = -2703826498100449561L;
      var8[3] = this.յ;
      var40 = true;
      long var45 = -2703672489323303718L;
      var8[4] = this.ϩ;
      var40 = true;
      long var47 = -2718868386126024444L;
      var8[5] = this.ӛ;
      var16 = d<"a">(7639, 1244345713703236864L ^ var1);
      var40 = true;
      long var49 = -2717892313240621696L;
      var8[var16] = this.Ы;
      e<"ì">(this, var8, -2704149648582964259L, var1);
   }

   public ModuleCommand Ȋ() {
      return new C_38F25F(this, this);
   }

   static {
      b();
      long var11 = a ^ 9732331451492L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[16];
      int var18 = 0;
      String var17 = "V¹Åæ¦µ\u009b×\u00140nØC\u009c\u009bïxÝÕÏ»ç![÷î\u0004\u0000¾Í(\u0080t\u0085n\u009eè×Cö\u0010%i[Y\u0098%ù~ùÎ¯Û\u0098¼¬\f\u0018M\u001aò6Æ×øÉðf\u008e\u00ad\u0015\u0085\u0086\u0016-8Tú\u009aV\u0080õ\u0010®ÇØ{³hÆ8\u0013»0\n¹¯>z\u0010dMù\u000eÊp$´mgÃÓ\u008d\u009f\u009a\u0086HièO\u00812\u00adÖ\u0097\u009d\u0092Ã\u009fi¢.\u0085p-âøç¿\u0016üQãùy«¸\u0014\u0087·l\u001b\u009at·5\u0097ºÚÖ¨Ý¹LÚLf\u0005Ì\u001d[Æ_R;Wç-Ú\u00100\ba+rOïy6\u0010Wxý!¾\u001c\u009aá9\\L×\u0093^¹$\u0010\u008fæÁ\u009aD,\u0014_\u0080y\t\u008fÖK\u0087W á\u0081\u0005[@'TÞ\u0093åp6µÉ\u008f-ºE½Ð\u0091P§\u0087Ùu.ßm¨ãWHª40q\r\u0019.\u0087N9\u0006?ßjoÅ¨á©ß\b\u008c\u000fÝz\\ÿ/èÊÊx\u0006llSàïn\u009d\u0081\u008bo0\u0013à(ÅøªØÈ©Î\u0001ðvÌX\u0005A\u0091\u0089Ô\u001d2lë[\u0000áÃ\u0010Ç\u008c\u00ad\u0089¸>mÇxü\u001dé\u000e3Û/\u0010Å\u0010b+é^¸Ü<àNã\u0089Ä3´ ÙD(Dwn¾Íä×9^\u0092Îkc%\u0091\u0007h\u008a\u0016\u008a.µ{×u`\u0080\u008fÖ\u0018T0\u008a\u009a¢bó\u0013\u009eXy\u0000ÜË»\u0089AÂUùÐ\u0094\u0095F";
      int var19 = "V¹Åæ¦µ\u009b×\u00140nØC\u009c\u009bïxÝÕÏ»ç![÷î\u0004\u0000¾Í(\u0080t\u0085n\u009eè×Cö\u0010%i[Y\u0098%ù~ùÎ¯Û\u0098¼¬\f\u0018M\u001aò6Æ×øÉðf\u008e\u00ad\u0015\u0085\u0086\u0016-8Tú\u009aV\u0080õ\u0010®ÇØ{³hÆ8\u0013»0\n¹¯>z\u0010dMù\u000eÊp$´mgÃÓ\u008d\u009f\u009a\u0086HièO\u00812\u00adÖ\u0097\u009d\u0092Ã\u009fi¢.\u0085p-âøç¿\u0016üQãùy«¸\u0014\u0087·l\u001b\u009at·5\u0097ºÚÖ¨Ý¹LÚLf\u0005Ì\u001d[Æ_R;Wç-Ú\u00100\ba+rOïy6\u0010Wxý!¾\u001c\u009aá9\\L×\u0093^¹$\u0010\u008fæÁ\u009aD,\u0014_\u0080y\t\u008fÖK\u0087W á\u0081\u0005[@'TÞ\u0093åp6µÉ\u008f-ºE½Ð\u0091P§\u0087Ùu.ßm¨ãWHª40q\r\u0019.\u0087N9\u0006?ßjoÅ¨á©ß\b\u008c\u000fÝz\\ÿ/èÊÊx\u0006llSàïn\u009d\u0081\u008bo0\u0013à(ÅøªØÈ©Î\u0001ðvÌX\u0005A\u0091\u0089Ô\u001d2lë[\u0000áÃ\u0010Ç\u008c\u00ad\u0089¸>mÇxü\u001dé\u000e3Û/\u0010Å\u0010b+é^¸Ü<àNã\u0089Ä3´ ÙD(Dwn¾Íä×9^\u0092Îkc%\u0091\u0007h\u008a\u0016\u008a.µ{×u`\u0080\u008fÖ\u0018T0\u008a\u009a¢bó\u0013\u009eXy\u0000ÜË»\u0089AÂUùÐ\u0094\u0095F"
         .length();
      char var16 = '(';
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
                     c = new String[16];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "ÚÉIÚ\u008c\u0092¡\u007fèZ^\u0006à\u001cÈÈ®l¾\t~\u0088â ";
                     int var5 = "ÚÉIÚ\u008c\u0092¡\u007fèZ^\u0006à\u001cÈÈ®l¾\t~\u0088â ".length();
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
                     g = new Integer[3];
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

                  var17 = "ì\u009cÓu\u0087¼bÝx\u008dÅu\u008aUP7W.\u0084v~'¼\u0096\u0010\u007ffÀa2(0.¢\"|\u0018\u0093ÌJÕ";
                  var19 = "ì\u009cÓu\u0087¼bÝx\u008dÅu\u008aUP7W.\u0084v~'¼\u0096\u0010\u007ffÀa2(0.¢\"|\u0018\u0093ÌJÕ".length();
                  var16 = 24;
                  var23 = -1;
            }

            var24 = var17.substring(++var23, var23 + var16);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 10489;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_B2AB97", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_B2AB97" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 29367;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_B2AB97", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_B2AB97" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 29;
               case 1 -> 44;
               case 2 -> 0;
               case 3 -> 22;
               case 4 -> 35;
               case 5 -> 18;
               case 6 -> 42;
               case 7 -> 9;
               case 8 -> 56;
               case 9 -> 49;
               case 10 -> 57;
               case 11 -> 38;
               case 12 -> 63;
               case 13 -> 4;
               case 14 -> 25;
               case 15 -> 62;
               case 16 -> 6;
               case 17 -> 43;
               case 18 -> 60;
               case 19 -> 41;
               case 20 -> 52;
               case 21 -> 19;
               case 22 -> 40;
               case 23 -> 11;
               case 24 -> 55;
               case 25 -> 1;
               case 26 -> 27;
               case 27 -> 14;
               case 28 -> 15;
               case 29 -> 24;
               case 30 -> 30;
               case 31 -> 17;
               case 32 -> 37;
               case 33 -> 21;
               case 34 -> 7;
               case 35 -> 28;
               case 36 -> 8;
               case 37 -> 13;
               case 38 -> 33;
               case 39 -> 20;
               case 40 -> 23;
               case 41 -> 26;
               case 42 -> 34;
               case 43 -> 39;
               case 44 -> 51;
               case 45 -> 12;
               case 46 -> 53;
               case 47 -> 47;
               case 48 -> 10;
               case 49 -> 59;
               case 50 -> 31;
               case 51 -> 48;
               case 52 -> 54;
               case 53 -> 2;
               case 54 -> 36;
               case 55 -> 45;
               case 56 -> 58;
               case 57 -> 32;
               case 58 -> 16;
               case 59 -> 5;
               case 60 -> 61;
               case 61 -> 50;
               case 62 -> 46;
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

            k[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      j[0] = "4z\u0017R4\u0014(`\u0015\u000e.\u00008c^\u001f*\b>f\u0004R/\f+d^ŉ";
      j[1] = "\u0011aD\u000b Z\r{FW:N\u001dx\rF>F\u001b}W\u000b3_\u0017=E@3[\u000baF\u000b?@\u001afO@|{\u0011tDI7N\u001c\u007fFh=K\u000b\u007fF";
      j[2] = boolean.class;
      k[2] = "java/lang/Boolean";
      j[3] = void.class;
      k[3] = "java/lang/Void";
      j[4] = "^?T]\u0007t^?C\u0001\u000b{DtC\u001f\u000bnC\u0005\u0013BZ";
      j[5] = "6vz\u0019Z\u00166vmEV\u0019,=m[V\f+L9\u0003\u0001";
      j[6] = "eCc!??yYa}%+iZ*l\"8o\u001fwj9>c_c!\u001e/~Ema*";
      j[7] = "|\u0013SZ\u001fpw\u001cB\u0015~~|\u0017FO";
      j[8] = "\u001e2s-\u00172\u0000:ibp3\u0011!d8V5";
      j[9] = "{\u0015\\'m\"g\u000f^{w6w\f\u0015js>q\tO'~'}IHpl#q\n\u0015~~.d\bRgkyC\u0006Byp>z\u0013";
      j[10] = "Ox\u007f6lJSb}jv^Ca6{rVEdl6\u007fOI$mlwSS$wztZC~k6ZVMovkwPN";
      j[11] = "QYj\u0000<\u0019MCh\\&\r]@#M\"\u0005[Ey\u0000\f";
      j[12] = "k]7\r<'k] Q0(q\u0016 O0=vgq\u0017b";
      j[13] = float.class;
      k[13] = "java/lang/Float";
      j[14] = "o.v\t\u0003So.aU\u000f\\ueaK\u000fIr\u00140\u0012X\u000b";
      j[15] = "\r\\^&]B\u0006SOi Z\u0015TF ";
      j[16] = "= sg#8= d;/7'kd%/\" \u001a2{{a";
      j[17] = "s}#\u000eE)xr2A)*vp0\u000e\u0005";
      j[18] = "^$\u0004\\\u0013\u0004B>\u0006\u0000\t\u0010R=M\u0011\r\u0018T8\u0017\\\b\u001cA:Mɍ";
      j[19] = "(=e\u0006d\"65\u007fI\u0006>1(";
      j[20] = double.class;
      k[20] = "java/lang/Double";
      j[21] = "L^LD\u001f\u0004PDN\u0018\u0005\u0010@G\u0005\t\u0001\u0018FB_D\u0004\u001cS@\u0005ά";
      j[22] = "s\u0013p5#\u0019o\tri9\r\u007f\n9x>\u001eyOd~%\u0018u\u000fp5\u001f\u0019q\u0003ri\u0002\th\u0015~u6";
      j[23] = "wMMj\f\u001fkWO6\u0016\u000b{T\u0004'\u0012\u0003}Q^j\u0017\u0007hS\u0004Ƚ";
      j[24] = "\u0011Ji}\u000f0\rPk!\u0015$\u001dS 0\u00127\u001b\u0016}6\t1\u0017Vi}?*\u0011Tk2\u0013\u0016\u001bLz:\u0013\"";
      j[25] = "k\u000b(>|3w\u0011*bf'g\u0012asb/a\u0017;>g+t\u0015aƀ";
      j[26] = "\u0002Q[Ys\u0006wqPVbI\niCQk\u0000b";
      j[27] = "t\b\u0002~+;h\u0012\u0000\"1/x\u0011K36<~T\u0004>0#z\u000e\f?7`Z\u0014\f=8:r\u0015\u000b";
      j[28] = "5]<0l}5]+l`r/\u0016+r`g(gy+0";
      j[29] = "\u0015z`^`f\t`b\u0002zr\u0019c)\u0013~z\u001ffs^{~\nd)Շ";
      j[30] = "<\u0013QCYF<\u0013F\u001fUI&XF\u0001U\\!)\u0013^\u0000";
      j[31] = "_0XM\"\"_0O\u0011.-E{O\u000f.8B\n\u001eV|~";
      j[32] = "'\u001dC\\rH,\u0012R\u0013\u001aH\"\u001dA";
      j[33] = "=\u001fS\u0011W%!\u0005QMM11\u0006\u001a\\I97\u0003@\u0011D ;CsSJ23\u0001G";
      j[34] = "UjqLxhIps\u0010b|Ys8\u0001ft_vbLѕ";
      j[35] = "\u0001\rlWyU\u001d\u0017n\u000bcA\r\u0014%\u001agI\u000b\u0011\u007fWjP\u0007Qx\u001c\u007fT\u0007\u0011lWHO\u0002\u0010y*nT\u001a\u0016e\u001e";
      j[36] = ":b\u0003\tUu'w[+\u0014x?q";
      j[37] = "E\u007fh_o\u0001[wr\u0010\t\u0015\\vS_1";
      j[38] = "&q$m+98y>\"H-<4\u0017bq>5";
      j[39] = "LH}k\u0001jPR\u007f7\u001b~@Q4&\u001fvFTnk\u0012oJ\u0014h \u001d{FH4\f!zM^\u007f7\u0016m\u0010~";
      j[40] = "LMoX\u0000zLMx\u0004\fuV\u0006x\u001a\f`Qw-EU";
      j[41] = int.class;
      k[41] = "java/lang/Integer";
      j[42] = "-}%Q\u0006C&r4\u001eaA3y4UZ";
      j[43] = "$n\u000bcAq8t\t?[e(wB._m.r\u0018cRt\"2\u00199Zh82;\"Ah/I\u0018$_w";
      j[44] = "\u0015Qz\u0000\bJ\u000bY`OuZ\u000b";
      j[45] = "{h:\u0018mLgr8DwXwqsUsPqt)\u0018~I}48@zW`isDzWp\u007f/\u0018ZOqt)dzWp\u007f/\u0005[";
      j[46] = "m\u0019im6wm\u0019~1:xwR~/:mp#)rc*";
      j[47] = "|; ~Dj|;7\"Hefp7<Hpa\u0001`e\u00114";
      j[48] = "d>qTr;d>f\b~4~uf\u0016~!y\u00042K(`";
      j[49] = "\fDx8\u00039\fDod\u000f6\u0016\u000foz\u000f#\u0011~?'[";
      j[50] = "9&\u0000]#\u000b%<\u0002\u00019\u001f5?I\u0010=\u00173:\u0013]8\u0013&8IӤ";
      j[51] = "f\u0016]B5\u001cz\f_\u001e/\bj\u000f\u0014\u000f(\u001blJO\u0018.\u0005zJy\u0003+\u0006{1N\u0005+\u001a";
      j[52] = "<\u007f7by\f<\u007f >u\u0003&4  u\u0016!Ety#";
      j[53] = "v2w)o\u0001_\u000bk3m]E\u001f{0&LB\f}u{JY\nq5o\u0001~\u001bl/aAJE";
      j[54] = "\u000eFuDH-\u0012\\w\u0018R9\u0002_<\tU*\u0004\u001aa\u000fN,\bZuD\u007f6\u0014YA\u000fN,\bZu";
      j[55] = "r%OQ\u0002{n?M\r\u0018o~<\u0006\u001c\u001cgx9\\Q\u0019cm;\u0006Ԙ";
      j[56] = "\u001d\u00181D-\b\u0001\u00023\u00187\u001c\u0011\u0001x\t3\u0014\u0017\u0004\"D>\r\u001bD0\u000f>\t\u0007\u00183D2\u0012\u0016\u001f:\u000fq0\u001d\u000e#\u0006:>\u0013\u001e3\r0\u000f\u000b";
      j[57] = "}\u0015\n\u0014?Aa\u000f\bH%Uq\fCY\"FwI\u0018N$XaI>N?]|\u00008N$Xa";
      j[58] = ";)\t]kF'3\u000b\u0001qR70@\u0010uZ15\u001a]xC=u\b\u0016xG!)\u000b]t\\0.\u0002\u00167~;?\u001b\u001f|";
      j[59] = "\u001c_\u0001\rG?5f\u001d\u0017Ec/r\r\u0014\u000er(a\u000bQSt3g\u0007\u0011G?\u0014v\u001a\u000bI\u007f (";
      j[60] = "ql:J\u0006@zc+\u0005lCno N";
      j[61] = "I^\u0007cD2UD\u0005?^&EGN.Z.CB\u0014cW7O\u0002\u0012(X#C^N\u0004d\"HH\u0005?S5\u0014h";
      j[62] = "@~#;kh@~4gggZ54ygr]Dd&4";
      j[63] = "%\u000b\r1u$9\u0011\u000fmo0)\u0012D|k8/\u0017\u001e1f!#W\u0018zi5/\u000bDyh?>W#Yh?>+\u000fqc48\u001c\u0018";
      j[64] = "Lfa4T\nLfvhX\u0005V-vvX\u0010Q\\$(\r";
      j[65] = "E]=|\t9E]* \u00056_\u0016*>\u0005#Xg{fU";
      j[66] = "4vaOF^6h(,ME)m~RT\u0003=Wr\u0000OZ";
      j[67] = "i\u000b!k\u001c\fk\u0015h\b\u0017\u0017t\u0010>v\u000eQ`";
      j[68] = "gH|Rlo\u0012hw]} sf|Vyz\u0007";
      j[69] = "=}14\u0007\u001d!g3h\u001d\t1dxy\u0019\u00017a\"4\u0014\u0018;!%c\u0006\u001c7bx\\\u001a\u0006&|";
      j[70] = "\u0011\u00004peP\u001a\u000f%?\u0006]\u000f\t";
      j[71] = "y!;A\u0001\u000be;9\u001d\u001b\u001fu8r\f\u001f\u0017s=(A\u0012\u000e\u007f}\u000e\u001a\u0000\u0016s!\u0014\u000e\u0010\u0015W\u0003\u0015";
      j[72] = " SA2\t&<ICn\u00132,J\b\u007f\u0017:*OR2\u001a#&\u000fCj\u001e=;R\bn\u001e=+DT2>%*ORN\u001e=+DT.?";
      j[73] = "8$\tFw\u0017$>\u000b\u001am\u00034=@\u000bi\u000b28\u001aFd\u0012>x\b\rd\u0016\"$\u000bFf\r:;\u000f\u0006aL\u001a9\n\u001di\u0007\u00149\u0003\u0005d\f3";
      j[74] = "IN^F8f\tIK6ť[IN^F8f\tIK";
      j[75] = "\u0013c\u0017Bg?P{W\r\u0019nCs5Ms\\Bc\u0012Q\u007fhT\u001fW\r%l]\u007f\u0003\u000bw=U\u001fTQg`\u001eu\u000e\rg9/";
      j[76] = "\r_,BR6P\f`LEFJ\u000b5CQ\u0001Zb=LE\u007f\n\u000b0\u000f@64[lC@(D\u0006?\u000fN?4";
      j[77] = "P\\$w^l\u0010\u0004%3'9\rG&jK\u000bY\u0003|7'l\u0007Y<t\u0017,_Xx\rK.\u0019\u0002xdFm\u001cKF";
      j[78] = "\u0019D?l)Q\u001c\u001d;`$?J\u00172s ?\u0019E?r*\u000eO\u0016b(\"?\u0019J4k \u000f\u001f\u0000-n<?\u001a\u001b#uwU@G#,F";
      j[79] = "`\b\"\tM\u0012fB;\fQ\"6U7+WX8^$/JN%XK\u0019D\u001faR7O\u0010E!8'\u0002R\u001bgQ*AWRY";
      j[80] = "n\u0007F2g\f3H\u0012)o59VE&abn\u000f\u0018z\r\fgYX(4Q(\rC ";
      j[81] = "\u001aH\u0012\u0013hbZ\u0010\u0013W\u00117GS\u0010\u000e}\u0005\u0013\u0017KP\u0011>XVIWx3\u001bS\u0000i} S\u0016N\u0000pcV_p\u0005c+\u0013\u0011\u0019\b .Z/@\u000es(S\u001f\u0000Vrl*";
      j[82] = "\tfR{V-\u001d&\u0003*8v\u0005:[\u007fQz<4[oU\u001c[<V|[{\u0002m\\}8";
      j[83] = "`03a\u0011T h2%h\n1:5w?]kjh\u001b\u0004\u0016)nor\tU,'";
      j[84] = "2\u0012x\fRC7K|\u0000_-fJvr\u0007LuK+\u0018]\u0010u\u0012\u001a";
      j[85] = "\u0019\u007f\u0013\u0014Dc\u001ak\u000e\u0005!9\\O\u0005\u0010K<Jnc@@1Ia\u0004\u0019\u0011;H\u0002";
      j[86] = " ^$M\u0004(4\u000b+W4%3K\u0002NH0?G\u001c[]!=78][0:\u000e>DPw^";
      j[87] = "(\u0011q2kX<Q c\u0005\u0017*Na6B\u0007C\u0013}2k\n$J,8ji(\u0011q2kX<Q c\u0005";
      j[88] = "y9fV\u000fq\u007f9f\u0011aխ\u0014\"iY\u0013zj%,D\u0001";
      j[89] = "=\u001br/\u0001>.Ck.q)=Il\u0001\u00165GLa2H{.A\"7\u0001E+RjrO,&\u0011o;q)5Y*u\u0018$v\\cK\u001d7>\u0019-\"\u0010t;P\u0013'\u0003<~\u001ez*@97 \u007f9\b|yIrz\r5G\u0019r\"\u001f& @#(\u001eE~Az%\u0012\"'\u0010p$q>=\u001a/q\nt(PvKK$9G\"!\u0011x9\u001e\u0013";
      j[90] = "(sJ)L\u0006,+\u0017\u007f\u000bjv3Kr\u0010\u0003uI\\iLV+2\u0016|\u0006\u000f\u0011";
      j[91] = "\u0004<FBnG\u0003>\u0019B\u0013C\r#\u001a@\u007fqYgE\u001b,&\tn\u001c\u0019bBPnG\u001d\u0013\u001c\u0001!\u001d\u0016yF]!D'";
      j[92] = "q)L\u0000I*wcU\u0005U\u001a$cL\u0006tf2xC\u0016/s'$\u001d\u0013S%s~]yCh1 \u001b\u0010N+4i%\u0015]cq'L\u0018\u001ef8\u0019^\u0003\u0015&rb\u0014\u0016_\u007fH D\u0010Ay/y\u0015\u001a@\u001a$k\\@\u0011s)(Y\t/";
      j[93] = "ID`U4u\u001f\u0010:\u0015^gGQ8\u0004\"\tID`U4u\u001f\u0010:\u0015^0JE-S'p[S0\u0003^`O\u0016e\u0007\"6\u001bL%m";
      j[94] = "k|{\rVh|!j\u0014iϊ\f#8\r\u0012=f4e\u001c\u000b";
      j[95] = "\u0001\\\u0002\u0000D\r\u0016\u0001\u0013\u0019{Ƒf\u0007D\u0017\u001c\u0007\u001cT\u0003\t\ng";
      j[96] = "6-\u001fb5\u000e0-\u001f%[Ԛ[6\u0010m)\u0005%1Up;";
      j[97] = "]}l\u0007\u001fE\u000114\u0002o\u0014\u0019\f7\u0010oL\u0003(?\u001f\b\u0015R\">|";
      j[98] = "Sl\n\u0012^bUl\nU0Ϫ>w\u0005\u001dBi@p@\u0000P";
      j[99] = "\n4$O|sO=gA\u0003m\u000e\"\u001e\u0000b\u007fK7tLl\u007f\u0011^#\\i-\u001a4oRiwsc\u007fW;|\u0019/qWa\u0015";
      j[100] = "-C*mC\t?H8>;\u00149_\b<_\u00069#k4QC=I':Q\u0019T";
      j[101] = "+}Al\rtuu\u0015?R\fjs\u0006F\u000bphu\u000e\u0003[e-{\u0011{\u0005my(N\u0003";
      j[102] = "J'\u0016=6L\b=\u0005?n*\u001c!\u0000\u0018)Q\u000f+\u0019\u001d3L\u000f\u0016\u001158G\t!\u0006Sm\u001a\u001a5\u001ackP\u00030\u0006S";
      j[103] = "/\u0000B`/5+X\u001f6hY]}h\u0000Y\u0002\u0016\u0003\u00157/cz\u0007Mjy$";
      j[104] = "ATbg\u0019>\u0010\u00014.bh\u0012\u001d&\u0017_o\u0015U3}\u0013a\u0015\u000fZ";
      j[105] = "z:Ix\f^#:\u0012|}_~wO!\u0011m/0\u0013yE:zd\u0012~\u0017F,0H>}P\"1\u001ey\u0002\u0002\u007ftIF";
      j[106] = "Af3UHdHa6\u0013,`K{QMA~K\\|KG\u001b\u001ffdCO|F7nB,|G9uISu@<3-";
      j[107] = "Is=*\u0019`\u0014u=+\u001b\u0005\n\"?p\u0002y\u001d5\u000b|\u0005y\u0011)?jy<Ms;c\u0019hK!jky?\u001117 \u0013eM1n\u0011";
      j[108] = "\f\u000btmzFPG,h\n\u0017Hp7{p\tTM-z\nOR^'um\u0016\u0003T&\u0016";
      j[109] = "X$S\"\u0007\u0015\tq\u0005k|E\u000ff-?\fYf$\n;\u0012F\u0001}[1\u0013%";
      j[110] = "/7}oosnr\"&V.-ga~*(+\n%.n?*:t{8vQ";
      j[111] = "<\u00157.\u0018E|M6ja\u001bm\u001f186L7OmT\r\u0007uKk=\u0000Dp\u0002";
      j[112] = "#\u001d,\u001b5%h\u0012qN5Fu\u001c0{9 v\u001c6L.}Vq6\u001a5\"j\n%B,#\u001a";
      j[113] = "yhn9hL;r};0*/nx\tcL!g`>DM&\u007f^:lF-yi-\n\u0013pj}1:\u0015:sx-\n";
      j[114] = "g\u001f<6H1'G=r1d:\u0004>+]Vn@dt110\u001a$5\u0001qh\u001b`L\u0001f5\u0002'|A>4F^";
      j[115] = "g VAPJ7sS\u001e+ʓ\u0007.JDNI9qM@\u0012+";
      j[116] = "5mR&\u001c81eV:&/9g\u0012&a?P2\u0002*O;<\u007fR1\u001aQ5mR&\u001c81eV:&";
      j[117] = "\u0012\u0001\u000eo\u0002)NMVjrv@Aws\u001bu@Q3+N$VM\u0003w\u0002|S=";
      j[118] = "%\u000eQ\u0005\u0005\u00156VH\u0004u\u00042ZQ\u0007u\u0011%ZJ\u0005L\u0017<Q\raO\u000f!R\u0001\u000b\u0015S!\u000b0";
      j[119] = "X96v\u0010<\u001b!v9n\u007f\t9\u0011m\ny\tEre\u0004<\r/>k\u0004fd\u007f.z\t5\u000e%rzP\u0004";
      j[120] = "}?2EtQ{?2\u0002\u001aQ\u0010&f\u0005*^o/sFx8r!<\n|G{4\u007fX\u001a";
      j[121] = "G\u001f?^'AB\u00194QL\u0015G\u001a\u000f\u0005-\u0016\u0013\u001feI#\u0016Iv6Y%\u0012H\u0011o\b/\u0013+";
      j[122] = "h.H6\u000f]4b\u00103\u007f\f,T\u00181\u001f\u0000-\u0012L,\u0016\u00034u\u0015}\u001c\u0002W";
      j[123] = "\u0014t51%C]i-g\u0014Y\tp-?xkX5re/<Ym'`}V\u0015c':\u0014";
      j[124] = "LEJ#L\u0001K\u0006Kxs\u0003\u0016\u0015O-$TII\u0013A\u0002R\u000f\tB \b\u0015\r\u0003";
      j[125] = "\u0011IF'\u00142\u001b\t\u0007*oմcD_y\u0015tS\u0004\u0007xQ\r";
      j[126] = "5W]9hE~X\u0000lh&cVAYd@`VGns\u001c@;\u0004=kXcU\u0001doTn;";
      j[127] = "9\u000b\u001a\u0003b\u0018?ZGW\u000fD0L@\bcva\u0000\u001a^1!9S\u001c\nr@>QC\n\u000f";
      j[128] = "\u0015\u0017Cy8VB]\u0014 DS\u0013\u0011sw>B\u0013\u0017iBDU\u0011P\u0010p8\u0003E\nP\u001a";
      j[129] = ":Ita[Ss\u000fl5W,/rc3\b\u0014i\u000e5gRT\u0003\u001bea\rF\u007fM1;M,";
      j[130] = "?\u0014g3'z?\\8cHh7\r=r0}7\t=b9\u00145U*w5q1Z`iHo7^g33%\"\u0014>\t0%<\u001a&l4*v\u0004[";
      j[131] = "ZbA\"SSP%C(:WF!Y4Ve\u0017g\u0004k\u00012[%A:\u000bM\u00128Yl:";
      j[132] = "\u0002B0\u0004k<\u0004H-\u0015\u0013ŶmL/\u0000izSJ%\u001dx";
      j[133] = "\u000fG\bL'iDHU\u0019'\nXL\u000e\n=\n\u000f@\u0002\u0018$lMZ\u0011\u001a|\n";
      j[134] = "D\u0010lD\u0018\u0015M\u0017i\u0002|\u0005N\r\fU\u0018\u0017Nq*\r\r\u0014^\u0014.\u0002G\n#";
      j[135] = "?J\u0010\".\t;EZ<S'\u00162'\\+]6\u0005\u001c9/R|\u001b";
      j[136] = "l\u0006t\u007fB\u0001)\u000f7q=\u0006n!+uA\u0016\u0015U/dS\u0004r\f~nRg";
      j[137] = "\t\tJ2{'\u001aQS3\u000b1\u0015^+lj\"\u0014\u0003A66\"M2";
      j[138] = "[J\bO<Y\u0018RH\u0000B\u000e\nJ/T&\u001c\n6L\\(Y\u000e\\\u0000R(\u0003g";
      j[139] = "T.S\u0014A4GvJ\u00151#T|M4P)C\u0015\u0002\u0017S5W%BORq.%U\u0012K6\u001ee\r\u0013\u000fOUo\bL\u000b4\u001fzB\u00151uOkUA[/\u0013k\fp";
      j[140] = "\u001eb5\u0011c\u0013\u001dv(\u0000\u0006GMc\u0003\u0015cE v*A>B\\ ~\u001b~(";
      j[141] = "i!>dP_nb??o]3q;j8\nl,`\u0006\u0014\r=u-h\u0011_\"{";
      j[142] = "\u0007\u0010\u0019/[!EK\u000b} ϗ7\u001c\u0015.Z9\u0007\\M/\u001e@\u0006A\u0013%J,K\u0011\bp ";
      j[143] = "*\u0010\r\u000f^q,\u0010\rH0҆G\u000b\u0002\u0000Bz9\fG\u001dP";
      j[144] = "E\u001d4y Z@\u001b?vK\u0006U\u0019~v7\u0000St:&s\u0017RDks%^)";
      j[145] = "\nc\u001d(\u001cs\u000fx\u00142#n\\c\u0011(O\\\u000e$H\u007f\u0012\u000b\u0001x\u00135Z;A \u0012q#";
      j[146] = "|Aj.\u0019>h\u0014e4)3oTS)O0oRd>)&9Im4R5aPlD";
      j[147] = "=\u0015\u000f2\u000bl;\u0015\u000fue`P\u000e\u0000=\u0017g.\tE \u0005";
      j[148] = "T8K%\u0000a\u00111\b+\u007fjK.\u000b&$jQR\u000fj\u0019\u007f\u0014nN/F6-";
      j[149] = "t\n\u001d\u0018^\u0013j\u0001E\u00027Y\u0016\n\u0015\\\u000f\u001fj\\A\u0006Ou\u007f\fGY]\t)X\u001d\u00197";
      j[150] = "\u0007y;x;\u0016G!:<BCZb9e.q\u000e&c3B\u0016P|#{rV\b}g\u0002";
      j[151] = "\u000e\u001e$\u0012\u000f0NF%Vvn_\u0014\"\u0004!9\u0005D|h\u001arG@x\u0001\u00171B\t";
      j[152] = "y]4^^\u0014j\u0005-_.\u0017y\u00017WE\u0013_\u0001\u000eQT\u0002n\u0000U\nI\ry\u001feJ\u0011\f=fl\u000b\u001e\u0016f\u001dn\\H\u001ehf";
      j[153] = "'\u0003O/+\u0007!\u0003OhEǴJ\u0018@ 7\f4\u001f\u0005=%";
      j[154] = "\fi\u0012qGP\ni\u00126)Ӫar\u001d~[[\u001fuXcI";
      j[155] = "\u001c}J%$IBu\u001ev{1^\u007f\u001c.&1\u0014y\u0014#!]Y)\u000fvK\u0000Hu\u001c 'M\u0018nIJrXC(\u0011,1\u000fTm\tJ";
      j[156] = "\u0004~\u001f/1k\u0007j\u0002>T?W\u007f7%/P\nd\r8-`J<\f|T";
      j[157] = "iiPt\u0010\b7a\u0004'Op,z\u0006}\u0004\u00149|\u0002\u001bN\u001d1i\u0005w\u0003M*<o*\u0012\u00119j\u0003gB\nl\u0000Vr\u0019L4f\u0015%\u000e\t,\u0000";
      j[158] = "ts9Pt)v$oXzR##dM}\u0005ty5\u0012\u0011c #`C}.p85";
      j[159] = "\u001e9\u0017v E\u0019z\u0016-\u001fGDi\u0012xH\u0010\u001a;M\u0014&\u0011Ot\u000b-zD\u001fc\u0018";
      j[160] = "a\\+.\u0002/eT/28(`U\u007f?f/`O{C\t+e[|/D{~\u000e\u0016";
      j[161] = "\u0014\u0013\nQ.\nJ\u001b^\u0002qrU\u0007N^\u0004\u001bQ\u0000TNAKDEZQ9\u0015L\u0011\t\u000eA";
      j[162] = "x\u007f3Xpo$*cOcV$*%Hj:\u0016~h\u00144fA9)\u0019a<0,hBkV";
      j[163] = "z3.FFRxdxNH)-cs[O~z9\"\u0005#\u0018.cwUOU~x\"";
      j[164] = "Cn\u007f\rBe\b-~t\u0006gNH{\u001b\u0012n_x\u001cM\u001cc\\w{\u0014Mi]\u0014&\u0015\u0003m\u0003~|I\u000342";
      j[165] = "\u0006\n\u0007yC~\u0000\n\u0007>-Ρk\u001fO\u007f\u0011z\b\u000fWcW";
      j[166] = "\u0005eznY\u001c\u0002&{5f\u001e_5\u007f`1I\u0001b'\f]\fR?$tX\u0017[%";
      j[167] = "\u001aU`\tX\u000f\u001f\u0007\u007f\u0007*\u0004\f\u0017o\u0007F6ZR1X\u0017a\u001a\u00115\\\u0010\u001aP\u0004\u007f\u0005*";
      j[168] = "\u000f\u0010\u000f\u00194$\t\u0010\u000f^ZѮb\f_X\")\u001d\u0005X]d";
      j[169] = "saygL>)na!UQ/ck\u001bA#33%rL`6z\u001bw_(s4rz\u001c-:\nwiThtcz*Q!J";
      j[170] = "\u0011ki:\n6\u0012\u007ft+obBjU6\n`Imx0\t\r\u0010*$,\u001f=Lf|)o";
      j[171] = "<gd\u0007\u0002\u00100m:\fiI&pU\u0002\rU-\fp\u0011S\u0014zw:\u0004\u0019M@";
      j[172] = "\u000f\u0016=]C&X\\j\u0004?Чd\u0007,U\\0\u000ePf\u0002\u0005";
      j[173] = "p\u0006e$U|<\u001blx9ma\u0005R\"_S\f\u0002my\u00058wHx3\\\u0002";
      j[174] = ">Y\"H\u000fJ,R0\u001bwW*E\u001d\u001d\u00068zX4H\u001eR6V4\u0012w";
      j[175] = "\u0014Q\u0007\u0006&W\u0012Q\u0007AHкyS\\C:A\u001f\u0016U\u00004>";
      j[176] = "\u0001@x7b9\u0007@xp\f϶lU010=\u000fE(-v";
      j[177] = "Uh\r4k'Sb\u0010%\u0013R:iM>a{Dn\b#s";
      j[178] = "\u007f\u0004xZ\u0010\u0011jE#Pz\u0005l\b)Q\u00167>Mp\u000bD`1\u0013+L\u0003PqK*\bz";
      j[179] = "\u0001\u001cQ=.g\u0007\u001cQz@Ӳl^Y8)s\u0006\u0004\u0011'8>";
      j[180] = "\bF\u0006goS\fILy\u0012i06+T\u0012NA\u0006\tdwJNL\u0017";
      j[181] = "<e\u0013m-5o\"\r{M 2$ c<789\u0019v6\u00018\"$g712\"\u007fc\"rg2\u00035v('X\u0013c})4e\u0016ev&_";
      j[182] = "|\u0017%co\u0014x\u0018o}\u0012\u001eiZ\u000eRXq\u007f\\n!(\n5I$x\u0012";
      j[183] = "-z?\u007f&R+z?8Hȹ@8`96[.|bl/W@";
      j[184] = "\u0005\u001eL\b6\u001b\u0000\u0005E\u0012\t\r_\u000fD\u0003^X\u000f^\u001comX\u0004\u000eMVk\tYZ";
      j[185] = "J&\u000e\"\u000fFO=\u000780[\u001c&\u0002\"\\iKaY|\u0000>\u001d(\u001b|\u000eW\u0010k\u001e50";
      j[186] = "\u000bQ^\u001aa:K\u0011\u0000\u001aj^m-k\"@^\u000bQ^\u001aa:K\u0011\u0000\u001aj";
      j[187] = "QK%G6S\t\u00168\f0o\u0007K92f\u0013\u0012G5,s\u0006\u0003EENfP\u0007I=\u0010n\u0004T\u0016E";
      j[188] = "3!/Z]d53j\u0004ez>NlZ\u0004}j\"k\u0019\u0005&";
      j[189] = "hfF\u001ecKn,_\u001b\u007f{>;S)b\u001d-\u0016B\u0006j\u001b-VC\u0015|Bo?NVy\u000bQ";
      j[190] = "ML/CXJ\u0015\u00112\b^v\u001bL3<\u001b\u001f\fA.\u0018\u001avM\u001e-\u0013\rG\u001bMpI\u0005v";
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
               var12 = D(559442392226335L, 0L);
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
               var23 = D(559442392226335L, 0L);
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
               var23 = D(559442392226335L, 0L);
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
         if (var8 != 'y' && var8 != 'K' && var8 != 207 && var8 != 'x') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 236) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'c') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'y') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'K') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 207) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_B2AB97" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
