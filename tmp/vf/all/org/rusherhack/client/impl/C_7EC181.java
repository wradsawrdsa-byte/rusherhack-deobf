package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.api.ui.window.view.ScrollableView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.local.LocalAccess;

public final class C_7EC181 extends WindowViewHandlerBase {
   private static final long b = C_D10D50.a(-6757808279707200032L, 1565559090742774825L, MethodHandles.lookup().lookupClass()).a(13920898527949L);
   private static final Object[] e = new Object[109];
   private static final String[] f = new String[109];

   public double Ǫ(ScrollableView param1, Scrollbar param2, double param3, double param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_7EC181.b J
      // 003: ldc2_w 40663581866953
      // 006: lxor
      // 007: lstore 7
      // 009: aload 0
      // 00a: aload 1
      // 00b: astore 0
      // 00c: astore 1
      // 00d: ldc2_w -5945283505188113476
      // 010: lload 7
      // 012: pop2
      // 013: pop2
      // 014: invokestatic org/rusherhack/client/impl/C_964CFF.ж ()I
      // 017: aload 1
      // 018: dup
      // 019: ldc2_w -5948443860929403638
      // 01c: lload 7
      // 01e: pop2
      // 01f: pop2
      // 020: getfield org/rusherhack/client/api/ui/window/WindowViewHandlerBase.windowHandler Lorg/rusherhack/client/api/ui/window/WindowHandlerBase;
      // 023: ldc2_w -5952760392156100263
      // 026: lload 7
      // 028: pop2
      // 029: pop2
      // 02a: invokeinterface org/rusherhack/client/api/render/IRenderable2D.getRenderer ()Lorg/rusherhack/client/api/render/IRenderer2D; 1
      // 02f: astore 10
      // 031: ldc2_w -5948443860929403638
      // 034: lload 7
      // 036: pop2
      // 037: pop2
      // 038: getfield org/rusherhack/client/api/ui/window/WindowViewHandlerBase.windowHandler Lorg/rusherhack/client/api/ui/window/WindowHandlerBase;
      // 03b: aload 0
      // 03c: ldc2_w -5948548784831117313
      // 03f: lload 7
      // 041: pop2
      // 042: pop2
      // 043: invokevirtual org/rusherhack/client/api/ui/window/content/WindowContent.getWindow ()Lorg/rusherhack/client/api/feature/window/Window;
      // 046: ldc2_w -5945603103630133015
      // 049: lload 7
      // 04b: pop2
      // 04c: pop2
      // 04d: checkcast org/rusherhack/client/api/feature/window/Window
      // 050: invokevirtual org/rusherhack/client/api/ui/window/WindowHandlerBase.getWindowColor (Lorg/rusherhack/client/api/feature/window/Window;)Ljava/awt/Color;
      // 053: astore 11
      // 055: istore 9
      // 057: aload 10
      // 059: aload 0
      // 05a: dup
      // 05b: dup_x2
      // 05c: ldc2_w -5953022591869350637
      // 05f: lload 7
      // 061: pop2
      // 062: pop2
      // 063: invokevirtual org/rusherhack/client/api/ui/window/content/WindowContent.getX ()D
      // 066: aload 0
      // 067: ldc2_w -5952586266162146133
      // 06a: lload 7
      // 06c: pop2
      // 06d: pop2
      // 06e: invokevirtual org/rusherhack/client/api/ui/window/view/WindowView.getWidth ()D
      // 071: dadd
      // 072: ldc2_w 10.0
      // 075: dsub
      // 076: dstore 12
      // 078: ldc2_w -5952673157055096470
      // 07b: lload 7
      // 07d: pop2
      // 07e: pop2
      // 07f: invokevirtual org/rusherhack/client/api/ui/window/content/WindowContent.getY ()D
      // 082: dstore 14
      // 084: dload 12
      // 086: dload 14
      // 088: ldc2_w 10.0
      // 08b: aload 0
      // 08c: ldc2_w -5945880202998651738
      // 08f: lload 7
      // 091: pop2
      // 092: pop2
      // 093: invokevirtual org/rusherhack/client/api/ui/window/view/WindowView.getHeight ()D
      // 096: dconst_1
      // 097: dsub
      // 098: ldc 1.5
      // 09a: bipush 5
      // 09b: bipush 3
      // 09c: ishr
      // 09d: bipush 1
      // 09e: dup
      // 09f: pop2
      // 0a0: ldc 0.25
      // 0a2: ldc2_w -5946883344573012436
      // 0a5: lload 7
      // 0a7: pop2
      // 0a8: pop2
      // 0a9: invokestatic org/rusherhack/core/utils/ColorUtils.transparency (IF)I
      // 0ac: bipush 5
      // 0ad: bipush 3
      // 0ae: ishr
      // 0af: bipush 1
      // 0b0: dup
      // 0b1: pop2
      // 0b2: ldc2_w -5946218672751416851
      // 0b5: lload 7
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: invokeinterface org/rusherhack/client/api/render/IRenderer2D.drawOutlinedRectangle (DDDDFII)V 12
      // 0be: ldc2_w -5945413980813425804
      // 0c1: lload 7
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: invokevirtual org/rusherhack/client/api/ui/window/view/ScrollableView.canScroll ()Z
      // 0c8: ifeq 2f5
      // 0cb: dload 12
      // 0cd: dconst_1
      // 0ce: dadd
      // 0cf: dstore 12
      // 0d1: dload 14
      // 0d3: dconst_1
      // 0d4: dadd
      // 0d5: aload 2
      // 0d6: aload 0
      // 0d7: ldc2_w -5945880202998651738
      // 0da: lload 7
      // 0dc: pop2
      // 0dd: pop2
      // 0de: invokevirtual org/rusherhack/client/api/ui/window/view/WindowView.getHeight ()D
      // 0e1: aload 0
      // 0e2: ldc2_w -5952178897312534571
      // 0e5: lload 7
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: invokevirtual org/rusherhack/client/api/ui/window/view/ScrollableView.getContentHeight ()D
      // 0ec: aload 0
      // 0ed: ldc2_w -5945880202998651738
      // 0f0: lload 7
      // 0f2: pop2
      // 0f3: pop2
      // 0f4: invokevirtual org/rusherhack/client/api/ui/window/view/WindowView.getHeight ()D
      // 0f7: ldc2_w 3.0
      // 0fa: dsub
      // 0fb: ldc2_w -5952308751112168566
      // 0fe: lload 7
      // 100: pop2
      // 101: pop2
      // 102: invokevirtual org/rusherhack/client/api/utils/objects/Scrollbar.getRenderOffset (DDD)D
      // 105: dadd
      // 106: dstore 14
      // 108: ldc2_w 8.0
      // 10b: pop2
      // 10c: aload 2
      // 10d: aload 0
      // 10e: dup_x1
      // 10f: ldc2_w -5945880202998651738
      // 112: lload 7
      // 114: pop2
      // 115: pop2
      // 116: invokevirtual org/rusherhack/client/api/ui/window/view/WindowView.getHeight ()D
      // 119: aload 0
      // 11a: ldc2_w -5952178897312534571
      // 11d: lload 7
      // 11f: pop2
      // 120: pop2
      // 121: invokevirtual org/rusherhack/client/api/ui/window/view/ScrollableView.getContentHeight ()D
      // 124: aload 0
      // 125: ldc2_w -5945880202998651738
      // 128: lload 7
      // 12a: pop2
      // 12b: pop2
      // 12c: invokevirtual org/rusherhack/client/api/ui/window/view/WindowView.getHeight ()D
      // 12f: ldc2_w 3.0
      // 132: dsub
      // 133: ldc2_w -5951866008838284368
      // 136: lload 7
      // 138: pop2
      // 139: pop2
      // 13a: invokevirtual org/rusherhack/client/api/utils/objects/Scrollbar.getRenderHeight (DDD)D
      // 13d: dstore 16
      // 13f: dload 3
      // 140: dload 5
      // 142: ldc2_w -5948144941552510284
      // 145: lload 7
      // 147: pop2
      // 148: pop2
      // 149: invokevirtual org/rusherhack/client/api/ui/window/content/WindowContent.isHovered (DD)Z
      // 14c: iload 9
      // 14e: ifne 23e
      // 151: ifeq 23d
      // 154: goto 165
      // 157: ldc2_w -5946361929920040615
      // 15a: lload 7
      // 15c: pop2
      // 15d: pop2
      // 15e: checkcast net/minecraft/class_151
      // 161: invokestatic org/rusherhack/client/impl/C_7EC181.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 164: athrow
      // 165: dload 3
      // 166: dload 12
      // 168: dcmpl
      // 169: iload 9
      // 16b: ifne 23e
      // 16e: goto 17f
      // 171: ldc2_w -5946361929920040615
      // 174: lload 7
      // 176: pop2
      // 177: pop2
      // 178: checkcast net/minecraft/class_151
      // 17b: invokestatic org/rusherhack/client/impl/C_7EC181.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 17e: athrow
      // 17f: iflt 23d
      // 182: goto 193
      // 185: ldc2_w -5946361929920040615
      // 188: lload 7
      // 18a: pop2
      // 18b: pop2
      // 18c: checkcast net/minecraft/class_151
      // 18f: invokestatic org/rusherhack/client/impl/C_7EC181.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 192: athrow
      // 193: dload 3
      // 194: dload 12
      // 196: ldc2_w 8.0
      // 199: dadd
      // 19a: dcmpg
      // 19b: iload 9
      // 19d: ifne 23e
      // 1a0: goto 1b1
      // 1a3: ldc2_w -5946361929920040615
      // 1a6: lload 7
      // 1a8: pop2
      // 1a9: pop2
      // 1aa: checkcast net/minecraft/class_151
      // 1ad: invokestatic org/rusherhack/client/impl/C_7EC181.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b0: athrow
      // 1b1: ifgt 23d
      // 1b4: goto 1c5
      // 1b7: ldc2_w -5946361929920040615
      // 1ba: lload 7
      // 1bc: pop2
      // 1bd: pop2
      // 1be: checkcast net/minecraft/class_151
      // 1c1: invokestatic org/rusherhack/client/impl/C_7EC181.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c4: athrow
      // 1c5: dload 5
      // 1c7: dload 14
      // 1c9: dcmpl
      // 1ca: iload 9
      // 1cc: ifne 23e
      // 1cf: goto 1e0
      // 1d2: ldc2_w -5946361929920040615
      // 1d5: lload 7
      // 1d7: pop2
      // 1d8: pop2
      // 1d9: checkcast net/minecraft/class_151
      // 1dc: invokestatic org/rusherhack/client/impl/C_7EC181.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1df: athrow
      // 1e0: iflt 23d
      // 1e3: goto 1f4
      // 1e6: ldc2_w -5946361929920040615
      // 1e9: lload 7
      // 1eb: pop2
      // 1ec: pop2
      // 1ed: checkcast net/minecraft/class_151
      // 1f0: invokestatic org/rusherhack/client/impl/C_7EC181.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1f3: athrow
      // 1f4: dload 5
      // 1f6: dload 14
      // 1f8: dload 16
      // 1fa: dadd
      // 1fb: dcmpg
      // 1fc: iload 9
      // 1fe: ifne 23e
      // 201: goto 212
      // 204: ldc2_w -5946361929920040615
      // 207: lload 7
      // 209: pop2
      // 20a: pop2
      // 20b: checkcast net/minecraft/class_151
      // 20e: invokestatic org/rusherhack/client/impl/C_7EC181.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 211: athrow
      // 212: ifgt 23d
      // 215: goto 226
      // 218: ldc2_w -5946361929920040615
      // 21b: lload 7
      // 21d: pop2
      // 21e: pop2
      // 21f: checkcast net/minecraft/class_151
      // 222: invokestatic org/rusherhack/client/impl/C_7EC181.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 225: athrow
      // 226: bipush 3
      // 227: bipush 5
      // 228: iand
      // 229: dup
      // 22a: dup
      // 22b: pop2
      // 22c: goto 241
      // 22f: ldc2_w -5946361929920040615
      // 232: lload 7
      // 234: pop2
      // 235: pop2
      // 236: checkcast net/minecraft/class_151
      // 239: invokestatic org/rusherhack/client/impl/C_7EC181.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 23c: athrow
      // 23d: bipush 0
      // 23e: bipush 1
      // 23f: dup
      // 240: pop2
      // 241: istore 2
      // 242: aload 0
      // 243: ldc2_w -5953189622885583497
      // 246: lload 7
      // 248: pop2
      // 249: pop2
      // 24a: invokevirtual org/rusherhack/client/api/ui/window/view/ScrollableView.isDraggingScrollbarGrip ()Z
      // 24d: iload 9
      // 24f: ifne 28e
      // 252: ifeq 28d
      // 255: goto 266
      // 258: ldc2_w -5946361929920040615
      // 25b: lload 7
      // 25d: pop2
      // 25e: pop2
      // 25f: checkcast net/minecraft/class_151
      // 262: invokestatic org/rusherhack/client/impl/C_7EC181.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 265: athrow
      // 266: aload 11
      // 268: ldc2_w -5952273491881128373
      // 26b: lload 7
      // 26d: pop2
      // 26e: pop2
      // 26f: invokevirtual java/awt/Color.darker ()Ljava/awt/Color;
      // 272: ldc2_w -5948276019913080523
      // 275: lload 7
      // 277: pop2
      // 278: pop2
      // 279: invokevirtual java/awt/Color.getRGB ()I
      // 27c: goto 2dc
      // 27f: ldc2_w -5946361929920040615
      // 282: lload 7
      // 284: pop2
      // 285: pop2
      // 286: checkcast net/minecraft/class_151
      // 289: invokestatic org/rusherhack/client/impl/C_7EC181.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 28c: athrow
      // 28d: iload 2
      // 28e: iload 9
      // 290: ifne 2cf
      // 293: aload 11
      // 295: swap
      // 296: ifeq 2d2
      // 299: goto 2aa
      // 29c: ldc2_w -5946361929920040615
      // 29f: lload 7
      // 2a1: pop2
      // 2a2: pop2
      // 2a3: checkcast net/minecraft/class_151
      // 2a6: invokestatic org/rusherhack/client/impl/C_7EC181.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2a9: athrow
      // 2aa: ldc2_w -5953503622677284707
      // 2ad: lload 7
      // 2af: pop2
      // 2b0: pop2
      // 2b1: invokevirtual java/awt/Color.brighter ()Ljava/awt/Color;
      // 2b4: ldc2_w -5948276019913080523
      // 2b7: lload 7
      // 2b9: pop2
      // 2ba: pop2
      // 2bb: invokevirtual java/awt/Color.getRGB ()I
      // 2be: goto 2cf
      // 2c1: ldc2_w -5946361929920040615
      // 2c4: lload 7
      // 2c6: pop2
      // 2c7: pop2
      // 2c8: checkcast net/minecraft/class_151
      // 2cb: invokestatic org/rusherhack/client/impl/C_7EC181.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2ce: athrow
      // 2cf: goto 2dc
      // 2d2: ldc2_w -5948276019913080523
      // 2d5: lload 7
      // 2d7: pop2
      // 2d8: pop2
      // 2d9: invokevirtual java/awt/Color.getRGB ()I
      // 2dc: istore 0
      // 2dd: aload 10
      // 2df: dload 12
      // 2e1: dload 14
      // 2e3: ldc2_w 8.0
      // 2e6: dload 16
      // 2e8: iload 0
      // 2e9: ldc2_w -5952420433415721145
      // 2ec: lload 7
      // 2ee: pop2
      // 2ef: pop2
      // 2f0: invokeinterface org/rusherhack/client/api/render/IRenderer2D.drawRectangle (DDDDI)V 10
      // 2f5: ldc2_w 10.0
      // 2f8: dreturn
   }

