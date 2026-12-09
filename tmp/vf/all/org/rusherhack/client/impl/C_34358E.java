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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.events.client.screen.EventScreen$Change;
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.TabbedView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.local.LocalAccess;

public final class C_34358E extends ResizeableWindow {
   private final TabbedView ј;
   private final ListView<C_DAAD1A> ò;
   private final TextComponent ѭ;
   private final List<C_DAAD1A> Î;
   private final List<C_DAAD1A> ſ;
   private final BooleanSetting ʩ;
   public static C_34358E ƈ;
   private boolean Ů;
   private final ListView<C_DAAD1A> Ö;
   private static final long c = C_D10D50.a(5800636883082221717L, 2455708567345951888L, MethodHandles.lookup().lookupClass()).a(161851613331237L);
   private static final String[] e;
   private static final String[] p;
   private static final Map q = new HashMap(13);
   private static final long[] r;
   private static final Integer[] s;
   private static final Map t;
   private static final Object[] u = new Object[118];
   private static final String[] D = new String[118];

   public void ʡ(String var1) {
      long var2 = c ^ 50228544889803L;
      long var10001 = 4445209809376558034L;
      long var10002 = 4446694367951755180L;
      this.ѭ.setText(var1);
   }

   @Override
   public WindowView getRootView() {
      long var1 = c ^ 110077269667595L;
      long var10001 = 3566426163598316917L;
      return this.ј;
   }

