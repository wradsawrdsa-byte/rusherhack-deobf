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
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1676;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.system.Entities;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.local.LocalAccess;

public final class Module_78B2C1 extends Module implements Entities {
   public final BooleanSetting ƽ;
   private final BooleanSetting º;
   private final BooleanSetting Ĩ;
   private final BooleanSetting ϳ;
   private final BooleanSetting Ǻ;
   private final BooleanSetting ϓ;
   private final BooleanSetting Ǒ;
   private final BooleanSetting ƒ;
   private final BooleanSetting մ;
   private final BooleanSetting ҧ;
   private final BooleanSetting Ɵ;
   private final BooleanSetting ǐ;
   public static Module_78B2C1 ҹ;
   private final BooleanSetting ý;
   private final BooleanSetting ʋ;
   private final BooleanSetting ь;
   private final BooleanSetting ց;
   private final BooleanSetting ҥ;
   private final BooleanSetting c;
   private final BooleanSetting Ƕ;
   private final BooleanSetting ž;
   private final BooleanSetting ϴ;
   private final BooleanSetting Ԡ;
   private final BooleanSetting ң;
   public final NumberSetting<Float> ѓ;
   private final BooleanSetting Ŋ;
   private final BooleanSetting Я;
   private final BooleanSetting ʓ;
   private final BooleanSetting Ȉ;
   private final BooleanSetting Ѝ;
   private final BooleanSetting Ӄ;
   private final BooleanSetting ϼ;
   private final BooleanSetting ɺ;
   private final BooleanSetting Η;
   private final BooleanSetting Ώ;
   private final BooleanSetting Ě;
   private final BooleanSetting ш;
   private final BooleanSetting Ʋ;
   private final BooleanSetting Ǹ;
   private final BooleanSetting ɼ;
   private final BooleanSetting с;
   public final NumberSetting<Float> œ;
   private final BooleanSetting ќ;
   private final BooleanSetting J;
   private final BooleanSetting ƃ;
   private final BooleanSetting Ą;
   private final BooleanSetting Α;
   private final BooleanSetting պ;
   private final BooleanSetting ɧ;
   private final BooleanSetting ѭ;
   private final BooleanSetting ϰ;
   private final BooleanSetting ȁ;
   private final BooleanSetting ƅ;
   private final BooleanSetting i;
   public final NullSetting Л;
   private final BooleanSetting ө;
   private final BooleanSetting ÿ;
   private final BooleanSetting Ά;
   public final EnumSetting<Enum_AB6EC6> а;
   private final BooleanSetting υ;
   private final BooleanSetting Ͷ;
   private final NullSetting ն;
   private final BooleanSetting ʎ;
   private final BooleanSetting ŗ;
   private final BooleanSetting Ս;
   private final BooleanSetting Ċ;
   private static final long a = C_D10D50.a(1848297392547235460L, -2545294367029739442L, MethodHandles.lookup().lookupClass()).a(131263889632522L);
   private static final String[] b;
   private static final String[] e;
   private static final Map f = new HashMap(13);
   private static final long g;
   private static final Object[] j = new Object[88];
   private static final String[] k = new String[88];

   @Override
   public boolean isNeutralMob(class_1297 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_78B2C1.a J
      // 003: ldc2_w 126896425903454
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -1464804386475174253
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_0737C0.ʋ ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: aload 0
      // 019: ldc2_w -1461974298075972752
      // 01c: lload 2
      // 01d: pop2
      // 01e: pop2
      // 01f: checkcast net/minecraft/class_1297
      // 022: invokevirtual org/rusherhack/client/impl/Module_78B2C1.isHostileMob (Lnet/minecraft/class_1297;)Z
      // 025: aload 4
      // 027: ifnull 055
      // 02a: ifeq 051
      // 02d: goto 03d
      // 030: ldc2_w -1463181609948477345
      // 033: lload 2
      // 034: pop2
      // 035: pop2
      // 036: checkcast net/minecraft/class_151
      // 039: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03c: athrow
      // 03d: bipush 3
      // 03e: bipush 3
      // 03f: ixor
      // 040: bipush 1
      // 041: dup
      // 042: pop2
      // 043: ireturn
      // 044: ldc2_w -1463181609948477345
      // 047: lload 2
      // 048: pop2
      // 049: pop2
      // 04a: checkcast net/minecraft/class_151
      // 04d: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 050: athrow
      // 051: aload 0
      // 052: instanceof net/minecraft/class_1501
      // 055: aload 4
      // 057: ifnull 085
      // 05a: ifeq 081
      // 05d: goto 06d
      // 060: ldc2_w -1463181609948477345
      // 063: lload 2
      // 064: pop2
      // 065: pop2
      // 066: checkcast net/minecraft/class_151
      // 069: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06c: athrow
      // 06d: bipush 5
      // 06e: bipush 2
      // 06f: ishr
      // 070: dup
      // 071: dup
      // 072: pop2
      // 073: ireturn
      // 074: ldc2_w -1463181609948477345
      // 077: lload 2
      // 078: pop2
      // 079: pop2
      // 07a: checkcast net/minecraft/class_151
      // 07d: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 080: athrow
      // 081: aload 0
      // 082: instanceof net/minecraft/class_5354
      // 085: aload 4
      // 087: ifnull 109
      // 08a: ifne 0f5
      // 08d: goto 09d
      // 090: ldc2_w -1463181609948477345
      // 093: lload 2
      // 094: pop2
      // 095: pop2
      // 096: checkcast net/minecraft/class_151
      // 099: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09c: athrow
      // 09d: aload 0
      // 09e: instanceof net/minecraft/class_1628
      // 0a1: aload 4
      // 0a3: ifnull 109
      // 0a6: goto 0b6
      // 0a9: ldc2_w -1463181609948477345
      // 0ac: lload 2
      // 0ad: pop2
      // 0ae: pop2
      // 0af: checkcast net/minecraft/class_151
      // 0b2: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b5: athrow
      // 0b6: ifne 0f5
      // 0b9: goto 0c9
      // 0bc: ldc2_w -1463181609948477345
      // 0bf: lload 2
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: checkcast net/minecraft/class_151
      // 0c5: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c8: athrow
      // 0c9: aload 0
      // 0ca: instanceof net/minecraft/class_4836
      // 0cd: aload 4
      // 0cf: ifnull 10e
      // 0d2: goto 0e2
      // 0d5: ldc2_w -1463181609948477345
      // 0d8: lload 2
      // 0d9: pop2
      // 0da: pop2
      // 0db: checkcast net/minecraft/class_151
      // 0de: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e1: athrow
      // 0e2: ifeq 10a
      // 0e5: goto 0f5
      // 0e8: ldc2_w -1463181609948477345
      // 0eb: lload 2
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: checkcast net/minecraft/class_151
      // 0f1: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f4: athrow
      // 0f5: bipush 1
      // 0f6: dup
      // 0f7: dup
      // 0f8: pop2
      // 0f9: goto 109
      // 0fc: ldc2_w -1463181609948477345
      // 0ff: lload 2
      // 100: pop2
      // 101: pop2
      // 102: checkcast net/minecraft/class_151
      // 105: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 108: athrow
      // 109: ireturn
      // 10a: bipush 0
      // 10b: bipush 1
      // 10c: dup
      // 10d: pop2
      // 10e: ireturn
   }

   @Subscribe
   private void ŋ(EventPacket$Receive param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_78B2C1.a J
      // 003: ldc2_w 22789076954494
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 7173002732977200819
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_0737C0.ʋ ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w 7172658004439898926
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 021: dup
      // 022: astore 5
      // 024: aload 4
      // 026: ifnull 051
      // 029: instanceof net/minecraft/class_8143
      // 02c: ifeq 1c0
      // 02f: goto 03f
      // 032: ldc2_w 7174757313680932991
      // 035: lload 2
      // 036: pop2
      // 037: pop2
      // 038: checkcast net/minecraft/class_151
      // 03b: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03e: athrow
      // 03f: aload 5
      // 041: goto 051
      // 044: ldc2_w 7174757313680932991
      // 047: lload 2
      // 048: pop2
      // 049: pop2
      // 04a: checkcast net/minecraft/class_151
      // 04d: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 050: athrow
      // 051: checkcast net/minecraft/class_8143
      // 054: dup
      // 055: astore 0
      // 056: aload 4
      // 058: ifnull 0a3
      // 05b: ldc2_w 7172011484099346814
      // 05e: lload 2
      // 05f: pop2
      // 060: pop2
      // 061: invokevirtual net/minecraft/class_8143.comp_1267 ()I
      // 064: ldc2_w 7174480264807807854
      // 067: lload 2
      // 068: pop2
      // 069: pop2
      // 06a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 06d: ldc2_w 7172079125090668611
      // 070: lload 2
      // 071: pop2
      // 072: pop2
      // 073: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 076: ldc2_w 7173720727358698286
      // 079: lload 2
      // 07a: pop2
      // 07b: pop2
      // 07c: invokevirtual net/minecraft/class_1297.method_5628 ()I
      // 07f: if_icmpne 1c0
      // 082: goto 092
      // 085: ldc2_w 7174757313680932991
      // 088: lload 2
      // 089: pop2
      // 08a: pop2
      // 08b: checkcast net/minecraft/class_151
      // 08e: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 091: athrow
      // 092: aload 0
      // 093: goto 0a3
      // 096: ldc2_w 7174757313680932991
      // 099: lload 2
      // 09a: pop2
      // 09b: pop2
      // 09c: checkcast net/minecraft/class_151
      // 09f: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a2: athrow
      // 0a3: ldc2_w 7174480264807807854
      // 0a6: lload 2
      // 0a7: pop2
      // 0a8: pop2
      // 0a9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ac: ldc2_w 7172690781837888014
      // 0af: lload 2
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 0b5: ldc2_w 7172947650345315693
      // 0b8: lload 2
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: checkcast net/minecraft/class_1937
      // 0be: invokevirtual net/minecraft/class_8143.method_49071 (Lnet/minecraft/class_1937;)Lnet/minecraft/class_1282;
      // 0c1: dup
      // 0c2: astore 5
      // 0c4: aload 4
      // 0c6: ifnull 0df
      // 0c9: ifnonnull 0dd
      // 0cc: goto 0dc
      // 0cf: ldc2_w 7174757313680932991
      // 0d2: lload 2
      // 0d3: pop2
      // 0d4: pop2
      // 0d5: checkcast net/minecraft/class_151
      // 0d8: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0db: athrow
      // 0dc: return
      // 0dd: aload 5
      // 0df: ldc2_w 7173058898855421302
      // 0e2: lload 2
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: invokevirtual net/minecraft/class_1282.method_5529 ()Lnet/minecraft/class_1297;
      // 0e8: dup
      // 0e9: astore 5
      // 0eb: aload 4
      // 0ed: ifnull 118
      // 0f0: instanceof net/minecraft/class_5354
      // 0f3: ifeq 1c0
      // 0f6: goto 106
      // 0f9: ldc2_w 7174757313680932991
      // 0fc: lload 2
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: checkcast net/minecraft/class_151
      // 102: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 105: athrow
      // 106: aload 5
      // 108: goto 118
      // 10b: ldc2_w 7174757313680932991
      // 10e: lload 2
      // 10f: pop2
      // 110: pop2
      // 111: checkcast net/minecraft/class_151
      // 114: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 117: athrow
      // 118: checkcast net/minecraft/class_5354
      // 11b: dup
      // 11c: astore 0
      // 11d: aload 4
      // 11f: ifnull 160
      // 122: ldc2_w 7172785250253464077
      // 125: lload 2
      // 126: pop2
      // 127: pop2
      // 128: invokeinterface net/minecraft/class_5354.method_29511 ()Z 1
      // 12d: ifne 15f
      // 130: goto 140
      // 133: ldc2_w 7174757313680932991
      // 136: lload 2
      // 137: pop2
      // 138: pop2
      // 139: checkcast net/minecraft/class_151
      // 13c: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13f: athrow
      // 140: aload 0
      // 141: getstatic org/rusherhack/client/impl/Module_78B2C1.g J
      // 144: ldc2_w 7174628654558054122
      // 147: lload 2
      // 148: pop2
      // 149: pop2
      // 14a: invokeinterface net/minecraft/class_5354.method_75131 (J)V 3
      // 14f: goto 15f
      // 152: ldc2_w 7174757313680932991
      // 155: lload 2
      // 156: pop2
      // 157: pop2
      // 158: checkcast net/minecraft/class_151
      // 15b: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 15e: athrow
      // 15f: aload 0
      // 160: aload 4
      // 162: ifnull 194
      // 165: ldc2_w 7172383067485830744
      // 168: lload 2
      // 169: pop2
      // 16a: pop2
      // 16b: invokeinterface net/minecraft/class_5354.method_29508 ()Lnet/minecraft/class_10583; 1
      // 170: ifnonnull 1c0
      // 173: goto 183
      // 176: ldc2_w 7174757313680932991
      // 179: lload 2
      // 17a: pop2
      // 17b: pop2
      // 17c: checkcast net/minecraft/class_151
      // 17f: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 182: athrow
      // 183: aload 0
      // 184: goto 194
      // 187: ldc2_w 7174757313680932991
      // 18a: lload 2
      // 18b: pop2
      // 18c: pop2
      // 18d: checkcast net/minecraft/class_151
      // 190: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 193: athrow
      // 194: ldc2_w 7174480264807807854
      // 197: lload 2
      // 198: pop2
      // 199: pop2
      // 19a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 19d: ldc2_w 7172079125090668611
      // 1a0: lload 2
      // 1a1: pop2
      // 1a2: pop2
      // 1a3: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1a6: ldc2_w 7172587058448921003
      // 1a9: lload 2
      // 1aa: pop2
      // 1ab: pop2
      // 1ac: checkcast net/minecraft/class_10599
      // 1af: invokestatic net/minecraft/class_10583.method_73299 (Lnet/minecraft/class_10599;)Lnet/minecraft/class_10583;
      // 1b2: ldc2_w 7176353583930322255
      // 1b5: lload 2
      // 1b6: pop2
      // 1b7: pop2
      // 1b8: checkcast net/minecraft/class_10583
      // 1bb: invokeinterface net/minecraft/class_5354.method_29513 (Lnet/minecraft/class_10583;)V 2
      // 1c0: return
   }

   @Override
   public boolean isProjectileEntity(class_1297 var1) {
      return var1 instanceof class_1676;
   }

   @Override
   public boolean isVehicleEntity(class_1297 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_78B2C1.a J
      // 03: ldc2_w 44469709818889
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -9008145713739792444
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_0737C0.ʋ ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: instanceof net/minecraft/class_1688
      // 1b: aload 4
      // 1d: ifnull 73
      // 20: ifne 5f
      // 23: goto 33
      // 26: ldc2_w -9014263567825673976
      // 29: lload 2
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: instanceof net/minecraft/class_1690
      // 37: aload 4
      // 39: ifnull 78
      // 3c: goto 4c
      // 3f: ldc2_w -9014263567825673976
      // 42: lload 2
      // 43: pop2
      // 44: pop2
      // 45: checkcast net/minecraft/class_151
      // 48: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4b: athrow
      // 4c: ifeq 74
      // 4f: goto 5f
      // 52: ldc2_w -9014263567825673976
      // 55: lload 2
      // 56: pop2
      // 57: pop2
      // 58: checkcast net/minecraft/class_151
      // 5b: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5e: athrow
      // 5f: bipush 1
      // 60: dup
      // 61: dup
      // 62: pop2
      // 63: goto 73
      // 66: ldc2_w -9014263567825673976
      // 69: lload 2
      // 6a: pop2
      // 6b: pop2
      // 6c: checkcast net/minecraft/class_151
      // 6f: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 72: athrow
      // 73: ireturn
      // 74: bipush 0
      // 75: bipush 1
      // 76: dup
      // 77: pop2
      // 78: ireturn
   }

