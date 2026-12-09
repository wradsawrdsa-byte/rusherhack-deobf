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
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.feature.window.PopupWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.local.LocalAccess;

public final class C_74D8FD extends PopupWindow {
   private static final long b = C_D10D50.a(7192602680144647430L, 1862767880901508063L, MethodHandles.lookup().lookupClass()).a(71632687784242L);
   private static final String[] c;
   private static final String[] e;
   private static final Map j = new HashMap(13);
   private static final long[] k;
   private static final Integer[] l;
   private static final Map m;
   private static final Object[] p = new Object[91];
   private static final String[] q = new String[91];

   public C_74D8FD(Window param1, @Nullable Waypoint param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_74D8FD.b J
      // 003: ldc2_w 9424845591900
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 7801625120729389055
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_4DBC7D.Σ ()Z
      // 011: istore 5
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: aload 2
      // 019: ifnull 036
      // 01c: aload 2
      // 01d: invokevirtual org/rusherhack/client/api/system/waypoint/Waypoint.getName ()Ljava/lang/String;
      // 020: sipush 9437
      // 023: ldc2_w 1333127505191382539
      // 026: lload 3
      // 027: lxor
      // 028: pop2
      // 029: pop
      // 02a: ldc "Edit "
      // 02c: swap
      // 02d: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 032: aload 0
      // 033: goto 043
      // 036: sipush 6835
      // 039: ldc2_w 8598635146916892772
      // 03c: lload 3
      // 03d: lxor
      // 03e: pop2
      // 03f: pop
      // 040: ldc "New Waypoint"
      // 042: aload 0
      // 043: ldc2_w 150.0
      // 046: ldc2_w 120.0
      // 049: invokespecial org/rusherhack/client/api/feature/window/PopupWindow.<init> (Ljava/lang/String;Lorg/rusherhack/client/api/feature/window/Window;DD)V
      // 04c: new org/rusherhack/client/api/ui/window/content/ComboContent
      // 04f: dup
      // 050: aload 1
      // 051: invokespecial org/rusherhack/client/api/ui/window/content/ComboContent.<init> (Lorg/rusherhack/client/api/feature/window/Window;)V
      // 054: astore 0
      // 055: new org/rusherhack/client/api/ui/window/content/component/TextFieldComponent
      // 058: dup
      // 059: aload 1
      // 05a: ldc2_w 100.0
      // 05d: invokespecial org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;D)V
      // 060: astore 8
      // 062: aload 1
      // 063: aload 8
      // 065: aload 0
      // 066: dup_x1
      // 067: new org/rusherhack/client/api/ui/window/content/component/TextComponent
      // 06a: aload 0
      // 06b: dup
      // 06c: pop2
      // 06d: dup
      // 06e: aload 1
      // 06f: sipush 1169
      // 072: ldc2_w 3823002464728714820
      // 075: lload 3
      // 076: lxor
      // 077: pop2
      // 078: pop
      // 079: ldc "Name: "
      // 07b: ldc2_w 7801294961681014705
      // 07e: lload 3
      // 07f: pop2
      // 080: pop2
      // 081: checkcast java/lang/String
      // 084: invokespecial org/rusherhack/client/api/ui/window/content/component/TextComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/lang/String;)V
      // 087: ldc2_w 7800590868189577209
      // 08a: lload 3
      // 08b: pop2
      // 08c: pop2
      // 08d: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 090: invokevirtual org/rusherhack/client/api/ui/window/content/ComboContent.addContent (Lorg/rusherhack/client/api/ui/window/content/WindowContent;)V
      // 093: ldc2_w 7800590868189577209
      // 096: lload 3
      // 097: pop2
      // 098: pop2
      // 099: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 09c: invokevirtual org/rusherhack/client/api/ui/window/content/ComboContent.addContent (Lorg/rusherhack/client/api/ui/window/content/WindowContent;)V
      // 09f: aload 0
      // 0a0: ldc2_w 7808595839122947162
      // 0a3: lload 3
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 0a9: invokevirtual org/rusherhack/client/api/feature/window/PopupWindow.addContent (Lorg/rusherhack/client/api/ui/window/content/WindowContent;)V
      // 0ac: new org/rusherhack/client/api/ui/window/content/ComboContent
      // 0af: dup
      // 0b0: aload 1
      // 0b1: dup_x2
      // 0b2: invokespecial org/rusherhack/client/api/ui/window/content/ComboContent.<init> (Lorg/rusherhack/client/api/feature/window/Window;)V
      // 0b5: astore 0
      // 0b6: new org/rusherhack/client/api/ui/window/content/component/TextFieldComponent
      // 0b9: dup
      // 0ba: aload 1
      // 0bb: ldc2_w 100.0
      // 0be: invokespecial org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;D)V
      // 0c1: dup
      // 0c2: astore 7
      // 0c4: aload 0
      // 0c5: dup_x1
      // 0c6: dup_x2
      // 0c7: new org/rusherhack/client/api/ui/window/content/component/TextComponent
      // 0ca: aload 0
      // 0cb: dup
      // 0cc: pop2
      // 0cd: dup
      // 0ce: aload 1
      // 0cf: sipush 5951
      // 0d2: ldc2_w 2012492266827718112
      // 0d5: lload 3
      // 0d6: lxor
      // 0d7: pop2
      // 0d8: pop
      // 0d9: ldc "Server: "
      // 0db: ldc2_w 7808644906427092966
      // 0de: lload 3
      // 0df: pop2
      // 0e0: pop2
      // 0e1: checkcast java/lang/String
      // 0e4: invokespecial org/rusherhack/client/api/ui/window/content/component/TextComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/lang/String;)V
      // 0e7: ldc2_w 7800590868189577209
      // 0ea: lload 3
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 0f0: invokevirtual org/rusherhack/client/api/ui/window/content/ComboContent.addContent (Lorg/rusherhack/client/api/ui/window/content/WindowContent;)V
      // 0f3: ldc2_w 7800590868189577209
      // 0f6: lload 3
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 0fc: invokevirtual org/rusherhack/client/api/ui/window/content/ComboContent.addContent (Lorg/rusherhack/client/api/ui/window/content/WindowContent;)V
      // 0ff: ldc2_w 7808595839122947162
      // 102: lload 3
      // 103: pop2
      // 104: pop2
      // 105: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 108: invokevirtual org/rusherhack/client/api/feature/window/PopupWindow.addContent (Lorg/rusherhack/client/api/ui/window/content/WindowContent;)V
      // 10b: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/C_74D8FD.lambda$new$0 (Ljava/lang/Character;)Z, (Ljava/lang/Character;)Z ]
      // 110: astore 0
      // 111: new org/rusherhack/client/api/ui/window/content/ComboContent
      // 114: dup
      // 115: aload 1
      // 116: invokespecial org/rusherhack/client/api/ui/window/content/ComboContent.<init> (Lorg/rusherhack/client/api/feature/window/Window;)V
      // 119: astore 6
      // 11b: new org/rusherhack/client/api/ui/window/content/component/TextFieldComponent
      // 11e: dup
      // 11f: aload 1
      // 120: ldc2_w 100.0
      // 123: invokespecial org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;D)V
      // 126: astore 9
      // 128: aload 1
      // 129: aload 9
      // 12b: dup
      // 12c: aload 0
      // 12d: ldc2_w 7807632395377476783
      // 130: lload 3
      // 131: pop2
      // 132: pop2
      // 133: checkcast java/util/function/Predicate
      // 136: invokevirtual org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.setCharacterFilter (Ljava/util/function/Predicate;)V
      // 139: aload 6
      // 13b: dup_x1
      // 13c: new org/rusherhack/client/api/ui/window/content/component/TextComponent
      // 13f: aload 6
      // 141: dup
      // 142: pop2
      // 143: dup
      // 144: aload 1
      // 145: sipush 2022
      // 148: ldc2_w 9091244815844150582
      // 14b: lload 3
      // 14c: lxor
      // 14d: pop2
      // 14e: pop
      // 14f: ldc_w "5BM"
      // 152: ldc2_w 7801294961681014705
      // 155: lload 3
      // 156: pop2
      // 157: pop2
      // 158: checkcast java/lang/String
      // 15b: invokespecial org/rusherhack/client/api/ui/window/content/component/TextComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/lang/String;)V
      // 15e: ldc2_w 7800590868189577209
      // 161: lload 3
      // 162: pop2
      // 163: pop2
      // 164: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 167: invokevirtual org/rusherhack/client/api/ui/window/content/ComboContent.addContent (Lorg/rusherhack/client/api/ui/window/content/WindowContent;)V
      // 16a: ldc2_w 7800590868189577209
      // 16d: lload 3
      // 16e: pop2
      // 16f: pop2
      // 170: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 173: invokevirtual org/rusherhack/client/api/ui/window/content/ComboContent.addContent (Lorg/rusherhack/client/api/ui/window/content/WindowContent;)V
      // 176: aload 1
      // 177: aload 6
      // 179: ldc2_w 7808595839122947162
      // 17c: lload 3
      // 17d: pop2
      // 17e: pop2
      // 17f: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 182: invokevirtual org/rusherhack/client/api/feature/window/PopupWindow.addContent (Lorg/rusherhack/client/api/ui/window/content/WindowContent;)V
      // 185: new org/rusherhack/client/api/ui/window/content/ComboContent
      // 188: dup
      // 189: aload 1
      // 18a: invokespecial org/rusherhack/client/api/ui/window/content/ComboContent.<init> (Lorg/rusherhack/client/api/feature/window/Window;)V
      // 18d: astore 6
      // 18f: new org/rusherhack/client/api/ui/window/content/component/TextFieldComponent
      // 192: dup
      // 193: aload 1
      // 194: ldc2_w 100.0
      // 197: invokespecial org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;D)V
      // 19a: dup
      // 19b: astore 10
      // 19d: aload 0
      // 19e: ldc2_w 7807632395377476783
      // 1a1: lload 3
      // 1a2: pop2
      // 1a3: pop2
      // 1a4: checkcast java/util/function/Predicate
      // 1a7: invokevirtual org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.setCharacterFilter (Ljava/util/function/Predicate;)V
      // 1aa: aload 10
      // 1ac: aload 6
      // 1ae: dup_x1
      // 1af: dup_x2
      // 1b0: new org/rusherhack/client/api/ui/window/content/component/TextComponent
      // 1b3: aload 6
      // 1b5: dup
      // 1b6: pop2
      // 1b7: dup
      // 1b8: aload 1
      // 1b9: sipush 4178
      // 1bc: ldc2_w 7463886799544851072
      // 1bf: lload 3
      // 1c0: lxor
      // 1c1: pop2
      // 1c2: pop
      // 1c3: ldc_w "Y: "
      // 1c6: ldc2_w 7808644906427092966
      // 1c9: lload 3
      // 1ca: pop2
      // 1cb: pop2
      // 1cc: checkcast java/lang/String
      // 1cf: invokespecial org/rusherhack/client/api/ui/window/content/component/TextComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/lang/String;)V
      // 1d2: ldc2_w 7800590868189577209
      // 1d5: lload 3
      // 1d6: pop2
      // 1d7: pop2
      // 1d8: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 1db: invokevirtual org/rusherhack/client/api/ui/window/content/ComboContent.addContent (Lorg/rusherhack/client/api/ui/window/content/WindowContent;)V
      // 1de: ldc2_w 7800590868189577209
      // 1e1: lload 3
      // 1e2: pop2
      // 1e3: pop2
      // 1e4: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 1e7: invokevirtual org/rusherhack/client/api/ui/window/content/ComboContent.addContent (Lorg/rusherhack/client/api/ui/window/content/WindowContent;)V
      // 1ea: ldc2_w 7808595839122947162
      // 1ed: lload 3
      // 1ee: pop2
      // 1ef: pop2
      // 1f0: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 1f3: invokevirtual org/rusherhack/client/api/feature/window/PopupWindow.addContent (Lorg/rusherhack/client/api/ui/window/content/WindowContent;)V
      // 1f6: new org/rusherhack/client/api/ui/window/content/ComboContent
      // 1f9: dup
      // 1fa: aload 1
      // 1fb: dup_x2
      // 1fc: invokespecial org/rusherhack/client/api/ui/window/content/ComboContent.<init> (Lorg/rusherhack/client/api/feature/window/Window;)V
      // 1ff: astore 6
      // 201: new org/rusherhack/client/api/ui/window/content/component/TextFieldComponent
      // 204: dup
      // 205: aload 1
      // 206: ldc2_w 100.0
      // 209: invokespecial org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;D)V
      // 20c: dup
      // 20d: astore 11
      // 20f: aload 0
      // 210: ldc2_w 7807632395377476783
      // 213: lload 3
      // 214: pop2
      // 215: pop2
      // 216: checkcast java/util/function/Predicate
      // 219: invokevirtual org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.setCharacterFilter (Ljava/util/function/Predicate;)V
      // 21c: aload 11
      // 21e: aload 6
      // 220: dup_x1
      // 221: dup_x2
      // 222: new org/rusherhack/client/api/ui/window/content/component/TextComponent
      // 225: aload 6
      // 227: dup
      // 228: pop2
      // 229: dup
      // 22a: aload 1
      // 22b: sipush 18471
      // 22e: ldc2_w 965891690564600569
      // 231: lload 3
      // 232: lxor
      // 233: pop2
      // 234: pop
      // 235: ldc_w "7BM"
      // 238: ldc2_w 7801294961681014705
      // 23b: lload 3
      // 23c: pop2
      // 23d: pop2
      // 23e: checkcast java/lang/String
      // 241: invokespecial org/rusherhack/client/api/ui/window/content/component/TextComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/lang/String;)V
      // 244: ldc2_w 7800590868189577209
      // 247: lload 3
      // 248: pop2
      // 249: pop2
      // 24a: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 24d: invokevirtual org/rusherhack/client/api/ui/window/content/ComboContent.addContent (Lorg/rusherhack/client/api/ui/window/content/WindowContent;)V
      // 250: ldc2_w 7800590868189577209
      // 253: lload 3
      // 254: pop2
      // 255: pop2
      // 256: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 259: invokevirtual org/rusherhack/client/api/ui/window/content/ComboContent.addContent (Lorg/rusherhack/client/api/ui/window/content/WindowContent;)V
      // 25c: ldc2_w 7808595839122947162
      // 25f: lload 3
      // 260: pop2
      // 261: pop2
      // 262: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 265: invokevirtual org/rusherhack/client/api/feature/window/PopupWindow.addContent (Lorg/rusherhack/client/api/ui/window/content/WindowContent;)V
      // 268: new org/rusherhack/client/api/ui/window/content/ComboContent
      // 26b: dup
      // 26c: aload 1
      // 26d: invokespecial org/rusherhack/client/api/ui/window/content/ComboContent.<init> (Lorg/rusherhack/client/api/feature/window/Window;)V
      // 270: astore 0
      // 271: new org/rusherhack/client/api/ui/window/content/component/ComboBoxComponent
      // 274: dup
      // 275: aload 1
      // 276: bipush 3
      // 277: bipush 1
      // 278: dup
      // 279: pop2
      // 27a: anewarray 50
      // 27d: bipush 1
      // 27e: dup
      // 27f: pop2
      // 280: dup
      // 281: bipush 3
      // 282: bipush 4
      // 283: iand
      // 284: bipush 1
      // 285: dup
      // 286: pop2
      // 287: sipush 7419
      // 28a: ldc2_w 3071099912508511783
      // 28d: lload 3
      // 28e: lxor
      // 28f: pop2
      // 290: pop
      // 291: ldc_w "ijCnQsTpB"
      // 294: ldc2_w 7808644906427092966
      // 297: lload 3
      // 298: pop2
      // 299: pop2
      // 29a: checkcast java/lang/String
      // 29d: aastore
      // 29e: dup
      // 29f: bipush 5
      // 2a0: bipush 2
      // 2a1: ishr
      // 2a2: dup
      // 2a3: dup
      // 2a4: pop2
      // 2a5: sipush 20045
      // 2a8: ldc2_w 6017384337706402969
      // 2ab: lload 3
      // 2ac: lxor
      // 2ad: pop2
      // 2ae: pop
      // 2af: ldc_w "Nether"
      // 2b2: ldc2_w 7801294961681014705
      // 2b5: lload 3
      // 2b6: pop2
      // 2b7: pop2
      // 2b8: checkcast java/lang/String
      // 2bb: aastore
      // 2bc: dup
      // 2bd: bipush 2
      // 2be: bipush 1
      // 2bf: dup
      // 2c0: pop2
      // 2c1: sipush 5992
      // 2c4: ldc2_w 8685630582907739577
      // 2c7: lload 3
      // 2c8: lxor
      // 2c9: pop2
      // 2ca: pop
      // 2cb: ldc_w "crB"
      // 2ce: ldc2_w 7808644906427092966
      // 2d1: lload 3
      // 2d2: pop2
      // 2d3: pop2
      // 2d4: checkcast java/lang/String
      // 2d7: aastore
      // 2d8: invokespecial org/rusherhack/client/api/ui/window/content/component/ComboBoxComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;[Ljava/lang/String;)V
      // 2db: astore 6
      // 2dd: aload 2
      // 2de: aload 1
      // 2df: aload 6
      // 2e1: aload 0
      // 2e2: dup_x1
      // 2e3: new org/rusherhack/client/api/ui/window/content/component/TextComponent
      // 2e6: aload 0
      // 2e7: dup
      // 2e8: pop2
      // 2e9: dup
      // 2ea: aload 1
      // 2eb: sipush 7291
      // 2ee: ldc2_w 4090665924935358120
      // 2f1: lload 3
      // 2f2: lxor
      // 2f3: pop2
      // 2f4: pop
      // 2f5: ldc_w "Dimension: "
      // 2f8: ldc2_w 7801294961681014705
      // 2fb: lload 3
      // 2fc: pop2
      // 2fd: pop2
      // 2fe: checkcast java/lang/String
      // 301: invokestatic org/rusherhack/core/utils/Version.$ (Ljava/lang/String;)Ljava/lang/String;
      // 304: invokespecial org/rusherhack/client/api/ui/window/content/component/TextComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/lang/String;)V
      // 307: ldc2_w 7800590868189577209
      // 30a: lload 3
      // 30b: pop2
      // 30c: pop2
      // 30d: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 310: invokevirtual org/rusherhack/client/api/ui/window/content/ComboContent.addContent (Lorg/rusherhack/client/api/ui/window/content/WindowContent;)V
      // 313: ldc2_w 7800590868189577209
      // 316: lload 3
      // 317: pop2
      // 318: pop2
      // 319: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 31c: invokevirtual org/rusherhack/client/api/ui/window/content/ComboContent.addContent (Lorg/rusherhack/client/api/ui/window/content/WindowContent;)V
      // 31f: aload 0
      // 320: ldc2_w 7808595839122947162
      // 323: lload 3
      // 324: pop2
      // 325: pop2
      // 326: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 329: invokevirtual org/rusherhack/client/api/feature/window/PopupWindow.addContent (Lorg/rusherhack/client/api/ui/window/content/WindowContent;)V
      // 32c: new org/rusherhack/client/api/ui/window/content/PaddingContent
      // 32f: aload 1
      // 330: dup
      // 331: pop2
      // 332: dup
      // 333: aload 1
      // 334: dup_x2
      // 335: ldc2_w 5.0
      // 338: ldc2_w 8.0
      // 33b: invokespecial org/rusherhack/client/api/ui/window/content/PaddingContent.<init> (Lorg/rusherhack/client/api/feature/window/Window;DD)V
      // 33e: ldc2_w 7808595839122947162
      // 341: lload 3
      // 342: pop2
      // 343: pop2
      // 344: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 347: invokevirtual org/rusherhack/client/api/feature/window/PopupWindow.addContent (Lorg/rusherhack/client/api/ui/window/content/WindowContent;)V
      // 34a: iload 5
      // 34c: ifeq 363
      // 34f: ifnull 4a6
      // 352: goto 362
      // 355: ldc2_w 7808215027504152142
      // 358: lload 3
      // 359: pop2
      // 35a: pop2
      // 35b: checkcast java/lang/Throwable
      // 35e: invokestatic org/rusherhack/client/impl/C_74D8FD.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 361: athrow
      // 362: aload 2
      // 363: ldc2_w 7800248873611291403
      // 366: lload 3
      // 367: pop2
      // 368: pop2
      // 369: invokevirtual org/rusherhack/client/api/system/waypoint/Waypoint.getPos ()Lnet/minecraft/class_243;
      // 36c: astore 0
      // 36d: aload 6
      // 36f: aload 2
      // 370: aload 11
      // 372: aload 10
      // 374: aload 0
      // 375: dup_x1
      // 376: aload 9
      // 378: aload 0
      // 379: aload 7
      // 37b: aload 8
      // 37d: aload 2
      // 37e: dup_x1
      // 37f: ldc2_w 7801685289133254869
      // 382: lload 3
      // 383: pop2
      // 384: pop2
      // 385: invokevirtual org/rusherhack/client/api/system/waypoint/Waypoint.getName ()Ljava/lang/String;
      // 388: ldc2_w 7800373473823282053
      // 38b: lload 3
      // 38c: pop2
      // 38d: pop2
      // 38e: checkcast java/lang/String
      // 391: invokevirtual org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.setValue (Ljava/lang/String;)V
      // 394: ldc2_w 7801514774309508022
      // 397: lload 3
      // 398: pop2
      // 399: pop2
      // 39a: invokevirtual org/rusherhack/client/api/system/waypoint/Waypoint.getServer ()Ljava/lang/String;
      // 39d: ldc2_w 7800373473823282053
      // 3a0: lload 3
      // 3a1: pop2
      // 3a2: pop2
      // 3a3: checkcast java/lang/String
      // 3a6: invokevirtual org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.setValue (Ljava/lang/String;)V
      // 3a9: ldc2_w 7801079144145627751
      // 3ac: lload 3
      // 3ad: pop2
      // 3ae: pop2
      // 3af: getfield net/minecraft/class_243.field_1352 D
      // 3b2: bipush 2
      // 3b3: bipush 1
      // 3b4: dup
      // 3b5: pop2
      // 3b6: ldc2_w 7801830297691465130
      // 3b9: lload 3
      // 3ba: pop2
      // 3bb: pop2
      // 3bc: invokestatic org/rusherhack/core/utils/MathUtils.round (DI)D
      // 3bf: ldc2_w 7807045961915766378
      // 3c2: lload 3
      // 3c3: pop2
      // 3c4: pop2
      // 3c5: invokestatic java/lang/String.valueOf (D)Ljava/lang/String;
      // 3c8: ldc2_w 7800373473823282053
      // 3cb: lload 3
      // 3cc: pop2
      // 3cd: pop2
      // 3ce: checkcast java/lang/String
      // 3d1: invokevirtual org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.setValue (Ljava/lang/String;)V
      // 3d4: ldc2_w 7800810902465687344
      // 3d7: lload 3
      // 3d8: pop2
      // 3d9: pop2
      // 3da: getfield net/minecraft/class_243.field_1351 D
      // 3dd: bipush 2
      // 3de: bipush 1
      // 3df: dup
      // 3e0: pop2
      // 3e1: ldc2_w 7801830297691465130
      // 3e4: lload 3
      // 3e5: pop2
      // 3e6: pop2
      // 3e7: invokestatic org/rusherhack/core/utils/MathUtils.round (DI)D
      // 3ea: ldc2_w 7807045961915766378
      // 3ed: lload 3
      // 3ee: pop2
      // 3ef: pop2
      // 3f0: invokestatic java/lang/String.valueOf (D)Ljava/lang/String;
      // 3f3: ldc2_w 7800373473823282053
      // 3f6: lload 3
      // 3f7: pop2
      // 3f8: pop2
      // 3f9: checkcast java/lang/String
      // 3fc: invokevirtual org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.setValue (Ljava/lang/String;)V
      // 3ff: ldc2_w 7809237199776042471
      // 402: lload 3
      // 403: pop2
      // 404: pop2
      // 405: getfield net/minecraft/class_243.field_1350 D
      // 408: bipush 2
      // 409: bipush 1
      // 40a: dup
      // 40b: pop2
      // 40c: ldc2_w 7801830297691465130
      // 40f: lload 3
      // 410: pop2
      // 411: pop2
      // 412: invokestatic org/rusherhack/core/utils/MathUtils.round (DI)D
      // 415: ldc2_w 7807045961915766378
      // 418: lload 3
      // 419: pop2
      // 41a: pop2
      // 41b: invokestatic java/lang/String.valueOf (D)Ljava/lang/String;
      // 41e: ldc2_w 7800373473823282053
      // 421: lload 3
      // 422: pop2
      // 423: pop2
      // 424: checkcast java/lang/String
      // 427: invokevirtual org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.setValue (Ljava/lang/String;)V
      // 42a: ldc2_w 7808792564881176145
      // 42d: lload 3
      // 42e: pop2
      // 42f: pop2
      // 430: invokevirtual org/rusherhack/client/api/system/waypoint/Waypoint.getDimension ()Lorg/rusherhack/client/api/utils/objects/Dimension;
      // 433: ldc2_w 7808509505139342436
      // 436: lload 3
      // 437: pop2
      // 438: pop2
      // 439: invokevirtual java/lang/Enum.name ()Ljava/lang/String;
      // 43c: ldc2_w 7802330484561092644
      // 43f: lload 3
      // 440: pop2
      // 441: pop2
      // 442: checkcast java/lang/String
      // 445: invokevirtual org/rusherhack/client/api/ui/window/content/component/ComboBoxComponent.setSelected (Ljava/lang/String;)V
      // 448: new org/rusherhack/client/api/ui/window/content/component/ButtonComponent
      // 44b: dup
      // 44c: sipush 22813
      // 44f: ldc2_w 7860350947320189893
      // 452: lload 3
      // 453: lxor
      // 454: pop2
      // 455: pop
      // 456: ldc_w "Confirm Edit"
      // 459: ldc2_w 7808644906427092966
      // 45c: lload 3
      // 45d: pop2
      // 45e: pop2
      // 45f: checkcast java/lang/String
      // 462: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 465: aload 1
      // 466: dup_x1
      // 467: aload 8
      // 469: aload 7
      // 46b: aload 2
      // 46c: aload 9
      // 46e: aload 10
      // 470: aload 11
      // 472: aload 6
      // 474: invokedynamic run (Lorg/rusherhack/client/impl/C_74D8FD;Lorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent;Lorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent;Lorg/rusherhack/client/api/system/waypoint/Waypoint;Lorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent;Lorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent;Lorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent;Lorg/rusherhack/client/api/ui/window/content/component/ComboBoxComponent;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/C_74D8FD.lambda$new$1 (Lorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent;Lorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent;Lorg/rusherhack/client/api/system/waypoint/Waypoint;Lorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent;Lorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent;Lorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent;Lorg/rusherhack/client/api/ui/window/content/component/ComboBoxComponent;)V, ()V ]
      // 479: invokespecial org/rusherhack/client/api/ui/window/content/component/ButtonComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/lang/String;Ljava/lang/Runnable;)V
      // 47c: astore 2
      // 47d: aload 1
      // 47e: ldc2_w 14.0
      // 481: aload 2
      // 482: dup_x2
      // 483: dup_x2
      // 484: ldc2_w 100.0
      // 487: ldc2_w 7801056552693651449
      // 48a: lload 3
      // 48b: pop2
      // 48c: pop2
      // 48d: invokevirtual org/rusherhack/client/api/ui/window/content/component/ButtonComponent.setWidth (D)V
      // 490: ldc2_w 7809012047785624881
      // 493: lload 3
      // 494: pop2
      // 495: pop2
      // 496: invokevirtual org/rusherhack/client/api/ui/window/content/component/ButtonComponent.setHeight (D)V
      // 499: ldc2_w 7808595839122947162
      // 49c: lload 3
      // 49d: pop2
      // 49e: pop2
      // 49f: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 4a2: invokevirtual org/rusherhack/client/api/feature/window/PopupWindow.addContent (Lorg/rusherhack/client/api/ui/window/content/WindowContent;)V
      // 4a5: return
      // 4a6: ldc2_w 7808014781763886890
      // 4a9: lload 3
      // 4aa: pop2
      // 4ab: pop2
      // 4ac: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4af: iload 5
      // 4b1: ifeq 4e9
      // 4b4: ldc2_w 7800781807180814616
      // 4b7: lload 3
      // 4b8: pop2
      // 4b9: pop2
      // 4ba: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 4bd: ifnull 5d9
      // 4c0: goto 4d0
      // 4c3: ldc2_w 7808215027504152142
      // 4c6: lload 3
      // 4c7: pop2
      // 4c8: pop2
      // 4c9: checkcast java/lang/Throwable
      // 4cc: invokestatic org/rusherhack/client/impl/C_74D8FD.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4cf: athrow
      // 4d0: ldc2_w 7808014781763886890
      // 4d3: lload 3
      // 4d4: pop2
      // 4d5: pop2
      // 4d6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4d9: goto 4e9
      // 4dc: ldc2_w 7808215027504152142
      // 4df: lload 3
      // 4e0: pop2
      // 4e1: pop2
      // 4e2: checkcast java/lang/Throwable
      // 4e5: invokestatic org/rusherhack/client/impl/C_74D8FD.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4e8: athrow
      // 4e9: iload 5
      // 4eb: ifeq 523
      // 4ee: ldc2_w 7801772302510183720
      // 4f1: lload 3
      // 4f2: pop2
      // 4f3: pop2
      // 4f4: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 4f7: ifnull 5d9
      // 4fa: goto 50a
      // 4fd: ldc2_w 7808215027504152142
      // 500: lload 3
      // 501: pop2
      // 502: pop2
      // 503: checkcast java/lang/Throwable
      // 506: invokestatic org/rusherhack/client/impl/C_74D8FD.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 509: athrow
      // 50a: ldc2_w 7808014781763886890
      // 50d: lload 3
      // 50e: pop2
      // 50f: pop2
      // 510: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 513: goto 523
      // 516: ldc2_w 7808215027504152142
      // 519: lload 3
      // 51a: pop2
      // 51b: pop2
      // 51c: checkcast java/lang/Throwable
      // 51f: invokestatic org/rusherhack/client/impl/C_74D8FD.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 522: athrow
      // 523: ldc2_w 7800781807180814616
      // 526: lload 3
      // 527: pop2
      // 528: pop2
      // 529: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 52c: ldc2_w 7801373111781178357
      // 52f: lload 3
      // 530: pop2
      // 531: pop2
      // 532: invokevirtual net/minecraft/class_1297.method_24515 ()Lnet/minecraft/class_2338;
      // 535: astore 0
      // 536: aload 6
      // 538: aload 11
      // 53a: aload 10
      // 53c: aload 0
      // 53d: dup_x1
      // 53e: aload 9
      // 540: aload 0
      // 541: aload 7
      // 543: ldc2_w 7809086357735239678
      // 546: lload 3
      // 547: pop2
      // 548: pop2
      // 549: getstatic org/rusherhack/client/impl/C_A3BEC9.ѣ Lorg/rusherhack/client/impl/C_A3BEC9;
      // 54c: ldc2_w 7807718856967726077
      // 54f: lload 3
      // 550: pop2
      // 551: pop2
      // 552: invokevirtual org/rusherhack/client/impl/C_A3BEC9.getServerIP ()Ljava/lang/String;
      // 555: ldc2_w 7800373473823282053
      // 558: lload 3
      // 559: pop2
      // 55a: pop2
      // 55b: checkcast java/lang/String
      // 55e: invokevirtual org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.setValue (Ljava/lang/String;)V
      // 561: ldc2_w 7801186755593159446
      // 564: lload 3
      // 565: pop2
      // 566: pop2
      // 567: invokevirtual net/minecraft/class_2382.method_10263 ()I
      // 56a: ldc2_w 7801437544071839843
      // 56d: lload 3
      // 56e: pop2
      // 56f: pop2
      // 570: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 573: ldc2_w 7800373473823282053
      // 576: lload 3
      // 577: pop2
      // 578: pop2
      // 579: checkcast java/lang/String
      // 57c: invokevirtual org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.setValue (Ljava/lang/String;)V
      // 57f: ldc2_w 7807188539571566275
      // 582: lload 3
      // 583: pop2
      // 584: pop2
      // 585: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 588: ldc2_w 7801437544071839843
      // 58b: lload 3
      // 58c: pop2
      // 58d: pop2
      // 58e: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 591: ldc2_w 7800373473823282053
      // 594: lload 3
      // 595: pop2
      // 596: pop2
      // 597: checkcast java/lang/String
      // 59a: invokevirtual org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.setValue (Ljava/lang/String;)V
      // 59d: ldc2_w 7800682456135771970
      // 5a0: lload 3
      // 5a1: pop2
      // 5a2: pop2
      // 5a3: invokevirtual net/minecraft/class_2382.method_10260 ()I
      // 5a6: ldc2_w 7801437544071839843
      // 5a9: lload 3
      // 5aa: pop2
      // 5ab: pop2
      // 5ac: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 5af: ldc2_w 7800373473823282053
      // 5b2: lload 3
      // 5b3: pop2
      // 5b4: pop2
      // 5b5: checkcast java/lang/String
      // 5b8: invokevirtual org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.setValue (Ljava/lang/String;)V
      // 5bb: ldc2_w 7808466977501343745
      // 5be: lload 3
      // 5bf: pop2
      // 5c0: pop2
      // 5c1: invokestatic org/rusherhack/client/api/utils/objects/Dimension.getLoaded ()Lorg/rusherhack/client/api/utils/objects/Dimension;
      // 5c4: ldc2_w 7808509505139342436
      // 5c7: lload 3
      // 5c8: pop2
      // 5c9: pop2
      // 5ca: invokevirtual java/lang/Enum.name ()Ljava/lang/String;
      // 5cd: ldc2_w 7802330484561092644
      // 5d0: lload 3
      // 5d1: pop2
      // 5d2: pop2
      // 5d3: checkcast java/lang/String
      // 5d6: invokevirtual org/rusherhack/client/api/ui/window/content/component/ComboBoxComponent.setSelected (Ljava/lang/String;)V
      // 5d9: new org/rusherhack/client/api/ui/window/content/component/ButtonComponent
      // 5dc: dup
      // 5dd: sipush 7062
      // 5e0: ldc2_w 5173447873976144203
      // 5e3: lload 3
      // 5e4: lxor
      // 5e5: pop2
      // 5e6: pop
      // 5e7: ldc_w "Add"
      // 5ea: ldc2_w 7801294961681014705
      // 5ed: lload 3
      // 5ee: pop2
      // 5ef: pop2
      // 5f0: checkcast java/lang/String
      // 5f3: invokestatic org/rusherhack/core/utils/Version.$ (Ljava/lang/String;)Ljava/lang/String;
      // 5f6: aload 1
      // 5f7: dup_x1
      // 5f8: aload 8
      // 5fa: aload 7
      // 5fc: aload 9
      // 5fe: aload 10
      // 600: aload 11
      // 602: aload 6
      // 604: invokedynamic run (Lorg/rusherhack/client/impl/C_74D8FD;Lorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent;Lorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent;Lorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent;Lorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent;Lorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent;Lorg/rusherhack/client/api/ui/window/content/component/ComboBoxComponent;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/C_74D8FD.lambda$new$2 (Lorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent;Lorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent;Lorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent;Lorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent;Lorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent;Lorg/rusherhack/client/api/ui/window/content/component/ComboBoxComponent;)V, ()V ]
      // 609: invokespecial org/rusherhack/client/api/ui/window/content/component/ButtonComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/lang/String;Ljava/lang/Runnable;)V
      // 60c: dup
      // 60d: astore 0
      // 60e: aload 8
      // 610: aload 7
      // 612: invokedynamic test (Lorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent;Lorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/C_74D8FD.lambda$new$3 (Lorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent;Lorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent;Lorg/rusherhack/client/api/ui/window/content/component/ButtonComponent;)Z, (Lorg/rusherhack/client/api/ui/window/content/component/ButtonComponent;)Z ]
      // 617: ldc2_w 7800874391273244977
      // 61a: lload 3
      // 61b: pop2
      // 61c: pop2
      // 61d: checkcast java/util/function/Predicate
      // 620: invokevirtual org/rusherhack/client/api/ui/window/content/component/ButtonComponent.setPredicate (Ljava/util/function/Predicate;)V
      // 623: aload 1
      // 624: ldc2_w 100.0
      // 627: aload 0
      // 628: dup_x2
      // 629: dup_x2
      // 62a: ldc2_w 14.0
      // 62d: ldc2_w 7809012047785624881
      // 630: lload 3
      // 631: pop2
      // 632: pop2
      // 633: invokevirtual org/rusherhack/client/api/ui/window/content/component/ButtonComponent.setHeight (D)V
      // 636: ldc2_w 7801056552693651449
      // 639: lload 3
      // 63a: pop2
      // 63b: pop2
      // 63c: invokevirtual org/rusherhack/client/api/ui/window/content/component/ButtonComponent.setWidth (D)V
      // 63f: ldc2_w 7808595839122947162
      // 642: lload 3
      // 643: pop2
      // 644: pop2
      // 645: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 648: invokevirtual org/rusherhack/client/api/feature/window/PopupWindow.addContent (Lorg/rusherhack/client/api/ui/window/content/WindowContent;)V
      // 64b: iload 5
      // 64d: ifne 687
      // 650: ldc2_w 7801249347310633878
      // 653: lload 3
      // 654: pop2
      // 655: pop2
      // 656: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 659: ifeq 67d
      // 65c: goto 66c
      // 65f: ldc2_w 7808215027504152142
      // 662: lload 3
      // 663: pop2
      // 664: pop2
      // 665: checkcast java/lang/Throwable
      // 668: invokestatic org/rusherhack/client/impl/C_74D8FD.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 66b: athrow
      // 66c: bipush 0
      // 66d: goto 67e
      // 670: ldc2_w 7808215027504152142
      // 673: lload 3
      // 674: pop2
      // 675: pop2
      // 676: checkcast java/lang/Throwable
      // 679: invokestatic org/rusherhack/client/impl/C_74D8FD.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 67c: athrow
      // 67d: bipush 1
      // 67e: ldc2_w 7801885473063801687
      // 681: lload 3
      // 682: pop2
      // 683: pop2
      // 684: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 687: return
   }

