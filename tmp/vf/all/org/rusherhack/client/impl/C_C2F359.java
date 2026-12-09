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
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.ScrollableView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.local.LocalAccess;

public final class C_C2F359 extends ResizeableWindow {
   private final List<WindowContent> ŀ;
   private final ScrollableView ͺ;
   private static final long c = C_D10D50.a(8535101306526850649L, 4330623350408916420L, MethodHandles.lookup().lookupClass()).a(228501395619887L);
   private static final String[] e;
   private static final String[] p;
   private static final Map q = new HashMap(13);
   private static final long[] r;
   private static final Integer[] s;
   private static final Map t;
   private static final Object[] u = new Object[47];
   private static final String[] D = new String[47];

   @Override
   public WindowView getRootView() {
      long var1 = c ^ 125344666649882L;
      long var10001 = 3562309755812472348L;
      return this.ͺ;
   }

   public C_C2F359(String param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_C2F359.c J
      // 003: ldc2_w 107676084515699
      // 006: lxor
      // 007: lstore 6
      // 009: aload 0
      // 00a: aload 1
      // 00b: astore 0
      // 00c: astore 1
      // 00d: aload 1
      // 00e: dup
      // 00f: dup_x1
      // 010: aload 0
      // 011: dload 2
      // 012: dload 4
      // 014: invokespecial org/rusherhack/client/api/feature/window/ResizeableWindow.<init> (Ljava/lang/String;DD)V
      // 017: new java/util/ArrayList
      // 01a: aload 1
      // 01b: dup_x2
      // 01c: dup
      // 01d: pop2
      // 01e: dup
      // 01f: invokespecial java/util/ArrayList.<init> ()V
      // 022: putfield org/rusherhack/client/impl/C_C2F359.ŀ Ljava/util/List;
      // 025: new org/rusherhack/client/api/ui/window/view/ScrollableView
      // 028: aload 1
      // 029: dup
      // 02a: pop2
      // 02b: dup
      // 02c: aload 1
      // 02d: dup
      // 02e: ldc2_w 505782896321576129
      // 031: lload 6
      // 033: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: invokespecial org/rusherhack/client/api/ui/window/view/ScrollableView.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/util/List;)V
      // 03b: putfield org/rusherhack/client/impl/C_C2F359.ͺ Lorg/rusherhack/client/api/ui/window/view/ScrollableView;
      // 03e: ldc2_w 506318743904473205
      // 041: lload 6
      // 043: invokedynamic ï (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/ScrollableView; bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: new org/rusherhack/client/api/ui/window/context/ContextAction
      // 04b: dup
      // 04c: sipush 8832
      // 04f: ldc2_w 507600507898036732
      // 052: lload 6
      // 054: lxor
      // 055: pop2
      // 056: pop
      // 057: ldc "Scroll Up"
      // 059: ldc2_w 506922156474011191
      // 05c: lload 6
      // 05e: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: aload 1
      // 064: invokedynamic run (Lorg/rusherhack/client/impl/C_C2F359;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/C_C2F359.lambda$new$0 ()V, ()V ]
      // 069: invokespecial org/rusherhack/client/api/ui/window/context/ContextAction.<init> (Ljava/lang/String;Ljava/lang/Runnable;)V
      // 06c: new org/rusherhack/client/api/ui/window/context/ContextAction
      // 06f: dup
      // 070: sipush 15199
      // 073: ldc2_w 2988080060795197488
      // 076: lload 6
      // 078: lxor
      // 079: pop2
      // 07a: pop
      // 07b: ldc "Scroll Down"
      // 07d: ldc2_w 506445015030819486
      // 080: lload 6
      // 082: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: aload 1
      // 088: invokedynamic run (Lorg/rusherhack/client/impl/C_C2F359;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/C_C2F359.lambda$new$1 ()V, ()V ]
      // 08d: invokespecial org/rusherhack/client/api/ui/window/context/ContextAction.<init> (Ljava/lang/String;Ljava/lang/Runnable;)V
      // 090: ldc2_w 506755015754155967
      // 093: lload 6
      // 095: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: ldc2_w 505546513236827988
      // 09d: lload 6
      // 09f: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: new java/util/ArrayList
      // 0a7: dup
      // 0a8: invokespecial java/util/ArrayList.<init> ()V
      // 0ab: astore 0
      // 0ac: new org/rusherhack/client/api/ui/window/context/ContextAction
      // 0af: aload 0
      // 0b0: dup_x1
      // 0b1: dup
      // 0b2: pop2
      // 0b3: dup
      // 0b4: sipush 14595
      // 0b7: ldc2_w 4015585551422003814
      // 0ba: lload 6
      // 0bc: lxor
      // 0bd: pop2
      // 0be: pop
      // 0bf: ldc "Test1"
      // 0c1: ldc2_w 506922156474011191
      // 0c4: lload 6
      // 0c6: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: invokedynamic run ()Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/C_C2F359.lambda$new$2 ()V, ()V ]
      // 0d0: invokespecial org/rusherhack/client/api/ui/window/context/ContextAction.<init> (Ljava/lang/String;Ljava/lang/Runnable;)V
      // 0d3: ldc2_w 506805258044820894
      // 0d6: lload 6
      // 0d8: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: pop
      // 0de: ldc2_w 506954398165142873
      // 0e1: lload 6
      // 0e3: invokedynamic Ñ (JJ)Z bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: new org/rusherhack/client/api/ui/window/context/ContextAction
      // 0eb: aload 0
      // 0ec: dup_x1
      // 0ed: dup
      // 0ee: pop2
      // 0ef: dup
      // 0f0: sipush 20244
      // 0f3: ldc2_w 5795192267945340029
      // 0f6: lload 6
      // 0f8: lxor
      // 0f9: pop2
      // 0fa: pop
      // 0fb: ldc "Test2"
      // 0fd: ldc2_w 506445015030819486
      // 100: lload 6
      // 102: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: invokedynamic run ()Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/C_C2F359.lambda$new$3 ()V, ()V ]
      // 10c: invokespecial org/rusherhack/client/api/ui/window/context/ContextAction.<init> (Ljava/lang/String;Ljava/lang/Runnable;)V
      // 10f: ldc2_w 506805258044820894
      // 112: lload 6
      // 114: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: pop
      // 11a: aload 1
      // 11b: ldc2_w 505782896321576129
      // 11e: lload 6
      // 120: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: new org/rusherhack/client/api/ui/window/content/component/ButtonComponent
      // 128: dup
      // 129: aload 1
      // 12a: sipush 31688
      // 12d: ldc2_w 7386499724805855410
      // 130: lload 6
      // 132: lxor
      // 133: pop2
      // 134: pop
      // 135: ldc "Test"
      // 137: ldc2_w 506922156474011191
      // 13a: lload 6
      // 13c: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: ldc2_w 100.0
      // 144: ldc2_w 20.0
      // 147: invokedynamic run ()Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/C_C2F359.lambda$new$4 ()V, ()V ]
      // 14c: invokespecial org/rusherhack/client/api/ui/window/content/component/ButtonComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/lang/String;DDLjava/lang/Runnable;)V
      // 14f: ldc2_w 506805258044820894
      // 152: lload 6
      // 154: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: aload 1
      // 15a: ldc2_w 505782896321576129
      // 15d: lload 6
      // 15f: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: new org/rusherhack/client/api/ui/window/content/component/CheckBoxComponent
      // 167: dup
      // 168: aload 1
      // 169: sipush 28599
      // 16c: ldc2_w 4228215761173695692
      // 16f: lload 6
      // 171: lxor
      // 172: pop2
      // 173: pop
      // 174: ldc_w "Checkbox"
      // 177: ldc2_w 506445015030819486
      // 17a: lload 6
      // 17c: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: bipush 2
      // 182: bipush 5
      // 183: iand
      // 184: bipush 1
      // 185: dup
      // 186: pop2
      // 187: invokespecial org/rusherhack/client/api/ui/window/content/component/CheckBoxComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/lang/String;Z)V
      // 18a: ldc2_w 506805258044820894
      // 18d: lload 6
      // 18f: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: pop2
      // 195: aload 1
      // 196: ldc2_w 505782896321576129
      // 199: lload 6
      // 19b: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: new org/rusherhack/client/api/ui/window/content/component/ComboBoxComponent
      // 1a3: dup
      // 1a4: aload 1
      // 1a5: sipush 12965
      // 1a8: ldc2_w 1587890382163880440
      // 1ab: lload 6
      // 1ad: lxor
      // 1ae: invokedynamic m (IJ)I bsm=org/rusherhack/client/impl/C_C2F359.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: bipush 1
      // 1b4: dup
      // 1b5: pop2
      // 1b6: anewarray 55
      // 1b9: bipush 1
      // 1ba: dup
      // 1bb: pop2
      // 1bc: dup
      // 1bd: bipush 5
      // 1be: bipush 3
      // 1bf: ishr
      // 1c0: bipush 1
      // 1c1: dup
      // 1c2: pop2
      // 1c3: sipush 19328
      // 1c6: ldc2_w 107643147185613027
      // 1c9: lload 6
      // 1cb: lxor
      // 1cc: pop2
      // 1cd: pop
      // 1ce: ldc "Test1"
      // 1d0: ldc2_w 506922156474011191
      // 1d3: lload 6
      // 1d5: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: aastore
      // 1db: dup
      // 1dc: bipush 3
      // 1dd: bipush 5
      // 1de: iand
      // 1df: dup
      // 1e0: dup
      // 1e1: pop2
      // 1e2: sipush 19311
      // 1e5: ldc2_w 7323349763043911695
      // 1e8: lload 6
      // 1ea: lxor
      // 1eb: pop2
      // 1ec: pop
      // 1ed: ldc "Test2"
      // 1ef: ldc2_w 506445015030819486
      // 1f2: lload 6
      // 1f4: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: aastore
      // 1fa: dup
      // 1fb: bipush 2
      // 1fc: bipush 1
      // 1fd: dup
      // 1fe: pop2
      // 1ff: sipush 25700
      // 202: ldc2_w 6511465115593950982
      // 205: lload 6
      // 207: lxor
      // 208: pop2
      // 209: pop
      // 20a: ldc_w "Test3"
      // 20d: ldc2_w 506922156474011191
      // 210: lload 6
      // 212: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 217: aastore
      // 218: dup
      // 219: bipush 3
      // 21a: bipush 1
      // 21b: dup
      // 21c: pop2
      // 21d: sipush 30752
      // 220: ldc2_w 5999937641820248909
      // 223: lload 6
      // 225: lxor
      // 226: pop2
      // 227: pop
      // 228: ldc_w "Test4"
      // 22b: ldc2_w 506445015030819486
      // 22e: lload 6
      // 230: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235: aastore
      // 236: dup
      // 237: bipush 4
      // 238: bipush 1
      // 239: dup
      // 23a: pop2
      // 23b: sipush 13157
      // 23e: ldc2_w 1472420716984995854
      // 241: lload 6
      // 243: lxor
      // 244: pop2
      // 245: pop
      // 246: ldc_w "Test5"
      // 249: ldc2_w 506922156474011191
      // 24c: lload 6
      // 24e: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: aastore
      // 254: dup
      // 255: bipush 5
      // 256: bipush 1
      // 257: dup
      // 258: pop2
      // 259: sipush 29154
      // 25c: ldc2_w 8422320140919394949
      // 25f: lload 6
      // 261: lxor
      // 262: pop2
      // 263: pop
      // 264: ldc_w "Test6"
      // 267: ldc2_w 506445015030819486
      // 26a: lload 6
      // 26c: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 271: aastore
      // 272: dup
      // 273: sipush 14861
      // 276: ldc2_w 4600464966360506707
      // 279: lload 6
      // 27b: lxor
      // 27c: invokedynamic m (IJ)I bsm=org/rusherhack/client/impl/C_C2F359.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 281: bipush 1
      // 282: dup
      // 283: pop2
      // 284: sipush 11271
      // 287: ldc2_w 2876451069805924193
      // 28a: lload 6
      // 28c: lxor
      // 28d: pop2
      // 28e: pop
      // 28f: ldc_w "Test7"
      // 292: ldc2_w 506922156474011191
      // 295: lload 6
      // 297: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29c: aastore
      // 29d: dup
      // 29e: sipush 3870
      // 2a1: ldc2_w 153142716775896130
      // 2a4: lload 6
      // 2a6: lxor
      // 2a7: invokedynamic m (IJ)I bsm=org/rusherhack/client/impl/C_C2F359.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ac: bipush 1
      // 2ad: dup
      // 2ae: pop2
      // 2af: sipush 28913
      // 2b2: ldc2_w 3301993725284897693
      // 2b5: lload 6
      // 2b7: lxor
      // 2b8: pop2
      // 2b9: pop
      // 2ba: ldc_w "Test8"
      // 2bd: ldc2_w 506445015030819486
      // 2c0: lload 6
      // 2c2: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c7: aastore
      // 2c8: ldc2_w 505922044027438304
      // 2cb: lload 6
      // 2cd: invokedynamic ù (JJ)Ljava/io/PrintStream; bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d2: dup
      // 2d3: ldc2_w 507202130540570524
      // 2d6: lload 6
      // 2d8: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dd: pop
      // 2de: invokedynamic accept (Ljava/io/PrintStream;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, java/io/PrintStream.println (Ljava/lang/String;)V, (Ljava/lang/String;)V ]
      // 2e3: invokespecial org/rusherhack/client/api/ui/window/content/component/ComboBoxComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;[Ljava/lang/String;Ljava/util/function/Consumer;)V
      // 2e6: ldc2_w 506805258044820894
      // 2e9: lload 6
      // 2eb: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f0: aload 1
      // 2f1: ldc2_w 505782896321576129
      // 2f4: lload 6
      // 2f6: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fb: new org/rusherhack/client/api/ui/window/content/component/TextFieldComponent
      // 2fe: dup
      // 2ff: aload 1
      // 300: sipush 14992
      // 303: ldc2_w 5149065464266037745
      // 306: lload 6
      // 308: lxor
      // 309: pop2
      // 30a: pop
      // 30b: ldc_w "Username"
      // 30e: ldc2_w 506922156474011191
      // 311: lload 6
      // 313: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 318: ldc2_w 100.0
      // 31b: bipush 3
      // 31c: bipush 3
      // 31d: ixor
      // 31e: bipush 1
      // 31f: dup
      // 320: pop2
      // 321: invokespecial org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/lang/String;DZ)V
      // 324: ldc2_w 506805258044820894
      // 327: lload 6
      // 329: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32e: new org/rusherhack/client/api/ui/window/content/ComboContent
      // 331: dup
      // 332: aload 1
      // 333: invokespecial org/rusherhack/client/api/ui/window/content/ComboContent.<init> (Lorg/rusherhack/client/api/feature/window/Window;)V
      // 336: astore 2
      // 337: new org/rusherhack/client/api/ui/window/content/component/TextFieldComponent
      // 33a: dup
      // 33b: aload 1
      // 33c: sipush 13893
      // 33f: ldc2_w 3602033965154309409
      // 342: lload 6
      // 344: lxor
      // 345: pop2
      // 346: pop
      // 347: ldc_w "Password"
      // 34a: ldc2_w 506445015030819486
      // 34d: lload 6
      // 34f: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 354: ldc2_w 100.0
      // 357: bipush 3
      // 358: bipush 5
      // 359: iand
      // 35a: dup
      // 35b: dup
      // 35c: pop2
      // 35d: invokespecial org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/lang/String;DZ)V
      // 360: astore 3
      // 361: pop2
      // 362: new org/rusherhack/client/api/ui/window/content/component/ButtonComponent
      // 365: dup
      // 366: aload 1
      // 367: sipush 154
      // 36a: ldc2_w 8800929419041088498
      // 36d: lload 6
      // 36f: lxor
      // 370: pop2
      // 371: pop
      // 372: ldc_w "Login"
      // 375: ldc2_w 506922156474011191
      // 378: lload 6
      // 37a: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37f: invokedynamic run ()Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/C_C2F359.lambda$new$5 ()V, ()V ]
      // 384: invokespecial org/rusherhack/client/api/ui/window/content/component/ButtonComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/lang/String;Ljava/lang/Runnable;)V
      // 387: astore 4
      // 389: aload 1
      // 38a: aload 4
      // 38c: aload 2
      // 38d: dup_x1
      // 38e: aload 3
      // 38f: ldc2_w 507131294431564769
      // 392: lload 6
      // 394: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 399: ldc2_w 506194251406463674
      // 39c: lload 6
      // 39e: invokedynamic ù (JJ)Lorg/rusherhack/client/api/ui/window/content/ComboContent$AnchorSide; bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a3: ldc2_w 506676491637675358
      // 3a6: lload 6
      // 3a8: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ad: ldc2_w 505782896321576129
      // 3b0: lload 6
      // 3b2: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b7: aload 2
      // 3b8: ldc2_w 506805258044820894
      // 3bb: lload 6
      // 3bd: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c2: bipush 3
      // 3c3: bipush 3
      // 3c4: ixor
      // 3c5: bipush 1
      // 3c6: dup
      // 3c7: pop2
      // 3c8: istore 9
      // 3ca: pop
      // 3cb: istore 8
      // 3cd: iload 9
      // 3cf: sipush 7234
      // 3d2: ldc2_w 8050252215120267037
      // 3d5: lload 6
      // 3d7: lxor
      // 3d8: invokedynamic m (IJ)I bsm=org/rusherhack/client/impl/C_C2F359.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3dd: bipush 1
      // 3de: dup
      // 3df: pop2
      // 3e0: if_icmpge 43b
      // 3e3: new org/rusherhack/client/api/ui/window/content/component/TextComponent
      // 3e6: dup
      // 3e7: aload 1
      // 3e8: invokespecial org/rusherhack/client/api/ui/window/content/component/TextComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;)V
      // 3eb: astore 10
      // 3ed: iload 9
      // 3ef: aload 10
      // 3f1: dup_x1
      // 3f2: aload 0
      // 3f3: ldc2_w 505546513236827988
      // 3f6: lload 6
      // 3f8: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fd: sipush 13763
      // 400: ldc2_w 2881139201708857001
      // 403: lload 6
      // 405: lxor
      // 406: pop2
      // 407: pop
      // 408: ldc_w "Hello window! "
      // 40b: swap
      // 40c: invokedynamic makeConcatWithConstants (Ljava/lang/String;I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 411: ldc2_w 506037409667088631
      // 414: lload 6
      // 416: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41b: aload 1
      // 41c: iinc 9 1
      // 41f: ldc2_w 505782896321576129
      // 422: lload 6
      // 424: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 429: aload 10
      // 42b: ldc2_w 506805258044820894
      // 42e: lload 6
      // 430: invokedynamic À (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 435: pop
      // 436: iload 9
      // 438: goto 3cf
      // 43b: iload 8
      // 43d: ifne 475
      // 440: ldc2_w 506433702030041038
      // 443: lload 6
      // 445: invokedynamic Ñ (JJ)Z bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44a: ifeq 46a
      // 44d: goto 45b
      // 450: ldc2_w 507064940636275906
      // 453: lload 6
      // 455: invokedynamic Ñ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45a: athrow
      // 45b: bipush 0
      // 45c: goto 46b
      // 45f: ldc2_w 507064940636275906
      // 462: lload 6
      // 464: invokedynamic Ñ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 469: athrow
      // 46a: bipush 1
      // 46b: ldc2_w 506234466893402428
      // 46e: lload 6
      // 470: invokedynamic Ñ (ZJJ)V bsm=org/rusherhack/client/impl/C_C2F359.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 475: return
   }

