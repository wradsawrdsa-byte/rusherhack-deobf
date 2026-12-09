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
import net.minecraft.class_2338;
import net.minecraft.class_2708;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_5A0BAB extends ToggleableModule {
   private final BooleanSetting Į;
   private final BooleanSetting ϴ;
   private class_2338 ś;
   private class_2708 ē;
   private final BooleanSetting ǣ;
   private boolean ɘ;
   private final ColorSetting ƫ;
   private final BindSetting V;
   private static final long a = C_D10D50.a(-8266929461996303907L, 8036704187925206459L, MethodHandles.lookup().lookupClass()).a(204628262084368L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[122];
   private static final String[] k = new String[122];

   @Subscribe(
      stage = Stage.ALL
   )
   private void ƴ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_5A0BAB.a J
      // 003: ldc2_w 132041286779640
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -7694104980551712460
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.ς ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w -7693366811864693989
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual org/rusherhack/client/api/events/client/EventUpdate.getStage ()Lorg/rusherhack/core/event/stage/Stage;
      // 021: ldc2_w -7694526684096496913
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: getstatic org/rusherhack/core/event/stage/Stage.ON Lorg/rusherhack/core/event/stage/Stage;
      // 02a: if_acmpne 1ca
      // 02d: ldc2_w -7693177647761117155
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 036: ldc2_w -7693818641479416417
      // 039: lload 2
      // 03a: pop2
      // 03b: pop2
      // 03c: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 03f: ldc2_w -7694579547393504574
      // 042: lload 2
      // 043: pop2
      // 044: pop2
      // 045: invokevirtual net/minecraft/class_1309.method_6030 ()Lnet/minecraft/class_1799;
      // 048: ldc2_w -7693920637041163393
      // 04b: lload 2
      // 04c: pop2
      // 04d: pop2
      // 04e: getstatic net/minecraft/class_1802.field_8233 Lnet/minecraft/class_1792;
      // 051: ldc2_w -7694392419345782835
      // 054: lload 2
      // 055: pop2
      // 056: pop2
      // 057: checkcast net/minecraft/class_1792
      // 05a: invokevirtual net/minecraft/class_1799.method_31574 (Lnet/minecraft/class_1792;)Z
      // 05d: iload 4
      // 05f: ifeq 117
      // 062: goto 072
      // 065: ldc2_w -7696432928998973172
      // 068: lload 2
      // 069: pop2
      // 06a: pop2
      // 06b: checkcast net/minecraft/class_151
      // 06e: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 071: athrow
      // 072: ifeq 0f8
      // 075: goto 085
      // 078: ldc2_w -7696432928998973172
      // 07b: lload 2
      // 07c: pop2
      // 07d: pop2
      // 07e: checkcast net/minecraft/class_151
      // 081: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 084: athrow
      // 085: ldc2_w -7693177647761117155
      // 088: lload 2
      // 089: pop2
      // 08a: pop2
      // 08b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 08e: ldc2_w -7693818641479416417
      // 091: lload 2
      // 092: pop2
      // 093: pop2
      // 094: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 097: ldc2_w -7693478395291905312
      // 09a: lload 2
      // 09b: pop2
      // 09c: pop2
      // 09d: invokevirtual net/minecraft/class_1309.method_6048 ()I
      // 0a0: iload 4
      // 0a2: ifeq 117
      // 0a5: goto 0b5
      // 0a8: ldc2_w -7696432928998973172
      // 0ab: lload 2
      // 0ac: pop2
      // 0ad: pop2
      // 0ae: checkcast net/minecraft/class_151
      // 0b1: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b4: athrow
      // 0b5: sipush 10110
      // 0b8: ldc2_w 4130794724625487587
      // 0bb: lload 2
      // 0bc: lxor
      // 0bd: invokedynamic x (IJ)I bsm=org/rusherhack/client/impl/Module_5A0BAB.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: bipush 1
      // 0c3: dup
      // 0c4: pop2
      // 0c5: if_icmple 0f8
      // 0c8: goto 0d8
      // 0cb: ldc2_w -7696432928998973172
      // 0ce: lload 2
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: checkcast net/minecraft/class_151
      // 0d4: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d7: athrow
      // 0d8: aload 1
      // 0d9: bipush 5
      // 0da: bipush 2
      // 0db: ishr
      // 0dc: dup
      // 0dd: dup
      // 0de: pop2
      // 0df: ldc2_w -7695271432488652135
      // 0e2: lload 2
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: putfield org/rusherhack/client/impl/Module_5A0BAB.ɘ Z
      // 0e8: goto 0f8
      // 0eb: ldc2_w -7696432928998973172
      // 0ee: lload 2
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: checkcast net/minecraft/class_151
      // 0f4: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f7: athrow
      // 0f8: aload 1
      // 0f9: iload 4
      // 0fb: ifeq 11b
      // 0fe: ldc2_w -7695271432488652135
      // 101: lload 2
      // 102: pop2
      // 103: pop2
      // 104: getfield org/rusherhack/client/impl/Module_5A0BAB.ɘ Z
      // 107: goto 117
      // 10a: ldc2_w -7696432928998973172
      // 10d: lload 2
      // 10e: pop2
      // 10f: pop2
      // 110: checkcast net/minecraft/class_151
      // 113: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 116: athrow
      // 117: ifeq 215
      // 11a: aload 1
      // 11b: ldc2_w -7695417093759847753
      // 11e: lload 2
      // 11f: pop2
      // 120: pop2
      // 121: getfield org/rusherhack/client/impl/Module_5A0BAB.ē Lnet/minecraft/class_2708;
      // 124: iload 4
      // 126: ifeq 15f
      // 129: ifnull 215
      // 12c: goto 13c
      // 12f: ldc2_w -7696432928998973172
      // 132: lload 2
      // 133: pop2
      // 134: pop2
      // 135: checkcast net/minecraft/class_151
      // 138: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13b: athrow
      // 13c: aload 1
      // 13d: ldc2_w -7693542811342119565
      // 140: lload 2
      // 141: pop2
      // 142: pop2
      // 143: getfield org/rusherhack/client/impl/Module_5A0BAB.V Lorg/rusherhack/client/api/setting/BindSetting;
      // 146: ldc2_w -7697607182475528160
      // 149: lload 2
      // 14a: pop2
      // 14b: pop2
      // 14c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 14f: goto 15f
      // 152: ldc2_w -7696432928998973172
      // 155: lload 2
      // 156: pop2
      // 157: pop2
      // 158: checkcast net/minecraft/class_151
      // 15b: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 15e: athrow
      // 15f: checkcast org/rusherhack/core/bind/key/IKey
      // 162: ldc2_w -7697771552046358705
      // 165: lload 2
      // 166: pop2
      // 167: pop2
      // 168: invokeinterface org/rusherhack/core/bind/key/IKey.isKeyDown ()Z 1
      // 16d: ifeq 215
      // 170: ldc2_w -7693177647761117155
      // 173: lload 2
      // 174: pop2
      // 175: pop2
      // 176: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 179: ldc2_w -7693818641479416417
      // 17c: lload 2
      // 17d: pop2
      // 17e: pop2
      // 17f: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 182: ldc2_w -7692437485517699787
      // 185: lload 2
      // 186: pop2
      // 187: pop2
      // 188: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 18b: aload 1
      // 18c: ldc2_w -7695417093759847753
      // 18f: lload 2
      // 190: pop2
      // 191: pop2
      // 192: getfield org/rusherhack/client/impl/Module_5A0BAB.ē Lnet/minecraft/class_2708;
      // 195: ldc2_w -7695819144878011474
      // 198: lload 2
      // 199: pop2
      // 19a: pop2
      // 19b: checkcast net/minecraft/class_2708
      // 19e: invokevirtual net/minecraft/class_634.method_11157 (Lnet/minecraft/class_2708;)V
      // 1a1: aconst_null
      // 1a2: aload 1
      // 1a3: dup_x1
      // 1a4: bipush 2
      // 1a5: bipush 5
      // 1a6: iand
      // 1a7: bipush 1
      // 1a8: dup
      // 1a9: pop2
      // 1aa: ldc2_w -7695271432488652135
      // 1ad: lload 2
      // 1ae: pop2
      // 1af: pop2
      // 1b0: putfield org/rusherhack/client/impl/Module_5A0BAB.ɘ Z
      // 1b3: ldc2_w -7695417093759847753
      // 1b6: lload 2
      // 1b7: pop2
      // 1b8: pop2
      // 1b9: putfield org/rusherhack/client/impl/Module_5A0BAB.ē Lnet/minecraft/class_2708;
      // 1bc: return
      // 1bd: ldc2_w -7696432928998973172
      // 1c0: lload 2
      // 1c1: pop2
      // 1c2: pop2
      // 1c3: checkcast net/minecraft/class_151
      // 1c6: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c9: athrow
      // 1ca: ldc2_w -7693177647761117155
      // 1cd: lload 2
      // 1ce: pop2
      // 1cf: pop2
      // 1d0: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1d3: ldc2_w -7695882936696807855
      // 1d6: lload 2
      // 1d7: pop2
      // 1d8: pop2
      // 1d9: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 1dc: ifnonnull 215
      // 1df: aconst_null
      // 1e0: aload 1
      // 1e1: dup_x1
      // 1e2: aconst_null
      // 1e3: aload 1
      // 1e4: bipush 5
      // 1e5: bipush 3
      // 1e6: ishr
      // 1e7: bipush 1
      // 1e8: dup
      // 1e9: pop2
      // 1ea: ldc2_w -7695271432488652135
      // 1ed: lload 2
      // 1ee: pop2
      // 1ef: pop2
      // 1f0: putfield org/rusherhack/client/impl/Module_5A0BAB.ɘ Z
      // 1f3: ldc2_w -7695417093759847753
      // 1f6: lload 2
      // 1f7: pop2
      // 1f8: pop2
      // 1f9: putfield org/rusherhack/client/impl/Module_5A0BAB.ē Lnet/minecraft/class_2708;
      // 1fc: ldc2_w -7696366769607064673
      // 1ff: lload 2
      // 200: pop2
      // 201: pop2
      // 202: putfield org/rusherhack/client/impl/Module_5A0BAB.ś Lnet/minecraft/class_2338;
      // 205: goto 215
      // 208: ldc2_w -7696432928998973172
      // 20b: lload 2
      // 20c: pop2
      // 20d: pop2
      // 20e: checkcast net/minecraft/class_151
      // 211: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 214: athrow
      // 215: return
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
      // 000: getstatic org/rusherhack/client/impl/Module_5A0BAB.a J
      // 003: ldc2_w 60394723529088
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -4158447926418193991
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.Ō ()I
      // 011: istore 3
      // 012: aload 0
      // 013: iload 3
      // 014: ifne 075
      // 017: ldc2_w -4157761861112487455
      // 01a: lload 1
      // 01b: pop2
      // 01c: pop2
      // 01d: getfield org/rusherhack/client/impl/Module_5A0BAB.ɘ Z
      // 020: ifne 064
      // 023: goto 033
      // 026: ldc2_w -4158922533161012620
      // 029: lload 1
      // 02a: pop2
      // 02b: pop2
      // 02c: checkcast net/minecraft/class_151
      // 02f: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 032: athrow
      // 033: aload 0
      // 034: iload 3
      // 035: ifne 12b
      // 038: goto 048
      // 03b: ldc2_w -4158922533161012620
      // 03e: lload 1
      // 03f: pop2
      // 040: pop2
      // 041: checkcast net/minecraft/class_151
      // 044: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 047: athrow
      // 048: ldc2_w -4157899882431127089
      // 04b: lload 1
      // 04c: pop2
      // 04d: pop2
      // 04e: getfield org/rusherhack/client/impl/Module_5A0BAB.ē Lnet/minecraft/class_2708;
      // 051: ifnull 12a
      // 054: goto 064
      // 057: ldc2_w -4158922533161012620
      // 05a: lload 1
      // 05b: pop2
      // 05c: pop2
      // 05d: checkcast net/minecraft/class_151
      // 060: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 063: athrow
      // 064: aload 0
      // 065: goto 075
      // 068: ldc2_w -4158922533161012620
      // 06b: lload 1
      // 06c: pop2
      // 06d: pop2
      // 06e: checkcast net/minecraft/class_151
      // 071: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 074: athrow
      // 075: iload 3
      // 076: ifne 110
      // 079: ldc2_w -4157899882431127089
      // 07c: lload 1
      // 07d: pop2
      // 07e: pop2
      // 07f: getfield org/rusherhack/client/impl/Module_5A0BAB.ē Lnet/minecraft/class_2708;
      // 082: ifnull 10f
      // 085: goto 095
      // 088: ldc2_w -4158922533161012620
      // 08b: lload 1
      // 08c: pop2
      // 08d: pop2
      // 08e: checkcast net/minecraft/class_151
      // 091: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 094: athrow
      // 095: ldc2_w -4160172348138495131
      // 098: lload 1
      // 099: pop2
      // 09a: pop2
      // 09b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 09e: ldc2_w -4160659410401421593
      // 0a1: lload 1
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0a7: iload 3
      // 0a8: ifne 0f0
      // 0ab: goto 0bb
      // 0ae: ldc2_w -4158922533161012620
      // 0b1: lload 1
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: checkcast net/minecraft/class_151
      // 0b7: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ba: athrow
      // 0bb: ifnull 10f
      // 0be: goto 0ce
      // 0c1: ldc2_w -4158922533161012620
      // 0c4: lload 1
      // 0c5: pop2
      // 0c6: pop2
      // 0c7: checkcast net/minecraft/class_151
      // 0ca: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0cd: athrow
      // 0ce: ldc2_w -4160172348138495131
      // 0d1: lload 1
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0d7: ldc2_w -4160659410401421593
      // 0da: lload 1
      // 0db: pop2
      // 0dc: pop2
      // 0dd: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0e0: goto 0f0
      // 0e3: ldc2_w -4158922533161012620
      // 0e6: lload 1
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: checkcast net/minecraft/class_151
      // 0ec: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ef: athrow
      // 0f0: ldc2_w -4159436931418696115
      // 0f3: lload 1
      // 0f4: pop2
      // 0f5: pop2
      // 0f6: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 0f9: aload 0
      // 0fa: ldc2_w -4157899882431127089
      // 0fd: lload 1
      // 0fe: pop2
      // 0ff: pop2
      // 100: getfield org/rusherhack/client/impl/Module_5A0BAB.ē Lnet/minecraft/class_2708;
      // 103: ldc2_w -4158304898618681130
      // 106: lload 1
      // 107: pop2
      // 108: pop2
      // 109: checkcast net/minecraft/class_2708
      // 10c: invokevirtual net/minecraft/class_634.method_11157 (Lnet/minecraft/class_2708;)V
      // 10f: aload 0
      // 110: aconst_null
      // 111: aload 0
      // 112: bipush 3
      // 113: bipush 3
      // 114: ixor
      // 115: bipush 1
      // 116: dup
      // 117: pop2
      // 118: ldc2_w -4157761861112487455
      // 11b: lload 1
      // 11c: pop2
      // 11d: pop2
      // 11e: putfield org/rusherhack/client/impl/Module_5A0BAB.ɘ Z
      // 121: ldc2_w -4157899882431127089
      // 124: lload 1
      // 125: pop2
      // 126: pop2
      // 127: putfield org/rusherhack/client/impl/Module_5A0BAB.ē Lnet/minecraft/class_2708;
      // 12a: aload 0
      // 12b: aconst_null
      // 12c: ldc2_w -4158707251935768345
      // 12f: lload 1
      // 130: pop2
      // 131: pop2
      // 132: putfield org/rusherhack/client/impl/Module_5A0BAB.ś Lnet/minecraft/class_2338;
      // 135: return
   }

   @Subscribe
   private void Ć(EventPacket$Send param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_5A0BAB.a J
      // 03: ldc2_w 115629021830998
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -8604376163133039462
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.ς ()I
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w -8603293271940763849
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/impl/Module_5A0BAB.ɘ Z
      // 21: iload 4
      // 23: ifeq 6b
      // 26: ifeq c3
      // 29: goto 39
      // 2c: ldc2_w -8602202693796184926
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: checkcast net/minecraft/class_151
      // 35: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38: athrow
      // 39: aload 0
      // 3a: iload 4
      // 3c: ifeq b4
      // 3f: goto 4f
      // 42: ldc2_w -8602202693796184926
      // 45: lload 2
      // 46: pop2
      // 47: pop2
      // 48: checkcast net/minecraft/class_151
      // 4b: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4e: athrow
      // 4f: ldc2_w -8609783917462494729
      // 52: lload 2
      // 53: pop2
      // 54: pop2
      // 55: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 58: instanceof net/minecraft/class_2793
      // 5b: goto 6b
      // 5e: ldc2_w -8602202693796184926
      // 61: lload 2
      // 62: pop2
      // 63: pop2
      // 64: checkcast net/minecraft/class_151
      // 67: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6a: athrow
      // 6b: ifne a3
      // 6e: aload 0
      // 6f: iload 4
      // 71: ifeq b4
      // 74: goto 84
      // 77: ldc2_w -8602202693796184926
      // 7a: lload 2
      // 7b: pop2
      // 7c: pop2
      // 7d: checkcast net/minecraft/class_151
      // 80: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 83: athrow
      // 84: ldc2_w -8609783917462494729
      // 87: lload 2
      // 88: pop2
      // 89: pop2
      // 8a: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 8d: instanceof net/minecraft/class_2828
      // 90: ifeq c3
      // 93: goto a3
      // 96: ldc2_w -8602202693796184926
      // 99: lload 2
      // 9a: pop2
      // 9b: pop2
      // 9c: checkcast net/minecraft/class_151
      // 9f: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a2: athrow
      // a3: aload 0
      // a4: goto b4
      // a7: ldc2_w -8602202693796184926
      // aa: lload 2
      // ab: pop2
      // ac: pop2
      // ad: checkcast net/minecraft/class_151
      // b0: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b3: athrow
      // b4: bipush 3
      // b5: bipush 5
      // b6: iand
      // b7: dup
      // b8: dup
      // b9: pop2
      // ba: ldc2_w -8602367185507561407
      // bd: lload 2
      // be: pop2
      // bf: pop2
      // c0: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // c3: return
   }

   public Module_5A0BAB() {
      long var1 = a ^ 29347575216269L;
      int var10007 = 32648;
      long var10008 = 7529892141122711262L ^ var1;
      short var26 = 18202;
      long var10009 = 2444258019700233805L ^ var1;
      var10009 = -5817498789747929672L;
      super("ChorusControl", "Know where chorus fruit will teleport you", ModuleCategory.PLAYER);
      short var34 = 30024;
      long var10010 = 6255182286481220632L ^ var1;
      var10010 = -5814199178110436742L;
      int var10012 = d<"x">(29148, 7151239904722188853L ^ var1);
      boolean var10014 = true;
      this.V = new BindSetting("Accept", new KeyboardKey(var10012));
      short var27 = 17244;
      var10009 = 3086364981996212749L ^ var1;
      var10009 = -5818476719537716515L;
      String var28 = "Others";
      int var37 = 3 ^ 3;
      boolean var10011 = true;
      var10010 = -5817579029839071517L;
      this.Į = new BooleanSetting(var28, Boolean.valueOf((boolean)var37));
      var10007 = (short)20160;
      var10008 = 8357429860523073426L ^ var1;
      var10008 = -5814199178110436742L;
      String var22 = "k[Q";
      int var31 = 3 & 5;
      int var42 = 3 & 5;
      var10009 = -5817579029839071517L;
      this.ϴ = new BooleanSetting(var22, Boolean.valueOf((boolean)var31));
      short var10006 = 3197;
      long var23 = 3235668913834794280L ^ var1;
      long var24 = -5818476719537716515L;
      String var17 = "Tracer";
      var10007 = 3 & 4;
      boolean var39 = true;
      var10008 = -5817579029839071517L;
      this.ǣ = new BooleanSetting(var17, Boolean.valueOf((boolean)var10007));
      short var10005 = 23346;
      long var18 = 8803757815337011809L ^ var1;
      long var19 = -5814199178110436742L;
      String var6 = "j[E[[";
      long var20 = -5817157022588684441L;
      this.ƫ = new ColorSetting(var6, Color.GREEN);
      int var10003 = 1;
      Setting[] var10001 = new Setting[5];
      var10003 = (boolean)1;
      var10003 = 5 >> 3;
      int var7 = 1;
      long var8 = -5814594392475539706L;
      var10001[var10003] = this.V;
      var10003 = 2 ^ 3;
      var7 = 2 ^ 3;
      long var10 = -5815492542224587836L;
      var10001[var10003] = this.Į;
      boolean var11 = true;
      long var12 = -5816559226765203158L;
      var10001[2] = this.ϴ;
      var11 = true;
      long var14 = -5815817878986658128L;
      var10001[3] = this.ǣ;
      var11 = true;
      long var16 = -5818270735843944713L;
      var10001[4] = this.ƫ;
      e<"Ú">(this, var10001, -5814933309128713139L, var1);
   }

   @Subscribe
   private void ż(EventRender3D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_5A0BAB.a J
      // 003: ldc2_w 117574938870970
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w 6015435473985406838
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Ș.ς ()I
      // 014: aload 1
      // 015: ldc2_w 6013014816251888830
      // 018: lload 2
      // 019: pop2
      // 01a: pop2
      // 01b: invokevirtual org/rusherhack/client/api/events/render/EventRender3D.getRenderer ()Lorg/rusherhack/client/api/render/IRenderer3D;
      // 01e: astore 0
      // 01f: istore 4
      // 021: aload 5
      // 023: dup
      // 024: aload 0
      // 025: aload 1
      // 026: ldc2_w 6013673681310112200
      // 029: lload 2
      // 02a: pop2
      // 02b: pop2
      // 02c: invokevirtual org/rusherhack/client/api/events/render/EventRender3D.getMatrixStack ()Lnet/minecraft/class_4587;
      // 02f: ldc2_w 6015748187521112792
      // 032: lload 2
      // 033: pop2
      // 034: pop2
      // 035: checkcast net/minecraft/class_4587
      // 038: invokeinterface org/rusherhack/client/api/render/IRenderer3D.begin (Lnet/minecraft/class_4587;)V 2
      // 03d: ldc2_w 6014040298102221504
      // 040: lload 2
      // 041: invokedynamic E (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/Module_5A0BAB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: ldc2_w 6012224814113400828
      // 049: lload 2
      // 04a: pop2
      // 04b: pop2
      // 04c: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 04f: sipush 1950
      // 052: ldc2_w 6685075208431857730
      // 055: lload 2
      // 056: lxor
      // 057: invokedynamic x (IJ)I bsm=org/rusherhack/client/impl/Module_5A0BAB.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: bipush 1
      // 05d: dup
      // 05e: pop2
      // 05f: ldc2_w 6012857770196726801
      // 062: lload 2
      // 063: pop2
      // 064: pop2
      // 065: invokestatic org/rusherhack/core/utils/ColorUtils.transparency (II)I
      // 068: istore 1
      // 069: iload 4
      // 06b: ifeq 0fd
      // 06e: ldc2_w 6015762393764323315
      // 071: lload 2
      // 072: invokedynamic E (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_5A0BAB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: ldc2_w 6011894239313870434
      // 07a: lload 2
      // 07b: pop2
      // 07c: pop2
      // 07d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 080: checkcast java/lang/Boolean
      // 083: ldc2_w 6012617437180475106
      // 086: lload 2
      // 087: pop2
      // 088: pop2
      // 089: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 08c: ifeq 0fb
      // 08f: goto 09c
      // 092: ldc2_w 6013103743701903182
      // 095: lload 2
      // 096: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_5A0BAB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: athrow
      // 09c: aload 5
      // 09e: iload 4
      // 0a0: ifeq 0fd
      // 0a3: goto 0b0
      // 0a6: ldc2_w 6013103743701903182
      // 0a9: lload 2
      // 0aa: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_5A0BAB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: athrow
      // 0b0: ldc2_w 6013169492958021085
      // 0b3: lload 2
      // 0b4: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_5A0BAB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: ifnull 0fb
      // 0bc: goto 0c9
      // 0bf: ldc2_w 6013103743701903182
      // 0c2: lload 2
      // 0c3: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_5A0BAB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: aload 0
      // 0ca: aload 5
      // 0cc: ldc2_w 6013169492958021085
      // 0cf: lload 2
      // 0d0: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_5A0BAB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: bipush 1
      // 0d6: dup
      // 0d7: pop2
      // 0d8: bipush 5
      // 0d9: bipush 2
      // 0da: ishr
      // 0db: dup
      // 0dc: dup_x1
      // 0dd: dup
      // 0de: pop2
      // 0df: iload 1
      // 0e0: ldc2_w 6015288307585330959
      // 0e3: lload 2
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: checkcast net/minecraft/class_2338
      // 0e9: invokeinterface org/rusherhack/client/api/render/IRenderer3D.drawBox (Lnet/minecraft/class_2338;ZZI)V 5
      // 0ee: goto 0fb
      // 0f1: ldc2_w 6013103743701903182
      // 0f4: lload 2
      // 0f5: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_5A0BAB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: athrow
      // 0fb: aload 5
      // 0fd: iload 4
      // 0ff: ifeq 12a
      // 102: ldc2_w 6014117586058376437
      // 105: lload 2
      // 106: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_2708; bsm=org/rusherhack/client/impl/Module_5A0BAB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: ifnull 254
      // 10e: goto 11b
      // 111: ldc2_w 6013103743701903182
      // 114: lload 2
      // 115: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_5A0BAB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: athrow
      // 11b: aload 5
      // 11d: goto 12a
      // 120: ldc2_w 6013103743701903182
      // 123: lload 2
      // 124: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_5A0BAB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: athrow
      // 12a: dup
      // 12b: ldc2_w 6014117586058376437
      // 12e: lload 2
      // 12f: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_2708; bsm=org/rusherhack/client/impl/Module_5A0BAB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: ldc2_w 6013737521118971660
      // 137: lload 2
      // 138: pop2
      // 139: pop2
      // 13a: invokevirtual net/minecraft/class_2708.comp_3228 ()Lnet/minecraft/class_10182;
      // 13d: ldc2_w 6013407566205723441
      // 140: lload 2
      // 141: pop2
      // 142: pop2
      // 143: invokevirtual net/minecraft/class_10182.comp_3148 ()Lnet/minecraft/class_243;
      // 146: astore 6
      // 148: ldc2_w 6012338957887427869
      // 14b: lload 2
      // 14c: invokedynamic E (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_5A0BAB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: ldc2_w 6011894239313870434
      // 154: lload 2
      // 155: pop2
      // 156: pop2
      // 157: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 15a: checkcast java/lang/Boolean
      // 15d: ldc2_w 6012617437180475106
      // 160: lload 2
      // 161: pop2
      // 162: pop2
      // 163: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 166: iload 4
      // 168: ifeq 1e5
      // 16b: ifeq 1c5
      // 16e: goto 17b
      // 171: ldc2_w 6013103743701903182
      // 174: lload 2
      // 175: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_5A0BAB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: athrow
      // 17b: aload 0
      // 17c: aload 6
      // 17e: ldc2_w 6013568559393621490
      // 181: lload 2
      // 182: pop2
      // 183: pop2
      // 184: getfield net/minecraft/class_243.field_1352 D
      // 187: aload 6
      // 189: ldc2_w 6012751879641124460
      // 18c: lload 2
      // 18d: pop2
      // 18e: pop2
      // 18f: getfield net/minecraft/class_243.field_1351 D
      // 192: aload 6
      // 194: ldc2_w 6015333805926145825
      // 197: lload 2
      // 198: pop2
      // 199: pop2
      // 19a: getfield net/minecraft/class_243.field_1350 D
      // 19d: ldc2_w 2.0
      // 1a0: dconst_1
      // 1a1: dup2_x2
      // 1a2: bipush 1
      // 1a3: dup
      // 1a4: pop2
      // 1a5: bipush 3
      // 1a6: bipush 1
      // 1a7: ishr
      // 1a8: dup
      // 1a9: dup_x1
      // 1aa: dup
      // 1ab: pop2
      // 1ac: iload 1
      // 1ad: ldc2_w 6013971264068059750
      // 1b0: lload 2
      // 1b1: pop2
      // 1b2: pop2
      // 1b3: invokeinterface org/rusherhack/client/api/render/IRenderer3D.drawBox (DDDDDDZZI)V 16
      // 1b8: goto 1c5
      // 1bb: ldc2_w 6013103743701903182
      // 1be: lload 2
      // 1bf: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_5A0BAB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: athrow
      // 1c5: aload 5
      // 1c7: ldc2_w 6016070427168641671
      // 1ca: lload 2
      // 1cb: invokedynamic E (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_5A0BAB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: ldc2_w 6011894239313870434
      // 1d3: lload 2
      // 1d4: pop2
      // 1d5: pop2
      // 1d6: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1d9: checkcast java/lang/Boolean
      // 1dc: ldc2_w 6012617437180475106
      // 1df: lload 2
      // 1e0: pop2
      // 1e1: pop2
      // 1e2: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1e5: ifeq 254
      // 1e8: aload 0
      // 1e9: ldc2_w 6012124563754884095
      // 1ec: lload 2
      // 1ed: pop2
      // 1ee: pop2
      // 1ef: getstatic org/rusherhack/client/impl/җ.ʐ Lorg/rusherhack/client/impl/җ;
      // 1f2: ldc2_w 6015997367706041889
      // 1f5: lload 2
      // 1f6: pop2
      // 1f7: pop2
      // 1f8: getfield org/rusherhack/client/impl/җ.Җ Lorg/rusherhack/core/setting/NumberSetting;
      // 1fb: ldc2_w 6011894239313870434
      // 1fe: lload 2
      // 1ff: pop2
      // 200: pop2
      // 201: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 204: checkcast java/lang/Float
      // 207: ldc2_w 6014277960618273510
      // 20a: lload 2
      // 20b: pop2
      // 20c: pop2
      // 20d: invokevirtual java/lang/Float.floatValue ()F
      // 210: ldc2_w 6016149592928571554
      // 213: lload 2
      // 214: pop2
      // 215: pop2
      // 216: invokeinterface org/rusherhack/client/api/render/IRenderer3D.setLineWidth (F)V 2
      // 21b: aload 0
      // 21c: ldc2_w 6015832663661031038
      // 21f: lload 2
      // 220: pop2
      // 221: pop2
      // 222: invokestatic org/rusherhack/client/impl/җ.ձ ()Lnet/minecraft/class_243;
      // 225: aload 6
      // 227: dconst_1
      // 228: ldc2_w 0.5
      // 22b: dup2_x2
      // 22c: ldc2_w 6012721070065700521
      // 22f: lload 2
      // 230: pop2
      // 231: pop2
      // 232: invokevirtual net/minecraft/class_243.method_1031 (DDD)Lnet/minecraft/class_243;
      // 235: iload 1
      // 236: ldc2_w 6012057158659989667
      // 239: lload 2
      // 23a: pop2
      // 23b: pop2
      // 23c: checkcast net/minecraft/class_243
      // 23f: checkcast net/minecraft/class_243
      // 242: invokeinterface org/rusherhack/client/api/render/IRenderer3D.drawLine (Lnet/minecraft/class_243;Lnet/minecraft/class_243;I)V 4
      // 247: goto 254
      // 24a: ldc2_w 6013103743701903182
      // 24d: lload 2
      // 24e: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_5A0BAB.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: athrow
      // 254: aload 0
      // 255: ldc2_w 6011959350596594396
      // 258: lload 2
      // 259: pop2
      // 25a: pop2
      // 25b: invokeinterface org/rusherhack/client/api/render/IRenderer3D.end ()V 1
      // 260: return
   }

   @Subscribe
   private void Ô(EventPacket$Receive param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_5A0BAB.a J
      // 003: ldc2_w 95492452244525
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -3753933286706426860
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.Ō ()I
      // 011: istore 4
      // 013: aload 0
      // 014: astore 6
      // 016: aload 1
      // 017: ldc2_w -3749008281827106164
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 020: dup
      // 021: astore 0
      // 022: instanceof net/minecraft/class_2708
      // 025: iload 4
      // 027: ifne 0a3
      // 02a: ifeq 094
      // 02d: goto 03d
      // 030: ldc2_w -3754337662208901159
      // 033: lload 2
      // 034: pop2
      // 035: pop2
      // 036: checkcast net/minecraft/class_151
      // 039: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03c: athrow
      // 03d: aload 0
      // 03e: checkcast net/minecraft/class_2708
      // 041: astore 5
      // 043: iload 4
      // 045: ifne 093
      // 048: aload 6
      // 04a: ldc2_w -3755498884013347764
      // 04d: lload 2
      // 04e: pop2
      // 04f: pop2
      // 050: getfield org/rusherhack/client/impl/Module_5A0BAB.ɘ Z
      // 053: ifeq 2b8
      // 056: goto 066
      // 059: ldc2_w -3754337662208901159
      // 05c: lload 2
      // 05d: pop2
      // 05e: pop2
      // 05f: checkcast net/minecraft/class_151
      // 062: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 065: athrow
      // 066: aload 1
      // 067: bipush 5
      // 068: bipush 2
      // 069: ishr
      // 06a: aload 6
      // 06c: aload 5
      // 06e: ldc2_w -3755636905074037662
      // 071: lload 2
      // 072: pop2
      // 073: pop2
      // 074: putfield org/rusherhack/client/impl/Module_5A0BAB.ē Lnet/minecraft/class_2708;
      // 077: bipush 1
      // 078: dup
      // 079: pop2
      // 07a: ldc2_w -3754454598901034182
      // 07d: lload 2
      // 07e: pop2
      // 07f: pop2
      // 080: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 083: goto 093
      // 086: ldc2_w -3754337662208901159
      // 089: lload 2
      // 08a: pop2
      // 08b: pop2
      // 08c: checkcast net/minecraft/class_151
      // 08f: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 092: athrow
      // 093: return
      // 094: aload 1
      // 095: ldc2_w -3749008281827106164
      // 098: lload 2
      // 099: pop2
      // 09a: pop2
      // 09b: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 09e: dup
      // 09f: astore 0
      // 0a0: instanceof net/minecraft/class_2767
      // 0a3: iload 4
      // 0a5: ifne 1a8
      // 0a8: ifeq 184
      // 0ab: goto 0bb
      // 0ae: ldc2_w -3754337662208901159
      // 0b1: lload 2
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: checkcast net/minecraft/class_151
      // 0b7: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ba: athrow
      // 0bb: aload 0
      // 0bc: checkcast net/minecraft/class_2767
      // 0bf: astore 5
      // 0c1: aload 6
      // 0c3: ldc2_w -3752778112144816284
      // 0c6: lload 2
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: getfield org/rusherhack/client/impl/Module_5A0BAB.Į Lorg/rusherhack/core/setting/BooleanSetting;
      // 0cc: ldc2_w -3748765362258991371
      // 0cf: lload 2
      // 0d0: pop2
      // 0d1: pop2
      // 0d2: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0d5: checkcast java/lang/Boolean
      // 0d8: ldc2_w -3754269785359077771
      // 0db: lload 2
      // 0dc: pop2
      // 0dd: pop2
      // 0de: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0e1: iload 4
      // 0e3: ifne 1a8
      // 0e6: ifeq 184
      // 0e9: goto 0f9
      // 0ec: ldc2_w -3754337662208901159
      // 0ef: lload 2
      // 0f0: pop2
      // 0f1: pop2
      // 0f2: checkcast net/minecraft/class_151
      // 0f5: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f8: athrow
      // 0f9: aload 5
      // 0fb: ldc2_w -3755916757290299554
      // 0fe: lload 2
      // 0ff: pop2
      // 100: pop2
      // 101: invokevirtual net/minecraft/class_2767.method_11894 ()Lnet/minecraft/class_6880;
      // 104: ldc2_w -3755809651830255504
      // 107: lload 2
      // 108: pop2
      // 109: pop2
      // 10a: invokeinterface net/minecraft/class_6880.comp_349 ()Ljava/lang/Object; 1
      // 10f: ldc2_w -3752497803617253733
      // 112: lload 2
      // 113: pop2
      // 114: pop2
      // 115: getstatic net/minecraft/class_3417.field_14890 Lnet/minecraft/class_3414;
      // 118: if_acmpne 2b8
      // 11b: goto 12b
      // 11e: ldc2_w -3754337662208901159
      // 121: lload 2
      // 122: pop2
      // 123: pop2
      // 124: checkcast net/minecraft/class_151
      // 127: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12a: athrow
      // 12b: new net/minecraft/class_2338
      // 12e: dup
      // 12f: aload 5
      // 131: ldc2_w -3751795919501230661
      // 134: lload 2
      // 135: pop2
      // 136: pop2
      // 137: invokevirtual net/minecraft/class_2767.method_11890 ()D
      // 13a: d2i
      // 13b: aload 5
      // 13d: ldc2_w -3751544369446711062
      // 140: lload 2
      // 141: pop2
      // 142: pop2
      // 143: invokevirtual net/minecraft/class_2767.method_11889 ()D
      // 146: d2i
      // 147: aload 5
      // 149: ldc2_w -3752940577453734385
      // 14c: lload 2
      // 14d: pop2
      // 14e: pop2
      // 14f: invokevirtual net/minecraft/class_2767.method_11893 ()D
      // 152: d2i
      // 153: invokespecial net/minecraft/class_2338.<init> (III)V
      // 156: dup
      // 157: astore 0
      // 158: ldc2_w -3748497701713982285
      // 15b: lload 2
      // 15c: pop2
      // 15d: pop2
      // 15e: checkcast net/minecraft/class_2382
      // 161: invokestatic org/rusherhack/client/C_B160FD.T (Lnet/minecraft/class_2382;)F
      // 164: fconst_1
      // 165: fcmpg
      // 166: ifgt 177
      // 169: return
      // 16a: ldc2_w -3754337662208901159
      // 16d: lload 2
      // 16e: pop2
      // 16f: pop2
      // 170: checkcast net/minecraft/class_151
      // 173: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 176: athrow
      // 177: aload 6
      // 179: aload 0
      // 17a: ldc2_w -3754825620706812598
      // 17d: lload 2
      // 17e: pop2
      // 17f: pop2
      // 180: putfield org/rusherhack/client/impl/Module_5A0BAB.ś Lnet/minecraft/class_2338;
      // 183: return
      // 184: aload 1
      // 185: ldc2_w -3749008281827106164
      // 188: lload 2
      // 189: pop2
      // 18a: pop2
      // 18b: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 18e: dup
      // 18f: astore 0
      // 190: iload 4
      // 192: ifne 1ac
      // 195: instanceof net/minecraft/class_2777
      // 198: goto 1a8
      // 19b: ldc2_w -3754337662208901159
      // 19e: lload 2
      // 19f: pop2
      // 1a0: pop2
      // 1a1: checkcast net/minecraft/class_151
      // 1a4: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a7: athrow
      // 1a8: ifeq 2b8
      // 1ab: aload 0
      // 1ac: checkcast net/minecraft/class_2777
      // 1af: astore 1
      // 1b0: aload 6
      // 1b2: iload 4
      // 1b4: ifne 1fa
      // 1b7: ldc2_w -3752778112144816284
      // 1ba: lload 2
      // 1bb: pop2
      // 1bc: pop2
      // 1bd: getfield org/rusherhack/client/impl/Module_5A0BAB.Į Lorg/rusherhack/core/setting/BooleanSetting;
      // 1c0: ldc2_w -3748765362258991371
      // 1c3: lload 2
      // 1c4: pop2
      // 1c5: pop2
      // 1c6: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1c9: checkcast java/lang/Boolean
      // 1cc: ldc2_w -3754269785359077771
      // 1cf: lload 2
      // 1d0: pop2
      // 1d1: pop2
      // 1d2: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1d5: ifeq 2b8
      // 1d8: goto 1e8
      // 1db: ldc2_w -3754337662208901159
      // 1de: lload 2
      // 1df: pop2
      // 1e0: pop2
      // 1e1: checkcast net/minecraft/class_151
      // 1e4: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e7: athrow
      // 1e8: aload 6
      // 1ea: goto 1fa
      // 1ed: ldc2_w -3754337662208901159
      // 1f0: lload 2
      // 1f1: pop2
      // 1f2: pop2
      // 1f3: checkcast net/minecraft/class_151
      // 1f6: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1f9: athrow
      // 1fa: ldc2_w -3754825620706812598
      // 1fd: lload 2
      // 1fe: pop2
      // 1ff: pop2
      // 200: getfield org/rusherhack/client/impl/Module_5A0BAB.ś Lnet/minecraft/class_2338;
      // 203: ifnull 2b8
      // 206: ldc2_w -3753335230896378168
      // 209: lload 2
      // 20a: pop2
      // 20b: pop2
      // 20c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 20f: ldc2_w -3753866903991549820
      // 212: lload 2
      // 213: pop2
      // 214: pop2
      // 215: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 218: aload 1
      // 219: ldc2_w -3748874776819413622
      // 21c: lload 2
      // 21d: pop2
      // 21e: pop2
      // 21f: invokevirtual net/minecraft/class_2777.comp_3237 ()I
      // 222: ldc2_w -3754733862782097181
      // 225: lload 2
      // 226: pop2
      // 227: pop2
      // 228: invokevirtual net/minecraft/class_638.method_8469 (I)Lnet/minecraft/class_1297;
      // 22b: dup
      // 22c: astore 0
      // 22d: iload 4
      // 22f: ifne 246
      // 232: ifnull 2b8
      // 235: goto 245
      // 238: ldc2_w -3754337662208901159
      // 23b: lload 2
      // 23c: pop2
      // 23d: pop2
      // 23e: checkcast net/minecraft/class_151
      // 241: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 244: athrow
      // 245: aload 0
      // 246: aload 6
      // 248: ldc2_w -3754825620706812598
      // 24b: lload 2
      // 24c: pop2
      // 24d: pop2
      // 24e: getfield org/rusherhack/client/impl/Module_5A0BAB.ś Lnet/minecraft/class_2338;
      // 251: ldc2_w -3755116546991689656
      // 254: lload 2
      // 255: pop2
      // 256: pop2
      // 257: invokevirtual net/minecraft/class_2382.method_10263 ()I
      // 25a: i2d
      // 25b: aload 6
      // 25d: ldc2_w -3754825620706812598
      // 260: lload 2
      // 261: pop2
      // 262: pop2
      // 263: getfield org/rusherhack/client/impl/Module_5A0BAB.ś Lnet/minecraft/class_2338;
      // 266: ldc2_w -3753433164824403994
      // 269: lload 2
      // 26a: pop2
      // 26b: pop2
      // 26c: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 26f: i2d
      // 270: aload 6
      // 272: ldc2_w -3754825620706812598
      // 275: lload 2
      // 276: pop2
      // 277: pop2
      // 278: getfield org/rusherhack/client/impl/Module_5A0BAB.ś Lnet/minecraft/class_2338;
      // 27b: ldc2_w -3751645065181437372
      // 27e: lload 2
      // 27f: pop2
      // 280: pop2
      // 281: invokevirtual net/minecraft/class_2382.method_10260 ()I
      // 284: i2d
      // 285: ldc2_w -3752368694357920236
      // 288: lload 2
      // 289: pop2
      // 28a: pop2
      // 28b: invokevirtual net/minecraft/class_1297.method_5649 (DDD)D
      // 28e: ldc2_w -3755546124231693613
      // 291: lload 2
      // 292: pop2
      // 293: pop2
      // 294: invokestatic java/lang/Math.sqrt (D)D
      // 297: dconst_1
      // 298: dcmpg
      // 299: ifgt 2b8
      // 29c: aload 6
      // 29e: aconst_null
      // 29f: ldc2_w -3754825620706812598
      // 2a2: lload 2
      // 2a3: pop2
      // 2a4: pop2
      // 2a5: putfield org/rusherhack/client/impl/Module_5A0BAB.ś Lnet/minecraft/class_2338;
      // 2a8: goto 2b8
      // 2ab: ldc2_w -3754337662208901159
      // 2ae: lload 2
      // 2af: pop2
      // 2b0: pop2
      // 2b1: checkcast net/minecraft/class_151
      // 2b4: invokestatic org/rusherhack/client/impl/Module_5A0BAB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2b7: athrow
      // 2b8: return
   }

   static {
      b();
      long var11 = a ^ 91696464759597L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[7];
      int var18 = 0;
      String var17 = "zÙhïÈ³aq¡\u0012:\u007fy9½\u008b\u0010^µö3C¯|¨ãaey*wr³\u00109)òö\u0080\rv+ÜiMûªæXÛ\u0010\u0090(\u0086\u0016üN®\u0004\u008b\u0012Ï¬\u0000MÈ\u0004H°\u0086\u001dc~:\u000b\u000eAr{\u008c\u008e·¬N¸|m\u0017\u0081Æd~<=\u001d§Õ\u008dÀ[º\u0017¸O1\u001dp\\ gÁ¶\u008cÖ«§¼\u008d\u0085Á\u001bÁ\u0004\nÝÒ¡âEC\u001a0\u000eØ\u009dqË0Ú6";
      int var19 = "zÙhïÈ³aq¡\u0012:\u007fy9½\u008b\u0010^µö3C¯|¨ãaey*wr³\u00109)òö\u0080\rv+ÜiMûªæXÛ\u0010\u0090(\u0086\u0016üN®\u0004\u008b\u0012Ï¬\u0000MÈ\u0004H°\u0086\u001dc~:\u000b\u000eAr{\u008c\u008e·¬N¸|m\u0017\u0081Æd~<=\u001d§Õ\u008dÀ[º\u0017¸O1\u001dp\\ gÁ¶\u008cÖ«§¼\u008d\u0085Á\u001bÁ\u0004\nÝÒ¡âEC\u001a0\u000eØ\u009dqË0Ú6"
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
                     c = new String[7];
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
                     String var4 = "x¥é è\u0003ü«\u0010Ê{;¥\u0095Êq@½¥'\u000fág\u009a";
                     int var5 = "x¥é è\u0003ü«\u0010Ê{;¥\u0095Êq@½¥'\u000fág\u009a".length();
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

                  var17 = "¬I\u0002\u000b\u0012{Ü?\u0096ÙÍ«Ü\u008dø¬\u0013¿\u009c\u001c|l\u0007æ\\\u0091¸°\u0097\u001ba{\u0010\u0005\u008e,y\u0091ª\u009d¾Ð@d¶m5åÅ";
                  var19 = "¬I\u0002\u000b\u0012{Ü?\u0096ÙÍ«Ü\u008dø¬\u0013¿\u009c\u001c|l\u0007æ\\\u0091¸°\u0097\u001ba{\u0010\u0005\u008e,y\u0091ª\u009d¾Ð@d¶m5åÅ"
                     .length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 15876;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_5A0BAB", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_5A0BAB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 9406;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_5A0BAB", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_5A0BAB" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 40;
               case 1 -> 46;
               case 2 -> 10;
               case 3 -> 5;
               case 4 -> 59;
               case 5 -> 54;
               case 6 -> 25;
               case 7 -> 36;
               case 8 -> 32;
               case 9 -> 57;
               case 10 -> 17;
               case 11 -> 43;
               case 12 -> 30;
               case 13 -> 15;
               case 14 -> 45;
               case 15 -> 34;
               case 16 -> 12;
               case 17 -> 38;
               case 18 -> 47;
               case 19 -> 18;
               case 20 -> 51;
               case 21 -> 33;
               case 22 -> 20;
               case 23 -> 28;
               case 24 -> 3;
               case 25 -> 6;
               case 26 -> 21;
               case 27 -> 22;
               case 28 -> 35;
               case 29 -> 27;
               case 30 -> 2;
               case 31 -> 29;
               case 32 -> 48;
               case 33 -> 55;
               case 34 -> 8;
               case 35 -> 50;
               case 36 -> 11;
               case 37 -> 39;
               case 38 -> 31;
               case 39 -> 14;
               case 40 -> 13;
               case 41 -> 53;
               case 42 -> 24;
               case 43 -> 19;
               case 44 -> 60;
               case 45 -> 56;
               case 46 -> 26;
               case 47 -> 58;
               case 48 -> 44;
               case 49 -> 42;
               case 50 -> 41;
               case 51 -> 7;
               case 52 -> 61;
               case 53 -> 1;
               case 54 -> 16;
               case 55 -> 49;
               case 56 -> 9;
               case 57 -> 0;
               case 58 -> 52;
               case 59 -> 62;
               case 60 -> 37;
               case 61 -> 4;
               case 62 -> 23;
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

            k[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      j[0] = "xoJL'WduH\u0010=Ctv\u0003\u00019KrsYL<Ogq\u0003ɞ";
      j[1] = "5_B\u0003Qj5_U_]e/\u0014UA]p(e\u0004\u001e\u000f;";
      j[2] = "9A\b*B}9A\u001fvNr#\n\u001fhNg${O5\u001f";
      j[3] = "\u0000y\n93\u001d\u0000y\u001de?\u0012\u001a2\u001d{?\u0007\u001dCI#h";
      j[4] = "?3;\\\u0017$#)9\u0000\r03*r\u0011\t85/(\\\f< -rɪ";
      j[5] = int.class;
      k[5] = "java/lang/Integer";
      j[6] = ":Gqh\fP:Gf4\u0000_ \ff*\u0000J'}3uU";
      j[7] = "`Zo_ty`Zx\u0003xvz\u0011x\u001dxc}`)F)(";
      j[8] = void.class;
      k[8] = "java/lang/Void";
      j[9] = boolean.class;
      k[9] = "java/lang/Boolean";
      j[10] = "\u00018KM\u0018\u0015\u001d\"I\u0011\u0002\u0001\r!\u0002\u0000\u0006\t\u000b$XM\u000b\u0010\u0007dk\u000f\u0005\u0002\u000f&_";
      j[11] = "W\u001a\u001d\u0017kYW\u001a\nKgVMQ\nUgCJ X\f7";
      j[12] = "+\u0000/Co\n+\u00008\u001fc\u00051K8\u0001c\u00106:mU:S";
      j[13] = "p?\u0010y~\n{0\u00016\u001f\u0004p;\u0005l";
      j[14] = "V:\u0002UR\fJ \u0000\tH\u0018Z#K\u0018L\u0010\\&\u0011Ub";
      j[15] = "<z'\u0012NC<z0NBL&10PBY!@a\u000f\u001b\u0018";
      j[16] = float.class;
      k[16] = "java/lang/Float";
      j[17] = "G\u0004Eb2mG\u0004R>>b]OR >wZ>\u0003{h3";
      j[18] = "I*yG_nU0{\u001bEzE30\nBiCvm\fYoO6yG~~R,w\u0007J";
      j[19] = "GDv@1nGDa\u001c=a]\u000fa\u0002=tZ~0Yj0";
      j[20] = double.class;
      k[20] = "java/lang/Double";
      j[21] = "bF$Y\f\u001d~\\&\u0005\u0016\tn_m\u0014\u0012\u0001hZ7Y\u001f\u0018d\u001a&\u0001\u001b\u0006yGm\u0019\u001b\u001cz[1\u001cP-{Q-\u0003.\tn_&\u0003";
      j[22] = "\u001dT0pP$\u001dT',\\+\u0007\u001f'2\\>\u0000nvk\u0004{";
      j[23] = "\u001b1'6e]\u001b10jiR\u0001z0tiG\u0006\u000be+0";
      j[24] = ".I]~na%FL1\u0002b+DN~.";
      j[25] = "\u000b[\u007faF7\u0017A}=\\#\u0007B6,[0\u0001\u0007}9Q,\u0010\u0007l6D'Jln*Z6'Hv,Q.\bHz#Q";
      j[26] = " cIw*$ c^+&+:(^5&>=Y\u000emvz";
      j[27] = "\u0017\u0019\u00033\u0018f\u0017\u0019\u0014o\u0014i\rR\u0014q\u0014|\n#D)D;";
      j[28] = "+z R4<+z7\u000e83117\u00108&6@eN`b";
      j[29] = "0R\u0011\u007f\u0010e,H\u0013#\nq<KX2\rb:\u000e\u00054\u0016d6N\u0011\u007f \u007f0L\u00130\fC:T\u00028\fw";
      j[30] = "\u0011W1w\u007f\u000e\u001aX 8\u001c\u0003\u000f^";
      j[31] = "v\u0000a\u0019\u0015Fj\u001acE\u000fRz\u0019(T\u000bZ|\u001cr\u0019\u0006Cp\\tR\tW|\u0000(~5Vw\u0016cE\u0002A*6";
      j[32] = "\\;;@ah@!9\u001c{|P\"r\r\u007ftV'(@zpC%rӹ";
      j[33] = "OYSI\u000e{OYD\u0015\u0002tU\u0012D\u000b\u0002aRc\u0015SP";
      j[34] = "\u0010oz\u000e1\u000f\fuxR+\u001b\u001cv3C/\u0013\u001asi\u000e\"\n\u00163nE7\u000e\u0016sz\u000e\u0000\u0015\u0013ros&\u000e\u000btsG";
      j[35] = "\u0006M@:DZ\u001aWBf^N\nT\twY]\f\u0011R`_C\u001a\u0011d{Z@\u001bjS}Z\\";
      j[36] = "|s/g8\u001f`i-;\"\u000bpjf*&\u0003vo<g+\u001az/-?/\u0004grf;/\u0004wd:g\u000f\u001cvo<\u001b/\u0004wd:z\u000e";
      j[37] = "|\u000fjAh;|\u000f}\u001dd4fD}\u0003d!a5/_4j ";
      j[38] = "~n\r\\\u001d0~n\u001a\u0000\u0011?d%\u001a\u001e\u0011*cTMGHn";
      j[39] = "\tCW\rE\u001b\u0015YUQ_\u000f\u0005Z\u001e@X\u001c\u0003\u001fCFC\u001a\u000f_W\ry\u001b\u000bSUQd\u000b\u0012EYMP";
      j[40] = "O;2@\u000f5D4#\u000fg5J;0";
      j[41] = "\u001bi\u000ew\r\u0003\u0007s\f+\u0017\u0017\u0017pG:\u0013\u001f\u0011u\u001dw\u001e\u0006\u001d5\u001c-\u0016\u001a\u00075 7\u000f\u0003\u0000Y\u001c0\u0013\u0012\u0011i";
      j[42] = " \\P#\u001a\u001f+SAlg\u00078TH%";
      j[43] = "\u0004Qsa\u0018{\u0018Kq=\u0002o\bH:,\u0006g\u000eM`a\u000b~\u0002\rg*\u001ez\u0002Msa(g\u0005GG*\u001ez\u0002Ms";
      j[44] = "5\u0006\u001dd\tA)\u001c\u001f8\u0013U9\u001fT)\u0017]?\u001a\u000ed\u001aD3Z\u001c/\u001a@/\u0006\u001fd\u0016[>\u0001\u0016/Uy5\u0010\u000f&\u001e";
      j[45] = "cD ]\b]J}<G\n\u0001Pi,DA\u0010Wz*\u0001\u001c\u0016L|&A\b]km;[\u0006\u001d_3";
      j[46] = "!\b\u0005\u0016NS<\u001d]4\u000f^$\u001b";
      j[47] = "ueYU;Bi\u007f[\t!Vy|\u0010\u0018%^\u007fyJU(Gs9K\u0012grvrS\u001e'CXvM\u001e";
      j[48] = "\u0011\u000ew2Fc\r\u0014un\\w\u001d\u0017>\u007fX\u007f\u001b\u0012d2Uf\u0017RvyUb\u000b\u000eu2Yy\u001a\t|y\u001a[\u0011\u0018epQU\u001f\bu{[d\u0007";
      j[49] = "\u0013vk6\\E\u000flijFQ\u001fo\"{AB\u0019*nq@TRoia\u0000y7au";
      j[50] = "\u0018yN!9]\u0018yY}5R\u00022Yc5G\u0005C\u000b7d\u0006";
      j[51] = "T \u000f\u0015a\u0013T \u0018Im\u001cNk\u0018Wm\tI\u001aJ\f5H";
      j[52] = "L\u0007kK#%L\u0007|\u0017/*VL|\t/?Q=.Rwu";
      j[53] = "%}c#\"(9ga\u007f8<)d*n?//!a{53>!wy1:/!Wy1:/";
      j[54] = ".\u000fIT<\u00192\u0015K\b&\r\"\u0016\u0000\u0019\"\u0005$\u0013ZT/\u001c(SK\f+\u00025\u000e\u0000\u0019\"\u0005$\u0013ZT\u000b\u001a$\u0013Z/>\b \tK";
      j[55] = "\"\u00034\u00136\u000e'P9A\u000fiKV>\u00075VwBl\u000355!Z?\u0002u\u000e9R4\u0001\u000f";
      j[56] = "v\u0013\\k\u0013\u0002cCFou\rz\u001cCVN\\&F;=N\u0018~\u0003R{LVfy";
      j[57] = "\u000b\u0015y\u00143h\u0000\u001dtH\n2\u00012d\u0004F4\u0005\u0017\tKk:J\u00129\f29\u0019q";
      j[58] = "-S\u001bm\u0001\u001e*GFsmK/Gw2RYqEMr\u0010Zv+";
      j[59] = "t\u0003pbe*y\rm5\u0015\"r\u000eS5q0rr<8+3|\u0016m?*p\u001f";
      j[60] = "2\u0019\u000b\u0001\u000e\u001bm\u0004\u0000Ua˧W\u0019\u000b\n\u000f\u00103F\u0016\u0001[";
      j[61] = "d&j\u0005%-c27\u001bIyz7y (sm^`_0e8n=\tu.\u00008=\u001d9-0ekXr\u0015<ex\u00073|zg6\u001fI+?!>\nsk}\"9d";
      j[62] = "Z3xh`uT5#a\u0010&YsCz{*Ys\u001b}\u007f+^4!mb.\u0004\u000f";
      j[63] = "\u0015\u000b{0\\5\u001dKl-#9\u001e\fN8G+\u001e*_\u001b#jH\u000es+J,J@kQ";
      j[64] = "\u000f\u0007SjY \bYWkeč4T\u000b.\u00063]\u0012\t`\u001eI";
      j[65] = "n=*a^%8o{ZΒ_j:b\"\u00160dew?";
      j[66] = "Wx!Ih=Pde\u0012\u000b?\u0006h{\u0012g\rR-\"H4ZVuk\b;$\u000b{v\u0013\u000bdTk#\u001b1$\u0016h$u";
      j[67] = "\u001c+Sw\u0003?C-\u0017~y(D;J\".\u007f\u001bf\u0011N\u0016xU$G\u007f\u0015>_.";
      j[68] = "Z<\t\n+\u0011\u0007jLA\u0013DQ{\u0010\u001d\u007fv\u0005?KC\u0013L\u0004>\u0012G-\u001fL7\rz~\u0019\u0005eMD-Q\fzp\u0017+\u0018^:NDc\u0011A\u0007\u0016AjQ\u00047K\u0017/\u001a<";
      j[69] = "xgS+NOxbA?7\u0014\u007f>U4^\u0018F0U$Z~&8XiTNaa[:7";
      j[70] = "\u007f)\"\u0013L: *!H3*b=!\fK?b9!\u001cBV$o9\u0014I?bmw\f3j#*$\rZ,!d<w\u000fmf7=\u001eIo(/G";
      j[71] = " \f\u0012=\u0003=}ZWv;c'Z\u000f!l4}\nRMV5\u007fUVs\u0005}vJ";
      j[72] = "\u0000\u0011\u0018&k\u0006\u001a\u001aY}\u0010G\r\u0014#wvW\r\f\fs|<^\t\u0001.s\f\u0019P\u0002}\u0010\u0002_\u0017Pp*B\u001d\u0014W\u001e";
      j[73] = "\\\u007fF(X\u001dXp^>\"my^s\b\"]OkX4\u001dY@sN";
      j[74] = "LS%1\u000e\u000e\u001a\u0001t\nWt\u001bY!i\u0004\u0012\u0014\u0014/l>D\u001aV|0XKWXy\n";
      j[75] = "h=YD\u0018A(n\\VvJ}xmX\u0010I}~ZOvAhhVYNF|5H5";
      j[76] = "\n@;HN?@F9C+\u001d>dRlqE\n@;HN?@F9C";
      j[77] = "K\u0015 sF|\u001dGqHĥ\u0006Q_wxHiG\u0014v";
      j[78] = "\u0014kiKC\u007f\u00171aN,v\u000bhx|\u0017$P=\u0000M\u0017d\u001c50\u0010A!W\r";
      j[79] = "%\"\r\u001d'-&d\u0007\u0017Ny'`\u001d\b\"Kz C^N qb\u001e\u0015'fs,\u0006o,{:wF\u001e*vq}}";
      j[80] = "*}LODaw+\t\u0004|?-+QS+hw{\u000f?\u0011iu$\b\u0001B!|;";
      j[81] = "A+#b]TW`\"R\u0006V@:)>4\u0002\u0004`pic\u0007\u0007$-(\nA\u0005j5R";
      j[82] = "ZwmN8\u001d\u001a$h\\V\u0016O2FV*\u0003C>XC?\u0012ANz\\<\u0002^u3@m\u001a\"";
      j[83] = "_+\u00144B\r_.\u0006 ;BVq\u000b+|R?+\u0017/\u000b_\u000flN,X<_+\u00144B\r_.\u0006 ;";
      j[84] = "Xv1QkY^t=V\u0001G\u000fi0Hmu\\-k\u0017\u0001\u001bZ%>Q9_S/,M\u0001";
      j[85] = " \u0005Q\u0016.,}\u000bL\r\u001e9z\u0001Y<%h'T!\u0013x;}\u000bC\u0010\"3xd";
      j[86] = "\"[W\u0014\u0002z%O\n\nn.<JD?\t2FN\u0003L\f\u007fx\u001dKE\u0013B+\u001b\u0002\u0017S|xS\u000b\bn/~\u001aYHP|6\u0013Fu\u0003z\u007fA\u0006KP2v^;\u0018V{$\u001e\u0005K\u001er;#VMW {\u001d\u0005\u0005^?F\u001dZ\u001c^!vZ\u0003\u001f\rBxBRE\rr?\u001bQ\u0016n~}]X\u000f\u00078\u007f\u0013@uP}9\u001bUO\u0010?:\u001c;";
      j[87] = "ID\u00007O\u0010\u0002\u0001\u0004:\u0001+7:}j\u0005V\u0014\u000eF!@R\u0019@";
      j[88] = "8)~\u0000\u0006vn{/;ĭ\fbs4F\u0006r?})]";
      j[89] = "_k\u0013Bh\u000f\t9Byǻu^+B\u0018'\u0016VkU\u0005";
      j[90] = ")L\u007f7\u0004Z\u007f\u001e.\fɤ p\u0016,<W\u00107O/o";
      j[91] = "O2(JCwEg*\t#~Ry14N=\u0012ap\n\u001du\u001b~MY\u001b<I>s\nS5V\u0003";
      j[92] = "*E\u001c\u0002\u0011w\u007f\u001c^Epu+PE\u001a\u001cG\u007f\u0015\u0015LL\u0010vO@\u0014\u0010ty\\\u001fDp";
      j[93] = "2.TW/\u0005(2LTW\u0014,;C\u0016\t\u0013,!Gj=\u001f'!PQ%\u0017,\"*";
      j[94] = "\u00069=oQa\u001b6?:+vy:y0P8A<xz\u001aZ\u0005<9qIb\u0003=s;+";
      j[95] = "[^aef2TM>5\u0006=\fX|[=jZ=5h8(\bYdo9kk";
      j[96] = "c%\u0015V\u0019hun\u0014fBjb4\u001f\np>&nF^';%*\u001b\u001cN}'d\u0003f";
      j[97] = ">_YZ\u007fXaY\u001dS\u0005OfO@\u000fR\u00188\u0018\u0018c?Bf\\N\u00189@j[";
      j[98] = "\fzu \u0013\u000eY#7gr\f\ro,8\u001e>Y*|oCi\r+u=OW^c|\"r";
      j[99] = "-6\u0003w$q4n\u0001l\u001b2V/\u00000`|n)\u0001z*\u001e*)@qy&,(\n;\u001b";
      j[100] = "Y\u0006\r>hN_\u0004\u00019\u0002P\u000e\u0019\f'nb]]Pp\u0002\tX\u001b\u000f:kOZU\u0017@";
      j[101] = "Tu\u0011h<7\u0002'@SRMN$K3v T7P!";
      j[102] = "xPjH,J-\t(\u000fMHyE3P!z-\u0000c\u0006u-y\u0001jUp\u0013*IcJM";
      j[103] = "\t\u001b\u000fBQU\u0001_\bDH8_O\r|WQ_Oq\u001e\u0013ETPJUVAY\u001eq";
      j[104] = "-xCQ$\u0010,}\u0003[J\u0004>,\u0018F6\u0013)\u0018\u0014A6\u001f5,\u0002=4\u001b!8\u0014\\1\u0013=(y\u0003u\u0001k-CC7\u0002lC";
      j[105] = "m?gl%m)6m~9U1j+b<9\u0003<n?diTu'?8ief<l*Ujf>28e-?=a[";
      j[106] = "`SE\u001dI\u001a=\u0005\u0000VqDg\u0005X\u0001&\u0013=U\u0004m\u001c\u0012?\n\u0001SOZ6\u0015";
      j[107] = ")H\u000fd(s.\\RzD'7Y\u001cO#;MM\u0012htu\"[YiDu,YSft2uZ\u0000\u0005z*$\u0000\u00005=s'Sc9\u007f5.J\n\u007f}{60]:;s#\n\u001dx8tM";
      j[108] = ";]sp\u0003\u0005=\u00174\"lP;\u0001mv;\u0007f\\8\"l\\b\u0013ovR\u00075\u00019";
      j[109] = "%7\"!6\u0011\"i& \nβ\u001edzei\u0002w\"x+qx";
      j[110] = "!p9MzH'}rGA\\.k)A-n~)u\u0017AT{.+\u001b\u007f\u00073'4&,\u0001zut\u0018\u007fIsjIKy\u0000!*w\u00181\t>\u0017$\u001ex[~)wVqDC";
      j[111] = "NR\ny -\u0000P\u000e/\u001d ]\u0001\u000f$J~\u0006WPHo>\u0001\u000fWy|%R\u001d";
      j[112] = "@u\u0018\u0014f*\u0016'I/ŰPDrPW.?J-EJ";
      j[113] = "j7Vdt\u0005m#\u000bz\u0018Wc [c\u0018Dm%Ay#\rqtY\u0005&\u0002qwT?f@rp:";
      j[114] = "@\u0006Q^\u0006(F\u0004]Yl=\u001b\bTL;hKY\f P?@YSGW#\u0004\u0002";
      j[115] = "\u000b\r\u007fF.\u0001T\u0010t\u0012AԜn\u000e!Q1]^Sw\u0014ze";
      j[116] = "-!\u001banH{sJZƵ2)&S\"&]'yF?";
      j[117] = "Z\\'kSw\u0005A,?<ҍ?C'i\u0000u\u000eFsb\u0006";
      j[118] = "NAG1\r.\u001b\u0018\u0005vl,OT\u001e)\u0000\u001e\u001b\u0011N\u007fWIO\u0010G,Qw\u001cXN3l";
      j[119] = "&-\u001d>\u0006-!9@ jn/)5>\fx\u001d4\u001d#\n\u0015(0\u001e\"\u0010.08\u0015!j+}*I1Pk?)N_";
      j[120] = "( \u0013CD-p%A[.v|BFWS*m;\u0019Q\u0017#";
      j[121] = "NQho4\fX\u001ai_o\u000eO@b3]Z\u000b\u001a;c\n_\b^f%c\u0019\n\u0010~_";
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
               var12 = D(973821828724097L, 0L);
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
               var23 = D(973821828724097L, 0L);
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
               var23 = D(973821828724097L, 0L);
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
         if (var8 != 'E' && var8 != 'p' && var8 != 'X' && var8 != 205) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 218) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 234) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'E') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'p') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'X') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_5A0BAB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