   @Override
   public boolean isPassiveMob(class_1297 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_78B2C1.a J
      // 003: ldc2_w 27379556588327
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -3039204464018085654
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_0737C0.ʋ ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: aload 0
      // 019: ldc2_w -3040090756049861367
      // 01c: lload 2
      // 01d: pop2
      // 01e: pop2
      // 01f: checkcast net/minecraft/class_1297
      // 022: invokevirtual org/rusherhack/client/impl/Module_78B2C1.isHostileMob (Lnet/minecraft/class_1297;)Z
      // 025: aload 4
      // 027: ifnull 055
      // 02a: ifeq 051
      // 02d: goto 03d
      // 030: ldc2_w -3041944481831176666
      // 033: lload 2
      // 034: pop2
      // 035: pop2
      // 036: checkcast net/minecraft/class_151
      // 039: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03c: athrow
      // 03d: bipush 2
      // 03e: bipush 5
      // 03f: iand
      // 040: bipush 1
      // 041: dup
      // 042: pop2
      // 043: ireturn
      // 044: ldc2_w -3041944481831176666
      // 047: lload 2
      // 048: pop2
      // 049: pop2
      // 04a: checkcast net/minecraft/class_151
      // 04d: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 050: athrow
      // 051: aload 0
      // 052: instanceof net/minecraft/class_1501
      // 055: aload 4
      // 057: ifnull 085
      // 05a: ifeq 081
      // 05d: goto 06d
      // 060: ldc2_w -3041944481831176666
      // 063: lload 2
      // 064: pop2
      // 065: pop2
      // 066: checkcast net/minecraft/class_151
      // 069: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06c: athrow
      // 06d: bipush 3
      // 06e: bipush 3
      // 06f: ixor
      // 070: bipush 1
      // 071: dup
      // 072: pop2
      // 073: ireturn
      // 074: ldc2_w -3041944481831176666
      // 077: lload 2
      // 078: pop2
      // 079: pop2
      // 07a: checkcast net/minecraft/class_151
      // 07d: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 080: athrow
      // 081: aload 0
      // 082: instanceof net/minecraft/class_1429
      // 085: aload 4
      // 087: ifnull 18d
      // 08a: ifne 179
      // 08d: goto 09d
      // 090: ldc2_w -3041944481831176666
      // 093: lload 2
      // 094: pop2
      // 095: pop2
      // 096: checkcast net/minecraft/class_151
      // 099: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09c: athrow
      // 09d: aload 0
      // 09e: instanceof net/minecraft/class_1480
      // 0a1: aload 4
      // 0a3: ifnull 18d
      // 0a6: goto 0b6
      // 0a9: ldc2_w -3041944481831176666
      // 0ac: lload 2
      // 0ad: pop2
      // 0ae: pop2
      // 0af: checkcast net/minecraft/class_151
      // 0b2: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b5: athrow
      // 0b6: ifne 179
      // 0b9: goto 0c9
      // 0bc: ldc2_w -3041944481831176666
      // 0bf: lload 2
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: checkcast net/minecraft/class_151
      // 0c5: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c8: athrow
      // 0c9: aload 0
      // 0ca: instanceof net/minecraft/class_9866
      // 0cd: aload 4
      // 0cf: ifnull 18d
      // 0d2: goto 0e2
      // 0d5: ldc2_w -3041944481831176666
      // 0d8: lload 2
      // 0d9: pop2
      // 0da: pop2
      // 0db: checkcast net/minecraft/class_151
      // 0de: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e1: athrow
      // 0e2: ifne 179
      // 0e5: goto 0f5
      // 0e8: ldc2_w -3041944481831176666
      // 0eb: lload 2
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: checkcast net/minecraft/class_151
      // 0f1: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f4: athrow
      // 0f5: aload 0
      // 0f6: instanceof net/minecraft/class_3988
      // 0f9: aload 4
      // 0fb: ifnull 18d
      // 0fe: goto 10e
      // 101: ldc2_w -3041944481831176666
      // 104: lload 2
      // 105: pop2
      // 106: pop2
      // 107: checkcast net/minecraft/class_151
      // 10a: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10d: athrow
      // 10e: ifne 179
      // 111: goto 121
      // 114: ldc2_w -3041944481831176666
      // 117: lload 2
      // 118: pop2
      // 119: pop2
      // 11a: checkcast net/minecraft/class_151
      // 11d: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 120: athrow
      // 121: aload 0
      // 122: instanceof net/minecraft/class_7298
      // 125: aload 4
      // 127: ifnull 18d
      // 12a: goto 13a
      // 12d: ldc2_w -3041944481831176666
      // 130: lload 2
      // 131: pop2
      // 132: pop2
      // 133: checkcast net/minecraft/class_151
      // 136: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 139: athrow
      // 13a: ifne 179
      // 13d: goto 14d
      // 140: ldc2_w -3041944481831176666
      // 143: lload 2
      // 144: pop2
      // 145: pop2
      // 146: checkcast net/minecraft/class_151
      // 149: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14c: athrow
      // 14d: aload 0
      // 14e: instanceof net/minecraft/class_1420
      // 151: aload 4
      // 153: ifnull 192
      // 156: goto 166
      // 159: ldc2_w -3041944481831176666
      // 15c: lload 2
      // 15d: pop2
      // 15e: pop2
      // 15f: checkcast net/minecraft/class_151
      // 162: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 165: athrow
      // 166: ifeq 18e
      // 169: goto 179
      // 16c: ldc2_w -3041944481831176666
      // 16f: lload 2
      // 170: pop2
      // 171: pop2
      // 172: checkcast net/minecraft/class_151
      // 175: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 178: athrow
      // 179: bipush 1
      // 17a: dup
      // 17b: dup
      // 17c: pop2
      // 17d: goto 18d
      // 180: ldc2_w -3041944481831176666
      // 183: lload 2
      // 184: pop2
      // 185: pop2
      // 186: checkcast net/minecraft/class_151
      // 189: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 18c: athrow
      // 18d: ireturn
      // 18e: bipush 0
      // 18f: bipush 1
      // 190: dup
      // 191: pop2
      // 192: ireturn
   }

   @Override
   public boolean isHostileMob(class_1297 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_78B2C1.a J
      // 003: ldc2_w 67540519133639
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -1210705035781762550
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_0737C0.ʋ ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: instanceof net/minecraft/class_1628
      // 01b: aload 4
      // 01d: ifnull 077
      // 020: ifeq 073
      // 023: goto 033
      // 026: ldc2_w -1213453918543672122
      // 029: lload 2
      // 02a: pop2
      // 02b: pop2
      // 02c: checkcast net/minecraft/class_151
      // 02f: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 032: athrow
      // 033: aload 0
      // 034: checkcast net/minecraft/class_1628
      // 037: dup
      // 038: astore 5
      // 03a: ldc2_w -1211497181552178175
      // 03d: lload 2
      // 03e: pop2
      // 03f: pop2
      // 040: invokevirtual net/minecraft/class_1297.method_5718 ()F
      // 043: ldc_w 0.5
      // 046: fcmpg
      // 047: aload 4
      // 049: ifnull 077
      // 04c: ifge 073
      // 04f: goto 05f
      // 052: ldc2_w -1213453918543672122
      // 055: lload 2
      // 056: pop2
      // 057: pop2
      // 058: checkcast net/minecraft/class_151
      // 05b: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05e: athrow
      // 05f: bipush 5
      // 060: bipush 2
      // 061: ishr
      // 062: dup
      // 063: dup
      // 064: pop2
      // 065: ireturn
      // 066: ldc2_w -1213453918543672122
      // 069: lload 2
      // 06a: pop2
      // 06b: pop2
      // 06c: checkcast net/minecraft/class_151
      // 06f: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 072: athrow
      // 073: aload 0
      // 074: instanceof net/minecraft/class_4836
      // 077: aload 4
      // 079: ifnull 115
      // 07c: ifeq 111
      // 07f: goto 08f
      // 082: ldc2_w -1213453918543672122
      // 085: lload 2
      // 086: pop2
      // 087: pop2
      // 088: checkcast net/minecraft/class_151
      // 08b: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08e: athrow
      // 08f: aload 0
      // 090: checkcast net/minecraft/class_4836
      // 093: dup
      // 094: astore 5
      // 096: ldc2_w -1212297256060304190
      // 099: lload 2
      // 09a: pop2
      // 09b: pop2
      // 09c: invokevirtual net/minecraft/class_4836.method_6109 ()Z
      // 09f: aload 4
      // 0a1: ifnull 115
      // 0a4: ifne 111
      // 0a7: goto 0b7
      // 0aa: ldc2_w -1213453918543672122
      // 0ad: lload 2
      // 0ae: pop2
      // 0af: pop2
      // 0b0: checkcast net/minecraft/class_151
      // 0b3: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b6: athrow
      // 0b7: ldc2_w -1213168017742235689
      // 0ba: lload 2
      // 0bb: pop2
      // 0bc: pop2
      // 0bd: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0c0: ldc2_w -1211048134009512710
      // 0c3: lload 2
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0c9: ldc2_w -1211292168393589442
      // 0cc: lload 2
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: checkcast net/minecraft/class_1309
      // 0d2: invokestatic net/minecraft/class_4838.method_63665 (Lnet/minecraft/class_1309;)Z
      // 0d5: aload 4
      // 0d7: ifnull 115
      // 0da: goto 0ea
      // 0dd: ldc2_w -1213453918543672122
      // 0e0: lload 2
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: checkcast net/minecraft/class_151
      // 0e6: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e9: athrow
      // 0ea: ifne 111
      // 0ed: goto 0fd
      // 0f0: ldc2_w -1213453918543672122
      // 0f3: lload 2
      // 0f4: pop2
      // 0f5: pop2
      // 0f6: checkcast net/minecraft/class_151
      // 0f9: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fc: athrow
      // 0fd: bipush 2
      // 0fe: bipush 3
      // 0ff: ixor
      // 100: dup
      // 101: dup
      // 102: pop2
      // 103: ireturn
      // 104: ldc2_w -1213453918543672122
      // 107: lload 2
      // 108: pop2
      // 109: pop2
      // 10a: checkcast net/minecraft/class_151
      // 10d: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 110: athrow
      // 111: aload 0
      // 112: instanceof net/minecraft/class_5354
      // 115: aload 4
      // 117: ifnull 27f
      // 11a: ifeq 27b
      // 11d: goto 12d
      // 120: ldc2_w -1213453918543672122
      // 123: lload 2
      // 124: pop2
      // 125: pop2
      // 126: checkcast net/minecraft/class_151
      // 129: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12c: athrow
      // 12d: aload 0
      // 12e: checkcast net/minecraft/class_5354
      // 131: astore 5
      // 133: ldc2_w -1213168017742235689
      // 136: lload 2
      // 137: pop2
      // 138: pop2
      // 139: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 13c: ldc2_w -1211048134009512710
      // 13f: lload 2
      // 140: pop2
      // 141: pop2
      // 142: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 145: ldc2_w -1213660765716698510
      // 148: lload 2
      // 149: pop2
      // 14a: pop2
      // 14b: invokevirtual net/minecraft/class_1657.method_33190 ()Z
      // 14e: aload 4
      // 150: ifnull 193
      // 153: ifne 17a
      // 156: goto 166
      // 159: ldc2_w -1213453918543672122
      // 15c: lload 2
      // 15d: pop2
      // 15e: pop2
      // 15f: checkcast net/minecraft/class_151
      // 162: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 165: athrow
      // 166: bipush 3
      // 167: bipush 4
      // 168: iand
      // 169: bipush 1
      // 16a: dup
      // 16b: pop2
      // 16c: ireturn
      // 16d: ldc2_w -1213453918543672122
      // 170: lload 2
      // 171: pop2
      // 172: pop2
      // 173: checkcast net/minecraft/class_151
      // 176: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 179: athrow
      // 17a: aload 0
      // 17b: aload 4
      // 17d: ifnull 197
      // 180: instanceof net/minecraft/class_1493
      // 183: goto 193
      // 186: ldc2_w -1213453918543672122
      // 189: lload 2
      // 18a: pop2
      // 18b: pop2
      // 18c: checkcast net/minecraft/class_151
      // 18f: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 192: athrow
      // 193: ifeq 21a
      // 196: aload 0
      // 197: checkcast net/minecraft/class_1493
      // 19a: dup
      // 19b: astore 6
      // 19d: aload 4
      // 19f: ifnull 21c
      // 1a2: ldc2_w -1213168017742235689
      // 1a5: lload 2
      // 1a6: pop2
      // 1a7: pop2
      // 1a8: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1ab: ldc2_w -1211048134009512710
      // 1ae: lload 2
      // 1af: pop2
      // 1b0: pop2
      // 1b1: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1b4: ldc2_w -1213353962054371553
      // 1b7: lload 2
      // 1b8: pop2
      // 1b9: pop2
      // 1ba: checkcast net/minecraft/class_1309
      // 1bd: invokevirtual net/minecraft/class_1321.method_6171 (Lnet/minecraft/class_1309;)Z
      // 1c0: ifeq 21a
      // 1c3: goto 1d3
      // 1c6: ldc2_w -1213453918543672122
      // 1c9: lload 2
      // 1ca: pop2
      // 1cb: pop2
      // 1cc: checkcast net/minecraft/class_151
      // 1cf: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1d2: athrow
      // 1d3: aload 6
      // 1d5: aload 4
      // 1d7: ifnull 21c
      // 1da: goto 1ea
      // 1dd: ldc2_w -1213453918543672122
      // 1e0: lload 2
      // 1e1: pop2
      // 1e2: pop2
      // 1e3: checkcast net/minecraft/class_151
      // 1e6: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e9: athrow
      // 1ea: ldc2_w -1212406014465075223
      // 1ed: lload 2
      // 1ee: pop2
      // 1ef: pop2
      // 1f0: invokevirtual net/minecraft/class_1321.method_6181 ()Z
      // 1f3: ifeq 21a
      // 1f6: goto 206
      // 1f9: ldc2_w -1213453918543672122
      // 1fc: lload 2
      // 1fd: pop2
      // 1fe: pop2
      // 1ff: checkcast net/minecraft/class_151
      // 202: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 205: athrow
      // 206: bipush 2
      // 207: bipush 5
      // 208: iand
      // 209: bipush 1
      // 20a: dup
      // 20b: pop2
      // 20c: ireturn
      // 20d: ldc2_w -1213453918543672122
      // 210: lload 2
      // 211: pop2
      // 212: pop2
      // 213: checkcast net/minecraft/class_151
      // 216: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 219: athrow
      // 21a: aload 5
      // 21c: ldc2_w -1211391667396644127
      // 21f: lload 2
      // 220: pop2
      // 221: pop2
      // 222: invokeinterface net/minecraft/class_5354.method_29508 ()Lnet/minecraft/class_10583; 1
      // 227: aload 4
      // 229: ifnull 25c
      // 22c: ifnull 27b
      // 22f: goto 23f
      // 232: ldc2_w -1213453918543672122
      // 235: lload 2
      // 236: pop2
      // 237: pop2
      // 238: checkcast net/minecraft/class_151
      // 23b: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 23e: athrow
      // 23f: aload 5
      // 241: ldc2_w -1211391667396644127
      // 244: lload 2
      // 245: pop2
      // 246: pop2
      // 247: invokeinterface net/minecraft/class_5354.method_29508 ()Lnet/minecraft/class_10583; 1
      // 24c: goto 25c
      // 24f: ldc2_w -1213453918543672122
      // 252: lload 2
      // 253: pop2
      // 254: pop2
      // 255: checkcast net/minecraft/class_151
      // 258: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 25b: athrow
      // 25c: ldc2_w -1213168017742235689
      // 25f: lload 2
      // 260: pop2
      // 261: pop2
      // 262: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 265: ldc2_w -1211048134009512710
      // 268: lload 2
      // 269: pop2
      // 26a: pop2
      // 26b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 26e: ldc2_w -1211021897005055567
      // 271: lload 2
      // 272: pop2
      // 273: pop2
      // 274: checkcast net/minecraft/class_10599
      // 277: invokevirtual net/minecraft/class_10583.method_66256 (Lnet/minecraft/class_10599;)Z
      // 27a: ireturn
      // 27b: aload 0
      // 27c: instanceof net/minecraft/class_1308
      // 27f: aload 4
      // 281: ifnull 2d7
      // 284: ifeq 2d3
      // 287: goto 297
      // 28a: ldc2_w -1213453918543672122
      // 28d: lload 2
      // 28e: pop2
      // 28f: pop2
      // 290: checkcast net/minecraft/class_151
      // 293: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 296: athrow
      // 297: aload 0
      // 298: checkcast net/minecraft/class_1308
      // 29b: dup
      // 29c: astore 5
      // 29e: ldc2_w -1213374875843020366
      // 2a1: lload 2
      // 2a2: pop2
      // 2a3: pop2
      // 2a4: invokevirtual net/minecraft/class_1308.method_6510 ()Z
      // 2a7: aload 4
      // 2a9: ifnull 2d7
      // 2ac: ifeq 2d3
      // 2af: goto 2bf
      // 2b2: ldc2_w -1213453918543672122
      // 2b5: lload 2
      // 2b6: pop2
      // 2b7: pop2
      // 2b8: checkcast net/minecraft/class_151
      // 2bb: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2be: athrow
      // 2bf: bipush 3
      // 2c0: bipush 1
      // 2c1: ishr
      // 2c2: dup
      // 2c3: dup
      // 2c4: pop2
      // 2c5: ireturn
      // 2c6: ldc2_w -1213453918543672122
      // 2c9: lload 2
      // 2ca: pop2
      // 2cb: pop2
      // 2cc: checkcast net/minecraft/class_151
      // 2cf: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2d2: athrow
      // 2d3: aload 0
      // 2d4: instanceof net/minecraft/class_1569
      // 2d7: ireturn
   }

