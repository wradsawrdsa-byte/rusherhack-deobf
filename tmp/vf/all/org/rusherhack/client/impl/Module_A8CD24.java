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
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_640;
import org.rusherhack.client.api.config.TextConfiguration;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Module_A8CD24 extends ToggleableModule {
   private int ϥ;
   private TextConfiguration թ;
   private final EnumSetting<Enum_DC1B43> υ;
   private final C_ABBC37 ź;
   private final NumberSetting<Double> ք;
   private final StringSetting Ӧ;
   private final Timer ǫ;
   private final BooleanSetting Ź;
   private final StringSetting ɦ;
   private final NumberSetting<Double> Ɂ;
   private static String ƴ;
   private static final long a = C_D10D50.a(5379969599485329323L, 305260122535343656L, MethodHandles.lookup().lookupClass()).a(9879999273272L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[126];
   private static final String[] g = new String[126];

   @Override
   public String getMetadata() {
      long var1 = a ^ 122543192220102L;
      long var10002 = 2338964608011218891L;
      int var10000 = this.ϥ;
      var10002 = 2341013467254099181L;
      var10002 = 2341421026658792514L;
      List var10001 = this.ź.Ʉ();
      var10002 = 2334594008247649641L;
      return var10000 + "/" + var10001.size();
   }

   @Override
   public void onDisable() {
      long var1 = a ^ 80057565169652L;
      int var10001 = 2 & 5;
      boolean var10003 = true;
      long var10002 = -4159201424498832903L;
      this.ϥ = var10001;
   }

   private String ϔ(Predicate<class_640> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_A8CD24.a J
      // 003: ldc2_w 132669825519522
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: aload 1
      // 00a: astore 0
      // 00b: astore 1
      // 00c: ldc2_w -8205894881491422295
      // 00f: lload 2
      // 010: pop2
      // 011: pop2
      // 012: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 015: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_A8CD24.lambda$getRandomOnlinePlayer$4 (Lnet/minecraft/class_640;)Z, (Lnet/minecraft/class_640;)Z ]
      // 01a: astore 5
      // 01c: astore 4
      // 01e: aload 0
      // 01f: aload 4
      // 021: ifnonnull 058
      // 024: ifnull 05a
      // 027: goto 037
      // 02a: ldc2_w -8209329109368944511
      // 02d: lload 2
      // 02e: pop2
      // 02f: pop2
      // 030: checkcast net/minecraft/class_151
      // 033: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 036: athrow
      // 037: aload 5
      // 039: aload 0
      // 03a: ldc2_w -8209865729785580466
      // 03d: lload 2
      // 03e: pop2
      // 03f: pop2
      // 040: checkcast java/util/function/Predicate
      // 043: invokeinterface java/util/function/Predicate.and (Ljava/util/function/Predicate;)Ljava/util/function/Predicate; 2
      // 048: goto 058
      // 04b: ldc2_w -8209329109368944511
      // 04e: lload 2
      // 04f: pop2
      // 050: pop2
      // 051: checkcast net/minecraft/class_151
      // 054: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 057: athrow
      // 058: astore 5
      // 05a: ldc2_w -8208730951305667120
      // 05d: lload 2
      // 05e: pop2
      // 05f: pop2
      // 060: getstatic org/rusherhack/client/impl/C_A3BEC9.ѣ Lorg/rusherhack/client/impl/C_A3BEC9;
      // 063: ldc2_w -8206007734492920211
      // 066: lload 2
      // 067: pop2
      // 068: pop2
      // 069: invokevirtual org/rusherhack/client/impl/C_A3BEC9.getOnlinePlayers ()Ljava/util/Collection;
      // 06c: ldc2_w -8213507005378064111
      // 06f: lload 2
      // 070: pop2
      // 071: pop2
      // 072: invokeinterface java/util/Collection.stream ()Ljava/util/stream/Stream; 1
      // 077: aload 5
      // 079: ldc2_w -8208454877096115987
      // 07c: lload 2
      // 07d: pop2
      // 07e: pop2
      // 07f: checkcast java/util/function/Predicate
      // 082: invokeinterface java/util/stream/Stream.filter (Ljava/util/function/Predicate;)Ljava/util/stream/Stream; 2
      // 087: ldc2_w -8206408395303048813
      // 08a: lload 2
      // 08b: pop2
      // 08c: pop2
      // 08d: invokeinterface java/util/stream/Stream.toList ()Ljava/util/List; 1
      // 092: dup
      // 093: astore 0
      // 094: aload 4
      // 096: ifnonnull 0ee
      // 099: ldc2_w -8208911011633552236
      // 09c: lload 2
      // 09d: pop2
      // 09e: pop2
      // 09f: invokeinterface java/util/List.isEmpty ()Z 1
      // 0a4: ifeq 0c6
      // 0a7: goto 0b7
      // 0aa: ldc2_w -8209329109368944511
      // 0ad: lload 2
      // 0ae: pop2
      // 0af: pop2
      // 0b0: checkcast net/minecraft/class_151
      // 0b3: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b6: athrow
      // 0b7: aconst_null
      // 0b8: areturn
      // 0b9: ldc2_w -8209329109368944511
      // 0bc: lload 2
      // 0bd: pop2
      // 0be: pop2
      // 0bf: checkcast net/minecraft/class_151
      // 0c2: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c5: athrow
      // 0c6: aload 0
      // 0c7: new java/util/Random
      // 0ca: dup
      // 0cb: invokespecial java/util/Random.<init> ()V
      // 0ce: aload 0
      // 0cf: ldc2_w -8213946438468965619
      // 0d2: lload 2
      // 0d3: pop2
      // 0d4: pop2
      // 0d5: invokeinterface java/util/List.size ()I 1
      // 0da: ldc2_w -8209158802406193849
      // 0dd: lload 2
      // 0de: pop2
      // 0df: pop2
      // 0e0: invokevirtual java/util/Random.nextInt (I)I
      // 0e3: ldc2_w -8207693777087618158
      // 0e6: lload 2
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0ee: checkcast net/minecraft/class_640
      // 0f1: ldc2_w -8209221626906570777
      // 0f4: lload 2
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: invokevirtual net/minecraft/class_640.method_2966 ()Lcom/mojang/authlib/GameProfile;
      // 0fa: ldc2_w -8206797140885479856
      // 0fd: lload 2
      // 0fe: pop2
      // 0ff: pop2
      // 100: invokevirtual com/mojang/authlib/GameProfile.name ()Ljava/lang/String;
      // 103: areturn
   }

   private void ɮ(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_A8CD24.a J
      // 003: ldc2_w 46363603184972
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 3238260307575591239
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: iload 1
      // 015: istore 0
      // 016: astore 1
      // 017: iload 0
      // 018: aload 4
      // 01a: ifnonnull 0e0
      // 01d: ifeq 061
      // 020: goto 030
      // 023: ldc2_w 3241685906863811183
      // 026: lload 2
      // 027: pop2
      // 028: pop2
      // 029: checkcast net/minecraft/class_151
      // 02c: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 02f: athrow
      // 030: aload 1
      // 031: dup
      // 032: ldc2_w 3241759070046956244
      // 035: lload 2
      // 036: pop2
      // 037: pop2
      // 038: getfield org/rusherhack/client/impl/Module_A8CD24.թ Lorg/rusherhack/client/api/config/TextConfiguration;
      // 03b: swap
      // 03c: ldc2_w 3239977099288510567
      // 03f: lload 2
      // 040: pop2
      // 041: pop2
      // 042: getfield org/rusherhack/client/impl/Module_A8CD24.ź Lorg/rusherhack/client/impl/C_ABBC37;
      // 045: ldc2_w 3238550008239396271
      // 048: lload 2
      // 049: pop2
      // 04a: pop2
      // 04b: checkcast org/rusherhack/core/serialize/ISerializable
      // 04e: invokevirtual org/rusherhack/client/api/config/TextConfiguration.write (Lorg/rusherhack/core/serialize/ISerializable;)V
      // 051: goto 061
      // 054: ldc2_w 3241685906863811183
      // 057: lload 2
      // 058: pop2
      // 059: pop2
      // 05a: checkcast net/minecraft/class_151
      // 05d: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 060: athrow
      // 061: aload 1
      // 062: sipush 17281
      // 065: ldc2_w 3140893554245219852
      // 068: lload 2
      // 069: lxor
      // 06a: pop2
      // 06b: pop
      // 06c: ldc "spammer"
      // 06e: ldc2_w 3237009623924507185
      // 071: lload 2
      // 072: pop2
      // 073: pop2
      // 074: checkcast java/lang/String
      // 077: pop
      // 078: ldc "spammer"
      // 07a: aload 1
      // 07b: ldc2_w 3240890264926743251
      // 07e: lload 2
      // 07f: pop2
      // 080: pop2
      // 081: getfield org/rusherhack/client/impl/Module_A8CD24.Ӧ Lorg/rusherhack/core/setting/StringSetting;
      // 084: ldc2_w 3237948055234419964
      // 087: lload 2
      // 088: pop2
      // 089: pop2
      // 08a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 08d: checkcast java/lang/String
      // 090: sipush 26765
      // 093: ldc2_w 4536375406477155587
      // 096: lload 2
      // 097: lxor
      // 098: pop2
      // 099: pop
      // 09a: ldc_w ".txt"
      // 09d: ldc2_w 3238937061218449420
      // 0a0: lload 2
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: checkcast java/lang/String
      // 0a6: pop
      // 0a7: ldc_w ".txt"
      // 0aa: ldc_w ""
      // 0ad: ldc2_w 3240916158105492177
      // 0b0: lload 2
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: checkcast java/lang/CharSequence
      // 0b6: checkcast java/lang/CharSequence
      // 0b9: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 0bc: ldc2_w 3237254743380594894
      // 0bf: lload 2
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: checkcast java/lang/String
      // 0c5: checkcast java/lang/String
      // 0c8: invokestatic org/rusherhack/client/api/config/TextConfiguration.createConfiguration (Ljava/lang/String;Ljava/lang/String;)Lorg/rusherhack/client/api/config/TextConfiguration;
      // 0cb: ldc2_w 3242084531333458415
      // 0ce: lload 2
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: invokevirtual org/rusherhack/client/api/config/TextConfiguration.allowNewLines ()Lorg/rusherhack/client/api/config/TextConfiguration;
      // 0d4: ldc2_w 3241759070046956244
      // 0d7: lload 2
      // 0d8: pop2
      // 0d9: pop2
      // 0da: putfield org/rusherhack/client/impl/Module_A8CD24.թ Lorg/rusherhack/client/api/config/TextConfiguration;
      // 0dd: bipush 5
      // 0de: bipush 3
      // 0df: ishr
      // 0e0: aload 1
      // 0e1: ldc2_w 3241759070046956244
      // 0e4: lload 2
      // 0e5: pop2
      // 0e6: pop2
      // 0e7: getfield org/rusherhack/client/impl/Module_A8CD24.թ Lorg/rusherhack/client/api/config/TextConfiguration;
      // 0ea: aload 1
      // 0eb: dup_x2
      // 0ec: ldc2_w 3239977099288510567
      // 0ef: lload 2
      // 0f0: pop2
      // 0f1: pop2
      // 0f2: getfield org/rusherhack/client/impl/Module_A8CD24.ź Lorg/rusherhack/client/impl/C_ABBC37;
      // 0f5: ldc2_w 3237913687734963378
      // 0f8: lload 2
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: checkcast org/rusherhack/core/serialize/ISerializable
      // 0fe: invokevirtual org/rusherhack/client/api/config/TextConfiguration.read (Lorg/rusherhack/core/serialize/ISerializable;)V
      // 101: bipush 1
      // 102: dup
      // 103: pop2
      // 104: ldc2_w 3242572706005132097
      // 107: lload 2
      // 108: pop2
      // 109: pop2
      // 10a: putfield org/rusherhack/client/impl/Module_A8CD24.ϥ I
      // 10d: return
   }

   @Subscribe
   private void т(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_A8CD24.a J
      // 003: ldc2_w 67236220685788
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -3719819791110786601
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: aload 4
      // 01a: ifnonnull 0a6
      // 01d: dup
      // 01e: ldc2_w -3718010161049798535
      // 021: lload 2
      // 022: pop2
      // 023: pop2
      // 024: getfield org/rusherhack/client/impl/Module_A8CD24.ǫ Lorg/rusherhack/core/utils/Timer;
      // 027: swap
      // 028: ldc2_w -3718875493074774000
      // 02b: lload 2
      // 02c: pop2
      // 02d: pop2
      // 02e: getfield org/rusherhack/client/impl/Module_A8CD24.ք Lorg/rusherhack/core/setting/NumberSetting;
      // 031: ldc2_w -3711080898897118100
      // 034: lload 2
      // 035: pop2
      // 036: pop2
      // 037: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 03a: checkcast java/lang/Double
      // 03d: ldc2_w -3719171937801089688
      // 040: lload 2
      // 041: pop2
      // 042: pop2
      // 043: invokevirtual java/lang/Double.doubleValue ()D
      // 046: new java/util/Random
      // 049: dup
      // 04a: invokespecial java/util/Random.<init> ()V
      // 04d: ldc2_w -3719843271135553593
      // 050: lload 2
      // 051: pop2
      // 052: pop2
      // 053: invokevirtual java/util/Random.nextDouble ()D
      // 056: aload 1
      // 057: ldc2_w -3718622930828781615
      // 05a: lload 2
      // 05b: pop2
      // 05c: pop2
      // 05d: getfield org/rusherhack/client/impl/Module_A8CD24.Ɂ Lorg/rusherhack/core/setting/NumberSetting;
      // 060: ldc2_w -3711080898897118100
      // 063: lload 2
      // 064: pop2
      // 065: pop2
      // 066: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 069: checkcast java/lang/Double
      // 06c: ldc2_w -3719171937801089688
      // 06f: lload 2
      // 070: pop2
      // 071: pop2
      // 072: invokevirtual java/lang/Double.doubleValue ()D
      // 075: dmul
      // 076: dadd
      // 077: ldc2_w 1000.0
      // 07a: dmul
      // 07b: ldc2_w -3711720619349199401
      // 07e: lload 2
      // 07f: pop2
      // 080: pop2
      // 081: invokevirtual org/rusherhack/core/utils/Timer.passed (D)Z
      // 084: ifne 0a5
      // 087: goto 097
      // 08a: ldc2_w -3716350245683852545
      // 08d: lload 2
      // 08e: pop2
      // 08f: pop2
      // 090: checkcast net/minecraft/class_151
      // 093: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 096: athrow
      // 097: return
      // 098: ldc2_w -3716350245683852545
      // 09b: lload 2
      // 09c: pop2
      // 09d: pop2
      // 09e: checkcast net/minecraft/class_151
      // 0a1: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a4: athrow
      // 0a5: aload 1
      // 0a6: ldc2_w -3718107364966276873
      // 0a9: lload 2
      // 0aa: pop2
      // 0ab: pop2
      // 0ac: getfield org/rusherhack/client/impl/Module_A8CD24.ź Lorg/rusherhack/client/impl/C_ABBC37;
      // 0af: ldc2_w -3718789866115475368
      // 0b2: lload 2
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: invokevirtual org/rusherhack/client/impl/C_ABBC37.Ʉ ()Ljava/util/List;
      // 0b8: dup
      // 0b9: astore 0
      // 0ba: ldc2_w -3717066860859726102
      // 0bd: lload 2
      // 0be: pop2
      // 0bf: pop2
      // 0c0: invokeinterface java/util/List.isEmpty ()Z 1
      // 0c5: aload 4
      // 0c7: ifnonnull 0fd
      // 0ca: ifeq 0de
      // 0cd: goto 0dd
      // 0d0: ldc2_w -3716350245683852545
      // 0d3: lload 2
      // 0d4: pop2
      // 0d5: pop2
      // 0d6: checkcast net/minecraft/class_151
      // 0d9: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0dc: athrow
      // 0dd: return
      // 0de: aload 1
      // 0df: ldc2_w -3711203685359103508
      // 0e2: lload 2
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: getfield org/rusherhack/client/impl/Module_A8CD24.υ Lorg/rusherhack/core/setting/EnumSetting;
      // 0e8: ldc2_w -3711080898897118100
      // 0eb: lload 2
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0f1: checkcast org/rusherhack/client/impl/Enum_DC1B43
      // 0f4: ldc2_w -3711489118859476050
      // 0f7: lload 2
      // 0f8: pop2
      // 0f9: pop2
      // 0fa: invokevirtual java/lang/Enum.ordinal ()I
      // 0fd: lookupswitch 349 2 0 27 1 290
      // 118: aload 1
      // 119: bipush 0
      // 11a: ifne 20f
      // 11d: ldc2_w -3715476571998010415
      // 120: lload 2
      // 121: pop2
      // 122: pop2
      // 123: getfield org/rusherhack/client/impl/Module_A8CD24.ϥ I
      // 126: aload 0
      // 127: ldc2_w -3711961473297766029
      // 12a: lload 2
      // 12b: pop2
      // 12c: pop2
      // 12d: invokeinterface java/util/List.size ()I 1
      // 132: aload 4
      // 134: ifnonnull 1e6
      // 137: goto 147
      // 13a: ldc2_w -3716350245683852545
      // 13d: lload 2
      // 13e: pop2
      // 13f: pop2
      // 140: checkcast net/minecraft/class_151
      // 143: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 146: athrow
      // 147: if_icmplt 17a
      // 14a: goto 15a
      // 14d: ldc2_w -3716350245683852545
      // 150: lload 2
      // 151: pop2
      // 152: pop2
      // 153: checkcast net/minecraft/class_151
      // 156: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 159: athrow
      // 15a: aload 1
      // 15b: bipush 5
      // 15c: bipush 3
      // 15d: ishr
      // 15e: bipush 1
      // 15f: dup
      // 160: pop2
      // 161: ldc2_w -3715476571998010415
      // 164: lload 2
      // 165: pop2
      // 166: pop2
      // 167: putfield org/rusherhack/client/impl/Module_A8CD24.ϥ I
      // 16a: goto 17a
      // 16d: ldc2_w -3716350245683852545
      // 170: lload 2
      // 171: pop2
      // 172: pop2
      // 173: checkcast net/minecraft/class_151
      // 176: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 179: athrow
      // 17a: aload 1
      // 17b: aload 0
      // 17c: aload 1
      // 17d: ldc2_w -3715476571998010415
      // 180: lload 2
      // 181: pop2
      // 182: pop2
      // 183: getfield org/rusherhack/client/impl/Module_A8CD24.ϥ I
      // 186: ldc2_w -3718235575126564372
      // 189: lload 2
      // 18a: pop2
      // 18b: pop2
      // 18c: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 191: checkcast java/lang/String
      // 194: ldc2_w -3719354247955401163
      // 197: lload 2
      // 198: pop2
      // 199: pop2
      // 19a: checkcast java/lang/String
      // 19d: invokevirtual org/rusherhack/client/impl/Module_A8CD24.Ā (Ljava/lang/String;)V
      // 1a0: aload 1
      // 1a1: dup
      // 1a2: dup
      // 1a3: ldc2_w -3715476571998010415
      // 1a6: lload 2
      // 1a7: pop2
      // 1a8: pop2
      // 1a9: getfield org/rusherhack/client/impl/Module_A8CD24.ϥ I
      // 1ac: bipush 4
      // 1ad: bipush 5
      // 1ae: ixor
      // 1af: dup
      // 1b0: dup
      // 1b1: pop2
      // 1b2: iadd
      // 1b3: ldc2_w -3715476571998010415
      // 1b6: lload 2
      // 1b7: pop2
      // 1b8: pop2
      // 1b9: putfield org/rusherhack/client/impl/Module_A8CD24.ϥ I
      // 1bc: aload 4
      // 1be: ifnonnull 20a
      // 1c1: ldc2_w -3715476571998010415
      // 1c4: lload 2
      // 1c5: pop2
      // 1c6: pop2
      // 1c7: getfield org/rusherhack/client/impl/Module_A8CD24.ϥ I
      // 1ca: aload 0
      // 1cb: ldc2_w -3711961473297766029
      // 1ce: lload 2
      // 1cf: pop2
      // 1d0: pop2
      // 1d1: invokeinterface java/util/List.size ()I 1
      // 1d6: goto 1e6
      // 1d9: ldc2_w -3716350245683852545
      // 1dc: lload 2
      // 1dd: pop2
      // 1de: pop2
      // 1df: checkcast net/minecraft/class_151
      // 1e2: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e5: athrow
      // 1e6: if_icmplt 25a
      // 1e9: aload 1
      // 1ea: dup
      // 1eb: bipush 3
      // 1ec: bipush 2
      // 1ed: ishr
      // 1ee: bipush 1
      // 1ef: dup
      // 1f0: pop2
      // 1f1: ldc2_w -3715476571998010415
      // 1f4: lload 2
      // 1f5: pop2
      // 1f6: pop2
      // 1f7: putfield org/rusherhack/client/impl/Module_A8CD24.ϥ I
      // 1fa: goto 20a
      // 1fd: ldc2_w -3716350245683852545
      // 200: lload 2
      // 201: pop2
      // 202: pop2
      // 203: checkcast net/minecraft/class_151
      // 206: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 209: athrow
      // 20a: aload 4
      // 20c: ifnull 25b
      // 20f: goto 119
      // 212: ldc2_w -3716350245683852545
      // 215: lload 2
      // 216: pop2
      // 217: pop2
      // 218: checkcast net/minecraft/class_151
      // 21b: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 21e: athrow
      // 21f: aload 1
      // 220: new java/util/Random
      // 223: aload 0
      // 224: dup
      // 225: pop2
      // 226: dup
      // 227: invokespecial java/util/Random.<init> ()V
      // 22a: aload 0
      // 22b: dup_x1
      // 22c: ldc2_w -3711961473297766029
      // 22f: lload 2
      // 230: pop2
      // 231: pop2
      // 232: invokeinterface java/util/List.size ()I 1
      // 237: ldc2_w -3716190838744643783
      // 23a: lload 2
      // 23b: pop2
      // 23c: pop2
      // 23d: invokevirtual java/util/Random.nextInt (I)I
      // 240: ldc2_w -3718235575126564372
      // 243: lload 2
      // 244: pop2
      // 245: pop2
      // 246: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 24b: checkcast java/lang/String
      // 24e: ldc2_w -3719354247955401163
      // 251: lload 2
      // 252: pop2
      // 253: pop2
      // 254: checkcast java/lang/String
      // 257: invokevirtual org/rusherhack/client/impl/Module_A8CD24.Ā (Ljava/lang/String;)V
      // 25a: aload 1
      // 25b: ldc2_w -3718010161049798535
      // 25e: lload 2
      // 25f: pop2
      // 260: pop2
      // 261: getfield org/rusherhack/client/impl/Module_A8CD24.ǫ Lorg/rusherhack/core/utils/Timer;
      // 264: ldc2_w -3716728446835741589
      // 267: lload 2
      // 268: pop2
      // 269: pop2
      // 26a: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 26d: return
   }

   @Override
   public void onEnable() {
      long var1 = a ^ 113675513414357L;
      int var10002 = 3 ^ 3;
      boolean var10004 = true;
      long var10003 = -4367872346902282947L;
      this.ɮ((boolean)var10002);
      long var10001 = -4366735321865234082L;
      this.Γ();
   }

   private void Γ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_A8CD24.a J
      // 003: ldc2_w 122290202358859
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: ldc2_w 3888815970881456192
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 014: aload 4
      // 016: ldc2_w 3890742378699551700
      // 019: lload 1
      // 01a: pop2
      // 01b: pop2
      // 01c: getfield org/rusherhack/client/impl/Module_A8CD24.Ӧ Lorg/rusherhack/core/setting/StringSetting;
      // 01f: ldc2_w 3886819466875018179
      // 022: lload 1
      // 023: pop2
      // 024: pop2
      // 025: invokevirtual org/rusherhack/core/setting/StringSetting.getOptions ()Ljava/util/LinkedHashSet;
      // 028: ldc2_w 3888451919001664335
      // 02b: lload 1
      // 02c: pop2
      // 02d: pop2
      // 02e: invokevirtual java/util/HashSet.clear ()V
      // 031: astore 3
      // 032: ldc2_w 3889185269019867686
      // 035: lload 1
      // 036: pop2
      // 037: pop2
      // 038: getstatic org/rusherhack/client/api/config/Configuration.CONFIG_DIRECTORY Ljava/nio/file/Path;
      // 03b: sipush 28168
      // 03e: ldc2_w 341464861080453764
      // 041: lload 1
      // 042: lxor
      // 043: pop2
      // 044: pop
      // 045: ldc "spammer"
      // 047: ldc2_w 3885320086164183862
      // 04a: lload 1
      // 04b: pop2
      // 04c: pop2
      // 04d: checkcast java/lang/String
      // 050: pop
      // 051: ldc "spammer"
      // 053: ldc2_w 3886940241601114750
      // 056: lload 1
      // 057: pop2
      // 058: pop2
      // 059: checkcast java/lang/String
      // 05c: invokeinterface java/nio/file/Path.resolve (Ljava/lang/String;)Ljava/nio/file/Path; 2
      // 061: ldc2_w 3885373532796480820
      // 064: lload 1
      // 065: pop2
      // 066: pop2
      // 067: invokeinterface java/nio/file/Path.toFile ()Ljava/io/File; 1
      // 06c: dup
      // 06d: astore 0
      // 06e: aload 3
      // 06f: ifnonnull 09f
      // 072: ldc2_w 3888308315146858176
      // 075: lload 1
      // 076: pop2
      // 077: pop2
      // 078: invokevirtual java/io/File.exists ()Z
      // 07b: ifeq 153
      // 07e: goto 08e
      // 081: ldc2_w 3889857983647773544
      // 084: lload 1
      // 085: pop2
      // 086: pop2
      // 087: checkcast net/minecraft/class_151
      // 08a: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08d: athrow
      // 08e: aload 0
      // 08f: goto 09f
      // 092: ldc2_w 3889857983647773544
      // 095: lload 1
      // 096: pop2
      // 097: pop2
      // 098: checkcast net/minecraft/class_151
      // 09b: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09e: athrow
      // 09f: ldc2_w 3888056254389175164
      // 0a2: lload 1
      // 0a3: pop2
      // 0a4: pop2
      // 0a5: invokevirtual java/io/File.listFiles ()[Ljava/io/File;
      // 0a8: dup
      // 0a9: astore 0
      // 0aa: arraylength
      // 0ab: istore 5
      // 0ad: bipush 2
      // 0ae: bipush 5
      // 0af: iand
      // 0b0: bipush 1
      // 0b1: dup
      // 0b2: pop2
      // 0b3: dup
      // 0b4: istore 6
      // 0b6: iload 5
      // 0b8: if_icmpge 153
      // 0bb: aload 0
      // 0bc: iload 6
      // 0be: aaload
      // 0bf: dup
      // 0c0: astore 7
      // 0c2: ldc2_w 3884536047610859871
      // 0c5: lload 1
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 0cb: sipush 5512
      // 0ce: ldc2_w 8979566416784881923
      // 0d1: lload 1
      // 0d2: lxor
      // 0d3: pop2
      // 0d4: pop
      // 0d5: ldc_w ".txt"
      // 0d8: ldc2_w 3887803891710877963
      // 0db: lload 1
      // 0dc: pop2
      // 0dd: pop2
      // 0de: checkcast java/lang/String
      // 0e1: pop
      // 0e2: ldc_w ".txt"
      // 0e5: ldc2_w 3885415639331767164
      // 0e8: lload 1
      // 0e9: pop2
      // 0ea: pop2
      // 0eb: checkcast java/lang/String
      // 0ee: invokevirtual java/lang/String.endsWith (Ljava/lang/String;)Z
      // 0f1: aload 3
      // 0f2: ifnonnull 150
      // 0f5: ifeq 14b
      // 0f8: goto 108
      // 0fb: ldc2_w 3889857983647773544
      // 0fe: lload 1
      // 0ff: pop2
      // 100: pop2
      // 101: checkcast net/minecraft/class_151
      // 104: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 107: athrow
      // 108: aload 4
      // 10a: ldc2_w 3890742378699551700
      // 10d: lload 1
      // 10e: pop2
      // 10f: pop2
      // 110: getfield org/rusherhack/client/impl/Module_A8CD24.Ӧ Lorg/rusherhack/core/setting/StringSetting;
      // 113: bipush 3
      // 114: bipush 1
      // 115: ishr
      // 116: dup
      // 117: dup
      // 118: pop2
      // 119: anewarray 134
      // 11c: bipush 1
      // 11d: dup
      // 11e: pop2
      // 11f: dup
      // 120: bipush 3
      // 121: bipush 3
      // 122: ixor
      // 123: bipush 1
      // 124: dup
      // 125: pop2
      // 126: aload 7
      // 128: ldc2_w 3884536047610859871
      // 12b: lload 1
      // 12c: pop2
      // 12d: pop2
      // 12e: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 131: aastore
      // 132: ldc2_w 3887502715202942239
      // 135: lload 1
      // 136: invokedynamic ã (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_A8CD24.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: goto 14b
      // 13e: ldc2_w 3889857983647773544
      // 141: lload 1
      // 142: pop2
      // 143: pop2
      // 144: checkcast net/minecraft/class_151
      // 147: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14a: athrow
      // 14b: iinc 6 1
      // 14e: iload 6
      // 150: goto 0b6
      // 153: return
   }

   public Module_A8CD24() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_A8CD24.a J
      // 003: ldc2_w 84536888577186
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: sipush 3424
      // 00c: ldc2_w 4338337758879848735
      // 00f: lload 1
      // 010: lxor
      // 011: pop2
      // 012: pop
      // 013: ldc_w "Spammer"
      // 016: sipush 8397
      // 019: ldc2_w 2005406697229726904
      // 01c: lload 1
      // 01d: lxor
      // 01e: pop2
      // 01f: pop
      // 020: ldc_w "Spams chat"
      // 023: ldc2_w -3666562566423239038
      // 026: lload 1
      // 027: pop2
      // 028: pop2
      // 029: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.CHAT Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 02c: invokespecial org/rusherhack/client/api/feature/module/ToggleableModule.<init> (Ljava/lang/String;Ljava/lang/String;Lorg/rusherhack/client/api/feature/module/ModuleCategory;)V
      // 02f: new org/rusherhack/core/setting/StringSetting
      // 032: aload 0
      // 033: dup
      // 034: pop2
      // 035: dup
      // 036: sipush 29637
      // 039: ldc2_w 6738157970294532024
      // 03c: lload 1
      // 03d: lxor
      // 03e: pop2
      // 03f: pop
      // 040: ldc_w "File"
      // 043: ldc2_w -3674288780138421281
      // 046: lload 1
      // 047: pop2
      // 048: pop2
      // 049: checkcast java/lang/String
      // 04c: pop
      // 04d: ldc_w "File"
      // 050: sipush 29685
      // 053: ldc2_w 4728863487038449538
      // 056: lload 1
      // 057: lxor
      // 058: pop2
      // 059: pop
      // 05a: ldc_w "Choose which file to use for spammer"
      // 05d: ldc2_w -3666665873182418462
      // 060: lload 1
      // 061: pop2
      // 062: pop2
      // 063: checkcast java/lang/String
      // 066: pop
      // 067: ldc_w "Choose which file to use for spammer"
      // 06a: sipush 26782
      // 06d: ldc2_w 1589705502443633900
      // 070: lload 1
      // 071: lxor
      // 072: pop2
      // 073: pop
      // 074: ldc_w "default.txt"
      // 077: ldc2_w -3674288780138421281
      // 07a: lload 1
      // 07b: pop2
      // 07c: pop2
      // 07d: checkcast java/lang/String
      // 080: pop
      // 081: ldc_w "default.txt"
      // 084: invokespecial org/rusherhack/core/setting/StringSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
      // 087: aload 0
      // 088: dup_x1
      // 089: invokedynamic accept (Lorg/rusherhack/client/impl/Module_A8CD24;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, org/rusherhack/client/impl/Module_A8CD24.lambda$new$0 (Ljava/lang/String;)V, (Ljava/lang/String;)V ]
      // 08e: ldc2_w -3668940469186858011
      // 091: lload 1
      // 092: pop2
      // 093: pop2
      // 094: checkcast java/util/function/Consumer
      // 097: invokevirtual org/rusherhack/core/setting/StringSetting.onChange (Ljava/util/function/Consumer;)Lorg/rusherhack/core/setting/StringSetting;
      // 09a: putfield org/rusherhack/client/impl/Module_A8CD24.Ӧ Lorg/rusherhack/core/setting/StringSetting;
      // 09d: ldc2_w -3666217757979594583
      // 0a0: lload 1
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 0a6: sipush 26361
      // 0a9: ldc2_w 788122426918335111
      // 0ac: lload 1
      // 0ad: lxor
      // 0ae: pop2
      // 0af: pop
      // 0b0: ldc_w "1A#\\/T0"
      // 0b3: aload 0
      // 0b4: dup_x1
      // 0b5: dup_x2
      // 0b6: bipush 3
      // 0b7: bipush 2
      // 0b8: ishr
      // 0b9: aload 0
      // 0ba: dup
      // 0bb: dup_x2
      // 0bc: aload 0
      // 0bd: dup
      // 0be: new org/rusherhack/core/setting/EnumSetting
      // 0c1: aload 0
      // 0c2: dup_x1
      // 0c3: dup
      // 0c4: pop2
      // 0c5: dup
      // 0c6: sipush 515
      // 0c9: ldc2_w 8599869109875021433
      // 0cc: lload 1
      // 0cd: lxor
      // 0ce: pop2
      // 0cf: pop
      // 0d0: ldc_w "|-U'"
      // 0d3: ldc2_w -3666665873182418462
      // 0d6: lload 1
      // 0d7: pop2
      // 0d8: pop2
      // 0d9: checkcast java/lang/String
      // 0dc: pop
      // 0dd: ldc_w "Mode"
      // 0e0: sipush 14268
      // 0e3: ldc2_w 6072408144440435677
      // 0e6: lload 1
      // 0e7: lxor
      // 0e8: pop2
      // 0e9: pop
      // 0ea: ldc_w "Choose how messages are picked from the spammer file"
      // 0ed: ldc2_w -3674288780138421281
      // 0f0: lload 1
      // 0f1: pop2
      // 0f2: pop2
      // 0f3: checkcast java/lang/String
      // 0f6: pop
      // 0f7: ldc_w "Choose how messages are picked from the spammer file"
      // 0fa: ldc2_w -3667363788799449744
      // 0fd: lload 1
      // 0fe: pop2
      // 0ff: pop2
      // 100: getstatic org/rusherhack/client/impl/Enum_DC1B43.IN_ORDER Lorg/rusherhack/client/impl/Enum_DC1B43;
      // 103: invokespecial org/rusherhack/core/setting/EnumSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Enum;)V
      // 106: putfield org/rusherhack/client/impl/Module_A8CD24.υ Lorg/rusherhack/core/setting/EnumSetting;
      // 109: new org/rusherhack/core/setting/BooleanSetting
      // 10c: aload 0
      // 10d: dup_x2
      // 10e: dup
      // 10f: pop2
      // 110: dup
      // 111: sipush 8847
      // 114: ldc2_w 2096105600140031732
      // 117: lload 1
      // 118: lxor
      // 119: pop2
      // 11a: pop
      // 11b: ldc_w "Whisper"
      // 11e: ldc2_w -3666665873182418462
      // 121: lload 1
      // 122: pop2
      // 123: pop2
      // 124: checkcast java/lang/String
      // 127: pop
      // 128: ldc_w "Whisper"
      // 12b: sipush 32413
      // 12e: ldc2_w 595871571484732153
      // 131: lload 1
      // 132: lxor
      // 133: pop2
      // 134: pop
      // 135: ldc_w "Privately message players on the server rather than post in public chat"
      // 138: ldc2_w -3674288780138421281
      // 13b: lload 1
      // 13c: pop2
      // 13d: pop2
      // 13e: checkcast java/lang/String
      // 141: pop
      // 142: ldc_w "Privately message players on the server rather than post in public chat"
      // 145: bipush 3
      // 146: bipush 4
      // 147: iand
      // 148: bipush 1
      // 149: dup
      // 14a: pop2
      // 14b: ldc2_w -3666334932525357797
      // 14e: lload 1
      // 14f: pop2
      // 150: pop2
      // 151: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 154: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 157: putfield org/rusherhack/client/impl/Module_A8CD24.Ź Lorg/rusherhack/core/setting/BooleanSetting;
      // 15a: new org/rusherhack/core/setting/StringSetting
      // 15d: aload 0
      // 15e: dup
      // 15f: pop2
      // 160: dup
      // 161: sipush 22019
      // 164: ldc2_w 193870592252789375
      // 167: lload 1
      // 168: lxor
      // 169: pop2
      // 16a: pop
      // 16b: ldc_w "Command"
      // 16e: ldc2_w -3666665873182418462
      // 171: lload 1
      // 172: pop2
      // 173: pop2
      // 174: checkcast java/lang/String
      // 177: pop
      // 178: ldc_w "Command"
      // 17b: sipush 469
      // 17e: ldc2_w 2239366736682915256
      // 181: lload 1
      // 182: lxor
      // 183: pop2
      // 184: pop
      // 185: ldc_w "msg"
      // 188: ldc2_w -3674288780138421281
      // 18b: lload 1
      // 18c: pop2
      // 18d: pop2
      // 18e: checkcast java/lang/String
      // 191: pop
      // 192: ldc_w "msg"
      // 195: invokespecial org/rusherhack/core/setting/StringSetting.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 198: putfield org/rusherhack/client/impl/Module_A8CD24.ɦ Lorg/rusherhack/core/setting/StringSetting;
      // 19b: new org/rusherhack/core/setting/NumberSetting
      // 19e: aload 0
      // 19f: dup
      // 1a0: pop2
      // 1a1: dup
      // 1a2: sipush 8443
      // 1a5: ldc2_w 537411124925674626
      // 1a8: lload 1
      // 1a9: lxor
      // 1aa: pop2
      // 1ab: pop
      // 1ac: ldc_w "Delay"
      // 1af: ldc2_w -3666665873182418462
      // 1b2: lload 1
      // 1b3: pop2
      // 1b4: pop2
      // 1b5: checkcast java/lang/String
      // 1b8: pop
      // 1b9: ldc_w "Delay"
      // 1bc: ldc2_w 5.0
      // 1bf: ldc2_w -3674674757602236225
      // 1c2: lload 1
      // 1c3: pop2
      // 1c4: pop2
      // 1c5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1c8: ldc2_w 0.1
      // 1cb: ldc2_w -3674674757602236225
      // 1ce: lload 1
      // 1cf: pop2
      // 1d0: pop2
      // 1d1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1d4: ldc2_w 30.0
      // 1d7: ldc2_w -3674674757602236225
      // 1da: lload 1
      // 1db: pop2
      // 1dc: pop2
      // 1dd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1e0: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 1e3: putfield org/rusherhack/client/impl/Module_A8CD24.ք Lorg/rusherhack/core/setting/NumberSetting;
      // 1e6: new org/rusherhack/core/setting/NumberSetting
      // 1e9: aload 0
      // 1ea: dup
      // 1eb: pop2
      // 1ec: dup
      // 1ed: sipush 32397
      // 1f0: ldc2_w 2459585015772408572
      // 1f3: lload 1
      // 1f4: lxor
      // 1f5: pop2
      // 1f6: pop
      // 1f7: ldc_w "RandomDelay"
      // 1fa: ldc2_w -3674288780138421281
      // 1fd: lload 1
      // 1fe: pop2
      // 1ff: pop2
      // 200: checkcast java/lang/String
      // 203: pop
      // 204: ldc_w "RandomDelay"
      // 207: dconst_0
      // 208: ldc2_w -3674674757602236225
      // 20b: lload 1
      // 20c: pop2
      // 20d: pop2
      // 20e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 211: dconst_0
      // 212: ldc2_w -3674674757602236225
      // 215: lload 1
      // 216: pop2
      // 217: pop2
      // 218: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 21b: ldc2_w 10.0
      // 21e: ldc2_w -3674674757602236225
      // 221: lload 1
      // 222: pop2
      // 223: pop2
      // 224: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 227: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 22a: putfield org/rusherhack/client/impl/Module_A8CD24.Ɂ Lorg/rusherhack/core/setting/NumberSetting;
      // 22d: new org/rusherhack/core/utils/Timer
      // 230: aload 0
      // 231: dup
      // 232: pop2
      // 233: dup
      // 234: invokespecial org/rusherhack/core/utils/Timer.<init> ()V
      // 237: putfield org/rusherhack/client/impl/Module_A8CD24.ǫ Lorg/rusherhack/core/utils/Timer;
      // 23a: bipush 1
      // 23b: dup
      // 23c: pop2
      // 23d: ldc2_w -3670002163175669073
      // 240: lload 1
      // 241: pop2
      // 242: pop2
      // 243: putfield org/rusherhack/client/impl/Module_A8CD24.ϥ I
      // 246: new org/rusherhack/client/impl/C_ABBC37
      // 249: aload 0
      // 24a: dup
      // 24b: pop2
      // 24c: dup
      // 24d: invokespecial org/rusherhack/client/impl/C_ABBC37.<init> ()V
      // 250: putfield org/rusherhack/client/impl/Module_A8CD24.ź Lorg/rusherhack/client/impl/C_ABBC37;
      // 253: ldc2_w -3666665873182418462
      // 256: lload 1
      // 257: pop2
      // 258: pop2
      // 259: checkcast java/lang/String
      // 25c: invokestatic org/rusherhack/client/api/feature/command/arg/EnchantReference.$ (Ljava/lang/String;)Ljava/lang/String;
      // 25f: sipush 19304
      // 262: ldc2_w 7809578521958047516
      // 265: lload 1
      // 266: lxor
      // 267: pop2
      // 268: pop
      // 269: ldc_w "default"
      // 26c: ldc2_w -3674288780138421281
      // 26f: lload 1
      // 270: pop2
      // 271: pop2
      // 272: checkcast java/lang/String
      // 275: pop
      // 276: ldc_w "default"
      // 279: ldc2_w -3673973292478631648
      // 27c: lload 1
      // 27d: pop2
      // 27e: pop2
      // 27f: checkcast java/lang/String
      // 282: checkcast java/lang/String
      // 285: invokestatic org/rusherhack/client/api/config/TextConfiguration.createConfiguration (Ljava/lang/String;Ljava/lang/String;)Lorg/rusherhack/client/api/config/TextConfiguration;
      // 288: ldc2_w -3670340804003198975
      // 28b: lload 1
      // 28c: pop2
      // 28d: pop2
      // 28e: invokevirtual org/rusherhack/client/api/config/TextConfiguration.allowNewLines ()Lorg/rusherhack/client/api/config/TextConfiguration;
      // 291: ldc2_w -3669469996903085254
      // 294: lload 1
      // 295: pop2
      // 296: pop2
      // 297: putfield org/rusherhack/client/impl/Module_A8CD24.թ Lorg/rusherhack/client/api/config/TextConfiguration;
      // 29a: ldc2_w -3667246359978288709
      // 29d: lload 1
      // 29e: pop2
      // 29f: pop2
      // 2a0: getfield org/rusherhack/client/impl/Module_A8CD24.Ź Lorg/rusherhack/core/setting/BooleanSetting;
      // 2a3: bipush 4
      // 2a4: bipush 5
      // 2a5: ixor
      // 2a6: dup
      // 2a7: dup
      // 2a8: pop2
      // 2a9: anewarray 260
      // 2ac: bipush 1
      // 2ad: dup
      // 2ae: pop2
      // 2af: dup
      // 2b0: bipush 5
      // 2b1: bipush 3
      // 2b2: ishr
      // 2b3: bipush 1
      // 2b4: dup
      // 2b5: pop2
      // 2b6: aload 0
      // 2b7: ldc2_w -3668501363724465411
      // 2ba: lload 1
      // 2bb: pop2
      // 2bc: pop2
      // 2bd: getfield org/rusherhack/client/impl/Module_A8CD24.ɦ Lorg/rusherhack/core/setting/StringSetting;
      // 2c0: aastore
      // 2c1: ldc2_w -3674759704674023357
      // 2c4: lload 1
      // 2c5: invokedynamic ã (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_A8CD24.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ca: astore 3
      // 2cb: aload 0
      // 2cc: dup
      // 2cd: ldc2_w -3669469996903085254
      // 2d0: lload 1
      // 2d1: pop2
      // 2d2: pop2
      // 2d3: getfield org/rusherhack/client/impl/Module_A8CD24.թ Lorg/rusherhack/client/api/config/TextConfiguration;
      // 2d6: ldc2_w -3668560850741475054
      // 2d9: lload 1
      // 2da: pop2
      // 2db: pop2
      // 2dc: invokevirtual org/rusherhack/client/api/config/Configuration.getFile ()Ljava/io/File;
      // 2df: ldc2_w -3666167498536757719
      // 2e2: lload 1
      // 2e3: pop2
      // 2e4: pop2
      // 2e5: invokevirtual java/io/File.exists ()Z
      // 2e8: aload 3
      // 2e9: ifnonnull 316
      // 2ec: ifne 315
      // 2ef: goto 2ff
      // 2f2: ldc2_w -3669678468700959871
      // 2f5: lload 1
      // 2f6: pop2
      // 2f7: pop2
      // 2f8: checkcast net/minecraft/class_151
      // 2fb: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2fe: athrow
      // 2ff: bipush 5
      // 300: bipush 2
      // 301: ishr
      // 302: dup
      // 303: dup
      // 304: pop2
      // 305: goto 319
      // 308: ldc2_w -3669678468700959871
      // 30b: lload 1
      // 30c: pop2
      // 30d: pop2
      // 30e: checkcast net/minecraft/class_151
      // 311: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 314: athrow
      // 315: bipush 0
      // 316: bipush 1
      // 317: dup
      // 318: pop2
      // 319: ldc2_w -3668999108761406646
      // 31c: lload 1
      // 31d: pop2
      // 31e: pop2
      // 31f: invokevirtual org/rusherhack/client/impl/Module_A8CD24.ɮ (Z)V
      // 322: bipush 5
      // 323: aload 0
      // 324: dup_x1
      // 325: ldc2_w -3670127079736977623
      // 328: lload 1
      // 329: pop2
      // 32a: pop2
      // 32b: invokevirtual org/rusherhack/client/impl/Module_A8CD24.Γ ()V
      // 32e: bipush 1
      // 32f: dup
      // 330: pop2
      // 331: anewarray 260
      // 334: bipush 1
      // 335: dup
      // 336: pop2
      // 337: dup
      // 338: bipush 5
      // 339: bipush 3
      // 33a: ishr
      // 33b: bipush 1
      // 33c: dup
      // 33d: pop2
      // 33e: aload 0
      // 33f: ldc2_w -3668302505653761219
      // 342: lload 1
      // 343: pop2
      // 344: pop2
      // 345: getfield org/rusherhack/client/impl/Module_A8CD24.Ӧ Lorg/rusherhack/core/setting/StringSetting;
      // 348: aastore
      // 349: dup
      // 34a: bipush 5
      // 34b: bipush 2
      // 34c: ishr
      // 34d: dup
      // 34e: dup
      // 34f: pop2
      // 350: aload 0
      // 351: ldc2_w -3674561068254441326
      // 354: lload 1
      // 355: pop2
      // 356: pop2
      // 357: getfield org/rusherhack/client/impl/Module_A8CD24.υ Lorg/rusherhack/core/setting/EnumSetting;
      // 35a: aastore
      // 35b: dup
      // 35c: bipush 2
      // 35d: bipush 1
      // 35e: dup
      // 35f: pop2
      // 360: aload 0
      // 361: ldc2_w -3667246359978288709
      // 364: lload 1
      // 365: pop2
      // 366: pop2
      // 367: getfield org/rusherhack/client/impl/Module_A8CD24.Ź Lorg/rusherhack/core/setting/BooleanSetting;
      // 36a: aastore
      // 36b: dup
      // 36c: bipush 3
      // 36d: bipush 1
      // 36e: dup
      // 36f: pop2
      // 370: aload 0
      // 371: ldc2_w -3666607717303887506
      // 374: lload 1
      // 375: pop2
      // 376: pop2
      // 377: getfield org/rusherhack/client/impl/Module_A8CD24.ք Lorg/rusherhack/core/setting/NumberSetting;
      // 37a: aastore
      // 37b: dup
      // 37c: bipush 4
      // 37d: bipush 1
      // 37e: dup
      // 37f: pop2
      // 380: aload 0
      // 381: ldc2_w -3667410168675690833
      // 384: lload 1
      // 385: pop2
      // 386: pop2
      // 387: getfield org/rusherhack/client/impl/Module_A8CD24.Ɂ Lorg/rusherhack/core/setting/NumberSetting;
      // 38a: aastore
      // 38b: ldc2_w -3669095948048292472
      // 38e: lload 1
      // 38f: invokedynamic ã (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_A8CD24.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 394: return
   }

   private void Ā(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_A8CD24.a J
      // 003: ldc2_w 2584299797594
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 9072137394237866065
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: sipush 17302
      // 01b: ldc2_w 8593673847266830088
      // 01e: lload 2
      // 01f: lxor
      // 020: pop2
      // 021: pop
      // 022: ldc_w "~C#_&^/n2]#H'C|"
      // 025: ldc2_w 9071705866198690074
      // 028: lload 2
      // 029: pop2
      // 02a: pop2
      // 02b: checkcast java/lang/String
      // 02e: pop
      // 02f: ldc_w "<random_player>"
      // 032: ldc2_w 9072925556155998190
      // 035: lload 2
      // 036: pop2
      // 037: pop2
      // 038: checkcast java/lang/CharSequence
      // 03b: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 03e: aload 4
      // 040: ifnonnull 0d3
      // 043: ifeq 0ac
      // 046: goto 056
      // 049: ldc2_w 9073311082119805817
      // 04c: lload 2
      // 04d: pop2
      // 04e: pop2
      // 04f: checkcast net/minecraft/class_151
      // 052: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 055: athrow
      // 056: aload 1
      // 057: aconst_null
      // 058: ldc2_w 9074564117724558785
      // 05b: lload 2
      // 05c: pop2
      // 05d: pop2
      // 05e: checkcast java/util/function/Predicate
      // 061: invokevirtual org/rusherhack/client/impl/Module_A8CD24.ϔ (Ljava/util/function/Predicate;)Ljava/lang/String;
      // 064: dup
      // 065: astore 5
      // 067: aload 4
      // 069: ifnonnull 0ad
      // 06c: ifnull 0ac
      // 06f: goto 07f
      // 072: ldc2_w 9073311082119805817
      // 075: lload 2
      // 076: pop2
      // 077: pop2
      // 078: checkcast net/minecraft/class_151
      // 07b: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07e: athrow
      // 07f: aload 0
      // 080: sipush 19117
      // 083: ldc2_w 392065746578599461
      // 086: lload 2
      // 087: lxor
      // 088: pop2
      // 089: pop
      // 08a: ldc_w "<random_player>"
      // 08d: ldc2_w 9077571749143827239
      // 090: lload 2
      // 091: pop2
      // 092: pop2
      // 093: checkcast java/lang/String
      // 096: pop
      // 097: ldc_w "<random_player>"
      // 09a: aload 5
      // 09c: ldc2_w 9073667345942039495
      // 09f: lload 2
      // 0a0: pop2
      // 0a1: pop2
      // 0a2: checkcast java/lang/CharSequence
      // 0a5: checkcast java/lang/CharSequence
      // 0a8: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 0ab: astore 0
      // 0ac: aload 0
      // 0ad: sipush 2360
      // 0b0: ldc2_w 2729853402006531510
      // 0b3: lload 2
      // 0b4: lxor
      // 0b5: pop2
      // 0b6: pop
      // 0b7: ldc_w "<random_player_friend>"
      // 0ba: ldc2_w 9071705866198690074
      // 0bd: lload 2
      // 0be: pop2
      // 0bf: pop2
      // 0c0: checkcast java/lang/String
      // 0c3: pop
      // 0c4: ldc_w "<random_player_friend>"
      // 0c7: ldc2_w 9072925556155998190
      // 0ca: lload 2
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: checkcast java/lang/CharSequence
      // 0d0: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 0d3: aload 4
      // 0d5: ifnonnull 16c
      // 0d8: ifeq 145
      // 0db: goto 0eb
      // 0de: ldc2_w 9073311082119805817
      // 0e1: lload 2
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: checkcast net/minecraft/class_151
      // 0e7: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ea: athrow
      // 0eb: aload 1
      // 0ec: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_A8CD24.lambda$sendMessage$1 (Lnet/minecraft/class_640;)Z, (Lnet/minecraft/class_640;)Z ]
      // 0f1: ldc2_w 9074564117724558785
      // 0f4: lload 2
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: checkcast java/util/function/Predicate
      // 0fa: invokevirtual org/rusherhack/client/impl/Module_A8CD24.ϔ (Ljava/util/function/Predicate;)Ljava/lang/String;
      // 0fd: dup
      // 0fe: astore 5
      // 100: aload 4
      // 102: ifnonnull 146
      // 105: ifnull 145
      // 108: goto 118
      // 10b: ldc2_w 9073311082119805817
      // 10e: lload 2
      // 10f: pop2
      // 110: pop2
      // 111: checkcast net/minecraft/class_151
      // 114: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 117: athrow
      // 118: aload 0
      // 119: sipush 15366
      // 11c: ldc2_w 8153662088321308825
      // 11f: lload 2
      // 120: lxor
      // 121: pop2
      // 122: pop
      // 123: ldc_w "<random_player_friend>"
      // 126: ldc2_w 9077571749143827239
      // 129: lload 2
      // 12a: pop2
      // 12b: pop2
      // 12c: checkcast java/lang/String
      // 12f: pop
      // 130: ldc_w "<random_player_friend>"
      // 133: aload 5
      // 135: ldc2_w 9073667345942039495
      // 138: lload 2
      // 139: pop2
      // 13a: pop2
      // 13b: checkcast java/lang/CharSequence
      // 13e: checkcast java/lang/CharSequence
      // 141: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 144: astore 0
      // 145: aload 0
      // 146: sipush 15367
      // 149: ldc2_w 911704613860284560
      // 14c: lload 2
      // 14d: lxor
      // 14e: pop2
      // 14f: pop
      // 150: ldc_w "<random_player_nonfriend>"
      // 153: ldc2_w 9071705866198690074
      // 156: lload 2
      // 157: pop2
      // 158: pop2
      // 159: checkcast java/lang/String
      // 15c: pop
      // 15d: ldc_w "<random_player_nonfriend>"
      // 160: ldc2_w 9072925556155998190
      // 163: lload 2
      // 164: pop2
      // 165: pop2
      // 166: checkcast java/lang/CharSequence
      // 169: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 16c: aload 4
      // 16e: ifnonnull 205
      // 171: ifeq 1de
      // 174: goto 184
      // 177: ldc2_w 9073311082119805817
      // 17a: lload 2
      // 17b: pop2
      // 17c: pop2
      // 17d: checkcast net/minecraft/class_151
      // 180: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 183: athrow
      // 184: aload 1
      // 185: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_A8CD24.lambda$sendMessage$2 (Lnet/minecraft/class_640;)Z, (Lnet/minecraft/class_640;)Z ]
      // 18a: ldc2_w 9074564117724558785
      // 18d: lload 2
      // 18e: pop2
      // 18f: pop2
      // 190: checkcast java/util/function/Predicate
      // 193: invokevirtual org/rusherhack/client/impl/Module_A8CD24.ϔ (Ljava/util/function/Predicate;)Ljava/lang/String;
      // 196: dup
      // 197: astore 5
      // 199: aload 4
      // 19b: ifnonnull 1df
      // 19e: ifnull 1de
      // 1a1: goto 1b1
      // 1a4: ldc2_w 9073311082119805817
      // 1a7: lload 2
      // 1a8: pop2
      // 1a9: pop2
      // 1aa: checkcast net/minecraft/class_151
      // 1ad: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b0: athrow
      // 1b1: aload 0
      // 1b2: sipush 15266
      // 1b5: ldc2_w 7292836196433076002
      // 1b8: lload 2
      // 1b9: lxor
      // 1ba: pop2
      // 1bb: pop
      // 1bc: ldc_w "<random_player_nonfriend>"
      // 1bf: ldc2_w 9077571749143827239
      // 1c2: lload 2
      // 1c3: pop2
      // 1c4: pop2
      // 1c5: checkcast java/lang/String
      // 1c8: pop
      // 1c9: ldc_w "<random_player_nonfriend>"
      // 1cc: aload 5
      // 1ce: ldc2_w 9073667345942039495
      // 1d1: lload 2
      // 1d2: pop2
      // 1d3: pop2
      // 1d4: checkcast java/lang/CharSequence
      // 1d7: checkcast java/lang/CharSequence
      // 1da: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1dd: astore 0
      // 1de: aload 0
      // 1df: sipush 7988
      // 1e2: ldc2_w 8870508179932494754
      // 1e5: lload 2
      // 1e6: lxor
      // 1e7: pop2
      // 1e8: pop
      // 1e9: ldc_w "<random_player_enemy>"
      // 1ec: ldc2_w 9071705866198690074
      // 1ef: lload 2
      // 1f0: pop2
      // 1f1: pop2
      // 1f2: checkcast java/lang/String
      // 1f5: pop
      // 1f6: ldc_w "<random_player_enemy>"
      // 1f9: ldc2_w 9072925556155998190
      // 1fc: lload 2
      // 1fd: pop2
      // 1fe: pop2
      // 1ff: checkcast java/lang/CharSequence
      // 202: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 205: aload 4
      // 207: ifnonnull 295
      // 20a: ifeq 276
      // 20d: goto 21d
      // 210: ldc2_w 9073311082119805817
      // 213: lload 2
      // 214: pop2
      // 215: pop2
      // 216: checkcast net/minecraft/class_151
      // 219: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 21c: athrow
      // 21d: aload 1
      // 21e: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_A8CD24.lambda$sendMessage$3 (Lnet/minecraft/class_640;)Z, (Lnet/minecraft/class_640;)Z ]
      // 223: ldc2_w 9074564117724558785
      // 226: lload 2
      // 227: pop2
      // 228: pop2
      // 229: checkcast java/util/function/Predicate
      // 22c: invokevirtual org/rusherhack/client/impl/Module_A8CD24.ϔ (Ljava/util/function/Predicate;)Ljava/lang/String;
      // 22f: dup
      // 230: astore 5
      // 232: aload 4
      // 234: ifnonnull 289
      // 237: ifnull 276
      // 23a: goto 24a
      // 23d: ldc2_w 9073311082119805817
      // 240: lload 2
      // 241: pop2
      // 242: pop2
      // 243: checkcast net/minecraft/class_151
      // 246: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 249: athrow
      // 24a: aload 0
      // 24b: bipush 78
      // 24d: ldc2_w 3667166175339521221
      // 250: lload 2
      // 251: lxor
      // 252: pop2
      // 253: pop
      // 254: ldc_w "<random_player_enemy>"
      // 257: ldc2_w 9077571749143827239
      // 25a: lload 2
      // 25b: pop2
      // 25c: pop2
      // 25d: checkcast java/lang/String
      // 260: pop
      // 261: ldc_w "<random_player_enemy>"
      // 264: aload 5
      // 266: ldc2_w 9073667345942039495
      // 269: lload 2
      // 26a: pop2
      // 26b: pop2
      // 26c: checkcast java/lang/CharSequence
      // 26f: checkcast java/lang/CharSequence
      // 272: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 275: astore 0
      // 276: aload 1
      // 277: ldc2_w 9071125302672222531
      // 27a: lload 2
      // 27b: pop2
      // 27c: pop2
      // 27d: getfield org/rusherhack/client/impl/Module_A8CD24.Ź Lorg/rusherhack/core/setting/BooleanSetting;
      // 280: ldc2_w 9077472250058657258
      // 283: lload 2
      // 284: pop2
      // 285: pop2
      // 286: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 289: checkcast java/lang/Boolean
      // 28c: ldc2_w 9078111351138433617
      // 28f: lload 2
      // 290: pop2
      // 291: pop2
      // 292: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 295: aload 4
      // 297: ifnonnull 320
      // 29a: ifeq 303
      // 29d: goto 2ad
      // 2a0: ldc2_w 9073311082119805817
      // 2a3: lload 2
      // 2a4: pop2
      // 2a5: pop2
      // 2a6: checkcast net/minecraft/class_151
      // 2a9: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2ac: athrow
      // 2ad: aload 1
      // 2ae: aconst_null
      // 2af: ldc2_w 9074564117724558785
      // 2b2: lload 2
      // 2b3: pop2
      // 2b4: pop2
      // 2b5: checkcast java/util/function/Predicate
      // 2b8: invokevirtual org/rusherhack/client/impl/Module_A8CD24.ϔ (Ljava/util/function/Predicate;)Ljava/lang/String;
      // 2bb: astore 5
      // 2bd: ldc2_w 9073185582738963355
      // 2c0: lload 2
      // 2c1: pop2
      // 2c2: pop2
      // 2c3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2c6: ldc2_w 9071187162426342953
      // 2c9: lload 2
      // 2ca: pop2
      // 2cb: pop2
      // 2cc: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2cf: ldc2_w 9072845889193595706
      // 2d2: lload 2
      // 2d3: pop2
      // 2d4: pop2
      // 2d5: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 2d8: aload 1
      // 2d9: ldc2_w 9074352792010324485
      // 2dc: lload 2
      // 2dd: pop2
      // 2de: pop2
      // 2df: getfield org/rusherhack/client/impl/Module_A8CD24.ɦ Lorg/rusherhack/core/setting/StringSetting;
      // 2e2: ldc2_w 9077472250058657258
      // 2e5: lload 2
      // 2e6: pop2
      // 2e7: pop2
      // 2e8: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2eb: checkcast java/lang/String
      // 2ee: aload 5
      // 2f0: aload 0
      // 2f1: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001 \u0001 \u0001" ]
      // 2f6: ldc2_w 9070622038735687121
      // 2f9: lload 2
      // 2fa: pop2
      // 2fb: pop2
      // 2fc: checkcast java/lang/String
      // 2ff: invokevirtual net/minecraft/class_634.method_45730 (Ljava/lang/String;)V
      // 302: return
      // 303: aload 0
      // 304: ldc_w "m"
      // 307: ldc2_w 9071705866198690074
      // 30a: lload 2
      // 30b: pop2
      // 30c: pop2
      // 30d: checkcast java/lang/String
      // 310: pop
      // 311: ldc_w "/"
      // 314: ldc2_w 9070781114739691714
      // 317: lload 2
      // 318: pop2
      // 319: pop2
      // 31a: checkcast java/lang/String
      // 31d: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 320: aload 4
      // 322: ifnonnull 352
      // 325: ifeq 3a0
      // 328: goto 338
      // 32b: ldc2_w 9073311082119805817
      // 32e: lload 2
      // 32f: pop2
      // 330: pop2
      // 331: checkcast net/minecraft/class_151
      // 334: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 337: athrow
      // 338: aload 0
      // 339: ldc2_w 9070539596443211227
      // 33c: lload 2
      // 33d: pop2
      // 33e: pop2
      // 33f: invokevirtual java/lang/String.length ()I
      // 342: goto 352
      // 345: ldc2_w 9073311082119805817
      // 348: lload 2
      // 349: pop2
      // 34a: pop2
      // 34b: checkcast net/minecraft/class_151
      // 34e: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 351: athrow
      // 352: bipush 2
      // 353: bipush 3
      // 354: ixor
      // 355: dup
      // 356: dup
      // 357: pop2
      // 358: if_icmple 3a0
      // 35b: ldc2_w 9073185582738963355
      // 35e: lload 2
      // 35f: pop2
      // 360: pop2
      // 361: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 364: ldc2_w 9071187162426342953
      // 367: lload 2
      // 368: pop2
      // 369: pop2
      // 36a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 36d: ldc2_w 9072845889193595706
      // 370: lload 2
      // 371: pop2
      // 372: pop2
      // 373: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 376: aload 0
      // 377: bipush 3
      // 378: bipush 5
      // 379: iand
      // 37a: dup
      // 37b: dup
      // 37c: pop2
      // 37d: ldc2_w 9071728948369647523
      // 380: lload 2
      // 381: pop2
      // 382: pop2
      // 383: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
      // 386: ldc2_w 9070622038735687121
      // 389: lload 2
      // 38a: pop2
      // 38b: pop2
      // 38c: checkcast java/lang/String
      // 38f: invokevirtual net/minecraft/class_634.method_45730 (Ljava/lang/String;)V
      // 392: return
      // 393: ldc2_w 9073311082119805817
      // 396: lload 2
      // 397: pop2
      // 398: pop2
      // 399: checkcast net/minecraft/class_151
      // 39c: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 39f: athrow
      // 3a0: ldc2_w 9073185582738963355
      // 3a3: lload 2
      // 3a4: pop2
      // 3a5: pop2
      // 3a6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3a9: ldc2_w 9071187162426342953
      // 3ac: lload 2
      // 3ad: pop2
      // 3ae: pop2
      // 3af: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 3b2: ldc2_w 9072845889193595706
      // 3b5: lload 2
      // 3b6: pop2
      // 3b7: pop2
      // 3b8: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 3bb: aload 0
      // 3bc: ldc2_w 9072701823467703770
      // 3bf: lload 2
      // 3c0: pop2
      // 3c1: pop2
      // 3c2: checkcast java/lang/String
      // 3c5: invokevirtual net/minecraft/class_634.method_45729 (Ljava/lang/String;)V
      // 3c8: return
   }

   public ModuleCommand Օ() {
      return new C_8838FA(this, this);
   }

   public static void Џ(String var0) {
      ƴ = var0;
   }

   public static String i() {
      return ƴ;
   }

   static {
      long var9 = a ^ 40435249003480L;
      b();
      long var10001 = 4209872444893237610L;
      Џ((String)null);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[27];
      int var5 = 0;
      String var4 = "ò*áW\u0085%¯íµÜ\bÿOÜ`,Øò\u009bû\u0083Ü±Gß¹Ðbl}\u00876\u0096\u0016\bA¿·1ø\u001e\u0098n\b\u009eÝ\u0005|2\u0083È\f)\u007f\u0094ñR\u0007Õ\u0086ìv\u0019=(\u0018Þ\u0002\u0002V6*ï¦I®sóñ\u008ah1\u000b¯\u00889\u001f\u009aX\u0087T2øÛäü~\u008fS\u0088\u009eÙ\u001f8h º¶¸Ýß\u008cz\u0003ÈÒÈd\u0094x¿Ù±Ìb\u009aüÆ½\t\u0000Õ\u0083Í:¦¥\u009b\u0010,\u009fðñVs\u0082í<\u0019øÙ(\u001e.d(£è8\u00915\u001e\u0083ÓA[Ä\u009f=òí\u0013é%óÀ\u0095\u0017\u0093¯YÈ¼§G\u009eò¾W\fëFxj\u008c¯ Ó{>q\u0084\u0095Ö-`j§)x*¦1\u007fÌ¡\"Ã\u007f\u001f8\u0003m\u008b.\u0086ÆÌ. \u0085ÇÆj\u001exEÈz¶°\u0096kæÊîKAp)U!\u00965òÕ¯\\N;ÇÃ ü\u0084\u0083\u0093\u000e©l6»\u0097Z»\u0019\nù~\u009c´.\"þÞµ\u0011\u0080\"\u0094Ú§I7d\u0010ã\b&l\u007f\u0087\f\u0000ÅäÞÀÇwÀ`\u0010C\u0085B\u0099¡À«®¨\u0005ÈÝ\u0006Y\u009ch\u0010Ý\u0084\u0095×2\u0007\u009a\u008f&¸²é¶Wø5\u0010þ\u001cý\u0017ëÔ°\u0088MW°}é\u0000Ì=\u0010þÍo¯4W®ì_í~CæÔì\u0084\u0010ê85ß«º\r.k\u009cuº\u009a\u000e\u008f\t\u0010Ëô\u0091Å#aÚ\u0004¬ú\u009bp<\u0005PH0Ì¸\u0017\u0004\u0002zúÓÿ\u0001¬Í\u0082[\u0083ý\u009c$»\f\u008b$¿oÄ`ê\u001dq\u00adK\u008e\u0001\u0018]'=SPÄà¬HGM,\u008d\u009e(\u001a-zx»\u001c¡Û\u0010ªÀ1\u0006_Ñ{úÄÎ;AM7\u001aü\u0006\u0095^ðKk\u0084ØÞU\u009a{\u009dÓ\u009a \u009bù\u0001¿(Q\u0002dª\u001a\u0018Ðº½\u0085p4|Ëâ#\u0088]NÐ$}<\u0007õrs\u0010éÕf`Á§\u0011§\u009bE´ïòÙ\u0000À\u00800È\u0099Sõ»Qå8gkÝïËªï³Å\u001eÓ\t\u0010\u0087Éòo²á¼ík\u001aY\u0006YÁ¤b¹\u000eáÉº©\u009c\u001d\u001f\u008c\u009bj_\u0001lÌF\u0016\u0091Hõ,\"\u0006u\u009dy\u008e\u000fK\u009eû\u008eD»hæ\u0096\u0004þ\\´\u008bBÒ\u0087Ã´S\u001b\u0014tt\rR\"Ú\u0089¹\u009e¼à\u009aJ\u008bx\u008a\u008awâý4ðQ¼\u0085®Ý\u001d³Eþ\u001dº*ðµ\u0095TB\u0010k\u0017sn°\u000fØs\u0086§Üàó.\u009f\u001f\u0010)ÍS\u0097Ï\u0013@½\fD©$\u0085\u0019\u0017+`-lS\u0018µ\u0097\u008a©õ¨\u008c%¨\u009f£ kÒç\u001f\u0004clà\u0003¨¢´²¼±\n\u0012Ì\b>\u0088GËr\u009aÚX®£¥\u000bÏüü7DÐ\u008f|ÜrÚ\u00888])\u0015Ý\f\u009b³Nq\u0095\u001ck'2À8Þ[\u0092êxß¯a\u009bé\u001fµëU\u001b\\Áiï/\u0010\rÓ\u008d¬\u0010[Xhíùs\u0097.û\u009b[8Ñ\u0098²\u008a4'\u000b\u0097\u0010Wo÷Ã\u00966B xïI{\u0006\u000b£Ý6]\u0014ü¬ô\u0090ý$rp/\u008b*{íx\u0015&£\u0015y¶\u0005-ç¬¨¯Ú¨";
      int var6 = "ò*áW\u0085%¯íµÜ\bÿOÜ`,Øò\u009bû\u0083Ü±Gß¹Ðbl}\u00876\u0096\u0016\bA¿·1ø\u001e\u0098n\b\u009eÝ\u0005|2\u0083È\f)\u007f\u0094ñR\u0007Õ\u0086ìv\u0019=(\u0018Þ\u0002\u0002V6*ï¦I®sóñ\u008ah1\u000b¯\u00889\u001f\u009aX\u0087T2øÛäü~\u008fS\u0088\u009eÙ\u001f8h º¶¸Ýß\u008cz\u0003ÈÒÈd\u0094x¿Ù±Ìb\u009aüÆ½\t\u0000Õ\u0083Í:¦¥\u009b\u0010,\u009fðñVs\u0082í<\u0019øÙ(\u001e.d(£è8\u00915\u001e\u0083ÓA[Ä\u009f=òí\u0013é%óÀ\u0095\u0017\u0093¯YÈ¼§G\u009eò¾W\fëFxj\u008c¯ Ó{>q\u0084\u0095Ö-`j§)x*¦1\u007fÌ¡\"Ã\u007f\u001f8\u0003m\u008b.\u0086ÆÌ. \u0085ÇÆj\u001exEÈz¶°\u0096kæÊîKAp)U!\u00965òÕ¯\\N;ÇÃ ü\u0084\u0083\u0093\u000e©l6»\u0097Z»\u0019\nù~\u009c´.\"þÞµ\u0011\u0080\"\u0094Ú§I7d\u0010ã\b&l\u007f\u0087\f\u0000ÅäÞÀÇwÀ`\u0010C\u0085B\u0099¡À«®¨\u0005ÈÝ\u0006Y\u009ch\u0010Ý\u0084\u0095×2\u0007\u009a\u008f&¸²é¶Wø5\u0010þ\u001cý\u0017ëÔ°\u0088MW°}é\u0000Ì=\u0010þÍo¯4W®ì_í~CæÔì\u0084\u0010ê85ß«º\r.k\u009cuº\u009a\u000e\u008f\t\u0010Ëô\u0091Å#aÚ\u0004¬ú\u009bp<\u0005PH0Ì¸\u0017\u0004\u0002zúÓÿ\u0001¬Í\u0082[\u0083ý\u009c$»\f\u008b$¿oÄ`ê\u001dq\u00adK\u008e\u0001\u0018]'=SPÄà¬HGM,\u008d\u009e(\u001a-zx»\u001c¡Û\u0010ªÀ1\u0006_Ñ{úÄÎ;AM7\u001aü\u0006\u0095^ðKk\u0084ØÞU\u009a{\u009dÓ\u009a \u009bù\u0001¿(Q\u0002dª\u001a\u0018Ðº½\u0085p4|Ëâ#\u0088]NÐ$}<\u0007õrs\u0010éÕf`Á§\u0011§\u009bE´ïòÙ\u0000À\u00800È\u0099Sõ»Qå8gkÝïËªï³Å\u001eÓ\t\u0010\u0087Éòo²á¼ík\u001aY\u0006YÁ¤b¹\u000eáÉº©\u009c\u001d\u001f\u008c\u009bj_\u0001lÌF\u0016\u0091Hõ,\"\u0006u\u009dy\u008e\u000fK\u009eû\u008eD»hæ\u0096\u0004þ\\´\u008bBÒ\u0087Ã´S\u001b\u0014tt\rR\"Ú\u0089¹\u009e¼à\u009aJ\u008bx\u008a\u008awâý4ðQ¼\u0085®Ý\u001d³Eþ\u001dº*ðµ\u0095TB\u0010k\u0017sn°\u000fØs\u0086§Üàó.\u009f\u001f\u0010)ÍS\u0097Ï\u0013@½\fD©$\u0085\u0019\u0017+`-lS\u0018µ\u0097\u008a©õ¨\u008c%¨\u009f£ kÒç\u001f\u0004clà\u0003¨¢´²¼±\n\u0012Ì\b>\u0088GËr\u009aÚX®£¥\u000bÏüü7DÐ\u008f|ÜrÚ\u00888])\u0015Ý\f\u009b³Nq\u0095\u001ck'2À8Þ[\u0092êxß¯a\u009bé\u001fµëU\u001b\\Áiï/\u0010\rÓ\u008d¬\u0010[Xhíùs\u0097.û\u009b[8Ñ\u0098²\u008a4'\u000b\u0097\u0010Wo÷Ã\u00966B xïI{\u0006\u000b£Ý6]\u0014ü¬ô\u0090ý$rp/\u008b*{íx\u0015&£\u0015y¶\u0005-ç¬¨¯Ú¨"
         .length();
      char var3 = '@';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var4.substring(++var12, var12 + var3);
         byte var15 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var13.getBytes("ISO-8859-1"));
            String var20 = a(var8).intern();
            switch (var15) {
               case 0:
                  var7[var5++] = var20;
                  if ((var12 += var3) >= var6) {
                     b = var7;
                     c = new String[27];
                     return;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var20;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = "¼Ì\u0099V»×Q-\u0018\u0012\u001aÅ|h\u0015Àì\u0092qi®Jgßå?´ÃiP.Æ\u001cÇÖ*â¼\u0094³\u0010ë3\u001fEÄs*F\u0004£\u0003\u007fò\u0000ô-";
                  var6 = "¼Ì\u0099V»×Q-\u0018\u0012\u001aÅ|h\u0015Àì\u0092qi®Jgßå?´ÃiP.Æ\u001cÇÖ*â¼\u0094³\u0010ë3\u001fEÄs*F\u0004£\u0003\u007fò\u0000ô-"
                     .length();
                  var3 = '(';
                  var12 = -1;
            }

            var13 = var4.substring(++var12, var12 + var3);
            var15 = 0;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 22907;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_A8CD24", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_A8CD24" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      } else {
         Object var5 = f[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 3;
               case 1 -> 13;
               case 2 -> 43;
               case 3 -> 16;
               case 4 -> 30;
               case 5 -> 4;
               case 6 -> 9;
               case 7 -> 2;
               case 8 -> 62;
               case 9 -> 25;
               case 10 -> 46;
               case 11 -> 44;
               case 12 -> 26;
               case 13 -> 31;
               case 14 -> 27;
               case 15 -> 18;
               case 16 -> 49;
               case 17 -> 32;
               case 18 -> 51;
               case 19 -> 63;
               case 20 -> 15;
               case 21 -> 21;
               case 22 -> 33;
               case 23 -> 24;
               case 24 -> 22;
               case 25 -> 54;
               case 26 -> 53;
               case 27 -> 28;
               case 28 -> 1;
               case 29 -> 12;
               case 30 -> 19;
               case 31 -> 29;
               case 32 -> 41;
               case 33 -> 61;
               case 34 -> 60;
               case 35 -> 42;
               case 36 -> 34;
               case 37 -> 36;
               case 38 -> 10;
               case 39 -> 56;
               case 40 -> 0;
               case 41 -> 7;
               case 42 -> 20;
               case 43 -> 50;
               case 44 -> 35;
               case 45 -> 57;
               case 46 -> 37;
               case 47 -> 40;
               case 48 -> 48;
               case 49 -> 11;
               case 50 -> 14;
               case 51 -> 38;
               case 52 -> 52;
               case 53 -> 5;
               case 54 -> 17;
               case 55 -> 6;
               case 56 -> 58;
               case 57 -> 55;
               case 58 -> 45;
               case 59 -> 23;
               case 60 -> 39;
               case 61 -> 47;
               case 62 -> 59;
               default -> 8;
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

            g[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      f[0] = "g\nj\u0015\"\"{\u0010hI86k\u0013#X<>m\u0016y\u00159:x\u0014#ս";
      f[1] = "]y~8XVCqdw:JDl";
      f[2] = int.class;
      g[2] = "java/lang/Integer";
      f[3] = "'\u0000Z=*e;\u001aXa0q+\u0019\u0013p4y-\u001cI=1}8\u001e\u0013Ⱥ";
      f[4] = void.class;
      g[4] = "java/lang/Void";
      f[5] = boolean.class;
      g[5] = "java/lang/Boolean";
      f[6] = "-{}fX\u00031a\u007f:B\u0017!b4+F\u001f'gnfK\u0006+'y'D\u0010+n4\u001cO\u000e6Ju&L\u001f%|h)^\u001f-g";
      f[7] = "r^A&\u0017`nDCz\rt~G\bk\ngx\u0002Um\u0017||@Or\u0000;T\u007fCz\ftqE\\i\u0007yx";
      f[8] = "iC\nT\t]uY\b\b\u0013IeZC\u0019\u0014Zc\u001f\u001e\u001f\u000f\\o_\nT(\\tX\u0003\u001d(MrE\u0004\u0014\u001c";
      f[9] = "OS\f\u0011//SI\u000eM5;CJE\\2(E\u000f\u0018Z).IO\f\u0011\u000e?TU\u0002Q:";
      f[10] = "\u0003#~\tz-\b,oF\u001b#\u0003'k\u001c";
      f[11] = "M\u0003N\\7XF\f_\u0013J@U\u000bVZ";
      f[12] = "zb[\u0005RvfxYYHbv{\u0012HLjp~H\u0005As|>IB\u000et|~XDW-ByROOtCyY\\hb{tPNRAtcY";
      f[13] = "\u0016\u0015,s\u0014G\u001d\u001a=<yC\u001d\u0006\twK^\u0019\u001a9w";
      f[14] = "F\u0018\u0006h62F\u0018\u00114:=\\S\u0011*:([\"Csj";
      f[15] = "a=H\u001b=J}'JG'^m$\u0001V#Vk![\u001b.OgaIP.K{=J\u001b,Pc\"N[+\u0011o=H\u001b\nQm'N[;mk)JG*Qm*";
      f[16] = "v16\u0007*)_\b*\u001d(uE\u001c:\u001ecdB\u000f<[>bY\t0\u001b*)~\u0018-\u0001$iJF";
      f[17] = "&T#;{\u0014-[2t\u0011\u00179W9?";
      f[18] = double.class;
      g[18] = "java/lang/Double";
      f[19] = "~(Mf\u001e8b2O:\u0004,r1\u0004+\u0003?ttY-\u00189x4Mf\"8|8O:?(e.C&\u000b";
      f[20] = ",of\u0010\u0003/0udL\u0019; v/]\u001e(&3r[\u0005.*sf\u0010446pR[\u0005.*sf";
      f[21] = "j8\u000b<\u001d]v\"\t`\u0007If!Bq\u0003A`$\u0018<\u0006Eu&B֖";
      f[22] = "F\u0013{yB@Z\ty%XTJ\n24_GLOo2DA@\u000f{yrZF\ry6^fL\u0015h>^R";
      f[23] = "d)\u0003N\u0018[x3\u0001\u0012\u0002Oh0J\u0003\u0006Gn5\u0010N\u000b^bu\u0002\u0005\u000bZ~)\u0001N\u0007Ao.\b\u0005Dcd?\u0011\f\u000f";
      f[24] = "\u000b\u0010\u007fNWF\")cTU\u001a8=sW\u001e\u000b?.u\u0012C\r$(yRWF\u00039dHY\u00067g";
      f[25] = "N%hw\u0000+P-r8H+J'j\u007fA0\n\u0007qx]+I!l";
      f[26] = "OJ6\u0006Q]SP4ZKICS\u007fKOAEV%\u0006BXI\u00167MB\\UJ4\u0006NGDM=M\reO\\$DFkAL4OLZY";
      f[27] = "/U\u0017:Fo3O\u0015f\\{#L^wXs%I\u0004:Uj)\t\u0013{Z|)@^W[t&N\u0017aF{4N\u001fz";
      f[28] = "qH\u001cmC\u0014t\u0007,e\u0001\u0018";
      f[29] = ":\fBS%\u00021\u0003S\u001cI\u0001?\u0001QSe";
      f[30] = "Vb1X\b\u0001Hj+\u0017@\u0001R`3PI\u001a\u0012S5\\B\u001d_b3\\";
      f[31] = "E!`K\u007f\"E!w\u0017s-_jw\ts8X\u001b'T\"";
      f[32] = ":]Gpf\u0001:]P,j\u000e \u0016P2j\u001b'g\u0004j=";
      f[33] = "y>\u000eyJ\u0019y>\u0019%F\u0016cu\u0019;F\u0003d\u0004Ld\u0013";
      f[34] = "Aa\u0007\u000e(L]{\u0005R2XMxNC6PK}\u0014\u000e;IG='L5[O\u007f\u0013";
      f[35] = "~\t8~cHw\u0007;7 Fh\u0012=<gE3!4=kwo\t39bB";
      f[36] = "\u001aD\f5^L\u001aD\u001biRC\u0000\u000f\u001bwRV\u0007~N/\u0003";
      f[37] = "4fR!\u000f\u001f(|P}\u0015\u000b8\u007f\u001bl\u0011\u0003>zA!\u001c\u001a2:gz\u000e\u0002>f}n\u001e\u0001\u001aD|";
      f[38] = "\u0012-\u0019G)\"\u000e7\u001b\u001b36\u001e4P\n7>\u00181\nG:'\u0014q\r\u0010(#\u00182P \t2\u0011>\n\u0000490>\u0010\b<2\u000f";
      f[39] = "%{\rd@HP[\u0006kQ\u0007-C\u0015lXNE";
      f[40] = "}\u0019e\"\u001a*c\u0011\u007fmx6y\u0013v'|>d\u0010@&@";
      f[41] = "{XOh\u000b!xV\u0017oL#t\u0017ihQ'";
      f[42] = "\u0013kSX\u0002\u0001fNV\u00172\t$B\u0002";
      f[43] = "UsJ\"w~IiH~mjYj\u0003oib_oY\"lfJm\u0003ȳ";
      f[44] = "8\u000b ASg&\u0003:\u000e>}>\u00063C\t{=\u0004";
      f[45] = "Jr\u001b7UMTz\u0001x\bLRv\f;UkTa\b7\u0016";
      f[46] = "\u0015D\u0000\u0004bH\u000bL\u001aK\u001e\\\u0011A\u0019\b";
      f[47] = "\nS\t\u0001,G\u0016I\u000b]6S\u0006J@L1@\u0000\u000f\u001b[7^\u0016\u000f:F3W\u0017";
      f[48] = "qvs\u0014=,mlqH'8}o:Y#0{j`\u0014.)w*r_.-kvq\u0014,6siuT+wSkpO#<]kyW.7z";
      f[49] = ",c(li&*x6,\u0002(;u9sk+A !$z$  6%9O";
      f[50] = "i>#Z2{f${U\u0002.;6\u001dCh\u001c:&:_d(,Z)Xe\u007f-$4\u0001?xWavYp$4a'S`G";
      f[51] = "C\u0004>0\u0005t\u0015\u000f0'<jA\f/-{z(\u0004i8ViB\u0016?.Z\u0014C\u0004>0\u0005t\u0015\u000f0'<";
      f[52] = "$n\u000fA\u0007,~hU\u0000;1um\u00058\u0006{%mRX\u0007!v?i\u0003\u000b,jg\n\u0003Z&z\u0004";
      f[53] = "']sc\\9 Rs~.ό\u001d]b6\u0017\u007fzM4oP";
      f[54] = "'9`\t\u007f\n<8i_\u0004\u001a(5]\\a\u0018Evd[h\u001c5y+^`u";
      f[55] = "X!Qu\u0011SW;\tz!\u0000\u000b9jxE\u0012\u000bE\u000b{\u001f\u001e\u0005{P)\u001eRf";
      f[56] = "\u0006obDVBFtr N\u001d\u000ea\f\u0019LM\u0004gm\u0019[LG\f";
      f[57] = ".\u0014[rlclKYi\u00160\u001eIJuzunF\u0005pr\u001c!\t[w\u007fl.F^\u007f\u0016";
      f[58] = "k:\u001e8?\u001eha\u0003{\u0001]w\u0013\u0019'l!r-\u0003\u007fz^i,\n)\u0001";
      f[59] = "dv?\u0011W\u001ak9:\u0019>\u0007=e*\"_\u0016;\tn\u0002P\u00062yaMU\u000e[2(F\u000e\rkbi\u0018Rj";
      f[60] = "FVTNM\u0015C\u001aP\u0017=\u0017P]\u0010BQoU\u001d\u0013E@\u0005GK\u0005I=T@\u001d[H\r\u0004\u0001C\u0007/";
      f[61] = "o\u0006?5h\u007f5\u0000etTs)\u0001009S4\n7-;e)\u0005%-3~SS&\"8q#\\i'0\u0018l\u00137 =hc\\2(T$9\n p3~?PaL";
      f[62] = "\u0016\u000e/XfP\u001e\u001crA\u0007G\u0012\u0010&\\nK+\u001e&Lj-N\u000ey\u0001`\u001d\u001eO']\u0007";
      f[63] = "}y`Xe\u001df\u007f:\u001e\u0007\u001d\u007f80Nbf}-8\u001b?]g(gW\u0007";
      f[64] = "SI$\u0004\u0013{HH-Rh`PB#v\t`\\B_D\u0013i\tRaQ\u0002h\r9";
      f[65] = "4\r5f9&3\u00025{KĖ\u000e_2d'w~P}a/\u001e5P*x(}5\u0001 hK";
      f[66] = "Z+&t_n\f (cfbV: `\u000bPX#7ifb\n? y\fp\\),\u0004";
      f[67] = "\u0017\u001fl\u000e\u0019J\r\u001a3B!\r\u000e4hI]q\u0013\u0013gVBOS\bw2";
      f[68] = "2\t\rPE?=F\bX,4p\u001c\u0018@V.k\u0019c\u0005U~u\u001d\u0002\u0005B\u007f6v\\CB#d\u0006S\fG+\r";
      f[69] = "~\u0010\u0007iq9*\tI;\u001b|\u0017KG?w9gD\b:\u007fP(\u000bV=r 'DS5\u001b";
      f[70] = "GC\u0016J~\u000e@L\u0016W\fֺ}B\u0004\u0017|Q\u0013AW\u0017r";
      f[71] = ".#+\u001f\u00113pk~F/\u001d\u000fS\u0019{No!~{\u001e\u0010't'";
      f[72] = "eu[\u0011GZ\"%QY\"Fw;U,E]p/D`N\u001bb!T\n\\Mt-)";
      f[73] = "\r]\bfeb\u0018\u0018\u0013i\t5\u001c]1mm;\u0017L.o`+\u001c[\r\u000bwaL^\u0014plg\u0016\u0018v";
      f[74] = "\u0007k{\u001dO\u0018\u000fy&\u0004.\u001b\rvk\u0019i\u000bd)oO\u001e\u0002Ty.\u0011Be\u0007k{\u001dO\u0018\u000fy&\u0004.";
      f[75] = "[B\u0017r:Z\\M\u0017oH\u0003a\u0010\u0010p$\u000b\u0011\u001f_u,b";
      f[76] = "Uk\u0005\u0014{\u0000Nj\fB\u0000\u0012Gz\u0005T{\u007f\fbE\u0018gO\\#\u001bD\u0000";
      f[77] = "\u001e\u0012\u0012I5/E\u0018TT\u0004.\u0016\u0005ILh\u001cDB\u0012\u0017\u0004,\u001cB\u0011Wxw\u001d\u0007H+";
      f[78] = "Tj1yX\u0016D!{lc\u001bK<ijcK\u001f6rs\u0000KN<b\u0010";
      f[79] = "0e\u0005svrjc_2Jjvn\u001fgJ(<2\n1*)faX\nq%k}\u0000iqtamc";
      f[80] = "&!h/I<%zulwy0=i0\tn]yq:\u001bj-v>?\u0013\u0003&!h/I<%zulw";
      f[81] = "3A\u0004*(0sZ\u0014N$c5\"S7zv\"CS {5I\u001d\u0000p:mwFRqv\u000e";
      f[82] = "\u000f6>ZV\u007f\b9>G$Ƥ5$6\tE7O!z\r\u001c";
      f[83] = "p?_(_aw0_5-īJ4_-\u0013?w J}";
      f[84] = "\u0005>k\u00160E\u001d57\u0014VN\u000e 5J:|_aj\u0016n+\\#;A?[Sl>IV\u0010S;'N5\u0010\u000217-";
      f[85] = ",C9#|\u0004#\f<+\u0015\u0010~Z83ut*Ef7~\u0015*Rgt\u0015";
      f[86] = "\u00160\u00199I|\u0019\u007f\u001c1 wU&\r)[SH3\u0017U\u001fsG#\u001e%\u0010<B+wnY7\u0019(G>\u0018iEO";
      f[87] = "^-\tV\u0015\u001a\u0005q\u0004E*\u000b\rk(LV\u0005\u0007q\u00144Q_Q~TRA\u0014\u001bko";
      f[88] = "Q\u000e.\bF\u001c\nR#\u001by\u000b\u0003X\u000f\u0012\u0005\u0003\bR3j\u0003R\t\fy\u000f\u0003XRMHQI\u0005\u001dW+Q\u0018\u000f\r4";
      f[89] = "SS/\ff?GF\u007f2Ɍ\u0002OH(Vc<\u000fS82";
      f[90] = "\u0019;\n3uK\u001e4\n.\u0007Ⱥ#:\u0018nw\u0014M9Kny";
      f[91] = "%\u0011Mp@.#\nS0+\u0006\u000e<zSg\n\u0012kPs[>#\u0002VhE~";
      f[92] = "H\\\u0005o\u0010m^O\u0006zv2MN\u0001g!e\u0013\u0019Y\u000b\u00137\u0017AToH=Q\\";
      f[93] = "\u0017W]+`\u0018\u0010X]6\u0012ő-TA>tF\u0010\u0006\u0014{v";
      f[94] = "x\tee\u001a^#\b <fDv\u000b3]Y]q\u00027-V\u0012t\n^";
      f[95] = "%\u0019Z|$Wd\u001cH|\u001f\f'(_az\u001c\\ZFbs\u0004,U\tg{mg\u001c\u0002<x]7]\\`\u001f";
      f[96] = "\u000fWT,|lOLDH~)8QB4nRNM\u0001xxb\u001e\f_$\u001f";
      f[97] = "H\u0004>eV\u0006GK;m?\f\u001a\u00034`T\u001bwJ3hUFL\u0007i3\\vF\u00181c\u000fM\u000bBjj?I\b\u0015<`OFG\u00104\t";
      f[98] = "rg?*\u0019\u0002g\"$%uё\u000eg=9\u0018V6rx\"\u0017";
      f[99] = "-\u0015{fHbs\u0015yz)&/C&bU18w*eU=$C<\u0019F:%\u0014=g[c\u007f\u0013G\"\u0019;0O$\"H1 ,";
      f[100] = "];@\u000e\t\rZ4@\u0013{ɓgmAYKRW=\u0000\u0007\u00175\\f_\u0010\u0018V\\7U\u0000{";
      f[101] = "X;\\S\t\\\u0003gQ@6E\u0000JZXPM\u000b\u0001Z]DA_\u007fJ\b\u0006Of?\u0000WT\u001d\u0018d\\ZG\"";
      f[102] = "CKbMD\u000bYN=\u0001|^\\@{\u001c\u00060YKx\u0003E]RF9\u0012|NRA;IGTW\u001ewq";
      f[103] = "tA(yi\u0018q\r, \u0019\u0018fJzd\u0019Y;Ve{zYj\\u\u0018";
      f[104] = "RjCBBNUeC_0ѱh8D@\\\u001f\u00187\u000bETvS7\\\\S\u0015SfVL0";
      f[105] = "UnlB+!Ral_YՄos{\u001f8fW`)\u0012?\u0019";
      f[106] = "\u0017&I!r{\u001d*\u001c:\tp\u001b*;>mrv4\u0005$5d\t/\u0004-c\u001f";
      f[107] = "\tP\"\u0002s[\u000e_\"\u001f\u0001ȍ3\u0003`\bc\\MX<\u0005p";
      f[108] = "w\u0002\u0017:t\u0003p\r\u0017'\u0006ϧM\u000b\u0000)t\u0002 \u0000\rhe;r\u0010\u0001:oK}_\u00042\u0006";
      f[109] = "\u0002\n+\u0018\u007fpY\u000bnA\u0003a\u001c\u0010yDx\fZ\u0007.Q`2\u0001U/\u001d\u00037\u001cV G3g]\b| ";
      f[110] = "68M\u0015\u0010?17M\bbө\fk\u000f\u001f\u00008r0S\u0012\u0013";
      f[111] = "cYF3\u0015\u0006`\u001bT0o\u000fv]nc\u000b\tg@Sh*\t}H[c\u0015`b]W~TZ#XE~o";
      f[112] = "d:m\f\u0007tn68\u0017|[B\f\u001f33GI\u000b\u000b?7LB\u0010\u0000r\u0007wc1oM\u0004,~r";
      f[113] = "\u007f',1A\u0017%!vp}\u0019')-7;\u001d<\t+.\u0010\u000bCq .\u0004L$+&tEp";
      f[114] = "\u0014To{\u0006`\u001fY.j?d\u0016W\u0010mPr\u0002\u0002}f]3\u0013;tf@\u007fIV\u007fk\u0001np";
      f[115] = "*+',K\u00152 {.-\u001e!5ypA,pt&-\u001c{s6w{D\u000b|yrs-@|.ktN@-${\u0017";
      f[116] = "\u0002Z\u0018VJ\u0011\u0005U\u0018K8β8\fP]JJ[\f\u0001WZ)";
      f[117] = "i\u00024\u0002h.2\br\u001fY$m\u0004k\f\u000eq=U3`?(2Ri\u000e'#nP";
      f[118] = "\u0016\u001b\u001a\u0018\u0019W\u0011\u0014\u001a\u0005k\u0382,O\u001bE\u0013\u0004MO\fDP";
      f[119] = "^oc<\u007f\fQ f4\u0016\u0017\u0006vq9w\u001a\u001a\u0010<3w\u0016Q+qi,\u001fa+tk&\u001bQ{55z|";
      f[120] = ".f\u001e\b)Ir}F\u0005F\\#\u0016FG&].'PT%H";
      f[121] = "i\u001d\u00136\u0001t(\u0018\u00016:/k/\n'W(|aO9T\"y\u0011@vQ*\u0010Z\t}\n) \nH#VN";
      f[122] = "3\rv)!k4\u0002v4S:\tQ|{:mwQa$/S8\u00120,m-8\u000fo9S";
      f[123] = "-:h\f\u00001*2+X}08,2U\u0011\u0002oal\f}22kjN\u0001i3.32";
      f[124] = "&\u001a_\u0013~:aJU[\u001b&4TQ#}<Y\u001dTSc+8\u001dCR @`]\u001c\u001ap!`J\u001dY\u001b";
      f[125] = "v}hJ\n*qrhWxճL,z@\u0001.+v|\u001a@";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4]);
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     f[var4] = var13;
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
               var12 = D(742497321626177L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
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
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(742497321626177L, 0L);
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
                     f[var4] = var19;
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
               var23 = D(742497321626177L, 0L);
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
         if (var8 != 'Y' && var8 != 'Q' && var8 != 237 && var8 != 'y') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 227) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'v') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Y') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'Q') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 237) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_A8CD24" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
