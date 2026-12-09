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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1268;
import net.minecraft.class_151;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Module_10B7E8 extends ToggleableModule {
   private final Timer Ž;
   private final BooleanSetting Я;
   private final EnumSetting<Enum_D2DF4B> Ђ;
   private final BooleanSetting Đ;
   private final NumberSetting<Integer> ˢ;
   private static final long a = C_D10D50.a(-5627014307364071732L, -2727100227361685009L, MethodHandles.lookup().lookupClass()).a(18392652328594L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[128];
   private static final String[] k = new String[128];

   @Subscribe
   private void ʩ(EventPacket$Receive param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_10B7E8.a J
      // 03: ldc2_w 11450029128107
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -9127683686319723699
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.Ō ()I
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: iload 4
      // 19: ifne 6b
      // 1c: ldc2_w -9125252723169029446
      // 1f: lload 2
      // 20: pop2
      // 21: pop2
      // 22: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 25: ldc2_w -9127503335798802858
      // 28: lload 2
      // 29: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_10B7E8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: ldc2_w -9129418775156557304
      // 31: lload 2
      // 32: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_1536; bsm=org/rusherhack/client/impl/Module_10B7E8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: ifnonnull 58
      // 3a: goto 4a
      // 3d: ldc2_w -9128242625407290873
      // 40: lload 2
      // 41: pop2
      // 42: pop2
      // 43: checkcast net/minecraft/class_151
      // 46: invokestatic org/rusherhack/client/impl/Module_10B7E8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 49: athrow
      // 4a: return
      // 4b: ldc2_w -9128242625407290873
      // 4e: lload 2
      // 4f: pop2
      // 50: pop2
      // 51: checkcast net/minecraft/class_151
      // 54: invokestatic org/rusherhack/client/impl/Module_10B7E8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 57: athrow
      // 58: aload 1
      // 59: aload 0
      // 5a: invokedynamic run (Lorg/rusherhack/client/impl/Module_10B7E8;Lorg/rusherhack/client/api/events/network/EventPacket$Receive;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/Module_10B7E8.lambda$onPacketReceive$0 (Lorg/rusherhack/client/api/events/network/EventPacket$Receive;)V, ()V ]
      // 5f: ldc2_w -9124650882500086435
      // 62: lload 2
      // 63: pop2
      // 64: pop2
      // 65: checkcast java/lang/Runnable
      // 68: invokestatic org/rusherhack/client/api/RusherHackAPI.schedule (Ljava/lang/Runnable;)V
      // 6b: return
   }

   @Override
   public String getMetadata() {
      long var1 = a ^ 74927673088128L;
      long var10001 = 2339324532616073168L;
      var10001 = 2334893050329333605L;
      Object var10000 = this.ˢ.getValue();
      var10001 = 2341626410293334245L;
      return String.valueOf(var10000);
   }

   @Subscribe
   private void ѹ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_10B7E8.a J
      // 003: ldc2_w 124582191233089
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 4663916305464896167
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.Ō ()I
      // 011: istore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w 4664945248347706806
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual org/rusherhack/client/impl/Module_10B7E8.ʀ ()I
      // 021: dup
      // 022: istore 1
      // 023: iload 4
      // 025: ifne 07b
      // 028: sipush 14144
      // 02b: ldc2_w 905300883616823159
      // 02e: lload 2
      // 02f: lxor
      // 030: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/Module_10B7E8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: bipush 1
      // 036: dup
      // 037: pop2
      // 038: if_icmplt 10f
      // 03b: goto 04b
      // 03e: ldc2_w 4664476412775707629
      // 041: lload 2
      // 042: pop2
      // 043: pop2
      // 044: checkcast net/minecraft/class_151
      // 047: invokestatic org/rusherhack/client/impl/Module_10B7E8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04a: athrow
      // 04b: aload 5
      // 04d: ldc2_w 4663094035775984630
      // 050: lload 2
      // 051: pop2
      // 052: pop2
      // 053: getfield org/rusherhack/client/impl/Module_10B7E8.Я Lorg/rusherhack/core/setting/BooleanSetting;
      // 056: ldc2_w 4658412721018904484
      // 059: lload 2
      // 05a: pop2
      // 05b: pop2
      // 05c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 05f: checkcast java/lang/Boolean
      // 062: ldc2_w 4663573343025073064
      // 065: lload 2
      // 066: pop2
      // 067: pop2
      // 068: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 06b: goto 07b
      // 06e: ldc2_w 4664476412775707629
      // 071: lload 2
      // 072: pop2
      // 073: pop2
      // 074: checkcast net/minecraft/class_151
      // 077: invokestatic org/rusherhack/client/impl/Module_10B7E8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07a: athrow
      // 07b: iload 4
      // 07d: ifne 111
      // 080: ifne 110
      // 083: goto 093
      // 086: ldc2_w 4664476412775707629
      // 089: lload 2
      // 08a: pop2
      // 08b: pop2
      // 08c: checkcast net/minecraft/class_151
      // 08f: invokestatic org/rusherhack/client/impl/Module_10B7E8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 092: athrow
      // 093: iload 1
      // 094: ldc2_w 4662453691627193427
      // 097: lload 2
      // 098: pop2
      // 099: pop2
      // 09a: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 09d: sipush 14144
      // 0a0: ldc2_w 905300883616823159
      // 0a3: lload 2
      // 0a4: lxor
      // 0a5: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/Module_10B7E8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: bipush 1
      // 0ab: dup
      // 0ac: pop2
      // 0ad: iadd
      // 0ae: iload 4
      // 0b0: ifne 121
      // 0b3: goto 0c3
      // 0b6: ldc2_w 4664476412775707629
      // 0b9: lload 2
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: checkcast net/minecraft/class_151
      // 0bf: invokestatic org/rusherhack/client/impl/Module_10B7E8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c2: athrow
      // 0c3: if_icmpeq 110
      // 0c6: goto 0d6
      // 0c9: ldc2_w 4664476412775707629
      // 0cc: lload 2
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: checkcast net/minecraft/class_151
      // 0d2: invokestatic org/rusherhack/client/impl/Module_10B7E8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d5: athrow
      // 0d6: iload 1
      // 0d7: sipush 5364
      // 0da: ldc2_w 7106611149747770560
      // 0dd: lload 2
      // 0de: lxor
      // 0df: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/Module_10B7E8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: bipush 1
      // 0e5: dup
      // 0e6: pop2
      // 0e7: iload 4
      // 0e9: ifne 121
      // 0ec: goto 0fc
      // 0ef: ldc2_w 4664476412775707629
      // 0f2: lload 2
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: checkcast net/minecraft/class_151
      // 0f8: invokestatic org/rusherhack/client/impl/Module_10B7E8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fb: athrow
      // 0fc: if_icmpeq 110
      // 0ff: goto 10f
      // 102: ldc2_w 4664476412775707629
      // 105: lload 2
      // 106: pop2
      // 107: pop2
      // 108: checkcast net/minecraft/class_151
      // 10b: invokestatic org/rusherhack/client/impl/Module_10B7E8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10e: athrow
      // 10f: return
      // 110: iload 1
      // 111: sipush 5364
      // 114: ldc2_w 7106611149747770560
      // 117: lload 2
      // 118: lxor
      // 119: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/Module_10B7E8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: bipush 1
      // 11f: dup
      // 120: pop2
      // 121: if_icmpge 13d
      // 124: ldc2_w 4665077774784399307
      // 127: lload 2
      // 128: pop2
      // 129: pop2
      // 12a: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 12d: goto 146
      // 130: ldc2_w 4664476412775707629
      // 133: lload 2
      // 134: pop2
      // 135: pop2
      // 136: checkcast net/minecraft/class_151
      // 139: invokestatic org/rusherhack/client/impl/Module_10B7E8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13c: athrow
      // 13d: ldc2_w 4664297060791519454
      // 140: lload 2
      // 141: pop2
      // 142: pop2
      // 143: getstatic net/minecraft/class_1268.field_5810 Lnet/minecraft/class_1268;
      // 146: astore 0
      // 147: ldc2_w 4663175982909477712
      // 14a: lload 2
      // 14b: pop2
      // 14c: pop2
      // 14d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 150: ldc2_w 4665416077422835644
      // 153: lload 2
      // 154: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_10B7E8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: ldc2_w 4658888984660360162
      // 15c: lload 2
      // 15d: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_1536; bsm=org/rusherhack/client/impl/Module_10B7E8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: iload 4
      // 164: ifne 1a5
      // 167: ifnull 32d
      // 16a: goto 17a
      // 16d: ldc2_w 4664476412775707629
      // 170: lload 2
      // 171: pop2
      // 172: pop2
      // 173: checkcast net/minecraft/class_151
      // 176: invokestatic org/rusherhack/client/impl/Module_10B7E8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 179: athrow
      // 17a: ldc2_w 4663175982909477712
      // 17d: lload 2
      // 17e: pop2
      // 17f: pop2
      // 180: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 183: ldc2_w 4665416077422835644
      // 186: lload 2
      // 187: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_10B7E8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: ldc2_w 4658888984660360162
      // 18f: lload 2
      // 190: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_1536; bsm=org/rusherhack/client/impl/Module_10B7E8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: goto 1a5
      // 198: ldc2_w 4664476412775707629
      // 19b: lload 2
      // 19c: pop2
      // 19d: pop2
      // 19e: checkcast net/minecraft/class_151
      // 1a1: invokestatic org/rusherhack/client/impl/Module_10B7E8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a4: athrow
      // 1a5: ldc2_w 4664123305103005654
      // 1a8: lload 2
      // 1a9: invokedynamic y (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_10B7E8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: iload 4
      // 1b0: ifne 361
      // 1b3: ifne 32d
      // 1b6: goto 1c6
      // 1b9: ldc2_w 4664476412775707629
      // 1bc: lload 2
      // 1bd: pop2
      // 1be: pop2
      // 1bf: checkcast net/minecraft/class_151
      // 1c2: invokestatic org/rusherhack/client/impl/Module_10B7E8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c5: athrow
      // 1c6: ldc2_w 4663175982909477712
      // 1c9: lload 2
      // 1ca: pop2
      // 1cb: pop2
      // 1cc: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1cf: ldc2_w 4665416077422835644
      // 1d2: lload 2
      // 1d3: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_10B7E8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d8: ldc2_w 4658888984660360162
      // 1db: lload 2
      // 1dc: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_1536; bsm=org/rusherhack/client/impl/Module_10B7E8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: ldc2_w 4662201214773042133
      // 1e4: lload 2
      // 1e5: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/client/impl/Module_10B7E8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: iload 4
      // 1ec: ifne 27f
      // 1ef: goto 1ff
      // 1f2: ldc2_w 4664476412775707629
      // 1f5: lload 2
      // 1f6: pop2
      // 1f7: pop2
      // 1f8: checkcast net/minecraft/class_151
      // 1fb: invokestatic org/rusherhack/client/impl/Module_10B7E8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1fe: athrow
      // 1ff: ifnull 26b
      // 202: goto 212
      // 205: ldc2_w 4664476412775707629
      // 208: lload 2
      // 209: pop2
      // 20a: pop2
      // 20b: checkcast net/minecraft/class_151
      // 20e: invokestatic org/rusherhack/client/impl/Module_10B7E8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 211: athrow
      // 212: ldc2_w 4663175982909477712
      // 215: lload 2
      // 216: pop2
      // 217: pop2
      // 218: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 21b: ldc2_w 4663540609753570811
      // 21e: lload 2
      // 21f: pop2
      // 220: pop2
      // 221: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 224: ldc2_w 4663175982909477712
      // 227: lload 2
      // 228: pop2
      // 229: pop2
      // 22a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 22d: ldc2_w 4665416077422835644
      // 230: lload 2
      // 231: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_10B7E8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 236: aload 0
      // 237: ldc2_w 4663663808052821084
      // 23a: lload 2
      // 23b: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1269; bsm=org/rusherhack/client/impl/Module_10B7E8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 240: ldc2_w 4663175982909477712
      // 243: lload 2
      // 244: pop2
      // 245: pop2
      // 246: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 249: ldc2_w 4665416077422835644
      // 24c: lload 2
      // 24d: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_10B7E8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 252: aload 0
      // 253: ldc2_w 4664444881002553931
      // 256: lload 2
      // 257: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_10B7E8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25c: pop
      // 25d: return
      // 25e: ldc2_w 4664476412775707629
      // 261: lload 2
      // 262: pop2
      // 263: pop2
      // 264: checkcast net/minecraft/class_151
      // 267: invokestatic org/rusherhack/client/impl/Module_10B7E8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 26a: athrow
      // 26b: aload 5
      // 26d: ldc2_w 4663992996578317121
      // 270: lload 2
      // 271: pop2
      // 272: pop2
      // 273: getfield org/rusherhack/client/impl/Module_10B7E8.Ђ Lorg/rusherhack/core/setting/EnumSetting;
      // 276: ldc2_w 4658412721018904484
      // 279: lload 2
      // 27a: pop2
      // 27b: pop2
      // 27c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 27f: ldc2_w 4662030114551955872
      // 282: lload 2
      // 283: pop2
      // 284: pop2
      // 285: getstatic org/rusherhack/client/impl/Enum_D2DF4B.NORMAL Lorg/rusherhack/client/impl/Enum_D2DF4B;
      // 288: if_acmpne 32c
      // 28b: ldc2_w 4663175982909477712
      // 28e: lload 2
      // 28f: pop2
      // 290: pop2
      // 291: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 294: ldc2_w 4665416077422835644
      // 297: lload 2
      // 298: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_10B7E8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29d: ldc2_w 4658888984660360162
      // 2a0: lload 2
      // 2a1: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_1536; bsm=org/rusherhack/client/impl/Module_10B7E8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a6: checkcast org/rusherhack/client/api/accessors/entity/IMixinFishingHook
      // 2a9: ldc2_w 4663725365828724673
      // 2ac: lload 2
      // 2ad: pop2
      // 2ae: pop2
      // 2af: invokeinterface org/rusherhack/client/api/accessors/entity/IMixinFishingHook.isBiting ()Z 1
      // 2b4: iload 4
      // 2b6: ifne 319
      // 2b9: goto 2c9
      // 2bc: ldc2_w 4664476412775707629
      // 2bf: lload 2
      // 2c0: pop2
      // 2c1: pop2
      // 2c2: checkcast net/minecraft/class_151
      // 2c5: invokestatic org/rusherhack/client/impl/Module_10B7E8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2c8: athrow
      // 2c9: ifeq 32c
      // 2cc: goto 2dc
      // 2cf: ldc2_w 4664476412775707629
      // 2d2: lload 2
      // 2d3: pop2
      // 2d4: pop2
      // 2d5: checkcast net/minecraft/class_151
      // 2d8: invokestatic org/rusherhack/client/impl/Module_10B7E8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2db: athrow
      // 2dc: aload 5
      // 2de: iload 4
      // 2e0: ifne 31e
      // 2e3: goto 2f3
      // 2e6: ldc2_w 4664476412775707629
      // 2e9: lload 2
      // 2ea: pop2
      // 2eb: pop2
      // 2ec: checkcast net/minecraft/class_151
      // 2ef: invokestatic org/rusherhack/client/impl/Module_10B7E8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2f2: athrow
      // 2f3: ldc2_w 4663307488425109288
      // 2f6: lload 2
      // 2f7: pop2
      // 2f8: pop2
      // 2f9: getfield org/rusherhack/client/impl/Module_10B7E8.Ž Lorg/rusherhack/core/utils/Timer;
      // 2fc: bipush 5
      // 2fd: bipush 1
      // 2fe: dup
      // 2ff: pop2
      // 300: ldc2_w 4664187951189863593
      // 303: lload 2
      // 304: pop2
      // 305: pop2
      // 306: invokevirtual org/rusherhack/core/utils/Timer.ticksPassed (I)Z
      // 309: goto 319
      // 30c: ldc2_w 4664476412775707629
      // 30f: lload 2
      // 310: pop2
      // 311: pop2
      // 312: checkcast net/minecraft/class_151
      // 315: invokestatic org/rusherhack/client/impl/Module_10B7E8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 318: athrow
      // 319: ifeq 32c
      // 31c: aload 5
      // 31e: aload 0
      // 31f: ldc2_w 4664061298796095276
      // 322: lload 2
      // 323: pop2
      // 324: pop2
      // 325: checkcast net/minecraft/class_1268
      // 328: invokevirtual org/rusherhack/client/impl/Module_10B7E8.Ձ (Lnet/minecraft/class_1268;)V
      // 32b: return
      // 32c: return
      // 32d: aload 5
      // 32f: dup
      // 330: ldc2_w 4663307488425109288
      // 333: lload 2
      // 334: pop2
      // 335: pop2
      // 336: getfield org/rusherhack/client/impl/Module_10B7E8.Ž Lorg/rusherhack/core/utils/Timer;
      // 339: swap
      // 33a: ldc2_w 4663413845889806097
      // 33d: lload 2
      // 33e: pop2
      // 33f: pop2
      // 340: getfield org/rusherhack/client/impl/Module_10B7E8.ˢ Lorg/rusherhack/core/setting/NumberSetting;
      // 343: ldc2_w 4658412721018904484
      // 346: lload 2
      // 347: pop2
      // 348: pop2
      // 349: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 34c: checkcast java/lang/Integer
      // 34f: ldc2_w 4661243018969783350
      // 352: lload 2
      // 353: pop2
      // 354: pop2
      // 355: invokevirtual java/lang/Integer.intValue ()I
      // 358: ldc2_w 4664187951189863593
      // 35b: lload 2
      // 35c: pop2
      // 35d: pop2
      // 35e: invokevirtual org/rusherhack/core/utils/Timer.ticksPassed (I)Z
      // 361: iload 4
      // 363: ifne 3a4
      // 366: ifeq 44e
      // 369: goto 379
      // 36c: ldc2_w 4664476412775707629
      // 36f: lload 2
      // 370: pop2
      // 371: pop2
      // 372: checkcast net/minecraft/class_151
      // 375: invokestatic org/rusherhack/client/impl/Module_10B7E8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 378: athrow
      // 379: ldc2_w 4663175982909477712
      // 37c: lload 2
      // 37d: pop2
      // 37e: pop2
      // 37f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 382: ldc2_w 4665416077422835644
      // 385: lload 2
      // 386: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_10B7E8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38b: ldc2_w 4662248119832222604
      // 38e: lload 2
      // 38f: invokedynamic y (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_10B7E8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 394: goto 3a4
      // 397: ldc2_w 4664476412775707629
      // 39a: lload 2
      // 39b: pop2
      // 39c: pop2
      // 39d: checkcast net/minecraft/class_151
      // 3a0: invokestatic org/rusherhack/client/impl/Module_10B7E8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3a3: athrow
      // 3a4: ifne 44e
      // 3a7: aload 0
      // 3a8: ldc2_w 4665077774784399307
      // 3ab: lload 2
      // 3ac: pop2
      // 3ad: pop2
      // 3ae: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 3b1: if_acmpne 3ef
      // 3b4: goto 3c4
      // 3b7: ldc2_w 4664476412775707629
      // 3ba: lload 2
      // 3bb: pop2
      // 3bc: pop2
      // 3bd: checkcast net/minecraft/class_151
      // 3c0: invokestatic org/rusherhack/client/impl/Module_10B7E8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c3: athrow
      // 3c4: iload 1
      // 3c5: sipush 14144
      // 3c8: ldc2_w 905300883616823159
      // 3cb: lload 2
      // 3cc: lxor
      // 3cd: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/Module_10B7E8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d2: bipush 1
      // 3d3: dup
      // 3d4: pop2
      // 3d5: isub
      // 3d6: ldc2_w 4663779035359273732
      // 3d9: lload 2
      // 3da: pop2
      // 3db: pop2
      // 3dc: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 3df: goto 3ef
      // 3e2: ldc2_w 4664476412775707629
      // 3e5: lload 2
      // 3e6: pop2
      // 3e7: pop2
      // 3e8: checkcast net/minecraft/class_151
      // 3eb: invokestatic org/rusherhack/client/impl/Module_10B7E8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3ee: athrow
      // 3ef: ldc2_w 4663175982909477712
      // 3f2: lload 2
      // 3f3: pop2
      // 3f4: pop2
      // 3f5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3f8: ldc2_w 4663540609753570811
      // 3fb: lload 2
      // 3fc: pop2
      // 3fd: pop2
      // 3fe: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 401: ldc2_w 4663175982909477712
      // 404: lload 2
      // 405: pop2
      // 406: pop2
      // 407: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 40a: ldc2_w 4665416077422835644
      // 40d: lload 2
      // 40e: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_10B7E8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 413: aload 0
      // 414: ldc2_w 4663663808052821084
      // 417: lload 2
      // 418: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1269; bsm=org/rusherhack/client/impl/Module_10B7E8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41d: ldc2_w 4663175982909477712
      // 420: lload 2
      // 421: pop2
      // 422: pop2
      // 423: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 426: ldc2_w 4665416077422835644
      // 429: lload 2
      // 42a: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_10B7E8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42f: aload 0
      // 430: ldc2_w 4664444881002553931
      // 433: lload 2
      // 434: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_10B7E8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 439: aload 5
      // 43b: ldc2_w 4663307488425109288
      // 43e: lload 2
      // 43f: pop2
      // 440: pop2
      // 441: getfield org/rusherhack/client/impl/Module_10B7E8.Ž Lorg/rusherhack/core/utils/Timer;
      // 444: ldc2_w 4661848801053112693
      // 447: lload 2
      // 448: pop2
      // 449: pop2
      // 44a: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 44d: pop
      // 44e: return
   }

   private int ʀ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_10B7E8.a J
      // 003: ldc2_w 125456456818329
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: ldc2_w -6457725910099899265
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Module_9EA2A6.Ō ()I
      // 014: ldc_w -1.0
      // 017: fstore 7
      // 019: istore 3
      // 01a: bipush -1
      // 01b: bipush 1
      // 01c: dup
      // 01d: pop2
      // 01e: istore 5
      // 020: sipush 22645
      // 023: ldc2_w 551783902207770270
      // 026: lload 1
      // 027: lxor
      // 028: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/Module_10B7E8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: bipush 1
      // 02e: dup
      // 02f: pop2
      // 030: dup
      // 031: istore 6
      // 033: sipush 13041
      // 036: ldc2_w 3501445748360188959
      // 039: lload 1
      // 03a: lxor
      // 03b: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/Module_10B7E8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: bipush 1
      // 041: dup
      // 042: pop2
      // 043: if_icmplt 176
      // 046: ldc2_w -6453958926538361464
      // 049: lload 1
      // 04a: pop2
      // 04b: pop2
      // 04c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 04f: ldc2_w -6456226309933313692
      // 052: lload 1
      // 053: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_10B7E8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: ldc2_w -6454257844450105160
      // 05b: lload 1
      // 05c: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_1723; bsm=org/rusherhack/client/impl/Module_10B7E8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: iload 6
      // 063: ldc2_w -6449469097206805655
      // 066: lload 1
      // 067: pop2
      // 068: pop2
      // 069: invokevirtual net/minecraft/class_1703.method_7611 (I)Lnet/minecraft/class_1735;
      // 06c: ldc2_w -6457261265761190451
      // 06f: lload 1
      // 070: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/Module_10B7E8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: dup
      // 076: astore 0
      // 077: ldc2_w -6455446959192748371
      // 07a: lload 1
      // 07b: invokedynamic Ó (JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_10B7E8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: ldc2_w -6455642503590406102
      // 083: lload 1
      // 084: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_10B7E8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: iload 3
      // 08a: ifne 178
      // 08d: iload 3
      // 08e: ifne 0e8
      // 091: goto 0a1
      // 094: ldc2_w -6457159377728776907
      // 097: lload 1
      // 098: pop2
      // 099: pop2
      // 09a: checkcast net/minecraft/class_151
      // 09d: invokestatic org/rusherhack/client/impl/Module_10B7E8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a0: athrow
      // 0a1: ifne 0c8
      // 0a4: goto 0b4
      // 0a7: ldc2_w -6457159377728776907
      // 0aa: lload 1
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: checkcast net/minecraft/class_151
      // 0b0: invokestatic org/rusherhack/client/impl/Module_10B7E8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b3: athrow
      // 0b4: iload 3
      // 0b5: ifeq 16e
      // 0b8: goto 0c8
      // 0bb: ldc2_w -6457159377728776907
      // 0be: lload 1
      // 0bf: pop2
      // 0c0: pop2
      // 0c1: checkcast net/minecraft/class_151
      // 0c4: invokestatic org/rusherhack/client/impl/Module_10B7E8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c7: athrow
      // 0c8: aload 0
      // 0c9: ldc2_w -6457009567268269056
      // 0cc: lload 1
      // 0cd: invokedynamic µ (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_10B7E8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: ldc_w 100.0
      // 0d5: fmul
      // 0d6: fconst_1
      // 0d7: fcmpg
      // 0d8: goto 0e8
      // 0db: ldc2_w -6457159377728776907
      // 0de: lload 1
      // 0df: pop2
      // 0e0: pop2
      // 0e1: checkcast net/minecraft/class_151
      // 0e4: invokestatic org/rusherhack/client/impl/Module_10B7E8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e7: athrow
      // 0e8: iload 3
      // 0e9: ifne 14a
      // 0ec: ifge 113
      // 0ef: goto 0ff
      // 0f2: ldc2_w -6457159377728776907
      // 0f5: lload 1
      // 0f6: pop2
      // 0f7: pop2
      // 0f8: checkcast net/minecraft/class_151
      // 0fb: invokestatic org/rusherhack/client/impl/Module_10B7E8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fe: athrow
      // 0ff: iload 3
      // 100: ifeq 16e
      // 103: goto 113
      // 106: ldc2_w -6457159377728776907
      // 109: lload 1
      // 10a: pop2
      // 10b: pop2
      // 10c: checkcast net/minecraft/class_151
      // 10f: invokestatic org/rusherhack/client/impl/Module_10B7E8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 112: athrow
      // 113: ldc2_w -6454210630714953849
      // 116: lload 1
      // 117: pop2
      // 118: pop2
      // 119: getstatic net/minecraft/class_1893.field_9114 Lnet/minecraft/class_5321;
      // 11c: aload 0
      // 11d: ldc2_w -6456146539317775614
      // 120: lload 1
      // 121: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_10B7E8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: ldc2_w -6455780579609185703
      // 129: lload 1
      // 12a: pop2
      // 12b: pop2
      // 12c: getstatic net/minecraft/class_1893.field_9100 Lnet/minecraft/class_5321;
      // 12f: aload 0
      // 130: ldc2_w -6456146539317775614
      // 133: lload 1
      // 134: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_10B7E8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: iadd
      // 13a: goto 14a
      // 13d: ldc2_w -6457159377728776907
      // 140: lload 1
      // 141: pop2
      // 142: pop2
      // 143: checkcast net/minecraft/class_151
      // 146: invokestatic org/rusherhack/client/impl/Module_10B7E8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 149: athrow
      // 14a: i2f
      // 14b: dup
      // 14c: fstore 0
      // 14d: fload 7
      // 14f: fcmpl
      // 150: iload 3
      // 151: ifne 173
      // 154: ifle 16e
      // 157: goto 167
      // 15a: ldc2_w -6457159377728776907
      // 15d: lload 1
      // 15e: pop2
      // 15f: pop2
      // 160: checkcast net/minecraft/class_151
      // 163: invokestatic org/rusherhack/client/impl/Module_10B7E8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 166: athrow
      // 167: fload 0
      // 168: fstore 7
      // 16a: iload 6
      // 16c: istore 5
      // 16e: iinc 6 -1
      // 171: iload 6
      // 173: goto 033
      // 176: iload 5
      // 178: ireturn
   }

   public Module_10B7E8() {
      long var1 = a ^ 47962131024491L;
      short var10007 = 22823;
      long var10008 = 9049616226557886688L ^ var1;
      String var13 = C_7B66BF.Ӿ("ttAnshFi");
      short var19 = 2409;
      long var10009 = 2940199106248724652L ^ var1;
      var10009 = -967846637345571197L;
      super(var13, "Automatically reels your fishing rod", ModuleCategory.PLAYER);
      short var26 = 12323;
      long var10010 = 7318200150250416610L ^ var1;
      var10010 = -965247661371642868L;
      String var27 = C_7B66BF.Ӿ("<enc:d5f3118>");
      int var35 = 3 & 4;
      boolean var10012 = true;
      long var10011 = -966234788147682396L;
      this.Đ = new BooleanSetting(var27, Boolean.valueOf((boolean)var35));
      short var20 = 26743;
      var10009 = 6630159840468054455L ^ var1;
      var10009 = -964851009171557145L;
      int var30 = 4 ^ 5;
      int var40 = 4 ^ 5;
      var10010 = -966234788147682396L;
      this.Я = new BooleanSetting("AutoSwitch", Boolean.valueOf((boolean)var30));
      var10007 = 32273;
      var10008 = 2101744382859487189L ^ var1;
      var10008 = -965247661371642868L;
      String var15 = C_7B66BF.Ӿ("<enc:50b03929>");
      int var23 = d<"v">(28699, 830829867664704003L ^ var1);
      boolean var37 = true;
      var10009 = -968928976796721640L;
      Integer var24 = var23;
      int var32 = 3 & 4;
      boolean var41 = true;
      var10010 = -968928976796721640L;
      Integer var33 = var32;
      int var39 = d<"v">(8530, 6045987737341285197L ^ var1);
      var10012 = true;
      var10011 = -968928976796721640L;
      this.ˢ = new NumberSetting<>(var15, var24, var33, var39);
      short var10006 = 2581;
      long var16 = 4244344968356352979L ^ var1;
      long var17 = -964851009171557145L;
      long var18 = -965879862994422902L;
      this.Ђ = new EnumSetting<>("Mode", Enum_D2DF4B.NORMAL);
      this.Ž = new Timer();
      int var10003 = 1;
      Setting[] var10001 = new Setting[4];
      var10003 = (boolean)1;
      var10003 = 3 & 4;
      int var10005 = 1;
      long var6 = -966822732006607638L;
      var10001[var10003] = this.Đ;
      var10003 = 2 ^ 3;
      var10005 = 2 ^ 3;
      long var8 = -964621890869845540L;
      var10001[var10003] = this.Я;
      boolean var9 = true;
      long var10 = -964442126753538757L;
      var10001[2] = this.ˢ;
      var9 = true;
      long var12 = -967273111378632341L;
      var10001[3] = this.Ђ;
      e<"y">(this, var10001, -965618429932250185L, var1);
   }

   private void Ձ(class_1268 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_10B7E8.a J
      // 03: ldc2_w 116820720712235
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: aload 1
      // 0a: astore 0
      // 0b: astore 1
      // 0c: ldc2_w -4406656783382574774
      // 0f: lload 2
      // 10: pop2
      // 11: pop2
      // 12: invokestatic org/rusherhack/client/impl/Module_9EA2A6.ς ()I
      // 15: ldc2_w -4405375132202413766
      // 18: lload 2
      // 19: pop2
      // 1a: pop2
      // 1b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1e: ldc2_w -4408423666896347247
      // 21: lload 2
      // 22: pop2
      // 23: pop2
      // 24: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 27: ldc2_w -4405375132202413766
      // 2a: lload 2
      // 2b: pop2
      // 2c: pop2
      // 2d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 30: ldc2_w -4407625156749380138
      // 33: lload 2
      // 34: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_10B7E8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: aload 0
      // 3a: ldc2_w -4408264307924861386
      // 3d: lload 2
      // 3e: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1269; bsm=org/rusherhack/client/impl/Module_10B7E8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: ldc2_w -4405375132202413766
      // 46: lload 2
      // 47: pop2
      // 48: pop2
      // 49: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4c: ldc2_w -4407625156749380138
      // 4f: lload 2
      // 50: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_10B7E8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: aload 0
      // 56: ldc2_w -4408614372318617567
      // 59: lload 2
      // 5a: invokedynamic y (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_10B7E8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: aload 1
      // 60: ldc2_w -4405226296646245054
      // 63: lload 2
      // 64: pop2
      // 65: pop2
      // 66: getfield org/rusherhack/client/impl/Module_10B7E8.Ž Lorg/rusherhack/core/utils/Timer;
      // 69: ldc2_w -4406721962595419361
      // 6c: lload 2
      // 6d: pop2
      // 6e: pop2
      // 6f: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 72: pop
      // 73: istore 4
      // 75: aload 1
      // 76: iload 4
      // 78: ifeq bd
      // 7b: ldc2_w -4407503988325481302
      // 7e: lload 2
      // 7f: pop2
      // 80: pop2
      // 81: getfield org/rusherhack/client/impl/Module_10B7E8.Đ Lorg/rusherhack/core/setting/BooleanSetting;
      // 84: ldc2_w -4410120515621904946
      // 87: lload 2
      // 88: pop2
      // 89: pop2
      // 8a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 8d: checkcast java/lang/Boolean
      // 90: ldc2_w -4408377183824639550
      // 93: lload 2
      // 94: pop2
      // 95: pop2
      // 96: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 99: ifeq c6
      // 9c: goto ac
      // 9f: ldc2_w -4408575552523292281
      // a2: lload 2
      // a3: pop2
      // a4: pop2
      // a5: checkcast net/minecraft/class_151
      // a8: invokestatic org/rusherhack/client/impl/Module_10B7E8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ab: athrow
      // ac: aload 1
      // ad: goto bd
      // b0: ldc2_w -4408575552523292281
      // b3: lload 2
      // b4: pop2
      // b5: pop2
      // b6: checkcast net/minecraft/class_151
      // b9: invokestatic org/rusherhack/client/impl/Module_10B7E8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // bc: athrow
      // bd: ldc2_w -4407248415293947608
      // c0: lload 2
      // c1: pop2
      // c2: pop2
      // c3: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.toggle ()V
      // c6: return
   }

   static {
      b();
      long var11 = a ^ 85698627819005L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[6];
      int var18 = 0;
      String var17 = "²Þ\u0000¼EÐ2\u0081Hï\u0096>ð©½ô¹r¼\u0000M\u0088¯\u0010@n¨E·*Xt\u0099ÄHþ\u009ausFY»®\u0016+¨$è\u0006k\u0082)Ç\u0098\u000få\u000eÑ\u0001üh\u0002Q\u0002®\u0003Ý\u008eÆâ\u008fÑ\u001fÓ?`úãr²sÎ\u007fÃ\u008c[XÜ\u0092\u0010EîÃb¿-Âý.S\u0017\u001e\u0086ÚU» WFÜ Ó]e¥sg$\u009b¡1$Y\u0013\u0085¬å)\u0004x¶Êü;\ra^Ý\u008f";
      int var19 = "²Þ\u0000¼EÐ2\u0081Hï\u0096>ð©½ô¹r¼\u0000M\u0088¯\u0010@n¨E·*Xt\u0099ÄHþ\u009ausFY»®\u0016+¨$è\u0006k\u0082)Ç\u0098\u000få\u000eÑ\u0001üh\u0002Q\u0002®\u0003Ý\u008eÆâ\u008fÑ\u001fÓ?`úãr²sÎ\u007fÃ\u008c[XÜ\u0092\u0010EîÃb¿-Âý.S\u0017\u001e\u0086ÚU» WFÜ Ó]e¥sg$\u009b¡1$Y\u0013\u0085¬å)\u0004x¶Êü;\ra^Ý\u008f"
         .length();
      char var16 = 24;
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
                     c = new String[6];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[6];
                     int var3 = 0;
                     String var4 = "\n\u0093ÜÐ*-X[òæô\rý7I:Ó\u0095D+¹\u0006èÖ?W\u00132öSç³";
                     int var5 = "\n\u0093ÜÐ*-X[òæô\rý7I:Ó\u0095D+¹\u0006èÖ?W\u00132öSç³".length();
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
                                    f = var6;
                                    g = new Integer[6];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "Ì`»\u0094w\u0017ÉûrKÊ\u007fþè\u0080\u0088";
                                 var5 = "Ì`»\u0094w\u0017ÉûrKÊ\u007fþè\u0080\u0088".length();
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

                  var17 = "L\u00ad!\u0091*I7\u0090½\r\u0099²¡£0\u001d\u001e×É\u0083\rõ\u00ad\u0099\u0083 _\u0096)(»\u0081 \u0084ãJ%Ìey\u001e\u0091ïÈ®!a\u001dÎ\u0092\u0007Ãq³ÎeÑ\u001a þzSÿù\u0013";
                  var19 = "L\u00ad!\u0091*I7\u0090½\r\u0099²¡£0\u001d\u001e×É\u0083\rõ\u00ad\u0099\u0083 _\u0096)(»\u0081 \u0084ãJ%Ìey\u001e\u0091ïÈ®!a\u001dÎ\u0092\u0007Ãq³ÎeÑ\u001a þzSÿù\u0013"
                     .length();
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

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 11079;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_10B7E8", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_10B7E8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 158;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_10B7E8", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_10B7E8" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 17;
               case 1 -> 30;
               case 2 -> 3;
               case 3 -> 11;
               case 4 -> 5;
               case 5 -> 27;
               case 6 -> 49;
               case 7 -> 52;
               case 8 -> 54;
               case 9 -> 20;
               case 10 -> 21;
               case 11 -> 46;
               case 12 -> 32;
               case 13 -> 34;
               case 14 -> 33;
               case 15 -> 45;
               case 16 -> 18;
               case 17 -> 61;
               case 18 -> 31;
               case 19 -> 26;
               case 20 -> 47;
               case 21 -> 51;
               case 22 -> 59;
               case 23 -> 43;
               case 24 -> 36;
               case 25 -> 4;
               case 26 -> 8;
               case 27 -> 28;
               case 28 -> 50;
               case 29 -> 37;
               case 30 -> 55;
               case 31 -> 2;
               case 32 -> 25;
               case 33 -> 24;
               case 34 -> 53;
               case 35 -> 19;
               case 36 -> 62;
               case 37 -> 63;
               case 38 -> 60;
               case 39 -> 48;
               case 40 -> 29;
               case 41 -> 35;
               case 42 -> 42;
               case 43 -> 40;
               case 44 -> 12;
               case 45 -> 9;
               case 46 -> 56;
               case 47 -> 13;
               case 48 -> 16;
               case 49 -> 22;
               case 50 -> 6;
               case 51 -> 23;
               case 52 -> 38;
               case 53 -> 58;
               case 54 -> 44;
               case 55 -> 39;
               case 56 -> 15;
               case 57 -> 10;
               case 58 -> 0;
               case 59 -> 57;
               case 60 -> 14;
               case 61 -> 7;
               case 62 -> 41;
               default -> 1;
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
      j[0] = "\fnM:3\u000b\fnZf?\u0004\u0016%Zx?\u0011\u0011T\u000e h";
      j[1] = "\u0018;[ARd\u0018;L\u001d^k\u0002pL\u0003^~\u0005\u0001\u001eZ\f;";
      j[2] = "+q+\u0010pq+q<L|~1:<R|k6Kl\u000f-";
      j[3] = "\u0007\u0007z7Cl\u001b\u001dxkYx\u000b\u001e3z^k\r[n|Em\u0001\u001bz7b|\u001c\u0001twV";
      j[4] = "%|`>7w.sqqVy%xu+";
      j[5] = "s\u0001\f\r8\"o\u001b\u000eQ\"6\u007f\u0018E@&>y\u001d\u001f\r+'u]\u001eW#;o]\"M<2r\u0007\u0004Q3\u0002h\u001a\u0007P";
      j[6] = int.class;
      k[6] = "java/lang/Integer";
      j[7] = void.class;
      k[7] = "java/lang/Void";
      j[8] = "b)\u0007B\u001do~3\u0005\u001e\u0007{n0N\u000f\u0003sh5\u0014B\u0006w}7Nɴ";
      j[9] = "N\u0010h0\u0016KR\njl\f_B\t!}\bWD\f{0\rSQ\u000e!ɗ";
      j[10] = "kJ$\u0015\u0013_wP&I\tKgSmX\u000eXa\u00160^\u0015^mV$\u0015$DqU\u0010^\u0015^mV$";
      j[11] = " g*+&\u0006 g=w*\t:,=i*\u001c=]h6}";
      j[12] = "lb\u001b5b\fgm\nz\u0005\u000erf\n1>";
      j[13] = "\u0002L0({7\tC!g\u00174\u0007A#(;";
      j[14] = boolean.class;
      k[14] = "java/lang/Boolean";
      j[15] = "\u0010\rfa\u0005J\u0010\rq=\tE\nFq#\tP\r7#y]\u0014";
      j[16] = "\u00118IR\b@\u00118^\u000e\u0004O\u000bs^\u0010\u0004Z\f\u0002\fNS\u0011";
      j[17] = "gZ\u001ew~\u001dgZ\t+r\u0012}\u0011\t5r\u0007z`[k%M";
      j[18] = "\u0004Fj=W\u001f\u0018\\haM\u000b\b_#pI\u0003\u000eZy=D\u001a\u0002\u001alpF\u000f\u0018GbaVD\u000eZyzQ\u0013E}@z]\u0003\u0005rd`M\u0003\u0005SE|J\u0001";
      j[19] = "}y{@D\t}yl\u001cH\u0006g2l\u0002H\u0013`C>\\\u0010W";
      j[20] = "KDF\\I\u001bKDQ\u0000E\u0014Q\u000fQ\u001eE\u0001V~\u0003G\u0015";
      j[21] = "~\u0014\u001c,=Tb\u000e\u001ep'@r\rUa StH\u000ev&MbH/k\"Dc";
      j[22] = ">2\u0004R\u0000P\"(\u0006\u000e\u001aD2+M\u001f\u001eL4.\u0017R\u001bH!,M\u0005";
      j[23] = "PME\u0004^bLWGXDv\\T\fICeZ\u0011QOXcVQE\u0004bbR]GX\u007frKKKDK";
      j[24] = "\rMml\u0019l\u0011Wo0\u0003x\u0001T$!\u0004k\u0007\u0011y'\u001fm\u000bQml)v\rSo#\u0005J\u0007K~+\u0005~";
      j[25] = "<B\u001b\u0013j\u0002 X\u0019Op\u00160[R^t\u001e6^\b\u0013y\u0007:\u001e;Qw\u00152\\\u000f";
      j[26] = "B\u0007\"AAsB\u00075\u001dM|XL5\u0003Mi_=gX\u001e)";
      j[27] = "V8%~\u0016\u001eV82\"\u001a\u0011Ls2<\u001a\u0004K\u0002`gHB";
      j[28] = "FT\u001b\u0004x~FT\fXtq\\\u001f\fFtd[n^\u0012%%";
      j[29] = "3%\b@bv3%\u001f\u001cny)n\u001f\u0002nl.\u001fMY6-";
      j[30] = "qxg3\b'qxpo\u0004(k3pq\u0004=lB\"%\\}";
      j[31] = "\u001e\u007f)GE~\u001e\u007f>\u001bIq\u00044>\u0005Id\u0003EhZ\u001a&";
      j[32] = "\"'\u0000\u0018\b?>=\u0002D\u0012+.>IU\u0016#(;\u0013\u0018\u001b:${\u0012B\u0013&>{.B\u001f'\u0018!\u000eZ\t";
      j[33] = "uB\u0004`l8uB\u0013<`7o\t\u0013\"`\"hxAy8h";
      j[34] = float.class;
      k[34] = "java/lang/Float";
      j[35] = "(,4-S7466qI#$5}`M+\"0'-ŗ";
      j[36] = "_\u000f\u0006\u0011OYT\u0000\u0017^2AG\u0007\u001e\u0017";
      j[37] = "@\tX%.K\\\u0013Zy4_L\u0010\u0011h0WJ\u0015K%5S_\u0017\u0011Ê";
      j[38] = "J\u001e\u0018\u00100fV\u0004\u001aL*rF\u0007Q].z@\u0002\u000b\u0010#cLB\u0019[#gP\u001e\u001a\u0010/|A\u0019\u0013[l^J\b\nR'";
      j[39] = "92\u0006.\u0017-\u0010\u000b\u001a4\u0015q\n\u001f\n7^`\r\f\fr\u0003f\u0016\n\u00002\u0017-1\u001b\u001d(\u0019m\u0005E";
      j[40] = "G'\nCPF[=\b\u001fJRK>C\u000eMAM{\u000e\u0002O^I;\tCGKK0\u001d\u0019K\\F&C.M^E4\u0003\tgKK0\u001d\u0019K\\F";
      j[41] = "\u0003m2\u001e<i\u001fw0B&}\u000ft{S\"u\tq!\u001e/l\u000513U/h\u0019m0\u001e#s\bj9U`Q\u0003{ \\+_\rk0W!n\u0015";
      j[42] = "3\f\u0011v:K3\f\u0006*6D)G\u000646Q.6S`o\u0012";
      j[43] = "\u0018\u0006<\nkn\u0018\u0006+Vga\u0002M+Hgt\u0005<z\u001212";
      j[44] = double.class;
      k[44] = "java/lang/Double";
      j[45] = "xy\u0011\u00181Dxy\u0006D=Kb2\u0006Z=^eCW\u0005e\u0015";
      j[46] = "\u001eD?j'W\u001eD(6+X\u0004\u000f((+M\u0003~ypz\u000e";
      j[47] = "<*57\u001147%$xr9\"#";
      j[48] = "\u0013dL\u0010\n\u0007\u0013d[L\u0006\b\t/[R\u0006\u001d\u000e^\n\tQY";
      j[49] = "ua!\u0006J!i{#ZP5yxhKT=\u007f}2\u0006Y$s=#^]:n`hF] m|4C\u0016\u0011lv(\\h5yx#\\";
      j[50] = "Z0;s\u0018dZ0,/\u0014k@{,1\u0014~G\n}hL;";
      j[51] = "@3)\u0018~\u0000@3>Dr\u000fZx>Zr\u001a]\to\u0005*]";
      j[52] = "`h>DiD`h)\u0018eKz#)\u0006e^}Ry^5\u001a";
      j[53] = "\u000e VV\u0002k\u000e A\n\u000ed\u0014kA\u0014\u000eq\u0013\u001a\u0011L^6";
      j[54] = ">6~84\"\b\u0013~8#~\u0004\u001cds#`\u0004\tc\u0002q>SB+";
      j[55] = "?+6\u000f~U#14SdA32\u007fB`I57%\u000fmP9w7DmT%+4\u000faO4,=D\"t?>6MiA254lcD%54";
      j[56] = ";k\u0001`D\u0002'q\u0003<^\u00167rH-Z\u001e1w\u0012`W\u0007=74;E\u001f1k./U\u001c\u0015I/";
      j[57] = "0PF#*9;_WlV 4_Q h0";
      j[58] = " ghe\"\u001b:0d\n5A-hg]d\u001dy7\u000b37[:mlnf[.";
      j[59] = "f\u0013'/rf;N4+Bz?\u001a8<\u0005jVB81;z?N,))\u0004f\u0013'/rf;N4+B";
      j[60] = "Y}E9\u0014C\u0006.Z9+\u0015\u000emk?O\u0007\u000e\u0011\u000eo\u0017\u0005_-[4M\u0005c";
      j[61] = "\u0004\u0013ko\u0011mHGwk(z\u0014\u0002p4DH@G-o\u0016\u001f\u0004\u001dw7Rc\u001d\u0014/9(";
      j[62] = "x\u007fB=>bj.G5\\=g#\u001f0\u000bj?tG`\\,l$\u0018eg7m)K";
      j[63] = "z4GA#(p>\u0018T[|vx\u001dL7N$:D\u0012[%fd\u0004U2)r|\u0016+9pz\u007f\u0014\u0010`\"di}";
      j[64] = "o\u0006\u000b\u0010J`$J\u0013\n!|9\u000b)\u000b]m=\r2\bF{TK\u0014\fXy=G\u0000\u0014J\u0007h\bW\u000eAd?\u0005\u000f\u0017!";
      j[65] = ").Ie\b\u00125;\u0004z7\u00045?!p\\\b5?yhO\f4(\u001aaT[eC";
      j[66] = ",0\u0005gr$l*\u000bc\u0010Ğ\u0011rI9i$x~]!{Z";
      j[67] = "+H(.nkzDp%\u001fњ\u0015F+-`+h\u001fj2n";
      j[68] = "@\u0017(\u00039\u0011\u0018\u0011dS\u0004B\u0018\u0019rVS\u0015FJ/:4\u001d\u001f\r'CvCC\u001b";
      j[69] = "|\u0005A\fj\u0001p\u0005SW\f\r*\\^\u0000e\u0001\u0013R^\u0010ag$QST|\u001b5XV\u0001\f";
      j[70] = "K~\u00166U\u0019\t J d\u0005\u00163\u0010(\b7A~I~d\t\u0016$Ls\u0016\u0004\u0012)\u0016O\u000e\u000fD3\u000b+\u001e\u001e\u001e)p$ZP\u00197\u0016=\u0016\u0012\u0000O";
      j[71] = "\u001ab\u001cv2\u0016\u0001&ZsO\b\nVB2.\u000f\u001e\u001cJ$&P\u0001`[-#\u0005q";
      j[72] = "N\u0017\u001b\u0001B\u001b\u0017E\u0005\u0017+EA\u0002\u001a\u001dGw\u0013@EE+F\u0016\u0017K\u000b\u0010\u001eL\u0017Jz";
      j[73] = "}q{\u0010\u007f\u0018g&w\u007fcNaz\u007f\u0013Q\u001d$\"$\u007flL\"fc\u001b|]x|\u0018Cy\u001d\u007fz{\u0014tEf\u001a";
      j[74] = "P\u001d>iS;\u0001\u0011fb\"inA3mZkUIybG\u0000\u0003\u001dfqI;\u000bWil\"";
      j[75] = "\u0000\u0014z\u0018~CE\u00157Z\u001a*?#[+@r\u0000\u0014z\u0018~CE\u00157Z";
      j[76] = "\u0005O\u000e\u0006HTTCV\r9Ԧ;\u0014]YE\u0014_\u0004L\u0003_o\u0007\u0001\f\u0004Y\fP\fT\u001d9";
      j[77] = "\u0003}\u001d\bj;^,\u001d\u001c\u000b9Wm\u0006\u0015g\u000b\u0001(ZB2\\S{\u000fK{ Br\n\u001e\u000b";
      j[78] = "_kz`#u\n'ep\u00126P>x`J#J.vw\u0012vL5be{zX-p\u001b{ Xlkgj)]9\u001b";
      j[79] = "\u007f>Pv|\u001ao/\nl\u0007\u0010t<\u000bfPC%hW\nm\u0011*-\u0014n}\u0000p7";
      j[80] = "\u000f|\u000e\u0006\rZ^pV\r|˩1qO\u0006\u0005\u001fX}[\u001e\u0017a";
      j[81] = "?\u000e\\,\u001e\u001b3\u000eNwx\u0003gTZ ?\u0013\u000eYM$A\rrHD!\u0014}?\u000e\\,\u001e\u001b3\u000eNwx";
      j[82] = "j' ]%Fz6zG^La%{M\t\u001f0p/!4M?4dE$\\e.";
      j[83] = "<tzx*mp f|\u0013z,ea#\u007fHx <x/\u001f<zf ic%s>.\u0013";
      j[84] = "\"6T`lP<&\u00176Q\u0001*$)z+\u0007-9\u0001f-\u001fG>_n`\u001f|f\u0005nan!\"\\~.^{g\u00189Q";
      j[85] = "@CoF\u0010>F\u0003t\u001d\u0017Q\u0005\u001e`K\u0019<yEp\u001a\u001f1\u001a\u0012}B\u0006Q";
      j[86] = "4\u0017hQN+iFhE/)`\u0007sLC\u001b7@(\u0012\u001fLp\u0018tOU0i\u0011,A/";
      j[87] = "u*E\typ|4V\f\u0015$h6I\u0013y\u0016<s\u0019E)Ay2\u0014\u0014dqd2\u0016\n\u0015";
      j[88] = "u\u0019\u001bv\u001e$m\fDzuŖ\u0012\u0014DkJup\f_)HNtJI&\u0004u,\u0010I'uro\u0010Yi\u001c~{\bK\u0017";
      j[89] = "?\u000e\u0004W}Rn\u0002\\\\\fű\u0001PB\u000f6WfXW\u000fw";
      j[90] = "\u0012.9Z!\u0016^z%^\u0018\u0001\u0002?\"\u0001t3Vz\u007fZ'd\u0012 %\u0002b\u0018\u000b)}\f\u0018";
      j[91] = "d[OE\u0013yy[M[b\"\u007fF\nrYu)#I\u001c^6$\u001f\u001cG\u00046\u0018";
      j[92] = "\u0006M\u0000\u00146\u000e\f\u0014\u001d\bX\n\u0017\u0017\u0004\u001e\u001f\u001a~H@O'HB\u001d\u001b\u0015't\u0006M\u0000\u00146\u000e\f\u0014\u001d\bX";
      j[93] = "38L=S\u0001\u007flP9j\u0016#)Wf\u0006$wl\n=[s(/\u000ex\u0015CrjJ?j";
      j[94] = "-Qgx/\"7\u0006k\u00173t1Zc{\u0001$|\u000b4\u0017<vrF\u007fs,g(\\\u0004qlp|K?)6p}:";
      j[95] = "~\u0006]\u0007R;&\u0000\u0011Woh&\b\u0007R8?x__>\u000fm$\n\u001a\u0005\u0015:(";
      j[96] = "QzEV&\u0017\u0016mE^MODz.B.AJ{R['\u0019D\u0001S\\*BT}JUrL.";
      j[97] = "PJ\u000bFh YT\u0018C\u0004tMV\u0007\\hF\u0019\u0013W\u000b5\u0011]I\u0000_~mD@XQ\u0004";
      j[98] = "\u001a30\u0000$:A1/\u0016M6\u00199*\u0005\u001ahCk~i.>\u001e&#X#%\u0000+";
      j[99] = "'9)m_`.':h34:%%w_\u0006n`u!\u000bQ*:\"tI-33zz3";
      j[100] = "!$\r\\0\u0004|y\u001eX\u0000\u0007w51Kd\u001b|IS_`\u001fo _Kx\r\u0011";
      j[101] = "R%N=tbGe\u000ff\fbWrQk[=\u000f'\r\u0007hhJ \u000eeps\b\"";
      j[102] = ">\u0012\u001f\u0012FO9\u0007E\u0001\"҂F\u0011A\u0007E\u001a<\u001b\u0018\u001aYt>W\u0006\u0019L\u000e4\u000e\u001b\u0005\"";
      j[103] = "IY\u0016K\u000bb\u0011\u0003\u0016Jz<B\u001f\u001f\u001d\u0016\u000e\u0014ZBEFYL\u0005\u0019\b\u0017hA\u001e\u0007\u0005z0E\nF\n\u0006!L\u000f\u0013z";
      j[104] = ")@z\u0003w\u00144Re\u0000\u0014\f=D~Ch\u001b*prDh\u00176Dd8n\u00164J#Q+N?\u0010\u001f\u0004kH2K|Sf\u0010++";
      j[105] = "\u0004-KS{7Y|KG\u001a5P=PNv\u0007\u0007\u007f\u0001\u0014%PQ\u007f[X nR{\rR\u001a";
      j[106] = "m6;+\\/wa7D@yq=?(r*4deDL~dd(8]wa1X";
      j[107] = "s< -v\u0012%l|-\r3Z\u000b\u0002\u001d\r\u0006w28*wP'n8";
      j[108] = "U4:C\u0004\u0011\u0000x%S5TVq6D5\u0012D49XVEIl 8";
      j[109] = "OVs'ys\u000fL}#\u001bχr\u0014?ybs\u001b\u0018+ap\r";
      j[110] = "rS>\u0000\u0010h*\t>\u0001a6y\u00157V\r\u0004+Xo\u0000a0r\u000f%\\P=i\u0011(1";
      j[111] = "I~@b\u0018\u0000\u001f.\u001cbc<`NaW'zI~@b\u0018\u0000\u001f.\u001cb";
      j[112] = "@UuD\u000b&\f\u0001i@21PDn\u001f^\u0003\u0004\u00013E\u000bTOFm\u001e\\=^_p\u00022";
      j[113] = "\u0005\u001ed\u001en!@[n\u00154XRGd\u0016c\u000f\u0005\u001a7L7X\u0005\u001f9\u0015n VCgBb";
      j[114] = "|]\u0000uZVlLZo!L\u007fVBdZ2/\u000b^d\u0011Ui\\EtY2";
      j[115] = "a\u001fvTfp{Hz;q*l\u0010yl w0D\u0015Z/qk\f$P%.~";
      j[116] = "t\u0011;@w<)@;T\u0016> \u0001 ]z\fwF{\u0003)[0\u001e'^l')\u0017\u007fP\u0016";
      j[117] = "=A\u0001\u0003\t4v\r\u0019\u0019b<kL8\u0012\u0006>mL\u000e\u0013\"4zZ\n\u000597aLcC\u001f3\u007fN\nO\u000b+m0";
      j[118] = "!\u0003\u000eF~!wSRF\u0005\u0003\u000636{N\u001f\u0002i\u0004Pa'4\u0013R\u0000='";
      j[119] = "TVjAB\r\b\u0010;\u0003Il\u0016\u0006e\u0017J\u0011\t\u0000\u0005C\u001d\u0014\u0017U5A[\u0007WU\u0005FYR\u000f\rf\u0011T\n\u0016m";
      j[120] = " `\u001c\r}q}1\u001c\u0019\u001cstp\u0007\u0010pA#7\\M%\u0016do\u0000\u0013fj}fX\u001d\u001c";
      j[121] = "Z}^\"d|\u000bq\u0006)\u0015Ĳd\"\\#nv[w\u0010<~";
      j[122] = "TTx?@\u007f]Jk:,+IHt%@\u0019\u001d\r$s\u0017NYWs&V2@^+(,";
      j[123] = "y%\u001a\u001a@!()B\u00111˰G{\u0018\b_!{~M\u0011A";
      j[124] = "Vq/m/$C1n6W$S&0;\u0000{\u000brhW3.Nto5+5\fv";
      j[125] = "6\"BUd\u0007q4TD\u0000DM3\fEg\u000679UX{h5uK[n\u0012?,VG\u0000";
      j[126] = "g\u001b9Nde6\u0017aE\u0015ѹYE\u007f\u0016/`>Mj\u0016n";
      j[127] = "\nf\u0003VG#\u0010g\u0000Uv=\u0001\rFNHaW0\u001eH\u00041";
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
               var12 = D(307884342912332L, 0L);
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
               var23 = D(307884342912332L, 0L);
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
               var23 = D(307884342912332L, 0L);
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
         if (var8 != 251 && var8 != 'B' && var8 != 211 && var8 != 'F') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'y') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 181) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 251) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'B') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 211) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_10B7E8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
