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
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.events.internal.EventCommand;
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.ui.window.view.RichTextView;
import org.rusherhack.client.api.ui.window.view.TabbedView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.local.LocalAccess;

public final class C_4DBC7D extends ResizeableWindow {
   private final C_413B15 ǻ;
   private final C_43D6B5 Ê;
   private int ӽ;
   private final BooleanSetting Ў;
   private final List<String> ɜ;
   public static C_4DBC7D ƹ;
   private final TabbedView Α;
   public boolean µ;
   private static boolean Ɏ;
   private static final long c = C_D10D50.a(-951244681361931458L, -8094019780813770556L, MethodHandles.lookup().lookupClass()).a(263723849815539L);
   private static final String[] e;
   private static final String[] p;
   private static final Map q = new HashMap(13);
   private static final long[] r;
   private static final Integer[] s;
   private static final Map t;
   private static final Object[] u = new Object[90];
   private static final String[] D = new String[90];

   @Subscribe(
      stage = Stage.ALL
   )
   private void ǫ(EventCommand param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_4DBC7D.c J
      // 003: ldc2_w 31389718217471
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 8225346602313296351
      // 00b: lload 2
      // 00c: invokedynamic k (JJ)Z bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w 8223924496741603588
      // 01b: lload 2
      // 01c: invokedynamic o (Ljava/lang/Object;JJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: ldc2_w 8231756862556389480
      // 024: lload 2
      // 025: invokedynamic r (JJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: iload 4
      // 02c: ifne 0eb
      // 02f: if_acmpne 0c6
      // 032: goto 03f
      // 035: ldc2_w 8224685223407383335
      // 038: lload 2
      // 039: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: athrow
      // 03f: aload 1
      // 040: ldc2_w 8231231237612591125
      // 043: lload 2
      // 044: invokedynamic S (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_413B15; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: aload 0
      // 04a: ldc2_w 8224466923831572906
      // 04d: lload 2
      // 04e: invokedynamic o (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: sipush 23081
      // 056: ldc2_w 2272805546321493882
      // 059: lload 2
      // 05a: lxor
      // 05b: pop2
      // 05c: pop
      // 05d: ldc "> "
      // 05f: swap
      // 060: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 065: ldc2_w 8224843890822968166
      // 068: lload 2
      // 069: invokedynamic r (JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: ldc2_w 8225096529895969697
      // 071: lload 2
      // 072: invokedynamic o (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: ldc2_w 8224946951320148503
      // 07a: lload 2
      // 07b: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: aload 1
      // 081: ldc2_w 8224982994026704084
      // 084: lload 2
      // 085: invokedynamic S (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: aload 0
      // 08b: ldc2_w 8224466923831572906
      // 08e: lload 2
      // 08f: invokedynamic o (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: ldc2_w 8224806095329525085
      // 097: lload 2
      // 098: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: aload 1
      // 09e: dup
      // 09f: ldc2_w 8224982994026704084
      // 0a2: lload 2
      // 0a3: invokedynamic S (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: ldc2_w 8231125998855431698
      // 0ab: lload 2
      // 0ac: invokedynamic o (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: ldc2_w 8223960890670701295
      // 0b4: lload 2
      // 0b5: invokedynamic Ï (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: pop
      // 0bb: return
      // 0bc: ldc2_w 8224685223407383335
      // 0bf: lload 2
      // 0c0: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: aload 0
      // 0c7: iload 4
      // 0c9: ifne 0ef
      // 0cc: ldc2_w 8223924496741603588
      // 0cf: lload 2
      // 0d0: invokedynamic o (Ljava/lang/Object;JJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: ldc2_w 8223600929657608277
      // 0d8: lload 2
      // 0d9: invokedynamic r (JJ)Lorg/rusherhack/core/event/stage/Stage; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: goto 0eb
      // 0e1: ldc2_w 8224685223407383335
      // 0e4: lload 2
      // 0e5: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: athrow
      // 0eb: if_acmpne 137
      // 0ee: aload 0
      // 0ef: ldc2_w 8225324788252091209
      // 0f2: lload 2
      // 0f3: invokedynamic o (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: ifnull 137
      // 0fb: aload 1
      // 0fc: ldc2_w 8231231237612591125
      // 0ff: lload 2
      // 100: invokedynamic S (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_413B15; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: aload 0
      // 106: ldc2_w 8225324788252091209
      // 109: lload 2
      // 10a: invokedynamic o (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: ldc2_w 8231857685686614676
      // 112: lload 2
      // 113: invokedynamic r (JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: ldc2_w 8225096529895969697
      // 11b: lload 2
      // 11c: invokedynamic o (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: ldc2_w 8231617675479807896
      // 124: lload 2
      // 125: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: goto 137
      // 12d: ldc2_w 8224685223407383335
      // 130: lload 2
      // 131: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: athrow
      // 137: return
   }