   static {
      j();
      long var11 = c ^ 120324552688968L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[21];
      int var18 = 0;
      String var17 = "\f¨\u0011U\u000b0WÆ\u000b?Èg.EÄ \u0010\u001cÚ¬U\u0007âÜÖq`&Ú\u0005\u0012¼\u009a ò}Ë¦TWÄqò\u008b¨\u0013.ÏÈ\"\u001dú^#pØ\u0006\u0085\u001e/:lD4ëh\u0010·\u0082³\u0091#8\u0099X&¾¨\u0092\u0015r@k\u0010dìõüÝ;\"{\u0083?Å'QLhÍ\u0010<-\u0090¡gM\u0083Á¬b\u0016N\u001b)\u0080@(ì(\u0080\u001c\u001267'ï-\u00938i«\u009a8]¸ä(_uÊ&¸\u009b\u001f\u0080]ªè\u0083ú#8\u007fbw\u0088ß\u0018\u001c©-©µ(\u0011å\u0014ü\u0082Mû\"a`ªcæÊ~löä\u0018ÃÕý`¾\u0010ªÚÞ\u0003àámdp\u009bþ\u0090´åç\\\u0004¯ \u000b\u001aFí\bõ\u009f©OY`+S§KùOè3ÝóöUN\u0095M\u0093i?\u0098\u0013z\u0010\u0096\u008aÞ7\u007fä\u009að\u0018TÞd±\"\u008a\u0012\u0010Õ§ÜP\u000fû°Ê¼;as\u0090\nÐZ\u0018þ\u009c¼\u007fQþ|uõN\u001eðF¨\u0082\u0088\u001d³àÒfêÊÏ\u0010d8GÜå[Cph|«gÄóã!\u0010\u009cíb4\u0090\u001a\u00952À\bº\u0017<º¤H\u0010\u009açÔ\u0011°*O\u008a¦\u0014Y%\u008fÁ\"Z\u0010îÃ\u0018bÕÖTáv\u0084Y\u008ec0Ô÷\u0010î×Ó®\u0004§õyo\u00adú\u0091÷Øû*\u0010\ba\"7;++\u009b\u0094\u0018=qâ\u0013·b";
      int var19 = "\f¨\u0011U\u000b0WÆ\u000b?Èg.EÄ \u0010\u001cÚ¬U\u0007âÜÖq`&Ú\u0005\u0012¼\u009a ò}Ë¦TWÄqò\u008b¨\u0013.ÏÈ\"\u001dú^#pØ\u0006\u0085\u001e/:lD4ëh\u0010·\u0082³\u0091#8\u0099X&¾¨\u0092\u0015r@k\u0010dìõüÝ;\"{\u0083?Å'QLhÍ\u0010<-\u0090¡gM\u0083Á¬b\u0016N\u001b)\u0080@(ì(\u0080\u001c\u001267'ï-\u00938i«\u009a8]¸ä(_uÊ&¸\u009b\u001f\u0080]ªè\u0083ú#8\u007fbw\u0088ß\u0018\u001c©-©µ(\u0011å\u0014ü\u0082Mû\"a`ªcæÊ~löä\u0018ÃÕý`¾\u0010ªÚÞ\u0003àámdp\u009bþ\u0090´åç\\\u0004¯ \u000b\u001aFí\bõ\u009f©OY`+S§KùOè3ÝóöUN\u0095M\u0093i?\u0098\u0013z\u0010\u0096\u008aÞ7\u007fä\u009að\u0018TÞd±\"\u008a\u0012\u0010Õ§ÜP\u000fû°Ê¼;as\u0090\nÐZ\u0018þ\u009c¼\u007fQþ|uõN\u001eðF¨\u0082\u0088\u001d³àÒfêÊÏ\u0010d8GÜå[Cph|«gÄóã!\u0010\u009cíb4\u0090\u001a\u00952À\bº\u0017<º¤H\u0010\u009açÔ\u0011°*O\u008a¦\u0014Y%\u008fÁ\"Z\u0010îÃ\u0018bÕÖTáv\u0084Y\u008ec0Ô÷\u0010î×Ó®\u0004§õyo\u00adú\u0091÷Øû*\u0010\ba\"7;++\u009b\u0094\u0018=qâ\u0013·b"
         .length();
      char var16 = 16;
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = f(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     e = var20;
                     p = new String[21];
                     t = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[4];
                     int var3 = 0;
                     String var4 = "ÆÍu\u00157A\u009cÁlNÇ3$gËO";
                     int var5 = "ÆÍu\u00157A\u009cÁlNÇ3$gËO".length();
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
                                    r = var6;
                                    s = new Integer[4];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "6\u0095\u001c´:Pÿ*\u0087J².]W\u0016;";
                                 var5 = "6\u0095\u001c´:Pÿ*\u0087J².]W\u0016;".length();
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

                  var17 = "\u0096÷êÙÐU¶F\u008f«Øå\u007fH\u001ai\t)¿w¦¸{Å./\u00950L\u0093uä\u0018\u0083\u008b\u0002\u0096F\u0017y\u0001%¯&\fïÜõ\u001bO*0\u0019´Ã=N";
                  var19 = "\u0096÷êÙÐU¶F\u008f«Øå\u007fH\u001ai\t)¿w¦¸{Å./\u00950L\u0093uä\u0018\u0083\u008b\u0002\u0096F\u0017y\u0001%¯&\fïÜõ\u001bO*0\u0019´Ã=N"
                     .length();
                  var16 = ' ';
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
            var10001 = 0;
         }
      }
   }

   private static class_151 e(class_151 var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 9319;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_C2F359", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_C2F359" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 7251;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_C2F359", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_C2F359" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 59;
               case 1 -> 16;
               case 2 -> 40;
               case 3 -> 44;
               case 4 -> 3;
               case 5 -> 58;
               case 6 -> 7;
               case 7 -> 14;
               case 8 -> 11;
               case 9 -> 1;
               case 10 -> 48;
               case 11 -> 15;
               case 12 -> 0;
               case 13 -> 26;
               case 14 -> 47;
               case 15 -> 45;
               case 16 -> 37;
               case 17 -> 8;
               case 18 -> 46;
               case 19 -> 32;
               case 20 -> 60;
               case 21 -> 22;
               case 22 -> 36;
               case 23 -> 43;
               case 24 -> 63;
               case 25 -> 2;
               case 26 -> 33;
               case 27 -> 39;
               case 28 -> 13;
               case 29 -> 17;
               case 30 -> 28;
               case 31 -> 55;
               case 32 -> 61;
               case 33 -> 5;
               case 34 -> 53;
               case 35 -> 42;
               case 36 -> 62;
               case 37 -> 38;
               case 38 -> 50;
               case 39 -> 25;
               case 40 -> 51;
               case 41 -> 18;
               case 42 -> 27;
               case 43 -> 29;
               case 44 -> 24;
               case 45 -> 30;
               case 46 -> 19;
               case 47 -> 31;
               case 48 -> 20;
               case 49 -> 34;
               case 50 -> 41;
               case 51 -> 4;
               case 52 -> 6;
               case 53 -> 57;
               case 54 -> 52;
               case 55 -> 9;
               case 56 -> 35;
               case 57 -> 56;
               case 58 -> 21;
               case 59 -> 54;
               case 60 -> 10;
               case 61 -> 12;
               case 62 -> 49;
               default -> 23;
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
      u[0] = "~<)Z_rb&+\u0006Efr%`\u0017Ant :ZLwx`;\u0000Dkb`\u0007\u0000HjD:'\u0018^";
      u[1] = ":g\u0011\u0002D\u00041h\u0000M9\u001c\"o\t\u0004";
      u[2] = "\u000e37\u0013\u0004D\u000b|\u0011\u0000CC\u0010\u00015\u0000OL\t";
      u[3] = void.class;
      D[3] = "java/lang/Void";
      u[4] = "IR{E+\u001aB]j\nV\u000fPGhI";
      u[5] = "\u0001PV\\[p\u001dJT\u0000Ad\rI\u001f\u0011El\u000bLE\\Hu\u0007\fD\u0006@i\u001d\f^\u0010C`\rVB\\zf\u001cM]\u001eKd\u001c";
      u[6] = double.class;
      D[6] = "java/lang/Double";
      u[7] = "xu=M#Ydo?\u00119Mtlt\u0000=Eri.M8Agktс";
      u[8] = "uO\u0017\u000e\u0001>iU\u0015R\u001b*yV^C\u001f\"\u007fS\u0004\u000e\u0012;s\u0013\u0005I]<sS\u0014O\u0004elT\u0015W]\u0018yO\u001fL\u001f*xQ\u0015v\u001a.m";
      u[9] = boolean.class;
      D[9] = "java/lang/Boolean";
      u[10] = "j\nzM\u0002Mj\nm\u0011\u000eBpAm\u000f\u000eWw0?V^";
      u[11] = "6\u001fd\u001dwq*\u0005fAme:\u0006-Pim<\u0003w\u001dli)\u0001-Ļ";
      u[12] = "\u0000d@}\u007fD\u001elZ2\u001eS\u0000`Uh\"";
      u[13] = "p]y\u0012Qx{Rh]0vpYl\u0007";
      u[14] = "n\t:k3\u0013r\u001387)\u0007b\u0010s&-\u000fd\u0015)k \u0016hU(,o\u0011h\u00159*6Hb\u001431$\buU\u001e*,\u0004n82+5\u0003o\u000f";
      u[15] = "E.|\u0007'LY4~[=XI75J9PO2o\u00074ICrn@{NC2\u007fF\"\u0017I3u]0W^rL@;]E+XF;MO2o";
      u[16] = "z\u0003\f;\u000e!d\u000b\u0016tl=c\u0016";
      u[17] = "h.B^qit4@\u0002k}d7\u000b\u0013oub2Q^blnrP\u0019-kn2A\u001ft2d3K\u0004frsrf\u001fn~h\u001fJ\u001ewyi(\u00011m\u007fo3W#jxb";
      u[18] = ")Q~^\u0004\u000f5K|\u0002\u001e\u001b%H7\u0013\u001a\u0013#Mm^\u0017\n/\rl\u0004\u001f\u00165\rv\u0012\u001c\u001f%Wj^&\u0016'Z|\u0002?\u00146Vm";
      u[19] = "(\u0019m\u001bE\u007f4\u0003oG_k$\u0000$VXx\"EyPC~.\u0005m\u001bdo3\u001fc[P";
      u[20] = "\u0007?hPc\u0003\u001b%j\fy\u0017\u000b&!\u001d}\u001f\r#{Pp\u0006\u0001cz\u0017?\u0001\u0001#k\u0011fX\u000b\"a\nt\u0018\u001ccl\u0011|\u0006\u0007#j\u0010eX<(w\nR\u0019\u0005=`\u0010t\u0018\u001c";
      u[21] = "u FV!\\i:D\n;Hy9\u000f\u001b?@\u007f<UV2Ys|R\u0001 ]\u007f?\u000f1\u0004@t6N\u000f\u001eHt3F\u001d!";
      u[22] = "9QQj\u0005\u0018%KS6\u001f\f5H\u0018'\u001b\u00043MBj\u0016\u001d?\rP!\u0016\u0019#QSj\u0000\u00048GY3Y:?MR+\u0000";
      u[23] = "2\u0019_\"\r\u001c.\u0003]~\u0017\b>\u0000\u0016o\u0013\u00008\u0005L\"\u001e\u00194Ejy\f\u00018\u0019pm\u001c\u0002\u001c;q";
      u[24] = "qW} \u001d^-\u0005)fqZLY$#\r] \u0016u1\u00187s[`&\u001b[<\nr3q";
      u[25] = "\u0010N\u000b[\u001eSMI\u0007\u001apW K\u001f_\u0013O@\u0007X\u0014\u00142";
      u[26] = "p\u000fg\u0013<X<\\|[\u0007\u0013-\u001b|\u0003}\u0004\u0006\u0005g$z\r$b0\u0000h\u0006q\bl\u0003xP@Sc\rhX*\u000f`\u001d>i";
      u[27] = "TY/W\u000f[GT(\u0017}[Q_\r\f\u001bNPU:k\u0014B\\\r7\u0000\u0012RV\bFQ\u0017\\\f\u000e+V\u0000\u000eM3";
      u[28] = "LE\u001c\u000eb_I\u000b\n^\t_H{R\u0000fW\u0017\u0011\u000e\u0003v\u0001&J\u0001\rf\tL\u0016\u0002\u001d08LE\u001c\u000eb_I\u000b\n^\t";
      u[29] = "Ap?#rTR}8c\u0000TDv\u001dxfAE|*\u001fiMI$'to]C!Vu|FJff/yFK\u001alun\f\u0015wkb<M(";
      u[30] = "\u0015a(p\u001ar\n u@D\u000eM(|0\u000bn\u0019)z:h7Mzg#\bcL|m@";
      u[31] = "W\u0006\u0000 \u0011\u0001RH\u0016pz\u000fQT\u007f}\u0018\tR\t\u0015!\u001b\u0019\u00048A2C\u0005@X\ru\b\u0002=";
      u[32] = "\\\u001da\b\u001c\u0014\n\u0005 U#E7Xb\\S\nW\fcZYi\u000eX0G@\tZY6M#";
      u[33] = "\u000fiHdr~\u001eo\t8\u000eυc;Ocmc\u0003w\b(j\u001e";
      u[34] = "i0o\u0014l(3'r\u0015Q-*(oQ53Pp0F!60$1@+Uj#g\u001cl8m45]Q";
      u[35] = "\u0012e(\fr/\u0014ea\u0010\u0017,De\n\u0018m0M}\u0016\u001dy,DeQOxjQd3\u000bunO\u0019k\u0019yf\u0014tl\u000e+')";
      u[36] = "Us<9e#\u000fv<8\u0019I~@\u0007\u0007\u0019yCt%')#Ft$";
      u[37] = "#\u000b))#\b?\u0007+\"[\u0002)\r7!\u0004\u001b(\u0019-&[\u0014\"\u001b8&0E3K4Ya\u0010 Dw4f\u0007r\u0005J";
      u[38] = "CK(%x\t\u001f\u0019|c\u0014̒~G3?$]N\u0017v4*";
      u[39] = "\u0003\u0007W/cv\u0012\u0001\u0016s\u001fǲoUP(|k\u000f\u0019\u0017c{\u0016U\u0001@ \"{R\u0016\u0012a\u001f";
      u[40] = "\u0005b\u001a}-3XyJ+S,Bnt{*-\u0006/\t!=0\u0007";
      u[41] = "EP\u0007V\t\r\u0013Z[C5\u000eG\u0017;RS\rM\u0014!ZS\bE\u0006\u001e3X\u001fI\u001b\u001cAD\u0013K\u0010d";
      u[42] = "\u0017D0\u0005\u0012\u0007G@=\u000fu\u0015\u0017\u0002\u0002S\u0005\u0012zGgU\u0005\r\u001a\u0013fS\u000fn@\u00140\u000fH\u0003G\u0003bNu";
      u[43] = "\u001a;\t\u0005\u0003!J~\u0002\u000b>~J82^DvC \u0003\\D\u0011\u001c8\u0010J[i\u001a8YV>";
      u[44] = "ZWv@:\u001a\\W?\\_\u0019\nQh[;b]D2G\"\u0000\u0019I6Y_\\\u001f\u0012lB?\u0010XYk?e\b\u000f\u001a2Rb\u001f][\u000f";
      u[45] = "Q\u000bbDW:W\u001bhA&*U\u0007H\u001d@-U\u000b\u007f?K7E{iDY=S\u001cl\nOm8Ai\u0014\u0017lUF~FVQ";
      u[46] = "^O9()E\u0002\u001dmnEŤc\u0014c-)G\u0004\u0011-;y";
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
               var12 = L(968929916749345L, 0L);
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
               var23 = L(968929916749345L, 0L);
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
               var23 = L(968929916749345L, 0L);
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
         if (var8 != 239 && var8 != 216 && var8 != 249 && var8 != 's') {
            var11 = N(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 192) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 209) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = M(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 239) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 216) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 249) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_C2F359" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
