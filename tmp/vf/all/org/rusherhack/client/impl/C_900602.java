package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import net.minecraft.class_1703;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.core.event.listener.EventListener;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public abstract class C_900602 implements EventListener {
   public final Timer І;
   private final ListSetting<class_1792> Й;
   private final NumberSetting<Integer> ř;
   private final EnumSetting<Enum_68C769> խ;
   private final ListSetting<class_1792> Ö;
   private final Enum_B10162 Ϧ;
   private static final long b = C_D10D50.a(-7269238372624523398L, 8352237031862628817L, MethodHandles.lookup().lookupClass()).a(157322333985705L);
   private static final Object[] d = new Object[66];
   private static final String[] e = new String[66];

   private boolean ը() {
      long var1 = b ^ 69707698231104L;
      long var10001 = 3077997857573234676L;
      var10001 = 3076327054801275895L;
      long var10002 = 3074113300571869796L;
      var10002 = 3076996031414538213L;
      return this.Ǹ.ͷ.equals(this.Ϧ);
   }

   @Subscribe
   private void ʰ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_900602.b J
      // 003: ldc2_w 79967670094712
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: aload 1
      // 00a: astore 0
      // 00b: astore 1
      // 00c: ldc2_w -5292800535918295737
      // 00f: lload 2
      // 010: pop2
      // 011: pop2
      // 012: invokestatic org/rusherhack/client/impl/C_95FCAA.Ӆ ()I
      // 015: ldc2_w -5294323706834117242
      // 018: lload 2
      // 019: pop2
      // 01a: pop2
      // 01b: invokestatic org/rusherhack/client/api/utils/ContainerUtils.getContainerMenu ()Lnet/minecraft/class_1703;
      // 01e: astore 0
      // 01f: istore 4
      // 021: aload 1
      // 022: ldc2_w -5291930349162038324
      // 025: lload 2
      // 026: pop2
      // 027: pop2
      // 028: getfield org/rusherhack/client/impl/C_900602.Ǹ Lorg/rusherhack/client/impl/Module_8EDE0D;
      // 02b: iload 4
      // 02d: ifeq 08f
      // 030: ldc2_w -5292268459001933566
      // 033: lload 2
      // 034: pop2
      // 035: pop2
      // 036: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 039: ldc2_w -5293282237732649891
      // 03c: lload 2
      // 03d: pop2
      // 03e: pop2
      // 03f: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 042: ldc2_w -5292510333885461307
      // 045: lload 2
      // 046: pop2
      // 047: pop2
      // 048: checkcast net/minecraft/class_437
      // 04b: invokevirtual org/rusherhack/client/impl/Module_8EDE0D.ψ (Lnet/minecraft/class_437;)Z
      // 04e: ifeq 075
      // 051: goto 061
      // 054: ldc2_w -5293737066147787603
      // 057: lload 2
      // 058: pop2
      // 059: pop2
      // 05a: checkcast net/minecraft/class_151
      // 05d: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 060: athrow
      // 061: aload 0
      // 062: ifnonnull 0a2
      // 065: goto 075
      // 068: ldc2_w -5293737066147787603
      // 06b: lload 2
      // 06c: pop2
      // 06d: pop2
      // 06e: checkcast net/minecraft/class_151
      // 071: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 074: athrow
      // 075: aload 1
      // 076: ldc2_w -5291930349162038324
      // 079: lload 2
      // 07a: pop2
      // 07b: pop2
      // 07c: getfield org/rusherhack/client/impl/C_900602.Ǹ Lorg/rusherhack/client/impl/Module_8EDE0D;
      // 07f: goto 08f
      // 082: ldc2_w -5293737066147787603
      // 085: lload 2
      // 086: pop2
      // 087: pop2
      // 088: checkcast net/minecraft/class_151
      // 08b: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08e: athrow
      // 08f: ldc2_w -5291968334412475850
      // 092: lload 2
      // 093: pop2
      // 094: pop2
      // 095: getstatic org/rusherhack/client/impl/Enum_B10162.OFF Lorg/rusherhack/client/impl/Enum_B10162;
      // 098: ldc2_w -5293637263281088561
      // 09b: lload 2
      // 09c: pop2
      // 09d: pop2
      // 09e: putfield org/rusherhack/client/impl/Module_8EDE0D.ͷ Lorg/rusherhack/client/impl/Enum_B10162;
      // 0a1: return
      // 0a2: aload 1
      // 0a3: dup
      // 0a4: aload 0
      // 0a5: ldc2_w -5292079639572159571
      // 0a8: lload 2
      // 0a9: pop2
      // 0aa: pop2
      // 0ab: checkcast net/minecraft/class_1703
      // 0ae: invokevirtual org/rusherhack/client/impl/C_900602.ӊ (Lnet/minecraft/class_1703;)V
      // 0b1: iload 4
      // 0b3: ifeq 10b
      // 0b6: ldc2_w -5294351195331126816
      // 0b9: lload 2
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: getfield org/rusherhack/client/impl/C_900602.І Lorg/rusherhack/core/utils/Timer;
      // 0bf: aload 1
      // 0c0: ldc2_w -5293373668596672089
      // 0c3: lload 2
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: getfield org/rusherhack/client/impl/C_900602.ř Lorg/rusherhack/core/setting/NumberSetting;
      // 0c9: ldc2_w -5293545476222906227
      // 0cc: lload 2
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0d2: checkcast java/lang/Integer
      // 0d5: ldc2_w -5293076448307303862
      // 0d8: lload 2
      // 0d9: pop2
      // 0da: pop2
      // 0db: invokevirtual java/lang/Integer.intValue ()I
      // 0de: ldc2_w -5292417743521021571
      // 0e1: lload 2
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: invokevirtual org/rusherhack/core/utils/Timer.ticksPassed (I)Z
      // 0e7: ifeq 126
      // 0ea: goto 0fa
      // 0ed: ldc2_w -5293737066147787603
      // 0f0: lload 2
      // 0f1: pop2
      // 0f2: pop2
      // 0f3: checkcast net/minecraft/class_151
      // 0f6: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f9: athrow
      // 0fa: aload 1
      // 0fb: goto 10b
      // 0fe: ldc2_w -5293737066147787603
      // 101: lload 2
      // 102: pop2
      // 103: pop2
      // 104: checkcast net/minecraft/class_151
      // 107: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10a: athrow
      // 10b: ldc2_w -5291930349162038324
      // 10e: lload 2
      // 10f: pop2
      // 110: pop2
      // 111: getfield org/rusherhack/client/impl/C_900602.Ǹ Lorg/rusherhack/client/impl/Module_8EDE0D;
      // 114: ldc2_w -5291968334412475850
      // 117: lload 2
      // 118: pop2
      // 119: pop2
      // 11a: getstatic org/rusherhack/client/impl/Enum_B10162.OFF Lorg/rusherhack/client/impl/Enum_B10162;
      // 11d: ldc2_w -5293637263281088561
      // 120: lload 2
      // 121: pop2
      // 122: pop2
      // 123: putfield org/rusherhack/client/impl/Module_8EDE0D.ͷ Lorg/rusherhack/client/impl/Enum_B10162;
      // 126: return
   }

   @Override
   public boolean isListening() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_900602.b J
      // 03: ldc2_w 106226835505385
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4820739036521133257
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 11: istore 3
      // 12: aload 0
      // 13: ldc2_w -4819307604099698595
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/impl/C_900602.Ǹ Lorg/rusherhack/client/impl/Module_8EDE0D;
      // 1c: ldc2_w -4820997527675816836
      // 1f: lload 1
      // 20: pop2
      // 21: pop2
      // 22: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isListening ()Z
      // 25: iload 3
      // 26: ifne df
      // 29: ifeq db
      // 2c: goto 3c
      // 2f: ldc2_w -4820551404426148036
      // 32: lload 1
      // 33: pop2
      // 34: pop2
      // 35: checkcast net/minecraft/class_151
      // 38: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b: athrow
      // 3c: aload 0
      // 3d: ldc2_w -4819307604099698595
      // 40: lload 1
      // 41: pop2
      // 42: pop2
      // 43: getfield org/rusherhack/client/impl/C_900602.Ǹ Lorg/rusherhack/client/impl/Module_8EDE0D;
      // 46: ldc2_w -4820777221819124046
      // 49: lload 1
      // 4a: pop2
      // 4b: pop2
      // 4c: getfield org/rusherhack/client/impl/Module_8EDE0D.Æ Lorg/rusherhack/core/setting/EnumSetting;
      // 4f: ldc2_w -4820922764455994596
      // 52: lload 1
      // 53: pop2
      // 54: pop2
      // 55: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 58: checkcast org/rusherhack/client/impl/Enum_B10162
      // 5b: aload 0
      // 5c: ldc2_w -4827807979707349555
      // 5f: lload 1
      // 60: pop2
      // 61: pop2
      // 62: getfield org/rusherhack/client/impl/C_900602.Ϧ Lorg/rusherhack/client/impl/Enum_B10162;
      // 65: ldc2_w -4820276103264561076
      // 68: lload 1
      // 69: pop2
      // 6a: pop2
      // 6b: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 6e: iload 3
      // 6f: ifne da
      // 72: goto 82
      // 75: ldc2_w -4820551404426148036
      // 78: lload 1
      // 79: pop2
      // 7a: pop2
      // 7b: checkcast net/minecraft/class_151
      // 7e: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 81: athrow
      // 82: ifne c6
      // 85: goto 95
      // 88: ldc2_w -4820551404426148036
      // 8b: lload 1
      // 8c: pop2
      // 8d: pop2
      // 8e: checkcast net/minecraft/class_151
      // 91: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 94: athrow
      // 95: aload 0
      // 96: ldc2_w -4820078622192880732
      // 99: lload 1
      // 9a: pop2
      // 9b: pop2
      // 9c: invokevirtual org/rusherhack/client/impl/C_900602.ը ()Z
      // 9f: iload 3
      // a0: ifne df
      // a3: goto b3
      // a6: ldc2_w -4820551404426148036
      // a9: lload 1
      // aa: pop2
      // ab: pop2
      // ac: checkcast net/minecraft/class_151
      // af: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b2: athrow
      // b3: ifeq db
      // b6: goto c6
      // b9: ldc2_w -4820551404426148036
      // bc: lload 1
      // bd: pop2
      // be: pop2
      // bf: checkcast net/minecraft/class_151
      // c2: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c5: athrow
      // c6: bipush 1
      // c7: dup
      // c8: dup
      // c9: pop2
      // ca: goto da
      // cd: ldc2_w -4820551404426148036
      // d0: lload 1
      // d1: pop2
      // d2: pop2
      // d3: checkcast net/minecraft/class_151
      // d6: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // d9: athrow
      // da: ireturn
      // db: bipush 0
      // dc: bipush 1
      // dd: dup
      // de: pop2
      // df: ireturn
   }

   public abstract void ӊ(class_1703 var1);

   public C_900602(
      Enum_B10162 var1,
      EnumSetting<Enum_68C769> var2,
      ListSetting<class_1792> var3,
      ListSetting<class_1792> var4,
      NumberSetting<Integer> var5,
      NumberSetting var6
   ) {
      this.Ǹ = var1;
      this.І = new Timer();
      this.Ϧ = var2;
      this.խ = var3;
      this.Ö = var4;
      this.Й = var5;
      this.ř = var6;
   }

   public boolean Ж(class_1799 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_900602.b J
      // 003: ldc2_w 135841113494901
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6303543643871928661
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w -6304550770680765636
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual net/minecraft/class_1799.method_7960 ()Z
      // 021: iload 4
      // 023: ifne 057
      // 026: ifeq 04d
      // 029: goto 039
      // 02c: ldc2_w -6303371387777035616
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: bipush 3
      // 03a: bipush 4
      // 03b: iand
      // 03c: bipush 1
      // 03d: dup
      // 03e: pop2
      // 03f: ireturn
      // 040: ldc2_w -6303371387777035616
      // 043: lload 2
      // 044: pop2
      // 045: pop2
      // 046: checkcast net/minecraft/class_151
      // 049: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04c: athrow
      // 04d: aload 1
      // 04e: ldc2_w -6302859074633062856
      // 051: lload 2
      // 052: pop2
      // 053: pop2
      // 054: invokevirtual org/rusherhack/client/impl/C_900602.ը ()Z
      // 057: iload 4
      // 059: ifne 266
      // 05c: ifeq 23e
      // 05f: goto 06f
      // 062: ldc2_w -6303371387777035616
      // 065: lload 2
      // 066: pop2
      // 067: pop2
      // 068: checkcast net/minecraft/class_151
      // 06b: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06e: athrow
      // 06f: aload 1
      // 070: ldc2_w -6304342028380052031
      // 073: lload 2
      // 074: pop2
      // 075: pop2
      // 076: getfield org/rusherhack/client/impl/C_900602.Ǹ Lorg/rusherhack/client/impl/Module_8EDE0D;
      // 079: ldc2_w -6303669335691843562
      // 07c: lload 2
      // 07d: pop2
      // 07e: pop2
      // 07f: getfield org/rusherhack/client/impl/Module_8EDE0D.Ѡ Lorg/rusherhack/core/setting/BooleanSetting;
      // 082: ldc2_w -6303703165370200448
      // 085: lload 2
      // 086: pop2
      // 087: pop2
      // 088: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 08b: checkcast java/lang/Boolean
      // 08e: ldc2_w -6303238650066001241
      // 091: lload 2
      // 092: pop2
      // 093: pop2
      // 094: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 097: iload 4
      // 099: ifne 212
      // 09c: goto 0ac
      // 09f: ldc2_w -6303371387777035616
      // 0a2: lload 2
      // 0a3: pop2
      // 0a4: pop2
      // 0a5: checkcast net/minecraft/class_151
      // 0a8: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ab: athrow
      // 0ac: ifeq 1ea
      // 0af: goto 0bf
      // 0b2: ldc2_w -6303371387777035616
      // 0b5: lload 2
      // 0b6: pop2
      // 0b7: pop2
      // 0b8: checkcast net/minecraft/class_151
      // 0bb: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0be: athrow
      // 0bf: aload 1
      // 0c0: ldc2_w -6304342028380052031
      // 0c3: lload 2
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: getfield org/rusherhack/client/impl/C_900602.Ǹ Lorg/rusherhack/client/impl/Module_8EDE0D;
      // 0c9: ldc2_w -6304683539995767052
      // 0cc: lload 2
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: getfield org/rusherhack/client/impl/Module_8EDE0D.Ύ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0d2: ldc2_w -6303703165370200448
      // 0d5: lload 2
      // 0d6: pop2
      // 0d7: pop2
      // 0d8: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0db: checkcast java/lang/Boolean
      // 0de: ldc2_w -6303238650066001241
      // 0e1: lload 2
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0e7: iload 4
      // 0e9: ifne 212
      // 0ec: goto 0fc
      // 0ef: ldc2_w -6303371387777035616
      // 0f2: lload 2
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: checkcast net/minecraft/class_151
      // 0f8: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fb: athrow
      // 0fc: ifeq 1ea
      // 0ff: goto 10f
      // 102: ldc2_w -6303371387777035616
      // 105: lload 2
      // 106: pop2
      // 107: pop2
      // 108: checkcast net/minecraft/class_151
      // 10b: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10e: athrow
      // 10f: aload 1
      // 110: ldc2_w -6304342028380052031
      // 113: lload 2
      // 114: pop2
      // 115: pop2
      // 116: getfield org/rusherhack/client/impl/C_900602.Ǹ Lorg/rusherhack/client/impl/Module_8EDE0D;
      // 119: ldc2_w -6303451842592413824
      // 11c: lload 2
      // 11d: pop2
      // 11e: pop2
      // 11f: getfield org/rusherhack/client/impl/Module_8EDE0D.ƞ Lnet/minecraft/class_342;
      // 122: iload 4
      // 124: ifne 206
      // 127: goto 137
      // 12a: ldc2_w -6303371387777035616
      // 12d: lload 2
      // 12e: pop2
      // 12f: pop2
      // 130: checkcast net/minecraft/class_151
      // 133: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 136: athrow
      // 137: ifnull 1ea
      // 13a: goto 14a
      // 13d: ldc2_w -6303371387777035616
      // 140: lload 2
      // 141: pop2
      // 142: pop2
      // 143: checkcast net/minecraft/class_151
      // 146: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 149: athrow
      // 14a: aload 1
      // 14b: ldc2_w -6304342028380052031
      // 14e: lload 2
      // 14f: pop2
      // 150: pop2
      // 151: getfield org/rusherhack/client/impl/C_900602.Ǹ Lorg/rusherhack/client/impl/Module_8EDE0D;
      // 154: ldc2_w -6303451842592413824
      // 157: lload 2
      // 158: pop2
      // 159: pop2
      // 15a: getfield org/rusherhack/client/impl/Module_8EDE0D.ƞ Lnet/minecraft/class_342;
      // 15d: ldc2_w -6304319698928095830
      // 160: lload 2
      // 161: pop2
      // 162: pop2
      // 163: invokevirtual net/minecraft/class_342.method_1882 ()Ljava/lang/String;
      // 166: ldc2_w -6304073567275033020
      // 169: lload 2
      // 16a: pop2
      // 16b: pop2
      // 16c: invokevirtual java/lang/String.isBlank ()Z
      // 16f: iload 4
      // 171: ifne 212
      // 174: goto 184
      // 177: ldc2_w -6303371387777035616
      // 17a: lload 2
      // 17b: pop2
      // 17c: pop2
      // 17d: checkcast net/minecraft/class_151
      // 180: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 183: athrow
      // 184: ifne 1ea
      // 187: goto 197
      // 18a: ldc2_w -6303371387777035616
      // 18d: lload 2
      // 18e: pop2
      // 18f: pop2
      // 190: checkcast net/minecraft/class_151
      // 193: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 196: athrow
      // 197: aload 1
      // 198: ldc2_w -6304342028380052031
      // 19b: lload 2
      // 19c: pop2
      // 19d: pop2
      // 19e: getfield org/rusherhack/client/impl/C_900602.Ǹ Lorg/rusherhack/client/impl/Module_8EDE0D;
      // 1a1: aload 0
      // 1a2: ldc2_w -6304038211005283116
      // 1a5: lload 2
      // 1a6: pop2
      // 1a7: pop2
      // 1a8: checkcast net/minecraft/class_1799
      // 1ab: invokevirtual org/rusherhack/client/impl/Module_8EDE0D.Ҳ (Lnet/minecraft/class_1799;)Z
      // 1ae: iload 4
      // 1b0: ifne 212
      // 1b3: goto 1c3
      // 1b6: ldc2_w -6303371387777035616
      // 1b9: lload 2
      // 1ba: pop2
      // 1bb: pop2
      // 1bc: checkcast net/minecraft/class_151
      // 1bf: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c2: athrow
      // 1c3: ifne 1ea
      // 1c6: goto 1d6
      // 1c9: ldc2_w -6303371387777035616
      // 1cc: lload 2
      // 1cd: pop2
      // 1ce: pop2
      // 1cf: checkcast net/minecraft/class_151
      // 1d2: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1d5: athrow
      // 1d6: bipush 3
      // 1d7: bipush 3
      // 1d8: ixor
      // 1d9: bipush 1
      // 1da: dup
      // 1db: pop2
      // 1dc: ireturn
      // 1dd: ldc2_w -6303371387777035616
      // 1e0: lload 2
      // 1e1: pop2
      // 1e2: pop2
      // 1e3: checkcast net/minecraft/class_151
      // 1e6: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e9: athrow
      // 1ea: aload 1
      // 1eb: ldc2_w -6304342028380052031
      // 1ee: lload 2
      // 1ef: pop2
      // 1f0: pop2
      // 1f1: getfield org/rusherhack/client/impl/C_900602.Ǹ Lorg/rusherhack/client/impl/Module_8EDE0D;
      // 1f4: ldc2_w -6301832965139508087
      // 1f7: lload 2
      // 1f8: pop2
      // 1f9: pop2
      // 1fa: getfield org/rusherhack/client/impl/Module_8EDE0D.Ɯ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1fd: ldc2_w -6303703165370200448
      // 200: lload 2
      // 201: pop2
      // 202: pop2
      // 203: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 206: checkcast java/lang/Boolean
      // 209: ldc2_w -6303238650066001241
      // 20c: lload 2
      // 20d: pop2
      // 20e: pop2
      // 20f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 212: iload 4
      // 214: ifne 266
      // 217: ifne 23e
      // 21a: goto 22a
      // 21d: ldc2_w -6303371387777035616
      // 220: lload 2
      // 221: pop2
      // 222: pop2
      // 223: checkcast net/minecraft/class_151
      // 226: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 229: athrow
      // 22a: bipush 3
      // 22b: bipush 5
      // 22c: iand
      // 22d: dup
      // 22e: dup
      // 22f: pop2
      // 230: ireturn
      // 231: ldc2_w -6303371387777035616
      // 234: lload 2
      // 235: pop2
      // 236: pop2
      // 237: checkcast net/minecraft/class_151
      // 23a: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 23d: athrow
      // 23e: aload 1
      // 23f: ldc2_w -6304784755558598891
      // 242: lload 2
      // 243: pop2
      // 244: pop2
      // 245: getfield org/rusherhack/client/impl/C_900602.խ Lorg/rusherhack/core/setting/EnumSetting;
      // 248: ldc2_w -6303703165370200448
      // 24b: lload 2
      // 24c: pop2
      // 24d: pop2
      // 24e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 251: checkcast org/rusherhack/client/impl/Enum_68C769
      // 254: ldc2_w -6303203943353819892
      // 257: lload 2
      // 258: pop2
      // 259: pop2
      // 25a: getstatic org/rusherhack/client/impl/Enum_68C769.BLACKLIST Lorg/rusherhack/client/impl/Enum_68C769;
      // 25d: ldc2_w -6304501839286246376
      // 260: lload 2
      // 261: pop2
      // 262: pop2
      // 263: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 266: iload 4
      // 268: ifne 2da
      // 26b: ifeq 2d9
      // 26e: goto 27e
      // 271: ldc2_w -6303371387777035616
      // 274: lload 2
      // 275: pop2
      // 276: pop2
      // 277: checkcast net/minecraft/class_151
      // 27a: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 27d: athrow
      // 27e: aload 1
      // 27f: ldc2_w -6301926225740119536
      // 282: lload 2
      // 283: pop2
      // 284: pop2
      // 285: getfield org/rusherhack/client/impl/C_900602.Ö Lorg/rusherhack/core/setting/ListSetting;
      // 288: aload 0
      // 289: ldc2_w -6304900404597605699
      // 28c: lload 2
      // 28d: pop2
      // 28e: pop2
      // 28f: invokevirtual net/minecraft/class_1799.method_7909 ()Lnet/minecraft/class_1792;
      // 292: ldc2_w -6302792786285392912
      // 295: lload 2
      // 296: pop2
      // 297: pop2
      // 298: invokevirtual org/rusherhack/core/setting/ListSetting.contains (Ljava/lang/Object;)Z
      // 29b: iload 4
      // 29d: ifne 2da
      // 2a0: goto 2b0
      // 2a3: ldc2_w -6303371387777035616
      // 2a6: lload 2
      // 2a7: pop2
      // 2a8: pop2
      // 2a9: checkcast net/minecraft/class_151
      // 2ac: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2af: athrow
      // 2b0: ifeq 2d9
      // 2b3: goto 2c3
      // 2b6: ldc2_w -6303371387777035616
      // 2b9: lload 2
      // 2ba: pop2
      // 2bb: pop2
      // 2bc: checkcast net/minecraft/class_151
      // 2bf: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2c2: athrow
      // 2c3: bipush 3
      // 2c4: bipush 1
      // 2c5: ishr
      // 2c6: dup
      // 2c7: dup
      // 2c8: pop2
      // 2c9: goto 2dd
      // 2cc: ldc2_w -6303371387777035616
      // 2cf: lload 2
      // 2d0: pop2
      // 2d1: pop2
      // 2d2: checkcast net/minecraft/class_151
      // 2d5: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2d8: athrow
      // 2d9: bipush 0
      // 2da: bipush 1
      // 2db: dup
      // 2dc: pop2
      // 2dd: istore 5
      // 2df: aload 1
      // 2e0: ldc2_w -6304784755558598891
      // 2e3: lload 2
      // 2e4: pop2
      // 2e5: pop2
      // 2e6: getfield org/rusherhack/client/impl/C_900602.խ Lorg/rusherhack/core/setting/EnumSetting;
      // 2e9: ldc2_w -6303703165370200448
      // 2ec: lload 2
      // 2ed: pop2
      // 2ee: pop2
      // 2ef: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2f2: checkcast org/rusherhack/client/impl/Enum_68C769
      // 2f5: ldc2_w -6304205691052762861
      // 2f8: lload 2
      // 2f9: pop2
      // 2fa: pop2
      // 2fb: getstatic org/rusherhack/client/impl/Enum_68C769.WHITELIST Lorg/rusherhack/client/impl/Enum_68C769;
      // 2fe: ldc2_w -6304501839286246376
      // 301: lload 2
      // 302: pop2
      // 303: pop2
      // 304: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 307: iload 4
      // 309: ifne 37b
      // 30c: ifeq 37a
      // 30f: goto 31f
      // 312: ldc2_w -6303371387777035616
      // 315: lload 2
      // 316: pop2
      // 317: pop2
      // 318: checkcast net/minecraft/class_151
      // 31b: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 31e: athrow
      // 31f: aload 1
      // 320: ldc2_w -6297081986993594388
      // 323: lload 2
      // 324: pop2
      // 325: pop2
      // 326: getfield org/rusherhack/client/impl/C_900602.Й Lorg/rusherhack/core/setting/ListSetting;
      // 329: aload 0
      // 32a: ldc2_w -6304900404597605699
      // 32d: lload 2
      // 32e: pop2
      // 32f: pop2
      // 330: invokevirtual net/minecraft/class_1799.method_7909 ()Lnet/minecraft/class_1792;
      // 333: ldc2_w -6302792786285392912
      // 336: lload 2
      // 337: pop2
      // 338: pop2
      // 339: invokevirtual org/rusherhack/core/setting/ListSetting.contains (Ljava/lang/Object;)Z
      // 33c: iload 4
      // 33e: ifne 37b
      // 341: goto 351
      // 344: ldc2_w -6303371387777035616
      // 347: lload 2
      // 348: pop2
      // 349: pop2
      // 34a: checkcast net/minecraft/class_151
      // 34d: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 350: athrow
      // 351: ifne 37a
      // 354: goto 364
      // 357: ldc2_w -6303371387777035616
      // 35a: lload 2
      // 35b: pop2
      // 35c: pop2
      // 35d: checkcast net/minecraft/class_151
      // 360: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 363: athrow
      // 364: bipush 3
      // 365: bipush 1
      // 366: ishr
      // 367: dup
      // 368: dup
      // 369: pop2
      // 36a: goto 37e
      // 36d: ldc2_w -6303371387777035616
      // 370: lload 2
      // 371: pop2
      // 372: pop2
      // 373: checkcast net/minecraft/class_151
      // 376: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 379: athrow
      // 37a: bipush 0
      // 37b: bipush 1
      // 37c: dup
      // 37d: pop2
      // 37e: istore 6
      // 380: iload 5
      // 382: iload 4
      // 384: ifne 3dc
      // 387: ifne 3d8
      // 38a: goto 39a
      // 38d: ldc2_w -6303371387777035616
      // 390: lload 2
      // 391: pop2
      // 392: pop2
      // 393: checkcast net/minecraft/class_151
      // 396: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 399: athrow
      // 39a: iload 6
      // 39c: iload 4
      // 39e: ifne 3dc
      // 3a1: goto 3b1
      // 3a4: ldc2_w -6303371387777035616
      // 3a7: lload 2
      // 3a8: pop2
      // 3a9: pop2
      // 3aa: checkcast net/minecraft/class_151
      // 3ad: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b0: athrow
      // 3b1: ifne 3d8
      // 3b4: goto 3c4
      // 3b7: ldc2_w -6303371387777035616
      // 3ba: lload 2
      // 3bb: pop2
      // 3bc: pop2
      // 3bd: checkcast net/minecraft/class_151
      // 3c0: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c3: athrow
      // 3c4: bipush 2
      // 3c5: bipush 3
      // 3c6: ixor
      // 3c7: dup
      // 3c8: dup
      // 3c9: pop2
      // 3ca: ireturn
      // 3cb: ldc2_w -6303371387777035616
      // 3ce: lload 2
      // 3cf: pop2
      // 3d0: pop2
      // 3d1: checkcast net/minecraft/class_151
      // 3d4: invokestatic org/rusherhack/client/impl/C_900602.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3d7: athrow
      // 3d8: bipush 0
      // 3d9: bipush 1
      // 3da: dup
      // 3db: pop2
      // 3dc: ireturn
   }

   static {
      a();
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      } else {
         Object var5 = d[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 24;
               case 1 -> 55;
               case 2 -> 45;
               case 3 -> 34;
               case 4 -> 25;
               case 5 -> 18;
               case 6 -> 46;
               case 7 -> 50;
               case 8 -> 3;
               case 9 -> 9;
               case 10 -> 47;
               case 11 -> 53;
               case 12 -> 33;
               case 13 -> 2;
               case 14 -> 5;
               case 15 -> 14;
               case 16 -> 32;
               case 17 -> 11;
               case 18 -> 1;
               case 19 -> 51;
               case 20 -> 31;
               case 21 -> 39;
               case 22 -> 54;
               case 23 -> 35;
               case 24 -> 42;
               case 25 -> 43;
               case 26 -> 8;
               case 27 -> 37;
               case 28 -> 15;
               case 29 -> 6;
               case 30 -> 62;
               case 31 -> 13;
               case 32 -> 23;
               case 33 -> 10;
               case 34 -> 56;
               case 35 -> 20;
               case 36 -> 41;
               case 37 -> 30;
               case 38 -> 29;
               case 39 -> 60;
               case 40 -> 52;
               case 41 -> 7;
               case 42 -> 57;
               case 43 -> 63;
               case 44 -> 22;
               case 45 -> 21;
               case 46 -> 48;
               case 47 -> 19;
               case 48 -> 38;
               case 49 -> 12;
               case 50 -> 40;
               case 51 -> 44;
               case 52 -> 49;
               case 53 -> 4;
               case 54 -> 27;
               case 55 -> 36;
               case 56 -> 61;
               case 57 -> 58;
               case 58 -> 0;
               case 59 -> 16;
               case 60 -> 28;
               case 61 -> 17;
               case 62 -> 59;
               default -> 26;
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

            e[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      d[0] = "\u0006\u0010\fTc\u001b\u001a\n\u000e\by\u000f\n\tE\u0019}\u0007\f\f\u001fTx\u0003\u0019\u000eEӻ";
      d[1] = ";R*\u001d\u00111'H(A\u000b%7KcP\u000f-1N9\u001d\n)$Lcȟ";
      d[2] = "_g`I,rThq\u0006M|_cu\\";
      d[3] = boolean.class;
      e[3] = "java/lang/Boolean";
      d[4] = "\u0015>Gb[o\t$E>A{\u0019'\u000e/Es\u001f\"Tb@w\n \u000e\u009d";
      d[5] = "rnc{\u0001bnta'\u001bv~w*6\u001f~xrp{\u0012gt2b0\u0012chna{\u001exyih0]Cr{c9\u0016v\u007fpa\u0018\u001cshpa";
      d[6] = "166\u0002l\u0010-,4^v\u0004=/\u007fOq\u0017;j\"Ij\u00117*6\u0002M\u0000*08By";
      d[7] = "\u0004n3kT\u0006\u0018t17N\u0012\bwz&I\u0001\u000e2' R\u0007\u0002r3kc\u001d\u001eq\u0007 R\u0007\u0002r3";
      d[8] = "S[hjIJOAj6S^_B!'WVYG{jRRLE!̸";
      d[9] = int.class;
      e[9] = "java/lang/Integer";
      d[10] = "/\u0003&vkB/\u00031*gM5H14gX29cm7";
      d[11] = "\u0011Jt\u001c\u0012j\rPv@\b~\u001dS=Q\u000fm\u001b\u0016`W\u0014k\u0017Vt\u001c,v\rL@W\u0014k\u0017Vt";
      d[12] = "H=}\u001c:DT'\u007f@ PD$4Q'CBaiW<EN!}\u001c\n^H#\u007fS&bB;n[&V";
      d[13] = "\u001aL%x\u00169\u001aL2$\u001a6\u0000\u00072:\u001a#\u0007vbbI";
      d[14] = "3VBU\u001f23VU\t\u0013=)\u001dU\u0017\u0013(.l\u0007LKb";
      d[15] = "o|\u001dz+ods\f5Gljq\u000ezk";
      d[16] = "(\u0006\u0019FP\u00044\u001c\u001b\u001aJ\u0010$\u001fP\u000bN\u0018\"\u001a\nFK\u001c7\u0018P¸";
      d[17] = "\u0017+-,&U\u001c$<c[M\u000f#5*";
      d[18] = "!\u0019\u001fQZ@!\u0019\b\rVO;R\b\u0013VZ<#ZH\u000e\u001b";
      d[19] = "2'qpH\u0001.=s,R\u0015>>8=U\u00068{c*S\u0018.{B7W\u0011/";
      d[20] = "}\u001c{\u0002}pa\u0006y^gdq\u00052Oclw\u0000h\u0002nu{@iXfia@_Caqs\u0007rI}Pf\u0007p_";
      d[21] = "Mj?ftmMj(:xbW!($xwPPz\u007f)7";
      d[22] = "\u0004|l6b\u0006\u000fs}y\u0005\u0004\u001ax}2>";
      d[23] = " _w\rA\r<EuQ[\u0019,F>@\\\n*\u0003cFG\f&Cw\r}\r\"OuQ`\u001d;YyMT";
      d[24] = "!\u00001\u0002G}!\u0000&^Kr;K&@Kg<:v\u001d\u001a";
      d[25] = "?.w,#\u0010?.`p/\u001f%e`n/\n\"\u001471y";
      d[26] = "8(x]E\r$2z\u0001_\u0019411\u0010[\u001124k]V\b>tX\u001fX\u001a66l";
      d[27] = void.class;
      e[27] = "java/lang/Void";
      d[28] = "_VK\u0002(c\u001c\t\u0014\rOØdX[\u00075c\t\u0007P\u0002%";
      d[29] = "\u001cAD\u001a+-@VTtǍVMA^\u001f+(\u001fGD\r";
      d[30] = "{j(`pO85wo\u0017Ф@7+-o\u00122`1 n";
      d[31] = "ZB\u0016DIm\u0006GPH&8Z\u0003eI@+^\u001eHC\\\u0012Z\u0019S.HiK\u0000T\u0017O5\u000f\u001e.";
      d[32] = "\u0001\u001d~3G:]\nn]͊AY\\f:T|_[c&";
      d[33] = "N\u0017={t\t\u0005\u0006(/\u0019\u0002\u000e\";le\u000e\u0013\u0007<x\u0019YN\fk~s]\u0004Vd\u0017";
      d[34] = "^qIDPI\u0007.[\u00030\u001f\u000f=wQT\r\u000fA\u0010BVM\u00100[WZNb";
      d[35] = "(\u0003#:\u000byt\u00143TБ\u0002y\u00039?\u000b|+\u0005#-";
      d[36] = "#B\u00028\u0005y\u007fU\u0012V¹\u0002\u007f\u0001\u001f3\u0015n?@E-";
      d[37] = "D2\u001b'4\rH{\u00075Jƥy}\u0018!2D\u0007<\u0007+,u";
      d[38] = "+\u001a\u0007L\u000f\u0010w\r\u0017\"ǫk{\u0003\u0001G\u0012Q(\u0003\u0007C";
      d[39] = "!\u0000\u0014>?eb_K1Xj\u001a\u000eNzd:z\n\r{c\u0000%\u000bM\u007fb`!HLxX";
      d[40] = "wty<Pqv,/f? \u007fi\u0016i[<t\u0015vmP9(k7rZ'\u0019";
      d[41] = "fa\u000eA_wqzS\u001aefhbP\u0014\fjQlP\u0004\b\f5>^H\ff1t\u0004Ge";
      d[42] = "AL!n$\tHZ\u007fn^)ob[O\u001a\"pw\u0010f9RIQzo/\fI";
      d[43] = "nR\bzFthU\rf'$.\u0012\u0007y\\In\u0015\b U8%\u0000\u0004#'sl\u0005_tMw&_P\u001d";
      d[44] = "\u0005)I\u0000@\u001aFv\u0016\u000f'Į>wI\u0005UAPvQ\u0000L";
      d[45] = "-\nD\"Qi.K@o/x#\u001a\u001d2x/}JD^Or{LD2F-%\t";
      d[46] = "P\u001dLWfM\u0013B\u0013X\u0001Ոk\u0016\u0017@0A\u0001\u0012]\u001a?(";
      d[47] = "a\bM6s1>\u0003H&\u001679\u001eI%w:%x\f6pa,\tG#|b^B\u000e&'54FD|(\\";
      d[48] = "#*cp\u0015L\u007f=s\u001eΧ7\"2$%Z[+mz`g\ry<,w\r\t3f#\u001e";
      d[49] = "Fs\u000bR\u0006KB/^Oy\u0013B>\u0001L\u0015!\u0010sY\u001ay\u001dL|\u0010Y\u0005\u001d\u0010y\\+";
      d[50] = "x\u00060\u0014k\u0012/\u001c=\u0015S\u001cu\u000ec\u0017\u000b\to\u001em\u0000S^y\nx]-\u001ff\u0000fli[~Ti\u0006m\u0011$[\u0000";
      d[51] = "oE\u0010QTx,\u001aO^3ոTIOOV\u007f8\t\u000e\u0015H";
      d[52] = "\u00198d50U\u0015qx'NӠ$wg36\u001cZ6x9(-";
      d[53] = ":fjhG\u001afqz\u0006γakfpmG\u001f9`j\u007f";
      d[54] = "g8\u0016\nt)cdC\u0017\u000bqcu\u001c\u0014gC18BK\u000b.5cM\u001aa*\u007f9Bs";
      d[55] = "\r\u0011{\f\f\u001b\u0004\u0007%\fv\u001c\u001e\u000b#\n\rq^\f,S\u0004\u0000\u0015\u0019 PvK\\\u001c{\u0007\u001cO\u0016Ftn";
      d[56] = "\u0011q/X)\u001b\u0017v*DHaf\u0002I\u0006u@O-t\u0000rES";
      d[57] = "m76\u0007v!.hi\b\u0011ƴVg*\u0004\u007f6-;=\u0014";
      d[58] = "\u0017a\u0013D\u0010!Da\u0015@\u007f~Kx\u000bF\u0013L\u001f4[\u001b\u007fq]i\u000f\u001f\u0013cTh\u000f!";
      d[59] = "1\u0014\u001ag%q8\u0002Dg_D\u001b2wH\u001bZ\u0000/+o8*9\tAf.t9";
      d[60] = "Tm{kV\u0003[e!e5\u001c^\u0007sw\b\u0005Kxp6\fH";
      d[61] = "U?$p|AG6%pBLD\u000e-}$N?~r~sDUz8$|-";
      d[62] = "G(4\u0017?6\u001b?$yӷMOe \u00002pK9u\u001dMw\u001d>{\u0010'sWdty";
      d[63] = ")R@\\kkj\r\u001fS\fӌ\u0012\r\u001e]st+\nB\u0019m\u000ep\tJ\u0011~b\"^\u0011G\f";
      d[64] = "J,A}UK\ts\u001er2πq$\u001cfUOL\"\u001bcI";
      d[65] = "\u0005:\u001e,\u00077FeA#`у>4\u000e)\u001a7Sk\u0005,\n";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4]);
            d[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = b(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = e[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               d[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     d[var4] = var13;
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
               var12 = b(179545358932818L, 0L);
            }
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = b(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = e[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = a(var23, var10, var15, var13, var14);
            if (var26 != null) {
               d[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(179545358932818L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = b(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     d[var4] = var19;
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
               var23 = b(179545358932818L, 0L);
            }
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 181 && var8 != 224 && var8 != 'M' && var8 != 234) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'e') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'N') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 181) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 224) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'M') {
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_900602" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
