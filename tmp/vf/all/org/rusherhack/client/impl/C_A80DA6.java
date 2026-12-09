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
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public class C_A80DA6<T extends Setting<?>> extends C_D22D0D {
   private double ΐ;
   private long з;
   private int ȑ;
   public final T ƀ;
   private boolean y;
   private static final long i = C_D10D50.a(51975410806595139L, 417963094578090779L, MethodHandles.lookup().lookupClass()).a(103128208510977L);
   private static final long[] u;
   private static final Long[] v;
   private static final Map w = new HashMap(13);
   private static final Object[] P = new Object[49];
   private static final String[] Q = new String[49];

   public T Ց() {
      long var1 = i ^ 31654808175225L;
      long var10001 = 7842616982997030090L;
      return this.ƀ;
   }

   @Override
   public void Π(double param1, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_A80DA6.i J
      // 003: ldc2_w 33915307592030
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w 2882062118129293422
      // 00c: lload 5
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/Б.Ȁ ()I
      // 013: istore 7
      // 015: aload 0
      // 016: astore 8
      // 018: aload 8
      // 01a: dup
      // 01b: ldc2_w 2881824137048108572
      // 01e: lload 5
      // 020: pop2
      // 021: pop2
      // 022: invokevirtual org/rusherhack/client/api/ui/panel/PanelItemBase.getPanel ()Lorg/rusherhack/client/api/ui/panel/PanelBase;
      // 025: ldc2_w 2881432534498098268
      // 028: lload 5
      // 02a: pop2
      // 02b: pop2
      // 02c: invokevirtual org/rusherhack/client/api/ui/panel/PanelBase.getFontRenderer ()Lorg/rusherhack/client/api/render/font/IFontRenderer;
      // 02f: astore 0
      // 030: ldc2_w 2878325602408513912
      // 033: lload 5
      // 035: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: dup
      // 03b: astore 11
      // 03d: ldc2_w 2881658587892316745
      // 040: lload 5
      // 042: pop2
      // 043: pop2
      // 044: invokevirtual java/lang/String.isBlank ()Z
      // 047: ifne 118
      // 04a: ldc2_w 2.0
      // 04d: aload 0
      // 04e: aload 8
      // 050: ldc2_w 2880722108150179091
      // 053: lload 5
      // 055: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: ldc2_w 2878685791526901192
      // 05d: lload 5
      // 05f: pop2
      // 060: pop2
      // 061: checkcast java/lang/String
      // 064: invokeinterface org/rusherhack/client/api/render/font/IFontRenderer.getStringWidth (Ljava/lang/String;)D 2
      // 069: dadd
      // 06a: dstore 12
      // 06c: aload 8
      // 06e: ldc2_w 2881340361662811179
      // 071: lload 5
      // 073: invokedynamic Ñ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: aload 0
      // 079: aload 11
      // 07b: ldc2_w 2878685791526901192
      // 07e: lload 5
      // 080: pop2
      // 081: pop2
      // 082: checkcast java/lang/String
      // 085: invokeinterface org/rusherhack/client/api/render/font/IFontRenderer.getStringWidth (Ljava/lang/String;)D 2
      // 08a: dsub
      // 08b: ldc2_w 2.0
      // 08e: dsub
      // 08f: dstore 14
      // 091: ldc2_w 2.0
      // 094: pop2
      // 095: dload 12
      // 097: dload 14
      // 099: ldc2_w 2.0
      // 09c: dsub
      // 09d: iload 7
      // 09f: ifeq 0d8
      // 0a2: dcmpl
      // 0a3: ifle 0c4
      // 0a6: goto 0b4
      // 0a9: ldc2_w 2877881966435695235
      // 0ac: lload 5
      // 0ae: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: athrow
      // 0b4: dload 12
      // 0b6: dload 14
      // 0b8: dup2_x2
      // 0b9: dsub
      // 0ba: dadd
      // 0bb: dup2
      // 0bc: dstore 14
      // 0be: ldc2_w 2.0
      // 0c1: dadd
      // 0c2: dstore 14
      // 0c4: dload 14
      // 0c6: aload 0
      // 0c7: aload 11
      // 0c9: ldc2_w 2878685791526901192
      // 0cc: lload 5
      // 0ce: pop2
      // 0cf: pop2
      // 0d0: checkcast java/lang/String
      // 0d3: invokeinterface org/rusherhack/client/api/render/font/IFontRenderer.getStringWidth (Ljava/lang/String;)D 2
      // 0d8: dadd
      // 0d9: dstore 9
      // 0db: aload 0
      // 0dc: dup
      // 0dd: aload 11
      // 0df: dload 14
      // 0e1: aload 8
      // 0e3: ldc2_w 2878893849715830447
      // 0e6: lload 5
      // 0e8: invokedynamic Ë (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: dsub
      // 0ee: ldc2_w 2.0
      // 0f1: ldc2_w 2881287897978532860
      // 0f4: lload 5
      // 0f6: pop2
      // 0f7: pop2
      // 0f8: getstatic java/awt/Color.LIGHT_GRAY Ljava/awt/Color;
      // 0fb: ldc2_w 2882286747409099495
      // 0fe: lload 5
      // 100: pop2
      // 101: pop2
      // 102: invokevirtual java/awt/Color.getRGB ()I
      // 105: ldc2_w 2877959338435491947
      // 108: lload 5
      // 10a: pop2
      // 10b: pop2
      // 10c: checkcast java/lang/String
      // 10f: invokeinterface org/rusherhack/client/api/render/font/IFontRenderer.drawString (Ljava/lang/String;DDI)D 7
      // 114: pop2
      // 115: goto 13b
      // 118: ldc2_w 2.0
      // 11b: aload 0
      // 11c: aload 8
      // 11e: ldc2_w 2880722108150179091
      // 121: lload 5
      // 123: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: ldc2_w 2878685791526901192
      // 12b: lload 5
      // 12d: pop2
      // 12e: pop2
      // 12f: checkcast java/lang/String
      // 132: invokeinterface org/rusherhack/client/api/render/font/IFontRenderer.getStringWidth (Ljava/lang/String;)D 2
      // 137: dadd
      // 138: dstore 9
      // 13a: aload 0
      // 13b: aload 8
      // 13d: ldc2_w 2880722108150179091
      // 140: lload 5
      // 142: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: ldc2_w 2.0
      // 14a: aload 8
      // 14c: ldc2_w 2878893849715830447
      // 14f: lload 5
      // 151: invokedynamic Ë (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: dsub
      // 157: ldc2_w 2.0
      // 15a: bipush -1
      // 15b: bipush 1
      // 15c: dup
      // 15d: pop2
      // 15e: ldc2_w 2877959338435491947
      // 161: lload 5
      // 163: pop2
      // 164: pop2
      // 165: checkcast java/lang/String
      // 168: invokeinterface org/rusherhack/client/api/render/font/IFontRenderer.drawString (Ljava/lang/String;DDI)D 7
      // 16d: pop2
      // 16e: dload 9
      // 170: aload 8
      // 172: ldc2_w 2881340361662811179
      // 175: lload 5
      // 177: invokedynamic Ñ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: dcmpl
      // 17d: iload 7
      // 17f: ifeq 1c4
      // 182: ifle 4df
      // 185: goto 193
      // 188: ldc2_w 2877881966435695235
      // 18b: lload 5
      // 18d: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: athrow
      // 193: aload 8
      // 195: iload 7
      // 197: ifeq 4e1
      // 19a: goto 1a8
      // 19d: ldc2_w 2877881966435695235
      // 1a0: lload 5
      // 1a2: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: athrow
      // 1a8: dload 1
      // 1a9: dload 3
      // 1aa: ldc2_w 2881462304709881003
      // 1ad: lload 5
      // 1af: pop2
      // 1b0: pop2
      // 1b1: invokeinterface org/rusherhack/client/api/ui/panel/IPanelItem.isHovered (DD)Z 5
      // 1b6: goto 1c4
      // 1b9: ldc2_w 2877881966435695235
      // 1bc: lload 5
      // 1be: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: athrow
      // 1c4: ifeq 4df
      // 1c7: aload 8
      // 1c9: dup
      // 1ca: dup
      // 1cb: ldc2_w 2881582299515441633
      // 1ce: lload 5
      // 1d0: invokedynamic Ë (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d5: bipush 4
      // 1d6: bipush 5
      // 1d7: ixor
      // 1d8: dup
      // 1d9: dup
      // 1da: pop2
      // 1db: iadd
      // 1dc: ldc2_w 2881582299515441633
      // 1df: lload 5
      // 1e1: invokedynamic ª (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: ldc2_w 2881582299515441633
      // 1e9: lload 5
      // 1eb: invokedynamic Ë (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: i2d
      // 1f1: ldc2_w 2878058811093560900
      // 1f4: lload 5
      // 1f6: pop2
      // 1f7: pop2
      // 1f8: invokestatic net/minecraft/class_310.method_1551 ()Lnet/minecraft/class_310;
      // 1fb: ldc2_w 2878844065831569793
      // 1fe: lload 5
      // 200: pop2
      // 201: pop2
      // 202: invokevirtual net/minecraft/class_310.method_47599 ()I
      // 205: i2d
      // 206: ldc2_w 1.5
      // 209: ddiv
      // 20a: dcmpl
      // 20b: iload 7
      // 20d: ifeq 249
      // 210: goto 21e
      // 213: ldc2_w 2877881966435695235
      // 216: lload 5
      // 218: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d: athrow
      // 21e: ifle 50f
      // 221: goto 22f
      // 224: ldc2_w 2877881966435695235
      // 227: lload 5
      // 229: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: athrow
      // 22f: aload 8
      // 231: ldc2_w 2881680960174480281
      // 234: lload 5
      // 236: invokedynamic Ë (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23b: goto 249
      // 23e: ldc2_w 2877881966435695235
      // 241: lload 5
      // 243: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 248: athrow
      // 249: iload 7
      // 24b: ifeq 3b8
      // 24e: ifeq 398
      // 251: goto 25f
      // 254: ldc2_w 2877881966435695235
      // 257: lload 5
      // 259: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25e: athrow
      // 25f: dload 9
      // 261: aload 8
      // 263: ldc2_w 2878893849715830447
      // 266: lload 5
      // 268: invokedynamic Ë (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: dsub
      // 26e: dload 9
      // 270: dcmpl
      // 271: iload 7
      // 273: ifeq 325
      // 276: goto 284
      // 279: ldc2_w 2877881966435695235
      // 27c: lload 5
      // 27e: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 283: athrow
      // 284: iflt 2ff
      // 287: goto 295
      // 28a: ldc2_w 2877881966435695235
      // 28d: lload 5
      // 28f: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 294: athrow
      // 295: ldc2_w 2881802551950908282
      // 298: lload 5
      // 29a: pop2
      // 29b: pop2
      // 29c: invokestatic java/lang/System.currentTimeMillis ()J
      // 29f: aload 8
      // 2a1: ldc2_w 2881235397550796882
      // 2a4: lload 5
      // 2a6: invokedynamic Ë (Ljava/lang/Object;JJ)J bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ab: lsub
      // 2ac: sipush 23381
      // 2af: ldc2_w 6090463324343170455
      // 2b2: lload 5
      // 2b4: lxor
      // 2b5: invokedynamic h (IJ)J bsm=org/rusherhack/client/impl/C_A80DA6.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ba: lcmp
      // 2bb: iload 7
      // 2bd: ifeq 325
      // 2c0: goto 2ce
      // 2c3: ldc2_w 2877881966435695235
      // 2c6: lload 5
      // 2c8: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cd: athrow
      // 2ce: ifle 2ff
      // 2d1: goto 2df
      // 2d4: ldc2_w 2877881966435695235
      // 2d7: lload 5
      // 2d9: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2de: athrow
      // 2df: aload 8
      // 2e1: bipush 3
      // 2e2: bipush 2
      // 2e3: ishr
      // 2e4: bipush 1
      // 2e5: dup
      // 2e6: pop2
      // 2e7: ldc2_w 2881680960174480281
      // 2ea: lload 5
      // 2ec: invokedynamic ª (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f1: goto 2ff
      // 2f4: ldc2_w 2877881966435695235
      // 2f7: lload 5
      // 2f9: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fe: athrow
      // 2ff: ldc2_w 2881802551950908282
      // 302: lload 5
      // 304: pop2
      // 305: pop2
      // 306: invokestatic java/lang/System.currentTimeMillis ()J
      // 309: aload 8
      // 30b: ldc2_w 2881235397550796882
      // 30e: lload 5
      // 310: invokedynamic Ë (Ljava/lang/Object;JJ)J bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 315: lsub
      // 316: sipush 12775
      // 319: ldc2_w 7381460383742926630
      // 31c: lload 5
      // 31e: lxor
      // 31f: invokedynamic h (IJ)J bsm=org/rusherhack/client/impl/C_A80DA6.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 324: lcmp
      // 325: iload 7
      // 327: ifeq 35b
      // 32a: ifle 50f
      // 32d: goto 33b
      // 330: ldc2_w 2877881966435695235
      // 333: lload 5
      // 335: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33a: athrow
      // 33b: dload 9
      // 33d: aload 8
      // 33f: ldc2_w 2878893849715830447
      // 342: lload 5
      // 344: invokedynamic Ë (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 349: dsub
      // 34a: dload 9
      // 34c: dcmpg
      // 34d: goto 35b
      // 350: ldc2_w 2877881966435695235
      // 353: lload 5
      // 355: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35a: athrow
      // 35b: ifge 50f
      // 35e: aload 8
      // 360: dup
      // 361: ldc2_w 2881802551950908282
      // 364: lload 5
      // 366: pop2
      // 367: pop2
      // 368: invokestatic java/lang/System.currentTimeMillis ()J
      // 36b: ldc2_w 2881235397550796882
      // 36e: lload 5
      // 370: invokedynamic ª (Ljava/lang/Object;JJJ)V bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 375: dup
      // 376: ldc2_w 2878893849715830447
      // 379: lload 5
      // 37b: invokedynamic Ë (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 380: dconst_1
      // 381: dsub
      // 382: ldc2_w 2878893849715830447
      // 385: lload 5
      // 387: invokedynamic ª (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38c: return
      // 38d: ldc2_w 2877881966435695235
      // 390: lload 5
      // 392: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 397: athrow
      // 398: dload 9
      // 39a: ldc2_w 4.0
      // 39d: dadd
      // 39e: aload 8
      // 3a0: ldc2_w 2878893849715830447
      // 3a3: lload 5
      // 3a5: invokedynamic Ë (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3aa: dsub
      // 3ab: aload 8
      // 3ad: ldc2_w 2881340361662811179
      // 3b0: lload 5
      // 3b2: invokedynamic Ñ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b7: dcmpg
      // 3b8: iload 7
      // 3ba: ifeq 45e
      // 3bd: ifgt 438
      // 3c0: goto 3ce
      // 3c3: ldc2_w 2877881966435695235
      // 3c6: lload 5
      // 3c8: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cd: athrow
      // 3ce: ldc2_w 2881802551950908282
      // 3d1: lload 5
      // 3d3: pop2
      // 3d4: pop2
      // 3d5: invokestatic java/lang/System.currentTimeMillis ()J
      // 3d8: aload 8
      // 3da: ldc2_w 2881235397550796882
      // 3dd: lload 5
      // 3df: invokedynamic Ë (Ljava/lang/Object;JJ)J bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e4: lsub
      // 3e5: sipush 23949
      // 3e8: ldc2_w 4148181866178147149
      // 3eb: lload 5
      // 3ed: lxor
      // 3ee: invokedynamic h (IJ)J bsm=org/rusherhack/client/impl/C_A80DA6.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f3: lcmp
      // 3f4: iload 7
      // 3f6: ifeq 45e
      // 3f9: goto 407
      // 3fc: ldc2_w 2877881966435695235
      // 3ff: lload 5
      // 401: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 406: athrow
      // 407: ifle 438
      // 40a: goto 418
      // 40d: ldc2_w 2877881966435695235
      // 410: lload 5
      // 412: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 417: athrow
      // 418: aload 8
      // 41a: bipush 3
      // 41b: bipush 5
      // 41c: iand
      // 41d: dup
      // 41e: dup
      // 41f: pop2
      // 420: ldc2_w 2881680960174480281
      // 423: lload 5
      // 425: invokedynamic ª (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42a: goto 438
      // 42d: ldc2_w 2877881966435695235
      // 430: lload 5
      // 432: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 437: athrow
      // 438: ldc2_w 2881802551950908282
      // 43b: lload 5
      // 43d: pop2
      // 43e: pop2
      // 43f: invokestatic java/lang/System.currentTimeMillis ()J
      // 442: aload 8
      // 444: ldc2_w 2881235397550796882
      // 447: lload 5
      // 449: invokedynamic Ë (Ljava/lang/Object;JJ)J bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44e: lsub
      // 44f: sipush 1035
      // 452: ldc2_w 4039567729160366792
      // 455: lload 5
      // 457: lxor
      // 458: invokedynamic h (IJ)J bsm=org/rusherhack/client/impl/C_A80DA6.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45d: lcmp
      // 45e: iload 7
      // 460: ifeq 4a2
      // 463: ifle 50f
      // 466: goto 474
      // 469: ldc2_w 2877881966435695235
      // 46c: lload 5
      // 46e: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 473: athrow
      // 474: dload 9
      // 476: aload 8
      // 478: ldc2_w 2878893849715830447
      // 47b: lload 5
      // 47d: invokedynamic Ë (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 482: dsub
      // 483: ldc2_w 4.0
      // 486: dadd
      // 487: aload 8
      // 489: ldc2_w 2881340361662811179
      // 48c: lload 5
      // 48e: invokedynamic Ñ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 493: dcmpl
      // 494: goto 4a2
      // 497: ldc2_w 2877881966435695235
      // 49a: lload 5
      // 49c: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a1: athrow
      // 4a2: ifle 50f
      // 4a5: aload 8
      // 4a7: dup
      // 4a8: ldc2_w 2881802551950908282
      // 4ab: lload 5
      // 4ad: pop2
      // 4ae: pop2
      // 4af: invokestatic java/lang/System.currentTimeMillis ()J
      // 4b2: ldc2_w 2881235397550796882
      // 4b5: lload 5
      // 4b7: invokedynamic ª (Ljava/lang/Object;JJJ)V bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bc: dup
      // 4bd: ldc2_w 2878893849715830447
      // 4c0: lload 5
      // 4c2: invokedynamic Ë (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c7: dconst_1
      // 4c8: dadd
      // 4c9: ldc2_w 2878893849715830447
      // 4cc: lload 5
      // 4ce: invokedynamic ª (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d3: return
      // 4d4: ldc2_w 2877881966435695235
      // 4d7: lload 5
      // 4d9: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4de: athrow
      // 4df: aload 8
      // 4e1: bipush 3
      // 4e2: bipush 3
      // 4e3: ixor
      // 4e4: dconst_0
      // 4e5: aload 8
      // 4e7: dup_x2
      // 4e8: bipush 3
      // 4e9: bipush 2
      // 4ea: ishr
      // 4eb: bipush 1
      // 4ec: dup
      // 4ed: pop2
      // 4ee: ldc2_w 2881582299515441633
      // 4f1: lload 5
      // 4f3: invokedynamic ª (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f8: ldc2_w 2878893849715830447
      // 4fb: lload 5
      // 4fd: invokedynamic ª (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 502: bipush 1
      // 503: dup
      // 504: pop2
      // 505: ldc2_w 2881680960174480281
      // 508: lload 5
      // 50a: invokedynamic ª (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50f: iload 7
      // 511: ifne 549
      // 514: ldc2_w 2881938602654752983
      // 517: lload 5
      // 519: pop2
      // 51a: pop2
      // 51b: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 51e: ifeq 53e
      // 521: goto 52f
      // 524: ldc2_w 2877881966435695235
      // 527: lload 5
      // 529: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52e: athrow
      // 52f: bipush 0
      // 530: goto 53f
      // 533: ldc2_w 2877881966435695235
      // 536: lload 5
      // 538: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A80DA6.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53d: athrow
      // 53e: bipush 1
      // 53f: ldc2_w 2877801404150811124
      // 542: lload 5
      // 544: pop2
      // 545: pop2
      // 546: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 549: return
   }

   public String Ъ() {
      return "";
   }

   public C_A80DA6(PanelBase<?> var1, C_007646 var2, T var3) {
      long var4 = i ^ 51501715155111L;
      long var11 = 5045742653250451863L;
      int var12 = C_254901.Ȁ();
      int var10009 = 2 & 5;
      super(var1, var2, var3);
      boolean var10011 = true;
      long var10010 = 5045262873024573464L;
      this.ȑ = var10009;
      long var10008 = 5047078035756224342L;
      this.ΐ = 0.0;
      long var10006 = 5046010878158862979L;
      var10006 = System.currentTimeMillis();
      long var10007 = 5045443748741812651L;
      this.з = var10006;
      this.ƀ = (T)var3;
      long var10003 = 5046268165361881393L;
      List var10002 = var3.getSubSettings();
      var10003 = 5045889638328290749L;
      this.ы(var10002);
      int var6 = var12;

      try {
         var11 = 5046314956434878712L;
         if (Setting.ԉ()) {
            var6++;
            long var14 = 5046406356596999145L;
            C_254901.Ɍ(var6);
         }
      } catch (class_151 var7) {
         long var10001 = 5046699449679977338L;
         throw f(var7);
      }
   }

   @Override
   public boolean ф() {
      int var10002 = 3 >> 1;
      return (boolean)(3 >> 1);
   }

   @Override
   public String Қ() {
      long var1 = i ^ 9952101478811L;
      long var10001 = -6974801080696035544L;
      var10001 = -6973181712171960685L;
      return this.ƀ.getDisplayName();
   }

   static {
      i();
      long var0 = i ^ 73534392449698L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[4];
      int var5 = 0;
      String var6 = "®zlócßõ\u0013L]\u001e¦×\\î\u0097";
      int var7 = "®zlócßõ\u0013L]\u001e¦×\\î\u0097".length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = ((long)var9[0] & 255L) << 56
            | ((long)var9[1] & 255L) << 48
            | ((long)var9[2] & 255L) << 40
            | ((long)var9[3] & 255L) << 32
            | ((long)var9[4] & 255L) << 24
            | ((long)var9[5] & 255L) << 16
            | ((long)var9[6] & 255L) << 8
            | (long)var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
            byte[] var12 = var2.doFinal(
               new byte[]{
                  (byte)((int)(var10 >>> 56)),
                  (byte)((int)(var10 >>> 48)),
                  (byte)((int)(var10 >>> 40)),
                  (byte)((int)(var10 >>> 32)),
                  (byte)((int)(var10 >>> 24)),
                  (byte)((int)(var10 >>> 16)),
                  (byte)((int)(var10 >>> 8)),
                  (byte)((int)var10)
               }
            );
            long var21 = ((long)var12[0] & 255L) << 56
               | ((long)var12[1] & 255L) << 48
               | ((long)var12[2] & 255L) << 40
               | ((long)var12[3] & 255L) << 32
               | ((long)var12[4] & 255L) << 24
               | ((long)var12[5] & 255L) << 16
               | ((long)var12[6] & 255L) << 8
               | (long)var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     u = var8;
                     v = new Long[4];
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "¨½\u0098S\u0015mCäÑ¡\u0005g(Ãþ\u008f";
                  var7 = "¨½\u0098S\u0015mCäÑ¡\u0005g(Ãþ\u008f".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = ((long)var9[0] & 255L) << 56
               | ((long)var9[1] & 255L) << 48
               | ((long)var9[2] & 255L) << 40
               | ((long)var9[3] & 255L) << 32
               | ((long)var9[4] & 255L) << 24
               | ((long)var9[5] & 255L) << 16
               | ((long)var9[6] & 255L) << 8
               | (long)var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static class_151 f(class_151 var0) {
      return var0;
   }

   private static long c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 2356;
      if (v[var3] == null) {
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
         long var5 = u[var3];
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
         Object[] var9 = (Object[])w.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               w.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_A80DA6", var14);
         }

         long var15 = ((long)var10[0] & 255L) << 56
            | ((long)var10[1] & 255L) << 48
            | ((long)var10[2] & 255L) << 40
            | ((long)var10[3] & 255L) << 32
            | ((long)var10[4] & 255L) << 24
            | ((long)var10[5] & 255L) << 16
            | ((long)var10[6] & 255L) << 8
            | (long)var10[7] & 255L;
         v[var3] = var15;
      }

      return v[var3];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_A80DA6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (Q[var4] != null) {
         return var4;
      } else {
         Object var5 = P[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 6;
               case 1 -> 5;
               case 2 -> 49;
               case 3 -> 41;
               case 4 -> 11;
               case 5 -> 53;
               case 6 -> 48;
               case 7 -> 28;
               case 8 -> 23;
               case 9 -> 61;
               case 10 -> 42;
               case 11 -> 45;
               case 12 -> 2;
               case 13 -> 29;
               case 14 -> 0;
               case 15 -> 7;
               case 16 -> 52;
               case 17 -> 17;
               case 18 -> 55;
               case 19 -> 34;
               case 20 -> 51;
               case 21 -> 18;
               case 22 -> 12;
               case 23 -> 38;
               case 24 -> 20;
               case 25 -> 44;
               case 26 -> 25;
               case 27 -> 24;
               case 28 -> 62;
               case 29 -> 43;
               case 30 -> 8;
               case 31 -> 32;
               case 32 -> 37;
               case 33 -> 40;
               case 34 -> 19;
               case 35 -> 57;
               case 36 -> 4;
               case 37 -> 58;
               case 38 -> 36;
               case 39 -> 26;
               case 40 -> 21;
               case 41 -> 59;
               case 42 -> 27;
               case 43 -> 22;
               case 44 -> 63;
               case 45 -> 31;
               case 46 -> 14;
               case 47 -> 3;
               case 48 -> 54;
               case 49 -> 16;
               case 50 -> 9;
               case 51 -> 33;
               case 52 -> 35;
               case 53 -> 50;
               case 54 -> 15;
               case 55 -> 1;
               case 56 -> 30;
               case 57 -> 39;
               case 58 -> 10;
               case 59 -> 47;
               case 60 -> 46;
               case 61 -> 60;
               case 62 -> 56;
               default -> 13;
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

            Q[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void i() {
      P[0] = "$t7s\u0004X8n5/\u001eL(m~>\u0019_.(#8\u0002Y\"h7s%H?r93\u0011";
      P[1] = boolean.class;
      Q[1] = "java/lang/Boolean";
      P[2] = "p%G\u0018\u0016J{*VWk_i0T\u0014";
      P[3] = long.class;
      Q[3] = "java/lang/Long";
      P[4] = "[VH\u001b\u0010RE^RTrNBC";
      P[5] = "q<PoRrm&R3Hf}%\u0019\"Ln{ CoIjn\"\u0019ѐ";
      P[6] = int.class;
      Q[6] = "java/lang/Integer";
      P[7] = "7/xj|,+5z6f8;61'b0=3kjg4(11Ց";
      P[8] = void.class;
      Q[8] = "java/lang/Void";
      P[9] = "z\"\u001a;\tdf8\u0018g\u0013pv;Sv\u0017xp>\t;\u0012|e<SԔ";
      P[10] = double.class;
      Q[10] = "java/lang/Double";
      P[11] = "I\b^a\u0004uI\bI=\bzSCI#\boT2\u001bzX";
      P[12] = "hq@T=\u0019c~Q\u001b@\u0001pyXR";
      P[13] = "])2f',A30:=8Q0{+90W5!f4)[u !{)S50${\tS50$\u001c-W6\u0017)&<";
      P[14] = "S\u0012\u0010z7\u0011O\b\u0012&-\u0005_\u000bY7)\rY\u000e\u0003z$\u0014UN\u0002=k\u0014]\u000e\u00128k4]\u000e\u00128\u0007\u0005O\u0005";
      P[15] = ",/k\u00199k1:3;xf)<";
      P[16] = "\f2\u000355q\u0010(\u0001i/e\u0000+Jx+m\u0006.\u00105&t\nn\u0016~)`\u00062J}(j\u0017n-](j\u0017\u0012\u0001u#a\u0011%\u0016";
      P[17] = "\u0003\u001dW,%o\u0003\u001d@p)`\u0019V@n)u\u001e'\u00103x";
      P[18] = "9i\u0019JK!%s\u001b\u0016Q55pP\u0007U=3u\nJP9&wPĹ";
      P[19] = "n7\u0005!@}r-\u0007}Zib.Ll^ad+\u0016!Sxhk\u0017f\u001cx`+\u0007c\u001cAQ$\fj^Au \u000f";
      P[20] = "=z]6\u0003Y6uLybW=~H#";
      P[21] = "\u0001a\u000byMt\u001b%]y6\u007f\u0006#?uLq\r0;hZl\u000b_Tt\faPd\u001adPjk`\u0005m\u000e}Q<\u0016r_\u0010";
      P[22] = "zl9;\u001b\u00038a*%fΥD52%^P~i!:\u000f";
      P[23] = "\t99\u0001B7\u001a>wJ3;\u000f~g\u001d_\t^=:K\u0002^^l\u007f\u0014\\&R}n\u00153";
      P[24] = "^c\u001a\u007fME\u001cn\ta0\u0015`:\u0016dS\u0005\u001bw@zQ{_c\u0011fN\u0000\u00125\u000fd0";
      P[25] = "\u0012]14%\u0010\u000b\u001ev\nƸrK^*p>\t\u0013\n26\\LIYxl0O\u0000Z-\n";
      P[26] = "^\u001eHKvOM\u0019\u0006\u0000\u0007CXY\u0016Wkq\f\u0018K\t\u0007M\u000e\u001b\rAn^\tUF0";
      P[27] = "V\u001c[FF\u007fLX\rF=wFKKmAa]D[6\rf\u0006S\u000f\rCvZX4\t\\\u007f\u0004O\u000eUO`U\"\u000bWY#Q\u0018WDFr<\u001eZNStD\u0012K_R\u001b\u0003CP\u000eP!_PO_=";
      P[28] = ",\u0010h\u000f'\u0018+\u000bv\u0003Fɥ\u0017Ub\u001d(NoYs\f)!)R0T M*\u001b3\u0001F";
      P[29] = "wh.W*\u000fn+iiՒm.k5\u00131\u0016v?-US";
      P[30] = "i\u007f9Nge+r*P\u001aѹW).\u000ek`lg>R`[";
      P[31] = "\u001b,\u001c\u0012\u0013'Y!\u000f\fnƑ%*N\u0010P`G3\rW";
      P[32] = "d\\\u0011m%\u001e;\u001a\u0011>\u0019\u000f8\u001f0k\u007f\r1cYsvY9\u0019\bnf\rU";
      P[33] = "_\u0012iD#i\u0016\u000bd[M;\u001b\u0010}Y+,:\u000bbY\b1\u0002\u000efOMj\u0005P=Q)!\u0017\th4";
      P[34] = "<5\bfQZ%vOXGU V\r2sU q\u0011>GC\\6\u001dgA\u0007e=\u0015eJ8";
      P[35] = "9bWXtr !\u0010fϖ\u0010`aL\u001cok85TZ\r";
      P[36] = "t\u0019\u0018\fg\tmZ_2q\u0006hm\u0001If\u000f}P&[{\u0006\u0014\u0011\u001d\boP/_\rTdk";
      P[37] = "HQfC0COJxOQɲs\u0014lQ?\u0015\u000b\u0018}@>z";
      P[38] = "B\f!\u007fr\u0019YM,8\u000f\u0019F\b\u000bLEv\u0017\u001a)m`\u000e\u001b\u000b8l\u000f";
      P[39] = "M\u0005\u001aU\u001e<LV\u0005B|фp\u0006\r\f\u00158I\r\u0005\u000e\u001e\u0007N\u0006\\\u0002\u001akMO_W|";
      P[40] = "iO\u0004\u001dy\tr\u000e\tZ\u0004\"Ax4=S)Z~%am\u001epK\t\u000ev_}\f";
      P[41] = "<lgkx4~atu\u0005е\u00020n+?of{|rj";
      P[42] = "\u0002{\u001cOybSf\f\u001b\u0015w^v=\u0011sdig\u0015\u001axb^ps\u001c+wCq\u0017\u0006o!C\n";
      P[43] = "1\u000b\t\u001d>)dWOBE40KoB)'=7\u000fB!c0\rSQ>2]";
      P[44] = "\u0011gItBTSjZj?ɳ/=MvQ\u0005W1\\gP";
      P[45] = "\f-+\u001a~1\f'#D\u0006<\u001b\u0007u^k'\r+\u0012\u001fg9X*(Ct&\tG-Abe\r}qR}4`~)C|?\u001b&}[:]";
      P[46] = "cE\u0017zL\u0006!H\u0004d1I]\u001aFcKZ&B\u0012{\r";
      P[47] = "g\f\u0004\u0015)-)\u001cX\u001e\u0012w,;Z\rtuWH\u0005\u0007ht,\u0010Q\u001f.\u0016";
      P[48] = "o2\u0018) \u0003-?\u000b7]үQd\u000fi,\u0006j*\u001f5'=";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = P[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(Q[var4]);
            P[var4] = var5;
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
      Object var5 = P[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = Q[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               P[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     P[var4] = var13;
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
               var12 = D(1447668337685874L, 0L);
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
      Object var5 = P[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = Q[var4];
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
               P[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(1447668337685874L, 0L);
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
                     P[var4] = var19;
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
               var23 = D(1447668337685874L, 0L);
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
         if (var8 != 203 && var8 != 170 && var8 != 244 && var8 != 207) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 209) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 206) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 203) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 170) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 244) {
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

   private static CallSite k(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_A80DA6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
