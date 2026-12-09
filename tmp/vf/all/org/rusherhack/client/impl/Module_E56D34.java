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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_E56D34 extends ToggleableModule {
   private final BooleanSetting Ş;
   public final BooleanSetting І;
   private final BooleanSetting c;
   public static Module_E56D34 կ;
   private static final long a = C_D10D50.a(-3763735819008127527L, -6815319628408017607L, MethodHandles.lookup().lookupClass()).a(20630291688217L);
   private static final String[] b;
   private static final String[] e;
   private static final Map f = new HashMap(13);
   private static final long[] g;
   private static final Integer[] i;
   private static final Map j;
   private static final Object[] k = new Object[72];
   private static final String[] l = new String[72];

   @Subscribe
   private void ǹ(EventPacket$Send param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_E56D34.a J
      // 003: ldc2_w 1750441486963
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 6407369299647639315
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Ș.Ō ()I
      // 011: istore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 1
      // 017: ldc2_w 6407346829659510618
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 020: dup
      // 021: astore 6
      // 023: instanceof net/minecraft/class_2815
      // 026: iload 4
      // 028: ifne 0ea
      // 02b: ifeq 0c8
      // 02e: goto 03b
      // 031: ldc2_w 6408017093277427771
      // 034: lload 2
      // 035: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: athrow
      // 03b: aload 6
      // 03d: checkcast net/minecraft/class_2815
      // 040: ldc2_w 6407084916506603887
      // 043: lload 2
      // 044: pop2
      // 045: pop2
      // 046: invokevirtual net/minecraft/class_2815.method_36168 ()I
      // 049: iload 4
      // 04b: ifne 098
      // 04e: goto 05b
      // 051: ldc2_w 6408017093277427771
      // 054: lload 2
      // 055: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: athrow
      // 05b: ifeq 0ad
      // 05e: goto 06b
      // 061: ldc2_w 6408017093277427771
      // 064: lload 2
      // 065: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: athrow
      // 06b: aload 5
      // 06d: ldc2_w 6407807915750242910
      // 070: lload 2
      // 071: invokedynamic á (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: ldc2_w 6406883212637275562
      // 079: lload 2
      // 07a: pop2
      // 07b: pop2
      // 07c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 07f: checkcast java/lang/Boolean
      // 082: ldc2_w 6407605424694531432
      // 085: lload 2
      // 086: pop2
      // 087: pop2
      // 088: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 08b: goto 098
      // 08e: ldc2_w 6408017093277427771
      // 091: lload 2
      // 092: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: athrow
      // 098: iload 4
      // 09a: ifne 0ea
      // 09d: ifeq 0c8
      // 0a0: goto 0ad
      // 0a3: ldc2_w 6408017093277427771
      // 0a6: lload 2
      // 0a7: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: athrow
      // 0ad: aload 1
      // 0ae: bipush 3
      // 0af: bipush 5
      // 0b0: iand
      // 0b1: dup
      // 0b2: dup
      // 0b3: pop2
      // 0b4: ldc2_w 6407951909156433332
      // 0b7: lload 2
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 0bd: return
      // 0be: ldc2_w 6408017093277427771
      // 0c1: lload 2
      // 0c2: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: aload 1
      // 0c9: ldc2_w 6407346829659510618
      // 0cc: lload 2
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 0d2: dup
      // 0d3: astore 6
      // 0d5: iload 4
      // 0d7: ifne 0ef
      // 0da: instanceof net/minecraft/class_2813
      // 0dd: goto 0ea
      // 0e0: ldc2_w 6408017093277427771
      // 0e3: lload 2
      // 0e4: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: athrow
      // 0ea: ifeq 58a
      // 0ed: aload 6
      // 0ef: checkcast net/minecraft/class_2813
      // 0f2: dup
      // 0f3: astore 0
      // 0f4: ldc2_w 6408351320099073002
      // 0f7: lload 2
      // 0f8: pop2
      // 0f9: pop2
      // 0fa: invokevirtual net/minecraft/class_2813.comp_3842 ()I
      // 0fd: iload 4
      // 0ff: ifne 130
      // 102: ifeq 113
      // 105: goto 112
      // 108: ldc2_w 6408017093277427771
      // 10b: lload 2
      // 10c: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: athrow
      // 112: return
      // 113: ldc2_w 6407545133177994950
      // 116: lload 2
      // 117: invokedynamic w (JJ)[I bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: aload 0
      // 11d: ldc2_w 6408912334247872164
      // 120: lload 2
      // 121: pop2
      // 122: pop2
      // 123: invokevirtual net/minecraft/class_2813.comp_3846 ()Lnet/minecraft/class_1713;
      // 126: ldc2_w 6407445184236655205
      // 129: lload 2
      // 12a: pop2
      // 12b: pop2
      // 12c: invokevirtual java/lang/Enum.ordinal ()I
      // 12f: iaload
      // 130: tableswitch 1114 1 3 28 518 846
      // 14c: aload 5
      // 14e: bipush 0
      // 14f: ifne 47b
      // 152: ldc2_w 6406974423053298836
      // 155: lload 2
      // 156: invokedynamic á (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: ldc2_w 6406883212637275562
      // 15e: lload 2
      // 15f: pop2
      // 160: pop2
      // 161: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 164: checkcast java/lang/Boolean
      // 167: ldc2_w 6407605424694531432
      // 16a: lload 2
      // 16b: pop2
      // 16c: pop2
      // 16d: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 170: iload 4
      // 172: ifne 1a9
      // 175: goto 182
      // 178: ldc2_w 6408017093277427771
      // 17b: lload 2
      // 17c: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: athrow
      // 182: ifeq 20a
      // 185: goto 192
      // 188: ldc2_w 6408017093277427771
      // 18b: lload 2
      // 18c: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: athrow
      // 192: aload 0
      // 193: ldc2_w 6408782822476861481
      // 196: lload 2
      // 197: pop2
      // 198: pop2
      // 199: invokevirtual net/minecraft/class_2813.comp_3844 ()S
      // 19c: goto 1a9
      // 19f: ldc2_w 6408017093277427771
      // 1a2: lload 2
      // 1a3: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: athrow
      // 1a9: sipush 6109
      // 1ac: ldc2_w 8000982171625217776
      // 1af: lload 2
      // 1b0: lxor
      // 1b1: invokedynamic n (IJ)I bsm=org/rusherhack/client/impl/Module_E56D34.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: bipush 1
      // 1b7: dup
      // 1b8: pop2
      // 1b9: iload 4
      // 1bb: ifne 1f5
      // 1be: if_icmplt 20a
      // 1c1: goto 1ce
      // 1c4: ldc2_w 6408017093277427771
      // 1c7: lload 2
      // 1c8: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: athrow
      // 1ce: aload 0
      // 1cf: ldc2_w 6408782822476861481
      // 1d2: lload 2
      // 1d3: pop2
      // 1d4: pop2
      // 1d5: invokevirtual net/minecraft/class_2813.comp_3844 ()S
      // 1d8: sipush 24954
      // 1db: ldc2_w 4637285079548209237
      // 1de: lload 2
      // 1df: lxor
      // 1e0: invokedynamic n (IJ)I bsm=org/rusherhack/client/impl/Module_E56D34.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: bipush 1
      // 1e6: dup
      // 1e7: pop2
      // 1e8: goto 1f5
      // 1eb: ldc2_w 6408017093277427771
      // 1ee: lload 2
      // 1ef: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: athrow
      // 1f5: iload 4
      // 1f7: ifne 20d
      // 1fa: if_icmplt 20b
      // 1fd: goto 20a
      // 200: ldc2_w 6408017093277427771
      // 203: lload 2
      // 204: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: athrow
      // 20a: return
      // 20b: bipush -1
      // 20c: bipush 1
      // 20d: dup
      // 20e: pop2
      // 20f: istore 6
      // 211: bipush 2
      // 212: bipush 3
      // 213: ixor
      // 214: dup
      // 215: dup
      // 216: pop2
      // 217: dup
      // 218: istore 7
      // 21a: bipush 5
      // 21b: bipush 1
      // 21c: dup
      // 21d: pop2
      // 21e: if_icmpge 29d
      // 221: ldc2_w 6408974297603287108
      // 224: lload 2
      // 225: pop2
      // 226: pop2
      // 227: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 22a: ldc2_w 6406861555586543522
      // 22d: lload 2
      // 22e: invokedynamic á (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 233: ldc2_w 6408546342727143964
      // 236: lload 2
      // 237: invokedynamic á (Ljava/lang/Object;JJ)Lnet/minecraft/class_1723; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23c: iload 7
      // 23e: ldc2_w 6407195087957648688
      // 241: lload 2
      // 242: pop2
      // 243: pop2
      // 244: invokevirtual net/minecraft/class_1703.method_7611 (I)Lnet/minecraft/class_1735;
      // 247: ldc2_w 6407891037926319445
      // 24a: lload 2
      // 24b: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 250: ldc2_w 6408894226900521183
      // 253: lload 2
      // 254: invokedynamic R (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 259: iload 4
      // 25b: ifne 29f
      // 25e: goto 26b
      // 261: ldc2_w 6408017093277427771
      // 264: lload 2
      // 265: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26a: athrow
      // 26b: iload 4
      // 26d: ifne 29a
      // 270: goto 27d
      // 273: ldc2_w 6408017093277427771
      // 276: lload 2
      // 277: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27c: athrow
      // 27d: ifeq 295
      // 280: goto 28d
      // 283: ldc2_w 6408017093277427771
      // 286: lload 2
      // 287: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28c: athrow
      // 28d: iload 7
      // 28f: dup
      // 290: istore 6
      // 292: goto 29f
      // 295: iinc 7 1
      // 298: iload 7
      // 29a: goto 21a
      // 29d: iload 6
      // 29f: bipush -1
      // 2a0: bipush 1
      // 2a1: dup
      // 2a2: pop2
      // 2a3: if_icmpne 2b1
      // 2a6: return
      // 2a7: ldc2_w 6408017093277427771
      // 2aa: lload 2
      // 2ab: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b0: athrow
      // 2b1: ldc2_w 6408974297603287108
      // 2b4: lload 2
      // 2b5: pop2
      // 2b6: pop2
      // 2b7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2ba: ldc2_w 6406861555586543522
      // 2bd: lload 2
      // 2be: invokedynamic á (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c3: ldc2_w 6408546342727143964
      // 2c6: lload 2
      // 2c7: invokedynamic á (Ljava/lang/Object;JJ)Lnet/minecraft/class_1723; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cc: aload 0
      // 2cd: ldc2_w 6408782822476861481
      // 2d0: lload 2
      // 2d1: pop2
      // 2d2: pop2
      // 2d3: invokevirtual net/minecraft/class_2813.comp_3844 ()S
      // 2d6: ldc2_w 6407195087957648688
      // 2d9: lload 2
      // 2da: pop2
      // 2db: pop2
      // 2dc: invokevirtual net/minecraft/class_1703.method_7611 (I)Lnet/minecraft/class_1735;
      // 2df: ldc2_w 6407891037926319445
      // 2e2: lload 2
      // 2e3: invokedynamic R (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e8: ldc2_w 6406763190746108758
      // 2eb: lload 2
      // 2ec: invokedynamic Ø (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f1: iload 4
      // 2f3: ifne 319
      // 2f6: ifeq 307
      // 2f9: goto 306
      // 2fc: ldc2_w 6408017093277427771
      // 2ff: lload 2
      // 300: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 305: athrow
      // 306: return
      // 307: aload 1
      // 308: bipush 5
      // 309: bipush 2
      // 30a: ishr
      // 30b: dup
      // 30c: dup
      // 30d: pop2
      // 30e: ldc2_w 6407951909156433332
      // 311: lload 2
      // 312: pop2
      // 313: pop2
      // 314: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 317: iload 6
      // 319: aload 0
      // 31a: ldc2_w 6408782822476861481
      // 31d: lload 2
      // 31e: pop2
      // 31f: pop2
      // 320: invokevirtual net/minecraft/class_2813.comp_3844 ()S
      // 323: ldc2_w 6407033697278927521
      // 326: lload 2
      // 327: pop2
      // 328: pop2
      // 329: invokestatic org/rusherhack/client/api/utils/InventoryUtils.invToHotbarSlot (I)I
      // 32c: ldc2_w 6406674996023244136
      // 32f: lload 2
      // 330: pop2
      // 331: pop2
      // 332: invokestatic org/rusherhack/client/api/utils/InventoryUtils.swapSlots (II)V
      // 335: return
      // 336: aload 5
      // 338: ldc2_w 6408328048623797421
      // 33b: lload 2
      // 33c: invokedynamic á (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 341: ldc2_w 6406883212637275562
      // 344: lload 2
      // 345: pop2
      // 346: pop2
      // 347: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 34a: checkcast java/lang/Boolean
      // 34d: ldc2_w 6407605424694531432
      // 350: lload 2
      // 351: pop2
      // 352: pop2
      // 353: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 356: iload 4
      // 358: ifne 382
      // 35b: ifeq 3d7
      // 35e: goto 36b
      // 361: ldc2_w 6408017093277427771
      // 364: lload 2
      // 365: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36a: athrow
      // 36b: aload 0
      // 36c: ldc2_w 6408782822476861481
      // 36f: lload 2
      // 370: pop2
      // 371: pop2
      // 372: invokevirtual net/minecraft/class_2813.comp_3844 ()S
      // 375: goto 382
      // 378: ldc2_w 6408017093277427771
      // 37b: lload 2
      // 37c: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 381: athrow
      // 382: bipush 5
      // 383: bipush 1
      // 384: dup
      // 385: pop2
      // 386: iload 4
      // 388: ifne 3d4
      // 38b: if_icmplt 3d7
      // 38e: goto 39b
      // 391: ldc2_w 6408017093277427771
      // 394: lload 2
      // 395: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39a: athrow
      // 39b: aload 0
      // 39c: ldc2_w 6408782822476861481
      // 39f: lload 2
      // 3a0: pop2
      // 3a1: pop2
      // 3a2: invokevirtual net/minecraft/class_2813.comp_3844 ()S
      // 3a5: iload 4
      // 3a7: ifne 3ed
      // 3aa: goto 3b7
      // 3ad: ldc2_w 6408017093277427771
      // 3b0: lload 2
      // 3b1: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b6: athrow
      // 3b7: sipush 5711
      // 3ba: ldc2_w 3587920915176185699
      // 3bd: lload 2
      // 3be: lxor
      // 3bf: invokedynamic n (IJ)I bsm=org/rusherhack/client/impl/Module_E56D34.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c4: bipush 1
      // 3c5: dup
      // 3c6: pop2
      // 3c7: goto 3d4
      // 3ca: ldc2_w 6408017093277427771
      // 3cd: lload 2
      // 3ce: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d3: athrow
      // 3d4: if_icmplt 3d8
      // 3d7: return
      // 3d8: aload 5
      // 3da: aload 0
      // 3db: ldc2_w 6408782822476861481
      // 3de: lload 2
      // 3df: pop2
      // 3e0: pop2
      // 3e1: invokevirtual net/minecraft/class_2813.comp_3844 ()S
      // 3e4: ldc2_w 6408702765849312882
      // 3e7: lload 2
      // 3e8: invokedynamic R (Ljava/lang/Object;IJJ)Z bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ed: iload 4
      // 3ef: ifne 41e
      // 3f2: ifeq 403
      // 3f5: goto 402
      // 3f8: ldc2_w 6408017093277427771
      // 3fb: lload 2
      // 3fc: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 401: athrow
      // 402: return
      // 403: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, net/minecraft/class_1799.method_7960 ()Z, (Lnet/minecraft/class_1799;)Z ]
      // 408: bipush 1
      // 409: dup
      // 40a: pop2
      // 40b: bipush 3
      // 40c: bipush 1
      // 40d: ishr
      // 40e: dup
      // 40f: dup_x1
      // 410: dup
      // 411: pop2
      // 412: ldc2_w 6409150277182397233
      // 415: lload 2
      // 416: pop2
      // 417: pop2
      // 418: checkcast java/util/function/Predicate
      // 41b: invokestatic org/rusherhack/client/api/utils/InventoryUtils.findItem (Ljava/util/function/Predicate;ZZ)I
      // 41e: dup
      // 41f: istore 6
      // 421: bipush -1
      // 422: bipush 1
      // 423: dup
      // 424: pop2
      // 425: iload 4
      // 427: ifne 471
      // 42a: if_icmpne 43b
      // 42d: goto 43a
      // 430: ldc2_w 6408017093277427771
      // 433: lload 2
      // 434: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 439: athrow
      // 43a: return
      // 43b: aload 1
      // 43c: bipush 3
      // 43d: bipush 1
      // 43e: ishr
      // 43f: dup
      // 440: dup
      // 441: pop2
      // 442: ldc2_w 6407951909156433332
      // 445: lload 2
      // 446: pop2
      // 447: pop2
      // 448: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 44b: iload 6
      // 44d: bipush 5
      // 44e: bipush 3
      // 44f: ishr
      // 450: bipush 1
      // 451: dup
      // 452: pop2
      // 453: ldc2_w 6407762239052869619
      // 456: lload 2
      // 457: pop2
      // 458: pop2
      // 459: invokestatic org/rusherhack/client/api/utils/InventoryUtils.clickSlot (IZ)V
      // 45c: iload 6
      // 45e: aload 0
      // 45f: ldc2_w 6408782822476861481
      // 462: lload 2
      // 463: pop2
      // 464: pop2
      // 465: invokevirtual net/minecraft/class_2813.comp_3844 ()S
      // 468: ldc2_w 6407033697278927521
      // 46b: lload 2
      // 46c: pop2
      // 46d: pop2
      // 46e: invokestatic org/rusherhack/client/api/utils/InventoryUtils.invToHotbarSlot (I)I
      // 471: ldc2_w 6406674996023244136
      // 474: lload 2
      // 475: pop2
      // 476: pop2
      // 477: invokestatic org/rusherhack/client/api/utils/InventoryUtils.swapSlots (II)V
      // 47a: return
      // 47b: goto 14e
      // 47e: aload 5
      // 480: ldc2_w 6408328048623797421
      // 483: lload 2
      // 484: invokedynamic á (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 489: ldc2_w 6406883212637275562
      // 48c: lload 2
      // 48d: pop2
      // 48e: pop2
      // 48f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 492: checkcast java/lang/Boolean
      // 495: ldc2_w 6407605424694531432
      // 498: lload 2
      // 499: pop2
      // 49a: pop2
      // 49b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 49e: iload 4
      // 4a0: ifne 4ca
      // 4a3: ifeq 51f
      // 4a6: goto 4b3
      // 4a9: ldc2_w 6408017093277427771
      // 4ac: lload 2
      // 4ad: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b2: athrow
      // 4b3: aload 0
      // 4b4: ldc2_w 6408782822476861481
      // 4b7: lload 2
      // 4b8: pop2
      // 4b9: pop2
      // 4ba: invokevirtual net/minecraft/class_2813.comp_3844 ()S
      // 4bd: goto 4ca
      // 4c0: ldc2_w 6408017093277427771
      // 4c3: lload 2
      // 4c4: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c9: athrow
      // 4ca: bipush 5
      // 4cb: bipush 1
      // 4cc: dup
      // 4cd: pop2
      // 4ce: iload 4
      // 4d0: ifne 51c
      // 4d3: if_icmplt 51f
      // 4d6: goto 4e3
      // 4d9: ldc2_w 6408017093277427771
      // 4dc: lload 2
      // 4dd: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e2: athrow
      // 4e3: aload 0
      // 4e4: ldc2_w 6408782822476861481
      // 4e7: lload 2
      // 4e8: pop2
      // 4e9: pop2
      // 4ea: invokevirtual net/minecraft/class_2813.comp_3844 ()S
      // 4ed: iload 4
      // 4ef: ifne 535
      // 4f2: goto 4ff
      // 4f5: ldc2_w 6408017093277427771
      // 4f8: lload 2
      // 4f9: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fe: athrow
      // 4ff: sipush 5711
      // 502: ldc2_w 3587920915176185699
      // 505: lload 2
      // 506: lxor
      // 507: invokedynamic n (IJ)I bsm=org/rusherhack/client/impl/Module_E56D34.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50c: bipush 1
      // 50d: dup
      // 50e: pop2
      // 50f: goto 51c
      // 512: ldc2_w 6408017093277427771
      // 515: lload 2
      // 516: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51b: athrow
      // 51c: if_icmplt 520
      // 51f: return
      // 520: aload 5
      // 522: aload 0
      // 523: ldc2_w 6408782822476861481
      // 526: lload 2
      // 527: pop2
      // 528: pop2
      // 529: invokevirtual net/minecraft/class_2813.comp_3844 ()S
      // 52c: ldc2_w 6408702765849312882
      // 52f: lload 2
      // 530: invokedynamic R (Ljava/lang/Object;IJJ)Z bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 535: iload 4
      // 537: ifne 56e
      // 53a: ifeq 54b
      // 53d: goto 54a
      // 540: ldc2_w 6408017093277427771
      // 543: lload 2
      // 544: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E56D34.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 549: athrow
      // 54a: return
      // 54b: aload 1
      // 54c: bipush 5
      // 54d: bipush 2
      // 54e: ishr
      // 54f: dup
      // 550: dup
      // 551: pop2
      // 552: ldc2_w 6407951909156433332
      // 555: lload 2
      // 556: pop2
      // 557: pop2
      // 558: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 55b: aload 0
      // 55c: ldc2_w 6407241360098788543
      // 55f: lload 2
      // 560: pop2
      // 561: pop2
      // 562: invokevirtual net/minecraft/class_2813.comp_3845 ()B
      // 565: ldc2_w 6406641462616135383
      // 568: lload 2
      // 569: pop2
      // 56a: pop2
      // 56b: invokestatic org/rusherhack/client/api/utils/InventoryUtils.hotbarToInvSlot (I)I
      // 56e: aload 0
      // 56f: ldc2_w 6408782822476861481
      // 572: lload 2
      // 573: pop2
      // 574: pop2
      // 575: invokevirtual net/minecraft/class_2813.comp_3844 ()S
      // 578: ldc2_w 6407033697278927521
      // 57b: lload 2
      // 57c: pop2
      // 57d: pop2
      // 57e: invokestatic org/rusherhack/client/api/utils/InventoryUtils.invToHotbarSlot (I)I
      // 581: ldc2_w 6406674996023244136
      // 584: lload 2
      // 585: pop2
      // 586: pop2
      // 587: invokestatic org/rusherhack/client/api/utils/InventoryUtils.swapSlots (II)V
      // 58a: return
   }

   public Module_E56D34() {
      long var1 = a ^ 48225854505719L;
      short var10006 = 6981;
      long var10007 = 1768575434309321245L ^ var1;
      short var14 = 17578;
      long var10008 = 4656158445294231029L ^ var1;
      var10008 = 8100376291773457694L;
      super("XCarry", "Hold items in your crafting table slots", ModuleCategory.PLAYER);
      short var21 = 31696;
      long var10009 = 7113817266713207434L ^ var1;
      var10009 = 8103121348274374158L;
      String var22 = "Cancel";
      int var28 = 3 ^ 3;
      boolean var10011 = true;
      long var10010 = 8100664748202977452L;
      this.c = new BooleanSetting(var22, Boolean.valueOf((boolean)var28));
      short var15 = 7787;
      var10008 = 7929696570833422130L ^ var1;
      var10008 = 8103121348274374158L;
      String var16 = "ShiftClick";
      int var25 = 3 >> 2;
      boolean var31 = true;
      var10009 = 8100664748202977452L;
      this.Ş = new BooleanSetting(var16, Boolean.valueOf((boolean)var25));
      var10006 = 19137;
      var10007 = 9001174397438595994L ^ var1;
      var10007 = 8103121348274374158L;
      String var13 = "ArmorSlots";
      int var19 = 3 >> 2;
      boolean var30 = true;
      var10008 = 8100664748202977452L;
      this.І = new BooleanSetting(var13, Boolean.valueOf((boolean)var19));
      long var10003 = 8100494837286376263L;
      կ = this;
      boolean var3 = true;
      Setting[] var10001 = new Setting[3];
      boolean var4 = true;
      int var5 = 2 & 5;
      int var10005 = 1;
      long var7 = 8100059360692441818L;
      var10001[var5] = this.c;
      int var6 = 4 ^ 5;
      var10005 = 4 ^ 5;
      long var9 = 8101429277486400528L;
      var10001[var6] = this.Ş;
      boolean var10 = true;
      long var11 = 8100531124720692265L;
      var10001[2] = this.І;
      e<"R">(this, var10001, 8099866578939355564L, var1);
   }

   private boolean Ľ(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_E56D34.a J
      // 03: ldc2_w 15471281317504
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 1449351294853747783
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.ς ()I
      // 11: istore 4
      // 13: aload 0
      // 14: astore 5
      // 16: ldc2_w 1441802445378020535
      // 19: lload 2
      // 1a: pop2
      // 1b: pop2
      // 1c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1f: ldc2_w 1448665008926679889
      // 22: lload 2
      // 23: pop2
      // 24: pop2
      // 25: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 28: ldc2_w 1449232691582607087
      // 2b: lload 2
      // 2c: pop2
      // 2d: pop2
      // 2e: getfield net/minecraft/class_1657.field_7498 Lnet/minecraft/class_1723;
      // 31: iload 1
      // 32: ldc2_w 1448437768355883459
      // 35: lload 2
      // 36: pop2
      // 37: pop2
      // 38: invokevirtual net/minecraft/class_1703.method_7611 (I)Lnet/minecraft/class_1735;
      // 3b: ldc2_w 1449712091715512742
      // 3e: lload 2
      // 3f: pop2
      // 40: pop2
      // 41: invokevirtual net/minecraft/class_1735.method_7677 ()Lnet/minecraft/class_1799;
      // 44: dup
      // 45: astore 0
      // 46: ldc2_w 1442269887777889324
      // 49: lload 2
      // 4a: pop2
      // 4b: pop2
      // 4c: invokevirtual net/minecraft/class_1799.method_7960 ()Z
      // 4f: iload 4
      // 51: ifeq cc
      // 54: ifne b8
      // 57: goto 67
      // 5a: ldc2_w 1449831553879631048
      // 5d: lload 2
      // 5e: pop2
      // 5f: pop2
      // 60: checkcast net/minecraft/class_151
      // 63: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 66: athrow
      // 67: iload 1
      // 68: iload 4
      // 6a: ifeq d1
      // 6d: goto 7d
      // 70: ldc2_w 1449831553879631048
      // 73: lload 2
      // 74: pop2
      // 75: pop2
      // 76: checkcast net/minecraft/class_151
      // 79: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7c: athrow
      // 7d: ldc2_w 1441908720512335143
      // 80: lload 2
      // 81: pop2
      // 82: pop2
      // 83: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getEquipmentSlot (I)Lnet/minecraft/class_1304;
      // 86: ldc2_w 1441802445378020535
      // 89: lload 2
      // 8a: pop2
      // 8b: pop2
      // 8c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 8f: ldc2_w 1448665008926679889
      // 92: lload 2
      // 93: pop2
      // 94: pop2
      // 95: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 98: aload 0
      // 99: ldc2_w 1449292541254422756
      // 9c: lload 2
      // 9d: pop2
      // 9e: pop2
      // 9f: checkcast net/minecraft/class_1799
      // a2: invokevirtual net/minecraft/class_1309.method_32326 (Lnet/minecraft/class_1799;)Lnet/minecraft/class_1304;
      // a5: if_acmpne cd
      // a8: goto b8
      // ab: ldc2_w 1449831553879631048
      // ae: lload 2
      // af: pop2
      // b0: pop2
      // b1: checkcast net/minecraft/class_151
      // b4: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b7: athrow
      // b8: bipush 1
      // b9: dup
      // ba: dup
      // bb: pop2
      // bc: goto cc
      // bf: ldc2_w 1449831553879631048
      // c2: lload 2
      // c3: pop2
      // c4: pop2
      // c5: checkcast net/minecraft/class_151
      // c8: invokestatic org/rusherhack/client/impl/Module_E56D34.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // cb: athrow
      // cc: ireturn
      // cd: bipush 0
      // ce: bipush 1
      // cf: dup
      // d0: pop2
      // d1: ireturn
   }

   static {
      b();
      long var11 = a ^ 89526726958195L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[5];
      int var18 = 0;
      String var17 = "\u00995âoúïê\u009f*h\u0099]\u007fOº¼%¿¹åà\u000eî³hpÍéq.ÂÈ\u0010{Ð\u008a\u0085Ô\u0017 m½=ÿª\u001cÉ¥- ±&¼2½ér\u0012ë\u0019¤\u000eØÑqgªK4\u000b\u0016\u0099°h^^»\u001f½îL\u000b";
      int var19 = "\u00995âoúïê\u009f*h\u0099]\u007fOº¼%¿¹åà\u000eî³hpÍéq.ÂÈ\u0010{Ð\u008a\u0085Ô\u0017 m½=ÿª\u001cÉ¥- ±&¼2½ér\u0012ë\u0019¤\u000eØÑqgªK4\u000b\u0016\u0099°h^^»\u001f½îL\u000b"
         .length();
      char var16 = ' ';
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
                     e = new String[5];
                     j = new HashMap(13);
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
                     String var4 = "·§ÄkÇ²\u00ad\u0018DpìÖU<\u0007@;O\u000b³:¸/\u0096";
                     int var5 = "·§ÄkÇ²\u00ad\u0018DpìÖU<\u0007@;O\u000b³:¸/\u0096".length();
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

                     g = var6;
                     i = new Integer[3];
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

                  var17 = "cÊ\u009f\u001c\u0018Â\u000fô¶\u009a\u0004\u008fìòÃ}@ ñ§\u0019\u009b\u007fV\u008f\u00advó\u0001\u0004g÷ß'®l\u0001\u0084,¬Ä\u0005Ðød<?V\u0004/\u0080*Ø\u0016\u0013Ê\u000eúíù¯Ï\u000e2>á\u0098\u0016³\u0092É\t\u0089]ì£fÖã\u001d¸";
                  var19 = "cÊ\u009f\u001c\u0018Â\u000fô¶\u009a\u0004\u008fìòÃ}@ ñ§\u0019\u009b\u007fV\u008f\u00advó\u0001\u0004g÷ß'®l\u0001\u0084,¬Ä\u0005Ðød<?V\u0004/\u0080*Ø\u0016\u0013Ê\u000eúíù¯Ï\u000e2>á\u0098\u0016³\u0092É\t\u0089]ì£fÖã\u001d¸"
                     .length();
                  var16 = 16;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 10559;
      if (e[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])f.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_E56D34", var10);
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
         e[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return e[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_E56D34" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 4557;
      if (i[var3] == null) {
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
         long var5 = g[var3];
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
         Object[] var9 = (Object[])j.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_E56D34", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         i[var3] = var15;
      }

      return i[var3];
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_E56D34" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 30;
               case 1 -> 13;
               case 2 -> 52;
               case 3 -> 14;
               case 4 -> 57;
               case 5 -> 15;
               case 6 -> 51;
               case 7 -> 20;
               case 8 -> 33;
               case 9 -> 31;
               case 10 -> 4;
               case 11 -> 46;
               case 12 -> 0;
               case 13 -> 25;
               case 14 -> 63;
               case 15 -> 27;
               case 16 -> 54;
               case 17 -> 12;
               case 18 -> 17;
               case 19 -> 28;
               case 20 -> 44;
               case 21 -> 3;
               case 22 -> 43;
               case 23 -> 47;
               case 24 -> 10;
               case 25 -> 55;
               case 26 -> 49;
               case 27 -> 2;
               case 28 -> 11;
               case 29 -> 24;
               case 30 -> 21;
               case 31 -> 1;
               case 32 -> 40;
               case 33 -> 59;
               case 34 -> 32;
               case 35 -> 39;
               case 36 -> 41;
               case 37 -> 19;
               case 38 -> 60;
               case 39 -> 61;
               case 40 -> 7;
               case 41 -> 5;
               case 42 -> 48;
               case 43 -> 56;
               case 44 -> 50;
               case 45 -> 18;
               case 46 -> 53;
               case 47 -> 6;
               case 48 -> 35;
               case 49 -> 34;
               case 50 -> 9;
               case 51 -> 38;
               case 52 -> 37;
               case 53 -> 58;
               case 54 -> 36;
               case 55 -> 22;
               case 56 -> 16;
               case 57 -> 42;
               case 58 -> 23;
               case 59 -> 8;
               case 60 -> 29;
               case 61 -> 26;
               case 62 -> 62;
               default -> 45;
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
      k[0] = "\u000etqZ\u00191\u0012ns\u0006\u0003%\u0002m8\u0017\u0007-\u0004hbZ\u0002)\u0011j8Ր";
      k[1] = "ZyDns\u0012FcF2i\u0006V`\r#n\u0015P%P%u\u0013\\eDnC\bZgF!o4P\u007fW)o\u0000";
      k[2] = "/\u001d08r\u0005$\u0012!w\u001e\u0006*\u0010#82";
      k[3] = boolean.class;
      l[3] = "java/lang/Boolean";
      k[4] = "\u001aS\u0017\u0018Bi\u0006I\u0015DX}\u0016J^U_n\u0010\u000f\u0013Y]q\u0014O\u0014\u0018ss\u0018L\u0011XTI\u0001H\u001cE";
      k[5] = "Z!\u0013\u001aUXQ.\u0002U(@B)\u000b\u001c";
      k[6] = "\u00135\t\u0013/\u0018\u000f/\u000bO5\f\u001f,@^1\u0004\u0019)\u001a\u0013<\u001d\u0015i\bX<\u0019\t5\u000b\u00130\u0002\u00182\u0002Xs \u0013#\u001bQ8";
      k[7] = "V\u0003\u0018~rv\u007f:\u0004dp*e.\u0014g;;b=\u0012\"f=y;\u001ebrv^*\u0003x|6jt";
      k[8] = void.class;
      l[8] = "java/lang/Void";
      k[9] = "'>AD%\u0014;$C\u0018?\u0000+'\b\t;\b-\"RD6\u0011!b@\u000f6\u0015=>CD:\u000e,9J\u000fy,'(S\u00062\")8C\r8\u00131";
      k[10] = "RxI8\fSNbKd\u0016G^a\u0000u\u0012OXdZ8\u001fVT$[b\u0017JN$gx\bCS~Ad\u0007sIcBe";
      k[11] = int.class;
      l[11] = "java/lang/Integer";
      k[12] = "l0\ryy p*\u000f%c4`)D4g<f,\u001eyj%jl\u001f#b9pl##n8V6\u0003;x";
      k[13] = "bFpx\u0017\u0016bFg$\u001b\u0019x\rg:\u001b\f\u007f|5aCF";
      k[14] = "65\"\u001c\u000fK655@\u0003D,~5^\u0003Q+\u000fe\u0003R";
      k[15] = "H}!GJNH}6\u001bFAR66\u0005FTUGb]\u0011";
      k[16] = "J*`L6gV0b\u0010,sF3)\u0001+`@vt\u00070fL6`L\u0017wQ,n\f#";
      k[17] = "(Z\u000bD\u0013q#U\u001a\u000br\u007f(^\u001eQ";
      k[18] = "&>-_\u0016Z&>:\u0003\u001aU<u:\u001d\u001a@;\u0004kIJ\u0006";
      k[19] = "\u0007\u00026|\u0010+\u0007\u0002! \u001c$\u001dI!>\u001c1\u001a8seOq";
      k[20] = "[u\u000b\u001b y[u\u001cG,vA>\u001cY,cFON\u0002~%";
      k[21] = "]3-\u0018;\u0018]3:D7\u0017Gx:Z7\u0002@\tk\u000egB";
      k[22] = byte.class;
      l[22] = "java/lang/Byte";
      k[23] = "K\u001c>$m%W\u0006<xw1G\u0005wis9A\u0000-$~ M@<|z>P\u001dwdz$S\u0001+a1\u0015R\u000b7~O1G\u0005<~";
      k[24] = "s\u000b\u0002&][s\u000b\u0015zQTi@\u0015dQAn1D=\t\u0004";
      k[25] = "\u0004_B\f\u001cS\u0018E@P\u0006G\bF\u000bA\u0002O\u000eCQ\f\u0007K\u001bA\u000bȺ";
      k[26] = "\rtE\u001e]%\rtRBQ*\u0017?R\\Q?\u0010N\u0000\u0007\u0001\u007f";
      k[27] = "\u001b;Y\fp#\u0007![Pj7\u0017\"\u0010An?\u0011'J\fk;\u0004%\u0010ñ";
      k[28] = "LQ";
      k[29] = "\u001b\u0019{\u0000-b\u0007\u0003y\\7v\u0017\u00002M0e\u0011EyX:y\u0000EhW/rZ.jK1c7\nrM:{\u0018\n~B:";
      k[30] = "q~n\u000fooq~ySc`k5yMculD+\u00143";
      k[31] = short.class;
      l[31] = "java/lang/Short";
      k[32] = "z\u0001\tX\fgf\u001b\u000b\u0004\u0016sv\u0018@\u0015\u0012{p\u001d\u001aX\u001fb|])\u001a\u0011pt\u001f\u001d";
      k[33] = "tKjm2\u0010jCp\"z\u0010pIhes\u000b0znix\f}Khi";
      k[34] = "m1I\u001de/m1^Ai wz^_i5p\u000b\f\u00008r";
      k[35] = "*\bZPmgzIXP\nurH@\u0002pIruL\u0015QqrH*TmjsNA\u0007ixr4\u0015\fuso_F\bgr\u0015";
      k[36] = "ou\u000b\u001f#\u0003?4\t\u001fD\n/ \u0003\u007f \u0016,2{\u001b#\u000e63\u0010H'\u001c7IDC;\u0017*\"\u0017G)\u0016PwDMu\fj/\tJ9q";
      k[37] = "\u001d4f;\t\rJ'<;h\u0016V\u0001& \u000f\r-ye\u007f\u0016GD#.(\u0004w\u0017s= \u0002GU77;h";
      k[38] = "F.qR\u0007RN 6Z`ZNs,Q7\r\u0010$t=\tH\u0012lyXP\u0004Rf";
      k[39] = "lzqUvBcmo\u0017\u001dBkjNCyPk\u0016{\u0017r\u0014{i(MsG\u0006";
      k[40] = "V\u0019[\u001a:mR\u0017Bgė]\u0000[C\u0007#a\u0006\\\u0006\u001b";
      k[41] = "C[w\u007f&l\u0013\u001au\u007fA\u007f\u001a\u0019[#\u0001y\u0000\rn>\u001az\u001b\u001b\u0007{&a\u001a\u001dl(\"s\u001bg8#>x\u0006\fk',y|";
      k[42] = "D$:yPXU!o{;\u0002Ed1$W0\u0013&h}\u000bg\u0017\u007f.%A\fD{<$;";
      k[43] = "Z<1T\u000b{\n9r]{%[)*]\u0017\u0017\tks\u0003{\u007fQ*,@\u0010,U8-:\u0017>H$:\u0005\u0006q\\4J";
      k[44] = "-s\u001dIg]*q[L\rO'f\\q6\u0014|>$Hq\u0015qj\u001aE`I*\u0003";
      k[45] = "\t\u001e@opM\u0018GS&\u000fE\u000b[t~dI\u000b[,xsZ\u0003UH+o[\u0004'";
      k[46] = "$+S\u0001=-,uX\u000e@ĀE,]\u001b&>.\u007fY\t'D";
      k[47] = "[\f|#\u001e\u0012_\u0018<kx\u000f@\u0005-t\u0011\f:V+m\u001e\u0012Q\u0005/\u007f\u001fh";
      k[48] = "-{f5&\u0014}ll6\u0016ȎLay5r\u0014,iz?r";
      k[49] = " {[_g\rv#\u0019\u000b\u0019\u001c}%\u0000Xp\u0010D+\u0000Htv y\u0005PsFb=\u000fK\u0019";
      k[50] = "cz/S\u0001k>-s\t{j2y(B\u0007}%M$E\u0007q9y29F)0r;X\u0007`:rI\u0007Dynks_\t~\"\u0016";
      k[51] = "\u0014\u001e\"\u0014>\fD_ \u0014Y\u0015OC9L\u0002\u001aL^R\u0010>\u0001MX9C:\u0013L\"h\u00148\u001bA\u0012*P2\u0000+\u001cmFh\u0003\u0011D A$~";
      k[52] = "8wT)a3<yMTq\u0003n5L4x?h2\t(";
      k[53] = "\u0014 /R<I\u0005o;BL\u0013\u0015\"1D !G`n\u001cLGAd/\u0013%\u001d\n3=#";
      k[54] = "\u0018\")RKo\u0005l)N%d\u0016o\u0010ACt\u0016w?EI\u001fA(:MO/\u0003l0V%!DzjU\u001fy\t}&(";
      k[55] = "Au%NN\u000fE{<3\\?J3<\tZC\u0015w&Z5[\u0014r}\\I\u0004Ph.3";
      k[56] = "\u001c\u0018\u0011y'G\u0014F\u001avZϤ}\u001f\u001fc<T\u0016L\u001bq=.";
      k[57] = "3\b\u001d\u0016,Un\u001fJA\u001d5I,!1Gm3\b\u001d\u0016,Un\u001fJA";
      k[58] = "fj)C@(bd0>՜\u0018fj)C@(bd0";
      k[59] = "=~\u000b)m\u000b9p\u0012TИ;k<\u00134t\u0007m;V(";
      k[60] = "r-vjP'u/0o:5x87R\u0001n#gO:]!y'$iY3x]";
      k[61] = "v\u0018#_F4 @a\u000b81%EaX\u007f!L\u001b'T]%|Yc^FOv\u0018#_F4 @a\u000b8";
      k[62] = "\u0013|\u000fQY*J0O[h!\u001bmVO?pF1\u0002#\u0004&\u0001nB\u0018T#Bg";
      k[63] = "*j=\u0017f s&}\u001dW .j`\u0002;\u0012x,;_iEr/:\u001bg,(dm\tW\"\u007fs>U))9hke";
      k[64] = "}\u001d\u0010?J[/Z\by%\u000fF\u001c\u000e+[\u0019|HZx^#}B\u0001?\u001f\u0019)\u0016R:%";
      k[65] = ")\u001ay(O9-\u0014`Uā\ty\u0001d3Nb*\u0005v243}\u0007~?\u0004q9\reU";
      k[66] = "u(\u0010\u0006\nQr*V\u0003`C\u007f=Q>[\u0018$d)\r\u0002Yw\"L\t[I)X";
      k[67] = "@t;aND\u001a?ls~H\u001c1ax\u0012zN|?'~\u0017J,duNU\u000e&\u007f\u001f";
      k[68] = "\u0016)\u0017VMF\u0011+QS'T\u001c<Vn\u001c\u000fGg.XB\u000fJ?T\\VO\u0002Y";
      k[69] = "+#\rBY\f 8\b\u0000#\u0003%_]\t\u001a\t)9U\u0007]\u0001";
      k[70] = "J2aF#T\u001ascFDI\u0018r\\\u00049G\rk|\u001b8}\u0011im}{A\nhk\u0016(E\u0018i\u0011\u001axCK>o\u0011>X\u001e\u000e";
      k[71] = "Y \u001cp\u0018;\ta\u001ep\u007f'\u0007z\u0000\n\u0003$\u0003\u001c\nq\u0016x\u0014|\u0014{\u0010)f&W*\u001a#Vd\u0013 \u0001I\\'\r.\u0015y\u001ec\u00075\u007fv\u0001c\n1\u0014%\u0005q\u000bK";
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
               var12 = D(1234082900730791L, 0L);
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
               var23 = D(1234082900730791L, 0L);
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
               var23 = D(1234082900730791L, 0L);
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
         if (var8 != 225 && var8 != 251 && var8 != 'w' && var8 != 'm') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'R') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 216) {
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
            } else if (var8 == 251) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'w') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_E56D34" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
