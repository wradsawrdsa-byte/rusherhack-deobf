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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1041;
import net.minecraft.class_151;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_374F11 extends BooleanSetting_5D8C20 {
   public final BooleanSetting և;
   public final NumberSetting<Integer> Ř;
   public final NumberSetting<Float> ø;
   public long Զ;
   public final EnumSetting<Enum_5DBBDE> ϗ;
   private final List<C_418E7C> գ;
   public final NumberSetting<Float> C;
   public final NumberSetting<Float> ԅ;
   public final NumberSetting<Float> տ;
   public final NumberSetting<Float> ŧ;
   public final ColorSetting Õ;
   public final NumberSetting<Float> ï;
   public final NumberSetting<Float> λ;
   public final NumberSetting<Float> ʰ;
   private static final long a = C_D10D50.a(6663703989654516776L, 554310541954792481L, MethodHandles.lookup().lookupClass()).a(249209364466858L);
   private static final String[] h;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static final long[] k;
   private static final Integer[] l;
   private static final Map m;
   private static final Object[] t = new Object[114];
   private static final String[] u = new String[114];

   private C_942C49 ś(C_942C49 var1) {
      long var2 = a ^ 108329868290526L;
      long var10000 = -8243103095807655052L;
      long var10001 = -8245440993958083506L;
      class_1041 var5 = Globals.mc.method_22683();
      long var10003 = -8245870003919184697L;
      double var10002 = var1.Ҟ % 1000.0;
      long var10004 = -8244944979490005703L;
      C_942C49 var6 = new C_942C49(var10002, var1.ɶ % 1000.0);
      long var9 = -8242759495460912686L;
      C_942C49 var7 = var6.ʕ(1000.0);
      var10004 = -8246866973218263016L;
      double var11 = (double)var5.method_4486();
      long var10005 = -8243221479098333240L;
      C_942C49 var8 = new C_942C49(var11, (double)var5.method_4502());
      long var10 = -8244699079590464471L;
      return var7.բ(var8);
   }

   @Override
   public void Ή(int param1, int param2, RenderContext param3, IRenderer2D param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_374F11.a J
      // 003: ldc2_w 70744920089171
      // 006: lxor
      // 007: lstore 5
      // 009: aload 0
      // 00a: astore 12
      // 00c: ldc2_w 440026264920979599
      // 00f: lload 5
      // 011: invokedynamic Ì (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016: fconst_1
      // 017: aload 12
      // 019: ldc2_w 441282316913210774
      // 01c: lload 5
      // 01e: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: ldc2_w 432480467539031670
      // 026: lload 5
      // 028: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: checkcast java/lang/Float
      // 030: ldc2_w 439116305091565812
      // 033: lload 5
      // 035: invokedynamic í (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: fdiv
      // 03b: fstore 8
      // 03d: astore 7
      // 03f: bipush 5
      // 040: bipush 3
      // 041: ishr
      // 042: aload 4
      // 044: aload 3
      // 045: ldc2_w 432728640930626869
      // 048: lload 5
      // 04a: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: ldc2_w 439817120352973406
      // 052: lload 5
      // 054: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: bipush 1
      // 05a: dup
      // 05b: pop2
      // 05c: dup
      // 05d: istore 9
      // 05f: aload 12
      // 061: ldc2_w 434353084893819957
      // 064: lload 5
      // 066: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: ldc2_w 432480467539031670
      // 06e: lload 5
      // 070: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: checkcast java/lang/Integer
      // 078: ldc2_w 440188891075915489
      // 07b: lload 5
      // 07d: invokedynamic í (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: if_icmpge 411
      // 085: iload 9
      // 087: aload 7
      // 089: ifnull 451
      // 08c: goto 09a
      // 08f: ldc2_w 433431134249786678
      // 092: lload 5
      // 094: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: athrow
      // 09a: dup
      // 09b: istore 10
      // 09d: aload 12
      // 09f: ldc2_w 434353084893819957
      // 0a2: lload 5
      // 0a4: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: ldc2_w 432480467539031670
      // 0ac: lload 5
      // 0ae: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: checkcast java/lang/Integer
      // 0b6: ldc2_w 440188891075915489
      // 0b9: lload 5
      // 0bb: invokedynamic í (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: if_icmpge 253
      // 0c3: aload 12
      // 0c5: ldc2_w 433133289940524109
      // 0c8: lload 5
      // 0ca: invokedynamic g (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: iload 9
      // 0d1: ldc2_w 440840329158806158
      // 0d4: lload 5
      // 0d6: invokedynamic í (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: checkcast org/rusherhack/client/impl/C_418E7C
      // 0de: astore 11
      // 0e0: aload 12
      // 0e2: ldc2_w 433133289940524109
      // 0e5: lload 5
      // 0e7: invokedynamic g (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: iload 10
      // 0ee: ldc2_w 440840329158806158
      // 0f1: lload 5
      // 0f3: invokedynamic í (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: checkcast org/rusherhack/client/impl/C_418E7C
      // 0fb: astore 0
      // 0fc: aload 12
      // 0fe: dup
      // 0ff: aload 11
      // 101: ldc2_w 440153500496184866
      // 104: lload 5
      // 106: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_942C49; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: ldc2_w 436948607425823904
      // 10e: lload 5
      // 110: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_942C49; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: astore 13
      // 117: aload 0
      // 118: ldc2_w 440153500496184866
      // 11b: lload 5
      // 11d: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_942C49; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: ldc2_w 436948607425823904
      // 125: lload 5
      // 127: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_942C49; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: astore 14
      // 12e: aload 13
      // 130: aload 14
      // 132: ldc2_w 441336754949035683
      // 135: lload 5
      // 137: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: d2f
      // 13d: dup
      // 13e: fstore 15
      // 140: aload 12
      // 142: ldc2_w 441282316913210774
      // 145: lload 5
      // 147: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: ldc2_w 432480467539031670
      // 14f: lload 5
      // 151: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: checkcast java/lang/Float
      // 159: ldc2_w 439116305091565812
      // 15c: lload 5
      // 15e: invokedynamic í (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: aload 7
      // 165: ifnull 1b4
      // 168: fcmpl
      // 169: aload 7
      // 16b: ifnull 280
      // 16e: goto 17c
      // 171: ldc2_w 433431134249786678
      // 174: lload 5
      // 176: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: athrow
      // 17c: iflt 1a0
      // 17f: goto 18d
      // 182: ldc2_w 433431134249786678
      // 185: lload 5
      // 187: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: athrow
      // 18d: aload 7
      // 18f: ifnonnull 24b
      // 192: goto 1a0
      // 195: ldc2_w 433431134249786678
      // 198: lload 5
      // 19a: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: athrow
      // 1a0: fconst_1
      // 1a1: fload 15
      // 1a3: fload 8
      // 1a5: fmul
      // 1a6: goto 1b4
      // 1a9: ldc2_w 433431134249786678
      // 1ac: lload 5
      // 1ae: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: athrow
      // 1b4: fsub
      // 1b5: fstore 16
      // 1b7: aload 4
      // 1b9: aload 12
      // 1bb: ldc2_w 433095579006176814
      // 1be: lload 5
      // 1c0: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: ldc2_w 434402212333922543
      // 1c8: lload 5
      // 1ca: invokedynamic í (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: fload 16
      // 1d1: ldc_w 255.0
      // 1d4: fmul
      // 1d5: f2i
      // 1d6: ldc2_w 439033932412952253
      // 1d9: lload 5
      // 1db: invokedynamic Ì (Ljava/lang/Object;IJJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: ldc2_w 438620718368244519
      // 1e3: lload 5
      // 1e5: invokedynamic í (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: istore 17
      // 1ec: aload 13
      // 1ee: ldc2_w 440765875912218442
      // 1f1: lload 5
      // 1f3: invokedynamic g (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: aload 13
      // 1fa: ldc2_w 439436214292846260
      // 1fd: lload 5
      // 1ff: invokedynamic g (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: aload 14
      // 206: ldc2_w 440765875912218442
      // 209: lload 5
      // 20b: invokedynamic g (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 210: aload 14
      // 212: ldc2_w 439436214292846260
      // 215: lload 5
      // 217: invokedynamic g (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21c: aload 12
      // 21e: ldc2_w 440289887942353914
      // 221: lload 5
      // 223: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 228: ldc2_w 432480467539031670
      // 22b: lload 5
      // 22d: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: checkcast java/lang/Float
      // 235: ldc2_w 439116305091565812
      // 238: lload 5
      // 23a: invokedynamic í (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23f: iload 17
      // 241: ldc2_w 441100363400194076
      // 244: lload 5
      // 246: invokedynamic í (Ljava/lang/Object;DDDDFIJJ)V bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24b: iinc 10 1
      // 24e: iload 10
      // 250: goto 09d
      // 253: aload 12
      // 255: ldc2_w 440485514988521182
      // 258: lload 5
      // 25a: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25f: ldc2_w 432480467539031670
      // 262: lload 5
      // 264: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 269: checkcast org/rusherhack/client/impl/Enum_5DBBDE
      // 26c: ldc2_w 439727621046027187
      // 26f: lload 5
      // 271: invokedynamic æ (JJ)Lorg/rusherhack/client/impl/Enum_5DBBDE; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 276: ldc2_w 436883727258671823
      // 279: lload 5
      // 27b: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 280: aload 7
      // 282: ifnull 40e
      // 285: ifeq 409
      // 288: goto 296
      // 28b: ldc2_w 433431134249786678
      // 28e: lload 5
      // 290: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 295: athrow
      // 296: aload 12
      // 298: ldc2_w 433133289940524109
      // 29b: lload 5
      // 29d: invokedynamic g (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a2: iload 9
      // 2a4: ldc2_w 440840329158806158
      // 2a7: lload 5
      // 2a9: invokedynamic í (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ae: checkcast org/rusherhack/client/impl/C_418E7C
      // 2b1: astore 10
      // 2b3: aload 12
      // 2b5: aload 10
      // 2b7: ldc2_w 440153500496184866
      // 2ba: lload 5
      // 2bc: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_942C49; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c1: ldc2_w 436948607425823904
      // 2c4: lload 5
      // 2c6: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_942C49; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cb: astore 11
      // 2cd: new org/rusherhack/client/impl/C_942C49
      // 2d0: dup
      // 2d1: iload 1
      // 2d2: i2d
      // 2d3: iload 2
      // 2d4: i2d
      // 2d5: invokespecial org/rusherhack/client/impl/C_942C49.<init> (DD)V
      // 2d8: astore 0
      // 2d9: aload 11
      // 2db: aload 0
      // 2dc: ldc2_w 441336754949035683
      // 2df: lload 5
      // 2e1: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e6: d2f
      // 2e7: dup
      // 2e8: fstore 13
      // 2ea: aload 12
      // 2ec: ldc2_w 441282316913210774
      // 2ef: lload 5
      // 2f1: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f6: ldc2_w 432480467539031670
      // 2f9: lload 5
      // 2fb: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 300: checkcast java/lang/Float
      // 303: ldc2_w 439116305091565812
      // 306: lload 5
      // 308: invokedynamic í (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30d: ldc_w 100.0
      // 310: fadd
      // 311: aload 7
      // 313: ifnull 374
      // 316: fcmpl
      // 317: iflt 33b
      // 31a: goto 328
      // 31d: ldc2_w 433431134249786678
      // 320: lload 5
      // 322: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 327: athrow
      // 328: aload 7
      // 32a: ifnonnull 409
      // 32d: goto 33b
      // 330: ldc2_w 433431134249786678
      // 333: lload 5
      // 335: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33a: athrow
      // 33b: fconst_1
      // 33c: fload 13
      // 33e: aload 12
      // 340: ldc2_w 441282316913210774
      // 343: lload 5
      // 345: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34a: ldc2_w 432480467539031670
      // 34d: lload 5
      // 34f: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 354: checkcast java/lang/Float
      // 357: ldc2_w 439116305091565812
      // 35a: lload 5
      // 35c: invokedynamic í (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 361: ldc_w 100.0
      // 364: fadd
      // 365: fdiv
      // 366: goto 374
      // 369: ldc2_w 433431134249786678
      // 36c: lload 5
      // 36e: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 373: athrow
      // 374: fsub
      // 375: fstore 14
      // 377: aload 4
      // 379: aload 12
      // 37b: ldc2_w 433095579006176814
      // 37e: lload 5
      // 380: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 385: ldc2_w 434402212333922543
      // 388: lload 5
      // 38a: invokedynamic í (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38f: fload 14
      // 391: ldc_w 255.0
      // 394: fmul
      // 395: f2i
      // 396: ldc2_w 439033932412952253
      // 399: lload 5
      // 39b: invokedynamic Ì (Ljava/lang/Object;IJJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a0: ldc2_w 438620718368244519
      // 3a3: lload 5
      // 3a5: invokedynamic í (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3aa: istore 15
      // 3ac: aload 11
      // 3ae: ldc2_w 440765875912218442
      // 3b1: lload 5
      // 3b3: invokedynamic g (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b8: aload 11
      // 3ba: ldc2_w 439436214292846260
      // 3bd: lload 5
      // 3bf: invokedynamic g (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c4: aload 0
      // 3c5: ldc2_w 440765875912218442
      // 3c8: lload 5
      // 3ca: invokedynamic g (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cf: aload 0
      // 3d0: ldc2_w 439436214292846260
      // 3d3: lload 5
      // 3d5: invokedynamic g (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3da: aload 12
      // 3dc: ldc2_w 440289887942353914
      // 3df: lload 5
      // 3e1: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e6: ldc2_w 432480467539031670
      // 3e9: lload 5
      // 3eb: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f0: checkcast java/lang/Float
      // 3f3: ldc2_w 439116305091565812
      // 3f6: lload 5
      // 3f8: invokedynamic í (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fd: iload 15
      // 3ff: ldc2_w 441100363400194076
      // 402: lload 5
      // 404: invokedynamic í (Ljava/lang/Object;DDDDFIJJ)V bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 409: iinc 9 1
      // 40c: iload 9
      // 40e: goto 05f
      // 411: aload 12
      // 413: aload 7
      // 415: ifnull 4ff
      // 418: ldc2_w 440485514988521182
      // 41b: lload 5
      // 41d: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 422: ldc2_w 432480467539031670
      // 425: lload 5
      // 427: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42c: checkcast org/rusherhack/client/impl/Enum_5DBBDE
      // 42f: ldc2_w 439727621046027187
      // 432: lload 5
      // 434: invokedynamic æ (JJ)Lorg/rusherhack/client/impl/Enum_5DBBDE; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 439: ldc2_w 436883727258671823
      // 43c: lload 5
      // 43e: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 443: goto 451
      // 446: ldc2_w 433431134249786678
      // 449: lload 5
      // 44b: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 450: athrow
      // 451: ifeq 4fd
      // 454: aload 12
      // 456: aload 7
      // 458: ifnull 4ff
      // 45b: goto 469
      // 45e: ldc2_w 433431134249786678
      // 461: lload 5
      // 463: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 468: athrow
      // 469: ldc2_w 438692919485472734
      // 46c: lload 5
      // 46e: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 473: ldc2_w 432480467539031670
      // 476: lload 5
      // 478: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47d: checkcast java/lang/Boolean
      // 480: ldc2_w 432993317318895473
      // 483: lload 5
      // 485: invokedynamic í (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48a: ifeq 4fd
      // 48d: goto 49b
      // 490: ldc2_w 433431134249786678
      // 493: lload 5
      // 495: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49a: athrow
      // 49b: aload 4
      // 49d: iload 1
      // 49e: i2d
      // 49f: iload 2
      // 4a0: i2d
      // 4a1: aload 12
      // 4a3: ldc2_w 440526260542011579
      // 4a6: lload 5
      // 4a8: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ad: ldc2_w 432480467539031670
      // 4b0: lload 5
      // 4b2: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b7: checkcast java/lang/Float
      // 4ba: ldc2_w 439116305091565812
      // 4bd: lload 5
      // 4bf: invokedynamic í (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c4: f2d
      // 4c5: aload 12
      // 4c7: ldc2_w 433095579006176814
      // 4ca: lload 5
      // 4cc: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d1: ldc2_w 434402212333922543
      // 4d4: lload 5
      // 4d6: invokedynamic í (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4db: ldc2_w 438620718368244519
      // 4de: lload 5
      // 4e0: invokedynamic í (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e5: ldc2_w 440622014229651246
      // 4e8: lload 5
      // 4ea: invokedynamic í (Ljava/lang/Object;DDDIJJ)V bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ef: goto 4fd
      // 4f2: ldc2_w 433431134249786678
      // 4f5: lload 5
      // 4f7: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fc: athrow
      // 4fd: aload 12
      // 4ff: ldc2_w 433133289940524109
      // 502: lload 5
      // 504: invokedynamic g (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 509: ldc2_w 432929623702610051
      // 50c: lload 5
      // 50e: invokedynamic í (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 513: astore 9
      // 515: aload 9
      // 517: ldc2_w 438011812031197974
      // 51a: lload 5
      // 51c: invokedynamic í (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 521: ifeq 787
      // 524: aload 9
      // 526: ldc2_w 440003884398365601
      // 529: lload 5
      // 52b: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 530: checkcast org/rusherhack/client/impl/C_418E7C
      // 533: astore 10
      // 535: aload 12
      // 537: dup
      // 538: aload 10
      // 53a: ldc2_w 440153500496184866
      // 53d: lload 5
      // 53f: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_942C49; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 544: ldc2_w 436948607425823904
      // 547: lload 5
      // 549: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_942C49; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54e: astore 11
      // 550: ldc2_w 440526260542011579
      // 553: lload 5
      // 555: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55a: ldc2_w 432480467539031670
      // 55d: lload 5
      // 55f: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 564: checkcast java/lang/Float
      // 567: ldc2_w 439116305091565812
      // 56a: lload 5
      // 56c: invokedynamic í (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 571: fstore 0
      // 572: aload 12
      // 574: aload 7
      // 576: ifnull 795
      // 579: ldc2_w 440485514988521182
      // 57c: lload 5
      // 57e: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 583: ldc2_w 432480467539031670
      // 586: lload 5
      // 588: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58d: checkcast org/rusherhack/client/impl/Enum_5DBBDE
      // 590: ldc2_w 439518043991830021
      // 593: lload 5
      // 595: invokedynamic æ (JJ)Lorg/rusherhack/client/impl/Enum_5DBBDE; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59a: ldc2_w 436883727258671823
      // 59d: lload 5
      // 59f: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a4: aload 7
      // 5a6: ifnull 697
      // 5a9: goto 5b7
      // 5ac: ldc2_w 433431134249786678
      // 5af: lload 5
      // 5b1: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b6: athrow
      // 5b7: ifeq 674
      // 5ba: goto 5c8
      // 5bd: ldc2_w 433431134249786678
      // 5c0: lload 5
      // 5c2: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c7: athrow
      // 5c8: new org/rusherhack/client/impl/C_942C49
      // 5cb: dup
      // 5cc: iload 1
      // 5cd: i2d
      // 5ce: iload 2
      // 5cf: i2d
      // 5d0: invokespecial org/rusherhack/client/impl/C_942C49.<init> (DD)V
      // 5d3: aload 11
      // 5d5: ldc2_w 441336754949035683
      // 5d8: lload 5
      // 5da: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5df: dstore 13
      // 5e1: dconst_1
      // 5e2: dload 13
      // 5e4: ldc2_w 1000.0
      // 5e7: ddiv
      // 5e8: dsub
      // 5e9: aload 12
      // 5eb: ldc2_w 440303894712300666
      // 5ee: lload 5
      // 5f0: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f5: ldc2_w 432480467539031670
      // 5f8: lload 5
      // 5fa: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ff: checkcast java/lang/Float
      // 602: ldc2_w 439116305091565812
      // 605: lload 5
      // 607: invokedynamic í (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60c: f2d
      // 60d: ldc2_w 433313850032809073
      // 610: lload 5
      // 612: invokedynamic Ì (DDJJ)D bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 617: aload 12
      // 619: ldc2_w 434203923132391580
      // 61c: lload 5
      // 61e: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 623: ldc2_w 432480467539031670
      // 626: lload 5
      // 628: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62d: checkcast java/lang/Float
      // 630: ldc2_w 439116305091565812
      // 633: lload 5
      // 635: invokedynamic í (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63a: f2d
      // 63b: dmul
      // 63c: dstore 15
      // 63e: fload 0
      // 63f: dload 15
      // 641: aload 12
      // 643: ldc2_w 440526260542011579
      // 646: lload 5
      // 648: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64d: ldc2_w 432480467539031670
      // 650: lload 5
      // 652: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 657: checkcast java/lang/Float
      // 65a: ldc2_w 439116305091565812
      // 65d: lload 5
      // 65f: invokedynamic í (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 664: f2d
      // 665: dload 15
      // 667: ldc2_w 438186088070949866
      // 66a: lload 5
      // 66c: invokedynamic Ì (DDDJJ)D bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 671: d2f
      // 672: fmul
      // 673: fstore 0
      // 674: aload 12
      // 676: ldc2_w 438692919485472734
      // 679: lload 5
      // 67b: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 680: ldc2_w 432480467539031670
      // 683: lload 5
      // 685: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68a: checkcast java/lang/Boolean
      // 68d: ldc2_w 432993317318895473
      // 690: lload 5
      // 692: invokedynamic í (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 697: aload 7
      // 699: ifnull 72e
      // 69c: ifeq 701
      // 69f: goto 6ad
      // 6a2: ldc2_w 433431134249786678
      // 6a5: lload 5
      // 6a7: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ac: athrow
      // 6ad: aload 4
      // 6af: aload 11
      // 6b1: ldc2_w 440765875912218442
      // 6b4: lload 5
      // 6b6: invokedynamic g (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6bb: aload 11
      // 6bd: ldc2_w 439436214292846260
      // 6c0: lload 5
      // 6c2: invokedynamic g (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c7: fload 0
      // 6c8: f2d
      // 6c9: aload 12
      // 6cb: ldc2_w 433095579006176814
      // 6ce: lload 5
      // 6d0: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d5: ldc2_w 434402212333922543
      // 6d8: lload 5
      // 6da: invokedynamic í (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6df: ldc2_w 438620718368244519
      // 6e2: lload 5
      // 6e4: invokedynamic í (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e9: ldc2_w 440622014229651246
      // 6ec: lload 5
      // 6ee: invokedynamic í (Ljava/lang/Object;DDDIJJ)V bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f3: goto 701
      // 6f6: ldc2_w 433431134249786678
      // 6f9: lload 5
      // 6fb: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 700: athrow
      // 701: aload 12
      // 703: ldc2_w 440485514988521182
      // 706: lload 5
      // 708: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70d: ldc2_w 432480467539031670
      // 710: lload 5
      // 712: invokedynamic í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 717: checkcast org/rusherhack/client/impl/Enum_5DBBDE
      // 71a: ldc2_w 433238076690704954
      // 71d: lload 5
      // 71f: invokedynamic æ (JJ)Lorg/rusherhack/client/impl/Enum_5DBBDE; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 724: ldc2_w 436883727258671823
      // 727: lload 5
      // 729: invokedynamic í (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72e: aload 10
      // 730: swap
      // 731: aload 7
      // 733: ifnull 748
      // 736: ifeq 761
      // 739: goto 747
      // 73c: ldc2_w 433431134249786678
      // 73f: lload 5
      // 741: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 746: athrow
      // 747: iload 1
      // 748: iload 2
      // 749: aload 3
      // 74a: ldc2_w 438909443027584175
      // 74d: lload 5
      // 74f: invokedynamic í (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 754: ldc2_w 439756542698789932
      // 757: lload 5
      // 759: invokedynamic í (Ljava/lang/Object;IIFJJ)V bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75e: goto 515
      // 761: aload 12
      // 763: ldc2_w 439545022260180596
      // 766: lload 5
      // 768: invokedynamic g (Ljava/lang/Object;JJ)J bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76d: aload 3
      // 76e: ldc2_w 438909443027584175
      // 771: lload 5
      // 773: invokedynamic í (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 778: ldc2_w 432804510645901373
      // 77b: lload 5
      // 77d: invokedynamic í (Ljava/lang/Object;JFJJ)V bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 782: aload 7
      // 784: ifnonnull 515
      // 787: aload 4
      // 789: ldc2_w 433343216308123270
      // 78c: lload 5
      // 78e: invokedynamic í (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 793: aload 12
      // 795: ldc2_w 438296096053964726
      // 798: lload 5
      // 79a: invokedynamic Ì (JJ)J bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79f: ldc2_w 439545022260180596
      // 7a2: lload 5
      // 7a4: invokedynamic Ê (Ljava/lang/Object;JJJ)V bsm=org/rusherhack/client/impl/C_374F11.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a9: return
   }

   private void Ǟ() {
      long var1 = a ^ 30218808161999L;
      C_374F11 var6 = this;
      long var10000 = -7888315734433764333L;
      Setting[] var14 = C_0737C0.ʋ();
      long var10002 = -7881695984239343407L;
      var10002 = -7887886002606931806L;
      this.գ.clear();
      Setting[] var3 = var14;
      var10002 = -7889728315271300347L;
      Random var4 = new Random(System.nanoTime());
      int var15 = 3 ^ 3;
      boolean var32 = true;
      int var5 = var15;

      while (true) {
         var10002 = -7882571516729663319L;
         var10002 = -7882388285996997910L;
         Integer var10001 = var6.Ř.getValue();
         var10002 = -7888188498558010755L;
         if (var15 < var10001) {
            C_374F11 var16 = var6;
            long var10005 = -7890072619476098629L;
            double var10004 = (double)(var4.nextFloat() * 1000.0F);
            long var10006 = -7890072619476098629L;
            C_942C49 var37 = new C_942C49(var10004, (double)(var4.nextFloat() * 1000.0F));
            long var10003 = -7886927345096830916L;
            C_942C49 var10 = var6.ś(var37);
            long var49 = -7890072619476098629L;
            double var42 = (double)(var4.nextFloat() * 2.0F - 1.0F);
            var10005 = -7890072619476098629L;
            C_942C49 var7 = new C_942C49(var42, (double)(var4.nextFloat() * 2.0F - 1.0F));

            try {
               long var20 = -7881695984239343407L;
               List var17 = var16.գ;
               C_418E7C var21 = new C_418E7C(var6, var10);
               var10003 = -7888923447134243889L;
               C_418E7C var22 = var21.ʭ(var7);
               var10003 = -7889176043037082893L;
               var10003 = -7882388285996997910L;
               Float var38 = var6.ø.getValue();
               var10003 = -7889085128304554904L;
               float var39 = var38;
               var5++;
               double var40 = (double)var39;
               var10003 = -7887413347216915251L;
               C_418E7C var23 = var22.ҿ(var40);
               var10002 = -7887590488826513901L;
               var17.add(var23);
               var15 = var5;
               if (var3 != null) {
                  continue;
               }
               break;
            } catch (class_151 var9) {
               long var19 = -7881439545310705238L;
               throw c(var9);
            }
         }

         var15 = 0;
         boolean var36 = true;
         break;
      }

      var5 = var15;

      label38:
      while (true) {
         try {
            int var25 = c<"b">(32455, 7627621505516741619L ^ var1);
            boolean var48 = true;
            if (var15 >= var25) {
               return;
            }

            long var26 = -7881695984239343407L;
            long var27 = -7881783001060854753L;
            var18 = var6.գ.iterator();
         } catch (class_151 var8) {
            long var24 = -7881439545310705238L;
            throw c(var8);
         }

         while (true) {
            Iterator var11 = var18;

            do {
               long var28 = -7887920330582464630L;
               if (!var18.hasNext()) {
                  var15 = ++var5;
                  continue label38;
               }

               var28 = -7888215139305070787L;
               C_418E7C var13 = (C_418E7C)var11.next();
               var18 = var11;
               long var50 = -7881868600670434143L;
               var13.ķ(0L, 0.0F);
            } while (var3 == null);
         }
      }
   }

   public C_374F11() {
      long var1 = a ^ 79129824220550L;
      short var10003 = 28176;
      long var10004 = 665990856352112658L ^ var1;
      super("Particles");
      int var10005 = 28874;
      long var10006 = 5212622880816348871L ^ var1;
      var10006 = -5632659680316097568L;
      String var94 = "Mode";
      var10006 = -5632265784998355473L;
      this.ϗ = new EnumSetting<>(var94, Enum_5DBBDE.REPEL);
      short var65 = 30973;
      long var95 = 145319882684479218L ^ var1;
      long var96 = -5633262387274564014L;
      String var66 = "Circles";
      var10005 = 3 & 5;
      int var10007 = 3 & 5;
      var10006 = -5636079924648527515L;
      this.և = new BooleanSetting(var66, Boolean.valueOf((boolean)var10005));
      var10003 = 31248;
      var10004 = 8554431397709034520L ^ var1;
      var10004 = -5632659680316097568L;
      String var33 = "Particles";
      int var69 = c<"b">(30760, 8202100803306423891L ^ var1);
      boolean var146 = true;
      long var98 = -5633164133332631970L;
      Integer var70 = var69;
      var10005 = 4 ^ 5;
      var10007 = 4 ^ 5;
      var10006 = -5633164133332631970L;
      Integer var100 = var10005;
      int var148 = c<"b">(22402, 5057459711010712049L ^ var1);
      boolean var10008 = true;
      long var162 = -5633164133332631970L;
      NumberSetting var10001 = new NumberSetting<>(var33, var70, var100, var148);
      Consumer var10002 = var1x -> {
         long var2 = a ^ 101934034393522L;
         long var10001x = -153098194507156945L;
         this.Ǟ();
      };
      long var34 = -5634044508183266164L;
      this.Ř = var10001.onChange(var10002);
      short var71 = 22363;
      long var101 = 5819391306031602000L ^ var1;
      long var102 = -5633262387274564014L;
      String var72 = "Radius";
      var10006 = -5638410750316935216L;
      Float var103 = 2.0F;
      long var163 = -5638410750316935216L;
      Float var150 = 0.0F;
      long var171 = -5638410750316935216L;
      NumberSetting var15 = new NumberSetting<>(var72, var103, var150, 5.0F);
      var10004 = -5635136596657808623L;
      this.ʰ = var15.incremental(0.1);
      var10003 = 7482;
      var10004 = 1277606829939413814L ^ var1;
      var10004 = -5632659680316097568L;
      String var36 = "Velocity";
      long var104 = -5638410750316935216L;
      Float var76 = 8.0F;
      var10006 = -5638410750316935216L;
      Float var105 = 1.0F;
      long var164 = -5638410750316935216L;
      var10001 = new NumberSetting<>(var36, var76, var105, 20.0F);
      long var37 = -5635136596657808623L;
      var10001 = var10001.incremental(0.1);
      var10002 = var1x -> {
         long var2 = a ^ 109616980528486L;
         long var10001x = 7580729185906403067L;
         this.Ǟ();
      };
      long var38 = -5634044508183266164L;
      this.ø = var10001.onChange(var10002);
      short var77 = 24816;
      long var106 = 3716949984790785777L ^ var1;
      long var107 = -5633262387274564014L;
      String var78 = "Thickness";
      var10006 = -5638410750316935216L;
      Float var108 = 1.0F;
      long var165 = -5638410750316935216L;
      Float var153 = 0.0F;
      long var172 = -5638410750316935216L;
      NumberSetting var17 = new NumberSetting<>(var78, var108, var153, 3.0F);
      var10004 = -5635136596657808623L;
      this.ԅ = var17.incremental(0.1);
      short var80 = 31463;
      long var109 = 6250785503595017453L ^ var1;
      long var110 = -5632659680316097568L;
      String var81 = "MaxLineDist";
      var10006 = -5638410750316935216L;
      Float var111 = 150.0F;
      long var166 = -5638410750316935216L;
      Float var155 = 10.0F;
      long var173 = -5638410750316935216L;
      NumberSetting var18 = new NumberSetting<>(var81, var111, var155, 300.0F);
      var10004 = -5635136596657808623L;
      this.C = var18.incremental(0.1);
      var10003 = 5810;
      var10004 = 8527053962819983543L ^ var1;
      var10004 = -5633262387274564014L;
      String var40 = "RepelRadius";
      long var112 = -5638410750316935216L;
      Float var85 = 100.0F;
      var10006 = -5638410750316935216L;
      Float var113 = 10.0F;
      long var167 = -5638410750316935216L;
      var10001 = new NumberSetting<>(var40, var85, var113, 300.0F);
      long var41 = -5635136596657808623L;
      var10001 = var10001.incremental(0.1);
      BooleanSupplier var19 = () -> {
         long var1x = a ^ 9237902459967L;
         long var10001x = -2274138536906497870L;
         var10001x = -2275388182771757030L;
         Enum_5DBBDE var10000x = this.ϗ.getValue();
         var10001x = -2274489829416547242L;
         long var10002x = -2270844050270110557L;
         return var10000x.equals(Enum_5DBBDE.REPEL);
      };
      long var42 = -5634567575916755006L;
      this.ŧ = var10001.setVisibility(var19);
      short var20 = 6290;
      long var43 = 1789571254485800594L ^ var1;
      long var44 = -5632659680316097568L;
      String var21 = "RepelForce";
      var10004 = -5638410750316935216L;
      Float var45 = 2.0F;
      long var114 = -5638410750316935216L;
      Float var87 = 0.0F;
      var10006 = -5638410750316935216L;
      NumberSetting var10000 = new NumberSetting<>(var21, var45, var87, 5.0F);
      long var22 = -5635136596657808623L;
      var10001 = var10000.incremental(0.1);
      BooleanSupplier var23 = () -> {
         long var1x = a ^ 20711248071585L;
         long var10001x = 8065588201296359212L;
         var10001x = 8066554070215958404L;
         Enum_5DBBDE var10000x = this.ϗ.getValue();
         var10001x = 8066361714306958280L;
         long var10002x = 8062091970902209341L;
         return var10000x.equals(Enum_5DBBDE.REPEL);
      };
      long var46 = -5634567575916755006L;
      this.տ = var10001.setVisibility(var23);
      short var24 = 24710;
      long var47 = 5024018876299292303L ^ var1;
      long var48 = -5633262387274564014L;
      String var25 = "BubbleExpansionFactor";
      var10004 = -5638410750316935216L;
      Float var49 = 15.0F;
      long var115 = -5638410750316935216L;
      Float var89 = 0.0F;
      var10006 = -5638410750316935216L;
      var10000 = new NumberSetting<>(var25, var49, var89, 30.0F);
      long var26 = -5635136596657808623L;
      var10001 = var10000.incremental(0.1);
      BooleanSupplier var27 = () -> {
         long var1x = a ^ 36405352740373L;
         long var10001x = -3289164337820577128L;
         var10001x = -3294915315707698640L;
         Enum_5DBBDE var10000x = this.ϗ.getValue();
         var10001x = -3287880483428681149L;
         long var10002x = -3290303781598916983L;
         return var10000x.equals(Enum_5DBBDE.BUBBLE);
      };
      long var50 = -5634567575916755006L;
      this.ï = var10001.setVisibility(var27);
      short var28 = 13323;
      long var51 = 5563706948229069320L ^ var1;
      long var52 = -5632659680316097568L;
      String var29 = "BubbleDistanceExponent";
      var10004 = -5638410750316935216L;
      Float var53 = 7.0F;
      long var116 = -5638410750316935216L;
      Float var91 = 0.0F;
      var10006 = -5638410750316935216L;
      var10000 = new NumberSetting<>(var29, var53, var91, 30.0F);
      long var30 = -5635136596657808623L;
      var10001 = var10000.incremental(0.1);
      BooleanSupplier var31 = () -> {
         long var1x = a ^ 100908259924696L;
         long var10001x = 4510338177196670549L;
         var10001x = 4506802644376702717L;
         Enum_5DBBDE var10000x = this.ϗ.getValue();
         var10001x = 4508772572043269774L;
         long var10002x = 4511204942694769220L;
         return var10000x.equals(Enum_5DBBDE.BUBBLE);
      };
      long var54 = -5634567575916755006L;
      this.λ = var10001.setVisibility(var31);
      int var12 = c<"b">(27846, 2740597323066970808L ^ var1);
      short var168 = 29029;
      long var174 = 6783012291780984683L ^ var1;
      long var175 = -5633262387274564014L;
      String var169 = "Color";
      long var176 = -5638304991177622437L;
      ColorSetting var117 = new ColorSetting(var169, Color.WHITE);
      int var160 = 5 >> 3;
      var10008 = true;
      long var170 = -5632437668992219465L;
      this.Õ = var117.setAlphaAllowed((boolean)var160);
      var10004 = -5638466762699171741L;
      var10004 = System.currentTimeMillis();
      long var118 = -5634965763814112863L;
      this.Զ = var10004;
      this.գ = new ArrayList<>();
      int var55 = 1;
      Setting[] var13 = new Setting[var12];
      var55 = (boolean)1;
      var55 = 3 ^ 3;
      boolean var119 = true;
      long var120 = -5635713296580726517L;
      var13[var55] = this.ϗ;
      var55 = 3 & 5;
      int var121 = 3 & 5;
      long var122 = -5637509190744430581L;
      var13[var55] = this.և;
      boolean var123 = true;
      long var124 = -5633397903810346016L;
      var13[2] = this.Ř;
      var123 = true;
      long var126 = -5636228629041852562L;
      var13[3] = this.ʰ;
      var123 = true;
      long var128 = -5634749994226181702L;
      var13[4] = this.ø;
      var123 = true;
      long var130 = -5635904248269728721L;
      var13[5] = this.ԅ;
      var55 = c<"b">(30852, 5664486104968333052L ^ var1);
      var123 = true;
      long var132 = -5635489339937832381L;
      var13[var55] = this.C;
      var55 = c<"b">(12416, 8852556745972174588L ^ var1);
      var123 = true;
      long var134 = -5632360883386028802L;
      var13[var55] = this.ŧ;
      var55 = c<"b">(27712, 1586429635831140921L ^ var1);
      var123 = true;
      long var136 = -5638114057732774507L;
      var13[var55] = this.տ;
      var55 = c<"b">(23989, 2122779066020766666L ^ var1);
      var123 = true;
      long var138 = -5632985490016200887L;
      var13[var55] = this.ï;
      var55 = c<"b">(29485, 2949208635200245087L ^ var1);
      var123 = true;
      long var140 = -5635901236767587409L;
      var13[var55] = this.λ;
      var55 = c<"b">(5996, 9180196780600748310L ^ var1);
      var123 = true;
      long var142 = -5631842034597742085L;
      var13[var55] = this.Õ;
      g<"í">(this, var13, -5635222554886534151L, var1);
      long var14 = -5632862655466373605L;
      this.Ǟ();
   }

   static {
      d();
      long var11 = a ^ 1067822049595L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[13];
      int var18 = 0;
      String var17 = "BÙ¨c\u008d\\¥x2ø\fg\u0011Ø|\t\u001arµÛ>ØEuÉ\\)\u008aI\u0015\u009b_W\u000b×ð®\u0083GA\u0018\u0081Ó¡LõÄÒD°îa\u0081Á6Ö\u0014\u0084¹¾ÃéÙP_\u0010\u0017Òu¸ÜÚy\u0094Ç û@ÓKéá 6º!f¦J\u0018\u009e^ì\u009b\u00022wêû7ð!¾X;CNv?oycdø\u001e\u0010á\u008b\u009dÂiayçk\u0005CbE\u0089âd\u0018ç\\cBè\u001d!\u0086ÃÈ\u009c\u0010\"1&¦.\u0083e\u0083\u009a°üy\u0018³Rå_yâö\u001dB\u008f\r·³òñÛ~y\u0004\u0095\u007fÔ\u0019E\u0010#\u008eü½ö\u0088GT\u008bí\u009f{Hñ/Y \u0007ñx®Pë4\u0015\u0096Vq¯ì7ðÝ{\u0014!\u0006V\u0093\u0000ÔI°9\u001d¯\u0002\u009b\u0090 ZÇ0°\u000b,C¾E3M\u0097 \u009aKû-ük®è\u0000Û\u009aÜ\u0090\u001d(µ\"\u0001d(\u001cÁ\u0017?#e\u0095ê)\u0005\u0019\u0013Æ¯\u000eúTÿ®è^ç¶5\u0089\u0007~U!q\u009c\u009c\\U*l\u0005\u0004r0";
      int var19 = "BÙ¨c\u008d\\¥x2ø\fg\u0011Ø|\t\u001arµÛ>ØEuÉ\\)\u008aI\u0015\u009b_W\u000b×ð®\u0083GA\u0018\u0081Ó¡LõÄÒD°îa\u0081Á6Ö\u0014\u0084¹¾ÃéÙP_\u0010\u0017Òu¸ÜÚy\u0094Ç û@ÓKéá 6º!f¦J\u0018\u009e^ì\u009b\u00022wêû7ð!¾X;CNv?oycdø\u001e\u0010á\u008b\u009dÂiayçk\u0005CbE\u0089âd\u0018ç\\cBè\u001d!\u0086ÃÈ\u009c\u0010\"1&¦.\u0083e\u0083\u009a°üy\u0018³Rå_yâö\u001dB\u008f\r·³òñÛ~y\u0004\u0095\u007fÔ\u0019E\u0010#\u008eü½ö\u0088GT\u008bí\u009f{Hñ/Y \u0007ñx®Pë4\u0015\u0096Vq¯ì7ðÝ{\u0014!\u0006V\u0093\u0000ÔI°9\u001d¯\u0002\u009b\u0090 ZÇ0°\u000b,C¾E3M\u0097 \u009aKû-ük®è\u0000Û\u009aÜ\u0090\u001d(µ\"\u0001d(\u001cÁ\u0017?#e\u0095ê)\u0005\u0019\u0013Æ¯\u000eúTÿ®è^ç¶5\u0089\u0007~U!q\u009c\u009c\\U*l\u0005\u0004r0"
         .length();
      char var16 = '(';
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = c(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     h = var20;
                     i = new String[13];
                     m = new HashMap(13);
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
                     String var4 = " Â¿Áê\n\u0017\u0082Ç\u008d°7\u009eâA\u00958Ä+ Zh\u0094l+\u0005§\u001aû°ü\u008dä\u0005Õ?øØæ¹pç\u0003\u0088_½ìYì\u00ad\u0019¯\u0083I70\b\u001bm\u008cg0ìs";
                     int var5 = " Â¿Áê\n\u0017\u0082Ç\u008d°7\u009eâA\u00958Ä+ Zh\u0094l+\u0005§\u001aû°ü\u008dä\u0005Õ?øØæ¹pç\u0003\u0088_½ìYì\u00ad\u0019¯\u0083I70\b\u001bm\u008cg0ìs"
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
                                    k = var6;
                                    l = new Integer[10];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "p&\u008e-*%g\u0015l±`¹P\u0013{\f";
                                 var5 = "p&\u008e-*%g\u0015l±`¹P\u0013{\f".length();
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

                  var17 = "Ôl\u0017orç¯ÄÁ¿ÍY\u0089$\u009aÓÍXÙ\u0098PZ§Ô\u009c7-²³\\×½ >\u009bs(§ÉÖ\u0087Ë¥ÊLêúzá¿\fýðÈ\u0082\u008e\u0003í·c\u0011c\u0086\u0083Z";
                  var19 = "Ôl\u0017orç¯ÄÁ¿ÍY\u0089$\u009aÓÍXÙ\u0098PZ§Ô\u009c7-²³\\×½ >\u009bs(§ÉÖ\u0087Ë¥ÊLêúzá¿\fýðÈ\u0082\u008e\u0003í·c\u0011c\u0086\u0083Z"
                     .length();
                  var16 = ' ';
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
            var10001 = 0;
         }
      }
   }

   private static class_151 c(class_151 var0) {
      return var0;
   }

   private static String c(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 32720;
      if (i[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])j.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_374F11", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = h[var5].getBytes("ISO-8859-1");
         i[var5] = c(((Cipher)var4[0]).doFinal(var9));
      }

      return i[var5];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_374F11" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20386;
      if (l[var3] == null) {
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
         long var5 = k[var3];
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
         Object[] var9 = (Object[])m.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               m.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_374F11", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         l[var3] = var15;
      }

      return l[var3];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = c(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_374F11" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (u[var4] != null) {
         return var4;
      } else {
         Object var5 = t[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 24;
               case 1 -> 62;
               case 2 -> 58;
               case 3 -> 52;
               case 4 -> 28;
               case 5 -> 34;
               case 6 -> 53;
               case 7 -> 59;
               case 8 -> 7;
               case 9 -> 38;
               case 10 -> 6;
               case 11 -> 36;
               case 12 -> 35;
               case 13 -> 11;
               case 14 -> 23;
               case 15 -> 2;
               case 16 -> 56;
               case 17 -> 15;
               case 18 -> 40;
               case 19 -> 43;
               case 20 -> 31;
               case 21 -> 9;
               case 22 -> 61;
               case 23 -> 47;
               case 24 -> 60;
               case 25 -> 12;
               case 26 -> 14;
               case 27 -> 17;
               case 28 -> 18;
               case 29 -> 54;
               case 30 -> 44;
               case 31 -> 37;
               case 32 -> 33;
               case 33 -> 8;
               case 34 -> 51;
               case 35 -> 5;
               case 36 -> 42;
               case 37 -> 10;
               case 38 -> 30;
               case 39 -> 55;
               case 40 -> 63;
               case 41 -> 27;
               case 42 -> 4;
               case 43 -> 57;
               case 44 -> 45;
               case 45 -> 41;
               case 46 -> 20;
               case 47 -> 19;
               case 48 -> 21;
               case 49 -> 48;
               case 50 -> 46;
               case 51 -> 16;
               case 52 -> 39;
               case 53 -> 25;
               case 54 -> 13;
               case 55 -> 26;
               case 56 -> 0;
               case 57 -> 50;
               case 58 -> 29;
               case 59 -> 1;
               case 60 -> 32;
               case 61 -> 49;
               case 62 -> 3;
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

            u[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void d() {
      t[0] = "\u000f|bU5\u0016\u0013f`\t/\u0002\u0003e+\u0018+\n\u0005`qU.\u000e\u0010b+±";
      t[1] = void.class;
      u[1] = "java/lang/Void";
      t[2] = " 0~A\u001c0<*|\u001d\u0006$,)7\f\u00017*lj\n\u001a1&,~A++:/J\n\u001a1&,~";
      t[3] = "H\u0015x\u001d\u0019\nT\u000fzA\u0003\u001eD\f1P\u0007\u0016B\tk\u001d\u0002\u0012W\u000b1В";
      t[4] = "\u000e\u0011Lo 7\u0012\u000bN3:#\u0002\b\u0005\"=0\u0004MX$&6\b\rLo\u0001'\u0015\u0017B/5";
      t[5] = "\b9$\u0006Pt\u000365I1z\b=1\u0013";
      t[6] = boolean.class;
      u[6] = "java/lang/Boolean";
      t[7] = "*\u0005MFF(6\u001fO\u001a\\<&\u001c\u0004\u000bX4 \u0019^F]05\u001b\u0004Ԍ";
      t[8] = double.class;
      u[8] = "java/lang/Double";
      t[9] = "=\u0001\u0005E\u001ds=\u0001\u0012\u0019\u0011|'J\u0012\u0007\u0011i ;@[D+";
      t[10] = int.class;
      u[10] = "java/lang/Integer";
      t[11] = "\u0012z?22f\u0012z(n>i\b1(p>|\u000f@x-o";
      t[12] = "j/4\u0015\u007f<v56Ie(f6}Xa `3'\u0015l9ls\u0014Wb+d1 ";
      t[13] = "d%]L_Zx?_\u0010ENh<\u0014\u0001B]nyI\u0007Y[b9]LcZf5_\u0010~J\u007f#S\fJ";
      t[14] = "S%$8\u001dfX*5wzdM!5<A";
      t[15] = long.class;
      u[15] = "java/lang/Long";
      t[16] = "6I\"#\u0016\u007f*S \u007f\fk:Pkn\bc<U1#\u0005z0\u00150y\rf*\u0015\fy\u0001g\fO,a\u0017";
      t[17] = "w\u0015\\tEi|\u001aM;8qo\u001dDr";
      t[18] = "q\u007f\u00168t'me\u0014dn3}f_uj;{c\u00058g\"w#\u0002sr&wc\u00168E=rb\u0003Ec&jd\u001fq";
      t[19] = "47KR-\u0016*?Q\u001de\u001605IZl\rp\u0015R]p\u001633O";
      t[20] = "\u000bV\u00074j\u0018\u0017L\u0005hp\f\u0007ONyt\u0004\u0001J\u00144y\u001d\r\n\u0015s6\u001a\rJ\u0004uoC3M\u000e~w\u001a2M\u0005mP\f\n@\f\u007fj/\u0005W\u0005";
      t[21] = "/L~YZ9$Co\u001629*L|";
      t[22] = float.class;
      u[22] = "java/lang/Float";
      t[23] = "ci5&Zxhf$i'mz|&*";
      t[24] = "X3\u0015>D\u0003E&M\u001c\u0005\u000e] ";
      t[25] = ",0\"\u000b2\u0006'?3D^\u0005)=1\u000br";
      t[26] = "E\u0002\u000b\u00130#Y\u0018\tO*7I\u001bB^-$O^\u001fX6\"C\u001e\u000b\u0013\u00009E\u001c\t\\,\u0005O\u0004\u0018T,1";
      t[27] = "U&Rs\u000e{I<P/\u0014oY?\u001b>\u0010g_:As\u0015cJ8\u001bЙ";
      t[28] = ">\u0002\u0016v-|\u0017;\nl/ \r/\u001aod1\n<\u001c*97\u0011:\u0010j-|6+\rp#<\u0002u";
      t[29] = "\u000eKJ\u0015\u0010z\u0010CPZXz\nIH\u001dQaJhS\u001bRj\u0005Do\u0001N\u007f\bCY\u0006";
      t[30] = "e^*~[\u001dyD(\"A\tiGc3E\u0001oB9~@\u0005z@cχ";
      t[31] = "B~\u0007\u0018\u0019V^d\u0005D\u0003BNgNU\u0007JHb\u0014\u0018\nSD\"\u0012S\u0005GH~Nd\u000eMIi\u0012u\u0004MYi\u0018B";
      t[32] = "\u0011,]3\u0019p\u0011,Jo\u0015\u007f\u000bgJq\u0015j\f\u0016\u001a.F";
      t[33] = "aC%/\u007f=}Y'se)mZlba!k_6/l8g\u001f0dc,kClH_-`U'sh:<u";
      t[34] = "\u000eM@\u007f[\u0002\u0012WB#A\u0016\u0002T\t2E\u001e\u0004QS\u007f@\u001a\u0011S\tȈ";
      t[35] = "7j\u0018\u0002*}\u001eS\u0004\u0018(!\u0004G\u0014\u001bc0\u0003T\u0012^>6\u0018R\u001e\u001e*}?C\u0003\u0004$=\u000b\u001d";
      t[36] = "\u000eE\u0016'1m\u0010M\fhVl\u0001V\u00012pj";
      t[37] = "\u0019lyU\t+\u0007dc\u001ak7\u0000y";
      t[38] = "\u001ee\u0017F+=\u0015j\u0006\tH0\u0000l";
      t[39] = "A\u001dw4!RA\u001d`h-][V`v-H\\'2/}";
      t[40] = "sw>-%>sw)q)1i<)o)$nMy6{e";
      t[41] = "\u000f\u0005|o4?\u0013\u001f~3.+\u0003\u001c5\")8\u0005Yn5/&\u0013YX.*%\u0012\"o(*9";
      t[42] = "7$Kn=\r),Q!A\u00193!Rb";
      t[43] = "\u001ckI}t\u0003H:FBðj\u0016?\u000b\"h\u0000\u001fz\u0006?";
      t[44] = "nvjz\u0013R<th\u007f*OhwPrN]h\u000baa\u0010Q<;?e\u0014C\u0005";
      t[45] = "#X\u001b\u00129Fw\t\u0014-Ċ/)\fYM%E ITP";
      t[46] = "4)(1\u000e\u007f2< !n84$2>)(]\u007f-)\u001c+>,67RF4)(1\u000e\u007f2< !n";
      t[47] = "K\u0011}IW6SWv\u001ff~!F&[\u001a8\u001c@r\\\rRJ\u0016cY\foLBdNf";
      t[48] = "{5+/7\u0004.7wwR\u0013-rLz6\u0001-\u000e./mC*bva/\u0018@";
      t[49] = "jP\u0003\u00179\u0007h@\fGX\u00039L\rJ41h\f]\u0013XY6J\u001f@;\n-TQ-";
      t[50] = "\r7:QrgYf5nž\u000e\u0007cx\u000end\u000e&u\u0013";
      t[51] = "kpG~P\u001b9rE{i\u0012mqj{\u0011\tiDG{\u000e\u0016ma##\u000e\u0011oi\u0013rV\tx\rHb\r\b9\u007f\u001a`\u000f\r\u0000";
      t[52] = "\r\u0006\u0002r,tXO\u0017tJb\u0012W\u0005r+f\u0013>\u0018n.hUU\u0007p$ch";
      t[53] = "4\u0011\to\td`@\u0006PƼ\r6\u0016\u0012k\u001ban\u001c\u000baj";
      t[54] = "Hzke[l[!-:b+%zly\u001em\u0018|8~\t\u0007N*){\b:H~.lb";
      t[55] = "yM^\u0011kwx\b\u001d\u0003\u0014Ħ\u001d\u0018\b\u0010uks\u0000\u000fQ*\u0019s\u000e\u0001\u001dx# \u0015W\u0017\u0014 t\u0015]\u001cxx~\fWm";
      t[56] = "i4\u000fstq95Sq\u000f n1Qpf,W?Q`bJ51MrkzdiUe\u000f";
      t[57] = "6mr*a6*pzv\u001d>2gi{a84\nkpy2vmy\u007ft%N";
      t[58] = "m.\u0019>\u0016k9\u007f\u0016\u0001Ԟ\u0002.'\u00079\tk2:\u000fe";
      t[59] = "jVN\u0014f~>\u0007A+Ø\u0017:EUJ<ehGWO";
      t[60] = "t\u0001\u0016\u0010ECm\u001cIW5\u0006j\u0002u\u0013E\u00034F\u001cJH\u001d4}H^HG6\u0014\u0011SVG\r@\u0005S\fEd\u0019\bM\f~";
      t[61] = "qMH&^ypT\u0003+$X\u0006ut^$8+\\\u0005`_92\u0017\b";
      t[62] = "\f1G8hfX`H\u0007`\u000fM>Z`orR/D`\u000buV=_cvjG#_\u0007";
      t[63] = "\b,|h=\u0017\u000bmjp\\\u0018\by\f35\u0011Ud`k?\b_\u0015";
      t[64] = "\u0004\"&\u0015)5Ps)*Ϲ\\\u000evdJ56\u00073iW";
      t[65] = "\u0017A>QV\tC\u00101nԸ`\u001d\u0015|\u000eJ\n\u0014Pq\u0013";
      t[66] = "XP\b5\u0006_\f\u0001\u0007\nκ6ZG\u00150\u0006I\nNIq";
      t[67] = "?J)n%|!B7lD\u007f.W5[ ~*[I{;~3Ks( (9'";
      t[68] = "\u0007-Y\u0003N}\u0004lO\u001b/s\u001b}V*Ne\npDa\u0012o\u001c-\u0012\bKb\u0002-)\\_bX/@\u0005R|X\u0014\u0014\u0011R&Z}M\u001cL&a+K\u001b]r\u0002xP\u0005\u0013\u001fX}MZ^s\u0000wTP/";
      t[69] = "jG.B.\u001e>\u0016!}˵w`\u0013l\u001d2\u001diVa\u0000";
      t[70] = "\u007fP9\u0011zUr\u001f2\u0006\u0006ҬC\u001d-\u0007?\u0001*D \u0019?";
      t[71] = "3\u0012U\u0002\u0010=c\u0013\t\u0000kx:\u0014\u0012\u0001,hSL\b\u0014\u0004bc\u001dP\f\u0013\u00063\u0012U\u0002\u0010=c\u0013\t\u0000k";
      t[72] = "dEt}}/`\u0014nj\u001d9b\u001cyZ|:fzwh`>y\u0014oo!a\u000b";
      t[73] = "q\b ,\u0000<m\u0015(p|:d\u0013A+\u001e/{\u0002\"x\u000515o}(Cjc\u0003%f\u00011\t";
      t[74] = "/\u0015<fkm&P1{\u0014fxD{kqjxShb\u0014:nR8=}ccL8\u0006%=#O~l,x.R\u0001";
      t[75] = "u\b?\u001c2mp\u0015<\u0012VȢ\u0014\u001e,\u0006'z\u007f\u001e'\t<\u0002-\u00102C'nu\u001a+IV";
      t[76] = "(U\f1i8/EZl\u0019 zPT2u\u0012-\u0016\ne\"E)LZox$+\\U?\u0019";
      t[77] = "@T98]\u0002C\u0015/ <\f\\\u00046\u001e]\u0006Kmt*AY\u001d\u0004-'_Y&P9'\u0005[O\t49\u0005`\u001b\u001d4c\u0007\tB\u0010*c<]V\u0010paU\u0004[\u000epZR\u001fA\u001d%`\u0001\u0004\u0017\u0017Ie^\u001aT\u0000*6E\u0004\u001amp3X[W\u0001(9AQ&";
      t[78] = "C'4h\u0016\u0017Nh?\u007fjԸ\u007fk g\u0001\u0004\u0010fol\u0016xB'-:Q\u0011\u001b*3:j";
      t[79] = "W,#U\rx\u0003},j%\u0011]xa\n\u0011{T=l\u0017";
      t[80] = "t{\u0012\u0003wN *\u001d<ä'~/P\\kMwj]A";
      t[81] = "\u0011H<?l8G\u001270\u0006/\u001b\u00141sX(\u001b\u000e5\u000fh>\u0018\u000345;%N\tX";
      t[82] = "\rf<;\u001fu\u0004#1&`dQ _:\u001b~V=e:\u001cn<?`!\u0003 _c<c\n\u001f\rf<;\u001fu\u0004#1&`";
      t[83] = ",$!^59-abLJ˲H$iF!+')&M6W,$!^59-abLJ";
      t[84] = "^V\fY8p_OGTBA9|7!\u000f\u000b^V\fY8p_OGT";
      t[85] = "}\u0018\u001d3\u0011\u001bpW\u0016$mȊAU\t%TO(\f\u0004;T";
      t[86] = "l4.6&`a{%!ZեPx:91s?uu2&\u000fl4.6&`a{%!Z";
      t[87] = "};A1 \u0002)jN\u000eսk/;Co1\u00057<\u00020";
      t[88] = "\r\t8\u001e\u0001\u0004\fL{\f~Օi\nb\u0018\f\u0007\nYy\u0006BjVWz\u0010\u0013\t\u0005Ld^~\u0004\u0016Rp\u000eDW\r\u0004zbG\u0003\r\u000eq\u000e\u001f\t\u0014\u0004\u0000";
      t[89] = "*\u001f\u0007S\u000fB+\u0006L^uvJ6<oOYaC\f\u0014N@*N";
      t[90] = "\u001bJLpb2\u0012\u000fAm\u001d?L;\u0011y{7Gp\u001d/{!G\u0015\f~a6*AK-}'@H\u000e `X";
      t[91] = "\u000bht52/\b)b-S'\u0000>e1S(\u00115aj87\u000f?jWj$\tju;2.\u0010`\u0004";
      t[92] = "\u001aP\u007f\u0014{z\u0001T`\u0004@˅|Ru\u00041>\u0017R~\u000b*F";
      t[93] = "BJEh?NPEH\u007f\u0007OWX]\u0005;\u0015\u0005\u0017Kic[GL!";
      t[94] = "P\u0012\n\t$YV\u0007\u0002\u0019D\u0001_\u00073\u0002 \u001dT{R\t>\u0012T\u0018\u0001\u0012 \\9";
      t[95] = "CCq`\bKB\u00062rwʺ'C9x\u001cYHNvs\u000b";
      t[96] = "\u0016}f2nHB,i\rպ!\u001c)$mrK\u0015l)p";
      t[97] = "S(}\"hgA'p5P`B1_\" |+v~7?d\u001b'&/(\u0000";
      t[98] = "X[\u00026\u000eiDF\njrkDQ\ntr9IXX\u007f\u001eaCAR\u000e";
      t[99] = "\u0016+R=k\u0013\u00031CwR\b\u0001._j>:Uo\u00040jmQ\"B4i\u0004\b/\\4RP\u001c/\u00066;\t\u00111\u0006\ro\u001d\u0011k\u0004d6\u0010\u000fk?0\"\u0010UiVi/\u000eUR";
      t[100] = "\u000b'q@6\u0000]}zO\\\u0007\fxh\u001d\u001b\u0017erj\u0017,\u0015_!qA&y\u000b'q@6\u0000]}zO\\";
      t[101] = "2\u00122\u0007)P6C(\u0010IK W\"\u0011/\\\u0001L=\u0011\fA9I9\u0007II3P9\u000e'Q4\u0011f|";
      t[102] = "q dhd+m=l4\u0018+e+\u0005l$}6-i4j?mG97`-mwhox:\t";
      t[103] = "d_G1*::[C#\u0013UKd!\r\u0013eq\u001f\fy#;u\u001b\u001e";
      t[104] = "-\u0010M\rdNs\u0014I\u001f]\u0011/\u0016-3\u0017~}\b\r\u000e0\u001d.\u0013\u0013@]";
      t[105] = "\u0007)-svT\u0006lna\tҍc(er0\u0001\nqhl0:\u0007)-svT\u0006lna\t";
      t[106] = "P\u0004<p\t_]K7guʭlI(fL\u000b\u0005\u0010%xL0P\u0004<p\t_]K7gu";
      t[107] = "Yy}\u0001rY\r(r>֞0\u0003s~Ti\\\u001b,d\\";
      t[108] = "gO1\u0011\u0003z2\u0006$\u0017e{k\r2\u0010\fg^\u0016%\u0012\u001e\u0003l\b)\u0001\t9?\u0013\u007f\u000be";
      t[109] = "\u000bw.}5x\tg!-T|Xk  8N\t*x}T&Wm2*7uLs|G";
      t[110] = "<*Tbws#;S3\u000fs=;Iuwf=?Ie~\u000f((\u0015\u007f6?v,\u0011m\u000f0%(]clc>6\u0013\u000e`u}#\u0016>>qy1/";
      t[111] = "VryWp\u001cW{<@\u0014\u0019\r\n8K,\u0018\u0016w?[zE";
      t[112] = "/5gF \u0013{dhyĐz(+|\u0012?\u0015%dw\u0005CFd?s\u0005,K+4dy";
      t[113] = "xP p|kyIk}\u0006};M8(}\u0010~\fnsl|&B,(\u0006,%H>(6}}P)L";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = t[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(u[var4]);
            t[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = h(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = t[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = u[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               t[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     t[var4] = var13;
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
               var12 = n(418088740917693L, 0L);
            }
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = h(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = t[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = u[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = g(var23, var10, var15, var13, var14);
            if (var26 != null) {
               t[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(418088740917693L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = h(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     t[var4] = var19;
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
               var23 = n(418088740917693L, 0L);
            }
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'g' && var8 != 202 && var8 != 230 && var8 != 242) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 237) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 204) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'g') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 202) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 230) {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite g(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_374F11" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
