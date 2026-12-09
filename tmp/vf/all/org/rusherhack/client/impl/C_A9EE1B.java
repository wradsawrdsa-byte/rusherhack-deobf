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
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.content.component.CheckBoxComponent;
import org.rusherhack.client.api.ui.window.content.component.ComboBoxComponent;
import org.rusherhack.client.api.ui.window.content.component.TextFieldComponent;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.local.LocalAccess;

public final class C_A9EE1B extends WindowContentHandlerBase {
   private final C_8137F7 ɗ;
   private static final long b = C_D10D50.a(1886900348212175432L, -5932482528435632430L, MethodHandles.lookup().lookupClass()).a(281270001333165L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] h = new Object[94];
   private static final String[] i = new String[94];

   @Override
   public void renderTextField(TextFieldComponent param1, double param2, double param4, WindowView param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_A9EE1B.b J
      // 003: ldc2_w 126506342669001
      // 006: lxor
      // 007: lstore 7
      // 009: aload 0
      // 00a: aload 1
      // 00b: astore 0
      // 00c: astore 1
      // 00d: ldc2_w 1781569609582937956
      // 010: lload 7
      // 012: pop2
      // 013: pop2
      // 014: invokestatic org/rusherhack/client/impl/C_964CFF.Ǧ ()I
      // 017: aload 6
      // 019: dup
      // 01a: ldc2_w 1782763336444410410
      // 01d: lload 7
      // 01f: pop2
      // 020: pop2
      // 021: invokevirtual org/rusherhack/client/api/ui/window/content/WindowContent.getRenderer ()Lorg/rusherhack/client/api/render/IRenderer2D;
      // 024: astore 10
      // 026: ldc2_w 1774524101771964950
      // 029: lload 7
      // 02b: pop2
      // 02c: pop2
      // 02d: invokevirtual org/rusherhack/client/api/ui/window/content/WindowContent.getFontRenderer ()Lorg/rusherhack/client/api/render/font/IFontRenderer;
      // 030: pop
      // 031: istore 9
      // 033: aload 0
      // 034: dup
      // 035: dup2
      // 036: aload 1
      // 037: aload 0
      // 038: dup_x2
      // 039: dload 2
      // 03a: dload 4
      // 03c: ldc2_w 1781779722864597799
      // 03f: lload 7
      // 041: pop2
      // 042: pop2
      // 043: invokevirtual org/rusherhack/client/api/ui/window/content/WindowContent.isHovered (DD)Z
      // 046: pop
      // 047: ldc2_w 1775122109470109780
      // 04a: lload 7
      // 04c: pop2
      // 04d: pop2
      // 04e: getfield org/rusherhack/client/impl/C_A9EE1B.ɗ Lorg/rusherhack/client/impl/C_8137F7;
      // 051: aload 0
      // 052: ldc2_w 1782003665930019040
      // 055: lload 7
      // 057: pop2
      // 058: pop2
      // 059: invokevirtual org/rusherhack/client/api/ui/window/content/WindowContent.getWindow ()Lorg/rusherhack/client/api/feature/window/Window;
      // 05c: ldc2_w 1781523953733185076
      // 05f: lload 7
      // 061: pop2
      // 062: pop2
      // 063: checkcast org/rusherhack/client/api/feature/window/Window
      // 066: invokevirtual org/rusherhack/client/api/ui/window/WindowHandlerBase.getWindowColor (Lorg/rusherhack/client/api/feature/window/Window;)Ljava/awt/Color;
      // 069: astore 11
      // 06b: ldc2_w 1775923701517440125
      // 06e: lload 7
      // 070: pop2
      // 071: pop2
      // 072: invokevirtual org/rusherhack/client/api/ui/window/content/WindowContent.getX ()D
      // 075: dstore 12
      // 077: ldc2_w 1777750620827871531
      // 07a: lload 7
      // 07c: pop2
      // 07d: pop2
      // 07e: invokevirtual org/rusherhack/client/api/ui/window/content/WindowContent.getY ()D
      // 081: dstore 14
      // 083: ldc2_w 1774432627506909942
      // 086: lload 7
      // 088: pop2
      // 089: pop2
      // 08a: invokevirtual org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.getWidth ()D
      // 08d: dstore 16
      // 08f: ldc2_w 1782845928699749055
      // 092: lload 7
      // 094: pop2
      // 095: pop2
      // 096: invokevirtual org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.getHeight ()D
      // 099: dstore 18
      // 09b: aload 10
      // 09d: dload 12
      // 09f: dload 14
      // 0a1: dload 16
      // 0a3: dload 18
      // 0a5: ldc2_w 1775258843300678914
      // 0a8: lload 7
      // 0aa: pop2
      // 0ab: pop2
      // 0ac: getstatic java/awt/Color.LIGHT_GRAY Ljava/awt/Color;
      // 0af: ldc2_w 1781662849364524323
      // 0b2: lload 7
      // 0b4: pop2
      // 0b5: pop2
      // 0b6: invokevirtual java/awt/Color.getRGB ()I
      // 0b9: ldc 0.1
      // 0bb: ldc2_w 1782462072887530891
      // 0be: lload 7
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: invokestatic org/rusherhack/core/utils/ColorUtils.transparency (IF)I
      // 0c5: ldc2_w 1774914914480275212
      // 0c8: lload 7
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: invokeinterface org/rusherhack/client/api/render/IRenderer2D.drawRectangle (DDDDI)V 10
      // 0d1: iload 9
      // 0d3: ifeq 129
      // 0d6: ldc2_w 1775060670269849989
      // 0d9: lload 7
      // 0db: pop2
      // 0dc: pop2
      // 0dd: invokevirtual org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.isFocused ()Z
      // 0e0: ifeq 128
      // 0e3: goto 0f4
      // 0e6: ldc2_w 1775825965033889932
      // 0e9: lload 7
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: checkcast net/minecraft/class_151
      // 0f0: invokestatic org/rusherhack/client/impl/C_A9EE1B.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f3: athrow
      // 0f4: aload 10
      // 0f6: dload 12
      // 0f8: dload 14
      // 0fa: dload 16
      // 0fc: dload 18
      // 0fe: fconst_1
      // 0ff: aload 11
      // 101: ldc2_w 1781662849364524323
      // 104: lload 7
      // 106: pop2
      // 107: pop2
      // 108: invokevirtual java/awt/Color.getRGB ()I
      // 10b: ldc2_w 1775376323641632325
      // 10e: lload 7
      // 110: pop2
      // 111: pop2
      // 112: invokeinterface org/rusherhack/client/api/render/IRenderer2D.drawRectangleOutline (DDDDFI)V 11
      // 117: goto 128
      // 11a: ldc2_w 1775825965033889932
      // 11d: lload 7
      // 11f: pop2
      // 120: pop2
      // 121: checkcast net/minecraft/class_151
      // 124: invokestatic org/rusherhack/client/impl/C_A9EE1B.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 127: athrow
      // 128: aload 0
      // 129: dload 2
      // 12a: dload 4
      // 12c: aload 6
      // 12e: ldc2_w 1775044196063478516
      // 131: lload 7
      // 133: pop2
      // 134: pop2
      // 135: checkcast org/rusherhack/client/api/ui/window/view/WindowView
      // 138: invokevirtual org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.renderContent (DDLorg/rusherhack/client/api/ui/window/view/WindowView;)V
      // 13b: return
   }

