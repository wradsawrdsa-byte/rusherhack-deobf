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
import net.minecraft.class_5498;
import org.rusherhack.client.api.accessors.render.IMixinCamera;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.events.game.C_EA0288;
import org.rusherhack.client.impl.events.game.render.C_7FEA84;
import org.rusherhack.client.impl.events.game.render.C_DBF8AA;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_BC2B4C extends ToggleableModule {
   private final EnumSetting<Enum_7A6A94> ҭ;
   private class_5498 I;
   private final EnumSetting<Enum_47FA56> Z;
   private final Animation Γ;
   private float у;
   private float η;
   private final BooleanSetting ʏ;
   private final BooleanSetting ĳ;
   private boolean կ;
   private static final long a = C_D10D50.a(-7919238597914316524L, 4979622450019255250L, MethodHandles.lookup().lookupClass()).a(194561899050872L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long f;
   private static final Object[] g = new Object[98];
   private static final String[] i = new String[98];

   @Subscribe
   private void ґ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_BC2B4C.a J
      // 003: ldc2_w 62244269771543
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 2828718093164762242
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w 2836402536584141157
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_BC2B4C.ҭ Lorg/rusherhack/core/setting/EnumSetting;
      // 021: ldc2_w 2836345121696358961
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast org/rusherhack/client/impl/Enum_7A6A94
      // 02d: ldc2_w 2829354435679791052
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: getfield org/rusherhack/client/impl/Enum_7A6A94.cameraType Lnet/minecraft/class_5498;
      // 036: dup
      // 037: astore 0
      // 038: aload 4
      // 03a: ifnull 092
      // 03d: ifnull 07f
      // 040: goto 050
      // 043: ldc2_w 2835334100619225198
      // 046: lload 2
      // 047: pop2
      // 048: pop2
      // 049: checkcast net/minecraft/class_151
      // 04c: invokestatic org/rusherhack/client/impl/Module_BC2B4C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04f: athrow
      // 050: ldc2_w 2828491945184687573
      // 053: lload 2
      // 054: pop2
      // 055: pop2
      // 056: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 059: ldc2_w 2828817013929321874
      // 05c: lload 2
      // 05d: pop2
      // 05e: pop2
      // 05f: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 062: aload 0
      // 063: ldc2_w 2830054678481581580
      // 066: lload 2
      // 067: pop2
      // 068: pop2
      // 069: checkcast net/minecraft/class_5498
      // 06c: invokevirtual net/minecraft/class_315.method_31043 (Lnet/minecraft/class_5498;)V
      // 06f: goto 07f
      // 072: ldc2_w 2835334100619225198
      // 075: lload 2
      // 076: pop2
      // 077: pop2
      // 078: checkcast net/minecraft/class_151
      // 07b: invokestatic org/rusherhack/client/impl/Module_BC2B4C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07e: athrow
      // 07f: aload 1
      // 080: ldc2_w 2829969681045799595
      // 083: lload 2
      // 084: pop2
      // 085: pop2
      // 086: getfield org/rusherhack/client/impl/Module_BC2B4C.Z Lorg/rusherhack/core/setting/EnumSetting;
      // 089: ldc2_w 2836345121696358961
      // 08c: lload 2
      // 08d: pop2
      // 08e: pop2
      // 08f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 092: checkcast org/rusherhack/client/impl/Enum_47FA56
      // 095: ldc2_w 2829004668255330919
      // 098: lload 2
      // 099: pop2
      // 09a: pop2
      // 09b: getstatic org/rusherhack/client/impl/Enum_47FA56.HOLD Lorg/rusherhack/client/impl/Enum_47FA56;
      // 09e: ldc2_w 2835449584000783781
      // 0a1: lload 2
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 0a7: aload 4
      // 0a9: ifnull 104
      // 0ac: ifeq 121
      // 0af: goto 0bf
      // 0b2: ldc2_w 2835334100619225198
      // 0b5: lload 2
      // 0b6: pop2
      // 0b7: pop2
      // 0b8: checkcast net/minecraft/class_151
      // 0bb: invokestatic org/rusherhack/client/impl/Module_BC2B4C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0be: athrow
      // 0bf: ldc2_w 2830441466540481684
      // 0c2: lload 2
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: getstatic org/rusherhack/client/џ.π Lorg/rusherhack/client/џ;
      // 0c8: ldc2_w 2835781414406035961
      // 0cb: lload 2
      // 0cc: invokedynamic d (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_2EDE41; bsm=org/rusherhack/client/impl/Module_BC2B4C.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: ldc2_w 2835912419824688421
      // 0d4: lload 2
      // 0d5: pop2
      // 0d6: pop2
      // 0d7: invokevirtual org/rusherhack/core/bind/BindManagerBase.getBindRegistry ()Lit/unimi/dsi/fastutil/objects/Object2ObjectMap;
      // 0da: aload 1
      // 0db: ldc2_w 2828405531560955968
      // 0de: lload 2
      // 0df: pop2
      // 0e0: pop2
      // 0e1: invokeinterface it/unimi/dsi/fastutil/objects/Object2ObjectFunction.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 0e6: checkcast org/rusherhack/core/bind/key/IKey
      // 0e9: ldc2_w 2836671255149241845
      // 0ec: lload 2
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: invokeinterface org/rusherhack/core/bind/key/IKey.isKeyDown ()Z 1
      // 0f4: goto 104
      // 0f7: ldc2_w 2835334100619225198
      // 0fa: lload 2
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: checkcast net/minecraft/class_151
      // 100: invokestatic org/rusherhack/client/impl/Module_BC2B4C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 103: athrow
      // 104: ifne 121
      // 107: aload 1
      // 108: ldc2_w 2835290375024847064
      // 10b: lload 2
      // 10c: pop2
      // 10d: pop2
      // 10e: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.toggle ()V
      // 111: goto 121
      // 114: ldc2_w 2835334100619225198
      // 117: lload 2
      // 118: pop2
      // 119: pop2
      // 11a: checkcast net/minecraft/class_151
      // 11d: invokestatic org/rusherhack/client/impl/Module_BC2B4C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 120: athrow
      // 121: return
   }

   @Override
   public void onEnable() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_BC2B4C.a J
      // 003: ldc2_w 49549997780795
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -4364632821871103826
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 011: astore 3
      // 012: aload 0
      // 013: astore 4
      // 015: ldc2_w -4364894050606935559
      // 018: lload 1
      // 019: pop2
      // 01a: pop2
      // 01b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01e: ldc2_w -4365495751160943558
      // 021: lload 1
      // 022: pop2
      // 023: pop2
      // 024: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 027: aload 3
      // 028: ifnull 0ac
      // 02b: ifnull 17e
      // 02e: goto 03e
      // 031: ldc2_w -4362522548778890174
      // 034: lload 1
      // 035: pop2
      // 036: pop2
      // 037: checkcast net/minecraft/class_151
      // 03a: invokestatic org/rusherhack/client/impl/Module_BC2B4C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03d: athrow
      // 03e: aload 4
      // 040: dup
      // 041: dup_x1
      // 042: ldc2_w -4364894050606935559
      // 045: lload 1
      // 046: pop2
      // 047: pop2
      // 048: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 04b: ldc2_w -4365495751160943558
      // 04e: lload 1
      // 04f: pop2
      // 050: pop2
      // 051: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 054: ldc2_w -4365084612265257250
      // 057: lload 1
      // 058: pop2
      // 059: pop2
      // 05a: invokevirtual net/minecraft/class_1297.method_36454 ()F
      // 05d: ldc2_w -4367614608051811312
      // 060: lload 1
      // 061: pop2
      // 062: pop2
      // 063: putfield org/rusherhack/client/impl/Module_BC2B4C.η F
      // 066: ldc2_w -4364894050606935559
      // 069: lload 1
      // 06a: pop2
      // 06b: pop2
      // 06c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 06f: ldc2_w -4365495751160943558
      // 072: lload 1
      // 073: pop2
      // 074: pop2
      // 075: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 078: ldc2_w -4364784764877349732
      // 07b: lload 1
      // 07c: pop2
      // 07d: pop2
      // 07e: invokevirtual net/minecraft/class_1297.method_36455 ()F
      // 081: ldc2_w -4362755280266251470
      // 084: lload 1
      // 085: pop2
      // 086: pop2
      // 087: putfield org/rusherhack/client/impl/Module_BC2B4C.у F
      // 08a: ldc2_w -4363714703502885559
      // 08d: lload 1
      // 08e: pop2
      // 08f: pop2
      // 090: getfield org/rusherhack/client/impl/Module_BC2B4C.ҭ Lorg/rusherhack/core/setting/EnumSetting;
      // 093: ldc2_w -4363797476280547811
      // 096: lload 1
      // 097: pop2
      // 098: pop2
      // 099: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 09c: goto 0ac
      // 09f: ldc2_w -4362522548778890174
      // 0a2: lload 1
      // 0a3: pop2
      // 0a4: pop2
      // 0a5: checkcast net/minecraft/class_151
      // 0a8: invokestatic org/rusherhack/client/impl/Module_BC2B4C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ab: athrow
      // 0ac: checkcast org/rusherhack/client/impl/Enum_7A6A94
      // 0af: ldc2_w -4363997578047765536
      // 0b2: lload 1
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: getfield org/rusherhack/client/impl/Enum_7A6A94.cameraType Lnet/minecraft/class_5498;
      // 0b8: dup
      // 0b9: astore 0
      // 0ba: aload 3
      // 0bb: ifnull 125
      // 0be: ifnull 17e
      // 0c1: goto 0d1
      // 0c4: ldc2_w -4362522548778890174
      // 0c7: lload 1
      // 0c8: pop2
      // 0c9: pop2
      // 0ca: checkcast net/minecraft/class_151
      // 0cd: invokestatic org/rusherhack/client/impl/Module_BC2B4C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d0: athrow
      // 0d1: aload 4
      // 0d3: dup
      // 0d4: ldc2_w -4364894050606935559
      // 0d7: lload 1
      // 0d8: pop2
      // 0d9: pop2
      // 0da: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0dd: ldc2_w -4364569015989550658
      // 0e0: lload 1
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 0e6: ldc2_w -4364075652835808477
      // 0e9: lload 1
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: invokevirtual net/minecraft/class_315.method_31044 ()Lnet/minecraft/class_5498;
      // 0ef: ldc2_w -4361795713035147994
      // 0f2: lload 1
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: putfield org/rusherhack/client/impl/Module_BC2B4C.I Lnet/minecraft/class_5498;
      // 0f8: aload 3
      // 0f9: ifnull 143
      // 0fc: goto 10c
      // 0ff: ldc2_w -4362522548778890174
      // 102: lload 1
      // 103: pop2
      // 104: pop2
      // 105: checkcast net/minecraft/class_151
      // 108: invokestatic org/rusherhack/client/impl/Module_BC2B4C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10b: athrow
      // 10c: ldc2_w -4361795713035147994
      // 10f: lload 1
      // 110: pop2
      // 111: pop2
      // 112: getfield org/rusherhack/client/impl/Module_BC2B4C.I Lnet/minecraft/class_5498;
      // 115: goto 125
      // 118: ldc2_w -4362522548778890174
      // 11b: lload 1
      // 11c: pop2
      // 11d: pop2
      // 11e: checkcast net/minecraft/class_151
      // 121: invokestatic org/rusherhack/client/impl/Module_BC2B4C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 124: athrow
      // 125: ldc2_w -4365276228966370051
      // 128: lload 1
      // 129: pop2
      // 12a: pop2
      // 12b: invokevirtual net/minecraft/class_5498.method_31034 ()Z
      // 12e: ifeq 15f
      // 131: aload 4
      // 133: goto 143
      // 136: ldc2_w -4362522548778890174
      // 139: lload 1
      // 13a: pop2
      // 13b: pop2
      // 13c: checkcast net/minecraft/class_151
      // 13f: invokestatic org/rusherhack/client/impl/Module_BC2B4C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 142: athrow
      // 143: ldc2_w -4365354071937331502
      // 146: lload 1
      // 147: pop2
      // 148: pop2
      // 149: getfield org/rusherhack/client/impl/Module_BC2B4C.Γ Lorg/rusherhack/core/animation/Animation;
      // 14c: ldc2_w -4365788308391769594
      // 14f: lload 1
      // 150: pop2
      // 151: pop2
      // 152: invokevirtual org/rusherhack/core/animation/Animation.restart ()Lorg/rusherhack/core/animation/Animation;
      // 155: ldc2_w -4362474030634818869
      // 158: lload 1
      // 159: pop2
      // 15a: pop2
      // 15b: invokevirtual org/rusherhack/core/animation/Animation.play ()Lorg/rusherhack/core/animation/Animation;
      // 15e: pop
      // 15f: ldc2_w -4364894050606935559
      // 162: lload 1
      // 163: pop2
      // 164: pop2
      // 165: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 168: ldc2_w -4364569015989550658
      // 16b: lload 1
      // 16c: pop2
      // 16d: pop2
      // 16e: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 171: aload 0
      // 172: ldc2_w -4365595315537882592
      // 175: lload 1
      // 176: pop2
      // 177: pop2
      // 178: checkcast net/minecraft/class_5498
      // 17b: invokevirtual net/minecraft/class_315.method_31043 (Lnet/minecraft/class_5498;)V
      // 17e: return
   }

   @Subscribe
   private void ȳ(C_EA0288 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_BC2B4C.a J
      // 003: ldc2_w 124405506645155
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -1083703230009933002
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w -1084363159814247373
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_BC2B4C.կ Z
      // 021: aload 4
      // 023: ifnull 05f
      // 026: ifeq 03a
      // 029: goto 039
      // 02c: ldc2_w -1086096560838983718
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/impl/Module_BC2B4C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: return
      // 03a: aload 0
      // 03b: ldc2_w -1085305953866218890
      // 03e: lload 2
      // 03f: pop2
      // 040: pop2
      // 041: invokevirtual org/rusherhack/client/impl/events/game/C_EA0288.ҭ ()Lnet/minecraft/class_1297;
      // 044: ldc2_w -1084070322172878239
      // 047: lload 2
      // 048: pop2
      // 049: pop2
      // 04a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 04d: ldc2_w -1084531280942522462
      // 050: lload 2
      // 051: pop2
      // 052: pop2
      // 053: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 056: ldc2_w -1085285829955902844
      // 059: lload 2
      // 05a: pop2
      // 05b: pop2
      // 05c: invokevirtual net/minecraft/class_1297.equals (Ljava/lang/Object;)Z
      // 05f: ifeq 194
      // 062: aload 1
      // 063: aload 0
      // 064: dup
      // 065: dup_x1
      // 066: bipush 2
      // 067: bipush 3
      // 068: ixor
      // 069: dup
      // 06a: dup
      // 06b: pop2
      // 06c: ldc2_w -1085757137807562860
      // 06f: lload 2
      // 070: pop2
      // 071: pop2
      // 072: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 075: ldc2_w -1087495416374822081
      // 078: lload 2
      // 079: pop2
      // 07a: pop2
      // 07b: invokevirtual org/rusherhack/client/impl/events/game/C_EA0288.Ԡ ()D
      // 07e: dstore 5
      // 080: ldc2_w -1085588970793079748
      // 083: lload 2
      // 084: pop2
      // 085: pop2
      // 086: invokevirtual org/rusherhack/client/impl/events/game/C_EA0288.Ȭ ()D
      // 089: dstore 7
      // 08b: ldc2_w -1083361040410791836
      // 08e: lload 2
      // 08f: pop2
      // 090: pop2
      // 091: getfield org/rusherhack/client/impl/Module_BC2B4C.ĳ Lorg/rusherhack/core/setting/BooleanSetting;
      // 094: ldc2_w -1087353891860679291
      // 097: lload 2
      // 098: pop2
      // 099: pop2
      // 09a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 09d: checkcast java/lang/Boolean
      // 0a0: ldc2_w -1085435900867446549
      // 0a3: lload 2
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0a9: aload 4
      // 0ab: ifnull 150
      // 0ae: ifne 0ef
      // 0b1: goto 0c1
      // 0b4: ldc2_w -1086096560838983718
      // 0b7: lload 2
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: checkcast net/minecraft/class_151
      // 0bd: invokestatic org/rusherhack/client/impl/Module_BC2B4C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c0: athrow
      // 0c1: aload 1
      // 0c2: dup
      // 0c3: dup_x1
      // 0c4: ldc2_w -1082199189136343160
      // 0c7: lload 2
      // 0c8: pop2
      // 0c9: pop2
      // 0ca: getfield org/rusherhack/client/impl/Module_BC2B4C.η F
      // 0cd: f2d
      // 0ce: dload 7
      // 0d0: ldc2_w 0.15
      // 0d3: dmul
      // 0d4: dadd
      // 0d5: d2f
      // 0d6: ldc2_w -1082199189136343160
      // 0d9: lload 2
      // 0da: pop2
      // 0db: pop2
      // 0dc: putfield org/rusherhack/client/impl/Module_BC2B4C.η F
      // 0df: goto 155
      // 0e2: ldc2_w -1086096560838983718
      // 0e5: lload 2
      // 0e6: pop2
      // 0e7: pop2
      // 0e8: checkcast net/minecraft/class_151
      // 0eb: invokestatic org/rusherhack/client/impl/Module_BC2B4C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ee: athrow
      // 0ef: aload 1
      // 0f0: bipush 3
      // 0f1: bipush 2
      // 0f2: ishr
      // 0f3: aload 1
      // 0f4: bipush 5
      // 0f5: bipush 2
      // 0f6: ishr
      // 0f7: dup
      // 0f8: dup
      // 0f9: pop2
      // 0fa: ldc2_w -1084363159814247373
      // 0fd: lload 2
      // 0fe: pop2
      // 0ff: pop2
      // 100: putfield org/rusherhack/client/impl/Module_BC2B4C.կ Z
      // 103: ldc2_w -1084070322172878239
      // 106: lload 2
      // 107: pop2
      // 108: pop2
      // 109: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 10c: ldc2_w -1084531280942522462
      // 10f: lload 2
      // 110: pop2
      // 111: pop2
      // 112: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 115: aload 0
      // 116: ldc2_w -1085588970793079748
      // 119: lload 2
      // 11a: pop2
      // 11b: pop2
      // 11c: invokevirtual org/rusherhack/client/impl/events/game/C_EA0288.Ȭ ()D
      // 11f: dconst_0
      // 120: ldc2_w -1084989308315492333
      // 123: lload 2
      // 124: pop2
      // 125: pop2
      // 126: invokevirtual net/minecraft/class_1297.method_5872 (DD)V
      // 129: bipush 1
      // 12a: dup
      // 12b: pop2
      // 12c: ldc2_w -1084363159814247373
      // 12f: lload 2
      // 130: pop2
      // 131: pop2
      // 132: putfield org/rusherhack/client/impl/Module_BC2B4C.կ Z
      // 135: dload 7
      // 137: ldc2_w -1085050375891231742
      // 13a: lload 2
      // 13b: pop2
      // 13c: pop2
      // 13d: invokestatic java/lang/Math.abs (D)D
      // 140: dload 5
      // 142: ldc2_w -1085050375891231742
      // 145: lload 2
      // 146: pop2
      // 147: pop2
      // 148: invokestatic java/lang/Math.abs (D)D
      // 14b: ddiv
      // 14c: ldc2_w 0.5
      // 14f: dcmpl
      // 150: ifle 154
      // 153: return
      // 154: aload 1
      // 155: aload 1
      // 156: ldc2_w -1086426226785451862
      // 159: lload 2
      // 15a: pop2
      // 15b: pop2
      // 15c: getfield org/rusherhack/client/impl/Module_BC2B4C.у F
      // 15f: f2d
      // 160: dload 5
      // 162: ldc2_w 0.15
      // 165: dmul
      // 166: dadd
      // 167: d2f
      // 168: ldc2_w -1086426226785451862
      // 16b: lload 2
      // 16c: pop2
      // 16d: pop2
      // 16e: putfield org/rusherhack/client/impl/Module_BC2B4C.у F
      // 171: aload 1
      // 172: dup
      // 173: ldc2_w -1086426226785451862
      // 176: lload 2
      // 177: pop2
      // 178: pop2
      // 179: getfield org/rusherhack/client/impl/Module_BC2B4C.у F
      // 17c: ldc_w -90.0
      // 17f: ldc_w 90.0
      // 182: ldc2_w -1086248921162015460
      // 185: lload 2
      // 186: pop2
      // 187: pop2
      // 188: invokestatic org/rusherhack/core/utils/MathUtils.clamp (FFF)F
      // 18b: ldc2_w -1086426226785451862
      // 18e: lload 2
      // 18f: pop2
      // 190: pop2
      // 191: putfield org/rusherhack/client/impl/Module_BC2B4C.у F
      // 194: return
   }

   @Subscribe
   private void Ű(C_DBF8AA param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_BC2B4C.a J
      // 03: ldc2_w 70387953350464
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 6563671579118282965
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
      // 1d: ldc2_w 6564063018726509843
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: getfield org/rusherhack/client/impl/Module_BC2B4C.ʏ Lorg/rusherhack/core/setting/BooleanSetting;
      // 26: ldc2_w 6560548682238647910
      // 29: lload 2
      // 2a: pop2
      // 2b: pop2
      // 2c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2f: checkcast java/lang/Boolean
      // 32: ldc2_w 6560883660498293512
      // 35: lload 2
      // 36: pop2
      // 37: pop2
      // 38: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 3b: ifeq 88
      // 3e: goto 4e
      // 41: ldc2_w 6561280455832212537
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: checkcast net/minecraft/class_151
      // 4a: invokestatic org/rusherhack/client/impl/Module_BC2B4C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4d: athrow
      // 4e: aload 1
      // 4f: goto 5f
      // 52: ldc2_w 6561280455832212537
      // 55: lload 2
      // 56: pop2
      // 57: pop2
      // 58: checkcast net/minecraft/class_151
      // 5b: invokestatic org/rusherhack/client/impl/Module_BC2B4C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5e: athrow
      // 5f: ldc2_w 6561824428004365993
      // 62: lload 2
      // 63: pop2
      // 64: pop2
      // 65: getfield org/rusherhack/client/impl/Module_BC2B4C.Γ Lorg/rusherhack/core/animation/Animation;
      // 68: ldc2_w 6563312785187769076
      // 6b: lload 2
      // 6c: pop2
      // 6d: pop2
      // 6e: invokevirtual org/rusherhack/core/animation/Animation.get ()D
      // 71: aload 0
      // 72: dup_x2
      // 73: ldc2_w 6563220887982178842
      // 76: lload 2
      // 77: pop2
      // 78: pop2
      // 79: invokevirtual org/rusherhack/client/impl/events/game/render/C_DBF8AA.ͳ ()F
      // 7c: f2d
      // 7d: dmul
      // 7e: d2f
      // 7f: ldc2_w 6560378455712042844
      // 82: lload 2
      // 83: pop2
      // 84: pop2
      // 85: invokevirtual org/rusherhack/client/impl/events/game/render/C_DBF8AA.Ξ (F)V
      // 88: return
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
      // 00: getstatic org/rusherhack/client/impl/Module_BC2B4C.a J
      // 03: ldc2_w 3007486306842
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4157778763892935281
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 11: astore 3
      // 12: ldc2_w -4157411449465432872
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1b: ldc2_w -4158076918875281125
      // 1e: lload 1
      // 1f: pop2
      // 20: pop2
      // 21: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 24: ifnull 9b
      // 27: aload 0
      // 28: aload 3
      // 29: ifnull 91
      // 2c: goto 3c
      // 2f: ldc2_w -4155666353991972509
      // 32: lload 1
      // 33: pop2
      // 34: pop2
      // 35: checkcast net/minecraft/class_151
      // 38: invokestatic org/rusherhack/client/impl/Module_BC2B4C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b: athrow
      // 3c: ldc2_w -4154880424934055929
      // 3f: lload 1
      // 40: pop2
      // 41: pop2
      // 42: getfield org/rusherhack/client/impl/Module_BC2B4C.I Lnet/minecraft/class_5498;
      // 45: ifnull 9b
      // 48: goto 58
      // 4b: ldc2_w -4155666353991972509
      // 4e: lload 1
      // 4f: pop2
      // 50: pop2
      // 51: checkcast net/minecraft/class_151
      // 54: invokestatic org/rusherhack/client/impl/Module_BC2B4C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 57: athrow
      // 58: ldc2_w -4157411449465432872
      // 5b: lload 1
      // 5c: pop2
      // 5d: pop2
      // 5e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 61: ldc2_w -4157737016694979425
      // 64: lload 1
      // 65: pop2
      // 66: pop2
      // 67: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 6a: aload 0
      // 6b: ldc2_w -4154880424934055929
      // 6e: lload 1
      // 6f: pop2
      // 70: pop2
      // 71: getfield org/rusherhack/client/impl/Module_BC2B4C.I Lnet/minecraft/class_5498;
      // 74: ldc2_w -4158118109210585343
      // 77: lload 1
      // 78: pop2
      // 79: pop2
      // 7a: checkcast net/minecraft/class_5498
      // 7d: invokevirtual net/minecraft/class_315.method_31043 (Lnet/minecraft/class_5498;)V
      // 80: aload 0
      // 81: goto 91
      // 84: ldc2_w -4155666353991972509
      // 87: lload 1
      // 88: pop2
      // 89: pop2
      // 8a: checkcast net/minecraft/class_151
      // 8d: invokestatic org/rusherhack/client/impl/Module_BC2B4C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 90: athrow
      // 91: aconst_null
      // 92: ldc2_w -4154880424934055929
      // 95: lload 1
      // 96: pop2
      // 97: pop2
      // 98: putfield org/rusherhack/client/impl/Module_BC2B4C.I Lnet/minecraft/class_5498;
      // 9b: return
   }

   @Subscribe
   private void Ʉ(C_7FEA84 var1) {
      long var2 = a ^ 86823243628594L;
      long var10001 = -6017027021056557250L;
      IMixinCamera var6 = (IMixinCamera)var1.á();
      long var10003 = -6022862737005108455L;
      var10003 = -6017650468487340997L;
      var10003 = -6024366693762778403L;
      var6.invokeSetRotation(this.η, this.у);
   }

   public Module_BC2B4C() {
      long var1 = a ^ 53160783970143L;
      int var10003 = 18597;
      long var10004 = 681754507171609504L ^ var1;
      short var11 = 18943;
      long var10005 = 5618013101656980216L ^ var1;
      String var12 = C_A4B63F.U("Allows you to look around freely without changing your moving direction");
      var10005 = 1371932209746199168L;
      super("FreeLook", var12, ModuleCategory.RENDER);
      short var20 = 27116;
      long var10006 = 601078281007831790L ^ var1;
      var10006 = 1373002127450520551L;
      var10006 = 1372098173517289007L;
      this.Z = new EnumSetting<>("Usage", Enum_47FA56.HOLD);
      short var13 = 20668;
      var10005 = 2620796170832716730L ^ var1;
      var10005 = 1371725349124925414L;
      String var14 = C_A4B63F.U("\\GrCmG");
      var10005 = 1373621948029353776L;
      this.ҭ = new EnumSetting<>(var14, Enum_7A6A94.THIRD_PERSON);
      var10003 = (short)13373;
      var10004 = 9187737587464423225L ^ var1;
      var10004 = 1373002127450520551L;
      int var17 = 2 ^ 3;
      int var37 = 2 ^ 3;
      var10005 = 1374100403734874430L;
      BooleanSetting var10001 = new BooleanSetting("Smooth", Boolean.valueOf((boolean)var17));
      BooleanSupplier var10002 = () -> {
         long var1x = a ^ 37001978664479L;

         try {
            long var4x = -5020119201117846419L;
            var4x = -5020209670543753415L;
            Object var10000 = this.ҭ.getValue();
            var4x = -5021509065950914960L;
            if (var10000 == Enum_7A6A94.THIRD_PERSON) {
               int var7x = 5 >> 2;
               return (boolean)(5 >> 2);
            }
         } catch (class_151 var3x) {
            long var10001x = -5021170068996197018L;
            throw a(var3x);
         }

         boolean var10002x = true;
         return false;
      };
      long var5 = 1372634078729836337L;
      this.ʏ = var10001.setVisibility(var10002);
      var10003 = 3 & 5;
      int var25 = 5 >> 3;
      int var10008 = 2 & 5;
      short var10014 = 31011;
      long var10015 = 1211209033498462752L ^ var1;
      var10015 = 1371725349124925414L;
      String var42 = C_A4B63F.U("iqJfvvR|N");
      int var44 = 3 & 4;
      boolean var10017 = true;
      long var10016 = 1374100403734874430L;
      this.ĳ = new BooleanSetting(var42, Boolean.valueOf((boolean)var44));
      long var10011 = 1374676099536467266L;
      this.I = null;
      boolean var10010 = true;
      long var10009 = 1373545176704520143L;
      this.կ = (boolean)var10008;
      var10009 = 1374204345216010961L;
      Animation var10007 = new Animation(Easing.EASE_OUT, f);
      long var40 = 1374017565613224623L;
      this.Γ = var10007.play();
      boolean var39 = true;
      var10006 = 1373269080136404341L;
      this.setNotify((boolean)var25);
      boolean var26 = true;
      var10004 = 1372215289788473910L;
      this.setDrawn((boolean)var10003);
      int var7 = 1;
      Setting[] var3 = new Setting[4];
      var7 = (boolean)1;
      var7 = 3 & 4;
      boolean var27 = true;
      var10005 = 1373064260047763171L;
      var3[var7] = this.Z;
      var7 = 2 ^ 3;
      int var29 = 2 ^ 3;
      var10005 = 1374976473864039725L;
      var3[var7] = this.ҭ;
      boolean var31 = true;
      var10005 = 1371149087913051404L;
      var3[2] = this.ʏ;
      boolean var33 = true;
      var10005 = 1372297867284042648L;
      var3[3] = this.ĳ;
      d<"d">(this, var3, 1372691947741215716L, var1);
   }

   static {
      b();
      long var5 = a ^ 126496992830177L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[6];
      int var12 = 0;
      String var11 = "a+=\u001dó\u0094óW\r\"W{ðï\u0085Nx\u008d(\u0081\u0095÷ëjýîð\u0013ÈCÖèñ¶Ý!:ô ¦\u0091M©fü-\u0096Éç Õå\u0094Ú>Yù¦\u0012X6ÄÕæ\u0088p\u009fÆ\u0088¦7C?í¾·\u0011â\u0094&\u0005%zob¸TeûÏ&bÊ\u008bGýúJvv»\u0093¨®é´Å·Z\u008aÍ\u00adx\u0013\u0093\"÷¼Dv\u000e{\fÑ\u009fn&øW°Ú\u0084d\u0082ß\u009c\u001a\u0010.Ùýæ\u0094\u0091\u009d\u0000u ¹ÈÚR\u0085@ d\u00892\u0018\u0005Zr\\4òotÌÿï\u0005\u0015kÝÒR²+\u0016}p\u0015nÞÀ\u0013ª";
      int var13 = "a+=\u001dó\u0094óW\r\"W{ðï\u0085Nx\u008d(\u0081\u0095÷ëjýîð\u0013ÈCÖèñ¶Ý!:ô ¦\u0091M©fü-\u0096Éç Õå\u0094Ú>Yù¦\u0012X6ÄÕæ\u0088p\u009fÆ\u0088¦7C?í¾·\u0011â\u0094&\u0005%zob¸TeûÏ&bÊ\u008bGýúJvv»\u0093¨®é´Å·Z\u008aÍ\u00adx\u0013\u0093\"÷¼Dv\u000e{\fÑ\u009fn&øW°Ú\u0084d\u0082ß\u009c\u001a\u0010.Ùýæ\u0094\u0091\u009d\u0000u ¹ÈÚR\u0085@ d\u00892\u0018\u0005Zr\\4òotÌÿï\u0005\u0015kÝÒR²+\u0016}p\u0015nÞÀ\u0013ª"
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
                     c = new String[6];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -1068148713499650640L;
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

                  var11 = "\u0094vØ\u008d\u008f=ß×)\"¸\u001bwÙ|S ¢0êk\u001e4\u0081yÜ\u009e$\u009bÔÙæ¨\u009e\u0095nJgZÍ\u001ekÉÿE\u000f;~\u0000";
                  var13 = "\u0094vØ\u008d\u008f=ß×)\"¸\u001bwÙ|S ¢0êk\u001e4\u0081yÜ\u009e$\u009bÔÙæ¨\u009e\u0095nJgZÍ\u001ekÉÿE\u000f;~\u0000".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 24601;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_BC2B4C", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_BC2B4C" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 31;
               case 1 -> 24;
               case 2 -> 18;
               case 3 -> 60;
               case 4 -> 17;
               case 5 -> 8;
               case 6 -> 21;
               case 7 -> 41;
               case 8 -> 23;
               case 9 -> 33;
               case 10 -> 7;
               case 11 -> 40;
               case 12 -> 27;
               case 13 -> 19;
               case 14 -> 53;
               case 15 -> 2;
               case 16 -> 4;
               case 17 -> 26;
               case 18 -> 1;
               case 19 -> 46;
               case 20 -> 15;
               case 21 -> 25;
               case 22 -> 43;
               case 23 -> 28;
               case 24 -> 51;
               case 25 -> 12;
               case 26 -> 11;
               case 27 -> 0;
               case 28 -> 5;
               case 29 -> 32;
               case 30 -> 59;
               case 31 -> 22;
               case 32 -> 38;
               case 33 -> 48;
               case 34 -> 39;
               case 35 -> 36;
               case 36 -> 29;
               case 37 -> 47;
               case 38 -> 44;
               case 39 -> 56;
               case 40 -> 14;
               case 41 -> 13;
               case 42 -> 16;
               case 43 -> 61;
               case 44 -> 30;
               case 45 -> 37;
               case 46 -> 57;
               case 47 -> 34;
               case 48 -> 50;
               case 49 -> 52;
               case 50 -> 54;
               case 51 -> 20;
               case 52 -> 45;
               case 53 -> 58;
               case 54 -> 35;
               case 55 -> 49;
               case 56 -> 3;
               case 57 -> 62;
               case 58 -> 9;
               case 59 -> 42;
               case 60 -> 55;
               case 61 -> 10;
               case 62 -> 6;
               default -> 63;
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
      g[0] = "O{ ~\u0019fSa\"\"\u0003rCbi3\u0007zEg3~\u0002~PeiǛ";
      g[1] = " ?*s`\" ?=/l-:t=1l8=\u0005ki4s";
      g[2] = "|\u0005[]\u001d\u000b|\u0005L\u0001\u0011\u0004fNL\u001f\u0011\u0011a?\u001cBE";
      g[3] = void.class;
      i[3] = "java/lang/Void";
      g[4] = "N_aP\u0002\rREc\f\u0018\u0019BF(\u001d\u001f\nD\u0003g\u0010\u0019\u0015@Yo\u0011\u001eV`Co\u0013\u0011\fHBh";
      g[5] = "\u0003]yz\u00119\u0003]n&\u001d6\u0019\u0016n8\u001d#\u001eg>eL";
      g[6] = "\u0001l;o^\u0018\u0001l,3R\u0017\u001b',-R\u0002\u001cVxu\u0005";
      g[7] = "RZH8=MN@Jd'Y^C\u0001u JX\u0006\\s;LTFH8\u001c]I\\Fx(";
      g[8] = "2[\u0019\u001cLQ9T\bS-_2_\f\t";
      g[9] = "\u0004\u001a`{P\t\u0018\u0000b'J\u001d\b\u0003)6N\u0015\u000e\u0006s{K\u0011\u001b\u0004)ˈ";
      g[10] = "|57\u0000G?`/5\\]+p,~MZ8vi#KA>z)7\u0000p$f*\u0003KA>z)7";
      g[11] = float.class;
      i[11] = "java/lang/Float";
      g[12] = "\u0013\u0001\u0012_T\u007f\u000f\u001b\u0010\u0003Nk\u001f\u0018[\u0012Jc\u0019\u001d\u0001_Og\f\u001f[́";
      g[13] = "X-MZD\u007fS\"\\\u00159g@%U\\";
      g[14] = "u*\u0017xX[u*\u0000$TToa\u0000:TAh\u0010Rc\u0004";
      g[15] = boolean.class;
      i[15] = "java/lang/Boolean";
      g[16] = "(/_ACc45]\u001dYw$6\u0016\f]\u007f\"3LAPf.s\u007f\u0003^t&1K";
      g[17] = "\u0006J\f\"tl\u001aP\u000e~nx\nSEojp\fV\u001f\"ot\u0019TEip|\u0007L\u0018\"ax\u0004]E~cw\r]\u0019\"Ï";
      g[18] = double.class;
      i[18] = "java/lang/Double";
      g[19] = "'eZW^\u001d,jK\u00182\u001e\"hIW\u001e";
      g[20] = "\u0017CcM-I\u000bYa\u00117]\u001bZ*\u00000N\u001d\u001fw\u0006+H\u0011_cM\u001dS\u0017]a\u00021o\u001dEp\n1[";
      g[21] = "w.$&\u000bgk4&z\u0011s{7mk\u0015{}27&\u0018bqr%m\u0018fm.&&\u0014}|)/mW_w86d\u001cQy(&o\u0016`a";
      g[22] = "#aq6&#?{sj<7/x8{8?)}b6=;<\u007f8Ұ";
      g[23] = "\u0013\u0017XFAj\u000f\rZ\u001a[~\u001f\u000e\u0011\u000b_v\u0019\u000bKFRo\u0015KY\rRk\t\u0017ZF^p\u0018\u0010S\r\u001dR\u0013\u0001J\u0004V";
      g[24] = "Gm;\u0005[U[w9YAAKtrHEIMq(\u0005@MXsr\u0382";
      g[25] = "t/xr^Jh5z.D^x61?@V~3krMOrsy9MKn/zrOPv0~2H\u0011z/xrnSt>t\u000eIY~/z2OZ";
      g[26] = "\u0002 DL?\u0011\u001c(^\u0003w\u0011\u0006\"FD~\nF\u0003]B}\u0001\t/aXa\u0014\u0004(W_";
      g[27] = "m@:W\u0018%Dy&M\u001ay^m6NQhY~0\u000b\fnBx<K\u0018%ei!Q\u0016eQ7";
      g[28] = "\u001b)w)_\n\u00073uuE\u001e\u00170>dB\r\u0011uqiD\u0012\u0015/yhCQ1:cnC\u0018";
      g[29] = "h\u0019\n[-\u0014t\u0003\b\u00077\u0000d\u0000C\u00163\bb\u0005\u0019[>\u0011nE\f\u0016<\u0004t\u0018\u0002\u0007,Ou\u000e\u0003\u0011:\u0013)\" \u001c'\bi(\f\u0018:\u0013f";
      g[30] = "CIc\u007fgQ_Sa#}EOP*2yMIUp\u007f|I\\W*4cABOw\u007frEA^*#pJH^v\u007fǜ";
      g[31] = ">\u0012\rcWs>\u0012\u001a?[|$Y\u001a![i#(M|\u0002.";
      g[32] = "Yx\tIa'Eb\u000b\u0015{3Ua@\u0004| S$\f\u000e}6\u0018a\u000b\u001e=\u001b}o\u0017";
      g[33] = "\tq&p\u001fG\u0015k$,\u0005S\u0005ho=\u0002@\u0003-#7\u0003VHA(0\t\u007f\u0007m 9\b@$b2;";
      g[34] = "e\u00040\u0007\b~a\u00190\u0016\u0015~\"\u0016\u007f\u0001\u0012bx\u0019r\\\tuf\u0015}\u0006\u00159C\u0012t\u0017\u0005c>?|\u0018\u0003tx=\u007f\u0002";
      g[35] = "0R\u0017VfS,H\u0015\n|G<K^\u001bxO:N\u0004VuV6\u000e\u0016\u001duR*R\u0015VyI;U\u001c\u001d:r0G\u0017\u0014qG=L\u00155{B*L\u0015";
      g[36] = "\t\u001d-6c\"\u0015\u0007/jy6\u0005\u0004d{}>\u0003\u0001>6ю";
      g[37] = "T8yH{\fH\"{\u0014a\u0018X!0\u0005e\u0010^$jH`\u0014K&0Ŧ";
      g[38] = "F\u0003a\u0011T~Z\u0019cMNjJ\u001a(\\JbL\u001fr\u0011OfY\u001d(ZPnG\u0005u\u0011AjD\u0014(Ϩ";
      g[39] = "$F\t?c7/I\u0018p\u0000::O";
      g[40] = "+[\\Zs\u001e+[K\u0006\u007f\u00111\u0010K\u0018\u007f\u00046a\u0019F'@";
      g[41] = "e\u000by\u0011\u0016ey\u0011{M\fqi\u00120\\\u000bboWkK\r|yWS^\u0010x_\rwS\u0017";
      g[42] = "~D\u0012A\u0017>b^\u0010\u001d\r*r][\f\n9t\u0018\u0010\u0019\u0000%e\u0018\u0001\u0016\u0015.?s\u0003\n\u000b?RW\u001b\f\u0000'}W\u0017\u0003\u0000";
      g[43] = "=S\u0004\\5@3^\u000bI\\\u0018#w\tQ\u0010\u001e'RdI\"\u000b)\u000b^[;\u0007d4";
      g[44] = "\u0005_FV\bvCEEWwդ|CE\u0010F2M\u0011CAKL";
      g[45] = "\u0002CNYL@WC\u0019H}ηh\u000fK\u0007BP\u0002Z]F\u0019!RZA\t\fC\u0002^^]}";
      g[46] = "0h}b<\u00064m}kRQ`/^{6C`S>*;@k7ql=]\r";
      g[47] = "i?/&wd6.aeGҨWi)g$g<lpy\"";
      g[48] = "]:w\"\u0011YD+v$k\u0006V*_\u007f\r\u0005a;z\u007f\u0010\u0015A'\u0015y[P\u0000=j|\u0000T\u0006V";
      g[49] = "6r<.Biph?/=ɷOn?h\f-~<99\u0001S";
      g[50] = "\u001f\u001c\u000b\u0003\u0006\u0017\u0015\u0001\u001eXc\u0001\u0014\u0000\u0015\n\n\r-\u000e\u0015\u001a\u000ek\u001a\u0019\u0003\u0016\\Q\b\u0000\u000f[c";
      g[51] = ")hJ/q;vy\u0004lA\u0013\u0017\u007fJl#-koKq";
      g[52] = "X\u001e\u0010`@IFI\u0011;*xr~l\fmhg%B`\u001b\u000eQY\\7\u001aU";
      g[53] = "9\u0016UUDub[H\n)¦]N[\u001b\u0015.;CZ\u001cLO";
      g[54] = "\u000b#Q|8\u000f\u0017:\u000e!Eҟs0\u0014;=\u0011C4\u0018#<v";
      g[55] = "P\u0015\u000e]L\tM\b\u0004L-\u001dA\u0013#]K\rA\u000b\fYAfE\u0011\u001aE\u0012\\W\b\u0016\b-\\I\fYEO\fM\u0013\r4";
      g[56] = "ml:\bMq2}tK}qSl6W\u0013bjt{\tA\u0018:5c\\\u0007!\"x=\u000e}";
      g[57] = "LXr\u0004+V\u001bSpSJ_\u0013\\ebqJ\u0011Su\u0013&A\u0013\u0004\u0014";
      g[58] = "&f\u0010H7t-6C\u0018H(1zC\u00103Ev?C\n.!9yE\u0017H,6u[Kr>/y\u0016t";
      g[59] = "<86\u000b\u0018\u00166%#P}\u00149'1\u0002:\u0004P*2\u001d\fUj8+\u0011Aj<86\u000b\u0018\u00166%#P}";
      g[60] = "EW\u0005mvv\u0012\u0017P\r\u0015P:psZ\u0011]!qxKI.\u0006\u0010_2/yFE";
      g[61] = "\u000f\u0019uXg)P\b;\u001bWЋ1@ ]h1[\u00156\u001c3";
      g[62] = "66X\\$\fsfRXC\f.eR]CW#3\bT)\u00025rS%s\u000eu3FO&\u00184h7\u0015*Xu}]@<\u0019.\f\u0007L|X;fRZ=\u0003J";
      g[63] = "\u0007JYrX<\rU\u0007(c/\u0007KX.\u000eSZAT{\u00121\nEK/c";
      g[64] = "F\u0001nzg\f\u0019\u0010 9WϾxS?&1\u0004\t\u00044$f";
      g[65] = "\u000f\nS\t\"\u0018\u001f\u000bNk8\t\rVM\u0007\n_H\u000e\u0011W]\r\u000fD[Tg\u001f\u0016H\u0016k";
      g[66] = "H\u0001\\Q$lT\u0018\u0003\fYϝ0\u0012\fTghI\u000e\u0015\u000b:";
      g[67] = "OG@\"Cs\u0010V\u000easսqG\u0002j\u0002%KU\u001bfO";
      g[68] = "\rcB/\u001b5Rr\fl+\u000e35DnH6X0\u001dpN";
      g[69] = "\u0017&\t$[IV?\u0016\u007fgEC#\u0013(\u000bw\u0015fKs\\ Pc\n-\u0018\\@b\u0017O]EMn\u0002-\rAR:s";
      g[70] = "WF;8\n-\u001e\u000b<x2{\rY`ke,S\u000e8\u0007\u000eqSX}cBg\u0017I";
      g[71] = "B\u007fS'CQ@pEv1\u0014@il+M\u000eCd*%O\u001d\\*\u00107V\u0011\u0011\u0015\u0010)R^\\w@-M\n-";
      g[72] = "{PDT{57F\u0000E\u00024*H\u001b_n\u0006z\u0004D\u0002\u0002=~\bJF3oxYG8nh{\u0005\u0005\t<n*\b{\u0002g2vE\u0019Rc-\"4";
      g[73] = "\tsDc,/\u0019\u007f\u0013pH)\u0019o/uq|Bj\u001e'w-O\u0014C tq\r%\u0011&%|s";
      g[74] = "\u001fl*2\u001d&Hg(e|-Iz0=\u0006+$:!2\u001a6Um*0MW";
      g[75] = "Q\"{\u007f{Q\b 1{\u001f\u001a1k(#&U\\ >aq6\u00001~'|[K'<p\u001f";
      g[76] = "=w|tG\u0001!2v~*\u0000?1~\u007fQmxt~eL\t72xx*\u00048>f$\u0010\u0016!2+\u001b";
      g[77] = "\u0013cCy\u0016#Uy@xiҼjhBh\u0006t\u0006t\u0007b\f\u0019";
      g[78] = "+g\u0004uCX)$\u0006;sR+$8$\bH,9\u0002$\u000fXF9^=\nM&:\b?\u001e)+g\u0004uCX)$\u0006;s";
      g[79] = "\u001fexAh\n\u001djn\u0010\u001aN\u001d``QfY\nTlVfU\u0016`z*x\u000e\u0016?~Xd\u0004\n5\u0001\u0010\u007fWA~c@{H\u0015\u000f";
      g[80] = "7\u001a`x1$5\u0015v)Ca5\fUi*e>ppm1kgJbt=&XJ|prk:\u001axo&\u001a";
      g[81] = "_lu@P\u000f\u0000};\u0003`ŝahv\u0018PV\u0010j5\u001a\u001e";
      g[82] = "X/4I\u0010M\u00196+\u0012,A\f*.E@sZov\u001e\u0010$\u001fj7@SX\u000fk*\"";
      g[83] = "r\r\u0013ug\u0004%MF\u00153\u000b)\u001dS|\u0004\u00134\u001d)kd\u001b.\u000fU{e\u0006";
      g[84] = "\u0018elw\u007f1\u001c {u\u0004Z8]LU^\u0000\u0018elw\u007f1\u001c {u";
      g[85] = "Q\u0002\u0010sN6\u0004\u0002Gb\u007f̬;N\u0015-@&Q\u001b\u0003l\u001bW";
      g[86] = "lN<K)=g\u001eo\u001bVLEkJw8m8\u0013yF3=kC";
      g[87] = "r*|\u001f\u0000C%!~Ha]$;\u001a\u0015X\u000ex9+G^_uG";
      g[88] = "`\u0017gqQ$,\u0001#`(%1\u000f8zD\u0017gMd \u0015@l\u001ag\"Y*9\f&y(";
      g[89] = "L\u0014?:\u0007\u0016\u0012Z|za,#[m<X\u0012N\u0010{~\u000fq\u0012\u0001;8\u0002\u001cY\u0017yoa";
      g[90] = "M\u001d\u007fe\u001c+FC7l'՚}K-`\u001ev\u0010\u0000;\"I\u0015";
      g[91] = "\u000b\u0003-\ra!BN*MYwQ\u001cv^\u000e \u000e@*2``J\u001a.[!yUA";
      g[92] = "\u001b@\u000b!afWVO0\u0018gJXT*tU\u001c\u001a\bp$\u0002\u0017M\u000brihB[J)\u0018";
      g[93] = "E\\\u0018#\u0014KW\u0012\u0006t%F@\u001c\u001b)H|K\u001e&-YNZ\u0003\u001b,%\u0017O]C;OBY\u001c\u0018J\u0015N\u0019]\r @XX\u0006|p@D\u0017\u0013\u001e D[Cb";
      g[94] = "\\\u001f8f/\u0002YD<`D\u0012VS\u0001c|\u0014EIe,:\u0012X/?e-\u0003]Kp#+\u001e;";
      g[95] = "TM\\\u0002B4\u0005[\u0003Vs5U+_\u001dLo\u0006\u0013\u0016PK/";
      g[96] = ".\r\u0017o39q\u001cY,\u0003ϯ\u0010TBj<!z\u0001T+g";
      g[97] = "G}\u0019\u0011I9\u0018lWRy˗yy\u001aII`\b{YK\u0007";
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
               var12 = D(610212289524932L, 0L);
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
               var23 = D(610212289524932L, 0L);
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
               var23 = D(610212289524932L, 0L);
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
         if (var8 != 212 && var8 != 163 && var8 != 'g' && var8 != 'Q') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'd') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'J') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 212) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 163) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_BC2B4C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