   @Override
   public void handleRenderViewContent(WindowView param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_7EC181.b J
      // 003: ldc2_w 79482261128513
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w 6050146932891782452
      // 00c: lload 6
      // 00e: invokedynamic Ü (JJ)I bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: istore 8
      // 015: aload 0
      // 016: astore 16
      // 018: aload 1
      // 019: dup
      // 01a: dup2
      // 01b: ldc2_w 6048514608420584403
      // 01e: lload 6
      // 020: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer2D; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 025: astore 9
      // 027: ldc2_w 6048261040072847018
      // 02a: lload 6
      // 02c: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: astore 10
      // 033: aload 16
      // 035: ldc2_w 6050207413114411635
      // 038: lload 6
      // 03a: invokedynamic ¢ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_8137F7; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: aload 1
      // 040: dup_x1
      // 041: ldc2_w 6051411659776702839
      // 044: lload 6
      // 046: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/feature/window/Window; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: ldc2_w 6049624886312207969
      // 04e: lload 6
      // 050: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: astore 11
      // 057: ldc2_w 6046911309825078171
      // 05a: lload 6
      // 05c: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: dstore 12
      // 063: ldc2_w 6047129231527290850
      // 066: lload 6
      // 068: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: dstore 14
      // 06f: instanceof org/rusherhack/client/api/ui/window/view/ListView
      // 072: iload 8
      // 074: ifne 3dc
      // 077: ifeq 3d8
      // 07a: goto 088
      // 07d: ldc2_w 6048945517035999185
      // 080: lload 6
      // 082: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: athrow
      // 088: aload 1
      // 089: checkcast org/rusherhack/client/api/ui/window/view/ListView
      // 08c: dup
      // 08d: astore 0
      // 08e: aload 9
      // 090: dload 12
      // 092: dup2_x1
      // 093: dload 14
      // 095: aload 0
      // 096: ldc2_w 6047286354971437603
      // 099: lload 6
      // 09b: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: aload 0
      // 0a1: ldc2_w 6049339010027231790
      // 0a4: lload 6
      // 0a6: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: fconst_1
      // 0ac: bipush 2
      // 0ad: bipush 5
      // 0ae: iand
      // 0af: bipush 1
      // 0b0: dup
      // 0b1: pop2
      // 0b2: ldc2_w 6049142991278758516
      // 0b5: lload 6
      // 0b7: invokedynamic p (Ljava/lang/Object;DDDDFIJJ)V bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: dstore 17
      // 0be: ldc2_w 6047890153136488523
      // 0c1: lload 6
      // 0c3: invokedynamic p (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: ldc2_w 6046363758475329284
      // 0cb: lload 6
      // 0cd: invokedynamic p (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: dup
      // 0d3: astore 19
      // 0d5: ldc2_w 6050025154733023027
      // 0d8: lload 6
      // 0da: invokedynamic p (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: ifeq 356
      // 0e2: aload 19
      // 0e4: ldc2_w 6050305979406205086
      // 0e7: lload 6
      // 0e9: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: checkcast org/rusherhack/client/api/ui/window/view/ListView$Column
      // 0f1: dup
      // 0f2: astore 20
      // 0f4: ldc2_w 6049875785704915738
      // 0f7: lload 6
      // 0f9: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: astore 21
      // 100: aload 0
      // 101: dup
      // 102: aload 20
      // 104: ldc2_w 6049500603370473300
      // 107: lload 6
      // 109: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: dstore 22
      // 110: iload 8
      // 112: ifne 357
      // 115: dload 2
      // 116: dload 4
      // 118: ldc2_w 6051603160170177596
      // 11b: lload 6
      // 11d: invokedynamic p (Ljava/lang/Object;DDJJ)Z bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: iload 8
      // 124: ifne 204
      // 127: goto 135
      // 12a: ldc2_w 6048945517035999185
      // 12d: lload 6
      // 12f: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: athrow
      // 135: ifeq 203
      // 138: goto 146
      // 13b: ldc2_w 6048945517035999185
      // 13e: lload 6
      // 140: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: athrow
      // 146: dload 2
      // 147: dload 17
      // 149: dcmpl
      // 14a: iload 8
      // 14c: ifne 204
      // 14f: goto 15d
      // 152: ldc2_w 6048945517035999185
      // 155: lload 6
      // 157: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: athrow
      // 15d: iflt 203
      // 160: goto 16e
      // 163: ldc2_w 6048945517035999185
      // 166: lload 6
      // 168: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: athrow
      // 16e: dload 2
      // 16f: dload 17
      // 171: dload 22
      // 173: dadd
      // 174: dcmpg
      // 175: iload 8
      // 177: ifne 204
      // 17a: goto 188
      // 17d: ldc2_w 6048945517035999185
      // 180: lload 6
      // 182: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: athrow
      // 188: ifgt 203
      // 18b: goto 199
      // 18e: ldc2_w 6048945517035999185
      // 191: lload 6
      // 193: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: athrow
      // 199: dload 4
      // 19b: dload 14
      // 19d: dcmpl
      // 19e: iload 8
      // 1a0: ifne 204
      // 1a3: goto 1b1
      // 1a6: ldc2_w 6048945517035999185
      // 1a9: lload 6
      // 1ab: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: athrow
      // 1b1: iflt 203
      // 1b4: goto 1c2
      // 1b7: ldc2_w 6048945517035999185
      // 1ba: lload 6
      // 1bc: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: athrow
      // 1c2: dload 4
      // 1c4: dload 14
      // 1c6: ldc2_w 12.0
      // 1c9: dadd
      // 1ca: dcmpg
      // 1cb: iload 8
      // 1cd: ifne 204
      // 1d0: goto 1de
      // 1d3: ldc2_w 6048945517035999185
      // 1d6: lload 6
      // 1d8: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: athrow
      // 1de: ifgt 203
      // 1e1: goto 1ef
      // 1e4: ldc2_w 6048945517035999185
      // 1e7: lload 6
      // 1e9: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee: athrow
      // 1ef: bipush 5
      // 1f0: bipush 2
      // 1f1: ishr
      // 1f2: dup
      // 1f3: dup
      // 1f4: pop2
      // 1f5: goto 207
      // 1f8: ldc2_w 6048945517035999185
      // 1fb: lload 6
      // 1fd: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: athrow
      // 203: bipush 0
      // 204: bipush 1
      // 205: dup
      // 206: pop2
      // 207: istore 24
      // 209: iload 24
      // 20b: ifeq 234
      // 20e: aload 16
      // 210: ldc2_w 6050207413114411635
      // 213: lload 6
      // 215: invokedynamic ¢ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_8137F7; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: aload 20
      // 21c: ldc2_w 6049537189739496049
      // 21f: lload 6
      // 221: invokedynamic c (Ljava/lang/Object;Lorg/rusherhack/client/api/ui/window/view/ListView$Column;JJ)V bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: goto 234
      // 229: ldc2_w 6048945517035999185
      // 22c: lload 6
      // 22e: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 233: athrow
      // 234: aload 0
      // 235: ldc2_w 6048684847608103625
      // 238: lload 6
      // 23a: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/ListView$Column; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23f: iload 8
      // 241: ifne 26e
      // 244: ifnull 2ec
      // 247: goto 255
      // 24a: ldc2_w 6048945517035999185
      // 24d: lload 6
      // 24f: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: athrow
      // 255: aload 0
      // 256: ldc2_w 6048684847608103625
      // 259: lload 6
      // 25b: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/ListView$Column; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 260: goto 26e
      // 263: ldc2_w 6048945517035999185
      // 266: lload 6
      // 268: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: athrow
      // 26e: aload 20
      // 270: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 273: ifeq 2ec
      // 276: ldc2_w 6.0
      // 279: dstore 25
      // 27b: dload 17
      // 27d: dload 22
      // 27f: dadd
      // 280: ldc2_w 3.0
      // 283: dsub
      // 284: ldc2_w 2.0
      // 287: dsub
      // 288: dstore 27
      // 28a: dload 14
      // 28c: ldc2_w 6.0
      // 28f: dadd
      // 290: dstore 29
      // 292: aload 9
      // 294: aload 0
      // 295: ldc2_w 6050525785386465013
      // 298: lload 6
      // 29a: invokedynamic p (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29f: istore 31
      // 2a1: dload 27
      // 2a3: dload 29
      // 2a5: ldc2_w 6.0
      // 2a8: iload 31
      // 2aa: ifeq 2bc
      // 2ad: dconst_0
      // 2ae: goto 2bf
      // 2b1: ldc2_w 6048945517035999185
      // 2b4: lload 6
      // 2b6: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bb: athrow
      // 2bc: ldc2_w 180.0
      // 2bf: ldc_w 0.5
      // 2c2: aload 11
      // 2c4: ldc2_w 6051455589642518461
      // 2c7: lload 6
      // 2c9: invokedynamic p (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ce: ldc2_w 6047439259632926220
      // 2d1: lload 6
      // 2d3: invokedynamic Á (JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d8: ldc2_w 6051455589642518461
      // 2db: lload 6
      // 2dd: invokedynamic p (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e2: ldc2_w 6051011626582170650
      // 2e5: lload 6
      // 2e7: invokedynamic p (Ljava/lang/Object;DDDDFIIJJ)V bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ec: aload 9
      // 2ee: dload 17
      // 2f0: dload 14
      // 2f2: dload 22
      // 2f4: ldc2_w 12.0
      // 2f7: ldc_w 0.7
      // 2fa: bipush 3
      // 2fb: bipush 4
      // 2fc: iand
      // 2fd: bipush 1
      // 2fe: dup
      // 2ff: pop2
      // 300: ldc_w 0.3
      // 303: ldc2_w 6048336126993963172
      // 306: lload 6
      // 308: invokedynamic Ü (IFJJ)I bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30d: ldc2_w 6047439259632926220
      // 310: lload 6
      // 312: invokedynamic Á (JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 317: ldc2_w 6051455589642518461
      // 31a: lload 6
      // 31c: invokedynamic p (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 321: ldc2_w 6049078863285294949
      // 324: lload 6
      // 326: invokedynamic p (Ljava/lang/Object;DDDDFIIJJ)V bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32b: aload 19
      // 32d: aload 10
      // 32f: aload 21
      // 331: dload 17
      // 333: ldc2_w 2.0
      // 336: dadd
      // 337: dload 14
      // 339: ldc2_w 2.0
      // 33c: dadd
      // 33d: bipush -1
      // 33e: bipush 1
      // 33f: dup
      // 340: pop2
      // 341: ldc2_w 6048151419621485508
      // 344: lload 6
      // 346: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;DDIJJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34b: dload 17
      // 34d: dload 22
      // 34f: dadd
      // 350: dstore 17
      // 352: pop2
      // 353: goto 0d5
      // 356: aload 0
      // 357: ldc2_w 6051664322514543267
      // 35a: lload 6
      // 35c: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/ListView$ListItemView; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 361: dload 12
      // 363: ldc2_w 6050902190139936514
      // 366: lload 6
      // 368: invokedynamic p (Ljava/lang/Object;DJJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36d: aload 0
      // 36e: ldc2_w 6051664322514543267
      // 371: lload 6
      // 373: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/ListView$ListItemView; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 378: dload 14
      // 37a: ldc2_w 12.0
      // 37d: dadd
      // 37e: ldc2_w 6046555245511093323
      // 381: lload 6
      // 383: invokedynamic p (Ljava/lang/Object;DJJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 388: aload 16
      // 38a: aload 0
      // 38b: dup
      // 38c: ldc2_w 6051664322514543267
      // 38f: lload 6
      // 391: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/ListView$ListItemView; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 396: aload 0
      // 397: dup_x2
      // 398: ldc2_w 6047286354971437603
      // 39b: lload 6
      // 39d: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a2: ldc2_w 6047691772130614721
      // 3a5: lload 6
      // 3a7: invokedynamic p (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ac: ldc2_w 6051664322514543267
      // 3af: lload 6
      // 3b1: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/ListView$ListItemView; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b6: aload 0
      // 3b7: ldc2_w 6049339010027231790
      // 3ba: lload 6
      // 3bc: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c1: ldc2_w 12.0
      // 3c4: dsub
      // 3c5: ldc2_w 6047946995363227336
      // 3c8: lload 6
      // 3ca: invokedynamic p (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cf: dload 2
      // 3d0: dload 4
      // 3d2: invokespecial org/rusherhack/client/api/ui/window/WindowViewHandlerBase.handleRenderViewContent (Lorg/rusherhack/client/api/ui/window/view/WindowView;DD)V
      // 3d5: pop2
      // 3d6: pop2
      // 3d7: return
      // 3d8: aload 1
      // 3d9: instanceof org/rusherhack/client/api/ui/window/view/TabbedView
      // 3dc: iload 8
      // 3de: ifne 990
      // 3e1: ifeq 979
      // 3e4: goto 3f2
      // 3e7: ldc2_w 6048945517035999185
      // 3ea: lload 6
      // 3ec: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f1: athrow
      // 3f2: aload 1
      // 3f3: checkcast org/rusherhack/client/api/ui/window/view/TabbedView
      // 3f6: dup
      // 3f7: astore 0
      // 3f8: dup
      // 3f9: ldc2_w 6051164390966116636
      // 3fc: lload 6
      // 3fe: invokedynamic p (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 403: astore 17
      // 405: ldc2_w 6048604550468750239
      // 408: lload 6
      // 40a: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/WindowView; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40f: dup
      // 410: astore 18
      // 412: ifnonnull 473
      // 415: aload 17
      // 417: ldc2_w 6050512974763746194
      // 41a: lload 6
      // 41c: invokedynamic p (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 421: iload 8
      // 423: ifne 47f
      // 426: goto 434
      // 429: ldc2_w 6048945517035999185
      // 42c: lload 6
      // 42e: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 433: athrow
      // 434: ifne 473
      // 437: goto 445
      // 43a: ldc2_w 6048945517035999185
      // 43d: lload 6
      // 43f: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 444: athrow
      // 445: aload 0
      // 446: aload 17
      // 448: bipush 2
      // 449: bipush 5
      // 44a: iand
      // 44b: bipush 1
      // 44c: dup
      // 44d: pop2
      // 44e: ldc2_w 6049287203653167222
      // 451: lload 6
      // 453: invokedynamic p (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 458: checkcast org/rusherhack/client/api/ui/window/view/WindowView
      // 45b: ldc2_w 6046792230964714272
      // 45e: lload 6
      // 460: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 465: goto 473
      // 468: ldc2_w 6048945517035999185
      // 46b: lload 6
      // 46d: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 472: athrow
      // 473: aload 17
      // 475: ldc2_w 6046454171746836290
      // 478: lload 6
      // 47a: invokedynamic p (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47f: bipush 2
      // 480: bipush 3
      // 481: ixor
      // 482: dup
      // 483: dup
      // 484: pop2
      // 485: iload 8
      // 487: ifne 4b1
      // 48a: if_icmpne 4af
      // 48d: goto 49b
      // 490: ldc2_w 6048945517035999185
      // 493: lload 6
      // 495: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49a: athrow
      // 49b: bipush 2
      // 49c: bipush 3
      // 49d: ixor
      // 49e: dup
      // 49f: dup
      // 4a0: pop2
      // 4a1: goto 4b3
      // 4a4: ldc2_w 6048945517035999185
      // 4a7: lload 6
      // 4a9: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ae: athrow
      // 4af: bipush 0
      // 4b0: bipush 1
      // 4b1: dup
      // 4b2: pop2
      // 4b3: istore 19
      // 4b5: aload 0
      // 4b6: ldc2_w 6050990333595031637
      // 4b9: lload 6
      // 4bb: invokedynamic p (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c0: ldc2_w 6050512974763746194
      // 4c3: lload 6
      // 4c5: invokedynamic p (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ca: iload 8
      // 4cc: ifne 4f5
      // 4cf: ifne 4f4
      // 4d2: goto 4e0
      // 4d5: ldc2_w 6048945517035999185
      // 4d8: lload 6
      // 4da: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4df: athrow
      // 4e0: bipush 3
      // 4e1: bipush 5
      // 4e2: iand
      // 4e3: dup
      // 4e4: dup
      // 4e5: pop2
      // 4e6: goto 4f8
      // 4e9: ldc2_w 6048945517035999185
      // 4ec: lload 6
      // 4ee: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f3: athrow
      // 4f4: bipush 0
      // 4f5: bipush 1
      // 4f6: dup
      // 4f7: pop2
      // 4f8: istore 20
      // 4fa: dload 12
      // 4fc: dstore 21
      // 4fe: dload 14
      // 500: dstore 23
      // 502: aload 0
      // 503: dup
      // 504: dup_x1
      // 505: ldc2_w 6047286354971437603
      // 508: lload 6
      // 50a: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50f: dstore 25
      // 511: ldc2_w 6046174759312167194
      // 514: lload 6
      // 516: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51b: dstore 27
      // 51d: ldc2_w 6051411659776702839
      // 520: lload 6
      // 522: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/feature/window/Window; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 527: instanceof org/rusherhack/client/api/feature/window/ResizeableWindow
      // 52a: iload 8
      // 52c: ifne 5ad
      // 52f: ifeq 5ab
      // 532: goto 540
      // 535: ldc2_w 6048945517035999185
      // 538: lload 6
      // 53a: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53f: athrow
      // 540: aload 0
      // 541: ldc2_w 6051411659776702839
      // 544: lload 6
      // 546: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/feature/window/Window; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54b: ldc2_w 6046629989055757179
      // 54e: lload 6
      // 550: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/WindowView; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 555: aload 0
      // 556: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 559: iload 8
      // 55b: ifne 5ad
      // 55e: goto 56c
      // 561: ldc2_w 6048945517035999185
      // 564: lload 6
      // 566: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56b: athrow
      // 56c: ifeq 5ab
      // 56f: goto 57d
      // 572: ldc2_w 6048945517035999185
      // 575: lload 6
      // 577: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57c: athrow
      // 57d: iload 20
      // 57f: iload 8
      // 581: ifne 5ad
      // 584: goto 592
      // 587: ldc2_w 6048945517035999185
      // 58a: lload 6
      // 58c: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 591: athrow
      // 592: ifne 5ab
      // 595: goto 5a3
      // 598: ldc2_w 6048945517035999185
      // 59b: lload 6
      // 59d: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a2: athrow
      // 5a3: dload 27
      // 5a5: ldc2_w 4.0
      // 5a8: dsub
      // 5a9: dstore 27
      // 5ab: iload 19
      // 5ad: ifne 872
      // 5b0: ldc2_w 2.0
      // 5b3: dstore 29
      // 5b5: aload 17
      // 5b7: aload 10
      // 5b9: ldc2_w 6050622365135403478
      // 5bc: lload 6
      // 5be: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c3: ldc2_w 4.0
      // 5c6: dadd
      // 5c7: dstore 31
      // 5c9: dload 14
      // 5cb: dconst_1
      // 5cc: dadd
      // 5cd: dstore 14
      // 5cf: dload 21
      // 5d1: dconst_1
      // 5d2: dadd
      // 5d3: dstore 21
      // 5d5: dload 23
      // 5d7: dload 31
      // 5d9: dconst_1
      // 5da: dadd
      // 5db: dadd
      // 5dc: dstore 23
      // 5de: dload 25
      // 5e0: ldc2_w 2.0
      // 5e3: dsub
      // 5e4: dstore 25
      // 5e6: dload 27
      // 5e8: dload 31
      // 5ea: dconst_1
      // 5eb: dadd
      // 5ec: dsub
      // 5ed: dstore 27
      // 5ef: dload 12
      // 5f1: dconst_1
      // 5f2: dadd
      // 5f3: dstore 12
      // 5f5: ldc2_w 6046363758475329284
      // 5f8: lload 6
      // 5fa: invokedynamic p (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ff: dup
      // 600: astore 33
      // 602: ldc2_w 6050025154733023027
      // 605: lload 6
      // 607: invokedynamic p (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60c: ifeq 872
      // 60f: aload 33
      // 611: ldc2_w 6050305979406205086
      // 614: lload 6
      // 616: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61b: checkcast org/rusherhack/client/api/ui/window/view/WindowView
      // 61e: dup
      // 61f: astore 34
      // 621: ldc2_w 6046650580028857778
      // 624: lload 6
      // 626: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62b: astore 35
      // 62d: aload 0
      // 62e: aload 10
      // 630: aload 35
      // 632: ldc2_w 6046402351262168958
      // 635: lload 6
      // 637: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63c: ldc2_w 4.0
      // 63f: dadd
      // 640: dstore 29
      // 642: dload 2
      // 643: iload 8
      // 645: ifne 88e
      // 648: dload 4
      // 64a: ldc2_w 6051603160170177596
      // 64d: lload 6
      // 64f: invokedynamic p (Ljava/lang/Object;DDJJ)Z bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 654: iload 8
      // 656: ifne 737
      // 659: goto 667
      // 65c: ldc2_w 6048945517035999185
      // 65f: lload 6
      // 661: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 666: athrow
      // 667: ifeq 736
      // 66a: goto 678
      // 66d: ldc2_w 6048945517035999185
      // 670: lload 6
      // 672: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 677: athrow
      // 678: dload 2
      // 679: dload 12
      // 67b: dcmpl
      // 67c: iload 8
      // 67e: ifne 737
      // 681: goto 68f
      // 684: ldc2_w 6048945517035999185
      // 687: lload 6
      // 689: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68e: athrow
      // 68f: iflt 736
      // 692: goto 6a0
      // 695: ldc2_w 6048945517035999185
      // 698: lload 6
      // 69a: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69f: athrow
      // 6a0: dload 2
      // 6a1: dload 12
      // 6a3: dload 29
      // 6a5: dadd
      // 6a6: dcmpg
      // 6a7: iload 8
      // 6a9: ifne 737
      // 6ac: goto 6ba
      // 6af: ldc2_w 6048945517035999185
      // 6b2: lload 6
      // 6b4: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b9: athrow
      // 6ba: ifgt 736
      // 6bd: goto 6cb
      // 6c0: ldc2_w 6048945517035999185
      // 6c3: lload 6
      // 6c5: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ca: athrow
      // 6cb: dload 4
      // 6cd: dload 14
      // 6cf: dconst_1
      // 6d0: dsub
      // 6d1: dcmpl
      // 6d2: iload 8
      // 6d4: ifne 737
      // 6d7: goto 6e5
      // 6da: ldc2_w 6048945517035999185
      // 6dd: lload 6
      // 6df: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e4: athrow
      // 6e5: iflt 736
      // 6e8: goto 6f6
      // 6eb: ldc2_w 6048945517035999185
      // 6ee: lload 6
      // 6f0: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f5: athrow
      // 6f6: dload 4
      // 6f8: dload 14
      // 6fa: dload 31
      // 6fc: dadd
      // 6fd: dcmpg
      // 6fe: iload 8
      // 700: ifne 737
      // 703: goto 711
      // 706: ldc2_w 6048945517035999185
      // 709: lload 6
      // 70b: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 710: athrow
      // 711: ifge 736
      // 714: goto 722
      // 717: ldc2_w 6048945517035999185
      // 71a: lload 6
      // 71c: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 721: athrow
      // 722: bipush 2
      // 723: bipush 3
      // 724: ixor
      // 725: dup
      // 726: dup
      // 727: pop2
      // 728: goto 73a
      // 72b: ldc2_w 6048945517035999185
      // 72e: lload 6
      // 730: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 735: athrow
      // 736: bipush 0
      // 737: bipush 1
      // 738: dup
      // 739: pop2
      // 73a: istore 36
      // 73c: aload 34
      // 73e: aload 18
      // 740: if_acmpne 757
      // 743: bipush 3
      // 744: bipush 5
      // 745: iand
      // 746: dup
      // 747: dup
      // 748: pop2
      // 749: goto 75b
      // 74c: ldc2_w 6048945517035999185
      // 74f: lload 6
      // 751: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 756: athrow
      // 757: bipush 0
      // 758: bipush 1
      // 759: dup
      // 75a: pop2
      // 75b: istore 37
      // 75d: iload 36
      // 75f: iload 8
      // 761: ifne 79d
      // 764: ifeq 79b
      // 767: goto 775
      // 76a: ldc2_w 6048945517035999185
      // 76d: lload 6
      // 76f: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 774: athrow
      // 775: aload 16
      // 777: ldc2_w 6050207413114411635
      // 77a: lload 6
      // 77c: invokedynamic ¢ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_8137F7; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 781: aload 34
      // 783: ldc2_w 6047785572391822759
      // 786: lload 6
      // 788: invokedynamic c (Ljava/lang/Object;Lorg/rusherhack/client/api/ui/window/view/WindowView;JJ)V bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78d: goto 79b
      // 790: ldc2_w 6048945517035999185
      // 793: lload 6
      // 795: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79a: athrow
      // 79b: iload 37
      // 79d: iload 8
      // 79f: ifne 7cf
      // 7a2: ifeq 7cd
      // 7a5: goto 7b3
      // 7a8: ldc2_w 6048945517035999185
      // 7ab: lload 6
      // 7ad: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b2: athrow
      // 7b3: aload 11
      // 7b5: ldc2_w 6051455589642518461
      // 7b8: lload 6
      // 7ba: invokedynamic p (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7bf: goto 824
      // 7c2: ldc2_w 6048945517035999185
      // 7c5: lload 6
      // 7c7: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7cc: athrow
      // 7cd: iload 36
      // 7cf: iload 8
      // 7d1: ifne 817
      // 7d4: aload 11
      // 7d6: swap
      // 7d7: ifeq 80d
      // 7da: goto 7e8
      // 7dd: ldc2_w 6048945517035999185
      // 7e0: lload 6
      // 7e2: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e7: athrow
      // 7e8: ldc2_w 6051455589642518461
      // 7eb: lload 6
      // 7ed: invokedynamic p (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f2: ldc_w 0.35
      // 7f5: ldc2_w 6048336126993963172
      // 7f8: lload 6
      // 7fa: invokedynamic Ü (IFJJ)I bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7ff: goto 824
      // 802: ldc2_w 6048945517035999185
      // 805: lload 6
      // 807: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80c: athrow
      // 80d: ldc2_w 6051455589642518461
      // 810: lload 6
      // 812: invokedynamic p (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 817: ldc_w 0.2
      // 81a: ldc2_w 6048336126993963172
      // 81d: lload 6
      // 81f: invokedynamic Ü (IFJJ)I bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 824: istore 34
      // 826: aload 33
      // 828: aload 10
      // 82a: aload 9
      // 82c: dload 12
      // 82e: dup2_x1
      // 82f: dload 14
      // 831: dload 29
      // 833: dload 31
      // 835: iload 34
      // 837: ldc2_w 6047399256955834831
      // 83a: lload 6
      // 83c: invokedynamic p (Ljava/lang/Object;DDDDIJJ)V bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 841: ldc2_w 2.0
      // 844: dadd
      // 845: dstore 38
      // 847: dload 14
      // 849: ldc2_w 2.0
      // 84c: dadd
      // 84d: dstore 40
      // 84f: aload 35
      // 851: dload 38
      // 853: dload 40
      // 855: bipush -1
      // 856: bipush 1
      // 857: dup
      // 858: pop2
      // 859: ldc2_w 6048151419621485508
      // 85c: lload 6
      // 85e: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;DDIJJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 863: dload 12
      // 865: dload 29
      // 867: ldc2_w 2.0
      // 86a: dadd
      // 86b: dadd
      // 86c: dstore 12
      // 86e: pop2
      // 86f: goto 602
      // 872: aload 18
      // 874: iload 8
      // 876: ifne 88c
      // 879: ifnull 908
      // 87c: goto 88a
      // 87f: ldc2_w 6048945517035999185
      // 882: lload 6
      // 884: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 889: athrow
      // 88a: aload 18
      // 88c: dload 21
      // 88e: ldc2_w 6050902190139936514
      // 891: lload 6
      // 893: invokedynamic p (Ljava/lang/Object;DJJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 898: aload 18
      // 89a: dload 23
      // 89c: ldc2_w 6046555245511093323
      // 89f: lload 6
      // 8a1: invokedynamic p (Ljava/lang/Object;DJJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a6: aload 16
      // 8a8: dload 27
      // 8aa: aload 18
      // 8ac: dup_x2
      // 8ad: dload 25
      // 8af: ldc2_w 6047691772130614721
      // 8b2: lload 6
      // 8b4: invokedynamic p (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b9: ldc2_w 6047946995363227336
      // 8bc: lload 6
      // 8be: invokedynamic p (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c3: aload 9
      // 8c5: dup_x1
      // 8c6: dload 21
      // 8c8: dload 23
      // 8ca: dload 25
      // 8cc: dload 27
      // 8ce: ldc2_w 6049746822431389256
      // 8d1: lload 6
      // 8d3: invokedynamic p (Ljava/lang/Object;DDDDJJ)V bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d8: ldc2_w 6051304498206989186
      // 8db: lload 6
      // 8dd: invokedynamic ¢ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/WindowHandlerBase; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e2: ldc2_w 6051503145601576962
      // 8e5: lload 6
      // 8e7: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/WindowContentHandlerBase; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8ec: aload 18
      // 8ee: dload 2
      // 8ef: dload 4
      // 8f1: aload 0
      // 8f2: ldc2_w 6048319446950364775
      // 8f5: lload 6
      // 8f7: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8fc: ldc2_w 6050383885199239973
      // 8ff: lload 6
      // 901: invokedynamic p (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 906: pop2
      // 907: pop2
      // 908: aload 9
      // 90a: aload 16
      // 90c: aload 9
      // 90e: aload 0
      // 90f: dup_x1
      // 910: aload 9
      // 912: dload 21
      // 914: dload 23
      // 916: dload 25
      // 918: dload 27
      // 91a: ldc_w 0.7
      // 91d: aload 11
      // 91f: ldc2_w 6051455589642518461
      // 922: lload 6
      // 924: invokedynamic p (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 929: ldc2_w 6049142991278758516
      // 92c: lload 6
      // 92e: invokedynamic p (Ljava/lang/Object;DDDDFIJJ)V bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 933: ldc2_w 6046911309825078171
      // 936: lload 6
      // 938: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93d: aload 0
      // 93e: ldc2_w 6047129231527290850
      // 941: lload 6
      // 943: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 948: aload 0
      // 949: ldc2_w 6047286354971437603
      // 94c: lload 6
      // 94e: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 953: aload 0
      // 954: ldc2_w 6049339010027231790
      // 957: lload 6
      // 959: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95e: ldc2_w 6049746822431389256
      // 961: lload 6
      // 963: invokedynamic p (Ljava/lang/Object;DDDDJJ)V bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 968: dload 2
      // 969: dload 4
      // 96b: invokespecial org/rusherhack/client/api/ui/window/WindowViewHandlerBase.handleRenderViewContent (Lorg/rusherhack/client/api/ui/window/view/WindowView;DD)V
      // 96e: ldc2_w 6050383885199239973
      // 971: lload 6
      // 973: invokedynamic p (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 978: return
      // 979: aload 1
      // 97a: iload 8
      // 97c: ifne 994
      // 97f: instanceof org/rusherhack/client/api/ui/window/view/ScrollableView
      // 982: goto 990
      // 985: ldc2_w 6048945517035999185
      // 988: lload 6
      // 98a: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98f: athrow
      // 990: ifeq b12
      // 993: aload 1
      // 994: checkcast org/rusherhack/client/api/ui/window/view/ScrollableView
      // 997: dup
      // 998: astore 10
      // 99a: dup
      // 99b: ldc2_w 6050248985819433403
      // 99e: lload 6
      // 9a0: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/utils/objects/Scrollbar; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a5: astore 17
      // 9a7: iload 8
      // 9a9: ifne 9d7
      // 9ac: ldc2_w 6046761061946100735
      // 9af: lload 6
      // 9b1: invokedynamic p (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b6: ifeq a97
      // 9b9: goto 9c7
      // 9bc: ldc2_w 6048945517035999185
      // 9bf: lload 6
      // 9c1: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c6: athrow
      // 9c7: aload 10
      // 9c9: goto 9d7
      // 9cc: ldc2_w 6048945517035999185
      // 9cf: lload 6
      // 9d1: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d6: athrow
      // 9d7: dup
      // 9d8: ldc2_w 6047129231527290850
      // 9db: lload 6
      // 9dd: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e2: dup2
      // 9e3: dstore 18
      // 9e5: dconst_1
      // 9e6: dadd
      // 9e7: aload 17
      // 9e9: aload 10
      // 9eb: ldc2_w 6049339010027231790
      // 9ee: lload 6
      // 9f0: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f5: aload 10
      // 9f7: ldc2_w 6047754197380026717
      // 9fa: lload 6
      // 9fc: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a01: aload 10
      // a03: ldc2_w 6049339010027231790
      // a06: lload 6
      // a08: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0d: ldc2_w 3.0
      // a10: dsub
      // a11: ldc2_w 6047571273337824514
      // a14: lload 6
      // a16: invokedynamic p (Ljava/lang/Object;DDDJJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1b: dadd
      // a1c: dstore 20
      // a1e: ldc2_w 6047754197380026717
      // a21: lload 6
      // a23: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a28: aload 10
      // a2a: ldc2_w 6049339010027231790
      // a2d: lload 6
      // a2f: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a34: ldc2_w 3.0
      // a37: dsub
      // a38: ddiv
      // a39: d2f
      // a3a: f2d
      // a3b: dstore 22
      // a3d: dload 4
      // a3f: dload 20
      // a41: dsub
      // a42: aload 10
      // a44: ldc2_w 6049408712970825199
      // a47: lload 6
      // a49: invokedynamic ¢ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4e: dsub
      // a4f: dload 22
      // a51: dmul
      // a52: dstore 24
      // a54: bipush 3
      // a55: bipush 1
      // a56: ishr
      // a57: aload 17
      // a59: dup_x1
      // a5a: dload 24
      // a5c: bipush 5
      // a5d: bipush 3
      // a5e: ishr
      // a5f: bipush 1
      // a60: dup
      // a61: pop2
      // a62: ldc2_w 6048792417869311986
      // a65: lload 6
      // a67: invokedynamic p (Ljava/lang/Object;DZJJ)V bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6c: bipush 1
      // a6d: dup
      // a6e: pop2
      // a6f: dconst_0
      // a70: aload 10
      // a72: ldc2_w 6047754197380026717
      // a75: lload 6
      // a77: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7c: aload 10
      // a7e: ldc2_w 6049339010027231790
      // a81: lload 6
      // a83: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a88: dsub
      // a89: ldc2_w 3.0
      // a8c: dadd
      // a8d: ldc2_w 6051109912753100409
      // a90: lload 6
      // a92: invokedynamic p (Ljava/lang/Object;ZDDJJ)V bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a97: aload 16
      // a99: dup
      // a9a: aload 10
      // a9c: dup_x1
      // a9d: aload 17
      // a9f: dload 2
      // aa0: dload 4
      // aa2: ldc2_w 6048841561500522103
      // aa5: lload 6
      // aa7: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;DDJJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aac: ldc2_w 0.5
      // aaf: dadd
      // ab0: dstore 18
      // ab2: dload 2
      // ab3: aload 9
      // ab5: aload 10
      // ab7: dup
      // ab8: dload 18
      // aba: dneg
      // abb: ldc2_w 6049948969969088077
      // abe: lload 6
      // ac0: invokedynamic p (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac5: ldc2_w 6046911309825078171
      // ac8: lload 6
      // aca: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // acf: aload 10
      // ad1: ldc2_w 6047129231527290850
      // ad4: lload 6
      // ad6: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // adb: aload 10
      // add: ldc2_w 6047286354971437603
      // ae0: lload 6
      // ae2: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae7: dload 18
      // ae9: dsub
      // aea: aload 10
      // aec: ldc2_w 6049339010027231790
      // aef: lload 6
      // af1: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af6: ldc2_w 6049746822431389256
      // af9: lload 6
      // afb: invokedynamic p (Ljava/lang/Object;DDDDJJ)V bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b00: dload 4
      // b02: invokespecial org/rusherhack/client/api/ui/window/WindowViewHandlerBase.handleRenderViewContent (Lorg/rusherhack/client/api/ui/window/view/WindowView;DD)V
      // b05: aload 9
      // b07: ldc2_w 6050383885199239973
      // b0a: lload 6
      // b0c: invokedynamic p (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b11: return
      // b12: aload 16
      // b14: aload 1
      // b15: dload 2
      // b16: dload 4
      // b18: invokespecial org/rusherhack/client/api/ui/window/WindowViewHandlerBase.handleRenderViewContent (Lorg/rusherhack/client/api/ui/window/view/WindowView;DD)V
      // b1b: return
   }