   @Override
   public void renderButton(ButtonComponent param1, double param2, double param4, WindowView param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_A9EE1B.b J
      // 003: ldc2_w 44229041427286
      // 006: lxor
      // 007: lstore 7
      // 009: aload 0
      // 00a: aload 1
      // 00b: astore 0
      // 00c: astore 1
      // 00d: ldc2_w 5847417419588620027
      // 010: lload 7
      // 012: invokedynamic h (JJ)I bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 017: aload 6
      // 019: dup
      // 01a: ldc2_w 5846515609374536629
      // 01d: lload 7
      // 01f: invokedynamic o (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer2D; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: astore 6
      // 026: ldc2_w 5854463408508566409
      // 029: lload 7
      // 02b: invokedynamic o (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: astore 10
      // 032: istore 9
      // 034: aload 0
      // 035: ldc2_w 5846803187538870735
      // 038: lload 7
      // 03a: invokedynamic o (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: iload 9
      // 041: ifeq 09c
      // 044: ifeq 09b
      // 047: goto 055
      // 04a: ldc2_w 5853091241391221011
      // 04d: lload 7
      // 04f: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: athrow
      // 055: aload 0
      // 056: dload 2
      // 057: dload 4
      // 059: ldc2_w 5847216034217906872
      // 05c: lload 7
      // 05e: invokedynamic o (Ljava/lang/Object;DDJJ)Z bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: iload 9
      // 065: ifeq 09c
      // 068: goto 076
      // 06b: ldc2_w 5853091241391221011
      // 06e: lload 7
      // 070: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: athrow
      // 076: ifeq 09b
      // 079: goto 087
      // 07c: ldc2_w 5853091241391221011
      // 07f: lload 7
      // 081: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: athrow
      // 087: bipush 3
      // 088: bipush 5
      // 089: iand
      // 08a: dup
      // 08b: dup
      // 08c: pop2
      // 08d: goto 09f
      // 090: ldc2_w 5853091241391221011
      // 093: lload 7
      // 095: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: athrow
      // 09b: bipush 0
      // 09c: bipush 1
      // 09d: dup
      // 09e: pop2
      // 09f: istore 11
      // 0a1: iload 11
      // 0a3: iload 9
      // 0a5: ifeq 0e3
      // 0a8: ifne 0d8
      // 0ab: goto 0b9
      // 0ae: ldc2_w 5853091241391221011
      // 0b1: lload 7
      // 0b3: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: athrow
      // 0b9: aload 0
      // 0ba: bipush 3
      // 0bb: bipush 4
      // 0bc: iand
      // 0bd: bipush 1
      // 0be: dup
      // 0bf: pop2
      // 0c0: ldc2_w 5853440224551500582
      // 0c3: lload 7
      // 0c5: invokedynamic o (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: goto 0d8
      // 0cd: ldc2_w 5853091241391221011
      // 0d0: lload 7
      // 0d2: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: athrow
      // 0d8: aload 0
      // 0d9: ldc2_w 5846803187538870735
      // 0dc: lload 7
      // 0de: invokedynamic o (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: iload 9
      // 0e5: ifeq 13a
      // 0e8: ifeq 128
      // 0eb: goto 0f9
      // 0ee: ldc2_w 5853091241391221011
      // 0f1: lload 7
      // 0f3: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: athrow
      // 0f9: aload 0
      // 0fa: ldc2_w 5853161390562929332
      // 0fd: lload 7
      // 0ff: invokedynamic o (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: iload 9
      // 106: ifeq 13e
      // 109: goto 117
      // 10c: ldc2_w 5853091241391221011
      // 10f: lload 7
      // 111: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: athrow
      // 117: ifeq 13d
      // 11a: goto 128
      // 11d: ldc2_w 5853091241391221011
      // 120: lload 7
      // 122: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: athrow
      // 128: bipush 1
      // 129: dup
      // 12a: dup
      // 12b: pop2
      // 12c: goto 13a
      // 12f: ldc2_w 5853091241391221011
      // 132: lload 7
      // 134: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: athrow
      // 13a: goto 141
      // 13d: bipush 0
      // 13e: bipush 1
      // 13f: dup
      // 140: pop2
      // 141: istore 12
      // 143: aload 1
      // 144: ldc2_w 5854075952991582667
      // 147: lload 7
      // 149: invokedynamic H (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_8137F7; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: aload 0
      // 14f: ldc2_w 5847266418770553215
      // 152: lload 7
      // 154: invokedynamic o (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/feature/window/Window; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: ldc2_w 5847472971581351851
      // 15c: lload 7
      // 15e: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: astore 13
      // 165: aload 6
      // 167: aload 0
      // 168: dup
      // 169: dup2
      // 16a: ldc2_w 5852992890194927074
      // 16d: lload 7
      // 16f: invokedynamic o (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: dstore 2
      // 175: ldc2_w 5851457886927757492
      // 178: lload 7
      // 17a: invokedynamic o (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: dstore 4
      // 181: ldc2_w 5853342176836084122
      // 184: lload 7
      // 186: invokedynamic o (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: dstore 14
      // 18d: ldc2_w 5846717694691965441
      // 190: lload 7
      // 192: invokedynamic o (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: dstore 16
      // 199: dload 2
      // 19a: dload 4
      // 19c: dload 14
      // 19e: dload 16
      // 1a0: iload 11
      // 1a2: iload 9
      // 1a4: ifeq 1db
      // 1a7: ifeq 1da
      // 1aa: goto 1b8
      // 1ad: ldc2_w 5853091241391221011
      // 1b0: lload 7
      // 1b2: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: athrow
      // 1b8: ldc2_w 5847149291454918404
      // 1bb: lload 7
      // 1bd: invokedynamic À (JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: ldc2_w 5847616100685165756
      // 1c5: lload 7
      // 1c7: invokedynamic o (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: goto 1de
      // 1cf: ldc2_w 5853091241391221011
      // 1d2: lload 7
      // 1d4: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: athrow
      // 1da: bipush 0
      // 1db: bipush 1
      // 1dc: dup
      // 1dd: pop2
      // 1de: ldc 0.35
      // 1e0: ldc2_w 5846737712320683028
      // 1e3: lload 7
      // 1e5: invokedynamic h (IFJJ)I bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: ldc2_w 5854284252257187475
      // 1ed: lload 7
      // 1ef: invokedynamic o (Ljava/lang/Object;DDDDIJJ)V bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: aload 6
      // 1f6: dload 4
      // 1f8: dload 2
      // 1f9: dup2_x2
      // 1fa: dload 4
      // 1fc: dload 16
      // 1fe: dadd
      // 1ff: fconst_1
      // 200: iload 12
      // 202: iload 9
      // 204: ifeq 247
      // 207: aload 13
      // 209: swap
      // 20a: ifeq 24a
      // 20d: goto 21b
      // 210: ldc2_w 5853091241391221011
      // 213: lload 7
      // 215: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: athrow
      // 21b: ldc2_w 5854162525306462949
      // 21e: lload 7
      // 220: invokedynamic o (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: ldc2_w 5854162525306462949
      // 228: lload 7
      // 22a: invokedynamic o (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22f: ldc2_w 5847616100685165756
      // 232: lload 7
      // 234: invokedynamic o (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: goto 247
      // 23c: ldc2_w 5853091241391221011
      // 23f: lload 7
      // 241: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246: athrow
      // 247: goto 25e
      // 24a: ldc2_w 5852824264851874818
      // 24d: lload 7
      // 24f: invokedynamic o (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: ldc2_w 5847616100685165756
      // 257: lload 7
      // 259: invokedynamic o (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25e: ldc2_w 5853805558994247780
      // 261: lload 7
      // 263: invokedynamic o (Ljava/lang/Object;DDDDFIJJ)V bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 268: aload 6
      // 26a: dload 4
      // 26c: dload 2
      // 26d: dup2_x2
      // 26e: dload 14
      // 270: dadd
      // 271: dload 4
      // 273: fconst_1
      // 274: iload 12
      // 276: iload 9
      // 278: ifeq 2bb
      // 27b: aload 13
      // 27d: swap
      // 27e: ifeq 2be
      // 281: goto 28f
      // 284: ldc2_w 5853091241391221011
      // 287: lload 7
      // 289: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28e: athrow
      // 28f: ldc2_w 5854162525306462949
      // 292: lload 7
      // 294: invokedynamic o (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 299: ldc2_w 5854162525306462949
      // 29c: lload 7
      // 29e: invokedynamic o (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a3: ldc2_w 5847616100685165756
      // 2a6: lload 7
      // 2a8: invokedynamic o (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ad: goto 2bb
      // 2b0: ldc2_w 5853091241391221011
      // 2b3: lload 7
      // 2b5: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ba: athrow
      // 2bb: goto 2d2
      // 2be: ldc2_w 5852824264851874818
      // 2c1: lload 7
      // 2c3: invokedynamic o (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c8: ldc2_w 5847616100685165756
      // 2cb: lload 7
      // 2cd: invokedynamic o (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d2: ldc2_w 5853805558994247780
      // 2d5: lload 7
      // 2d7: invokedynamic o (Ljava/lang/Object;DDDDFIJJ)V bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dc: aload 6
      // 2de: dload 2
      // 2df: dload 14
      // 2e1: dadd
      // 2e2: dload 2
      // 2e3: dload 14
      // 2e5: dadd
      // 2e6: dload 4
      // 2e8: dup2_x2
      // 2e9: dload 16
      // 2eb: dadd
      // 2ec: fconst_1
      // 2ed: iload 12
      // 2ef: iload 9
      // 2f1: ifeq 32a
      // 2f4: aload 13
      // 2f6: swap
      // 2f7: ifeq 32d
      // 2fa: goto 308
      // 2fd: ldc2_w 5853091241391221011
      // 300: lload 7
      // 302: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 307: athrow
      // 308: ldc2_w 5852824264851874818
      // 30b: lload 7
      // 30d: invokedynamic o (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 312: ldc2_w 5847616100685165756
      // 315: lload 7
      // 317: invokedynamic o (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31c: goto 32a
      // 31f: ldc2_w 5853091241391221011
      // 322: lload 7
      // 324: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 329: athrow
      // 32a: goto 341
      // 32d: ldc2_w 5854162525306462949
      // 330: lload 7
      // 332: invokedynamic o (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 337: ldc2_w 5847616100685165756
      // 33a: lload 7
      // 33c: invokedynamic o (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 341: ldc2_w 5853805558994247780
      // 344: lload 7
      // 346: invokedynamic o (Ljava/lang/Object;DDDDFIJJ)V bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34b: aload 6
      // 34d: dload 4
      // 34f: dload 16
      // 351: dadd
      // 352: dload 2
      // 353: dup2_x2
      // 354: dload 14
      // 356: dadd
      // 357: dload 4
      // 359: dload 16
      // 35b: dadd
      // 35c: fconst_1
      // 35d: iload 12
      // 35f: iload 9
      // 361: ifeq 39a
      // 364: aload 13
      // 366: swap
      // 367: ifeq 39d
      // 36a: goto 378
      // 36d: ldc2_w 5853091241391221011
      // 370: lload 7
      // 372: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 377: athrow
      // 378: ldc2_w 5852824264851874818
      // 37b: lload 7
      // 37d: invokedynamic o (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 382: ldc2_w 5847616100685165756
      // 385: lload 7
      // 387: invokedynamic o (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38c: goto 39a
      // 38f: ldc2_w 5853091241391221011
      // 392: lload 7
      // 394: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 399: athrow
      // 39a: goto 3b1
      // 39d: ldc2_w 5854162525306462949
      // 3a0: lload 7
      // 3a2: invokedynamic o (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a7: ldc2_w 5847616100685165756
      // 3aa: lload 7
      // 3ac: invokedynamic o (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b1: ldc2_w 5853805558994247780
      // 3b4: lload 7
      // 3b6: invokedynamic o (Ljava/lang/Object;DDDDFIJJ)V bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bb: aload 10
      // 3bd: aload 0
      // 3be: ldc2_w 5853365768656273511
      // 3c1: lload 7
      // 3c3: invokedynamic o (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c8: dload 2
      // 3c9: dload 14
      // 3cb: ldc2_w 2.0
      // 3ce: ddiv
      // 3cf: dadd
      // 3d0: aload 10
      // 3d2: aload 0
      // 3d3: ldc2_w 5853365768656273511
      // 3d6: lload 7
      // 3d8: invokedynamic o (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3dd: ldc2_w 5853243794522323702
      // 3e0: lload 7
      // 3e2: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e7: ldc2_w 2.0
      // 3ea: ddiv
      // 3eb: dsub
      // 3ec: dload 4
      // 3ee: dload 16
      // 3f0: ldc2_w 2.0
      // 3f3: ddiv
      // 3f4: dadd
      // 3f5: aload 10
      // 3f7: ldc2_w 5846909954367444020
      // 3fa: lload 7
      // 3fc: invokedynamic o (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 401: ldc2_w 2.0
      // 404: ddiv
      // 405: dsub
      // 406: dconst_1
      // 407: dadd
      // 408: aload 0
      // 409: ldc2_w 5846803187538870735
      // 40c: lload 7
      // 40e: invokedynamic o (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 413: iload 9
      // 415: ifeq 43b
      // 418: ifeq 43e
      // 41b: goto 429
      // 41e: ldc2_w 5853091241391221011
      // 421: lload 7
      // 423: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 428: athrow
      // 429: bipush -1
      // 42a: bipush 1
      // 42b: dup
      // 42c: pop2
      // 42d: goto 43b
      // 430: ldc2_w 5853091241391221011
      // 433: lload 7
      // 435: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43a: athrow
      // 43b: goto 452
      // 43e: ldc2_w 5854019483506476189
      // 441: lload 7
      // 443: invokedynamic À (JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 448: ldc2_w 5847616100685165756
      // 44b: lload 7
      // 44d: invokedynamic o (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 452: ldc2_w 5852641619105918135
      // 455: lload 7
      // 457: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;DDIJJ)D bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45c: pop2
      // 45d: iload 9
      // 45f: ifne 497
      // 462: ldc2_w 5854575114907050641
      // 465: lload 7
      // 467: invokedynamic h (JJ)Z bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46c: ifeq 48c
      // 46f: goto 47d
      // 472: ldc2_w 5853091241391221011
      // 475: lload 7
      // 477: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47c: athrow
      // 47d: bipush 0
      // 47e: goto 48d
      // 481: ldc2_w 5853091241391221011
      // 484: lload 7
      // 486: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48b: athrow
      // 48c: bipush 1
      // 48d: ldc2_w 5852434693170521717
      // 490: lload 7
      // 492: invokedynamic h (ZJJ)V bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 497: return
   }