   static {
      i();
      long var11 = b ^ 117459095507056L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[14];
      int var18 = 0;
      String var17 = "sN¹¸\f\u00870ZÄÇÈ\u000f \u0015|-\u0010CÞÀ\u009frtdìt~\u0013\u0091mÂ§\u0007  \fÿ½¢ïÄêÀ\u0004d\u001f<\u0084\u0012ê\u008ab\fë«Y\u000f08Å}¾À\u001e¿\u0011\u0010\u001d\u0005Pí\u0091:Ú}\u0017-÷\fD\u008bz6\u0010{³\u0000´\u0016 \u0097r\u008c#ÅemöOê\u0010Bkõëa5\u0094=EöNÿ8\u009fzJ Ôô\u0015ýñ\b7,üX\u008fÖèÒcäCa°G´{L¿³MaÝVl\u001f\u00ad\u0010zcqÄq'µus\u001b\u0002â\u009bØ'n\u0010æ ¡Ñ\u0087ðõÕ÷çe\u0019Ha4  pï\u009e¥Â\u0010\u0086¶Ò\b¯3t\u0011\u0092\u008bçÀ\u0004\u0082$\u009dj\u008d~ª\u007f)\u0091ÈÈ\u007f \n\u0097s®\u0086{¿\\\u007fº²ä©y\u0017³|·\u0004\\8\u0003\u008bÛûÑÓa:¯\u008a\u0093\u0010B`H\u0000ï }ãó\u009c\u007f¡J\u00ad>¶";
      int var19 = "sN¹¸\f\u00870ZÄÇÈ\u000f \u0015|-\u0010CÞÀ\u009frtdìt~\u0013\u0091mÂ§\u0007  \fÿ½¢ïÄêÀ\u0004d\u001f<\u0084\u0012ê\u008ab\fë«Y\u000f08Å}¾À\u001e¿\u0011\u0010\u001d\u0005Pí\u0091:Ú}\u0017-÷\fD\u008bz6\u0010{³\u0000´\u0016 \u0097r\u008c#ÅemöOê\u0010Bkõëa5\u0094=EöNÿ8\u009fzJ Ôô\u0015ýñ\b7,üX\u008fÖèÒcäCa°G´{L¿³MaÝVl\u001f\u00ad\u0010zcqÄq'µus\u001b\u0002â\u009bØ'n\u0010æ ¡Ñ\u0087ðõÕ÷çe\u0019Ha4  pï\u009e¥Â\u0010\u0086¶Ò\b¯3t\u0011\u0092\u008bçÀ\u0004\u0082$\u009dj\u008d~ª\u007f)\u0091ÈÈ\u007f \n\u0097s®\u0086{¿\\\u007fº²ä©y\u0017³|·\u0004\\8\u0003\u008bÛûÑÓa:¯\u008a\u0093\u0010B`H\u0000ï }ãó\u009c\u007f¡J\u00ad>¶"
         .length();
      char var16 = 16;
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = d(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     c = var20;
                     e = new String[14];
                     m = new HashMap(13);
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
                     String var4 = "K\u008f¶\u0013\u0085nv\u0019eu;\u0083í6Vu";
                     int var5 = "K\u008f¶\u0013\u0085nv\u0019eu;\u0083í6Vu".length();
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

                     k = var6;
                     l = new Integer[2];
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

                  var17 = "\u0003Ü©\u001c@\u0087CGdÙAÇ\u0004\u008dÚÇú1%èÀ±j¼l\n\u0006\rc\u0013'à\u0004÷8û¢J\u0086R \u008b\u0090é1T?°(J\u008a\u0093ÁDÒ\u000f³\u001cÈ!¸\u0014h,~,EÌÃqñþ`";
                  var19 = "\u0003Ü©\u001c@\u0087CGdÙAÇ\u0004\u008dÚÇú1%èÀ±j¼l\n\u0006\rc\u0013'à\u0004÷8û¢J\u0086R \u008b\u0090é1T?°(J\u008a\u0093ÁDÒ\u000f³\u001cÈ!¸\u0014h,~,EÌÃqñþ`"
                     .length();
                  var16 = '(';
                  var23 = -1;
            }

            var24 = var17.substring(++var23, var23 + var16);
            var10001 = 0;
         }
      }
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static String d(byte[] var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 26267;
      if (e[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])j.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_74D8FD", var10);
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
         e[var5] = d(((Cipher)var4[0]).doFinal(var9));
      }

      return e[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_74D8FD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 11747;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_74D8FD", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_74D8FD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int G(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (q[var4] != null) {
         return var4;
      } else {
         Object var5 = p[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 0;
               case 1 -> 1;
               case 2 -> 23;
               case 3 -> 60;
               case 4 -> 21;
               case 5 -> 34;
               case 6 -> 52;
               case 7 -> 32;
               case 8 -> 48;
               case 9 -> 24;
               case 10 -> 19;
               case 11 -> 44;
               case 12 -> 4;
               case 13 -> 33;
               case 14 -> 2;
               case 15 -> 51;
               case 16 -> 36;
               case 17 -> 40;
               case 18 -> 55;
               case 19 -> 10;
               case 20 -> 11;
               case 21 -> 7;
               case 22 -> 37;
               case 23 -> 41;
               case 24 -> 63;
               case 25 -> 14;
               case 26 -> 39;
               case 27 -> 28;
               case 28 -> 13;
               case 29 -> 59;
               case 30 -> 30;
               case 31 -> 45;
               case 32 -> 49;
               case 33 -> 54;
               case 34 -> 3;
               case 35 -> 26;
               case 36 -> 53;
               case 37 -> 47;
               case 38 -> 20;
               case 39 -> 58;
               case 40 -> 12;
               case 41 -> 57;
               case 42 -> 56;
               case 43 -> 38;
               case 44 -> 43;
               case 45 -> 6;
               case 46 -> 5;
               case 47 -> 35;
               case 48 -> 17;
               case 49 -> 22;
               case 50 -> 9;
               case 51 -> 31;
               case 52 -> 62;
               case 53 -> 61;
               case 54 -> 27;
               case 55 -> 16;
               case 56 -> 8;
               case 57 -> 50;
               case 58 -> 29;
               case 59 -> 15;
               case 60 -> 25;
               case 61 -> 46;
               case 62 -> 42;
               default -> 18;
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

            q[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void i() {
      p[0] = "-\fW*p61\u0016Uvj\"!\u0015\u001egn*'\u0010D*c3+PEm,4+\u0010Tkum!\u0011^pg-6PSko3-\u0010Ujvm\u0016\u001bHpD*'\u0012TGm.2\u0011^al7";
      p[1] = "\u001bZKl6I\u0010UZ#KQ\u0003RSj";
      p[2] = "[\u0003\u00071I\u001fG\u0019\u0005mS\u000bW\u001aN|W\u0003Q\u001f\u00141R\u0007D\u001dNό";
      p[3] = boolean.class;
      q[3] = "java/lang/Boolean";
      p[4] = "Q\u001f\u001c1XAM\u0005\u001emBU]\u0006U|F][\u0003\u000f1CYN\u0001UΡ";
      p[5] = "\u0010>\rE\u000f;\u001b1\u001c\nu?\b0\fEC;\u001f";
      p[6] = "L\ft*XZP\u0016vvBN@\u0015=gFFF\u0010g*K_JP`}Y[F\u0013=sKVS\u0011zj^\u0001t\u001fjtEFM\n";
      p[7] = void.class;
      q[7] = "java/lang/Void";
      p[8] = "O\re\u001eXsS\u0017gBBgC\u0014,SFoE\u0011v\u001eKvIQwDCjSQmR@cC\u000bq\u001enoM\u001alCCiN";
      p[9] = "b\u001a)S<3b\u001a>\u000f0<xQ>\u00110)\u007f oIb";
      p[10] = "wie0\u000b;ksgl\u0011/{p,}\u0015'}uv0\u0010#hw,ԩ";
      p[11] = "c\u001f#\r\u0001\u001ch\u00102Bk\u001f|\u001c9\t";
      p[12] = double.class;
      q[12] = "java/lang/Double";
      p[13] = "<p3AF, j1\u001d\\80iz\fX06l AU):,!\u0006\u001a.:l0\u0000Cw0m:\u001bQ7',7\u0000Y)<l1\u0001@w\u0010m9\r[\u001b<z\u0017\u0000Y)<l1\u0001@";
      p[14] = "ZvEs[MFlG/AYVo\f>EQPjVsѶ";
      p[15] = "{[\u001c\"ArgA\u001e~[fwBUo_nqG\u000f\"Rw}\u0007\u001diRsa[\u001e\"DnzM\u0014{\u001dW{Y\u000e|dnzM\u0014{";
      p[16] = "|?\u0014\b-a`%\u0016T7up&]E0fvc\u001fI8sz#\u0014\b\u0016X|*";
      p[17] = "q\u007f\u000b\b N\u0004_\u0000\u00071\u0001eQ\u000b\f5[\u0011";
      p[18] = "cS:\u0019\\/\u007fI8EF;oJsTA(i\u000f(CG6\u007f\u000f\u0010VZ2YU4[]";
      p[19] = "V\u000e}\u000b\u0014MJ\u0014\u007fW\u000eYZ\u00174F\tJ\\RvJ\u0001_P\u0012}\u000b*W^\u001b\u007fW";
      p[20] = "\u0006X\u000b4\u0006j\u0006X\u001ch\ne\u001c\u0013\u001cv\np\u001bbH.]";
      p[21] = "\u0017+2%nm\u0017+%ybb\r`%gbw\n\u0011t80<";
      p[22] = "B$8ecT^>:9y@N=q(}HH8+epQDx*\"?VD8;$f\u000fN91?tOYx\u001c$|CB\u00150%eDC\"";
      p[23] = "},\u0007\u0017p\u0001a6\u0005Kj\u0015q5NZn\u001dw0\u0014\u0017c\u0004{p\u0015P,\u0003{0\u0004VuZq1\u000eMg\u001afp7Pl\u0010})#Vl\u0000w0\u0014";
      p[24] = int.class;
      q[24] = "java/lang/Integer";
      p[25] = "\b>\\\u001ey\u0002\b>KBu\r\u0012uK\\u\u0018\u0015\u0004\u001b\u0001$";
      p[26] = "`s^yM\u0004`sI%A\u000bz8I;A\u001e}I\u001cd\u0018";
      p[27] = "i\\\u001bc\nTuF\u0019?\u0010@eER.\u0014Hc@\bc\u0019Qo\u0000\t$VVo@\u0018\"\u000f\u000feA\u00129\u001dOr\u0000\u001f\"\u0015Qi@\u0019#\f\u000fD[\b9\u0017OEA\u0011=\u0017Oc@\b";
      p[28] = "8\u00161T\u0019w$\f3\b\u0003c4\u000fx\u0019\u0007k2\n\"T\u0002o'\bxɅ";
      p[29] = "*\u0011zF\u0016m6\u000bx\u001a\fy&\b3\u000b\u000bj Mn\r\u0010l,\rzF7}1\u0017t\u0006\u0003";
      p[30] = "|\b%i/*b\u0000?&g*x\n'an189!me6u\b'm";
      p[31] = "(D\u0012\u0001:V4^\u0010] B$][L'Q\"\u0018\u0000[!O4\u0018#J:P.Y\u001b";
      p[32] = "[P;pt%GJ9,n1WIr=j9QL(pg ]\f\u001b2i2UN/";
      p[33] = "Z'f\u000b\" Q(wDO$Q4q\tx)B";
      p[34] = char.class;
      q[34] = "java/lang/Character";
      p[35] = "\u001b_5~e5\u0010P$1\u0004;\u001b[ k";
      p[36] = "9e\u0018%tj><\u000e~\u001d!h\u007f&&x7\u0005:\u000b7w*zd\u0000-xZ8;\u0000,&4cz^(\u001d";
      p[37] = "\\@S 2>\bB\u0003:\u0003.\u0000\u000221g8\u0006\u0002\u00040\u0003l\u0006\u0006\u0003,|2\r\u001c\f\\>m\r\u001dR2e,S\u0019i";
      p[38] = "\rb{7\u0018.Z={<((\u0010L}bI5kg#lX)\u000f{ec\u0017IQin7\u00137\n~\u007fo(";
      p[39] = "/Go2w\u0002|FhUh\u000e?g:1z\u000eC\u00008-m\u0013<^37bc";
      p[40] = "K\u0002/Qs\u0012F\u0014fD\u0010IK\u0015~I|{\u001cU#\u0017-,K\u000e|Bu]AV{\u0010\u0010";
      p[41] = "\u007f?[\u0006Hr!4A\t8s/0^\u0001\u007fcF4\u001b\bCo#1_\u0001V\r\u007f?[\u0006Hr!4A\t8";
      p[42] = "\u0010:~\t\u0004f\u0017chRm9A ]\u000e\u0017(A&\u0006Z\u0006.F,y\u0004\r4I\\";
      p[43] = ";sN.:!zlOzVλ\u0002'\u001b7l+||\f&4\u0010";
      p[44] = "tI\u0004\u0011\u0010;s\u0010\u0012Jyd%S:\u0012\u001cfH\u0016\u0017\u0003\u0013{7H\u001c\u0019\u001c\u000b";
      p[45] = "D\\6u\u0000\u0018\u001fC2+?MEO*{h\u001a\u001a\u0012q\u0017^ATR0-X\u001dA]";
      p[46] = "Dg\n\u0011\"F\u0013)\u0012SS^Hk\u0015\u000fS\u0014KzJ[!\u0015\u0016'Bc3\u001cKm\u0011\u00066XBxsS7H\u0016.\u0001Rj\u0015\u001e\u0016";
      p[47] = "\u001e\t&E[:\u000f\u000b6Yfǥ}\f=I\\:\u0003W*X\u0004\u0001@\u000e4X]o\u001bOj\\f";
      p[48] = "Bl\u001aN$#\u00183\u0000EB$\u001df\u0006M\u0015sG6[!r.\u00102ZSssM:";
      p[49] = "\n_)\rI;\t\n>O*$\u0005\u001d\u000f\u0005G3\t\n>\u0003G_\f[i\u0007R.\u000f\u0019m\u0005*bP\u00014DD9\u0011_0\u007f";
      p[50] = "*8cF:(}gcM\n$,3~\"c+17\u0004\u001b5.<:`\u0007s!sZ";
      p[51] = "Cf&\u00071v@31ERiL$\u0007\u0014>nAXh\u0011>+\u0019*iLc#!e`\u00151)O>!K5\u0012";
      p[52] = "\u0007BARbH]\u001d[Y\u0004OXH]QS\u0018\u0002\u0018\u0003=4EU\u001c\u0001O5\u0018\b\u0014";
      p[53] = "S=\bkr`Ye\u000f9\u0017tS&\n`{F\u0007bP9,\u0011^b\u000e|ut[&\u0007i\u0017";
      p[54] = "<f~\u0014~w-dn\bCΗ_ce\u0018yw!8r\t!L";
      p[55] = "NV,wd[ZOpvYM*\u0017|q3\u0011UIwk<a\u0013Eoc)\u001eMNulY";
      p[56] = "m4(l31jm>7Zn<.\ba!\u0001o5(i<h5j2bZ";
      p[57] = "5cXr*wfb_\u0015!{%C\rq'{Y$\u000fm0f&z\u0004w?\u0016d%\u0004vax?dZrZ";
      p[58] = "&\b\u0001E/b3IT\u0014\u0010ΕO]Y\u001c-bpH\u0018I|";
      p[59] = "\u0013\u00020sM;M\t*|=%Q#,p['*S!k\u0007\u007fT\b6z_D";
      p[60] = "\u0019\u001f\u007fRYv\f^*\u0003fƿp\u001c'\nV,\u001eR&\u0001\u0000I";
      p[61] = "imvV\u0011;9/xMwnk\u007f\u0002[\u0011{ju5<\u0019u}~v\u0003Kb;jI\u0001Ogd('Z\u000e9`\u0013";
      p[62] = "J\u0003hJ\n$@[o\u0018o0J\u0018jA\u0003\u0002\u001e\\0\u0018WUG\\n]\r0B\u0018gHo";
      p[63] = "\u00017. f\u000eZ(*~Y[\u0000$2.\u000e\f^sjB4^P65|9H\u0019#";
      p[64] = "h\u000eC\nO5&\u000fH\\*2;^yS[#0S@F*g1JLS\u001a`h\\\u0017:\u0017c7Q\u001dTL\"iU&";
      p[65] = "yD\u0000=G)~\u001d\u0016f.v(^46Kt#Y\u00190H\u0019x]\n%Wu}A\u001cm.";
      p[66] = "m0qPk{xq$\u0001Tը\u0004`m\b%/9`,\u0012m";
      p[67] = "EH:e~$B\u0011,>\u0017o\u0014R\u001ahl\u0014GI:`q}\u001d\u0016 k\u0017)AN!4yr\u0000\u0010%\u000f";
      p[68] = "AD\u007fsM?B\u0011h1. N\u0006AlO4C\u0006\u00011J7\u001aBs0\u0017j\u0012z<9N8\u0018\u0014gx\u0010<#";
      p[69] = "8[BiCUg\u0004Cerр[\u0000G:\u001c\u001a%_\u0018;\u0010";
      p[70] = "\u001d\u0013g&0s\u0018\u000fqnIaI\bh9\u000eq U~,#o_\u000bu6,\u001f\u001d\u0013g&0s\u0018\u000fqnI";
      p[71] = "\u0012'<\u000bw\u001eHx&\u0000\u0011\u0019M- \bFN\u0017}|d!\u0013@y|\u0016 N\u001dq";
      p[72] = "S*\u007fr5]\r!e}E^\r\u001c\u007f`(X!(|uE\u001b\u00019mh:E\n#b\u0018";
      p[73] = "}\u000f\u0003g\u0005+7L\r/w:F\u000e\u0002$O+!G\u0003 \tS}UY'\u000f44T]aw";
      p[74] = "pSdxr\u0014w\nr#\u001b_!IPs~I*N}u}$qJn`bHtVx(\u001b\u0019tU\u007f)uB5\u000b{\u0012";
      p[75] = "z} \\\b!,a1\fr'j},\u001crs{\u007f!\u0016\r-pe.f\u0019#){0\u001a\brh8K[J*s<%\u0000\u000btw\u0007";
      p[76] = "\u001emvMtx\u001bq`\u0005\r{Nn@XdxN~\u0004\u0002rfQkh\u0007np\u0019\u0012";
      p[77] = "Rm=(cxWq+`\u001ar\u0006w\"Z#\u007f\u0017x?%}t\rwO";
      p[78] = "\u007f\u001a~C/~m\u0004o\u0016\u0012oz\u0012XHtz{\u0018o/|tl\u0013,\u0010.c*\u0007\u0013\u0012*fuE}Ik8q~";
      p[79] = "k\u0013ROFJ<]J\r7\u0004\u0000[@E]X\u007f\u0005K_R(9\tSWGWg\u0002IX7";
      p[80] = "q[Zkkj?ZQ=\u000eύNZ\u0007;m? \u0001Fei\u0004";
      p[81] = "a'T?bC2&SXiOq\u0012\b1hKf%\u0005\"\\Ci%\u0005\"\u0012F7g\u0010 cEuc\u0012X/\u001am:S6t[3>h";
      p[82] = "RG\u00140Ir\r\u0018\u0015<xc\\\u0003r3\u0002r\\\u0005h\u0006x5Z\u0007C.\u0007kQ\u001dL^";
      p[83] = "\u0003#i@\u0005xC33Wl<Z0)C #N 6Cl}X28^\u0013#S(7.\\ _sj\\]}\u0002{R";
      p[84] = "\u0003WHz<HWU\u0018`\rL_\u0015)kiNY\u0015\u001fj\r\u001aY\u0011\u0018vrDR\u000b\u0017\u0006";
      p[85] = "{J+[\u001c0|\u0013=\u0000u{*P\b\\\u000f~*VS\b\u001ex-\\,V\u0015b\",n\t\u0015c|B5HKgG";
      p[86] = "\u0013\",\u0005H^N6#\u0002%F\u001dK|\u0016]AIp'\tY\u001f";
      p[87] = "nIz\nP\u0011/V{^<ıW\u001d/\u0013\u0006\u001b)F8\u0002^ ";
      p[88] = "V*\u0010O\bW\b!\n@xV\u0006%\u0015H?Foq\fIA\u0010\u001dpQ\u0014I(V*\u0010O\bW\b!\n@x";
      p[89] = "r;CCRk`%R\u0016ot}\u0014JH\u0014~\u001bb\u0016O\f(u9W\u0011\b\u0013";
      p[90] = "E\u0011\u0000pB~OI\u0007\"'jE\n\u0002{KX\u0011NX\"\u001b\u000fHN\u0006gEjM\n\u000fr'";
   }

   private static Class H(long var0, long var2) {
      Class var5 = null;
      int var4 = G(var0, var2);
      Object var6 = p[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(q[var4]);
            p[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field q(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field r(Class var0, String var1, Class var2) {
      Field var3 = q(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = r(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field I(long var0, long var2) {
      int var4 = G(var0, var2);
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = q[var4];
         int var7 = var6.indexOf(8);
         Class var8 = H(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = H(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = q(var12, var10, var11);
            if (var13 != null) {
               p[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = r(var14[var15], var10, var11);
                  if (var13 != null) {
                     p[var4] = var13;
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
               var12 = H(2486509845808150L, 0L);
            }
         }
      }
   }

   private static Method q(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method r(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = q(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = r(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method J(long var0, long var2) {
      int var4 = G(var0, var2);
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = q[var4];
         int var7 = var6.indexOf(8);
         Class var8 = H(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = H(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = q(var23, var10, var15, var13, var14);
            if (var26 != null) {
               p[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = H(2486509845808150L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = r(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     p[var4] = var19;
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
               var23 = H(2486509845808150L, 0L);
            }
         }
      }
   }

   private static MethodHandle i(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'm' && var8 != 228 && var8 != 222 && var8 != 195) {
            var11 = J(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 193) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 241) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = I(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'm') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 228) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 222) {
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

   private static Object i(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = i(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("i".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_74D8FD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