   public C_4DBC7D() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_4DBC7D.c J
      // 003: ldc2_w 68648149763392
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: bipush 2
      // 00c: bipush 3
      // 00d: ixor
      // 00e: aload 4
      // 010: dup
      // 011: dup_x2
      // 012: bipush 2
      // 013: bipush 5
      // 014: iand
      // 015: dup
      // 016: aload 4
      // 018: dup_x1
      // 019: dup_x2
      // 01a: sipush 3939
      // 01d: ldc2_w 1530107092038135179
      // 020: lload 1
      // 021: lxor
      // 022: pop2
      // 023: pop
      // 024: ldc "Console"
      // 026: invokestatic org/rusherhack/client/impl/C_7B66BF.Ӿ (Ljava/lang/String;)Ljava/lang/String;
      // 029: ldc2_w 150.0
      // 02c: ldc2_w 100.0
      // 02f: ldc2_w 300.0
      // 032: ldc2_w 200.0
      // 035: invokespecial org/rusherhack/client/api/feature/window/ResizeableWindow.<init> (Ljava/lang/String;DDDD)V
      // 038: bipush 1
      // 039: dup
      // 03a: pop2
      // 03b: ldc2_w -5367363736274425879
      // 03e: lload 1
      // 03f: invokedynamic Ï (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: new java/util/ArrayList
      // 047: aload 4
      // 049: dup
      // 04a: pop2
      // 04b: dup
      // 04c: invokespecial java/util/ArrayList.<init> ()V
      // 04f: putfield org/rusherhack/client/impl/C_4DBC7D.ɜ Ljava/util/List;
      // 052: bipush 1
      // 053: dup
      // 054: pop2
      // 055: ldc2_w -5359773695710323376
      // 058: lload 1
      // 059: invokedynamic Ï (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: new org/rusherhack/core/setting/BooleanSetting
      // 061: aload 4
      // 063: dup
      // 064: pop2
      // 065: dup
      // 066: sipush 21539
      // 069: ldc2_w 2825891344796776141
      // 06c: lload 1
      // 06d: lxor
      // 06e: pop2
      // 06f: pop
      // 070: ldc_w "KOrClR~KoU"
      // 073: ldc2_w -5360704299996761746
      // 076: lload 1
      // 077: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: bipush 3
      // 07d: bipush 1
      // 07e: ishr
      // 07f: dup
      // 080: dup
      // 081: pop2
      // 082: ldc2_w -5367196484927003498
      // 085: lload 1
      // 086: invokedynamic k (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 08e: putfield org/rusherhack/client/impl/C_4DBC7D.Ў Lorg/rusherhack/core/setting/BooleanSetting;
      // 091: bipush 1
      // 092: dup
      // 093: pop2
      // 094: anewarray 282
      // 097: bipush 1
      // 098: dup
      // 099: pop2
      // 09a: dup
      // 09b: bipush 5
      // 09c: bipush 3
      // 09d: ishr
      // 09e: bipush 1
      // 09f: dup
      // 0a0: pop2
      // 0a1: aload 4
      // 0a3: ldc2_w -5367553681073577581
      // 0a6: lload 1
      // 0a7: invokedynamic S (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: aastore
      // 0ad: ldc2_w -5366926265531231068
      // 0b0: lload 1
      // 0b1: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: ldc2_w -5361130990971621792
      // 0b9: lload 1
      // 0ba: invokedynamic k (JJ)Z bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: new org/rusherhack/client/impl/C_413B15
      // 0c2: aload 4
      // 0c4: dup
      // 0c5: pop2
      // 0c6: dup
      // 0c7: aload 4
      // 0c9: dup_x2
      // 0ca: sipush 23832
      // 0cd: ldc2_w 6197804372566900727
      // 0d0: lload 1
      // 0d1: lxor
      // 0d2: pop2
      // 0d3: pop
      // 0d4: ldc_w "<enc:703f29b0>"
      // 0d7: ldc2_w -5359937423290877605
      // 0da: lload 1
      // 0db: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: aload 4
      // 0e2: invokespecial org/rusherhack/client/impl/C_413B15.<init> (Lorg/rusherhack/client/impl/C_4DBC7D;Ljava/lang/String;Lorg/rusherhack/client/api/feature/window/Window;)V
      // 0e5: putfield org/rusherhack/client/impl/C_4DBC7D.ǻ Lorg/rusherhack/client/impl/C_413B15;
      // 0e8: istore 3
      // 0e9: ldc2_w -5359891361505229919
      // 0ec: lload 1
      // 0ed: invokedynamic r (JJ)Lorg/rusherhack/client/impl/C_4DBC7D; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: iload 3
      // 0f3: ifne 1a1
      // 0f6: ifnull 14c
      // 0f9: goto 106
      // 0fc: ldc2_w -5360179377444473704
      // 0ff: lload 1
      // 100: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: athrow
      // 106: aload 4
      // 108: ldc2_w -5367138673724055638
      // 10b: lload 1
      // 10c: invokedynamic S (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_413B15; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: ldc2_w -5367993846782921745
      // 114: lload 1
      // 115: invokedynamic o (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: ldc2_w -5359891361505229919
      // 11d: lload 1
      // 11e: invokedynamic r (JJ)Lorg/rusherhack/client/impl/C_4DBC7D; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: ldc2_w -5367138673724055638
      // 126: lload 1
      // 127: invokedynamic S (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_413B15; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: ldc2_w -5367993846782921745
      // 12f: lload 1
      // 130: invokedynamic o (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: ldc2_w -5366999342341955798
      // 138: lload 1
      // 139: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: pop
      // 13f: goto 14c
      // 142: ldc2_w -5360179377444473704
      // 145: lload 1
      // 146: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: athrow
      // 14c: aload 4
      // 14e: ldc2_w -5359891361505229919
      // 151: lload 1
      // 152: invokedynamic î (Lorg/rusherhack/client/impl/C_4DBC7D;JJ)V bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: aload 4
      // 159: new org/rusherhack/client/api/render/graphic/VectorGraphic
      // 15c: dup
      // 15d: sipush 27373
      // 160: ldc2_w 4264768109450610695
      // 163: lload 1
      // 164: lxor
      // 165: pop2
      // 166: pop
      // 167: ldc_w "<enc:2959dfb7>"
      // 16a: ldc2_w -5360704299996761746
      // 16d: lload 1
      // 16e: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: sipush 7800
      // 176: ldc2_w 7008288671158521071
      // 179: lload 1
      // 17a: lxor
      // 17b: invokedynamic i (IJ)I bsm=org/rusherhack/client/impl/C_4DBC7D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: bipush 1
      // 181: dup
      // 182: pop2
      // 183: sipush 19933
      // 186: ldc2_w 1898378121261293387
      // 189: lload 1
      // 18a: lxor
      // 18b: invokedynamic i (IJ)I bsm=org/rusherhack/client/impl/C_4DBC7D.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: bipush 1
      // 191: dup
      // 192: pop2
      // 193: invokespecial org/rusherhack/client/api/render/graphic/VectorGraphic.<init> (Ljava/lang/String;II)V
      // 196: ldc2_w -5368271241486262035
      // 199: lload 1
      // 19a: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: aload 4
      // 1a1: goto 1e4
      // 1a4: astore 0
      // 1a5: ldc2_w -5360070607432374109
      // 1a8: lload 1
      // 1a9: invokedynamic r (JJ)Lorg/rusherhack/core/logging/Logger; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: sipush 32243
      // 1b1: ldc2_w 6186060246106824474
      // 1b4: lload 1
      // 1b5: lxor
      // 1b6: pop2
      // 1b7: pop
      // 1b8: ldc_w "<enc:18084396>"
      // 1bb: ldc2_w -5359937423290877605
      // 1be: lload 1
      // 1bf: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: bipush 3
      // 1c5: bipush 5
      // 1c6: iand
      // 1c7: dup
      // 1c8: dup
      // 1c9: pop2
      // 1ca: anewarray 351
      // 1cd: bipush 1
      // 1ce: dup
      // 1cf: pop2
      // 1d0: dup
      // 1d1: bipush 3
      // 1d2: bipush 4
      // 1d3: iand
      // 1d4: bipush 1
      // 1d5: dup
      // 1d6: pop2
      // 1d7: aload 0
      // 1d8: aastore
      // 1d9: ldc2_w -5360635265082796217
      // 1dc: lload 1
      // 1dd: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e2: aload 4
      // 1e4: ldc2_w 100.0
      // 1e7: ldc2_w -5367061348869454456
      // 1ea: lload 1
      // 1eb: invokedynamic o (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: aload 4
      // 1f2: ldc2_w 100.0
      // 1f5: ldc2_w -5367477804571165124
      // 1f8: lload 1
      // 1f9: invokedynamic o (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: new org/rusherhack/client/api/ui/window/content/ComboContent
      // 201: dup
      // 202: aload 4
      // 204: dup_x2
      // 205: invokespecial org/rusherhack/client/api/ui/window/content/ComboContent.<init> (Lorg/rusherhack/client/api/feature/window/Window;)V
      // 208: astore 0
      // 209: new org/rusherhack/client/impl/C_43D6B5
      // 20c: aload 4
      // 20e: dup
      // 20f: pop2
      // 210: dup
      // 211: aload 4
      // 213: dup
      // 214: sipush 9784
      // 217: ldc2_w 6460702555743585491
      // 21a: lload 1
      // 21b: lxor
      // 21c: pop2
      // 21d: pop
      // 21e: ldc_w "epKrGqB?oqVjR"
      // 221: ldc2_w -5360704299996761746
      // 224: lload 1
      // 225: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22a: ldc2_w 100.0
      // 22d: invokespecial org/rusherhack/client/impl/C_43D6B5.<init> (Lorg/rusherhack/client/impl/C_4DBC7D;Lorg/rusherhack/client/api/feature/window/Window;Ljava/lang/String;D)V
      // 230: putfield org/rusherhack/client/impl/C_4DBC7D.Ê Lorg/rusherhack/client/impl/C_43D6B5;
      // 233: new org/rusherhack/client/api/ui/window/content/component/ButtonComponent
      // 236: dup
      // 237: sipush 27444
      // 23a: ldc2_w 8406645094507071961
      // 23d: lload 1
      // 23e: lxor
      // 23f: pop2
      // 240: pop
      // 241: ldc_w "<enc:45ca96f3>"
      // 244: ldc2_w -5359937423290877605
      // 247: lload 1
      // 248: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24d: aload 4
      // 24f: dup_x1
      // 250: invokedynamic run (Lorg/rusherhack/client/impl/C_4DBC7D;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/C_4DBC7D.lambda$new$0 ()V, ()V ]
      // 255: invokespecial org/rusherhack/client/api/ui/window/content/component/ButtonComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/lang/String;Ljava/lang/Runnable;)V
      // 258: astore 5
      // 25a: aload 4
      // 25c: ldc2_w -5368031504304106246
      // 25f: lload 1
      // 260: invokedynamic S (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_43D6B5; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: aload 5
      // 267: invokedynamic accept (Lorg/rusherhack/client/api/ui/window/content/component/ButtonComponent;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, org/rusherhack/client/impl/C_4DBC7D.lambda$new$1 (Lorg/rusherhack/client/api/ui/window/content/component/ButtonComponent;Ljava/lang/String;)V, (Ljava/lang/String;)V ]
      // 26c: ldc2_w -5368210036036371256
      // 26f: lload 1
      // 270: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 275: aload 5
      // 277: aload 0
      // 278: dup_x1
      // 279: aload 4
      // 27b: ldc2_w -5368031504304106246
      // 27e: lload 1
      // 27f: invokedynamic S (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_43D6B5; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 284: ldc2_w -5360780630919560346
      // 287: lload 1
      // 288: invokedynamic r (JJ)Lorg/rusherhack/client/api/ui/window/content/ComboContent$AnchorSide; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28d: ldc2_w -5359307517577992395
      // 290: lload 1
      // 291: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 296: ldc2_w -5360050839977611550
      // 299: lload 1
      // 29a: invokedynamic r (JJ)Lorg/rusherhack/client/api/ui/window/content/ComboContent$AnchorSide; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29f: ldc2_w -5359307517577992395
      // 2a2: lload 1
      // 2a3: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a8: new org/rusherhack/client/api/ui/window/view/TabbedView
      // 2ab: aload 4
      // 2ad: dup
      // 2ae: pop2
      // 2af: dup
      // 2b0: aload 4
      // 2b2: dup_x2
      // 2b3: aload 4
      // 2b5: ldc2_w -5367138673724055638
      // 2b8: lload 1
      // 2b9: invokedynamic S (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_413B15; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2be: aload 0
      // 2bf: ldc2_w -5359400168393239806
      // 2c2: lload 1
      // 2c3: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c8: invokespecial org/rusherhack/client/api/ui/window/view/TabbedView.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/util/List;)V
      // 2cb: putfield org/rusherhack/client/impl/C_4DBC7D.Α Lorg/rusherhack/client/api/ui/window/view/TabbedView;
      // 2ce: ldc2_w -5367420337197944573
      // 2d1: lload 1
      // 2d2: invokedynamic r (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d7: aload 4
      // 2d9: ldc2_w -5366831832539788642
      // 2dc: lload 1
      // 2dd: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_4DBC7D.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e2: return
   }

   @Override
   public void onKeybindEvent() {
      long var1 = c ^ 94019813845507L;
      super.onKeybindEvent();
      long var10001 = 6540211977721412537L;
      int var3 = 3 >> 1;
      int var10003 = 3 >> 1;
      long var10002 = 6539986562067326664L;
      this.Ê.setFocused((boolean)var3);
   }

   public RichTextView ǝ() {
      long var1 = c ^ 87403017098496L;
      long var10001 = 2721413055986995178L;
      return this.ǻ;
   }

   @Override
   public void setFocused(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_4DBC7D.c J
      // 03: ldc2_w 115058831881082
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 262115939713407066
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_4DBC7D.ę ()Z
      // 11: istore 4
      // 13: aload 0
      // 14: iload 1
      // 15: istore 0
      // 16: astore 1
      // 17: aload 1
      // 18: iload 4
      // 1a: ifne 46
      // 1d: iload 0
      // 1e: dup_x1
      // 1f: invokespecial org/rusherhack/client/api/feature/window/ResizeableWindow.setFocused (Z)V
      // 22: ifeq 5e
      // 25: goto 35
      // 28: ldc2_w 263046660112089762
      // 2b: lload 2
      // 2c: pop2
      // 2d: pop2
      // 2e: checkcast java/lang/Exception
      // 31: invokestatic org/rusherhack/client/impl/C_4DBC7D.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 34: athrow
      // 35: aload 1
      // 36: goto 46
      // 39: ldc2_w 263046660112089762
      // 3c: lload 2
      // 3d: pop2
      // 3e: pop2
      // 3f: checkcast java/lang/Exception
      // 42: invokestatic org/rusherhack/client/impl/C_4DBC7D.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 45: athrow
      // 46: ldc2_w 268734952365925056
      // 49: lload 2
      // 4a: pop2
      // 4b: pop2
      // 4c: getfield org/rusherhack/client/impl/C_4DBC7D.Ê Lorg/rusherhack/client/impl/C_43D6B5;
      // 4f: bipush 4
      // 50: bipush 5
      // 51: ixor
      // 52: dup
      // 53: dup
      // 54: pop2
      // 55: ldc2_w 268964764322873265
      // 58: lload 2
      // 59: pop2
      // 5a: pop2
      // 5b: invokevirtual org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.setFocused (Z)V
      // 5e: return
   }

   @Override
   public WindowView getRootView() {
      long var1 = c ^ 138594314568105L;
      long var10001 = 3561444279782034097L;
      return this.Α;
   }

   public static void ǯ(boolean var0) {
      Ɏ = var0;
   }

   public static boolean Σ() {
      return Ɏ;
   }

   public static boolean ę() {
      boolean var0 = Σ();

      try {
         return !var0;
      } catch (class_151 var1) {
         throw a(var1);
      }
   }

   static {
      long var20 = c ^ 89936210143924L;
      j();
      long var10001 = -2708883537787958152L;
      ǯ(true);
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var20 << var12 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[8];
      int var16 = 0;
      String var15 = "sÝ\u000eow~Ùtf\u0099*ªð/\tF\u0010ù\u0001\tXÒm\u008e\u0012Úp¯_ï\u0086Ðu\u0010\u0099¾Î\u001fðT,\u0094\u0005\u000e¶?¦\u009f\u0001H\u0018\u0083ð»ö½B\u00970¾µ\u0081=\u0097o×\u0090åí&IwG3å@áA'Áèwþb1\u000f:Õ\u0093\u009a\u008e6\u0018ä²êD\u009b8rxÖ\u0087¾v¤ò»\f~.pªwr¸\u0091±\u0006×\u0003!\bW\u0099\u0094\u008e\u001a\u009ai·\u0098WS©\rÜön,\u0010Ky¿\u0084eãÿÝa \u008d\u0093³\u0003\u009d\u0086";
      int var17 = "sÝ\u000eow~Ùtf\u0099*ªð/\tF\u0010ù\u0001\tXÒm\u008e\u0012Úp¯_ï\u0086Ðu\u0010\u0099¾Î\u001fðT,\u0094\u0005\u000e¶?¦\u009f\u0001H\u0018\u0083ð»ö½B\u00970¾µ\u0081=\u0097o×\u0090åí&IwG3å@áA'Áèwþb1\u000f:Õ\u0093\u009a\u008e6\u0018ä²êD\u009b8rxÖ\u0087¾v¤ò»\f~.pªwr¸\u0091±\u0006×\u0003!\bW\u0099\u0094\u008e\u001a\u009ai·\u0098WS©\rÜön,\u0010Ky¿\u0084eãÿÝa \u008d\u0093³\u0003\u009d\u0086"
         .length();
      char var14 = 16;
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var15.substring(++var23, var23 + var14);
         byte var27 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var24.getBytes("ISO-8859-1"));
            String var34 = f(var19).intern();
            switch (var27) {
               case 0:
                  var18[var16++] = var34;
                  if ((var23 += var14) >= var17) {
                     e = var18;
                     p = new String[8];
                     t = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "\u0086Ô0\u009c9½\u0095Ò:\u0089#ËâÿÀ\u009a";
                     int var5 = "\u0086Ô0\u009c9½\u0095Ò:\u0089#ËâÿÀ\u009a".length();
                     byte var2 = 0;

                     do {
                        byte var31 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var31, var2).getBytes("ISO-8859-1");
                        int var32 = var3++;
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
                        byte var39 = -1;
                        var6[var32] = var10004;
                     } while (var2 < var5);

                     r = var6;
                     s = new Integer[2];
                     return;
                  }

                  var14 = var15.charAt(var23);
                  break;
               default:
                  var18[var16++] = var34;
                  if ((var23 += var14) < var17) {
                     var14 = var15.charAt(var23);
                     continue label45;
                  }

                  var15 = "\u00adÎ¸M¯óëáìqÐ¯ùì=\b6P Ys\u0091B7\u0004»ÌÁcè\u000e¢H@\\EQ\u0017KÕ\u0092õ\u000b\u008e~þSí2ÖùaW}aB½süÙ§\u001a\u00adÎZ\u008fÓu£\u0085R \u0012¨\u0096[Å\u009e-NauN\u0091Df\u0089·\bòýá]]ÖA\u008cí2\u0097\u0010SÚç{";
                  var17 = "\u00adÎ¸M¯óëáìqÐ¯ùì=\b6P Ys\u0091B7\u0004»ÌÁcè\u000e¢H@\\EQ\u0017KÕ\u0092õ\u000b\u008e~þSí2ÖùaW}aB½süÙ§\u001a\u00adÎZ\u008fÓu£\u0085R \u0012¨\u0096[Å\u009e-NauN\u0091Df\u0089·\bòýá]]ÖA\u008cí2\u0097\u0010SÚç{"
                     .length();
                  var14 = ' ';
                  var23 = -1;
            }

            var24 = var15.substring(++var23, var23 + var14);
            var27 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   private static String f(byte[] var0) {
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

   private static String d(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 5986;
      if (p[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])q.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               q.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_4DBC7D", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = e[var5].getBytes("ISO-8859-1");
         p[var5] = f(((Cipher)var4[0]).doFinal(var9));
      }

      return p[var5];
   }

   private static Object d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = d(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_4DBC7D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 26393;
      if (s[var3] == null) {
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
         long var5 = r[var3];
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
         Object[] var9 = (Object[])t.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               t.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_4DBC7D", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         s[var3] = var15;
      }

      return s[var3];
   }

   private static int e(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = e(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_4DBC7D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int K(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (D[var4] != null) {
         return var4;
      } else {
         Object var5 = u[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 27;
               case 1 -> 56;
               case 2 -> 40;
               case 3 -> 29;
               case 4 -> 11;
               case 5 -> 53;
               case 6 -> 9;
               case 7 -> 20;
               case 8 -> 0;
               case 9 -> 22;
               case 10 -> 25;
               case 11 -> 23;
               case 12 -> 16;
               case 13 -> 31;
               case 14 -> 58;
               case 15 -> 59;
               case 16 -> 62;
               case 17 -> 48;
               case 18 -> 57;
               case 19 -> 32;
               case 20 -> 5;
               case 21 -> 3;
               case 22 -> 6;
               case 23 -> 33;
               case 24 -> 63;
               case 25 -> 13;
               case 26 -> 30;
               case 27 -> 50;
               case 28 -> 60;
               case 29 -> 7;
               case 30 -> 61;
               case 31 -> 4;
               case 32 -> 8;
               case 33 -> 52;
               case 34 -> 10;
               case 35 -> 19;
               case 36 -> 54;
               case 37 -> 18;
               case 38 -> 45;
               case 39 -> 51;
               case 40 -> 38;
               case 41 -> 15;
               case 42 -> 35;
               case 43 -> 55;
               case 44 -> 44;
               case 45 -> 42;
               case 46 -> 34;
               case 47 -> 41;
               case 48 -> 17;
               case 49 -> 37;
               case 50 -> 49;
               case 51 -> 43;
               case 52 -> 26;
               case 53 -> 28;
               case 54 -> 2;
               case 55 -> 46;
               case 56 -> 24;
               case 57 -> 1;
               case 58 -> 21;
               case 59 -> 39;
               case 60 -> 14;
               case 61 -> 47;
               case 62 -> 36;
               default -> 12;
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

            D[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void j() {
      u[0] = "*\u0010\fFa&6\n\u000e\u001a{2&\tE\u000b\u007f: \f\u001fFr#,L\u001e\u0001=$,\f\u000f\u0007d}&\r\u0005\u001cv=1L\b\u0007~#*\f\u000e\u0006g}\u0011\u0007\u0013\u001cU: \u000e\u000f+|>5\r\u0005\r}'";
      u[1] = boolean.class;
      D[1] = "java/lang/Boolean";
      u[2] = void.class;
      D[2] = "java/lang/Void";
      u[3] = "\u0003(\u0014k6v\u001f2\u00167,b\u000f1]&(j\t4\u0007k-n\u001c6]Ζ";
      u[4] = "\u0016#\nQBI\n9\b\rX]\u001a:C\u001c\\U\u001c?\u0019QYQ\t=Cӡ";
      u[5] = "0\u0000L5H\u0012;\u000f]z#\u00069\u0004J \u000f\u00114";
      u[6] = "\u001aJzK5Q\u0006Px\u0017/E\u0016S3\u0006+M\u0010ViK&T\u001c\u0016h\fiS\u001cVy\n0\n\u0016Ws\u0011\"J\u0001\u0016~\n*T\u001aVx\u000b3\n7Mi\u0011(J6Wp\u0015(J\u0010Vi";
      u[7] = "=\u00122K\u0001t6\u001d#\u0004|l%\u001a*M";
      u[8] = "\u007f@$\"]>cZ&~G*sYmoC\"u\\7\"Ѱ";
      u[9] = "~8u}>ab\"w!$ur!<0 }t$f}%ya&<ҫ";
      u[10] = "\t1L>*`\u0015+Nb0t\u0005(\u0005s7g\u0003mG\u007f?r\u000f-L>\u0014z\u0001$Nb";
      u[11] = "\b\f*\u001f\u001bk\u0014\u0016(C\u0001\u007f\u0004\u0015cR\u0005w\u0002\u00109\u001f\bn\u000eP(G\fp\u0013\rcX\u0007j\u0002\f#P\u00050\"\b(_\u001d]\b\u0013 P\u0007z";
      u[12] = "7b\f\u00019\u001b7b\u001b]5\u0014-)\u001bC5\u0001*XJ\u001abC";
      u[13] = "\u0016\u000fH_4<\n\u0015J\u0003.(\u001a\u0016\u0001\u0012* \u001c\u0013[_/$\t\u0011\u0001ҙ";
      u[14] = ".< -h\u001a2&\"qr\u000e\"%i`v\u0006$ 3-{\u001f(`2j4\u0018( #lmA7'\"t4; ,%f~9(+0";
      u[15] = "\u0013x\u001cNx2\rp\u0006\u0001\u001a.\nm";
      u[16] = "I#yu\u0016PB,h:w^I'l`";
      u[17] = "YS#_l!EI!\u0003v5UJj\u0012r=SO0_\u007f$_\u000f1\u00180#_O \u001eizUN*\u0005{:B\u000f\u0007\u001es6Yb+\u001fj1XU";
      u[18] = "\f\r5\u001c\u001e\u0010\u0010\u00177@\u0004\u0004\u0000\u0014|Q\u0000\f\u0006\u0011&\u001c\r\u0015\nQ'[B\u0012\n\u00116]\u001bK\u0000\u0010<F\t\u000b\u0017Q\u0005[\u0002\u0001\f\b\u0011]\u0002\u0011\u0006\u0011&";
      u[19] = "\u001f&9\u00117?\u0003<;M-+\u0013?p\\)#\u0015:*\u0011$:\u0019z+Vk=\u0019::P2d\u0013;0K $\u0004z\u001dP((\u001f\u00171Q1/\u001e z~+)\u0018;,l,.\u0015";
      u[20] = "v\u0014\u0018\u000b\u0017\u0000j\u000e\u001aW\r\u0014z\rQF\n\u0007|H\u001aS\u0000\u001bmH:S\u0000\u001bm$\nV";
      u[21] = int.class;
      D[21] = "java/lang/Integer";
      u[22] = "^zH`\u001e]B`J<\u0004IRc\u0001-\u0000ATf[`\u0005EAd\u0001\u008f";
      u[23] = "j\u000ejI{!v\u0014h\u0015a5f\u0017#\u0004e=`\u0012yIh$lRk\u0002h p\u000ehI~=k\u0018b\u0010'\u0006`\u000fd\u001dl5g\u0010h0`:a\u0013z";
      u[24] = double.class;
      D[24] = "java/lang/Double";
      u[25] = "\u0018XTX;#\u0006PN\u0017V9\u001eUGZa?\u001dW";
      u[26] = "U\f^\u0014a.I\u0016\\H{:Y\u0015\u0017Y|)_P__r/O\f\\\u0014Z\u001d_\u001fMOa>y\u0011W\\z<O\fXX\u007f>";
      u[27] = "8\u001e2m(1\u0011'.w*m\u000b3>ta|\f 81<z\u0017&4q(107)k&q\u0004i";
      u[28] = "\u0006\u001f\u001fL,T\u001a\u0005\u001d\u00106@\n\u0006V\u00011S\fC\u0014\r9F\u0000\u0003\u001fL\u0017m\u0006\n";
      u[29] = "?77p-$J\u0017<\u007f<k+\u00197t81_";
      u[30] = "f\u0005wfp\u0001m\nf)\u001c\u0002c\bdf0";
      u[31] = "/\u001b\u000b\n%\u00163\u0001\tV?\u0002#\u0002BG;\n%\u0007\u0018\n>\u000e0\u0005B\u038d";
      u[32] = "]\u0017dG@#A\rf\u001bZ7Q\u000e-\n]$WKp\fF\"[\u000bdGp9]\tf\b\\\u0005W\u0011w\u0000\\1";
      u[33] = "#{\u0012h\f\u0016?a\u00104\u0016\u0002/b[%\u0012\n)g\u0001h\u001f\u0013%'\u0000/P\u0014%g\u0011)\tM:`\u00101P4%g\u0011)\t5%l\u0002";
      u[34] = "~|a[\u0007\nbfc\u0007\u001d\u001ere(\u0016\u0019\u0016t`r[\u0014\u000fx `\u0010\u0014\u000bd|c[\u0002\u0016\u007fji\u0002[(x`b\u001a\u0002";
      u[35] = "\u0000um\u0017Mq\u001cooKWe\fl$ZSm\ni~\u0017^t\u0006)x\\Q`\nu$^Me\u001focZ\u0011M(ukIWm\f";
      u[36] = "\u000bP$B\u0010_\u0015X>\rX_\u000fR&JQDOr=MM_\fT ";
      u[37] = "\u0005ZC\u0013\nh\u0019@AO\u0010|\tC\n^\u0017o\u000f\u0006AK\u001ds\u001e\u0006WI\u0019z\u000f\u0006wI\u0019z\u000f";
      u[38] = "A3MOok\\&\u0015m.fD ";
      u[39] = "{\r]z%YdQPJpRa?U.bR\u001d]L-s_!\u0003\f..?";
      u[40] = "K[\u001f6~i\u001b\u0004N3A/[\u0000\u0004>;5L\u0007\u007f?z*\u001f\u0004\u001a3,d@jF2?=J\u0003\u00049<=&";
      u[41] = "`r\u0004q5T2?\u0014iS\u009f]1\u0017m\"\u0004'd\u0015j8k";
      u[42] = "\u000bp\u000b\u0000sY\\x\u0012BCκ1cV\b~\u0019Tu\u001c\u001d#";
      u[43] = "@`)H\u0004\u0011\u0011u \bu\u0004Hm5x\u001bFWu;\b\u0005\u000e[~X";
      u[44] = "\u001cR8$\u0005|KZ!f5ǵ&\u0019'c\\8^R80Q";
      u[45] = "\t5\u007f2!\u000f\u0002kk#[\t\u000buP3=-\u0007ei2[\u001d\u00012vof\u001cV5tRb\u0015\u0018`y; \u001e\u001b`\u0015";
      u[46] = "Vqrjg\b\u0007d{*\u0016\u000fSbJ>rf_\u007f;bvXM2;8\u0016_Upajx\u0003\\4sZ";
      u[47] = "a\u0015jnScmA<6\"amJ6-^vz~:*^zfJ,V@%zI=$^}aHWoEeiI>-Nfi%";
      u[48] = "\u0001+Y|\u001cBSfIdzԻ<;\u0017z\u0019B\u0001kH+\u001c";
      u[49] = "\u0012Q\u0016IPXEY\u000f\u000b`\u009f(\u0012\u001bN\u0002\u0012FN\u0012\n\u0010";
      u[50] = "ZzJnNe\u0011e\u0019cpt\u0007nt7\f`T\u007fLaA$\u000f\u0002\u001a>\u000ew\br\u0004v\u0002|k;\u0013y\u0019q\u0002y\u0018z\u0019\u001d";
      u[51] = ":m\u0012nFz`{X{(a7e_loq^8H\u007fJ/0dA;X\u001f:m\u0012nFz`{X{(";
      u[52] = "\u0013\u0017yzZ\b[\u0012|74\u007f-mypLH\u0005]1uI\u0005";
      u[53] = "GG(OygWKh]\u0002Q\u007fn\u0017aUZdh\u0006={sAS,Ok\u007f\u0001A";
      u[54] = "W-\u00037!\u007f\u0000%\u001au\u0011Ѓm2\bpvw\u0006n\u0001~a";
      u[55] = "5r\u0014GgD>,\u0000V\u001dB72;F{y7/\u0011Ga95)ED \u00044~BF\u001d\u0000=0\u0017KtB63\u0017'";
      u[56] = "1#)WT(%`<Ue&:d\u001d[\u00035:~*<\f6&('R]#/hV";
      u[57] = "\u0013F\tWmx\f\u001a\u0004g,s\tt\u0001\u0003*su\u0016\u0018\u0000;~IHX\u0003f\u001eLM\u0016\u000e;w\u000eF\u0015\u000eW";
      u[58] = "\r/\u000fTGzSo\f\t''J\u0012\r@[71f\u0002FEv_:\u000b\u0002WF";
      u[59] = "`-J>R\u0002\u007fqG\u000e\u0013\tz\u000fLe\u0015\u001fk-+7\u0002\u001adqEk\u000b^vA\u0012i\u0016\rj(Pb\u0015\r\u0006";
      u[60] = "\u0001X\u0004\u000by:^N\bI\u0019:\nB'^~'gY\u0005\\`=_P\u001a['A^Y\u0018\\u(\u001cR\u001b\\\u0019";
      u[61] = "8?\nOde'c\u0007\u007f%n\"\t\u0006\u0003#y8\u0018\u0002\u001b:i78\b\u007f&><k\u0000\u00153ln7kF9}7?\u0002\u00042~7S";
      u[62] = "s_,<We!\u0012<$1ΒN\u001f.%W<qMc5O";
      u[63] = "\u001e`.y\u0010)Ih7; \u0091$!x<D!J+r1^";
      u[64] = "AvLM_r\tsI\u00001\u001a~Wh=I8A|Z\r\u0001=D1";
      u[65] = "Ym\u0002qfT\u000f F*\u001b\u0003\u0004m$2a\r\u000f~\u007frk\u000b\u0005qC,+\bX\u0011";
      u[66] = "+\u001au5o0z\u000f|u\u001e9,en>`g,\u0000bh.8B\u000f?{'0'\u0003i5x^+\u001au5o0z\u000f|u\u001e";
      u[67] = "=3<\u0017?K)>*S\u0003A;/\r\feT:%:ko\u00146:xZfP>&F\u0007eD=~{\u0006eA/C\u007f\f}A;*=\u0007~AW";
      u[68] = "=2\rC&hnl\u001d@Hy`v;Q!y`\n\u0018W0fc:PR5+\r";
      u[69] = "\tsT(,P^{Mj\u001cӟ3g\n/vICyB#}";
      u[70] = "\u0000H]p\u001c\u0001ZE[\"z\u001aYIV\u001fF\u000bXKQ#\u0018K[\u00161&\u001d\u0005VKXd\u0016\u0006V'";
      u[71] = "\u0002\u0012ea8]W\u0010b{Wƛ<Bow;G\u0000\u001c/tf'\u0005\u0014argIY\u001d%`W\u0017\u0004\u0013q~)DZ\u0003r\u0010";
      u[72] = "(FZcs8z\u000bJ{\u0015ԫ\u0015\u0004Jizao^Go(";
      u[73] = "\u0012[e~\u0007\\\u0013[`l:;?rIH:\r\u0018Qc)\u0007\f\u0018Tq";
      u[74] = "b\\5\f5v|HhU\u000fҼ\f\rt\rc*0S4\u000e>J0Ac\u0006ovn\u0001`[\u000f";
      u[75] = "\u00008[3}uW0BqMƾ:xF-4?@/N4v";
      u[76] = "\u001aPjl\u001e\rI\u000ezop\u001cG\u0014Fd\b\u000eVh;r\u0017\u001fJTe2\u0014B*";
      u[77] = "(\u0013r6K8\u007f\u001bkt{ƥ\u0012P\u007f1\u0019r|\fvu\u000bB+\u000ek&\u0017+i\u0005h&{";
      u[78] = "v\u0010\n\u0014yU7J\t\u000e\u0000Q,dP\bkUJ\u0016S\u0017iZ#TX\u0014i6";
      u[79] = "0y/\u0010Upgq6Rec\n88\u0012X2ue:Y\u000e\n1s3T]ulqx\u0002e";
      u[80] = ")ba7~F&k`0\u0015E1`8'\u0015\u0014;}3=)J{~n]vK0p6:kQ!p_drV\"v6&yU\"\u001a";
      u[81] = "u-a?\u0018V$8h\u007fiQp>\u0010eRF%<ui\u0004\bzR)e\u0017Z,<ulSH\u001c";
      u[82] = "\u0001\u00077u&S\u0011\u000bwg]~8 \u0014J]X\u001e\u001e:|/H\u0012^(";
      u[83] = "\u000bY]&\u001as@F\u000e+$bVMcsTlVA_-\u0014o\u000b!\rvZaYQ\u0013>Vj:\u0018\u00041MgSZ\u000f2M\u000b";
      u[84] = "\u00167#5\f)A?:w<ȇ,$;=\f\"Bu.4L";
      u[85] = "hVWJt/xZ\u0017X\u000f2|LrwE]\u007f\tVRl-aAZY\u000f";
      u[86] = "\u0004\u001c\u0006Inb\u0005\u001c\u0003[S\u001b%46#?9\u0004\u0010W\u001e>9\u0001\u0002";
      u[87] = "x{\u000bXhH{'JXPe\u001c$B\\<X z\u0002_a8 hUW0\u0004~(V\nP";
      u[88] = "q=K\u001bD\u000f\"c[\u0018*\u001e,ya\bV\t<yo\u000ea\u0016$}A\u0013G\u0017=\u0005\u0016\tWN<=@D\u0013\u0015A";
      u[89] = "v\bg\u0005\f\u001e!\u0000~G<ŵLKj\u0002^T\"\u0017cFLd";
   }

   private static Class L(long var0, long var2) {
      Class var5 = null;
      int var4 = K(var0, var2);
      Object var6 = u[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(D[var4]);
            u[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field s(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field t(Class var0, String var1, Class var2) {
      Field var3 = s(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = t(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field M(long var0, long var2) {
      int var4 = K(var0, var2);
      Object var5 = u[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = D[var4];
         int var7 = var6.indexOf(8);
         Class var8 = L(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = L(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = s(var12, var10, var11);
            if (var13 != null) {
               u[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = t(var14[var15], var10, var11);
                  if (var13 != null) {
                     u[var4] = var13;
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
               var12 = L(1128055263979991L, 0L);
            }
         }
      }
   }

   private static Method s(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method t(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = s(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = t(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method N(long var0, long var2) {
      int var4 = K(var0, var2);
      Object var5 = u[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = D[var4];
         int var7 = var6.indexOf(8);
         Class var8 = L(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = L(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = s(var23, var10, var15, var13, var14);
            if (var26 != null) {
               u[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = L(1128055263979991L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = t(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     u[var4] = var19;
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
               var23 = L(1128055263979991L, 0L);
            }
         }
      }
   }

   private static MethodHandle j(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'S' && var8 != 207 && var8 != 'r' && var8 != 238) {
            var11 = N(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'o') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'k') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = M(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'S') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 207) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'r') {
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

   private static Object j(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = j(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite o(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("j".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_4DBC7D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
