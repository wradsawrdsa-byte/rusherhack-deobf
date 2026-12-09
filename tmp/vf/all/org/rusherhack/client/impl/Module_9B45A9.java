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
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_315;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.events.game.C_E8E57D;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_9B45A9 extends ToggleableModule {
   private final EnumSetting<Enum_B584D1> Ş;
   private final BooleanSetting ϣ;
   private final BooleanSetting ʲ;
   private final BooleanSetting Ӏ;
   private final Animation ť;
   public static Module_9B45A9 ˡ;
   private final BooleanSetting Ƃ;
   private final NumberSetting<Float> D;
   private float р;
   private boolean Ѓ;
   private static final long a = C_D10D50.a(-6340234405868511226L, -2745424225539259176L, MethodHandles.lookup().lookupClass()).a(95685012783511L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long f;
   private static final long g;
   private static final Object[] i = new Object[86];
   private static final String[] j = new String[86];

   public float Ҩ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_9B45A9.a J
      // 003: ldc2_w 138999268885714
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: ldc2_w -6086429118331470141
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 014: aload 4
      // 016: ldc2_w -6085235097152608393
      // 019: lload 1
      // 01a: pop2
      // 01b: pop2
      // 01c: getfield org/rusherhack/client/impl/Module_9B45A9.D Lorg/rusherhack/core/setting/NumberSetting;
      // 01f: ldc2_w -6083687012643099700
      // 022: lload 1
      // 023: pop2
      // 024: pop2
      // 025: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 028: checkcast java/lang/Float
      // 02b: ldc2_w -6085619964972442954
      // 02e: lload 1
      // 02f: pop2
      // 030: pop2
      // 031: invokevirtual java/lang/Float.floatValue ()F
      // 034: fstore 0
      // 035: astore 3
      // 036: aload 4
      // 038: ldc2_w -6085720879496291896
      // 03b: lload 1
      // 03c: pop2
      // 03d: pop2
      // 03e: getfield org/rusherhack/client/impl/Module_9B45A9.Ӏ Lorg/rusherhack/core/setting/BooleanSetting;
      // 041: ldc2_w -6083687012643099700
      // 044: lload 1
      // 045: pop2
      // 046: pop2
      // 047: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 04a: checkcast java/lang/Boolean
      // 04d: ldc2_w -6083178551420402355
      // 050: lload 1
      // 051: pop2
      // 052: pop2
      // 053: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 056: aload 3
      // 057: ifnull 0f8
      // 05a: ifeq 0ed
      // 05d: goto 06d
      // 060: ldc2_w -6082135104163504306
      // 063: lload 1
      // 064: pop2
      // 065: pop2
      // 066: checkcast net/minecraft/class_151
      // 069: invokestatic org/rusherhack/client/impl/Module_9B45A9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06c: athrow
      // 06d: aload 4
      // 06f: ldc2_w -6085907198975676297
      // 072: lload 1
      // 073: pop2
      // 074: pop2
      // 075: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 078: aload 3
      // 079: ifnull 0f8
      // 07c: goto 08c
      // 07f: ldc2_w -6082135104163504306
      // 082: lload 1
      // 083: pop2
      // 084: pop2
      // 085: checkcast net/minecraft/class_151
      // 088: invokestatic org/rusherhack/client/impl/Module_9B45A9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08b: athrow
      // 08c: ifeq 0ed
      // 08f: goto 09f
      // 092: ldc2_w -6082135104163504306
      // 095: lload 1
      // 096: pop2
      // 097: pop2
      // 098: checkcast net/minecraft/class_151
      // 09b: invokestatic org/rusherhack/client/impl/Module_9B45A9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09e: athrow
      // 09f: fload 0
      // 0a0: fconst_1
      // 0a1: fcmpl
      // 0a2: aload 3
      // 0a3: ifnull 0f8
      // 0a6: goto 0b6
      // 0a9: ldc2_w -6082135104163504306
      // 0ac: lload 1
      // 0ad: pop2
      // 0ae: pop2
      // 0af: checkcast net/minecraft/class_151
      // 0b2: invokestatic org/rusherhack/client/impl/Module_9B45A9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b5: athrow
      // 0b6: ifle 0ed
      // 0b9: goto 0c9
      // 0bc: ldc2_w -6082135104163504306
      // 0bf: lload 1
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: checkcast net/minecraft/class_151
      // 0c5: invokestatic org/rusherhack/client/impl/Module_9B45A9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c8: athrow
      // 0c9: fload 0
      // 0ca: aload 4
      // 0cc: ldc2_w -6086079064774333478
      // 0cf: lload 1
      // 0d0: pop2
      // 0d1: pop2
      // 0d2: getfield org/rusherhack/client/impl/Module_9B45A9.ť Lorg/rusherhack/core/animation/Animation;
      // 0d5: ldc2_w -6082183614533540825
      // 0d8: lload 1
      // 0d9: pop2
      // 0da: pop2
      // 0db: invokevirtual org/rusherhack/core/animation/Animation.get ()D
      // 0de: d2f
      // 0df: fmul
      // 0e0: dup
      // 0e1: fstore 0
      // 0e2: fconst_1
      // 0e3: ldc2_w -6086323446646215912
      // 0e6: lload 1
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: invokestatic java/lang/Math.max (FF)F
      // 0ec: freturn
      // 0ed: aload 4
      // 0ef: ldc2_w -6085907198975676297
      // 0f2: lload 1
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 0f8: ifeq 10a
      // 0fb: fload 0
      // 0fc: freturn
      // 0fd: ldc2_w -6082135104163504306
      // 100: lload 1
      // 101: pop2
      // 102: pop2
      // 103: checkcast net/minecraft/class_151
      // 106: invokestatic org/rusherhack/client/impl/Module_9B45A9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 109: athrow
      // 10a: fconst_1
      // 10b: freturn
   }

   @Override
   public void onEnable() {
      long var1 = a ^ 57185814096945L;
      long var10003 = -4365486399147326663L;
      var10003 = -4363458323130543107L;
      Animation var10002 = this.ť.restart();
      var10003 = -4362767685865428331L;
      var10002.play();
      long var5 = -4364079837987221612L;
      long var6 = -4363657580499090641L;
      Float var10001 = this.D.getValue();
      long var7 = -4366025935072021931L;
      float var3 = var10001;
      long var8 = -4361949599751235888L;
      this.р = var3;
      long var4 = -4364225435140120706L;
      long var9 = -4365433613639512469L;
      long var10 = -4363906200338283420L;
      long var11 = -4362289327630089785L;
      this.Ѓ = Globals.mc.field_1690.field_1914;
   }

   @Subscribe
   private void Ġ(C_E8E57D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_9B45A9.a J
      // 03: ldc2_w 3169336764885
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 5084516135286133700
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: aload 4
      // 1a: ifnull 5f
      // 1d: ldc2_w 5083804668739834272
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: getfield org/rusherhack/client/impl/Module_9B45A9.Ƃ Lorg/rusherhack/core/setting/BooleanSetting;
      // 26: ldc2_w 5086000421180982987
      // 29: lload 2
      // 2a: pop2
      // 2b: pop2
      // 2c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2f: checkcast java/lang/Boolean
      // 32: ldc2_w 5085489616836175946
      // 35: lload 2
      // 36: pop2
      // 37: pop2
      // 38: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 3b: ifeq fa
      // 3e: goto 4e
      // 41: ldc2_w 5084729809219383881
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: checkcast net/minecraft/class_151
      // 4a: invokestatic org/rusherhack/client/impl/Module_9B45A9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4d: athrow
      // 4e: aload 1
      // 4f: goto 5f
      // 52: ldc2_w 5084729809219383881
      // 55: lload 2
      // 56: pop2
      // 57: pop2
      // 58: checkcast net/minecraft/class_151
      // 5b: invokestatic org/rusherhack/client/impl/Module_9B45A9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5e: athrow
      // 5f: dup
      // 60: ldc2_w 5083326346529098352
      // 63: lload 2
      // 64: pop2
      // 65: pop2
      // 66: getfield org/rusherhack/client/impl/Module_9B45A9.D Lorg/rusherhack/core/setting/NumberSetting;
      // 69: swap
      // 6a: ldc2_w 5083326346529098352
      // 6d: lload 2
      // 6e: pop2
      // 6f: pop2
      // 70: getfield org/rusherhack/client/impl/Module_9B45A9.D Lorg/rusherhack/core/setting/NumberSetting;
      // 73: ldc2_w 5086000421180982987
      // 76: lload 2
      // 77: pop2
      // 78: pop2
      // 79: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 7c: checkcast java/lang/Float
      // 7f: ldc2_w 5083706807527946161
      // 82: lload 2
      // 83: pop2
      // 84: pop2
      // 85: invokevirtual java/lang/Float.floatValue ()F
      // 88: f2d
      // 89: aload 0
      // 8a: ldc2_w 5082883880256446381
      // 8d: lload 2
      // 8e: pop2
      // 8f: pop2
      // 90: invokevirtual org/rusherhack/client/impl/events/game/C_E8E57D.Қ ()D
      // 93: ldc2_w 2.0
      // 96: ddiv
      // 97: dadd
      // 98: aload 1
      // 99: ldc2_w 5083326346529098352
      // 9c: lload 2
      // 9d: pop2
      // 9e: pop2
      // 9f: getfield org/rusherhack/client/impl/Module_9B45A9.D Lorg/rusherhack/core/setting/NumberSetting;
      // a2: ldc2_w 5086434760625537161
      // a5: lload 2
      // a6: pop2
      // a7: pop2
      // a8: invokevirtual org/rusherhack/core/setting/NumberSetting.getMinimum ()Ljava/lang/Number;
      // ab: checkcast java/lang/Float
      // ae: ldc2_w 5083706807527946161
      // b1: lload 2
      // b2: pop2
      // b3: pop2
      // b4: invokevirtual java/lang/Float.floatValue ()F
      // b7: f2d
      // b8: aload 1
      // b9: ldc2_w 5083326346529098352
      // bc: lload 2
      // bd: pop2
      // be: pop2
      // bf: getfield org/rusherhack/client/impl/Module_9B45A9.D Lorg/rusherhack/core/setting/NumberSetting;
      // c2: ldc2_w 5084409754068351277
      // c5: lload 2
      // c6: pop2
      // c7: pop2
      // c8: invokevirtual org/rusherhack/core/setting/NumberSetting.getMaximum ()Ljava/lang/Number;
      // cb: checkcast java/lang/Float
      // ce: ldc2_w 5083706807527946161
      // d1: lload 2
      // d2: pop2
      // d3: pop2
      // d4: invokevirtual java/lang/Float.floatValue ()F
      // d7: f2d
      // d8: ldc2_w 5085750410969081827
      // db: lload 2
      // dc: pop2
      // dd: pop2
      // de: invokestatic org/rusherhack/core/utils/MathUtils.clamp (DDD)D
      // e1: ldc2_w 5085010279179974184
      // e4: lload 2
      // e5: pop2
      // e6: pop2
      // e7: invokevirtual org/rusherhack/core/setting/NumberSetting.setValue (D)V
      // ea: aload 0
      // eb: bipush 2
      // ec: bipush 3
      // ed: ixor
      // ee: dup
      // ef: dup
      // f0: pop2
      // f1: ldc2_w 5085313085277227173
      // f4: lload 2
      // f5: pop2
      // f6: pop2
      // f7: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // fa: return
   }

   @Subscribe
   private void Ÿ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_9B45A9.a J
      // 003: ldc2_w 64364915158227
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: aload 1
      // 00a: astore 0
      // 00b: astore 1
      // 00c: ldc2_w 254994439711135426
      // 00f: lload 2
      // 010: pop2
      // 011: pop2
      // 012: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 015: ldc2_w 255942220911882458
      // 018: lload 2
      // 019: pop2
      // 01a: pop2
      // 01b: getstatic org/rusherhack/client/џ.π Lorg/rusherhack/client/џ;
      // 01e: ldc2_w 258676020901762503
      // 021: lload 2
      // 022: invokedynamic ÿ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_2EDE41; bsm=org/rusherhack/client/impl/Module_9B45A9.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: ldc2_w 257691205985954189
      // 02a: lload 2
      // 02b: pop2
      // 02c: pop2
      // 02d: invokevirtual org/rusherhack/core/bind/BindManagerBase.getBindRegistry ()Lit/unimi/dsi/fastutil/objects/Object2ObjectMap;
      // 030: aload 1
      // 031: ldc2_w 255043717210546517
      // 034: lload 2
      // 035: pop2
      // 036: pop2
      // 037: invokeinterface it/unimi/dsi/fastutil/objects/Object2ObjectFunction.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 03c: checkcast org/rusherhack/core/bind/key/IKey
      // 03f: astore 0
      // 040: astore 4
      // 042: aload 1
      // 043: ldc2_w 255219426245417074
      // 046: lload 2
      // 047: pop2
      // 048: pop2
      // 049: getfield org/rusherhack/client/impl/Module_9B45A9.Ş Lorg/rusherhack/core/setting/EnumSetting;
      // 04c: ldc2_w 257587005795107789
      // 04f: lload 2
      // 050: pop2
      // 051: pop2
      // 052: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 055: checkcast org/rusherhack/client/impl/Enum_B584D1
      // 058: ldc2_w 258814163844275372
      // 05b: lload 2
      // 05c: pop2
      // 05d: pop2
      // 05e: getstatic org/rusherhack/client/impl/Enum_B584D1.HOLD Lorg/rusherhack/client/impl/Enum_B584D1;
      // 061: ldc2_w 257513520129540277
      // 064: lload 2
      // 065: pop2
      // 066: pop2
      // 067: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 06a: aload 4
      // 06c: ifnull 0ed
      // 06f: ifeq 0ce
      // 072: goto 082
      // 075: ldc2_w 258586141392516943
      // 078: lload 2
      // 079: pop2
      // 07a: pop2
      // 07b: checkcast net/minecraft/class_151
      // 07e: invokestatic org/rusherhack/client/impl/Module_9B45A9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 081: athrow
      // 082: aload 0
      // 083: ldc2_w 256966501740003222
      // 086: lload 2
      // 087: pop2
      // 088: pop2
      // 089: invokeinterface org/rusherhack/core/bind/key/IKey.isKeyDown ()Z 1
      // 08e: aload 4
      // 090: ifnull 0ed
      // 093: goto 0a3
      // 096: ldc2_w 258586141392516943
      // 099: lload 2
      // 09a: pop2
      // 09b: pop2
      // 09c: checkcast net/minecraft/class_151
      // 09f: invokestatic org/rusherhack/client/impl/Module_9B45A9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a2: athrow
      // 0a3: ifne 0ce
      // 0a6: goto 0b6
      // 0a9: ldc2_w 258586141392516943
      // 0ac: lload 2
      // 0ad: pop2
      // 0ae: pop2
      // 0af: checkcast net/minecraft/class_151
      // 0b2: invokestatic org/rusherhack/client/impl/Module_9B45A9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b5: athrow
      // 0b6: aload 1
      // 0b7: ldc2_w 255441583903642743
      // 0ba: lload 2
      // 0bb: pop2
      // 0bc: pop2
      // 0bd: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.toggle ()V
      // 0c0: return
      // 0c1: ldc2_w 258586141392516943
      // 0c4: lload 2
      // 0c5: pop2
      // 0c6: pop2
      // 0c7: checkcast net/minecraft/class_151
      // 0ca: invokestatic org/rusherhack/client/impl/Module_9B45A9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0cd: athrow
      // 0ce: aload 1
      // 0cf: ldc2_w 256098730480506050
      // 0d2: lload 2
      // 0d3: pop2
      // 0d4: pop2
      // 0d5: getfield org/rusherhack/client/impl/Module_9B45A9.ʲ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0d8: ldc2_w 257587005795107789
      // 0db: lload 2
      // 0dc: pop2
      // 0dd: pop2
      // 0de: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0e1: checkcast java/lang/Boolean
      // 0e4: ldc2_w 258237585453968716
      // 0e7: lload 2
      // 0e8: pop2
      // 0e9: pop2
      // 0ea: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0ed: ifeq 121
      // 0f0: ldc2_w 255903215512084380
      // 0f3: lload 2
      // 0f4: pop2
      // 0f5: pop2
      // 0f6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0f9: ldc2_w 254686240995167881
      // 0fc: lload 2
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 102: bipush 4
      // 103: bipush 5
      // 104: ixor
      // 105: dup
      // 106: dup
      // 107: pop2
      // 108: ldc2_w 257343883421385862
      // 10b: lload 2
      // 10c: pop2
      // 10d: pop2
      // 10e: putfield net/minecraft/class_315.field_1914 Z
      // 111: goto 121
      // 114: ldc2_w 258586141392516943
      // 117: lload 2
      // 118: pop2
      // 119: pop2
      // 11a: checkcast net/minecraft/class_151
      // 11d: invokestatic org/rusherhack/client/impl/Module_9B45A9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 120: athrow
      // 121: return
   }

   @Override
   public void onDisable() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_9B45A9.a J
      // 03: ldc2_w 30435782535440
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4158285682780384511
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w -4158161104334331861
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/impl/Module_9B45A9.ϣ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1c: ldc2_w -4156819019438340594
      // 1f: lload 1
      // 20: pop2
      // 21: pop2
      // 22: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 25: checkcast java/lang/Boolean
      // 28: ldc2_w -4155045012817205105
      // 2b: lload 1
      // 2c: pop2
      // 2d: pop2
      // 2e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 31: aload 3
      // 32: ifnull 96
      // 35: ifeq 77
      // 38: goto 48
      // 3b: ldc2_w -4155257173478411636
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: checkcast net/minecraft/class_151
      // 44: invokestatic org/rusherhack/client/impl/Module_9B45A9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 47: athrow
      // 48: aload 0
      // 49: dup
      // 4a: ldc2_w -4157241169682576715
      // 4d: lload 1
      // 4e: pop2
      // 4f: pop2
      // 50: getfield org/rusherhack/client/impl/Module_9B45A9.D Lorg/rusherhack/core/setting/NumberSetting;
      // 53: swap
      // 54: ldc2_w -4155113403137354767
      // 57: lload 1
      // 58: pop2
      // 59: pop2
      // 5a: getfield org/rusherhack/client/impl/Module_9B45A9.р F
      // 5d: f2d
      // 5e: ldc2_w -4155541904038299923
      // 61: lload 1
      // 62: pop2
      // 63: pop2
      // 64: invokevirtual org/rusherhack/core/setting/NumberSetting.setValue (D)V
      // 67: goto 77
      // 6a: ldc2_w -4155257173478411636
      // 6d: lload 1
      // 6e: pop2
      // 6f: pop2
      // 70: checkcast net/minecraft/class_151
      // 73: invokestatic org/rusherhack/client/impl/Module_9B45A9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 76: athrow
      // 77: aload 0
      // 78: ldc2_w -4157111265830973183
      // 7b: lload 1
      // 7c: pop2
      // 7d: pop2
      // 7e: getfield org/rusherhack/client/impl/Module_9B45A9.ʲ Lorg/rusherhack/core/setting/BooleanSetting;
      // 81: ldc2_w -4156819019438340594
      // 84: lload 1
      // 85: pop2
      // 86: pop2
      // 87: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 8a: checkcast java/lang/Boolean
      // 8d: ldc2_w -4155045012817205105
      // 90: lload 1
      // 91: pop2
      // 92: pop2
      // 93: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 96: ifeq ce
      // 99: ldc2_w -4157376910091052449
      // 9c: lload 1
      // 9d: pop2
      // 9e: pop2
      // 9f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // a2: ldc2_w -4157962730850710710
      // a5: lload 1
      // a6: pop2
      // a7: pop2
      // a8: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // ab: aload 0
      // ac: ldc2_w -4154808885384674074
      // af: lload 1
      // b0: pop2
      // b1: pop2
      // b2: getfield org/rusherhack/client/impl/Module_9B45A9.Ѓ Z
      // b5: ldc2_w -4156429095148371643
      // b8: lload 1
      // b9: pop2
      // ba: pop2
      // bb: putfield net/minecraft/class_315.field_1914 Z
      // be: goto ce
      // c1: ldc2_w -4155257173478411636
      // c4: lload 1
      // c5: pop2
      // c6: pop2
      // c7: checkcast net/minecraft/class_151
      // ca: invokestatic org/rusherhack/client/impl/Module_9B45A9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // cd: athrow
      // ce: return
   }

   public Module_9B45A9() {
      long var1 = a ^ 34907035769515L;
      int var10006 = 27242;
      long var10007 = 868543536558183940L ^ var1;
      short var42 = 4130;
      long var10008 = 4448690533854538826L ^ var1;
      var10008 = -725130766909333394L;
      super("Zoom", "Zooms in", ModuleCategory.RENDER);
      short var52 = 21753;
      long var10009 = 1238723131860920468L ^ var1;
      var10009 = -726557358803808882L;
      var10009 = -725260782654723372L;
      this.Ş = new EnumSetting<>("Usage", Enum_B584D1.HOLD);
      short var43 = 2384;
      var10008 = 2624276841777689916L ^ var1;
      var10008 = -723866157742753790L;
      var10009 = -725616690486065827L;
      Float var55 = 2.0F;
      long var10010 = -725616690486065827L;
      Float var62 = 1.0F;
      long var10011 = -725616690486065827L;
      NumberSetting var10005 = new NumberSetting<>("Zoom", var55, var62, 10.0F);
      var10007 = -724205006055128733L;
      this.D = var10005.incremental(0.5);
      var10006 = (short)17236;
      var10007 = 2581675320217190206L ^ var1;
      var10007 = -726557358803808882L;
      int var47 = 2 ^ 3;
      int var63 = 2 ^ 3;
      var10008 = -724769306120154140L;
      this.Ӏ = new BooleanSetting("Smooth", Boolean.valueOf((boolean)var47));
      short var16 = 20909;
      long var36 = 4393643507851439556L ^ var1;
      long var37 = -723866157742753790L;
      var10006 = 5 >> 3;
      boolean var57 = true;
      var10007 = -724769306120154140L;
      this.ϣ = new BooleanSetting("Reset", Boolean.valueOf((boolean)var10006));
      int var10004 = 8779;
      long var17 = 6397511387786927648L ^ var1;
      long var18 = -726557358803808882L;
      int var19 = 3 >> 1;
      int var49 = 3 >> 1;
      long var39 = -724769306120154140L;
      this.Ƃ = new BooleanSetting("Scroll", Boolean.valueOf((boolean)var19));
      int var10003 = 15901;
      long var12 = 3522289651405865586L ^ var1;
      long var13 = -723866157742753790L;
      var10004 = 5 >> 2;
      var10006 = 5 >> 2;
      long var20 = -724769306120154140L;
      BooleanSetting var10001 = new BooleanSetting("Cinematic", Boolean.valueOf((boolean)var10004));
      Consumer var10002 = var1x -> {
         long var2 = a ^ 86832472105681L;
         Boolean var5x = var1x;
         Module_9B45A9 var6x = this;

         try {
            long var9x = -3636178172407212428L;
            if (var6x.isToggled()) {
               long var7x = -3634595195393502818L;
               var9x = -3635909330920636277L;
               class_315 var8x = Globals.mc.field_1690;
               long var10002x = -3632428233436978354L;
               boolean var11x = var5x;
               var10002x = -3634351481283196284L;
               var8x.field_1914 = var11x;
            }
         } catch (class_151 var4x) {
            long var10001x = -3633038434491500211L;
            throw a(var4x);
         }
      };
      long var6 = -725943911936238629L;
      this.ʲ = var10001.onChange(var10002);
      int var3 = (int)f;
      var10003 = 2 & 5;
      int var21 = 2 & 5;
      var10011 = -724622965213389877L;
      this.ť = new Animation(Easing.LINEAR, g);
      var10008 = -725899436714188726L;
      this.р = 2.0F;
      boolean var50 = true;
      long var41 = -726387090915541127L;
      this.setNotify((boolean)var21);
      boolean var22 = true;
      long var15 = -726082330771158677L;
      this.setDrawn((boolean)var10003);
      int var8 = 1;
      Setting[] var4 = new Setting[var3];
      var8 = (boolean)1;
      var8 = 5 >> 3;
      boolean var23 = true;
      long var24 = -724343407380271606L;
      var4[var8] = this.Ş;
      var8 = 3 & 5;
      int var25 = 3 & 5;
      long var26 = -723523457584269042L;
      var4[var8] = this.D;
      boolean var27 = true;
      long var28 = -724432139720964175L;
      var4[2] = this.Ӏ;
      boolean var29 = true;
      long var30 = -725015147068238960L;
      var4[3] = this.ϣ;
      boolean var31 = true;
      long var32 = -724146914736250146L;
      var4[4] = this.Ƃ;
      boolean var33 = true;
      long var34 = -723393691470208326L;
      var4[5] = this.ʲ;
      d<"ÿ">(this, var4, -725645004619267706L, var1);
      long var5 = -725756485469931670L;
      ˡ = this;
   }

   static {
      b();
      long var10 = a ^ 137883717590480L;
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var10 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)((int)(var10 << var13 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var19 = new String[8];
      int var17 = 0;
      String var16 = "ßÕo´{_#\u0010÷\u0005\u0089\u001c+q*hq4©\u0082\u008b¼\u0086\u008b\u0092è§=^.3»\u0010\u0006ÂA/6nÁO\u0080T¯sí¯È\u008d\u0010\u0093NÓ\u0082\u0006=J\u0010ôÿ£¹Ñ)Ì\u009e\u0010ä¤ó\u0010Þ¤\u001b\u001d?Ø_]\u0081*PÄ\u0010;Q5$¾\u0090®>\u0081ÉÃûT¨\nY\u0010)\u008e\u0005ÑZz1FÙ½Ì2\u0017+¢î";
      int var18 = "ßÕo´{_#\u0010÷\u0005\u0089\u001c+q*hq4©\u0082\u008b¼\u0086\u008b\u0092è§=^.3»\u0010\u0006ÂA/6nÁO\u0080T¯sí¯È\u008d\u0010\u0093NÓ\u0082\u0006=J\u0010ôÿ£¹Ñ)Ì\u009e\u0010ä¤ó\u0010Þ¤\u001b\u001d?Ø_]\u0081*PÄ\u0010;Q5$¾\u0090®>\u0081ÉÃûT¨\nY\u0010)\u008e\u0005ÑZz1FÙ½Ì2\u0017+¢î"
         .length();
      char var15 = ' ';
      int var22 = -1;

      label49:
      while (true) {
         String var23 = var16.substring(++var22, var22 + var15);
         byte var10001 = -1;

         while (true) {
            byte[] var20 = var12.doFinal(var23.getBytes("ISO-8859-1"));
            String var33 = a(var20).intern();
            switch (var10001) {
               case 0:
                  var19[var17++] = var33;
                  if ((var22 += var15) >= var18) {
                     b = var19;
                     c = new String[8];
                     Cipher var5;
                     var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var10 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var6 = 1; var6 < 8; var6++) {
                        var10003[var6] = (byte)((int)(var10 << var6 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var7 = 8070603601104034658L;
                     byte[] var9 = var5.doFinal(
                        new byte[]{
                           (byte)((int)(var7 >>> 56)),
                           (byte)((int)(var7 >>> 48)),
                           (byte)((int)(var7 >>> 40)),
                           (byte)((int)(var7 >>> 32)),
                           (byte)((int)(var7 >>> 24)),
                           (byte)((int)(var7 >>> 16)),
                           (byte)((int)(var7 >>> 8)),
                           (byte)((int)var7)
                        }
                     );
                     long var37 = ((long)var9[0] & 255L) << 56
                        | ((long)var9[1] & 255L) << 48
                        | ((long)var9[2] & 255L) << 40
                        | ((long)var9[3] & 255L) << 32
                        | ((long)var9[4] & 255L) << 24
                        | ((long)var9[5] & 255L) << 16
                        | ((long)var9[6] & 255L) << 8
                        | (long)var9[7] & 255L;
                     var10001 = -1;
                     f = var37;
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var10 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var10 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -5367138548864047642L;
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
                     long var39 = ((long)var4[0] & 255L) << 56
                        | ((long)var4[1] & 255L) << 48
                        | ((long)var4[2] & 255L) << 40
                        | ((long)var4[3] & 255L) << 32
                        | ((long)var4[4] & 255L) << 24
                        | ((long)var4[5] & 255L) << 16
                        | ((long)var4[6] & 255L) << 8
                        | (long)var4[7] & 255L;
                     var10001 = -1;
                     g = var39;
                     return;
                  }

                  var15 = var16.charAt(var22);
                  break;
               default:
                  var19[var17++] = var33;
                  if ((var22 += var15) < var18) {
                     var15 = var16.charAt(var22);
                     continue label49;
                  }

                  var16 = "U\fÑk\u009bIA0\u000brÈ`t\"Lé\u0018·þÜ{ÍÌ¶\u009eýÕâÏ\u0016$\u008cç\u00883W\u0094{\u008c\u001a\u007f";
                  var18 = "U\fÑk\u009bIA0\u000brÈ`t\"Lé\u0018·þÜ{ÍÌ¶\u009eýÕâÏ\u0016$\u008cç\u00883W\u0094{\u008c\u001a\u007f".length();
                  var15 = 16;
                  var22 = -1;
            }

            var23 = var16.substring(++var22, var22 + var15);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2446;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_9B45A9", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_9B45A9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      } else {
         Object var5 = i[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 43;
               case 1 -> 12;
               case 2 -> 1;
               case 3 -> 36;
               case 4 -> 10;
               case 5 -> 34;
               case 6 -> 11;
               case 7 -> 2;
               case 8 -> 18;
               case 9 -> 52;
               case 10 -> 46;
               case 11 -> 56;
               case 12 -> 31;
               case 13 -> 48;
               case 14 -> 4;
               case 15 -> 63;
               case 16 -> 37;
               case 17 -> 24;
               case 18 -> 54;
               case 19 -> 6;
               case 20 -> 57;
               case 21 -> 59;
               case 22 -> 58;
               case 23 -> 49;
               case 24 -> 47;
               case 25 -> 14;
               case 26 -> 60;
               case 27 -> 44;
               case 28 -> 15;
               case 29 -> 51;
               case 30 -> 13;
               case 31 -> 26;
               case 32 -> 35;
               case 33 -> 39;
               case 34 -> 38;
               case 35 -> 41;
               case 36 -> 20;
               case 37 -> 45;
               case 38 -> 32;
               case 39 -> 53;
               case 40 -> 62;
               case 41 -> 50;
               case 42 -> 28;
               case 43 -> 55;
               case 44 -> 17;
               case 45 -> 29;
               case 46 -> 21;
               case 47 -> 5;
               case 48 -> 7;
               case 49 -> 25;
               case 50 -> 0;
               case 51 -> 3;
               case 52 -> 40;
               case 53 -> 22;
               case 54 -> 23;
               case 55 -> 61;
               case 56 -> 42;
               case 57 -> 16;
               case 58 -> 9;
               case 59 -> 30;
               case 60 -> 33;
               case 61 -> 19;
               case 62 -> 8;
               default -> 27;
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

            j[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      i[0] = "p(\u0006\u0014\u0000Ql2\u0004H\u001aE|1OY\u001dVzt\u0012_\u0006Pv4\u0006\u0014!Ak.\bT\u0015";
      i[1] = "n\u000b\u001cfb\u0007e\u0004\r)\u0003\tn\u000f\ts";
      i[2] = "\u0013}jZ~O\u000fgh\u0006d[\u001fd#\u0017`S\u0019ayZeW\fc#ɢ";
      i[3] = "\u007f\u0005k\u001c:V\u007f\u0005|@6YeN|^6Lb?.\u0007f";
      i[4] = "$\u0013l\u0004\u0019:8\tnX\u0003.(\n%I\u0004=.OjD\u0002\"*\u0015bE\u0005a\n\u000fbG\n;\"\u000ee";
      i[5] = double.class;
      j[5] = "java/lang/Double";
      i[6] = "s(\u001a\u001f\u001d9o2\u0018C\u0007-\u007f1SR\u0003%y4\t\u001f\u0006!l6Ś";
      i[7] = "x\u001b{#}Zs\u0014jl\u0000B`\u0013c%";
      i[8] = "\u001ax\u001e\t&d\u0011w\u000fFEi\u0004q";
      i[9] = float.class;
      j[9] = "java/lang/Float";
      i[10] = "ZY$w\u001e\u007fQV58r|_T7w^";
      i[11] = boolean.class;
      j[11] = "java/lang/Boolean";
      i[12] = "h\u0006U\u0017\u0007lt\u001cWK\u001dxd\u001f\u001cZ\u0019pb\u001aF\u0017\u0014inZT\\\u0014mr\u0006W\u0017\u0018vc\u0001^\\[Mh\u0013UU\u0010xe\u0018Wt\u001a}r\u0018W";
      i[13] = "hTUgZ9tNW;@-dM\u001c*G>b\bA,\\8nHUgj#hJW(F\u001fbRF F+";
      i[14] = "o[/]>5dT>\u0012V5j[-";
      i[15] = "8a\r3wA${\u000fomU4xD~jF2=\u0019xq@>}\r3KA:q\u000foVQ#g\u0003sb";
      i[16] = "I\rXI~\u001fB\u0002I\u0006\u001e\u0006N\u000eKZ";
      i[17] = "]\u0015r\u0018\u000eKA\u000fpD\u0014_Q\f;U\u0013LWI`B\u0015RAIXW\bVg\u0013|Z\u000f";
      i[18] = "i\u0011j\u0018\u0003\u007fu\u000bhD\u0019ke\b#U\u001excMh@\u0014drMyO\u0001o(&{S\u001f~E\u0002cU\u0014fj\u0002oZ\u0014";
      i[19] = void.class;
      j[19] = "java/lang/Void";
      i[20] = "6cEu2\u0019*yG)(\r:z\f8,\u0005<\u007fVu)\u0001)}\f>6\t7eQu'\r4t\fˎ";
      i[21] = "_\\ER\u0004rCFG\u000e\u001efSE\f\u001f\u001anU@VR\u0017wY\u0000D\u0019\u0017sE\\GR\u001bhT[N\u0019XJ_JW\u0010\u0013DQZG\u001b\u0019uI";
      i[22] = "Y\u0014c~e/E\u000ea\"\u007f;U\r*3{3S\bp~v*_Hb5v.C\u0014a~z5R\u0013h59\u0017Y\u0002q<r";
      i[23] = "cLlg\u0011\u0012\u007fVn;\u000b\u0006oU%*\f\u0015i\u0010j'\n\nmJb&\rII_x \r\u0000";
      i[24] = "\u000b{psC\u0017\u0017ar/Y\u0003\u0007b9>]\u000b\u0001gcsP\u0012\r'q8P\u0016\u0011{rsR\r\tdv3UL\u0005{pss\u000e\u000bj|\u000fT\u0004\u0001{r3R\u0007";
      i[25] = "\u0015\u0001I|iw<8Ufk+&,Ee :!?C }<:9O`iw\u001d(Rzg7)v";
      i[26] = "\u0012\u0001\u001e-az\f\t\u0004b)z\u0016\u0003\u001c% aV#\u0007\"<z\u0015\u0005\u001a";
      i[27] = "\u0007\u001dNhZi\u001b\u0007L4@}\u000b\u0004\u0007%Gn\rAZ#\\h\u0001\u0001Nhmr\u001d\u0002z#\\h\u0001\u0001N";
      i[28] = "'\u001e\"%\fi;\u0004 y\u0016}+\u0007kh\u0012u-\u00021%\u0017q8\u0000kѱ";
      i[29] = "\u001cuZQ\u00140\u0000oX\r\u000e$\u0010l\u0013\u001c\t7\u0016)H\u000b\u000f)\u0000)i\u0016\u000b \u0001";
      i[30] = "\u0006T\b;!?\u001aN\ng;+\nMAv<8\f\b\r|=.GM\nl}\u0003\"C\u0016";
      i[31] = "lu\u001fj_5po\u001d6E!`lV'B2f)\u001a-C$-E\u0011*I\rbi\u0019#H2Af\u000b!";
      i[32] = "hi\u000bX-\u0010lt\u000bI0\u0010/{D^7\futI\u0003,\u001bkxFY0WN\u007fOH \r3RGG&\u001auPD]";
      i[33] = "\u0001r\u0003PuC\u0001r\u0014\fyL\u001b9\u0014\u0012yY\u001cHDO-";
      i[34] = "\r)v,h\n\r)apd\u0005\u0017band\u0010\u0010\u0013135";
      i[35] = "rC\u0015\f~\u0001nY\u0017Pd\u0015~Z\\A`\u001dx_\u0006\fѓ";
      i[36] = ";\rQ\"i1'\u0017S~s%7\u0014\u0018ow-1\u0011B\"r)$\u0013\u0018Č";
      i[37] = "\u001d?\u001d\u0010\u0013(\u0001%\u001fL\t<\u0011&T]\r4\u0017#\u000e\u0010\u0000-\u001bc=R\u000e?\u0013!\t";
      i[38] = ":\u001f9\u0017\u000ev2\u00142\u001b\u007ff=Y\f\u0014\u0019h5X,u\u0015d?W8\u0013\u00019iEI";
      i[39] = "\u0017\u0000:U\u0001cB\u00011Rpf\bz,\u001d<`\f_A\\M|\u000eE.\u0002K|\r9";
      i[40] = ";I6z\u0012~jK=F\u0013-vi>\"\u0001-\n\u000ely\u0010?i\r6*A@";
      i[41] = "\u0011\u0007=:!4\u001dJ2nS-\u0012J\u00060/7\u0011G@gn-\u0002J/9h-\u00016,.3*\u0000T%(i,\u007f";
      i[42] = "I\u001eNwAQ\u0012\u001cL,*\u0005@\u001dvpL\u0006w\fSpQ\u0016W\u0010<tW\u0006D\u0018Q}I\u001aNa";
      i[43] = "\u0015\u001fSSWw\u001f\u0014FE)tB\u0014TJSr/UXXYpV_SMO\u000e";
      i[44] = "\u0017\u0005\f\u0003uv\u001dQ\u0014E\u001c-\u0018\\\u001b@\u001c}\u0001\u000f\f[%}E\r\u00108';FG\u001d\u0001'\u007fD[~\u0003a|\u000eVG\u0003%~\u00125EE&4\u001f\fE\u0001$(|";
      i[45] = "M\t\u0005A4\u0003@LR\u0005W\u0016JZ\u000e\u0013\u0000A\u001a\u000eV\u007fgEPJ\u0016\u00109CPI";
      i[46] = "wK3{X\u0005b@7icN\u0018\r o\u0019\fh@mvZb$L\"j\r\u0012i\u0001;)c";
      i[47] = "I0d{\u0018SDoq+vAR)j&\r,\u0012o<.\tO\u00115o\u007fv\u001c\u0016/~>\u0019B\u0010/}B";
      i[48] = "Nb%\u0017h|\u001cv`I\u0001щw#$\u001d`yNf/H~";
      i[49] = "\nun^U+\u00041$@*xR-pOCtk#p_G\u0012\u0005wo_V}[qo\\*";
      i[50] = "s+%0\u0004\u001e!?`nmʊJm z]\n7?4?\u0003";
      i[51] = "%/mt7&)bb E>&qqb9)1E}e9%-qk\u0019%#q/.\u007f=6.$\u0010u<$7ar|:~1\u001e";
      i[52] = "_\u0003\u0011_\u0012_\r\u0017T\u0001{ЩfLV\u0014\u0006^\t\u0012P\u0014\u0005";
      i[53] = "\fM\"P74\u0000\u0000-\u0004E-\u000f\u0000\u0013G,)\u0004|o\u0000>+\u001e\u00131\u0006>(b\u0010&]9)\u0000\u0019 \u0007?V";
      i[54] = ".UXWHm(L\u000fGwn(K(R\u0011~(S\u0007V\u001b\u0015u\n\u0018F\u000bz+\f\u0018Ewy<W\u001fD\u0015p:\r\u0019;";
      i[55] = "\f-h\u001f[kAv4B6s[\u00071\u0013P{PL0@YfR)6\u0004Y*=}0CSyB0k\u001f\u000e\u0014";
      i[56] = "b6a\u001bO\u001a:3b@pӋ\u0005%j@\t\u001b~$iLN\"";
      i[57] = "9}E\u000bb\f4\"P[\f3\u001c]n2n\u0017< LMcH)p";
      i[58] = ":=K\\Bf26@P3b={eWWd=\u0007\u0000C\tk3>\u0000\u0007\u000bwPkB^Of2bD\u0004I\u0019";
      i[59] = "{\u001eJ\u0015:\bhBI\u0004\u000b5Xco Qo{\u001eJ\u0015:\bhBI\u0004";
      i[60] = "\u0005,4GU\u007f\u0000w0O7l\u0005y6Gp|l#0\u0010VjUf;EH\u0012\u0005,4GU\u007f\u0000w0O7";
      i[61] = ";\u001dv]O%1\u0016cK1$e\u0004|-\u000b,z\u001dsT\u0001'o\u000b\r";
      i[62] = "B\u0018J\"\"E\u0010\f\u000f|KQ{]\u000fh&\u0003\u0003\n\u0001w28AXJ\u007fp@\u0016VUkK";
      i[63] = "j\u0003\u000b|\u0014s`\b\u001ejje=\u000fp7\u00170\"\u0010I7S2>s";
      i[64] = "\u0016,\u0005L6K\u0018hORI\f@w\u0002]\u000e\u001c)#BK4\u000eF}DK7r\u0016,\u0005L6K\u0018hORI";
      i[65] = "jm&\u0016*qbf-\u001a[am+\u0013\u001d+oe*3t1co%'\u0012%>97V";
      i[66] = ",\u007fT\u0018L@>p\u000b_/9\u0002Uziu},\u007fT\u0018L@>p\u000b_";
      i[67] = "x\u0010u3B7'\u0005s=\"ԜDBr%X=4\u000f?<\u001bS";
      i[68] = "\u00078a~)\u0018U,$ @Ύ>vzw%\bA;!+x";
      i[69] = "\u0001v\u001c`v0XlLzM)Uy%%6v]q\u001c`=#C\t\u001b`w-D0^k\"3<7^!,4\u0005rUt2L";
      i[70] = " #\u007f\u00078nr7:YQž\u0019fuL!m`l~Y7";
      i[71] = "K46}5\u0017Lwm8\u000f\u001bM`0jXL\u0012<l\u0006iKC37}d\u000e\u0014w";
      i[72] = "\u001b@GM'\u0000\u0013KLAV\u001e\u0017\u0011MB3\u0012\u0017\u0006^KVD\f@ELoDHBY/<E\u0001\u0018FP4N\n\u00147";
      i[73] = "\u0004\u001eb\u0015\u0014sV\n'K}Ƅ=Py\u001c\u0018cB\u001d\"@E";
      i[74] = "\\d\f@\u0012_\u0012q\u000b\u0012uH\u000bq\u0000\u0014\u00184\u0000g\u000f\f\nV\taU\nu";
      i[75] = "De`\u0003b&\npgQ\u0005,\u000fCd\\j)\u0019s\u0003\u000386\tcl]>6\n\u001f";
      i[76] = "y1#Vwhp/?\\\u000ejq0O\u00065:p3,\u0005oi!Lv\u00041ic/u^b8\u001c";
      i[77] = "ZZR4??\bN\u0017jVҊc\u0014I=3/\u001cY\u0012an";
      i[78] = "\u001224\u0017cC@&qI\nŨ+/%@eQV!$\u0017i";
      i[79] = "$\u0013]\r3@!HY\u0005QC)EK\u001c\u000fD)_O`oVwCZY*]\"]\"";
      i[80] = "\u0002Lg&w \u001c\u0005{$\u00057\u00115agg)@Wf$<l";
      i[81] = "\u000e\u0001,`\r'V\u0004/;2ϗi\r&=\u000e QU#>U";
      i[82] = "Y\u000bm1\u0013=\u000b\u001f(oz\f`\u001e-q\u00181\u001f\u0016&z\u0014";
      i[83] = "\u0014\u0018VUr5F\f\u0013\u000b\u001b˲-VM\\~%R\u001b\u0016\u0000#";
      i[84] = "W8\n(F]@>S3/ҽ:hGr]L\u0003h\u0003pA/";
      i[85] = "\u007f @Zt6p-@\u000e\u001dy\u001c~_\u0015g;l3\u0012\f$U ?]\u0010s%mrDS\u001d";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4]);
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = j[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               i[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     i[var4] = var13;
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
               var12 = D(110602102336889L, 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = j[var4];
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
               i[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(110602102336889L, 0L);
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
                     i[var4] = var19;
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
               var23 = D(110602102336889L, 0L);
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
         if (var8 != 'Z' && var8 != 'f' && var8 != 229 && var8 != 'b') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 255) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'A') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Z') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'f') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 229) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_9B45A9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
