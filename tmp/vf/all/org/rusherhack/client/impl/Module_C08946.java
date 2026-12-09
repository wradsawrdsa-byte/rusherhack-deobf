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
import net.minecraft.class_2596;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_C08946 extends ToggleableModule {
   private final EnumSetting<Enum_9F0B88> ύ;
   private final NumberSetting<Integer> Ԃ;
   private final BooleanSetting ǔ;
   private static final long a = C_D10D50.a(-8537589830807450505L, 6511851201817936526L, MethodHandles.lookup().lookupClass()).a(52313079685243L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[87];
   private static final String[] k = new String[87];

   @Subscribe
   private void ġ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_C08946.a J
      // 003: ldc2_w 87422194986209
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 4979882326446522573
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: ldc2_w 4979107928242913063
      // 019: lload 2
      // 01a: pop2
      // 01b: pop2
      // 01c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01f: ldc2_w 4972353884977244879
      // 022: lload 2
      // 023: pop2
      // 024: pop2
      // 025: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 028: ldc2_w 4980121129870551714
      // 02b: lload 2
      // 02c: pop2
      // 02d: pop2
      // 02e: invokevirtual net/minecraft/class_746.method_6115 ()Z
      // 031: aload 4
      // 033: ifnonnull 079
      // 036: ifeq 07c
      // 039: goto 049
      // 03c: ldc2_w 4974129717890976196
      // 03f: lload 2
      // 040: pop2
      // 041: pop2
      // 042: checkcast net/minecraft/class_151
      // 045: invokestatic org/rusherhack/client/impl/Module_C08946.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 048: athrow
      // 049: aload 5
      // 04b: ldc2_w 4980159483710854893
      // 04e: lload 2
      // 04f: pop2
      // 050: pop2
      // 051: getfield org/rusherhack/client/impl/Module_C08946.Ԃ Lorg/rusherhack/core/setting/NumberSetting;
      // 054: ldc2_w 4972319089003311011
      // 057: lload 2
      // 058: pop2
      // 059: pop2
      // 05a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 05d: checkcast java/lang/Integer
      // 060: ldc2_w 4972927410315219650
      // 063: lload 2
      // 064: pop2
      // 065: pop2
      // 066: invokevirtual java/lang/Integer.intValue ()I
      // 069: goto 079
      // 06c: ldc2_w 4974129717890976196
      // 06f: lload 2
      // 070: pop2
      // 071: pop2
      // 072: checkcast net/minecraft/class_151
      // 075: invokestatic org/rusherhack/client/impl/Module_C08946.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 078: athrow
      // 079: ifne 07d
      // 07c: return
      // 07d: ldc2_w 4979107928242913063
      // 080: lload 2
      // 081: pop2
      // 082: pop2
      // 083: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 086: ldc2_w 4972353884977244879
      // 089: lload 2
      // 08a: pop2
      // 08b: pop2
      // 08c: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 08f: ldc2_w 4980587634487566014
      // 092: lload 2
      // 093: pop2
      // 094: pop2
      // 095: invokevirtual net/minecraft/class_1309.method_6030 ()Lnet/minecraft/class_1799;
      // 098: dup
      // 099: ldc2_w 4980063295827902395
      // 09c: lload 2
      // 09d: pop2
      // 09e: pop2
      // 09f: invokevirtual net/minecraft/class_1799.method_7909 ()Lnet/minecraft/class_1792;
      // 0a2: astore 1
      // 0a3: ldc2_w 4973048168739445339
      // 0a6: lload 2
      // 0a7: pop2
      // 0a8: pop2
      // 0a9: checkcast net/minecraft/class_1799
      // 0ac: invokestatic org/rusherhack/client/api/utils/ItemUtils.isRangedWeapon (Lnet/minecraft/class_1799;)Z
      // 0af: aload 4
      // 0b1: ifnonnull 0e3
      // 0b4: ifne 0c8
      // 0b7: goto 0c7
      // 0ba: ldc2_w 4974129717890976196
      // 0bd: lload 2
      // 0be: pop2
      // 0bf: pop2
      // 0c0: checkcast net/minecraft/class_151
      // 0c3: invokestatic org/rusherhack/client/impl/Module_C08946.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c6: athrow
      // 0c7: return
      // 0c8: ldc2_w 4979107928242913063
      // 0cb: lload 2
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0d1: ldc2_w 4972353884977244879
      // 0d4: lload 2
      // 0d5: pop2
      // 0d6: pop2
      // 0d7: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0da: ldc2_w 4972406815779417259
      // 0dd: lload 2
      // 0de: pop2
      // 0df: pop2
      // 0e0: invokevirtual net/minecraft/class_1309.method_6048 ()I
      // 0e3: dup
      // 0e4: istore 0
      // 0e5: ldc2_w 4980843670945276259
      // 0e8: lload 2
      // 0e9: pop2
      // 0ea: pop2
      // 0eb: invokestatic net/minecraft/class_1753.method_7722 (I)F
      // 0ee: f2d
      // 0ef: ldc2_w 0.1
      // 0f2: dcmpl
      // 0f3: aload 4
      // 0f5: ifnonnull 10c
      // 0f8: iflt 1ba
      // 0fb: goto 10b
      // 0fe: ldc2_w 4974129717890976196
      // 101: lload 2
      // 102: pop2
      // 103: pop2
      // 104: checkcast net/minecraft/class_151
      // 107: invokestatic org/rusherhack/client/impl/Module_C08946.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10a: athrow
      // 10b: iload 0
      // 10c: aload 1
      // 10d: instanceof net/minecraft/class_1753
      // 110: aload 4
      // 112: ifnonnull 14e
      // 115: ifeq 13e
      // 118: goto 128
      // 11b: ldc2_w 4974129717890976196
      // 11e: lload 2
      // 11f: pop2
      // 120: pop2
      // 121: checkcast net/minecraft/class_151
      // 124: invokestatic org/rusherhack/client/impl/Module_C08946.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 127: athrow
      // 128: bipush 3
      // 129: bipush 1
      // 12a: dup
      // 12b: pop2
      // 12c: aload 5
      // 12e: goto 150
      // 131: ldc2_w 4974129717890976196
      // 134: lload 2
      // 135: pop2
      // 136: pop2
      // 137: checkcast net/minecraft/class_151
      // 13a: invokestatic org/rusherhack/client/impl/Module_C08946.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13d: athrow
      // 13e: sipush 23476
      // 141: ldc2_w 3998768703837233069
      // 144: lload 2
      // 145: lxor
      // 146: invokedynamic g (IJ)I bsm=org/rusherhack/client/impl/Module_C08946.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: bipush 1
      // 14c: dup
      // 14d: pop2
      // 14e: aload 5
      // 150: ldc2_w 4980159483710854893
      // 153: lload 2
      // 154: pop2
      // 155: pop2
      // 156: getfield org/rusherhack/client/impl/Module_C08946.Ԃ Lorg/rusherhack/core/setting/NumberSetting;
      // 159: ldc2_w 4972319089003311011
      // 15c: lload 2
      // 15d: pop2
      // 15e: pop2
      // 15f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 162: checkcast java/lang/Integer
      // 165: ldc2_w 4972927410315219650
      // 168: lload 2
      // 169: pop2
      // 16a: pop2
      // 16b: invokevirtual java/lang/Integer.intValue ()I
      // 16e: ldc2_w 4972713808571262577
      // 171: lload 2
      // 172: pop2
      // 173: pop2
      // 174: invokestatic java/lang/Math.max (II)I
      // 177: if_icmplt 1ba
      // 17a: ldc2_w 4979107928242913063
      // 17d: lload 2
      // 17e: pop2
      // 17f: pop2
      // 180: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 183: ldc2_w 4972775195375173842
      // 186: lload 2
      // 187: pop2
      // 188: pop2
      // 189: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 18c: ldc2_w 4979107928242913063
      // 18f: lload 2
      // 190: pop2
      // 191: pop2
      // 192: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 195: ldc2_w 4972353884977244879
      // 198: lload 2
      // 199: pop2
      // 19a: pop2
      // 19b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 19e: ldc2_w 4974049428397860749
      // 1a1: lload 2
      // 1a2: pop2
      // 1a3: pop2
      // 1a4: checkcast net/minecraft/class_1657
      // 1a7: invokevirtual net/minecraft/class_636.method_2897 (Lnet/minecraft/class_1657;)V
      // 1aa: goto 1ba
      // 1ad: ldc2_w 4974129717890976196
      // 1b0: lload 2
      // 1b1: pop2
      // 1b2: pop2
      // 1b3: checkcast net/minecraft/class_151
      // 1b6: invokestatic org/rusherhack/client/impl/Module_C08946.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b9: athrow
      // 1ba: return
   }

   public Module_C08946() {
      long var1 = a ^ 15599711791996L;
      int var10003 = 12649;
      long var10004 = 3062502405143285236L ^ var1;
      String var4 = C_86EDD6.p("z`O\\\\HnU");
      short var11 = 28481;
      long var10005 = 3119201473272583133L ^ var1;
      var10005 = 4800130562990587236L;
      super(var4, "Spam arrows", ModuleCategory.COMBAT);
      short var17 = 18698;
      long var10006 = 5726172591869474197L ^ var1;
      var10006 = 4800177076617107045L;
      String var18 = C_86EDD6.p("<enc:60362b7>");
      int var10008 = 1;
      long var10007 = 4800044823427371481L;
      Integer var26 = 3;
      int var28 = 5 >> 3;
      boolean var10009 = true;
      long var30 = 4800044823427371481L;
      Integer var29 = var28;
      var10008 = d<"g">(11984, 505481568368078165L ^ var1);
      boolean var10010 = true;
      long var32 = 4800044823427371481L;
      this.Ԃ = new NumberSetting<>(var18, var26, var29, var10008);
      short var12 = 12762;
      var10005 = 7047557191953796417L ^ var1;
      var10005 = 4793381065909736725L;
      var10005 = 4793300784739001280L;
      this.ύ = new EnumSetting<>("Spam arrows", Enum_9F0B88.OFF);
      var10003 = (short)22648;
      var10004 = 8748920497594705126L ^ var1;
      var10004 = 4800177076617107045L;
      String var6 = C_86EDD6.p("<enc:c34e260>");
      int var15 = 3 >> 2;
      boolean var27 = true;
      var10005 = 4792447106267334048L;
      BooleanSetting var10001 = new BooleanSetting(var6, Boolean.valueOf((boolean)var15));
      BooleanSupplier var10002 = () -> {
         long var1x = a ^ 43354689560801L;

         try {
            long var4x = 655501574351659050L;
            var4x = 648889092982039459L;
            Object var10000 = this.ύ.getValue();
            var4x = 655292388966754397L;
            if (var10000 != Enum_9F0B88.OFF) {
               int var7x = 2 ^ 3;
               return (boolean)(2 ^ 3);
            }
         } catch (class_151 var3x) {
            long var10001x = 650700271493924292L;
            throw a(var3x);
         }

         boolean var10002x = true;
         return false;
      };
      long var7 = 4800508642033138072L;
      this.ǔ = var10001.setVisibility(var10002);
      var10003 = 3 & 5;
      Setting[] var3 = new Setting[3 & 5];
      int var9 = 1;
      var9 = 2 & 5;
      boolean var23 = true;
      var10005 = 4791923567518798192L;
      var3[var9] = this.Ԃ;
      e<"ã">(this, var3, 4792113549417824300L, var1);
   }

   @Subscribe
   private void Ҵ(EventPacket$Send param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_C08946.a J
      // 003: ldc2_w 112803524825467
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 4072997398655352151
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: aload 4
      // 01a: ifnonnull 05c
      // 01d: ldc2_w 4071973981973418416
      // 020: lload 2
      // 021: pop2
      // 022: pop2
      // 023: getfield org/rusherhack/client/impl/Module_C08946.ύ Lorg/rusherhack/core/setting/EnumSetting;
      // 026: ldc2_w 4078872336530002489
      // 029: lload 2
      // 02a: pop2
      // 02b: pop2
      // 02c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02f: ldc2_w 4071906085999040967
      // 032: lload 2
      // 033: pop2
      // 034: pop2
      // 035: getstatic org/rusherhack/client/impl/Enum_9F0B88.OFF Lorg/rusherhack/client/impl/Enum_9F0B88;
      // 038: if_acmpeq 08a
      // 03b: goto 04b
      // 03e: ldc2_w 4079559247233119326
      // 041: lload 2
      // 042: pop2
      // 043: pop2
      // 044: checkcast net/minecraft/class_151
      // 047: invokestatic org/rusherhack/client/impl/Module_C08946.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04a: athrow
      // 04b: aload 1
      // 04c: goto 05c
      // 04f: ldc2_w 4079559247233119326
      // 052: lload 2
      // 053: pop2
      // 054: pop2
      // 055: checkcast net/minecraft/class_151
      // 058: invokestatic org/rusherhack/client/impl/Module_C08946.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05b: athrow
      // 05c: aload 0
      // 05d: ldc2_w 4078088451372325772
      // 060: lload 2
      // 061: pop2
      // 062: pop2
      // 063: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 066: ldc2_w 4072382481656666016
      // 069: lload 2
      // 06a: pop2
      // 06b: pop2
      // 06c: checkcast net/minecraft/class_2596
      // 06f: invokevirtual org/rusherhack/client/impl/Module_C08946.Ì (Lnet/minecraft/class_2596;)Z
      // 072: aload 4
      // 074: ifnonnull 108
      // 077: ifne 08b
      // 07a: goto 08a
      // 07d: ldc2_w 4079559247233119326
      // 080: lload 2
      // 081: pop2
      // 082: pop2
      // 083: checkcast net/minecraft/class_151
      // 086: invokestatic org/rusherhack/client/impl/Module_C08946.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 089: athrow
      // 08a: return
      // 08b: ldc2_w 4072223133658612413
      // 08e: lload 2
      // 08f: pop2
      // 090: pop2
      // 091: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 094: ldc2_w 4078977690172675925
      // 097: lload 2
      // 098: pop2
      // 099: pop2
      // 09a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 09d: ldc2_w 4072721300585355259
      // 0a0: lload 2
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 0a6: new net/minecraft/class_2848
      // 0a9: dup
      // 0aa: ldc2_w 4072223133658612413
      // 0ad: lload 2
      // 0ae: pop2
      // 0af: pop2
      // 0b0: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0b3: ldc2_w 4078977690172675925
      // 0b6: lload 2
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0bc: ldc2_w 4072157636701232009
      // 0bf: lload 2
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: getstatic net/minecraft/class_2848$class_2849.field_12981 Lnet/minecraft/class_2848$class_2849;
      // 0c5: invokespecial net/minecraft/class_2848.<init> (Lnet/minecraft/class_1297;Lnet/minecraft/class_2848$class_2849;)V
      // 0c8: ldc2_w 4073437047090895722
      // 0cb: lload 2
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: checkcast net/minecraft/class_2596
      // 0d1: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 0d4: aload 4
      // 0d6: ifnonnull 3da
      // 0d9: aload 1
      // 0da: ldc2_w 4071973981973418416
      // 0dd: lload 2
      // 0de: pop2
      // 0df: pop2
      // 0e0: getfield org/rusherhack/client/impl/Module_C08946.ύ Lorg/rusherhack/core/setting/EnumSetting;
      // 0e3: ldc2_w 4078872336530002489
      // 0e6: lload 2
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0ec: checkcast org/rusherhack/client/impl/Enum_9F0B88
      // 0ef: ldc2_w 4073303472142022982
      // 0f2: lload 2
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: invokevirtual java/lang/Enum.ordinal ()I
      // 0f8: goto 108
      // 0fb: ldc2_w 4079559247233119326
      // 0fe: lload 2
      // 0ff: pop2
      // 100: pop2
      // 101: checkcast net/minecraft/class_151
      // 104: invokestatic org/rusherhack/client/impl/Module_C08946.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 107: athrow
      // 108: lookupswitch 649 2 1 28 2 217
      // 124: ldc2_w 4072223133658612413
      // 127: lload 2
      // 128: pop2
      // 129: pop2
      // 12a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 12d: bipush 0
      // 12e: ifne 12d
      // 131: ldc2_w 4078977690172675925
      // 134: lload 2
      // 135: pop2
      // 136: pop2
      // 137: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 13a: ldc2_w 4072721300585355259
      // 13d: lload 2
      // 13e: pop2
      // 13f: pop2
      // 140: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 143: new net/minecraft/class_2828$class_2829
      // 146: dup
      // 147: ldc2_w 4072223133658612413
      // 14a: lload 2
      // 14b: pop2
      // 14c: pop2
      // 14d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 150: ldc2_w 4078977690172675925
      // 153: lload 2
      // 154: pop2
      // 155: pop2
      // 156: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 159: ldc2_w 4072349275033549666
      // 15c: lload 2
      // 15d: pop2
      // 15e: pop2
      // 15f: invokevirtual net/minecraft/class_1297.method_23317 ()D
      // 162: ldc2_w 4072223133658612413
      // 165: lload 2
      // 166: pop2
      // 167: pop2
      // 168: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 16b: ldc2_w 4078977690172675925
      // 16e: lload 2
      // 16f: pop2
      // 170: pop2
      // 171: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 174: ldc2_w 4072914786868506279
      // 177: lload 2
      // 178: pop2
      // 179: pop2
      // 17a: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 17d: ldc2_w 0.0642
      // 180: dsub
      // 181: ldc2_w 4072223133658612413
      // 184: lload 2
      // 185: pop2
      // 186: pop2
      // 187: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 18a: ldc2_w 4078977690172675925
      // 18d: lload 2
      // 18e: pop2
      // 18f: pop2
      // 190: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 193: ldc2_w 4073384489947031472
      // 196: lload 2
      // 197: pop2
      // 198: pop2
      // 199: invokevirtual net/minecraft/class_1297.method_23321 ()D
      // 19c: bipush 3
      // 19d: bipush 3
      // 19e: ixor
      // 19f: bipush 1
      // 1a0: dup
      // 1a1: pop2
      // 1a2: ldc2_w 4072223133658612413
      // 1a5: lload 2
      // 1a6: pop2
      // 1a7: pop2
      // 1a8: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1ab: ldc2_w 4078977690172675925
      // 1ae: lload 2
      // 1af: pop2
      // 1b0: pop2
      // 1b1: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1b4: ldc2_w 4078727606662838505
      // 1b7: lload 2
      // 1b8: pop2
      // 1b9: pop2
      // 1ba: getfield net/minecraft/class_1297.field_5976 Z
      // 1bd: invokespecial net/minecraft/class_2828$class_2829.<init> (DDDZZ)V
      // 1c0: ldc2_w 4073437047090895722
      // 1c3: lload 2
      // 1c4: pop2
      // 1c5: pop2
      // 1c6: checkcast net/minecraft/class_2596
      // 1c9: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 1cc: aload 4
      // 1ce: ifnull 391
      // 1d1: goto 1e1
      // 1d4: ldc2_w 4079559247233119326
      // 1d7: lload 2
      // 1d8: pop2
      // 1d9: pop2
      // 1da: checkcast net/minecraft/class_151
      // 1dd: invokestatic org/rusherhack/client/impl/Module_C08946.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e0: athrow
      // 1e1: bipush 0
      // 1e2: bipush 1
      // 1e3: dup
      // 1e4: pop2
      // 1e5: dup
      // 1e6: istore 0
      // 1e7: sipush 28852
      // 1ea: ldc2_w 9085186221458065716
      // 1ed: lload 2
      // 1ee: lxor
      // 1ef: invokedynamic g (IJ)I bsm=org/rusherhack/client/impl/Module_C08946.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: bipush 1
      // 1f5: dup
      // 1f6: pop2
      // 1f7: if_icmpge 391
      // 1fa: ldc2_w 4072223133658612413
      // 1fd: lload 2
      // 1fe: pop2
      // 1ff: pop2
      // 200: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 203: ldc2_w 4078977690172675925
      // 206: lload 2
      // 207: pop2
      // 208: pop2
      // 209: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 20c: ldc2_w 4072721300585355259
      // 20f: lload 2
      // 210: pop2
      // 211: pop2
      // 212: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 215: new net/minecraft/class_2828$class_2829
      // 218: dup
      // 219: ldc2_w 4072223133658612413
      // 21c: lload 2
      // 21d: pop2
      // 21e: pop2
      // 21f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 222: ldc2_w 4078977690172675925
      // 225: lload 2
      // 226: pop2
      // 227: pop2
      // 228: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 22b: ldc2_w 4072349275033549666
      // 22e: lload 2
      // 22f: pop2
      // 230: pop2
      // 231: invokevirtual net/minecraft/class_1297.method_23317 ()D
      // 234: new java/util/Random
      // 237: dup
      // 238: invokespecial java/util/Random.<init> ()V
      // 23b: ldc2_w 4072456003857779416
      // 23e: lload 2
      // 23f: pop2
      // 240: pop2
      // 241: invokevirtual java/util/Random.nextDouble ()D
      // 244: ldc2_w 10000.0
      // 247: ddiv
      // 248: dadd
      // 249: ldc2_w 4072223133658612413
      // 24c: lload 2
      // 24d: pop2
      // 24e: pop2
      // 24f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 252: ldc2_w 4078977690172675925
      // 255: lload 2
      // 256: pop2
      // 257: pop2
      // 258: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 25b: ldc2_w 4072914786868506279
      // 25e: lload 2
      // 25f: pop2
      // 260: pop2
      // 261: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 264: ldc2_w 1.0E-8
      // 267: dadd
      // 268: ldc2_w 4072223133658612413
      // 26b: lload 2
      // 26c: pop2
      // 26d: pop2
      // 26e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 271: ldc2_w 4078977690172675925
      // 274: lload 2
      // 275: pop2
      // 276: pop2
      // 277: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 27a: ldc2_w 4073384489947031472
      // 27d: lload 2
      // 27e: pop2
      // 27f: pop2
      // 280: invokevirtual net/minecraft/class_1297.method_23321 ()D
      // 283: new java/util/Random
      // 286: dup
      // 287: invokespecial java/util/Random.<init> ()V
      // 28a: ldc2_w 4072456003857779416
      // 28d: lload 2
      // 28e: pop2
      // 28f: pop2
      // 290: invokevirtual java/util/Random.nextDouble ()D
      // 293: ldc2_w 10000.0
      // 296: ddiv
      // 297: dadd
      // 298: bipush 3
      // 299: bipush 3
      // 29a: ixor
      // 29b: bipush 1
      // 29c: dup
      // 29d: pop2
      // 29e: ldc2_w 4072223133658612413
      // 2a1: lload 2
      // 2a2: pop2
      // 2a3: pop2
      // 2a4: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2a7: ldc2_w 4078977690172675925
      // 2aa: lload 2
      // 2ab: pop2
      // 2ac: pop2
      // 2ad: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2b0: ldc2_w 4078727606662838505
      // 2b3: lload 2
      // 2b4: pop2
      // 2b5: pop2
      // 2b6: getfield net/minecraft/class_1297.field_5976 Z
      // 2b9: invokespecial net/minecraft/class_2828$class_2829.<init> (DDDZZ)V
      // 2bc: ldc2_w 4073437047090895722
      // 2bf: lload 2
      // 2c0: pop2
      // 2c1: pop2
      // 2c2: checkcast net/minecraft/class_2596
      // 2c5: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 2c8: ldc2_w 4072223133658612413
      // 2cb: lload 2
      // 2cc: pop2
      // 2cd: pop2
      // 2ce: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2d1: ldc2_w 4078977690172675925
      // 2d4: lload 2
      // 2d5: pop2
      // 2d6: pop2
      // 2d7: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2da: ldc2_w 4072721300585355259
      // 2dd: lload 2
      // 2de: pop2
      // 2df: pop2
      // 2e0: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 2e3: new net/minecraft/class_2828$class_2829
      // 2e6: dup
      // 2e7: ldc2_w 4072223133658612413
      // 2ea: lload 2
      // 2eb: pop2
      // 2ec: pop2
      // 2ed: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2f0: ldc2_w 4078977690172675925
      // 2f3: lload 2
      // 2f4: pop2
      // 2f5: pop2
      // 2f6: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2f9: ldc2_w 4072349275033549666
      // 2fc: lload 2
      // 2fd: pop2
      // 2fe: pop2
      // 2ff: invokevirtual net/minecraft/class_1297.method_23317 ()D
      // 302: ldc2_w 4072223133658612413
      // 305: lload 2
      // 306: pop2
      // 307: pop2
      // 308: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 30b: ldc2_w 4078977690172675925
      // 30e: lload 2
      // 30f: pop2
      // 310: pop2
      // 311: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 314: ldc2_w 4072914786868506279
      // 317: lload 2
      // 318: pop2
      // 319: pop2
      // 31a: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 31d: ldc2_w 4072223133658612413
      // 320: lload 2
      // 321: pop2
      // 322: pop2
      // 323: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 326: ldc2_w 4078977690172675925
      // 329: lload 2
      // 32a: pop2
      // 32b: pop2
      // 32c: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 32f: ldc2_w 4073384489947031472
      // 332: lload 2
      // 333: pop2
      // 334: pop2
      // 335: invokevirtual net/minecraft/class_1297.method_23321 ()D
      // 338: bipush 5
      // 339: bipush 2
      // 33a: ishr
      // 33b: dup
      // 33c: dup
      // 33d: pop2
      // 33e: ldc2_w 4072223133658612413
      // 341: lload 2
      // 342: pop2
      // 343: pop2
      // 344: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 347: ldc2_w 4078977690172675925
      // 34a: lload 2
      // 34b: pop2
      // 34c: pop2
      // 34d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 350: iinc 0 1
      // 353: ldc2_w 4078727606662838505
      // 356: lload 2
      // 357: pop2
      // 358: pop2
      // 359: getfield net/minecraft/class_1297.field_5976 Z
      // 35c: invokespecial net/minecraft/class_2828$class_2829.<init> (DDDZZ)V
      // 35f: ldc2_w 4073437047090895722
      // 362: lload 2
      // 363: pop2
      // 364: pop2
      // 365: checkcast net/minecraft/class_2596
      // 368: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 36b: aload 4
      // 36d: ifnonnull 3da
      // 370: goto 380
      // 373: ldc2_w 4079559247233119326
      // 376: lload 2
      // 377: pop2
      // 378: pop2
      // 379: checkcast net/minecraft/class_151
      // 37c: invokestatic org/rusherhack/client/impl/Module_C08946.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 37f: athrow
      // 380: iload 0
      // 381: goto 1e7
      // 384: ldc2_w 4079559247233119326
      // 387: lload 2
      // 388: pop2
      // 389: pop2
      // 38a: checkcast net/minecraft/class_151
      // 38d: invokestatic org/rusherhack/client/impl/Module_C08946.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 390: athrow
      // 391: ldc2_w 4072223133658612413
      // 394: lload 2
      // 395: pop2
      // 396: pop2
      // 397: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 39a: ldc2_w 4078977690172675925
      // 39d: lload 2
      // 39e: pop2
      // 39f: pop2
      // 3a0: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 3a3: ldc2_w 4072721300585355259
      // 3a6: lload 2
      // 3a7: pop2
      // 3a8: pop2
      // 3a9: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 3ac: new net/minecraft/class_2848
      // 3af: dup
      // 3b0: ldc2_w 4072223133658612413
      // 3b3: lload 2
      // 3b4: pop2
      // 3b5: pop2
      // 3b6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3b9: ldc2_w 4078977690172675925
      // 3bc: lload 2
      // 3bd: pop2
      // 3be: pop2
      // 3bf: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 3c2: ldc2_w 4079132428460678595
      // 3c5: lload 2
      // 3c6: pop2
      // 3c7: pop2
      // 3c8: getstatic net/minecraft/class_2848$class_2849.field_12985 Lnet/minecraft/class_2848$class_2849;
      // 3cb: invokespecial net/minecraft/class_2848.<init> (Lnet/minecraft/class_1297;Lnet/minecraft/class_2848$class_2849;)V
      // 3ce: ldc2_w 4073437047090895722
      // 3d1: lload 2
      // 3d2: pop2
      // 3d3: pop2
      // 3d4: checkcast net/minecraft/class_2596
      // 3d7: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 3da: return
   }

   @Override
   public String getMetadata() {
      long var1 = a ^ 66626578336133L;
      long var10001 = 2340015487847019401L;
      var10001 = 2334354203986086599L;
      Object var10000 = this.Ԃ.getValue();
      var10001 = 2333828289394656448L;
      return String.valueOf(var10000);
   }

   private boolean Ì(class_2596<?> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_C08946.a J
      // 003: ldc2_w 93933119533853
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 1936550568982945585
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: instanceof net/minecraft/class_2846
      // 01b: aload 4
      // 01d: ifnonnull 09d
      // 020: ifeq 099
      // 023: goto 033
      // 026: ldc2_w 1944343874474563128
      // 029: lload 2
      // 02a: pop2
      // 02b: pop2
      // 02c: checkcast net/minecraft/class_151
      // 02f: invokestatic org/rusherhack/client/impl/Module_C08946.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 032: athrow
      // 033: aload 0
      // 034: checkcast net/minecraft/class_2846
      // 037: dup
      // 038: astore 5
      // 03a: aload 4
      // 03c: ifnonnull 09a
      // 03f: ldc2_w 1945039776909345151
      // 042: lload 2
      // 043: pop2
      // 044: pop2
      // 045: invokevirtual net/minecraft/class_2846.method_12363 ()Lnet/minecraft/class_2846$class_2847;
      // 048: ldc2_w 1944073661103978300
      // 04b: lload 2
      // 04c: pop2
      // 04d: pop2
      // 04e: getstatic net/minecraft/class_2846$class_2847.field_12974 Lnet/minecraft/class_2846$class_2847;
      // 051: if_acmpne 099
      // 054: goto 064
      // 057: ldc2_w 1944343874474563128
      // 05a: lload 2
      // 05b: pop2
      // 05c: pop2
      // 05d: checkcast net/minecraft/class_151
      // 060: invokestatic org/rusherhack/client/impl/Module_C08946.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 063: athrow
      // 064: ldc2_w 1938028520414879963
      // 067: lload 2
      // 068: pop2
      // 069: pop2
      // 06a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 06d: ldc2_w 1944784760551404851
      // 070: lload 2
      // 071: pop2
      // 072: pop2
      // 073: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 076: ldc2_w 1937252612303601986
      // 079: lload 2
      // 07a: pop2
      // 07b: pop2
      // 07c: invokevirtual net/minecraft/class_1309.method_6030 ()Lnet/minecraft/class_1799;
      // 07f: ldc2_w 1945495777573291431
      // 082: lload 2
      // 083: pop2
      // 084: pop2
      // 085: checkcast net/minecraft/class_1799
      // 088: invokestatic org/rusherhack/client/api/utils/ItemUtils.isRangedWeapon (Lnet/minecraft/class_1799;)Z
      // 08b: ireturn
      // 08c: ldc2_w 1944343874474563128
      // 08f: lload 2
      // 090: pop2
      // 091: pop2
      // 092: checkcast net/minecraft/class_151
      // 095: invokestatic org/rusherhack/client/impl/Module_C08946.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 098: athrow
      // 099: aload 0
      // 09a: instanceof net/minecraft/class_2886
      // 09d: aload 4
      // 09f: ifnonnull 1e3
      // 0a2: ifeq 1df
      // 0a5: goto 0b5
      // 0a8: ldc2_w 1944343874474563128
      // 0ab: lload 2
      // 0ac: pop2
      // 0ad: pop2
      // 0ae: checkcast net/minecraft/class_151
      // 0b1: invokestatic org/rusherhack/client/impl/Module_C08946.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b4: athrow
      // 0b5: aload 0
      // 0b6: checkcast net/minecraft/class_2886
      // 0b9: astore 5
      // 0bb: aload 1
      // 0bc: ldc2_w 1937733962757819655
      // 0bf: lload 2
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: getfield org/rusherhack/client/impl/Module_C08946.ǔ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0c5: ldc2_w 1944749311266386015
      // 0c8: lload 2
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0ce: checkcast java/lang/Boolean
      // 0d1: ldc2_w 1945339652589665978
      // 0d4: lload 2
      // 0d5: pop2
      // 0d6: pop2
      // 0d7: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0da: aload 4
      // 0dc: ifnonnull 1e3
      // 0df: ifeq 1df
      // 0e2: goto 0f2
      // 0e5: ldc2_w 1944343874474563128
      // 0e8: lload 2
      // 0e9: pop2
      // 0ea: pop2
      // 0eb: checkcast net/minecraft/class_151
      // 0ee: invokestatic org/rusherhack/client/impl/Module_C08946.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f1: athrow
      // 0f2: ldc2_w 1938028520414879963
      // 0f5: lload 2
      // 0f6: pop2
      // 0f7: pop2
      // 0f8: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0fb: ldc2_w 1944784760551404851
      // 0fe: lload 2
      // 0ff: pop2
      // 100: pop2
      // 101: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 104: aload 5
      // 106: ldc2_w 1937364335149061098
      // 109: lload 2
      // 10a: pop2
      // 10b: pop2
      // 10c: invokevirtual net/minecraft/class_2886.method_12551 ()Lnet/minecraft/class_1268;
      // 10f: ldc2_w 1944427558203099825
      // 112: lload 2
      // 113: pop2
      // 114: pop2
      // 115: checkcast net/minecraft/class_1268
      // 118: invokevirtual net/minecraft/class_1309.method_5998 (Lnet/minecraft/class_1268;)Lnet/minecraft/class_1799;
      // 11b: ldc2_w 1936732293717565511
      // 11e: lload 2
      // 11f: pop2
      // 120: pop2
      // 121: invokevirtual net/minecraft/class_1799.method_7909 ()Lnet/minecraft/class_1792;
      // 124: dup
      // 125: astore 0
      // 126: instanceof net/minecraft/class_1771
      // 129: aload 4
      // 12b: ifnonnull 1d9
      // 12e: ifne 1c5
      // 131: goto 141
      // 134: ldc2_w 1944343874474563128
      // 137: lload 2
      // 138: pop2
      // 139: pop2
      // 13a: checkcast net/minecraft/class_151
      // 13d: invokestatic org/rusherhack/client/impl/Module_C08946.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 140: athrow
      // 141: aload 0
      // 142: instanceof net/minecraft/class_1823
      // 145: aload 4
      // 147: ifnonnull 1d9
      // 14a: goto 15a
      // 14d: ldc2_w 1944343874474563128
      // 150: lload 2
      // 151: pop2
      // 152: pop2
      // 153: checkcast net/minecraft/class_151
      // 156: invokestatic org/rusherhack/client/impl/Module_C08946.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 159: athrow
      // 15a: ifne 1c5
      // 15d: goto 16d
      // 160: ldc2_w 1944343874474563128
      // 163: lload 2
      // 164: pop2
      // 165: pop2
      // 166: checkcast net/minecraft/class_151
      // 169: invokestatic org/rusherhack/client/impl/Module_C08946.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16c: athrow
      // 16d: aload 0
      // 16e: instanceof net/minecraft/class_1776
      // 171: aload 4
      // 173: ifnonnull 1d9
      // 176: goto 186
      // 179: ldc2_w 1944343874474563128
      // 17c: lload 2
      // 17d: pop2
      // 17e: pop2
      // 17f: checkcast net/minecraft/class_151
      // 182: invokestatic org/rusherhack/client/impl/Module_C08946.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 185: athrow
      // 186: ifne 1c5
      // 189: goto 199
      // 18c: ldc2_w 1944343874474563128
      // 18f: lload 2
      // 190: pop2
      // 191: pop2
      // 192: checkcast net/minecraft/class_151
      // 195: invokestatic org/rusherhack/client/impl/Module_C08946.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 198: athrow
      // 199: aload 0
      // 19a: instanceof net/minecraft/class_4537
      // 19d: aload 4
      // 19f: ifnonnull 1de
      // 1a2: goto 1b2
      // 1a5: ldc2_w 1944343874474563128
      // 1a8: lload 2
      // 1a9: pop2
      // 1aa: pop2
      // 1ab: checkcast net/minecraft/class_151
      // 1ae: invokestatic org/rusherhack/client/impl/Module_C08946.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b1: athrow
      // 1b2: ifeq 1da
      // 1b5: goto 1c5
      // 1b8: ldc2_w 1944343874474563128
      // 1bb: lload 2
      // 1bc: pop2
      // 1bd: pop2
      // 1be: checkcast net/minecraft/class_151
      // 1c1: invokestatic org/rusherhack/client/impl/Module_C08946.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c4: athrow
      // 1c5: bipush 1
      // 1c6: dup
      // 1c7: dup
      // 1c8: pop2
      // 1c9: goto 1d9
      // 1cc: ldc2_w 1944343874474563128
      // 1cf: lload 2
      // 1d0: pop2
      // 1d1: pop2
      // 1d2: checkcast net/minecraft/class_151
      // 1d5: invokestatic org/rusherhack/client/impl/Module_C08946.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1d8: athrow
      // 1d9: ireturn
      // 1da: bipush 0
      // 1db: bipush 1
      // 1dc: dup
      // 1dd: pop2
      // 1de: ireturn
      // 1df: bipush 0
      // 1e0: bipush 1
      // 1e1: dup
      // 1e2: pop2
      // 1e3: ireturn
   }

   static {
      b();
      long var11 = a ^ 132649301509337L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[5];
      int var18 = 0;
      String var17 = "ãæb\u00935(nÎÈx\\ÉOQn|\u00108/ê&\u008c¶ËB\u0012äz\u008dL¯z\u00ad ¥Û|'3\u008ck¸ª|&\"Å\u0017Î»\u0013q\u0010Ï\u0087nP¹àØê4}ßK\u001c";
      int var19 = "ãæb\u00935(nÎÈx\\ÉOQn|\u00108/ê&\u008c¶ËB\u0012äz\u008dL¯z\u00ad ¥Û|'3\u008ck¸ª|&\"Å\u0017Î»\u0013q\u0010Ï\u0087nP¹àØê4}ßK\u001c".length();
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
                     c = new String[5];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "\u0005kó\u0096xP\r\u0012\t\r(î\u008bCUÌ\u0001è\u008b\u001aÉÖÜ¨";
                     int var5 = "\u0005kó\u0096xP\r\u0012\t\r(î\u008bCUÌ\u0001è\u008b\u001aÉÖÜ¨".length();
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
                     g = new Integer[3];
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

                  var17 = "\u0003\u000bYÙ¨\u0092\t¢ûôbz¥Î,Î8hM\u008eÖO\u0012K_;ú£â[\u001e\u0012\u0010T\nç*h\u0095\u0094@§¡sWÃªI1";
                  var19 = "\u0003\u000bYÙ¨\u0092\t¢ûôbz¥Î,Î8hM\u008eÖO\u0012K_;ú£â[\u001e\u0012\u0010T\nç*h\u0095\u0094@§¡sWÃªI1".length();
                  var16 = ' ';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 15886;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_C08946", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_C08946" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 16660;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_C08946", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_C08946" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 62;
               case 1 -> 27;
               case 2 -> 49;
               case 3 -> 40;
               case 4 -> 21;
               case 5 -> 25;
               case 6 -> 5;
               case 7 -> 26;
               case 8 -> 38;
               case 9 -> 28;
               case 10 -> 24;
               case 11 -> 11;
               case 12 -> 53;
               case 13 -> 45;
               case 14 -> 32;
               case 15 -> 52;
               case 16 -> 55;
               case 17 -> 48;
               case 18 -> 33;
               case 19 -> 51;
               case 20 -> 37;
               case 21 -> 17;
               case 22 -> 8;
               case 23 -> 22;
               case 24 -> 23;
               case 25 -> 9;
               case 26 -> 54;
               case 27 -> 34;
               case 28 -> 7;
               case 29 -> 59;
               case 30 -> 16;
               case 31 -> 2;
               case 32 -> 42;
               case 33 -> 44;
               case 34 -> 18;
               case 35 -> 31;
               case 36 -> 57;
               case 37 -> 14;
               case 38 -> 56;
               case 39 -> 35;
               case 40 -> 60;
               case 41 -> 58;
               case 42 -> 10;
               case 43 -> 39;
               case 44 -> 0;
               case 45 -> 19;
               case 46 -> 61;
               case 47 -> 43;
               case 48 -> 50;
               case 49 -> 12;
               case 50 -> 29;
               case 51 -> 30;
               case 52 -> 36;
               case 53 -> 41;
               case 54 -> 1;
               case 55 -> 63;
               case 56 -> 20;
               case 57 -> 6;
               case 58 -> 15;
               case 59 -> 46;
               case 60 -> 4;
               case 61 -> 47;
               case 62 -> 3;
               default -> 13;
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
      j[0] = "%@.1\u0004X%@9m\bW?\u000b9s\bB8zh']\u0007oF6~\u001aB\u0014\u0017b+^";
      j[1] = "+/gk(P+/p7$_1dp)$J6\u0015$qs";
      j[2] = "\u0018fY\"\u0010l\u0018fN~\u001cc\u0002-N`\u001cv\u0005\\\u001c>K=";
      j[3] = "L\u000b[\\U\u0015L\u000bL\u0000Y\u001aV@L\u001eY\u000fQ1\u001eE\u0001E";
      j[4] = "]62h\\zA,04FnQ/{%BfW*!hGbB({Ѣ";
      j[5] = "O94\u0012\u001a\u0002O9#N\u0016\rUr#P\u0016\u0018R\u0003q\tF";
      j[6] = "+q\u0010V[\u007f+q\u0007\nWp1:\u0007\u0014We6KWI\u0006";
      j[7] = "O@*F\u0005eSZ(\u001a\u001fqCYc\u000b\u0018bE\u001c>\r\u0003dI\\*F$uTF$\u0006\u0010";
      j[8] = "\u000b\t<vf\u0002\u0000\u0006-9\u0007\f\u000b\r)c";
      j[9] = "X\u00035X}\bX\u0003\"\u0004q\u0007BH\"\u001aq\u0012E9sN(W";
      j[10] = "U\b\u0011\u000b{HU\b\u0006WwGOC\u0006IwRH2W\u001d\"\u0017";
      j[11] = "Zly\u001fW|QchP;\u007f_aj\u001f\u0017";
      j[12] = boolean.class;
      k[12] = "java/lang/Boolean";
      j[13] = "=\u0003B\u0018#y!\u0019@D9m1\u001a\u000bU=e7\u001fQ\u00180|;_PB8`!_lB4a\u0007\u0005LZ\"";
      j[14] = "MZ\t\u0002n\u0017Q@\u000b^t\u0003AC@Os\u0010G\u0006\u001dIh\u0016KF\t\u0002^\rMD\u000bMr1G\\\u001aEr\u0005";
      j[15] = "\u0007K(}F}\u001bQ*!\\i\u000bRa0Xa\rW;}]e\u0018UaǾ";
      j[16] = "=(";
      j[17] = "fJ\f@H9zP\u000e\u001cR-jSE\rV%lV\u001f@[<`\u0016,\u0002U.hT\u0018";
      j[18] = "\u007f\u0007p3\u0013V\u007f\u0007go\u001fYeLgq\u001fLb=5*G\r";
      j[19] = "\u0005\u0018]^)G\u0019\u0002_\u00023S\t\u0001\u0014\u00134@\u000fDI\u0015/F\u0003\u0004]^\u0015G\u0007\b_\u0002\bW\u001e\u001eS\u001e<";
      j[20] = "\u0012\u001eW\u0006R\u0011\u0012\u001e@Z^\u001e\bU@D^\u000b\u000f$\u0015\u001b\t";
      j[21] = "?\u000f^`j\u0001?\u000fI<f\u000e%DI\"f\u001b\"5\u001bx2_";
      j[22] = void.class;
      k[22] = "java/lang/Void";
      j[23] = int.class;
      k[23] = "java/lang/Integer";
      j[24] = "s6P\u0003\u0015wx9ALvzm?";
      j[25] = "\u000f`m\u0007\u0007\n\u0004o|H`\b\u0011d|\u0003[";
      j[26] = "If0LG\tIf'\u0010K\u0006S-'\u000eK\u0013T\\uU\u001fS";
      j[27] = float.class;
      k[27] = "java/lang/Float";
      j[28] = "`lp^O!|vr\u0002U5lu9\u0013Q=jpc^T9\u007fr9ϩ";
      j[29] = "X)R\u001b{)D3PGa=T0\u001bVf.RuFP}(^5R\u001bL2B6fP}(^5R";
      j[30] = "_z^*oBC`\\vuVSc\u0017gq^UfM*|GY&_a|CEz\\*pXT}Ua3z_lLhxtQ|\\crEI";
      j[31] = "iN\u0014sn4uT\u0016/t eW]>p(cR\u0007su,vP]ϕ";
      j[32] = "BgkO =Ihz\u0000]%ZosI";
      j[33] = "E\n\u001778M[\u0002\rxpMA\b\u0015?yV\u0001)\u000e9z]N\u00052#fHC\u0002\u0004$";
      j[34] = "[3qCp\"G)s\u001fj6W*8\u000en>Q/bCc']op\bc#A3sCo8P4z\b,\u001a[%c\u0001g";
      j[35] = "we\u0006\nO\u0013^\\\u001a\u0010MODH\n\u0013\u0006^C[\fV[XX]\u0000\u0016O\u0013\u007fL\u001d\fASK\u0012";
      j[36] = "M(0m\"HQ2218\\A1y <TG4#m1MKt1&1IW(2m3RO76-4\u0013C(0m\u0019IG7\u0005&6XP?9 5";
      j[37] = "\u0018@\u0003\u0015(\u0006\u0018@\u0014I$\t\u0002\u000b\u0014W$\u001c\u0005zA\bq";
      j[38] = "\bVT*Q{\bVCv]t\u0012\u001dCh]a\u0015l\u00121\u0005$";
      j[39] = double.class;
      k[39] = "java/lang/Double";
      j[40] = "@\u0006AR6,^\u000e[\u001dJ8D\u0003X^";
      j[41] = "bO\u0000qnDbO\u0017-bKx\u0004\u00173b^\u007fuFg7\u0015(I\u0018>p^S\u0018Lk:";
      j[42] = "\u001ap\u0015\u0007JY\u0006j\u0017[PM\u0016i\\JTE\u0010l\u0006\u0007Y\\\u001c,\u0017_]B\u0001q\\G]X\u0002m\u0000B\u0016i\u0003g\u001c]hM\u0016i\u0017]";
      j[43] = "op\u001df\u001c/q6N\u000fJtc+AX\u001d/?p\u0011\u000fE*>&\u00155[lm";
      j[44] = "\u0000k\t{e<Sn\u0003'\u00154\u0000y\u000f y\u0006W5^x\u0015<\no\t<o/\u001d<\u000bG{?\ny\u00128|5\u0010wo";
      j[45] = "\rT,Gz\u0007SFn\u0010\u001e\u0003\u0001]*CY\u0013h\u0007oK$E\u0013Z1Os}\rT,Gz\u0007SFn\u0010\u001e";
      j[46] = "n:`(yI5zzr\u0005C:vdviqj;5!\u0005\u001f.x>qc\u001fgnh\u0011?\u0018/v`~\u007f\u001b(;\u0004";
      j[47] = "X!\u0010!~0[6\t\u007f\u001e$bg\u001a|q=\u0019;\u000bk}MY?\u001fun6\u0005.\by\u001e";
      j[48] = "\u0006]Z0F$\u0007Y\u0011hzb\u000fF\u0016a=rfMVb@a\u0000\u001d\u0014r\u001c\u001c\u0006]Z0F$\u0007Y\u0011hz";
      j[49] = "+\u0013{C*j.\u0013nZU\u0010\u000f$Mt\t[+\u0013{C*j.\u0013nZ";
      j[50] = "D9D0#Q^bUw\u001e\u0011 <Xrw\rZbJ0 iE4N`z\u0013\u001b&\f7\u001e";
      j[51] = "{\u0016g>%7 V}dY6#Kgk\u000ees\u0019=\u0007i3;\u001fhe$1&\u001e";
      j[52] = ")\tf\b\u001bes\u0019w\f&tt\u0004\u007f\u0004q#*S'h\u001f*qPg\u0007Djk\n";
      j[53] = ";FI#&\u001d\u007f\u0007Wy\u0017\u001ejKwps\fj7\u0017!rK?LJ\u007fv\u001c\u0007";
      j[54] = "8NGD}] U\\N\u0016O\"F^CA\u0018y\u001a\n\u0012\u0016Z&VQDjB=M[";
      j[55] = "xc]B&A##G\u0018ZK,/Y\u001c6y\u007fk\u0005KZA|=\u0003\u0006<\u0011>-_{";
      j[56] = "\u0007Zl}%\u000b\tQ`\"\u001a\u0001\u0016JV{q\r\u0016J\u000ekc\u0007\u0016J\u007f*yV\u00106";
      j[57] = "\u0006bC)\u0013\t\tk\u0005'(\u0015Tu\\\u007fD'\u00003\u0007&\u0013pX6\fq\u0010JFp_\u0018";
      j[58] = "bCRgL;8SCcq*?NKk&}a\u001d\u0016\u0007\u001c*8\u001f_jO/2C";
      j[59] = "\u0006\f S4L\u0013\u0015gNJ\u0014\u0000\u001aX]w\u001fS\u0017>\r5\u000f\u000fj7\u000f$K\u0014\fgM4\u0017i\u0005e\\p\f\u000fU'L,q";
      j[60] = "\rvY\u0007N)\fr\u0012_rp\u000bu6R\u0016l\u0000\t\u0007\u0006\u001c+\u0010oWD\fwm";
      j[61] = "RN|09f\u0004\u0012xt\u0005m\nN\u007fbla3@\u007frh\u0007]Bb6ne\u0010@\u007f7\u0005";
      j[62] = "\u000fIf,yEGYw6\u001cDErs5sHRww:dBX( mdYZG`nc\u0014>\u0018q*%N\\Us7$%";
      j[63] = "\u0000t\u001e\u007f\u0003\fVu\u001c*b\u000e\u00045+w\u0019\u0014\u0003(\u0011w\u001e\u0004i/\u0017*\u0018M\t3\u0010sXu\u0000t\u001e\u007f\u0003\fVu\u001c*b";
      j[64] = "0>IhGR4h\u0017<xZ:l\u0018*\u0004M-X\u0014-\u0004A1l\u0002Q\u001fPk;\u00176\u001eMn=y?\u0016G+~\u00068\u001c]%\u0003";
      j[65] = ")\tfz\u000e\u00173^,:bƲCY+l\u0003Tz\\ua\u000e(";
      j[66] = ":TRSW\u0015a\u0014H\t+\u001fn\u0018V\rG-=]\u000fW+Jh\u001d\u000f\u0001I\u0007j\u0000\u000ej";
      j[67] = "\u001f#\u0010^+n_ \u0017\u0013OdHa\bE#V\u001a,P\u0013OjF\u007f\u0007_\"yLz\b\"";
      j[68] = "\u0006o\nUwmTz\u001a^Gs\u001ey\tU.pdzU]}i\u0002*\u0017M!\u0014";
      j[69] = "\t.Ry\u001fD\n9K'\u007fԳ3?R:\u0014BP+_-G";
      j[70] = "Bix\u0007zF\u0001:,^\u0002RV)tYn`\u0006o+\u000e=7B,}S~F\u00036,U\u0002YU2hC}^_(f>";
      j[71] = "n\u0001\u0015e[p5A\u000f?'z:M\u0011;KHm\nJf\u001e\u001f-V\u0001dU}gS\b1'";
      j[72] = "7e\u0019;Cpt`\u0017<8t!,\u0005\u0016_o&8\u0014ZBu<d\u000b8\bp51y";
      j[73] = "6a;\u000e&S5v\"PFê\fe+\\+R}$1\r-.<w+\f-Lqu6\rF";
      j[74] = "\u007f0^G\u001d\u0007!=QEc\u001e,&WF\u000f,x`\n\u001cZ{x#E\u001b\u0003\u001dxjSMc";
      j[75] = ".<!#nru|;y\u0012xzp%}~J)4~\"\u0012')t9~}g*st\u001a";
      j[76] = "\r1\u000b+\\b[m\u000fo`}[2\u0011y'm2f\u0007mYhP+\u0005pX\u0003\r1\u000b+\\b[m\u000fo`";
      j[77] = "QT\u0004\u0016_]\n\u0014\u001eL#\\\t\t\u0004Ct\tYX\\/Z\u000e\u0004]\u0018^\u0019]P\u0004";
      j[78] = "\\,CZ}i\u0007lY\u0000\u0001c\b`G\u0004mQ_'\u001cZ1\u0006\u001f{W[sdU~^\u000e\u0001";
      j[79] = "\u0016eEkG)\u001a9\u0010k,&\u001a'\u001fb@\u0014HdE?,,J5ExJ|\b%\u0019\u0005N/\u0006f\u0007|I|\u00197\u007f";
      j[80] = "\u000ffh\u0003\u0012H]sx\b\"v#R\n\u0007XS\u000b,sUMC\u0000";
      j[81] = "K@\u0012&E\u0000HW\u000bx%ơqTFvL\u001c\b\u0002Gt\u0019";
      j[82] = "\u0014T\u0015]\u00119\u000bS\u0018N~ol[\u0012G\u0017'\u0016\u0005\u0000\u0005@C\tS\u0004U\u001a9WAF\u0002~";
      j[83] = "dt. K\u0002gc7~+κ^j>!G\u0006 c\u007f+@";
      j[84] = "'\\U=)\u000b|HG=K\u0017&-\u0014=6\u0012pRN-'\u0016";
      j[85] = "Be`,p\u0018Z~{&\u001b\nXmy+L]\u00031-~\u001b\u001f\\}v,g\u0007Gf|";
      j[86] = "\rqc2\u00106V1yhl<Y=gl\u0000\u000e\u000ez<2SYN&w3\u001e;\u0004#~fl";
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
               var12 = D(611088153178118L, 0L);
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
               var23 = D(611088153178118L, 0L);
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
               var23 = D(611088153178118L, 0L);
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
         if (var8 != 255 && var8 != 's' && var8 != 232 && var8 != 205) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 227) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'Z') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 255) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 's') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 232) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_C08946" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
