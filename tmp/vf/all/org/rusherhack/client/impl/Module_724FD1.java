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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1528;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2382;
import net.minecraft.class_3965;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.events.world.EventEntity$Add;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.Pair;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Module_724FD1 extends ToggleableModule {
   private final NumberSetting<Integer> ĵ;
   private class_2350 ǒ;
   private static final class_2338[] ϔ;
   private final ColorSetting Ŗ;
   private class_2338 C;
   private static final class_2338[] ԙ;
   private final Timer Ƴ;
   private final BooleanSetting Ǜ;
   private final BooleanSetting N;
   private final BooleanSetting ĸ;
   private final EnumSetting<Enum_D32ADF> Ú;
   private final BooleanSetting Ǉ;
   private static final class_2338[] Ҽ;
   private static final class_2338[] Ʌ;
   private final NumberSetting<Float> ӝ;
   private static final long a = C_D10D50.a(241416429483461090L, -4353232380141870208L, MethodHandles.lookup().lookupClass()).a(70480135372030L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[203];
   private static final String[] k = new String[203];

   public Module_724FD1() {
      long var1 = a ^ 125994394626777L;
      int var10014 = 1529;
      long var10015 = 8215606161628026650L ^ var1;
      short var60 = 6839;
      long var10016 = 443485669247436887L ^ var1;
      var10016 = 7964505853662559276L;
      super("AutoWither", "Automatically spawn a wither", ModuleCategory.PLAYER);
      short var70 = 14805;
      long var10017 = 2472012848339839806L ^ var1;
      var10017 = 7971890844306284465L;
      String var71 = "Mode";
      var10017 = 7971752131196142348L;
      this.Ú = new EnumSetting<>(var71, ӗ.HORIZONTAL);
      short var61 = 19024;
      var10016 = 6108401537687754942L ^ var1;
      var10016 = 7965049080937968649L;
      String var62 = "Delay";
      int var10018 = 1;
      var10017 = 7977441298803353693L;
      Integer var74 = 2;
      int var80 = 2 & 5;
      boolean var10019 = true;
      long var83 = 7977441298803353693L;
      Integer var81 = var80;
      var10018 = d<"b">(29886, 5995500521059038646L ^ var1);
      boolean var10020 = true;
      long var85 = 7977441298803353693L;
      this.ĵ = new NumberSetting<>(var62, var74, var81, var10018);
      var10014 = (short)14542;
      var10015 = 1950913856675047980L ^ var1;
      var10015 = 7971890844306284465L;
      String var54 = "SilentSwap";
      int var65 = 3 & 5;
      int var82 = 3 & 5;
      var10016 = 7965163847929655670L;
      this.ĸ = new BooleanSetting(var54, Boolean.valueOf((boolean)var65));
      int var10013 = 20493;
      long var55 = 4212693116325004008L ^ var1;
      long var56 = 7965049080937968649L;
      String var45 = "StrictDir";
      var10014 = 2 ^ 3;
      int var76 = 2 ^ 3;
      var10015 = 7965163847929655670L;
      this.N = new BooleanSetting(var45, Boolean.valueOf((boolean)var10014));
      short var10012 = 22745;
      long var46 = 7229935916963203638L ^ var1;
      long var47 = 7971890844306284465L;
      String var39 = "Rotate";
      var10013 = 5 >> 2;
      int var67 = 5 >> 2;
      long var58 = 7965163847929655670L;
      this.Ǉ = new BooleanSetting(var39, Boolean.valueOf((boolean)var10013));
      int var10011 = 7157;
      long var40 = 6813697915734608153L ^ var1;
      long var41 = 7965049080937968649L;
      String var33 = "Speed";
      long var49 = 7976528859689427527L;
      Float var42 = 180.0F;
      long var59 = 7976528859689427527L;
      Float var50 = 20.0F;
      var10015 = 7976528859689427527L;
      NumberSetting var10009 = new NumberSetting<>(var33, var42, var50, 180.0F);
      long var34 = 7965674425255742791L;
      this.ӝ = var10009.incremental(1.0);
      int var10010 = 535;
      long var35 = 1548274940694647027L ^ var1;
      long var36 = 7971890844306284465L;
      String var27 = "Render";
      var10011 = 2 ^ 3;
      var10013 = 2 ^ 3;
      long var43 = 7965163847929655670L;
      this.Ǜ = new BooleanSetting(var27, Boolean.valueOf((boolean)var10011));
      short var24 = 6169;
      long var28 = 3199760128712002303L ^ var1;
      long var29 = 7965049080937968649L;
      String var25 = "Color";
      long var30 = 7977358867499054021L;
      Color var31 = Color.CYAN;
      var10011 = d<"b">(19763, 8498859925362183230L ^ var1);
      boolean var52 = true;
      long var44 = 7977047289471464169L;
      ColorSetting var10007 = new ColorSetting(var25, ColorUtils.transparency(var31, (int)((Color)var10011)));
      int var10008 = 5 >> 2;
      var10010 = 5 >> 2;
      long var26 = 7966493172688145131L;
      this.Ŗ = var10007.setThemeSync((boolean)var10008);
      this.Ƴ = new Timer();
      e<"ç">(this, null, 7975975699945839782L, var1);
      e<"ç">(this, null, 7979168233633410792L, var1);
      BooleanSetting var10000 = e<"é">(this, 7976642939746783180L, var1);
      int var10003 = 2 ^ 3;
      Setting[] var10001 = new Setting[2 ^ 3];
      int var8 = 1;
      var8 = 3 & 4;
      int var10005 = 1;
      var10001[var8] = e<"é">(this, 7980043718123924722L, var1);
      e<"Ø">(var10000, var10001, 7963717337181785267L, var1);
      var10000 = e<"é">(this, 7979817681142541760L, var1);
      var8 = 4 ^ 5;
      var10001 = new Setting[4 ^ 5];
      int var11 = 1;
      var11 = 3 & 4;
      var10005 = (boolean)1;
      var10001[var11] = e<"é">(this, 7976430356361125211L, var1);
      e<"Ø">(var10000, var10001, 7963717337181785267L, var1);
      int var5 = d<"b">(31498, 5888618599428798976L ^ var1);
      int var13 = 1;
      var10001 = new Setting[var5];
      var13 = (boolean)1;
      var13 = 3 ^ 3;
      var10005 = (boolean)1;
      var10001[var13] = e<"é">(this, 7971434961452508078L, var1);
      var10005 = 2 ^ 3;
      var10001[2 ^ 3] = e<"é">(this, 7966167589868086543L, var1);
      boolean var20 = true;
      var10001[2] = e<"é">(this, 7964679558173174078L, var1);
      var20 = true;
      var10001[3] = e<"é">(this, 7977907847270097415L, var1);
      var20 = true;
      var10001[4] = e<"é">(this, 7979817681142541760L, var1);
      var20 = true;
      var10001[5] = e<"é">(this, 7976642939746783180L, var1);
      e<"Ø">(this, var10001, 7966699580308236479L, var1);
      int var7 = 3 & 4;
      boolean var16 = true;
      long var10002 = 7966240352241981856L;
      this.setNotify((boolean)var7);
   }

   @Subscribe
   private void Π(EventRender3D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_724FD1.a J
      // 003: ldc2_w 45671629083969
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w -7984962196630990508
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Ș.Ō ()I
      // 014: aload 1
      // 015: ldc2_w -7989038657275751572
      // 018: lload 2
      // 019: pop2
      // 01a: pop2
      // 01b: invokevirtual org/rusherhack/client/api/events/render/EventRender3D.getRenderer ()Lorg/rusherhack/client/api/render/IRenderer3D;
      // 01e: astore 7
      // 020: istore 4
      // 022: aload 5
      // 024: iload 4
      // 026: ifne 066
      // 029: ldc2_w -7986323172768812972
      // 02c: lload 2
      // 02d: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: ldc2_w -7985416632984777538
      // 035: lload 2
      // 036: pop2
      // 037: pop2
      // 038: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 03b: checkcast java/lang/Boolean
      // 03e: ldc2_w -7989854231712305632
      // 041: lload 2
      // 042: pop2
      // 043: pop2
      // 044: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 047: ifeq 084
      // 04a: goto 057
      // 04d: ldc2_w -7987150137780932086
      // 050: lload 2
      // 051: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: athrow
      // 057: aload 5
      // 059: goto 066
      // 05c: ldc2_w -7987150137780932086
      // 05f: lload 2
      // 060: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: athrow
      // 066: iload 4
      // 068: ifne 0ab
      // 06b: ldc2_w -7987133125673901250
      // 06e: lload 2
      // 06f: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: ifnonnull 08f
      // 077: goto 084
      // 07a: ldc2_w -7987150137780932086
      // 07d: lload 2
      // 07e: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: athrow
      // 084: return
      // 085: ldc2_w -7987150137780932086
      // 088: lload 2
      // 089: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: aload 7
      // 091: aload 1
      // 092: ldc2_w -7993531347689980523
      // 095: lload 2
      // 096: pop2
      // 097: pop2
      // 098: invokevirtual org/rusherhack/client/api/events/render/EventRender3D.getMatrixStack ()Lnet/minecraft/class_4587;
      // 09b: ldc2_w -7986369239644816360
      // 09e: lload 2
      // 09f: pop2
      // 0a0: pop2
      // 0a1: checkcast net/minecraft/class_4587
      // 0a4: invokeinterface org/rusherhack/client/api/render/IRenderer3D.begin (Lnet/minecraft/class_4587;)V 2
      // 0a9: aload 5
      // 0ab: dup
      // 0ac: dup_x1
      // 0ad: ldc2_w -7987133125673901250
      // 0b0: lload 2
      // 0b1: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: aload 5
      // 0b8: dup_x2
      // 0b9: ldc2_w -7988286067560935056
      // 0bc: lload 2
      // 0bd: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_2350; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: ldc2_w -7985313441429949603
      // 0c5: lload 2
      // 0c6: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Pair; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: astore 1
      // 0cc: ldc2_w -7982521752245150666
      // 0cf: lload 2
      // 0d0: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: ldc2_w -7985416632984777538
      // 0d8: lload 2
      // 0d9: pop2
      // 0da: pop2
      // 0db: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0de: checkcast org/rusherhack/client/impl/Enum_D32ADF
      // 0e1: ldc2_w -7982347432779301740
      // 0e4: lload 2
      // 0e5: pop2
      // 0e6: pop2
      // 0e7: getstatic org/rusherhack/client/impl/ӗ.HORIZONTAL Lorg/rusherhack/client/impl/ӗ;
      // 0ea: ldc2_w -7982429891367342610
      // 0ed: lload 2
      // 0ee: pop2
      // 0ef: pop2
      // 0f0: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 0f3: ifeq 10e
      // 0f6: ldc2_w -7992149739839214963
      // 0f9: lload 2
      // 0fa: invokedynamic I (JJ)[Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: aload 5
      // 101: goto 119
      // 104: ldc2_w -7987150137780932086
      // 107: lload 2
      // 108: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: athrow
      // 10e: ldc2_w -7989762339165754350
      // 111: lload 2
      // 112: invokedynamic I (JJ)[Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: aload 5
      // 119: ldc2_w -7988286067560935056
      // 11c: lload 2
      // 11d: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_2350; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: ldc2_w -7990522760341825521
      // 125: lload 2
      // 126: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)[Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: dup
      // 12c: astore 6
      // 12e: arraylength
      // 12f: istore 0
      // 130: bipush 5
      // 131: bipush 3
      // 132: ishr
      // 133: bipush 1
      // 134: dup
      // 135: pop2
      // 136: dup
      // 137: istore 8
      // 139: iload 0
      // 13a: if_icmpge 1a4
      // 13d: aload 6
      // 13f: iload 8
      // 141: aaload
      // 142: astore 9
      // 144: aload 7
      // 146: aload 5
      // 148: ldc2_w -7987133125673901250
      // 14b: lload 2
      // 14c: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: aload 9
      // 153: ldc2_w -7986440165269771547
      // 156: lload 2
      // 157: pop2
      // 158: pop2
      // 159: checkcast net/minecraft/class_2382
      // 15c: invokevirtual net/minecraft/class_2338.method_10081 (Lnet/minecraft/class_2382;)Lnet/minecraft/class_2338;
      // 15f: bipush 1
      // 160: dup
      // 161: pop2
      // 162: bipush 3
      // 163: bipush 4
      // 164: iand
      // 165: bipush 5
      // 166: bipush 2
      // 167: ishr
      // 168: dup_x1
      // 169: dup
      // 16a: pop2
      // 16b: aload 5
      // 16d: iinc 8 1
      // 170: ldc2_w -7987533723878435990
      // 173: lload 2
      // 174: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: ldc2_w -7990008158712418258
      // 17c: lload 2
      // 17d: pop2
      // 17e: pop2
      // 17f: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 182: ldc2_w -7987042110985447426
      // 185: lload 2
      // 186: pop2
      // 187: pop2
      // 188: checkcast net/minecraft/class_2338
      // 18b: invokeinterface org/rusherhack/client/api/render/IRenderer3D.drawBox (Lnet/minecraft/class_2338;ZZI)V 5
      // 190: iload 8
      // 192: iload 4
      // 194: ifne 211
      // 197: goto 139
      // 19a: ldc2_w -7987150137780932086
      // 19d: lload 2
      // 19e: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: athrow
      // 1a4: aload 5
      // 1a6: dup
      // 1a7: ldc2_w -7982521752245150666
      // 1aa: lload 2
      // 1ab: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: ldc2_w -7985416632984777538
      // 1b3: lload 2
      // 1b4: pop2
      // 1b5: pop2
      // 1b6: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1b9: checkcast org/rusherhack/client/impl/Enum_D32ADF
      // 1bc: ldc2_w -7982347432779301740
      // 1bf: lload 2
      // 1c0: pop2
      // 1c1: pop2
      // 1c2: getstatic org/rusherhack/client/impl/ӗ.HORIZONTAL Lorg/rusherhack/client/impl/ӗ;
      // 1c5: ldc2_w -7982429891367342610
      // 1c8: lload 2
      // 1c9: pop2
      // 1ca: pop2
      // 1cb: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 1ce: ifeq 1e9
      // 1d1: ldc2_w -7988904320396000543
      // 1d4: lload 2
      // 1d5: invokedynamic I (JJ)[Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: aload 5
      // 1dc: goto 1f4
      // 1df: ldc2_w -7987150137780932086
      // 1e2: lload 2
      // 1e3: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: athrow
      // 1e9: ldc2_w -7990440550869497822
      // 1ec: lload 2
      // 1ed: invokedynamic I (JJ)[Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2: aload 5
      // 1f4: ldc2_w -7988286067560935056
      // 1f7: lload 2
      // 1f8: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_2350; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: ldc2_w -7990522760341825521
      // 200: lload 2
      // 201: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)[Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: dup
      // 207: astore 6
      // 209: arraylength
      // 20a: istore 0
      // 20b: bipush 3
      // 20c: bipush 4
      // 20d: iand
      // 20e: bipush 1
      // 20f: dup
      // 210: pop2
      // 211: dup
      // 212: istore 8
      // 214: iload 0
      // 215: if_icmpge 27f
      // 218: aload 6
      // 21a: iload 8
      // 21c: aaload
      // 21d: astore 9
      // 21f: aload 7
      // 221: aload 5
      // 223: ldc2_w -7987133125673901250
      // 226: lload 2
      // 227: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22c: aload 9
      // 22e: ldc2_w -7986440165269771547
      // 231: lload 2
      // 232: pop2
      // 233: pop2
      // 234: checkcast net/minecraft/class_2382
      // 237: invokevirtual net/minecraft/class_2338.method_10081 (Lnet/minecraft/class_2382;)Lnet/minecraft/class_2338;
      // 23a: bipush 1
      // 23b: dup
      // 23c: pop2
      // 23d: bipush 2
      // 23e: bipush 5
      // 23f: iand
      // 240: bipush 4
      // 241: bipush 5
      // 242: ixor
      // 243: dup_x1
      // 244: dup
      // 245: pop2
      // 246: aload 5
      // 248: iinc 8 1
      // 24b: ldc2_w -7987533723878435990
      // 24e: lload 2
      // 24f: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: ldc2_w -7990008158712418258
      // 257: lload 2
      // 258: pop2
      // 259: pop2
      // 25a: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 25d: ldc2_w -7987042110985447426
      // 260: lload 2
      // 261: pop2
      // 262: pop2
      // 263: checkcast net/minecraft/class_2338
      // 266: invokeinterface org/rusherhack/client/api/render/IRenderer3D.drawBox (Lnet/minecraft/class_2338;ZZI)V 5
      // 26b: iload 4
      // 26d: ifne 35f
      // 270: iload 8
      // 272: goto 214
      // 275: ldc2_w -7987150137780932086
      // 278: lload 2
      // 279: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27e: athrow
      // 27f: aload 1
      // 280: iload 4
      // 282: ifne 2ac
      // 285: ifnull 352
      // 288: goto 295
      // 28b: ldc2_w -7987150137780932086
      // 28e: lload 2
      // 28f: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 294: athrow
      // 295: aload 1
      // 296: ldc2_w -7986875403004639370
      // 299: lload 2
      // 29a: pop2
      // 29b: pop2
      // 29c: invokevirtual org/rusherhack/core/utils/Pair.getA ()Ljava/lang/Object;
      // 29f: goto 2ac
      // 2a2: ldc2_w -7987150137780932086
      // 2a5: lload 2
      // 2a6: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ab: athrow
      // 2ac: checkcast net/minecraft/class_3965
      // 2af: dup
      // 2b0: astore 6
      // 2b2: ldc2_w -7987408082009012407
      // 2b5: lload 2
      // 2b6: pop2
      // 2b7: pop2
      // 2b8: invokevirtual net/minecraft/class_239.method_17784 ()Lnet/minecraft/class_243;
      // 2bb: dup
      // 2bc: astore 0
      // 2bd: aload 7
      // 2bf: dup_x1
      // 2c0: aload 6
      // 2c2: ldc2_w -7982024100295325205
      // 2c5: lload 2
      // 2c6: pop2
      // 2c7: pop2
      // 2c8: invokevirtual net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 2cb: bipush 3
      // 2cc: bipush 4
      // 2cd: iand
      // 2ce: bipush 1
      // 2cf: dup
      // 2d0: pop2
      // 2d1: bipush 3
      // 2d2: bipush 1
      // 2d3: ishr
      // 2d4: dup
      // 2d5: dup
      // 2d6: pop2
      // 2d7: aload 5
      // 2d9: ldc2_w -7987533723878435990
      // 2dc: lload 2
      // 2dd: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e2: ldc2_w -7990008158712418258
      // 2e5: lload 2
      // 2e6: pop2
      // 2e7: pop2
      // 2e8: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 2eb: ldc2_w -7987042110985447426
      // 2ee: lload 2
      // 2ef: pop2
      // 2f0: pop2
      // 2f1: checkcast net/minecraft/class_2338
      // 2f4: invokeinterface org/rusherhack/client/api/render/IRenderer3D.drawBox (Lnet/minecraft/class_2338;ZZI)V 5
      // 2f9: ldc2_w -7988608085591974468
      // 2fc: lload 2
      // 2fd: pop2
      // 2fe: pop2
      // 2ff: getfield net/minecraft/class_243.field_1352 D
      // 302: ldc2_w 0.1
      // 305: dsub
      // 306: aload 0
      // 307: ldc2_w -7989702291580675887
      // 30a: lload 2
      // 30b: pop2
      // 30c: pop2
      // 30d: getfield net/minecraft/class_243.field_1351 D
      // 310: ldc2_w 0.1
      // 313: dsub
      // 314: aload 0
      // 315: ldc2_w -7991644712957268900
      // 318: lload 2
      // 319: pop2
      // 31a: pop2
      // 31b: getfield net/minecraft/class_243.field_1350 D
      // 31e: ldc2_w 0.1
      // 321: dsub
      // 322: ldc2_w 0.2
      // 325: dup2
      // 326: dup2_x2
      // 327: bipush 1
      // 328: dup
      // 329: pop2
      // 32a: bipush 3
      // 32b: bipush 4
      // 32c: iand
      // 32d: bipush 3
      // 32e: bipush 5
      // 32f: iand
      // 330: dup_x1
      // 331: dup
      // 332: pop2
      // 333: aload 5
      // 335: ldc2_w -7987533723878435990
      // 338: lload 2
      // 339: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33e: ldc2_w -7990008158712418258
      // 341: lload 2
      // 342: pop2
      // 343: pop2
      // 344: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 347: ldc2_w -7993267519491899205
      // 34a: lload 2
      // 34b: pop2
      // 34c: pop2
      // 34d: invokeinterface org/rusherhack/client/api/render/IRenderer3D.drawBox (DDDDDDZZI)V 16
      // 352: aload 7
      // 354: ldc2_w -7985651409349917208
      // 357: lload 2
      // 358: pop2
      // 359: pop2
      // 35a: invokeinterface org/rusherhack/client/api/render/IRenderer3D.end ()V 1
      // 35f: return
   }

   @Subscribe
   private void Щ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_724FD1.a J
      // 003: ldc2_w 99578200633787
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 8490908353631876526
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Ș.Ō ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: ldc2_w 8493445933213349610
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: getstatic org/rusherhack/client/impl/ƭ.ʠ Lorg/rusherhack/client/impl/ƭ;
      // 020: ldc2_w 8497800584840464373
      // 023: lload 2
      // 024: invokedynamic Ø (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: iload 4
      // 02b: ifne 05d
      // 02e: ifne 094
      // 031: goto 03e
      // 034: ldc2_w 8493087810107348720
      // 037: lload 2
      // 038: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: athrow
      // 03e: ldc2_w 8492189416454469257
      // 041: lload 2
      // 042: invokedynamic I (JJ)Lorg/rusherhack/client/impl/Module_5F62B0; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: ldc2_w 8495829624428802230
      // 04a: lload 2
      // 04b: invokedynamic Ø (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: goto 05d
      // 053: ldc2_w 8493087810107348720
      // 056: lload 2
      // 057: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: athrow
      // 05d: iload 4
      // 05f: ifne 091
      // 062: ifne 094
      // 065: goto 072
      // 068: ldc2_w 8493087810107348720
      // 06b: lload 2
      // 06c: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: ldc2_w 8490327482156436653
      // 075: lload 2
      // 076: pop2
      // 077: pop2
      // 078: getstatic org/rusherhack/client/impl/Ș.č Lorg/rusherhack/client/impl/Ș;
      // 07b: ldc2_w 8485421718898180885
      // 07e: lload 2
      // 07f: invokedynamic Ø (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: goto 091
      // 087: ldc2_w 8493087810107348720
      // 08a: lload 2
      // 08b: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: athrow
      // 091: ifeq 095
      // 094: return
      // 095: aload 1
      // 096: ldc2_w 8489975397840013252
      // 099: lload 2
      // 09a: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: ifnonnull 17e
      // 0a2: ldc2_w 8484819945168256455
      // 0a5: lload 2
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ab: ldc2_w 8492432393030709215
      // 0ae: lload 2
      // 0af: pop2
      // 0b0: pop2
      // 0b1: getfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 0b4: dup
      // 0b5: astore 5
      // 0b7: iload 4
      // 0b9: ifne 0de
      // 0bc: instanceof net/minecraft/class_3965
      // 0bf: ifeq 12d
      // 0c2: goto 0cf
      // 0c5: ldc2_w 8493087810107348720
      // 0c8: lload 2
      // 0c9: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: athrow
      // 0cf: aload 5
      // 0d1: goto 0de
      // 0d4: ldc2_w 8493087810107348720
      // 0d7: lload 2
      // 0d8: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: checkcast net/minecraft/class_3965
      // 0e1: dup
      // 0e2: astore 0
      // 0e3: iload 4
      // 0e5: ifne 118
      // 0e8: ldc2_w 8495623830767432714
      // 0eb: lload 2
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: invokevirtual net/minecraft/class_3965.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 0f1: ldc2_w 8493186887297367649
      // 0f4: lload 2
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: getstatic net/minecraft/class_239$class_240.field_1333 Lnet/minecraft/class_239$class_240;
      // 0fa: if_acmpeq 12d
      // 0fd: goto 10a
      // 100: ldc2_w 8493087810107348720
      // 103: lload 2
      // 104: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: athrow
      // 10a: aload 0
      // 10b: goto 118
      // 10e: ldc2_w 8493087810107348720
      // 111: lload 2
      // 112: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: ldc2_w 8489619807386463971
      // 11b: lload 2
      // 11c: pop2
      // 11d: pop2
      // 11e: invokevirtual net/minecraft/class_3965.method_17780 ()Lnet/minecraft/class_2350;
      // 121: ldc2_w 8491905195678725468
      // 124: lload 2
      // 125: pop2
      // 126: pop2
      // 127: getstatic net/minecraft/class_2350.field_11033 Lnet/minecraft/class_2350;
      // 12a: if_acmpne 17e
      // 12d: ldc2_w 8490825336838120407
      // 130: lload 2
      // 131: pop2
      // 132: pop2
      // 133: invokestatic org/rusherhack/client/api/RusherHackAPI.getNotificationManager ()Lorg/rusherhack/client/api/system/INotificationManager;
      // 136: ldc2_w 8496735446313054053
      // 139: lload 2
      // 13a: pop2
      // 13b: pop2
      // 13c: getstatic org/rusherhack/core/notification/NotificationType.ERROR Lorg/rusherhack/core/notification/NotificationType;
      // 13f: sipush 28101
      // 142: ldc2_w 919452717163422790
      // 145: lload 2
      // 146: lxor
      // 147: pop2
      // 148: pop
      // 149: ldc_w "You are not looking at the top of a block"
      // 14c: ldc2_w 8485890537918072019
      // 14f: lload 2
      // 150: pop2
      // 151: pop2
      // 152: checkcast java/lang/String
      // 155: invokestatic org/rusherhack/client/api/utils/objects/Scrollbar.$ (Ljava/lang/String;)Ljava/lang/String;
      // 158: ldc2_w 8492146575424341920
      // 15b: lload 2
      // 15c: pop2
      // 15d: pop2
      // 15e: checkcast java/lang/String
      // 161: checkcast org/rusherhack/core/notification/NotificationType
      // 164: invokeinterface org/rusherhack/client/api/system/INotificationManager.send (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;)V 3
      // 169: aload 1
      // 16a: ldc2_w 8496487958400527337
      // 16d: lload 2
      // 16e: pop2
      // 16f: pop2
      // 170: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.toggle ()V
      // 173: return
      // 174: ldc2_w 8493087810107348720
      // 177: lload 2
      // 178: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: athrow
      // 17e: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_724FD1.lambda$onUpdate$0 (Lnet/minecraft/class_1799;)Z, (Lnet/minecraft/class_1799;)Z ]
      // 183: bipush 1
      // 184: dup
      // 185: pop2
      // 186: bipush 4
      // 187: bipush 5
      // 188: ixor
      // 189: dup
      // 18a: dup_x1
      // 18b: dup
      // 18c: pop2
      // 18d: ldc2_w 8491648679227732736
      // 190: lload 2
      // 191: pop2
      // 192: pop2
      // 193: checkcast java/util/function/Predicate
      // 196: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getItemCount (Ljava/util/function/Predicate;ZZ)I
      // 199: istore 0
      // 19a: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_724FD1.lambda$onUpdate$1 (Lnet/minecraft/class_1799;)Z, (Lnet/minecraft/class_1799;)Z ]
      // 19f: bipush 1
      // 1a0: dup
      // 1a1: pop2
      // 1a2: bipush 5
      // 1a3: bipush 2
      // 1a4: ishr
      // 1a5: dup
      // 1a6: dup_x1
      // 1a7: dup
      // 1a8: pop2
      // 1a9: ldc2_w 8491648679227732736
      // 1ac: lload 2
      // 1ad: pop2
      // 1ae: pop2
      // 1af: checkcast java/util/function/Predicate
      // 1b2: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getItemCount (Ljava/util/function/Predicate;ZZ)I
      // 1b5: istore 5
      // 1b7: iload 4
      // 1b9: ifne 23a
      // 1bc: iload 0
      // 1bd: bipush 3
      // 1be: bipush 1
      // 1bf: dup
      // 1c0: pop2
      // 1c1: if_icmplt 1e7
      // 1c4: goto 1d1
      // 1c7: ldc2_w 8493087810107348720
      // 1ca: lload 2
      // 1cb: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: athrow
      // 1d1: iload 5
      // 1d3: bipush 4
      // 1d4: bipush 1
      // 1d5: dup
      // 1d6: pop2
      // 1d7: if_icmpge 23b
      // 1da: goto 1e7
      // 1dd: ldc2_w 8493087810107348720
      // 1e0: lload 2
      // 1e1: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: athrow
      // 1e7: ldc2_w 8490825336838120407
      // 1ea: lload 2
      // 1eb: pop2
      // 1ec: pop2
      // 1ed: invokestatic org/rusherhack/client/api/RusherHackAPI.getNotificationManager ()Lorg/rusherhack/client/api/system/INotificationManager;
      // 1f0: ldc2_w 8496735446313054053
      // 1f3: lload 2
      // 1f4: pop2
      // 1f5: pop2
      // 1f6: getstatic org/rusherhack/core/notification/NotificationType.ERROR Lorg/rusherhack/core/notification/NotificationType;
      // 1f9: sipush 27700
      // 1fc: ldc2_w 2823668538121594289
      // 1ff: lload 2
      // 200: lxor
      // 201: pop2
      // 202: pop
      // 203: ldc_w "You do not have enough wither skulls or soul sand in your hotbar"
      // 206: ldc2_w 8497063207410593643
      // 209: lload 2
      // 20a: pop2
      // 20b: pop2
      // 20c: checkcast java/lang/String
      // 20f: invokestatic org/rusherhack/client/api/ui/window/context/ContextAction.$ (Ljava/lang/String;)Ljava/lang/String;
      // 212: ldc2_w 8492146575424341920
      // 215: lload 2
      // 216: pop2
      // 217: pop2
      // 218: checkcast java/lang/String
      // 21b: checkcast org/rusherhack/core/notification/NotificationType
      // 21e: invokeinterface org/rusherhack/client/api/system/INotificationManager.send (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;)V 3
      // 223: aload 1
      // 224: ldc2_w 8496487958400527337
      // 227: lload 2
      // 228: pop2
      // 229: pop2
      // 22a: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.toggle ()V
      // 22d: goto 23a
      // 230: ldc2_w 8493087810107348720
      // 233: lload 2
      // 234: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: athrow
      // 23a: return
      // 23b: aload 1
      // 23c: iload 4
      // 23e: ifne 385
      // 241: ldc2_w 8489975397840013252
      // 244: lload 2
      // 245: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24a: ifnonnull 384
      // 24d: goto 25a
      // 250: ldc2_w 8493087810107348720
      // 253: lload 2
      // 254: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 259: athrow
      // 25a: ldc2_w 8484819945168256455
      // 25d: lload 2
      // 25e: pop2
      // 25f: pop2
      // 260: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 263: ldc2_w 8492432393030709215
      // 266: lload 2
      // 267: pop2
      // 268: pop2
      // 269: getfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 26c: iload 4
      // 26e: ifne 2ad
      // 271: goto 27e
      // 274: ldc2_w 8493087810107348720
      // 277: lload 2
      // 278: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27d: athrow
      // 27e: ifnull 2fa
      // 281: goto 28e
      // 284: ldc2_w 8493087810107348720
      // 287: lload 2
      // 288: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28d: athrow
      // 28e: ldc2_w 8484819945168256455
      // 291: lload 2
      // 292: pop2
      // 293: pop2
      // 294: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 297: ldc2_w 8492432393030709215
      // 29a: lload 2
      // 29b: pop2
      // 29c: pop2
      // 29d: getfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 2a0: goto 2ad
      // 2a3: ldc2_w 8493087810107348720
      // 2a6: lload 2
      // 2a7: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ac: athrow
      // 2ad: dup
      // 2ae: astore 5
      // 2b0: iload 4
      // 2b2: ifne 2d7
      // 2b5: instanceof net/minecraft/class_3965
      // 2b8: ifeq 2fa
      // 2bb: goto 2c8
      // 2be: ldc2_w 8493087810107348720
      // 2c1: lload 2
      // 2c2: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c7: athrow
      // 2c8: aload 5
      // 2ca: goto 2d7
      // 2cd: ldc2_w 8493087810107348720
      // 2d0: lload 2
      // 2d1: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d6: athrow
      // 2d7: checkcast net/minecraft/class_3965
      // 2da: dup
      // 2db: astore 0
      // 2dc: ldc2_w 8495623830767432714
      // 2df: lload 2
      // 2e0: pop2
      // 2e1: pop2
      // 2e2: invokevirtual net/minecraft/class_3965.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 2e5: ldc2_w 8491885277617880770
      // 2e8: lload 2
      // 2e9: pop2
      // 2ea: pop2
      // 2eb: getstatic net/minecraft/class_239$class_240.field_1332 Lnet/minecraft/class_239$class_240;
      // 2ee: ldc2_w 8496096744344377558
      // 2f1: lload 2
      // 2f2: pop2
      // 2f3: pop2
      // 2f4: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 2f7: ifne 34b
      // 2fa: ldc2_w 8490825336838120407
      // 2fd: lload 2
      // 2fe: pop2
      // 2ff: pop2
      // 300: invokestatic org/rusherhack/client/api/RusherHackAPI.getNotificationManager ()Lorg/rusherhack/client/api/system/INotificationManager;
      // 303: ldc2_w 8496735446313054053
      // 306: lload 2
      // 307: pop2
      // 308: pop2
      // 309: getstatic org/rusherhack/core/notification/NotificationType.ERROR Lorg/rusherhack/core/notification/NotificationType;
      // 30c: sipush 30658
      // 30f: ldc2_w 6290407921833197133
      // 312: lload 2
      // 313: lxor
      // 314: pop2
      // 315: pop
      // 316: ldc_w "Please look at a block to place on"
      // 319: ldc2_w 8485890537918072019
      // 31c: lload 2
      // 31d: pop2
      // 31e: pop2
      // 31f: checkcast java/lang/String
      // 322: invokestatic org/rusherhack/client/api/utils/objects/Scrollbar.$ (Ljava/lang/String;)Ljava/lang/String;
      // 325: ldc2_w 8492146575424341920
      // 328: lload 2
      // 329: pop2
      // 32a: pop2
      // 32b: checkcast java/lang/String
      // 32e: checkcast org/rusherhack/core/notification/NotificationType
      // 331: invokeinterface org/rusherhack/client/api/system/INotificationManager.send (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;)V 3
      // 336: aload 1
      // 337: ldc2_w 8496487958400527337
      // 33a: lload 2
      // 33b: pop2
      // 33c: pop2
      // 33d: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.toggle ()V
      // 340: return
      // 341: ldc2_w 8493087810107348720
      // 344: lload 2
      // 345: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34a: athrow
      // 34b: aload 1
      // 34c: dup
      // 34d: aload 0
      // 34e: ldc2_w 8484874357778590993
      // 351: lload 2
      // 352: pop2
      // 353: pop2
      // 354: invokevirtual net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 357: ldc2_w 8489975397840013252
      // 35a: lload 2
      // 35b: invokedynamic ç (Ljava/lang/Object;Lnet/minecraft/class_2338;JJ)V bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 360: ldc2_w 8484819945168256455
      // 363: lload 2
      // 364: pop2
      // 365: pop2
      // 366: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 369: ldc2_w 8492758014234772634
      // 36c: lload 2
      // 36d: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 372: ldc2_w 8495810059238856857
      // 375: lload 2
      // 376: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_2350; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37b: ldc2_w 8491989255066285450
      // 37e: lload 2
      // 37f: invokedynamic ç (Ljava/lang/Object;Lnet/minecraft/class_2350;JJ)V bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 384: aload 1
      // 385: dup
      // 386: dup_x1
      // 387: ldc2_w 8489975397840013252
      // 38a: lload 2
      // 38b: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 390: swap
      // 391: ldc2_w 8491989255066285450
      // 394: lload 2
      // 395: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_2350; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39a: ldc2_w 8490416294503815079
      // 39d: lload 2
      // 39e: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Pair; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a3: dup
      // 3a4: astore 0
      // 3a5: iload 4
      // 3a7: ifne 3c5
      // 3aa: ifnonnull 3bb
      // 3ad: goto 3ba
      // 3b0: ldc2_w 8493087810107348720
      // 3b3: lload 2
      // 3b4: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b9: athrow
      // 3ba: return
      // 3bb: aload 0
      // 3bc: ldc2_w 8490015623376954252
      // 3bf: lload 2
      // 3c0: pop2
      // 3c1: pop2
      // 3c2: invokevirtual org/rusherhack/core/utils/Pair.getA ()Ljava/lang/Object;
      // 3c5: checkcast net/minecraft/class_3965
      // 3c8: astore 5
      // 3ca: aload 1
      // 3cb: ldc2_w 8492709045546120866
      // 3ce: lload 2
      // 3cf: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d4: ldc2_w 8490528812580120644
      // 3d7: lload 2
      // 3d8: pop2
      // 3d9: pop2
      // 3da: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3dd: checkcast java/lang/Boolean
      // 3e0: ldc2_w 8494957616305146586
      // 3e3: lload 2
      // 3e4: pop2
      // 3e5: pop2
      // 3e6: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 3e9: iload 4
      // 3eb: ifne 4d9
      // 3ee: ifeq 4a6
      // 3f1: goto 3fe
      // 3f4: ldc2_w 8493087810107348720
      // 3f7: lload 2
      // 3f8: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fd: athrow
      // 3fe: ldc2_w 8497493170193536753
      // 401: lload 2
      // 402: pop2
      // 403: pop2
      // 404: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // 407: aload 5
      // 409: aload 1
      // 40a: ldc2_w 8490359668343309881
      // 40d: lload 2
      // 40e: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 413: ldc2_w 8490528812580120644
      // 416: lload 2
      // 417: pop2
      // 418: pop2
      // 419: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 41c: checkcast java/lang/Float
      // 41f: ldc2_w 8493639343497297938
      // 422: lload 2
      // 423: pop2
      // 424: pop2
      // 425: invokevirtual java/lang/Float.floatValue ()F
      // 428: ldc2_w 8484997298484679857
      // 42b: lload 2
      // 42c: pop2
      // 42d: pop2
      // 42e: checkcast net/minecraft/class_3965
      // 431: invokeinterface org/rusherhack/client/api/system/IRotationManager.updateRotation (Lnet/minecraft/class_3965;F)V 3
      // 436: ldc2_w 8490625946483043854
      // 439: lload 2
      // 43a: invokedynamic I (JJ)Lorg/rusherhack/client/impl/Module_E4D625; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43f: ldc2_w 8491044876005837683
      // 442: lload 2
      // 443: pop2
      // 444: pop2
      // 445: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 448: iload 4
      // 44a: ifne 4d9
      // 44d: goto 45a
      // 450: ldc2_w 8493087810107348720
      // 453: lload 2
      // 454: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 459: athrow
      // 45a: ifne 4a6
      // 45d: goto 46a
      // 460: ldc2_w 8493087810107348720
      // 463: lload 2
      // 464: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 469: athrow
      // 46a: ldc2_w 8497493170193536753
      // 46d: lload 2
      // 46e: pop2
      // 46f: pop2
      // 470: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // 473: aload 5
      // 475: ldc2_w 8493520889741567370
      // 478: lload 2
      // 479: pop2
      // 47a: pop2
      // 47b: checkcast net/minecraft/class_3965
      // 47e: invokeinterface org/rusherhack/client/api/system/IRotationManager.isLookingAt (Lnet/minecraft/class_3965;)Z 2
      // 483: iload 4
      // 485: ifne 4d9
      // 488: goto 495
      // 48b: ldc2_w 8493087810107348720
      // 48e: lload 2
      // 48f: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 494: athrow
      // 495: ifne 4a6
      // 498: goto 4a5
      // 49b: ldc2_w 8493087810107348720
      // 49e: lload 2
      // 49f: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a4: athrow
      // 4a5: return
      // 4a6: aload 1
      // 4a7: dup
      // 4a8: ldc2_w 8495449908176354966
      // 4ab: lload 2
      // 4ac: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b1: swap
      // 4b2: ldc2_w 8498199248397221485
      // 4b5: lload 2
      // 4b6: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bb: ldc2_w 8490528812580120644
      // 4be: lload 2
      // 4bf: pop2
      // 4c0: pop2
      // 4c1: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4c4: checkcast java/lang/Integer
      // 4c7: ldc2_w 8493007607860048506
      // 4ca: lload 2
      // 4cb: pop2
      // 4cc: pop2
      // 4cd: invokevirtual java/lang/Integer.intValue ()I
      // 4d0: ldc2_w 8496860253970603764
      // 4d3: lload 2
      // 4d4: pop2
      // 4d5: pop2
      // 4d6: invokevirtual org/rusherhack/core/utils/Timer.ticksPassed (I)Z
      // 4d9: iload 4
      // 4db: ifne 4f8
      // 4de: ifne 4ef
      // 4e1: goto 4ee
      // 4e4: ldc2_w 8493087810107348720
      // 4e7: lload 2
      // 4e8: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ed: athrow
      // 4ee: return
      // 4ef: ldc2_w 8489668571187605040
      // 4f2: lload 2
      // 4f3: pop2
      // 4f4: pop2
      // 4f5: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 4f8: istore 7
      // 4fa: aload 0
      // 4fb: invokedynamic test (Lorg/rusherhack/core/utils/Pair;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_724FD1.lambda$onUpdate$2 (Lorg/rusherhack/core/utils/Pair;Lnet/minecraft/class_1799;)Z, (Lnet/minecraft/class_1799;)Z ]
      // 500: bipush 1
      // 501: dup
      // 502: pop2
      // 503: bipush 3
      // 504: bipush 5
      // 505: iand
      // 506: dup
      // 507: dup_x1
      // 508: dup
      // 509: pop2
      // 50a: ldc2_w 8497895573946083424
      // 50d: lload 2
      // 50e: pop2
      // 50f: pop2
      // 510: checkcast java/util/function/Predicate
      // 513: invokestatic org/rusherhack/client/api/utils/InventoryUtils.findItem (Ljava/util/function/Predicate;ZZ)I
      // 516: dup
      // 517: istore 0
      // 518: sipush 5772
      // 51b: ldc2_w 1695558104068738274
      // 51e: lload 2
      // 51f: lxor
      // 520: invokedynamic b (IJ)I bsm=org/rusherhack/client/impl/Module_724FD1.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 525: bipush 1
      // 526: dup
      // 527: pop2
      // 528: iload 4
      // 52a: ifne 562
      // 52d: if_icmpge 53e
      // 530: goto 53d
      // 533: ldc2_w 8493087810107348720
      // 536: lload 2
      // 537: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53c: athrow
      // 53d: return
      // 53e: aload 1
      // 53f: ldc2_w 8495449908176354966
      // 542: lload 2
      // 543: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 548: ldc2_w 8490094497426391843
      // 54b: lload 2
      // 54c: pop2
      // 54d: pop2
      // 54e: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 551: iload 0
      // 552: sipush 32224
      // 555: ldc2_w 3666849460235085708
      // 558: lload 2
      // 559: lxor
      // 55a: invokedynamic b (IJ)I bsm=org/rusherhack/client/impl/Module_724FD1.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55f: bipush 1
      // 560: dup
      // 561: pop2
      // 562: if_icmpge 57b
      // 565: ldc2_w 8496386242657993073
      // 568: lload 2
      // 569: pop2
      // 56a: pop2
      // 56b: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 56e: goto 584
      // 571: ldc2_w 8493087810107348720
      // 574: lload 2
      // 575: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57a: athrow
      // 57b: ldc2_w 8491755464576020269
      // 57e: lload 2
      // 57f: pop2
      // 580: pop2
      // 581: getstatic net/minecraft/class_1268.field_5810 Lnet/minecraft/class_1268;
      // 584: astore 6
      // 586: aload 6
      // 588: ldc2_w 8496386242657993073
      // 58b: lload 2
      // 58c: pop2
      // 58d: pop2
      // 58e: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 591: iload 4
      // 593: ifne 5ff
      // 596: if_acmpne 5ce
      // 599: goto 5a6
      // 59c: ldc2_w 8493087810107348720
      // 59f: lload 2
      // 5a0: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a5: athrow
      // 5a6: iload 0
      // 5a7: sipush 3124
      // 5aa: ldc2_w 5743377005936236127
      // 5ad: lload 2
      // 5ae: lxor
      // 5af: invokedynamic b (IJ)I bsm=org/rusherhack/client/impl/Module_724FD1.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b4: bipush 1
      // 5b5: dup
      // 5b6: pop2
      // 5b7: isub
      // 5b8: ldc2_w 8495045437453144060
      // 5bb: lload 2
      // 5bc: pop2
      // 5bd: pop2
      // 5be: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 5c1: goto 5ce
      // 5c4: ldc2_w 8493087810107348720
      // 5c7: lload 2
      // 5c8: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5cd: athrow
      // 5ce: aload 5
      // 5d0: aload 6
      // 5d2: bipush 3
      // 5d3: bipush 1
      // 5d4: ishr
      // 5d5: dup
      // 5d6: dup
      // 5d7: pop2
      // 5d8: ldc2_w 8496270044240894114
      // 5db: lload 2
      // 5dc: invokedynamic ò (Ljava/lang/Object;Ljava/lang/Object;ZJJ)Z bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e1: pop
      // 5e2: aload 6
      // 5e4: iload 4
      // 5e6: ifne 622
      // 5e9: ldc2_w 8496386242657993073
      // 5ec: lload 2
      // 5ed: pop2
      // 5ee: pop2
      // 5ef: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 5f2: goto 5ff
      // 5f5: ldc2_w 8493087810107348720
      // 5f8: lload 2
      // 5f9: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fe: athrow
      // 5ff: if_acmpne 64e
      // 602: aload 1
      // 603: ldc2_w 8496623281546080860
      // 606: lload 2
      // 607: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60c: ldc2_w 8490528812580120644
      // 60f: lload 2
      // 610: pop2
      // 611: pop2
      // 612: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 615: goto 622
      // 618: ldc2_w 8493087810107348720
      // 61b: lload 2
      // 61c: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 621: athrow
      // 622: checkcast java/lang/Boolean
      // 625: ldc2_w 8494957616305146586
      // 628: lload 2
      // 629: pop2
      // 62a: pop2
      // 62b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 62e: iload 4
      // 630: ifne 645
      // 633: ifeq 64e
      // 636: goto 643
      // 639: ldc2_w 8493087810107348720
      // 63c: lload 2
      // 63d: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 642: athrow
      // 643: iload 7
      // 645: ldc2_w 8495045437453144060
      // 648: lload 2
      // 649: pop2
      // 64a: pop2
      // 64b: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 64e: return
   }

   @Subscribe
   private void շ(EventEntity$Add var1) {
      long var2 = a ^ 93606506033351L;
      EventEntity$Add var5 = var1;
      Module_724FD1 var6 = this;

      try {
         long var7 = -5430243831899240193L;
         if (var5.getEntity() instanceof class_1528) {
            var7 = -5434268623754220907L;
            var6.toggle();
         }
      } catch (class_151 var4) {
         long var10001 = -5430903614733625460L;
         throw a(var4);
      }
   }

   static {
      long var20 = a ^ 111271331958423L;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var20 << var12 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[13];
      int var16 = 0;
      String var15 = "{Â\u0014JóÛ\u009edÆ\u0019#:C\u0097#W\u0014k\u0097eÝ~ßX¹ý>§\u0087«\u008aªsóB\u0002¼ªúâîÇ´ý\u008aY2ß?èà\u009d\u0010'Ú5\u000bD\u0097°]s\u0006\u009ag)°(ìÑoJz¿\u001e\u0094¢ÂZäÔÒ\u008c\u0017\u0091!Ts\u0085Lv\u00841¹ØÚ4M\u0015ýírRD#\u0082ÄiH\u008eÅz\u0010VJ?i \n\u009bíï4\u000b\u00946cð) Ã\u0084OS\u0011%m[W\u00adý[þ;C9¶}V\u0081\u0006ó\u0015»D} ¤xÞx)\u0010ô®£\u0081Ì]\u0081íAÌD¼¼MîÙ `çê\u0002n\u0011]¦f|Ð¿4.\u007f\u009c¡\u001a\u0086%né\u0017\u008fD§w\u0097#ójQ \u009e{+ì3\u0092E\u0006Ðì\u0003KåÕ&®7ûw#\u009e\u0006òá\u0000<\u0097\u008b\u0019\u0085Ö!H\u008bX¬Ë\u0092+\u001bã\u0089³Û\u0088 ×r\u009c±`ó\u0094lÊ\u0012Á<Ñ²\u009e½w'Üè\u0091Ã®c¼X¶@º+\u008fÕ¾Çü~À7MwÄ-\\ü7é\u009a$ã;Þ<\u00046jç,\bÃ0#Y^\u0010Ý&Ï'ÃÅ©ÖÍCãmÄS¹\u0080V\u0097Âm)a\u0007s¡\u0000^iR&I+\u0083:}ð¼d¦,\u0011U\u008c\u0016\u0010m4ç\u008d<RwYØ~\u0000\u0014÷¬~\u0017\u0010ærÕÂ§\u0085¼Ûæ;>©\u00932jd@§õòòÊ\u0087Q\rYÐ½\u000e\u0001¸o÷¹U7\u0019.r\u009d<cõqËï?¬\u0091ÞßÀ\u00ad,\u0095\u001cD \u0015yâ\u0018\u000b\\µ½Ó?`®»\u0005Q©¶\u0093ÆÝÃ!d";
      int var17 = "{Â\u0014JóÛ\u009edÆ\u0019#:C\u0097#W\u0014k\u0097eÝ~ßX¹ý>§\u0087«\u008aªsóB\u0002¼ªúâîÇ´ý\u008aY2ß?èà\u009d\u0010'Ú5\u000bD\u0097°]s\u0006\u009ag)°(ìÑoJz¿\u001e\u0094¢ÂZäÔÒ\u008c\u0017\u0091!Ts\u0085Lv\u00841¹ØÚ4M\u0015ýírRD#\u0082ÄiH\u008eÅz\u0010VJ?i \n\u009bíï4\u000b\u00946cð) Ã\u0084OS\u0011%m[W\u00adý[þ;C9¶}V\u0081\u0006ó\u0015»D} ¤xÞx)\u0010ô®£\u0081Ì]\u0081íAÌD¼¼MîÙ `çê\u0002n\u0011]¦f|Ð¿4.\u007f\u009c¡\u001a\u0086%né\u0017\u008fD§w\u0097#ójQ \u009e{+ì3\u0092E\u0006Ðì\u0003KåÕ&®7ûw#\u009e\u0006òá\u0000<\u0097\u008b\u0019\u0085Ö!H\u008bX¬Ë\u0092+\u001bã\u0089³Û\u0088 ×r\u009c±`ó\u0094lÊ\u0012Á<Ñ²\u009e½w'Üè\u0091Ã®c¼X¶@º+\u008fÕ¾Çü~À7MwÄ-\\ü7é\u009a$ã;Þ<\u00046jç,\bÃ0#Y^\u0010Ý&Ï'ÃÅ©ÖÍCãmÄS¹\u0080V\u0097Âm)a\u0007s¡\u0000^iR&I+\u0083:}ð¼d¦,\u0011U\u008c\u0016\u0010m4ç\u008d<RwYØ~\u0000\u0014÷¬~\u0017\u0010ærÕÂ§\u0085¼Ûæ;>©\u00932jd@§õòòÊ\u0087Q\rYÐ½\u000e\u0001¸o÷¹U7\u0019.r\u009d<cõqËï?¬\u0091ÞßÀ\u00ad,\u0095\u001cD \u0015yâ\u0018\u000b\\µ½Ó?`®»\u0005Q©¶\u0093ÆÝÃ!d"
         .length();
      char var14 = 'p';
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var15.substring(++var24, var24 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var25.getBytes("ISO-8859-1"));
            String var40 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var40;
                  if ((var24 += var14) >= var17) {
                     b = var18;
                     c = new String[13];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[7];
                     int var3 = 0;
                     String var4 = "3 ®_-×Æ\u0094ô¡\u008eTéøh\u0002\u000bó\u0003\u00adÑ&\u0004H&%\u0082ûíQBé@\u008eöcøQ¶î";
                     int var5 = "3 ®_-×Æ\u0094ô¡\u008eTéøh\u0002\u000bó\u0003\u00adÑ&\u0004H&%\u0082ûíQBé@\u008eöcøQ¶î".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var44 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var59 = -1;

                        while (true) {
                           long var8 = var44;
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
                           long var66 = ((long)var10[0] & 255L) << 56
                              | ((long)var10[1] & 255L) << 48
                              | ((long)var10[2] & 255L) << 40
                              | ((long)var10[3] & 255L) << 32
                              | ((long)var10[4] & 255L) << 24
                              | ((long)var10[5] & 255L) << 16
                              | ((long)var10[6] & 255L) << 8
                              | (long)var10[7] & 255L;
                           switch (var59) {
                              case 0:
                                 var28[var10001] = var66;
                                 if (var2 >= var5) {
                                    f = var6;
                                    g = new Integer[7];
                                    boolean var46 = true;
                                    class_2338[] var29 = new class_2338[4];
                                    boolean var47 = true;
                                    boolean var61 = true;
                                    int var10005 = 5 >> 3;
                                    int var10007 = 1;
                                    var10007 = (boolean)1;
                                    var29[var10005] = new class_2338(var10005, 3 & 5, 3 & 4);
                                    int var48 = 3 >> 1;
                                    int var67 = 3 >> 1;
                                    var10007 = (boolean)1;
                                    boolean var10008 = true;
                                    var10007 = 3 >> 2;
                                    boolean var10009 = true;
                                    var29[var48] = new class_2338(-1, 2, var10007);
                                    boolean var62 = true;
                                    int var76 = 1;
                                    int var86 = 1;
                                    var86 = 3 >> 2;
                                    var10009 = true;
                                    var29[2] = new class_2338(var86, 2, var86);
                                    boolean var68 = true;
                                    boolean var10006 = true;
                                    int var88 = 1;
                                    var29[3] = new class_2338(2 ^ 3, 2, 3 >> 2);
                                    ԙ = var29;
                                    boolean var49 = true;
                                    class_2338[] var30 = new class_2338[3];
                                    boolean var50 = true;
                                    int var51 = 3 >> 2;
                                    boolean var69 = true;
                                    var88 = (boolean)1;
                                    var10008 = true;
                                    var88 = 3 & 4;
                                    var10009 = true;
                                    var30[var51] = new class_2338(-1, 3, var88);
                                    boolean var63 = true;
                                    var76 = 5 >> 2;
                                    int var91 = 1;
                                    var91 = 3 >> 2;
                                    var10009 = true;
                                    var30[var76] = new class_2338(var91, 3, var91);
                                    boolean var70 = true;
                                    var10006 = true;
                                    int var93 = 1;
                                    var30[2] = new class_2338(2 ^ 3, 3, 5 >> 3);
                                    ϔ = var30;
                                    boolean var52 = true;
                                    class_2338[] var31 = new class_2338[4];
                                    boolean var53 = true;
                                    int var54 = 3 ^ 3;
                                    boolean var71 = true;
                                    var76 = d<"b">(1926, 2957560245484446403L ^ var20);
                                    var93 = (boolean)1;
                                    var10008 = true;
                                    var93 = 3 >> 2;
                                    var10009 = true;
                                    var31[var54] = new class_2338(var76, 2, var93);
                                    int var55 = 3 >> 1;
                                    int var72 = 3 >> 1;
                                    int var96 = 1;
                                    var96 = (boolean)1;
                                    var31[var55] = new class_2338(-1, 5 >> 2, 2 & 5);
                                    boolean var73 = true;
                                    var96 = (boolean)1;
                                    var10008 = true;
                                    var96 = 3 >> 2;
                                    var10009 = true;
                                    var31[2] = new class_2338(-1, 2, var96);
                                    boolean var74 = true;
                                    int var100 = 1;
                                    var10008 = true;
                                    var100 = 3 & 4;
                                    var10009 = true;
                                    var31[3] = new class_2338(-1, 3, var100);
                                    Ҽ = var31;
                                    boolean var56 = true;
                                    class_2338[] var32 = new class_2338[3];
                                    boolean var57 = true;
                                    boolean var64 = true;
                                    var76 = 2 & 5;
                                    int var102 = 1;
                                    var102 = (boolean)1;
                                    var32[var76] = new class_2338(var76, 2 ^ 3, 3 >> 2);
                                    boolean var65 = true;
                                    var76 = 4 ^ 5;
                                    var102 = (boolean)1;
                                    var102 = 3 ^ 3;
                                    var10009 = true;
                                    var32[var76] = new class_2338(var102, 2, var102);
                                    boolean var75 = true;
                                    var10006 = true;
                                    int var106 = 1;
                                    var106 = 3 & 4;
                                    var10009 = true;
                                    var32[2] = new class_2338(var106, 3, var106);
                                    Ʌ = var32;
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var66;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "ÿá\u009eq\u0084\u008eÒVø¤çHbü-\u0092";
                                 var5 = "ÿá\u009eq\u0084\u008eÒVø¤çHbü-\u0092".length();
                                 var2 = 0;
                           }

                           byte var38 = var2;
                           var2 += 8;
                           var7 = var4.substring(var38, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var44 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var59 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var24);
                  break;
               default:
                  var18[var16++] = var40;
                  if ((var24 += var14) < var17) {
                     var14 = var15.charAt(var24);
                     continue label54;
                  }

                  var15 = "ö\fÀ#dÞ\u001c\u00936\u0013\u009b½\\õ\u0091Í\u0010TF|k+ø\u0099s\u0087u\u0015s9\u008e\u001b8";
                  var17 = "ö\fÀ#dÞ\u001c\u00936\u0013\u009b½\\õ\u0091Í\u0010TF|k+ø\u0099s\u0087u\u0015s9\u008e\u001b8".length();
                  var14 = 16;
                  var24 = -1;
            }

            var25 = var15.substring(++var24, var24 + var14);
            var10001 = 0;
         }
      }
   }

   @Override
   public void onEnable() {
      long var1 = a ^ 67418568197938L;
      long var10004 = -4369876586245721779L;
      this.C = null;
      long var10002 = -4372717070725332221L;
      this.ǒ = null;
   }

   private class_2338[] Ϋ(class_2338[] param1, class_2350 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_724FD1.a J
      // 03: ldc2_w 41483373391509
      // 06: lxor
      // 07: lstore 3
      // 08: aload 0
      // 09: astore 6
      // 0b: ldc2_w -1518574719815457150
      // 0e: lload 3
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/client/impl/Module_9EA2A6.ς ()I
      // 14: aload 1
      // 15: arraylength
      // 16: anewarray 432
      // 19: bipush 1
      // 1a: dup
      // 1b: pop2
      // 1c: astore 7
      // 1e: istore 5
      // 20: bipush 3
      // 21: bipush 4
      // 22: iand
      // 23: bipush 1
      // 24: dup
      // 25: pop2
      // 26: dup
      // 27: istore 0
      // 28: aload 1
      // 29: arraylength
      // 2a: if_icmpge db
      // 2d: aload 1
      // 2e: iload 0
      // 2f: aaload
      // 30: astore 8
      // 32: aload 7
      // 34: iload 5
      // 36: ifeq dd
      // 39: iload 0
      // 3a: aload 8
      // 3c: ldc2_w -1514973615630530181
      // 3f: lload 3
      // 40: pop2
      // 41: pop2
      // 42: getstatic org/rusherhack/client/impl/C_5A1F83.ɀ [I
      // 45: aload 2
      // 46: ldc2_w -1513329592403736550
      // 49: lload 3
      // 4a: pop2
      // 4b: pop2
      // 4c: invokevirtual java/lang/Enum.ordinal ()I
      // 4f: iaload
      // 50: tableswitch 110 1 3 41 86 98
      // 6c: ldc2_w -1516589961189750306
      // 6f: lload 3
      // 70: pop2
      // 71: pop2
      // 72: checkcast net/minecraft/class_151
      // 75: invokestatic org/rusherhack/client/impl/Module_724FD1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 78: athrow
      // 79: ldc2_w -1517639994254560125
      // 7c: lload 3
      // 7d: pop2
      // 7e: pop2
      // 7f: getstatic net/minecraft/class_2470.field_11464 Lnet/minecraft/class_2470;
      // 82: goto 92
      // 85: ldc2_w -1516589961189750306
      // 88: lload 3
      // 89: pop2
      // 8a: pop2
      // 8b: checkcast net/minecraft/class_151
      // 8e: invokestatic org/rusherhack/client/impl/Module_724FD1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 91: athrow
      // 92: bipush 0
      // 93: ifne 92
      // 96: goto c7
      // 99: ldc2_w -1516589961189750306
      // 9c: lload 3
      // 9d: pop2
      // 9e: pop2
      // 9f: checkcast net/minecraft/class_151
      // a2: invokestatic org/rusherhack/client/impl/Module_724FD1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a5: athrow
      // a6: ldc2_w -1518290556528884602
      // a9: lload 3
      // aa: pop2
      // ab: pop2
      // ac: getstatic net/minecraft/class_2470.field_11465 Lnet/minecraft/class_2470;
      // af: goto c7
      // b2: ldc2_w -1516346596701231849
      // b5: lload 3
      // b6: pop2
      // b7: pop2
      // b8: getstatic net/minecraft/class_2470.field_11463 Lnet/minecraft/class_2470;
      // bb: goto c7
      // be: ldc2_w -1516913938292949126
      // c1: lload 3
      // c2: pop2
      // c3: pop2
      // c4: getstatic net/minecraft/class_2470.field_11467 Lnet/minecraft/class_2470;
      // c7: ldc2_w -1529216122628442088
      // ca: lload 3
      // cb: pop2
      // cc: pop2
      // cd: checkcast net/minecraft/class_2470
      // d0: invokevirtual net/minecraft/class_2338.method_10070 (Lnet/minecraft/class_2470;)Lnet/minecraft/class_2338;
      // d3: iinc 0 1
      // d6: aastore
      // d7: iload 0
      // d8: goto 28
      // db: aload 7
      // dd: areturn
   }

   private class_3965 Ֆ(class_2338 param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_724FD1.a J
      // 003: ldc2_w 69081342868516
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 4056230807453284401
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Ș.Ō ()I
      // 011: istore 5
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w 4055282424169184400
      // 01b: lload 3
      // 01c: pop2
      // 01d: pop2
      // 01e: checkcast net/minecraft/class_2338
      // 021: invokestatic org/rusherhack/client/api/utils/WorldUtils.isReplaceble (Lnet/minecraft/class_2338;)Z
      // 024: iload 5
      // 026: ifne 063
      // 029: ifeq 078
      // 02c: goto 039
      // 02f: ldc2_w 4054055613729495919
      // 032: lload 3
      // 033: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: athrow
      // 039: aload 0
      // 03a: ldc2_w 4067729443097318616
      // 03d: lload 3
      // 03e: pop2
      // 03f: pop2
      // 040: invokestatic net/minecraft/class_259.method_1077 ()Lnet/minecraft/class_265;
      // 043: aconst_null
      // 044: ldc2_w 4069623705281084112
      // 047: lload 3
      // 048: pop2
      // 049: pop2
      // 04a: checkcast java/util/function/Predicate
      // 04d: checkcast net/minecraft/class_265
      // 050: checkcast net/minecraft/class_2338
      // 053: invokestatic org/rusherhack/client/api/utils/WorldUtils.checkCollision (Lnet/minecraft/class_2338;Lnet/minecraft/class_265;Ljava/util/function/Predicate;)Z
      // 056: goto 063
      // 059: ldc2_w 4054055613729495919
      // 05c: lload 3
      // 05d: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: athrow
      // 063: iload 5
      // 065: ifne 085
      // 068: ifne 084
      // 06b: goto 078
      // 06e: ldc2_w 4054055613729495919
      // 071: lload 3
      // 072: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: athrow
      // 078: aconst_null
      // 079: areturn
      // 07a: ldc2_w 4054055613729495919
      // 07d: lload 3
      // 07e: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: athrow
      // 084: iload 2
      // 085: iload 5
      // 087: ifne 2eb
      // 08a: ifeq 2d9
      // 08d: goto 09a
      // 090: ldc2_w 4054055613729495919
      // 093: lload 3
      // 094: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: athrow
      // 09a: ldc2_w 4062042962551861336
      // 09d: lload 3
      // 09e: pop2
      // 09f: pop2
      // 0a0: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0a3: ldc2_w 4054139263828134149
      // 0a6: lload 3
      // 0a7: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: ldc2_w 4056560846676516829
      // 0af: lload 3
      // 0b0: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: astore 2
      // 0b6: aconst_null
      // 0b7: astore 6
      // 0b9: ldc2_w 4053551882659433658
      // 0bc: lload 3
      // 0bd: pop2
      // 0be: pop2
      // 0bf: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getBlockReach ()D
      // 0c2: dstore 7
      // 0c4: ldc2_w 4066766928290005778
      // 0c7: lload 3
      // 0c8: pop2
      // 0c9: pop2
      // 0ca: invokestatic net/minecraft/class_2350.values ()[Lnet/minecraft/class_2350;
      // 0cd: dup
      // 0ce: astore 9
      // 0d0: arraylength
      // 0d1: istore 10
      // 0d3: bipush 3
      // 0d4: bipush 3
      // 0d5: ixor
      // 0d6: bipush 1
      // 0d7: dup
      // 0d8: pop2
      // 0d9: dup
      // 0da: istore 11
      // 0dc: iload 10
      // 0de: if_icmpge 2d6
      // 0e1: aload 9
      // 0e3: iload 11
      // 0e5: aaload
      // 0e6: astore 12
      // 0e8: aload 0
      // 0e9: aload 12
      // 0eb: ldc2_w 4056750484441103930
      // 0ee: lload 3
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: checkcast net/minecraft/class_2350
      // 0f4: invokevirtual net/minecraft/class_2338.method_10093 (Lnet/minecraft/class_2350;)Lnet/minecraft/class_2338;
      // 0f7: astore 13
      // 0f9: ldc2_w 4062042962551861336
      // 0fc: lload 3
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 102: ldc2_w 4056333166169828413
      // 105: lload 3
      // 106: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: ldc2_w 4068965712051057578
      // 10e: lload 3
      // 10f: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_2784; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: aload 13
      // 116: ldc2_w 4055115150653872104
      // 119: lload 3
      // 11a: pop2
      // 11b: pop2
      // 11c: checkcast net/minecraft/class_2338
      // 11f: invokevirtual net/minecraft/class_2784.method_11952 (Lnet/minecraft/class_2338;)Z
      // 122: ifne 137
      // 125: iload 5
      // 127: ifeq 2ce
      // 12a: goto 137
      // 12d: ldc2_w 4054055613729495919
      // 130: lload 3
      // 131: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: athrow
      // 137: aload 13
      // 139: aload 12
      // 13b: ldc2_w 4066829523990499551
      // 13e: lload 3
      // 13f: pop2
      // 140: pop2
      // 141: invokevirtual net/minecraft/class_2350.method_10153 ()Lnet/minecraft/class_2350;
      // 144: aload 1
      // 145: ldc2_w 4056182679514756346
      // 148: lload 3
      // 149: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: ldc2_w 4056352094266779099
      // 151: lload 3
      // 152: pop2
      // 153: pop2
      // 154: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 157: checkcast java/lang/Boolean
      // 15a: ldc2_w 4069920033524827973
      // 15d: lload 3
      // 15e: pop2
      // 15f: pop2
      // 160: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 163: ldc2_w 4057449082765697071
      // 166: lload 3
      // 167: pop2
      // 168: pop2
      // 169: checkcast net/minecraft/class_2350
      // 16c: checkcast net/minecraft/class_2338
      // 16f: invokestatic org/rusherhack/client/ц.ҕ (Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;Z)Lnet/minecraft/class_243;
      // 172: astore 14
      // 174: aload 2
      // 175: aload 14
      // 177: ldc2_w 4069173737489418032
      // 17a: lload 3
      // 17b: pop2
      // 17c: pop2
      // 17d: checkcast net/minecraft/class_243
      // 180: invokevirtual net/minecraft/class_243.method_1022 (Lnet/minecraft/class_243;)D
      // 183: dup2
      // 184: dstore 15
      // 186: dload 7
      // 188: dcmpl
      // 189: iload 5
      // 18b: ifne 1dc
      // 18e: ifle 1b0
      // 191: goto 19e
      // 194: ldc2_w 4054055613729495919
      // 197: lload 3
      // 198: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: athrow
      // 19e: iload 5
      // 1a0: ifeq 2ce
      // 1a3: goto 1b0
      // 1a6: ldc2_w 4054055613729495919
      // 1a9: lload 3
      // 1aa: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: athrow
      // 1b0: aload 1
      // 1b1: ldc2_w 4056182679514756346
      // 1b4: lload 3
      // 1b5: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: ldc2_w 4056352094266779099
      // 1bd: lload 3
      // 1be: pop2
      // 1bf: pop2
      // 1c0: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1c3: checkcast java/lang/Boolean
      // 1c6: ldc2_w 4069920033524827973
      // 1c9: lload 3
      // 1ca: pop2
      // 1cb: pop2
      // 1cc: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1cf: goto 1dc
      // 1d2: ldc2_w 4054055613729495919
      // 1d5: lload 3
      // 1d6: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: athrow
      // 1dc: iload 5
      // 1de: ifne 21a
      // 1e1: ifeq 22f
      // 1e4: goto 1f1
      // 1e7: ldc2_w 4054055613729495919
      // 1ea: lload 3
      // 1eb: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: athrow
      // 1f1: aload 13
      // 1f3: aload 12
      // 1f5: ldc2_w 4066829523990499551
      // 1f8: lload 3
      // 1f9: pop2
      // 1fa: pop2
      // 1fb: invokevirtual net/minecraft/class_2350.method_10153 ()Lnet/minecraft/class_2350;
      // 1fe: ldc2_w 4054641430203461888
      // 201: lload 3
      // 202: pop2
      // 203: pop2
      // 204: checkcast net/minecraft/class_2350
      // 207: checkcast net/minecraft/class_2338
      // 20a: invokestatic org/rusherhack/client/ц.р (Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Z
      // 20d: goto 21a
      // 210: ldc2_w 4054055613729495919
      // 213: lload 3
      // 214: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 219: athrow
      // 21a: ifne 22f
      // 21d: iload 5
      // 21f: ifeq 2ce
      // 222: goto 22f
      // 225: ldc2_w 4054055613729495919
      // 228: lload 3
      // 229: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: athrow
      // 22f: ldc2_w 4062042962551861336
      // 232: lload 3
      // 233: pop2
      // 234: pop2
      // 235: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 238: ldc2_w 4056333166169828413
      // 23b: lload 3
      // 23c: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 241: aload 13
      // 243: ldc2_w 4056642147564447326
      // 246: lload 3
      // 247: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24c: dup
      // 24d: astore 17
      // 24f: ldc2_w 4067759142627805210
      // 252: lload 3
      // 253: invokedynamic I (JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: ldc2_w 4067476594136264342
      // 25b: lload 3
      // 25c: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 261: iload 5
      // 263: ifne 297
      // 266: ifne 2ac
      // 269: goto 276
      // 26c: ldc2_w 4054055613729495919
      // 26f: lload 3
      // 270: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 275: athrow
      // 276: aload 17
      // 278: ldc2_w 4056046620103649658
      // 27b: lload 3
      // 27c: invokedynamic I (JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 281: ldc2_w 4067476594136264342
      // 284: lload 3
      // 285: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28a: goto 297
      // 28d: ldc2_w 4054055613729495919
      // 290: lload 3
      // 291: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 296: athrow
      // 297: ifne 2ac
      // 29a: iload 5
      // 29c: ifeq 2ce
      // 29f: goto 2ac
      // 2a2: ldc2_w 4054055613729495919
      // 2a5: lload 3
      // 2a6: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ab: athrow
      // 2ac: new net/minecraft/class_3965
      // 2af: dup
      // 2b0: aload 14
      // 2b2: aload 12
      // 2b4: ldc2_w 4066829523990499551
      // 2b7: lload 3
      // 2b8: pop2
      // 2b9: pop2
      // 2ba: invokevirtual net/minecraft/class_2350.method_10153 ()Lnet/minecraft/class_2350;
      // 2bd: aload 13
      // 2bf: bipush 3
      // 2c0: bipush 4
      // 2c1: iand
      // 2c2: bipush 1
      // 2c3: dup
      // 2c4: pop2
      // 2c5: invokespecial net/minecraft/class_3965.<init> (Lnet/minecraft/class_243;Lnet/minecraft/class_2350;Lnet/minecraft/class_2338;Z)V
      // 2c8: astore 6
      // 2ca: dload 15
      // 2cc: dstore 7
      // 2ce: iinc 11 1
      // 2d1: iload 11
      // 2d3: goto 0dc
      // 2d6: aload 6
      // 2d8: areturn
      // 2d9: ldc2_w 4056519596930655121
      // 2dc: lload 3
      // 2dd: invokedynamic I (JJ)Lorg/rusherhack/client/impl/Module_E4D625; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e2: ldc2_w 4055812622197114604
      // 2e5: lload 3
      // 2e6: pop2
      // 2e7: pop2
      // 2e8: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 2eb: ifeq 38f
      // 2ee: ldc2_w 4062042962551861336
      // 2f1: lload 3
      // 2f2: pop2
      // 2f3: pop2
      // 2f4: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2f7: ldc2_w 4054139263828134149
      // 2fa: lload 3
      // 2fb: invokedynamic é (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 300: ldc2_w 4054835161283585138
      // 303: lload 3
      // 304: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 309: aload 0
      // 30a: ldc2_w 4067901920186623133
      // 30d: lload 3
      // 30e: pop2
      // 30f: pop2
      // 310: invokevirtual net/minecraft/class_2382.method_10263 ()I
      // 313: i2d
      // 314: aload 0
      // 315: ldc2_w 4055954359939897711
      // 318: lload 3
      // 319: pop2
      // 31a: pop2
      // 31b: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 31e: i2d
      // 31f: aload 0
      // 320: ldc2_w 4053460531359167517
      // 323: lload 3
      // 324: pop2
      // 325: pop2
      // 326: invokevirtual net/minecraft/class_2382.method_10260 ()I
      // 329: i2d
      // 32a: ldc2_w 4053733260630039437
      // 32d: lload 3
      // 32e: pop2
      // 32f: pop2
      // 330: invokevirtual net/minecraft/class_243.method_1023 (DDD)Lnet/minecraft/class_243;
      // 333: dup
      // 334: astore 2
      // 335: ldc2_w 4055443189176644825
      // 338: lload 3
      // 339: pop2
      // 33a: pop2
      // 33b: getfield net/minecraft/class_243.field_1352 D
      // 33e: aload 2
      // 33f: ldc2_w 4070118565475856820
      // 342: lload 3
      // 343: pop2
      // 344: pop2
      // 345: getfield net/minecraft/class_243.field_1351 D
      // 348: aload 2
      // 349: ldc2_w 4067575252405781817
      // 34c: lload 3
      // 34d: pop2
      // 34e: pop2
      // 34f: getfield net/minecraft/class_243.field_1350 D
      // 352: ldc2_w 4067108803895951380
      // 355: lload 3
      // 356: pop2
      // 357: pop2
      // 358: invokestatic net/minecraft/class_2350.method_10142 (DDD)Lnet/minecraft/class_2350;
      // 35b: ldc2_w 4066829523990499551
      // 35e: lload 3
      // 35f: pop2
      // 360: pop2
      // 361: invokevirtual net/minecraft/class_2350.method_10153 ()Lnet/minecraft/class_2350;
      // 364: astore 6
      // 366: new net/minecraft/class_3965
      // 369: dup
      // 36a: aload 0
      // 36b: aload 6
      // 36d: bipush 5
      // 36e: bipush 3
      // 36f: ishr
      // 370: bipush 1
      // 371: dup
      // 372: pop2
      // 373: ldc2_w 4057449082765697071
      // 376: lload 3
      // 377: pop2
      // 378: pop2
      // 379: checkcast net/minecraft/class_2350
      // 37c: checkcast net/minecraft/class_2338
      // 37f: invokestatic org/rusherhack/client/ц.ҕ (Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;Z)Lnet/minecraft/class_243;
      // 382: aload 6
      // 384: aload 0
      // 385: bipush 3
      // 386: bipush 3
      // 387: ixor
      // 388: bipush 1
      // 389: dup
      // 38a: pop2
      // 38b: invokespecial net/minecraft/class_3965.<init> (Lnet/minecraft/class_243;Lnet/minecraft/class_2350;Lnet/minecraft/class_2338;Z)V
      // 38e: areturn
      // 38f: aload 0
      // 390: aload 1
      // 391: ldc2_w 4056182679514756346
      // 394: lload 3
      // 395: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39a: ldc2_w 4056352094266779099
      // 39d: lload 3
      // 39e: pop2
      // 39f: pop2
      // 3a0: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3a3: checkcast java/lang/Boolean
      // 3a6: ldc2_w 4069920033524827973
      // 3a9: lload 3
      // 3aa: pop2
      // 3ab: pop2
      // 3ac: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 3af: aload 1
      // 3b0: ldc2_w 4056182679514756346
      // 3b3: lload 3
      // 3b4: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b9: ldc2_w 4056352094266779099
      // 3bc: lload 3
      // 3bd: pop2
      // 3be: pop2
      // 3bf: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3c2: checkcast java/lang/Boolean
      // 3c5: ldc2_w 4069920033524827973
      // 3c8: lload 3
      // 3c9: pop2
      // 3ca: pop2
      // 3cb: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 3ce: ldc2_w 4053551882659433658
      // 3d1: lload 3
      // 3d2: pop2
      // 3d3: pop2
      // 3d4: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getBlockReach ()D
      // 3d7: ldc2_w 4069683699638128511
      // 3da: lload 3
      // 3db: invokedynamic ò (Ljava/lang/Object;ZZDJJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/Module_724FD1.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e0: areturn
   }

   @Nullable
   private Pair<class_3965, Boolean> ԏ(class_2338 var1, class_2350 var2) {
      long var3 = a ^ 63156638262413L;
      long var10000 = -2241763706811424616L;
      int var5 = Ș.Ō();
      class_2350 var16 = var2;
      Module_724FD1 var18 = this;

      class_2338[] var32;
      class_2350 var38;
      label72: {
         try {
            var25 = var18;
            EnumSetting var10001 = e<"é">(var18, -2237037515081110022L, var3);
            long var10002 = -2242219663868740238L;
            Enum_D32ADF var31 = (Enum_D32ADF)var10001.getValue();
            long var37 = -2236862173672944296L;
            long var10003 = -2236979808018785246L;
            if (var31.equals(ӗ.HORIZONTAL)) {
               var32 = e<"I">(-2244412337180091583L, var3);
               var38 = var16;
               break label72;
            }
         } catch (class_151 var15) {
            throw e<"ò">(var15, -2239448185806421050L, var3);
         }

         var32 = e<"I">(-2246529292282602018L, var3);
         var38 = var2;
      }

      class_2338[] var9;
      int var7 = (var9 = e<"Ø">(var25, var32, var38, -2245073982512322109L, var3)).length;
      int var26 = 3 & 4;
      boolean var39 = true;
      int var8 = var26;

      while (true) {
         Module_724FD1 var27;
         if (var26 < var7) {
            class_2338 var6 = var9[var8];
            long var40 = -2240991602087978199L;
            class_2338 var10 = var1.method_10081((class_2382)var6);
            var27 = var18;
            var32 = var10;
            if (var5 == 0) {
               int var41 = 3 ^ 3;
               boolean var10004 = true;
               class_3965 var11;
               class_3965 var28 = var11 = e<"Ø">(var18, var10, (boolean)var41, -2243685969451790129L, var3);

               try {
                  if (var28 != null) {
                     int var47 = 5 >> 3;
                     boolean var10005 = true;
                     long var50 = -2243432847715139806L;
                     return new Pair<>(var11, Boolean.valueOf((boolean)var47));
                  }
               } catch (class_151 var14) {
                  throw e<"ò">(var14, -2239448185806421050L, var3);
               }

               var26 = ++var8;
               continue;
            }
         } else {
            var27 = var18;
            EnumSetting var34 = e<"é">(var18, -2237037515081110022L, var3);
            long var42 = -2242219663868740238L;
            var32 = (class_2338[])var34.getValue();
         }

         label52: {
            try {
               Enum_D32ADF var35 = (Enum_D32ADF)var32;
               long var43 = -2236862173672944296L;
               long var48 = -2236979808018785246L;
               if (var35.equals(ӗ.HORIZONTAL)) {
                  var32 = e<"I">(-2238951874488044755L, var3);
                  var38 = var16;
                  break label52;
               }
            } catch (class_151 var13) {
               throw e<"ò">(var13, -2239448185806421050L, var3);
            }

            var32 = e<"I">(-2247207847332185618L, var3);
            var38 = var2;
         }

         class_2338[] var20 = e<"Ø">(var27, var32, var38, -2245073982512322109L, var3);
         var8 = var20.length;
         int var29 = 3 >> 2;
         boolean var45 = true;

         for (int var19 = var29; var29 < var8; var29 = ++var19) {
            class_2338 var22 = var20[var19];
            long var46 = -2240991602087978199L;
            class_2338 var23 = var1.method_10081((class_2382)var22);
            int var51 = 5 >> 2;
            class_3965 var17;
            class_3965 var30 = var17 = e<"Ø">(var18, var23, (boolean)(5 >> 2), -2243685969451790129L, var3);

            try {
               if (var30 != null) {
                  int var49 = 3 & 5;
                  int var53 = 3 & 5;
                  long var52 = -2243432847715139806L;
                  return new Pair<>(var17, Boolean.valueOf((boolean)var49));
               }
            } catch (class_151 var12) {
               throw e<"ò">(var12, -2239448185806421050L, var3);
            }
         }

         return null;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 15479;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_724FD1", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_724FD1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12184;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_724FD1", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_724FD1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      } else {
         Object var5 = j[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 27;
               case 1 -> 50;
               case 2 -> 3;
               case 3 -> 53;
               case 4 -> 45;
               case 5 -> 49;
               case 6 -> 58;
               case 7 -> 29;
               case 8 -> 36;
               case 9 -> 39;
               case 10 -> 17;
               case 11 -> 32;
               case 12 -> 5;
               case 13 -> 54;
               case 14 -> 40;
               case 15 -> 63;
               case 16 -> 9;
               case 17 -> 42;
               case 18 -> 34;
               case 19 -> 22;
               case 20 -> 48;
               case 21 -> 8;
               case 22 -> 7;
               case 23 -> 24;
               case 24 -> 33;
               case 25 -> 38;
               case 26 -> 6;
               case 27 -> 23;
               case 28 -> 0;
               case 29 -> 14;
               case 30 -> 55;
               case 31 -> 44;
               case 32 -> 46;
               case 33 -> 19;
               case 34 -> 43;
               case 35 -> 60;
               case 36 -> 11;
               case 37 -> 51;
               case 38 -> 21;
               case 39 -> 56;
               case 40 -> 62;
               case 41 -> 31;
               case 42 -> 2;
               case 43 -> 16;
               case 44 -> 35;
               case 45 -> 41;
               case 46 -> 47;
               case 47 -> 57;
               case 48 -> 15;
               case 49 -> 26;
               case 50 -> 61;
               case 51 -> 4;
               case 52 -> 52;
               case 53 -> 28;
               case 54 -> 20;
               case 55 -> 30;
               case 56 -> 1;
               case 57 -> 18;
               case 58 -> 59;
               case 59 -> 10;
               case 60 -> 37;
               case 61 -> 25;
               case 62 -> 13;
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

            k[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      j[0] = "0\u0002%\u0015\u001190\u00022I\u001d6*I2W\u001d#-8`\fHg";
      j[1] = "M\u001c@fGZM\u001cW:KUWWW$K@P&\u0006z\u001e\u000b";
      j[2] = "\u0007\u0019)\u000f'&\u001b\u0003+S=2\u000b\u0000`B9:\r\u0005:\u000f<>\u0018\u0007`ȹ";
      j[3] = int.class;
      k[3] = "java/lang/Integer";
      j[4] = "\u0007j@JP\b\u001bpB\u0016J\u001c\u000bs\t\u0007N\u0014\rvSJK\u0010\u0018t\tю";
      j[5] = "{]\u0019\u0006\n2{]\u000eZ\u0006=a\u0016\u000eD\u0006(fg\\\u001dV";
      j[6] = "t\u001a|\\F\u001et\u001ak\u0000J\u0011nQk\u001eJ\u0004i 9E\u0012N";
      j[7] = "\u0019R*\u000fXc\u0019R=STl\u0003\u0019=MTy\u0004ho\u0016\f8";
      j[8] = "mQ\u0018I.wmQ\u000f\u0015\"xw\u001a\u000f\u000b\"mpk^St.";
      j[9] = ":p7\u001bK>&j5GQ*6i~VU\"0l$\u001bP&%n~ӄ";
      j[10] = "Y\u001b";
      j[11] = "-\u001dT[Y}-\u001dC\u0007Ur7VC\u0019Ug0'\u0012F\u0007,";
      j[12] = " S\u001e\u001a5W S\tF9X:\u0018\tX9M=iX\u0007m\u000e";
      j[13] = "Lu1\u0003\u0010\"zP1\u0003\u0007~v_+H\u0007`vJ,9V?$\u0001d";
      j[14] = "l\u0003\u0006%[zZ&\u0006%L&V)\u001cnL8V<\u001b\u001f\u001dg\u0004wS";
      j[15] = "\u0017a\u00150)\u000f!D\u00150>S-K\u000f{>M-^\b\no\u0012\u007f\u0015@";
      j[16] = "\u0000\u000bs\u000e<1\u001c\u0011qR&%\f\u0012:C\"-\n\u0017`\u000e/4\u0006WfE  \n\u000b:i\u001c!\u0001\u001dqR+6\\=";
      j[17] = void.class;
      k[17] = "java/lang/Void";
      j[18] = "\u0014z,T\u001e<\b`.\b\u0004(\u0018ce\u0019\u0003;\u001e&8\u001f\u0018=\u0012f,T?,\u000f|\"\u0014\u000b";
      j[19] = "6v\u001c>:U=y\rq[[6r\t+";
      j[20] = "k_Q$/owESx5{gF\u0018i2ha\u0003C~4vw\u0003fk4h";
      j[21] = "\u0004\u0012\u001dy3c\u0018\b\u001f%)w\b\u000bT4-\u007f\u000e\u000e\u000ey f\u0002N\t25b\u0002\u000e\u001dy\u0002y\u0007\u000f\b\u0004$b\u001f\t\u00140";
      j[22] = "H\u000f7zu,~*7zbpr%-1bnr0*@31 {b";
      j[23] = "E^\u0019\u0005@BE^\u000eYLM_\u0015\u000eGLXXd^\u0012\u001b\u001e";
      j[24] = "\u00054~c\u001bF\u00054i?\u0017I\u001f\u007fi!\u0017\\\u0018\u000e8yE";
      j[25] = "\u000b*(-\t\u0015\u0000%9be\u0016\u000e';-I";
      j[26] = boolean.class;
      k[26] = "java/lang/Boolean";
      j[27] = "0\u001e\u00173Cj\u0006;\u00173T6\n4\rxT(\n!\n\t\u0005wXjB";
      j[28] = double.class;
      k[28] = "java/lang/Double";
      j[29] = "gax\u0001\u0003\u0004{{z]\u0019\u0010kx1L\u001e\u0003m=lJ\u0005\u0005a}x\u00014\u001f}~LJ\u0005\u0005a}x";
      j[30] = "zQ\u0017u\u0007lfK\u0015)\u001dxvH^8\u0019ppM\u0004u\u001cteO^Ҍ";
      j[31] = "`\n9xO,|\u0010;$U8l\u0013p5Q0j\u0016*x\\)fV; X7{\u000bp$X7k\u001d,xx/j\u0016*\u0004X7k\u001d,ey";
      j[32] = "\u0016&\u000fy\u000e\" \u0003\u000fy\u0019~,\f\u00152\u0019`,\u0019\u0012CH?~RZ";
      j[33] = "{CbX4-{Cu\u00048\"a\bu\u001a87fy$Eav";
      j[34] = "Owd1{mOwsmwbU<sswwRM$*.3";
      j[35] = "\u0016\u0007RF(\u0013\n\u001dP\u001a2\u0007\u001a\u001e\u001b\u000b5\u0014\u001c[F\r.\u0012\u0010\u001bRF\u0018\t\u0016\u0019P\t45\u001c\u0001A\u00014\u0001";
      j[36] = "'\u0011c\u0002z}'\u0011t^vr=Zt@vg:+%\u001f.0*\u0018v_dK{@'";
      j[37] = "~ki\u0014}mbqkHgyrr Ycqtwz\u0014fuau Ȉ";
      j[38] = "=6\\i<2=6K50='}K+0( \f\u001fsg";
      j[39] = "\u0019Y\u0012\u001dps\u0005C\u0010Ajg\u0015@[Pno\u0013E\u0001\u001dkk\u0006G[ɻ";
      j[40] = "\u001c0\u0015Ym\u0018\u0000*\u0017\u0005w\f\u0010)\\\u0014s\u0004\u0016,\u0006Y~\u001d\u001al \u0002l\u0005\u00160:\u0016|\u00062\u0012;";
      j[41] = "{M\u00051\u0010ZgW\u0007m\nNwTL|\u000eFqQ\u00161\u0003_}\u0011\u0011f\u0011[qRLV,@`V\u0004v\u0001N`V\rq/Nz^\u0005z\u0010";
      j[42] = "&T\u0000*:::N\u0002v .*MIg$&,H\u0013*)? \b\u0012p!#:\b.j>*'R\bv1\u001a=O\u000bw";
      j[43] = "EVz9^\u0001YLxeD\u0015IO3tC\u0006O\nsxX\u001dLM~vX\u001dEJ3YC\u0000CBttM\u0000CKsCU\u0004O";
      j[44] = "~eNXCBuj_\u0017>ZfmV^";
      j[45] = ">#+\\<E\"9)\u0000&Q2:b\u0011!B4\u007f9\u0006'\\\"\u007f\u0018\u001b#U#";
      j[46] = "73NEQ\u000773Y\u0019]\b-xY\u0007]\u001d*\t\tZ\f";
      j[47] = "%|*I)n%|=\u0015%a?7=\u000b%t8FlT}";
      j[48] = "M%$4^\u0015S->{\u0016\u0015I'&<\u001f\u000e\t\u0014 0\u0014\tD%&0";
      j[49] = "]z6\u007f\u001fX]z!#\u0013WG1!=\u0013B@@scD\t";
      j[50] = " ,RA7\u0016<6P\u001d-\u0002,5\u001b\f)\n*0AA$\u0013&p@\u0006k\u0014&0Q\u00002M,1[\u001b \u001b;pv\u0000+\u0017*&A.&\u0017&1[";
      j[51] = ";I-|$\u0012'S/ >\u00067Pd1:\u000e1U>|\u009c";
      j[52] = "q\u0006zB=fm\u001cx\u001e'r}\u001f3\u000f#z{\u001aiB.cwZ{\t.gk\u0006xB\"|z\u0001q\taGq\u0013z\u0000*r|\u0018x! wk\u0018x";
      j[53] = "Gn\b\u0017cd[t\nKypKwAZ}xMr\u001b\u0017x|XpAƔ";
      j[54] = "D5\u0003=]fO:\u0012r5fA5\u0001";
      j[55] = float.class;
      k[55] = "java/lang/Float";
      j[56] = "\u0002\u0000\u0000{n\u0000\u001e\u001a\u0002't\u0014\u000e\u0019I6p\u001c\b\u001c\u0013{}\u0005\u0004\\\u0014,o\u0001\b\u001fI\u001cN\u001a\u0019\u0013\u0013<s\u001b \u0013\t4{\u0010\u001f";
      j[57] = "\u000b\u0012\u001f4\u001ca\u0017\b\u001dh\u0006u\u0007\u000bVy\u0001f\u0001N\u000b\u007f\u001a`\r\u000e\u001f4 a\t\u0002\u001dh=q\u0010\u0014\u0011t\t";
      j[58] = "f\"\u0007\u0019\u0010\tm-\u0016Vw\u000bx&\u0016\u001dL";
      j[59] = "9x`$\u0015.%bbx\u000f:5a)i\u000b23ds$\u0006+?$r~\u000e7%$hh\r>5~t$48$ekf\u0005:$";
      j[60] = "PO1s\u00177LU3/\r#\\Vx>\t+ZS\"s\u00042V\u0013\u00111\n ^Q%";
      j[61] = "R1>NE>R1)\u0012I1Hz)\fI$O\u000bxR\u001ca";
      j[62] = "jk=\u0013~\u0003\\N=\u0013i_PA'XiAPT )8\u001e\u0004\u0017h";
      j[63] = "e\u0001+lo;e\u0001<0c4\u007fJ<.c!x;mw;";
      j[64] = " -Ea\u000f| -R=\u0003s:fR#\u0003f=\u0017\u0003yW";
      j[65] = "+|{VY*+|l\nU%17l\u0014U06F9K\f";
      j[66] = "\u0005| ~iX\u0019f\"\"sL\tei3wD\u000f`3~z]\u0003 2$rA\u0019 \u0010?iA\u000e[39w^";
      j[67] = "\u0013R\u0000\\50\u0013R\u0017\u00009?\t\u0019\u0017\u001e9*\u000ehFD`i";
      j[68] = "\t;jc:M\u0015!h? Y\u0005\"#.$Q\u0003'ycЎ";
      j[69] = "M\u0000;dMIM\u0000,8AFWK,&ASP:}}\u0018\u0014";
      j[70] = "}\u001b28,{a\u00010d6oq\u0002{u2gw\u0007!8?~{G b7baG\u0005z?ww\u001b\u0000b7ba";
      j[71] = "_,_UaNC6]\t{ZS5\u0016\u0018\u007fRU0LUrKYp]\rvUD-\u0016\f|I\\:\u0016>e^^*}\u0015gRD'";
      j[72] = "D\u0013\u000f\u0007gOD\u0013\u0018[k@^X\u0018EkUY)J\u001b3\u0011";
      j[73] = "77g\u000b|e*\"?)=h2$";
      j[74] = ",6c^\u0002$\u0005\u000f\u007fD\u0000x\u001f\u001boGKi\u0018\bi\u0002\u0016o\u0003\u000eeB\u0002$$\u001fxX\fd\u0010A";
      j[75] = "\u000f\u0016L+Fd\u0013\fNw\\p\u0003\u000f\u0005fXx\u0005\n_+Ua\tJM`Ue\u0015\u0016N+Y~\u0004\u0011G`\u001a\\\u000f\u0000^iQ";
      j[76] = "I\b`\\)1`1|F+mz%lE`|}6j\u0000=zf0f@)1A!{Z'qu\u007f";
      j[77] = "5\u001d\t8P\u000b)\u0007\u000bdJ\u001f9\u0004@uM\f?A\u001bbK\u0012)A-yN\u0011(:\u001a\u007fN\r";
      j[78] = "I5}$?+U/\u007fx%?E,4i!7C)n$,.Oi|o,*S5\u007f$ 1B2voc\u0013I#of(\u001dG3\u007fm\",_";
      j[79] = "I\u0017i\u0010<3\u000f\u0006t\u0013]ϡs\bm\u0003#=\u001a\u001dxG`BC\u0006q\r rK\rl\f]'\u000b\u0012k\u000342\u001eV(|";
      j[80] = "HJ|y02\u000eI<\u001064\rJ!|\u0004fN\u0013\u007f\u0010jdHOxmk5KZF";
      j[81] = "V\"W\no\u0007\u00103J\t\u000eΪl=S\u0019p\t\u0005(F]3";
      j[82] = "M\u0006bcs\u0013^\u0000-aJ@J\u0017\u0004f rK\u0007#z,F]{ft0\u0012F\u001c9w2BW{4!{GEEb\u007f2\u0016&";
      j[83] = "X \u0015\u0002\u007fT\u000b*\u001e\u000fNVZm\u0014\u0004\"d\u000e.KSu3O}\u0018R,A]+E\u0005N";
      j[84] = "BAg\u0001gnF\u00073X]ϰ:[6\u001b!c[^2\u0012g\u0007";
      j[85] = "\u000eQ\u000fo]&\t\r\u0017p1'\u001aH\u000fl]\u0015J\u000bT61r\u001cP\u001ev\u0001z\u0017M\u001f\u000b";
      j[86] = "\u0006B+R:B\u001f\u001c`\u0017SW\u000b\u0005;K?e_Aa\u0016SR]\t%E#K\u0003B`,1S\rC2\u001cj\nZE[";
      j[87] = "FIt\\G>G\u001auR!jE\rQTExE+@w!?\u0017A`@Md\u0013\u001f4=";
      j[88] = "a\b$Z.\u0011pZdRD\u0015p\u0017Y\u00048\u0004t\u0011B\u0007#\u0012\u001dQ&S+\u0013q\n\"\r\u007fnvQ(\r'P \u000fa\\D";
      j[89] = "[\bwwH\u001b^\u0012,hp@\\\u0012,~\u0019Le\u001c,n\u001d*Z\u001e1o\u0014K_\u001a8)p";
      j[90] = "Jp#w.\u001e\fa>tOվpo'd1\u0010\u0019z2 r";
      j[91] = "\u0001[l(\u0014C\u0018\u0005'm}]\u0000\rx:*\nZ]%V\u001fR\nZufD\u000b]\\";
      j[92] = "\u001d:1W\u0019\u0015HcoR\u0012(O3c\u0002\u0003cC7j\b\u001bIC5\u000eY^CY\"w\u000b_\u0013XS7Y\u001aUT7nR\u0011\u0016\u0018S~\u0016[COl\u007f\u0011\r\u0010$2e\u0010\u001cLE7a\u0019Z(";
      j[93] = "t,\u0004#\u0001198\tdmɈ\u0006fE1\u0010p\u007f4Da\u0011\u0001g=\u0002&\t`b9\u000b`m`m/\u0007>\fei&AZ\u000f`ml\u0012jT9:j{5\\`gg\u001cfVkjV";
      j[94] = "\u0002\u0005!X}\u001bD\u0014<[\u001cǑ8\u0001lV\"TJ\u00159[u";
      j[95] = ">3\b\u0010-Fdm\u0014\u000f}8_\u0016&!\\b\u0007k\u000e\u0017q\u0004y1P\u000bnT";
      j[96] = "\u0001/vSo\u001f\r5#R\u0005*&\u001e\u00005\u0005\u001a\u0017u{\u0005}\u0016\r z";
      j[97] = "vxrm\u001eo0ion\u007fĮLeoc\u0010s+;|9\u0016";
      j[98] = "Z_#f\u0001\u001dN\n.1?\u0013E\u0005\"#g\u0006_\u0015,4?U\u001b^.%S\u000e\u001f\u0000zX^\u0004]\u0012%9[\u0000TTA";
      j[99] = "Z$w\u001e=\u0006\u001c5j\u001d\\ԩ`n5\u0019!\u0006\u0019<4I w\u00015r\u000e8\u0016\u00041{H\\\u0018Q?jC;K[4gr";
      j[100] = "q@\u007f\u0007\u0003@#A/\u0006r\\,\u0002t\u001d\u001enxF.DI9{A$\u0015\u000fU EzAr";
      j[101] = "\u00131&I\u0011\u000eI);\u001e*\u0001\u001a5\u0000FV\u0014\u00169\u001eSC\u0005\u0014I#H\u0016\u0015\u0015,=\u0014LUw";
      j[102] = "\u00122du<\n\u0017(?j\u0004E\u001b+&|CUr.0hx_\u0013+4a>;\u00122du<\n\u0017(?j\u0004";
      j[103] = "6.}w\u0018k\u007f`-z#+G\"$v]x{>zmQ\u0007:8!j\\;&f:f#";
      j[104] = "P\u0018\u001f@K[AFDY(T@A_wOH:JAV\u0012Q\n\u0011\u0018\u0001\u00148XIK\u0007A\b\u0003\u0010\u001c\u0001(Z[C\u001aT\u0018\u0001\u0002\u0014\u001c=JYQ\u0012I\r\u0011\u0000\u0006\u0014 _IS\u0000A\u0010\u0004\u0010\u0004\u0006(B\\C\u0002S\u0018\u0019\u0005\u0014\u0004:IKDT\\[LOM\u00128[CYALY^GP\u0007(\u0002\u0005\u0018O@DY\u0001F\u001b=C\u0002\u000bFC\u0003\u0015\\B\u0017 ";
      j[105] = "|2\u000fCD\u0002ndR\u0014&\u001d}#\n\u0016]ph9\t\u0014\u001a\u0002ka\u0012\u0018&\u0011o'\u001f\u0016G\u0014k.Yr";
      j[106] = "G@QeF \nT\\\"*Ŗ5U\u001f}K!R\u0006\u0015vF\u0010DZM}Ut\rE@x*q^CRxKtZJ\u0014\u001cK{LFJ}N\u007fE\u0000.";
      j[107] = "/\u0016\u0001\"FA|G\u000e9K&sJ\u0018'\u0011JA\u0017Z}O&/M\u0014}\u0017X-H\u0005\"\u001f&";
      j[108] = ".E`(\u0001f|D0)pzs\u0007k2\u001cH'C3jH\u001f#\u0004jh\u0014&sGo8p/ \u0010v$\t}!@wU";
      j[109] = "X]PW,\u0019\u0011B]RS\u0013HPWZ\u0004@\u0019\u0005\u00036\"\u001dJ\\LRk\u0002GY";
      j[110] = "\"Ou.KL*\u0014l$B0z\u0012e;MUv\u0012r(D0y\u0015e{I\u0000\"L2} \t \u000fa*\\\u0001{\u0016k# ";
      j[111] = "\u001b4hNR5\u0013k8W\u001d\u000f^kmADb\"g8\u001fNl\u001c1fV\u001f\u000f";
      j[112] = "\u000eAi~\u0019#\t\tnhYZʱyvz^&S\u0018s~W`7";
      j[113] = "\u0003 \u001a\f,Z\u000b+\u0007\rQ\u000f^7\u001e\u001a==\nsGAkjQ*\u0015G8Z\nsBAQ\bR D\u0014aS\u000bwB}3\u000bXq\u0017MhR\u000fw~M:\u000eB6NE1\u0013CK";
      j[114] = "X\u0017\u001b\u0000\u0013)\u0005DURy/XS`<\u0015'_I\u0016N\u0016\u007fDE*";
      j[115] = "\u0007o\nRE\t\u0016=JZ/\u0018\u001aj[*S\u001b\u001e\fG\u0014\u0014\u001d\u00103F\u0013BN{m\\\u0012S\u0012\u001ahX\u001b\u0015v\u001agN\u0017K\u0017\u001fcGQ/LD<X\u0016C\u0017@b\fk";
      j[116] = "1G:+:`9L'*G.hH#7<P8\u0013b;?a8A7''P";
      j[117] = "Dr>SO#Ly#R2v\u0019e:E^DM!c\u001f\t\u0013Dr>SO#Ly#R2";
      j[118] = "<\f:,R\u0019tXi+\u0003z~\u000e+U_\u0006d\r&\u0013Y\u0011|\u001f3r\\\u0015uYWx\u0002Kk\u0000i.\\\u0002:c";
      j[119] = "]p\u000b\u001flt\u001ba\u0016\u001c\rĸg3L\bbn\u001b;\u0017\u0011hg";
      j[120] = "!:Qm#!g+LnBӤ\u001b%U~</r0@:\u007f";
      j[121] = "B\u001c\u0007%\u001e<\u0007VN\"Y\r\u001eA@:Fa,\u0015\u0004e\u001e\rB\u001cF'Qi\u001b\u0017Md\u001d\r";
      j[122] = ";\u001a\u001aPTFaJ\u0001QT6lE\u001eYCa;\u001cJ\u0004\u00136;\u0019JX\u0011K:HIM";
      j[123] = "o\u001e!'*DnM )L\u0004lZ\u0006&!\u001al}+ '\u007f`M#:(\u001eeI*|L\u00119]; w\u0010j\\5F";
      j[124] = "Z\u001f\u0011\u000f\u0013\u007f\u0012KB\bB\u001c\u0019\u001d\u0013Q\u0002`\u000e\n']\u0005`\u0002\u0016\u0013Ky%\f\nGP\u001ez\u000f\b\u0017AywYA\u0012SG!\u0007\bC0";
      j[125] = "R\f$\tHkNL&\u000e(:DLE\u0016T<UQx\u0017m<OYp\u001cRU\u0010\u000bt\u0000\u0018*V[|L\u0016U";
      j[126] = "\u0018jq1\frO2, \u0018JDnk;\u001b&v9(kAp!:*b\u0019t\\;{a\fJ@hn'\u0018+Elga|";
      j[127] = "yD!t\u0001B`\u001aj1h\\x\u00125f?\u000b\"Bi\n\nSrE8:Q\n%C";
      j[128] = "fl}AL\u000e }`B-4\\&?FP\u000e%t>\u0016Q";
      j[129] = "?\u000e\u0010a\u001d4.PKx~;/WPV\u0019'U\u000e\u0011w\u0003&,\\\u0010'\u0002W4UV`\u001a61Q_&~6>GSx\u001f3:N\u0015\u001cDheQRp\u001fl;\u0005/wDf;]\u0011!\u001a/j>";
      j[130] = "x^k\u0007T<l\u000bfPj4k\u0014dEj%<^gZTsb\u001769";
      j[131] = "!-j\u0010r\u0003|~$B\u0018\u0005!i\u0012,t\r&sg^wU=\u007f[";
      j[132] = "N\u0001\n!E\u001b\u001dP\u0005:H|\u0012]\u0013$\u0012\u0010 \u0000T~M|G\u000e\u00049\u0004\u0005\u0015\u000fT8uE\u001eV\u00054M\u0012F\u000b\u0014 u";
      j[133] = "%s:X%VwrjYTJx11B8x,ui\u0014o/%&5T)\u001f--(UT\u001f+&,T-M*v-%";
      j[134] = "9vS%Fj\u007fgN&'ӎ\u00035\u00142Hp\u007f=O+By";
      j[135] = "!5\u0011_\b:$vN\u0003nŞ\u0018wRZS=yr\u0011\u0005\u000f";
      j[136] = "KFR4\u000fYKLS3T)\f\u0015\u000e \u0006n\u001c|Sg\u0006I\nG\u00177PN\u0017|SgS@\u0016\fSmRGM|";
      j[137] = "\u0001\"3\u001a,:S#c\u001b]&\\`8\u00001\u0014\b$`WdCW %X;3[-f\u0015]s\u000fw%\u0016$!\u000e'$g";
      j[138] = "\"\t=FD\u000e3Wf_'\u0007%Vc]'\u000b/\u0005yYB\u0015s_9;LWyWa\u0005\u001a\t0\u0006\u0002";
      j[139] = "8S,\u007fMG~B1|,ǥ\u0002N1qC[e\u0010\"+E";
      j[140] = "<q[\u0006hb-#\u001b\u000e\u0002r-n=Rfp+n\u000bSBz<x\u000fEYy'nf\u0005=-/o\n^9s{\u0012";
      j[141] = "S\u0015\u001eC3\n\u0000\u001f\u0015N\u0002\bQX\u001fEn:\u0005\u001b@\u0012:m\fO\u001bS\u007f]\u0004D\u0006R\u0002";
      j[142] = "$\u0010\u0010Mr0,\u001b\rL\u000fgn\u0017\u0015Zfd\u0014AK\f`}x\u001aOR4\u0000";
      j[143] = "rO\u007fk`U.C )a,Ӗ% /qQ:\\r.!PK\u0015{ukQ{\u001dphj,*Nim~M/J`+\u001aLpUnxjU.\u001e+\u0011";
      j[144] = "\tA\u0006\u00162~\u0001\u001eV\u000f}DQ\u00020\u0011/+T\u0014\u0000v!/I\u0005\b\u0017$+@Cl";
      j[145] = ";\u0011^\u0014J\u0012i\u0001Y\u0001Ik~\u000bK\u001cQ\u0013k\u000bO\u001cA\u001a\u0002HO\u0006ZP{\u0014M\u001aX\u0004\u0002K\u001dJE\u0016n\u0010\u0019\u0014\u0011k;\u001c^\n\u0011\u0012g\u001eB\bEk";
      j[146] = "+-!A\u007f7y,q@\u000e+vo*[b\u0019\"+p\u00022N!,zSs\"z($\u0007\u000e";
      j[147] = "\u000f:5\u0007\u001d\u001bUj.\u0006\u001dkXe1\u000e\n<\f>d[^k\u000f9e\u000fX\u0016\u000ehf\u001a";
      j[148] = "\u0001\u001f\u001b\n%@]\u001d\u0007\bq9s#.<\u001e\u0000U\u000e\u0017Ag\\W\u0012\u0015\u0015";
      j[149] = ":OWc\u0019B+\u0011\fzzL6\u0013hu@\u0010>\u001cV#\u001eYo\u007f";
      j[150] = "qFDry\t)\u000e\u00100\u0014ȼO\u0001\u0015ih\u001f CE2e";
      j[151] = "jy[\u001e\r_1\"MH\u0017<-,Q\n\u0011{=E\u000fHLS.)TL\u0012\u0007S|\t\u0019\u0015M0'R\u000fCWS";
      j[152] = "r\u0000lL%=a\u0006#N\u001cht\u0001\u000f]xzt}=Sva%\u000f>\u000bmm\u0019";
      j[153] = "c}j\u0005KJ%lw\u0006*ԼY7(\u0002WJ e)RV;ilr\u0018W\u000bago\u0019*Va6*\u0003C\u000b2xxi";
      j[154] = "#j+2M)38:(s\u0004Y.d<\fv8>6-\u0016";
      j[155] = "\u001b'0\u0007Yr\u001c{(\u00185s\u000f>0\u0004YAYym\\\f\u0016\u0002y \u001d\\f\u001b'kX5";
      j[156] = "O]a\u001e\u001eYS\u001dc\u0019~\bY\u001d\u001c\u0001\u0002\u0006Z\u00001\u000f\u0002\u0006S\u0007\u001f\u000f\u0018\u000e[\f f\u0002]JZa\r\u0006\u001b\u000eZZ";
      j[157] = "PI\rbh\u0006\u0016X\u0010a\t1jT\u0010lf\u001a\r\n\u00036`";
      j[158] = "\u0006.\u0001N;X\u0003m^\u0012]Ž?o\u0006C2DS4\u0002\u001df9";
      j[159] = "4BN\u001f9]&\u0007N\b\u0004R*\u0015T\u0018S\u0005uH\u000ft=\r.\u001d\u0000\u0013n\\!\u0006\r";
      j[160] = "B9\u0011I[?F\u007fE\u0010aɳ::P\u0010\u0002lS>\u0016D[";
      j[161] = "sP1S\rOw\u0016uS6_b\f#hKO>V%\u0010GUkWO\u0015QFq\u0015s\t\u000f]}j$R\u0007JlTr\fN\u001b\u000f";
      j[162] = "/@W\u000fn\u001d(\u001cO\u0010\u0002\u001c;YW\fn.i\u001e\u000e[3y6\u001eG\u0015k\t/@\fP\u0002";
      j[163] = "\u0015R\u0003M\b!E\u0011\u0006\u001dlvI@\u0006\u001c;!\u0011\u0011\\Kl%WL_\u0014Uu\u0014I\u000f";
      j[164] = "S}#*aZ\te>}ZUZy\u001a!<VZ\u007f-6ZP\u0007:=/9AYa$L";
      j[165] = "y\u000fum&ekJuz\u001bjgXojL=9\u000b6\u0006k9{\u0004:|~vt\t";
      j[166] = "&++!\u0015G`:6\"tɻ\u001c4/2\nIu!:vI";
      j[167] = "N:\bq,H\u00126W3-1пPW5=L\u0006)\u00054mMw`\fo'LGh\u0007r&1\u0016;\u001ew2P\u0013?\u00171V";
      j[168] = "CdX[\u001e\u0016R6\u0018St\u0006R{$\u001e\u0019\ft`\u0018\u0004\biOx^\t\u001fVN\u007f\bZt\bT~\u0019\u0006\u0015\rPw_b\u0015\u0002F{\u0001\u0003\u0010\u0006O=eXKYPz\t\u0003O\u0007\u0004\u0007";
      j[169] = "|\\g\u0010rB)\u00059\u0015y\u007f$N\u0002Cs\u001b,^5Do\u0012E\u0005fEv\u000e<Wg\u0015w\u007f$^!Ro\u001e!Z(\u0014\u000b";
      j[170] = "p`\u0012;}X9\u007f\u001f>\u0002R`m\u00156U\u000119IZs\\ba\u000e>:Cod";
      j[171] = "\btT@lP\u0011*\u001f\u0005\u0005N\t\"@RR\u0019Sr\u001e>gA\u0003uM\u000e<\u0018Ts";
      j[172] = "\u001b\u0014.X\u0013+\u0013\u001f3YnuJ\u0012.E9\"\u0012Gq\u0012n+@\u001b;T^#K\u0006:";
      j[173] = "\u0002NbA|J\u0010\u0018?\u0016\u001eV\u001bOj\u001cI\u0001A\u00194pfT\u0016\u0013l\u0002t\u0002KD";
      j[174] = "\u001bn/%X!\u0019k>zP_Gi#\u007f^3u=f.\u0004e\"4atD.[f`$E_Co&c]>Fk/%9";
      j[175] = "VN%:\r%\u0010_89lƎl\u000422\u001d)\\\f9/\u001c";
      j[176] = "=l:\u0010\u00107\u007f\u007fz\u0018SZkmx1\b=oc^\u0016\u00051d\u0000f\u001a\u0007`m0=CPf\u0004";
      j[177] = "y=:\u0019Pn)~?I49%/?Hcn}~e\u00184j;#f@\r:x&6";
      j[178] = "c* 8Etdb'.\u0005\r˲\u0012go\u0005bdk`'\u0002t$";
      j[179] = "_orCm]F19\u0006\u0004HR(bZhz\u0006l8\u0006\u0004O^?8T4\u0014\u0007h>=fLTnk\r=\u0015\u0003h\u0002_eF\u0005=2\u0004<\u0011\u0003Tb\u0006tSV${X?\u0016?";
      j[180] = "A4\u001b\u0011/@A>\u001a\u0016t0\u0016jD\u00117n\u0011j^\u0015K\tBcC\u0000pM\u00125D\u001dK";
      j[181] = "fd\u0019D/\u0018 4\u0011\b!g>$6Rx\u0004>9\u001d|cg0n\u0013T.\u0000cd\u0018Y\u001f\u00064&\u000eQ~\u00030/H5";
      j[182] = "\u0003c\u000e-*b\u00031\u00111aZUb\u000e\u00037&[s\u0003Nh6EtBvle_n\nN";
      j[183] = "Jl|Dn\u001e\u0018m,E\u001f\u0002\u0017.w^s0Cj-\u0007'g@m'Vb\u000b\u001biy\u0002\u001f";
      j[184] = "\u0007OZ\u0003\u001dG\u0015\nZ\u0014 H\u0019\u0018@\u0004w\u001fGO\u0018hYC\u0018\u0011H\f^\u001f\u0000\u000e";
      j[185] = "\u0007\u0015rL\tSA\u0004oOhǭ=\boB\u0007OZV|\u0018\u0001";
      j[186] = "4&o_k\u0019r7r\\\nĶ\u000e2+Hk\u000e53xIe";
      j[187] = "|AMfu%,\u0002H6\u0011r SH7F%x\u0002\u0012d\u0011!>_\u0011?(q}ZA";
      j[188] = "N(Tx=v\u001d\"_u\ftLeU~`F\u0018&\n)0\u0011A\"EgeaX|\u000e\"\f";
      j[189] = "\r\"\u0015jx\u0011Vy\u0003<brUx\u0007]`\u0016Is{96B[c\u0017b2\u001c\u000f\u001e";
      j[190] = "-\u0011\u001b\u0018fr?GFO\u0004n4\u0010\u0013ES9nFL)|l9L\u0015[n:d\u001b";
      j[191] = "\u001a:%Y+\u0007\\+8ZJ\u001f {>K'\u000eO0`\tqv\u001b''X2\u0019Pye\u000eJ";
      j[192] = "\u0010iwQ\u0004\r\u0015*(\rbԷ)s$\u0015\u001e\bHv \u001cXl";
      j[193] = "vf+Sk_0w6P\nüL\u007fh\u00072\u0012unf\u0006t";
      j[194] = "Nqn*7\u0003F,erF^S4u*=3F.v(zAEvm$FRA0`*'WE9&N";
      j[195] = "H4|\u001cg&Mw#@\u0001\u038dqu{\u0011n:\u001d.\u007fO:G";
      j[196] = "\u0002/\u001bGee\nr\u0010\u001f\u0014\u0015!M(qS\u0013:^-#pm\u0014s\u0018\u0013x0\u001f+";
      j[197] = "lP\u0013a\u0000y2AMmx~=B\u00176\u0014Lo\u000fO`x&>\u0004\u0010/\u0011tmDHQ";
      j[198] = "\u001e^\\$\\\u001fK\u000fXbN`\u000bcO=C\u001eX_ScX\u0012'\u001eU8_\u001f\u001b\u0002\u000b#S`";
      j[199] = "y]\u0007!!z)\u001e\u0002qE-%O\u0002p\u0012z}\u001eX!E~;C[x|.xF\u000b";
      j[200] = "Ry^ NF\u0001sU-\u007fDP4_&\u0013v\u0004w\u0000~@!\rvT<\u000eX_w\u0004=\u007f";
      j[201] = "\u0016A9^\u000fq@\u0001;Z\u0003\u0016J\u0017@YKhDA!K\u000ehS";
      j[202] = "\u000bb\\'/oM2Tk!\u0010O![?c}h>K?cqU?79.qShPj$z^Y\u000elrpJbJ<$wWY\\l.~Qg\n2g/2";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4]);
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     j[var4] = var13;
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
               var12 = D(1388898447675203L, 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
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
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(1388898447675203L, 0L);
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
                     j[var4] = var19;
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
               var23 = D(1388898447675203L, 0L);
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
         if (var8 != 233 && var8 != 231 && var8 != 'I' && var8 != 165) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 216) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 242) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 233) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 231) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'I') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_724FD1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
