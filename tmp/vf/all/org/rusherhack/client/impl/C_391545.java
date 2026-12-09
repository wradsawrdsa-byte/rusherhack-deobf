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
import net.minecraft.class_746;
import org.rusherhack.local.LocalAccess;

public final class C_391545 {
   private long ɐ;
   private int Ŧ;
   private float ü;
   private int ӑ;
   private int й;
   private float ƛ;
   private boolean λ;
   private static final long a = C_D10D50.a(-6263437056319018209L, 2954514137439532348L, MethodHandles.lookup().lookupClass()).a(249357511427723L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final long[] h;
   private static final Long[] i;
   private static final Map j;
   private static final Object[] k = new Object[82];
   private static final String[] l = new String[82];

   public void Ǣ(class_746 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_391545.a J
      // 003: ldc2_w 1519689447874
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w -451809648183826619
      // 00e: lload 2
      // 00f: invokedynamic s (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014: ldc2_w -451191418044062669
      // 017: lload 2
      // 018: invokedynamic s (JJ)Lorg/rusherhack/client/api/utils/objects/PlayerInput; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: astore 0
      // 01e: astore 4
      // 020: aload 1
      // 021: dup
      // 022: ldc2_w -455178324866762967
      // 025: lload 2
      // 026: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: dup
      // 02c: astore 6
      // 02e: ldc2_w -457955719291864309
      // 031: lload 2
      // 032: invokedynamic Õ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: aload 6
      // 039: ldc2_w -457955719291864309
      // 03c: lload 2
      // 03d: invokedynamic Õ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: dmul
      // 043: aload 6
      // 045: ldc2_w -452233506661348850
      // 048: lload 2
      // 049: invokedynamic Õ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: aload 6
      // 050: ldc2_w -452233506661348850
      // 053: lload 2
      // 054: invokedynamic Õ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: dmul
      // 05a: dadd
      // 05b: ldc2_w -457748159545261605
      // 05e: lload 2
      // 05f: invokedynamic s (DJJ)D bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: dstore 7
      // 066: ldc2_w -451977752181196855
      // 069: lload 2
      // 06a: invokedynamic £ (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: f2d
      // 070: ldc2_w -451757479969299123
      // 073: lload 2
      // 074: invokedynamic s (DJJ)D bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: d2f
      // 07a: fstore 9
      // 07c: ldc2_w -4.1
      // 07f: ldc2_w 2.0
      // 082: aload 5
      // 084: ldc2_w -457432314851087357
      // 087: lload 2
      // 088: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: ldc2_w -458913302987754117
      // 090: lload 2
      // 091: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: ldc2_w -458804815412882899
      // 099: lload 2
      // 09a: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: checkcast java/lang/Double
      // 0a2: ldc2_w -458734627285896595
      // 0a5: lload 2
      // 0a6: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: ldc2_w 20.0
      // 0ae: ddiv
      // 0af: ldc2_w 3.6
      // 0b2: ddiv
      // 0b3: dsub
      // 0b4: ldc2_w 2.5
      // 0b7: dmul
      // 0b8: dsub
      // 0b9: d2f
      // 0ba: fstore 10
      // 0bc: aload 5
      // 0be: ldc2_w -457432314851087357
      // 0c1: lload 2
      // 0c2: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: ldc2_w -457869142382606009
      // 0ca: lload 2
      // 0cb: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: ldc2_w -458804815412882899
      // 0d3: lload 2
      // 0d4: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: checkcast java/lang/Boolean
      // 0dc: ldc2_w -458427964826187078
      // 0df: lload 2
      // 0e0: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: aload 4
      // 0e7: ifnull 165
      // 0ea: ifeq 164
      // 0ed: goto 0fa
      // 0f0: ldc2_w -459029373439143475
      // 0f3: lload 2
      // 0f4: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: athrow
      // 0fa: ldc2_w -452394714207257159
      // 0fd: lload 2
      // 0fe: invokedynamic s (JJ)J bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: aload 5
      // 105: ldc2_w -452182284109686971
      // 108: lload 2
      // 109: invokedynamic Õ (Ljava/lang/Object;JJ)J bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: lsub
      // 10f: ldc2_w -457140813290567140
      // 112: lload 2
      // 113: invokedynamic á (JJ)Ljava/util/concurrent/TimeUnit; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: sipush 6885
      // 11b: ldc2_w 7629713985421104348
      // 11e: lload 2
      // 11f: lxor
      // 120: invokedynamic z (IJ)J bsm=org/rusherhack/client/impl/C_391545.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: ldc2_w -458327126917900014
      // 128: lload 2
      // 129: invokedynamic £ (Ljava/lang/Object;JJJ)J bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: lcmp
      // 12f: aload 4
      // 131: ifnull 165
      // 134: goto 141
      // 137: ldc2_w -459029373439143475
      // 13a: lload 2
      // 13b: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: athrow
      // 141: ifgt 164
      // 144: goto 151
      // 147: ldc2_w -459029373439143475
      // 14a: lload 2
      // 14b: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: athrow
      // 151: bipush 3
      // 152: bipush 1
      // 153: ishr
      // 154: dup
      // 155: dup
      // 156: pop2
      // 157: goto 168
      // 15a: ldc2_w -459029373439143475
      // 15d: lload 2
      // 15e: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: athrow
      // 164: bipush 0
      // 165: bipush 1
      // 166: dup
      // 167: pop2
      // 168: istore 11
      // 16a: aload 5
      // 16c: ldc2_w -457432314851087357
      // 16f: lload 2
      // 170: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: ldc2_w -457869142382606009
      // 178: lload 2
      // 179: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: ldc2_w -458804815412882899
      // 181: lload 2
      // 182: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: checkcast java/lang/Boolean
      // 18a: ldc2_w -458427964826187078
      // 18d: lload 2
      // 18e: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: aload 4
      // 195: ifnull 21b
      // 198: ifne 21a
      // 19b: goto 1a8
      // 19e: ldc2_w -459029373439143475
      // 1a1: lload 2
      // 1a2: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: athrow
      // 1a8: aload 5
      // 1aa: ldc2_w -457432314851087357
      // 1ad: lload 2
      // 1ae: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: ldc2_w -458654516802513578
      // 1b6: lload 2
      // 1b7: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: ldc2_w -457140813290567140
      // 1bf: lload 2
      // 1c0: invokedynamic á (JJ)Ljava/util/concurrent/TimeUnit; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: sipush 9333
      // 1c8: ldc2_w 7828082557639518797
      // 1cb: lload 2
      // 1cc: lxor
      // 1cd: invokedynamic z (IJ)J bsm=org/rusherhack/client/impl/C_391545.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: ldc2_w -458327126917900014
      // 1d5: lload 2
      // 1d6: invokedynamic £ (Ljava/lang/Object;JJJ)J bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: l2d
      // 1dc: ldc2_w -459160858337084407
      // 1df: lload 2
      // 1e0: invokedynamic £ (Ljava/lang/Object;DJJ)Z bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: aload 4
      // 1e7: ifnull 21b
      // 1ea: goto 1f7
      // 1ed: ldc2_w -459029373439143475
      // 1f0: lload 2
      // 1f1: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: athrow
      // 1f7: ifne 21a
      // 1fa: goto 207
      // 1fd: ldc2_w -459029373439143475
      // 200: lload 2
      // 201: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: athrow
      // 207: bipush 3
      // 208: bipush 5
      // 209: iand
      // 20a: dup
      // 20b: dup
      // 20c: pop2
      // 20d: goto 21e
      // 210: ldc2_w -459029373439143475
      // 213: lload 2
      // 214: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 219: athrow
      // 21a: bipush 0
      // 21b: bipush 1
      // 21c: dup
      // 21d: pop2
      // 21e: istore 12
      // 220: dload 7
      // 222: ldc2_w 20.0
      // 225: dmul
      // 226: ldc2_w 3.6
      // 229: dmul
      // 22a: aload 5
      // 22c: ldc2_w -457432314851087357
      // 22f: lload 2
      // 230: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235: ldc2_w -451111949075252342
      // 238: lload 2
      // 239: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23e: ldc2_w -458804815412882899
      // 241: lload 2
      // 242: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 247: checkcast java/lang/Float
      // 24a: ldc2_w -458158369726004058
      // 24d: lload 2
      // 24e: invokedynamic £ (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: f2d
      // 254: dcmpl
      // 255: aload 4
      // 257: ifnull 2bb
      // 25a: ifge 2aa
      // 25d: goto 26a
      // 260: ldc2_w -459029373439143475
      // 263: lload 2
      // 264: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 269: athrow
      // 26a: aload 5
      // 26c: ldc2_w -457432314851087357
      // 26f: lload 2
      // 270: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 275: bipush 3
      // 276: bipush 3
      // 277: ixor
      // 278: bipush 1
      // 279: dup
      // 27a: pop2
      // 27b: ldc2_w -459263706379843208
      // 27e: lload 2
      // 27f: invokedynamic £ (Ljava/lang/Object;ZJJ)D bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 284: ldc2_w 4.0
      // 287: dcmpg
      // 288: aload 4
      // 28a: ifnull 2bf
      // 28d: goto 29a
      // 290: ldc2_w -459029373439143475
      // 293: lload 2
      // 294: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 299: athrow
      // 29a: ifge 2be
      // 29d: goto 2aa
      // 2a0: ldc2_w -459029373439143475
      // 2a3: lload 2
      // 2a4: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a9: athrow
      // 2aa: bipush 1
      // 2ab: dup
      // 2ac: dup
      // 2ad: pop2
      // 2ae: goto 2bb
      // 2b1: ldc2_w -459029373439143475
      // 2b4: lload 2
      // 2b5: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ba: athrow
      // 2bb: goto 2c2
      // 2be: bipush 0
      // 2bf: bipush 1
      // 2c0: dup
      // 2c1: pop2
      // 2c2: istore 13
      // 2c4: aload 1
      // 2c5: ldc2_w -451519832880691060
      // 2c8: lload 2
      // 2c9: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ce: aload 5
      // 2d0: ldc2_w -457432314851087357
      // 2d3: lload 2
      // 2d4: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d9: ldc2_w -459325976767397828
      // 2dc: lload 2
      // 2dd: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e2: ldc2_w -458804815412882899
      // 2e5: lload 2
      // 2e6: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2eb: checkcast java/lang/Integer
      // 2ee: ldc2_w -457527701246038946
      // 2f1: lload 2
      // 2f2: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f7: i2d
      // 2f8: dcmpg
      // 2f9: aload 4
      // 2fb: ifnull 415
      // 2fe: ifgt 3e0
      // 301: goto 30e
      // 304: ldc2_w -459029373439143475
      // 307: lload 2
      // 308: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30d: athrow
      // 30e: iload 13
      // 310: aload 4
      // 312: ifnull 415
      // 315: goto 322
      // 318: ldc2_w -459029373439143475
      // 31b: lload 2
      // 31c: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 321: athrow
      // 322: ifeq 3e0
      // 325: goto 332
      // 328: ldc2_w -459029373439143475
      // 32b: lload 2
      // 32c: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 331: athrow
      // 332: iload 12
      // 334: aload 4
      // 336: ifnull 415
      // 339: goto 346
      // 33c: ldc2_w -459029373439143475
      // 33f: lload 2
      // 340: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 345: athrow
      // 346: ifne 3e0
      // 349: goto 356
      // 34c: ldc2_w -459029373439143475
      // 34f: lload 2
      // 350: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 355: athrow
      // 356: aload 5
      // 358: dup
      // 359: dup_x1
      // 35a: ldc2_w -457432314851087357
      // 35d: lload 2
      // 35e: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 363: sipush 9313
      // 366: ldc2_w 8681135309300601107
      // 369: lload 2
      // 36a: lxor
      // 36b: pop2
      // 36c: pop
      // 36d: ldc "*\"/.&g)4+\"&#"
      // 36f: ldc2_w -458044372942344653
      // 372: lload 2
      // 373: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 378: ldc2_w -458221159302955342
      // 37b: lload 2
      // 37c: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 381: ldc2_w -457432314851087357
      // 384: lload 2
      // 385: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38a: ldc2_w -457560778139130988
      // 38d: lload 2
      // 38e: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 393: ldc2_w -458804815412882899
      // 396: lload 2
      // 397: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39c: checkcast java/lang/Float
      // 39f: ldc2_w -458158369726004058
      // 3a2: lload 2
      // 3a3: invokedynamic £ (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a8: ldc2_w -452079701182355078
      // 3ab: lload 2
      // 3ac: invokedynamic ª (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b1: bipush 2
      // 3b2: bipush 5
      // 3b3: iand
      // 3b4: aload 5
      // 3b6: dup_x1
      // 3b7: dup_x2
      // 3b8: bipush 5
      // 3b9: bipush 3
      // 3ba: ishr
      // 3bb: bipush 1
      // 3bc: dup
      // 3bd: pop2
      // 3be: ldc2_w -459139078048589120
      // 3c1: lload 2
      // 3c2: invokedynamic ª (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c7: bipush 1
      // 3c8: dup
      // 3c9: pop2
      // 3ca: ldc2_w -458278232444714034
      // 3cd: lload 2
      // 3ce: invokedynamic ª (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d3: goto 4e7
      // 3d6: ldc2_w -459029373439143475
      // 3d9: lload 2
      // 3da: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3df: athrow
      // 3e0: aload 1
      // 3e1: ldc2_w -451519832880691060
      // 3e4: lload 2
      // 3e5: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ea: aload 5
      // 3ec: ldc2_w -457432314851087357
      // 3ef: lload 2
      // 3f0: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f5: ldc2_w -452593060568992638
      // 3f8: lload 2
      // 3f9: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fe: ldc2_w -458804815412882899
      // 401: lload 2
      // 402: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 407: checkcast java/lang/Integer
      // 40a: ldc2_w -457527701246038946
      // 40d: lload 2
      // 40e: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 413: i2d
      // 414: dcmpl
      // 415: aload 4
      // 417: ifnull 42c
      // 41a: iflt 4e5
      // 41d: goto 42a
      // 420: ldc2_w -459029373439143475
      // 423: lload 2
      // 424: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 429: athrow
      // 42a: iload 12
      // 42c: ifne 4e5
      // 42f: aload 6
      // 431: aload 5
      // 433: dup_x1
      // 434: ldc2_w -457432314851087357
      // 437: lload 2
      // 438: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43d: sipush 20784
      // 440: ldc2_w 2543992026181002304
      // 443: lload 2
      // 444: lxor
      // 445: pop2
      // 446: pop
      // 447: ldc "K~^?_?TzG|NzB"
      // 449: ldc2_w -451611463235284433
      // 44c: lload 2
      // 44d: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 452: ldc2_w -458221159302955342
      // 455: lload 2
      // 456: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45b: ldc2_w -458714792992838875
      // 45e: lload 2
      // 45f: invokedynamic Õ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 464: dconst_1
      // 465: dcmpl
      // 466: ifle 485
      // 469: goto 476
      // 46c: ldc2_w -459029373439143475
      // 46f: lload 2
      // 470: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 475: athrow
      // 476: ldc 40.0
      // 478: goto 487
      // 47b: ldc2_w -459029373439143475
      // 47e: lload 2
      // 47f: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 484: athrow
      // 485: fload 10
      // 487: ldc2_w -452079701182355078
      // 48a: lload 2
      // 48b: invokedynamic ª (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 490: aload 5
      // 492: aload 6
      // 494: ldc2_w -458714792992838875
      // 497: lload 2
      // 498: invokedynamic Õ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49d: dconst_1
      // 49e: dcmpl
      // 49f: aload 4
      // 4a1: ifnull 4c8
      // 4a4: ifle 4c7
      // 4a7: goto 4b4
      // 4aa: ldc2_w -459029373439143475
      // 4ad: lload 2
      // 4ae: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b3: athrow
      // 4b4: bipush 5
      // 4b5: bipush 2
      // 4b6: ishr
      // 4b7: dup
      // 4b8: dup
      // 4b9: pop2
      // 4ba: goto 4cb
      // 4bd: ldc2_w -459029373439143475
      // 4c0: lload 2
      // 4c1: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c6: athrow
      // 4c7: bipush 0
      // 4c8: bipush 1
      // 4c9: dup
      // 4ca: pop2
      // 4cb: ldc2_w -459139078048589120
      // 4ce: lload 2
      // 4cf: invokedynamic ª (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d4: aload 5
      // 4d6: bipush 3
      // 4d7: bipush 2
      // 4d8: ishr
      // 4d9: bipush 1
      // 4da: dup
      // 4db: pop2
      // 4dc: ldc2_w -458278232444714034
      // 4df: lload 2
      // 4e0: invokedynamic ª (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e5: aload 5
      // 4e7: ldc2_w -452079701182355078
      // 4ea: lload 2
      // 4eb: invokedynamic Õ (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f0: fload 10
      // 4f2: fcmpl
      // 4f3: aload 4
      // 4f5: ifnull 5e3
      // 4f8: iflt 5e2
      // 4fb: goto 508
      // 4fe: ldc2_w -459029373439143475
      // 501: lload 2
      // 502: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 507: athrow
      // 508: iload 13
      // 50a: aload 4
      // 50c: ifnull 5e3
      // 50f: goto 51c
      // 512: ldc2_w -459029373439143475
      // 515: lload 2
      // 516: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51b: athrow
      // 51c: ifne 5e2
      // 51f: goto 52c
      // 522: ldc2_w -459029373439143475
      // 525: lload 2
      // 526: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52b: athrow
      // 52c: aload 5
      // 52e: ldc2_w -457432314851087357
      // 531: lload 2
      // 532: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 537: ldc2_w -451989492368084393
      // 53a: lload 2
      // 53b: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 540: ldc2_w -458804815412882899
      // 543: lload 2
      // 544: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 549: checkcast java/lang/Boolean
      // 54c: ldc2_w -458427964826187078
      // 54f: lload 2
      // 550: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 555: aload 4
      // 557: ifnull 5df
      // 55a: goto 567
      // 55d: ldc2_w -459029373439143475
      // 560: lload 2
      // 561: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 566: athrow
      // 567: ifeq 5ce
      // 56a: goto 577
      // 56d: ldc2_w -459029373439143475
      // 570: lload 2
      // 571: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 576: athrow
      // 577: aload 1
      // 578: ldc2_w -451519832880691060
      // 57b: lload 2
      // 57c: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 581: aload 5
      // 583: ldc2_w -457432314851087357
      // 586: lload 2
      // 587: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58c: ldc2_w -459325976767397828
      // 58f: lload 2
      // 590: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 595: ldc2_w -458804815412882899
      // 598: lload 2
      // 599: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59e: checkcast java/lang/Integer
      // 5a1: ldc2_w -457527701246038946
      // 5a4: lload 2
      // 5a5: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5aa: i2d
      // 5ab: dcmpg
      // 5ac: aload 4
      // 5ae: ifnull 5e3
      // 5b1: goto 5be
      // 5b4: ldc2_w -459029373439143475
      // 5b7: lload 2
      // 5b8: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5bd: athrow
      // 5be: ifgt 5e2
      // 5c1: goto 5ce
      // 5c4: ldc2_w -459029373439143475
      // 5c7: lload 2
      // 5c8: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5cd: athrow
      // 5ce: bipush 1
      // 5cf: dup
      // 5d0: dup
      // 5d1: pop2
      // 5d2: goto 5df
      // 5d5: ldc2_w -459029373439143475
      // 5d8: lload 2
      // 5d9: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5de: athrow
      // 5df: goto 5e6
      // 5e2: bipush 0
      // 5e3: bipush 1
      // 5e4: dup
      // 5e5: pop2
      // 5e6: istore 10
      // 5e8: aload 5
      // 5ea: ldc2_w -452079701182355078
      // 5ed: lload 2
      // 5ee: invokedynamic Õ (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f3: ldc_w -40.0
      // 5f6: fcmpl
      // 5f7: ifne 5fa
      // 5fa: aload 5
      // 5fc: ldc2_w -459139078048589120
      // 5ff: lload 2
      // 600: invokedynamic Õ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 605: aload 4
      // 607: ifnull 7d2
      // 60a: ifne 7c7
      // 60d: goto 61a
      // 610: ldc2_w -459029373439143475
      // 613: lload 2
      // 614: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 619: athrow
      // 61a: dload 7
      // 61c: aload 5
      // 61e: ldc2_w -457432314851087357
      // 621: lload 2
      // 622: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 627: ldc2_w -457784340881951306
      // 62a: lload 2
      // 62b: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 630: ldc2_w -458804815412882899
      // 633: lload 2
      // 634: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 639: checkcast java/lang/Boolean
      // 63c: ldc2_w -458427964826187078
      // 63f: lload 2
      // 640: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 645: ifeq 665
      // 648: goto 655
      // 64b: ldc2_w -459029373439143475
      // 64e: lload 2
      // 64f: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 654: athrow
      // 655: ldc2_w 0.8
      // 658: goto 668
      // 65b: ldc2_w -459029373439143475
      // 65e: lload 2
      // 65f: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 664: athrow
      // 665: ldc2_w 0.3
      // 668: dcmpg
      // 669: aload 4
      // 66b: ifnull 680
      // 66e: ifle 695
      // 671: goto 67e
      // 674: ldc2_w -459029373439143475
      // 677: lload 2
      // 678: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67d: athrow
      // 67e: iload 10
      // 680: aload 4
      // 682: ifnull 7d2
      // 685: ifeq 7c7
      // 688: goto 695
      // 68b: ldc2_w -459029373439143475
      // 68e: lload 2
      // 68f: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 694: athrow
      // 695: aload 6
      // 697: ldc2_w -458714792992838875
      // 69a: lload 2
      // 69b: invokedynamic Õ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a0: aload 5
      // 6a2: ldc2_w -457432314851087357
      // 6a5: lload 2
      // 6a6: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ab: ldc2_w -457784340881951306
      // 6ae: lload 2
      // 6af: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b4: ldc2_w -458804815412882899
      // 6b7: lload 2
      // 6b8: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6bd: checkcast java/lang/Boolean
      // 6c0: ldc2_w -458427964826187078
      // 6c3: lload 2
      // 6c4: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c9: ifeq 6e9
      // 6cc: goto 6d9
      // 6cf: ldc2_w -459029373439143475
      // 6d2: lload 2
      // 6d3: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d8: athrow
      // 6d9: ldc2_w 1.1
      // 6dc: goto 6ec
      // 6df: ldc2_w -459029373439143475
      // 6e2: lload 2
      // 6e3: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e8: athrow
      // 6e9: ldc2_w 0.1
      // 6ec: dcmpg
      // 6ed: aload 4
      // 6ef: ifnull 7d2
      // 6f2: ifgt 7c7
      // 6f5: goto 702
      // 6f8: ldc2_w -459029373439143475
      // 6fb: lload 2
      // 6fc: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 701: athrow
      // 702: iload 12
      // 704: aload 4
      // 706: ifnull 7d2
      // 709: goto 716
      // 70c: ldc2_w -459029373439143475
      // 70f: lload 2
      // 710: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 715: athrow
      // 716: ifne 7c7
      // 719: goto 726
      // 71c: ldc2_w -459029373439143475
      // 71f: lload 2
      // 720: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 725: athrow
      // 726: iload 11
      // 728: aload 5
      // 72a: dup_x1
      // 72b: bipush 3
      // 72c: bipush 1
      // 72d: ishr
      // 72e: aload 5
      // 730: ldc2_w -457432314851087357
      // 733: lload 2
      // 734: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 739: sipush 857
      // 73c: ldc2_w 3879420270884140584
      // 73f: lload 2
      // 740: lxor
      // 741: pop2
      // 742: pop
      // 743: ldc_w "4<&:3h ).&.& "
      // 746: ldc2_w -458044372942344653
      // 749: lload 2
      // 74a: invokedynamic s (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74f: ldc2_w -458221159302955342
      // 752: lload 2
      // 753: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 758: bipush 1
      // 759: dup
      // 75a: pop2
      // 75b: ldc2_w -459139078048589120
      // 75e: lload 2
      // 75f: invokedynamic ª (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 764: ifeq 784
      // 767: goto 774
      // 76a: ldc2_w -459029373439143475
      // 76d: lload 2
      // 76e: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 773: athrow
      // 774: ldc_w 20.0
      // 777: goto 7ad
      // 77a: ldc2_w -459029373439143475
      // 77d: lload 2
      // 77e: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 783: athrow
      // 784: aload 5
      // 786: ldc2_w -457432314851087357
      // 789: lload 2
      // 78a: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78f: ldc2_w -452509609927320356
      // 792: lload 2
      // 793: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 798: ldc2_w -458804815412882899
      // 79b: lload 2
      // 79c: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a1: checkcast java/lang/Float
      // 7a4: ldc2_w -458158369726004058
      // 7a7: lload 2
      // 7a8: invokedynamic £ (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7ad: ldc2_w -452079701182355078
      // 7b0: lload 2
      // 7b1: invokedynamic ª (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b6: aload 5
      // 7b8: bipush 5
      // 7b9: bipush 3
      // 7ba: ishr
      // 7bb: bipush 1
      // 7bc: dup
      // 7bd: pop2
      // 7be: ldc2_w -458278232444714034
      // 7c1: lload 2
      // 7c2: invokedynamic ª (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c7: aload 5
      // 7c9: ldc2_w -459139078048589120
      // 7cc: lload 2
      // 7cd: invokedynamic Õ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d2: aload 5
      // 7d4: swap
      // 7d5: aload 4
      // 7d7: ifnull 846
      // 7da: ifeq 828
      // 7dd: goto 7ea
      // 7e0: ldc2_w -459029373439143475
      // 7e3: lload 2
      // 7e4: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e9: athrow
      // 7ea: dup
      // 7eb: ldc2_w -451674635783103956
      // 7ee: lload 2
      // 7ef: invokedynamic Õ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f4: bipush 2
      // 7f5: bipush 3
      // 7f6: ixor
      // 7f7: dup
      // 7f8: dup
      // 7f9: pop2
      // 7fa: iadd
      // 7fb: ldc2_w -451674635783103956
      // 7fe: lload 2
      // 7ff: invokedynamic ª (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 804: aload 5
      // 806: dup
      // 807: bipush 3
      // 808: bipush 3
      // 809: ixor
      // 80a: bipush 1
      // 80b: dup
      // 80c: pop2
      // 80d: ldc2_w -457288734839032759
      // 810: lload 2
      // 811: invokedynamic ª (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 816: aload 4
      // 818: ifnonnull 861
      // 81b: goto 828
      // 81e: ldc2_w -459029373439143475
      // 821: lload 2
      // 822: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 827: athrow
      // 828: dup
      // 829: ldc2_w -457288734839032759
      // 82c: lload 2
      // 82d: invokedynamic Õ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 832: bipush 4
      // 833: bipush 5
      // 834: ixor
      // 835: dup
      // 836: dup
      // 837: pop2
      // 838: iadd
      // 839: goto 846
      // 83c: ldc2_w -459029373439143475
      // 83f: lload 2
      // 840: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 845: athrow
      // 846: ldc2_w -457288734839032759
      // 849: lload 2
      // 84a: invokedynamic ª (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84f: aload 5
      // 851: dup
      // 852: bipush 5
      // 853: bipush 3
      // 854: ishr
      // 855: bipush 1
      // 856: dup
      // 857: pop2
      // 858: ldc2_w -451674635783103956
      // 85b: lload 2
      // 85c: invokedynamic ª (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 861: ldc2_w -459139078048589120
      // 864: lload 2
      // 865: invokedynamic Õ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86a: aload 4
      // 86c: ifnull 8c7
      // 86f: ifne 8ca
      // 872: goto 87f
      // 875: ldc2_w -459029373439143475
      // 878: lload 2
      // 879: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87e: athrow
      // 87f: aload 5
      // 881: aload 4
      // 883: ifnull c48
      // 886: goto 893
      // 889: ldc2_w -459029373439143475
      // 88c: lload 2
      // 88d: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 892: athrow
      // 893: ldc2_w -457432314851087357
      // 896: lload 2
      // 897: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89c: ldc2_w -457784340881951306
      // 89f: lload 2
      // 8a0: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a5: ldc2_w -458804815412882899
      // 8a8: lload 2
      // 8a9: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8ae: checkcast java/lang/Boolean
      // 8b1: ldc2_w -458427964826187078
      // 8b4: lload 2
      // 8b5: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8ba: goto 8c7
      // 8bd: ldc2_w -459029373439143475
      // 8c0: lload 2
      // 8c1: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c6: athrow
      // 8c7: ifeq c46
      // 8ca: aload 5
      // 8cc: dup
      // 8cd: aload 4
      // 8cf: ifnull c49
      // 8d2: goto 8df
      // 8d5: ldc2_w -459029373439143475
      // 8d8: lload 2
      // 8d9: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8de: athrow
      // 8df: ldc2_w -458278232444714034
      // 8e2: lload 2
      // 8e3: invokedynamic Õ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e8: swap
      // 8e9: ldc2_w -457432314851087357
      // 8ec: lload 2
      // 8ed: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f2: ldc2_w -451845868125020752
      // 8f5: lload 2
      // 8f6: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8fb: ldc2_w -458804815412882899
      // 8fe: lload 2
      // 8ff: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 904: checkcast java/lang/Integer
      // 907: ldc2_w -457527701246038946
      // 90a: lload 2
      // 90b: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 910: if_icmpge c46
      // 913: goto 920
      // 916: ldc2_w -459029373439143475
      // 919: lload 2
      // 91a: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91f: athrow
      // 920: iload 12
      // 922: ifne c46
      // 925: goto 932
      // 928: ldc2_w -459029373439143475
      // 92b: lload 2
      // 92c: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 931: athrow
      // 932: aload 5
      // 934: ldc2_w -457432314851087357
      // 937: lload 2
      // 938: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93d: aload 0
      // 93e: aload 5
      // 940: ldc2_w -457432314851087357
      // 943: lload 2
      // 944: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 949: ldc2_w -457977900388737342
      // 94c: lload 2
      // 94d: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 952: ldc2_w -458804815412882899
      // 955: lload 2
      // 956: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95b: checkcast java/lang/Double
      // 95e: ldc2_w -458734627285896595
      // 961: lload 2
      // 962: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 967: ldc2_w -452402062897104882
      // 96a: lload 2
      // 96b: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;DJJ)D bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 970: iload 11
      // 972: aload 4
      // 974: ifnull 9be
      // 977: goto 984
      // 97a: ldc2_w -459029373439143475
      // 97d: lload 2
      // 97e: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 983: athrow
      // 984: ifeq 9b1
      // 987: goto 994
      // 98a: ldc2_w -459029373439143475
      // 98d: lload 2
      // 98e: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 993: athrow
      // 994: sipush 22677
      // 997: ldc2_w 5321607399491287268
      // 99a: lload 2
      // 99b: lxor
      // 99c: invokedynamic x (IJ)I bsm=org/rusherhack/client/impl/C_391545.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a1: bipush 1
      // 9a2: dup
      // 9a3: pop2
      // 9a4: goto 9c1
      // 9a7: ldc2_w -459029373439143475
      // 9aa: lload 2
      // 9ab: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b0: athrow
      // 9b1: sipush 3939
      // 9b4: ldc2_w 8410741878325604115
      // 9b7: lload 2
      // 9b8: lxor
      // 9b9: invokedynamic x (IJ)I bsm=org/rusherhack/client/impl/C_391545.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9be: bipush 1
      // 9bf: dup
      // 9c0: pop2
      // 9c1: i2d
      // 9c2: ddiv
      // 9c3: dstore 7
      // 9c5: fload 9
      // 9c7: f2d
      // 9c8: ldc2_w -458586593354547303
      // 9cb: lload 2
      // 9cc: invokedynamic s (DJJ)D bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d1: dload 7
      // 9d3: dmul
      // 9d4: dstore 14
      // 9d6: fload 9
      // 9d8: f2d
      // 9d9: ldc2_w -457665335510224943
      // 9dc: lload 2
      // 9dd: invokedynamic s (DJJ)D bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e2: dload 7
      // 9e4: dmul
      // 9e5: dstore 7
      // 9e7: aload 6
      // 9e9: dload 14
      // 9eb: dneg
      // 9ec: dconst_0
      // 9ed: dload 7
      // 9ef: ldc2_w -458475029167581539
      // 9f2: lload 2
      // 9f3: invokedynamic £ (Ljava/lang/Object;DDDJJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f8: astore 0
      // 9f9: aload 5
      // 9fb: ldc2_w -457432314851087357
      // 9fe: lload 2
      // 9ff: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a04: ldc2_w -457869142382606009
      // a07: lload 2
      // a08: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0d: ldc2_w -458804815412882899
      // a10: lload 2
      // a11: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a16: checkcast java/lang/Boolean
      // a19: ldc2_w -458427964826187078
      // a1c: lload 2
      // a1d: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a22: aload 4
      // a24: ifnull b53
      // a27: ifeq b18
      // a2a: goto a37
      // a2d: ldc2_w -459029373439143475
      // a30: lload 2
      // a31: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a36: athrow
      // a37: aload 0
      // a38: ldc2_w -457955719291864309
      // a3b: lload 2
      // a3c: invokedynamic Õ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a41: ldc2_w 20.0
      // a44: dmul
      // a45: ldc2_w -457240076036069047
      // a48: lload 2
      // a49: invokedynamic s (DJJ)D bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4e: ldc2_w 3.6
      // a51: dmul
      // a52: aload 5
      // a54: ldc2_w -457432314851087357
      // a57: lload 2
      // a58: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5d: ldc2_w -458913302987754117
      // a60: lload 2
      // a61: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a66: ldc2_w -458804815412882899
      // a69: lload 2
      // a6a: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6f: checkcast java/lang/Double
      // a72: ldc2_w -458734627285896595
      // a75: lload 2
      // a76: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7b: dcmpl
      // a7c: aload 4
      // a7e: ifnull af3
      // a81: goto a8e
      // a84: ldc2_w -459029373439143475
      // a87: lload 2
      // a88: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8d: athrow
      // a8e: ifle aae
      // a91: goto a9e
      // a94: ldc2_w -459029373439143475
      // a97: lload 2
      // a98: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9d: athrow
      // a9e: aload 0
      // a9f: ldc2_w 0.9
      // aa2: dconst_1
      // aa3: dup2
      // aa4: ldc2_w -455284630124013527
      // aa7: lload 2
      // aa8: invokedynamic £ (Ljava/lang/Object;DDDJJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aad: astore 0
      // aae: aload 0
      // aaf: ldc2_w -452233506661348850
      // ab2: lload 2
      // ab3: invokedynamic Õ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab8: ldc2_w 20.0
      // abb: dmul
      // abc: ldc2_w -457240076036069047
      // abf: lload 2
      // ac0: invokedynamic s (DJJ)D bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac5: ldc2_w 3.6
      // ac8: dmul
      // ac9: aload 5
      // acb: ldc2_w -457432314851087357
      // ace: lload 2
      // acf: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad4: ldc2_w -458913302987754117
      // ad7: lload 2
      // ad8: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // add: ldc2_w -458804815412882899
      // ae0: lload 2
      // ae1: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae6: checkcast java/lang/Double
      // ae9: ldc2_w -458734627285896595
      // aec: lload 2
      // aed: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af2: dcmpl
      // af3: aload 4
      // af5: ifnull b53
      // af8: ifle b18
      // afb: goto b08
      // afe: ldc2_w -459029373439143475
      // b01: lload 2
      // b02: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b07: athrow
      // b08: aload 0
      // b09: dconst_1
      // b0a: dup2
      // b0b: ldc2_w 0.9
      // b0e: ldc2_w -455284630124013527
      // b11: lload 2
      // b12: invokedynamic £ (Ljava/lang/Object;DDDJJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b17: astore 0
      // b18: aload 5
      // b1a: aload 4
      // b1c: ifnull c2c
      // b1f: ldc2_w -457432314851087357
      // b22: lload 2
      // b23: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b28: ldc2_w -457869142382606009
      // b2b: lload 2
      // b2c: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b31: ldc2_w -458804815412882899
      // b34: lload 2
      // b35: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3a: checkcast java/lang/Boolean
      // b3d: ldc2_w -458427964826187078
      // b40: lload 2
      // b41: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b46: goto b53
      // b49: ldc2_w -459029373439143475
      // b4c: lload 2
      // b4d: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b52: athrow
      // b53: ifne c12
      // b56: aload 0
      // b57: ldc2_w -457955719291864309
      // b5a: lload 2
      // b5b: invokedynamic Õ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b60: ldc2_w 20.0
      // b63: dmul
      // b64: ldc2_w -457240076036069047
      // b67: lload 2
      // b68: invokedynamic s (DJJ)D bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b6d: ldc2_w 3.6
      // b70: dmul
      // b71: aload 5
      // b73: ldc2_w -457432314851087357
      // b76: lload 2
      // b77: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7c: ldc2_w -458913302987754117
      // b7f: lload 2
      // b80: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b85: ldc2_w -458804815412882899
      // b88: lload 2
      // b89: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8e: checkcast java/lang/Double
      // b91: ldc2_w -458734627285896595
      // b94: lload 2
      // b95: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9a: dcmpg
      // b9b: aload 4
      // b9d: ifnull c0f
      // ba0: goto bad
      // ba3: ldc2_w -459029373439143475
      // ba6: lload 2
      // ba7: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bac: athrow
      // bad: ifgt c46
      // bb0: goto bbd
      // bb3: ldc2_w -459029373439143475
      // bb6: lload 2
      // bb7: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bbc: athrow
      // bbd: aload 0
      // bbe: ldc2_w -452233506661348850
      // bc1: lload 2
      // bc2: invokedynamic Õ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc7: ldc2_w 20.0
      // bca: dmul
      // bcb: ldc2_w -457240076036069047
      // bce: lload 2
      // bcf: invokedynamic s (DJJ)D bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd4: ldc2_w 3.6
      // bd7: dmul
      // bd8: aload 5
      // bda: ldc2_w -457432314851087357
      // bdd: lload 2
      // bde: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_C7F15E; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be3: ldc2_w -458913302987754117
      // be6: lload 2
      // be7: invokedynamic Õ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bec: ldc2_w -458804815412882899
      // bef: lload 2
      // bf0: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf5: checkcast java/lang/Double
      // bf8: ldc2_w -458734627285896595
      // bfb: lload 2
      // bfc: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c01: dcmpg
      // c02: goto c0f
      // c05: ldc2_w -459029373439143475
      // c08: lload 2
      // c09: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0e: athrow
      // c0f: ifgt c46
      // c12: aload 1
      // c13: aload 0
      // c14: ldc2_w -452309657841008276
      // c17: lload 2
      // c18: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c1d: aload 5
      // c1f: goto c2c
      // c22: ldc2_w -459029373439143475
      // c25: lload 2
      // c26: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c2b: athrow
      // c2c: dup
      // c2d: ldc2_w -458278232444714034
      // c30: lload 2
      // c31: invokedynamic Õ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c36: bipush 4
      // c37: bipush 5
      // c38: ixor
      // c39: dup
      // c3a: dup
      // c3b: pop2
      // c3c: iadd
      // c3d: ldc2_w -458278232444714034
      // c40: lload 2
      // c41: invokedynamic ª (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c46: aload 5
      // c48: dup
      // c49: ldc2_w -452079701182355078
      // c4c: lload 2
      // c4d: invokedynamic Õ (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c52: f2d
      // c53: aload 5
      // c55: ldc2_w -457393999047789907
      // c58: lload 2
      // c59: invokedynamic Õ (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c5e: f2d
      // c5f: aload 5
      // c61: ldc2_w -459139078048589120
      // c64: lload 2
      // c65: invokedynamic Õ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c6a: ifeq c7d
      // c6d: ldc2_w 0.1
      // c70: goto c80
      // c73: ldc2_w -459029373439143475
      // c76: lload 2
      // c77: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c7c: athrow
      // c7d: ldc2_w 0.2
      // c80: ldc2_w -459001280849704717
      // c83: lload 2
      // c84: invokedynamic s (DDDJJ)D bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c89: d2f
      // c8a: ldc2_w -457393999047789907
      // c8d: lload 2
      // c8e: invokedynamic ª (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c93: aload 5
      // c95: dup
      // c96: ldc2_w -458278232444714034
      // c99: lload 2
      // c9a: invokedynamic Õ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9f: bipush 3
      // ca0: bipush 5
      // ca1: iand
      // ca2: dup
      // ca3: dup
      // ca4: pop2
      // ca5: iadd
      // ca6: ldc2_w -458278232444714034
      // ca9: lload 2
      // caa: invokedynamic ª (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_391545.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // caf: return
   }

   public C_391545(Module_C7F15E var1) {
      long var2 = a ^ 88685110601075L;
      int var10006 = 2 & 5;
      int var10008 = 5 >> 3;
      int var10010 = 5 >> 3;
      int var10012 = 3 >> 2;
      this.Į = var1;
      super();
      boolean var10014 = true;
      long var10013 = -1940595444222081423L;
      this.λ = (boolean)var10012;
      boolean var9 = true;
      long var10011 = -1942734213554436451L;
      this.й = var10010;
      boolean var8 = true;
      long var10009 = -1939305858384090888L;
      this.Ŧ = var10008;
      boolean var7 = true;
      long var10007 = -1940330531772571777L;
      this.ӑ = var10006;
      long var10005 = -1939270928419295716L;
      this.ü = 0.0F;
      long var10003 = -1943107382379579957L;
      this.ƛ = 0.0F;
      long var10001 = -1942858285809508088L;
      var10001 = System.currentTimeMillis();
      long var10002 = -1943066487897601036L;
      this.ɐ = var10001;
   }

   public void М(boolean var1) {
      long var2 = a ^ 131080186879634L;
      int var10003 = 3 & 4;
      int var10005 = 5 >> 3;
      boolean var10007 = true;
      long var10006 = -6993886647354081904L;
      this.λ = (boolean)var10005;
      boolean var8 = true;
      long var9 = -6993060844252453730L;
      this.ӑ = var10003;
      long var10004 = -6992097875512208615L;
      this.Ŧ = var10003;
      long var10002 = -6995460103349633668L;
      this.й = var10003;
      var10004 = -6995895900188373462L;
      this.ƛ = 0.0F;
      var10002 = -6991991518233291267L;
      this.ü = 0.0F;
      long var10001 = -6996144997311702295L;
      var10001 = System.currentTimeMillis();
      var10002 = -6995795782571937771L;
      this.ɐ = var10001;
   }

   public float ŷ() {
      long var1 = a ^ 55916642881430L;
      long var10001 = -8074055633249106695L;
      return this.ü;
   }

   static {
      a();
      long var22 = a ^ 20681876034514L;
      Cipher var24;
      Cipher var10000 = var24 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var22 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var25 = 1; var25 < 8; var25++) {
         var10003[var25] = (byte)((int)(var22 << var25 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var31 = new String[3];
      int var29 = 0;
      String var28 = "÷b\u00988\fn\u0088ícc:ZÎ>¼ñF¾|j°ÛLq \u008fòèð¥MÀF\u0097¶v=ÕÌa¦nú?j/yIÔQ\u000eã®¸?ç\u001a\u0018VYlêWsuBûØC0«\u0019¨¤ÙÅ¬y©1Â\u0083";
      int var30 = "÷b\u00988\fn\u0088ícc:ZÎ>¼ñF¾|j°ÛLq \u008fòèð¥MÀF\u0097¶v=ÕÌa¦nú?j/yIÔQ\u000eã®¸?ç\u001a\u0018VYlêWsuBûØC0«\u0019¨¤ÙÅ¬y©1Â\u0083".length();
      char var27 = 24;
      int var26 = -1;

      while (true) {
         byte[] var32 = var24.doFinal(var28.substring(++var26, var26 + var27).getBytes("ISO-8859-1"));
         String var41 = a(var32).intern();
         int var10001 = -1;
         var31[var29++] = var41;
         if ((var26 += var27) >= var30) {
            b = var31;
            c = new String[3];
            g = new HashMap(13);
            Cipher var11;
            var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)((int)(var22 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

            for (int var12 = 1; var12 < 8; var12++) {
               var10003[var12] = (byte)((int)(var22 << var12 * 8 >>> 56));
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var17 = new long[2];
            int var14 = 0;
            String var15 = "ÀFyW\u009a)y,x÷\u0015a\u0093ÅNq";
            int var16 = "ÀFyW\u009a)y,x÷\u0015a\u0093ÅNq".length();
            byte var13 = 0;

            do {
               var10001 = var13;
               var13 += 8;
               byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
               var10001 = var14++;
               long var19 = ((long)var18[0] & 255L) << 56
                  | ((long)var18[1] & 255L) << 48
                  | ((long)var18[2] & 255L) << 40
                  | ((long)var18[3] & 255L) << 32
                  | ((long)var18[4] & 255L) << 24
                  | ((long)var18[5] & 255L) << 16
                  | ((long)var18[6] & 255L) << 8
                  | (long)var18[7] & 255L;
               byte[] var21 = var11.doFinal(
                  new byte[]{
                     (byte)((int)(var19 >>> 56)),
                     (byte)((int)(var19 >>> 48)),
                     (byte)((int)(var19 >>> 40)),
                     (byte)((int)(var19 >>> 32)),
                     (byte)((int)(var19 >>> 24)),
                     (byte)((int)(var19 >>> 16)),
                     (byte)((int)(var19 >>> 8)),
                     (byte)((int)var19)
                  }
               );
               long var10004 = ((long)var21[0] & 255L) << 56
                  | ((long)var21[1] & 255L) << 48
                  | ((long)var21[2] & 255L) << 40
                  | ((long)var21[3] & 255L) << 32
                  | ((long)var21[4] & 255L) << 24
                  | ((long)var21[5] & 255L) << 16
                  | ((long)var21[6] & 255L) << 8
                  | (long)var21[7] & 255L;
               byte var46 = -1;
               var17[var10001] = var10004;
            } while (var13 < var16);

            e = var17;
            f = new Integer[2];
            j = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)((int)(var22 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)((int)(var22 << var1 * 8 >>> 56));
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[2];
            int var3 = 0;
            String var4 = "ÒRi×,¸\u009c\u0091\u0005í\u0099¥À]½ê";
            int var5 = "ÒRi×,¸\u009c\u0091\u0005í\u0099¥À]½ê".length();
            byte var2 = 0;

            do {
               int var39 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var39, var2).getBytes("ISO-8859-1");
               var39 = var3++;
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
               long var49 = ((long)var10[0] & 255L) << 56
                  | ((long)var10[1] & 255L) << 48
                  | ((long)var10[2] & 255L) << 40
                  | ((long)var10[3] & 255L) << 32
                  | ((long)var10[4] & 255L) << 24
                  | ((long)var10[5] & 255L) << 16
                  | ((long)var10[6] & 255L) << 8
                  | (long)var10[7] & 255L;
               byte var48 = -1;
               var6[var39] = var49;
            } while (var2 < var5);

            h = var6;
            i = new Long[2];
            return;
         }

         var27 = var28.charAt(var26);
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 19673;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_391545", var10);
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_391545" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 6616;
      if (f[var3] == null) {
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
         long var5 = e[var3];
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
         Object[] var9 = (Object[])g.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_391545", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         f[var3] = var15;
      }

      return f[var3];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_391545" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 14224;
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
         long var5 = h[var3];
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
            throw new RuntimeException("org/rusherhack/client/impl/C_391545", var14);
         }

         long var15 = ((long)var10[0] & 255L) << 56
            | ((long)var10[1] & 255L) << 48
            | ((long)var10[2] & 255L) << 40
            | ((long)var10[3] & 255L) << 32
            | ((long)var10[4] & 255L) << 24
            | ((long)var10[5] & 255L) << 16
            | ((long)var10[6] & 255L) << 8
            | (long)var10[7] & 255L;
         i[var3] = var15;
      }

      return i[var3];
   }

   private static long c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = c(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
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
         throw new RuntimeException("org/rusherhack/client/impl/C_391545" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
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
               case 0 -> 58;
               case 1 -> 22;
               case 2 -> 18;
               case 3 -> 17;
               case 4 -> 52;
               case 5 -> 10;
               case 6 -> 42;
               case 7 -> 0;
               case 8 -> 56;
               case 9 -> 62;
               case 10 -> 60;
               case 11 -> 11;
               case 12 -> 2;
               case 13 -> 47;
               case 14 -> 37;
               case 15 -> 1;
               case 16 -> 5;
               case 17 -> 4;
               case 18 -> 54;
               case 19 -> 32;
               case 20 -> 38;
               case 21 -> 43;
               case 22 -> 16;
               case 23 -> 23;
               case 24 -> 45;
               case 25 -> 34;
               case 26 -> 44;
               case 27 -> 13;
               case 28 -> 20;
               case 29 -> 33;
               case 30 -> 39;
               case 31 -> 35;
               case 32 -> 19;
               case 33 -> 51;
               case 34 -> 36;
               case 35 -> 15;
               case 36 -> 12;
               case 37 -> 48;
               case 38 -> 6;
               case 39 -> 26;
               case 40 -> 59;
               case 41 -> 57;
               case 42 -> 3;
               case 43 -> 29;
               case 44 -> 21;
               case 45 -> 53;
               case 46 -> 61;
               case 47 -> 28;
               case 48 -> 55;
               case 49 -> 41;
               case 50 -> 24;
               case 51 -> 46;
               case 52 -> 30;
               case 53 -> 50;
               case 54 -> 40;
               case 55 -> 31;
               case 56 -> 49;
               case 57 -> 27;
               case 58 -> 25;
               case 59 -> 14;
               case 60 -> 7;
               case 61 -> 63;
               case 62 -> 8;
               default -> 9;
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

   private static void a() {
      k[0] = "_6 \u001b'cC,\"G=wS/iV9\u007fU*3\u001b<{@(iϡ";
      k[1] = float.class;
      l[1] = "java/lang/Float";
      k[2] = ":\"\u0002\u001ash1-\u0013U\u000e}#7\u0011\u0016";
      k[3] = long.class;
      l[3] = "java/lang/Long";
      k[4] = int.class;
      l[4] = "java/lang/Integer";
      k[5] = boolean.class;
      l[5] = "java/lang/Boolean";
      k[6] = "}^P\u001c\u0002\u0005}^G@\u000e\ng\u0015G^\u000e\u001f`d\u0016\u0006\\";
      k[7] = double.class;
      l[7] = "java/lang/Double";
      k[8] = "2\u0007z7O82\u0007mkC7(LmuC\"/=9-\u0014";
      k[9] = "%4Z}\u0001b%4M!\rm?\u007fM?\rx8\u000e\u001ff]";
      k[10] = "G\r\u001c\u001cB2[\u0017\u001e@X&K\u0014UQ_5MQ\u000eFY+[Q6SD/}\u000b\u0012^C";
      k[11] = "l\u0003\u0013_L`p\u0019\u0011\u0003Vt`\u001aZ\u0012R|f\u001f\u0000_Wxs\u001dZā";
      k[12] = "r\u0007L\u000e\u0014Rn\u001dNR\u000eF~\u001e\u0005C\tUx[XE\u0012St\u001bL\u000e(Rp\u0017NR5Bi\u0001BN\u0001";
      k[13] = "8\u0016n#]7$\fl\u007fG#4\u000f'n@02Jzh[6>\nn#|'#\u0010`cH";
      k[14] = "\u0002\u0017k\u0016k,\t\u0018zY\n\"\u0002\u0013~\u0003";
      k[15] = "8/@?^G$5BcDS46\trC@2sReE^$ssxAW%";
      k[16] = "UrP*lz^}Ae\u0000yP\u007fC*,";
      k[17] = "t*T0\u001a\u0014j\"N\u007fW\u000ep(W#F\u0004p?\f\u0005]\f{\u001eL8@";
      k[18] = "{v*H{\bpy;\u0007\u0011\u000bdu0L";
      k[19] = "#)`\u0010H\u0016(&q_+\u001b= ";
      k[20] = "9vcb\u0005\u000f%la>\u001f\u001b5o*/\u0018\b3*w)\u0003\u000e?jcb5\u00159ha-\u0019)3pp%\u0019\u001d";
      k[21] = "9x.\u001dSJ2w?R.R!p6\u001b";
      k[22] = void.class;
      l[22] = "java/lang/Void";
      k[23] = "z}\u0006\u0013pdqr\u0017\\\u0018d\u007f}\u0004";
      k[24] = "\"\u0007\n|_n>\u001d\b Ez.\u001eC1Bi([\b$Hu9[\u001e'Oh.\u0007\u00040H5\u001e\u0000\u000f!Ni$\u0017\b oz>\u0010";
      k[25] = "\u0016\u001d\u0003\"eH\u001d\u0012\u0012m\u0002J\b\u0019\u0012&9";
      k[26] = "f\u00025\u00041#z\u00187X+7j\u001b|I/?l\u001e&\u0004\"&`^'^*:z^=H)3j\u0004!\u0004\u0013:h\t7X\n8y\u0005&";
      k[27] = "*g&zS46}$&I &~o7M( {5zH,5yoϽ";
      k[28] = "#\u001b\nHEA\n\"\u0016RG\u001d\u00106\u0006Q\f\f\u0017%\u0000\u0014Q\n\f#\fTEA+2\u0011NK\u0001\u001fl";
      k[29] = "\u001b\u0015Z|\u0004M\u0007\u000fX \u001eY\u0017\f\u00131\u001aQ\u0011\tI|\u0017H\u001dIH&\u001fT\u0007Im>\u0017A\u0011\u0015h&\u001fT\u0007";
      k[30] = "G$\u000f6\\\t\u001a(\u000278\u0000\u00163\u0006lT2B\u007fV3\u0005eFu\u001e3T\n\u000b2\u000ft8XA7^gW\u0015\u0006&\u0019\u000b\u0005_\u0003w\ndH\u0018\u00120f7S\fF+\nj_\u0001GO";
      k[31] = "jXh-Y$4\\h9d\":C0,\b\u0010n\u000fozTGkT9v\u0000+6X4wd";
      k[32] = "\fpp4'\u0005\\>\u007f_/j\t1pc~\u0012J\u007f}8FT\u0006`,g>\u0017Hmw_";
      k[33] = "(t\u001d\u0015+@w~\u0007\u001cJSqc\u0016\r2Usv\u0007\u001aJ\u000f-gC\u001b%Bjv\u0004ww\bo'\u0017\u0018:O~`{JpJ/s\u0014\u00077[h\u001fFM2\n{p\u000b\n#M\u0017";
      k[34] = "\u001cl\"]\u0018\rG:eDwǒ,d:K\fA\u00145f\u001e\u001b";
      k[35] = "y't8\u007f\n+tq'F\u001c%5P-\"\u000e%Igu(\u0003r)5/7\u001fH";
      k[36] = "sRn\rRb(\u0004)\u0014=ՎCZv\u001bF.{\u000b*NQ";
      k[37] = "vAR~-\u000f-\u0017\u0015gBгFE\u0011b'\u000e6\u0004Xg>2{CP4.]6\u0004AsB";
      k[38] = "w_@Y&\u0011\"ZK\bF\u0013wA\u0001\n*k#\u0000\u0002_*\u0004nG\u0013\u0018FW'T\u001f[6\u0016nQ\u0006g";
      k[39] = "(6Fmq\\xxI\u0006Σ3/\u007fHc,Cn6Mz";
      k[40] = ";pr;N\u001cf|\u007f:*\u0015jg{aF'># ?*M=c#jE\u0000zrd\u0006\u0017J\u007f#wiZ\rnd\u001b;\u0010\b?wtvW\u0019x\u001b'mCMcwzaNL\u0007";
      k[41] = "T3@\u0011R\u0007\u000e,H\u00123\nY.\u0015\u001dZ\u0006` \u0015\r^`\u0002p\u001f\u0015\u000f\u0010C9\u001a\f3";
      k[42] = "fl(\u000f\u001bEl6)\u001a$Rj\u00108\u0012@OvUc\u001b\u0018\u0017p4:\u0006J\u0012\ro4J\u001dSl6)\u0018\u0018.";
      k[43] = "\u007f)2B<//g=)҄@~(hK;z#97\u0019";
      k[44] = ")Pckpv+\u0001p4\u001e'\"\u0011y?s\u0015,\bn6\u001ev\u007f\u0014+7q;8\u0005l[";
      k[45] = "S|W\u0003\u0013\u0002\u000epZ\u0002w\u0000\u000ezZR WT*\u0007>JT\u0017/RQ\u0007\u0013\u0006h";
      k[46] = "G4c+Rn\u001cb$2=˷we|c\u00033\r0yhR";
      k[47] = "\u0015~U(\fb\u0004kFgkt\u0018c,dQwAiC)\u0016f\u0006\u0005\u0011c\u00137\u0015j\\$\u0002py";
      k[48] = "#jq\u001f'\f~f|\u001eC\u000e~l|N\u0014Y$<\"\"~Zg9tM3\u001dv~";
      k[49] = "{iF\u007f\\} ?\u0001f3ԸK<QkR{6/\u0004=H";
      k[50] = "\u0003|t=\u00190X*3$vζ3)c)\u00176N:6\u007f\r";
      k[51] = "\u0015^\u001avV^\u0004K\t91H\u0000_\u001f\u0007\f\t\u0001\u001d\u000fhAN\u0010Zc:\u000bKAI\fwLZ\u0006%";
      k[52] = "\u0002v0\u0002=RY w\u001bRƽ2 q\u000bl\u0016V.8Jho\\33Ab\u0001\u000e-3\nR";
      k[53] = "sl\u0014Z*0tb\u001b\u0000L?yy\fA\u00128yc\b=un{o\fQ3 ~'e";
      k[54] = "Xjk\u0015i`\\0i\u0014\u0012!8<,\u0003,t\\2eB(\rVilFkiX -B\u0012";
      k[55] = "q:M\u0015'h*l\n\fHѵA2U\u00033$yc\tV$";
      k[56] = "\b|{S5-X2t8 B\n3}I=.L}x\u0001";
      k[57] = "sE)\u0013\u0007T#\u000b&xĈ;rDs\u001a\u0000\u0001/U,H";
      k[58] = "\u0002<\u001be}4\u0013)\b*\u001a0\u0004<b) !V+\rdg0\u0011G_.ba\u0002(\u0012is&n";
      k[59] = "@\tb-y\u007fJSc8FOf{T\u0012\nO+[*%?+@Qp$*";
      k[60] = "(f\u0017\fu\u00039s\u0004C\u0012\u0005#fn@(\u0016|q\u0001\ro\u0007;\u001dSGjV(r\u001e\u0000{\u0011D";
      k[61] = "wNw;o$,\u00180\"\u0000ȆGFo-{h\u007f\u00173xl";
      k[62] = "|A\nSlegQ\fQ\u000f:zO?Fk&q3[^59z\t\u0006Ojk\u001c";
      k[63] = "\u0002R\u0004\u000felR\u001c\u000bdĢ\u0003\t\u001a\u001e\u0016k>RLY\u000f";
      k[64] = "~b\fk\bz f\f\u007f5|.yTjYNz5\u000b<\u0004\u0019\u007fn]0Qu\"bP15w>|\u0005=[% |N\r";
      k[65] = "#y!\u0011;s~u,\u0010_q~\u007f,@\b&$/p,b%g*$C/bvm";
      k[66] = "rne\u001eC^\" juɺ1ss9L_P*nkI";
      k[67] = "\u001a8\u0010Z\u0019EJv\u001f1ǫ*\u0018w\u0016@\u0011F^9\u0013\b";
      k[68] = "k\u0010&D\u0001B0Fa]nξ[\u0018>R\u0015\u000ecIb\u0007\u0002";
      k[69] = "\u001boPKTk@9\u0017R;Ǝ+gH]@'\u00136\u0014\bW";
      k[70] = "ln{)\u0000>78<0oЃ\\7=d\u0006gd4a>\u000e\u0003alyc\u0003l,+h$o>f.97\u0000s!?~[";
      k[71] = "S\u0019\u000e%g\u000f\u0004\u0003\u0012mW\u0004\u0017\u0013\tp1\u00136\b\u0016p\u0012\u000e\u000e\r\u0012fWU\u0007UJ`6\f\u001a\u0007O\u001d";
      k[72] = "C\u001d>cH7R\b-,/&H<.~N3I\u001dG/\u0015\"\u0017\n(bR3Pfz(WbC\t7oF%/";
      k[73] = "0\u001c\f3u=`R\u0003XХR1\u001dV:rhl\f\th";
      k[74] = "yY\f(#\u0016'I\u0002i@\"\u0018NE.~\u0006|@\foz\u007fv\u001b\u0005k9\u001bxRDo@";
      k[75] = "fGN/\u0004\u001f8CN;9\u00196\\\u0016.U+a\u001bMp\t|f\u001a\u000eqU\u0013+]\u001f69";
      k[76] = "R,\u0005S\u000fz\tzBJ`Ěby\u0012G\u0001|\u001fjG\u0011\u001b";
      k[77] = "\u001b2D\b\"0E6D\u001c\u001f6K)\u001c\ts\u0004\u001dk@S#S\u001fj\u001a\u001fv?Y$\u001fW\u001f";
      k[78] = "@<\u001b\u001cli\u001bj\\\u0005\u0003ʽp4\u0003\nx%He__o";
      k[79] = "W&jkrq\fp-r\u001d\u0087g|p~#-\u0007fbaqL";
      k[80] = "'E~@Br~E7C!o)C\u0006\u001aY}8?&@\u001ei \u0007%\u001cDaD";
      k[81] = "B\u001fK\u0001>M\u0019I\f\u0018QǸr\u0017S\u0017*\u0001JF\u000fB=";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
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

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = b(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               k[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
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
               var12 = b(1042237001772373L, 0L);
            }
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = b(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = a(var23, var10, var15, var13, var14);
            if (var26 != null) {
               k[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(1042237001772373L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = b(var27[var18], var10, var15, var13, var14);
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
               var23 = b(1042237001772373L, 0L);
            }
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 213 && var8 != 170 && var8 != 225 && var8 != 'q') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 163) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 's') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 213) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 170) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 225) {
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_391545" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