   @Override
   public boolean handleViewMouseClicked(WindowView param1, double param2, double param4, int param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_7EC181.b J
      // 003: ldc2_w 29866437095205
      // 006: lxor
      // 007: lstore 7
      // 009: ldc2_w 4147978094878229385
      // 00c: lload 7
      // 00e: invokedynamic Ü (JJ)I bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: istore 9
      // 015: aload 0
      // 016: aload 1
      // 017: astore 0
      // 018: astore 1
      // 019: aload 0
      // 01a: dload 2
      // 01b: dload 4
      // 01d: ldc2_w 4152264305489497688
      // 020: lload 7
      // 022: invokedynamic p (Ljava/lang/Object;DDJJ)Z bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: iload 9
      // 029: ifeq 373
      // 02c: ifeq 36f
      // 02f: goto 03d
      // 032: ldc2_w 4149636624079136181
      // 035: lload 7
      // 037: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: athrow
      // 03d: aload 0
      // 03e: instanceof org/rusherhack/client/api/ui/window/view/ScrollableView
      // 041: iload 9
      // 043: ifeq 28a
      // 046: goto 054
      // 049: ldc2_w 4149636624079136181
      // 04c: lload 7
      // 04e: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: athrow
      // 054: ifeq 286
      // 057: goto 065
      // 05a: ldc2_w 4149636624079136181
      // 05d: lload 7
      // 05f: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: athrow
      // 065: aload 0
      // 066: checkcast org/rusherhack/client/api/ui/window/view/ScrollableView
      // 069: dup
      // 06a: astore 10
      // 06c: dup
      // 06d: dup2
      // 06e: ldc2_w 4147431167945415167
      // 071: lload 7
      // 073: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: aload 10
      // 07a: dup_x2
      // 07b: ldc2_w 4145587123716407367
      // 07e: lload 7
      // 080: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: dadd
      // 086: ldc2_w 10.0
      // 089: dsub
      // 08a: dstore 13
      // 08c: ldc2_w 4147785153546014086
      // 08f: lload 7
      // 091: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: dstore 15
      // 098: ldc2_w 4149999605623910474
      // 09b: lload 7
      // 09d: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: dstore 17
      // 0a4: ldc2_w 4146024179648019257
      // 0a7: lload 7
      // 0a9: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: dstore 19
      // 0b0: ldc2_w 4148266805627721624
      // 0b3: lload 7
      // 0b5: invokedynamic p (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: iload 9
      // 0bc: ifeq 373
      // 0bf: ifeq 36f
      // 0c2: goto 0d0
      // 0c5: ldc2_w 4149636624079136181
      // 0c8: lload 7
      // 0ca: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: athrow
      // 0d0: dload 2
      // 0d1: dload 13
      // 0d3: dcmpl
      // 0d4: iload 9
      // 0d6: ifeq 373
      // 0d9: goto 0e7
      // 0dc: ldc2_w 4149636624079136181
      // 0df: lload 7
      // 0e1: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: athrow
      // 0e7: iflt 36f
      // 0ea: goto 0f8
      // 0ed: ldc2_w 4149636624079136181
      // 0f0: lload 7
      // 0f2: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: athrow
      // 0f8: dload 2
      // 0f9: dload 13
      // 0fb: ldc2_w 10.0
      // 0fe: dadd
      // 0ff: dcmpg
      // 100: iload 9
      // 102: ifeq 373
      // 105: goto 113
      // 108: ldc2_w 4149636624079136181
      // 10b: lload 7
      // 10d: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: athrow
      // 113: ifgt 36f
      // 116: goto 124
      // 119: ldc2_w 4149636624079136181
      // 11c: lload 7
      // 11e: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: athrow
      // 124: dload 4
      // 126: dload 15
      // 128: dcmpl
      // 129: iload 9
      // 12b: ifeq 373
      // 12e: goto 13c
      // 131: ldc2_w 4149636624079136181
      // 134: lload 7
      // 136: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: athrow
      // 13c: iflt 36f
      // 13f: goto 14d
      // 142: ldc2_w 4149636624079136181
      // 145: lload 7
      // 147: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: athrow
      // 14d: dload 4
      // 14f: dload 15
      // 151: dload 17
      // 153: dadd
      // 154: dcmpg
      // 155: iload 9
      // 157: ifeq 373
      // 15a: goto 168
      // 15d: ldc2_w 4149636624079136181
      // 160: lload 7
      // 162: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: athrow
      // 168: ifgt 36f
      // 16b: goto 179
      // 16e: ldc2_w 4149636624079136181
      // 171: lload 7
      // 173: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: athrow
      // 179: aload 10
      // 17b: ldc2_w 4148551953619624927
      // 17e: lload 7
      // 180: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/utils/objects/Scrollbar; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: astore 21
      // 187: dload 13
      // 189: dconst_1
      // 18a: dadd
      // 18b: dstore 13
      // 18d: dload 15
      // 18f: dconst_1
      // 190: dadd
      // 191: aload 21
      // 193: dload 19
      // 195: dload 17
      // 197: dup2_x2
      // 198: ldc2_w 2.0
      // 19b: dsub
      // 19c: ldc2_w 4145872867118485350
      // 19f: lload 7
      // 1a1: invokedynamic p (Ljava/lang/Object;DDDJJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: dadd
      // 1a7: dstore 15
      // 1a9: ldc2_w 8.0
      // 1ac: pop2
      // 1ad: aload 21
      // 1af: dload 19
      // 1b1: dload 17
      // 1b3: dup2_x2
      // 1b4: ldc2_w 2.0
      // 1b7: dsub
      // 1b8: ldc2_w 4146274515950587740
      // 1bb: lload 7
      // 1bd: invokedynamic p (Ljava/lang/Object;DDDJJ)D bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: dstore 17
      // 1c4: dload 2
      // 1c5: dload 13
      // 1c7: dcmpl
      // 1c8: iload 9
      // 1ca: ifeq 373
      // 1cd: iflt 36f
      // 1d0: goto 1de
      // 1d3: ldc2_w 4149636624079136181
      // 1d6: lload 7
      // 1d8: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: athrow
      // 1de: dload 2
      // 1df: dload 13
      // 1e1: ldc2_w 8.0
      // 1e4: dadd
      // 1e5: dcmpg
      // 1e6: iload 9
      // 1e8: ifeq 373
      // 1eb: goto 1f9
      // 1ee: ldc2_w 4149636624079136181
      // 1f1: lload 7
      // 1f3: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: athrow
      // 1f9: ifgt 36f
      // 1fc: goto 20a
      // 1ff: ldc2_w 4149636624079136181
      // 202: lload 7
      // 204: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: athrow
      // 20a: dload 4
      // 20c: dload 15
      // 20e: dcmpl
      // 20f: iload 9
      // 211: ifeq 373
      // 214: goto 222
      // 217: ldc2_w 4149636624079136181
      // 21a: lload 7
      // 21c: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: athrow
      // 222: iflt 36f
      // 225: goto 233
      // 228: ldc2_w 4149636624079136181
      // 22b: lload 7
      // 22d: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: athrow
      // 233: dload 4
      // 235: dload 15
      // 237: dload 17
      // 239: dadd
      // 23a: dcmpg
      // 23b: iload 9
      // 23d: ifeq 373
      // 240: goto 24e
      // 243: ldc2_w 4149636624079136181
      // 246: lload 7
      // 248: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24d: athrow
      // 24e: ifgt 36f
      // 251: goto 25f
      // 254: ldc2_w 4149636624079136181
      // 257: lload 7
      // 259: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25e: athrow
      // 25f: aload 10
      // 261: bipush 3
      // 262: bipush 1
      // 263: ishr
      // 264: dup
      // 265: dup_x2
      // 266: dup
      // 267: pop2
      // 268: dload 4
      // 26a: dload 15
      // 26c: dsub
      // 26d: ldc2_w 4148960464957812554
      // 270: lload 7
      // 272: invokedynamic p (Ljava/lang/Object;ZDJJ)V bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 277: bipush 1
      // 278: dup
      // 279: pop2
      // 27a: ireturn
      // 27b: ldc2_w 4149636624079136181
      // 27e: lload 7
      // 280: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 285: athrow
      // 286: aload 0
      // 287: instanceof org/rusherhack/client/api/ui/window/view/TabbedView
      // 28a: iload 9
      // 28c: ifeq 308
      // 28f: ifeq 304
      // 292: goto 2a0
      // 295: ldc2_w 4149636624079136181
      // 298: lload 7
      // 29a: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29f: athrow
      // 2a0: aload 0
      // 2a1: checkcast org/rusherhack/client/api/ui/window/view/TabbedView
      // 2a4: astore 11
      // 2a6: aload 1
      // 2a7: ldc2_w 4148647544323436567
      // 2aa: lload 7
      // 2ac: invokedynamic ¢ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_8137F7; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b1: ldc2_w 4146231477778698179
      // 2b4: lload 7
      // 2b6: invokedynamic ¢ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/WindowView; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bb: iload 9
      // 2bd: ifeq 305
      // 2c0: ifnull 304
      // 2c3: goto 2d1
      // 2c6: ldc2_w 4149636624079136181
      // 2c9: lload 7
      // 2cb: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d0: athrow
      // 2d1: bipush 2
      // 2d2: bipush 3
      // 2d3: ixor
      // 2d4: aload 11
      // 2d6: aload 1
      // 2d7: ldc2_w 4148647544323436567
      // 2da: lload 7
      // 2dc: invokedynamic ¢ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_8137F7; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e1: ldc2_w 4146231477778698179
      // 2e4: lload 7
      // 2e6: invokedynamic ¢ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/WindowView; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2eb: ldc2_w 4147487735899304260
      // 2ee: lload 7
      // 2f0: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f5: bipush 1
      // 2f6: dup
      // 2f7: pop2
      // 2f8: ireturn
      // 2f9: ldc2_w 4149636624079136181
      // 2fc: lload 7
      // 2fe: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 303: athrow
      // 304: aload 0
      // 305: instanceof org/rusherhack/client/api/ui/window/view/ListView
      // 308: iload 9
      // 30a: ifeq 373
      // 30d: ifeq 36f
      // 310: goto 31e
      // 313: ldc2_w 4149636624079136181
      // 316: lload 7
      // 318: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31d: athrow
      // 31e: aload 0
      // 31f: checkcast org/rusherhack/client/api/ui/window/view/ListView
      // 322: astore 12
      // 324: aload 1
      // 325: ldc2_w 4148647544323436567
      // 328: lload 7
      // 32a: invokedynamic ¢ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_8137F7; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32f: ldc2_w 4147838782564952085
      // 332: lload 7
      // 334: invokedynamic ¢ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/ListView$Column; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 339: ifnull 36f
      // 33c: bipush 2
      // 33d: bipush 3
      // 33e: ixor
      // 33f: aload 12
      // 341: aload 1
      // 342: ldc2_w 4148647544323436567
      // 345: lload 7
      // 347: invokedynamic ¢ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_8137F7; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34c: ldc2_w 4147838782564952085
      // 34f: lload 7
      // 351: invokedynamic ¢ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/ListView$Column; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 356: ldc2_w 4145635799742705249
      // 359: lload 7
      // 35b: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 360: bipush 1
      // 361: dup
      // 362: pop2
      // 363: ireturn
      // 364: ldc2_w 4149636624079136181
      // 367: lload 7
      // 369: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36e: athrow
      // 36f: bipush 0
      // 370: bipush 1
      // 371: dup
      // 372: pop2
      // 373: istore 10
      // 375: aload 0
      // 376: iload 9
      // 378: ifeq 439
      // 37b: instanceof org/rusherhack/client/api/ui/window/view/TabbedView
      // 37e: ifeq 438
      // 381: goto 38f
      // 384: ldc2_w 4149636624079136181
      // 387: lload 7
      // 389: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38e: athrow
      // 38f: aload 0
      // 390: checkcast org/rusherhack/client/api/ui/window/view/TabbedView
      // 393: dup
      // 394: astore 11
      // 396: ldc2_w 4149124408007401979
      // 399: lload 7
      // 39b: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/WindowView; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a0: dup
      // 3a1: astore 12
      // 3a3: iload 9
      // 3a5: ifeq 439
      // 3a8: ifnull 438
      // 3ab: goto 3b9
      // 3ae: ldc2_w 4149636624079136181
      // 3b1: lload 7
      // 3b3: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b8: athrow
      // 3b9: aload 12
      // 3bb: iload 9
      // 3bd: ifeq 439
      // 3c0: goto 3ce
      // 3c3: ldc2_w 4149636624079136181
      // 3c6: lload 7
      // 3c8: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cd: athrow
      // 3ce: dload 2
      // 3cf: dload 4
      // 3d1: ldc2_w 4152264305489497688
      // 3d4: lload 7
      // 3d6: invokedynamic p (Ljava/lang/Object;DDJJ)Z bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3db: ifeq 438
      // 3de: goto 3ec
      // 3e1: ldc2_w 4149636624079136181
      // 3e4: lload 7
      // 3e6: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3eb: athrow
      // 3ec: aload 1
      // 3ed: aload 12
      // 3ef: dload 2
      // 3f0: dload 4
      // 3f2: iload 6
      // 3f4: ldc2_w 4146782119958741730
      // 3f7: lload 7
      // 3f9: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;DDIJJ)Z bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fe: iload 9
      // 400: ifeq 436
      // 403: goto 411
      // 406: ldc2_w 4149636624079136181
      // 409: lload 7
      // 40b: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 410: athrow
      // 411: ifeq 438
      // 414: goto 422
      // 417: ldc2_w 4149636624079136181
      // 41a: lload 7
      // 41c: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 421: athrow
      // 422: bipush 4
      // 423: bipush 5
      // 424: ixor
      // 425: dup
      // 426: dup
      // 427: pop2
      // 428: goto 436
      // 42b: ldc2_w 4149636624079136181
      // 42e: lload 7
      // 430: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 435: athrow
      // 436: istore 10
      // 438: aload 0
      // 439: ldc2_w 4149555030794714179
      // 43c: lload 7
      // 43e: invokedynamic p (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 443: ldc2_w 4146879218398582112
      // 446: lload 7
      // 448: invokedynamic p (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44d: astore 11
      // 44f: aload 11
      // 451: ldc2_w 4148469134770140503
      // 454: lload 7
      // 456: invokedynamic p (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45b: ifeq 562
      // 45e: aload 11
      // 460: ldc2_w 4148750233762966266
      // 463: lload 7
      // 465: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46a: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 46d: astore 12
      // 46f: aload 1
      // 470: ldc2_w 4152000004354388454
      // 473: lload 7
      // 475: invokedynamic ¢ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/WindowHandlerBase; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47a: ldc2_w 4152056538138335846
      // 47d: lload 7
      // 47f: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/WindowContentHandlerBase; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 484: aload 12
      // 486: dload 2
      // 487: dload 4
      // 489: iload 6
      // 48b: aload 0
      // 48c: ldc2_w 4151798317598985571
      // 48f: lload 7
      // 491: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;DDILjava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 496: iload 9
      // 498: ifeq 570
      // 49b: iload 9
      // 49d: ifeq 4ce
      // 4a0: goto 4ae
      // 4a3: ldc2_w 4149636624079136181
      // 4a6: lload 7
      // 4a8: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ad: athrow
      // 4ae: ifeq 4cc
      // 4b1: goto 4bf
      // 4b4: ldc2_w 4149636624079136181
      // 4b7: lload 7
      // 4b9: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4be: athrow
      // 4bf: bipush 4
      // 4c0: bipush 5
      // 4c1: ixor
      // 4c2: dup
      // 4c3: dup
      // 4c4: pop2
      // 4c5: istore 10
      // 4c7: iload 9
      // 4c9: ifne 44f
      // 4cc: iload 6
      // 4ce: iload 9
      // 4d0: ifeq 50c
      // 4d3: bipush 3
      // 4d4: bipush 1
      // 4d5: ishr
      // 4d6: dup
      // 4d7: dup
      // 4d8: pop2
      // 4d9: if_icmpne 44f
      // 4dc: goto 4ea
      // 4df: ldc2_w 4149636624079136181
      // 4e2: lload 7
      // 4e4: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e9: athrow
      // 4ea: aload 12
      // 4ec: iload 9
      // 4ee: ifeq 511
      // 4f1: dload 2
      // 4f2: dload 4
      // 4f4: ldc2_w 4152264305489497688
      // 4f7: lload 7
      // 4f9: invokedynamic p (Ljava/lang/Object;DDJJ)Z bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fe: goto 50c
      // 501: ldc2_w 4149636624079136181
      // 504: lload 7
      // 506: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50b: athrow
      // 50c: ifeq 44f
      // 50f: aload 12
      // 511: ldc2_w 4149269383000480349
      // 514: lload 7
      // 516: invokedynamic p (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51b: iload 9
      // 51d: ifeq 546
      // 520: ifnull 44f
      // 523: goto 531
      // 526: ldc2_w 4149636624079136181
      // 529: lload 7
      // 52b: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 530: athrow
      // 531: aload 1
      // 532: ldc2_w 4148647544323436567
      // 535: lload 7
      // 537: invokedynamic ¢ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_8137F7; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53c: ldc2_w 4149871774079418403
      // 53f: lload 7
      // 541: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 546: aload 12
      // 548: ldc2_w 4149269383000480349
      // 54b: lload 7
      // 54d: invokedynamic p (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 552: ldc2_w 4146537626308403241
      // 555: lload 7
      // 557: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55c: pop
      // 55d: iload 9
      // 55f: ifne 44f
      // 562: aload 0
      // 563: dload 2
      // 564: dload 4
      // 566: ldc2_w 4152264305489497688
      // 569: lload 7
      // 56b: invokedynamic p (Ljava/lang/Object;DDJJ)Z bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 570: iload 9
      // 572: ifeq 61c
      // 575: ifeq 61a
      // 578: goto 586
      // 57b: ldc2_w 4149636624079136181
      // 57e: lload 7
      // 580: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 585: athrow
      // 586: iload 6
      // 588: iload 9
      // 58a: ifeq 61c
      // 58d: goto 59b
      // 590: ldc2_w 4149636624079136181
      // 593: lload 7
      // 595: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59a: athrow
      // 59b: bipush 4
      // 59c: bipush 5
      // 59d: ixor
      // 59e: dup
      // 59f: dup
      // 5a0: pop2
      // 5a1: if_icmpne 61a
      // 5a4: goto 5b2
      // 5a7: ldc2_w 4149636624079136181
      // 5aa: lload 7
      // 5ac: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b1: athrow
      // 5b2: aload 0
      // 5b3: ldc2_w 4149269383000480349
      // 5b6: lload 7
      // 5b8: invokedynamic p (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5bd: iload 9
      // 5bf: ifeq 604
      // 5c2: goto 5d0
      // 5c5: ldc2_w 4149636624079136181
      // 5c8: lload 7
      // 5ca: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5cf: athrow
      // 5d0: ifnull 61a
      // 5d3: goto 5e1
      // 5d6: ldc2_w 4149636624079136181
      // 5d9: lload 7
      // 5db: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e0: athrow
      // 5e1: aload 1
      // 5e2: ldc2_w 4148647544323436567
      // 5e5: lload 7
      // 5e7: invokedynamic ¢ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_8137F7; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ec: ldc2_w 4149871774079418403
      // 5ef: lload 7
      // 5f1: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f6: goto 604
      // 5f9: ldc2_w 4149636624079136181
      // 5fc: lload 7
      // 5fe: invokedynamic Ü (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 603: athrow
      // 604: aload 0
      // 605: ldc2_w 4149269383000480349
      // 608: lload 7
      // 60a: invokedynamic p (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60f: ldc2_w 4146537626308403241
      // 612: lload 7
      // 614: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_7EC181.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 619: pop
      // 61a: iload 10
      // 61c: ireturn
   }

