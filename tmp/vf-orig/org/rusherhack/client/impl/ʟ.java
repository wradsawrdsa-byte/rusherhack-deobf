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
import net.minecraft.class_151;
import net.minecraft.class_746;
import org.rusherhack.client.api.events.client.EventTimerSpeed;
import org.rusherhack.client.api.events.network.EventPacket.Receive;
import org.rusherhack.client.api.events.network.EventPacket.Send;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ʟ extends ToggleableModule {
   private int ş;
   private double Ą;
   public static ʟ Ň;
   private final BooleanSetting Ơ;
   public static boolean ȝ;
   private final BooleanSetting ɏ;
   public final EnumSetting<Ȫ> ɇ;
   private final BooleanSetting ˡ;
   private final BooleanSetting Ɵ;
   private int ң;
   private float ӻ;
   private final NumberSetting<Float> ι;
   private double ó;
   private final BooleanSetting ɕ;
   private boolean C;
   private static final long a = yd.a(-4387560180685759364L, 8025184369498107297L, MethodHandles.lookup().lookupClass()).a(177492705368315L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[173];
   private static final String[] k = new String[173];

   public double b() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/ʟ.a J
      // 03: ldc2_w 497478139779
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 6
      // 0b: ldc2_w -6222735873158003281
      // 0e: lload 1
      // 0f: invokedynamic E (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14: ldc2_w 0.2873
      // 17: dstore 4
      // 19: astore 3
      // 1a: ldc2_w -6226913910096958246
      // 1d: lload 1
      // 1e: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23: ldc2_w -6225540884695743082
      // 26: lload 1
      // 27: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: aload 3
      // 2d: ifnull 5f
      // 30: ifnull d4
      // 33: goto 40
      // 36: ldc2_w -6222106319879508296
      // 39: lload 1
      // 3a: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: athrow
      // 40: ldc2_w -6226913910096958246
      // 43: lload 1
      // 44: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: ldc2_w -6225540884695743082
      // 4c: lload 1
      // 4d: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: goto 5f
      // 55: ldc2_w -6222106319879508296
      // 58: lload 1
      // 59: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: ldc2_w -6224743241405764610
      // 62: lload 1
      // 63: invokedynamic ë (JJ)Lnet/minecraft/class_6880; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: ldc2_w -6220412621676744174
      // 6b: lload 1
      // 6c: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: aload 3
      // 72: ifnull bf
      // 75: ifeq d4
      // 78: goto 85
      // 7b: ldc2_w -6222106319879508296
      // 7e: lload 1
      // 7f: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: athrow
      // 85: ldc2_w -6226913910096958246
      // 88: lload 1
      // 89: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: ldc2_w -6225540884695743082
      // 91: lload 1
      // 92: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: ldc2_w -6224743241405764610
      // 9a: lload 1
      // 9b: invokedynamic ë (JJ)Lnet/minecraft/class_6880; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: ldc2_w -6224009505408130445
      // a3: lload 1
      // a4: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1293; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9: ldc2_w -6222420222691196192
      // ac: lload 1
      // ad: invokedynamic Ñ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: goto bf
      // b5: ldc2_w -6222106319879508296
      // b8: lload 1
      // b9: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: athrow
      // bf: istore 0
      // c0: dload 4
      // c2: dconst_1
      // c3: ldc2_w 0.2
      // c6: iload 0
      // c7: bipush 4
      // c8: bipush 5
      // c9: ixor
      // ca: dup
      // cb: dup
      // cc: pop2
      // cd: iadd
      // ce: i2d
      // cf: dmul
      // d0: dadd
      // d1: dmul
      // d2: dstore 4
      // d4: dload 4
      // d6: dreturn
      // try (12 -> 21): 22 net/minecraft/class_151
      // try (20 -> 32): 33 net/minecraft/class_151
      // try (37 -> 46): 47 net/minecraft/class_151
      // try (45 -> 66): 67 net/minecraft/class_151
   }

   @Subscribe
   private void բ(EventPlayerUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/ʟ.a J
      // 003: ldc2_w 24012506396668
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6783701882595553840
      // 00b: lload 2
      // 00c: invokedynamic E (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: ldc2_w -6781618870640589992
      // 01a: lload 2
      // 01b: invokedynamic ë (JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: ifeq 02e
      // 023: return
      // 024: ldc2_w -6784190283418016057
      // 027: lload 2
      // 028: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: athrow
      // 02e: ldc2_w -6779435386510547803
      // 031: lload 2
      // 032: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: ldc2_w -6780879344372675095
      // 03a: lload 2
      // 03b: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: ldc2_w -6785565122115908823
      // 043: lload 2
      // 044: invokedynamic Ñ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: ldc2_w -6779435386510547803
      // 04c: lload 2
      // 04d: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: ldc2_w -6780879344372675095
      // 055: lload 2
      // 056: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: ldc2_w -6785236471417398289
      // 05e: lload 2
      // 05f: invokedynamic ù (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: dsub
      // 065: dstore 5
      // 067: ldc2_w -6779435386510547803
      // 06a: lload 2
      // 06b: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: ldc2_w -6780879344372675095
      // 073: lload 2
      // 074: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: ldc2_w -6786437411865949788
      // 07c: lload 2
      // 07d: invokedynamic Ñ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: ldc2_w -6779435386510547803
      // 085: lload 2
      // 086: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: ldc2_w -6780879344372675095
      // 08e: lload 2
      // 08f: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: ldc2_w -6784406340642291695
      // 097: lload 2
      // 098: invokedynamic ù (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: dsub
      // 09e: dstore 7
      // 0a0: aload 1
      // 0a1: dload 5
      // 0a3: dup2
      // 0a4: dmul
      // 0a5: dload 7
      // 0a7: dup2
      // 0a8: dmul
      // 0a9: dadd
      // 0aa: ldc2_w -6781547329362861318
      // 0ad: lload 2
      // 0ae: invokedynamic E (DJJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: ldc2_w -6785381205716266951
      // 0b6: lload 2
      // 0b7: invokedynamic È (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: ldc2_w -6783863191753024854
      // 0bf: lload 2
      // 0c0: invokedynamic ë (JJ)Lorg/rusherhack/client/impl/ҵ; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: aload 4
      // 0c7: ifnull 103
      // 0ca: ldc2_w -6783990818409359716
      // 0cd: lload 2
      // 0ce: invokedynamic ù (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: ifne 10f
      // 0d6: goto 0e3
      // 0d9: ldc2_w -6784190283418016057
      // 0dc: lload 2
      // 0dd: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: aload 1
      // 0e4: ldc2_w -6779793783545795677
      // 0e7: lload 2
      // 0e8: invokedynamic ù (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: ldc2_w -6782902742985386497
      // 0f0: lload 2
      // 0f1: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: goto 103
      // 0f9: ldc2_w -6784190283418016057
      // 0fc: lload 2
      // 0fd: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: athrow
      // 103: ldc2_w -6785692965406302470
      // 106: lload 2
      // 107: invokedynamic ë (JJ)Lorg/rusherhack/client/impl/Ȫ; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: if_acmpeq 11a
      // 10f: return
      // 110: ldc2_w -6784190283418016057
      // 113: lload 2
      // 114: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: athrow
      // 11a: ldc2_w 1.5
      // 11d: pop2
      // 11e: ldc2_w -6779435386510547803
      // 121: lload 2
      // 122: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: ldc2_w -6782694625360368887
      // 12a: lload 2
      // 12b: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: ldc2_w -6779435386510547803
      // 133: lload 2
      // 134: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: ldc2_w -6780879344372675095
      // 13c: lload 2
      // 13d: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: ldc2_w -6779435386510547803
      // 145: lload 2
      // 146: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: ldc2_w -6780879344372675095
      // 14e: lload 2
      // 14f: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: ldc2_w -6779875441953669056
      // 157: lload 2
      // 158: invokedynamic Ñ (Ljava/lang/Object;JJ)Lnet/minecraft/class_238; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: ldc2_w 1.5
      // 160: ldc2_w -6780377424898924120
      // 163: lload 2
      // 164: invokedynamic E (DJJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: ldc2_w -6785360363837452867
      // 16c: lload 2
      // 16d: invokedynamic Ñ (Ljava/lang/Object;DJJ)Lnet/minecraft/class_238; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/ʟ.lambda$onMotionUpdate$5 (Lnet/minecraft/class_1297;)Z, (Lnet/minecraft/class_1297;)Z ]
      // 177: ldc2_w -6779663682300112981
      // 17a: lload 2
      // 17b: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: dup
      // 181: astore 0
      // 182: ldc2_w -6780542744521111523
      // 185: lload 2
      // 186: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: aload 4
      // 18d: ifnull 1b7
      // 190: ifne 1f9
      // 193: goto 1a0
      // 196: ldc2_w -6784190283418016057
      // 199: lload 2
      // 19a: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: athrow
      // 1a0: aload 0
      // 1a1: ldc2_w -6782737879828494548
      // 1a4: lload 2
      // 1a5: invokedynamic Ñ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: goto 1b7
      // 1ad: ldc2_w -6784190283418016057
      // 1b0: lload 2
      // 1b1: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: athrow
      // 1b7: i2d
      // 1b8: ldc2_w 0.08
      // 1bb: dmul
      // 1bc: ldc2_w -6781342287935358058
      // 1bf: lload 2
      // 1c0: invokedynamic E (DJJ)[D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: astore 0
      // 1c6: ldc2_w -6779435386510547803
      // 1c9: lload 2
      // 1ca: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: ldc2_w -6780879344372675095
      // 1d2: lload 2
      // 1d3: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d8: new net/minecraft/class_243
      // 1db: dup
      // 1dc: aload 0
      // 1dd: bipush 3
      // 1de: bipush 2
      // 1df: ishr
      // 1e0: bipush 1
      // 1e1: dup
      // 1e2: pop2
      // 1e3: daload
      // 1e4: dconst_0
      // 1e5: aload 0
      // 1e6: bipush 4
      // 1e7: bipush 5
      // 1e8: ixor
      // 1e9: dup
      // 1ea: dup
      // 1eb: pop2
      // 1ec: daload
      // 1ed: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 1f0: ldc2_w -6780669162314097995
      // 1f3: lload 2
      // 1f4: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: return
      // try (12 -> 17): 17 net/minecraft/class_151
      // try (61 -> 84): 85 net/minecraft/class_151
      // try (80 -> 96): 97 net/minecraft/class_151
      // try (101 -> 106): 106 net/minecraft/class_151
      // try (146 -> 152): 153 net/minecraft/class_151
      // try (151 -> 161): 162 net/minecraft/class_151
   }

   @Subscribe
   private void ʆ(Send param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/ʟ.a J
      // 003: ldc2_w 77773423171822
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -8157953522318089534
      // 00b: lload 2
      // 00c: invokedynamic E (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w -8156891441164333913
      // 01b: lload 2
      // 01c: invokedynamic Ñ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2596; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: dup
      // 022: astore 5
      // 024: aload 4
      // 026: ifnull 04b
      // 029: instanceof net/minecraft/class_2828
      // 02c: ifeq 147
      // 02f: goto 03c
      // 032: ldc2_w -8157173912915064363
      // 035: lload 2
      // 036: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: athrow
      // 03c: aload 5
      // 03e: goto 04b
      // 041: ldc2_w -8157173912915064363
      // 044: lload 2
      // 045: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: checkcast net/minecraft/class_2828
      // 04e: astore 0
      // 04f: ldc2_w -8146858913043911606
      // 052: lload 2
      // 053: invokedynamic ë (JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: aload 4
      // 05a: ifnull 0a2
      // 05d: ifne 147
      // 060: goto 06d
      // 063: ldc2_w -8157173912915064363
      // 066: lload 2
      // 067: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: athrow
      // 06d: aload 1
      // 06e: ldc2_w -8143908821002959695
      // 071: lload 2
      // 072: invokedynamic ù (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: ldc2_w -8157115626477946131
      // 07a: lload 2
      // 07b: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: checkcast org/rusherhack/client/impl/Ȫ
      // 083: ldc2_w -8157020150558637374
      // 086: lload 2
      // 087: invokedynamic ë (JJ)Lorg/rusherhack/client/impl/Ȫ; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: ldc2_w -8146927508551214967
      // 08f: lload 2
      // 090: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: goto 0a2
      // 098: ldc2_w -8157173912915064363
      // 09b: lload 2
      // 09c: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: athrow
      // 0a2: aload 4
      // 0a4: ifnull 0ce
      // 0a7: ifeq 147
      // 0aa: goto 0b7
      // 0ad: ldc2_w -8157173912915064363
      // 0b0: lload 2
      // 0b1: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: athrow
      // 0b7: aload 1
      // 0b8: ldc2_w -8145292903799854194
      // 0bb: lload 2
      // 0bc: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: goto 0ce
      // 0c4: ldc2_w -8157173912915064363
      // 0c7: lload 2
      // 0c8: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: athrow
      // 0ce: bipush 3
      // 0cf: bipush 1
      // 0d0: dup
      // 0d1: pop2
      // 0d2: if_icmpne 147
      // 0d5: aload 0
      // 0d6: checkcast org/rusherhack/client/api/accessors/packet/IMixinServerboundMovePlayerPacket
      // 0d9: aload 0
      // 0da: ldc2_w -8144540000001176649
      // 0dd: lload 2
      // 0de: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: ldc2_w -8144996031654190341
      // 0e6: lload 2
      // 0e7: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: ldc2_w -8143946591944916885
      // 0ef: lload 2
      // 0f0: invokedynamic Ñ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: ldc2_w -8160478588016015752
      // 0f8: lload 2
      // 0f9: invokedynamic Ñ (Ljava/lang/Object;DJJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: aload 1
      // 0ff: ldc2_w -8144540000001176649
      // 102: lload 2
      // 103: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: ldc2_w -8144996031654190341
      // 10b: lload 2
      // 10c: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: ldc2_w -8152232304288831361
      // 114: lload 2
      // 115: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: ifeq 13a
      // 11d: goto 12a
      // 120: ldc2_w -8157173912915064363
      // 123: lload 2
      // 124: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: athrow
      // 12a: ldc2_w 0.2
      // 12d: goto 13d
      // 130: ldc2_w -8157173912915064363
      // 133: lload 2
      // 134: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: athrow
      // 13a: ldc2_w 0.4
      // 13d: dadd
      // 13e: ldc2_w -8156815866087092350
      // 141: lload 2
      // 142: invokedynamic Ñ (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: return
      // try (18 -> 22): 23 net/minecraft/class_151
      // try (20 -> 28): 29 net/minecraft/class_151
      // try (35 -> 41): 42 net/minecraft/class_151
      // try (40 -> 60): 61 net/minecraft/class_151
      // try (65 -> 68): 69 net/minecraft/class_151
      // try (67 -> 77): 78 net/minecraft/class_151
      // try (82 -> 113): 114 net/minecraft/class_151
      // try (87 -> 120): 120 net/minecraft/class_151
   }

   public void м(PlayerInput param1, EventMove param2, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/ʟ.a J
      // 003: ldc2_w 3620116609835
      // 006: lxor
      // 007: lstore 5
      // 009: aload 0
      // 00a: aload 1
      // 00b: astore 0
      // 00c: astore 1
      // 00d: aload 0
      // 00e: dup
      // 00f: ldc2_w -1367630981808741333
      // 012: lload 5
      // 014: invokedynamic Ñ (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: fstore 0
      // 01a: ldc2_w -1354994580384213315
      // 01d: lload 5
      // 01f: invokedynamic Ñ (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: fstore 8
      // 026: ldc2_w -1365604950757605113
      // 029: lload 5
      // 02b: invokedynamic E (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: ldc2_w -1351768236739712910
      // 033: lload 5
      // 035: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: ldc2_w -1354901010240749250
      // 03d: lload 5
      // 03f: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: ldc2_w -1351483496649739165
      // 047: lload 5
      // 049: invokedynamic Ñ (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: fstore 9
      // 050: astore 7
      // 052: fload 0
      // 053: fconst_0
      // 054: fcmpl
      // 055: aload 7
      // 057: ifnull 0ce
      // 05a: ifne 0cb
      // 05d: goto 06b
      // 060: ldc2_w -1364977175578793456
      // 063: lload 5
      // 065: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: athrow
      // 06b: fload 8
      // 06d: fconst_0
      // 06e: fcmpl
      // 06f: aload 7
      // 071: ifnull 0ce
      // 074: goto 082
      // 077: ldc2_w -1364977175578793456
      // 07a: lload 5
      // 07c: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: ifne 0cb
      // 085: goto 093
      // 088: ldc2_w -1364977175578793456
      // 08b: lload 5
      // 08d: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: athrow
      // 093: new net/minecraft/class_243
      // 096: aload 2
      // 097: dup_x1
      // 098: dup
      // 099: pop2
      // 09a: dup
      // 09b: aload 2
      // 09c: ldc2_w -1353826205602326232
      // 09f: lload 5
      // 0a1: invokedynamic Ñ (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: ldc2_w -1365984490327456930
      // 0a9: lload 5
      // 0ab: invokedynamic Ñ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: dconst_0
      // 0b1: dup2_x2
      // 0b2: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 0b5: ldc2_w -1353509708514158664
      // 0b8: lload 5
      // 0ba: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: return
      // 0c0: ldc2_w -1364977175578793456
      // 0c3: lload 5
      // 0c5: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: athrow
      // 0cb: fload 0
      // 0cc: fconst_0
      // 0cd: fcmpl
      // 0ce: aload 7
      // 0d0: ifnull 0f6
      // 0d3: ifeq 1f5
      // 0d6: goto 0e4
      // 0d9: ldc2_w -1364977175578793456
      // 0dc: lload 5
      // 0de: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: athrow
      // 0e4: fload 8
      // 0e6: fconst_1
      // 0e7: fcmpl
      // 0e8: goto 0f6
      // 0eb: ldc2_w -1364977175578793456
      // 0ee: lload 5
      // 0f0: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: athrow
      // 0f6: aload 7
      // 0f8: ifnull 16f
      // 0fb: iflt 156
      // 0fe: goto 10c
      // 101: ldc2_w -1364977175578793456
      // 104: lload 5
      // 106: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: athrow
      // 10c: fload 9
      // 10e: fload 0
      // 10f: aload 7
      // 111: ifnull 146
      // 114: goto 122
      // 117: ldc2_w -1364977175578793456
      // 11a: lload 5
      // 11c: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: athrow
      // 122: fconst_0
      // 123: fcmpl
      // 124: ifle 149
      // 127: goto 135
      // 12a: ldc2_w -1364977175578793456
      // 12d: lload 5
      // 12f: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: athrow
      // 135: ldc_w -45.0
      // 138: goto 146
      // 13b: ldc2_w -1364977175578793456
      // 13e: lload 5
      // 140: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: athrow
      // 146: goto 14c
      // 149: ldc_w 45.0
      // 14c: fadd
      // 14d: fstore 9
      // 14f: fconst_0
      // 150: fstore 8
      // 152: fload 0
      // 153: goto 1b9
      // 156: fload 8
      // 158: ldc_w -1.0
      // 15b: aload 7
      // 15d: ifnull 183
      // 160: fcmpg
      // 161: goto 16f
      // 164: ldc2_w -1364977175578793456
      // 167: lload 5
      // 169: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: athrow
      // 16f: ifgt 1b8
      // 172: fload 9
      // 174: fload 0
      // 175: goto 183
      // 178: ldc2_w -1364977175578793456
      // 17b: lload 5
      // 17d: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: athrow
      // 183: aload 7
      // 185: ifnull 1ac
      // 188: fconst_0
      // 189: fcmpl
      // 18a: ifle 1af
      // 18d: goto 19b
      // 190: ldc2_w -1364977175578793456
      // 193: lload 5
      // 195: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: athrow
      // 19b: ldc_w 45.0
      // 19e: goto 1ac
      // 1a1: ldc2_w -1364977175578793456
      // 1a4: lload 5
      // 1a6: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: athrow
      // 1ac: goto 1b2
      // 1af: ldc_w -45.0
      // 1b2: fadd
      // 1b3: fstore 9
      // 1b5: fconst_0
      // 1b6: fstore 8
      // 1b8: fload 0
      // 1b9: fconst_0
      // 1ba: fcmpl
      // 1bb: aload 7
      // 1bd: ifnull 1ee
      // 1c0: ifle 1d8
      // 1c3: goto 1d1
      // 1c6: ldc2_w -1364977175578793456
      // 1c9: lload 5
      // 1cb: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: athrow
      // 1d1: fconst_1
      // 1d2: fstore 0
      // 1d3: fload 9
      // 1d5: goto 1f7
      // 1d8: fload 0
      // 1d9: aload 7
      // 1db: ifnull 1f4
      // 1de: fconst_0
      // 1df: fcmpg
      // 1e0: goto 1ee
      // 1e3: ldc2_w -1364977175578793456
      // 1e6: lload 5
      // 1e8: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: athrow
      // 1ee: ifge 1f5
      // 1f1: ldc_w -1.0
      // 1f4: fstore 0
      // 1f5: fload 9
      // 1f7: ldc_w 90.0
      // 1fa: fadd
      // 1fb: f2d
      // 1fc: ldc2_w -1351145765826008043
      // 1ff: lload 5
      // 201: invokedynamic E (DJJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: ldc2_w -1354814304021761780
      // 209: lload 5
      // 20b: invokedynamic E (DJJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 210: dstore 10
      // 212: fload 9
      // 214: ldc_w 90.0
      // 217: fadd
      // 218: f2d
      // 219: ldc2_w -1351145765826008043
      // 21c: lload 5
      // 21e: invokedynamic E (DJJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: ldc2_w -1353410938066507941
      // 226: lload 5
      // 228: invokedynamic E (DJJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d: dstore 12
      // 22f: fload 0
      // 230: f2d
      // 231: dload 3
      // 232: dmul
      // 233: dload 10
      // 235: dmul
      // 236: fload 8
      // 238: f2d
      // 239: dload 3
      // 23a: dmul
      // 23b: dload 12
      // 23d: dmul
      // 23e: dadd
      // 23f: dstore 14
      // 241: fload 0
      // 242: f2d
      // 243: dload 3
      // 244: dmul
      // 245: dload 12
      // 247: dmul
      // 248: fload 8
      // 24a: f2d
      // 24b: dload 3
      // 24c: dmul
      // 24d: dload 10
      // 24f: dmul
      // 250: dsub
      // 251: dstore 3
      // 252: new net/minecraft/class_243
      // 255: aload 2
      // 256: dup_x1
      // 257: dup
      // 258: pop2
      // 259: dup
      // 25a: dload 14
      // 25c: aload 2
      // 25d: ldc2_w -1353826205602326232
      // 260: lload 5
      // 262: invokedynamic Ñ (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: ldc2_w -1365984490327456930
      // 26a: lload 5
      // 26c: invokedynamic Ñ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 271: dload 3
      // 272: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 275: ldc2_w -1353509708514158664
      // 278: lload 5
      // 27a: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27f: return
      // try (32 -> 38): 39 net/minecraft/class_151
      // try (37 -> 48): 49 net/minecraft/class_151
      // try (43 -> 54): 55 net/minecraft/class_151
      // try (53 -> 79): 79 net/minecraft/class_151
      // try (86 -> 89): 90 net/minecraft/class_151
      // try (88 -> 97): 98 net/minecraft/class_151
      // try (102 -> 105): 106 net/minecraft/class_151
      // try (104 -> 114): 115 net/minecraft/class_151
      // try (110 -> 122): 123 net/minecraft/class_151
      // try (119 -> 128): 129 net/minecraft/class_151
      // try (141 -> 146): 147 net/minecraft/class_151
      // try (151 -> 154): 155 net/minecraft/class_151
      // try (159 -> 164): 165 net/minecraft/class_151
      // try (161 -> 170): 171 net/minecraft/class_151
      // try (182 -> 187): 188 net/minecraft/class_151
      // try (196 -> 201): 202 net/minecraft/class_151
   }

   @Subscribe
   private void ʸ(Receive param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/ʟ.a J
      // 003: ldc2_w 51906079655148
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -3257428576606667072
      // 00b: lload 2
      // 00c: invokedynamic E (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w -3256507173084360539
      // 01b: lload 2
      // 01c: invokedynamic Ñ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2596; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: instanceof net/minecraft/class_2708
      // 024: aload 4
      // 026: ifnull 06e
      // 029: ifeq 18c
      // 02c: goto 039
      // 02f: ldc2_w -3257918914408016425
      // 032: lload 2
      // 033: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: athrow
      // 039: aload 1
      // 03a: ldc2_w -3244439349281908557
      // 03d: lload 2
      // 03e: invokedynamic ù (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: ldc2_w -3256539006475950353
      // 046: lload 2
      // 047: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: checkcast org/rusherhack/client/impl/Ȫ
      // 04f: ldc2_w -3256638072912240960
      // 052: lload 2
      // 053: invokedynamic ë (JJ)Lorg/rusherhack/client/impl/Ȫ; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: ldc2_w -3246491625433594741
      // 05b: lload 2
      // 05c: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: goto 06e
      // 064: ldc2_w -3257918914408016425
      // 067: lload 2
      // 068: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: athrow
      // 06e: aload 4
      // 070: ifnull 12e
      // 073: ifne 0cd
      // 076: goto 083
      // 079: ldc2_w -3257918914408016425
      // 07c: lload 2
      // 07d: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: athrow
      // 083: aload 1
      // 084: ldc2_w -3244439349281908557
      // 087: lload 2
      // 088: invokedynamic ù (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: ldc2_w -3256539006475950353
      // 090: lload 2
      // 091: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: checkcast org/rusherhack/client/impl/Ȫ
      // 099: ldc2_w -3251697172128956230
      // 09c: lload 2
      // 09d: invokedynamic ë (JJ)Lorg/rusherhack/client/impl/Ȫ; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: ldc2_w -3246491625433594741
      // 0a5: lload 2
      // 0a6: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: aload 4
      // 0ad: ifnull 12e
      // 0b0: goto 0bd
      // 0b3: ldc2_w -3257918914408016425
      // 0b6: lload 2
      // 0b7: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: athrow
      // 0bd: ifeq 18c
      // 0c0: goto 0cd
      // 0c3: ldc2_w -3257918914408016425
      // 0c6: lload 2
      // 0c7: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: athrow
      // 0cd: aload 1
      // 0ce: dup
      // 0cf: sipush 5027
      // 0d2: ldc2_w 5496862509199503591
      // 0d5: lload 2
      // 0d6: lxor
      // 0d7: invokedynamic w (IJ)I bsm=org/rusherhack/client/impl/ʟ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: bipush 1
      // 0dd: dup
      // 0de: pop2
      // 0df: ldc2_w -3244258404335790213
      // 0e2: lload 2
      // 0e3: invokedynamic È (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: aload 4
      // 0ea: ifnull 14e
      // 0ed: goto 0fa
      // 0f0: ldc2_w -3257918914408016425
      // 0f3: lload 2
      // 0f4: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: athrow
      // 0fa: ldc2_w -3244439349281908557
      // 0fd: lload 2
      // 0fe: invokedynamic ù (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: ldc2_w -3256539006475950353
      // 106: lload 2
      // 107: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: checkcast org/rusherhack/client/impl/Ȫ
      // 10f: ldc2_w -3256638072912240960
      // 112: lload 2
      // 113: invokedynamic ë (JJ)Lorg/rusherhack/client/impl/Ȫ; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: ldc2_w -3246491625433594741
      // 11b: lload 2
      // 11c: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: goto 12e
      // 124: ldc2_w -3257918914408016425
      // 127: lload 2
      // 128: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: athrow
      // 12e: ifeq 14d
      // 131: aload 1
      // 132: dup
      // 133: bipush 2
      // 134: bipush 1
      // 135: dup
      // 136: pop2
      // 137: ldc2_w -3245843214429735028
      // 13a: lload 2
      // 13b: invokedynamic È (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: goto 16e
      // 143: ldc2_w -3257918914408016425
      // 146: lload 2
      // 147: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: athrow
      // 14d: aload 1
      // 14e: bipush 5
      // 14f: bipush 3
      // 150: ishr
      // 151: aload 1
      // 152: dup_x1
      // 153: bipush 3
      // 154: bipush 5
      // 155: iand
      // 156: dup
      // 157: dup
      // 158: pop2
      // 159: ldc2_w -3245843214429735028
      // 15c: lload 2
      // 15d: invokedynamic È (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: bipush 1
      // 163: dup
      // 164: pop2
      // 165: ldc2_w -3258500752138312936
      // 168: lload 2
      // 169: invokedynamic È (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: dconst_0
      // 16f: ldc2_w -3259126883816381655
      // 172: lload 2
      // 173: invokedynamic È (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: aload 1
      // 179: dup
      // 17a: ldc2_w -3257938057935826816
      // 17d: lload 2
      // 17e: invokedynamic Ñ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: ldc2_w -3256691046211206594
      // 186: lload 2
      // 187: invokedynamic È (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: return
      // try (12 -> 20): 21 net/minecraft/class_151
      // try (19 -> 39): 40 net/minecraft/class_151
      // try (44 -> 47): 48 net/minecraft/class_151
      // try (46 -> 68): 69 net/minecraft/class_151
      // try (52 -> 74): 75 net/minecraft/class_151
      // try (73 -> 94): 95 net/minecraft/class_151
      // try (79 -> 112): 113 net/minecraft/class_151
      // try (117 -> 128): 128 net/minecraft/class_151
   }

   public void onDisable() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/ʟ.a J
      // 03: ldc2_w 127945701757030
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4161024105945159094
      // 0b: lload 1
      // 0c: invokedynamic E (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: bipush 3
      // 13: bipush 3
      // 14: ixor
      // 15: aload 0
      // 16: fconst_1
      // 17: ldc2_w -4157149789233670043
      // 1a: lload 1
      // 1b: invokedynamic È (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: bipush 1
      // 21: dup
      // 22: pop2
      // 23: ldc2_w -4145361034589068094
      // 26: lload 1
      // 27: invokedynamic æ (ZJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: ldc2_w -4147539398849723585
      // 2f: lload 1
      // 30: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: ldc2_w -4143562746286216589
      // 38: lload 1
      // 39: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: aload 3
      // 3f: ifnull 72
      // 42: ifnull af
      // 45: goto 52
      // 48: ldc2_w -4160244776957574819
      // 4b: lload 1
      // 4c: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: athrow
      // 52: aload 0
      // 53: ldc2_w -4157740285341778660
      // 56: lload 1
      // 57: invokedynamic ù (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: ldc2_w -4160155694472482203
      // 5f: lload 1
      // 60: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: goto 72
      // 68: ldc2_w -4160244776957574819
      // 6b: lload 1
      // 6c: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: checkcast java/lang/Boolean
      // 75: ldc2_w -4158501239353272926
      // 78: lload 1
      // 79: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: ifeq af
      // 81: ldc2_w -4147539398849723585
      // 84: lload 1
      // 85: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: ldc2_w -4143562746286216589
      // 8d: lload 1
      // 8e: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: bipush 3
      // 94: bipush 2
      // 95: ishr
      // 96: bipush 1
      // 97: dup
      // 98: pop2
      // 99: ldc2_w -4158117431707522714
      // 9c: lload 1
      // 9d: invokedynamic Ñ (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: goto af
      // a5: ldc2_w -4160244776957574819
      // a8: lload 1
      // a9: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: athrow
      // af: return
      // try (8 -> 31): 32 net/minecraft/class_151
      // try (30 -> 43): 44 net/minecraft/class_151
      // try (48 -> 68): 69 net/minecraft/class_151
   }

   @Subscribe
   private void ɪ(EventMove param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 0000: getstatic org/rusherhack/client/impl/ʟ.a J
      // 0003: ldc2_w 53163745642827
      // 0006: lxor
      // 0007: lstore 2
      // 0008: aload 0
      // 0009: astore 5
      // 000b: ldc2_w -2347406091987766425
      // 000e: lload 2
      // 000f: invokedynamic E (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0014: ldc2_w -2347281330627009962
      // 0017: lload 2
      // 0018: invokedynamic E (JJ)Lorg/rusherhack/client/api/utils/objects/PlayerInput; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 001d: astore 0
      // 001e: astore 4
      // 0020: ldc2_w -2347002323371039715
      // 0023: lload 2
      // 0024: invokedynamic ë (JJ)Lorg/rusherhack/client/impl/ҵ; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0029: ldc2_w -2347138708320835541
      // 002c: lload 2
      // 002d: invokedynamic ù (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0032: aload 4
      // 0034: ifnull 0051
      // 0037: ifeq 0048
      // 003a: goto 0047
      // 003d: ldc2_w -2346776257926850448
      // 0040: lload 2
      // 0041: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0046: athrow
      // 0047: return
      // 0048: ldc2_w -2353698025867264529
      // 004b: lload 2
      // 004c: invokedynamic ë (JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0051: aload 4
      // 0053: ifnull 0080
      // 0056: ifne 0095
      // 0059: goto 0066
      // 005c: ldc2_w -2346776257926850448
      // 005f: lload 2
      // 0060: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0065: athrow
      // 0066: ldc2_w -2346634925736158958
      // 0069: lload 2
      // 006a: invokedynamic E (JJ)F bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 006f: ldc_w 4.0
      // 0072: fcmpl
      // 0073: goto 0080
      // 0076: ldc2_w -2346776257926850448
      // 0079: lload 2
      // 007a: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 007f: athrow
      // 0080: aload 4
      // 0082: ifnull 00b1
      // 0085: iflt 0096
      // 0088: goto 0095
      // 008b: ldc2_w -2346776257926850448
      // 008e: lload 2
      // 008f: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0094: athrow
      // 0095: return
      // 0096: ldc2_w -2351513545439045102
      // 0099: lload 2
      // 009a: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 009f: ldc2_w -2354714491626228898
      // 00a2: lload 2
      // 00a3: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00a8: ldc2_w -2347918797262863111
      // 00ab: lload 2
      // 00ac: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00b1: aload 4
      // 00b3: ifnull 00d9
      // 00b6: ifeq 00c7
      // 00b9: goto 00c6
      // 00bc: ldc2_w -2346776257926850448
      // 00bf: lload 2
      // 00c0: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00c5: athrow
      // 00c6: return
      // 00c7: ldc2_w -2351478271457670137
      // 00ca: lload 2
      // 00cb: invokedynamic ë (JJ)Lorg/rusherhack/client/impl/Й; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00d0: ldc2_w -2347452638685440255
      // 00d3: lload 2
      // 00d4: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00d9: aload 4
      // 00db: ifnull 018c
      // 00de: ifeq 016c
      // 00e1: goto 00ee
      // 00e4: ldc2_w -2346776257926850448
      // 00e7: lload 2
      // 00e8: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00ed: athrow
      // 00ee: ldc2_w -2351478271457670137
      // 00f1: lload 2
      // 00f2: invokedynamic ë (JJ)Lorg/rusherhack/client/impl/Й; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 00f7: ldc2_w -2351099458081310939
      // 00fa: lload 2
      // 00fb: invokedynamic ù (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0100: ldc2_w -2348226534674781368
      // 0103: lload 2
      // 0104: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0109: checkcast java/lang/Boolean
      // 010c: ldc2_w -2348823879635071857
      // 010f: lload 2
      // 0110: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0115: aload 4
      // 0117: ifnull 018c
      // 011a: goto 0127
      // 011d: ldc2_w -2346776257926850448
      // 0120: lload 2
      // 0121: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0126: athrow
      // 0127: ifeq 016c
      // 012a: goto 0137
      // 012d: ldc2_w -2346776257926850448
      // 0130: lload 2
      // 0131: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0136: athrow
      // 0137: ldc2_w -2351478271457670137
      // 013a: lload 2
      // 013b: invokedynamic ë (JJ)Lorg/rusherhack/client/impl/Й; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0140: ldc2_w -2348721055167535567
      // 0143: lload 2
      // 0144: invokedynamic ù (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0149: aload 4
      // 014b: ifnull 018c
      // 014e: goto 015b
      // 0151: ldc2_w -2346776257926850448
      // 0154: lload 2
      // 0155: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 015a: athrow
      // 015b: ifeq 016c
      // 015e: goto 016b
      // 0161: ldc2_w -2346776257926850448
      // 0164: lload 2
      // 0165: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016a: athrow
      // 016b: return
      // 016c: aload 5
      // 016e: ldc2_w -2353352980908716895
      // 0171: lload 2
      // 0172: invokedynamic ù (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0177: ldc2_w -2348226534674781368
      // 017a: lload 2
      // 017b: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0180: checkcast java/lang/Boolean
      // 0183: ldc2_w -2348823879635071857
      // 0186: lload 2
      // 0187: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 018c: aload 4
      // 018e: ifnull 0227
      // 0191: ifne 021c
      // 0194: goto 01a1
      // 0197: ldc2_w -2346776257926850448
      // 019a: lload 2
      // 019b: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01a0: athrow
      // 01a1: ldc2_w -2351513545439045102
      // 01a4: lload 2
      // 01a5: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01aa: ldc2_w -2354714491626228898
      // 01ad: lload 2
      // 01ae: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01b3: ldc2_w -2354480852286622800
      // 01b6: lload 2
      // 01b7: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01bc: aload 4
      // 01be: ifnull 0206
      // 01c1: goto 01ce
      // 01c4: ldc2_w -2346776257926850448
      // 01c7: lload 2
      // 01c8: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01cd: athrow
      // 01ce: ifne 021b
      // 01d1: goto 01de
      // 01d4: ldc2_w -2346776257926850448
      // 01d7: lload 2
      // 01d8: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01dd: athrow
      // 01de: ldc2_w -2351513545439045102
      // 01e1: lload 2
      // 01e2: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e7: ldc2_w -2354714491626228898
      // 01ea: lload 2
      // 01eb: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f0: ldc2_w -2354860348644981561
      // 01f3: lload 2
      // 01f4: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f9: goto 0206
      // 01fc: ldc2_w -2346776257926850448
      // 01ff: lload 2
      // 0200: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0205: athrow
      // 0206: aload 4
      // 0208: ifnull 0227
      // 020b: ifeq 021c
      // 020e: goto 021b
      // 0211: ldc2_w -2346776257926850448
      // 0214: lload 2
      // 0215: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021a: athrow
      // 021b: return
      // 021c: aload 5
      // 021e: ldc2_w -2351711039493416228
      // 0221: lload 2
      // 0222: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0227: aload 4
      // 0229: ifnull 0285
      // 022c: ifle 0265
      // 022f: goto 023c
      // 0232: ldc2_w -2346776257926850448
      // 0235: lload 2
      // 0236: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023b: athrow
      // 023c: aload 5
      // 023e: dup
      // 023f: ldc2_w -2351711039493416228
      // 0242: lload 2
      // 0243: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0248: bipush 3
      // 0249: bipush 1
      // 024a: ishr
      // 024b: dup
      // 024c: dup
      // 024d: pop2
      // 024e: isub
      // 024f: ldc2_w -2351711039493416228
      // 0252: lload 2
      // 0253: invokedynamic È (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0258: goto 0265
      // 025b: ldc2_w -2346776257926850448
      // 025e: lload 2
      // 025f: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0264: athrow
      // 0265: aload 5
      // 0267: ldc2_w -2350323499787541455
      // 026a: lload 2
      // 026b: invokedynamic ù (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0270: ldc2_w -2348226534674781368
      // 0273: lload 2
      // 0274: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0279: checkcast java/lang/Boolean
      // 027c: ldc2_w -2348823879635071857
      // 027f: lload 2
      // 0280: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0285: aload 4
      // 0287: ifnull 0328
      // 028a: ifeq 0308
      // 028d: goto 029a
      // 0290: ldc2_w -2346776257926850448
      // 0293: lload 2
      // 0294: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0299: athrow
      // 029a: ldc2_w -2351513545439045102
      // 029d: lload 2
      // 029e: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a3: ldc2_w -2354714491626228898
      // 02a6: lload 2
      // 02a7: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02ac: checkcast org/rusherhack/client/api/accessors/entity/IMixinLocalPlayer
      // 02af: ldc2_w -2347566210378050560
      // 02b2: lload 2
      // 02b3: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b8: aload 4
      // 02ba: ifnull 0328
      // 02bd: goto 02ca
      // 02c0: ldc2_w -2346776257926850448
      // 02c3: lload 2
      // 02c4: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c9: athrow
      // 02ca: ifeq 0308
      // 02cd: goto 02da
      // 02d0: ldc2_w -2346776257926850448
      // 02d3: lload 2
      // 02d4: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d9: athrow
      // 02da: ldc2_w -2351513545439045102
      // 02dd: lload 2
      // 02de: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e3: ldc2_w -2354714491626228898
      // 02e6: lload 2
      // 02e7: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02ec: bipush 4
      // 02ed: bipush 5
      // 02ee: ixor
      // 02ef: dup
      // 02f0: dup
      // 02f1: pop2
      // 02f2: ldc2_w -2349152503989227445
      // 02f5: lload 2
      // 02f6: invokedynamic Ñ (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02fb: goto 0308
      // 02fe: ldc2_w -2346776257926850448
      // 0301: lload 2
      // 0302: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0307: athrow
      // 0308: aload 5
      // 030a: ldc2_w -2351317755864771308
      // 030d: lload 2
      // 030e: invokedynamic ù (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0313: ldc2_w -2348226534674781368
      // 0316: lload 2
      // 0317: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031c: checkcast org/rusherhack/client/impl/Ȫ
      // 031f: ldc2_w -2349654568452203477
      // 0322: lload 2
      // 0323: invokedynamic Ñ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0328: tableswitch 3621 0 3 32 2118 2954 3534
      // 0348: aload 1
      // 0349: bipush 0
      // 034a: ifne 10f3
      // 034d: ldc2_w -2353679264595154104
      // 0350: lload 2
      // 0351: invokedynamic Ñ (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0356: astore 6
      // 0358: aload 5
      // 035a: aload 6
      // 035c: dup
      // 035d: dup_x1
      // 035e: ldc2_w -2353442912071873475
      // 0361: lload 2
      // 0362: invokedynamic ù (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0367: pop2
      // 0368: ldc2_w -2348854276906108283
      // 036b: lload 2
      // 036c: invokedynamic ù (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0371: dstore 8
      // 0373: ldc2_w -2346564818907673079
      // 0376: lload 2
      // 0377: invokedynamic ù (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037c: pop2
      // 037d: ldc2_w -2355118970550986620
      // 0380: lload 2
      // 0381: invokedynamic ù (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0386: ldc2_w -2348226534674781368
      // 0389: lload 2
      // 038a: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038f: checkcast java/lang/Boolean
      // 0392: ldc2_w -2348823879635071857
      // 0395: lload 2
      // 0396: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039b: aload 4
      // 039d: ifnull 0464
      // 03a0: ifeq 040d
      // 03a3: goto 03b0
      // 03a6: ldc2_w -2346776257926850448
      // 03a9: lload 2
      // 03aa: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03af: athrow
      // 03b0: aload 5
      // 03b2: ldc2_w -2344022247209360691
      // 03b5: lload 2
      // 03b6: invokedynamic ù (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03bb: ldc2_w -2348226534674781368
      // 03be: lload 2
      // 03bf: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c4: checkcast java/lang/Boolean
      // 03c7: ldc2_w -2348823879635071857
      // 03ca: lload 2
      // 03cb: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d0: aload 4
      // 03d2: ifnull 0464
      // 03d5: goto 03e2
      // 03d8: ldc2_w -2346776257926850448
      // 03db: lload 2
      // 03dc: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e1: athrow
      // 03e2: ifne 040d
      // 03e5: goto 03f2
      // 03e8: ldc2_w -2346776257926850448
      // 03eb: lload 2
      // 03ec: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f1: athrow
      // 03f2: aload 5
      // 03f4: ldc_w 1.08
      // 03f7: ldc2_w -2349873719962959544
      // 03fa: lload 2
      // 03fb: invokedynamic È (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0400: goto 040d
      // 0403: ldc2_w -2346776257926850448
      // 0406: lload 2
      // 0407: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040c: athrow
      // 040d: ldc2_w -2351513545439045102
      // 0410: lload 2
      // 0411: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0416: ldc2_w -2354714491626228898
      // 0419: lload 2
      // 041a: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041f: ldc2_w -2350996244367633970
      // 0422: lload 2
      // 0423: invokedynamic Ñ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0428: ldc2_w -2351513545439045102
      // 042b: lload 2
      // 042c: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0431: ldc2_w -2354714491626228898
      // 0434: lload 2
      // 0435: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043a: ldc2_w -2350996244367633970
      // 043d: lload 2
      // 043e: invokedynamic Ñ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0443: d2i
      // 0444: i2d
      // 0445: dsub
      // 0446: bipush 3
      // 0447: bipush 1
      // 0448: dup
      // 0449: pop2
      // 044a: ldc2_w -2348379564772729245
      // 044d: lload 2
      // 044e: invokedynamic E (DIJJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0453: ldc2_w 0.138
      // 0456: bipush 3
      // 0457: bipush 1
      // 0458: dup
      // 0459: pop2
      // 045a: ldc2_w -2348379564772729245
      // 045d: lload 2
      // 045e: invokedynamic E (DIJJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0463: dcmpl
      // 0464: aload 4
      // 0466: ifnull 0515
      // 0469: ifne 050a
      // 046c: goto 0479
      // 046f: ldc2_w -2346776257926850448
      // 0472: lload 2
      // 0473: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0478: athrow
      // 0479: ldc2_w -2351513545439045102
      // 047c: lload 2
      // 047d: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0482: ldc2_w -2354714491626228898
      // 0485: lload 2
      // 0486: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048b: ldc2_w -2351513545439045102
      // 048e: lload 2
      // 048f: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0494: ldc2_w -2354714491626228898
      // 0497: lload 2
      // 0498: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049d: ldc2_w -2347611033758639110
      // 04a0: lload 2
      // 04a1: invokedynamic Ñ (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a6: ldc2_w -2353442912071873475
      // 04a9: lload 2
      // 04aa: invokedynamic ù (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04af: ldc2_w -2351513545439045102
      // 04b2: lload 2
      // 04b3: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b8: ldc2_w -2354714491626228898
      // 04bb: lload 2
      // 04bc: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c1: ldc2_w -2347611033758639110
      // 04c4: lload 2
      // 04c5: invokedynamic Ñ (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04ca: ldc2_w -2348854276906108283
      // 04cd: lload 2
      // 04ce: invokedynamic ù (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d3: dconst_1
      // 04d4: dsub
      // 04d5: ldc2_w -2351513545439045102
      // 04d8: lload 2
      // 04d9: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04de: ldc2_w -2354714491626228898
      // 04e1: lload 2
      // 04e2: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e7: ldc2_w -2347611033758639110
      // 04ea: lload 2
      // 04eb: invokedynamic Ñ (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f0: ldc2_w -2346564818907673079
      // 04f3: lload 2
      // 04f4: invokedynamic ù (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f9: ldc2_w -2349717065096319394
      // 04fc: lload 2
      // 04fd: invokedynamic Ñ (Ljava/lang/Object;DDDJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0502: dload 8
      // 0504: ldc2_w 0.0931
      // 0507: dsub
      // 0508: dstore 8
      // 050a: aload 5
      // 050c: ldc2_w -2354417627531462101
      // 050f: lload 2
      // 0510: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0515: bipush 2
      // 0516: bipush 1
      // 0517: dup
      // 0518: pop2
      // 0519: aload 4
      // 051b: ifnull 0829
      // 051e: if_icmpne 0808
      // 0521: goto 052e
      // 0524: ldc2_w -2346776257926850448
      // 0527: lload 2
      // 0528: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052d: athrow
      // 052e: aload 0
      // 052f: ldc2_w -2349985900330829496
      // 0532: lload 2
      // 0533: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0538: aload 4
      // 053a: ifnull 0813
      // 053d: goto 054a
      // 0540: ldc2_w -2346776257926850448
      // 0543: lload 2
      // 0544: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0549: athrow
      // 054a: ifeq 0808
      // 054d: goto 055a
      // 0550: ldc2_w -2346776257926850448
      // 0553: lload 2
      // 0554: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0559: athrow
      // 055a: ldc2_w -2351513545439045102
      // 055d: lload 2
      // 055e: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0563: ldc2_w -2354714491626228898
      // 0566: lload 2
      // 0567: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056c: ldc2_w -2351897907896052956
      // 056f: lload 2
      // 0570: invokedynamic ù (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0575: aload 4
      // 0577: ifnull 0813
      // 057a: goto 0587
      // 057d: ldc2_w -2346776257926850448
      // 0580: lload 2
      // 0581: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0586: athrow
      // 0587: ifeq 0808
      // 058a: goto 0597
      // 058d: ldc2_w -2346776257926850448
      // 0590: lload 2
      // 0591: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0596: athrow
      // 0597: ldc2_w -2351513545439045102
      // 059a: lload 2
      // 059b: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a0: ldc2_w -2354714491626228898
      // 05a3: lload 2
      // 05a4: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a9: ldc2_w -2354480852286622800
      // 05ac: lload 2
      // 05ad: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b2: aload 4
      // 05b4: ifnull 060e
      // 05b7: goto 05c4
      // 05ba: ldc2_w -2346776257926850448
      // 05bd: lload 2
      // 05be: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c3: athrow
      // 05c4: ifne 0689
      // 05c7: goto 05d4
      // 05ca: ldc2_w -2346776257926850448
      // 05cd: lload 2
      // 05ce: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d3: athrow
      // 05d4: ldc2_w -2351513545439045102
      // 05d7: lload 2
      // 05d8: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05dd: ldc2_w -2354714491626228898
      // 05e0: lload 2
      // 05e1: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e6: aload 4
      // 05e8: ifnull 0630
      // 05eb: goto 05f8
      // 05ee: ldc2_w -2346776257926850448
      // 05f1: lload 2
      // 05f2: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f7: athrow
      // 05f8: ldc2_w -2354860348644981561
      // 05fb: lload 2
      // 05fc: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0601: goto 060e
      // 0604: ldc2_w -2346776257926850448
      // 0607: lload 2
      // 0608: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060d: athrow
      // 060e: ifne 0689
      // 0611: ldc2_w -2351513545439045102
      // 0614: lload 2
      // 0615: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061a: ldc2_w -2354714491626228898
      // 061d: lload 2
      // 061e: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0623: goto 0630
      // 0626: ldc2_w -2346776257926850448
      // 0629: lload 2
      // 062a: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062f: athrow
      // 0630: ldc2_w -2351513545439045102
      // 0633: lload 2
      // 0634: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0639: ldc2_w -2354714491626228898
      // 063c: lload 2
      // 063d: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0642: ldc2_w -2347611033758639110
      // 0645: lload 2
      // 0646: invokedynamic Ñ (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064b: ldc2_w -2353442912071873475
      // 064e: lload 2
      // 064f: invokedynamic ù (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0654: ldc2_w 0.39936
      // 0657: ldc2_w -2351513545439045102
      // 065a: lload 2
      // 065b: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0660: ldc2_w -2354714491626228898
      // 0663: lload 2
      // 0664: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0669: ldc2_w -2347611033758639110
      // 066c: lload 2
      // 066d: invokedynamic Ñ (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0672: ldc2_w -2346564818907673079
      // 0675: lload 2
      // 0676: invokedynamic ù (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067b: ldc2_w -2349717065096319394
      // 067e: lload 2
      // 067f: invokedynamic Ñ (Ljava/lang/Object;DDDJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0684: ldc2_w 0.4
      // 0687: dstore 8
      // 0689: aload 5
      // 068b: dup
      // 068c: ldc2_w -2350767147406332225
      // 068f: lload 2
      // 0690: invokedynamic ù (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0695: aload 4
      // 0697: ifnull 06be
      // 069a: ifne 06bd
      // 069d: goto 06aa
      // 06a0: ldc2_w -2346776257926850448
      // 06a3: lload 2
      // 06a4: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a9: athrow
      // 06aa: bipush 4
      // 06ab: bipush 5
      // 06ac: ixor
      // 06ad: dup
      // 06ae: dup
      // 06af: pop2
      // 06b0: goto 06c1
      // 06b3: ldc2_w -2346776257926850448
      // 06b6: lload 2
      // 06b7: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06bc: athrow
      // 06bd: bipush 0
      // 06be: bipush 1
      // 06bf: dup
      // 06c0: pop2
      // 06c1: ldc2_w -2350767147406332225
      // 06c4: lload 2
      // 06c5: invokedynamic È (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06ca: aload 5
      // 06cc: ldc2_w -2344022247209360691
      // 06cf: lload 2
      // 06d0: invokedynamic ù (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d5: ldc2_w -2348226534674781368
      // 06d8: lload 2
      // 06d9: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06de: checkcast java/lang/Boolean
      // 06e1: ldc2_w -2348823879635071857
      // 06e4: lload 2
      // 06e5: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06ea: aload 4
      // 06ec: ifnull 0729
      // 06ef: ifeq 0766
      // 06f2: goto 06ff
      // 06f5: ldc2_w -2346776257926850448
      // 06f8: lload 2
      // 06f9: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06fe: athrow
      // 06ff: aload 5
      // 0701: aload 4
      // 0703: ifnull 074a
      // 0706: goto 0713
      // 0709: ldc2_w -2346776257926850448
      // 070c: lload 2
      // 070d: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0712: athrow
      // 0713: ldc2_w -2350767147406332225
      // 0716: lload 2
      // 0717: invokedynamic ù (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071c: goto 0729
      // 071f: ldc2_w -2346776257926850448
      // 0722: lload 2
      // 0723: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0728: athrow
      // 0729: aload 5
      // 072b: swap
      // 072c: ifeq 074f
      // 072f: ldc_w 1.08
      // 0732: ldc2_w -2349873719962959544
      // 0735: lload 2
      // 0736: invokedynamic È (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073b: aload 5
      // 073d: goto 074a
      // 0740: ldc2_w -2346776257926850448
      // 0743: lload 2
      // 0744: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0749: athrow
      // 074a: aload 4
      // 074c: ifnonnull 0768
      // 074f: fconst_1
      // 0750: ldc2_w -2349873719962959544
      // 0753: lload 2
      // 0754: invokedynamic È (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0759: goto 0766
      // 075c: ldc2_w -2346776257926850448
      // 075f: lload 2
      // 0760: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0765: athrow
      // 0766: aload 5
      // 0768: dup
      // 0769: ldc2_w -2347791778930831463
      // 076c: lload 2
      // 076d: invokedynamic ù (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0772: aload 5
      // 0774: ldc2_w -2344022247209360691
      // 0777: lload 2
      // 0778: invokedynamic ù (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077d: ldc2_w -2348226534674781368
      // 0780: lload 2
      // 0781: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0786: checkcast java/lang/Boolean
      // 0789: ldc2_w -2348823879635071857
      // 078c: lload 2
      // 078d: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0792: aload 4
      // 0794: ifnull 07e3
      // 0797: ifeq 07d8
      // 079a: goto 07a7
      // 079d: ldc2_w -2346776257926850448
      // 07a0: lload 2
      // 07a1: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a6: athrow
      // 07a7: aload 5
      // 07a9: ldc2_w -2350767147406332225
      // 07ac: lload 2
      // 07ad: invokedynamic ù (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b2: ifeq 07d2
      // 07b5: goto 07c2
      // 07b8: ldc2_w -2346776257926850448
      // 07bb: lload 2
      // 07bc: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c1: athrow
      // 07c2: ldc2_w 1.9
      // 07c5: goto 07f9
      // 07c8: ldc2_w -2346776257926850448
      // 07cb: lload 2
      // 07cc: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d1: athrow
      // 07d2: ldc2_w 1.85
      // 07d5: goto 07f9
      // 07d8: aload 5
      // 07da: ldc2_w -2350767147406332225
      // 07dd: lload 2
      // 07de: invokedynamic ù (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e3: ifeq 07f6
      // 07e6: ldc2_w 1.55
      // 07e9: goto 07f9
      // 07ec: ldc2_w -2346776257926850448
      // 07ef: lload 2
      // 07f0: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f5: athrow
      // 07f6: ldc2_w 1.395
      // 07f9: dmul
      // 07fa: ldc2_w -2347791778930831463
      // 07fd: lload 2
      // 07fe: invokedynamic È (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0803: aload 5
      // 0805: goto 0a68
      // 0808: aload 5
      // 080a: ldc2_w -2354417627531462101
      // 080d: lload 2
      // 080e: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0813: aload 4
      // 0815: ifnull 09e3
      // 0818: bipush 3
      // 0819: bipush 1
      // 081a: dup
      // 081b: pop2
      // 081c: goto 0829
      // 081f: ldc2_w -2346776257926850448
      // 0822: lload 2
      // 0823: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0828: athrow
      // 0829: if_icmpne 094d
      // 082c: ldc2_w 0.66
      // 082f: aload 5
      // 0831: ldc2_w -2350212484252635506
      // 0834: lload 2
      // 0835: invokedynamic ù (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083a: aload 5
      // 083c: ldc2_w -2346826241969070809
      // 083f: lload 2
      // 0840: invokedynamic Ñ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0845: dsub
      // 0846: dmul
      // 0847: dstore 10
      // 0849: aload 5
      // 084b: dup
      // 084c: dup_x1
      // 084d: ldc2_w -2350212484252635506
      // 0850: lload 2
      // 0851: invokedynamic ù (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0856: dload 10
      // 0858: dsub
      // 0859: ldc2_w -2347791778930831463
      // 085c: lload 2
      // 085d: invokedynamic È (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0862: aload 4
      // 0864: ifnull 08a4
      // 0867: ldc2_w -2355118970550986620
      // 086a: lload 2
      // 086b: invokedynamic ù (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0870: ldc2_w -2348226534674781368
      // 0873: lload 2
      // 0874: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0879: checkcast java/lang/Boolean
      // 087c: ldc2_w -2348823879635071857
      // 087f: lload 2
      // 0880: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0885: ifeq 0a66
      // 0888: goto 0895
      // 088b: ldc2_w -2346776257926850448
      // 088e: lload 2
      // 088f: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0894: athrow
      // 0895: aload 5
      // 0897: goto 08a4
      // 089a: ldc2_w -2346776257926850448
      // 089d: lload 2
      // 089e: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a3: athrow
      // 08a4: dup
      // 08a5: ldc2_w -2350767147406332225
      // 08a8: lload 2
      // 08a9: invokedynamic ù (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08ae: aload 4
      // 08b0: ifnull 0929
      // 08b3: ifeq 0909
      // 08b6: goto 08c3
      // 08b9: ldc2_w -2346776257926850448
      // 08bc: lload 2
      // 08bd: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c2: athrow
      // 08c3: aload 5
      // 08c5: ldc2_w -2344022247209360691
      // 08c8: lload 2
      // 08c9: invokedynamic ù (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08ce: ldc2_w -2348226534674781368
      // 08d1: lload 2
      // 08d2: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d7: checkcast java/lang/Boolean
      // 08da: ldc2_w -2348823879635071857
      // 08dd: lload 2
      // 08de: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e3: ifeq 0903
      // 08e6: goto 08f3
      // 08e9: ldc2_w -2346776257926850448
      // 08ec: lload 2
      // 08ed: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f2: athrow
      // 08f3: ldc_w 1.08
      // 08f6: goto 093f
      // 08f9: ldc2_w -2346776257926850448
      // 08fc: lload 2
      // 08fd: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0902: athrow
      // 0903: ldc_w 1.125
      // 0906: goto 093f
      // 0909: aload 5
      // 090b: ldc2_w -2344022247209360691
      // 090e: lload 2
      // 090f: invokedynamic ù (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0914: ldc2_w -2348226534674781368
      // 0917: lload 2
      // 0918: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091d: checkcast java/lang/Boolean
      // 0920: ldc2_w -2348823879635071857
      // 0923: lload 2
      // 0924: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0929: ifeq 093c
      // 092c: ldc_w 1.05
      // 092f: goto 093f
      // 0932: ldc2_w -2346776257926850448
      // 0935: lload 2
      // 0936: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093b: athrow
      // 093c: ldc_w 1.0088
      // 093f: ldc2_w -2349873719962959544
      // 0942: lload 2
      // 0943: invokedynamic È (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0948: aload 4
      // 094a: ifnonnull 0a66
      // 094d: ldc2_w -2351513545439045102
      // 0950: lload 2
      // 0951: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0956: ldc2_w -2348589133645687362
      // 0959: lload 2
      // 095a: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095f: ldc2_w -2351513545439045102
      // 0962: lload 2
      // 0963: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0968: ldc2_w -2354714491626228898
      // 096b: lload 2
      // 096c: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0971: ldc2_w -2351513545439045102
      // 0974: lload 2
      // 0975: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097a: ldc2_w -2354714491626228898
      // 097d: lload 2
      // 097e: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0983: ldc2_w -2351390587461009673
      // 0986: lload 2
      // 0987: invokedynamic Ñ (Ljava/lang/Object;JJ)Lnet/minecraft/class_238; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098c: ldc2_w -2351513545439045102
      // 098f: lload 2
      // 0990: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0995: ldc2_w -2354714491626228898
      // 0998: lload 2
      // 0999: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099e: ldc2_w -2347611033758639110
      // 09a1: lload 2
      // 09a2: invokedynamic Ñ (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a7: ldc2_w -2348854276906108283
      // 09aa: lload 2
      // 09ab: invokedynamic ù (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b0: dconst_0
      // 09b1: dup2_x2
      // 09b2: ldc2_w -2347306905876980518
      // 09b5: lload 2
      // 09b6: invokedynamic Ñ (Ljava/lang/Object;DDDJJ)Lnet/minecraft/class_238; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09bb: ldc2_w -2348932959370957753
      // 09be: lload 2
      // 09bf: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Iterable; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c4: ldc2_w -2350418107740857466
      // 09c7: lload 2
      // 09c8: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09cd: ldc2_w -2350669143736714022
      // 09d0: lload 2
      // 09d1: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d6: goto 09e3
      // 09d9: ldc2_w -2346776257926850448
      // 09dc: lload 2
      // 09dd: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e2: athrow
      // 09e3: aload 4
      // 09e5: ifnull 0a20
      // 09e8: ifne 0a23
      // 09eb: goto 09f8
      // 09ee: ldc2_w -2346776257926850448
      // 09f1: lload 2
      // 09f2: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f7: athrow
      // 09f8: ldc2_w -2351513545439045102
      // 09fb: lload 2
      // 09fc: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a01: ldc2_w -2354714491626228898
      // 0a04: lload 2
      // 0a05: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0a: ldc2_w -2351897907896052956
      // 0a0d: lload 2
      // 0a0e: invokedynamic ù (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a13: goto 0a20
      // 0a16: ldc2_w -2346776257926850448
      // 0a19: lload 2
      // 0a1a: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1f: athrow
      // 0a20: ifeq 0a41
      // 0a23: aload 5
      // 0a25: bipush 4
      // 0a26: bipush 5
      // 0a27: ixor
      // 0a28: dup
      // 0a29: dup
      // 0a2a: pop2
      // 0a2b: ldc2_w -2354417627531462101
      // 0a2e: lload 2
      // 0a2f: invokedynamic È (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a34: goto 0a41
      // 0a37: ldc2_w -2346776257926850448
      // 0a3a: lload 2
      // 0a3b: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a40: athrow
      // 0a41: aload 5
      // 0a43: dup
      // 0a44: ldc2_w -2350212484252635506
      // 0a47: lload 2
      // 0a48: invokedynamic ù (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4d: aload 5
      // 0a4f: ldc2_w -2350212484252635506
      // 0a52: lload 2
      // 0a53: invokedynamic ù (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a58: ldc2_w 159.0
      // 0a5b: ddiv
      // 0a5c: dsub
      // 0a5d: ldc2_w -2347791778930831463
      // 0a60: lload 2
      // 0a61: invokedynamic È (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a66: aload 5
      // 0a68: aload 5
      // 0a6a: ldc2_w -2347791778930831463
      // 0a6d: lload 2
      // 0a6e: invokedynamic ù (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a73: aload 5
      // 0a75: ldc2_w -2346826241969070809
      // 0a78: lload 2
      // 0a79: invokedynamic Ñ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7e: ldc2_w -2354989111220117626
      // 0a81: lload 2
      // 0a82: invokedynamic E (DDJJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a87: aload 5
      // 0a89: ldc2_w -2344022247209360691
      // 0a8c: lload 2
      // 0a8d: invokedynamic ù (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a92: ldc2_w -2348226534674781368
      // 0a95: lload 2
      // 0a96: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9b: checkcast java/lang/Boolean
      // 0a9e: ldc2_w -2348823879635071857
      // 0aa1: lload 2
      // 0aa2: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa7: aload 4
      // 0aa9: ifnull 0ad4
      // 0aac: ifeq 0aed
      // 0aaf: goto 0abc
      // 0ab2: ldc2_w -2346776257926850448
      // 0ab5: lload 2
      // 0ab6: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0abb: athrow
      // 0abc: aload 5
      // 0abe: ldc2_w -2350767147406332225
      // 0ac1: lload 2
      // 0ac2: invokedynamic ù (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac7: goto 0ad4
      // 0aca: ldc2_w -2346776257926850448
      // 0acd: lload 2
      // 0ace: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad3: athrow
      // 0ad4: ifeq 0ae7
      // 0ad7: ldc2_w 0.983
      // 0ada: goto 0aee
      // 0add: ldc2_w -2346776257926850448
      // 0ae0: lload 2
      // 0ae1: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae6: athrow
      // 0ae7: ldc2_w 0.975
      // 0aea: goto 0aee
      // 0aed: dconst_1
      // 0aee: dmul
      // 0aef: ldc2_w -2347791778930831463
      // 0af2: lload 2
      // 0af3: invokedynamic È (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af8: ldc2_w -2351513545439045102
      // 0afb: lload 2
      // 0afc: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b01: ldc2_w -2354714491626228898
      // 0b04: lload 2
      // 0b05: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0a: ldc2_w -2351261655137221117
      // 0b0d: lload 2
      // 0b0e: invokedynamic Ñ (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b13: aload 5
      // 0b15: ldc2_w -2347791778930831463
      // 0b18: lload 2
      // 0b19: invokedynamic ù (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1e: ldc2_w -2351036407766947941
      // 0b21: lload 2
      // 0b22: invokedynamic E (FDJJ)[D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b27: astore 10
      // 0b29: aload 5
      // 0b2b: new net/minecraft/class_243
      // 0b2e: aload 1
      // 0b2f: dup_x1
      // 0b30: dup
      // 0b31: pop2
      // 0b32: dup
      // 0b33: aload 10
      // 0b35: bipush 3
      // 0b36: bipush 2
      // 0b37: ishr
      // 0b38: bipush 1
      // 0b39: dup
      // 0b3a: pop2
      // 0b3b: daload
      // 0b3c: dload 8
      // 0b3e: aload 10
      // 0b40: bipush 2
      // 0b41: bipush 3
      // 0b42: ixor
      // 0b43: dup
      // 0b44: dup
      // 0b45: pop2
      // 0b46: daload
      // 0b47: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 0b4a: ldc2_w -2353292400659028520
      // 0b4d: lload 2
      // 0b4e: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b53: dup
      // 0b54: ldc2_w -2354417627531462101
      // 0b57: lload 2
      // 0b58: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5d: bipush 3
      // 0b5e: bipush 1
      // 0b5f: ishr
      // 0b60: dup
      // 0b61: dup
      // 0b62: pop2
      // 0b63: iadd
      // 0b64: ldc2_w -2354417627531462101
      // 0b67: lload 2
      // 0b68: invokedynamic È (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6d: return
      // 0b6e: ldc2_w -2351513545439045102
      // 0b71: lload 2
      // 0b72: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b77: ldc2_w -2354714491626228898
      // 0b7a: lload 2
      // 0b7b: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b80: ldc2_w -2354345606914972994
      // 0b83: lload 2
      // 0b84: invokedynamic ù (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b89: aload 4
      // 0b8b: ifnull 0bb5
      // 0b8e: ifne 0ea5
      // 0b91: goto 0b9e
      // 0b94: ldc2_w -2346776257926850448
      // 0b97: lload 2
      // 0b98: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9d: athrow
      // 0b9e: aload 0
      // 0b9f: ldc2_w -2349985900330829496
      // 0ba2: lload 2
      // 0ba3: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba8: goto 0bb5
      // 0bab: ldc2_w -2346776257926850448
      // 0bae: lload 2
      // 0baf: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb4: athrow
      // 0bb5: aload 4
      // 0bb7: ifnull 0bf7
      // 0bba: ifeq 0ea5
      // 0bbd: goto 0bca
      // 0bc0: ldc2_w -2346776257926850448
      // 0bc3: lload 2
      // 0bc4: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc9: athrow
      // 0bca: aload 5
      // 0bcc: ldc2_w -2350545650758192287
      // 0bcf: lload 2
      // 0bd0: invokedynamic ù (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd5: ldc2_w -2348226534674781368
      // 0bd8: lload 2
      // 0bd9: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bde: checkcast java/lang/Boolean
      // 0be1: ldc2_w -2348823879635071857
      // 0be4: lload 2
      // 0be5: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bea: goto 0bf7
      // 0bed: ldc2_w -2346776257926850448
      // 0bf0: lload 2
      // 0bf1: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf6: athrow
      // 0bf7: aload 4
      // 0bf9: ifnull 0c73
      // 0bfc: ifeq 0c4b
      // 0bff: goto 0c0c
      // 0c02: ldc2_w -2346776257926850448
      // 0c05: lload 2
      // 0c06: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0b: athrow
      // 0c0c: aload 5
      // 0c0e: aload 4
      // 0c10: ifnull 0ea7
      // 0c13: goto 0c20
      // 0c16: ldc2_w -2346776257926850448
      // 0c19: lload 2
      // 0c1a: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1f: athrow
      // 0c20: ldc2_w -2351513545439045102
      // 0c23: lload 2
      // 0c24: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c29: ldc2_w -2354714491626228898
      // 0c2c: lload 2
      // 0c2d: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c32: ldc2_w -2344118042737755686
      // 0c35: lload 2
      // 0c36: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3b: ifeq 0ea5
      // 0c3e: goto 0c4b
      // 0c41: ldc2_w -2346776257926850448
      // 0c44: lload 2
      // 0c45: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4a: athrow
      // 0c4b: ldc2_w -2351513545439045102
      // 0c4e: lload 2
      // 0c4f: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c54: ldc2_w -2354714491626228898
      // 0c57: lload 2
      // 0c58: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5d: ldc2_w -2343853536872954949
      // 0c60: lload 2
      // 0c61: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c66: goto 0c73
      // 0c69: ldc2_w -2346776257926850448
      // 0c6c: lload 2
      // 0c6d: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c72: athrow
      // 0c73: aload 4
      // 0c75: ifnull 0ca0
      // 0c78: ifeq 0e57
      // 0c7b: goto 0c88
      // 0c7e: ldc2_w -2346776257926850448
      // 0c81: lload 2
      // 0c82: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c87: athrow
      // 0c88: aload 5
      // 0c8a: ldc2_w -2354417627531462101
      // 0c8d: lload 2
      // 0c8e: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c93: goto 0ca0
      // 0c96: ldc2_w -2346776257926850448
      // 0c99: lload 2
      // 0c9a: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9f: athrow
      // 0ca0: bipush 2
      // 0ca1: bipush 1
      // 0ca2: dup
      // 0ca3: pop2
      // 0ca4: aload 4
      // 0ca6: ifnull 0d75
      // 0ca9: if_icmpne 0d54
      // 0cac: goto 0cb9
      // 0caf: ldc2_w -2346776257926850448
      // 0cb2: lload 2
      // 0cb3: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb8: athrow
      // 0cb9: aload 5
      // 0cbb: dup
      // 0cbc: aload 4
      // 0cbe: ifnull 0d2a
      // 0cc1: goto 0cce
      // 0cc4: ldc2_w -2346776257926850448
      // 0cc7: lload 2
      // 0cc8: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ccd: athrow
      // 0cce: fconst_1
      // 0ccf: ldc2_w -2349873719962959544
      // 0cd2: lload 2
      // 0cd3: invokedynamic È (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd8: ldc2_w -2351711039493416228
      // 0cdb: lload 2
      // 0cdc: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce1: aload 5
      // 0ce3: swap
      // 0ce4: ifle 0d1c
      // 0ce7: goto 0cf4
      // 0cea: ldc2_w -2346776257926850448
      // 0ced: lload 2
      // 0cee: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf3: athrow
      // 0cf4: aload 5
      // 0cf6: ldc2_w -2346826241969070809
      // 0cf9: lload 2
      // 0cfa: invokedynamic Ñ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cff: ldc2_w -2347791778930831463
      // 0d02: lload 2
      // 0d03: invokedynamic È (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d08: aload 5
      // 0d0a: aload 4
      // 0d0c: ifnonnull 0d42
      // 0d0f: goto 0d1c
      // 0d12: ldc2_w -2346776257926850448
      // 0d15: lload 2
      // 0d16: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1b: athrow
      // 0d1c: dup
      // 0d1d: goto 0d2a
      // 0d20: ldc2_w -2346776257926850448
      // 0d23: lload 2
      // 0d24: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d29: athrow
      // 0d2a: ldc2_w -2347791778930831463
      // 0d2d: lload 2
      // 0d2e: invokedynamic ù (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d33: ldc2_w 2.149
      // 0d36: dmul
      // 0d37: ldc2_w -2347791778930831463
      // 0d3a: lload 2
      // 0d3b: invokedynamic È (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d40: aload 5
      // 0d42: bipush 3
      // 0d43: bipush 1
      // 0d44: dup
      // 0d45: pop2
      // 0d46: ldc2_w -2354417627531462101
      // 0d49: lload 2
      // 0d4a: invokedynamic È (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4f: aload 5
      // 0d51: goto 0e65
      // 0d54: aload 5
      // 0d56: ldc2_w -2354417627531462101
      // 0d59: lload 2
      // 0d5a: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5f: aload 4
      // 0d61: ifnull 0db7
      // 0d64: bipush 3
      // 0d65: bipush 1
      // 0d66: dup
      // 0d67: pop2
      // 0d68: goto 0d75
      // 0d6b: ldc2_w -2346776257926850448
      // 0d6e: lload 2
      // 0d6f: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d74: athrow
      // 0d75: if_icmpne 0e63
      // 0d78: aload 5
      // 0d7a: aload 4
      // 0d7c: ifnull 0df3
      // 0d7f: goto 0d8c
      // 0d82: ldc2_w -2346776257926850448
      // 0d85: lload 2
      // 0d86: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8b: athrow
      // 0d8c: ldc2_w -2355118970550986620
      // 0d8f: lload 2
      // 0d90: invokedynamic ù (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d95: ldc2_w -2348226534674781368
      // 0d98: lload 2
      // 0d99: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9e: checkcast java/lang/Boolean
      // 0da1: ldc2_w -2348823879635071857
      // 0da4: lload 2
      // 0da5: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0daa: goto 0db7
      // 0dad: ldc2_w -2346776257926850448
      // 0db0: lload 2
      // 0db1: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db6: athrow
      // 0db7: aload 5
      // 0db9: swap
      // 0dba: ifeq 0df8
      // 0dbd: fconst_1
      // 0dbe: new java/util/Random
      // 0dc1: dup
      // 0dc2: invokespecial java/util/Random.<init> ()V
      // 0dc5: ldc2_w -2353603448965997609
      // 0dc8: lload 2
      // 0dc9: invokedynamic Ñ (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dce: fadd
      // 0dcf: ldc_w 1.2
      // 0dd2: ldc2_w -2347185343044838939
      // 0dd5: lload 2
      // 0dd6: invokedynamic E (FFJJ)F bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ddb: ldc2_w -2349873719962959544
      // 0dde: lload 2
      // 0ddf: invokedynamic È (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de4: aload 5
      // 0de6: goto 0df3
      // 0de9: ldc2_w -2346776257926850448
      // 0dec: lload 2
      // 0ded: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df2: athrow
      // 0df3: aload 4
      // 0df5: ifnonnull 0e11
      // 0df8: fconst_1
      // 0df9: ldc2_w -2349873719962959544
      // 0dfc: lload 2
      // 0dfd: invokedynamic È (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e02: aload 5
      // 0e04: goto 0e11
      // 0e07: ldc2_w -2346776257926850448
      // 0e0a: lload 2
      // 0e0b: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e10: athrow
      // 0e11: bipush 2
      // 0e12: bipush 1
      // 0e13: dup
      // 0e14: pop2
      // 0e15: ldc2_w -2354417627531462101
      // 0e18: lload 2
      // 0e19: invokedynamic È (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1e: ldc2_w 0.66
      // 0e21: aload 5
      // 0e23: ldc2_w -2350212484252635506
      // 0e26: lload 2
      // 0e27: invokedynamic ù (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2c: aload 5
      // 0e2e: ldc2_w -2346826241969070809
      // 0e31: lload 2
      // 0e32: invokedynamic Ñ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e37: dsub
      // 0e38: dmul
      // 0e39: dstore 6
      // 0e3b: aload 5
      // 0e3d: dup
      // 0e3e: dup_x1
      // 0e3f: ldc2_w -2350212484252635506
      // 0e42: lload 2
      // 0e43: invokedynamic ù (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e48: dload 6
      // 0e4a: dsub
      // 0e4b: ldc2_w -2347791778930831463
      // 0e4e: lload 2
      // 0e4f: invokedynamic È (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e54: goto 0e65
      // 0e57: aload 5
      // 0e59: fconst_1
      // 0e5a: ldc2_w -2349873719962959544
      // 0e5d: lload 2
      // 0e5e: invokedynamic È (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e63: aload 5
      // 0e65: aload 5
      // 0e67: ldc2_w -2347791778930831463
      // 0e6a: lload 2
      // 0e6b: invokedynamic ù (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e70: aload 5
      // 0e72: ldc2_w -2346826241969070809
      // 0e75: lload 2
      // 0e76: invokedynamic Ñ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7b: ldc2_w -2354989111220117626
      // 0e7e: lload 2
      // 0e7f: invokedynamic E (DDJJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e84: ldc2_w -2347791778930831463
      // 0e87: lload 2
      // 0e88: invokedynamic È (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8d: aload 0
      // 0e8e: aload 1
      // 0e8f: aload 5
      // 0e91: dup_x2
      // 0e92: ldc2_w -2347791778930831463
      // 0e95: lload 2
      // 0e96: invokedynamic ù (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9b: ldc2_w -2347697882095600952
      // 0e9e: lload 2
      // 0e9f: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea4: return
      // 0ea5: aload 5
      // 0ea7: fconst_1
      // 0ea8: ldc2_w -2349873719962959544
      // 0eab: lload 2
      // 0eac: invokedynamic È (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb1: return
      // 0eb2: aload 0
      // 0eb3: ldc2_w -2349985900330829496
      // 0eb6: lload 2
      // 0eb7: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ebc: aload 4
      // 0ebe: ifnull 0ef9
      // 0ec1: ifeq 10cc
      // 0ec4: goto 0ed1
      // 0ec7: ldc2_w -2346776257926850448
      // 0eca: lload 2
      // 0ecb: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed0: athrow
      // 0ed1: ldc2_w -2351513545439045102
      // 0ed4: lload 2
      // 0ed5: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eda: ldc2_w -2354714491626228898
      // 0edd: lload 2
      // 0ede: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee3: ldc2_w -2354345606914972994
      // 0ee6: lload 2
      // 0ee7: invokedynamic ù (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eec: goto 0ef9
      // 0eef: ldc2_w -2346776257926850448
      // 0ef2: lload 2
      // 0ef3: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef8: athrow
      // 0ef9: aload 4
      // 0efb: ifnull 0f25
      // 0efe: ifne 114d
      // 0f01: goto 0f0e
      // 0f04: ldc2_w -2346776257926850448
      // 0f07: lload 2
      // 0f08: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0d: athrow
      // 0f0e: aload 0
      // 0f0f: ldc2_w -2354323881270258161
      // 0f12: lload 2
      // 0f13: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f18: goto 0f25
      // 0f1b: ldc2_w -2346776257926850448
      // 0f1e: lload 2
      // 0f1f: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f24: athrow
      // 0f25: aload 4
      // 0f27: ifnull 0f62
      // 0f2a: ifne 114d
      // 0f2d: goto 0f3a
      // 0f30: ldc2_w -2346776257926850448
      // 0f33: lload 2
      // 0f34: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f39: athrow
      // 0f3a: ldc2_w -2351513545439045102
      // 0f3d: lload 2
      // 0f3e: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f43: ldc2_w -2354714491626228898
      // 0f46: lload 2
      // 0f47: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4c: ldc2_w -2343853536872954949
      // 0f4f: lload 2
      // 0f50: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f55: goto 0f62
      // 0f58: ldc2_w -2346776257926850448
      // 0f5b: lload 2
      // 0f5c: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f61: athrow
      // 0f62: aload 4
      // 0f64: ifnull 0fa4
      // 0f67: ifeq 107a
      // 0f6a: goto 0f77
      // 0f6d: ldc2_w -2346776257926850448
      // 0f70: lload 2
      // 0f71: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f76: athrow
      // 0f77: ldc2_w -2351513545439045102
      // 0f7a: lload 2
      // 0f7b: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f80: ldc2_w -2354714491626228898
      // 0f83: lload 2
      // 0f84: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f89: ldc2_w -2354155844782923635
      // 0f8c: lload 2
      // 0f8d: invokedynamic ù (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f92: bipush 2
      // 0f93: bipush 1
      // 0f94: dup
      // 0f95: pop2
      // 0f96: irem
      // 0f97: goto 0fa4
      // 0f9a: ldc2_w -2346776257926850448
      // 0f9d: lload 2
      // 0f9e: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa3: athrow
      // 0fa4: aload 5
      // 0fa6: swap
      // 0fa7: aload 4
      // 0fa9: ifnull 1016
      // 0fac: ifne 0fe8
      // 0faf: goto 0fbc
      // 0fb2: ldc2_w -2346776257926850448
      // 0fb5: lload 2
      // 0fb6: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fbb: athrow
      // 0fbc: fconst_1
      // 0fbd: ldc2_w -2349873719962959544
      // 0fc0: lload 2
      // 0fc1: invokedynamic È (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc6: aload 5
      // 0fc8: dup
      // 0fc9: bipush 2
      // 0fca: bipush 1
      // 0fcb: dup
      // 0fcc: pop2
      // 0fcd: ldc2_w -2354417627531462101
      // 0fd0: lload 2
      // 0fd1: invokedynamic È (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd6: aload 4
      // 0fd8: ifnonnull 1061
      // 0fdb: goto 0fe8
      // 0fde: ldc2_w -2346776257926850448
      // 0fe1: lload 2
      // 0fe2: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe7: athrow
      // 0fe8: ldc2_w -2355118970550986620
      // 0feb: lload 2
      // 0fec: invokedynamic ù (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff1: ldc2_w -2348226534674781368
      // 0ff4: lload 2
      // 0ff5: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ffa: checkcast java/lang/Boolean
      // 0ffd: ldc2_w -2348823879635071857
      // 1000: lload 2
      // 1001: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1006: aload 5
      // 1008: swap
      // 1009: goto 1016
      // 100c: ldc2_w -2346776257926850448
      // 100f: lload 2
      // 1010: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1015: athrow
      // 1016: ifeq 1039
      // 1019: ldc_w 1.2
      // 101c: ldc2_w -2349873719962959544
      // 101f: lload 2
      // 1020: invokedynamic È (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1025: aload 5
      // 1027: aload 4
      // 1029: ifnonnull 1052
      // 102c: goto 1039
      // 102f: ldc2_w -2346776257926850448
      // 1032: lload 2
      // 1033: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1038: athrow
      // 1039: fconst_1
      // 103a: ldc2_w -2349873719962959544
      // 103d: lload 2
      // 103e: invokedynamic È (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1043: aload 5
      // 1045: goto 1052
      // 1048: ldc2_w -2346776257926850448
      // 104b: lload 2
      // 104c: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1051: athrow
      // 1052: bipush 3
      // 1053: bipush 1
      // 1054: dup
      // 1055: pop2
      // 1056: ldc2_w -2354417627531462101
      // 1059: lload 2
      // 105a: invokedynamic È (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105f: aload 5
      // 1061: aload 5
      // 1063: ldc2_w -2346826241969070809
      // 1066: lload 2
      // 1067: invokedynamic Ñ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106c: ldc2_w -2347791778930831463
      // 106f: lload 2
      // 1070: invokedynamic È (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1075: aload 5
      // 1077: goto 108c
      // 107a: aload 5
      // 107c: dup
      // 107d: bipush 2
      // 107e: bipush 5
      // 107f: iand
      // 1080: bipush 1
      // 1081: dup
      // 1082: pop2
      // 1083: ldc2_w -2354417627531462101
      // 1086: lload 2
      // 1087: invokedynamic È (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108c: aload 5
      // 108e: ldc2_w -2347791778930831463
      // 1091: lload 2
      // 1092: invokedynamic ù (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1097: aload 5
      // 1099: ldc2_w -2346826241969070809
      // 109c: lload 2
      // 109d: invokedynamic Ñ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a2: ldc2_w -2354989111220117626
      // 10a5: lload 2
      // 10a6: invokedynamic E (DDJJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10ab: ldc2_w -2347791778930831463
      // 10ae: lload 2
      // 10af: invokedynamic È (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b4: aload 0
      // 10b5: aload 1
      // 10b6: aload 5
      // 10b8: dup_x2
      // 10b9: ldc2_w -2347791778930831463
      // 10bc: lload 2
      // 10bd: invokedynamic ù (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c2: ldc2_w -2347697882095600952
      // 10c5: lload 2
      // 10c6: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10cb: return
      // 10cc: aload 1
      // 10cd: new net/minecraft/class_243
      // 10d0: dup
      // 10d1: aload 1
      // 10d2: ldc2_w -2353679264595154104
      // 10d5: lload 2
      // 10d6: invokedynamic Ñ (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10db: ldc2_w -2347713206086405826
      // 10de: lload 2
      // 10df: invokedynamic Ñ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e4: dconst_0
      // 10e5: dup2_x2
      // 10e6: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 10e9: ldc2_w -2353292400659028520
      // 10ec: lload 2
      // 10ed: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f2: return
      // 10f3: goto 0349
      // 10f6: aload 5
      // 10f8: aload 0
      // 10f9: aload 1
      // 10fa: aload 5
      // 10fc: ldc2_w -2346698741785055481
      // 10ff: lload 2
      // 1100: invokedynamic ù (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1105: ldc2_w -2348226534674781368
      // 1108: lload 2
      // 1109: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110e: checkcast java/lang/Float
      // 1111: ldc2_w -2354101152609525111
      // 1114: lload 2
      // 1115: invokedynamic Ñ (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111a: ldc_w 5.0
      // 111d: fdiv
      // 111e: f2d
      // 111f: ldc2_w -2347697882095600952
      // 1122: lload 2
      // 1123: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1128: ldc2_w -2351513545439045102
      // 112b: lload 2
      // 112c: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1131: ldc2_w -2354714491626228898
      // 1134: lload 2
      // 1135: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113a: aload 1
      // 113b: ldc2_w -2353679264595154104
      // 113e: lload 2
      // 113f: invokedynamic Ñ (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1144: ldc2_w -2350630417404293342
      // 1147: lload 2
      // 1148: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114d: return
      // try (14 -> 23): 24 net/minecraft/class_151
      // try (32 -> 35): 36 net/minecraft/class_151
      // try (34 -> 45): 46 net/minecraft/class_151
      // try (50 -> 53): 54 net/minecraft/class_151
      // try (68 -> 71): 72 net/minecraft/class_151
      // try (83 -> 86): 87 net/minecraft/class_151
      // try (85 -> 106): 107 net/minecraft/class_151
      // try (91 -> 112): 113 net/minecraft/class_151
      // try (111 -> 125): 126 net/minecraft/class_151
      // try (117 -> 131): 132 net/minecraft/class_151
      // try (148 -> 151): 152 net/minecraft/class_151
      // try (150 -> 167): 168 net/minecraft/class_151
      // try (156 -> 173): 174 net/minecraft/class_151
      // try (172 -> 187): 188 net/minecraft/class_151
      // try (192 -> 195): 196 net/minecraft/class_151
      // try (205 -> 208): 209 net/minecraft/class_151
      // try (207 -> 228): 229 net/minecraft/class_151
      // try (244 -> 247): 248 net/minecraft/class_151
      // try (246 -> 264): 265 net/minecraft/class_151
      // try (252 -> 270): 271 net/minecraft/class_151
      // try (269 -> 290): 291 net/minecraft/class_151
      // try (326 -> 343): 344 net/minecraft/class_151
      // try (342 -> 361): 362 net/minecraft/class_151
      // try (348 -> 367): 368 net/minecraft/class_151
      // try (366 -> 377): 378 net/minecraft/class_151
      // try (419 -> 422): 423 net/minecraft/class_151
      // try (482 -> 489): 490 net/minecraft/class_151
      // try (488 -> 500): 501 net/minecraft/class_151
      // try (494 -> 506): 507 net/minecraft/class_151
      // try (505 -> 522): 523 net/minecraft/class_151
      // try (511 -> 528): 529 net/minecraft/class_151
      // try (527 -> 544): 545 net/minecraft/class_151
      // try (533 -> 550): 551 net/minecraft/class_151
      // try (549 -> 563): 564 net/minecraft/class_151
      // try (555 -> 571): 572 net/minecraft/class_151
      // try (576 -> 583): 584 net/minecraft/class_151
      // try (618 -> 626): 627 net/minecraft/class_151
      // try (625 -> 638): 638 net/minecraft/class_151
      // try (646 -> 663): 664 net/minecraft/class_151
      // try (662 -> 671): 672 net/minecraft/class_151
      // try (668 -> 679): 680 net/minecraft/class_151
      // try (684 -> 692): 693 net/minecraft/class_151
      // try (697 -> 703): 704 net/minecraft/class_151
      // try (709 -> 727): 728 net/minecraft/class_151
      // try (726 -> 737): 738 net/minecraft/class_151
      // try (732 -> 744): 744 net/minecraft/class_151
      // try (754 -> 757): 757 net/minecraft/class_151
      // try (772 -> 778): 779 net/minecraft/class_151
      // try (796 -> 820): 821 net/minecraft/class_151
      // try (809 -> 826): 827 net/minecraft/class_151
      // try (831 -> 838): 839 net/minecraft/class_151
      // try (837 -> 855): 856 net/minecraft/class_151
      // try (843 -> 862): 862 net/minecraft/class_151
      // try (879 -> 882): 882 net/minecraft/class_151
      // try (887 -> 939): 940 net/minecraft/class_151
      // try (944 -> 947): 948 net/minecraft/class_151
      // try (946 -> 961): 962 net/minecraft/class_151
      // try (966 -> 977): 978 net/minecraft/class_151
      // try (998 -> 1023): 1024 net/minecraft/class_151
      // try (1022 -> 1032): 1033 net/minecraft/class_151
      // try (1037 -> 1040): 1040 net/minecraft/class_151
      // try (1111 -> 1123): 1124 net/minecraft/class_151
      // try (1122 -> 1132): 1133 net/minecraft/class_151
      // try (1137 -> 1140): 1141 net/minecraft/class_151
      // try (1139 -> 1156): 1157 net/minecraft/class_151
      // try (1161 -> 1164): 1165 net/minecraft/class_151
      // try (1163 -> 1172): 1173 net/minecraft/class_151
      // try (1169 -> 1187): 1188 net/minecraft/class_151
      // try (1177 -> 1201): 1202 net/minecraft/class_151
      // try (1206 -> 1209): 1210 net/minecraft/class_151
      // try (1208 -> 1218): 1219 net/minecraft/class_151
      // try (1223 -> 1230): 1231 net/minecraft/class_151
      // try (1229 -> 1239): 1240 net/minecraft/class_151
      // try (1235 -> 1254): 1255 net/minecraft/class_151
      // try (1244 -> 1269): 1270 net/minecraft/class_151
      // try (1259 -> 1275): 1276 net/minecraft/class_151
      // try (1298 -> 1308): 1309 net/minecraft/class_151
      // try (1313 -> 1317): 1318 net/minecraft/class_151
      // try (1314 -> 1332): 1333 net/minecraft/class_151
      // try (1337 -> 1356): 1357 net/minecraft/class_151
      // try (1361 -> 1368): 1369 net/minecraft/class_151
      // try (1441 -> 1448): 1449 net/minecraft/class_151
      // try (1447 -> 1462): 1463 net/minecraft/class_151
      // try (1467 -> 1470): 1471 net/minecraft/class_151
      // try (1469 -> 1479): 1480 net/minecraft/class_151
      // try (1484 -> 1487): 1488 net/minecraft/class_151
      // try (1486 -> 1501): 1502 net/minecraft/class_151
      // try (1506 -> 1509): 1510 net/minecraft/class_151
      // try (1508 -> 1528): 1529 net/minecraft/class_151
      // try (1533 -> 1538): 1539 net/minecraft/class_151
      // try (1537 -> 1558): 1559 net/minecraft/class_151
      // try (1543 -> 1575): 1576 net/minecraft/class_151
      // try (1580 -> 1588): 1589 net/minecraft/class_151
      // try (1581 -> 1598): 1599 net/minecraft/class_151
   }

   public ʟ() {
      long var1 = a ^ 34978653453752L;
      super(
         Scrollbar.$(c<"i">(24128, 4425644162349644251L ^ var1)),
         InputBuilder.$(c<"i">(9028, 3979000248987469019L ^ var1)),
         e<"ë">(-1470106860501265296L, var1)
      );
      this.ɇ = new EnumSetting(e<"E">(c<"i">(13931, 7024314672491778545L ^ var1), -1467148646335692884L, var1), e<"ë">(-1473919237530928658L, var1));
      String var10003 = e<"E">(c<"i">(11035, 8661106482316921993L ^ var1), -1467637597993597387L, var1);
      int var10004 = 3 ^ 3;
      int var10006 = 1;
      this.ɕ = e<"Ñ">(
         new BooleanSetting(var10003, e<"E">((var10004 != 0), -1470755670370642632L, var1)),
         (BooleanSupplier)() -> {
            long var1x = a ^ 92438478616861L;
            return e<"Ñ">(
               (Ȫ)e<"Ñ">(e<"ù">(this, 3388981525119657282L, var1x), 3404448780472474398L, var1x),
               e<"ë">(3399898317579255115L, var1x),
               3387654934661888378L,
               var1x
            );
         },
         -1467322863299511620L,
         var1
      );
      String var10002 = e<"E">(c<"i">(9552, 5955054278634881740L ^ var1), -1467148646335692884L, var1);
      int var5 = 3 & 4;
      int var10005 = 1;
      this.Ơ = e<"Ñ">(
         new BooleanSetting(var10002, e<"E">((var5 != 0), -1470755670370642632L, var1)),
         (BooleanSupplier)() -> {
            long var1x = a ^ 29310265919230L;
            return e<"Ñ">(
               (Ȫ)e<"Ñ">(e<"ù">(this, 5830853128711117473L, var1x), 5826609645304784125L, var1x),
               e<"ë">(5826581978421402834L, var1x),
               5827676112293824153L,
               var1x
            );
         },
         -1467322863299511620L,
         var1
      );
      this.ι = e<"Ñ">(
         new NumberSetting(
            e<"E">(c<"i">(11199, 458741426458217510L ^ var1), -1467637597993597387L, var1),
            e<"E">(5.0F, -1469017008572979382L, var1),
            e<"E">(0.0F, -1469017008572979382L, var1),
            e<"E">(10.0F, -1469017008572979382L, var1)
         ),
         (BooleanSupplier)() -> {
            long var1x = a ^ 85082936114533L;
            return e<"Ñ">(
               (Ȫ)e<"Ñ">(e<"ù">(this, -6093355114270105286L, var1x), -6104891718735077530L, var1x),
               e<"ë">(-6104578742219424922L, var1x),
               -6090195707218723582L,
               var1x
            );
         },
         -1470475903044180410L,
         var1
      );
      var10002 = e<"E">(c<"i">(5314, 6949387266839933786L ^ var1), -1467148646335692884L, var1);
      var10005 = 2 ^ 3;
      this.ɏ = e<"Ñ">(
         new BooleanSetting(var10002, e<"E">(true ^ true, -1470755670370642632L, var1)),
         (BooleanSupplier)() -> {
            // $VF: Couldn't be decompiled
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            // java.lang.RuntimeException: parsing failure!
            //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
            //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
            //
            // Bytecode:
            // 00: getstatic org/rusherhack/client/impl/ʟ.a J
            // 03: ldc2_w 120658623692281
            // 06: lxor
            // 07: lstore 1
            // 08: ldc2_w 3160976630951757781
            // 0b: lload 1
            // 0c: invokedynamic E (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
            // 11: astore 3
            // 12: aload 0
            // 13: ldc2_w 3164954194941010342
            // 16: lload 1
            // 17: invokedynamic ù (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
            // 1c: ldc2_w 3160174055338532858
            // 1f: lload 1
            // 20: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
            // 25: checkcast org/rusherhack/client/impl/Ȫ
            // 28: ldc2_w 3158163699224919034
            // 2b: lload 1
            // 2c: invokedynamic ë (JJ)Lorg/rusherhack/client/impl/Ȫ; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
            // 31: ldc2_w 3163611171938368926
            // 34: lload 1
            // 35: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
            // 3a: aload 3
            // 3b: ifnull ac
            // 3e: ifne a8
            // 41: goto 4e
            // 44: ldc2_w 3160628132666993858
            // 47: lload 1
            // 48: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
            // 4d: athrow
            // 4e: aload 0
            // 4f: ldc2_w 3164954194941010342
            // 52: lload 1
            // 53: invokedynamic ù (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
            // 58: ldc2_w 3160174055338532858
            // 5b: lload 1
            // 5c: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
            // 61: checkcast org/rusherhack/client/impl/Ȫ
            // 64: ldc2_w 3157331583834887423
            // 67: lload 1
            // 68: invokedynamic ë (JJ)Lorg/rusherhack/client/impl/Ȫ; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
            // 6d: ldc2_w 3163611171938368926
            // 70: lload 1
            // 71: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
            // 76: aload 3
            // 77: ifnull ac
            // 7a: goto 87
            // 7d: ldc2_w 3160628132666993858
            // 80: lload 1
            // 81: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
            // 86: athrow
            // 87: ifne a8
            // 8a: goto 97
            // 8d: ldc2_w 3160628132666993858
            // 90: lload 1
            // 91: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
            // 96: athrow
            // 97: bipush 5
            // 98: bipush 2
            // 99: ishr
            // 9a: dup
            // 9b: dup
            // 9c: pop2
            // 9d: ireturn
            // 9e: ldc2_w 3160628132666993858
            // a1: lload 1
            // a2: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
            // a7: athrow
            // a8: bipush 0
            // a9: bipush 1
            // aa: dup
            // ab: pop2
            // ac: ireturn
            // try (8 -> 25): 26 net/minecraft/class_151
            // try (24 -> 46): 47 net/minecraft/class_151
            // try (30 -> 52): 53 net/minecraft/class_151
            // try (51 -> 64): 64 net/minecraft/class_151
         },
         -1467322863299511620L,
         var1
      );
      String var11 = e<"E">(c<"i">(9656, 2415155087049605670L ^ var1), -1467637597993597387L, var1);
      var10005 = 3 & 4;
      boolean var10007 = true;
      this.ˡ = new BooleanSetting(var11, e<"E">((var10005 != 0), -1470755670370642632L, var1));
      var10003 = e<"E">(c<"i">(9705, 3409484877096043124L ^ var1), -1467148646335692884L, var1);
      var10004 = 3 >> 2;
      var10006 = true;
      this.Ɵ = e<"Ñ">(
         new BooleanSetting(var10003, e<"E">((var10004 != 0), -1470755670370642632L, var1)),
         (BooleanSupplier)() -> {
            // $VF: Couldn't be decompiled
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            // java.lang.RuntimeException: parsing failure!
            //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
            //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
            //
            // Bytecode:
            // 00: getstatic org/rusherhack/client/impl/ʟ.a J
            // 03: ldc2_w 130381999172009
            // 06: lxor
            // 07: lstore 1
            // 08: ldc2_w -4643756202509380731
            // 0b: lload 1
            // 0c: invokedynamic E (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
            // 11: astore 3
            // 12: aload 0
            // 13: ldc2_w -4630766686640867850
            // 16: lload 1
            // 17: invokedynamic ù (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
            // 1c: ldc2_w -4644571695195993174
            // 1f: lload 1
            // 20: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
            // 25: checkcast org/rusherhack/client/impl/Ȫ
            // 28: ldc2_w -4647429556364377937
            // 2b: lload 1
            // 2c: invokedynamic ë (JJ)Lorg/rusherhack/client/impl/Ȫ; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
            // 31: ldc2_w -4632096594155640370
            // 34: lload 1
            // 35: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
            // 3a: aload 3
            // 3b: ifnull 63
            // 3e: ifne 5f
            // 41: goto 4e
            // 44: ldc2_w -4644102217247131502
            // 47: lload 1
            // 48: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
            // 4d: athrow
            // 4e: bipush 3
            // 4f: bipush 5
            // 50: iand
            // 51: dup
            // 52: dup
            // 53: pop2
            // 54: ireturn
            // 55: ldc2_w -4644102217247131502
            // 58: lload 1
            // 59: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
            // 5e: athrow
            // 5f: bipush 0
            // 60: bipush 1
            // 61: dup
            // 62: pop2
            // 63: ireturn
            // try (8 -> 25): 26 net/minecraft/class_151
            // try (24 -> 37): 37 net/minecraft/class_151
         },
         -1467322863299511620L,
         var1
      );
      int var10001 = d<"w">(12466, 1603585276795366049L ^ var1);
      var10006 = 3 & 4;
      int var10008 = 3 & 4;
      boolean var10010 = true;
      e<"È">(this, var10008, -1464192358433460689L, var1);
      boolean var24 = true;
      e<"È">(this, (var10006 != 0), -1471751075664635316L, var1);
      e<"È">(this, 1.0F, -1472468413697804869L, var1);
      e<"æ">(this, -1469399252562427306L, var1);
      boolean var7 = true;
      Setting[] var3 = new Setting[var10001];
      boolean var8 = true;
      int var9 = 3 & 4;
      int var15 = 1;
      var3[var9] = e<"ù">(this, -1464409303492943385L, var1);
      var15 = 3 & 5;
      var3[3 & 5] = e<"ù">(this, -1473957299228568002L, var1);
      boolean var17 = true;
      var3[2] = e<"ù">(this, -1472113419289245806L, var1);
      var17 = true;
      var3[3] = e<"ù">(this, -1468746980119176204L, var1);
      var17 = true;
      var3[4] = e<"ù">(this, -1467117620798133129L, var1);
      var17 = true;
      var3[5] = e<"ù">(this, -1471878074580397886L, var1);
      int var10 = d<"w">(3422, 4986065884580681548L ^ var1);
      var17 = true;
      var3[var10] = e<"ù">(this, -1467018559504877486L, var1);
      e<"Ñ">(this, var3, -1471811037021153072L, var1);
   }

   static {
      _clinit_done: {
      long var20 = a ^ 124804114584852L;
      i();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[9];
      int var16 = 0;
      String var15 = "Sôd&î\u001fäa5\u0085½÷ê\u0088\u008d¬\u0010\u001dÎºÜ\u008aÂaíe¥ä¸²Và\u0006\u0010)«\u0014*mÎy#\u0005ñªa\u0096ö?Ê\u0010áF\u000bâ\u00137N\u0010qP÷\u0098fâMz\u0018¯Á¥LµM\u009a\n\rÏ_¸»Që\u0099SÀÕeìs\r](T4A+sÌk\u0001\u0005`ÞÙL%eZð\u0083\u0093\fQ²\u0013\u009bÓ\u0092£\u0004µ6<\u00022È\u0081\u0095OÅ\u009bÌ\u0018\u0089÷\u001f)E»\u0080ÂO<d\u0002\u001b1Þ;ö¾\u001e\u0018ëìqÉ";
      int var17 = "Sôd&î\u001fäa5\u0085½÷ê\u0088\u008d¬\u0010\u001dÎºÜ\u008aÂaíe¥ä¸²Và\u0006\u0010)«\u0014*mÎy#\u0005ñªa\u0096ö?Ê\u0010áF\u000bâ\u00137N\u0010qP÷\u0098fâMz\u0018¯Á¥LµM\u009a\n\rÏ_¸»Që\u0099SÀÕeìs\r](T4A+sÌk\u0001\u0005`ÞÙL%eZð\u0083\u0093\fQ²\u0013\u009bÓ\u0092£\u0004µ6<\u00022È\u0081\u0095OÅ\u009bÌ\u0018\u0089÷\u001f)E»\u0080ÂO<d\u0002\u001b1Þ;ö¾\u001e\u0018ëìqÉ".length();
      int var14 = 16;
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var15.substring(++var23, var23 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var24.getBytes("ISO-8859-1"));
            String var34 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var34;
                  if ((var23 += var14) >= var17) {
                     b = var18;
                     c = new String[9];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = ">.\b·ÍäsÓ¶\u008cü1é$å¦]\u0094\u0080½Åv¿Y";
                     int var5 = ">.\b·ÍäsÓ¶\u008cü1é$å¦]\u0094\u0080½Åv¿Y".length();
                     int var2 = 0;

                     do {
                        var10001 = var2;
                        var2 += 8;
                        int var7 = (int)var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        var10001 = var3++;
                        long var8 = (((Object[])var7)[0] & 255L) << 56 | (((Object[])var7)[1] & 255L) << 48 | (((Object[])var7)[2] & 255L) << 40 | (((Object[])var7)[3] & 255L) << 32 | (((Object[])var7)[4] & 255L) << 24 | (((Object[])var7)[5] & 255L) << 16 | (((Object[])var7)[6] & 255L) << 8 | ((Object[])var7)[7] & 255L;
                        int var10 = (int)var0.doFinal(new byte[]{(byte)(var8 >>> 56), (byte)(var8 >>> 48), (byte)(var8 >>> 40), (byte)(var8 >>> 32), (byte)(var8 >>> 24), (byte)(var8 >>> 16), (byte)(var8 >>> 8), (byte)var8});
                        long var10004 = (((Object[])var10)[0] & 255L) << 56 | (((Object[])var10)[1] & 255L) << 48 | (((Object[])var10)[2] & 255L) << 40 | (((Object[])var10)[3] & 255L) << 32 | (((Object[])var10)[4] & 255L) << 24 | (((Object[])var10)[5] & 255L) << 16 | (((Object[])var10)[6] & 255L) << 8 | ((Object[])var10)[7] & 255L;
                        int var40 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     f = var6;
                     g = new Integer[3];
                     int var27 = 3 ^ 3;
                     boolean var38 = true;
                     e<"æ">((var27 != 0), -4392489829697150544L, var20);
                     break _clinit_done;
                  }

                  var14 = var15.charAt(var23);
                  break;
               default:
                  var18[var16++] = var34;
                  if ((var23 += var14) < var17) {
                     var14 = var15.charAt(var23);
                     continue label45;
                  }

                  var15 = "À\u0016+e§\u008e¹\u00856P8a.\u0082e²\u0010ì¶\u001b<ó\u0085\u0081\u001bv{¿ßdÅI\u0099";
                  var17 = "À\u0016+e§\u008e¹\u00856P8a.\u0082e²\u0010ì¶\u001b<ó\u0085\u0081\u001bv{¿ßdÅI\u0099".length();
                  var14 = 16;
                  var23 = -1;
            }

            var24 = var15.substring(++var23, var23 + var14);
            var10001 = 0;
         }
      }
      }
   }

   @Subscribe
   private void м(EventTimerSpeed var1) {
      long var2 = a ^ 93682823387900L;
      EventTimerSpeed var5 = var1;
      ʟ var6 = this;

      try {
         if (e<"Ñ">((Boolean)e<"Ñ">(e<"ù">(var6, -8293507733919757517L, var2), -8296183540554106625L, var2), -8300089796242317512L, var2)) {
            e<"Ñ">(var5, e<"ù">(var6, -8298736482100620545L, var2), -8294803324100333233L, var2);
         }
      } catch (class_151 var4) {
         throw e<"E">(var4, -8297330344504898617L, var2);
      }
   }

   public void onEnable() {
      long var1 = a ^ 101091991196999L;
      int var10003 = 3 & 4;
      boolean var10007 = true;
      e<"È">(this, 2, -4368766451293313497L, var1);
      boolean var10005 = true;
      e<"æ">((var10003 != 0), -4370295151727107613L, var1);
      e<"È">(this, 0.0, -4364492053745503614L, var1);
      e<"È">(this, e<"Ñ">(this, -4367912896004669141L, var1), -4366630734376741995L, var1);
   }

   public String getMetadata() {
      long var1 = a ^ 92228983748180L;
      return e<"Ñ">(e<"ù">(this, 2324160112360450571L, var1), 2341372820176690950L, var1);
   }

   private boolean Ŝ(class_746 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/ʟ.a J
      // 03: ldc2_w 15051586865797
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 6675015739133046953
      // 0b: lload 2
      // 0c: invokedynamic E (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: aload 4
      // 1a: ifnull 3f
      // 1d: ifnonnull 3e
      // 20: goto 2d
      // 23: ldc2_w 6674526542684658622
      // 26: lload 2
      // 27: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: athrow
      // 2d: bipush 5
      // 2e: bipush 3
      // 2f: ishr
      // 30: bipush 1
      // 31: dup
      // 32: pop2
      // 33: ireturn
      // 34: ldc2_w 6674526542684658622
      // 37: lload 2
      // 38: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: athrow
      // 3e: aload 0
      // 3f: ldc2_w 6675531153288329857
      // 42: lload 2
      // 43: invokedynamic Ñ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: bipush 2
      // 49: bipush 1
      // 4a: dup
      // 4b: pop2
      // 4c: ldc2_w 6677081763854722342
      // 4f: lload 2
      // 50: invokedynamic Ñ (Ljava/lang/Object;IJJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: astore 0
      // 56: ldc2_w 6670819551934388700
      // 59: lload 2
      // 5a: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: ldc2_w 6676057900510959216
      // 62: lload 2
      // 63: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: aload 0
      // 69: ldc2_w 6674781864807909255
      // 6c: lload 2
      // 6d: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: ldc2_w 6670819551934388700
      // 75: lload 2
      // 76: invokedynamic ë (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: ldc2_w 6676057900510959216
      // 7e: lload 2
      // 7f: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: aload 0
      // 85: ldc2_w 6672241459972493916
      // 88: lload 2
      // 89: invokedynamic ë (JJ)Lnet/minecraft/class_2350; bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: ldc2_w 6677604437153941753
      // 91: lload 2
      // 92: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʟ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: ireturn
      // try (12 -> 16): 17 net/minecraft/class_151
      // try (15 -> 28): 28 net/minecraft/class_151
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
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 3102;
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
            throw new RuntimeException("org/rusherhack/client/impl/ʟ", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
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
         throw new RuntimeException("org/rusherhack/client/impl/ʟ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 29078;
      if (g[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)(var1 >>> 56),
            (byte)(var1 >>> 48),
            (byte)(var1 >>> 40),
            (byte)(var1 >>> 32),
            (byte)(var1 >>> 24),
            (byte)(var1 >>> 16),
            (byte)(var1 >>> 8),
            (byte)var1
         };
         long var5 = f[var3];
         byte[] var7 = new byte[]{
            (byte)(var5 >>> 56),
            (byte)(var5 >>> 48),
            (byte)(var5 >>> 40),
            (byte)(var5 >>> 32),
            (byte)(var5 >>> 24),
            (byte)(var5 >>> 16),
            (byte)(var5 >>> 8),
            (byte)var5
         };
         Long var8 = Thread.currentThread().threadId();
         Object[] var9 = (Object[])i.get(var8);

         int var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = (int)var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/ʟ", var14);
         }

         int var15 = (((Object[])var10)[4] & 0xFF) << 24
            | (((Object[])var10)[5] & 0xFF) << 16
            | (((Object[])var10)[6] & 0xFF) << 8
            | ((Object[])var10)[7] & 0xFF;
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
         throw new RuntimeException("org/rusherhack/client/impl/ʟ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      }

      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      int var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 15;
         case 1 -> 20;
         case 2 -> 41;
         case 3 -> 28;
         case 4 -> 51;
         case 5 -> 45;
         case 6 -> 37;
         case 7 -> 8;
         case 8 -> 29;
         case 9 -> 26;
         case 10 -> 59;
         case 11 -> 33;
         case 12 -> 49;
         case 13 -> 56;
         case 14 -> 0;
         case 15 -> 12;
         case 16 -> 44;
         case 17 -> 34;
         case 18 -> 10;
         case 19 -> 36;
         case 20 -> 14;
         case 21 -> 24;
         case 22 -> 54;
         case 23 -> 63;
         case 24 -> 42;
         case 25 -> 18;
         case 26 -> 5;
         case 27 -> 53;
         case 28 -> 61;
         case 29 -> 47;
         case 30 -> 57;
         case 31 -> 46;
         case 32 -> 43;
         case 33 -> 6;
         case 34 -> 55;
         case 35 -> 35;
         case 36 -> 17;
         case 37 -> 60;
         case 38 -> 31;
         case 39 -> 3;
         case 40 -> 25;
         case 41 -> 16;
         case 42 -> 52;
         case 43 -> 30;
         case 44 -> 23;
         case 45 -> 39;
         case 46 -> 9;
         case 47 -> 22;
         case 48 -> 1;
         case 49 -> 27;
         case 50 -> 21;
         case 51 -> 58;
         case 52 -> 13;
         case 53 -> 7;
         case 54 -> 19;
         case 55 -> 4;
         case 56 -> 2;
         case 57 -> 62;
         case 58 -> 32;
         case 59 -> 40;
         case 60 -> 48;
         case 61 -> 50;
         case 62 -> 11;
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

      k[var4] = new String(var13);
      return var4;
   }

   private static void i() {
      j[0] = "NN&}aMNN1!mBT\u00051?mWSteg:";
      j[1] = "a0\u0015B|\u0000a0\u0002\u001ep\u000f{{\u0002\u0000p\u001a|\nWT)Y";
      j[2] = "G\u000b\bX\u0018:G\u000b\u001f\u0004\u00145]@\u001f\u001a\u0014 Z1MDL`";
      j[3] = "v>\t/\u001b+j$\u000bs\u0001?z'@b\u00057|\"\u001a/\u00003i @ʞ";
      j[4] = "=\u0010l%\u0002\u001d=\u0010{y\u000e\u0012'[{g\u000e\u0007 *)>^";
      j[5] = "9f#7ty9f4kxv#-4uxc$\\f+ $";
      j[6] = "cv`I Mcvw\u0015,By=w\u000b,W~L'V}";
      j[7] = int.class;
      k[7] = "java/lang/Integer";
      j[8] = "nUSi \brOQ5:\u001cbL\u001a$>\u0014dI@i;\u0010qK\u001aķ";
      j[9] = "?\u0002VI[b\u0016;JSY>\f/ZP\u0012/\u000b<\\\u0015O)\u0010:PU[b7+MOU\"\u0003u";
      j[10] = "t\u0019|?z'h\u0003~c`3x\u00005rd;~\u0005o?i\"rE\\}g0z\u0007h";
      j[11] = boolean.class;
      k[11] = "java/lang/Boolean";
      j[12] = "-c5E:\u0000&l$\nY\r3j";
      j[13] = double.class;
      k[13] = "java/lang/Double";
      j[14] = "AG\u0014:\u0019\u0015]]\u0016f\u0003\u0001M^]w\u0007\tK[\u0007:\n\u0010G\u001b\u0016b\u000e\u000eZF]d\u0007\u0001WP\u0001:.\u0016K[\u0007Y\u0004\u0016K";
      j[15] = "f7\u001d%n4f7\nyb;||\ngb.{\r[?0";
      j[16] = "ny(\u0004~krc*Xd\u007fb`aI`wde;\u0004mnh%:^err% Hf{b\u007f<\u0004\\r`r*XEpq~;";
      j[17] = float.class;
      k[17] = "java/lang/Float";
      j[18] = void.class;
      k[18] = "java/lang/Void";
      j[19] = "%\u0003\u000b1\u0005\u001a9\u0019\tm\u001f\u000e)\u001aB|\u0018\u001d/_\u001fz\u0003\u001b#\u001f\u000b1$\n>\u0005\u0005q\u0010";
      j[20] = "+w8\u0005Z\u007f x)J;q+s-\u0010";
      j[21] = "*sx\u007f\u0003s6iz#\u0019g&j12\u001do ok\u007f\u0010v,/z'\u0014h1r12\u001do ok\u007f4p ok\u0005\u0018k sL!\u0014c!";
      j[22] = "\u001c\u001e\u00040e\"\u0017\u0011\u0015\u007f\t!\u0019\u0013\u00170%";
      j[23] = "iG\\\u0015,\u0005u]^I6\u0011e^\u0015X1\u0002c\u001bH^*\u0004o[\\\u0015\u001c\u001fiY^Z0#cAOR0\u0017";
      j[24] = "\ri>'JS\u0011s<{PG\u0001pwjWT\u00075*lLR\u000bu>'}H\u0017v\nlLR\u000bu>";
      j[25] = "/HB\u0006hw$GSI\u0015o7@Z\u0000";
      j[26] = "ElSm\u000f+YvQ1\u0015?Iu\u001a \u00117Op@m\u00143Zr\u001aɩ";
      j[27] = "(gh;\bU(g\u007fg\u0004Z2,\u007fy\u0004O5]*&]";
      j[28] = "\u0012\u0017v\nWD\u000e\rtVMP\u001e\u000e?GJC\u0018KdPL]\u000eK\\EQY(\u0011xHV";
      j[29] = "\r^=\u0001-.\u0011D?]7:\u0001GtL32\u0007B.\u000166\u0012@tж";
      j[30] = "+zx([9+zotW611ojW#6@=4\u000fg";
      j[31] = "INj\u001bH~IN}GDqS\u0005}YDdTt,\u0006\u001d";
      j[32] = "fcg %+mlvoB3ipp#g\"";
      j[33] = ";3Rz#\\%;H5_H?6Kv";
      j[34] = "tG\u001f2\u000e@\u007fH\u000e}f@qG\u001d";
      j[35] = "'D\u0000w@\n9L\u001a8'\u000b(W\u0017b\u0001\r";
      j[36] = "R+>B`\bN1<\u001ez\u001c^2w\u000f~\u0014X7-Bs\rTw,\u0018{\u0011Nw\t\u0000s\u0004X+\f\u0018{\u0011N";
      j[37] = "M_";
      j[38] = "\t\u001ejm\u000ez\u0015\u0004h1\u0014n\u0005\u0007# \u0013}\u0003B~&\b{\u000f\u0002jm2z\u000b\u000eh1/j\u0012\u0018d-\u001b";
      j[39] = "\u001a{pnM{\u0006ar2Wo\u0016b9#Sg\u0010gcnVc\u0005e9ӵ";
      j[40] = "x[K3\u0004IdAIo\u001e]tB\u0002~\u001aUrGX3\u0017L~\u0007Jx\u0017Hb[I3\u001bSs\\@xXhxNKq\u0013]uEIP\u0019XbEI";
      j[41] = "\n~>tW\u0017\u0016d<(M\u0003\u0006gw9I\u000b\u0000b-tD\u0012\f\"89F\u0007\u0016\u007f6(VL\u0000b-3Q\u001bKE\u00143]\u000b\u000b@69D\u000e5`8#@\u0010";
      j[42] = "Lv]x9uLvJ$5zV=J:5oQL\u001bnf$";
      j[43] = ".G\u0010;\u0019Y2]\u0012g\u0003M\"^Yv\u0007E$[\u0003;\n\\(\u001b\u0012c\u000eB5FY{\u000eX6Z\u0005~Ei7P\u0019a;M\"^\u0012a";
      j[44] = "\u000f\u000b\u0017n`\u001b\u000f\u000b\u00002l\u0014\u0015@\u0000,l\u0001\u00121Qu4D";
      j[45] = "#`}PQ1?z\u007f\fK%/y4\u001dO-)|nPB4%<{\u001d@!?au\fPj<sy\u0015F0b[W\u0017[-\"A\u007f\fU!>pu\u000bM \u0001}l\u001bs(-k\u007f\fs%/y\u007f\n";
      j[46] = "\u001bB\u0017\u0015A8\u0005J\rZ#$\u0002W";
      j[47] = "\u007f=A6\u0006.\u007f=Vj\n!evVt\n4b\u0007\u0006-Xu";
      j[48] = "4C-\u001atZ*K7U<Z0A/\u00125Apr)\u001e>F=C/\u001e";
      j[49] = "\u001e\u000b";
      j[50] = ",L\u0005c(\u007f0V\u0007?2k UL.6c&P\u0016c;z*\u0010\u0004(;~6L\u0007c7e'K\u000e(tG,Z\u0017!?I\"J\u0007*5x:";
      j[51] = "!70PV@=-2\fLT-.y\u001dH\\++#PEE'k\"\nMY=k\u001e\u0010T@:\u0007\"\u0017HQ+7";
      j[52] = "sf\u001f/\u000fkmn\u0005`Gkwd\u001d'Np7E\u0006!M{xi:;Qnun\f<";
      j[53] = "<Y{2Er Cyn_f0@2\u007f[n6Eh2Vw:\u0005zyVs&Yy2Zh7^py\u0019J<OipR";
      j[54] = "\u0014\u0015A\u007f\u000b\u0001=,]e\t]'8MfBL +K#\u001fJ;-Gc\u000b\u0001\u001c<Zy\u0005A(b";
      j[55] = "\u001b:-dG\f\u0007 /8]\u0018\u0017#d)Y\u0010\u0011&>dT\t\u001df?>\\\u0015\u0007f%(_\u001c\u0017<9df\u001a\u0006'&&W\u0018\u0006";
      j[56] = "4\u0018HhD[4\u0018_4HT.S_*HA)\"\u000eu\u001a\n";
      j[57] = "1D=h.11D*4\">+\u000f**\"+,~{p{h";
      j[58] = "v\u0018Z%dwv\u0018MyhxlSMghmk\"\u001c8<.";
      j[59] = "(?F4Ft(?QhJ{2tQvJn5\u0005\u0003#\u0019/";
      j[60] = "UQ?3\u000bY\u001e\rk${ɧoYn&CYV\\w7\u0006";
      j[61] = "\u001bLr\u001dS`P\u0010&\n#ŗ!D2\u0001H2JNq\u0003#<G\u00148\u0004L<\u0018\u0016qa";
      j[62] = "P`\u0006{+FZ#\u0004\u0010\u007f@Cx\u0001|M\u0017\u0003(\\ \u001a\u0012Y'\u0014uu\u0012\u0006%]\u0010";
      j[63] = "!~\"d,l|xo{\u0011\f\u001cDZX\\W!~\"d,l|xo{";
      j[64] = "T{gWl+\u0002qyN\u0003>]v\u007fDj2dx\u007fTnT\u0005w$[f;\u0005(&\u0012\u0003";
      j[65] = "jm6~\u007fLj.c3\u0006Sa:i`Q\u0004;j4\f7Vk607j\u0006z&";
      j[66] = "3q:9mkcv2&9\u0001o'v!2m]s2ye?\nw0#9ns/g %\u00013q:9mkcv2&9\u0001";
      j[67] = "u5}{:Un'm3Zѿ\u0016i`4(Kyi?6a";
      j[68] = "V\u0013,eX?\u000b\u0015azeZ~5\\S!M7\u0012}&\u00179\fO{k\b";
      j[69] = "d\\f\u001c\rqn\u001fdwYwwDa\u001bk'4\u001e6w\u0003|4Vc\u0018\u0003#6\u001f\u0006\u001cLewH;\u0012\u0007+;$";
      j[70] = "J5k\u0014G\bQ,pS:\u0011F;{JV#\u0011\u007f+\u0014\u0000tH:`\u001c[EA>iD:\u0010[?c\\B\u0006\u0014? -_\u0019L:q\u0016V\u000eS\u007f\u001b";
      j[71] = "\\\u0016$\u001du\u0003VU&v!\u0005O\u000e#\u001a\u0013R\bU~ODYX\u0005%K\u007f\u0004\b\u00145v";
      j[72] = "a+n]8\u0011tj$VV\u001ap/|U:($i&\ff\u007f,8wSkDqhfCVNv8}\u000fm\u0013&)m2";
      j[73] = "E\\\n|RxR\b\u0014;ni/R^$\u0013eR\u0006Z*^\u0018";
      j[74] = "3Gs%\u0000QeMm<oP4Ir6(@]\u0012id\u001dK2\u00126fT.3Gs%\u0000QeMm<o";
      j[75] = "[\u0017AQIK\u0004QT\u0010\u00116\u0007AA\u000bIZ5\u0016\u0003Q\u0016\bb\u0015\u0000\u0006\u0013H\u0018G\u0007\u0002OJb\u0015\u0006[V\u000e\bE\u0001SIZb\u0015\u0001[HR\u0018P\u0007\u0007\u0014]b\u0013[T\\S\r\u0013\u0004V\u00156";
      j[76] = "]Y:\u001fT\u0004\u0000_w\u0000iXFUj\u000b\u0000[<\u00041\u000f\u0005PE\\f\f\u0019?";
      j[77] = "/j|\u0014\u0001\u001c%)~\u007fU\u001a<r{\u0013gNp\"$G0F+y}B\u000b\u001b{hm\u007f\u0001\u001c+s!D\\L:c\u001cN[\u001c!/'\u0013\u000b\r1\u0012w\u000fO\u000b,/yD\u0001G@";
      j[78] = "~F\"=p\u001a;O# \r_jX\u001e.vEmE$.qU\u0007\u001dxvn\u001fy\u0018/-vH\u0007]\"-\u007fY9\u0018+,b$";
      j[79] = "t\u001fj\u0011\tE~\\hz]Cg\u0007m\u0016o\u0010#Z;z\u0001\u001fj\u001dp\u0015\u0007NtW\nE^\u0011i\u0002eE\u0001\u0013 g";
      j[80] = " Q\u001f4_\u0015}WR+bc\u0007mo\u001a3. Q\u001f4_\u0015}WR+";
      j[81] = "OpM9#bX$S~\u001fbLnccecWrExvfds[yc\u0002\u001as\u001cvzm\u001a,\u001e?\u001f";
      j[82] = "Z(;K\u00071Pk9 S7I0<La`\u000ekb\u001f6k^;:\u001d\r6\u000e** ";
      j[83] = "$7+\u0006WYok\u007f\u0011'Ӊ\u001e;)\u001fZGco-\u0011\u0017";
      j[84] = "\u0016\u007f?|#\u001a]#kkSŵ,)lk2D\u0017t<z\"";
      j[85] = "cR\u0007NK'jV\u000e\u0016*smS\u001c\u0018FA=\u001fEG*)f\u0010\u000e\u001aE)9\u0012G\u007f";
      j[86] = "\u007f?Dllsu|F\u00073y}#HPc +w$66sqz\u001fkfba";
      j[87] = "\u0001W9>A-\u0017\u00189}00\b[!!\\\u0002\\\u001fxz0d\u000eL {\u000b9^]0FT%\u001d_0>Bj\u001d\u001cA";
      j[88] = "[(kBn?CueCQ.Vk\u0017G*9_~*x8%Fz[F 0_/6K!'\u000b\u0017";
      j[89] = "hbhK[\n#><\\+ǁRj9^\u0013\nko OV";
      j[90] = "v~jr\u0015V=\">ee˜Lv;g]Vus\"v\u0018";
      j[91] = "`[\u0002\u000fe\\iL\u001dJ\u000f\u0006y[\u001f\u001bs\u0000\u007f6\u0002\f\u007f\be\u000e\u0004\u000bq\n\u0005";
      j[92] = "q\u001bk\u000e1E:G?\u0019AmKC5M3C$CjOz";
      j[93] = "q^qCW\u0016.\u001dkMT.2\u000bc\u0013KR%\u001cW\u001fLR)\u0000c\t0\u0017q\u0003`\u001eJ\u001evZ3N0E8\u0019p\u001e\rKsW<r";
      j[94] = "h6\u000eo>_bu\f\u0004jY{.\thX\r7q_5\u000f^=u\u001c}~^~ Q\u0004dDx2\u00029j\u000f6~n";
      j[95] = "dZFAI7b]HC)oj_pCYs\u0003\u001bP\u0011[jl\u001b\u000f\u0013\u0012\u000f";
      j[96] = "\b[F=\u001e2\b\u0018\u0013pg-\u0003\f\u0019#0zY\\EOV(\t\u0000@t\u000bx\u0018\u0010";
      j[97] = "v\u000bnW\u00162bHmHv0cJCZ\u0012;BWvO\u001f9e[\rXL:sKp\fH4>6";
      j[98] = "<Dvv>v6\u0007t\u001da|>XzJ2,c\r\u0016,dv2\u0001-q4g\"";
      j[99] = "\tS^]cj\u0012JE\u001a\u001es\u0005]N\u0003rAX\u001a\u0014\\\u001e/S\u0011V\\t\u007fT\u0019I\b\u001e/S]\u0014\u0003cp\u0015HU[\u001e";
      j[100] = "\b@\bL\u0012]C\u001c\\[bT2\u0016[[\u0003\u0003\tK\u000bJ\u0013>";
      j[101] = "\"\u0017Y\u007f\u0003 ?\u001aZ9lo-\u000e\u001ak+\u007fD\u0001]c\u0011l9UYm\\\u0011\"\u0017Y\u007f\u0003 ?\u001aZ9l";
      j[102] = "\n(e\u00129:At1\u0005IϨ06?\f;$\u000es6\r&";
      j[103] = "H8\u000e.y\u0011\u0003dZ9\t\u001breGi4C\b0W6krH.\ro8\b\u001d>R0\t";
      j[104] = "[E);5ZQBq Mҁ!\u0013t{?^N\u0013+yv";
      j[105] = "z_K\"~=$IW2F>#V;;|>7[Fox0z&Pj#&7[\u0004n-kJM\u00015;&7\u0019\u0005;v[";
      j[106] = "8p\n)\u0000\r2wR2xƷBcXm\u0007\u0014#i_5\u001c";
      j[107] = "\u0014e0|\u0016\u001f\u0011 2;,@@cmd@r\u0010\"23,\u0018\u0017}alU@@~}\u0003";
      j[108] = "9dKcSSe;P}# \u0004?\u000bwO\u0007~6\f.\u001cW\u0004";
      j[109] = "_7\u0012\"00Jt\u0000\u007fS(^\u0019\bp<-H)o 5vW \u0000 jt\u001eE";
      j[110] = "A2n@+\u000fUqm_K\rTsLB3\u001fE\u000fgA%_\u0005op\u0015;\u00189";
      j[111] = "/]\u001f\r.\r9\u0012\u001fN_\u0010&Q\u0007\u00123\"r\u0015^O_D F\u0006Hd\u0019pW\u0016un\u001e LZN3N1\\gD4\u001e*\u0010\\\u0019d\u000f:-\u0003\u0005'\r:U\u0015J'NK";
      j[112] = "\u0002JFgWHI\u0016\u0012p'П8G\u001bu\u001a\u0017XPOk]+Q\u0013F&CEI]A+'\u001aSF\u001f&\u001cG\u0003W\u000f\u001bL[GQ\u0012&B\u0010\t\u001d~";
      j[113] = "6 xd_b6c-)&v1f#qJDe\"y/\u001a\u0013mq(w\u001b(0!9g&";
      j[114] = "\u001c^x\u0019\"A\f\u0018)F\u0018\u0018\u0001Zt\u0019u2\u000eBH\u0006q\u0003\u001b\u007fk\u0000y\u001f\u001bEu\u0015\u0018F\u0001\u001ba\u001fwF^\u0019(z";
      j[115] = "\u000fz@Q<j\u00059B:hl\u001cbGVZ8P=\u0011\n\rkZ9RC|k\u0019l\u001f:";
      j[116] = "\"*$-yO(i&F-I12#*\u001f\u001eqo}{H\u001dvb<~\"Mqj#*H";
      j[117] = "~X\u001e\tk*r\u0002\u001aJS\u001dK6*>\u001e\u001ePh\u0015K**4\u001a\u0019\u0011.i";
      j[118] = "[xV]\u0002,\u0010$\u0002Jr´a.\u0005J\u0013rZsU[\u0003";
      j[119] = "/\u0018.\u0018%\u0010%[,sq\u0016<\u0000)\u001fCEyZ~s+\u001d\u007f\u0012+\u001c+B}[N";
      j[120] = "\"}$=?)(&$ Oy#a\u0001++k#\u001d3<2s/d-~swN";
      j[121] = "\u0011\u0019]1C]L\u001f\u0010.~!6.#\u00199;65l\"\u001eW\u0002DW\u007f\u0018\u001a\u001d";
      j[122] = "o(;-s\u0019nx;(L\u0010qf'KqQrx%2)\u0006qdJ";
      j[123] = "\u001f*\u007f\u001e\u001aP\u00048n]\u007f\u000f\u000e*K\t\u0014\u0003\u000e*\u0013\u001d\u0006\u0011^1}\t\u0002\u0019\rV";
      j[124] = "=VPLL)\"WE\u0018r;.Tj}C+(I\u0006F\u001e{9Y;\u0016\u0002??D\u0006\u0018Iqs(";
      j[125] = " i>\"\u0003{fmq>cy}ok*4.\"20F\u0002el;r:\u0019|w|";
      j[126] = "^\u0006\u0005\n\u001d\u0010R\n\u0001Oa\t[\u000b\u0004\u0019aBW\u001d\u0003HZ\u001f\u0007\f\u0013u\\I^\u001a\r\f\u0004\u001e]\u0006bD\n\u0018]KY\u0019Z\tMv";
      j[127] = "\u001bsM'FVP/\u001906ź!.\u0012cJEBeN7]";
      j[128] = "H\u001c;a8hPR<l\\}L^F; gFD\u00036f=S[r6%h\u001e\"h,#zM\u001ffgm6!";
      j[129] = "\u001aD3?\u0000LQ\u0018g(pƸ Lb*HL\u0019I{;\r";
      j[130] = "3$\r5?X9g\u000f^k^ <\n2Y\reeW^7\u0002-&\u001711S3lmgt\u000e#fWb1\fd\\";
      j[131] = "b\u0010\u0005[I_<\u0006\u0019KqB3\u000fu\u0018\u001aR3TNEJC#iDB\u001aXoR\u0019\u0012\u000bHR";
      j[132] = "\u0015kbY7\u001d\u0002k3\u0013^\u0003\u001e%.e:\u0002\u001a)R@d\u0000\u000e(/\u0014`\u000eCU";
      j[133] = "J~t+(}R0s&L|N<\tq0rD&L|v(Q9=|5}\u001c@";
      j[134] = "<L\t\u000fgC<\u000f\\B\u001e\\7\u001bV\u0011I\u000bmK\b}/Y=\u0017\u000fFr\t,\u0007";
      j[135] = "\u0006Sdv\u0019OCU8*\u00165Q\u000e9t\u0011b\u0006Vl+F5\u0006Sdv\u0019OCU8*\u0016";
      j[136] = "$\u0004\u0018\u00188~q\u0002\b@Do~\u000b\u0006I\u0013<.^^%}0n\u001c\u0018J{apV";
      j[137] = "\u0005t\u0016XF\u0011Xr[G{G\u001diNN\u0000*\bjZO\u001aS\u0016(\u001bK{\u0015\u0002+UO\u0014\u0015])\u001c*";
      j[138] = "a:\u001bWWi*fO@'ȟ[bE\u0014Uo4b\u001a\u0016\u001c";
      j[139] = "#*\u0007_\u0010k.*\u0011\u0011|{#.&W\u0011m\"R\u0016\u0015\u0019}3/B\u0011\u00170N9\rP\u0000ls7F\u001eL\u0000";
      j[140] = "\u001f\u0012e\u0014c6\u0015Qg\u007f<<\u001d\u000ei(leIP\u0005Bh?\u001c\u0005|\u001a?<\u0000";
      j[141] = "Y\\n9hb\u0007Jr)P\u007f\u0010_bKao\u0002D#p<?\u0013T\u001ez;o\b\u0018%'k~\u0018%";
      j[142] = "\u001162guZ\u0005u1x\u0015X\u0004w\u001dboZ\u0002w0ds^\rP)nx[i::ht\nRgjyd7\u0018mhj-\u0006R6`\u007f\u0015";
      j[143] = "e\u0018*l&}x\u0015)*I\"g\u0002}i\u0017%g\u0018y\u0015\"vf\u0018ihvrhU\u0014";
      j[144] = "\u000f<\u001b8QPD`O/!Ҙ5f\u0019&M\\L>N%Q";
      j[145] = "X+\u0004K\u0013{Rh\u0006 G}K3\u0003Lu-\bbU \u001dv\b!\u0001O\u001d)\nhd";
      j[146] = "itx`S%~ f'o>e|\u007f>\u000e#l\u0011);P7f~)dR~\u0003";
      j[147] = "\u0001&f3jB\u000bedX5H\u0003:j\u000ff\u0018Q`\u0006g=\u0016\u001c;igb\u0014U";
      j[148] = "\">\u0004B8Ed:K^XG\u007f8QJ\u000f\u0010!o\t&7Q~>\u0004M=\u0012|";
      j[149] = "\u000b\u001e[nQp\u001cJE)m`a\u0010\u000f6\u0010m\u001cD\u000b8]\u0010";
      j[150] = ":)2;A\u001e7)s/,^H%x'HJ%(y0\u001cr(4x2\u0014\u001f%5of,";
      j[151] = "]cEP\u0013h\u0003uY@+e\na5\u0013@e\f'\u000eN\u0010t\u001c\u001a\u0004I@oP!Y\u0019Q\u007fm";
      j[152] = "\u0004|0\u0000W9Zj,\u0010o:]u@C\u00044U8{\u001eT%E\u0005q\u0019\u0004>\t>,I\u0015.44+\u0019\u000eb\u000fi{\b\u001e_";
      j[153] = "Ug\u0005V\u000eU_$\u0007=ZSF\u007f\u0002Qh\u0002\u0007$\\\f?T\u0000$\u0017DNTCqZ=TNEc\t\u0000Z\u0005\u000b/e";
      j[154] = "q6/#!r{u-Hutb.($G$!qvH/\u007f!<*'/ #uO";
      j[155] = "J\u0010m%\t2K@m 6!Nay;J15\u0013z|D%Z\u0013%~\r@";
      j[156] = "\u0002\u001630\ty\u001cW3>n#\u0010\u0013\"2\u0002\u0011FT}oUFL\u0004)4S}\u0011T8$nw\u0016\u0004#hU*F\u00153U";
      j[157] = "M`I\u0012v\u0002HyXW\u0015@Ou~KnZHhDKiJ\"0\u0018\u0013v\u0000\\5OHnW\"fIC-X\u001bcPRh;";
      j[158] = "F[*`\t>\r\u0007~wyȚ|S{uA>EVbd\u0004";
      j[159] = "5pHg\" s*Tae\u001b JRsj\u007f4'_r}+\f*Cs\u007f#a'Bd+\u001b";
      j[160] = "O+(=(^[h+\"H\\Zj\u000782^\\j*>.ZSM34%_7}q<5NJ)u2x3\u0006} 8u\b[-1(HBQ/\"ay\b\n'7Y";
      j[161] = "=K\u001b@IP&Y\u000b\b)Î^G\tY\u0011HgB\u0010HT";
      j[162] = "[Lsok5\u0005Zo\u007fS/\fojq2:\rN\u0003,88\n\b8qh)\u001a52v82V\u000eo&)\"k";
      j[163] = "]Kn\u0001/QW\blj{WNSi\u0006I\u0000\t\b7Z\u001e\u000bYXoW%V\tI\u007fj";
      j[164] = "qZ_\\\u001bY:\u0006\u000bKkɵK]X\u0010\u000f\u00055E\u0005\u001e\u000e";
      j[165] = "o\fpV7(eOr=c.|\u0014wQQ~0N!=b3x\faEt|xO\u0010";
      j[166] = "mkO'K9vrT`6 ae_yZ\u0012<\"\u0004%6&qb\u000e\u007f\u0007/ukV\u001eR5taNfDzt\"?n]$2v\u0007dF(c\u0019@\"G#3kArG&\f";
      j[167] = "tu6t\t\u0011~64\u001f]\u0017gm1soA%1k#8\u0011!h+bEE%ff\u001f";
      j[168] = "P{u\u0003\u0003WZ8whWQCcr\u0004e\u0001\u00008$hQAD2tYXEMj\u0015\u0003\bYB~hW\fW\u000f\u0003";
      j[169] = "J\u001b_PyJ\u0001G\u000bG\tžpA]NeF\t\u0019\nMy";
      j[170] = "Y]E\u000bK\u001eBOUC+\u001c:]]\u0000[\u0005AFO\u0010\u0013";
      j[171] = "'T\u0011|U\f\u007f\b\u0017%lRsmN.]Sx\u0001\b*\u0012O";
      j[172] = "DhMYBUN+O2\u001d_FtAeN\u000f\u001a*-\r\u0015\u0001YuB\rJ\u0003\u0010";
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
      }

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

   private static Field E(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      }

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
            var12 = D(1410133791654306L, 0L);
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
      }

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

   private static Method F(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      }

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
            var23 = D(1410133791654306L, 0L);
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
            var23 = D(1410133791654306L, 0L);
         }
      }
   }

   private static MethodHandle h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      int var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 249 && var8 != 200 && var8 != 235 && var8 != 230) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 209) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 69) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 249) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 200) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 235) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments(var9, var3.parameterCount() - 2, long.class, long.class);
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
         throw new RuntimeException("org/rusherhack/client/impl/ʟ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
