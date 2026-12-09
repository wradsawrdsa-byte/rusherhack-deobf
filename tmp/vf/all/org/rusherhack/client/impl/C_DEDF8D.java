package org.rusherhack.client.impl;

import java.awt.Color;
import java.io.IOException;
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
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.api.ui.theme.ITheme;
import org.rusherhack.client.api.ui.theme.IThemeManager;
import org.rusherhack.client.api.utils.objects.TextField;
import org.rusherhack.local.LocalAccess;

public final class C_DEDF8D extends C_304BA0 {
   private final C_304BA0 Ռ;
   public static C_DEDF8D ϊ;
   private final List<C_7A6245> Ƙ;
   private final TextField Ϣ;
   private final IGraphic հ;
   private C_7A6245 ί;
   private boolean ɜ;
   public static final Color ʧ;
   private int Ƚ;
   private static int[] У;
   private static final long b = C_D10D50.a(-4965655906362433289L, 9209635556473692505L, MethodHandles.lookup().lookupClass()).a(12817875965586L);
   private static final String c;
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final Object[] m = new Object[138];
   private static final String[] n = new String[138];

   private void ѵ(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_DEDF8D.b J
      // 003: ldc2_w 120109758881074
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w -894895798499808223
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/C_DEDF8D.ĵ ()[I
      // 014: aload 5
      // 016: ldc2_w -884872701435260119
      // 019: lload 2
      // 01a: pop2
      // 01b: pop2
      // 01c: getfield org/rusherhack/client/impl/C_DEDF8D.Ƙ Ljava/util/List;
      // 01f: ldc2_w -889335338792070298
      // 022: lload 2
      // 023: pop2
      // 024: pop2
      // 025: invokeinterface java/util/List.clear ()V 1
      // 02a: ldc2_w -890955684471721613
      // 02d: lload 2
      // 02e: pop2
      // 02f: pop2
      // 030: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 033: ldc2_w -890661950473928613
      // 036: lload 2
      // 037: pop2
      // 038: pop2
      // 039: invokevirtual org/rusherhack/client/C_D4316F.Ū ()Lorg/rusherhack/client/impl/C_C0940A;
      // 03c: ldc2_w -888441061154440590
      // 03f: lload 2
      // 040: pop2
      // 041: pop2
      // 042: invokevirtual org/rusherhack/client/impl/C_C0940A.ҽ ()Ljava/util/List;
      // 045: ldc2_w -890025189043449252
      // 048: lload 2
      // 049: pop2
      // 04a: pop2
      // 04b: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 050: astore 8
      // 052: astore 4
      // 054: aload 8
      // 056: ldc2_w -889015274181761485
      // 059: lload 2
      // 05a: pop2
      // 05b: pop2
      // 05c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 061: ifeq 161
      // 064: aload 8
      // 066: ldc2_w -887313098720823750
      // 069: lload 2
      // 06a: pop2
      // 06b: pop2
      // 06c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 071: checkcast org/rusherhack/client/api/feature/module/IModule
      // 074: dup
      // 075: astore 9
      // 077: aload 4
      // 079: ifnonnull 0c3
      // 07c: ldc2_w -887456462933489015
      // 07f: lload 2
      // 080: pop2
      // 081: pop2
      // 082: invokeinterface org/rusherhack/core/interfaces/IHideable.isHidden ()Z 1
      // 087: aload 4
      // 089: ifnonnull 196
      // 08c: goto 09c
      // 08f: ldc2_w -888640316079416068
      // 092: lload 2
      // 093: pop2
      // 094: pop2
      // 095: checkcast net/minecraft/class_151
      // 098: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09b: athrow
      // 09c: ifeq 0c1
      // 09f: goto 0af
      // 0a2: ldc2_w -888640316079416068
      // 0a5: lload 2
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: checkcast net/minecraft/class_151
      // 0ab: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ae: athrow
      // 0af: aload 8
      // 0b1: goto 056
      // 0b4: ldc2_w -888640316079416068
      // 0b7: lload 2
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: checkcast net/minecraft/class_151
      // 0bd: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c0: athrow
      // 0c1: aload 9
      // 0c3: ldc2_w -894780198521585729
      // 0c6: lload 2
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: invokeinterface org/rusherhack/core/interfaces/INamed.getAliases ()[Ljava/lang/String; 1
      // 0ce: dup
      // 0cf: astore 7
      // 0d1: arraylength
      // 0d2: istore 0
      // 0d3: bipush 3
      // 0d4: bipush 4
      // 0d5: iand
      // 0d6: bipush 1
      // 0d7: dup
      // 0d8: pop2
      // 0d9: dup
      // 0da: istore 6
      // 0dc: iload 0
      // 0dd: if_icmpge 054
      // 0e0: aload 7
      // 0e2: iload 6
      // 0e4: aaload
      // 0e5: dup
      // 0e6: astore 10
      // 0e8: ldc2_w -891178530065426472
      // 0eb: lload 2
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 0f1: aload 1
      // 0f2: ldc2_w -891178530065426472
      // 0f5: lload 2
      // 0f6: pop2
      // 0f7: pop2
      // 0f8: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 0fb: ldc2_w -895059343362127109
      // 0fe: lload 2
      // 0ff: pop2
      // 100: pop2
      // 101: checkcast java/lang/CharSequence
      // 104: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 107: aload 4
      // 109: ifnonnull 061
      // 10c: aload 4
      // 10e: ifnonnull 15e
      // 111: ifeq 159
      // 114: goto 124
      // 117: ldc2_w -888640316079416068
      // 11a: lload 2
      // 11b: pop2
      // 11c: pop2
      // 11d: checkcast net/minecraft/class_151
      // 120: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 123: athrow
      // 124: aload 5
      // 126: ldc2_w -884872701435260119
      // 129: lload 2
      // 12a: pop2
      // 12b: pop2
      // 12c: getfield org/rusherhack/client/impl/C_DEDF8D.Ƙ Ljava/util/List;
      // 12f: new org/rusherhack/client/impl/C_9FE0F9
      // 132: dup
      // 133: aload 9
      // 135: invokespecial org/rusherhack/client/impl/C_9FE0F9.<init> (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 138: ldc2_w -888484169782333626
      // 13b: lload 2
      // 13c: pop2
      // 13d: pop2
      // 13e: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 143: pop
      // 144: aload 4
      // 146: ifnull 054
      // 149: goto 159
      // 14c: ldc2_w -888640316079416068
      // 14f: lload 2
      // 150: pop2
      // 151: pop2
      // 152: checkcast net/minecraft/class_151
      // 155: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 158: athrow
      // 159: iinc 6 1
      // 15c: iload 6
      // 15e: goto 0dc
      // 161: ldc2_w -890955684471721613
      // 164: lload 2
      // 165: pop2
      // 166: pop2
      // 167: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 16a: ldc2_w -890661950473928613
      // 16d: lload 2
      // 16e: pop2
      // 16f: pop2
      // 170: invokevirtual org/rusherhack/client/C_D4316F.Ū ()Lorg/rusherhack/client/impl/C_C0940A;
      // 173: ldc2_w -888441061154440590
      // 176: lload 2
      // 177: pop2
      // 178: pop2
      // 179: invokevirtual org/rusherhack/client/impl/C_C0940A.ҽ ()Ljava/util/List;
      // 17c: ldc2_w -890025189043449252
      // 17f: lload 2
      // 180: pop2
      // 181: pop2
      // 182: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 187: astore 8
      // 189: aload 8
      // 18b: ldc2_w -889015274181761485
      // 18e: lload 2
      // 18f: pop2
      // 190: pop2
      // 191: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 196: ifeq 4d1
      // 199: aload 8
      // 19b: ldc2_w -887313098720823750
      // 19e: lload 2
      // 19f: pop2
      // 1a0: pop2
      // 1a1: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1a6: checkcast org/rusherhack/client/api/feature/module/IModule
      // 1a9: dup
      // 1aa: astore 9
      // 1ac: aload 4
      // 1ae: ifnonnull 1f8
      // 1b1: ldc2_w -887456462933489015
      // 1b4: lload 2
      // 1b5: pop2
      // 1b6: pop2
      // 1b7: invokeinterface org/rusherhack/core/interfaces/IHideable.isHidden ()Z 1
      // 1bc: aload 4
      // 1be: ifnonnull 4e7
      // 1c1: goto 1d1
      // 1c4: ldc2_w -888640316079416068
      // 1c7: lload 2
      // 1c8: pop2
      // 1c9: pop2
      // 1ca: checkcast net/minecraft/class_151
      // 1cd: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1d0: athrow
      // 1d1: ifeq 1f6
      // 1d4: goto 1e4
      // 1d7: ldc2_w -888640316079416068
      // 1da: lload 2
      // 1db: pop2
      // 1dc: pop2
      // 1dd: checkcast net/minecraft/class_151
      // 1e0: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e3: athrow
      // 1e4: aload 8
      // 1e6: goto 18b
      // 1e9: ldc2_w -888640316079416068
      // 1ec: lload 2
      // 1ed: pop2
      // 1ee: pop2
      // 1ef: checkcast net/minecraft/class_151
      // 1f2: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1f5: athrow
      // 1f6: aload 9
      // 1f8: ldc2_w -894949696005555159
      // 1fb: lload 2
      // 1fc: pop2
      // 1fd: pop2
      // 1fe: invokeinterface org/rusherhack/core/feature/IFeatureConfigurable.getSettings ()Ljava/util/List; 1
      // 203: ldc2_w -890025189043449252
      // 206: lload 2
      // 207: pop2
      // 208: pop2
      // 209: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 20e: astore 7
      // 210: aload 7
      // 212: ldc2_w -889015274181761485
      // 215: lload 2
      // 216: pop2
      // 217: pop2
      // 218: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 21d: ifeq 189
      // 220: aload 7
      // 222: ldc2_w -887313098720823750
      // 225: lload 2
      // 226: pop2
      // 227: pop2
      // 228: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 22d: checkcast org/rusherhack/core/setting/Setting
      // 230: dup
      // 231: astore 0
      // 232: aload 4
      // 234: ifnonnull 270
      // 237: ldc2_w -887569535850217387
      // 23a: lload 2
      // 23b: pop2
      // 23c: pop2
      // 23d: invokevirtual org/rusherhack/core/setting/Setting.isHidden ()Z
      // 240: aload 4
      // 242: ifnonnull 196
      // 245: goto 255
      // 248: ldc2_w -888640316079416068
      // 24b: lload 2
      // 24c: pop2
      // 24d: pop2
      // 24e: checkcast net/minecraft/class_151
      // 251: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 254: athrow
      // 255: aload 4
      // 257: ifnonnull 196
      // 25a: ifeq 26f
      // 25d: aload 7
      // 25f: goto 212
      // 262: ldc2_w -888640316079416068
      // 265: lload 2
      // 266: pop2
      // 267: pop2
      // 268: checkcast net/minecraft/class_151
      // 26b: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 26e: athrow
      // 26f: aload 0
      // 270: ldc2_w -894780198521585729
      // 273: lload 2
      // 274: pop2
      // 275: pop2
      // 276: invokeinterface org/rusherhack/core/interfaces/INamed.getAliases ()[Ljava/lang/String; 1
      // 27b: dup
      // 27c: astore 6
      // 27e: arraylength
      // 27f: istore 10
      // 281: bipush 2
      // 282: bipush 5
      // 283: iand
      // 284: bipush 1
      // 285: dup
      // 286: pop2
      // 287: dup
      // 288: istore 11
      // 28a: iload 10
      // 28c: if_icmpge 31d
      // 28f: aload 6
      // 291: iload 11
      // 293: aaload
      // 294: dup
      // 295: astore 12
      // 297: ldc2_w -891178530065426472
      // 29a: lload 2
      // 29b: pop2
      // 29c: pop2
      // 29d: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 2a0: aload 1
      // 2a1: ldc2_w -891178530065426472
      // 2a4: lload 2
      // 2a5: pop2
      // 2a6: pop2
      // 2a7: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 2aa: ldc2_w -895059343362127109
      // 2ad: lload 2
      // 2ae: pop2
      // 2af: pop2
      // 2b0: checkcast java/lang/CharSequence
      // 2b3: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 2b6: aload 4
      // 2b8: ifnonnull 321
      // 2bb: aload 4
      // 2bd: ifnonnull 31a
      // 2c0: goto 2d0
      // 2c3: ldc2_w -888640316079416068
      // 2c6: lload 2
      // 2c7: pop2
      // 2c8: pop2
      // 2c9: checkcast net/minecraft/class_151
      // 2cc: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2cf: athrow
      // 2d0: ifeq 315
      // 2d3: goto 2e3
      // 2d6: ldc2_w -888640316079416068
      // 2d9: lload 2
      // 2da: pop2
      // 2db: pop2
      // 2dc: checkcast net/minecraft/class_151
      // 2df: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2e2: athrow
      // 2e3: aload 0
      // 2e4: aload 5
      // 2e6: ldc2_w -884872701435260119
      // 2e9: lload 2
      // 2ea: pop2
      // 2eb: pop2
      // 2ec: getfield org/rusherhack/client/impl/C_DEDF8D.Ƙ Ljava/util/List;
      // 2ef: new org/rusherhack/client/impl/C_56D7F1
      // 2f2: dup
      // 2f3: aload 9
      // 2f5: aload 0
      // 2f6: invokespecial org/rusherhack/client/impl/C_56D7F1.<init> (Lorg/rusherhack/client/api/feature/module/IModule;Lorg/rusherhack/core/setting/Setting;)V
      // 2f9: ldc2_w -888484169782333626
      // 2fc: lload 2
      // 2fd: pop2
      // 2fe: pop2
      // 2ff: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 304: pop
      // 305: goto 31e
      // 308: ldc2_w -888640316079416068
      // 30b: lload 2
      // 30c: pop2
      // 30d: pop2
      // 30e: checkcast net/minecraft/class_151
      // 311: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 314: athrow
      // 315: iinc 11 1
      // 318: iload 11
      // 31a: goto 28a
      // 31d: aload 0
      // 31e: instanceof org/rusherhack/core/setting/EnumSetting
      // 321: ifeq 3ce
      // 324: aload 0
      // 325: checkcast org/rusherhack/core/setting/EnumSetting
      // 328: dup
      // 329: astore 6
      // 32b: bipush 2
      // 32c: bipush 3
      // 32d: ixor
      // 32e: dup
      // 32f: dup
      // 330: pop2
      // 331: ldc2_w -889114684987424129
      // 334: lload 2
      // 335: pop2
      // 336: pop2
      // 337: invokevirtual org/rusherhack/core/setting/EnumSetting.getOptions (Z)[Ljava/lang/String;
      // 33a: dup
      // 33b: astore 10
      // 33d: arraylength
      // 33e: istore 11
      // 340: bipush 5
      // 341: bipush 3
      // 342: ishr
      // 343: bipush 1
      // 344: dup
      // 345: pop2
      // 346: dup
      // 347: istore 12
      // 349: iload 11
      // 34b: if_icmpge 3ce
      // 34e: aload 10
      // 350: iload 12
      // 352: aaload
      // 353: dup
      // 354: astore 13
      // 356: ldc2_w -891178530065426472
      // 359: lload 2
      // 35a: pop2
      // 35b: pop2
      // 35c: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 35f: aload 1
      // 360: ldc2_w -891178530065426472
      // 363: lload 2
      // 364: pop2
      // 365: pop2
      // 366: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 369: ldc2_w -895059343362127109
      // 36c: lload 2
      // 36d: pop2
      // 36e: pop2
      // 36f: checkcast java/lang/CharSequence
      // 372: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 375: aload 4
      // 377: ifnonnull 21d
      // 37a: aload 4
      // 37c: ifnonnull 3cb
      // 37f: ifeq 3c6
      // 382: goto 392
      // 385: ldc2_w -888640316079416068
      // 388: lload 2
      // 389: pop2
      // 38a: pop2
      // 38b: checkcast net/minecraft/class_151
      // 38e: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 391: athrow
      // 392: aload 0
      // 393: aload 5
      // 395: ldc2_w -884872701435260119
      // 398: lload 2
      // 399: pop2
      // 39a: pop2
      // 39b: getfield org/rusherhack/client/impl/C_DEDF8D.Ƙ Ljava/util/List;
      // 39e: new org/rusherhack/client/impl/C_56D7F1
      // 3a1: dup
      // 3a2: aload 9
      // 3a4: aload 0
      // 3a5: aload 13
      // 3a7: invokespecial org/rusherhack/client/impl/C_56D7F1.<init> (Lorg/rusherhack/client/api/feature/module/IModule;Lorg/rusherhack/core/setting/Setting;Ljava/lang/String;)V
      // 3aa: ldc2_w -888484169782333626
      // 3ad: lload 2
      // 3ae: pop2
      // 3af: pop2
      // 3b0: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 3b5: pop
      // 3b6: goto 3cf
      // 3b9: ldc2_w -888640316079416068
      // 3bc: lload 2
      // 3bd: pop2
      // 3be: pop2
      // 3bf: checkcast net/minecraft/class_151
      // 3c2: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c5: athrow
      // 3c6: iinc 12 1
      // 3c9: iload 12
      // 3cb: goto 349
      // 3ce: aload 0
      // 3cf: ldc2_w -889424991601829951
      // 3d2: lload 2
      // 3d3: pop2
      // 3d4: pop2
      // 3d5: invokevirtual org/rusherhack/core/setting/Setting.getAllSubSettings ()Ljava/util/List;
      // 3d8: ldc2_w -890025189043449252
      // 3db: lload 2
      // 3dc: pop2
      // 3dd: pop2
      // 3de: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 3e3: astore 6
      // 3e5: aload 6
      // 3e7: ldc2_w -889015274181761485
      // 3ea: lload 2
      // 3eb: pop2
      // 3ec: pop2
      // 3ed: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 3f2: ifeq 210
      // 3f5: aload 6
      // 3f7: ldc2_w -887313098720823750
      // 3fa: lload 2
      // 3fb: pop2
      // 3fc: pop2
      // 3fd: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 402: checkcast org/rusherhack/core/setting/Setting
      // 405: dup
      // 406: astore 10
      // 408: ldc2_w -894780198521585729
      // 40b: lload 2
      // 40c: pop2
      // 40d: pop2
      // 40e: invokeinterface org/rusherhack/core/interfaces/INamed.getAliases ()[Ljava/lang/String; 1
      // 413: dup
      // 414: astore 11
      // 416: arraylength
      // 417: istore 12
      // 419: bipush 2
      // 41a: bipush 5
      // 41b: iand
      // 41c: bipush 1
      // 41d: dup
      // 41e: pop2
      // 41f: dup
      // 420: aload 4
      // 422: ifnonnull 50c
      // 425: aload 4
      // 427: ifnonnull 50c
      // 42a: goto 43a
      // 42d: ldc2_w -888640316079416068
      // 430: lload 2
      // 431: pop2
      // 432: pop2
      // 433: checkcast net/minecraft/class_151
      // 436: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 439: athrow
      // 43a: istore 13
      // 43c: iload 12
      // 43e: if_icmpge 3e5
      // 441: aload 11
      // 443: iload 13
      // 445: aaload
      // 446: ldc2_w -891178530065426472
      // 449: lload 2
      // 44a: pop2
      // 44b: pop2
      // 44c: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 44f: aload 1
      // 450: ldc2_w -891178530065426472
      // 453: lload 2
      // 454: pop2
      // 455: pop2
      // 456: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 459: ldc2_w -895059343362127109
      // 45c: lload 2
      // 45d: pop2
      // 45e: pop2
      // 45f: checkcast java/lang/CharSequence
      // 462: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 465: aload 4
      // 467: ifnonnull 3f2
      // 46a: goto 47a
      // 46d: ldc2_w -888640316079416068
      // 470: lload 2
      // 471: pop2
      // 472: pop2
      // 473: checkcast net/minecraft/class_151
      // 476: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 479: athrow
      // 47a: aload 4
      // 47c: ifnonnull 4ce
      // 47f: ifeq 4c9
      // 482: goto 492
      // 485: ldc2_w -888640316079416068
      // 488: lload 2
      // 489: pop2
      // 48a: pop2
      // 48b: checkcast net/minecraft/class_151
      // 48e: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 491: athrow
      // 492: aload 5
      // 494: ldc2_w -884872701435260119
      // 497: lload 2
      // 498: pop2
      // 499: pop2
      // 49a: getfield org/rusherhack/client/impl/C_DEDF8D.Ƙ Ljava/util/List;
      // 49d: new org/rusherhack/client/impl/C_56D7F1
      // 4a0: dup
      // 4a1: aload 9
      // 4a3: aload 10
      // 4a5: invokespecial org/rusherhack/client/impl/C_56D7F1.<init> (Lorg/rusherhack/client/api/feature/module/IModule;Lorg/rusherhack/core/setting/Setting;)V
      // 4a8: ldc2_w -888484169782333626
      // 4ab: lload 2
      // 4ac: pop2
      // 4ad: pop2
      // 4ae: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 4b3: pop
      // 4b4: aload 4
      // 4b6: ifnull 3e5
      // 4b9: goto 4c9
      // 4bc: ldc2_w -888640316079416068
      // 4bf: lload 2
      // 4c0: pop2
      // 4c1: pop2
      // 4c2: checkcast net/minecraft/class_151
      // 4c5: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4c8: athrow
      // 4c9: iinc 13 1
      // 4cc: iload 13
      // 4ce: goto 43c
      // 4d1: aload 5
      // 4d3: ldc2_w -884872701435260119
      // 4d6: lload 2
      // 4d7: pop2
      // 4d8: pop2
      // 4d9: getfield org/rusherhack/client/impl/C_DEDF8D.Ƙ Ljava/util/List;
      // 4dc: ldc2_w -884007808980380505
      // 4df: lload 2
      // 4e0: pop2
      // 4e1: pop2
      // 4e2: invokeinterface java/util/List.size ()I 1
      // 4e7: aload 4
      // 4e9: ifnonnull 574
      // 4ec: sipush 23025
      // 4ef: ldc2_w 5361913850250486159
      // 4f2: lload 2
      // 4f3: lxor
      // 4f4: invokedynamic k (IJ)I bsm=org/rusherhack/client/impl/C_DEDF8D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f9: bipush 1
      // 4fa: dup
      // 4fb: pop2
      // 4fc: goto 50c
      // 4ff: ldc2_w -888640316079416068
      // 502: lload 2
      // 503: pop2
      // 504: pop2
      // 505: checkcast net/minecraft/class_151
      // 508: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 50b: athrow
      // 50c: if_icmple 575
      // 50f: aload 5
      // 511: dup
      // 512: ldc2_w -884872701435260119
      // 515: lload 2
      // 516: pop2
      // 517: pop2
      // 518: getfield org/rusherhack/client/impl/C_DEDF8D.Ƙ Ljava/util/List;
      // 51b: swap
      // 51c: ldc2_w -884872701435260119
      // 51f: lload 2
      // 520: pop2
      // 521: pop2
      // 522: getfield org/rusherhack/client/impl/C_DEDF8D.Ƙ Ljava/util/List;
      // 525: sipush 13306
      // 528: ldc2_w 5421333888433294215
      // 52b: lload 2
      // 52c: lxor
      // 52d: invokedynamic k (IJ)I bsm=org/rusherhack/client/impl/C_DEDF8D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 532: bipush 1
      // 533: dup
      // 534: pop2
      // 535: aload 5
      // 537: ldc2_w -884872701435260119
      // 53a: lload 2
      // 53b: pop2
      // 53c: pop2
      // 53d: getfield org/rusherhack/client/impl/C_DEDF8D.Ƙ Ljava/util/List;
      // 540: ldc2_w -884007808980380505
      // 543: lload 2
      // 544: pop2
      // 545: pop2
      // 546: invokeinterface java/util/List.size ()I 1
      // 54b: ldc2_w -890639022660512040
      // 54e: lload 2
      // 54f: pop2
      // 550: pop2
      // 551: invokeinterface java/util/List.subList (II)Ljava/util/List; 3
      // 556: ldc2_w -888124235496887488
      // 559: lload 2
      // 55a: pop2
      // 55b: pop2
      // 55c: checkcast java/util/Collection
      // 55f: invokeinterface java/util/List.removeAll (Ljava/util/Collection;)Z 2
      // 564: goto 574
      // 567: ldc2_w -888640316079416068
      // 56a: lload 2
      // 56b: pop2
      // 56c: pop2
      // 56d: checkcast net/minecraft/class_151
      // 570: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 573: athrow
      // 574: pop
      // 575: return
   }

   public C_DEDF8D(C_304BA0 var1) {
      long var2 = b ^ 88630859799782L;
      super();
      this.Ϣ = new TextField(this::ѵ);
      int var10004 = 5 >> 3;
      int var10008 = 3 ^ 3;
      this.Ƙ = new ArrayList<>();
      boolean var10010 = true;
      long var10009 = -990578792226940871L;
      this.Ƚ = var10008;
      long var10007 = -973136602502677063L;
      this.ί = null;
      boolean var10006 = true;
      long var10005 = -977891206419702404L;
      this.ɜ = (boolean)var10004;
      long var10003 = -973515799260220128L;
      ϊ = this;
      this.Ռ = var1;

      C_DEDF8D var8;
      label13: {
         try {
            var10003 = -976118325030476291L;
            String var10002 = ItemReference.$(c);
            int var10 = a<"k">(3665, 1184766837963143165L ^ var2);
            boolean var12 = true;
            var10004 = a<"k">(23969, 2984436234305954828L ^ var2);
            var10006 = true;
            var6 = new VectorGraphic(var10002, var10, var10004);
         } catch (IOException var4) {
            var6 = null;
            var8 = this;
            break label13;
         }

         var8 = this;
      }

      var8.հ = var6;
   }

   private void ї() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_DEDF8D.b J
      // 03: ldc2_w 13371632613423
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 4
      // 0b: ldc2_w -7599314097606784708
      // 0e: lload 1
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/client/impl/C_DEDF8D.ĵ ()[I
      // 14: bipush 2
      // 15: bipush 5
      // 16: iand
      // 17: aload 4
      // 19: dup_x1
      // 1a: ldc2_w -7591523811578024288
      // 1d: lload 1
      // 1e: pop2
      // 1f: pop2
      // 20: getfield org/rusherhack/client/impl/C_DEDF8D.Ϣ Lorg/rusherhack/client/api/utils/objects/TextField;
      // 23: ldc2_w -7585669459587487276
      // 26: lload 1
      // 27: pop2
      // 28: pop2
      // 29: invokevirtual org/rusherhack/client/api/utils/objects/TextField.reset ()V
      // 2c: bipush 1
      // 2d: dup
      // 2e: pop2
      // 2f: ldc2_w -7586173239113589406
      // 32: lload 1
      // 33: pop2
      // 34: pop2
      // 35: invokevirtual org/rusherhack/client/impl/C_304BA0.ԃ (Z)V
      // 38: astore 3
      // 39: ldc2_w -7584112818503756690
      // 3c: lload 1
      // 3d: pop2
      // 3e: pop2
      // 3f: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 42: ldc2_w -7591664186521772486
      // 45: lload 1
      // 46: pop2
      // 47: pop2
      // 48: invokevirtual org/rusherhack/client/C_D4316F.Է ()Lorg/rusherhack/client/impl/C_B4FC8B;
      // 4b: ldc2_w -7584241398663969344
      // 4e: lload 1
      // 4f: pop2
      // 50: pop2
      // 51: invokevirtual org/rusherhack/client/impl/C_B4FC8B.getClickGuiHandler ()Lorg/rusherhack/client/api/ui/panel/PanelHandlerBase;
      // 54: dup
      // 55: astore 0
      // 56: aload 3
      // 57: ifnonnull 81
      // 5a: instanceof org/rusherhack/client/impl/C_88FB25
      // 5d: ifeq 9b
      // 60: goto 70
      // 63: ldc2_w -7586441926026151455
      // 66: lload 1
      // 67: pop2
      // 68: pop2
      // 69: checkcast net/minecraft/class_151
      // 6c: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6f: athrow
      // 70: aload 0
      // 71: goto 81
      // 74: ldc2_w -7586441926026151455
      // 77: lload 1
      // 78: pop2
      // 79: pop2
      // 7a: checkcast net/minecraft/class_151
      // 7d: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 80: athrow
      // 81: checkcast org/rusherhack/client/impl/C_88FB25
      // 84: aload 4
      // 86: ldc2_w -7586998431173515994
      // 89: lload 1
      // 8a: pop2
      // 8b: pop2
      // 8c: getfield org/rusherhack/client/impl/C_DEDF8D.Ռ Lorg/rusherhack/client/impl/C_304BA0;
      // 8f: ldc2_w -7588167589995427368
      // 92: lload 1
      // 93: pop2
      // 94: pop2
      // 95: checkcast org/rusherhack/client/impl/C_304BA0
      // 98: invokevirtual org/rusherhack/client/impl/C_88FB25.У (Lorg/rusherhack/client/impl/C_304BA0;)V
      // 9b: return
   }

   @Override
   public boolean í() {
      long var1 = b ^ 129647902862420L;
      long var10001 = -4411174639495825084L;
      return this.ϓ();
   }

   private void ӟ(RenderContext param1, double param2, double param4, double param6, double param8) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_DEDF8D.b J
      // 003: ldc2_w 117682064910123
      // 006: lxor
      // 007: lstore 10
      // 009: aload 0
      // 00a: astore 13
      // 00c: ldc2_w 688407777747539512
      // 00f: lload 10
      // 011: invokedynamic Ô (JJ)[I bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016: aload 1
      // 017: ldc2_w 700386767352526134
      // 01a: lload 10
      // 01c: invokedynamic r (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: pop
      // 022: astore 12
      // 024: aload 13
      // 026: dup
      // 027: dup2
      // 028: ldc2_w 693573462254135428
      // 02b: lload 10
      // 02d: invokedynamic r (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer2D; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: astore 1
      // 033: ldc2_w 694636406392913347
      // 036: lload 10
      // 038: invokedynamic r (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: astore 0
      // 03e: dload 4
      // 040: aload 13
      // 042: dup_x2
      // 043: ldc2_w 698610109423647266
      // 046: lload 10
      // 048: invokedynamic y (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_304BA0; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: ldc2_w 698521179360188680
      // 050: lload 10
      // 052: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: ldc2_w 4.0
      // 05a: dadd
      // 05b: dadd
      // 05c: dstore 4
      // 05e: ldc2_w 694392577940990203
      // 061: lload 10
      // 063: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: dstore 14
      // 06a: ldc2_w 700092082507493930
      // 06d: lload 10
      // 06f: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: pop2
      // 075: dload 4
      // 077: dstore 4
      // 079: ldc2_w 693918064498780464
      // 07c: lload 10
      // 07e: invokedynamic y (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: ldc2_w 701709371432085573
      // 086: lload 10
      // 088: invokedynamic r (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: dup
      // 08e: astore 16
      // 090: ldc2_w 698220033105468458
      // 093: lload 10
      // 095: invokedynamic r (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: ifeq 2be
      // 09d: aload 16
      // 09f: ldc2_w 699930732065082403
      // 0a2: lload 10
      // 0a4: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: checkcast org/rusherhack/client/impl/C_7A6245
      // 0ac: astore 17
      // 0ae: dload 6
      // 0b0: aload 13
      // 0b2: ldc2_w 701946910842587022
      // 0b5: lload 10
      // 0b7: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: dcmpl
      // 0bd: aload 12
      // 0bf: ifnonnull 1b1
      // 0c2: iflt 1b0
      // 0c5: goto 0d3
      // 0c8: ldc2_w 699162324309714661
      // 0cb: lload 10
      // 0cd: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: athrow
      // 0d3: dload 6
      // 0d5: aload 13
      // 0d7: ldc2_w 701946910842587022
      // 0da: lload 10
      // 0dc: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: aload 13
      // 0e3: ldc2_w 698277420919685476
      // 0e6: lload 10
      // 0e8: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: dadd
      // 0ee: dcmpg
      // 0ef: aload 12
      // 0f1: ifnonnull 1b1
      // 0f4: goto 102
      // 0f7: ldc2_w 699162324309714661
      // 0fa: lload 10
      // 0fc: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: athrow
      // 102: ifgt 1b0
      // 105: goto 113
      // 108: ldc2_w 699162324309714661
      // 10b: lload 10
      // 10d: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: athrow
      // 113: dload 8
      // 115: aload 13
      // 117: ldc2_w 698953335915152272
      // 11a: lload 10
      // 11c: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: dload 4
      // 123: aload 13
      // 125: ldc2_w 700761396645501895
      // 128: lload 10
      // 12a: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: dmul
      // 130: dadd
      // 131: dcmpl
      // 132: aload 12
      // 134: ifnonnull 1b1
      // 137: goto 145
      // 13a: ldc2_w 699162324309714661
      // 13d: lload 10
      // 13f: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: athrow
      // 145: iflt 1b0
      // 148: goto 156
      // 14b: ldc2_w 699162324309714661
      // 14e: lload 10
      // 150: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: athrow
      // 156: dload 8
      // 158: dload 4
      // 15a: aload 0
      // 15b: ldc2_w 688612319387329822
      // 15e: lload 10
      // 160: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: dadd
      // 166: ldc2_w 2.0
      // 169: dadd
      // 16a: aload 13
      // 16c: ldc2_w 700761396645501895
      // 16f: lload 10
      // 171: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: dmul
      // 177: dcmpg
      // 178: aload 12
      // 17a: ifnonnull 1b1
      // 17d: goto 18b
      // 180: ldc2_w 699162324309714661
      // 183: lload 10
      // 185: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: athrow
      // 18b: ifge 1b0
      // 18e: goto 19c
      // 191: ldc2_w 699162324309714661
      // 194: lload 10
      // 196: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: athrow
      // 19c: bipush 5
      // 19d: bipush 2
      // 19e: ishr
      // 19f: dup
      // 1a0: dup
      // 1a1: pop2
      // 1a2: goto 1b4
      // 1a5: ldc2_w 699162324309714661
      // 1a8: lload 10
      // 1aa: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: athrow
      // 1b0: bipush 0
      // 1b1: bipush 1
      // 1b2: dup
      // 1b3: pop2
      // 1b4: istore 18
      // 1b6: iload 18
      // 1b8: ifeq 280
      // 1bb: aload 13
      // 1bd: dup
      // 1be: dup_x1
      // 1bf: aload 17
      // 1c1: ldc2_w 699046362370754164
      // 1c4: lload 10
      // 1c6: invokedynamic X (Ljava/lang/Object;Lorg/rusherhack/client/impl/C_7A6245;JJ)V bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cb: ldc2_w 700915208656650297
      // 1ce: lload 10
      // 1d0: invokedynamic r (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d5: astore 18
      // 1d7: ldc2_w 688138877469855398
      // 1da: lload 10
      // 1dc: invokedynamic r (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: ifeq 23e
      // 1e4: aload 0
      // 1e5: aload 1
      // 1e6: dload 2
      // 1e7: dconst_1
      // 1e8: dadd
      // 1e9: dload 4
      // 1eb: dload 14
      // 1ed: ldc2_w 2.0
      // 1f0: dsub
      // 1f1: aload 0
      // 1f2: ldc2_w 688612319387329822
      // 1f5: lload 10
      // 1f7: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: ldc2_w 2.0
      // 1ff: dadd
      // 200: aload 13
      // 202: ldc2_w 694101929608060483
      // 205: lload 10
      // 207: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: ldc2_w 2.0
      // 20f: ddiv
      // 210: aload 18
      // 212: ldc2_w 702256630051629623
      // 215: lload 10
      // 217: invokedynamic r (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21c: ldc2_w 698999004483330589
      // 21f: lload 10
      // 221: invokedynamic r (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: ldc2_w 688129226688341550
      // 229: lload 10
      // 22b: invokedynamic r (Ljava/lang/Object;DDDDDIJJ)V bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: goto 281
      // 233: ldc2_w 699162324309714661
      // 236: lload 10
      // 238: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d: athrow
      // 23e: aload 1
      // 23f: dload 2
      // 240: dconst_1
      // 241: dadd
      // 242: dload 4
      // 244: dload 14
      // 246: ldc2_w 2.0
      // 249: dsub
      // 24a: aload 0
      // 24b: ldc2_w 688612319387329822
      // 24e: lload 10
      // 250: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 255: ldc2_w 2.0
      // 258: dadd
      // 259: fconst_1
      // 25a: aload 18
      // 25c: ldc2_w 702256630051629623
      // 25f: lload 10
      // 261: invokedynamic r (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 266: ldc2_w 698999004483330589
      // 269: lload 10
      // 26b: invokedynamic r (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 270: bipush 3
      // 271: bipush 2
      // 272: ishr
      // 273: bipush 1
      // 274: dup
      // 275: pop2
      // 276: ldc2_w 700829966575853564
      // 279: lload 10
      // 27b: invokedynamic r (Ljava/lang/Object;DDDDFIIJJ)V bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 280: aload 0
      // 281: aload 17
      // 283: ldc2_w 699872462833978282
      // 286: lload 10
      // 288: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28d: dload 2
      // 28e: ldc2_w 3.0
      // 291: dadd
      // 292: dload 4
      // 294: dconst_1
      // 295: dadd
      // 296: bipush -1
      // 297: bipush 1
      // 298: dup
      // 299: pop2
      // 29a: ldc2_w 701883846123151478
      // 29d: lload 10
      // 29f: invokedynamic r (Ljava/lang/Object;Ljava/lang/Object;DDIJJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a4: dload 4
      // 2a6: aload 0
      // 2a7: ldc2_w 688612319387329822
      // 2aa: lload 10
      // 2ac: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b1: ldc2_w 2.0
      // 2b4: dadd
      // 2b5: dadd
      // 2b6: dstore 4
      // 2b8: pop2
      // 2b9: aload 16
      // 2bb: goto 090
      // 2be: return
   }

   @Override
   public boolean ұ() {
      int var10002 = 2 ^ 3;
      return (boolean)(2 ^ 3);
   }

   @Override
   public void render(RenderContext var1, double var2, double var4) {
      super.render(var1, var2, var4);
   }

   @Override
   public boolean charTyped(char param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_DEDF8D.b J
      // 03: ldc2_w 99015025946097
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 240808661836635362
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_DEDF8D.ĵ ()[I
      // 11: astore 4
      // 13: aload 0
      // 14: iload 1
      // 15: istore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w 246981024119224545
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: invokevirtual org/rusherhack/client/impl/C_304BA0.ϓ ()Z
      // 21: aload 4
      // 23: ifnonnull 66
      // 26: ifeq 62
      // 29: goto 39
      // 2c: ldc2_w 245971092241329215
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: checkcast net/minecraft/class_151
      // 35: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38: athrow
      // 39: bipush 3
      // 3a: bipush 5
      // 3b: iand
      // 3c: aload 1
      // 3d: ldc2_w 250841982721817470
      // 40: lload 2
      // 41: pop2
      // 42: pop2
      // 43: getfield org/rusherhack/client/impl/C_DEDF8D.Ϣ Lorg/rusherhack/client/api/utils/objects/TextField;
      // 46: iload 0
      // 47: ldc2_w 245723882561240319
      // 4a: lload 2
      // 4b: pop2
      // 4c: pop2
      // 4d: invokevirtual org/rusherhack/client/api/utils/objects/TextField.charTyped (C)Z
      // 50: pop
      // 51: bipush 1
      // 52: dup
      // 53: pop2
      // 54: ireturn
      // 55: ldc2_w 245971092241329215
      // 58: lload 2
      // 59: pop2
      // 5a: pop2
      // 5b: checkcast net/minecraft/class_151
      // 5e: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 61: athrow
      // 62: bipush 0
      // 63: bipush 1
      // 64: dup
      // 65: pop2
      // 66: ireturn
   }

   @Override
   public void Ԙ(RenderContext param1, double param2, double param4, double param6, double param8) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_DEDF8D.b J
      // 003: ldc2_w 90165346503226
      // 006: lxor
      // 007: lstore 10
      // 009: aload 0
      // 00a: astore 14
      // 00c: ldc2_w -1973546134360163543
      // 00f: lload 10
      // 011: invokedynamic Ô (JJ)[I bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016: aload 1
      // 017: ldc2_w -1969903675070375897
      // 01a: lload 10
      // 01c: invokedynamic r (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: pop
      // 022: astore 12
      // 024: ldc2_w -1972793051343040880
      // 027: lload 10
      // 029: invokedynamic g (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: ldc2_w -1969395902993886581
      // 031: lload 10
      // 033: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: pop
      // 039: aload 14
      // 03b: dup
      // 03c: dup2
      // 03d: dup2
      // 03e: ldc2_w -1967747147397577323
      // 041: lload 10
      // 043: invokedynamic r (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer2D; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: astore 13
      // 04a: ldc2_w -1967262528920252206
      // 04d: lload 10
      // 04f: invokedynamic r (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: astore 0
      // 055: ldc2_w -1969445581713969880
      // 058: lload 10
      // 05a: invokedynamic r (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: astore 15
      // 061: aconst_null
      // 062: ldc2_w -1971807044105360539
      // 065: lload 10
      // 067: invokedynamic X (Ljava/lang/Object;Lorg/rusherhack/client/impl/C_7A6245;JJ)V bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: bipush 3
      // 06d: bipush 2
      // 06e: ishr
      // 06f: bipush 1
      // 070: dup
      // 071: pop2
      // 072: ldc2_w -1967554367112803424
      // 075: lload 10
      // 077: invokedynamic X (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: dload 2
      // 07d: ldc2_w 4.0
      // 080: dadd
      // 081: dstore 16
      // 083: dload 4
      // 085: ldc2_w 3.0
      // 088: dadd
      // 089: dstore 18
      // 08b: dload 16
      // 08d: dconst_1
      // 08e: dsub
      // 08f: dstore 20
      // 091: ldc2_w -1970751575615693014
      // 094: lload 10
      // 096: invokedynamic r (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: aload 12
      // 09d: ifnonnull 0f2
      // 0a0: ifeq 25b
      // 0a3: goto 0b1
      // 0a6: ldc2_w -1971779030221927436
      // 0a9: lload 10
      // 0ab: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: aload 14
      // 0b3: aload 12
      // 0b5: ifnonnull 0f7
      // 0b8: goto 0c6
      // 0bb: ldc2_w -1971779030221927436
      // 0be: lload 10
      // 0c0: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: athrow
      // 0c6: ldc2_w -1968034035890217803
      // 0c9: lload 10
      // 0cb: invokedynamic y (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/utils/objects/TextField; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: ldc2_w -1968842853689430576
      // 0d3: lload 10
      // 0d5: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: ldc2_w -1970196714266461567
      // 0dd: lload 10
      // 0df: invokedynamic r (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: goto 0f2
      // 0e7: ldc2_w -1971779030221927436
      // 0ea: lload 10
      // 0ec: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: athrow
      // 0f2: ifne 25b
      // 0f5: aload 14
      // 0f7: dup
      // 0f8: dup_x1
      // 0f9: ldc2_w -1968034035890217803
      // 0fc: lload 10
      // 0fe: invokedynamic y (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/utils/objects/TextField; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: ldc2_w -1969176748415667694
      // 106: lload 10
      // 108: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: bipush 3
      // 10e: bipush 4
      // 10f: iand
      // 110: bipush 1
      // 111: dup
      // 112: pop2
      // 113: aload 14
      // 115: ldc2_w -1968034035890217803
      // 118: lload 10
      // 11a: invokedynamic y (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/utils/objects/TextField; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: ldc2_w -1971311591711294501
      // 122: lload 10
      // 124: invokedynamic r (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: ldc2_w -1967450117876354212
      // 12c: lload 10
      // 12e: invokedynamic r (Ljava/lang/Object;IIJJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: astore 22
      // 135: ldc2_w -1968034035890217803
      // 138: lload 10
      // 13a: invokedynamic y (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/utils/objects/TextField; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: ldc2_w -1969176748415667694
      // 142: lload 10
      // 144: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: aload 14
      // 14b: ldc2_w -1968034035890217803
      // 14e: lload 10
      // 150: invokedynamic y (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/utils/objects/TextField; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: ldc2_w -1971311591711294501
      // 158: lload 10
      // 15a: invokedynamic r (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: aload 14
      // 161: dup_x2
      // 162: ldc2_w -1968034035890217803
      // 165: lload 10
      // 167: invokedynamic y (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/utils/objects/TextField; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: ldc2_w -1967178271230699799
      // 16f: lload 10
      // 171: invokedynamic r (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: ldc2_w -1967450117876354212
      // 179: lload 10
      // 17b: invokedynamic r (Ljava/lang/Object;IIJJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: astore 23
      // 182: ldc2_w -1968034035890217803
      // 185: lload 10
      // 187: invokedynamic y (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/utils/objects/TextField; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: ldc2_w -1969176748415667694
      // 18f: lload 10
      // 191: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: aload 14
      // 198: ldc2_w -1968034035890217803
      // 19b: lload 10
      // 19d: invokedynamic y (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/utils/objects/TextField; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a2: ldc2_w -1967178271230699799
      // 1a5: lload 10
      // 1a7: invokedynamic r (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: ldc2_w -1968263301868374752
      // 1af: lload 10
      // 1b1: invokedynamic r (Ljava/lang/Object;IJJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: astore 24
      // 1b8: dload 16
      // 1ba: aload 0
      // 1bb: aload 22
      // 1bd: ldc2_w -1967919564302080039
      // 1c0: lload 10
      // 1c2: invokedynamic r (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c7: dadd
      // 1c8: dstore 25
      // 1ca: dload 18
      // 1cc: dstore 27
      // 1ce: aload 24
      // 1d0: aload 0
      // 1d1: dup_x1
      // 1d2: aload 23
      // 1d4: aload 22
      // 1d6: aload 13
      // 1d8: aload 0
      // 1d9: dup_x2
      // 1da: aload 0
      // 1db: aload 23
      // 1dd: ldc2_w -1967919564302080039
      // 1e0: lload 10
      // 1e2: invokedynamic r (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: dstore 29
      // 1e9: ldc2_w -1972778641149016049
      // 1ec: lload 10
      // 1ee: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: dstore 31
      // 1f5: dload 25
      // 1f7: dload 27
      // 1f9: dload 29
      // 1fb: dload 31
      // 1fd: bipush -1
      // 1fe: bipush 1
      // 1ff: dup
      // 200: pop2
      // 201: ldc2_w -1968577224875298367
      // 204: lload 10
      // 206: invokedynamic r (Ljava/lang/Object;DDDDIJJ)V bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: dload 16
      // 20d: dload 18
      // 20f: bipush -1
      // 210: bipush 1
      // 211: dup
      // 212: pop2
      // 213: bipush 2
      // 214: bipush 5
      // 215: iand
      // 216: bipush 1
      // 217: dup
      // 218: pop2
      // 219: ldc2_w -1969681904917505146
      // 21c: lload 10
      // 21e: invokedynamic r (Ljava/lang/Object;Ljava/lang/Object;DDIZJJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: dup2
      // 224: dstore 16
      // 226: dload 18
      // 228: bipush 5
      // 229: bipush 3
      // 22a: ishr
      // 22b: bipush 1
      // 22c: dup
      // 22d: pop2
      // 22e: bipush 3
      // 22f: bipush 3
      // 230: ixor
      // 231: bipush 1
      // 232: dup
      // 233: pop2
      // 234: ldc2_w -1969681904917505146
      // 237: lload 10
      // 239: invokedynamic r (Ljava/lang/Object;Ljava/lang/Object;DDIZJJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23e: dup2
      // 23f: dstore 16
      // 241: dload 18
      // 243: bipush -1
      // 244: bipush 1
      // 245: dup
      // 246: pop2
      // 247: bipush 3
      // 248: bipush 2
      // 249: ishr
      // 24a: bipush 1
      // 24b: dup
      // 24c: pop2
      // 24d: ldc2_w -1969681904917505146
      // 250: lload 10
      // 252: invokedynamic r (Ljava/lang/Object;Ljava/lang/Object;DDIZJJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 257: pop2
      // 258: goto 287
      // 25b: aload 0
      // 25c: aload 14
      // 25e: ldc2_w -1968034035890217803
      // 261: lload 10
      // 263: invokedynamic y (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/utils/objects/TextField; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 268: ldc2_w -1969176748415667694
      // 26b: lload 10
      // 26d: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 272: dload 16
      // 274: dload 18
      // 276: bipush -1
      // 277: bipush 1
      // 278: dup
      // 279: pop2
      // 27a: ldc2_w -1969006913020588697
      // 27d: lload 10
      // 27f: invokedynamic r (Ljava/lang/Object;Ljava/lang/Object;DDIJJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 284: pop2
      // 285: aload 14
      // 287: ldc2_w -1970751575615693014
      // 28a: lload 10
      // 28c: invokedynamic r (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 291: aload 12
      // 293: ifnonnull 384
      // 296: ifeq 365
      // 299: goto 2a7
      // 29c: ldc2_w -1971779030221927436
      // 29f: lload 10
      // 2a1: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a6: athrow
      // 2a7: aload 14
      // 2a9: ldc2_w -1973487803146826011
      // 2ac: lload 10
      // 2ae: invokedynamic y (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b3: sipush 30565
      // 2b6: ldc2_w 4092243556423981078
      // 2b9: lload 10
      // 2bb: lxor
      // 2bc: invokedynamic k (IJ)I bsm=org/rusherhack/client/impl/C_DEDF8D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c1: bipush 1
      // 2c2: dup
      // 2c3: pop2
      // 2c4: idiv
      // 2c5: bipush 2
      // 2c6: bipush 1
      // 2c7: dup
      // 2c8: pop2
      // 2c9: irem
      // 2ca: aload 12
      // 2cc: ifnonnull 384
      // 2cf: goto 2dd
      // 2d2: ldc2_w -1971779030221927436
      // 2d5: lload 10
      // 2d7: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dc: athrow
      // 2dd: ifne 365
      // 2e0: goto 2ee
      // 2e3: ldc2_w -1971779030221927436
      // 2e6: lload 10
      // 2e8: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ed: athrow
      // 2ee: dload 20
      // 2f0: aload 0
      // 2f1: aload 14
      // 2f3: ldc2_w -1968034035890217803
      // 2f6: lload 10
      // 2f8: invokedynamic y (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/utils/objects/TextField; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fd: ldc2_w -1969176748415667694
      // 300: lload 10
      // 302: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 307: bipush 3
      // 308: bipush 4
      // 309: iand
      // 30a: bipush 1
      // 30b: dup
      // 30c: pop2
      // 30d: aload 14
      // 30f: ldc2_w -1968034035890217803
      // 312: lload 10
      // 314: invokedynamic y (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/utils/objects/TextField; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 319: ldc2_w -1971238231348140840
      // 31c: lload 10
      // 31e: invokedynamic r (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 323: ldc2_w -1967450117876354212
      // 326: lload 10
      // 328: invokedynamic r (Ljava/lang/Object;IIJJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32d: ldc2_w -1967919564302080039
      // 330: lload 10
      // 332: invokedynamic r (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 337: dadd
      // 338: dstore 20
      // 33a: dload 18
      // 33c: dstore 22
      // 33e: dconst_1
      // 33f: dstore 24
      // 341: aload 13
      // 343: aload 0
      // 344: ldc2_w -1972778641149016049
      // 347: lload 10
      // 349: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34e: dstore 26
      // 350: dload 20
      // 352: dload 22
      // 354: dconst_1
      // 355: dload 26
      // 357: bipush -1
      // 358: bipush 1
      // 359: dup
      // 35a: pop2
      // 35b: ldc2_w -1968577224875298367
      // 35e: lload 10
      // 360: invokedynamic r (Ljava/lang/Object;DDDDIJJ)V bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 365: aload 14
      // 367: aload 12
      // 369: ifnonnull 46b
      // 36c: ldc2_w -1970751575615693014
      // 36f: lload 10
      // 371: invokedynamic r (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 376: goto 384
      // 379: ldc2_w -1971779030221927436
      // 37c: lload 10
      // 37e: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 383: athrow
      // 384: ifeq 469
      // 387: aload 14
      // 389: aload 12
      // 38b: ifnonnull 46b
      // 38e: goto 39c
      // 391: ldc2_w -1971779030221927436
      // 394: lload 10
      // 396: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39b: athrow
      // 39c: ldc2_w -1968034035890217803
      // 39f: lload 10
      // 3a1: invokedynamic y (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/utils/objects/TextField; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a6: ldc2_w -1969176748415667694
      // 3a9: lload 10
      // 3ab: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b0: ldc2_w -1971121477437365070
      // 3b3: lload 10
      // 3b5: invokedynamic r (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ba: ifne 469
      // 3bd: goto 3cb
      // 3c0: ldc2_w -1971779030221927436
      // 3c3: lload 10
      // 3c5: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ca: athrow
      // 3cb: aload 14
      // 3cd: aload 12
      // 3cf: ifnonnull 46b
      // 3d2: goto 3e0
      // 3d5: ldc2_w -1971779030221927436
      // 3d8: lload 10
      // 3da: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3df: athrow
      // 3e0: ldc2_w -1967945720817073119
      // 3e3: lload 10
      // 3e5: invokedynamic y (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ea: ldc2_w -1970668384741119793
      // 3ed: lload 10
      // 3ef: invokedynamic r (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f4: ifne 469
      // 3f7: goto 405
      // 3fa: ldc2_w -1971779030221927436
      // 3fd: lload 10
      // 3ff: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 404: athrow
      // 405: aload 14
      // 407: aload 1
      // 408: aload 13
      // 40a: dload 2
      // 40b: dload 4
      // 40d: aload 0
      // 40e: ldc2_w -1972778641149016049
      // 411: lload 10
      // 413: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 418: dadd
      // 419: ldc2_w 5.0
      // 41c: dadd
      // 41d: aload 14
      // 41f: ldc2_w -1967013827861494294
      // 422: lload 10
      // 424: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 429: dconst_1
      // 42a: aload 15
      // 42c: ldc2_w -1968121786856110298
      // 42f: lload 10
      // 431: invokedynamic r (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 436: ldc2_w -1971891767271010548
      // 439: lload 10
      // 43b: invokedynamic r (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 440: ldc2_w -1968577224875298367
      // 443: lload 10
      // 445: invokedynamic r (Ljava/lang/Object;DDDDIJJ)V bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44a: dload 2
      // 44b: dload 4
      // 44d: dload 6
      // 44f: dload 8
      // 451: ldc2_w -1968489502253617082
      // 454: lload 10
      // 456: invokedynamic r (Ljava/lang/Object;Ljava/lang/Object;DDDDJJ)V bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45b: goto 469
      // 45e: ldc2_w -1971779030221927436
      // 461: lload 10
      // 463: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 468: athrow
      // 469: aload 14
      // 46b: ldc2_w -1967022301650710914
      // 46e: lload 10
      // 470: invokedynamic y (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/graphic/IGraphic; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 475: ifnull 61b
      // 478: dload 2
      // 479: aload 14
      // 47b: ldc2_w -1967013827861494294
      // 47e: lload 10
      // 480: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 485: dadd
      // 486: ldc2_w 11.0
      // 489: dsub
      // 48a: dstore 22
      // 48c: dload 4
      // 48e: ldc2_w 4.0
      // 491: dadd
      // 492: dstore 24
      // 494: ldc2_w 7.0
      // 497: dstore 26
      // 499: ldc2_w 7.0
      // 49c: pop2
      // 49d: dload 6
      // 49f: aload 14
      // 4a1: ldc2_w -1968941678405653857
      // 4a4: lload 10
      // 4a6: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ab: aload 14
      // 4ad: ldc2_w -1972015216375370635
      // 4b0: lload 10
      // 4b2: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b7: dadd
      // 4b8: ldc2_w 12.0
      // 4bb: aload 14
      // 4bd: ldc2_w -1970144784504621354
      // 4c0: lload 10
      // 4c2: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c7: dmul
      // 4c8: dsub
      // 4c9: dcmpl
      // 4ca: aload 12
      // 4cc: ifnonnull 51b
      // 4cf: iflt 5fb
      // 4d2: goto 4e0
      // 4d5: ldc2_w -1971779030221927436
      // 4d8: lload 10
      // 4da: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4df: athrow
      // 4e0: dload 6
      // 4e2: aload 14
      // 4e4: ldc2_w -1968941678405653857
      // 4e7: lload 10
      // 4e9: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ee: aload 14
      // 4f0: ldc2_w -1972015216375370635
      // 4f3: lload 10
      // 4f5: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fa: dadd
      // 4fb: ldc2_w 3.0
      // 4fe: aload 14
      // 500: ldc2_w -1970144784504621354
      // 503: lload 10
      // 505: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50a: dmul
      // 50b: dsub
      // 50c: dcmpg
      // 50d: goto 51b
      // 510: ldc2_w -1971779030221927436
      // 513: lload 10
      // 515: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51a: athrow
      // 51b: aload 12
      // 51d: ifnonnull 55f
      // 520: ifgt 5fb
      // 523: goto 531
      // 526: ldc2_w -1971779030221927436
      // 529: lload 10
      // 52b: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 530: athrow
      // 531: dload 8
      // 533: aload 14
      // 535: ldc2_w -1971987995798802815
      // 538: lload 10
      // 53a: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53f: ldc2_w 3.0
      // 542: aload 14
      // 544: ldc2_w -1970144784504621354
      // 547: lload 10
      // 549: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54e: dmul
      // 54f: dadd
      // 550: dcmpl
      // 551: goto 55f
      // 554: ldc2_w -1971779030221927436
      // 557: lload 10
      // 559: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55e: athrow
      // 55f: aload 12
      // 561: ifnonnull 5a3
      // 564: iflt 5fb
      // 567: goto 575
      // 56a: ldc2_w -1971779030221927436
      // 56d: lload 10
      // 56f: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 574: athrow
      // 575: dload 8
      // 577: aload 14
      // 579: ldc2_w -1971987995798802815
      // 57c: lload 10
      // 57e: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 583: ldc2_w 12.0
      // 586: aload 14
      // 588: ldc2_w -1970144784504621354
      // 58b: lload 10
      // 58d: invokedynamic r (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 592: dmul
      // 593: dadd
      // 594: dcmpg
      // 595: goto 5a3
      // 598: ldc2_w -1971779030221927436
      // 59b: lload 10
      // 59d: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a2: athrow
      // 5a3: ifgt 5fb
      // 5a6: aload 13
      // 5a8: dload 22
      // 5aa: aload 14
      // 5ac: bipush 3
      // 5ad: bipush 5
      // 5ae: iand
      // 5af: dup
      // 5b0: dup
      // 5b1: pop2
      // 5b2: ldc2_w -1967554367112803424
      // 5b5: lload 10
      // 5b7: invokedynamic X (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5bc: ldc2_w 2.0
      // 5bf: dsub
      // 5c0: dload 24
      // 5c2: ldc2_w 2.0
      // 5c5: dsub
      // 5c6: ldc2_w 11.0
      // 5c9: dup2
      // 5ca: ldc2_w 2.0
      // 5cd: aload 15
      // 5cf: ldc2_w -1968121786856110298
      // 5d2: lload 10
      // 5d4: invokedynamic r (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d9: ldc2_w -1971891767271010548
      // 5dc: lload 10
      // 5de: invokedynamic r (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e3: ldc2_w -1973279342954984641
      // 5e6: lload 10
      // 5e8: invokedynamic r (Ljava/lang/Object;DDDDDIJJ)V bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ed: goto 5fb
      // 5f0: ldc2_w -1971779030221927436
      // 5f3: lload 10
      // 5f5: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fa: athrow
      // 5fb: aload 13
      // 5fd: aload 14
      // 5ff: ldc2_w -1967022301650710914
      // 602: lload 10
      // 604: invokedynamic y (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/graphic/IGraphic; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 609: dload 22
      // 60b: dload 24
      // 60d: ldc2_w 7.0
      // 610: dup2
      // 611: ldc2_w -1970943311623026137
      // 614: lload 10
      // 616: invokedynamic r (Ljava/lang/Object;Ljava/lang/Object;DDDDJJ)V bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61b: aload 12
      // 61d: ifnull 655
      // 620: ldc2_w -1968511843836027663
      // 623: lload 10
      // 625: invokedynamic Ô (JJ)Z bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62a: ifeq 64a
      // 62d: goto 63b
      // 630: ldc2_w -1971779030221927436
      // 633: lload 10
      // 635: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63a: athrow
      // 63b: bipush 0
      // 63c: goto 64b
      // 63f: ldc2_w -1971779030221927436
      // 642: lload 10
      // 644: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 649: athrow
      // 64a: bipush 1
      // 64b: ldc2_w -1969097317371940248
      // 64e: lload 10
      // 650: invokedynamic Ô (ZJJ)V bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 655: return
   }

   static {
      long var14 = b ^ 8134572872706L;
      b();
      long var10000 = 8837429556902978833L;
      if (ĵ() != null) {
         c<"Ô">(new int[5], 8829939598377209895L, var14);
      }

      Cipher var11;
      Cipher var17 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var14 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var14 << var12 * 8 >>> 56));
      }

      var17.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var13 = var11.doFinal("Øäm\u0090\u009b\u0093\u0015jØ\u008e\u0018¢£7\")Ôx)¨Ú\u0010¾,®ý5-\u0088\u0019D\u0080".getBytes("ISO-8859-1"));
      String var23 = a(var13).intern();
      int var10001 = -1;
      c = var23;
      g = new HashMap(13);
      Cipher var0;
      Cipher var18 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)((int)(var14 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var14 << var1 * 8 >>> 56));
      }

      var18.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[8];
      int var3 = 0;
      String var4 = "¦Ý®^ZNa\rh³\u0017Åö/'\nÏÿ\u001a®l\u0002\u008a\u0005GOòz\u008e¶\u0006\u000b\u009clºØ\u0085µþqO\u0014'\u0002/ \u000b¡";
      int var5 = "¦Ý®^ZNa\rh³\u0017Åö/'\nÏÿ\u001a®l\u0002\u008a\u0005GOòz\u008e¶\u0006\u000b\u009clºØ\u0085µþqO\u0014'\u0002/ \u000b¡".length();
      byte var2 = 0;

      label33:
      while (true) {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         long[] var19 = var6;
         var10001 = var3++;
         long var25 = ((long)var7[0] & 255L) << 56
            | ((long)var7[1] & 255L) << 48
            | ((long)var7[2] & 255L) << 40
            | ((long)var7[3] & 255L) << 32
            | ((long)var7[4] & 255L) << 24
            | ((long)var7[5] & 255L) << 16
            | ((long)var7[6] & 255L) << 8
            | (long)var7[7] & 255L;
         byte var28 = -1;

         while (true) {
            long var8 = var25;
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
            long var30 = ((long)var10[0] & 255L) << 56
               | ((long)var10[1] & 255L) << 48
               | ((long)var10[2] & 255L) << 40
               | ((long)var10[3] & 255L) << 32
               | ((long)var10[4] & 255L) << 24
               | ((long)var10[5] & 255L) << 16
               | ((long)var10[6] & 255L) << 8
               | (long)var10[7] & 255L;
            switch (var28) {
               case 0:
                  var19[var10001] = var30;
                  if (var2 >= var5) {
                     e = var6;
                     f = new Integer[8];
                     ʧ = new Color(0.0F, 0.0F, 0.0F, 0.65F);
                     return;
                  }
                  break;
               default:
                  var19[var10001] = var30;
                  if (var2 < var5) {
                     continue label33;
                  }

                  var4 = "\bs\u008aT·ú\u000fü\u0091fyÝ\u0015K8©";
                  var5 = "\bs\u008aT·ú\u000fü\u0091fyÝ\u0015K8©".length();
                  var2 = 0;
            }

            byte var22 = var2;
            var2 += 8;
            var7 = var4.substring(var22, var2).getBytes("ISO-8859-1");
            var19 = var6;
            var10001 = var3++;
            var25 = ((long)var7[0] & 255L) << 56
               | ((long)var7[1] & 255L) << 48
               | ((long)var7[2] & 255L) << 40
               | ((long)var7[3] & 255L) << 32
               | ((long)var7[4] & 255L) << 24
               | ((long)var7[5] & 255L) << 16
               | ((long)var7[6] & 255L) << 8
               | (long)var7[7] & 255L;
            var28 = 0;
         }
      }
   }

   @Override
   public double getScale() {
      long var1 = b ^ 51547862281355L;
      long var10000 = -4459409574425909589L;
      IThemeManager var3 = RusherHackAPI.getThemeManager();
      long var10001 = -4466505238272879935L;
      PanelHandlerBase var4 = var3.getClickGuiHandler();
      var10001 = -4458856602628814442L;
      return (double)var4.getScale();
   }

   @Override
   public double getHeight() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_DEDF8D.b J
      // 003: ldc2_w 77830534213586
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -4506806940005376319
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_DEDF8D.ĵ ()[I
      // 011: astore 3
      // 012: aload 0
      // 013: astore 6
      // 015: aload 6
      // 017: dup
      // 018: ldc2_w -4519120334174702885
      // 01b: lload 1
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/C_DEDF8D.Ռ Lorg/rusherhack/client/impl/C_304BA0;
      // 021: ldc2_w -4519212136770235919
      // 024: lload 1
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/client/api/ui/ElementBase.getHeight ()D
      // 02a: dstore 4
      // 02c: ldc2_w -4517551148973311294
      // 02f: lload 1
      // 030: pop2
      // 031: pop2
      // 032: invokevirtual org/rusherhack/client/impl/C_304BA0.ϓ ()Z
      // 035: aload 3
      // 036: ifnonnull 079
      // 039: ifeq 144
      // 03c: goto 04c
      // 03f: ldc2_w -4518586368877269476
      // 042: lload 1
      // 043: pop2
      // 044: pop2
      // 045: checkcast net/minecraft/class_151
      // 048: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04b: athrow
      // 04c: aload 6
      // 04e: ldc2_w -4514797394620466851
      // 051: lload 1
      // 052: pop2
      // 053: pop2
      // 054: getfield org/rusherhack/client/impl/C_DEDF8D.Ϣ Lorg/rusherhack/client/api/utils/objects/TextField;
      // 057: ldc2_w -4520487137483515910
      // 05a: lload 1
      // 05b: pop2
      // 05c: pop2
      // 05d: invokevirtual org/rusherhack/client/api/utils/objects/TextField.getDisplayText ()Ljava/lang/String;
      // 060: ldc2_w -4517884767448284838
      // 063: lload 1
      // 064: pop2
      // 065: pop2
      // 066: invokevirtual java/lang/String.isBlank ()Z
      // 069: goto 079
      // 06c: ldc2_w -4518586368877269476
      // 06f: lload 1
      // 070: pop2
      // 071: pop2
      // 072: checkcast net/minecraft/class_151
      // 075: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 078: athrow
      // 079: aload 3
      // 07a: ifnonnull 0ca
      // 07d: ifne 144
      // 080: goto 090
      // 083: ldc2_w -4518586368877269476
      // 086: lload 1
      // 087: pop2
      // 088: pop2
      // 089: checkcast net/minecraft/class_151
      // 08c: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08f: athrow
      // 090: aload 6
      // 092: ldc2_w -4514745363028385335
      // 095: lload 1
      // 096: pop2
      // 097: pop2
      // 098: getfield org/rusherhack/client/impl/C_DEDF8D.Ƙ Ljava/util/List;
      // 09b: aload 3
      // 09c: ifnonnull 0e0
      // 09f: goto 0af
      // 0a2: ldc2_w -4518586368877269476
      // 0a5: lload 1
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: checkcast net/minecraft/class_151
      // 0ab: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ae: athrow
      // 0af: ldc2_w -4517441088918483673
      // 0b2: lload 1
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: invokeinterface java/util/List.isEmpty ()Z 1
      // 0ba: goto 0ca
      // 0bd: ldc2_w -4518586368877269476
      // 0c0: lload 1
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: checkcast net/minecraft/class_151
      // 0c6: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c9: athrow
      // 0ca: ifne 144
      // 0cd: dload 4
      // 0cf: ldc2_w 6.0
      // 0d2: dadd
      // 0d3: dstore 4
      // 0d5: aload 6
      // 0d7: ldc2_w -4514745363028385335
      // 0da: lload 1
      // 0db: pop2
      // 0dc: pop2
      // 0dd: getfield org/rusherhack/client/impl/C_DEDF8D.Ƙ Ljava/util/List;
      // 0e0: ldc2_w -4519972205052731204
      // 0e3: lload 1
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0eb: dup
      // 0ec: astore 0
      // 0ed: ldc2_w -4518871134931462957
      // 0f0: lload 1
      // 0f1: pop2
      // 0f2: pop2
      // 0f3: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0f8: ifeq 144
      // 0fb: aload 0
      // 0fc: ldc2_w -4517239599727475494
      // 0ff: lload 1
      // 100: pop2
      // 101: pop2
      // 102: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 107: checkcast org/rusherhack/client/impl/C_7A6245
      // 10a: pop
      // 10b: dload 4
      // 10d: aload 6
      // 10f: ldc2_w -4514025268768230086
      // 112: lload 1
      // 113: pop2
      // 114: pop2
      // 115: invokeinterface org/rusherhack/client/api/render/IRenderable2D.getFontRenderer ()Lorg/rusherhack/client/api/render/font/IFontRenderer; 1
      // 11a: ldc2_w -4506031132273349145
      // 11d: lload 1
      // 11e: pop2
      // 11f: pop2
      // 120: invokeinterface org/rusherhack/client/api/render/font/IFontRenderer.getFontHeight ()D 1
      // 125: ldc2_w 2.0
      // 128: dadd
      // 129: dadd
      // 12a: aload 3
      // 12b: ifnonnull 146
      // 12e: goto 13e
      // 131: ldc2_w -4518586368877269476
      // 134: lload 1
      // 135: pop2
      // 136: pop2
      // 137: checkcast net/minecraft/class_151
      // 13a: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13d: athrow
      // 13e: dstore 4
      // 140: aload 0
      // 141: goto 0ed
      // 144: dload 4
      // 146: dreturn
   }

   @Override
   public int θ() {
      long var1 = b ^ 21859034502278L;
      long var10000 = 8797208427428437637L;
      long var10001 = 8799522410497102256L;
      return ʧ.getRGB();
   }

   @Override
   public Color þ() {
      long var1 = b ^ 75689980634212L;
      long var10000 = 5401110547856427045L;
      long var10001 = 5399733879299981937L;
      C_B4FC8B var3 = C_D4316F.π.Է();
      var10001 = 5400095060646275568L;
      ITheme var4 = var3.getClickGuiTheme();
      var10001 = 5403487469669111214L;
      return var4.getPrimaryColor();
   }

   @Override
   public double ǖ() {
      return 1.0;
   }

   @Override
   public boolean keyTyped(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_DEDF8D.b J
      // 003: ldc2_w 2409262466483
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w 3104631673943569568
      // 00c: lload 4
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/C_DEDF8D.ĵ ()[I
      // 013: astore 6
      // 015: aload 0
      // 016: iload 1
      // 017: istore 0
      // 018: astore 1
      // 019: iload 0
      // 01a: aload 6
      // 01c: ifnonnull 06f
      // 01f: sipush 13941
      // 022: ldc2_w 1555786165480707726
      // 025: lload 4
      // 027: lxor
      // 028: invokedynamic k (IJ)I bsm=org/rusherhack/client/impl/C_DEDF8D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: bipush 1
      // 02e: dup
      // 02f: pop2
      // 030: if_icmpne 064
      // 033: goto 044
      // 036: ldc2_w 3110726593287685245
      // 039: lload 4
      // 03b: pop2
      // 03c: pop2
      // 03d: checkcast net/minecraft/class_151
      // 040: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 043: athrow
      // 044: bipush 3
      // 045: bipush 5
      // 046: iand
      // 047: aload 1
      // 048: ldc2_w 3111098480913885002
      // 04b: lload 4
      // 04d: pop2
      // 04e: pop2
      // 04f: invokevirtual org/rusherhack/client/impl/C_DEDF8D.ї ()V
      // 052: bipush 1
      // 053: dup
      // 054: pop2
      // 055: ireturn
      // 056: ldc2_w 3110726593287685245
      // 059: lload 4
      // 05b: pop2
      // 05c: pop2
      // 05d: checkcast net/minecraft/class_151
      // 060: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 063: athrow
      // 064: aload 1
      // 065: ldc2_w 3111754055335694499
      // 068: lload 4
      // 06a: pop2
      // 06b: pop2
      // 06c: invokevirtual org/rusherhack/client/impl/C_304BA0.ϓ ()Z
      // 06f: aload 6
      // 071: ifnonnull 1b2
      // 074: ifeq 1ae
      // 077: goto 088
      // 07a: ldc2_w 3110726593287685245
      // 07d: lload 4
      // 07f: pop2
      // 080: pop2
      // 081: checkcast net/minecraft/class_151
      // 084: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 087: athrow
      // 088: iload 0
      // 089: aload 6
      // 08b: ifnonnull 128
      // 08e: goto 09f
      // 091: ldc2_w 3110726593287685245
      // 094: lload 4
      // 096: pop2
      // 097: pop2
      // 098: checkcast net/minecraft/class_151
      // 09b: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09e: athrow
      // 09f: sipush 4668
      // 0a2: ldc2_w 2474680153684406978
      // 0a5: lload 4
      // 0a7: lxor
      // 0a8: invokedynamic k (IJ)I bsm=org/rusherhack/client/impl/C_DEDF8D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: bipush 1
      // 0ae: dup
      // 0af: pop2
      // 0b0: if_icmpeq 100
      // 0b3: goto 0c4
      // 0b6: ldc2_w 3110726593287685245
      // 0b9: lload 4
      // 0bb: pop2
      // 0bc: pop2
      // 0bd: checkcast net/minecraft/class_151
      // 0c0: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c3: athrow
      // 0c4: iload 0
      // 0c5: sipush 28795
      // 0c8: ldc2_w 3269722570862071942
      // 0cb: lload 4
      // 0cd: lxor
      // 0ce: invokedynamic k (IJ)I bsm=org/rusherhack/client/impl/C_DEDF8D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: bipush 1
      // 0d4: dup
      // 0d5: pop2
      // 0d6: aload 6
      // 0d8: ifnonnull 1ab
      // 0db: goto 0ec
      // 0de: ldc2_w 3110726593287685245
      // 0e1: lload 4
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: checkcast net/minecraft/class_151
      // 0e8: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0eb: athrow
      // 0ec: if_icmpne 18e
      // 0ef: goto 100
      // 0f2: ldc2_w 3110726593287685245
      // 0f5: lload 4
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: checkcast net/minecraft/class_151
      // 0fc: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ff: athrow
      // 100: aload 1
      // 101: ldc2_w 3114560176489368488
      // 104: lload 4
      // 106: pop2
      // 107: pop2
      // 108: getfield org/rusherhack/client/impl/C_DEDF8D.Ƙ Ljava/util/List;
      // 10b: ldc2_w 3111872693715167046
      // 10e: lload 4
      // 110: pop2
      // 111: pop2
      // 112: invokeinterface java/util/List.isEmpty ()Z 1
      // 117: goto 128
      // 11a: ldc2_w 3110726593287685245
      // 11d: lload 4
      // 11f: pop2
      // 120: pop2
      // 121: checkcast net/minecraft/class_151
      // 124: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 127: athrow
      // 128: aload 6
      // 12a: ifnonnull 1ad
      // 12d: ifne 18e
      // 130: goto 141
      // 133: ldc2_w 3110726593287685245
      // 136: lload 4
      // 138: pop2
      // 139: pop2
      // 13a: checkcast net/minecraft/class_151
      // 13d: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 140: athrow
      // 141: aload 1
      // 142: ldc2_w 3114560176489368488
      // 145: lload 4
      // 147: pop2
      // 148: pop2
      // 149: getfield org/rusherhack/client/impl/C_DEDF8D.Ƙ Ljava/util/List;
      // 14c: bipush 3
      // 14d: bipush 4
      // 14e: iand
      // 14f: bipush 1
      // 150: dup
      // 151: pop2
      // 152: ldc2_w 3107622117723402139
      // 155: lload 4
      // 157: pop2
      // 158: pop2
      // 159: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 15e: checkcast org/rusherhack/client/impl/C_7A6245
      // 161: ldc2_w 3111577487368612634
      // 164: lload 4
      // 166: pop2
      // 167: pop2
      // 168: invokeinterface org/rusherhack/client/impl/C_7A6245.ʚ ()Ljava/lang/Runnable; 1
      // 16d: ldc2_w 3108532045014889941
      // 170: lload 4
      // 172: pop2
      // 173: pop2
      // 174: invokeinterface java/lang/Runnable.run ()V 1
      // 179: bipush 3
      // 17a: bipush 1
      // 17b: ishr
      // 17c: dup
      // 17d: dup
      // 17e: pop2
      // 17f: ireturn
      // 180: ldc2_w 3110726593287685245
      // 183: lload 4
      // 185: pop2
      // 186: pop2
      // 187: checkcast net/minecraft/class_151
      // 18a: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 18d: athrow
      // 18e: aload 1
      // 18f: ldc2_w 3114647374717932348
      // 192: lload 4
      // 194: pop2
      // 195: pop2
      // 196: getfield org/rusherhack/client/impl/C_DEDF8D.Ϣ Lorg/rusherhack/client/api/utils/objects/TextField;
      // 199: iload 0
      // 19a: iload 2
      // 19b: iload 3
      // 19c: ldc2_w 3104131722645209592
      // 19f: lload 4
      // 1a1: pop2
      // 1a2: pop2
      // 1a3: invokevirtual org/rusherhack/client/api/utils/objects/TextField.keyTyped (III)Z
      // 1a6: pop
      // 1a7: bipush 4
      // 1a8: bipush 5
      // 1a9: ixor
      // 1aa: dup
      // 1ab: dup
      // 1ac: pop2
      // 1ad: ireturn
      // 1ae: bipush 0
      // 1af: bipush 1
      // 1b0: dup
      // 1b1: pop2
      // 1b2: ldc2_w 3109490188100424568
      // 1b5: lload 4
      // 1b7: pop2
      // 1b8: pop2
      // 1b9: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 1bc: ifne 1dd
      // 1bf: bipush 2
      // 1c0: newarray 10
      // 1c2: ldc2_w 3115147463821197718
      // 1c5: lload 4
      // 1c7: invokedynamic Ô (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_DEDF8D.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: goto 1dd
      // 1cf: ldc2_w 3110726593287685245
      // 1d2: lload 4
      // 1d4: pop2
      // 1d5: pop2
      // 1d6: checkcast net/minecraft/class_151
      // 1d9: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1dc: athrow
      // 1dd: ireturn
   }

   @Override
   public boolean mouseClicked(double param1, double param3, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_DEDF8D.b J
      // 03: ldc2_w 105307390621670
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w -2792086664414837003
      // 0c: lload 6
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/impl/C_DEDF8D.ĵ ()[I
      // 13: astore 8
      // 15: aload 0
      // 16: iload 5
      // 18: istore 0
      // 19: astore 5
      // 1b: aload 5
      // 1d: aload 8
      // 1f: ifnonnull 7b
      // 22: ldc2_w -2774579971823003975
      // 25: lload 6
      // 27: pop2
      // 28: pop2
      // 29: getfield org/rusherhack/client/impl/C_DEDF8D.ί Lorg/rusherhack/client/impl/C_7A6245;
      // 2c: ifnull 79
      // 2f: goto 40
      // 32: ldc2_w -2774542083797420504
      // 35: lload 6
      // 37: pop2
      // 38: pop2
      // 39: checkcast net/minecraft/class_151
      // 3c: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3f: athrow
      // 40: bipush 5
      // 41: bipush 2
      // 42: ishr
      // 43: aload 5
      // 45: ldc2_w -2774579971823003975
      // 48: lload 6
      // 4a: pop2
      // 4b: pop2
      // 4c: getfield org/rusherhack/client/impl/C_DEDF8D.ί Lorg/rusherhack/client/impl/C_7A6245;
      // 4f: ldc2_w -2775388577657087665
      // 52: lload 6
      // 54: pop2
      // 55: pop2
      // 56: invokeinterface org/rusherhack/client/impl/C_7A6245.ʚ ()Ljava/lang/Runnable; 1
      // 5b: ldc2_w -2776780766281988224
      // 5e: lload 6
      // 60: pop2
      // 61: pop2
      // 62: invokeinterface java/lang/Runnable.run ()V 1
      // 67: bipush 1
      // 68: dup
      // 69: pop2
      // 6a: ireturn
      // 6b: ldc2_w -2774542083797420504
      // 6e: lload 6
      // 70: pop2
      // 71: pop2
      // 72: checkcast net/minecraft/class_151
      // 75: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 78: athrow
      // 79: aload 5
      // 7b: ldc2_w -2779325161137621380
      // 7e: lload 6
      // 80: pop2
      // 81: pop2
      // 82: getfield org/rusherhack/client/impl/C_DEDF8D.ɜ Z
      // 85: aload 8
      // 87: ifnonnull c7
      // 8a: ifeq bf
      // 8d: goto 9e
      // 90: ldc2_w -2774542083797420504
      // 93: lload 6
      // 95: pop2
      // 96: pop2
      // 97: checkcast net/minecraft/class_151
      // 9a: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9d: athrow
      // 9e: bipush 5
      // 9f: bipush 2
      // a0: ishr
      // a1: aload 5
      // a3: ldc2_w -2776035533421882081
      // a6: lload 6
      // a8: pop2
      // a9: pop2
      // aa: invokevirtual org/rusherhack/client/impl/C_DEDF8D.ї ()V
      // ad: bipush 1
      // ae: dup
      // af: pop2
      // b0: ireturn
      // b1: ldc2_w -2774542083797420504
      // b4: lload 6
      // b6: pop2
      // b7: pop2
      // b8: checkcast net/minecraft/class_151
      // bb: invokestatic org/rusherhack/client/impl/C_DEDF8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // be: athrow
      // bf: aload 5
      // c1: dload 1
      // c2: dload 3
      // c3: iload 0
      // c4: invokespecial org/rusherhack/client/impl/C_304BA0.mouseClicked (DDI)Z
      // c7: ireturn
   }

   @Override
   public void tick() {
      long var1 = b ^ 7155035991648L;
      long var10002 = 55898948435307199L;
      int var10004 = 3 >> 1;
      int var10001 = this.Ƚ + (3 >> 1);
      var10002 = 55898948435307199L;
      this.Ƚ = var10001;
   }

   @Override
   public double getWidth() {
      long var1 = b ^ 97337531996728L;
      long var10001 = 8404497221379753777L;
      var10001 = 8405815146110279741L;
      return this.Ռ.getWidth();
   }

   public static void ӌ(int[] var0) {
      У = var0;
   }

   public static int[] ĵ() {
      return У;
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 19403;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_DEDF8D", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         f[var3] = var15;
      }

      return f[var3];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_DEDF8D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (n[var4] != null) {
         return var4;
      } else {
         Object var5 = m[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 48;
               case 1 -> 62;
               case 2 -> 44;
               case 3 -> 19;
               case 4 -> 49;
               case 5 -> 39;
               case 6 -> 27;
               case 7 -> 13;
               case 8 -> 57;
               case 9 -> 10;
               case 10 -> 8;
               case 11 -> 28;
               case 12 -> 37;
               case 13 -> 43;
               case 14 -> 17;
               case 15 -> 23;
               case 16 -> 34;
               case 17 -> 1;
               case 18 -> 47;
               case 19 -> 16;
               case 20 -> 38;
               case 21 -> 29;
               case 22 -> 31;
               case 23 -> 4;
               case 24 -> 53;
               case 25 -> 63;
               case 26 -> 0;
               case 27 -> 45;
               case 28 -> 40;
               case 29 -> 14;
               case 30 -> 46;
               case 31 -> 15;
               case 32 -> 24;
               case 33 -> 35;
               case 34 -> 5;
               case 35 -> 2;
               case 36 -> 58;
               case 37 -> 3;
               case 38 -> 20;
               case 39 -> 55;
               case 40 -> 32;
               case 41 -> 11;
               case 42 -> 61;
               case 43 -> 33;
               case 44 -> 54;
               case 45 -> 26;
               case 46 -> 22;
               case 47 -> 59;
               case 48 -> 6;
               case 49 -> 50;
               case 50 -> 7;
               case 51 -> 52;
               case 52 -> 42;
               case 53 -> 18;
               case 54 -> 25;
               case 55 -> 51;
               case 56 -> 56;
               case 57 -> 21;
               case 58 -> 41;
               case 59 -> 12;
               case 60 -> 36;
               case 61 -> 9;
               case 62 -> 30;
               default -> 60;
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

            n[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      m[0] = "\u0011@\\\u001a)\u001e\rZ^F3\n\u001dY\u0015W7\u0002\u001b\\O\u001a:\u001b\u0017\u001cN]u.\u0012WVQ5\u001f<SHQ";
      m[1] = double.class;
      n[1] = "java/lang/Double";
      m[2] = "\u001a}=b4O\u0006g?>.[\u0016dt/*S\u0010a.b/W\u0005ctƢ";
      m[3] = "i\u001a:*:)u\u00008v =e\u0003sg$5c\u0006)*!1v\u0004sӶ";
      m[4] = "`_#\u0004/\"|E!X56lFjI1>jC0\u0004Ђ";
      m[5] = "z<W5n\u001ff&Uit\u000bv%\u001exp\u0003p D5u\u0007e\"\u001eһ";
      m[6] = "y\"BF\u00069e8@\u001a\u001c-u;\u000b\u000b\u0018%s>QF\u0015<\u007f~P\u0001Z8~5H\rZ\u0005B8@\u0005\u0011";
      m[7] = ")6s\u0002D\u00154#+ \u0005\u0018,%";
      m[8] = "}\u000f TgXa\u0015\"\b}Lq\u0016i\u0019yDw\u00133Tt]{S2\u000e|AaS(\u0018\u007fHq\t4TAHj\t\u0001\u0013pAv";
      m[9] = int.class;
      n[9] = "java/lang/Integer";
      m[10] = ";=\u001a_\u001dR''\u0018\u0003\u0007F7$S\u0012\u0003N1!\t_\u000eW=a\u000f\u0014\u0001C1=S8=B:+\u0018\u0003\u000eE8*O5";
      m[11] = "l,(gs\u001ap6*;i\u000e`5a*m\u0006f0;g`\u001fjp=,o\u000bf,a\u0000S\nm:*;d\u001d1\u001a";
      m[12] = boolean.class;
      n[12] = "java/lang/Boolean";
      m[13] = "qS\u0011\r\u0002\u0018o[\u000bB`\u0004hF";
      m[14] = "'\u001f]Z@j;\u0005_\u0006Z~+\u0006\u0014\u0017^v-\u0003NZSo!CH\u0011\\{-\u001f\u0014\u0012]q<Cs2]q<?_\u001aVz:\bH";
      m[15] = "`KF_b5kDW\u0010\u001f-xC^Y";
      m[16] = "sQ]\u0005qcoK_Ykw\u007fH\u0014Ho\u007fyMN\u0005bfu\rHNmryQ\u0014LqwlKSH-_[Q[[k\u007f\u007f";
      m[17] = "\u0001\u007f&3@\u0011\u001de$oZ\u0005\rfo~]\u0016\u000b#2xF\u0010\u0007c&3a\u0001\u001ay(sU";
      m[18] = void.class;
      n[18] = "java/lang/Void";
      m[19] = "7U\u0012\r(3+O\u0010Q2';L[@6/=I\u0001\r;61\t\u0000Jt\u0015;F\u0019F>\u00034B\u0018F42\u001aF\u0006F";
      m[20] = "\u0017o-^\u00161\u000bu/\u0002\f%\u001bvd\u0013\b-\u001ds>^\u00054\u001138\u0015\n \u001dod\"\u0001*\u001cx83\u000b*\fx2\u0004";
      m[21] = ";6d\u0006Y@9(-eR[&-{\u001bK\u001d2\u0017wIPD";
      m[22] = "Q[\\9PsQ[Ke\\|K\u0010K{\\iLa\u0019\"\f";
      m[23] = "jj6QA\rvp4\r[\u0019fs\u007f\u001c_\u0011`v%QZ\u0015ut\u007fģ";
      m[24] = "1p*& p1p=z,\u007f+;=d,j,Jm9}";
      m[25] = "}@\u0007z3V}@\u0010&?Yg\u000b\u00108?L`zBdj\u000e";
      m[26] = "u[";
      m[27] = "s\u001c\u0003xCko\u0006\u0001$Y\u007f\u007f\u0005J5]wy\u0000\u0010xPnu@#:^|}\u0002\u0017";
      m[28] = "\u0011\u001c_4t\u0007\u001a\u0013N{\b\u001e\u0015\u0013H76\u000e";
      m[29] = "WE^mS>\\JO\"20WAKx";
      m[30] = "fQ";
      m[31] = char.class;
      n[31] = "java/lang/Character";
      m[32] = "\u007fx33a+ap)|\f1yu 1;7zw";
      m[33] = "N\u0014J<\u001erR\u000eH`\u0004fB\r\u0003q\u0003uDHD|\u0018bS\u0000Lq\tt\u000f/e{\bb@\u0004Aw";
      m[34] = "g\u0007v(;5{\u001dtt!!k\u001e?e%)m\u001be( -x\u0019?ʇ";
      m[35] = "%S\u00154cR;[\u000f{\u0004S*@\u0002!\"U";
      m[36] = "\u0000k64<\"\u001cq4h&6\fr\u007fy!%\n78t:2\u001d\u007f0y+$AP\u001f{#2\u000b";
      m[37] = "E<\u0002@\u0019.0\u001c\tO\baM\u0004\u001aH\u0001(%";
      m[38] = "\u0004zE\u000eqC\u0018`GRkW\bc\fClD\u000e&QEwB\u0002fE\u000eFX\u001eeqEwB\u0002fE";
      m[39] = "\u000e=w=r\n{\u001d|2cE\u0006\u0005o5j\fn";
      m[40] = "\u000b\u000e4%Z/\u0017\u00146y@;\u0007\u0017}hG(\u0001R5nI.\u0011\u000e6%a\u001c\u0001\u001d'~Z?'\u0013=mA=\u0011\u000e2iD?";
      m[41] = "Qe^p\u0011{ZjO?|\u007fZv{tNb^jKt";
      m[42] = "|JuW:\u001b`Pw\u000b \u000fpS<\u001a$\u0007vVfW)\u001ez\u0016g\u0010f+\u007f]\u007f\u001c&\u001a[Y|\u001d$\u000bazs\n-";
      m[43] = float.class;
      n[43] = "java/lang/Float";
      m[44] = "\\\u0013\u0005\u0018-D@\t\u0007D7PP\nLU3XV\u000f\u0016\u0018>AZO\u0017_qE[\u0004\u000fSqxg\t\u0007[:|R\u000f\u0003Q:C";
      m[45] = ":\u0002oi\u000fo&\u0018m5\u0015{6\u001b&$\u0011s0\u001e|i\u001cj<^}.Sj4\u001em+SJ4\u001em+5{;\u0014d\"\u000fX4\u0003m";
      m[46] = "7Y5Y\u001c!+C7\u0005\u00065;@|\u0014\u0002==E&Y\u000f$1\u0005\u0000\u0002\u001d<=Y\u001a\u0016\r?\u0019{\u001b";
      m[47] = ">\u000b)bOh\"\u0011+>U|2\u0012`/Qt4\u0017:b\\m8W()\\i$\u000b+b^r<\u0014/\"Y30\u000b)bti4\u0014\u001c)[x#\u001c /X";
      m[48] = "OW>p37SM<,)#CNw=-+EK-p(/PIw\u0090";
      m[49] = "X~T\u0002nX\u0005w^T\u000b\u000e\n;h^m\r\n=_I\u000b^\u0015$VApQ\b-H3";
      m[50] = "p\u001eE\u0002\"pw\u0013CXBɕI_N\u000b=\u007f1\u0004P\u000bz";
      m[51] = "tf\u0011\u0001ti5k\u001b@\rԱO1\u001d\u0006pdv{S\u00054\u000e";
      m[52] = "u/tpB|r\"r*\"ƝLo%\u007f\u001d2#&%>O";
      m[53] = "\u0011^6M+\"\u0016S0\u0017Kι(\u0012 \u0001z9HTaB:";
      m[54] = "-\u0017KO|:tYJ\u0001\u0004\u03a2\u0017\u0010KFm(lX\u0016\u0016vD";
      m[55] = "'(x| ^/7rz\\U{/\u0019g&[p<\u001dz0FvS+},Doo;'eW\u0016j~\"5Vm\"#r.:";
      m[56] = "\"\u000bxv\u0005\u0011k\u000b9$:\u0005rC+I\u0004\u001eq\u0001%3SD-CF";
      m[57] = "SiLPMw\u0015(\u000f\u0010'x\u0003hq\u0000Hw\nu^\u0001[Z\bxi\u0006\\\u0017PtSQDm\u0007.\u000f\u0013'";
      m[58] = "v.p?(,q#veH2\"#Do$!/_\"2q4#$jo!/O";
      m[59] = "|\u00199Q$C{\u0014?\u000bDՊE\u0002nYy\u00025\u00057\f%";
      m[60] = "lrN-#ak\u007fHwCӔUgIzzj${_\"#\u0010>qH%:wl2\u0018{C";
      m[61] = "$(\u001a\u0018p\u00074rS\u000b\t@0$\u0011\u001asZ+!jXiY}-\u0010\u000f3\u0005?NT\u0006k\u000b.4\u0003\\7IM'\f\u0016wBq7V_d;";
      m[62] = "R=t%*\u007f\u000f4~sO)\u0000x\\s):7itx\"<\u0000~\u0012%4|\nxv-+v\f\u0004";
      m[63] = "\t\u007f\u0001rz^\u0005l_h\u000bH\u0019`%vjL\u0017S\u0013sKN\u0012p\n\u007fq'\ng\u0004o6@\u001e`\u0000i\u000b";
      m[64] = "s.\u0019&\u001d25oZfw=#/$v\u00182*2\u000bw\u000b?\"S\rq\u0007,7o\u001d+N?N";
      m[65] = "T \fj\u001ak\rn\r$bԞn.Pb\u001dk\u0016uNbZ\u0015\u0005l]c\u001brW/\r=b";
      m[66] = "#I\rwv\u0000jIL%I\u000en\u001eI!5\bhsT'0\u0012}\u001cO76\u000f\u0012";
      m[67] = "NHJ-!\nUF\tg\u001d\u0014\\\n,?p\u001e\\3\u00199t\u0014\\\fp\"~\u0014Q\u0007\t.mJKv";
      m[68] = "\u001d\bNt\u0010\u0015\u001b\u000bQftǈvTR/\u000bR\u000e\u000fL/L,\u001d\u0016_.\rKOU\u000fpt";
      m[69] = "=h\u0004\u0017lx{)GW\u0006wmi5G}`d|\bzkh|\u0015\u0010@vfy)\u0000\u001a?u\u0000";
      m[70] = " \u000f%CaayA$\r\u0019pwMIs ##Xu\bh~sC\u0019";
      m[71] = "\u0007%GvoN\u000f:Mp\u0013FL7\u0002JoPW8\u0012\u0011zLF \u0004-j\u0016\u000f3}(/\u0013_2\u0006`rCD^D-*CZ%\fpzX6`\u001ds#IL7G/a*\u000fbDx\u007fQG?\u0014c\u0013";
      m[72] = "\u000ed3\"g$\u001e>z1\u001ec\u001ah8 dy\u0001mCb~zWa95$&\u0015\u0002*:nf\u001e>:`'ug";
      m[73] = "\u000bX)\u0012=5M\u0019jRW/[^9_W>DHmZ0l\u0007\u00183#";
      m[74] = "\u0014w\r\u001d#UXb\u0011\u0016\u0018\u0000A}\nAbl\u0014w\r\u001d#UXb\u0011\u0016\u0018";
      m[75] = ")R8\\\u001c\u001ci^>_m\u000f8@\fX\u0004\u00048<*]\u0016\r6Y'O\rPU";
      m[76] = "K':s5\u0004M$%aQϦ {&(.CX 8(i=";
      m[77] = "imc\u0019\u0006=fpj\u0007t*,v\u007f'\u0019-*vf\u0012\u0010+V&<D\u001d*-na\u0014\u0006Fo#9\u0014\u0018='~i\u000ft\u007fj&i\u0011\u000f77vr}Mzovl\u0006\u0005'?m\u0000C\u0014$f|z\u0014Nx$\u001fk\u000f\u0019\u007f/x9LI!V";
      m[78] = "\u000bk\u000b-Y9A%\bi3o]i:4RkSZ\f1o`]p\u001cP\u000ffPr\u0016iMfIqq";
      m[79] = "O\u000f-RJ\rH\u0002+\b*ҫv\u0013-RS\u0004JOw\u0002\u001a|OB\u007f\nF\u0007\u0007\u001f/\u0011*EJG/\u000fQ\r\u0017\u00174c\u0013@O\u0017*\u0018[\u001d\u001f\fFZ\u0016E\u001f\u0012=\u0012K\u0015\u0004~-\u0011GE\u000f\u0019\u007fR\u0017\u001bv";
      m[80] = "{':9$A'}jp\\\u0005q7f@2A/({p=\u0003h&\u000b";
      m[81] = "S\u0017L1c\u001d\u001a\u0017\rc\\\u001d\u000fQr0<\u0010RN\bgfL\u0010-\u0011g \u0018\b\u0011Ov \u0011b";
      m[82] = "\u001afr{4^\n<;hM\u001e\u0014Dez \u00188iyhM\u000b\u0015p||q\u001bO9o\u0005";
      m[83] = "\u0003\u000f\u0013\rC\u001f\u0004\u0002\u0015W#ˁ:B\bX\u0012U\u0003\u000e\u001dD\u0019";
      m[84] = "@NhkZ\u001fP\u0014!x#BRe}m_R)\u0018x-\\]QCf-\u001b#";
      m[85] = "d\u001d\u00101x[t\u0000Rp\nK\u001b\t\u0004>t\u001e'\u0019^wggr\u0006\u00120s[b\\[#\n";
      m[86] = "2,F\u0016q\\=1O\b\u0003Kw7Z(nLq7C\u001dgJ\rg\u0019KjKv/D\u001bq'4b\u001c\u001bo\\|?L\u0000\u0003\u001e1gL\u001exVl7Wr:\u001b47I\trFd,%\u000fm\\`=@\u0002\u007fG=^\u001b\u0012a\u0017n$LH=U\r`E\u00103Dw7\u001fLq'f,HKz@4o\u0018\u0015\u0003";
      m[87] = "\u007fA.#p&xL(y\u00108+L\u001eyy3+0|.)>*K4sy%F";
      m[88] = "n\u0013BI]gy\u001cY\r4kl\u001fBVXY;Y\u001c\u0001\u000f\u000ea\u0001P\fJ6cY\u001d\t4";
      m[89] = "\u0000\u0019\u000b\u001f\u0005\u0016\u0007\u0014\rEe\u00919T\u0010JT\\\u0000\u0018\u0005V_g";
      m[90] = "\f{}\\\u001d*E{<\u000e\">@+\u0007\u0002Y9=\u007f#\u0001\u0012&G(y]PE\u0003!!SA?T{}\u0011\"t\u0007\u007f|\\M=\u0007>.c";
      m[91] = "\u001a)yK\u0011\b[$s\nhč!#n\bR\tKulL\u000eo";
      m[92] = "N\u000e6\u00044\u0011F\u0011<\u0002H\u0019\u0005\u001cs84\u000f\u001e\u0013cc!\u0013\u000f\u000bu_1IF\u0018\fZtL\u0016\u0019w\u0012)\u001c\ru5_q\u001c\u0013\u000e}\u0002!\u0007\u007fKl\u0001x\u0016\u0005\u001c6]:uO\u00154\u001c6\r\u0014\u000b4[HLCLe\u000f3\u0004\u001e\u001c~c";
      m[93] = "P@Y\rti\u001a\u000eZI\u001e?\u0006Bh\u0014\u007f;\bq^\u0011^9\rRG\u001ddP\u0015EI\r#7\u0001BM\u000b\u001e";
      m[94] = "\u0014\u0004Y`\u0005'\u0007\u0015\u0007::$\u000b\u0010doH3O\u000f\u0003=\u000bc\u0011v";
      m[95] = "|\u000e\u0011n\u000e/=\u0003\u001b/w\u0380GY\u000fa\n1 \u0018\u0002kK";
      m[96] = "9\u0007a&40 \u0007&Gc8'e<+p5[\u0003a~e9 K<.~U";
      m[97] = "l+=S0d|qt@I9~\u0007)D/;\u0005}-\u00156&}&3\u0015qX";
      m[98] = "M?ts?qB\"}mMf\b$hX7c\n-v|\u0017g\u00191~q\"n\u001fM}+t7B=zr!krt+.$f\t<v~?\nKq.~!q\u0003,~eM3Nt~{6{\u0013$e\u0017t6K${l<k\u001b?\u0017|?gK4p.|7\u0015M";
      m[99] = "~h,<y\u000eye*f\u0019РGr5` \u0006  v0~\u007f";
      m[100] = "{\u0013\u0004\u007f{)=RG?\u0011&+\u00129/~)\"\u000f\u0016.m\u0012:\u0007\u00032I.=nG.sy%\u0014\u0010t/;F";
      m[101] = "I\u0007\u0000;d+S\u001fD*\u0018ѡ9G\u0000g(2G\u001eNffJR\u000fSba-\u0000L\u0003<\u0018";
      m[102] = "=t\u0014\\\u001c\u000b{5W\u001cv\u0004mu\"\u0010\f\u0010gs1\n\r\n|h\u000e\u000bvU`kY\u000e\f\u0002:7\u001bm";
      m[103] = "F\u000ff;J&\u000f\u000f'iu3\u001aP?z\u0018\u0000\u0013QXa\u0010tKN\"{\u00137\u000e5hdM6\tM3zMqw";
      m[104] = "jy2H3zn\"k_NБ\u0005,5^099<o\u0017#@";
      m[105] = "\u0019\u0011v\u0010,bEZ'UMf\u0004k'\u0004!j\u0019+v\bux\u0001S-\u0016u?\u007f";
      m[106] = "''>4\b\u0019#|g#uʱHy-o\u0011\u001c1j<1K#";
      m[107] = ".\b(v\u0006\u00025\u0018.ki\u000b$\u0017-\u000b\n\u00045\r;7T\u00155\u0004Q";
      m[108] = "\u0001d\u0013N<\u001aX*\u0012\u0000Dο;jOF;\u001aC1QF|d";
      m[109] = "\u0002\u007fom\u000f\u000f\u0005ri7o\u0011VrD1\u000e\u0011[r\u0004eSGRb\u007f-\u000e\u0017I\u000e";
      m[110] = "wP_?$\n>P\u001em\u001b\u0004='\u0004xg\u0014FZ\u00018d\u001b>\u0001\u001f8#e";
      m[111] = "__hI\fhY\\w[h0OsuF\u0004<R3$JP.JK\u007fTPi4";
      m[112] = "u4\u0018&\u001a\\r9\u001e|zϯL|\u0002|KM={\u000fz\u0011";
      m[113] = "\u001bVd\u000f\u0006p\u001eXl\u0001<|\u000fFG\u001d@r\u0005\\{e\fsZE~\u001dWmZ\u0002\u0000\u001fS/\u0002\u0001rUAk\u0019:";
      m[114] = "_\u001cc\n0vS\u001a\"\u001dSu^_\u0002\u001d:~^O\u0006\u0017?fS#`Jjs_X(\u0017:h3";
      m[115] = "5\u001d}\nq\u0016.\r{\u0017\u001e\u0019;\tB\u001an\u0005RBdOa\u0007*\u0019zO&y";
      m[116] = "kP|o&D\"P==\u0019@>\u0007+*\u0019@(\u0007{)~\u0012kW%P";
      m[117] = "I)\u0001eN\u007fO*\u001ew*)O94bN\u001d_/&kV:C#\u0012}*w\u0018{B9E>\u0018:\u0010\u0006";
      m[118] = "\u001dr-@'\u000f\u001a\u007f+\u001aGԺ$9xMw\u0006Z`6L9";
      m[119] = "k+'`G\u0017r+`\u0001\u0010\u001fuVv`\u0010\u0012u\u0016\"=F\u001bemj`\u0016\u0000\t";
      m[120] = "\u001b;4K: R;u\u0019\u0005&Fm\n\u0017l3@k6I}3I\u0001:\u0014=0Tya\n=w*";
      m[121] = "MxDWw\u0016\u000fx]T\u0010@\u001cb|JqJ\u0018dU{wK\u0016d$\f`K@%\u001d@uWK\u001e";
      m[122] = ".\u0000i\u001e\u000b\u001bhA*^a\u0010s\u0014ns\u0010\u0003~\u0011\u0014K\u0018Gz\u001de\u001e\u0007B*}$OY\u0004m\u0005\u007fQYC\u0013";
      m[123] = "F7\u0000_iY\u00105D\u0003\u000f҆ c\u0004[0\fO*\u0004\u001ab3";
      m[124] = "qEBt-I=P^\u007f\u0016\u001f I|\n\\psUDuu\n$\u000f\u00187\u0016";
      m[125] = "\u0018P\u001a}\u0005kA\u001e\u001b3}zO\u0012wMD)\u001b\u0007J6\ftK\u001c&";
      m[126] = "J.\u0012E\"LM#\u0014\u001fBTs1\u0019\u0018\u007f\u0005\u000f=\u0017O{=\u001d?\u0015IzA\u00111BMB";
      m[127] = "b3ni~6e>h3\u001eϠ[-99x:a)b`o";
      m[128] = "\u0016J\\MKHP\u000b\u001f\r!KFF}\rYEG7\u001f\u001cC\u0018HMHF\u001fZ+\tA\u001e\u0011KQ^\u001bBS(\u0015WCLBRB\r\u001f\u000e!\u0018K\u000f^\u0002YCU\u000f\u0019|";
      m[129] = "n\u0006)\\h=pL-A\u0010md\u000b\u000bCqkr\u001a9'jm5\u0017yU \u007fq\fB";
      m[130] = "\u000f8P\u001a\u0004\u0006VvQT|Ι56\f\u0012\u0003\u0006Mm\u0012\u0012Dx";
      m[131] = "=\u001ef\u0006Q=2\u0003o\u0018#*x\u0005z8D;d\u0000h\u000ey+i\u0010l\u0004L\"ol<^\u001a/n\u0017t\u0003J4\u0002U9[J*y\u001dd\u000bQF;P<\u000bO=s\rl\u0010#\u007f>Ul\u000eX7c\u0005wb\u001az;\u0005i\u0019R'k\u001e\u0005\\C$2\u000f\u007f\u000b\u0019xpln\u0010N\u007f{\u000b<S\u001e!\u0002";
      m[132] = "TZG\u000eusL\u001d\u0018\u0004\u0004nB\u001c\u007f\u001bx}N\u0006K\r\u00040\u0015^\u001bIky\u0015\u001fIv";
      m[133] = "AD-64\u0015Q\u001ed%MBOD!!,OS\"!q6PVK0\"'\u0018(\u0012=p2WPI#pu)";
      m[134] = "xl\u0002h:/\u007fa\u00042ZɫA#\t;j=;tSg(";
      m[135] = "n\\`oQwiQf51ĻWIg8\b|&Uq`Q\u0006";
      m[136] = "U\u001d\u007fQo\u0018]\u0002uW\u0013\u0013\t\u001a\u000bQu\u0000$\u000b$Ys\u0000d_y\u000fz\u0010\u001f\u0017$_a|";
      m[137] = "Pa\u0006\u000b0*\u000fk\u0002VNrZ\u0019\u0016\u001a.oXp\u0001\u00155+";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = m[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(n[var4]);
            m[var4] = var5;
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
      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = n[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               m[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     m[var4] = var13;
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
               var12 = f(2061707409920504L, 0L);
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
      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = n[var4];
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
               m[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(2061707409920504L, 0L);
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
                     m[var4] = var19;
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
               var23 = f(2061707409920504L, 0L);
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
         if (var8 != 'y' && var8 != 'X' && var8 != 'g' && var8 != 209) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'r') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 212) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'y') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'X') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'g') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_DEDF8D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
