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
import net.minecraft.class_151;
import net.minecraft.class_1657;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_AA3687 extends ToggleableModule {
   private final BooleanSetting ɯ;
   private final NumberSetting<Float> Ǧ;
   private final NumberSetting<Float> ռ;
   private final NumberSetting<Float> ˀ;
   private final ColorSetting ц;
   private final EnumSetting<Enum_AF7ED3> ȗ;
   private final BooleanSetting ψ;
   private final EnumSetting<Enum_DC4624> ǉ;
   private static final long a = C_D10D50.a(-1355034583937634854L, 7589640629956541957L, MethodHandles.lookup().lookupClass()).a(81810450373609L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long f;
   private static final Object[] g = new Object[117];
   private static final String[] i = new String[117];

   public Module_AA3687() {
      long var1 = a ^ 56573992180747L;
      int var10008 = 32327;
      long var10009 = 4431727494070152128L ^ var1;
      short var61 = 17011;
      long var10010 = 3629642769842903031L ^ var1;
      String var62 = C_78E698.ġ("C'f\"tufud<u6k0'4su~:r''3b0sun;c<d4s<i2',h uuo<suu4i2b");
      var10010 = 6248261785473607554L;
      super("RangeCircle", var62, ModuleCategory.RENDER);
      short var72 = 19819;
      long var10011 = 5721045812999264493L ^ var1;
      var10011 = 6249048607824382410L;
      String var73 = "Mode";
      var10011 = 6247461705176311711L;
      this.ǉ = new EnumSetting<>(var73, Enum_DC4624.OUTLINE);
      short var63 = 12404;
      var10010 = 4927206568492492278L ^ var1;
      var10010 = 6247358339674082947L;
      String var64 = C_78E698.ġ("<enc:26f6ed79>");
      var10011 = 6248324364759751732L;
      Float var76 = 4.5F;
      long var10012 = 6248324364759751732L;
      Float var83 = 1.0F;
      long var10013 = 6248324364759751732L;
      this.ˀ = new NumberSetting<>(var64, var76, var83, 6.0F);
      var10008 = (short)13433;
      var10009 = 7366357533390463481L ^ var1;
      var10009 = 6249048607824382410L;
      String var55 = "Thickness";
      var10010 = 6248324364759751732L;
      Float var67 = 2.0F;
      var10011 = 6248324364759751732L;
      Float var78 = 1.0F;
      var10012 = 6248324364759751732L;
      this.Ǧ = new NumberSetting<>(var55, var67, var78, 5.0F);
      int var10007 = 26388;
      long var56 = 6743326354774471313L ^ var1;
      long var57 = 6247358339674082947L;
      String var48 = C_78E698.ġ("J:u%o");
      var10008 = 3 & 5;
      int var79 = 3 & 5;
      var10009 = 6250005083594009539L;
      this.ψ = new BooleanSetting(var48, Boolean.valueOf((boolean)var10008));
      short var10006 = 32753;
      long var49 = 5074790358350113392L ^ var1;
      long var50 = 6249048607824382410L;
      String var44 = "Others";
      var10007 = 3 ^ 3;
      boolean var69 = true;
      long var59 = 6250005083594009539L;
      this.ɯ = new BooleanSetting(var44, Boolean.valueOf((boolean)var10007));
      int var10005 = 12408;
      long var45 = 4420453450237994482L ^ var1;
      long var46 = 6247358339674082947L;
      String var25 = C_78E698.ġ("<enc:b9aca74>");
      long var52 = 6248324364759751732L;
      Float var47 = 4.5F;
      long var60 = 6248324364759751732L;
      Float var53 = 1.0F;
      var10009 = 6248324364759751732L;
      this.ռ = new NumberSetting<>(var25, var47, var53, 6.0F);
      short var10004 = 30090;
      long var26 = 3129095219601809409L ^ var1;
      long var27 = 6249048607824382410L;
      String var19 = "Color";
      long var28 = 6242563034651945156L;
      ColorSetting var10002 = new ColorSetting(var19, Color.CYAN);
      int var10003 = 3 & 5;
      var10005 = 3 & 5;
      long var20 = 6242125126822449538L;
      this.ц = var10002.setRainbow((boolean)var10003);
      int var8 = 21885;
      long var21 = 2672615287301472510L ^ var1;
      long var22 = 6247358339674082947L;
      String var9 = C_78E698.ġ("<enc:3bf8b423>");
      long var23 = 6247875034638802618L;
      EnumSetting var10001 = new EnumSetting<>(var9, Enum_AF7ED3.DYNAMIC);
      long var10 = 6242296826691785383L;
      long var24 = 6249352949269805650L;
      BooleanSupplier var7 = this.ц::isRainbow;
      long var11 = 6250906892471033953L;
      this.ȗ = var10001.setVisibility(var7);
      long var3 = 6248136772283542402L;
      BooleanSetting var10000 = this.ɯ;
      var8 = 3 >> 1;
      Setting[] var4 = new Setting[3 >> 1];
      int var13 = 1;
      var13 = 2 & 5;
      int var30 = 1;
      long var31 = 6250820439703749872L;
      var4[var13] = this.ռ;
      d<"ú">(var10000, var4, 6242789304863349273L, var1);
      int var5 = (int)f;
      int var15 = 1;
      Setting[] var6 = new Setting[var5];
      var15 = (boolean)1;
      var15 = 3 & 4;
      var30 = (boolean)1;
      long var33 = 6248089064953963764L;
      var6[var15] = this.ˀ;
      var15 = 3 >> 1;
      var30 = 3 >> 1;
      long var35 = 6250569574696901375L;
      var6[var15] = this.Ǧ;
      boolean var36 = true;
      long var37 = 6247796077132978384L;
      var6[2] = this.ψ;
      var36 = true;
      long var39 = 6248136772283542402L;
      var6[3] = this.ɯ;
      var36 = true;
      long var41 = 6242296826691785383L;
      var6[4] = this.ц;
      var36 = true;
      long var43 = 6248488865444200170L;
      var6[5] = this.ȗ;
      d<"ú">(this, var6, 6248901274186847524L, var1);
   }

   private void Դ(class_1657 param1, float param2, float param3, IRenderer3D param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_AA3687.a J
      // 003: ldc2_w 88843690047922
      // 006: lxor
      // 007: lstore 5
      // 009: aload 0
      // 00a: fload 3
      // 00b: fstore 0
      // 00c: astore 3
      // 00d: ldc2_w -5544650039787491456
      // 010: lload 5
      // 012: pop2
      // 013: pop2
      // 014: invokestatic org/rusherhack/client/impl/Ͱ.Շ ()Ljava/lang/String;
      // 017: aload 1
      // 018: fload 0
      // 019: ldc2_w -5547993883612151939
      // 01c: lload 5
      // 01e: invokedynamic à (Ljava/lang/Object;FJJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_AA3687.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: astore 0
      // 024: astore 7
      // 026: aload 3
      // 027: ldc2_w -5541551395852519650
      // 02a: lload 5
      // 02c: invokedynamic m (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/Module_AA3687.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: ldc2_w -5541225004659767480
      // 034: lload 5
      // 036: pop2
      // 037: pop2
      // 038: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 03b: istore 8
      // 03d: ldc2_w -5545019245234102916
      // 040: lload 5
      // 042: pop2
      // 043: pop2
      // 044: invokestatic java/lang/System.currentTimeMillis ()J
      // 047: l2d
      // 048: dup2
      // 049: dstore 9
      // 04b: ldc 6.0
      // 04d: ldc2_w -5547720150768621301
      // 050: lload 5
      // 052: invokedynamic J (JJ)Lorg/rusherhack/client/impl/Module_6E4AC5; bsm=org/rusherhack/client/impl/Module_AA3687.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: ldc2_w -5544231585594309560
      // 05a: lload 5
      // 05c: invokedynamic m (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_AA3687.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: ldc2_w -5541292873510988283
      // 064: lload 5
      // 066: pop2
      // 067: pop2
      // 068: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 06b: checkcast java/lang/Float
      // 06e: ldc2_w -5546859683487359334
      // 071: lload 5
      // 073: pop2
      // 074: pop2
      // 075: invokevirtual java/lang/Float.floatValue ()F
      // 078: fdiv
      // 079: f2d
      // 07a: ddiv
      // 07b: dstore 9
      // 07d: aconst_null
      // 07e: astore 11
      // 080: fconst_0
      // 081: dup
      // 082: fstore 12
      // 084: ldc_w 720.0
      // 087: fcmpg
      // 088: ifgt 319
      // 08b: aload 3
      // 08c: ldc2_w -5541551395852519650
      // 08f: lload 5
      // 091: invokedynamic m (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/Module_AA3687.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: ldc2_w -5547439617144100302
      // 099: lload 5
      // 09b: pop2
      // 09c: pop2
      // 09d: invokevirtual org/rusherhack/client/api/setting/ColorSetting.isRainbow ()Z
      // 0a0: aload 7
      // 0a2: ifnull 0fe
      // 0a5: goto 0b3
      // 0a8: ldc2_w -5547784308022618604
      // 0ab: lload 5
      // 0ad: invokedynamic à (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AA3687.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: athrow
      // 0b3: ifeq 193
      // 0b6: goto 0c4
      // 0b9: ldc2_w -5547784308022618604
      // 0bc: lload 5
      // 0be: invokedynamic à (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AA3687.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: athrow
      // 0c4: aload 3
      // 0c5: ldc2_w -5544366282550797485
      // 0c8: lload 5
      // 0ca: invokedynamic m (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/Module_AA3687.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: ldc2_w -5541292873510988283
      // 0d2: lload 5
      // 0d4: pop2
      // 0d5: pop2
      // 0d6: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0d9: checkcast org/rusherhack/client/impl/Enum_AF7ED3
      // 0dc: ldc2_w -5544623264928777469
      // 0df: lload 5
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: getstatic org/rusherhack/client/impl/т.DYNAMIC Lorg/rusherhack/client/impl/т;
      // 0e6: ldc2_w -5546922171817892851
      // 0e9: lload 5
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 0f0: goto 0fe
      // 0f3: ldc2_w -5547784308022618604
      // 0f6: lload 5
      // 0f8: invokedynamic à (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AA3687.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: athrow
      // 0fe: aload 7
      // 100: ifnull 191
      // 103: ifeq 193
      // 106: goto 114
      // 109: ldc2_w -5547784308022618604
      // 10c: lload 5
      // 10e: invokedynamic à (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AA3687.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: athrow
      // 114: dload 9
      // 116: dconst_1
      // 117: dadd
      // 118: dup2
      // 119: dstore 9
      // 11b: ldc2_w 360.0
      // 11e: drem
      // 11f: dup2
      // 120: dstore 9
      // 122: d2f
      // 123: ldc_w 360.0
      // 126: fdiv
      // 127: ldc2_w -5547720150768621301
      // 12a: lload 5
      // 12c: invokedynamic J (JJ)Lorg/rusherhack/client/impl/Module_6E4AC5; bsm=org/rusherhack/client/impl/Module_AA3687.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: ldc2_w -5544768500461968120
      // 134: lload 5
      // 136: invokedynamic m (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_AA3687.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: ldc2_w -5541292873510988283
      // 13e: lload 5
      // 140: pop2
      // 141: pop2
      // 142: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 145: checkcast java/lang/Integer
      // 148: ldc2_w -5548135908651412865
      // 14b: lload 5
      // 14d: pop2
      // 14e: pop2
      // 14f: invokevirtual java/lang/Integer.intValue ()I
      // 152: i2f
      // 153: ldc_w 100.0
      // 156: fdiv
      // 157: ldc2_w -5547720150768621301
      // 15a: lload 5
      // 15c: invokedynamic J (JJ)Lorg/rusherhack/client/impl/Module_6E4AC5; bsm=org/rusherhack/client/impl/Module_AA3687.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: ldc2_w -5544291827016256545
      // 164: lload 5
      // 166: invokedynamic m (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_AA3687.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: ldc2_w -5541292873510988283
      // 16e: lload 5
      // 170: pop2
      // 171: pop2
      // 172: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 175: checkcast java/lang/Integer
      // 178: ldc2_w -5548135908651412865
      // 17b: lload 5
      // 17d: pop2
      // 17e: pop2
      // 17f: invokevirtual java/lang/Integer.intValue ()I
      // 182: i2f
      // 183: ldc_w 100.0
      // 186: fdiv
      // 187: ldc2_w -5540830897412279054
      // 18a: lload 5
      // 18c: pop2
      // 18d: pop2
      // 18e: invokestatic java/awt/Color.HSBtoRGB (FFF)I
      // 191: istore 8
      // 193: new net/minecraft/class_243
      // 196: dup
      // 197: aload 0
      // 198: ldc2_w -5547255759484108352
      // 19b: lload 5
      // 19d: pop2
      // 19e: pop2
      // 19f: getfield net/minecraft/class_243.field_1352 D
      // 1a2: fload 12
      // 1a4: f2d
      // 1a5: ldc2_w 3.141592653589793
      // 1a8: dmul
      // 1a9: ldc2_w 180.0
      // 1ac: ddiv
      // 1ad: ldc2_w -5547211784001064848
      // 1b0: lload 5
      // 1b2: pop2
      // 1b3: pop2
      // 1b4: invokestatic java/lang/Math.sin (D)D
      // 1b7: fload 2
      // 1b8: f2d
      // 1b9: dmul
      // 1ba: dadd
      // 1bb: aload 0
      // 1bc: ldc2_w -5546186560681105315
      // 1bf: lload 5
      // 1c1: pop2
      // 1c2: pop2
      // 1c3: getfield net/minecraft/class_243.field_1351 D
      // 1c6: ldc2_w 0.01
      // 1c9: dadd
      // 1ca: aload 0
      // 1cb: ldc2_w -5544136217487043293
      // 1ce: lload 5
      // 1d0: pop2
      // 1d1: pop2
      // 1d2: getfield net/minecraft/class_243.field_1350 D
      // 1d5: fload 12
      // 1d7: f2d
      // 1d8: ldc2_w 3.141592653589793
      // 1db: dmul
      // 1dc: ldc2_w 180.0
      // 1df: ddiv
      // 1e0: ldc2_w -5548277890243350266
      // 1e3: lload 5
      // 1e5: pop2
      // 1e6: pop2
      // 1e7: invokestatic java/lang/Math.cos (D)D
      // 1ea: fload 2
      // 1eb: f2d
      // 1ec: dmul
      // 1ed: dadd
      // 1ee: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 1f1: astore 13
      // 1f3: aload 3
      // 1f4: ldc2_w -5544561334618161815
      // 1f7: lload 5
      // 1f9: invokedynamic m (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_AA3687.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: ldc2_w -5541292873510988283
      // 201: lload 5
      // 203: pop2
      // 204: pop2
      // 205: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 208: checkcast java/lang/Boolean
      // 20b: ldc2_w -5546588731031091207
      // 20e: lload 5
      // 210: pop2
      // 211: pop2
      // 212: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 215: ifeq 2c9
      // 218: ldc2_w -5545462386590380101
      // 21b: lload 5
      // 21d: pop2
      // 21e: pop2
      // 21f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 222: ldc2_w -5546624400486917754
      // 225: lload 5
      // 227: invokedynamic m (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_AA3687.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22c: new net/minecraft/class_3959
      // 22f: dup
      // 230: new net/minecraft/class_243
      // 233: dup
      // 234: aload 0
      // 235: ldc2_w -5547255759484108352
      // 238: lload 5
      // 23a: pop2
      // 23b: pop2
      // 23c: getfield net/minecraft/class_243.field_1352 D
      // 23f: aload 0
      // 240: ldc2_w -5546186560681105315
      // 243: lload 5
      // 245: pop2
      // 246: pop2
      // 247: getfield net/minecraft/class_243.field_1351 D
      // 24a: ldc2_w 0.01
      // 24d: dadd
      // 24e: aload 0
      // 24f: ldc2_w -5544136217487043293
      // 252: lload 5
      // 254: pop2
      // 255: pop2
      // 256: getfield net/minecraft/class_243.field_1350 D
      // 259: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 25c: aload 13
      // 25e: ldc2_w -5544048645758683808
      // 261: lload 5
      // 263: pop2
      // 264: pop2
      // 265: getstatic net/minecraft/class_3959$class_3960.field_17558 Lnet/minecraft/class_3959$class_3960;
      // 268: ldc2_w -5547621691864721208
      // 26b: lload 5
      // 26d: pop2
      // 26e: pop2
      // 26f: getstatic net/minecraft/class_3959$class_242.field_1348 Lnet/minecraft/class_3959$class_242;
      // 272: aload 1
      // 273: invokespecial net/minecraft/class_3959.<init> (Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_3959$class_3960;Lnet/minecraft/class_3959$class_242;Lnet/minecraft/class_1297;)V
      // 276: ldc2_w -5545237913125197059
      // 279: lload 5
      // 27b: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/Module_AA3687.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 280: dup
      // 281: astore 14
      // 283: aload 7
      // 285: ifnull 2bd
      // 288: ldc2_w -5541646851442807111
      // 28b: lload 5
      // 28d: pop2
      // 28e: pop2
      // 28f: invokevirtual net/minecraft/class_3965.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 292: ldc2_w -5546800461799740438
      // 295: lload 5
      // 297: pop2
      // 298: pop2
      // 299: getstatic net/minecraft/class_239$class_240.field_1332 Lnet/minecraft/class_239$class_240;
      // 29c: if_acmpne 2c9
      // 29f: goto 2ad
      // 2a2: ldc2_w -5547784308022618604
      // 2a5: lload 5
      // 2a7: invokedynamic à (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AA3687.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ac: athrow
      // 2ad: aload 14
      // 2af: goto 2bd
      // 2b2: ldc2_w -5547784308022618604
      // 2b5: lload 5
      // 2b7: invokedynamic à (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AA3687.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bc: athrow
      // 2bd: ldc2_w -5548054878743194555
      // 2c0: lload 5
      // 2c2: pop2
      // 2c3: pop2
      // 2c4: invokevirtual net/minecraft/class_239.method_17784 ()Lnet/minecraft/class_243;
      // 2c7: astore 13
      // 2c9: aload 11
      // 2cb: aload 7
      // 2cd: ifnull 30b
      // 2d0: ifnull 309
      // 2d3: goto 2e1
      // 2d6: ldc2_w -5547784308022618604
      // 2d9: lload 5
      // 2db: invokedynamic à (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AA3687.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e0: athrow
      // 2e1: aload 4
      // 2e3: aload 11
      // 2e5: aload 13
      // 2e7: iload 8
      // 2e9: ldc2_w -5541153228533708797
      // 2ec: lload 5
      // 2ee: pop2
      // 2ef: pop2
      // 2f0: checkcast net/minecraft/class_243
      // 2f3: checkcast net/minecraft/class_243
      // 2f6: invokeinterface org/rusherhack/client/api/render/IRenderer3D.drawLine (Lnet/minecraft/class_243;Lnet/minecraft/class_243;I)V 4
      // 2fb: goto 309
      // 2fe: ldc2_w -5547784308022618604
      // 301: lload 5
      // 303: invokedynamic à (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AA3687.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 308: athrow
      // 309: aload 13
      // 30b: astore 11
      // 30d: fload 12
      // 30f: ldc_w 0.5
      // 312: fadd
      // 313: dup
      // 314: fstore 12
      // 316: goto 084
      // 319: return
   }

   @Override
   public String getMetadata() {
      long var1 = a ^ 23895331138252L;
      long var10001 = 2334742359831832112L;
      var10001 = 2341217991529276233L;
      return this.ǉ.getDisplayValue();
   }

   @Subscribe
   private void ÿ(EventRender3D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_AA3687.a J
      // 003: ldc2_w 68694720171991
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 6
      // 00b: ldc2_w -8833779204921402907
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 014: aload 1
      // 015: ldc2_w -8835223920268181104
      // 018: lload 2
      // 019: pop2
      // 01a: pop2
      // 01b: invokevirtual org/rusherhack/client/api/events/render/EventRender3D.getRenderer ()Lorg/rusherhack/client/api/render/IRenderer3D;
      // 01e: astore 5
      // 020: astore 4
      // 022: aload 6
      // 024: aload 5
      // 026: dup_x1
      // 027: aload 1
      // 028: ldc2_w -8835559022946944342
      // 02b: lload 2
      // 02c: pop2
      // 02d: pop2
      // 02e: invokevirtual org/rusherhack/client/api/events/render/EventRender3D.getMatrixStack ()Lnet/minecraft/class_4587;
      // 031: ldc2_w -8833471614228328732
      // 034: lload 2
      // 035: pop2
      // 036: pop2
      // 037: checkcast net/minecraft/class_4587
      // 03a: invokeinterface org/rusherhack/client/api/render/IRenderer3D.begin (Lnet/minecraft/class_4587;)V 2
      // 03f: ldc2_w -8835368783037232861
      // 042: lload 2
      // 043: pop2
      // 044: pop2
      // 045: getfield org/rusherhack/client/impl/Module_AA3687.Ǧ Lorg/rusherhack/core/setting/NumberSetting;
      // 048: ldc2_w -8828126425345662880
      // 04b: lload 2
      // 04c: pop2
      // 04d: pop2
      // 04e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 051: checkcast java/lang/Float
      // 054: ldc2_w -8835791756739090177
      // 057: lload 2
      // 058: pop2
      // 059: pop2
      // 05a: invokevirtual java/lang/Float.floatValue ()F
      // 05d: ldc2_w -8831650463005895675
      // 060: lload 2
      // 061: pop2
      // 062: pop2
      // 063: invokeinterface org/rusherhack/client/api/render/IRenderer3D.setLineWidth (F)V 2
      // 068: ldc2_w -8831591989392918050
      // 06b: lload 2
      // 06c: pop2
      // 06d: pop2
      // 06e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 071: ldc2_w -8835217180438581277
      // 074: lload 2
      // 075: pop2
      // 076: pop2
      // 077: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 07a: ldc2_w -8835622024717154572
      // 07d: lload 2
      // 07e: pop2
      // 07f: pop2
      // 080: invokevirtual net/minecraft/class_638.method_18456 ()Ljava/util/List;
      // 083: ldc2_w -8835452376518334759
      // 086: lload 2
      // 087: pop2
      // 088: pop2
      // 089: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 08e: dup
      // 08f: astore 0
      // 090: ldc2_w -8832888747441171330
      // 093: lload 2
      // 094: pop2
      // 095: pop2
      // 096: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 09b: ifeq 1da
      // 09e: aload 0
      // 09f: ldc2_w -8834479684435331389
      // 0a2: lload 2
      // 0a3: pop2
      // 0a4: pop2
      // 0a5: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0aa: checkcast net/minecraft/class_1657
      // 0ad: dup
      // 0ae: astore 7
      // 0b0: ldc2_w -8831591989392918050
      // 0b3: lload 2
      // 0b4: pop2
      // 0b5: pop2
      // 0b6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0b9: ldc2_w -8834238447460219402
      // 0bc: lload 2
      // 0bd: pop2
      // 0be: pop2
      // 0bf: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0c2: ldc2_w -8834550506967574138
      // 0c5: lload 2
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: invokevirtual net/minecraft/class_1297.equals (Ljava/lang/Object;)Z
      // 0cb: aload 4
      // 0cd: ifnull 128
      // 0d0: ifne 13c
      // 0d3: goto 0e3
      // 0d6: ldc2_w -8834055692657467279
      // 0d9: lload 2
      // 0da: pop2
      // 0db: pop2
      // 0dc: checkcast net/minecraft/class_151
      // 0df: invokestatic org/rusherhack/client/impl/Module_AA3687.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e2: athrow
      // 0e3: aload 6
      // 0e5: aload 4
      // 0e7: ifnull 13e
      // 0ea: goto 0fa
      // 0ed: ldc2_w -8834055692657467279
      // 0f0: lload 2
      // 0f1: pop2
      // 0f2: pop2
      // 0f3: checkcast net/minecraft/class_151
      // 0f6: invokestatic org/rusherhack/client/impl/Module_AA3687.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f9: athrow
      // 0fa: ldc2_w -8833289207430121378
      // 0fd: lload 2
      // 0fe: pop2
      // 0ff: pop2
      // 100: getfield org/rusherhack/client/impl/Module_AA3687.ɯ Lorg/rusherhack/core/setting/BooleanSetting;
      // 103: ldc2_w -8828126425345662880
      // 106: lload 2
      // 107: pop2
      // 108: pop2
      // 109: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 10c: checkcast java/lang/Boolean
      // 10f: ldc2_w -8834971374884474468
      // 112: lload 2
      // 113: pop2
      // 114: pop2
      // 115: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 118: goto 128
      // 11b: ldc2_w -8834055692657467279
      // 11e: lload 2
      // 11f: pop2
      // 120: pop2
      // 121: checkcast net/minecraft/class_151
      // 124: invokestatic org/rusherhack/client/impl/Module_AA3687.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 127: athrow
      // 128: ifne 13c
      // 12b: aload 0
      // 12c: goto 090
      // 12f: ldc2_w -8834055692657467279
      // 132: lload 2
      // 133: pop2
      // 134: pop2
      // 135: checkcast net/minecraft/class_151
      // 138: invokestatic org/rusherhack/client/impl/Module_AA3687.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13b: athrow
      // 13c: aload 6
      // 13e: aload 7
      // 140: dup
      // 141: aload 4
      // 143: ifnull 1af
      // 146: ldc2_w -8831591989392918050
      // 149: lload 2
      // 14a: pop2
      // 14b: pop2
      // 14c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 14f: ldc2_w -8834238447460219402
      // 152: lload 2
      // 153: pop2
      // 154: pop2
      // 155: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 158: ldc2_w -8834550506967574138
      // 15b: lload 2
      // 15c: pop2
      // 15d: pop2
      // 15e: invokevirtual net/minecraft/class_1297.equals (Ljava/lang/Object;)Z
      // 161: ifeq 19b
      // 164: goto 174
      // 167: ldc2_w -8834055692657467279
      // 16a: lload 2
      // 16b: pop2
      // 16c: pop2
      // 16d: checkcast net/minecraft/class_151
      // 170: invokestatic org/rusherhack/client/impl/Module_AA3687.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 173: athrow
      // 174: aload 6
      // 176: ldc2_w -8833345676377802968
      // 179: lload 2
      // 17a: pop2
      // 17b: pop2
      // 17c: getfield org/rusherhack/client/impl/Module_AA3687.ˀ Lorg/rusherhack/core/setting/NumberSetting;
      // 17f: ldc2_w -8828126425345662880
      // 182: lload 2
      // 183: pop2
      // 184: pop2
      // 185: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 188: checkcast java/lang/Float
      // 18b: goto 1b2
      // 18e: ldc2_w -8834055692657467279
      // 191: lload 2
      // 192: pop2
      // 193: pop2
      // 194: checkcast net/minecraft/class_151
      // 197: invokestatic org/rusherhack/client/impl/Module_AA3687.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 19a: athrow
      // 19b: aload 6
      // 19d: ldc2_w -8835098075810048212
      // 1a0: lload 2
      // 1a1: pop2
      // 1a2: pop2
      // 1a3: getfield org/rusherhack/client/impl/Module_AA3687.ռ Lorg/rusherhack/core/setting/NumberSetting;
      // 1a6: ldc2_w -8828126425345662880
      // 1a9: lload 2
      // 1aa: pop2
      // 1ab: pop2
      // 1ac: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1af: checkcast java/lang/Float
      // 1b2: ldc2_w -8835791756739090177
      // 1b5: lload 2
      // 1b6: pop2
      // 1b7: pop2
      // 1b8: invokevirtual java/lang/Float.floatValue ()F
      // 1bb: aload 1
      // 1bc: ldc2_w -8833952637152978918
      // 1bf: lload 2
      // 1c0: pop2
      // 1c1: pop2
      // 1c2: invokevirtual org/rusherhack/client/api/events/render/EventRender.getPartialTicks ()F
      // 1c5: aload 5
      // 1c7: ldc2_w -8827618295652513247
      // 1ca: lload 2
      // 1cb: pop2
      // 1cc: pop2
      // 1cd: checkcast org/rusherhack/client/api/render/IRenderer3D
      // 1d0: checkcast net/minecraft/class_1657
      // 1d3: invokevirtual org/rusherhack/client/impl/Module_AA3687.Դ (Lnet/minecraft/class_1657;FFLorg/rusherhack/client/api/render/IRenderer3D;)V
      // 1d6: aload 0
      // 1d7: goto 090
      // 1da: aload 5
      // 1dc: ldc2_w -8827472648553080601
      // 1df: lload 2
      // 1e0: pop2
      // 1e1: pop2
      // 1e2: invokeinterface org/rusherhack/client/api/render/IRenderer3D.end ()V 1
      // 1e7: return
   }

   static {
      b();
      long var5 = a ^ 925906806473L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[10];
      int var12 = 0;
      String var11 = "¦s\u009f\u001bL40~.é?\u00885ªOV øa\u008a3V\u0099Õ\u0016\u0087ä|u¯Ïñ!{µ\u001a\u0007\u008e£Q(5»\u0099\u0003\b\u0001©\u000b ¨~\u0083Ï\u0092\u0013©'½\u0000Ì)\u001a$\u009d`I\u0002ÕtW\u0098\u009c\u0006\u001dÖÈDA*êÃ\u0010¹ à¯XXw  A3?D\u0098º\u0006\u0010/zt\u0082&Di\u0081\u0098\u0098Å:E£+\u0096\u0018\t\u008déäØÂÝ\u0090ê¶p¶\u0098ÐSV¨\u0082Ñd\u001c°\rFX\"§¼\u0088»sPâ\u0010à\u0094Ç°r\u00911\u0014\u0005{«\u0010,jß3WR\u001fàè5\u0099f9Ñ\u009d\u009f¢^NJ©õ\u0094\u0010Ì'|]\u0001\u0087È÷¹>+â\u0016·ogÉ-\u0003wtðlVz®\u001bI\u0080¨6\u0099T\u0092U4HëN¹p\fæ\u0010Ã*°\u0003ù[aç\"E\u0013j\u0006x\tó";
      int var13 = "¦s\u009f\u001bL40~.é?\u00885ªOV øa\u008a3V\u0099Õ\u0016\u0087ä|u¯Ïñ!{µ\u001a\u0007\u008e£Q(5»\u0099\u0003\b\u0001©\u000b ¨~\u0083Ï\u0092\u0013©'½\u0000Ì)\u001a$\u009d`I\u0002ÕtW\u0098\u009c\u0006\u001dÖÈDA*êÃ\u0010¹ à¯XXw  A3?D\u0098º\u0006\u0010/zt\u0082&Di\u0081\u0098\u0098Å:E£+\u0096\u0018\t\u008déäØÂÝ\u0090ê¶p¶\u0098ÐSV¨\u0082Ñd\u001c°\rFX\"§¼\u0088»sPâ\u0010à\u0094Ç°r\u00911\u0014\u0005{«\u0010,jß3WR\u001fàè5\u0099f9Ñ\u009d\u009f¢^NJ©õ\u0094\u0010Ì'|]\u0001\u0087È÷¹>+â\u0016·ogÉ-\u0003wtðlVz®\u001bI\u0080¨6\u0099T\u0092U4HëN¹p\fæ\u0010Ã*°\u0003ù[aç\"E\u0013j\u0006x\tó"
         .length();
      char var10 = 16;
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var11.substring(++var17, var17 + var10);
         byte var10001 = -1;

         while (true) {
            byte[] var15 = var7.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = a(var15).intern();
            switch (var10001) {
               case 0:
                  var14[var12++] = var26;
                  if ((var17 += var10) >= var13) {
                     b = var14;
                     c = new String[10];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -6290112258521259238L;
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
                     f = var30;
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

                  var11 = "\u001d\u001euÿ<\u0018\u008dþÍ\u0011\u0087¤\u0018B\u008f°\u0010Sõ\u0096\u0007§\u009fùä\u008dË±k\b\u009aä}";
                  var13 = "\u001d\u001euÿ<\u0018\u008dþÍ\u0011\u0087¤\u0018B\u008f°\u0010Sõ\u0096\u0007§\u009fùä\u008dË±k\b\u009aä}".length();
                  var10 = 16;
                  var17 = -1;
            }

            var18 = var11.substring(++var17, var17 + var10);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 813;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_AA3687", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_AA3687" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = g[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 51;
               case 1 -> 34;
               case 2 -> 13;
               case 3 -> 11;
               case 4 -> 35;
               case 5 -> 63;
               case 6 -> 59;
               case 7 -> 8;
               case 8 -> 31;
               case 9 -> 4;
               case 10 -> 17;
               case 11 -> 52;
               case 12 -> 55;
               case 13 -> 26;
               case 14 -> 16;
               case 15 -> 18;
               case 16 -> 9;
               case 17 -> 27;
               case 18 -> 39;
               case 19 -> 2;
               case 20 -> 30;
               case 21 -> 41;
               case 22 -> 50;
               case 23 -> 12;
               case 24 -> 6;
               case 25 -> 47;
               case 26 -> 40;
               case 27 -> 49;
               case 28 -> 3;
               case 29 -> 28;
               case 30 -> 62;
               case 31 -> 7;
               case 32 -> 38;
               case 33 -> 61;
               case 34 -> 1;
               case 35 -> 46;
               case 36 -> 32;
               case 37 -> 42;
               case 38 -> 21;
               case 39 -> 37;
               case 40 -> 5;
               case 41 -> 20;
               case 42 -> 10;
               case 43 -> 48;
               case 44 -> 19;
               case 45 -> 15;
               case 46 -> 45;
               case 47 -> 23;
               case 48 -> 53;
               case 49 -> 33;
               case 50 -> 54;
               case 51 -> 60;
               case 52 -> 29;
               case 53 -> 43;
               case 54 -> 44;
               case 55 -> 36;
               case 56 -> 14;
               case 57 -> 58;
               case 58 -> 56;
               case 59 -> 0;
               case 60 -> 24;
               case 61 -> 22;
               case 62 -> 25;
               default -> 57;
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
      g[0] = "r\u0000\u001d\";#n\u001a\u001f~!7~\u0019To%?x\u001c\u000e\"(&t\\\u001fz,8i\u0001T~,8y\u0017\b\"\f x\u001c\u000e^,8y\u0017\b";
      g[1] = float.class;
      i[1] = "java/lang/Float";
      g[2] = ":(nF\u0010T&2l\u001a\n@61'\u000b\u000eH04}F\u0003Q<t{\r\fE0('!0D;>l\u001a\u0007Sf\u001e";
      g[3] = void.class;
      i[3] = "java/lang/Void";
      g[4] = "\\;oEyo@!m\u0019c{P\"&\bgsV'|EbwC%&Ŕ";
      g[5] = "\u0016\rD^sP\u0016\rS\u0002\u007f_\fFS\u001c\u007fJ\u000b7\u0001F+\u000e";
      g[6] = "\\u\u0004o\u0004_\\u\u00133\bPF>\u0013-\bEAODtQ\u0001";
      g[7] = "!XfSC%!Xq\u000fO*;\u0013q\u0011O?<b$N\u0016";
      g[8] = "=<\u0000\u0001\u001dH#4\u001aN\u007fT$)";
      g[9] = "R$u#bPR$b\u007fn_HobanJO\u001e2<?";
      g[10] = "ea1t\u007f(ea&(s'\u007f*&6s2x[rn$";
      g[11] = "\u0003L2$7\u0000\u001fV0x-\u0014\u000fU{i)\u001c\tP!$$\u0005\u0005\u00100| \u001b\u0018M{x \u001b\b['$\u0000\u0003\tP!X \u001b\b['9\u0001";
      g[12] = "I^5)SWUD7uICEG|dNPC\u0002!bUVOB5)rGRX;iF";
      g[13] = "c,\fo:hh#\u001d [fc(\u0019z";
      g[14] = "AJc3Cb]PaoYvMS*~^eK\u0016wxEcGVc3\u007fbCZaobrZLmsV";
      g[15] = boolean.class;
      i[15] = "java/lang/Boolean";
      g[16] = "%F2bw=;N(-\u0010<*U%w6:";
      g[17] = "\u0000\rJ^o\t\u001c\u0017H\u0002u\u001d\f\u0014\u0003\u0013r\u000e\nQ^\u0015i\b\u0006\u0011J^_\u0013\u0000\u0013H\u0011s/\n\u000bY\u0019s\u001b";
      g[18] = "\u0010\u001b$\u0001K/\f\u0001&]Q;\u001c\u0002mLU3\u001a\u00077\u0001P7\u000f\u0005m͟";
      g[19] = "N/\u0003'\u0002%E \u0012h\u007f=V'\u001b!";
      g[20] = "\u001bZ\u0002>*7\u0010U\u0013qF4\u001eW\u0011>j";
      g[21] = ">>\u0017x1U51\u00067YU;>\u0015";
      g[22] = "BM\u0011du;^W\u00138o/NTX)k'HQ\u0002df>D\u00111&h,LS\u0005";
      g[23] = "ER8X\n*ER/\u0004\u0006%_\u0019/\u001a\u00060Xh}CV";
      g[24] = "7|\nH\u0004-*iRjE 2o";
      g[25] = "\u0011z\u0010P?N\r`\u0012\f%Z\u001dcY\u001d!R\u001bf\u0003P,K\u0017&\u0011\u001b,O\u000bz\u0012P T\u001a}\u001b\u001bcv\u0011l\u0002\u0012(x\u001f|\u0012\u0019\"I\u0007";
      g[26] = "ov<\u0007c5FO \u001dai\\[0\u001e*x[H6[w~@N:\u001bc5g_'\u0001muS\u0001";
      g[27] = ".qa\u00076#0y{HW4.ut\u0012k";
      g[28] = "|\u000b\"\u001c\u001e1`\u0011 @\u0004%p\u0012kQ\u0000-v\u00171\u001c\r4zW6W\u00180z\u0017\"\u001c/+\u007f\u00167a\t0g\u0010+U";
      g[29] = "(\u001ck\u0011\b\r4\u0006iM\u0012\u0019$\u0005\"\\\u0016\u0011\"\u0000x\u0011\u001b\b.@jZ\u001b\f2\u001ci\u0011\u0019\u0017*\u0003mQ\u001eV&\u001ck\u00118\u0014(\rgm\u001f\u001e\"\u001ciQ\u0019\u001d";
      g[30] = "4\u001cJIpf(\u0006H\u0015jr8\u0005\u0003\u0004ma>@^\u0002vg2\u0000JIG}.\u0003~\u0002vg2\u0000J";
      g[31] = "?h\u0011*3\b!`\u000be{\b;j\u0013\"r\u0013{K\b$q\u00184g4>m\r9`\u00029";
      g[32] = "\u0002>~Q#_\u001e$|\r9K\u000e'7\u001c=C\b\"mQ0Z\u0004b\u007f\u001a0^\u0018>|Q<E\t9u\u001a\u007fg\u0002(l\u00134";
      g[33] = "t\u007f>&|\u001e]F\"<~BGR2?5S@A4zhU[G8:|\u001e|V% r^H\b";
      g[34] = "A\u0001[6j^]\u001bYjpJM\u0018\u0012{tBK\u001dH6qF^\u001f\u0012њ";
      g[35] = "JqKL\u0017:VkI\u0010\r.Fh\u0002\u0001\t&@mXL\f\"Uo\u0002Ğ";
      g[36] = "^$}p|-B>\u007f,f9R=4=b1T8npg5A:4ǭ";
      g[37] = int.class;
      i[37] = "java/lang/Integer";
      g[38] = ":P5]V5:P\"\u0001Z: \u001b\"\u001fZ/'jrJ\u000eepV-\u0012H/\u000b\u0007uA";
      g[39] = "\u0002DpM5B\u001e^r\u0011/V\u000e]9\u0000+^\bXcM.Z\u001dZ9ą";
      g[40] = "*/il\u001f8*/~0\u001370d~.\u0013\"7\u0015.{Dd";
      g[41] = "L7,\u001f}qL7;Cq~V|;]qkQ\rj\u0002)<A>9BcG\u0010fh";
      g[42] = "=B\u0000)i\u001e=B\u0017ue\u0011'\t\u0017ke\u0004 xF37";
      g[43] = "qY\u001c>\\\u0014zV\rq?\u0019oP";
      g[44] = double.class;
      i[44] = "java/lang/Double";
      g[45] = "\u001e\u00169_`M\u0015\u0019(\u0010\u0007O\u0000\u0012([<";
      g[46] = ";6\u0007L\u0019i',\u0005\u0010\u0003}7/N\u0001\u0007u1*\u0014L\nl=j\u0015\u0016\u0002p'j%\f\u001fu =5\u0016\u0002p'";
      g[47] = "9@\u0011 c(9@\u0006|o'#\u000b\u0006bo2$zT<7v";
      g[48] = "\u0010%\f\u0015\u000bW\u0010%\u001bI\u0007X\nn\u001bW\u0007M\r\u001fK\u0002S\u0007Z#\u0014Z\u0015M!sA\rV";
      g[49] = "I\u0013\\nY\bB\u001cM!$\u001dP\u0006Ob";
      g[50] = long.class;
      i[50] = "java/lang/Long";
      g[51] = "XZ\u0014l`\u000bXZ\u00030l\u0004B\u0011\u0003.l\u0011E`S{8[";
      g[52] = "\u0011nU&C\u000b@?\u0017(y# \u001b+K\u0019TI?W(H\u0005\u000b1";
      g[53] = "pRl=R^!\u0003.3h}K$(72rZnmoYAl\u000e8)YE\u0010Wka\u0014Ap\u0002-a\u0010=)Qe,\u0014]|\u0017e(hEm\f6,\fDl\u00006P";
      g[54] = "\n`@xz\u000eUcGi\u0005\u0003Ur{#e\u0011_p\u0003t>\u0011Z\u001e";
      g[55] = "\u0018\u007f(\u001b\u001enDr\"\ttxDr\u001c\b\u001eJEb;\u0014\u0012~S\u001e!H\u0013wOx=J\rx($'\n\u0018\u007fPs|\n\u001d\u0011";
      g[56] = "&%et\fUtv66mУ\u001dz%s\u0004Tm|ip\u001f";
      g[57] = "7\u0000*\u0003\u0016\u000bp\u0001k\u0019u\u001c!\u0011t\u001c\u0019.uR+KNy7\u001di\u0000\u0004\u0000}\u0006u\u0019u";
      g[58] = "PXu:bg\u0002\u000b&x\u0003ƞk\u0001\u007f<q<\u0006\u0004 g3";
      g[59] = "1U\u0015\u0010a\fc\u0006FR\u0000Ԉ\nS]J;Q{\u0019^\u001ez43W\u0015R|Tf\u0011\u0015V\u0000\r5YXR`XsY\\.9J1\t[NfI6\u0018$\u0014`Kf\u0006\\C;Kch";
      g[60] = "tIj\u0019Xt(D`\u000b2d)T[\u001eVv)(4L@a-\u00159\u000eIqD";
      g[61] = "FEWZ6^@\tTA\u000fUIH4ZnHNS\u00113fV\u0019\fTB`\\\u001dPnQ~\u0017M\r\u001eW2\u0014V4";
      g[62] = "~\u001bm\u001b>\u0000!\u0018j\nA\f=\f)> \u0006*e*J+\u001e?\boD!\u0010G\u0019f\u0010?\u0018*\\h\u001a1`?\u00184\u0018=\u0004>\u00198\u0018AZ'\u001a:\u00149\r|\u001a?z";
      g[63] = "\u0016\u0001o\u0018~=\u0010Ml\u0003G\"\u0019\f\b\u0018#0\u0019*\u0019;G5\t\u00124\r#4\b\u001e4q";
      g[64] = "Y\u001e5E%y\u0004\u00042\u001a@e\u0006\u00108G\u00172YMc+}6\b\u0001 \u0014&gY\u0012";
      g[65] = "$\u0012c \u001c\u0000vA0b}Ռ\u001fF;.C^{M?w\u0000";
      g[66] = "d\u0005\u0003\u0012\b!aZXPk7mBe\u0001\u0010-j__\u0001\u0017=\u0000Z^]V70]\u0004\u001d\u000bLd\u0005\u0003\u0012\b!aZXPk";
      g[67] = "R!]3A[C1B69UY4[cPY`:[sT?W+\u00026\u0003NQ!\u0006j9";
      g[68] = "/\u001c\u001e\u0000\u0019{i\u0006\bQ bn\u0017\u001bY\\dhz\u000bZ\u001ae*\u001e\u0010\u0001Ri\u0012";
      g[69] = "\u0001U>gxyS\u0006m%\u0019Ư:\u0001fi''^\nb0d";
      g[70] = "d\u0010CMQS!\u001eIC)PyMM_~\u0007#\u001d\u00103TDbADZIBf\u001f";
      g[71] = ".'~(\u0015}{$>ry,|#Tu\u001f/|%cbyzodog\u0019%lc~\u0018";
      g[72] = "\\@\u0015+A;\u001d[\u0011m|'@Lj(\u0006&@G\u00035\u0000\"\u001e*\u0017/\u0006=LC\n)\u0002c!";
      g[73] = "fHtbLH#F~l4K{\u0015zpc\u001c!E$\u001cI_`\u0019suTYdG";
      g[74] = "Wr\u007f0\u0006E\f#.#z\u001f\u00073p+\u0016-S\u007f,qDzW)o|C\u0002\u00113y-z";
      g[75] = "\u0013#\u007f$.\u0012F ?~BCA'J}>VM+Th+GO[3~#M\u0015kc\u007f.C,";
      g[76] = "Xf\u00141jlZoPw\u0016nGkC/m\u0003\u000f-X!\u007f>\u0002oQ1\u0016jF+\u0012qglL/NK";
      g[77] = "i7f]\u0003\tx'yX{\u0013l!y\r<\u0003\u0005,|]CWt*vY\u001fmi7f]\u0003\tx'yX{";
      g[78] = "\u001d{bC^\u0003W`~Z/\u0014\u0007f{TxC]0%8T\n\u001bpnA\u001e\u0011\u0007i";
      g[79] = "\f\t\u0007CR=\u0004[\u0019G*5\u0006U\nTt2\u0006O\u000e(\u0013dSN\u001fHF\"SJc";
      g[80] = "\u0003d2 PAQ7ab1\u0010868x\u0000HDe`|SyWbe/\u0000\u0005\u0004:a|1";
      g[81] = "g^K[)5%\u0019'Q{9M\b]Bw,q=FUu>\u0015X\u0018\u000fj9u\r^\u000fnE";
      g[82] = "Q(~LrHK.'P\u0012GI zPE\u0010\u0013q.<kLH=~]qJ\u0011!";
      g[83] = "|{)%Aqe\u007f8#<á\u0006<f3Xhb%b\"^";
      g[84] = "^\u0013 qB#NDq3-;Q\u00070,W,z\u0019+\u000bP%X~|v_+UCq4V;<Ov?G(\u0001B46WA";
      g[85] = "\u000e{Ca\u0013xSaD>vdQuNc!3\u000f\"\u0016\u000fIhA%S3\u0006i\u000b\"";
      g[86] = "d;'|3\u0016ad|>P\u0014m|So+\u0003dinP9\u001f}m\u001fb0\u00021zrsn\u0004l\u0000";
      g[87] = "xdzB\u0003\\~(yY:MaO*J\\F}jCBB\u0011\"/2DH\u0015~\u0015";
      g[88] = "_\"Kn#7B,D=\u0013f<#\u0014-\"0Q2J+\u007fJP/\rei'Aq\u000b8\u0013";
      g[89] = "nK\u001d\t}5$HIH\u0018),O\u0010VcDd\t\u000bXqyiK\u0002H\u0018--\u000fA\bi+'\u000b\u001d2";
      g[90] = "\b\r\u0003X\rj\u0013VKT5h\u000f\u0017E>\u00045\u0010\rP\u0003\tw\u0019\u001d9";
      g[91] = "Z9*4y7\u001b\".rD;@(U7>*F><*8.\u0018S(0>1J:56:o'";
      g[92] = "yZ\u0007\"W;>[F84,oKY=X\u001e;\b\u0006j\bI~\u0007S$L$;\tY*4";
      g[93] = "Tm\u0014\fr0I7F\u0000\u0012(L!u\nv4G]S\u001ep+V9R\u001f|+*";
      g[94] = "{\u000b%Jis#\u0000%\u001e\u000exs\t&\trod=*\u000ercx\t<rh?y\u0000 \u0014t=g\u000fGHn}r\b?\u001f5}wf";
      g[95] = "`D\u0016;q;%\u0017\u0015!\n<yV\u0017%r:{C\u00062G;cK\u0006.T0t*\ncg/cUAej9\u001f\u0013Env!\u007fF\u0003nr]c\u001a\u0010!r0&\u0014\u001a/\n";
      g[96] = "\"'S\u0011D\u0012pt\u0000S%ȵ\u0019~Y\u0017WIt{\u0006L\u0015";
      g[97] = "JK@'\u0010gQ\u0010\b+(cIZ<,X\u007f H\u0002|\u00109QN\bxL\u0003";
      g[98] = "\u0011.(\u0003\u00181\b*9\u0005eչkz3W[3\u000fq7\u000e\u0018";
      g[99] = "B\u0015K\u0001\u0011@[\u0011Z\u0007lІ8APURB\\JT\f\u0011";
      g[100] = "\t\u000f#G]sL\u0001)I%p\u0014R-Ur'N\u0002q9Xd\u000f^$PEb\u000b\u0000";
      g[101] = "1xV-\fL+q\u0017?hy\u001cP'\u001f2#1xV-\fL+q\u0017?";
      g[102] = "]~Kx(0U,U|P(Z!R~\u001783|\u0010\",*S)V\"(V]~Kx(0U,U|P";
      g[103] = "\u0007\u0014\bx\rnFV[ |8\u0016\u0001Vs+oHQ\u000f/|&\u000fVUnDgM\u0005\r";
      g[104] = "m\u0013Wcrm2\u0010Pr\rg9\u0002\rd\r1>\f\r;=a?\u0001\u0003\u00027m+\u0001\u0002z`6+\u0004l";
      g[105] = "\u001d\"\u00162q~\f'ZcI,\u0011<]g/;0'Bg\f&\b\"FqI5T8\u001ceq8\u0013vX\n";
      g[106] = ";_v:]\u001bi\f%x<˫\u0000\u000b.4\u0002Ed\u0000*mA";
      g[107] = "#\fOj4 q_\u001c(Uɿ\u0018ZC$)&w\fDl$";
      g[108] = "S#$7\u0017oY}5.rԐ?t/-C%Req+\u001e_";
      g[109] = "\n\u0000WISt\u0013\u0004FO.֜pTL\u001d\u0010v\u0014_HDS";
      g[110] = "fJ\n\u0017a[4\u0019YU\u0000Σ]\u001c\u0006Y|]2J\u0001\u0011q";
      g[111] = "\rW@.dr\u000f^\u0004h\u0018Q:a7\u0011YVkA\u000ejba\u0004C\u0007.$";
      g[112] = "\u0001*\"+C\u000e\u0001*%&yŌf#~?H\u001f\u000b2 9\u0015e\n/gw\u0003\b\u001bqa*y";
      g[113] = "\"ZN $m\"\u0000\u0012/N[\u0007c4\u0003\bQZG\u0015|,v+GO #";
      g[114] = "njR)y\n1iU8\u0006\u0011:h-)`\u0007\bu\u00054fjn+X4z\n;mX0\u0006P7k\u0005&~\u0007lk\u0000H";
      g[115] = "G\u000f@\rv\u0002[\u0015\\\u0016I\u0018Bk\u0003\u000f \u0013L\u0019^\u0015'L";
      g[116] = "\u007f9\u000e\u0013Un$h_\u0000)4/x\u0001\bE\u0006{;^S\u0013Q0a\u0006\u000bD5(i\u001b\u001e)*/:\u0019\f[m.{\u0003o";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               g[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     g[var4] = var13;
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
               var12 = D(925270243368363L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               g[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(925270243368363L, 0L);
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
                     g[var4] = var19;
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
               var23 = D(925270243368363L, 0L);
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
         if (var8 != 'm' && var8 != 'c' && var8 != 'J' && var8 != 193) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 250) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 224) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'm') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'c') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'J') {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_AA3687" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
