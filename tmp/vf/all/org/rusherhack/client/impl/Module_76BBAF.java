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
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_3965;
import net.minecraft.class_4587;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.internal.EventBaritoneControl;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Module_76BBAF extends ToggleableModule {
   private HashMap<class_2338, class_3965> ӗ;
   private final ColorSetting ɯ;
   private final BooleanSetting Ӎ;
   private final BooleanSetting Χ;
   private final BooleanSetting Ӊ;
   private final EnumSetting<Enum_3F5898> ґ;
   private final NumberSetting<Float> ʥ;
   private long γ;
   private class_3965 ƺ;
   private final BooleanSetting Ǭ;
   private final BooleanSetting Ǧ;
   private final Timer ռ;
   private class_2338 ӊ;
   private final BooleanSetting ɂ;
   private final NumberSetting<Integer> ű;
   private final BooleanSetting Ū;
   private final BooleanSetting ǭ;
   private final BooleanSetting Ó;
   private final NumberSetting<Float> ј;
   private static final long a = C_D10D50.a(-4639669163089843241L, -9051883199963774031L, MethodHandles.lookup().lookupClass()).a(267146725347310L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final long j;
   private static final Object[] k = new Object[186];
   private static final String[] l = new String[186];

   public Module_76BBAF() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_76BBAF.a J
      // 003: ldc2_w 41152202892704
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -420735920342780682
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Ɛ.ʰ ()[Ljava/lang/String;
      // 011: aconst_null
      // 012: aload 0
      // 013: dup_x1
      // 014: dup_x2
      // 015: aconst_null
      // 016: aload 0
      // 017: dup
      // 018: dup_x1
      // 019: dup2
      // 01a: dup2
      // 01b: dup2
      // 01c: dup2
      // 01d: dup2
      // 01e: dup2
      // 01f: dup2
      // 020: sipush 19700
      // 023: ldc2_w 2536191229589131235
      // 026: lload 1
      // 027: lxor
      // 028: pop2
      // 029: pop
      // 02a: ldc "SourceRemover"
      // 02c: sipush 23066
      // 02f: ldc2_w 5474371099683133706
      // 032: lload 1
      // 033: lxor
      // 034: pop2
      // 035: pop
      // 036: ldc "Fills water and lava sources with blocks"
      // 038: ldc2_w -424572579488800272
      // 03b: lload 1
      // 03c: pop2
      // 03d: pop2
      // 03e: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.WORLD Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 041: invokespecial org/rusherhack/client/api/feature/module/ToggleableModule.<init> (Ljava/lang/String;Ljava/lang/String;Lorg/rusherhack/client/api/feature/module/ModuleCategory;)V
      // 044: new org/rusherhack/core/setting/EnumSetting
      // 047: aload 0
      // 048: dup_x2
      // 049: dup
      // 04a: pop2
      // 04b: dup
      // 04c: sipush 19957
      // 04f: ldc2_w 2041329761690980076
      // 052: lload 1
      // 053: lxor
      // 054: pop2
      // 055: pop
      // 056: ldc "Priority"
      // 058: ldc2_w -424402043890899580
      // 05b: lload 1
      // 05c: pop2
      // 05d: pop2
      // 05e: checkcast java/lang/String
      // 061: ldc2_w -422208063680509232
      // 064: lload 1
      // 065: pop2
      // 066: pop2
      // 067: getstatic org/rusherhack/client/impl/ȗ.LOWEST Lorg/rusherhack/client/impl/ȗ;
      // 06a: invokespecial org/rusherhack/core/setting/EnumSetting.<init> (Ljava/lang/String;Ljava/lang/Enum;)V
      // 06d: putfield org/rusherhack/client/impl/Module_76BBAF.ґ Lorg/rusherhack/core/setting/EnumSetting;
      // 070: new org/rusherhack/core/setting/NumberSetting
      // 073: aload 0
      // 074: dup
      // 075: pop2
      // 076: dup
      // 077: sipush 17495
      // 07a: ldc2_w 3607923809567606607
      // 07d: lload 1
      // 07e: lxor
      // 07f: pop2
      // 080: pop
      // 081: ldc "Range"
      // 083: ldc2_w -419085491766864409
      // 086: lload 1
      // 087: pop2
      // 088: pop2
      // 089: checkcast java/lang/String
      // 08c: ldc 4.0
      // 08e: ldc2_w -420544064725921872
      // 091: lload 1
      // 092: pop2
      // 093: pop2
      // 094: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 097: fconst_1
      // 098: ldc2_w -420544064725921872
      // 09b: lload 1
      // 09c: pop2
      // 09d: pop2
      // 09e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0a1: ldc 6.0
      // 0a3: ldc2_w -420544064725921872
      // 0a6: lload 1
      // 0a7: pop2
      // 0a8: pop2
      // 0a9: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 0ac: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 0af: putfield org/rusherhack/client/impl/Module_76BBAF.ј Lorg/rusherhack/core/setting/NumberSetting;
      // 0b2: new org/rusherhack/core/setting/NumberSetting
      // 0b5: aload 0
      // 0b6: dup
      // 0b7: pop2
      // 0b8: dup
      // 0b9: sipush 26988
      // 0bc: ldc2_w 3962889229497117299
      // 0bf: lload 1
      // 0c0: lxor
      // 0c1: pop2
      // 0c2: pop
      // 0c3: ldc "x+P/E"
      // 0c5: ldc2_w -424402043890899580
      // 0c8: lload 1
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: checkcast java/lang/String
      // 0ce: pop
      // 0cf: ldc "Delay"
      // 0d1: bipush 4
      // 0d2: bipush 5
      // 0d3: ixor
      // 0d4: dup
      // 0d5: dup
      // 0d6: pop2
      // 0d7: ldc2_w -426641969632026905
      // 0da: lload 1
      // 0db: pop2
      // 0dc: pop2
      // 0dd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e0: bipush 3
      // 0e1: bipush 2
      // 0e2: ishr
      // 0e3: bipush 1
      // 0e4: dup
      // 0e5: pop2
      // 0e6: ldc2_w -426641969632026905
      // 0e9: lload 1
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ef: sipush 5401
      // 0f2: ldc2_w 3146478844416208460
      // 0f5: lload 1
      // 0f6: lxor
      // 0f7: invokedynamic d (IJ)I bsm=org/rusherhack/client/impl/Module_76BBAF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: bipush 1
      // 0fd: dup
      // 0fe: pop2
      // 0ff: ldc2_w -426641969632026905
      // 102: lload 1
      // 103: pop2
      // 104: pop2
      // 105: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 108: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 10b: putfield org/rusherhack/client/impl/Module_76BBAF.ű Lorg/rusherhack/core/setting/NumberSetting;
      // 10e: new org/rusherhack/core/setting/BooleanSetting
      // 111: aload 0
      // 112: dup
      // 113: pop2
      // 114: dup
      // 115: sipush 19448
      // 118: ldc2_w 1773363509525481701
      // 11b: lload 1
      // 11c: lxor
      // 11d: pop2
      // 11e: pop
      // 11f: ldc "Rotate"
      // 121: ldc2_w -419085491766864409
      // 124: lload 1
      // 125: pop2
      // 126: pop2
      // 127: checkcast java/lang/String
      // 12a: bipush 5
      // 12b: bipush 2
      // 12c: ishr
      // 12d: dup
      // 12e: dup
      // 12f: pop2
      // 130: ldc2_w -422797122202134180
      // 133: lload 1
      // 134: pop2
      // 135: pop2
      // 136: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 139: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 13c: putfield org/rusherhack/client/impl/Module_76BBAF.Ǧ Lorg/rusherhack/core/setting/BooleanSetting;
      // 13f: new org/rusherhack/core/setting/NumberSetting
      // 142: aload 0
      // 143: dup
      // 144: pop2
      // 145: dup
      // 146: sipush 24793
      // 149: ldc2_w 7051782960797164485
      // 14c: lload 1
      // 14d: lxor
      // 14e: pop2
      // 14f: pop
      // 150: ldc "o>Y+X"
      // 152: ldc2_w -424402043890899580
      // 155: lload 1
      // 156: pop2
      // 157: pop2
      // 158: checkcast java/lang/String
      // 15b: pop
      // 15c: ldc "Speed"
      // 15e: ldc 180.0
      // 160: ldc2_w -420544064725921872
      // 163: lload 1
      // 164: pop2
      // 165: pop2
      // 166: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 169: ldc 20.0
      // 16b: ldc2_w -420544064725921872
      // 16e: lload 1
      // 16f: pop2
      // 170: pop2
      // 171: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 174: ldc 180.0
      // 176: ldc2_w -420544064725921872
      // 179: lload 1
      // 17a: pop2
      // 17b: pop2
      // 17c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 17f: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 182: dconst_1
      // 183: ldc2_w -418991407815833771
      // 186: lload 1
      // 187: pop2
      // 188: pop2
      // 189: invokevirtual org/rusherhack/core/setting/NumberSetting.incremental (D)Lorg/rusherhack/core/setting/NumberSetting;
      // 18c: putfield org/rusherhack/client/impl/Module_76BBAF.ʥ Lorg/rusherhack/core/setting/NumberSetting;
      // 18f: new org/rusherhack/core/setting/BooleanSetting
      // 192: aload 0
      // 193: dup
      // 194: pop2
      // 195: dup
      // 196: sipush 30588
      // 199: ldc2_w 3775833063271347310
      // 19c: lload 1
      // 19d: lxor
      // 19e: pop2
      // 19f: pop
      // 1a0: ldc "Raytrace"
      // 1a2: ldc2_w -419085491766864409
      // 1a5: lload 1
      // 1a6: pop2
      // 1a7: pop2
      // 1a8: checkcast java/lang/String
      // 1ab: bipush 2
      // 1ac: bipush 3
      // 1ad: ixor
      // 1ae: dup
      // 1af: dup
      // 1b0: pop2
      // 1b1: ldc2_w -422797122202134180
      // 1b4: lload 1
      // 1b5: pop2
      // 1b6: pop2
      // 1b7: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1ba: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 1bd: putfield org/rusherhack/client/impl/Module_76BBAF.Ǭ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1c0: new org/rusherhack/core/setting/BooleanSetting
      // 1c3: aload 0
      // 1c4: dup
      // 1c5: pop2
      // 1c6: dup
      // 1c7: sipush 30683
      // 1ca: ldc2_w 4107458851385095373
      // 1cd: lload 1
      // 1ce: lxor
      // 1cf: pop2
      // 1d0: pop
      // 1d1: ldc "o:N'_:x'N"
      // 1d3: ldc2_w -424402043890899580
      // 1d6: lload 1
      // 1d7: pop2
      // 1d8: pop2
      // 1d9: checkcast java/lang/String
      // 1dc: bipush 2
      // 1dd: bipush 3
      // 1de: ixor
      // 1df: dup
      // 1e0: dup
      // 1e1: pop2
      // 1e2: ldc2_w -422797122202134180
      // 1e5: lload 1
      // 1e6: pop2
      // 1e7: pop2
      // 1e8: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1eb: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 1ee: putfield org/rusherhack/client/impl/Module_76BBAF.Ӎ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1f1: new org/rusherhack/core/setting/BooleanSetting
      // 1f4: aload 0
      // 1f5: dup
      // 1f6: pop2
      // 1f7: dup
      // 1f8: sipush 18101
      // 1fb: ldc2_w 5794069184765330854
      // 1fe: lload 1
      // 1ff: lxor
      // 200: pop2
      // 201: pop
      // 202: ldc "Swap"
      // 204: ldc2_w -419085491766864409
      // 207: lload 1
      // 208: pop2
      // 209: pop2
      // 20a: checkcast java/lang/String
      // 20d: bipush 5
      // 20e: bipush 2
      // 20f: ishr
      // 210: dup
      // 211: dup
      // 212: pop2
      // 213: ldc2_w -422797122202134180
      // 216: lload 1
      // 217: pop2
      // 218: pop2
      // 219: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 21c: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 21f: putfield org/rusherhack/client/impl/Module_76BBAF.Ū Lorg/rusherhack/core/setting/BooleanSetting;
      // 222: new org/rusherhack/core/setting/BooleanSetting
      // 225: aload 0
      // 226: dup
      // 227: pop2
      // 228: dup
      // 229: sipush 5336
      // 22c: ldc2_w 1783680555707258829
      // 22f: lload 1
      // 230: lxor
      // 231: pop2
      // 232: pop
      // 233: ldc "k/H+N"
      // 235: ldc2_w -424402043890899580
      // 238: lload 1
      // 239: pop2
      // 23a: pop2
      // 23b: checkcast java/lang/String
      // 23e: pop
      // 23f: ldc "Water"
      // 241: bipush 3
      // 242: bipush 1
      // 243: ishr
      // 244: dup
      // 245: dup
      // 246: pop2
      // 247: ldc2_w -422797122202134180
      // 24a: lload 1
      // 24b: pop2
      // 24c: pop2
      // 24d: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 250: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 253: putfield org/rusherhack/client/impl/Module_76BBAF.ɂ Lorg/rusherhack/core/setting/BooleanSetting;
      // 256: new org/rusherhack/core/setting/BooleanSetting
      // 259: aload 0
      // 25a: dup
      // 25b: pop2
      // 25c: dup
      // 25d: sipush 30999
      // 260: ldc2_w 5854234957955938819
      // 263: lload 1
      // 264: lxor
      // 265: pop2
      // 266: pop
      // 267: ldc "BubbleColumns"
      // 269: ldc2_w -419085491766864409
      // 26c: lload 1
      // 26d: pop2
      // 26e: pop2
      // 26f: checkcast java/lang/String
      // 272: bipush 3
      // 273: bipush 5
      // 274: iand
      // 275: dup
      // 276: dup
      // 277: pop2
      // 278: ldc2_w -422797122202134180
      // 27b: lload 1
      // 27c: pop2
      // 27d: pop2
      // 27e: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 281: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 284: putfield org/rusherhack/client/impl/Module_76BBAF.Χ Lorg/rusherhack/core/setting/BooleanSetting;
      // 287: new org/rusherhack/core/setting/BooleanSetting
      // 28a: aload 0
      // 28b: dup
      // 28c: pop2
      // 28d: dup
      // 28e: sipush 10648
      // 291: ldc2_w 1586527748045073030
      // 294: lload 1
      // 295: lxor
      // 296: pop2
      // 297: pop
      // 298: ldc "Lava"
      // 29a: ldc2_w -424402043890899580
      // 29d: lload 1
      // 29e: pop2
      // 29f: pop2
      // 2a0: checkcast java/lang/String
      // 2a3: bipush 5
      // 2a4: bipush 2
      // 2a5: ishr
      // 2a6: dup
      // 2a7: dup
      // 2a8: pop2
      // 2a9: ldc2_w -422797122202134180
      // 2ac: lload 1
      // 2ad: pop2
      // 2ae: pop2
      // 2af: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 2b2: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 2b5: putfield org/rusherhack/client/impl/Module_76BBAF.ǭ Lorg/rusherhack/core/setting/BooleanSetting;
      // 2b8: new org/rusherhack/core/setting/BooleanSetting
      // 2bb: aload 0
      // 2bc: dup
      // 2bd: pop2
      // 2be: dup
      // 2bf: sipush 26645
      // 2c2: ldc2_w 1271562893519629071
      // 2c5: lload 1
      // 2c6: lxor
      // 2c7: pop2
      // 2c8: pop
      // 2c9: ldc "Render"
      // 2cb: ldc2_w -419085491766864409
      // 2ce: lload 1
      // 2cf: pop2
      // 2d0: pop2
      // 2d1: checkcast java/lang/String
      // 2d4: bipush 4
      // 2d5: bipush 5
      // 2d6: ixor
      // 2d7: dup
      // 2d8: dup
      // 2d9: pop2
      // 2da: ldc2_w -422797122202134180
      // 2dd: lload 1
      // 2de: pop2
      // 2df: pop2
      // 2e0: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 2e3: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 2e6: putfield org/rusherhack/client/impl/Module_76BBAF.Ӊ Lorg/rusherhack/core/setting/BooleanSetting;
      // 2e9: new org/rusherhack/client/api/setting/ColorSetting
      // 2ec: aload 0
      // 2ed: dup
      // 2ee: pop2
      // 2ef: dup
      // 2f0: sipush 4290
      // 2f3: ldc2_w 358792948198233043
      // 2f6: lload 1
      // 2f7: lxor
      // 2f8: pop2
      // 2f9: pop
      // 2fa: ldc "Color"
      // 2fc: ldc2_w -424402043890899580
      // 2ff: lload 1
      // 300: pop2
      // 301: pop2
      // 302: checkcast java/lang/String
      // 305: ldc2_w -425949963951488296
      // 308: lload 1
      // 309: pop2
      // 30a: pop2
      // 30b: getstatic java/awt/Color.CYAN Ljava/awt/Color;
      // 30e: sipush 20381
      // 311: ldc2_w 2657846881469002959
      // 314: lload 1
      // 315: lxor
      // 316: invokedynamic d (IJ)I bsm=org/rusherhack/client/impl/Module_76BBAF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31b: bipush 1
      // 31c: dup
      // 31d: pop2
      // 31e: ldc2_w -425602670898360266
      // 321: lload 1
      // 322: pop2
      // 323: pop2
      // 324: checkcast java/awt/Color
      // 327: invokestatic org/rusherhack/core/utils/ColorUtils.transparency (Ljava/awt/Color;I)Ljava/awt/Color;
      // 32a: invokespecial org/rusherhack/client/api/setting/ColorSetting.<init> (Ljava/lang/String;Ljava/awt/Color;)V
      // 32d: bipush 3
      // 32e: bipush 1
      // 32f: ishr
      // 330: dup
      // 331: dup
      // 332: pop2
      // 333: ldc2_w -419913410247520123
      // 336: lload 1
      // 337: pop2
      // 338: pop2
      // 339: invokevirtual org/rusherhack/client/api/setting/ColorSetting.setThemeSync (Z)Lorg/rusherhack/client/api/setting/ColorSetting;
      // 33c: putfield org/rusherhack/client/impl/Module_76BBAF.ɯ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 33f: new org/rusherhack/core/setting/BooleanSetting
      // 342: aload 0
      // 343: dup
      // 344: pop2
      // 345: dup
      // 346: sipush 12583
      // 349: ldc2_w 1574002474692309564
      // 34c: lload 1
      // 34d: lxor
      // 34e: pop2
      // 34f: pop
      // 350: ldc_w "PauseBaritone"
      // 353: ldc2_w -419085491766864409
      // 356: lload 1
      // 357: pop2
      // 358: pop2
      // 359: checkcast java/lang/String
      // 35c: bipush 3
      // 35d: bipush 2
      // 35e: ishr
      // 35f: bipush 1
      // 360: dup
      // 361: pop2
      // 362: ldc2_w -422797122202134180
      // 365: lload 1
      // 366: pop2
      // 367: pop2
      // 368: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 36b: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 36e: putfield org/rusherhack/client/impl/Module_76BBAF.Ó Lorg/rusherhack/core/setting/BooleanSetting;
      // 371: new org/rusherhack/core/utils/Timer
      // 374: aload 0
      // 375: dup
      // 376: pop2
      // 377: dup
      // 378: invokespecial org/rusherhack/core/utils/Timer.<init> ()V
      // 37b: putfield org/rusherhack/client/impl/Module_76BBAF.ռ Lorg/rusherhack/core/utils/Timer;
      // 37e: ldc2_w -424311938750091264
      // 381: lload 1
      // 382: pop2
      // 383: pop2
      // 384: invokestatic java/lang/System.currentTimeMillis ()J
      // 387: ldc2_w -427740240743650607
      // 38a: lload 1
      // 38b: invokedynamic ¢ (Ljava/lang/Object;JJJ)V bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 390: new java/util/HashMap
      // 393: aload 0
      // 394: dup
      // 395: pop2
      // 396: dup
      // 397: invokespecial java/util/HashMap.<init> ()V
      // 39a: ldc2_w -420971980290440940
      // 39d: lload 1
      // 39e: invokedynamic ¢ (Ljava/lang/Object;Ljava/util/HashMap;JJ)V bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a3: ldc2_w -423894854291708941
      // 3a6: lload 1
      // 3a7: invokedynamic ¢ (Ljava/lang/Object;Lnet/minecraft/class_3965;JJ)V bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ac: ldc2_w -423577940792891588
      // 3af: lload 1
      // 3b0: invokedynamic ¢ (Ljava/lang/Object;Lnet/minecraft/class_2338;JJ)V bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b5: ldc2_w -423538747923331780
      // 3b8: lload 1
      // 3b9: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3be: bipush 5
      // 3bf: bipush 2
      // 3c0: ishr
      // 3c1: dup
      // 3c2: dup
      // 3c3: pop2
      // 3c4: anewarray 328
      // 3c7: bipush 1
      // 3c8: dup
      // 3c9: pop2
      // 3ca: dup
      // 3cb: bipush 5
      // 3cc: bipush 3
      // 3cd: ishr
      // 3ce: bipush 1
      // 3cf: dup
      // 3d0: pop2
      // 3d1: aload 0
      // 3d2: ldc2_w -426063948360119865
      // 3d5: lload 1
      // 3d6: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3db: aastore
      // 3dc: ldc2_w -422096760108239522
      // 3df: lload 1
      // 3e0: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e5: astore 3
      // 3e6: aload 0
      // 3e7: ldc2_w -418972223770433003
      // 3ea: lload 1
      // 3eb: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f0: bipush 3
      // 3f1: bipush 5
      // 3f2: iand
      // 3f3: dup
      // 3f4: dup
      // 3f5: pop2
      // 3f6: anewarray 328
      // 3f9: bipush 1
      // 3fa: dup
      // 3fb: pop2
      // 3fc: dup
      // 3fd: bipush 5
      // 3fe: bipush 3
      // 3ff: ishr
      // 400: bipush 1
      // 401: dup
      // 402: pop2
      // 403: aload 0
      // 404: ldc2_w -418867115956982639
      // 407: lload 1
      // 408: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40d: aastore
      // 40e: ldc2_w -422096760108239522
      // 411: lload 1
      // 412: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 417: aload 0
      // 418: ldc2_w -423928884689513875
      // 41b: lload 1
      // 41c: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 421: bipush 4
      // 422: bipush 5
      // 423: ixor
      // 424: dup
      // 425: dup
      // 426: pop2
      // 427: anewarray 328
      // 42a: bipush 1
      // 42b: dup
      // 42c: pop2
      // 42d: dup
      // 42e: bipush 3
      // 42f: bipush 4
      // 430: iand
      // 431: bipush 1
      // 432: dup
      // 433: pop2
      // 434: aload 0
      // 435: ldc2_w -423123857971980843
      // 438: lload 1
      // 439: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43e: aastore
      // 43f: ldc2_w -422096760108239522
      // 442: lload 1
      // 443: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 448: aload 0
      // 449: sipush 1737
      // 44c: ldc2_w 4858912730545077661
      // 44f: lload 1
      // 450: lxor
      // 451: invokedynamic d (IJ)I bsm=org/rusherhack/client/impl/Module_76BBAF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 456: bipush 1
      // 457: dup
      // 458: pop2
      // 459: anewarray 328
      // 45c: bipush 1
      // 45d: dup
      // 45e: pop2
      // 45f: dup
      // 460: bipush 3
      // 461: bipush 2
      // 462: ishr
      // 463: bipush 1
      // 464: dup
      // 465: pop2
      // 466: aload 0
      // 467: ldc2_w -419446950886675165
      // 46a: lload 1
      // 46b: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 470: aastore
      // 471: dup
      // 472: bipush 5
      // 473: bipush 2
      // 474: ishr
      // 475: dup
      // 476: dup
      // 477: pop2
      // 478: aload 0
      // 479: ldc2_w -426528622492452525
      // 47c: lload 1
      // 47d: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 482: aastore
      // 483: dup
      // 484: bipush 2
      // 485: bipush 1
      // 486: dup
      // 487: pop2
      // 488: aload 0
      // 489: ldc2_w -427435204830514713
      // 48c: lload 1
      // 48d: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 492: aastore
      // 493: dup
      // 494: bipush 3
      // 495: bipush 1
      // 496: dup
      // 497: pop2
      // 498: aload 0
      // 499: ldc2_w -423538747923331780
      // 49c: lload 1
      // 49d: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a2: aastore
      // 4a3: dup
      // 4a4: bipush 4
      // 4a5: bipush 1
      // 4a6: dup
      // 4a7: pop2
      // 4a8: aload 0
      // 4a9: ldc2_w -427596926592233887
      // 4ac: lload 1
      // 4ad: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b2: aastore
      // 4b3: dup
      // 4b4: bipush 5
      // 4b5: bipush 1
      // 4b6: dup
      // 4b7: pop2
      // 4b8: aload 0
      // 4b9: ldc2_w -419184645497292676
      // 4bc: lload 1
      // 4bd: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c2: aastore
      // 4c3: dup
      // 4c4: sipush 17233
      // 4c7: ldc2_w 3228417639937636359
      // 4ca: lload 1
      // 4cb: lxor
      // 4cc: invokedynamic d (IJ)I bsm=org/rusherhack/client/impl/Module_76BBAF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d1: bipush 1
      // 4d2: dup
      // 4d3: pop2
      // 4d4: aload 0
      // 4d5: ldc2_w -422623848552079631
      // 4d8: lload 1
      // 4d9: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4de: aastore
      // 4df: dup
      // 4e0: sipush 29687
      // 4e3: ldc2_w 2871650251728373924
      // 4e6: lload 1
      // 4e7: lxor
      // 4e8: invokedynamic d (IJ)I bsm=org/rusherhack/client/impl/Module_76BBAF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ed: bipush 1
      // 4ee: dup
      // 4ef: pop2
      // 4f0: aload 0
      // 4f1: ldc2_w -423928884689513875
      // 4f4: lload 1
      // 4f5: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fa: aastore
      // 4fb: dup
      // 4fc: sipush 27677
      // 4ff: ldc2_w 447442913474500428
      // 502: lload 1
      // 503: lxor
      // 504: invokedynamic d (IJ)I bsm=org/rusherhack/client/impl/Module_76BBAF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 509: bipush 1
      // 50a: dup
      // 50b: pop2
      // 50c: aload 0
      // 50d: ldc2_w -421971149728452741
      // 510: lload 1
      // 511: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 516: aastore
      // 517: dup
      // 518: sipush 28176
      // 51b: ldc2_w 8598353617381643591
      // 51e: lload 1
      // 51f: lxor
      // 520: invokedynamic d (IJ)I bsm=org/rusherhack/client/impl/Module_76BBAF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 525: bipush 1
      // 526: dup
      // 527: pop2
      // 528: aload 0
      // 529: ldc2_w -418972223770433003
      // 52c: lload 1
      // 52d: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 532: aastore
      // 533: aload 3
      // 534: ifnull 585
      // 537: ldc2_w -419805995874815865
      // 53a: lload 1
      // 53b: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 540: ldc2_w -424974607473735692
      // 543: lload 1
      // 544: pop2
      // 545: pop2
      // 546: getstatic org/rusherhack/client/џ.Ƴ Z
      // 549: ifeq 58e
      // 54c: goto 559
      // 54f: ldc2_w -424716276927706759
      // 552: lload 1
      // 553: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 558: athrow
      // 559: aload 0
      // 55a: bipush 4
      // 55b: bipush 5
      // 55c: ixor
      // 55d: dup
      // 55e: dup
      // 55f: pop2
      // 560: anewarray 328
      // 563: bipush 1
      // 564: dup
      // 565: pop2
      // 566: dup
      // 567: bipush 2
      // 568: bipush 5
      // 569: iand
      // 56a: bipush 1
      // 56b: dup
      // 56c: pop2
      // 56d: aload 0
      // 56e: ldc2_w -427323779832228546
      // 571: lload 1
      // 572: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 577: aastore
      // 578: goto 585
      // 57b: ldc2_w -424716276927706759
      // 57e: lload 1
      // 57f: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 584: athrow
      // 585: ldc2_w -419805995874815865
      // 588: lload 1
      // 589: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58e: return
   }

   private HashMap<class_2338, class_3965> ԑ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_76BBAF.a J
      // 003: ldc2_w 47764068876376
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 6
      // 00b: ldc2_w 6904353533996044558
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Ɛ.ʰ ()[Ljava/lang/String;
      // 014: new java/util/HashMap
      // 017: dup
      // 018: invokespecial java/util/HashMap.<init> ()V
      // 01b: astore 8
      // 01d: ldc2_w 6908849434953980818
      // 020: lload 1
      // 021: pop2
      // 022: pop2
      // 023: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 026: ldc2_w 6910327901021788370
      // 029: lload 1
      // 02a: invokedynamic U (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: ldc2_w 6912192782494179673
      // 032: lload 1
      // 033: invokedynamic S (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: aload 6
      // 03a: ldc2_w 6912080293750398123
      // 03d: lload 1
      // 03e: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: ldc2_w 6911914360892466702
      // 046: lload 1
      // 047: pop2
      // 048: pop2
      // 049: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 04c: checkcast java/lang/Float
      // 04f: ldc2_w 6910971903679751274
      // 052: lload 1
      // 053: pop2
      // 054: pop2
      // 055: invokevirtual java/lang/Float.floatValue ()F
      // 058: ldc2_w 6912753741177479381
      // 05b: lload 1
      // 05c: pop2
      // 05d: pop2
      // 05e: checkcast net/minecraft/class_2382
      // 061: invokestatic org/rusherhack/client/api/utils/WorldUtils.getSphere (Lnet/minecraft/class_2382;F)Ljava/util/List;
      // 064: ldc2_w 6911642616197711838
      // 067: lload 1
      // 068: pop2
      // 069: pop2
      // 06a: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 06f: astore 5
      // 071: astore 3
      // 072: aload 5
      // 074: ldc2_w 6905121451286027228
      // 077: lload 1
      // 078: pop2
      // 079: pop2
      // 07a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 07f: ifeq 3ec
      // 082: aload 5
      // 084: ldc2_w 6905245671514929143
      // 087: lload 1
      // 088: pop2
      // 089: pop2
      // 08a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 08f: checkcast net/minecraft/class_2338
      // 092: astore 0
      // 093: ldc2_w 6908849434953980818
      // 096: lload 1
      // 097: pop2
      // 098: pop2
      // 099: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 09c: ldc2_w 6911725282001631268
      // 09f: lload 1
      // 0a0: invokedynamic U (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: aload 0
      // 0a6: ldc2_w 6904386850680065822
      // 0a9: lload 1
      // 0aa: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: astore 7
      // 0b1: ldc2_w 6908849434953980818
      // 0b4: lload 1
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ba: ldc2_w 6911725282001631268
      // 0bd: lload 1
      // 0be: invokedynamic U (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: aload 0
      // 0c4: ldc2_w 6910738140446389788
      // 0c7: lload 1
      // 0c8: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_3610; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: astore 4
      // 0cf: aload 7
      // 0d1: ldc2_w 6905577955269828955
      // 0d4: lload 1
      // 0d5: invokedynamic S (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: astore 9
      // 0dc: aload 4
      // 0de: ldc2_w 6905788791363257232
      // 0e1: lload 1
      // 0e2: invokedynamic S (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: ifeq 072
      // 0ea: aload 7
      // 0ec: ldc2_w 6910437872560446560
      // 0ef: lload 1
      // 0f0: invokedynamic S (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: aload 3
      // 0f6: ifnull 07f
      // 0f9: aload 3
      // 0fa: ifnull 129
      // 0fd: ifne 11c
      // 100: goto 10d
      // 103: ldc2_w 6909389164036320385
      // 106: lload 1
      // 107: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: athrow
      // 10d: aload 5
      // 10f: goto 074
      // 112: ldc2_w 6909389164036320385
      // 115: lload 1
      // 116: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: athrow
      // 11c: aload 0
      // 11d: ldc2_w 6909924577148210094
      // 120: lload 1
      // 121: pop2
      // 122: pop2
      // 123: checkcast net/minecraft/class_2338
      // 126: invokestatic org/rusherhack/client/api/utils/WorldUtils.checkCollision (Lnet/minecraft/class_2338;)Z
      // 129: aload 3
      // 12a: ifnull 160
      // 12d: ifne 14c
      // 130: goto 13d
      // 133: ldc2_w 6909389164036320385
      // 136: lload 1
      // 137: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: athrow
      // 13d: aload 5
      // 13f: goto 074
      // 142: ldc2_w 6909389164036320385
      // 145: lload 1
      // 146: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: athrow
      // 14c: aload 4
      // 14e: ldc2_w 6911480029316839947
      // 151: lload 1
      // 152: pop2
      // 153: pop2
      // 154: getstatic net/minecraft/class_3486.field_15517 Lnet/minecraft/class_6862;
      // 157: ldc2_w 6909192143222026076
      // 15a: lload 1
      // 15b: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: aload 3
      // 161: ifnull 236
      // 164: ifeq 222
      // 167: goto 174
      // 16a: ldc2_w 6909389164036320385
      // 16d: lload 1
      // 16e: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: athrow
      // 174: aload 6
      // 176: ldc2_w 6910185326736144277
      // 179: lload 1
      // 17a: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: ldc2_w 6911914360892466702
      // 182: lload 1
      // 183: pop2
      // 184: pop2
      // 185: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 188: checkcast java/lang/Boolean
      // 18b: ldc2_w 6907342360109773902
      // 18e: lload 1
      // 18f: pop2
      // 190: pop2
      // 191: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 194: aload 3
      // 195: ifnull 1e4
      // 198: goto 1a5
      // 19b: ldc2_w 6909389164036320385
      // 19e: lload 1
      // 19f: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: athrow
      // 1a5: ifne 1c4
      // 1a8: goto 1b5
      // 1ab: ldc2_w 6909389164036320385
      // 1ae: lload 1
      // 1af: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: athrow
      // 1b5: aload 5
      // 1b7: goto 074
      // 1ba: ldc2_w 6909389164036320385
      // 1bd: lload 1
      // 1be: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: athrow
      // 1c4: aload 6
      // 1c6: ldc2_w 6906495472540774445
      // 1c9: lload 1
      // 1ca: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: ldc2_w 6911914360892466702
      // 1d2: lload 1
      // 1d3: pop2
      // 1d4: pop2
      // 1d5: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1d8: checkcast java/lang/Boolean
      // 1db: ldc2_w 6907342360109773902
      // 1de: lload 1
      // 1df: pop2
      // 1e0: pop2
      // 1e1: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1e4: aload 3
      // 1e5: ifnull 236
      // 1e8: ifne 222
      // 1eb: goto 1f8
      // 1ee: ldc2_w 6909389164036320385
      // 1f1: lload 1
      // 1f2: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: athrow
      // 1f8: aload 9
      // 1fa: ldc2_w 6906459442599530217
      // 1fd: lload 1
      // 1fe: invokedynamic h (JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 203: if_acmpne 222
      // 206: goto 213
      // 209: ldc2_w 6909389164036320385
      // 20c: lload 1
      // 20d: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 212: athrow
      // 213: aload 5
      // 215: goto 074
      // 218: ldc2_w 6909389164036320385
      // 21b: lload 1
      // 21c: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: athrow
      // 222: aload 4
      // 224: ldc2_w 6906849003560334511
      // 227: lload 1
      // 228: pop2
      // 229: pop2
      // 22a: getstatic net/minecraft/class_3486.field_15518 Lnet/minecraft/class_6862;
      // 22d: ldc2_w 6909192143222026076
      // 230: lload 1
      // 231: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 236: aload 3
      // 237: ifnull 2ac
      // 23a: ifeq 29a
      // 23d: goto 24a
      // 240: ldc2_w 6909389164036320385
      // 243: lload 1
      // 244: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: athrow
      // 24a: aload 6
      // 24c: ldc2_w 6907630554301876867
      // 24f: lload 1
      // 250: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 255: ldc2_w 6911914360892466702
      // 258: lload 1
      // 259: pop2
      // 25a: pop2
      // 25b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 25e: checkcast java/lang/Boolean
      // 261: ldc2_w 6907342360109773902
      // 264: lload 1
      // 265: pop2
      // 266: pop2
      // 267: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 26a: aload 3
      // 26b: ifnull 2ac
      // 26e: goto 27b
      // 271: ldc2_w 6909389164036320385
      // 274: lload 1
      // 275: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: athrow
      // 27b: ifne 29a
      // 27e: goto 28b
      // 281: ldc2_w 6909389164036320385
      // 284: lload 1
      // 285: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28a: athrow
      // 28b: aload 5
      // 28d: goto 074
      // 290: ldc2_w 6909389164036320385
      // 293: lload 1
      // 294: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 299: athrow
      // 29a: ldc2_w 6912127005601910046
      // 29d: lload 1
      // 29e: invokedynamic h (JJ)Lorg/rusherhack/client/impl/Module_E4D625; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a3: ldc2_w 6912846555802229434
      // 2a6: lload 1
      // 2a7: pop2
      // 2a8: pop2
      // 2a9: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 2ac: ifeq 358
      // 2af: ldc2_w 6908849434953980818
      // 2b2: lload 1
      // 2b3: pop2
      // 2b4: pop2
      // 2b5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2b8: ldc2_w 6910327901021788370
      // 2bb: lload 1
      // 2bc: invokedynamic U (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c1: ldc2_w 6911420226529568040
      // 2c4: lload 1
      // 2c5: invokedynamic S (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ca: aload 0
      // 2cb: ldc2_w 6906689486387699270
      // 2ce: lload 1
      // 2cf: pop2
      // 2d0: pop2
      // 2d1: invokevirtual net/minecraft/class_2382.method_10263 ()I
      // 2d4: i2d
      // 2d5: aload 0
      // 2d6: ldc2_w 6912728130750057283
      // 2d9: lload 1
      // 2da: pop2
      // 2db: pop2
      // 2dc: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 2df: i2d
      // 2e0: aload 0
      // 2e1: ldc2_w 6910675428706668276
      // 2e4: lload 1
      // 2e5: pop2
      // 2e6: pop2
      // 2e7: invokevirtual net/minecraft/class_2382.method_10260 ()I
      // 2ea: i2d
      // 2eb: ldc2_w 6910829361694764588
      // 2ee: lload 1
      // 2ef: pop2
      // 2f0: pop2
      // 2f1: invokevirtual net/minecraft/class_243.method_1023 (DDD)Lnet/minecraft/class_243;
      // 2f4: dup
      // 2f5: astore 4
      // 2f7: ldc2_w 6911073756543321097
      // 2fa: lload 1
      // 2fb: pop2
      // 2fc: pop2
      // 2fd: getfield net/minecraft/class_243.field_1352 D
      // 300: aload 4
      // 302: ldc2_w 6907280382161560089
      // 305: lload 1
      // 306: pop2
      // 307: pop2
      // 308: getfield net/minecraft/class_243.field_1351 D
      // 30b: aload 4
      // 30d: ldc2_w 6904683824407332479
      // 310: lload 1
      // 311: pop2
      // 312: pop2
      // 313: getfield net/minecraft/class_243.field_1350 D
      // 316: ldc2_w 6905775692631018281
      // 319: lload 1
      // 31a: pop2
      // 31b: pop2
      // 31c: invokestatic net/minecraft/class_2350.method_10142 (DDD)Lnet/minecraft/class_2350;
      // 31f: ldc2_w 6905435176168901659
      // 322: lload 1
      // 323: pop2
      // 324: pop2
      // 325: invokevirtual net/minecraft/class_2350.method_10153 ()Lnet/minecraft/class_2350;
      // 328: astore 4
      // 32a: new net/minecraft/class_3965
      // 32d: dup
      // 32e: aload 0
      // 32f: aload 4
      // 331: bipush 5
      // 332: bipush 3
      // 333: ishr
      // 334: bipush 1
      // 335: dup
      // 336: pop2
      // 337: ldc2_w 6904223239623912112
      // 33a: lload 1
      // 33b: pop2
      // 33c: pop2
      // 33d: checkcast net/minecraft/class_2350
      // 340: checkcast net/minecraft/class_2338
      // 343: invokestatic org/rusherhack/client/ц.ҕ (Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;Z)Lnet/minecraft/class_243;
      // 346: aload 4
      // 348: aload 0
      // 349: bipush 3
      // 34a: bipush 4
      // 34b: iand
      // 34c: bipush 1
      // 34d: dup
      // 34e: pop2
      // 34f: invokespecial net/minecraft/class_3965.<init> (Lnet/minecraft/class_243;Lnet/minecraft/class_2350;Lnet/minecraft/class_2338;Z)V
      // 352: dup
      // 353: astore 7
      // 355: goto 3c6
      // 358: aload 0
      // 359: aload 6
      // 35b: ldc2_w 6905935590808706436
      // 35e: lload 1
      // 35f: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 364: ldc2_w 6911914360892466702
      // 367: lload 1
      // 368: pop2
      // 369: pop2
      // 36a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 36d: checkcast java/lang/Boolean
      // 370: ldc2_w 6907342360109773902
      // 373: lload 1
      // 374: pop2
      // 375: pop2
      // 376: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 379: aload 6
      // 37b: ldc2_w 6911003159127092121
      // 37e: lload 1
      // 37f: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 384: ldc2_w 6911914360892466702
      // 387: lload 1
      // 388: pop2
      // 389: pop2
      // 38a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 38d: checkcast java/lang/Boolean
      // 390: ldc2_w 6907342360109773902
      // 393: lload 1
      // 394: pop2
      // 395: pop2
      // 396: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 399: aload 6
      // 39b: ldc2_w 6912080293750398123
      // 39e: lload 1
      // 39f: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a4: ldc2_w 6911914360892466702
      // 3a7: lload 1
      // 3a8: pop2
      // 3a9: pop2
      // 3aa: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3ad: checkcast java/lang/Float
      // 3b0: ldc2_w 6910971903679751274
      // 3b3: lload 1
      // 3b4: pop2
      // 3b5: pop2
      // 3b6: invokevirtual java/lang/Float.floatValue ()F
      // 3b9: f2d
      // 3ba: ldc2_w 6906952981857912356
      // 3bd: lload 1
      // 3be: invokedynamic Ï (Ljava/lang/Object;ZZDJJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c3: dup
      // 3c4: astore 7
      // 3c6: ifnonnull 3d8
      // 3c9: aload 5
      // 3cb: goto 074
      // 3ce: ldc2_w 6909389164036320385
      // 3d1: lload 1
      // 3d2: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d7: athrow
      // 3d8: aload 8
      // 3da: aload 0
      // 3db: aload 7
      // 3dd: ldc2_w 6905907044776555577
      // 3e0: lload 1
      // 3e1: pop2
      // 3e2: pop2
      // 3e3: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 3e6: pop
      // 3e7: aload 5
      // 3e9: goto 074
      // 3ec: aload 8
      // 3ee: areturn
   }

   @Subscribe
   private void ԛ(EventRender3D var1) {
      long var2 = a ^ 95610718322824L;
      long var10000 = -6989220000062975522L;
      String[] var4 = Ɛ.ʰ();
      Module_76BBAF var5 = this;

      try {
         BooleanSetting var12 = e<"U">(var5, -6987350889004527811L, var2);
         long var10001 = -6972573910804568354L;
         Boolean var13 = (Boolean)var12.getValue();
         var10001 = -6986293849318148962L;
         if (!var13) {
            return;
         }
      } catch (class_151 var9) {
         throw e<"Ï">(var9, -6975115589510648751L, var2);
      }

      long var18 = -6973128264251551560L;
      IRenderer3D var10 = var1.getRenderer();
      long var10004 = -6986944636099777789L;
      class_4587 var10003 = var1.getMatrixStack();
      var10004 = -6989092610910955140L;
      var10.begin(var10003);
      class_2338 var11 = e<"U">(this, -6974011476615806444L, var2);
      HashMap var14 = e<"U">(this, -6989556184404646852L, var2);
      var18 = -6972744386736164284L;
      Set var15 = var14.keySet();
      var18 = -6988477297038554431L;
      Iterator var6;
      Iterator var16 = var6 = var15.iterator();

      while (true) {
         var18 = -6988576282557965556L;
         if (!var16.hasNext()) {
            var18 = -6972230566870759904L;
            var10.end();
            break;
         }

         var18 = -6988423477362444505L;
         class_2338 var7 = (class_2338)var6.next();

         try {
            if (var4 == null) {
               break;
            }

            var16 = var6;
            long var10005 = -6972143575570897473L;
            boolean var24 = var7.equals(var11);
            int var26 = 2 ^ 3;
            int var10006 = 2 ^ 3;
            ColorSetting var27 = e<"U">(var5, -6987456817496143431L, var2);
            long var29 = -6986473249995430649L;
            int var28 = var27.getValueRGB();
            long var30 = -6988889364771114364L;
            var10.drawBox(var7, var24, (boolean)var26, (int)((class_2338)var28));
         } catch (class_151 var8) {
            throw e<"Ï">(var8, -6975115589510648751L, var2);
         }
      }
   }

   @Subscribe
   private void ų(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_76BBAF.a J
      // 003: ldc2_w 19045286225258
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -4980124840274758596
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Ɛ.ʰ ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: dup
      // 019: dup_x1
      // 01a: ldc2_w -4981633936433770288
      // 01d: lload 2
      // 01e: invokedynamic S (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: ldc2_w -4980317040107650594
      // 026: lload 2
      // 027: invokedynamic ¢ (Ljava/lang/Object;Ljava/util/HashMap;JJ)V bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: ldc2_w -4980317040107650594
      // 02f: lload 2
      // 030: invokedynamic U (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: ldc2_w -4981177109255040623
      // 038: lload 2
      // 039: pop2
      // 03a: pop2
      // 03b: invokevirtual java/util/HashMap.isEmpty ()Z
      // 03e: aload 4
      // 040: ifnull 0b9
      // 043: ifeq 074
      // 046: goto 053
      // 049: ldc2_w -4985151682946037325
      // 04c: lload 2
      // 04d: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: athrow
      // 053: aconst_null
      // 054: aload 1
      // 055: dup_x1
      // 056: aconst_null
      // 057: ldc2_w -4984057465618077706
      // 05a: lload 2
      // 05b: invokedynamic ¢ (Ljava/lang/Object;Lnet/minecraft/class_2338;JJ)V bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: ldc2_w -4984304053371935943
      // 063: lload 2
      // 064: invokedynamic ¢ (Ljava/lang/Object;Lnet/minecraft/class_3965;JJ)V bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: return
      // 06a: ldc2_w -4985151682946037325
      // 06d: lload 2
      // 06e: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: athrow
      // 074: aload 1
      // 075: aload 4
      // 077: ifnull 2c2
      // 07a: dup
      // 07b: ldc2_w -4978393865666831244
      // 07e: lload 2
      // 07f: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: swap
      // 085: ldc2_w -4982311815741509331
      // 088: lload 2
      // 089: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: ldc2_w -4981483256039587012
      // 091: lload 2
      // 092: pop2
      // 093: pop2
      // 094: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 097: checkcast java/lang/Integer
      // 09a: ldc2_w -4983385937669749601
      // 09d: lload 2
      // 09e: pop2
      // 09f: pop2
      // 0a0: invokevirtual java/lang/Integer.intValue ()I
      // 0a3: ldc2_w -4978468471089470501
      // 0a6: lload 2
      // 0a7: pop2
      // 0a8: pop2
      // 0a9: invokevirtual org/rusherhack/core/utils/Timer.ticksPassed (I)Z
      // 0ac: goto 0b9
      // 0af: ldc2_w -4985151682946037325
      // 0b2: lload 2
      // 0b3: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: athrow
      // 0b9: ifeq 2c1
      // 0bc: aconst_null
      // 0bd: astore 0
      // 0be: aconst_null
      // 0bf: astore 5
      // 0c1: aload 1
      // 0c2: ldc2_w -4980317040107650594
      // 0c5: lload 2
      // 0c6: invokedynamic U (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: ldc2_w -4982978884255784399
      // 0ce: lload 2
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: invokevirtual java/util/HashMap.entrySet ()Ljava/util/Set;
      // 0d4: ldc2_w -4980498177791578333
      // 0d7: lload 2
      // 0d8: pop2
      // 0d9: pop2
      // 0da: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 0df: astore 8
      // 0e1: aload 8
      // 0e3: ldc2_w -4980469628795109650
      // 0e6: lload 2
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0ee: ifeq 2aa
      // 0f1: aload 8
      // 0f3: ldc2_w -4979179668492152123
      // 0f6: lload 2
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0fe: checkcast java/util/Map$Entry
      // 101: dup
      // 102: astore 7
      // 104: ldc2_w -4983453215034389820
      // 107: lload 2
      // 108: pop2
      // 109: pop2
      // 10a: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 10f: checkcast net/minecraft/class_2338
      // 112: astore 6
      // 114: aload 7
      // 116: ldc2_w -4978908311438295057
      // 119: lload 2
      // 11a: pop2
      // 11b: pop2
      // 11c: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 121: checkcast net/minecraft/class_3965
      // 124: astore 9
      // 126: aload 4
      // 128: ifnull 2c1
      // 12b: aload 0
      // 12c: aload 4
      // 12e: ifnull 16d
      // 131: goto 13e
      // 134: ldc2_w -4985151682946037325
      // 137: lload 2
      // 138: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: athrow
      // 13e: ifnonnull 15a
      // 141: goto 14e
      // 144: ldc2_w -4985151682946037325
      // 147: lload 2
      // 148: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: athrow
      // 14e: aload 6
      // 150: astore 0
      // 151: aload 9
      // 153: astore 5
      // 155: aload 8
      // 157: goto 0e3
      // 15a: aload 1
      // 15b: ldc2_w -4978756844178821655
      // 15e: lload 2
      // 15f: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: ldc2_w -4981483256039587012
      // 167: lload 2
      // 168: pop2
      // 169: pop2
      // 16a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 16d: checkcast org/rusherhack/client/impl/Enum_3F5898
      // 170: ldc2_w -4982227262074375860
      // 173: lload 2
      // 174: invokedynamic S (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: tableswitch 300 0 2 27 196 251
      // 194: ldc2_w -4984618550665019744
      // 197: lload 2
      // 198: pop2
      // 199: pop2
      // 19a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 19d: goto 1aa
      // 1a0: ldc2_w -4985151682946037325
      // 1a3: lload 2
      // 1a4: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: athrow
      // 1aa: bipush 0
      // 1ab: ifne 271
      // 1ae: ldc2_w -4984270103404003872
      // 1b1: lload 2
      // 1b2: invokedynamic U (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: aload 6
      // 1b9: ldc2_w -4977806502635062412
      // 1bc: lload 2
      // 1bd: pop2
      // 1be: pop2
      // 1bf: invokevirtual net/minecraft/class_2382.method_10263 ()I
      // 1c2: i2d
      // 1c3: aload 6
      // 1c5: ldc2_w -4981883067822248335
      // 1c8: lload 2
      // 1c9: pop2
      // 1ca: pop2
      // 1cb: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 1ce: i2d
      // 1cf: aload 6
      // 1d1: ldc2_w -4983905259491808314
      // 1d4: lload 2
      // 1d5: pop2
      // 1d6: pop2
      // 1d7: invokevirtual net/minecraft/class_2382.method_10260 ()I
      // 1da: i2d
      // 1db: ldc2_w -4982051264747823516
      // 1de: lload 2
      // 1df: invokedynamic S (Ljava/lang/Object;DDDJJ)D bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: ldc2_w -4984618550665019744
      // 1e7: lload 2
      // 1e8: pop2
      // 1e9: pop2
      // 1ea: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1ed: ldc2_w -4984270103404003872
      // 1f0: lload 2
      // 1f1: invokedynamic U (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: aload 0
      // 1f7: ldc2_w -4977806502635062412
      // 1fa: lload 2
      // 1fb: pop2
      // 1fc: pop2
      // 1fd: invokevirtual net/minecraft/class_2382.method_10263 ()I
      // 200: i2d
      // 201: aload 0
      // 202: ldc2_w -4981883067822248335
      // 205: lload 2
      // 206: pop2
      // 207: pop2
      // 208: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 20b: i2d
      // 20c: aload 0
      // 20d: ldc2_w -4983905259491808314
      // 210: lload 2
      // 211: pop2
      // 212: pop2
      // 213: invokevirtual net/minecraft/class_2382.method_10260 ()I
      // 216: i2d
      // 217: ldc2_w -4982051264747823516
      // 21a: lload 2
      // 21b: invokedynamic S (Ljava/lang/Object;DDDJJ)D bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 220: dcmpl
      // 221: ifle 0e1
      // 224: goto 231
      // 227: ldc2_w -4985151682946037325
      // 22a: lload 2
      // 22b: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: athrow
      // 231: aload 6
      // 233: astore 0
      // 234: aload 9
      // 236: astore 5
      // 238: aload 4
      // 23a: ifnonnull 0e1
      // 23d: aload 6
      // 23f: aload 4
      // 241: ifnull 269
      // 244: ldc2_w -4981883067822248335
      // 247: lload 2
      // 248: pop2
      // 249: pop2
      // 24a: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 24d: aload 0
      // 24e: ldc2_w -4981883067822248335
      // 251: lload 2
      // 252: pop2
      // 253: pop2
      // 254: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 257: if_icmpge 0e1
      // 25a: goto 267
      // 25d: ldc2_w -4985151682946037325
      // 260: lload 2
      // 261: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 266: athrow
      // 267: aload 6
      // 269: astore 0
      // 26a: aload 9
      // 26c: astore 5
      // 26e: goto 0e1
      // 271: goto 1aa
      // 274: aload 6
      // 276: aload 4
      // 278: ifnull 2a0
      // 27b: ldc2_w -4981883067822248335
      // 27e: lload 2
      // 27f: pop2
      // 280: pop2
      // 281: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 284: aload 0
      // 285: ldc2_w -4981883067822248335
      // 288: lload 2
      // 289: pop2
      // 28a: pop2
      // 28b: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 28e: if_icmple 0e1
      // 291: goto 29e
      // 294: ldc2_w -4985151682946037325
      // 297: lload 2
      // 298: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29d: athrow
      // 29e: aload 6
      // 2a0: astore 0
      // 2a1: aload 9
      // 2a3: astore 5
      // 2a5: aload 4
      // 2a7: ifnonnull 0e1
      // 2aa: aload 1
      // 2ab: aload 5
      // 2ad: aload 1
      // 2ae: aload 0
      // 2af: ldc2_w -4984057465618077706
      // 2b2: lload 2
      // 2b3: invokedynamic ¢ (Ljava/lang/Object;Lnet/minecraft/class_2338;JJ)V bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b8: ldc2_w -4984304053371935943
      // 2bb: lload 2
      // 2bc: invokedynamic ¢ (Ljava/lang/Object;Lnet/minecraft/class_3965;JJ)V bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c1: aload 1
      // 2c2: ldc2_w -4984304053371935943
      // 2c5: lload 2
      // 2c6: invokedynamic U (Ljava/lang/Object;JJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cb: ifnonnull 2d9
      // 2ce: return
      // 2cf: ldc2_w -4985151682946037325
      // 2d2: lload 2
      // 2d3: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d8: athrow
      // 2d9: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_76BBAF.lambda$onUpdate$0 (Lnet/minecraft/class_1799;)Z, (Lnet/minecraft/class_1799;)Z ]
      // 2de: ldc2_w -4980657077928687058
      // 2e1: lload 2
      // 2e2: pop2
      // 2e3: pop2
      // 2e4: checkcast java/util/function/Predicate
      // 2e7: invokestatic org/rusherhack/client/api/utils/InventoryUtils.findItemHotbar (Ljava/util/function/Predicate;)I
      // 2ea: dup
      // 2eb: istore 0
      // 2ec: aload 4
      // 2ee: ifnull 319
      // 2f1: bipush -1
      // 2f2: bipush 1
      // 2f3: dup
      // 2f4: pop2
      // 2f5: if_icmpne 310
      // 2f8: goto 305
      // 2fb: ldc2_w -4985151682946037325
      // 2fe: lload 2
      // 2ff: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 304: athrow
      // 305: return
      // 306: ldc2_w -4985151682946037325
      // 309: lload 2
      // 30a: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30f: athrow
      // 310: ldc2_w -4985454105475561666
      // 313: lload 2
      // 314: pop2
      // 315: pop2
      // 316: getstatic org/rusherhack/client/џ.Ƴ Z
      // 319: aload 4
      // 31b: ifnull 3d4
      // 31e: ifeq 38f
      // 321: goto 32e
      // 324: ldc2_w -4985151682946037325
      // 327: lload 2
      // 328: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32d: athrow
      // 32e: aload 1
      // 32f: ldc2_w -4982138465082698252
      // 332: lload 2
      // 333: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 338: ldc2_w -4981483256039587012
      // 33b: lload 2
      // 33c: pop2
      // 33d: pop2
      // 33e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 341: checkcast java/lang/Boolean
      // 344: ldc2_w -4978178098814578308
      // 347: lload 2
      // 348: pop2
      // 349: pop2
      // 34a: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 34d: aload 4
      // 34f: ifnull 3d4
      // 352: goto 35f
      // 355: ldc2_w -4985151682946037325
      // 358: lload 2
      // 359: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35e: athrow
      // 35f: ifeq 38f
      // 362: goto 36f
      // 365: ldc2_w -4985151682946037325
      // 368: lload 2
      // 369: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36e: athrow
      // 36f: aload 1
      // 370: ldc2_w -4983586252549934902
      // 373: lload 2
      // 374: pop2
      // 375: pop2
      // 376: invokestatic java/lang/System.currentTimeMillis ()J
      // 379: ldc2_w -4982554884227208677
      // 37c: lload 2
      // 37d: invokedynamic ¢ (Ljava/lang/Object;JJJ)V bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 382: goto 38f
      // 385: ldc2_w -4985151682946037325
      // 388: lload 2
      // 389: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38e: athrow
      // 38f: aload 1
      // 390: dup
      // 391: aload 4
      // 393: ifnull 3da
      // 396: ldc2_w -4978393865666831244
      // 399: lload 2
      // 39a: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39f: swap
      // 3a0: ldc2_w -4982311815741509331
      // 3a3: lload 2
      // 3a4: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a9: ldc2_w -4981483256039587012
      // 3ac: lload 2
      // 3ad: pop2
      // 3ae: pop2
      // 3af: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3b2: checkcast java/lang/Integer
      // 3b5: ldc2_w -4983385937669749601
      // 3b8: lload 2
      // 3b9: pop2
      // 3ba: pop2
      // 3bb: invokevirtual java/lang/Integer.intValue ()I
      // 3be: ldc2_w -4978468471089470501
      // 3c1: lload 2
      // 3c2: pop2
      // 3c3: pop2
      // 3c4: invokevirtual org/rusherhack/core/utils/Timer.ticksPassed (I)Z
      // 3c7: goto 3d4
      // 3ca: ldc2_w -4985151682946037325
      // 3cd: lload 2
      // 3ce: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d3: athrow
      // 3d4: ifne 3d8
      // 3d7: return
      // 3d8: aload 1
      // 3d9: dup
      // 3da: dup_x1
      // 3db: ldc2_w -4984304053371935943
      // 3de: lload 2
      // 3df: invokedynamic U (Ljava/lang/Object;JJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e4: ldc2_w -4984558146915647298
      // 3e7: lload 2
      // 3e8: pop2
      // 3e9: pop2
      // 3ea: invokevirtual net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 3ed: astore 5
      // 3ef: ldc2_w -4984304053371935943
      // 3f2: lload 2
      // 3f3: invokedynamic U (Ljava/lang/Object;JJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f8: ldc2_w -4980166554411832333
      // 3fb: lload 2
      // 3fc: pop2
      // 3fd: pop2
      // 3fe: invokevirtual net/minecraft/class_3965.method_17780 ()Lnet/minecraft/class_2350;
      // 401: astore 8
      // 403: ldc2_w -4983938875886877194
      // 406: lload 2
      // 407: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40c: ldc2_w -4981483256039587012
      // 40f: lload 2
      // 410: pop2
      // 411: pop2
      // 412: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 415: checkcast java/lang/Boolean
      // 418: ldc2_w -4978178098814578308
      // 41b: lload 2
      // 41c: pop2
      // 41d: pop2
      // 41e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 421: aload 4
      // 423: ifnull 530
      // 426: ifeq 527
      // 429: goto 436
      // 42c: ldc2_w -4985151682946037325
      // 42f: lload 2
      // 430: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 435: athrow
      // 436: ldc2_w -4980617705914213106
      // 439: lload 2
      // 43a: pop2
      // 43b: pop2
      // 43c: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // 43f: dup
      // 440: astore 7
      // 442: aload 5
      // 444: aload 8
      // 446: aload 1
      // 447: ldc2_w -4981995867326166771
      // 44a: lload 2
      // 44b: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 450: ldc2_w -4981483256039587012
      // 453: lload 2
      // 454: pop2
      // 455: pop2
      // 456: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 459: checkcast java/lang/Float
      // 45c: ldc2_w -4982513399329488552
      // 45f: lload 2
      // 460: pop2
      // 461: pop2
      // 462: invokevirtual java/lang/Float.floatValue ()F
      // 465: ldc2_w -4985298862749555722
      // 468: lload 2
      // 469: pop2
      // 46a: pop2
      // 46b: checkcast net/minecraft/class_2350
      // 46e: checkcast net/minecraft/class_2338
      // 471: invokeinterface org/rusherhack/client/api/system/IRotationManager.updateRotation (Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;F)V 4
      // 476: ldc2_w -4981275027646732244
      // 479: lload 2
      // 47a: invokedynamic h (JJ)Lorg/rusherhack/client/impl/Module_E4D625; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47f: ldc2_w -4981711866188185720
      // 482: lload 2
      // 483: pop2
      // 484: pop2
      // 485: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 488: aload 4
      // 48a: ifnull 530
      // 48d: ifne 527
      // 490: goto 49d
      // 493: ldc2_w -4985151682946037325
      // 496: lload 2
      // 497: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49c: athrow
      // 49d: aload 7
      // 49f: aload 5
      // 4a1: aload 8
      // 4a3: ldc2_w -4985073128374234012
      // 4a6: lload 2
      // 4a7: pop2
      // 4a8: pop2
      // 4a9: checkcast net/minecraft/class_2350
      // 4ac: checkcast net/minecraft/class_2338
      // 4af: invokeinterface org/rusherhack/client/api/system/IRotationManager.isLookingAt (Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Z 3
      // 4b4: aload 4
      // 4b6: ifnull 530
      // 4b9: goto 4c6
      // 4bc: ldc2_w -4985151682946037325
      // 4bf: lload 2
      // 4c0: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c5: athrow
      // 4c6: ifne 527
      // 4c9: goto 4d6
      // 4cc: ldc2_w -4985151682946037325
      // 4cf: lload 2
      // 4d0: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d5: athrow
      // 4d6: aload 7
      // 4d8: aload 5
      // 4da: aload 8
      // 4dc: ldc2_w -4980813721149175974
      // 4df: lload 2
      // 4e0: pop2
      // 4e1: pop2
      // 4e2: checkcast net/minecraft/class_2350
      // 4e5: invokevirtual net/minecraft/class_2338.method_10093 (Lnet/minecraft/class_2350;)Lnet/minecraft/class_2338;
      // 4e8: aload 8
      // 4ea: ldc2_w -4978955241516553943
      // 4ed: lload 2
      // 4ee: pop2
      // 4ef: pop2
      // 4f0: invokevirtual net/minecraft/class_2350.method_10153 ()Lnet/minecraft/class_2350;
      // 4f3: ldc2_w -4985073128374234012
      // 4f6: lload 2
      // 4f7: pop2
      // 4f8: pop2
      // 4f9: checkcast net/minecraft/class_2350
      // 4fc: checkcast net/minecraft/class_2338
      // 4ff: invokeinterface org/rusherhack/client/api/system/IRotationManager.isLookingAt (Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Z 3
      // 504: aload 4
      // 506: ifnull 530
      // 509: goto 516
      // 50c: ldc2_w -4985151682946037325
      // 50f: lload 2
      // 510: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 515: athrow
      // 516: ifne 527
      // 519: goto 526
      // 51c: ldc2_w -4985151682946037325
      // 51f: lload 2
      // 520: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 525: athrow
      // 526: return
      // 527: ldc2_w -4980415804780069933
      // 52a: lload 2
      // 52b: pop2
      // 52c: pop2
      // 52d: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 530: istore 7
      // 532: aload 1
      // 533: ldc2_w -4978520590427382213
      // 536: lload 2
      // 537: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53c: ldc2_w -4981483256039587012
      // 53f: lload 2
      // 540: pop2
      // 541: pop2
      // 542: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 545: checkcast java/lang/Boolean
      // 548: ldc2_w -4978178098814578308
      // 54b: lload 2
      // 54c: pop2
      // 54d: pop2
      // 54e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 551: aload 4
      // 553: ifnull 61c
      // 556: ifeq 5c6
      // 559: goto 566
      // 55c: ldc2_w -4985151682946037325
      // 55f: lload 2
      // 560: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 565: athrow
      // 566: ldc2_w -4984618550665019744
      // 569: lload 2
      // 56a: pop2
      // 56b: pop2
      // 56c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 56f: ldc2_w -4984270103404003872
      // 572: lload 2
      // 573: invokedynamic U (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 578: ldc2_w -4984925998556359472
      // 57b: lload 2
      // 57c: invokedynamic S (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 581: ldc2_w -4983670813310528490
      // 584: lload 2
      // 585: invokedynamic S (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58a: instanceof net/minecraft/class_1747
      // 58d: aload 4
      // 58f: ifnull 61c
      // 592: goto 59f
      // 595: ldc2_w -4985151682946037325
      // 598: lload 2
      // 599: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59e: athrow
      // 59f: ifne 5c6
      // 5a2: goto 5af
      // 5a5: ldc2_w -4985151682946037325
      // 5a8: lload 2
      // 5a9: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ae: athrow
      // 5af: iload 0
      // 5b0: ldc2_w -4976867839739967177
      // 5b3: lload 2
      // 5b4: pop2
      // 5b5: pop2
      // 5b6: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 5b9: goto 5c6
      // 5bc: ldc2_w -4985151682946037325
      // 5bf: lload 2
      // 5c0: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c5: athrow
      // 5c6: aload 1
      // 5c7: ldc2_w -4984304053371935943
      // 5ca: lload 2
      // 5cb: invokedynamic U (Ljava/lang/Object;JJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d0: ldc2_w -4978147311362016091
      // 5d3: lload 2
      // 5d4: pop2
      // 5d5: pop2
      // 5d6: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 5d9: bipush 3
      // 5da: bipush 1
      // 5db: ishr
      // 5dc: dup
      // 5dd: dup
      // 5de: pop2
      // 5df: ldc2_w -4978065558488724004
      // 5e2: lload 2
      // 5e3: invokedynamic Ï (Ljava/lang/Object;Ljava/lang/Object;ZJJ)Z bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e8: iload 7
      // 5ea: ldc2_w -4976867839739967177
      // 5ed: lload 2
      // 5ee: pop2
      // 5ef: pop2
      // 5f0: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 5f3: aconst_null
      // 5f4: aload 1
      // 5f5: dup_x1
      // 5f6: dup_x2
      // 5f7: aconst_null
      // 5f8: ldc2_w -4984304053371935943
      // 5fb: lload 2
      // 5fc: invokedynamic ¢ (Ljava/lang/Object;Lnet/minecraft/class_3965;JJ)V bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 601: ldc2_w -4984057465618077706
      // 604: lload 2
      // 605: invokedynamic ¢ (Ljava/lang/Object;Lnet/minecraft/class_2338;JJ)V bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60a: ldc2_w -4978393865666831244
      // 60d: lload 2
      // 60e: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/impl/Module_76BBAF.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 613: ldc2_w -4980715605233579834
      // 616: lload 2
      // 617: pop2
      // 618: pop2
      // 619: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 61c: pop
      // 61d: return
   }

   @Subscribe
   private void ƺ(EventBaritoneControl var1) {
      long var2 = a ^ 7243861540134L;
      EventBaritoneControl var5 = var1;
      Module_76BBAF var6 = this;

      try {
         long var7 = -6729880386707150714L;
         var7 = System.currentTimeMillis();
         long var10002 = -6731052407340273065L;
         if (var7 - var6.γ <= j) {
            int var9 = 5 >> 2;
            int var10003 = 5 >> 2;
            var10002 = -6731214546292468999L;
            var5.setCancelled((boolean)var9);
         }
      } catch (class_151 var4) {
         long var10001 = -6729159388981784065L;
         throw a(var4);
      }
   }

   static {
      b();
      long var16 = a ^ 92592747359405L;
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var16 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)((int)(var16 << var19 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var25 = new String[16];
      int var23 = 0;
      String var22 = "¬\u001e/\u007f8\u0014\u0013Úõ+YªÎùõuB7NÜÂ¾@\u001fJvý\u008bf\u0018\u0084\u0088\u0010Z \u000e$©\u0087\u0094\u0005\u008eÇI¥Ù¡\u001d\u0000\u00180^\u0094ê\u0090w\u009f\u001e`\u0089Ä§^\u008e\u0092\u0096TãÝ\u0087À¶â\u001d »á+ÞÚæsÃ\u001aÈV\u008e ¥\u0011 ®\u007fü\u001fÓK\u0017Ïñ\u0093Ï\u009bË E©Pÿ\u0017\u0003\u009fu\u0098\u0098bgº?\u0098\u0098m\u0016Ô6\u0011\u001atè«æT\u0004\n\u0099\u0090ü×¼DeD\u0018^:¡\u0000f\u001fÒd1ìà®We\u008a\u0016\u0080qÌ\u0096|>SÙ \u009bÁ¾h¸~\u0083IÔ4¥Y¿\u0000\u0016Ñ\f73\u001c\u0010U\u0082Ùqù\u0096\u0004N×»µÂt`^#\u0018DRT\u001aU½\u001cºËN$\u0093#é¤&àÑ\u000bÉÜÕ\u0098s\u0010nô4\u0001Åù=\u0094¨Ã\u0090ù«¾©f\u0010<c$Hú¬{Gb1\u001a[¡ñÁ·\u0010Ê6ö\t\u0088I` öNì\u00863Æ_Ø\u0010jÇÂÎ'U\u009bþP\u0001Lþ,÷ÏM\u0010³Õ;,°fHô\u0000Q*O ¬Öû\u0010î!º\u0017;\u0015i¾N´\u008aZyh\u0086\u009c\u0018\\nËÌäNæ%>\f¿udºwE3+àa\u0011©º0";
      int var24 = "¬\u001e/\u007f8\u0014\u0013Úõ+YªÎùõuB7NÜÂ¾@\u001fJvý\u008bf\u0018\u0084\u0088\u0010Z \u000e$©\u0087\u0094\u0005\u008eÇI¥Ù¡\u001d\u0000\u00180^\u0094ê\u0090w\u009f\u001e`\u0089Ä§^\u008e\u0092\u0096TãÝ\u0087À¶â\u001d »á+ÞÚæsÃ\u001aÈV\u008e ¥\u0011 ®\u007fü\u001fÓK\u0017Ïñ\u0093Ï\u009bË E©Pÿ\u0017\u0003\u009fu\u0098\u0098bgº?\u0098\u0098m\u0016Ô6\u0011\u001atè«æT\u0004\n\u0099\u0090ü×¼DeD\u0018^:¡\u0000f\u001fÒd1ìà®We\u008a\u0016\u0080qÌ\u0096|>SÙ \u009bÁ¾h¸~\u0083IÔ4¥Y¿\u0000\u0016Ñ\f73\u001c\u0010U\u0082Ùqù\u0096\u0004N×»µÂt`^#\u0018DRT\u001aU½\u001cºËN$\u0093#é¤&àÑ\u000bÉÜÕ\u0098s\u0010nô4\u0001Åù=\u0094¨Ã\u0090ù«¾©f\u0010<c$Hú¬{Gb1\u001a[¡ñÁ·\u0010Ê6ö\t\u0088I` öNì\u00863Æ_Ø\u0010jÇÂÎ'U\u009bþP\u0001Lþ,÷ÏM\u0010³Õ;,°fHô\u0000Q*O ¬Öû\u0010î!º\u0017;\u0015i¾N´\u008aZyh\u0086\u009c\u0018\\nËÌäNæ%>\f¿udºwE3+àa\u0011©º0"
         .length();
      char var21 = ' ';
      int var29 = -1;

      label64:
      while (true) {
         String var30 = var22.substring(++var29, var29 + var21);
         int var10001 = -1;

         while (true) {
            byte[] var26 = var18.doFinal(var30.getBytes("ISO-8859-1"));
            String var43 = a(var26).intern();
            switch (var10001) {
               case 0:
                  var25[var23++] = var43;
                  if ((var29 += var21) >= var24) {
                     b = var25;
                     c = new String[16];
                     i = new HashMap(13);
                     Cipher var5;
                     var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var16 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var6 = 1; var6 < 8; var6++) {
                        var10003[var6] = (byte)((int)(var16 << var6 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var11 = new long[7];
                     int var8 = 0;
                     String var9 = "tV÷K\u0098ÎÔá\u008erw\u0084`ì¨$|î\u009aB6µ\u0002ÀjómÒ5Øù\u001c01\u001b\u0006\u001b¥;\u001d";
                     int var10 = "tV÷K\u0098ÎÔá\u008erw\u0084`ì¨$|î\u009aB6µ\u0002ÀjómÒ5Øù\u001c01\u001b\u0006\u001b¥;\u001d".length();
                     byte var7 = 0;

                     label46:
                     while (true) {
                        var10001 = var7;
                        var7 += 8;
                        byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
                        long[] var33 = var11;
                        var10001 = var8++;
                        long var47 = ((long)var12[0] & 255L) << 56
                           | ((long)var12[1] & 255L) << 48
                           | ((long)var12[2] & 255L) << 40
                           | ((long)var12[3] & 255L) << 32
                           | ((long)var12[4] & 255L) << 24
                           | ((long)var12[5] & 255L) << 16
                           | ((long)var12[6] & 255L) << 8
                           | (long)var12[7] & 255L;
                        byte var52 = -1;

                        while (true) {
                           long var13 = var47;
                           byte[] var15 = var5.doFinal(
                              new byte[]{
                                 (byte)((int)(var13 >>> 56)),
                                 (byte)((int)(var13 >>> 48)),
                                 (byte)((int)(var13 >>> 40)),
                                 (byte)((int)(var13 >>> 32)),
                                 (byte)((int)(var13 >>> 24)),
                                 (byte)((int)(var13 >>> 16)),
                                 (byte)((int)(var13 >>> 8)),
                                 (byte)((int)var13)
                              }
                           );
                           long var55 = ((long)var15[0] & 255L) << 56
                              | ((long)var15[1] & 255L) << 48
                              | ((long)var15[2] & 255L) << 40
                              | ((long)var15[3] & 255L) << 32
                              | ((long)var15[4] & 255L) << 24
                              | ((long)var15[5] & 255L) << 16
                              | ((long)var15[6] & 255L) << 8
                              | (long)var15[7] & 255L;
                           switch (var52) {
                              case 0:
                                 var33[var10001] = var55;
                                 if (var7 >= var10) {
                                    f = var11;
                                    g = new Integer[7];
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)((int)(var16 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)((int)(var16 << var1 * 8 >>> 56));
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long var2 = 3119305527699338679L;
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
                                    long var50 = ((long)var4[0] & 255L) << 56
                                       | ((long)var4[1] & 255L) << 48
                                       | ((long)var4[2] & 255L) << 40
                                       | ((long)var4[3] & 255L) << 32
                                       | ((long)var4[4] & 255L) << 24
                                       | ((long)var4[5] & 255L) << 16
                                       | ((long)var4[6] & 255L) << 8
                                       | (long)var4[7] & 255L;
                                    byte var41 = -1;
                                    j = var50;
                                    return;
                                 }
                                 break;
                              default:
                                 var33[var10001] = var55;
                                 if (var7 < var10) {
                                    continue label46;
                                 }

                                 var9 = "\u0090!\rH%}¬xi\u0011\u009aK\u0083\tV8";
                                 var10 = "\u0090!\rH%}¬xi\u0011\u009aK\u0083\tV8".length();
                                 var7 = 0;
                           }

                           byte var40 = var7;
                           var7 += 8;
                           var12 = var9.substring(var40, var7).getBytes("ISO-8859-1");
                           var33 = var11;
                           var10001 = var8++;
                           var47 = ((long)var12[0] & 255L) << 56
                              | ((long)var12[1] & 255L) << 48
                              | ((long)var12[2] & 255L) << 40
                              | ((long)var12[3] & 255L) << 32
                              | ((long)var12[4] & 255L) << 24
                              | ((long)var12[5] & 255L) << 16
                              | ((long)var12[6] & 255L) << 8
                              | (long)var12[7] & 255L;
                           var52 = 0;
                        }
                     }
                  }

                  var21 = var22.charAt(var29);
                  break;
               default:
                  var25[var23++] = var43;
                  if ((var29 += var21) < var24) {
                     var21 = var22.charAt(var29);
                     continue label64;
                  }

                  var22 = "`Óâ¬É,èè\u0086\u0010]*\u0015Z\u0000Ý \u0001Ä4f\u0017éy\u001a:6HÐD®\b\u0000\u0014â\u009bJ\u0011 ï-%µ\u0084\u001c é¤'";
                  var24 = "`Óâ¬É,èè\u0086\u0010]*\u0015Z\u0000Ý \u0001Ä4f\u0017éy\u001a:6HÐD®\b\u0000\u0014â\u009bJ\u0011 ï-%µ\u0084\u001c é¤'".length();
                  var21 = 16;
                  var29 = -1;
            }

            var30 = var22.substring(++var29, var29 + var21);
            var10001 = 0;
         }
      }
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

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14627;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_76BBAF", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes("ISO-8859-1");
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
   }

   private static Object c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = c(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_76BBAF" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 16736;
      if (g[var3] == null) {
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
         long var5 = f[var3];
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
         Object[] var9 = (Object[])i.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_76BBAF", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         g[var3] = var15;
      }

      return g[var3];
   }

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = d(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_76BBAF" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      } else {
         Object var5 = k[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 62;
               case 1 -> 10;
               case 2 -> 29;
               case 3 -> 17;
               case 4 -> 13;
               case 5 -> 31;
               case 6 -> 48;
               case 7 -> 20;
               case 8 -> 37;
               case 9 -> 9;
               case 10 -> 7;
               case 11 -> 14;
               case 12 -> 6;
               case 13 -> 38;
               case 14 -> 2;
               case 15 -> 42;
               case 16 -> 55;
               case 17 -> 40;
               case 18 -> 26;
               case 19 -> 49;
               case 20 -> 52;
               case 21 -> 34;
               case 22 -> 16;
               case 23 -> 46;
               case 24 -> 54;
               case 25 -> 21;
               case 26 -> 1;
               case 27 -> 58;
               case 28 -> 19;
               case 29 -> 24;
               case 30 -> 15;
               case 31 -> 45;
               case 32 -> 61;
               case 33 -> 51;
               case 34 -> 56;
               case 35 -> 27;
               case 36 -> 44;
               case 37 -> 43;
               case 38 -> 5;
               case 39 -> 39;
               case 40 -> 3;
               case 41 -> 28;
               case 42 -> 22;
               case 43 -> 25;
               case 44 -> 59;
               case 45 -> 63;
               case 46 -> 32;
               case 47 -> 41;
               case 48 -> 57;
               case 49 -> 60;
               case 50 -> 0;
               case 51 -> 23;
               case 52 -> 36;
               case 53 -> 18;
               case 54 -> 33;
               case 55 -> 53;
               case 56 -> 30;
               case 57 -> 4;
               case 58 -> 35;
               case 59 -> 47;
               case 60 -> 50;
               case 61 -> 8;
               case 62 -> 11;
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

            l[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      k[0] = "V\u0001>Z\u001e)H\t$\u0015x=O\b\u0005Z@";
      k[1] = boolean.class;
      l[1] = "java/lang/Boolean";
      k[2] = "dU~\bRyxO|THmhL7EO~n\tjCTxbI~\bsi\u007fSpHG";
      k[3] = "GA\u0015s$8LN\u0004<E6GE\u0000f";
      k[4] = "\u001bMF0'\u0003\u0007WDl=\u0017\u0017T\u000f}9\u001f\u0011QU0<\u001b\u0004S\u000fɖ";
      k[5] = "746]8_+.4\u0001\"K;-\u007f\u0010&C=(%]+Z1h$\u0007#F+h\u0018\u001d<O62>\u00013\u007f,/=\u0000";
      k[6] = int.class;
      l[6] = "java/lang/Integer";
      k[7] = void.class;
      l[7] = "java/lang/Void";
      k[8] = "X>Y-NcD$[qTwT'\u0010`P\u007fR\"J-U{G \u0010Ϣ";
      k[9] = "f2q+\u001f]z(sw\u0005Ij+8f\u0002Zlncq\u0004DznBl\u0000M{";
      k[10] = "Aq$+k'J~5d\u0007$D|7++";
      k[11] = "<\bsy,\u0002\"\u0000i6Q\u0012\"";
      k[12] = "8(\u0011][Y$2\u0013\u0001AM41X\u0010F^2t\u0005\u0016]X>4\u0011]gY:8\u0013\u0001zI#.\u001f\u001dN";
      k[13] = "\u0011g\u00056X\u0019\r}\u0007jB\r\u001d~L{E\u001e\u001b;\u0011}^\u0018\u0017{\u00056h\u0003\u0011y\u0007yD?\u001ba\u0016qD\u000b";
      k[14] = "})\u0013>`\u0014})\u0004bl\u001bgb\u0004|l\u000e`\u0013U#>E";
      k[15] = "3,OYL!/6M\u0005V5?5\u0006\u0014R=90\\Yô";
      k[16] = "+\u0010h\u00077I+\u0010\u007f[;F1[\u007fE;S6*/\u0010l\u0015";
      k[17] = "L\u000b||WHL\u000bk [GV@k>[RQ19`\f\u0019";
      k[18] = "B\u0006\u000f>@\u0016^\u001c\rbZ\u0002N\u001fFs^\nH\u001a\u001c>[\u000e]\u0018Fȇ";
      k[19] = long.class;
      l[19] = "java/lang/Long";
      k[20] = "q*\u000eE\u001a\bz%\u001f\nr\bt*\f";
      k[21] = float.class;
      l[21] = "java/lang/Float";
      k[22] = " ClNEO>Kv\u0001&[:\u0006_A\u001fH3";
      k[23] = ")cL8e/)c[di 3([zi54Y\n%=v";
      k[24] = "#\r\u00074^%?\u0017\u0005hD1/\u0014NyC\")Q\u0013\u007fX$%\u0011\u00074i>9\u00123\u007fX$%\u0011\u0007";
      k[25] = "zFH<v8zF_`z7`\r_~z\"g|\u000f#+";
      k[26] = ".N0x\u000f\u001e.N'$\u0003\u00114\u0005':\u0003\u00043tsbT";
      k[27] = "n\u0018\b!;\u000ep\u0010\u0012n\\\u000fa\u000b\u001f4z\t";
      k[28] = "\u0006jxhcI\rei'\u0004K\u0018nil?";
      k[29] = "h#*\u0018\",t9(D88d:cU<0b?9\u00181)n\u007f\u001fC#1b#\u0005W32F\u0001\u0004";
      k[30] = "D,\u0011v&\u0007X6\u0013*<\u0013H5X;8\u001bN0\u0002v5\u0002Bp\u0005!'\u0006N3X\u0011\u0006\u001d_?\u00021;\u001cf?\u001893\u0017Y";
      k[31] = "]\u001e\u0005\u0014wkC\u0016\u001f[?kY\u001c\u0007\u001c6p\u0019/\u0001\u0010=wT\u001e\u0007\u0010";
      k[32] = "~v6(l\u0012~v!t`\u001dd=!j`\bcLs18B";
      k[33] = "gXZO-=gXM\u0013!2}\u0013M\r!'zb\u001fVyf";
      k[34] = "'\u001f4KJ\t;\u00056\u0017P\u001d+\u0006}\u0006T\u0015-\u0003'KQ\u00118\u0001}ǵ";
      k[35] = "?\u001cf]?yJ<mR.67$~U'\u007f_";
      k[36] = "y$SsAPr+B<<E`1@\u007f";
      k[37] = "^b|y\u0004\u0015^bk%\b\u001aD)k;\b\u000fCX9bX";
      k[38] = "\u001cKdMMp\u0000Qf\u0011Wd\u0010R-\u0000Sl\u0016WwMѠ";
      k[39] = "Lz0`h\u001fP`2<r\u000b@cy-v\u0003Ff#`{\u001aJ&1+{\u001eVz2`w\u0005G};+4>Lo0\"\u007f\u000bAd2\u0003u\u000eVd2";
      k[40] = "d 8/:8x::s ,h9qb$$n<+/)=b|\u0018m'/j>,";
      k[41] = double.class;
      l[41] = "java/lang/Double";
      k[42] = "BIJ\u0010/<_\\\u00122n1GZ";
      k[43] = "'vB7{K\u000eO^-y\u0017\u0014[N.2\u0006\u0013HHko\u0000\bND+{K/_Y1u\u000b\u001b\u0001";
      k[44] = "%$4OsY9>6\u0013iM)=}\u0002mE/8'O`\\#x \u0004uX#84OBC&9!2dX>?=\u0006";
      k[45] = "\fS\u0015l\u001fG\u0010I\u00170\u0005S\u0000J\\!\u0001[\u0006O\u0006l\fB\n\u000f\u0014'\fF\u0016S\u0017l\u0000]\u0007T\u001e'C\u007f\fE\u0007.\b";
      k[46] = "\u0003\u0002C%It*;_?K(0/O<\u000097<Iy]?,:E9It\u000b+X#G4?u";
      k[47] = "N1\u0006\u0007\u000f)R+\u0004[\u0015=B(OJ\u00115D-\u0015\u0007\u001c,Hm\u0014]\u00140Rm\u000eK\u00179B7\u0012\u0007.?S,\rE\u001f=S";
      k[48] = "@\n\u0000TpsK\u0005\u0011\u001b\rkX\u0002\u0018R";
      k[49] = "\\z}F>%@`\u007f\u001a$1Pc4\u000b 9VfnF- Z&|\r-$Fz\u007fF!?W}v\rb\u001d\\lo\u0004)\u0013R|\u007f\u000f#\"J";
      k[50] = "zz\u001e:\u00189f`\u001cf\u0002-vcWw\u0006%pf\r:\u000b<|&\u001fq\u000b8`z\u001c:\t#xe\u0018z\u000ebtz\u001e:#8pe+q\f)gm\u0017w\u000f";
      k[51] = "\u0006u \t7\u0004\u001ao\"U-\u0010\nliD*\u0003\f)2S,\u001d\u001a)\u0004H)\u001e\u001bR3N)\u0002";
      k[52] = "P\\KypjP\\\\%|eJ\u0017\\;|pMf\td%";
      k[53] = "9a/YY-9a8\u0005U\"#*8\u001bU7$[hA\u0005t";
      k[54] = "2:\u0016$:o2:\u0001x6`(q\u0001f6u/\u0000P<o6";
      k[55] = "Un8wOBUn/+CMO%/5CXHT~k\u0016\u0013";
      k[56] = "\u0010\bQV\u0011h\u000e\u0000K\u0019st\t\u001d";
      k[57] = "E\"9]]hE\".\u0001Qg_i.\u001fQrX\u0018\u007fG\u0003";
      k[58] = "h\u0015wuxNt\u000fu)bZd\f>8fRb\tdukKnIe/cWtIG4xWc2d2fH";
      k[59] = "B\u001bd\u000fd'B\u001bsSh(XPsMh=_!#\u00151x";
      k[60] = "os\u001bdX>os\f8T1u8\f&T$rIYr\u0003e";
      k[61] = ";D_\u001a\"S;DHF.\\!\u000fHX.I&~\u0019\u0006{\f";
      k[62] = "z07\n \u0001f*5V:\u0015v)~G>\u001dp,$\nД";
      k[63] = "5, XtE5,7\u0004xJ/g7\u001ax_(\u0016fE!\u001e";
      k[64] = "&\u001f4tYx:\u00056(Cl*\u0006}9D\u007f,C6,Nc=C'#[hg(%?Ey\n\f=9Na%\f16N";
      k[65] = "\u0017'\u0016M6G\u0017'\u0001\u0011:H\rl\u0001\u000f:]\n\u001dSTo\u0019";
      k[66] = "Jd1\f\u0016 Jd&P\u001a/P/&N\u001a:W^v\u0014J{";
      k[67] = "]She*T]S\u007f9&[G\u0018\u007f'&N@i/}w\u0004";
      k[68] = "%\u001e\u000fS#x%\u001e\u0018\u000f/w?U\u0018\u0011/b8$II~#";
      k[69] = "O-\u0019\t\u0019BO-\u000eU\u0015MUf\u000eK\u0015XR\u0017\\\u0014D\u0012";
      k[70] = "\u0016\u001a1\u0004!M\u0016\u001a&X-B\fQ&F-W\u000b t\u0013~\u0016";
      k[71] = "-(\"\u0000GP-(5\\K_7c5BKJ0\u0012e\u0018\u001b\b";
      k[72] = "}n(\\ yat*\u0000:mqwa\u0011>ewr;\\3|{2=\u0017<hwna;\u0000i|x*\u00007~!X";
      k[73] = "'\u001c\u001a\u0017\u0017m'\u001c\rK\u001bb=W\rU\u001bw:&Z\fB3";
      k[74] = "3\u001b\u0002\\4,/\u0001\u0000\u0000.8?\u0002K\u0011*09\u0007\u0011\\')5G\u0000\u0004#7(\u001aK\u0000#78\f\u0017\\\u0003/9\u0007\u0011 #78\f\u0017A\u0002";
      k[75] = "\u0017Q*:D\u000eIZ,y]?K\r2&CSy_q\u007f\u001d?\u0017Z#*ABG^$'G?";
      k[76] = "Ed\u0007K&)@~\fV\u0019=\u0010x3Ys\u000f\u0011h\u0014E\u007f;\u0007\u0014\u0017Ir5M)\b_a4|(\u0018^r7\u0005j\u000eCzT";
      k[77] = "\u001a\n\u0000<SPLD\u0017l<v6% [`2\u001a\n\u0000<SPLD\u0017l";
      k[78] = "srLr@'(>\u001e8/ƤN>B&@!$l\u000f'N";
      k[79] = "l sU,K86q\u000fKU:&XR7D> CQ,RWfsY,H:0wK .k*b^(W)<\u007fVK";
      k[80] = "irvN\u0010j,0uKbiyrL\u001a\u0006{yT]9b:\u007fbu\u0015\u000fl{pys";
      k[81] = "m\u0007\u0003/G26KQe(ԠPDBvM&6\u000bReD";
      k[82] = "Z'8J[\b\u0015p;\u0013?\u0003\u0002~5\u0017V\u000f;p5\u0007Ri\\sk\u0004VQ\u001c$hD?";
      k[83] = "+u\u007fh'T+&=-j0|(*19g+rzlUL+sw98Msp*";
      k[84] = "p*r\u000be\r{:w\u0002\u000bɺ\u0019='\fmAy1b@:3 >&\u000eb\u000b`i%N\u000b\nsnb\u00193J$m\"pw\n#dp\u001dvR 9\u001c\u001alT$=$\u000b7A`T";
      k[85] = "\u0019_nv57G\u0004.q-YN\u0002|m#\u000e\u0019^,0\u007fY\u0019])ct=G\fvx*";
      k[86] = "3D\u0013\u000fUM|T\u0000\u0006'WlP\u0012\u0011\u007fBv@\u001c\u0006'\u0017fW\u0016\fJAbE\u001aj\u001eA7E\u0018R^\u00164\u0005q";
      k[87] = "^!Y\u001dpz\u0005m\u000bW\u001fžcmWIp|\t?\u001aH~";
      k[88] = "L7Zy\u001c\u0004@r\u0016.n\u0001HpFx\u00023\u001c4\u001c!Ud\u0019gJx\b\tOcXtn";
      k[89] = "<\u0003`%\u000bxo\u0002gt^\u0013j\u0000d\n\u0006o\u007f\fh\u0014\u0013zn\u000e\u0018v\u0001+?\\#,S-<\t\u0018";
      k[90] = "4T\u0006~w){\u0003\u0005'\u00136b\u000e\u0012#T&\u000bS\u0005tm!3\u0013Rw-H4T\u0006~w){\u0003\u0005'\u0013";
      k[91] = "\u0011/2=#3\u001dj~jQ=\u0019y*7\u0006j@%~cQ:Ch()16\u0006$\u007f";
      k[92] = "V\u000boS)4]\u001bjZGŌ?\u001ffOzc\u0007\u000e=Z>\nT\u001ckCx1\u0007\u00148NG3UO\u007fA\u007fs\u0002L?(~`\u0005\u000bh\u0010>7\u0006K\u0001";
      k[93] = "<f\u0000vi\u0019onS{VL6b\u000eq\u0001\u001fg7Z\u001d=K=dU&nCni";
      k[94] = "\u0011:\u0010mX,JvB'7ϥ,v\u001e9X*F$S8V";
      k[95] = "}JO[nb9\u001dT@b\r*\u0015A^eZ}L\u0010\u00003\r}NAVlp-JF[j";
      k[96] = "Bu\u0016?? \u0003wTcU,\u0014b\u001440 \u0014u\u0007=U1K3^580\u00130\u0003Ye1\no\u00044$3H3n";
      k[97] = "[Eo5G.EY:4!>*R),YiZGh(P\u0012ZZ14ZbO\u001b5=!";
      k[98] = "Z_m;OO\u0001\u0013?q Ɏg_/d\u001d[\u000b\u001amg\u0018";
      k[99] = "[l0Hry\u0000 b\u0002\u001dӞf >\u001cr\u007f\frs\u001d|";
      k[100] = "4\u001e-Hh\u0001=W`\n>=hK-\u0014aQZ\u001flK9\u0004\r\u001f;NxT5_lM8=";
      k[101] = "hKC@k;z\u0016LH\u0007!jVSBk\u0013>\u0012\n\u0019=D{\u0013\t\u0015k)zK\nH\u00078>\u0010\u0003Ij9f\u0013^%{}=\u001a_Hz%>G3Jf4bFLX;;j*";
      k[102] = "J\u0014\u0012c\u0003E\u0011X@)lӦwX\u001c7\u0003C\u001d\nQ6\r";
      k[103] = "\u001d\u0018\u0015W+\u0004@\u001d\n<nHQg^EiJK[\u0001Bd\t-]\u001dCiS\u0011\u0002\u001aN*5\u0017\u001e\u001bCp\tH\u0019\u0016\u0000\u0016";
      k[104] = "\u001aV\u0018.\u0010u\u0016H\u0006/ub\u0019R'9\u0011p\u0019.C)\nr\u0012\u0012\u001c.\u00071t";
      k[105] = "!3ND\u001eP3nALrJ#.^F\u001exwj\u0007\u001cI/!3ND\u001eP3nALr";
      k[106] = "\u001e\u000b\u0014\u0017\u007f\u0010EGF]\u0010ӯ#\u0019R\u001d.OC\tKIa";
      k[107] = "\u001a\f?\u001dDoR[d\u0004\u0005\u0000FX&\u0000\u001elt\u000fdZA<#\f`\r\u0015e^\\d\n\u0018c#";
      k[108] = "\u000e\u001bg\\=F\n\u001ap\u0002A_\u0002\u0010}9{@\u0010\u001fg\u0005$G\u001d\\\u0001";
      k[109] = "0u\\>[\u001au7_;)\r udcD\u0013 RIeBvtc\u0002}@N44\u0001=)\u000b1m\u0005qENsn\u0000\u0003";
      k[110] = "j\u001a$r[?:\u001e#\u007f]B6M5~Y.\u0004\u0011t \u0002Bj\u0019,c\u0003-\"NwzBB";
      k[111] = "]\u001fM}?\u001dI\u0016\u000b{\u0005ZN@\u0011yyMYt\u001d~yAE@\u000b\u0002zMHNA?e[[Op>uZHL\t|cG@/";
      k[112] = "\u0002Qz'&Q\u0010GhtM\u000e\fDJ\"1\b\u001dYw#\b\b\u0007Q\u007f(7a\u0005Qy=\"\u0010\u001c[i7M";
      k[113] = "K{w{\u000f?\u001fmu!h4\u0011gpZ\u00147\u0015A{g\u00023\n\u0001xf\u00125\u001c:q!\rfp=ww\u000f<\u001dkse\u0003Z";
      k[114] = "\u000bWH\u0014\u0015\u001b\u000fV_Ji\u0004\u0003Wh\u001c\u0019\u0018j\u0015DK\u0017\rRU\u0013HWd";
      k[115] = "\n=xtC)\u0005+(t(:I+n`T<OFurN>I9qsY`5";
      k[116] = "vGctVEv\u0014!1\u001b!!\u001a6-Hvv@fq$]vAk%I\\.B6";
      k[117] = "O\u0003\u0018\u0017;=\u0014\u0007Q\\0\u0000\u001a\u0014HQ\ng\u0006nH\u0015<f\u0004\u000eDPp1vWK\u0014>iN\u0017\u001c\u0017~\u0000O\u0004\u001bP)8\u000fS\u0018\u0010@<\u001d\u0002FH-j\u0019\u0010J.|p\f\u0005BW>f\u0011\r!";
      k[118] = "QC aA|\u001eS3h3`\u0002G/x3&\u001fF)gJd\t[!\u0004";
      k[119] = "w6K\u001e\u0013}{s\u0007IaxsqW\u001f\rJ'5\u000fIZ\u001dqlG\u001d\rbc1H\u0015at%qQ\n\u0001x`=\u0006x";
      k[120] = ":Zd9(|c\u00109ffGf\u000fx8p+TR?b/GjYx>e'f\u001c4i\u0017~:\u0007yex6m\\`$\u0017";
      k[121] = "<D;e\u000f :F;g}ʩ[\u0019>{Fm!A?qF\u0011";
      k[122] = ":)AG\"8g=ILH*>!NL\u000f:W+\u000b\u001b\"3i4WSwT:)AG\"8g=ILH";
      k[123] = "M=}V\u007fV\u001694\u001dtk\u001e=+\u000ebkM>|U5P\u0017lzV`kH >\u0004g\u0012\n6#\f\u0004";
      k[124] = "&\u0004z\u0016\u000ex}H(\\aӁ\u001bI;\\\n#*\u0014>C";
      k[125] = "\u0005*Ew>\u0010Q<G-Y\u001aS,uz=\u0018U,C{\u0019\u0012B:Gm\u0002\u0011Y,.+2\u0019Y6C}6\u000bUP";
      k[126] = "EjPLmHT1E\b\u0004\u0015BqW\u0016h'\u00162\bA<p@lG\u0014h\u000fR1H\u001c\u0004";
      k[127] = "%G=&+\u0019}\u0019gb=`ҁxog'\u0006n\u0018c\"kQ\u001c\u0017g,>\fc\u0005:#6`%\u0012<\"2XeE?b[Y @;.?Ys\u0002~c[";
      k[128] = ":6xkj\u0005;#\"h\u000b\u0007;\u0007%dd\u0002-7B2a\\>2zr6_~[";
      k[129] = "}C\rg\"X6\u0016\u0002f#e+\u0012\u0015\u0002!\u0005)\u0005\u0004Y`Z\"\u0018\u0018b#\u0006;\u0018TY7]~\u0015\u000eg(\u00016@i`b\f\u007f\u0019Xe<\t\"\u0001i";
      k[130] = "m\u001cea\b\u0000a\u001ct\u007f1\u0012e\u0014bdI\u0007e\u0010bt@nc\u0019gbC\u0002.\f<z1Rt\u0011cy\\\u0004p\u0003o\u001fM\n|\u0000vs\u0000\u001f'\u0018\u0004";
      k[131] = "xp\u001b\tQa#<IC>ԞE=ZCU:t`_\\>";
      k[132] = "KgD\u001f\u0007\u0007\u0010+\u0016Uhˌv*\u0006\\\u000e\u000b\u001bk\u0004\u001eR";
      k[133] = "%>o\u0001%[4c=\u001a\u0014\u0001)|e\u001cx3y>9J\u0014\u0018}:5\u0017y\u0019%9h{h]~0i\u0016i\u0005}m\u0005\u0007-^tlh\u0006u])\u0000yB.T(mx\u001a-\tD";
      k[134] = "BdC\u0000\f1N!\u000fW~4F#_\u0001\u0012\u0006\u0012g\u0005XBQ\u00174S\u0001\u0018<A0A\r~";
      k[135] = "q\u0003.NBR<\u0016uV0u\\.\u000b3LZn\u001a?_\u0001O5\u0002";
      k[136] = "b/\u0002\u0000-\u0017?*\u001dkq]\u001f5\u000b\u0017a&k:I\u0015y\u001e+mJU\u0010";
      k[137] = "oC8\u0004i^~\u001ej\u001fX\u0004c\u00012\u0019464AoGeagF.\u0018*\u0001k\u0003bOX";
      k[138] = "^%\u000e\u0005\\\t\u0005!GNW4\n.[<\u001bD\u001d#TEYR\u0000+7";
      k[139] = "MNpv9\u0006A\u000b<!K\u000b]\bet0f\u001e\fso-ZA\u000b~,K_NOrys\u001f\u0019L2\u0010";
      k[140] = "\"ZQk.>}C\u0013aO8)D\u0017}\b(@\u001c\u0001|( -J\u0005n$F\"ZQk.>}C\u0013aO";
      k[141] = "\n|:7SG\u000ff1*lU^p\u000b1\bG^\fo!\u0013EU00&\u001e\u00063";
      k[142] = "*d\n\u0006g\tabT\u0007\ru\u0011cU[3S!(S\u00052";
      k[143] = "pfvC\u0005.+*$\tjИM+4\u0000\f\" j6BP";
      k[144] = "^lWMV?U>\u001f\t8*_o\u0002^o}\u00002Y2\u0001|^cY\tX6\u0003<\u0017";
      k[145] = "H6\u0007\u001a\u0014bMh\u0002G\fS\u0010q\u0003[\u001b/\u0016wn@\t5\u0014q\u0011D\b\"J\r";
      k[146] = "(]$6Snv\u0006+?T\u0001j\u0000:\u001a@gz\u0000\"5Dm\u0011T,kWh)\u0014{h\u0017\u0001-\u001d<:Jxo\u000b!2)";
      k[147] = "\u000bi}_\u0010\u001fVlb4NCJMaH-\u0011@zq__\u001eV*q4";
      k[148] = "\fE\u0006\u007fJR\u001d\u0018Td{\b\u0000\u0007\fb\u0017:R@U5JmTGT8\t\tT\u0014\u0016}Dm";
      k[149] = "\b\u0011k@`w[\u0010l\u00115\u001c^\u0012opiz]\u0012iG~\u001c\b\u0012*\u0013\u007f!S\u0016cXt\u001c";
      k[150] = "\u0014MSv.\u000fIHL\u001d~XXHSF~B$\rYqnUV\u0002O!n>";
      k[151] = "\u0012\u001aI\u00011ZLA\t\u0006)4EG[\u001a'c\u0012\u001b\u000bGt4\u0012\u0018\u000e\u0014pPLIQ\u000f.";
      k[152] = "Na/k\u001d]\u0015-}!rłs,m(\u0014Q\u001emojH";
      k[153] = "W\u0011\u001c}X]WB^8\u00159\u0000LI$FnW\u0016\u0019z*EW\u0017\u0014,GD\u000f\u0014I";
      k[154] = "\u0003\u001bo$\"\u001eXW=nM£>Wap\"\u0018T\u0005,q,";
      k[155] = "!]\u0013E\u0005\u0016w\u0013\u0004\u0015j\u00130A\u001f\u001f\u0003\u0010J\u0011\u0015\u0015\r\u0012'G\u0011\u0007\u0001t";
      k[156] = "\u00189y[\u007f3Cu+\u0011\u0010Ϯ%(-\u0006ii\u001at!\u0012r";
      k[157] = ":\u0010\nwAW:CH2\f3fAN*T_T\u0015\np\b3\u007f\u0015\bz_^~M\u000b'3O:\u0016\u0002&^Nb\u0015_JO\n9\u001c^'NR:A2s\u000f\u000b>^Vs\\I{\u00132";
      k[158] = "TOc_+T\u000f\u00031\u0015Dǖi\u0003m\u000b+R\u0003Q \n%";
      k[159] = "S-4y\\\b\u000e9<r6\nZ&/ch\rZ<+\u001fX\\\u0004+!!G\u0000L~F";
      k[160] = "-gM4\u001fkv+\u001f~pǣ\u0010+C`\u001fmzy\u000ea\u0011";
      k[161] = "\u0002\u0002\f&k3YN^l\u0004җ?\u0016\tab'_\u001aL-5";
      k[162] = "MxuY\n\u000e\u00142(\u0006D5\u0011-iXRY#p.\u0001\u000b5\u001d{i^GU\u0011>%\t5\fL<)V\t\u0005\u0005qk\u00005";
      k[163] = "n\u00163l\u0004\u007fbS\u007f;vzjQ/m\u001aH>\u0015u4N\u001f;F#m\u0010rmB1av";
      k[164] = "Ja\u0018\u0001\u001czA3PEroKbM\u0012%8\u00155\u0015~\u0013?@u\u0018A\u0002b\u0012n";
      k[165] = "X\u0016q\u000fay\u0003Z#E\u000eƭe\u0001(S3v]\u0010sFw";
      k[166] = " \u0006t\u001cRhhQ/\u0005\u0013\u0007|Rm\u0001\bkN\u0003,]P;\u0019\u0006{[\u0011n!F,XQ\u0007";
      k[167] = "5eU(\u007fz`k\u0001|)\u0006bm\u0005wxQ51Y*,\u00065e\u0016m}{5cTo\u007f";
      k[168] = "QU\u001ci\u0013\u0010\u000eL^cr\tUSy{\u0016\u0015^/\u001by\u001e\u000fUBM}\f\u00033";
      k[169] = ".e'(<Z\"{9)YM-a\u0005;(\"zd9)?\u001e%c4jY";
      k[170] = "aCeZN]:\u000f7\u0010!ɱ\\\u000fk\u000eN[6]&\u000f@";
      k[171] = "$|'\u0001\u0010Kl+|\u0018Q$x(>\u001cJHJ\u007f|E\u001d\u0014\u001d|.\u0015]Xax \u0010T\u001d\u001d|(FSM%<\u007fE\u0013$";
      k[172] = "\u0003v3\u0018\u0004+\u0017yd\u0007;,\u000bw:\u001cW\u001eY:bJ;/\u00045*\u0018\u0007r\u0017s&{";
      k[173] = "\n+\b\u000er\u000f\u00185K\n\u0000Xu=\u000e\rx\u000f\u0005(O\tqt\u00055\u0016\u0015{\u0004\u0010t\u0012\u001c\u0000";
      k[174] = "0~7\u0000~s{+8\u0001\u007fNb\">Uf\u0005n&7_~/n$SW>2o03[{~8BjT?0`z*\u0003<p\t";
      k[175] = "5H\u001e3Tfw\u0016O(jf0\f\b#\fq\u0011\u0017\u0017#/l)\u0012\u00135ja'\u0010\u000brU=+\u0004\u0010N";
      k[176] = "\u0007kyZ<n\u001eaiPS~\u0018FwE0~\u0005mY^SvX~vP3z\u001d2!\"<~\u0013g|].#\u001co\u0010\u001b9%\u001dk([n&]\u0002";
      k[177] = "|\r-IWv'A\u007f\u00038yA\t\"\u0013Ss1\u0016i\u0013Z\u00108Ar\u0019[`'\nr\u00108";
      k[178] = "\u0005aif\u0018E\u0014<;})\u001f\t#c{E-Zg?#)\u001f\u00196`#K\u000b\u0016a\u007f\u001c";
      k[179] = "|R\u0004\u0018\u000b+<E\u001e];\u0014Jm;,;:hL\u0007P[z\u007fVB";
      k[180] = "\u0003G#\u000e$@\n\u000enLr|_\u0012#R-\u0010mFb\rtC:Fa\n G^\u00180U;\u0019:F5\b4\u0015\u0002\u0006b\u000bt|";
      k[181] = "J\u0000#n8\u0018X\tkbQƒ3I9e/@\u000b\tnfo";
      k[182] = "!-;vd\u001da67$1{}*\"{m\u0017O~f 3C\u0018~4jq\u0002xyedvK\u0018~5|s\u0016()ekm\u0004\u0018.egl\tx\" +;{!~;f7\u0014i)`\u007fv{!+7kv\u0007%%2b3{!-decCazg%\n";
      k[183] = "\u0012\u000bm\u007fI~\u000b\u0001}u&r\u000e\u000em{KU\u0011\u001em{Gh\u0010bm<Zi\u0004\u0002ay\u0016>v\rewCc\t\u001f8xK\u000f\u0018Z>mA1\u0007\u0006v8&3\u0006\u0018od_q\u0010\u0005g\u0007";
      k[184] = "\r\u0015&p\u000b\t\u001cN34bT\n\u000e!*\u000ef^M~r]1\u000eI=+\u0010Q\u0002\fq|b";
      k[185] = "^iT\u0015bWN?\\\u000fRBNP\r\u001dcXK+\u0006O+\u001c";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4]);
            k[var4] = var5;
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               k[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     k[var4] = var13;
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
               var12 = D(279047479724896L, 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = l[var4];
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
               k[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(279047479724896L, 0L);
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
                     k[var4] = var19;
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
               var23 = D(279047479724896L, 0L);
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
         if (var8 != 'U' && var8 != 162 && var8 != 'h' && var8 != 246) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'S') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 207) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'U') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 162) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'h') {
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

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_76BBAF" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
