package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.events.game.C_C02A9B;
import org.rusherhack.core.event.IEventBus;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Version;
import org.rusherhack.local.LocalAccess;

public final class Module_20654F extends ToggleableModule {
   private final BooleanSetting ѽ;
   private final BooleanSetting Ք;
   private final BooleanSetting ų;
   private final NumberSetting<Float> G;
   private final BooleanSetting ū;
   private final BooleanSetting Ҝ;
   private final BooleanSetting ˢ;
   private final NumberSetting<Integer> e;
   private final NumberSetting<Float> ǰ;
   private double ɵ;
   private final BooleanSetting à;
   private final BooleanSetting Ӻ;
   private final BooleanSetting ʏ;
   private final NumberSetting<Integer> П;
   private final BooleanSetting ʲ;
   private final BooleanSetting õ;
   private final BooleanSetting ϛ;
   private double a;
   private final BooleanSetting ļ;
   private final BooleanSetting ȵ;
   private final BooleanSetting Ѭ;
   private final NumberSetting<Integer> ѣ;
   private final BooleanSetting ȴ;
   public static Module_20654F ż;
   private final NumberSetting<Integer> И;
   private final NumberSetting<Integer> ǯ;
   private String Խ;
   private final NumberSetting<Float> ա;
   private final BooleanSetting н;
   private final SimpleDateFormat Ý;
   private final BooleanSetting ώ;
   private final Setting_68FECE Ƅ;
   private final BooleanSetting Ш;
   private double ͱ;
   private final BooleanSetting Ό;
   public final BooleanSetting C;
   private final BooleanSetting Ӛ;
   private final DecimalFormat Û;
   private final BooleanSetting ҕ;
   public boolean ɐ;
   private static final long b = C_D10D50.a(-2646457548106500311L, -5891470084077896334L, MethodHandles.lookup().lookupClass()).a(213919726071156L);
   private static final String[] c;
   private static final String[] f;
   private static final Map g = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map k;
   private static final Object[] l = new Object[230];
   private static final String[] m = new String[230];

