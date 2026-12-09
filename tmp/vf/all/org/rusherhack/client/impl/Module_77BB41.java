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
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.events.client.chat.EventChatMessage;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public final class Module_77BB41 extends ToggleableModule {
   private final StringSetting ɮ;
   private final BooleanSetting R;
   private final BooleanSetting Ɋ;
   private final BooleanSetting U;
   private final BooleanSetting ӹ;
   private final BooleanSetting Ǖ;
   private final BooleanSetting ɨ;
   private final StringSetting ɺ;
   private final String ª;
   private static final long a = C_D10D50.a(-2847178893936546279L, 6031838765031498584L, MethodHandles.lookup().lookupClass()).a(235487828315261L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[50];
   private static final String[] k = new String[50];

   public Module_77BB41() {
      long var1 = a ^ 101663682454173L;
      int var10008 = 4999;
      long var10009 = 841200962811847429L ^ var1;
      short var62 = 27407;
      long var10010 = 5105533914439064463L ^ var1;
      var10010 = -2018941786880059520L;
      super("ChatAppend", "Automatically adds text to your chat messages", ModuleCategory.CHAT);
      short var70 = 9351;
      long var10011 = 7462873226636481542L ^ var1;
      var10011 = -2019878727754743745L;
      short var79 = 10311;
      long var10012 = 8130194503646468288L ^ var1;
      var10012 = -2019391035070637144L;
      int var83 = 3 & 4;
      boolean var10014 = true;
      long var10013 = -2018875796920255829L;
      this.Ǖ = new BooleanSetting("Custom", "Enable the ability to use custom text", Boolean.valueOf((boolean)var83));
      short var63 = 17108;
      var10010 = 8709466723561779800L ^ var1;
      var10010 = -2019878727754743745L;
      short var73 = 28602;
      var10011 = 357196286116765490L ^ var1;
      this.ɺ = new StringSetting("Text", "rusherhack");
      var10008 = (short)12390;
      var10009 = 7095139959070671085L ^ var1;
      var10009 = -2019391035070637144L;
      short var66 = 17303;
      var10010 = 8832306213587858194L ^ var1;
      var10010 = -2019878727754743745L;
      int var76 = 3 & 4;
      boolean var84 = true;
      var10011 = -2018875796920255829L;
      this.ɨ = new BooleanSetting("Random", "Append a random number at the end of your message", Boolean.valueOf((boolean)var76));
      int var10007 = 3791;
      long var57 = 7061361225689497163L ^ var1;
      long var58 = -2019391035070637144L;
      var10008 = 5 >> 3;
      boolean var77 = true;
      var10009 = -2018875796920255829L;
      this.Ɋ = new BooleanSetting("Prefix", Boolean.valueOf((boolean)var10008));
      int var10006 = 13110;
      long var51 = 9125631871717393340L ^ var1;
      long var52 = -2019878727754743745L;
      var10007 = 4 ^ 5;
      int var68 = 4 ^ 5;
      long var60 = -2018875796920255829L;
      this.ӹ = new BooleanSetting("Suffix", Boolean.valueOf((boolean)var10007));
      int var10005 = 32332;
      long var47 = 230814653103738565L ^ var1;
      long var48 = -2019391035070637144L;
      var10006 = 3 ^ 3;
      boolean var61 = true;
      long var54 = -2018875796920255829L;
      this.R = new BooleanSetting("Between", Boolean.valueOf((boolean)var10006));
      short var10004 = 13699;
      long var27 = 6491980760871912704L ^ var1;
      long var28 = -2019878727754743745L;
      var10005 = 3 & 5;
      var10007 = 3 & 5;
      long var50 = -2018875796920255829L;
      this.U = new BooleanSetting("Separator", Boolean.valueOf((boolean)var10005));
      int var10003 = 22438;
      long var24 = 3116456546194302763L ^ var1;
      long var25 = -2019391035070637144L;
      long var30 = -2019878727754743745L;
      StringSetting var10001 = new StringSetting("Separator text", "|");
      long var11 = -2020803056163464774L;
      long var26 = -2020865840853910702L;
      BooleanSupplier var10002 = this.U::getValue;
      long var12 = -2020652184305540874L;
      this.ɮ = var10001.setVisibility(var10002);
      short var10 = 32410;
      long var13 = 7972539458841808404L ^ var1;
      this.ª = "ʳᵘˢʰᵉʳʰᵃᶜᵏ";
      long var4 = -2019619304272765136L;
      BooleanSetting var10000 = this.Ǖ;
      var10003 = 3 >> 1;
      Setting[] var5 = new Setting[3 >> 1];
      int var15 = 1;
      var15 = 2 & 5;
      int var31 = 1;
      long var32 = -2018794358480256370L;
      var5[var15] = this.ɺ;
      e<"è">(var10000, var5, -2020963837401062102L, var1);
      long var6 = -2020803056163464774L;
      var10000 = this.U;
      var15 = 5 >> 2;
      Setting[] var7 = new Setting[5 >> 2];
      int var18 = 1;
      var18 = 5 >> 3;
      var31 = (boolean)1;
      long var34 = -2019063348029318708L;
      var7[var18] = this.ɮ;
      e<"è">(var10000, var7, -2020963837401062102L, var1);
      int var8 = d<"h">(10531, 1796449971697118796L ^ var1);
      int var20 = 1;
      Setting[] var9 = new Setting[var8];
      var20 = (boolean)1;
      var20 = 3 >> 2;
      var31 = (boolean)1;
      long var36 = -2019619304272765136L;
      var9[var20] = this.Ǖ;
      var20 = 3 >> 1;
      var31 = 3 >> 1;
      long var38 = -2019159174872105710L;
      var9[var20] = this.ɨ;
      boolean var39 = true;
      long var40 = -2018961843241149560L;
      var9[2] = this.Ɋ;
      var39 = true;
      long var42 = -2019537848879927064L;
      var9[3] = this.ӹ;
      var39 = true;
      long var44 = -2018162123976229897L;
      var9[4] = this.R;
      var39 = true;
      long var46 = -2020803056163464774L;
      var9[5] = this.U;
      e<"è">(this, var9, -2019280226059609970L, var1);
   }

   private String ȶ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_77BB41.a J
      // 03: ldc2_w 119104529163217
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -2111008330369972293
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w -2110799730093597060
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/impl/Module_77BB41.Ǖ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1c: ldc2_w -2109698319556622520
      // 1f: lload 1
      // 20: pop2
      // 21: pop2
      // 22: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 25: checkcast java/lang/Boolean
      // 28: aload 3
      // 29: ifnonnull 79
      // 2c: ldc2_w -2109581891690039826
      // 2f: lload 1
      // 30: pop2
      // 31: pop2
      // 32: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 35: ifeq 6f
      // 38: goto 48
      // 3b: ldc2_w -2110499527394150379
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: checkcast net/minecraft/class_151
      // 44: invokestatic org/rusherhack/client/impl/Module_77BB41.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 47: athrow
      // 48: aload 0
      // 49: ldc2_w -2109939589325798462
      // 4c: lload 1
      // 4d: pop2
      // 4e: pop2
      // 4f: getfield org/rusherhack/client/impl/Module_77BB41.ɺ Lorg/rusherhack/core/setting/StringSetting;
      // 52: ldc2_w -2109698319556622520
      // 55: lload 1
      // 56: pop2
      // 57: pop2
      // 58: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 5b: checkcast java/lang/String
      // 5e: aload 0
      // 5f: goto 87
      // 62: ldc2_w -2110499527394150379
      // 65: lload 1
      // 66: pop2
      // 67: pop2
      // 68: checkcast net/minecraft/class_151
      // 6b: invokestatic org/rusherhack/client/impl/Module_77BB41.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6e: athrow
      // 6f: aload 0
      // 70: ldc2_w -2109864833458013666
      // 73: lload 1
      // 74: pop2
      // 75: pop2
      // 76: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 79: pop
      // 7a: sipush 30175
      // 7d: ldc2_w 5458600306693604380
      // 80: lload 1
      // 81: lxor
      // 82: pop2
      // 83: pop
      // 84: ldc "ʳᵘˢʰᵉʳʰᵃᶜᵏ"
      // 86: aload 0
      // 87: ldc2_w -2110304448683312034
      // 8a: lload 1
      // 8b: pop2
      // 8c: pop2
      // 8d: getfield org/rusherhack/client/impl/Module_77BB41.ɨ Lorg/rusherhack/core/setting/BooleanSetting;
      // 90: ldc2_w -2109698319556622520
      // 93: lload 1
      // 94: pop2
      // 95: pop2
      // 96: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 99: checkcast java/lang/Boolean
      // 9c: ldc2_w -2109581891690039826
      // 9f: lload 1
      // a0: pop2
      // a1: pop2
      // a2: invokevirtual java/lang/Boolean.booleanValue ()Z
      // a5: aload 3
      // a6: ifnonnull ec
      // a9: ifeq f4
      // ac: goto bc
      // af: ldc2_w -2110499527394150379
      // b2: lload 1
      // b3: pop2
      // b4: pop2
      // b5: checkcast net/minecraft/class_151
      // b8: invokestatic org/rusherhack/client/impl/Module_77BB41.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // bb: athrow
      // bc: new java/util/Random
      // bf: dup
      // c0: invokespecial java/util/Random.<init> ()V
      // c3: sipush 21455
      // c6: ldc2_w 8878090225205548525
      // c9: lload 1
      // ca: lxor
      // cb: invokedynamic h (IJ)I bsm=org/rusherhack/client/impl/Module_77BB41.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d0: bipush 1
      // d1: dup
      // d2: pop2
      // d3: ldc2_w -2111546930317740724
      // d6: lload 1
      // d7: pop2
      // d8: pop2
      // d9: invokevirtual java/util/Random.nextInt (I)I
      // dc: goto ec
      // df: ldc2_w -2110499527394150379
      // e2: lload 1
      // e3: pop2
      // e4: pop2
      // e5: checkcast net/minecraft/class_151
      // e8: invokestatic org/rusherhack/client/impl/Module_77BB41.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // eb: athrow
      // ec: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ " \u0001" ]
      // f1: goto f7
      // f4: ldc_w ""
      // f7: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // fc: areturn
   }

   @Subscribe
   private void Ą(EventChatMessage param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_77BB41.a J
      // 003: ldc2_w 17683225974108
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 1457281019264217398
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 1
      // 017: ldc2_w 1457817037464672397
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: invokevirtual org/rusherhack/client/api/events/client/chat/EventChatMessage.getMessage ()Ljava/lang/String;
      // 020: aload 4
      // 022: ifnonnull 06c
      // 025: ldc_w "1"
      // 028: ldc2_w 1457163995005545577
      // 02b: lload 2
      // 02c: pop2
      // 02d: pop2
      // 02e: checkcast java/lang/String
      // 031: pop
      // 032: ldc_w "#"
      // 035: ldc2_w 1456915141122296570
      // 038: lload 2
      // 039: pop2
      // 03a: pop2
      // 03b: checkcast java/lang/String
      // 03e: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 041: ifeq 062
      // 044: goto 054
      // 047: ldc2_w 1457059179155639960
      // 04a: lload 2
      // 04b: pop2
      // 04c: pop2
      // 04d: checkcast net/minecraft/class_151
      // 050: invokestatic org/rusherhack/client/impl/Module_77BB41.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 053: athrow
      // 054: return
      // 055: ldc2_w 1457059179155639960
      // 058: lload 2
      // 059: pop2
      // 05a: pop2
      // 05b: checkcast net/minecraft/class_151
      // 05e: invokestatic org/rusherhack/client/impl/Module_77BB41.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 061: athrow
      // 062: aload 1
      // 063: ldc2_w 1457817037464672397
      // 066: lload 2
      // 067: pop2
      // 068: pop2
      // 069: invokevirtual org/rusherhack/client/api/events/client/chat/EventChatMessage.getMessage ()Ljava/lang/String;
      // 06c: astore 0
      // 06d: aload 5
      // 06f: ldc2_w 1456323152208506491
      // 072: lload 2
      // 073: pop2
      // 074: pop2
      // 075: getfield org/rusherhack/client/impl/Module_77BB41.U Lorg/rusherhack/core/setting/BooleanSetting;
      // 078: ldc2_w 1456251234680254917
      // 07b: lload 2
      // 07c: pop2
      // 07d: pop2
      // 07e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 081: checkcast java/lang/Boolean
      // 084: aload 4
      // 086: ifnonnull 0c9
      // 089: ldc2_w 1455856973889536867
      // 08c: lload 2
      // 08d: pop2
      // 08e: pop2
      // 08f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 092: ifeq 0dd
      // 095: goto 0a5
      // 098: ldc2_w 1457059179155639960
      // 09b: lload 2
      // 09c: pop2
      // 09d: pop2
      // 09e: checkcast net/minecraft/class_151
      // 0a1: invokestatic org/rusherhack/client/impl/Module_77BB41.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a4: athrow
      // 0a5: aload 5
      // 0a7: ldc2_w 1457922689749052941
      // 0aa: lload 2
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: getfield org/rusherhack/client/impl/Module_77BB41.ɮ Lorg/rusherhack/core/setting/StringSetting;
      // 0b0: ldc2_w 1456251234680254917
      // 0b3: lload 2
      // 0b4: pop2
      // 0b5: pop2
      // 0b6: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0b9: goto 0c9
      // 0bc: ldc2_w 1457059179155639960
      // 0bf: lload 2
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: checkcast net/minecraft/class_151
      // 0c5: invokestatic org/rusherhack/client/impl/Module_77BB41.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c8: athrow
      // 0c9: checkcast java/lang/String
      // 0cc: ldc2_w 1457234363195147105
      // 0cf: lload 2
      // 0d0: pop2
      // 0d1: pop2
      // 0d2: invokevirtual java/lang/String.trim ()Ljava/lang/String;
      // 0d5: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ " \u0001 " ]
      // 0da: goto 0ed
      // 0dd: ldc_w "\t"
      // 0e0: ldc2_w 1456561110735222782
      // 0e3: lload 2
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: checkcast java/lang/String
      // 0e9: pop
      // 0ea: ldc_w " "
      // 0ed: astore 6
      // 0ef: aload 5
      // 0f1: ldc2_w 1458955580872150070
      // 0f4: lload 2
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: getfield org/rusherhack/client/impl/Module_77BB41.R Lorg/rusherhack/core/setting/BooleanSetting;
      // 0fa: ldc2_w 1456251234680254917
      // 0fd: lload 2
      // 0fe: pop2
      // 0ff: pop2
      // 100: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 103: checkcast java/lang/Boolean
      // 106: ldc2_w 1455856973889536867
      // 109: lload 2
      // 10a: pop2
      // 10b: pop2
      // 10c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 10f: aload 4
      // 111: ifnonnull 17b
      // 114: ifeq 15b
      // 117: goto 127
      // 11a: ldc2_w 1457059179155639960
      // 11d: lload 2
      // 11e: pop2
      // 11f: pop2
      // 120: checkcast net/minecraft/class_151
      // 123: invokestatic org/rusherhack/client/impl/Module_77BB41.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 126: athrow
      // 127: aload 0
      // 128: ldc_w "2"
      // 12b: ldc2_w 1457163995005545577
      // 12e: lload 2
      // 12f: pop2
      // 130: pop2
      // 131: checkcast java/lang/String
      // 134: pop
      // 135: ldc_w " "
      // 138: aload 5
      // 13a: ldc2_w 1455953994308319982
      // 13d: lload 2
      // 13e: pop2
      // 13f: pop2
      // 140: invokevirtual org/rusherhack/client/impl/Module_77BB41.ȶ ()Ljava/lang/String;
      // 143: aload 6
      // 145: dup_x1
      // 146: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 14b: ldc2_w 1456008047830897156
      // 14e: lload 2
      // 14f: pop2
      // 150: pop2
      // 151: checkcast java/lang/CharSequence
      // 154: checkcast java/lang/CharSequence
      // 157: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 15a: astore 0
      // 15b: aload 5
      // 15d: ldc2_w 1457609945779399753
      // 160: lload 2
      // 161: pop2
      // 162: pop2
      // 163: getfield org/rusherhack/client/impl/Module_77BB41.Ɋ Lorg/rusherhack/core/setting/BooleanSetting;
      // 166: ldc2_w 1456251234680254917
      // 169: lload 2
      // 16a: pop2
      // 16b: pop2
      // 16c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 16f: checkcast java/lang/Boolean
      // 172: ldc2_w 1455856973889536867
      // 175: lload 2
      // 176: pop2
      // 177: pop2
      // 178: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 17b: aload 4
      // 17d: ifnonnull 1c7
      // 180: ifeq 1a7
      // 183: goto 193
      // 186: ldc2_w 1457059179155639960
      // 189: lload 2
      // 18a: pop2
      // 18b: pop2
      // 18c: checkcast net/minecraft/class_151
      // 18f: invokestatic org/rusherhack/client/impl/Module_77BB41.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 192: athrow
      // 193: aload 5
      // 195: ldc2_w 1455953994308319982
      // 198: lload 2
      // 199: pop2
      // 19a: pop2
      // 19b: invokevirtual org/rusherhack/client/impl/Module_77BB41.ȶ ()Ljava/lang/String;
      // 19e: aload 6
      // 1a0: aload 0
      // 1a1: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 1a6: astore 0
      // 1a7: aload 5
      // 1a9: ldc2_w 1457025966517045033
      // 1ac: lload 2
      // 1ad: pop2
      // 1ae: pop2
      // 1af: getfield org/rusherhack/client/impl/Module_77BB41.ӹ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1b2: ldc2_w 1456251234680254917
      // 1b5: lload 2
      // 1b6: pop2
      // 1b7: pop2
      // 1b8: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1bb: checkcast java/lang/Boolean
      // 1be: ldc2_w 1455856973889536867
      // 1c1: lload 2
      // 1c2: pop2
      // 1c3: pop2
      // 1c4: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1c7: ifeq 1de
      // 1ca: aload 0
      // 1cb: aload 6
      // 1cd: aload 5
      // 1cf: ldc2_w 1455953994308319982
      // 1d2: lload 2
      // 1d3: pop2
      // 1d4: pop2
      // 1d5: invokevirtual org/rusherhack/client/impl/Module_77BB41.ȶ ()Ljava/lang/String;
      // 1d8: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 1dd: astore 0
      // 1de: aload 1
      // 1df: aload 0
      // 1e0: ldc2_w 1457417376219788929
      // 1e3: lload 2
      // 1e4: pop2
      // 1e5: pop2
      // 1e6: checkcast java/lang/String
      // 1e9: invokevirtual org/rusherhack/client/api/events/client/chat/EventChatMessage.setMessage (Ljava/lang/String;)V
      // 1ec: return
   }

   static {
      b();
      long var11 = a ^ 128214539931731L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[15];
      int var18 = 0;
      String var17 = "aÙú\u0012\u0093%uì×\u001aªq\u0093%0^ fý=IF\u001c7\u0081¨Ý\u000f\u000b$ÀÄ=Ý\u0085XÊëq Ù\u0095ñT\u008c\u0015\u0081\u009f\u0087\u0010î\u0095íªJ¤®\u0011\u0081µð°xN\u0080~\u0010k«\u001d\u0091\u0016âo\u0080\u0091Â]\u009aÖ¡r\f ó=jª¬ÁØ±×óá|ß\u0094§ëã/Ðp\u0005\u0014tXÓçÁ¹\u0012ý8ª\u0010\u0000Ü\nyP0Jõ@U\u0090T\u001f\u0010¤ß8®&\u009eêTà\u000ey[¸ÈV\u0001\u0001þâXè§¬´LS\u0001\u0083ÙÏßì8:ª\u0002ËgÛÑ¢d\u0012Ï\u00ad5uÆ1§²ßûÃ¯j_¶?8\u009c\\¿\u0084øQmçL¨°Â½\u001a\u001a@ÃÎ\u0088üÒxJ»H\u0097í\u009b\u0015ÊïqvAß\u009a\u0094\nx6±³HVO\u001fÀ¡3w\u000f'\u001a\u0084Í>\u0010Çì'îCÆôSí\u0011í\u0095\u0092ÖSvP\u001aS\u0013Ã~³§\u0005\u0017>j\u0094\"\u009cr\u001fí\u0088´Ê3\u007fô£ß`Sî!Fôþ£ñPµµ\u0018¾.à/q\u000es\u008aK\u009e\u00171\u0011×0c¶ÜcÛðÝÀáß8¾j¿Òìp\u000f2!\"M\u0006qÜ), @\u0086Å¹.@Ø\u000f\u0001âä:\u0003\u007fvóþzT{\u0085¹\u00815\r¾lôñÁþ\u008a ¬r!\u0018æ[EÒ&\r~\b\u0095ø$\tTRX¡*\u0011\u009e¬'ØÚE¥¥.¾X~ø\u0094´EÜdT\u0093K!\u0099\u0098²\u0083\u0011X\u001bV½Az\u0007n\u008dOå\u009dF\u0011<v\u009c\u001bÃúiÅÌU¾?w´õ´XI\u000f\u009cëA§?\u009fÐÜ<\u001b[yY\u0082¦§\u0099\u000f÷èuN¹v\u009d\u009dïáþ&ýmÙq\u0004\u008fgá\u0017";
      int var19 = "aÙú\u0012\u0093%uì×\u001aªq\u0093%0^ fý=IF\u001c7\u0081¨Ý\u000f\u000b$ÀÄ=Ý\u0085XÊëq Ù\u0095ñT\u008c\u0015\u0081\u009f\u0087\u0010î\u0095íªJ¤®\u0011\u0081µð°xN\u0080~\u0010k«\u001d\u0091\u0016âo\u0080\u0091Â]\u009aÖ¡r\f ó=jª¬ÁØ±×óá|ß\u0094§ëã/Ðp\u0005\u0014tXÓçÁ¹\u0012ý8ª\u0010\u0000Ü\nyP0Jõ@U\u0090T\u001f\u0010¤ß8®&\u009eêTà\u000ey[¸ÈV\u0001\u0001þâXè§¬´LS\u0001\u0083ÙÏßì8:ª\u0002ËgÛÑ¢d\u0012Ï\u00ad5uÆ1§²ßûÃ¯j_¶?8\u009c\\¿\u0084øQmçL¨°Â½\u001a\u001a@ÃÎ\u0088üÒxJ»H\u0097í\u009b\u0015ÊïqvAß\u009a\u0094\nx6±³HVO\u001fÀ¡3w\u000f'\u001a\u0084Í>\u0010Çì'îCÆôSí\u0011í\u0095\u0092ÖSvP\u001aS\u0013Ã~³§\u0005\u0017>j\u0094\"\u009cr\u001fí\u0088´Ê3\u007fô£ß`Sî!Fôþ£ñPµµ\u0018¾.à/q\u000es\u008aK\u009e\u00171\u0011×0c¶ÜcÛðÝÀáß8¾j¿Òìp\u000f2!\"M\u0006qÜ), @\u0086Å¹.@Ø\u000f\u0001âä:\u0003\u007fvóþzT{\u0085¹\u00815\r¾lôñÁþ\u008a ¬r!\u0018æ[EÒ&\r~\b\u0095ø$\tTRX¡*\u0011\u009e¬'ØÚE¥¥.¾X~ø\u0094´EÜdT\u0093K!\u0099\u0098²\u0083\u0011X\u001bV½Az\u0007n\u008dOå\u009dF\u0011<v\u009c\u001bÃúiÅÌU¾?w´õ´XI\u000f\u009cëA§?\u009fÐÜ<\u001b[yY\u0082¦§\u0099\u000f÷èuN¹v\u009d\u009dïáþ&ýmÙq\u0004\u008fgá\u0017"
         .length();
      char var16 = 16;
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     b = var20;
                     c = new String[15];
                     i = new HashMap(13);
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
                     String var4 = "K!ªv\u0000ô7¹\u0093\u0016 \u0005\u0095×GM";
                     int var5 = "K!ªv\u0000ô7¹\u0093\u0016 \u0005\u0095×GM".length();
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

                     f = var6;
                     g = new Integer[2];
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

                  var17 = "\u0006fC`µ\\Oûå0N\u001d0\u0001¤28\u0091/8¡Zzi/=¥\u009a\f\u008cq?ø^=?Oz÷6kÚ½¢]\u0084\u008b\u0001Õü\u0099!tÇ¿&ëÆ\u008bÎa\u000b+\u00ad\u008c)Þ\u001fÈfÄõ#";
                  var19 = "\u0006fC`µ\\Oûå0N\u001d0\u0001¤28\u0091/8¡Zzi/=¥\u009a\f\u008cq?ø^=?Oz÷6kÚ½¢]\u0084\u008b\u0001Õü\u0099!tÇ¿&ëÆ\u008bÎa\u000b+\u00ad\u008c)Þ\u001fÈfÄõ#"
                     .length();
                  var16 = 16;
                  var23 = -1;
            }

            var24 = var17.substring(++var23, var23 + var16);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 4987;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_77BB41", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_77BB41" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 9373;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_77BB41", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_77BB41" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 6;
               case 1 -> 13;
               case 2 -> 34;
               case 3 -> 47;
               case 4 -> 41;
               case 5 -> 21;
               case 6 -> 40;
               case 7 -> 11;
               case 8 -> 32;
               case 9 -> 20;
               case 10 -> 1;
               case 11 -> 19;
               case 12 -> 3;
               case 13 -> 61;
               case 14 -> 23;
               case 15 -> 2;
               case 16 -> 54;
               case 17 -> 52;
               case 18 -> 0;
               case 19 -> 59;
               case 20 -> 62;
               case 21 -> 39;
               case 22 -> 43;
               case 23 -> 16;
               case 24 -> 63;
               case 25 -> 35;
               case 26 -> 45;
               case 27 -> 60;
               case 28 -> 33;
               case 29 -> 25;
               case 30 -> 58;
               case 31 -> 12;
               case 32 -> 30;
               case 33 -> 14;
               case 34 -> 28;
               case 35 -> 15;
               case 36 -> 38;
               case 37 -> 42;
               case 38 -> 57;
               case 39 -> 5;
               case 40 -> 7;
               case 41 -> 46;
               case 42 -> 36;
               case 43 -> 18;
               case 44 -> 44;
               case 45 -> 22;
               case 46 -> 56;
               case 47 -> 31;
               case 48 -> 17;
               case 49 -> 37;
               case 50 -> 9;
               case 51 -> 53;
               case 52 -> 8;
               case 53 -> 27;
               case 54 -> 50;
               case 55 -> 4;
               case 56 -> 48;
               case 57 -> 29;
               case 58 -> 55;
               case 59 -> 10;
               case 60 -> 26;
               case 61 -> 24;
               case 62 -> 51;
               default -> 49;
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
      j[0] = "\tM;' 9\u0015W9{:-\u0005Trj=>\u0003\u0011)}; \u0015\u0011\fh;>";
      j[1] = "|\u000e\u0011yKSw\u0001\u000066Kd\u0006\t\u007f";
      j[2] = "zli\u001b\u001e9fvkG\u0004-vu V\u0000%ppz\u001b\r<|0hP\r8`lk\u001b\u0001#qkbPB\u0001zz{Y\t\u000ftjkR\u0003>l";
      j[3] = "y`` =4ezb|' uy)m 3s<tk;5\u007f|` \u001c$bfn`(";
      j[4] = "F\u000b\u001cN>`o2\u0000T<<u&\u0010Ww-r5\u0016\u0012*+i3\u001aR>`N\"\u0007H0 z|";
      j[5] = void.class;
      k[5] = "java/lang/Void";
      j[6] = "\u001b,P=zs\u0005$Jr\u001bd\u001b(E('";
      j[7] = "E\u000e5\n3.N\u0001$ER E\n \u001f";
      j[8] = " \\\u001e\tRb<F\u001cUHv,EWDL~*@\r\tIz?BWŸ";
      j[9] = "+l4D_\u00077v6\u0018E\u0013'u}\tB\u0000!0 \u000fY\u0006-p4Do\u001d+r6\u000bC!!j'\u0003C\u0015";
      j[10] = "&lMS\"t-c\\\u001cNw#a^Sb";
      j[11] = boolean.class;
      k[11] = "java/lang/Boolean";
      j[12] = "L\\\u00168\u001a&PF\u0014d\u00002@E_u\u0007!F\u0000\u0002s\u001c'J@\u00168;'QG\u001fq;6WZ\u0018x\u000f";
      j[13] = "H]oCZgVUu\f\u0012gL_mK\u001b|\f~vM\u0018wCRJW\u0004bNU|P";
      j[14] = "5\u0018?P\u0012s)\u0002=\f\bg9\u0001v\u001d\fo?\u0004,P\u0001v3D>\u001b\u0001r/\u0018=P\ri>\u001f4\u001bNK5\u000e-\u0012\u0005";
      j[15] = "k5d,\u0007&B\fx6\u0005zX\u0018h5Nk_\u000bnp\u0013mD\rb0\u0007&c\u001c\u007f*\tfWB";
      j[16] = "\u0005N^B)Y\u0019T\\\u001e3M\tW\u0017\u000f4^\u000f\u0012Z\u00036A\u000bR]B>T\tYI\u00182C\u0004O\u0017/4A\u0007]W\b\u001eT\tYI\u00182C\u0004";
      j[17] = "&Z^\u0017Ws:@\\KMg*C\u0017ZIo,FM\u0017Lk9D\u0017Ȑ";
      j[18] = "('\u001d/.x('\ns\"w2l\nm\"b5\u001dX4r";
      j[19] = "3C(wC6-K28?\"7F1{";
      j[20] = int.class;
      k[20] = "java/lang/Integer";
      j[21] = ";\\\u0004p\b\u0014'F\u0006,\u0012\u00007EM=\u0016\b1@\u0017p\u001b\u0011=\u0000\u0006(\u001f\u000f ]M=\u0016\b1@\u0017p\u0019\t5ZM\u001b\f\u0004:Z 6\u001b\u0015\u0019K\u0010-\u001b\u00061";
      j[22] = "<RdJ\u000bv7]u\u0005fr7AANTo3]qN";
      j[23] = "n\t\u0005M`r0\t\u0005$6\u0010fQZHg,'\f\bM\u001a)e\u0004YY&h8V\\$";
      j[24] = "\u000ejDm\n>_4M q%X=u,\u001b\u0017Y-R0\u0017#OQG4\u000fpI0L5\u0010&4m\u0015 \u0013)[(N1LL";
      j[25] = "\rx+\u001f\u0002RP9aF~\u0017\\1'B\u0004\u0000w/<e\u0003\tUHgAC\u0010Uu'\u0018\u0007\u00171u8\u001e\u0003\t\f5aZ\u0004m";
      j[26] = "Y\u001dEh)h\u0000L\u0005uBKg\u0018\fk8k\u001e@\u0019z0";
      j[27] = "\u0019\u0004#9C!HZ*t8<NC\u0017l\\.N?tg\u0005.G\u00024>A)#";
      j[28] = "KJX\u007f&$\u001cJCx_&\u0016S}`$<\u0011NG`#,{\u001eAz$$@\u0013\\q1]KJX\u007f&$\u001cJCx_";
      j[29] = "i=L\u0017\u0016!1=\u001e\u0006{w18B\u0014\u0012{\b6B\u0004\u0016\u001di.Z\u0004\u0010%05WG{";
      j[30] = "'Q\u000bB\u0003\u0015f\fYG~Ss\u0013\u0000G\u0015D\u001e\u0005\u001cS\u0012To\u0019_\u0013\u0007)p\u0013\u0019B\u0003XlPYW~\u0010$\u0004\bSBQyV\r.";
      j[31] = "B\u001cTV#6\u001bM\u0014KHɶ|\u001e_U$5@_\u0002\u0007!H";
      j[32] = "G|SrS\\V(\u0015gk\u001bCzOc\u0017\fTNCd\u0017\u0000HzU\u0018\u0002\u0004P)Sy\t\u0005O\u007f.$P\u0010LpAa\u000b\u0001\u0013\u0015";
      j[33] = "u\u0006k\u0002\u0007i\u007f\b \u0010mmu\u0004_\u0005\u0016yq\u0017whT8w\u0014gT\u0015e%\u0011\u001a";
      j[34] = "i):A}70xz\\\u0016ȩW,sBl4.tfSd";
      j[35] = "\u0012&U\u00104WKw\u0015\r_ɏ,-\u0001\u0007!PUz\u0001\u001c&";
      j[36] = "\u001bZw5-.B\u000b7(FȒ%_>6<-\\\u0007+'4";
      j[37] = "L\u0007(e\u001f]L\u001c}o&{5,LT\u001fRMT)9\u001fI\u0018^";
      j[38] = " #v\"v\u000ex#$3\u001bLv%a!\\\\\u001f~m0fY''v=%2 #v\"v\u000ex#$3\u001b";
      j[39] = "l\u001b2FK\u00145Jr[ ȘR\u0010fQ^\u0013+GfJY";
      j[40] = "\u0011? <{2\u0017od5@jz:#7,vF{~e)\u000b";
      j[41] = "uMV'\u0005 4\u0010\u0004\"x`6\u0016\\KA&#\u001bDw\u0000{q\u001e9";
      j[42] = "^d\u0003qo\u0019TjHc\u0005\t^f7v~\tZu\u001f\u001b<H\\v\u000f'}\u0015\u000esr'>\u0003Q\u007f\u001dbe\u0012\u000e\u001a";
      j[43] = "kw\u0017X*d2&WEAǇUr^[;g,*KJ3";
      j[44] = "hI~6rs1\u0018>+\u0019ӼVL75cp/\u0014\"$k";
      j[45] = "\u001ag?\u001di\u001c[:m\u0018\u0014[_4*\ro\u007fB!0q-\u001aL1-MlG\u001e4PNe\\^6h\u0017~Q\u001d]";
      j[46] = ">yLJ3P+}JAB\u0010T$\fT.AheQ\u0006+<m'YW?\u0000,z\u000bRB";
      j[47] = "$W'[xg}\u0006gF\u0013p\u001a\u0000*\\m&b\roG.\u0019vP}I,a{\u0015f\n\u0013";
      j[48] = "g\u0005\u0013zNt>TSg%PY\u0000Zy_w XOhW";
      j[49] = "[@Xr]D[O\\*'\u001cZ^JZA\u00067CXg\\KN\u001e\u0006dAzZ@J`\u0016\u0003\u0007\u001eI}'";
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
               var12 = D(561859275466611L, 0L);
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
               var23 = D(561859275466611L, 0L);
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
               var23 = D(561859275466611L, 0L);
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
         if (var8 != 252 && var8 != 216 && var8 != 220 && var8 != 164) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 232) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'x') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 252) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 216) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 220) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_77BB41" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
