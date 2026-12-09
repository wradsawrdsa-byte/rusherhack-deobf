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
import org.rusherhack.client.api.ui.window.view.TabbedView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.local.LocalAccess;

public final class C_7431A0 extends ResizeableWindow {
   private final List<WindowContent> Ś;
   private final TabbedView ժ;
   private static final long c = C_D10D50.a(7531236224605930460L, 7379168136380410660L, MethodHandles.lookup().lookupClass()).a(225371228279906L);
   private static final String[] e;
   private static final String[] p;
   private static final Map q = new HashMap(13);
   private static final long r;
   private static final Object[] s = new Object[28];
   private static final String[] t = new String[28];

   public C_7431A0() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_7431A0.c J
      // 003: ldc2_w 20834818581688
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: ldc2_w -584146443062279663
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/C_360478.Ө ()Z
      // 014: aload 4
      // 016: dup
      // 017: sipush 16950
      // 01a: ldc2_w 4757881442070449537
      // 01d: lload 1
      // 01e: lxor
      // 01f: pop2
      // 020: pop
      // 021: ldc "eaS eeBt"
      // 023: invokestatic org/rusherhack/client/impl/C_7B66BF.Ӿ (Ljava/lang/String;)Ljava/lang/String;
      // 026: ldc2_w 100.0
      // 029: ldc2_w 200.0
      // 02c: dup2_x2
      // 02d: ldc2_w 150.0
      // 030: invokespecial org/rusherhack/client/api/feature/window/ResizeableWindow.<init> (Ljava/lang/String;DDDD)V
      // 033: new java/util/ArrayList
      // 036: aload 4
      // 038: dup_x2
      // 039: dup
      // 03a: pop2
      // 03b: dup
      // 03c: invokespecial java/util/ArrayList.<init> ()V
      // 03f: putfield org/rusherhack/client/impl/C_7431A0.Ś Ljava/util/List;
      // 042: new org/rusherhack/client/api/ui/window/view/TabbedView
      // 045: aload 4
      // 047: dup
      // 048: pop2
      // 049: dup
      // 04a: aload 4
      // 04c: dup
      // 04d: ldc2_w -583766652887927637
      // 050: lload 1
      // 051: pop2
      // 052: pop2
      // 053: getfield org/rusherhack/client/impl/C_7431A0.Ś Ljava/util/List;
      // 056: invokespecial org/rusherhack/client/api/ui/window/view/TabbedView.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/util/List;)V
      // 059: putfield org/rusherhack/client/impl/C_7431A0.ժ Lorg/rusherhack/client/api/ui/window/view/TabbedView;
      // 05c: new java/util/ArrayList
      // 05f: dup
      // 060: invokespecial java/util/ArrayList.<init> ()V
      // 063: astore 0
      // 064: istore 3
      // 065: new org/rusherhack/client/api/ui/window/context/ContextAction
      // 068: aload 0
      // 069: dup_x1
      // 06a: dup
      // 06b: pop2
      // 06c: dup
      // 06d: sipush 7314
      // 070: ldc2_w 8357733568352293671
      // 073: lload 1
      // 074: lxor
      // 075: pop2
      // 076: pop
      // 077: ldc "Inner Text"
      // 079: ldc2_w -584012557839158778
      // 07c: lload 1
      // 07d: pop2
      // 07e: pop2
      // 07f: checkcast java/lang/String
      // 082: invokedynamic run ()Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/C_7431A0.lambda$new$0 ()V, ()V ]
      // 087: invokespecial org/rusherhack/client/api/ui/window/context/ContextAction.<init> (Ljava/lang/String;Ljava/lang/Runnable;)V
      // 08a: ldc2_w -584323758610964431
      // 08d: lload 1
      // 08e: pop2
      // 08f: pop2
      // 090: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 095: new java/util/ArrayList
      // 098: dup
      // 099: invokespecial java/util/ArrayList.<init> ()V
      // 09c: astore 5
      // 09e: bipush 2
      // 09f: bipush 5
      // 0a0: iand
      // 0a1: bipush 1
      // 0a2: dup
      // 0a3: pop2
      // 0a4: istore 6
      // 0a6: pop
      // 0a7: iload 6
      // 0a9: getstatic org/rusherhack/client/impl/C_7431A0.r J
      // 0ac: l2i
      // 0ad: bipush 1
      // 0ae: dup
      // 0af: pop2
      // 0b0: if_icmpge 109
      // 0b3: new org/rusherhack/client/api/ui/window/content/component/TextComponent
      // 0b6: dup
      // 0b7: aload 4
      // 0b9: iload 6
      // 0bb: sipush 20583
      // 0be: ldc2_w 4608971880734646229
      // 0c1: lload 1
      // 0c2: lxor
      // 0c3: pop2
      // 0c4: pop
      // 0c5: ldc "Hello world! "
      // 0c7: swap
      // 0c8: invokedynamic makeConcatWithConstants (Ljava/lang/String;I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 0cd: invokespecial org/rusherhack/client/api/ui/window/content/component/TextComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/lang/String;)V
      // 0d0: astore 7
      // 0d2: aload 5
      // 0d4: iload 3
      // 0d5: ifne 110
      // 0d8: aload 7
      // 0da: dup
      // 0db: iinc 6 1
      // 0de: aload 0
      // 0df: ldc2_w -583629419769086911
      // 0e2: lload 1
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: checkcast java/util/List
      // 0e8: invokevirtual org/rusherhack/client/api/ui/window/content/WindowContent.setContextMenu (Ljava/util/List;)V
      // 0eb: ldc2_w -584323758610964431
      // 0ee: lload 1
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0f6: pop
      // 0f7: iload 6
      // 0f9: goto 0a9
      // 0fc: ldc2_w -583543261592567766
      // 0ff: lload 1
      // 100: pop2
      // 101: pop2
      // 102: checkcast net/minecraft/class_151
      // 105: invokestatic org/rusherhack/client/impl/C_7431A0.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 108: athrow
      // 109: new java/util/ArrayList
      // 10c: dup
      // 10d: invokespecial java/util/ArrayList.<init> ()V
      // 110: astore 6
      // 112: new org/rusherhack/client/api/ui/window/context/ContextAction
      // 115: aload 6
      // 117: dup_x1
      // 118: dup
      // 119: pop2
      // 11a: dup
      // 11b: sipush 30131
      // 11e: ldc2_w 3355004947637041677
      // 121: lload 1
      // 122: lxor
      // 123: pop2
      // 124: pop
      // 125: ldc "<enc:6969e079>"
      // 127: ldc2_w -583872252749998299
      // 12a: lload 1
      // 12b: pop2
      // 12c: pop2
      // 12d: checkcast java/lang/String
      // 130: invokestatic org/rusherhack/client/impl/C_7B66BF.Ӿ (Ljava/lang/String;)Ljava/lang/String;
      // 133: invokedynamic run ()Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/C_7431A0.lambda$new$1 ()V, ()V ]
      // 138: invokespecial org/rusherhack/client/api/ui/window/context/ContextAction.<init> (Ljava/lang/String;Ljava/lang/Runnable;)V
      // 13b: ldc2_w -584323758610964431
      // 13e: lload 1
      // 13f: pop2
      // 140: pop2
      // 141: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 146: new org/rusherhack/client/api/ui/window/view/ScrollableView
      // 149: dup
      // 14a: sipush 3002
      // 14d: ldc2_w 292446116776969218
      // 150: lload 1
      // 151: lxor
      // 152: pop2
      // 153: pop
      // 154: ldc "Scrollable Text"
      // 156: ldc2_w -584012557839158778
      // 159: lload 1
      // 15a: pop2
      // 15b: pop2
      // 15c: checkcast java/lang/String
      // 15f: aload 4
      // 161: aload 5
      // 163: invokespecial org/rusherhack/client/api/ui/window/view/ScrollableView.<init> (Ljava/lang/String;Lorg/rusherhack/client/api/feature/window/Window;Ljava/util/List;)V
      // 166: astore 7
      // 168: new org/rusherhack/client/api/ui/window/view/SimpleView
      // 16b: dup
      // 16c: sipush 20747
      // 16f: ldc2_w 6083052099566558907
      // 172: lload 1
      // 173: lxor
      // 174: pop2
      // 175: pop
      // 176: ldc "<enc:4f63343b>"
      // 178: ldc2_w -583872252749998299
      // 17b: lload 1
      // 17c: pop2
      // 17d: pop2
      // 17e: checkcast java/lang/String
      // 181: invokestatic org/rusherhack/client/impl/C_7B66BF.Ӿ (Ljava/lang/String;)Ljava/lang/String;
      // 184: new org/rusherhack/client/api/ui/window/content/component/TextComponent
      // 187: aload 4
      // 189: dup
      // 18a: pop2
      // 18b: dup
      // 18c: aload 4
      // 18e: dup_x2
      // 18f: sipush 29781
      // 192: ldc2_w 6929411399608859622
      // 195: lload 1
      // 196: lxor
      // 197: pop2
      // 198: pop
      // 199: ldc "this is a different tab"
      // 19b: ldc2_w -584012557839158778
      // 19e: lload 1
      // 19f: pop2
      // 1a0: pop2
      // 1a1: checkcast java/lang/String
      // 1a4: invokespecial org/rusherhack/client/api/ui/window/content/component/TextComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/lang/String;)V
      // 1a7: ldc2_w -583786386027859549
      // 1aa: lload 1
      // 1ab: pop2
      // 1ac: pop2
      // 1ad: invokestatic java/util/List.of (Ljava/lang/Object;)Ljava/util/List;
      // 1b0: invokespecial org/rusherhack/client/api/ui/window/view/SimpleView.<init> (Ljava/lang/String;Lorg/rusherhack/client/api/feature/window/Window;Ljava/util/List;)V
      // 1b3: astore 0
      // 1b4: aload 4
      // 1b6: aload 7
      // 1b8: aload 6
      // 1ba: ldc2_w -583629419769086911
      // 1bd: lload 1
      // 1be: pop2
      // 1bf: pop2
      // 1c0: checkcast java/util/List
      // 1c3: invokevirtual org/rusherhack/client/api/ui/window/content/WindowContent.setContextMenu (Ljava/util/List;)V
      // 1c6: ldc2_w -583766652887927637
      // 1c9: lload 1
      // 1ca: pop2
      // 1cb: pop2
      // 1cc: getfield org/rusherhack/client/impl/C_7431A0.Ś Ljava/util/List;
      // 1cf: aload 7
      // 1d1: ldc2_w -584323758610964431
      // 1d4: lload 1
      // 1d5: pop2
      // 1d6: pop2
      // 1d7: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1dc: aload 4
      // 1de: ldc2_w -583766652887927637
      // 1e1: lload 1
      // 1e2: pop2
      // 1e3: pop2
      // 1e4: getfield org/rusherhack/client/impl/C_7431A0.Ś Ljava/util/List;
      // 1e7: aload 0
      // 1e8: ldc2_w -584323758610964431
      // 1eb: lload 1
      // 1ec: pop2
      // 1ed: pop2
      // 1ee: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1f3: new java/util/ArrayList
      // 1f6: dup
      // 1f7: invokespecial java/util/ArrayList.<init> ()V
      // 1fa: astore 0
      // 1fb: pop
      // 1fc: pop2
      // 1fd: new org/rusherhack/client/api/ui/window/context/ContextAction
      // 200: aload 0
      // 201: dup_x1
      // 202: dup
      // 203: pop2
      // 204: dup
      // 205: sipush 12452
      // 208: ldc2_w 5053242076286959376
      // 20b: lload 1
      // 20c: lxor
      // 20d: pop2
      // 20e: pop
      // 20f: ldc "<enc:6b82196e>"
      // 211: ldc2_w -583872252749998299
      // 214: lload 1
      // 215: pop2
      // 216: pop2
      // 217: checkcast java/lang/String
      // 21a: invokestatic org/rusherhack/client/impl/C_7B66BF.Ӿ (Ljava/lang/String;)Ljava/lang/String;
      // 21d: invokedynamic run ()Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/C_7431A0.lambda$new$2 ()V, ()V ]
      // 222: invokespecial org/rusherhack/client/api/ui/window/context/ContextAction.<init> (Ljava/lang/String;Ljava/lang/Runnable;)V
      // 225: ldc2_w -584323758610964431
      // 228: lload 1
      // 229: pop2
      // 22a: pop2
      // 22b: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 230: new org/rusherhack/client/api/ui/window/content/component/ParagraphComponent
      // 233: dup
      // 234: aload 4
      // 236: sipush 15778
      // 239: ldc2_w 6340208692620145172
      // 23c: lload 1
      // 23d: lxor
      // 23e: pop2
      // 23f: pop
      // 240: ldc "this is an example of persistent content"
      // 242: ldc2_w -584012557839158778
      // 245: lload 1
      // 246: pop2
      // 247: pop2
      // 248: checkcast java/lang/String
      // 24b: invokespecial org/rusherhack/client/api/ui/window/content/component/ParagraphComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/lang/String;)V
      // 24e: astore 5
      // 250: aload 4
      // 252: aload 5
      // 254: aload 0
      // 255: ldc2_w -583629419769086911
      // 258: lload 1
      // 259: pop2
      // 25a: pop2
      // 25b: checkcast java/util/List
      // 25e: invokevirtual org/rusherhack/client/api/ui/window/content/WindowContent.setContextMenu (Ljava/util/List;)V
      // 261: ldc2_w -583766652887927637
      // 264: lload 1
      // 265: pop2
      // 266: pop2
      // 267: getfield org/rusherhack/client/impl/C_7431A0.Ś Ljava/util/List;
      // 26a: aload 5
      // 26c: ldc2_w -584323758610964431
      // 26f: lload 1
      // 270: pop2
      // 271: pop2
      // 272: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 277: aload 4
      // 279: ldc2_w -583766652887927637
      // 27c: lload 1
      // 27d: pop2
      // 27e: pop2
      // 27f: getfield org/rusherhack/client/impl/C_7431A0.Ś Ljava/util/List;
      // 282: new org/rusherhack/client/api/ui/window/content/component/ParagraphComponent
      // 285: dup
      // 286: aload 4
      // 288: sipush 32711
      // 28b: ldc2_w 376510898447839355
      // 28e: lload 1
      // 28f: lxor
      // 290: pop2
      // 291: pop
      // 292: ldc ".#g .;+w&;06>$g5\"w52)3\"%\"3g9(w*63#\"%g#/2g#&5"
      // 294: ldc2_w -583872252749998299
      // 297: lload 1
      // 298: pop2
      // 299: pop2
      // 29a: checkcast java/lang/String
      // 29d: invokestatic org/rusherhack/client/impl/C_7B66BF.Ӿ (Ljava/lang/String;)Ljava/lang/String;
      // 2a0: invokespecial org/rusherhack/client/api/ui/window/content/component/ParagraphComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/lang/String;)V
      // 2a3: ldc2_w -584323758610964431
      // 2a6: lload 1
      // 2a7: pop2
      // 2a8: pop2
      // 2a9: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 2ae: pop
      // 2af: pop2
      // 2b0: ldc2_w -584416152065316184
      // 2b3: lload 1
      // 2b4: pop2
      // 2b5: pop2
      // 2b6: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 2b9: ifeq 2eb
      // 2bc: iload 3
      // 2bd: ifeq 2e1
      // 2c0: goto 2d0
      // 2c3: ldc2_w -583543261592567766
      // 2c6: lload 1
      // 2c7: pop2
      // 2c8: pop2
      // 2c9: checkcast net/minecraft/class_151
      // 2cc: invokestatic org/rusherhack/client/impl/C_7431A0.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2cf: athrow
      // 2d0: bipush 0
      // 2d1: goto 2e2
      // 2d4: ldc2_w -583543261592567766
      // 2d7: lload 1
      // 2d8: pop2
      // 2d9: pop2
      // 2da: checkcast net/minecraft/class_151
      // 2dd: invokestatic org/rusherhack/client/impl/C_7431A0.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2e0: athrow
      // 2e1: bipush 1
      // 2e2: ldc2_w -584083538831821933
      // 2e5: lload 1
      // 2e6: pop2
      // 2e7: pop2
      // 2e8: invokestatic org/rusherhack/client/impl/C_360478.λ (Z)V
      // 2eb: return
   }

   @Override
   public WindowView getRootView() {
      long var1 = c ^ 10663699096126L;
      long var10001 = 3558511799819308390L;
      return this.ժ;
   }

   static {
      j();
      long var5 = c ^ 137818941113092L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[13];
      int var12 = 0;
      String var11 = "y\u0013\u0007b\"æwG:éÉ[w\u001e¼y KJ]µ\u009bÎd<zißOëõe\u007f\u0014¢g¶\u007f\u009dÈ¿U\r\u0012\u007fQ\\\u0081!XË\u0013\u0082õý}\u000f`Éï\u0007ôñ7\u0093\u0097ÚpæµÌûÀ\n\u008a\u0086a'ðÜ¼U1ù3\u008f¿®EÒu~\u0096\u009c5\u00adExÞwJ\u0098p$\u0015<Üþ\u0000Q]ì.ÿ3\u001c\u0016\u0003¶µ\u0007íþËO\r¹Æõ©Ï\u009aMekìF\u0019 1üa9\u0005\u008e=¯(,sè~¹6Ñ¥\u0094C[0\u0005C§òá¬P\u009b]\u0094f °\n\u0014\u0007ú\u0085ðYdú9\u008c3^Èml²+ÃBÇ>ÜË¤PX7\u0092\u0092:\u0010Zd¤'F@\u009cq\u009fÔSU\u0001»\u0089ë vM\u001d\u001862\u008e\u0081\u0002m\u0082`aFë7Ó¯T|ÚB_4 ggïnHë%(é@LRÜë\u000e\u0089ñ6\u0003\u000e²\u001euxÛT¡{dE%\u0001`\u0011NoùÇÎ\u000eñ\u009aåòë;EÎHBQ\u009a½£þ¨B5Í¶ÁF\u0099\u0096í\u0010çÕ-(\u0081½ô\f½l\u008c$6\u0003\u007fÇ\f'\u001aWZcÇ\u000fM]û\u0097²ø´ß/ÝÝßf\u0002\u001e¹Ý\u0018ÏûEY:ùU7³¥\u0098sö\u0010\u0090G´,uª\u0013Ó\u007f,\u008c\t\u0084º\u0004\\\u0010ÄÒSZ\u001e\u0091\u00012\u001c? \u0095Ë\u0017Ø½";
      int var13 = "y\u0013\u0007b\"æwG:éÉ[w\u001e¼y KJ]µ\u009bÎd<zißOëõe\u007f\u0014¢g¶\u007f\u009dÈ¿U\r\u0012\u007fQ\\\u0081!XË\u0013\u0082õý}\u000f`Éï\u0007ôñ7\u0093\u0097ÚpæµÌûÀ\n\u008a\u0086a'ðÜ¼U1ù3\u008f¿®EÒu~\u0096\u009c5\u00adExÞwJ\u0098p$\u0015<Üþ\u0000Q]ì.ÿ3\u001c\u0016\u0003¶µ\u0007íþËO\r¹Æõ©Ï\u009aMekìF\u0019 1üa9\u0005\u008e=¯(,sè~¹6Ñ¥\u0094C[0\u0005C§òá¬P\u009b]\u0094f °\n\u0014\u0007ú\u0085ðYdú9\u008c3^Èml²+ÃBÇ>ÜË¤PX7\u0092\u0092:\u0010Zd¤'F@\u009cq\u009fÔSU\u0001»\u0089ë vM\u001d\u001862\u008e\u0081\u0002m\u0082`aFë7Ó¯T|ÚB_4 ggïnHë%(é@LRÜë\u000e\u0089ñ6\u0003\u000e²\u001euxÛT¡{dE%\u0001`\u0011NoùÇÎ\u000eñ\u009aåòë;EÎHBQ\u009a½£þ¨B5Í¶ÁF\u0099\u0096í\u0010çÕ-(\u0081½ô\f½l\u008c$6\u0003\u007fÇ\f'\u001aWZcÇ\u000fM]û\u0097²ø´ß/ÝÝßf\u0002\u001e¹Ý\u0018ÏûEY:ùU7³¥\u0098sö\u0010\u0090G´,uª\u0013Ó\u007f,\u008c\t\u0084º\u0004\\\u0010ÄÒSZ\u001e\u0091\u00012\u001c? \u0095Ë\u0017Ø½"
         .length();
      char var10 = 16;
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var11.substring(++var17, var17 + var10);
         byte var10001 = -1;

         while (true) {
            byte[] var15 = var7.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = f(var15).intern();
            switch (var10001) {
               case 0:
                  var14[var12++] = var26;
                  if ((var17 += var10) >= var13) {
                     e = var14;
                     p = new String[13];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -4182419092009992359L;
                     byte[] var4 = var0.doFinal(
                        new byte[]{
                           (byte)((int)(var2 >>> 56)),
                           (byte)((int)(var2 >>> 48)),
                           (byte)((int)(var2 >>> 40)),
                           (byte)((int)(var2 >>> 32)),
                           (byte)((int)(var2 >>> 24)),
                           (byte)((int)(var2 >>> 16)),
                           (byte)((int)(var2 >>> 8)),
                           (byte)((int)var2)
                        }
                     );
                     long var30 = ((long)var4[0] & 255L) << 56
                        | ((long)var4[1] & 255L) << 48
                        | ((long)var4[2] & 255L) << 40
                        | ((long)var4[3] & 255L) << 32
                        | ((long)var4[4] & 255L) << 24
                        | ((long)var4[5] & 255L) << 16
                        | ((long)var4[6] & 255L) << 8
                        | (long)var4[7] & 255L;
                     var10001 = -1;
                     r = var30;
                     return;
                  }

                  var10 = var11.charAt(var17);
                  break;
               default:
                  var14[var12++] = var26;
                  if ((var17 += var10) < var13) {
                     var10 = var11.charAt(var17);
                     continue label37;
                  }

                  var11 = "@\u0089¯(þ\n\u0094'uä\u001bÈÀS½X(\u008c\u007f0[=\u001d\u009d\u0097O^]\u001ckÑ\u001b\u0094Õp~\u0005üðC-|\u0083ehú$\u001dGÎ,5êZ¹2¢";
                  var13 = "@\u0089¯(þ\n\u0094'uä\u001bÈÀS½X(\u008c\u007f0[=\u001d\u009d\u0097O^]\u001ckÑ\u001b\u0094Õp~\u0005üðC-|\u0083ehú$\u001dGÎ,5êZ¹2¢"
                     .length();
                  var10 = 16;
                  var17 = -1;
            }

            var18 = var11.substring(++var17, var17 + var10);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 30804;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_7431A0", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_7431A0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int K(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (t[var4] != null) {
         return var4;
      } else {
         Object var5 = s[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 14;
               case 1 -> 57;
               case 2 -> 15;
               case 3 -> 3;
               case 4 -> 63;
               case 5 -> 37;
               case 6 -> 48;
               case 7 -> 11;
               case 8 -> 60;
               case 9 -> 25;
               case 10 -> 17;
               case 11 -> 29;
               case 12 -> 50;
               case 13 -> 56;
               case 14 -> 52;
               case 15 -> 47;
               case 16 -> 5;
               case 17 -> 35;
               case 18 -> 0;
               case 19 -> 1;
               case 20 -> 28;
               case 21 -> 30;
               case 22 -> 59;
               case 23 -> 34;
               case 24 -> 6;
               case 25 -> 8;
               case 26 -> 62;
               case 27 -> 7;
               case 28 -> 24;
               case 29 -> 55;
               case 30 -> 13;
               case 31 -> 21;
               case 32 -> 23;
               case 33 -> 40;
               case 34 -> 32;
               case 35 -> 51;
               case 36 -> 10;
               case 37 -> 45;
               case 38 -> 31;
               case 39 -> 16;
               case 40 -> 20;
               case 41 -> 41;
               case 42 -> 18;
               case 43 -> 58;
               case 44 -> 2;
               case 45 -> 19;
               case 46 -> 4;
               case 47 -> 53;
               case 48 -> 61;
               case 49 -> 43;
               case 50 -> 49;
               case 51 -> 9;
               case 52 -> 22;
               case 53 -> 26;
               case 54 -> 42;
               case 55 -> 44;
               case 56 -> 33;
               case 57 -> 12;
               case 58 -> 46;
               case 59 -> 27;
               case 60 -> 54;
               case 61 -> 38;
               case 62 -> 39;
               default -> 36;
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

            t[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void j() {
      s[0] = "i9\u0016sKVlv0`\fQw\u000b\u0014`\u0000^n";
      s[1] = ";I+\u001b7b0F:TJz#A3\u001d";
      s[2] = void.class;
      t[2] = "java/lang/Void";
      s[3] = "rgcPL{n}a\fVo~~*\u001dRgx{pPWcmy*¿";
      s[4] = "\u0012`NU}|\u0019o_\u001a\u0000i\u000bu]Y";
      s[5] = "y\u0005HRI\ne\u001fJ\u000eS\u001eu\u001c\u0001\u001fT\rsYZ\bR\u0013eYy\u0019I\f\u007f\u0018A";
      s[6] = "\r~yL|5\u0011d{\u0010f!\u0001g0\u0001b)\u0007bjLg-\u0012`0ȼ";
      s[7] = "\u0011\u000bbBv\u0005\r\u0011`\u001el\u0011\u001d\u0012+\u000fh\u0019\u001b\u0017qBe\u0000\u0017Wp\u0005*\u0007\u0017\u0017a\u0003s^\b\u0010`\u001b*$\u001f\u001bg\t`&\u0017\u001cr";
      s[8] = "J\u0005F\u0000;LV\u001fD\\!XF\u001c\u000fM&K@YRK=ML\u0019F\u0000\u001a\\Q\u0003H@.";
      s[9] = boolean.class;
      t[9] = "java/lang/Boolean";
      s[10] = "\u0010&h\u000ey\u001b\u000e.rA\u001b\u0007\t3";
      s[11] = "_\u001dbC%uT\u0012s\fD{_\u0019wV";
      s[12] = "\u00121\u0013y\u0001x\u000e+\u0011%\u001bl\u001e(Z4\u001fd\u0018-\u0000y\u001a`\r/Zş";
      s[13] = "UdW[\u0002\u0017Ud@\u0007\u000e\u0018O/@\u0019\u000e\rH^\u0012@^";
      s[14] = "t+\u0007^eJh1\u0005\u0002\u007f^x2N\u0013{V~7\u0014^vOrw\u0015\u00199Hr7\u0004\u001f`\u0011x6\u000e\u0004rQow7\u0019y[t.#\u001fyK~7\u0014";
      s[15] = ")\u0018BC{(/F\u0014\u0003\u0006ԕ\u0014C\u001c\u000fo)l\u0010\u001f\u0002c\u0014";
      s[16] = "\u001ae\u0007\u0002<\u0011Kq\u0002\rWԍ&1S\u001d=U_c\u0018\u00170";
      s[17] = "\u0000a!\t}T\u000fz9^\u001fXSm_\\fHC9#[p\u000b\u0005\u0001a\fbX\u0002y2\u000foT?";
      s[18] = " ]u<X?lPy>`Ϩ\u0010\u001e\u007f|\tfhM|q\u0005[)P/~\u0001j~Qz}`";
      s[19] = "i&\nle7%+\u0006n]ҳYe\u0000,4n!6\u0003!8S";
      s[20] = "\u00067-d2=\u0003?0\t(#\u000ba6m6YS7:q30\u0016>7tP`\u001a85ha7\u001bm6\t";
      s[21] = "\u001aejO}\u0000@o&X\u0003B&f+O{\rO#\"B~n\u001fokG`\u0007ZffB\u0003";
      s[22] = "f%)T\u0007Ii>1\u0003eK7EhG\u001cPa9oQ_\u0016Yz7@\u000fN<u,XX,";
      s[23] = "0Si?tvxVf>\u0018Ӫ\n\b2~`\u007fcM;se\u001c3\u0001rv{uv\b\u007fs\u0018";
      s[24] = ";>\u0018F\u000b\u0018{3\u0010\u000bz\u001d},}XJ\u001dm2\u0019]B\u0000";
      s[25] = "G\u0017\u0007\u0005+{\u0016\u0003\u0002\n@ŗ{A\u0003\u001e*g\u001eN\u0018\u0006}";
      s[26] = "5\r\f\u0004?Ad\u0019\t\u000bTR\tU\u0004\u0003hDl\u0018\u0013\b/?8\b\n]/Zu\u001f\u0001\u001aT";
      s[27] = "P:D,^\u001e]iE!a\u0000Tyb\"\u0007\u0007TuU\u0000\f\u001dD\u0005\u0016%\u001f\u0011[`\u0019>\u0007F9<Yz\u001e\u001a\bkX/\u001d{";
   }

   private static Class L(long var0, long var2) {
      Class var5 = null;
      int var4 = K(var0, var2);
      Object var6 = s[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(t[var4]);
            s[var4] = var5;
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
      Object var5 = s[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = t[var4];
         int var7 = var6.indexOf(8);
         Class var8 = L(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = L(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = s(var12, var10, var11);
            if (var13 != null) {
               s[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = t(var14[var15], var10, var11);
                  if (var13 != null) {
                     s[var4] = var13;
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
               var12 = L(786369197956682L, 0L);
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
      Object var5 = s[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = t[var4];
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
               s[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = L(786369197956682L, 0L);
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
                     s[var4] = var19;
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
               var23 = L(786369197956682L, 0L);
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
         if (var8 != 'i' && var8 != 'V' && var8 != 'R' && var8 != 'O') {
            var11 = N(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 199) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'B') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = M(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'i') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'V') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'R') {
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

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("j".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_7431A0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