   @Override
   public void renderListItem(ListItemContent param1, double param2, double param4, WindowView param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_A9EE1B.b J
      // 003: ldc2_w 116173702575525
      // 006: lxor
      // 007: lstore 7
      // 009: aload 0
      // 00a: aload 6
      // 00c: astore 0
      // 00d: astore 6
      // 00f: ldc2_w -588438038883244024
      // 012: lload 7
      // 014: invokedynamic h (JJ)I bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: aload 0
      // 01a: dup
      // 01b: ldc2_w -589479616998009530
      // 01e: lload 7
      // 020: invokedynamic o (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer2D; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 025: astore 2
      // 026: ldc2_w -590962337684955782
      // 029: lload 7
      // 02b: invokedynamic o (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: astore 3
      // 031: istore 9
      // 033: aload 1
      // 034: dup
      // 035: dup_x1
      // 036: aload 6
      // 038: aload 1
      // 039: dup_x2
      // 03a: ldc2_w -589058880107505019
      // 03d: lload 7
      // 03f: invokedynamic o (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: istore 4
      // 046: ldc2_w -590364622059233480
      // 049: lload 7
      // 04b: invokedynamic H (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_8137F7; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: aload 1
      // 051: ldc2_w -588027327772356724
      // 054: lload 7
      // 056: invokedynamic o (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/feature/window/Window; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: ldc2_w -588524325099388584
      // 05e: lload 7
      // 060: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: astore 5
      // 067: ldc2_w -591867569850336495
      // 06a: lload 7
      // 06c: invokedynamic o (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: dstore 10
      // 073: ldc2_w -592280100192975289
      // 076: lload 7
      // 078: invokedynamic o (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: dstore 12
      // 07f: ldc2_w -590888376454809764
      // 082: lload 7
      // 084: invokedynamic o (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: dstore 14
      // 08b: ldc2_w -591309635379835807
      // 08e: lload 7
      // 090: invokedynamic o (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: dstore 16
      // 097: iload 4
      // 099: iload 9
      // 09b: ifeq 0f3
      // 09e: ifeq 0dc
      // 0a1: goto 0af
      // 0a4: ldc2_w -591912291396923424
      // 0a7: lload 7
      // 0a9: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: athrow
      // 0af: aload 2
      // 0b0: dload 10
      // 0b2: dload 12
      // 0b4: dload 14
      // 0b6: dload 16
      // 0b8: aload 5
      // 0ba: ldc2_w -588381323501366705
      // 0bd: lload 7
      // 0bf: invokedynamic o (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: ldc2_w -590577297368002464
      // 0c7: lload 7
      // 0c9: invokedynamic o (Ljava/lang/Object;DDDDIJJ)V bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: goto 0dc
      // 0d1: ldc2_w -591912291396923424
      // 0d4: lload 7
      // 0d6: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: aload 0
      // 0dd: iload 9
      // 0df: ifeq 0f7
      // 0e2: instanceof org/rusherhack/client/api/ui/window/view/ListView$ListItemView
      // 0e5: goto 0f3
      // 0e8: ldc2_w -591912291396923424
      // 0eb: lload 7
      // 0ed: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: ifeq 0ff
      // 0f6: aload 0
      // 0f7: checkcast org/rusherhack/client/api/ui/window/view/ListView$ListItemView
      // 0fa: dup
      // 0fb: astore 2
      // 0fc: goto 100
      // 0ff: return
      // 100: ldc2_w -589047023464255971
      // 103: lload 7
      // 105: invokedynamic o (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/ListView; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: astore 2
      // 10b: dload 10
      // 10d: ldc2_w 2.0
      // 110: dadd
      // 111: dstore 10
      // 113: aload 2
      // 114: ldc2_w -590784039666221618
      // 117: lload 7
      // 119: invokedynamic o (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: ldc2_w -591539777263384374
      // 121: lload 7
      // 123: invokedynamic o (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: dup
      // 129: astore 4
      // 12b: ldc2_w -588929906131138214
      // 12e: lload 7
      // 130: invokedynamic o (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: ifeq 200
      // 138: aload 4
      // 13a: ldc2_w -589264571917426288
      // 13d: lload 7
      // 13f: invokedynamic o (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: checkcast org/rusherhack/client/api/ui/window/view/ListView$Column
      // 147: astore 5
      // 149: aload 1
      // 14a: aload 5
      // 14c: ldc2_w -591422191887775120
      // 14f: lload 7
      // 151: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: astore 0
      // 157: aload 3
      // 158: aload 2
      // 159: aload 5
      // 15b: ldc2_w -588567768084584780
      // 15e: lload 7
      // 160: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: dstore 14
      // 167: aload 0
      // 168: ldc2_w -591757531592221691
      // 16b: lload 7
      // 16d: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: dload 14
      // 174: ldc2_w 10.0
      // 177: dsub
      // 178: iload 9
      // 17a: ifeq 1f8
      // 17d: dcmpl
      // 17e: ifle 1dd
      // 181: goto 18f
      // 184: ldc2_w -591912291396923424
      // 187: lload 7
      // 189: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: athrow
      // 18f: aload 0
      // 190: aload 3
      // 191: dup_x1
      // 192: sipush 13513
      // 195: ldc2_w 5680666020906744767
      // 198: lload 7
      // 19a: lxor
      // 19b: pop2
      // 19c: pop
      // 19d: ldc_w ":k:"
      // 1a0: ldc2_w -589866932139232159
      // 1a3: lload 7
      // 1a5: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: ldc2_w -591757531592221691
      // 1ad: lload 7
      // 1af: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: dstore 16
      // 1b6: dload 14
      // 1b8: dload 16
      // 1ba: dsub
      // 1bb: ldc2_w 6.0
      // 1be: dsub
      // 1bf: ldc2_w -589681311747408607
      // 1c2: lload 7
      // 1c4: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;DJJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: sipush 20168
      // 1cc: ldc2_w 5450429242550993343
      // 1cf: lload 7
      // 1d1: lxor
      // 1d2: pop2
      // 1d3: pop
      // 1d4: ldc_w "..."
      // 1d7: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 1dc: astore 0
      // 1dd: aload 3
      // 1de: aload 0
      // 1df: dload 10
      // 1e1: dload 12
      // 1e3: dconst_1
      // 1e4: dadd
      // 1e5: bipush -1
      // 1e6: bipush 1
      // 1e7: dup
      // 1e8: pop2
      // 1e9: ldc2_w -591234776557286844
      // 1ec: lload 7
      // 1ee: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;DDIJJ)D bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: dload 10
      // 1f5: dload 14
      // 1f7: dadd
      // 1f8: dstore 10
      // 1fa: pop2
      // 1fb: aload 4
      // 1fd: goto 12b
      // 200: return
   }