   public Module_78B2C1() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_78B2C1.a J
      // 003: ldc2_w 129599715909266
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: dup
      // 00a: dup2
      // 00b: dup2
      // 00c: dup2
      // 00d: dup2
      // 00e: dup2
      // 00f: dup2
      // 010: dup2
      // 011: dup2
      // 012: dup2
      // 013: dup2
      // 014: dup2
      // 015: dup2
      // 016: dup2
      // 017: dup2
      // 018: dup2
      // 019: dup2
      // 01a: dup2
      // 01b: dup2
      // 01c: dup2
      // 01d: dup2
      // 01e: dup2
      // 01f: dup2
      // 020: dup2
      // 021: dup2
      // 022: dup2
      // 023: sipush 4478
      // 026: ldc2_w 5017008979118317849
      // 029: lload 1
      // 02a: lxor
      // 02b: pop2
      // 02c: pop
      // 02d: ldc_w "Entities"
      // 030: sipush 4735
      // 033: ldc2_w 8546917843621667420
      // 036: lload 1
      // 037: lxor
      // 038: pop2
      // 039: pop
      // 03a: ldc_w "Control entity preferences"
      // 03d: ldc2_w -3424034884415322229
      // 040: lload 1
      // 041: pop2
      // 042: pop2
      // 043: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.CLIENT Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 046: invokespecial org/rusherhack/client/api/feature/module/Module.<init> (Ljava/lang/String;Ljava/lang/String;Lorg/rusherhack/client/api/feature/module/ModuleCategory;)V
      // 049: new org/rusherhack/core/setting/BooleanSetting
      // 04c: aload 0
      // 04d: dup_x2
      // 04e: dup
      // 04f: pop2
      // 050: dup
      // 051: sipush 14067
      // 054: ldc2_w 1781949710706263798
      // 057: lload 1
      // 058: lxor
      // 059: pop2
      // 05a: pop
      // 05b: ldc_w "Passives"
      // 05e: ldc2_w -3424146115705304710
      // 061: lload 1
      // 062: pop2
      // 063: pop2
      // 064: checkcast java/lang/String
      // 067: bipush 3
      // 068: bipush 5
      // 069: iand
      // 06a: dup
      // 06b: dup
      // 06c: pop2
      // 06d: ldc2_w -3424301916708892102
      // 070: lload 1
      // 071: pop2
      // 072: pop2
      // 073: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 076: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 079: putfield org/rusherhack/client/impl/Module_78B2C1.ϴ Lorg/rusherhack/core/setting/BooleanSetting;
      // 07c: new org/rusherhack/core/setting/BooleanSetting
      // 07f: aload 0
      // 080: dup
      // 081: pop2
      // 082: dup
      // 083: sipush 13110
      // 086: ldc2_w 7572419492089512763
      // 089: lload 1
      // 08a: lxor
      // 08b: pop2
      // 08c: pop
      // 08d: ldc_w "Allays"
      // 090: ldc2_w -3424762437690451268
      // 093: lload 1
      // 094: pop2
      // 095: pop2
      // 096: checkcast java/lang/String
      // 099: bipush 5
      // 09a: bipush 2
      // 09b: ishr
      // 09c: dup
      // 09d: dup
      // 09e: pop2
      // 09f: ldc2_w -3424301916708892102
      // 0a2: lload 1
      // 0a3: pop2
      // 0a4: pop2
      // 0a5: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0a8: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0ab: putfield org/rusherhack/client/impl/Module_78B2C1.ɼ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0ae: new org/rusherhack/core/setting/BooleanSetting
      // 0b1: aload 0
      // 0b2: dup
      // 0b3: pop2
      // 0b4: dup
      // 0b5: sipush 5389
      // 0b8: ldc2_w 2943776528488916285
      // 0bb: lload 1
      // 0bc: lxor
      // 0bd: pop2
      // 0be: pop
      // 0bf: ldc_w "Axolotls"
      // 0c2: ldc2_w -3424146115705304710
      // 0c5: lload 1
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: checkcast java/lang/String
      // 0cb: bipush 5
      // 0cc: bipush 2
      // 0cd: ishr
      // 0ce: dup
      // 0cf: dup
      // 0d0: pop2
      // 0d1: ldc2_w -3424301916708892102
      // 0d4: lload 1
      // 0d5: pop2
      // 0d6: pop2
      // 0d7: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0da: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0dd: putfield org/rusherhack/client/impl/Module_78B2C1.ϰ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0e0: new org/rusherhack/core/setting/BooleanSetting
      // 0e3: aload 0
      // 0e4: dup
      // 0e5: pop2
      // 0e6: dup
      // 0e7: sipush 15428
      // 0ea: ldc2_w 4559369665544768610
      // 0ed: lload 1
      // 0ee: lxor
      // 0ef: pop2
      // 0f0: pop
      // 0f1: ldc_w "Bats"
      // 0f4: ldc2_w -3424762437690451268
      // 0f7: lload 1
      // 0f8: pop2
      // 0f9: pop2
      // 0fa: checkcast java/lang/String
      // 0fd: bipush 3
      // 0fe: bipush 5
      // 0ff: iand
      // 100: dup
      // 101: dup
      // 102: pop2
      // 103: ldc2_w -3424301916708892102
      // 106: lload 1
      // 107: pop2
      // 108: pop2
      // 109: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 10c: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 10f: putfield org/rusherhack/client/impl/Module_78B2C1.ϳ Lorg/rusherhack/core/setting/BooleanSetting;
      // 112: new org/rusherhack/core/setting/BooleanSetting
      // 115: aload 0
      // 116: dup
      // 117: pop2
      // 118: dup
      // 119: sipush 28080
      // 11c: ldc2_w 8721176148137254329
      // 11f: lload 1
      // 120: lxor
      // 121: pop2
      // 122: pop
      // 123: ldc_w "Camels"
      // 126: ldc2_w -3424146115705304710
      // 129: lload 1
      // 12a: pop2
      // 12b: pop2
      // 12c: checkcast java/lang/String
      // 12f: bipush 3
      // 130: bipush 1
      // 131: ishr
      // 132: dup
      // 133: dup
      // 134: pop2
      // 135: ldc2_w -3424301916708892102
      // 138: lload 1
      // 139: pop2
      // 13a: pop2
      // 13b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 13e: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 141: putfield org/rusherhack/client/impl/Module_78B2C1.υ Lorg/rusherhack/core/setting/BooleanSetting;
      // 144: new org/rusherhack/core/setting/BooleanSetting
      // 147: aload 0
      // 148: dup
      // 149: pop2
      // 14a: dup
      // 14b: sipush 29013
      // 14e: ldc2_w 6035854574648230229
      // 151: lload 1
      // 152: lxor
      // 153: pop2
      // 154: pop
      // 155: ldc_w "Chickens"
      // 158: ldc2_w -3424762437690451268
      // 15b: lload 1
      // 15c: pop2
      // 15d: pop2
      // 15e: checkcast java/lang/String
      // 161: bipush 5
      // 162: bipush 2
      // 163: ishr
      // 164: dup
      // 165: dup
      // 166: pop2
      // 167: ldc2_w -3424301916708892102
      // 16a: lload 1
      // 16b: pop2
      // 16c: pop2
      // 16d: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 170: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 173: putfield org/rusherhack/client/impl/Module_78B2C1.ƃ Lorg/rusherhack/core/setting/BooleanSetting;
      // 176: new org/rusherhack/core/setting/BooleanSetting
      // 179: aload 0
      // 17a: dup
      // 17b: pop2
      // 17c: dup
      // 17d: sipush 6665
      // 180: ldc2_w 3586675113156635152
      // 183: lload 1
      // 184: lxor
      // 185: pop2
      // 186: pop
      // 187: ldc_w "Cows"
      // 18a: ldc2_w -3424146115705304710
      // 18d: lload 1
      // 18e: pop2
      // 18f: pop2
      // 190: checkcast java/lang/String
      // 193: bipush 2
      // 194: bipush 3
      // 195: ixor
      // 196: dup
      // 197: dup
      // 198: pop2
      // 199: ldc2_w -3424301916708892102
      // 19c: lload 1
      // 19d: pop2
      // 19e: pop2
      // 19f: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1a2: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 1a5: putfield org/rusherhack/client/impl/Module_78B2C1.ƒ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1a8: new org/rusherhack/core/setting/BooleanSetting
      // 1ab: aload 0
      // 1ac: dup
      // 1ad: pop2
      // 1ae: dup
      // 1af: sipush 5858
      // 1b2: ldc2_w 942875236313097950
      // 1b5: lload 1
      // 1b6: lxor
      // 1b7: pop2
      // 1b8: pop
      // 1b9: ldc_w "z!D+O"
      // 1bc: ldc2_w -3424762437690451268
      // 1bf: lload 1
      // 1c0: pop2
      // 1c1: pop2
      // 1c2: checkcast java/lang/String
      // 1c5: bipush 4
      // 1c6: bipush 5
      // 1c7: ixor
      // 1c8: dup
      // 1c9: dup
      // 1ca: pop2
      // 1cb: ldc2_w -3424301916708892102
      // 1ce: lload 1
      // 1cf: pop2
      // 1d0: pop2
      // 1d1: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1d4: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 1d7: putfield org/rusherhack/client/impl/Module_78B2C1.Ȉ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1da: new org/rusherhack/core/setting/BooleanSetting
      // 1dd: aload 0
      // 1de: dup
      // 1df: pop2
      // 1e0: dup
      // 1e1: sipush 29125
      // 1e4: ldc2_w 7770875528608907755
      // 1e7: lload 1
      // 1e8: lxor
      // 1e9: pop2
      // 1ea: pop
      // 1eb: ldc_w "n.D!N9R"
      // 1ee: ldc2_w -3424146115705304710
      // 1f1: lload 1
      // 1f2: pop2
      // 1f3: pop2
      // 1f4: checkcast java/lang/String
      // 1f7: bipush 3
      // 1f8: bipush 1
      // 1f9: ishr
      // 1fa: dup
      // 1fb: dup
      // 1fc: pop2
      // 1fd: ldc2_w -3424301916708892102
      // 200: lload 1
      // 201: pop2
      // 202: pop2
      // 203: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 206: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 209: putfield org/rusherhack/client/impl/Module_78B2C1.ց Lorg/rusherhack/core/setting/BooleanSetting;
      // 20c: new org/rusherhack/core/setting/BooleanSetting
      // 20f: aload 0
      // 210: dup
      // 211: pop2
      // 212: dup
      // 213: sipush 5155
      // 216: ldc2_w 40207775446819895
      // 219: lload 1
      // 21a: lxor
      // 21b: pop2
      // 21c: pop
      // 21d: ldc_w "Pandas"
      // 220: ldc2_w -3424762437690451268
      // 223: lload 1
      // 224: pop2
      // 225: pop2
      // 226: checkcast java/lang/String
      // 229: bipush 3
      // 22a: bipush 1
      // 22b: ishr
      // 22c: dup
      // 22d: dup
      // 22e: pop2
      // 22f: ldc2_w -3424301916708892102
      // 232: lload 1
      // 233: pop2
      // 234: pop2
      // 235: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 238: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 23b: putfield org/rusherhack/client/impl/Module_78B2C1.Ս Lorg/rusherhack/core/setting/BooleanSetting;
      // 23e: new org/rusherhack/core/setting/BooleanSetting
      // 241: aload 0
      // 242: dup
      // 243: pop2
      // 244: dup
      // 245: sipush 24902
      // 248: ldc2_w 8857940008955285875
      // 24b: lload 1
      // 24c: lxor
      // 24d: pop2
      // 24e: pop
      // 24f: ldc_w "Pigs"
      // 252: ldc2_w -3424146115705304710
      // 255: lload 1
      // 256: pop2
      // 257: pop2
      // 258: checkcast java/lang/String
      // 25b: bipush 5
      // 25c: bipush 2
      // 25d: ishr
      // 25e: dup
      // 25f: dup
      // 260: pop2
      // 261: ldc2_w -3424301916708892102
      // 264: lload 1
      // 265: pop2
      // 266: pop2
      // 267: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 26a: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 26d: putfield org/rusherhack/client/impl/Module_78B2C1.Α Lorg/rusherhack/core/setting/BooleanSetting;
      // 270: new org/rusherhack/core/setting/BooleanSetting
      // 273: aload 0
      // 274: dup
      // 275: pop2
      // 276: dup
      // 277: sipush 23887
      // 27a: ldc2_w 5417768246805179747
      // 27d: lload 1
      // 27e: lxor
      // 27f: pop2
      // 280: pop
      // 281: ldc_w "n/^,U:O"
      // 284: ldc2_w -3424762437690451268
      // 287: lload 1
      // 288: pop2
      // 289: pop2
      // 28a: checkcast java/lang/String
      // 28d: bipush 3
      // 28e: bipush 5
      // 28f: iand
      // 290: dup
      // 291: dup
      // 292: pop2
      // 293: ldc2_w -3424301916708892102
      // 296: lload 1
      // 297: pop2
      // 298: pop2
      // 299: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 29c: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 29f: putfield org/rusherhack/client/impl/Module_78B2C1.º Lorg/rusherhack/core/setting/BooleanSetting;
      // 2a2: new org/rusherhack/core/setting/BooleanSetting
      // 2a5: aload 0
      // 2a6: dup
      // 2a7: pop2
      // 2a8: dup
      // 2a9: sipush 30098
      // 2ac: ldc2_w 5066564879570437526
      // 2af: lload 1
      // 2b0: lxor
      // 2b1: pop2
      // 2b2: pop
      // 2b3: ldc_w "r%D(Q"
      // 2b6: ldc2_w -3424146115705304710
      // 2b9: lload 1
      // 2ba: pop2
      // 2bb: pop2
      // 2bc: checkcast java/lang/String
      // 2bf: bipush 2
      // 2c0: bipush 3
      // 2c1: ixor
      // 2c2: dup
      // 2c3: dup
      // 2c4: pop2
      // 2c5: ldc2_w -3424301916708892102
      // 2c8: lload 1
      // 2c9: pop2
      // 2ca: pop2
      // 2cb: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 2ce: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 2d1: putfield org/rusherhack/client/impl/Module_78B2C1.ʓ Lorg/rusherhack/core/setting/BooleanSetting;
      // 2d4: new org/rusherhack/core/setting/BooleanSetting
      // 2d7: aload 0
      // 2d8: dup
      // 2d9: pop2
      // 2da: dup
      // 2db: sipush 24019
      // 2de: ldc2_w 3411237020899552762
      // 2e1: lload 1
      // 2e2: lxor
      // 2e3: pop2
      // 2e4: pop
      // 2e5: ldc_w "h;N:P+O"
      // 2e8: ldc2_w -3424762437690451268
      // 2eb: lload 1
      // 2ec: pop2
      // 2ed: pop2
      // 2ee: checkcast java/lang/String
      // 2f1: bipush 3
      // 2f2: bipush 5
      // 2f3: iand
      // 2f4: dup
      // 2f5: dup
      // 2f6: pop2
      // 2f7: ldc2_w -3424301916708892102
      // 2fa: lload 1
      // 2fb: pop2
      // 2fc: pop2
      // 2fd: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 300: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 303: putfield org/rusherhack/client/impl/Module_78B2C1.Ѝ Lorg/rusherhack/core/setting/BooleanSetting;
      // 306: new org/rusherhack/core/setting/BooleanSetting
      // 309: aload 0
      // 30a: dup
      // 30b: pop2
      // 30c: dup
      // 30d: sipush 12439
      // 310: ldc2_w 2595045145661653233
      // 313: lload 1
      // 314: lxor
      // 315: pop2
      // 316: pop
      // 317: ldc_w "w$M!@*D?R"
      // 31a: ldc2_w -3424146115705304710
      // 31d: lload 1
      // 31e: pop2
      // 31f: pop2
      // 320: checkcast java/lang/String
      // 323: bipush 2
      // 324: bipush 3
      // 325: ixor
      // 326: dup
      // 327: dup
      // 328: pop2
      // 329: ldc2_w -3424301916708892102
      // 32c: lload 1
      // 32d: pop2
      // 32e: pop2
      // 32f: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 332: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 335: putfield org/rusherhack/client/impl/Module_78B2C1.Ώ Lorg/rusherhack/core/setting/BooleanSetting;
      // 338: new org/rusherhack/core/setting/BooleanSetting
      // 33b: aload 0
      // 33c: dup
      // 33d: pop2
      // 33e: dup
      // 33f: sipush 18183
      // 342: ldc2_w 7589783358039340806
      // 345: lload 1
      // 346: lxor
      // 347: pop2
      // 348: pop
      // 349: ldc_w "Horses"
      // 34c: ldc2_w -3424762437690451268
      // 34f: lload 1
      // 350: pop2
      // 351: pop2
      // 352: checkcast java/lang/String
      // 355: bipush 2
      // 356: bipush 3
      // 357: ixor
      // 358: dup
      // 359: dup
      // 35a: pop2
      // 35b: ldc2_w -3424301916708892102
      // 35e: lload 1
      // 35f: pop2
      // 360: pop2
      // 361: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 364: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 367: putfield org/rusherhack/client/impl/Module_78B2C1.ϼ Lorg/rusherhack/core/setting/BooleanSetting;
      // 36a: new org/rusherhack/core/setting/BooleanSetting
      // 36d: aload 0
      // 36e: dup
      // 36f: pop2
      // 370: dup
      // 371: sipush 31717
      // 374: ldc2_w 2095163222294924246
      // 377: lload 1
      // 378: lxor
      // 379: pop2
      // 37a: pop
      // 37b: ldc_w "e\"O&D4R"
      // 37e: ldc2_w -3424146115705304710
      // 381: lload 1
      // 382: pop2
      // 383: pop2
      // 384: checkcast java/lang/String
      // 387: bipush 2
      // 388: bipush 3
      // 389: ixor
      // 38a: dup
      // 38b: dup
      // 38c: pop2
      // 38d: ldc2_w -3424301916708892102
      // 390: lload 1
      // 391: pop2
      // 392: pop2
      // 393: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 396: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 399: putfield org/rusherhack/client/impl/Module_78B2C1.Ͷ Lorg/rusherhack/core/setting/BooleanSetting;
      // 39c: new org/rusherhack/core/setting/BooleanSetting
      // 39f: aload 0
      // 3a0: dup
      // 3a1: pop2
      // 3a2: dup
      // 3a3: sipush 18814
      // 3a6: ldc2_w 4005665099261753670
      // 3a9: lload 1
      // 3aa: lxor
      // 3ab: pop2
      // 3ac: pop
      // 3ad: ldc_w "q;P+O"
      // 3b0: ldc2_w -3424762437690451268
      // 3b3: lload 1
      // 3b4: pop2
      // 3b5: pop2
      // 3b6: checkcast java/lang/String
      // 3b9: bipush 5
      // 3ba: bipush 2
      // 3bb: ishr
      // 3bc: dup
      // 3bd: dup
      // 3be: pop2
      // 3bf: ldc2_w -3424301916708892102
      // 3c2: lload 1
      // 3c3: pop2
      // 3c4: pop2
      // 3c5: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 3c8: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 3cb: putfield org/rusherhack/client/impl/Module_78B2C1.Ǻ Lorg/rusherhack/core/setting/BooleanSetting;
      // 3ce: new org/rusherhack/core/setting/BooleanSetting
      // 3d1: aload 0
      // 3d2: dup
      // 3d3: pop2
      // 3d4: dup
      // 3d5: sipush 16239
      // 3d8: ldc2_w 1353200356655189884
      // 3db: lload 1
      // 3dc: lxor
      // 3dd: pop2
      // 3de: pop
      // 3df: ldc_w "Llamas"
      // 3e2: ldc2_w -3424146115705304710
      // 3e5: lload 1
      // 3e6: pop2
      // 3e7: pop2
      // 3e8: checkcast java/lang/String
      // 3eb: bipush 3
      // 3ec: bipush 5
      // 3ed: iand
      // 3ee: dup
      // 3ef: dup
      // 3f0: pop2
      // 3f1: ldc2_w -3424301916708892102
      // 3f4: lload 1
      // 3f5: pop2
      // 3f6: pop2
      // 3f7: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 3fa: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 3fd: putfield org/rusherhack/client/impl/Module_78B2C1.Ǹ Lorg/rusherhack/core/setting/BooleanSetting;
      // 400: new org/rusherhack/core/setting/BooleanSetting
      // 403: aload 0
      // 404: dup
      // 405: pop2
      // 406: dup
      // 407: sipush 10001
      // 40a: ldc2_w 6860181204843353913
      // 40d: lload 1
      // 40e: lxor
      // 40f: pop2
      // 410: pop
      // 411: ldc_w "l/N<S:O"
      // 414: ldc2_w -3424762437690451268
      // 417: lload 1
      // 418: pop2
      // 419: pop2
      // 41a: checkcast java/lang/String
      // 41d: bipush 4
      // 41e: bipush 5
      // 41f: ixor
      // 420: dup
      // 421: dup
      // 422: pop2
      // 423: ldc2_w -3424301916708892102
      // 426: lload 1
      // 427: pop2
      // 428: pop2
      // 429: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 42c: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 42f: putfield org/rusherhack/client/impl/Module_78B2C1.Ӄ Lorg/rusherhack/core/setting/BooleanSetting;
      // 432: new org/rusherhack/core/setting/BooleanSetting
      // 435: aload 0
      // 436: dup
      // 437: pop2
      // 438: dup
      // 439: sipush 1972
      // 43c: ldc2_w 448867836519577518
      // 43f: lload 1
      // 440: lxor
      // 441: pop2
      // 442: pop
      // 443: ldc_w "n.D,O$B"
      // 446: ldc2_w -3424146115705304710
      // 449: lload 1
      // 44a: pop2
      // 44b: pop2
      // 44c: checkcast java/lang/String
      // 44f: bipush 2
      // 450: bipush 3
      // 451: ixor
      // 452: dup
      // 453: dup
      // 454: pop2
      // 455: ldc2_w -3424301916708892102
      // 458: lload 1
      // 459: pop2
      // 45a: pop2
      // 45b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 45e: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 461: putfield org/rusherhack/client/impl/Module_78B2C1.ý Lorg/rusherhack/core/setting/BooleanSetting;
      // 464: new org/rusherhack/core/setting/BooleanSetting
      // 467: aload 0
      // 468: dup
      // 469: pop2
      // 46a: dup
      // 46b: sipush 29440
      // 46e: ldc2_w 7226495503231451915
      // 471: lload 1
      // 472: lxor
      // 473: pop2
      // 474: pop
      // 475: ldc_w "Squids"
      // 478: ldc2_w -3424762437690451268
      // 47b: lload 1
      // 47c: pop2
      // 47d: pop2
      // 47e: checkcast java/lang/String
      // 481: bipush 3
      // 482: bipush 5
      // 483: iand
      // 484: dup
      // 485: dup
      // 486: pop2
      // 487: ldc2_w -3424301916708892102
      // 48a: lload 1
      // 48b: pop2
      // 48c: pop2
      // 48d: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 490: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 493: putfield org/rusherhack/client/impl/Module_78B2C1.J Lorg/rusherhack/core/setting/BooleanSetting;
      // 496: new org/rusherhack/core/setting/BooleanSetting
      // 499: aload 0
      // 49a: dup
      // 49b: pop2
      // 49c: dup
      // 49d: sipush 10731
      // 4a0: ldc2_w 5249948817948531151
      // 4a3: lload 1
      // 4a4: lxor
      // 4a5: pop2
      // 4a6: pop
      // 4a7: ldc_w "Neutrals"
      // 4aa: ldc2_w -3424146115705304710
      // 4ad: lload 1
      // 4ae: pop2
      // 4af: pop2
      // 4b0: checkcast java/lang/String
      // 4b3: bipush 2
      // 4b4: bipush 3
      // 4b5: ixor
      // 4b6: dup
      // 4b7: dup
      // 4b8: pop2
      // 4b9: ldc2_w -3424301916708892102
      // 4bc: lload 1
      // 4bd: pop2
      // 4be: pop2
      // 4bf: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 4c2: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 4c5: putfield org/rusherhack/client/impl/Module_78B2C1.Ě Lorg/rusherhack/core/setting/BooleanSetting;
      // 4c8: new org/rusherhack/core/setting/BooleanSetting
      // 4cb: aload 0
      // 4cc: dup
      // 4cd: pop2
      // 4ce: dup
      // 4cf: sipush 21492
      // 4d2: ldc2_w 5351112131631195108
      // 4d5: lload 1
      // 4d6: lxor
      // 4d7: pop2
      // 4d8: pop
      // 4d9: ldc_w "Bees"
      // 4dc: ldc2_w -3424762437690451268
      // 4df: lload 1
      // 4e0: pop2
      // 4e1: pop2
      // 4e2: checkcast java/lang/String
      // 4e5: bipush 4
      // 4e6: bipush 5
      // 4e7: ixor
      // 4e8: dup
      // 4e9: dup
      // 4ea: pop2
      // 4eb: ldc2_w -3424301916708892102
      // 4ee: lload 1
      // 4ef: pop2
      // 4f0: pop2
      // 4f1: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 4f4: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 4f7: putfield org/rusherhack/client/impl/Module_78B2C1.ң Lorg/rusherhack/core/setting/BooleanSetting;
      // 4fa: new org/rusherhack/core/setting/BooleanSetting
      // 4fd: aload 0
      // 4fe: dup
      // 4ff: pop2
      // 500: dup
      // 501: sipush 12632
      // 504: ldc2_w 725742490838483273
      // 507: lload 1
      // 508: lxor
      // 509: pop2
      // 50a: pop
      // 50b: ldc_w "Wolves"
      // 50e: ldc2_w -3424146115705304710
      // 511: lload 1
      // 512: pop2
      // 513: pop2
      // 514: checkcast java/lang/String
      // 517: bipush 3
      // 518: bipush 1
      // 519: ishr
      // 51a: dup
      // 51b: dup
      // 51c: pop2
      // 51d: ldc2_w -3424301916708892102
      // 520: lload 1
      // 521: pop2
      // 522: pop2
      // 523: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 526: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 529: putfield org/rusherhack/client/impl/Module_78B2C1.Ά Lorg/rusherhack/core/setting/BooleanSetting;
      // 52c: new org/rusherhack/core/setting/BooleanSetting
      // 52f: aload 0
      // 530: dup
      // 531: pop2
      // 532: dup
      // 533: sipush 27220
      // 536: ldc2_w 1536234297430874733
      // 539: lload 1
      // 53a: lxor
      // 53b: pop2
      // 53c: pop
      // 53d: ldc_w "IronGolems"
      // 540: ldc2_w -3424762437690451268
      // 543: lload 1
      // 544: pop2
      // 545: pop2
      // 546: checkcast java/lang/String
      // 549: bipush 3
      // 54a: bipush 1
      // 54b: ishr
      // 54c: dup
      // 54d: dup
      // 54e: pop2
      // 54f: ldc2_w -3424301916708892102
      // 552: lload 1
      // 553: pop2
      // 554: pop2
      // 555: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 558: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 55b: putfield org/rusherhack/client/impl/Module_78B2C1.պ Lorg/rusherhack/core/setting/BooleanSetting;
      // 55e: new org/rusherhack/core/setting/BooleanSetting
      // 561: aload 0
      // 562: dup
      // 563: pop2
      // 564: dup
      // 565: sipush 3469
      // 568: ldc2_w 5868827967683067327
      // 56b: lload 1
      // 56c: lxor
      // 56d: pop2
      // 56e: pop
      // 56f: ldc_w "Endermen"
      // 572: ldc2_w -3424146115705304710
      // 575: lload 1
      // 576: pop2
      // 577: pop2
      // 578: checkcast java/lang/String
      // 57b: bipush 4
      // 57c: bipush 5
      // 57d: ixor
      // 57e: dup
      // 57f: dup
      // 580: pop2
      // 581: ldc2_w -3424301916708892102
      // 584: lload 1
      // 585: pop2
      // 586: pop2
      // 587: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 58a: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 58d: putfield org/rusherhack/client/impl/Module_78B2C1.ʎ Lorg/rusherhack/core/setting/BooleanSetting;
      // 590: new org/rusherhack/core/setting/BooleanSetting
      // 593: aload 0
      // 594: dup
      // 595: pop2
      // 596: dup
      // 597: sipush 22419
      // 59a: ldc2_w 1640454577638287277
      // 59d: lload 1
      // 59e: lxor
      // 59f: pop2
      // 5a0: pop
      // 5a1: ldc_w "ZombiePigmen"
      // 5a4: ldc2_w -3424762437690451268
      // 5a7: lload 1
      // 5a8: pop2
      // 5a9: pop2
      // 5aa: checkcast java/lang/String
      // 5ad: bipush 4
      // 5ae: bipush 5
      // 5af: ixor
      // 5b0: dup
      // 5b1: dup
      // 5b2: pop2
      // 5b3: ldc2_w -3424301916708892102
      // 5b6: lload 1
      // 5b7: pop2
      // 5b8: pop2
      // 5b9: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 5bc: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 5bf: putfield org/rusherhack/client/impl/Module_78B2C1.ь Lorg/rusherhack/core/setting/BooleanSetting;
      // 5c2: new org/rusherhack/core/setting/BooleanSetting
      // 5c5: aload 0
      // 5c6: dup
      // 5c7: pop2
      // 5c8: dup
      // 5c9: sipush 21131
      // 5cc: ldc2_w 5994141101229712004
      // 5cf: lload 1
      // 5d0: lxor
      // 5d1: pop2
      // 5d2: pop
      // 5d3: ldc_w "PolarBears"
      // 5d6: ldc2_w -3424146115705304710
      // 5d9: lload 1
      // 5da: pop2
      // 5db: pop2
      // 5dc: checkcast java/lang/String
      // 5df: bipush 2
      // 5e0: bipush 3
      // 5e1: ixor
      // 5e2: dup
      // 5e3: dup
      // 5e4: pop2
      // 5e5: ldc2_w -3424301916708892102
      // 5e8: lload 1
      // 5e9: pop2
      // 5ea: pop2
      // 5eb: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 5ee: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 5f1: putfield org/rusherhack/client/impl/Module_78B2C1.c Lorg/rusherhack/core/setting/BooleanSetting;
      // 5f4: new org/rusherhack/core/setting/BooleanSetting
      // 5f7: aload 0
      // 5f8: dup
      // 5f9: pop2
      // 5fa: dup
      // 5fb: sipush 17193
      // 5fe: ldc2_w 3546836277621666623
      // 601: lload 1
      // 602: lxor
      // 603: pop2
      // 604: pop
      // 605: ldc_w "Hostiles"
      // 608: ldc2_w -3424762437690451268
      // 60b: lload 1
      // 60c: pop2
      // 60d: pop2
      // 60e: checkcast java/lang/String
      // 611: bipush 3
      // 612: bipush 5
      // 613: iand
      // 614: dup
      // 615: dup
      // 616: pop2
      // 617: ldc2_w -3424301916708892102
      // 61a: lload 1
      // 61b: pop2
      // 61c: pop2
      // 61d: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 620: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 623: putfield org/rusherhack/client/impl/Module_78B2C1.ɧ Lorg/rusherhack/core/setting/BooleanSetting;
      // 626: new org/rusherhack/core/setting/BooleanSetting
      // 629: aload 0
      // 62a: dup
      // 62b: pop2
      // 62c: dup
      // 62d: sipush 8304
      // 630: ldc2_w 7621217832302989383
      // 633: lload 1
      // 634: lxor
      // 635: pop2
      // 636: pop
      // 637: ldc_w "{\"L/H(R"
      // 63a: ldc2_w -3424146115705304710
      // 63d: lload 1
      // 63e: pop2
      // 63f: pop2
      // 640: checkcast java/lang/String
      // 643: bipush 3
      // 644: bipush 5
      // 645: iand
      // 646: dup
      // 647: dup
      // 648: pop2
      // 649: ldc2_w -3424301916708892102
      // 64c: lload 1
      // 64d: pop2
      // 64e: pop2
      // 64f: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 652: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 655: putfield org/rusherhack/client/impl/Module_78B2C1.Ĩ Lorg/rusherhack/core/setting/BooleanSetting;
      // 658: new org/rusherhack/core/setting/BooleanSetting
      // 65b: aload 0
      // 65c: dup
      // 65d: pop2
      // 65e: dup
      // 65f: sipush 11119
      // 662: ldc2_w 7809961431527185237
      // 665: lload 1
      // 666: lxor
      // 667: pop2
      // 668: pop
      // 669: ldc_w "Creepers"
      // 66c: ldc2_w -3424762437690451268
      // 66f: lload 1
      // 670: pop2
      // 671: pop2
      // 672: checkcast java/lang/String
      // 675: bipush 3
      // 676: bipush 5
      // 677: iand
      // 678: dup
      // 679: dup
      // 67a: pop2
      // 67b: ldc2_w -3424301916708892102
      // 67e: lload 1
      // 67f: pop2
      // 680: pop2
      // 681: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 684: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 687: putfield org/rusherhack/client/impl/Module_78B2C1.ÿ Lorg/rusherhack/core/setting/BooleanSetting;
      // 68a: new org/rusherhack/core/setting/BooleanSetting
      // 68d: aload 0
      // 68e: dup
      // 68f: pop2
      // 690: dup
      // 691: sipush 13208
      // 694: ldc2_w 3013404918814065592
      // 697: lload 1
      // 698: lxor
      // 699: pop2
      // 69a: pop
      // 69b: ldc_w "Creepers"
      // 69e: ldc2_w -3424146115705304710
      // 6a1: lload 1
      // 6a2: pop2
      // 6a3: pop2
      // 6a4: checkcast java/lang/String
      // 6a7: bipush 4
      // 6a8: bipush 5
      // 6a9: ixor
      // 6aa: dup
      // 6ab: dup
      // 6ac: pop2
      // 6ad: ldc2_w -3424301916708892102
      // 6b0: lload 1
      // 6b1: pop2
      // 6b2: pop2
      // 6b3: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 6b6: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 6b9: putfield org/rusherhack/client/impl/Module_78B2C1.Ɵ Lorg/rusherhack/core/setting/BooleanSetting;
      // 6bc: new org/rusherhack/core/setting/BooleanSetting
      // 6bf: aload 0
      // 6c0: dup
      // 6c1: pop2
      // 6c2: dup
      // 6c3: sipush 1688
      // 6c6: ldc2_w 4849997382595475118
      // 6c9: lload 1
      // 6ca: lxor
      // 6cb: pop2
      // 6cc: pop
      // 6cd: ldc_w "o>U*Y<O"
      // 6d0: ldc2_w -3424762437690451268
      // 6d3: lload 1
      // 6d4: pop2
      // 6d5: pop2
      // 6d6: checkcast java/lang/String
      // 6d9: bipush 3
      // 6da: bipush 1
      // 6db: ishr
      // 6dc: dup
      // 6dd: dup
      // 6de: pop2
      // 6df: ldc2_w -3424301916708892102
      // 6e2: lload 1
      // 6e3: pop2
      // 6e4: pop2
      // 6e5: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 6e8: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 6eb: putfield org/rusherhack/client/impl/Module_78B2C1.ш Lorg/rusherhack/core/setting/BooleanSetting;
      // 6ee: new org/rusherhack/core/setting/BooleanSetting
      // 6f1: aload 0
      // 6f2: dup
      // 6f3: pop2
      // 6f4: dup
      // 6f5: sipush 3741
      // 6f8: ldc2_w 4413117819842952895
      // 6fb: lload 1
      // 6fc: lxor
      // 6fd: pop2
      // 6fe: pop
      // 6ff: ldc_w "v$U%D?r&D!D9N#R"
      // 702: ldc2_w -3424146115705304710
      // 705: lload 1
      // 706: pop2
      // 707: pop2
      // 708: checkcast java/lang/String
      // 70b: bipush 3
      // 70c: bipush 1
      // 70d: ishr
      // 70e: dup
      // 70f: dup
      // 710: pop2
      // 711: ldc2_w -3424301916708892102
      // 714: lload 1
      // 715: pop2
      // 716: pop2
      // 717: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 71a: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 71d: putfield org/rusherhack/client/impl/Module_78B2C1.ʋ Lorg/rusherhack/core/setting/BooleanSetting;
      // 720: new org/rusherhack/core/setting/BooleanSetting
      // 723: aload 0
      // 724: dup
      // 725: pop2
      // 726: dup
      // 727: sipush 4700
      // 72a: ldc2_w 910020206333977172
      // 72d: lload 1
      // 72e: lxor
      // 72f: pop2
      // 730: pop
      // 731: ldc_w "Blazes"
      // 734: ldc2_w -3424762437690451268
      // 737: lload 1
      // 738: pop2
      // 739: pop2
      // 73a: checkcast java/lang/String
      // 73d: bipush 3
      // 73e: bipush 5
      // 73f: iand
      // 740: dup
      // 741: dup
      // 742: pop2
      // 743: ldc2_w -3424301916708892102
      // 746: lload 1
      // 747: pop2
      // 748: pop2
      // 749: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 74c: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 74f: putfield org/rusherhack/client/impl/Module_78B2C1.ϓ Lorg/rusherhack/core/setting/BooleanSetting;
      // 752: new org/rusherhack/core/setting/BooleanSetting
      // 755: aload 0
      // 756: dup
      // 757: pop2
      // 758: dup
      // 759: sipush 19198
      // 75c: ldc2_w 4040372880270932729
      // 75f: lload 1
      // 760: lxor
      // 761: pop2
      // 762: pop
      // 763: ldc_w "Illagers"
      // 766: ldc2_w -3424146115705304710
      // 769: lload 1
      // 76a: pop2
      // 76b: pop2
      // 76c: checkcast java/lang/String
      // 76f: bipush 5
      // 770: bipush 2
      // 771: ishr
      // 772: dup
      // 773: dup
      // 774: pop2
      // 775: ldc2_w -3424301916708892102
      // 778: lload 1
      // 779: pop2
      // 77a: pop2
      // 77b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 77e: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 781: putfield org/rusherhack/client/impl/Module_78B2C1.Ċ Lorg/rusherhack/core/setting/BooleanSetting;
      // 784: new org/rusherhack/core/setting/BooleanSetting
      // 787: aload 0
      // 788: dup
      // 789: pop2
      // 78a: dup
      // 78b: sipush 6141
      // 78e: ldc2_w 8088096667760256976
      // 791: lload 1
      // 792: lxor
      // 793: pop2
      // 794: pop
      // 795: ldc_w "j+D+O"
      // 798: ldc2_w -3424762437690451268
      // 79b: lload 1
      // 79c: pop2
      // 79d: pop2
      // 79e: checkcast java/lang/String
      // 7a1: bipush 3
      // 7a2: bipush 5
      // 7a3: iand
      // 7a4: dup
      // 7a5: dup
      // 7a6: pop2
      // 7a7: ldc2_w -3424301916708892102
      // 7aa: lload 1
      // 7ab: pop2
      // 7ac: pop2
      // 7ad: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 7b0: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 7b3: putfield org/rusherhack/client/impl/Module_78B2C1.ƅ Lorg/rusherhack/core/setting/BooleanSetting;
      // 7b6: new org/rusherhack/core/setting/BooleanSetting
      // 7b9: aload 0
      // 7ba: dup
      // 7bb: pop2
      // 7bc: dup
      // 7bd: sipush 7274
      // 7c0: ldc2_w 3774818455502842949
      // 7c3: lload 1
      // 7c4: lxor
      // 7c5: pop2
      // 7c6: pop
      // 7c7: ldc_w "v$U.I(R"
      // 7ca: ldc2_w -3424146115705304710
      // 7cd: lload 1
      // 7ce: pop2
      // 7cf: pop2
      // 7d0: checkcast java/lang/String
      // 7d3: bipush 5
      // 7d4: bipush 2
      // 7d5: ishr
      // 7d6: dup
      // 7d7: dup
      // 7d8: pop2
      // 7d9: ldc2_w -3424301916708892102
      // 7dc: lload 1
      // 7dd: pop2
      // 7de: pop2
      // 7df: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 7e2: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 7e5: putfield org/rusherhack/client/impl/Module_78B2C1.ŗ Lorg/rusherhack/core/setting/BooleanSetting;
      // 7e8: new org/rusherhack/core/setting/BooleanSetting
      // 7eb: aload 0
      // 7ec: dup
      // 7ed: pop2
      // 7ee: dup
      // 7ef: sipush 31832
      // 7f2: ldc2_w 7104514905470635098
      // 7f5: lload 1
      // 7f6: lxor
      // 7f7: pop2
      // 7f8: pop
      // 7f9: ldc_w "Slimes"
      // 7fc: ldc2_w -3424762437690451268
      // 7ff: lload 1
      // 800: pop2
      // 801: pop2
      // 802: checkcast java/lang/String
      // 805: bipush 2
      // 806: bipush 3
      // 807: ixor
      // 808: dup
      // 809: dup
      // 80a: pop2
      // 80b: ldc2_w -3424301916708892102
      // 80e: lload 1
      // 80f: pop2
      // 810: pop2
      // 811: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 814: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 817: putfield org/rusherhack/client/impl/Module_78B2C1.Η Lorg/rusherhack/core/setting/BooleanSetting;
      // 81a: new org/rusherhack/core/setting/BooleanSetting
      // 81d: aload 0
      // 81e: dup
      // 81f: pop2
      // 820: dup
      // 821: sipush 20510
      // 824: ldc2_w 7203363587546619915
      // 827: lload 1
      // 828: lxor
      // 829: pop2
      // 82a: pop
      // 82b: ldc_w "Silverfish"
      // 82e: ldc2_w -3424146115705304710
      // 831: lload 1
      // 832: pop2
      // 833: pop2
      // 834: checkcast java/lang/String
      // 837: bipush 4
      // 838: bipush 5
      // 839: ixor
      // 83a: dup
      // 83b: dup
      // 83c: pop2
      // 83d: ldc2_w -3424301916708892102
      // 840: lload 1
      // 841: pop2
      // 842: pop2
      // 843: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 846: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 849: putfield org/rusherhack/client/impl/Module_78B2C1.Ŋ Lorg/rusherhack/core/setting/BooleanSetting;
      // 84c: new org/rusherhack/core/setting/BooleanSetting
      // 84f: aload 0
      // 850: dup
      // 851: pop2
      // 852: dup
      // 853: sipush 6911
      // 856: ldc2_w 1041787545146911445
      // 859: lload 1
      // 85a: lxor
      // 85b: pop2
      // 85c: pop
      // 85d: ldc_w "{;]<X'] O"
      // 860: ldc2_w -3424762437690451268
      // 863: lload 1
      // 864: pop2
      // 865: pop2
      // 866: checkcast java/lang/String
      // 869: bipush 2
      // 86a: bipush 3
      // 86b: ixor
      // 86c: dup
      // 86d: dup
      // 86e: pop2
      // 86f: ldc2_w -3424301916708892102
      // 872: lload 1
      // 873: pop2
      // 874: pop2
      // 875: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 878: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 87b: putfield org/rusherhack/client/impl/Module_78B2C1.с Lorg/rusherhack/core/setting/BooleanSetting;
      // 87e: new org/rusherhack/core/setting/BooleanSetting
      // 881: aload 0
      // 882: dup
      // 883: pop2
      // 884: dup
      // 885: sipush 25093
      // 888: ldc2_w 3293558429366817336
      // 88b: lload 1
      // 88c: lxor
      // 88d: pop2
      // 88e: pop
      // 88f: ldc_w "d#E(S H9D"
      // 892: ldc2_w -3424146115705304710
      // 895: lload 1
      // 896: pop2
      // 897: pop2
      // 898: checkcast java/lang/String
      // 89b: pop
      // 89c: ldc_w "Foxes"
      // 89f: bipush 2
      // 8a0: bipush 3
      // 8a1: ixor
      // 8a2: dup
      // 8a3: dup
      // 8a4: pop2
      // 8a5: ldc2_w -3424301916708892102
      // 8a8: lload 1
      // 8a9: pop2
      // 8aa: pop2
      // 8ab: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 8ae: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 8b1: putfield org/rusherhack/client/impl/Module_78B2C1.ќ Lorg/rusherhack/core/setting/BooleanSetting;
      // 8b4: new org/rusherhack/core/setting/BooleanSetting
      // 8b7: aload 0
      // 8b8: dup
      // 8b9: pop2
      // 8ba: dup
      // 8bb: sipush 3491
      // 8be: ldc2_w 5811931350918856135
      // 8c1: lload 1
      // 8c2: lxor
      // 8c3: pop2
      // 8c4: pop
      // 8c5: ldc_w "Ghasts"
      // 8c8: ldc2_w -3424762437690451268
      // 8cb: lload 1
      // 8cc: pop2
      // 8cd: pop2
      // 8ce: checkcast java/lang/String
      // 8d1: pop
      // 8d2: ldc_w "Ocelots"
      // 8d5: bipush 5
      // 8d6: bipush 2
      // 8d7: ishr
      // 8d8: dup
      // 8d9: dup
      // 8da: pop2
      // 8db: ldc2_w -3424301916708892102
      // 8de: lload 1
      // 8df: pop2
      // 8e0: pop2
      // 8e1: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 8e4: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 8e7: putfield org/rusherhack/client/impl/Module_78B2C1.ҧ Lorg/rusherhack/core/setting/BooleanSetting;
      // 8ea: new org/rusherhack/core/setting/BooleanSetting
      // 8ed: aload 0
      // 8ee: dup
      // 8ef: pop2
      // 8f0: dup
      // 8f1: sipush 2903
      // 8f4: ldc2_w 3754697028167924552
      // 8f7: lload 1
      // 8f8: lxor
      // 8f9: pop2
      // 8fa: pop
      // 8fb: ldc_w "Shulkers"
      // 8fe: ldc2_w -3424146115705304710
      // 901: lload 1
      // 902: pop2
      // 903: pop2
      // 904: checkcast java/lang/String
      // 907: pop
      // 908: ldc_w "Rabbits"
      // 90b: bipush 4
      // 90c: bipush 5
      // 90d: ixor
      // 90e: dup
      // 90f: dup
      // 910: pop2
      // 911: ldc2_w -3424301916708892102
      // 914: lload 1
      // 915: pop2
      // 916: pop2
      // 917: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 91a: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 91d: putfield org/rusherhack/client/impl/Module_78B2C1.Ԡ Lorg/rusherhack/core/setting/BooleanSetting;
      // 920: new org/rusherhack/core/setting/BooleanSetting
      // 923: aload 0
      // 924: dup
      // 925: pop2
      // 926: dup
      // 927: sipush 21911
      // 92a: ldc2_w 1737120736448259466
      // 92d: lload 1
      // 92e: lxor
      // 92f: pop2
      // 930: pop
      // 931: ldc_w "Strays"
      // 934: ldc2_w -3424762437690451268
      // 937: lload 1
      // 938: pop2
      // 939: pop2
      // 93a: checkcast java/lang/String
      // 93d: pop
      // 93e: ldc_w "Sheep"
      // 941: bipush 2
      // 942: bipush 3
      // 943: ixor
      // 944: dup
      // 945: dup
      // 946: pop2
      // 947: ldc2_w -3424301916708892102
      // 94a: lload 1
      // 94b: pop2
      // 94c: pop2
      // 94d: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 950: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 953: putfield org/rusherhack/client/impl/Module_78B2C1.ɺ Lorg/rusherhack/core/setting/BooleanSetting;
      // 956: new org/rusherhack/core/setting/NullSetting
      // 959: aload 0
      // 95a: dup
      // 95b: pop2
      // 95c: dup
      // 95d: sipush 629
      // 960: ldc2_w 4769897244286546514
      // 963: lload 1
      // 964: lxor
      // 965: pop2
      // 966: pop
      // 967: ldc_w "AngryNeutrals"
      // 96a: ldc2_w -3424146115705304710
      // 96d: lload 1
      // 96e: pop2
      // 96f: pop2
      // 970: checkcast java/lang/String
      // 973: pop
      // 974: ldc_w "Turtles"
      // 977: invokespecial org/rusherhack/core/setting/NullSetting.<init> (Ljava/lang/String;)V
      // 97a: putfield org/rusherhack/client/impl/Module_78B2C1.ն Lorg/rusherhack/core/setting/NullSetting;
      // 97d: new org/rusherhack/core/setting/BooleanSetting
      // 980: aload 0
      // 981: dup
      // 982: pop2
      // 983: dup
      // 984: sipush 13447
      // 987: ldc2_w 1778894834616059036
      // 98a: lload 1
      // 98b: lxor
      // 98c: pop2
      // 98d: pop
      // 98e: ldc_w "Wolves"
      // 991: ldc2_w -3424762437690451268
      // 994: lload 1
      // 995: pop2
      // 996: pop2
      // 997: checkcast java/lang/String
      // 99a: pop
      // 99b: ldc_w "Villagers"
      // 99e: bipush 4
      // 99f: bipush 5
      // 9a0: ixor
      // 9a1: dup
      // 9a2: dup
      // 9a3: pop2
      // 9a4: ldc2_w -3424301916708892102
      // 9a7: lload 1
      // 9a8: pop2
      // 9a9: pop2
      // 9aa: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 9ad: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 9b0: putfield org/rusherhack/client/impl/Module_78B2C1.մ Lorg/rusherhack/core/setting/BooleanSetting;
      // 9b3: new org/rusherhack/core/setting/BooleanSetting
      // 9b6: aload 0
      // 9b7: dup
      // 9b8: pop2
      // 9b9: dup
      // 9ba: sipush 8523
      // 9bd: ldc2_w 4110946988738793815
      // 9c0: lload 1
      // 9c1: lxor
      // 9c2: pop2
      // 9c3: pop
      // 9c4: ldc_w "ZombiePigmen"
      // 9c7: ldc2_w -3424146115705304710
      // 9ca: lload 1
      // 9cb: pop2
      // 9cc: pop2
      // 9cd: checkcast java/lang/String
      // 9d0: pop
      // 9d1: ldc_w "Donkeys"
      // 9d4: bipush 2
      // 9d5: bipush 3
      // 9d6: ixor
      // 9d7: dup
      // 9d8: dup
      // 9d9: pop2
      // 9da: ldc2_w -3424301916708892102
      // 9dd: lload 1
      // 9de: pop2
      // 9df: pop2
      // 9e0: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 9e3: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 9e6: putfield org/rusherhack/client/impl/Module_78B2C1.Ǒ Lorg/rusherhack/core/setting/BooleanSetting;
      // 9e9: new org/rusherhack/core/setting/BooleanSetting
      // 9ec: aload 0
      // 9ed: dup
      // 9ee: pop2
      // 9ef: dup
      // 9f0: sipush 1942
      // 9f3: ldc2_w 3177590635064817587
      // 9f6: lload 1
      // 9f7: lxor
      // 9f8: pop2
      // 9f9: pop
      // 9fa: ldc_w "Endermen"
      // 9fd: ldc2_w -3424762437690451268
      // a00: lload 1
      // a01: pop2
      // a02: pop2
      // a03: checkcast java/lang/String
      // a06: pop
      // a07: ldc_w "Mules"
      // a0a: bipush 2
      // a0b: bipush 3
      // a0c: ixor
      // a0d: dup
      // a0e: dup
      // a0f: pop2
      // a10: ldc2_w -3424301916708892102
      // a13: lload 1
      // a14: pop2
      // a15: pop2
      // a16: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // a19: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // a1c: putfield org/rusherhack/client/impl/Module_78B2C1.ǐ Lorg/rusherhack/core/setting/BooleanSetting;
      // a1f: new org/rusherhack/core/setting/BooleanSetting
      // a22: aload 0
      // a23: dup
      // a24: pop2
      // a25: dup
      // a26: sipush 13931
      // a29: ldc2_w 7920190283899127380
      // a2c: lload 1
      // a2d: lxor
      // a2e: pop2
      // a2f: pop
      // a30: ldc_w "IronGolems"
      // a33: ldc2_w -3424146115705304710
      // a36: lload 1
      // a37: pop2
      // a38: pop2
      // a39: checkcast java/lang/String
      // a3c: pop
      // a3d: ldc_w "Parrots"
      // a40: bipush 2
      // a41: bipush 3
      // a42: ixor
      // a43: dup
      // a44: dup
      // a45: pop2
      // a46: ldc2_w -3424301916708892102
      // a49: lload 1
      // a4a: pop2
      // a4b: pop2
      // a4c: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // a4f: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // a52: putfield org/rusherhack/client/impl/Module_78B2C1.i Lorg/rusherhack/core/setting/BooleanSetting;
      // a55: new org/rusherhack/core/setting/BooleanSetting
      // a58: aload 0
      // a59: dup
      // a5a: pop2
      // a5b: dup
      // a5c: sipush 20726
      // a5f: ldc2_w 1350015563674460408
      // a62: lload 1
      // a63: lxor
      // a64: pop2
      // a65: pop
      // a66: ldc_w "Bosses"
      // a69: ldc2_w -3424762437690451268
      // a6c: lload 1
      // a6d: pop2
      // a6e: pop2
      // a6f: checkcast java/lang/String
      // a72: pop
      // a73: ldc_w "Oceanic"
      // a76: bipush 2
      // a77: bipush 3
      // a78: ixor
      // a79: dup
      // a7a: dup
      // a7b: pop2
      // a7c: ldc2_w -3424301916708892102
      // a7f: lload 1
      // a80: pop2
      // a81: pop2
      // a82: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // a85: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // a88: putfield org/rusherhack/client/impl/Module_78B2C1.ž Lorg/rusherhack/core/setting/BooleanSetting;
      // a8b: ldc2_w -3429492643240694433
      // a8e: lload 1
      // a8f: pop2
      // a90: pop2
      // a91: invokestatic org/rusherhack/client/impl/C_0737C0.ʋ ()[Lorg/rusherhack/core/setting/Setting;
      // a94: aload 0
      // a95: dup
      // a96: dup2
      // a97: dup2
      // a98: dup2
      // a99: dup2
      // a9a: new org/rusherhack/core/setting/BooleanSetting
      // a9d: aload 0
      // a9e: dup_x1
      // a9f: dup
      // aa0: pop2
      // aa1: dup
      // aa2: sipush 19078
      // aa5: ldc2_w 6749532269213694592
      // aa8: lload 1
      // aa9: lxor
      // aaa: pop2
      // aab: pop
      // aac: ldc_w "EnderDragon"
      // aaf: ldc2_w -3424146115705304710
      // ab2: lload 1
      // ab3: pop2
      // ab4: pop2
      // ab5: checkcast java/lang/String
      // ab8: pop
      // ab9: ldc_w "Zombies"
      // abc: bipush 3
      // abd: bipush 1
      // abe: ishr
      // abf: dup
      // ac0: dup
      // ac1: pop2
      // ac2: ldc2_w -3424301916708892102
      // ac5: lload 1
      // ac6: pop2
      // ac7: pop2
      // ac8: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // acb: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // ace: putfield org/rusherhack/client/impl/Module_78B2C1.Ƕ Lorg/rusherhack/core/setting/BooleanSetting;
      // ad1: new org/rusherhack/core/setting/BooleanSetting
      // ad4: aload 0
      // ad5: dup_x2
      // ad6: dup
      // ad7: pop2
      // ad8: dup
      // ad9: sipush 10656
      // adc: ldc2_w 4453679201484396990
      // adf: lload 1
      // ae0: lxor
      // ae1: pop2
      // ae2: pop
      // ae3: ldc_w "k'H&Y<O"
      // ae6: ldc2_w -3424762437690451268
      // ae9: lload 1
      // aea: pop2
      // aeb: pop2
      // aec: checkcast java/lang/String
      // aef: pop
      // af0: ldc_w "Spiders"
      // af3: bipush 2
      // af4: bipush 3
      // af5: ixor
      // af6: dup
      // af7: dup
      // af8: pop2
      // af9: ldc2_w -3424301916708892102
      // afc: lload 1
      // afd: pop2
      // afe: pop2
      // aff: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // b02: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // b05: putfield org/rusherhack/client/impl/Module_78B2C1.ѭ Lorg/rusherhack/core/setting/BooleanSetting;
      // b08: new org/rusherhack/core/setting/BooleanSetting
      // b0b: aload 0
      // b0c: dup
      // b0d: pop2
      // b0e: dup
      // b0f: sipush 11637
      // b12: ldc2_w 1076850693994438006
      // b15: lload 1
      // b16: lxor
      // b17: pop2
      // b18: pop
      // b19: ldc_w "q?N'D.U$M(R"
      // b1c: ldc2_w -3424146115705304710
      // b1f: lload 1
      // b20: pop2
      // b21: pop2
      // b22: checkcast java/lang/String
      // b25: pop
      // b26: ldc_w "WitherSkeletons"
      // b29: bipush 3
      // b2a: bipush 1
      // b2b: ishr
      // b2c: dup
      // b2d: dup
      // b2e: pop2
      // b2f: ldc2_w -3424301916708892102
      // b32: lload 1
      // b33: pop2
      // b34: pop2
      // b35: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // b38: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // b3b: putfield org/rusherhack/client/impl/Module_78B2C1.ҥ Lorg/rusherhack/core/setting/BooleanSetting;
      // b3e: new org/rusherhack/core/setting/BooleanSetting
      // b41: aload 0
      // b42: dup
      // b43: pop2
      // b44: dup
      // b45: sipush 6538
      // b48: ldc2_w 1412154021944256925
      // b4b: lload 1
      // b4c: lxor
      // b4d: pop2
      // b4e: pop
      // b4f: ldc_w "ShulkerBullet"
      // b52: ldc2_w -3424762437690451268
      // b55: lload 1
      // b56: pop2
      // b57: pop2
      // b58: checkcast java/lang/String
      // b5b: pop
      // b5c: ldc_w "Vexes"
      // b5f: bipush 3
      // b60: bipush 5
      // b61: iand
      // b62: dup
      // b63: dup
      // b64: pop2
      // b65: ldc2_w -3424301916708892102
      // b68: lload 1
      // b69: pop2
      // b6a: pop2
      // b6b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // b6e: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // b71: putfield org/rusherhack/client/impl/Module_78B2C1.Ą Lorg/rusherhack/core/setting/BooleanSetting;
      // b74: new org/rusherhack/core/setting/BooleanSetting
      // b77: aload 0
      // b78: dup
      // b79: pop2
      // b7a: dup
      // b7b: sipush 29301
      // b7e: ldc2_w 2581070698572644948
      // b81: lload 1
      // b82: lxor
      // b83: pop2
      // b84: pop
      // b85: ldc_w "g$S(C,M!R"
      // b88: ldc2_w -3424146115705304710
      // b8b: lload 1
      // b8c: pop2
      // b8d: pop2
      // b8e: checkcast java/lang/String
      // b91: pop
      // b92: ldc_w "Witches"
      // b95: bipush 2
      // b96: bipush 3
      // b97: ixor
      // b98: dup
      // b99: dup
      // b9a: pop2
      // b9b: ldc2_w -3424301916708892102
      // b9e: lload 1
      // b9f: pop2
      // ba0: pop2
      // ba1: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // ba4: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // ba7: putfield org/rusherhack/client/impl/Module_78B2C1.ө Lorg/rusherhack/core/setting/BooleanSetting;
      // baa: new org/rusherhack/core/setting/BooleanSetting
      // bad: aload 0
      // bae: dup
      // baf: pop2
      // bb0: dup
      // bb1: sipush 21621
      // bb4: ldc2_w 4996755550247724097
      // bb7: lload 1
      // bb8: lxor
      // bb9: pop2
      // bba: pop
      // bbb: ldc_w "Vehicles"
      // bbe: ldc2_w -3424762437690451268
      // bc1: lload 1
      // bc2: pop2
      // bc3: pop2
      // bc4: checkcast java/lang/String
      // bc7: pop
      // bc8: ldc_w "Guardians"
      // bcb: bipush 2
      // bcc: bipush 3
      // bcd: ixor
      // bce: dup
      // bcf: dup
      // bd0: pop2
      // bd1: ldc2_w -3424301916708892102
      // bd4: lload 1
      // bd5: pop2
      // bd6: pop2
      // bd7: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // bda: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // bdd: putfield org/rusherhack/client/impl/Module_78B2C1.Ʋ Lorg/rusherhack/core/setting/BooleanSetting;
      // be0: new org/rusherhack/core/setting/BooleanSetting
      // be3: aload 0
      // be4: dup
      // be5: pop2
      // be6: dup
      // be7: sipush 16679
      // bea: ldc2_w 1598489040560042283
      // bed: lload 1
      // bee: lxor
      // bef: pop2
      // bf0: pop
      // bf1: ldc_w "c\"@9R"
      // bf4: ldc2_w -3424146115705304710
      // bf7: lload 1
      // bf8: pop2
      // bf9: pop2
      // bfa: checkcast java/lang/String
      // bfd: pop
      // bfe: ldc_w "Endermite"
      // c01: bipush 3
      // c02: bipush 1
      // c03: ishr
      // c04: dup
      // c05: dup
      // c06: pop2
      // c07: ldc2_w -3424301916708892102
      // c0a: lload 1
      // c0b: pop2
      // c0c: pop2
      // c0d: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // c10: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // c13: putfield org/rusherhack/client/impl/Module_78B2C1.ȁ Lorg/rusherhack/core/setting/BooleanSetting;
      // c16: new org/rusherhack/core/setting/BooleanSetting
      // c19: aload 0
      // c1a: dup
      // c1b: pop2
      // c1c: dup
      // c1d: sipush 12499
      // c20: ldc2_w 6754265469394698488
      // c23: lload 1
      // c24: lxor
      // c25: pop2
      // c26: pop
      // c27: ldc_w "q'R+_/N:O"
      // c2a: ldc2_w -3424762437690451268
      // c2d: lload 1
      // c2e: pop2
      // c2f: pop2
      // c30: checkcast java/lang/String
      // c33: pop
      // c34: ldc_w "Withers"
      // c37: bipush 5
      // c38: bipush 2
      // c39: ishr
      // c3a: dup
      // c3b: dup
      // c3c: pop2
      // c3d: ldc2_w -3424301916708892102
      // c40: lload 1
      // c41: pop2
      // c42: pop2
      // c43: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // c46: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // c49: putfield org/rusherhack/client/impl/Module_78B2C1.Я Lorg/rusherhack/core/setting/BooleanSetting;
      // c4c: new org/rusherhack/core/setting/NullSetting
      // c4f: aload 0
      // c50: dup
      // c51: pop2
      // c52: dup
      // c53: sipush 20874
      // c56: ldc2_w 5741631884885008768
      // c59: lload 1
      // c5a: lxor
      // c5b: pop2
      // c5c: pop
      // c5d: ldc_w "g,J(q!@4D?R"
      // c60: ldc2_w -3424146115705304710
      // c63: lload 1
      // c64: pop2
      // c65: pop2
      // c66: checkcast java/lang/String
      // c69: pop
      // c6a: ldc_w "Projectiles"
      // c6d: invokespecial org/rusherhack/core/setting/NullSetting.<init> (Ljava/lang/String;)V
      // c70: putfield org/rusherhack/client/impl/Module_78B2C1.Л Lorg/rusherhack/core/setting/NullSetting;
      // c73: new org/rusherhack/core/setting/BooleanSetting
      // c76: aload 0
      // c77: dup
      // c78: pop2
      // c79: dup
      // c7a: bipush 29
      // c7c: ldc2_w 1909905174076485676
      // c7f: lload 1
      // c80: lxor
      // c81: pop2
      // c82: pop
      // c83: ldc_w "Damage"
      // c86: ldc2_w -3424762437690451268
      // c89: lload 1
      // c8a: pop2
      // c8b: pop2
      // c8c: checkcast java/lang/String
      // c8f: pop
      // c90: ldc_w "Fireballs"
      // c93: bipush 5
      // c94: bipush 2
      // c95: ishr
      // c96: dup
      // c97: dup
      // c98: pop2
      // c99: ldc2_w -3424301916708892102
      // c9c: lload 1
      // c9d: pop2
      // c9e: pop2
      // c9f: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // ca2: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // ca5: putfield org/rusherhack/client/impl/Module_78B2C1.ƽ Lorg/rusherhack/core/setting/BooleanSetting;
      // ca8: new org/rusherhack/core/setting/EnumSetting
      // cab: aload 0
      // cac: dup
      // cad: pop2
      // cae: dup
      // caf: sipush 18662
      // cb2: ldc2_w 2660217688431311069
      // cb5: lload 1
      // cb6: lxor
      // cb7: pop2
      // cb8: pop
      // cb9: ldc_w "Movement"
      // cbc: ldc2_w -3424146115705304710
      // cbf: lload 1
      // cc0: pop2
      // cc1: pop2
      // cc2: checkcast java/lang/String
      // cc5: pop
      // cc6: ldc_w "Minecarts"
      // cc9: ldc2_w -3424946599146890091
      // ccc: lload 1
      // ccd: pop2
      // cce: pop2
      // ccf: getstatic org/rusherhack/client/impl/Enum_AB6EC6.OFF Lorg/rusherhack/client/impl/Enum_AB6EC6;
      // cd2: invokespecial org/rusherhack/core/setting/EnumSetting.<init> (Ljava/lang/String;Ljava/lang/Enum;)V
      // cd5: putfield org/rusherhack/client/impl/Module_78B2C1.а Lorg/rusherhack/core/setting/EnumSetting;
      // cd8: new org/rusherhack/core/setting/NumberSetting
      // cdb: aload 0
      // cdc: dup
      // cdd: pop2
      // cde: dup
      // cdf: sipush 26325
      // ce2: ldc2_w 702748361541457607
      // ce5: lload 1
      // ce6: lxor
      // ce7: pop2
      // ce8: pop
      // ce9: ldc_w "Radius"
      // cec: ldc2_w -3424762437690451268
      // cef: lload 1
      // cf0: pop2
      // cf1: pop2
      // cf2: checkcast java/lang/String
      // cf5: pop
      // cf6: ldc_w "FakePlayers"
      // cf9: ldc_w 5.0
      // cfc: ldc2_w -3423963043913500252
      // cff: lload 1
      // d00: pop2
      // d01: pop2
      // d02: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // d05: ldc_w 0.1
      // d08: ldc2_w -3423963043913500252
      // d0b: lload 1
      // d0c: pop2
      // d0d: pop2
      // d0e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // d11: ldc_w 10.0
      // d14: ldc2_w -3423963043913500252
      // d17: lload 1
      // d18: pop2
      // d19: pop2
      // d1a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // d1d: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // d20: aload 0
      // d21: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_78B2C1;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_78B2C1.lambda$new$0 ()Z, ()Z ]
      // d26: ldc2_w -3423604437042338471
      // d29: lload 1
      // d2a: pop2
      // d2b: pop2
      // d2c: checkcast java/util/function/BooleanSupplier
      // d2f: invokevirtual org/rusherhack/core/setting/NumberSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/NumberSetting;
      // d32: putfield org/rusherhack/client/impl/Module_78B2C1.œ Lorg/rusherhack/core/setting/NumberSetting;
      // d35: astore 3
      // d36: new org/rusherhack/core/setting/NumberSetting
      // d39: aload 0
      // d3a: dup
      // d3b: pop2
      // d3c: dup
      // d3d: sipush 7820
      // d40: ldc2_w 5339129621820206740
      // d43: lload 1
      // d44: lxor
      // d45: pop2
      // d46: pop
      // d47: ldc_w "r=D(E"
      // d4a: ldc2_w -3424146115705304710
      // d4d: lload 1
      // d4e: pop2
      // d4f: pop2
      // d50: checkcast java/lang/String
      // d53: pop
      // d54: ldc_w "Speed"
      // d57: fconst_1
      // d58: ldc2_w -3423963043913500252
      // d5b: lload 1
      // d5c: pop2
      // d5d: pop2
      // d5e: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // d61: ldc_w 0.1
      // d64: ldc2_w -3423963043913500252
      // d67: lload 1
      // d68: pop2
      // d69: pop2
      // d6a: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // d6d: ldc_w 5.0
      // d70: ldc2_w -3423963043913500252
      // d73: lload 1
      // d74: pop2
      // d75: pop2
      // d76: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // d79: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // d7c: aload 0
      // d7d: dup_x1
      // d7e: invokedynamic getAsBoolean (Lorg/rusherhack/client/impl/Module_78B2C1;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/impl/Module_78B2C1.lambda$new$1 ()Z, ()Z ]
      // d83: ldc2_w -3423604437042338471
      // d86: lload 1
      // d87: pop2
      // d88: pop2
      // d89: checkcast java/util/function/BooleanSupplier
      // d8c: invokevirtual org/rusherhack/core/setting/NumberSetting.setVisibility (Ljava/util/function/BooleanSupplier;)Lorg/rusherhack/core/setting/NumberSetting;
      // d8f: putfield org/rusherhack/client/impl/Module_78B2C1.ѓ Lorg/rusherhack/core/setting/NumberSetting;
      // d92: aload 0
      // d93: dup
      // d94: ldc2_w -3430219598145740163
      // d97: lload 1
      // d98: pop2
      // d99: pop2
      // d9a: putstatic org/rusherhack/client/impl/Module_78B2C1.ҹ Lorg/rusherhack/client/impl/Module_78B2C1;
      // d9d: ldc2_w -3429661135502919389
      // da0: lload 1
      // da1: pop2
      // da2: pop2
      // da3: getfield org/rusherhack/client/impl/Module_78B2C1.Л Lorg/rusherhack/core/setting/NullSetting;
      // da6: bipush 4
      // da7: bipush 1
      // da8: dup
      // da9: pop2
      // daa: anewarray 264
      // dad: bipush 1
      // dae: dup
      // daf: pop2
      // db0: dup
      // db1: bipush 3
      // db2: bipush 4
      // db3: iand
      // db4: bipush 1
      // db5: dup
      // db6: pop2
      // db7: aload 0
      // db8: ldc2_w -3430176581502984865
      // dbb: lload 1
      // dbc: pop2
      // dbd: pop2
      // dbe: getfield org/rusherhack/client/impl/Module_78B2C1.ƽ Lorg/rusherhack/core/setting/BooleanSetting;
      // dc1: aastore
      // dc2: dup
      // dc3: bipush 4
      // dc4: bipush 5
      // dc5: ixor
      // dc6: dup
      // dc7: dup
      // dc8: pop2
      // dc9: aload 0
      // dca: ldc2_w -3423366851076779919
      // dcd: lload 1
      // dce: pop2
      // dcf: pop2
      // dd0: getfield org/rusherhack/client/impl/Module_78B2C1.а Lorg/rusherhack/core/setting/EnumSetting;
      // dd3: aastore
      // dd4: dup
      // dd5: bipush 2
      // dd6: bipush 1
      // dd7: dup
      // dd8: pop2
      // dd9: aload 0
      // dda: ldc2_w -3431014160269774377
      // ddd: lload 1
      // dde: pop2
      // ddf: pop2
      // de0: getfield org/rusherhack/client/impl/Module_78B2C1.œ Lorg/rusherhack/core/setting/NumberSetting;
      // de3: aastore
      // de4: dup
      // de5: bipush 3
      // de6: bipush 1
      // de7: dup
      // de8: pop2
      // de9: aload 0
      // dea: ldc2_w -3424819951946772060
      // ded: lload 1
      // dee: pop2
      // def: pop2
      // df0: getfield org/rusherhack/client/impl/Module_78B2C1.ѓ Lorg/rusherhack/core/setting/NumberSetting;
      // df3: aastore
      // df4: ldc2_w -3430954031074732266
      // df7: lload 1
      // df8: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_78B2C1.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dfd: aload 0
      // dfe: bipush 2
      // dff: bipush 3
      // e00: ixor
      // e01: dup
      // e02: dup
      // e03: pop2
      // e04: anewarray 264
      // e07: bipush 1
      // e08: dup
      // e09: pop2
      // e0a: dup
      // e0b: bipush 3
      // e0c: bipush 2
      // e0d: ishr
      // e0e: bipush 1
      // e0f: dup
      // e10: pop2
      // e11: aload 0
      // e12: ldc2_w -3429661135502919389
      // e15: lload 1
      // e16: pop2
      // e17: pop2
      // e18: getfield org/rusherhack/client/impl/Module_78B2C1.Л Lorg/rusherhack/core/setting/NullSetting;
      // e1b: aastore
      // e1c: ldc2_w -3424606033437120324
      // e1f: lload 1
      // e20: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_78B2C1.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e25: aload 3
      // e26: ifnonnull e60
      // e29: ldc2_w -3424104140375302473
      // e2c: lload 1
      // e2d: pop2
      // e2e: pop2
      // e2f: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // e32: ifeq e56
      // e35: goto e45
      // e38: ldc2_w -3423374926847462509
      // e3b: lload 1
      // e3c: pop2
      // e3d: pop2
      // e3e: checkcast net/minecraft/class_151
      // e41: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // e44: athrow
      // e45: bipush 0
      // e46: goto e57
      // e49: ldc2_w -3423374926847462509
      // e4c: lload 1
      // e4d: pop2
      // e4e: pop2
      // e4f: checkcast net/minecraft/class_151
      // e52: invokestatic org/rusherhack/client/impl/Module_78B2C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // e55: athrow
      // e56: bipush 1
      // e57: ldc2_w -3424543379830467822
      // e5a: lload 1
      // e5b: pop2
      // e5c: pop2
      // e5d: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // e60: return
   }

   static {
      b();
      long var5 = a ^ 9489330050907L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[67];
      int var12 = 0;
      String var11 = "ú$Å\u008d0Õ\u0004µ\u0087Æ\u0017Åj\u0006G\u0000 ñ\u001dóY\u0018\u000fÚô^\u0006¹\u0087\u0086I»è\nçWHáÌé>g\u0007YÏ÷\u0094 ;\u0018\u009bz!Ö\u0006\u001c(ü\u007fØÔ°ÜÅV\u009a-¤\u0016\u008cM\u009fP&\u0018HÛØ\u0006ËÆ«\u0089å\u0098aù\t%ÊÛ|\u0014¾T@ÿ\u0019\n\u0018¡AìHÜ&Ó\u0092TA#¿mÇV\u0097\u000e*î\u009cþ%\u0081P0M\u0095\u008d\u0007Ël\u008b«¿\u008dÿ_k\u0096ÞÊ['®\u0093°TçÐ¬<\u0085À¡\u0002L<r\u0092ª\u009bõpíá8u8c/Do¹\u0018rF\u008d\u0017®]Ì\n×ïìI\u0010e¶èo¹\u0095|\u009dX \u0081\u0018HZa¿fÈ\u0088õ\u009b%`ù½û(ÞÜO½J#\u0081U\u0080\u0010ÌÝ¦½E®\u0091Î\u009f»-Ä5\u00ad\u000eg\u0010ã_ýý]lÝ\u008f\u0010\u0011Ñ\u0096%zöÄ\u0010¤{\n1i\u0013oPÎ\u0011\u0017<u\b-\u001f\u0010ÐÄÎÂ\u008cá\u008fÀ\u00056.¢\u0096CÏ{ \u001eØZpr]\u008c{X°\u0011´»\u0095äÏ\u0007WJÔg\u0005\u000e\u000bá»pÊ\u0080ý:,\u0018¢\u009aw[&\u0081°iÁ5¨Ö\u000e>\u0085ÄëuÏ¢uKMþ\u0010\u0092òA®¦ØqC@·Þ\"¿Aâ#\u0010ë\t\u001f\b½\u009eú\u008a8A\u0089ÃÆÆ»³\u0010\rÄ\u008cë0½é®9ø\u008cöu\u008c\u009a\u0083\u0010Fµ¬\u001b@g[¦\u0001\u0007¸tëvl\u0014 ØÜ\u00863c±-¦Ð\u0007\u009fx\u0004ñºÍ¤Ñ\u00994°í«ðú\u0099zh ì!â\u0010|[\u009e\u0019³\u0006½\"×\u0013,!¬^åè\u0018\u000f¶;\u0006Ø@\u008a§\u0090)ËÓX\u001c\u0085\u0019~£BË°Ø\u0083\u0019\u0010\u000fÀ\u008dù\\Â\u000bô\u0003ö¾NúHÁv £Îô¼I\fðÏã\u009a\u0085!²Î\u0092ðd\n¬\u0011ÉZ+½\u0016º\u008c¹×êÑî\u0010xÚ3ZÂ\u001fÍWè\u0086\u0093¥ \u008f&ª \u0017\u00816Q\u0096æãÉCýçÈ*õ£¼\u0094n\u0010\u00ad1Bë\bÿ\b\u0080*eh¸Ö\u0018µ,ñôe8>w.+%4¶\u0001\u000b\u0013Z\u0018$i¦rC\u00ad\u0010ëìõ½ê\u0016]òº\u0018\u001e°º¦V8\u0018\u008ah]\u0000_h¾\u0093ªÑò7óK\u0002=\u0093ñøý\u0083\u0099\u0084ú \u00885\u008d\u001a)?-ûÑ\u0005Éþ~×jNÎ\u008dû\u0087Ìà\u009e·!ãâ£t\u0083Qk \u007fð?kp$\u0097+*º¯é\u0084Z\u0093´¡-m¥\u0000\u0000Æ[×ä\u009a2Ò÷Åé\u0010fÚ\u009f\u0006ªm³¦kÎÄlo\u009f«\u009b ;`P\u0088ª&·3¦ü®\u0010É|?sH\u0099ã\u0084P,m¶Ì\u0002\u0000\u008bq\u008br\u008e\u0018\nó´ïlæ#\u0006rZ\u0083dõ»½Øµ\u0096ytNj\r_ \u00065!\f\t\u008e\u008fÁ$wçZg\u000eÊ\u009f\u0082\u008c\u009e \u00185Èþåüä\u001dë°Ý\u0007\u0010ï©T\u009d9³c\u0006+\u0014nMhf\u0015S YB\u00938©%J=\u001f¾\u001cÙÊÔ\u001e¶±\u0016\u009a<âè´\u0091Ý¸ü\u0080\u000b±¼6\u0010\u001f<È:\u0090Ñ\u0081YÎ[W4Î\u007f3\u0015\u0018nMõ\\n\u000f\u009e{cP§Æ\u0092Ú\u0099\u008dgö&\bÔ\u0096A\u0096 \u0084©çµð\u00974NÒÓ\fÒÆ}/çïÝ\u0088\u0003\u008f\u009dÎN\u0088d±õÃ^\u0017z\u0010Û£|\\\u000fÛ¤\u007f\u009d \u0086\u0015}\u0016\u0090Å\u0010U\u0097P ¬×]\u000e\u0089p\u0011óLöÉ\u0084\u0018\u0098\u0000¢ºO\u0082\u000eá9\u0094ù\u009f9EÎñ\rr6àiÏ\u008cÙ\u0010\n\b\u0005ÅÐØ@(\u0004ê\u0089\u0011¤°½\u0085\u0010Í¤ú\u0005h\u0019µ\u009b\u0010Yz¬dwÏh j·ÄÌz\u0096\fNÃïÓØí\u0014^Æ±u©=»¤>°\u0081IÍúEÞ:e\u0010|a\u008dw°RfA\u0098{\u0016\u0096\u000eë5\u001b\u0010\u009a\u0006\u000f\u008fåV¯BÛ\u00917XÑí®|\u0010S{3¦t®Y\u0087\":Ç\\§-\u009b§ cv\u0014x½\u0002\u0083²W7°ã¢\u0004 \u0086Éïçó\u0090\u001d·!=¬\u0083¦¨ÒÒë\u0018r\u0004ïn\u009ebQz6J^6ô¹¦-÷¸ \"Þ\u0096²¤\u0010q«as&C\u0096O¤\u008dýW4«ý\u001b\u0018\u000e\u007f\u0086ýd®§\u00847¸KÿãM\u008c\u001eM0\u0088ò\u0018á9\u001c\u0010e\u0015,¯¡®\\\u001d\u000eüG\\|CÍ\u009a\u0010®Q®j#£\u0093®~µ\u0080\u0080Ø¬ní\u0010\u0084Ã3I9Ô\tò\u0093V,áÓÇþ\u0087\u0010\f\f\u0085ÜµñHØ3\u0012NØZ§i\u0006\u00105z\u0091§¤s\u0012´\u0010\rT\u008cøÏ,¸ ³\u000f#s^\u0093âIÀÂ\u0017z\u0001´É`öý*\n¯\u009eQ¡Zí \u000böãã³ ì\rÅ÷\u008c\u0014*\u0010\u0082\u001eã>\u0011in0\u0010ÌyN\u001d^ì¯õi\u0087¬ÊrSÅ\u0010®\f\u0016·-\\:gÈ\u0016roÈr+\u009b\u0010ÿÎ\u0089è\u0014ô§«²ç@Ô>ùxQ\u0010ß1\u0007\u009bÈ_óØfWøF\u0000\u0010ê\u0099\u0010\u0093\u000e\u00adêÆ\u007fqÙ¸!\"\u0089ìEè\u008c\u0010º\u0081\u0005¨9p×\u0001\u0010rwó\u0017,\u009a\u0087 a+½\u008eË¨\u009b\u009ba\u0095å¡ÓÑ\u0099ÎG1At\u0019C\u0086ü¹ì\u001c¢\u0012»\u009e&";
      int var13 = "ú$Å\u008d0Õ\u0004µ\u0087Æ\u0017Åj\u0006G\u0000 ñ\u001dóY\u0018\u000fÚô^\u0006¹\u0087\u0086I»è\nçWHáÌé>g\u0007YÏ÷\u0094 ;\u0018\u009bz!Ö\u0006\u001c(ü\u007fØÔ°ÜÅV\u009a-¤\u0016\u008cM\u009fP&\u0018HÛØ\u0006ËÆ«\u0089å\u0098aù\t%ÊÛ|\u0014¾T@ÿ\u0019\n\u0018¡AìHÜ&Ó\u0092TA#¿mÇV\u0097\u000e*î\u009cþ%\u0081P0M\u0095\u008d\u0007Ël\u008b«¿\u008dÿ_k\u0096ÞÊ['®\u0093°TçÐ¬<\u0085À¡\u0002L<r\u0092ª\u009bõpíá8u8c/Do¹\u0018rF\u008d\u0017®]Ì\n×ïìI\u0010e¶èo¹\u0095|\u009dX \u0081\u0018HZa¿fÈ\u0088õ\u009b%`ù½û(ÞÜO½J#\u0081U\u0080\u0010ÌÝ¦½E®\u0091Î\u009f»-Ä5\u00ad\u000eg\u0010ã_ýý]lÝ\u008f\u0010\u0011Ñ\u0096%zöÄ\u0010¤{\n1i\u0013oPÎ\u0011\u0017<u\b-\u001f\u0010ÐÄÎÂ\u008cá\u008fÀ\u00056.¢\u0096CÏ{ \u001eØZpr]\u008c{X°\u0011´»\u0095äÏ\u0007WJÔg\u0005\u000e\u000bá»pÊ\u0080ý:,\u0018¢\u009aw[&\u0081°iÁ5¨Ö\u000e>\u0085ÄëuÏ¢uKMþ\u0010\u0092òA®¦ØqC@·Þ\"¿Aâ#\u0010ë\t\u001f\b½\u009eú\u008a8A\u0089ÃÆÆ»³\u0010\rÄ\u008cë0½é®9ø\u008cöu\u008c\u009a\u0083\u0010Fµ¬\u001b@g[¦\u0001\u0007¸tëvl\u0014 ØÜ\u00863c±-¦Ð\u0007\u009fx\u0004ñºÍ¤Ñ\u00994°í«ðú\u0099zh ì!â\u0010|[\u009e\u0019³\u0006½\"×\u0013,!¬^åè\u0018\u000f¶;\u0006Ø@\u008a§\u0090)ËÓX\u001c\u0085\u0019~£BË°Ø\u0083\u0019\u0010\u000fÀ\u008dù\\Â\u000bô\u0003ö¾NúHÁv £Îô¼I\fðÏã\u009a\u0085!²Î\u0092ðd\n¬\u0011ÉZ+½\u0016º\u008c¹×êÑî\u0010xÚ3ZÂ\u001fÍWè\u0086\u0093¥ \u008f&ª \u0017\u00816Q\u0096æãÉCýçÈ*õ£¼\u0094n\u0010\u00ad1Bë\bÿ\b\u0080*eh¸Ö\u0018µ,ñôe8>w.+%4¶\u0001\u000b\u0013Z\u0018$i¦rC\u00ad\u0010ëìõ½ê\u0016]òº\u0018\u001e°º¦V8\u0018\u008ah]\u0000_h¾\u0093ªÑò7óK\u0002=\u0093ñøý\u0083\u0099\u0084ú \u00885\u008d\u001a)?-ûÑ\u0005Éþ~×jNÎ\u008dû\u0087Ìà\u009e·!ãâ£t\u0083Qk \u007fð?kp$\u0097+*º¯é\u0084Z\u0093´¡-m¥\u0000\u0000Æ[×ä\u009a2Ò÷Åé\u0010fÚ\u009f\u0006ªm³¦kÎÄlo\u009f«\u009b ;`P\u0088ª&·3¦ü®\u0010É|?sH\u0099ã\u0084P,m¶Ì\u0002\u0000\u008bq\u008br\u008e\u0018\nó´ïlæ#\u0006rZ\u0083dõ»½Øµ\u0096ytNj\r_ \u00065!\f\t\u008e\u008fÁ$wçZg\u000eÊ\u009f\u0082\u008c\u009e \u00185Èþåüä\u001dë°Ý\u0007\u0010ï©T\u009d9³c\u0006+\u0014nMhf\u0015S YB\u00938©%J=\u001f¾\u001cÙÊÔ\u001e¶±\u0016\u009a<âè´\u0091Ý¸ü\u0080\u000b±¼6\u0010\u001f<È:\u0090Ñ\u0081YÎ[W4Î\u007f3\u0015\u0018nMõ\\n\u000f\u009e{cP§Æ\u0092Ú\u0099\u008dgö&\bÔ\u0096A\u0096 \u0084©çµð\u00974NÒÓ\fÒÆ}/çïÝ\u0088\u0003\u008f\u009dÎN\u0088d±õÃ^\u0017z\u0010Û£|\\\u000fÛ¤\u007f\u009d \u0086\u0015}\u0016\u0090Å\u0010U\u0097P ¬×]\u000e\u0089p\u0011óLöÉ\u0084\u0018\u0098\u0000¢ºO\u0082\u000eá9\u0094ù\u009f9EÎñ\rr6àiÏ\u008cÙ\u0010\n\b\u0005ÅÐØ@(\u0004ê\u0089\u0011¤°½\u0085\u0010Í¤ú\u0005h\u0019µ\u009b\u0010Yz¬dwÏh j·ÄÌz\u0096\fNÃïÓØí\u0014^Æ±u©=»¤>°\u0081IÍúEÞ:e\u0010|a\u008dw°RfA\u0098{\u0016\u0096\u000eë5\u001b\u0010\u009a\u0006\u000f\u008fåV¯BÛ\u00917XÑí®|\u0010S{3¦t®Y\u0087\":Ç\\§-\u009b§ cv\u0014x½\u0002\u0083²W7°ã¢\u0004 \u0086Éïçó\u0090\u001d·!=¬\u0083¦¨ÒÒë\u0018r\u0004ïn\u009ebQz6J^6ô¹¦-÷¸ \"Þ\u0096²¤\u0010q«as&C\u0096O¤\u008dýW4«ý\u001b\u0018\u000e\u007f\u0086ýd®§\u00847¸KÿãM\u008c\u001eM0\u0088ò\u0018á9\u001c\u0010e\u0015,¯¡®\\\u001d\u000eüG\\|CÍ\u009a\u0010®Q®j#£\u0093®~µ\u0080\u0080Ø¬ní\u0010\u0084Ã3I9Ô\tò\u0093V,áÓÇþ\u0087\u0010\f\f\u0085ÜµñHØ3\u0012NØZ§i\u0006\u00105z\u0091§¤s\u0012´\u0010\rT\u008cøÏ,¸ ³\u000f#s^\u0093âIÀÂ\u0017z\u0001´É`öý*\n¯\u009eQ¡Zí \u000böãã³ ì\rÅ÷\u008c\u0014*\u0010\u0082\u001eã>\u0011in0\u0010ÌyN\u001d^ì¯õi\u0087¬ÊrSÅ\u0010®\f\u0016·-\\:gÈ\u0016roÈr+\u009b\u0010ÿÎ\u0089è\u0014ô§«²ç@Ô>ùxQ\u0010ß1\u0007\u009bÈ_óØfWøF\u0000\u0010ê\u0099\u0010\u0093\u000e\u00adêÆ\u007fqÙ¸!\"\u0089ìEè\u008c\u0010º\u0081\u0005¨9p×\u0001\u0010rwó\u0017,\u009a\u0087 a+½\u008eË¨\u009b\u009ba\u0095å¡ÓÑ\u0099ÎG1At\u0019C\u0086ü¹ì\u001c¢\u0012»\u009e&"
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
                     e = new String[67];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -4015318866551232115L;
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
                     g = var30;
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

                  var11 = "N<¸¼ý\")HVA\u0010Õ9RÄl\u0096\u0000g¬\u0088³Å\u0097þÅf¨á\u0084ø\u0099\u0010\u00adÇG\u0087B_Q¬`¥¬â¿~W\u0097";
                  var13 = "N<¸¼ý\")HVA\u0010Õ9RÄl\u0096\u0000g¬\u0088³Å\u0097þÅf¨á\u0084ø\u0099\u0010\u00adÇG\u0087B_Q¬`¥¬â¿~W\u0097".length();
                  var10 = ' ';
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 8271;
      if (e[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])f.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_78B2C1", var10);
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
         e[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return e[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_78B2C1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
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
               case 0 -> 34;
               case 1 -> 1;
               case 2 -> 43;
               case 3 -> 3;
               case 4 -> 17;
               case 5 -> 38;
               case 6 -> 18;
               case 7 -> 19;
               case 8 -> 62;
               case 9 -> 60;
               case 10 -> 9;
               case 11 -> 37;
               case 12 -> 63;
               case 13 -> 13;
               case 14 -> 12;
               case 15 -> 20;
               case 16 -> 40;
               case 17 -> 31;
               case 18 -> 24;
               case 19 -> 50;
               case 20 -> 33;
               case 21 -> 42;
               case 22 -> 30;
               case 23 -> 54;
               case 24 -> 25;
               case 25 -> 45;
               case 26 -> 22;
               case 27 -> 36;
               case 28 -> 2;
               case 29 -> 46;
               case 30 -> 41;
               case 31 -> 4;
               case 32 -> 55;
               case 33 -> 57;
               case 34 -> 14;
               case 35 -> 15;
               case 36 -> 39;
               case 37 -> 59;
               case 38 -> 61;
               case 39 -> 5;
               case 40 -> 16;
               case 41 -> 35;
               case 42 -> 58;
               case 43 -> 11;
               case 44 -> 52;
               case 45 -> 49;
               case 46 -> 47;
               case 47 -> 53;
               case 48 -> 51;
               case 49 -> 10;
               case 50 -> 26;
               case 51 -> 0;
               case 52 -> 23;
               case 53 -> 32;
               case 54 -> 29;
               case 55 -> 21;
               case 56 -> 8;
               case 57 -> 56;
               case 58 -> 6;
               case 59 -> 44;
               case 60 -> 7;
               case 61 -> 48;
               case 62 -> 27;
               default -> 28;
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
      j[0] = "S\u0016\r\n6IS\u0016\u001aV:FI]\u001aH:SN,L\u0017n\u0014";
      j[1] = "}\u0017',:[}\u00170p6Tg\\0n6A`-b2b\n ";
      j[2] = "`\u001e=yoo`\u001e*%c`zU*;cu}$}o1>";
      j[3] = "\u0010kgkt\n\u0010kp7x\u0005\n p)x\u0010\rQ\"v)Z";
      j[4] = boolean.class;
      k[4] = "java/lang/Boolean";
      j[5] = "IF=\u001e{EIF*BwJS\r*\\w_T|z\u0001&";
      j[6] = "P( NLNP(7\u0012@AJc7\f@TM\u0012cT\u0017";
      j[7] = "\u001c\u0013h\u0012v$\u001c\u0013\u007fNz+\u0006X\u007fPz>\u0001)-\f.tK";
      j[8] = "1Fx)P\u00171Fou\\\u0018+\rok\\\r,|=1\u000fF";
      j[9] = float.class;
      k[9] = "java/lang/Float";
      j[10] = "`BTu\bt|XV)\u0012`l[\u001d8\u0016hj^Gu\u0013l\u007f\\\u001dȂ";
      j[11] = "<{J#VK\u0015BV9T\u0017\u000fVF:\u001f\u0006\bE@\u007fB\u0000\u0013CL?VK4RQ%X\u000b\u0000\f";
      j[12] = "\nT\u001e1N\u0015\u0016N\u001cmT\u0001\u0006MW|P\t\u0000H\r1U\r\u0015JWи";
      j[13] = "%\n=hV\u0015%\n*4Z\u001a?A**Z\u000f80xs\n";
      j[14] = "\u0012\u0005\u0015y;2\u0012\u0005\u0002%7=\bN\u0002;7(\u000f?Pcoh";
      j[15] = "CuA\u001a#DCuVF/KY>VX/^^O\u0004\u0007~\u0015";
      j[16] = "\b\fmgSS\u0014\u0016o;IG\u0004\u0015$*MO\u0002\u0010~g@V\u000ePM%ND\u0006\u0012y";
      j[17] = "8RP\u000bI78RGWE8\"\u0019GIE-%h\u0010\u001d\u0017h";
      j[18] = int.class;
      k[18] = "java/lang/Integer";
      j[19] = void.class;
      k[19] = "java/lang/Void";
      j[20] = "'i8gWt'i/;[{=\"/%[n:Stx\u000e.";
      j[21] = "-uTI+4-uC\u0015';7>C\u000b'.0O\u0011^uj";
      j[22] = "\u0000\u001a\fKWK\u0000\u001a\u001b\u0017[D\u001aQ\u001b\t[Q\u001d IW\u0002\u0010";
      j[23] = ")\u000f\u00168)o)\u000f\u0001d%`3D\u0001z%u45S$}1";
      j[24] = "\r\u0016\u0019(bR\u0011\f\u001btxF\u0001\u000fPe|N\u0007\n\n(qW\u000bJ\u001bpuI\u0016\u0017PhuS\u0015\u000b\fm>b\u0014\u0001\u0010r@F\u0001\u000f\u001br";
      j[25] = "\u0005E`;\"\"\u0005Ewg.-\u001f\u000ewy.8\u0018\u007f& v}";
      j[26] = long.class;
      k[26] = "java/lang/Long";
      j[27] = "TE\u0014\u0016\u0016-TE\u0003J\u001a\"N\u000e\u0003T\u001a7I\u007fV\u000bC";
      j[28] = "~zJK\u0014\u0011b`H\u0017\u000e\u0005rc\u0003\u0006\t\u0016t&^\u0000\u0012\u0010xfJK5\u0001e|D\u000b\u0001";
      j[29] = "\u0016\u0004G\u0002\u001eZ\u001d\u000bVM\u007fT\u0016\u0000R\u0017";
      j[30] = "k\u0006\u001f\u000f~*w\u001c\u001dSd>g\u001fVBc-aZ\u000bDx+m\u001a\u001f\u000fI1q\u0019+Dx+m\u001a\u001f";
      j[31] = "\u001cI@U+2\u0000SB\t1&\u0010P\t\u00185.\u0016USU0*\u0003W\tѐ";
      j[32] = "\u0003e\u0003ga}\u001f\u007f\u0001;{i\u000f|J*\u007fa\ty\u0010grx\u00059\u0002,r|\u0019e\u0001g~g\bb\b,=E\u0003s\u0011%vK\rc\u0001.|z\u0015";
      j[33] = "\u0017\u0017PId\u0001\u001c\u0018A\u0006\f\u0001\u0012\u0017R";
      j[34] = "J?k%\u0000cV%iy\u001awF&\"h\u001dd@c\u007fn\u0006bL#k%<cH/iy!sQ9ee\u0015";
      j[35] = ";=c7fZ\u0012\u0004\u007f-d\u0006\b\u0010o./\u0017\u000f\u0003ikr\u0011\u0014\u0005e+fZ3\u0014x1h\u001a\u0007J";
      j[36] = "\r:r6)/\u0011 pj3;\u0001#;{4(\u0007ff}/.\u000b&r6\u00195\r$py5\t\u0007<aq5=";
      j[37] = "\u007fe\r1\"*c\u007f\u000fm8>s|D|?-u9\u0019z$+yy\r1\u001e*|{9z$+yy\r";
      j[38] = "Q\u0000\u001f )\u0012Z\u000f\u000eoE\u0011T\r\f i";
      j[39] = "-JeE3f1Pg\u0019)r!S,\b.a'\u0016a\u0004,~#VfE\u0002|/Uc\u0005%F6Qn\u0018";
      j[40] = "\"6'Rhs)96\u001d\u0015k:>?T";
      j[41] = "\u0011\u0017m]N`\r\ro\u0001Tt\u001d\u000e$\u0010P|\u001b\u000b~]]e\u0017Kl\u0016]a\u000b\u0017o]Qz\u001a\u0010f\u0016\u0012X\u0011\u0001\u007f\u001fY";
      j[42] = "/Y=RFN\u0006`!HD\u0012\u001ct1K\u000f\u0003\u001bg7\u000eR\u0005\u0000a;NFN'p&TH\u000e\u0013.";
      j[43] = "\nR\t\u000e:.\u0014Z\u0013Ar.\u000eP\u000b\u0006{5Nq\u0010\u0000x>\u0001],\u001ad+\fZ\u001a\u001d";
      j[44] = "4\u007faP\u000e\"(ec\f\u001468f(\u001d\u0010>>crP\u001d'2#s\n\u0015;(#i\u001c\u001628yuP/4)bj\u0012\u001e6)";
      j[45] = "<\u0019\u0010~>$c\u000eR+\u0003xm\tM!oJ=K\u0017v\u0003q:\u000bG(o'eLMF";
      j[46] = "xqNwaryi\u001bm\u0007řHu\u0002y}31q\u0013,u";
      j[47] = "\u0016!0;oML?vw\u0000\u0018\u0018\"Tvj*\u00192sjf\u001e\u000fNsi{\u001e\u001d(\u007fe~\u001ct\"14`\u001d\r5ridq";
      j[48] = "5>\u0017\u0000]cp\u007f\u0013=_1pc\tQmf=>V\r:e7y^B\\.rzQ=";
      j[49] = "ihy\u0014\\\u001ahp,\u000e:ӛY:*NQ\f);2\u001bK";
      j[50] = "6\u0014F#\u0007}7\f\u00139aƸ\u0006\u000e\u0015,\u0000hz\b\u0006!\u001f";
      j[51] = "\fKV1\u0010oH\nW<,oXI]?@]\u000b\u000e\u0003f\u0011\n\u000fV]&Pa\t_Q2,1^V\f\"Ag\u000b\f\u0001X";
      j[52] = "]\u001f\u001eS2RY\u001aK^^S\u0007\u0010F@\t\u0004YG\u001e,bQ[E\u001f\u0015=F\u0019\u0010";
      j[53] = "|vF\u0005ws(\u007f\u0005\\\u0007&vsG2>w/)?\t=3{xS_btq\u0016";
      j[54] = ".\"i\u0014l&t</X\u0003u!1\bMgg!M5H:pqs0\u0019~qL";
      j[55] = "Q$9\u001f5\u001c\u001aa:\u0010J\u001f\u0005c#H&-V!y\u0012tzU%&C0@\u000f/*\u0012JA\u0003|rU'\u0017V&\u007f/";
      j[56] = "Q\")dli\u0005+j=\u001c2Q>0cp\u0000\u0000sh;%WQ: mp5C8.?\u001c9]$m\u007fl2Sx6\u0004";
      j[57] = "fS7ZDZgKb@\"йVI\u007fP\\F.Vd\u0000\u0019";
      j[58] = "N\\I0!@ER\u0015kZUMAOj6g\u001d\u0000\u0015<Z_\u001a\u0005\u0013o*\u0000NAT\r";
      j[59] = "W_(v7+\t\u001336UʒiQ4w:x\u000f]8r8\u0011";
      j[60] = "vyF\u0013\u0005Xc`\\\u0018;\nt~}\u0010P\u0006t~%\u0019@\u0015w\u007fW\u0004I\u000bk\u0002";
      j[61] = "\u0012;uW|{Y~vX\u0003xF|o\u0000oJ\u0014;5V2\u001d\u0016:j\u000by'L0fZ\u0003$\u0010z?\u0018eoUy0g";
      j[62] = "\u000e/S\f\u00114KnW1\u0013fKrM]!1\u0006/\u0013\bv0\\q\u001bK\u001bf\t+\u00161";
      j[63] = "ed;#D?aan.(>?kc0\u007fi`68\\I- :b&\u0015-&y";
      j[64] = "\u0001u\u000bN8I\u00073\u0016QJe%\u00161g\u0007.\u0001u\u000bN8I\u00073\u0016Q";
      j[65] = "\u001c,r}]0\b32ee#\n!bl\u00194\u001d\u0015nk\u00198\u0001!x\u0017\u0019;\u001c!jq\u00157\u0019#\u0003{[f\u0007\"zl\u0018;\u0003N";
      j[66] = "H9y*2~\u0012'?f]Ʀ*m-yl8G;x#aBFhyz1;Q+$~]";
      j[67] = "4_v#\u001ez H.2o&0O(6\u0003\u0014c\nxhox6Py+\u0002.c\ntQ";
      j[68] = "\u0004w#{\r5\u00021>d\u007f\u0015/\u0000RsF#\f<5u\u0000>\u0013";
      j[69] = "\u0003=u\u0010[\u000e\u0003wn\u00166\b\u0005{i\u001aZ:V>1L6V\u0003d8\u0007[\u0000V>5}";
      j[70] = "T[5h `UC`rFыd_yf<!\u001d[h34";
      j[71] = "@>\bmi|\\(\\m\u0007k=8Q-j8Y.\u0011s`GFsQpx#P3\u000fz\u0007";
      j[72] = "U3\u0006!{i\u000f-@m\u0014Ք7gRr%/Z1\u0007((U";
      j[73] = ",M?5{,w\t-%\u0018\u0000\r2\u001e\u001eDK,M?5{,w\t-%";
      j[74] = "r0@<-xd\"Sb\u0012b}:P4Ur\u0014`@$|!j:Q;+\u001cr0@<-xd\"Sb\u0012";
      j[75] = "qv{9\u0005 47\u007f\u0004\u0007r4+eh5%yv;?b&s12{\u0004m62=\u0004\u000e!w+n}\u0019b*/\u0002";
      j[76] = "D;\bd\u000baE#]~mp\u000f\u0019^t\u0011p\u00104|h\u0007\u0011\u001bc\u00013\u000faD7Etm*\u001f:\bu\u0000|J`\u0005\u000f";
      j[77] = "5[I2\u0006\u000e=\u0002\u0012ddM%[\u000f4#]L\u0004\u0019:UI!RL`X35[I2\u0006\u000e=\u0002\u0012dd";
      j[78] = "HK\u000ehRYL\b\u000e,0B\u001b\r\u000bv\\pKNR!0\u0019\u001b\f\u0005,NC\n\u0013R\u0011";
      j[79] = "\u001fh\u001b\u0002-\u001fX-\u0018Q\u001dRe-B^p\u0001\u0001;\u0002\u0000z~\u001efB\u0003b\u001a\b&\u001c\t\u001d";
      j[80] = ")d:Hc\u0006l%>uaTl9$\u0019S\u0006-`xL\u0004X|0,IjSi&*uh\u0007/9/\f\u007fDr=C";
      j[81] = "SXr\u007fY\u0001\fO0*d]\u0002H/ \boT\u000fvv\\8T_,v\u001eU\u0002\nv{d";
      j[82] = "LQ{\u0011,\rMI.\u000bJ\u0014|\u0002*C'\u001e\u0000O*C7}MSs\u0017)\u0001\u0000Ss\u0007J";
      j[83] = "b~i2&\u0018cf<(@ѐR\u007f$`}\u00018r#=1";
      j[84] = "<\u0017'i\u000bT(\u0000\u007fxz\b8\u0007y|\u0016:kB&\"zW6\u001bgg\u0011Q?\u0017s\u001bA\u00066Jcv\u0017SlG\u0019";
      j[85] = ";\u0001k\u0005p\u00053\u0005k\u0000\u000b\t?\u0005u\u0002g;lD,]\u000bW9\u001a$\u001ff\u0001l@)e";
      j[86] = "YM/:B\u0018\u000b\u001e,3|CX#t)@Y_Lp,\u0015T";
      j[87] = "\u007f\u0004]\u0016SA{\u0015\b\u001ebCt\u0005f\r\u0019Ys\u0018\\\r\u001eI\u0019\u0004\u0006\u0013\u0018\u0001`\u0013Z\t\b8\u007f\u0004]\u0016SA{\u0015\b\u001eb";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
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
               var12 = j(2067976184424276L, 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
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
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(2067976184424276L, 0L);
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
               var23 = j(2067976184424276L, 0L);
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
         if (var8 != 'F' && var8 != 211 && var8 != 'g' && var8 != 164) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 163) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 236) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'F') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 211) {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_78B2C1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