   private void Ā() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_20654F.b J
      // 003: ldc2_w 94637709392253
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 2707429759002000412
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 011: astore 3
      // 012: aload 3
      // 013: ifnonnull 166
      // 016: aload 0
      // 017: ldc2_w 2714323485013301449
      // 01a: lload 1
      // 01b: pop2
      // 01c: pop2
      // 01d: getfield org/rusherhack/client/impl/Module_20654F.õ Lorg/rusherhack/core/setting/BooleanSetting;
      // 020: ldc2_w 2715152344523430942
      // 023: lload 1
      // 024: pop2
      // 025: pop2
      // 026: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 029: checkcast java/lang/Boolean
      // 02c: ldc2_w 2707283841594518271
      // 02f: lload 1
      // 030: pop2
      // 031: pop2
      // 032: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 035: ifeq 0c5
      // 038: goto 048
      // 03b: ldc2_w 2713878247974758524
      // 03e: lload 1
      // 03f: pop2
      // 040: pop2
      // 041: checkcast java/lang/Exception
      // 044: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 047: athrow
      // 048: ldc2_w 2719429081740270213
      // 04b: lload 1
      // 04c: pop2
      // 04d: pop2
      // 04e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 051: aload 3
      // 052: ifnonnull 142
      // 055: goto 065
      // 058: ldc2_w 2713878247974758524
      // 05b: lload 1
      // 05c: pop2
      // 05d: pop2
      // 05e: checkcast java/lang/Exception
      // 061: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 064: athrow
      // 065: ldc2_w 2709541325438508417
      // 068: lload 1
      // 069: pop2
      // 06a: pop2
      // 06b: invokevirtual net/minecraft/class_310.method_1548 ()Lnet/minecraft/class_320;
      // 06e: ldc2_w 2719270511913178545
      // 071: lload 1
      // 072: pop2
      // 073: pop2
      // 074: invokevirtual net/minecraft/class_320.method_1676 ()Ljava/lang/String;
      // 077: ldc2_w 2719429081740270213
      // 07a: lload 1
      // 07b: pop2
      // 07c: pop2
      // 07d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 080: ldc2_w 2707680997317673768
      // 083: lload 1
      // 084: pop2
      // 085: pop2
      // 086: invokevirtual net/minecraft/class_310.method_1562 ()Lnet/minecraft/class_634;
      // 089: ldc2_w 2716430582077147890
      // 08c: lload 1
      // 08d: pop2
      // 08e: pop2
      // 08f: invokevirtual net/minecraft/class_634.method_2879 ()Lcom/mojang/authlib/GameProfile;
      // 092: ldc2_w 2717456869721588272
      // 095: lload 1
      // 096: pop2
      // 097: pop2
      // 098: invokevirtual com/mojang/authlib/GameProfile.name ()Ljava/lang/String;
      // 09b: ldc2_w 2711602013134823498
      // 09e: lload 1
      // 09f: pop2
      // 0a0: pop2
      // 0a1: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0a4: ifne 0c5
      // 0a7: goto 0b7
      // 0aa: ldc2_w 2713878247974758524
      // 0ad: lload 1
      // 0ae: pop2
      // 0af: pop2
      // 0b0: checkcast java/lang/Exception
      // 0b3: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0b6: athrow
      // 0b7: return
      // 0b8: ldc2_w 2713878247974758524
      // 0bb: lload 1
      // 0bc: pop2
      // 0bd: pop2
      // 0be: checkcast java/lang/Exception
      // 0c1: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0c4: athrow
      // 0c5: ldc2_w 2719429081740270213
      // 0c8: lload 1
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ce: ldc2_w 2717298735478390298
      // 0d1: lload 1
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0d7: ldc2_w 2716674000086718498
      // 0da: lload 1
      // 0db: pop2
      // 0dc: pop2
      // 0dd: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 0e0: bipush 3
      // 0e1: bipush 2
      // 0e2: ishr
      // 0e3: bipush 1
      // 0e4: dup
      // 0e5: pop2
      // 0e6: ldc2_w 2710812488547954766
      // 0e9: lload 1
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: invokestatic java/lang/String.valueOf (C)Ljava/lang/String;
      // 0ef: ldc2_w 2711430948123211181
      // 0f2: lload 1
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: checkcast java/lang/String
      // 0f8: invokevirtual net/minecraft/class_634.method_45729 (Ljava/lang/String;)V
      // 0fb: ldc2_w 2719429081740270213
      // 0fe: lload 1
      // 0ff: pop2
      // 100: pop2
      // 101: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 104: ldc2_w 2717298735478390298
      // 107: lload 1
      // 108: pop2
      // 109: pop2
      // 10a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 10d: ldc2_w 2716674000086718498
      // 110: lload 1
      // 111: pop2
      // 112: pop2
      // 113: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 116: new net/minecraft/class_2868
      // 119: dup
      // 11a: sipush 32593
      // 11d: ldc2_w 7423793587113777554
      // 120: lload 1
      // 121: lxor
      // 122: invokedynamic x (IJ)I bsm=org/rusherhack/client/impl/Module_20654F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: bipush 1
      // 128: dup
      // 129: pop2
      // 12a: invokespecial net/minecraft/class_2868.<init> (I)V
      // 12d: ldc2_w 2713946185533522040
      // 130: lload 1
      // 131: pop2
      // 132: pop2
      // 133: checkcast net/minecraft/class_2596
      // 136: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 139: ldc2_w 2719429081740270213
      // 13c: lload 1
      // 13d: pop2
      // 13e: pop2
      // 13f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 142: ldc2_w 2717298735478390298
      // 145: lload 1
      // 146: pop2
      // 147: pop2
      // 148: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 14b: ldc2_w 2716674000086718498
      // 14e: lload 1
      // 14f: pop2
      // 150: pop2
      // 151: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 154: ldc2_w 2711728948071472073
      // 157: lload 1
      // 158: pop2
      // 159: pop2
      // 15a: invokevirtual net/minecraft/class_634.method_48296 ()Lnet/minecraft/class_2535;
      // 15d: ldc2_w 2716062446158619629
      // 160: lload 1
      // 161: pop2
      // 162: pop2
      // 163: invokevirtual net/minecraft/class_2535.method_10754 ()V
      // 166: return
   }

   private boolean Ҧ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_20654F.b J
      // 03: ldc2_w 100322177562617
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 7716553103816782488
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 11: astore 3
      // 12: ldc2_w 7726302825351975937
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1b: ldc2_w 7724172406209900702
      // 1e: lload 1
      // 1f: pop2
      // 20: pop2
      // 21: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 24: ldc2_w 7715943786301041159
      // 27: lload 1
      // 28: pop2
      // 29: pop2
      // 2a: invokevirtual net/minecraft/class_1657.method_7325 ()Z
      // 2d: aload 3
      // 2e: ifnonnull 8f
      // 31: ifne 7b
      // 34: goto 44
      // 37: ldc2_w 7723018944742467320
      // 3a: lload 1
      // 3b: pop2
      // 3c: pop2
      // 3d: checkcast java/lang/Exception
      // 40: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 43: athrow
      // 44: ldc2_w 7726302825351975937
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4d: ldc2_w 7722294104089394745
      // 50: lload 1
      // 51: pop2
      // 52: pop2
      // 53: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 56: ldc2_w 7720667654226031110
      // 59: lload 1
      // 5a: pop2
      // 5b: pop2
      // 5c: invokevirtual net/minecraft/class_636.method_2920 ()Lnet/minecraft/class_1934;
      // 5f: ldc2_w 7724534175760228987
      // 62: lload 1
      // 63: pop2
      // 64: pop2
      // 65: getstatic net/minecraft/class_1934.field_9219 Lnet/minecraft/class_1934;
      // 68: if_acmpne 90
      // 6b: goto 7b
      // 6e: ldc2_w 7723018944742467320
      // 71: lload 1
      // 72: pop2
      // 73: pop2
      // 74: checkcast java/lang/Exception
      // 77: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 7a: athrow
      // 7b: bipush 1
      // 7c: dup
      // 7d: dup
      // 7e: pop2
      // 7f: goto 8f
      // 82: ldc2_w 7723018944742467320
      // 85: lload 1
      // 86: pop2
      // 87: pop2
      // 88: checkcast java/lang/Exception
      // 8b: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 8e: athrow
      // 8f: ireturn
      // 90: bipush 0
      // 91: bipush 1
      // 92: dup
      // 93: pop2
      // 94: ireturn
   }

   private void ե(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_20654F.b J
      // 003: ldc2_w 40301212694936
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6523521575296615175
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 011: astore 4
      // 013: aload 0
      // 014: astore 6
      // 016: aload 6
      // 018: ldc2_w -6536387777840193016
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_20654F.ɐ Z
      // 021: ifeq 024
      // 024: aload 6
      // 026: bipush 3
      // 027: bipush 1
      // 028: ishr
      // 029: dup
      // 02a: dup
      // 02b: pop2
      // 02c: ldc2_w -6536387777840193016
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: putfield org/rusherhack/client/impl/Module_20654F.ɐ Z
      // 035: ldc2_w -6532426305478763936
      // 038: lload 2
      // 039: pop2
      // 03a: pop2
      // 03b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 03e: ldc2_w -6534518033670127873
      // 041: lload 2
      // 042: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: ldc2_w -6536938394182849487
      // 04a: lload 2
      // 04b: invokedynamic Ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: astore 5
      // 052: aload 1
      // 053: aload 6
      // 055: aload 4
      // 057: ifnonnull 09d
      // 05a: ldc2_w -6537975986047800510
      // 05d: lload 2
      // 05e: pop2
      // 05f: pop2
      // 060: getfield org/rusherhack/client/impl/Module_20654F.Ό Lorg/rusherhack/core/setting/BooleanSetting;
      // 063: ldc2_w -6536031348596351749
      // 066: lload 2
      // 067: pop2
      // 068: pop2
      // 069: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 06c: checkcast java/lang/Boolean
      // 06f: ldc2_w -6523667492712289766
      // 072: lload 2
      // 073: pop2
      // 074: pop2
      // 075: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 078: ifeq 0c1
      // 07b: goto 08b
      // 07e: ldc2_w -6535616590446434151
      // 081: lload 2
      // 082: pop2
      // 083: pop2
      // 084: checkcast java/lang/Exception
      // 087: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 08a: athrow
      // 08b: aload 6
      // 08d: goto 09d
      // 090: ldc2_w -6535616590446434151
      // 093: lload 2
      // 094: pop2
      // 095: pop2
      // 096: checkcast java/lang/Exception
      // 099: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 09c: athrow
      // 09d: ldc2_w -6539000713647998956
      // 0a0: lload 2
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: getfield org/rusherhack/client/impl/Module_20654F.Ý Ljava/text/SimpleDateFormat;
      // 0a6: new java/util/Date
      // 0a9: dup
      // 0aa: invokespecial java/util/Date.<init> ()V
      // 0ad: ldc2_w -6538792436918991376
      // 0b0: lload 2
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: checkcast java/util/Date
      // 0b6: invokevirtual java/text/DateFormat.format (Ljava/util/Date;)Ljava/lang/String;
      // 0b9: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\n\u0001" ]
      // 0be: goto 0c4
      // 0c1: ldc_w ""
      // 0c4: astore 7
      // 0c6: astore 8
      // 0c8: sipush 16407
      // 0cb: ldc2_w 6494249705152258414
      // 0ce: lload 2
      // 0cf: lxor
      // 0d0: pop2
      // 0d1: pop
      // 0d2: ldc_w "AutoDisconnect has disconnected you because "
      // 0d5: aload 8
      // 0d7: aload 7
      // 0d9: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 0de: dup
      // 0df: astore 1
      // 0e0: sipush 5090
      // 0e3: ldc2_w 3154295256880902806
      // 0e6: lload 2
      // 0e7: lxor
      // 0e8: pop2
      // 0e9: pop
      // 0ea: ldc_w "[rusherhack] "
      // 0ed: swap
      // 0ee: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 0f3: ldc2_w -6539190251906903673
      // 0f6: lload 2
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: checkcast java/lang/String
      // 0fc: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 0ff: astore 0
      // 100: ldc2_w -6532426305478763936
      // 103: lload 2
      // 104: pop2
      // 105: pop2
      // 106: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 109: ldc2_w -6533100265761392691
      // 10c: lload 2
      // 10d: pop2
      // 10e: pop2
      // 10f: invokevirtual net/minecraft/class_310.method_1542 ()Z
      // 112: aload 4
      // 114: ifnonnull 1ce
      // 117: ifeq 199
      // 11a: goto 12a
      // 11d: ldc2_w -6535616590446434151
      // 120: lload 2
      // 121: pop2
      // 122: pop2
      // 123: checkcast java/lang/Exception
      // 126: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 129: athrow
      // 12a: ldc2_w -6532426305478763936
      // 12d: lload 2
      // 12e: pop2
      // 12f: pop2
      // 130: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 133: ldc2_w -6536161371606597114
      // 136: lload 2
      // 137: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: ldc2_w -6537156724128269768
      // 13f: lload 2
      // 140: invokedynamic N (JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: ldc2_w -6521542624152591085
      // 148: lload 2
      // 149: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: ldc2_w -6532426305478763936
      // 151: lload 2
      // 152: pop2
      // 153: pop2
      // 154: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 157: new net/minecraft/class_424
      // 15a: dup
      // 15b: aload 0
      // 15c: invokespecial net/minecraft/class_424.<init> (Lnet/minecraft/class_2561;)V
      // 15f: ldc2_w -6533381090297700593
      // 162: lload 2
      // 163: pop2
      // 164: pop2
      // 165: checkcast net/minecraft/class_437
      // 168: invokevirtual net/minecraft/class_310.method_52703 (Lnet/minecraft/class_437;)V
      // 16b: ldc2_w -6532426305478763936
      // 16e: lload 2
      // 16f: pop2
      // 170: pop2
      // 171: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 174: new net/minecraft/class_442
      // 177: dup
      // 178: invokespecial net/minecraft/class_442.<init> ()V
      // 17b: ldc2_w -6534374147076743960
      // 17e: lload 2
      // 17f: pop2
      // 180: pop2
      // 181: checkcast net/minecraft/class_437
      // 184: invokevirtual net/minecraft/class_310.method_1507 (Lnet/minecraft/class_437;)V
      // 187: aload 6
      // 189: goto 275
      // 18c: ldc2_w -6535616590446434151
      // 18f: lload 2
      // 190: pop2
      // 191: pop2
      // 192: checkcast java/lang/Exception
      // 195: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 198: athrow
      // 199: aload 6
      // 19b: aload 4
      // 19d: ifnonnull 21f
      // 1a0: ldc2_w -6522708428612004414
      // 1a3: lload 2
      // 1a4: pop2
      // 1a5: pop2
      // 1a6: getfield org/rusherhack/client/impl/Module_20654F.н Lorg/rusherhack/core/setting/BooleanSetting;
      // 1a9: ldc2_w -6536031348596351749
      // 1ac: lload 2
      // 1ad: pop2
      // 1ae: pop2
      // 1af: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1b2: checkcast java/lang/Boolean
      // 1b5: ldc2_w -6523667492712289766
      // 1b8: lload 2
      // 1b9: pop2
      // 1ba: pop2
      // 1bb: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1be: goto 1ce
      // 1c1: ldc2_w -6535616590446434151
      // 1c4: lload 2
      // 1c5: pop2
      // 1c6: pop2
      // 1c7: checkcast java/lang/Exception
      // 1ca: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1cd: athrow
      // 1ce: ifeq 1ec
      // 1d1: aload 6
      // 1d3: ldc2_w -6535046337255045451
      // 1d6: lload 2
      // 1d7: pop2
      // 1d8: pop2
      // 1d9: invokevirtual org/rusherhack/client/impl/Module_20654F.Ā ()V
      // 1dc: goto 1ec
      // 1df: ldc2_w -6535616590446434151
      // 1e2: lload 2
      // 1e3: pop2
      // 1e4: pop2
      // 1e5: checkcast java/lang/Exception
      // 1e8: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1eb: athrow
      // 1ec: ldc2_w -6532426305478763936
      // 1ef: lload 2
      // 1f0: pop2
      // 1f1: pop2
      // 1f2: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1f5: ldc2_w -6534518033670127873
      // 1f8: lload 2
      // 1f9: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: ldc2_w -6532785540011468601
      // 201: lload 2
      // 202: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 207: ldc2_w -6537944999084287188
      // 20a: lload 2
      // 20b: invokedynamic Ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_2535; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 210: aload 0
      // 211: ldc2_w -6521982142420669095
      // 214: lload 2
      // 215: pop2
      // 216: pop2
      // 217: checkcast net/minecraft/class_2561
      // 21a: invokevirtual net/minecraft/class_2535.method_10747 (Lnet/minecraft/class_2561;)V
      // 21d: aload 6
      // 21f: goto 275
      // 222: pop
      // 223: ldc2_w -6532426305478763936
      // 226: lload 2
      // 227: pop2
      // 228: pop2
      // 229: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 22c: new net/minecraft/class_419
      // 22f: dup
      // 230: new net/minecraft/class_500
      // 233: dup
      // 234: new net/minecraft/class_442
      // 237: dup
      // 238: invokespecial net/minecraft/class_442.<init> ()V
      // 23b: invokespecial net/minecraft/class_500.<init> (Lnet/minecraft/class_437;)V
      // 23e: sipush 12134
      // 241: ldc2_w 900101094242569729
      // 244: lload 2
      // 245: lxor
      // 246: pop2
      // 247: pop
      // 248: ldc_w "[rusherhack] AutoDisconnect"
      // 24b: ldc2_w -6535265651760941117
      // 24e: lload 2
      // 24f: pop2
      // 250: pop2
      // 251: checkcast java/lang/String
      // 254: invokestatic org/rusherhack/core/utils/Version.$ (Ljava/lang/String;)Ljava/lang/String;
      // 257: ldc2_w -6539190251906903673
      // 25a: lload 2
      // 25b: pop2
      // 25c: pop2
      // 25d: checkcast java/lang/String
      // 260: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 263: aload 0
      // 264: invokespecial net/minecraft/class_419.<init> (Lnet/minecraft/class_437;Lnet/minecraft/class_2561;Lnet/minecraft/class_2561;)V
      // 267: ldc2_w -6534374147076743960
      // 26a: lload 2
      // 26b: pop2
      // 26c: pop2
      // 26d: checkcast net/minecraft/class_437
      // 270: invokevirtual net/minecraft/class_310.method_1507 (Lnet/minecraft/class_437;)V
      // 273: aload 6
      // 275: ldc2_w -6523578823396490225
      // 278: lload 2
      // 279: pop2
      // 27a: pop2
      // 27b: getstatic org/rusherhack/core/notification/NotificationType.DEBUG Lorg/rusherhack/core/notification/NotificationType;
      // 27e: aload 1
      // 27f: ldc2_w -6534747161226845125
      // 282: lload 2
      // 283: pop2
      // 284: pop2
      // 285: checkcast java/lang/String
      // 288: checkcast org/rusherhack/core/notification/NotificationType
      // 28b: invokevirtual org/rusherhack/client/api/feature/module/Module.sendNotification (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;)V
      // 28e: aload 6
      // 290: ldc2_w -6524931480890242116
      // 293: lload 2
      // 294: pop2
      // 295: pop2
      // 296: getfield org/rusherhack/client/impl/Module_20654F.Ш Lorg/rusherhack/core/setting/BooleanSetting;
      // 299: ldc2_w -6536031348596351749
      // 29c: lload 2
      // 29d: pop2
      // 29e: pop2
      // 29f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2a2: checkcast java/lang/Boolean
      // 2a5: ldc2_w -6523667492712289766
      // 2a8: lload 2
      // 2a9: pop2
      // 2aa: pop2
      // 2ab: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 2ae: aload 4
      // 2b0: ifnonnull 38d
      // 2b3: ifeq 36d
      // 2b6: goto 2c6
      // 2b9: ldc2_w -6535616590446434151
      // 2bc: lload 2
      // 2bd: pop2
      // 2be: pop2
      // 2bf: checkcast java/lang/Exception
      // 2c2: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2c5: athrow
      // 2c6: aload 6
      // 2c8: ldc2_w -6524478110201719378
      // 2cb: lload 2
      // 2cc: pop2
      // 2cd: pop2
      // 2ce: invokevirtual org/rusherhack/client/api/feature/module/Module.getLogger ()Lorg/rusherhack/core/logging/ILogger;
      // 2d1: sipush 25387
      // 2d4: ldc2_w 7119494848152928846
      // 2d7: lload 2
      // 2d8: lxor
      // 2d9: pop2
      // 2da: pop
      // 2db: ldc_w "Erph@nwdkijbgsac$fp'\\'!t$^$\"w'^'!t"
      // 2de: ldc2_w -6522152523618024706
      // 2e1: lload 2
      // 2e2: pop2
      // 2e3: pop2
      // 2e4: checkcast java/lang/String
      // 2e7: invokestatic org/rusherhack/client/api/render/DrawMode.$ (Ljava/lang/String;)Ljava/lang/String;
      // 2ea: bipush 3
      // 2eb: bipush 1
      // 2ec: dup
      // 2ed: pop2
      // 2ee: anewarray 585
      // 2f1: bipush 1
      // 2f2: dup
      // 2f3: pop2
      // 2f4: dup
      // 2f5: bipush 3
      // 2f6: bipush 3
      // 2f7: ixor
      // 2f8: bipush 1
      // 2f9: dup
      // 2fa: pop2
      // 2fb: aload 5
      // 2fd: ldc2_w -6522569425378774085
      // 300: lload 2
      // 301: pop2
      // 302: pop2
      // 303: invokevirtual net/minecraft/class_2382.method_10263 ()I
      // 306: ldc2_w -6536771821987546738
      // 309: lload 2
      // 30a: pop2
      // 30b: pop2
      // 30c: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 30f: aastore
      // 310: dup
      // 311: bipush 3
      // 312: bipush 1
      // 313: ishr
      // 314: dup
      // 315: dup
      // 316: pop2
      // 317: aload 5
      // 319: ldc2_w -6536527891669318360
      // 31c: lload 2
      // 31d: pop2
      // 31e: pop2
      // 31f: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 322: ldc2_w -6536771821987546738
      // 325: lload 2
      // 326: pop2
      // 327: pop2
      // 328: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 32b: aastore
      // 32c: dup
      // 32d: bipush 2
      // 32e: bipush 1
      // 32f: dup
      // 330: pop2
      // 331: aload 5
      // 333: ldc2_w -6534597135615378120
      // 336: lload 2
      // 337: pop2
      // 338: pop2
      // 339: invokevirtual net/minecraft/class_2382.method_10260 ()I
      // 33c: ldc2_w -6536771821987546738
      // 33f: lload 2
      // 340: pop2
      // 341: pop2
      // 342: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 345: aastore
      // 346: ldc2_w -6521915857744176985
      // 349: lload 2
      // 34a: invokedynamic ª (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34f: ldc2_w -6522959084331237217
      // 352: lload 2
      // 353: pop2
      // 354: pop2
      // 355: checkcast java/lang/String
      // 358: invokeinterface org/rusherhack/core/logging/ILog.info (Ljava/lang/String;)V 2
      // 35d: goto 36d
      // 360: ldc2_w -6535616590446434151
      // 363: lload 2
      // 364: pop2
      // 365: pop2
      // 366: checkcast java/lang/Exception
      // 369: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 36c: athrow
      // 36d: aload 6
      // 36f: ldc2_w -6524109677672214315
      // 372: lload 2
      // 373: pop2
      // 374: pop2
      // 375: getfield org/rusherhack/client/impl/Module_20654F.ʲ Lorg/rusherhack/core/setting/BooleanSetting;
      // 378: ldc2_w -6536031348596351749
      // 37b: lload 2
      // 37c: pop2
      // 37d: pop2
      // 37e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 381: checkcast java/lang/Boolean
      // 384: ldc2_w -6523667492712289766
      // 387: lload 2
      // 388: pop2
      // 389: pop2
      // 38a: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 38d: aload 4
      // 38f: ifnonnull 3f8
      // 392: ifeq 3d8
      // 395: goto 3a5
      // 398: ldc2_w -6535616590446434151
      // 39b: lload 2
      // 39c: pop2
      // 39d: pop2
      // 39e: checkcast java/lang/Exception
      // 3a1: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3a4: athrow
      // 3a5: ldc2_w -1.0
      // 3a8: aload 6
      // 3aa: dup_x2
      // 3ab: dup_x2
      // 3ac: ldc2_w -6522626008992443931
      // 3af: lload 2
      // 3b0: pop2
      // 3b1: pop2
      // 3b2: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.toggle ()V
      // 3b5: dup2_x1
      // 3b6: ldc2_w -6521256761140989798
      // 3b9: lload 2
      // 3ba: pop2
      // 3bb: pop2
      // 3bc: putfield org/rusherhack/client/impl/Module_20654F.a D
      // 3bf: ldc2_w -6522330455766823994
      // 3c2: lload 2
      // 3c3: pop2
      // 3c4: pop2
      // 3c5: putfield org/rusherhack/client/impl/Module_20654F.ͱ D
      // 3c8: goto 3d8
      // 3cb: ldc2_w -6535616590446434151
      // 3ce: lload 2
      // 3cf: pop2
      // 3d0: pop2
      // 3d1: checkcast java/lang/Exception
      // 3d4: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3d7: athrow
      // 3d8: aload 6
      // 3da: ldc2_w -6532553396647011478
      // 3dd: lload 2
      // 3de: pop2
      // 3df: pop2
      // 3e0: getfield org/rusherhack/client/impl/Module_20654F.C Lorg/rusherhack/core/setting/BooleanSetting;
      // 3e3: ldc2_w -6536031348596351749
      // 3e6: lload 2
      // 3e7: pop2
      // 3e8: pop2
      // 3e9: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3ec: checkcast java/lang/Boolean
      // 3ef: ldc2_w -6523667492712289766
      // 3f2: lload 2
      // 3f3: pop2
      // 3f4: pop2
      // 3f5: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 3f8: ifeq 423
      // 3fb: ldc2_w -6524969955407003014
      // 3fe: lload 2
      // 3ff: pop2
      // 400: pop2
      // 401: getstatic org/rusherhack/client/impl/Module_7A6F06.Ŀ Lorg/rusherhack/client/impl/Module_7A6F06;
      // 404: bipush 3
      // 405: bipush 2
      // 406: ishr
      // 407: bipush 1
      // 408: dup
      // 409: pop2
      // 40a: ldc2_w -6534691709770542279
      // 40d: lload 2
      // 40e: pop2
      // 40f: pop2
      // 410: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.setToggled (Z)V
      // 413: goto 423
      // 416: ldc2_w -6535616590446434151
      // 419: lload 2
      // 41a: pop2
      // 41b: pop2
      // 41c: checkcast java/lang/Exception
      // 41f: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 422: athrow
      // 423: return
   }

   public Module_20654F() {
      long var1 = b ^ 122782676465059L;
      int var10044 = 4797;
      long var10045 = 9016209026806792189L ^ var1;
      short var456 = 28973;
      long var10046 = 9188380956484852846L ^ var1;
      var10046 = 7588017665883581826L;
      super("AutoDisconnect", "Automatically logs you out when you have low health", ModuleCategory.COMBAT);
      short var466 = 29455;
      long var10047 = 3545820240849788537L ^ var1;
      var10047 = 7599078417297701880L;
      String var467 = "AutoToggle";
      short var476 = 32193;
      long var10048 = 3786983499817308334L ^ var1;
      var10048 = 7586282619020725957L;
      String var477 = "Cmteehb$fbsau$cmtghjiadpnj`";
      int var483 = 3 >> 1;
      int var10050 = 3 >> 1;
      long var10049 = 7584073795642668888L;
      this.ʲ = new BooleanSetting(var467, var477, Boolean.valueOf((boolean)var483));
      short var457 = 592;
      var10046 = 3562970257229885189L ^ var1;
      var10046 = 7599078417297701880L;
      String var458 = "IllegalDisconnect";
      short var470 = 15538;
      var10047 = 8507517484910907875L ^ var1;
      var10047 = 7586282619020725957L;
      String var471 = "Cmtghjiadpt$e}'onglmic'poa'tke~au$avhi'poa'wbvqau";
      int var480 = 5 >> 3;
      boolean var485 = true;
      var10048 = 7584073795642668888L;
      this.н = new BooleanSetting(var458, var471, Boolean.valueOf((boolean)var480));
      var10044 = (short)32668;
      var10045 = 2238755867021005519L ^ var1;
      var10045 = 7599078417297701880L;
      String var447 = "AlwaysOn";
      int var461 = 3 >> 2;
      boolean var481 = true;
      var10046 = 7584073795642668888L;
      this.ҕ = new BooleanSetting(var447, Boolean.valueOf((boolean)var461));
      int var10043 = 8661;
      long var448 = 2521268292770794629L ^ var1;
      long var449 = 7586282619020725957L;
      String var437 = "@nwffkaHjWvh|~";
      var10044 = 3 & 4;
      boolean var473 = true;
      var10045 = 7584073795642668888L;
      this.õ = new BooleanSetting(var437, Boolean.valueOf((boolean)var10044));
      int var10042 = 10802;
      long var438 = 8074487132213774160L ^ var1;
      long var439 = 7599078417297701880L;
      String var426 = "StopAutoRC";
      var10043 = (short)16128;
      long var451 = 8208766791276302971L ^ var1;
      long var452 = 7586282619020725957L;
      String var441 = "Cmteehb$FqskUadkijbgs";
      var10044 = 3 >> 2;
      boolean var474 = true;
      var10045 = 7584073795642668888L;
      this.C = new BooleanSetting(var426, var441, Boolean.valueOf((boolean)var10044));
      int var10041 = 2518;
      long var427 = 8980030831954306213L ^ var1;
      long var428 = 7599078417297701880L;
      String var416 = "Timestamp";
      var10042 = (short)18495;
      long var442 = 245352036153976136L ^ var1;
      long var443 = 7586282619020725957L;
      String var430 = "F`cw'e'pnibwsejt'ph$slb$cmtghjiadp'wdvbai";
      var10043 = 3 >> 1;
      int var464 = 3 >> 1;
      long var454 = 7584073795642668888L;
      this.Ό = new BooleanSetting(var416, var430, Boolean.valueOf((boolean)var10043));
      int var10040 = 20221;
      long var417 = 2155569539717817224L ^ var1;
      long var418 = 7599078417297701880L;
      String var406 = "LogCoords";
      var10041 = (short)25931;
      long var431 = 749112139071473703L ^ var1;
      long var432 = 7586282619020725957L;
      String var420 = "Hhct$slb$dkhvcmiesat$~kr$cmtghjiadpb`'es";
      var10042 = 3 & 4;
      boolean var455 = true;
      long var445 = 7584073795642668888L;
      this.Ш = new BooleanSetting(var406, var420, Boolean.valueOf((boolean)var10042));
      int var10039 = 21244;
      long var407 = 907598633197141934L ^ var1;
      long var408 = 7599078417297701880L;
      String var396 = "Health";
      var10040 = 5 >> 2;
      var10042 = 5 >> 2;
      long var421 = 7584073795642668888L;
      this.ū = new BooleanSetting(var396, Boolean.valueOf((boolean)var10040));
      int var10038 = 285;
      long var397 = 8996345521171475556L ^ var1;
      long var398 = 7586282619020725957L;
      String var386 = "Ejkrjs";
      long var410 = 7600252059248167966L;
      Float var399 = 6.0F;
      long var422 = 7600252059248167966L;
      Float var411 = 0.0F;
      long var435 = 7600252059248167966L;
      this.ա = new NumberSetting<>(var386, var399, var411, 19.0F);
      int var10037 = 8243;
      long var387 = 7470255697946840434L ^ var1;
      long var388 = 7599078417297701880L;
      String var378 = "TotemCheck";
      var10038 = (short)8969;
      long var400 = 222667607476014691L ^ var1;
      long var401 = 7586282619020725957L;
      String var390 = "Cki#s$cmtghjiadp'ma$okk`nj`$sksaj";
      var10039 = 4 ^ 5;
      var10041 = 4 ^ 5;
      long var412 = 7584073795642668888L;
      this.ȴ = new BooleanSetting(var378, var390, Boolean.valueOf((boolean)var10039));
      int var10036 = 10;
      long var379 = 8464224988788436309L ^ var1;
      long var380 = 7599078417297701880L;
      String var372 = "Threshold";
      var10037 = (short)2142;
      long var391 = 1940016402497479955L ^ var1;
      long var392 = 7586282619020725957L;
      String var382 = "Jrieau$hb'phpbit$slfp'irws$ea'mi$njqaiphv~";
      var10038 = 4 ^ 5;
      var10040 = 4 ^ 5;
      long var403 = 7598684888681805237L;
      Integer var394 = var10038;
      var10039 = 3 >> 2;
      boolean var424 = true;
      long var414 = 7598684888681805237L;
      Integer var405 = var10039;
      var10040 = d<"x">(9589, 1853361073586884449L ^ var1);
      boolean var436 = true;
      long var425 = 7598684888681805237L;
      this.e = new NumberSetting<>(var372, var382, var394, var405, var10040);
      int var10035 = 20403;
      long var373 = 3679124435802710721L ^ var1;
      long var374 = 7599078417297701880L;
      String var364 = "TotemPop";
      var10036 = 3 ^ 3;
      boolean var395 = true;
      long var383 = 7584073795642668888L;
      this.ώ = new BooleanSetting(var364, Boolean.valueOf((boolean)var10036));
      short var10034 = 19519;
      long var365 = 2753650122138411355L ^ var1;
      long var366 = 7586282619020725957L;
      String var355 = "KaslfhDv~wsek";
      var10035 = 5 >> 2;
      var10037 = 5 >> 2;
      long var376 = 7584073795642668888L;
      this.ʏ = new BooleanSetting(var355, Boolean.valueOf((boolean)var10035));
      int var10033 = 25534;
      long var356 = 5904550332330200789L ^ var1;
      long var357 = 7599078417297701880L;
      String var347 = "TotemCheck";
      var10034 = 25981;
      long var368 = 4970998355602819099L ^ var1;
      long var369 = 7586282619020725957L;
      String var359 = "Cki#s$cmtghjiadp'ma$okk`nj`$sksaj";
      var10035 = 3 >> 2;
      boolean var385 = true;
      long var377 = 7584073795642668888L;
      this.ϛ = new BooleanSetting(var347, var359, Boolean.valueOf((boolean)var10035));
      int var10032 = 4876;
      long var348 = 4336318967585652297L ^ var1;
      long var349 = 7599078417297701880L;
      String var335 = "Thundering";
      var10033 = 5 >> 3;
      boolean var371 = true;
      long var360 = 7584073795642668888L;
      this.ų = new BooleanSetting(var335, Boolean.valueOf((boolean)var10033));
      int var10031 = 13133;
      long var336 = 73579021126770212L ^ var1;
      long var337 = 7586282619020725957L;
      String var323 = "Ak}svf";
      var10032 = 3 & 4;
      boolean var361 = true;
      long var351 = 7584073795642668888L;
      this.ˢ = new BooleanSetting(var323, Boolean.valueOf((boolean)var10032));
      int var10030 = 11187;
      long var324 = 1928295442475419339L ^ var1;
      long var325 = 7599078417297701880L;
      String var311 = "Durability";
      var10031 = (short)19231;
      long var339 = 7240446764712617599L ^ var1;
      long var340 = 7586282619020725957L;
      String var327 = "Kk`$plbj'ekh'ak}svfw'mi$njqaiphv~$uqi$kkp";
      var10032 = 2 & 5;
      var361 = true;
      long var352 = 7584073795642668888L;
      this.à = new BooleanSetting(var311, var327, Boolean.valueOf((boolean)var10032));
      int var10029 = 924;
      long var312 = 3876437103612047092L ^ var1;
      long var313 = 7599078417297701880L;
      String var298 = "Threshold";
      int var342 = 1;
      long var328 = 7598684888681805237L;
      Integer var314 = 5;
      var10031 = 4 ^ 5;
      var10033 = 4 ^ 5;
      long var343 = 7598684888681805237L;
      Integer var330 = var10031;
      var342 = d<"x">(16667, 7616461947680238350L ^ var1);
      var361 = true;
      long var354 = 7598684888681805237L;
      this.ǯ = new NumberSetting<>(var298, var314, var330, var342);
      int var10028 = 30966;
      long var299 = 8632098141506131377L ^ var1;
      long var300 = 7586282619020725957L;
      String var287 = "Amuapkuot";
      var10029 = (short)13838;
      long var315 = 6668783686232841067L ^ var1;
      long var316 = 7599078417297701880L;
      String var302 = "Log when fireworks run low";
      var10030 = 3 ^ 3;
      boolean var345 = true;
      long var331 = 7584073795642668888L;
      this.ѽ = new BooleanSetting(var287, var302, Boolean.valueOf((boolean)var10030));
      int var10027 = 29955;
      long var288 = 8747008590557042765L ^ var1;
      long var289 = 7586282619020725957L;
      String var274 = "Sluatlhhc";
      var10028 = 3 >> 2;
      int var318 = 1;
      long var303 = 7598684888681805237L;
      Integer var291 = var10028;
      var10029 = 5 >> 3;
      boolean var332 = true;
      long var319 = 7598684888681805237L;
      Integer var305 = var10029;
      var318 = d<"x">(9140, 3920016824361699748L ^ var1);
      var345 = true;
      long var333 = 7598684888681805237L;
      this.И = new NumberSetting<>(var274, var291, var305, var318);
      int var10026 = 12654;
      long var275 = 7647621571123977272L ^ var1;
      long var276 = 7599078417297701880L;
      String var263 = "YLevel";
      var10027 = 3 >> 2;
      boolean var306 = true;
      long var292 = 7584073795642668888L;
      this.Ք = new BooleanSetting(var263, Boolean.valueOf((boolean)var10027));
      int var10025 = 31648;
      long var264 = 7546286740410095336L ^ var1;
      long var265 = 7586282619020725957L;
      String var254 = "Kaqak";
      var10026 = (short)16007;
      long var278 = 2174358277372318670L ^ var1;
      long var279 = 7599078417297701880L;
      String var267 = "Log when going below value";
      var10027 = d<"x">(19791, 7569076003778209619L ^ var1);
      boolean var307 = true;
      long var293 = 7598684888681805237L;
      Integer var281 = var10027;
      int var294 = 2 & 5;
      boolean var321 = true;
      long var308 = 7598684888681805237L;
      Integer var295 = var294;
      int var309 = d<"x">(22169, 4499037955863493762L ^ var1);
      boolean var334 = true;
      long var322 = 7598684888681805237L;
      this.ѣ = new NumberSetting<>(var254, var267, var281, var295, var309);
      short var10024 = 25238;
      long var255 = 45286459490455503L ^ var1;
      long var256 = 7586282619020725957L;
      String var245 = "Danhnj`";
      var10025 = 3 & 4;
      boolean var282 = true;
      long var268 = 7584073795642668888L;
      this.ļ = new BooleanSetting(var245, Boolean.valueOf((boolean)var10025));
      int var10023 = 8581;
      long var246 = 69912976364080372L ^ var1;
      long var247 = 7599078417297701880L;
      String var233 = "Level";
      var10024 = 3558;
      long var258 = 8337460241345093810L ^ var1;
      long var259 = 7586282619020725957L;
      String var249 = "Hhc'soai$`knj`$ffhrb$qekqb";
      var10025 = d<"x">(642, 8858765594167371930L ^ var1);
      boolean var283 = true;
      long var269 = 7598684888681805237L;
      Integer var261 = var10025;
      var10026 = d<"x">(642, 8858765594167371930L ^ var1);
      boolean var296 = true;
      long var284 = 7598684888681805237L;
      Integer var271 = var10026;
      int var285 = d<"x">(13232, 6915719454645213607L ^ var1);
      boolean var310 = true;
      long var297 = 7598684888681805237L;
      this.П = new NumberSetting<>(var233, var249, var261, var271, var285);
      var10023 = (short)8703;
      long var250 = 2405049893909105849L ^ var1;
      long var251 = 7599078417297701880L;
      C_4FB4CF var10020 = new C_4FB4CF(this, "Proximity", "");
      int var10022 = 1;
      var10022 = (boolean)1;
      int var10021 = 2 ^ 3;
      var10023 = 2 ^ 3;
      var10023 = 3 ^ 3;
      boolean var272 = true;
      int var262 = 5 >> 3;
      boolean var286 = true;
      long var273 = 7593794032345145092L;
      Setting_68FECE var197 = var10020.ό((boolean)var10023, (boolean)var10023, (boolean)var10021, (boolean)var10023, (boolean)var262);
      var10021 = 3 >> 2;
      boolean var237 = true;
      long var224 = 7596448383996792900L;
      Setting_68FECE var198 = var197.Ѷ((boolean)var10021);
      var10021 = 3 ^ 3;
      var237 = true;
      long var225 = 7597768649860622748L;
      Setting_68FECE var199 = var198.ū((boolean)var10021);
      var10021 = 3 ^ 3;
      var237 = true;
      var10022 = 3 & 4;
      boolean var252 = true;
      long var240 = 7598142030524600784L;
      Setting_68FECE var200 = var199.Ϭ((boolean)var10021, (boolean)var10022);
      var10021 = 3 ^ 3;
      var237 = true;
      long var227 = 7599639253964848807L;
      this.Ƅ = var200.ӿ((boolean)var10021);
      int var213 = 20565;
      long var228 = 7830015619151265041L ^ var1;
      long var229 = 7586282619020725957L;
      String var214 = "Bjbinat";
      var10022 = 3 ^ 3;
      var252 = true;
      long var242 = 7584073795642668888L;
      this.Ӻ = new BooleanSetting(var214, Boolean.valueOf((boolean)var10022));
      short var201 = 18095;
      long var215 = 7498418671235787748L ^ var1;
      long var216 = 7599078417297701880L;
      String var202 = "Wardens";
      var213 = 5 >> 3;
      var237 = true;
      long var231 = 7584073795642668888L;
      this.Ѭ = new BooleanSetting(var202, Boolean.valueOf((boolean)var213));
      int var10019 = 11073;
      long var203 = 4363231940734977547L ^ var1;
      long var204 = 7586282619020725957L;
      String var189 = "Thvsek";
      short var205 = 21890;
      long var218 = 1567232608827242721L ^ var1;
      long var219 = 7599078417297701880L;
      String var206 = "Disconnect before entering a portal";
      var213 = 3 >> 2;
      var237 = true;
      long var232 = 7584073795642668888L;
      this.ȵ = new BooleanSetting(var189, var206, Boolean.valueOf((boolean)var213));
      short var10018 = 31530;
      long var190 = 8424033946731632230L ^ var1;
      long var191 = 7586282619020725957L;
      String var183 = "PIPJmiadeupt";
      var10019 = 3 >> 2;
      boolean var221 = true;
      long var207 = 7584073795642668888L;
      this.Ҝ = new BooleanSetting(var183, Boolean.valueOf((boolean)var10019));
      int var10017 = 21236;
      long var184 = 9210961560546213795L ^ var1;
      long var185 = 7599078417297701880L;
      String var177 = "Range";
      long var193 = 7600252059248167966L;
      Float var186 = 6.0F;
      long var208 = 7600252059248167966L;
      Float var194 = 0.0F;
      long var222 = 7600252059248167966L;
      this.G = new NumberSetting<>(var177, var186, var194, 20.0F);
      short var10016 = 20315;
      long var178 = 1262485707565326887L ^ var1;
      long var179 = 7586282619020725957L;
      String var173 = "Dkhvcmiesat";
      var10017 = 3 >> 2;
      boolean var195 = true;
      long var187 = 7584073795642668888L;
      this.Ӛ = new BooleanSetting(var173, Boolean.valueOf((boolean)var10017));
      short var10015 = 30907;
      long var174 = 6966164050009380314L ^ var1;
      long var175 = 7599078417297701880L;
      String var170 = "Range";
      long var181 = 7600252059248167966L;
      Float var176 = 500.0F;
      long var188 = 7600252059248167966L;
      Float var182 = 0.0F;
      long var196 = 7600252059248167966L;
      this.ǰ = new NumberSetting<>(var170, var176, var182, 1000.0F);
      short var10014 = 20497;
      long var171 = 8925426451487292747L ^ var1;
      long var172 = 7586282619020725957L;
      this.Ý = new SimpleDateFormat("~}~}*IJ)c`'lo>ji=wt$f");
      short var10013 = 3124;
      long var168 = 1527826288181453164L ^ var1;
      long var169 = 7599078417297701880L;
      this.Û = new DecimalFormat(Version.$("NVN"));
      long var10010 = 7586115716431562749L;
      this.ͱ = -1.0;
      long var10008 = 7585359789282327713L;
      this.a = -1.0;
      long var10006 = 7598720747988472353L;
      this.ɵ = 65.0;
      long var10004 = 7587523364453328474L;
      this.Խ = null;
      long var10002 = 7601491520305980920L;
      ż = this;
      long var10001 = 7599942884240745946L;
      BooleanSetting var10000 = this.ū;
      int var10003 = 1;
      Setting[] var17 = new Setting[2];
      var10003 = (boolean)1;
      var10003 = 2 & 5;
      int var10005 = 1;
      long var105 = 7600703097086184749L;
      var17[var10003] = this.ա;
      var10003 = 4 ^ 5;
      var10005 = 4 ^ 5;
      long var107 = 7585174554986378719L;
      var17[var10003] = this.ȴ;
      e<"Ò">(var10000, var17, 7588120372141839864L, var1);
      var10001 = 7585174554986378719L;
      var10000 = this.ȴ;
      var10003 = 5 >> 2;
      Setting[] var19 = new Setting[5 >> 2];
      int var57 = 1;
      var57 = 3 & 4;
      int var108 = 1;
      long var109 = 7601059100903460138L;
      var19[var57] = this.e;
      e<"Ò">(var10000, var19, 7588120372141839864L, var1);
      var10001 = 7584943245566650190L;
      Setting_68FECE var6 = this.Ƅ;
      int var59 = 1;
      Setting[] var21 = new Setting[4];
      var59 = (boolean)1;
      var59 = 5 >> 3;
      var108 = (boolean)1;
      long var111 = 7596577000780117162L;
      var21[var59] = this.ȵ;
      var59 = 4 ^ 5;
      var108 = 4 ^ 5;
      long var113 = 7587767261698089418L;
      var21[var59] = this.Ҝ;
      int var114 = 1;
      long var115 = 7596758493104545166L;
      var21[2] = this.G;
      var114 = (boolean)1;
      long var117 = 7587803356240770471L;
      var21[3] = this.Ӛ;
      e<"Ò">(var6, var21, 7588120372141839864L, var1);
      var10001 = 7584943245566650190L;
      var10001 = 7601325102417464538L;
      var10000 = this.Ƅ.Ԙ();
      var59 = 2 ^ 3;
      Setting[] var24 = new Setting[2 ^ 3];
      int var64 = 1;
      var64 = 3 ^ 3;
      var114 = (boolean)1;
      long var119 = 7598219474487996557L;
      var24[var64] = this.Ӻ;
      e<"Ò">(var10000, var24, 7588120372141839864L, var1);
      var10001 = 7584943245566650190L;
      var10001 = 7585721955032100703L;
      var10000 = this.Ƅ.ű();
      var64 = 2 ^ 3;
      Setting[] var27 = new Setting[2 ^ 3];
      int var67 = 1;
      var67 = 5 >> 3;
      var114 = (boolean)1;
      long var121 = 7585590651898166185L;
      var27[var67] = this.Ѭ;
      e<"Ò">(var10000, var27, 7588120372141839864L, var1);
      var10001 = 7587803356240770471L;
      var10000 = this.Ӛ;
      var67 = 5 >> 2;
      Setting[] var29 = new Setting[5 >> 2];
      int var70 = 1;
      var70 = 3 ^ 3;
      var114 = (boolean)1;
      long var123 = 7584476822849454877L;
      var29[var70] = this.ǰ;
      e<"Ò">(var10000, var29, 7588120372141839864L, var1);
      var10001 = 7601561577803930313L;
      var10000 = this.Ք;
      int var72 = 1;
      Setting[] var31 = new Setting[2];
      var72 = (boolean)1;
      var72 = 3 >> 2;
      var114 = (boolean)1;
      long var125 = 7599354514352767891L;
      var31[var72] = this.ѣ;
      var72 = 3 >> 1;
      var114 = 3 >> 1;
      long var127 = 7599232657524935603L;
      var31[var72] = this.ļ;
      e<"Ò">(var10000, var31, 7588120372141839864L, var1);
      var10001 = 7599232657524935603L;
      var10000 = this.ļ;
      var72 = 4 ^ 5;
      Setting[] var33 = new Setting[4 ^ 5];
      int var77 = 1;
      var77 = 3 >> 2;
      boolean var128 = true;
      long var129 = 7601257225131257286L;
      var33[var77] = this.П;
      e<"Ò">(var10000, var33, 7588120372141839864L, var1);
      var10001 = 7588511905010614589L;
      var10000 = this.ʏ;
      var77 = 4 ^ 5;
      Setting[] var35 = new Setting[4 ^ 5];
      int var80 = 1;
      var80 = 2 & 5;
      var128 = true;
      long var131 = 7599568052375830621L;
      var35[var80] = this.ϛ;
      e<"Ò">(var10000, var35, 7588120372141839864L, var1);
      long var13 = 7587581019058794690L;
      Module_9862F5.ƒ();
      var10002 = 7600105971325182206L;
      BooleanSetting var36 = this.ˢ;
      boolean var82 = true;
      Setting[] var43 = new Setting[2];
      boolean var83 = true;
      int var84 = 2 & 5;
      boolean var132 = true;
      var10006 = 7601130348436728668L;
      var43[var84] = this.à;
      int var85 = 3 & 5;
      int var134 = 3 & 5;
      var10006 = 7599499086991653418L;
      var43[var85] = this.ѽ;
      e<"Ò">(var36, var43, 7588120372141839864L, var1);
      var10002 = 7601130348436728668L;
      BooleanSetting var37 = this.à;
      int var86 = 4 ^ 5;
      Setting[] var45 = new Setting[4 ^ 5];
      boolean var87 = true;
      int var88 = 3 ^ 3;
      boolean var136 = true;
      var10006 = 7598278040446111510L;
      var45[var88] = this.ǯ;
      e<"Ò">(var37, var45, 7588120372141839864L, var1);
      var10002 = 7599499086991653418L;
      BooleanSetting var38 = this.ѽ;
      int var89 = 3 >> 1;
      Setting[] var47 = new Setting[3 >> 1];
      boolean var90 = true;
      int var91 = 2 & 5;
      boolean var138 = true;
      var10006 = 7584854854699991032L;
      var47[var91] = this.И;
      e<"Ò">(var38, var47, 7588120372141839864L, var1);
      var10002 = 7584594155054389753L;
      BooleanSetting var39 = this.н;
      boolean var92 = true;
      Setting[] var49 = new Setting[2];
      boolean var93 = true;
      int var94 = 5 >> 3;
      boolean var140 = true;
      var10006 = 7584293226657761744L;
      var49[var94] = this.ҕ;
      int var95 = 3 >> 1;
      int var142 = 3 >> 1;
      var10006 = 7598996907207922711L;
      var49[var95] = this.õ;
      e<"Ò">(var39, var49, 7588120372141839864L, var1);
      int var50 = d<"x">(21949, 1003249591934697380L ^ var1);
      boolean var96 = true;
      Setting[] var51 = new Setting[var50];
      boolean var97 = true;
      int var98 = 2 & 5;
      boolean var144 = true;
      var10006 = 7588283745477532910L;
      var51[var98] = this.ʲ;
      boolean var146 = true;
      var10006 = 7584594155054389753L;
      var51[1] = this.н;
      boolean var148 = true;
      var10006 = 7596726253406820177L;
      var51[2] = this.C;
      boolean var150 = true;
      var10006 = 7601858975364147065L;
      var51[3] = this.Ό;
      boolean var152 = true;
      var10006 = 7586738461799991175L;
      var51[4] = this.Ш;
      boolean var154 = true;
      var10006 = 7599942884240745946L;
      var51[5] = this.ū;
      int var99 = d<"x">(8637, 6095508832515705775L ^ var1);
      boolean var156 = true;
      var10006 = 7597673085126734753L;
      var51[var99] = this.ώ;
      int var100 = d<"x">(24300, 6138527669956719871L ^ var1);
      boolean var158 = true;
      var10006 = 7588511905010614589L;
      var51[var100] = this.ʏ;
      int var101 = d<"x">(23703, 6611541612807075469L ^ var1);
      boolean var160 = true;
      var10006 = 7598925209437161635L;
      var51[var101] = this.ų;
      int var102 = d<"x">(18994, 7731714092568682532L ^ var1);
      boolean var162 = true;
      var10006 = 7601561577803930313L;
      var51[var102] = this.Ք;
      int var103 = d<"x">(10533, 2407898400533168955L ^ var1);
      boolean var164 = true;
      var10006 = 7600105971325182206L;
      var51[var103] = this.ˢ;
      int var104 = d<"x">(3457, 2284592927345698718L ^ var1);
      boolean var166 = true;
      var10006 = 7584943245566650190L;
      var51[var104] = this.Ƅ;
      e<"Ò">(this, var51, 7600945224096802114L, var1);

      try {
         long var14 = 7598126685244176493L;
         IEventBus var15 = RusherHackAPI.getEventBus();
         C_C7D9DB var41 = new C_C7D9DB(this);
         var10002 = 7595536568471249674L;
         var15.subscribe(var41);
         long var16 = 7587987636050590908L;
         if (Setting.ԉ()) {
            e<"ª">(new int[3], 7598798555612596956L, var1);
         }
      } catch (class_151 var4) {
         var10001 = 7599710410017449122L;
         throw a((Exception)var4);
      }
   }

   public ModuleCommand ƌ() {
      return new C_140861(this, this);
   }

   @Subscribe(
      stage = Stage.POST,
      priority = -900
   )
   private void ҁ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_20654F.b J
      // 003: ldc2_w 139568466588275
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -5864652119592585454
      // 00b: lload 2
      // 00c: invokedynamic ª (JJ)[I bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: ldc2_w -5858212615151595125
      // 01a: lload 2
      // 01b: invokedynamic N (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: aload 4
      // 022: ifnonnull 054
      // 025: ldc2_w -5855840390294457068
      // 028: lload 2
      // 029: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: ifnull 060
      // 031: goto 03e
      // 034: ldc2_w -5861565627623120014
      // 037: lload 2
      // 038: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: athrow
      // 03e: ldc2_w -5858212615151595125
      // 041: lload 2
      // 042: invokedynamic N (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: goto 054
      // 04a: ldc2_w -5861565627623120014
      // 04d: lload 2
      // 04e: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: athrow
      // 054: ldc2_w -5863201193053238803
      // 057: lload 2
      // 058: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: ifnonnull 06b
      // 060: return
      // 061: ldc2_w -5861565627623120014
      // 064: lload 2
      // 065: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: athrow
      // 06b: aload 1
      // 06c: aload 4
      // 06e: ifnonnull 0a6
      // 071: ldc2_w -5866357247545460478
      // 074: lload 2
      // 075: invokedynamic Ò (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: ifeq 095
      // 07d: goto 08a
      // 080: ldc2_w -5861565627623120014
      // 083: lload 2
      // 084: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: athrow
      // 08a: return
      // 08b: ldc2_w -5861565627623120014
      // 08e: lload 2
      // 08f: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: athrow
      // 095: aload 1
      // 096: dup
      // 097: bipush 2
      // 098: bipush 5
      // 099: iand
      // 09a: bipush 1
      // 09b: dup
      // 09c: pop2
      // 09d: ldc2_w -5863317579442329117
      // 0a0: lload 2
      // 0a1: invokedynamic Ó (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: ldc2_w -5864710321805434486
      // 0a9: lload 2
      // 0aa: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: aload 4
      // 0b1: ifnonnull 126
      // 0b4: ifnull 0ee
      // 0b7: goto 0c4
      // 0ba: ldc2_w -5861565627623120014
      // 0bd: lload 2
      // 0be: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: athrow
      // 0c4: aconst_null
      // 0c5: aload 1
      // 0c6: dup
      // 0c7: dup_x2
      // 0c8: ldc2_w -5864710321805434486
      // 0cb: lload 2
      // 0cc: invokedynamic Ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: ldc2_w -5862642681977303572
      // 0d4: lload 2
      // 0d5: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: ldc2_w -5864710321805434486
      // 0dd: lload 2
      // 0de: invokedynamic Ó (Ljava/lang/Object;Ljava/lang/String;JJ)V bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: return
      // 0e4: ldc2_w -5861565627623120014
      // 0e7: lload 2
      // 0e8: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: athrow
      // 0ee: aload 1
      // 0ef: dup
      // 0f0: ldc2_w -5858212615151595125
      // 0f3: lload 2
      // 0f4: invokedynamic N (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: ldc2_w -5855840390294457068
      // 0fc: lload 2
      // 0fd: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: ldc2_w -5867143195891339261
      // 105: lload 2
      // 106: invokedynamic Ò (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: ldc2_w -5854744191399809957
      // 10e: lload 2
      // 10f: invokedynamic Ò (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: ldc2_w -5864430297773198729
      // 117: lload 2
      // 118: invokedynamic Ý (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: ldc2_w -5863686342756477168
      // 120: lload 2
      // 121: invokedynamic Ò (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: checkcast java/lang/Boolean
      // 129: ldc2_w -5864781062911630863
      // 12c: lload 2
      // 12d: invokedynamic Ò (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: aload 4
      // 134: ifnonnull 31c
      // 137: ifeq 2fd
      // 13a: goto 147
      // 13d: ldc2_w -5861565627623120014
      // 140: lload 2
      // 141: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: athrow
      // 147: aload 1
      // 148: ldc2_w -5866117420038062035
      // 14b: lload 2
      // 14c: invokedynamic Ý (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: ldc2_w -1.0
      // 154: dcmpl
      // 155: aload 4
      // 157: ifnonnull 1c2
      // 15a: goto 167
      // 15d: ldc2_w -5861565627623120014
      // 160: lload 2
      // 161: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: athrow
      // 167: ifne 1a7
      // 16a: goto 177
      // 16d: ldc2_w -5861565627623120014
      // 170: lload 2
      // 171: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: athrow
      // 177: aload 1
      // 178: ldc2_w -5866908497232544911
      // 17b: lload 2
      // 17c: invokedynamic Ý (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: ldc2_w -1.0
      // 184: dcmpl
      // 185: aload 4
      // 187: ifnonnull 31c
      // 18a: goto 197
      // 18d: ldc2_w -5861565627623120014
      // 190: lload 2
      // 191: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: athrow
      // 197: ifeq 2fd
      // 19a: goto 1a7
      // 19d: ldc2_w -5861565627623120014
      // 1a0: lload 2
      // 1a1: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: athrow
      // 1a7: aload 1
      // 1a8: ldc2_w -5866117420038062035
      // 1ab: lload 2
      // 1ac: invokedynamic Ý (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: ldc2_w -1.0
      // 1b4: dcmpl
      // 1b5: goto 1c2
      // 1b8: ldc2_w -5861565627623120014
      // 1bb: lload 2
      // 1bc: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: athrow
      // 1c2: aload 4
      // 1c4: ifnonnull 217
      // 1c7: ifne 209
      // 1ca: goto 1d7
      // 1cd: ldc2_w -5861565627623120014
      // 1d0: lload 2
      // 1d1: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: athrow
      // 1d7: aload 1
      // 1d8: ldc2_w -5858212615151595125
      // 1db: lload 2
      // 1dc: invokedynamic N (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: ldc2_w -5855840390294457068
      // 1e4: lload 2
      // 1e5: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: ldc2_w -5866072436147024765
      // 1ed: lload 2
      // 1ee: invokedynamic Ò (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: ldc2_w -5866117420038062035
      // 1f6: lload 2
      // 1f7: invokedynamic Ó (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: goto 209
      // 1ff: ldc2_w -5861565627623120014
      // 202: lload 2
      // 203: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: athrow
      // 209: aload 1
      // 20a: ldc2_w -5866908497232544911
      // 20d: lload 2
      // 20e: invokedynamic Ý (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 213: ldc2_w -1.0
      // 216: dcmpl
      // 217: aload 4
      // 219: ifnonnull 2bd
      // 21c: ifne 25e
      // 21f: goto 22c
      // 222: ldc2_w -5861565627623120014
      // 225: lload 2
      // 226: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22b: athrow
      // 22c: aload 1
      // 22d: ldc2_w -5858212615151595125
      // 230: lload 2
      // 231: invokedynamic N (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 236: ldc2_w -5855840390294457068
      // 239: lload 2
      // 23a: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23f: ldc2_w -5867224973961014607
      // 242: lload 2
      // 243: invokedynamic Ò (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 248: ldc2_w -5866908497232544911
      // 24b: lload 2
      // 24c: invokedynamic Ó (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 251: goto 25e
      // 254: ldc2_w -5861565627623120014
      // 257: lload 2
      // 258: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25d: athrow
      // 25e: new net/minecraft/class_243
      // 261: dup
      // 262: aload 1
      // 263: ldc2_w -5866117420038062035
      // 266: lload 2
      // 267: invokedynamic Ý (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26c: ldc2_w -5858212615151595125
      // 26f: lload 2
      // 270: invokedynamic N (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 275: ldc2_w -5855840390294457068
      // 278: lload 2
      // 279: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27e: ldc2_w -5858512176058392226
      // 281: lload 2
      // 282: invokedynamic Ò (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 287: aload 1
      // 288: ldc2_w -5866908497232544911
      // 28b: lload 2
      // 28c: invokedynamic Ý (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 291: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 294: ldc2_w -5861991046927076235
      // 297: lload 2
      // 298: invokedynamic ª (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29d: aload 1
      // 29e: ldc2_w -5867794248951151411
      // 2a1: lload 2
      // 2a2: invokedynamic Ý (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a7: ldc2_w -5863686342756477168
      // 2aa: lload 2
      // 2ab: invokedynamic Ò (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b0: checkcast java/lang/Float
      // 2b3: ldc2_w -5856128505976777464
      // 2b6: lload 2
      // 2b7: invokedynamic Ò (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bc: fcmpg
      // 2bd: aload 4
      // 2bf: ifnonnull 31c
      // 2c2: ifgt 2fd
      // 2c5: goto 2d2
      // 2c8: ldc2_w -5861565627623120014
      // 2cb: lload 2
      // 2cc: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d1: athrow
      // 2d2: aload 1
      // 2d3: sipush 22193
      // 2d6: ldc2_w 5131987988858846268
      // 2d9: lload 2
      // 2da: lxor
      // 2db: invokedynamic s (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_20654F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e0: ldc2_w -5865953231867442923
      // 2e3: lload 2
      // 2e4: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e9: ldc2_w -5862642681977303572
      // 2ec: lload 2
      // 2ed: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f2: return
      // 2f3: ldc2_w -5861565627623120014
      // 2f6: lload 2
      // 2f7: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fc: athrow
      // 2fd: aload 1
      // 2fe: ldc2_w -5862315126319968397
      // 301: lload 2
      // 302: invokedynamic Ý (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 307: ldc2_w -5863686342756477168
      // 30a: lload 2
      // 30b: invokedynamic Ò (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 310: checkcast java/lang/Boolean
      // 313: ldc2_w -5864781062911630863
      // 316: lload 2
      // 317: invokedynamic Ò (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31c: aload 4
      // 31e: ifnonnull 3a8
      // 321: ifeq 389
      // 324: goto 331
      // 327: ldc2_w -5861565627623120014
      // 32a: lload 2
      // 32b: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 330: athrow
      // 331: ldc2_w -5861019450950503394
      // 334: lload 2
      // 335: invokedynamic ª (JJ)Z bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33a: aload 4
      // 33c: ifnonnull 3a8
      // 33f: goto 34c
      // 342: ldc2_w -5861565627623120014
      // 345: lload 2
      // 346: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34b: athrow
      // 34c: ifeq 389
      // 34f: goto 35c
      // 352: ldc2_w -5861565627623120014
      // 355: lload 2
      // 356: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35b: athrow
      // 35c: aload 1
      // 35d: sipush 2326
      // 360: ldc2_w 6377946142716027826
      // 363: lload 2
      // 364: lxor
      // 365: invokedynamic s (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_20654F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36a: ldc2_w -5862199301856150488
      // 36d: lload 2
      // 36e: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 373: ldc2_w -5862642681977303572
      // 376: lload 2
      // 377: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37c: goto 389
      // 37f: ldc2_w -5861565627623120014
      // 382: lload 2
      // 383: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 388: athrow
      // 389: aload 1
      // 38a: ldc2_w -5859681474519950055
      // 38d: lload 2
      // 38e: invokedynamic Ý (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 393: ldc2_w -5863686342756477168
      // 396: lload 2
      // 397: invokedynamic Ò (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39c: checkcast java/lang/Boolean
      // 39f: ldc2_w -5864781062911630863
      // 3a2: lload 2
      // 3a3: invokedynamic Ò (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a8: aload 4
      // 3aa: ifnonnull 51a
      // 3ad: ifeq 4fb
      // 3b0: goto 3bd
      // 3b3: ldc2_w -5861565627623120014
      // 3b6: lload 2
      // 3b7: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bc: athrow
      // 3bd: ldc2_w -5858212615151595125
      // 3c0: lload 2
      // 3c1: invokedynamic N (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c6: ldc2_w -5855840390294457068
      // 3c9: lload 2
      // 3ca: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cf: ldc2_w -5858512176058392226
      // 3d2: lload 2
      // 3d3: invokedynamic Ò (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d8: d2i
      // 3d9: aload 4
      // 3db: ifnonnull 51a
      // 3de: goto 3eb
      // 3e1: ldc2_w -5861565627623120014
      // 3e4: lload 2
      // 3e5: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ea: athrow
      // 3eb: aload 1
      // 3ec: ldc2_w -5861920973530479549
      // 3ef: lload 2
      // 3f0: invokedynamic Ý (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f5: ldc2_w -5863686342756477168
      // 3f8: lload 2
      // 3f9: invokedynamic Ò (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fe: checkcast java/lang/Integer
      // 401: ldc2_w -5856482014300207821
      // 404: lload 2
      // 405: invokedynamic Ò (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40a: if_icmpge 4fb
      // 40d: goto 41a
      // 410: ldc2_w -5861565627623120014
      // 413: lload 2
      // 414: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 419: athrow
      // 41a: ldc2_w -5858212615151595125
      // 41d: lload 2
      // 41e: invokedynamic N (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 423: ldc2_w -5855840390294457068
      // 426: lload 2
      // 427: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42c: ldc2_w -5858512176058392226
      // 42f: lload 2
      // 430: invokedynamic Ò (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 435: aload 1
      // 436: ldc2_w -5862555287538264591
      // 439: lload 2
      // 43a: invokedynamic Ý (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43f: dcmpg
      // 440: ifge 4d6
      // 443: goto 450
      // 446: ldc2_w -5861565627623120014
      // 449: lload 2
      // 44a: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44f: athrow
      // 450: aload 1
      // 451: sipush 13496
      // 454: ldc2_w 3883555708527140403
      // 457: lload 2
      // 458: lxor
      // 459: invokedynamic s (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_20654F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45e: ldc2_w -5865953231867442923
      // 461: lload 2
      // 462: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 467: bipush 2
      // 468: bipush 1
      // 469: dup
      // 46a: pop2
      // 46b: anewarray 585
      // 46e: bipush 1
      // 46f: dup
      // 470: pop2
      // 471: dup
      // 472: bipush 3
      // 473: bipush 4
      // 474: iand
      // 475: bipush 1
      // 476: dup
      // 477: pop2
      // 478: aload 1
      // 479: ldc2_w -5861920973530479549
      // 47c: lload 2
      // 47d: invokedynamic Ý (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 482: ldc2_w -5863686342756477168
      // 485: lload 2
      // 486: invokedynamic Ò (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48b: aastore
      // 48c: dup
      // 48d: bipush 3
      // 48e: bipush 5
      // 48f: iand
      // 490: dup
      // 491: dup
      // 492: pop2
      // 493: ldc2_w -5858212615151595125
      // 496: lload 2
      // 497: invokedynamic N (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49c: ldc2_w -5855840390294457068
      // 49f: lload 2
      // 4a0: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a5: ldc2_w -5858512176058392226
      // 4a8: lload 2
      // 4a9: invokedynamic Ò (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ae: d2i
      // 4af: ldc2_w -5862592830436920731
      // 4b2: lload 2
      // 4b3: invokedynamic ª (IJJ)Ljava/lang/Integer; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b8: aastore
      // 4b9: ldc2_w -5866261373926517940
      // 4bc: lload 2
      // 4bd: invokedynamic ª (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c2: ldc2_w -5862642681977303572
      // 4c5: lload 2
      // 4c6: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4cb: return
      // 4cc: ldc2_w -5861565627623120014
      // 4cf: lload 2
      // 4d0: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d5: athrow
      // 4d6: aload 1
      // 4d7: ldc2_w -5858212615151595125
      // 4da: lload 2
      // 4db: invokedynamic N (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e0: ldc2_w -5855840390294457068
      // 4e3: lload 2
      // 4e4: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e9: ldc2_w -5858512176058392226
      // 4ec: lload 2
      // 4ed: invokedynamic Ò (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f2: ldc2_w -5862555287538264591
      // 4f5: lload 2
      // 4f6: invokedynamic Ó (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fb: aload 1
      // 4fc: ldc2_w -5859681474519950055
      // 4ff: lload 2
      // 500: invokedynamic Ý (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 505: ldc2_w -5863686342756477168
      // 508: lload 2
      // 509: invokedynamic Ò (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50e: checkcast java/lang/Boolean
      // 511: ldc2_w -5864781062911630863
      // 514: lload 2
      // 515: invokedynamic Ò (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51a: aload 4
      // 51c: ifnonnull 6cd
      // 51f: ifeq 6ae
      // 522: goto 52f
      // 525: ldc2_w -5861565627623120014
      // 528: lload 2
      // 529: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52e: athrow
      // 52f: aload 1
      // 530: ldc2_w -5862010429158618013
      // 533: lload 2
      // 534: invokedynamic Ý (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 539: ldc2_w -5863686342756477168
      // 53c: lload 2
      // 53d: invokedynamic Ò (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 542: checkcast java/lang/Boolean
      // 545: ldc2_w -5864781062911630863
      // 548: lload 2
      // 549: invokedynamic Ò (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54e: aload 4
      // 550: ifnonnull 6cd
      // 553: goto 560
      // 556: ldc2_w -5861565627623120014
      // 559: lload 2
      // 55a: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55f: athrow
      // 560: ifeq 6ae
      // 563: goto 570
      // 566: ldc2_w -5861565627623120014
      // 569: lload 2
      // 56a: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56f: athrow
      // 570: ldc2_w -5858212615151595125
      // 573: lload 2
      // 574: invokedynamic N (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 579: ldc2_w -5855840390294457068
      // 57c: lload 2
      // 57d: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 582: ldc2_w -5858512176058392226
      // 585: lload 2
      // 586: invokedynamic Ò (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58b: d2i
      // 58c: aload 4
      // 58e: ifnonnull 6cd
      // 591: goto 59e
      // 594: ldc2_w -5861565627623120014
      // 597: lload 2
      // 598: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59d: athrow
      // 59e: aload 1
      // 59f: ldc2_w -5860020496134952426
      // 5a2: lload 2
      // 5a3: invokedynamic Ý (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a8: ldc2_w -5863686342756477168
      // 5ab: lload 2
      // 5ac: invokedynamic Ò (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b1: checkcast java/lang/Integer
      // 5b4: ldc2_w -5856482014300207821
      // 5b7: lload 2
      // 5b8: invokedynamic Ò (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5bd: if_icmple 6ae
      // 5c0: goto 5cd
      // 5c3: ldc2_w -5861565627623120014
      // 5c6: lload 2
      // 5c7: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5cc: athrow
      // 5cd: ldc2_w -5858212615151595125
      // 5d0: lload 2
      // 5d1: invokedynamic N (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d6: ldc2_w -5855840390294457068
      // 5d9: lload 2
      // 5da: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5df: ldc2_w -5858512176058392226
      // 5e2: lload 2
      // 5e3: invokedynamic Ò (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e8: aload 1
      // 5e9: ldc2_w -5862555287538264591
      // 5ec: lload 2
      // 5ed: invokedynamic Ý (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f2: dcmpl
      // 5f3: ifle 689
      // 5f6: goto 603
      // 5f9: ldc2_w -5861565627623120014
      // 5fc: lload 2
      // 5fd: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 602: athrow
      // 603: aload 1
      // 604: sipush 17784
      // 607: ldc2_w 8133540749648211926
      // 60a: lload 2
      // 60b: lxor
      // 60c: invokedynamic s (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_20654F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 611: ldc2_w -5862199301856150488
      // 614: lload 2
      // 615: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61a: bipush 2
      // 61b: bipush 1
      // 61c: dup
      // 61d: pop2
      // 61e: anewarray 585
      // 621: bipush 1
      // 622: dup
      // 623: pop2
      // 624: dup
      // 625: bipush 3
      // 626: bipush 4
      // 627: iand
      // 628: bipush 1
      // 629: dup
      // 62a: pop2
      // 62b: aload 1
      // 62c: ldc2_w -5860020496134952426
      // 62f: lload 2
      // 630: invokedynamic Ý (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 635: ldc2_w -5863686342756477168
      // 638: lload 2
      // 639: invokedynamic Ò (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63e: aastore
      // 63f: dup
      // 640: bipush 3
      // 641: bipush 5
      // 642: iand
      // 643: dup
      // 644: dup
      // 645: pop2
      // 646: ldc2_w -5858212615151595125
      // 649: lload 2
      // 64a: invokedynamic N (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64f: ldc2_w -5855840390294457068
      // 652: lload 2
      // 653: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 658: ldc2_w -5858512176058392226
      // 65b: lload 2
      // 65c: invokedynamic Ò (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 661: d2i
      // 662: ldc2_w -5862592830436920731
      // 665: lload 2
      // 666: invokedynamic ª (IJJ)Ljava/lang/Integer; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66b: aastore
      // 66c: ldc2_w -5866261373926517940
      // 66f: lload 2
      // 670: invokedynamic ª (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 675: ldc2_w -5862642681977303572
      // 678: lload 2
      // 679: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67e: return
      // 67f: ldc2_w -5861565627623120014
      // 682: lload 2
      // 683: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 688: athrow
      // 689: aload 1
      // 68a: ldc2_w -5858212615151595125
      // 68d: lload 2
      // 68e: invokedynamic N (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 693: ldc2_w -5855840390294457068
      // 696: lload 2
      // 697: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69c: ldc2_w -5858512176058392226
      // 69f: lload 2
      // 6a0: invokedynamic Ò (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a5: ldc2_w -5862555287538264591
      // 6a8: lload 2
      // 6a9: invokedynamic Ó (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ae: aload 1
      // 6af: ldc2_w -5861134364399212754
      // 6b2: lload 2
      // 6b3: invokedynamic Ý (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b8: ldc2_w -5863686342756477168
      // 6bb: lload 2
      // 6bc: invokedynamic Ò (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c1: checkcast java/lang/Boolean
      // 6c4: ldc2_w -5864781062911630863
      // 6c7: lload 2
      // 6c8: invokedynamic Ò (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6cd: aload 4
      // 6cf: ifnonnull 8e6
      // 6d2: ifeq 8c7
      // 6d5: goto 6e2
      // 6d8: ldc2_w -5861565627623120014
      // 6db: lload 2
      // 6dc: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e1: athrow
      // 6e2: aload 1
      // 6e3: ldc2_w -5860112736065885044
      // 6e6: lload 2
      // 6e7: invokedynamic Ý (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ec: ldc2_w -5863686342756477168
      // 6ef: lload 2
      // 6f0: invokedynamic Ò (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f5: checkcast java/lang/Boolean
      // 6f8: ldc2_w -5864781062911630863
      // 6fb: lload 2
      // 6fc: invokedynamic Ò (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 701: aload 4
      // 703: ifnonnull 833
      // 706: goto 713
      // 709: ldc2_w -5861565627623120014
      // 70c: lload 2
      // 70d: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 712: athrow
      // 713: ifeq 814
      // 716: goto 723
      // 719: ldc2_w -5861565627623120014
      // 71c: lload 2
      // 71d: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 722: athrow
      // 723: ldc2_w -5855271766789066352
      // 726: lload 2
      // 727: invokedynamic N (JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72c: bipush 3
      // 72d: bipush 4
      // 72e: iand
      // 72f: bipush 1
      // 730: dup
      // 731: pop2
      // 732: bipush 5
      // 733: bipush 2
      // 734: ishr
      // 735: dup
      // 736: dup
      // 737: pop2
      // 738: ldc2_w -5863838462350148607
      // 73b: lload 2
      // 73c: invokedynamic ª (Ljava/lang/Object;ZZJJ)I bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 741: aload 4
      // 743: ifnonnull 833
      // 746: goto 753
      // 749: ldc2_w -5861565627623120014
      // 74c: lload 2
      // 74d: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 752: athrow
      // 753: ifle 814
      // 756: goto 763
      // 759: ldc2_w -5861565627623120014
      // 75c: lload 2
      // 75d: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 762: athrow
      // 763: aload 1
      // 764: invokedynamic test (Lorg/rusherhack/client/impl/Module_20654F;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_20654F.lambda$onUpdate$0 (Lnet/minecraft/class_1799;)Z, (Lnet/minecraft/class_1799;)Z ]
      // 769: dup
      // 76a: astore 0
      // 76b: bipush 2
      // 76c: bipush 5
      // 76d: iand
      // 76e: bipush 1
      // 76f: dup
      // 770: pop2
      // 771: bipush 4
      // 772: bipush 5
      // 773: ixor
      // 774: dup
      // 775: dup
      // 776: pop2
      // 777: ldc2_w -5866958060171381674
      // 77a: lload 2
      // 77b: invokedynamic ª (Ljava/lang/Object;ZZJJ)I bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 780: aload 4
      // 782: ifnonnull 833
      // 785: bipush -1
      // 786: bipush 1
      // 787: dup
      // 788: pop2
      // 789: if_icmpne 814
      // 78c: goto 799
      // 78f: ldc2_w -5861565627623120014
      // 792: lload 2
      // 793: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 798: athrow
      // 799: aload 0
      // 79a: ldc2_w -5858212615151595125
      // 79d: lload 2
      // 79e: invokedynamic N (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a3: ldc2_w -5855840390294457068
      // 7a6: lload 2
      // 7a7: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7ac: ldc2_w -5856741957074765838
      // 7af: lload 2
      // 7b0: invokedynamic N (JJ)Lnet/minecraft/class_1304; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b5: ldc2_w -5867521869739847257
      // 7b8: lload 2
      // 7b9: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7be: ldc2_w -5856363386255758731
      // 7c1: lload 2
      // 7c2: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c7: aload 4
      // 7c9: ifnonnull 833
      // 7cc: goto 7d9
      // 7cf: ldc2_w -5861565627623120014
      // 7d2: lload 2
      // 7d3: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d8: athrow
      // 7d9: ifne 814
      // 7dc: goto 7e9
      // 7df: ldc2_w -5861565627623120014
      // 7e2: lload 2
      // 7e3: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e8: athrow
      // 7e9: aload 1
      // 7ea: sipush 29542
      // 7ed: ldc2_w 2111921813810878936
      // 7f0: lload 2
      // 7f1: lxor
      // 7f2: invokedynamic s (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_20654F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f7: ldc2_w -5865953231867442923
      // 7fa: lload 2
      // 7fb: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 800: ldc2_w -5862642681977303572
      // 803: lload 2
      // 804: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 809: return
      // 80a: ldc2_w -5861565627623120014
      // 80d: lload 2
      // 80e: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 813: athrow
      // 814: aload 1
      // 815: ldc2_w -5861776435286032902
      // 818: lload 2
      // 819: invokedynamic Ý (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81e: ldc2_w -5863686342756477168
      // 821: lload 2
      // 822: invokedynamic Ò (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 827: checkcast java/lang/Boolean
      // 82a: ldc2_w -5864781062911630863
      // 82d: lload 2
      // 82e: invokedynamic Ò (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 833: aload 4
      // 835: ifnonnull 8e6
      // 838: ifeq 8c7
      // 83b: goto 848
      // 83e: ldc2_w -5861565627623120014
      // 841: lload 2
      // 842: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 847: athrow
      // 848: ldc2_w -5855452086069086795
      // 84b: lload 2
      // 84c: invokedynamic N (JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 851: bipush 2
      // 852: bipush 5
      // 853: iand
      // 854: bipush 1
      // 855: dup
      // 856: pop2
      // 857: bipush 3
      // 858: bipush 1
      // 859: ishr
      // 85a: dup
      // 85b: dup
      // 85c: pop2
      // 85d: ldc2_w -5863838462350148607
      // 860: lload 2
      // 861: invokedynamic ª (Ljava/lang/Object;ZZJJ)I bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 866: dup
      // 867: istore 0
      // 868: aload 4
      // 86a: ifnonnull 8e6
      // 86d: aload 1
      // 86e: ldc2_w -5867416217101928408
      // 871: lload 2
      // 872: invokedynamic Ý (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 877: ldc2_w -5863686342756477168
      // 87a: lload 2
      // 87b: invokedynamic Ò (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 880: checkcast java/lang/Integer
      // 883: ldc2_w -5856482014300207821
      // 886: lload 2
      // 887: invokedynamic Ò (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88c: if_icmpgt 8c7
      // 88f: goto 89c
      // 892: ldc2_w -5861565627623120014
      // 895: lload 2
      // 896: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89b: athrow
      // 89c: aload 1
      // 89d: sipush 21615
      // 8a0: ldc2_w 4540653769843719872
      // 8a3: lload 2
      // 8a4: lxor
      // 8a5: invokedynamic s (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_20654F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8aa: ldc2_w -5862199301856150488
      // 8ad: lload 2
      // 8ae: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b3: ldc2_w -5862642681977303572
      // 8b6: lload 2
      // 8b7: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8bc: return
      // 8bd: ldc2_w -5861565627623120014
      // 8c0: lload 2
      // 8c1: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c6: athrow
      // 8c7: aload 1
      // 8c8: ldc2_w -5855691285701495942
      // 8cb: lload 2
      // 8cc: invokedynamic Ý (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d1: ldc2_w -5863686342756477168
      // 8d4: lload 2
      // 8d5: invokedynamic Ò (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8da: checkcast java/lang/Boolean
      // 8dd: ldc2_w -5864781062911630863
      // 8e0: lload 2
      // 8e1: invokedynamic Ò (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e6: ifeq a47
      // 8e9: ldc2_w -5858212615151595125
      // 8ec: lload 2
      // 8ed: invokedynamic N (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f2: ldc2_w -5855840390294457068
      // 8f5: lload 2
      // 8f6: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8fb: ldc2_w -5862706626322602022
      // 8fe: lload 2
      // 8ff: invokedynamic Ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 904: astore 0
      // 905: ldc2_w -5858212615151595125
      // 908: lload 2
      // 909: invokedynamic N (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90e: ldc2_w -5863201193053238803
      // 911: lload 2
      // 912: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 917: aload 0
      // 918: ldc2_w -5860891362760448935
      // 91b: lload 2
      // 91c: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 921: ldc2_w -5863815776807997098
      // 924: lload 2
      // 925: invokedynamic N (JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92a: ldc2_w -5861392942044024421
      // 92d: lload 2
      // 92e: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 933: aload 4
      // 935: ifnonnull 9b2
      // 938: ifne 9a1
      // 93b: goto 948
      // 93e: ldc2_w -5861565627623120014
      // 941: lload 2
      // 942: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 947: athrow
      // 948: ldc2_w -5858212615151595125
      // 94b: lload 2
      // 94c: invokedynamic N (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 951: ldc2_w -5863201193053238803
      // 954: lload 2
      // 955: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95a: aload 0
      // 95b: ldc2_w -5860702996885774294
      // 95e: lload 2
      // 95f: invokedynamic Ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 964: ldc2_w -5860891362760448935
      // 967: lload 2
      // 968: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96d: ldc2_w -5863815776807997098
      // 970: lload 2
      // 971: invokedynamic N (JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 976: ldc2_w -5861392942044024421
      // 979: lload 2
      // 97a: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97f: aload 4
      // 981: ifnonnull 9b6
      // 984: goto 991
      // 987: ldc2_w -5861565627623120014
      // 98a: lload 2
      // 98b: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 990: athrow
      // 991: ifeq 9b5
      // 994: goto 9a1
      // 997: ldc2_w -5861565627623120014
      // 99a: lload 2
      // 99b: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a0: athrow
      // 9a1: bipush 1
      // 9a2: dup
      // 9a3: dup
      // 9a4: pop2
      // 9a5: goto 9b2
      // 9a8: ldc2_w -5861565627623120014
      // 9ab: lload 2
      // 9ac: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b1: athrow
      // 9b2: goto 9b9
      // 9b5: bipush 0
      // 9b6: bipush 1
      // 9b7: dup
      // 9b8: pop2
      // 9b9: istore 5
      // 9bb: aload 0
      // 9bc: fconst_1
      // 9bd: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_20654F.lambda$onUpdate$1 (Lnet/minecraft/class_2338;)Z, (Lnet/minecraft/class_2338;)Z ]
      // 9c2: ldc2_w -5859847649197718377
      // 9c5: lload 2
      // 9c6: invokedynamic ª (Ljava/lang/Object;FLjava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9cb: ldc2_w -5855109096738216290
      // 9ce: lload 2
      // 9cf: invokedynamic Ò (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d4: aload 4
      // 9d6: ifnonnull 9fd
      // 9d9: ifne 9fc
      // 9dc: goto 9e9
      // 9df: ldc2_w -5861565627623120014
      // 9e2: lload 2
      // 9e3: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e8: athrow
      // 9e9: bipush 4
      // 9ea: bipush 5
      // 9eb: ixor
      // 9ec: dup
      // 9ed: dup
      // 9ee: pop2
      // 9ef: goto a00
      // 9f2: ldc2_w -5861565627623120014
      // 9f5: lload 2
      // 9f6: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9fb: athrow
      // 9fc: bipush 0
      // 9fd: bipush 1
      // 9fe: dup
      // 9ff: pop2
      // a00: istore 6
      // a02: aload 4
      // a04: ifnonnull a46
      // a07: iload 6
      // a09: ifeq a47
      // a0c: goto a19
      // a0f: ldc2_w -5861565627623120014
      // a12: lload 2
      // a13: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a18: athrow
      // a19: aload 1
      // a1a: sipush 25409
      // a1d: ldc2_w 7255164367940258284
      // a20: lload 2
      // a21: lxor
      // a22: invokedynamic s (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_20654F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a27: ldc2_w -5865953231867442923
      // a2a: lload 2
      // a2b: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a30: ldc2_w -5862642681977303572
      // a33: lload 2
      // a34: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a39: goto a46
      // a3c: ldc2_w -5861565627623120014
      // a3f: lload 2
      // a40: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a45: athrow
      // a46: return
      // a47: ldc2_w -5866769010189676176
      // a4a: lload 2
      // a4b: invokedynamic ª (JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a50: ldc2_w -5861803910174399137
      // a53: lload 2
      // a54: invokedynamic Ò (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a59: astore 0
      // a5a: aload 0
      // a5b: ldc2_w -5861193026673193614
      // a5e: lload 2
      // a5f: invokedynamic Ò (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a64: ifeq cfc
      // a67: aload 0
      // a68: ldc2_w -5860742040866311525
      // a6b: lload 2
      // a6c: invokedynamic Ò (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a71: checkcast net/minecraft/class_1297
      // a74: astore 5
      // a76: aload 1
      // a77: ldc2_w -5863723980271859987
      // a7a: lload 2
      // a7b: invokedynamic Ý (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a80: ldc2_w -5863686342756477168
      // a83: lload 2
      // a84: invokedynamic Ò (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a89: checkcast java/lang/Boolean
      // a8c: ldc2_w -5864781062911630863
      // a8f: lload 2
      // a90: invokedynamic Ò (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a95: aload 4
      // a97: ifnonnull c03
      // a9a: ifeq bee
      // a9d: goto aaa
      // aa0: ldc2_w -5861565627623120014
      // aa3: lload 2
      // aa4: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa9: athrow
      // aaa: aload 5
      // aac: instanceof net/minecraft/class_1511
      // aaf: aload 4
      // ab1: ifnonnull c03
      // ab4: goto ac1
      // ab7: ldc2_w -5861565627623120014
      // aba: lload 2
      // abb: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac0: athrow
      // ac1: ifeq bee
      // ac4: goto ad1
      // ac7: ldc2_w -5861565627623120014
      // aca: lload 2
      // acb: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad0: athrow
      // ad1: aload 5
      // ad3: checkcast net/minecraft/class_1511
      // ad6: dup
      // ad7: astore 6
      // ad9: ldc2_w -5858212615151595125
      // adc: lload 2
      // add: invokedynamic N (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae2: ldc2_w -5855840390294457068
      // ae5: lload 2
      // ae6: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aeb: bipush 1
      // aec: dup
      // aed: pop2
      // aee: bipush 3
      // aef: bipush 4
      // af0: iand
      // af1: bipush 3
      // af2: bipush 5
      // af3: iand
      // af4: dup_x1
      // af5: dup
      // af6: pop2
      // af7: ldc2_w -5856563026120431676
      // afa: lload 2
      // afb: invokedynamic ª (Ljava/lang/Object;Ljava/lang/Object;ZIJJ)F bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b00: ldc2_w -5858212615151595125
      // b03: lload 2
      // b04: invokedynamic N (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b09: ldc2_w -5855840390294457068
      // b0c: lload 2
      // b0d: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b12: ldc2_w -5867143195891339261
      // b15: lload 2
      // b16: invokedynamic Ò (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1b: ldc2_w -5858212615151595125
      // b1e: lload 2
      // b1f: invokedynamic N (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b24: ldc2_w -5855840390294457068
      // b27: lload 2
      // b28: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2d: ldc2_w -5861271957791138413
      // b30: lload 2
      // b31: invokedynamic Ò (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b36: fadd
      // b37: fcmpl
      // b38: aload 4
      // b3a: ifnonnull c03
      // b3d: iflt bee
      // b40: goto b4d
      // b43: ldc2_w -5861565627623120014
      // b46: lload 2
      // b47: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4c: athrow
      // b4d: aload 1
      // b4e: aload 4
      // b50: ifnonnull bce
      // b53: goto b60
      // b56: ldc2_w -5861565627623120014
      // b59: lload 2
      // b5a: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5f: athrow
      // b60: ldc2_w -5861707983116105843
      // b63: lload 2
      // b64: invokedynamic Ý (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b69: ldc2_w -5863686342756477168
      // b6c: lload 2
      // b6d: invokedynamic Ò (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b72: checkcast java/lang/Boolean
      // b75: ldc2_w -5864781062911630863
      // b78: lload 2
      // b79: invokedynamic Ò (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7e: ifeq bcd
      // b81: goto b8e
      // b84: ldc2_w -5861565627623120014
      // b87: lload 2
      // b88: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8d: athrow
      // b8e: ldc2_w -5858212615151595125
      // b91: lload 2
      // b92: invokedynamic N (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b97: ldc2_w -5855840390294457068
      // b9a: lload 2
      // b9b: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba0: ldc2_w -5858324590150393228
      // ba3: lload 2
      // ba4: invokedynamic N (JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba9: ldc2_w -5855938460908689540
      // bac: lload 2
      // bad: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb2: ifeq bcd
      // bb5: goto bc2
      // bb8: ldc2_w -5861565627623120014
      // bbb: lload 2
      // bbc: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc1: athrow
      // bc2: return
      // bc3: ldc2_w -5861565627623120014
      // bc6: lload 2
      // bc7: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bcc: athrow
      // bcd: aload 1
      // bce: sipush 7790
      // bd1: ldc2_w 4805228857098302670
      // bd4: lload 2
      // bd5: lxor
      // bd6: invokedynamic s (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_20654F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bdb: ldc2_w -5862199301856150488
      // bde: lload 2
      // bdf: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be4: ldc2_w -5862642681977303572
      // be7: lload 2
      // be8: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bed: return
      // bee: aload 1
      // bef: ldc2_w -5867292057748348770
      // bf2: lload 2
      // bf3: invokedynamic Ý (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Setting_68FECE; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf8: aload 5
      // bfa: ldc2_w -5860857677374420010
      // bfd: lload 2
      // bfe: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c03: aload 4
      // c05: ifnonnull c1d
      // c08: ifeq a5a
      // c0b: goto c18
      // c0e: ldc2_w -5861565627623120014
      // c11: lload 2
      // c12: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c17: athrow
      // c18: aload 5
      // c1a: instanceof org/rusherhack/client/C_39B1C0
      // c1d: aload 4
      // c1f: ifnonnull c7d
      // c22: ifeq c40
      // c25: goto c32
      // c28: ldc2_w -5861565627623120014
      // c2b: lload 2
      // c2c: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c31: athrow
      // c32: aload 0
      // c33: goto a5b
      // c36: ldc2_w -5861565627623120014
      // c39: lload 2
      // c3a: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c3f: athrow
      // c40: ldc2_w -5858212615151595125
      // c43: lload 2
      // c44: invokedynamic N (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c49: ldc2_w -5855840390294457068
      // c4c: lload 2
      // c4d: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c52: aload 5
      // c54: ldc2_w -5858614325928042336
      // c57: lload 2
      // c58: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c5d: aload 1
      // c5e: ldc2_w -5855511992434795938
      // c61: lload 2
      // c62: invokedynamic Ý (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c67: ldc2_w -5863686342756477168
      // c6a: lload 2
      // c6b: invokedynamic Ò (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c70: checkcast java/lang/Float
      // c73: ldc2_w -5856128505976777464
      // c76: lload 2
      // c77: invokedynamic Ò (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c7c: fcmpg
      // c7d: aload 4
      // c7f: ifnonnull c9d
      // c82: ifgt a5a
      // c85: goto c92
      // c88: ldc2_w -5861565627623120014
      // c8b: lload 2
      // c8c: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c91: athrow
      // c92: aload 5
      // c94: ldc2_w -5867845850246599955
      // c97: lload 2
      // c98: invokedynamic Ò (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9d: ifeq a5a
      // ca0: aload 5
      // ca2: instanceof net/minecraft/class_1657
      // ca5: aload 4
      // ca7: ifnonnull a64
      // caa: aload 5
      // cac: swap
      // cad: ifeq cd2
      // cb0: checkcast net/minecraft/class_1657
      // cb3: ldc2_w -5859625602229255509
      // cb6: lload 2
      // cb7: invokedynamic Ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cbc: ldc2_w -5856172633229207870
      // cbf: lload 2
      // cc0: invokedynamic Ò (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cc5: goto cdb
      // cc8: ldc2_w -5861565627623120014
      // ccb: lload 2
      // ccc: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cd1: athrow
      // cd2: ldc2_w -5859535290933994342
      // cd5: lload 2
      // cd6: invokedynamic ª (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cdb: astore 6
      // cdd: aload 1
      // cde: aload 6
      // ce0: sipush 4606
      // ce3: ldc2_w 4487124349119331093
      // ce6: lload 2
      // ce7: lxor
      // ce8: invokedynamic s (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_20654F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ced: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // cf2: ldc2_w -5862642681977303572
      // cf5: lload 2
      // cf6: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cfb: return
      // cfc: return
   }

   private void Ȉ(float param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_20654F.b J
      // 003: ldc2_w 51524522646413
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 5143886804657692396
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 011: astore 4
      // 013: aload 0
      // 014: fload 1
      // 015: fstore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w 5140343022728465396
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_20654F.ū Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w 5142636219455323886
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w 5143757843890374671
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: aload 4
      // 038: ifnonnull 07f
      // 03b: ifeq 0ff
      // 03e: goto 04e
      // 041: ldc2_w 5141379239968475788
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast java/lang/Exception
      // 04a: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 04d: athrow
      // 04e: fload 0
      // 04f: aload 1
      // 050: ldc2_w 5140118203313595139
      // 053: lload 2
      // 054: pop2
      // 055: pop2
      // 056: getfield org/rusherhack/client/impl/Module_20654F.ա Lorg/rusherhack/core/setting/NumberSetting;
      // 059: ldc2_w 5142636219455323886
      // 05c: lload 2
      // 05d: pop2
      // 05e: pop2
      // 05f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 062: checkcast java/lang/Float
      // 065: ldc2_w 5135381298146639094
      // 068: lload 2
      // 069: pop2
      // 06a: pop2
      // 06b: invokevirtual java/lang/Float.floatValue ()F
      // 06e: fcmpl
      // 06f: goto 07f
      // 072: ldc2_w 5141379239968475788
      // 075: lload 2
      // 076: pop2
      // 077: pop2
      // 078: checkcast java/lang/Exception
      // 07b: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 07e: athrow
      // 07f: aload 4
      // 081: ifnonnull 0aa
      // 084: ifgt 0ff
      // 087: goto 097
      // 08a: ldc2_w 5141379239968475788
      // 08d: lload 2
      // 08e: pop2
      // 08f: pop2
      // 090: checkcast java/lang/Exception
      // 093: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 096: athrow
      // 097: fload 0
      // 098: fconst_0
      // 099: fcmpg
      // 09a: goto 0aa
      // 09d: ldc2_w 5141379239968475788
      // 0a0: lload 2
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: checkcast java/lang/Exception
      // 0a6: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0a9: athrow
      // 0aa: aload 4
      // 0ac: ifnonnull 0e7
      // 0af: ifle 0ff
      // 0b2: goto 0c2
      // 0b5: ldc2_w 5141379239968475788
      // 0b8: lload 2
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: checkcast java/lang/Exception
      // 0be: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0c1: athrow
      // 0c2: ldc2_w 5137800792759908469
      // 0c5: lload 2
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0cb: ldc2_w 5134497821466001338
      // 0ce: lload 2
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 0d4: instanceof net/minecraft/class_418
      // 0d7: goto 0e7
      // 0da: ldc2_w 5141379239968475788
      // 0dd: lload 2
      // 0de: pop2
      // 0df: pop2
      // 0e0: checkcast java/lang/Exception
      // 0e3: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0e6: athrow
      // 0e7: aload 4
      // 0e9: ifnonnull 134
      // 0ec: ifeq 100
      // 0ef: goto 0ff
      // 0f2: ldc2_w 5141379239968475788
      // 0f5: lload 2
      // 0f6: pop2
      // 0f7: pop2
      // 0f8: checkcast java/lang/Exception
      // 0fb: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0fe: athrow
      // 0ff: return
      // 100: aload 1
      // 101: aload 4
      // 103: ifnonnull 1d6
      // 106: ldc2_w 5146969399655488497
      // 109: lload 2
      // 10a: pop2
      // 10b: pop2
      // 10c: getfield org/rusherhack/client/impl/Module_20654F.ȴ Lorg/rusherhack/core/setting/BooleanSetting;
      // 10f: ldc2_w 5142636219455323886
      // 112: lload 2
      // 113: pop2
      // 114: pop2
      // 115: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 118: checkcast java/lang/Boolean
      // 11b: ldc2_w 5143757843890374671
      // 11e: lload 2
      // 11f: pop2
      // 120: pop2
      // 121: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 124: goto 134
      // 127: ldc2_w 5141379239968475788
      // 12a: lload 2
      // 12b: pop2
      // 12c: pop2
      // 12d: checkcast java/lang/Exception
      // 130: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 133: athrow
      // 134: ifeq 1d5
      // 137: ldc2_w 5137864872899873674
      // 13a: lload 2
      // 13b: invokedynamic N (JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: bipush 3
      // 141: bipush 4
      // 142: iand
      // 143: bipush 1
      // 144: dup
      // 145: pop2
      // 146: bipush 5
      // 147: bipush 2
      // 148: ishr
      // 149: dup
      // 14a: dup
      // 14b: pop2
      // 14c: ldc2_w 5143433821149550079
      // 14f: lload 2
      // 150: invokedynamic ª (Ljava/lang/Object;ZZJJ)I bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: istore 5
      // 157: aload 4
      // 159: ifnonnull 217
      // 15c: ldc2_w 5137800792759908469
      // 15f: lload 2
      // 160: pop2
      // 161: pop2
      // 162: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 165: ldc2_w 5135704478747253994
      // 168: lload 2
      // 169: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: ldc2_w 5137864872899873674
      // 171: lload 2
      // 172: invokedynamic N (JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: ldc2_w 5135747127636168322
      // 17a: lload 2
      // 17b: invokedynamic Ò (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_20654F.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: ifeq 1d5
      // 183: goto 193
      // 186: ldc2_w 5141379239968475788
      // 189: lload 2
      // 18a: pop2
      // 18b: pop2
      // 18c: checkcast java/lang/Exception
      // 18f: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 192: athrow
      // 193: iload 5
      // 195: aload 1
      // 196: ldc2_w 5139209213399524100
      // 199: lload 2
      // 19a: pop2
      // 19b: pop2
      // 19c: getfield org/rusherhack/client/impl/Module_20654F.e Lorg/rusherhack/core/setting/NumberSetting;
      // 19f: ldc2_w 5142636219455323886
      // 1a2: lload 2
      // 1a3: pop2
      // 1a4: pop2
      // 1a5: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1a8: checkcast java/lang/Integer
      // 1ab: ldc2_w 5136294423997312205
      // 1ae: lload 2
      // 1af: pop2
      // 1b0: pop2
      // 1b1: invokevirtual java/lang/Integer.intValue ()I
      // 1b4: if_icmplt 1d5
      // 1b7: goto 1c7
      // 1ba: ldc2_w 5141379239968475788
      // 1bd: lload 2
      // 1be: pop2
      // 1bf: pop2
      // 1c0: checkcast java/lang/Exception
      // 1c3: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1c6: athrow
      // 1c7: return
      // 1c8: ldc2_w 5141379239968475788
      // 1cb: lload 2
      // 1cc: pop2
      // 1cd: pop2
      // 1ce: checkcast java/lang/Exception
      // 1d1: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1d4: athrow
      // 1d5: aload 1
      // 1d6: dup
      // 1d7: ldc2_w 5146580310544701744
      // 1da: lload 2
      // 1db: pop2
      // 1dc: pop2
      // 1dd: getfield org/rusherhack/client/impl/Module_20654F.Û Ljava/text/DecimalFormat;
      // 1e0: fload 0
      // 1e1: f2d
      // 1e2: ldc2_w 5145718712361905757
      // 1e5: lload 2
      // 1e6: pop2
      // 1e7: pop2
      // 1e8: invokevirtual java/text/NumberFormat.format (D)Ljava/lang/String;
      // 1eb: sipush 31500
      // 1ee: ldc2_w 8875123106954803288
      // 1f1: lload 2
      // 1f2: lxor
      // 1f3: pop2
      // 1f4: pop
      // 1f5: ldc_w "you only have "
      // 1f8: swap
      // 1f9: sipush 23393
      // 1fc: ldc2_w 96735724360325160
      // 1ff: lload 2
      // 200: lxor
      // 201: pop2
      // 202: pop
      // 203: ldc_w " health left"
      // 206: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 20b: ldc2_w 5142518934334006290
      // 20e: lload 2
      // 20f: pop2
      // 210: pop2
      // 211: checkcast java/lang/String
      // 214: invokevirtual org/rusherhack/client/impl/Module_20654F.ե (Ljava/lang/String;)V
      // 217: return
   }

   @Subscribe
   private void ȳ(EventLoadWorld var1) {
      long var2 = b ^ 137594392686725L;
      long var10002 = -1418063454827653369L;
      this.ɵ = 65.0;
   }

   private void Ғ(String var1) {
      long var2 = b ^ 126493964242540L;
      long var10002 = -3277687126750585451L;
      this.Խ = var1;
   }

   @Override
   public void onEnable() {
      long var1 = b ^ 68473080192898L;
      long var10002 = -4371511243166320640L;
      this.ɵ = 65.0;
   }

   @Override
   public String getMetadata() {
      long var1 = b ^ 59744244399249L;
      long var10001 = 2326468539712455711L;
      var10001 = 2324500550002498034L;
      Object var10000 = this.ա.getValue();
      var10001 = 2339262392602474077L;
      return String.valueOf(var10000);
   }

   @Subscribe
   private void Ĵ(EventPacket$Receive param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_20654F.b J
      // 03: ldc2_w 65572120410659
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 7407529360206331714
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 11: astore 4
      // 13: aload 0
      // 14: astore 6
      // 16: aload 1
      // 17: ldc2_w 7417613888194718490
      // 1a: lload 2
      // 1b: pop2
      // 1c: pop2
      // 1d: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 20: dup
      // 21: astore 0
      // 22: instanceof net/minecraft/class_2749
      // 25: aload 4
      // 27: ifnonnull 98
      // 2a: ifeq 8b
      // 2d: goto 3d
      // 30: ldc2_w 7419623567900060450
      // 33: lload 2
      // 34: pop2
      // 35: pop2
      // 36: checkcast java/lang/Exception
      // 39: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3c: athrow
      // 3d: aload 0
      // 3e: checkcast net/minecraft/class_2749
      // 41: astore 5
      // 43: aload 6
      // 45: aload 4
      // 47: ifnonnull 76
      // 4a: ldc2_w 7405824781946024274
      // 4d: lload 2
      // 4e: pop2
      // 4f: pop2
      // 50: invokevirtual org/rusherhack/client/impl/Module_20654F.Ҧ ()Z
      // 53: ifeq 74
      // 56: goto 66
      // 59: ldc2_w 7419623567900060450
      // 5c: lload 2
      // 5d: pop2
      // 5e: pop2
      // 5f: checkcast java/lang/Exception
      // 62: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 65: athrow
      // 66: return
      // 67: ldc2_w 7419623567900060450
      // 6a: lload 2
      // 6b: pop2
      // 6c: pop2
      // 6d: checkcast java/lang/Exception
      // 70: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 73: athrow
      // 74: aload 6
      // 76: aload 5
      // 78: ldc2_w 7416946725196775674
      // 7b: lload 2
      // 7c: pop2
      // 7d: pop2
      // 7e: invokevirtual net/minecraft/class_2749.method_11833 ()F
      // 81: ldc2_w 7417288268069987339
      // 84: lload 2
      // 85: pop2
      // 86: pop2
      // 87: invokevirtual org/rusherhack/client/impl/Module_20654F.Ȉ (F)V
      // 8a: return
      // 8b: aload 1
      // 8c: ldc2_w 7417613888194718490
      // 8f: lload 2
      // 90: pop2
      // 91: pop2
      // 92: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 95: instanceof net/minecraft/class_2661
      // 98: ifeq bc
      // 9b: aload 6
      // 9d: bipush 3
      // 9e: bipush 1
      // 9f: ishr
      // a0: dup
      // a1: dup
      // a2: pop2
      // a3: ldc2_w 7417722116862615987
      // a6: lload 2
      // a7: pop2
      // a8: pop2
      // a9: putfield org/rusherhack/client/impl/Module_20654F.ɐ Z
      // ac: goto bc
      // af: ldc2_w 7419623567900060450
      // b2: lload 2
      // b3: pop2
      // b4: pop2
      // b5: checkcast java/lang/Exception
      // b8: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // bb: athrow
      // bc: return
   }

   @Subscribe
   private void Ȗ(C_C02A9B param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_20654F.b J
      // 03: ldc2_w 14403819543977
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -4519676625085638456
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w -4517971497120114984
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: invokevirtual org/rusherhack/client/impl/Module_20654F.Ҧ ()Z
      // 21: aload 4
      // 23: ifnonnull 5f
      // 26: ifeq 3a
      // 29: goto 39
      // 2c: ldc2_w -4504168176087397208
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: checkcast java/lang/Exception
      // 35: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 38: athrow
      // 39: return
      // 3a: aload 0
      // 3b: ldc2_w -4506260756720228258
      // 3e: lload 2
      // 3f: pop2
      // 40: pop2
      // 41: invokevirtual org/rusherhack/client/impl/events/game/C_C02A9B.Ä ()Lnet/minecraft/class_1657;
      // 44: ldc2_w -4510072055818994095
      // 47: lload 2
      // 48: pop2
      // 49: pop2
      // 4a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4d: ldc2_w -4512162869859689778
      // 50: lload 2
      // 51: pop2
      // 52: pop2
      // 53: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 56: ldc2_w -4511973094772540721
      // 59: lload 2
      // 5a: pop2
      // 5b: pop2
      // 5c: invokevirtual net/minecraft/class_1297.equals (Ljava/lang/Object;)Z
      // 5f: aload 4
      // 61: ifnonnull bb
      // 64: ifeq e1
      // 67: goto 77
      // 6a: ldc2_w -4504168176087397208
      // 6d: lload 2
      // 6e: pop2
      // 6f: pop2
      // 70: checkcast java/lang/Exception
      // 73: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 76: athrow
      // 77: aload 1
      // 78: aload 4
      // 7a: ifnonnull bf
      // 7d: goto 8d
      // 80: ldc2_w -4504168176087397208
      // 83: lload 2
      // 84: pop2
      // 85: pop2
      // 86: checkcast java/lang/Exception
      // 89: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 8c: athrow
      // 8d: ldc2_w -4505224874773783637
      // 90: lload 2
      // 91: pop2
      // 92: pop2
      // 93: getfield org/rusherhack/client/impl/Module_20654F.ώ Lorg/rusherhack/core/setting/BooleanSetting;
      // 96: ldc2_w -4505161342576772918
      // 99: lload 2
      // 9a: pop2
      // 9b: pop2
      // 9c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 9f: checkcast java/lang/Boolean
      // a2: ldc2_w -4519802836864365013
      // a5: lload 2
      // a6: pop2
      // a7: pop2
      // a8: invokevirtual java/lang/Boolean.booleanValue ()Z
      // ab: goto bb
      // ae: ldc2_w -4504168176087397208
      // b1: lload 2
      // b2: pop2
      // b3: pop2
      // b4: checkcast java/lang/Exception
      // b7: invokestatic org/rusherhack/client/impl/Module_20654F.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // ba: athrow
      // bb: ifeq e1
      // be: aload 1
      // bf: sipush 12633
      // c2: ldc2_w 6953192293748913214
      // c5: lload 2
      // c6: lxor
      // c7: pop2
      // c8: pop
      // c9: ldc_w "~kr$oeqa'thtwac$f$sksaj"
      // cc: ldc2_w -4517812554232240433
      // cf: lload 2
      // d0: pop2
      // d1: pop2
      // d2: checkcast java/lang/String
      // d5: ldc2_w -4511552702806262687
      // d8: lload 2
      // d9: pop2
      // da: pop2
      // db: checkcast java/lang/String
      // de: invokevirtual org/rusherhack/client/impl/Module_20654F.Ғ (Ljava/lang/String;)V
      // e1: return
   }

   static {
      b();
      long var11 = b ^ 124440276457887L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[65];
      int var18 = 0;
      String var17 = "q'1\bÄ)\u0098ß\u0084ãxe\u001bÚ\u0012\u0082Õm\u001ccóÙÇðï×\u0012\u000f¢§\u001a\u00ad\u0096>\u0013\u0080ß\u000b÷  æ2<\u0097èJ{©\u0088¥Ûw\u0000É4wÖ§ÄÞå¢(Hv4Ì®\u001a[Pn\u0010äÍ\u0084\u0006×\u0015\u008c\u008e\u0012Ûïi5js\\\u00184>_\u000e\u009d¾NB\fü\u00adX\u0014²@pÉ\u0013\u001aAÿú>\u009f@GPê\\\u0097o:K\\ÜóõMqa\n\u0080s;^lb¸= -.ó\u008a\u0015n¶\u0010 é_Öí\u009a0oÖ\u0015$\u0012Wo\u0099ìÜÜ0JlTÚI\u008e\tß4\u009flT0Jí 8\u0005\u0089\u001dÑ\u0088å\u0085\u009b=6m»¼Ë±¯Yëó\u0091¶W9¨r\u008dì\u000f\u0082u $öî¥\u00adØª\u0089¢\u0001\u0003=Ö0\u0097ô\u000e¡%\u0013\u0007üU\u007f :®\u0095<äù\u009fjBWF>8C=Ø:°\u0090ÎÓ\u009a\u0015.T<)4e\u009dÕ%2õý\u0019? `¦\u0098W#}{l{\u008d\u008cJ?è¢Ü\u0007ÔÞ\u0092È \r\u000b!^ó®obäé CA÷\to\u001fÂ\u0001\\ã~\u008ezÞ¼\u007fd[@Ó\u0093Ïm~m\u0081\tt|I\fw ÞÃ\u0012Ò6+´#Y\u0010\u0013\u0092gç\u001c\u007fñÚ·\u007f}ä¯é\u0002¹\u0080\u009fÿÅS\u008f\u00101Xt¡]\u0095ÚÅ\tþ\u009cÇ8\\\u0001\u001cP4ô.#ry\u009cï\u000bx)Üv\u009aL2F\u000f'w\tßcÜ0\u009f\u008c.8¾¬Ïï²Çm¥_)\u0017Ä+ÀÖ\u0005\u0097'Üj6ÀÊý¦\u0089â¹Éç¬o¥pª\u001aeÌ\u000b\u009b\u008aI-¡ñ°Ð\u009c\u001e\u0083¤H\u007fø\u0081A\u008f¸oT+¥©2\b> ÷Åfu!Q-\u0013*ö/\u0089\u0092I$ÎÖ²%\u0006¶Zu\u0019ä\u0016\u00853èD\u001b^·rhè>7\u0080ê\u009bVÝ[\u007fàþâØ\u009a\u001f,\u0013â\u0092\u008f3\u0018ò»Ö\bZ¯\u0005Û³W{\u0002öß@ÓI2%a[\u001béV ®#[ \u0013Å\u008513þö¡  Ë«\u0087]LäSv\u007f_oºäë\u0082\t{\u000f8\rS=ióØ\u001e\u0014ë\nfôÆ¡B®>n^ÉZÂ\u0091\u007f¬CyéèíaÓ+CÂ\u009cFïDØÀ©aVÏ6oÌZ\u0083I³\u0017\u0014\n[ [½\u001d¿ñ¢ª\u000b-äUì\u0080\u000e\u0081\u000bz~âL\u0087ÎñÎ)ãqÃïBõÿ@i\u007fX\tÌÑ#Ç4\u0092Aø¤~`vZ\u0083ñ5óµ\u0085ÆwtH\u000fÛ\u0084CR\u0093\b ´?\u009c|$\tÿkI\u007féÏÅµ|Å\u0018ÂËf¹Þc.pLS\f¸\u0010øÉ#\\&;ÿ29£1´7â\u0095Ñ\u0018\u0098\u0002ir+ÜÑM<\u0095£\u0001\u0007\u009e{ä3¨X¥ÿ\u000ee\u00100½l7_\u0003ê\u000f±\u0080K\rn,¸jÏ\u009c\u0091Í]\u000fM^\u0094\u0001\u0092µ5ï\u0092[Ð]&\np¾qá\u0081DÔß$\u008fÚ\u007f¦XµÊò\u008fÝ\u0003`Le\u0000;_@.3y]X\u0087ñb'([êççìßØò¿>Ç¨³ç\u0013¾ìã\u001eÓÓ=\u001c:£mgf%f¦ó5OX3Wè\u000fß¼\u009eè%ßÙ¿ÌÚSý\u0019m¸Ò\u000b¹[b\u0018ê²\u0007\u0011ñ0=Ï\u008c³d÷\u0081êB\u0018pª\u008a\u008b\u0015º¨Ñ¿ôî²Aõ\u0011Y\u008fväxTi\u0094\u0000ÙF\u0088ä\u001dÕ\u0080F_6\u0089Ù{¨PÙ{jm2Ô×\u0095\u008a¾7\bu\u007f\\T}i\u001b\u007f÷\u0004J[þÙÊb0Jm§\u0081n\u001c\u0016Ü@=\u001d&\u0082¬âÉ\u009b÷6\u0019ý\u0019£Ù¸|\u008azY0Ñà\u0013jo°êv¨9ª\u0019ND/\u007fs \u009fS¯@ò8W¨ïÇFxkzÄ¥`\u0085+þÉ®\u0018\u001a½0ÀÖ¡\fÖ³?\u0093d\u0085Üøl¢6RûpðÌ\u007f\u0091t\u000e\u009dËµXô\u0007î\u008dÞ\u009c2\u000fÁ,\u0019v.H <\u0012\u0086Ñ-\u001e\u0016Tè®ÈRÍ\u0094\n¥\u009dÛ¡\u009cåöI7\u0007P\u00151j\u00ad¡¥\u0010øS´F ñ\u0002³\u0093ÿàêµ,3ÿP<OWïc\u0098®ja\u001eû\u008f\u001dÈB\u009e \u000f\u008b\u0000[¾Nt\u0019°©^\u0007\b^\u0005ÜÐ\u0012Æä¬\u0088\u001cLN'\u009b\u0099¢æÚþª/G½¹s<¡èøU<Úf\u00ad´Ò\u0016,\u001e\u007ff)\u0006g²$²\u0094³U \u0095\u0011FWÒÑúÕ\"èÕgý+\"lFÑ.lõ\u0097t\u0088Ýñ\u0088ZV\u000b\u0095\u0080@¤ô\u0016q\u00adVÉM\u0089dðÐ>ÅøÚôu{ 4\u0084\u001eê¿\u000e®ìÜ·SSÑ°È\u001d2÷dÇ\u001c«\u00adG&\u0013RYu3Ò£\u0085Ôæ\u000f]U>\u009f\u001b\u000e÷ú8\u0010ìÂïøJÙ\u0001\u0011I Öð¾Ë\u0007\u001bÉó£õ 2: \u007fkK\u000bZ\u001e}e\u009f\u008bÂZ ¯á»o¸=Ää%¿On\u0086\u001en\u001dSD ½a\u0095Ðç\u0004\u007fÝsr`AÇ÷ñ÷xÄ¥ËÑÝ^\u000bl,å¸Ë@Ä²8\u001eGýDÝjd\u0085<í,\u0010¬Óñï\u0007b¦\u0090ÉâêS\u008aÀC*\u0087M\u0018>~\u0001Þ²ç\u0013¹·\u0013¡IÃÓ\u0001÷ÑµÐè¥\u0090\u0092é\t(I\\¾ï\u0018w\u0019ÃÏ\u0019Z\u0088\u0082ÁìJð¼\br±3\u0017d\u0080©\u0084âßÉB\u0018%\u0011®\u009eºâÖ÷\u0010ldð²Üy}\u0013\u0091\u0001ÜÍ¶8})\u0010.\u0092IÚ\u0080\u0002\u0081Ó\\hrÚ#\nQ\u001b C9#×\u0082N:\u0004\u0003³Bç\u0017ëÉÇ7E7G\u0093©¢?¹¬\u0016\u0097\r6!\u000b@àvÄI\u0085HNí\u0083+\"Øê`s¨Q¼¤\u0085a¿\u001dk²\u000fIå\u00004×\u008d\u0086â}:\u009e±ïM;=²,¾\\¢\u0003\u0004ÎÇ\u001f\u0011åð»/\u001c²\u0084q\u001dý5Hµ¯ãSð\u0001>\u0000\u000bî\u009d\u001b5LÍ¿<Å\t;EF©Ç\u0092æ\u0001DL®1ð\u0012ºUyè\u009cK\u009eD§²¨.dÂr×\u0002\u007fº\u0096,´\u001c\tY¤õöv_\u0011=o\u0005P³\u0015\u009e?8¸ªn¶Z1øÓT§\u0093xfp8Â1¥¨]ÐæD\u0091\u009euÆTøÆIý7\t(VªôwÕð?Ðv\u0015\u0094\u0093G}RÎ\u008f¨ØÈK \u001d¶\f\u0099\u0006\u0017Y\u008fÏ\u0095\u0006è ûc/Ãß\u0089®\u0015\u0018\u00869pÐg²\u001aÙÁ½\u0010\u0013Ú°\u008d[¬\u001a\u0012+d¯>Ië\u0087BXAì\u0091N)q«ÍSÔ\u0004\u0089v ð\u001d \u0099\u0091\u000fÊi\u0006dÄ½¬Õ\u001fÕ\u000b\u0006Ñ\u008f½¢%\u001aëtå¯\u0006<=#¤\u0082º\u001fl³LGv.\u0004ÙEÏ$Ë)c¯¹\b\u0011Wkgx\u000e¼\u0085ü\u0089À\u0012z6¨\u001dÈÔk\u000e\u008d\u0018Eé\u0004\u0083È\u0086Õfbó\u0019?Z\fsÏR¶¨¿@\u0085)Î\u0010mÑL\u0006¦º\u0016\u000b0!ÃR\u008f±\u008e\u0083\u0010B*\u0082\u0017\u0092Â/\u008a\u008csÂÇ\t\u0013_\u00800\u001d\u0006\u0011§\u0097©\u0006^NÝµ\u0010\u008bQ¼¤\b\u0015N\u000eêÄ[0\u001f\u0016)!íÇ\u0004\u0015ND»M\u0087nQ\u0095\u00881\u0015H¡\u0089PD8Ó¾ßt\u00193Æã\u0083lÿ«äq\n\u0004îï\u0000Ï°\u0086=\u0012g\u009aJºJºéÕ}ç\u008c\u009c'Ì\u0096£3ä{\u0084h[Öó©)Ç\u0019\u009cCîx\u0010\u0013¾Z\u008d¡)\u008e\r\u0005\"È\u00131¼M\u0086\u0010Ó3\u008c¥ø\u0092X6\u008a¿\u001f\u0012/C\b]8»ø\u0003\u009d\u0083ÖnnÈ`µì\u0000¯ ½\u008d<«yÕnJú\u0004\u001da\u0007ì¯µ'J\u0017ª5&\u008f\u001b\u008b\u009b\u008d\u007f\u0019CK9>>\u0083\u001d¡ÿ}\u0005.\u0010¹Ü¤%\u0011h\u0006ã§×À©¤Yg¿ rÿÆy\u0099\u00965×È\u0002FI\f\u001feë]fT\räm>\u0094¦Û&5è\u000e\u0003) G\u008b±F\u009eà\u0010\u009d¯\u0080\u0018\b#\u0093\u008bÊKCiÞò¶²¬¤¶\u0014ø¦·¥\u0002Px\u0082\u0014-\b'\u0019-\u001d/÷Æ¹\u0091 *ÌX´c½B·DIð\u009bámc\u001b\u008c)\u0085¢lEFÃÃ¾Ðk\u0087£õ\u0000»>©;>Áê}4\u0088nIm·Ö³>KN®lA¶¥\u0089\u0081cQþZvÃ° rmE3k\u00030Á¹º\u0006d9~â\u0091únÂý;©\u0081\u0095\u008c·Ï*»ÙqªXßVÝùæ\u0006§\u0001\u0010:\u0099\u0085\u0013$\"Úc\u0087;\r\u0003~\u0001\u00adcãYôj\u000f\u0090Há¾-Âe\\L[ÉQ\u0090\u008f@Æ£hÖS_D3\u000e\u0007}Ë\u001bò\u0086á\u001a÷\u0083û\nq\u0082Ù\u0087\\êá\u000bÇ\u001a\r\u0090¬.\u0086\u0087H\u008d;\u0097#©PN¢qÄ\u0082·Ng\u008aÃõ6E)éæ\u008bïµg¼èA4÷\u0001@\u0080¾\u000fDo*BÂ»:W\u0093ÞÞã\u0094iöé\u0082 ¨\u0099:\u0019q\u0085gÓ§½Ì°\u009fh§®*Jlæh\u0093{Q\u000ec\u001bx¡É\fì\u0018ß\u008c7H·\\+rÜÏXûö\u0083\u000bþ¼-i½Õ Ö\u009a\u0018\u0086Wþ\u00adýè>Æô]@àåëL\u008aàglJ\u0012*\u00021\u0018¥\u0085³\u009bJö|#ØÕJ\u0005\u0018&qQ¯\u0089\u0090;U\u0092»E ïÝK>\u00897(Ù\u009d\u0080(\u0085oòDnlÅ\u0086ø×ùN¹>KE\u009cì\u001bùÆ \u0001æi\u000f³yÈ)\r\u0080×XL¥ÕÐ'#£\u0084\n\u00adþ\u0014ß¥\u001eA#W/r";
      int var19 = "q'1\bÄ)\u0098ß\u0084ãxe\u001bÚ\u0012\u0082Õm\u001ccóÙÇðï×\u0012\u000f¢§\u001a\u00ad\u0096>\u0013\u0080ß\u000b÷  æ2<\u0097èJ{©\u0088¥Ûw\u0000É4wÖ§ÄÞå¢(Hv4Ì®\u001a[Pn\u0010äÍ\u0084\u0006×\u0015\u008c\u008e\u0012Ûïi5js\\\u00184>_\u000e\u009d¾NB\fü\u00adX\u0014²@pÉ\u0013\u001aAÿú>\u009f@GPê\\\u0097o:K\\ÜóõMqa\n\u0080s;^lb¸= -.ó\u008a\u0015n¶\u0010 é_Öí\u009a0oÖ\u0015$\u0012Wo\u0099ìÜÜ0JlTÚI\u008e\tß4\u009flT0Jí 8\u0005\u0089\u001dÑ\u0088å\u0085\u009b=6m»¼Ë±¯Yëó\u0091¶W9¨r\u008dì\u000f\u0082u $öî¥\u00adØª\u0089¢\u0001\u0003=Ö0\u0097ô\u000e¡%\u0013\u0007üU\u007f :®\u0095<äù\u009fjBWF>8C=Ø:°\u0090ÎÓ\u009a\u0015.T<)4e\u009dÕ%2õý\u0019? `¦\u0098W#}{l{\u008d\u008cJ?è¢Ü\u0007ÔÞ\u0092È \r\u000b!^ó®obäé CA÷\to\u001fÂ\u0001\\ã~\u008ezÞ¼\u007fd[@Ó\u0093Ïm~m\u0081\tt|I\fw ÞÃ\u0012Ò6+´#Y\u0010\u0013\u0092gç\u001c\u007fñÚ·\u007f}ä¯é\u0002¹\u0080\u009fÿÅS\u008f\u00101Xt¡]\u0095ÚÅ\tþ\u009cÇ8\\\u0001\u001cP4ô.#ry\u009cï\u000bx)Üv\u009aL2F\u000f'w\tßcÜ0\u009f\u008c.8¾¬Ïï²Çm¥_)\u0017Ä+ÀÖ\u0005\u0097'Üj6ÀÊý¦\u0089â¹Éç¬o¥pª\u001aeÌ\u000b\u009b\u008aI-¡ñ°Ð\u009c\u001e\u0083¤H\u007fø\u0081A\u008f¸oT+¥©2\b> ÷Åfu!Q-\u0013*ö/\u0089\u0092I$ÎÖ²%\u0006¶Zu\u0019ä\u0016\u00853èD\u001b^·rhè>7\u0080ê\u009bVÝ[\u007fàþâØ\u009a\u001f,\u0013â\u0092\u008f3\u0018ò»Ö\bZ¯\u0005Û³W{\u0002öß@ÓI2%a[\u001béV ®#[ \u0013Å\u008513þö¡  Ë«\u0087]LäSv\u007f_oºäë\u0082\t{\u000f8\rS=ióØ\u001e\u0014ë\nfôÆ¡B®>n^ÉZÂ\u0091\u007f¬CyéèíaÓ+CÂ\u009cFïDØÀ©aVÏ6oÌZ\u0083I³\u0017\u0014\n[ [½\u001d¿ñ¢ª\u000b-äUì\u0080\u000e\u0081\u000bz~âL\u0087ÎñÎ)ãqÃïBõÿ@i\u007fX\tÌÑ#Ç4\u0092Aø¤~`vZ\u0083ñ5óµ\u0085ÆwtH\u000fÛ\u0084CR\u0093\b ´?\u009c|$\tÿkI\u007féÏÅµ|Å\u0018ÂËf¹Þc.pLS\f¸\u0010øÉ#\\&;ÿ29£1´7â\u0095Ñ\u0018\u0098\u0002ir+ÜÑM<\u0095£\u0001\u0007\u009e{ä3¨X¥ÿ\u000ee\u00100½l7_\u0003ê\u000f±\u0080K\rn,¸jÏ\u009c\u0091Í]\u000fM^\u0094\u0001\u0092µ5ï\u0092[Ð]&\np¾qá\u0081DÔß$\u008fÚ\u007f¦XµÊò\u008fÝ\u0003`Le\u0000;_@.3y]X\u0087ñb'([êççìßØò¿>Ç¨³ç\u0013¾ìã\u001eÓÓ=\u001c:£mgf%f¦ó5OX3Wè\u000fß¼\u009eè%ßÙ¿ÌÚSý\u0019m¸Ò\u000b¹[b\u0018ê²\u0007\u0011ñ0=Ï\u008c³d÷\u0081êB\u0018pª\u008a\u008b\u0015º¨Ñ¿ôî²Aõ\u0011Y\u008fväxTi\u0094\u0000ÙF\u0088ä\u001dÕ\u0080F_6\u0089Ù{¨PÙ{jm2Ô×\u0095\u008a¾7\bu\u007f\\T}i\u001b\u007f÷\u0004J[þÙÊb0Jm§\u0081n\u001c\u0016Ü@=\u001d&\u0082¬âÉ\u009b÷6\u0019ý\u0019£Ù¸|\u008azY0Ñà\u0013jo°êv¨9ª\u0019ND/\u007fs \u009fS¯@ò8W¨ïÇFxkzÄ¥`\u0085+þÉ®\u0018\u001a½0ÀÖ¡\fÖ³?\u0093d\u0085Üøl¢6RûpðÌ\u007f\u0091t\u000e\u009dËµXô\u0007î\u008dÞ\u009c2\u000fÁ,\u0019v.H <\u0012\u0086Ñ-\u001e\u0016Tè®ÈRÍ\u0094\n¥\u009dÛ¡\u009cåöI7\u0007P\u00151j\u00ad¡¥\u0010øS´F ñ\u0002³\u0093ÿàêµ,3ÿP<OWïc\u0098®ja\u001eû\u008f\u001dÈB\u009e \u000f\u008b\u0000[¾Nt\u0019°©^\u0007\b^\u0005ÜÐ\u0012Æä¬\u0088\u001cLN'\u009b\u0099¢æÚþª/G½¹s<¡èøU<Úf\u00ad´Ò\u0016,\u001e\u007ff)\u0006g²$²\u0094³U \u0095\u0011FWÒÑúÕ\"èÕgý+\"lFÑ.lõ\u0097t\u0088Ýñ\u0088ZV\u000b\u0095\u0080@¤ô\u0016q\u00adVÉM\u0089dðÐ>ÅøÚôu{ 4\u0084\u001eê¿\u000e®ìÜ·SSÑ°È\u001d2÷dÇ\u001c«\u00adG&\u0013RYu3Ò£\u0085Ôæ\u000f]U>\u009f\u001b\u000e÷ú8\u0010ìÂïøJÙ\u0001\u0011I Öð¾Ë\u0007\u001bÉó£õ 2: \u007fkK\u000bZ\u001e}e\u009f\u008bÂZ ¯á»o¸=Ää%¿On\u0086\u001en\u001dSD ½a\u0095Ðç\u0004\u007fÝsr`AÇ÷ñ÷xÄ¥ËÑÝ^\u000bl,å¸Ë@Ä²8\u001eGýDÝjd\u0085<í,\u0010¬Óñï\u0007b¦\u0090ÉâêS\u008aÀC*\u0087M\u0018>~\u0001Þ²ç\u0013¹·\u0013¡IÃÓ\u0001÷ÑµÐè¥\u0090\u0092é\t(I\\¾ï\u0018w\u0019ÃÏ\u0019Z\u0088\u0082ÁìJð¼\br±3\u0017d\u0080©\u0084âßÉB\u0018%\u0011®\u009eºâÖ÷\u0010ldð²Üy}\u0013\u0091\u0001ÜÍ¶8})\u0010.\u0092IÚ\u0080\u0002\u0081Ó\\hrÚ#\nQ\u001b C9#×\u0082N:\u0004\u0003³Bç\u0017ëÉÇ7E7G\u0093©¢?¹¬\u0016\u0097\r6!\u000b@àvÄI\u0085HNí\u0083+\"Øê`s¨Q¼¤\u0085a¿\u001dk²\u000fIå\u00004×\u008d\u0086â}:\u009e±ïM;=²,¾\\¢\u0003\u0004ÎÇ\u001f\u0011åð»/\u001c²\u0084q\u001dý5Hµ¯ãSð\u0001>\u0000\u000bî\u009d\u001b5LÍ¿<Å\t;EF©Ç\u0092æ\u0001DL®1ð\u0012ºUyè\u009cK\u009eD§²¨.dÂr×\u0002\u007fº\u0096,´\u001c\tY¤õöv_\u0011=o\u0005P³\u0015\u009e?8¸ªn¶Z1øÓT§\u0093xfp8Â1¥¨]ÐæD\u0091\u009euÆTøÆIý7\t(VªôwÕð?Ðv\u0015\u0094\u0093G}RÎ\u008f¨ØÈK \u001d¶\f\u0099\u0006\u0017Y\u008fÏ\u0095\u0006è ûc/Ãß\u0089®\u0015\u0018\u00869pÐg²\u001aÙÁ½\u0010\u0013Ú°\u008d[¬\u001a\u0012+d¯>Ië\u0087BXAì\u0091N)q«ÍSÔ\u0004\u0089v ð\u001d \u0099\u0091\u000fÊi\u0006dÄ½¬Õ\u001fÕ\u000b\u0006Ñ\u008f½¢%\u001aëtå¯\u0006<=#¤\u0082º\u001fl³LGv.\u0004ÙEÏ$Ë)c¯¹\b\u0011Wkgx\u000e¼\u0085ü\u0089À\u0012z6¨\u001dÈÔk\u000e\u008d\u0018Eé\u0004\u0083È\u0086Õfbó\u0019?Z\fsÏR¶¨¿@\u0085)Î\u0010mÑL\u0006¦º\u0016\u000b0!ÃR\u008f±\u008e\u0083\u0010B*\u0082\u0017\u0092Â/\u008a\u008csÂÇ\t\u0013_\u00800\u001d\u0006\u0011§\u0097©\u0006^NÝµ\u0010\u008bQ¼¤\b\u0015N\u000eêÄ[0\u001f\u0016)!íÇ\u0004\u0015ND»M\u0087nQ\u0095\u00881\u0015H¡\u0089PD8Ó¾ßt\u00193Æã\u0083lÿ«äq\n\u0004îï\u0000Ï°\u0086=\u0012g\u009aJºJºéÕ}ç\u008c\u009c'Ì\u0096£3ä{\u0084h[Öó©)Ç\u0019\u009cCîx\u0010\u0013¾Z\u008d¡)\u008e\r\u0005\"È\u00131¼M\u0086\u0010Ó3\u008c¥ø\u0092X6\u008a¿\u001f\u0012/C\b]8»ø\u0003\u009d\u0083ÖnnÈ`µì\u0000¯ ½\u008d<«yÕnJú\u0004\u001da\u0007ì¯µ'J\u0017ª5&\u008f\u001b\u008b\u009b\u008d\u007f\u0019CK9>>\u0083\u001d¡ÿ}\u0005.\u0010¹Ü¤%\u0011h\u0006ã§×À©¤Yg¿ rÿÆy\u0099\u00965×È\u0002FI\f\u001feë]fT\räm>\u0094¦Û&5è\u000e\u0003) G\u008b±F\u009eà\u0010\u009d¯\u0080\u0018\b#\u0093\u008bÊKCiÞò¶²¬¤¶\u0014ø¦·¥\u0002Px\u0082\u0014-\b'\u0019-\u001d/÷Æ¹\u0091 *ÌX´c½B·DIð\u009bámc\u001b\u008c)\u0085¢lEFÃÃ¾Ðk\u0087£õ\u0000»>©;>Áê}4\u0088nIm·Ö³>KN®lA¶¥\u0089\u0081cQþZvÃ° rmE3k\u00030Á¹º\u0006d9~â\u0091únÂý;©\u0081\u0095\u008c·Ï*»ÙqªXßVÝùæ\u0006§\u0001\u0010:\u0099\u0085\u0013$\"Úc\u0087;\r\u0003~\u0001\u00adcãYôj\u000f\u0090Há¾-Âe\\L[ÉQ\u0090\u008f@Æ£hÖS_D3\u000e\u0007}Ë\u001bò\u0086á\u001a÷\u0083û\nq\u0082Ù\u0087\\êá\u000bÇ\u001a\r\u0090¬.\u0086\u0087H\u008d;\u0097#©PN¢qÄ\u0082·Ng\u008aÃõ6E)éæ\u008bïµg¼èA4÷\u0001@\u0080¾\u000fDo*BÂ»:W\u0093ÞÞã\u0094iöé\u0082 ¨\u0099:\u0019q\u0085gÓ§½Ì°\u009fh§®*Jlæh\u0093{Q\u000ec\u001bx¡É\fì\u0018ß\u008c7H·\\+rÜÏXûö\u0083\u000bþ¼-i½Õ Ö\u009a\u0018\u0086Wþ\u00adýè>Æô]@àåëL\u008aàglJ\u0012*\u00021\u0018¥\u0085³\u009bJö|#ØÕJ\u0005\u0018&qQ¯\u0089\u0090;U\u0092»E ïÝK>\u00897(Ù\u009d\u0080(\u0085oòDnlÅ\u0086ø×ùN¹>KE\u009cì\u001bùÆ \u0001æi\u000f³yÈ)\r\u0080×XL¥ÕÐ'#£\u0084\n\u00adþ\u0014ß¥\u001eA#W/r"
         .length();
      char var16 = '(';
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
                     c = var20;
                     f = new String[65];
                     k = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[15];
                     int var3 = 0;
                     String var4 = "F±~F\"]ÂâE\u0003òSn\u000fÌ(ë 0Æ0;ëß$\u0090Îãà¦ªóT&\u009c\u001d\u00804þ¦àÁ]À2F\u008e\u001aW!¥(ã\u008eõrï\u00ad²ÿãuñ1@ýÍ\u0083ïI:ð\bv#Õh\u007f\u008e \u009f\u0000\b\u0003\u008f\u009dz¢,\u0092\u008f+@Ã6N+nì<¿$à|";
                     int var5 = "F±~F\"]ÂâE\u0003òSn\u000fÌ(ë 0Æ0;ëß$\u0090Îãà¦ªóT&\u009c\u001d\u00804þ¦àÁ]À2F\u008e\u001aW!¥(ã\u008eõrï\u00ad²ÿãuñ1@ýÍ\u0083ïI:ð\bv#Õh\u007f\u008e \u009f\u0000\b\u0003\u008f\u009dz¢,\u0092\u008f+@Ã6N+nì<¿$à|"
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
                                    i = var6;
                                    j = new Integer[15];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "\u0014¡y%Ï¦\u0090\u009b¸\u0015]ö\u0010ïâí";
                                 var5 = "\u0014¡y%Ï¦\u0090\u009b¸\u0015]ö\u0010ïâí".length();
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

                  var17 = "\u0004\"®qt.\u0085£û;\u007f\u008afkç0 lgè!?ï8&\u008a#\u001f5\u0001V0\u00841¼Ú\u0004/ãm\u0090ö\u0085\u008bÏ´ÞT/";
                  var19 = "\u0004\"®qt.\u0085£û;\u007f\u008afkç0 lgè!?ï8&\u008a#\u001f5\u0001V0\u00841¼Ú\u0004/ãm\u0090ö\u0085\u008bÏ´ÞT/".length();
                  var16 = 16;
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
            var10001 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17441;
      if (f[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])g.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_20654F", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes("ISO-8859-1");
         f[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return f[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_20654F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 836;
      if (j[var3] == null) {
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
         long var5 = i[var3];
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
         Object[] var9 = (Object[])k.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               k.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_20654F", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         j[var3] = var15;
      }

      return j[var3];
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_20654F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (m[var4] != null) {
         return var4;
      } else {
         Object var5 = l[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 25;
               case 1 -> 19;
               case 2 -> 22;
               case 3 -> 48;
               case 4 -> 12;
               case 5 -> 44;
               case 6 -> 62;
               case 7 -> 8;
               case 8 -> 63;
               case 9 -> 57;
               case 10 -> 59;
               case 11 -> 5;
               case 12 -> 49;
               case 13 -> 61;
               case 14 -> 24;
               case 15 -> 33;
               case 16 -> 42;
               case 17 -> 15;
               case 18 -> 16;
               case 19 -> 40;
               case 20 -> 47;
               case 21 -> 32;
               case 22 -> 4;
               case 23 -> 1;
               case 24 -> 34;
               case 25 -> 6;
               case 26 -> 30;
               case 27 -> 27;
               case 28 -> 3;
               case 29 -> 23;
               case 30 -> 46;
               case 31 -> 2;
               case 32 -> 58;
               case 33 -> 10;
               case 34 -> 37;
               case 35 -> 53;
               case 36 -> 26;
               case 37 -> 38;
               case 38 -> 60;
               case 39 -> 54;
               case 40 -> 17;
               case 41 -> 55;
               case 42 -> 9;
               case 43 -> 45;
               case 44 -> 52;
               case 45 -> 13;
               case 46 -> 18;
               case 47 -> 28;
               case 48 -> 41;
               case 49 -> 43;
               case 50 -> 20;
               case 51 -> 36;
               case 52 -> 0;
               case 53 -> 35;
               case 54 -> 39;
               case 55 -> 29;
               case 56 -> 21;
               case 57 -> 14;
               case 58 -> 31;
               case 59 -> 51;
               case 60 -> 56;
               case 61 -> 50;
               case 62 -> 7;
               default -> 11;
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

            m[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      l[0] = "W =\u0006e!K:?Z\u007f5[9tK{=]<.\u0006~9H>tɑ";
      l[1] = "L\nl#-aG\u0005}lFuE\u000ej6jbH";
      l[2] = "OJ(\u0013%\u0007SP*O?\u0013CSa^;\u001bEV;\u00136\u0002I\u0016*K2\u001cTKaS2\u0006WW=Vy7V]!I\u0007\u0013CS*I";
      l[3] = "\u001dK\u00151\u0015\u0015\u001dK\u0002m\u0019\u001a\u0007\u0000\u0002s\u0019\u000f\u0000qS*AJ";
      l[4] = boolean.class;
      m[4] = "java/lang/Boolean";
      l[5] = "4K\u001dc\u001d-4K\n?\u0011\".\u0000\n!\u00117)q[zD}";
      l[6] = float.class;
      m[6] = "java/lang/Float";
      l[7] = "DN0F-=XT2\u001a7)HWy\u000b3!NR#F6%[Pyǅ";
      l[8] = ">D";
      l[9] = void.class;
      m[9] = "java/lang/Void";
      l[10] = "0>\u0002\r\u0005\u001a,$\u0000Q\u001f\u000e<'K@\u0018\u001d:b\u0016F\u0003\u001b6\"\u0002\r9\u001a2.\u0000Q$\n+8\fM\u0010";
      l[11] = "%\u0011[5\u001e79\u000bYi\u0004#)\b\u0012x\u00030/MO~\u00186#\r[5.-%\u000fYz\u0002\u0011/\u0017Hr\u0002%";
      l[12] = "\nR{\u00128\"\u0016HyN\"6\u0006K2_%%\u0000\u000eoY>#\fN{\u0012\u00192\u0011TuR-";
      l[13] = ",$S\t_e\u0005\u001dO\u0013]9\u001f\t_\u0010\u0016(\u0018\u001aYUK.\u0003\u001cU\u0015_e$\rH\u000fQ%\u0010S";
      l[14] = "\u001e\u0016.\bS[\u0015\u0019?G4Y\u0000\u0012?\f\u000f";
      l[15] = int.class;
      m[15] = "java/lang/Integer";
      l[16] = "x\u00023E\n)d\u00181\u0019\u0010=t\u001bz\b\u00145r\u001e E\u0019,~^2\u000e\u0019(b\u00021E\u00153s\u00058\u000eV\u0011x\u0014!\u0007\u001d\u001fv\u00041\f\u0017.n";
      l[17] = "\u0004s45{P\u0018i6iaD\bj}xeL\u000eo'5`H\u001bm}Ȝ";
      l[18] = "XFt\u001eo-D\\vBu9T_=Sq1RZg\u001e|(^\u001aAEn0RF[Q~3vdZ";
      l[19] = "\t&\u0002\u0019=I\u0015<\u0000E']\u0005?KT N\u0003z\u0000A*R\u0012z,r9Y\b 'B<";
      l[20] = "\u0018w|~\u0010M\u0013xm1mU\u0000\u007fdx";
      l[21] = "#n";
      l[22] = double.class;
      m[22] = "java/lang/Double";
      l[23] = "(\u0010\u0001_ud#\u001f\u0010\u0010\u0019g-\u001d\u0012_5";
      l[24] = "\t\u001a*\u0003*+\u0015\u0000(_0?\u0005\u0003cN7,\u0003F8Y12\u0015F\u001bH*-\u000f\u0007#";
      l[25] = "z\u001aq~<`f\u0000s\"&tv\u000383\"|p\u0006b~/e|Fd5 qp\u001a8\u0014<tb%y4+";
      l[26] = "\u0016ZS:3N\u001dUBuR@\u0016^F/";
      l[27] = "\u001d]_v?\b\u0001G]*%\u001c\u0011D\u0016;!\u0014\u0017ALv,\r\u001b\u0001^=,\t\u0007]]v \u0012\u0016ZT=c0\u001dKM4(";
      l[28] = "\u0006k\u001a#E#/R\u00069G\u007f5F\u0016:\fn2U\u0010\u007fQh)S\u001c?E#\u000eB\u0001%Kc:\u001c";
      l[29] = "#\r<\"\fz(\u0002-mdz&\r>";
      l[30] = "({S\u0015\u001c^4aQI\u0006J$b\u001aX\u0002B\"g@\u0015\u0007F7e\u001aĎ";
      l[31] = "\"2\u0001\u000eAz\"2\u0016RMu8y\u0016LM`?\bB\u0014\u001a";
      l[32] = "yTZ# FyTM\u007f,Ic\u001fMa,\\dn\u001c>~\u0017";
      l[33] = "1t#\u001aw\u007f-n!Fmk=mjWic;h0\u001adz7(\"Qd~+t!\u001ahe:s(Q+^1a#X`k<j!yjn+j!";
      l[34] = "L6j\u001e,+L6}B $V}}\\ 1Q\f-\u0001q";
      l[35] = "b\u000e\u000f\u001d:'b\u000e\u0018A6(xE\u0018_6=\u007f4M\u0000o";
      l[36] = "2,$F\n+2,3\u001a\u0006$(g3\u0004\u00061/\u0016b]Qs";
      l[37] = " 6\u001e)Pb<,\u001cuJv,/WdMe*j\u0015hEp&*\u001e)k[ #\u001ebP";
      l[38] = "\u0016<OD0W\u0019%M\u000bMJ\u0011-U@ZB\b8\u007fJlN\u001d)";
      l[39] = "\u000fC]n\u0012}\u0011KG!xi\u0011G";
      l[40] = "M9VkX^M9A7TQWrA)TDP\u0003\u0017w\u0000\u0007";
      l[41] = "\"q%\r,\u001a>k'Q6\u000e.hl@1\u001d(-,L*\u0006+j!B*\u0006\"mlm1\u001b$e+@?\u001b$l,w'\u001f(";
      l[42] = "\u001a$_)\u0010!\u001a$Hu\u001c.\u0000oHk\u001c;\u0007\u001e\u001f4J";
      l[43] = "V\u0013Pi\u0002oJ\tR5\u0018{Z\n\u0019$\u001fh\\O[(\u0017}P\u000fPi9VV\u0006";
      l[44] = "'\u0010W&){'\u0010@z%t=[@d%a:*\u0015;p";
      l[45] = "*RD/6\u0013*RSs:\u001c0\u0019Sm:\t7h\u00024hO";
      l[46] = "Bc\u001b\b4%7C\u0010\u0007%jVM\u001b\f!0\"";
      l[47] = "3\\\u0015^;\u0005/F\u0017\u0002!\u0011?E\\\u0013%\u00199@\u0006^(\u00005\u00005\u001c&\u0012=B\u0001";
      l[48] = "\u001c^\u0012B}U\u001c^\u0005\u001eqZ\u0006\u0015\u0005\u0000qO\u0001dWT \u000e";
      l[49] = "\\)d<+k\\)s`'dFbs~'qA\u0013!%\u007f0";
      l[50] = "e>YIQqy$[\u0015Kei'\u0010\u0004Omo\"JIBtcbK\u0013Jhybw\u0013Fi_8W\u000bP";
      l[51] = "&\u001cnU{o&\u001cy\tw`<Wy\u0017wu;&+L/?";
      l[52] = "\u0016\u0013s\u0017&\u0000\n\tqK<\u0014\u001a\n:Z8\u001c\u001c\u000f`\u00175\u0005\u0010Or\\5\u0001\f\u0013q\u00177\u001a\u0014\fuW0[4\u000epL8\u0010:\u000eyT5\u001b\u001d";
      l[53] = "\nkNo\"\u0007\nkY3.\b\u0010 Y-.\u001d\u0017Q\bww^";
      l[54] = "[ZY,\u000f|[ZNp\u0003sA\u0011Nn\u0003fF`\u001f0V#";
      l[55] = "\u0011U\n\u0005>k\u0011U\u001dY2d\u000b\u001e\u001dG2q\foL\u0019g:";
      l[56] = "B`7FkaKn4\u000f(oT{2\u0004ol\u000fH;\u0005c^S`<\u0001jk";
      l[57] = "\ro%\fa\u0017\ro2Pm\u0018\u0017$2Nm\r\u0010Ub\u0010<";
      l[58] = char.class;
      m[58] = "java/lang/Character";
      l[59] = "\u001eI}?p,\u0002S\u007fcj8\u0012P4rn0\u0014Un?c)\u0018\u0015oek5\u0002\u0015S\u007ft<\u001fOuc{\f\u0005Rvb";
      l[60] = "\u000b2JKo:\u0017(H\u0017u.\u0007+\u0003\u0006q&\u0001.YK_";
      l[61] = "\\&\u001eWa<\\&\t\u000bm3Fm\t\u0015m&A\u001cXM?";
      l[62] = "\n\u001a'\u0005iC\u0014\u0012=J\u000b_\u0013\u000f";
      l[63] = "!4\u00073\u0017\u001d?<\u001d|p\u001c.'\u0010&V\u001a";
      l[64] = "\u0012\u001b\u0010lT{\u0012\u001b\u00070Xt\bP\u0007.Xa\u000f!Uq\t&";
      l[65] = "B\u0000G&M\u0019B\u0000PzA\u0016XKPdA\u0003_:\u0002:\u0019G";
      l[66] = "oD\u0002OlyqL\u0018\u0000$ykF\u0000G-b+u\u0006K&efD\u0000K";
      l[67] = ",.qM[\u001804s\u0011A\f 78\u0000E\u0004&2bMH\u001d*rc\u0017@\u00010rA\f[\u0001'\tb\nE\u001e";
      l[68] = "r_GH\u001b$nEE\u0014\u00010~F\u000e\u0005\u00058xCTH\u0557";
      l[69] = "\u0005>\"\u001fW@\u0005>5C[O\u001fu5][Z\u0018\u0004g\u0004\u000b\u0018";
      l[70] = "D&\u001b\u0003\r=D&\f_\u00012^m\fA\u0001'Y\u001c^\u001ePm";
      l[71] = "\u0000Uec.t\u0000Ur?\"{\u001a\u001er!\"n\u001do {v*";
      l[72] = "\u001fhiz\u007fS\u0003rk&eG\u0013q 7aO\u0015tzzlV\u00194{ dJ\u00034K:yO\u0004c[ dJ\u0003";
      l[73] = "\u0017~\u0007[5s\u0017~\u0010\u00079|\r5\u0010\u00199i\nDAF`(";
      l[74] = "2mx}Ir2mo!E}(&o?Eh/W:`\u0012";
      l[75] = "u\u0011)p\u0019\ru\u0011>,\u0015\u0002oZ>2\u0015\u0017h+lgGP";
      l[76] = "++#>\u0007\u0010$2!qm\u0001\"#8>E\".88>]";
      l[77] = "<bnZ?\u0002 xl\u0006%\u00160{'\u0017!\u001e6~}Z$\u001a#|'\u0011;\u0012=dzZ*\u0016>u'Ŋ";
      l[78] = "\u0002R^G^\u0003\\MB\u001a ŊaCU\u000f\u0011\u0003\u001f\u001dJ\u0013L";
      l[79] = "\u000f`\u001e\b2#\u001cy\b7Ѿ^P/_G`9\nu\r\n";
      l[80] = "\u0006G'S\b|\u0007\u001diPewZ@\u0002\u0015\u000fE[P%\t\u0003qM,;\f\u0015a\u000bC:\u0014\u0003r6\u0012<\u0002T%L\u001d(\b\u0015\u001e";
      l[81] = "`\u0005\u0019X\u0013t;\u0015\u001bHz\u0002M\"4o&I`\u0005\u0019X\u0013t;\u0015\u001bH";
      l[82] = "(nTD\u0005_;wB{˓\"w!\u0015\u000bWE-{GF";
      l[83] = "\b0.[43UupM_1\u00010!Q3\u0003Sw{\u000b_n\u0011p#X?0\tq<6";
      l[84] = "\u001cd'dgvA+qb-\u000bJ4`]if@\u0012{asw%(!{-u\u001ehs|y\u000b\u001f$ ~{kA<!a\u00151Xe~ruo@da\u001c|n\u00183dgql\u0014\"\u001c";
      l[85] = "=`ui,_\"op;IH1lSd&H1j\u0017z \u0016!t'mw\u001ee\u0010";
      l[86] = "[ct\u0017'/Hzb(ˌR\u0004,5Xu5^vg\u0015";
      l[87] = "uS\u001b{Gu>\u0000[%\u001dO\"\u000b\f!N\u0018uRZ|\u001cOuP\u0003;\u0018qp\u0018\u001a:R";
      l[88] = "\t\u0018jU\u00056\u001a\u0001|j՜K\n\u0014*\u0007\nq^\u0000\u007f\u000b";
      l[89] = "bx\u0014weRv(\u0012o\u000f\u0006jt\bkf\nSz\b{bl7nPda\fivQ{\u000f";
      l[90] = "\n]:\u0000o\u0004\u0015\u0018&\u0007\u0003s<k\u001e$\u0003D\rX(\u00078[HD/";
      l[91] = "\u001arvKUu_fr\u000b$ƃ&ndW[y\u0017ln\u000bM\u0019";
      l[92] = ",U><l9?L(\u0003ӒDs\u001a\u007fs>#)@->";
      l[93] = "U\u000eQN\u0006\u0014F\u0017GqӾi\nA\u0010\u0001T\u000eP\u001bBL";
      l[94] = "v8\u00052c+wbK1\u000eՈFi\u00065l'&7\u001e4sI";
      l[95] = "gC\u0006-E`;\u0004\u000308bm\u0001\u00044TP9@Zi8za\u0005\u001d4Fl?M\u001eS";
      l[96] = "[\u000eP\u001c\"\u001f\u0006K\u000e\nI\u001dR\u000e_\u0016%/\u0001K\u0006AIA\u000f\u0011X\u001f7@B\b^OI\nB\bN\u0011*\u0016A\u001f_q";
      l[97] = "9JH\tzS*S^6Å.oX\u000b\u0006{JjCSGr";
      l[98] = "e\u0005{W@lv\u001cmhм\u00115\u001djTLrw\u00123P";
      l[99] = "PIvK%GGEn\u000eL\u001eJ[k1 \u0001\u0014Xo\u000bt\u0015AT\f\u000f)\u0015\u001d\u000ev\u0000=\u001f\\5";
      l[100] = "N}2\u000f\u0006G\u00138l\u0019mEG}=\u0005\u0001w\u0010:fXT Dfm\u001d\u0017EN0&\u000em";
      l[101] = "w<Q\f|ed%G3Ɯ\u0018r<[\t/cgr\u0012K";
      l[102] = "\fi\u007f\u0000`%\u001fpi?ȰXS&>O2?\t|l\u0002";
      l[103] = "mq\u00154^f04K\"5ddq\u001a>YV75Ac5=jrF`Yo9l\u0018Y";
      l[104] = "\u0003[\u001f^@\"\u0003\u0006ZP-?\u000bC@\\A\r_\u0007\u001a\u0005\u0016Z\u000fZ\u001dQU!\u0002X\u0011@-";
      l[105] = "\u001b~\u0000;[I\u000f.\u0006#1\t\u001dq\u0005'v\u0019t/\u0005vS\u0019\u0014q\u001dwLw\u001b~\u0000;[I\u000f.\u0006#1";
      l[106] = "\u000e9;8\\t\u001d -\u0007ҭ\tQvzw\u000en\u000b,(:";
      l[107] = "\u007f7!\u0001K\r+#t\r(Iz-d\u0001oY\u0013p%\u0001YMl0x\u0017VJ\u0013%gTET)qs\u0001I7";
      l[108] = "\u0013\u0003~\u001f_[\u0000\u001ah ǋ&C\u001bo\u001cSE\u0001\u00146\u0018";
      l[109] = "Edeo*@Anl/,0\u00198ys6\\+h5+l0F(9q?P\u001808nQ";
      l[110] = "\t>\\)O\u0018\u001a'J\u0016ЖeVq\u001df\u001d\u0002\f+O+";
      l[111] = "\u001f#|Ye\u0018\u0003.7\u0012]\u0004\u001e\"*\u00060xG(/Sf\u0002H<%\u0012]";
      l[112] = "B\u0017\u0001\u0019\u0001\u0015O\u001f\u0012]n\u0003]Z&\u001a\u0014\u0005ZG\u000e\u0006\u0012\u001d0T\u0017\u001d\u001f\fSH\u0014\n\u000el\fE\u0015[W\u0000^\u0016\u000b\u0005n";
      l[113] = "A\u0013\u00006oD\u0003^\u001ch\u0005XRP\u001c`ij\u0006\u0014C;:=G\u0011\u0002giVDH@j\u0005\u0003ZFM<\u007f\fNL\f\u0007";
      l[114] = "iTVX, =@\u0003TOtbP\u000b\\3\u001aiTVX, =@\u0003TOe?\u001b\u0014R3#uQ\u00135#d=G\r\u000fwphKn";
      l[115] = "7n\u0003ft\u001c$w\u0015YҶabaG;v\u0001<yF$\u0018";
      l[116] = "\u0001=,\u0010D\u001f\u0012$:/͑b\u0000(dPR\u0007\n~/C";
      l[117] = "s@D\u0016A\u0017v[\u001cWHs$G\u0005CE\u000fJN\u0018\u0016S\t/DN]@s&^GKOIrJ\u0012G,";
      l[118] = "uo\u001d<*\u0004h2\u0013h\u001bG\u0015o\u0007`v\b/;\u00135zky}A5xQ-i\u00149\u001b";
      l[119] = "u\u007fW*r9(:\t<\u0019;|\u007fX u\t+8\u0003~&^\u007fd\b8c;u2C+\u0019";
      l[120] = "6\u0016u\u001ee3kY#\u0018/NaJ(\nV2bNN_&0h\u0015?\u0018p%b\u001aN\\jrmE.\u0002rsr+t\u001b+,aK*\u0003*3\u000fB+[}6tO)WlN";
      l[121] = "c\f\u0018s78?K\u001dnJ:iN\u001aj&\b=\u000fF=Jf?O\u0010j&g5\u000f\u00101J";
      l[122] = "m2Cy\u001bK9&\u0016ux\u000fh(\u0006y?\u001f\u0001-G.\u0011\u0011~&K,Gqm2Cy\u001bK9&\u0016ux";
      l[123] = "B\u001c\u00055y\u0018Q\u0005\u0013\n|eC\tMuo\u0000I_\u0006f";
      l[124] = "!dE\r\u001d22}S2ЕO~+\u0004BO($qV\u000f";
      l[125] = "(}l\u0019\u001f\u0016/pg\u0019\f|~yj>\u0017\u0000phw\u001e\n|(+x\u000f\u001cL|uk\b\u0013|";
      l[126] = "\u000b0^ba<\u001e~\u0017 ^ľar\u0011a.y\u0006(K3cG";
      l[127] = "r\u0019'n\u0018$mB(nc0x\u00018g\u000f\u0002%@b=c-(\u00038l\b.qA5\u0000]0\u007fLczR$u\rX";
      l[128] = "v\u001bskV`+_s}S\u0001)Iyn8`s\u001e`rGk\u007f\u001c6\u0012";
      l[129] = "m\bA\"s%xF\b`L0\u0007C\u0002x0%wG\bqp#\u0007@N$.0g\u001eV%1^";
      l[130] = "}?f'\u001b\n?)94'\u0019c:32[w~x$jE\t}2-;'\u001bzx;8\u001dOn-7[";
      l[131] = "jJ\u001db\u0000\u0018j\u0017Xlm\u0005bRB`\u000176\u0016\u001a7Q`jJ\u001db\u0000\u0018j\u0017Xlm";
      l[132] = "$rz+99'+8&U713d,9\u0005`t8tmR01<&6hd%i*U)`0o:*4-7oK";
      l[133] = "Y\u0010Pj&\u0004J\tFUԣy\t\bAi*\u001aK\u0007\u0018m";
      l[134] = "|Y1\u001e3.cV4LV,pF2\u000f*;gr>\b*7{F(t42mVn\u001b5*{ESJ3<,\u0012)E'6m)";
      l[135] = "\u0006\u0011a\u0014K\u001f\u0015\bw+òb\u0010\u001c)W\u001b\u001fR\nvD";
      l[136] = "(L\u0011_i\u0001;U\u0007`Ŧ|w\u0003P\u0010;\u001b-Y\u0002]";
      l[137] = "\u0016\u0001\b\u0004gX\u0012\u0004\\\ryaJUI\u0001y\rx\u0002\nQ#[/\u0001\u000f\u0003`[\u0011\u0004G\u001aa\u0011/\u0002H]|\u000fO\\P\\ca";
      l[138] = "p\u001a)Du--^)RpL)L({v<5%i@'.'E7X&1I";
      l[139] = "mH)<8a0\rw*ScdH&6?Q7\fxnS:jKzh?h9U$Q";
      l[140] = "\u00140\u000bROj\u0013=\u0000R\\\u0000L\"-X\\fA4\u000bYGo-c\f\u0004CnM=\u0014\u0005\\\u0000";
      l[141] = "\u0014#\u0011\u000e\u0001\u0003\u0007:\u00071ʇ~KlPAS\u0019\u00116\u0002\f";
      l[142] = "Xr'\nx0G)(\n\u0003$Rj8\u0003o\u0016\u000f-b\\\u0003$[)=\t{$\u0006l3d:x\u0002s!]>}Vz?d";
      l[143] = "Y\u0001@WXAS\u0012\u0019\r7OS\u001c[\u0007p_:DE\u0015\u000b\bV\u0016\u0016\u000bU1Y\u0001@WXAS\u0012\u0019\r7";
      l[144] = "\u00197lz(aI\"te/\u0006E6ux*jwf5's\u0006Xfwx!m[?5uM";
      l[145] = "I6U,\\\u0011Z/C\u0013լl\u0016y\u0014c\u000e\u000bL#F.";
      l[146] = "\u0016<\u0003t\u0003\u0003\u0000bKwd\u0018\u0006!\u001bj\b*W`D7U}\u0007#C`\u0007GS7\u0016ldC\u000e7J6\u001eL\u001a=\u000b\r";
      l[147] = "hr.;u\t<y,xqe>ro\u0003 \u0000<Qt?\u0004\u0003-~o4I\\`\u007fo>9Xjv/8I\t/'~&s];rrE";
      l[148] = "CV6\u0011]\u001f\u0011U8\u001b\u0013v\u001fU5\u0003E\u001a-\u0002xY\u001avCWs\fZ\u0019\u0011\u0000v\u0011Yv";
      l[149] = "%v}k\u0016\f6okTϾqz9<$D\u0016 cni";
      l[150] = "/\u000f\u0013+\u000fG9Q[(h\\?\u0012\u000b5\u0004nn^QcV9,Q\u0017c\u0002@n\u001c\u000b=h";
      l[151] = "(&-C\u001c\b|2xO\u007f_=%|J\u00042%d/G\u001fM.h-\u0011\u007f\b9dw@\u001fV!eh.";
      l[152] = "XG0_nGK^&`o:\b_!\\bYJPxX";
      l[153] = "\u001d\u0013$BSB\u0002H+B(]\u001b\u001a?@\u007f\rCOa\u0015(KG\t;@CH\u001eK6";
      l[154] = "Y\u001cY\u0015HL\u0007\u0001\u001e\u0013T|¬|\u001c\u001cU\u001e\u0005\u001bL\tM\u0001\u0002|";
      l[155] = "T|\u0007\u00119*Ge\u0011.½W\u000b3F^k0Qi\u0014\u0013";
      l[156] = "X+q\u0011q\bMe8SNգ2i>\u0012>MU3d@ss";
      l[157] = "K\f1\\\ntX\u0015'cѱ\t\u001b\u0014 _\u0006jY\u001by[";
      l[158] = "cG\u00031\u0017\tp^\u0015\u000eďtcG\u00031\u0017\tp^\u0015";
      l[159] = "T]5&&kSP>&5\u0001\u0002Y3\u00170a\u0000N\"Lql\u0013N-&31R\b2Ltb\u0012\bv &1\fVOuy\u007f\n\n>2/j\u0000\u0005Ouwo\u0011Y\u007f!)|\u0016VO";
      l[160] = "\u000bAov\u0012o\u0018XyIҌ\u0012T\u000e.9@u\u000eT|t";
      l[161] = "\u007f\u0011\u0001tX{j_H6gϤ\u0015Y\u000er\u0005nu\u0007\u0016s\u001a\u0000/\u001eO,\t`q\u0006N3gjg\u0011Iq\u001c\u007f)X\u000bN";
      l[162] = "1\u0007?\u0002lb1Zz\f\u0001\u007f9\u001f`\u0000mMm[:Y=\u001a=\u0006=\rya0\u00041\u001c\u0001";
      l[163] = "mKnI!0~RxvƪM=S\u007fJ-.\u007f\\&N";
      l[164] = "6[H~e+k\u001e\u0016h\u000e)?[Gtb\u001bh\u001b\u001a*3L7C\u0018vc47\u001e]x\u000e";
      l[165] = "n\\\u0007@nQ}E\u0011\u007fƆ,8\u0016C\u0013{\u0014<M\r\u0013=,";
      l[166] = "PYHRa>FZ\b\u0015\u001c<P\u0004LD[,9\tT\u0014v:B\u0004V\u0018gBPYHRa>FZ\b\u0015\u001c";
      l[167] = "ye\u000e\"M<j|\u0018\u001dՌAziNpB{.}\u001b|!\u007fs}G&[pgw\u0006\u001d";
      l[168] = "w:k.\u0012Id#}\u0011θ4(u*a@Sr/x,";
      l[169] = "Z>{,0\u0016[d5/]\u001b\u0007)[~9\t\u0007Ud+g\u001d\n*o'eKj";
      l[170] = "\u0018~\u0002kx\u0006Yt\u0011{\u0019QLb'xr]Lb\u007f+|\u0004EpOid\u0006B\u001e";
      l[171] = "6\n\feZA#DE'eř\\B\u0003c\u0007T<\u001c\u001bb\u0018:6\n\feZA#DE'e";
      l[172] = "#\u0002]\u00151E0\u001bK*ȅ8v\r\u0019H3X(\u0015\u0018W";
      l[173] = "\r0^N\u007fvQw[S\u0002\u007f\u000bcX\\U(U0\u00050;\u007f\u0015|CYi|\u001bv\r";
      l[174] = "C:\bGZu\u001f8\u0001IeeB}=V\blSK\rSef@~HH^u_;I(";
      l[175] = "Wb\u0007!;\b\u000b%\u0002<F\u0001Q1\u00013\u0011V\u000elZ_!\u000bO2\u001e.>P@2";
      l[176] = "U\f's41F\u00151LгL\u0005\u00146p8/G\u001bot";
      l[177] = "\u0000=\u0012?s\\\u00072M&slή\u0003\u0013e{\u000bI|\u0010+h\r\u0006\u0003\u00168mP\u0000oDks\u000e9";
      l[178] = "rm5nq*at#QѨW-\"t!#0wx&l";
      l[179] = "nfQo\u0015\u0016:8Bh\u001a&6%Ri\u0011Z0#?*G\\.7^w\u0003\\82?";
      l[180] = "3\u001a$I\u001d\u000b&Tm\u000b\"҇YR+O@\u001e9\f3N_p3\u001a$I\u001d\u000b&Tm\u000b\"";
      l[181] = "\u0004Va\u0000S\u0019\u0017Ow?Ϭd[\u0019 O\u0001\u0003\u0001Cr\u0002";
      l[182] = "_\b\u0014\rz0IV\\\u000e\u001d+O\u0015\f\u0013q\u0019\u001fSSD\"N\u0018\fV\u0010s~Z\u0014T\u0017\u001dpG\u0003]Og\u007fS\t\u001ct";
      l[183] = "s!$Ub\u0016`82jgk%i5\tjU~( \u0010\u000eR&:?\u000e0\tg/&j";
      l[184] = "7\u0006\u001fQq#r\u0012\u001b\u0011\u0000˃\u000b\u001a\rM\u007f/:\u0018\u0007\u0011iO5\u0012\u0015\u0010;5:\u0006\u001fQ\u0000";
      l[185] = "h\u0019l*?\u0015{\u0000z\u0015Ȯhi\f$j)\rcZoy";
      l[186] = "0ew\bR\u0019#|a7Ņdo*6G\u0000\u00035pd\n";
      l[187] = "3MN\u00046C,BKVS@?[@(4G3SM\u0005:G3ZJn(G+V@U7\u00027Q,\u0002-\u0003?^\u0016V9V3=\u0012\u000b9\niG\u001d\u001f3KR";
      l[188] = "<W\u001bC\u000eZ'\u0017\f\u000fnG\\\u0001\u0003G\u0003\bfU\u0017\u0012\u000fk0\u0013E\u0012\rQd\u0007\u0010\u001en";
      l[189] = "_\u0014\u000eo\u0007CL\r\u0018P\u0096>\u0000[O UYZ\u0001\u001dm";
      l[190] = "\u0005\u007f~ekF\u0016fhZĳ;Z0?*9\\\u0000jmg";
      l[191] = ":m\u0003@L@)t\u0015\u007fĨ=kz\u0011N\u001bGdn\u001b\u000f ";
      l[192] = "V(N\u000266\noK\u001fK4\\jL\u001b'\u0006\b+\u0014CK-_,C\u0002{!WpM|u4['\u0017\u0006z Qf,";
      l[193] = "NsA\bX\u001d\t%T\u0002Wl\u000b/D\u0013f\rKxV\u000f\u0019\u0006Gz\u0000o\\\u0011K Q\u000f\u0002\tJ??";
      l[194] = "q6m[$6{%4\u0001K(v(b\u001a\u0015/v2ffw%ms2\n%vs-\u000b";
      l[195] = "S\u001a\u00118-BPCS5AFF[4$;HMHo4?\u0011FDU`+DJ'";
      l[196] = " @RoW;<M\u0019$o +R73\u00004\"C\u0007TU&zL\u00054\u000b>{Skj\n1w\u0015\u0011e\u001e;6.";
      l[197] = "\u0004!\u0010ic_\u0004|Ug\u000eB\f9OkbpX}\u001526'\b \u0012fv\\\u0005\"\u001ew\u000e";
      l[198] = "\bN3\u0013g\u0016T\t6\u000e\u001a\u001f\u000e\u001d5\u0001MHPJmm~\r\u0000\u001d:\n#H^\u000b";
      l[199] = "N?\u0019=\u0003,\u0013zG+h.G?\u00167\u0004\u001c\u0010\u007fKiXK[~\u0011h\u0016p\u001b,\u0016<hqW\u007f\u0014>\b/O~\u000bP";
      l[200] = "r5LRgC;\u007fCM)~-fVZ\u0019\u001257^T#F!bR7";
      l[201] = "E\u0015z\f\u001et\u0015\u0000b\u0013\u0019\u0013\u0011\u0000b\u0007\u001fh|\u0018#T\u0012s\u0003\u0013/VD\u0013F\u0004#\f\u0015s\u0018\u001c\"\u0013{";
      l[202] = "j\u001cT2\u0010\u0007y\u0003\u00113pG{\u0019Pa\n]l\u001e+kL\u0006o\u0013T`@\u00049s\u0015o\u001a\r=\t\u001a{\u0010L\u0006";
      l[203] = "ST9va;R\u0019 p1E\u0004\u00057uc\u0012T]e-\u000f|Z\u0007=\u007fq}\u0017\u001e;/";
      l[204] = "*j]T1#a8\u0012P1\u001dʪ\u0000UE %kdVN1mo\u0000UD2,.g\n\u0015ozn\u0000VRm\u007f}`\bJl`\u0013i\t\u0012;ehd\u000b\u001e*\u001d/c\u0013\u0013hq}0\rMQ";
      l[205] = "r\u0005:n\u00186 R?s\u001bY%\u000bme\f\u000ezP90``$Poy\u000f2sUrz";
      l[206] = "\u000bF#@'\u000f\u0018_5\u007fӑr\bJc\u0012(H\\^6\u001eKL\u0001^jD1C\u0015T+\u007f";
      l[207] = "\u0007Y\u001eeju\u0011Z^\"\u0017h\b\u001c9wst\u0003`\u000e{*c\u0016\u001b\u0003y&rn";
      l[208] = "&\u007fj\u001ca0r!y\u001bn\u0000~;I\u0005t|n@>\u001d0bq `\u00051}\u001f";
      l[209] = "=}\u0005k5-al\u0018iNwkn\u001fs\"E?+O/u\u0012:q\u0000(w~h\"\u001evN";
      l[210] = "GLUaH.[OBp((XMOwD\u001a\u000e\b\u0012/\u0014MD\fH(Vv\u0004^O|(wH\rM~H)P\fR\u0010";
      l[211] = "i\u0016S0\u0018\u001b5QV-e\u0019cTQ)\t+7\u0015\rteFs\u0014S \u0005\u0018k\u0015LN";
      l[212] = "\u001643\u000e1ATy/P[]\u0005w/X7oQ3p\u0002g8Vn%\u000e`BYz/O[";
      l[213] = "2\u0017Nu\u0005\"nPKhx+4DHg/|j\u0014\u0011\u000b\u0004+oFR;\b#3H";
      l[214] = "eccJ<Qvzuuɐ,6rdIi@d!z\u0017P\u0012o{*N*\u001d{qku";
      l[215] = "NYWN7S\u0012\u001eRSJQD\u001bUW&c\u0014]\n\bq4U\t\u000f_4\u0004Y\u0001SQJ\nL\r\u0004\u000b0\u0005X\u0007E0";
      l[216] = "$UM\u001co57L[#ȾH{\u001a\fS=/!@^\u001e";
      l[217] = "\u0007j7As\u0003\u0012$~\u0003LІm\"8G.\u0016\r| F1x\u0007j7As\u0003\u0012$~\u0003L";
      l[218] = "\u0007f%6\u0016t\u0014\u007f3\t1\tX)dyDn\u0002s64";
      l[219] = "Ox\rDIHY&EG.S_e\u0015ZBa\b)J\f.\u000f\bf\u0010C\u0013FBi\u000f\r.";
      l[220] = "\u001e:BZ\u000fa\u0011![[sb\u000f1[G$<Pg\u000e+\u00021\tdA\u0010Bc\u000e0";
      l[221] = "HW\u000fb#G[N\u0019]\u0000:\u0018O\u001ea/YZ@Ge";
      l[222] = "\u00146/]}\u0000\u001b-6\\\u0001\u0003\u0005=6@V]Tki,pP\u0003h,\u00170\u0002\u0004<";
      l[223] = "jpr\u0000\u0018I75,\u0016s@oay\u0001$\u0015?0!m\u000eOvuz\u0013\u0018\u0011>v";
      l[224] = "Z8r\u0011jQ\u0007},\u0007\u0001SS8}\u001bma\u0004\u007f&E16P#-\u0003{SZuf\u0010\u0001";
      l[225] = "d9D]b`9|\u001aK\tbm9KWeP=z\u0010\u0001\t>1%WKy:;,\u0017M\t;c:\u0017\tei0$I0";
      l[226] = "\u0000$|kTt\u0001.<k\u000f\u0018\\r}aTtn&?>\r\u0018Ua9lP\"\u0001ul`3";
      l[227] = "OKluzLZ\u0005%7Eϳ%\u0003cs'YE]{r87\u001fD\"-+WA\\#2E\rX\u0005|!%S@\u0004cO\u007fJ\u0019[p/!R\u0018D\u001eu8\u000bGW~+ \nX9t=7\r\u001aBas~O%";
      l[228] = "YA\u0012}$6K\u001bR;H.B}\u000e;*5T\u001aR|/(";
      l[229] = "rV\\\u0018g\u001d}ME\u0019\u001b\u001ec]E\u0005L@8\u0000\u0011ijMe\b_R*\u001fb\\";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = l[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(m[var4]);
            l[var4] = var5;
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = m[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               l[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     l[var4] = var13;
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
               var12 = D(1839543238009159L, 0L);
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = m[var4];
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
               l[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(1839543238009159L, 0L);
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
                     l[var4] = var19;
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
               var23 = D(1839543238009159L, 0L);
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
         if (var8 != 221 && var8 != 211 && var8 != 'N' && var8 != 232) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 210) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 170) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 221) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 211) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'N') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_20654F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