   @Override
   public boolean handleMouseClicked(WindowContent param1, double param2, double param4, int param6, WindowView param7) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_A9EE1B.b J
      // 003: ldc2_w 2466277759174
      // 006: lxor
      // 007: lstore 8
      // 009: ldc2_w -2686932440746605205
      // 00c: lload 8
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/C_964CFF.Ǧ ()I
      // 013: istore 10
      // 015: aload 0
      // 016: astore 11
      // 018: aload 1
      // 019: instanceof org/rusherhack/client/api/ui/window/content/component/ComboBoxComponent
      // 01c: iload 10
      // 01e: ifeq 1a4
      // 021: ifeq 197
      // 024: goto 035
      // 027: ldc2_w -2690213038186601853
      // 02a: lload 8
      // 02c: pop2
      // 02d: pop2
      // 02e: checkcast net/minecraft/class_151
      // 031: invokestatic org/rusherhack/client/impl/C_A9EE1B.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 034: athrow
      // 035: aload 1
      // 036: checkcast org/rusherhack/client/api/ui/window/content/component/ComboBoxComponent
      // 039: astore 0
      // 03a: aload 7
      // 03c: ldc2_w -2687096655090408721
      // 03f: lload 8
      // 041: pop2
      // 042: pop2
      // 043: invokevirtual org/rusherhack/client/api/ui/window/content/WindowContent.getWindow ()Lorg/rusherhack/client/api/feature/window/Window;
      // 046: ldc2_w -2689788588601461028
      // 049: lload 8
      // 04b: pop2
      // 04c: pop2
      // 04d: invokevirtual org/rusherhack/client/api/feature/window/Window.isFocused ()Z
      // 050: ifeq 186
      // 053: aload 11
      // 055: ldc2_w -2688300531035192919
      // 058: lload 8
      // 05a: pop2
      // 05b: pop2
      // 05c: getfield org/rusherhack/client/impl/C_A9EE1B.ϧ Lorg/rusherhack/client/impl/C_8137F7;
      // 05f: ldc2_w -2688230134738255476
      // 062: lload 8
      // 064: pop2
      // 065: pop2
      // 066: getfield org/rusherhack/client/impl/C_8137F7.Մ Lorg/rusherhack/client/api/ui/window/content/component/ComboBoxComponent;
      // 069: iload 10
      // 06b: ifeq 187
      // 06e: goto 07f
      // 071: ldc2_w -2690213038186601853
      // 074: lload 8
      // 076: pop2
      // 077: pop2
      // 078: checkcast net/minecraft/class_151
      // 07b: invokestatic org/rusherhack/client/impl/C_A9EE1B.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07e: athrow
      // 07f: ifnull 186
      // 082: goto 093
      // 085: ldc2_w -2690213038186601853
      // 088: lload 8
      // 08a: pop2
      // 08b: pop2
      // 08c: checkcast net/minecraft/class_151
      // 08f: invokestatic org/rusherhack/client/impl/C_A9EE1B.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 092: athrow
      // 093: aload 11
      // 095: ldc2_w -2688300531035192919
      // 098: lload 8
      // 09a: pop2
      // 09b: pop2
      // 09c: getfield org/rusherhack/client/impl/C_A9EE1B.ϧ Lorg/rusherhack/client/impl/C_8137F7;
      // 09f: ldc2_w -2688230134738255476
      // 0a2: lload 8
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: getfield org/rusherhack/client/impl/C_8137F7.Մ Lorg/rusherhack/client/api/ui/window/content/component/ComboBoxComponent;
      // 0a9: iload 10
      // 0ab: ifeq 187
      // 0ae: goto 0bf
      // 0b1: ldc2_w -2690213038186601853
      // 0b4: lload 8
      // 0b6: pop2
      // 0b7: pop2
      // 0b8: checkcast net/minecraft/class_151
      // 0bb: invokestatic org/rusherhack/client/impl/C_A9EE1B.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0be: athrow
      // 0bf: aload 0
      // 0c0: if_acmpne 186
      // 0c3: goto 0d4
      // 0c6: ldc2_w -2690213038186601853
      // 0c9: lload 8
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: checkcast net/minecraft/class_151
      // 0d0: invokestatic org/rusherhack/client/impl/C_A9EE1B.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d3: athrow
      // 0d4: aload 0
      // 0d5: dup
      // 0d6: ldc2_w -2686769355589778189
      // 0d9: lload 8
      // 0db: pop2
      // 0dc: pop2
      // 0dd: invokevirtual org/rusherhack/client/api/ui/window/content/component/ComboBoxComponent.isOpen ()Z
      // 0e0: iload 10
      // 0e2: ifeq 122
      // 0e5: goto 0f6
      // 0e8: ldc2_w -2690213038186601853
      // 0eb: lload 8
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: checkcast net/minecraft/class_151
      // 0f2: invokestatic org/rusherhack/client/impl/C_A9EE1B.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f5: athrow
      // 0f6: ifne 121
      // 0f9: goto 10a
      // 0fc: ldc2_w -2690213038186601853
      // 0ff: lload 8
      // 101: pop2
      // 102: pop2
      // 103: checkcast net/minecraft/class_151
      // 106: invokestatic org/rusherhack/client/impl/C_A9EE1B.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 109: athrow
      // 10a: bipush 3
      // 10b: bipush 1
      // 10c: ishr
      // 10d: dup
      // 10e: dup
      // 10f: pop2
      // 110: goto 125
      // 113: ldc2_w -2690213038186601853
      // 116: lload 8
      // 118: pop2
      // 119: pop2
      // 11a: checkcast net/minecraft/class_151
      // 11d: invokestatic org/rusherhack/client/impl/C_A9EE1B.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 120: athrow
      // 121: bipush 0
      // 122: bipush 1
      // 123: dup
      // 124: pop2
      // 125: ldc2_w -2688068291185629191
      // 128: lload 8
      // 12a: pop2
      // 12b: pop2
      // 12c: invokevirtual org/rusherhack/client/api/ui/window/content/component/ComboBoxComponent.setOpen (Z)V
      // 12f: aload 11
      // 131: ldc2_w -2688300531035192919
      // 134: lload 8
      // 136: pop2
      // 137: pop2
      // 138: getfield org/rusherhack/client/impl/C_A9EE1B.ϧ Lorg/rusherhack/client/impl/C_8137F7;
      // 13b: aload 0
      // 13c: iload 10
      // 13e: ifeq 171
      // 141: ldc2_w -2686769355589778189
      // 144: lload 8
      // 146: pop2
      // 147: pop2
      // 148: invokevirtual org/rusherhack/client/api/ui/window/content/component/ComboBoxComponent.isOpen ()Z
      // 14b: ifeq 174
      // 14e: goto 15f
      // 151: ldc2_w -2690213038186601853
      // 154: lload 8
      // 156: pop2
      // 157: pop2
      // 158: checkcast net/minecraft/class_151
      // 15b: invokestatic org/rusherhack/client/impl/C_A9EE1B.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 15e: athrow
      // 15f: aload 0
      // 160: goto 171
      // 163: ldc2_w -2690213038186601853
      // 166: lload 8
      // 168: pop2
      // 169: pop2
      // 16a: checkcast net/minecraft/class_151
      // 16d: invokestatic org/rusherhack/client/impl/C_A9EE1B.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 170: athrow
      // 171: goto 175
      // 174: aconst_null
      // 175: ldc2_w -2688985111215048673
      // 178: lload 8
      // 17a: pop2
      // 17b: pop2
      // 17c: putfield org/rusherhack/client/impl/C_8137F7.ı Lorg/rusherhack/client/api/ui/window/content/component/ComboBoxComponent;
      // 17f: bipush 3
      // 180: bipush 1
      // 181: ishr
      // 182: dup
      // 183: dup
      // 184: pop2
      // 185: ireturn
      // 186: aload 0
      // 187: bipush 5
      // 188: bipush 3
      // 189: ishr
      // 18a: bipush 1
      // 18b: dup
      // 18c: pop2
      // 18d: ldc2_w -2688068291185629191
      // 190: lload 8
      // 192: pop2
      // 193: pop2
      // 194: invokevirtual org/rusherhack/client/api/ui/window/content/component/ComboBoxComponent.setOpen (Z)V
      // 197: aload 11
      // 199: aload 1
      // 19a: dload 2
      // 19b: dload 4
      // 19d: iload 6
      // 19f: aload 7
      // 1a1: invokespecial org/rusherhack/client/api/ui/window/WindowContentHandlerBase.handleMouseClicked (Lorg/rusherhack/client/api/ui/window/content/WindowContent;DDILorg/rusherhack/client/api/ui/window/view/WindowView;)Z
      // 1a4: ireturn
   }

   public C_A9EE1B(C_8137F7 var1, C_8137F7 var2) {
      this.ϧ = var1;
      this.ɗ = var2;
   }

   @Override
   public void renderComboBox(ComboBoxComponent param1, double param2, double param4, WindowView param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_A9EE1B.b J
      // 003: ldc2_w 46652966649835
      // 006: lxor
      // 007: lstore 7
      // 009: aload 0
      // 00a: astore 20
      // 00c: ldc2_w -172713723897301589
      // 00f: lload 7
      // 011: invokedynamic h (JJ)I bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016: aload 6
      // 018: dup
      // 019: ldc2_w -171140429393748216
      // 01c: lload 7
      // 01e: invokedynamic o (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer2D; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: astore 6
      // 025: ldc2_w -179518206289881292
      // 028: lload 7
      // 02a: invokedynamic o (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: astore 10
      // 031: aload 20
      // 033: ldc2_w -179905081834695306
      // 036: lload 7
      // 038: invokedynamic H (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_8137F7; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: aload 1
      // 03e: ldc2_w -173200001287125566
      // 041: lload 7
      // 043: invokedynamic o (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/feature/window/Window; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: ldc2_w -172429844179498218
      // 04b: lload 7
      // 04d: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: astore 11
      // 054: istore 9
      // 056: aload 1
      // 057: dup
      // 058: dup_x1
      // 059: dup2
      // 05a: aload 10
      // 05c: ldc2_w -172992796598667127
      // 05f: lload 7
      // 061: invokedynamic o (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: ldc2_w 2.0
      // 069: dadd
      // 06a: ldc2_w -172558641830408286
      // 06d: lload 7
      // 06f: invokedynamic o (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: ldc2_w -178173307244760737
      // 077: lload 7
      // 079: invokedynamic o (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: dstore 12
      // 080: ldc2_w -177452767215875063
      // 083: lload 7
      // 085: invokedynamic o (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: dstore 14
      // 08c: ldc2_w -173169404189600789
      // 08f: lload 7
      // 091: invokedynamic o (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: ldc2_w 12.0
      // 099: dadd
      // 09a: ldc2_w 2.0
      // 09d: dadd
      // 09e: dstore 16
      // 0a0: ldc2_w -178785493510462950
      // 0a3: lload 7
      // 0a5: invokedynamic o (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: dstore 18
      // 0ac: dload 2
      // 0ad: dload 12
      // 0af: dcmpl
      // 0b0: iload 9
      // 0b2: ifne 15b
      // 0b5: iflt 15a
      // 0b8: goto 0c6
      // 0bb: ldc2_w -178075602851576402
      // 0be: lload 7
      // 0c0: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: dload 2
      // 0c7: dload 12
      // 0c9: dload 16
      // 0cb: dadd
      // 0cc: dcmpg
      // 0cd: iload 9
      // 0cf: ifne 15b
      // 0d2: goto 0e0
      // 0d5: ldc2_w -178075602851576402
      // 0d8: lload 7
      // 0da: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: athrow
      // 0e0: ifgt 15a
      // 0e3: goto 0f1
      // 0e6: ldc2_w -178075602851576402
      // 0e9: lload 7
      // 0eb: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: athrow
      // 0f1: dload 4
      // 0f3: dload 14
      // 0f5: dcmpl
      // 0f6: iload 9
      // 0f8: ifne 15b
      // 0fb: goto 109
      // 0fe: ldc2_w -178075602851576402
      // 101: lload 7
      // 103: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: athrow
      // 109: iflt 15a
      // 10c: goto 11a
      // 10f: ldc2_w -178075602851576402
      // 112: lload 7
      // 114: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: athrow
      // 11a: dload 4
      // 11c: dload 14
      // 11e: dload 18
      // 120: dadd
      // 121: dcmpg
      // 122: iload 9
      // 124: ifne 15b
      // 127: goto 135
      // 12a: ldc2_w -178075602851576402
      // 12d: lload 7
      // 12f: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: athrow
      // 135: ifgt 15a
      // 138: goto 146
      // 13b: ldc2_w -178075602851576402
      // 13e: lload 7
      // 140: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: athrow
      // 146: bipush 3
      // 147: bipush 5
      // 148: iand
      // 149: dup
      // 14a: dup
      // 14b: pop2
      // 14c: goto 15e
      // 14f: ldc2_w -178075602851576402
      // 152: lload 7
      // 154: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: athrow
      // 15a: bipush 0
      // 15b: bipush 1
      // 15c: dup
      // 15d: pop2
      // 15e: istore 0
      // 15f: iload 0
      // 160: iload 9
      // 162: ifne 1a6
      // 165: ifeq 19b
      // 168: goto 176
      // 16b: ldc2_w -178075602851576402
      // 16e: lload 7
      // 170: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: athrow
      // 176: aload 20
      // 178: ldc2_w -172239900908034428
      // 17b: lload 7
      // 17d: invokedynamic H (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_8137F7; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: aload 1
      // 183: ldc2_w -172169504477927775
      // 186: lload 7
      // 188: invokedynamic A (Ljava/lang/Object;Lorg/rusherhack/client/api/ui/window/content/component/ComboBoxComponent;JJ)V bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: goto 19b
      // 190: ldc2_w -178075602851576402
      // 193: lload 7
      // 195: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: athrow
      // 19b: aload 1
      // 19c: ldc2_w -172397025567464482
      // 19f: lload 7
      // 1a1: invokedynamic o (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: istore 2
      // 1a7: aload 6
      // 1a9: dload 12
      // 1ab: dload 14
      // 1ad: dload 16
      // 1af: dload 18
      // 1b1: fconst_1
      // 1b2: iload 0
      // 1b3: iload 9
      // 1b5: ifne 1e0
      // 1b8: ifeq 1dc
      // 1bb: goto 1c9
      // 1be: ldc2_w -178075602851576402
      // 1c1: lload 7
      // 1c3: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: athrow
      // 1c9: bipush -1
      // 1ca: bipush 1
      // 1cb: dup
      // 1cc: pop2
      // 1cd: iload 0
      // 1ce: goto 1e1
      // 1d1: ldc2_w -178075602851576402
      // 1d4: lload 7
      // 1d6: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: athrow
      // 1dc: bipush 0
      // 1dd: bipush 1
      // 1de: dup
      // 1df: pop2
      // 1e0: iload 0
      // 1e1: ifeq 1f4
      // 1e4: ldc 0.1
      // 1e6: goto 1f6
      // 1e9: ldc2_w -178075602851576402
      // 1ec: lload 7
      // 1ee: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: athrow
      // 1f4: ldc 0.35
      // 1f6: ldc2_w -171476882690297687
      // 1f9: lload 7
      // 1fb: invokedynamic h (IFJJ)I bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: aload 11
      // 202: ldc2_w -172291774251984895
      // 205: lload 7
      // 207: invokedynamic o (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: ldc2_w -179726079020827594
      // 20f: lload 7
      // 211: invokedynamic o (Ljava/lang/Object;DDDDFIIJJ)V bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: aload 6
      // 218: dload 12
      // 21a: dload 16
      // 21c: dadd
      // 21d: ldc2_w 6.0
      // 220: dsub
      // 221: dload 14
      // 223: dload 18
      // 225: ldc2_w 2.0
      // 228: iload 9
      // 22a: ifne 258
      // 22d: ddiv
      // 22e: dadd
      // 22f: ldc2_w 6.0
      // 232: iload 2
      // 233: ifeq 257
      // 236: goto 244
      // 239: ldc2_w -178075602851576402
      // 23c: lload 7
      // 23e: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 243: athrow
      // 244: ldc2_w 180.0
      // 247: aload 11
      // 249: goto 25a
      // 24c: ldc2_w -178075602851576402
      // 24f: lload 7
      // 251: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 256: athrow
      // 257: dconst_0
      // 258: aload 11
      // 25a: ldc2_w -172291774251984895
      // 25d: lload 7
      // 25f: invokedynamic o (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: ldc2_w -172755664938595120
      // 267: lload 7
      // 269: invokedynamic o (Ljava/lang/Object;DDDDIJJ)V bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26e: aload 10
      // 270: aload 1
      // 271: ldc2_w -171582143937113982
      // 274: lload 7
      // 276: invokedynamic o (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27b: dload 12
      // 27d: ldc2_w 2.0
      // 280: dadd
      // 281: dload 14
      // 283: ldc2_w 2.0
      // 286: dadd
      // 287: bipush -1
      // 288: bipush 1
      // 289: dup
      // 28a: pop2
      // 28b: ldc2_w -178524556440043510
      // 28e: lload 7
      // 290: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;DDIJJ)D bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 295: pop2
      // 296: return
   }

   @Override
   public void renderCheckBox(CheckBoxComponent param1, double param2, double param4, WindowView param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_A9EE1B.b J
      // 003: ldc2_w 97830284629661
      // 006: lxor
      // 007: lstore 7
      // 009: aload 0
      // 00a: aload 1
      // 00b: astore 0
      // 00c: astore 1
      // 00d: ldc2_w -3104080343664681763
      // 010: lload 7
      // 012: invokedynamic h (JJ)I bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 017: aload 6
      // 019: dup
      // 01a: ldc2_w -3104794094952827266
      // 01d: lload 7
      // 01f: invokedynamic o (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer2D; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: astore 6
      // 026: ldc2_w -3101771008399606206
      // 029: lload 7
      // 02b: invokedynamic o (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: astore 10
      // 032: aload 0
      // 033: dup
      // 034: aload 1
      // 035: aload 0
      // 036: dup_x2
      // 037: dload 2
      // 038: dload 4
      // 03a: ldc2_w -3103529070821484685
      // 03d: lload 7
      // 03f: invokedynamic o (Ljava/lang/Object;DDJJ)Z bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: istore 11
      // 046: ldc2_w -3101102383000142848
      // 049: lload 7
      // 04b: invokedynamic H (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_8137F7; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: aload 0
      // 051: ldc2_w -3103304413709390668
      // 054: lload 7
      // 056: invokedynamic o (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/feature/window/Window; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: ldc2_w -3103800998551002528
      // 05e: lload 7
      // 060: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: astore 12
      // 067: ldc2_w -3102572473822734295
      // 06a: lload 7
      // 06c: invokedynamic o (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: dstore 2
      // 072: ldc2_w -3098479626823129729
      // 075: lload 7
      // 077: invokedynamic o (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: dstore 4
      // 07e: ldc2_w -3104135265782700210
      // 081: lload 7
      // 083: invokedynamic o (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: dstore 13
      // 08a: istore 9
      // 08c: iload 11
      // 08e: iload 9
      // 090: ifne 0fe
      // 093: ifeq 0d4
      // 096: goto 0a4
      // 099: ldc2_w -3102650594276250408
      // 09c: lload 7
      // 09e: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: athrow
      // 0a4: aload 6
      // 0a6: dload 2
      // 0a7: dload 4
      // 0a9: dload 13
      // 0ab: dup2
      // 0ac: bipush -1
      // 0ad: bipush 1
      // 0ae: dup
      // 0af: pop2
      // 0b0: ldc 0.1
      // 0b2: ldc2_w -3105029388810216993
      // 0b5: lload 7
      // 0b7: invokedynamic h (IFJJ)I bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: ldc2_w -3101317395677744296
      // 0bf: lload 7
      // 0c1: invokedynamic o (Ljava/lang/Object;DDDDIJJ)V bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: goto 0d4
      // 0c9: ldc2_w -3102650594276250408
      // 0cc: lload 7
      // 0ce: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: aload 6
      // 0d6: dload 2
      // 0d7: dload 4
      // 0d9: dload 13
      // 0db: dup2
      // 0dc: fconst_1
      // 0dd: aload 12
      // 0df: ldc2_w -3103658419205099145
      // 0e2: lload 7
      // 0e4: invokedynamic o (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: ldc2_w -3100925519897777647
      // 0ec: lload 7
      // 0ee: invokedynamic o (Ljava/lang/Object;DDDDFIJJ)V bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: aload 0
      // 0f4: ldc2_w -3104393023099949076
      // 0f7: lload 7
      // 0f9: invokedynamic o (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: iload 9
      // 100: ifne 1b9
      // 103: ifeq 1a4
      // 106: goto 114
      // 109: ldc2_w -3102650594276250408
      // 10c: lload 7
      // 10e: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: athrow
      // 114: dload 2
      // 115: aload 6
      // 117: dup_x2
      // 118: dload 2
      // 119: dload 13
      // 11b: ldc2_w 4.0
      // 11e: ddiv
      // 11f: dadd
      // 120: ldc2_w 0.5
      // 123: dsub
      // 124: dload 4
      // 126: dload 13
      // 128: ldc2_w 2.0
      // 12b: ddiv
      // 12c: dadd
      // 12d: dload 2
      // 12e: dload 13
      // 130: ldc2_w 2.0
      // 133: ddiv
      // 134: dadd
      // 135: ldc2_w 0.5
      // 138: dsub
      // 139: dload 4
      // 13b: dload 13
      // 13d: dadd
      // 13e: ldc2_w 2.0
      // 141: dsub
      // 142: fconst_2
      // 143: aload 12
      // 145: ldc2_w -3103658419205099145
      // 148: lload 7
      // 14a: invokedynamic o (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: ldc2_w -3100845011346938449
      // 152: lload 7
      // 154: invokedynamic o (Ljava/lang/Object;DDDDFIJJ)V bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: dload 13
      // 15b: ldc2_w 2.0
      // 15e: ddiv
      // 15f: dadd
      // 160: ldc2_w 0.5
      // 163: dsub
      // 164: dload 4
      // 166: dload 13
      // 168: dadd
      // 169: ldc2_w 2.0
      // 16c: dsub
      // 16d: dload 2
      // 16e: dload 13
      // 170: dadd
      // 171: ldc2_w 2.0
      // 174: dsub
      // 175: ldc2_w 0.5
      // 178: dsub
      // 179: dload 4
      // 17b: ldc2_w 2.0
      // 17e: dadd
      // 17f: fconst_2
      // 180: aload 12
      // 182: ldc2_w -3103658419205099145
      // 185: lload 7
      // 187: invokedynamic o (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: ldc2_w -3100845011346938449
      // 18f: lload 7
      // 191: invokedynamic o (Ljava/lang/Object;DDDDFIJJ)V bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: goto 1a4
      // 199: ldc2_w -3102650594276250408
      // 19c: lload 7
      // 19e: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: athrow
      // 1a4: aload 0
      // 1a5: ldc2_w -3101922971040627555
      // 1a8: lload 7
      // 1aa: invokedynamic o (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: ldc2_w -3100760481324420470
      // 1b2: lload 7
      // 1b4: invokedynamic o (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: ifne 208
      // 1bc: aload 10
      // 1be: aload 0
      // 1bf: ldc2_w -3101922971040627555
      // 1c2: lload 7
      // 1c4: invokedynamic o (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: dload 2
      // 1ca: dload 13
      // 1cc: dadd
      // 1cd: ldc2_w 2.0
      // 1d0: dadd
      // 1d1: dload 4
      // 1d3: dload 13
      // 1d5: ldc2_w 2.0
      // 1d8: ddiv
      // 1d9: dadd
      // 1da: aload 10
      // 1dc: ldc2_w -3103238115958664705
      // 1df: lload 7
      // 1e1: invokedynamic o (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: ldc2_w 2.0
      // 1e9: ddiv
      // 1ea: dsub
      // 1eb: bipush -1
      // 1ec: bipush 1
      // 1ed: dup
      // 1ee: pop2
      // 1ef: ldc2_w -3101939682004883076
      // 1f2: lload 7
      // 1f4: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;DDIJJ)D bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: pop2
      // 1fa: goto 208
      // 1fd: ldc2_w -3102650594276250408
      // 200: lload 7
      // 202: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_A9EE1B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 207: athrow
      // 208: return
   }

   @Override
   public void handleRenderContent(WindowContent var1, double var2, double var4, WindowView var6) {
      super.handleRenderContent(var1, var2, var4, var6);
   }

   static {
      b();
      long var0 = b ^ 63859905603823L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "Éz<·eºlðÝé\u0003þñW\u0095ü\u0010!\u008d<ÿ§\u0081\u008eÐÛ0O«\u009bP]\u0081";
      int var8 = "Éz<·eºlðÝé\u0003þñW\u0095ü\u0010!\u008d<ÿ§\u0081\u008eÐÛ0O«\u009bP]\u0081".length();
      char var5 = 16;
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            c = var9;
            d = new String[2];
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static class_151 b(class_151 var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 30903;
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_A9EE1B", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes("ISO-8859-1");
         d[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_A9EE1B" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = h[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 55;
               case 1 -> 26;
               case 2 -> 48;
               case 3 -> 56;
               case 4 -> 14;
               case 5 -> 10;
               case 6 -> 58;
               case 7 -> 34;
               case 8 -> 21;
               case 9 -> 37;
               case 10 -> 23;
               case 11 -> 15;
               case 12 -> 43;
               case 13 -> 25;
               case 14 -> 40;
               case 15 -> 31;
               case 16 -> 39;
               case 17 -> 44;
               case 18 -> 19;
               case 19 -> 13;
               case 20 -> 45;
               case 21 -> 6;
               case 22 -> 9;
               case 23 -> 32;
               case 24 -> 50;
               case 25 -> 42;
               case 26 -> 20;
               case 27 -> 24;
               case 28 -> 1;
               case 29 -> 2;
               case 30 -> 3;
               case 31 -> 29;
               case 32 -> 49;
               case 33 -> 46;
               case 34 -> 7;
               case 35 -> 35;
               case 36 -> 28;
               case 37 -> 22;
               case 38 -> 8;
               case 39 -> 51;
               case 40 -> 36;
               case 41 -> 17;
               case 42 -> 4;
               case 43 -> 53;
               case 44 -> 47;
               case 45 -> 5;
               case 46 -> 41;
               case 47 -> 16;
               case 48 -> 0;
               case 49 -> 30;
               case 50 -> 62;
               case 51 -> 38;
               case 52 -> 11;
               case 53 -> 18;
               case 54 -> 33;
               case 55 -> 61;
               case 56 -> 52;
               case 57 -> 57;
               case 58 -> 27;
               case 59 -> 60;
               case 60 -> 59;
               case 61 -> 54;
               case 62 -> 12;
               default -> 63;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      h[0] = "N_bc\r)RE`?\u0017=BF+.\u00135DCqc\u001e,H\u0003p$Q+HCa\"\brBBk9\u001a2U\u0003R$\u00118NZF\"\u0011(DCq";
      h[1] = double.class;
      i[1] = "java/lang/Double";
      h[2] = "S\u001b_q?6O\u0001]-%\"_\u0002\u0016<!*Y\u0007Lq,3UGM6c4U\u0007\\0:mk\u0000V;\"4t\bV;!&N+Y,(";
      h[3] = "\r}\u000f=F\u0019\u0011g\ra\\\r\u0001dFpX\u0005\u0007a\u001c=U\u001c\u000b!\u000evU\u0018\u0017}\r=C\u0005\fk\u0007d\u001a;\u000ba\f|C";
      h[4] = "\t}0O\u0013e\u0014hhmRh\fn";
      h[5] = "iT{r~]uNy.dIeM2?`AcHhreEvJ2ŧ";
      h[6] = "6\u0016^iaT6\u0016I5m[,]I+mN+,\u001br=";
      h[7] = int.class;
      i[7] = "java/lang/Integer";
      h[8] = "PFB\t4\u001eL\\@U.\n\\_\u000bD*\u0002ZZQ\t'\u001bV\u001aWB(\u000fZF\u000bn\u0014\u000eQP@U#\u0019\rp";
      h[9] = void.class;
      i[9] = "java/lang/Void";
      h[10] = boolean.class;
      i[10] = "java/lang/Boolean";
      h[11] = "&p\f\u000fR?:j\u000eSH+*iEBL#,l\u001f\u000fI'9nEթ";
      h[12] = "rsi~F+nik\"\\?~j 3X7xoz~U.t/{9\u001a)toj?Cp~n`$Q0i/m?Y.rok>@p^ik3_\u001cryM?Y.rok>@";
      h[13] = float.class;
      i[13] = "java/lang/Float";
      h[14] = "\f%u\u0016\r/\u0010?wJ\u0017;\u0000<<[\u00133\u00069f\u0016\u001e*\ny`]\u0011>\u0006%<^\u00104\u0017y[~\u00104\u0017\u0005wV\u001b?\u00112`";
      h[15] = "\u0012E$G#6\u0019J5\b^.\nM<A";
      h[16] = ".g\u000bF\bg2}\t\u001a\u0012s\"~B\u000b\u0016{${\u0018F\u0013\u007f1yBӢ";
      h[17] = "\u001fk\\\u000f^4\u0003q^SD \u0013r\u0015BC3\u00157NUE-\u00037xN@.\u0002LOH@2";
      h[18] = "__y\u0004y\u001eCE{Xc\nSF0Ig\u0002UCj\u0004j\u001bY\u0003kC%\u001cYCzE|ESBp^n\u0005D\u0003}Ef\u001b_C{D\u007fEsBsHd)_U]Ef\u001b_C{D\u007f";
      h[19] = "\u001awU\u0017lD\u0004\u007fOX\u000bE\u0015dB\u0002-C";
      h[20] = "\u001e5wP\u0011\u0013\u0015:f\u001fp\u001d\u001e1bE";
      h[21] = "\u000e!0\u007fe\u001f\u0010)*0\u0007\u0003\u00174";
      h[22] = "#\u0012\rfy8?\b\u000f:c,/\u000bD+g$)\u000e\u001efj=%N\u001f!%:%\u000e\u000e'|c/\u000f\u0004<n#8N&!x9\u0005\u0014\u000f%H\"\"\u0014\u000f&\u007f";
      h[23] = "#*_@:6?0]\u001c \"/3\u0016\r$*)6L@)3%vM\u0007f4%6\\\u0001?m:1]\u0019f\u000f%+L8!&;|{\u0001$6!6";
      h[24] = "Vaw7N\u0014J{ukT\u0000Zx>zP\b\\}d7]\u0011P=ep\u0012\u0016P}tvKOOzun\u0012-P`dOU\u0004N7\\pO\u0015pgutj\b\\d";
      h[25] = "XE\\\u0017H=D_^KR)T\\\u0015ZV!RYO\u0017[8^\u0019NP\u0014?^Y_VMfA^^N\u0014\u0004^DOoS-@";
      h[26] = "z(dR Qf2f\u000e:Ev1-\u001f>Mp4wR3T|tv\u0015|ay?n\u0019<PW;p\u0019";
      h[27] = "\u0015xx\u0002\u001f#\tbz^\u00057\u0019a1O\u0001?\u001fdk\u0002\f&\u0013$jEC!\u0013d{C\u001ax\u0019eqX\b8\u000e$|C\u0000&\u0015dzB\u0019x.ogX+?\u001ff{o\u0002;\neqI\u0003\"";
      h[28] = "4i1\u0014\\I(s3HF]8pxYBU>u\"\u0014OL25#S\u0000K2u2UY\u0012-r3M\u0000k2u2UYj2~!";
      h[29] = "\u0003(pk[m\u001f2r7Ay\u000f19&Eq\t4ckHh\u0005tb,\u0007o\u00054s*^6\u000f5y1Lv\u0018tt*Dh\u00034r+]6./c1Fv/5z5Fv\t4c";
      h[30] = "D%Ns]AX?L/GUH<\u0007>@FNyZ8[@B9Ns|Q_#@3H";
      h[31] = "U\u0001u(4O\u000f\u0002~P?\u0019\u0019:\u0013i`\u000b\u000e\u000eu6mM\u001bk";
      h[32] = "Y80H\u0001\u0010Zn1\u0017zCW\u007f\u0012A\u001fA:j1\u0012\u0000\u0017[g%IF,";
      h[33] = "\u0015\u0001F6\\C\u0016WGi'\u0010\u001bF}7K\u0003\u0016:\u001bfX\u0014\u0013\\Dk\u001e\u0001v";
      h[34] = "zp\u0010\u001cBc?+\u001f]\"8;\\\u0006L_\"-~a\u0018Ba.p\u000f[K:9\u0012";
      h[35] = "T,u8ECWztg>\u0004ZkI\"S\u0004Lz}X\u0001\u001f\u000fys6B\u0016Tn\u0011fT\u001eO&.8TB\u000b\u0017";
      h[36] = ";r`s8qz*$!^d\u0007w!r;1>$+t/\u000e;1a-a7h;g9^";
      h[37] = "^\u0010LS\u0015\u0002\u0004\u0013G+\u001eT\u0012**\u0012AF\u0005\u001fLML\u0000\u0010z";
      h[38] = "a]nATxlCnB&{=Q\r\u0000\\u6B\t\u001dJh0-?\u0019\u001cnkL2\rG(P\u0014f\u0003Mq6KkEX\u0014";
      h[39] = "{F'|*]x\u0010&#Q\u0000c%9q*\u001au\u0011C#1Yv\u001f-`8\u0002a}";
      h[40] = "\t\u0012vy=)BPtsYzHNa\u007f%}H/5\"!vV\u0016~`#|2";
      h[41] = "'80\u0015\u0005=u\u007fq\u001du`5ju\u000e\tf3\u0007cV\u0010<*>o\u0018\u0010gI";
      h[42] = "9\u0005\u0012\\o\u0018l\u0018\u0005^\u0014\u0016?\u0007.Xu\u00162\u0007n\f$\u00069\u001e\bS)@,{";
      h[43] = "$j%\u00156*-/uIUu'n\u0007V\u000ef0s(BUuqirF>'zkw-<\u007fphuL1k+.N";
      h[44] = "\u0019\f~M\t4\u0010I.\u0011jk\u001a\bU\u0018\u000bk\u0017\b\u0015LZ{\u001c\u0011s\u0013W=\tt";
      h[45] = "hZ-\u0000\u0007Q7W5\u0015mǑ\f\f(]\u0003WbO!\u0006\u001452Y)\u001d\\\nlYuYm";
      h[46] = "]=Cq25P#Cr@5\u0016$\u0004\u0017<#\r+\u0014L)<V7@-$(\rq{up&\u0007(\u001d*}`\u0012MB|?2\t+\u001dqy'lp\u0015vyh\u001dw\u0007(yYU}\u0004'%?\npB2@";
      h[47] = "\r\u00038\u0002\bF\u0001B1\u001clNP\u0005\u001e\u0011\u0006LYy3\u001dV[\u0006\u0018>\t\r\u001d=";
      h[48] = ";\u0010*<VF3\u000b96lM7\u0012\u000f/\u0000^:ni~\u0013I?\b6sU\\Z";
      h[49] = "F.\b\bG#\u001c-\u0003pLu\n\n\t\u0016_B\u001b\"\u0002\u001dYu\fD_\u0000\u001b%\u0004(R\u001e\u001b&v";
      h[50] = "j}\u0016(6@c8FtU\u001fiy\"q9\fd\u0005D *\u001bac\u001b-l\u000e\u0004";
      h[51] = "D+\u001e<J\u000f\u001b&\u0006) ժ }\u001baN\tN>\u0012:Yk";
      h[52] = "v[*M.2fN'VU0{_\nL1\"sE:+;`)Q1\u0017i'hYA";
      h[53] = "NJES\te\u0005\bGYm0\u001c\r^X\u0017\\NJES\te\u0005\bGYm";
      h[54] = "\u0011pCTjr\u0017oX\u0011\u0014Ģ.g[\u0011}`O2F\u0006\u007f";
      h[55] = "\u000eq\u00019Hl\u000fr\u0000&9fJ&\u001b\u0012TaL&\u0002']g0vT7RoV)YqG\n\t\u007f\u001b#\\lVr]693\u00000\u000f-_l\rv\u001aH\u0000:O$\u0001._7\t1duW0\t~\u0015rEn\tOZ\"Xr\u0001p\u0004\"\u000460";
      h[56] = "\u0003\u0007oe'U\u000b\u001c|o\u001dK\u000f\u001fyzgz\u0005\u001fiz{Mb@%hvT\u0004\u001f(.c1[Ij|xW\u0004D,i\u001dS\u0019\u0016tqzW\u001e\u001fq\u0017#[\u0003\u0001$(}[_E\u0015";
      h[57] = "r9?k\u0017pz\",a-uh\t\"rPo~+E&M,}%+eDwjG";
      h[58] = "B\u00115pM=\u0003Iq\"+ȝ~\u0017r-\u0012<\u0017\u0011m6W";
      h[59] = "\u0017I51s\u0013\\\u000b7;\u0017nm;\r\u000b@ev=\u001cW,\u0017T\u0012)ngUV\u0018";
      h[60] = "Oy3\u001a\u0017MNz2\u0005fG\u000b.),\u001bW\u0015&0\u0006\nq\u001c,*\u0002\u0000D\u0015*VRVT\u001a\"0\r[\u0012\u000fGo[\u0019@\u0014!0V_Uq~f\u0014\rN\u0017!kR\u0018+Hw)\u0000\u0003M\u0017zo\u0015f\u001aI&n\u0006\u0007L\u00166.k[EK~g\u001a\\W\u0015~VV\b\u0011Hv'Q\u001aOHGh\u0001\u0007S@x6\u0001[\u0017q";
      h[61] = "/p\"V2Y.s#ICSk'8}.Tm'!H'RV3;C\"Y|N~\u0017<Tt(!\u001azA\u0011wwX(Zw(z\u001e=?(~8L&Yws~YC\u0006!1,B%Y,w9'r\u0007pv*F$X`6G\u001a-\u0005(\u007f6\u001d?[(NyM\"G q'M~\u0003\u0011";
      h[62] = "\u000fS\u0011}@@\u000eP\u0010b1JK\u0004\u000bHP@\\mM<NMT\u000b\u00121\bX1TDsZCW\u000bI5O&\b]\u000bgT@WPMr1\u001f\u0001\u0012\u001fiW@\fT\n\f\u0000\u001ePU\u0019mVA@\u0015t1_\u001c\b\\\u00056MB\bmJfP^\u0000R\u0014f\f\u001a1";
      h[63] = "\u0001\u001e=\u0011\u0015%\f\nfW.%\u00131c\u0002H'hDgS@&\u0006\u0007n\bWD";
      h[64] = "Zs`;2\u001a\u000fnw9I\u0014\\qG?-\u0016Zqq>\u000e\u0003Ml{4I\u0012T7fi(\u001f@l R";
      h[65] = "\u0000h I\u0004\r\u0000a Hh^an+\t\u0012I\u0000c?RTr\bbtIS\u0013\u0005v/\u000fh";
      h[66] = " ML\r6sv@D\b\fe1J\u001b\ftp1N\u001b\u001c}\u0019vMGN=hq_\u0019N\f(sBE\u001am~,R\u0005w1wq\u001aL\u00066e/\u001a}";
      h[67] = "hAV7H#k\u0017Wh3pf\u0006r:Rpk\u00062n\u0003``\u001fT1\u000e&uz";
      h[68] = "hb'#!Ce|' SS#szE/U8tpB4p8~c~SF<(e%2K(s#\u001ej\u001f&yzx5\u0012`l\u001fw6\u0015#)~z\"Ne\u0012";
      h[69] = ";\b>N#Yn\u0015)LXC=\n\u0005_5^PI\"\u001f6Z>\n+D!8n\u001c#_i\u00070\u001c\u007f\u001bX";
      h[70] = "ME\u0003kMQ\u0017F\b\u0013F\u0007\u0001u\buE\u0007\u0007B\u001f\u0013\u0017T\u0018^\u0014u\u0016W\u0019Ae";
      h[71] = "nC\u0018i\f1fX\u000bc6:bA\"vW:oAb\"\u0006*dX\u0004}\u000blq=";
      h[72] = "\\bV\u0002p\u001eZ}MG\u000eԻcuNGg\f\u0002 SPe";
      h[73] = "<?t\u0004M\u0000}g0V+ΐ\u000093Y\u0012\u0001i?,BW";
      h[74] = "\u001c?|K\u0012,\u0010q|\u0010qs\u001d~ev\u001dk\u001dd)\tH)M4\u0019";
      h[75] = "Wd\u0012'\bm[%\u001b9le\nb.4\bw\n\u001eO=Td\u0005p\f4\u000fsg";
      h[76] = "G]j>.\bN\u0018:bMYR~lb SUHm\u0006rX\u0011Kch1QJ\\\u0001";
      h[77] = "\u000e\u0004iq\u00142\u0004\u0003%~%0\f\u0006\u001c}^#?\u001b5c%?\u0019\u0011>gH/\f\u001c%\u001c";
      h[78] = "\u000eBD\u000b#T\u0002\fDP@\r\u000b\bg[0\u0011bLA\u000e.\u000f\f\u000fHU9m";
      h[79] = "\r=\u000bnE\u0017\u0001|\u0002p!\u001fP;2uS\u001d=~YkJ\u0015[!T-_p";
      h[80] = "o|ge\u0002\u0013c{l{`ы\u0005;o9YDt<}gYu";
      h[81] = "pd+pIBqg*o8H431]BE'<!eU$wj1j]B(gw\u007f8\u001d~%%d^Bsc0\u0001\u0001\u001411+g^\u0019w$N8\b[%?(g\u0005\u001d0Zso\u0002\u001d\u007f+t}\\\u001dNd$`@\u0015q:$<\u0004$";
      h[82] = "BI\u001cd\\\u001e\u0017T\u000bf'\u0004DK `F\u0010IK`4\u0017\u0000BR\u0006k\u001aFW7^gF\u0007\u0018\b\u0000g\u001aC)";
      h[83] = "GA:.\u001d%WT75f'JE\u001a/\u00025B_\u000e)\n4G9>s\u001dtLRlx\u001fq'\u0000a7\r-A_lq\u0018H";
      h[84] = "zhJ\u0013\"I{uJ\u000eM\u0017.{l\u0017+\u0014$xx\u0011)\u001f9\u0007\t\u0014<C#=LO3\u0002C<\u000e\u000e+\u001czwL\f!x";
      h[85] = "iN\u0003lM^eI\br/ǖ\u0003\t\u000b0\u0016\tr\u000e\u0019n\u00168";
      h[86] = "'i\u000b@NWl+\tJ*\u0001q()i`n!:I\u001f\u001b\u001f&(\u0017\u001f*";
      h[87] = "vqI=hF#l^?\u0013FfHM9u'\"o\r:qIafV-\u0013";
      h[88] = "\tN\u0002\u0005\u001eESM\t}\u001b\u0005yC\u001a\u0010\u0000\u0013U$]M\u0005\u0015\\B\u0002@C\u00009\u001dT\u0002\u0011\u001b_BYD\u0004~\u0006D\\\u0013\u0018\u0010EM\u0007\u0004z";
      h[89] = "N^\t.&4\u0005\u001c\u000b$BA<92\u001f\rW<2qs\u007fu\u0013\u0007H8=w\u0019";
      h[90] = "<]\r:'4i@\u001a8\\::_.20)7#Hc#>2E\u0017ne+W";
      h[91] = "~^:\u0019V%$]1a]s2k=\u0007^y14f\u0003C%.\u000e#XLdN";
      h[92] = "s\\\u0003m\u0018;~B\u0003nj8/Pu7\f+\u0002AZ?\n+B\u0015\u000b/\u00012$J\u0006i\u0014W";
      h[93] = "&!5okG%w40\u0010\u001a>W7fz\u001f(vQ0pC+x?sy\u0018<\u001a";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            h[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = d(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     h[var4] = var13;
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
               var12 = f(1408855424252726L, 0L);
            }
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = d(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = c(var23, var10, var15, var13, var14);
            if (var26 != null) {
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(1408855424252726L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = d(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     h[var4] = var19;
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
               var23 = f(1408855424252726L, 0L);
            }
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'H' && var8 != 'A' && var8 != 192 && var8 != 'U') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'o') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'h') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'H') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'A') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 192) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_A9EE1B" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
