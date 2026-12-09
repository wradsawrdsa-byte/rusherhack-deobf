package org.rusherhack.client.impl;

import java.awt.Color;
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
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_2586;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.Colors;
import org.rusherhack.client.api.system.Colors$ColorMode;
import org.rusherhack.client.api.ui.theme.ITheme;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_6E4AC5 extends Module implements Colors {
   private final ColorSetting ñ;
   public final NumberSetting<Integer> ք;
   public final ColorSetting Ȃ;
   private final ColorSetting Ը;
   private final ColorSetting ɛ;
   private final ColorSetting Ł;
   private final ColorSetting ȯ;
   private final EnumSetting<Enum_01F42B> ʖ;
   private final ColorSetting e;
   private final NullSetting Ϲ;
   private final ColorSetting ɒ;
   private final ColorSetting ӑ;
   private final ColorSetting Թ;
   public final NumberSetting<Float> Ԥ;
   private final ColorSetting F;
   private final ColorSetting θ;
   private final ColorSetting Ԛ;
   private final NullSetting й;
   private final ColorSetting ӏ;
   private final NullSetting Ɨ;
   public static Module_6E4AC5 ü;
   private final ColorSetting а;
   private final ColorSetting ϟ;
   public final ColorSetting ȶ;
   private final ColorSetting ɠ;
   private final ColorSetting Ӱ;
   private final ColorSetting ҷ;
   private final NullSetting ɗ;
   public final NumberSetting<Integer> Ъ;
   private static final long a = C_D10D50.a(-6306346214071336160L, -1527663420691200236L, MethodHandles.lookup().lookupClass()).a(191294914729431L);
   private static final String[] b;
   private static final String[] c;
   private static final Map f = new HashMap(13);
   private static final long[] g;
   private static final Integer[] i;
   private static final Map j;
   private static final Object[] k = new Object[150];
   private static final String[] l = new String[150];

   @Override
   public ColorSetting primaryColor() {
      long var1 = a ^ 101002742756162L;
      long var10000 = 2186316923064440351L;
      long var10001 = 2182779709382087199L;
      C_B4FC8B var3 = C_D4316F.π.Է();
      var10001 = 2187266580204789704L;
      ITheme var4 = var3.getClickGuiTheme();
      var10001 = 2185176851181947186L;
      return var4.getColorSetting();
   }

   @Override
   public Color getEntityColor(class_1297 param1, Colors$ColorMode param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_6E4AC5.a J
      // 003: ldc2_w 61489705290525
      // 006: lxor
      // 007: lstore 3
      // 008: aload 0
      // 009: aload 1
      // 00a: astore 0
      // 00b: astore 1
      // 00c: ldc2_w -1870512876339093257
      // 00f: lload 3
      // 010: pop2
      // 011: pop2
      // 012: invokestatic org/rusherhack/client/impl/C_0737C0.ʋ ()[Lorg/rusherhack/core/setting/Setting;
      // 015: ldc2_w -1871799909410147518
      // 018: lload 3
      // 019: pop2
      // 01a: pop2
      // 01b: invokestatic org/rusherhack/client/api/RusherHackAPI.entities ()Lorg/rusherhack/client/api/system/Entities;
      // 01e: astore 6
      // 020: astore 5
      // 022: ldc2_w -1869071177386629310
      // 025: lload 3
      // 026: pop2
      // 027: pop2
      // 028: invokestatic org/rusherhack/client/api/RusherHackAPI.getRelationManager ()Lorg/rusherhack/client/api/system/IRelationManager;
      // 02b: dup
      // 02c: astore 7
      // 02e: aload 0
      // 02f: ldc2_w -1870261494579648937
      // 032: lload 3
      // 033: pop2
      // 034: pop2
      // 035: invokevirtual net/minecraft/class_1297.method_5477 ()Lnet/minecraft/class_2561;
      // 038: ldc2_w -1871446574289718433
      // 03b: lload 3
      // 03c: pop2
      // 03d: pop2
      // 03e: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 043: ldc2_w -1856598297729339391
      // 046: lload 3
      // 047: pop2
      // 048: pop2
      // 049: checkcast java/lang/String
      // 04c: invokeinterface org/rusherhack/client/api/system/IRelationManager.isFriend (Ljava/lang/String;)Z 2
      // 051: dup
      // 052: istore 8
      // 054: aload 5
      // 056: ifnull 0d0
      // 059: ifne 0cf
      // 05c: goto 06c
      // 05f: ldc2_w -1873449602654902741
      // 062: lload 3
      // 063: pop2
      // 064: pop2
      // 065: checkcast net/minecraft/class_151
      // 068: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06b: athrow
      // 06c: aload 7
      // 06e: aload 0
      // 06f: ldc2_w -1870261494579648937
      // 072: lload 3
      // 073: pop2
      // 074: pop2
      // 075: invokevirtual net/minecraft/class_1297.method_5477 ()Lnet/minecraft/class_2561;
      // 078: ldc2_w -1871446574289718433
      // 07b: lload 3
      // 07c: pop2
      // 07d: pop2
      // 07e: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 083: ldc2_w -1857680341767179487
      // 086: lload 3
      // 087: pop2
      // 088: pop2
      // 089: checkcast java/lang/String
      // 08c: invokeinterface org/rusherhack/client/api/system/IRelationManager.isEnemy (Ljava/lang/String;)Z 2
      // 091: aload 5
      // 093: ifnull 0d0
      // 096: goto 0a6
      // 099: ldc2_w -1873449602654902741
      // 09c: lload 3
      // 09d: pop2
      // 09e: pop2
      // 09f: checkcast net/minecraft/class_151
      // 0a2: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a5: athrow
      // 0a6: ifeq 0cf
      // 0a9: goto 0b9
      // 0ac: ldc2_w -1873449602654902741
      // 0af: lload 3
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: checkcast net/minecraft/class_151
      // 0b5: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b8: athrow
      // 0b9: bipush 4
      // 0ba: bipush 5
      // 0bb: ixor
      // 0bc: dup
      // 0bd: dup
      // 0be: pop2
      // 0bf: goto 0d3
      // 0c2: ldc2_w -1873449602654902741
      // 0c5: lload 3
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: checkcast net/minecraft/class_151
      // 0cb: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ce: athrow
      // 0cf: bipush 0
      // 0d0: bipush 1
      // 0d1: dup
      // 0d2: pop2
      // 0d3: istore 9
      // 0d5: aload 0
      // 0d6: instanceof net/minecraft/class_1657
      // 0d9: aload 5
      // 0db: ifnull 192
      // 0de: ifeq 17f
      // 0e1: goto 0f1
      // 0e4: ldc2_w -1873449602654902741
      // 0e7: lload 3
      // 0e8: pop2
      // 0e9: pop2
      // 0ea: checkcast net/minecraft/class_151
      // 0ed: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f0: athrow
      // 0f1: iload 8
      // 0f3: aload 5
      // 0f5: ifnull 147
      // 0f8: goto 108
      // 0fb: ldc2_w -1873449602654902741
      // 0fe: lload 3
      // 0ff: pop2
      // 100: pop2
      // 101: checkcast net/minecraft/class_151
      // 104: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 107: athrow
      // 108: ifne 145
      // 10b: goto 11b
      // 10e: ldc2_w -1873449602654902741
      // 111: lload 3
      // 112: pop2
      // 113: pop2
      // 114: checkcast net/minecraft/class_151
      // 117: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 11a: athrow
      // 11b: iload 9
      // 11d: aload 5
      // 11f: ifnull 192
      // 122: goto 132
      // 125: ldc2_w -1873449602654902741
      // 128: lload 3
      // 129: pop2
      // 12a: pop2
      // 12b: checkcast net/minecraft/class_151
      // 12e: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 131: athrow
      // 132: ifeq 17f
      // 135: goto 145
      // 138: ldc2_w -1873449602654902741
      // 13b: lload 3
      // 13c: pop2
      // 13d: pop2
      // 13e: checkcast net/minecraft/class_151
      // 141: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 144: athrow
      // 145: iload 8
      // 147: ifeq 16b
      // 14a: aload 1
      // 14b: ldc2_w -1872773655703428898
      // 14e: lload 3
      // 14f: pop2
      // 150: pop2
      // 151: getfield org/rusherhack/client/impl/Module_6E4AC5.ȶ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 154: ldc2_w -1873046101455738451
      // 157: lload 3
      // 158: pop2
      // 159: pop2
      // 15a: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 15d: areturn
      // 15e: ldc2_w -1873449602654902741
      // 161: lload 3
      // 162: pop2
      // 163: pop2
      // 164: checkcast net/minecraft/class_151
      // 167: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16a: athrow
      // 16b: aload 1
      // 16c: ldc2_w -1872238056106319146
      // 16f: lload 3
      // 170: pop2
      // 171: pop2
      // 172: getfield org/rusherhack/client/impl/Module_6E4AC5.Ȃ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 175: ldc2_w -1873046101455738451
      // 178: lload 3
      // 179: pop2
      // 17a: pop2
      // 17b: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 17e: areturn
      // 17f: aload 2
      // 180: ldc2_w -1857615454833637422
      // 183: lload 3
      // 184: pop2
      // 185: pop2
      // 186: getstatic org/rusherhack/client/api/system/Colors$ColorMode.DISTANCE Lorg/rusherhack/client/api/system/Colors$ColorMode;
      // 189: ldc2_w -1869142928062939118
      // 18c: lload 3
      // 18d: pop2
      // 18e: pop2
      // 18f: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 192: aload 5
      // 194: ifnull 216
      // 197: ifeq 212
      // 19a: goto 1aa
      // 19d: ldc2_w -1873449602654902741
      // 1a0: lload 3
      // 1a1: pop2
      // 1a2: pop2
      // 1a3: checkcast net/minecraft/class_151
      // 1a6: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a9: athrow
      // 1aa: aload 0
      // 1ab: ldc2_w -1856111259127338705
      // 1ae: lload 3
      // 1af: pop2
      // 1b0: pop2
      // 1b1: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1b4: ldc2_w -1871664972721730047
      // 1b7: lload 3
      // 1b8: pop2
      // 1b9: pop2
      // 1ba: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1bd: ldc2_w -1856325164271340348
      // 1c0: lload 3
      // 1c1: pop2
      // 1c2: pop2
      // 1c3: checkcast net/minecraft/class_1297
      // 1c6: invokevirtual net/minecraft/class_1297.method_5739 (Lnet/minecraft/class_1297;)F
      // 1c9: fconst_0
      // 1ca: ldc 100.0
      // 1cc: ldc2_w -1872341579835255473
      // 1cf: lload 3
      // 1d0: pop2
      // 1d1: pop2
      // 1d2: invokestatic org/rusherhack/core/utils/MathUtils.clamp (FFF)F
      // 1d5: ldc 100.0
      // 1d7: fdiv
      // 1d8: fstore 2
      // 1d9: new java/awt/Color
      // 1dc: dup
      // 1dd: aload 1
      // 1de: ldc2_w -1871459985869261558
      // 1e1: lload 3
      // 1e2: pop2
      // 1e3: pop2
      // 1e4: getfield org/rusherhack/client/impl/Module_6E4AC5.Թ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 1e7: ldc2_w -1867675896740415062
      // 1ea: lload 3
      // 1eb: pop2
      // 1ec: pop2
      // 1ed: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 1f0: aload 1
      // 1f1: ldc2_w -1872474131478129488
      // 1f4: lload 3
      // 1f5: pop2
      // 1f6: pop2
      // 1f7: getfield org/rusherhack/client/impl/Module_6E4AC5.θ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 1fa: ldc2_w -1867675896740415062
      // 1fd: lload 3
      // 1fe: pop2
      // 1ff: pop2
      // 200: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 203: fload 2
      // 204: f2d
      // 205: ldc2_w -1869476811123653265
      // 208: lload 3
      // 209: pop2
      // 20a: pop2
      // 20b: invokestatic org/rusherhack/core/utils/ColorUtils.interpolateColor (IID)I
      // 20e: invokespecial java/awt/Color.<init> (I)V
      // 211: areturn
      // 212: aload 0
      // 213: instanceof net/minecraft/class_1657
      // 216: aload 5
      // 218: ifnull 260
      // 21b: ifeq 24f
      // 21e: goto 22e
      // 221: ldc2_w -1873449602654902741
      // 224: lload 3
      // 225: pop2
      // 226: pop2
      // 227: checkcast net/minecraft/class_151
      // 22a: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 22d: athrow
      // 22e: aload 1
      // 22f: ldc2_w -1872570713599206774
      // 232: lload 3
      // 233: pop2
      // 234: pop2
      // 235: getfield org/rusherhack/client/impl/Module_6E4AC5.Ԛ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 238: ldc2_w -1873046101455738451
      // 23b: lload 3
      // 23c: pop2
      // 23d: pop2
      // 23e: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 241: areturn
      // 242: ldc2_w -1873449602654902741
      // 245: lload 3
      // 246: pop2
      // 247: pop2
      // 248: checkcast net/minecraft/class_151
      // 24b: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 24e: athrow
      // 24f: aload 6
      // 251: aload 0
      // 252: ldc2_w -1857465328803037203
      // 255: lload 3
      // 256: pop2
      // 257: pop2
      // 258: checkcast net/minecraft/class_1297
      // 25b: invokeinterface org/rusherhack/client/api/system/Entities.isPassiveMob (Lnet/minecraft/class_1297;)Z 2
      // 260: aload 5
      // 262: ifnull 2aa
      // 265: ifeq 299
      // 268: goto 278
      // 26b: ldc2_w -1873449602654902741
      // 26e: lload 3
      // 26f: pop2
      // 270: pop2
      // 271: checkcast net/minecraft/class_151
      // 274: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 277: athrow
      // 278: aload 1
      // 279: ldc2_w -1870383414735563397
      // 27c: lload 3
      // 27d: pop2
      // 27e: pop2
      // 27f: getfield org/rusherhack/client/impl/Module_6E4AC5.ɒ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 282: ldc2_w -1873046101455738451
      // 285: lload 3
      // 286: pop2
      // 287: pop2
      // 288: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 28b: areturn
      // 28c: ldc2_w -1873449602654902741
      // 28f: lload 3
      // 290: pop2
      // 291: pop2
      // 292: checkcast net/minecraft/class_151
      // 295: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 298: athrow
      // 299: aload 6
      // 29b: aload 0
      // 29c: ldc2_w -1867636927671804645
      // 29f: lload 3
      // 2a0: pop2
      // 2a1: pop2
      // 2a2: checkcast net/minecraft/class_1297
      // 2a5: invokeinterface org/rusherhack/client/api/system/Entities.isNeutralMob (Lnet/minecraft/class_1297;)Z 2
      // 2aa: aload 5
      // 2ac: ifnull 2f4
      // 2af: ifeq 2e3
      // 2b2: goto 2c2
      // 2b5: ldc2_w -1873449602654902741
      // 2b8: lload 3
      // 2b9: pop2
      // 2ba: pop2
      // 2bb: checkcast net/minecraft/class_151
      // 2be: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2c1: athrow
      // 2c2: aload 1
      // 2c3: ldc2_w -1871994378985561902
      // 2c6: lload 3
      // 2c7: pop2
      // 2c8: pop2
      // 2c9: getfield org/rusherhack/client/impl/Module_6E4AC5.ϟ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 2cc: ldc2_w -1873046101455738451
      // 2cf: lload 3
      // 2d0: pop2
      // 2d1: pop2
      // 2d2: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 2d5: areturn
      // 2d6: ldc2_w -1873449602654902741
      // 2d9: lload 3
      // 2da: pop2
      // 2db: pop2
      // 2dc: checkcast net/minecraft/class_151
      // 2df: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2e2: athrow
      // 2e3: aload 6
      // 2e5: aload 0
      // 2e6: ldc2_w -1870593945085485242
      // 2e9: lload 3
      // 2ea: pop2
      // 2eb: pop2
      // 2ec: checkcast net/minecraft/class_1297
      // 2ef: invokeinterface org/rusherhack/client/api/system/Entities.isHostileMob (Lnet/minecraft/class_1297;)Z 2
      // 2f4: aload 5
      // 2f6: ifnull 33e
      // 2f9: ifeq 32d
      // 2fc: goto 30c
      // 2ff: ldc2_w -1873449602654902741
      // 302: lload 3
      // 303: pop2
      // 304: pop2
      // 305: checkcast net/minecraft/class_151
      // 308: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 30b: athrow
      // 30c: aload 1
      // 30d: ldc2_w -1870405997113288623
      // 310: lload 3
      // 311: pop2
      // 312: pop2
      // 313: getfield org/rusherhack/client/impl/Module_6E4AC5.ӑ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 316: ldc2_w -1873046101455738451
      // 319: lload 3
      // 31a: pop2
      // 31b: pop2
      // 31c: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 31f: areturn
      // 320: ldc2_w -1873449602654902741
      // 323: lload 3
      // 324: pop2
      // 325: pop2
      // 326: checkcast net/minecraft/class_151
      // 329: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32c: athrow
      // 32d: aload 6
      // 32f: aload 0
      // 330: ldc2_w -1856196308263176343
      // 333: lload 3
      // 334: pop2
      // 335: pop2
      // 336: checkcast net/minecraft/class_1297
      // 339: invokeinterface org/rusherhack/client/api/system/Entities.isVehicleEntity (Lnet/minecraft/class_1297;)Z 2
      // 33e: aload 5
      // 340: ifnull 37b
      // 343: ifeq 377
      // 346: goto 356
      // 349: ldc2_w -1873449602654902741
      // 34c: lload 3
      // 34d: pop2
      // 34e: pop2
      // 34f: checkcast net/minecraft/class_151
      // 352: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 355: athrow
      // 356: aload 1
      // 357: ldc2_w -1869548383665265835
      // 35a: lload 3
      // 35b: pop2
      // 35c: pop2
      // 35d: getfield org/rusherhack/client/impl/Module_6E4AC5.ӏ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 360: ldc2_w -1873046101455738451
      // 363: lload 3
      // 364: pop2
      // 365: pop2
      // 366: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 369: areturn
      // 36a: ldc2_w -1873449602654902741
      // 36d: lload 3
      // 36e: pop2
      // 36f: pop2
      // 370: checkcast net/minecraft/class_151
      // 373: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 376: athrow
      // 377: aload 0
      // 378: instanceof net/minecraft/class_1511
      // 37b: aload 5
      // 37d: ifnull 3b8
      // 380: ifeq 3b4
      // 383: goto 393
      // 386: ldc2_w -1873449602654902741
      // 389: lload 3
      // 38a: pop2
      // 38b: pop2
      // 38c: checkcast net/minecraft/class_151
      // 38f: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 392: athrow
      // 393: aload 1
      // 394: ldc2_w -1870829004330623892
      // 397: lload 3
      // 398: pop2
      // 399: pop2
      // 39a: getfield org/rusherhack/client/impl/Module_6E4AC5.Ł Lorg/rusherhack/client/api/setting/ColorSetting;
      // 39d: ldc2_w -1873046101455738451
      // 3a0: lload 3
      // 3a1: pop2
      // 3a2: pop2
      // 3a3: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 3a6: areturn
      // 3a7: ldc2_w -1873449602654902741
      // 3aa: lload 3
      // 3ab: pop2
      // 3ac: pop2
      // 3ad: checkcast net/minecraft/class_151
      // 3b0: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b3: athrow
      // 3b4: aload 0
      // 3b5: instanceof net/minecraft/class_1542
      // 3b8: ifeq 3dc
      // 3bb: aload 1
      // 3bc: ldc2_w -1869242023207779659
      // 3bf: lload 3
      // 3c0: pop2
      // 3c1: pop2
      // 3c2: getfield org/rusherhack/client/impl/Module_6E4AC5.ҷ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 3c5: ldc2_w -1873046101455738451
      // 3c8: lload 3
      // 3c9: pop2
      // 3ca: pop2
      // 3cb: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 3ce: areturn
      // 3cf: ldc2_w -1873449602654902741
      // 3d2: lload 3
      // 3d3: pop2
      // 3d4: pop2
      // 3d5: checkcast net/minecraft/class_151
      // 3d8: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3db: athrow
      // 3dc: aload 1
      // 3dd: ldc2_w -1873348579958128221
      // 3e0: lload 3
      // 3e1: pop2
      // 3e2: pop2
      // 3e3: getfield org/rusherhack/client/impl/Module_6E4AC5.ɛ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 3e6: ldc2_w -1873046101455738451
      // 3e9: lload 3
      // 3ea: pop2
      // 3eb: pop2
      // 3ec: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 3ef: areturn
   }

   public Module_6E4AC5() {
      long var1 = a ^ 12704841354449L;
      int var10005 = 23576;
      long var10006 = 6630447593717790306L ^ var1;
      short var190 = 15482;
      long var10007 = 960727273441793544L ^ var1;
      var10007 = 2447250347387177927L;
      super("Colors", "Configure various color settings", ModuleCategory.CLIENT);
      short var10008 = 13316;
      long var10009 = 5024434090751860321L ^ var1;
      var10009 = 2438703355284753034L;
      String var227 = "Theme";
      var10009 = 2447397157189972246L;
      C_EAF67A var113 = new C_EAF67A(this, var227, Color.WHITE);
      int var191 = 3 & 4;
      int var228 = 1;
      var10007 = 2439578091017359303L;
      ColorSetting var114 = var113.setShouldSerialize((boolean)var191);
      int var192 = 3 & 4;
      var228 = (boolean)1;
      var10007 = 2436105675136266146L;
      this.Ը = var114.setThemeSyncAllowed((boolean)var192);
      short var193 = 28227;
      var10007 = 5643416810130850871L ^ var1;
      var10007 = 2447099878890774955L;
      this.Ϲ = new NullSetting("Rainbow Settings");
      var10005 = (short)30745;
      var10006 = 3133414528864113256L ^ var1;
      var10006 = 2438703355284753034L;
      String var116 = "Mode";
      var10006 = 2435712335471164058L;
      this.ʖ = new EnumSetting<>(var116, Enum_01F42B.RAINBOW);
      int var10004 = 16255;
      long var117 = 8492848629914408222L ^ var1;
      long var118 = 2447099878890774955L;
      String var94 = "Speed";
      var10006 = 2432206873158841194L;
      Float var119 = 1.0F;
      var10007 = 2432206873158841194L;
      Float var198 = 0.0F;
      long var230 = 2432206873158841194L;
      this.Ԥ = new NumberSetting<>(var94, var119, var198, 5.0F);
      int var10003 = 23613;
      long var95 = 5361077766437434962L ^ var1;
      long var96 = 2438703355284753034L;
      String var48 = "Saturation";
      var10004 = c<"c">(19926, 5025317894296092467L ^ var1);
      boolean var199 = true;
      long var120 = 2435419827764564161L;
      Integer var98 = var10004;
      var10005 = 3 ^ 3;
      boolean var217 = true;
      var10006 = 2435419827764564161L;
      Integer var122 = var10005;
      int var201 = c<"c">(30904, 376289270240381505L ^ var1);
      var228 = (boolean)1;
      var10007 = 2435419827764564161L;
      NumberSetting var10001 = new NumberSetting<>(var48, var98, var122, var201);
      BooleanSupplier var10002 = () -> {
         long var1x = a ^ 113866136818339L;
         long var10001x = 9202714826810980570L;
         var10001x = 9204969189601386122L;
         Enum_01F42B var10000x = this.ʖ.getValue();
         var10001x = 9205093168350422248L;
         long var10002x = 9204174813012903551L;
         return var10000x.equals(Enum_01F42B.RAINBOW);
      };
      long var49 = 2433579592417804433L;
      this.ք = var10001.setVisibility(var10002);
      short var34 = 6415;
      long var50 = 1418173065376772961L ^ var1;
      long var51 = 2447099878890774955L;
      String var35 = "Brightness";
      var10003 = c<"c">(29502, 6573225285561778648L ^ var1);
      boolean var123 = true;
      long var99 = 2435419827764564161L;
      Integer var53 = var10003;
      int var100 = 3 ^ 3;
      boolean var202 = true;
      long var124 = 2435419827764564161L;
      Integer var101 = var100;
      int var125 = c<"c">(29502, 6573225285561778648L ^ var1);
      boolean var219 = true;
      var10006 = 2435419827764564161L;
      var10001 = new NumberSetting<>(var35, var53, var101, var125);
      var10002 = () -> {
         long var1x = a ^ 78675795782429L;
         long var10001x = 5046490510910734692L;
         var10001x = 5044241265624098612L;
         Enum_01F42B var10000x = this.ʖ.getValue();
         var10001x = 5044365245302824278L;
         long var10002x = 5045698698374578113L;
         return var10000x.equals(Enum_01F42B.RAINBOW);
      };
      long var54 = 2433579592417804433L;
      this.Ъ = var10001.setVisibility(var10002);
      long var10000 = 2433815243429209915L;
      C_0737C0.ʋ();
      short var55 = 4802;
      long var102 = 6607018173175838908L ^ var1;
      long var103 = 2438703355284753034L;
      String var56 = "Start";
      long var104 = 2432317353051318227L;
      ColorSetting var14 = new ColorSetting(var56, Color.BLUE);
      int var37 = 5 >> 3;
      boolean var105 = true;
      long var57 = 2432740911054024994L;
      ColorSetting var15 = var14.setRainbowAllowed((boolean)var37);
      int var38 = 2 & 5;
      boolean var106 = true;
      long var58 = 2438814470377312812L;
      ColorSetting var16 = var15.setAlphaAllowed((boolean)var38);
      int var39 = 3 ^ 3;
      boolean var107 = true;
      long var59 = 2436105675136266146L;
      ColorSetting var40 = var16.setThemeSyncAllowed((boolean)var39);
      BooleanSupplier var60 = () -> {
         long var1x = a ^ 55692878389766L;
         long var10001x = -3525252768034895745L;
         var10001x = -3522998405129064913L;
         Enum_01F42B var10000x = this.ʖ.getValue();
         var10001x = -3521068837557397588L;
         long var10002x = -3522209553810458918L;
         return var10000x.equals(Enum_01F42B.GRADIENT);
      };
      long var108 = 2446961875494492524L;
      this.e = var40.setVisibility(var60);

      try {
         short var41 = 5575;
         long var61 = 7531261742541225919L ^ var1;
         long var62 = 2447099878890774955L;
         String var42 = "End";
         long var63 = 2435827402584319948L;
         ColorSetting var5 = new ColorSetting(var42, Color.CYAN);
         int var18 = 2 & 5;
         boolean var64 = true;
         long var43 = 2432740911054024994L;
         ColorSetting var6 = var5.setRainbowAllowed((boolean)var18);
         int var19 = 3 & 4;
         boolean var65 = true;
         long var44 = 2438814470377312812L;
         ColorSetting var7 = var6.setAlphaAllowed((boolean)var19);
         int var20 = 3 & 4;
         boolean var66 = true;
         long var45 = 2436105675136266146L;
         ColorSetting var21 = var7.setThemeSyncAllowed((boolean)var20);
         var10002 = () -> {
            long var1x = a ^ 41217334330444L;
            long var10001x = 2979657352824270389L;
            var10001x = 2977403022221133925L;
            Enum_01F42B var10000x = this.ʖ.getValue();
            var10001x = 2983829742921740774L;
            long var10002x = 2978162248243613840L;
            return var10000x.equals(Enum_01F42B.GRADIENT);
         };
         long var67 = 2446961875494492524L;
         this.ɠ = var21.setVisibility(var10002);
         short var10022 = 14259;
         long var10023 = 593984759394999767L ^ var1;
         var10023 = 2438703355284753034L;
         this.й = new NullSetting("Entities");
         var10022 = 29031;
         var10023 = 5683036774318824193L ^ var1;
         var10023 = 2447099878890774955L;
         String var362 = "Friends";
         var10023 = 2435827402584319948L;
         ColorSetting var10020 = new ColorSetting(var362, Color.CYAN);
         int var10021 = 3 ^ 3;
         boolean var371 = true;
         long var363 = 2438814470377312812L;
         this.ȶ = var10020.setAlphaAllowed((boolean)var10021);
         short var354 = 29142;
         long var364 = 688770709996657581L ^ var1;
         long var365 = 2438703355284753034L;
         String var355 = "Enemies";
         int var10024 = c<"c">(24720, 45142417422586490L ^ var1);
         int var10026 = 1;
         int var10025 = 5 >> 3;
         boolean var10027 = true;
         var10026 = 3 ^ 3;
         boolean var10028 = true;
         ColorSetting var10019 = new ColorSetting(var355, new Color(var10024, var10025, var10026));
         int var346 = 2 & 5;
         boolean var366 = true;
         long var356 = 2438814470377312812L;
         this.Ȃ = var10019.setAlphaAllowed((boolean)var346);
         short var347 = 16588;
         long var357 = 6714430438317943484L ^ var1;
         long var358 = 2447099878890774955L;
         String var348 = "Players";
         long var359 = 2432149715255960199L;
         ColorSetting var10018 = new ColorSetting(var348, Color.RED);
         int var338 = 5 >> 3;
         boolean var360 = true;
         long var349 = 2438814470377312812L;
         this.Ԛ = var10018.setAlphaAllowed((boolean)var338);
         short var339 = 19340;
         long var350 = 4100186415741100538L ^ var1;
         long var351 = 2438703355284753034L;
         String var340 = "Hostiles";
         long var352 = 2432149715255960199L;
         ColorSetting var10017 = new ColorSetting(var340, Color.RED);
         int var329 = 3 >> 2;
         boolean var353 = true;
         long var341 = 2438814470377312812L;
         this.ӑ = var10017.setAlphaAllowed((boolean)var329);
         short var330 = 12564;
         long var342 = 4638877163656518499L ^ var1;
         long var343 = 2447099878890774955L;
         String var331 = "Passives";
         long var344 = 2436397953237704177L;
         ColorSetting var10016 = new ColorSetting(var331, Color.GREEN);
         int var319 = 3 & 4;
         boolean var345 = true;
         long var332 = 2438814470377312812L;
         this.ɒ = var10016.setAlphaAllowed((boolean)var319);
         short var320 = 23220;
         long var333 = 4451335207603663069L ^ var1;
         long var334 = 2438703355284753034L;
         String var321 = "Neutrals";
         long var335 = 2439735474600679172L;
         ColorSetting var10015 = new ColorSetting(var321, Color.ORANGE);
         int var307 = 3 & 4;
         boolean var336 = true;
         long var322 = 2438814470377312812L;
         this.ϟ = var10015.setAlphaAllowed((boolean)var307);
         short var308 = 15880;
         long var323 = 8929962357938001003L ^ var1;
         long var324 = 2447099878890774955L;
         String var309 = "EndCrystals";
         long var325 = 2433363128871304443L;
         ColorSetting var10014 = new ColorSetting(var309, Color.MAGENTA);
         int var294 = 3 >> 2;
         boolean var326 = true;
         long var310 = 2438814470377312812L;
         this.Ł = var10014.setAlphaAllowed((boolean)var294);
         short var295 = 16460;
         long var311 = 7245210253125380651L ^ var1;
         long var312 = 2438703355284753034L;
         String var296 = "Vehicles";
         long var313 = 2447144647491212462L;
         ColorSetting var10013 = new ColorSetting(var296, Color.YELLOW);
         int var281 = 5 >> 3;
         boolean var314 = true;
         long var297 = 2438814470377312812L;
         this.ӏ = var10013.setAlphaAllowed((boolean)var281);
         short var282 = 10136;
         long var298 = 6964582514074488309L ^ var1;
         long var299 = 2447099878890774955L;
         String var283 = "Items";
         long var300 = 2447144647491212462L;
         ColorSetting var10012 = new ColorSetting(var283, Color.YELLOW);
         int var271 = 5 >> 3;
         boolean var301 = true;
         long var284 = 2438814470377312812L;
         this.ҷ = var10012.setAlphaAllowed((boolean)var271);
         short var272 = 23863;
         long var285 = 8810112201347462997L ^ var1;
         long var286 = 2438703355284753034L;
         String var273 = "Misc";
         long var287 = 2433173992010936027L;
         ColorSetting var10011 = new ColorSetting(var273, Color.GRAY);
         int var264 = 3 ^ 3;
         boolean var288 = true;
         long var274 = 2438814470377312812L;
         this.ɛ = var10011.setAlphaAllowed((boolean)var264);
         short var265 = 22535;
         long var275 = 2397852295629697662L ^ var1;
         long var276 = 2447099878890774955L;
         this.Ɨ = new NullSetting("Block Entities");
         short var257 = 31820;
         long var266 = 5845792389569566240L ^ var1;
         long var267 = 2438703355284753034L;
         String var258 = "Chests";
         int var289 = c<"c">(545, 9174459906963140808L ^ var1);
         boolean var315 = true;
         int var302 = c<"c">(32565, 3214257947705511383L ^ var1);
         boolean var327 = true;
         int var316 = 2 & 5;
         boolean var337 = true;
         ColorSetting var243 = new ColorSetting(var258, new Color(var289, var302, var316));
         int var10010 = 3 ^ 3;
         boolean var268 = true;
         long var259 = 2438814470377312812L;
         this.а = var243.setAlphaAllowed((boolean)var10010);
         short var251 = 18243;
         long var260 = 4999747051667713315L ^ var1;
         long var261 = 2447099878890774955L;
         String var252 = "EnderChests";
         int var277 = c<"c">(22005, 6243664393768380190L ^ var1);
         boolean var303 = true;
         int var290 = 3 & 4;
         boolean var317 = true;
         int var304 = c<"c">(16422, 1923579756684456647L ^ var1);
         boolean var328 = true;
         ColorSetting var232 = new ColorSetting(var252, new Color(var277, var290, var304));
         int var244 = 5 >> 3;
         boolean var262 = true;
         long var253 = 2438814470377312812L;
         this.ñ = var232.setAlphaAllowed((boolean)var244);
         short var245 = 11341;
         long var254 = 9014724457614378545L ^ var1;
         long var255 = 2438703355284753034L;
         String var246 = "ShulkerBoxes";
         int var269 = c<"c">(16422, 1923579756684456647L ^ var1);
         boolean var291 = true;
         int var278 = 3 >> 2;
         boolean var305 = true;
         int var292 = c<"c">(27704, 8671547790015307478L ^ var1);
         boolean var318 = true;
         ColorSetting var220 = new ColorSetting(var246, new Color(var269, var278, var292));
         var228 = 2 & 5;
         boolean var256 = true;
         var10009 = 2438814470377312812L;
         this.ȯ = var220.setAlphaAllowed((boolean)var228);
         short var234 = 20027;
         var10009 = 4365707373988144206L ^ var1;
         var10009 = 2447099878890774955L;
         String var235 = "Barrels";
         int var263 = c<"c">(31869, 6816054984506019473L ^ var1);
         boolean var279 = true;
         int var270 = c<"c">(29502, 6573225285561778648L ^ var1);
         boolean var293 = true;
         int var280 = c<"c">(152, 8999801973766091383L ^ var1);
         boolean var306 = true;
         ColorSetting var204 = new ColorSetting(var235, new Color(var263, var270, var280));
         int var221 = 3 & 4;
         boolean var250 = true;
         long var236 = 2438814470377312812L;
         this.Ӱ = var204.setAlphaAllowed((boolean)var221);
         short var222 = 30040;
         long var237 = 4262166269201080107L ^ var1;
         long var238 = 2438703355284753034L;
         String var223 = "Misc";
         long var239 = 2433173992010936027L;
         ColorSetting var126 = new ColorSetting(var223, Color.GRAY);
         int var205 = 3 ^ 3;
         boolean var240 = true;
         var10007 = 2438814470377312812L;
         this.F = var126.setAlphaAllowed((boolean)var205);
         short var206 = 19000;
         var10007 = 2472972268538028103L ^ var1;
         var10007 = 2447099878890774955L;
         this.ɗ = new NullSetting("Distance Colors");
         short var127 = 8540;
         var10006 = 8875341228087708449L ^ var1;
         var10006 = 2438703355284753034L;
         String var128 = "Far";
         var10006 = 2436397953237704177L;
         ColorSetting var68 = new ColorSetting(var128, Color.GREEN);
         int var109 = 5 >> 3;
         boolean var210 = true;
         long var129 = 2438814470377312812L;
         this.θ = var68.setAlphaAllowed((boolean)var109);
         short var110 = 6150;
         long var130 = 6941577611047121518L ^ var1;
         long var131 = 2447099878890774955L;
         String var111 = "Close";
         long var132 = 2432149715255960199L;
         ColorSetting var47 = new ColorSetting(var111, Color.RED);
         int var69 = 2 & 5;
         int var133 = 1;
         long var112 = 2438814470377312812L;
         this.Թ = var47.setAlphaAllowed((boolean)var69);
         long var22 = 2438989092890839579L;
         NullSetting var8 = this.Ϲ;
         int var23 = c<"c">(14107, 2363495239917553142L ^ var1);
         int var70 = 1;
         Setting[] var24 = new Setting[var23];
         var70 = (boolean)1;
         var70 = 3 ^ 3;
         var133 = (boolean)1;
         long var135 = 2433334001988314792L;
         var24[var70] = this.ʖ;
         var70 = 3 & 5;
         var133 = 3 & 5;
         long var137 = 2432378572250991458L;
         var24[var70] = this.Ԥ;
         int var138 = 1;
         long var139 = 2432696783733500592L;
         var24[2] = this.ք;
         var138 = (boolean)1;
         long var141 = 2432453915295925461L;
         var24[3] = this.Ъ;
         var138 = (boolean)1;
         long var143 = 2439313292221999554L;
         var24[4] = this.e;
         var138 = (boolean)1;
         long var145 = 2435281121866400784L;
         var24[5] = this.ɠ;
         d<"¥">(var8, var24, 2439112688491647034L, var1);
         long var25 = 2447697038772445917L;
         NullSetting var9 = this.й;
         int var26 = c<"c">(2859, 7343367975450311107L ^ var1);
         int var74 = 1;
         Setting[] var27 = new Setting[var26];
         var74 = (boolean)1;
         var74 = 5 >> 3;
         var138 = (boolean)1;
         long var147 = 2436075947902019346L;
         var27[var74] = this.ȶ;
         var74 = 5 >> 2;
         var138 = 5 >> 2;
         long var149 = 2434271511894582554L;
         var27[var74] = this.Ȃ;
         int var150 = 1;
         long var151 = 2436296463938641222L;
         var27[2] = this.Ԛ;
         var150 = (boolean)1;
         long var153 = 2433852299438301085L;
         var27[3] = this.ӑ;
         var150 = (boolean)1;
         long var155 = 2433962858768454327L;
         var27[4] = this.ɒ;
         var150 = (boolean)1;
         long var157 = 2434595156994647838L;
         var27[5] = this.ϟ;
         var74 = c<"c">(24279, 8416753654454168631L ^ var1);
         var150 = (boolean)1;
         long var159 = 2433428742432152480L;
         var27[var74] = this.Ł;
         var74 = c<"c">(15562, 2066103583587683885L ^ var1);
         var150 = (boolean)1;
         long var161 = 2432572465470055577L;
         var27[var74] = this.ӏ;
         var74 = c<"c">(1149, 1257068089509279385L ^ var1);
         var150 = (boolean)1;
         long var163 = 2432825788382512505L;
         var27[var74] = this.ҷ;
         var74 = c<"c">(3321, 1112617681971314202L ^ var1);
         var150 = (boolean)1;
         long var165 = 2435527137048512111L;
         var27[var74] = this.ɛ;
         d<"¥">(var9, var27, 2439112688491647034L, var1);
         long var28 = 2447544402368689497L;
         NullSetting var10 = this.Ɨ;
         int var82 = 1;
         Setting[] var29 = new Setting[5];
         var82 = (boolean)1;
         var82 = 5 >> 3;
         var150 = (boolean)1;
         long var167 = 2434169259606015136L;
         var29[var82] = this.а;
         var82 = 3 >> 1;
         var150 = 3 >> 1;
         long var169 = 2433533316520315303L;
         var29[var82] = this.ñ;
         int var170 = 1;
         long var171 = 2434999808897017246L;
         var29[2] = this.ȯ;
         var170 = (boolean)1;
         long var173 = 2439647178951879647L;
         var29[3] = this.Ӱ;
         var170 = (boolean)1;
         long var175 = 2433227500627531421L;
         var29[4] = this.F;
         d<"¥">(var10, var29, 2439112688491647034L, var1);
         long var30 = 2435984351321279642L;
         NullSetting var11 = this.ɗ;
         int var86 = 1;
         Setting[] var31 = new Setting[2];
         var86 = (boolean)1;
         var86 = 5 >> 3;
         var170 = (boolean)1;
         long var177 = 2436340540118635388L;
         var31[var86] = this.θ;
         var86 = 2 ^ 3;
         var170 = 2 ^ 3;
         long var179 = 2435041588123235014L;
         var31[var86] = this.Թ;
         d<"¥">(var11, var31, 2439112688491647034L, var1);
         int var90 = 1;
         Setting[] var32 = new Setting[5];
         var90 = (boolean)1;
         var90 = 3 & 4;
         int var180 = 1;
         long var181 = 2447290308477156643L;
         var32[var90] = this.Ը;
         var90 = 3 >> 1;
         var180 = 3 >> 1;
         long var183 = 2438989092890839579L;
         var32[var90] = this.Ϲ;
         boolean var184 = true;
         long var185 = 2447697038772445917L;
         var32[2] = this.й;
         var184 = true;
         long var187 = 2447544402368689497L;
         var32[3] = this.Ɨ;
         var184 = true;
         long var189 = 2435984351321279642L;
         var32[4] = this.ɗ;
         d<"¥">(this, var32, 2432229163909317108L, var1);
         long var33 = 2434087055872815759L;
         ü = this;
         var10000 = 2439380828447357141L;
         if (Setting.ԉ()) {
            d<"Y">(new Setting[5], 2445556101907386069L, var1);
         }
      } catch (class_151 var4) {
         long var17 = 2435347755962245607L;
         throw a(var4);
      }
   }

   @Override
   public int getRainbowColor(ColorSetting param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_6E4AC5.a J
      // 003: ldc2_w 70830090187257
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 2084865313242110483
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_0737C0.ʋ ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 5
      // 013: aload 0
      // 014: astore 6
      // 016: aload 1
      // 017: ldc2_w 2078914113753874612
      // 01a: lload 3
      // 01b: pop2
      // 01c: pop2
      // 01d: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getRainbowMode ()Lorg/rusherhack/client/api/setting/ColorSetting$RainbowMode;
      // 020: dup
      // 021: astore 0
      // 022: ldc2_w 2085648326446913548
      // 025: lload 3
      // 026: pop2
      // 027: pop2
      // 028: getstatic org/rusherhack/client/api/setting/ColorSetting$RainbowMode.DEFAULT Lorg/rusherhack/client/api/setting/ColorSetting$RainbowMode;
      // 02b: ldc2_w 2085991920864177411
      // 02e: lload 3
      // 02f: pop2
      // 030: pop2
      // 031: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 034: aload 5
      // 036: ifnull 09a
      // 039: ifeq 0b6
      // 03c: goto 04c
      // 03f: ldc2_w 2081890104086863055
      // 042: lload 3
      // 043: pop2
      // 044: pop2
      // 045: checkcast net/minecraft/class_151
      // 048: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04b: athrow
      // 04c: aload 6
      // 04e: aload 5
      // 050: ifnull 0a9
      // 053: goto 063
      // 056: ldc2_w 2081890104086863055
      // 059: lload 3
      // 05a: pop2
      // 05b: pop2
      // 05c: checkcast net/minecraft/class_151
      // 05f: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 062: athrow
      // 063: ldc2_w 2084246905620503424
      // 066: lload 3
      // 067: pop2
      // 068: pop2
      // 069: getfield org/rusherhack/client/impl/Module_6E4AC5.ʖ Lorg/rusherhack/core/setting/EnumSetting;
      // 06c: ldc2_w 2081992688892476880
      // 06f: lload 3
      // 070: pop2
      // 071: pop2
      // 072: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 075: checkcast org/rusherhack/client/impl/Enum_01F42B
      // 078: ldc2_w 2080051975798867027
      // 07b: lload 3
      // 07c: pop2
      // 07d: pop2
      // 07e: getstatic org/rusherhack/client/impl/Enum_01F42B.GRADIENT Lorg/rusherhack/client/impl/Enum_01F42B;
      // 081: ldc2_w 2081203845442381093
      // 084: lload 3
      // 085: pop2
      // 086: pop2
      // 087: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 08a: goto 09a
      // 08d: ldc2_w 2081890104086863055
      // 090: lload 3
      // 091: pop2
      // 092: pop2
      // 093: checkcast net/minecraft/class_151
      // 096: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 099: athrow
      // 09a: ifeq 0ac
      // 09d: ldc2_w 2079792704484779945
      // 0a0: lload 3
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: getstatic org/rusherhack/client/api/setting/ColorSetting$RainbowMode.GRADIENT Lorg/rusherhack/client/api/setting/ColorSetting$RainbowMode;
      // 0a6: astore 0
      // 0a7: aload 6
      // 0a9: goto 0b8
      // 0ac: ldc2_w 2081761145972346448
      // 0af: lload 3
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: getstatic org/rusherhack/client/api/setting/ColorSetting$RainbowMode.RAINBOW Lorg/rusherhack/client/api/setting/ColorSetting$RainbowMode;
      // 0b5: astore 0
      // 0b6: aload 6
      // 0b8: ldc2_w 2083408001298462282
      // 0bb: lload 3
      // 0bc: pop2
      // 0bd: pop2
      // 0be: getfield org/rusherhack/client/impl/Module_6E4AC5.Ԥ Lorg/rusherhack/core/setting/NumberSetting;
      // 0c1: ldc2_w 2081992688892476880
      // 0c4: lload 3
      // 0c5: pop2
      // 0c6: pop2
      // 0c7: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0ca: checkcast java/lang/Float
      // 0cd: ldc2_w 2080858756873861027
      // 0d0: lload 3
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: invokevirtual java/lang/Float.floatValue ()F
      // 0d6: fstore 7
      // 0d8: aload 0
      // 0d9: ldc2_w 2081761145972346448
      // 0dc: lload 3
      // 0dd: pop2
      // 0de: pop2
      // 0df: getstatic org/rusherhack/client/api/setting/ColorSetting$RainbowMode.RAINBOW Lorg/rusherhack/client/api/setting/ColorSetting$RainbowMode;
      // 0e2: ldc2_w 2085991920864177411
      // 0e5: lload 3
      // 0e6: pop2
      // 0e7: pop2
      // 0e8: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 0eb: aload 5
      // 0ed: ifnull 1c2
      // 0f0: ifeq 16a
      // 0f3: goto 103
      // 0f6: ldc2_w 2081890104086863055
      // 0f9: lload 3
      // 0fa: pop2
      // 0fb: pop2
      // 0fc: checkcast net/minecraft/class_151
      // 0ff: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 102: athrow
      // 103: aload 6
      // 105: ldc2_w 2083731973128886168
      // 108: lload 3
      // 109: pop2
      // 10a: pop2
      // 10b: getfield org/rusherhack/client/impl/Module_6E4AC5.ք Lorg/rusherhack/core/setting/NumberSetting;
      // 10e: ldc2_w 2081992688892476880
      // 111: lload 3
      // 112: pop2
      // 113: pop2
      // 114: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 117: checkcast java/lang/Integer
      // 11a: ldc2_w 2080487261526983476
      // 11d: lload 3
      // 11e: pop2
      // 11f: pop2
      // 120: invokevirtual java/lang/Integer.intValue ()I
      // 123: i2f
      // 124: ldc 100.0
      // 126: fdiv
      // 127: fstore 0
      // 128: aload 6
      // 12a: ldc2_w 2083341540048763389
      // 12d: lload 3
      // 12e: pop2
      // 12f: pop2
      // 130: getfield org/rusherhack/client/impl/Module_6E4AC5.Ъ Lorg/rusherhack/core/setting/NumberSetting;
      // 133: ldc2_w 2081992688892476880
      // 136: lload 3
      // 137: pop2
      // 138: pop2
      // 139: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 13c: checkcast java/lang/Integer
      // 13f: ldc2_w 2080487261526983476
      // 142: lload 3
      // 143: pop2
      // 144: pop2
      // 145: invokevirtual java/lang/Integer.intValue ()I
      // 148: i2f
      // 149: ldc 100.0
      // 14b: fdiv
      // 14c: fstore 8
      // 14e: aload 1
      // 14f: ldc2_w 2082773069423269660
      // 152: lload 3
      // 153: pop2
      // 154: pop2
      // 155: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getRainbowOffset ()I
      // 158: iload 2
      // 159: iadd
      // 15a: i2l
      // 15b: fload 7
      // 15d: fload 0
      // 15e: fload 8
      // 160: ldc2_w 2084675724042780422
      // 163: lload 3
      // 164: pop2
      // 165: pop2
      // 166: invokestatic org/rusherhack/core/utils/ColorUtils.getRainbowRGB (JFFF)I
      // 169: ireturn
      // 16a: bipush 2
      // 16b: bipush 1
      // 16c: dup
      // 16d: pop2
      // 16e: anewarray 233
      // 171: bipush 1
      // 172: dup
      // 173: pop2
      // 174: dup
      // 175: bipush 5
      // 176: bipush 3
      // 177: ishr
      // 178: bipush 1
      // 179: dup
      // 17a: pop2
      // 17b: aload 6
      // 17d: ldc2_w 2085841068855973098
      // 180: lload 3
      // 181: pop2
      // 182: pop2
      // 183: getfield org/rusherhack/client/impl/Module_6E4AC5.e Lorg/rusherhack/client/api/setting/ColorSetting;
      // 186: ldc2_w 2082332057515266889
      // 189: lload 3
      // 18a: pop2
      // 18b: pop2
      // 18c: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 18f: aastore
      // 190: dup
      // 191: bipush 5
      // 192: bipush 2
      // 193: ishr
      // 194: dup
      // 195: dup
      // 196: pop2
      // 197: aload 6
      // 199: ldc2_w 2081666480060823864
      // 19c: lload 3
      // 19d: pop2
      // 19e: pop2
      // 19f: getfield org/rusherhack/client/impl/Module_6E4AC5.ɠ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 1a2: ldc2_w 2082332057515266889
      // 1a5: lload 3
      // 1a6: pop2
      // 1a7: pop2
      // 1a8: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 1ab: aastore
      // 1ac: aload 1
      // 1ad: ldc2_w 2082773069423269660
      // 1b0: lload 3
      // 1b1: pop2
      // 1b2: pop2
      // 1b3: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getRainbowOffset ()I
      // 1b6: i2l
      // 1b7: fload 7
      // 1b9: ldc2_w 2080616155777096133
      // 1bc: lload 3
      // 1bd: invokedynamic Y (Ljava/lang/Object;JFJJ)I bsm=org/rusherhack/client/impl/Module_6E4AC5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: ireturn
   }

   @Override
   public Color getBlockEntityColor(class_2586 param1, Colors$ColorMode param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_6E4AC5.a J
      // 003: ldc2_w 135873123639920
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -8113280853044508262
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_0737C0.ʋ ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 5
      // 013: aload 0
      // 014: aload 2
      // 015: astore 0
      // 016: astore 2
      // 017: aload 0
      // 018: ldc2_w -8118546563332837697
      // 01b: lload 3
      // 01c: pop2
      // 01d: pop2
      // 01e: getstatic org/rusherhack/client/api/system/Colors$ColorMode.DISTANCE Lorg/rusherhack/client/api/system/Colors$ColorMode;
      // 021: ldc2_w -8114866304521967233
      // 024: lload 3
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 02a: aload 5
      // 02c: ifnull 111
      // 02f: ifeq 10d
      // 032: goto 042
      // 035: ldc2_w -8111713017694646458
      // 038: lload 3
      // 039: pop2
      // 03a: pop2
      // 03b: checkcast net/minecraft/class_151
      // 03e: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 041: athrow
      // 042: ldc2_w -8119839653880479678
      // 045: lload 3
      // 046: pop2
      // 047: pop2
      // 048: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 04b: ldc2_w -8112162840444459156
      // 04e: lload 3
      // 04f: pop2
      // 050: pop2
      // 051: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 054: ldc2_w -8111180816251988217
      // 057: lload 3
      // 058: pop2
      // 059: pop2
      // 05a: invokevirtual net/minecraft/class_1297.method_73189 ()Lnet/minecraft/class_243;
      // 05d: astore 0
      // 05e: aload 1
      // 05f: ldc2_w -8114728613023809674
      // 062: lload 3
      // 063: pop2
      // 064: pop2
      // 065: invokevirtual net/minecraft/class_2586.method_11016 ()Lnet/minecraft/class_2338;
      // 068: astore 6
      // 06a: aload 0
      // 06b: ldc2_w -8113143442835638829
      // 06e: lload 3
      // 06f: pop2
      // 070: pop2
      // 071: getfield net/minecraft/class_243.field_1352 D
      // 074: aload 0
      // 075: ldc2_w -8108013001578152348
      // 078: lload 3
      // 079: pop2
      // 07a: pop2
      // 07b: getfield net/minecraft/class_243.field_1351 D
      // 07e: aload 0
      // 07f: ldc2_w -8115170906884061405
      // 082: lload 3
      // 083: pop2
      // 084: pop2
      // 085: getfield net/minecraft/class_243.field_1350 D
      // 088: aload 6
      // 08a: ldc2_w -8107677242185296016
      // 08d: lload 3
      // 08e: pop2
      // 08f: pop2
      // 090: invokevirtual net/minecraft/class_2382.method_10263 ()I
      // 093: i2d
      // 094: ldc2_w 0.5
      // 097: dadd
      // 098: aload 6
      // 09a: ldc2_w -8112022328341875474
      // 09d: lload 3
      // 09e: pop2
      // 09f: pop2
      // 0a0: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 0a3: i2d
      // 0a4: ldc2_w 0.5
      // 0a7: dadd
      // 0a8: aload 6
      // 0aa: ldc2_w -8112363953258564430
      // 0ad: lload 3
      // 0ae: pop2
      // 0af: pop2
      // 0b0: invokevirtual net/minecraft/class_2382.method_10260 ()I
      // 0b3: i2d
      // 0b4: ldc2_w 0.5
      // 0b7: dadd
      // 0b8: ldc2_w -8112709466767756059
      // 0bb: lload 3
      // 0bc: pop2
      // 0bd: pop2
      // 0be: invokestatic org/rusherhack/core/utils/MathUtils.distance (DDDDDD)D
      // 0c1: dconst_0
      // 0c2: ldc2_w 100.0
      // 0c5: ldc2_w -8118742225988167801
      // 0c8: lload 3
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: invokestatic org/rusherhack/core/utils/MathUtils.clamp (DDD)D
      // 0ce: ldc2_w 100.0
      // 0d1: ddiv
      // 0d2: dstore 7
      // 0d4: new java/awt/Color
      // 0d7: dup
      // 0d8: aload 2
      // 0d9: ldc2_w -8112547047675405209
      // 0dc: lload 3
      // 0dd: pop2
      // 0de: pop2
      // 0df: getfield org/rusherhack/client/impl/Module_6E4AC5.Թ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 0e2: ldc2_w -8108200249405468473
      // 0e5: lload 3
      // 0e6: pop2
      // 0e7: pop2
      // 0e8: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 0eb: aload 2
      // 0ec: ldc2_w -8111283312943874595
      // 0ef: lload 3
      // 0f0: pop2
      // 0f1: pop2
      // 0f2: getfield org/rusherhack/client/impl/Module_6E4AC5.θ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 0f5: ldc2_w -8108200249405468473
      // 0f8: lload 3
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 0fe: dload 7
      // 100: ldc2_w -8114636876206609406
      // 103: lload 3
      // 104: pop2
      // 105: pop2
      // 106: invokestatic org/rusherhack/core/utils/ColorUtils.interpolateColor (IID)I
      // 109: invokespecial java/awt/Color.<init> (I)V
      // 10c: areturn
      // 10d: aload 1
      // 10e: instanceof net/minecraft/class_2595
      // 111: aload 5
      // 113: ifnull 14e
      // 116: ifeq 14a
      // 119: goto 129
      // 11c: ldc2_w -8111713017694646458
      // 11f: lload 3
      // 120: pop2
      // 121: pop2
      // 122: checkcast net/minecraft/class_151
      // 125: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 128: athrow
      // 129: aload 2
      // 12a: ldc2_w -8113630458283601407
      // 12d: lload 3
      // 12e: pop2
      // 12f: pop2
      // 130: getfield org/rusherhack/client/impl/Module_6E4AC5.а Lorg/rusherhack/client/api/setting/ColorSetting;
      // 133: ldc2_w -8111873527818059584
      // 136: lload 3
      // 137: pop2
      // 138: pop2
      // 139: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 13c: areturn
      // 13d: ldc2_w -8111713017694646458
      // 140: lload 3
      // 141: pop2
      // 142: pop2
      // 143: checkcast net/minecraft/class_151
      // 146: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 149: athrow
      // 14a: aload 1
      // 14b: instanceof net/minecraft/class_2611
      // 14e: aload 5
      // 150: ifnull 18b
      // 153: ifeq 187
      // 156: goto 166
      // 159: ldc2_w -8111713017694646458
      // 15c: lload 3
      // 15d: pop2
      // 15e: pop2
      // 15f: checkcast net/minecraft/class_151
      // 162: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 165: athrow
      // 166: aload 2
      // 167: ldc2_w -8114125655004731642
      // 16a: lload 3
      // 16b: pop2
      // 16c: pop2
      // 16d: getfield org/rusherhack/client/impl/Module_6E4AC5.ñ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 170: ldc2_w -8111873527818059584
      // 173: lload 3
      // 174: pop2
      // 175: pop2
      // 176: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 179: areturn
      // 17a: ldc2_w -8111713017694646458
      // 17d: lload 3
      // 17e: pop2
      // 17f: pop2
      // 180: checkcast net/minecraft/class_151
      // 183: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 186: athrow
      // 187: aload 1
      // 188: instanceof net/minecraft/class_2627
      // 18b: aload 5
      // 18d: ifnull 1c8
      // 190: ifeq 1c4
      // 193: goto 1a3
      // 196: ldc2_w -8111713017694646458
      // 199: lload 3
      // 19a: pop2
      // 19b: pop2
      // 19c: checkcast net/minecraft/class_151
      // 19f: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a2: athrow
      // 1a3: aload 2
      // 1a4: ldc2_w -8112201798942864577
      // 1a7: lload 3
      // 1a8: pop2
      // 1a9: pop2
      // 1aa: getfield org/rusherhack/client/impl/Module_6E4AC5.ȯ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 1ad: ldc2_w -8111873527818059584
      // 1b0: lload 3
      // 1b1: pop2
      // 1b2: pop2
      // 1b3: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 1b6: areturn
      // 1b7: ldc2_w -8111713017694646458
      // 1ba: lload 3
      // 1bb: pop2
      // 1bc: pop2
      // 1bd: checkcast net/minecraft/class_151
      // 1c0: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c3: athrow
      // 1c4: aload 1
      // 1c5: instanceof net/minecraft/class_3719
      // 1c8: ifeq 1ec
      // 1cb: aload 2
      // 1cc: ldc2_w -8108117380258904706
      // 1cf: lload 3
      // 1d0: pop2
      // 1d1: pop2
      // 1d2: getfield org/rusherhack/client/impl/Module_6E4AC5.Ӱ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 1d5: ldc2_w -8111873527818059584
      // 1d8: lload 3
      // 1d9: pop2
      // 1da: pop2
      // 1db: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 1de: areturn
      // 1df: ldc2_w -8111713017694646458
      // 1e2: lload 3
      // 1e3: pop2
      // 1e4: pop2
      // 1e5: checkcast net/minecraft/class_151
      // 1e8: invokestatic org/rusherhack/client/impl/Module_6E4AC5.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1eb: athrow
      // 1ec: aload 2
      // 1ed: ldc2_w -8113798123755194308
      // 1f0: lload 3
      // 1f1: pop2
      // 1f2: pop2
      // 1f3: getfield org/rusherhack/client/impl/Module_6E4AC5.F Lorg/rusherhack/client/api/setting/ColorSetting;
      // 1f6: ldc2_w -8111873527818059584
      // 1f9: lload 3
      // 1fa: pop2
      // 1fb: pop2
      // 1fc: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 1ff: areturn
   }

   static {
      b();
      long var11 = a ^ 72430848473445L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[30];
      int var18 = 0;
      String var17 = "=áA\u0091ÝÊñn\u0093¤²\u008f¹ É\u0092(#M\n35÷;9Ë©\u000f\u0085\u0086\u008d»\u0086\u0002«ÏêM¥\u0099\u001azË,=.\u0087\u000f¹-}\u009bv]ðMÁ g+4\u0091µm\u007fb?g\u0093Ì ûJÄ£\fÝ\u0012\u0005\n\u001fóa½ñ\u000b\u0085\u0017ór \u0015Ðí~\t1%(Æi¿´Pªxçç\u008au\u007f\u000fBûçgcÚÆ\u0015î\u000b\u0001\u001086ê\u008ck\nÚn\u0091vO\u0016Æ]>\u008a\u0010\u0097^tS\u0015\u0016¬\u0091Vâ\u0085\u0085\u000f`\u009eË\u0010\u0011.$w3ãTÄT\u0003ó\u009ec%åÇ8çÌ\u0011?^\u009e\u0098\u0084\u0014q>|)\u0000\u0001ÂÑËð\u0016¾v>\u0085óô%\u001fºIÅ¹D6ëEïË39ÍFAR\u007fè\u0003mTÖ\u0093\u0015\u001b\u0000Z;\u0010\u0084«RM©º\u009eÏÁ¼\u0080\\çÉØõ\u0018'S\rµðjù,aÀù«m¯X\"\u008c\u009d¶\u0086D?ú\u0080\u0018*Å\u0011ÏlÛ¯èyZõ\u0002Í\u0094\u0084*2v©1¹%Mó\u0010\u0019ÕëDó\u0018¾\u0081\u009e@:*\u0097\u0017Zã ä´÷ëé©ì\\\u0012o\u008dÚ\u0007ÂSRcÙÑ$i\u0088ðÿÖöì\u001e-D$¦\u0010þ\u0011D_c\u0096\u0092Z´ïïF(FwÇ\u0010é\u0086·þ\u0094J\n]%6\u0092q½ \u0096:\u0010ûáÒÁ^]Ê\u0014\u0082HJ÷2È\u001d\u009e\u0010\u0001\u0095Á4èíÔ\u009e<Õû¥ùY'( NÙ?\u0081£ñ3\b9Ùò\u0089\u0090\u009e´ËuëG¯Ò¿g½¥\u0017¬~óe*\u0012\u0018oÕ\u000e)\u0085~\u0089\u007fæhx¨[|Ðå¿\u0010\u0086²Pjõ\u0084 \u0090E C\u0007\u0015Ry0\u0081\u00910w¥\u0097\u0098ôàÜÞS_1q^/\u0097sl\u0098T+\u0010$øå'GÎÌ\u000eÝ. vìB\t\u009b ÷¨cT³³¯j÷\u001c\u000e¼\u0083\u009c\u0003<\u007f\u0013ôÀ¸D\u009e½*¸hÀN62\u0095 ã\u0090\u0017\u0003d\u000eù\"+\u001b\nnq\u0080¯\\NØ\u00840Ò\u0007m\u0018éE¾BæÌ-\u009c\u0010J\u001fBÝÎ\u008b:oã³4\u009c®Ü\\q\u0010¡ç\u0089 \u009e7\u0094×OøºÊu\u0086\u008a\u0080\u0010\u0099KýÏç!>á¯\u0016T0\u0095$+Q YV\u0093DÏÌî\u0006ø÷3\u0084Â8/Ù_PPF\u001f²tÒÝx}®´<]\u0018 \u0085®Òò¹Â\u008a¿Ð\u0099\t+\u008fËÝ\u008d\u0080Ô\u008b\u001f\u0081Ý\u001dÃòG°{x>Ã¨";
      int var19 = "=áA\u0091ÝÊñn\u0093¤²\u008f¹ É\u0092(#M\n35÷;9Ë©\u000f\u0085\u0086\u008d»\u0086\u0002«ÏêM¥\u0099\u001azË,=.\u0087\u000f¹-}\u009bv]ðMÁ g+4\u0091µm\u007fb?g\u0093Ì ûJÄ£\fÝ\u0012\u0005\n\u001fóa½ñ\u000b\u0085\u0017ór \u0015Ðí~\t1%(Æi¿´Pªxçç\u008au\u007f\u000fBûçgcÚÆ\u0015î\u000b\u0001\u001086ê\u008ck\nÚn\u0091vO\u0016Æ]>\u008a\u0010\u0097^tS\u0015\u0016¬\u0091Vâ\u0085\u0085\u000f`\u009eË\u0010\u0011.$w3ãTÄT\u0003ó\u009ec%åÇ8çÌ\u0011?^\u009e\u0098\u0084\u0014q>|)\u0000\u0001ÂÑËð\u0016¾v>\u0085óô%\u001fºIÅ¹D6ëEïË39ÍFAR\u007fè\u0003mTÖ\u0093\u0015\u001b\u0000Z;\u0010\u0084«RM©º\u009eÏÁ¼\u0080\\çÉØõ\u0018'S\rµðjù,aÀù«m¯X\"\u008c\u009d¶\u0086D?ú\u0080\u0018*Å\u0011ÏlÛ¯èyZõ\u0002Í\u0094\u0084*2v©1¹%Mó\u0010\u0019ÕëDó\u0018¾\u0081\u009e@:*\u0097\u0017Zã ä´÷ëé©ì\\\u0012o\u008dÚ\u0007ÂSRcÙÑ$i\u0088ðÿÖöì\u001e-D$¦\u0010þ\u0011D_c\u0096\u0092Z´ïïF(FwÇ\u0010é\u0086·þ\u0094J\n]%6\u0092q½ \u0096:\u0010ûáÒÁ^]Ê\u0014\u0082HJ÷2È\u001d\u009e\u0010\u0001\u0095Á4èíÔ\u009e<Õû¥ùY'( NÙ?\u0081£ñ3\b9Ùò\u0089\u0090\u009e´ËuëG¯Ò¿g½¥\u0017¬~óe*\u0012\u0018oÕ\u000e)\u0085~\u0089\u007fæhx¨[|Ðå¿\u0010\u0086²Pjõ\u0084 \u0090E C\u0007\u0015Ry0\u0081\u00910w¥\u0097\u0098ôàÜÞS_1q^/\u0097sl\u0098T+\u0010$øå'GÎÌ\u000eÝ. vìB\t\u009b ÷¨cT³³¯j÷\u001c\u000e¼\u0083\u009c\u0003<\u007f\u0013ôÀ¸D\u009e½*¸hÀN62\u0095 ã\u0090\u0017\u0003d\u000eù\"+\u001b\nnq\u0080¯\\NØ\u00840Ò\u0007m\u0018éE¾BæÌ-\u009c\u0010J\u001fBÝÎ\u008b:oã³4\u009c®Ü\\q\u0010¡ç\u0089 \u009e7\u0094×OøºÊu\u0086\u008a\u0080\u0010\u0099KýÏç!>á¯\u0016T0\u0095$+Q YV\u0093DÏÌî\u0006ø÷3\u0084Â8/Ù_PPF\u001f²tÒÝx}®´<]\u0018 \u0085®Òò¹Â\u008a¿Ð\u0099\t+\u008fËÝ\u008d\u0080Ô\u008b\u001f\u0081Ý\u001dÃòG°{x>Ã¨"
         .length();
      char var16 = 16;
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     b = var20;
                     c = new String[30];
                     j = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[17];
                     int var3 = 0;
                     String var4 = "Èrþ©\u0082\u008bz<4\u0001\u0099ÉTk´âç\u0013´x\u0005¸N\u007fÜd!à\u0088Âí\ntc^xº¬ÓJÖ÷¸A\u0011¡¥×KÖ$\u0097\u0018[Ì?mMê½F\u001d8\u008a\u0095x)ùO1¶Ø¥#ÌuÊ?×d*/Ü§BÄubú\u0093\u001b¤5V\u0088\u0014hZY\u0016j5\u0098É(\u0007»»\u0096Spgå\u000bCïª\t^©";
                     int var5 = "Èrþ©\u0082\u008bz<4\u0001\u0099ÉTk´âç\u0013´x\u0005¸N\u007fÜd!à\u0088Âí\ntc^xº¬ÓJÖ÷¸A\u0011¡¥×KÖ$\u0097\u0018[Ì?mMê½F\u001d8\u008a\u0095x)ùO1¶Ø¥#ÌuÊ?×d*/Ü§BÄubú\u0093\u001b¤5V\u0088\u0014hZY\u0016j5\u0098É(\u0007»»\u0096Spgå\u000bCïª\t^©"
                        .length();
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
                                    g = var6;
                                    i = new Integer[17];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "\u0081ÿUâ\u0010¨°\u0099\tº\u0098ë*.¾\u0088";
                                 var5 = "\u0081ÿUâ\u0010¨°\u0099\tº\u0098ë*.¾\u0088".length();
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

                  var17 = "F\u0089Åf\u007f\u0003{]¼qÒ\u0098/w\u0087öÔ\u0089¹p\ra:\u008b\u0084V\u009d¿Fì}O\u0010tW¥ü.\u007fÂ#½½òNÜüÔ5";
                  var19 = "F\u0089Åf\u007f\u0003{]¼qÒ\u0098/w\u0087öÔ\u0089¹p\ra:\u008b\u0084V\u009d¿Fì}O\u0010tW¥ü.\u007fÂ#½½òNÜüÔ5".length();
                  var16 = ' ';
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2976;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])f.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_6E4AC5", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_6E4AC5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 21308;
      if (i[var3] == null) {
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
         long var5 = g[var3];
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
         Object[] var9 = (Object[])j.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_6E4AC5", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         i[var3] = var15;
      }

      return i[var3];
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_6E4AC5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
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
               case 0 -> 45;
               case 1 -> 32;
               case 2 -> 5;
               case 3 -> 49;
               case 4 -> 0;
               case 5 -> 56;
               case 6 -> 63;
               case 7 -> 1;
               case 8 -> 38;
               case 9 -> 61;
               case 10 -> 60;
               case 11 -> 20;
               case 12 -> 28;
               case 13 -> 11;
               case 14 -> 48;
               case 15 -> 37;
               case 16 -> 2;
               case 17 -> 17;
               case 18 -> 30;
               case 19 -> 44;
               case 20 -> 46;
               case 21 -> 57;
               case 22 -> 13;
               case 23 -> 14;
               case 24 -> 54;
               case 25 -> 53;
               case 26 -> 55;
               case 27 -> 24;
               case 28 -> 7;
               case 29 -> 9;
               case 30 -> 29;
               case 31 -> 50;
               case 32 -> 25;
               case 33 -> 62;
               case 34 -> 12;
               case 35 -> 34;
               case 36 -> 16;
               case 37 -> 31;
               case 38 -> 59;
               case 39 -> 35;
               case 40 -> 22;
               case 41 -> 42;
               case 42 -> 33;
               case 43 -> 19;
               case 44 -> 43;
               case 45 -> 39;
               case 46 -> 4;
               case 47 -> 36;
               case 48 -> 23;
               case 49 -> 10;
               case 50 -> 8;
               case 51 -> 27;
               case 52 -> 51;
               case 53 -> 47;
               case 54 -> 15;
               case 55 -> 52;
               case 56 -> 40;
               case 57 -> 41;
               case 58 -> 26;
               case 59 -> 18;
               case 60 -> 58;
               case 61 -> 6;
               case 62 -> 3;
               default -> 21;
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
      k[0] = "im\u0014e\u001a6uw\u00169\u0000\"et](\u0004*cq\u0007e\t3o1\u0000.\u001c7oq\u0014e+,jp\u0001\u0018\r7rv\u001d,";
      k[1] = "2H)\u001c\u0014\r/]q>U\u00007[";
      k[2] = ">cL4${\"yNh>o2z\u0005y:g4\u007f_4?c!}\u0005ż";
      k[3] = "K\\\u001e\u001c;uK\\\t@7zQ\u0017\t^7oVf[\u0007g";
      k[4] = "\u001e\u0002Ee\u0019\n\u001e\u0002R9\u0015\u0005\u0004IR'\u0015\u0010\u00038\u0003xG[";
      k[5] = int.class;
      l[5] = "java/lang/Integer";
      k[6] = "]\u0018A\u0017>#]\u0018VK2,GSVU29@\"\u0006\bc";
      k[7] = "\u0000Efo\u000e\u0002\u0000Eq3\u0002\r\u001a\u000eq-\u0002\u0018\u001d\u007f%uU";
      k[8] = "\u000ec\u001cEM@\u0012y\u001e\u0019WT\u0002zU\bPG\u0004?\u000e\u001fVY\u0012?6\nK]4e\u0012\u0007L";
      k[9] = double.class;
      l[9] = "java/lang/Double";
      k[10] = "0/z}\u001a\u0013,5x!\u0000\u0007<630\u0004\u000f:3i}\u0001\u000b/13Ȋ";
      k[11] = "Q\u0000N\u000fV_x9R\u0015T\u0003b-B\u0016\u001f\u0012e>DSB\u0014~8H\u0013V_Y)U\tX\u001fmw";
      k[12] = "\u0013+U\u001d8U\u000f1WA\"A\u001f2\u001cP&I\u00197F\u001d+P\u0015wAJ9T\u00194\u001cp%L\u0013+A\u0017\tO\u00106@~%D\u0019";
      k[13] = "g~\u0007!y>g~\u0010}u1}5\u0010cu$zDA;'";
      k[14] = "\u001b{ryz\u000b\u0010tc6\u001b\u0005\u001b\u007fgl";
      k[15] = boolean.class;
      l[15] = "java/lang/Boolean";
      k[16] = "'\r]\u0003B\u0017'\rJ_N\u0018=FJAN\r:7\u001b\u0018\u0017H";
      k[17] = "\u0018X\u000e5\f?\u0004B\fi\u0016+\u0014AGx\u00118\u0012\u0004\u001co\u0017&\u0004\u0004*t\u0012%\u0005\u007f\u001dr\u00129";
      k[18] = "#^06\u000fh?D2j\u0015|/Gy{\u0011t)B#6\u001cm%\u0002\u0010t\u0012\u007f-@$";
      k[19] = "yH8MPHyH/\u0011\\Gc\u0003/\u000f\\Rdr}Q\u0004\u0016";
      k[20] = "bQ\u001fl6MbQ\b0:Bx\u001a\b.:W\u007fkYwm\u0015";
      k[21] = "IbZ!E8UxX}_,E{\u0013l[$C~I!V=O>ozD%CbunT&g@t";
      k[22] = "T\"&\u0016w\rH8$Jm\u0019X;o[i\u0011^>5\u0016d\bR~2Av\f^=o}k\fR$(]v";
      k[23] = "C**\u0004Z'_0(X@3O3cID;I69\u0004I\"Ev>S[&I5ccz7@99CG<a9#KO7^";
      k[24] = "\u0012\\2hlL\u0019S#'\u0011T\nT*n";
      k[25] = float.class;
      l[25] = "java/lang/Float";
      k[26] = "T1QxdaH+S$~uX(\u00185z}^-Bx\u007fyK/\u0018Ӡ";
      k[27] = "H$sj\\DT>q6FPD=:'ACBxg!ZEN8sj}TS\"}*I";
      k[28] = "sva\u0015p4olcIj \u007fo(Xm3y*u^v5uja\u0015G/iiU^v5uja";
      k[29] = " bJvqN<xH*kZ,{\u0003;lI*>^=wO&~JvMN#|~=wO&~J";
      k[30] = "F%`WFeo\u001c|MD9u\blN\u000f(r\u001bj\u000bR.i\u001dfKFeN\f{QH%zR";
      k[31] = void.class;
      l[31] = "java/lang/Void";
      k[32] = "&x%kZc-w4$=a8|4o\u0006";
      k[33] = "U\u0014.0W[I\u000e,lMOY\rg}IG_\b=0D^SH<jLBIH&|OKY\u0012:0uB[\u001f,ll@J\u0013=";
      k[34] = "\"X@\u0003&->BB_<9.A\tN;*(\u0004TH ,$D@\u0003\u001a- HB_\u0007=9^NC3";
      k[35] = "8n3L8:&f)\u0003p:<l1Dy!|M*Bz*3a\u0016Xf?>f _";
      k[36] = "\u001e\u007fl\n\u001b\"\u0002enV\u00016\u0012f%G\u0005>\u0014c\u007f\n\b'\u0018#mA\b#\u0004\u007fn\n\n8\u001c`jJ\ry\u0010\u007fl\n+;\u001en`v\f1\u0014\u007fnJ\n2";
      k[37] = "k\u0000\"w9Pw\u001a +#Dg\u0019k:'La\u001c1w*Um\\#<*Qq\u0000 w&J`\u0007)<ehk\u001605.";
      k[38] = "Y\by\u0011%\u0013p1e\u000b'Oj%u\bl^m6sM1Xv0\u007f\r%\u0013Q!b\u0017+Se\u007f";
      k[39] = "J\u0006sWn]V\u001cq\u000btIF\u001f:\u001apA@\u001a`W}XLZr\u001c}\\P\u0006qWqGA\u0001x\u001c2eJ\u0010a\u0015ykD\u0000q\u001esZ\\";
      k[40] = "Xc|sYHSlm<1H]c~";
      k[41] = "67W~J&\u001f\u000eKdHz\u0005\u001a[g\u0003k\u0002\t]\"^m\u0019\u000fQbJ&>\u001eLxDf\n@";
      k[42] = "\u0014{!`\u001b\u0006\ba#<\u0001\u0012\u0018bh-\u0005\u001a\u001eg2`ж";
      k[43] = "x_J2\u0012&dEHn\b2tF\u0003\u007f\f:rCY2\t>gA\u0003Ҽ";
      k[44] = "Tw@)H\u0019HmBuR\rXn\tdV\u0005^kS)[\u001cR+Rn\u0014\u0018S`Jb\u0014%omBj_";
      k[45] = "AD.Si\u0001]^,\u000fs\u0015M]g\u001ew\u001dKX=Sz\u0004G\u0018:\u0018o\u0000GX.SX\u001bBY;.~\u0000Z_'\u001a?&O_'\u001ft\u0003cY-\u0018";
      k[46] = long.class;
      l[46] = "java/lang/Long";
      k[47] = "W^\u001c\u0015^\u0003\"s\u0001\u0000\u0006!c~\u0019\u0006\u0013";
      k[48] = "k\u00054EPY:Cv\f:ϐQ^q\u0001Q].R(\u0003V";
      k[49] = "n?_(\u0014\u0000~|T(i\fc.u*\u0003>b>R6\u000f\ntBU3X\f?~GmV\u001c\u000f&\\g\u0012\u0000c'D>Pe";
      k[50] = "I\u001fUgi\"ICMb\nմ5SNb7/SOQ60K";
      k[51] = "\\TG\u001e\rPF\u0011O\tw#od6133\"T\u0001T\u0005\u0015\u001dND\\\u0012";
      k[52] = "-@MW\u0010H{GL\u0005.\u000bK\u0019I\u0019AY+\t\n\u0010\u0011'+G\u0006\u0007PG;\u0004\u000fW.";
      k[53] = "[hW\nX \u0014l\u0016nJ.\u0017B\b\u0016Q*\"o\b\tN.\u0007\u000b\u0005\u0014O)\u0017j\u0013\u001eH\u007fk;\u000fUU*\bt\u000b\u00141";
      k[54] = "\t\\TQ\u007fyFX\u00155ywEa\u0006Qkwcp%5-x[^\u000f\t*'\u0003Ao";
      k[55] = "sloQ(5}c5MO:fH`R3!tjHH%[q`w\u0015v+&ef\u0017O2gpgS.$mw1/";
      k[56] = "\u001b{\u001e<~>T\u007f_Xl0WCE?j9GCH\"v4OyW5\u00174QfO$v\"[a\u0019X'>\u0010|L;h:Q\u0018";
      k[57] = "+Kq\u000e=%z\r3GWҥ\u0011Ch\r34r\flL";
      k[58] = "\u0014\u0011`T%\u0007W\n>\\F}w3Iz\u000b:\u0014\u0011`T%\u0007W\n>\\";
      k[59] = "\u001b-qH7cHp<\u001dP`Kz(M\u00077\u0011*u!nu\u0014urXk2Wv";
      k[60] = "\u0011\u0019q3:/@_3zP:+\u0011h04>H^lq";
      k[61] = ".^z\u000fq?>\u001dq\u000f\f՛OJq\u000ef&.\\{\t0Z";
      k[62] = "w\u0018eq2lm]mfH>p\u001b4g3S`X0~5#7\t#~H:s\u00187\u007f),y\u001fa\u0003";
      k[63] = "`cG|\\L:e\u0012l\"\u00137`M`N!c$\u00179\u0019va~OfBJf!\u0017y\"";
      k[64] = "\u0005hA\u0001u'Fs\u001f\t\u0016_uLc&JS<:E\u000fwy\u0001y^Q\u007f";
      k[65] = "\u001aW\u001a5 3K\u0011X|JĂ _\u00036.\"C\u0010\u0007w";
      k[66] = ")\u0005\u001e?O?xC\\v%¾\u0013\r\u0007<A.pB\u0003}";
      k[67] = "\u0019\u0013g\u0001_\u0006\u0010\u001fz\u00014M\u0013_D\u0007OW\u0014B~\u0007HG~Dj\u0001\b_@Qq\\O6\u0019\u0013g\u0001_\u0006\u0010\u001fz\u00014";
      k[68] = ",ls\u0001\u001f\\,0k\u0004|ϽP $^DV9 xFA";
      k[69] = "*##o\u0002li8}ga\u001eI\u0001\u001d\u000eX:|)/3\u001b!\"!";
      k[70] = "fV\u0010\u001b%Q7\u0010RROg\\^\t\u0018+@?\u0011\rY";
      k[71] = "M\t4\u001ed\u0005\u001cOvW\u000eˣwS>Zd\u0003\u001dI \u001f?";
      k[72] = "{\u0007|ALZ*A>\b&ɸA\u000feBBK\"@a\u0003";
      k[73] = ",pW\u0014RI{uF\u0016k\\-bMI\u0007n}\"\u0012\u0011kT}#CT\u0015\\0u_.";
      k[74] = "KGD]\u001e@\u001a\u0001\u0006\u0014tÌqE\u0006\u001fLR\t\u0014@]\u0005";
      k[75] = "e\u0005}\u0010e24C?Y\u000fѲ_\rd\u0013k#<B`R";
      k[76] = "I2LkHkZ!\u000eb#8N2niB1I)KZl\u001d#1V0AkZ-V`IWC4T|\\jGvTc#7Y.H\u007f\u001e3\u001b.W\u0000C-C2K=GoC-4;A5B.\b<\u001em]N";
      k[77] = ">:=%V@05g91O+\u00188 MO45\u001a<[.<6%a\b^k34c1G*&5'PQ !c[";
      k[78] = "\u0011\u0013h.\u000ey@Ly$bˀ.Qr/\u000bs\u0012C,!\u001bC";
      k[79] = "lD,]\u0005C=\u0002n\u0014oӢVL5^\u000bR5\u00031\u001f";
      k[80] = "; !<u\u00199%<i\u0018\u0003/s-#d\u00148G!$d\u0018$s7Xc\u001dsu|dqC}eL<jI9y =r\u0010{\u001c";
      k[81] = "t\u0019.\u0017>z7\u0002p\u001f]\r\t/\fvd,\"\u0013\"K'7|\u001b";
      k[82] = "\t[fTH|X\u001d$\u001d\"Ԩ3\u0004,\u0011Eo\u0003\r \fE";
      k[83] = "]]\bq&\n\f\u001bJ8Lѐg\u0002B4+\u0019W\u000bN)+";
      k[84] = "jLi;\u001c^h\u0014<3yPy\tK3\u001dXn.m(\u0005^r\u001a\u0000d\u001a\u0004p\u001cc+\u001eE\u0014";
      k[85] = "\t\u0007\u001b{8{ZZV._xYPB~\b/\u0003\u0000\u001e\u0012am\u0006_\u0018kd*E\\";
      k[86] = "{o\"J\u0006\f8t|Bek\u000fHM\u0012\u000e^#gpQ\u0015\u0000+";
      k[87] = "G\u0002dk\u001dq\u0000Ee6~fUX~g9v<\\yj\u0002g\u0001X;j\u001d\u0018G\u0002dk\u001dq\u0000Ee6~";
      k[88] = "=\r\u0019\u0019h\u001dlK[P\u0002Ӛ\u0007\u0005\u0000\u001af\fdJ\u0004[";
      k[89] = "`2$`r+3*d4\u0012<)=qiiQ9~upo!n/fp\u00128*>rqs. 9$\r";
      k[90] = "kIX/(FyU\u0019)VPkNx=2VzSE6\u0013V`[M=,?i\t\u0013`g\u000fm_Y,V";
      k[91] = "} 2\u007f7\u001bxy;nU\u0012z`0s9 .%h-kw-c:o+Mweo\u007fU";
      k[92] = "tU9\u0013?o%\u0013{ZUӐN] \u00101~-\u0012$Q";
      k[93] = "\u0006\u0019|\u0014y~\u0015\n>\u001d\u0012#\n\u0019i\u0005j%\b\fx\u0012Y%\b\u0002~\u007f) \u000e\u0004dC.\u007fV\u001b\u0004Dp \r\u00058C/x\u0012e:\u0004, R\u001c?Co#l^f\u001ds\"PY9ElB";
      k[94] = "@Q[[\u00156\u0011\u0017\u0019\u0012\u007fׂz\u000e\u0011\u001e\u0018%J\u0007\u001d\u0003\u0018";
      k[95] = ": \u0003kn\u000eu$B\u000f|\u0000v\u0019Qna\u0007m<qkc\nu.T\u000fn\u0017t)Dnx\u001ds\u007f8?dVn*[p`\u0017\n";
      k[96] = "\u000f`P\t!HUf\u0005\u0019_\u0017XcZ\u00153%\f'\u0000Lcr\u000e}X\u0013?N\t\"\u0000\f_";
      k[97] = "1Fb\u0012H'+K`\u001f!\u0010\u0019l@?f\u0015PLm\u0011F#=V`\u0013K";
      k[98] = "\u001d\u0012\u0017\r\u001dzR\u0016Vi\u001btQ/E\r\tt-HG\u0006\u0015z\u0010\u000b\\X\u001d\u0019";
      k[99] = "3\u0019Y\nm&p\u0002\u0007\u0002\u000eP[;pk7pe\u0013UVtk;\u001b";
      k[100] = "Q\u000362\u000en\u0000Et{d\u007fk\u00015z\u000bs\u0015@}dY\u0016QB<e\u0001h\u0010\n\"7d";
      k[101] = "\u001dn:tB+\u001be:i$(\u0011d ic8x;?fE6D<`>ZV\u001dn:tB+\u001be:i$";
      k[102] = "`'b\u001aTQ1a S>ɺZ/{\u0019Z@9`\u007fX";
      k[103] = "<x\u0011\u0002OH,;\u001a\u00022B0y>\u0014VP0\u0005\tC_P u^\u0012LP]";
      k[104] = "\\\u0017v0\u0007[\u0013\u00137T\u0001U\u0010.$5\bR\u000b\u000b\n:\u0000C\u0001\bMo\fZ\r\u0014qhS\u0002\u0012t";
      k[105] = "\u0002&\u000f\u0011/\u0017S`MXEս8.\u0016\u0012!\u0006[a\u0012S";
      k[106] = "\u0015\u0004D Y\u000fDB\u0006i3χ/\f]#W\u001eLCYb";
      k[107] = "`hED5?#s\u001bLVM\u0003NgcV;2lKFkx)2C";
      k[108] = "]\u0006;Rvc\u0019Q8^\u0018>\r@!Xt\f_\u0007x\u000f)[Q\u0006|V\u007f6\u0002[1\u0003\u0018";
      k[109] = "(R\u0016gFiy\u0014T.,Ɏ\u0012\tS#Gmm\u0005\n!@";
      k[110] = "\u001da\u0018\u007f\fXL'Z6fȞ'i\u0001|\u0002ID&\u0005=";
      k[111] = "K\u000b:3\u0003V\u0004\u000f{W\u0011X\u00074a:\u000fX \u0019g<#Q\u001f\u000f~:\u00065\u0012\u0012\u007f=\u0016T\u0004\u0018xkj\u0005\u0018Se>\tJ\u001c\u0012\u0001";
      k[112] = "\u0010\u0019 [Y\rCDm\u000e>\u000e@Ny^iY\u001a\u001e'2\u0000\u001b\u001fA#K\u0005\\\\B";
      k[113] = "\u000bj)S=mZ,k\u001aWς1b0P3|R-4\u0011";
      k[114] = "8H&.Yx\"E$#0x ^+-K\u00150\u001d/4MegL<40|#](5Qj)Z~I";
      k[115] = "C\u000e\u00046<5_\u0011P1X<R\u000ero98\\=Dj\u00043R\u0017T\u000b&jV\u001d\\j$2\u0003\u00159";
      k[116] = "XBgyQ7\u0003\u0016>'m6\u0002\u0016f?m=\u001c\u001f\u007f8P9^\u001f`G\r'\u0006\u0003|z\te\u0006\u001c\u0003'\u0017=\u001a\u0000>#U=\u0005\u007fc=\r!\u0019Bg\u007f\r>f";
      k[117] = "J\u000e's5m\u001bHe:_ȟp\u0006>p;|\u0013I:1";
      k[118] = "\u0016O.tl\u0010M\u001bw*P\u0016I\t6#6\u0011Ert1n\u0018\u0016\u000bqv-\u001b(L1t2DQIv71z\u0016\tt(n\u0003\u0013N7+PDSL(t)A\u0014\u000f+Jn\u0001\u0016\u0010t3kFU\u0013Jt+DJL3ql\u0007Irt1n\u0018\u0016\u000bqv-\u001b(";
      k[119] = "S*\f\u0000T&\u0014m\r]7!Ls\u0002\u001di&Li\u0006aW5Hh\u0014\\SwHwk";
      k[120] = "D[dI\u0014\u0013\u0015\u001d&\u0000~՚~S}J\u001a\u0002\u001d\u001cy\u000b";
      k[121] = "ft*&\fln9|:v}f5L4\fsm&\u0017(Hcd7w8\u000bj4I";
      k[122] = "wg5 t9m\"=7\u000e\\@XK\u0018IY\tgsj||6}6bk";
      k[123] = "\t6\u000fCAmXpM\n+ɽ3>\u0016@O|Pq\u0012\u0001";
      k[124] = "+\u0017;l\u000b_9\u000bzjuK \u0010 o\u0014K=l/q\u0017X!\u0002!~MDF";
      k[125] = "Z\u001a!4\u001f\n\u0000\u001ct$aU\r\u0019+(\rgY]qqY0[\u0007).\u0001\f\\Xq1a";
      k[126] = "\"7'\u000e|/\u007f<\"\u0004\u001a<\u007f5(\u0010Mk!bp|'hd5\"Dc?g9";
      k[127] = "\f[Lq\u0002S]\u001d\u000e8hȌ6SUr\fBU\u001cQ3";
      k[128] = "/-:~@Ttyc |Uuy;8|\u0000j.<~\u0005\u0005-m?@BE/r`9G\u0002lq^~\u0007\u0000s.'{@Cp\u0010`;B\\/ie|\u0001_\u0011";
      k[129] = "\"\tN\u0011Zhm\r\u000fuHfn4\u0014\u000eRas\u000e\u0014\tB\u000bu\u001a\u0012IZ5`\u0001O\u000e3;qQ\u0011\u001cPtu\u0010u";
      k[130] = "<\u0000\u001fdfa&\r\u001di\u000fC\u0007\"7BBJ\u0001k\u001ahkk4\u0006\u0000eif";
      k[131] = "(OU\u000191)M\u000f\u0004PrP\u0011Z\u000b? 0\u0001\u0019\u0002o^0O\u0015\u0015.> \f\u001cEP";
      k[132] = "Mv@\u000e&\u0015I \nB\u0017DY\u0000\u0017SrT\"-OOx[B=\fF(%K7\u000fTkD]=\b\u0002\u0017";
      k[133] = "f\tpodf5\u00110;\u0004P\u0017 \u0010KBW\u001b{|p8q6\u0001/hx%";
      k[134] = "H\u001b^QI.R^VF3^l,*b~Wje\u0018]\u000bcLZ\u0002\u0018\u0003t";
      k[135] = "\f;MG\u0016\\\u00024\u0017[qS\u0019\u0001FB\nS\u001c4j^\u001b2\u000e7U\u0003HBY2D\u0001q[\u0018'EE\u0010M\u0012 \u00139";
      k[136] = "\u001e-\u0014:Q<\u0018&\u0014'7 \u001d?-#S<\u0016CH(U \u001b\u007fOw\r?{";
      k[137] = "W\r)T\u0012#\u0006Kk\u001dxǄmVl\u0010\u0013'\u0012Z5\u0012\u0014";
      k[138] = "PMa|\u0003:C^#uhiWMVm\u0001j[\\\u007fk2Ip1fg\u0007cQ\nt|Uc:N{'\n:CR{w\u0002\u0006ZKyk\u0017;^\tyth=XSxwT:\u0007\u000bg\u0017";
      k[139] = "{D\u001a3\t\u001d*\u0002XzcєA\u001f_w\b\u0019>\u0013\u0006u\u000f";
      k[140] = "H\u001a\u0007$Q~\u000b\u0001Y,2\u0012<5,\u0002mCH\u001a\u0007$Q~\u000b\u0001Y,";
      k[141] = "m\riK6c.Cp\u001dOFSpD<\u0013\rm\riK6c.Cp\u001d";
      k[142] = "'\u0010Cmw\"vV\u0001$\u001dժ\u001d\u0018Zny3~W^/";
      k[143] = "\u0019\u0016\u0002~\u0006:Z\r\\veX`<1Re>K\u0012\f|X}PL\u0004";
      k[144] = "@!\\\u00164E\u0017$M\u0014\rPA3FKab\u0011p\u001d\u001d\rYB5\u001c\u0015}\u000eG$\u001e,mOL3Y\u0011i\rL,&";
      k[145] = "\u00018\u0004+t\u000f\u000f7^7\u0013\u0000\u0014\u0004\u000b5r\n\u000b7+3o\u0000\u0013+f9}\u001bUc\u0016nx\nWZ\u000f/m\u000b\u0013;\u0019%j]o";
      k[146] = "`\u001cRjU./\u0018\u0013\u000eS ,%\u0000oZ'7\u0000,iP P\u0001\u00176N7o\u001bR>YM";
      k[147] = "\u001fM\fG4k\u001eJXZ\u000fr\u001f)\u000eIde\u0012TSBao";
      k[148] = "f|>!B_b*tms\u000er\tup\u001e\teGo/\u0002\u0000w'\u007fl\u000bP\t.uo\u0019\u0013h8\u007fhOo";
      k[149] = "{'O!My*x^+!ǦDeU Hsxw\u000b.XC l\u0001jD/!tX(!";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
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

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = f(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               k[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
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
               var12 = j(1033690497610746L, 0L);
            }
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = f(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = e(var23, var10, var15, var13, var14);
            if (var26 != null) {
               k[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(1033690497610746L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = f(var27[var18], var10, var15, var13, var14);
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
               var23 = j(1033690497610746L, 0L);
            }
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'V' && var8 != 181 && var8 != 'a' && var8 != 218) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 165) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'Y') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'V') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 181) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'a') {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_6E4AC5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