   public C_34358E() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_34358E.c J
      // 003: ldc2_w 40103172588075
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: ldc2_w 2037887262562177278
      // 00e: lload 1
      // 00f: invokedynamic X (JJ)Z bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014: bipush 2
      // 015: bipush 3
      // 016: ixor
      // 017: aload 4
      // 019: dup
      // 01a: dup_x2
      // 01b: bipush 3
      // 01c: bipush 5
      // 01d: iand
      // 01e: aload 4
      // 020: dup
      // 021: dup_x2
      // 022: aload 4
      // 024: sipush 22151
      // 027: ldc2_w 7028055876734156322
      // 02a: lload 1
      // 02b: lxor
      // 02c: pop2
      // 02d: pop
      // 02e: ldc "Alt Manager"
      // 030: ldc2_w 460.0
      // 033: ldc2_w 100.0
      // 036: ldc2_w 250.0
      // 039: ldc2_w 200.0
      // 03c: invokespecial org/rusherhack/client/api/feature/window/ResizeableWindow.<init> (Ljava/lang/String;DDDD)V
      // 03f: new java/util/ArrayList
      // 042: aload 4
      // 044: dup
      // 045: pop2
      // 046: dup
      // 047: invokespecial java/util/ArrayList.<init> ()V
      // 04a: ldc2_w 2041239980174488154
      // 04d: lload 1
      // 04e: invokedynamic X (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: putfield org/rusherhack/client/impl/C_34358E.ſ Ljava/util/List;
      // 056: new java/util/ArrayList
      // 059: aload 4
      // 05b: dup
      // 05c: pop2
      // 05d: dup
      // 05e: invokespecial java/util/ArrayList.<init> ()V
      // 061: ldc2_w 2041239980174488154
      // 064: lload 1
      // 065: invokedynamic X (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: putfield org/rusherhack/client/impl/C_34358E.Î Ljava/util/List;
      // 06d: bipush 1
      // 06e: dup
      // 06f: pop2
      // 070: ldc2_w 2041686292627194041
      // 073: lload 1
      // 074: invokedynamic é (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: new org/rusherhack/core/setting/BooleanSetting
      // 07c: aload 4
      // 07e: dup
      // 07f: pop2
      // 080: dup
      // 081: sipush 5559
      // 084: ldc2_w 5311521699520855326
      // 087: lload 1
      // 088: lxor
      // 089: pop2
      // 08a: pop
      // 08b: ldc "AutoReauth"
      // 08d: ldc2_w 2040912423511565336
      // 090: lload 1
      // 091: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: bipush 2
      // 097: bipush 5
      // 098: iand
      // 099: bipush 1
      // 09a: dup
      // 09b: pop2
      // 09c: ldc2_w 2042153484374463150
      // 09f: lload 1
      // 0a0: invokedynamic X (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0a8: putfield org/rusherhack/client/impl/C_34358E.ʩ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0ab: ldc2_w 2042353573376564543
      // 0ae: lload 1
      // 0af: invokedynamic a (Lorg/rusherhack/client/impl/C_34358E;JJ)V bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: bipush 1
      // 0b5: dup
      // 0b6: pop2
      // 0b7: anewarray 252
      // 0ba: bipush 1
      // 0bb: dup
      // 0bc: pop2
      // 0bd: dup
      // 0be: bipush 2
      // 0bf: bipush 5
      // 0c0: iand
      // 0c1: bipush 1
      // 0c2: dup
      // 0c3: pop2
      // 0c4: aload 4
      // 0c6: ldc2_w 2042078797462934034
      // 0c9: lload 1
      // 0ca: invokedynamic Ã (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: aastore
      // 0d0: ldc2_w 2038361269931531255
      // 0d3: lload 1
      // 0d4: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: istore 3
      // 0da: aload 4
      // 0dc: new org/rusherhack/client/api/render/graphic/VectorGraphic
      // 0df: dup
      // 0e0: sipush 21012
      // 0e3: ldc2_w 1978607914834983611
      // 0e6: lload 1
      // 0e7: lxor
      // 0e8: pop2
      // 0e9: pop
      // 0ea: ldc_w "rusherhack/graphics/windows/altmanager_window.svg"
      // 0ed: ldc2_w 2043953317274555668
      // 0f0: lload 1
      // 0f1: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: sipush 23042
      // 0f9: ldc2_w 1528837342036415921
      // 0fc: lload 1
      // 0fd: lxor
      // 0fe: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/C_34358E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: bipush 1
      // 104: dup
      // 105: pop2
      // 106: sipush 28310
      // 109: ldc2_w 361062783755477284
      // 10c: lload 1
      // 10d: lxor
      // 10e: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/C_34358E.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: bipush 1
      // 114: dup
      // 115: pop2
      // 116: invokespecial org/rusherhack/client/api/render/graphic/VectorGraphic.<init> (Ljava/lang/String;II)V
      // 119: ldc2_w 2041640158934185970
      // 11c: lload 1
      // 11d: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: aload 4
      // 124: goto 167
      // 127: astore 0
      // 128: ldc2_w 2040554654509357606
      // 12b: lload 1
      // 12c: invokedynamic ó (JJ)Lorg/rusherhack/core/logging/Logger; bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: sipush 13484
      // 134: ldc2_w 7061975601931131910
      // 137: lload 1
      // 138: lxor
      // 139: pop2
      // 13a: pop
      // 13b: ldc_w "Failed to load icon for AltManager window"
      // 13e: ldc2_w 2040912423511565336
      // 141: lload 1
      // 142: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: bipush 2
      // 148: bipush 3
      // 149: ixor
      // 14a: dup
      // 14b: dup
      // 14c: pop2
      // 14d: anewarray 300
      // 150: bipush 1
      // 151: dup
      // 152: pop2
      // 153: dup
      // 154: bipush 3
      // 155: bipush 4
      // 156: iand
      // 157: bipush 1
      // 158: dup
      // 159: pop2
      // 15a: aload 0
      // 15b: aastore
      // 15c: ldc2_w 2043619924480395572
      // 15f: lload 1
      // 160: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: aload 4
      // 167: ldc2_w 200.0
      // 16a: ldc2_w 2038100236477504423
      // 16d: lload 1
      // 16e: invokedynamic l (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: aload 4
      // 175: dup
      // 176: dup_x1
      // 177: ldc2_w 100.0
      // 17a: ldc2_w 2041302325974761225
      // 17d: lload 1
      // 17e: invokedynamic l (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: new org/rusherhack/client/impl/C_663825
      // 186: aload 4
      // 188: dup_x2
      // 189: dup
      // 18a: pop2
      // 18b: dup
      // 18c: sipush 31967
      // 18f: ldc2_w 6693528813213111411
      // 192: lload 1
      // 193: lxor
      // 194: pop2
      // 195: pop
      // 196: ldc_w "Accounts"
      // 199: ldc2_w 2043953317274555668
      // 19c: lload 1
      // 19d: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: aload 4
      // 1a4: dup_x1
      // 1a5: ldc2_w 2042975828361161873
      // 1a8: lload 1
      // 1a9: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: invokespecial org/rusherhack/client/impl/C_663825.<init> (Lorg/rusherhack/client/impl/C_34358E;Ljava/lang/String;Ljava/util/List;)V
      // 1b1: putfield org/rusherhack/client/impl/C_34358E.ò Lorg/rusherhack/client/api/ui/window/view/ListView;
      // 1b4: new org/rusherhack/client/impl/C_663825
      // 1b7: aload 4
      // 1b9: dup
      // 1ba: pop2
      // 1bb: dup
      // 1bc: sipush 20455
      // 1bf: ldc2_w 927791760997082953
      // 1c2: lload 1
      // 1c3: lxor
      // 1c4: pop2
      // 1c5: pop
      // 1c6: ldc_w "Favorites"
      // 1c9: ldc2_w 2040912423511565336
      // 1cc: lload 1
      // 1cd: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: aload 4
      // 1d4: dup_x1
      // 1d5: ldc2_w 2043074795987877811
      // 1d8: lload 1
      // 1d9: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: invokespecial org/rusherhack/client/impl/C_663825.<init> (Lorg/rusherhack/client/impl/C_34358E;Ljava/lang/String;Ljava/util/List;)V
      // 1e1: putfield org/rusherhack/client/impl/C_34358E.Ö Lorg/rusherhack/client/api/ui/window/view/ListView;
      // 1e4: new org/rusherhack/client/api/ui/window/content/component/TextComponent
      // 1e7: aload 4
      // 1e9: dup
      // 1ea: pop2
      // 1eb: dup
      // 1ec: aload 4
      // 1ee: sipush 18997
      // 1f1: ldc2_w 4940702549992891026
      // 1f4: lload 1
      // 1f5: lxor
      // 1f6: pop2
      // 1f7: pop
      // 1f8: ldc_w "Logged in as %s"
      // 1fb: ldc2_w 2043953317274555668
      // 1fe: lload 1
      // 1ff: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: bipush 5
      // 205: bipush 2
      // 206: ishr
      // 207: dup
      // 208: dup
      // 209: pop2
      // 20a: anewarray 300
      // 20d: bipush 1
      // 20e: dup
      // 20f: pop2
      // 210: dup
      // 211: bipush 3
      // 212: bipush 3
      // 213: ixor
      // 214: bipush 1
      // 215: dup
      // 216: pop2
      // 217: ldc2_w 2043235066206923546
      // 21a: lload 1
      // 21b: invokedynamic ó (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 220: ldc2_w 2040995445255515842
      // 223: lload 1
      // 224: invokedynamic l (Ljava/lang/Object;JJ)Lnet/minecraft/class_320; bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 229: ldc2_w 2043102264690002551
      // 22c: lload 1
      // 22d: invokedynamic l (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: aastore
      // 233: ldc2_w 2040751887792841603
      // 236: lload 1
      // 237: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23c: invokespecial org/rusherhack/client/api/ui/window/content/component/TextComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/lang/String;)V
      // 23f: putfield org/rusherhack/client/impl/C_34358E.ѭ Lorg/rusherhack/client/api/ui/window/content/component/TextComponent;
      // 242: new org/rusherhack/client/api/ui/window/content/component/ButtonComponent
      // 245: dup
      // 246: sipush 7519
      // 249: ldc2_w 5913372045860419067
      // 24c: lload 1
      // 24d: lxor
      // 24e: pop2
      // 24f: pop
      // 250: ldc_w "Login"
      // 253: ldc2_w 2040912423511565336
      // 256: lload 1
      // 257: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25c: aload 4
      // 25e: dup_x1
      // 25f: invokedynamic run (Lorg/rusherhack/client/impl/C_34358E;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/C_34358E.lambda$new$0 ()V, ()V ]
      // 264: invokespecial org/rusherhack/client/api/ui/window/content/component/ButtonComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/lang/String;Ljava/lang/Runnable;)V
      // 267: dup
      // 268: astore 0
      // 269: aload 4
      // 26b: invokedynamic test (Lorg/rusherhack/client/impl/C_34358E;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/C_34358E.lambda$new$1 (Lorg/rusherhack/client/api/ui/window/content/component/ButtonComponent;)Z, (Lorg/rusherhack/client/api/ui/window/content/component/ButtonComponent;)Z ]
      // 270: ldc2_w 2038430074384536222
      // 273: lload 1
      // 274: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 279: new org/rusherhack/client/api/ui/window/content/component/ButtonComponent
      // 27c: dup
      // 27d: sipush 2034
      // 280: ldc2_w 764032821248700249
      // 283: lload 1
      // 284: lxor
      // 285: pop2
      // 286: pop
      // 287: ldc_w "gxB"
      // 28a: ldc2_w 2043953317274555668
      // 28d: lload 1
      // 28e: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 293: aload 4
      // 295: dup_x1
      // 296: invokedynamic run (Lorg/rusherhack/client/impl/C_34358E;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/C_34358E.lambda$new$2 ()V, ()V ]
      // 29b: invokespecial org/rusherhack/client/api/ui/window/content/component/ButtonComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/lang/String;Ljava/lang/Runnable;)V
      // 29e: astore 7
      // 2a0: new org/rusherhack/client/api/ui/window/content/component/ButtonComponent
      // 2a3: dup
      // 2a4: sipush 5473
      // 2a7: ldc2_w 840370080024968647
      // 2aa: lload 1
      // 2ab: lxor
      // 2ac: pop2
      // 2ad: pop
      // 2ae: ldc_w "Offline Login"
      // 2b1: ldc2_w 2040912423511565336
      // 2b4: lload 1
      // 2b5: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ba: aload 4
      // 2bc: dup_x1
      // 2bd: invokedynamic run (Lorg/rusherhack/client/impl/C_34358E;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/C_34358E.lambda$new$3 ()V, ()V ]
      // 2c2: invokespecial org/rusherhack/client/api/ui/window/content/component/ButtonComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/lang/String;Ljava/lang/Runnable;)V
      // 2c5: astore 6
      // 2c7: new org/rusherhack/client/api/ui/window/content/ComboContent
      // 2ca: dup
      // 2cb: aload 4
      // 2cd: invokespecial org/rusherhack/client/api/ui/window/content/ComboContent.<init> (Lorg/rusherhack/client/api/feature/window/Window;)V
      // 2d0: astore 5
      // 2d2: aload 6
      // 2d4: aload 7
      // 2d6: aload 5
      // 2d8: dup_x2
      // 2d9: dup_x1
      // 2da: aload 0
      // 2db: ldc2_w 2040654240109616973
      // 2de: lload 1
      // 2df: invokedynamic ó (JJ)Lorg/rusherhack/client/api/ui/window/content/ComboContent$AnchorSide; bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e4: ldc2_w 2040240610480420902
      // 2e7: lload 1
      // 2e8: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ed: ldc2_w 2040654240109616973
      // 2f0: lload 1
      // 2f1: invokedynamic ó (JJ)Lorg/rusherhack/client/api/ui/window/content/ComboContent$AnchorSide; bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f6: ldc2_w 2040240610480420902
      // 2f9: lload 1
      // 2fa: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ff: ldc2_w 2040654240109616973
      // 302: lload 1
      // 303: invokedynamic ó (JJ)Lorg/rusherhack/client/api/ui/window/content/ComboContent$AnchorSide; bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 308: ldc2_w 2040240610480420902
      // 30b: lload 1
      // 30c: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 311: new org/rusherhack/client/api/ui/window/view/TabbedView
      // 314: aload 4
      // 316: dup
      // 317: pop2
      // 318: dup
      // 319: aload 4
      // 31b: dup_x2
      // 31c: aload 4
      // 31e: dup
      // 31f: ldc2_w 2043570643629024628
      // 322: lload 1
      // 323: invokedynamic Ã (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/ListView; bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 328: swap
      // 329: ldc2_w 2043790521809919640
      // 32c: lload 1
      // 32d: invokedynamic Ã (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/ListView; bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 332: aload 4
      // 334: ldc2_w 2040279145097763378
      // 337: lload 1
      // 338: invokedynamic Ã (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/content/component/TextComponent; bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33d: aload 5
      // 33f: ldc2_w 2044596088335113904
      // 342: lload 1
      // 343: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 348: invokespecial org/rusherhack/client/api/ui/window/view/TabbedView.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/util/List;)V
      // 34b: putfield org/rusherhack/client/impl/C_34358E.ј Lorg/rusherhack/client/api/ui/window/view/TabbedView;
      // 34e: ldc2_w 2041918916664716462
      // 351: lload 1
      // 352: invokedynamic ó (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 357: aload 4
      // 359: ldc2_w 2038879028639691483
      // 35c: lload 1
      // 35d: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 362: ldc2_w 2041978616701655372
      // 365: lload 1
      // 366: invokedynamic X (JJ)Z bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36b: ifeq 397
      // 36e: iload 3
      // 36f: ifeq 38d
      // 372: goto 37f
      // 375: ldc2_w 2044402410913534858
      // 378: lload 1
      // 379: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37e: athrow
      // 37f: bipush 0
      // 380: goto 38e
      // 383: ldc2_w 2044402410913534858
      // 386: lload 1
      // 387: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38c: athrow
      // 38d: bipush 1
      // 38e: ldc2_w 2044549782025691089
      // 391: lload 1
      // 392: invokedynamic X (ZJJ)V bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 397: return
   }

   @Subscribe
   private void ն(EventScreen$Change param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_34358E.c J
      // 003: ldc2_w 29526372937116
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 3746776123983069001
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_4DBC7D.Σ ()Z
      // 011: istore 4
      // 013: aload 0
      // 014: astore 6
      // 016: aload 6
      // 018: ldc2_w 3738503891386482085
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/C_34358E.ʩ Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w 3746086658431503888
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w 3746797656364515871
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: iload 4
      // 038: ifeq 080
      // 03b: ifeq 0d4
      // 03e: goto 04e
      // 041: ldc2_w 3740260976706403389
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast java/lang/Exception
      // 04a: invokestatic org/rusherhack/client/impl/C_34358E.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 04d: athrow
      // 04e: aload 1
      // 04f: ldc2_w 3738599776897867534
      // 052: lload 2
      // 053: pop2
      // 054: pop2
      // 055: invokevirtual org/rusherhack/client/api/events/client/screen/EventScreen$Change.getTo ()Lnet/minecraft/class_437;
      // 058: iload 4
      // 05a: ifeq 09d
      // 05d: goto 06d
      // 060: ldc2_w 3740260976706403389
      // 063: lload 2
      // 064: pop2
      // 065: pop2
      // 066: checkcast java/lang/Exception
      // 069: invokestatic org/rusherhack/client/impl/C_34358E.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 06c: athrow
      // 06d: instanceof org/rusherhack/client/impl/C_279F78
      // 070: goto 080
      // 073: ldc2_w 3740260976706403389
      // 076: lload 2
      // 077: pop2
      // 078: pop2
      // 079: checkcast java/lang/Exception
      // 07c: invokestatic org/rusherhack/client/impl/C_34358E.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 07f: athrow
      // 080: ifne 0d4
      // 083: aload 1
      // 084: ldc2_w 3738599776897867534
      // 087: lload 2
      // 088: pop2
      // 089: pop2
      // 08a: invokevirtual org/rusherhack/client/api/events/client/screen/EventScreen$Change.getTo ()Lnet/minecraft/class_437;
      // 08d: goto 09d
      // 090: ldc2_w 3740260976706403389
      // 093: lload 2
      // 094: pop2
      // 095: pop2
      // 096: checkcast java/lang/Exception
      // 099: invokestatic org/rusherhack/client/impl/C_34358E.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 09c: athrow
      // 09d: dup
      // 09e: astore 0
      // 09f: iload 4
      // 0a1: ifeq 0cb
      // 0a4: instanceof net/minecraft/class_419
      // 0a7: ifeq 0d4
      // 0aa: goto 0ba
      // 0ad: ldc2_w 3740260976706403389
      // 0b0: lload 2
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: checkcast java/lang/Exception
      // 0b6: invokestatic org/rusherhack/client/impl/C_34358E.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0b9: athrow
      // 0ba: aload 0
      // 0bb: goto 0cb
      // 0be: ldc2_w 3740260976706403389
      // 0c1: lload 2
      // 0c2: pop2
      // 0c3: pop2
      // 0c4: checkcast java/lang/Exception
      // 0c7: invokestatic org/rusherhack/client/impl/C_34358E.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0ca: athrow
      // 0cb: checkcast net/minecraft/class_419
      // 0ce: dup
      // 0cf: astore 5
      // 0d1: goto 0d5
      // 0d4: return
      // 0d5: checkcast org/rusherhack/client/api/accessors/gui/IMixinDisconnectedScreen
      // 0d8: ldc2_w 3738146862306569848
      // 0db: lload 2
      // 0dc: pop2
      // 0dd: pop2
      // 0de: invokeinterface org/rusherhack/client/api/accessors/gui/IMixinDisconnectedScreen.getDetails ()Lnet/minecraft/class_9812; 1
      // 0e3: ldc2_w 3739019602030600899
      // 0e6: lload 2
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: invokevirtual net/minecraft/class_9812.comp_2853 ()Lnet/minecraft/class_2561;
      // 0ec: astore 0
      // 0ed: sipush 11357
      // 0f0: ldc2_w 3123497947603217218
      // 0f3: lload 2
      // 0f4: lxor
      // 0f5: pop2
      // 0f6: pop
      // 0f7: ldc_w "<enc:3a2227e8>"
      // 0fa: ldc2_w 3740989451648809635
      // 0fd: lload 2
      // 0fe: pop2
      // 0ff: pop2
      // 100: checkcast java/lang/String
      // 103: bipush 3
      // 104: bipush 1
      // 105: ishr
      // 106: dup
      // 107: dup
      // 108: pop2
      // 109: anewarray 300
      // 10c: bipush 1
      // 10d: dup
      // 10e: pop2
      // 10f: dup
      // 110: bipush 2
      // 111: bipush 5
      // 112: iand
      // 113: bipush 1
      // 114: dup
      // 115: pop2
      // 116: sipush 30840
      // 119: ldc2_w 4700338303385304930
      // 11c: lload 2
      // 11d: lxor
      // 11e: pop2
      // 11f: pop
      // 120: ldc_w "disconnect.loginFailedInfo.invalidSession"
      // 123: ldc2_w 3739669577071954863
      // 126: lload 2
      // 127: pop2
      // 128: pop2
      // 129: checkcast java/lang/String
      // 12c: invokestatic org/rusherhack/client/api/feature/command/arg/PlayerReference.$ (Ljava/lang/String;)Ljava/lang/String;
      // 12f: ldc2_w 3741503405801214755
      // 132: lload 2
      // 133: pop2
      // 134: pop2
      // 135: checkcast java/lang/String
      // 138: invokestatic net/minecraft/class_2561.method_43471 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 13b: aastore
      // 13c: ldc2_w 3746437035051045492
      // 13f: lload 2
      // 140: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_34358E.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: astore 5
      // 147: aload 0
      // 148: iload 4
      // 14a: ifeq 161
      // 14d: ifnull 19a
      // 150: goto 160
      // 153: ldc2_w 3740260976706403389
      // 156: lload 2
      // 157: pop2
      // 158: pop2
      // 159: checkcast java/lang/Exception
      // 15c: invokestatic org/rusherhack/client/impl/C_34358E.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 15f: athrow
      // 160: aload 0
      // 161: ldc2_w 3739573437294763072
      // 164: lload 2
      // 165: pop2
      // 166: pop2
      // 167: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 16c: iload 4
      // 16e: ifeq 1c3
      // 171: aload 5
      // 173: ldc2_w 3746558562602484699
      // 176: lload 2
      // 177: pop2
      // 178: pop2
      // 179: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 17e: ldc2_w 3741024797025766099
      // 181: lload 2
      // 182: pop2
      // 183: pop2
      // 184: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 187: ifne 1a8
      // 18a: goto 19a
      // 18d: ldc2_w 3740260976706403389
      // 190: lload 2
      // 191: pop2
      // 192: pop2
      // 193: checkcast java/lang/Exception
      // 196: invokestatic org/rusherhack/client/impl/C_34358E.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 199: athrow
      // 19a: return
      // 19b: ldc2_w 3740260976706403389
      // 19e: lload 2
      // 19f: pop2
      // 1a0: pop2
      // 1a1: checkcast java/lang/Exception
      // 1a4: invokestatic org/rusherhack/client/impl/C_34358E.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1a7: athrow
      // 1a8: ldc2_w 3741428973171737773
      // 1ab: lload 2
      // 1ac: pop2
      // 1ad: pop2
      // 1ae: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1b1: ldc2_w 3739162143837520245
      // 1b4: lload 2
      // 1b5: pop2
      // 1b6: pop2
      // 1b7: invokevirtual net/minecraft/class_310.method_1548 ()Lnet/minecraft/class_320;
      // 1ba: ldc2_w 3741840434440693184
      // 1bd: lload 2
      // 1be: pop2
      // 1bf: pop2
      // 1c0: invokevirtual net/minecraft/class_320.method_1676 ()Ljava/lang/String;
      // 1c3: astore 5
      // 1c5: ldc2_w 3739482844992086530
      // 1c8: lload 2
      // 1c9: pop2
      // 1ca: pop2
      // 1cb: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 1ce: ldc2_w 3739222809858269603
      // 1d1: lload 2
      // 1d2: pop2
      // 1d3: pop2
      // 1d4: invokevirtual org/rusherhack/client/C_D4316F.ȟ ()Lorg/rusherhack/client/impl/C_338860;
      // 1d7: ldc2_w 3740673434994026764
      // 1da: lload 2
      // 1db: pop2
      // 1dc: pop2
      // 1dd: invokevirtual org/rusherhack/client/impl/C_338860.ҿ ()Ljava/util/List;
      // 1e0: ldc2_w 3746869525468227761
      // 1e3: lload 2
      // 1e4: pop2
      // 1e5: pop2
      // 1e6: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1eb: astore 0
      // 1ec: aload 0
      // 1ed: ldc2_w 3740748506187241600
      // 1f0: lload 2
      // 1f1: pop2
      // 1f2: pop2
      // 1f3: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1f8: ifeq 26f
      // 1fb: aload 0
      // 1fc: ldc2_w 3739702383263428983
      // 1ff: lload 2
      // 200: pop2
      // 201: pop2
      // 202: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 207: checkcast org/rusherhack/client/impl/C_089153
      // 20a: dup
      // 20b: astore 7
      // 20d: ldc2_w 3739261075647809102
      // 210: lload 2
      // 211: pop2
      // 212: pop2
      // 213: getfield org/rusherhack/client/impl/C_089153.П Ljava/lang/String;
      // 216: aload 5
      // 218: ldc2_w 3740237476814871608
      // 21b: lload 2
      // 21c: pop2
      // 21d: pop2
      // 21e: checkcast java/lang/String
      // 221: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 224: ifeq 1ec
      // 227: new org/rusherhack/client/impl/C_279F78
      // 22a: dup
      // 22b: aload 1
      // 22c: ldc2_w 3739981638236881800
      // 22f: lload 2
      // 230: pop2
      // 231: pop2
      // 232: invokevirtual org/rusherhack/client/api/events/client/screen/EventScreen$Change.getFrom ()Lnet/minecraft/class_437;
      // 235: ldc2_w 3739482844992086530
      // 238: lload 2
      // 239: pop2
      // 23a: pop2
      // 23b: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 23e: ldc2_w 3739222809858269603
      // 241: lload 2
      // 242: pop2
      // 243: pop2
      // 244: invokevirtual org/rusherhack/client/C_D4316F.ȟ ()Lorg/rusherhack/client/impl/C_338860;
      // 247: aload 7
      // 249: ldc2_w 3739105934097875136
      // 24c: lload 2
      // 24d: pop2
      // 24e: pop2
      // 24f: checkcast org/rusherhack/client/impl/C_089153
      // 252: invokevirtual org/rusherhack/client/impl/C_338860.Ĩ (Lorg/rusherhack/client/impl/C_089153;)Ljava/util/concurrent/Future;
      // 255: invokespecial org/rusherhack/client/impl/C_279F78.<init> (Lnet/minecraft/class_437;Ljava/util/concurrent/Future;)V
      // 258: astore 7
      // 25a: aload 1
      // 25b: iload 4
      // 25d: ifeq 207
      // 260: aload 7
      // 262: ldc2_w 3740657799811157869
      // 265: lload 2
      // 266: pop2
      // 267: pop2
      // 268: checkcast net/minecraft/class_437
      // 26b: invokevirtual org/rusherhack/client/api/events/client/screen/EventScreen$Change.setScreen (Lnet/minecraft/class_437;)V
      // 26e: return
      // 26f: return
   }

   public void ʱ() {
      long var1 = c ^ 112226377375440L;
      int var10001 = 4 ^ 5;
      int var10003 = 4 ^ 5;
      long var10002 = -4562493090193679294L;
      this.Ů = (boolean)var10001;
   }

   @Override
   public void tick() {
      long var1 = c ^ 4471496203914L;
      long var10000 = 65627388849278047L;
      boolean var3 = C_4DBC7D.Σ();
      C_34358E var5 = this;

      label47: {
         label51: {
            try {
               var9 = var5;
               if (!var3) {
                  break label47;
               }

               long var16 = 68863192792439832L;
               if (!var5.Ů) {
                  break label51;
               }
            } catch (class_151 var7) {
               long var10001 = 71509217426411307L;
               throw a((Exception)var7);
            }

            long var10002 = 70716023162482736L;
            var10002 = 71617646852772480L;
            this.ſ.clear();
            long var17 = 70744622246339346L;
            var17 = 71617646852772480L;
            this.Î.clear();
            var10000 = 68487608738681108L;
            var17 = 68255062604567221L;
            C_338860 var11 = C_D4316F.π.ȟ();
            var17 = 71939259845974554L;
            List var12 = var11.ҿ();
            var17 = 65745507972815783L;
            Iterator var4 = var12.iterator();

            while (true) {
               var17 = 72005065720998806L;
               if (!var4.hasNext()) {
                  break;
               }

               var17 = 67564213296431713L;
               C_089153 var8;
               C_089153 var13 = var8 = (C_089153)var4.next();

               label36: {
                  try {
                     var10002 = 70716023162482736L;
                     List var25 = var5.ſ;
                     long var10006 = 71240400949918165L;
                     C_DAAD1A var32 = new C_DAAD1A(var8, var5.ò);
                     long var10003 = 71473516378460370L;
                     var25.add(var32);
                     var17 = 71377107773655262L;
                     if (!var3) {
                        break label36;
                     }

                     if (!var13.Ķ) {
                        continue;
                     }
                  } catch (class_151 var6) {
                     var17 = 71509217426411307L;
                     throw a((Exception)var6);
                  }

                  var17 = 70744622246339346L;
                  List var15 = var5.Î;
                  long var10005 = 70967765571224121L;
                  C_DAAD1A var28 = new C_DAAD1A(var8, var5.Ö);
                  var10002 = 71473516378460370L;
                  var15.add(var28);
               }

               if (!var3) {
                  break;
               }
            }

            int var29 = 3 & 4;
            long var10004 = 71240400949918165L;
            var10004 = 65974295818314313L;
            var5.ò.resort();
            long var35 = 70967765571224121L;
            var35 = 65974295818314313L;
            var5.Ö.resort();
            boolean var37 = true;
            var10002 = 68863192792439832L;
            var5.Ů = (boolean)var29;
         }

         var9 = var5;
      }

      var9.tick();
   }

   static {
      j();
      long var11 = c ^ 67062818040869L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[12];
      int var18 = 0;
      String var17 = "G:\u000b\u0096Äõ>\fY¯Ì\u0013;ÅÐ¹CcpWJ\u0093Î\u0018vÔÅ(\u0092L\u00ad(¬÷¢È;R\u0089Ð>\u0010ÔeX·\\í\u009b#gÞ¥\u0087.ùòåe\u0095=]6G]µj;\u009e\u0092\u009c\u0015]j\u0097#0'\u0091\u0007fò¯M\u0087¡¿~\u0018t\u0007\u0085sé\u008eSÚ1={-²ª\u0015Ñ\\Zê&uO\f×H{\u0099d¤.\u009a\u0096¹¦¿¢DK <\u0011énüÁïEÛ·bt\u0018\u0098\u0017í4èÌ+lÁ=ô$Ê¥~\u001e\u0018IÝ&ÞZm\u008bï1\u008f\u0096ÎE\u0081úl\u001ca|[Ñ½õ\u0096ý$D7\u0018\u0090ÿ|\u0018Mí\u000e\u0084K\u000f$\u00023\u0086ýe\u000f\u008bå\u00865t\u001cÔ\u0010\u009cwÝ1\u0082õnç\u0099Þr¶ç\u0005õÄHÚ\u001b\u0011\u0004ñÐ\u009e\u00ad&´vV\u0089GþA\u0099òð£\u000bQØwó½\u008e9+üíe$\u009e×Øz\u0017âtã'`ÿ{¢\u0096aÿ÷\u001b\u0007G\u008b(\n/V\u007fÒä\u0010¦\u0086.¶\u0018¨ñ\u009f\u0002\u0012\u0018Â´# - \u00adØàà.Ò\u0095¼Ü\u0095wd\u0003óò\u0081\t\u00980Ïùê\u0091\u009f\u0000\\â\u0016x%\u0087ÞôÜÆ£\u0004V\u000fpþ\u009b·Ï\u0086+ú¨\u00adCf+\u0013å¡jY\u001f\u0098fðU\u0091á°ó\u008f\u0018bò]-\u008dÍÕê\u0085ç\u0083æ±\u000e©Y\u008bß\u0099\u0088ñÃ\u0016û ª1ãGFü\u0088Û?\u0006F\u001aµM\u0083Ë\u0086{\u0001ð\u0096â^&[$@é¥ß¾r";
      int var19 = "G:\u000b\u0096Äõ>\fY¯Ì\u0013;ÅÐ¹CcpWJ\u0093Î\u0018vÔÅ(\u0092L\u00ad(¬÷¢È;R\u0089Ð>\u0010ÔeX·\\í\u009b#gÞ¥\u0087.ùòåe\u0095=]6G]µj;\u009e\u0092\u009c\u0015]j\u0097#0'\u0091\u0007fò¯M\u0087¡¿~\u0018t\u0007\u0085sé\u008eSÚ1={-²ª\u0015Ñ\\Zê&uO\f×H{\u0099d¤.\u009a\u0096¹¦¿¢DK <\u0011énüÁïEÛ·bt\u0018\u0098\u0017í4èÌ+lÁ=ô$Ê¥~\u001e\u0018IÝ&ÞZm\u008bï1\u008f\u0096ÎE\u0081úl\u001ca|[Ñ½õ\u0096ý$D7\u0018\u0090ÿ|\u0018Mí\u000e\u0084K\u000f$\u00023\u0086ýe\u000f\u008bå\u00865t\u001cÔ\u0010\u009cwÝ1\u0082õnç\u0099Þr¶ç\u0005õÄHÚ\u001b\u0011\u0004ñÐ\u009e\u00ad&´vV\u0089GþA\u0099òð£\u000bQØwó½\u008e9+üíe$\u009e×Øz\u0017âtã'`ÿ{¢\u0096aÿ÷\u001b\u0007G\u008b(\n/V\u007fÒä\u0010¦\u0086.¶\u0018¨ñ\u009f\u0002\u0012\u0018Â´# - \u00adØàà.Ò\u0095¼Ü\u0095wd\u0003óò\u0081\t\u00980Ïùê\u0091\u009f\u0000\\â\u0016x%\u0087ÞôÜÆ£\u0004V\u000fpþ\u009b·Ï\u0086+ú¨\u00adCf+\u0013å¡jY\u001f\u0098fðU\u0091á°ó\u008f\u0018bò]-\u008dÍÕê\u0085ç\u0083æ±\u000e©Y\u008bß\u0099\u0088ñÃ\u0016û ª1ãGFü\u0088Û?\u0006F\u001aµM\u0083Ë\u0086{\u0001ð\u0096â^&[$@é¥ß¾r"
         .length();
      char var16 = 'X';
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = f(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     e = var20;
                     p = new String[12];
                     t = new HashMap(13);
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
                     String var4 = "¸ã5ê\u0016\u009f\u0004U~x]¢ø]U¤";
                     int var5 = "¸ã5ê\u0016\u009f\u0004U~x]¢ø]U¤".length();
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

                     r = var6;
                     s = new Integer[2];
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

                  var17 = "¶\u0095ÈB;¹£Ç°\u001fÅ\u0099v\u0015\u0003\u008fÝ¤DÜÉ\u0011¾÷\b\u009e\u009a\nûó·\u001b\u0010\u009a\u0007\u009dKJë\u0016.\u001df\u008eïU8wö";
                  var19 = "¶\u0095ÈB;¹£Ç°\u001fÅ\u0099v\u0015\u0003\u008fÝ¤DÜÉ\u0011¾÷\b\u009e\u009a\nûó·\u001b\u0010\u009a\u0007\u009dKJë\u0016.\u001df\u008eïU8wö"
                     .length();
                  var16 = ' ';
                  var23 = -1;
            }

            var24 = var17.substring(++var23, var23 + var16);
            var10001 = 0;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 13545;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_34358E", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_34358E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 5109;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_34358E", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_34358E" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 28;
               case 1 -> 46;
               case 2 -> 19;
               case 3 -> 9;
               case 4 -> 18;
               case 5 -> 8;
               case 6 -> 22;
               case 7 -> 43;
               case 8 -> 26;
               case 9 -> 62;
               case 10 -> 44;
               case 11 -> 38;
               case 12 -> 63;
               case 13 -> 20;
               case 14 -> 52;
               case 15 -> 45;
               case 16 -> 4;
               case 17 -> 17;
               case 18 -> 0;
               case 19 -> 1;
               case 20 -> 41;
               case 21 -> 23;
               case 22 -> 34;
               case 23 -> 13;
               case 24 -> 33;
               case 25 -> 7;
               case 26 -> 2;
               case 27 -> 15;
               case 28 -> 12;
               case 29 -> 29;
               case 30 -> 54;
               case 31 -> 53;
               case 32 -> 51;
               case 33 -> 59;
               case 34 -> 50;
               case 35 -> 47;
               case 36 -> 5;
               case 37 -> 58;
               case 38 -> 10;
               case 39 -> 37;
               case 40 -> 6;
               case 41 -> 55;
               case 42 -> 30;
               case 43 -> 60;
               case 44 -> 35;
               case 45 -> 25;
               case 46 -> 36;
               case 47 -> 42;
               case 48 -> 48;
               case 49 -> 16;
               case 50 -> 32;
               case 51 -> 21;
               case 52 -> 11;
               case 53 -> 14;
               case 54 -> 61;
               case 55 -> 39;
               case 56 -> 31;
               case 57 -> 49;
               case 58 -> 57;
               case 59 -> 3;
               case 60 -> 27;
               case 61 -> 56;
               case 62 -> 24;
               default -> 40;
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
      u[0] = "%2P\tuC9(RUoW)+\u0019Dk_/.C\tn[:,\u0019Ž";
      u[1] = boolean.class;
      D[1] = "java/lang/Boolean";
      u[2] = "'\u001b\u001a\u001ed.'\u001b\rBh!=P\r\\h4:!]\u00019";
      u[3] = "\u001e+I*$%\u001e+^v(*\u0004`^h(?\u0003\u0011\u000e6y";
      u[4] = "eW\u0013\fT\ryM\u0011PN\u0019iNZAJ\u0011oK\u0000\fѹ";
      u[5] = "m$`]QLq>b\u0001KXa=)\u0010OPg8s]JTr:)ƫ";
      u[6] = "\u0014x$v\u001cW\bb&*\u0006C\u0018am;\u0002K\u001ed7v\u0007O\u000bfmФ";
      u[7] = "]\\\u0017E5\u0005VS\u0006\nH\u001dET\u000fC";
      u[8] = "\u0011\u0006BF\\G\r\u001c@\u001aFS\u001d\u001f\u000b\u000bB[\u001b\u001aQFOB\u0017Z@\u001eK\\\n\u0007\u000b\u000bB[\u001b\u001aQF]Q\f\u0011@\u0006\u0000w\b\u0011K\u001c}Q\f\u0011@\u0006\nq\u0016\u0015K\u000fK";
      u[9] = "\u0015\u0006jE^y\u0015\u0006}\u0019Rv\u000fM}\u0007Rc\b<*X\u0004";
      u[10] = "IX+T\u0001BUB)\b\u001bVEAb\u0019\u001cEC\u0004?\u001f\u0007COD+T RR^%\u0014\u0014";
      u[11] = "@9\u000f%x~K6\u001ej\u0019p@=\u001a0";
      u[12] = "_\\@J/8ATZ\u0005H9POW_n?";
      u[13] = "zq\u001b:D\u0013fk\u0019f^\u0007vhRwZ\u000fpm\b:_\u000beoRχ";
      u[14] = "\u001b=k_q~\u00102z\u0010\u001d}\u001e0x_1";
      u[15] = "9EGta('M];\u00034 P";
      u[16] = "L8j4u\u0018L8}hy\u0017Vs}vy\u0002Q\u0002,/.@";
      u[17] = "Oet}(\u0015:E\u007fr9Z[Kty=\u0000/";
      u[18] = "w\u001cb1GYw\u001cumKVmWusKCj&#-\u001f\u0000";
      u[19] = void.class;
      D[19] = "java/lang/Void";
      u[20] = "yc&\u0012\u001bwrl7]pcpg \u0007\\t}";
      u[21] = "^+\bB}vB1\n\u001egbR2A\u000f`qTw\u001c\t{wX7\bBMl^5\n\raPT-\u001b\u0005ad";
      u[22] = "\tm\u0001\u000e!w\u0015w\u0003R;c\u0005tHC?k\u0003q\u0012\u000e2r\u000f1\u0007C0g\u0015l\tR ,\u0001j\u000f\u000e\u001aO\u000fg\u000fN\u0017k\u0015|\tN=g\u0005k\u0003D\u0000a\u0014z\u0003N";
      u[23] = "\f`\u0011_Zs\f`\u0006\u0003V|\u0016+\u0006\u001dVi\u0011Z\\I\u0006(";
      u[24] = "3G+I|v/])\u0015fb?^b\u0004aq9\u001b9\u0013go/\u001b\u0001\u0006zk\tA%\u000b}";
      u[25] = "gf\f8xmyn\u0016w5wcd\u000f+$}csT\u001f#lxu\u001f";
      u[26] = "\u001be<1*\u0007\u0007\u007f>m0\u0013\u0017|u|4\u001b\u0011y/19\u0002\u001d9\u001cs7\u0010\u0015{(";
      u[27] = "\\^\u001c\u00010L@D\u001e]*XPGUL.PVB\u000f\u0001#IZ\u0002\u001dJ#MF^\u001e\u0001!V^A\u001aA&\u0017R^\u001c\u0001\u0012URU\u001e]\u0010\\UI\tJ,ZV";
      u[28] = "/\u0016&PA#3\f$\f[7#\u000fo\u001d_?%\n5PZ;0\boˆ";
      u[29] = "\n9&1\u0007D\u0016#$m\u001dP\u0006 o|\u0019X\u0000%51\u0014A\fe4v[F\f%%p\u0002\u001f\u0013\"$h[e\u0004)#z\u0011g\f.6";
      u[30] = "\u0018,wg\u001a\u0004\u00046u;\u0000\u0010\u00145>*\u0004\u0018\u00120dg\t\u0001\u001epe F\u0006\u001e0t&\u001f_\u00017u>F&\u001e0t&\u001f'\u001e;g";
      u[31] = "\u0006\u000f\u0006q\u0000\u000e\u001a\u0015\u0004-\u001a\u001a\n\u0016O<\u001e\u0012\f\u0013\u0015q\u0013\u000b\u0000S\u00146\\\f\u0000\u0013\u00050\u0005U\u001f\u0014\u0004(\\7\u0000\u000e\u0015\t\u001b\u001e\u001e";
      u[32] = "x`&AV7dz$\u001dL#tyo\fH+r|5AE2~<4\u0006\n5~|%\u0000Slt}/\u001bA,c<\r\u0006W6^f$\u0002g-yf$\u0001P";
      u[33] = "+ X'DX7:Z{^L'9\u0011jZD!<K'W]-|LpEY!?\u0011@aD*6P~{L*3XlD";
      u[34] = "2\tA\u0004.\u0014.\u0013CX4\u0000>\u0010\bI0\b8\u0015R\u0004=\u00114U@O=\u0015(\tC\u0004+\b3\u001fI]r64\u0015BE+";
      u[35] = "c$\u00126uB\u007f>\u0010joVo=[{k^i8\u00016fGex'mt_i$=yd\\M\u0006<";
      u[36] = "\u0003Bs]5 \u001fXq\u0001/4\u000f[:\u0010+<\t^`]&%\u0005\u001ea\u001ai\"\u0005^p\u001c0{\u000f_z\u0007\";\u0018\u001ew\u001c*%\u0003^q\u001d3{8Ul\u0007\u0004:\u0001@{\u001d\";\u0018";
      u[37] = "/\b\u000fz\u000171\u0000\u00155l-)\u0005\u001cx[+*\u0007\n";
      u[38] = "\te/'Q3\u0015\u007f-{K'\u0005|fjO/\u0003y<'B6\u000f9=`\r1\u000fy,fTh\u0005x&}F(\u00129\u000bfN$\tT'gW#\bc";
      u[39] = "\u000bO+\u00078i\u0017U)[\"}\u0007VbJ&u\u0001S8\u0007+l\r\u00139@dk\rS(F=2\u0007R\"]/r\u0010\u0013\u001b@$x\u000bJ\u000fF$h\u0001S8";
      u[40] = "\u0010Q*aP.\fK(=J:\u001cHc,N2\u001aM9aC+\u0016\r8&\f,\u0016M) Uu\u001cL#;G5\u000b\r\u000e O9\u0010`\"!V>\u0011Wi\u000eL8\u0017L?\u001cK?\u001a";
      u[41] = "}xSexrabQ9bfqa\u001a(euw$Q=oif$q=oifHA8";
      u[42] = "*\u0014C\u0006>56\u000eAZ$!&\r\nK#2 HHG+',\bC\u0006\u0000/\"\u0001AZ";
      u[43] = "\u007f9\u0012\u0005^yc#\u0010YDms [H@eu%\u0001\u0005M|ye\u0013NMxe9\u0010\u0005[e~/\u001a\\\u0002^u8\u001cQImr'\u0010|Ebt$\u0002";
      u[44] = double.class;
      D[44] = "java/lang/Double";
      u[45] = "\u0011>Vw/=\r$T+5)\u001d'\u001f:2:\u001bbW<<<\u000b>Tw\u0014\u000e\u001b-E,/-=#_?4/\u000b>P;1-";
      u[46] = "F,=c\two\u0015!y\u000b+u\u00011z@:r\u00127?\u001d<i\u0014;\u007f\twN\u0005&e\u00077z[";
      u[47] = "\u0019KYV\u0013'\u0005Q[\n\t3\u0015R\u0010\u001b\r;\u0013WJV\u0000\"\u001f\u0017K\u0011O%\u001fWZ\u0017\u0016|\u0015VP\f\u0004<\u0002\u0017]\u0017\f\"\u0019W[\u0016\u0015|4LJ\f\u000e<5VS\b\u000e<\u0013WJ";
      u[48] = "~\u0019X>S$`\u0011Bq\u001b$z\u001bZ6\u0012?:(\\:\u00198w\u0019Z:";
      u[49] = "U\u0005K}1\u0010I\u001fI!+\u0004Y\u001c\u00020,\u0017_Y@<$\u0002S\u0019K}\n)U\u0010";
      u[50] = "'Fs\u00115iRfx\u001e$&3hs\u0015 |G";
      u[51] = "{-9\u001f2Kg7;C(_w4pR,Wq1*\u001f!N}q,T.Zq-pV2_d77RnwS-?A(Ww";
      u[52] = "\u001232d&\u0018g\u00139k7W\u0006\u001d2`3\rr";
      u[53] = "H8zJ`\u000b\u0017>pZ\u0007\nA tZ{p@6~\u0010g\u001eSfv\u0010\u0007";
      u[54] = "\u0002h=3)w\u0012h!#Lw\u0004g496m\u0013`Om=e\u0019v*j<f\u0005\r#?!<\u0019c0o)<y";
      u[55] = "\u0012\u0007f/sR@\u0014~oCV@\u0017F~'D@k'f*YV\u000e g)E-";
      u[56] = "$\r4!UnuJu4dΨ\u0015\u000bo~\u001cnz_z)\u0007\u0003";
      u[57] = "AF\u001c\u000b\f\u001aL\t\u001bTk\f\u0017^\u0007[\u0002\u0000.P\u0007K\u0006fISSN\u0006\t\u001dF\u0004Uk";
      u[58] = "C[-R}8NDc[\fgVMgCpaP -Xs{\u0013Od\u00122w*";
      u[59] = "\f\t:E\u0005s\t\u0004aH|5\u001c\u001a\u0019F\u001a\u0011\u0010\n G|0L\u0006,H\u00063\u000f\u001d '\u0010#\u001cV<I\u0003s\u0014V\\";
      u[60] = "\u0001^\u000fJ\u0017\u0004\u0019\u001aMN/\u0004\u0006Z\u001d\u0014C6W\u001dAM\u001eaVM\u0012\b^\u0006\u000fL\u0003\f/XS\u001aG\u0002\u0017\u000eP\u0016\u0007\t/\rV\u0018\u0001\u0015JPUM\u0014s";
      u[61] = "\u0015ovi-`Hl#|Kj\u0014.\u0013i1d\u001f=H( j\u0002#/q!{\u0006R";
      u[62] = "N7\u001a=\u0007c\u000eq\u0018/hp]f\u001b;\u0014gJR\u0017<\u0014kVf\u0001@\u0017hVn\u001b|\u0013qV6z,\u0005g\u0000i\u0014?Uo\u0000\t";
      u[63] = "\u0007kb%gq\u000b/6#\u00000\u001a*\u0004$m'\u0016=5\"mK\u0007.;fpvO,:>\u0000'\u001a;l>n4J3l^";
      u[64] = "ROde*L\rInuMX[PVb)Z]P`c\fK[I\rj)\u0006O\u0011fm P\u000e,";
      u[65] = "b5G\n*#hv_VHԉY\u007fC\u001a)*\"oC\u00069";
      u[66] = "=+[VT\u000fo8C\u0016dե\u0002~O^\u001c\tm*Z\t\u0007d";
      u[67] = "\\eGN(%Z4\u00013ʸA\\&\u001eHw<R$\u0003\u0003";
      u[68] = "\u0006[8<z\u0014\u000b\u0014?c\u001d\u0016^@:lZ\u00067\u001d-1e\u0005XI8f~h\u0006[8<z\u0014\u000b\u0014?c\u001d";
      u[69] = "y'>\u0012\u001fr$%4Q`G\u001a\"\"\u0011\tqay>\f^";
      u[70] = "_\u001b\u0006u1\"H\u0002\u000eq\t(\\\u0000'{u.P\u0018\u0010\u0016f&X\u001e\b'1)R\u001dk";
      u[71] = "\u0005\u0015n`b>\u0003D(\u001dǓZ\u0005\u0015n`b>\u0003D(";
      u[72] = "\fy;UE\b\tt`X<N\u001cj\u0018VZu\u001cw2W@5\u000f+=GSO\fh&K<Y\u001c{mWRJLsm7";
      u[73] = "\u0003<uhl,[j4wPj\u0002x1`\u000fs\u0003l+gPt\u001fa,$\"c\u0018i1\u0018<\u007f\b0,v//\u00000L";
      u[74] = "\u0018\u0002\u001a`\rOO\r\u0010cn\u0015\u0010\u0006\u000bUTNJXsh\u0016\fN[\u0016pRNJc";
      u[75] = "\u0016`6X]?M#i\u00186ġ*g|\u0018_~Q<`\u0005\b\u0001J6xVF<S:x\u001d6";
      u[76] = "dK)\u001e\\5%R;\u0013%44H\u001f\u0013%e#]$M\u0019<'Dst";
      u[77] = "u9\u0005kdWb>\rvX^~?%`?C\u00131\u0018h1]\"&Ti<%\u007f.\t;8Kl~\u0001;X";
      u[78] = "_V-\u000769Y\u0007kzš]\u000b\u0001$\u0002j2_\u0014s\u0019";
      u[79] = "\u001aMSV\u0012>\u000b@E\u0014+*\u000fUh\u0000[-b\u0014_\u0002P \u0005M^\u0013TQ\u000eDY]K?\u001d\u0014Q]+";
      u[80] = "#F<R\u000fSzG-V~ZyW6@\u00024#F<R\u000fSzG-V~\r&\u0011iXF[%\u001d)S~\tuB(X\u0019PtS,)";
      u[81] = "\"\f\u001f\u0004I\u0017(O\u0007X+γ\u0019\u0006O\u0007I\u0019u\f\f\u001f\u0015";
      u[82] = "\u0017a5}\u0018\u0017\u000f%wy \u001d\u0010e\u001c8Z\u0013\u001bvGyK\u001d\u0006h  J\f\u0002\u0019";
      u[83] = "\\xJW{PFsG\u0016@\u0012>)S\t;OYpR\u0018?>\u0003\u007fW\u001d1YZ~F\u0019@";
      u[84] = "sMhJS>3\t D15'LqC]\u0007s\r-\u00141j.Wr]M?)Ls$";
      u[85] = "I\t\u0010\"w/CJ\b~\u0015ɔr\u0004Jp+(L_\t/kC";
      u[86] = "HYM)O\u007f\u0013EP~0Гt\u001eX/Ku\u0013GY>O";
      u[87] = "p0UCO\u0016t+\u0003O4\u000fx?\u000eDN\u0013o8\u0017IX0h\"\u0019$]\u000f9!\u0014\u001aP\u0010w(eMODq([@P\nxY";
      u[88] = "\u0007j\ro?\u0001Fs\u001fbF\u0000Wi)\u007f!\n:+\u001dl!V\u0006r\u0019uvo";
      u[89] = "CJlYW4TK0P32VV@UU'W\\w2I<\u0007\u000b4\tMjYY\u000bI\t:HElS_'Z:g_^kZTt\u000fVk:";
      u[90] = "Va&\u0011[&P0`lЏBC8xWS-R5n\u0015";
      u[91] = "#'\u000b6>^z&\u001a2OTg1\r)4xq*\u00037\"rw7\tMrRq7\u0015*+S`3dt%\tf!\u000b 0^}L";
      u[92] = "15,gB\u0013x\u007fmk{\u001al7/\u001aD\rh'(\u007fC\fk;S";
      u[93] = "S\u0013<x=pBN6-\u0001`]Q\u0019x}nN@\fzkQQ@/\u0013e6WK.cqkJSP";
      u[94] = "TS\u000b1\u0002X^\u0010\u0013m`Ԙo\u001e\t(\u0007E\u0005\u001eZ*\u0003";
      u[95] = "t\u0011Qd\"5nGLv]\bNdpJ])5JBi:3cWP";
      u[96] = "2A\u001a\f#\t4\u0010\\qтm<BO\u001a.\u0012-\u001fEO";
      u[97] = "\u001aPUS2\u0000[IG^K\u0015JSdR1\u0003JI?\u00071\u0007@\u0016\u0003^5\u001e\u0017/ST&^GA@\u0004.^'";
      u[98] = ";\u001bJ{ex`X\u0015;\u000eӱ\u0007I\u0001uv79D\u001e;\u007fF";
      u[99] = "-Spa\u00076d\u00191m>9tZIqN%\u001d\u0018e,F4rLp{]Y";
      u[100] = "w\t\u001aa.(qX\\\u001cvLvJL dt+Z\\#\u001f d[\u001fg'}tK\u001c\u001c";
      u[101] = "Mh\u0012K~|@w\\B\u000f)@~KI\u000f.I~\u0012Sa=\u0019v\u00123";
      u[102] = "\u001e-Ndl\u0000Oj\u000fq]Ɗ/+\u0015;%\u0000@\u007f\u0000l>mC\u007f\u0012;=\u0003P/\u001a;]";
      u[103] = "\u0004\u0001\ts-s\t\u001eGz\\*\u0003z\u0006z5-\u0016\u001f\u0001{61mEHb<6\bBIa MR\u000bPk'(U\nSw\\r\u001c\u0013Yp9u\u001d\u0010E\u000b56]\u0002H58)\u0013\u000b9";
      u[104] = "kBZ\u0017ozm\u0013\u001cj¤\u001eb\u001c\n\u00009e=\u001a\u0000\u0010";
      u[105] = "z\u001cGpl\b`V\u0002{\u0015\u0000qVXs\u0015P`CDxr\taR@\t,U7\u0016N1zV;VE\ty\u0000f\u001c_gjPn\u001c?";
      u[106] = "Vim\u0012\u0016y\rupEiļj*yK\u0011o\u0005~l\u001c\n";
      u[107] = "\u0012S!t\u0011K\u001fLo}`\u001c\u0017D\u00113\u0011\u001c\u001bSt4\u0010\u001f\u0007((fP\r\u0016G|s\u0007\u0016{";
      u[108] = "\u0012<kDhF\u0014m-9\u0087\"\u001bb;S>YDd1C";
      u[109] = "X\u0004Q\u00027Z^U\u0017\u007fiSIc\u000f\u0018z`TT\u0017\u007fb\u0007R_\u0016\u000fvZOGh";
      u[110] = "\n\u0002Otcx\u001c\r@=^2eABi%o\u0002\u0018Cx!\u001eX\u0017F}/y\u0001\u0016Wy^";
      u[111] = "\" \u00040$b{!\u00154Uhf6\u0002/.\u0005 :\u0002+.`';\u00017U<u{\u0013&:h`,\bK";
      u[112] = "J\u0019\u0016+~QLHPVĸ5N_\u001f.>\u000bC@Q'";
      u[113] = "m_\u0003\u0012\u007f\u0018k\u000eEo\u0088|i\u0019\n\u0017?Bd\u0006D\u001e";
      u[114] = "ceC-bl6bX,\u001bu4}D)wG`?\u001bp\u001b-2n_?|t3\u007f[N";
      u[115] = "\nV}\nvS\u0010EcGL\u0001\u0000SN[*\u0002\nPTS*\u0007\u0002Bk:*RT_-\u0004r\u0004\u0015@\u0011";
      u[116] = "M9*npZ@m+cIBG\t#l0INgc(xG";
      u[117] = "G'(c;q_cjg\u0003q@#:=oC\u0011dfe:\u0014\u001045!rsI5$%\u0003x\u0010a&<f%\u001343Z";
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
               var12 = L(807659810520761L, 0L);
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
               var23 = L(807659810520761L, 0L);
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
               var23 = L(807659810520761L, 0L);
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
         if (var8 != 195 && var8 != 233 && var8 != 243 && var8 != 'a') {
            var11 = N(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'l') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'X') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = M(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 195) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 233) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 243) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_34358E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
