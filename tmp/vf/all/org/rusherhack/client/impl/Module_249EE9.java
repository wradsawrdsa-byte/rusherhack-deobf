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
import net.minecraft.class_151;
import org.rusherhack.client.C_50E836;
import org.rusherhack.client.api.events.client.EventTimerSpeed;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_249EE9 extends ToggleableModule {
   private final BooleanSetting ө;
   private final BooleanSetting Ȯ;
   private float ѷ;
   private final NumberSetting<Integer> Ϛ;
   private final EnumSetting<Enum_228EAE> Ҕ;
   public static Module_249EE9 Ǔ;
   private int ƀ;
   public boolean Ҳ;
   private static final long a = C_D10D50.a(-2133243862067604627L, -407869085220115035L, MethodHandles.lookup().lookupClass()).a(104490617173047L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[75];
   private static final String[] k = new String[75];

   @Subscribe
   private void ȵ(EventTimerSpeed param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_249EE9.a J
      // 03: ldc2_w 112223521001646
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -6668191999242215734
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
      // 18: iload 4
      // 1a: ifeq 5a
      // 1d: ldc2_w -6672031138780924944
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: getfield org/rusherhack/client/impl/Module_249EE9.Ҕ Lorg/rusherhack/core/setting/EnumSetting;
      // 26: ldc2_w -6669361171881534857
      // 29: lload 2
      // 2a: pop2
      // 2b: pop2
      // 2c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2f: ldc2_w -6668026216104317752
      // 32: lload 2
      // 33: pop2
      // 34: pop2
      // 35: getstatic org/rusherhack/client/impl/Enum_228EAE.TIMER Lorg/rusherhack/client/impl/Enum_228EAE;
      // 38: if_acmpeq 59
      // 3b: goto 4b
      // 3e: ldc2_w -6667677450293246392
      // 41: lload 2
      // 42: pop2
      // 43: pop2
      // 44: checkcast net/minecraft/class_151
      // 47: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4a: athrow
      // 4b: return
      // 4c: ldc2_w -6667677450293246392
      // 4f: lload 2
      // 50: pop2
      // 51: pop2
      // 52: checkcast net/minecraft/class_151
      // 55: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 58: athrow
      // 59: aload 1
      // 5a: ldc2_w -6669232942341192871
      // 5d: lload 2
      // 5e: pop2
      // 5f: pop2
      // 60: getfield org/rusherhack/client/impl/Module_249EE9.ѷ F
      // 63: fconst_1
      // 64: fcmpl
      // 65: iload 4
      // 67: ifeq 90
      // 6a: ifeq b1
      // 6d: goto 7d
      // 70: ldc2_w -6667677450293246392
      // 73: lload 2
      // 74: pop2
      // 75: pop2
      // 76: checkcast net/minecraft/class_151
      // 79: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7c: athrow
      // 7d: bipush 5
      // 7e: bipush 2
      // 7f: ishr
      // 80: goto 90
      // 83: ldc2_w -6667677450293246392
      // 86: lload 2
      // 87: pop2
      // 88: pop2
      // 89: checkcast net/minecraft/class_151
      // 8c: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8f: athrow
      // 90: aload 0
      // 91: dup_x1
      // 92: aload 1
      // 93: ldc2_w -6669232942341192871
      // 96: lload 2
      // 97: pop2
      // 98: pop2
      // 99: getfield org/rusherhack/client/impl/Module_249EE9.ѷ F
      // 9c: ldc2_w -6672010433890338352
      // 9f: lload 2
      // a0: pop2
      // a1: pop2
      // a2: invokevirtual org/rusherhack/client/api/events/client/EventTimerSpeed.setSpeed (F)V
      // a5: bipush 1
      // a6: dup
      // a7: pop2
      // a8: ldc2_w -6668123215473342305
      // ab: lload 2
      // ac: pop2
      // ad: pop2
      // ae: invokevirtual org/rusherhack/client/api/events/client/EventTimerSpeed.setOverrideTimer (Z)V
      // b1: return
   }

   @Override
   public String getMetadata() {
      long var1 = a ^ 68553936491454L;
      long var10002 = 2334010922544218462L;
      int var10000 = this.ƀ;
      var10002 = 2339877825262930266L;
      var10002 = 2333413340340377959L;
      Integer var10001 = this.Ϛ.getValue();
      var10002 = 2333830981406450423L;
      int var4 = var10001;
      var10002 = 2334367054505625334L;
      var10000 = Math.min(var10000, var4);
      long var5 = 2333155591405070951L;
      return String.valueOf(var10000);
   }

   @Subscribe
   private void ȑ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_249EE9.a J
      // 003: ldc2_w 30498674407372
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 293041476934510212
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.Ō ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w 294335316324556213
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_249EE9.Ҳ Z
      // 021: iload 4
      // 023: ifne 059
      // 026: ifeq 03a
      // 029: goto 039
      // 02c: ldc2_w 294382158873501994
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: return
      // 03a: aload 1
      // 03b: iload 4
      // 03d: ifne 2f1
      // 040: ldc2_w 291510719570328782
      // 043: lload 2
      // 044: pop2
      // 045: pop2
      // 046: invokevirtual org/rusherhack/client/impl/Module_249EE9.հ ()Z
      // 049: goto 059
      // 04c: ldc2_w 294382158873501994
      // 04f: lload 2
      // 050: pop2
      // 051: pop2
      // 052: checkcast net/minecraft/class_151
      // 055: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 058: athrow
      // 059: ifeq 2f0
      // 05c: aload 1
      // 05d: ldc2_w 291136022176306322
      // 060: lload 2
      // 061: pop2
      // 062: pop2
      // 063: getfield org/rusherhack/client/impl/Module_249EE9.Ҕ Lorg/rusherhack/core/setting/EnumSetting;
      // 066: ldc2_w 293814750654659861
      // 069: lload 2
      // 06a: pop2
      // 06b: pop2
      // 06c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 06f: checkcast org/rusherhack/client/impl/Enum_228EAE
      // 072: ldc2_w 290641827888696724
      // 075: lload 2
      // 076: pop2
      // 077: pop2
      // 078: invokevirtual java/lang/Enum.ordinal ()I
      // 07b: lookupswitch 628 2 0 38 1 387
      // 094: ldc2_w 294382158873501994
      // 097: lload 2
      // 098: pop2
      // 099: pop2
      // 09a: checkcast net/minecraft/class_151
      // 09d: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a0: athrow
      // 0a1: aload 1
      // 0a2: goto 0b2
      // 0a5: ldc2_w 294382158873501994
      // 0a8: lload 2
      // 0a9: pop2
      // 0aa: pop2
      // 0ab: checkcast net/minecraft/class_151
      // 0ae: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b1: athrow
      // 0b2: bipush 0
      // 0b3: ifne 1fb
      // 0b6: ldc2_w 294483801685255468
      // 0b9: lload 2
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: getfield org/rusherhack/client/impl/Module_249EE9.ƀ I
      // 0bf: iload 4
      // 0c1: ifne 10d
      // 0c4: goto 0d4
      // 0c7: ldc2_w 294382158873501994
      // 0ca: lload 2
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: checkcast net/minecraft/class_151
      // 0d0: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d3: athrow
      // 0d4: ifle 1ea
      // 0d7: goto 0e7
      // 0da: ldc2_w 294382158873501994
      // 0dd: lload 2
      // 0de: pop2
      // 0df: pop2
      // 0e0: checkcast net/minecraft/class_151
      // 0e3: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e6: athrow
      // 0e7: bipush 5
      // 0e8: bipush 3
      // 0e9: ishr
      // 0ea: aload 1
      // 0eb: bipush 3
      // 0ec: bipush 1
      // 0ed: ishr
      // 0ee: dup
      // 0ef: dup
      // 0f0: pop2
      // 0f1: ldc2_w 294335316324556213
      // 0f4: lload 2
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: putfield org/rusherhack/client/impl/Module_249EE9.Ҳ Z
      // 0fa: bipush 1
      // 0fb: dup
      // 0fc: pop2
      // 0fd: goto 10d
      // 100: ldc2_w 294382158873501994
      // 103: lload 2
      // 104: pop2
      // 105: pop2
      // 106: checkcast net/minecraft/class_151
      // 109: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10c: athrow
      // 10d: dup
      // 10e: istore 0
      // 10f: aload 1
      // 110: dup
      // 111: ldc2_w 294483801685255468
      // 114: lload 2
      // 115: pop2
      // 116: pop2
      // 117: getfield org/rusherhack/client/impl/Module_249EE9.ƀ I
      // 11a: swap
      // 11b: ldc2_w 291273379056676136
      // 11e: lload 2
      // 11f: pop2
      // 120: pop2
      // 121: getfield org/rusherhack/client/impl/Module_249EE9.Ϛ Lorg/rusherhack/core/setting/NumberSetting;
      // 124: ldc2_w 293814750654659861
      // 127: lload 2
      // 128: pop2
      // 129: pop2
      // 12a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 12d: checkcast java/lang/Integer
      // 130: ldc2_w 293097973840561797
      // 133: lload 2
      // 134: pop2
      // 135: pop2
      // 136: invokevirtual java/lang/Integer.intValue ()I
      // 139: ldc2_w 294831378506310276
      // 13c: lload 2
      // 13d: pop2
      // 13e: pop2
      // 13f: invokestatic java/lang/Math.min (II)I
      // 142: if_icmpge 189
      // 145: iinc 0 1
      // 148: ldc2_w 291578317730300571
      // 14b: lload 2
      // 14c: pop2
      // 14d: pop2
      // 14e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 151: ldc2_w 293714775448590325
      // 154: lload 2
      // 155: pop2
      // 156: pop2
      // 157: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 15a: ldc2_w 294177282425126824
      // 15d: lload 2
      // 15e: pop2
      // 15f: pop2
      // 160: invokevirtual net/minecraft/class_746.method_5773 ()V
      // 163: iload 0
      // 164: iload 4
      // 166: ifne 1cd
      // 169: goto 179
      // 16c: ldc2_w 294382158873501994
      // 16f: lload 2
      // 170: pop2
      // 171: pop2
      // 172: checkcast net/minecraft/class_151
      // 175: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 178: athrow
      // 179: goto 10f
      // 17c: ldc2_w 294382158873501994
      // 17f: lload 2
      // 180: pop2
      // 181: pop2
      // 182: checkcast net/minecraft/class_151
      // 185: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 188: athrow
      // 189: aload 1
      // 18a: dup
      // 18b: bipush 3
      // 18c: bipush 3
      // 18d: ixor
      // 18e: bipush 1
      // 18f: dup
      // 190: pop2
      // 191: ldc2_w 294335316324556213
      // 194: lload 2
      // 195: pop2
      // 196: pop2
      // 197: putfield org/rusherhack/client/impl/Module_249EE9.Ҳ Z
      // 19a: iload 4
      // 19c: ifne 1eb
      // 19f: ldc2_w 292903835768614223
      // 1a2: lload 2
      // 1a3: pop2
      // 1a4: pop2
      // 1a5: getfield org/rusherhack/client/impl/Module_249EE9.Ȯ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1a8: ldc2_w 293814750654659861
      // 1ab: lload 2
      // 1ac: pop2
      // 1ad: pop2
      // 1ae: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1b1: checkcast java/lang/Boolean
      // 1b4: ldc2_w 293187428247860897
      // 1b7: lload 2
      // 1b8: pop2
      // 1b9: pop2
      // 1ba: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1bd: goto 1cd
      // 1c0: ldc2_w 294382158873501994
      // 1c3: lload 2
      // 1c4: pop2
      // 1c5: pop2
      // 1c6: checkcast net/minecraft/class_151
      // 1c9: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1cc: athrow
      // 1cd: ifeq 1ea
      // 1d0: aload 1
      // 1d1: ldc2_w 291347911894799805
      // 1d4: lload 2
      // 1d5: pop2
      // 1d6: pop2
      // 1d7: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.toggle ()V
      // 1da: goto 1ea
      // 1dd: ldc2_w 294382158873501994
      // 1e0: lload 2
      // 1e1: pop2
      // 1e2: pop2
      // 1e3: checkcast net/minecraft/class_151
      // 1e6: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e9: athrow
      // 1ea: aload 1
      // 1eb: bipush 3
      // 1ec: bipush 3
      // 1ed: ixor
      // 1ee: bipush 1
      // 1ef: dup
      // 1f0: pop2
      // 1f1: ldc2_w 294483801685255468
      // 1f4: lload 2
      // 1f5: pop2
      // 1f6: pop2
      // 1f7: putfield org/rusherhack/client/impl/Module_249EE9.ƀ I
      // 1fa: return
      // 1fb: goto 0b2
      // 1fe: aload 1
      // 1ff: ldc2_w 294483801685255468
      // 202: lload 2
      // 203: pop2
      // 204: pop2
      // 205: getfield org/rusherhack/client/impl/Module_249EE9.ƀ I
      // 208: iload 4
      // 20a: ifne 26a
      // 20d: ifle 316
      // 210: goto 220
      // 213: ldc2_w 294382158873501994
      // 216: lload 2
      // 217: pop2
      // 218: pop2
      // 219: checkcast net/minecraft/class_151
      // 21c: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 21f: athrow
      // 220: aload 1
      // 221: dup
      // 222: dup
      // 223: ldc2_w 294483801685255468
      // 226: lload 2
      // 227: pop2
      // 228: pop2
      // 229: getfield org/rusherhack/client/impl/Module_249EE9.ƀ I
      // 22c: bipush 5
      // 22d: bipush 2
      // 22e: ishr
      // 22f: dup
      // 230: dup
      // 231: pop2
      // 232: isub
      // 233: ldc2_w 294483801685255468
      // 236: lload 2
      // 237: pop2
      // 238: pop2
      // 239: putfield org/rusherhack/client/impl/Module_249EE9.ƀ I
      // 23c: iload 4
      // 23e: ifne 2db
      // 241: goto 251
      // 244: ldc2_w 294382158873501994
      // 247: lload 2
      // 248: pop2
      // 249: pop2
      // 24a: checkcast net/minecraft/class_151
      // 24d: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 250: athrow
      // 251: ldc2_w 294483801685255468
      // 254: lload 2
      // 255: pop2
      // 256: pop2
      // 257: getfield org/rusherhack/client/impl/Module_249EE9.ƀ I
      // 25a: goto 26a
      // 25d: ldc2_w 294382158873501994
      // 260: lload 2
      // 261: pop2
      // 262: pop2
      // 263: checkcast net/minecraft/class_151
      // 266: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 269: athrow
      // 26a: ifne 2da
      // 26d: aload 1
      // 26e: iload 4
      // 270: ifne 2cf
      // 273: goto 283
      // 276: ldc2_w 294382158873501994
      // 279: lload 2
      // 27a: pop2
      // 27b: pop2
      // 27c: checkcast net/minecraft/class_151
      // 27f: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 282: athrow
      // 283: ldc2_w 292903835768614223
      // 286: lload 2
      // 287: pop2
      // 288: pop2
      // 289: getfield org/rusherhack/client/impl/Module_249EE9.Ȯ Lorg/rusherhack/core/setting/BooleanSetting;
      // 28c: ldc2_w 293814750654659861
      // 28f: lload 2
      // 290: pop2
      // 291: pop2
      // 292: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 295: checkcast java/lang/Boolean
      // 298: ldc2_w 293187428247860897
      // 29b: lload 2
      // 29c: pop2
      // 29d: pop2
      // 29e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 2a1: ifeq 2ce
      // 2a4: goto 2b4
      // 2a7: ldc2_w 294382158873501994
      // 2aa: lload 2
      // 2ab: pop2
      // 2ac: pop2
      // 2ad: checkcast net/minecraft/class_151
      // 2b0: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2b3: athrow
      // 2b4: aload 1
      // 2b5: ldc2_w 291347911894799805
      // 2b8: lload 2
      // 2b9: pop2
      // 2ba: pop2
      // 2bb: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.toggle ()V
      // 2be: goto 2ce
      // 2c1: ldc2_w 294382158873501994
      // 2c4: lload 2
      // 2c5: pop2
      // 2c6: pop2
      // 2c7: checkcast net/minecraft/class_151
      // 2ca: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2cd: athrow
      // 2ce: aload 1
      // 2cf: fconst_1
      // 2d0: ldc2_w 292842094313481275
      // 2d3: lload 2
      // 2d4: pop2
      // 2d5: pop2
      // 2d6: putfield org/rusherhack/client/impl/Module_249EE9.ѷ F
      // 2d9: return
      // 2da: aload 1
      // 2db: dup
      // 2dc: ldc2_w 294483801685255468
      // 2df: lload 2
      // 2e0: pop2
      // 2e1: pop2
      // 2e2: getfield org/rusherhack/client/impl/Module_249EE9.ƀ I
      // 2e5: i2f
      // 2e6: ldc2_w 292842094313481275
      // 2e9: lload 2
      // 2ea: pop2
      // 2eb: pop2
      // 2ec: putfield org/rusherhack/client/impl/Module_249EE9.ѷ F
      // 2ef: return
      // 2f0: aload 1
      // 2f1: fconst_1
      // 2f2: aload 1
      // 2f3: dup
      // 2f4: ldc2_w 294483801685255468
      // 2f7: lload 2
      // 2f8: pop2
      // 2f9: pop2
      // 2fa: getfield org/rusherhack/client/impl/Module_249EE9.ƀ I
      // 2fd: bipush 3
      // 2fe: bipush 1
      // 2ff: ishr
      // 300: dup
      // 301: dup
      // 302: pop2
      // 303: iadd
      // 304: ldc2_w 294483801685255468
      // 307: lload 2
      // 308: pop2
      // 309: pop2
      // 30a: putfield org/rusherhack/client/impl/Module_249EE9.ƀ I
      // 30d: ldc2_w 292842094313481275
      // 310: lload 2
      // 311: pop2
      // 312: pop2
      // 313: putfield org/rusherhack/client/impl/Module_249EE9.ѷ F
      // 316: return
   }

   public Module_249EE9() {
      long var1 = a ^ 83209597458275L;
      int var10009 = 15920;
      long var10010 = 1580835936111103778L ^ var1;
      short var20 = 22917;
      long var10011 = 8426375811679316115L ^ var1;
      String var21 = C_50E836.ˤ("Queue up movements while standing still");
      var10011 = -1965622506272546173L;
      super("TickShift", var21, ModuleCategory.PLAYER);
      short var29 = 29033;
      long var10012 = 1615312248113709176L ^ var1;
      var10012 = -1965244484081459637L;
      var10012 = -1965316060928763249L;
      this.Ҕ = new EnumSetting<>("Mode", Enum_228EAE.NORMAL);
      short var22 = 20307;
      var10011 = 360403000317083200L ^ var1;
      var10011 = -1970533913995301521L;
      String var23 = C_50E836.ˤ("I\\~^n");
      int var32 = d<"k">(10302, 1180469749196837432L ^ var1);
      int var10013 = 1;
      var10012 = -1964257165096819009L;
      Integer var33 = var32;
      int var39 = 3 >> 1;
      int var10014 = 3 >> 1;
      long var42 = -1964257165096819009L;
      Integer var40 = var39;
      var10013 = d<"k">(22253, 6375719450359311594L ^ var1);
      boolean var10015 = true;
      long var44 = -1964257165096819009L;
      this.Ϛ = new NumberSetting<>(var23, var33, var40, var10013);
      var10009 = (short)6907;
      var10010 = 6919185346472815596L ^ var1;
      var10010 = -1965244484081459637L;
      int var26 = 3 ^ 3;
      boolean var41 = true;
      var10011 = -1964783352709460935L;
      this.Ȯ = new BooleanSetting("AutoDisable", Boolean.valueOf((boolean)var26));
      short var10008 = 17888;
      long var17 = 8676334435385734384L ^ var1;
      long var18 = -1970533913995301521L;
      String var15 = C_50E836.ˤ("<enc:657c93da>");
      var10009 = 3 & 5;
      int var35 = 3 & 5;
      var10010 = -1964783352709460935L;
      this.ө = new BooleanSetting(var15, Boolean.valueOf((boolean)var10009));
      long var10005 = -1963795636447951724L;
      this.ѷ = 1.0F;
      long var10003 = -1970917850837427644L;
      Ǔ = this;
      boolean var3 = true;
      Setting[] var10001 = new Setting[4];
      boolean var4 = true;
      int var5 = 3 & 4;
      boolean var7 = true;
      var10005 = -1971166256099003331L;
      var10001[var5] = this.Ҕ;
      int var6 = 3 >> 1;
      int var9 = 3 >> 1;
      var10005 = -1970993851482272377L;
      var10001[var6] = this.Ϛ;
      boolean var11 = true;
      var10005 = -1963628346691645984L;
      var10001[2] = this.Ȯ;
      boolean var13 = true;
      var10005 = -1963733174910364875L;
      var10001[3] = this.ө;
      e<"h">(this, var10001, -1963944853526110278L, var1);
   }

   private boolean հ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_249EE9.a J
      // 003: ldc2_w 27685578466293
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -8059168199786777923
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.Ō ()I
      // 011: istore 3
      // 012: aload 0
      // 013: astore 4
      // 015: ldc2_w -8056123361296394590
      // 018: lload 1
      // 019: pop2
      // 01a: pop2
      // 01b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01e: ldc2_w -8058489378028977204
      // 021: lload 1
      // 022: pop2
      // 023: pop2
      // 024: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 027: ldc2_w -8058141234087662165
      // 02a: lload 1
      // 02b: pop2
      // 02c: pop2
      // 02d: invokevirtual net/minecraft/class_1297.method_18798 ()Lnet/minecraft/class_243;
      // 030: dup
      // 031: astore 0
      // 032: ldc2_w -8057601421628248683
      // 035: lload 1
      // 036: pop2
      // 037: pop2
      // 038: getfield net/minecraft/class_243.field_1352 D
      // 03b: dconst_0
      // 03c: dcmpl
      // 03d: iload 3
      // 03e: ifne 112
      // 041: ifne 0fe
      // 044: goto 054
      // 047: ldc2_w -8057826418418469613
      // 04a: lload 1
      // 04b: pop2
      // 04c: pop2
      // 04d: checkcast net/minecraft/class_151
      // 050: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 053: athrow
      // 054: aload 0
      // 055: ldc2_w -8057111136313974588
      // 058: lload 1
      // 059: pop2
      // 05a: pop2
      // 05b: getfield net/minecraft/class_243.field_1351 D
      // 05e: ldc2_w -8058445125169006248
      // 061: lload 1
      // 062: pop2
      // 063: pop2
      // 064: invokestatic java/lang/Math.abs (D)D
      // 067: ldc2_w 0.1
      // 06a: dcmpl
      // 06b: iload 3
      // 06c: ifne 112
      // 06f: goto 07f
      // 072: ldc2_w -8057826418418469613
      // 075: lload 1
      // 076: pop2
      // 077: pop2
      // 078: checkcast net/minecraft/class_151
      // 07b: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07e: athrow
      // 07f: ifgt 0fe
      // 082: goto 092
      // 085: ldc2_w -8057826418418469613
      // 088: lload 1
      // 089: pop2
      // 08a: pop2
      // 08b: checkcast net/minecraft/class_151
      // 08e: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 091: athrow
      // 092: aload 0
      // 093: ldc2_w -8057491491719827950
      // 096: lload 1
      // 097: pop2
      // 098: pop2
      // 099: getfield net/minecraft/class_243.field_1350 D
      // 09c: dconst_0
      // 09d: dcmpl
      // 09e: iload 3
      // 09f: ifne 112
      // 0a2: goto 0b2
      // 0a5: ldc2_w -8057826418418469613
      // 0a8: lload 1
      // 0a9: pop2
      // 0aa: pop2
      // 0ab: checkcast net/minecraft/class_151
      // 0ae: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b1: athrow
      // 0b2: ifne 0fe
      // 0b5: goto 0c5
      // 0b8: ldc2_w -8057826418418469613
      // 0bb: lload 1
      // 0bc: pop2
      // 0bd: pop2
      // 0be: checkcast net/minecraft/class_151
      // 0c1: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c4: athrow
      // 0c5: ldc2_w -8056284621198718128
      // 0c8: lload 1
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 0ce: ldc2_w -8056557327593233639
      // 0d1: lload 1
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.hasHorizontalInput ()Z
      // 0d7: iload 3
      // 0d8: ifne 117
      // 0db: goto 0eb
      // 0de: ldc2_w -8057826418418469613
      // 0e1: lload 1
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: checkcast net/minecraft/class_151
      // 0e7: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ea: athrow
      // 0eb: ifeq 113
      // 0ee: goto 0fe
      // 0f1: ldc2_w -8057826418418469613
      // 0f4: lload 1
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: checkcast net/minecraft/class_151
      // 0fa: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fd: athrow
      // 0fe: bipush 1
      // 0ff: dup
      // 100: dup
      // 101: pop2
      // 102: goto 112
      // 105: ldc2_w -8057826418418469613
      // 108: lload 1
      // 109: pop2
      // 10a: pop2
      // 10b: checkcast net/minecraft/class_151
      // 10e: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 111: athrow
      // 112: ireturn
      // 113: bipush 0
      // 114: bipush 1
      // 115: dup
      // 116: pop2
      // 117: ireturn
   }

   @Subscribe
   private void К(EventPacket$Receive param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_249EE9.a J
      // 003: ldc2_w 81210387200895
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -8600470689682688741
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
      // 018: ldc2_w -8600876183773245112
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 021: instanceof net/minecraft/class_2708
      // 024: iload 4
      // 026: ifeq 0cd
      // 029: ifeq 0ae
      // 02c: goto 03c
      // 02f: ldc2_w -8600035381108363879
      // 032: lload 2
      // 033: pop2
      // 034: pop2
      // 035: checkcast net/minecraft/class_151
      // 038: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03b: athrow
      // 03c: aload 1
      // 03d: dup
      // 03e: bipush 5
      // 03f: bipush 3
      // 040: ishr
      // 041: bipush 1
      // 042: dup
      // 043: pop2
      // 044: ldc2_w -8600356775387010657
      // 047: lload 2
      // 048: pop2
      // 049: pop2
      // 04a: putfield org/rusherhack/client/impl/Module_249EE9.ƀ I
      // 04d: iload 4
      // 04f: ifeq 0a4
      // 052: goto 062
      // 055: ldc2_w -8600035381108363879
      // 058: lload 2
      // 059: pop2
      // 05a: pop2
      // 05b: checkcast net/minecraft/class_151
      // 05e: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 061: athrow
      // 062: ldc2_w -8600810832731381252
      // 065: lload 2
      // 066: pop2
      // 067: pop2
      // 068: getfield org/rusherhack/client/impl/Module_249EE9.Ȯ Lorg/rusherhack/core/setting/BooleanSetting;
      // 06b: ldc2_w -8601729513859386970
      // 06e: lload 2
      // 06f: pop2
      // 070: pop2
      // 071: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 074: checkcast java/lang/Boolean
      // 077: ldc2_w -8601085800749041134
      // 07a: lload 2
      // 07b: pop2
      // 07c: pop2
      // 07d: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 080: ifeq 0ad
      // 083: goto 093
      // 086: ldc2_w -8600035381108363879
      // 089: lload 2
      // 08a: pop2
      // 08b: pop2
      // 08c: checkcast net/minecraft/class_151
      // 08f: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 092: athrow
      // 093: aload 1
      // 094: goto 0a4
      // 097: ldc2_w -8600035381108363879
      // 09a: lload 2
      // 09b: pop2
      // 09c: pop2
      // 09d: checkcast net/minecraft/class_151
      // 0a0: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a3: athrow
      // 0a4: ldc2_w -8595048418023696114
      // 0a7: lload 2
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.toggle ()V
      // 0ad: return
      // 0ae: aload 1
      // 0af: ldc2_w -8600914980534403287
      // 0b2: lload 2
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: getfield org/rusherhack/client/impl/Module_249EE9.ө Lorg/rusherhack/core/setting/BooleanSetting;
      // 0b8: ldc2_w -8601729513859386970
      // 0bb: lload 2
      // 0bc: pop2
      // 0bd: pop2
      // 0be: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0c1: checkcast java/lang/Boolean
      // 0c4: ldc2_w -8601085800749041134
      // 0c7: lload 2
      // 0c8: pop2
      // 0c9: pop2
      // 0ca: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0cd: iload 4
      // 0cf: ifeq 0f0
      // 0d2: ifne 0e6
      // 0d5: goto 0e5
      // 0d8: ldc2_w -8600035381108363879
      // 0db: lload 2
      // 0dc: pop2
      // 0dd: pop2
      // 0de: checkcast net/minecraft/class_151
      // 0e1: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e4: athrow
      // 0e5: return
      // 0e6: aload 1
      // 0e7: ldc2_w -8594850417306390403
      // 0ea: lload 2
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: invokevirtual org/rusherhack/client/impl/Module_249EE9.հ ()Z
      // 0f0: iload 4
      // 0f2: ifeq 16c
      // 0f5: ifeq 13a
      // 0f8: goto 108
      // 0fb: ldc2_w -8600035381108363879
      // 0fe: lload 2
      // 0ff: pop2
      // 100: pop2
      // 101: checkcast net/minecraft/class_151
      // 104: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 107: athrow
      // 108: aload 1
      // 109: ldc2_w -8600356775387010657
      // 10c: lload 2
      // 10d: pop2
      // 10e: pop2
      // 10f: getfield org/rusherhack/client/impl/Module_249EE9.ƀ I
      // 112: iload 4
      // 114: ifeq 16c
      // 117: goto 127
      // 11a: ldc2_w -8600035381108363879
      // 11d: lload 2
      // 11e: pop2
      // 11f: pop2
      // 120: checkcast net/minecraft/class_151
      // 123: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 126: athrow
      // 127: ifle 17f
      // 12a: goto 13a
      // 12d: ldc2_w -8600035381108363879
      // 130: lload 2
      // 131: pop2
      // 132: pop2
      // 133: checkcast net/minecraft/class_151
      // 136: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 139: athrow
      // 13a: aload 0
      // 13b: iload 4
      // 13d: ifeq 170
      // 140: goto 150
      // 143: ldc2_w -8600035381108363879
      // 146: lload 2
      // 147: pop2
      // 148: pop2
      // 149: checkcast net/minecraft/class_151
      // 14c: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14f: athrow
      // 150: ldc2_w -8600876183773245112
      // 153: lload 2
      // 154: pop2
      // 155: pop2
      // 156: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 159: instanceof net/minecraft/class_6373
      // 15c: goto 16c
      // 15f: ldc2_w -8600035381108363879
      // 162: lload 2
      // 163: pop2
      // 164: pop2
      // 165: checkcast net/minecraft/class_151
      // 168: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16b: athrow
      // 16c: ifeq 17f
      // 16f: aload 0
      // 170: bipush 5
      // 171: bipush 2
      // 172: ishr
      // 173: dup
      // 174: dup
      // 175: pop2
      // 176: ldc2_w -8600271094668314621
      // 179: lload 2
      // 17a: pop2
      // 17b: pop2
      // 17c: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 17f: return
   }

   @Subscribe
   private void í(EventPacket$Send param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_249EE9.a J
      // 03: ldc2_w 95141115461561
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -8330433829967253775
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.Ō ()I
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w -8330121924645667857
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/impl/Module_249EE9.ө Lorg/rusherhack/core/setting/BooleanSetting;
      // 21: ldc2_w -8329799146335701664
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2a: checkcast java/lang/Boolean
      // 2d: ldc2_w -8330303254645276972
      // 30: lload 2
      // 31: pop2
      // 32: pop2
      // 33: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 36: iload 4
      // 38: ifne 59
      // 3b: ifeq 4f
      // 3e: goto 4e
      // 41: ldc2_w -8331494137918740129
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: checkcast net/minecraft/class_151
      // 4a: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4d: athrow
      // 4e: return
      // 4f: aload 1
      // 50: ldc2_w -8322957437469346629
      // 53: lload 2
      // 54: pop2
      // 55: pop2
      // 56: invokevirtual org/rusherhack/client/impl/Module_249EE9.հ ()Z
      // 59: iload 4
      // 5b: ifne a3
      // 5e: ifne b6
      // 61: goto 71
      // 64: ldc2_w -8331494137918740129
      // 67: lload 2
      // 68: pop2
      // 69: pop2
      // 6a: checkcast net/minecraft/class_151
      // 6d: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 70: athrow
      // 71: aload 0
      // 72: iload 4
      // 74: ifne a7
      // 77: goto 87
      // 7a: ldc2_w -8331494137918740129
      // 7d: lload 2
      // 7e: pop2
      // 7f: pop2
      // 80: checkcast net/minecraft/class_151
      // 83: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 86: athrow
      // 87: ldc2_w -8330089252504201842
      // 8a: lload 2
      // 8b: pop2
      // 8c: pop2
      // 8d: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 90: instanceof net/minecraft/class_2828
      // 93: goto a3
      // 96: ldc2_w -8331494137918740129
      // 99: lload 2
      // 9a: pop2
      // 9b: pop2
      // 9c: checkcast net/minecraft/class_151
      // 9f: invokestatic org/rusherhack/client/impl/Module_249EE9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a2: athrow
      // a3: ifeq b6
      // a6: aload 0
      // a7: bipush 4
      // a8: bipush 5
      // a9: ixor
      // aa: dup
      // ab: dup
      // ac: pop2
      // ad: ldc2_w -8330625379163685691
      // b0: lload 2
      // b1: pop2
      // b2: pop2
      // b3: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // b6: return
   }

   @Override
   public void onEnable() {
      long var1 = a ^ 59689826103469L;
      int var10003 = 5 >> 3;
      boolean var10005 = true;
      long var10004 = -4361988570319642035L;
      this.ƀ = var10003;
      long var10002 = -4363619007437151398L;
      this.ѷ = 1.0F;
   }

   static {
      b();
      long var11 = a ^ 99016379695779L;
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
      String var17 = "Ò.÷\u008ap\u008aô^Ñ[\u0018ì]\u0007¿f½\t\u0013å\u0085¦DS\u00108\u0015T6\u009e&\n9¥ÄÊs\b¹jd\u0010ï\u008aèï\u0014\u000féÌ´\u008d¨)\u001f1KR\u0010éèëpÆ·Oé2gÕçLqÎJ";
      int var19 = "Ò.÷\u008ap\u008aô^Ñ[\u0018ì]\u0007¿f½\t\u0013å\u0085¦DS\u00108\u0015T6\u009e&\n9¥ÄÊs\b¹jd\u0010ï\u008aèï\u0014\u000féÌ´\u008d¨)\u001f1KR\u0010éèëpÆ·Oé2gÕçLqÎJ"
         .length();
      char var16 = 24;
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
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "\u0082óïeV\u0013vdE\u0097|øN 0û";
                     int var5 = "\u0082óïeV\u0013vdE\u0097|øN 0û".length();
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

                  var17 = "Üí\u001aÖî[ùaÏÝj)û!×\u0016å\u0090DT\u009cô«|Ø\u0014\u008dû \u008dþEÿ#'<Óí0Ö¿Re\u0085,Ù\u0011%\u000f\u0097_ÁEw\u001bÐ\u0091Äj\u0090\u008f«ý\u001c \u009e2QÀß]Öu¨òLç¯L\u001f\\\u001f7(³\u0088\u001a ³Õ.Ñ,\u009c·\u001a6";
                  var19 = "Üí\u001aÖî[ùaÏÝj)û!×\u0016å\u0090DT\u009cô«|Ø\u0014\u008dû \u008dþEÿ#'<Óí0Ö¿Re\u0085,Ù\u0011%\u000f\u0097_ÁEw\u001bÐ\u0091Äj\u0090\u008f«ý\u001c \u009e2QÀß]Öu¨òLç¯L\u001f\\\u001f7(³\u0088\u001a ³Õ.Ñ,\u009c·\u001a6"
                     .length();
                  var16 = '@';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 21927;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_249EE9", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_249EE9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 7858;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_249EE9", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_249EE9" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 26;
               case 1 -> 32;
               case 2 -> 12;
               case 3 -> 60;
               case 4 -> 2;
               case 5 -> 41;
               case 6 -> 22;
               case 7 -> 58;
               case 8 -> 53;
               case 9 -> 55;
               case 10 -> 57;
               case 11 -> 24;
               case 12 -> 50;
               case 13 -> 15;
               case 14 -> 9;
               case 15 -> 33;
               case 16 -> 3;
               case 17 -> 28;
               case 18 -> 25;
               case 19 -> 29;
               case 20 -> 11;
               case 21 -> 30;
               case 22 -> 17;
               case 23 -> 39;
               case 24 -> 23;
               case 25 -> 18;
               case 26 -> 61;
               case 27 -> 42;
               case 28 -> 1;
               case 29 -> 13;
               case 30 -> 6;
               case 31 -> 44;
               case 32 -> 56;
               case 33 -> 8;
               case 34 -> 37;
               case 35 -> 54;
               case 36 -> 14;
               case 37 -> 27;
               case 38 -> 16;
               case 39 -> 10;
               case 40 -> 51;
               case 41 -> 49;
               case 42 -> 7;
               case 43 -> 40;
               case 44 -> 48;
               case 45 -> 63;
               case 46 -> 38;
               case 47 -> 19;
               case 48 -> 0;
               case 49 -> 20;
               case 50 -> 5;
               case 51 -> 47;
               case 52 -> 4;
               case 53 -> 62;
               case 54 -> 31;
               case 55 -> 21;
               case 56 -> 35;
               case 57 -> 43;
               case 58 -> 34;
               case 59 -> 59;
               case 60 -> 52;
               case 61 -> 46;
               case 62 -> 36;
               default -> 45;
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
      j[0] = "A\u001a\u000f\b9;A\u001a\u0018T54[Q\u0018J5!\\ L\u0012b";
      j[1] = "a\u0017>\u0006W\u001fa\u0017)Z[\u0010{\\)D[\u0005|-x\u001c\t";
      j[2] = double.class;
      k[2] = "java/lang/Double";
      j[3] = "\t\u0005.}|L\t\u00059!pC\u0013N9?pV\u0014?ib!";
      j[4] = "\u001ciibmK\u0017fx-\u000eF\u0002`";
      j[5] = "\u001f\u000e<l.]\u0003\u0014>04I\u0013\u0017u!0A\u0015\u0012/l5E\u0000\u0010uɚ";
      j[6] = int.class;
      k[6] = "java/lang/Integer";
      j[7] = "2\t1\\d\u0012.\u00133\u0000~\u0006>\u0010x\u0011z\u000e8\u0015\"\\\u007f\n-\u0017xӇ";
      j[8] = "\u0001\u0001w\u000b\n-\u0001\u0001`W\u0006\"\u001bJ`I\u00067\u001c;2\u0010V";
      j[9] = "=\br\n6X!\u0012pV,L1\u0011;G(D7\u0014a\n%];T`P-A!TEH%T7\b@P-A!";
      j[10] = "\f;\u001em2_\u0010!\u001c1(K\u0000\"W ,C\u0006'\rm!Z\ng\f7)F\u0010g\u0016!*O\u0000=\nm\u0010F\u00020\u001c1\tD\u0013<\r";
      j[11] = "Im\u00042c<Uw\u0006ny(EtM\u007f} Cq\u00172p9O1$p~+Gs\u0010";
      j[12] = boolean.class;
      k[12] = "java/lang/Boolean";
      j[13] = "\u00079n7\u0002F\f6\u007fxeD\u0019=\u007f3^";
      j[14] = "J[*S{9AT;\u001c\u0017:OV9S;";
      j[15] = "ii\u0012\u0006\t6us\u0010Z\u0013\"ep[K\u00141c5\u0006M\u000f7ou\u0012\u00069,iw\u0010I\u0015\u0010co\u0001A\u0015$";
      j[16] = float.class;
      k[16] = "java/lang/Float";
      j[17] = "d>j\u0010o\u0006x$hLu\u0012h'#]r\u0001nbxJt\u001fxb@_i\u001b^8dRn";
      j[18] = ">\u0012\u0004\u001c_\\5\u001d\u0015S\"D&\u001a\u001c\u001a";
      j[19] = "xb\u0011J\r dx\u0013\u0016\u00174t{X\u0007\u0010'r>\u0005\u0001\u000b!~~\u0011J:;b}%\u0001\u000b!~~\u0011";
      j[20] = "E6U,+AY,Wp1UI/\u001ca6FOjAg-@C*U,\u0017AG&Wp\nQ^0[l>";
      j[21] = "#\u000fTe(w?\u0015V92c/\u0016\u001d(6k)\u0013Ge;r%SU.;v9\u000fVe7m(\b_.tO#\u0019F'?";
      j[22] = "SU9i \u0017zl%s\"K`x5piZgk354\\|m?u \u0017[|\"o.Wo\"";
      j[23] = void.class;
      k[23] = "java/lang/Void";
      j[24] = "\u0015k\u00061\u0013L\tq\u0004m\tX\u0019rO|\rP\u001fw\u00151\bT\nuOÃ";
      j[25] = "3F\u001b;\u000fV/\\\u0019g\u0015B?_Rv\u0011J9Z\b;ι";
      j[26] = "}I)\u000ek}aS+RqiqP`CuawU:\u000exx{\u0015(Ex|gI+\u000etgvN\"E7E}_;L|KsO+Gvzk";
      j[27] = "\\Q(B+j@K*\u001e1~PHa\u000f6mV\r<\t-kZM(B\nzGW&\u0002>";
      j[28] = "\u0011\u001cVmh\u000f\u001a\u0013G\"\t\u0001\u0011\u0018Cx";
      j[29] = "\u0019e\u0001 WT\u0005\u007f\u0003|M@\u0015|HmIH\u0013y\u0012 DQ\u001f9\u0000kDU\u0003e\u0003 HN\u0012b\nk\u000bu\u0019p\u0001b@@\u0014{\u0003CJE\u0003{\u0003";
      j[30] = "\u0015\u0019\u001c\r_U\t\u0003\u001eQEA\u0019\u0000U@AI\u001f\u0005\u000f\rLP\u0013E\u001eUHN\u000e\u0018UMHT\r\u0004\tH\u0003e\f\u000e\u0015W}A\u0019\u0000\u001eW";
      j[31] = "JmfqsNJmq-\u007fAP&q3\u007fTWW j'\u0011";
      j[32] = "==G\u0003`\u001c!'E_z\b1$\u000eN}\u001b7aE[w\u0007&aTTb\f|\nVH|\u001d\u0011.NNw\u0005>.BAw";
      j[33] = " )r7uX<3pkoL,0;zkD*5a7f]&upobC;(;zkD*5a7B[*5aMn@*)FibH+";
      j[34] = "gn.|\u0002\u001frjv\u001a\u0005\u0010ugqv7D98'*`D7|x\"\u0011Fb;y\u001a";
      j[35] = "mkZY\u000f\u001e;5\u0014^m\u001d50U\u000e*\r\\hH\u0003\u0000\r$lVZ\ncmkZY\u000f\u001e;5\u0014^m";
      j[36] = "3A;Llfe\bf\u000bS 1\\z]\u00140X\u0004gP>0 \u0000y\t4^3A;Llfe\bf\u000bS";
      j[37] = "( r\u0006P\u0005o*y\u0015)\u000fs#'\b~X-t\u007fdG\b*(!\u0006R\fr";
      j[38] = "GXGxy.\u0006\u001aLu\u0017)\u0017Q6pm-@OXxx'L*\u000f3z}\u0018D\u0007&pq}";
      j[39] = "\u0011r\u000e$\u0000n\t%\u001cxfl\u001eg (\u0002~\u001e\u001b\u001c;\u0006nOu\u0012|\u001dds";
      j[40] = "\u0015\r<V\u007f3O\b:SFҶ(\b?I(;F\u000e:[x";
      j[41] = "lmo]\u001fc6hiX&ѸQkg\\B6kll^\u001b";
      j[42] = "Q\u0018kDy'\u000b\u001dmA@ɥl\u001dh[./\u0002\u001bmI~";
      j[43] = "5|D$c83mDy\u001c%<nbvw)<n:z&+,x\u0005\u007fz:h\u0012";
      j[44] = "a\u0005\u0013V+x*\u001d\u0011\u000eKŐZF\r\u000e&z\"B\u0013W,\u0014";
      j[45] = "\u001aC@n\u0002wL\u001d\u000ei`kM\u0000l=\u0004wF|\u000e4\u0000gE\u0004\n*Ym+";
      j[46] = "}qlsd@nu3)]Is*8z4EJ$8j0#$,'g;Br\",q]";
      j[47] = "#'\rb>\n6|W?A\u0010 v\n#=\u00077B\u0006$=\u000b+v\u0010X/\u0007r'\u0013=\"\u0007r{k7(P-cQ1<U&\u0019";
      j[48] = "(\bI\\!hr\rOY\u0018Ƅ\u0015XHCubm\\V\u001a\u007f";
      j[49] = "h\u0010\bbz)jEOcB60C\u0017`\u0015aj\u0013J\f{\"<\u0013\u0016bs76\u001f";
      j[50] = "${rbBB7k,9z~\fP\b\u001a>8${rbBB7k,9";
      j[51] = "\u000f\u001bh\u0000\u0000\fRH$\u0003>\f\u0007V\u001e\nX\u001c\u0007N1\u000eRwZK.\u0013X\u0016\fE%\u0005>\u0018\u0003\u00105\u0019\u0004\u001e\u0017\u0015>c";
      j[52] = "K^~.p\fI\u000b9/H\u0013\u0013\ra,\u001fDI]=@q\u0007\u001f]`.y\u0012\u0015Q";
      j[53] = "t\u0012$o&w5P/bH|/\u0006Ub(y#\u000e-f6 )`i>(t \u0018m q~N\\5>%w6X+g/\u0019";
      j[54] = "\bLBz\u001cOCT@\"|ϩ3\u000f\\\"\u0011MK\u000bB{\u001b#";
      j[55] = "x=\u001e9\u0002*$}DdaC]Jt\u0017;\u001bx=\u001e9\u0002*$}Dd";
      j[56] = "^2VY-\\M\"\b\u0002\u0015zp\u0006$2\u0015I@|XPoZP\"\u0003";
      j[57] = "\u0011\u0011O\u000em[\b\u001bUZ\u0012Y\u001a\u0001r\u001f\u007fX\r\u001cY\fNC\u0012\u0010Oa\"C\f\rS\u0000tM\u0007\u001b5\u000e{\u0018\u0017\u0007\u000f\bo\u001d\u001c}";
      j[58] = "3\u0017\u001c\u0002xz1B[\u0003@ekD\u0003\u0000\u001721\u0014]lyqg\u0014\u0002\u0002qdm\u0018";
      j[59] = "Xy\u0005\u0014\u001c\u0003K}ZN%\u001eX!H\u001db\u000e1uT\u000bU\u0006P#Z\u0000C`Xy\u0005\u0014\u001c\u0003K}ZN%";
      j[60] = "\u001b\u0019\n\u0000*\u0011\u000e\u001dRf-\u001e\t\u0010U\n\u001fNJO\tf'\u001aO\u0010H\\!\u000eJ\u001b2";
      j[61] = "CpD{\u0013\u001eHx\u00161lI)k\u0002=\u0010Z\u0011=K`WeByG}S]\u00140\u001a:l";
      j[62] = "XzwPE\u001c\u0002\u007fqU|ӂe&wT\f\u001e\u0004py_\u001a";
      j[63] = "\u0019\u0006Rp\u0004wC\u0003Tu=z$WN~EwV\u0000U2D\u0013\u0019\u0017BwYaN\f\u000ev=";
      j[64] = "H \u001a\u001e[nQ*\u0000J$lC0;\tIzBL\n\u0018Zs\u001fv\r\u0013X*.#\tKDm\u0014%\u001dNO\u0017";
      j[65] = "c?\u0010;2\u00069:\u0016>\u000bӾ^?\n$4\u0013>\"\u0003\"g";
      j[66] = "3skO|-ivmJEƒ\u000e\"fQ:pjxcW?";
      j[67] = "x!\u001bS|A\"$\u001dVEϷE E\u0014&\u00158-\b\u0017$";
      j[68] = "O\u001c$F\u0010\u001bG\u001cy\u001cr\nKNvI\u001fvCH#M\bLE\\&Fr";
      j[69] = "]T$`!#\u0012I-m\u00102\u000eJ\\vh \u001f6\"y.'\u0006[pa)%c";
      j[70] = ")1\u0015\n\u000fMs4\u0013\u000f6Ց\u0014m\u0015\u000eFOu;\u001b\u0005P)";
      j[71] = "! \u00119\u00068 ~E6b3z\u001e\u0015(S4hzR\"X'";
      j[72] = "\u0007w\u0018P\u0003E\f}K\u0014b˕gy\u0003\u0016\u001e\u0006_/JKY9\fkFV]\u0001Z\"\u001b\u0011b";
      j[73] = "T}}URv\u0006ezW7{\u0002o\u0003HMz\u0019s%S^\u007f*r;RK\u001b[u8_Qz\r{3I7";
      j[74] = "\u000b.C\fH\u0001\u0018>\u001dWp\u001c\u001e3\u001d[\u0019\u001fdc\u001c]\u001d\u0015\u001cg\u0002\u0004\u0017{";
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
               var12 = D(2007172077616536L, 0L);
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
               var23 = D(2007172077616536L, 0L);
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
               var23 = D(2007172077616536L, 0L);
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
         if (var8 != 192 && var8 != 'r' && var8 != 203 && var8 != 214) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'h') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'L') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 192) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'r') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 203) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_249EE9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