   public C_7EC181(C_8137F7 var1, C_8137F7 var2) {
      super(var2);
      this.ϡ = var1;
   }

   static {
      b();
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      } else {
         Object var5 = e[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 43;
               case 1 -> 34;
               case 2 -> 58;
               case 3 -> 35;
               case 4 -> 63;
               case 5 -> 14;
               case 6 -> 40;
               case 7 -> 50;
               case 8 -> 59;
               case 9 -> 24;
               case 10 -> 32;
               case 11 -> 51;
               case 12 -> 12;
               case 13 -> 20;
               case 14 -> 62;
               case 15 -> 23;
               case 16 -> 21;
               case 17 -> 10;
               case 18 -> 52;
               case 19 -> 53;
               case 20 -> 2;
               case 21 -> 39;
               case 22 -> 5;
               case 23 -> 8;
               case 24 -> 27;
               case 25 -> 31;
               case 26 -> 57;
               case 27 -> 44;
               case 28 -> 18;
               case 29 -> 46;
               case 30 -> 15;
               case 31 -> 29;
               case 32 -> 28;
               case 33 -> 48;
               case 34 -> 6;
               case 35 -> 0;
               case 36 -> 60;
               case 37 -> 13;
               case 38 -> 36;
               case 39 -> 42;
               case 40 -> 30;
               case 41 -> 61;
               case 42 -> 55;
               case 43 -> 9;
               case 44 -> 26;
               case 45 -> 49;
               case 46 -> 38;
               case 47 -> 41;
               case 48 -> 56;
               case 49 -> 47;
               case 50 -> 33;
               case 51 -> 22;
               case 52 -> 11;
               case 53 -> 37;
               case 54 -> 25;
               case 55 -> 16;
               case 56 -> 4;
               case 57 -> 3;
               case 58 -> 19;
               case 59 -> 54;
               case 60 -> 1;
               case 61 -> 7;
               case 62 -> 17;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      e[0] = "\tQ\u0014I\u0007N\u0015K\u0016\u0015\u001dZ\u0005H]\u0004\u0019R\u0003M\u0007I\u0014K\u000f\r\u0006\u000e[L\u000fM\u0017\b\u0002\u0015\u0005L\u001d\u0013\u0010U\u0012\r$\u000e\u001b_\tT0\b\u001bO\u0003M\u0007";
      e[1] = double.class;
      f[1] = "java/lang/Double";
      e[2] = "\u001d$\u00182{\u0018\u0001>\u001ana\f\u0011=Q\u007ff\u001f\u0017x\u0016r}\b\u00000\u001e\u007fl\u001e\\\u001f1}d\b\u0016";
      e[3] = "\u0015:+ML\u0016\u001e5:\u00021\u000e\r23K";
      e[4] = "x:Of_7d M:E#t#\u0006+A+r&\\fL2~f]!\u00035~&L'Zla!M?\u0003\u0011t:G$A#u$M\u001eD'`";
      e[5] = boolean.class;
      f[5] = "java/lang/Boolean";
      e[6] = "Qea0Y\nM\u007fclC\u001e]|(}G\u0016[yr0J\u000fW9sw\u0005\bWybq\\QH~ci\u0005+_ud{O)Wrq";
      e[7] = ".H<6\u0003\f2R>j\u0019\u0018\"Qu{\u001d\u0010$T/6\u0010\t(\u0014.q_\u000e(T?w\u0006W7S>o_.(T?w\u0006/(_,";
      e[8] = void.class;
      f[8] = "java/lang/Void";
      e[9] = ")Z(]a\u001d5@*\u0001{\t%Ca\u0010\u007f\u0001#F;]r\u0018/\u0006=\u0016}\f#Za\u0015|\u00062\u0006\u00065|\u00062z*\u001dw\r4M=";
      e[10] = "$>8!T\u001c:6\"n6\u0000=+";
      e[11] = int.class;
      f[11] = "java/lang/Integer";
      e[12] = "!\"Q\u0003TP=8S_ND-;\u0018NJL+>B\u0003GU'~PHGQ;\"S\u0003QL 4YZ\br'>RBQ";
      e[13] = "\u001f}9\u0016v\t\u0001u#Y\u0011\b\u0010n.\u00037\u000e";
      e[14] = ",#\u0010IPV09\u0012\u0015JB :Y\u0004NJ&?\u0003ICS*\u007f\u0002\u000e\fT*?\u0013\bU\r\u00148\u0019\u0003MT\u0000>\u0019\u0013GM7\u0019\u0016\tFO&#5\u0006QF";
      e[15] = "\u0001(tf:|\u001d2v: h\r1=+$`\u000b4gf!d\u001e6=Ԁ";
      e[16] = "\u001b\u0010!t\"|\u0007\n#(8h\u0017\th9<`\u0011\f2t1y\u001dL33~~\u001d\f\"5''\u0002\u000b#-~E\u001d\u00112\f9l\u0003";
      e[17] = "\u0005</Vp3\u0019&-\nj'\t%f\u001bn/\u000f <Vc6\u0003`=\fk*\u0019`'\u001ah#\t:;VQ%\u0018!$\u0014`'\u0018";
      e[18] = "v\u00054G\u0011\u0000j\u001f6\u001b\u000b\u0014z\u001c}\n\u000f\u001c|\u0019'G\u0002\u0005pY!\f\r\u0011|\u0005} 1\u0010w\u00136\u001b\u0006\u0007+3";
      e[19] = "f)\u0001Z5b{<Yxtoc:";
      e[20] = "</\f48F7 \u001d{YH<+\u0019!";
      e[21] = "\u001bl\u00141?\u001c\u0007v\u0016m%\b\u0017u]|!\u0000\u0011p\u00071$\u0004\u0004r]˟";
      e[22] = "3`]\u001bM\f3`JGA\u0003)+JYA\u0016.Z\u0018\u0000\u0011";
      e[23] = float.class;
      f[23] = "java/lang/Float";
      e[24] = "\u0001Jyn\u007f5\u001dP{2e!\rS0#a)\u000bVjnl0\u0007\u0016k)#7\u0007Vz/zn\u0018Q{7#\f\u0007Kj\u0016d%\u0019\u001c]/a5\u0003V";
      e[25] = "gQqShA{Ks\u000frUkH8\u001euFm\rc\tsX{\rU\u0012v[zvb\u0014vG";
      e[26] = "\u0001kaL V\u001dqc\u0010:B\rr(\u0001>J\u000bwrL3S\u00077t\u0007<G\u000bk(+\u0001@\u0007ju\r B\fuc";
      e[27] = "\u0001\u001a\u0019\b\u0002M\u001d\u0000\u001bT\u0018Y\r\u0003PE\u001cQ\u000b\u0006\n\b\u0019U\u001e\u0004PҬ";
      e[28] = "~t):_\nbn+fE\u001erm`wA\u0016th::L\u000fx(;}\u0003\bxh*{ZQgo+c\u0003,xk>xH)xc9";
      e[29] = "U]V@Z\u0005IGT\u001c@\u0011YD\u001f\rD\u0019_AE@I\u0000S\u0001D\u0007\u0006\u0007SAU\u0001_^mF_\nG\u0007rN_\nD\u0015HmP\u001dM";
      e[30] = "\u0000p\u0016o\u00152\u001cj\u00143\u000f&\fi_\"\u000b.\nl\u0005o\u00067\u0006,\u0004(I0\u0006l\u0015.\u0010i\u0019k\u00146I\u000b\u0006q\u0005\u0017\u000e\"\u0018&=(\u00143&v\u0014,1.\nu";
      e[31] = "<(Dw.\u001d 2F+4\t01\r:0\u000164Ww=\u0018:tV0r\u001f:4G6+F\u00043M=3\u001f\u00053F.\u0014\t=>O<.*2)F";
      e[32] = ",\u0016f3\n92\u001e||g#*\u001bu1P%)\u0019";
      e[33] = "\u0000\u001bTNx\u0019\u001c\u0001V\u0012b\r\f\u0002\u001d\u0003f\u0005\n\u0007GNk\u001c\u0006GA\u0005d\b\n\u001b\u001d)X\t\u0001\rV\u0012k\u000e\u0003\f\u0001$";
      e[34] = "@bc\u0002N<N \u0011\f]%.\u001ai\u001cPhOb \u0003ZY";
      e[35] = "e\u007fi%\u0016}z%-t+jn9I'Min?~0+ny~)qLoy+\u007fJ";
      e[36] = "\bs*P1KJt6A\u0000Z\\v\u0005Z{MUc8}iP\\\nsUkWP4r@rT1";
      e[37] = "D*N\u0006\\y\u0002>Q\u001d#~\u0004\u000fK\u001dLp\u001e%^/He\u0018'U\u001eJe09P\f#$\u001c#Q\u0017\u0013s\u00043]t";
      e[38] = "rwk\bW{ $k\u0000ha#fN\f\u0014{0w[\u000e\u0002D/wxgU\"%~7Z\u0006q5d\u0007YSc%{v\u001dY\u007fu\u001a";
      e[39] = "\u001eOxQ~-\u0010\r\n_m4q7rO`y\u0011O;PjH";
      e[40] = "sn?5`0|ay'\u00029 wY)x7+d]4n*-\u000b8;i4,59.p7Ms}53f5:b?\u0002";
      e[41] = "I\u0016jJ\u00145\u000fJn\u0010vu\u0017Zl.I|\u0012U>\u0016Jj\u0011M\u0001";
      e[42] = "\u000b0r0#\u0013\u0005r\u0000*0\neHx.=G\u00040117vL7``m\u000e\u0005(jQ";
      e[43] = "\u0016\u0010\u0016yl\t]\u001aI~\u0011\u0007K\t|\u007fv\u0014x\u0014Kg\u0011U\u001e\u001eB(,\u0006M\u000eX\u0018";
      e[44] = "NF+-\u0007\"QT}{j9JQ|p\u0007\u0007BZoQ\r$XZ[p\u000b2@Z|\u0014WaHS )\u00042XI\u0010l\u00159\u0012\u0007h%\n3#Oot[i[\u0006p~jfQSm+ReGPu\u0014Q:CWs$\u0006\"S[\u0010";
      e[45] = ">D\u0005i]7l\u0017\u0005ab9oU5o\b\bcD\u0016F\u000f7mI\u0015\u0006\u001a)b\u0018Y~S6h)";
      e[46] = "o\u007f\u0004}d9:?\u000be\r2y/\u000ffq5yN\f7i#j/Ywf;\u0003";
      e[47] = "<ce\u001d)bz?aGK8\u007f0t\u00107>y]?\u0014)!n1c\u0017.;\u0003";
      e[48] = "Q\u0011N\u0007O\u0013\u0017MJ]-A\u0002Cl\u0007I(\u000bWZ\u0002LA\n]I\u0000-\u0013\rOE\u0000\u001dD\u0015_Ic";
      e[49] = "\u000287\b]\u0000\r7q\u001a?\nF4u3C\u001c];eh\u0005\bW?kV\u0004\u001dN<\n\u0010@\u0006\rmrY_\f<%u\b\u000eVDlj\u0002?YN9wW\u0007ZX:ohG\u0019\\l:\u0010\u000e\u0006V]";
      e[50] = "D.@1\f$Jl2?\u001f=51T,(,\u001d:_*\u001f;{hWm\u0012#\u001dgX+\u0000A";
      e[51] = ">\u0003\\\u000b\u0005<)MW\u0017{$>ZY\f\u0016\u001e:ZY\u0005\u0001\u000f0ZI\u0005\u001d8W\u0003M\u001a\u001a:2\r\u000fh\u0003;7\r\u0005\u0010J$=<M\u0017\u001bugD\u0004\b\u0011Dj\u0004^\fKy9WN\u0016{zlE^\t\n>fY\u000eh";
      e[52] = "OFcT-F\u0019\n(W]ȃ&\u0007![9\u0015\u001bTrK#";
      e[53] = "3k\u001bE}\u00194a\u0003\u0004\u0017G4,0\u001csU<6\u0000{(\u001624\u0019@nJ6n{";
      e[54] = "\u0013qk,Y\u0017@\"{6iQC5^)\u0004Un$a'\tV.1\u007f(X\u001aVx`\"i\u0014\u00150k)\u0018P\u001f,;H";
      e[55] = "=\u000ehc\u0004<(Muib?:\u0000Vk\u0004<:\u0006Lk\u0003?7\u0000\f~\u001d0fLt7\u0002:W\u0004sfS`/Mllb((\u001c=6\u001aa7\u0016\f~\u001d0fLt7\u0002:W";
      e[56] = "\u000b?cg\u007f\u0011^\u007fl\u007f\u0016\u001c\u000etdqlp\u000b?cg\u007f\u0011^\u007fl\u007f\u0016";
      e[57] = "h[]\u000406}\u0018@\u000eV5oUc\f06oS~\u000f8!oU9\u0019):3\u0019AP60\u0002QF\u0001gjz\u0018Y\u000bV\"}I\bQ.kbC9\u0019):3\u0019AP60\u0002";
      e[58] = "N/}rTG\u001d|mhd\u0001\u001ekHw\t\u0005,vzj\u0004z\u000bhv'T\u0002Bw|\u0016ZA\n|wg\u001eK\u0016,\u0016";
      e[59] = "/~k0:hijt+Eayk_%#ryqh\u0002(o{whB=qt&$:tn~\u0017";
      e[60] = "0cw\u0014\u0016\u00127ioU|X=\"k`\rh=<jO\u001a#5!&J\u0016Ie:(G|\u001da!|K\rYk=,*";
      e[61] = "c\u0019aE}'0Jq_Mu3]U@!f>!r^-+nY;A'\u001a";
      e[62] = "#O.\\im\"O{\nRf2\\j<?a4\\s\t6gHMj\u0006c:0\u0004u\fRr7U$V*;(_\u0015\u001e-jy\u0005mW2`HMj\u0006c:0\u0004u\fR5:QhYj6,Rpfl11^t\u0017(;-\u000e\u0015";
      e[63] = "\u0006x`\u00016\u0002S8o\u0019_).\u0000O9_\u000f[-\u007f\u0013>Z\u001b\"g";
      e[64] = "$JNO8\u001ar\u0006\u0005LHΒM\t\n@,\u001bvOVDv";
      e[65] = "<\u0015t{\u001f zIp!}tnW\u001f \u000f\u007f~\u0014'#\u0019|f+r}\u0019vf\u0017xs\u001ek\u0003";
      e[66] = "w\u0019|\u000fM\u001a$Jl\u0015}H']W\u0006\u001cH*]\u0017\u0013\u0002G{\u0011oZ\u001dMJ";
      e[67] = "J\u00114:\u000ff\f\u0005+!pl\u000b\u0011$\u0004\u001dd\r\u0011\u001aH\b\u007f\u0011I{0A`\u001b";
      e[68] = "\u0019RvMuy\u0006@ \u001b\u0018htM$\u0014t3\u001bY \n`\u0002\u001aJ-\u0018)m\u000eN3\f\u0018";
      e[69] = "|4\u0001\u0013n:/g\u0011\t^h,p!\u00108{,j\u0016wa9*h\bL'e.2j";
      e[70] = "\u0013*. O\u0016\u0012*{vt\u001d\u00029j]\t\r\u001c1sw\u0018+\u0015;is\u0012\u001e\u001c=\u0015b\u000b\u0011I`m+\u0014\u001bx(jzEA\u0000aupt\t\u00070$*\f@\u0018:\u0015b\u000b\u0011I`m+\u0014\u001bx?,kH\u0003\u0012*d!LqG\"qgKID4r\u007ftN\n4h%LM\u001c7p\u001aJJ\u0001;tk\u000e@\u001dk\u0015";
      e[71] = "\u0011\u000eU~n\u000e\u0010\u000e\u0000(U\u0005\u0000\u001d\u0011\u001e8\u0002\u0006\u001d\b+1\u0004=\t\u0012 4\u000f\u0017t\u0016;5XJ\f_$?i\u0002\u000b\u000eue\u0011K\u0014\u0004D-\u0016\u001aE^<d\t\u0010t\u0016;5XJ\f_$?i\u0015M\u001fx'\u0003\u0000\u0005U|UV\b\u0010\u0013{mU\u001e\u0013\u000bDkR\u0003\u001f\u000f5/X\u001fOn";
      e[72] = "=B{ \u001d>:Hcaw`:\u0005@y\rs\u001c\u001e\u007fc\u0012iW\u0016b/\u0017e=Fy!\u001a\u000f";
      e[73] = "\u0007\\\u0013VeK\t\u001eaXvRsC\u0007Kv^Da\fQf.\u0007\u001a\nSy\u0015AF\u000e\t\u001b";
      e[74] = "rhX\\R1g+EV4&s`[]P]`e\\\b\u0004%)zV9\u000f>xz_\tX&hv<\u0007\u000f$s{MC\u00058#\u001a";
      e[75] = "#\u001a\u0019;;\u0014<\bOmVƍNPK}$\u0010(\u0016_b?o$\u0019Fg0\u00031Z[mV\u00171\u000b\u00132.^.\u0001\"z)\u000f\u007f[Z36\u0005N\u0013]bg_6ZBhV";
      e[76] = "\tn\f93Y\u000bs\u0000:\u0002O\u0013{\u0006:zZ\u0013\u007f\u0006*s3V`\u0004<=\u000bUv\u0007$\u0002\\Pc\\3hI\u0018)XA=A\ro_y>W\u000ew`";
      e[77] = "@Y&llU\u0006M9w\u0013H\u0016L\u0015dz\\\u0014Q?q\\I\u001aHY%pS\u001bSirhC\u00170!as\u0002KHh~y3E\u000b urB\u0001\u0001<%\u0013";
      e[78] = "\\[rQb\u0019R\u0019\u0000_q\u00009Nf\\q\u0006\u000eY\u0000[fGY\u0018gZf\u0012\u000f#";
      e[79] = "\u0006\u000e\u0012N6$T]\u0012F\t*W\u001f7Ju$D\u000e\"Hc\u001b[\u000e\u0001!4}Q\u0007N\u001cg.A\u001d~";
      e[80] = "J\u001f(\u0012\u007f\u0015\u0016\u001c/\b\u0012\u001f\u0016\u00026j\u007f\u001b\u001f\u001f/Vu\u0015\u0018\u0002J";
      e[81] = "\"s0!\b\u0006<!=3jG$5\t:\u000bD8*(\u001b\rOCsi(\u0001^27c4Q?";
      e[82] = "@b\u0007\b\nB\u0006>\u0003Rh\u0018\u0004\u0011\t\u0014\u0014\b\u007fg\u000f\f\b\u001aO0\u0017\u001c\u0004y";
      e[83] = "\tc\"j[<\u000ei:+1l\u0018\u0003%.MD\u00183/2]l\u00057BoRm\u0003;r8J}\u000fX";
      e[84] = "ovg\u0015h 3u`\u000f\u0005,7`C\u0000u0^ f\re/nw~\u001diL";
      e[85] = "_\u0007G*\u001cuV\u0016\u000b  Ѵ=T\u000b<]u\u0005W\u001d?EJ";
      e[86] = "x<\u000f'cpg.Yq\u000eϢ\u0015$Hdj{vr\u0004/i";
      e[87] = "t_zMpE2KeV\u000fL\"J^TuD+RoVu#%DaZiO0\u0007|P\u000f";
      e[88] = "Pr_\u0005]&N R\u0017?dZ-F\u000eXe{+MuG`Q}\r\r\u000e\u007f[LE\n_.\u00014\f\u0015U\u001fI3]D\u000fg\u0000,WuG`Q}\r\r\u000e\u007f[L\u0003NFtP=GDZ$1";
      e[89] = "T\u001f]R\u000f'\u0004\u0004S_e\"V\u001a*[\u0000 ;\\\u0002Y\u0007,\u0005]\u0017@\u0004M";
      e[90] = "#E@C{H([E\u0017C],I~M.Y\u001eTLP#c&YAB\"K;5XS#\u0017qM\u0011L)&\u007f\u000eYG\"W;\u0004E\u0017C";
      e[91] = "c\"Uy<`%6JbCm1-q`9a</*0 f8(\u001ag8v4K";
      e[92] = "#\u0004\u0014[y\u0010$\u000e\f\u001a\u0013N$C?\u0002w\\,Y+\u0004\u007f])?\u001b\u001c\"A#UK\u0007,LIG\u000b\u0005\"\u00111\u000e\u0014\u000f\u0013";
      e[93] = "\u000bH\n\u0007\r\u000f]\u0004A\u0004}»b[\tR\u001d\u0006\b\u000b\u0012\\\u0010";
      e[94] = "O\u00040{\u0016pF\u0001.ff\"A\u0002\u0013w\u0000!K\u0001\u0007q\u0002*V~|sV,Q\u001f7y\t+,\u0012}r\u001d$MG=}\u0005M";
      e[95] = "ZF1aY0SW}keǡ8\u0015}w\u00180\u0000\u0016kt\u0000\u000f";
      e[96] = "\rO\bt!/X\u000f\u0007lH!\f\u00026@\u0002N^\f\brwv]\u001a\u000bjH";
      e[97] = "l\u0016~xMze\u0013`e=(b\u0010Ir[;b\n~UT!c\boo=.0\u0005akE9~\u000e}\u0015";
      e[98] = "Xf\u0016e\u0010;V$de\u0015\u001e\u0000`\t~\u00032gf\u001bd_n\u001f/\u0004nn&\u0018~U4\u0016o\u0007td?\r>\u0007}Th\u0015.\u000b\u001e";
      e[99] = "+7G{=\u0004,=_:WZ,pf9:P\u001fmJ:WQzn\u001c?h\nqg\u001eE";
      e[100] = "{?nJ9\u0001)lnB\u0006\u000f*.^Ll\u001bGm<Nb\u0002|+`J8`";
      e[101] = "=&/,)**h$0W2=\u007f*+:\u00173d=\"\u001c65r%\";Rka4.)7e#F7(2e)>~78Ta9/fb,(&%Wm&};pon0~#Ojj?}vr99/gFt424zv#,\"8\u0019";
      e[102] = "'\u0013d \u000b]~\u001bi&oO\"\u0012nz\u0010p*\u0012ny\u0002JC\u0017xa\u0002@~\u001e}\u007f\u001f";
      e[103] = "EMVV3iK\u000f$X p%TB[*sz\u0005A\u0007,q\u001bNKX+\f";
      e[104] = "3%iQpC=g\u001bKcZ\\]cOn\u0017<%*Pd&t\"{\u0001>^==q0";
      e[105] = "\u0010-_28GB~_:\u0007IA<x:aZA&O]8\u0018G$Qf~DC~3";
      e[106] = "}\u0001ML60|\u0001\u0018\u001a\r;l\u0012\t1p+r\u001a\u0010\u001ba\u000bl\u001a\u001f\u0010b3{{\u000e\tmf&\u0003G\u0016gWn\u0004\u0016G=/'\u001b\u001cvu(vJF\u000e<7|{\u000e\tmf&\u0003G\u0016gWyB\u0007J\u007f=l\nMN\rhd\u001f\u000bI5kr\u001c\u0013v2%r\u0006IN13q\u001evH6.}\u001a\u0007\f<2-{";
      e[107] = "|mH\u0007;\u0000i.U\r]\u0007rvI\u001a]Wu\u007fL\u0001m\u0000mo@b%\u0013v.\u001c\u001al\f|\u001fT\u001d=]&g\u001d\u00027l($U\t<\u001dl.IY]";
      e[108] = ">#bG\u007f\u00181,$U\u001d\u0011m:\u0011@{\u0002@+>H}\u0002\u0000> G,Nxw?M\u001d";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4]);
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               e[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     e[var4] = var13;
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
               var12 = f(1477117942109889L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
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
               e[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(1477117942109889L, 0L);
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
                     e[var4] = var19;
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
               var23 = f(1477117942109889L, 0L);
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
         if (var8 != 162 && var8 != 'c' && var8 != 193 && var8 != 245) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'p') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 220) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 162) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'c') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 193) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_7EC181" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
